/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package mac.business;

import java.math.BigDecimal;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Collection;
import java.util.Collections;
import java.util.Comparator;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.hibernate.Session;
import org.hibernate.Transaction;
import org.hibernate.query.Query;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.multipart.MultipartFile;

import catastro.business.BussinessFactibilidadLocal;
import catastro.dao.AdministrarSuministroDAOLocal;
import comercial.dao.entity.TbPeriodoFacadeLocal;
import comercial.dao.entity.TbReclamoFacadeLocal;
import comercial.dao.entity.TbRecursoReconsideracionFacadeLocal;
import comercial.entity.TbComportamientoComercial;
import comercial.entity.TbComprobantePago;
import comercial.entity.TbContratoSuministroPendiente;
import comercial.entity.TbConvenioDeclaracionJurada01;
import comercial.entity.TbConvenioDeclaracionJurada02;
import comercial.entity.TbConvenioDeudaParametrosAutorizados;
import comercial.entity.TbCuentaCorrienteDetalle;
import comercial.entity.TbDatosUsuarioWeb;
import comercial.entity.TbFactibilidad;
import comercial.entity.TbFactibilidadAnulacionAutorizada;
import comercial.entity.TbFactibilidadMat;
import comercial.entity.TbFactibilidadUu;
import comercial.entity.TbNegociacion;
import comercial.entity.TbNota;
import comercial.entity.TbNotaCobranza;
import comercial.entity.TbOficioRpta;
import comercial.entity.TbOficioRptaAnulacionAutorizada;
import comercial.entity.TbOficioRptaDetalleServicios;
import comercial.entity.TbOficioRptaPK;
import comercial.entity.TbPozo;
import comercial.entity.TbPredio;
import comercial.entity.TbReciboColateral;
import comercial.entity.TbReciboFacturacion;
import comercial.entity.TbReciboFacturacionCargos;
import comercial.entity.TbReclamo;
import comercial.entity.TbReclamoMedioProbatorio;
import comercial.entity.TbReclamosResoluciones;
import comercial.entity.TbRecursoReconsideracion;
import comercial.entity.TbSeguimientoSolicitudServicio;
import comercial.entity.TbServicio;
import comercial.entity.TbSolicitudDatosComplementarios;
import comercial.entity.TbSolicitudDocumentosAdjuntos;
import comercial.entity.TbSolicitudServicio;
import comercial.entity.TbSolicitudServicioReclamo;
import comercial.entity.TbSolicitudServicioReclamoRecibos;
import comercial.entity.TbSolicitudServicioTipoUso;
import comercial.entity.TbSolicitudServiciosSolicitados;
import comercial.entity.TbSuministro;
import comercial.entity.TbVia;
import comercial.entity.TbZona;
import comercial.entity.TbZonalCartas;
import comercial.helper.Constantes;
import comercial.helper.Parametro;
import comercial.helper.Sesion;
import exceptions.ExceptionAdministrarSolicitudes;
import exceptions.ExceptionAdministrarSuministro;
import exceptions.ExceptionComercial;
import helper.Fecha;
import helper.Funciones;
import helper.ImporteDetalle;
import helper.ImporteIGVMontoTotal;
import helper.Utiles_Convert_Entidad_TO;
import jakarta.persistence.criteria.CriteriaBuilder;
import jakarta.persistence.criteria.CriteriaQuery;
import jakarta.persistence.criteria.Root;
import mac.dao.AdministrarSolicitudesDAOLocal;
import mac.dao.ConsultaMACDAOLocal;
import pojo.CargosSuministro;
import pojo.ContratoParametroConvenio;
import pojo.DatosBasicosSuministro;
import pojo.DatosDocumentoNotificar;
import pojo.MontosSuministro;
import pojo.ObjetoAutorizaVentaAguaCredito;
import pojo.ObjetoNegociacion;
import pojo.ParametrosFormularioOficinaVirtual;
import pojo.Solicitud;
import pojo.SolicitudAtencion;
import pojo.SolicitudServicio;
import pojo.SuministroParametroConvenioPorDeuda;
import pojo.mac_TableBeanBinding_Consulta_Cuenta_Corriente_Cabecera;
import pojo.mac_TableBeanBinding_Consulta_Cuenta_Corriente_Detalle;
import pojo.mac_TableBeanBinding_Detalle_Recibos_x_Suministro;
import pojo.mac_TableBeanBinding_Documento;
import pojo.mac_TableBeanBinding_Presion_Continuidad;
import pojo.mac_TableBeanBinding_Recibos_x_Suministro;
import pojo.mac_TableBeanBinding_Solicitud_Impugnacion;
import pojo.mac_TableBeanBinding_Solicitudes_Reclamos;
import pojo.mac_TableBeanBinding_buscarSuministro_Avanzada;
import recaudacion.dao.AdministrarPagosLocal;
import reclamos.business.NegociacionBusiness;
import reportes.beans.DatosAdjuntosSolicitud;
import seguridad.servicios.ServicioUsuario;
import servicio.ConsultasListasDAOLocal;
import servicio.PlantillaServicio;
import servicio.ServicioParametros;
import sisgeco.mail.EnviaMail;
import to.TO_CartaRoturaPavimento;
import to.TO_Consulta_By_DNI_Nombre_Solicitud;
import to.TO_Consulta_Contrato;
import to.TO_DesagueIndustrialInspeccion;
import to.TO_EstadoArticulo;
import to.TO_Nota;
import to.TO_OficioRpta;
import to.TO_OficioRptaDetalleServicios;
import to.TO_OficioRptaSolicitud;
import to.TO_ReciboColateral;
import to.TO_RecursoApelacion;
import to.TO_Servicio;
import to.TO_ServiciosFactibilidad;
import to.TO_SolicitudAnterior;
import to.TO_SolicitudAnteriorDatosComplementarios;
import to.TO_SolicitudFactibilidadOficioRpta;
import to.TO_SolicitudServicio;
import to.TO_SolicitudServicioDatosComplementarios;
import to.TO_SolicitudServicioTipoUso;
import to.TO_SolicitudServiciosSolicitados;
import to.TO_SuministroHeader;
import to.TO_Via;
import to.TO_Zona;
import to.TbCuentaCorrienteDetalleAvanzado;

/**
 *
 * @author pablojesus
 */
public class ConsultaMACBusiness implements ConsultaMACBusinessLocal {

    @Autowired
    private ServicioParametros servicioParametros;
    @Autowired
    private TbPeriodoFacadeLocal tbPeriodoFacadeLocal;
    @Autowired
    private AdministrarSuministroDAOLocal administrarSuministroDAOLocal;
    @Autowired
    private TbReclamoFacadeLocal tbReclamoFacadeLocal;
    @Autowired
    private TbRecursoReconsideracionFacadeLocal tbRecursoReconsideracionFacadeLocal;
    @Autowired
    private NegociacionBusiness negociacionBusiness;
    @Autowired
    private ConsultasListasDAOLocal consultasDAOLocal;
    @Autowired
    private PlantillaServicio plantillaServicio;
    @Autowired
    private EnviaMail mensajero;
    private ConsultaMACDAOLocal consultaMACDAOLocal;
    private ContratoBusinessLocal contratoBusinessLocal;
    private BussinessFactibilidadLocal bussinessFactibilidadLocal;
    private AdministrarSolicitudesDAOLocal administrarSolicitudesDAOLocal;
    private AdministrarPagosLocal administrarPagosLocal;
    @Autowired
    private ServicioUsuario servicioUsuario;
    private static Logger verlog = LoggerFactory.getLogger(ConsultaMACBusiness.class);    
    
        
    public void setConsultaMACDAOLocal(ConsultaMACDAOLocal consultaMACDAOLocal) {
        this.consultaMACDAOLocal = consultaMACDAOLocal;
    }

    public ConsultaMACDAOLocal getConsultaMACDAOLocal() {
        return consultaMACDAOLocal;
    }

    public void setContratoBusinessLocal(ContratoBusinessLocal contratoBusinessLocal) {
        this.contratoBusinessLocal = contratoBusinessLocal;
    }

    public ContratoBusinessLocal getContratoBusinessLocal() {
        return contratoBusinessLocal;
    }

    public void setBussinessFactibilidadLocal(BussinessFactibilidadLocal bussinessFactibilidadLocal) {
        this.bussinessFactibilidadLocal = bussinessFactibilidadLocal;
    }

    public BussinessFactibilidadLocal getBussinessFactibilidadLocal() {
        return bussinessFactibilidadLocal;
    }

    public AdministrarSolicitudesDAOLocal getAdministrarSolicitudesDAOLocal() {
        return administrarSolicitudesDAOLocal;
    }

    public void setAdministrarSolicitudesDAOLocal(AdministrarSolicitudesDAOLocal administrarSolicitudesDAOLocal) {
        this.administrarSolicitudesDAOLocal = administrarSolicitudesDAOLocal;
    }

    public void setAdministrarPagosLocal(AdministrarPagosLocal administrarPagosLocal) {
        this.administrarPagosLocal = administrarPagosLocal;
    }
    
    @Override
    public List<TbServicio> buscarServicios() throws Exception {
        List<TbServicio> lista = null;
        Session s = null;
        try {
            s = Sesion.getSesionComercial();
            lista = consultaMACDAOLocal.buscarServicios(s);
        } finally {
            Sesion.cerrarSession(s);
        }
        return lista;
    }

    @Override
    public List<TbServicio> buscarServiciosSolicitudSimple() throws Exception {
        List<TbServicio> lista = null;
        Session s = null;
        try {
            s = Sesion.getSesionComercial();
            lista = consultaMACDAOLocal.buscarServiciosSolicitudSimple(s);
        } finally {
            Sesion.cerrarSession(s);
        }
        return lista;
    }

    @Override
    public List<TbServicio> buscarServiciosClaseSinCosto() throws Exception {
        List<TbServicio> lista = null;
        Session s = null;
        try {
            s = Sesion.getSesionComercial();
            lista = consultaMACDAOLocal.buscarServiciosClaseSinCosto(s);
        } finally {
            Sesion.cerrarSession(s);
        }
        return lista;
    }

    @Override
    public List<TbServicio> buscarServiciosClaseConCosto() throws Exception {
        List<TbServicio> lista = null;
        Session s = null;
        try {
            s = Sesion.getSesionComercial();
            lista = consultaMACDAOLocal.buscarServiciosClaseConCosto(s);
        } finally {
            Sesion.cerrarSession(s);
        }
        return lista;
    }

    @Override
    public List<TbServicio> buscarServiciosClaseColateral() throws Exception {
        List<TbServicio> lista = null;
        Session s = null;
        try {
            s = Sesion.getSesionComercial();
            lista = consultaMACDAOLocal.buscarServiciosClaseColateral(s);
            List<TbServicio> buscarServiciosFactibilidad = buscarServiciosFactibilidad(s);
            lista.removeAll(buscarServiciosFactibilidad);

        } finally {
            Sesion.cerrarSession(s);
        }
        return lista;
    }

    @Override
    public List<TbServicio> buscarServiciosClaseActividad() throws Exception {
        List<TbServicio> lista = null;
        Session s = null;
        try {
            s = Sesion.getSesionComercial();
            lista = consultaMACDAOLocal.buscarServiciosClaseActividad(s);
        } finally {
            Sesion.cerrarSession(s);
        }
        return lista;
    }

    @Override
    public TbServicio buscarServicio(int numServicio) throws Exception {
        TbServicio tbServicio = null;
        Session s = null;
        try {
            s = Sesion.getSesionComercial();
            tbServicio = consultaMACDAOLocal.buscarServicio(s, numServicio);
        } finally {
            Sesion.cerrarSession(s);
        }
        return tbServicio;
    }

