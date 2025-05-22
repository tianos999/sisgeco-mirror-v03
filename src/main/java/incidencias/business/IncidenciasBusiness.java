/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package incidencias.business;

import catastro.dao.AdministrarSuministroDAOLocal;
import comercial.dao.entity.TbIncidenciaFacadeLocal;
import comercial.dao.entity.TbSeguimientoIncidenciaFacadeLocal;
import comercial.dao.entity.TbTipoIncidenciaFacadeLocal;
import comercial.entity.TbComportamientoComercial;
import comercial.entity.TbIncidencia;
import comercial.entity.TbObjetoTipo;
import comercial.entity.TbSeguimientoIncidencia;
import comercial.entity.TbSuministro;
import comercial.entity.TbTipoIncidencia;
import comercial.helper.Constantes;
import comercial.helper.Parametro;
import comercial.helper.Sesion;
import exceptions.ExceptionComercial;
import exceptions.ExceptionReclamos;
import helper.Fecha;
import helper.Funciones;
import helper.OrdenaListas;
import incidencias.dao.IncidenciaDaoLocal;
import java.text.ParseException;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.GregorianCalendar;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.hibernate.Session;
import org.hibernate.Transaction;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import pojo.AccionIncidencia;
import pojo.DatosDerivarReclamo;
import pojo.Incidencia;
import pojo.ReclamoAtencion;
import pojo.mac_TableBeanBinding_Incidencia;
import seguridad.servicios.ServicioUsuario;
import servicio.Listas;
import servicio.PlantillaServicio;
import servicio.ServicioListas;
import sisgeco.mail.EnviaMail;
import sisgeco.seguridad.entity.TbUsuario;
import to.TO_RecorridoReclamo;
import to.TO_SeguimientoReclamo;

/**
 *
 * @author aandres
 */
public class IncidenciasBusiness implements IncidenciasBusinessLocal {

    @Autowired
    private TbTipoIncidenciaFacadeLocal tbTipoIncidenciaFacadeLocal;
    @Autowired
    private IncidenciaDaoLocal incidenciaDaoLocal;
    @Autowired
    private TbIncidenciaFacadeLocal tbIncidenciaFacadeLocal;
    @Autowired
    private TbSeguimientoIncidenciaFacadeLocal tbSeguimientoIncidenciaFacadeLocal;
    @Autowired
    private AdministrarSuministroDAOLocal administrarSuministroDAOLocal;
    @Autowired
    private ServicioUsuario servicioUsuario;
    @Autowired
    private ServicioListas servicioListas;
    @Autowired
    private EnviaMail mensajero;
    @Autowired
    private PlantillaServicio plantillaServicio;

    private static Logger verlog = LoggerFactory.getLogger(IncidenciasBusiness.class);

    @Override
    public List<TbTipoIncidencia> getListaIncidenciasPorTipo(String idTipoIncidenciaT) throws Exception {
        List<TbTipoIncidencia> lista = null;
        Session s = null;
        try {
            s = Sesion.getSesionComercial();
            lista = tbTipoIncidenciaFacadeLocal.getListaIncidenciasPorTipo(s, idTipoIncidenciaT);
        } catch (Exception e) {
            throw e;
        } finally {
            Sesion.cerrarSession(s);
        }
        return lista;
    }

    @Override
    public void registrarIncidencia(final TbIncidencia tbIncidencia) throws Exception {
        Transaction transaction = null;
        Session s = null;
        try {
            s = Sesion.getSesionComercial();
            transaction = s.beginTransaction();
            Date time = Calendar.getInstance().getTime();
            tbIncidencia.setFechaRegistroIncidencia(time);
            tbIncidencia.setFechaSeguimientoUlt(time);
            tbIncidencia.setNumSeguimientoUlt(0);
            incidenciaDaoLocal.registrarIncidencia(s, tbIncidencia);
            derivarIncidenciaDespuesDeRegistrar(s, tbIncidencia, tbIncidencia.getEmailSolicitante());            
            if(tbIncidencia.getTbSuministro() != null) registrarComportamientoComercialRegistroIncidencia(s, tbIncidencia); 
            //if(tbIncidencia.getEmailSolicitante()!= null && tbIncidencia.getEmailSolicitante().trim().length()>0) enviarIncidenciaPorEmail(tbIncidencia);
            enviarIncidenciaPorEmail(tbIncidencia);
            transaction.commit();
        } catch (Exception e) {
            if (transaction != null) transaction.rollback();            
            throw e;
        } finally {
            Sesion.cerrarSession(s);
        }
    }

