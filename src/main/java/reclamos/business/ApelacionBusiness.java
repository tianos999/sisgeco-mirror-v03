/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package reclamos.business;

import alertas.dao.AdministrarAlertasDAO;
import alertas.entity.TbNotificacionSistema;
import alertas.to.TO_NotificacionBusqueda;
import comercial.dao.entity.TbDistritoFacadeLocal;
import comercial.dao.entity.TbReclamoFacadeLocal;
import comercial.dao.entity.TbRecursoApelacionFacadeLocal;
import comercial.dao.entity.TbSeguimientoRecursoApelacionFacadeLocal;
import comercial.entity.TbComportamientoComercial;
import comercial.entity.TbDistrito;
import comercial.entity.TbDistritoPK;
import comercial.entity.TbObjetoTipo;
import comercial.entity.TbOficioRemisionExpedienteASunass;
import comercial.entity.TbReclamo;
import comercial.entity.TbReclamosResolucionesExtemporaneas;
import comercial.entity.TbRecursoApelacion;
import comercial.entity.TbRecursoApelacionPruebas;
import comercial.entity.TbRecursoApelacionResolucionSunass;
import comercial.entity.TbRecursoApelacionSolicitante;
import comercial.entity.TbSeguimientoRecursoApelacion;
import comercial.entity.TbSuministro;
import comercial.helper.Parametro;
import comercial.helper.Sesion;
import exceptions.ExceptionComercial;
import exceptions.ExceptionReclamos;
import helper.Fecha;
import helper.Funciones;
import helper.OrdenaListas;
import java.text.ParseException;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.GregorianCalendar;
import java.util.List;
import mac.dao.ConsultaMACDAOLocal;
import org.hibernate.SQLQuery;
import org.hibernate.Session;
import org.hibernate.Transaction;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import pojo.DatosDerivarReclamo;
import pojo.ReclamoAtencion;
import pojo.mac_TableBeanBinding_ApelacionesParaSunass;
import reclamos.dao.ApelacionDaoLocal;
import seguridad.pojo.se_TableBeanBinding_UsuariosPorSistema;
import seguridad.servicios.ServicioUsuario;
import servicio.Listas;
import servicio.ServicioListas;
import sisgeco.seguridad.delegate.SeguridadDelegate;
import sisgeco.seguridad.entity.TbUsuario;
import to.TO_RecorridoReclamo;
import to.TO_SeguimientoReclamo;

/**
 *
 * @author pjatoche
 */
public class ApelacionBusiness implements ApelacionBusinessLocal {

    @Autowired
    private TbRecursoApelacionFacadeLocal tbRecursoApelacionFacadeLocal;
    @Autowired
    private TbReclamoFacadeLocal tbReclamoFacadeLocal;
    @Autowired
    private ServicioUsuario servicioUsuario;
    @Autowired
    private ServicioListas servicioListas;
    @Autowired
    private TbSeguimientoRecursoApelacionFacadeLocal tbSeguimientoRecursoApelacionFacadeLocal;
    @Autowired
    private ApelacionDaoLocal apelacionDaoLocal;
    @Autowired
    private SeguridadDelegate seguridadDelegate;
    @Autowired
    private AdministrarAlertasDAO administrarAlertasDAO;
    @Autowired
    private TbDistritoFacadeLocal tbDistritoFacadeLocal;
    @Autowired
    private ConsultaMACDAOLocal consultaMACDAOLocal;
    private static Logger verlog = LoggerFactory.getLogger(ReconsideracionBusiness.class);