    @Override
    public TO_OficioRptaSolicitud buscarTO_OficioRptaSolicitud(Long oficioNumero, int anio, Long idCorrZonal) throws ExceptionComercial, Exception {
        TO_OficioRptaSolicitud oficioRptaSolicitud = new TO_OficioRptaSolicitud();
        Session s = null;
        try {
            s = Sesion.getSesionComercial();
            TbOficioRpta tbOficioRpta = consultaMACDAOLocal.buscarTbOficioRptaJoinSolicitud(s, oficioNumero, anio, idCorrZonal);
            if (tbOficioRpta == null) {
                throw new exceptions.ExcepcionSolicitudByContrato("OFICIO DE RESPUESTA N&Uacute;MERO " + String.format("%04d", oficioNumero) + "-" + anio + " NO ENCONTRADO");
            }
            if (Boolean.TRUE == tbOficioRpta.getFlagAnulado()) {
                throw new exceptions.ExcepcionSolicitudByContrato("OFICIO DE RESPUESTA N&Uacute;MERO " + String.format("%04d", oficioNumero) + "-" + anio + " ANULADO");
            }
            if (tbOficioRpta.getTbFactibilidad() == null) {
                throw new ExceptionComercial("EL OFICIO RESPUESTA N&Uacute;MERO " + String.format("%04d", oficioNumero) + "-" + anio + " NO PROVIENE DE UNA SOLICITUD DE FACTIBILIDAD");
            }
            //se quitó la validación de carta a municipalidad (Se validará luego de contrato)
            TbFactibilidad tbFactibilidad = tbOficioRpta.getTbFactibilidad();

            if (tbFactibilidad != null) {
                boolean coaguaResultadoFactibilidad = tbFactibilidad.getCoaguaResultadoFactibilidad();
                boolean codesaResultadoFactibilidad = tbFactibilidad.getCodesaResultadoFactibilidad();
                if (!coaguaResultadoFactibilidad && !codesaResultadoFactibilidad) {
                    throw new exceptions.ExcepcionSolicitudByContrato("LA FACTIBILIDAD N&Uacute;MERO " + tbFactibilidad.getNumFactibilidad() + " DETERMINA QUE LOS SERVICIOS DE AGUA Y DESAG&Uuml;E SON NO FACTIBLES");
                }
                Collection<TbSolicitudServiciosSolicitados> tbSolicitudServiciosSolicitadosCollection = tbOficioRpta.getTbSolicitudServicio().getTbSolicitudServiciosSolicitadosCollection();
                for (TbSolicitudServiciosSolicitados tbSolicitudServiciosSolicitados : tbSolicitudServiciosSolicitadosCollection) {
                    int numServicio = tbSolicitudServiciosSolicitados.getTbSolicitudServiciosSolicitadosPK().getNumServicio();
                    int factibilidadServicios = Parametro.SERVICIO_FactibilidadServicios.getInt();
                    int factibilidadServicios1a3UU = Parametro.SERVICIO_FactibilidadServicios1a3UnidadesUso.getInt();
                    int factibilidadServicios4a100UU = Parametro.SERVICIO_FactibilidadServicios4a100UnidadesUso.getInt();
                    int factibilidadServicios101a500UU = Parametro.SERVICIO_FactibilidadServicios101a500UnidadesUso.getInt();
                    int factibilidadServiciosMas500UU = Parametro.SERVICIO_FactibilidadServicios500amasUnidadesUso.getInt();
                    int factibilidadAgua = Parametro.SERVICIO_FactibilidadAgua.getInt();
                    int factibilidadDesague = Parametro.SERVICIO_FactibilidadDesague.getInt();
                    int factibilidadAgua1a3UU = Parametro.SERVICIO_FactibilidadAgua1a3UnidadesUso.getInt();
                    int factibilidadDesague1a3UU = Parametro.SERVICIO_FactibilidadDesague1a3UnidadesUso.getInt();
                    int factibilidadAgua4a100UU = Parametro.SERVICIO_FactibilidadAgua4a100UnidadesUso.getInt();
                    int factibilidadDesague4a100UU = Parametro.SERVICIO_FactibilidadDesague4a100UnidadesUso.getInt();
                    int factibilidadAgua101a500UU = Parametro.SERVICIO_FactibilidadAgua101a500UnidadesUso.getInt();
                    int factibilidadDesague101a500UU = Parametro.SERVICIO_FactibilidadDesague101a500UnidadesUso.getInt();
                    int factibilidadAguaMas500UU = Parametro.SERVICIO_FactibilidadAgua500amasUnidadesUso.getInt();
                    int factibilidadDesagueMas500UU = Parametro.SERVICIO_FactibilidadDesague500amasUnidadesUso.getInt();
                    int derechoInscripcionCM = Parametro.SERVICIO_DerechoInscripcionConexionesMasivas.getInt();
                    int derechoInscripcion = Parametro.SERVICIO_DerechoInscripcion.getInt();
                    int recuperoUsuarioNoti = Parametro.SERVICIO_RecuperoUsuariosNotificados.getInt();
                    int reaperturaConexionesNuevosUsuarios = Parametro.SERVICIO_ReaperturaConexionesNuevosClientes.getInt();
                    int reaperturaAguaNuevosUsuarios = Parametro.SERVICIO_ReaperturaCierreSimpleAguaNuevosClientes.getInt();
                    int incorporacionConexionMasiva = Parametro.SERVICIO_IncorporacionConexionMasiva.getInt();
                    int faactibilidadServiciosNuevasHabilitacionHasta100Lotes = Parametro.SERVICIO_FactibilidadServiciosNuevasHabilitacionHasta100Lotes.getInt();
                    int factibilidadServiciosNuevasHabilitacion101a500Lotes = Parametro.SERVICIO_FactibilidadServiciosNuevasHabilitacion101a500Lotes.getInt();
                    int factibilidadServiciosNuevasHabilitacionMayores500Lotes = Parametro.SERVICIO_FactibilidadServiciosNuevasHabilitacionMayores500Lotes.getInt();
                    int factibilidadNuevasHabUrbRed = Parametro.SERVICIO_FactibilidadNuevasHabUrbRed.getInt();
                    if (numServicio != factibilidadAgua && numServicio != factibilidadDesague && numServicio != factibilidadServicios
                            && numServicio != derechoInscripcionCM && numServicio != derechoInscripcion && numServicio != recuperoUsuarioNoti && numServicio != reaperturaConexionesNuevosUsuarios && numServicio != reaperturaAguaNuevosUsuarios && numServicio != incorporacionConexionMasiva && numServicio != factibilidadNuevasHabUrbRed
                            && numServicio != factibilidadServicios1a3UU && numServicio != factibilidadServicios4a100UU && numServicio != factibilidadServicios101a500UU && numServicio != factibilidadServiciosMas500UU 
                            && numServicio != factibilidadAgua1a3UU && numServicio != factibilidadDesague1a3UU && numServicio != factibilidadAgua4a100UU && numServicio != factibilidadDesague4a100UU && numServicio != factibilidadAgua101a500UU && numServicio != factibilidadDesague101a500UU && numServicio != factibilidadAguaMas500UU && numServicio != factibilidadDesagueMas500UU
                            && numServicio != faactibilidadServiciosNuevasHabilitacionHasta100Lotes && numServicio != factibilidadServiciosNuevasHabilitacion101a500Lotes && numServicio != factibilidadServiciosNuevasHabilitacionMayores500Lotes) {
                        int certificadoAgua = Parametro.SERVICIO_CertificadoFactibilidadAgua.getInt();
                        int certificadoDesague = Parametro.SERVICIO_CertificadoFactibilidadDesague.getInt();
                        if (numServicio == certificadoAgua || numServicio == certificadoDesague) {
                            throw new exceptions.ExcepcionSolicitudByContrato("OFICIO DE RESPUESTA PROVIENE DE CERTIFICADO DE FACTIBILIDAD");
                        } else {
                            throw new exceptions.ExcepcionSolicitudByContrato("OFICIO DE RESPUESTA NO PROVIENE DE FACTIBILIDAD DE ACCESO AL SERVICIO DE AGUA Y/O ALCANTARILLADO");
                        }
                    }
                }
            }

            Long solicitudConOficioRespuesta = consultaMACDAOLocal.buscarSolicitudConOficioRespuesta(s, tbOficioRpta.getTbOficioRptaPK().getOficioNumero(), anio);

            if (solicitudConOficioRespuesta != null) {
                throw new exceptions.ExcepcionSolicitudByContrato("YA EXISTE LA SOLICITUD N&Uacute;MERO " + solicitudConOficioRespuesta + " PROVENIENTE DEL OFICIO DE RESPUESTA N&Uacute;MERO " + String.format("%04d", oficioNumero) + "-" + anio);
            }

            Calendar fechaLimite1 = Calendar.getInstance();
            fechaLimite1.setTime(tbOficioRpta.getOficioFechaCreacion());
            fechaLimite1.add(Calendar.DATE, (tbOficioRpta.getOficioFechaCreacion().after((new Fecha("05/01/2019")).getDate()) ? servicioParametros.getPlazoOficioRespuesta() : servicioParametros.getPlazoOficioRespuestaAnterior()));
            Calendar fechaLimite2 = (Calendar) fechaLimite1.clone();
            fechaLimite2.add(Calendar.DATE, 1);

            Date now = Calendar.getInstance().getTime();
            if (now.after(fechaLimite2.getTime())) {
                throw new exceptions.ExcepcionSolicitudByContrato("EL PLAZO PARA SOLICITAR LA EJECUCION HA EXPIRADO, FECHA DE EMISION: " + new Fecha(tbOficioRpta.getOficioFechaCreacion()).getFecha() + " , FECHA LIMITE:  " + new Fecha(fechaLimite1.getTime()).getFecha());
            }

            TbSolicitudServicio tbSolicitudServicio = tbOficioRpta.getTbSolicitudServicio();
            if (tbSolicitudServicio == null) {
                throw new exceptions.ExcepcionSolicitudByContrato("NO SE ENCUENTRA SOLICITUD DE OFICIO DE RESPUESTA N&Uacute;MERO " + String.format("%04d", oficioNumero) + "-" + anio);
            }

            long nroSolicitud = consultaMACDAOLocal.buscarOficioRpta(s, tbOficioRpta.getTbOficioRptaPK().getOficioNumero(), anio).getTbSolicitudServicio().getNumSolicitud();

            if (administrarSolicitudesDAOLocal.buscarUltimoSeguimientoSolicitudServicio(s, nroSolicitud).getIdAreaSiguienteT().compareTo(Parametro.IdArea_CLIENTE.toString()) > 0) {
                throw new exceptions.ExcepcionSolicitudByContrato("LA SOLICITUD N&Uacute;MERO " + nroSolicitud + " QUE GENER&Oacute; EL OFICIO N° " + String.format("%04d", oficioNumero) + "-" + anio + " A&Uacute;N NO HA SIDO DERIVADA A SOLICITANTE");
            }

            servicioUsuario.verificarUsuarioProvDist(tbSolicitudServicio.getIdProvincia(), tbSolicitudServicio.getIdDistrito());

            List<TbSolicitudDatosComplementarios> tbSolicitudDatosComplementarioses = consultaMACDAOLocal.buscarTbSolicitudDatosComplementarioses(s, tbSolicitudServicio.getNumSolicitud());
            if (tbSolicitudDatosComplementarioses == null || tbSolicitudDatosComplementarioses.isEmpty()) {
                throw new exceptions.ExcepcionSolicitudByContrato("SOLICITUD NO POSEE DATOS COMPLEMENTARIOS");
            }

            List<TbOficioRptaDetalleServicios> tbOficioRptaDetalleServicioses = consultaMACDAOLocal.buscarTbOficioRptaDetalleServicios(s, tbOficioRpta.getTbOficioRptaPK().getOficioNumero(), anio);
            if (tbOficioRptaDetalleServicioses == null || tbOficioRptaDetalleServicioses.isEmpty()) {
                throw new exceptions.ExcepcionSolicitudByContrato("OFICIO DE RESPUESTA N&Uacute;MERO " + String.format("%04d", oficioNumero) + "-" + anio + " NO POSEE SERVICIOS SOLICITADOS");
            }
           // Fecha hoyFecha = new Fecha("2019-06-13");
            List<TbSolicitudServicioTipoUso> tbSolicitudServicioTiposUso=consultaMACDAOLocal.buscarTbSolicitudTiposUso(s, nroSolicitud);
            //if(tbSolicitudServicioTiposUso==null||tbSolicitudServicioTiposUso.isEmpty()){
           // if(){
               // throw new exceptions.ExcepcionSolicitudByContrato("SOLICITUD NO POSEE UNIDADES DE USO");
          //     throw new exceptions.ExcepcionSolicitudByContrato("LUCHO FECHA ACEPTADA ES DESPUES DEL 13");
          //  }
            TO_OficioRpta oficioRpta = new TO_OficioRpta(tbOficioRpta);
            oficioRpta.setNumSolicitud(tbSolicitudServicio.getNumSolicitud());
            TO_SolicitudServicio solicitudServicio = new TO_SolicitudServicio(tbSolicitudServicio);
            List<TO_SolicitudServicioTipoUso> tiposUso=new ArrayList<TO_SolicitudServicioTipoUso>();
            tiposUso.clear();
            if(tbSolicitudServicioTiposUso!=null||!tbSolicitudServicioTiposUso.isEmpty()){
                   for (TbSolicitudServicioTipoUso tbSolicitudServicioTipoUso:tbSolicitudServicioTiposUso) {
                        TO_SolicitudServicioTipoUso unidadesUso=new TO_SolicitudServicioTipoUso(tbSolicitudServicioTipoUso);
                        unidadesUso.setIdTipoUso(tbSolicitudServicioTipoUso.getIdTipoUso());
                        unidadesUso.setCantidad(tbSolicitudServicioTipoUso.getCantidad());
                        tiposUso.add(unidadesUso);
                    }
            }
         
            List<TO_SolicitudServicioDatosComplementarios> servicioDatosComplementarioses = new ArrayList<TO_SolicitudServicioDatosComplementarios>();
            servicioDatosComplementarioses.clear();
            for (TbSolicitudDatosComplementarios tbSolicitudDatosComplementarios : tbSolicitudDatosComplementarioses) {
                TbZona tbZona = consultaMACDAOLocal.buscarTbZona(s, tbSolicitudDatosComplementarios.getNumZona());
                TbVia tbVia = consultaMACDAOLocal.buscarTbVia(s, tbSolicitudDatosComplementarios.getNumVia());
                TO_SolicitudServicioDatosComplementarios complementarios = new TO_SolicitudServicioDatosComplementarios(tbSolicitudDatosComplementarios);
                complementarios.setZona(new TO_Zona(tbZona));
                complementarios.setVia(new TO_Via(tbVia));
                complementarios.setDescripcionDistrito(tbZona.getTbDistrito().getDescripcionDistrito());
                complementarios.setDescripcionProvincia(tbZona.getTbDistrito().getTbProvincia().getDescripcionProvincia());
                complementarios.setIdConexionEspecial(tbSolicitudDatosComplementarios.getIdConexionEspecial());
                complementarios.setIdSituacionPredio(tbSolicitudDatosComplementarios.getIdSituacionPredio());
                complementarios.setDescOtroSituacionPredio(tbSolicitudDatosComplementarios.getDescOtroSituacionPredio());
                complementarios.setIdTipoServicioPredio(tbSolicitudDatosComplementarios.getIdTipoServicioPredio());
                complementarios.setFlagVigenciaConexion(tbSolicitudDatosComplementarios.getFlagVigenciaConexion());
                complementarios.setMesesVigenciaConexion(tbSolicitudDatosComplementarios.getMesesVigenciaConexion());
                complementarios.setNumMedidorInstalado(tbSolicitudDatosComplementarios.getNumMedidorInstalado());
                servicioDatosComplementarioses.add(complementarios);
            }

            List<TO_OficioRptaDetalleServicios> listaServicios = new ArrayList<TO_OficioRptaDetalleServicios>();
            List<TO_OficioRptaDetalleServicios> listaActividadesAgua = new ArrayList<TO_OficioRptaDetalleServicios>();
            List<TO_OficioRptaDetalleServicios> listaActividadesAlcantarillado = new ArrayList<TO_OficioRptaDetalleServicios>();
            List<TO_OficioRptaDetalleServicios> listaActividadesAccesoriosFaltantes = new ArrayList<TO_OficioRptaDetalleServicios>();
            List<TO_OficioRptaDetalleServicios> listaActividadesCortesReaperturasAgua = new ArrayList<TO_OficioRptaDetalleServicios>();
            List<TO_OficioRptaDetalleServicios> listaActividadesCortesReaperturasAlcantarillado = new ArrayList<TO_OficioRptaDetalleServicios>();
            boolean flagCierreDrasticoConexionAgua = false;
            boolean flagCierreSimpleConexionAgua = false;
            boolean flagReaperturaSimpleConexionAgua = false;
            boolean flagReaperturaDrasticaConexionAgua = false;
            
            boolean flagCierreConexionAlcantarillado = false;
            boolean flagReaperturaConexionAlcantarillado = false;
            
            for (TbOficioRptaDetalleServicios tbOficioRptaDetalleServicios : tbOficioRptaDetalleServicioses) {
                TO_OficioRptaDetalleServicios detalle = new TO_OficioRptaDetalleServicios(tbOficioRptaDetalleServicios);
                if (Parametro.IdTipoServicioT_AGUA.compare(tbOficioRptaDetalleServicios.getIdTipoServicioT())) {
                    if (tbOficioRptaDetalleServicios.getTbServicio().getIdServicioPadre() == Parametro.SERVICIO_AccesoriosConexionesMasivas.getInt()) {
                        listaActividadesAccesoriosFaltantes.add(detalle);
                    } else if (tbOficioRptaDetalleServicios.getTbServicio().getIdServicioPadre() == Parametro.SERVICIO_CIERRE_REAPERTURA_SERVICIOS.getInt() || tbOficioRptaDetalleServicios.getTbServicio().getIdServicioPadre() == Parametro.SERVICIO_CierreSimpleConexionDeAgua.getInt() || tbOficioRptaDetalleServicios.getTbServicio().getIdServicioPadre() == Parametro.SERVICIO_CierreDrasticoConexionAgua.getInt() || tbOficioRptaDetalleServicios.getTbServicio().getIdServicioPadre() == Parametro.SERVICIO_ReaperturaSimpleConexionAgua.getInt() || tbOficioRptaDetalleServicios.getTbServicio().getIdServicioPadre() == Parametro.SERVICIO_ReaperturaDrasticaConexionAgua.getInt()) {
                        listaActividadesCortesReaperturasAgua.add(detalle);
                        if (tbOficioRptaDetalleServicios.getTbServicio().getIdServicioPadre() == Parametro.SERVICIO_CierreSimpleConexionDeAgua.getInt()) {
                            flagCierreSimpleConexionAgua = true;
                        }
                        if (tbOficioRptaDetalleServicios.getTbServicio().getIdServicioPadre() == Parametro.SERVICIO_CierreDrasticoConexionAgua.getInt()) {
                            flagCierreDrasticoConexionAgua = true;
                        }
                        if (tbOficioRptaDetalleServicios.getTbServicio().getIdServicioPadre() == Parametro.SERVICIO_ReaperturaSimpleConexionAgua.getInt()) {
                            flagReaperturaSimpleConexionAgua = false;
                        }
                        if (tbOficioRptaDetalleServicios.getTbServicio().getIdServicioPadre() == Parametro.SERVICIO_ReaperturaDrasticaConexionAgua.getInt()) {
                            flagReaperturaDrasticaConexionAgua = true;
                        }
                    } else {
                        listaActividadesAgua.add(detalle);
                    }
                } else if (Parametro.IdTipoServicioT_DESAGUE.compare(tbOficioRptaDetalleServicios.getIdTipoServicioT())) {
                    if (tbOficioRptaDetalleServicios.getTbServicio().getIdServicioPadre() == Parametro.SERVICIO_AccesoriosConexionesMasivas.getInt()) {
                        listaActividadesAccesoriosFaltantes.add(detalle);
                    } else if (tbOficioRptaDetalleServicios.getTbServicio().getIdServicioPadre() == Parametro.SERVICIO_CIERRE_REAPERTURA_CONEXIONES_DESAGUE.getInt() || tbOficioRptaDetalleServicios.getTbServicio().getIdServicioPadre() == Parametro.SERVICIO_CierreConexionAlcantarillado.getInt() || tbOficioRptaDetalleServicios.getTbServicio().getIdServicioPadre() == Parametro.SERVICIO_ReaperturaConexionAlcantarillado.getInt()) {
                        listaActividadesCortesReaperturasAlcantarillado.add(detalle);
                         if (tbOficioRptaDetalleServicios.getTbServicio().getIdServicioPadre() == Parametro.SERVICIO_CierreConexionAlcantarillado.getInt()) {
                            flagCierreConexionAlcantarillado = false;
                        }
                        if (tbOficioRptaDetalleServicios.getTbServicio().getIdServicioPadre() == Parametro.SERVICIO_ReaperturaConexionAlcantarillado.getInt()) {
                            flagReaperturaConexionAlcantarillado = true;
                        }
                    } else {
                        listaActividadesAlcantarillado.add(detalle);
                    }
                }
            }
                    
            if (!listaActividadesAgua.isEmpty()) {
                TO_OficioRptaDetalleServicios servicioAgua = new TO_OficioRptaDetalleServicios();
                servicioAgua.setCantidadMaterial(1);
                servicioAgua.setIdCorrRptadetser((long) 0);
                servicioAgua.setIdTipoServicioT(Parametro.IdTipoServicioT_AGUA.getVal());
                TbSolicitudServiciosSolicitados tbSolicitudServiciosSolicitados = (TbSolicitudServiciosSolicitados) s.getNamedQuery("TbSolicitudServiciosSolicitados.findByNumSolicitudAndNumServicio").setParameter("numSolicitud", tbSolicitudServicio.getNumSolicitud()).setParameter("numServicio", Parametro.SERVICIO_ReaperturaConexionesNuevosClientes.getInt()).uniqueResult();
                if (tbSolicitudServiciosSolicitados != null) {
                    servicioAgua.setNumServicio(Parametro.SERVICIO_IncorporacionNuevoClienteParaServicioAgua.getInt());
                    servicioAgua.setDescripcionServicio(Parametro.SERVICIO_IncorporacionNuevoClienteParaServicioAgua.getDescripcion());
                } else {
                    servicioAgua.setNumServicio(Parametro.SERVICIO_APERTURA_AGUA.getInt());
                    servicioAgua.setDescripcionServicio(Parametro.SERVICIO_APERTURA_AGUA.getDescripcion());
                }         
                servicioAgua.setMontoSinIgv(0);
                servicioAgua.setOficioNumero(oficioNumero);
                servicioAgua.setListaActividades(listaActividadesAgua);
                listaServicios.add(servicioAgua);
            }
            if (!listaActividadesAlcantarillado.isEmpty()) {
                TO_OficioRptaDetalleServicios servicioAlcantarillado = new TO_OficioRptaDetalleServicios();
                servicioAlcantarillado.setCantidadMaterial(1);
                servicioAlcantarillado.setIdCorrRptadetser((long) 0);
                servicioAlcantarillado.setIdTipoServicioT(Parametro.IdTipoServicioT_DESAGUE.getVal());
                TbSolicitudServiciosSolicitados tbSolicitudServiciosSolicitados = (TbSolicitudServiciosSolicitados) s.getNamedQuery("TbSolicitudServiciosSolicitados.findByNumSolicitudAndNumServicio").setParameter("numSolicitud", tbSolicitudServicio.getNumSolicitud()).setParameter("numServicio", Parametro.SERVICIO_ReaperturaConexionesNuevosClientes.getInt()).uniqueResult();
                if (tbSolicitudServiciosSolicitados != null) {
                    servicioAlcantarillado.setNumServicio(Parametro.SERVICIO_IncorporacionNuevoClienteParaServicioAlcantarillado.getInt());
                    servicioAlcantarillado.setDescripcionServicio(Parametro.SERVICIO_IncorporacionNuevoClienteParaServicioAlcantarillado.getDescripcion());
                } else {
                    servicioAlcantarillado.setNumServicio(Parametro.SERVICIO_APERTURA_ALCANTARILLADO.getInt());
                    servicioAlcantarillado.setDescripcionServicio(Parametro.SERVICIO_APERTURA_ALCANTARILLADO.getDescripcion());
                }/*
                Parametro p = bussinessFactibilidadLocal.parametroServicioSolicitadoFactibilidad(s, tbSolicitudServicio.getNumSolicitud(), Parametro.IdTipoServicioT_AGUA.getInt(), 1);//1 Necesitamos el padre
                servicioAgua.setNumServicio(p.getInt());
                servicioAgua.setDescripcionServicio(p.getDescripcion());
                */
                servicioAlcantarillado.setMontoSinIgv(0);
                servicioAlcantarillado.setOficioNumero(oficioNumero);
                servicioAlcantarillado.setListaActividades(listaActividadesAlcantarillado);
                listaServicios.add(servicioAlcantarillado);
            }
            /*Agregar a lista de servicios el servicio 505 cuando es conexión masiva*/
            if (!listaActividadesAccesoriosFaltantes.isEmpty()) {
                TO_OficioRptaDetalleServicios servicioAccesoriosFaltantes = new TO_OficioRptaDetalleServicios();
                servicioAccesoriosFaltantes.setCantidadMaterial(1);
                servicioAccesoriosFaltantes.setIdCorrRptadetser((long) 0);
                servicioAccesoriosFaltantes.setIdTipoServicioT(Parametro.IdTipoServicioT_AGUA_Y_DESAGUE.getVal());
                servicioAccesoriosFaltantes.setNumServicio(Parametro.SERVICIO_AccesoriosConexionesMasivas.getInt());
                servicioAccesoriosFaltantes.setDescripcionServicio(Parametro.SERVICIO_AccesoriosConexionesMasivas.getDescripcion());
                servicioAccesoriosFaltantes.setMontoSinIgv(0);
                servicioAccesoriosFaltantes.setOficioNumero(oficioNumero);
                servicioAccesoriosFaltantes.setListaActividades(listaActividadesAccesoriosFaltantes);
                listaServicios.add(servicioAccesoriosFaltantes);
            }
            
            if (!listaActividadesCortesReaperturasAgua.isEmpty()) {
                if (flagCierreSimpleConexionAgua) {
                    TO_OficioRptaDetalleServicios servicioCorteReaperturaAgua = new TO_OficioRptaDetalleServicios();
                    servicioCorteReaperturaAgua.setCantidadMaterial(1);
                    servicioCorteReaperturaAgua.setIdCorrRptadetser((long) 0);
                    servicioCorteReaperturaAgua.setIdTipoServicioT(Parametro.IdTipoServicioT_AGUA.getVal());
                    servicioCorteReaperturaAgua.setNumServicio(Parametro.SERVICIO_CierreSimpleConexionDeAgua.getInt());
                    servicioCorteReaperturaAgua.setDescripcionServicio(Parametro.SERVICIO_CierreSimpleConexionDeAgua.getDescripcion());
                    servicioCorteReaperturaAgua.setMontoSinIgv(0);
                    servicioCorteReaperturaAgua.setOficioNumero(oficioNumero);
                    servicioCorteReaperturaAgua.setListaActividades(listaActividadesCortesReaperturasAgua);
                    listaServicios.add(servicioCorteReaperturaAgua);
                }
                if (flagCierreDrasticoConexionAgua) {
                    TO_OficioRptaDetalleServicios servicioCorteReaperturaAgua = new TO_OficioRptaDetalleServicios();
                    servicioCorteReaperturaAgua.setCantidadMaterial(1);
                    servicioCorteReaperturaAgua.setIdCorrRptadetser((long) 0);
                    servicioCorteReaperturaAgua.setIdTipoServicioT(Parametro.IdTipoServicioT_AGUA.getVal());
                    servicioCorteReaperturaAgua.setNumServicio(Parametro.SERVICIO_CierreDrasticoConexionAgua.getInt());
                    servicioCorteReaperturaAgua.setDescripcionServicio(Parametro.SERVICIO_CierreDrasticoConexionAgua.getDescripcion());
                    servicioCorteReaperturaAgua.setMontoSinIgv(0);
                    servicioCorteReaperturaAgua.setOficioNumero(oficioNumero);
                    servicioCorteReaperturaAgua.setListaActividades(listaActividadesCortesReaperturasAgua);
                    listaServicios.add(servicioCorteReaperturaAgua);
                }
                if (flagReaperturaSimpleConexionAgua) {
                    TO_OficioRptaDetalleServicios servicioCorteReaperturaAgua = new TO_OficioRptaDetalleServicios();
                    servicioCorteReaperturaAgua.setCantidadMaterial(1);
                    servicioCorteReaperturaAgua.setIdCorrRptadetser((long) 0);
                    servicioCorteReaperturaAgua.setIdTipoServicioT(Parametro.IdTipoServicioT_AGUA.getVal());
                    servicioCorteReaperturaAgua.setNumServicio(Parametro.SERVICIO_ReaperturaSimpleConexionAgua.getInt());
                    servicioCorteReaperturaAgua.setDescripcionServicio(Parametro.SERVICIO_ReaperturaSimpleConexionAgua.getDescripcion());
                    servicioCorteReaperturaAgua.setMontoSinIgv(0);
                    servicioCorteReaperturaAgua.setOficioNumero(oficioNumero);
                    servicioCorteReaperturaAgua.setListaActividades(listaActividadesCortesReaperturasAgua);
                    listaServicios.add(servicioCorteReaperturaAgua);
                }
                if (flagReaperturaDrasticaConexionAgua) {
                    TO_OficioRptaDetalleServicios servicioCorteReaperturaAgua = new TO_OficioRptaDetalleServicios();
                    servicioCorteReaperturaAgua.setCantidadMaterial(1);
                    servicioCorteReaperturaAgua.setIdCorrRptadetser((long) 0);
                    servicioCorteReaperturaAgua.setIdTipoServicioT(Parametro.IdTipoServicioT_AGUA.getVal());
                    servicioCorteReaperturaAgua.setNumServicio(Parametro.SERVICIO_ReaperturaDrasticaConexionAgua.getInt());
                    servicioCorteReaperturaAgua.setDescripcionServicio(Parametro.SERVICIO_ReaperturaDrasticaConexionAgua.getDescripcion());
                    servicioCorteReaperturaAgua.setMontoSinIgv(0);
                    servicioCorteReaperturaAgua.setOficioNumero(oficioNumero);
                    servicioCorteReaperturaAgua.setListaActividades(listaActividadesCortesReaperturasAgua);
                    listaServicios.add(servicioCorteReaperturaAgua);
                }
            }
            if (!listaActividadesCortesReaperturasAlcantarillado.isEmpty()) {
                if (flagCierreConexionAlcantarillado) {
                    TO_OficioRptaDetalleServicios servicioCorteReaperturaAlcantarillado = new TO_OficioRptaDetalleServicios();
                    servicioCorteReaperturaAlcantarillado.setCantidadMaterial(1);
                    servicioCorteReaperturaAlcantarillado.setIdCorrRptadetser((long) 0);
                    servicioCorteReaperturaAlcantarillado.setIdTipoServicioT(Parametro.IdTipoServicioT_DESAGUE.getVal());
                    servicioCorteReaperturaAlcantarillado.setNumServicio(Parametro.SERVICIO_CierreConexionAlcantarillado.getInt());
                    servicioCorteReaperturaAlcantarillado.setDescripcionServicio(Parametro.SERVICIO_CierreConexionAlcantarillado.getDescripcion());
                    servicioCorteReaperturaAlcantarillado.setMontoSinIgv(0);
                    servicioCorteReaperturaAlcantarillado.setOficioNumero(oficioNumero);
                    servicioCorteReaperturaAlcantarillado.setListaActividades(listaActividadesCortesReaperturasAlcantarillado);
                    listaServicios.add(servicioCorteReaperturaAlcantarillado);
                }
                if (flagReaperturaConexionAlcantarillado) {
                    TO_OficioRptaDetalleServicios servicioCorteReaperturaAlcantarillado = new TO_OficioRptaDetalleServicios();
                    servicioCorteReaperturaAlcantarillado.setCantidadMaterial(1);
                    servicioCorteReaperturaAlcantarillado.setIdCorrRptadetser((long) 0);
                    servicioCorteReaperturaAlcantarillado.setIdTipoServicioT(Parametro.IdTipoServicioT_DESAGUE.getVal());
                    servicioCorteReaperturaAlcantarillado.setNumServicio(Parametro.SERVICIO_ReaperturaConexionAlcantarillado.getInt());
                    servicioCorteReaperturaAlcantarillado.setDescripcionServicio(Parametro.SERVICIO_ReaperturaConexionAlcantarillado.getDescripcion());
                    servicioCorteReaperturaAlcantarillado.setMontoSinIgv(0);
                    servicioCorteReaperturaAlcantarillado.setOficioNumero(oficioNumero);
                    servicioCorteReaperturaAlcantarillado.setListaActividades(listaActividadesCortesReaperturasAlcantarillado);
                    listaServicios.add(servicioCorteReaperturaAlcantarillado);
                }
                
            }
            oficioRptaSolicitud.setOficioRpta(oficioRpta);
            oficioRptaSolicitud.setListDatosComplementarios(servicioDatosComplementarioses);
            oficioRptaSolicitud.setSolicitudServicio(solicitudServicio);
            oficioRptaSolicitud.setListOficioRptaDetalleServicioses(listaServicios);
            oficioRptaSolicitud.setListaUnidadesUso(tiposUso);
        } finally {
            Sesion.cerrarSession(s);
        }
        return oficioRptaSolicitud;
    }
    