    @Override
    public Incidencia buscarDatosIncidencia(long numIncidencia) throws Exception {
        Incidencia incidencia = null;
        TbIncidencia tbIncidencia;
        Session s = null;
        try {
            s = Sesion.getSesionComercial();
            tbIncidencia = tbIncidenciaFacadeLocal.find(s, numIncidencia);
            if (tbIncidencia == null) throw new ExceptionReclamos("NO EXISTE LA INCIDENCIA " + numIncidencia);            
//            if (!tbIncidencia.isFlagPendiente()) throw new ExceptionReclamos("ERROR: incidencia Num. " + numIncidencia + " ya termino el proceso");            
            incidencia = new Incidencia();
            incidencia.setNumIncidencia(numIncidencia);
            incidencia.setDesIncidencia(tbIncidencia.getDescripcionIncidencia());
        } finally {
            Sesion.cerrarSession(s);
        }
        return incidencia;
    }

    @Override
    public TbSeguimientoIncidencia registrarAccionIncidencia(AccionIncidencia accionIncidencia) throws Exception {
        Session s = null;
        TbSeguimientoIncidencia tbSeguimientoIncidencia = null;
        try {
            s = Sesion.getSesionComercial();
            TbIncidencia tbIncidencia = tbIncidenciaFacadeLocal.find(s, accionIncidencia.getNumIncidencia());
            if (tbIncidencia == null) throw new ExceptionComercial("LA INCIDENCIA " + accionIncidencia.getNumIncidencia() + " NO EXISTE");            
            tbSeguimientoIncidencia = new TbSeguimientoIncidencia();
            tbSeguimientoIncidencia.setFechaTareaRealizada(Fecha.getDate(accionIncidencia.getFechaAccionRealizada()));
            tbSeguimientoIncidencia.setTareaAreaActual(accionIncidencia.getAccionRealizada());
            tbSeguimientoIncidencia.setIdUsuario(accionIncidencia.getIdUsuario());
//            tbIncidencia.setFlagPendiente(!accionIncidencia.getIncidenciaSolucionada());
            tbSeguimientoIncidencia.setTbIncidencia(tbIncidencia);
            incidenciaDaoLocal.registrarAccionIncidencia(s, tbSeguimientoIncidencia);
        } catch (ParseException ex) {
            verlog.warn("ERROR EN PARSEO DE FECHA");
        } finally {
            Sesion.cerrarSession(s);
        }
        return tbSeguimientoIncidencia;
    }

    @Override
    public List<Incidencia> obtenerIncidenciasPorRangoFechas(Date fechaInicio, Date fechaFin) throws Exception {
        Session s = null;
        List<Incidencia> lista = null;
        try {
            s = Sesion.getSesionComercial();
            lista = incidenciaDaoLocal.obtenerIncidenciasPorRangoFechas(s, fechaInicio, fechaFin);
        } finally {
            Sesion.cerrarSession(s);
        }
        return lista;
    }

    @Override
    public List<TbSeguimientoIncidencia> getAccionesPorIncidencia(Long numIncidencia) throws Exception {
        Session s = null;
        List<TbSeguimientoIncidencia> lista = null;
        try {
            s = Sesion.getSesionComercial();
            lista = tbSeguimientoIncidenciaFacadeLocal.getAccionesPorIncidencia(s, numIncidencia);
        } finally {
            Sesion.cerrarSession(s);
        }
        return lista;
    }
    
