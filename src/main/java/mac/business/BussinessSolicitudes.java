/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package mac.business;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Collection;
import java.util.Collections;
import java.util.Comparator;
import java.util.Date;
import java.util.GregorianCalendar;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;

import org.hibernate.Session;
import org.hibernate.Transaction;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.util.StringUtils;

import cas.dao.RegistrarAccionesDAOLocal;
import catastro.business.BussinessSuministroLocal;
import catastro.dao.AdministrarFactibilidadDAOLocal;
import catastro.dao.AdministrarSuministroDAOLocal;
import comercial.dao.entity.TbDistritoFacadeLocal;
import comercial.dao.entity.TbServicioFacadeLocal;
import comercial.entity.TbAccion;
import comercial.entity.TbCargosSuministro;
import comercial.entity.TbCliente;
import comercial.entity.TbClienteOficinaVirtual;
import comercial.entity.TbComportamientoComercial;
import comercial.entity.TbConceptos;
import comercial.entity.TbContratoSuministro;
import comercial.entity.TbContratoSuministroPendiente;
import comercial.entity.TbCuentaCorriente;
import comercial.entity.TbCuentaCorrienteDetalle;
import comercial.entity.TbDistrito;
import comercial.entity.TbDistritoPK;
import comercial.entity.TbFactibilidad;
import comercial.entity.TbFactibilidadEspeciales;
import comercial.entity.TbFactibilidadUu;
import comercial.entity.TbInformeTecnicoOperacional;
import comercial.entity.TbMedidor;
import comercial.entity.TbMedidoresRobados;
import comercial.entity.TbObjetoTipo;
import comercial.entity.TbOficinaRecaudacion;
import comercial.entity.TbOficioRpta;
import comercial.entity.TbOficioRptaDetalleServicios;
import comercial.entity.TbOficioRptaPK;
import comercial.entity.TbPredio;
import comercial.entity.TbPredioDireccion;
import comercial.entity.TbReciboColateral;
import comercial.entity.TbSeguimientoSolicitudServicio;
import comercial.entity.TbServicio;
import comercial.entity.TbSolicitudDatosComplementarios;
import comercial.entity.TbSolicitudDatosComplementariosPK;
import comercial.entity.TbSolicitudDocumentosAdjuntos;
import comercial.entity.TbSolicitudServicio;
import comercial.entity.TbSolicitudServicioConvenio;
import comercial.entity.TbSolicitudServicioFactibilidad;
import comercial.entity.TbSolicitudServicioImpugnacion;
import comercial.entity.TbSolicitudServicioReclamo;
import comercial.entity.TbSolicitudServicioReclamoDocumentosAdjuntos;
import comercial.entity.TbSolicitudServicioReclamoRecibos;
import comercial.entity.TbSolicitudServicioWeb;
import comercial.entity.TbSolicitudServiciosSolicitados;
import comercial.entity.TbSolicitudServiciosSolicitadosPK;
import comercial.entity.TbSuministro;
import comercial.entity.TbSuministroTitular;
import comercial.entity.TbZonalCartas;
import comercial.helper.Constantes;
import comercial.helper.Parametro;
import comercial.helper.Sesion;
import controlmedidores.dao.AdministrarMedidorDAOLocal;
import exceptions.ExceptionAdministrarSolicitudes;
import exceptions.ExceptionComercial;
import facturacion.dao.AdministrarTablasDAOLocal;
import helper.Fecha;
import helper.Funciones;
import helper.Plantillas;
import helper.Utiles_Convert_Entidad_TO;
import helperWeb.NombreTabla;
import mac.dao.AdministrarSolicitudesDAOLocal;
import mac.dao.ConsultaMACDAOLocal;
import mac.recurso.ObjetoRegistrarSolicitudServicio;
import pojo.DataSolicitudServicioWeb;
import pojo.DataSuministroClienteOficinaVirtual;
import pojo.DataSuministroEmpadronamientoCliente;
import pojo.MontosSuministro;
import pojo.ServicioSolicitado;
import pojo.SolicitudAtencion;
import pojo.ca_TableBeanBinding_SolicitudesPendientes;
import pojo.mac_TableBeanBinding_Consulta_Cuenta_Corriente_Cabecera;
import recaudacion.business.BusinessBeanBindingRecaudacionLocal;
import recaudacion.dao.AdministrarPagosLocal;
import reportes.beans.DatosAdjuntosSolicitud;
import seguridad.servicios.ServicioUsuario;
import servicio.Listas;
import servicio.ServicioDescObjetoTipo;
import servicio.ServicioListas;
import servicio.ServicioParametros;
import sisgeco.seguridad.entity.TbUsuario;
import to.TO_Cliente;
import to.TO_DocumentoAdjuntosSolicitud;
import to.TO_RecorridoSolicitud;
import to.TO_SolicitudServicioComprobante;
import to.TO_SolicitudServicioMin;
import to.TO_SolicitudServiciosSolicitados;
import to.TO_SuministroHeader;
import to.TO_TbSeguimientoSolicitud;

/**
 *
 * @author cesar
 */
public class BussinessSolicitudes implements BussinessSolicitudesLocal {

    private AdministrarSolicitudesDAOLocal administrarSolicitudesDAOLocal;
    private AdministrarFactibilidadDAOLocal administrarFactibilidadDAOLocal;
    @Autowired
    private ServicioParametros servicioParametros;
    @Autowired
    private ServicioUsuario servicioUsuario;
    @Autowired
    private ServicioListas servicioListas;
    @Autowired
    private ServicioDescObjetoTipo servicioDescObjetoTipo;
    @Autowired
    private AdministrarSuministroDAOLocal administrarSuministroDaoLocal;
    @Autowired
    private ConsultaMACDAOLocal consultaMACDAOLocal;
    @Autowired
    private TbDistritoFacadeLocal tbDistritoFacadeLocal;
    @Autowired
    private AdministrarMedidorDAOLocal administrarMedidorDAOLocal;
    @Autowired
    private BusinessBeanBindingRecaudacionLocal businessBeanBindingRecaudacionLocal;
    @Autowired
    private AdministrarSuministroDAOLocal administrarSuministroDAOLocal;
    @Autowired
    private BussinessSuministroLocal bussinessSuministroLocal;
    @Autowired
    private TbServicioFacadeLocal tbServicioFacadeLocal;
    @Autowired
    private AdministrarTablasDAOLocal administrarTablasDAOLocal;
    @Autowired
    private RegistroSolicitudesLocal registroSolicitudesLocal;
    @Autowired
    private RegistrarAccionesDAOLocal registrarAccionesDAOLocal;
    @Autowired
    private AdministrarPagosLocal administrarPagosLocal;
    private static Logger verlog = LoggerFactory.getLogger(BussinessSolicitudes.class);

    public AdministrarSolicitudesDAOLocal getAdministrarSolicitudesDAOLocal() {
        return administrarSolicitudesDAOLocal;
    }

    public void setAdministrarSolicitudesDAOLocal(AdministrarSolicitudesDAOLocal administrarSolicitudesDAOLocal) {
        this.administrarSolicitudesDAOLocal = administrarSolicitudesDAOLocal;
    }

    public AdministrarFactibilidadDAOLocal getAdministrarFactibilidadDAOLocal() {
        return administrarFactibilidadDAOLocal;
    }

    public void setAdministrarFactibilidadDAOLocal(AdministrarFactibilidadDAOLocal administrarFactibilidadDAOLocal) {
        this.administrarFactibilidadDAOLocal = administrarFactibilidadDAOLocal;
    }

    @Override
    public boolean derivarSolicitud(TbSeguimientoSolicitudServicio tbSeguimientoSolicitudServicio) throws Exception {
        Session s = null;
        try {
            s = Sesion.getSesionComercial();
            if (Parametro.IdArea_CLIENTE.compare(tbSeguimientoSolicitudServicio.getIdAreaSiguienteT())) tbSeguimientoSolicitudServicio.getTbSolicitudServicio().setIdEstadoAtencionT(Parametro.IdEstadoAtencionSolicitudT_ATENDIDO.getVal());            
            administrarSolicitudesDAOLocal.derivarSolicitud(s, tbSeguimientoSolicitudServicio);
        } catch (Exception e) {
            throw e;
        } finally {
            Sesion.cerrarSession(s);
        }
        return true;
    }

    @Override
    public List<TbSeguimientoSolicitudServicio> buscarRecorridoSolicitudes(Long numSolicitud) throws Exception {
        Session s = null;
        List<TbSeguimientoSolicitudServicio> lista = null;
        try {
            s = Sesion.getSesionComercial();
            lista = administrarSolicitudesDAOLocal.buscarRecorridoSolicitud(s, numSolicitud);
        } catch (Exception e) {
            throw e;
        } finally {
            Sesion.cerrarSession(s);
        }
        return lista;
    }

    @Override
    public TO_RecorridoSolicitud buscarRecorridoSolicitud(Long numSolicitud) throws Exception {
        Session s = null;
        TO_RecorridoSolicitud recorridoSolicitud = null;
        try {
            s = Sesion.getSesionComercial();
            List<TO_TbSeguimientoSolicitud> seguimientoSolicituds = new ArrayList<TO_TbSeguimientoSolicitud>();
            List<TbSeguimientoSolicitudServicio> seguimientoSolicitudServicios = new ArrayList<TbSeguimientoSolicitudServicio>();
            TbSolicitudServicio solicitudServicioDC = new TbSolicitudServicio();
            seguimientoSolicitudServicios = administrarSolicitudesDAOLocal.buscarRecorridoSolicitud(s, numSolicitud);
            verlog.debug("seguir " + seguimientoSolicitudServicios.toString());
            verlog.debug("seguir " + seguimientoSolicitudServicios.isEmpty());
            verlog.debug("seguir " + seguimientoSolicitudServicios.size());

            if (!seguimientoSolicitudServicios.isEmpty()) {
                TbSeguimientoSolicitudServicio tbSeguimientoSolicitudServicios = seguimientoSolicitudServicios.get(0);
                int idProvincia = tbSeguimientoSolicitudServicios.getTbSolicitudServicio().getIdProvincia();
                int idDistrito = tbSeguimientoSolicitudServicios.getTbSolicitudServicio().getIdDistrito();
                servicioUsuario.verificarUsuarioProvDist(idProvincia, idDistrito);

                solicitudServicioDC = administrarSolicitudesDAOLocal.buscarSolicitudServicio_DC(s, numSolicitud);
                if (solicitudServicioDC != null) {
                    recorridoSolicitud = new TO_RecorridoSolicitud();

                    Parametro estadoSolicitud = Parametro.getEstadoAtencionSolicitud(solicitudServicioDC.getIdEstadoAtencionT());
                    recorridoSolicitud.setEstadoSolicitud(estadoSolicitud.toTO_ObjetoTipo());
                    if (Parametro.IdEstadoAtencionSolicitudT_ATENDIDO.compare(solicitudServicioDC.getIdEstadoAtencionT())) {
                        Calendar fecInicio = new GregorianCalendar();
                        fecInicio.setTime(solicitudServicioDC.getFecha());
                        Calendar fecFin = new GregorianCalendar();
                        fecFin.setTime(solicitudServicioDC.getFechaSeguimientoUlt());
                        recorridoSolicitud.setNumDiasAtendido(Fecha.numeroDeDiasHabilesEntreFechas(fecInicio, fecFin));
                        recorridoSolicitud.setFechaAtencion(new Fecha(solicitudServicioDC.getFechaSeguimientoUlt()).getFecha());
                    }

                    List<TbSolicitudDatosComplementarios> complementarioses = (List<TbSolicitudDatosComplementarios>) solicitudServicioDC.getTbSolicitudDatosComplementariosCollection();
                    for (TbSolicitudDatosComplementarios temp : complementarioses) {
                        if (temp.getTbSolicitudDatosComplementariosPK().getIdTipoComplementoSolicitudT().equals(Parametro.IdTipoComplementoSolicitudT_SOLICITANTE.getVal())) {
                            recorridoSolicitud.setFechaSolicitud(new Fecha(temp.getTbSolicitudServicio().getFecha()).getFecha());
                            recorridoSolicitud.setCodigoCliente(temp.getCodigoCliente());
                            recorridoSolicitud.setDireccion(temp.getDireccion());
                            String nombreCompleto = Funciones.getNombreCompleto(temp.getNombre(), temp.getApellidoPaterno(), temp.getApellidoMaterno());
                            recorridoSolicitud.setNombreCliente(nombreCompleto);
                            break;
                        }
                    }
                    for (TbSeguimientoSolicitudServicio tbSeguimientoSolicitudServicio : seguimientoSolicitudServicios) {
                        String idUsuario = tbSeguimientoSolicitudServicio.getIdUsuario();
                        TbUsuario tbUsuario = servicioUsuario.getUsuario(idUsuario);
//                        verlog.info("IdUsuario: " + idUsuario + " - TbUsuario: " + tbUsuario);
                        String desUsuario = "";
                        if (tbUsuario == null) {
                            if (idUsuario.equals(Parametro.idUsuarioSistema_USUARIO_SISTEMA_1.getVal()) || idUsuario.equals(Parametro.idUsuarioSistema_USUARIO_SISTEMA_2.getVal())) {
                                desUsuario = Parametro.idUsuarioSistema_USUARIO_SISTEMA_1.getDescripcion();
                            }
                        } else {
                            desUsuario = tbUsuario.getNombreCalculado();
                        }

                        seguimientoSolicituds.add(new TO_TbSeguimientoSolicitud(
                                String.valueOf(tbSeguimientoSolicitudServicio.getNumSeguimiento()),
                                new Fecha(tbSeguimientoSolicitudServicio.getFechaTareaRealizada()).getFecha(),
                                String.valueOf(tbSeguimientoSolicitudServicio.getIdAreaActualT()), tbSeguimientoSolicitudServicio.getTareaAreaActual(),
                                String.valueOf(tbSeguimientoSolicitudServicio.getIdAreaSiguienteT()), tbSeguimientoSolicitudServicio.getTareaAreaSiguiente(),
                                new Fecha(tbSeguimientoSolicitudServicio.getFechaSeguimiento()).getFecha(), idUsuario,
                                (desUsuario)));
//                        verlog.info("seguimientoSolicituds: " + seguimientoSolicituds.toString());
                    }
                    List<TbObjetoTipo> objetoTipos = servicioListas.getListaTipoAreaSolicitud();
                    for (TO_TbSeguimientoSolicitud tbbsp : seguimientoSolicituds) {
                        TbObjetoTipo areaActual = Listas.obtenerOT(objetoTipos, tbbsp.getIdAreaActualT());
                        TbObjetoTipo areaSiguiente = Listas.obtenerOT(objetoTipos, tbbsp.getIdAreaSiguienteT());
                        if (areaActual != null) tbbsp.setIdAreaActualTDesc(areaActual.getDescripcion());                        
                        if (areaSiguiente != null) 
                            tbbsp.setIdAreaSiguienteTDesc(areaSiguiente.getDescripcion());                        
                    }
                    //Obteniendo el máximo de días de atención de Solicitud
                    List<TbSolicitudServiciosSolicitados> serviciosSolicitadoses = (List<TbSolicitudServiciosSolicitados>) solicitudServicioDC.getTbSolicitudServiciosSolicitadosCollection();
                    int maxDiaAtencion = -1;
                    for (TbSolicitudServiciosSolicitados tempServiciosSolicitados : serviciosSolicitadoses) {
                        TbServicio tbServicio = tempServiciosSolicitados.getTbServicio();
                        if (maxDiaAtencion <= tbServicio.getTiempoAtencion())
                            maxDiaAtencion = tbServicio.getTiempoAtencion();                        
                    }
                    Fecha fechaRegistroSolicitud = new Fecha(recorridoSolicitud.getFechaSolicitud());
                    String fechaVencimientoSolicitud = Funciones.obtenerFechaVencimientoSoloDíasHabiles(fechaRegistroSolicitud, maxDiaAtencion);
                    recorridoSolicitud.setFechaVencimientoSolicitud(fechaVencimientoSolicitud);
                    recorridoSolicitud.setListSeguimientoSolicitud(seguimientoSolicituds);
                    String desServicios = administrarSolicitudesDAOLocal.buscarServicios_SolicitudSep(s, numSolicitud);
                    recorridoSolicitud.setServicios(desServicios);
                    TbSuministro tbSuministro = solicitudServicioDC.getTbSuministro();
                    if (tbSuministro != null) recorridoSolicitud.setNumInscripcion(tbSuministro.getNumInscripcion());                    
                }
            }

        } catch (RuntimeException re) {
            verlog.warn(re.getMessage(), re);
            throw re;
        } finally {
            Sesion.cerrarSession(s);
        }
        return recorridoSolicitud;
    }

    @Override
    public List<ca_TableBeanBinding_SolicitudesPendientes> alertarSolicitudesPendientes(Long numSolicitud, String idAreaSig, int idProvincia, int idDistrito, String fechaInicial, String fechaFinal) throws Exception {
        Session s = null;
        List<ca_TableBeanBinding_SolicitudesPendientes> listaPendienteses = null;
        try {
            s = Sesion.getSesionComercial();
//            int idProvincia = Integer.parseInt(servicioUsuario.getUsuarioLogueadoProvincia());
//            int idDistrito = Integer.parseInt(servicioUsuario.getUsuarioLogueadoDistrito());
            idProvincia = (idProvincia == 0) ? -1 : idProvincia;
            idDistrito = (idDistrito == 0) ? -1 : idDistrito;
            List<TbObjetoTipo> ltd = servicioListas.getListaTipoAreaSolicitud();
            listaPendienteses = administrarSolicitudesDAOLocal.alertarSolicitudesPendientes(s, numSolicitud, idAreaSig, idProvincia, idDistrito, fechaInicial, fechaFinal);
            Date now = Calendar.getInstance().getTime();
            for (ca_TableBeanBinding_SolicitudesPendientes tableBeanBinding_SolicitudesPendientes : listaPendienteses) {
                TbObjetoTipo obtenerOT = Listas.obtenerOT(ltd, tableBeanBinding_SolicitudesPendientes.getIdAreaActualT());
                if (obtenerOT != null) {
                    tableBeanBinding_SolicitudesPendientes.setIdAreaActualTDesc(obtenerOT.getDescripcion());
                }
                TbObjetoTipo obtenerOT2 = Listas.obtenerOT(ltd, tableBeanBinding_SolicitudesPendientes.getIdAreaSiguienteT());
                if (obtenerOT2 != null) {
                    tableBeanBinding_SolicitudesPendientes.setIdAreaSiguienteTDesc(obtenerOT2.getDescripcion());
                }
                //verlog.debug("(new Fecha()).getDate(): "+(new Fecha()).getDate()+ "\n Date: "+ Calendar.getInstance().getTime() + "\n Tiempo restante: "+ tiempoAtencionRestante);                                 

                Fecha fechaRegistroSolicitud = new Fecha(Fecha.cambiarFormato(tableBeanBinding_SolicitudesPendientes.getFechaRegistro(), Fecha.DATE_FORMAT_BASIC_1, Fecha.DATE_FORMAT_BASIC_2));
                int tiempoAtencionCola = (int) Fecha.getDiff(now, fechaRegistroSolicitud.getDate(), Fecha.CHAR_DAY);
                tableBeanBinding_SolicitudesPendientes.setTiempoAtencionCola(tiempoAtencionCola);
                tableBeanBinding_SolicitudesPendientes.setTiempoAtencionCritico(Parametro.Tiempo_Atencion_Solicitud_Critico.getInt());
                int ta = tableBeanBinding_SolicitudesPendientes.getTiempoAtencion();
                int taco = tableBeanBinding_SolicitudesPendientes.getTiempoAtencionCola();
                int tacr = tableBeanBinding_SolicitudesPendientes.getTiempoAtencionCritico();
                int estadoTiempoAtencion = (taco > ta) ? 3 : (ta - taco <= tacr) ? 2 : 1;//1:normal, 2:por acabar, 3:acabado
                tableBeanBinding_SolicitudesPendientes.setEstadoTiempoAtencion(estadoTiempoAtencion);
                String fechaVencimientoSolicitud = Funciones.obtenerFechaVencimientoSoloDíasHabiles(fechaRegistroSolicitud, ta);
                tableBeanBinding_SolicitudesPendientes.setFechaVencimientoSolicitud(fechaVencimientoSolicitud);
                tableBeanBinding_SolicitudesPendientes.setFechaRegistro(fechaRegistroSolicitud.getFecha());
                Fecha fechaSeguimientoSolicitud = new Fecha(Fecha.cambiarFormato(tableBeanBinding_SolicitudesPendientes.getFechaSeguimiento(), Fecha.DATE_FORMAT_BASIC_1, Fecha.DATE_FORMAT_BASIC_2));
                tableBeanBinding_SolicitudesPendientes.setFechaSeguimiento(fechaSeguimientoSolicitud.getFecha());
            }

        } catch (NumberFormatException ne) {
            verlog.warn("alertarSolicitudesPendientes-------->" + ne.getMessage());
            throw ne;
        } catch (RuntimeException re) {
            verlog.warn("alertarSolicitudesPendientes-------->" + re.getMessage());
            throw re;
        } catch (Exception e) {
            verlog.warn("alertarSolicitudesPendientes-------->" + e.getMessage());
            throw e;
        } finally {
            Sesion.cerrarSession(s);
        }
        return listaPendienteses;
    }

    @Override
    public List<ca_TableBeanBinding_SolicitudesPendientes> alertarSolicitudesPendientes(String idAreaSig) throws Exception {
        int idProvincia = Integer.parseInt(servicioUsuario.getUsuarioLogueadoProvincia());
        int idDistrito = Integer.parseInt(servicioUsuario.getUsuarioLogueadoDistrito());
        return alertarSolicitudesPendientes(new Long(-1), idAreaSig, idProvincia, idDistrito, "", "");
    }

    @Override
    public TbSolicitudServicio buscarSolicitudServicio(long num_solicitud) throws Exception {
        Session s = null;
        TbSolicitudServicio tbSolicitudServicio = null;
        try {
            s = Sesion.getSesionComercial();
            tbSolicitudServicio = administrarSolicitudesDAOLocal.buscarSolicitudServicio(s, num_solicitud);
        } catch (Exception e) {
            throw e;
        } finally {
            Sesion.cerrarSession(s);
        }
        return tbSolicitudServicio;
    }

    @Override
    public TbSolicitudServicio buscarSolicitudServicio_DC(long num_solicitud) throws Exception {
        Session s = null;
        TbSolicitudServicio tbSolicitudServicio = null;
        try {
            s = Sesion.getSesionComercial();
            tbSolicitudServicio = administrarSolicitudesDAOLocal.buscarSolicitudServicio_DC(s, num_solicitud);
        } catch (Exception e) {
            throw e;
        } finally {
            Sesion.cerrarSession(s);
        }
        return tbSolicitudServicio;
    }
    
    @Override
    public TbSolicitudServicioReclamo buscarSolicitudServicioReclamo(long num_solicitud) throws Exception {
        Session s = null;
        TbSolicitudServicioReclamo tbSolicitudServicioReclamo = null;
        try {
            s = Sesion.getSesionComercial();
            tbSolicitudServicioReclamo = administrarSolicitudesDAOLocal.buscarSolicitudServicioReclamo(s, num_solicitud);
        } catch (Exception e) {
            throw e;
        } finally {
            Sesion.cerrarSession(s);
        }
        return tbSolicitudServicioReclamo;
    }
    
    @Override
    public void solicitudHabilitadaParaConvertirseReclamo(long num_solicitud_reclamo, String id_estado_atencion_t) throws Exception {
        Session s = null;
        try {
            s = Sesion.getSesionComercial();
            administrarSolicitudesDAOLocal.solicitudHabilitadaParaConvertirseReclamo(s, num_solicitud_reclamo, id_estado_atencion_t);
        } catch (Exception e) {
            throw e;
        } finally {
            Sesion.cerrarSession(s);
        }        
    }
    
    @Override
    public List<TbSolicitudServicioReclamoDocumentosAdjuntos> buscarSolicitudServicioReclamoDocumentosAdjuntos(long num_solicitud_reclamo) throws Exception {
        Session s = null;
        List<TbSolicitudServicioReclamoDocumentosAdjuntos> listaTbSolicitudServicioReclamoDocumentosAdjuntos = null;
        try {
            s = Sesion.getSesionComercial();
            listaTbSolicitudServicioReclamoDocumentosAdjuntos = administrarSolicitudesDAOLocal.buscarSolicitudServicioReclamoDocumentosAdjuntos(s, num_solicitud_reclamo);
        } catch (Exception e) {
            throw e;
        } finally {
            Sesion.cerrarSession(s);
        }
        return listaTbSolicitudServicioReclamoDocumentosAdjuntos;
    }
    
    @Override
    public List<TbSolicitudServicioReclamoRecibos> buscarSolicitudServicioReclamoRecibos(long num_solicitud_reclamo) throws Exception {
        Session s = null;
        List<TbSolicitudServicioReclamoRecibos> listaTbSolicitudServicioReclamoRecibos = null;
        try {
            s = Sesion.getSesionComercial();
            listaTbSolicitudServicioReclamoRecibos = administrarSolicitudesDAOLocal.buscarSolicitudServicioReclamoRecibos(s, num_solicitud_reclamo);
        } catch (Exception e) {
            throw e;
        } finally {
            Sesion.cerrarSession(s);
        }
        return listaTbSolicitudServicioReclamoRecibos;
    }

    @Override
    public TbSeguimientoSolicitudServicio buscarUltimoSeguimientoSolicitudServicio(long num_solicitud) throws Exception {
        Session s = null;
        TbSeguimientoSolicitudServicio tbSeguimientoSolicitudServicio = null;
        try {
            s = Sesion.getSesionComercial();
            tbSeguimientoSolicitudServicio = administrarSolicitudesDAOLocal.buscarUltimoSeguimientoSolicitudServicio(s, num_solicitud);
        } catch (Exception e) {
            throw e;
        } finally {
            Sesion.cerrarSession(s);
        }
        return tbSeguimientoSolicitudServicio;
    }

    @Override
    public int buscarIdAreaActual_Solicitud(long num_solicitud) throws ExceptionComercial, Exception {
        Session s = null;
        int num = -1;
        try {
            s = Sesion.getSesionComercial();
            num = administrarSolicitudesDAOLocal.buscarIdAreaActual_Solicitud(s, num_solicitud);
        } catch (Exception e) {
            throw e;
        } finally {
            Sesion.cerrarSession(s);
        }
        return num;
    }

    @Override
    public TO_DocumentoAdjuntosSolicitud buscarServicios_Solicitud(long num_solicitud) throws Exception {
        Session s = null;
        TO_DocumentoAdjuntosSolicitud todas = null;
        try {
            s = Sesion.getSesionComercial();
            TbSolicitudServicio tbSolicitudServicio = administrarSolicitudesDAOLocal.buscarSolicitudServicio(s, num_solicitud);
            if (tbSolicitudServicio == null) {
                throw new ExceptionComercial("SOLICITUD DE SERVICIO " + num_solicitud + " NO ENCONTRADA");
            } else if (Parametro.IdEstadoAtencionSolicitudT_ANULADO.compare(tbSolicitudServicio.getIdEstadoAtencionT())) {
                throw new ExceptionComercial("SOLICITUD DE SERVICIO " + num_solicitud + " SE ENCUENTRA ANULADA");
            }
            StringBuilder sb = new StringBuilder();
            Collection<TbSolicitudServiciosSolicitados> tbSolicitudServiciosSolicitadosCollection = tbSolicitudServicio.getTbSolicitudServiciosSolicitadosCollection();
            Collection<TbSolicitudDocumentosAdjuntos> tbSolicitudDocumentosAdjuntosCollection = tbSolicitudServicio.getTbSolicitudDocumentosAdjuntosCollection();
            Iterator<TbSolicitudServiciosSolicitados> iterator = tbSolicitudServiciosSolicitadosCollection.iterator();
            if (iterator.hasNext()) {
                TbSolicitudServiciosSolicitados tbSolicitudServiciosSolicitados = iterator.next();
                sb.append(tbSolicitudServiciosSolicitados.getTbServicio().getDescripcion());
                while (iterator.hasNext()) {
                    tbSolicitudServiciosSolicitados = iterator.next();
                    sb.append(", ");
                    sb.append(tbSolicitudServiciosSolicitados.getTbServicio().getDescripcion());
                }
            }

            List<DatosAdjuntosSolicitud> listaDatosAdjuntosSolicitud = Utiles_Convert_Entidad_TO.convierteListTbSolicitudDocumentosAdjuntos(tbSolicitudDocumentosAdjuntosCollection);

            todas = new TO_DocumentoAdjuntosSolicitud();
            todas.setNumSolicitud(num_solicitud);
            todas.setServiciosSolicitados(sb.toString());
            Parametro estadoAtencionSolicitud = Parametro.getEstadoAtencionSolicitud(tbSolicitudServicio.getIdEstadoAtencionT());
            todas.setEstadoSolicitud(estadoAtencionSolicitud.toTO_ObjetoTipo());
            todas.setListaDatosAdjuntosSolicitud(listaDatosAdjuntosSolicitud);
        } finally {
            Sesion.cerrarSession(s);
        }
        return todas;
    }

