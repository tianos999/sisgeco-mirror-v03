/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package reclamos.business;

import catastro.business.BussinessSuministro;
import comercial.dao.entity.TbDiasNegociacionFacadeLocal;
import comercial.dao.entity.TbLocalidadFacadeLocal;
import comercial.dao.entity.TbParametrosFacadeLocal;
import comercial.dao.entity.TbReciboFacturacionFacadeLocal;
import comercial.dao.entity.TbReclamoFacadeLocal;
import comercial.dao.entity.TbRecursoReconsideracionFacadeLocal;
import comercial.dao.entity.TbSolicitudAplicacionFacadeLocal;
import comercial.entity.TbCategoria;
import comercial.entity.TbComportamientoComercial;
import comercial.entity.TbConsumosAtipicosPeriodo;
import comercial.entity.TbDiasNegociacion;
import comercial.entity.TbLocalidad;
import comercial.entity.TbNegociacion;
import comercial.entity.TbNegociacionEdicionAutorizada;
import comercial.entity.TbNegociacionEdicionAutorizadaMesesRefacturar;
import comercial.entity.TbNegociacionEdicionAutorizadaMesesRefacturarConceptos;
import comercial.entity.TbNegociador;
import comercial.entity.TbNota;
import comercial.entity.TbNotificacion;
import comercial.entity.TbQueja;
import comercial.entity.TbQuejaResolucionSunassMesesRefacturar;
import comercial.entity.TbQuejaSolicitante;
import comercial.entity.TbReciboColateral;
import comercial.entity.TbReciboFacturacion;
import comercial.entity.TbReciboFacturacionCargos;
import comercial.entity.TbReclamo;
import comercial.entity.TbReclamoDetalleRecibos;
import comercial.entity.TbReclamoInspeccionExterna;
import comercial.entity.TbReclamoInspeccionInterna;
import comercial.entity.TbReclamoMesesReclamados;
import comercial.entity.TbReclamoMesesRefacturar;
import comercial.entity.TbReclamoMesesRefacturarConceptos;
import comercial.entity.TbReclamoSolicitante;
import comercial.entity.TbReclamosResoluciones;
import comercial.entity.TbReclamosResolucionesNotificacion;
import comercial.entity.TbRecursoApelacion;
import comercial.entity.TbRecursoReconsideracion;
import comercial.entity.TbRecursoReconsideracionMesesRefacturar;
import comercial.entity.TbRecursoReconsideracionMesesRefacturarConceptos;
import comercial.entity.TbRecursoReconsideracionSolicitante;
import comercial.entity.TbSeguimientoReclamos;
import comercial.entity.TbSeguimientoRecursoReconsideracion;
import comercial.entity.TbSolicitudAplicacion;
import comercial.entity.TbSolicitudAplicacionMesesRefacturar;
import comercial.entity.TbSuministro;
import comercial.entity.TbTipoReclamoProblema;
import comercial.helper.Constantes;
import comercial.helper.Parametro;
import comercial.helper.Sesion;
import controlmedidores.dao.AdministrarMedidorDAOLocal;
import controlmedidores.dao.ReporteDAOLocal;
import exceptions.ExceptionComercial;
import exceptions.ExceptionReclamos;
import helper.CalculoDiasMesAnio;
import helper.Fecha;
import helper.Funciones;
import helper.TextoProcesoReclamo;
import helper.Utiles_Convert_Entidad_TO;
import java.math.BigDecimal;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Collection;
import java.util.Collections;
import java.util.Comparator;
import java.util.Date;
import java.util.GregorianCalendar;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import net.sf.jasperreports.engine.JasperExportManager;
import net.sf.jasperreports.engine.JasperPrint;
import net.sf.json.JSONArray;
import net.sf.json.JSONObject;
import org.hibernate.Session;
import org.hibernate.Transaction;
import org.hibernate.criterion.Restrictions;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import pojo.DetalleServConc;
import pojo.NegociacionEdicionAutorizada;
import pojo.ObjetoNegociacion;
import pojo.RecibosRefacturadosPorReclamo;
import pojo.ReclamoParaNegociacion;
import pojo.ResolucionParaNegociacion;
import reclamos.dao.ReclamoDaoLocal;
import seguridad.servicios.ServicioUsuario;
import servicio.PlantillaServicio;
import servicio.ServicioListas;
import sisgeco.mail.EnviaMail;
import to.TO_Negociacion;
import to.TO_ObjetoTipo;
import to.TO_ReciboFacturacion;
import to.TO_ReciboFacturacionParaNegociacion;
import to.TO_Reclamo;
import to.TO_ReclamosResoluciones;

/**
 *
 * @author pablojesus
 */
public class NegociacionBusiness implements NegociacionBusinessLocal {

    @Autowired
    private TbDiasNegociacionFacadeLocal tbDiasNegociacionFacadeLocal;
    @Autowired
    private ServicioUsuario servicioUsuario;
    @Autowired
    private TbReclamoFacadeLocal tbReclamoFacadeLocal;
    @Autowired
    private TbRecursoReconsideracionFacadeLocal tbRecursoReconsideracionFacadeLocal;
    @Autowired
    private TbSolicitudAplicacionFacadeLocal tbSolicitudAplicacionFacadeLocal;
    @Autowired
    private TbLocalidadFacadeLocal tbLocalidadFacadeLocal;
    @Autowired
    private BussinessSuministro bussinessSuministro;    
    @Autowired
    private TbReciboFacturacionFacadeLocal tbReciboFacturacionFacadeLocal;    
    @Autowired
    private ReclamoDaoLocal reclamoDaoLocal;
    @Autowired
    private AdministrarMedidorDAOLocal administrarMedidorDAOLocal;
    @Autowired
    private TbParametrosFacadeLocal tbParametrosFacadeLocal;
    @Autowired    
    private EnviaMail mensajero;
    @Autowired
    private PlantillaServicio plantillaServicio;
    @Autowired
    private ReporteDAOLocal reporteDAOLocal;
    @Autowired
    private ServicioListas servicioListas;
    private static Logger verlog = LoggerFactory.getLogger(NegociacionBusiness.class);

    @Override
    public List<TbDiasNegociacion> mostrarTodosDiasNegociacion(long corrLocalidad) throws Exception {
        Session s = null;
        List<TbDiasNegociacion> diasNegociacion = new ArrayList<TbDiasNegociacion>();
        try {
            s = Sesion.getSesionComercial();
            List<TbDiasNegociacion> todosDiasNegociacion = this.tbDiasNegociacionFacadeLocal.mostrarTodosDiasNegociacion(s, corrLocalidad);
            for (TbDiasNegociacion tbDiasNegociacion : todosDiasNegociacion)
                if (tbDiasNegociacion.getFlagHabilitado()) diasNegociacion.add(tbDiasNegociacion);            
        } catch (RuntimeException e) {
            throw e;
        } finally {
            Sesion.cerrarSession(s);
        }
        return diasNegociacion;
    }

    @Override
    public boolean guardaDiaNegociacion(long corrLocalidad, int todosDiasAnio, int todosDiasMesAnioMes, int todosDiasMesAnioAnio, String todosDiasDiaAnioDias, boolean filtroSabados, boolean filtroDomingos) throws Exception {
        Session s = null;
        boolean rpta = false;

        CalculoDiasMesAnio cdma = new CalculoDiasMesAnio();
        try {
            s = Sesion.getSesionComercial();
            if (todosDiasAnio != 0) {
                List<Date> calculaDiasDelAnio = cdma.calculaDiasDelAnio(todosDiasAnio);
                for (Date fecha : calculaDiasDelAnio)
                    rpta = filtraPorSabadoDomingo(s, corrLocalidad, fecha, filtroSabados, filtroDomingos);
            } else if (todosDiasMesAnioMes != 0) {
                List<Date> calculaDiasDelMes = cdma.calculaDiasDelMes(todosDiasMesAnioAnio, todosDiasMesAnioMes);
                for (Date fecha : calculaDiasDelMes)
                    rpta = filtraPorSabadoDomingo(s, corrLocalidad, fecha, filtroSabados, filtroDomingos);                
            } else {
                Date fecha = new Fecha(todosDiasDiaAnioDias).getDate();
                rpta = guardaDiaNegociacion(s, corrLocalidad, fecha, true);
            }

        } catch (RuntimeException e) {
            throw e;
        } finally {
            Sesion.cerrarSession(s);
        }
        return rpta;
    }

    private boolean filtraPorSabadoDomingo(Session s, long corrLocalidad, Date fecha, boolean filtroSabados, boolean filtroDomingos) throws Exception {
        boolean rpta = false;
        int diaSemana = new Fecha(fecha).getDiaSemana();
        if (filtroDomingos && diaSemana == 1) {
            rpta = guardaDiaNegociacion(s, corrLocalidad, fecha, false);
        } else if (filtroSabados && diaSemana == 7) {
            rpta = guardaDiaNegociacion(s, corrLocalidad, fecha, false);
        } else {
            rpta = guardaDiaNegociacion(s, corrLocalidad, fecha, true);
        }
        return rpta;
    }

    @Override
    public boolean deshabilitaDiaNegociacion(long corrLocalidad, String listaFechas, int diasEspecialAnioDia, int diasEspecialAnioAnio) throws Exception {
        Session s = null;
        boolean rpta = false;
        try {
            s = Sesion.getSesionComercial();
            if (listaFechas != null) {
                JSONArray arrayFechas = JSONArray.fromObject(listaFechas);
                for (int i = 0; i < arrayFechas.size(); i++) {
                    JSONObject jsonServicio = arrayFechas.getJSONObject(i);
                    Date fecha = new Fecha(jsonServicio.getString("fecha")).getDate();
                    rpta = guardaDiaNegociacion(s, corrLocalidad, fecha, false);
                }
            } else {
                CalculoDiasMesAnio cdma = new CalculoDiasMesAnio();
                List<Date> diasEspeciales = cdma.calculaDiaEspecial(diasEspecialAnioDia, diasEspecialAnioAnio);
                for (Date diaEspecial : diasEspeciales) 
                    rpta = guardaDiaNegociacion(s, corrLocalidad, diaEspecial, false);
            }
        } catch (RuntimeException e) {
            throw e;
        } finally {
            Sesion.cerrarSession(s);
        }
        return rpta;
    }

    private boolean guardaDiaNegociacion(Session s, long idCorrLocalidad, Date fecha, boolean activado) throws Exception {
        boolean rpta = false;
        try {
            TbDiasNegociacion tbDiasNegociacion = this.tbDiasNegociacionFacadeLocal.buscarDiaNegociacion(s, idCorrLocalidad, fecha);
            if (tbDiasNegociacion == null) {
                TbDiasNegociacion diasNegociacion = new TbDiasNegociacion();
                //diasNegociacion.setIdProvincia(idProvincia);
                //diasNegociacion.setIdDistrito(idDistrito);
                TbLocalidad tbLocalidad = this.tbLocalidadFacadeLocal.find(s, idCorrLocalidad);
                diasNegociacion.setTbLocalidad(tbLocalidad);
                diasNegociacion.setDia(fecha);
                diasNegociacion.setFlagHabilitado(activado);
                diasNegociacion.setNumeroNegociadores(0);
                diasNegociacion.setNumeroInspectores(0);
                diasNegociacion.setFlagExisteCupoNegociacion(true);
                diasNegociacion.setFlagExisteCupoInspeccion(true);
                diasNegociacion.setUltimaHoraNegociacionUtilizada(null);
                diasNegociacion.setUltimaHoraNegociacionCantidad(null);
                diasNegociacion.setUltimaHoraInspeccionCantidad(null);
                diasNegociacion.setUltimaHoraInspeccionUtilizada(null);
                rpta = this.tbDiasNegociacionFacadeLocal.registrarDiaNegociacion(s, diasNegociacion);
            } else {
                if (tbDiasNegociacion.getFlagHabilitado() != activado) {
                    tbDiasNegociacion.setFlagHabilitado(activado);
                    rpta = this.tbDiasNegociacionFacadeLocal.actualizarDiaNegociacion(s, tbDiasNegociacion);
                } else rpta = true;                
            }
        } catch (RuntimeException e) {
            throw e;
        }
        return rpta;
    }

    @Override
    public TbDiasNegociacion buscarDiaNegociacion(long idCorrLocalidad, Date fecha) throws Exception {
        Session s = null;
        TbDiasNegociacion tbDiasNegociacion = null;
        try {
            s = Sesion.getSesionComercial();
            tbDiasNegociacion = this.tbDiasNegociacionFacadeLocal.buscarDiaNegociacion(s, idCorrLocalidad, fecha);
        } catch (RuntimeException e) {
            throw e;
        } finally {
            Sesion.cerrarSession(s);
        }
        return tbDiasNegociacion;
    }

    @Override
    public boolean modificarNumInpectoresNegociadores(long idCorrLocalidad, Date fecha, int numInspectores, int numNegociadores, Boolean flagAsignarInsNegPorDiaMes) throws Exception {
        Session s = null;
        boolean rpta = false;
        try {
            s = Sesion.getSesionComercial();
            /*ANTES
             TbDiasNegociacion tbDiasNegociacion = this.tbDiasNegociacionFacadeLocal.buscarDiaNegociacion(s, idCorrLocalidad, fecha);            
             if (tbDiasNegociacion != null) {
             tbDiasNegociacion.setNumeroInspectores(numInspectores);
             tbDiasNegociacion.setNumeroNegociadores(numNegociadores);
             rpta = this.tbDiasNegociacionFacadeLocal.actualizarDiaNegociacion(s, tbDiasNegociacion);
             }*/
            Calendar calendar = Calendar.getInstance();
            calendar.setTime(fecha);
            int anio = calendar.get(Calendar.YEAR);
            int mes = calendar.get(Calendar.MONTH) + 1;
            int dia = (flagAsignarInsNegPorDiaMes) ? calendar.get(Calendar.DATE) : 0;
            List<TbDiasNegociacion> tbDiasNegociacion = this.tbDiasNegociacionFacadeLocal.listaDiasNegociacionDisponiblesPorMesDia(s, idCorrLocalidad, anio, mes, dia);
            rpta = this.tbDiasNegociacionFacadeLocal.actualizarDiasNegociacion(s, tbDiasNegociacion, numInspectores, numNegociadores);
        } catch (RuntimeException e) {
            throw e;
        } finally {
            Sesion.cerrarSession(s);
        }
        return rpta;
    }

    @Override
    public TbNegociador buscarNegociador(String dni_negociador) {
        Session s = null;
        TbNegociador negociador = null;
        try {
            s = Sesion.getSesionComercial();
            negociador = (TbNegociador) s.get(TbNegociador.class, dni_negociador);

        } finally {
            Sesion.cerrarSession(s);
        }
        return negociador;
    }

    @Override
    public List<TbNegociador> buscarTodosNegociadores() {
        Session s = null;
        List<TbNegociador> negociadores = null;
        try {
            s = Sesion.getSesionComercial();
            negociadores = s.createQuery("from TbNegociador as o").list();
        } finally {
            Sesion.cerrarSession(s);
        }
        return negociadores;
    }

    @Override
    public void guardarTbNegociador(TbNegociador negociador) {
        Session s = null;
        try {
            s = Sesion.getSesionComercial();
            negociador.setDniUsuarioAlta(servicioUsuario.getDniUsuario());
            s.saveOrUpdate(negociador);
            s.flush();
        } finally {
            Sesion.cerrarSession(s);
        }
    }

    @Override
    public void actualizarTbNegociador(TbNegociador negociador) {
        Session s = null;
        try {
            s = Sesion.getSesionComercial();
            negociador.setDniUsuarioAlta(servicioUsuario.getDniUsuario());
            s.update(negociador);
            s.flush();
        } finally {
            Sesion.cerrarSession(s);
        }
    }

//     List<TO_ReciboFacturacion> listaTOReciboFacturacion = new ArrayList<TO_ReciboFacturacion>(1);
//            respuesta.setId(TO_Respuesta.EXITO);
//            if (reclamoParaNegociacion != null) {
//                respuesta.setMensaje("RECLAMO PENDIENTE ENCONTRADO");
//                listaTOReciboFacturacion = this.delegateRecaudacion.buscarRecibos_xIdReclamo(reclamoParaNegociacion.getNumReclamo());
//                if (listaTOReciboFacturacion != null) {
//                    jsono.put("listaReciboFacturacion", listaTOReciboFacturacion);
//                }
//                List<TbCategoria> listaCategoria = this.delegateCatastro.obtenerCategoriaDelSuministro(reclamoParaNegociacion.getNumInscripcion());
//                if (listaCategoria != null) {
//                    List<TO_ObjetoTipo> listaConvertidaCategoria = Utiles_Convert_Entidad_TO.convierteCategoriaATO(listaCategoria);
//                    for (TO_ObjetoTipo to : listaConvertidaCategoria) {
//                        categoriaSuministro = categoriaSuministro + ", " + to.getTipo();
//                    }
//                    jsono.put("categoria", categoriaSuministro.replaceFirst(", ", ""));
//                }
//            }
    @Override
    public ReclamoParaNegociacion buscarDatosReclamoParaNegociacion(long numReclamo, Integer idTipoOperacionNegociacion) throws Exception{
        Session s = null;
        ReclamoParaNegociacion rpn = null;
        try {
            s = Sesion.getSesionComercial();
            List<TbCategoria> listaCategorias = null;
            List<TO_ObjetoTipo> listCategorias = null;
            List<TO_ReciboFacturacion> listaReciboDeReclamo;
            TbReclamo tbReclamo = tbReclamoFacadeLocal.find(s, numReclamo);
            verificarTbReclamoParaNegociacion(tbReclamo, idTipoOperacionNegociacion, s);
            //tbReclamoFacadeLocal.verificarTieneQueja(tbReclamo);
            rpn = generarReclamoParaNegociacion(tbReclamo, idTipoOperacionNegociacion, s);
            listaCategorias = bussinessSuministro.obtenerCategoriasDelSuministro(tbReclamo.getTbSuministro());
            listCategorias = (listaCategorias == null) ? null : Utiles_Convert_Entidad_TO.convierteCategoriaATO(listaCategorias);
            listaReciboDeReclamo = buscarRecibosDeReclamo(tbReclamo);
            rpn.setListaCategorias(listCategorias);
            rpn.setListaReciboDeReclamo(listaReciboDeReclamo);
        } finally {
            Sesion.cerrarSession(s);
        }
        return rpn;
    }

    @Override
    public ReclamoParaNegociacion buscarDatosReconsideracionParaNegociacion(long numReconsideracion, Integer idTipoOperacionNegociacion) throws Exception{
        Session s = null;
        ReclamoParaNegociacion rpn = null;
        try {
            s = Sesion.getSesionComercial();
            List<TbCategoria> listaCategorias = null;
            List<TO_ObjetoTipo> listCategorias = null;
            List<TO_ReciboFacturacion> listaReciboDeReclamo;
            TbRecursoReconsideracion tbRecursoReconsideracion = tbRecursoReconsideracionFacadeLocal.find(s, numReconsideracion);
            verificarTbRecursoReconsideracionParaNegociacion(tbRecursoReconsideracion, idTipoOperacionNegociacion, s);
            //tbReclamoFacadeLocal.verificarTieneQueja(tbReclamo);
            rpn = generarReconsideracionParaNegociacion(tbRecursoReconsideracion, idTipoOperacionNegociacion, s);
            listaCategorias = bussinessSuministro.obtenerCategoriasDelSuministro(tbRecursoReconsideracion.getTbReclamo().getTbSuministro());
            listCategorias = (listaCategorias == null) ? null : Utiles_Convert_Entidad_TO.convierteCategoriaATO(listaCategorias);
            listaReciboDeReclamo = buscarRecibosDeReclamo(tbRecursoReconsideracion.getTbReclamo());
            rpn.setListaCategorias(listCategorias);
            rpn.setListaReciboDeReclamo(listaReciboDeReclamo);
        } finally {
            Sesion.cerrarSession(s);
        }
        return rpn;
    }

    private List<TO_ReciboFacturacion> buscarRecibosDeReclamo(TbReclamo tbReclamo) {
        List<TO_ReciboFacturacion> lista = new ArrayList<TO_ReciboFacturacion>(1);
        if (tbReclamo != null) {
            Collection<TbReclamoDetalleRecibos> tbReclamoDetalleRecibosCollection = tbReclamo.getTbReclamoDetalleRecibosCollection();
            Collection<TbReclamoMesesReclamados> tbReclamoMesesReclamadosCollection = tbReclamo.getTbReclamoMesesReclamadosCollection();
            forRDR:
            for (TbReclamoDetalleRecibos tbReclamoDetalleRecibos : tbReclamoDetalleRecibosCollection) {
                TbReciboFacturacion trf = tbReclamoDetalleRecibos.getTbReciboFacturacion();
                for (TbReclamoMesesReclamados tbReclamoMesesReclamados : tbReclamoMesesReclamadosCollection) {
                    tbReclamoMesesReclamados.getNumeroDocumento();
                    if (Parametro.IdTipoDocumentoPago_RF.getInt() == tbReclamoMesesReclamados.getIdTipoDocumentoPago()) {
                        TO_ReciboFacturacion torf = new TO_ReciboFacturacion();
                        Parametro estadoPagoRF = Parametro.getEstadoPagoRF(trf.getIdEstadoReciboT());
                        torf.setIdCorrRecFac(trf.getIdCorrRecfac());
                        torf.setCodigoRecibo(Funciones.generarCodigoRecibo(trf.getReccolSerie(), trf.getReccolCodigo(), trf.getReccolVerificacion()));
                        torf.setMontoTotal(trf.getTotalPendiente());
                        torf.setMesFacturacion(trf.getMesFacturacion());
                        torf.setDescEstadoReciboT(estadoPagoRF.getDescripcion());
                        torf.setIdEstadoReciboT(estadoPagoRF.getVal());
                        torf.setVolumenFacturado((trf.getVolumenAgua() != trf.getVolumenDesague()) ? trf.getVolumenAgua() + trf.getVolumenDesague() : trf.getVolumenAgua());
                        torf.setAnioFacturacion(trf.getAnioFacturacion());
                        torf.setFechaCancelacion(trf.getFechaCancelado() == null ? "" : Fecha.cambiarFormatoInmediato(trf.getFechaCancelado(), "dd/MM/yyyy"));
                        torf.setIdEstadoOriginalReciboT(trf.getFechaCancelado() != null ? Parametro.IdEstadoPagoRF_CANCELADO.getVal() : Parametro.IdEstadoPagoRF_PENDIENTE.getVal());
                        torf.setDescEstadoOriginalReciboT(trf.getFechaCancelado() != null ? Parametro.IdEstadoPagoRF_CANCELADO.getDescripcion() : Parametro.IdEstadoPagoRF_PENDIENTE.getDescripcion());
                        lista.add(torf);
                        continue forRDR;
                    }
                }
            }
        }
        return lista;
    }
    
    @Override
    public List<TO_ReciboFacturacion> buscarRecibosFacturacionPorReclamo(Long idCorrReclamo, String idTipoSession) {
        
        System.out.println("buscarRecibosFacturacionPorReclamo_04 ");
        Parametro parametroTipoSession = Parametro.getIdTipoSession(idTipoSession);
//        Session s = Sesion.getSesionComercial();
        Session s = Sesion.getSesionPorIdSTipoSession(parametroTipoSession);
        List<TO_ReciboFacturacion> lista = new ArrayList<TO_ReciboFacturacion>(1);
        TbReclamo tbReclamo = (TbReclamo) s.get(TbReclamo.class, idCorrReclamo);
       
        if (tbReclamo != null) {
            Collection<TbReclamoDetalleRecibos> tbReclamoDetalleRecibosCollection = tbReclamo.getTbReclamoDetalleRecibosCollection();
            Collection<TbReclamoMesesReclamados> tbReclamoMesesReclamadosCollection = tbReclamo.getTbReclamoMesesReclamadosCollection();            
            forRDR:
            for (TbReclamoDetalleRecibos tbReclamoDetalleRecibos : tbReclamoDetalleRecibosCollection) {
                TbReciboFacturacion trf = tbReclamoDetalleRecibos.getTbReciboFacturacion();  
                for (TbReclamoMesesReclamados tbReclamoMesesReclamados : tbReclamoMesesReclamadosCollection) {
                    tbReclamoMesesReclamados.getNumeroDocumento();
                    if (Parametro.IdTipoDocumentoPago_RF.getInt() == tbReclamoMesesReclamados.getIdTipoDocumentoPago()) {
                        TO_ReciboFacturacion torf = new TO_ReciboFacturacion();                        
                        torf.setIdCorrRecFac(trf.getIdCorrRecfac());                        
                        torf.setNumInscripcion(trf.getTbSuministro().getNumInscripcion());                        
                        torf.setMesFacturacion(trf.getMesFacturacion());                        
                        torf.setAnioFacturacion(trf.getAnioFacturacion());                        
                        lista.add(torf);
                        continue forRDR;
                    }
                }
            }
        }
        Sesion.cerrarSession(s);
        return lista;
    }

    private List<TbReclamoMesesRefacturar> getListaTbReclamoMesesRefacturar_Negociacion(Session s, List<TO_ReciboFacturacionParaNegociacion> listaToReciboFacturacionParaNegociacion) {
        List<TbReclamoMesesRefacturar> listaTbReclamoMesesRefacturar = new ArrayList<TbReclamoMesesRefacturar>(listaToReciboFacturacionParaNegociacion.size());

        for (TO_ReciboFacturacionParaNegociacion temp : listaToReciboFacturacionParaNegociacion) {
            TbReclamoMesesRefacturar tbReclamoMesesRefacturar = new TbReclamoMesesRefacturar();
            tbReclamoMesesRefacturar.setNumeroDocumento(temp.getIdCorrRecFac());
            tbReclamoMesesRefacturar.setIdTipoDocumentoPago(Parametro.IdTipoDocumentoPago_RF.getInt());
            tbReclamoMesesRefacturar.setMonto(temp.getNuevoMonto());
            tbReclamoMesesRefacturar.setVolumen(temp.getNuevoVolumen());
            tbReclamoMesesRefacturar.setMontoNota(temp.getMontoNota());
            tbReclamoMesesRefacturar.setIdTipoNotaGeneradaT(temp.getIdTipoNotaGeneradaT().shortValue());
            TbReciboFacturacion tbReciboFacturacion = tbReciboFacturacionFacadeLocal.find(s, temp.getIdCorrRecFac());
            if (tbReciboFacturacion == null) {
                throw new RuntimeException("RECIBO FACTURACION ID " + temp.getIdCorrRecFac() + " NO ENCONTRADO");
            }
            tbReclamoMesesRefacturar.setAnioReclamo(tbReciboFacturacion.getAnioFacturacion());
            tbReclamoMesesRefacturar.setMesReclamo(tbReciboFacturacion.getMesFacturacion());
            List<DetalleServConc> listaDetalleConceptos = temp.getListaDetalleConceptos();
            if (listaDetalleConceptos != null) {
                List<TbReclamoMesesRefacturarConceptos> listaConceptos = new ArrayList<TbReclamoMesesRefacturarConceptos>(listaDetalleConceptos.size());
                for (DetalleServConc detalleServConc : listaDetalleConceptos) {
                    TbReclamoMesesRefacturarConceptos conceptos = new TbReclamoMesesRefacturarConceptos();
                    conceptos.setNuevoMontoCargado(BigDecimal.valueOf(detalleServConc.getMonto()));
                    conceptos.setTbReciboFacturacionCargos(new TbReciboFacturacionCargos(detalleServConc.getIdCorrRecFac()));
                    conceptos.setTbReclamoMesesRefacturar(tbReclamoMesesRefacturar);
                    listaConceptos.add(conceptos);
                }
                tbReclamoMesesRefacturar.setTbReclamoMesesRefacturarConceptosCollection(listaConceptos);
            }
            listaTbReclamoMesesRefacturar.add(tbReclamoMesesRefacturar);
        }
        return listaTbReclamoMesesRefacturar;
    }