    private void derivarIncidenciaDespuesDeRegistrar(Session s, TbIncidencia tbIncidencia, String emailSolicitante) {        
        
        String tareaActual = "SE REGISTRÓ INCIDENCIA N° " + tbIncidencia.getIdCorrIncidencia() + (emailSolicitante != null ? ". SE ENVIÓ NOTIFIACIÓN AL EMAIL DEL SOLICITANTE " + emailSolicitante: "") + ". DESCRIPCIÓN: " + tbIncidencia.getDescripcionIncidencia() + ".";
        TbSeguimientoIncidencia tbSeguimientoIncidencia = new TbSeguimientoIncidencia();
        tbSeguimientoIncidencia.setTbIncidencia(tbIncidencia);
        tbSeguimientoIncidencia.setFechaTareaRealizada(tbIncidencia.getFechaRegistroIncidencia());
        tbSeguimientoIncidencia.setIdAreaActualT(Parametro.IdArea_COMERCIALIZACION.getVal());        
        tbSeguimientoIncidencia.setTareaAreaActual(tareaActual);
        tbSeguimientoIncidencia.setIdAreaSiguienteT(Parametro.IdArea_COMERCIALIZACION.getVal());
        tbSeguimientoIncidencia.setTareaAreaSiguiente("EVALUAR INCIDENCIA.");
        tbSeguimientoIncidencia.setFechaSeguimiento(tbIncidencia.getFechaRegistroIncidencia());
        tbSeguimientoIncidencia.setIdUsuario(tbIncidencia.getIdUsuarioRegistro());
        s.save(tbSeguimientoIncidencia);       
        s.flush();
        tbIncidencia.setNumSeguimientoUlt(tbSeguimientoIncidencia.getIdCorrSeguimientoIncidencias().intValue());
        tbIncidencia.setFechaSeguimientoUlt(tbSeguimientoIncidencia.getFechaSeguimiento());
        s.update(tbSeguimientoIncidencia);
        s.flush();
    }
    
    private void registrarComportamientoComercialRegistroIncidencia(Session s, TbIncidencia tbIncidencia) {
        // REGISTRANDO COMPORTAMIENTO COMERCIAL
        TbComportamientoComercial comportamientoComercial = new TbComportamientoComercial();
        String email = tbIncidencia.getEmailSolicitante()!= null ? "":" Y NOTIFICACIÓN AL EMAIL " + tbIncidencia.getEmailSolicitante();
        Parametro parametroUsuarioAppGiz = Parametro.idUsuarioSistema_USUARIO_APP_GIZ;
        if (parametroUsuarioAppGiz.getVal().equals(tbIncidencia.getIdUsuarioRegistro())) comportamientoComercial.setDescripcion("REGISTRO DE INCIDENCIA N° " + tbIncidencia.getIdCorrIncidencia() + email +" POR USUARIO " + parametroUsuarioAppGiz.getVal() + " - " + parametroUsuarioAppGiz.getDescripcion());
        else  comportamientoComercial.setDescripcion("REGISTRO DE INCIDENCIA N° " + tbIncidencia.getIdCorrIncidencia() + email + " POR USUARIO " + servicioUsuario.getDniUsuario() + " - " + servicioUsuario.getUsuarioLogueado());        
        comportamientoComercial.setFechaProceso(tbIncidencia.getFechaRegistroIncidencia());
        comportamientoComercial.setIdTipoAnexo(Parametro.IdAnexo_PROBLEMA.getVal());
        comportamientoComercial.setNumAnexo("" + tbIncidencia.getIdCorrIncidencia());
        TbSuministro tbSuministro = (TbSuministro) s.getNamedQuery("TbSuministro.findByNumInscripcion").setLong("numInscripcion", tbIncidencia.getTbSuministro().getNumInscripcion()).uniqueResult();
        comportamientoComercial.setTbSuministro(tbSuministro);
        s.save(comportamientoComercial);
    }
    