    @Override
    public ReclamoAtencion buscarDatosApelacionAtencion(int idArea, long numApelacion) {
        ReclamoAtencion ra = null;
        Session s = null;
        try {
            s = Sesion.getSesionComercial();
            TbRecursoApelacion tbRecursoApelacion = tbRecursoApelacionFacadeLocal.find(s, numApelacion);
            if (tbRecursoApelacion == null) {
                throw new ExceptionReclamos("NO EXISTE RECURSO DE APELACION " + numApelacion);
            }
            TbReclamo tbReclamo = tbRecursoApelacion.getTbReclamo();
            long numSeguimientoUlt = tbRecursoApelacion.getNumSeguimientoUlt();
            TbSeguimientoRecursoApelacion tbSeguimientoRecursoApelacion = tbSeguimientoRecursoApelacionFacadeLocal.find(s, numSeguimientoUlt);
            int idAreaActualReclamo = Integer.parseInt(tbSeguimientoRecursoApelacion.getIdAreaSiguienteT());
            if (idArea != idAreaActualReclamo) {
                throw new ExceptionReclamos("La apelacion num. " + numApelacion + " no puede ser atendido por esta area, ACTUALMENTE SE ENCUENTRA EN ÁREA " + Parametro.getArea(String.valueOf(idAreaActualReclamo)).getDescripcion() + ".");
            }
            if (Parametro.IdEstadoApelacion_ATENDIDO.compare(tbRecursoApelacion.getIdEstadoApelacionT())) {
                throw new ExceptionReclamos("Apelacion N° " + numApelacion + " ya termino el proceso");
            }
            if (!Parametro.IdEstadoApelacion_ATENDIDO.compare(tbRecursoApelacion.getIdEstadoApelacionT())){ //|| Parametro.IdEstadoApelacion_RECEPCIONADO.compare(tbRecursoApelacion.getIdEstadoApelacionT()) || Parametro.IdEstadoApelacion_RESUELTO_POR_SUNASS.compare(tbRecursoApelacion.getIdEstadoApelacionT())) {
                //TbSuministro tbSuministro = tbReclamo.get
                TbSuministro tbSuministro = tbReclamo.getTbSuministro();
                TbRecursoApelacionSolicitante as = tbRecursoApelacion.getTbRecursoApelacionSolicitante();
                String nombreCompleto = Funciones.getNombreCompleto(as.getNombres(), as.getApPaterno(), as.getApMaterno());
                String codCatastral = "";
                String direccion = "";
                String desReclamo = tbReclamo.getBreveDescripcion();
                if (tbSuministro != null) {
                    codCatastral = Funciones.generarCodigoCatastral(tbSuministro.getIdProvincia(), tbSuministro.getIdDistrito(), tbSuministro.getIdSector(), tbSuministro.getIdManzana(), tbSuministro.getLote(), tbSuministro.getSublote());
                    direccion = tbSuministro.getDireccionPredio();
                }
                ra = new ReclamoAtencion();
                ra.setNumReclamo(numApelacion);
                ra.setCodCatastral(codCatastral);
                ra.setNombreCliente(nombreCompleto);
                ra.setDireccion(direccion);
                ra.setDesReclamo(desReclamo);
            }
            else
                throw new ExceptionReclamos("LA APELACION N ° " + numApelacion + " YA SE ECUENTRA ATENDIDA.");
        } finally {
            Sesion.cerrarSession(s);
        }
        return ra;
    }    
    
    @Override
    public ReclamoAtencion buscarDatosApelacionParaDerivarASunass(Long numApelacion) {
        ReclamoAtencion ra = null;
        Session s = null;
        try {
            System.out.println("========= buscarDatosApelacionParaDerivarASunass"); 
            s = Sesion.getSesionComercial();
            TbRecursoApelacion tbRecursoApelacion = tbRecursoApelacionFacadeLocal.find(s, numApelacion);                       
            if (tbRecursoApelacion == null) throw new ExceptionReclamos("NO EXISTE RECURSO DE APELACION " + numApelacion);            
            TbReclamo tbReclamo=tbRecursoApelacion.getTbReclamo();
            if (Boolean.TRUE == tbReclamo.getFlagReclamoFinalizado()) throw new ExceptionComercial(tbReclamo.getObservacionFin());            
            servicioUsuario.verificarUsuarioProvDist(tbRecursoApelacion.getIdProvincia(),tbRecursoApelacion.getIdDistrito());
//            if (!Parametro.IdEstadoApelacion_RECEPCIONADO.compare(tbRecursoApelacion.getIdEstadoApelacionT()) && !Parametro.IdEstadoApelacion_EN_ATENCION.compare(tbRecursoApelacion.getIdEstadoApelacionT())) {
            if(tbRecursoApelacion.getIdUsuarioEnvioExpedienteSunass()!= null)
                throw new ExceptionReclamos("APELACION N° " + numApelacion + " YA TIENE REGISTRADO EL ENVÍO DE EXPEDIENTE A SUNASS.");
                // else throw new ExceptionReclamos("APELACION NUM. " + numApelacion + " NO PUEDE SER ENVIADA A SUNASS POR ENCONTRARSE "+Parametro.getEstadoApelacion(tbRecursoApelacion.getIdEstadoApelacionT()).getDescripcion());
            else{
                TbSuministro tbSuministro = tbReclamo.getTbSuministro();
                TbRecursoApelacionSolicitante as = tbRecursoApelacion.getTbRecursoApelacionSolicitante();
                String nombreCompleto = Funciones.getNombreCompleto(as.getNombres(), as.getApPaterno(), as.getApMaterno());
                String codCatastral = "";
                String direccion = "";
                String desReclamo = tbReclamo.getBreveDescripcion();
                if (tbSuministro != null) {
                    codCatastral = Funciones.generarCodigoCatastral(tbSuministro.getIdProvincia(), tbSuministro.getIdDistrito(), tbSuministro.getIdSector(), tbSuministro.getIdManzana(), tbSuministro.getLote(), tbSuministro.getSublote());
                    direccion = tbSuministro.getDireccionPredio();
                }else direccion = tbReclamo.getTbReclamoSolicitante().getDireccionPredio();
                ra = new ReclamoAtencion();
                ra.setNumReclamo(tbReclamo.getIdCorrReclamo());
                System.out.println("codCatastral: " + codCatastral);  
                ra.setCodCatastral(codCatastral);
                ra.setNombreCliente(nombreCompleto);
                ra.setDireccion(direccion);
                ra.setDesReclamo(desReclamo);
                ra.setNumInscripcion(tbSuministro == null ? null : tbSuministro.getNumInscripcion());
            }
        } finally {
            Sesion.cerrarSession(s);
        }
        return ra;
    }