    @Override
    public TbServicio buscarServicio(int num_servicio) throws Exception {
        Session s = null;
        TbServicio tbServicio = null;
        try {
            s = Sesion.getSesionComercial();
            tbServicio = administrarSolicitudesDAOLocal.buscarServicio(s, num_servicio);
        } catch (Exception e) {
        } finally {
            Sesion.cerrarSession(s);
        }
        return tbServicio;
    }

    @Override
    public void actualizarServicio(TbServicio servicio) throws Exception {
        Session s = null;
        try {
            s = Sesion.getSesionComercial();
            administrarSolicitudesDAOLocal.actualizarServicio(s, servicio);
        } catch (Exception e) {
            throw new Exception("ERROR :No Pudo Actualizar El Servicio,Existen Campos Comprometidos con la Nueva Actualizaci?n");
        } finally {
            Sesion.cerrarSession(s);
        }
    }

    @Override
    public void buscarTodosServicios() throws Exception {
        Session s = null;
        try {
            s = Sesion.getSesionComercial();
            administrarSolicitudesDAOLocal.buscarTodosServicios(s);
        } catch (Exception e) {
        } finally {
            Sesion.cerrarSession(s);
        }

    }

    @Override
    public void registrarServicio(TbServicio servicio) throws Exception {
        Session s = null;
        try {
            s = Sesion.getSesionComercial();
            administrarSolicitudesDAOLocal.registrarServicio(s, servicio);
        } catch (Exception e) {
            throw new Exception("ERROR :No Pudo Registrar El Servicio " + e.getMessage());
        } finally {
            Sesion.cerrarSession(s);
        }
    }

    @Override
    public void eliminarServicio(TbServicio servicio) throws Exception {
        Session s = null;
        try {
            s = Sesion.getSesionComercial();
            administrarSolicitudesDAOLocal.eliminarServicio(s, servicio);
        } catch (Exception e) {
            throw new Exception("ERROR :No pudo eliminar el servicio, el servicio es usado en otras áreas ");
        } finally {
            Sesion.cerrarSession(s);
        }
    }

    @Override
    public boolean registrarOficioRespuestaFactibilidad(TbOficioRpta tbOficioRpta, List<TbOficioRptaDetalleServicios> listaOficioRptaDetalleServicios) throws Exception {
        long numFactibilidad = tbOficioRpta.getTbFactibilidad().getNumFactibilidad();
        Session s = null;
        boolean ban = false;
        Transaction transaccion = null;
        try {
            s = Sesion.getSesionComercial();
            transaccion = s.beginTransaction();
            TbFactibilidad tbFactibilidad = administrarFactibilidadDAOLocal.buscarFactibilidad(s, numFactibilidad);
            if (tbFactibilidad == null) {
                throw new NullPointerException("NO SE ENCONTRÓ FACTIBILIDAD");
            }
            if (tbFactibilidad.getTbSolicitudServicio() == null) {
                throw new NullPointerException("NO SE ENCONTRÓ SOLICITUD DE SERVCICIO");
            }
            //String asunto = (tbFactibilidad.getIdTipoServicioFactibleT().equals(Parametro.IdTipoServicioT_SIN_SERVICIO)) ? "SIN ASUNTO":"Instalacion de Conexion de " + servicioDescObjetoTipo.getDescObjeto(NombreTabla.tipo_servicio, tbFactibilidad.getIdTipoServicioFactibleT())  ;
            TbSolicitudServicio solicitudServicio = tbFactibilidad.getTbSolicitudServicio();
            String asunto;

            tbOficioRpta.setTbFactibilidad(tbFactibilidad);
            tbOficioRpta.setTbSolicitudServicio(tbFactibilidad.getTbSolicitudServicio());
            tbOficioRpta.setFlagGeneraContrato(false);//servira para derivar correctamente solicitudes que no generan colateral
            tbOficioRpta.setIdTipoOficioRespuestaT(Parametro.idTipoOficioRpta_OFICIO_SOLICITUD_FACTIBILIDAD.getVal());
            transaccion.begin();
            
            Long secuencia = ((Number) s.createNativeQuery("SELECT nextval('se_tb_oficio_rpta')", Long.class)
            	    .getSingleResult()).longValue();
            TbDistrito tbDistrito = tbDistritoFacadeLocal.find(s, new TbDistritoPK(tbFactibilidad.getTbSolicitudServicio().getIdProvincia(), tbFactibilidad.getTbSolicitudServicio().getIdDistrito()));
            if (tbDistrito.getIdCorrZonal() == null) {
                throw new ExceptionComercial("EL DISTRITO " + tbDistrito.getTbDistritoPK().getIdDistrito() + "-" + tbDistrito.getDescripcionDistrito()
                        + " NO PERTENECE A NINGUNA ZONAL");
            }
            Long numOficioLocal = consultaMACDAOLocal.obtenerCorrelativoDocumento(s, Parametro.opcCorrNumOficio_ZONAL.getVal(),
                    tbDistrito.getIdCorrZonal(), tbOficioRpta.getTbOficioRptaPK().getOficioAnio());
            tbOficioRpta.setOficioNumLocal(numOficioLocal);
            TbContratoSuministroPendiente tbContratoSuministroPendiente = null;
            Boolean tieneContratoPendiente = false;
            if (tbFactibilidad.getTipoFactibilidad() == Parametro.idTipoFactibilidad_SI_GENERA_PRESUPUESTO.getInt()) {
//                ***********
                if ((tbFactibilidad.getCoaguaResultadoFactibilidad() || tbFactibilidad.getCodesaResultadoFactibilidad())) {
                    tbContratoSuministroPendiente = new TbContratoSuministroPendiente();
                    tieneContratoPendiente = true;
                    tbContratoSuministroPendiente.setCuotaMensual(null);
                    tbContratoSuministroPendiente.setFlagPtoAgua(tbFactibilidad.getTbFactibilidadPredio().getFlagPuntoAgua());
                    tbContratoSuministroPendiente.setFondoGarantia(null);
                    tbContratoSuministroPendiente.setIdFormaPagoT(null);
                    tbContratoSuministroPendiente.setIdTipoDuracionContratoT(null);
                    tbContratoSuministroPendiente.setNumMeses(null);
                    TbFactibilidadEspeciales tbFactibilidadEspeciales = tbFactibilidad.getTbFactibilidadEspeciales();
                    if(tbFactibilidadEspeciales != null) {
                        if(!tbFactibilidadEspeciales.getFlagServicioTemporal()) {
                            tbContratoSuministroPendiente.setIdTipoDuracionContratoT(Parametro.IdDuracionContrato_PERMANENTE.getVal());
                        }else {
                            tbContratoSuministroPendiente.setIdTipoDuracionContratoT(Parametro.IdDuracionContrato_TEMPORAL.getVal());
                            for (TbFactibilidadUu tbFactibilidadUu : tbFactibilidad.getTbFactibilidadUuCollection()) {
                                if (tbFactibilidadUu.getDuracion() > 12) {
                                    tbContratoSuministroPendiente.setNumMeses(tbFactibilidadUu.getDuracion());
                                } else {
                                    tbContratoSuministroPendiente.setNumMeses(12);
                        }
                                break;
                    }
                        }
                    }
                    tbContratoSuministroPendiente.setInteres(null);
                    BigDecimal cant = BigDecimal.ZERO;

                    for (TbOficioRptaDetalleServicios r1 : listaOficioRptaDetalleServicios)
                        cant = cant.add(r1.getMontoSinIgv().multiply(BigDecimal.valueOf(r1.getCantidad())));
                    
                    tbContratoSuministroPendiente.setMonto(cant);
                    tbContratoSuministroPendiente.setNumCuotas(null);
                    tbContratoSuministroPendiente.setPenalidad(null);
                    tbContratoSuministroPendiente.setPlazo(null);
                    tbContratoSuministroPendiente.setNumSolicitud(tbFactibilidad.getTbSolicitudServicio().getNumSolicitud());

                    tbContratoSuministroPendiente.setFechaInicio(tbOficioRpta.getOficioFechaCreacion());
                    tbContratoSuministroPendiente.setIdDiametroConexionT(tbFactibilidad.getIdCoaguaDiametroT());
                    tbContratoSuministroPendiente.setIdDiametroDesagueT(tbFactibilidad.getIdCodesaDiametroT());
                    String tipoServicio = Parametro.IdTipoServicioT_SIN_SERVICIO.getVal();
                    if (tbFactibilidad.getCoaguaResultadoFactibilidad()) {
                        if (tbFactibilidad.getCodesaResultadoFactibilidad()) {
                            tipoServicio = Parametro.IdTipoServicioT_AGUA_Y_DESAGUE.getVal();
                        } else {
                            tipoServicio = Parametro.IdTipoServicioT_AGUA.getVal();
                        }
                    } else {
                        if (tbFactibilidad.getCodesaResultadoFactibilidad()) {
                            tipoServicio = Parametro.IdTipoServicioT_DESAGUE.getVal();
                        }
                    }
                    tbContratoSuministroPendiente.setIdTipoServicioT(tipoServicio);

                    String var_unidad = "";
                    int cant_unid_uso = 0;
                    for (TbFactibilidadUu factibilidadUu : tbFactibilidad.getTbFactibilidadUuCollection()) {
                        var_unidad = var_unidad + " " + factibilidadUu.getDescripcionUu() + ";";
                        cant_unid_uso++;
                    }
                    var_unidad = var_unidad.substring(0, var_unidad.lastIndexOf(";"));
                    tbContratoSuministroPendiente.setCantUnidadUso(cant_unid_uso);
                    tbContratoSuministroPendiente.setUnidadesUso(var_unidad);

                    if (solicitudServicio.getTbSuministro() == null) {//PROCEDIMIENDO PARA CREAR NUEVO SUMINSITRO
                        Long numInscripcionGenerado = ((Number) s.createNativeQuery("SELECT nextval('se_suministro')", Long.class)
                        	    .getSingleResult()).longValue();
                        
                        tbContratoSuministroPendiente.setNumInscripcion(numInscripcionGenerado);
                        verlog.debug("(solicitudServicio.getTbSuministro() == null)numInscripcionGenerado: " + numInscripcionGenerado);
                    } else {//TIENE SUMINISTRO
                        verlog.debug("(solicitudServicio.getTbSuministro() != null)numInscripcionExistente: " + solicitudServicio.getTbSuministro().getNumInscripcion());
                        tbContratoSuministroPendiente.setNumInscripcion(solicitudServicio.getTbSuministro().getNumInscripcion());
                        //AGREGAMOS COMPORTAMIENTO COMERCIAL
                        TbComportamientoComercial comportamientoComercial = new TbComportamientoComercial();
                        comportamientoComercial.setDescripcion("SE REGISTRÓ OFICIO DE RESPUESTA N° " + String.format("%04d", tbOficioRpta.getOficioNumLocal()) + "-" + tbOficioRpta.getTbOficioRptaPK().getOficioAnio() + " DE FACTIBILIDAD N° " + tbFactibilidad.getNumFactibilidad() + " POR USUARIO " + servicioUsuario.getDniUsuario() + " - " + servicioUsuario.getUsuarioLogueado());
                        comportamientoComercial.setFechaProceso(Calendar.getInstance().getTime());
                        comportamientoComercial.setIdTipoAnexo(Parametro.IdAnexo_OFICIO_RESPUESTA_FACTIBILIDAD.getVal());
                        comportamientoComercial.setNumAnexo(String.format("%04d", tbOficioRpta.getOficioNumLocal()) + "-" + tbOficioRpta.getTbOficioRptaPK().getOficioAnio());
                        comportamientoComercial.setTbSuministro(solicitudServicio.getTbSuministro());
                        comportamientoComercial.setIdUsuarioRegistro(servicioUsuario.getDniUsuario());
                        s.persist(comportamientoComercial);
                    }
                     
                    TbContratoSuministroPendiente tbContratoSuministroPendienteExistente =
                    	    s.createNamedQuery("TbContratoSuministroPendiente.findByNumInscripcion", TbContratoSuministroPendiente.class)
                    	     .setParameter("numInscripcion", tbContratoSuministroPendiente.getNumInscripcion())
                    	     .getSingleResult();
                    if (tbContratoSuministroPendienteExistente != null && tbContratoSuministroPendienteExistente.getTbOficioRpta() != null && Boolean.FALSE == tbContratoSuministroPendienteExistente.getTbOficioRpta().getFlagAnulado())//Contratos pendientes (puede sr de cambio de nombre) que no estan anulados
                        throw new ExceptionComercial("EL SUMINISTRO N° " + tbContratoSuministroPendiente.getNumInscripcion() + " TIENE PRECONTRATO PENDIENTE N°" + tbContratoSuministroPendienteExistente.getIdCorrNumContratoPendiente());
                    
                    if (tbContratoSuministroPendienteExistente != null && tbContratoSuministroPendienteExistente.getTbOficioRpta() != null && Boolean.TRUE == tbContratoSuministroPendienteExistente.getTbOficioRpta().getFlagAnulado()) {                        
                        //TbContratoSuministroPendiente tbContratoSuministroPendienteNuevo = (TbContratoSuministroPendiente) tbContratoSuministroPendienteExistente.clone();
                        //Cuando se anula un oficio ya se llena el campo observacion de tbContratoSuministroPendienteExistente
                        //tbContratoSuministroPendienteExistente.setObservacion("SE ANULÓ OFICIO DE RESPUESTA N° " + String.format("%04d", tbContratoSuministroPendienteExistente.getTbOficioRpta().getOficioNumLocal()) + "-" + tbContratoSuministroPendienteExistente.getTbOficioRpta().getTbOficioRptaPK().getOficioAnio() + " EL " + new SimpleDateFormat("dd/MM/yyyy hh:mm a").format(tbContratoSuministroPendienteExistente.getTbOficioRpta().getTbOficioRptaAnulacionAutorizada().getFechaAnulacion()));
                        tbContratoSuministroPendienteExistente.setNumInscripcionOld(tbContratoSuministroPendiente.getNumInscripcion());
                        tbContratoSuministroPendienteExistente.setNumInscripcion(-1L);
                        //tbContratoSuministroPendienteNuevo.setIdCorrNumContratoPendiente(null);
                        //tbContratoSuministroPendienteNuevo.setFechaInicio(Calendar.getInstance().getTime());                        
                        //tbContratoSuministroPendienteNuevo.setObservacion("SE GENERÓ A PARTIR DE PRECONTRATO PENDIENTE " + tbContratoSuministroPendienteExistente.getIdCorrNumContratoPendiente()+ " DE OFICIO DE RESPUESTA ANULADO N° " + String.format("%04d", tbContratoSuministroPendienteExistente.getTbOficioRpta().getOficioNumLocal()) + "-" + tbContratoSuministroPendienteExistente.getTbOficioRpta().getTbOficioRptaPK().getOficioAnio() + " EL " + new SimpleDateFormat("dd/MM/yyyy hh:mm a").format(tbContratoSuministroPendienteExistente.getTbOficioRpta().getTbOficioRptaAnulacionAutorizada().getFechaAnulacion()));                        
                        //tbContratoSuministroPendiente = (TbContratoSuministroPendiente) tbContratoSuministroPendienteNuevo.clone();
                        s.merge(tbContratoSuministroPendienteExistente);
                        s.flush();
                    }
                    s.persist(tbContratoSuministroPendiente);
                    //genera contrato si factibilidades son positivas
                    tbOficioRpta.setIdCorrNumContratoPendiente(tbContratoSuministroPendiente.getIdCorrNumContratoPendiente());
                    tbOficioRpta.setFlagGeneraContrato(true);
                    
                    asunto = "Instalación de conexión de " + servicioDescObjetoTipo.getDescObjeto(NombreTabla.tipo_servicio, tbFactibilidad.getIdTipoServicioFactibleT());
                } else {
                    asunto = "NEGATIVA DE FACTIBILIDAD DE ACCESO A LOS SERVICIOS";
                }
            } else {
                asunto = "CERTIFICADO DE FACTIBILIDAD DE " + servicioDescObjetoTipo.getDescObjeto(NombreTabla.tipo_servicio, solicitudServicio.getIdTipoServicioT());
            }
            tbOficioRpta.setOficioAsunto(asunto.toUpperCase());
            ban = registrarOficioRespuestaOfBusiness(s, tbOficioRpta, listaOficioRptaDetalleServicios, secuencia, tbDistrito, numOficioLocal);
            s.flush();
            if (tieneContratoPendiente) {
                tbContratoSuministroPendiente.setTbOficioRpta(tbOficioRpta);
                tbContratoSuministroPendiente.setOficioNumLocal(tbOficioRpta.getOficioNumLocal());
                s.merge(tbContratoSuministroPendiente);
            }
//          tbOficioRpta.setIdCorrNumContratoPendiente(tbContratoSuministroPendiente.getIdCorrNumContratoPendiente())
            transaccion.commit();        
        } catch (Exception e) {
            if (transaccion != null) {
                transaccion.rollback();//falta capturar exception unico_oficio_rpta
            }
            throw e;
        } finally {
            Sesion.cerrarSession(s);
        }
        return ban;
    }

    private boolean registrarOficioRespuestaOfBusiness(Session s, TbOficioRpta tbOficioRpta, List<TbOficioRptaDetalleServicios> listaOficioRptaDetalleServicios, Long secuencia, TbDistrito tbDistrito, Long numOficioLocal) throws RuntimeException {
        Boolean bandera;
        Long numCartaMunicipalidadRoturaPavimento;
        TbZonalCartas tbZonalCartas;
        TbSolicitudServicio tbSolicitudServicio;
        TbSolicitudDatosComplementarios tbSolicitudDatosComplementarios;
        Date now = Calendar.getInstance().getTime();
        try {
            tbOficioRpta.getTbOficioRptaPK().setOficioNumero(secuencia);
            tbSolicitudServicio = tbOficioRpta.getTbSolicitudServicio();

                if (tbOficioRpta.getFlagTieneServicioRoturaPavimento() != null && tbOficioRpta.getFlagTieneServicioRoturaPavimento()) {
                
                tbSolicitudDatosComplementarios =
                	    s.createNamedQuery("TbSolicitudDatosComplementarios.findByNumSolicitudIdTipoComplementoSolicitudT", 
                	    		TbSolicitudDatosComplementarios.class)
                	    .setParameter("numSolicitud", tbSolicitudServicio.getNumSolicitud())
                        .setParameter("idTipoComplementoSolicitudT", Parametro.IdTipoComplementoSolicitudT_SOLICITANTE.getVal())
                	     .getSingleResult();
                
                
                String apPaternoSolicitante = tbSolicitudDatosComplementarios.getApellidoPaterno() != null ? tbSolicitudDatosComplementarios.getApellidoPaterno() : "";
                String apMaternoSolicitante = tbSolicitudDatosComplementarios.getApellidoMaterno() != null ? tbSolicitudDatosComplementarios.getApellidoMaterno() : "";
                String nombreSolicitante = tbSolicitudDatosComplementarios.getNombre() != null ? tbSolicitudDatosComplementarios.getNombre() : "";
                String nombreCompletoSolicitante = apPaternoSolicitante + " " + apMaternoSolicitante + " " + nombreSolicitante;

                
                tbSolicitudDatosComplementarios =
                	    s.createNamedQuery("TbSolicitudDatosComplementarios.findByNumSolicitudIdTipoComplementoSolicitudT", 
                	    		TbSolicitudDatosComplementarios.class)
                	    .setParameter("numSolicitud", tbSolicitudServicio.getNumSolicitud())
                        .setParameter("idTipoComplementoSolicitudT", Parametro.IdTipoComplementoSolicitudT_PREDIO.getVal())
                	     .getSingleResult();
                
                String direccionPredio = tbSolicitudDatosComplementarios.getDireccion();
                Long numSuministro = tbSolicitudServicio.getTbSuministro() != null ? tbSolicitudServicio.getTbSuministro().getNumInscripcion() : null;
                numCartaMunicipalidadRoturaPavimento = consultaMACDAOLocal.obtenerCorrelativoDocumento(s, Parametro.opcCorrNumCarta_ZONAL.getVal(),
                        tbDistrito.getIdCorrZonal(), tbOficioRpta.getTbOficioRptaPK().getOficioAnio());
                tbZonalCartas = new TbZonalCartas();
                tbZonalCartas.setCartaNumero(numCartaMunicipalidadRoturaPavimento);
                tbZonalCartas.setCartaAnio(tbOficioRpta.getTbOficioRptaPK().getOficioAnio());
                tbZonalCartas.setIdCorrZonal(tbDistrito.getIdCorrZonal());
                tbZonalCartas.setFechaRegistro(now);
                tbZonalCartas.setIdUsuarioRegistro(this.servicioUsuario.getDniUsuario());
                tbZonalCartas.setNombreUsuarioRegistro(this.servicioUsuario.getUsuarioLogueado());
                tbZonalCartas.setCuerpoCarta(Plantillas.obtenerPlantillaCuerpoCartaMunicipalidadRoturaPavimento(nombreCompletoSolicitante, direccionPredio, numSuministro));
                tbZonalCartas.setIdProvincia(tbSolicitudServicio.getIdProvincia());
                tbZonalCartas.setIdDistrito(tbSolicitudServicio.getIdDistrito());
                tbZonalCartas.setOficioNumero(tbOficioRpta.getTbOficioRptaPK().getOficioNumero());
                s.persist(tbZonalCartas);
                tbOficioRpta.setCorrCartaMunicipalidadRoturaPavimento(numCartaMunicipalidadRoturaPavimento);
                //secuenciaCorrCartaMunicipalidadRoturaPavimento = Long.parseLong(s.createSQLQuery("SELECT nextval('se_corr_carta_municipalidad_rotura_pavimento')").uniqueResult().toString());
            }

            tbOficioRpta.setOficioNumLocal(numOficioLocal);
            tbOficioRpta.setIdCorrZonal(tbDistrito.getIdCorrZonal());
            tbOficioRpta.setIdUsuarioRegistro(servicioUsuario.getDniUsuario());
            tbOficioRpta.setNombreUsuarioRegistro(servicioUsuario.getUsuarioLogueado());
            s.persist(tbOficioRpta);
            if (listaOficioRptaDetalleServicios != null) {
                for (TbOficioRptaDetalleServicios temp : listaOficioRptaDetalleServicios) {
                    temp.setTbOficioRpta(tbOficioRpta);
                    s.persist(temp);
                }
            }
            s.flush();
            bandera = true;
        } catch (RuntimeException e) {
            verlog.warn("BussinessSolicitudes-------->" + e.getMessage());
            //e.printStackTrace();
            throw e;
        }
        return bandera;
    }

    @Override
    public TbReciboColateral getTbReciboColateralSolServ(ObjetoRegistrarSolicitudServicio orss) {
        TbSolicitudServicio tbSolicitudServicio = orss.getTbSolicitudServicio();
        Collection<TbSolicitudDatosComplementarios> tbSolicitudDatosComplementariosOrg = tbSolicitudServicio.getTbSolicitudDatosComplementariosCollection();
        tbSolicitudServicio.setTbSolicitudDatosComplementariosCollection(orss.getTbSolicitudDatosComplementarioses());
        TbReciboColateral tbReciboColateral = getTbReciboColateralSolServ(tbSolicitudServicio, orss.getTbSolicitudServiciosSolicitadoses());
        tbSolicitudServicio.setTbSolicitudDatosComplementariosCollection(tbSolicitudDatosComplementariosOrg);
        return tbReciboColateral;
    }

    private TbReciboColateral getTbReciboColateralSolServ(TbSolicitudServicio tbSolicitudServicio, List<TbSolicitudServiciosSolicitados> listaTbSolicitudServiciosSolicitados) {
        Calendar instance = Calendar.getInstance();
        TbReciboColateral tbReciboColateral = new TbReciboColateral();
        TbSolicitudDatosComplementarios solicitante = obtenerSolicitante(tbSolicitudServicio);
        TbSolicitudDatosComplementarios predio = obtenerPredio(tbSolicitudServicio);
        tbReciboColateral.setMontoPendiente(tbSolicitudServicio.getImporte());
        tbReciboColateral.setIgvUtilizado(servicioParametros.getIgv().toString());
        tbReciboColateral.setIgvCalculado(Funciones.productoIGV(tbSolicitudServicio.getImporte(), BigDecimal.valueOf(servicioParametros.getIgv())));
        tbReciboColateral.setTotalPendiente(tbSolicitudServicio.getTotal());
        tbReciboColateral.setFechaEmision(instance.getTime());
        tbReciboColateral.setFechaVencimiento(calcularFechaVencimientoColateral(instance.getTime(), listaTbSolicitudServiciosSolicitados));
        tbReciboColateral.setReccolSerie(servicioParametros.getSerie_recibo_colateral());
        tbReciboColateral.setReccolVerificacion(Parametro.codigoVerificacionReciboColateral.getVal());
        tbReciboColateral.setIdEstadoReciboT(Parametro.IdEstadoPagoRC_PENDIENTE.getInt());//PENDIENTE
        tbReciboColateral.setRedondeo(tbSolicitudServicio.getRedondeo());
        tbReciboColateral.setIdUsuarioGeneracion(servicioUsuario.getDniUsuario());
        tbReciboColateral.setIdProvincia(tbSolicitudServicio.getIdProvincia());
        tbReciboColateral.setIdDistrito(tbSolicitudServicio.getIdDistrito());
        tbReciboColateral.setIdCliente(solicitante.getCodigoCliente());
        tbReciboColateral.setNombreCompletoCliente(solicitante.getNombreCompletoCliente());
        tbReciboColateral.setIdTipoDocumentoT(solicitante.getIdTipoDocumentoT());
        tbReciboColateral.setDireccionCompleta(predio!=null?predio.getDireccion():solicitante.getDireccion());
        TbSuministro tbSuministro = tbSolicitudServicio.getTbSuministro();
        if (tbSuministro != null) {
            tbReciboColateral.setNumInscripcion(tbSuministro.getNumInscripcion());
        }
        tbReciboColateral.setIdAreaSiguienteT(tbSolicitudServicio.getIdAreaSiguienteT());
        return tbReciboColateral;
    }
    
    private Date calcularFechaVencimientoColateral(Date fechaActual, List<TbSolicitudServiciosSolicitados> listaTbSolicitudServiciosSolicitados) {
        Date fechaVencimiento = fechaActual;
        if(listaTbSolicitudServiciosSolicitados != null && !listaTbSolicitudServiciosSolicitados.isEmpty()) {
            for(TbSolicitudServiciosSolicitados tbSolicitudServiciosSolicitados : listaTbSolicitudServiciosSolicitados) {
                Parametro param = Parametro.getServicioFactibilidadDeServicios(String.valueOf(tbSolicitudServiciosSolicitados.getTbSolicitudServiciosSolicitadosPK().getNumServicio()));
                if(param != null) {
                    fechaVencimiento = Fecha.sumarDiasToFecha(fechaActual, 30);
                    break;
                }
            }
        }
        return fechaVencimiento;
    }
    
    private TbSolicitudDatosComplementarios obtenerSolicitante(TbSolicitudServicio tbSolicitudServicio) {
        Collection<TbSolicitudDatosComplementarios> datosComplementarioses = tbSolicitudServicio.getTbSolicitudDatosComplementariosCollection();
        for (TbSolicitudDatosComplementarios tbSolicitudDatosComplementarios : datosComplementarioses) {
            if (Parametro.IdTipoComplementoSolicitudT_SOLICITANTE.compare(tbSolicitudDatosComplementarios.getTbSolicitudDatosComplementariosPK().getIdTipoComplementoSolicitudT())) {
                return tbSolicitudDatosComplementarios;
            }
        }
        throw new ExceptionAdministrarSolicitudes("SOLICITANTE NO ENCONTRADO");
    }
    
