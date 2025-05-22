/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package reclamos.business;

import catastro.dao.AdministrarSuministroDAOLocal;
import comercial.dao.entity.TbReclamoFacadeLocal;
import comercial.dao.entity.TbRecursoApelacionFacadeLocal;
import comercial.dao.entity.TbRecursoReconsideracionFacadeLocal;
import comercial.dao.entity.TbSeguimientoRecursoReconsideracionFacadeLocal;
import comercial.entity.TbCliente;
import comercial.entity.TbClienteOficinaVirtual;
import comercial.entity.TbClientePK;
import comercial.entity.TbNegociacion;
import comercial.entity.TbObjetoTipo;
import comercial.entity.TbPredio;
import comercial.entity.TbReciboFacturacion;
import comercial.entity.TbReclamo;
import comercial.entity.TbReclamoDetalleRecibos;
import comercial.entity.TbReclamoInspeccionExterna;
import comercial.entity.TbReclamoInspeccionInterna;
import comercial.entity.TbReclamoInspeccionPersona;
import comercial.entity.TbReclamoMedidorPc;
import comercial.entity.TbReclamoMesesReclamados;
import comercial.entity.TbReclamoPruebas;
import comercial.entity.TbReclamoSolicitante;
import comercial.entity.TbReclamosResoluciones;
import comercial.entity.TbReclamosResolucionesExtemporaneas;
import comercial.entity.TbRecursoApelacion;
import comercial.entity.TbRecursoReconsideracion;
import comercial.entity.TbRecursoReconsideracionDetalleRecibos;
import comercial.entity.TbRecursoReconsideracionMesesReclamados;
import comercial.entity.TbRecursoReconsideracionPruebas;
import comercial.entity.TbRecursoReconsideracionSolicitante;
import comercial.entity.TbSeguimientoRecursoReconsideracion;
import comercial.entity.TbSuministro;
import comercial.entity.TbSuministroTitular;
import comercial.entity.TbTipoReclamoProblema;
import comercial.helper.Parametro;
import comercial.helper.Sesion;
import exceptions.ExceptionComercial;
import exceptions.ExceptionReclamos;
import helper.Fecha;
import helper.Funciones;
import helper.OrdenaListas;
import java.math.BigInteger;
import java.text.ParseException;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Collection;
import java.util.Collections;
import java.util.Date;
import java.util.GregorianCalendar;
import java.util.List;
import java.util.StringTokenizer;
import java.util.logging.Level;
import org.hibernate.Session;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import pojo.DatosDerivarReclamo;
import pojo.ReclamoAtencion;
import pojo.ReclamoParaReconsideracion;
import reclamos.dao.ReclamoDaoLocal;
import reclamos.dao.ReconsideracionDaoLocal;
import seguridad.servicios.ServicioUsuario;
import servicio.Listas;
import servicio.ServicioListas;
import servicio.ServicioParametros;
import sisgeco.seguridad.entity.TbUsuario;
import to.TO_Cliente;
import to.TO_ReciboFacturacion;
import to.TO_RecorridoReclamo;
import to.TO_SeguimientoReclamo;

/**
 *
 * @author pjatoche
 */
public class ReconsideracionBusiness implements ReconsideracionBusinessLocal {

    @Autowired
    private ServicioListas servicioListas;
    @Autowired
    private ServicioUsuario servicioUsuario;
    @Autowired
    private TbReclamoFacadeLocal tbReclamoFacadeLocal;
    @Autowired
    private ReclamoDaoLocal reclamoDaoLocal;
    @Autowired
    private ReclamosBusinessLocal reclamosBusinessLocal;
    @Autowired
    private TbRecursoReconsideracionFacadeLocal tbRecursoReconsideracionFacadeLocal;
    @Autowired
    private TbRecursoApelacionFacadeLocal tbRecursoApelacionFacadeLocal;
    @Autowired
    private TbSeguimientoRecursoReconsideracionFacadeLocal tbSeguimientoRecursoRecosideracionFacadeLocal;
    @Autowired
    private ReconsideracionDaoLocal reconsideracionDaoLocal;
    @Autowired
    private AdministrarSuministroDAOLocal suministroDAOLocal;
    @Autowired
    private ServicioParametros servicioParametros;
    private static Logger verlog = LoggerFactory.getLogger(ReconsideracionBusiness.class);

    @Override
    public ReclamoParaReconsideracion buscarDatosReclamoParaReconsideracion(long numReclamo, int idTipoPlataformaT, String idTipoDocumento, String numDocumento) throws ExceptionComercial, Exception {
        Session s = null;
        ReclamoParaReconsideracion reconsideracion = null;
        try {
            s = Sesion.getSesionComercial();
            TbReclamo tbReclamo = tbReclamoFacadeLocal.find(s, numReclamo);
            // verificarTbReclamoIngresadoPorOV(s, tbReclamo, idTipoPlataformaT, idTipoDocumento, numDocumento);
            verificarTbReclamoParaReconsideracion(tbReclamo);
            tbReclamoFacadeLocal.verificarNotificacionResolucion(s, tbReclamo);
            reconsideracion = generarReclamoParaReconsideracion(s, tbReclamo, idTipoPlataformaT, idTipoDocumento, numDocumento);
        } catch (Exception e) {
            throw e;
        } finally {
            Sesion.cerrarSession(s);
        }
        return reconsideracion;
    }