    @Override
    public void registrarRecursoApelacion(TbRecursoApelacion tbRecursoApelacion, TbRecursoApelacionSolicitante tbRecursoApelacionSolicitante, List<TbRecursoApelacionPruebas> listaTbRecursoApelacionPruebases, TbReclamosResolucionesExtemporaneas tbReclamosResolucionesExtemporaneas,TbOficioRemisionExpedienteASunass tbOficioRemisionExpedienteASunass) {
        Session s = null;
        Transaction tx = null;
        try {
            s = Sesion.getSesionComercial();
            tx = s.beginTransaction();
            tx.begin();
            TbReclamo tbReclamoTmp = tbRecursoApelacion.getTbReclamo();
            Long idCorrReclamo = tbReclamoTmp.getIdCorrReclamo();
            if (idCorrReclamo == null) throw new RuntimeException("NO EXISTE RECLAMO");            
            TbReclamo tbReclamo = tbReclamoFacadeLocal.find(s, idCorrReclamo);
            if (tbReclamo == null) throw new RuntimeException("RECLAMO " + idCorrReclamo + " NO ENCONTRADO");            
            String idEstadoReclamoT = tbReclamo.getIdEstadoReclamoT();
            if (!Parametro.IdEstadoReclamo_ATENDIDO.compare(idEstadoReclamoT) && !Parametro.IdEstadoReclamo_NEGOCIACION_RECLAMO_REALIZADA.compare(idEstadoReclamoT) && !Parametro.IdEstadoReclamo_NEGOCIACION_RECONSIDERACION_REALIZADA.compare(idEstadoReclamoT) )
                throw new RuntimeException("RECLAMO " + idCorrReclamo + " SE ENCUENTRA "+ Parametro.getEstadoReclamo(idEstadoReclamoT).getDescripcion());            
            tbReclamo.setIdEstadoReclamoT(Parametro.IdEstadoReclamo_APELACION.getVal());            
            String idUsuario = servicioUsuario.getDniUsuario();
            Calendar calendario = Calendar.getInstance();
            tbRecursoApelacion.setFechaSeguimientoUlt(calendario.getTime());
            tbRecursoApelacion.setNumSeguimientoUlt(0);
            //tbRecursoApelacion.setIdEstadoApelacionT(Parametro.IdEstadoApelacion_EN_ATENCION.getVal());//RECEPCIONADO CUADO FALTA ALGUN DOCUMENTO
            tbRecursoApelacion.setDniUsuario(idUsuario);
            tbRecursoApelacion.setFechaRecursoApelacion(calendario.getTime());
            tbRecursoApelacion.setHoraRecursoApelacion(calendario.getTime());
            tbRecursoApelacion.setNumInscripcion(tbReclamo.getTbSuministro() == null ? null : tbReclamo.getTbSuministro().getNumInscripcion());
            tbRecursoApelacion.setIdProvincia(tbReclamo.getIdProvinciaSuministro());
            tbRecursoApelacion.setIdDistrito(tbReclamo.getIdDistritoSuministro());            
            tbRecursoApelacion.setTbReclamo(tbReclamo);            
            List<TbRecursoApelacionPruebas> listaReconsideracionPruebases = new ArrayList<TbRecursoApelacionPruebas>();
            /*
             * LAS PRUEBAS DEL RECLAMO Y DEL RECURSO DE RECONSIDERACIÓN YA NO DEBEN REGISTRARSE COMO PRUEBAS EN EL RECURSO DE APELACIÓN.
             * EN EL RECURSO DE APELACIÓN VAN NUEVAS PRUEBAS.
            Collection<TbReclamoPruebas> tbReclamoPruebasCollection = tbReclamo.getTbReclamoPruebasCollection();
            for (TbReclamoPruebas tbReclamoPruebas : tbReclamoPruebasCollection) {
                TbRecursoApelacionPruebas tbRecursoApelacionPruebas = new TbRecursoApelacionPruebas();
                tbRecursoApelacionPruebas.setDescripcionPrueba(tbReclamoPruebas.getDescripcionPrueba());
                tbRecursoApelacionPruebas.setFlagNueva(Boolean.FALSE);
                listaReconsideracionPruebases.add(tbRecursoApelacionPruebas);
            }
            Collection<TbRecursoReconsideracion> tbRecursoReconsideracionCollection = tbReclamo.getTbRecursoReconsideracionCollection();
            for (TbRecursoReconsideracion tbRecursoReconsideracion : tbRecursoReconsideracionCollection) {
                Collection<TbRecursoReconsideracionPruebas> tbRecursoReconsideracionPruebasCollection = tbRecursoReconsideracion.getTbRecursoReconsideracionPruebasCollection();
                for (TbRecursoReconsideracionPruebas tbRecursoReconsideracionPruebas : tbRecursoReconsideracionPruebasCollection) {
                    if (tbRecursoReconsideracionPruebas.getFlagNueva()) {
                        TbRecursoApelacionPruebas tbRecursoApelacionPruebas = new TbRecursoApelacionPruebas();
                        tbRecursoApelacionPruebas.setDescripcionPrueba(tbRecursoReconsideracionPruebas.getDescripcionPrueba());
                        tbRecursoApelacionPruebas.setFlagNueva(Boolean.FALSE);
                        listaReconsideracionPruebases.add(tbRecursoApelacionPruebas);
                    }
                }
            }
            */
            listaReconsideracionPruebases.addAll(listaTbRecursoApelacionPruebases);            
            TbDistrito tbDistrito=tbDistritoFacadeLocal.find(s, new TbDistritoPK(tbRecursoApelacion.getIdProvincia(), (tbRecursoApelacion.getIdDistrito())));
            if(tbDistrito.getIdCorrZonal()==null) throw new ExceptionComercial("PARA GENERAR OFICIO DE RESPUESTA DEBE TENER ASIGNADO UN DISTRITO EN ESPECIFICO");
            Long numOficioRemision=consultaMACDAOLocal.obtenerCorrelativoDocumento(s, Parametro.opcCorrNumOficio_ZONAL.getVal(),tbDistrito.getIdCorrZonal(), new Fecha(calendario.getTime()).getAnio());
//             TbZonalJefe tbZonalJefe=(TbZonalJefe)s.createCriteria(TbZonalJefe.class)
//                                .add(Restrictions.eq("tbZonal.idCorrZonal", tbDistrito.getIdCorrZonal()))
//                                .add(Restrictions.eq("flagActivo", true)).uniqueResult();
//            if(tbZonalJefe == null){
//                throw new ExceptionComercial("NO HAY JEFE ZONAL PARA OBTENER CORRELATIVO DE  OFICIO REMISION");
//            } 
            tbOficioRemisionExpedienteASunass.setFechaRegistro(calendario.getTime());
            tbOficioRemisionExpedienteASunass.setOficioNumero(numOficioRemision);
            tbOficioRemisionExpedienteASunass.setOficioAnio(new Fecha(calendario.getTime()).getAnio());
            tbOficioRemisionExpedienteASunass.setTbRecursoApelacion(tbRecursoApelacion);
            tbOficioRemisionExpedienteASunass.setIdCorrZonal(tbDistrito.getIdCorrZonal());
            tbOficioRemisionExpedienteASunass.setDniUsuario(servicioUsuario.getDniUsuario());
            tbRecursoApelacionFacadeLocal.registrarRecursoApelacion(s, tbRecursoApelacion, tbRecursoApelacionSolicitante, listaReconsideracionPruebases, tbReclamosResolucionesExtemporaneas,tbOficioRemisionExpedienteASunass, tbReclamo);
            tx.commit();
        } catch (RuntimeException e) {
            verlog.warn("registrarRecurso de Apelacion,-------->" + e.getMessage());
            if (tx != null) {
                tx.rollback();//falta capturar excepcion unico_oficio_remision
            }
            throw e;
        } finally {
            Sesion.cerrarSession(s);
        }

    }