    private void verificarSolicitudAnterior(TbSolicitudServicio tbSolicitudServicioAnterior) throws ExceptionComercial, Exception {
        if (tbSolicitudServicioAnterior == null) {
            throw new ExceptionAdministrarSolicitudes("NO EXISTE SOLICITUD");
        }
        if (!Parametro.IdEstadoAtencionSolicitudT_ANULADO.compare(tbSolicitudServicioAnterior.getIdEstadoAtencionT())) {
            throw new ExceptionAdministrarSolicitudes("NO PUEDE REGISTRARSE SOLICITUD DE SERVICIO A PARTIR DE SOLICITUD N&deg;  " + tbSolicitudServicioAnterior.getNumSolicitud());
        }

        TbOficioRpta tbOficioRpta = tbSolicitudServicioAnterior.getTbOficioRpta();
        if (tbOficioRpta != null) {
            Collection<TbSolicitudServicio> tbSolicitudServicioCollection = tbOficioRpta.getTbSolicitudServicioCollection();
            for (TbSolicitudServicio tbSolicitudServicio : tbSolicitudServicioCollection) {
                if (!Parametro.IdEstadoAtencionSolicitudT_ANULADO.compare(tbSolicitudServicio.getIdEstadoAtencionT())) {
                    throw new ExceptionAdministrarSolicitudes("YA SE HA GENERADO UNA SOLICITUD DE SERVICIO A PARTIR DE SOLICITUD N&deg;  " + tbSolicitudServicioAnterior.getNumSolicitud());
                }
            }
        }
//        else {
//           //throw new ExceptionAdministrarSolicitudes("SOLICITUD DE SERVICIO NO PROVIENE DE OFICIO DE RESPUESTA");
//       }

        servicioUsuario.verificarUsuarioProvDist(tbSolicitudServicioAnterior.getIdProvincia(), tbSolicitudServicioAnterior.getIdDistrito());
    }

    @Override
    public TO_SolicitudAnterior buscarTO_SolicitudAnterior(long numSolicitud) throws ExceptionComercial, Exception {
        TO_SolicitudAnterior nuevaSolicitud = new TO_SolicitudAnterior();
        Session s = null;
        try {
            s = Sesion.getSesionComercial();
            TbSolicitudServicio tbSolicitudServicioAnterior = administrarSolicitudesDAOLocal.buscarSolicitudServicio(s, numSolicitud);
            verificarSolicitudAnterior(tbSolicitudServicioAnterior);
            
            TO_SolicitudServicio solicitudServicio = new TO_SolicitudServicio(tbSolicitudServicioAnterior);
            
            List<TbSolicitudDatosComplementarios> tbSolicitudDatosComplementarioses = consultaMACDAOLocal.buscarTbSolicitudDatosComplementarioses(s, tbSolicitudServicioAnterior.getNumSolicitud());
            if (tbSolicitudDatosComplementarioses == null || tbSolicitudDatosComplementarioses.isEmpty()) {
                throw new exceptions.ExcepcionSolicitudByContrato("SOLICITUD NO POSEE DATOS COMPLEMENTARIOS");
            }
            Collection<TbSolicitudServiciosSolicitados> tbServiciosSolicitadosCollection = tbSolicitudServicioAnterior.getTbSolicitudServiciosSolicitadosCollection();
            List<TO_SolicitudServiciosSolicitados> colateralesSolicitados = new ArrayList<TO_SolicitudServiciosSolicitados>();
            List<TO_SolicitudServiciosSolicitados> actividadesSolicitados = new ArrayList<TO_SolicitudServiciosSolicitados>();
            if (tbServiciosSolicitadosCollection == null || tbServiciosSolicitadosCollection.isEmpty()) {
                throw new exceptions.ExcepcionSolicitudByContrato("SOLICITUD N&Uacute;MERO " + numSolicitud + " NO POSEE SERVICIOS SOLICITADOS");
            }
            for (TbSolicitudServiciosSolicitados tbServicioSolicitado : tbServiciosSolicitadosCollection) {
                if (Parametro.IdClaseActividadServ_COLATERAL.getInt() == (tbServicioSolicitado.getTbServicio().getIdClaseActividadT())) {
                    colateralesSolicitados.add(new TO_SolicitudServiciosSolicitados(tbServicioSolicitado));
                } else {
                    actividadesSolicitados.add(new TO_SolicitudServiciosSolicitados(tbServicioSolicitado));
                }

            }
            List<TO_SolicitudAnteriorDatosComplementarios> servicioDatosComplementarioses = new ArrayList<TO_SolicitudAnteriorDatosComplementarios>();
            servicioDatosComplementarioses.clear();
            for (TbSolicitudDatosComplementarios tbSolicitudDatosComplementarios : tbSolicitudDatosComplementarioses) {
                TbZona tbZona = consultaMACDAOLocal.buscarTbZona(s, tbSolicitudDatosComplementarios.getNumZona());
                TbVia tbVia = consultaMACDAOLocal.buscarTbVia(s, tbSolicitudDatosComplementarios.getNumVia());
                TO_SolicitudAnteriorDatosComplementarios complementarios = new TO_SolicitudAnteriorDatosComplementarios(tbSolicitudDatosComplementarios);
                complementarios.setZona(new TO_Zona(tbZona));
                complementarios.setVia(new TO_Via(tbVia));
                complementarios.setDescripcionDistrito(tbZona.getTbDistrito().getDescripcionDistrito());
                complementarios.setDescripcionProvincia(tbZona.getTbDistrito().getTbProvincia().getDescripcionProvincia());
                servicioDatosComplementarioses.add(complementarios);
            }

            Collection<TbSolicitudDocumentosAdjuntos> documentosAdjuntosCollection = tbSolicitudServicioAnterior.getTbSolicitudDocumentosAdjuntosCollection();
            List<DatosAdjuntosSolicitud> documentosAdjuntos = Utiles_Convert_Entidad_TO.convierteListTbSolicitudDocumentosAdjuntos(documentosAdjuntosCollection);

            nuevaSolicitud.setSolicitudServicio(solicitudServicio);
            nuevaSolicitud.setListDatosComplementarios(servicioDatosComplementarioses);
            nuevaSolicitud.setListaActividadesSolicitados(actividadesSolicitados);
            nuevaSolicitud.setListaColateralesSolicitados(colateralesSolicitados);
            nuevaSolicitud.setListDocumentosAdjuntos(documentosAdjuntos);

            TbOficioRpta tbOficioRpta = tbSolicitudServicioAnterior.getTbOficioRpta();
            if (tbOficioRpta != null) {
            nuevaSolicitud.setOficioNumero(String.valueOf(tbOficioRpta.getTbOficioRptaPK().getOficioNumero()));
            nuevaSolicitud.setOficioNumeroLocal(String.valueOf(tbOficioRpta.getOficioNumLocal()));
            nuevaSolicitud.setOficioAnio(String.valueOf(tbOficioRpta.getTbOficioRptaPK().getOficioAnio()));
            }

        } finally {
            Sesion.cerrarSession(s);
        }
        return nuevaSolicitud;
    }

    @Override
    public TbOficioRpta buscarOficioRpta(long numOficio, int anio) throws Exception {
        TbOficioRpta tbOficioRpta = null;
        Session s = null;
        try {
            s = Sesion.getSesionComercial();
            tbOficioRpta = this.consultaMACDAOLocal.buscarOficioRpta(s, numOficio, anio);
        } finally {
            Sesion.cerrarSession(s);
        }
        return tbOficioRpta;
    }

    @Override
    public TbOficioRpta buscarTbOficioRpta(Long oficioNumero, int anio, Long idCorrZonal) throws Exception {
        TbOficioRpta tbOficioRpta = null;
        Session s = null;
        try {
            s = Sesion.getSesionComercial();
            tbOficioRpta = this.consultaMACDAOLocal.buscarTbOficioRpta(s, oficioNumero, anio, idCorrZonal);
        } finally {
            Sesion.cerrarSession(s);
        }
        return tbOficioRpta;
    }

    @Override
    public TbOficioRpta buscarTbOficioRpta(Long oficioNumero, Integer oficioAnio) throws Exception {
        TbOficioRpta tbOficioRpta = null;
        Session s = null;
        try {
            s = Sesion.getSesionComercial();
            tbOficioRpta = this.consultaMACDAOLocal.buscarTbOficioRpta(s, oficioNumero, oficioAnio);
        } finally {
            Sesion.cerrarSession(s);
        }
        return tbOficioRpta;
    }

    @Override
    public List<TbFactibilidadUu> buscarListaUnidadesUsoFactibilidad(int numFactibilidad) throws Exception {
        Session s = null;
        List<TbFactibilidadUu> lista = null;
        try {
            s = Sesion.getSesionComercial();
            lista = this.consultaMACDAOLocal.buscarListaUnidadesUsoFactibilidad(s, numFactibilidad);
        } finally {
            Sesion.cerrarSession(s);
        }
        return lista;
    }

    @Override
    public List<TbFactibilidadMat> buscarListaMaterialesFactibilidad(int numFactibilidad) throws Exception {
        List<TbFactibilidadMat> lista = null;
        Session s = null;
        try {
            s = Sesion.getSesionComercial();
            lista = this.consultaMACDAOLocal.buscarListaMaterialesFactibilidad(s, numFactibilidad);
        } finally {
            Sesion.cerrarSession(s);
        }
        return lista;
    }

    @Override
    public TbReciboColateral buscarReciboColateral(Long numSolicitud) throws Exception {
        Session s = null;
        TbReciboColateral tbReciboColateral = null;
        try {
            s = Sesion.getSesionComercial();
            tbReciboColateral = consultaMACDAOLocal.buscarReciboColateral(s, numSolicitud);
        } finally {
            Sesion.cerrarSession(s);
        }
        return tbReciboColateral;
    }

    @Override
    public Long getNumServicioByNumSolicitud(Long numSolicitud) throws Exception {
        Session s = null;
        Long numServicio = null;
        try {
            s = Sesion.getSesionComercial();
            numServicio = consultaMACDAOLocal.getNumServicioByNumSolicitud(s, numSolicitud);
        } finally {
            Sesion.cerrarSession(s);
        }
        return numServicio;
    }

    @Override
    public List<TO_ReciboColateral> buscarColateralCRC__MAC(Integer opcBusqueda, String numRecibo, Long numSolicitud, String idTipoDoc, String numDoc) throws Exception {
        Session s = null;
        List<TO_ReciboColateral> listReciboColateral = null;
        try {
            s = Sesion.getSesionComercial();
            String[] codigoRecibo = new String[4];
            if (opcBusqueda == 1) {//Por numero de recibo                
                codigoRecibo = Funciones.getCodigosRecibo(numRecibo);
                if (codigoRecibo[3].length() != 15 && codigoRecibo[3].length() != 16) {
                    throw new ExceptionComercial("NUMERO DE RECIBO COLATERAL INCORRECTO");
                }
            }
            listReciboColateral = consultaMACDAOLocal.buscarColateralCRC__MAC(s, opcBusqueda, codigoRecibo[0], codigoRecibo[1], codigoRecibo[2], numSolicitud, idTipoDoc, numDoc);
        } catch (Exception e) {
            throw e;
        } finally {
            Sesion.cerrarSession(s);
        }
        return listReciboColateral;
    }

    @Override
    public TO_DesagueIndustrialInspeccion detalleVMAImporteFacturado(Long suministro) throws Exception {
        Session s = null;
        TO_DesagueIndustrialInspeccion obj = null;
        try {
            s = Sesion.getSesionComercial();
            obj = consultaMACDAOLocal.detalleVMAImporteFacturado(s, suministro);
        } catch (Exception e) {
            e.printStackTrace();
            throw e;
        } finally {
            Sesion.cerrarSession(s);
        }
        return obj;
    }

    @Override
    public List<TO_Nota> buscarNotaCNP__MAC(Integer opcBusqueda, String numNota, Long numSolicitud, String idTipoDoc, String numDoc) throws Exception {
        Session s = null;
        List<TO_Nota> listNotas = null;
        try {
            s = Sesion.getSesionComercial();
            String[] codigoNota = new String[4];
            if (opcBusqueda == 1) {//Por numero de recibo                
                codigoNota = Funciones.getCodigosRecibo(numNota);
                if (codigoNota[3].length() != 15 && codigoNota[3].length() != 16) {
                    throw new ExceptionComercial("NUMERO DE NOTA INCORRECTO");
                }
            }
            listNotas = consultaMACDAOLocal.buscarNotaCNP__MAC(s, opcBusqueda, codigoNota[0], codigoNota[1], codigoNota[2], numSolicitud, idTipoDoc, numDoc);
        } catch (Exception e) {
            e.printStackTrace();
            throw e;
        } finally {
            Sesion.cerrarSession(s);
        }
        return listNotas;
    }

    @Override
    public List<Solicitud> buscarSolicitudesPorFecha(Date fechaInicio, Date fechaFin) throws RuntimeException {
        Session s = null;
        List<Solicitud> listSolicitudes = new ArrayList<Solicitud>();
        try {
            s = Sesion.getSesionComercial();
            if (fechaFin != null && fechaInicio != null) {
                if (fechaFin.before(fechaInicio)) throw new IllegalArgumentException("FECHA FIN DEBE SER DESPUE;S DE FECHA INICIO");                
            }
            List<TbSolicitudDatosComplementarios> obtenerSolicitudes = consultaMACDAOLocal.buscarSolicitudesPorFecha(s, fechaInicio, fechaFin);
            listSolicitudes = convertirListaTbSolDatComAListaSol(obtenerSolicitudes);
        } finally {
            Sesion.cerrarSession(s);
        }
        return listSolicitudes;
    }

    @Override
    public TO_RecursoApelacion buscarRecursoApelacionPorReclamoParaRegistrarResolucionSunass(Long numReclamo) throws Exception {
        Session s = null;
        TO_RecursoApelacion objRecursoApelacion = new TO_RecursoApelacion();
        try {
            s = Sesion.getSesionComercial();            
            objRecursoApelacion = consultaMACDAOLocal.buscarRecursoApelacionPorReclamoParaRegistrarResolucionSunass(s, numReclamo);
        } finally {
            Sesion.cerrarSession(s);
        }

        return objRecursoApelacion;
    }

    @Override
    public Long getReclamoByRecursoApelacion(Long id_corr_reclamo_resolucion) throws RuntimeException {
        Session s = null;
        Long objRecursoApelacion = null;
        try {
            s = Sesion.getSesionComercial();
            objRecursoApelacion = consultaMACDAOLocal.getReclamoByRecursoApelacion(s, id_corr_reclamo_resolucion);
        } finally {
            Sesion.cerrarSession(s);
        }

        return objRecursoApelacion;
    }

    @Override
    public Long getIdCorrRecursoApelacion(long resolucionApelada) throws RuntimeException {
        Session s = null;
        Long objRecursoApelacion = null;
        try {
            s = Sesion.getSesionComercial();
            objRecursoApelacion = consultaMACDAOLocal.getIdCorrRecursoApelacion(s, resolucionApelada);
        } finally {
            Sesion.cerrarSession(s);
        }

        return objRecursoApelacion;
    }

    @Override
    public List<Solicitud> buscarSolicitudesPorDocumento(String idTipoDoc, String doc) throws RuntimeException {
        Session s = null;
        List<Solicitud> listSolicitudes = new ArrayList<Solicitud>();
        try {
            s = Sesion.getSesionComercial();
            if (idTipoDoc == null || doc == null) {
                throw new IllegalArgumentException("SE NECESITA EL TIPO DE DOCUMENTO CON EL N&Uacute;MERO");
            }
            List<TbSolicitudDatosComplementarios> obtenerSolicitudes = consultaMACDAOLocal.buscarSolicitudesPorDocumento(s, idTipoDoc, doc);
            listSolicitudes = convertirListaTbSolDatComAListaSol(obtenerSolicitudes);
        } finally {
            Sesion.cerrarSession(s);
        }
        return listSolicitudes;
    }

    @Override
    public List<TO_EstadoArticulo> listAllEstadoArticulo() throws RuntimeException {
        Session s = null;
        List<TO_EstadoArticulo> lista = new ArrayList<TO_EstadoArticulo>();
        try {
            s = Sesion.getSesionComercial();
            lista = consultaMACDAOLocal.listAllEstadoArticulo(s);
        } finally {
            Sesion.cerrarSession(s);
        }
        return lista;
    }

