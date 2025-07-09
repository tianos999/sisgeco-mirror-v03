package comercial.dao.entity;

import comercial.entity.TbComportamientoComercial;
import comercial.entity.TbHistoricoConsumos;
import comercial.entity.TbInformeTecnicoOperacional;
import comercial.entity.TbNegociacion;
import comercial.entity.TbQueja;
import comercial.entity.TbReciboFacturacion;
import comercial.entity.TbReclamo;
import comercial.entity.TbReclamoDetalleRecibos;
import comercial.entity.TbReclamoOperaciones;
import comercial.entity.TbReclamoSolicitante;
import comercial.entity.TbReclamosResoluciones;
import comercial.entity.TbRecursoApelacion;
import comercial.entity.TbRecursoReconsideracion;
import comercial.entity.TbSeguimientoQuejas;
import comercial.entity.TbSeguimientoReclamos;
import comercial.entity.TbSeguimientoRecursoApelacion;
import comercial.entity.TbSeguimientoRecursoReconsideracion;
import comercial.entity.TbSolicitudAplicacion;
import comercial.helper.Constantes;
import comercial.helper.Parametro;
import exceptions.ExceptionComercial;
import exceptions.ExceptionReclamos;
import helper.Fecha;
import helper.TextoProcesoReclamo;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.hibernate.Session;
import org.hibernate.query.Query;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import pojo.TableBeanBinding_Reclamo;
import pojo.TableBeanBinding_Reclamos_Para_Finalizar;
import pojo.ca_TableBeanBinding_BuscarInformeTecnicoOperacional_ope;
import seguridad.servicios.ServicioUsuario;
import servicio.PlantillaServicio;
import servicio.ServicioListas;
import sisgeco.mail.EnviaMail;
import sisgeco.seguridad.entity.TbUsuario;

/**
 *
 * @author pablojesus
 */
@Repository
public class TbReclamoFacade extends AbstractFacade<TbReclamo> implements TbReclamoFacadeLocal {

    @Autowired
    private ServicioListas servicioListas;    
    @Autowired
    private ServicioUsuario servicioUsuario;    
    @Autowired
    private TbQuejaFacadeLocal tbQuejaFacadeLocal;
    @Autowired
    private PlantillaServicio plantillaServicio;
    @Autowired    
    private EnviaMail mensajero;    

    public TbReclamoFacade() {
        super(TbReclamo.class);
    }
    
    @Override
    public TableBeanBinding_Reclamo buscarReclamo(Session s, Long numReclamo)throws Exception{
        TableBeanBinding_Reclamo tableBeanBinding_Reclamo = null;
        try {
            // parametrizado para luego poder traer listas
            tableBeanBinding_Reclamo = (TableBeanBinding_Reclamo) s.getNamedQuery("TableBeanBinding_Reclamo.buscar_reclamo")
        		.setParameter(0, numReclamo)
        		.setParameter(1, 0)
        		.setParameter(2, 0)
        		.setParameter(3, null)
        		.setParameter(4, null)
        		.uniqueResult();
            
        } catch (Exception ex) {
            verlog.error("Error buscarReclamo: " + ex.getMessage(), ex);
            throw ex;
        }
        return tableBeanBinding_Reclamo;
    }
    
      @Override
    public ca_TableBeanBinding_BuscarInformeTecnicoOperacional_ope buscarReclamoIO(Session s, Long numReclamo)throws Exception{
        ca_TableBeanBinding_BuscarInformeTecnicoOperacional_ope informacionReclamo = null;
        try {
        	
        	String hql = """
    			SELECT t FROM TbReclamoOperaciones t
    			WHERE t.idCorrReclamo = :idCorrReclamo
    			Order By t.idCorrReclamoOperaciones DESC
			""";
        	
            TbReclamoOperaciones tbReclamoOperaciones=(TbReclamoOperaciones) s.createQuery(hql, TbReclamoOperaciones.class)
        		.setParameter("idCorrReclamo", numReclamo)
				.setMaxResults(1)
				.uniqueResult();
        		
            if(tbReclamoOperaciones != null){
                Parametro param = Parametro.getTipoOperacionProcesoReclamo(String.valueOf(tbReclamoOperaciones.getIdTipoOperacionProcesoReclamoT()));
                Fecha fechaOperacionReclamo = new Fecha(tbReclamoOperaciones.getFechaOperacion());
                if(param != null){
                    switch (param) {
                        case idTipoOperacionProcesoReclamoT_ELIMINAR_RECLAMO: throw new ExceptionReclamos("RECLAMO Nro "+numReclamo+" FUE ANULADO EL "+fechaOperacionReclamo.getFecha()+", MOTIVO: "+tbReclamoOperaciones.getObservaciones());
                    }
                }
            }
            TbReclamo tbReclamo=(TbReclamo)s.getNamedQuery("TbReclamo.findByIdCorrReclamo").setParameter("idCorrReclamo", numReclamo).uniqueResult();
            if(tbReclamo == null) throw new ExceptionReclamos("RECLAMO Nro "+numReclamo+" NO ENCONTRADO");
            //comprobando que no haya audiencia
            TbNegociacion tbNegociacion=(TbNegociacion)s.createQuery("FROM TbNegociacion t WHERE t.tbReclamo.idCorrReclamo=? order by t.idCorrNegociacion desc").setParameter(0, numReclamo).setMaxResults(1).uniqueResult();
            if(tbNegociacion!= null) throw new ExceptionReclamos("RECLAMO Nro "+numReclamo+" YA CUENTA CON AUDIENCIA");
            informacionReclamo = (ca_TableBeanBinding_BuscarInformeTecnicoOperacional_ope) s.getNamedQuery("ca_TableBeanBinding_BuscarInformeTecnicoOperacional_ope.getdatosInforme_Tecnico").setParameter(0, numReclamo).uniqueResult();                        
            //comprobando que ya exista el informe operacional en 
            TbInformeTecnicoOperacional tbInformeTecnicoOperacional = (TbInformeTecnicoOperacional)s.createQuery("FROM TbInformeTecnicoOperacional t WHERE t.numReclamo=? order by t.idCorrInformeTec desc")
                                .setParameter(0, numReclamo)
                                .setMaxResults(1)
                                .uniqueResult();
            if(tbInformeTecnicoOperacional != null && informacionReclamo.getFechaAutorizacion()==null){
                Fecha fechaRegistro = new Fecha(tbInformeTecnicoOperacional.getFechaRegistro(), Fecha.DATE_FORMAT_NOW);
                throw new ExceptionReclamos("RECLAMO Nro "+numReclamo+" YA CUENTA CON INFORME TÉCNICO OPERACIONAL Nro "+tbInformeTecnicoOperacional.getIdCorrInformeTec()+" REGISTRADO EL "+fechaRegistro.getFecha());
            }
            //comprobando si existe autorizacion
            if(informacionReclamo.getIdCorrInformeTecAutorizacion()!=null){
                 SimpleDateFormat formatter = new SimpleDateFormat("dd/MM/yyyy");
                 String fechaActual = formatter.format(new Date());
                 if(!fechaActual.equals(informacionReclamo.getFechaAutorizacion())) throw new ExceptionReclamos("EL PLAZO DE EDICIÓN CON FECHA "+informacionReclamo.getFechaAutorizacion()+" DEL RECLAMO Nro "+numReclamo+" HA EXPIRADO");
            }
        } catch (ExceptionReclamos ex) {
            throw ex;
        }catch (Exception ex) {
            verlog.error("Error buscarReclamoIO: " + ex.getMessage(), ex);
            throw ex;
        }
        return informacionReclamo;
    }
    
    @Override
    public List<TableBeanBinding_Reclamos_Para_Finalizar> buscarReclamosParaFinalizar(Session s)throws Exception{
        List<TableBeanBinding_Reclamos_Para_Finalizar> listaReclamosParaFinalizar = null;
        try {
            // parametrizado para luego poder traer listas
            listaReclamosParaFinalizar = s.getNamedQuery("TableBeanBinding_Reclamos_Para_Finalizar.buscar_reclamos_para_finalizar").setParameter(0, 0).setParameter(1, 0).setParameter(2, 0).setParameter(3, null).setParameter(4, null).list();            
            System.out.println("tableBeanBinding_Reclamos_Para_Finalizar: " + listaReclamosParaFinalizar.size());
        } catch (Exception ex) {
            verlog.error("Error buscarReclamosParaFinalizar: " + ex.getMessage(), ex);
            throw ex;
        }
        return listaReclamosParaFinalizar;
    }
    