    @Override //METODO COPIADO DE buscarDatosProblemaParaDerivar (ProblemaBusiness.java)
    public ReclamoAtencion buscarDatosIncidenciaParaDerivar(int idArea, long numIncidencia) {        
        ReclamoAtencion rs = null;
        TbIncidencia tbIncidencia = null;
        Session s = null;
        try {
            System.out.println("buscarDatosIncidenciaParaDerivar_2");            
            s = Sesion.getSesionComercial();
            tbIncidencia = tbIncidenciaFacadeLocal.find(s, numIncidencia);
            int idAreaActualIncidencia;
            if (tbIncidencia == null) throw new ExceptionReclamos("NO EXISTE INCIDENCIA " + numIncidencia);            
            long numSeguimientoUlt = tbIncidencia.getNumSeguimientoUlt();
            TbSeguimientoIncidencia tbSeguimientoIncidencia = tbSeguimientoIncidenciaFacadeLocal.find(s, numSeguimientoUlt);
            idAreaActualIncidencia = Integer.parseInt(tbSeguimientoIncidencia.getIdAreaSiguienteT());
            if (idArea != idAreaActualIncidencia) throw new ExceptionReclamos("La incidencia N° " + numIncidencia + " no puede ser atendido por esta area");            
            if (!tbIncidencia.getFlagPendiente()) throw new ExceptionReclamos("La incidencia N° " + numIncidencia + " ya termino el proceso");            
            if (tbIncidencia.getFlagPendiente()) {
                TbSuministro tbSuministro = null;                
                if (tbIncidencia.getTbSuministro() != null) tbSuministro = administrarSuministroDAOLocal.buscarSuministro_L(s, tbIncidencia.getTbSuministro().getNumInscripcion());                                
                String nombreCompletoSolicitante = tbIncidencia.getNombreCompletoSolicitante();
                String codCatastral = "", direccion = "";
                String desIncidencia = tbIncidencia.getTbTipoIncidencia().getDescripcion();
                if (tbSuministro != null) {
                    codCatastral = Funciones.generarCodigoCatastral(tbSuministro.getIdProvincia(), tbSuministro.getIdDistrito(), tbSuministro.getIdSector(), tbSuministro.getIdManzana(), tbSuministro.getLote(), tbSuministro.getSublote());
                    direccion = tbSuministro.getDireccionPredio();
                }
                rs = new ReclamoAtencion();
                rs.setNumReclamo(numIncidencia);
                rs.setCodCatastral(codCatastral);
                rs.setNombreCliente(nombreCompletoSolicitante);
                rs.setDireccion(direccion);
                rs.setDesReclamo(desIncidencia);
            }
        } finally {
            Sesion.cerrarSession(s);
        }
        return rs;
    }
    