    private TbSolicitudDatosComplementarios obtenerPredio(TbSolicitudServicio tbSolicitudServicio) {
        Collection<TbSolicitudDatosComplementarios> datosComplementarioses = tbSolicitudServicio.getTbSolicitudDatosComplementariosCollection();
        for (TbSolicitudDatosComplementarios tbSolicitudDatosComplementarios : datosComplementarioses) {
            if (Parametro.IdTipoComplementoSolicitudT_PREDIO.compare(tbSolicitudDatosComplementarios.getTbSolicitudDatosComplementariosPK().getIdTipoComplementoSolicitudT())) {
                return tbSolicitudDatosComplementarios;
            }
        }
        return null;
    }

//    private boolean generaReciboColateral(TbSolicitudServicio tbSolicitudServicio) {
//        return Parametro.IdEstadoAtencionSolicitudT_RECEPCIONADO.compare(tbSolicitudServicio.getIdEstadoAtencionT())
//                && tbSolicitudServicio.getIdEstadoPagoT() == Parametro.IdEstadoPagoSolicitudT_EMITIDA.getInt();
//    }
//    private boolean registrarSolicitudServiciosInicial(Session s, ObjetoRegistrarSolicitudServicio orss) throws Exception {
//        TbSolicitudServicio tbSolicitudServicio = orss.getTbSolicitudServicio();
//        tbSolicitudServicio.setIdAreaInicialT(Parametro.IdArea_COMERCIALIZACION.getVal());
//        evaluarSolicitud(s, orss);
//        TbReciboColateral tbReciboColateral = (generaReciboColateral(tbSolicitudServicio)) ? getTbReciboColateralSolServ(orss) : null;
//        boolean inserto = administrarSolicitudesDAOLocal.registrarSolicitudServicio(s, orss, tbReciboColateral, null);
//        if (inserto && tbSolicitudServicio.getTbSuministro() != null) {
//            registrarActividadComercial(s, orss);
//        }
//        return inserto;
//    }
//    private void registrarActividadComercial(Session s, ObjetoRegistrarSolicitudServicio objetoRegistrarSolicitudServicio) {
//        TbComportamientoComercial comportamientoComercial = new TbComportamientoComercial();
//        String descricpcion = "";
//        for (TbSolicitudServiciosSolicitados obj : objetoRegistrarSolicitudServicio.getTbSolicitudServiciosSolicitadoses()) {
//            TbServicio servicio = (TbServicio) s.createQuery("from TbServicio as o where o.numServicio=?").setInteger(0, obj.getTbServicio().getNumServicio()).uniqueResult();
//            descricpcion = descricpcion + servicio.getDescripcion() + ", ";
//
//        }
//        comportamientoComercial.setDescripcion("SOLICITUD DE :" + descricpcion.toUpperCase());
//        comportamientoComercial.setFechaProceso(objetoRegistrarSolicitudServicio.getTbSolicitudServicio().getFecha());
//        comportamientoComercial.setIdTipoAnexo(Parametro.IdAnexo_SOLICITUD_GENERAL.getVal());
//        comportamientoComercial.setNumAnexo("" + objetoRegistrarSolicitudServicio.getTbSolicitudServicio().getNumSolicitud());
//        comportamientoComercial.setTbSuministro(objetoRegistrarSolicitudServicio.getTbSolicitudServicio().getTbSuministro());
//        s.save(comportamientoComercial);
//        s.flush();
//    }
//    private boolean derivarSolicitudInicial(Session s, ObjetoRegistrarSolicitudServicio orss) throws ExceptionAdministrarSolicitudes, RuntimeException {
//        administrarSolicitudesDAOLocal.derivarSolicitud(s, orss.getTbSeguimientoSolicitudServicio());
//        return true;
//    }
//    private TbSeguimientoSolicitudServicio crearTbSeguimientoDesdeSolicitud(TbSolicitudServicio tbSolicitudServicio) {
//        Date date = new Fecha().getDate();
//        TbSeguimientoSolicitudServicio tbSeguimientoSolicitudServicio = new TbSeguimientoSolicitudServicio();
//        tbSeguimientoSolicitudServicio.setFechaSeguimiento(date);
//        tbSeguimientoSolicitudServicio.setFechaTareaRealizada(date);
//        tbSeguimientoSolicitudServicio.setIdAreaActualT(tbSolicitudServicio.getIdAreaInicialT());
//        tbSeguimientoSolicitudServicio.setTareaAreaActual("SOLICITUD DE SERVICIOS");
//        tbSeguimientoSolicitudServicio.setIdUsuario(tbSolicitudServicio.getIdUsuario());
//        tbSeguimientoSolicitudServicio.setTbSolicitudServicio(tbSolicitudServicio);
//        return tbSeguimientoSolicitudServicio;
//    }
//    private void asignarEstadoSolicitudSegunAreaSiguiente(TbSeguimientoSolicitudServicio tbSeguimientoSolicitudServicio) {
//        if (Parametro.IdArea_CLIENTE.compare(tbSeguimientoSolicitudServicio.getIdAreaSiguienteT())) {
//            tbSeguimientoSolicitudServicio.getTbSolicitudServicio().setIdEstadoAtencionT(Parametro.IdEstadoAtencionSolicitudT_ATENDIDO.getVal());
//        }
//    }
//    private boolean isSolicitudGeneraContrato(TbSolicitudServicio tbSolicitudServicio) {
//        return tbSolicitudServicio.getTbOficioRpta() != null && tbSolicitudServicio.getTbOficioRpta().isFlagGeneraContrato();
//    }
//    private void asignarTipoSolicitanteSolicitud(ObjetoRegistrarSolicitudServicio orss) {
//        List<TbSolicitudDatosComplementarios> tbSolicitudDatosComplementarioses = orss.getTbSolicitudDatosComplementarioses();
//        TbSolicitudServicio tbSolicitudServicio = orss.getTbSolicitudServicio();
//        tbSolicitudServicio.setFlagPoderRp(Boolean.FALSE);
//        tbSolicitudServicio.setIdTipoSolicitanteT(Parametro.IdTipoSolicitanteT_TITULAR.getVal());
//        for (TbSolicitudDatosComplementarios tbSolicitudDatosComplementarios : tbSolicitudDatosComplementarioses) {
//            if (Parametro.IdTipoComplementoSolicitudT_REPRESENTANTE.compare(tbSolicitudDatosComplementarios.getTbSolicitudDatosComplementariosPK().getIdTipoComplementoSolicitudT())) {
//                tbSolicitudServicio.setFlagPoderRp(Boolean.TRUE);
//                tbSolicitudServicio.setIdTipoSolicitanteT(Parametro.IdTipoSolicitanteT_REPRESENTANTE.getVal());
//            }
//        }
//    }
//    private void prepararRegistroSolicitudServicioColateral(Session s, ObjetoRegistrarSolicitudServicio orss) throws Exception {
//        generarServiciosSolicitudosConActividades(s, orss);
//        asignarEstadoPagoSolicitud(orss);
//    }
//
//    private void asignarTipoServicioFact(ObjetoRegistrarSolicitudServicio orss) {
//        List<ServicioSolicitado> listaServicioSolicitados = orss.getListaServicioSolicitados();
//        TbSolicitudServicio tbSolicitudServicio = orss.getTbSolicitudServicio();
//        Parametro idTipoServicioT = Parametro.IdTipoServicioT_SIN_SERVICIO;
//        boolean agua = false;
//        boolean alcantarillado = false;
//        for (ServicioSolicitado servicioSolicitado : listaServicioSolicitados) {
//            if (servicioSolicitado.getListaActividades() != null) {
//                for (ServicioSolicitado servicioActividades : servicioSolicitado.getListaActividades()) {
//                    if (Parametro.SERVICIO_FactibilidadAgua.getInt() == servicioActividades.getNumServicio()) {
//                        agua = true;
//                        idTipoServicioT = Parametro.IdTipoServicioT_AGUA;
//                    }
//                    if (Parametro.SERVICIO_FactibilidadDesague.getInt() == servicioActividades.getNumServicio()) {
//                        alcantarillado = true;
//                        idTipoServicioT = Parametro.IdTipoServicioT_DESAGUE;
//                    }
//                }
//            }
//        }
//        if (agua && alcantarillado) {
//            idTipoServicioT = Parametro.IdTipoServicioT_AGUA_Y_DESAGUE;
//        }
//        tbSolicitudServicio.setIdTipoServicioT(idTipoServicioT.getVal());
//    }
//
//    private void prepararRegistroSolicitudServicioFact(Session s, ObjetoRegistrarSolicitudServicio orss) throws Exception {
//        if (orss.getOficioNumero() != null && orss.getOficioNumero() > 0) {
//            prepararRegistroSolicitudServicioOficio(s, orss);
//        }
//    }
//    private void asignarEstadoPagoSolicitud(ObjetoRegistrarSolicitudServicio orss) {
//        TbSolicitudServicio tbSolicitudServicio = orss.getTbSolicitudServicio();
//        Parametro idEstadoPagoT = null;
//        if (Parametro.IdEstadoAtencionSolicitudT_ESPERA_DOCUMENTOS.compare(tbSolicitudServicio.getIdEstadoAtencionT())) {
//            idEstadoPagoT = Parametro.IdEstadoPagoSolicitudT_POR_EMITIR;
//        } else if (tbSolicitudServicio.getTotal().compareTo(BigDecimal.ZERO) == 1) {
//            idEstadoPagoT = Parametro.IdEstadoPagoSolicitudT_EMITIDA;
//        } else {
//            idEstadoPagoT = Parametro.IdEstadoPagoSolicitudT_SIN_PAGO;
//        }
//        tbSolicitudServicio.setIdEstadoPagoT(idEstadoPagoT.getInt());
//    }
//    private void agregarServicioSolicitadoCambioTitular(Session s, ObjetoRegistrarSolicitudServicio orss) {
//        int numServicio = Parametro.SERVICIO_CAMBIO_TITULAR.getInt();
//        agregarServicioSolicitado(s, orss, numServicio);
//    }
    private void agregarServicioSolicitado(Session s, ObjetoRegistrarSolicitudServicio orss, int numServicio) {
        TbServicio tbServicio = this.administrarSolicitudesDAOLocal.buscarServicio(s, numServicio);
        ServicioSolicitado servicioSolicitado = new ServicioSolicitado();
        servicioSolicitado.setCantidad(1);
        servicioSolicitado.setNumServicio(numServicio);
        servicioSolicitado.setCosto(tbServicio.getPrecio());
        servicioSolicitado.setListaActividades(null);

        List<ServicioSolicitado> listaServicioSolicitados = orss.getListaServicioSolicitados();
        if (listaServicioSolicitados == null) {
            listaServicioSolicitados = new ArrayList<ServicioSolicitado>();
        }
        listaServicioSolicitados.add(servicioSolicitado);
        orss.setListaServicioSolicitados(listaServicioSolicitados);
    }

    public void verificarDenunciaRobo(Session s, ObjetoRegistrarSolicitudServicio orss) {
        TbSolicitudServicio tbSolicitudServicio = orss.getTbSolicitudServicio();
        List<TbSolicitudServiciosSolicitados> tbSolicitudServiciosSolicitadoses = orss.getTbSolicitudServiciosSolicitadoses();

        for (TbSolicitudServiciosSolicitados tbSolicitudServiciosSolicitados : tbSolicitudServiciosSolicitadoses) {
            TbServicio tbServicio = tbSolicitudServiciosSolicitados.getTbServicio();
            if (tbServicio.getNumServicio().intValue() == Parametro.SERVICIO_DENUNCIA_ROBO_MEDIDOR_AGUA.getInt()) {
                TbSuministro tbSuministro = tbSolicitudServicio.getTbSuministro();
                if (tbSuministro == null) {
                    throw new ExceptionAdministrarSolicitudes("SOLICITUD DE SERVICIO DEBE PROVENIR DE UN SUMINISTRO");
                }
                TbMedidoresRobados tbMedidorRobado = orss.getTbMedidorRobado();
                if (tbMedidorRobado == null) {
                    throw new ExceptionAdministrarSolicitudes("PARA EL SERVICIO " + Parametro.SERVICIO_DENUNCIA_ROBO_MEDIDOR_AGUA.getDescripcion() + " ES NECESARIO DATOS DEL MEDIDOR ASIGNADO AL SUMINISTRO ");
                }
                TbMedidor tbMedidor = administrarMedidorDAOLocal.buscarMedidor(s, tbMedidorRobado.getIdMedidor());
                if (tbMedidor == null) {
                    throw new ExceptionAdministrarSolicitudes("MEDIDOR " + tbMedidorRobado.getIdMedidor() + " NO EXISTE");
                }
            }
        }
    }

//    private void verificarClaseActividad(List<TbSolicitudServiciosSolicitados> tbSolicitudServiciosSolicitadoses, Parametro claseActividadT) {
//        for (TbSolicitudServiciosSolicitados tbSolicitudServiciosSolicitados : tbSolicitudServiciosSolicitadoses) {
//            TbServicio tbServicio = tbSolicitudServiciosSolicitados.getTbServicio();
//            if (!claseActividadT.compare(tbServicio.getIdClaseActividadT().toString())) {
//                throw new ExceptionAdministrarSolicitudes("SERVICIO NO CORRESPONDE A ACTIVIDAD " + claseActividadT.getDescripcion());
//            }
//        }
//    }
//
//    private void generarServiciosSolicitadosSinCosto(Session s, ObjetoRegistrarSolicitudServicio orss) throws Exception {
//        int idEstadoPagoT = Parametro.IdEstadoPagoSolicitudT_SIN_PAGO.getInt();
//        List<TbSolicitudServiciosSolicitados> listaTbSolicitudServiciosSolicitadoses = new ArrayList<TbSolicitudServiciosSolicitados>();
//        List<ServicioSolicitado> listaServicioSolicitados = orss.getListaServicioSolicitados();
//        for (ServicioSolicitado servicioSolicitado : listaServicioSolicitados) {
//            TbSolicitudServiciosSolicitados tbServicioServicio = getTbSolicitudServiciosSolicitadosFromServicioSolicitado(s, servicioSolicitado);
//            listaTbSolicitudServiciosSolicitadoses.add(tbServicioServicio);
//            tbServicioServicio.setPrecio(BigDecimal.ZERO);
//        }
//        orss.setTbSolicitudServiciosSolicitadoses(listaTbSolicitudServiciosSolicitadoses);
//        TbSolicitudServicio tbSolicitudServicio = orss.getTbSolicitudServicio();
//        tbSolicitudServicio.setIdEstadoPagoT(idEstadoPagoT);
//        tbSolicitudServicio.setImporte(BigDecimal.ZERO);
//        tbSolicitudServicio.setIgv(BigDecimal.ZERO);
//        tbSolicitudServicio.setTotal(BigDecimal.ZERO);
//        tbSolicitudServicio.setRedondeo(BigDecimal.ZERO);
//    }
//
//    private void generarServiciosSolicitudosConActividades(Session s, ObjetoRegistrarSolicitudServicio orss) throws Exception {
//        BigDecimal igv = BigDecimal.valueOf(servicioParametros.getIgv());
//        List<TbSolicitudServiciosSolicitados> listaTbSolicitudServiciosSolicitadoses = new ArrayList<TbSolicitudServiciosSolicitados>();
//        ArrayList<ImporteDetalle> listaImporteServicio = new ArrayList<ImporteDetalle>();
//        List<ServicioSolicitado> listaServicioSolicitados = orss.getListaServicioSolicitados();
//        for (ServicioSolicitado servicioSolicitado : listaServicioSolicitados) {
//            TbSolicitudServiciosSolicitados tbServicioServicio = getTbSolicitudServiciosSolicitadosFromServicioSolicitado(s, servicioSolicitado);
//            listaTbSolicitudServiciosSolicitadoses.add(tbServicioServicio);
//            List<ServicioSolicitado> listaActividades = servicioSolicitado.getListaActividades();
//            BigDecimal costoServicio = BigDecimal.ZERO;
//            for (ServicioSolicitado actividadSolicitada : listaActividades) {
//                TbSolicitudServiciosSolicitados tbServicioActividad = getTbSolicitudServiciosSolicitadosFromServicioSolicitado(s, actividadSolicitada);
//                listaImporteServicio.add(new ImporteDetalle(actividadSolicitada.getCantidad(), actividadSolicitada.getCosto(), true));
//                double costoActividad = actividadSolicitada.getCosto().doubleValue() * actividadSolicitada.getCantidad();
//                costoServicio = costoServicio.add(BigDecimal.valueOf(costoActividad));
//                tbServicioActividad.setPrecio(BigDecimal.valueOf(costoActividad));
//                listaTbSolicitudServiciosSolicitadoses.add(tbServicioActividad);
//            }
//            tbServicioServicio.setPrecio(BigDecimal.ZERO);
//        }
//        orss.setTbSolicitudServiciosSolicitadoses(listaTbSolicitudServiciosSolicitadoses);
//        ImporteIGVMontoTotal iimt = ImporteIGVMontoTotal.calcularMontos(listaImporteServicio, igv);
//        TbSolicitudServicio tbSolicitudServicio = orss.getTbSolicitudServicio();
//        tbSolicitudServicio.setImporte(iimt.getMontoBruto());
//        tbSolicitudServicio.setIgv(iimt.getMontoIGV());
//        tbSolicitudServicio.setTotal(iimt.getMontoTotalPago());
//        tbSolicitudServicio.setRedondeo(iimt.getRedondeo());
//    }
//
//    private void asignarTbSolicitudServiciosSolicitados(Session s, ObjetoRegistrarSolicitudServicio orss) throws Exception {
//        List<TbSolicitudServiciosSolicitados> listaTbSolicitudServiciosSolicitadoses = new ArrayList<TbSolicitudServiciosSolicitados>();
//        List<ServicioSolicitado> listaServicioSolicitados = orss.getListaServicioSolicitados();
//        for (ServicioSolicitado servicioSolicitado : listaServicioSolicitados) {
//            List<ServicioSolicitado> listaActividades = servicioSolicitado.getListaActividades();
//            TbSolicitudServiciosSolicitados tbServicioServicio = getTbSolicitudServiciosSolicitadosFromServicioSolicitado(s, servicioSolicitado);
//            listaTbSolicitudServiciosSolicitadoses.add(tbServicioServicio);
//            if (listaActividades != null && !listaActividades.isEmpty()) {
//                for (ServicioSolicitado actividadSolicitada : listaActividades) {
//                    TbSolicitudServiciosSolicitados tbServicioActividad = getTbSolicitudServiciosSolicitadosFromServicioSolicitado(s, actividadSolicitada);
//                    listaTbSolicitudServiciosSolicitadoses.add(tbServicioActividad);
//                }
//                tbServicioServicio.setPrecio(BigDecimal.ZERO);
//            }
//        }
//        orss.setTbSolicitudServiciosSolicitadoses(listaTbSolicitudServiciosSolicitadoses);
//    }
//
//    private void asignarImportesSolicitud(Session s, ObjetoRegistrarSolicitudServicio orss) throws Exception {
//        List<TbSolicitudServiciosSolicitados> listaTbSolicitudServiciosSolicitadoses = orss.getTbSolicitudServiciosSolicitadoses();
//        BigDecimal igv = BigDecimal.valueOf(servicioParametros.getIgv());
//        ArrayList<ImporteDetalle> listaImporteServicio = new ArrayList<ImporteDetalle>();
//        for (TbSolicitudServiciosSolicitados tbSolicitudServiciosSolicitados : listaTbSolicitudServiciosSolicitadoses) {
//            listaImporteServicio.add(new ImporteDetalle(BigDecimal.ONE.doubleValue(), tbSolicitudServiciosSolicitados.getPrecio(), true));
//        }
//        ImporteIGVMontoTotal iimt = ImporteIGVMontoTotal.calcularMontos(listaImporteServicio, igv);
//        TbSolicitudServicio tbSolicitudServicio = orss.getTbSolicitudServicio();
//        tbSolicitudServicio.setImporte(iimt.getMontoBruto());
//        tbSolicitudServicio.setIgv(iimt.getMontoIGV());
//        tbSolicitudServicio.setTotal(iimt.getMontoTotalPago());
//        tbSolicitudServicio.setRedondeo(iimt.getRedondeo());
//    }
//
//    private void generarServiciosSolicitados(Session s, ObjetoRegistrarSolicitudServicio orss) throws Exception {
//        BigDecimal igv = BigDecimal.valueOf(servicioParametros.getIgv());
//        List<TbSolicitudServiciosSolicitados> listaTbSolicitudServiciosSolicitadoses = new ArrayList<TbSolicitudServiciosSolicitados>();
//        ArrayList<ImporteDetalle> listaImporteServicio = new ArrayList<ImporteDetalle>();
//        List<ServicioSolicitado> listaServicioSolicitados = orss.getListaServicioSolicitados();
//        for (ServicioSolicitado servicioSolicitado : listaServicioSolicitados) {
//            TbSolicitudServiciosSolicitados tbServicioServicio = getTbSolicitudServiciosSolicitadosFromServicioSolicitado(s, servicioSolicitado);
//            listaTbSolicitudServiciosSolicitadoses.add(tbServicioServicio);
//            List<ServicioSolicitado> listaActividades = servicioSolicitado.getListaActividades();
//            if (listaActividades != null && !listaActividades.isEmpty()) {
//                for (ServicioSolicitado actividadSolicitada : listaActividades) {
//                    TbSolicitudServiciosSolicitados tbServicioActividad = getTbSolicitudServiciosSolicitadosFromServicioSolicitado(s, actividadSolicitada);
//                    listaImporteServicio.add(new ImporteDetalle(actividadSolicitada.getCantidad(), actividadSolicitada.getCosto(), true));
//                    double costoActividad = actividadSolicitada.getCosto().doubleValue() * actividadSolicitada.getCantidad();
//                    tbServicioActividad.setPrecio(BigDecimal.valueOf(costoActividad));
//                    listaTbSolicitudServiciosSolicitadoses.add(tbServicioActividad);
//                }
//                listaImporteServicio.add(new ImporteDetalle(tbServicioServicio.getCantidad(), tbServicioServicio.getPrecio(), true));
//            }
//        }
//        orss.setTbSolicitudServiciosSolicitadoses(listaTbSolicitudServiciosSolicitadoses);
//        ImporteIGVMontoTotal iimt = ImporteIGVMontoTotal.calcularMontos(listaImporteServicio, igv);
//        int idEstadoPagoT = (iimt.getMontoTotalPago().compareTo(BigDecimal.ZERO) == 1) ? Parametro.IdEstadoPagoSolicitudT_EMITIDA.getInt() : Parametro.IdEstadoPagoSolicitudT_SIN_PAGO.getInt();
//        TbSolicitudServicio tbSolicitudServicio = orss.getTbSolicitudServicio();
//        tbSolicitudServicio.setIdEstadoPagoT(idEstadoPagoT);
//        tbSolicitudServicio.setImporte(iimt.getMontoBruto());
//        tbSolicitudServicio.setIgv(iimt.getMontoIGV());
//        tbSolicitudServicio.setTotal(iimt.getMontoTotalPago());
//        tbSolicitudServicio.setRedondeo(iimt.getRedondeo());
//    }
//    private TbSolicitudServiciosSolicitados getTbSolicitudServiciosSolicitadosFromServicioSolicitado(Session s, ServicioSolicitado servicioSolicitado) throws Exception {
//        BigDecimal costoActividad = servicioSolicitado.getCosto().multiply(BigDecimal.valueOf(servicioSolicitado.getCantidad()));
//        TbSolicitudServiciosSolicitados tbSolicitudServiciosSolicitados = null;
//        tbSolicitudServiciosSolicitados = new TbSolicitudServiciosSolicitados();
//        TbSolicitudServiciosSolicitadosPK tbSolicitudServiciosSolicitadosPK = new TbSolicitudServiciosSolicitadosPK();
//        tbSolicitudServiciosSolicitadosPK.setNumServicio(servicioSolicitado.getNumServicio());
//        tbSolicitudServiciosSolicitados.setTbSolicitudServiciosSolicitadosPK(tbSolicitudServiciosSolicitadosPK);
//        tbSolicitudServiciosSolicitados.setPrecio(costoActividad.setScale(2, RoundingMode.HALF_EVEN));
//        tbSolicitudServiciosSolicitados.setCantidad(servicioSolicitado.getCantidad());
//        TbServicio tbServicio = consultaMACDAOLocal.buscarServicio(s, servicioSolicitado.getNumServicio());
//        if (tbServicio == null) {
//            throw new ExceptionComercial("SERVICIO " + servicioSolicitado.getNumServicio() + " NO ENCONTRADO");
//        }
//        tbSolicitudServiciosSolicitados.setTbServicio(tbServicio);
//        return tbSolicitudServiciosSolicitados;
//    }
//
//    private void prepararRegistroSolicitudServicioOficio(Session s, ObjetoRegistrarSolicitudServicio orss) {
//        Long oficioNumero = orss.getOficioNumero();
//        int oficioAnio = orss.getOficioAnio();
//        boolean seleccionAgua = false;
//        boolean seleccionAlcantarillado = false;
//        TbSolicitudServicio tbSolicitudServicio = orss.getTbSolicitudServicio();
//        List<ServicioSolicitado> listaServicioSolicitados = orss.getListaServicioSolicitados();
//
//        for (ServicioSolicitado servicioSolicitado : listaServicioSolicitados) {
//            if (servicioSolicitado.getNumServicio() == Parametro.SERVICIO_APERTURA_AGUA.getInt()) {
//                seleccionAgua = true;
//            } else if (servicioSolicitado.getNumServicio() == Parametro.SERVICIO_APERTURA_ALCANTARILLADO.getInt()) {
//                seleccionAlcantarillado = true;
//            }
//        }
//
//        TbOficioRpta tbOficioRpta = consultaMACDAOLocal.buscarOficioRpta(s, oficioNumero, oficioAnio);
//        Collection<TbOficioRptaDetalleServicios> tbOficioRptaDetalleServiciosCollection = tbOficioRpta.getTbOficioRptaDetalleServiciosCollection();
//        Map<Integer, ServicioSolicitado> seleccionados = new HashMap<Integer, ServicioSolicitado>();
//
//        if (tbOficioRptaDetalleServiciosCollection == null || tbOficioRptaDetalleServiciosCollection.isEmpty()) {
//            throw new exceptions.ExcepcionSolicitudByContrato("OFICIO DE RESPUESTA N&Uacute;MERO " + String.format("%04d", oficioNumero) + "-" + oficioAnio + " NO POSEE SERVICIOS SOLICITADOS");
//        }
//        for (TbOficioRptaDetalleServicios tbOficioRptaDetalleServicios : tbOficioRptaDetalleServiciosCollection) {
//            ServicioSolicitado ss = null;
//            if ((seleccionAgua && Parametro.IdTipoServicioT_AGUA.compare(tbOficioRptaDetalleServicios.getIdTipoServicioT()))
//                    || (seleccionAlcantarillado && Parametro.IdTipoServicioT_DESAGUE.compare(tbOficioRptaDetalleServicios.getIdTipoServicioT()))) {
//                ss = new ServicioSolicitado();
//                ss.setCantidad(tbOficioRptaDetalleServicios.getCantidad());
//                ss.setCosto(tbOficioRptaDetalleServicios.getMontoSinIgv());
//                ss.setNumServicio(tbOficioRptaDetalleServicios.getTbServicio().getNumServicio());
//            }
//
//            if (ss != null) {
//                if (seleccionados.containsKey(ss.getNumServicio())) {
//                    ServicioSolicitado serSol = seleccionados.get(ss.getNumServicio());
//                    serSol.setCantidad(serSol.getCantidad() + ss.getCantidad());
//                } else {
//                    seleccionados.put(ss.getNumServicio(), ss);
//                }
//            }
//        }
//        Collection<ServicioSolicitado> values = seleccionados.values();
//        verlog.debug(Arrays.toString(values.toArray()));
//        listaServicioSolicitados.get(0).setListaActividades(new ArrayList(values));
//        tbSolicitudServicio.setTbOficioRpta(tbOficioRpta);
//    }
//
//    private void evaluarSolicitud(Session s, ObjetoRegistrarSolicitudServicio objetoRegistrarSolicitudServicio) throws NullPointerException, ExceptionAdministrarSolicitudes, ParseException {
//        String mensaje = "";
//        if (objetoRegistrarSolicitudServicio == null) {
//            throw new NullPointerException("OBJETO REGISTRAR SERVICIO ES NULO");
//        }
//        if (objetoRegistrarSolicitudServicio.getTbSolicitudServicio() == null) {
//            throw new NullPointerException("SOLICITUD SERVICIO ES NULA");
//        }
//
//        if (objetoRegistrarSolicitudServicio.getTbSolicitudDatosComplementarioses().isEmpty()) {
//            throw new ExceptionAdministrarSolicitudes("NO HAY DATOS COMPLEMENTARIOS");
//        }
//
//        List<TbSolicitudServiciosSolicitados> tbSolicitudServiciosSol = objetoRegistrarSolicitudServicio.getTbSolicitudServiciosSolicitadoses();
//        if (tbSolicitudServiciosSol != null && !tbSolicitudServiciosSol.isEmpty()) {
//            TbServicio tbServicio = tbSolicitudServiciosSol.get(0).getTbServicio();
//            if (tbServicio == null || !(Parametro.IdClaseActividadServ_SIN_COSTO.compare(tbServicio.getIdClaseActividadT().toString())
//                    || Parametro.IdClaseActividadServ_CON_COSTO.compare(tbServicio.getIdClaseActividadT().toString()))) {
//                if (objetoRegistrarSolicitudServicio.getTbSolicitudDatosComplementarioses().size() < 2) {
//                    throw new ExceptionAdministrarSolicitudes("NO HAY SOLICITANTE O FALTA PREDIO");
//                }
//            }
//        } else {
//            throw new ExceptionAdministrarSolicitudes("NO EXISTEN SERVICIOS SOLICITADOS");
//        }
//
//
//        if (objetoRegistrarSolicitudServicio.getTbSolicitudServiciosSolicitadoses().size() > 1) {
//            Integer numServicio = new Integer(-1);
//            List<TbSolicitudServiciosSolicitados> tbSolicitudServiciosSolicitadoses = objetoRegistrarSolicitudServicio.getTbSolicitudServiciosSolicitadoses();
//            for (TbSolicitudServiciosSolicitados tbSolicitudServiciosSolicitados : tbSolicitudServiciosSolicitadoses) {
//                if (numServicio.intValue() == tbSolicitudServiciosSolicitados.getTbServicio().getNumServicio().intValue()) {
//                    throw new ExceptionAdministrarSolicitudes("LA SOLICITUD NO ADMITE DUPLICIDAD DE SERVICIOS");
//                }
//                numServicio = tbSolicitudServiciosSolicitados.getTbServicio().getNumServicio();
//            }
//            String idAreaReponsableT = objetoRegistrarSolicitudServicio.getTbSolicitudServiciosSolicitadoses().get(0).getTbServicio().getIdAreaReponsableT();
//            if (objetoRegistrarSolicitudServicio.getOficioNumero() != null) {
//                for (TbSolicitudServiciosSolicitados tbSolicitudServiciosSolicitados : tbSolicitudServiciosSolicitadoses) {
//                    if (tbSolicitudServiciosSolicitados.getTbServicio().getIdAreaReponsableT().compareToIgnoreCase(idAreaReponsableT) != 0) {
//                        throw new ExceptionAdministrarSolicitudes("EN UNA SOLICITUD SOLO VAN SERVICIOS DE UNA MISMA AREA");
//                    }
//                    idAreaReponsableT = tbSolicitudServiciosSolicitados.getTbServicio().getIdAreaReponsableT();
//                    verlog.debug("=========================================================");
//                    verlog.debug("tbSolicitudServiciosSolicitados.getTbServicio(): " + tbSolicitudServiciosSolicitados.getTbServicio().getDescripcion() + "//" + " idAreaReponsableT: " + idAreaReponsableT);
//                }
//            }
//        }
//        List<TbPredioDeudasPendientes> lista_deudas = s.createQuery("from TbPredioDeudasPendientes as o where o.idTipoDocumentoT=? and o.idUsuario=? and o.flagActiva=true order by o.idCorrPredioDeudaSaneamiento desc ").setString(0, objetoRegistrarSolicitudServicio.getTbSolicitudDatosComplementarioses().get(0).getIdTipoDocumentoT()).setString(1, objetoRegistrarSolicitudServicio.getTbSolicitudDatosComplementarioses().get(0).getCodigoCliente()).list();
//        if (lista_deudas.size() > 0) {
//            TbPredioDeudasPendientes pendiente = lista_deudas.get(0);
//            mensaje = "EL SOLICITANTE TIENE UNA DEUDA CON LA EMPRESA POR EL MONTO DE S/" + pendiente.getMontoDeuda() + "; REGISTRADO CON EL N° SUMINISTRO :" + pendiente.getNumInscripcion();
//            objetoRegistrarSolicitudServicio.setMensaje(mensaje);
//        }
//    }
//
//    private Parametro buscarTipoServicioT(List<TbServicio> lista) {
//        Parametro agua = null;
//        Parametro desague = null;
//        for (TbServicio tbServicio : lista) {
//            if (Parametro.IdTipoServicioT_AGUA.compare(tbServicio.getIdTipoServicioT())) {
//                agua = Parametro.IdTipoServicioT_AGUA;
//            } else if (Parametro.IdTipoServicioT_DESAGUE.compare(tbServicio.getIdTipoServicioT())) {
//                desague = Parametro.IdTipoServicioT_DESAGUE;
//            } else {
//                agua = Parametro.IdTipoServicioT_AGUA;
//                desague = Parametro.IdTipoServicioT_DESAGUE;
//            }
//        }
//
//        if (agua != null && desague == null) {
//            return agua;
//        } else if (desague != null && agua == null) {
//            return desague;
//        }
//        if (desague == null && agua == null) {
//            return null;
//        } else {
//            return Parametro.IdTipoServicioT_AGUA_Y_DESAGUE;
//        }
//    }
    @Override
    public SolicitudAtencion buscarDatosSolicitudAtencion(int idArea, Long numSolicitud) throws RuntimeException {
        SolicitudAtencion sa = null;
        TbSolicitudServicio tbSolicitudServicio = null;
        Session s = null;
        try {
            s = Sesion.getSesionComercial();
            tbSolicitudServicio = administrarSolicitudesDAOLocal.buscarSolicitudServicio(s, numSolicitud);
            if (tbSolicitudServicio == null) {
                throw new ExceptionAdministrarSolicitudes("NO EXISTE SOLICITUD");
            }

            if (Parametro.IdEstadoAtencionSolicitudT_ANULADO.compare(tbSolicitudServicio.getIdEstadoAtencionT())) {
                throw new ExceptionAdministrarSolicitudes("SOLICITUD NUM. " + numSolicitud + " SE ENCUENTRA ANULADA");
            }

            if (Parametro.IdEstadoAtencionSolicitudT_ATENDIDO.compare(tbSolicitudServicio.getIdEstadoAtencionT())) {
                throw new ExceptionAdministrarSolicitudes("SOLICITUD NUM. " + numSolicitud + " YA HA TERMINADO SU PROCESO");
            }
            
            if (Parametro.IdEstadoAtencionSolicitudT_NO_CONFIRMADO.compare(tbSolicitudServicio.getIdEstadoAtencionT())) {
                throw new ExceptionAdministrarSolicitudes("SOLICITUD NUM. " + numSolicitud + " SE ENCUENTRA NO CONFIRMADA");
            }
            
            int idAreaActual_Solicitud = administrarSolicitudesDAOLocal.buscarIdAreaActual_Solicitud(s, numSolicitud);
            Parametro areaActual = Parametro.getArea(String.valueOf(idAreaActual_Solicitud));
            if (idArea != idAreaActual_Solicitud) {
                throw new ExceptionAdministrarSolicitudes("LA SOLICITUD NUM. " + numSolicitud + " NO PUEDE SER ATENDIDA POR ESTA ÁREA. SOLICITUD SE ENCUENTRA EN " + areaActual.getDescripcion());
            }
            
            //TbFactibilidad tbFactibilidad = tbSolicitudServicio.getTbFactibilidad(); no se utiliza
            //ya no se registrara predio.
            /*if (tbFactibilidad != null) {
             if (tbFactibilidad.getCoaguaResultadoFactibilidad() || tbFactibilidad.getCodesaResultadoFactibilidad()) {
             Boolean solicitudConFactibilidadTienePredio = administrarSolicitudesDAOLocal.buscarSolicitudConFactibilidadPredio(s, numSolicitud);
             if (!solicitudConFactibilidadTienePredio) {
             throw new ExceptionAdministrarSolicitudes("SOLICITUD NUM. " + numSolicitud + " CON FACTIBILIDAD NUM. " + tbFactibilidad.getNumFactibilidad() + "  TIENE FACTIBILIDAD POSITIVA PERO NO TIENE PREDIO REGISTRADO");
             }
             }
             }*/
            if (Parametro.IdEstadoAtencionSolicitudT_ESPERA_DOCUMENTOS.compare(tbSolicitudServicio.getIdEstadoAtencionT()) || Parametro.IdEstadoAtencionSolicitudT_EN_ATENCION.compare(tbSolicitudServicio.getIdEstadoAtencionT()) || Parametro.IdEstadoAtencionSolicitudT_RECEPCIONADO.compare(tbSolicitudServicio.getIdEstadoAtencionT())) {
                TbSuministro tbSuministro = tbSolicitudServicio.getTbSuministro();
                String servicios = administrarSolicitudesDAOLocal.buscarServicios_SolicitudSep(s, numSolicitud);
                if (servicios == null || servicios.isEmpty()) {
                    throw new ExceptionAdministrarSolicitudes("SOLICITUD NUM. " + numSolicitud + " NO TIENE SERVICIOS");
                }
                String codiCatastral = "";
                String idCliente = "";
                String nombreCliente = "";
                int provincia;
                int distrito;
                String direccionPredio = "";
                String direccionSolicitante = "";
                String descEstablecimiento = "";
                if (tbSolicitudServicio.getTbSolicitudClienteRucEstablecimiento() != null) {
                    descEstablecimiento = tbSolicitudServicio.getTbSolicitudClienteRucEstablecimiento().getRazonSocial();
                }
                if (tbSuministro != null) {
                    codiCatastral = Funciones.generarCodigoCatastral(tbSuministro.getIdProvincia(), tbSuministro.getIdDistrito(), tbSuministro.getIdSector(), tbSuministro.getIdManzana(), tbSuministro.getLote(), tbSuministro.getSublote());
                    TbCliente tbCliente = administrarSuministroDaoLocal.buscarPropietario(s, tbSuministro.getNumInscripcion());
                    idCliente = tbCliente.getTbClientePK().getIdCliente();
                    nombreCliente = tbSuministro.getNombreTitularSuministro();
                    provincia = tbSolicitudServicio.getTbSuministro().getIdProvincia();
                    distrito = tbSolicitudServicio.getTbSuministro().getIdDistrito();
                    TbDistrito tbDistrito = servicioListas.buscarDistrito(provincia, distrito);
                    direccionPredio = tbSuministro.getDireccionPredio() + ", " + tbDistrito.getDescripcionDistrito() + "-" + tbDistrito.getTbProvincia().getDescripcionProvincia();
                } else {
                    Collection<TbSolicitudDatosComplementarios> tbSolicitudDatosComplementariosCollection = tbSolicitudServicio.getTbSolicitudDatosComplementariosCollection();
                    List<TbSolicitudDatosComplementarios> lista = new ArrayList<TbSolicitudDatosComplementarios>(tbSolicitudDatosComplementariosCollection);
                    codiCatastral = "NO ASIGNADO";

                    for (TbSolicitudDatosComplementarios tbSolicitudDatosComplementarios : lista) {
                        if (tbSolicitudDatosComplementarios.getTbSolicitudDatosComplementariosPK().getIdTipoComplementoSolicitudT().equals(Parametro.IdTipoComplementoSolicitudT_PREDIO.toString())) {
                            provincia = tbSolicitudDatosComplementarios.getIdProvincia();
                            distrito = tbSolicitudDatosComplementarios.getIdDistrito();
                            direccionPredio = tbSolicitudDatosComplementarios.getDireccion() + ", " + servicioListas.buscarDistrito(provincia, distrito).getDescripcionDistrito() + "-" + servicioListas.buscarProvincia(provincia).getDescripcionProvincia();
                        }
                        if (tbSolicitudDatosComplementarios.getTbSolicitudDatosComplementariosPK().getIdTipoComplementoSolicitudT().equals(Parametro.IdTipoComplementoSolicitudT_SOLICITANTE.toString())) {
                            idCliente = (tbSolicitudDatosComplementarios.getCodigoCliente() == null) ? " " : tbSolicitudDatosComplementarios.getCodigoCliente();
                            String apePaterno = tbSolicitudDatosComplementarios.getApellidoPaterno();
                            String apeMaterno = tbSolicitudDatosComplementarios.getApellidoMaterno();
                            String nombreUser = tbSolicitudDatosComplementarios.getNombre();
                            nombreCliente = idCliente + " - " + Funciones.getNombreCompleto(nombreUser, apePaterno, apeMaterno);
                            provincia = tbSolicitudDatosComplementarios.getIdProvincia();
                            distrito = tbSolicitudDatosComplementarios.getIdDistrito();
                            direccionSolicitante = tbSolicitudDatosComplementarios.getDireccion() + ", " + servicioListas.buscarDistrito(provincia, distrito).getDescripcionDistrito() + "-" + servicioListas.buscarProvincia(provincia).getDescripcionProvincia();
                        }
                    }
                }
                Parametro estadoSolicitud = Parametro.getEstadoAtencionSolicitud(tbSolicitudServicio.getIdEstadoAtencionT());
                sa = new SolicitudAtencion();
                sa.setEstadoSolicitud(estadoSolicitud.toTO_ObjetoTipo());
                sa.setCodCatastral(codiCatastral);
                sa.setDireccion(direccionPredio.indexOf("null") > -1 ? direccionSolicitante : direccionPredio);
                sa.setNombreCliente(nombreCliente);
                sa.setServSolicitado(servicios);
                sa.setNumSolicitud(numSolicitud);
                sa.setDescripcionEstablecimiento(descEstablecimiento);
            }
        } catch (ExceptionComercial ec) {
            verlog.warn("buscarDatosSolicitudAtencion ---" + ec.toString(), ec);
            throw ec;
        } finally {
            Sesion.cerrarSession(s);
        }
        return sa;
    }