    @Override
    public void revertirEstadoOriginalRecibosEnReclamo(Session s, TbReclamo tbReclamo, Boolean reingresoReclamo) throws RuntimeException {
        List<TbReclamoDetalleRecibos> listaTbReclamoDetalleRecibos = new ArrayList<TbReclamoDetalleRecibos>(tbReclamo.getTbReclamoDetalleRecibosCollection());
        if (!listaTbReclamoDetalleRecibos.isEmpty()) {
            for (TbReclamoDetalleRecibos temp : listaTbReclamoDetalleRecibos) {
                TbReciboFacturacion tbReciboFacturacion = temp.getTbReciboFacturacion();
                //Primer if para recibos que no han sido modificados por liberacion o refacturacion
                if (tbReciboFacturacion.getIdEstadoReciboT() == Parametro.IdEstadoPagoRF_RECLAMO.getInt()) {                    
                    Integer idEstadoDocumentoPagoT;
                    //if (idEstadoDocumentoPagoT == null) { PUEDE MODIFICARSE ESTE DATO Y GENERARIA INCONSISTENCIA AL ACTULIZAR ESTADO DE RECIBO
                    /*NO SE REVERTIRA ESTADO POR FECHA CANCELADO SINO EL ESTADO GUARDADO EN TbReclamoDetalleRecibos
                    if (tbReciboFacturacion.getFechaCancelado() == null) idEstadoDocumentoPagoT = Parametro.IdEstadoDocumentoPago_PENDIENTE.getInt();
                    else idEstadoDocumentoPagoT = Parametro.IdEstadoDocumentoPago_CANCELADO.getInt();
                    */
                    idEstadoDocumentoPagoT = temp.getIdEstadoDocumentoPagoT();
                    //}
                    tbReciboFacturacion.setIdEstadoReciboT(idEstadoDocumentoPagoT.shortValue());
                    tbReciboFacturacion.setIdEstadoReciboReclamoT(reingresoReclamo ? Parametro.IdEstadoReciboReclamoT_REINGRESO_RECLAMO.getInt() : Parametro.IdEstadoReciboReclamoT_EN_RECLAMO_SIN_REFACTURAR.getInt());
                    s.merge(tbReciboFacturacion);
                } else {//Por si se liberan recibos en negociacion                    
                    if (tbReciboFacturacion.getIdEstadoReciboT() == Parametro.IdEstadoPagoRF_EN_NOTA_CREDITO.getInt() || tbReciboFacturacion.getIdEstadoReciboT() == Parametro.IdEstadoPagoRF_EN_NOTA_DEBITO.getInt()) {
                        tbReciboFacturacion.setIdEstadoReciboReclamoT(Parametro.IdEstadoReciboReclamoT_EN_RECLAMO_REFACTURADO.getInt());
                        s.merge(tbReciboFacturacion);
                    } else {
                        tbReciboFacturacion.setIdEstadoReciboReclamoT(Parametro.IdEstadoReciboReclamoT_EN_RECLAMO_SIN_REFACTURAR.getInt());
                        s.merge(tbReciboFacturacion);
                    }
                }
                liberarConsumosSuministroPorReclamo(s, tbReciboFacturacion);
            }
        }
    }
    
    //Cuando Reclamo termine por: acta extrajudicial o refacturacion
    @Override
    public void derivarReclamoFinalizado(Session s, TbReclamo tbReclamo, Parametro tipoFinalizacionReclamo, String recibosRefacturados, String numDocumentoFinalizacion, Integer diasTrancurridosDesdeUltimaNotificacionResolucion, Date fecha, Boolean finalizacionAutomatica) {
        //DERIVAMOS MAC, NUNCA ESTARA EN MAC POR ESO PRIMERO SE MANDA A ESA AREA
        TbSeguimientoReclamos tbSeguimientoReclamos = new TbSeguimientoReclamos();
        TbSeguimientoReclamos tbSeguimientoReclamosUltimo = buscarUltimoSeguimientoReclamo(s, tbReclamo.getIdCorrReclamo());
        String tareaAreaActual = tipoFinalizacionReclamo.getDescripcion();        
        TbUsuario tbUsuario = (finalizacionAutomatica) ? new TbUsuario(Parametro.idUsuarioSistema_USUARIO_SISTEMA_1.getVal()) : servicioUsuario.getUsuario();
        String numDocumentoFinalizacionAux = Parametro.IdTipoFinalizacionReclamoT_PLAZO_IMPUGNACION_RESOLUCION_VENCIDO.equals(tipoFinalizacionReclamo) ? "":" Nro " + numDocumentoFinalizacion;
        String diasTrancurridosDesdeUltimaNotificacionResolucionAux = Parametro.IdTipoFinalizacionReclamoT_PLAZO_IMPUGNACION_RESOLUCION_VENCIDO.equals(tipoFinalizacionReclamo) ? " (" + diasTrancurridosDesdeUltimaNotificacionResolucion + " DIA(S))" : "";
        // AHORA A PESAR QUE YA ESTA EN CLIENTE SE GENERARA MOVIMIENTO DE FINALIZACION PARA TENER SEGUIMEINTO ASI LO HAYAN ENVIADO A CLIENTE
        //if (!Parametro.IdArea_CLIENTE.getVal().equals(tbSeguimientoReclamosUltimo.getIdAreaSiguienteT())) {
            if (!Parametro.IdArea_COMERCIALIZACION.getVal().equals(tbSeguimientoReclamosUltimo.getIdAreaSiguienteT())) {
                tbSeguimientoReclamos.setTbReclamo(tbReclamo);
                tbSeguimientoReclamos.setFechaTareaRealizada(fecha);
                tbSeguimientoReclamos.setIdAreaActualT(tbSeguimientoReclamosUltimo.getIdAreaSiguienteT());
                tbSeguimientoReclamos.setTareaAreaActual(tareaAreaActual + numDocumentoFinalizacionAux);
                tbSeguimientoReclamos.setIdAreaSiguienteT(Parametro.IdArea_COMERCIALIZACION.getVal());
                tbSeguimientoReclamos.setTareaAreaSiguiente("INFORMAR A CLIENTE. (DERIVACIÓN AUTOMÁTICA)");
                tbSeguimientoReclamos.setFechaSeguimiento(fecha);
                tbSeguimientoReclamos.setIdUsuario(Parametro.idUsuarioSistema_USUARIO_SISTEMA_1.getVal());
                s.save(tbSeguimientoReclamos);
                s.flush();
            }
            //DERIVAMOS A CLIENTE
            tbSeguimientoReclamosUltimo = buscarUltimoSeguimientoReclamo(s, tbReclamo.getIdCorrReclamo());
            tareaAreaActual = "INFORMAR A CLIENTE. RECLAMO Nro " + tbReclamo.getIdCorrReclamo() +  " FINALIZÓ POR " + tareaAreaActual + numDocumentoFinalizacionAux + diasTrancurridosDesdeUltimaNotificacionResolucionAux;            
            tbSeguimientoReclamos = new TbSeguimientoReclamos();
            tbSeguimientoReclamos.setTbReclamo(tbReclamo);
            tbSeguimientoReclamos.setFechaTareaRealizada(fecha);
            tbSeguimientoReclamos.setIdAreaActualT(tbSeguimientoReclamosUltimo.getIdAreaSiguienteT());
            tbSeguimientoReclamos.setTareaAreaActual(tareaAreaActual);
            tbSeguimientoReclamos.setIdAreaSiguienteT(Parametro.IdArea_CLIENTE.getVal());
            tbSeguimientoReclamos.setTareaAreaSiguiente("ARCHIVAR RECLAMO. (DERIVACIÓN AUTOMÁTICA)");
            tbSeguimientoReclamos.setFechaSeguimiento(fecha);
            tbSeguimientoReclamos.setIdUsuario(Parametro.idUsuarioSistema_USUARIO_SISTEMA_1.getVal());
            s.save(tbSeguimientoReclamos);
            s.flush();

            //Actualizar reclamo            
            tbReclamo.setNumSeguimientoUlt(tbSeguimientoReclamos.getIdCorrSeguimientoReclamos().intValue());
            tbReclamo.setFechaSeguimientoUlt(fecha);
        //}
        tbReclamo.setIdEstadoReclamoT(Parametro.IdEstadoReclamo_ATENDIDO.getVal());
        tbReclamo.setFlagTieneActaExtrajudicial((tipoFinalizacionReclamo.equals(Parametro.IdTipoFinalizacionReclamoT_ACTA_EXTRAJUDICIAL_ACUERDO) || tipoFinalizacionReclamo.equals(Parametro.IdTipoFinalizacionReclamoT_ACTA_EXTRAJUDICIAL_DESISTIMIENTO)));
        tbReclamo.setFechaFin(fecha);
        tbReclamo.setFechaTerminado(fecha);
        tbReclamo.setUsuarioFin(tbUsuario.getIdUsuario());
        tbReclamo.setObservacionFin(TextoProcesoReclamo.descripcionReclamoFinalizado(tipoFinalizacionReclamo, tbReclamo, tbUsuario, recibosRefacturados, numDocumentoFinalizacion, diasTrancurridosDesdeUltimaNotificacionResolucion, fecha));
        tbReclamo.setFlagReclamoFinalizado(Boolean.TRUE);
        tbReclamo.setFlagFinalizadoAutomatico(finalizacionAutomatica);
        tbReclamo.setIdTipoFinalizacionReclamoT(tipoFinalizacionReclamo.getInt());
        s.merge(tbReclamo);
        s.flush();
    }