    @Override
    public TbSeguimientoIncidencia derivarIncidencia(DatosDerivarReclamo ddr) throws Exception {
        Session s = null;
        TbSeguimientoIncidencia tbSeguimientoIncidencia = null;
        try {
            s = Sesion.getSesionComercial();
            TbIncidencia tbIncidencia = tbIncidenciaFacadeLocal.find(s, ddr.getNumReclamo());
            if (tbIncidencia == null) throw new ExceptionComercial("PROBLEMA " + ddr.getNumReclamo() + " NO EXISTE");            
            tbSeguimientoIncidencia = new TbSeguimientoIncidencia();
            tbSeguimientoIncidencia.setFechaSeguimiento(Calendar.getInstance().getTime());
            tbSeguimientoIncidencia.setFechaTareaRealizada(Fecha.getDate(ddr.getFechaTareaRealizada()));
            tbSeguimientoIncidencia.setIdAreaActualT(ddr.getIdAreaActual());
            tbSeguimientoIncidencia.setTareaAreaActual(ddr.getTareaRealizada());
            tbSeguimientoIncidencia.setTareaAreaSiguiente(ddr.getTareaAreaSiguiente());
            tbSeguimientoIncidencia.setIdAreaSiguienteT(ddr.getIdAreaSiguiente());
            tbSeguimientoIncidencia.setIdUsuario(ddr.getIdusuario());
            tbSeguimientoIncidencia.setTbIncidencia(tbIncidencia);
            if (Parametro.IdArea_CLIENTE.compare(tbSeguimientoIncidencia.getIdAreaSiguienteT())) {
                tbSeguimientoIncidencia.getTbIncidencia().setFlagPendiente(Boolean.FALSE);
                //se pasará atendido el problema solo cuando se de conformidad, si ya tiene conformidad y se pasará a a atendido el problema
                //if(tbIncidencia.getTbIncidenciaConformidad()!=null) tbSeguimientoIncidencia.getTbIncidencia().setFlagPendiente(Boolean.FALSE);
                //else throw new ExceptionComercial("UTILICE LA OPCIÓN: CONFORMIDAD A PROBLEMA, PARA PODER DAR COMO ATENDIDO AL PROBLEMA");
            }
            incidenciaDaoLocal.derivarIncidencia(s, tbSeguimientoIncidencia);
            //notificarDerivacionIncideciaUsuariosAreaDestino(tbIncidencia, tbSeguimientoIncidencia);
        } catch (ParseException ex) {
            verlog.warn("ERROR EN PARSEO DE FECHA");
        } finally {
            Sesion.cerrarSession(s);
        }
        return tbSeguimientoIncidencia;
    }
    //PLANTILLA buscarSeguimientoProblema
    @Override
    public TO_SeguimientoReclamo buscarSeguimientoIncidencia(long numIncidencia) {
        Session s = null;
        TO_SeguimientoReclamo seguimientoReclamo = null;
        try {
            s = Sesion.getSesionComercial();
            TbIncidencia tbIncidencia = tbIncidenciaFacadeLocal.find(s, numIncidencia);
            if (tbIncidencia == null) throw new ExceptionComercial("INCIDENCIA " + numIncidencia + " NO EXISTE");           
            TbSuministro tbSuministro = null;
            if (tbIncidencia.getTbSuministro()!=null) tbSuministro = administrarSuministroDAOLocal.buscarSuministro(s, tbIncidencia.getTbSuministro().getNumInscripcion());            

            TbTipoIncidencia tbTipoIncidencia = tbIncidencia.getTbTipoIncidencia();            
            List<TO_RecorridoReclamo> listaRecorridoReclamos = getRecorridoIncidencia(s, tbIncidencia);
            String nombreCompleto = tbIncidencia.getNombreCompletoSolicitante();

            seguimientoReclamo = new TO_SeguimientoReclamo();
            seguimientoReclamo.setIdCliente(tbIncidencia.getIdSolicitante());
            seguimientoReclamo.setCliente(nombreCompleto);
            if (tbSuministro != null) {
                seguimientoReclamo.setDireccion(tbSuministro.getDireccionPredio());
                seguimientoReclamo.setNumInscripcion(tbSuministro.getNumInscripcion());
            } else seguimientoReclamo.setDireccion(tbIncidencia.getDireccionSolicitante());            
            seguimientoReclamo.setLista(listaRecorridoReclamos);
            seguimientoReclamo.setFecha(new Fecha(tbIncidencia.getFechaRegistroIncidencia()).getFecha());
            seguimientoReclamo.setTipoDocReclamo(Parametro.IdTipoDocumentoReclamo_INCIDENCIA.toTO_ObjetoTipo());
            seguimientoReclamo.setNumDocReclamo(numIncidencia);
            seguimientoReclamo.setTipoProblema(tbTipoIncidencia.getDescripcion());
            Parametro par;
            /*
            if (tbTipoIncidencia.getFlagEsIncidencia()) {
                par = Parametro.getTipoDias(tbTipoIncidencia.getIdTipoDiasT1());
                seguimientoReclamo.setPlazoMaxAtencion(tbTipoIncidencia.getPlazoAtencionComoIncidencia() == null ? "" : "" + tbTipoIncidencia.getPlazoAtencionComoIncidencia() + " " + par.getDescripcion());
            } else {
                par = Parametro.getTipoDias(tbTipoIncidencia.getIdTipoDiasT2());
                seguimientoReclamo.setPlazoMaxAtencion((Integer) (tbTipoIncidencia.getPlazoAtencionComoReclamo()) == null ? "" : "" + tbTipoIncidencia.getPlazoAtencionComoReclamo() + " " + par.getDescripcion());
            }*/
            Calendar fecInicio = new GregorianCalendar();
            fecInicio.setTime(tbIncidencia.getFechaRegistroIncidencia());
            Calendar fecFin = Calendar.getInstance();
            /*if(tbIncidencia.getTbIncidenciaConformidad() != null) {
                Date fechaSolucionIncidencia = tbIncidencia.getTbIncidenciaConformidad().getFechaSolucionado();
                if(fechaSolucionIncidencia != null) fecFin.setTime(fechaSolucionIncidencia);                
            }*/            
            seguimientoReclamo.setNumDiasTransc(Fecha.numeroDeDiasCalendarioEntreFechas(fecInicio, fecFin));
            par = (tbIncidencia.getIdEstadoIncidenciaT()==null) ? Parametro.getEstadoBasicoIncidencia(tbIncidencia.getFlagPendiente() ? "1" : "0") : Parametro.getEstadoIncidencia(tbIncidencia.getIdEstadoIncidenciaT());
            seguimientoReclamo.setDesEstadoReclamo(par.getDescripcion());
        } finally {
            Sesion.cerrarSession(s);
        }
        return seguimientoReclamo;
    }
    