    private ReclamoParaReconsideracion generarReclamoParaReconsideracion(Session s, TbReclamo tbReclamo, int idTipoPlataformaT, String idTipoDocumento, String numDocumento) throws Exception {
        ReclamoParaReconsideracion reconsideracion = null;
        if (tbReclamo != null) {
            reconsideracion = new ReclamoParaReconsideracion();
            TbReclamoSolicitante tbReclamoSolicitante = tbReclamo.getTbReclamoSolicitante();
            TbTipoReclamoProblema tbTipoReclamoProblema = tbReclamo.getTbTipoReclamoProblema();
            List<String> listaPruebasReclamo = new ArrayList<String>(0);
            String nombres = tbReclamoSolicitante.getNombres();
            String apMaterno = tbReclamoSolicitante.getApMaterno();
            String apPaterno = tbReclamoSolicitante.getApPaterno();
            Date fecha = tbReclamo.getFechaReclamo();
            Date hora = tbReclamo.getHoraReclamo();
            String fechaHora = fecha.toString() + " " + hora.toString();
            String nombreCompleto = Funciones.getNombreCompleto(nombres, apPaterno, apMaterno);
            String idEstadoReclamoT = tbReclamo.getIdEstadoReclamoT();
            Parametro estadoReclamo = Parametro.getEstadoReclamo(idEstadoReclamoT);

            TbNegociacion tbNegociacion = tbReclamo.getTbNegociacion();
            TbReclamosResoluciones tbReclamosResoluciones = tbNegociacion.getTbReclamosResoluciones();
            String fechaNotificacionResolucion = null, fechaMaxNotificacionResolucionRecursoReconsideracion = null;
            if(tbReclamosResoluciones != null){
                Fecha fechaResolucion = new Fecha(tbReclamosResoluciones.getFechaProceso());
                int diasNotificacionResolucionReclamo = 10;
                fechaNotificacionResolucion = Funciones.obtenerFechaVencimientoSoloDíasHabiles(fechaResolucion, diasNotificacionResolucionReclamo);
                Fecha fechaActual = new Fecha();
                int diasMaxNotificarResolucionRecursoReconsideracion = Parametro.numDiasMaximoParaAtenderReconsideracion.getInt() + Parametro.NumDiasMaximoParaNotificarResolucion.getInt(); // 15 días para resolver y 10 días para notificar
                fechaMaxNotificacionResolucionRecursoReconsideracion = Funciones.obtenerFechaVencimientoSoloDíasHabiles(fechaActual, diasMaxNotificarResolucionRecursoReconsideracion);
            }            
            reconsideracion.setFechaNotifica(fechaNotificacionResolucion);
            reconsideracion.setFechaMaxNotificaResol(fechaMaxNotificacionResolucionRecursoReconsideracion);
            reconsideracion.setFechaHora(fechaHora);
            reconsideracion.setDescEstadoReclamo(estadoReclamo.getDescripcion());
            reconsideracion.setIdEstadoReclamo(estadoReclamo.getVal());
            //reconsideracion.setPuedeRequerirInspeccion(tbTipoReclamoProblema.isFlagRequiereInspeccion());//OJO SI CAMBIAN EL ESTADO EN LA TABLA ESTE CAMPO NO ESTARIA ACTULIZADO
            //para evitar que se llegue nulo para nuevos tipos con flag isnpeccion opcional(null)
            reconsideracion.setPuedeRequerirInspeccion(tbReclamo.getFechaInspeccion()!=null);
            reconsideracion.setDescTipoReclamoProblema(tbTipoReclamoProblema.getDescripcion());
            reconsideracion.setIdTipoReclamoProblema(tbTipoReclamoProblema.getIdCorrTipoReclamoProblema());
            reconsideracion.setIdTipoReclamoT(tbReclamo.getTbSuministro() == null ? null : tbTipoReclamoProblema.getIdTipoReclamoT());
            reconsideracion.setIdTipoProblemaT(tbTipoReclamoProblema.getIdTipoProblemaT()); //CUANDO SEA RECLAMO POR PROBLEMA
            reconsideracion.setFundamentoReclamo(tbReclamo.getFundamentoReclamo());
            reconsideracion.setNombreCliente(nombres);
            reconsideracion.setApellidoPaterno(apPaterno);
            reconsideracion.setApellidoMaterno(apMaterno);
            reconsideracion.setTelefonoCliente(tbReclamoSolicitante.getTelefono());
            reconsideracion.setEmailCliente(tbReclamoSolicitante.getEmail());
            reconsideracion.setNombreSolicitante(nombreCompleto);
            reconsideracion.setIdTipoDocSolicitante(tbReclamoSolicitante.getIdTipoDocumentoT());
            Parametro docTipoSolicitante=Parametro.getTipoDocumento(tbReclamoSolicitante.getIdTipoDocumentoT());
            reconsideracion.setDescTipoDocSolicitante(docTipoSolicitante.getDescripcion());//
            reconsideracion.setNumDocSolicitante(tbReclamoSolicitante.getIdCliente());            
            reconsideracion.setNumInscripcion(tbReclamo.getTbSuministro() == null ? null : tbReclamo.getTbSuministro().getNumInscripcion());
            reconsideracion.setNumReclamo(tbReclamo.getIdCorrReclamo());            
            reconsideracion.setNumNegociacion(tbNegociacion.getIdCorrNegociacion());
            reconsideracion.setDniNegociador(tbNegociacion.getTbNegociador().getDniNegociador());
            reconsideracion.setFechaProceso(tbReclamosResoluciones == null ? "" : new Fecha(tbReclamosResoluciones.getFechaProceso()).getFecha());

            TbReclamosResoluciones tbReclamosResolucionesTmp = null;
            //Solo hay una resolucion por negociacion            
            //Collection<TbReclamosResoluciones> tbReclamosResoluciones = tbReclamo.getTbNegociacion().getTbReclamosResolucionesCollection();
            /*for (TbReclamosResoluciones tbReclamosResoluciones1 : tbReclamosResoluciones) {
             tbReclamosResolucionesTmp = tbReclamosResoluciones1;
             }*/
            tbReclamosResolucionesTmp = tbReclamo.getTbNegociacion().getTbReclamosResoluciones();

            Collection<TbReclamoPruebas> tbReclamoPruebasCollection = tbReclamo.getTbReclamoPruebasCollection();
            for (TbReclamoPruebas tbReclamoPruebas : tbReclamoPruebasCollection) listaPruebasReclamo.add(tbReclamoPruebas.getDescripcionPrueba());            
            Collections.sort(listaPruebasReclamo);
            List<TO_ReciboFacturacion> listaRecibosDeReclamo = obtenerListaRecibosDeReclamo(tbReclamo);

            reconsideracion.setListaPruebasReclamo(listaPruebasReclamo);
            reconsideracion.setNumResolucionInpugnacion(tbReclamosResolucionesTmp == null ? null : tbReclamosResolucionesTmp.getIdCorrReclamoResolucion());
            reconsideracion.setListaReciboDeReclamo(listaRecibosDeReclamo);
            reconsideracion.setNumDiasTranscToReconsideracion(obtenerNumDiasTranscurridosToPresentarReconsideracion(tbReclamo));

            //int numDiasExtemporaneo = reconsideracion.getNumDiasTranscToReconsideracion() - (Parametro.NumDiasMaximoParaNotificarResolucion.getInt() + Parametro.NumDiasMaximoParaPresentarRecursoReconsideracion.getInt());
            int numDiasExtemporaneo = 0;
            reconsideracion.setEsExtemporaneo((numDiasExtemporaneo > 0));
            reconsideracion.setNumDiasExtemporaneo(numDiasExtemporaneo);            
            reconsideracion.setMaximoTamanoArchivoSubirMB(Integer.parseInt(servicioParametros.getParametro("MAXIMO_TAMANO_ARCHIVO_SUBIR_MB")));
            reconsideracion.setFechaHoraInicioAtencion(Fecha.cambiarFormatoInmediato(Calendar.getInstance().getTime(), Fecha.DATE_FORMAT_NOW_MSEC));
            
            // SE CARGAN LOS DATOS DEL CLIENTE DE OFICINA VIRTUAL
            if (Parametro.idTipoPlataformaT_PAGINA_WEB.getInt() == idTipoPlataformaT) {            
                Long numInscripcion = tbReclamo.getTbSuministro().getNumInscripcion();
                TbClienteOficinaVirtual tbClienteOficinaVirtual = reclamosBusinessLocal.verificarClienteSuministroDeOficinaVirtualValido(s, idTipoDocumento, numDocumento, numInscripcion);
                TO_Cliente cliente = new TO_Cliente(tbClienteOficinaVirtual);
                reconsideracion.setCliente(cliente);
            }   
        }
        return reconsideracion;
    }