    @Override
    public TbSeguimientoRecursoApelacion derivarRecursoApelacion(DatosDerivarReclamo ddr) {
        Session s = null;
        TbSeguimientoRecursoApelacion tbSeguimientoRecursoApelacion = null;
        try {
            s = Sesion.getSesionComercial();
            TbRecursoApelacion tbRecursoApelacion = tbRecursoApelacionFacadeLocal.find(s, ddr.getNumApelacion());
            if (tbRecursoApelacion == null) throw new ExceptionComercial("RECURSO DE APELACION " + ddr.getNumApelacion()+ " NO EXISTE");            
            tbSeguimientoRecursoApelacion = new TbSeguimientoRecursoApelacion();
            tbSeguimientoRecursoApelacion.setFechaSeguimiento(Calendar.getInstance().getTime());
            tbSeguimientoRecursoApelacion.setFechaTareaRealizada(Fecha.getDate(ddr.getFechaTareaRealizada()));
            tbSeguimientoRecursoApelacion.setIdAreaActualT(ddr.getIdAreaActual());
            tbSeguimientoRecursoApelacion.setTareaAreaActual(ddr.getTareaRealizada());
            tbSeguimientoRecursoApelacion.setTareaAreaSiguiente(ddr.getTareaAreaSiguiente());
            tbSeguimientoRecursoApelacion.setIdAreaSiguienteT(ddr.getIdAreaSiguiente());
            tbSeguimientoRecursoApelacion.setIdUsuario(ddr.getIdusuario());
            tbRecursoApelacion.setIdEstadoApelacionT(Parametro.IdEstadoApelacion_EN_ATENCION.getVal());
            tbSeguimientoRecursoApelacion.setTbRecursoApelacion(tbRecursoApelacion);
            if (Parametro.IdArea_CLIENTE.compare(tbSeguimientoRecursoApelacion.getIdAreaSiguienteT())) tbRecursoApelacion.setIdEstadoApelacionT(Parametro.IdEstadoApelacion_ATENDIDO.getVal());            
            tbRecursoApelacionFacadeLocal.derivarRecursoApelacion(s, tbSeguimientoRecursoApelacion);
        } catch (ParseException ex) {
            verlog.warn("ERROR EN PARSEO DE FECHA");
        } finally {
            Sesion.cerrarSession(s);
        }
        return tbSeguimientoRecursoApelacion;
    }
    