        private List<TO_RecorridoReclamo> getRecorridoIncidencia(Session s, TbIncidencia tbIncidencia) {
        List<TO_RecorridoReclamo> listaRecorrido = null;
        List<TbSeguimientoIncidencia> listaTbSeguimientoIncidencias = new ArrayList<TbSeguimientoIncidencia>(tbIncidencia.getTbSeguimientoIncidenciaCollection());
        OrdenaListas.ordenarTbSeguimientoIncidencias(listaTbSeguimientoIncidencias, true);
        if (listaTbSeguimientoIncidencias != null) {
            listaRecorrido = new ArrayList<TO_RecorridoReclamo>(listaTbSeguimientoIncidencias.size());
            List<TbObjetoTipo> objetoTipos = servicioListas.getListaTipoAreaSolicitud();
            for (TbSeguimientoIncidencia tbSeguimientoIncidencia : listaTbSeguimientoIncidencias) {
                String idUsuario=tbSeguimientoIncidencia.getIdUsuario();
                TbUsuario tbUsuario = servicioUsuario.getUsuario(idUsuario);
                String desUsuario = "";
                if (tbUsuario == null){
                    if (idUsuario.equals(Parametro.idUsuarioSistema_USUARIO_SISTEMA_1.getVal()) || idUsuario.equals(Parametro.idUsuarioSistema_USUARIO_SISTEMA_2.getVal())) desUsuario = Parametro.idUsuarioSistema_USUARIO_SISTEMA_1.getDescripcion();                            
                } else desUsuario = tbUsuario.getNombreCalculado();
                TO_RecorridoReclamo recorrido = new TO_RecorridoReclamo();
                recorrido.setIdCorrSeguimientoReclamos(tbSeguimientoIncidencia.getIdCorrSeguimientoIncidencias().toString());
                recorrido.setFechaTareaRealizada(new Fecha(tbSeguimientoIncidencia.getFechaTareaRealizada()).getFecha());
                recorrido.setIdAreaActualT(tbSeguimientoIncidencia.getIdAreaActualT());
                recorrido.setTareaAreaActual(tbSeguimientoIncidencia.getTareaAreaActual());
                recorrido.setIdAreaSiguienteT(tbSeguimientoIncidencia.getIdAreaSiguienteT());
                recorrido.setTareaAreaSiguiente(tbSeguimientoIncidencia.getTareaAreaSiguiente());
                recorrido.setFechaSeguimiento(new Fecha(tbSeguimientoIncidencia.getFechaSeguimiento()).getFecha());
                recorrido.setIdUsuario(idUsuario);
                recorrido.setDesUsuario(desUsuario);
                recorrido.setIdAreaActualTDesc(Listas.obtenerOT(objetoTipos, recorrido.getIdAreaActualT()).getDescripcion());
                recorrido.setIdAreaSiguienteTDesc(Listas.obtenerOT(objetoTipos, recorrido.getIdAreaSiguienteT()).getDescripcion());
                listaRecorrido.add(recorrido);
            }
        }
        return listaRecorrido;
    }
        