    @Override
    public SolicitudAtencion buscarDatosSolicitudDerivadaAlCliente(Long numSolicitud, Integer areasPermitidas) throws RuntimeException {
        SolicitudAtencion sa = null;
        TbSolicitudServicio tbSolicitudServicio = null;
        Session s = null;
        try {
            s = Sesion.getSesionComercial();
            tbSolicitudServicio = administrarSolicitudesDAOLocal.buscarSolicitudServicio(s, numSolicitud);
            if (tbSolicitudServicio == null) throw new ExceptionAdministrarSolicitudes("NO EXISTE SOLICITUD NUM. " + numSolicitud);            
            if (Parametro.IdEstadoAtencionSolicitudT_ANULADO.compare(tbSolicitudServicio.getIdEstadoAtencionT())) throw new ExceptionAdministrarSolicitudes("SOLICITUD NUM. " + numSolicitud + " SE ENCUENTRA ANULADA");
            if (Parametro.IdEstadoAtencionSolicitudT_NO_CONFIRMADO.compare(tbSolicitudServicio.getIdEstadoAtencionT())) throw new ExceptionAdministrarSolicitudes("SOLICITUD NUM. " + numSolicitud + " SE ENCUENTRA NO CONFIRMADA");
            String idAreaActual_Solicitud = String.valueOf(administrarSolicitudesDAOLocal.buscarIdAreaActual_Solicitud(s, numSolicitud));
            //areasPermitidas: 1; todas areas, 2: solo desde cliente, 3: solo de otras areas
            if(areasPermitidas == 2) if (!Parametro.IdArea_CLIENTE.getVal().equals(idAreaActual_Solicitud)) throw new ExceptionAdministrarSolicitudes("LA SOLICITUD NUM. " + numSolicitud + " NO ESTA EN AREA CLIENTE");
            if(areasPermitidas == 3) if (Parametro.IdArea_CLIENTE.getVal().equals(idAreaActual_Solicitud)) throw new ExceptionAdministrarSolicitudes("LA SOLICITUD NUM. " + numSolicitud + " ESTA EN AREA CLIENTE");
            if (Parametro.IdEstadoAtencionSolicitudT_ESPERA_DOCUMENTOS.compare(tbSolicitudServicio.getIdEstadoAtencionT()) || Parametro.IdEstadoAtencionSolicitudT_EN_ATENCION.compare(tbSolicitudServicio.getIdEstadoAtencionT()) || Parametro.IdEstadoAtencionSolicitudT_RECEPCIONADO.compare(tbSolicitudServicio.getIdEstadoAtencionT()) || Parametro.IdEstadoAtencionSolicitudT_ATENDIDO.compare(tbSolicitudServicio.getIdEstadoAtencionT())) {
                TbSuministro tbSuministro = tbSolicitudServicio.getTbSuministro();
                String servicios = administrarSolicitudesDAOLocal.buscarServicios_SolicitudSep(s, numSolicitud);
                if (servicios == null || servicios.isEmpty()) throw new ExceptionAdministrarSolicitudes("SOLICITUD NUM. " + numSolicitud + " NO TIENE SERVICIOS");                
                String codiCatastral = "";
                String idCliente = "";
                String nombreCliente = "";
                int provincia;
                int distrito;
                String direccionPredio = "";
                String direccionSolicitante = "";
                String descEstablecimiento = "";
                if (tbSolicitudServicio.getTbSolicitudClienteRucEstablecimiento() != null) descEstablecimiento = tbSolicitudServicio.getTbSolicitudClienteRucEstablecimiento().getRazonSocial();                
                if (tbSuministro != null) {
                    codiCatastral = Funciones.generarCodigoCatastral(tbSuministro.getIdProvincia(), tbSuministro.getIdDistrito(), tbSuministro.getIdSector(), tbSuministro.getIdManzana(), tbSuministro.getLote(), tbSuministro.getSublote());
                    TbCliente tbCliente = administrarSuministroDaoLocal.buscarPropietario(s, tbSuministro.getNumInscripcion());
                    idCliente = tbCliente.getTbClientePK().getIdCliente();
                    nombreCliente = tbSuministro.getNombreTitularSuministro();
                    provincia = tbSolicitudServicio.getTbSuministro().getIdProvincia();
                    distrito = tbSolicitudServicio.getTbSuministro().getIdDistrito();
                    TbDistrito tbDistrito = servicioListas.buscarDistrito(provincia, distrito);
                    direccionPredio = tbSuministro.getDireccionPredio() + ", " + tbDistrito.getDescripcionDistrito() + "-" + tbDistrito.getTbProvincia().getDescripcionProvincia();
                } else {
                    Collection<TbSolicitudDatosComplementarios> tbSolicitudDatosComplementariosCollection = tbSolicitudServicio.getTbSolicitudDatosComplementariosCollection();
                    List<TbSolicitudDatosComplementarios> lista = new ArrayList<TbSolicitudDatosComplementarios>(tbSolicitudDatosComplementariosCollection);
                    codiCatastral = "NO ASIGNADO";

                    for (TbSolicitudDatosComplementarios tbSolicitudDatosComplementarios : lista) {
                        if (tbSolicitudDatosComplementarios.getTbSolicitudDatosComplementariosPK().getIdTipoComplementoSolicitudT().equals(Parametro.IdTipoComplementoSolicitudT_PREDIO.toString())) {
                            provincia = tbSolicitudDatosComplementarios.getIdProvincia();
                            distrito = tbSolicitudDatosComplementarios.getIdDistrito();
                            direccionPredio = tbSolicitudDatosComplementarios.getDireccion() + ", " + servicioListas.buscarDistrito(provincia, distrito).getDescripcionDistrito() + "-" + servicioListas.buscarProvincia(provincia).getDescripcionProvincia();
                        }
                        if (tbSolicitudDatosComplementarios.getTbSolicitudDatosComplementariosPK().getIdTipoComplementoSolicitudT().equals(Parametro.IdTipoComplementoSolicitudT_SOLICITANTE.toString())) {
                            idCliente = (tbSolicitudDatosComplementarios.getCodigoCliente() == null) ? " " : tbSolicitudDatosComplementarios.getCodigoCliente();
                            String apePaterno = tbSolicitudDatosComplementarios.getApellidoPaterno();
                            String apeMaterno = tbSolicitudDatosComplementarios.getApellidoMaterno();
                            String nombreUser = tbSolicitudDatosComplementarios.getNombre();
                            nombreCliente = idCliente + " - " + Funciones.getNombreCompleto(nombreUser, apePaterno, apeMaterno);
                            provincia = tbSolicitudDatosComplementarios.getIdProvincia();
                            distrito = tbSolicitudDatosComplementarios.getIdDistrito();
                            direccionSolicitante = tbSolicitudDatosComplementarios.getDireccion() + ", " + servicioListas.buscarDistrito(provincia, distrito).getDescripcionDistrito() + "-" + servicioListas.buscarProvincia(provincia).getDescripcionProvincia();
                        }
                    }
                }
                Parametro estadoSolicitud = Parametro.getEstadoAtencionSolicitud(tbSolicitudServicio.getIdEstadoAtencionT());
                sa = new SolicitudAtencion();
                sa.setEstadoSolicitud(estadoSolicitud.toTO_ObjetoTipo());
                sa.setCodCatastral(codiCatastral);
                sa.setDireccion(direccionPredio.indexOf("null") > -1 ? direccionSolicitante : direccionPredio);
                sa.setNombreCliente(nombreCliente);
                sa.setServSolicitado(servicios);
                sa.setNumSolicitud(numSolicitud);
                sa.setDescripcionEstablecimiento(descEstablecimiento);
                sa.setIdAreaActualT(idAreaActual_Solicitud);
            }
        } catch (ExceptionComercial ec) {
            verlog.warn("buscarDatosSolicitudDerivadaAlCliente ---" + ec.toString(), ec);
            throw ec;
        } finally {
            Sesion.cerrarSession(s);
        }
        return sa;
    }

    @Override
    public List<TbSolicitudServiciosSolicitados> buscarSolicitudServiciosSolicitados(long numSolicitud) throws Exception {
        Session s = null;
        List<TbSolicitudServiciosSolicitados> lista = null;
        try {
            s = Sesion.getSesionComercial();
            lista = this.administrarSolicitudesDAOLocal.buscarSolicitudServiciosSolicitados(s, numSolicitud);
        } finally {
            Sesion.cerrarSession(s);
        }
        return lista;
    }

    @Override
    public boolean actualizarSolicitud(TbSolicitudServicio tbSolicitudServicio) throws Exception {
        Session s = null;
        boolean ban = false;
        try {
            s = Sesion.getSesionComercial();
            ban = this.administrarSolicitudesDAOLocal.actualizarSolicitud(s, tbSolicitudServicio);
        } finally {
            Sesion.cerrarSession(s);
        }
        return ban;
    }

    @Override
    public TbOficioRpta registrarOficioRespuestaCambioTitular(long numSolicitud, String Observacion) throws RuntimeException {
        Session s = null;
        Transaction tx = null;
        TbOficioRpta tbOficioRpta = null;
        try {
            s = Sesion.getSesionComercial();
            tx = s.beginTransaction();
            tx.begin();
            TbSolicitudServicio tbSolicitudServicio = administrarSolicitudesDAOLocal.buscarSolicitudServicio(s, numSolicitud);
            if (tbSolicitudServicio == null) throw new ExceptionAdministrarSolicitudes("NO EXISTE SOLICITUD DE SERVICIO");            
            if (tbSolicitudServicio.getFlagRespuestaSimple() == null) throw new ExceptionAdministrarSolicitudes("LA SOLICITUD NO TIENE TIENE RESPUESTA");            
            Collection<TbOficioRpta> tbOficioRptaCollection = tbSolicitudServicio.getTbOficioRptaCollection();
            if (tbOficioRptaCollection != null && !tbOficioRptaCollection.isEmpty()) {
                for(TbOficioRpta tbOficioRptaAnt : tbOficioRptaCollection){
                    if(!tbOficioRptaAnt.getFlagAnulado()) {
                        throw new ExceptionAdministrarSolicitudes("YA SE HA GENERADO UN OFICIO DE RESPUESTA PARA LA SOLICITUD N&Uacute;MERO " + numSolicitud);
                    }
                }
            }
            Fecha fecha = new Fecha();
            tbOficioRpta = new TbOficioRpta();
            TbOficioRptaPK tbOficioRptaPK = new TbOficioRptaPK();
            tbOficioRptaPK.setOficioAnio(fecha.getAnio());
            tbOficioRpta.setTbOficioRptaPK(tbOficioRptaPK);
            tbOficioRpta.setObservacion(Observacion);
            tbOficioRpta.setOficioArea(Parametro.IdArea_CATASTRO_COMERCIAL.getVal());
            tbOficioRpta.setOficioFechaCreacion(fecha.getDate());
            tbOficioRpta.setOficioAsunto(Parametro.SERVICIO_CAMBIO_TITULAR.getDescripcion());
            tbOficioRpta.setTbSolicitudServicio(tbSolicitudServicio);
            tbOficioRpta.setIdTipoOficioRespuestaT(Parametro.idTipoOficioRpta_OFICIO_SOLICITUD_CAMBIO_TITULAR.getVal());
//            boolean ban = this.administrarSolicitudesDAOLocal.registrarOficioRespuesta(s, tbOficioRpta, null);
            Long secuencia = Long.parseLong(s.createNativeQuery("SELECT nextval('se_tb_oficio_rpta')", Long.class).getSingleResult().toString());
            TbDistrito tbDistrito = tbDistritoFacadeLocal.find(s, new TbDistritoPK(tbSolicitudServicio.getIdProvincia(), tbSolicitudServicio.getIdDistrito()));
            if (tbDistrito.getIdCorrZonal() == null) throw new ExceptionComercial("EL DISTRITO " + tbDistrito.getTbDistritoPK().getIdDistrito() + "-" + tbDistrito.getDescripcionDistrito() + " NO PERTENECE A NINGUNA ZONAL");            
            Long numOficioLocal = consultaMACDAOLocal.obtenerCorrelativoDocumento(s, Parametro.opcCorrNumOficio_ZONAL.getVal(), tbDistrito.getIdCorrZonal(), tbOficioRpta.getTbOficioRptaPK().getOficioAnio());
            tbOficioRpta.setOficioNumLocal(numOficioLocal);
            boolean ban = registrarOficioRespuestaOfBusiness(s, tbOficioRpta, null, secuencia, tbDistrito, numOficioLocal);
            TbSuministro tbSuministro = tbSolicitudServicio.getTbSuministro();
            if (ban && tbSolicitudServicio.getFlagRespuestaSimple()) {                
                TbContratoSuministro tbContratoSuministro = tbSuministro.getTbContratoSuministro();
                
                TbContratoSuministroPendiente tbContratoSuministroPendiente =
                	    s.createNamedQuery("TbContratoSuministroPendiente.findByNumInscripcion", TbContratoSuministroPendiente.class)
                	     .setParameter("numInscripcion", tbSuministro.getNumInscripcion())
                	     .getSingleResult();
                
                if (tbContratoSuministroPendiente == null) {
                    tbContratoSuministroPendiente = new TbContratoSuministroPendiente();
                } else if (!tbContratoSuministroPendiente.getTbOficioRpta().getFlagAnulado()) {
                    throw new ExceptionAdministrarSolicitudes("YA SE HA GENERADO EL PRE-CONTRATO " + tbContratoSuministroPendiente.getIdCorrNumContratoPendiente() + " POR OFICIO DE RESPUESTA DE " + (tbContratoSuministroPendiente.getTbOficioRpta().getIdTipoOficioRespuestaT().equals(Parametro.idTipoOficioRpta_OFICIO_SOLICITUD_FACTIBILIDAD.getVal()) ? "FACTIBILIDAD" : "CAMBIO DE TITULAR") + " DE SOLICITUD " + tbContratoSuministroPendiente.getTbOficioRpta().getTbSolicitudServicio().getNumSolicitud() + " PARA EL SUMINISTRO N° " + tbSuministro.getNumInscripcion());
                }
                tbContratoSuministroPendiente.setCantUnidadUso(tbContratoSuministro.getCantUnidadUso());
                tbContratoSuministroPendiente.setCuotaMensual(null);
                tbContratoSuministroPendiente.setFechaInicio(fecha.getDate());
                tbContratoSuministroPendiente.setFechaFin(tbContratoSuministro.getFechaFin());
                tbContratoSuministroPendiente.setFlagPtoAgua(null);
                tbContratoSuministroPendiente.setFondoGarantia(null);
                tbContratoSuministroPendiente.setIdCategoria(tbContratoSuministro.getIdCategoria());
                tbContratoSuministroPendiente.setIdDiametroConexionT(tbContratoSuministro.getIdDiametroConexionT());
                tbContratoSuministroPendiente.setIdDiametroDesagueT(tbContratoSuministro.getIdDiametroDesagueT());
                tbContratoSuministroPendiente.setIdFormaPagoT(null);
                tbContratoSuministroPendiente.setIdTipoDuracionContratoT(tbContratoSuministro.getIdTipoDuracionContratoT());
                tbContratoSuministroPendiente.setIdTipoServicioT(tbContratoSuministro.getIdTipoServicioT());
                tbContratoSuministroPendiente.setInteres(null);
                tbContratoSuministroPendiente.setMonto(null);
                tbContratoSuministroPendiente.setNumCuotas(null);
                tbContratoSuministroPendiente.setNumInscripcion(tbSuministro.getNumInscripcion());
                tbContratoSuministroPendiente.setNumMeses(null);
                tbContratoSuministroPendiente.setNumSolicitud(numSolicitud);
                tbContratoSuministroPendiente.setPenalidad(null);
                tbContratoSuministroPendiente.setPlazo(null);
                tbContratoSuministroPendiente.setUnidadesUso(tbContratoSuministro.getUnidadesUso());
                tbContratoSuministroPendiente.setTbOficioRpta(tbOficioRpta);
                tbContratoSuministroPendiente.setOficioNumLocal(tbOficioRpta.getOficioNumLocal());
                s.persist(tbContratoSuministroPendiente);
                s.flush();
                tbOficioRpta.setIdCorrNumContratoPendiente(tbContratoSuministroPendiente.getIdCorrNumContratoPendiente());
                s.merge(tbOficioRpta);
                s.flush();                
            }
            Date fechaProceso = Calendar.getInstance().getTime();
            //AGREGAMOS DERIVACION A CLIENTE
            TbSeguimientoSolicitudServicio tbSeguimientoSolicitudServicioUltimo = administrarSolicitudesDAOLocal.buscarUltimoSeguimientoSolicitudServicio(s, numSolicitud);
            String tareaActual = "SE REGISTRÓ OFICIO DE RESPUESTA N° " + String.format("%04d", tbOficioRpta.getOficioNumLocal()) + "-" + tbOficioRpta.getTbOficioRptaPK().getOficioAnio() + " DE SOLICITUD DE CAMBIO DE TITULAR N° " +  numSolicitud;
            if(!Parametro.IdAreaCas_Comercializacion.getVal().equals(tbSeguimientoSolicitudServicioUltimo.getIdAreaSiguienteT())){
                TbSeguimientoSolicitudServicio tbSeguimientoSolicitudServicio = new TbSeguimientoSolicitudServicio();
                tbSeguimientoSolicitudServicio.setTbSolicitudServicio(tbSolicitudServicio);
                tbSeguimientoSolicitudServicio.setFechaTareaRealizada(fechaProceso);
                tbSeguimientoSolicitudServicio.setIdAreaActualT(tbSeguimientoSolicitudServicioUltimo.getIdAreaSiguienteT());
                tbSeguimientoSolicitudServicio.setTareaAreaActual(tareaActual);
                tbSeguimientoSolicitudServicio.setIdAreaSiguienteT(Parametro.IdArea_COMERCIALIZACION.getVal());
                tbSeguimientoSolicitudServicio.setTareaAreaSiguiente("INFORMAR A CLIENTE. (DERIVACION AUTOMÁTICA)");
                tbSeguimientoSolicitudServicio.setFechaSeguimiento(fechaProceso);                        
                tbSeguimientoSolicitudServicio.setIdUsuario(Parametro.idUsuarioSistema_USUARIO_SISTEMA_1.getVal());        
                s.persist(tbSeguimientoSolicitudServicio);
            }
            tbSeguimientoSolicitudServicioUltimo = administrarSolicitudesDAOLocal.buscarUltimoSeguimientoSolicitudServicio(s, numSolicitud);    
            TbSeguimientoSolicitudServicio tbSeguimientoSolicitudServicio = new TbSeguimientoSolicitudServicio();
            tbSeguimientoSolicitudServicio.setTbSolicitudServicio(tbSolicitudServicio);
            tbSeguimientoSolicitudServicio.setFechaTareaRealizada(fechaProceso);
            tbSeguimientoSolicitudServicio.setIdAreaActualT(tbSeguimientoSolicitudServicioUltimo.getIdAreaSiguienteT());
            tbSeguimientoSolicitudServicio.setTareaAreaActual("INFORMAR A CLIENTE. " + tareaActual);
            tbSeguimientoSolicitudServicio.setIdAreaSiguienteT(Parametro.IdArea_CLIENTE.getVal());
            tbSeguimientoSolicitudServicio.setTareaAreaSiguiente("ARCHIVAR SOLICITUD. (DERIVACIÓN AUTOMÁTICA)");
            tbSeguimientoSolicitudServicio.setFechaSeguimiento(fechaProceso);                        
            tbSeguimientoSolicitudServicio.setIdUsuario(Parametro.idUsuarioSistema_USUARIO_SISTEMA_1.getVal());        
            s.persist(tbSeguimientoSolicitudServicio);
            
            //ACTUALIZA ESTADO DE SOLICITUD
            tbSolicitudServicio.setIdEstadoAtencionT(Parametro.IdEstadoAtencionSolicitudT_ATENDIDO.getVal());
            tbSolicitudServicio.setNumSeguimientoUlt(tbSeguimientoSolicitudServicio.getNumSeguimiento());
            tbSolicitudServicio.setFechaSeguimientoUlt(fechaProceso);
            s.merge(tbSolicitudServicio);
            //AGREGAMOS COMPORTAMIENTO COMERCIAL
            TbComportamientoComercial comportamientoComercial = new TbComportamientoComercial();
            comportamientoComercial.setDescripcion(tareaActual + ", POR USUARIO " + servicioUsuario.getDniUsuario() + " - " + servicioUsuario.getUsuarioLogueado());
            comportamientoComercial.setFechaProceso(fechaProceso);
            comportamientoComercial.setIdTipoAnexo(Parametro.IdAnexo_OFICIO_RESPUESTA_CAMBIO_TITULAR.getVal());
            //comportamientoComercial.setNumAnexo(String.format("%04d", tbOficioRpta.getOficioNumLocal()) + "-" + tbOficioRpta.getTbOficioRptaPK().getOficioAnio()); // NÚMERO DE SOLICITUD
            comportamientoComercial.setNumAnexo(String.valueOf(numSolicitud));
            comportamientoComercial.setTbSuministro(tbSuministro);
            comportamientoComercial.setIdUsuarioRegistro(servicioUsuario.getDniUsuario());
            s.persist(comportamientoComercial);
            s.flush();
            tx.commit();
        } catch (RuntimeException e) {
            tbOficioRpta = null;
            if (tx != null) {
                tx.rollback();//falta capturar excepcion unico_oficio_respuesta
            }
            throw e;
        } finally {
            Sesion.cerrarSession(s);
        }
        return tbOficioRpta;
    }