    @Override
    public TbSeguimientoRecursoApelacion enviarRecursoApelacionASunass(DatosDerivarReclamo ddr) throws Exception {
        Session s = null;
        TbSeguimientoRecursoApelacion tbSeguimientoRecursoApelacion = null;
        Transaction tx = null;
        try {
            s = Sesion.getSesionComercial();
            tx = s.beginTransaction();
            tx.begin();
            TbRecursoApelacion tbRecursoApelacion = tbRecursoApelacionFacadeLocal.find(s, ddr.getNumApelacion());
            if (tbRecursoApelacion == null) throw new ExceptionComercial("RECURSO DE APELACION " + ddr.getNumApelacion()+ " NO EXISTE");            
            tbSeguimientoRecursoApelacion = new TbSeguimientoRecursoApelacion();
            tbSeguimientoRecursoApelacion.setFechaSeguimiento(Calendar.getInstance().getTime());
            tbSeguimientoRecursoApelacion.setFechaTareaRealizada(Fecha.getDate(ddr.getFechaTareaRealizada()));
            tbSeguimientoRecursoApelacion.setIdAreaActualT(ddr.getIdAreaActual());
            tbSeguimientoRecursoApelacion.setTareaAreaActual("ENVIO DE EXPEDIENTE A SUNASS DE APELACION N° "+tbRecursoApelacion.getIdCorrRecursoApelacion() + ", DE RECLAMO N° "+tbRecursoApelacion.getTbReclamo().getIdCorrReclamo());
            tbSeguimientoRecursoApelacion.setTareaAreaSiguiente(ddr.getTareaAreaSiguiente());
            tbSeguimientoRecursoApelacion.setIdAreaSiguienteT(ddr.getIdAreaSiguiente());
            tbSeguimientoRecursoApelacion.setIdUsuario(ddr.getIdusuario());
            tbRecursoApelacion.setIdEstadoApelacionT(Parametro.IdEstadoApelacion_REMITIDO_A_SUNASS.getVal());
            tbSeguimientoRecursoApelacion.setTbRecursoApelacion(tbRecursoApelacion);            
            s.save(tbSeguimientoRecursoApelacion);            
            tbRecursoApelacion.setNumSeguimientoUlt(tbSeguimientoRecursoApelacion.getIdCorrSeguimientoRecursoApelacion().intValue());
            tbRecursoApelacion.setFechaSeguimientoUlt(tbSeguimientoRecursoApelacion.getFechaSeguimiento());
            tbRecursoApelacion.setIdUsuarioEnvioExpedienteSunass(servicioUsuario.getDniUsuario());
            tbRecursoApelacion.setNombreUsuarioEnvioExpedienteSunass(servicioUsuario.getUsuarioLogueado());
            tbRecursoApelacion.setFechaEnvioExpedienteSunass(Fecha.getDate(ddr.getFechaTareaRealizada()));
            s.update(tbRecursoApelacion);            
            registrarComportamientoComercialEnvioRecursoApelacionASunass(s, tbRecursoApelacion);            
            tx.commit();
        } catch (Exception ex) {
            verlog.warn("enviarApelacionASunass Business -",ex);
            if (tx != null) {
                tx.rollback();
            }
            throw ex;
        } finally {
            if (s != null && s.isOpen()) {
                Sesion.cerrarSession(s);
            }            
        }
        return tbSeguimientoRecursoApelacion;
    }