    private List<TbRecursoReconsideracionMesesRefacturar> getListaTbRecursoReconsideracionMesesRefacturar_Negociacion(Session s, List<TO_ReciboFacturacionParaNegociacion> listaToReciboFacturacionParaNegociacion) {
        List<TbRecursoReconsideracionMesesRefacturar> listaTbReclamoMesesRefacturar = new ArrayList<TbRecursoReconsideracionMesesRefacturar>(listaToReciboFacturacionParaNegociacion.size());

        for (TO_ReciboFacturacionParaNegociacion temp : listaToReciboFacturacionParaNegociacion) {
            TbRecursoReconsideracionMesesRefacturar tbRecursoReconsideracionMesesRefacturar = new TbRecursoReconsideracionMesesRefacturar();
            tbRecursoReconsideracionMesesRefacturar.setNumeroDocumento(temp.getIdCorrRecFac());
            tbRecursoReconsideracionMesesRefacturar.setIdTipoDocumentoPago(Parametro.IdTipoDocumentoPago_RF.getInt());
            tbRecursoReconsideracionMesesRefacturar.setMonto(temp.getNuevoMonto());
            tbRecursoReconsideracionMesesRefacturar.setVolumen(temp.getNuevoVolumen());
            tbRecursoReconsideracionMesesRefacturar.setMontoNota(temp.getMontoNota());
            tbRecursoReconsideracionMesesRefacturar.setIdTipoNotaGeneradaT(temp.getIdTipoNotaGeneradaT().shortValue());
            TbReciboFacturacion tbReciboFacturacion = tbReciboFacturacionFacadeLocal.find(s, temp.getIdCorrRecFac());
            if (tbReciboFacturacion == null) {
                throw new RuntimeException("RECIBO FACTURACION ID " + temp.getIdCorrRecFac() + " NO ENCONTRADO");
            }
            tbRecursoReconsideracionMesesRefacturar.setAnioReclamo(tbReciboFacturacion.getAnioFacturacion());
            tbRecursoReconsideracionMesesRefacturar.setMesReclamo(tbReciboFacturacion.getMesFacturacion());
            List<DetalleServConc> listaDetalleConceptos = temp.getListaDetalleConceptos();
            if (listaDetalleConceptos != null) {
                List<TbRecursoReconsideracionMesesRefacturarConceptos> listaConceptos = new ArrayList<TbRecursoReconsideracionMesesRefacturarConceptos>(listaDetalleConceptos.size());
                for (DetalleServConc detalleServConc : listaDetalleConceptos) {
                    TbRecursoReconsideracionMesesRefacturarConceptos conceptos = new TbRecursoReconsideracionMesesRefacturarConceptos();
                    conceptos.setNuevoMontoCargado(BigDecimal.valueOf(detalleServConc.getMonto()));
                    conceptos.setTbReciboFacturacionCargos(new TbReciboFacturacionCargos(detalleServConc.getIdCorrRecFac()));
                    conceptos.setTbRecursoReconsideracionMesesRefacturar(tbRecursoReconsideracionMesesRefacturar);
                    listaConceptos.add(conceptos);
                }
                tbRecursoReconsideracionMesesRefacturar.setTbRecursoReconsideracionMesesRefacturarConceptosCollection(listaConceptos);
            }
            listaTbReclamoMesesRefacturar.add(tbRecursoReconsideracionMesesRefacturar);
        }
        return listaTbReclamoMesesRefacturar;
    }

    private void validarAsignarNegociador(Session s, TbNegociacion tbNegociacion) {
        String dniUsuario = servicioUsuario.getDniUsuario();
        TbNegociador negociador = (TbNegociador) s.get(TbNegociador.class, dniUsuario);
        if (negociador == null) throw new ExceptionComercial("EL USUARIO: " + dniUsuario + " NO SE ENCUENTRA REGISTRADO COMO NEGOCIADOR");
        if (!negociador.getFlagHabilitado()) throw new ExceptionComercial("EL NEGOCIADOR: " + dniUsuario + " NO SE ENCUENTRA HABILITADO");        
        if(tbNegociacion!=null){ //si es null es negociación para editar
            tbNegociacion.setNombresNegociador(negociador.getNombres());
            tbNegociacion.setTbNegociador(negociador);
        }
    }

    private void validarAsignarReclamoReconsideracionATbNegociacion(Session s, ObjetoNegociacion orn, TbNegociacion tbNegociacion) {
        TbReclamo tbReclamo = null;
        TbRecursoReconsideracion tbRecursoReconsideracion = null;
        Long numReclamo = orn.getNumReclamo();
        Long numReconsideracion = orn.getNumRecursoReconsideracion();
        if (numReclamo > -1) {
            tbReclamo = tbReclamoFacadeLocal.find(s, numReclamo);
            if (tbReclamo == null) throw new ExceptionComercial("RECLAMO N° " + numReclamo + " NO SE ENCUENTRA REGISTRADO");            
        } else if (numReconsideracion > -1) {
            tbRecursoReconsideracion = tbRecursoReconsideracionFacadeLocal.find(s, numReconsideracion);
            if (tbRecursoReconsideracion == null) throw new ExceptionComercial("RECURSO DE RECONSIDERACI\u00d3N N° " + numReconsideracion + " NO SE ENCUENTRA REGISTRADO");            
        }
        tbNegociacion.setTbReclamo(tbReclamo);
        tbNegociacion.setTbRecursoReconsideracion(tbRecursoReconsideracion);
    }
    
    private void validarReclamoParaRegistarNegociacion(Session s, ObjetoNegociacion orn) {
        
        if(orn.getNumReclamo() != -1){
            TbReclamo tbReclamo = (TbReclamo) s.get(TbReclamo.class, orn.getNumReclamo());        
            if (Boolean.TRUE.equals(tbReclamo.getFlagReclamoFinalizado())) throw new ExceptionComercial("NO SE PUEDE REGISTRAR NEGOCIACION. " + tbReclamo.getObservacionFin());
        }else{
            TbRecursoReconsideracion tbRecursoReconsideracion = (TbRecursoReconsideracion) s.get(TbRecursoReconsideracion.class, orn.getNumRecursoReconsideracion());        
            if (Boolean.TRUE.equals(tbRecursoReconsideracion.getTbReclamo().getFlagReclamoFinalizado())) throw new ExceptionComercial("NO SE PUEDE REGISTRAR NEGOCIACION. " + tbRecursoReconsideracion.getTbReclamo().getObservacionFin());
        }
    }

    private TbNegociacion obtenerTbNegociacion(TO_Negociacion toNegociacion) throws Exception {
        TbNegociacion tbNegociacion = new TbNegociacion();        
        tbNegociacion.setFechaNegociacion(new Fecha(toNegociacion.getFechaNegociacion()).getDate());        
        tbNegociacion.setFlagClienteDesacuerdo(toNegociacion.getFlagClienteDesacuerdo());
        tbNegociacion.setFlagClienteDesacuerdoParcial(toNegociacion.getFlagClienteDesacuerdoParcial());
        tbNegociacion.setFlagClientePresente(toNegociacion.getFlagClientePresente());
        tbNegociacion.setFlagFundado(toNegociacion.getFlagFundado());
        tbNegociacion.setFlagImprocedente(toNegociacion.getFlagImprocedente());
        tbNegociacion.setFlagNegociacionAFavorEps(toNegociacion.isFlagNegociacionAFavorEps());
        tbNegociacion.setFlagSubsisteReclamo(toNegociacion.getFlagSubsisteReclamo());        
        tbNegociacion.setHoraFinNegociacion(new Fecha(toNegociacion.getHoraFinNegociacion(),Fecha.DATE_FORMAT_HOUR_MSEC).getDate());        
        tbNegociacion.setHoraInicioNegociacion(new Fecha(toNegociacion.getHoraInicioNegociacion(),Fecha.DATE_FORMAT_HOUR).getDate());        
        tbNegociacion.setIdCorrNegociacion(toNegociacion.getIdCorrNegociacion());
        tbNegociacion.setNumInscripcion(toNegociacion.getNumInscripcion());
        tbNegociacion.setObservaciones(toNegociacion.getObservaciones());
        tbNegociacion.setPropuestaEps(toNegociacion.getPropuestaEps());
        tbNegociacion.setPropuestaReclamante(toNegociacion.getPropuestaReclamante());
        tbNegociacion.setPuntosAcuerdo(toNegociacion.getPuntosAcuerdo());
        tbNegociacion.setPuntosDesacuerdo(toNegociacion.getPuntosDesacuerdo());
        tbNegociacion.setFlagLiberarRecibos(toNegociacion.getFlagLiberarRecibos());
        tbNegociacion.setFlagTieneResolucion(toNegociacion.getFlagTieneResolucion());
        return tbNegociacion;
    }

    private TbReclamosResoluciones obtenerTbReclamosResoluciones(TO_ReclamosResoluciones toReclamosResoluciones) {
        if (toReclamosResoluciones == null) return null;        
        TbReclamosResoluciones tbReclamosResoluciones = new TbReclamosResoluciones();
        tbReclamosResoluciones.setAnalisis(toReclamosResoluciones.getAnalisis());
        tbReclamosResoluciones.setConsideracion(toReclamosResoluciones.getConsideracion());
        tbReclamosResoluciones.setResolucion(toReclamosResoluciones.getResolucion());
        tbReclamosResoluciones.setVisto(toReclamosResoluciones.getVisto());
        return tbReclamosResoluciones;
    }

    @Override
    public void registrarNegociacion(ObjetoNegociacion orn) throws Exception {
        Session s = null;
        Transaction transaccion = null;

        try {
            s = Sesion.getSesionComercial();
            transaccion = s.beginTransaction();
            transaccion.begin();
            Date fecha = Calendar.getInstance().getTime();        
            validarReclamoParaRegistarNegociacion(s, orn);            
            if(orn.getIdTipoOperacionNegociacion() == Parametro.idTipoOperacionNegociacion_REGISTRO.getInt()){                
                TbNegociacion tbNegociacion = obtenerTbNegociacion(orn.getToNegociacion());
                validarAsignarNegociador(s, tbNegociacion);                
                validarAsignarReclamoReconsideracionATbNegociacion(s, orn, tbNegociacion);                                                    
                s.save(tbNegociacion);
                registrarComportamientoComercialNegociacionResolucion(s, tbNegociacion, false, fecha); //FALSE porque se registrará comportamiento para negociacion
                if (tbNegociacion.getFlagTieneResolucion()) {                    
                    registrarResolucionFromNegociacion(s, tbNegociacion, orn.getToReclamosResoluciones(), fecha);
                    registrarComportamientoComercialNegociacionResolucion(s, tbNegociacion, true, fecha);//TRUE porque se registrará comportamiento comercial para la resolución                
                }
                if (tbNegociacion.getFlagFundado()) {                    
                    registrarMesesReclamadosSegunNegociacion(s, orn.getListaRecibosFacturacionNegociacion(), tbNegociacion);
                    Map<String, Object> map = obtenerAreaDerivarReclamo(s, tbNegociacion, Parametro.resultadoNegociacion_FUNDADO);
                    //Parametro parametroAreaDerivar = (Parametro) map.get("area");
                    //String mensajeDerivacion = (String) map.get("mensajeDerivacion");
                    derivarReclamoNegociacion(s, tbNegociacion, (Parametro) map.get("area"), Parametro.resultadoNegociacion_FUNDADO, orn, (String) map.get("mensajeDerivacion"), Parametro.idTipoOperacionNegociacion_REGISTRO, fecha);
                } else {                    
                    if (tbNegociacion.getFlagLiberarRecibos()) tbReclamoFacadeLocal.revertirEstadoOriginalRecibosEnReclamo(s, tbNegociacion.getTbReclamo(),false);                    
                    Map<String, Object> map = obtenerAreaDerivarReclamo(s, tbNegociacion, Parametro.resultadoNegociacion_INFUNDADO);                    
                    derivarReclamoNegociacion(s, tbNegociacion, (Parametro) map.get("area"), Parametro.resultadoNegociacion_INFUNDADO, orn, (String) map.get("mensajeDerivacion"), Parametro.idTipoOperacionNegociacion_REGISTRO, fecha);
                }
                if (tbNegociacion.getTbRecursoReconsideracion() != null) {                                    
                    if (!tbNegociacion.getTbRecursoReconsideracion().getTbReclamo().getIdEstadoReclamoT().equals(Parametro.IdEstadoReclamo_ATENDIDO.getVal())) tbNegociacion.getTbRecursoReconsideracion().getTbReclamo().setIdEstadoReclamoT(Parametro.IdEstadoReclamo_NEGOCIACION_RECONSIDERACION_REALIZADA.getVal());                
                    tbNegociacion.getTbRecursoReconsideracion().setIdEstadoReconsideracionT(Parametro.IdEstadoReconsideracion_NEGOCIACION_REALIZADA.getVal());
                    s.update(tbNegociacion.getTbRecursoReconsideracion());
                } else if (tbNegociacion.getTbReclamo() != null) {                    
                    tbNegociacion.getTbReclamo().setIdEstadoReclamoT(Parametro.IdEstadoReclamo_NEGOCIACION_RECLAMO_REALIZADA.getVal());
                    s.update(tbNegociacion.getTbReclamo());
                }                
                orn.getToNegociacion().setIdCorrNegociacion(tbNegociacion.getIdCorrNegociacion());
                //NOTIFICAR POR CORREO
                notificarPorCorreoActaNegociacion(s, tbNegociacion, fecha) ;
            }else{                                
                if(orn.getIdTipoOperacionNegociacion() == Parametro.idTipoOperacionNegociacion_EDICION.getInt()){
                    validarAsignarNegociador(s, null);
                    //NegociacionEdicionAutorizada negociacionEdicionAutorizada = orn.getNegociacionEdicionAutorizada(); usar tbNegociacionEdicionAutorizada 
                    TbNegociacion tbNegociacion = (TbNegociacion) s.get(TbNegociacion.class, orn.getToNegociacion().getIdCorrNegociacion());
                    TbReclamosResoluciones tbReclamosResoluciones = tbNegociacion.getTbReclamosResoluciones(); 
                    //TbNegociacionEdicionAutorizada tbNegociacionEdicionAutorizada = tbNegociacion.getTbNegociacionEdicionAutorizada(); //Se guardará el correlativo de autorización sino hasta que se registre la edición
                    TbNegociacionEdicionAutorizada tbNegociacionEdicionAutorizada = (TbNegociacionEdicionAutorizada) s.getNamedQuery("TbNegociacionEdicionAutorizada.findByNegociacion").setLong("idCorrNegociacion", tbNegociacion.getIdCorrNegociacion()).setMaxResults(1).uniqueResult();                    
                    if(tbNegociacionEdicionAutorizada.getFlagEdicionResolucion() || (tbNegociacionEdicionAutorizada.getFlagEdicionRecibo() || Boolean.TRUE.equals(orn.getToNegociacion().getFlagFundado()))){ //Cuando se edita recibo se puede generar resolucion
                        if(orn.getToNegociacion().getFlagTieneResolucion()) //Para evitar que cuando solo sea edicion de recibos sin edicion de resolucion sin generer resolucion en la edicion no se guarde la resolucion pue sno se modifico
                            if(tbReclamosResoluciones!=null){
                                //TbReclamosResoluciones tbReclamosResoluciones = tbNegociacion.getTbReclamosResoluciones();
                                tbNegociacionEdicionAutorizada.setVisto(tbReclamosResoluciones.getVisto());
                                tbNegociacionEdicionAutorizada.setConsideracion(tbReclamosResoluciones.getConsideracion());
                                tbNegociacionEdicionAutorizada.setAnalisis(tbReclamosResoluciones.getAnalisis());
                                tbNegociacionEdicionAutorizada.setResolucion(tbReclamosResoluciones.getResolucion());

                                tbReclamosResoluciones.setVisto(orn.getToReclamosResoluciones().getVisto());
                                tbReclamosResoluciones.setConsideracion(orn.getToReclamosResoluciones().getConsideracion());
                                tbReclamosResoluciones.setAnalisis(orn.getToReclamosResoluciones().getAnalisis());
                                tbReclamosResoluciones.setResolucion(orn.getToReclamosResoluciones().getResolucion());
                                s.update(tbReclamosResoluciones);
                                s.flush();
                            }else{
                                registrarResolucionFromNegociacion(s, tbNegociacion, orn.getToReclamosResoluciones(), fecha);
                                registrarComportamientoComercialNegociacionResolucion(s, tbNegociacion, true, fecha);
                            }                        
                    }
                    if(tbNegociacionEdicionAutorizada.getFlagEdicionActa()){                                                
                        Boolean flagTieneResolucion = orn.getToNegociacion().getFlagTieneResolucion();                        
                        //verificar si negociacion tiene resolucion y solo tiene que editarse el acta
                        if(tbNegociacion.getFlagTieneResolucion() && (!tbNegociacionEdicionAutorizada.getFlagEdicionResolucion()&&!tbNegociacionEdicionAutorizada.getFlagEdicionRecibo()))
                            flagTieneResolucion = tbNegociacion.getFlagTieneResolucion();
                        tbNegociacionEdicionAutorizada.setPropuestaEps(tbNegociacion.getPropuestaEps());
                        tbNegociacionEdicionAutorizada.setPropuestaReclamante(tbNegociacion.getPropuestaReclamante());
                        tbNegociacionEdicionAutorizada.setPuntosAcuerdo(tbNegociacion.getPuntosAcuerdo());
                        tbNegociacionEdicionAutorizada.setPuntosDesacuerdo(tbNegociacion.getPuntosDesacuerdo());
                        tbNegociacionEdicionAutorizada.setObservaciones(tbNegociacion.getObservaciones());                        
                        tbNegociacionEdicionAutorizada.setFlagFundado(tbNegociacion.getFlagFundado());
                        tbNegociacionEdicionAutorizada.setFlagImprocedente(tbNegociacion.getFlagImprocedente());
                        tbNegociacionEdicionAutorizada.setFlagClienteDesacuerdo(tbNegociacion.getFlagClienteDesacuerdo());
                        tbNegociacionEdicionAutorizada.setFlagClienteDesacuerdoParcial(tbNegociacion.getFlagClienteDesacuerdoParcial());
                        tbNegociacionEdicionAutorizada.setFlagClientePresente(tbNegociacion.getFlagClientePresente());
                        tbNegociacionEdicionAutorizada.setFlagTieneResolucion(tbNegociacion.getFlagTieneResolucion());
                        tbNegociacionEdicionAutorizada.setFlagSubsisteReclamo(tbNegociacion.getFlagSubsisteReclamo());                        
                        tbNegociacion.setPropuestaEps(orn.getToNegociacion().getPropuestaEps());
                        tbNegociacion.setPropuestaReclamante(orn.getToNegociacion().getPropuestaReclamante());
                        tbNegociacion.setPuntosAcuerdo(orn.getToNegociacion().getPuntosAcuerdo());
                        tbNegociacion.setPuntosDesacuerdo(orn.getToNegociacion().getPuntosDesacuerdo());
                        tbNegociacion.setObservaciones(orn.getToNegociacion().getObservaciones());
                        //campos que no deberían cambiar solo cuando se edite recibos
                        tbNegociacion.setFlagFundado(orn.getToNegociacion().getFlagFundado());
                        tbNegociacion.setFlagImprocedente(orn.getToNegociacion().getFlagImprocedente());
                        tbNegociacion.setFlagClienteDesacuerdo(orn.getToNegociacion().getFlagClienteDesacuerdo());
                        tbNegociacion.setFlagClienteDesacuerdoParcial(orn.getToNegociacion().getFlagClienteDesacuerdoParcial());
                        tbNegociacion.setFlagClientePresente(orn.getToNegociacion().getFlagClientePresente());
                        tbNegociacion.setFlagTieneResolucion(flagTieneResolucion);
                        tbNegociacion.setFlagSubsisteReclamo(orn.getToNegociacion().getFlagSubsisteReclamo());                        
                        s.update(tbNegociacion);
                        s.flush();
                    }
                    
                    // SE AGREGA LA ULTIMA CONDICION PORQUE PUEDE QUE LA NEGOCIACION SEA INFUNDADA Y NO TENGA RECIBOS REFACTURADOS PERO EN LA EDICION SE DECLARE FUNDADO POR LO QUE DEBERÍA REGISTRARSE LA REFACTURACION GUARDAD SIN IMPORTAR QUE NO SE HAYA HABILIRADO LA EDICI´PON DE RECIBOS
                    
                    if(tbNegociacionEdicionAutorizada.getFlagEdicionRecibo() || Boolean.TRUE.equals(orn.getToNegociacion().getFlagFundado())){ 
                        //NEGOCIACIÓN DE RECLAMO
                        if (tbNegociacion.getTbReclamo() != null){
                            List<TbReclamoMesesRefacturar> listaTbReclamoMesesRefacturar = new ArrayList<TbReclamoMesesRefacturar>(tbNegociacion.getTbReclamoMesesRefacturarCollection());                                                                            
                            Collections.sort(listaTbReclamoMesesRefacturar, new Comparator<TbReclamoMesesRefacturar>() { @Override public int compare(TbReclamoMesesRefacturar o1, TbReclamoMesesRefacturar o2) { return o1.getIdCorrReclamoMesesRefacturar().compareTo(o2.getIdCorrReclamoMesesRefacturar());}});
                            if(!listaTbReclamoMesesRefacturar.isEmpty() && listaTbReclamoMesesRefacturar != null){                            
                                for (TbReclamoMesesRefacturar tbReclamoMesesRefacturar : listaTbReclamoMesesRefacturar) {
                                    //ELIMINAR TABLA DE CONCEPTOS DE LOS MESES A REFACTURAR
                                    List<TbReclamoMesesRefacturarConceptos> listaTbReclamoMesesRefacturarConceptos = new ArrayList<TbReclamoMesesRefacturarConceptos>(tbReclamoMesesRefacturar.getTbReclamoMesesRefacturarConceptosCollection());
                                    //ELIMINAR TABLA DE MESES A REFACTURAR
                                    TbNegociacionEdicionAutorizadaMesesRefacturar tbNegociacionEdicionAutorizadaMesesRefacturar = new TbNegociacionEdicionAutorizadaMesesRefacturar();                                                                
                                    tbNegociacionEdicionAutorizadaMesesRefacturar.setTbNegociacionEdicionAutorizada(tbNegociacionEdicionAutorizada);
                                    tbNegociacionEdicionAutorizadaMesesRefacturar.setAnioReclamo(tbReclamoMesesRefacturar.getAnioReclamo());
                                    tbNegociacionEdicionAutorizadaMesesRefacturar.setMesReclamo(tbReclamoMesesRefacturar.getMesReclamo());
                                    tbNegociacionEdicionAutorizadaMesesRefacturar.setMonto(tbReclamoMesesRefacturar.getMonto());
                                    tbNegociacionEdicionAutorizadaMesesRefacturar.setIdTipoDocumentoPago(tbReclamoMesesRefacturar.getIdTipoDocumentoPago());
                                    tbNegociacionEdicionAutorizadaMesesRefacturar.setNumeroDocumento(tbReclamoMesesRefacturar.getNumeroDocumento());
                                    tbNegociacionEdicionAutorizadaMesesRefacturar.setVolumen(tbReclamoMesesRefacturar.getVolumen());
                                    tbNegociacionEdicionAutorizadaMesesRefacturar.setMontoNota(tbReclamoMesesRefacturar.getMontoNota());
                                    tbNegociacionEdicionAutorizadaMesesRefacturar.setIdTipoNotaGeneradaT(tbReclamoMesesRefacturar.getIdTipoNotaGeneradaT());
                                    s.save(tbNegociacionEdicionAutorizadaMesesRefacturar);
                                    s.flush();

                                    if(!listaTbReclamoMesesRefacturarConceptos.isEmpty() && listaTbReclamoMesesRefacturarConceptos != null){                                        
                                        Collections.sort(listaTbReclamoMesesRefacturarConceptos, new Comparator<TbReclamoMesesRefacturarConceptos>() { @Override public int compare(TbReclamoMesesRefacturarConceptos o1, TbReclamoMesesRefacturarConceptos o2) { return o1.getIdCorrReclamoMesesRefacturarConceptos().compareTo(o2.getIdCorrReclamoMesesRefacturarConceptos());}});
                                        for (TbReclamoMesesRefacturarConceptos tbReclamoMesesRefacturarConceptos : listaTbReclamoMesesRefacturarConceptos) {                                                                                        
                                            TbNegociacionEdicionAutorizadaMesesRefacturarConceptos tbNegociacionEdicionAutorizadaMesesRefacturarConceptos = new TbNegociacionEdicionAutorizadaMesesRefacturarConceptos();                                        
                                            tbNegociacionEdicionAutorizadaMesesRefacturarConceptos.setTbReciboFacturacionCargos(tbReclamoMesesRefacturarConceptos.getTbReciboFacturacionCargos());
                                            tbNegociacionEdicionAutorizadaMesesRefacturarConceptos.setTbNegociacionEdicionAutorizadaMesesRefacturar(tbNegociacionEdicionAutorizadaMesesRefacturar);
                                            tbNegociacionEdicionAutorizadaMesesRefacturarConceptos.setNuevoMontoCargado(tbReclamoMesesRefacturarConceptos.getNuevoMontoCargado());

                                            s.delete(tbReclamoMesesRefacturarConceptos);                                        
                                            s.save(tbNegociacionEdicionAutorizadaMesesRefacturarConceptos);                                        
                                        }
                                    }
                                    s.delete(tbReclamoMesesRefacturar);
                                    s.flush();
                                }                                                
                            }                        
                            registrarMesesReclamadosSegunNegociacion(s, orn.getListaRecibosFacturacionNegociacion(), tbNegociacion);                        
                        }//NEGOCIACIÓN DE RECONSIDERACION
                        else{
                            List<TbRecursoReconsideracionMesesRefacturar> listaTbRecursoReconsideracionMesesRefacturar = new ArrayList<TbRecursoReconsideracionMesesRefacturar>(tbNegociacion.getTbRecursoReconsideracionMesesRefacturarCollection());                                                
                            Collections.sort(listaTbRecursoReconsideracionMesesRefacturar, new Comparator<TbRecursoReconsideracionMesesRefacturar>() { @Override public int compare(TbRecursoReconsideracionMesesRefacturar o1, TbRecursoReconsideracionMesesRefacturar o2) { return o1.getIdCorrRecursoReconsideracionMesesRefacturar().compareTo(o2.getIdCorrRecursoReconsideracionMesesRefacturar());}});
                            if(!listaTbRecursoReconsideracionMesesRefacturar.isEmpty() && listaTbRecursoReconsideracionMesesRefacturar != null){                            
                                for (TbRecursoReconsideracionMesesRefacturar tbRecursoReconsideracionMesesRefacturar : listaTbRecursoReconsideracionMesesRefacturar) {                                
                                    //ELIMINAR TABLA DE CONCEPTOS DE LOS MESES A REFACTURAR
                                    List<TbRecursoReconsideracionMesesRefacturarConceptos> listaTbRecursoReconsideracionMesesRefacturarConceptos = new ArrayList<TbRecursoReconsideracionMesesRefacturarConceptos>(tbRecursoReconsideracionMesesRefacturar.getTbRecursoReconsideracionMesesRefacturarConceptosCollection());
                                    //ELIMINAR TABLA DE MESES A REFACTURAR
                                    TbNegociacionEdicionAutorizadaMesesRefacturar tbNegociacionEdicionAutorizadaMesesRefacturar = new TbNegociacionEdicionAutorizadaMesesRefacturar();                                                                
                                    tbNegociacionEdicionAutorizadaMesesRefacturar.setTbNegociacionEdicionAutorizada(tbNegociacionEdicionAutorizada);
                                    tbNegociacionEdicionAutorizadaMesesRefacturar.setAnioReclamo(tbRecursoReconsideracionMesesRefacturar.getAnioReclamo());
                                    tbNegociacionEdicionAutorizadaMesesRefacturar.setMesReclamo(tbRecursoReconsideracionMesesRefacturar.getMesReclamo());
                                    tbNegociacionEdicionAutorizadaMesesRefacturar.setMonto(tbRecursoReconsideracionMesesRefacturar.getMonto());
                                    tbNegociacionEdicionAutorizadaMesesRefacturar.setIdTipoDocumentoPago(tbRecursoReconsideracionMesesRefacturar.getIdTipoDocumentoPago());
                                    tbNegociacionEdicionAutorizadaMesesRefacturar.setNumeroDocumento(tbRecursoReconsideracionMesesRefacturar.getNumeroDocumento());
                                    tbNegociacionEdicionAutorizadaMesesRefacturar.setVolumen(tbRecursoReconsideracionMesesRefacturar.getVolumen());
                                    tbNegociacionEdicionAutorizadaMesesRefacturar.setMontoNota(tbRecursoReconsideracionMesesRefacturar.getMontoNota());
                                    tbNegociacionEdicionAutorizadaMesesRefacturar.setIdTipoNotaGeneradaT(tbRecursoReconsideracionMesesRefacturar.getIdTipoNotaGeneradaT());
                                    s.save(tbNegociacionEdicionAutorizadaMesesRefacturar);
                                    s.flush();

                                    if(!listaTbRecursoReconsideracionMesesRefacturarConceptos.isEmpty() && listaTbRecursoReconsideracionMesesRefacturarConceptos != null){                                        
                                        Collections.sort(listaTbRecursoReconsideracionMesesRefacturarConceptos, new Comparator<TbRecursoReconsideracionMesesRefacturarConceptos>() { @Override public int compare(TbRecursoReconsideracionMesesRefacturarConceptos o1, TbRecursoReconsideracionMesesRefacturarConceptos o2) { return o1.getIdCorrRecuroReconsideracionMesesRefacturarConceptos().compareTo(o2.getIdCorrRecuroReconsideracionMesesRefacturarConceptos());}});
                                        for (TbRecursoReconsideracionMesesRefacturarConceptos tbRecursoReconsideracionMesesRefacturarConceptos : listaTbRecursoReconsideracionMesesRefacturarConceptos) {                                                                                        
                                            TbNegociacionEdicionAutorizadaMesesRefacturarConceptos tbNegociacionEdicionAutorizadaMesesRefacturarConceptos = new TbNegociacionEdicionAutorizadaMesesRefacturarConceptos();                                        
                                            tbNegociacionEdicionAutorizadaMesesRefacturarConceptos.setTbReciboFacturacionCargos(tbRecursoReconsideracionMesesRefacturarConceptos.getTbReciboFacturacionCargos());
                                            tbNegociacionEdicionAutorizadaMesesRefacturarConceptos.setTbNegociacionEdicionAutorizadaMesesRefacturar(tbNegociacionEdicionAutorizadaMesesRefacturar);
                                            tbNegociacionEdicionAutorizadaMesesRefacturarConceptos.setNuevoMontoCargado(tbRecursoReconsideracionMesesRefacturarConceptos.getNuevoMontoCargado());

                                            s.delete(tbRecursoReconsideracionMesesRefacturarConceptos);                                        
                                            s.save(tbNegociacionEdicionAutorizadaMesesRefacturarConceptos);                                        
                                        }
                                    }
                                    s.delete(tbRecursoReconsideracionMesesRefacturar);
                                    s.flush();
                                }                                                
                            }                        
                            registrarMesesReclamadosSegunNegociacion(s, orn.getListaRecibosFacturacionNegociacion(), tbNegociacion);
                        }
                    }
                    tbNegociacionEdicionAutorizada.setFechaEdicion(Calendar.getInstance().getTime());
                    tbNegociacionEdicionAutorizada.setIdUsuarioEdicion(servicioUsuario.getDniUsuario());
                    tbNegociacionEdicionAutorizada.setNombreUsuarioEdicion(servicioUsuario.getUsuarioLogueado());
                    tbNegociacionEdicionAutorizada.setFlagAutorizacionUsada(Boolean.TRUE);
                    s.update(tbNegociacionEdicionAutorizada);
                    //Ahora se guarda el correlativo de autorización cuando se registra no cuando se autoriza
                    tbNegociacion.setTbNegociacionEdicionAutorizada(tbNegociacionEdicionAutorizada);
                    s.update(tbNegociacion);
                                        
                    Parametro parametroFundadoInfundado = (tbNegociacion.getFlagFundado()? Parametro.resultadoNegociacion_FUNDADO : Parametro.resultadoNegociacion_INFUNDADO);
                    Map<String, Object> map = obtenerAreaDerivarReclamo(s, tbNegociacion, parametroFundadoInfundado);
                    derivarReclamoNegociacion(s, tbNegociacion, (Parametro) map.get("area"), parametroFundadoInfundado, orn, (String) map.get("mensajeDerivacion"), Parametro.idTipoOperacionNegociacion_EDICION, fecha);
                    orn.getToNegociacion().setIdCorrNegociacion(tbNegociacion.getIdCorrNegociacion());                    
                    registrarComportamientoComercialAutorizacionRegistroEdicionNegociacion(s, tbNegociacion, tbNegociacionEdicionAutorizada, Parametro.idTipoOperacionNegociacion_EDICION.getInt());
                }                
            } 
            verificarNegociacionInfundadaClienteAcuerdo(s, orn); //orn.getNumReclamo(), orn.getToNegociacion().getIdCorrNegociacion());
            transaccion.commit();            
        } catch (Exception e) {
            if (transaccion != null) transaccion.rollback();            
            verlog.info("registrarNegociacion : " + e.getMessage(), e);
            throw e;
        } finally {
            Sesion.cerrarSession(s);
        }
    }
    