    @Override
    public List<Solicitud> buscarSolicitudesPorNombreSolicitante(String nombreSolicitante) throws RuntimeException {
        Session s = null;
        List<Solicitud> listSolicitudes = new ArrayList<Solicitud>();
        try {
            s = Sesion.getSesionComercial();
            if (nombreSolicitante == null || nombreSolicitante == null) {
                throw new IllegalArgumentException("SE NECESITA EL TIPO DE NOMBRE DE SOLICITANTE.");
            }
            List<TbSolicitudDatosComplementarios> obtenerSolicitudes = consultaMACDAOLocal.buscarSolicitudesPorNombreSolicitante(s, nombreSolicitante);
            listSolicitudes = convertirListaTbSolDatComAListaSol(obtenerSolicitudes);
        } finally {
            Sesion.cerrarSession(s);
        }
        return listSolicitudes;
    }

    @Override
    public List<Solicitud> buscarSolicitudes(String idTipoDoc, String doc, Date fechaInicio, Date fechaFin) throws RuntimeException {
        Session s = null;
        List<Solicitud> listSolicitudes = new ArrayList<Solicitud>();
        try {
            s = Sesion.getSesionComercial();
            if (fechaFin != null && fechaInicio != null) {
                if (fechaFin.before(fechaInicio)) {
                    throw new IllegalArgumentException("FECHA FIN DEBE SER DESPUE;S DE FECHA INICIO");
                }
            }

            if (idTipoDoc == null || doc == null) {
                throw new IllegalArgumentException("SE NECESITA EL TIPO DE DOCUMENTO CON EL N&Uacute;MERO");
            }

            List<TbSolicitudDatosComplementarios> obtenerSolicitudes = consultaMACDAOLocal.buscarSolicitudes(s, idTipoDoc, doc, fechaInicio, fechaFin);
            listSolicitudes = convertirListaTbSolDatComAListaSol(obtenerSolicitudes);
        } finally {
            Sesion.cerrarSession(s);
        }
        return listSolicitudes;
    }

    private List<Solicitud> convertirListaTbSolDatComAListaSol(List<TbSolicitudDatosComplementarios> listaTbSolicitudesComplementarioses) {
        List<Solicitud> listSolicitudes = new ArrayList<Solicitud>();
        for (TbSolicitudDatosComplementarios sol : listaTbSolicitudesComplementarioses) {
            Solicitud solicitud = new Solicitud();
            TbSolicitudServicio tbSolicitudServicio = sol.getTbSolicitudServicio();
            Parametro estadoAtencion = Parametro.getEstadoAtencionSolicitud(tbSolicitudServicio.getIdEstadoAtencionT());

            solicitud.setNombreCompleto(sol.getNombre(), sol.getApellidoPaterno(), sol.getApellidoMaterno());
            solicitud.setCodigoCliente(sol.getCodigoCliente());
            solicitud.setIdDistrito(sol.getIdDistrito());
            solicitud.setIdProvincia(sol.getIdProvincia());
            solicitud.setIdTipoDocumentoT(sol.getIdTipoDocumentoT());
            solicitud.setNumSolicitud(tbSolicitudServicio.getNumSolicitud());
            solicitud.setEstadoAtencion(estadoAtencion.toTO_ObjetoTipo());
            Date fecha = sol.getTbSolicitudServicio().getFecha();
            if (fecha != null) {
                solicitud.setFecha(new Fecha(fecha).getFecha());
            }
            listSolicitudes.add(solicitud);
        }
        Collections.sort(listSolicitudes, new Comparator<Solicitud>() {
            @Override
            public int compare(Solicitud o1, Solicitud o2) {
                return (int) (o1.getNumSolicitud() - o2.getNumSolicitud());
            }
        });
        return listSolicitudes;
    }

    @Override
    public TbReciboFacturacion buscarReciboFacturacion(Long id_corr_recfac) throws Exception {
        TbReciboFacturacion tbReciboFacturacion = null;
        Session s = null;
        try {
            s = Sesion.getSesionComercial();
            tbReciboFacturacion = consultaMACDAOLocal.buscarReciboFacturacion(s, id_corr_recfac);
        } finally {
            Sesion.cerrarSession(s);
        }
        return tbReciboFacturacion;
    }

    @Override
    public MontosSuministro obtenerMontosSuministro(long numInscripcion) {
        MontosSuministro ms = null;
        Session s = null;
        try {
            s = Sesion.getSesionComercial();
            ms = consultaMACDAOLocal.obtenerMontosSuministroCtaCte(s, numInscripcion);
        } finally {
            Sesion.cerrarSession(s);
        }
        return ms;
    }

    @Override
    public List<TbReciboFacturacionCargos> buscarDetalleReciboFacturacion(Long id_corr_recfac) throws Exception {
        List<TbReciboFacturacionCargos> lista;
        Session s = null;
        try {
            s = Sesion.getSesionComercial();
            lista = consultaMACDAOLocal.buscarDetalleReciboFacturacion(s, id_corr_recfac);
        } finally {
            Sesion.cerrarSession(s);
        }
        return lista;
    }

    @Override
    public List<mac_TableBeanBinding_Recibos_x_Suministro> buscarlistaRecibos_x_Suministro(Long num_inscripcion, Date fecha1, Date fecha2) throws Exception {
        List<mac_TableBeanBinding_Recibos_x_Suministro> lista = null;
        Session s = null;
        try {
            s = Sesion.getSesionComercial();
            lista = consultaMACDAOLocal.buscarListaRecibos_x_Suministro(s, num_inscripcion, fecha1, fecha2);
        } finally {
            Sesion.cerrarSession(s);
        }
        return lista;
    }

    @Override
    public List<mac_TableBeanBinding_Detalle_Recibos_x_Suministro> buscarDetalleReciboFacturacion_Pojo(Long id_corr_recfac) throws Exception {
        List<mac_TableBeanBinding_Detalle_Recibos_x_Suministro> lista = null;
        Session s = null;
        try {
            s = Sesion.getSesionComercial();
            lista = consultaMACDAOLocal.buscarDetalleReciboFacturacion_Pojo(s, id_corr_recfac);
        } finally {
            Sesion.cerrarSession(s);
        }
        return lista;
    }

    @Override
    public List<mac_TableBeanBinding_Detalle_Recibos_x_Suministro> buscarDetalleNota_Pojo(Long id_corrTbNota) throws Exception {
        List<mac_TableBeanBinding_Detalle_Recibos_x_Suministro> lista = null;
        Session s = null;
        try {
            s = Sesion.getSesionComercial();
            lista = consultaMACDAOLocal.buscarDetalleNota_Pojo(s, id_corrTbNota);
        } finally {
            Sesion.cerrarSession(s);
        }
        return lista;
    }

    @Override
    public List<mac_TableBeanBinding_buscarSuministro_Avanzada> buscarSuministro_Avanzada(String nombre, String via, String zona, String direccion, int idProvincia, int idDistrito) throws RuntimeException {
        List<mac_TableBeanBinding_buscarSuministro_Avanzada> lista = null;
        Session s = null;
        try {
            s = Sesion.getSesionComercial();
            lista = consultaMACDAOLocal.buscarSuministro_Avanzada(s, nombre, via, zona, direccion, idProvincia, idDistrito);
        } finally {
            Sesion.cerrarSession(s);
        }
        return lista;
    }

    @Override
    public List<mac_TableBeanBinding_buscarSuministro_Avanzada> buscarSuministro_Tipo_Documento(String tipoDocumento, String numeroDocumento) throws RuntimeException {
        List<mac_TableBeanBinding_buscarSuministro_Avanzada> lista = null;
        Session s = null;
        try {
            s = Sesion.getSesionComercial();
            lista = consultaMACDAOLocal.buscarSuministro_Tipo_Documento(s, tipoDocumento, numeroDocumento);
        } finally {
            Sesion.cerrarSession(s);
        }
        return lista;
    }

    @Override
    public List<mac_TableBeanBinding_Documento> buscarDocumentosApelacion(int tipoBusqueda, String nombre, String tipoDocumento, String numeroDocumento, Date fechaMenor, Date fechaMayor, Integer limite, Boolean anulados) throws RuntimeException {
        List<mac_TableBeanBinding_Documento> lista = null;
        Session s = null;
        try {
            s = Sesion.getSesionComercial();
            lista = consultaMACDAOLocal.buscarDocumentosApelacion(s, tipoBusqueda, nombre, tipoDocumento, numeroDocumento, fechaMenor, fechaMayor, limite, anulados);
        } finally {
            Sesion.cerrarSession(s);
        }
        return lista;
    }

    @Override
    public List<mac_TableBeanBinding_Documento> buscarDocumentosAplicacion(int tipoBusqueda, String nombre, String tipoDocumento, String numeroDocumento, Date fechaMenor, Date fechaMayor, Integer limite, Boolean anulados) throws RuntimeException {
        List<mac_TableBeanBinding_Documento> lista = null;
        Session s = null;
        try {
            s = Sesion.getSesionComercial();
            lista = consultaMACDAOLocal.buscarDocumentosAplicacion(s, tipoBusqueda, nombre, tipoDocumento, numeroDocumento, fechaMenor, fechaMayor, limite, anulados);
        } finally {
            Sesion.cerrarSession(s);
        }
        return lista;
    }

    @Override
    public List<mac_TableBeanBinding_Documento> buscarDocumentosReconsideracion(int tipoBusqueda, String nombre, String tipoDocumento, String numeroDocumento, Date fechaMenor, Date fechaMayor, Integer limite, Boolean anulados) throws RuntimeException {
        List<mac_TableBeanBinding_Documento> lista = null;
        Session s = null;
        try {
            s = Sesion.getSesionComercial();
            lista = consultaMACDAOLocal.buscarDocumentosReconsideracion(s, tipoBusqueda, nombre, tipoDocumento, numeroDocumento, fechaMenor, fechaMayor, limite, anulados);
        } finally {
            Sesion.cerrarSession(s);
        }
        return lista;
    }

    @Override
    public List<mac_TableBeanBinding_Documento> buscarDocumentosReclamo(int tipoBusqueda, String nombre, String tipoDocumento, String numeroDocumento, Date fechaMenor, Date fechaMayor, Integer limite, Boolean anulados) throws RuntimeException {
        List<mac_TableBeanBinding_Documento> lista = null;
        Session s = null;
        try {
            s = Sesion.getSesionComercial();
            lista = consultaMACDAOLocal.buscarDocumentosReclamo(s, tipoBusqueda, nombre, tipoDocumento, numeroDocumento, fechaMenor, fechaMayor, limite, anulados);
        } finally {
            Sesion.cerrarSession(s);
        }
        return lista;
    }

    @Override
    public List<mac_TableBeanBinding_Documento> buscarDocumentosProblema(int tipoBusqueda, String nombre, String tipoDocumento, String numeroDocumento, Date fechaMenor, Date fechaMayor, Integer limite, Boolean anulados) throws RuntimeException {
        List<mac_TableBeanBinding_Documento> lista = null;
        Session s = null;
        try {
            s = Sesion.getSesionComercial();
            lista = consultaMACDAOLocal.buscarDocumentosProblema(s, tipoBusqueda, nombre, tipoDocumento, numeroDocumento, fechaMenor, fechaMayor, limite, anulados);
        } finally {
            Sesion.cerrarSession(s);
        }
        return lista;
    }

    @Override
    public List<mac_TableBeanBinding_Documento> buscarDocumentosSolicitud(int tipoBusqueda, String nombre, String tipoDocumento, String numeroDocumento, Date fechaMenor, Date fechaMayor, Integer limite, Boolean anulados) throws RuntimeException {
        List<mac_TableBeanBinding_Documento> lista = null;
        Session s = null;
        try {
            s = Sesion.getSesionComercial();
            lista = consultaMACDAOLocal.buscarDocumentosSolicitud(s, tipoBusqueda, nombre, tipoDocumento, numeroDocumento, fechaMenor, fechaMayor, limite, anulados);
        } finally {
            Sesion.cerrarSession(s);
        }
        return lista;
    }

    @Override
    public List<TO_Consulta_Contrato> buscarContratoPendienteDniSolicitante(int tipoBusqueda, String idTipoDocumentoT, String numDocumento, String nombreSolicitante, int limite) throws RuntimeException {
        List<TO_Consulta_Contrato> lista = null;
        Session s = null;
        try {
            s = Sesion.getSesionComercial();
            lista = consultaMACDAOLocal.buscarContratoPendienteDniSolicitante(s, tipoBusqueda, idTipoDocumentoT, numDocumento, nombreSolicitante, limite);
        } finally {
            Sesion.cerrarSession(s);
        }
        return lista;
    }

    @Override
    public List<TO_Consulta_By_DNI_Nombre_Solicitud> buscarOficioRespuesta(int tipoBusqueda, String idTipoDoc, String numDoc, String solicitante, int limite) throws RuntimeException {
        List<TO_Consulta_By_DNI_Nombre_Solicitud> lista = null;
        Session s = null;
        try {
            s = Sesion.getSesionComercial();
            lista = consultaMACDAOLocal.buscarOficioRespuesta(s, tipoBusqueda, idTipoDoc, numDoc, solicitante, limite);
        } finally {
            Sesion.cerrarSession(s);
        }
        return lista;
    }

    @Override
    public List<mac_TableBeanBinding_Documento> buscarDocumentosNegociacion(int tipoBusqueda, String nombre, String tipoDocumento, String numeroDocumento, Date fechaMenor, Date fechaMayor, Integer limite, Boolean anulados) {
        List<mac_TableBeanBinding_Documento> lista = null;
        Session s = null;
        try {
            s = Sesion.getSesionComercial();
            lista = consultaMACDAOLocal.buscarDocumentosNegociacion(s, tipoBusqueda, nombre, tipoDocumento, numeroDocumento, fechaMenor, fechaMayor, limite, anulados);
        } finally {
            Sesion.cerrarSession(s);
        }
        return lista;
    }

    @Override
    public List<TbServicio> buscarServicios_filtroFactibilidad(TbFactibilidad factibilidad) throws Exception {
        List<TbServicio> lista_filtrada = null;
        Session s = null;
        try {
            s = Sesion.getSesionComercial();
            lista_filtrada = consultaMACDAOLocal.buscarServicios_filtroFactibilidad(s, factibilidad);
        } finally {
            Sesion.cerrarSession(s);
        }

        return lista_filtrada;
    }

    @Override
    public TO_ServiciosFactibilidad buscarServiciosFactibilidad(TbFactibilidad factibilidad) throws Exception {
        TO_ServiciosFactibilidad tosf = null;
        Session s = null;
        try {
            s = Sesion.getSesionComercial();
            tosf = consultaMACDAOLocal.buscarServiciosFactibilidad(s, factibilidad);
        } finally {
            Sesion.cerrarSession(s);
        }

        return tosf;
    }

    @Override
    public TbContratoSuministroPendiente buscarContratoPendiente(Integer numContrato) throws Exception {
        TbContratoSuministroPendiente tbContratoSuministroPendiente;
        Session s = null;
        try {
            s = Sesion.getSesionComercial();
            tbContratoSuministroPendiente = consultaMACDAOLocal.buscarContratoPendiente(s, numContrato);
        } finally {
            Sesion.cerrarSession(s);
        }

        return tbContratoSuministroPendiente;
    }

    @Override
    public TbOficioRptaPK buscarOficioRpta(Integer idCorrNumContratoPendiente) throws Exception {
        TbOficioRptaPK oficioRpta;
        Session s = null;
        try {
            s = Sesion.getSesionComercial();
            oficioRpta = consultaMACDAOLocal.buscarOficioRpta(s, idCorrNumContratoPendiente);
        } finally {
            Sesion.cerrarSession(s);
        }

        return oficioRpta;
    }

    @Override
    public TbContratoSuministroPendiente buscarContratoPendienteNumeroSolicitud(Long numSolicitud) throws Exception {
        TbContratoSuministroPendiente tbContratoSuministroPendiente;
        Session s = null;
        try {
            s = Sesion.getSesionComercial();
            tbContratoSuministroPendiente = consultaMACDAOLocal.buscarContratoPendienteNumeroSolicitud(s, numSolicitud);
        } finally {
            Sesion.cerrarSession(s);
        }

        return tbContratoSuministroPendiente;
    }

    @Override
    public List<mac_TableBeanBinding_Consulta_Cuenta_Corriente_Cabecera> buscarConsultaCuentaCorrienteDatos(Long num_inscripcion) throws Exception {
        List<mac_TableBeanBinding_Consulta_Cuenta_Corriente_Cabecera> lista;
        Session s = null;
        try {
            s = Sesion.getSesionComercial();
            lista = consultaMACDAOLocal.buscarConsultaCuentaCorrienteDatos(s, num_inscripcion);
            //lista = s.getNamedQuery("mac_TableBeanBinding_Consulta_Cuenta_Corriente_Cabecera.getCabezaCuentaCorriente").setLong(0, num_inscripcion).list();
        } finally {
            Sesion.cerrarSession(s);
        }

        return lista;
    }
    
    @Override
    public mac_TableBeanBinding_Consulta_Cuenta_Corriente_Cabecera buscarConsultaCuentaCorrienteDatosPojo(Long num_inscripcion) throws Exception {
        mac_TableBeanBinding_Consulta_Cuenta_Corriente_Cabecera datosSuministro;
        Session s = null;
        try {
            s = Sesion.getSesionComercial();
            datosSuministro = consultaMACDAOLocal.buscarConsultaCuentaCorrienteDatosPojo(s, num_inscripcion);            
        } finally {
            Sesion.cerrarSession(s);
        }

        return datosSuministro;
    }

    @Override
    public List<mac_TableBeanBinding_Consulta_Cuenta_Corriente_Detalle> buscarConsultaCuentaCorrienteDetalle(Long num_inscripcion) throws Exception {
        List<mac_TableBeanBinding_Consulta_Cuenta_Corriente_Detalle> lista;
        Session s = null;
        try {
            s = Sesion.getSesionComercial();
            
            lista =
            	    s.createNamedQuery("mac_TableBeanBinding_Consulta_Cuenta_Corriente_Detalle.getDetalleCuentaCorriente", mac_TableBeanBinding_Consulta_Cuenta_Corriente_Detalle.class)
            	     .setParameter(1, num_inscripcion)
            	     .list();
            
        } finally {
            Sesion.cerrarSession(s);
        }

        return lista;
    }

    @Override
    public boolean is_existeDeclaracionJuradaConvenio(Long num_convenio) throws Exception {
        Session s = null;
        TbConvenioDeclaracionJurada01 jurada01;
        TbConvenioDeclaracionJurada02 jurada02;
        try {
            s = Sesion.getSesionComercial();
            
            jurada01 = s.createNativeQuery("from TbConvenioDeclaracionJurada01 as o where o.tbConvenio.idCorrConvenios=? ", TbConvenioDeclaracionJurada01.class)
            		.setParameter(1, num_convenio)
            		.getSingleResult();
            
            if (jurada01 != null) {
                return true;
            }
            
            jurada02 = s.createNativeQuery("from TbConvenioDeclaracionJurada02 as o where o.tbConvenio.idCorrConvenios=?", TbConvenioDeclaracionJurada02.class)
            		.setParameter(1, num_convenio)
            		.getSingleResult();
            
            if (jurada02 != null) {
                return true;
            }

        } finally {
            Sesion.cerrarSession(s);
        }
        return false;

    }

    private void validarSolicitudPorConfirmar(TbSolicitudServicio tbSolicitudServicio) {
        if (tbSolicitudServicio == null) {
            throw new ExceptionComercial("SOLICITUD NO ENCONTRADA");
        }

        Parametro estadoAtencion = Parametro.getEstadoAtencionSolicitud(tbSolicitudServicio.getIdEstadoAtencionT());
        switch (estadoAtencion) {
            case IdEstadoAtencionSolicitudT_ESPERA_DOCUMENTOS:
                verificarSolicitudDocumentosPendientes(tbSolicitudServicio);
                break;
            default:
                throw new ExceptionComercial("SOLICITUD SE ENCUENTRA EN ESTADO: " + estadoAtencion.getDescripcion());
        }
    }

    private void verificarSolicitudDocumentosPendientes(TbSolicitudServicio tbSolicitudServicio) {
        Collection<TbSolicitudDocumentosAdjuntos> tbSolicitudDocumentosAdjuntosCollection = tbSolicitudServicio.getTbSolicitudDocumentosAdjuntosCollection();
        Integer contador=0;
        for (TbSolicitudDocumentosAdjuntos tbSolicitudDocumentosAdjuntos : tbSolicitudDocumentosAdjuntosCollection) {
            Integer valor=Integer.parseInt(tbSolicitudDocumentosAdjuntos.getIdSolicitudTipoDocumentoT());
            if(valor==1 || valor==3 ||valor==4 ||valor==50){
                if(tbSolicitudDocumentosAdjuntos.isFlagRecibido()) contador++;    
            }
            else if(!tbSolicitudDocumentosAdjuntos.isFlagRecibido())throw new ExceptionComercial("SOLICITUD PRESENTA DOCUMENTOS PENDIENTES POR ENTREGAR");
        }
          if(contador==0)throw new ExceptionComercial("SOLICITUD NO PRESENTA DOCUMENTO QUE ACREDITE LA PROPIEDAD DEL PREDIO");
    }