    @Override
    public List<TO_ReciboFacturacion> obtenerListaRecibosDeReclamo(TbReclamo tbReclamo) {
        List<TO_ReciboFacturacion> lista = null;
        Collection<TbReclamoDetalleRecibos> tbReclamoDetalleRecibosCollection = tbReclamo.getTbReclamoDetalleRecibosCollection();
        lista = new ArrayList<TO_ReciboFacturacion>(tbReclamoDetalleRecibosCollection.size());
        Collection<TbReclamoMesesReclamados> tbReclamoMesesReclamadosCollection = tbReclamo.getTbReclamoMesesReclamadosCollection();
        fordr:
        for (TbReclamoDetalleRecibos tbReclamoDetalleRecibos : tbReclamoDetalleRecibosCollection) {
            TbReciboFacturacion tbrf = tbReclamoDetalleRecibos.getTbReciboFacturacion();
            for (TbReclamoMesesReclamados tbReclamoMesesReclamados : tbReclamoMesesReclamadosCollection) {
                long numeroDocumento = tbReclamoMesesReclamados.getNumeroDocumento();
                // luego si se implementa reclamo para notas hay qye tener en cuenta y agregarlo al metodo
                if (tbReclamoMesesReclamados.getIdTipoDocumentoPago() == Parametro.IdTipoDocumentoPago_RF.getInt() && tbrf.getIdCorrRecfac() == numeroDocumento) {
                    TO_ReciboFacturacion rf = new TO_ReciboFacturacion();
                    Parametro idEstadoPagoRF = Parametro.getEstadoPagoRF(tbrf.getIdEstadoReciboT());
                    rf.setAnioFacturacion(tbReclamoMesesReclamados.getAnioReclamo());
                    rf.setMesFacturacion(tbReclamoMesesReclamados.getMesReclamo());
                    rf.setIdEstadoReciboT(idEstadoPagoRF.getVal());
                    rf.setDescEstadoReciboT(idEstadoPagoRF.getDescripcion());
                    rf.setNumCodigo(tbrf.getReccolCodigo());
                    rf.setNumSerie(tbrf.getReccolSerie());
                    rf.setNumVerificacion(tbrf.getReccolVerificacion());
                    rf.setCodigoRecibo(tbrf.getReccolSerie() + "-" + tbrf.getReccolCodigo() + "-" + tbrf.getReccolVerificacion());
                    rf.setIdCorrRecFac(tbrf.getIdCorrRecfac());
                    rf.setTipoDocumentoPago(Parametro.IdTipoDocumentoPago_RF.getInt());//Por el momento TipoDocumento = RF
                    rf.setMontoTotal(tbReclamoMesesReclamados.getMonto());
                    rf.setVolumenFacturado((tbrf.getVolumenAgua()==0)?tbrf.getVolumenDesague():tbrf.getVolumenAgua());
                    rf.setIdEstadoOriginalReciboT(tbrf.getFechaCancelado()!=null?Parametro.IdEstadoPagoRF_CANCELADO.getVal():Parametro.IdEstadoPagoRF_PENDIENTE.getVal());
                    rf.setDescEstadoOriginalReciboT(tbrf.getFechaCancelado()!=null?Parametro.IdEstadoPagoRF_CANCELADO.getDescripcion():Parametro.IdEstadoPagoRF_PENDIENTE.getDescripcion());  
                    rf.setFechaEmision(Fecha.cambiarFormatoInmediato(tbrf.getFechaEmision(), Fecha.DATE_FORMAT_DEFAULT));
                    rf.setPeriodoFacturacion(String.format("%02d", rf.getMesFacturacion()) + "/" + rf.getAnioFacturacion());
                    lista.add(rf);
                    continue fordr;
                }
            }
        }
        return lista;
    }

    private void verificarTbReclamoIngresadoPorOV(Session s, TbReclamo tbReclamo, Integer idTipoPlataformaT, String idTipoDocumento, String numDocumento) {
        if (Parametro.idTipoPlataformaT_PAGINA_WEB.getInt() == idTipoPlataformaT) {            
            Long numInscripcion = tbReclamo.getTbSuministro().getNumInscripcion();
            reclamosBusinessLocal.verificarClienteSuministroDeOficinaVirtualValido(s, idTipoDocumento, numDocumento, numInscripcion);
        }        
    }
    