    @Override
    public void derivarReconsideracionFinalizado(Session s, TbReclamo tbReclamo, Parametro tipoFinalizacionReclamo, String recibosRefacturados, String numDocumentoFinalizacion, Integer diasTrancurridosDesdeUltimaNotificacionResolucion, Date fecha) {
        //DERIVAMOS MAC, NUNCA ESTARA EN MAC POR ESO PRIMERO SE MANDA A ESA AREA
        TbRecursoReconsideracion tbRecursoReconsideracion = tbReclamo.getTbRecursoReconsideracion();
        TbSeguimientoRecursoReconsideracion tbSeguimientoRecursoReconsideracion = new TbSeguimientoRecursoReconsideracion();
        TbSeguimientoRecursoReconsideracion tbSeguimientoRecursoReconsideracionUltimo = buscarUltimoSeguimientoRecursoReconsideracion(s, tbRecursoReconsideracion.getIdCorrRecursoReconsideracion());
        String tareaAreaActual = tipoFinalizacionReclamo.getDescripcion();
        String numDocumentoFinalizacionAux = Parametro.IdTipoFinalizacionReclamoT_PLAZO_IMPUGNACION_RESOLUCION_VENCIDO.equals(tipoFinalizacionReclamo) ? "":" Nro " + numDocumentoFinalizacion;
        String diasTrancurridosDesdeUltimaNotificacionResolucionAux = Parametro.IdTipoFinalizacionReclamoT_PLAZO_IMPUGNACION_RESOLUCION_VENCIDO.equals(tipoFinalizacionReclamo) ? " (" + diasTrancurridosDesdeUltimaNotificacionResolucion + " DIA(S))" : "";
        // AHORA A PESAR QUE YA ESTA EN CLIENTE SE GENERARA MOVIMIENTO DE FINALIZACION PARA TENER SEGUIMEINTO ASI LO HAYAN ENVIADO A CLIENTE
        //if (!Parametro.IdArea_CLIENTE.getVal().equals(tbSeguimientoRecursoReconsideracionUltimo.getIdAreaSiguienteT())) {
            if (!Parametro.IdArea_COMERCIALIZACION.getVal().equals(tbSeguimientoRecursoReconsideracionUltimo.getIdAreaSiguienteT())) {
                tbSeguimientoRecursoReconsideracion.setTbRecursoReconsideracion(tbRecursoReconsideracion);
                tbSeguimientoRecursoReconsideracion.setFechaTareaRealizada(fecha);
                tbSeguimientoRecursoReconsideracion.setIdAreaActualT(tbSeguimientoRecursoReconsideracionUltimo.getIdAreaSiguienteT());
                tbSeguimientoRecursoReconsideracion.setTareaAreaActual(tareaAreaActual + numDocumentoFinalizacionAux);
                tbSeguimientoRecursoReconsideracion.setIdAreaSiguienteT(Parametro.IdArea_COMERCIALIZACION.getVal());
                tbSeguimientoRecursoReconsideracion.setTareaAreaSiguiente("INFORMAR A CLIENTE. (DERIVACIÓN AUTOMÁTICA)");
                tbSeguimientoRecursoReconsideracion.setFechaSeguimiento(fecha);
                tbSeguimientoRecursoReconsideracion.setIdUsuario(Parametro.idUsuarioSistema_USUARIO_SISTEMA_1.getVal());
                s.save(tbSeguimientoRecursoReconsideracion);
                s.flush();
            }
            //DERIVAMOS A CLIENTE
            tbSeguimientoRecursoReconsideracionUltimo = buscarUltimoSeguimientoRecursoReconsideracion(s, tbRecursoReconsideracion.getIdCorrRecursoReconsideracion());
            tareaAreaActual = "INFORMAR A CLIENTE. RECLAMO Nro " + tbReclamo.getIdCorrReclamo() + " FINALIZÓ POR " + tareaAreaActual + numDocumentoFinalizacionAux + diasTrancurridosDesdeUltimaNotificacionResolucionAux;
            tbSeguimientoRecursoReconsideracion = new TbSeguimientoRecursoReconsideracion();
            tbSeguimientoRecursoReconsideracion.setTbRecursoReconsideracion(tbRecursoReconsideracion);
            tbSeguimientoRecursoReconsideracion.setFechaTareaRealizada(fecha);
            tbSeguimientoRecursoReconsideracion.setIdAreaActualT(tbSeguimientoRecursoReconsideracionUltimo.getIdAreaSiguienteT());
            tbSeguimientoRecursoReconsideracion.setTareaAreaActual(tareaAreaActual);
            tbSeguimientoRecursoReconsideracion.setIdAreaSiguienteT(Parametro.IdArea_CLIENTE.getVal());
            tbSeguimientoRecursoReconsideracion.setTareaAreaSiguiente("ARCHIVAR RECONSIDERACIÓN. (DERIVACIÓN AUTOMÁTICA)");
            tbSeguimientoRecursoReconsideracion.setFechaSeguimiento(fecha);
            tbSeguimientoRecursoReconsideracion.setIdUsuario(Parametro.idUsuarioSistema_USUARIO_SISTEMA_1.getVal());
            s.save(tbSeguimientoRecursoReconsideracion);
            s.flush();

            //Actualizar reclamo           
            tbRecursoReconsideracion.setNumSeguimientoUlt(tbSeguimientoRecursoReconsideracion.getIdCorrSeguimientoRecursoReconsideracion().intValue());
            tbRecursoReconsideracion.setFechaSeguimientoUlt(fecha);
            //tbRecursoReconsideracion.setIdEstadoReconsideracionT(Parametro.IdEstadoReconsideracion_ATENDIDO.getVal());        
        //}
        tbRecursoReconsideracion.setIdEstadoReconsideracionT(Parametro.IdEstadoReconsideracion_ATENDIDO.getVal());
        s.merge(tbRecursoReconsideracion);
        s.flush();
    }