    @Override
    public TbSolicitudServicio registrarSolicitudConfirmacionCambioTitular(long oficioNumero, int oficioAnio, String observacion, TbSolicitudDatosComplementarios tbSolicitudDatosComplementariosRepresentante) throws Exception {
        Session s = null;
        TbSolicitudServicio tbSolicitudServicio = null;
        try {
            s = Sesion.getSesionComercial();
            String username = ((UserDetails) SecurityContextHolder.getContext().getAuthentication().getPrincipal()).getUsername();
            Date date = new Fecha().getDate();
            Collection<TbSolicitudServiciosSolicitados> listaServiciosSolicitadosesO = null;
            Collection<TbSolicitudDatosComplementarios> listaDatosComplementariosesO = null;
            TbSuministro tbSuministro = null;

            TbOficioRpta tbOficioRpta = consultaMACDAOLocal.buscarOficioRpta(s, oficioNumero, oficioAnio);
            if (tbOficioRpta == null) throw new ExceptionAdministrarSolicitudes("NO EXISTE OFICIO DE RESPUESTA");            
            TbSolicitudServicio tbSolicitudServicioO = tbOficioRpta.getTbSolicitudServicio();
            if (tbSolicitudServicioO == null) throw new ExceptionAdministrarSolicitudes("OFICIO DE RESPUESTA NO POSEE SOLICITUD DE SERVICIOS");            
//            Long numSolicitud = tbSolicitudServicioO.getNumSolicitud();
//            TbSeguimientoSolicitudServicio tbSeguimientoSolicitudServicioO = administrarSolicitudesDAOLocal.buscarUltimoSeguimientoSolicitudServicio(s, numSolicitud);
//            if (tbSeguimientoSolicitudServicioO == null) {
//                throw new ExceptionAdministrarSolicitudes("SOLICITUD " + numSolicitud + " NO CUENTA CON SEGUIMIENTO");
//            }
//            if (!Parametro.IdArea_COMERCIALIZACION.compare(tbSeguimientoSolicitudServicioO.getIdAreaSiguienteT().trim())) {
//                throw new ExceptionAdministrarSolicitudes("LA SOLICITUD NO HA SIDO DERIVADA A COMERCIALIZACION");
//            }
            listaServiciosSolicitadosesO = tbSolicitudServicioO.getTbSolicitudServiciosSolicitadosCollection();
            listaDatosComplementariosesO = tbSolicitudServicioO.getTbSolicitudDatosComplementariosCollection();
            if (listaServiciosSolicitadosesO == null || listaServiciosSolicitadosesO.size() != 1) throw new ExceptionAdministrarSolicitudes("SOLICITUD DE SERVICIO DEBE CONTAR CON SOLO UN SERVICIO SOLICITADO");            
            if (listaDatosComplementariosesO == null || listaDatosComplementariosesO.isEmpty()) throw new ExceptionAdministrarSolicitudes("SOLICITUD DE SERVICIO NO CUENTA CON SOLICITANTE");
            tbSuministro = tbSolicitudServicioO.getTbSuministro();
            if (tbSuministro == null) throw new ExceptionAdministrarSolicitudes("SOLICITUD DE SERVICIO DEBE PROVENIR DE UN SUMINISTRO");           
            List<TbSolicitudServiciosSolicitados> listaServiciosSolicitadosO = (List<TbSolicitudServiciosSolicitados>) listaServiciosSolicitadosesO;
            TbSolicitudServiciosSolicitados tbSolicitudServiciosSolicitadoO = listaServiciosSolicitadosO.get(0);
            if (Parametro.SERVICIO_CAMBIO_TITULAR.getInt() != tbSolicitudServiciosSolicitadoO.getTbSolicitudServiciosSolicitadosPK().getNumServicio()) throw new ExceptionAdministrarSolicitudes("EL SERVICIO SOLICITADO DEBE SER " + Parametro.SERVICIO_CAMBIO_TITULAR.getDescripcion());            
            if (tbSolicitudServicioO.getFlagRespuestaSimple() == null) throw new ExceptionAdministrarSolicitudes("LA SOLICITUD NO TIENE RESPUESTA");            
            if (Boolean.FALSE.equals(tbSolicitudServicioO.getFlagRespuestaSimple())) throw new ExceptionAdministrarSolicitudes(Parametro.SERVICIO_CAMBIO_TITULAR.getDescripcion() + "HA SIDO RECHAZADA");            
            tbSolicitudServicio = new TbSolicitudServicio();
//update
            tbSolicitudServicio.setNumSolicitud(null);
            tbSolicitudServicio.setObservacion(observacion);
            tbSolicitudServicio.setFechaSeguimientoUlt(date);
            tbSolicitudServicio.setIdUsuario(username);
            tbSolicitudServicio.setIdAreaInicialT(Parametro.IdArea_COMERCIALIZACION.getVal());
            tbSolicitudServicio.setIdEstadoAtencionT(Parametro.IdEstadoAtencionSolicitudT_RECEPCIONADO.getVal());
            tbSolicitudServicio.setNumSeguimientoUlt(0);
            tbSolicitudServicio.setIdEstadoPagoT(Parametro.IdEstadoPagoSolicitudT_SIN_PAGO.getInt());
            tbSolicitudServicio.setFecha(date);
            tbSolicitudServicio.setImporte(BigDecimal.ZERO);
            tbSolicitudServicio.setIgv(BigDecimal.ZERO);
            tbSolicitudServicio.setRedondeo(BigDecimal.ZERO);
            tbSolicitudServicio.setTotal(BigDecimal.ZERO);
            tbSolicitudServicio.setImporte(BigDecimal.ZERO);
            tbSolicitudServicio.setIgv(BigDecimal.ZERO);
            tbSolicitudServicio.setRedondeo(BigDecimal.ZERO);
            tbSolicitudServicio.setTotal(BigDecimal.ZERO);
            tbSolicitudServicio.setTbSuministro(tbSuministro);
            tbSolicitudServicio.setIdProvincia(tbSuministro.getIdProvincia());
            tbSolicitudServicio.setIdDistrito(tbSuministro.getIdDistrito());
            tbSolicitudServicio.setTbOficioRpta(tbOficioRpta);
            tbSolicitudServicio.setFlagRespuestaSimple(tbSolicitudServicioO.getFlagRespuestaSimple());
            tbSolicitudServicio.setTbSolicitudClienteRucEstablecimiento(tbSolicitudServicioO.getTbSolicitudClienteRucEstablecimiento());

            TbSolicitudDatosComplementarios tbSolicitudDatosComplementariosSolicitante = null;
            TbSolicitudDatosComplementarios tbSolicitudDatosComplementariosPredio = null;
            for (TbSolicitudDatosComplementarios tbSolicitudDatosComplementarios : listaDatosComplementariosesO) {
                if (Parametro.IdTipoComplementoSolicitudT_SOLICITANTE.compare(tbSolicitudDatosComplementarios.getTbSolicitudDatosComplementariosPK().getIdTipoComplementoSolicitudT())) {
                    tbSolicitudDatosComplementariosSolicitante = getTbSolicitudDatosComplementarios(tbSolicitudDatosComplementarios);
                    tbSolicitudDatosComplementariosSolicitante.setTbSolicitudServicio(tbSolicitudServicio);
                    continue;
                }
                if (Parametro.IdTipoComplementoSolicitudT_PREDIO.compare(tbSolicitudDatosComplementarios.getTbSolicitudDatosComplementariosPK().getIdTipoComplementoSolicitudT())) {
                    tbSolicitudDatosComplementariosPredio = getTbSolicitudDatosComplementarios(tbSolicitudDatosComplementarios);
                    tbSolicitudDatosComplementariosPredio.setTbSolicitudServicio(tbSolicitudServicio);
                    continue;
                }
            }

            List<TbSolicitudDatosComplementarios> listaSolicitudDatosComplementarios = new ArrayList<TbSolicitudDatosComplementarios>(1);
            listaSolicitudDatosComplementarios.add(tbSolicitudDatosComplementariosSolicitante);
            if (tbSolicitudDatosComplementariosRepresentante != null) {
                listaSolicitudDatosComplementarios.add(tbSolicitudDatosComplementariosRepresentante);
                tbSolicitudServicio.setFlagPoderRp(Boolean.TRUE);
                tbSolicitudServicio.setIdTipoSolicitanteT(Parametro.IdTipoSolicitanteT_REPRESENTANTE.getVal());
            } else {
                tbSolicitudServicio.setFlagPoderRp(Boolean.FALSE);
                tbSolicitudServicio.setIdTipoSolicitanteT(Parametro.IdTipoSolicitanteT_TITULAR.getVal());
            }
            listaSolicitudDatosComplementarios.add(tbSolicitudDatosComplementariosPredio);

            List<TbSolicitudServiciosSolicitados> listaServiciosSolicitados = new ArrayList<TbSolicitudServiciosSolicitados>();
            TbSolicitudServiciosSolicitados tbSolicitudServiciosSolicitados = new TbSolicitudServiciosSolicitados();
            TbSolicitudServiciosSolicitadosPK tbSolicitudServiciosSolicitadosPK = new TbSolicitudServiciosSolicitadosPK();
            tbSolicitudServiciosSolicitadosPK.setNumServicio(Parametro.SERVICIO_CONFIRMACION_CAMBIO_TITULAR.getInt());
            tbSolicitudServiciosSolicitados.setTbSolicitudServiciosSolicitadosPK(tbSolicitudServiciosSolicitadosPK);
            tbSolicitudServiciosSolicitados.setPrecio(BigDecimal.ZERO);
            tbSolicitudServiciosSolicitados.setCantidad(1);
            tbSolicitudServiciosSolicitados.setTbServicio(new TbServicio(Parametro.SERVICIO_CONFIRMACION_CAMBIO_TITULAR.getInt()));
            listaServiciosSolicitados.add(tbSolicitudServiciosSolicitados);

            ObjetoRegistrarSolicitudServicio objetoRegistrarSolicitudServicio = new ObjetoRegistrarSolicitudServicio();
            objetoRegistrarSolicitudServicio.setEstablecimiento(null);
            objetoRegistrarSolicitudServicio.setOficioNumero(null);
            objetoRegistrarSolicitudServicio.setTbSolicitudServicio(tbSolicitudServicio);
            objetoRegistrarSolicitudServicio.setTbSolicitudServiciosSolicitadoses(listaServiciosSolicitados);
            objetoRegistrarSolicitudServicio.setTbSolicitudDatosComplementarioses(listaSolicitudDatosComplementarios);
            boolean inserto = administrarSolicitudesDAOLocal.registrarSolicitudServicio(s, objetoRegistrarSolicitudServicio, null, null);
            if (inserto) {
                TbSeguimientoSolicitudServicio tbSeguimientoSolicitudServicio = new TbSeguimientoSolicitudServicio();
                tbSeguimientoSolicitudServicio.setFechaSeguimiento(date);
                tbSeguimientoSolicitudServicio.setFechaTareaRealizada(date);
                tbSeguimientoSolicitudServicio.setIdAreaActualT(tbSolicitudServicio.getIdAreaInicialT());
                tbSeguimientoSolicitudServicio.setIdAreaSiguienteT(Parametro.IdArea_CATASTRO_COMERCIAL.getVal());
                s.flush();
                tbSeguimientoSolicitudServicio.setIdUsuario(Parametro.idUsuarioSistema_USUARIO_SISTEMA_1.getVal());
                tbSeguimientoSolicitudServicio.setTareaAreaActual(Parametro.SERVICIO_CONFIRMACION_CAMBIO_TITULAR.getDescripcion() + " A PARTIR DE OFICIO RESPUESTA N° " + (String.format("%04d", tbOficioRpta.getOficioNumLocal()) + "-" + tbOficioRpta.getTbOficioRptaPK().getOficioAnio()) + " DE SOLICITUID N° " + tbOficioRpta.getTbSolicitudServicio().getNumSolicitud());
                tbSeguimientoSolicitudServicio.setTareaAreaSiguiente("EJECUTAR " + Parametro.SERVICIO_CONFIRMACION_CAMBIO_TITULAR.getDescripcion() + ". (DERIVACIÓN AUTOMÁTICA)");
                tbSeguimientoSolicitudServicio.setTbSolicitudServicio(tbSolicitudServicio);
                administrarSolicitudesDAOLocal.derivarSolicitud(s, tbSeguimientoSolicitudServicio);
            }
            registrarComportamientoComercialSolicitudConfirmacionCambioTitular(s, tbSuministro, tbSolicitudServicioO, tbSolicitudServicio);
            
        } finally {
            Sesion.cerrarSession(s);
        }
        return tbSolicitudServicio;
    }

    private TbSolicitudDatosComplementarios getTbSolicitudDatosComplementarios(TbSolicitudDatosComplementarios o) {
        TbSolicitudDatosComplementarios c = new TbSolicitudDatosComplementarios();
        c.setApellidoMaterno(o.getApellidoMaterno());
        c.setApellidoPaterno(o.getApellidoPaterno());
        c.setCelular(o.getCelular());
        c.setCodigoCliente(o.getCodigoCliente());
        c.setDireccion(o.getDireccion());
        c.setIdDistrito(o.getIdDistrito());
        c.setIdProvincia(o.getIdProvincia());
        c.setIdTipoDocumentoT(o.getIdTipoDocumentoT());
        c.setLote(o.getLote());
        c.setManzana(o.getManzana());
        c.setNombre(o.getNombre());
        c.setNroMunicipal(o.getNroMunicipal());
        c.setNumVia(o.getNumVia());
        c.setNumZona(o.getNumZona());
        c.setReferencia(o.getReferencia());
        c.setTbSolicitudDatosComplementariosPK(o.getTbSolicitudDatosComplementariosPK());
        c.setTbSolicitudServicio(o.getTbSolicitudServicio());
        c.setTelefono(o.getTelefono());
        c.setIdTipoEdificacionT(o.getIdTipoEdificacionT());
        c.setEmail(o.getEmail());
        c.setIdTipoUsoT(o.getIdTipoUsoT());
        c.setPredioFormal(o.getPredioFormal());
        c.setPredioInscritoSunarp(o.getPredioInscritoSunarp());
        c.setUnidadGranConsumo(o.getUnidadGranConsumo());
        c.setPropiedadHorizontal(o.getPropiedadHorizontal());
        c.setJuntaPropietarios(o.getJuntaPropietarios());
        c.setUnidadInmobiliaria(o.getUnidadInmobiliaria());
        c.setNombreCompletoCliente(o.getNombreCompletoCliente());
        return c;
    }

    @Override
    public boolean verificarNumeroSuministroPasarProblemaAReclamo(Long numSuministro, Integer idProvincia, Integer idDistrito) throws Exception {
        Session s = null;
        try {
            s = Sesion.getSesionComercial();
            return administrarSolicitudesDAOLocal.verificarNumeroSuministroPasarProblemaAReclamo(s, numSuministro, idProvincia, idDistrito);
        } finally {
            Sesion.cerrarSession(s);
        }
    }

    @Override
    public TO_SuministroHeader buscarTitularSuministroReclamo(long num_inscripcion) throws ExceptionComercial, Exception {
        TO_SuministroHeader tO_SuministroHeader = null;
        Session s = null;
        try {
            s = Sesion.getSesionComercial();
            TbSuministro tbSuministro = this.administrarSuministroDaoLocal.buscarSuministro_L(s, num_inscripcion);
            if (tbSuministro == null) throw new ExceptionComercial("SUMINISTRO NO EXISTE");
            if (!tbSuministro.getHabilitado()) throw new ExceptionComercial("EL SUMINISTRO : " + tbSuministro.getNumInscripcion() + " SE ENCUENTRA ANULADO");            
            if (tbSuministro != null) tO_SuministroHeader = Utiles_Convert_Entidad_TO.convierteSuministroHeaderATO(tbSuministro);            
        } catch (ExceptionComercial ec) {
            throw ec;
        } catch (Exception e) {
            throw e;
        } finally {
            Sesion.cerrarSession(s);
        }
        return tO_SuministroHeader;
    }

    private void evaluarSolicitudParaAnular(TbSolicitudServicio tbSolicitudServicio) {
        if (tbSolicitudServicio == null) throw new ExceptionComercial("NO EXISTE SOLICITUD DE SERVICIO");
        Parametro estadoAtencionSolicitud = Parametro.getEstadoAtencionSolicitud(tbSolicitudServicio.getIdEstadoAtencionT());
        switch (estadoAtencionSolicitud) {
            case IdEstadoAtencionSolicitudT_ANULADO:
            case IdEstadoAtencionSolicitudT_ATENDIDO:
            case IdEstadoAtencionSolicitudT_EN_ATENCION:
                throw new ExceptionComercial("SOLICITUD NO PUEDE SER ANULADA DEBIDO A QUE SE ENCUENTRA EN ESTADO " + estadoAtencionSolicitud.getDescripcion());
            case IdEstadoAtencionSolicitudT_RECEPCIONADO:
                break;
        }
        Parametro estadoPagoSolicitud = Parametro.getEstadoPagoSolicitud(String.valueOf(tbSolicitudServicio.getIdEstadoPagoT()));
        switch (estadoPagoSolicitud) {
            case IdEstadoPagoSolicitudT_CANCELADA:
                throw new ExceptionComercial("SOLICITUD NO PUEDE SER ANULADA DEBIDO A QUE YA SE HAN REALIZADO PAGOS");
            default:
                break;
        }
        Collection<TbReciboColateral> tbReciboColateralCollection = tbSolicitudServicio.getTbReciboColateralCollection();
        if (tbReciboColateralCollection != null && !tbReciboColateralCollection.isEmpty()) {
            List<TbReciboColateral> recibos = new ArrayList<TbReciboColateral>(tbReciboColateralCollection);
            TbReciboColateral tbReciboColateral = recibos.get(0);
            short idEstadoReciboT = (short) tbReciboColateral.getIdEstadoReciboT();
            Parametro estadoPagoRecibo = Parametro.getEstadoPagoRC(idEstadoReciboT);
            switch (estadoPagoRecibo) {
                case IdEstadoPagoRC_PENDIENTE:
                case IdEstadoPagoRC_ANULADO:
                    break;
                default:
                    throw new ExceptionComercial("SOLICITUD NO PUEDE SER ANULADA DEBIDO A SU RECIBO YA PRESENTA MOVIMIENTOS");
            }
            if(tbReciboColateral.getFlagArchivoGenerado()){
                throw new ExceptionComercial("SOLICITUD NO PUEDE SER ANULADA DEBIDO A QUE SU RECIBO COLATERAL YA FUE DECLARADO A SUNAT");
            }
        }
    }
    
    @Override
    public void anularSolicitudServicioConvenioNoConfirmado(Long numSolicitud) {
        Session s = null;        
        try {
            s = Sesion.getSesionConsultasComercial();            
            //TbSolicitudServicioConvenio tbSolicitudServicioConvenio = (TbSolicitudServicioConvenio)s.get(TbSolicitudServicioConvenio.class, numSolicitud); // DEVUELVE NULO
            //System.out.println("tbSolicitudServicioConvenio_nulo: " + (tbSolicitudServicioConvenio == null));
            TbSolicitudServicio tbSolicitudServicio = administrarSolicitudesDAOLocal.buscarSolicitudServicio(s, numSolicitud);
            TbSolicitudServicioConvenio tbSolicitudServicioConvenio = tbSolicitudServicio.getTbSolicitudServicioConvenio();
            System.out.println("tbSolicitudServicioConvenio_nulo: " + (tbSolicitudServicioConvenio == null));
            //TbSolicitudServicio tbSolicitudServicio = tbSolicitudServicioConvenio.getTbSolicitudServicio();
            
            if(tbSolicitudServicio.getIdEstadoAtencionT().equals(Parametro.IdEstadoAtencionSolicitudT_NO_CONFIRMADO.getVal())){
                anularSolicitudServicio(numSolicitud, Constantes.SOLICITANTE_NO_CONFIRMO_POR_CORREO_SOLICITUD);
                s.refresh(tbSolicitudServicio);
                tbSolicitudServicioConvenio.setIdEstadoAtencionT(tbSolicitudServicio.getIdEstadoAtencionT());
                tbSolicitudServicioConvenio.setFechaAnulacion(tbSolicitudServicio.getFechaAnulacion());
                tbSolicitudServicioConvenio.setIdUsuarioAnulacion(tbSolicitudServicio.getDniUsuarioAnulacion());
                tbSolicitudServicioConvenio.setMotivoAnulacion(Constantes.SOLICITANTE_NO_CONFIRMO_POR_CORREO_SOLICITUD);
                s.update(tbSolicitudServicioConvenio);
                s.flush();
            }else System.out.println("no_se_anulo_sol_conv");                                   
        } catch (Exception e) {
            verlog.warn("anularSolicitudServicioConvenioNoConfirmado " + e.getMessage(), e);
            throw new RuntimeException(e);
        } finally {
            Sesion.cerrarSession(s);
        }        
    }
    
    @Override
    public void anularSolicitudServicioReclamoNoConfirmado(Long numSolicitud) {
        Session s = null;        
        try {
            s = Sesion.getSesionConsultasComercial();
            System.out.println("anularSolicitudServicioReclamoNoConfirmado");
            //TbSolicitudServicioConvenio tbSolicitudServicioConvenio = (TbSolicitudServicioConvenio)s.get(TbSolicitudServicioConvenio.class, numSolicitud); // DEVUELVE NULO
            //System.out.println("tbSolicitudServicioConvenio_nulo: " + (tbSolicitudServicioConvenio == null));
            TbSolicitudServicio tbSolicitudServicio = administrarSolicitudesDAOLocal.buscarSolicitudServicio(s, numSolicitud);
            TbSolicitudServicioReclamo tbSolicitudServicioReclamo = tbSolicitudServicio.getTbSolicitudServicioReclamo();
            System.out.println("tbSolicitudServicioReclamo_nulo: " + (tbSolicitudServicioReclamo == null));
            //TbSolicitudServicio tbSolicitudServicio = tbSolicitudServicioConvenio.getTbSolicitudServicio();
            
            if(tbSolicitudServicio.getIdEstadoAtencionT().equals(Parametro.IdEstadoAtencionSolicitudT_NO_CONFIRMADO.getVal())){
                System.out.println("se_anulo_sol_rec");
                anularSolicitudServicio(numSolicitud, Constantes.SOLICITANTE_NO_CONFIRMO_POR_CORREO_SOLICITUD);
                s.refresh(tbSolicitudServicio);
                tbSolicitudServicioReclamo.setIdEstadoAtencionT(tbSolicitudServicio.getIdEstadoAtencionT());
                tbSolicitudServicioReclamo.setFechaAnulacion(tbSolicitudServicio.getFechaAnulacion());
                tbSolicitudServicioReclamo.setIdUsuarioAnulacion(tbSolicitudServicio.getDniUsuarioAnulacion());
                tbSolicitudServicioReclamo.setMotivoAnulacion(Constantes.SOLICITANTE_NO_CONFIRMO_POR_CORREO_SOLICITUD);
                s.update(tbSolicitudServicioReclamo);
                s.flush();
            }else System.out.println("no_se_anulo_sol_rec");                                   
        } catch (Exception e) {
            verlog.warn("anularSolicitudServicioReclamoNoConfirmado " + e.getMessage(), e);
            throw new RuntimeException(e);
        } finally {
            Sesion.cerrarSession(s);
        }        
    }
    