    private void notificarPorCorreoActaNegociacion(Session s, TbNegociacion tbNegociacion, Date fecha) throws Exception{
        //TbReclamo tbReclamo = tbReclamoFacadeLocal.find(s, tbNegociacion.getTbRecursoReconsideracion() != null ? tbNegociacion.getTbRecursoReconsideracion().getTbReclamo().getIdCorrReclamo(): tbNegociacion.getTbReclamo().getIdCorrReclamo());
        TbReclamo tbReclamo = tbNegociacion.getTbRecursoReconsideracion() != null ? tbNegociacion.getTbRecursoReconsideracion().getTbReclamo() : tbNegociacion.getTbReclamo();
        TbReclamoSolicitante tbReclamoSolicitante = tbReclamo.getTbReclamoSolicitante();
        String emailSolicitante = tbReclamoSolicitante.getEmail();
        String tarea = "";
        Long idCorrReclamoReconsideracion = null; //tbNegociacion.getTbRecursoReconsideracion() != null ? tbNegociacion.getTbRecursoReconsideracion().getIdCorrRecursoReconsideracion() : tbReclamo.getIdCorrReclamo();        
        String descripcionReclamoReconsideracion = "";
        if(emailSolicitante != null && !emailSolicitante.isEmpty()){
            if(tbNegociacion.getTbRecursoReconsideracion() != null){
                idCorrReclamoReconsideracion = tbNegociacion.getTbRecursoReconsideracion().getIdCorrRecursoReconsideracion();
                descripcionReclamoReconsideracion = "RECURSO DE RECONSIDERACIÓN";
                TbRecursoReconsideracion tbRecursoReconsideracion = tbNegociacion.getTbRecursoReconsideracion();
                TbSeguimientoRecursoReconsideracion tbSeguimientoRecursoReconsideracionUltimo = tbReclamoFacadeLocal.buscarUltimoSeguimientoRecursoReconsideracion(s, tbRecursoReconsideracion.getIdCorrRecursoReconsideracion());
                if (tbSeguimientoRecursoReconsideracionUltimo == null) throw new ExceptionComercial("SEGUIMIENTO DE RECURSO DE RECONSIDERACIÓN NO ENCONTRADO.");                                                
                tarea = "SE NOTIFICÓ AL EMAIL " + emailSolicitante + " LA NEGOCIACIÓN N° " + tbNegociacion.getIdCorrNegociacion() + " DE RECURSO DE RECONSIDERACIÓN N° " + tbRecursoReconsideracion.getIdCorrRecursoReconsideracion();
                TbSeguimientoRecursoReconsideracion tbSeguimientoRecursoReconsideracion = new TbSeguimientoRecursoReconsideracion();
                tbSeguimientoRecursoReconsideracion.setFechaSeguimiento(fecha);
                tbSeguimientoRecursoReconsideracion.setFechaTareaRealizada(fecha);
                tbSeguimientoRecursoReconsideracion.setIdAreaActualT(tbSeguimientoRecursoReconsideracionUltimo.getIdAreaSiguienteT());
                tbSeguimientoRecursoReconsideracion.setTareaAreaActual(tarea);
                tbSeguimientoRecursoReconsideracion.setIdAreaSiguienteT(tbSeguimientoRecursoReconsideracionUltimo.getIdAreaSiguienteT());
                tbSeguimientoRecursoReconsideracion.setTareaAreaSiguiente("SEGUIR CON PROCESO.");
                tbSeguimientoRecursoReconsideracion.setIdUsuario(Parametro.idUsuarioSistema_USUARIO_SISTEMA_1.getVal());
                tbSeguimientoRecursoReconsideracion.setTbRecursoReconsideracion(tbRecursoReconsideracion);
                s.save(tbSeguimientoRecursoReconsideracion);                
                tbRecursoReconsideracion.setNumSeguimientoUlt(tbSeguimientoRecursoReconsideracion.getIdCorrSeguimientoRecursoReconsideracion().intValue());
                tbRecursoReconsideracion.setFechaSeguimientoUlt(fecha);
                s.update(tbRecursoReconsideracion);                
                s.flush();                
             }
            if(tbNegociacion.getTbReclamo() != null){
                idCorrReclamoReconsideracion = tbNegociacion.getTbReclamo().getIdCorrReclamo();
                descripcionReclamoReconsideracion = "RECLAMO";                
                TbSeguimientoReclamos tbSeguimientoReclamosUltimo = tbReclamoFacadeLocal.buscarUltimoSeguimientoReclamo(s, tbReclamo.getIdCorrReclamo());
                if (tbSeguimientoReclamosUltimo == null) throw new ExceptionComercial("SEGUIMIENTO DE RECLAMO NO ENCONTRADO.");                                                
                tarea = "SE NOTIFICÓ AL EMAIL " + emailSolicitante + " LA NEGOCIACIÓN N° " + tbNegociacion.getIdCorrNegociacion() + " DE RECLAMO N° " + tbReclamo.getIdCorrReclamo();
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
                s.update(tbReclamo);                
                s.flush();
            }
             //COMPORTAMIENTO COMERCIAL
            if(tbNegociacion.getNumInscripcion() != null){
                TbComportamientoComercial comportamientoComercial = new TbComportamientoComercial();
                comportamientoComercial.setDescripcion(tarea);
                comportamientoComercial.setFechaProceso(fecha);
                comportamientoComercial.setIdTipoAnexo(tbNegociacion.getTbRecursoReconsideracion() != null ? Parametro.IdAnexo_ENVIO_EMAIL_SOLICITANTE_ACTA_NEGOCIACION_RECONSIDERACION.getVal() : Parametro.IdAnexo_ENVIO_EMAIL_SOLICITANTE_ACTA_NEGOCIACION_RECLAMO.getVal());
                comportamientoComercial.setNumAnexo(tbNegociacion.getIdCorrNegociacion().toString());                    
                comportamientoComercial.setTbSuministro(tbReclamo.getTbSuministro());
                s.save(comportamientoComercial);
            }
            //ENVIO ENAIL
            String emailZonal = servicioUsuario.getEmailZonal(tbReclamo.getIdProvinciaSuministro());
            String passwordZonal = servicioUsuario.getPasswordEmailZonal(tbReclamo.getIdProvinciaSuministro());
            String tituloEmailASolicitante = "NOTIFICACIÓN DEL ACTA DE NEGOCIACIÓN N° " + tbNegociacion.getIdCorrNegociacion() + " DEL " + descripcionReclamoReconsideracion + " N° " + idCorrReclamoReconsideracion;
            Map<String, Object> parametrosEmail = new HashMap<String, Object>();
            String desNumInscripcion = tbNegociacion.getNumInscripcion() == null ? "" : " DEL SUMINISTRO N° " + tbNegociacion.getNumInscripcion();
            String descProvincia = servicioUsuario.getDescripcionProvincia(tbReclamo.getIdProvinciaSuministro());
            String descDistrito = servicioUsuario.getDescripcionDistrito(tbReclamo.getIdProvinciaSuministro(), tbReclamo.getIdDistritoSuministro());
            parametrosEmail.put("MENSAJE", Constantes.AN_MENSAJE_CUERPO_EMAIL_REGISTRO + tbNegociacion.getIdCorrNegociacion() + " DEL " + descripcionReclamoReconsideracion + " N° " + idCorrReclamoReconsideracion + desNumInscripcion + " DE " + descProvincia + " - " + descDistrito);
            parametrosEmail.put("SUB_MENSAJE", Constantes.getANMensajeCuerpoEmail(descripcionReclamoReconsideracion + " N° " + idCorrReclamoReconsideracion));
            String mensaje = plantillaServicio.procesarPlantilla(Constantes.PLANTILLA_RESPUESTA_REGISTRO_ACTA_NEGOCIACION, parametrosEmail);
            Map<String, byte[]> documentosAdjuntos = new HashMap<String, byte[]>();
            String nombreArchivoFormatoReclamo = "ACTA DE NEGOCIACION N° " + tbNegociacion.getIdCorrNegociacion() + ".pdf";
            Map parametrosReporteActaConciliacion = new HashMap();
            parametrosReporteActaConciliacion.put("id_negociacion", tbNegociacion.getIdCorrNegociacion());
            parametrosReporteActaConciliacion.put("duplicado", false);
            if(tbNegociacion.getFlagFundado() && !tbNegociacion.getFlagClienteDesacuerdo() && !tbNegociacion.getFlagClienteDesacuerdoParcial()) {
                parametrosReporteActaConciliacion.put("flag_imprimir_resolucion", true);
            } else {
                parametrosReporteActaConciliacion.put("flag_imprimir_resolucion", false);
            }
            parametrosReporteActaConciliacion.put("SUBREPORT_DIR", helper.Utiles_Recursos.getSUBREPORT_DIR());
            JasperPrint jpFormatoReclamo = reporteDAOLocal.generarReporte(s, "Rep_MAC_Negociacion_Resolucion.jasper", parametrosReporteActaConciliacion);
            byte[] archivoFormatoReclamo = JasperExportManager.exportReportToPdf(jpFormatoReclamo);
            documentosAdjuntos.put(nombreArchivoFormatoReclamo, archivoFormatoReclamo);
            if (!mensajero.sendEmailDesdeNuevoCorreo(emailZonal, passwordZonal, emailSolicitante, tituloEmailASolicitante, mensaje, null, null, null, documentosAdjuntos)) throw new ExceptionComercial("OCURRIÓ UN ERROR AL ENVIAR CORREO POR REGISTRO ACTA DE CONCILIACIÓN");
            if (!mensajero.sendEmailDesdeNuevoCorreo(emailZonal, passwordZonal, Constantes.CORREO_SISGECO, tituloEmailASolicitante, mensaje, null, null, null, documentosAdjuntos)) throw new ExceptionComercial("OCURRIÓ UN ERROR AL ENVIAR CORREO POR REGISTRO ACTA DE CONCILIACIÓN");            
        }        
    }
    
    private void verificarNegociacionInfundadaClienteAcuerdo(Session s, ObjetoNegociacion orn)throws Exception{        
        if(orn.getNumReclamo() !=-1){ //SOLO SE FINALIZA SI LA NEGOCIACON ES DE RECLAMO
            TbNegociacion tbNegociacion = (TbNegociacion) s.get(TbNegociacion.class, orn.getToNegociacion().getIdCorrNegociacion());
            if(tbNegociacion.getFlagClientePresente() && !tbNegociacion.getFlagFundado() && !tbNegociacion.getFlagClienteDesacuerdo()){
                TbReclamo tbReclamo = (TbReclamo) s.get(TbReclamo.class, orn.getNumReclamo());
                if(!(Boolean.TRUE.equals(tbReclamo.getFlagTieneQueja()) && !Boolean.TRUE.equals(tbReclamo.getFlagQuejaAtendida()))){
                    tbReclamoFacadeLocal.finalizarProcesoReclamo(s, tbReclamo, tbNegociacion.getTbRecursoReconsideracion() != null ? Parametro.IdTipoFinalizacionReclamoT_NEGOCIACION_RECONSIDERACION_INFUNDADA_CLIENTE_ACUERDO : Parametro.IdTipoFinalizacionReclamoT_NEGOCIACION_RECLAMO_INFUNDADA_CLIENTE_ACUERDO, null, null, tbNegociacion.getIdCorrNegociacion().toString(), false, null, Boolean.FALSE);
                    orn.setMensajeRegistroNegociacion("RECLAMO SE FINALIZÓ AUTOMÁTICAMENTE.");
                }                
            }
        }        
    }
    
    private void registrarMesesReclamadosSegunNegociacion(Session s, List<TO_ReciboFacturacionParaNegociacion> lista, TbNegociacion tbNegociacion) throws Exception {
//        System.out.println("6");
        if (tbNegociacion.getTbRecursoReconsideracion() != null) {
            List<TbRecursoReconsideracionMesesRefacturar> listaTbRecursoReconsideracionMesesRefacturar = getListaTbRecursoReconsideracionMesesRefacturar_Negociacion(s, lista);
            for (TbRecursoReconsideracionMesesRefacturar tbRecursoReconsideracionMesesRefacturar : listaTbRecursoReconsideracionMesesRefacturar) {
                tbRecursoReconsideracionMesesRefacturar.setTbNegociacion(tbNegociacion);
                s.save(tbRecursoReconsideracionMesesRefacturar);
                Collection<TbRecursoReconsideracionMesesRefacturarConceptos> tbRecursoReconsideracionMesesRefacturarConceptosCollection = tbRecursoReconsideracionMesesRefacturar.getTbRecursoReconsideracionMesesRefacturarConceptosCollection();
                if (tbRecursoReconsideracionMesesRefacturarConceptosCollection != null)
                    for (TbRecursoReconsideracionMesesRefacturarConceptos tbRecursoReconsideracionMesesRefacturarConceptos : tbRecursoReconsideracionMesesRefacturarConceptosCollection)
                        s.save(tbRecursoReconsideracionMesesRefacturarConceptos);                                    
            }
        } else if (tbNegociacion.getTbReclamo() != null) {
            List<TbReclamoMesesRefacturar> listaTbReclamoMesesRefacturar = getListaTbReclamoMesesRefacturar_Negociacion(s, lista);
            for (TbReclamoMesesRefacturar tbReclamoMesesRefacturar : listaTbReclamoMesesRefacturar) {
                tbReclamoMesesRefacturar.setTbNegociacion(tbNegociacion);
                s.save(tbReclamoMesesRefacturar);
                Collection<TbReclamoMesesRefacturarConceptos> tbReclamoMesesRefacturarConceptosCollection = tbReclamoMesesRefacturar.getTbReclamoMesesRefacturarConceptosCollection();
                if (tbReclamoMesesRefacturarConceptosCollection != null)
                    for (TbReclamoMesesRefacturarConceptos tbReclamoMesesRefacturarConceptos : tbReclamoMesesRefacturarConceptosCollection)
                        s.save(tbReclamoMesesRefacturarConceptos);                
            }
        }
    }

    private void registrarComportamientoComercialNegociacionResolucion(Session s, TbNegociacion tbNegociacion, Boolean conResolucion, Date fecha) {
        // REGISTRANDO COMPORTAMIENTO COMERCIAL        
        try {
            if(tbNegociacion.getNumInscripcion() != null){ //CUANDO SEA NEGOCIACION POR RECLAMO SIN NUMERO DE INSCRIPCION
                TbSuministro tbSuministro = null;
                TbReclamo tbReclamo = tbNegociacion.getTbReclamo();
                TbRecursoReconsideracion tbRecursoReconsideracion = tbNegociacion.getTbRecursoReconsideracion();
                String reclamoReconsideracion = (tbReclamo != null) ? " RECLAMO N° " + tbReclamo.getIdCorrReclamo() : ((tbRecursoReconsideracion != null) ? " RECONSIDERACIÓN N° " + tbRecursoReconsideracion.getIdCorrRecursoReconsideracion() : "NO EXISTE RECLAMO NI RECONSIDERACIÓN. VERIFICAR.");
                TbComportamientoComercial comportamientoComercial = new TbComportamientoComercial();
                comportamientoComercial.setDescripcion((!conResolucion ? ("REGISTRO DE NEGOCIACIÓN DE " + reclamoReconsideracion) : ("REGISTRO DE RESOLUCIÓN DE " + reclamoReconsideracion)) + ", POR USUARIO " + servicioUsuario.getDniUsuario() + " - " + servicioUsuario.getUsuarioLogueado());
                comportamientoComercial.setFechaProceso(fecha);//tanto para negociacion y resolucion la fecha de proceso es igual
                comportamientoComercial.setIdTipoAnexo(!conResolucion ? Parametro.IdAnexo_NEGOCIACION.getVal() : Parametro.IdAnexo_RESOLUCION.getVal());
                comportamientoComercial.setNumAnexo(!conResolucion ? "" + tbNegociacion.getIdCorrNegociacion() : "" + tbNegociacion.getTbReclamosResoluciones().getIdCorrReclamoResolucion());
                if (tbNegociacion.getTbReclamo() != null) tbSuministro = tbNegociacion.getTbReclamo().getTbSuministro();
                else if (tbNegociacion.getTbRecursoReconsideracion() != null) tbSuministro = tbNegociacion.getTbRecursoReconsideracion().getTbReclamo().getTbSuministro();            
                comportamientoComercial.setTbSuministro(tbSuministro);
                s.save(comportamientoComercial);
                //s.flush();   
            }            
        } catch (RuntimeException e) {
            verlog.debug("registrarComportamientoComercialNegociacionResolucion: " + e, e);
            throw e;
        }
    }

    @Override
    public RecibosRefacturadosPorReclamo buscarRecibosParaRefacturarPorReclamo(long numReclamo) throws Exception {
        Session s = null;
        RecibosRefacturadosPorReclamo rpn = null;
        try {
            s = Sesion.getSesionComercial();
            List<TO_ReciboFacturacion> listaReciboDeReclamo;
            TbReclamo tbReclamo = tbReclamoFacadeLocal.find(s, numReclamo);
            verificarTbReclamoNegociacion(tbReclamo);
            tbReclamoFacadeLocal.verificarNotificacionResolucion(s, tbReclamo);
            //verificarAreaReclamoReconsideracionApelacion(s, Parametro.IdArea_FACTURACION.getVal(), tbReclamo);
            tbReclamoFacadeLocal.verificarAreaReclamoReconsideracionApelacion(s, Parametro.IdArea_FACTURACION, tbReclamo);
            // tbReclamoFacadeLocal.verificarTieneQueja(tbReclamo); // SOLICITUD DE PATIÑO
            rpn = generarRecibosRefacturadosPorReclamo(tbReclamo, null, null);
            listaReciboDeReclamo = buscarRecibosParaRefacturarPorReclamo(tbReclamo, s);
            rpn.setListaReciboDeReclamo(listaReciboDeReclamo);
        } finally {
            Sesion.cerrarSession(s);
        }
        return rpn;
    }

    @Override
    public RecibosRefacturadosPorReclamo buscarRecibosParaRefacturarPorRecursoReconsideracion(long idRecursoReconsideracion) throws Exception {
        Session s = null;
        RecibosRefacturadosPorReclamo rpn = null;
        try {
            s = Sesion.getSesionComercial();
            List<TO_ReciboFacturacion> listaReciboDeRecursoReconsideracion;
            TbRecursoReconsideracion tbRecursoReconsideracion = this.tbRecursoReconsideracionFacadeLocal.find(s, idRecursoReconsideracion);
            verificaTbRecursoReconsideracionNegociacion(tbRecursoReconsideracion);
            //verificarAreaReclamoReconsideracionApelacion(s, Parametro.IdArea_FACTURACION.getVal(), tbRecursoReconsideracion);
            tbReclamoFacadeLocal.verificarAreaReclamoReconsideracionApelacion(s, Parametro.IdArea_FACTURACION, tbRecursoReconsideracion);
            TbReclamo tbReclamo = tbRecursoReconsideracion.getTbReclamo();
            tbReclamoFacadeLocal.verificarNotificacionResolucion(s, tbReclamo);
             // tbReclamoFacadeLocal.verificarTieneQueja(tbReclamo); 
            rpn = generarRecibosRefacturadosPorReclamo(tbReclamo, tbRecursoReconsideracion, null);
            listaReciboDeRecursoReconsideracion = buscarRecibosParaRefacturarPorRecursoReconsideracion(tbRecursoReconsideracion, s);
            rpn.setListaReciboDeReclamo(listaReciboDeRecursoReconsideracion);
        } finally {
            Sesion.cerrarSession(s);
        }
        return rpn;
    }

    @Override
    public RecibosRefacturadosPorReclamo buscarRecibosParaRefacturarPorSolicitudAplicacion(long numSolicitudAplicacion) throws Exception {
        Session s = null;
        RecibosRefacturadosPorReclamo rrpr = null;
        try {
            s = Sesion.getSesionComercial();
            List<TO_ReciboFacturacion> listaReciboDeSolicitudAplicacion;
            TbSolicitudAplicacion tsa = tbSolicitudAplicacionFacadeLocal.find(s, numSolicitudAplicacion);
            verificaTbSolicitudAplicacionNegociacion(tsa);            
            //verificarAreaReclamoReconsideracionApelacion(s, Parametro.IdArea_FACTURACION.getVal(), tsa.getTbRecursoApelacion());
            tbReclamoFacadeLocal.verificarAreaReclamoReconsideracionApelacion(s, Parametro.IdArea_FACTURACION, tsa.getTbRecursoApelacion());
            TbReclamo tbReclamo = tsa.getTbRecursoApelacion().getTbReclamo();
            tbReclamoFacadeLocal.verificarNotificacionResolucion(s, tbReclamo);
//            tbReclamoFacadeLocal.verificarTieneQueja(tbReclamo); //// APEDIDO DEL SEÑOR PATIÑO POR CORREO DEL 22/05/2024
            rrpr = generarRecibosRefacturadosPorReclamo(tbReclamo, null, tsa);
            listaReciboDeSolicitudAplicacion = buscarRecibosParaRefacturarPorSolicitudAplicacion(tsa, s);
            rrpr.setListaReciboDeReclamo(listaReciboDeSolicitudAplicacion);

        } finally {
            Sesion.cerrarSession(s);
        }
        return rrpr;
    }
    
      
    @Override
    public RecibosRefacturadosPorReclamo buscarRecibosParaRefacturarPorQueja(long numQueja) throws Exception {
         Session s = null;
        TbQueja tbQueja = null;
        RecibosRefacturadosPorReclamo rrpq = null;
        try {
            s = Sesion.getSesionComercial();
            List<TO_ReciboFacturacion> listaReciboDeReclamoQueja;
            tbQueja=(TbQueja)s.createQuery("FROM TbQueja t WHERE t.idCorrQueja=? order by t.idCorrQueja desc").setLong(0, numQueja).setMaxResults(1).uniqueResult();
            if(tbQueja==null){
               throw new ExceptionReclamos("LA QUEJA N° "+numQueja+" NO EXISTE");
            }else if(Integer.parseInt(tbQueja.getIdEstadoQuejaT().trim())==2){
               throw new ExceptionReclamos("LA QUEJA N° "+numQueja+" YA HA SIDO ATENDIDA POR "+tbQueja.getTbQuejaResolucionSunass().getNombreUsuario()+" EN FECHA "+tbQueja.getTbQuejaResolucionSunass().getFechaRegistro()); 
            }else if(tbQueja.getTbQuejaResolucionSunass()==null){
               throw new ExceptionReclamos("LA QUEJA N° "+numQueja+" NO PRESENTA RESOLUCIÓN DE SUNASS"); 
            }else if(Integer.parseInt(tbQueja.getIdTipoDocumentoQuejaT().trim())==1){
               throw new ExceptionReclamos("LA QUEJA N° "+numQueja+" NO PROVIENE DE RECLAMO"); 
            }
            tbReclamoFacadeLocal.verificarAreaReclamoReconsideracionApelacion(s, Parametro.IdArea_FACTURACION, tbQueja);
            TbReclamo tbReclamo = tbReclamoFacadeLocal.find(s, tbQueja.getIdCorrProblemaReclamo());                
            rrpq = generarRecibosRefacturadosPorQueja(tbQueja,tbReclamo);
            listaReciboDeReclamoQueja = buscarRecibosParaRefacturarPorQueja(tbQueja, s);
            rrpq.setListaReciboDeReclamo(listaReciboDeReclamoQueja);
        } finally {
            Sesion.cerrarSession(s);
        }
        return rrpq;
    }
    
    
    /*
    private void verificarTieneQueja(TbReclamo tbReclamo) {
        if (tbReclamo == null) throw new ExceptionComercial("RECLAMO NO EXISTE.");
        if (Boolean.TRUE.equals(tbReclamo.getFlagTieneQueja()) && Boolean.FALSE.equals(tbReclamo.getFlagQuejaAtendida())) throw new ExceptionComercial("RECLAMO TIENE LA QUEJA N° " + tbReclamo.getIdCorrQueja() + " EN CURSO");
    }
    */
    private void verificarTbReclamoNegociacion(TbReclamo tbReclamo) {
        if (tbReclamo == null) throw new ExceptionComercial("RECLAMO NO EXISTE.");        
        if (Boolean.TRUE.equals(tbReclamo.getFlagReclamoFinalizado())) throw new ExceptionComercial(tbReclamo.getObservacionFin());
        Parametro estadoReclamo = Parametro.getEstadoReclamo(tbReclamo.getIdEstadoReclamoT());
        TbNegociacion tbNegociacion = tbReclamo.getTbNegociacion();
        if (tbNegociacion == null) throw new ExceptionComercial("RECLAMO EN ESTADO: " + estadoReclamo.getDescripcion() + ". NO PRESENTA NEGOCIACIÓN.");       
        if (!tbNegociacion.getFlagFundado()) throw new ExceptionComercial("RECLAMO ES INFUNDADO SEGÚN NEGOCIACIÓN N° " + tbNegociacion.getIdCorrNegociacion() + ".");
        /*else {
         System.out.println("verificando...");
         if (!tbNegociacion.getFlagClientePresente()) {
         //verificamos que pasen 15 días para rebajar, usamos la fecha de notificacion de la resolución.
         Calendar fechaActual = Calendar.getInstance();
         Calendar fechaNegociacion = new GregorianCalendar();
         fechaNegociacion.setTime(tbNegociacion.getFechaNegociacion());
         int tiempoTranscurridoDesdeNegociacion = Fecha.numeroDeDiasHabilesEntreFechas(fechaNegociacion, fechaActual);
         System.out.println("tiempoTranscurridoDesdeNegociacion: " + tiempoTranscurridoDesdeNegociacion);
         if (tiempoTranscurridoDesdeNegociacion <= Parametro.NumDiasMinimoRebajaReclamoFundadoClienteAusente.getInt()) {
         System.out.println("es menor");
         throw new ExceptionReclamos("SEGÚN NEGOCIACIÓN N° " + tbNegociacion.getIdCorrNegociacion() + ", RECLAMO FUNDADO CON USUARIO AUSENTE. EJECUCIÓN DISPONIBLE DESPUÉS DE " + Parametro.NumDiasMinimoRebajaReclamoFundadoClienteAusente.getInt() + " DÍAS HÁBILES. TRANSCURRIDOS " + tiempoTranscurridoDesdeNegociacion + "  DÍAS.");
         }
         }
         }*/
        if (Parametro.IdEstadoReclamo_ANULADO.compare(tbReclamo.getIdEstadoReclamoT())) throw new ExceptionReclamos("RECLAMO NÚM. " + tbReclamo.getIdCorrReclamo() + " SE ENCUENTRA ANULADO.");               
        if(tbReclamo.getTbTipoReclamoProblema().getIdCorrTipoReclamoProblema().equals(Parametro.idTipoReclamoProblema_CONSUMO_ATRIBUIBLE_USUARIO_ANTERIOR.getLong()))
            if(tbReclamo.getNumInscripcionGenerado() == null) throw new ExceptionComercial("EL ÁREA DE CATASTRO NO HA GENERADO EL NUEVO SUMINSTRO.");
        TbRecursoApelacion tbRecursoApelacion = tbReclamo.getTbRecursoApelacion();
        if(tbRecursoApelacion != null && !tbRecursoApelacion.getIdEstadoApelacionT().equals(Parametro.IdEstadoApelacion_ANULADO.getVal())) {
            throw new ExceptionComercial("RECLAMO TIENE RECURSO DE APELACIÓN N° " + tbRecursoApelacion.getIdCorrRecursoApelacion() + ". DEBE ATENDERSE APELACIÓN PARA SEGUIR CON ATENCIÓN.");
        }
    }
    