    @Override
    public void derivarApelacionFinalizado(Session s, TbReclamo tbReclamo, Parametro tipoFinalizacionReclamo, String recibosRefacturados, String numDocumentoFinalizacion, Integer diasTrancurridosDesdeUltimaNotificacionResolucion, Date fecha) {
        //DERIVAMOS MAC, NUNCA ESTARA EN MAC POR ESO PRIMERO SE MANDA A ESA AREA
        TbRecursoApelacion tbRecursoApelacion = tbReclamo.getTbRecursoApelacion();
        TbSeguimientoRecursoApelacion tbSeguimientoRecursoApelacion = new TbSeguimientoRecursoApelacion();
        TbSeguimientoRecursoApelacion tbSeguimientoRecursoApelacionUltimo = buscarUltimoSeguimientoRecursoApelacion(s, tbRecursoApelacion.getIdCorrRecursoApelacion());
        String tareaAreaActual = tipoFinalizacionReclamo.getDescripcion();        
        String numDocumentoFinalizacionAux = Parametro.IdTipoFinalizacionReclamoT_PLAZO_IMPUGNACION_RESOLUCION_VENCIDO.equals(tipoFinalizacionReclamo) ? "":" Nro " + numDocumentoFinalizacion;
        String diasTrancurridosDesdeUltimaNotificacionResolucionAux = Parametro.IdTipoFinalizacionReclamoT_PLAZO_IMPUGNACION_RESOLUCION_VENCIDO.equals(tipoFinalizacionReclamo) ? " (" + diasTrancurridosDesdeUltimaNotificacionResolucion + " DIA(S))" : "";
        // AHORA A PESAR QUE YA ESTA EN CLIENTE SE GENERARA MOVIMIENTO DE FINALIZACION PARA TENER SEGUIMEINTO ASI LO HAYAN ENVIADO A CLIENTE
        //if (!Parametro.IdArea_CLIENTE.getVal().equals(tbSeguimientoRecursoApelacionUltimo.getIdAreaSiguienteT())) {
            if (!Parametro.IdArea_COMERCIALIZACION.getVal().equals(tbSeguimientoRecursoApelacionUltimo.getIdAreaSiguienteT())) {
                tbSeguimientoRecursoApelacion.setTbRecursoApelacion(tbRecursoApelacion);
                tbSeguimientoRecursoApelacion.setFechaTareaRealizada(fecha);
                tbSeguimientoRecursoApelacion.setIdAreaActualT(tbSeguimientoRecursoApelacionUltimo.getIdAreaSiguienteT());
                tbSeguimientoRecursoApelacion.setTareaAreaActual(tareaAreaActual + numDocumentoFinalizacionAux);
                tbSeguimientoRecursoApelacion.setIdAreaSiguienteT(Parametro.IdArea_COMERCIALIZACION.getVal());
                tbSeguimientoRecursoApelacion.setTareaAreaSiguiente("INFORMAR A CLIENTE. (DERIVACIÓN AUTOMÁTICA)");
                tbSeguimientoRecursoApelacion.setFechaSeguimiento(fecha);
                tbSeguimientoRecursoApelacion.setIdUsuario(Parametro.idUsuarioSistema_USUARIO_SISTEMA_1.getVal());
                s.save(tbSeguimientoRecursoApelacion);
                s.flush();
            }
            //DERIVAMOS A CLIENTE
            tbSeguimientoRecursoApelacionUltimo = buscarUltimoSeguimientoRecursoApelacion(s, tbRecursoApelacion.getIdCorrRecursoApelacion());
            tareaAreaActual = "INFORMAR A CLIENTE. RECLAMO Nro " + tbReclamo.getIdCorrReclamo() + " FINALIZÓ POR " + tareaAreaActual + numDocumentoFinalizacionAux + diasTrancurridosDesdeUltimaNotificacionResolucionAux;
            tbSeguimientoRecursoApelacion = new TbSeguimientoRecursoApelacion();
            tbSeguimientoRecursoApelacion.setTbRecursoApelacion(tbRecursoApelacion);
            tbSeguimientoRecursoApelacion.setFechaTareaRealizada(fecha);
            tbSeguimientoRecursoApelacion.setIdAreaActualT(tbSeguimientoRecursoApelacionUltimo.getIdAreaSiguienteT());
            tbSeguimientoRecursoApelacion.setTareaAreaActual(tareaAreaActual);
            tbSeguimientoRecursoApelacion.setIdAreaSiguienteT(Parametro.IdArea_CLIENTE.getVal());
            tbSeguimientoRecursoApelacion.setTareaAreaSiguiente("ARCHIVAR APELACIÓN. (DERIVACION AUTOMÁTICA)");
            tbSeguimientoRecursoApelacion.setFechaSeguimiento(fecha);
            tbSeguimientoRecursoApelacion.setIdUsuario(Parametro.idUsuarioSistema_USUARIO_SISTEMA_1.getVal());
            s.save(tbSeguimientoRecursoApelacion);
            s.flush();

            //Actualizar reclamo            
            tbRecursoApelacion.setNumSeguimientoUlt(tbSeguimientoRecursoApelacion.getIdCorrSeguimientoRecursoApelacion().intValue());
            tbRecursoApelacion.setFechaSeguimientoUlt(fecha);
            //tbRecursoApelacion.setIdEstadoApelacionT(Parametro.IdEstadoApelacion_ATENDIDO.getVal());
        //}
        tbRecursoApelacion.setIdEstadoApelacionT(Parametro.IdEstadoApelacion_ATENDIDO.getVal());
        s.merge(tbRecursoApelacion);
        s.flush();
    }

    @Override
    public TbSeguimientoReclamos buscarUltimoSeguimientoReclamo(Session s, long numReclamo) {
        TbSeguimientoReclamos tbSeguimientoReclamos = null;
        
        String hql = """
			FROM TbSeguimientoReclamos t
			WHERE t.tbReclamo.idCorrReclamo = :tbReclamo.idCorrReclamo
			ORDER BY t.idCorrSeguimientoReclamos DESC
		""";
        
        Query criteria = s.createQuery(hql, TbSeguimientoReclamos.class)
    		.setParameter("tbReclamo.idCorrReclamo", numReclamo)
			.setMaxResults(1);
    		
        tbSeguimientoReclamos = (TbSeguimientoReclamos) criteria.uniqueResult();
        return tbSeguimientoReclamos;
    }

    @Override
    public TbSeguimientoRecursoReconsideracion buscarUltimoSeguimientoRecursoReconsideracion(Session s, long numRecursoReconsideracion) {

        TbSeguimientoRecursoReconsideracion tbSeguimientoRecursoReconsideracion = null;
        
        String hql = """
        	FROM TbSeguimientoRecursoReconsideracion t
			WHERE t.tbRecursoReconsideracion.idCorrRecursoReconsideracion = :tbRecursoReconsideracion.idCorrRecursoReconsideracion
			ORDER BY t.idCorrSeguimientoRecursoReconsideracion DESC
			""";
        
        Query criteria = s.createQuery(hql, TbSeguimientoRecursoReconsideracion.class)
    		.setParameter("tbRecursoReconsideracion.idCorrRecursoReconsideracion", numRecursoReconsideracion)
			.setMaxResults(1);
    		
        tbSeguimientoRecursoReconsideracion = (TbSeguimientoRecursoReconsideracion) criteria.uniqueResult();
        return tbSeguimientoRecursoReconsideracion;
    }

    @Override
    public TbSeguimientoRecursoApelacion buscarUltimoSeguimientoRecursoApelacion(Session s, long numRecursoApelacion) {

        TbSeguimientoRecursoApelacion tbSeguimientoRecursoApelacion = null;
        
        String hql = """
        	FROM TbSeguimientoRecursoApelacion t
			WHERE t.tbRecursoApelacion.idCorrRecursoApelacion = :tbRecursoApelacion.idCorrRecursoApelacion
			ORDER BY t.idCorrSeguimientoRecursoApelacion DESC
			""";
        
        Query criteria = s.createQuery(hql, TbSeguimientoRecursoApelacion.class)
    		.setParameter("tbRecursoApelacion.idCorrRecursoApelacion", numRecursoApelacion)
			.setMaxResults(1);
    		
        tbSeguimientoRecursoApelacion = (TbSeguimientoRecursoApelacion) criteria.uniqueResult();
        return tbSeguimientoRecursoApelacion;
    }
    
//    @Override
//    public TbSeguimientoQuejas buscarUltimoSeguimientoQueja(Session s, long numQueja) {
//
//        TbSeguimientoQuejas tbSeguimientoQuejas = null;
//        Criteria criteria = s.createCriteria(TbSeguimientoQuejas.class).setParameter("tbQueja.idCorrQueja", numQueja)).addOrder(Order.desc("idCorrSeguimientoQuejas")).setMaxResults(1);
//        tbSeguimientoQuejas = (TbSeguimientoQuejas) criteria.uniqueResult();
//        return tbSeguimientoQuejas;
//    }