    @Override
    public void notificarEnvioDeApelacionesASunass() throws Exception{        
        Session s=null;
        Integer idProvinciaUsuarioLogueado,idDistritoUsuarioLogueado,idProvinciaUsuario,idDistritoUsuario,numDias;
        String msj="";
        try{
            s=Sesion.getSesionComercial();
            idProvinciaUsuarioLogueado=Integer.parseInt(servicioUsuario.getUsuarioLogueadoProvincia());
            idDistritoUsuarioLogueado=Integer.parseInt(servicioUsuario.getUsuarioLogueadoDistrito());
            List<mac_TableBeanBinding_ApelacionesParaSunass> listApelaciones=apelacionDaoLocal.obtenerApelacionesParaSunass(s, idProvinciaUsuarioLogueado, idDistritoUsuarioLogueado);
            List<se_TableBeanBinding_UsuariosPorSistema> listaUsuarios = seguridadDelegate.listaUsuariosPorSistema(Parametro.IdArea_COMERCIALIZACION.getInt());
            List<TO_NotificacionBusqueda> listaNotificaciones;
            for(mac_TableBeanBinding_ApelacionesParaSunass ra:listApelaciones){
                msj="APELACION NUM "+ra.getNumApelacion();
                listaNotificaciones=administrarAlertasDAO.buscarNotificacionesIlikeMensaje(msj);
                numDias=Parametro.numDiasMaximoParaEnviarApelacionASunass.getInt()-ra.getDiasTranscurridos();
                if(listaNotificaciones!=null && listaNotificaciones.isEmpty()){
                    for(se_TableBeanBinding_UsuariosPorSistema usuario:listaUsuarios){
                        idProvinciaUsuario=usuario.getProvincia();
                        idDistritoUsuario=usuario.getDistrito();
                        if (idProvinciaUsuario == 0 || (idProvinciaUsuario == idProvinciaUsuarioLogueado && (idDistritoUsuario == 0 || idDistritoUsuario == idDistritoUsuarioLogueado))) {
                            obtenerMensajeParaNotificacionApelacion(numDias, ra.getNumApelacion());
                            administrarAlertasDAO.guardarNotificacion("99999999", usuario.getId_usuario(), msj); //USUARIO SISGECO
                        }
                    }
                }else{
                    for(TO_NotificacionBusqueda toNoti:listaNotificaciones){
                        administrarAlertasDAO.actualizarNotificacion(new TbNotificacionSistema(toNoti.getId(), obtenerMensajeParaNotificacionApelacion(numDias, ra.getNumApelacion())));
                    }
                }
            }
        }catch(RuntimeException ex){
            verlog.debug("notificarEnvioDeApelacionesASunass",ex);
        }catch(Exception _e){
            verlog.debug("notificarEnvioDeApelacionesASunass",_e);
        }finally {
            Sesion.cerrarSession(s);
        }
    }
    
    public String obtenerMensajeParaNotificacionApelacion(int numDias,Long numApelacion){
        verlog.debug("num dias ------>"+numDias);
          return numDias==0?"HOY SE VENCE EL PLAZO PARA ENVIAR EXPEDIENTE DE APELACION NUM "+numApelacion+" A SUNASS.":
                            (numDias>0?"FALTAN " +numDias+ " DIA(S) DE PLAZO PARA ENVIAR EXPEDIENTE DE APELACION NUM "+numApelacion+" A SUNASS.":
                                "HAN PASADO " +numDias*-1+ " DIA(S) DEL PLAZO PARA ENVIAR EXPEDIENTE DE APELACION NUM "+numApelacion+" A SUNASS.");
    }
    