    private void verificarTbReclamoParaReconsideracion(TbReclamo tbReclamo) {
        if (tbReclamo == null) throw new ExceptionComercial("RECLAMO NO EXISTE");                        
        if (Boolean.TRUE.equals(tbReclamo.getFlagReclamoFinalizado())) throw new ExceptionComercial(tbReclamo.getObservacionFin());        
        servicioUsuario.verificarUsuarioProvDist(tbReclamo.getIdProvinciaSuministro(), tbReclamo.getIdDistritoSuministro());        
        String idEstadoReclamoT = tbReclamo.getIdEstadoReclamoT();
        if (!Parametro.IdEstadoReclamo_NEGOCIACION_RECLAMO_REALIZADA.compare(idEstadoReclamoT) && !Parametro.IdEstadoReclamo_APELACION.compare(idEstadoReclamoT)) throw new ExceptionComercial("EL RECLAMO N° " + tbReclamo.getIdCorrReclamo() + " SE ENCUENTRA EN ESTADO: " + Parametro.getEstadoReclamo(idEstadoReclamoT).getDescripcion());
        TbNegociacion tbNegociacion = tbReclamo.getTbNegociacion();
        if (tbNegociacion == null) throw new ExceptionComercial("RECLAMO N° "+ tbReclamo.getIdCorrReclamo()+ " NO CUENTA CON UNA NEGOCIACION");        
        //Solo hay una resolucion por negociacion
        //Collection<TbReclamosResoluciones> tbReclamosResolucionesCollection = tbNegociacion.getTbReclamosResolucionesCollection();
        TbReclamosResoluciones tbReclamosResoluciones = tbNegociacion.getTbReclamosResoluciones();                
        TbRecursoApelacion tbRecursoApelacion = tbReclamo.getTbRecursoApelacion();        
        if (tbRecursoApelacion != null && !tbRecursoApelacion.getIdEstadoApelacionT().equals(Parametro.IdEstadoApelacion_ANULADO.getVal()) && !tbRecursoApelacion.getIdEstadoApelacionT().equals(Parametro.IdEstadoApelacion_RECALIFICADO_RECONSIDERACION.getVal())) 
            throw new ExceptionComercial("RECLAMO N° "+ tbReclamo.getIdCorrReclamo()+ " YA CUENTA CON UN RECURSO DE APELACION N° " + tbRecursoApelacion.getIdCorrRecursoApelacion());        
        TbRecursoReconsideracion tbRecursoReconsideracion = tbReclamo.getTbRecursoReconsideracion();
        if (tbRecursoReconsideracion != null) throw new ExceptionComercial("RECLAMO N° "+ tbReclamo.getIdCorrReclamo()+ " YA CUENTA CON UN RECURSO DE RECONSIDERACIÓN N° " + tbRecursoReconsideracion.getIdCorrRecursoReconsideracion());        
    }
    
    @Override
    public Integer obtenerNumDiasTranscurridosToPresentarReconsideracion(TbReclamo tbReclamo) {
        TbReclamosResoluciones tbReclamosResoluciones = tbReclamo.getTbNegociacion().getTbReclamosResoluciones();
        if (tbReclamosResoluciones != null) {
            Calendar fechaInicial = new GregorianCalendar();
            fechaInicial.setTime(tbReclamosResoluciones.getFechaProceso());
            Calendar fechaFinal = Calendar.getInstance();
            verlog.debug("fecha ini: " + fechaInicial.getTime() + " | fecha fin: " + fechaFinal.getTime());
            return Fecha.numeroDeDiasHabilesEntreFechas(fechaInicial, fechaFinal);
        }
        return -1;
    }

    @Override
    public TO_SeguimientoReclamo buscarSeguimientoRecursoReconsideracion(long numReconsideracion) {
        Session s = null;
        TO_SeguimientoReclamo seguimientoReclamo = null;
        try {
            s = Sesion.getSesionComercial();
            TbRecursoReconsideracion tbRecursoReconsideracion = tbRecursoReconsideracionFacadeLocal.find(s, numReconsideracion);
            if (tbRecursoReconsideracion == null) throw new ExceptionComercial("RECONSIDERACION " + numReconsideracion + " NO EXISTE");            
            TbSuministro tbSuministro = tbRecursoReconsideracion.getTbReclamo().getTbSuministro();
            TbRecursoReconsideracionSolicitante tbRecursoReconsideracionSolicitante = tbRecursoReconsideracion.getTbRecursoReconsideracionSolicitante();
            List<TO_RecorridoReclamo> listaRecorridoReclamos = getRecorridoReclamo(s, tbRecursoReconsideracion);
            String nombreCompleto = Funciones.getNombreCompleto(tbRecursoReconsideracionSolicitante.getNombres(), tbRecursoReconsideracionSolicitante.getApPaterno(), tbRecursoReconsideracionSolicitante.getApMaterno());

            seguimientoReclamo = new TO_SeguimientoReclamo();
            seguimientoReclamo.setIdCliente(tbRecursoReconsideracionSolicitante.getIdCliente());
            seguimientoReclamo.setCliente(nombreCompleto);
            seguimientoReclamo.setDireccion(tbSuministro == null ?  tbRecursoReconsideracion.getTbReclamo().getTbReclamoSolicitante().getDireccionPredio() : tbSuministro.getDireccionPredio());
            seguimientoReclamo.setLista(listaRecorridoReclamos);
            seguimientoReclamo.setFecha(new Fecha(tbRecursoReconsideracion.getFechaRecursoReconsideracion()).getFecha());
            seguimientoReclamo.setTipoDocReclamo(Parametro.IdTipoDocumentoReclamo_RECONSIDERACION.toTO_ObjetoTipo());
            seguimientoReclamo.setNumDocReclamo(numReconsideracion);
            Calendar fecInicio = new GregorianCalendar();
            fecInicio.setTime(tbRecursoReconsideracion.getFechaRecursoReconsideracion());
            Calendar fecFin = Calendar.getInstance();
            seguimientoReclamo.setNumDiasTransc(Fecha.numeroDeDiasHabilesEntreFechas(fecInicio, fecFin));
            Parametro par = Parametro.getEstadoReconsideracion(tbRecursoReconsideracion.getIdEstadoReconsideracionT());
            seguimientoReclamo.setDesEstadoReclamo(par.getDescripcion());
            seguimientoReclamo.setNumInscripcion(tbSuministro == null ? null : tbSuministro.getNumInscripcion());
        } finally {
            Sesion.cerrarSession(s);
        }
        return seguimientoReclamo;
    }