    @Override
    public void finalizarProcesoReclamo(Session s, TbReclamo tbReclamo, Parametro tipoFinalizacionReclamo, String recibos, String recibosRefacturados, String numDocumentoFinalizacion, Boolean reingresoReclamo, Integer diasTrancurridosDesdeUltimaNotificacionResolucion, Boolean finalizacionAutomatica) throws Exception {
        
        Date fecha = Calendar.getInstance().getTime();        
        revertirEstadoOriginalRecibosEnReclamo(s, tbReclamo, reingresoReclamo);        
        TbRecursoReconsideracion tbRecursoReconsideracion = tbReclamo.getTbRecursoReconsideracion();
        if (tbRecursoReconsideracion != null) derivarReconsideracionFinalizado(s, tbReclamo, tipoFinalizacionReclamo, recibosRefacturados, numDocumentoFinalizacion, diasTrancurridosDesdeUltimaNotificacionResolucion, fecha);        
        TbRecursoApelacion tbRecursoApelacion = tbReclamo.getTbRecursoApelacion();
        if (tbRecursoApelacion != null) derivarApelacionFinalizado(s, tbReclamo, tipoFinalizacionReclamo, recibosRefacturados, numDocumentoFinalizacion, diasTrancurridosDesdeUltimaNotificacionResolucion, fecha);        
        if (Boolean.TRUE.equals(finalizacionAutomatica)) registrarOperacionFinalizacionAutomatica(s, fecha, tbReclamo, recibos);
        registrarComportamientoComercialFinalizacionReclamo(s, tbReclamo, tipoFinalizacionReclamo, numDocumentoFinalizacion, diasTrancurridosDesdeUltimaNotificacionResolucion, fecha, finalizacionAutomatica);
        notificarPorCorreoFinalizacionReclamo(s, tbReclamo, tipoFinalizacionReclamo, diasTrancurridosDesdeUltimaNotificacionResolucion, fecha, finalizacionAutomatica);
        derivarReclamoFinalizado(s, tbReclamo, tipoFinalizacionReclamo, recibosRefacturados, numDocumentoFinalizacion, diasTrancurridosDesdeUltimaNotificacionResolucion, fecha, finalizacionAutomatica);
    }
    
    
    @Override
    public String finalizarProcesoReclamoAutomatico(Session s) throws Exception {
        System.out.println("finalizarProcesoReclamoAutomatico");
        List<TableBeanBinding_Reclamos_Para_Finalizar> listaReclamosParaFinalizar = buscarReclamosParaFinalizar(s);        
        for (TableBeanBinding_Reclamos_Para_Finalizar reclamo : listaReclamosParaFinalizar) {            
            TbReclamo tbReclamo = (TbReclamo) s.get(TbReclamo.class, reclamo.getNum_reclamo());                        
            System.out.println("tbReclamo.getIdCorrReclamo: " + tbReclamo.getIdCorrReclamo());
            finalizarProcesoReclamo(s, tbReclamo, Parametro.IdTipoFinalizacionReclamoT_PLAZO_IMPUGNACION_RESOLUCION_VENCIDO, reclamo.getPeriodos_reclamados(), null, tbReclamo.getIdCorrReclamo().toString(), false, reclamo.getDias_transcurridos_notificacion_ultima_resolucion(), Boolean.TRUE);                        
        }
        return "SE FINALIZARON " + listaReclamosParaFinalizar.size() + " RECLAMO(S) AUTOMÁTICAMENTE";
    }
    
    public void registrarOperacionFinalizacionAutomatica(Session s, Date fecha, TbReclamo tbReclamo, String recibos){
        TbReclamoOperaciones tbReclamoOperaciones = new TbReclamoOperaciones();
        tbReclamoOperaciones.setIdTipoOperacionProcesoReclamoT(Parametro.idTipoOperacionProcesoReclamoT_FINALIZAR_RECLAMO.getInt());//FINALIZACION AUTOMATICA
        tbReclamoOperaciones.setFechaOperacion(fecha);
        tbReclamoOperaciones.setIdCorrReclamo(tbReclamo.getIdCorrReclamo());
        tbReclamoOperaciones.setNumInscripcion(tbReclamo.getTbSuministro() == null ? null : tbReclamo.getTbSuministro().getNumInscripcion());
        tbReclamoOperaciones.setRecibosReclamo(recibos);
        tbReclamoOperaciones.setIdUsuario(Parametro.idUsuarioSistema_USUARIO_SISTEMA_1.getVal());
        tbReclamoOperaciones.setNombreUsuario(Parametro.idUsuarioSistema_USUARIO_SISTEMA_1.getDescripcion());
        tbReclamoOperaciones.setObservaciones(tbReclamo.getObservacionFin());
        s.save(tbReclamoOperaciones);
        s.flush();
    }
    
    private void registrarComportamientoComercialFinalizacionReclamo(Session s, TbReclamo tbReclamo, Parametro tipoFinalizacionReclamo, String numDocumentoFinalizacion, Integer diasTrancurridosDesdeUltimaNotificacionResolucion, Date fecha, Boolean finalizacionAutomatica) throws Exception {            
        if(tbReclamo.getTbSuministro() != null) {        
            String usuario = (finalizacionAutomatica) ? "" : ". POR USUARIO " + servicioUsuario.getDniUsuario() + " - " + servicioUsuario.getUsuarioLogueado();
            TbComportamientoComercial comportamientoComercial = new TbComportamientoComercial();
            String diasTrancurridosDesdeUltimaNotificacionResolucionAux = Parametro.IdTipoFinalizacionReclamoT_PLAZO_IMPUGNACION_RESOLUCION_VENCIDO.equals(tipoFinalizacionReclamo) ? " (" + diasTrancurridosDesdeUltimaNotificacionResolucion + " DIA(S)) (AUTOMATICO)" : "";
            comportamientoComercial.setDescripcion("RECLAMO Nro " + tbReclamo.getIdCorrReclamo() + " FINALIZÓ POR " + tipoFinalizacionReclamo.getDescripcion() + diasTrancurridosDesdeUltimaNotificacionResolucionAux + usuario);
            comportamientoComercial.setFechaProceso(fecha);
            comportamientoComercial.setIdTipoAnexo(Parametro.IdAnexo_FINALIZACION_RECLAMO.getVal());
            comportamientoComercial.setNumAnexo(numDocumentoFinalizacion);
            comportamientoComercial.setTbSuministro(tbReclamo.getTbSuministro());
            s.save(comportamientoComercial);
            s.flush();
        }
    }
    