    @Override
    public TO_SeguimientoReclamo buscarSeguimientoRecursoApelacion(long numApelacion) {
        Session s = null;
        TO_SeguimientoReclamo seguimientoReclamo = null;
        try {
            s = Sesion.getSesionComercial();
            TbRecursoApelacion tbRecursoApelacion = tbRecursoApelacionFacadeLocal.find(s, numApelacion);
            if (tbRecursoApelacion == null) throw new ExceptionComercial("APELACION " + numApelacion + " NO EXISTE");            
            TbSuministro tbSuministro = tbRecursoApelacion.getTbReclamo().getTbSuministro();
            TbRecursoApelacionSolicitante as = tbRecursoApelacion.getTbRecursoApelacionSolicitante();
            List<TO_RecorridoReclamo> listaRecorridoReclamos = getRecorridoReclamo(s, tbRecursoApelacion);
            String nombreCompleto = Funciones.getNombreCompleto(as.getNombres(), as.getApPaterno(), as.getApMaterno());

            seguimientoReclamo = new TO_SeguimientoReclamo();
            seguimientoReclamo.setIdCliente(as.getIdCliente());
            seguimientoReclamo.setCliente(nombreCompleto);
            seguimientoReclamo.setDireccion(tbSuministro != null ? tbSuministro.getDireccionPredio() : "");
            seguimientoReclamo.setLista(listaRecorridoReclamos);
            seguimientoReclamo.setFecha(new Fecha(tbRecursoApelacion.getFechaRecursoApelacion()).getFecha());
            seguimientoReclamo.setTipoDocReclamo(Parametro.IdTipoDocumentoReclamo_APELACION.toTO_ObjetoTipo());
            seguimientoReclamo.setNumDocReclamo(numApelacion);
            Calendar fecInicio=new GregorianCalendar();
            fecInicio.setTime(tbRecursoApelacion.getFechaRecursoApelacion());
            Calendar fecFin=Calendar.getInstance();
            seguimientoReclamo.setNumDiasTransc(Fecha.numeroDeDiasHabilesEntreFechas(fecInicio, fecFin));
            Parametro par=Parametro.getEstadoApelacion(tbRecursoApelacion.getIdEstadoApelacionT());
            seguimientoReclamo.setDesEstadoReclamo(par.getDescripcion());
            seguimientoReclamo.setNumInscripcion(tbSuministro != null ? tbSuministro.getNumInscripcion() : null);
        } finally {
            Sesion.cerrarSession(s);
        }
        return seguimientoReclamo;
    }

    private List<TO_RecorridoReclamo> getRecorridoReclamo(Session s, TbRecursoApelacion tbRecursoApelacion) {
        List<TO_RecorridoReclamo> listaRecorrido = null;
        List<TbSeguimientoRecursoApelacion> listaTbSeguimientoRecursoRecosideracions = new ArrayList<TbSeguimientoRecursoApelacion>(tbRecursoApelacion.getTbSeguimientoRecursoApelacionCollection());
        OrdenaListas.ordenarTbSeguimientoRecursoApelacion(listaTbSeguimientoRecursoRecosideracions, true);
        if (listaTbSeguimientoRecursoRecosideracions != null) {
            listaRecorrido = new ArrayList<TO_RecorridoReclamo>(listaTbSeguimientoRecursoRecosideracions.size());
            List<TbObjetoTipo> objetoTipos = servicioListas.getListaTipoAreaSolicitud();
            for (TbSeguimientoRecursoApelacion tbSeguimientoRecursoApelacion : listaTbSeguimientoRecursoRecosideracions) {
                String idUsuario=tbSeguimientoRecursoApelacion.getIdUsuario();
                TbUsuario tbUsuario = servicioUsuario.getUsuario(idUsuario);
//                        verlog.info("IdUsuario: " + idUsuario + " - TbUsuario: " + tbUsuario);
                        String desUsuario = "";
                        if (tbUsuario == null) {
                            if (idUsuario.equals(Parametro.idUsuarioSistema_USUARIO_SISTEMA_1.getVal()) || idUsuario.equals(Parametro.idUsuarioSistema_USUARIO_SISTEMA_2.getVal())) {
                                desUsuario = Parametro.idUsuarioSistema_USUARIO_SISTEMA_1.getDescripcion();
                            }
                        } else desUsuario = tbUsuario.getNombreCalculado();
                        
                TO_RecorridoReclamo recorrido = new TO_RecorridoReclamo();
                recorrido.setIdCorrSeguimientoReclamos(tbSeguimientoRecursoApelacion.getIdCorrSeguimientoRecursoApelacion().toString());
                recorrido.setFechaTareaRealizada(new Fecha(tbSeguimientoRecursoApelacion.getFechaTareaRealizada()).getFecha());
                recorrido.setIdAreaActualT(tbSeguimientoRecursoApelacion.getIdAreaActualT());
                recorrido.setTareaAreaActual(tbSeguimientoRecursoApelacion.getTareaAreaActual());
                recorrido.setIdAreaSiguienteT(tbSeguimientoRecursoApelacion.getIdAreaSiguienteT());
                recorrido.setTareaAreaSiguiente(tbSeguimientoRecursoApelacion.getTareaAreaSiguiente());
                recorrido.setFechaSeguimiento(new Fecha(tbSeguimientoRecursoApelacion.getFechaSeguimiento()).getFecha());
                recorrido.setIdUsuario(idUsuario);//
                recorrido.setDesUsuario(desUsuario);
                recorrido.setIdAreaActualTDesc(Listas.obtenerOT(objetoTipos, recorrido.getIdAreaActualT()).getDescripcion());
                recorrido.setIdAreaSiguienteTDesc(Listas.obtenerOT(objetoTipos, recorrido.getIdAreaSiguienteT()).getDescripcion());
                listaRecorrido.add(recorrido);
            }
        }
        return listaRecorrido;
    }
    