    @Override
    public void anularSolicitudServicioFactibilidadNoConfirmado(Long numSolicitud) {
        Session s = null;        
        try {
            s = Sesion.getSesionConsultasComercial();
            System.out.println("anularSolicitudServicioFactibilidadNoConfirmado");
            //TbSolicitudServicioConvenio tbSolicitudServicioConvenio = (TbSolicitudServicioConvenio)s.get(TbSolicitudServicioConvenio.class, numSolicitud); // DEVUELVE NULO
            //System.out.println("tbSolicitudServicioConvenio_nulo: " + (tbSolicitudServicioConvenio == null));
            TbSolicitudServicio tbSolicitudServicio = administrarSolicitudesDAOLocal.buscarSolicitudServicio(s, numSolicitud);
            TbSolicitudServicioFactibilidad tbSolicitudServicioFactibilidad = tbSolicitudServicio.getTbSolicitudServicioFactibilidad();
            System.out.println("tbSolicitudServicioConvenio_nulo: " + (tbSolicitudServicioFactibilidad == null));
            //TbSolicitudServicio tbSolicitudServicio = tbSolicitudServicioConvenio.getTbSolicitudServicio();
            
            if(tbSolicitudServicio.getIdEstadoAtencionT().equals(Parametro.IdEstadoAtencionSolicitudT_NO_CONFIRMADO.getVal())){
                System.out.println("se_anulo_sol_fac");
                anularSolicitudServicio(numSolicitud, Constantes.SOLICITANTE_NO_CONFIRMO_POR_CORREO_SOLICITUD);
                s.refresh(tbSolicitudServicio);
                tbSolicitudServicioFactibilidad.setIdEstadoAtencionT(tbSolicitudServicio.getIdEstadoAtencionT());
                tbSolicitudServicioFactibilidad.setFechaAnulacion(tbSolicitudServicio.getFechaAnulacion());
                tbSolicitudServicioFactibilidad.setIdUsuarioAnulacion(tbSolicitudServicio.getDniUsuarioAnulacion());
                tbSolicitudServicioFactibilidad.setMotivoAnulacion(Constantes.SOLICITANTE_NO_CONFIRMO_POR_CORREO_SOLICITUD);
                s.update(tbSolicitudServicioFactibilidad);
                s.flush();
            }else System.out.println("no_se_anulo_sol_fac");
        } catch (Exception e) {
            verlog.warn("anularSolicitudServicioReclamoNoConfirmado " + e.getMessage(), e);
            throw new RuntimeException(e);
        } finally {
            Sesion.cerrarSession(s);
        }        
    }
    
    @Override
    public void anularSolicitudServicioImpugnacionNoConfirmado(Long numSolicitud) {
        Session s = null;        
        try {
            s = Sesion.getSesionConsultasComercial();
            System.out.println("anularSolicitudServicioImpugnacionNoConfirmado");
            //TbSolicitudServicioConvenio tbSolicitudServicioConvenio = (TbSolicitudServicioConvenio)s.get(TbSolicitudServicioConvenio.class, numSolicitud); // DEVUELVE NULO
            //System.out.println("tbSolicitudServicioConvenio_nulo: " + (tbSolicitudServicioConvenio == null));
            TbSolicitudServicio tbSolicitudServicio = administrarSolicitudesDAOLocal.buscarSolicitudServicio(s, numSolicitud);
            TbSolicitudServicioImpugnacion tbSolicitudServicioImpugnacion = tbSolicitudServicio.getTbSolicitudServicioImpugnacion();
            System.out.println("tbSolicitudServicioImpugnacion_nulo: " + (tbSolicitudServicioImpugnacion == null));
            //TbSolicitudServicio tbSolicitudServicio = tbSolicitudServicioConvenio.getTbSolicitudServicio();
            
            if(tbSolicitudServicio.getIdEstadoAtencionT().equals(Parametro.IdEstadoAtencionSolicitudT_NO_CONFIRMADO.getVal())){
                System.out.println("se_anulo_sol_imp");
                anularSolicitudServicio(numSolicitud, Constantes.SOLICITANTE_NO_CONFIRMO_POR_CORREO_SOLICITUD);
                s.refresh(tbSolicitudServicio);
                tbSolicitudServicioImpugnacion.setIdEstadoAtencionT(tbSolicitudServicio.getIdEstadoAtencionT());
                tbSolicitudServicioImpugnacion.setFechaAnulacion(tbSolicitudServicio.getFechaAnulacion());
                tbSolicitudServicioImpugnacion.setIdUsuarioAnulacion(tbSolicitudServicio.getDniUsuarioAnulacion());
                tbSolicitudServicioImpugnacion.setMotivoAnulacion(Constantes.SOLICITANTE_NO_CONFIRMO_POR_CORREO_SOLICITUD);
                s.update(tbSolicitudServicioImpugnacion);
                s.flush();
            }else System.out.println("no_se_anulo_sol_imp");                                   
        } catch (Exception e) {
            verlog.warn("anularSolicitudServicioImpugnacionNoConfirmado " + e.getMessage(), e);
            throw new RuntimeException(e);
        } finally {
            Sesion.cerrarSession(s);
        }        
    }
    
    @Override
    public void anularRegistroClienteOficinaVirtualNoConfirmado(Long idCorrClienteOficinaVirtual) {
        Session s = null;        
        try {
            s = Sesion.getSesionConsultasComercial();
            System.out.println("anularRegistroClienteOficinaVirtualNoConfirmado");            
            TbClienteOficinaVirtual tbClienteOficinaVirtual = administrarSolicitudesDAOLocal.buscarTbClienteOficinaVirtual(s, idCorrClienteOficinaVirtual);            
            System.out.println("======== tbClienteOficinaVirtual : " + tbClienteOficinaVirtual.toString());
            if(tbClienteOficinaVirtual.getFlagConfirmado() != Boolean.TRUE){
                System.out.println("se_anulo_registro_cliente_oficina_virtual");                                
                tbClienteOficinaVirtual.setFechaAnulacionRegistro(Calendar.getInstance().getTime());
                tbClienteOficinaVirtual.setIdUsuarioAnulacion(Parametro.idUsuarioSistema_USUARIO_SISTEMA_1.getVal());                
                s.update(tbClienteOficinaVirtual);
                s.flush();
            }else System.out.println("no_anulo_registro_cliente_oficina_virtual");                                   
        } catch (Exception e) {
            verlog.warn("anularRegistroClienteOficinaVirtualNoConfirmado " + e.getMessage(), e);
            throw new RuntimeException(e);
        } finally {
            Sesion.cerrarSession(s);
        }        
    }
    
    @Override
    public void anularSolicitudServicio(long numSolicitud, String motivo) {
        Session s = null;
        Transaction tx = null;
        try {
            s = Sesion.getSesionComercial();
            String idUsuarioAnulacion;
            TbSolicitudServicio tbSolicitudServicio = administrarSolicitudesDAOLocal.buscarSolicitudServicio(s, numSolicitud);
            evaluarSolicitudParaAnular(tbSolicitudServicio);
            Date fechaActual = Calendar.getInstance().getTime();
            idUsuarioAnulacion = servicioUsuario.getDniUsuarioPlataforma();
            tbSolicitudServicio.setDniUsuarioAnulacion(idUsuarioAnulacion);
            tbSolicitudServicio.setFechaAnulacion(fechaActual);
            tbSolicitudServicio.setMotivoAnulacion(motivo);
            tbSolicitudServicio.setIdEstadoAtencionT(Parametro.IdEstadoAtencionSolicitudT_ANULADO.getVal());            
            tx = s.beginTransaction();
            tx.begin();
            //s.update(tbSolicitudServicio);
            Collection<TbReciboColateral> tbReciboColateralCollection = tbSolicitudServicio.getTbReciboColateralCollection();

            if (tbReciboColateralCollection != null && !tbReciboColateralCollection.isEmpty()) {
                for (TbReciboColateral tbReciboColateral : tbReciboColateralCollection) {
                    tbReciboColateral.setIdEstadoReciboT(Parametro.IdEstadoPagoRC_ANULADO.getInt());
                    s.update(tbReciboColateral);
                    anularFacturacionCargosDeReciboColateral(s, tbReciboColateral);
                    if (tbReciboColateral.getNumInscripcion() != null)
                        registrarAnulacionRecibo_CuentaCorriente(s, tbReciboColateral);                    
                }
            }
            businessBeanBindingRecaudacionLocal.anularReaperturaCorte(s, tbSolicitudServicio);
            businessBeanBindingRecaudacionLocal.anularCorteAPeticion(s, tbSolicitudServicio);                        
            anularAccionDeSolicitud(s, tbSolicitudServicio, idUsuarioAnulacion);
            
            TbSeguimientoSolicitudServicio tbSeguimientoSolicitudServicioUltSeg = administrarSolicitudesDAOLocal.buscarUltimoSeguimientoSolicitudServicio(s, numSolicitud);
            TbSeguimientoSolicitudServicio tbSeguimientoSolicitudServicio = new TbSeguimientoSolicitudServicio();
            if(!tbSeguimientoSolicitudServicioUltSeg.getIdAreaSiguienteT().equals(Parametro.IdArea_COMERCIALIZACION.getVal())){                 
                tbSeguimientoSolicitudServicio.setFechaSeguimiento(fechaActual);
                tbSeguimientoSolicitudServicio.setFechaTareaRealizada(fechaActual);
                tbSeguimientoSolicitudServicio.setIdAreaActualT(tbSeguimientoSolicitudServicioUltSeg.getIdAreaSiguienteT());
                tbSeguimientoSolicitudServicio.setIdAreaSiguienteT(Parametro.IdArea_COMERCIALIZACION.getVal());
                tbSeguimientoSolicitudServicio.setIdUsuario(servicioUsuario.getDniUsuarioPlataforma());
                tbSeguimientoSolicitudServicio.setTareaAreaActual("ANULADA POR MOTIVO: " + motivo);
                tbSeguimientoSolicitudServicio.setTareaAreaSiguiente("ARCHIVAR");
                tbSeguimientoSolicitudServicio.setTbSolicitudServicio(tbSolicitudServicio);
                s.save(tbSeguimientoSolicitudServicio);
                s.flush();
            }
            
            tbSeguimientoSolicitudServicio = new TbSeguimientoSolicitudServicio();
            tbSeguimientoSolicitudServicio.setFechaSeguimiento(fechaActual);
            tbSeguimientoSolicitudServicio.setFechaTareaRealizada(fechaActual);
            tbSeguimientoSolicitudServicio.setIdAreaActualT(tbSeguimientoSolicitudServicioUltSeg.getIdAreaSiguienteT());
            tbSeguimientoSolicitudServicio.setIdAreaSiguienteT(Parametro.IdArea_CLIENTE.getVal());
            tbSeguimientoSolicitudServicio.setIdUsuario(servicioUsuario.getDniUsuarioPlataforma());
            tbSeguimientoSolicitudServicio.setTareaAreaActual("ANULADA POR MOTIVO: " + motivo);
            tbSeguimientoSolicitudServicio.setTareaAreaSiguiente("ARCHIVAR");
            tbSeguimientoSolicitudServicio.setTbSolicitudServicio(tbSolicitudServicio);            
            s.save(tbSeguimientoSolicitudServicio);
            s.flush();
            tbSolicitudServicio.setFechaSeguimientoUlt(fechaActual);
            tbSolicitudServicio.setNumSeguimientoUlt(tbSeguimientoSolicitudServicio.getNumSeguimiento());
            List<TbSolicitudServiciosSolicitados> tbSolicitudServiciosSolicitadoses = administrarSolicitudesDAOLocal.buscarSolicitudServiciosSolicitados(s, numSolicitud);
            TbSolicitudServiciosSolicitados tbSolicitudServiciosSolicitados = tbSolicitudServiciosSolicitadoses.get(0);
            if (Parametro.SERVICIO_SolicitudReclamo.getInt() == tbSolicitudServiciosSolicitados.getTbSolicitudServiciosSolicitadosPK().getNumServicio()){
                TbSolicitudServicioReclamo tbSolicitudServicioReclamo = tbSolicitudServicio.getTbSolicitudServicioReclamo();
                if(tbSolicitudServicioReclamo != null) {
                    tbSolicitudServicioReclamo.setIdEstadoAtencionT(Parametro.IdEstadoAtencionSolicitudT_ANULADO.getVal());            
                    s.update(tbSolicitudServicioReclamo);
                    s.flush();
                }
            }
            s.update(tbSolicitudServicio);
            s.flush();
            registrarComportamientoComercialAnularSolicitud(s, tbSolicitudServicio);            
            tx.commit();
        } catch (ExceptionComercial ec) {            
            throw ec;
        } catch (Exception e) {
            verlog.warn("anularSolicitudServicio " + e.getMessage(), e);
            if (tx != null) tx.rollback();            
            throw new RuntimeException(e);
        } finally {
            Sesion.cerrarSession(s);
        }
    }

    @Override
    public void anularFacturacionCargosDeReciboColateral(Session s, TbReciboColateral tbReciboColateral) {
        Collection<TbCargosSuministro> collectionCargos = tbReciboColateral.getTbCargosSuministroCollection();
        for (TbCargosSuministro tbCargosSuministro : collectionCargos) {
            tbCargosSuministro.setIdEstadoCargoT(Parametro.IdEstadoCargoSuministro_POR_FACTURAR.getVal());
            tbCargosSuministro.setTbReciboColateral(null);
            s.update(tbCargosSuministro);            
        }
    }

    @Override
    public void registrarAnulacionRecibo_CuentaCorriente(Session s, TbReciboColateral tbReciboColateral) throws RuntimeException {
        Date now = new Fecha().getDate();
        long numInscripcion = tbReciboColateral.getNumInscripcion();
        
        TbCuentaCorrienteDetalle corrienteDetalle_actual = s.createNativeQuery("from TbCuentaCorrienteDetalle as o where o.tbCuentaCorriente.numInscripcion=? order by o.idCorrTbCuentaCorrienteDetalle desc limit 1", TbCuentaCorrienteDetalle.class)
        		.setParameter(0, numInscripcion)
        		.setMaxResults(1)
        		.uniqueResult();
        
        
        if (corrienteDetalle_actual != null) {//Si corrienteDetalle_actual es nulo quiere decir que suministro aún no existe
            TbCuentaCorrienteDetalle ccd = new TbCuentaCorrienteDetalle();
            ccd.setFecha(now);
            ccd.setHora(now);
            ccd.setTbCuentaCorriente(new TbCuentaCorriente(numInscripcion));
            ccd.setTbReciboColateral(tbReciboColateral);
            ccd.setIdCorrConceptoCuentaCorriente(Parametro.IdConceptoCTACTE_ANULACION_COLATERAL.getInt());
            ccd.setMontoCargo(BigDecimal.ZERO);
            ccd.setMontoAbono(tbReciboColateral.getTotalPendiente());
            ccd.setMontoSaldo(corrienteDetalle_actual.getMontoSaldo().add(ccd.getMontoCargo()).subtract(ccd.getMontoAbono()));
            verlog.debug("ANULACION DE RECIBO " + tbReciboColateral.toString() + " EN CTA CTE DE SUMINISTRO " + tbReciboColateral.getNumInscripcion());
            s.save(ccd);
            s.flush();
            verlog.debug("salio");
        }        
    }

    @Override
    public TO_SolicitudServicioMin buscarSolicitudServicioAnular(long numSolicitud) {
        TO_SolicitudServicioMin tossm = null;
        Session s = null;
        try {
            s = Sesion.getSesionComercial();
            TbSolicitudServicio tbSolicitudServicio = administrarSolicitudesDAOLocal.buscarSolicitudServicio(s, numSolicitud);
            evaluarSolicitudParaAnular(tbSolicitudServicio);

            Parametro estadoAtencionSolicitud = Parametro.getEstadoAtencionSolicitud(tbSolicitudServicio.getIdEstadoAtencionT());

            tossm = new TO_SolicitudServicioMin();
            tossm.setEstadoSolicitud(estadoAtencionSolicitud.toTO_ObjetoTipo());
            tossm.setFechaEmision((new Fecha(tbSolicitudServicio.getFecha())).getFecha());
            tossm.setNumSolicitud(numSolicitud);

            Collection<TbSolicitudDatosComplementarios> tbSolicitudDatosComplementariosCollection = tbSolicitudServicio.getTbSolicitudDatosComplementariosCollection();
            if (tbSolicitudDatosComplementariosCollection != null && !tbSolicitudDatosComplementariosCollection.isEmpty()) {
                for (TbSolicitudDatosComplementarios solicitante : tbSolicitudDatosComplementariosCollection) {
                    TbSolicitudDatosComplementariosPK pk = solicitante.getTbSolicitudDatosComplementariosPK();
                    String idTipoComplementoSolicitudT = pk.getIdTipoComplementoSolicitudT();
                    if (Parametro.IdTipoComplementoSolicitudT_SOLICITANTE.compare(idTipoComplementoSolicitudT)) {
                        tossm.setDireccionSolicitante(solicitante.getDireccion());
                        tossm.setNombreSolicitante(Funciones.getNombreCompleto(solicitante.getNombre(), solicitante.getApellidoPaterno(), solicitante.getApellidoMaterno()));
                        tossm.setNumDocSolicitante(solicitante.getCodigoCliente());
                    }
                }
            }

            Collection<TbReciboColateral> tbReciboColateralCollection = tbSolicitudServicio.getTbReciboColateralCollection();
            if (tbReciboColateralCollection != null && !tbReciboColateralCollection.isEmpty()) {
                List<TbReciboColateral> recibos = new ArrayList<TbReciboColateral>(tbReciboColateralCollection);
                TbReciboColateral tbReciboColateral = recibos.get(0);
                Parametro estadoPagoRC = Parametro.getEstadoPagoRC((short) tbReciboColateral.getIdEstadoReciboT());
                String recibo = tbReciboColateral.getReccolSerie() + "-" + tbReciboColateral.getReccolCodigo() + "-" + tbReciboColateral.getReccolVerificacion();

                tossm.setReciboColateral(recibo);
                tossm.setEstadoRecibo(estadoPagoRC.toTO_ObjetoTipo());
                tossm.setFechaVencimientoRecibo((new Fecha(tbReciboColateral.getFechaVencimiento())).getFecha());
            }
        } finally {
            Sesion.cerrarSession(s);
        }
        return tossm;
    }

    @Override
    public void actualizarDocumentosAdjuntosSolicitud(TO_DocumentoAdjuntosSolicitud todas) {
        Session s = null;
        Transaction tx = null;
        try {
            s = Sesion.getSesionComercial();
            TbSolicitudServicio tbSolicitudServicio = administrarSolicitudesDAOLocal.buscarSolicitudServicio(s, todas.getNumSolicitud());
            if (tbSolicitudServicio == null) {
                throw new ExceptionComercial("SOLICITUD DE SERVICIO " + todas.getNumSolicitud() + " NO ENCOTRADA");
            } else if (Parametro.IdEstadoAtencionSolicitudT_ANULADO.compare(tbSolicitudServicio.getIdEstadoAtencionT())) {
                throw new ExceptionComercial("SOLICITUD DE SERVICIO " + todas.getNumSolicitud() + " SE ENCUENTRA ANULADA");
            }

            tx = s.beginTransaction();
            tx.begin();
            List<DatosAdjuntosSolicitud> listaDatosAdjuntosSolicitud = todas.getListaDatosAdjuntosSolicitud();
            Collection<TbSolicitudDocumentosAdjuntos> tbSolicitudDocumentosAdjuntosCollection = tbSolicitudServicio.getTbSolicitudDocumentosAdjuntosCollection();
            forda:
            for (DatosAdjuntosSolicitud da : listaDatosAdjuntosSolicitud) {
                verlog.debug("DatosAdjuntosSolicitud UPD: " + da.toString());
                for (TbSolicitudDocumentosAdjuntos tbdaUp : tbSolicitudDocumentosAdjuntosCollection) {
                    if (tbdaUp.getIdSolicitudTipoDocumentoT().equals(da.getIdDato())) {
                        boolean up = false;
                        if (tbdaUp.getFecha() == null) {
                            if (da.getFecha() != null) {
                                Date date = new Fecha(da.getFecha()).getDate();
                                tbdaUp.setFecha(date);
                                up = true;
                            }
                        }
                        if (tbdaUp.getLugar() == null || tbdaUp.getLugar().isEmpty()) {
                            if (da.getLugar() != null) {
                                tbdaUp.setLugar(da.getLugar());
                                up = true;
                            }
                        }
                        if (da.getFlagRecibido() != null) {
                            if (tbdaUp.isFlagRecibido() == null || tbdaUp.isFlagRecibido() != da.getFlagRecibido()) {
                                tbdaUp.setFlagRecibido(da.getFlagRecibido());
                                up = true;
                            }
                        }
                        if (up) {
                            s.update(tbdaUp);
                            s.flush();
                        }
                        continue forda;
                    }
                }
                TbSolicitudDocumentosAdjuntos tbdaNew = new TbSolicitudDocumentosAdjuntos();
                tbdaNew.setTbSolicitudServicio(tbSolicitudServicio);
                if (da.getIdDato() != null && !da.getIdDato().isEmpty()) {
                    tbdaNew.setIdSolicitudTipoDocumentoT(da.getIdDato());
                } else {
                    throw new ExceptionComercial("DEBE INGRESAR UN ID DE DOCUMENTO ADJUNTO");
                }
                if (da.getNumero() != null) {
                    tbdaNew.setNumeroDocumento(da.getNumero());
                }
                if (da.getFecha() != null) {
                    Date date = new Fecha(da.getFecha()).getDate();
                    tbdaNew.setFecha(date);
                }
                if (da.getLugar() != null) {
                    tbdaNew.setLugar(da.getLugar());
                }
                tbdaNew.setFlagRecibido(da.getFlagRecibido());
                s.save(tbdaNew);
                s.flush();
            }
            tx.commit();
        } catch (Exception e) {
            verlog.warn("actualizarDocumentosAdjuntosSolicitud " + e.getMessage(), e);
            if (tx != null) {
                tx.rollback();
            }
            throw new RuntimeException(e);
        } finally {
            Sesion.cerrarSession(s);
        }
    }

    @Override
    public SolicitudAtencion buscarDatosSolicitudAtencion(Long numSolicitud) throws RuntimeException {
        SolicitudAtencion sa = null;
        TbSolicitudServicio tbSolicitudServicio = null;
        Session s = null;
        try {
            s = Sesion.getSesionComercial();
            tbSolicitudServicio = administrarSolicitudesDAOLocal.buscarSolicitudServicio(s, numSolicitud);
            if (tbSolicitudServicio == null) {
                throw new ExceptionAdministrarSolicitudes("NO EXISTE SOLICITUD");
            }

            if (Parametro.IdEstadoAtencionSolicitudT_ANULADO.compare(tbSolicitudServicio.getIdEstadoAtencionT())) {
                throw new ExceptionAdministrarSolicitudes("SOLICITUD NUM. " + numSolicitud + " SE ENCUENTRA ANULADA");
            }

            if (Parametro.IdEstadoAtencionSolicitudT_ATENDIDO.compare(tbSolicitudServicio.getIdEstadoAtencionT())) {
                throw new ExceptionAdministrarSolicitudes("SOLICITUD NUM. " + numSolicitud + " YA HA TERMINADO SU PROCESO");
            }
            
            if (Parametro.IdEstadoAtencionSolicitudT_NO_CONFIRMADO.compare(tbSolicitudServicio.getIdEstadoAtencionT())) {
                throw new ExceptionAdministrarSolicitudes("SOLICITUD NUM. " + numSolicitud + " SE ENCUENTRA NO CONFIRMADA");
            }
            
            //TbFactibilidad tbFactibilidad = null; //tbSolicitudServicio.getTbFactibilidad();
            List<TbFactibilidad> listaTbFactibilidad = new ArrayList<TbFactibilidad>(tbSolicitudServicio.getTbFactibilidad());
            TbFactibilidad tbFactibilidad = null;
            
            if (!listaTbFactibilidad.isEmpty()) {
                Collections.sort(listaTbFactibilidad, new Comparator<TbFactibilidad>() {
                    @Override
                    public int compare(TbFactibilidad o1, TbFactibilidad o2) {
                        return o2.getNumFactibilidad().compareTo(o1.getNumFactibilidad());
                    }
                });
                tbFactibilidad = listaTbFactibilidad.get(0);
            }
            
            if (tbFactibilidad != null) {
                if (tbFactibilidad.getCoaguaResultadoFactibilidad() || tbFactibilidad.getCodesaResultadoFactibilidad()) {
                    Boolean solicitudConFactibilidadTienePredio = administrarSolicitudesDAOLocal.buscarSolicitudConFactibilidadPredio(s, numSolicitud);
                    if (!solicitudConFactibilidadTienePredio) throw new ExceptionAdministrarSolicitudes("SOLICITUD NUM. " + numSolicitud + " CON FACTIBILIDAD NUM. " + tbFactibilidad.getNumFactibilidad() + "  TIENE FACTIBILIDAD POSITIVA PERO NO TIENE PREDIO REGISTRADO");                    
                }
            }

            if (Parametro.IdEstadoAtencionSolicitudT_EN_ATENCION.compare(tbSolicitudServicio.getIdEstadoAtencionT()) || Parametro.IdEstadoAtencionSolicitudT_RECEPCIONADO.compare(tbSolicitudServicio.getIdEstadoAtencionT())) {
                TbSuministro tbSuministro = tbSolicitudServicio.getTbSuministro();
                String servicios = administrarSolicitudesDAOLocal.buscarServicios_SolicitudSep(s, numSolicitud);
                if (servicios == null || servicios.isEmpty()) throw new ExceptionAdministrarSolicitudes("SOLICITUD NUM. " + numSolicitud + " NO TIENE SERVICIOS");                
                String codiCatastral = "";
                String idCliente = "";
                String nombreCliente = "";
                int provincia;
                int distrito;
                String direccionPredio = "";
                String direccionSolicitante = "";
                String descEstablecimiento = "";
                if (tbSolicitudServicio.getTbSolicitudClienteRucEstablecimiento() != null) {
                    descEstablecimiento = tbSolicitudServicio.getTbSolicitudClienteRucEstablecimiento().getRazonSocial();
                }
                if (tbSuministro != null) {
                    codiCatastral = Funciones.generarCodigoCatastral(tbSuministro.getIdProvincia(), tbSuministro.getIdDistrito(), tbSuministro.getIdSector(), tbSuministro.getIdManzana(), tbSuministro.getLote(), tbSuministro.getSublote());
                    TbCliente tbCliente = administrarSuministroDaoLocal.buscarPropietario(s, tbSuministro.getNumInscripcion());
                    idCliente = tbCliente.getTbClientePK().getIdCliente();
                    nombreCliente = tbSuministro.getNombreTitularSuministro();
                    provincia = tbSolicitudServicio.getTbSuministro().getIdProvincia();
                    distrito = tbSolicitudServicio.getTbSuministro().getIdDistrito();
                    TbDistrito tbDistrito = servicioListas.buscarDistrito(provincia, distrito);
                    direccionPredio = tbSuministro.getDireccionPredio() + ", " + tbDistrito.getDescripcionDistrito() + "-" + tbDistrito.getTbProvincia().getDescripcionProvincia();
                } else {
                    Collection<TbSolicitudDatosComplementarios> tbSolicitudDatosComplementariosCollection = tbSolicitudServicio.getTbSolicitudDatosComplementariosCollection();
                    List<TbSolicitudDatosComplementarios> lista = new ArrayList<TbSolicitudDatosComplementarios>(tbSolicitudDatosComplementariosCollection);
                    codiCatastral = "NO ASIGNADO";

                    for (TbSolicitudDatosComplementarios tbSolicitudDatosComplementarios : lista) {
                        if (tbSolicitudDatosComplementarios.getTbSolicitudDatosComplementariosPK().getIdTipoComplementoSolicitudT().equals(Parametro.IdTipoComplementoSolicitudT_PREDIO.toString())) {
                            provincia = tbSolicitudDatosComplementarios.getIdProvincia();
                            distrito = tbSolicitudDatosComplementarios.getIdDistrito();
                            direccionPredio = tbSolicitudDatosComplementarios.getDireccion() + ", " + servicioListas.buscarDistrito(provincia, distrito).getDescripcionDistrito() + "-" + servicioListas.buscarProvincia(provincia).getDescripcionProvincia();
                        }
                        if (tbSolicitudDatosComplementarios.getTbSolicitudDatosComplementariosPK().getIdTipoComplementoSolicitudT().equals(Parametro.IdTipoComplementoSolicitudT_SOLICITANTE.toString())) {
                            idCliente = (tbSolicitudDatosComplementarios.getCodigoCliente() == null) ? " " : tbSolicitudDatosComplementarios.getCodigoCliente();
                            String apePaterno = tbSolicitudDatosComplementarios.getApellidoPaterno();
                            String apeMaterno = tbSolicitudDatosComplementarios.getApellidoMaterno();
                            String nombreUser = tbSolicitudDatosComplementarios.getNombre();
                            nombreCliente = idCliente + " - " + Funciones.getNombreCompleto(nombreUser, apePaterno, apeMaterno);
                            provincia = tbSolicitudDatosComplementarios.getIdProvincia();
                            distrito = tbSolicitudDatosComplementarios.getIdDistrito();
                            direccionSolicitante = tbSolicitudDatosComplementarios.getDireccion() + ", " + servicioListas.buscarDistrito(provincia, distrito).getDescripcionDistrito() + "-" + servicioListas.buscarProvincia(provincia).getDescripcionProvincia();
                        }
                    }
                }
                Parametro estadoSolicitud = Parametro.getEstadoAtencionSolicitud(tbSolicitudServicio.getIdEstadoAtencionT());
                sa = new SolicitudAtencion();
                sa.setEstadoSolicitud(estadoSolicitud.toTO_ObjetoTipo());
                sa.setCodCatastral(codiCatastral);
                sa.setDireccion(direccionPredio.indexOf("null") > -1 ? direccionSolicitante : direccionPredio);
                sa.setNombreCliente(nombreCliente);
                sa.setServSolicitado(servicios);
                sa.setNumSolicitud(numSolicitud);
                sa.setDescripcionEstablecimiento(descEstablecimiento);
            }
        } catch (ExceptionComercial ec) {
//            verlog.warn("buscarDatosSolicitudAtencion ---" + ec.toString(), ec);
            throw ec;
        } finally {
            Sesion.cerrarSession(s);
        }
        return sa;
    }