    @Override
    public void verificarAreaReclamoReconsideracionApelacion(Session s, Parametro area, Object recRecApe) {

        String idAreaActual = "";
        String descTipoTabla = "";
        Long idCorrTipoTabla = null;
        TbReclamo tbReclamo = null;

        if (recRecApe instanceof TbReclamo) {
            tbReclamo = (TbReclamo) recRecApe;
            TbSeguimientoReclamos tbSeguimientoReclamosUltimo = buscarUltimoSeguimientoReclamo(s, tbReclamo.getIdCorrReclamo());
            idAreaActual = tbSeguimientoReclamosUltimo.getIdAreaSiguienteT();
            descTipoTabla = "RECLAMO";
            idCorrTipoTabla = tbReclamo.getIdCorrReclamo();
        }
        if (recRecApe instanceof TbRecursoReconsideracion) {
            TbRecursoReconsideracion tbRecursoReconsideracion = (TbRecursoReconsideracion) recRecApe;
            tbReclamo = tbRecursoReconsideracion.getTbReclamo();
            TbSeguimientoRecursoReconsideracion tbSeguimientoRecursoReconsideracionUltimo = buscarUltimoSeguimientoRecursoReconsideracion(s, tbRecursoReconsideracion.getIdCorrRecursoReconsideracion());
            idAreaActual = tbSeguimientoRecursoReconsideracionUltimo.getIdAreaSiguienteT();
            descTipoTabla = "RECONDERACIÓN";
            idCorrTipoTabla = tbRecursoReconsideracion.getIdCorrRecursoReconsideracion();
        }
        if (recRecApe instanceof TbRecursoApelacion) {
            TbRecursoApelacion tbRecursoApelacion = (TbRecursoApelacion) recRecApe;
            tbReclamo = tbRecursoApelacion.getTbReclamo();
            TbSeguimientoRecursoApelacion tbSeguimientoRecursoApelacionUltimo = buscarUltimoSeguimientoRecursoApelacion(s, tbRecursoApelacion.getIdCorrRecursoApelacion());
            idAreaActual = tbSeguimientoRecursoApelacionUltimo.getIdAreaSiguienteT();
            descTipoTabla = "APELACIÓN";
            idCorrTipoTabla = tbRecursoApelacion.getIdCorrRecursoApelacion();
        }
        if (recRecApe instanceof TbQueja){
            TbQueja tbQueja= (TbQueja) recRecApe;
            TbSeguimientoQuejas tbSeguimientoQuejasUltimo = tbQuejaFacadeLocal.buscarUltimoSeguimientoQueja(s, tbQueja.getIdCorrQueja());
            idAreaActual = tbSeguimientoQuejasUltimo.getIdAreaSiguienteT();
            descTipoTabla = "QUEJA";
            idCorrTipoTabla = tbQueja.getIdCorrQueja();
        }
        if(tbReclamo!=null)
            if (Boolean.TRUE == tbReclamo.getFlagReclamoFinalizado())throw new ExceptionReclamos(tbReclamo.getObservacionFin());
        
        if (!area.getVal().equals(idAreaActual)) throw new ExceptionReclamos(descTipoTabla + " Nro " + idCorrTipoTabla + " se encuentra en " + Parametro.getArea(String.valueOf(idAreaActual)).getDescripcion() + ". Debe Derivarse a " + area.getDescripcion());
    }
    
    @Override
    public TbNegociacion obtenerTbNegociacionParaGenerarRecibosRefacturados(TbReclamo tbReclamo, TbRecursoReconsideracion tbRecursoReconsideracion, TbSolicitudAplicacion tbSolicitudAplicacion) {
        TbNegociacion tbNegociacion = tbReclamo.getTbNegociacion();
        if (tbSolicitudAplicacion != null) {
            TbRecursoReconsideracion tbRecursoReconsideracionAux = tbReclamo.getTbRecursoReconsideracion();
            if (tbRecursoReconsideracionAux != null) {
                TbNegociacion tbNegociacionAux = tbRecursoReconsideracionAux.getTbNegociacion();
                if (tbNegociacionAux != null) tbNegociacion = tbNegociacionAux;
            }
        } else 
            if (tbRecursoReconsideracion != null) tbNegociacion = tbRecursoReconsideracion.getTbNegociacion();       
        return tbNegociacion;
    }
    
    // basado en sp f_verificar_notificacion_resolucion
    @Override
    public void verificarNotificacionResolucion(Session s, TbReclamo tbReclamo) throws Exception{ //ESTA FUNCION DEBE SER IGUAL f_verificar_notifiacion_resolucion
        
        String mensajeResolucion = "";
        String mensajeResolucionReclamo = "";
        String mensajeResolucionRecursoReconsideracion = "";
        //String fechaMinima = "27/12/2017";
        Date fechaMinima = new Fecha("01/01/2018").getDate();
        Date fechaReclamo = tbReclamo.getFechaReclamo();        
        if(Fecha.getDiff(fechaReclamo, fechaMinima, Fecha.CHAR_DAY) >= 0){                        
            TbNegociacion tbNegociacionReclamo = tbReclamo.getTbNegociacion();
//            if(tbNegociacionReclamo != null && (tbNegociacionReclamo.getFlagClienteDesacuerdo() || tbNegociacionReclamo.getFlagClienteDesacuerdoParcial())){
            if(tbNegociacionReclamo != null){
                TbReclamosResoluciones tbReclamosResolucionesReclamo = tbNegociacionReclamo.getTbReclamosResoluciones();
                if(Boolean.TRUE.equals(tbNegociacionReclamo.getFlagTieneResolucion()) && tbReclamosResolucionesReclamo != null)                
                    if(Boolean.FALSE.equals(tbReclamosResolucionesReclamo.getFlagNotificado()) || tbReclamosResolucionesReclamo.getFlagNotificado() == null)
                        mensajeResolucionReclamo += "RESOLUCIÓN DE NEGOCIACIÓN DE RECLAMO Nro " + tbReclamo.getIdCorrReclamo() + " NO NOTIFICADO"; 
            }
            TbRecursoReconsideracion tbRecursoReconsideracion = tbReclamo.getTbRecursoReconsideracion();
            if(tbRecursoReconsideracion != null){
                TbNegociacion tbNegociacionRecursoReconsideracion = tbRecursoReconsideracion.getTbNegociacion();
                if(tbNegociacionRecursoReconsideracion != null){
                    TbReclamosResoluciones tbReclamosResolucionesRecursoResconsideracion = tbNegociacionRecursoReconsideracion.getTbReclamosResoluciones();
                    if(Boolean.TRUE.equals(tbNegociacionRecursoReconsideracion.getFlagTieneResolucion()) &&  tbReclamosResolucionesRecursoResconsideracion != null)
                        if(Boolean.FALSE.equals(tbReclamosResolucionesRecursoResconsideracion.getFlagNotificado()) || tbReclamosResolucionesRecursoResconsideracion.getFlagNotificado() == null)
                            mensajeResolucionRecursoReconsideracion += "RESOLUCIÓN DE NEGOCIACIÓN DE RECONSIDERACION Nro " + tbRecursoReconsideracion.getIdCorrRecursoReconsideracion() + " NO NOTIFICADO";            
                }
            }
            mensajeResolucion = (mensajeResolucionReclamo.length() > 0 &&  mensajeResolucionRecursoReconsideracion.length() > 0) ? mensajeResolucionReclamo + " Y " + mensajeResolucionRecursoReconsideracion: mensajeResolucionReclamo + mensajeResolucionRecursoReconsideracion;
            if(mensajeResolucion.length() > 0 ) throw new ExceptionComercial(mensajeResolucion);
        }                      
    }
    