    private void validartbContratoSuministroPendientePorAutorizar(TbContratoSuministroPendiente tbContratoSuministroPendiente) {
        if (tbContratoSuministroPendiente == null) {
            throw new ExceptionComercial("CONTRATO PENDIENTE NO ENCONTRADO");
        }

    }

    @Override
    public SolicitudAtencion buscarSolicitudPorConfirmar(long numSolicitud) {
        SolicitudAtencion sa = null;
        Session s = null;
        try {
            s = Sesion.getSesionComercial();
            TbSolicitudServicio tbSolicitudServicio = administrarSolicitudesDAOLocal.buscarSolicitudServicio(s, numSolicitud);
            validarSolicitudPorConfirmar(tbSolicitudServicio);

            Collection<TbSolicitudServiciosSolicitados> tbSolicitudServiciosSolicitadosCollection = tbSolicitudServicio.getTbSolicitudServiciosSolicitadosCollection();

            String servicios = "";
            for (TbSolicitudServiciosSolicitados tbSolicitudServiciosSolicitados : tbSolicitudServiciosSolicitadosCollection) {
                servicios = servicios + ", " + tbSolicitudServiciosSolicitados.getTbServicio().getDescripcion();
            }
            servicios = servicios.replaceFirst(", ", "");
            sa = new SolicitudAtencion();
            sa.setServSolicitado(servicios);
            sa.setNumSolicitud(tbSolicitudServicio.getNumSolicitud());
            sa.setEstadoSolicitud(Parametro.getEstadoAtencionSolicitud(tbSolicitudServicio.getIdEstadoAtencionT()).toTO_ObjetoTipo());
        } finally {
            Sesion.cerrarSession(s);
        }
        return sa;
    }

    @Override
    public void parametrizarContratoConvenio(long numContrato, boolean autorizaInicial, boolean autorizaCuotas) {
        Session s = null;
        try {
            s = Sesion.getSesionComercial();
            TbContratoSuministroPendiente tbContratoSuministroPendiente = consultaMACDAOLocal.buscarContratoPendiente(s, (int) numContrato);
            validartbContratoSuministroPendientePorAutorizar(tbContratoSuministroPendiente);
            Transaction tx = null;
            try {
                tbContratoSuministroPendiente.setFlagModificaCuotas(autorizaCuotas);
                tbContratoSuministroPendiente.setFlagModificaInicial(autorizaInicial);
                tx = s.beginTransaction();
                tx.begin();
                s.merge(tbContratoSuministroPendiente);
                tx.commit();
            } catch (RuntimeException he) {
                if (tx != null) {
                    tx.rollback();
                }
                throw he;
            }
        } finally {
            Sesion.cerrarSession(s);
        }

    }

    @Override
    public void parametrizarConvenioPorDeuda(SuministroParametroConvenioPorDeuda spcpd) {
        Session s = null;
        try {
            s = Sesion.getSesionComercial();
            TbSuministro tbSuministro = administrarSuministroDAOLocal.buscarSuministro(s, spcpd.getNumInscripcion());
            if (tbSuministro == null) throw new ExceptionComercial("SUMINISTRO NO EXISTE");            
            Transaction tx = null;
            try {
                TbConvenioDeudaParametrosAutorizados tcdpa = new TbConvenioDeudaParametrosAutorizados();
                tcdpa.setNumInscripcion(spcpd.getNumInscripcion());
                tcdpa.setFechaRegistro(Calendar.getInstance().getTime());
                tcdpa.setDniUsuarioAutoriza(servicioUsuario.getDniUsuario());
                tcdpa.setFlagAutorizaCuotaInicial(spcpd.getFlagAutorizaCuotaInicial());
                tcdpa.setFlagAutorizaNumeroCuotas(spcpd.getFlagAutorizaNumeroCuotas());
                tcdpa.setFlagPermiteUnRecibo(spcpd.getFlagPermiteUnRecibo());
                tcdpa.setFlagConvenioGenerado(Boolean.FALSE);//Inicia el FALSE hasta que se generé el contrato
                tx = s.beginTransaction();
                tx.begin();
                s.persist(tcdpa);
                tx.commit();
            } catch (RuntimeException he) {
                if (tx != null) {
                    tx.rollback();
                }
                throw he;
            }
        } finally {
            Sesion.cerrarSession(s);
        }
    }

    @Override
    public void autorizarVentaAguaAlCredito(ObjetoAutorizaVentaAguaCredito oavac) {
        Session s = null;
        try {
            s = Sesion.getSesionComercial();

            if (!oavac.isAutorizado()) {
                oavac.setVolumenMaximo(null);
                oavac.setVolumenMinimo(null);
            } else {
                if (oavac.getVolumenMinimo() > oavac.getVolumenMaximo()) {
                    throw new ExceptionComercial("VOLUMEN MINIMO DEBE SER MENOR AL VOLUMEN MAXIMO");
                }
            }

            TbSuministro tbSuministro = administrarSuministroDAOLocal.buscarSuministro(s, oavac.getNumInscripcion());
            if (tbSuministro == null) throw new ExceptionComercial("SUMINISTRO NO EXISTE");            
            servicioUsuario.verificarUsuarioProvDist(tbSuministro.getIdProvincia(), tbSuministro.getIdDistrito());
            if (!tbSuministro.getHabilitado()) throw new ExceptionAdministrarSuministro("SUMINISTRO NO SE ENCUENTRA ACTIVO");            
            Transaction tx = null;
            try {
                tbSuministro.setFlagVentaAguaCredito(oavac.isAutorizado());//TRUE autoriza al suministro en la venta al credito de agua
                tbSuministro.setVolumenMinimoVentaAguaCredito(oavac.getVolumenMinimo());
                tbSuministro.setVolumenMaximoVentaAguaCredito(oavac.getVolumenMaximo());
                tbSuministro.setObservacionesVentaAguaCredito(oavac.getObservaciones());
                tx = s.beginTransaction();
                tx.begin();
                s.save(tbSuministro);
                tx.commit();
            } catch (RuntimeException he) {
                if (tx != null) {
                    tx.rollback();
                }
                throw he;
            }
        } finally {
            Sesion.cerrarSession(s);
        }
    }

    @Override
    public ContratoParametroConvenio buscarContratoParametrizarConvenio(long numContrato) {
        ContratoParametroConvenio cpv = null;
        Session s = null;
        try {
            s = Sesion.getSesionComercial();
            TbContratoSuministroPendiente tbContratoSuministroPendiente = consultaMACDAOLocal.buscarContratoPendiente(s, (int) numContrato);
            validartbContratoSuministroPendientePorAutorizar(tbContratoSuministroPendiente);
            Long numSolicitud = tbContratoSuministroPendiente.getNumSolicitud();
            TbSolicitudServicio tbSolicitudServicio = administrarSolicitudesDAOLocal.buscarSolicitudServicio(s, numSolicitud);
            Collection<TbSolicitudDatosComplementarios> tbSolicitudDatosComplementariosCollection = tbSolicitudServicio.getTbSolicitudDatosComplementariosCollection();
            String nombres = "";
            for (TbSolicitudDatosComplementarios tbdc : tbSolicitudDatosComplementariosCollection) {
                if (Parametro.IdTipoComplementoSolicitudT_SOLICITANTE.compare(tbdc.getTbSolicitudDatosComplementariosPK().getIdTipoComplementoSolicitudT())) {
                    nombres = Funciones.getNombreCompleto(tbdc.getNombre(), tbdc.getApellidoPaterno(), tbdc.getApellidoMaterno());
                }
            }

            cpv = new ContratoParametroConvenio();
            cpv.setNombreCliente(nombres);
            cpv.setNumeroContrato(tbContratoSuministroPendiente.getIdCorrNumContratoPendiente());
            cpv.setAutorizaCuotas(tbContratoSuministroPendiente.isFlagModificaCuotas());
            cpv.setAutorizaInicial(tbContratoSuministroPendiente.isFlagModificaInicial());
        } finally {
            Sesion.cerrarSession(s);
        }
        return cpv;
    }

    @Override
    public SuministroParametroConvenioPorDeuda buscarSuministroParametrizarConvenioPorDeuda(Long numInscripcion) {
        SuministroParametroConvenioPorDeuda spcpd = null;
        Session s = null;
        try {
            s = Sesion.getSesionComercial();
            TbSuministro tbSuministro = administrarSuministroDAOLocal.buscarSuministro(s, numInscripcion);
            if (tbSuministro == null) {
                throw new ExceptionAdministrarSuministro("SUMINISTRO NO EXISTE");
            }
            //obtener los parametros del suministro
            TbConvenioDeudaParametrosAutorizados tcdpa = consultaMACDAOLocal.
                    buscarConvenioDeudaParametrosAutorizadosXSuministro(s, numInscripcion);
            spcpd = new SuministroParametroConvenioPorDeuda();
            spcpd.setNumInscripcion(tbSuministro.getNumInscripcion());
            spcpd.setTitular(tbSuministro.getNombreTitularSuministro());
            spcpd.setTipoSuministro(Parametro.getTipoSuministro(tbSuministro.getIdTipoSuministroT()).getDescripcion());
            if (tcdpa != null) {
                spcpd.setFlagAutorizaCuotaInicial(tcdpa.getFlagAutorizaCuotaInicial());
                spcpd.setFlagAutorizaNumeroCuotas(tcdpa.getFlagAutorizaNumeroCuotas());
                spcpd.setFlagPermiteUnRecibo(tcdpa.isFlagPermiteUnRecibo());
            } else {
                spcpd.setFlagAutorizaCuotaInicial(Boolean.FALSE);
                spcpd.setFlagAutorizaNumeroCuotas(Boolean.FALSE);
                spcpd.setFlagPermiteUnRecibo(Boolean.FALSE);
            }

        } finally {
            Sesion.cerrarSession(s);
        }
        return spcpd;
    }

    @Override
    public TO_SuministroHeader buscarSuministroAutorizarVentaAguaCredito(Long numInscripcion) {
        TO_SuministroHeader toSuministro = null;
        Session s = null;
        try {
            s = Sesion.getSesionComercial();
            TbSuministro tbSuministro = administrarSuministroDAOLocal.buscarSuministro(s, numInscripcion);
            if (tbSuministro == null) {
                throw new ExceptionAdministrarSuministro("SUMINISTRO NO EXISTE");
            }
            servicioUsuario.verificarUsuarioProvDist(tbSuministro.getIdProvincia(), tbSuministro.getIdDistrito());
            if (!tbSuministro.getHabilitado()) {
                throw new ExceptionAdministrarSuministro("SUMINISTRO NO SE ENCUENTRA ACTIVO");
            }
            toSuministro = new TO_SuministroHeader();
            toSuministro.setNumInscripcion(tbSuministro.getNumInscripcion());
            toSuministro.setNombreCliente(tbSuministro.getNombreTitularSuministro());
            toSuministro.setDescTipoSuministro(Parametro.getTipoSuministro(tbSuministro.getIdTipoSuministroT()).getDescripcion());
            toSuministro.setIdTipoSuministro(tbSuministro.getIdTipoSuministroT());
            toSuministro.setDireccionPredio(tbSuministro.getDireccionPredio());
            toSuministro.setIdTipoServicio(tbSuministro.getIdTipoServicioT());
            toSuministro.setDescTipoServicio(Parametro.getTipoServicio(tbSuministro.getIdTipoServicioT()).getDescripcion());
            toSuministro.setFlagVentaAguaCredito(tbSuministro.getFlagVentaAguaCredito());
            toSuministro.setVolumenMaximoVAC(tbSuministro.getVolumenMaximoVentaAguaCredito());
            toSuministro.setVolumenMinimoVAC(tbSuministro.getVolumenMinimoVentaAguaCredito());
            toSuministro.setObservacionesVentaAguaCredito(tbSuministro.getObservacionesVentaAguaCredito());
        } finally {
            Sesion.cerrarSession(s);
        }
        return toSuministro;
    }

    @Override
    public TO_CartaRoturaPavimento buscarCartaRoturaPavimento(Long corrCartaMunicipalidadRoturaPavimento, int cartaAnio, Long idCorrZonal) throws Exception {
        TO_CartaRoturaPavimento toCartaRoturaPavimento = null;
        Session s = null;
        try {
            s = Sesion.getSesionComercial();
            toCartaRoturaPavimento = consultaMACDAOLocal.buscarCartaRoturaPavimento(s, corrCartaMunicipalidadRoturaPavimento, cartaAnio, idCorrZonal);
            if (toCartaRoturaPavimento == null) {
                throw new ExceptionComercial("NO EXISTE CARTA A LA MUNICIPALIDAD DE ROTURA DE PAVIMENTO N° " + String.format("%04d", corrCartaMunicipalidadRoturaPavimento) + "-" + cartaAnio);
            }
            if (!toCartaRoturaPavimento.getFlagTieneServicioRoturaPavimento()) {
                throw new ExceptionComercial("EL OFICIO DE RESPUESTA GENERADO POR LA SOLICITUD N° " + toCartaRoturaPavimento.getNumSolicitud() + " NO REQUIERE ROTURA DE PAVIMENTO");
            }
        } finally {
            Sesion.cerrarSession(s);
        }
        return toCartaRoturaPavimento;
    }

    @Override
    public void registrarRespuestaRoturaPavimento(Long corrCartaMunicipalidadRoturaPavimento, Long oficioNumero, Integer oficioAnio, Boolean flagAutorizaRoturaPavimento, String documentoMunicipalidadRoturaPavimento, Date fechaDocumentoMunicipalidad, String observacion) throws Exception {
        Session s = null;
        try {
            s = Sesion.getSesionComercial();
            TbOficioRpta tbOficioRpta = consultaMACDAOLocal.buscarOficioRpta(s, oficioNumero, oficioAnio);
            if (tbOficioRpta == null) {
                throw new ExceptionComercial("EL OFICIO DE RESPUESTA N° " + String.format("%04d", tbOficioRpta.getOficioNumLocal()) + "-" + tbOficioRpta.getTbOficioRptaPK().getOficioAnio() + " NO EXISTE");
            }
            if (Boolean.TRUE == tbOficioRpta.getFlagAnulado()) {
                throw new ExceptionComercial("EL OFICIO DE RESPUESTA N° " + String.format("%04d", tbOficioRpta.getOficioNumLocal()) + "-" + tbOficioRpta.getTbOficioRptaPK().getOficioAnio() + " SE ENCUENTRA ANULADO");
            }
            if (tbOficioRpta.getCorrCartaMunicipalidadRoturaPavimento().equals(corrCartaMunicipalidadRoturaPavimento)) {
                Transaction tx = null;
                try {
                    tbOficioRpta.setFlagAutorizaRoturaPavimento(flagAutorizaRoturaPavimento);
                    tbOficioRpta.setDocumentoMunicipalidadRoturaPavimento(documentoMunicipalidadRoturaPavimento);
                    tbOficioRpta.setFechaDocumentoMunicipalidad(fechaDocumentoMunicipalidad);
                    tbOficioRpta.setFechaRegistroRespuestaRoturaPavimento(new Fecha().getDate());
                    tx = s.beginTransaction();
                    tx.begin();
                    s.merge(tbOficioRpta);
                    
                    
                    CriteriaBuilder cb = s.getCriteriaBuilder();
                    CriteriaQuery<TbZonalCartas> cq = cb.createQuery(TbZonalCartas.class);
                    Root<TbZonalCartas> root = cq.from(TbZonalCartas.class);
                    cq.select(root)
                      .where(cb.equal(root.get("oficioNumero"), tbOficioRpta.getTbOficioRptaPK().getOficioNumero()));

                    TbZonalCartas tbZonalCartas = s.createQuery(cq).uniqueResult();
                    
                    tbZonalCartas.setObservacion(observacion);
                    tbZonalCartas.setIdUsuarioRegistroRespuesta(servicioUsuario.getDniUsuario());
                    tbZonalCartas.setNombreUsuarioRegistroRespuesta(servicioUsuario.getUsuarioLogueado());
                    s.merge(tbZonalCartas);
                    TbSolicitudServicio tbSolicitudServicio = tbOficioRpta.getTbSolicitudServicio();
                    if (tbSolicitudServicio.getTbSuministro() != null) {
                        TbComportamientoComercial tbComportamientoComercial = new TbComportamientoComercial();
                        tbComportamientoComercial.setDescripcion("REGISTRO DE RESPUESTA DE CARTA N° "+String.format("%04d", tbOficioRpta.getCorrCartaMunicipalidadRoturaPavimento()) + "-" + tbOficioRpta.getTbOficioRptaPK().getOficioAnio()+" A MUNICIPALIDAD PARA ROTURA DE PAVIMENTO DE OFICIO N° "+String.format("%04d", tbOficioRpta.getOficioNumLocal()) + "-" + tbOficioRpta.getTbOficioRptaPK().getOficioAnio()+" POR USUARIO " + servicioUsuario.getDniUsuario() + " - " + servicioUsuario.getUsuarioLogueado());
                        tbComportamientoComercial.setTbSuministro(tbSolicitudServicio.getTbSuministro());
                        tbComportamientoComercial.setFechaProceso(new Fecha().getDate());
                        tbComportamientoComercial.setIdTipoAnexo(Parametro.IdAnexo_RESPUESTA_MUNICIPALIDAD_ROTURA_PAVIMENTO.getVal());
                        tbComportamientoComercial.setNumAnexo(tbOficioRpta.getDocumentoMunicipalidadRoturaPavimento());
                        tbComportamientoComercial.setIdUsuarioRegistro(servicioUsuario.getDniUsuario());
                        s.save(tbComportamientoComercial);
                    }
                    tx.commit();
                } catch (RuntimeException he) {
                    if (tx != null) {
                        tx.rollback();
                    }
                    throw he;
                }
            } else {
                throw new ExceptionComercial("NO EXISTE CARTA A LA MUNICIPALIDAD DE ROTURA DE PAVIMENTO N° " + corrCartaMunicipalidadRoturaPavimento);
            }
        } finally {
            Sesion.cerrarSession(s);
        }
    }

    @Override
    public List<TbServicio> buscarActividadesPorServicio(int numServicio) {
        List<TbServicio> lista = null;
        Session s = null;
        try {
            s = Sesion.getSesionComercial();
            lista = consultaMACDAOLocal.buscarActividadesPorServicio(s, numServicio);
        } finally {
            Sesion.cerrarSession(s);
        }
        return lista;
    }

    @Override
    public List<TbServicio> buscarServiciosFactibilidad() {
        List<TbServicio> lista = null;
        Session s = null;
        try {
            s = Sesion.getSesionComercial();
            lista = buscarServiciosFactibilidad(s);
        } finally {
            Sesion.cerrarSession(s);
        }
        return lista;
    }

    private List<TbServicio> buscarServiciosFactibilidad(Session s) {
        List<TbServicio> lista = null;
        List<TbServicio> listaServiciosHabilitados = null;
        lista = consultaMACDAOLocal.buscarServicios(s, /*Parametro.SERVICIO_FactibilidadServicios.getInt(),*/
                Parametro.SERVICIO_FactibilidadServicios1a3UnidadesUso.getInt(),
                Parametro.SERVICIO_FactibilidadServicios4a100UnidadesUso.getInt(),
                Parametro.SERVICIO_FactibilidadServicios101a500UnidadesUso.getInt(),
                Parametro.SERVICIO_FactibilidadServicios500amasUnidadesUso.getInt()
                
                /*, 
                //Parametro.SERVICIO_FactibilidadNuevasHabUrbRed.getInt(),
                //Parametro.SERVICIO_DerechoInscripcionConexionesMasivas.getInt(),
                Parametro.SERVICIO_ReaperturaConexionesNuevosClientes.getInt()*/);
        if(lista != null && !lista.isEmpty()) {
            listaServiciosHabilitados = new ArrayList<TbServicio>();
            for(TbServicio tbServicio : lista) {
                if(tbServicio.getFlagHabilitado()) {
                    listaServiciosHabilitados.add(tbServicio);
                }
            }
        }
        return listaServiciosHabilitados;
    }