    public void verificaTbRecursoReconsideracionNegociacion(TbRecursoReconsideracion tbRecursoReconsideracion) {
        if (tbRecursoReconsideracion == null) throw new ExceptionComercial("RECURSO DE RECONSIDERACI&Oacute;N NO EXISTE.");        
        if (Boolean.TRUE.equals(tbRecursoReconsideracion.getTbReclamo().getFlagReclamoFinalizado())) throw new ExceptionComercial(tbRecursoReconsideracion.getTbReclamo().getObservacionFin());        
        Parametro estadoRecursoReconsideracion = Parametro.getEstadoReconsideracion(tbRecursoReconsideracion.getIdEstadoReconsideracionT());
        TbNegociacion tbNegociacion = tbRecursoReconsideracion.getTbNegociacion();
        if (tbNegociacion == null) throw new ExceptionComercial("RECURSO DE RECONSIDERACIÓN EN ESTADO: " + estadoRecursoReconsideracion.getDescripcion() + ". NO PRESENTA NEGOCIACIÓN.");        
        if (!tbNegociacion.getFlagFundado()) throw new ExceptionComercial("RECURSO DE RECONSIDERACIÓN ES INFUNDADO SEGÚN NEGOCIACIÓN N° " + tbNegociacion.getIdCorrNegociacion() + ".");        
        if (Parametro.IdEstadoReconsideracion_ANULADO.compare(tbRecursoReconsideracion.getIdEstadoReconsideracionT())) throw new ExceptionReclamos("RECURSO DE RECONSIDERACIÓN N° " + tbRecursoReconsideracion.getIdCorrRecursoReconsideracion() + " SE ENCUENTRA ANULADO.");                
        if(tbRecursoReconsideracion.getTbReclamo().getTbTipoReclamoProblema().getIdCorrTipoReclamoProblema().equals(Parametro.idTipoReclamoProblema_CONSUMO_ATRIBUIBLE_USUARIO_ANTERIOR.getLong()))
            if(tbRecursoReconsideracion.getTbReclamo().getNumInscripcionGenerado() == null) throw new ExceptionComercial("EL ÁREA DE CATASTRO NO HA GENERADO EL NUEVO SUMINSTRO.");                    
        TbReclamo tbReclamo = tbRecursoReconsideracion.getTbReclamo();
        TbRecursoApelacion tbRecursoApelacion = tbReclamo.getTbRecursoApelacion();
        if(tbRecursoApelacion != null && !tbRecursoApelacion.getIdEstadoApelacionT().equals(Parametro.IdEstadoApelacion_ANULADO.getVal())) throw new ExceptionComercial("RECLAMO DE RECURSO DE RECONSIDERACIÓN TIENE RECURSO DE APELACIÓN N° " + tbRecursoApelacion.getIdCorrRecursoApelacion() + ". DEBE ATENDERSE APELACIÓN PARA SEGUIR CON ATENCIÓN.");
    }
    
    public void verificaTbSolicitudAplicacionNegociacion(TbSolicitudAplicacion tbSolicitudAplicacion) {
        if (tbSolicitudAplicacion == null) throw new ExceptionComercial("RECURSO DE APLICACI&Oacute;N NO EXISTE");      
        if (Boolean.TRUE.equals(tbSolicitudAplicacion.getTbRecursoApelacion().getTbReclamo().getFlagReclamoFinalizado())) throw new ExceptionComercial(tbSolicitudAplicacion.getTbRecursoApelacion().getTbReclamo().getObservacionFin());                
        if(tbSolicitudAplicacion.getTbRecursoApelacion().getTbReclamo().getTbTipoReclamoProblema().getIdCorrTipoReclamoProblema().equals(Parametro.idTipoReclamoProblema_CONSUMO_ATRIBUIBLE_USUARIO_ANTERIOR.getLong())){
            if(tbSolicitudAplicacion.getTbRecursoApelacion().getTbReclamo().getNumInscripcionGenerado() == null) throw new ExceptionComercial("EL ÁREA DE CATASTRO NO HA GENERADO EL NUEVO SUMINSTRO.");
        }
    }   

    @Override
    public List<TO_ReciboFacturacion> buscarListaRecibosRefacturadosPorReclamo(Long numReclamo) throws Exception {
        Session s = null;
        List<TO_ReciboFacturacion> listaReciboDeReclamo = new ArrayList<TO_ReciboFacturacion>();
        try {
            s = Sesion.getSesionComercial();
            TbReclamo tbReclamo = tbReclamoFacadeLocal.find(s, numReclamo);
            listaReciboDeReclamo = buscarRecibosParaRefacturarPorReclamo(tbReclamo, s);
        } finally {
            Sesion.cerrarSession(s);
        }
        return listaReciboDeReclamo;
    }
    //*****************************************************************************************

    private void registrarResolucionFromNegociacion(Session s, TbNegociacion tbNegociacion, TO_ReclamosResoluciones toReclamosResoluciones, Date fecha) throws Exception {

        TbReclamosResoluciones tbReclamosResoluciones = new TbReclamosResoluciones();
        tbReclamosResoluciones.setAnalisis(toReclamosResoluciones.getAnalisis().replace("AUTOGENERADO", tbNegociacion.getIdCorrNegociacion().toString()));
        tbReclamosResoluciones.setConsideracion(toReclamosResoluciones.getConsideracion());
        tbReclamosResoluciones.setResolucion(toReclamosResoluciones.getResolucion());
        tbReclamosResoluciones.setVisto(toReclamosResoluciones.getVisto());
        tbReclamosResoluciones.setTbNegociacion(tbNegociacion);
        tbReclamosResoluciones.setAnio(new Fecha(tbNegociacion.getFechaNegociacion()).getAnio());
//        tbReclamosResoluciones.setFechaProceso(new Fecha(toReclamosResoluciones.getFechaProceso(),Fecha.DATE_FORMAT_NOW_MSEC).getDate());
        tbReclamosResoluciones.setFechaProceso(fecha);
        s.save(tbReclamosResoluciones);
        tbNegociacion.setTbReclamosResoluciones(tbReclamosResoluciones);

    }

    private void verificarTbReclamoParaNegociacion(TbReclamo tbReclamo, Integer idTipoOperacionNegociacion, Session s) throws ParseException {
        
        if (tbReclamo == null) throw new ExceptionComercial("RECLAMO NO EXISTE");        
        if (Boolean.TRUE.equals(tbReclamo.getFlagReclamoFinalizado())) throw new ExceptionComercial("RECLAMO FINALIZADO. OBSERVACIÓN: "+tbReclamo.getObservacionFin());                
        servicioUsuario.verificarUsuarioProvDist(tbReclamo.getIdProvinciaSuministro(), tbReclamo.getIdDistritoSuministro());       
        //TbTipoReclamoProblema tbTipoReclamoProblema = tbReclamo.getTbTipoReclamoProblema();
        //System.out.println("isFlagRequiereInspeccion" + tbTipoReclamoProblema.isFlagRequiereInspeccion());
        //if (tbTipoReclamoProblema.isFlagRequiereInspeccion()) { //para evitar que se llegue nulo para nuevos tipos con flag isnpeccion opcional(nul)
        //if (tbReclamo.getFechaInspeccion()!=null) { algunos reclamos se guardan si fecha de inspección porque no se pudo generar, mejor consular flad
        if (Boolean.TRUE.equals(tbReclamo.getFlagSolicitaInspeccion()) || tbReclamo.getFechaInspeccion()!=null){
            String mensajePersonalizado = "";
            Collection<TbReclamoInspeccionInterna> collectiontbReclamoInspeccionInterna = tbReclamo.getTbReclamoInspeccionInternaCollection();
            if (collectiontbReclamoInspeccionInterna != null) {
                for (TbReclamoInspeccionInterna reclamoInspeccionInterna : collectiontbReclamoInspeccionInterna) {
                    if (reclamoInspeccionInterna.getFecha() == null) {
                        mensajePersonalizado = "RECLAMO REQUIERE QUE SE HAYA REGISTRADO INSPECCION INTERNA";
                        break;
                    }
                }
            }
            Collection<TbReclamoInspeccionExterna> collectiontbReclamoInspeccionExterna = tbReclamo.getTbReclamoInspeccionExternaCollection();
            if (collectiontbReclamoInspeccionExterna != null) {
                for (TbReclamoInspeccionExterna reclamoInspeccionExterna : collectiontbReclamoInspeccionExterna) {
//                    System.out.println("getIdCorrReclamoInspeccionExterna: " + reclamoInspeccionExterna.getIdCorrReclamoInspeccionExterna());
                    if (reclamoInspeccionExterna.getFecha() == null) {
                        mensajePersonalizado += " Y EXTERNA";
                        break;
                    }
                }
            }
            if (mensajePersonalizado.length() > 0) throw new ExceptionComercial(mensajePersonalizado);
        }
        verificarTbNegociacionParaNegociacion(tbReclamo, null, idTipoOperacionNegociacion, s);
    }

    private void verificarTbRecursoReconsideracionParaNegociacion(TbRecursoReconsideracion tbRecursoReconsideracion, Integer idTipoOperacionNegociacion, Session s) throws ParseException {
        if (tbRecursoReconsideracion == null) throw new ExceptionComercial("RECURSO DE RECONSIDERACION NO EXISTE");        
        if (Boolean.TRUE.equals(tbRecursoReconsideracion.getTbReclamo().getFlagReclamoFinalizado())) throw new ExceptionComercial(tbRecursoReconsideracion.getTbReclamo().getObservacionFin());               
        if (Boolean.TRUE.equals(tbRecursoReconsideracion.getFlagEsExtemporaneo())) throw new ExceptionComercial("RECURSO DE RECONSIDERACIÓN TIENE RESOLUCIÓN POR EXTEMPORANEIDAD.");               
        servicioUsuario.verificarUsuarioProvDist(tbRecursoReconsideracion.getTbReclamo().getIdProvinciaSuministro(), tbRecursoReconsideracion.getTbReclamo().getIdDistritoSuministro());        
        verificarTbNegociacionParaNegociacion(null, tbRecursoReconsideracion, idTipoOperacionNegociacion, s);
    }    

    private ReclamoParaNegociacion generarReclamoParaNegociacion(TbReclamo tbReclamo, Integer idTipoOperacionNegociacion, Session s) {
        ReclamoParaNegociacion reclamoParaNegociacion = null;
        if (tbReclamo != null) {
            reclamoParaNegociacion = new ReclamoParaNegociacion();
            TbReclamoSolicitante tbReclamoSolicitante = tbReclamo.getTbReclamoSolicitante();
            TbTipoReclamoProblema tbTipoReclamoProblema = tbReclamo.getTbTipoReclamoProblema();
            String nombres = tbReclamoSolicitante.getNombres();
            String apMaterno = tbReclamoSolicitante.getApMaterno();
            String apPaterno = tbReclamoSolicitante.getApPaterno();
            Date fechaReclamo = tbReclamo.getFechaReclamo();
            Date horaReclamo = tbReclamo.getHoraReclamo();
            String idEstadoReclamoT = tbReclamo.getIdEstadoReclamoT();
            String fechaNegociacion = new Fecha().getFecha();;
            Parametro estadoReclamo = Parametro.getEstadoReclamo(idEstadoReclamoT);
            String provinciaSuministro = tbReclamo.getTbSuministro() == null ? "" : servicioUsuario.getDescripcionProvincia(tbReclamo.getTbSuministro().getIdProvincia());
            String distritoSuministro = tbReclamo.getTbSuministro() == null ? "" : servicioUsuario.getDescripcionDistrito(tbReclamo.getTbSuministro().getIdProvincia(), tbReclamo.getTbSuministro().getIdDistrito());
            String provinciaDireccionProcesal = servicioUsuario.getDescripcionProvincia(tbReclamoSolicitante.getProvincia());
            String distritoDireccionProcesal = servicioUsuario.getDescripcionDistrito(tbReclamoSolicitante.getProvincia(), tbReclamoSolicitante.getDistrito());

            reclamoParaNegociacion.setHoraIniNegociacion(new Fecha(Calendar.getInstance().getTime(), Fecha.DATE_FORMAT_HOUR).getFecha());
            reclamoParaNegociacion.setFechaNegociacion(fechaNegociacion);
            reclamoParaNegociacion.setHoraReclamo(horaReclamo.toString());
            reclamoParaNegociacion.setFechaReclamo(new Fecha(fechaReclamo).getFecha());
            reclamoParaNegociacion.setDescEstadoReclamo(estadoReclamo.getDescripcion());
            reclamoParaNegociacion.setIdEstadoReclamo(estadoReclamo.getVal());
            reclamoParaNegociacion.setDescTipoReclamoProblema(tbTipoReclamoProblema.getDescripcion());
            reclamoParaNegociacion.setIdTipoReclamoProblema(tbTipoReclamoProblema.getIdCorrTipoReclamoProblema());
            reclamoParaNegociacion.setApMaterno(apMaterno);
            reclamoParaNegociacion.setApPaterno(apPaterno);
            reclamoParaNegociacion.setNombres(nombres);
            reclamoParaNegociacion.setRazonSocial(tbReclamoSolicitante.getRazonSocial());
            reclamoParaNegociacion.setFundamentoReclamo(tbReclamo.getFundamentoReclamo());
            reclamoParaNegociacion.setIdTipoDocumentoT(tbReclamoSolicitante.getIdTipoDocumentoT());
            reclamoParaNegociacion.setIdCliente(tbReclamoSolicitante.getIdCliente());            
            reclamoParaNegociacion.setNumInscripcion(tbReclamo.getTbSuministro() == null ? null : tbReclamo.getTbSuministro().getNumInscripcion());
            reclamoParaNegociacion.setNumReclamo(tbReclamo.getIdCorrReclamo());
            reclamoParaNegociacion.setDireccionSuministro(tbReclamo.getTbSuministro() == null ? null : (tbReclamo.getTbSuministro().getDireccionPredio() + (", " + provinciaSuministro + " - " + distritoSuministro)));
            reclamoParaNegociacion.setSolicitante(apPaterno + " " + apMaterno + " " + nombres);
            reclamoParaNegociacion.setNumeroNotificacionAudiencia(tbReclamo.getNumeroNotificacionAudiencia());

            String dirProcesal = "";
            if (tbReclamoSolicitante.getNumeroProcesal() != null) {
                if (tbReclamoSolicitante.getManzanaProcesal() != null) dirProcesal = tbReclamoSolicitante.getViaProcesal() + " N\u00b0 " + tbReclamoSolicitante.getNumeroProcesal() + " - " + tbReclamoSolicitante.getZonaProcesal() + " MZ. " + tbReclamoSolicitante.getManzanaProcesal() + " LT. " + tbReclamoSolicitante.getLoteProcesal();
                else dirProcesal = tbReclamoSolicitante.getViaProcesal() + " N\u00b0 " + tbReclamoSolicitante.getNumeroProcesal() + " - " + tbReclamoSolicitante.getZonaProcesal();               
            } else {
                if (tbReclamoSolicitante.getManzanaProcesal() != null) dirProcesal = tbReclamoSolicitante.getViaProcesal() + " - " + tbReclamoSolicitante.getZonaProcesal() + " MZ. " + tbReclamoSolicitante.getManzanaProcesal() + " LT. " + tbReclamoSolicitante.getLoteProcesal();                
            }
            reclamoParaNegociacion.setDireccionProcesal(tbReclamoSolicitante.getDireccionProcesal() + (", " + provinciaDireccionProcesal + " - " + distritoDireccionProcesal));
            reclamoParaNegociacion.setEntidadPrestadora(Parametro.DescEmpresaPrestadora.getDescripcion());
            String unidadesUso = tbReclamo.getTbSuministro() == null ? "" : bussinessSuministro.obtenerUnidadesdeUsoParaNegociacion(s, tbReclamo.getTbSuministro().getNumInscripcion());
            setearDatosResolucionDeNegociacion(reclamoParaNegociacion, tbReclamo, null, idTipoOperacionNegociacion, unidadesUso, s);
        }
        return reclamoParaNegociacion;
    }
    
    private ReclamoParaNegociacion generarReconsideracionParaNegociacion(TbRecursoReconsideracion tbRecursoReconsideracion, Integer idTipoOperacionNegociacion, Session s) {
        ReclamoParaNegociacion reclamoParaNegociacion = null;
        if (tbRecursoReconsideracion != null) {
            reclamoParaNegociacion = new ReclamoParaNegociacion();
            TbRecursoReconsideracionSolicitante tbRecursoReconsideracionSolicitante = tbRecursoReconsideracion.getTbRecursoReconsideracionSolicitante();
            TbReclamo tbReclamo = tbRecursoReconsideracion.getTbReclamo();
            if (tbReclamo == null) throw new ExceptionComercial("RECLAMO NO EXISTE PARA RECURSO DE RECONSIDERACION N\u00b0 " + tbRecursoReconsideracion.getIdCorrRecursoReconsideracion());            
            TbTipoReclamoProblema tbTipoReclamoProblema = tbReclamo.getTbTipoReclamoProblema();
            String nombres = tbRecursoReconsideracionSolicitante.getNombres();
            String apMaterno = tbRecursoReconsideracionSolicitante.getApMaterno();
            String apPaterno = tbRecursoReconsideracionSolicitante.getApPaterno();
            Date fechaReclamo = tbReclamo.getFechaReclamo();
            Date horaReclamo = tbReclamo.getHoraReclamo();
            String idEstadoReclamoT = tbReclamo.getIdEstadoReclamoT();
            String fechaNegociacion = getFechaNegociacion();
            Parametro estadoReclamo = Parametro.getEstadoReclamo(idEstadoReclamoT);

            reclamoParaNegociacion.setHoraIniNegociacion(new Fecha(Calendar.getInstance().getTime(), Fecha.DATE_FORMAT_HOUR).getFecha());
            reclamoParaNegociacion.setFechaNegociacion(fechaNegociacion);
            reclamoParaNegociacion.setHoraReclamo(horaReclamo.toString());
            reclamoParaNegociacion.setFechaReclamo(new Fecha(fechaReclamo).getFecha());
            reclamoParaNegociacion.setDescEstadoReclamo(estadoReclamo.getDescripcion());
            reclamoParaNegociacion.setIdEstadoReclamo(estadoReclamo.getVal());
            reclamoParaNegociacion.setDescTipoReclamoProblema(tbTipoReclamoProblema.getDescripcion());
            reclamoParaNegociacion.setIdTipoReclamoProblema(tbTipoReclamoProblema.getIdCorrTipoReclamoProblema());
            reclamoParaNegociacion.setApMaterno(apMaterno);
            reclamoParaNegociacion.setApPaterno(apPaterno);
            reclamoParaNegociacion.setNombres(nombres);
            reclamoParaNegociacion.setRazonSocial(tbRecursoReconsideracionSolicitante.getRazonSocial());
            reclamoParaNegociacion.setFundamentoReclamo(tbReclamo.getFundamentoReclamo());
            reclamoParaNegociacion.setIdTipoDocumentoT(tbRecursoReconsideracionSolicitante.getIdTipoDocumentoT());
            reclamoParaNegociacion.setIdCliente(tbRecursoReconsideracionSolicitante.getIdCliente());
            reclamoParaNegociacion.setSolicitante(apPaterno + " " + apMaterno + " " + nombres);
            reclamoParaNegociacion.setNumInscripcion(tbRecursoReconsideracion.getNumInscripcion());
            reclamoParaNegociacion.setNumReclamo(tbReclamo.getIdCorrReclamo());            
            reclamoParaNegociacion.setNumeroNotificacionAudiencia(tbRecursoReconsideracion.getNumeroNotificacionAudiencia());
            String dirProcesal = "";
            TbReclamoSolicitante tbReclamoSolicitante = tbReclamo.getTbReclamoSolicitante();
            if (tbReclamoSolicitante.getNumeroProcesal() != null) {
                if (tbReclamoSolicitante.getManzanaProcesal() != null) {
                    dirProcesal = tbReclamoSolicitante.getViaProcesal() + " N\u00b0 " + tbReclamoSolicitante.getNumeroProcesal() + " - " + tbReclamoSolicitante.getZonaProcesal() + " MZ. " + tbReclamoSolicitante.getManzanaProcesal() + " LT. " + tbReclamoSolicitante.getLoteProcesal();
                } else {
                    dirProcesal = tbReclamoSolicitante.getViaProcesal() + " N\u00b0 " + tbReclamoSolicitante.getNumeroProcesal() + " - " + tbReclamoSolicitante.getZonaProcesal();
                }
            } else {
                if (tbReclamoSolicitante.getManzanaProcesal() != null) {
                    dirProcesal = tbReclamoSolicitante.getViaProcesal() + " - " + tbReclamoSolicitante.getZonaProcesal() + " MZ. " + tbReclamoSolicitante.getManzanaProcesal() + " LT. " + tbReclamoSolicitante.getLoteProcesal();
                }
            }
            reclamoParaNegociacion.setDireccionProcesal(dirProcesal);
            reclamoParaNegociacion.setDireccionSuministro(tbReclamo.getTbSuministro() == null ? null : tbReclamo.getTbSuministro().getDireccionPredio());
            reclamoParaNegociacion.setEntidadPrestadora(Parametro.DescEmpresaPrestadora.getDescripcion());
            String unidadesUso = tbRecursoReconsideracion.getTbReclamo().getTbSuministro() == null ? "" :  bussinessSuministro.obtenerUnidadesdeUsoParaNegociacion(s, tbRecursoReconsideracion.getTbReclamo().getTbSuministro().getNumInscripcion());
            setearDatosResolucionDeNegociacion(reclamoParaNegociacion, null, tbRecursoReconsideracion, idTipoOperacionNegociacion, unidadesUso, s);
        }
        return reclamoParaNegociacion;
    }
    
    private void setearDatosResolucionDeNegociacion(ReclamoParaNegociacion reclamoParaNegociacion, TbReclamo tbReclamo, TbRecursoReconsideracion tbRecursoReconsideracion, Integer idTipoOperacionNegociacion, String unidadesUso, Session s) {
        String visto = "", vistoAnt = "";
        String materiaControvertida = "", materiaControvertidaAnt = "";
        String analisis = "", analisisAnt = "";
        String resolucion = "", resolucionAnt = "";        
                       
        if(idTipoOperacionNegociacion == Parametro.idTipoOperacionNegociacion_REGISTRO.getInt()){            
            visto = TextoProcesoReclamo.resolucionNegociacion_VISTO(tbReclamo, tbRecursoReconsideracion, reclamoParaNegociacion);
            materiaControvertida = TextoProcesoReclamo.resolucionNegociacion_MATERIACONTROVERTIDA(tbReclamo, tbRecursoReconsideracion);
            analisis = TextoProcesoReclamo.resolucionNegociacion_ANALISIS(tbReclamo, tbRecursoReconsideracion, reclamoParaNegociacion, unidadesUso);
            resolucion = TextoProcesoReclamo.resolucionNegociacion_RESOLUCION(reclamoParaNegociacion);
            //DATOS RESOLUCION ANTERIOR
            if(tbRecursoReconsideracion != null){                
                TbNegociacion tbNegociacion = tbRecursoReconsideracion.getTbReclamo().getTbNegociacion();                
                if(tbNegociacion.getTbReclamosResoluciones() != null){
                    reclamoParaNegociacion.setFlagTieneResolucionAnterior(Boolean.TRUE);
                    TbReclamosResoluciones tbReclamosResoluciones = tbNegociacion.getTbReclamosResoluciones();
                    vistoAnt = tbReclamosResoluciones.getVisto();
                    materiaControvertidaAnt = tbReclamosResoluciones.getConsideracion();
                    analisisAnt = tbReclamosResoluciones.getAnalisis();
                    resolucionAnt = tbReclamosResoluciones.getResolucion();                        
                }else
                    reclamoParaNegociacion.setFlagTieneResolucionAnterior(Boolean.FALSE);
            }                        
        }else{
            if(idTipoOperacionNegociacion == Parametro.idTipoOperacionNegociacion_EDICION.getInt()){
                TbNegociacion tbNegociacion = (tbReclamo == null) ? tbRecursoReconsideracion.getTbNegociacion() : tbReclamo.getTbNegociacion();
                //TbNegociacionEdicionAutorizada tbNegociacionEdicionAutorizada = tbNegociacion.getTbNegociacionEdicionAutorizada(); //se guardará el correlativo de autorización sino hasta que se registre la edición
                TbNegociacionEdicionAutorizada tbNegociacionEdicionAutorizada = (TbNegociacionEdicionAutorizada) s.getNamedQuery("TbNegociacionEdicionAutorizada.findByNegociacion").setLong("idCorrNegociacion", tbNegociacion.getIdCorrNegociacion()).setMaxResults(1).uniqueResult();                
                TbReclamosResoluciones tbReclamosResoluciones = tbNegociacion.getTbReclamosResoluciones();
                //Resolucion (si se edita recibos tambén)
                if(tbNegociacionEdicionAutorizada.getFlagEdicionResolucion() || tbNegociacionEdicionAutorizada.getFlagEdicionRecibo()){
                    if(tbReclamosResoluciones!=null){
                        visto = tbReclamosResoluciones.getVisto();
                        materiaControvertida = tbReclamosResoluciones.getConsideracion();
                        analisis = tbReclamosResoluciones.getAnalisis();
                        resolucion = tbReclamosResoluciones.getResolucion();                        
                    }else{
                        visto = TextoProcesoReclamo.resolucionNegociacion_VISTO(tbReclamo, tbRecursoReconsideracion, reclamoParaNegociacion);
                        materiaControvertida = TextoProcesoReclamo.resolucionNegociacion_MATERIACONTROVERTIDA(tbReclamo, tbRecursoReconsideracion);
                        analisis = TextoProcesoReclamo.resolucionNegociacion_ANALISIS(tbReclamo, tbRecursoReconsideracion, reclamoParaNegociacion, unidadesUso);
                        resolucion = TextoProcesoReclamo.resolucionNegociacion_RESOLUCION(reclamoParaNegociacion);
                    }                    
                    if(tbNegociacionEdicionAutorizada.getFlagEdicionResolucion()) reclamoParaNegociacion.setFlagEdicionResolucion(Boolean.TRUE);
                }                
                //Acta
                if(tbNegociacionEdicionAutorizada.getFlagEdicionActa()){
                    TO_Negociacion toNegociacion = new TO_Negociacion();
                    toNegociacion.setPropuestaEps(tbNegociacion.getPropuestaEps());
                    toNegociacion.setPropuestaReclamante(tbNegociacion.getPropuestaReclamante());
                    toNegociacion.setPuntosAcuerdo(tbNegociacion.getPuntosAcuerdo());
                    toNegociacion.setPuntosDesacuerdo(tbNegociacion.getPuntosDesacuerdo());
                    toNegociacion.setObservaciones(tbNegociacion.getObservaciones());
                    toNegociacion.setFlagFundado(tbNegociacion.getFlagFundado());
                    toNegociacion.setFlagImprocedente(tbNegociacion.getFlagImprocedente());
                    toNegociacion.setFlagClienteDesacuerdo(tbNegociacion.getFlagClienteDesacuerdo());
                    toNegociacion.setFlagClienteDesacuerdoParcial(tbNegociacion.getFlagClienteDesacuerdoParcial());
                    toNegociacion.setFlagClientePresente(tbNegociacion.getFlagClientePresente());
                    toNegociacion.setFlagTieneResolucion(tbNegociacion.getFlagTieneResolucion());
                    reclamoParaNegociacion.setToNegociacion(toNegociacion);
                    reclamoParaNegociacion.setFlagEdicionActa(Boolean.TRUE);
                }                    
                //Recibos
                if(tbNegociacionEdicionAutorizada.getFlagEdicionRecibo()) reclamoParaNegociacion.setFlagEdicionRecibo(Boolean.TRUE);                
                reclamoParaNegociacion.setIdCorrNegociacion(tbNegociacion.getIdCorrNegociacion());
            }
        }
        reclamoParaNegociacion.setResolucionParaNegociacion(new ResolucionParaNegociacion(visto, materiaControvertida, analisis, resolucion));
        reclamoParaNegociacion.setResolucionParaNegociacionAnterior(new ResolucionParaNegociacion(vistoAnt, materiaControvertidaAnt, analisisAnt, resolucionAnt));
    }   