    private List<TO_RecorridoReclamo> getRecorridoReclamo(Session s, TbRecursoReconsideracion tbRecursoReconsideracion) {
        List<TO_RecorridoReclamo> listaRecorrido = null;
        List<TbSeguimientoRecursoReconsideracion> listaTbSeguimientoRecursoRecosideracions = new ArrayList<TbSeguimientoRecursoReconsideracion>(tbRecursoReconsideracion.getTbSeguimientoRecursoRecosideracionCollection());
        OrdenaListas.ordenarTbSeguimientoRecursoRecosideracion(listaTbSeguimientoRecursoRecosideracions, true);
        if (listaTbSeguimientoRecursoRecosideracions != null) {
            listaRecorrido = new ArrayList<TO_RecorridoReclamo>(listaTbSeguimientoRecursoRecosideracions.size());
            List<TbObjetoTipo> objetoTipos = servicioListas.getListaTipoAreaSolicitud();
            for (TbSeguimientoRecursoReconsideracion tbSeguimientoRecursoRecosideracion : listaTbSeguimientoRecursoRecosideracions) {
                
                String idUsuario=tbSeguimientoRecursoRecosideracion.getIdUsuario();
                TbUsuario tbUsuario = servicioUsuario.getUsuario(idUsuario);
//                        verlog.info("IdUsuario: " + idUsuario + " - TbUsuario: " + tbUsuario);
                        String desUsuario = "";
                        if (tbUsuario == null) {
                            if (idUsuario.equals(Parametro.idUsuarioSistema_USUARIO_SISTEMA_1.getVal()) || idUsuario.equals(Parametro.idUsuarioSistema_USUARIO_SISTEMA_2.getVal())) {
                                desUsuario = Parametro.idUsuarioSistema_USUARIO_SISTEMA_1.getDescripcion();
                            }
                        } else desUsuario = tbUsuario.getNombreCalculado();
                        
                TO_RecorridoReclamo recorrido = new TO_RecorridoReclamo();
                recorrido.setIdCorrSeguimientoReclamos(tbSeguimientoRecursoRecosideracion.getIdCorrSeguimientoRecursoReconsideracion().toString());
                recorrido.setFechaTareaRealizada(new Fecha(tbSeguimientoRecursoRecosideracion.getFechaTareaRealizada()).getFecha());
                recorrido.setIdAreaActualT(tbSeguimientoRecursoRecosideracion.getIdAreaActualT());
                recorrido.setTareaAreaActual(tbSeguimientoRecursoRecosideracion.getTareaAreaActual());
                recorrido.setIdAreaSiguienteT(tbSeguimientoRecursoRecosideracion.getIdAreaSiguienteT());
                recorrido.setTareaAreaSiguiente(tbSeguimientoRecursoRecosideracion.getTareaAreaSiguiente());
                recorrido.setFechaSeguimiento(new Fecha(tbSeguimientoRecursoRecosideracion.getFechaSeguimiento()).getFecha());
                recorrido.setIdUsuario(idUsuario);
                recorrido.setDesUsuario(desUsuario);
                recorrido.setIdAreaActualTDesc(Listas.obtenerOT(objetoTipos, recorrido.getIdAreaActualT()).getDescripcion());
                recorrido.setIdAreaSiguienteTDesc(Listas.obtenerOT(objetoTipos, recorrido.getIdAreaSiguienteT()).getDescripcion());
                listaRecorrido.add(recorrido);
            }
        }
        return listaRecorrido;
    }

    private TbReclamoInspeccionExterna getReclamoInspeccionExternaParaReconsideracion(TbRecursoReconsideracion tbRecursoReconsideracion) {

        TbReclamo tbReclamo = tbRecursoReconsideracion.getTbReclamo();
        TbReclamoInspeccionExterna tbReclamoInspeccionExterna = new TbReclamoInspeccionExterna();
        tbReclamoInspeccionExterna.setNumInscripcion(tbReclamo.getTbSuministro().getNumInscripcion());
        tbReclamoInspeccionExterna.setTbReclamo(tbReclamo);
        tbReclamoInspeccionExterna.setTbRecursoReconsideracion(tbRecursoReconsideracion);
        return tbReclamoInspeccionExterna;
    }

    private TbReclamoInspeccionInterna getReclamoInspeccionInternaParaReconsideracion(Session s, TbRecursoReconsideracion tbRecursoReconsideracion) {

        TbReclamo tbReclamo = tbRecursoReconsideracion.getTbReclamo();
        TbSuministro tbSuministro = tbReclamo.getTbSuministro();
        TbPredio tbPredio = tbSuministro.getTbPredio();
        TbSuministroTitular titular = suministroDAOLocal.buscarTbSuministroTitularDeSuministro(s, tbSuministro.getNumInscripcion());
        TbCliente tbCliente = titular.getTbCliente();
        TbClientePK tbClientePK = tbCliente.getTbClientePK();
        TbReclamoInspeccionInterna tbReclamoInspeccionInterna = new TbReclamoInspeccionInterna();
        tbReclamoInspeccionInterna.setNumInscripcion(tbSuministro.getNumInscripcion());
        tbReclamoInspeccionInterna.setTbReclamo(tbReclamo);
        tbReclamoInspeccionInterna.setTbRecursoReconsideracion(tbRecursoReconsideracion);

        tbReclamoInspeccionInterna.setApPaterno(tbCliente.getApellidoPaterno());
        tbReclamoInspeccionInterna.setApMaterno(tbCliente.getApellidoMaterno());
        tbReclamoInspeccionInterna.setNombres(tbCliente.getNombreCliente());
        if (Parametro.IdTipoDocumentoT_RUC.compare(tbClientePK.getIdTipoDocumentoT())) {
            String razonSocial = Funciones.getNombreCompleto(tbCliente.getNombreCliente(), tbCliente.getApellidoPaterno(), tbCliente.getApellidoMaterno());
            tbReclamoInspeccionInterna.setRazonSocial(razonSocial);
        }
        tbReclamoInspeccionInterna.setIdCliente(tbClientePK.getIdCliente());
        tbReclamoInspeccionInterna.setIdProvincia(tbSuministro.getIdProvincia());
        tbReclamoInspeccionInterna.setIdDistrito(tbSuministro.getIdDistrito());
        tbReclamoInspeccionInterna.setVia(tbPredio.getTbPredioDireccion().getTbVia().getDescripcionVia());
        tbReclamoInspeccionInterna.setZona(tbPredio.getTbPredioDireccion().getTbZona().getDescripcionZona());
        tbReclamoInspeccionInterna.setNumero(tbPredio.getTbPredioDireccion().getNumero());
        tbReclamoInspeccionInterna.setManzana(tbPredio.getTbPredioDireccion().getManzana());
        tbReclamoInspeccionInterna.setLote(tbPredio.getTbPredioDireccion().getLote());
        return tbReclamoInspeccionInterna;
    }