    @Override
    public List<TbCuentaCorrienteDetalleAvanzado> buscarDetalleCuentaCorriente(Long correlativo) {
        String serie = null, codigo = null, verificacion = null;
        Integer tipo = null;
        Session s = null;
        List<TbCuentaCorrienteDetalleAvanzado> list = new ArrayList<TbCuentaCorrienteDetalleAvanzado>();
        try {
            s = Sesion.getSesionComercial();
            TbCuentaCorrienteDetalle rpta = (TbCuentaCorrienteDetalle) s.getNamedQuery("TbCuentaCorrienteDetalle.findByIdCorrTbCuentaCorrienteDetalle").setParameter("idCorrTbCuentaCorrienteDetalle", correlativo).uniqueResult();
            if (rpta.getTbReciboFacturacion() != null) {
                TbReciboFacturacion rf = rpta.getTbReciboFacturacion();
                serie = rf.getReccolSerie();
                codigo = rf.getReccolCodigo();
                verificacion = rf.getReccolVerificacion();
                tipo = Parametro.IdTipoDocumentoPago_RF.getInt();
            } else if (rpta.getTbReciboColateral() != null) {
                TbReciboColateral rc = rpta.getTbReciboColateral();
                serie = rc.getReccolSerie();
                codigo = rc.getReccolCodigo();
                verificacion = rc.getReccolVerificacion();
                tipo = Parametro.IdTipoDocumentoPago_RC.getInt();
            } else if (rpta.getTbNota() != null) {
                TbNota nt = rpta.getTbNota();
                serie = nt.getNotaSerie();
                codigo = nt.getNotaCodigo();
                verificacion = nt.getNotaVerificacion();
                tipo = Parametro.IdTipoDocumentoPago_NOTA.getInt();
            } else if (rpta.getTbNotaCobranza() != null) {
                TbNotaCobranza nc = rpta.getTbNotaCobranza();
                serie = nc.getNcobSerie();
                codigo = nc.getNcobCodigo();
                verificacion = nc.getNcobVerificacion();
                tipo = Parametro.IdTipoDocumentoPago_NOTA_COBRANZA.getInt();
            } else if (rpta.getTbComprobantePago() != null) {
                TbComprobantePago cp = rpta.getTbComprobantePago();
                serie = cp.getReccolSerie();
                codigo = cp.getReccolCodigo();
                verificacion = cp.getReccolVerificacion();
                tipo = Parametro.IdTipoDocumentoPago_COMPROBANTE_ELECTRONICO.getInt();
            }
            Query<TbCuentaCorrienteDetalleAvanzado> sql = 
            		s.createNativeQuery("select * from sp_mac_obtener_ct_cte_detalle_avanzado(?,?,?,?)", TbCuentaCorrienteDetalleAvanzado.class);
            sql.setParameter(1, serie);
            sql.setParameter(2, codigo);
            sql.setParameter(3, verificacion);
            sql.setParameter(4, tipo);
            list = sql.list();
        } finally {
            Sesion.cerrarSession(s);
        }
        return list;
    }
    
    @Override
    public List<CargosSuministro> buscarCargosPorSuministro(Long numInscripcion, String idEstCargoT, Long idConcepto, Boolean flagAnulados) throws Exception {
        Session s = null;
        List<CargosSuministro> list;
        try {
            s = Sesion.getSesionComercial();
            list = consultaMACDAOLocal.buscarCargosPorSuministro(s, numInscripcion, idEstCargoT, idConcepto, flagAnulados);
            if(list.isEmpty())throw new ExceptionComercial("NO SE ENCONTRARON CARGOS PARA EL SUMINISTRO "+numInscripcion+" CON LOS PAR&Aacute;METROS INDICADOS");
        }catch (Exception e) {
            throw e;
        } finally {
            Sesion.cerrarSession(s);
        }
        return list;
    }
    
    @Override
    public boolean solicitudServiciosTieneActividadColateral(Long numSolicitud) throws Exception{
        boolean tieneActividadColateral = Boolean.FALSE;
        Session s = null;
        try {
            s = Sesion.getSesionComercial();
            
            tieneActividadColateral = s.createNativeQuery("select * from f_solicitud_tiene_actividad_colateral(?)", Boolean.class)
                    .setParameter(1, numSolicitud)
                    .getSingleResult();
        } catch (Exception e) {
            throw e;
        } finally {
            Sesion.cerrarSession(s);
        }
        return tieneActividadColateral;
    }
    
    @Override
    public TbReclamoMedioProbatorio buscarTbReclamoMedioProbatorio(Long idMedioProbatorio) throws Exception {
        TbReclamoMedioProbatorio tbReclamoMedioProbatorio = null;
        Session s = null;
        try {
            s = Sesion.getSesionComercial();
            
            tbReclamoMedioProbatorio = s.createNativeQuery("SELECT * FROM tb_reclamo_medio_probatorio WHERE id_medio_probatorio = ?", TbReclamoMedioProbatorio.class)
                    .addEntity(TbReclamoMedioProbatorio.class)
                    .setParameter(1, idMedioProbatorio.intValue())
                    .getSingleResult();

        } catch (Exception e) {
            throw e;
        } finally {
            Sesion.cerrarSession(s);
        }
        return tbReclamoMedioProbatorio;
    }

    @Override
    public TbReclamoMedioProbatorio guardarTbReclamoMedioProbatorio(TbReclamoMedioProbatorio tbReclamoMedioProbatorio) throws Exception {
        Session s = null;
        try {
            s = Sesion.getSesionComercial();
            s.persist(tbReclamoMedioProbatorio);
            s.flush();
        } catch (Exception e) {
            throw e;
        } finally {
            Sesion.cerrarSession(s);
        }
        return tbReclamoMedioProbatorio;
    }

    @Override
    public TbReclamoMedioProbatorio actualizarTbReclamoMedioProbatorio(TbReclamoMedioProbatorio tbReclamoMedioProbatorio) throws Exception {
        Session s = null;
        try {
            s = Sesion.getSesionComercial();
            s.merge(tbReclamoMedioProbatorio);
            s.flush();
        } catch (Exception e) {
            throw e;
        } finally {
            Sesion.cerrarSession(s);
        }
        return tbReclamoMedioProbatorio;
    }
    
    @Override
    public TO_SolicitudFactibilidadOficioRpta buscarOficioBySolicitud(Long numSolicitud) throws Exception {
        Session s = null;
        TO_SolicitudFactibilidadOficioRpta datosOficio = null;
        try {
            s = Sesion.getSesionComercial();
            
            datosOficio = s.createNativeQuery("select * from sp_datos_solicitud_factibilidad_oficiorpta(?)", TO_SolicitudFactibilidadOficioRpta.class)
            		.setParameter(1, numSolicitud)
            		.getSingleResult();
            
            
            if (datosOficio == null) {
                throw new ExceptionComercial("NO SE ENCONTRÓ OFICIO DE RESPUESTA PARA SOLICITUD " + numSolicitud);
            }
        } catch (Exception e) {
            throw e;
        } finally {
            Sesion.cerrarSession(s);
        }
        return datosOficio;
    }
    
    @Override
    public TO_SolicitudFactibilidadOficioRpta buscarFactibilidadBySolicitud(Long numSolicitud) throws Exception {
        Session s = null;
        TO_SolicitudFactibilidadOficioRpta datosFactibilidad = null;
        try {
            s = Sesion.getSesionComercial();
            
            
            datosFactibilidad = s.createNativeQuery("select * from sp_datos_solicitud_factibilidad(?)", TO_SolicitudFactibilidadOficioRpta.class)
            		.setParameter(1, numSolicitud)
            		.getSingleResult();
            
            
            if (datosFactibilidad == null) {
                throw new ExceptionComercial("NO SE ENCONTRÓ FACTIBILIDAD PARA SOLICITUD " + numSolicitud);
            }
        } catch (Exception e) {
            throw e;
        } finally {
            Sesion.cerrarSession(s);
        }
        return datosFactibilidad;
    }
    
    @Override
    public void autorizarAnulacionOficioRpta(TbOficioRptaAnulacionAutorizada tbOficioRptaAnulacionAutorizada, Long numInscripcion) throws Exception {
        Session s = null;
        Transaction transaccion = null;
        try {
            s = Sesion.getSesionComercial();
            transaccion = s.beginTransaction();
            transaccion.begin();
            s.persist(tbOficioRptaAnulacionAutorizada);
            s.flush();
            if (numInscripcion != null) {
                TbComportamientoComercial comportamientoComercial = new TbComportamientoComercial();
                String factibilidadCambioNombre = null;
                String idTipoAnexo = null;
                CriteriaBuilder cb = s.getCriteriaBuilder();
                CriteriaQuery<TbOficioRpta> cq = cb.createQuery(TbOficioRpta.class);
                Root<TbOficioRpta> root = cq.from(TbOficioRpta.class);

                cq.select(root)
                  .where(cb.equal(root.get("tbOficioRptaPK"), tbOficioRptaAnulacionAutorizada.getTbOficioRpta().getTbOficioRptaPK()));

                TbOficioRpta tbOficioRpta = s.createQuery(cq).getSingleResultOrNull();
                
                
                if(tbOficioRpta.getIdTipoOficioRespuestaT().equals(Parametro.idTipoOficioRpta_OFICIO_SOLICITUD_FACTIBILIDAD.getVal())){
                    idTipoAnexo = Parametro.IdAnexo_AUTORIZACION_ANULACION_OFICIO_RESPUESTA_FACTIBILIDAD.getVal();
                    factibilidadCambioNombre = "FACTIBLIDAD N° " + tbOficioRpta.getTbFactibilidad().getNumFactibilidad() + " DE SOLICITUD N° " + tbOficioRpta.getTbSolicitudServicio().getNumSolicitud();
                }
                if(tbOficioRpta.getIdTipoOficioRespuestaT().equals(Parametro.idTipoOficioRpta_OFICIO_SOLICITUD_CAMBIO_TITULAR.getVal())){
                    idTipoAnexo = Parametro.IdAnexo_AUTORIZACION_ANULACION_OFICIO_RESPUESTA_CAMBIO_TITULAR.getVal();
                    factibilidadCambioNombre = "SOLICITUD DE CAMBIO DE TITULAR N° " + tbOficioRpta.getTbSolicitudServicio().getNumSolicitud();
                }                
                //comportamientoComercial.setDescripcion("AUTORIZACIÓN DE ANULACIÓN DE OFICIO DE RESPUESTA DE LA FACTIBLIDAD N° " + tbOficioRpta.getTbFactibilidad().getNumFactibilidad() + ", POR USUARIO " + servicioUsuario.getDniUsuario() + " - " + servicioUsuario.getUsuarioLogueado());
                comportamientoComercial.setDescripcion("AUTORIZACIÓN DE ANULACIÓN DE OFICIO DE RESPUESTA DE " + factibilidadCambioNombre + ", POR USUARIO " + servicioUsuario.getDniUsuario() + " - " + servicioUsuario.getUsuarioLogueado());                
                comportamientoComercial.setFechaProceso(Calendar.getInstance().getTime());
                comportamientoComercial.setIdTipoAnexo(idTipoAnexo);
                comportamientoComercial.setNumAnexo(String.format("%04d", tbOficioRptaAnulacionAutorizada.getOficioNumLocal()) + "-" + tbOficioRptaAnulacionAutorizada.getTbOficioRpta().getTbOficioRptaPK().getOficioAnio());
                comportamientoComercial.setTbSuministro(new TbSuministro(numInscripcion));
                comportamientoComercial.setIdUsuarioRegistro(servicioUsuario.getDniUsuario());
                s.persist(comportamientoComercial);
                s.flush();
            }
            transaccion.commit();
        } catch (Exception e) {
            if (transaccion != null) {
                transaccion.rollback();
            }
            throw e;
        } finally {
            Sesion.cerrarSession(s);
        }
    }

    @Override
    public void autorizarAnulacionFactibilidad(TbFactibilidadAnulacionAutorizada tbFactibilidadAnulacionAutorizada, Long numInscripcion) throws Exception {
        Session s = null;
        Transaction transaccion = null;
        try {
            s = Sesion.getSesionComercial();
            transaccion = s.beginTransaction();
            transaccion.begin();
            s.persist(tbFactibilidadAnulacionAutorizada);
            s.flush();
            if (numInscripcion != null) {
                TbComportamientoComercial comportamientoComercial = new TbComportamientoComercial();
                comportamientoComercial.setDescripcion("AUTORIZACIÓN DE ANULACIÓN DE FACTIBILIDAD DE LA SOLICITUD N° " + tbFactibilidadAnulacionAutorizada.getNumSolicitud() + ", POR USUARIO " + servicioUsuario.getDniUsuario() + " - " + servicioUsuario.getUsuarioLogueado());
                comportamientoComercial.setFechaProceso(Calendar.getInstance().getTime());
                comportamientoComercial.setIdTipoAnexo(Parametro.IdAnexo_AUTORIZACION_ANULACION_FACTIBILIDAD.getVal());
                comportamientoComercial.setNumAnexo("" + tbFactibilidadAnulacionAutorizada.getTbFactibilidad().getNumFactibilidad());
                comportamientoComercial.setTbSuministro(new TbSuministro(numInscripcion));
                comportamientoComercial.setIdUsuarioRegistro(servicioUsuario.getDniUsuario());
                s.persist(comportamientoComercial);
                s.flush();
            }
            transaccion.commit();
        } catch (Exception e) {
            if (transaccion != null) {
                transaccion.rollback();
            }
            throw e;
        } finally {
            Sesion.cerrarSession(s);
        }
    }
    
    @Override
    public TbFactibilidadAnulacionAutorizada buscarTbFactibilidadAnulacionAutorizadaBySolicitud(Long numSolicitud) throws Exception {
        Session s = null;
        TbFactibilidadAnulacionAutorizada tbFactibilidadAnulacionAutorizada = null;
        try {
            s = Sesion.getSesionComercial();
            
            
            CriteriaBuilder cb = s.getCriteriaBuilder();
            CriteriaQuery<TbFactibilidadAnulacionAutorizada> cq = cb.createQuery(TbFactibilidadAnulacionAutorizada.class);
            Root<TbFactibilidadAnulacionAutorizada> root = cq.from(TbFactibilidadAnulacionAutorizada.class);

            cq.select(root)
              .where(cb.equal(root.get("numSolicitud"), numSolicitud))
              .orderBy(cb.desc(root.get("idCorrFactibilidadAnulacionAutorizada")));

            tbFactibilidadAnulacionAutorizada =
                s.createQuery(cq)
                 .setMaxResults(1)
                 .uniqueResult();
            //            tbFactibilidadAnulacionAutorizada = (TbFactibilidadAnulacionAutorizada) s.createCriteria(TbFactibilidadAnulacionAutorizada.class).add(Restrictions.eq("numSolicitud", numSolicitud)).add(Restrictions.eq("flagAutorizacionUsada", false)).addOrder(Order.desc("idCorrFactibilidadAnulacionAutorizada")).setMaxResults(1).uniqueResult();
        } catch (Exception e) {
            throw e;
        } finally {
            Sesion.cerrarSession(s);
        }
        return tbFactibilidadAnulacionAutorizada;
    }

    @Override
    public TbOficioRptaAnulacionAutorizada buscarTbOficioRptaAnulacionAutorizadaBySolicitud(Long numSolicitud) throws Exception {
        Session s = null;
        TbOficioRptaAnulacionAutorizada tbOficioRptaAnulacionAutorizada = null;
        try {
            s = Sesion.getSesionComercial();
            
            CriteriaBuilder cb = s.getCriteriaBuilder();
            CriteriaQuery<TbOficioRptaAnulacionAutorizada> cq = cb.createQuery(TbOficioRptaAnulacionAutorizada.class);
            Root<TbOficioRptaAnulacionAutorizada> root = cq.from(TbOficioRptaAnulacionAutorizada.class);

            cq.select(root)
              .where(cb.equal(root.get("numSolicitud"), numSolicitud))
              .orderBy(cb.desc(root.get("idCorrOficioRptaAnulacionAutorizada")));

            tbOficioRptaAnulacionAutorizada =
                s.createQuery(cq)
                 .setMaxResults(1)
                 .uniqueResult();
            //            tbOficioRptaAnulacionAutorizada = (TbOficioRptaAnulacionAutorizada) s.createCriteria(TbOficioRptaAnulacionAutorizada.class).add(Restrictions.eq("numSolicitud", numSolicitud)).add(Restrictions.eq("flagAutorizacionUsada", false)).addOrder(Order.desc("idCorrOficioRptaAnulacionAutorizada")).setMaxResults(1).uniqueResult();
        } catch (Exception e) {
            throw e;
        } finally {
            Sesion.cerrarSession(s);
        }
        return tbOficioRptaAnulacionAutorizada;
    }

    @Override
    public void anularFactibilidad(TbFactibilidadAnulacionAutorizada tbFactibilidadAnulacionAutorizada, Long numInscripcion) throws Exception {
        Session s = null;
        Transaction transaccion = null;
        
        try {
            s = Sesion.getSesionComercial();
            transaccion = s.beginTransaction();
            transaccion.begin();
            s.merge(tbFactibilidadAnulacionAutorizada);
            s.flush();
            TbFactibilidad tbFactibilidad = tbFactibilidadAnulacionAutorizada.getTbFactibilidad();
            tbFactibilidad.setFlagAnulada(true);
            tbFactibilidad.setTbFactibilidadAnulacionAutorizada(tbFactibilidadAnulacionAutorizada);
            s.merge(tbFactibilidad);
            s.flush();
            
            CriteriaBuilder cb = s.getCriteriaBuilder();
            CriteriaQuery<TbPredio> cq = cb.createQuery(TbPredio.class);
            Root<TbPredio> root = cq.from(TbPredio.class);

            cq.select(root)
              .where(cb.equal(root.get("tbFactibilidad"), tbFactibilidad));

            TbPredio tbPredio = s.createQuery(cq).getSingleResultOrNull();
            
            if (tbPredio != null) {
                tbPredio.setTbFactibilidad(null);
                s.merge(tbPredio);
                s.flush();
            }

            if (numInscripcion != null) {
                TbComportamientoComercial comportamientoComercial = new TbComportamientoComercial();
                comportamientoComercial.setDescripcion("ANULACIÓN DE FACTIBILIDAD DE LA SOLICITUD N° " + tbFactibilidadAnulacionAutorizada.getNumSolicitud() + ", POR USUARIO " + servicioUsuario.getDniUsuario() + " - " + servicioUsuario.getUsuarioLogueado());
                comportamientoComercial.setFechaProceso(Calendar.getInstance().getTime());
                comportamientoComercial.setIdTipoAnexo(Parametro.IdAnexo_ANULACION_FACTIBILIDAD.getVal());
                comportamientoComercial.setNumAnexo("" + tbFactibilidadAnulacionAutorizada.getTbFactibilidad().getNumFactibilidad());
                comportamientoComercial.setTbSuministro(new TbSuministro(numInscripcion));
                comportamientoComercial.setIdUsuarioRegistro(servicioUsuario.getDniUsuario());
                s.persist(comportamientoComercial);
                s.flush();
            }
            transaccion.commit();
        } catch (Exception e) {
            if (transaccion != null) {
                transaccion.rollback();
            }
            throw e;
            
        } finally {
            Sesion.cerrarSession(s);
        }
    }