    private RecibosRefacturadosPorReclamo generarRecibosRefacturadosPorReclamo(TbReclamo tbReclamo, TbRecursoReconsideracion tbRecursoReconsideracion, TbSolicitudAplicacion tbSolicitudAplicacion) {
        RecibosRefacturadosPorReclamo recibosRefacturadosPorReclamo = null;
        TbNegociacion tbNegociacion = null;
        if (tbReclamo != null) {
            recibosRefacturadosPorReclamo = new RecibosRefacturadosPorReclamo();
            TbReclamoSolicitante tbReclamoSolicitante = tbReclamo.getTbReclamoSolicitante();
            TbTipoReclamoProblema tbTipoReclamoProblema = tbReclamo.getTbTipoReclamoProblema();
            String nombres = tbReclamoSolicitante.getNombres();
            String apMaterno = tbReclamoSolicitante.getApMaterno();
            String apPaterno = tbReclamoSolicitante.getApPaterno();

            Date fechaReclamo = tbReclamo.getFechaReclamo();
            Date horaReclamo = tbReclamo.getHoraReclamo();
            String idEstadoReclamoT = tbReclamo.getIdEstadoReclamoT();
            Parametro estadoReclamo = Parametro.getEstadoReclamo(idEstadoReclamoT);

            tbNegociacion = tbReclamoFacadeLocal.obtenerTbNegociacionParaGenerarRecibosRefacturados(tbReclamo, tbRecursoReconsideracion, tbSolicitudAplicacion);
            String[] mensajeClientePresenteYPlazoVencidoImpugnar = getMensajeClientePresente(tbNegociacion);
            recibosRefacturadosPorReclamo.setNumNegociacion(tbNegociacion.getIdCorrNegociacion());
            recibosRefacturadosPorReclamo.setHoraIniNegociacion(new Fecha(tbNegociacion.getHoraFinNegociacion(), Fecha.DATE_FORMAT_HOUR).getFecha());
            recibosRefacturadosPorReclamo.setFechaNegociacion(new Fecha(tbNegociacion.getFechaNegociacion()).getFecha());
            recibosRefacturadosPorReclamo.setHoraReclamo(horaReclamo.toString());
            recibosRefacturadosPorReclamo.setFechaReclamo(new Fecha(fechaReclamo).getFecha());
            recibosRefacturadosPorReclamo.setDescEstadoReclamo(estadoReclamo.getDescripcion());
            recibosRefacturadosPorReclamo.setIdEstadoReclamo(estadoReclamo.getVal());
            recibosRefacturadosPorReclamo.setDescTipoReclamoProblema(tbTipoReclamoProblema.getDescripcion());
            recibosRefacturadosPorReclamo.setIdTipoReclamoProblema(tbTipoReclamoProblema.getIdCorrTipoReclamoProblema());
            recibosRefacturadosPorReclamo.setApMaterno(apMaterno);
            recibosRefacturadosPorReclamo.setApPaterno(apPaterno);
            recibosRefacturadosPorReclamo.setNombres(nombres);
            recibosRefacturadosPorReclamo.setRazonSocial(tbReclamoSolicitante.getRazonSocial());
            recibosRefacturadosPorReclamo.setFundamentoReclamo(tbReclamo.getFundamentoReclamo());
            recibosRefacturadosPorReclamo.setIdTipoDocumentoT(tbReclamoSolicitante.getIdTipoDocumentoT());
            recibosRefacturadosPorReclamo.setIdCliente(tbReclamoSolicitante.getIdCliente());
            recibosRefacturadosPorReclamo.setNumInscripcion(tbReclamo.getTbSuministro().getNumInscripcion());
            recibosRefacturadosPorReclamo.setNumReclamo(tbReclamo.getIdCorrReclamo());
            recibosRefacturadosPorReclamo.setFlagClientePresente(tbNegociacion.getFlagClientePresente());
            recibosRefacturadosPorReclamo.setMensajeClientePresente(mensajeClientePresenteYPlazoVencidoImpugnar[0]);
            recibosRefacturadosPorReclamo.setFlagClienteNoPresentePlazoVencidoImpugnar((mensajeClientePresenteYPlazoVencidoImpugnar[1].equals("0")) ? null : (mensajeClientePresenteYPlazoVencidoImpugnar[1].equals("1")) ? Boolean.FALSE : Boolean.TRUE);
        }
        return recibosRefacturadosPorReclamo;
    }
    
    private RecibosRefacturadosPorReclamo generarRecibosRefacturadosPorQueja(TbQueja tbQueja, TbReclamo tbReclamo) {
        RecibosRefacturadosPorReclamo recibosRefacturadosPorReclamo = null;
        if (tbQueja != null) {
            recibosRefacturadosPorReclamo = new RecibosRefacturadosPorReclamo();
            TbQuejaSolicitante tbReclamoSolicitante = tbQueja.getTbQuejaSolicitante();
            TbTipoReclamoProblema tbTipoReclamoProblema = tbReclamo.getTbTipoReclamoProblema();
            String nombres = tbReclamoSolicitante.getNombres();
            String apMaterno = tbReclamoSolicitante.getApMaterno();
            String apPaterno = tbReclamoSolicitante.getApPaterno();

            Date fechaReclamo = tbReclamo.getFechaReclamo();
            Date horaReclamo = tbReclamo.getHoraReclamo();
            String idEstadoReclamoT = tbReclamo.getIdEstadoReclamoT();
            Parametro estadoReclamo = Parametro.getEstadoReclamo(idEstadoReclamoT);

            recibosRefacturadosPorReclamo.setNumNegociacion(tbQueja.getIdCorrQueja()); //reutiliza queja
            recibosRefacturadosPorReclamo.setFechaNegociacion(tbQueja.getFechaRegistro().toString());
            recibosRefacturadosPorReclamo.setHoraReclamo(horaReclamo.toString());
            recibosRefacturadosPorReclamo.setFechaReclamo(new Fecha(fechaReclamo).getFecha());
            recibosRefacturadosPorReclamo.setDescEstadoReclamo(estadoReclamo.getDescripcion());
            recibosRefacturadosPorReclamo.setIdEstadoReclamo(estadoReclamo.getVal());
            recibosRefacturadosPorReclamo.setDescTipoReclamoProblema(tbTipoReclamoProblema.getDescripcion());
            recibosRefacturadosPorReclamo.setIdTipoReclamoProblema(tbTipoReclamoProblema.getIdCorrTipoReclamoProblema());
            recibosRefacturadosPorReclamo.setApMaterno(apMaterno);
            recibosRefacturadosPorReclamo.setApPaterno(apPaterno);
            recibosRefacturadosPorReclamo.setNombres(nombres);
            recibosRefacturadosPorReclamo.setRazonSocial(tbReclamoSolicitante.getRazonSocial());
            recibosRefacturadosPorReclamo.setFundamentoReclamo(tbReclamo.getFundamentoReclamo());
            recibosRefacturadosPorReclamo.setIdTipoDocumentoT(tbReclamoSolicitante.getIdTipoDocumentoT());
            recibosRefacturadosPorReclamo.setIdCliente(tbReclamoSolicitante.getIdSolicitante());
            recibosRefacturadosPorReclamo.setNumInscripcion(tbReclamo.getTbSuministro().getNumInscripcion());
            recibosRefacturadosPorReclamo.setNumReclamo(tbReclamo.getIdCorrReclamo());
        }  
        return recibosRefacturadosPorReclamo;
    }

    private String[] getMensajeClientePresente(TbNegociacion tbNegociacion) {
        String mensajeClientePresente[] = {"", "0"};
        if (!tbNegociacion.getFlagClientePresente()) {
            //verificamos que pasen 15 días para rebajar, usamos la fecha de notificacion de la resolución.
            Calendar fechaActual = Calendar.getInstance();
            //Calendar fechaNegociacion = new GregorianCalendar();
            //fechaNegociacion.setTime(tbNegociacion.getFechaNegociacion());
            //int tiempoTranscurridoDesdeNegociacion = Fecha.numeroDeDiasHabilesEntreFechas(fechaNegociacion, fechaActual);
            Calendar fechaNotificacionActaResolucion = new GregorianCalendar();            
            Date fechaNotificacionAux = (tbNegociacion.getTbReclamosResoluciones().getFechaNotificacion()== null) ? tbNegociacion.getFechaNegociacion(): tbNegociacion.getTbReclamosResoluciones().getFechaNotificacion();
            fechaNotificacionActaResolucion.setTime(fechaNotificacionAux);
            int tiempoTranscurridoDesdeNegociacion = Fecha.numeroDeDiasHabilesEntreFechas(fechaNotificacionActaResolucion, fechaActual);
            if (tiempoTranscurridoDesdeNegociacion <= Parametro.NumDiasMinimoRebajaReclamoFundadoClienteAusente.getInt()) {
                mensajeClientePresente[0] = "NEGOCIACIÓN N° " + tbNegociacion.getIdCorrNegociacion() + " DEL " + Fecha.cambiarFormatoInmediato(tbNegociacion.getFechaNegociacion(), Fecha.DATE_FORMAT_DEFAULT) + ". RECLAMO FUNDADO CON CLIENTE AUSENTE. " + Parametro.NumDiasMinimoRebajaReclamoFundadoClienteAusente.getInt() + " DÍAS HÁBILES PARA EJECUTAR. TRANSCURRIDOS " + tiempoTranscurridoDesdeNegociacion + "  DÍA(S).";
                mensajeClientePresente[1] = "1";
                //recibosRefacturadosPorReclamo.setFlagClienteNoPresentePlazoVencidoImpugnar(Boolean.FALSE);
            } else {
                mensajeClientePresente[0] = "NEGOCIACIÓN N° " + tbNegociacion.getIdCorrNegociacion() + " DEL " + Fecha.cambiarFormatoInmediato(tbNegociacion.getFechaNegociacion(), Fecha.DATE_FORMAT_DEFAULT) + ". RECLAMO FUNDADO CON CLIENTE AUSENTE. TRANSCURRIDOS " + tiempoTranscurridoDesdeNegociacion + "  DÍA(S).";
                mensajeClientePresente[1] = "2";
                //recibosRefacturadosPorReclamo.setFlagClienteNoPresentePlazoVencidoImpugnar(Boolean.TRUE);
            }
        }
        if (tbNegociacion.getFlagClienteDesacuerdo()) {
            //verificamos que pasen 15 días para rebajar, usamos la fecha de notificacion de la resolución.
            Calendar fechaActual = Calendar.getInstance();
            /*Calendar fechaNegociacion = new GregorianCalendar();
            fechaNegociacion.setTime(tbNegociacion.getFechaNegociacion());
            int tiempoTranscurridoDesdeNegociacion = Fecha.numeroDeDiasHabilesEntreFechas(fechaNegociacion, fechaActual);*/
            Calendar fechaNotificacionActaResolucion = new GregorianCalendar();            
            Date fechaNotificacionAux = (tbNegociacion.getTbReclamosResoluciones().getFechaNotificacion()== null) ? tbNegociacion.getFechaNegociacion(): tbNegociacion.getTbReclamosResoluciones().getFechaNotificacion();
            fechaNotificacionActaResolucion.setTime(fechaNotificacionAux);
            int tiempoTranscurridoDesdeNegociacion = Fecha.numeroDeDiasHabilesEntreFechas(fechaNotificacionActaResolucion, fechaActual);
            if (tiempoTranscurridoDesdeNegociacion <= Parametro.NumDiasMinimoRebajaReclamoFundadoClienteDesacuerdo.getInt()) {
                mensajeClientePresente[0] = "NEGOCIACIÓN N° " + tbNegociacion.getIdCorrNegociacion() + " DEL " + Fecha.cambiarFormatoInmediato(tbNegociacion.getFechaNegociacion(), Fecha.DATE_FORMAT_DEFAULT) + ". RECLAMO FUNDADO CON CLIENTE EN DESACUERDO. " + Parametro.NumDiasMinimoRebajaReclamoFundadoClienteAusente.getInt() + " DÍAS HÁBILES PARA EJECUTAR. TRANSCURRIDOS " + tiempoTranscurridoDesdeNegociacion + "  DÍA(S).";
                mensajeClientePresente[1] = "1";
                //recibosRefacturadosPorReclamo.setFlagClienteNoPresentePlazoVencidoImpugnar(Boolean.FALSE);
            } else {
                mensajeClientePresente[0] = "NEGOCIACIÓN N° " + tbNegociacion.getIdCorrNegociacion() + " DEL " + Fecha.cambiarFormatoInmediato(tbNegociacion.getFechaNegociacion(), Fecha.DATE_FORMAT_DEFAULT) + ". RECLAMO FUNDADO CON CLIENTE EN DESACUERDO. TRANSCURRIDOS " + tiempoTranscurridoDesdeNegociacion + "  DÍA(S).";
                mensajeClientePresente[1] = "2";
                //recibosRefacturadosPorReclamo.setFlagClienteNoPresentePlazoVencidoImpugnar(Boolean.TRUE);
            }
        }
        return mensajeClientePresente;
    }
    /*
    private TbNegociacion obtenerTbNegociacionParaGenerarRecibosRefacturados(TbReclamo tbReclamo, TbRecursoReconsideracion tbRecursoReconsideracion, TbSolicitudAplicacion tbSolicitudAplicacion) {
        TbNegociacion tbNegociacion = tbReclamo.getTbNegociacion();
        if (tbSolicitudAplicacion != null) {
            TbRecursoReconsideracion tbRecursoReconsideracionAux = tbReclamo.getTbRecursoReconsideracion();
            if (tbRecursoReconsideracionAux != null) {
                TbNegociacion tbNegociacionAux = tbRecursoReconsideracionAux.getTbNegociacion();
                if (tbNegociacionAux != null) {
                    tbNegociacion = tbNegociacionAux;
                }
            }
        } else if (tbRecursoReconsideracion != null) {
            tbNegociacion = tbRecursoReconsideracion.getTbNegociacion();
        }
        return tbNegociacion;
    }
    */
    private List<TO_ReciboFacturacion> buscarRecibosParaRefacturarPorReclamo(TbReclamo tbReclamo, Session s) {
        List<TO_ReciboFacturacion> lista = new ArrayList<TO_ReciboFacturacion>(1);
        if (tbReclamo != null) {
            Collection<TbReclamoMesesRefacturar> tbReclamoMesesRefacturarCollection = tbReclamo.getTbNegociacion().getTbReclamoMesesRefacturarCollection();
            forRDR:
            for (TbReclamoMesesRefacturar tbReclamoMesesRefacturar : tbReclamoMesesRefacturarCollection) {
                TO_ReciboFacturacion torf = new TO_ReciboFacturacion();
                Parametro estadoPagoRF = null;
                if (tbReclamoMesesRefacturar.getIdTipoDocumentoPago() == Parametro.IdTipoDocumentoPago_RF.getInt()) {
                    TbReciboFacturacion tbReciboFacturacion = (TbReciboFacturacion) s.getNamedQuery("TbReciboFacturacion.findByIdCorrRecfac").setLong("idCorrRecfac", tbReclamoMesesRefacturar.getNumeroDocumento()).uniqueResult();
                    estadoPagoRF = Parametro.getEstadoPagoRF(tbReciboFacturacion.getIdEstadoReciboT());
                    torf.setIdCorrRecFac(tbReciboFacturacion.getIdCorrRecfac());
                    torf.setTipoDocumentoPago(Parametro.IdTipoDocumentoPago_RF.getInt());
                    torf.setCodigoRecibo(Funciones.generarCodigoRecibo(tbReciboFacturacion.getReccolSerie(), tbReciboFacturacion.getReccolCodigo(), tbReciboFacturacion.getReccolVerificacion()));
                    torf.setVolumenFacturado(tbReciboFacturacion.getVolumenAgua() > 0 ? tbReciboFacturacion.getVolumenAgua() : tbReciboFacturacion.getVolumenDesague());
                    torf.setMontoPendiente(tbReciboFacturacion.getTotalPendiente());
                    torf.setIdEstadoOriginalReciboT(tbReciboFacturacion.getFechaCancelado() != null ? Parametro.IdEstadoPagoRF_CANCELADO.getVal() : Parametro.IdEstadoPagoRF_PENDIENTE.getVal());
                    torf.setDescEstadoOriginalReciboT(tbReciboFacturacion.getFechaCancelado() != null ? Parametro.IdEstadoPagoRF_CANCELADO.getDescripcion() : Parametro.IdEstadoPagoRF_PENDIENTE.getDescripcion());
                }
                if (tbReclamoMesesRefacturar.getIdTipoDocumentoPago() == Parametro.IdTipoDocumentoPago_RC.getInt()) {
                    TbReciboColateral tbReciboColateral = (TbReciboColateral) s.getNamedQuery("TbReciboColateral.findByIdCorrReccol").setLong("idCorrReccol", tbReclamoMesesRefacturar.getNumeroDocumento()).uniqueResult();
                    Long estadoReciboColateral = tbReciboColateral.getIdEstadoReciboT();
                    estadoPagoRF = Parametro.getEstadoPagoRF(estadoReciboColateral.shortValue());
                    torf.setIdCorrRecFac(tbReciboColateral.getIdCorrReccol());
                    torf.setTipoDocumentoPago(Parametro.IdTipoDocumentoPago_RC.getInt());
                    torf.setCodigoRecibo(Funciones.generarCodigoRecibo(tbReciboColateral.getReccolSerie(), tbReciboColateral.getReccolCodigo(), tbReciboColateral.getReccolVerificacion()));
                    torf.setMontoPendiente(tbReciboColateral.getTotalPendiente());
                    torf.setIdEstadoOriginalReciboT(tbReciboColateral.getFechaCancelado() != null ? Parametro.IdEstadoPagoRF_CANCELADO.getVal() : Parametro.IdEstadoPagoRF_PENDIENTE.getVal());
                    torf.setDescEstadoOriginalReciboT(tbReciboColateral.getFechaCancelado() != null ? Parametro.IdEstadoPagoRF_CANCELADO.getDescripcion() : Parametro.IdEstadoPagoRF_PENDIENTE.getDescripcion());
                }
                if (tbReclamoMesesRefacturar.getIdTipoDocumentoPago() == Parametro.IdTipoDocumentoPago_NOTA.getInt()) {
                    TbNota tbNota = (TbNota) s.getNamedQuery("TbNota.findByIdCorrTbNota").setLong("idCorrTbNota", tbReclamoMesesRefacturar.getNumeroDocumento()).uniqueResult();
                    estadoPagoRF = Parametro.getEstadoPagoRF(tbNota.getIdEstadoNotaT());
                    torf.setIdCorrRecFac(tbNota.getIdCorrTbNota());
                    torf.setTipoDocumentoPago(Parametro.IdTipoDocumentoPago_NOTA.getInt());
                    torf.setCodigoRecibo(Funciones.generarCodigoRecibo(tbNota.getNotaSerie(), tbNota.getNotaCodigo(), tbNota.getNotaVerificacion()));
                    torf.setMontoPendiente(tbNota.getTotalNota());
                    torf.setIdEstadoOriginalReciboT(tbNota.getFechaCancelado() != null ? Parametro.IdEstadoPagoRF_CANCELADO.getVal() : Parametro.IdEstadoPagoRF_PENDIENTE.getVal());
                    torf.setDescEstadoOriginalReciboT(tbNota.getFechaCancelado() != null ? Parametro.IdEstadoPagoRF_CANCELADO.getDescripcion() : Parametro.IdEstadoPagoRF_PENDIENTE.getDescripcion());
                }
                torf.setMontoTotal(tbReclamoMesesRefacturar.getMonto());
                torf.setVolumenRefacturado(tbReclamoMesesRefacturar.getVolumen());
                torf.setMesFacturacion(tbReclamoMesesRefacturar.getMesReclamo());
                torf.setDescEstadoReciboT(estadoPagoRF.getDescripcion());
                torf.setIdEstadoReciboT(estadoPagoRF.getVal());
                torf.setAnioFacturacion(tbReclamoMesesRefacturar.getAnioReclamo());
                lista.add(torf);
            }
        }
        return lista;
    }

    private String getFechaNegociacion() {
        return new Fecha().getFecha();
    }

    private List<TO_ReciboFacturacion> buscarRecibosParaRefacturarPorSolicitudAplicacion(TbSolicitudAplicacion tbSolicitudAplicacion, Session s) {
        List<TO_ReciboFacturacion> lista = new ArrayList<TO_ReciboFacturacion>();
        Collection<TbSolicitudAplicacionMesesRefacturar> tbSolicitudAplicacionMesesRefacturarCollection = tbSolicitudAplicacion.getTbSolicitudAplicacionMesesRefacturarCollection();

        for (TbSolicitudAplicacionMesesRefacturar tbSolicitudAplicacionMesesRefacturar : tbSolicitudAplicacionMesesRefacturarCollection) {
            TO_ReciboFacturacion torf = new TO_ReciboFacturacion();
            Parametro estadoPagoRF = null;
            if (tbSolicitudAplicacionMesesRefacturar.getIdTipoDocumentoPago() == Parametro.IdTipoDocumentoPago_RF.getInt()) {
                TbReciboFacturacion tbReciboFacturacion = (TbReciboFacturacion) s.getNamedQuery("TbReciboFacturacion.findByIdCorrRecfac").setLong("idCorrRecfac", tbSolicitudAplicacionMesesRefacturar.getNumeroDocumento()).uniqueResult();
                estadoPagoRF = Parametro.getEstadoPagoRF(tbReciboFacturacion.getIdEstadoReciboT());
                torf.setIdCorrRecFac(tbReciboFacturacion.getIdCorrRecfac());
                torf.setTipoDocumentoPago(Parametro.IdTipoDocumentoPago_RF.getInt());
                torf.setCodigoRecibo(Funciones.generarCodigoRecibo(tbReciboFacturacion.getReccolSerie(), tbReciboFacturacion.getReccolCodigo(), tbReciboFacturacion.getReccolVerificacion()));
                torf.setVolumenFacturado(tbReciboFacturacion.getVolumenAgua() > 0 ? tbReciboFacturacion.getVolumenAgua() : tbReciboFacturacion.getVolumenDesague());
                torf.setMontoPendiente(tbReciboFacturacion.getTotalPendiente());
                torf.setIdEstadoOriginalReciboT(tbReciboFacturacion.getFechaCancelado() != null ? Parametro.IdEstadoPagoRF_CANCELADO.getVal() : Parametro.IdEstadoPagoRF_PENDIENTE.getVal());
                torf.setDescEstadoOriginalReciboT(tbReciboFacturacion.getFechaCancelado() != null ? Parametro.IdEstadoPagoRF_CANCELADO.getDescripcion() : Parametro.IdEstadoPagoRF_PENDIENTE.getDescripcion());
            }
            if (tbSolicitudAplicacionMesesRefacturar.getIdTipoDocumentoPago() == Parametro.IdTipoDocumentoPago_RC.getInt()) {
                TbReciboColateral tbReciboColateral = (TbReciboColateral) s.getNamedQuery("TbReciboColateral.findByIdCorrReccol").setLong("idCorrReccol", tbSolicitudAplicacionMesesRefacturar.getNumeroDocumento()).uniqueResult();
                Long estadoReciboColateral = tbReciboColateral.getIdEstadoReciboT();
                estadoPagoRF = Parametro.getEstadoPagoRF(estadoReciboColateral.shortValue());
                torf.setIdCorrRecFac(tbReciboColateral.getIdCorrReccol());
                torf.setTipoDocumentoPago(Parametro.IdTipoDocumentoPago_RC.getInt());
                torf.setCodigoRecibo(Funciones.generarCodigoRecibo(tbReciboColateral.getReccolSerie(), tbReciboColateral.getReccolCodigo(), tbReciboColateral.getReccolVerificacion()));
                torf.setMontoPendiente(tbReciboColateral.getTotalPendiente());
                torf.setIdEstadoOriginalReciboT(tbReciboColateral.getFechaCancelado() != null ? Parametro.IdEstadoPagoRF_CANCELADO.getVal() : Parametro.IdEstadoPagoRF_PENDIENTE.getVal());
                torf.setDescEstadoOriginalReciboT(tbReciboColateral.getFechaCancelado() != null ? Parametro.IdEstadoPagoRF_CANCELADO.getDescripcion() : Parametro.IdEstadoPagoRF_PENDIENTE.getDescripcion());
            }
            if (tbSolicitudAplicacionMesesRefacturar.getIdTipoDocumentoPago() == Parametro.IdTipoDocumentoPago_NOTA.getInt()) {
                TbNota tbNota = (TbNota) s.getNamedQuery("TbNota.findByIdCorrTbNota").setLong("idCorrTbNota", tbSolicitudAplicacionMesesRefacturar.getNumeroDocumento()).uniqueResult();
                estadoPagoRF = Parametro.getEstadoPagoRF(tbNota.getIdEstadoNotaT());
                torf.setIdCorrRecFac(tbNota.getIdCorrTbNota());
                torf.setTipoDocumentoPago(Parametro.IdTipoDocumentoPago_NOTA.getInt());
                torf.setCodigoRecibo(Funciones.generarCodigoRecibo(tbNota.getNotaSerie(), tbNota.getNotaCodigo(), tbNota.getNotaVerificacion()));
                torf.setMontoPendiente(tbNota.getTotalNota());
                torf.setIdEstadoOriginalReciboT(tbNota.getFechaCancelado() != null ? Parametro.IdEstadoPagoRF_CANCELADO.getVal() : Parametro.IdEstadoPagoRF_PENDIENTE.getVal());
                torf.setDescEstadoOriginalReciboT(tbNota.getFechaCancelado() != null ? Parametro.IdEstadoPagoRF_CANCELADO.getDescripcion() : Parametro.IdEstadoPagoRF_PENDIENTE.getDescripcion());
            }

            torf.setMontoTotal(tbSolicitudAplicacionMesesRefacturar.getMonto());
            torf.setVolumenRefacturado(tbSolicitudAplicacionMesesRefacturar.getVolumen());
            torf.setMesFacturacion(tbSolicitudAplicacionMesesRefacturar.getMesReclamo());
            torf.setDescEstadoReciboT(estadoPagoRF.getDescripcion());
            torf.setIdEstadoReciboT(estadoPagoRF.getVal());
            torf.setAnioFacturacion(tbSolicitudAplicacionMesesRefacturar.getAnioReclamo());
            lista.add(torf);

        }
        return lista;
    }