    @Override
    public void derivarReclamoReconsideracionApelacion(Session s, Object reclamoReconsideracionApelacion,  Parametro areaDerivar, String tareaAreaActual, String tareaAreaSiguiente) throws Exception {
                
        if (reclamoReconsideracionApelacion instanceof TbReclamo) {            
            TbSeguimientoReclamos tbSeguimientoReclamosUltimo = null;
            TbReclamo tbReclamo = (TbReclamo) reclamoReconsideracionApelacion;
            tbSeguimientoReclamosUltimo = buscarUltimoSeguimientoReclamo(s, tbReclamo.getIdCorrReclamo());
            if (tbSeguimientoReclamosUltimo == null) throw new ExceptionComercial("SEGUIMIENTO DE RECLAMOS NO ENCONTRADO.");                        
            String idAreaSiguiente = (areaDerivar == null) ? tbSeguimientoReclamosUltimo.getIdAreaSiguienteT() : areaDerivar.getVal();
            
            Date fecha = Calendar.getInstance().getTime();
            TbSeguimientoReclamos tbSeguimientoReclamos = new TbSeguimientoReclamos();
            tbSeguimientoReclamos.setFechaSeguimiento(fecha);
            tbSeguimientoReclamos.setFechaTareaRealizada(fecha);
            tbSeguimientoReclamos.setIdAreaActualT(tbSeguimientoReclamosUltimo.getIdAreaSiguienteT());
            tbSeguimientoReclamos.setTareaAreaActual(tareaAreaActual);
            tbSeguimientoReclamos.setIdAreaSiguienteT(idAreaSiguiente);
            tbSeguimientoReclamos.setTareaAreaSiguiente(tareaAreaSiguiente);
            tbSeguimientoReclamos.setIdUsuario(servicioUsuario.getDniUsuario());
            tbSeguimientoReclamos.setTbReclamo(tbReclamo);
            s.save(tbSeguimientoReclamos);
                        
            tbReclamo.setNumSeguimientoUlt(tbSeguimientoReclamos.getIdCorrSeguimientoReclamos().intValue());
            tbReclamo.setFechaSeguimientoUlt(fecha);
            s.merge(tbReclamo);            
            s.flush();            

        } else {
            if (reclamoReconsideracionApelacion instanceof TbRecursoReconsideracion) {                
                TbSeguimientoRecursoReconsideracion tbSeguimientoRecursoReconsideracionUltimo = null;
                TbRecursoReconsideracion tbRecursoReconsideracion = (TbRecursoReconsideracion) reclamoReconsideracionApelacion;
                tbSeguimientoRecursoReconsideracionUltimo = buscarUltimoSeguimientoRecursoReconsideracion(s, tbRecursoReconsideracion.getIdCorrRecursoReconsideracion());
                if (tbSeguimientoRecursoReconsideracionUltimo == null) throw new ExceptionComercial("SEGUIMIENTO DE RECURSO DE RECONSIDERACIÓN NO ENCONTRADO.");                
                String idAreaSiguiente = (areaDerivar == null) ? tbSeguimientoRecursoReconsideracionUltimo.getIdAreaSiguienteT() : areaDerivar.getVal();
                
                Date fecha = Calendar.getInstance().getTime();
                TbSeguimientoRecursoReconsideracion tbSeguimientoRecursoReconsideracion = new TbSeguimientoRecursoReconsideracion();
                tbSeguimientoRecursoReconsideracion.setFechaSeguimiento(fecha);
                tbSeguimientoRecursoReconsideracion.setFechaTareaRealizada(fecha);
                tbSeguimientoRecursoReconsideracion.setIdAreaActualT(tbSeguimientoRecursoReconsideracionUltimo.getIdAreaSiguienteT());
                tbSeguimientoRecursoReconsideracion.setTareaAreaActual(tareaAreaActual);                
                tbSeguimientoRecursoReconsideracion.setIdAreaSiguienteT(idAreaSiguiente);
                tbSeguimientoRecursoReconsideracion.setTareaAreaSiguiente(tareaAreaSiguiente);
                tbSeguimientoRecursoReconsideracion.setIdUsuario(servicioUsuario.getDniUsuario());
                tbSeguimientoRecursoReconsideracion.setTbRecursoReconsideracion(tbRecursoReconsideracion);
                s.save(tbSeguimientoRecursoReconsideracion);
                
                //TbRecursoReconsideracion tbRecursoReconsideracion = tbRecursoReconsideracionFacadeLocal.find(s, tbRecursoReconsideracionAux.getIdCorrRecursoReconsideracion());
                tbRecursoReconsideracion.setNumSeguimientoUlt(tbSeguimientoRecursoReconsideracion.getIdCorrSeguimientoRecursoReconsideracion().intValue());
                tbRecursoReconsideracion.setFechaSeguimientoUlt(fecha);
                s.merge(tbRecursoReconsideracion);                
                s.flush();                
            } else {
                if (reclamoReconsideracionApelacion instanceof TbRecursoApelacion) {                
                TbSeguimientoRecursoApelacion tbSeguimientoRecursoApelacionUltimo = null;
                TbRecursoApelacion tbRecursoApelacion = (TbRecursoApelacion) reclamoReconsideracionApelacion;
                tbSeguimientoRecursoApelacionUltimo = buscarUltimoSeguimientoRecursoApelacion(s, tbRecursoApelacion.getIdCorrRecursoApelacion());
                if (tbSeguimientoRecursoApelacionUltimo == null) throw new ExceptionComercial("SEGUIMIENTO DE RECURSO DE APELACION NO ENCONTRADO.");
                String idAreaSiguiente = (areaDerivar == null) ? tbSeguimientoRecursoApelacionUltimo.getIdAreaSiguienteT() : areaDerivar.getVal();
                
                Date fecha = Calendar.getInstance().getTime();
                TbSeguimientoRecursoApelacion tbSeguimientoRecursoApelacion = new TbSeguimientoRecursoApelacion();
                tbSeguimientoRecursoApelacion.setFechaSeguimiento(fecha);
                tbSeguimientoRecursoApelacion.setFechaTareaRealizada(fecha);
                tbSeguimientoRecursoApelacion.setIdAreaActualT(tbSeguimientoRecursoApelacionUltimo.getIdAreaSiguienteT());
                tbSeguimientoRecursoApelacion.setTareaAreaActual(tareaAreaActual);                
                tbSeguimientoRecursoApelacion.setIdAreaSiguienteT(idAreaSiguiente);
                tbSeguimientoRecursoApelacion.setTareaAreaSiguiente(tareaAreaSiguiente);
                tbSeguimientoRecursoApelacion.setIdUsuario(servicioUsuario.getDniUsuario());
                tbSeguimientoRecursoApelacion.setTbRecursoApelacion(tbRecursoApelacion);
                s.save(tbSeguimientoRecursoApelacion);
                
                //TbRecursoApelacion tbRecursoApelacion = tbRecursoApelacionFacadeLocal.find(s, tbRecursoApelacion.getIdCorrRecursoApelacion());
                tbRecursoApelacion.setNumSeguimientoUlt(tbSeguimientoRecursoApelacion.getIdCorrSeguimientoRecursoApelacion().intValue());
                tbRecursoApelacion.setFechaSeguimientoUlt(fecha);
                s.merge(tbRecursoApelacion);                
                s.flush();                
                }
                else{
                    System.out.println("derivarReclamoReconsideracionApelacion sin valor");
                }
            }
        }
    }   
    
    private void liberarConsumosSuministroPorReclamo(Session s, TbReciboFacturacion tbReciboFacturacion) {
        List<TbHistoricoConsumos> listaTbHistoricoConsumos = null;
        listaTbHistoricoConsumos = s.getNamedQuery("TbHistoricoConsumos.findBySuministroPeriodo").setParameter("numInscripcion", tbReciboFacturacion.getTbSuministro().getNumInscripcion()).setParameter("idPeriodoAnio", tbReciboFacturacion.getAnioFacturacion()).setParameter("idPeriodoMes", tbReciboFacturacion.getMesFacturacion()).list();
        if (listaTbHistoricoConsumos != null && !listaTbHistoricoConsumos.isEmpty()) {
            for (TbHistoricoConsumos tbHistoricoConsumos : listaTbHistoricoConsumos) {
                Parametro param = Parametro.getTipoOrigenConsumo(tbHistoricoConsumos.getIdOrigenConsumoT());
                if (param != null && param.equals(Parametro.IdOrigenConsumo_DifLecturas)) {
                    tbHistoricoConsumos.setFlagReclamo(Boolean.FALSE);
                    s.merge(tbHistoricoConsumos);
                }
            }
        }
    }
    
    @Override
    public void verificarTieneQueja(TbReclamo tbReclamo) {
        if (tbReclamo == null) throw new ExceptionComercial("RECLAMO NO EXISTE.");
        if (Boolean.TRUE.equals(tbReclamo.getFlagTieneQueja()) && !Boolean.TRUE.equals(tbReclamo.getFlagQuejaAtendida())) throw new ExceptionComercial("RECLAMO " + tbReclamo.getIdCorrReclamo() + " TIENE LA QUEJA NÓ " + tbReclamo.getIdCorrQueja() + " EN CURSO");
    }
    
//    @Override
//    public void finalizarProcesoQueja(Session s, TbQueja tbQueja, Parametro tipoFinalizacionQueja) {
//        TbSeguimientoQuejas tbSeguimientoQuejas = new TbSeguimientoQuejas();
//        tbSeguimientoQuejas.setTbQueja(tbQueja);
//        tbSeguimientoQuejas.setFechaTareaRealizada(new Date());
//        tbSeguimientoQuejas.setIdAreaActualT(Parametro.IdArea_FACTURACION.getVal());
//        tbSeguimientoQuejas.setTareaAreaActual(tipoFinalizacionQueja.getDescripcion());
//        tbSeguimientoQuejas.setIdAreaSiguienteT(Parametro.IdArea_CLIENTE.getVal());
//        tbSeguimientoQuejas.setTareaAreaSiguiente("ARCHIVAR");
//        tbSeguimientoQuejas.setFechaSeguimiento(new Date());
//        tbSeguimientoQuejas.setIdUsuario(servicioUsuario.getDniUsuario());
//        s.save(tbSeguimientoQuejas);
//        tbQueja.setNumSeguimientoUlt(tbSeguimientoQuejas.getIdCorrSeguimientoQuejas().intValue());
//        tbQueja.setFechaSeguimientoUlt(tbSeguimientoQuejas.getFechaSeguimiento());
//        tbQueja.setIdEstadoQuejaT(Parametro.IdEstadoQueja_ATENDIDO.getVal());
//        tbQueja.setFechaFinalizacionQueja(new Date());
//        tbQueja.setTipoFinalizacionQueja(tipoFinalizacionQueja.getVal());
//        tbQueja.setIdUsuarioFinalizacionQueja(servicioUsuario.getDniUsuario());
//        s.merge(tbQueja);
//        s.flush();
//    }
    