    @Override
    public void anularOficioRpta(TbOficioRptaAnulacionAutorizada tbOficioRptaAnulacionAutorizada, Long numInscripcion) throws Exception {
        Session s = null;
        Transaction transaccion = null;
        try {
            s = Sesion.getSesionComercial();
            transaccion = s.beginTransaction();
            transaccion.begin();
            s.merge(tbOficioRptaAnulacionAutorizada);
            s.flush();
            TbOficioRpta tbOficioRpta = tbOficioRptaAnulacionAutorizada.getTbOficioRpta();
            tbOficioRpta.setFlagAnulado(true);
            tbOficioRpta.setTbOficioRptaAnulacionAutorizada(tbOficioRptaAnulacionAutorizada);
            s.merge(tbOficioRpta);
            s.flush();
            if (tbOficioRpta.getIdCorrNumContratoPendiente() != null) {//factibilidades negativas no tienen comtratos pendientes
                String solicitudFactibilidadCambioTitular = "";
                if(tbOficioRpta.getIdTipoOficioRespuestaT().equals(Parametro.idTipoOficioRpta_OFICIO_SOLICITUD_FACTIBILIDAD.getVal())) solicitudFactibilidadCambioTitular = " DE SOLICITUD DE FACTIBILIDAD N° " + tbOficioRpta.getTbSolicitudServicio().getNumSolicitud();
                if(tbOficioRpta.getIdTipoOficioRespuestaT().equals(Parametro.idTipoOficioRpta_OFICIO_SOLICITUD_CAMBIO_TITULAR.getVal())) solicitudFactibilidadCambioTitular = " DE SOLICITUD DE CAMBIO DE TITULAR N° " + tbOficioRpta.getTbSolicitudServicio().getNumSolicitud();
                    
                TbContratoSuministroPendiente tbContratoSuministroPendiente = consultaMACDAOLocal.buscarContratoPendiente(s, tbOficioRpta.getIdCorrNumContratoPendiente());
                tbContratoSuministroPendiente.setObservacion("SE ANULÓ OFICIO DE RESPUESTA N° " + String.format("%04d", tbOficioRpta.getOficioNumLocal()) + "-" + tbOficioRpta.getTbOficioRptaPK().getOficioAnio() + solicitudFactibilidadCambioTitular + " EL " + new SimpleDateFormat("dd/MM/yyyy hh:mm a").format(Calendar.getInstance().getTime()));
                s.merge(tbContratoSuministroPendiente);
                s.flush();
            }
            if (numInscripcion != null) {
                String solicitudFactibilidadCambioTitular = "";
                String idTipoAnexo = null;
                if(tbOficioRpta.getIdTipoOficioRespuestaT().equals(Parametro.idTipoOficioRpta_OFICIO_SOLICITUD_FACTIBILIDAD.getVal())){
                    solicitudFactibilidadCambioTitular = "FACTIBILIDAD N° " + tbOficioRpta.getTbFactibilidad().getNumFactibilidad() + " DE SOLICITUD N° " + tbOficioRpta.getTbSolicitudServicio().getNumSolicitud();
                    idTipoAnexo = Parametro.IdAnexo_ANULACION_OFICIO_RESPUESTA_FACTIBILIDAD.getVal();
                }                    
                if(tbOficioRpta.getIdTipoOficioRespuestaT().equals(Parametro.idTipoOficioRpta_OFICIO_SOLICITUD_CAMBIO_TITULAR.getVal())){
                    solicitudFactibilidadCambioTitular = "SOLICITUD DE CAMBIO DE TITULAR N° " + tbOficioRpta.getTbSolicitudServicio().getNumSolicitud();
                    idTipoAnexo = Parametro.IdAnexo_ANULACION_OFICIO_RESPUESTA_CAMBIO_TITULAR.getVal();;
                }                    
               
                TbComportamientoComercial comportamientoComercial = new TbComportamientoComercial();
                comportamientoComercial.setDescripcion("ANULACIÓN DE OFICIO DE RESPUESTA DE LA " + solicitudFactibilidadCambioTitular + ", POR USUARIO " + servicioUsuario.getDniUsuario() + " - " + servicioUsuario.getUsuarioLogueado());
                comportamientoComercial.setFechaProceso(Calendar.getInstance().getTime());
                comportamientoComercial.setIdTipoAnexo(idTipoAnexo);
                comportamientoComercial.setNumAnexo(String.format("%04d", tbOficioRpta.getOficioNumLocal()) + "-" + tbOficioRpta.getTbOficioRptaPK().getOficioAnio());
                comportamientoComercial.setTbSuministro(new TbSuministro(numInscripcion));
                comportamientoComercial.setIdUsuarioRegistro(servicioUsuario.getDniUsuario());
                s.persist(comportamientoComercial);
                s.flush();
            }
            transaccion.commit();
        } catch (Exception e) {
            if (transaccion != null) {
                transaccion.rollback();
            }
            throw e;
        } finally {
            Sesion.cerrarSession(s);
        }
    }
    
    @Override
    public List<TO_Servicio> obtenerServiciosParaComprobantePago() throws Exception{
        List<TO_Servicio> lista = null;
        Session s = null;
        try {
            s = Sesion.getSesionComercial();
            lista = consultaMACDAOLocal.obtenerServiciosParaComprobantePago(s);
        } finally {
            Sesion.cerrarSession(s);
        }
        return lista;
    }
    
    @Override
    public DatosDocumentoNotificar buscarDatosDocumentoNotificar(Integer idTipoDocumentoNotificarT, Long numDocumento, boolean esParaImprimirDuplicado) throws Exception, ExceptionComercial{
        DatosDocumentoNotificar datosDocumentoNotificar = null;
        Session s = null;
        try {
            s = Sesion.getSesionComercial();
            Parametro parametro = Parametro.getTipoDocumentoNotificar(String.valueOf(idTipoDocumentoNotificarT));            
            switch (parametro) {
                case idTipoDocumentoNotificar_RESOLUCION_NEGOCIACION_RECLAMO:
                    datosDocumentoNotificar = buscarDatosDocumentoNotificar_RESOLUCION_NEGOCIACION_RECLAMO(s, parametro, numDocumento, esParaImprimirDuplicado);
                    break;
                case idTipoDocumentoNotificar_RESOLUCION_NEGOCIACION_RECONSIDERACION:
                    datosDocumentoNotificar = buscarDatosDocumentoNotificar_RESOLUCION_NEGOCIACION_RECONSIDERACION(s, parametro, numDocumento, esParaImprimirDuplicado);
                    break;
            }            
        } finally {
            Sesion.cerrarSession(s);
        }
        return datosDocumentoNotificar;
    }
    
    public DatosDocumentoNotificar buscarDatosDocumentoNotificar_RESOLUCION_NEGOCIACION_RECLAMO(Session s, Parametro tipoDocumentoNotificarT, Long numDocumentoNotificar, boolean esParaImprimirDuplicado){                        
        Object reclamoReconsideracion = verificarNegociacionParaRegistrarNotificacionResolucion(s, tipoDocumentoNotificarT, numDocumentoNotificar, esParaImprimirDuplicado);
        ObjetoNegociacion objetoNegociacion = negociacionBusiness.generarNegociacionParaAutorizarEdicion(reclamoReconsideracion, s);
        return new DatosDocumentoNotificar(objetoNegociacion);
    }
    
    public DatosDocumentoNotificar buscarDatosDocumentoNotificar_RESOLUCION_NEGOCIACION_RECONSIDERACION(Session s, Parametro tipoDocumentoNotificarT, Long numDocumentoNotificar, boolean esParaImprimirDuplicado){        
        Object reclamoReconsideracion = verificarNegociacionParaRegistrarNotificacionResolucion(s, tipoDocumentoNotificarT, numDocumentoNotificar, esParaImprimirDuplicado);
        ObjetoNegociacion objetoNegociacion = negociacionBusiness.generarNegociacionParaAutorizarEdicion(reclamoReconsideracion, s);
        return new DatosDocumentoNotificar(objetoNegociacion);
    }
    
    private Object verificarNegociacionParaRegistrarNotificacionResolucion(Session s, Parametro tipoDocumentoNotificarT, Long numDocumento, boolean esParaImprimirDuplicado) {
        Object reclamoReconsideracion = null;
        if(tipoDocumentoNotificarT.equals(Parametro.idTipoDocumentoNotificar_RESOLUCION_NEGOCIACION_RECLAMO)){ //Busqueda por reclamo
           TbReclamo tbReclamo = tbReclamoFacadeLocal.find(s, numDocumento); 
           if(tbReclamo == null) throw new ExceptionComercial("NO EXISTE RECLAMO N° " + numDocumento);                      
           servicioUsuario.verificarUsuarioProvDist(tbReclamo.getIdProvinciaSuministro(), tbReclamo.getIdDistritoSuministro());
           if(!esParaImprimirDuplicado){
                if (Boolean.TRUE.equals(tbReclamo.getFlagReclamoFinalizado())) throw new ExceptionComercial(tbReclamo.getObservacionFin());
           }
           TbNegociacion tbNegociacion = tbReclamo.getTbNegociacion();//(TbNegociacion) s.get(TbNegociacion.class, tbReclamo.getTbNegociacion().getIdCorrNegociacion());
           if(tbNegociacion == null) throw new ExceptionComercial("NO EXISTE NEGOCIACIÓN DE RECLAMO N° " + numDocumento);           
           TbReclamosResoluciones tbReclamosResoluciones =  tbNegociacion.getTbReclamosResoluciones();           
           if(tbReclamosResoluciones == null || Boolean.FALSE.equals(tbNegociacion.getFlagTieneResolucion())) throw new ExceptionComercial("NEGOCIACIÓN DE RECLAMO N° " + numDocumento + " NO TIENE RESOLUCIÓN.");
           reclamoReconsideracion = tbReclamo;
        }
        if(tipoDocumentoNotificarT.equals(Parametro.idTipoDocumentoNotificar_RESOLUCION_NEGOCIACION_RECONSIDERACION)){ //Busqueda por recosideracion
           TbRecursoReconsideracion tbRecursoReconsideracion = tbRecursoReconsideracionFacadeLocal.find(s, numDocumento);
           if(tbRecursoReconsideracion == null) throw new ExceptionComercial("NO EXISTE RECONSIDERACIÓN N° " + numDocumento);
           servicioUsuario.verificarUsuarioProvDist(tbRecursoReconsideracion.getIdProvincia(), tbRecursoReconsideracion.getIdDistrito());
           if(!esParaImprimirDuplicado){
               if (Boolean.TRUE.equals(tbRecursoReconsideracion.getTbReclamo().getFlagReclamoFinalizado())) throw new ExceptionComercial(tbRecursoReconsideracion.getTbReclamo().getObservacionFin());
           }
           TbNegociacion tbNegociacion =  tbRecursoReconsideracion.getTbNegociacion();
           if(tbNegociacion == null) throw new ExceptionComercial("NO EXISTE NEGOCIACIÓN DE RECONSIDERACIÓN N° " + numDocumento);           
           TbReclamosResoluciones tbReclamosResoluciones =  tbNegociacion.getTbReclamosResoluciones();
           if(tbReclamosResoluciones == null || Boolean.FALSE.equals(tbNegociacion.getFlagTieneResolucion())) throw new ExceptionComercial("NEGOCIACIÓN DE RECONSIDERACIÓN N° " + numDocumento + " NO TIENE RESOLUCIÓN.");
           reclamoReconsideracion = tbRecursoReconsideracion;
        }
        return reclamoReconsideracion;
    }
    @Override
    public List<TbPozo> obtenerPozosAguaNoLiquidadosPorDespachador(String dniDespachador, int idProvincia, int idDistrito, String fechaDespacho) throws Exception {
        List<TbPozo> listaPozos = null;
        Session s = null;
        try {
            s = Sesion.getSesionComercial();
            listaPozos = consultasDAOLocal.obtenerPozosAguaNoLiquidadosPorDespachador(s, dniDespachador, idProvincia, idDistrito, fechaDespacho);
        } finally {
            Sesion.cerrarSession(s);
        }
        return listaPozos;
    }
    @Override
    public TbDatosUsuarioWeb registrarUsuario(Long numInscripcion, String nombreCliente, String dni, Integer condicion, String descripcionCondicion, String telefono, String celular, String email) throws Exception {
        TbDatosUsuarioWeb usuario = new TbDatosUsuarioWeb();
        Session s = null;
        s = Sesion.getSesionComercial();
        try {
            
            CriteriaBuilder cb = s.getCriteriaBuilder();
            CriteriaQuery<TbDatosUsuarioWeb> cq = cb.createQuery(TbDatosUsuarioWeb.class);
            Root<TbDatosUsuarioWeb> root = cq.from(TbDatosUsuarioWeb.class);

            cq.select(root)
              .where(cb.equal(root.get("numInscripcion"), numInscripcion));

            TbDatosUsuarioWeb ac = s.createQuery(cq).getSingleResultOrNull(); 
            
            if (ac != null) {
                 usuario = null;
            } else {
                usuario.setNumInscripcion(numInscripcion);
                usuario.setNombres(nombreCliente);
                usuario.setDni(dni);
                usuario.setCondicion(condicion);
                usuario.setCondicionDescripcion(descripcionCondicion);
                usuario.setTelefono(telefono);
                usuario.setCelular(celular);
                usuario.setEmail(email);
                usuario.setFechaRegistro(new Date());
                s.persist(usuario);
                s.flush();
                
            }

        } catch (Exception e) {
            usuario = null;
        } finally {
            Sesion.cerrarSession(s);
        }
        return usuario;
    }
    @Override
    public void verificarSiEsTitularDelSuministro(Long numInscripcion, String titularSuministro) throws Exception{
        Session s = null;
        try {
            s = Sesion.getSesionComercial();
            TbSuministro tbSuministro = administrarSuministroDAOLocal.buscarSuministro(s, numInscripcion);            
            if (tbSuministro == null)throw new ExceptionComercial("SUMINISTRO NO ENCONTRADO");
            if (!tbSuministro.getHabilitado()) throw new ExceptionComercial("SUMINISTRO : " + tbSuministro.getNumInscripcion() + " SE ENCUENTRA ANULADO");
            String nombreTitularSuministro = tbSuministro.getNombreTitularSuministro();            
            System.out.println("numInscripcion: " + numInscripcion);
            System.out.println("titularSuministro: " + titularSuministro);
            System.out.println("nombreTitularSuministro: " + nombreTitularSuministro);
            if(titularSuministro.compareToIgnoreCase(nombreTitularSuministro) != 0) throw new ExceptionComercial(Constantes.MENSAJE_NO_COINCIDENCIA_NOMBRE_TITULAR_INGRESADO_CON_REGISTRADO_SISTEMA);
        } finally {
            Sesion.cerrarSession(s);
        }        
    }
    
    @Override
    public void verificarSiTieneSolicitudConvenioPendiente(Long numInscripcion) throws Exception{
        Session s = null;
        try {
            s = Sesion.getSesionComercial();            
            Long numSolicitud = administrarSolicitudesDAOLocal.buscarPrimeraSolicitudPendientePorSuministroYServicio(s, numInscripcion, Parametro.SERVICIO_SolicitudConvenio.getInt());
            if(numSolicitud!=null) throw new ExceptionComercial("SUMINISTRO TIENE LA SOLICITUD DE CONVENIO N° " + numSolicitud + " EN TRÁMITE. DEBE ESPERAR A QUE ESA SOLICITUD SEA ATENDIDA PARA REGISTRAR OTRA.");
        } finally {
            Sesion.cerrarSession(s);
        }        
    }
    
    @Override
    public void verificarSiTieneSolicitudReclamoPendiente(Long numInscripcion) throws Exception{
        Session s = null;
        try {
            s = Sesion.getSesionComercial();            
            Long numSolicitud = administrarSolicitudesDAOLocal.buscarPrimeraSolicitudPendientePorSuministroYServicio(s, numInscripcion, Parametro.SERVICIO_SolicitudReclamo.getInt());
            if(numSolicitud!=null) throw new ExceptionComercial("SUMINISTRO TIENE LA SOLICITUD DE RECLAMO N° " + numSolicitud + " EN TRÁMITE. DEBE ESPERAR A QUE ESA SOLICITUD SEA ATENDIDA PARA REGISTRAR OTRA.");
        } finally {
            Sesion.cerrarSession(s);
        }        
    }
    
    @Override
    public void verificarSiTieneSolicitudFactibilidadPendiente(Long numInscripcion) throws Exception{
        Session s = null;
        try {
            s = Sesion.getSesionComercial();            
            Long numSolicitud = administrarSolicitudesDAOLocal.buscarPrimeraSolicitudPendientePorSuministroYServicio(s, numInscripcion, Parametro.SERVICIO_SolicitudFactibilidad.getInt());
            if(numSolicitud!=null) throw new ExceptionComercial("SUMINISTRO TIENE LA SOLICITUD DE FACTIBILIDAD N° " + numSolicitud + " EN TRÁMITE. DEBE ESPERAR A QUE ESA SOLICITUD SEA ATENDIDA PARA REGISTRAR OTRA.");
        } finally {
            Sesion.cerrarSession(s);
        }        
    }
    
    @Override
    public void verificarSiTieneSolicitudImpugnacionPendiente(Long numReclamo) throws Exception{
        Session s = null;
        try {
            s = Sesion.getSesionComercial();            
            Long numSolicitud = administrarSolicitudesDAOLocal.buscarPrimeraSolicitudPendientePorReclamoYServicio(s, numReclamo, Parametro.SERVICIO_SolicitudImpugnacion.getInt());
            if(numSolicitud!=null) throw new ExceptionComercial("RECLAMO TIENE LA SOLICITUD DE IMPUGNACION N° " + numSolicitud + " EN TRÁMITE. DEBE ESPERAR A QUE ESA SOLICITUD SEA ATENDIDA PARA REGISTRAR OTRA.");
        } finally {
            Sesion.cerrarSession(s);
        }        
    }
    
    @Override
    public List<SolicitudServicio> buscarSolicitudesReclamos(Integer idProvincia, Integer idDistrito) throws Exception{
        Session s = null;
        List<SolicitudServicio> listSolicitudesReclamos = new ArrayList<SolicitudServicio>();
        try {
            s = Sesion.getSesionComercial();
            //Date hora1 = Fecha.cambiarFormatoInmediatoReturnDate(Calendar.getInstance().getTime(), Fecha.DATE_FORMAT_NOW_MSEC); //Date hora1 = Calendar.getInstance().getTime(); System.out.println("TIEMPO_1: " + hora1);
            List<TbSolicitudServicioReclamo> listTbSolicitudServicioReclamo = administrarSolicitudesDAOLocal.buscarSolicitudesReclamos(s, idProvincia, idDistrito);
//            Date hora2 = Calendar.getInstance().getTime(); System.out.println("TIEMPO_2: " + hora2); long diferencia1 = Fecha.getDiff(hora2, hora1, Fecha.CHAR_SECOND); System.out.println("DIFERECIA_TIEMPO_1==========>: " + diferencia1);
            listSolicitudesReclamos = convertirListaTbSolicitudServicioReclamoASolicitud(s, listTbSolicitudServicioReclamo);            
//            Date hora3 = Calendar.getInstance().getTime(); System.out.println("TIEMPO_3: " + hora3); long diferencia2 = Fecha.getDiff(hora3, hora2, Fecha.CHAR_SECOND); System.out.println("DIFERECIA_TIEMPO_2==========>: " + diferencia2);              
        } finally {
            Sesion.cerrarSession(s);
        }
        return listSolicitudesReclamos;
    }
    
    @Override
    public List<mac_TableBeanBinding_Solicitudes_Reclamos> buscarSolicitudesReclamos(Integer idProvincia, Integer idDistrito, String idEstadoAtencion) throws Exception{
        Session s = null;
        List<mac_TableBeanBinding_Solicitudes_Reclamos> listaSolicitudReclamo = new ArrayList<mac_TableBeanBinding_Solicitudes_Reclamos>();
        try {
            s = Sesion.getSesionComercial();
            // Date hora1 = Calendar.getInstance().getTime(); System.out.println("TIEMPO_1: " + hora1);
            listaSolicitudReclamo = administrarSolicitudesDAOLocal.buscarSolicitudesReclamos(s, idProvincia, idDistrito, idEstadoAtencion);
            // Date hora2 = Calendar.getInstance().getTime(); System.out.println("TIEMPO_2: " + hora2); long diferencia2 = Fecha.getDiff(hora2, hora1, Fecha.CHAR_SECOND); System.out.println("DIFERECIA_TIEMPO_1==========>: " + diferencia2);
        } finally {
            Sesion.cerrarSession(s);
        }
        return listaSolicitudReclamo;
    }
    //AHORA SE TRAEN LOS DATOS DESDE SP EN BD
    private List<SolicitudServicio> convertirListaTbSolicitudServicioReclamoASolicitud(Session s, List<TbSolicitudServicioReclamo> listTbSolicitudServicioReclamo) {
        List<SolicitudServicio> listSolicitudes = new ArrayList<SolicitudServicio>();                
        for (TbSolicitudServicioReclamo tbSolicitudServicioReclamo : listTbSolicitudServicioReclamo) {            
            SolicitudServicio solicitud = new SolicitudServicio();
            TbSolicitudServicio tbSolicitudServicio = tbSolicitudServicioReclamo.getTbSolicitudServicio();
            Parametro estadoAtencion = Parametro.getEstadoAtencionSolicitud(tbSolicitudServicio.getIdEstadoAtencionT());
            String nombreCompleto = Parametro.getTipoDocumento(tbSolicitudServicioReclamo.getIdTipoDocumentoSolicitanteT()).getDescripcion() + " - " + tbSolicitudServicioReclamo.getIdSolicitante() + " - "+  tbSolicitudServicioReclamo.getNombreCompletoSolicitante();
            String telefonoCelular = tbSolicitudServicioReclamo.getTelefonoCelularSolicitante();
            String email = tbSolicitudServicioReclamo.getEmailSolicitante();
            if(Parametro.IdTipoSolicitanteReclamo_REPRESENTANTE_LEGAL.getVal().equals(tbSolicitudServicioReclamo.getIdTipoSolicitanteReclamoT())){
                nombreCompleto = Parametro.getTipoDocumento(tbSolicitudServicioReclamo.getIdTipoDocumentoRepresentanteT()).getDescripcion() + " - " + tbSolicitudServicioReclamo.getIdRepresentante()+ " - "+  tbSolicitudServicioReclamo.getNombreCompletoRepresentante();
                telefonoCelular = tbSolicitudServicioReclamo.getTelefonoCelularRepresentante();
                email = tbSolicitudServicioReclamo.getEmailRepresentante();
            }
            //solicitud.setIdTipoDocumentoT(tbSolicitudServicioReclamo.getIdTipoDocumentoSolicitanteT());
            //solicitud.setCodigoCliente(tbSolicitudServicioReclamo.getIdSolicitante());
            solicitud.setNombreCompleto(nombreCompleto);
            solicitud.setNumSolicitud(tbSolicitudServicio.getNumSolicitud());
            solicitud.setIdProvincia(tbSolicitudServicioReclamo.getIdProvincia());                        
            solicitud.setIdDistrito(tbSolicitudServicioReclamo.getIdDistrito());            
            Date fecha = tbSolicitudServicioReclamo.getFechaRegistro();
            solicitud.setFecha(new Fecha(fecha).getFecha());
            solicitud.setNumInscripcion(tbSolicitudServicioReclamo.getTbSuministro().getNumInscripcion());
            solicitud.setEstadoSolicitud(estadoAtencion.getDescripcion());                        
            solicitud.setTelefonoCelular(telefonoCelular);
            solicitud.setEmail(email);            
            solicitud.setFlagHabilitado(solicitudHabilitadaParaConvertirseReclamo(s, tbSolicitudServicio.getIdEstadoAtencionT(), tbSolicitudServicioReclamo));                                                                       
            solicitud.setNumSolicitudReclamo(tbSolicitudServicioReclamo.getNumSolicitudServicioReclamo());                        
            solicitud.setIdCorrTipoReclamoProblema(tbSolicitudServicioReclamo.getIdCorrTipoReclamoProblema());                        
            listSolicitudes.add(solicitud);            
            /*listSolicitudes.add(solicitud);
            listSolicitudes.add(solicitud);
            listSolicitudes.add(solicitud);
            listSolicitudes.add(solicitud);
            listSolicitudes.add(solicitud);;*/
        }
        return listSolicitudes;
    }
    