    private TbReclamoMedidorPc obtenerPruebaContrastacionParaReconsideracion(Session s, TbReclamo tbReclamo, TbRecursoReconsideracion tbRecursoReconsideracion) {
        TbReclamoMedidorPc tbReclamoMedidorPc = null;
//        verlog.debug("RECLAMO " + tbReclamo.getFlagUsuarioSolicitaContrastacion());
//        verlog.debug("RECONSIDERACION " + tbRecursoReconsideracion.getFlagUsuarioSolicitaContrastacion());
        if(!tbRecursoReconsideracion.getFlagEsExtemporaneo()){
            if (tbRecursoReconsideracion.getFlagUsuarioSolicitaContrastacion() && tbReclamo.getFlagUsuarioSolicitaContrastacion()) {
                throw new ExceptionReclamos("USUARIO YA SOLICITÓ CONTRASTACIÓN AL PRESENTAR EL RECLAMO");
            }
            if (tbRecursoReconsideracion.getFlagUsuarioSolicitaContrastacion()) {
                verlog.debug("SI SOLICITA CNTRASTACION");
                long numIncripcion = tbReclamo.getTbSuministro().getNumInscripcion();
                verlog.debug("SI SOLICITA CNTRASTACION");
                String id_medidor = reclamosBusinessLocal.obtenerVerificarMedidorParaContrastacion(s, numIncripcion);
                tbReclamoMedidorPc = new TbReclamoMedidorPc();
                tbReclamoMedidorPc.setIdMedidor(id_medidor);
                tbReclamoMedidorPc.setTbRecursoReconsideracion(tbRecursoReconsideracion);
            }
        }
        
        return tbReclamoMedidorPc;
    }

    @Override
    public void registrarRecursoReconsideracion(TbRecursoReconsideracion tbRecursoReconsideracion, TbRecursoReconsideracionSolicitante tbRecursoReconsideracionSolicitante, List<TbRecursoReconsideracionPruebas> listaTbRecursoReconsideracionPruebas, TbReclamosResolucionesExtemporaneas tbReclamosResolucionesExtemporaneas) {
        Session s = null;
        try {
            s = Sesion.getSesionComercial();
            TbReclamo tbReclamoTmp = tbRecursoReconsideracion.getTbReclamo();
            Long idCorrReclamo = tbReclamoTmp.getIdCorrReclamo();
            if (idCorrReclamo == null) throw new RuntimeException("NO EXISTE RECLAMO.");            
            TbReclamo tbReclamo = tbReclamoFacadeLocal.find(s, idCorrReclamo);
            verificarTbReclamoParaReconsideracion(tbReclamo);
            
            TbReclamoInspeccionExterna tbReclamoInspeccionExterna = null;
            TbReclamoInspeccionInterna tbReclamoInspeccionInterna = null;
            TbReclamoInspeccionPersona tbReclamoInspeccionPersona = null;
            tbRecursoReconsideracion.setIdProvincia(tbReclamo.getIdProvinciaSuministro());
            tbRecursoReconsideracion.setIdDistrito(tbReclamo.getIdDistritoSuministro());            
            tbRecursoReconsideracion.setTbReclamo(tbReclamo);
            TbReclamoMedidorPc tbReclamoMedidorPc = obtenerPruebaContrastacionParaReconsideracion(s, tbReclamo, tbRecursoReconsideracion);
            Boolean solicitaInspeccion = tbRecursoReconsideracion.getFlagUsuarioSolicitaInspeccion();            
            //if (tbTipoReclamoProblema.isFlagRequiereInspeccion()) 
            if (tbReclamo.getFechaInspeccion()!=null)//para evitar que se llegue nulo para nuevos tipos con flag isnpeccion opcional(null)
                if (Boolean.TRUE.equals(solicitaInspeccion)) {
                    tbReclamoInspeccionExterna = getReclamoInspeccionExternaParaReconsideracion(tbRecursoReconsideracion);
                    tbReclamoInspeccionInterna = getReclamoInspeccionInternaParaReconsideracion(s, tbRecursoReconsideracion);
                    tbReclamoInspeccionPersona = new TbReclamoInspeccionPersona();                    
                    BigInteger numeroNotificacionInspeccion = reclamoDaoLocal.obtenerCorrelativoNotificacionInspeccion(s);                    
                    tbRecursoReconsideracion.setNumeroNotificacionInspeccion(numeroNotificacionInspeccion);
                }
            BigInteger numeroNotificacionAudiencia = reclamoDaoLocal.obtenerCorrelativoNotificacionAudiencia(s);
            tbRecursoReconsideracion.setNumeroNotificacionAudiencia(numeroNotificacionAudiencia);

            String idUsuario = servicioUsuario.getDniUsuario();
            Calendar instance = Calendar.getInstance();
            //tbRecursoReconsideracion.setIdEstadoReconsideracionT(Parametro.IdEstadoReconsideracion_RECEPCIONADO.getVal());//en controlador
            tbRecursoReconsideracion.setDniUsuario(idUsuario);
            tbRecursoReconsideracion.setFechaRecursoReconsideracion(instance.getTime());
            tbRecursoReconsideracion.setHoraRecursoReconsideracion(instance.getTime());
            tbRecursoReconsideracion.setNumInscripcion(tbReclamo.getTbSuministro() == null ? null : tbReclamo.getTbSuministro().getNumInscripcion());
            tbRecursoReconsideracion.setFechaSeguimientoUlt(Calendar.getInstance().getTime());
            tbRecursoReconsideracion.setNumSeguimientoUlt(0);//luego se actualiza al derivar

            List<TbRecursoReconsideracionPruebas> listaReconsideracionPruebases = getListaUnidaPruebasReclamoReconsideracion(tbReclamo, listaTbRecursoReconsideracionPruebas);
            List<TbRecursoReconsideracionMesesReclamados> listaReconsideracionMesesReclamadoses = getListaReconsideracionMesesReclamadosDesdeReclamo(tbReclamo);
            List<TbRecursoReconsideracionDetalleRecibos> listaReconsideracionDetalleReciboses = getListaReconsideracionDetalleReciboReclamo(tbReclamo);

            reconsideracionDaoLocal.registrarRecursoReconsideracion(s, tbRecursoReconsideracion, tbRecursoReconsideracionSolicitante, listaReconsideracionPruebases, listaReconsideracionMesesReclamadoses, listaReconsideracionDetalleReciboses, tbReclamoInspeccionExterna, tbReclamoInspeccionInterna, tbReclamoInspeccionPersona, tbReclamosResolucionesExtemporaneas, tbReclamoMedidorPc);
        } catch (Exception ex) {
            java.util.logging.Logger.getLogger(ReconsideracionBusiness.class.getName()).log(Level.SEVERE, null, ex);
        } finally {
            Sesion.cerrarSession(s);
        }
    }