    @Override
    public boolean validarAsientoDeServicio(int numServicio) {
        Session s = null;
        boolean validacion = false;
        try {
            s = Sesion.getSesionComercial();
            validacion = administrarSolicitudesDAOLocal.tieneAsientoServicioFactColaCob(s, numServicio);
        } catch (Exception e) {
            verlog.warn("validarAsientoDeServicio " + e.getMessage(), e);
            throw new RuntimeException(e);
        } finally {
            Sesion.cerrarSession(s);
        }
        return validacion;
    }

    @Override
    public ObjetoRegistrarSolicitudServicio facturarCargosCtaCte(long suministro, long[] cargos) throws Exception, ExceptionComercial {
        Session s = null;
        ObjetoRegistrarSolicitudServicio orss = null;
        List<TbCargosSuministro> listaCargos = null;
        boolean exitoIngresoSolicitud = false;
        try {
            s = Sesion.getSesionComercial();
            TbSuministro tbSuministro = administrarSuministroDAOLocal.buscarSuministro(s, suministro);
            bussinessSuministroLocal.verificarSuministro(tbSuministro);
            this.validandoCierreOficinaDeRecaudacion(s, tbSuministro.getIdProvincia(), tbSuministro.getIdDistrito());
            listaCargos = getListCargosParaFacturar(s, cargos);
            orss = getObjetoRegistrarSolicitudServicioParaFacturarCargos(s, tbSuministro, listaCargos);
        } finally {
            Sesion.cerrarSession(s);
        }
        if (orss != null) {
            try {
                registroSolicitudesLocal.registrarSolicitudServicioColateral(orss);
                exitoIngresoSolicitud = Boolean.TRUE;
            } catch (ExceptionComercial ec) {
                exitoIngresoSolicitud = Boolean.FALSE;
                verlog.warn("ERRORR *******" + ec);
                throw ec;
            } catch (Exception ex) {
                exitoIngresoSolicitud = Boolean.FALSE;
                verlog.warn("ERRORR *******" + ex);
                throw new RuntimeException(ex);
            }
        }
        if (exitoIngresoSolicitud) {
            actualizarCargosFacturados(cargos, orss);
        }
        return orss;
    }

    @Override
    public ObjetoRegistrarSolicitudServicio facturarCorteReaperturaParaConvenio(long suministro, long[] aservicios) {
        Session s = null;
        ObjetoRegistrarSolicitudServicio orss = null;
        try {
            s = Sesion.getSesionComercial();
            TbSuministro tbSuministro = administrarSuministroDAOLocal.buscarSuministro(s, suministro);
            bussinessSuministroLocal.verificarSuministro(tbSuministro);
            List<TbServicio> servicios = getServicios(s, aservicios);
            orss = getObjetoRegistrarSolicitudServicioParafacturarCorteReaperturaParaConvenio(s, tbSuministro, servicios);
        } finally {
            Sesion.cerrarSession(s);
        }
        if (orss != null) {
            try {
                registroSolicitudesLocal.registrarSolicitudServicioColateral(orss);
            } catch (Exception ex) {
                verlog.warn("ERRORR *******" + ex);
                throw new RuntimeException(ex);
            }
        }
        return orss;
    }

    @Override
    public ObjetoRegistrarSolicitudServicio registrarSolicitudReaperturaProxMes(long suministro, long[] aservicios) {
        Session s = null;
        ObjetoRegistrarSolicitudServicio orss = null;
//        boolean exitoIngresoSolicitud = false;
        try {
            s = Sesion.getSesionComercial();
            TbSuministro tbSuministro = administrarSuministroDAOLocal.buscarSuministro(s, suministro);
            bussinessSuministroLocal.verificarSuministro(tbSuministro);
            List<TbServicio> servicios = getServicios(s, aservicios);
            orss = getObjetoRegistrarSolicitudServicioGenerico(s, tbSuministro, servicios);
            orss.setGeneraReciboColateral(Boolean.FALSE);
            orss.setAreaDerivar(Parametro.IdArea_COBRANZA.getVal());
        } finally {
            Sesion.cerrarSession(s);
        }
        if (orss != null) {
            try {
                registroSolicitudesLocal.registrarSolicitudServicioSinCosto(orss);
//                exitoIngresoSolicitud = true;
            } catch (Exception ex) {
//                exitoIngresoSolicitud = false;
                verlog.warn("ERRORR *******" + ex);
                throw new RuntimeException(ex);
            }
        }
        return orss;
    }

    @Override
    public ObjetoRegistrarSolicitudServicio registrarSolicitudReaperturaSimple(long suministro, long[] aservicios) {
        Session s = null;
        ObjetoRegistrarSolicitudServicio orss = null;
//        boolean exitoIngresoSolicitud = false;
        try {
            s = Sesion.getSesionComercial();
            TbSuministro tbSuministro = administrarSuministroDAOLocal.buscarSuministro(s, suministro);
            bussinessSuministroLocal.verificarSuministro(tbSuministro);
            List<TbServicio> servicios = getServicios(s, aservicios);
            orss = getObjetoRegistrarSolicitudServicioGenerico(s, tbSuministro, servicios);
            orss.setGeneraReciboColateral(Boolean.TRUE);
            orss.setAreaDerivar(Parametro.IdArea_COBRANZA.getVal());//se cambia de area COBRANZA a pedido de MAC
            orss.getTbSolicitudServicio().setIdEstadoPagoT(Parametro.IdEstadoPagoSolicitudT_EMITIDA.getInt());
            orss.getTbSolicitudServicio().setIdEstadoAtencionT(Parametro.IdEstadoAtencionSolicitudT_RECEPCIONADO.getVal());
        } finally {
            Sesion.cerrarSession(s);
        }
        if (orss != null) {
            try {
                registroSolicitudesLocal.registrarSolicitudServicioColateral(orss);
//                exitoIngresoSolicitud = true;
            } catch (Exception ex) {
//                exitoIngresoSolicitud = false;
                verlog.warn("ERRORR *******" + ex);
                throw new RuntimeException(ex);
            }
        }
        return orss;
    }

    private List<TbServicio> getServicios(Session s, long[] servicios) {
        List<TbServicio> listaServicios = new ArrayList<TbServicio>();
        for (long numServicio : servicios) {
            TbServicio tbServicio = tbServicioFacadeLocal.find(s, (int) numServicio);
            if (tbServicio == null) {
                throw new RuntimeException("SERVICIO " + numServicio + " NO EXISTE");
            }
            listaServicios.add(tbServicio);
        }
        return listaServicios;
    }

    private void actualizarCargosFacturados(long[] cargos, ObjetoRegistrarSolicitudServicio orss) {
        Session s = null;
        try {
            s = Sesion.getSesionComercial();
            List<TbCargosSuministro> listaCargos = getListCargosParaFacturar(s, cargos);
            for (TbCargosSuministro tbCargosSuministro : listaCargos) {
                tbCargosSuministro.setIdEstadoCargoT(Parametro.IdEstadoCargoSuministro_EMITIDO_REC.getVal());
                tbCargosSuministro.setTbReciboColateral(orss.getTbReciboColateralGenerado());
                verlog.debug("ACTUALIZANDO *******" + tbCargosSuministro.toString());
                s.update(tbCargosSuministro);
            }
            s.flush();
        } finally {
            Sesion.cerrarSession(s);
        }
    }

    private ObjetoRegistrarSolicitudServicio getObjetoRegistrarSolicitudServicioParaFacturarCargos(Session s, TbSuministro tbSuministro, List<TbCargosSuministro> listaCargos) {
        String observacion = getObservaciónParaFacturarCargos(listaCargos);
        List<ServicioSolicitado> listaServiciosSolicitados = getListServicioSolicitadoParaFacturarCargos(s, listaCargos);
        TbSolicitudServicio tbSolicitudServicio = getTbSolicitudServicioParaFacturar(tbSuministro, observacion);
        List<TbSolicitudDatosComplementarios> listaSolicitudDatosComplementarios = getListaTbSolicitudDatosComplementariosParaFacturarCargos(s, tbSuministro);
        ObjetoRegistrarSolicitudServicio objetoRegistrarSolicitudServicio = new ObjetoRegistrarSolicitudServicio();
        objetoRegistrarSolicitudServicio.setTbSolicitudServicio(tbSolicitudServicio);
        objetoRegistrarSolicitudServicio.setFecha_vencimiento(Calendar.getInstance().getTime());
        objetoRegistrarSolicitudServicio.setListaServicioSolicitados(listaServiciosSolicitados);
        objetoRegistrarSolicitudServicio.setTbSolicitudDatosComplementarioses(listaSolicitudDatosComplementarios);
        objetoRegistrarSolicitudServicio.setEstablecimiento("");
        objetoRegistrarSolicitudServicio.setAreaDerivar(Parametro.IdArea_COMERCIALIZACION.getVal());
        objetoRegistrarSolicitudServicio.setListaDocumentosAdjuntos(new ArrayList<DatosAdjuntosSolicitud>(0));
        return objetoRegistrarSolicitudServicio;
    }

    private ObjetoRegistrarSolicitudServicio getObjetoRegistrarSolicitudServicioParafacturarCorteReaperturaParaConvenio(Session s, TbSuministro tbSuministro, List<TbServicio> listTbServicio) {
        String observacion = getObservaciónParaFacturarServicios(listTbServicio);
        List<ServicioSolicitado> listaServiciosSolicitados = getListServicioSolicitadoDesdeServicios(s, listTbServicio);
        TbSolicitudServicio tbSolicitudServicio = getTbSolicitudServicioParaFacturar(tbSuministro, observacion);
        List<TbSolicitudDatosComplementarios> listaSolicitudDatosComplementarios = getListaTbSolicitudDatosComplementariosParaFacturarCargos(s, tbSuministro);
        ObjetoRegistrarSolicitudServicio objetoRegistrarSolicitudServicio = new ObjetoRegistrarSolicitudServicio();
        objetoRegistrarSolicitudServicio.setTbSolicitudServicio(tbSolicitudServicio);
        objetoRegistrarSolicitudServicio.setFecha_vencimiento(Calendar.getInstance().getTime());
        objetoRegistrarSolicitudServicio.setListaServicioSolicitados(listaServiciosSolicitados);
        objetoRegistrarSolicitudServicio.setTbSolicitudDatosComplementarioses(listaSolicitudDatosComplementarios);
        objetoRegistrarSolicitudServicio.setEstablecimiento("");
        objetoRegistrarSolicitudServicio.setListaDocumentosAdjuntos(new ArrayList<DatosAdjuntosSolicitud>(0));
        objetoRegistrarSolicitudServicio.setSolicitaCorteYOReapertura(Boolean.FALSE);
        return objetoRegistrarSolicitudServicio;
    }

    private ObjetoRegistrarSolicitudServicio getObjetoRegistrarSolicitudServicioGenerico(Session s, TbSuministro tbSuministro, List<TbServicio> listTbServicio) {
        String observacion = getObservaciónParaFacturarServicios(listTbServicio);
        List<ServicioSolicitado> listaServiciosSolicitados = getListServicioSolicitadoDesdeServicios(s, listTbServicio);
        TbSolicitudServicio tbSolicitudServicio = getTbSolicitudServicioParaFacturar(tbSuministro, observacion);
        List<TbSolicitudDatosComplementarios> listaSolicitudDatosComplementarios = getListaTbSolicitudDatosComplementariosParaFacturarCargos(s, tbSuministro);
        ObjetoRegistrarSolicitudServicio objetoRegistrarSolicitudServicio = new ObjetoRegistrarSolicitudServicio();
        objetoRegistrarSolicitudServicio.setTbSolicitudServicio(tbSolicitudServicio);
        objetoRegistrarSolicitudServicio.setFecha_vencimiento(Calendar.getInstance().getTime());
        objetoRegistrarSolicitudServicio.setListaServicioSolicitados(listaServiciosSolicitados);
        objetoRegistrarSolicitudServicio.setTbSolicitudDatosComplementarioses(listaSolicitudDatosComplementarios);
        objetoRegistrarSolicitudServicio.setEstablecimiento("");
        objetoRegistrarSolicitudServicio.setAreaDerivar(Parametro.IdArea_COMERCIALIZACION.getVal());
        objetoRegistrarSolicitudServicio.setListaDocumentosAdjuntos(new ArrayList<DatosAdjuntosSolicitud>(0));
        objetoRegistrarSolicitudServicio.setGeneraReciboColateral(Boolean.TRUE);
        objetoRegistrarSolicitudServicio.setSolicitaCorteYOReapertura(Boolean.FALSE);
        return objetoRegistrarSolicitudServicio;
    }

    private String getObservacionParaServicios(List<TbServicio> listaServicios) {
        StringBuilder sb = new StringBuilder();
        sb.append("SERVICIOS: ");
        for (TbServicio tbServicio : listaServicios) {
            sb.append(tbServicio.getDescripcion());
            sb.append(", ");
        }
        verlog.debug("*******" + sb);
        return sb.toString();
    }

    private String getObservaciónParaFacturarServicios(List<TbServicio> listaServicios) {
        StringBuilder sb = new StringBuilder();
        sb.append("FACTURACIÓN ");
        sb.append(getObservacionParaServicios(listaServicios));
        verlog.debug("*******" + sb);
        return sb.toString();
    }

    private List<ServicioSolicitado> getListServicioSolicitadoParaFacturarCargos(Session s, List<TbCargosSuministro> listaCargos) {
        List<ServicioSolicitado> listaServiciosSolicitados = getNuevaListaServiciosSolicitadosFacturarCargos(listaCargos);
        llenarListaServiciosSolicitadosFacturarCargos(s, listaServiciosSolicitados, listaCargos);
        asignarCostoServiciosSolicitadosFacturarCargos(listaServiciosSolicitados);
        return listaServiciosSolicitados;
    }

    private List<ServicioSolicitado> getListServicioSolicitadoDesdeServicios(Session s, List<TbServicio> listaTbServicio) {
        List<ServicioSolicitado> listaServiciosSolicitados = new ArrayList<ServicioSolicitado>();
        for (TbServicio tbServicio : listaTbServicio) {
            ServicioSolicitado servicioSolicitado = new ServicioSolicitado();
            servicioSolicitado.setCantidad(1);
            if (tbServicio.getPrecio().compareTo(BigDecimal.ZERO) == -1) {
                servicioSolicitado.setCosto(BigDecimal.ZERO);
            } else {
                servicioSolicitado.setCosto(tbServicio.getPrecio());
            }
            servicioSolicitado.setNumServicio(tbServicio.getNumServicio());
            listaServiciosSolicitados.add(servicioSolicitado);
        }
        return listaServiciosSolicitados;
    }

    private List<ServicioSolicitado> getNuevaListaServiciosSolicitadosFacturarCargos(List<TbCargosSuministro> listaCargos) {
        List<ServicioSolicitado> listaServiciosSolicitados = new ArrayList<ServicioSolicitado>(listaCargos.size()) {
            @Override
            public boolean add(ServicioSolicitado servicioSolicitadoNuevo) {
                for (ServicioSolicitado servicioSolicitado : this) {
                    if (servicioSolicitado.getNumServicio() == servicioSolicitadoNuevo.getNumServicio()) {
                        servicioSolicitado.setCosto(servicioSolicitado.getCosto().add(servicioSolicitadoNuevo.getCosto()));
                        servicioSolicitado.setCantidad(servicioSolicitado.getCantidad() + servicioSolicitadoNuevo.getCantidad());
                        return true;
                    }
                }
                return super.add(servicioSolicitadoNuevo);
            }
        };
        return listaServiciosSolicitados;
    }

    private void llenarListaServiciosSolicitadosFacturarCargos(Session s, List<ServicioSolicitado> listaServiciosSolicitados, List<TbCargosSuministro> listaCargos) {
        for (TbCargosSuministro tbCargosSuministro : listaCargos) {
            ServicioSolicitado ss = new ServicioSolicitado();
            TbServicio tbServicio = getTbServicioCargo(s, tbCargosSuministro);
            ss.setCantidad(1);
            ss.setCosto(tbCargosSuministro.getMonto());
            ss.setNumServicio(tbServicio.getNumServicio());
            listaServiciosSolicitados.add(ss);
        }
    }

    private void asignarCostoServiciosSolicitadosFacturarCargos(List<ServicioSolicitado> listaServiciosSolicitados) {
        for (ServicioSolicitado servicioSolicitado : listaServiciosSolicitados) {
            BigDecimal nuevoCosto = servicioSolicitado.getCosto().divide(BigDecimal.valueOf(servicioSolicitado.getCantidad()), 6, RoundingMode.HALF_EVEN);
            servicioSolicitado.setCosto(nuevoCosto);
        }
    }

    private TbServicio getTbServicioCargo(Session s, TbCargosSuministro tbCargosSuministro) {
        TbServicio tbServicio;
        TbConceptos tbConceptos = tbCargosSuministro.getTbConceptos();
        if(tbCargosSuministro.getNumServicio() != null){
            
            tbServicio =
            	    s.createNamedQuery("TbServicio.findByNumServicio", TbServicio.class)
            	     .setParameter("numServicio", tbCargosSuministro.getNumServicio())
            	     .getSingleResult();
            
            
        }else{
            tbServicio = administrarSolicitudesDAOLocal.buscarServicioComoConcepto(s, tbConceptos.getIdConcepto());
        }
        
        return tbServicio;
    }

    private ArrayList<TbCargosSuministro> getListCargosParaFacturar(Session s, long[] cargos) {
        ArrayList<TbCargosSuministro> lista = new ArrayList<TbCargosSuministro>(cargos.length);
        try {
            for (long idCargo : cargos) {
                TbCargosSuministro tbCargosSuministro = administrarTablasDAOLocal.buscarTbCargo(s, idCargo);
                if (tbCargosSuministro == null) {
                    throw new RuntimeException("CARGO " + idCargo + " NO ENCONTRADO");
                }
                lista.add(tbCargosSuministro);
            }
        } catch (Exception ex) {
            throw new RuntimeException(ex);
        }
        return lista;
    }

    private TbSolicitudServicio getTbSolicitudServicioParaFacturar(TbSuministro tbSuministro, String observacion) {
        Date now = Calendar.getInstance().getTime();
        TbSolicitudServicio tbSolicitudServicio = new TbSolicitudServicio();
        tbSolicitudServicio.setIdProvincia(tbSuministro.getIdProvincia());
        tbSolicitudServicio.setIdDistrito(tbSuministro.getIdDistrito());
        tbSolicitudServicio.setFecha(now);
        tbSolicitudServicio.setIdEstadoPagoT(Parametro.IdEstadoPagoSolicitudT_SIN_PAGO.getInt());
        tbSolicitudServicio.setIdTipoSolicitanteT(Parametro.IdTipoSolicitanteT_TITULAR.getVal());
        tbSolicitudServicio.setIdMedidor(null);
        tbSolicitudServicio.setObservacion(observacion);
        tbSolicitudServicio.setImporte(null);
        tbSolicitudServicio.setIgv(null);
        tbSolicitudServicio.setTotal(null);
        tbSolicitudServicio.setRedondeo(null);
        tbSolicitudServicio.setFechaSeguimientoUlt(now);
        tbSolicitudServicio.setIdEstadoAtencionT(Parametro.IdEstadoAtencionSolicitudT_RECEPCIONADO.getVal());
        tbSolicitudServicio.setIdCategoria(null);
        tbSolicitudServicio.setIdCoaguaDiametroT(null);
        tbSolicitudServicio.setIdCodesaDiametroT(null);
        tbSolicitudServicio.setIdAreaSiguienteT(Parametro.IdArea_COBRANZA.getVal());
        tbSolicitudServicio.setIdUsuario(servicioUsuario.getDniUsuario());
        tbSolicitudServicio.setTbSuministro(tbSuministro);
        return tbSolicitudServicio;
    }

    private String getObservaciónParaFacturarCargos(List<TbCargosSuministro> listaCargos) {
        StringBuilder sb = new StringBuilder();
        sb.append("FACTURACIÓN CARGOS: ");
        Map<TbConceptos, ArrayList<TbCargosSuministro>> mapa = new HashMap<TbConceptos, ArrayList<TbCargosSuministro>>();
        fp:
        for (TbCargosSuministro tbCargosSuministro : listaCargos) {
            Set<TbConceptos> set = mapa.keySet();
            for (TbConceptos tbConceptos : set) {
                if (tbConceptos.getIdConcepto().longValue() == tbCargosSuministro.getTbConceptos().getIdConcepto().longValue()) {
                    mapa.get(tbConceptos).add(tbCargosSuministro);
                    continue fp;
                }
            }
            ArrayList<TbCargosSuministro> lista = new ArrayList<TbCargosSuministro>();
            lista.add(tbCargosSuministro);
            mapa.put(tbCargosSuministro.getTbConceptos(), lista);
        }
        verlog.debug("*******" + mapa);
        Set<Map.Entry<TbConceptos, ArrayList<TbCargosSuministro>>> set = mapa.entrySet();
        for (Map.Entry<TbConceptos, ArrayList<TbCargosSuministro>> entry : set) {
            ArrayList<TbCargosSuministro> lista = entry.getValue();
            List<String> listaMontos = new ArrayList<String>();
            for (TbCargosSuministro tbCargosSuministro : lista) {
                listaMontos.add(tbCargosSuministro.getMonto().setScale(2, RoundingMode.HALF_EVEN).toString());
            }
            String montosDel = StringUtils.arrayToDelimitedString(listaMontos.toArray(), ", ");
            sb.append(entry.getKey().getDescripcion());
            sb.append(" S./ ");
            sb.append("[");
            sb.append(montosDel);
            sb.append("]");
            sb.append(", ");
        }
        verlog.debug("*******" + sb);
        return sb.toString();
    }

    private List<TbSolicitudDatosComplementarios> getListaTbSolicitudDatosComplementariosParaFacturarCargos(Session s, TbSuministro tbSuministro) {
        List<TbSolicitudDatosComplementarios> lista = new ArrayList<TbSolicitudDatosComplementarios>(2);
        TbSolicitudDatosComplementarios solicitante = getSolicitanteParaFacturarCargos(s, tbSuministro, Parametro.IdTipoComplementoSolicitudT_SOLICITANTE.getVal());
        TbSolicitudDatosComplementarios predio = getSolicitanteParaFacturarCargos(s, tbSuministro, Parametro.IdTipoComplementoSolicitudT_PREDIO.getVal());
        lista.add(solicitante);
        lista.add(predio);
        return lista;
    }

    private TbSolicitudDatosComplementarios getSolicitanteParaFacturarCargos(Session s, TbSuministro tbSuministro, String IdTipoComplementoSolicitudT) {
        TbSuministroTitular tbSuministroTitular = administrarSuministroDAOLocal.buscarTbSuministroTitularDeSuministro(s, tbSuministro.getNumInscripcion());
        TbPredio tbPredio = tbSuministro.getTbPredio();
        if (tbPredio == null) {
            throw new RuntimeException("NO SE ENCONTRÓ PREDIO");
        }
        TbPredioDireccion tbPredioDireccion = tbPredio.getTbPredioDireccion();
        if (tbPredioDireccion == null) {
            throw new RuntimeException("NO SE ENCONTRÓ DIRECCIÓN DE PREDIO");
        }
        TbCliente tbCliente = tbSuministroTitular.getTbCliente();
        String nombreCompletoCliente = Funciones.getNombreCompleto(tbCliente.getNombreCliente(), tbCliente.getApellidoPaterno(), tbCliente.getApellidoMaterno());
        TbSolicitudDatosComplementarios tbSolicitudDatosComplementarios = new TbSolicitudDatosComplementarios();
        TbSolicitudDatosComplementariosPK pk = new TbSolicitudDatosComplementariosPK();
        pk.setIdTipoComplementoSolicitudT(IdTipoComplementoSolicitudT);
        tbSolicitudDatosComplementarios.setApellidoMaterno(tbCliente.getApellidoMaterno());
        tbSolicitudDatosComplementarios.setApellidoPaterno(tbCliente.getApellidoPaterno());
        tbSolicitudDatosComplementarios.setCelular(null);
        tbSolicitudDatosComplementarios.setCodigoCliente(tbCliente.getTbClientePK().getIdCliente());
        tbSolicitudDatosComplementarios.setDireccion(tbSuministro.getDireccionPredio());
        tbSolicitudDatosComplementarios.setEmail(null);
        tbSolicitudDatosComplementarios.setIdDistrito(tbPredioDireccion.getIdDistrito());
        tbSolicitudDatosComplementarios.setIdProvincia(tbPredioDireccion.getIdProvincia());
        tbSolicitudDatosComplementarios.setIdTipoDocumentoT(tbCliente.getTbClientePK().getIdTipoDocumentoT());
        tbSolicitudDatosComplementarios.setIdTipoEdificacionT(null);
        tbSolicitudDatosComplementarios.setIdTipoUsoT(null);
        tbSolicitudDatosComplementarios.setJuntaPropietarios(null);
        tbSolicitudDatosComplementarios.setLote(tbPredioDireccion.getLote());
        tbSolicitudDatosComplementarios.setManzana(tbPredioDireccion.getManzana());
        tbSolicitudDatosComplementarios.setNombre(tbCliente.getNombreCliente());
        tbSolicitudDatosComplementarios.setNombreCompletoCliente(nombreCompletoCliente);
        tbSolicitudDatosComplementarios.setNroMunicipal(tbPredioDireccion.getNumero());
        tbSolicitudDatosComplementarios.setNumVia(tbPredioDireccion.getIdVia());
        tbSolicitudDatosComplementarios.setNumZona(tbPredioDireccion.getIdZona());
        tbSolicitudDatosComplementarios.setPredioFormal(null);
        tbSolicitudDatosComplementarios.setPredioInscritoSunarp(null);
        tbSolicitudDatosComplementarios.setPropiedadHorizontal(null);
        tbSolicitudDatosComplementarios.setReferencia(tbPredioDireccion.getReferencia());
        tbSolicitudDatosComplementarios.setTbSolicitudDatosComplementariosPK(pk);
        tbSolicitudDatosComplementarios.setTbSolicitudServicio(null);
        tbSolicitudDatosComplementarios.setTelefono(null);
        tbSolicitudDatosComplementarios.setUnidadGranConsumo(null);
        tbSolicitudDatosComplementarios.setUnidadInmobiliaria(null);
        return tbSolicitudDatosComplementarios;
    }
    
    private void anularAccionDeSolicitud(Session s, TbSolicitudServicio solicitud, String idUsuarioAnulacion)throws Exception{
        TbAccion accion = registrarAccionesDAOLocal.buscarAccionDeSolicitud(s, solicitud.getNumSolicitud());
        String motivo;
        if(accion != null){
            motivo = String.format("ANULACIÓN DE ACCIÓN POR MOTIVO DE ANULACIÓN DE SOLICITUD DE SERVICIO %d", solicitud.getNumSolicitud());
            registrarAccionesDAOLocal.anularTbAccion(s, accion, motivo, idUsuarioAnulacion);
        }
    }
    