    private void enviarIncidenciaPorEmail(TbIncidencia tbIncidencia) throws Exception{        
        Map<String, Object> parametrosEmail = new HashMap<String, Object>();        
        String desTipoIncidencia, descProvincia, descDistrito, desNumInscripcion;        
        try {
            desTipoIncidencia = tbIncidencia.getTbTipoIncidencia().getDescripcion();
            descProvincia = tbIncidencia.getIdProvincia() == null ? "" : servicioUsuario.getDescripcionProvincia(tbIncidencia.getIdProvincia());
            descDistrito = tbIncidencia.getIdDistrito() == null ? "" : servicioUsuario.getDescripcionDistrito(tbIncidencia.getIdProvincia(), tbIncidencia.getIdDistrito());        
            desNumInscripcion = tbIncidencia.getTbSuministro() == null ? "":" DEL SUMINISTRO N° " + tbIncidencia.getTbSuministro().getNumInscripcion();                

            parametrosEmail.put("MENSAJE", Constantes.IN_MENSAJE_CUERPO_EMAIL_REGISTRO + tbIncidencia.getIdCorrIncidencia()+ Constantes.IN_MENSAJE_CUERPO_EMAIL_TIPO + "\""+ desTipoIncidencia + "\", "+ desNumInscripcion + (tbIncidencia.getIdProvincia() == null ? "" : " de ") + descProvincia + (tbIncidencia.getIdProvincia() == null ? "" : " - ") + descDistrito);
            parametrosEmail.put("SUB_MENSAJE", "Descripción de la incidencia: " + tbIncidencia.getDescripcionIncidencia());
            parametrosEmail.put("SUB_MENSAJE_2", "Direccion: " + tbIncidencia.getDireccionFormateada());
            parametrosEmail.put("FOTO", tbIncidencia.getUrl());
            parametrosEmail.put("ENLACE_GOOGLE_MAPS", tbIncidencia.getEnlaceGoogleMaps());
            parametrosEmail.put("OTRA_INCIDENCIA_BTN", false);

            String anexoTituloMensaje = tbIncidencia.getIdProvincia() == null ? "" : ("(" + Constantes.IN_CODIGO_PARA_CORREO + "/" + descProvincia + " - "+ descDistrito + ")");
            String mensaje = plantillaServicio.procesarPlantilla(Constantes.PLANTILLA_RESPUESTA_REGISTRO_INCIDENCIA, parametrosEmail);            
            String tituloEmailASolicitante = Constantes.IN_TITULO_EMAIL_SOLICITANTE + tbIncidencia.getIdCorrIncidencia();
            String tituloEmailAMac = tituloEmailASolicitante + " "+ anexoTituloMensaje;
            String emailZonal = tbIncidencia.getIdProvincia() == null ? "" : servicioUsuario.getEmailZonal(tbIncidencia.getIdProvincia());
            String passwordZonal = tbIncidencia.getIdProvincia() == null ? "" : servicioUsuario.getPasswordEmailZonal(tbIncidencia.getIdProvincia());

            if(emailZonal.length()> 0 && tbIncidencia.getEmailSolicitante() != null) if (!mensajero.sendEmailDesdeNuevoCorreo(emailZonal, passwordZonal, tbIncidencia.getEmailSolicitante().trim(), tituloEmailASolicitante, mensaje, null, null, null, null)) throw new ExceptionComercial("OCURRIÓ UN PROBLEMA AL ENVIAR CORREO");
            if(emailZonal.length()> 0) if (!mensajero.sendEmailDesdeNuevoCorreo(emailZonal, passwordZonal, Constantes.CORREO_TEST_PK, tituloEmailAMac, mensaje, null, null, null, null)) throw new ExceptionComercial("OCURRIÓ UN PROBLEMA AL ENVIAR CORREO");            

        } catch (Exception ex) {
            System.out.println("Exception_enviarIncidenciaPorEmail: " + ex.toString());            
            throw ex;        
        }                
    }
    
    @Override
    public List<mac_TableBeanBinding_Incidencia> buscarIncidencia(Integer idProvincia, Integer idDistrito, String idEstadoAtencion){
        Session s = null;
        List<mac_TableBeanBinding_Incidencia> listaIncidencia = new ArrayList<mac_TableBeanBinding_Incidencia>();
        try {
            s = Sesion.getSesionComercial();
            listaIncidencia = incidenciaDaoLocal.buscarIncidencia(s, idProvincia, idDistrito, idEstadoAtencion);
        } finally {
            Sesion.cerrarSession(s);
        }
        return listaIncidencia;
    }
    
    @Override
    public TbTipoIncidencia buscarTbTipoIncidencia(Integer idCorrTipoIncidencia) {
        Session s = null;
        TbTipoIncidencia tbTipoIncidencia;
        try {
            s = Sesion.getSesionComercial();
            tbTipoIncidencia = (TbTipoIncidencia) s.get(TbTipoIncidencia.class, idCorrTipoIncidencia);
        } finally {
            Sesion.cerrarSession(s);
        }
        return tbTipoIncidencia;
    }
}