    private List<TO_ReciboFacturacion> buscarRecibosParaRefacturarPorQueja(TbQueja tbQueja, Session s) {
        List<TO_ReciboFacturacion> lista = new ArrayList<TO_ReciboFacturacion>();
        Collection<TbQuejaResolucionSunassMesesRefacturar> tbQuejaResolucionSunassMesesRefacturar = tbQueja.getTbQuejaResolucionSunassMesesRefacturarCollection();

        for (TbQuejaResolucionSunassMesesRefacturar tbQuejaMesesRefacturar : tbQuejaResolucionSunassMesesRefacturar) {
            TO_ReciboFacturacion torf = new TO_ReciboFacturacion();
            Parametro estadoPagoRF = null;
            if (tbQuejaMesesRefacturar.getIdTipoDocumentoPago() == Parametro.IdTipoDocumentoPago_RF.getInt()) {
                TbReciboFacturacion tbReciboFacturacion = (TbReciboFacturacion) s.getNamedQuery("TbReciboFacturacion.findByIdCorrRecfac").setLong("idCorrRecfac", tbQuejaMesesRefacturar.getNumeroDocumento()).uniqueResult();
                estadoPagoRF = Parametro.getEstadoPagoRF(tbReciboFacturacion.getIdEstadoReciboT());
                torf.setIdCorrRecFac(tbReciboFacturacion.getIdCorrRecfac());
                torf.setTipoDocumentoPago(Parametro.IdTipoDocumentoPago_RF.getInt());
                torf.setCodigoRecibo(Funciones.generarCodigoRecibo(tbReciboFacturacion.getReccolSerie(), tbReciboFacturacion.getReccolCodigo(), tbReciboFacturacion.getReccolVerificacion()));
                torf.setVolumenFacturado(tbReciboFacturacion.getVolumenAgua() > 0 ? tbReciboFacturacion.getVolumenAgua() : tbReciboFacturacion.getVolumenDesague());
                torf.setMontoPendiente(tbReciboFacturacion.getTotalPendiente());
                torf.setIdEstadoOriginalReciboT(tbReciboFacturacion.getFechaCancelado() != null ? Parametro.IdEstadoPagoRF_CANCELADO.getVal() : Parametro.IdEstadoPagoRF_PENDIENTE.getVal());
                torf.setDescEstadoOriginalReciboT(tbReciboFacturacion.getFechaCancelado() != null ? Parametro.IdEstadoPagoRF_CANCELADO.getDescripcion() : Parametro.IdEstadoPagoRF_PENDIENTE.getDescripcion());
            }
            if (tbQuejaMesesRefacturar.getIdTipoDocumentoPago() == Parametro.IdTipoDocumentoPago_RC.getInt()) {
                TbReciboColateral tbReciboColateral = (TbReciboColateral) s.getNamedQuery("TbReciboColateral.findByIdCorrReccol").setLong("idCorrReccol", tbQuejaMesesRefacturar.getNumeroDocumento()).uniqueResult();
                Long estadoReciboColateral = tbReciboColateral.getIdEstadoReciboT();
                estadoPagoRF = Parametro.getEstadoPagoRF(estadoReciboColateral.shortValue());
                torf.setIdCorrRecFac(tbReciboColateral.getIdCorrReccol());
                torf.setTipoDocumentoPago(Parametro.IdTipoDocumentoPago_RC.getInt());
                torf.setCodigoRecibo(Funciones.generarCodigoRecibo(tbReciboColateral.getReccolSerie(), tbReciboColateral.getReccolCodigo(), tbReciboColateral.getReccolVerificacion()));
                torf.setMontoPendiente(tbReciboColateral.getTotalPendiente());
                torf.setIdEstadoOriginalReciboT(tbReciboColateral.getFechaCancelado() != null ? Parametro.IdEstadoPagoRF_CANCELADO.getVal() : Parametro.IdEstadoPagoRF_PENDIENTE.getVal());
                torf.setDescEstadoOriginalReciboT(tbReciboColateral.getFechaCancelado() != null ? Parametro.IdEstadoPagoRF_CANCELADO.getDescripcion() : Parametro.IdEstadoPagoRF_PENDIENTE.getDescripcion());
            }
            if (tbQuejaMesesRefacturar.getIdTipoDocumentoPago() == Parametro.IdTipoDocumentoPago_NOTA.getInt()) {
                TbNota tbNota = (TbNota) s.getNamedQuery("TbNota.findByIdCorrTbNota").setLong("idCorrTbNota", tbQuejaMesesRefacturar.getNumeroDocumento()).uniqueResult();
                estadoPagoRF = Parametro.getEstadoPagoRF(tbNota.getIdEstadoNotaT());
                torf.setIdCorrRecFac(tbNota.getIdCorrTbNota());
                torf.setTipoDocumentoPago(Parametro.IdTipoDocumentoPago_NOTA.getInt());
                torf.setCodigoRecibo(Funciones.generarCodigoRecibo(tbNota.getNotaSerie(), tbNota.getNotaCodigo(), tbNota.getNotaVerificacion()));
                torf.setMontoPendiente(tbNota.getTotalNota());
                torf.setIdEstadoOriginalReciboT(tbNota.getFechaCancelado() != null ? Parametro.IdEstadoPagoRF_CANCELADO.getVal() : Parametro.IdEstadoPagoRF_PENDIENTE.getVal());
                torf.setDescEstadoOriginalReciboT(tbNota.getFechaCancelado() != null ? Parametro.IdEstadoPagoRF_CANCELADO.getDescripcion() : Parametro.IdEstadoPagoRF_PENDIENTE.getDescripcion());
            }

            torf.setMontoTotal(tbQuejaMesesRefacturar.getMonto());
            torf.setVolumenRefacturado(tbQuejaMesesRefacturar.getVolumen());
            torf.setMesFacturacion(tbQuejaMesesRefacturar.getMes());
            torf.setDescEstadoReciboT(estadoPagoRF.getDescripcion());
            torf.setIdEstadoReciboT(estadoPagoRF.getVal());
            torf.setAnioFacturacion(tbQuejaMesesRefacturar.getAnio());
            lista.add(torf);

        }
        return lista;
    }
    
    private List<TO_ReciboFacturacion> buscarRecibosParaRefacturarPorRecursoReconsideracion(TbRecursoReconsideracion tbRecursoReconsideracion, Session s) {
        List<TO_ReciboFacturacion> lista = new ArrayList<TO_ReciboFacturacion>();
        TbNegociacion tbNegociacion = null;
        tbNegociacion = (TbNegociacion) s.getNamedQuery("TbNegociacion.findByIdRecursoReconsideracion").setLong("idCorrRecursoReconsideracion", tbRecursoReconsideracion.getIdCorrRecursoReconsideracion()).uniqueResult();
        Collection<TbRecursoReconsideracionMesesRefacturar> tbRecursoReconsideracionMesesRefacturarCollection = tbNegociacion.getTbRecursoReconsideracionMesesRefacturarCollection();

        for (TbRecursoReconsideracionMesesRefacturar tbRecursoReconsideracionMesesRefacturar : tbRecursoReconsideracionMesesRefacturarCollection) {
            TO_ReciboFacturacion torf = new TO_ReciboFacturacion();
            Parametro estadoPagoRF = null;
            if (tbRecursoReconsideracionMesesRefacturar.getIdTipoDocumentoPago() == Parametro.IdTipoDocumentoPago_RF.getInt()) {
                TbReciboFacturacion tbReciboFacturacion = (TbReciboFacturacion) s.getNamedQuery("TbReciboFacturacion.findByIdCorrRecfac").setLong("idCorrRecfac", tbRecursoReconsideracionMesesRefacturar.getNumeroDocumento()).uniqueResult();
                estadoPagoRF = Parametro.getEstadoPagoRF(tbReciboFacturacion.getIdEstadoReciboT());
                torf.setIdCorrRecFac(tbReciboFacturacion.getIdCorrRecfac());
                torf.setTipoDocumentoPago(Parametro.IdTipoDocumentoPago_RF.getInt());
                torf.setCodigoRecibo(Funciones.generarCodigoRecibo(tbReciboFacturacion.getReccolSerie(), tbReciboFacturacion.getReccolCodigo(), tbReciboFacturacion.getReccolVerificacion()));
                torf.setVolumenFacturado(tbReciboFacturacion.getVolumenAgua() > 0 ? tbReciboFacturacion.getVolumenAgua() : tbReciboFacturacion.getVolumenDesague());
                torf.setMontoPendiente(tbReciboFacturacion.getTotalPendiente());
                torf.setIdEstadoOriginalReciboT(tbReciboFacturacion.getFechaCancelado() != null ? Parametro.IdEstadoPagoRF_CANCELADO.getVal() : Parametro.IdEstadoPagoRF_PENDIENTE.getVal());
                torf.setDescEstadoOriginalReciboT(tbReciboFacturacion.getFechaCancelado() != null ? Parametro.IdEstadoPagoRF_CANCELADO.getDescripcion() : Parametro.IdEstadoPagoRF_PENDIENTE.getDescripcion());
            }
            if (tbRecursoReconsideracionMesesRefacturar.getIdTipoDocumentoPago() == Parametro.IdTipoDocumentoPago_RC.getInt()) {
                TbReciboColateral tbReciboColateral = (TbReciboColateral) s.getNamedQuery("TbReciboColateral.findByIdCorrReccol").setLong("idCorrReccol", tbRecursoReconsideracionMesesRefacturar.getNumeroDocumento()).uniqueResult();
                Long estadoReciboColateral = tbReciboColateral.getIdEstadoReciboT();
                estadoPagoRF = Parametro.getEstadoPagoRF(estadoReciboColateral.shortValue());
                torf.setIdCorrRecFac(tbReciboColateral.getIdCorrReccol());
                torf.setTipoDocumentoPago(Parametro.IdTipoDocumentoPago_RC.getInt());
                torf.setCodigoRecibo(Funciones.generarCodigoRecibo(tbReciboColateral.getReccolSerie(), tbReciboColateral.getReccolCodigo(), tbReciboColateral.getReccolVerificacion()));
                torf.setMontoPendiente(tbReciboColateral.getTotalPendiente());
                torf.setIdEstadoOriginalReciboT(tbReciboColateral.getFechaCancelado() != null ? Parametro.IdEstadoPagoRF_CANCELADO.getVal() : Parametro.IdEstadoPagoRF_PENDIENTE.getVal());
                torf.setDescEstadoOriginalReciboT(tbReciboColateral.getFechaCancelado() != null ? Parametro.IdEstadoPagoRF_CANCELADO.getDescripcion() : Parametro.IdEstadoPagoRF_PENDIENTE.getDescripcion());
            }
            if (tbRecursoReconsideracionMesesRefacturar.getIdTipoDocumentoPago() == Parametro.IdTipoDocumentoPago_NOTA.getInt()) {
                TbNota tbNota = (TbNota) s.getNamedQuery("TbNota.findByIdCorrTbNota").setLong("idCorrTbNota", tbRecursoReconsideracionMesesRefacturar.getNumeroDocumento()).uniqueResult();
                estadoPagoRF = Parametro.getEstadoPagoRF(tbNota.getIdEstadoNotaT());
                torf.setIdCorrRecFac(tbNota.getIdCorrTbNota());
                torf.setTipoDocumentoPago(Parametro.IdTipoDocumentoPago_NOTA.getInt());
                torf.setCodigoRecibo(Funciones.generarCodigoRecibo(tbNota.getNotaSerie(), tbNota.getNotaCodigo(), tbNota.getNotaVerificacion()));
                torf.setMontoPendiente(tbNota.getTotalNota());
                torf.setIdEstadoOriginalReciboT(tbNota.getFechaCancelado() != null ? Parametro.IdEstadoPagoRF_CANCELADO.getVal() : Parametro.IdEstadoPagoRF_PENDIENTE.getVal());
                torf.setDescEstadoOriginalReciboT(tbNota.getFechaCancelado() != null ? Parametro.IdEstadoPagoRF_CANCELADO.getDescripcion() : Parametro.IdEstadoPagoRF_PENDIENTE.getDescripcion());
            }

            torf.setMontoTotal(tbRecursoReconsideracionMesesRefacturar.getMonto());
            torf.setVolumenRefacturado(tbRecursoReconsideracionMesesRefacturar.getVolumen());
            torf.setMesFacturacion(tbRecursoReconsideracionMesesRefacturar.getMesReclamo());
            torf.setDescEstadoReciboT(estadoPagoRF.getDescripcion());
            torf.setIdEstadoReciboT(estadoPagoRF.getVal());
            torf.setAnioFacturacion(tbRecursoReconsideracionMesesRefacturar.getAnioReclamo());
            lista.add(torf);

        }
        return lista;
    }
    /*REEMPLAZANO POR MÉTODO verificarAreaReclamoReconsideracionApelacion()
     private void verificarAreaReclamo(Session s, String idArea, TbReclamo tbReclamo) {
        
     TbSeguimientoReclamos tbSeguimientoReclamosUltimo = reclamoDaoLocal.buscarUltimoSeguimientoReclamo(s, tbReclamo.getIdCorrReclamo());
     String idAreaActualReclamo = tbSeguimientoReclamosUltimo.getIdAreaSiguienteT();
     if (!idArea.equals(idAreaActualReclamo))
     if (tbReclamo.getFlagReclamoFinalizado() == Boolean.TRUE && Parametro.IdArea_CLIENTE.getVal().equals(idAreaActualReclamo))
     throw new ExceptionReclamos("El reclamo num. " + tbReclamo.getIdCorrReclamo() + " ya finalizó su proceso.");
     else
     if (tbReclamo.getFlagReclamoFinalizado() == Boolean.TRUE) throw new ExceptionReclamos("El reclamo num. " + tbReclamo.getIdCorrReclamo() + " ya finalizó su proceso. Sólo falta derivar a usuario.");
     else throw new ExceptionReclamos("El reclamo num. " + tbReclamo.getIdCorrReclamo() + " se encuentra en " + Parametro.getArea(String.valueOf(idAreaActualReclamo)).getDescripcion() + ". Debe Derivar a Facturación.");            
     }*/
    /*
    private void verificarAreaReclamoReconsideracionApelacion(Session s, String idArea, Object recRecApe) {

        String idAreaActual = "";
        String descTipoTabla = "";
        Long idCorrTipoTabla = null;
        TbReclamo tbReclamo = null;

        if (recRecApe instanceof TbReclamo) {
            tbReclamo = (TbReclamo) recRecApe;
            TbSeguimientoReclamos tbSeguimientoReclamosUltimo = tbReclamoFacadeLocal.buscarUltimoSeguimientoReclamo(s, tbReclamo.getIdCorrReclamo());
            idAreaActual = tbSeguimientoReclamosUltimo.getIdAreaSiguienteT();
            descTipoTabla = "RECLAMO";
            idCorrTipoTabla = tbReclamo.getIdCorrReclamo();
        }
        if (recRecApe instanceof TbRecursoReconsideracion) {
            TbRecursoReconsideracion tbRecursoReconsideracion = (TbRecursoReconsideracion) recRecApe;
            tbReclamo = tbRecursoReconsideracion.getTbReclamo();
            TbSeguimientoRecursoReconsideracion tbSeguimientoRecursoReconsideracionUltimo = tbReclamoFacadeLocal.buscarUltimoSeguimientoRecursoReconsideracion(s, tbRecursoReconsideracion.getIdCorrRecursoReconsideracion());
            idAreaActual = tbSeguimientoRecursoReconsideracionUltimo.getIdAreaSiguienteT();
            descTipoTabla = "RECONDERACIÓN";
            idCorrTipoTabla = tbRecursoReconsideracion.getIdCorrRecursoReconsideracion();
        }
        if (recRecApe instanceof TbRecursoApelacion) {
            TbRecursoApelacion tbRecursoApelacion = (TbRecursoApelacion) recRecApe;
            tbReclamo = tbRecursoApelacion.getTbReclamo();
            TbSeguimientoRecursoApelacion tbSeguimientoRecursoApelacionUltimo = tbReclamoFacadeLocal.buscarUltimoSeguimientoRecursoApelacion(s, tbRecursoApelacion.getIdCorrRecursoApelacion());
            idAreaActual = tbSeguimientoRecursoApelacionUltimo.getIdAreaSiguienteT();
            descTipoTabla = "APELACIÓN";
            idCorrTipoTabla = tbRecursoApelacion.getIdCorrRecursoApelacion();
        }

        if (Boolean.TRUE == tbReclamo.getFlagReclamoFinalizado()) {
            throw new ExceptionReclamos(tbReclamo.getObservacionFin());
        }

        if (!idArea.equals(idAreaActual)) {
            throw new ExceptionReclamos(descTipoTabla + " N° " + idCorrTipoTabla + " se encuentra en " + Parametro.getArea(String.valueOf(idAreaActual)).getDescripcion() + ". Debe Derivarse a Facturación.");
        }
    }
    */
    public void derivarReclamoNegociacion(Session s, TbNegociacion tbNegociacion, Parametro areaDerivar, Parametro fundadoInfundado, ObjetoNegociacion orn, String mensajeDerivacion, Parametro tipoOperacionNegociacion, Date fecha) throws Exception {
        
        if (tbNegociacion.getTbReclamo() != null) {
            TbSeguimientoReclamos tbSeguimientoReclamosUltimo;
            TbReclamo tbReclamoAux = tbNegociacion.getTbReclamo();
            tbSeguimientoReclamosUltimo = tbReclamoFacadeLocal.buscarUltimoSeguimientoReclamo(s, tbReclamoAux.getIdCorrReclamo());
            if (tbSeguimientoReclamosUltimo == null) throw new ExceptionComercial("SEGUIMIENTO DE RECLAMOS NO ENCONTRADO.");            
            int tamanoCampo = Parametro.tamanoCampo_TAREA_AREA_ACTUAL_RECLAMO.getInt() - fundadoInfundado.getAbreviatura().length() - 2 - 5;//- ": " y "[...]"
//            Date fecha = Calendar.getInstance().getTime();
            String mensajeAcuerdoDesacuerdo = tbNegociacion.getFlagClientePresente() ? (tbNegociacion.getFlagClienteDesacuerdo() ? "Y EN DESACUERDO ": "Y DE ACUERDO ") : " ";
            TbSeguimientoReclamos tbSeguimientoReclamos = new TbSeguimientoReclamos();
            tbSeguimientoReclamos.setFechaSeguimiento(fecha);
            tbSeguimientoReclamos.setFechaTareaRealizada(fecha);
            tbSeguimientoReclamos.setIdAreaActualT(tbSeguimientoReclamosUltimo.getIdAreaSiguienteT());
            tbSeguimientoReclamos.setTareaAreaActual("SE " +  (tipoOperacionNegociacion.equals(Parametro.idTipoOperacionNegociacion_REGISTRO) ?"REALIZÓ":"EDITÓ") + " NEGOCIACIÓN N° " + tbNegociacion.getIdCorrNegociacion() + ". RECLAMO CON " + fundadoInfundado.getDescripcion() + " CON CLIENTE " + (tbNegociacion.getFlagClientePresente() ? "PRESENTE." + mensajeAcuerdoDesacuerdo : "AUSENTE. " + mensajeDerivacion));
            //TareaAreaSiguiente : LIMITADO A ACEPTAR COMO MÁXIMO 400 CARACTERES            
            if (fundadoInfundado == Parametro.resultadoNegociacion_FUNDADO) tbSeguimientoReclamos.setTareaAreaSiguiente(fundadoInfundado.getAbreviatura() + ": " + (tbNegociacion.getPuntosAcuerdo() == null ? (tbNegociacion.getPropuestaEps().length() > tamanoCampo ? tbNegociacion.getPropuestaEps().substring(0, tamanoCampo) + "[...]" : tbNegociacion.getPropuestaEps()) : (tbNegociacion.getPuntosAcuerdo().length() > tamanoCampo ? tbNegociacion.getPuntosAcuerdo().substring(0, tamanoCampo) + "[...]" : tbNegociacion.getPuntosAcuerdo())));            
            if (fundadoInfundado == Parametro.resultadoNegociacion_INFUNDADO) tbSeguimientoReclamos.setTareaAreaSiguiente(fundadoInfundado.getAbreviatura() + ": " + (tbNegociacion.getPuntosDesacuerdo() == null ? (tbNegociacion.getPropuestaEps().length() > tamanoCampo ? tbNegociacion.getPropuestaEps().substring(0, tamanoCampo) + "[...]" : tbNegociacion.getPropuestaEps()) : (tbNegociacion.getPuntosDesacuerdo().length() > tamanoCampo ? tbNegociacion.getPuntosDesacuerdo().substring(0, tamanoCampo) + "[...]" : tbNegociacion.getPuntosDesacuerdo())));            
            //tbSeguimientoReclamos.setTareaAreaSiguiente();              
            tbSeguimientoReclamos.setIdAreaSiguienteT(areaDerivar.getVal());
            tbSeguimientoReclamos.setIdUsuario(servicioUsuario.getDniUsuario());
            tbSeguimientoReclamos.setTbReclamo(tbReclamoAux);
            s.save(tbSeguimientoReclamos);
            //Actualizar reclamo
            TbReclamo tbReclamo = tbReclamoFacadeLocal.find(s, tbReclamoAux.getIdCorrReclamo());
            tbReclamo.setNumSeguimientoUlt(tbSeguimientoReclamos.getIdCorrSeguimientoReclamos().intValue());
            tbReclamo.setFechaSeguimientoUlt(fecha);
            s.update(tbReclamo);
            orn.setMensajeRegistroNegociacion("RECLAMO DERIVADO AUTOMÁTICAMENTE A " + areaDerivar.getDescripcion() + ". " + mensajeDerivacion);
            s.flush();            
        } else {
            if (tbNegociacion.getTbRecursoReconsideracion() != null) {
                TbSeguimientoRecursoReconsideracion tbSeguimientoRecursoReconsideracionUltimo = null;
                TbRecursoReconsideracion tbRecursoReconsideracionAux = tbNegociacion.getTbRecursoReconsideracion();
                tbSeguimientoRecursoReconsideracionUltimo = tbReclamoFacadeLocal.buscarUltimoSeguimientoRecursoReconsideracion(s, tbRecursoReconsideracionAux.getIdCorrRecursoReconsideracion());
                if (tbSeguimientoRecursoReconsideracionUltimo == null) throw new ExceptionComercial("SEGUIMIENTO DE RECURSO DE RECONSIDERACIÓN NO ENCONTRADO.");                
                int tamanoCampo = Parametro.tamanoCampo_TAREA_AREA_ACTUAL_RECONSIDERACION.getInt() - fundadoInfundado.getAbreviatura().length() - 2 - 5;//- ": " y "[...]"                
//                Date fecha = Calendar.getInstance().getTime();
                String mensajeAcuerdoDesacuerdo = tbNegociacion.getFlagClientePresente() ? (tbNegociacion.getFlagClienteDesacuerdo() ? "Y EN DESACUERDO ": "Y DE ACUERDO ") : " ";
                TbSeguimientoRecursoReconsideracion tbSeguimientoRecursoReconsideracion = new TbSeguimientoRecursoReconsideracion();
                tbSeguimientoRecursoReconsideracion.setFechaSeguimiento(fecha);
                tbSeguimientoRecursoReconsideracion.setFechaTareaRealizada(fecha);
                tbSeguimientoRecursoReconsideracion.setIdAreaActualT(tbSeguimientoRecursoReconsideracionUltimo.getIdAreaSiguienteT());
                tbSeguimientoRecursoReconsideracion.setTareaAreaActual("SE " +  (tipoOperacionNegociacion.equals(Parametro.idTipoOperacionNegociacion_REGISTRO) ?"REALIZÓ":"EDITÓ") + " NEGOCIACIÓN N° " + tbNegociacion.getIdCorrNegociacion() + ". RECURSO DE RECONSIDERACIÓN CON " + fundadoInfundado.getDescripcion() + " CON CLIENTE " + (tbNegociacion.getFlagClientePresente() ? "PRESENTE." + mensajeAcuerdoDesacuerdo : "AUSENTE. " + mensajeDerivacion));
                if (fundadoInfundado == Parametro.resultadoNegociacion_FUNDADO) tbSeguimientoRecursoReconsideracion.setTareaAreaSiguiente(fundadoInfundado.getAbreviatura() + ": " + (tbNegociacion.getPuntosAcuerdo() == null ? (tbNegociacion.getPropuestaEps().length() > tamanoCampo ? tbNegociacion.getPropuestaEps().substring(0, tamanoCampo) + "[...]" : tbNegociacion.getPropuestaEps()) : (tbNegociacion.getPuntosAcuerdo().length() > tamanoCampo ? tbNegociacion.getPuntosAcuerdo().substring(0, tamanoCampo) + "[...]" : tbNegociacion.getPuntosAcuerdo())));                
                if (fundadoInfundado == Parametro.resultadoNegociacion_INFUNDADO) tbSeguimientoRecursoReconsideracion.setTareaAreaSiguiente(fundadoInfundado.getAbreviatura() + ": " + (tbNegociacion.getPuntosDesacuerdo() == null ? (tbNegociacion.getPropuestaEps().length() > tamanoCampo ? tbNegociacion.getPropuestaEps().substring(0, tamanoCampo) + "[...]" : tbNegociacion.getPropuestaEps()) : (tbNegociacion.getPuntosDesacuerdo().length() > tamanoCampo ? tbNegociacion.getPuntosDesacuerdo().substring(0, tamanoCampo) + "[...]" : tbNegociacion.getPuntosDesacuerdo())));                
                tbSeguimientoRecursoReconsideracion.setIdAreaSiguienteT(areaDerivar.getVal());
                tbSeguimientoRecursoReconsideracion.setIdUsuario(servicioUsuario.getDniUsuario());
                tbSeguimientoRecursoReconsideracion.setTbRecursoReconsideracion(tbRecursoReconsideracionAux);
                s.save(tbSeguimientoRecursoReconsideracion);
                //Actualizar REcurso reconsideracion
                TbRecursoReconsideracion tbRecursoReconsideracion = tbRecursoReconsideracionFacadeLocal.find(s, tbRecursoReconsideracionAux.getIdCorrRecursoReconsideracion());
                tbRecursoReconsideracion.setNumSeguimientoUlt(tbSeguimientoRecursoReconsideracion.getIdCorrSeguimientoRecursoReconsideracion().intValue());
                tbRecursoReconsideracion.setFechaSeguimientoUlt(fecha);
                s.update(tbRecursoReconsideracion);
                orn.setMensajeRegistroNegociacion("RECURSO DE RECONSIDERACIÓN DERIVADO AUTOMÁTICAMENTE A " + areaDerivar.getDescripcion() + ". " + mensajeDerivacion);
                s.flush();
                //}
            } else {
                throw new ExceptionReclamos("SE INTENTA DERIVAR PERO NO EXISTE RECLAMO NI RECURSO DE RECONSIDERACIÓN.");
            }
        }
    }
    public Map<String, Object> obtenerAreaDerivarReclamo(Session s, TbNegociacion tbNegociacion, Parametro fundadoInfundado) throws Exception{
        
        Map<String, Object> map = new HashMap<String, Object>();
        Long idTipoReclamoProblema = null;
        if(tbNegociacion.getTbReclamo()!=null) idTipoReclamoProblema = tbNegociacion.getTbReclamo().getTbTipoReclamoProblema().getIdCorrTipoReclamoProblema();
        else idTipoReclamoProblema = tbNegociacion.getTbRecursoReconsideracion().getTbReclamo().getTbTipoReclamoProblema().getIdCorrTipoReclamoProblema();                    
        int tamanoCampo = (tbNegociacion.getTbReclamo()!=null)? (Parametro.tamanoCampo_TAREA_AREA_ACTUAL_RECLAMO.getInt() - fundadoInfundado.getAbreviatura().length() - 2 - 5): Parametro.tamanoCampo_TAREA_AREA_ACTUAL_RECONSIDERACION.getInt() - fundadoInfundado.getAbreviatura().length() - 2 - 5;//- ": " y "[...]" //TAMAÑO DE CAMPO AREA ACTUAL RECLAMO Y RECONSIDERACION IGUALES
        
        if(fundadoInfundado == Parametro.resultadoNegociacion_FUNDADO){
            //String numMedidor = administrarMedidorDAOLocal.obtenerMedidorAsignadoSuministro(s, tbNegociacion.getTbReclamo().getTbSuministro().getNumInscripcion());
            //&& numMedidor != null
            if(idTipoReclamoProblema.equals(Parametro.idTipoReclamoProblema_CONSUMO_ATRIBUIBLE_USUARIO_ANTERIOR.getLong())){
                map.put("mensajeDerivacion", "DEBE REGISTRAR NUEVO SUMINISTRO.");
                map.put("area", Parametro.IdArea_CATASTRO_COMERCIAL);                
                //map.put("fundadoInfunado", Parametro.resultadoNegociacion_FUNDADO);
            }                
            else {
                map.put("mensajeDerivacion", "DEBE REALIZARSE REBAJAS INDICADAS.");
                map.put("area", Parametro.IdArea_FACTURACION);
            }
             map.put("tareaAreaSiguiente", fundadoInfundado.getAbreviatura() + ": " + (tbNegociacion.getPuntosAcuerdo() == null ? (tbNegociacion.getPropuestaEps().length() > tamanoCampo ? tbNegociacion.getPropuestaEps().substring(0, tamanoCampo) + "[...]" : tbNegociacion.getPropuestaEps()) : (tbNegociacion.getPuntosAcuerdo().length() > tamanoCampo ? tbNegociacion.getPuntosAcuerdo().substring(0, tamanoCampo) + "[...]" : tbNegociacion.getPuntosAcuerdo())));            
        }       
        if(fundadoInfundado == Parametro.resultadoNegociacion_INFUNDADO){
            map.put("mensajeDerivacion", "");
            map.put("tareaAreaSiguiente", fundadoInfundado.getAbreviatura() + ": " + (tbNegociacion.getPuntosDesacuerdo() == null ? (tbNegociacion.getPropuestaEps().length() > tamanoCampo ? tbNegociacion.getPropuestaEps().substring(0, tamanoCampo) + "[...]" : tbNegociacion.getPropuestaEps()) : (tbNegociacion.getPuntosDesacuerdo().length() > tamanoCampo ? tbNegociacion.getPuntosDesacuerdo().substring(0, tamanoCampo) + "[...]" : tbNegociacion.getPuntosDesacuerdo())));
            map.put("area", Parametro.IdArea_COMERCIALIZACION);            
        }
        return map;
    }
    