    private void registrarComportamientoComercialAnularSolicitud(Session s, TbSolicitudServicio solicitud) {
        TbSuministro suministro = solicitud.getTbSuministro();
        if(suministro != null){
            TbComportamientoComercial comportamientoComercial = new TbComportamientoComercial();
            comportamientoComercial.setDescripcion("SE ANULÓ SOLICITUD DE SERVICIO N° " + solicitud.getNumSolicitud() + " POR USUARIO " + servicioUsuario.getDniUsuarioPlataforma() + " - " + servicioUsuario.getUsuarioLogueadoPlataforma());
            comportamientoComercial.setFechaProceso(Calendar.getInstance().getTime());
            comportamientoComercial.setIdTipoAnexo(Parametro.IdAnexo_ANULACION_SOLICITUD_SERVICIO.getVal());
            comportamientoComercial.setNumAnexo(solicitud.getNumSolicitud().toString());
            comportamientoComercial.setTbSuministro(suministro);
            s.save(comportamientoComercial);
        }        
    }
    
    private void registrarComportamientoComercialSolicitudConfirmacionCambioTitular(Session s, TbSuministro  tbSuministro, TbSolicitudServicio tbSolicitudServicioCambioTitular, TbSolicitudServicio tbSolicitudServicioConfirmacionCambioTitular) {        
        TbComportamientoComercial comportamientoComercial = new TbComportamientoComercial();
        comportamientoComercial.setDescripcion("SE REGISTRÓ SOLICITUD DE CONFIRMACIÓN DE CAMBIO DE TITULAR N° " + tbSolicitudServicioConfirmacionCambioTitular.getNumSolicitud() + " POR USUARIO " + servicioUsuario.getDniUsuario() + " - " + servicioUsuario.getUsuarioLogueado());
        comportamientoComercial.setFechaProceso(tbSolicitudServicioConfirmacionCambioTitular.getFecha());
        comportamientoComercial.setIdTipoAnexo(Parametro.IdAnexo_CONFIRMACION_CAMBIO_TITULAR.getVal());
        comportamientoComercial.setNumAnexo(tbSolicitudServicioCambioTitular.getNumSolicitud().toString());
        comportamientoComercial.setIdUsuarioRegistro(servicioUsuario.getDniUsuario());
        comportamientoComercial.setTbSuministro(tbSuministro);
        s.save(comportamientoComercial);
        s.flush();
    }
    
    @Override
    public TbInformeTecnicoOperacional buscarInformeOperacional(long num_informe) throws Exception {
        Session s = null;
        TbInformeTecnicoOperacional tbInformeOperacional = null;
        try {
            s = Sesion.getSesionComercial();
            tbInformeOperacional = administrarSolicitudesDAOLocal.buscarInformeOperacional(s, num_informe);
        } catch (Exception e) {
            throw e;
        } finally {
            Sesion.cerrarSession(s);
        }
        return tbInformeOperacional;
    }
    
    @Override
    public TO_SolicitudServicioComprobante buscarSolicitudServicioComprobante(long numSolicitud) {
        TO_SolicitudServicioComprobante tossc = null;
        Session s = null;
        try {
            s = Sesion.getSesionComercial();
            TbSolicitudServicio tbSolicitudServicio = administrarSolicitudesDAOLocal.buscarSolicitudServicio(s, numSolicitud);
            evaluarSolicitudParaEmitirComprobanteElectronico(tbSolicitudServicio);

            Parametro estadoAtencionSolicitud = Parametro.getEstadoAtencionSolicitud(tbSolicitudServicio.getIdEstadoAtencionT());
            Parametro estadoPagoSolicitud = Parametro.getEstadoPagoSolicitud(tbSolicitudServicio.getIdEstadoPagoT() + "");

            tossc = new TO_SolicitudServicioComprobante();
            tossc.setIdProvincia(tbSolicitudServicio.getIdProvincia());
            tossc.setIdDistrito(tbSolicitudServicio.getIdDistrito());
            tossc.setNumSolicitud(numSolicitud);
            tossc.setNumInscripcion((tbSolicitudServicio.getTbSuministro() != null ? tbSolicitudServicio.getTbSuministro().getNumInscripcion() : null));
            tossc.setFlagGeneraFacturaElectronica(tbSolicitudServicio.getFlagGeneroFacturaElectronica());
            
            tossc.setEstadoAtencionSolicitud(estadoAtencionSolicitud.toTO_ObjetoTipo());
            tossc.setEstadoPagoSolicitud(estadoPagoSolicitud.toTO_ObjetoTipo());
            tossc.setFechaEmision((new Fecha(tbSolicitudServicio.getFecha())).getFecha());

            Collection<TbSolicitudDatosComplementarios> tbSolicitudDatosComplementariosCollection = tbSolicitudServicio.getTbSolicitudDatosComplementariosCollection();
            if (tbSolicitudDatosComplementariosCollection != null && !tbSolicitudDatosComplementariosCollection.isEmpty()) {
                for (TbSolicitudDatosComplementarios solicitante : tbSolicitudDatosComplementariosCollection) {
                    TbSolicitudDatosComplementariosPK pk = solicitante.getTbSolicitudDatosComplementariosPK();
                    String idTipoComplementoSolicitudT = pk.getIdTipoComplementoSolicitudT();
                    if (Parametro.IdTipoComplementoSolicitudT_SOLICITANTE.compare(idTipoComplementoSolicitudT)) {   
                        tossc.setNombreSolicitante(Funciones.getNombreCompleto(solicitante.getNombre(), solicitante.getApellidoPaterno(), solicitante.getApellidoMaterno()));
                        tossc.setIdTipoDocumentoSolicitante(solicitante.getIdTipoDocumentoT());
                        tossc.setNumDocumentoSolicitante(solicitante.getCodigoCliente());
                        tossc.setDireccionSolicitante(solicitante.getDireccion());
                    }
                }
            }

            Collection<TbReciboColateral> tbReciboColateralCollection = tbSolicitudServicio.getTbReciboColateralCollection();
            if (tbReciboColateralCollection != null && !tbReciboColateralCollection.isEmpty()) {
                List<TbReciboColateral> recibos = new ArrayList<TbReciboColateral>(tbReciboColateralCollection);
                TbReciboColateral tbReciboColateral = recibos.get(0);
                Parametro estadoPagoRC = Parametro.getEstadoPagoRC((short) tbReciboColateral.getIdEstadoReciboT());
                String recibo = tbReciboColateral.getReccolSerie() + "-" + tbReciboColateral.getReccolCodigo() + "-" + tbReciboColateral.getReccolVerificacion();

                tossc.setReciboColateral(recibo);
                tossc.setFechaEmisionReciboColateral((new Fecha(tbReciboColateral.getFechaEmision())).getFecha());
                tossc.setFechaVencimientoReciboColateral((new Fecha(tbReciboColateral.getFechaVencimiento())).getFecha());
                tossc.setEstadoReciboColateral(estadoPagoRC.toTO_ObjetoTipo());
            }
            Collection<TbSolicitudServiciosSolicitados> listaTbServiciosSolicitados = tbSolicitudServicio.getTbSolicitudServiciosSolicitadosCollection();
//            listaTbServiciosSolicitados = delegateMAC.buscarSolicitudServiciosSolicitados(numSolicitud);

            if (listaTbServiciosSolicitados == null || listaTbServiciosSolicitados.isEmpty()) {
                throw new ExceptionAdministrarSolicitudes("SOLICITUD N° " + numSolicitud + " NO POSEE SERVICIOS SOLICITADOS");
            }
            List<TO_SolicitudServiciosSolicitados> listaToServiciosSolicitados = new ArrayList<TO_SolicitudServiciosSolicitados>();
            for (TbSolicitudServiciosSolicitados tbServicioSolicitado : listaTbServiciosSolicitados) {
                TO_SolicitudServiciosSolicitados toSolicitudServiciosSolicitados = new TO_SolicitudServiciosSolicitados(tbServicioSolicitado);
                toSolicitudServiciosSolicitados.setImponible(tbServicioSolicitado.getTbServicio().getTbConceptos().getImponible());
                listaToServiciosSolicitados.add(toSolicitudServiciosSolicitados);
            }
            tossc.setListaServiciosSolicitados(listaToServiciosSolicitados);
            Collection<TbSeguimientoSolicitudServicio> listaSeguimientoSolicitud;
            listaSeguimientoSolicitud = tbSolicitudServicio.getTbSeguimientoSolicitudServicioCollection();
            for (TbSeguimientoSolicitudServicio sss : listaSeguimientoSolicitud) {
                if (sss.getNumSeguimiento().equals(tbSolicitudServicio.getNumSeguimientoUlt())) {
                    Parametro areaSiguienteSolicitud = Parametro.getArea(sss.getIdAreaSiguienteT());
                    tossc.setAreaSiguienteUltimoMovimiento(areaSiguienteSolicitud.toTO_ObjetoTipo());
                    if (!Parametro.IdArea_FACTURACION_ELECTRONICA.compare(areaSiguienteSolicitud.getVal())) {
                        throw new ExceptionAdministrarSolicitudes("SOLICITUD N° " + numSolicitud + " SE ENCUENTRA EN EL ÁREA " + areaSiguienteSolicitud.getDescripcion()+" DEBE ESTAR EN AREA: FACTURACION ELECTRÓNICA");
                    }
                }
            }
        } finally {
            Sesion.cerrarSession(s);
        }
        return tossc;
    }
    
    private void evaluarSolicitudParaEmitirComprobanteElectronico(TbSolicitudServicio tbSolicitudServicio) {
        if (tbSolicitudServicio == null) throw new ExceptionAdministrarSolicitudes("NO EXISTE SOLICITUD DE SERVICIO");
        Parametro estadoAtencionSolicitud = Parametro.getEstadoAtencionSolicitud(tbSolicitudServicio.getIdEstadoAtencionT());
        switch (estadoAtencionSolicitud) {
            case IdEstadoAtencionSolicitudT_ANULADO:
            case IdEstadoAtencionSolicitudT_ATENDIDO:
            case IdEstadoAtencionSolicitudT_EN_ATENCION:
                throw new ExceptionAdministrarSolicitudes("SOLICITUD NO PUEDE EMITIR COMPROBANTE ELECTRÓNICO DEBIDO A QUE SE ENCUENTRA EN ESTADO " + estadoAtencionSolicitud.getDescripcion());
            case IdEstadoAtencionSolicitudT_RECEPCIONADO:
                break;
        }
        Parametro estadoPagoSolicitud = Parametro.getEstadoPagoSolicitud(String.valueOf(tbSolicitudServicio.getIdEstadoPagoT()));
        switch (estadoPagoSolicitud) {
            case IdEstadoPagoSolicitudT_ANULADA:
            case IdEstadoPagoSolicitudT_CANCELADA:
            case IdEstadoPagoSolicitudT_FINANCIADA:
            case IdEstadoPagoSolicitudT_SIN_PAGO:
            case IdEstadoPagoSolicitudT_POR_EMITIR:
                throw new ExceptionAdministrarSolicitudes("SOLICITUD NO PUEDE EMITIR COMPROBANTE ELECTRÓNICO DEBIDO A QUE SU ESTADO DE PAGO ES " + estadoPagoSolicitud.getDescripcion());
            case IdEstadoPagoSolicitudT_EMITIDA:
                break;
        }
        if (!tbSolicitudServicio.getFlagGeneroFacturaElectronica()) {
            throw new ExceptionAdministrarSolicitudes("SOLICITUD NO SOLICITA FACTURA ELECTRÓNICA");
        }
        Collection<TbReciboColateral> tbReciboColateralCollection = tbSolicitudServicio.getTbReciboColateralCollection();
        if (tbReciboColateralCollection != null && !tbReciboColateralCollection.isEmpty()) {
            List<TbReciboColateral> recibos = new ArrayList<TbReciboColateral>(tbReciboColateralCollection);
            TbReciboColateral tbReciboColateral = recibos.get(0);
            throw new ExceptionAdministrarSolicitudes("SOLICITUD NO PUEDE EMITIR COMPROBANTE ELECTRÓNICO DEBIDO A QUE YA CUENTA CON RECIBO COLATERAL " + tbReciboColateral.getReccolSerie() + "-" + tbReciboColateral.getReccolCodigo() + "-" + tbReciboColateral.getReccolVerificacion());
        }        
    }
    
    @Override
    public void anularSolicitudServicioWebNoConfirmado(Long numSolicitud) {
        Session s = null;        
        try {
            s = Sesion.getSesionConsultasComercial();
            System.out.println("anularSolicitudServicioWebNoConfirmado");
            TbSolicitudServicio tbSolicitudServicio = administrarSolicitudesDAOLocal.buscarSolicitudServicio(s, numSolicitud);
            TbSolicitudServicioWeb tbSolicitudServicioWeb = tbSolicitudServicio.getTbSolicitudServicioWeb();
            System.out.println("tbSolicitudServicioWeb_nulo: " + (tbSolicitudServicioWeb == null));
            
            if(tbSolicitudServicio.getIdEstadoAtencionT().equals(Parametro.IdEstadoAtencionSolicitudT_NO_CONFIRMADO.getVal())){
                System.out.println("se_anulo_sol_rec");
                anularSolicitudServicio(numSolicitud, Constantes.SOLICITANTE_NO_CONFIRMO_POR_CORREO_SOLICITUD);
                s.refresh(tbSolicitudServicio);
                tbSolicitudServicioWeb.setIdEstadoAtencionT(tbSolicitudServicio.getIdEstadoAtencionT());
                tbSolicitudServicioWeb.setFechaAnulacion(tbSolicitudServicio.getFechaAnulacion());
                tbSolicitudServicioWeb.setIdUsuarioAnulacion(tbSolicitudServicio.getDniUsuarioAnulacion());
                tbSolicitudServicioWeb.setMotivoAnulacion(Constantes.SOLICITANTE_NO_CONFIRMO_POR_CORREO_SOLICITUD);
                s.update(tbSolicitudServicioWeb);
                s.flush();
            }else System.out.println("no_se_anulo_sol_web");                                   
        } catch (Exception e) {
            verlog.warn("anularSolicitudServicioWebNoConfirmado " + e.getMessage(), e);
            throw new RuntimeException(e);
        } finally {
            Sesion.cerrarSession(s);
        }        
    }
    
    @Override
    public DataSolicitudServicioWeb buscarDataSuministroSolicitudWeb(long numInscripcion, int idTipoSolicitante, int idTipoPlataforma) throws Exception {
        Session s = null;
        DataSolicitudServicioWeb dsr = null;
        try {
            s = Sesion.getSesionComercial();
            TbSuministro tbSuministro = null;
            TO_SuministroHeader tosh = null;
            TbSuministroTitular tbSuministroTitular = null;
            TO_Cliente toc = null;

            tbSuministro = administrarSuministroDAOLocal.buscarSuministro(s, numInscripcion);
            evaluarSuministroParaSolicitudWeb(tbSuministro);
            
            List<mac_TableBeanBinding_Consulta_Cuenta_Corriente_Cabecera> cuentaCorrienteCabecera = consultaMACDAOLocal.buscarConsultaCuentaCorrienteDatos(s, numInscripcion);
            MontosSuministro montosSuministro = consultaMACDAOLocal.obtenerMontosSuministroCtaCte(s, numInscripcion);

            tbSuministroTitular = administrarSuministroDAOLocal.buscarTbSuministroTitularDeSuministro(s, numInscripcion);
            toc = new TO_Cliente(tbSuministroTitular.getTbCliente());
            // toc.setNombreTitularSuministro(tbSuministro.getNombreTitularSuministro());
            if(Parametro.idTipoPlataformaT_SISGECO.getInt() == idTipoPlataforma) evaluarSuministroParaSolicitudWeb(toc, idTipoSolicitante);

            tosh = Utiles_Convert_Entidad_TO.convierteSuministroHeaderATO(tbSuministro, tbSuministroTitular, cuentaCorrienteCabecera.get(0), montosSuministro);

            String tamMaxMb = servicioParametros.getParametro("MAXIMO_TAMANO_ARCHIVO_SUBIR_MB");
            
            dsr = new DataSolicitudServicioWeb();
            dsr.setCliente(toc);
            dsr.setSuministroHeader(tosh);
            dsr.setMaximoTamanoArchivoSubirMB(Integer.parseInt(tamMaxMb));
        } finally {
            Sesion.cerrarSession(s);
        }
        return dsr;
    }
    
    private void evaluarSuministroParaSolicitudWeb(TbSuministro tbSuministro) {
        
        if (tbSuministro == null) throw new ExceptionComercial("SUMINISTRO NO EXISTE");
        if (!tbSuministro.getHabilitado()) throw new ExceptionComercial("SUMINISTRO DESHABILITADO");
        if (tbSuministro.getTbPredio().getIdEstadoPredioT().equals(Parametro.IdEstadoPredioT_POTENCIAL.getVal())) throw new ExceptionComercial("SUMINISTRO TIENE PREDIO EN ESTADO POTENCIAL VERIFCAR CON ÁREA DE COBRANZA (INCONSISTENCIA).");        
        servicioUsuario.verificarUsuarioProvDist(tbSuministro.getIdProvincia(), tbSuministro.getIdDistrito());
    }
    
    private void evaluarSuministroParaSolicitudWeb(TO_Cliente toc, int idTipoSolicitante) {
        boolean esPersonaNatural = true;
        esPersonaNatural = Parametro.IdTipoDocumentoT_DNI.compare(toc.getTbClientePK().getIdTipoDocumentoT());
        if (idTipoSolicitante == Parametro.IdTipoSolicitanteReclamo_TITULAR_CONEXION.getInt() && !esPersonaNatural) {
            throw new ExceptionComercial("EL TITULAR DEL SUMINISTRO NO ES PERSONA NATURAL CON DNI. SELECCIONE OTRO TIPO DE SOLICITANTE");
        }
    }
    
    @Override
    public DataSuministroEmpadronamientoCliente buscarDataSuministroEmpadronamientoCliente(long numInscripcion, int idTipoSolicitante, int idTipoPlataforma) throws Exception {
        Session s = null;
        DataSuministroEmpadronamientoCliente data = null;
        try {
            s = Sesion.getSesionComercial();
            TbSuministro tbSuministro = null;
            TO_SuministroHeader tosh = null;
            TbSuministroTitular tbSuministroTitular = null;
            TO_Cliente toc = null;

            tbSuministro = administrarSuministroDAOLocal.buscarSuministro(s, numInscripcion);
            evaluarSuministroParaEmpadronamientoCliente(tbSuministro);
            
            List<mac_TableBeanBinding_Consulta_Cuenta_Corriente_Cabecera> cuentaCorrienteCabecera = consultaMACDAOLocal.buscarConsultaCuentaCorrienteDatos(s, numInscripcion);
            MontosSuministro montosSuministro = consultaMACDAOLocal.obtenerMontosSuministroCtaCte(s, numInscripcion);

            tbSuministroTitular = administrarSuministroDAOLocal.buscarTbSuministroTitularDeSuministro(s, numInscripcion);
            toc = new TO_Cliente(tbSuministroTitular.getTbCliente());            
            if(Parametro.idTipoPlataformaT_SISGECO.getInt() == idTipoPlataforma) evaluarSuministroParaEmpadronamientoCliente(toc, idTipoSolicitante);

            tosh = Utiles_Convert_Entidad_TO.convierteSuministroHeaderATO(tbSuministro, tbSuministroTitular, cuentaCorrienteCabecera.get(0), montosSuministro);
            
            String flagVerificacionDNI = servicioParametros.getParametro("FLAG_VERIFICACION_DNI_EMP_CLIENTE_UND");
            String flagVerificacionDigitoVerificadorDNI = servicioParametros.getParametro("FLAG_VERIFICACION_DIG_VER_DNI_EMP_CLIENTE_UND");
            
            
            data = new DataSuministroEmpadronamientoCliente();
            data.setCliente(toc);
            data.setSuministroHeader(tosh);
            data.setFlagVerificacionDNI(flagVerificacionDNI); 
            data.setFlagVerificacionDigitoVerificadorDNI(flagVerificacionDigitoVerificadorDNI);  
        } finally {
            Sesion.cerrarSession(s);
        }
        return data;  
    }
    
    @Override
    public TbInformeTecnicoOperacional buscarInformeOperacionalByNumReclamo(long numReclamo) throws Exception {
        Session s = null;
        TbInformeTecnicoOperacional tbInformeOperacional = null;
        try {
            s = Sesion.getSesionComercial();
            tbInformeOperacional = administrarSolicitudesDAOLocal.buscarInformeOperacionalByNumReclamo(s, numReclamo);
        } catch (Exception e) {
            throw e;
        } finally {
            Sesion.cerrarSession(s);
        }
        return tbInformeOperacional;
    }
    
    private void evaluarSuministroParaEmpadronamientoCliente(TbSuministro tbSuministro) {
        if (tbSuministro == null) {
            throw new ExceptionComercial("SUMINISTRO NO EXISTE");
        }
        if (!tbSuministro.getHabilitado()) {
         throw new ExceptionComercial("SUMINISTRO DESHABILITADO");
        }
        if (tbSuministro.getTbPredio().getIdEstadoPredioT().equals(Parametro.IdEstadoPredioT_POTENCIAL.getVal())) {
            throw new ExceptionComercial("SUMINISTRO TIENE PREDIO EN ESTADO POTENCIAL VERIFCAR CON ÁREA DE COBRANZA (INCONSISTENCIA).");
        }
        servicioUsuario.verificarUsuarioProvDist(tbSuministro.getIdProvincia(), tbSuministro.getIdDistrito());
    }
    
    private void evaluarSuministroParaEmpadronamientoCliente(TO_Cliente toc, int idTipoSolicitante) {
        boolean esPersonaNatural = true;
        esPersonaNatural = Parametro.IdTipoDocumentoT_DNI.compare(toc.getTbClientePK().getIdTipoDocumentoT());
        if (idTipoSolicitante == Parametro.IdTipoSolicitanteReclamo_TITULAR_CONEXION.getInt() && !esPersonaNatural) {
            throw new ExceptionComercial("EL TITULAR DEL SUMINISTRO NO ES PERSONA NATURAL CON DNI. SELECCIONE OTRO TIPO DE SOLICITANTE");
        }
    }
    
    @Override
    public void validandoCierreOficinaDeRecaudacion(Session s, int idProvincia, int idDistrito) throws Exception {
        TbDistrito tbDistrito =
        	    s.createNamedQuery("TbDistrito.findByIdProvinciaIdDistrito", TbDistrito.class)
        	     .setParameter("idProvincia", idProvincia)
                 .setParameter("idDistrito", idDistrito)
        	     .getSingleResult();
        
        if(tbDistrito == null) {
            throw new ExceptionComercial("DISTRITO NO ENCONTRADO");
        }
        TbOficinaRecaudacion tbOficinaRecaudacionProvinciaDistrito = tbDistrito.getTbOficinaRecaudacion();
        if(tbOficinaRecaudacionProvinciaDistrito == null) {
            throw new ExceptionComercial("DISTRITO NO TIENE ASIGNADA UNA OFICINA DE RECAUDACIÓN");
        }
        if(!tbOficinaRecaudacionProvinciaDistrito.getFlagHabilitado()) {
            throw new ExceptionComercial("OFICINA DE RECAUDACIÓN NO HABILITADA");
        }
        Fecha fechaActual = new Fecha();
        boolean isOficinaCerrada = this.administrarPagosLocal.isOficinaCerrada(s, tbOficinaRecaudacionProvinciaDistrito.getIdCorrOficinaRecaudacion().intValue(), fechaActual.getDate());
        if(isOficinaCerrada) {
            throw new ExceptionComercial("OFICINA DE RECAUDACIÓN YA HA CERRADO EL DÍA "+fechaActual.getFecha());
        }
    }
    
    @Override
    public void validandoCierreOficinaDeRecaudacion(int idProvincia, int idDistrito) throws Exception {
        Session s = null;
        try {
            s = Sesion.getSesionComercial();
            this.validandoCierreOficinaDeRecaudacion(s, idProvincia, idDistrito);
        } catch (ExceptionComercial ec) {
            throw ec;
        } catch (Exception e) {
            throw e;
        } finally {
            Sesion.cerrarSession(s);
        }
    }
    
    @Override
    public DataSuministroClienteOficinaVirtual validarSuministroParaRegistroClienteOficinaVirtual(long numInscripcion, String titularSuministro, int idTipoPlataforma) throws Exception {
        Session s = null;
        DataSuministroClienteOficinaVirtual data = null;
        try {
            s = Sesion.getSesionComercial();
            TbSuministro tbSuministro = null;
            TO_SuministroHeader tosh = null;
            TbSuministroTitular tbSuministroTitular = null;
            TO_Cliente toc = null;

            tbSuministro = administrarSuministroDAOLocal.buscarSuministro(s, numInscripcion);
            evaluarSuministroClienteOficinaVirtual(s, tbSuministro, titularSuministro);
            
            List<mac_TableBeanBinding_Consulta_Cuenta_Corriente_Cabecera> cuentaCorrienteCabecera = consultaMACDAOLocal.buscarConsultaCuentaCorrienteDatos(s, numInscripcion);
            MontosSuministro montosSuministro = consultaMACDAOLocal.obtenerMontosSuministroCtaCte(s, numInscripcion);

            tbSuministroTitular = administrarSuministroDAOLocal.buscarTbSuministroTitularDeSuministro(s, numInscripcion);
            toc = new TO_Cliente(tbSuministroTitular.getTbCliente());            

            tosh = Utiles_Convert_Entidad_TO.convierteSuministroHeaderATO(tbSuministro, tbSuministroTitular, cuentaCorrienteCabecera.get(0), montosSuministro);            
            String flagVerificacionDNI = servicioParametros.getParametro("FLAG_VERIFICACION_DNI_EMP_CLIENTE_UND");
            String flagVerificacionDigitoVerificadorDNI = servicioParametros.getParametro("FLAG_VERIFICACION_DIG_VER_DNI_EMP_CLIENTE_UND");           
            
            String tamMaxMb = servicioParametros.getParametro("MAXIMO_TAMANO_ARCHIVO_SUBIR_MB");
            System.out.println("tamMaxMb: " + tamMaxMb);
            
            data = new DataSuministroClienteOficinaVirtual();
            data.setCliente(toc);
            data.setSuministroHeader(tosh);
            data.setFlagVerificacionDNI(flagVerificacionDNI); 
            data.setMaximoTamanoArchivoSubirMB(Integer.parseInt(tamMaxMb));  
            data.setFlagVerificacionDigitoVerificadorDNI(flagVerificacionDigitoVerificadorDNI);  
        } finally {
            Sesion.cerrarSession(s);
        }
        return data;  
    }
    
    private void evaluarSuministroClienteOficinaVirtual(Session s, TbSuministro tbSuministro, String titularSuministro) {                        
        
        System.out.println("tbSuministro.getNumInscripcion: " + tbSuministro.getNumInscripcion());
        System.out.println("titularSuministro: " + titularSuministro);
        if (tbSuministro == null) throw new ExceptionComercial("SUMINISTRO NO EXISTE");
        if (!tbSuministro.getHabilitado()) throw new ExceptionComercial("SUMINISTRO DESHABILITADO");  
        TbClienteOficinaVirtual tbClienteOficinaVirtual =
        	    s.createNamedQuery("TbClienteOficinaVirtual.findByNumInscripcionClienteConfirmado", TbClienteOficinaVirtual.class)
        	     .setParameter("numInscripcion", tbSuministro.getNumInscripcion())
         		 .setParameter("flagConfirmado", true)
         		 .setMaxResults(1)
        	     .getSingleResult();
        
        if(tbClienteOficinaVirtual != null) throw new ExceptionComercial("EL SUMINISTRO INGRESADO YA TIENE ASOCIADO UN CLIENTE DE LA OFICINA VIRTUAL");
        Boolean  flagNombreDeTitularEsCorrecto = (Boolean) s.createNativeQuery(
        		"select * from f_verificar_suministro_cliente_oficina_virtual(?,?);", Boolean.class)
        		.setParameter(1, tbSuministro.getNumInscripcion())
        		.setParameter(2, titularSuministro)
        		.setCacheable(false)
        		.uniqueResult();
        
        
        
        System.out.println("flagNombreDeTitularEsCorrecto: " + flagNombreDeTitularEsCorrecto);
        if(Boolean.FALSE == flagNombreDeTitularEsCorrecto) throw new ExceptionComercial("EL NOMBRE DEL TITULAR INGRESADO NO CORRESPONDE CON EL NOMBRE DE TITULAR DEL RECIBO"); 
        servicioUsuario.verificarUsuarioProvDist(tbSuministro.getIdProvincia(), tbSuministro.getIdDistrito());     
    }
    
}