    private void registrarComportamientoComercialEnvioRecursoApelacionASunass(Session s, TbRecursoApelacion tbRecursoApelacion){
        // REGISTRANDO COMPORTAMIENTO COMERCIAL
        if(tbRecursoApelacion.getNumInscripcion() != null){
            TbComportamientoComercial comportamientoComercial = new TbComportamientoComercial();
            comportamientoComercial.setDescripcion("REGISTRO DE ENVÍO DE APELACIÓN A SUNASS DE RECLAMO N° " + tbRecursoApelacion.getTbReclamo().getIdCorrReclamo() + ", POR USUARIO " + servicioUsuario.getDniUsuario() + " - " + servicioUsuario.getUsuarioLogueado());
            comportamientoComercial.setFechaProceso(new Date());
            comportamientoComercial.setIdTipoAnexo(Parametro.IdAnexo_ENVIO_APELACION_SUNASS.getVal());
            comportamientoComercial.setNumAnexo("" + tbRecursoApelacion.getIdCorrRecursoApelacion());
            comportamientoComercial.setTbSuministro(tbRecursoApelacion.getTbReclamo().getTbSuministro());            
            s.save(comportamientoComercial);
        }
    }
    
    @Override
    public TbRecursoApelacionResolucionSunass buscarResolucionSunassByNumeroAnio(String numero, int anio){
       
       Session s = null;
        TbRecursoApelacionResolucionSunass tbRecursoApelacionResolucionSunass=null;
        try {
            s = Sesion.getSesionComercial();
            SQLQuery query_resolucion= s.createSQLQuery("SELECT * FROM tb_recurso_apelacion_resolucion_sunass WHERE rs_numero = '"+numero.trim()+"' AND rs_anio = '"+anio+"';")
                                    .addEntity(TbRecursoApelacionResolucionSunass.class);
            tbRecursoApelacionResolucionSunass = (TbRecursoApelacionResolucionSunass) query_resolucion.uniqueResult();
        } finally {
            Sesion.cerrarSession(s);
        }
       return tbRecursoApelacionResolucionSunass;
    }
    
    @Override
    public TbRecursoApelacionResolucionSunass buscarResolucionSunassByApelacion(long idCorrRecursoApelacion){
       Session s = null;
        TbRecursoApelacionResolucionSunass tbRecursoApelacionResolucionSunass=null;
        try {
            s = Sesion.getSesionComercial();
            SQLQuery query_resolucion= s.createSQLQuery("SELECT * FROM tb_recurso_apelacion_resolucion_sunass WHERE id_corr_recurso_apelacion= "+idCorrRecursoApelacion+";")
                                    .addEntity(TbRecursoApelacionResolucionSunass.class);
            tbRecursoApelacionResolucionSunass = (TbRecursoApelacionResolucionSunass) query_resolucion.uniqueResult();
        } finally {
            Sesion.cerrarSession(s);
        }
       return tbRecursoApelacionResolucionSunass;
    }
    
    @Override
    public TbRecursoApelacionResolucionSunass buscarResolucionSunassByReclamo(long idCorrReclamo){
       Session s = null;
        TbRecursoApelacionResolucionSunass tbRecursoApelacionResolucionSunass=null;
        try {
            s = Sesion.getSesionComercial();
            SQLQuery query_resolucion= s.createSQLQuery("SELECT rs.* FROM tb_recurso_apelacion_resolucion_sunass rs INNER JOIN tb_recurso_apelacion a ON a.id_corr_recurso_apelacion= rs.id_corr_recurso_apelacion WHERE a.id_corr_reclamo= "+idCorrReclamo+";")
                                    .addEntity(TbRecursoApelacionResolucionSunass.class);
            tbRecursoApelacionResolucionSunass = (TbRecursoApelacionResolucionSunass) query_resolucion.uniqueResult();
        } finally {
            Sesion.cerrarSession(s);
        }
       return tbRecursoApelacionResolucionSunass;
    }
    
}