    public boolean suministroTieneMedidor(Session s, Long numInscripcion)throws Exception {
        return (administrarMedidorDAOLocal.obtenerMedidorAsignadoSuministro(s, numInscripcion)!=null);        
    }
    
    @Override
    public ObjetoNegociacion buscarNegociacion(Integer idTipoDocumento, Long numDocumento, Integer caso) throws Exception {
        Session s = null;
        ObjetoNegociacion objetoNegociacion = null;
        try {
            s = Sesion.getSesionComercial();            
            Object reclamoReconsideracion = (idTipoDocumento==1)? tbReclamoFacadeLocal.find(s, numDocumento):tbRecursoReconsideracionFacadeLocal.find(s, numDocumento);
            if(reclamoReconsideracion instanceof TbReclamo) servicioUsuario.verificarUsuarioProvDist(((TbReclamo) reclamoReconsideracion).getIdProvinciaSuministro(), ((TbReclamo) reclamoReconsideracion).getIdDistritoSuministro());
            if(reclamoReconsideracion instanceof TbRecursoReconsideracion) servicioUsuario.verificarUsuarioProvDist(((TbRecursoReconsideracion) reclamoReconsideracion).getIdProvincia(), ((TbRecursoReconsideracion) reclamoReconsideracion).getIdDistrito());
            if(caso == Parametro.negociacion_AUTORIZAR_EDICION.getInt()) verificarNegociacionParaAutorizarEdicion(idTipoDocumento, numDocumento, reclamoReconsideracion);
            if(caso == Parametro.negociacion_REGISTRAR_NOTIFICACION_RESOLUCION.getInt()) verificarNegociacionParaRegistrarNotificacionResolucion(idTipoDocumento, numDocumento, reclamoReconsideracion);
            objetoNegociacion = generarNegociacionParaAutorizarEdicion(reclamoReconsideracion, s);                        
        } finally {
            Sesion.cerrarSession(s);
        }
        return objetoNegociacion;
    }
    private void verificarNegociacionParaAutorizarEdicion(Integer tipoDocumento, Long numDocumento, Object reclamoReconsideracion) {
        if(tipoDocumento == 1){ //Busqueda por reclamo
           if(reclamoReconsideracion == null) throw new ExceptionComercial("NO EXISTE RECLAMO N° " + numDocumento);
           TbReclamo tbReclamo = (TbReclamo) reclamoReconsideracion;
           if (Boolean.TRUE.equals(tbReclamo.getFlagReclamoFinalizado())) throw new ExceptionComercial(tbReclamo.getObservacionFin());
           TbNegociacion tbNegociacion =  tbReclamo.getTbNegociacion();
           if(tbNegociacion == null) throw new ExceptionComercial("NO EXISTE NEGOCIACIÓN DE RECLAMO N° " + numDocumento);
           TbRecursoReconsideracion tbRecursoReconsideracion =  tbReclamo.getTbRecursoReconsideracion();
           if(tbRecursoReconsideracion != null) throw new ExceptionComercial("RECLAMO N° " + numDocumento + " TIENE RECURSO DE RECONSIDERACIÓN N° " + tbRecursoReconsideracion.getIdCorrRecursoReconsideracion());
           TbRecursoApelacion tbRecursoApelacion = tbReclamo.getTbRecursoApelacion();
           if(tbRecursoApelacion != null && (!tbRecursoApelacion.getIdEstadoApelacionT().equals(Parametro.IdEstadoApelacion_ANULADO.getVal()) && !tbRecursoApelacion.getIdEstadoApelacionT().equals(Parametro.IdEstadoApelacion_RECALIFICADO_RECONSIDERACION.getVal()))) throw new ExceptionComercial("RECLAMO N° " + numDocumento + " TIENE RECURSO DE APELACIÓN N° " + tbRecursoApelacion.getIdCorrRecursoApelacion());
           Calendar fechaInicio=new GregorianCalendar();
           fechaInicio.setTime(tbNegociacion.getFechaNegociacion());
           Calendar fechaFinal=new GregorianCalendar();
           fechaFinal.setTime(new Fecha().getDate());
           Integer numDias = Fecha.numeroDeDiasHabilesEntreFechas(fechaInicio, fechaFinal);
           if(numDias > Parametro.numDiasMaximoEditarNegociacion.getInt()) throw new ExceptionComercial("PLAZO DE "+ Parametro.numDiasMaximoEditarNegociacion.getInt() +" DÍAS VENCIDO PARA EDITAR NEGOCIACIÓN DE RECLAMO N° " + numDocumento);
        }
        if(tipoDocumento == 2){ //Busqueda por recosideracion
           if(reclamoReconsideracion == null) throw new ExceptionComercial("NO EXISTE RECONSIDERACIÓN N° " + numDocumento);           
           TbRecursoReconsideracion tbRecursoReconsideracion = (TbRecursoReconsideracion) reclamoReconsideracion;
           if (Boolean.TRUE.equals(tbRecursoReconsideracion.getTbReclamo().getFlagReclamoFinalizado())) throw new ExceptionComercial(tbRecursoReconsideracion.getTbReclamo().getObservacionFin());
           TbNegociacion tbNegociacion =  tbRecursoReconsideracion.getTbNegociacion();
           if(tbNegociacion == null) throw new ExceptionComercial("NO EXISTE NEGOCIACIÓN DE RECONSIDERACIÓN N° " + numDocumento);           
           TbRecursoApelacion tbRecursoApelacion = tbRecursoReconsideracion.getTbReclamo().getTbRecursoApelacion();
           if(tbRecursoApelacion != null && (!tbRecursoApelacion.getIdEstadoApelacionT().equals(Parametro.IdEstadoApelacion_ANULADO.getVal()) && !tbRecursoApelacion.getIdEstadoApelacionT().equals(Parametro.IdEstadoApelacion_RECALIFICADO_RECONSIDERACION.getVal()))) throw new ExceptionComercial("RECONSIDERACIÓN N° " + numDocumento + " TIENE RECURSO DE APELACIÓN N° " + tbRecursoApelacion.getIdCorrRecursoApelacion());
           Calendar fechaInicio=new GregorianCalendar();
           fechaInicio.setTime(tbNegociacion.getFechaNegociacion());
           Calendar fechaFinal=new GregorianCalendar();
           fechaFinal.setTime(new Fecha().getDate());
           Fecha.numeroDeDiasHabilesEntreFechas(fechaInicio, fechaFinal);
           Integer numDias = Fecha.numeroDeDiasHabilesEntreFechas(fechaInicio, fechaFinal);
           if(numDias > Parametro.numDiasMaximoEditarNegociacion.getInt()) throw new ExceptionComercial("PLAZO DE "+ Parametro.numDiasMaximoEditarNegociacion.getInt() +" DÍAS VENCIDO PARA EDITAR NEGOCIACIÓN DE RECONSIDERACIÓN N° " + numDocumento);
        }
    }
    
    public ObjetoNegociacion generarNegociacionParaAutorizarEdicion(Object reclamoReconsideracion, Session s) {
        
        ObjetoNegociacion objetoNegociacion = new ObjetoNegociacion();
        TO_ReclamosResoluciones toReclamosResoluciones = new TO_ReclamosResoluciones();
        TbNegociacionEdicionAutorizada tbNegociacionEdicionAutorizada = null;
        NegociacionEdicionAutorizada negociacionEdicionAutorizada = new NegociacionEdicionAutorizada();
        TO_Negociacion toNegociacion = new TO_Negociacion();
        TO_Reclamo toReclamo = new TO_Reclamo();
        TbNegociacion tbNegociacion = null;
        TbReclamo tbReclamo = null;
        TbRecursoReconsideracion tbRecursoReconsideracion = null;
        
        if(reclamoReconsideracion instanceof TbReclamo) {
            tbReclamo = (TbReclamo) reclamoReconsideracion;
            tbRecursoReconsideracion = null;
            tbNegociacion = tbReclamo.getTbNegociacion();            
        }
        if(reclamoReconsideracion instanceof TbRecursoReconsideracion) {
            tbReclamo = ((TbRecursoReconsideracion) reclamoReconsideracion).getTbReclamo();
            tbRecursoReconsideracion = (TbRecursoReconsideracion) reclamoReconsideracion;
            tbNegociacion = ((TbRecursoReconsideracion) reclamoReconsideracion).getTbNegociacion();            
        }
                
        toNegociacion.setIdCorrNegociacion(tbNegociacion.getIdCorrNegociacion());
        toNegociacion.setIdCorrReclamo(tbReclamo.getIdCorrReclamo());
        toNegociacion.setFechaNegociacion(Fecha.cambiarFormatoInmediato(tbNegociacion.getFechaNegociacion(), Fecha.DATE_FORMAT_DEFAULT));
        //toNegociacion.setHoraInicioNegociacion(tbNegociacion.getHoraInicioNegociacion());  
        //toNegociacion.setHoraFinNegociacion(tbNegociacion.getHoraFinNegociacion());
        toNegociacion.setNumInscripcion(tbReclamo.getTbSuministro() == null ? null : tbReclamo.getTbSuministro().getNumInscripcion());
        toNegociacion.setDniNegociador(tbNegociacion.getTbNegociador().getDniNegociador());
        toNegociacion.setNombresNegociador(tbNegociacion.getTbNegociador().getNombres());
        toNegociacion.setFlagClientePresente(tbNegociacion.getFlagClientePresente());
        toNegociacion.setFlagClienteDesacuerdo(tbNegociacion.getFlagClienteDesacuerdo());
        toNegociacion.setFlagNegociacionAFavorEps(tbNegociacion.getFlagNegociacionAFavorEps());
        toNegociacion.setPropuestaEps(tbNegociacion.getPropuestaEps());
        toNegociacion.setPropuestaReclamante(tbNegociacion.getPropuestaReclamante());
        toNegociacion.setPuntosAcuerdo(tbNegociacion.getPuntosAcuerdo());
        toNegociacion.setPuntosDesacuerdo(tbNegociacion.getPuntosDesacuerdo());
        toNegociacion.setFlagSubsisteReclamo(tbNegociacion.getFlagSubsisteReclamo());
        toNegociacion.setObservaciones(tbNegociacion.getObservaciones());
        toNegociacion.setFlagFundado(tbNegociacion.getFlagFundado());
        toNegociacion.setIdCorrRecursoReconsideracion(tbRecursoReconsideracion == null ? null : tbRecursoReconsideracion.getIdCorrRecursoReconsideracion());
        toNegociacion.setFlagImprocedente(tbNegociacion.getFlagImprocedente());
        toNegociacion.setFlagClienteDesacuerdoParcial(tbNegociacion.getFlagClienteDesacuerdoParcial());
        toNegociacion.setFlagTieneResolucion(tbNegociacion.getFlagTieneResolucion());
        toNegociacion.setFlagLiberarRecibos(tbNegociacion.getFlagLiberarRecibos());
        toNegociacion.setFlagClienteImpugna(tbNegociacion.getFlagClienteImpugna());                
        
        //PARA MOSTRAR EL CODIGO DE NEG SOLO CUANDO EXISTAS Y TEGA EL FLAG TRUE
        toReclamosResoluciones.setIdCorrReclamoResolucion((tbNegociacion.getTbReclamosResoluciones()!=null && (Boolean.TRUE).equals(tbNegociacion.getFlagTieneResolucion())) ? tbNegociacion.getTbReclamosResoluciones().getIdCorrReclamoResolucion(): null);
        toReclamosResoluciones.setFechaProceso((tbNegociacion.getTbReclamosResoluciones()!=null && (Boolean.TRUE).equals(tbNegociacion.getFlagTieneResolucion())) ? Fecha.cambiarFormatoInmediato(tbNegociacion.getTbReclamosResoluciones().getFechaProceso(), Fecha.DATE_FORMAT_DEFAULT): "");
                        
        toReclamo.setIdCorrReclamo(tbReclamo.getIdCorrReclamo());
        toReclamo.setIdEstadoReclamoT(tbReclamo.getIdEstadoReclamoT());
        toReclamo.setDesEstadoReclamoT(Parametro.getEstadoReclamo(tbReclamo.getIdEstadoReclamoT()).getDescripcion());
        toReclamo.setIdCorrTipoReclamoProblema(tbReclamo.getTbTipoReclamoProblema().getIdCorrTipoReclamoProblema());
        toReclamo.setDesCorrTipoReclamoProblema(tbReclamo.getTbTipoReclamoProblema().getDescripcion());
        toReclamo.setIdTipoDocumentoClienteReclamo(tbReclamo.getTbReclamoSolicitante().getIdTipoDocumentoT());
        toReclamo.setDesTipoDocumentoClienteReclamo(Parametro.getTipoDocumento(tbReclamo.getTbReclamoSolicitante().getIdTipoDocumentoT()).getDescripcion());
        toReclamo.setIdClienteReclamo(tbReclamo.getTbReclamoSolicitante().getIdCliente());
        toReclamo.setNombreClienteReclamo(tbReclamo.getTbReclamoSolicitante().getNombres() + " " +  tbReclamo.getTbReclamoSolicitante().getApPaterno() + " " + tbReclamo.getTbReclamoSolicitante().getApMaterno());
        toReclamo.setFechaReclamo(Fecha.cambiarFormatoInmediato(tbReclamo.getFechaReclamo(), Fecha.DATE_FORMAT_DEFAULT));
        toReclamo.setIdProvinciaSuministro(tbReclamo.getIdProvinciaSuministro());
        toReclamo.setIdDistritoSuministro(tbReclamo.getIdDistritoSuministro());
        //tbNegociacionEdicionAutorizada = tbNegociacion.getTbNegociacionEdicionAutorizada(); // (TbNegociacionEdicionAutorizada) s.get(TbNegociacionEdicionAutorizada.class, tbNegociacion.getTbNegociacionEdicionAutorizada().getIdCorrNegociacionEdicionAutorizada());        
        tbNegociacionEdicionAutorizada = (TbNegociacionEdicionAutorizada) s.getNamedQuery("TbNegociacionEdicionAutorizada.findByNegociacion").setLong("idCorrNegociacion", tbNegociacion.getIdCorrNegociacion()).setMaxResults(1).uniqueResult();
        if(tbNegociacionEdicionAutorizada != null){            
            negociacionEdicionAutorizada.setFlagEdicionActa(tbNegociacionEdicionAutorizada.getFlagEdicionActa());
            negociacionEdicionAutorizada.setFlagEdicionResolucion(tbNegociacionEdicionAutorizada.getFlagEdicionResolucion());
            negociacionEdicionAutorizada.setFlagEdicionRecibo(tbNegociacionEdicionAutorizada.getFlagEdicionRecibo());
            negociacionEdicionAutorizada.setFechaAutorizacion(Fecha.cambiarFormatoInmediato(tbNegociacionEdicionAutorizada.getFechaAutorizacion(), Fecha.DATE_FORMAT_DATETIME_12HOURS));
            toNegociacion.setIdCorrNegociacionEdicionAutorizada(tbNegociacionEdicionAutorizada.getIdCorrNegociacionEdicionAutorizada());
        }                
        objetoNegociacion.setToNegociacion(toNegociacion);
        objetoNegociacion.setToReclamo(toReclamo);
        objetoNegociacion.setToReclamosResoluciones(toReclamosResoluciones);
        objetoNegociacion.setNegociacionEdicionAutorizada(negociacionEdicionAutorizada);
                
        return objetoNegociacion;
    }
    
    @Override
    public void autorizarEdicionNegociacion(TbNegociacionEdicionAutorizada tbNegociacionEdicionAutorizada) throws Exception {
        Session s = null;
        Transaction transaccion = null;
        try {
            s = Sesion.getSesionComercial();
            transaccion = s.beginTransaction();
            transaccion.begin();            
            s.save(tbNegociacionEdicionAutorizada);
            s.flush();
            TbNegociacion tbNegociacion = (TbNegociacion) s.get(TbNegociacion.class, tbNegociacionEdicionAutorizada.getTbNegociacion().getIdCorrNegociacion());
            //tbNegociacion.setTbNegociacionEdicionAutorizada(tbNegociacionEdicionAutorizada); //Se guardará cuando se edite la negociacion
            s.update(tbNegociacion);
            registrarComportamientoComercialAutorizacionRegistroEdicionNegociacion(s, tbNegociacion, tbNegociacionEdicionAutorizada, Parametro.idTipoOperacionNegociacion_AUTORIZAR.getInt());
            s.flush();            
            transaccion.commit(); 
        } catch (Exception e) {
            if (transaccion != null) transaccion.rollback();           
            verlog.info("autorizarEdicionNegociacion : " + e.getMessage(), e);
            throw e;
        } finally {
            Sesion.cerrarSession(s);
        }
        //return objetoNegociacion;
    }
    
    private void registrarComportamientoComercialAutorizacionRegistroEdicionNegociacion(Session s, TbNegociacion tbNegociacion,  TbNegociacionEdicionAutorizada tbNegociacionEdicionAutorizada, Integer idTipoOperacionNegociacion) {
        // REGISTRANDO COMPORTAMIENTO COMERCIAL
        if(tbNegociacion.getNumInscripcion() != null){                    
            TbReclamo tbReclamo = tbNegociacion.getTbReclamo();
            TbRecursoReconsideracion tbRecursoReconsideracion = tbNegociacion.getTbRecursoReconsideracion();
            String reclamoReconsideracion = (tbReclamo != null) ? " RECLAMO N° " + tbReclamo.getIdCorrReclamo() : ((tbRecursoReconsideracion != null) ? " RECONSIDERACIÓN N° " + tbRecursoReconsideracion.getIdCorrRecursoReconsideracion() : "NO EXISTE RECLAMO NI RECONSIDERACIÓN. VERIFICAR.");
            Date fechaProceso = idTipoOperacionNegociacion.equals(Parametro.idTipoOperacionNegociacion_AUTORIZAR.getInt()) ? tbNegociacionEdicionAutorizada.getFechaAutorizacion() : tbNegociacionEdicionAutorizada.getFechaEdicion();
            String editados = (tbNegociacionEdicionAutorizada.getFlagEdicionResolucion() ? "RESOLUCIÓN, ": "") +  (tbNegociacionEdicionAutorizada.getFlagEdicionActa() ? "ACTA, ": "") + (tbNegociacionEdicionAutorizada.getFlagEdicionRecibo()? "RECIBO, ": "");        
            TbSuministro tbSuministro = (tbNegociacion.getTbReclamo() != null) ? tbNegociacion.getTbReclamo().getTbSuministro() : tbNegociacion.getTbRecursoReconsideracion().getTbReclamo().getTbSuministro();        
            TbComportamientoComercial comportamientoComercial = new TbComportamientoComercial();         
            comportamientoComercial.setDescripcion("SE " + (idTipoOperacionNegociacion.equals(Parametro.idTipoOperacionNegociacion_AUTORIZAR.getInt())? "AUTORIZÓ":"REGISTRÓ") + " EDICIÓN DE NEGOCIACIÓN (" + (editados.substring(0, editados.length() - 2) + ") DE " + reclamoReconsideracion) + ", POR USUARIO " + servicioUsuario.getDniUsuario() + " - " + servicioUsuario.getUsuarioLogueado());
            comportamientoComercial.setFechaProceso(fechaProceso);
            comportamientoComercial.setIdTipoAnexo(idTipoOperacionNegociacion.equals(Parametro.idTipoOperacionNegociacion_AUTORIZAR.getInt()) ? Parametro.IdAnexo_AUTORIZACION_EDICION_NEGOCIACION.getVal() : Parametro.IdAnexo_REGISTRO_EDICION_NEGOCIACION.getVal());
            comportamientoComercial.setNumAnexo(tbNegociacion.getIdCorrNegociacion().toString());                    
            comportamientoComercial.setTbSuministro(tbSuministro);
            s.save(comportamientoComercial);
        }
    }
    
    private void verificarTbNegociacionParaNegociacion( TbReclamo tbReclamo, TbRecursoReconsideracion tbRecursoReconsideracion, Integer idTipoOperacionNegociacion, Session s) throws ParseException{
        
        TbNegociacion tbNegociacion = (tbReclamo!=null) ? tbReclamo.getTbNegociacion() : tbRecursoReconsideracion.getTbNegociacion(); 
        
        Parametro estadoReclamoReconsideracion = (tbReclamo!=null) ? Parametro.getEstadoReclamo(tbReclamo.getIdEstadoReclamoT()) : Parametro.getEstadoReconsideracion(tbRecursoReconsideracion.getIdEstadoReconsideracionT());
        String estadoReclamoReconsideracionAtencion = (tbReclamo!=null) ? Parametro.IdEstadoReclamo_EN_ATENCION.getVal() : Parametro.IdEstadoReconsideracion_EN_ATENCION.getVal();
        String estadoReclamoReconsideracionRecepcionado = (tbReclamo!=null) ? Parametro.IdEstadoReclamo_RECEPCIONADO.getVal() : Parametro.IdEstadoReconsideracion_RECEPCIONADO.getVal();
        
        if(idTipoOperacionNegociacion == Parametro.idTipoOperacionNegociacion_REGISTRO.getInt())
            if (!(estadoReclamoReconsideracion.compare(estadoReclamoReconsideracionAtencion) || estadoReclamoReconsideracion.compare(estadoReclamoReconsideracionRecepcionado))) 
                throw new ExceptionComercial("NO PUEDE GENERAR NEGOCIACIÓN DEBIDO A QUE " + (tbReclamo!=null ? "RECLAMO":"RECONSIDERACIÓN") + " SE ENCUENTRA EN " + estadoReclamoReconsideracion.getDescripcion());                    
        
        if (tbNegociacion != null) {
            if(idTipoOperacionNegociacion == Parametro.idTipoOperacionNegociacion_REGISTRO.getInt())
                throw new ExceptionComercial("NEGOCIACIÓN YA REALIZADA EL DIA " + new SimpleDateFormat("dd/MM/yyyy").format(tbNegociacion.getFechaNegociacion()) + " " + new SimpleDateFormat("hh:mm a").format(tbNegociacion.getHoraInicioNegociacion())+ ", POR NEGOCIADOR " + tbNegociacion.getNombresNegociador());
            if(idTipoOperacionNegociacion == Parametro.idTipoOperacionNegociacion_EDICION.getInt()){
                //TbNegociacionEdicionAutorizada tbNegociacionEdicionAutorizada = tbNegociacion.getTbNegociacionEdicionAutorizada(); //se guardará el correlativo de autorización sino hasta que se registre la edición
                TbNegociacionEdicionAutorizada tbNegociacionEdicionAutorizada = (TbNegociacionEdicionAutorizada) s.getNamedQuery("TbNegociacionEdicionAutorizada.findByNegociacion").setLong("idCorrNegociacion", tbNegociacion.getIdCorrNegociacion()).setMaxResults(1).uniqueResult();
                if(tbNegociacionEdicionAutorizada == null)
                    throw new ExceptionComercial("NEGOCIACIÓN NO TIENE AUTORIZACIÓN PARA EDITAR"); 
                else{
                    if(Boolean.TRUE == tbNegociacionEdicionAutorizada.getFlagAutorizacionUsada())
                        throw new ExceptionComercial("NEGOCIACIÓN YA FUE EDITADA EL DÍA " + Fecha.cambiarFormatoInmediato(tbNegociacionEdicionAutorizada.getFechaEdicion(), Fecha.DATE_FORMAT_DEFAULT));                    
                    //if(Fecha.getDiff(Calendar.getInstance().getTime(), tbNegociacionEdicionAutorizada.getFechaAutorizacion(), Fecha.CHAR_DAY)>0) Este método hace diferencia de gettime. Puede pasar un día pero no llegar a hasta la hora inicial por lo que no se cuenta
                    Date date = Fecha.cambiarFormatoInmediatoReturnDate(tbNegociacionEdicionAutorizada.getFechaAutorizacion(), Fecha.DATE_FORMAT_DEFAULT);
                    Calendar fechaAutorizacion = new GregorianCalendar();
                    fechaAutorizacion.setTime(date);
                    if(Fecha.numeroDeDiasCalendarioEntreFechas(fechaAutorizacion, Calendar.getInstance()) > 0) throw new ExceptionComercial("NEGOCIACIÓN TIENE AUTORIZACIÓN VENCIDA DE FECHA " + Fecha.cambiarFormatoInmediato(tbNegociacionEdicionAutorizada.getFechaAutorizacion(), Fecha.DATE_FORMAT_DEFAULT));                    
                }
            }
                    
        }else{
            if(idTipoOperacionNegociacion == Parametro.idTipoOperacionNegociacion_EDICION.getInt())
                throw new ExceptionComercial("NO EXISTE NEGOCIACIÓN DE " + (tbReclamo!=null ? "RECLAMO":"RECONSIDERACIÓN") + " N° " + (tbReclamo!=null? tbReclamo.getIdCorrReclamo() : tbRecursoReconsideracion.getIdCorrRecursoReconsideracion()));             
        }
    }
    