    private boolean solicitudHabilitadaParaConvertirseReclamo(Session s, String idEstadoAtencionT, TbSolicitudServicioReclamo tbSolicitudServicioReclamo){
        
        if(!Parametro.IdEstadoAtencionSolicitudT_EN_ATENCION.getVal().equals(idEstadoAtencionT) && !Parametro.IdEstadoAtencionSolicitudT_RECEPCIONADO.getVal().equals(idEstadoAtencionT)) return false;
        Collection<TbSolicitudServicioReclamoRecibos> tbSolicitudServicioReclamoRecibosCollection = tbSolicitudServicioReclamo.getTbSolicitudServicioReclamoRecibosCollection();
        for (TbSolicitudServicioReclamoRecibos tbSolicitudServicioReclamoRecibos : tbSolicitudServicioReclamoRecibosCollection) {
            TbReciboFacturacion tbReciboFacturacion = consultaMACDAOLocal.buscarReciboFacturacion(s, tbSolicitudServicioReclamoRecibos.getIdCorrRecibo());
            if(!tbSolicitudServicioReclamoRecibos.getIdEstadoReciboT().equals(String.valueOf(tbReciboFacturacion.getIdEstadoReciboT())) && tbReciboFacturacion.getIdEstadoReciboT() != Parametro.IdEstadoPagoRF_CANCELADO.getShort()) return false;
        }        
        return true;
    }
    
    @Override
    public void enviarEmailSolicitanteSolicitudReclamo(String emailOrigen, String passwordEmailOrigen, String emailDestino, String asunto, String mensaje, Long numSolicitud, Boolean flagDenegarSolicitud) throws Exception{
        Session s = null;
        Transaction transaction = null;
        try{
            s = Sesion.getSesionComercial();
            transaction = s.beginTransaction();
            transaction.begin();
            
            Map<String, Object> parametrosPlantilla = new HashMap<String, Object>();
            parametrosPlantilla.put("mensaje", mensaje);
            if (!mensajero.sendEmailDesdeNuevoCorreo(emailOrigen, passwordEmailOrigen, emailDestino, asunto, plantillaServicio.procesarPlantilla(Constantes.PLANTILLA_MENSAJE, parametrosPlantilla), null, null, null, null)) throw new ExceptionComercial("OCURRIÓ UN PROBLEMA AL ENVIAR EMAIL");
            //if (!mensajero.sendEmailDesdeNuevoCorreo(Constantes.CORREO_SISGECO, "XD@;;xd(Y*)?", emailDestino, asunto, mensaje, null, null, null)) throw new ExceptionComercial("OCURRIÓ UN PROBLEMA AL ENVIAR EMAIL");
            
            Date fechaActual = Calendar.getInstance().getTime();
            TbSolicitudServicio tbSolicitudServicio = administrarSolicitudesDAOLocal.buscarSolicitudServicio(s, numSolicitud);
            TbSeguimientoSolicitudServicio tbSeguimientoSolicitudServicioUltimo = administrarSolicitudesDAOLocal.buscarUltimoSeguimientoSolicitudServicio(s, numSolicitud);
            TbSeguimientoSolicitudServicio tbSeguimientoSolicitud = new TbSeguimientoSolicitudServicio();
            tbSeguimientoSolicitud.setFechaSeguimiento(fechaActual);
            tbSeguimientoSolicitud.setFechaTareaRealizada(fechaActual);
            tbSeguimientoSolicitud.setIdAreaActualT(tbSeguimientoSolicitudServicioUltimo.getIdAreaSiguienteT());
            tbSeguimientoSolicitud.setTareaAreaActual("DESDE EMAIL " + emailOrigen + " SE ENVIO MENSAJE A " + emailDestino + " CON ASUNTO: " + asunto + ", Y MENSAJE: " + mensaje);
            tbSeguimientoSolicitud.setTareaAreaSiguiente("SEGUIR ATENCIÓN.");
            tbSeguimientoSolicitud.setIdAreaSiguienteT(tbSeguimientoSolicitudServicioUltimo.getIdAreaSiguienteT());
            tbSeguimientoSolicitud.setIdUsuario(servicioUsuario.getDniUsuario());
            tbSeguimientoSolicitud.setTbSolicitudServicio(tbSolicitudServicio);
            s.save(tbSeguimientoSolicitud);
            s.flush();
            tbSolicitudServicio.setNumSeguimientoUlt(tbSeguimientoSolicitud.getNumSeguimiento());
            tbSolicitudServicio.setFechaSeguimientoUlt(fechaActual);
            s.update(tbSeguimientoSolicitud);
            s.flush();
                        
        
            if(flagDenegarSolicitud){
                String tareaActual = "SE ENVIÓ EMAIL COMUNICANDO AL CLIENTE QUE SE LE DENEGÓ LA SOLICITUD DE RECLAMO N° " + tbSolicitudServicio.getNumSolicitud();
                if(!Parametro.IdAreaCas_Comercializacion.getVal().equals(tbSeguimientoSolicitudServicioUltimo.getIdAreaSiguienteT())){
                    TbSeguimientoSolicitudServicio tbSeguimientoSolicitudServicio = new TbSeguimientoSolicitudServicio();
                    tbSeguimientoSolicitudServicio.setTbSolicitudServicio(tbSolicitudServicio);
                    tbSeguimientoSolicitudServicio.setFechaTareaRealizada(fechaActual);
                    tbSeguimientoSolicitudServicio.setIdAreaActualT(tbSeguimientoSolicitudServicioUltimo.getIdAreaSiguienteT());
                    tbSeguimientoSolicitudServicio.setTareaAreaActual(tareaActual);
                    tbSeguimientoSolicitudServicio.setIdAreaSiguienteT(Parametro.IdArea_COMERCIALIZACION.getVal());
                    tbSeguimientoSolicitudServicio.setTareaAreaSiguiente("INFORMAR A CLIENTE. (DERIVACION AUTOMÁTICA)");
                    tbSeguimientoSolicitudServicio.setFechaSeguimiento(fechaActual);                        
                    tbSeguimientoSolicitudServicio.setIdUsuario(servicioUsuario.getDniUsuario());
                    s.save(tbSeguimientoSolicitudServicio);
                    s.flush();
                    tbSeguimientoSolicitudServicioUltimo = tbSeguimientoSolicitudServicio;
                }

                TbSeguimientoSolicitudServicio tbSeguimientoSolicitudServicio = new TbSeguimientoSolicitudServicio();
                tbSeguimientoSolicitudServicio.setTbSolicitudServicio(tbSolicitudServicio);
                tbSeguimientoSolicitudServicio.setFechaTareaRealizada(fechaActual);
                tbSeguimientoSolicitudServicio.setIdAreaActualT(tbSeguimientoSolicitudServicioUltimo.getIdAreaSiguienteT());
                tbSeguimientoSolicitudServicio.setTareaAreaActual("INFORMAR A CLIENTE. " + tareaActual);
                tbSeguimientoSolicitudServicio.setIdAreaSiguienteT(Parametro.IdArea_CLIENTE.getVal());
                tbSeguimientoSolicitudServicio.setTareaAreaSiguiente("ARCHIVAR SOLICITUD. (DERIVACIÓN AUTOMÁTICA)");
                tbSeguimientoSolicitudServicio.setFechaSeguimiento(fechaActual);                        
                tbSeguimientoSolicitudServicio.setIdUsuario(servicioUsuario.getDniUsuario());        
                s.save(tbSeguimientoSolicitudServicio);
                                
                //ACTUALIZA ESTADO DE SOLICITUD
                tbSolicitudServicio.setIdEstadoAtencionT(Parametro.IdEstadoAtencionSolicitudT_ATENDIDO.getVal());
                tbSolicitudServicio.setNumSeguimientoUlt(tbSeguimientoSolicitudServicio.getNumSeguimiento());
                tbSolicitudServicio.setFechaSeguimientoUlt(fechaActual);
                tbSolicitudServicio.getTbSolicitudServicioReclamo().setIdEstadoAtencionT(Parametro.IdEstadoAtencionSolicitudT_ATENDIDO.getVal());                
                s.update(tbSolicitudServicio);
                                
                
            }
            
            if (tbSolicitudServicio.getTbSuministro() != null) {
                String descripcion = "SE ENVÍO EMAIL A SOLICITANTE DE SOLICITUD DE RECLAMO N° " + tbSolicitudServicio.getNumSolicitud() + " DESDE " + emailOrigen + " A " + emailDestino + (flagDenegarSolicitud ? " COMUNICÁNDOLE QUE SE LE DENEGÓ LA SOLICITUD":""); 
                TbComportamientoComercial tbComportamientoComercial = new TbComportamientoComercial();
                tbComportamientoComercial.setDescripcion(descripcion);
                tbComportamientoComercial.setTbSuministro(tbSolicitudServicio.getTbSuministro());
                tbComportamientoComercial.setFechaProceso(new Fecha().getDate());
                tbComportamientoComercial.setIdTipoAnexo(flagDenegarSolicitud ? Parametro.IdAnexo_ENVIO_EMAIL_SOLICITANTE_SOLICITUD_RECLAMO_DENEGAR_SOLICITUD.getVal():Parametro.IdAnexo_ENVIO_EMAIL_SOLICITANTE_SOLICITUD_RECLAMO.getVal());
                tbComportamientoComercial.setNumAnexo(tbSolicitudServicio.getNumSolicitud().toString());
                tbComportamientoComercial.setIdUsuarioRegistro(servicioUsuario.getDniUsuario());
                s.save(tbComportamientoComercial);
                s.flush();
            }
                                            
            transaction.commit();
        } catch(Exception ex){
            if(transaction != null) transaction.rollback();
            throw ex;
        } finally {
            Sesion.cerrarSession(s);
        }
        
    }        
    
    @Override
    public ParametrosFormularioOficinaVirtual parametrosFormularioOficinaVirtual()throws Exception {
        Session s = null;
        ParametrosFormularioOficinaVirtual parametrosFormularioOficinaVirtual = new ParametrosFormularioOficinaVirtual();
        try {
            s = Sesion.getSesionComercial();
            String tamMaxMb = servicioParametros.getParametro("MAXIMO_TAMANO_ARCHIVO_SUBIR_MB");            
            parametrosFormularioOficinaVirtual.setMaximoTamanoArchivoSubirMB(Integer.parseInt(tamMaxMb));
            List<TbServicio> lista = consultaMACDAOLocal.buscarActividadesPorServicio(s, Parametro.SERVICIO_FactibilidadServicios.getInt()); //Revisar para WS 27/01/2022
            Double costoFactibilidadAgua = null;
            Double costoFactibilidadDesague = null;
            for (TbServicio tbServicio : lista) {                
                if(tbServicio.getNumServicio().equals(Parametro.SERVICIO_FactibilidadAgua.getInteger())) 
                    costoFactibilidadAgua = ImporteIGVMontoTotal.calcularMontos(new ImporteDetalle(1, tbServicio.getPrecio(), true), BigDecimal.valueOf(servicioParametros.getIgv())).getMontoTotalPago().doubleValue();
                if(tbServicio.getNumServicio().equals(Parametro.SERVICIO_FactibilidadDesague.getInteger())) 
                    costoFactibilidadDesague = ImporteIGVMontoTotal.calcularMontos(new ImporteDetalle(1, tbServicio.getPrecio(), true), BigDecimal.valueOf(servicioParametros.getIgv())).getMontoTotalPago().doubleValue();
            }
            parametrosFormularioOficinaVirtual.setCostoFactibilidadAgua(costoFactibilidadAgua);
            parametrosFormularioOficinaVirtual.setCostoFactibilidadDesague(costoFactibilidadDesague);
        } finally {
            Sesion.cerrarSession(s);
        }
        return parametrosFormularioOficinaVirtual;
    }
    
    @Override
    public List<mac_TableBeanBinding_Solicitud_Impugnacion> buscarSolicitudImpugnacion(Integer idProvincia, Integer idDistrito, String idEstadoAtencion) throws Exception{
        Session s = null;
        List<mac_TableBeanBinding_Solicitud_Impugnacion> listaSolicitudImpugnacion = new ArrayList<mac_TableBeanBinding_Solicitud_Impugnacion>();
        try {
            s = Sesion.getSesionComercial();
            // Date hora1 = Calendar.getInstance().getTime(); System.out.println("TIEMPO_1: " + hora1);
            listaSolicitudImpugnacion = administrarSolicitudesDAOLocal.buscarSolicitudImpugnacion(s, idProvincia, idDistrito, idEstadoAtencion);
            // Date hora2 = Calendar.getInstance().getTime(); System.out.println("TIEMPO_2: " + hora2); long diferencia2 = Fecha.getDiff(hora2, hora1, Fecha.CHAR_SECOND); System.out.println("DIFERECIA_TIEMPO_1==========>: " + diferencia2);
        } finally {
            Sesion.cerrarSession(s);
        }
        return listaSolicitudImpugnacion;
    }

    @Override
    public String anularFraccionamiento(Long numConvenio, String dniUsuarioAnulacion, String nombreUsuarioAnulacion, String motivoAnulacion)throws Exception{ 
         Session s = null;
         Object mensaje = null;
         try{
            s = Sesion.getSesionComercial();
             
             mensaje=s.createNativeQuery("select * from f_anular_fraccionamiento(?,?,?,?)", Object.class)
                     .setParameter(1, numConvenio)
                     .setParameter(2, dniUsuarioAnulacion)
                     .setParameter(3, nombreUsuarioAnulacion)
                     .setParameter(4, motivoAnulacion)
                     .getSingleResult();
             
             
            return mensaje.toString();
        } catch (Exception e) {
            throw e;
        } finally {
            Sesion.cerrarSession(s);
        }
    }
  
    @Override
    public String registrarPresionContinuidadGIZ(Long numInscripcion, Double presion, Double continuidad, String fecha, String hora,String usuario,String observacion,String ubicacionRegistro) throws Exception {
        Session s = null;
         Object mensaje = null;
         Date fechas=new Date(fecha);
         try{
            s = Sesion.getSesionComercial();
             
             mensaje=s.createNativeQuery("select * from gis.sp_insert_presion_continuidad_giz(?,?,?,?,?,?,?,?)", Object.class)
                     .setParameter(1, numInscripcion)
                     .setParameter(2, Float.parseFloat(presion.toString()))
                     .setParameter(3, Float.parseFloat(continuidad.toString()))
                     .setParameter(4,fecha)
                     .setParameter(5,hora)
                     .setParameter(6, observacion)
                     .setParameter(7, usuario)
                     .setParameter(8, ubicacionRegistro)
                     .getSingleResult();
             
             
            return mensaje.toString();
        } catch (Exception e) {
            throw e;
        } finally {
            Sesion.cerrarSession(s);
        }
    }
    
    @Override
    public String logeoUsuarioGis(String usuario, String contrasenia) throws Exception {
        Session s = null;
         Object mensaje = null;
         try{
            s = Sesion.getSesionComercial();
            
             mensaje=s.createNativeQuery("select * from gis.fn_autenticar_usuario_app(?,?,'1')", Object.class)
                     .setParameter(1, usuario)
                     .setParameter(2, contrasenia)
                     .getSingleResult();
             return mensaje.toString();
        } catch (Exception e) {
            throw e;
        } finally {
            Sesion.cerrarSession(s);
        }
    }
    
    @Override
    public List<mac_TableBeanBinding_Presion_Continuidad> listarPresionContinuidadPorUsuario(String usuario) throws Exception {
        List<mac_TableBeanBinding_Presion_Continuidad> lista = null;
        Session s = null;
        try {
            s = Sesion.getSesionComercial();
            
            lista =
            	    s.createNamedQuery("mac_TableBeanBinding_Presion_Continuidad.getPresionContinuidad", mac_TableBeanBinding_Presion_Continuidad.class)
            	     .setParameter(1, usuario)
            	     .list();
            
            
            System.out.println("lista --------- "+lista.isEmpty()+"-----"+lista.size());
        } catch (Exception he) {
            throw he;
        }finally {
            Sesion.cerrarSession(s);
        }
        return lista;
    }
    
    @Override
    public void verificarSiTieneSolicitudCambioTitularPendiente(Long numInscripcion) throws Exception {
        Session s = null;
        try {
            s = Sesion.getSesionComercial();            
            Long numSolicitud = administrarSolicitudesDAOLocal.buscarPrimeraSolicitudPendientePorSuministroYServicio(s, numInscripcion, Parametro.SERVICIO_SolicitudCambioTitular.getInt());
            if(numSolicitud!=null) throw new ExceptionComercial("SUMINISTRO TIENE LA SOLICITUD DE CAMBIO DE TITULAR N° " + numSolicitud + " EN TRÁMITE. DEBE ESPERAR A QUE ESA SOLICITUD SEA ATENDIDA PARA REGISTRAR OTRA.");
        } finally {
            Sesion.cerrarSession(s);
        }        
    }
    
    @Override
    public List<DatosBasicosSuministro> buscarSuministroBasico_Tipo_Documento(String tipoDocumento, String numeroDocumento) throws Exception {
        List<DatosBasicosSuministro> lista = null;
        Session s = null;
        try {
            s = Sesion.getSesionComercial();
            lista = consultaMACDAOLocal.buscarSuministroBasico_Tipo_Documento(s, tipoDocumento, numeroDocumento);
            if (lista == null) {
                throw new ExceptionComercial("EL DOCUMENTO INGRESADO NO ES TITULAR DE SUMINISTRO.");
            }
        } finally {
            Sesion.cerrarSession(s);
        }
        return lista;
    }
    
    @Override
    public void registrarNotificacionRespuestaSunass(Long numInscripcion, String idTipoAsuntoNotificacionRespuestaSunassT, Long numApelacion, String numDocumentoNotificacionRespuestaSunass, String idUsuarioRegistro, String nombreUsuarioRegistro, MultipartFile archivoDocumentoSunass) throws Exception {
        Session s = null;    
        Transaction transaccion = null;        
        try {
            s = Sesion.getSesionComercial();            
            transaccion = s.beginTransaction();
            transaccion.begin();
            consultaMACDAOLocal.registrarNotificacionRespuestaSunass(s, numInscripcion, idTipoAsuntoNotificacionRespuestaSunassT, numApelacion, numDocumentoNotificacionRespuestaSunass, idUsuarioRegistro, nombreUsuarioRegistro, archivoDocumentoSunass);
            transaccion.commit();
        } catch (Exception e) {
            if (transaccion != null) {
                transaccion.rollback();
            }
            verlog.warn("registrarNotificacionResolucionSunassPorOAJ-------->" + e.getMessage());
            throw e;
        } finally {
            Sesion.cerrarSession(s);
        }       
    }
}