    private List<TbRecursoReconsideracionMesesReclamados> getListaReconsideracionMesesReclamadosDesdeReclamo(TbReclamo tbReclamo) {
        List<TbRecursoReconsideracionMesesReclamados> lista = null;
        Collection<TbReclamoMesesReclamados> tbReclamoMesesReclamadosCollection = tbReclamo.getTbReclamoMesesReclamadosCollection();
        lista = new ArrayList<TbRecursoReconsideracionMesesReclamados>(tbReclamoMesesReclamadosCollection.size());
        for (TbReclamoMesesReclamados reclamoMes : tbReclamoMesesReclamadosCollection) {
            TbRecursoReconsideracionMesesReclamados reconsideracionMes = new TbRecursoReconsideracionMesesReclamados();
            reconsideracionMes.setAnioReclamo(reclamoMes.getAnioReclamo());
            reconsideracionMes.setMesReclamo(reclamoMes.getMesReclamo());
            reconsideracionMes.setIdTipoDocumentoPago(reclamoMes.getIdTipoDocumentoPago());
            reconsideracionMes.setMonto(reclamoMes.getMonto());
            reconsideracionMes.setNumeroDocumento(reclamoMes.getNumeroDocumento());
            lista.add(reconsideracionMes);
        }
        return lista;
    }

    private List<TbRecursoReconsideracionDetalleRecibos> getListaReconsideracionDetalleReciboReclamo(TbReclamo tbReclamo) {
        List<TbRecursoReconsideracionDetalleRecibos> lista = null;
        Collection<TbReclamoDetalleRecibos> tbReclamoDetalleReciboses = tbReclamo.getTbReclamoDetalleRecibosCollection();
        lista = new ArrayList<TbRecursoReconsideracionDetalleRecibos>(tbReclamoDetalleReciboses.size());
        for (TbReclamoDetalleRecibos tbReclamoDetalleRecibos : tbReclamoDetalleReciboses) {
            TbRecursoReconsideracionDetalleRecibos reconsideracionDR = new TbRecursoReconsideracionDetalleRecibos();
            reconsideracionDR.setTbReciboFacturacion(tbReclamoDetalleRecibos.getTbReciboFacturacion());
            reconsideracionDR.setIdEstadoDocumentoPagoT(tbReclamoDetalleRecibos.getIdEstadoDocumentoPagoT());
            lista.add(reconsideracionDR);
        }
        return lista;
    }

    private List<TbRecursoReconsideracionPruebas> getListaUnidaPruebasReclamoReconsideracion(TbReclamo tbReclamo, List<TbRecursoReconsideracionPruebas> listaTbRecursoReconsideracionPruebas) {
        List<TbRecursoReconsideracionPruebas> listaReconsideracionPruebases = new ArrayList<TbRecursoReconsideracionPruebas>();
        /*
         * LAS PRUEBAS DEL RECLAMO YA NO DEBEN REGISTRARSE COMO PRUEBAS EN EL RECURSO DE RECONSIDERACIÓN.
         * EN EL RECURSO DE RECONSIDERACIÓN VAN NUEVAS PRUEBAS O SIN PRUEBAS(ES DE PURO DERECHO).
         Collection<TbReclamoPruebas> tbReclamoPruebasCollection = tbReclamo.getTbReclamoPruebasCollection();
         for (TbReclamoPruebas tbReclamoPruebas : tbReclamoPruebasCollection) {
         TbRecursoReconsideracionPruebas tbRecursoReconsideracionPruebas = new TbRecursoReconsideracionPruebas();
         tbRecursoReconsideracionPruebas.setDescripcionPrueba(tbReclamoPruebas.getDescripcionPrueba());
         tbRecursoReconsideracionPruebas.setFlagNueva(Boolean.FALSE);
         listaReconsideracionPruebases.add(tbRecursoReconsideracionPruebas);
         }
         * */
        listaReconsideracionPruebases.addAll(listaTbRecursoReconsideracionPruebas);

        return listaReconsideracionPruebases;
    }