    public void notificarPorCorreoFinalizacionReclamo(Session s, TbReclamo tbReclamo, Parametro tipoFinalizacionReclamo, Integer diasTrancurridosDesdeUltimaNotificacionResolucion, Date fecha, Boolean finalizacionAutomatica) throws Exception{
        if(Parametro.IdTipoFinalizacionReclamoT_PLAZO_IMPUGNACION_RESOLUCION_VENCIDO.equals(tipoFinalizacionReclamo)){
            //servicioListas.cargaListasGlobales(); // no funciona, se debe llamar desde el MyServletContextListener
            //DERIVACION                        
            TbSeguimientoReclamos tbSeguimientoReclamosUltimo = buscarUltimoSeguimientoReclamo(s, tbReclamo.getIdCorrReclamo());
            if (tbSeguimientoReclamosUltimo == null) throw new ExceptionComercial("SEGUIMIENTO DE RECLAMO NO ENCONTRADO.");                                                
            String emailSolicitante = tbReclamo.getTbReclamoSolicitante().getEmail() == null ?  null : tbReclamo.getTbReclamoSolicitante().getEmail().trim();
            if(emailSolicitante != null && !emailSolicitante.isEmpty()){            
                //SEGUIMIENTO
                String tarea = "SE NOTIFICÓ AL EMAIL " + emailSolicitante + " LA FINALIZACION DE RECLAMO Nro " + tbReclamo.getIdCorrReclamo();
                TbSeguimientoReclamos tbSeguimientoReclamos = new TbSeguimientoReclamos();
                tbSeguimientoReclamos.setFechaSeguimiento(fecha);
                tbSeguimientoReclamos.setFechaTareaRealizada(fecha);
                tbSeguimientoReclamos.setIdAreaActualT(tbSeguimientoReclamosUltimo.getIdAreaSiguienteT());
                tbSeguimientoReclamos.setTareaAreaActual(tarea);
                tbSeguimientoReclamos.setIdAreaSiguienteT(tbSeguimientoReclamosUltimo.getIdAreaSiguienteT());
                tbSeguimientoReclamos.setTareaAreaSiguiente("SEGUIR CON PROCESO.");
                tbSeguimientoReclamos.setIdUsuario(Parametro.idUsuarioSistema_USUARIO_SISTEMA_1.getVal());
                tbSeguimientoReclamos.setTbReclamo(tbReclamo);
                s.save(tbSeguimientoReclamos);            
                tbReclamo.setNumSeguimientoUlt(tbSeguimientoReclamos.getIdCorrSeguimientoReclamos().intValue());
                tbReclamo.setFechaSeguimientoUlt(fecha);
                s.merge(tbReclamo);                
                s.flush();

                //COMPORTAMIENTO COMERCIAL
                if(tbReclamo.getTbSuministro() != null) {                    
                    String usuario = (finalizacionAutomatica) ? "" : ". POR USUARIO " + servicioUsuario.getDniUsuario() + " - " + servicioUsuario.getUsuarioLogueado();
                    String diasTrancurridosDesdeUltimaNotificacionResolucionAux = Parametro.IdTipoFinalizacionReclamoT_PLAZO_IMPUGNACION_RESOLUCION_VENCIDO.equals(tipoFinalizacionReclamo) ? " (" + diasTrancurridosDesdeUltimaNotificacionResolucion + " DIA(S))" : "";
                    TbComportamientoComercial comportamientoComercial = new TbComportamientoComercial();                
                    comportamientoComercial.setDescripcion("SE NOTIFICO AL CORREO " + emailSolicitante + " LA FINALIZACION DEL PROCESO DE RECLAMO Nro " + tbReclamo.getIdCorrReclamo() + " POR " + tipoFinalizacionReclamo.getDescripcion() + diasTrancurridosDesdeUltimaNotificacionResolucionAux + usuario);
                    comportamientoComercial.setFechaProceso(fecha);
                    comportamientoComercial.setIdTipoAnexo(Parametro.IdAnexo_ENVIO_EMAIL_SOLICITANTE_NOTIFICACION_FINALIZACION_PROCESO_RECLAMO.getVal());
                    comportamientoComercial.setNumAnexo(tbReclamo.getIdCorrReclamo().toString());
                    comportamientoComercial.setTbSuministro(tbReclamo.getTbSuministro());
                    s.save(comportamientoComercial);
                    s.flush();
                }

                //ENVIO DE CORREO
                String emailZonal = servicioUsuario.getEmailZonal(tbReclamo.getIdProvinciaSuministro()); //"atencionclientegraupiura@epsgrau.com.pe"
                String passwordZonal = servicioUsuario.getPasswordEmailZonal(tbReclamo.getIdProvinciaSuministro()); // "Eps.Gr@u.Piura.2022"
                String tituloEmailASolicitante = "NOTIFICACIÓN DE LA FINALIZACIÓN DEL PROCESO DEl RECLAMO Nro " + tbReclamo.getIdCorrReclamo();
                Map<String, Object> parametrosEmail = new HashMap<String, Object>();
                String desNumInscripcion = tbReclamo.getTbSuministro() == null ? "" : " DEL SUMINISTRO Nro " + tbReclamo.getTbSuministro().getNumInscripcion();
                String descProvincia = servicioUsuario.getDescripcionProvincia(tbReclamo.getIdProvinciaSuministro()); // getSesionSisgecoSeguridad            
                String descDistrito = servicioUsuario.getDescripcionDistrito(tbReclamo.getIdProvinciaSuministro(), tbReclamo.getIdDistritoSuministro());
                parametrosEmail.put("MENSAJE", Constantes.FR_MENSAJE_CUERPO_EMAIL_REGISTRO + tbReclamo.getIdCorrReclamo() + desNumInscripcion + " DE " + descProvincia + " - " + descDistrito);
                parametrosEmail.put("SUB_MENSAJE", Constantes.getFRMensajeCuerpoEmail(tbReclamo.getIdCorrReclamo(), tbReclamo.getTbTipoReclamoProblema().getDescripcion(), Fecha.cambiarFormatoInmediato(tbReclamo.getFechaReclamo(), Fecha.DATE_FORMAT_DEFAULT)));
                String mensaje = plantillaServicio.procesarPlantilla(Constantes.PLANTILLA_RESPUESTA_REGISTRO_ACTA_NEGOCIACION, parametrosEmail);
                if (!mensajero.sendEmailDesdeNuevoCorreo(emailZonal, passwordZonal, emailSolicitante, tituloEmailASolicitante, mensaje, null, null, null, null)) throw new ExceptionComercial("OCURRIÓ UN ERROR AL ENVIAR CORREO POR FINALIZACION DE RECLAMO");
                if (!mensajero.sendEmailDesdeNuevoCorreo(emailZonal, passwordZonal, Constantes.CORREO_SISGECO, tituloEmailASolicitante, mensaje, null, null, null, null)) throw new ExceptionComercial("OCURRIÓ UN ERROR AL ENVIAR CORREO POR FINALIZACION DE RECLAMO");            
            }
        }
    }
}