    private void verificarNegociacionParaRegistrarNotificacionResolucion(Integer tipoDocumento, Long numDocumento, Object reclamoReconsideracion) {
        if(tipoDocumento == 1){ //Busqueda por reclamo
           if(reclamoReconsideracion == null) throw new ExceptionComercial("NO EXISTE RECLAMO N° " + numDocumento);
           TbReclamo tbReclamo = (TbReclamo) reclamoReconsideracion;
           if (Boolean.TRUE.equals(tbReclamo.getFlagReclamoFinalizado())) throw new ExceptionComercial(tbReclamo.getObservacionFin());
           TbNegociacion tbNegociacion =  tbReclamo.getTbNegociacion();
           if(tbNegociacion == null) throw new ExceptionComercial("NO EXISTE NEGOCIACIÓN DE RECLAMO N° " + numDocumento);
           TbReclamosResoluciones tbReclamosResoluciones =  tbNegociacion.getTbReclamosResoluciones();
//           System.out.println("verificarNegociacionParaRegistrarNotificacionResolucion reclamo");
//           System.out.println("tbReclamosResoluciones : " + tbReclamosResoluciones);
//           System.out.println("tbNegociacion.getFlagTieneResolucion() : " + tbNegociacion.getFlagTieneResolucion());
           if(tbReclamosResoluciones == null && Boolean.TRUE == tbNegociacion.getFlagTieneResolucion()) throw new ExceptionComercial("NEGOCIACIÓN DE RECLAMO N° " + numDocumento + " NO TIENE RESOLUCIÓN.");
        }
        if(tipoDocumento == 2){ //Busqueda por recosideracion
           if(reclamoReconsideracion == null) throw new ExceptionComercial("NO EXISTE RECONSIDERACIÓN N° " + numDocumento);           
           TbRecursoReconsideracion tbRecursoReconsideracion = (TbRecursoReconsideracion) reclamoReconsideracion;
           if (Boolean.TRUE.equals(tbRecursoReconsideracion.getTbReclamo().getFlagReclamoFinalizado())) throw new ExceptionComercial(tbRecursoReconsideracion.getTbReclamo().getObservacionFin());
           TbNegociacion tbNegociacion =  tbRecursoReconsideracion.getTbNegociacion();
           if(tbNegociacion == null) throw new ExceptionComercial("NO EXISTE NEGOCIACIÓN DE RECONSIDERACIÓN N° " + numDocumento);           
           TbReclamosResoluciones tbReclamosResoluciones =  tbNegociacion.getTbReclamosResoluciones();
           if(tbReclamosResoluciones == null && Boolean.TRUE.equals(tbNegociacion.getFlagTieneResolucion())) throw new ExceptionComercial("NEGOCIACIÓN DE RECONSIDERACIÓN N° " + numDocumento + " NO TIENE RESOLUCIÓN.");
        }
    }
    
    
    public void registrarNotificacion_old(Long numNegociacion, JSONArray arrayNotificacion) throws Exception {
        Session s = null;
        Transaction transaccion = null;
        try {
            s = Sesion.getSesionComercial();
            transaccion = s.beginTransaction();
            transaccion.begin();

            TbNegociacion tbNegociacion = (TbNegociacion) s.get(TbNegociacion.class, numNegociacion);
            TbReclamosResoluciones tbReclamosResoluciones = tbNegociacion.getTbReclamosResoluciones();            
            Date fechaProceso = Calendar.getInstance().getTime();            
            Long idCorrReclamosResolucionesNotificacionRegistro = Long.parseLong(s.createSQLQuery("SELECT nextval('se_reclamos_resoluciones_notificacion_registro')").uniqueResult().toString());
            for (int i = 0; i < arrayNotificacion.size(); i++) {
                JSONObject objNotificacion = arrayNotificacion.getJSONObject(i);
                TbReclamosResolucionesNotificacion tbReclamosResolucionesNotificacion = new TbReclamosResolucionesNotificacion();
                tbReclamosResolucionesNotificacion.setIdCorrReclamosResolucionesNotificacionRegistro(idCorrReclamosResolucionesNotificacionRegistro);
                tbReclamosResolucionesNotificacion.setTbNegociacion(tbNegociacion);
                tbReclamosResolucionesNotificacion.setTbReclamosResoluciones(tbReclamosResoluciones);
                tbReclamosResolucionesNotificacion.setFechaRegistro(fechaProceso);
                tbReclamosResolucionesNotificacion.setIdUsuarioRegistro(servicioUsuario.getDniUsuario());
                tbReclamosResolucionesNotificacion.setNombreUsuarioRegistro(servicioUsuario.getUsuarioLogueado());
                tbReclamosResolucionesNotificacion.setNumeroVisitaNotificacion(objNotificacion.getInt("numero_visita"));
                tbReclamosResolucionesNotificacion.setFechaNotificacion((new Fecha(objNotificacion.getString("fecha_notificacion") + " "+ objNotificacion.getString("hora_notificacion"), Fecha.DATE_FORMAT_DATETIME_12HOURS)).getDate());
                tbReclamosResolucionesNotificacion.setIdUsuarioNotificacion(objNotificacion.getString("id_usuario_notificacion"));
                tbReclamosResolucionesNotificacion.setNombreUsuarioNotificacion(objNotificacion.getString("nombre_usuario_notificacion"));
                tbReclamosResolucionesNotificacion.setIdTipoEntregaNotificacionT(objNotificacion.getString("id_tipo_entrega_notificacion_t"));
                tbReclamosResolucionesNotificacion.setIdClienteRecepcionNotificacion(objNotificacion.getString("id_cliente_recepcion_notificacion"));
                tbReclamosResolucionesNotificacion.setNombreClienteRecepcionNotificacion(objNotificacion.getString("nombre_cliente_recepcion_notificacion"));
                tbReclamosResolucionesNotificacion.setNumeroCedulaNotificacion(objNotificacion.getString("numero_cedula_notificacion"));
                tbReclamosResolucionesNotificacion.setObservacionNotificacion(objNotificacion.getString("observacion_notificacion"));                
                tbReclamosResoluciones.setTbReclamosResolucionesNotificacion(tbReclamosResolucionesNotificacion);
                //s.update(tbReclamosResolucionesNotificacion);
                s.save(tbReclamosResolucionesNotificacion);
            }            
            s.flush();            
            registrarComportamientoComercialRegistroNotificacionResolucion(s, tbNegociacion, tbReclamosResoluciones, fechaProceso, arrayNotificacion.size(), null);            
            
            transaccion.commit(); 
        } catch (Exception e) {
            if (transaccion != null) {
                transaccion.rollback();
            }            
            verlog.info("autorizarEdicionNegociacion : " + e.getMessage(), e);
            throw e;
        } finally {
            Sesion.cerrarSession(s);
        }        
    }
    
    @Override
    public String registrarNotificacion(String idTipoDocumentoNotificarT, Long idCorrDocumentoNotificarT, Integer idPeriodoMes, Integer idPeriodoAnio, JSONArray arrayNotificacion) throws Exception {
        String mensajeRegistrarNotificacion = "";
        Session s = null;
        Transaction transaccion = null;
        Object reclamoReconsideracionApelacion = null;
        String tareaAreaActual = null;
        String tareaAreaSiguiente = null;
        String numeroCedulaNotificacion = null;
        boolean debeRegistrarCC = false;
        Long ultimaIdCorrNotificacion = null;
        TbConsumosAtipicosPeriodo tbConsumosAtipicosPeriodo = null;
        boolean flagConsumosAtipico = false;
        try {
            s = Sesion.getSesionComercial();
            transaccion = s.beginTransaction();
            transaccion.begin();
            
            Parametro parametro = Parametro.getTipoDocumentoNotificar(String.valueOf(idTipoDocumentoNotificarT));            
            Date fechaProceso = Calendar.getInstance().getTime();            
            Long idCorrNotificacionRegistro = Long.parseLong(s.createSQLQuery("SELECT nextval('se_notificacion_registro')").uniqueResult().toString());
            
            for (int i = 0; i < arrayNotificacion.size(); i++) 
            {
                JSONObject objNotificacion = arrayNotificacion.getJSONObject(i);
                Date fechaNotificacion = (new Fecha(objNotificacion.getString("fecha_notificacion") + " "+ objNotificacion.getString("hora_notificacion"), Fecha.DATE_FORMAT_DATETIME_12HOURS)).getDate();
                numeroCedulaNotificacion = objNotificacion.getBoolean("flag_notificacion_sede")? (s.createSQLQuery("SELECT nextval('seq_cedula_notificacion')").uniqueResult().toString()):(objNotificacion.getString("numero_cedula_notificacion").equals("null")? null:objNotificacion.getString("numero_cedula_notificacion"));
                TbNotificacion tbNotificacion = new TbNotificacion();
                tbNotificacion.setIdCorrNotificacionRegistro(idCorrNotificacionRegistro);               
                tbNotificacion.setIdTipoDocumentoNotificarT(idTipoDocumentoNotificarT);                
                tbNotificacion.setIdCorrDocumentoNotificarT(idCorrDocumentoNotificarT);                
                tbNotificacion.setFechaRegistro(fechaProceso);
                tbNotificacion.setIdTipoDocumentoUsuarioRegistroT(Parametro.IdTipoDocumentoT_DNI.getVal());
                tbNotificacion.setIdUsuarioRegistro(servicioUsuario.getDniUsuario());
                tbNotificacion.setNumeroVisita(objNotificacion.getInt("numero_visita"));
                tbNotificacion.setNombreUsuarioRegistro(servicioUsuario.getUsuarioLogueado());
                tbNotificacion.setFlagNotificacionSede(objNotificacion.getBoolean("flag_notificacion_sede"));
                tbNotificacion.setFlagPredioDesocupado(objNotificacion.getBoolean("flag_predio_desocupado"));
                tbNotificacion.setFlagPredioEquivocado(objNotificacion.getBoolean("flag_predio_equivocado"));
                tbNotificacion.setFlagPredioInexistente(objNotificacion.getBoolean("flag_predio_inexistente"));                                                
                tbNotificacion.setFechaNotificacion(fechaNotificacion);
                tbNotificacion.setIdTipoDocumentoUsuarioNotificacionT(Parametro.IdTipoDocumentoT_DNI.getVal());
                tbNotificacion.setIdUsuarioNotificacion(objNotificacion.getString("id_usuario_notificacion"));
                tbNotificacion.setNombreUsuarioNotificacion(objNotificacion.getString("nombre_usuario_notificacion"));
                tbNotificacion.setIdTipoEntregaNotificacionT(objNotificacion.getString("id_tipo_entrega_notificacion_t"));
                tbNotificacion.setIdTipoFiliacionT(objNotificacion.getString("id_tipo_filiacion_t").equals("null")? null:objNotificacion.getString("id_tipo_filiacion_t"));
                tbNotificacion.setDesTipoFiliacionT(objNotificacion.getString("des_tipo_filiacion_t").equals("null")? null:objNotificacion.getString("des_tipo_filiacion_t"));
                tbNotificacion.setIdTipoDocumentoClienteRecepcionNotificacionT(objNotificacion.getString("id_tipo_documento_cliente_recepcion_notificacion_t").equals("null")? null:objNotificacion.getString("id_tipo_documento_cliente_recepcion_notificacion_t"));
                tbNotificacion.setIdClienteRecepcionNotificacion(objNotificacion.getString("id_cliente_recepcion_notificacion").equals("null")? null:objNotificacion.getString("id_cliente_recepcion_notificacion")); // se verifica su cadena no es null, al pasar de json a pojo los valores vacios pasa como "null"
                tbNotificacion.setNombreClienteRecepcionNotificacion(objNotificacion.getString("nombre_cliente_recepcion_notificacion").equals("null")? null: objNotificacion.getString("nombre_cliente_recepcion_notificacion"));
                tbNotificacion.setNumeroCedulaNotificacion(numeroCedulaNotificacion);
                tbNotificacion.setCaracteristicasFachada(objNotificacion.getString("caracteristicas_fachada").equals("null")? null:objNotificacion.getString("caracteristicas_fachada"));                
                tbNotificacion.setNumeroSuministroEnergiaElectrica(objNotificacion.getString("numero_suministro_energia_electrica").equals("null")? null:objNotificacion.getString("numero_suministro_energia_electrica"));
                tbNotificacion.setObservacionNotificacion(objNotificacion.getString("observacion_notificacion").equals("null")? null:objNotificacion.getString("observacion_notificacion"));                                
                
                switch (parametro) {
                    case idTipoDocumentoNotificar_RESOLUCION_NEGOCIACION_RECLAMO:                                        
                    case idTipoDocumentoNotificar_RESOLUCION_NEGOCIACION_RECONSIDERACION:                        
                        TbReclamosResoluciones tbReclamosResoluciones = (TbReclamosResoluciones) s.get(TbReclamosResoluciones.class, idCorrDocumentoNotificarT);
                        TbNegociacion tbNegociacion = tbReclamosResoluciones.getTbNegociacion();
                        TbReclamo tbReclamo = tbNegociacion.getTbReclamo();
                        TbRecursoReconsideracion tbRecursoReconsideracion = tbNegociacion.getTbRecursoReconsideracion();
                        reclamoReconsideracionApelacion = (tbRecursoReconsideracion == null) ? tbReclamo: tbRecursoReconsideracion;
                        Integer idProvincia = (tbRecursoReconsideracion == null) ? tbReclamo.getIdProvinciaSuministro(): tbRecursoReconsideracion.getTbReclamo().getIdProvinciaSuministro();
                        Integer idDistrito = (tbRecursoReconsideracion == null) ? tbReclamo.getIdDistritoSuministro(): tbRecursoReconsideracion.getTbReclamo().getIdDistritoSuministro();
                        //tbNotificacion.setTbReclamosResoluciones(tbReclamosResoluciones;
                        //tbNotificacion.setIdCorrDocumentoNotificarT(tbReclamosResoluciones.getIdCorrReclamoResolucion());                        
                        tbNotificacion.setIdProvincia(idProvincia);
                        tbNotificacion.setIdDistrito(idDistrito);
                        tbNotificacion.setIdTipoDocumentoAuxiliarT1(Parametro.idTipoDocumentoAuxiliar_NEGOCIACION.getVal());
                        tbNotificacion.setIdCorrDocumentoAuxiliarT1(tbNegociacion.getIdCorrNegociacion());
                        tbNotificacion.setIdTipoDocumentoAuxiliarT2(Parametro.idTipoDocumentoAuxiliar_RECLAMO.getVal());
                        tbNotificacion.setIdCorrDocumentoAuxiliarT2(tbReclamo == null ? null: tbReclamo.getIdCorrReclamo());
                        tbNotificacion.setIdTipoDocumentoAuxiliarT3(Parametro.idTipoDocumentoAuxiliar_RECONSIDERACION.getVal());
                        tbNotificacion.setIdCorrDocumentoAuxiliarT3(tbRecursoReconsideracion == null ? null : tbRecursoReconsideracion.getIdCorrRecursoReconsideracion());
                        tbReclamosResoluciones.setTbNotificacion(tbNotificacion);
                        tbReclamosResoluciones.setFlagNotificado(Boolean.TRUE);
                        tbReclamosResoluciones.setFechaNotificacion(fechaNotificacion);
                        tbReclamosResoluciones.setIdTipoEntregaNotificacionT(objNotificacion.getString("id_tipo_entrega_notificacion_t"));
                        tbReclamosResoluciones.setDesTipoEntregaNotificacionT(ServicioListas.descripcionIdObjetoTipo(servicioListas.getListaTipoEntregaNotificacion(), objNotificacion.getString("id_tipo_entrega_notificacion_t")));
                        //tbNotificacion.setTbNegociacion(tbNegociacion);                        
                        Fecha fechaResolucion = new Fecha(tbReclamosResoluciones.getFechaProceso(), Fecha.DATE_FORMAT_DEFAULT);                       
                        Fecha fechaNotificacionAux = new Fecha(fechaNotificacion, Fecha.DATE_FORMAT_DEFAULT);                        
                        mensajeRegistrarNotificacion = "DESPUÉS DE REGISTRADA LA RESOLUCIÓN (" + fechaResolucion.getFecha() + ") SE NOTIFICÓ EN " + (Fecha.numeroDeDiasHabilesEntreFechas(fechaResolucion.getCalendar(), fechaNotificacionAux.getCalendar())) + " DÍAS HÁBILES (" + fechaNotificacionAux.getFecha() + ").";
                        tareaAreaActual = "SE REGISTRÓ NOTIFICACIÓN ("+ arrayNotificacion.size()+") DE RESOLUCIÓN N° " + idCorrDocumentoNotificarT + " DE " + ((tbRecursoReconsideracion == null)? (" RECLAMO N° " + tbReclamo.getIdCorrReclamo()):(" RECURSO DE RECONSIDERACIÓN N° " + tbRecursoReconsideracion.getIdCorrRecursoReconsideracion()) + " CON CÉDULA N° " + numeroCedulaNotificacion);
                        tareaAreaSiguiente = "SEGUIR CON EL PROCEDIMIENTO";
                        debeRegistrarCC = true;
                    break;
                    case idTipoDocumentoNotificar_INSPECCION_INTERNA_EXTERNA_CONSUMO_ATIPICO:
                    case idTipoDocumentoNotificar_REPARACION_FUGA_CONSUMO_ATIPICO:
                        Date fechaProgramada = (new Fecha(objNotificacion.getString("fecha_programada") + " " + objNotificacion.getString("hora_programada"), Fecha.DATE_FORMAT_DATETIME_12HOURS)).getDate();
                        tbNotificacion.setFechaProgramada(fechaProgramada);
                        tbNotificacion.setNumInscripcion(idCorrDocumentoNotificarT);
                        tbNotificacion.setIdPeriodoMes(idPeriodoMes);
                        tbNotificacion.setIdPeriodoAnio(idPeriodoAnio);
                        debeRegistrarCC = false;
                        flagConsumosAtipico = true;
                        break;
                }
                
                s.save(tbNotificacion);
                ultimaIdCorrNotificacion = tbNotificacion.getIdCorrNotificacion();
            }            
            s.flush();
            if (flagConsumosAtipico) {
                tbConsumosAtipicosPeriodo = (TbConsumosAtipicosPeriodo) s.createCriteria(TbConsumosAtipicosPeriodo.class)
                        .add(Restrictions.eq("numInscripcion", idCorrDocumentoNotificarT))
                        .add(Restrictions.eq("idPeriodoAnio", idPeriodoAnio))
                        .add(Restrictions.eq("idPeriodoMes", idPeriodoMes))
                        .uniqueResult();
                switch (parametro) {
                    case idTipoDocumentoNotificar_INSPECCION_INTERNA_EXTERNA_CONSUMO_ATIPICO:
                        tbConsumosAtipicosPeriodo.setIdCorrNotificacionInspeccion(ultimaIdCorrNotificacion);
                        break;
                    case idTipoDocumentoNotificar_REPARACION_FUGA_CONSUMO_ATIPICO:
                        tbConsumosAtipicosPeriodo.setIdCorrNotificacionReparacion(ultimaIdCorrNotificacion);
                        break;
                }
                s.update(tbConsumosAtipicosPeriodo);
                s.flush();
            }
            
            tbReclamoFacadeLocal.derivarReclamoReconsideracionApelacion(s, reclamoReconsideracionApelacion, null, tareaAreaActual, tareaAreaSiguiente);
            if (debeRegistrarCC) {
                registrarComportamientoComercialRegistroNotificacion(s, parametro, idCorrDocumentoNotificarT, fechaProceso, arrayNotificacion.size(), numeroCedulaNotificacion);
            }
            
            transaccion.commit(); 
        } catch (Exception e) {
            if (transaccion != null) {
                transaccion.rollback();
            }            
            verlog.info("registrarNotificacion : " + e.getMessage(), e);
            throw e;
        } finally {
            Sesion.cerrarSession(s);
        }
        return mensajeRegistrarNotificacion;
    }
    
    private void registrarComportamientoComercialRegistroNotificacionResolucion(Session s, TbNegociacion tbNegociacion, TbReclamosResoluciones tbReclamosResoluciones, Date fechaProceso, int numNotificaciones, String numeroCedulaNotificacion) {
        // REGISTRANDO COMPORTAMIENTO COMERCIAL
        TbReclamo tbReclamo = tbNegociacion.getTbReclamo();
        TbRecursoReconsideracion tbRecursoReconsideracion = tbNegociacion.getTbRecursoReconsideracion();
        String reclamoReconsideracion = (tbReclamo != null) ? " RECLAMO N° " + tbReclamo.getIdCorrReclamo() : ((tbRecursoReconsideracion != null) ? " RECONSIDERACIÓN N° " + tbRecursoReconsideracion.getIdCorrRecursoReconsideracion() : "NO EXISTE RECLAMO NI RECONSIDERACIÓN. VERIFICAR.");        
        TbSuministro tbSuministro = (tbNegociacion.getTbReclamo() != null) ? tbNegociacion.getTbReclamo().getTbSuministro() : tbNegociacion.getTbRecursoReconsideracion().getTbReclamo().getTbSuministro();        
        TbComportamientoComercial comportamientoComercial = new TbComportamientoComercial();         
        comportamientoComercial.setDescripcion("SE REGISTRÓ NOTIFICACIÓN ("+ numNotificaciones + ") DE RESOLUCIÓN DE NEGOCIACIÓN DE " + reclamoReconsideracion + " CON CÉDULA N° " + numeroCedulaNotificacion + ", POR USUARIO " + servicioUsuario.getDniUsuario() + " - " + servicioUsuario.getUsuarioLogueado());
        comportamientoComercial.setFechaProceso(fechaProceso);
        comportamientoComercial.setIdTipoAnexo(Parametro.IdAnexo_REGISTRO_NOTIFICACION_RESOLUCION_NEGOCIACION.getVal());
        comportamientoComercial.setNumAnexo(tbReclamosResoluciones.getIdCorrReclamoResolucion() + "-" + tbReclamosResoluciones.getAnio());
        comportamientoComercial.setTbSuministro(tbSuministro);
        s.save(comportamientoComercial);
    }
    
private void registrarComportamientoComercialRegistroNotificacion(Session s, Parametro parametro, Long numDocumentoNotificar, Date fechaProceso, int numNotificaciones, String numeroCedulaNotificacion) {
        // REGISTRANDO COMPORTAMIENTO COMERCIAL
        String tipoAnexo = "";        
        String reclamoReconsideracion = "";
        TbSuministro tbSuministro = null;
        TbReclamo tbReclamo = null;
        TbReclamosResoluciones tbReclamosResoluciones = (TbReclamosResoluciones) s.get(TbReclamosResoluciones.class, numDocumentoNotificar);
        TbNegociacion tbNegociacion = tbReclamosResoluciones.getTbNegociacion();
        if(tbNegociacion.getNumInscripcion() != null){        
            switch (parametro) {
                case idTipoDocumentoNotificar_RESOLUCION_NEGOCIACION_RECLAMO:
                    tipoAnexo = Parametro.IdAnexo_REGISTRO_NOTIFICACION_RESOLUCION_NEGOCIACION_RECLAMO.getVal();
                    //tbReclamosResoluciones = (TbReclamosResoluciones) s.get(TbReclamosResoluciones.class, numDocumentoNotificar);
                    //tbNegociacion =  tbReclamosResoluciones.getTbNegociacion();
                    tbReclamo = tbNegociacion.getTbReclamo();
                    reclamoReconsideracion = ". RECLAMO N° " + tbReclamo.getIdCorrReclamo();
                    tbSuministro = tbReclamo.getTbSuministro();
                    break;
                case idTipoDocumentoNotificar_RESOLUCION_NEGOCIACION_RECONSIDERACION:                        
                    tipoAnexo = Parametro.IdAnexo_REGISTRO_NOTIFICACION_RESOLUCION_NEGOCIACION_RECONSIDERACION.getVal();
                    //tbReclamosResoluciones = (TbReclamosResoluciones) s.get(TbReclamosResoluciones.class, numDocumentoNotificar);
                    //tbNegociacion =  tbReclamosResoluciones.getTbNegociacion();
                    TbRecursoReconsideracion tbRecursoReconsideracion = tbNegociacion.getTbRecursoReconsideracion();
                    tbReclamo = tbRecursoReconsideracion.getTbReclamo();
                    reclamoReconsideracion = ". RECONSIDERACIÓN N° " + tbRecursoReconsideracion.getIdCorrRecursoReconsideracion() + " DE RECLAMO N° " + tbReclamo.getIdCorrReclamo();  
                    tbSuministro = tbReclamo.getTbSuministro();
                    break;
            }        
            TbComportamientoComercial comportamientoComercial = new TbComportamientoComercial();         
            comportamientoComercial.setDescripcion("SE REGISTRÓ NOTIFICACIÓN ("+ numNotificaciones + ") DE " + parametro.getDescripcion() + reclamoReconsideracion + " CON CÉDULA N° " + numeroCedulaNotificacion + ", POR USUARIO " + servicioUsuario.getDniUsuario() + " - " + servicioUsuario.getUsuarioLogueado());
            comportamientoComercial.setFechaProceso(fechaProceso);
            comportamientoComercial.setIdTipoAnexo(tipoAnexo);
            comportamientoComercial.setNumAnexo(numDocumentoNotificar.toString());
            comportamientoComercial.setIdUsuarioRegistro(servicioUsuario.getDniUsuario());
            comportamientoComercial.setTbSuministro(tbSuministro);
            s.save(comportamientoComercial);
        }
    }
    
    @Override
    public List<TbReclamosResolucionesNotificacion> obtenerNotificacionesResolucion(Long idCorrReclamoResolucion) throws Exception {
        Session s = null;
        Transaction transaccion = null;
        List<TbReclamosResolucionesNotificacion> listTbReclamosResolucionesNotificacion = null;
        try {
            s = Sesion.getSesionComercial();
            transaccion = s.beginTransaction();
            transaccion.begin();
            TbReclamosResoluciones  tbReclamosResoluciones = (TbReclamosResoluciones) s.get(TbReclamosResoluciones.class, idCorrReclamoResolucion);
            //listTbReclamosResolucionesNotificacion = new ArrayList<TbReclamosResolucionesNotificacion>(tbReclamosResoluciones.getTbReclamosResolucionesNotificacionCollection());
            listTbReclamosResolucionesNotificacion = s.createSQLQuery("select*from tb_reclamos_resoluciones_notificacion where id_corr_negociacion = ? and id_corr_reclamos_resoluciones_notificacion_registro in (select max(id_corr_reclamos_resoluciones_notificacion_registro) from tb_reclamos_resoluciones_notificacion where id_corr_negociacion = ?) ORDER BY numero_visita_notificacion")
                    .addEntity(TbReclamosResolucionesNotificacion.class)
                    .setLong(0, tbReclamosResoluciones.getTbNegociacion().getIdCorrNegociacion())
                    .setLong(1, tbReclamosResoluciones.getTbNegociacion().getIdCorrNegociacion())
                    .list();
            transaccion.commit();            
        } catch (Exception e) {
            if (transaccion != null) {
                transaccion.rollback();
            }            
            verlog.info("buscarListaRecibosRefacturadosPorReclamo : " + e.getMessage(), e);
            throw e;   
        } finally {
            Sesion.cerrarSession(s);
        }
        return listTbReclamosResolucionesNotificacion;
    }
    
    @Override
    public List<TbNotificacion> obtenerNotificaciones(String idTipoDocumentoNotificarT, Long idCorrDocumentoNotificar, Integer mes, Integer anio) throws Exception {
        Session s = null;
        Transaction transaccion = null;
        List<TbNotificacion> listaTbNotificacion = null;
        try {
            s = Sesion.getSesionComercial();
            transaccion = s.beginTransaction();
            transaccion.begin();
            Parametro idTipoDocumento = Parametro.getTipoDocumentoNotificar(idTipoDocumentoNotificarT);
            switch (idTipoDocumento) {
                case idTipoDocumentoNotificar_RESOLUCION_NEGOCIACION_RECLAMO:
                case idTipoDocumentoNotificar_RESOLUCION_NEGOCIACION_RECONSIDERACION:
                    listaTbNotificacion = s.createSQLQuery("select*from tb_notificacion where id_corr_documento_notificar_t = ? and id_corr_notificacion_registro in (select max(id_corr_notificacion_registro) from tb_notificacion where id_corr_documento_notificar_t = ?) and id_tipo_documento_notificar_t = ? ORDER BY numero_visita")
                            .addEntity(TbNotificacion.class)
                            .setLong(0, idCorrDocumentoNotificar)
                            .setLong(1, idCorrDocumentoNotificar)
                            .setString(2, idTipoDocumentoNotificarT)
                            .list();
                    break;
                case idTipoDocumentoNotificar_INSPECCION_INTERNA_EXTERNA_CONSUMO_ATIPICO:
                case idTipoDocumentoNotificar_REPARACION_FUGA_CONSUMO_ATIPICO:
                    Map condiciones = new HashMap();
                    condiciones.put("numInscripcion", idCorrDocumentoNotificar);
                    condiciones.put("idPeriodoMes", mes);
                    condiciones.put("idPeriodoAnio", anio);
                    condiciones.put("idTipoDocumentoNotificarT", idTipoDocumentoNotificarT);
                    listaTbNotificacion = s.createCriteria(TbNotificacion.class).add(Restrictions.allEq(condiciones)).list();
                    break;
            }
            transaccion.commit();
        } catch (Exception e) {
            if (transaccion != null) {
                transaccion.rollback();
            }
            verlog.info("buscarListaRecibosRefacturadosPorReclamo : " + e.getMessage(), e);
            throw e;
        } finally {
            Sesion.cerrarSession(s);
        }
        return listaTbNotificacion;
    }     
}
    