    @Override 
    public ReclamoAtencion buscarDatosReconsideracionAtencion(int idArea, long numReconsideracion)throws Exception, ExceptionReclamos{
        ReclamoAtencion ra = null;
        Session s = null;
        try {
            s = Sesion.getSesionComercial();
            TbRecursoReconsideracion tbRecursoReconsideracion = tbRecursoReconsideracionFacadeLocal.find(s, numReconsideracion);
            if (tbRecursoReconsideracion == null) {
                throw new ExceptionReclamos("NO EXISTE RECURSO DE RECONSIDERACION " + numReconsideracion);
            }
            TbReclamo tbReclamo = tbRecursoReconsideracion.getTbReclamo();
            long numSeguimientoUlt = tbRecursoReconsideracion.getNumSeguimientoUlt();
            TbSeguimientoRecursoReconsideracion tbSeguimientoRecursoRecosideracion = tbSeguimientoRecursoRecosideracionFacadeLocal.find(s, numSeguimientoUlt);
            int idAreaActualReclamo = Integer.parseInt(tbSeguimientoRecursoRecosideracion.getIdAreaSiguienteT());
            if (idArea != idAreaActualReclamo) {
                throw new ExceptionReclamos("La reconsideracion num. " + numReconsideracion + " no puede ser atendido por esta area");
            }
            if (Parametro.IdEstadoReconsideracion_ATENDIDO.compare(tbRecursoReconsideracion.getIdEstadoReconsideracionT())) {
                throw new ExceptionReclamos("ERROR: reconsideracion Num. " + numReconsideracion + " ya termino el proceso");
            }
            String idEstadoReconsideracionT=tbRecursoReconsideracion.getIdEstadoReconsideracionT();
            if (Parametro.IdEstadoReconsideracion_EN_ATENCION.compare(idEstadoReconsideracionT) || Parametro.IdEstadoReconsideracion_RECEPCIONADO.compare(idEstadoReconsideracionT)
                    || Parametro.IdEstadoReconsideracion_NEGOCIACION_REALIZADA.compare(idEstadoReconsideracionT)) {
                //TbSuministro tbSuministro = tbReclamo.get
                TbSuministro tbSuministro = tbReclamo.getTbSuministro();
                TbRecursoReconsideracionSolicitante rs = tbRecursoReconsideracion.getTbRecursoReconsideracionSolicitante();
                String nombreCompleto = Funciones.getNombreCompleto(rs.getNombres(), rs.getApPaterno(), rs.getApMaterno());
                String codCatastral = "";
                String direccion = "";
                String desReclamo = tbReclamo.getBreveDescripcion();
                if (tbSuministro != null) {
                    codCatastral = Funciones.generarCodigoCatastral(tbSuministro.getIdProvincia(), tbSuministro.getIdDistrito(), tbSuministro.getIdSector(), tbSuministro.getIdManzana(), tbSuministro.getLote(), tbSuministro.getSublote());
                    direccion = tbSuministro.getDireccionPredio();
                }
                ra = new ReclamoAtencion();
                ra.setNumReclamo(numReconsideracion);
                ra.setCodCatastral(codCatastral);
                ra.setNombreCliente(nombreCompleto);
                ra.setDireccion(direccion);
                ra.setDesReclamo(desReclamo);
            }else{
                if (Parametro.IdEstadoReconsideracion_ATENDIDO.compare(idEstadoReconsideracionT))
                    throw new ExceptionReclamos("La reconsideracion num. " + numReconsideracion + " ya se encuentra atendida");
                if (Parametro.IdEstadoReconsideracion_ANULADO.compare(idEstadoReconsideracionT))
                    throw new ExceptionReclamos("La reconsideracion num. " + numReconsideracion + " se encuentra anulada");
            }
                
        } 
        catch(ExceptionReclamos er){
            verlog.warn("buscarDatosReconsideracionAtencion--> "+ er.toString());
            throw er;
        }
        catch(Exception e){
            verlog.warn("buscarDatosReconsideracionAtencion--> "+ e.toString());
            throw e;
        }
        finally {
            Sesion.cerrarSession(s);
        }        
        return ra;
    }

    @Override
    public TbSeguimientoRecursoReconsideracion derivarRecursoReconsideracion(DatosDerivarReclamo ddr) {
        Session s = null;
        TbSeguimientoRecursoReconsideracion tbSeguimientoRecursoRecosideracion = null;
        try {
            s = Sesion.getSesionComercial();

            TbRecursoReconsideracion tbRecursoReconsideracion = tbRecursoReconsideracionFacadeLocal.find(s, ddr.getNumReconsideracion());
            if (tbRecursoReconsideracion == null) throw new ExceptionComercial("RECURSO DE RECONSIDERACION " + ddr.getNumReclamo() + " NO EXISTE");        
            tbSeguimientoRecursoRecosideracion = new TbSeguimientoRecursoReconsideracion();
            tbSeguimientoRecursoRecosideracion.setFechaSeguimiento(Calendar.getInstance().getTime());
            tbSeguimientoRecursoRecosideracion.setFechaTareaRealizada(Fecha.getDate(ddr.getFechaTareaRealizada()));
            tbSeguimientoRecursoRecosideracion.setIdAreaActualT(ddr.getIdAreaActual());
            tbSeguimientoRecursoRecosideracion.setTareaAreaActual(ddr.getTareaRealizada());
            tbSeguimientoRecursoRecosideracion.setTareaAreaSiguiente(ddr.getTareaAreaSiguiente());
            tbSeguimientoRecursoRecosideracion.setIdAreaSiguienteT(ddr.getIdAreaSiguiente());
            tbSeguimientoRecursoRecosideracion.setIdUsuario(ddr.getIdusuario());
            //No debe modificarse el estado de la resolución
            //tbRecursoReconsideracion.setIdEstadoReconsideracionT(Parametro.IdEstadoReconsideracion_EN_ATENCION.getVal());
            tbSeguimientoRecursoRecosideracion.setTbRecursoReconsideracion(tbRecursoReconsideracion);            
            if (Parametro.IdArea_CLIENTE.compare(tbSeguimientoRecursoRecosideracion.getIdAreaSiguienteT())) tbRecursoReconsideracion.setIdEstadoReconsideracionT(Parametro.IdEstadoReclamo_ATENDIDO.getVal());            
            reconsideracionDaoLocal.derivarRecursoReconsideracion(s, tbSeguimientoRecursoRecosideracion);
        } catch (ParseException ex) {
            verlog.warn("ERROR EN PARSEO DE FECHA");
        } finally {
            Sesion.cerrarSession(s);
        }
        return tbSeguimientoRecursoRecosideracion;
    }

    @Override
    public TbRecursoReconsideracion buscarTbRecursoReconsideracion(long numRecurso) {
        Session s = null;
        TbRecursoReconsideracion tbRecursoReconsideracion = null;
        try {
            s = Sesion.getSesionComercial();
            tbRecursoReconsideracion = tbRecursoReconsideracionFacadeLocal.find(s, numRecurso);
        } finally {
            Sesion.cerrarSession(s);
        }
        return tbRecursoReconsideracion;
    }

    @Override
    public TbRecursoApelacion buscarTbRecursoApelacion(long numRecurso) {
        Session s = null;
        TbRecursoApelacion tbRecursoApelacion = null;
        try {
            s = Sesion.getSesionComercial();
            tbRecursoApelacion = (TbRecursoApelacion)s.getNamedQuery("TbRecursoApelacion.findByIdCorrRecursoApelacion")
                    .setLong("idCorrRecursoApelacion", numRecurso)
                    .uniqueResult();
        } finally {
            Sesion.cerrarSession(s);
        }
        return tbRecursoApelacion;
    }
}                            
