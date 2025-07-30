/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package controlador;

import catastro.delegate.DelegateCatastro;
import comercial.entity.TbMedicionCodigos;
import comercial.entity.TbOficioRpta;
import comercial.entity.TbSuministro;
import comercial.helper.Parametro;
import exceptions.ExceptionComercial;
import helper.Util_Request;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import mac.delegate.DelegateMAC;
import net.sf.json.JSONObject;
import net.sf.json.JSONSerializer;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.ModelMap;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.ResponseBody;
import pojo.entity.MontosSuministro;
import reportes.beans.FactibilidadServicios;
import reportes.beans.Reporte_SolicitudServicios;
import reportes.beans.SolicitudAccesoServicios;
import seguridad.servicios.ServicioUsuario;
import servicio.ServicioParametros;
import servicio.ServicioReportes;
import to.TO_Respuesta;
import to.TO_Ticket;
import to.TO_TicketCtaCte;

/**
 *
 * @author pablojesus
 */
@Controller
@RequestMapping("/reportes")
public class ControladorReportes {

    @Autowired
    private ServicioReportes servicioReportes;
    @Autowired
    private DelegateCatastro delegateCatastro;
    @Autowired
    private DelegateMAC delegateMac;
    @Autowired
    private ServicioUsuario servicioUsuario;
    private ServicioParametros servicioParametros;
    private static Logger verlog = LoggerFactory.getLogger(ControladorReportes.class);

    @RequestMapping(value = "solicitudAccesoServicios.htm", method = RequestMethod.GET)
    public String generarReporteMAC(ModelMap modelo, HttpServletRequest request, HttpServletResponse response) {
        String view = "";
        Long numSolicitud = Util_Request.getLong(request, "numSolicitud");
        int tipo = Util_Request.getInt(request, "tipo");
        boolean duplicado = esDuplicado(request);
        modelo.put("duplicado", duplicado);
        try {
            if (tipo == 1) {
                SolicitudAccesoServicios solicitudAccesoServicios = null;
                solicitudAccesoServicios = servicioReportes.buscarSolicitudAccesoServicio(numSolicitud);
                modelo.put("solicitud", solicitudAccesoServicios);
                if (Parametro.IdEstadoAtencionSolicitudT_ESPERA_DOCUMENTOS.compare(solicitudAccesoServicios.getId_estado_atencion_t())) {
                    modelo.put("plazoDocFalSol", servicioParametros.getPlazoDocFalSol());
                    view = "/reportes/solicitudAccesoServicios1_Notificacion";
                } else {
                    view = "/reportes/solicitudAccesoServicios1";
                }
            } else {
                Reporte_SolicitudServicios solicitudServicios = null;
                solicitudServicios = servicioReportes.buscarSolicitudServicio(numSolicitud);
                Boolean flagTieneServicioRoturaPavimento=Boolean.FALSE;
                Boolean flagSolicitudApartirOficioRpta = solicitudServicios.getOficio_numero()!=null && solicitudServicios.getOficio_anio()!=null;
                if(flagSolicitudApartirOficioRpta){
                    TbOficioRpta tbOficioRpta = delegateMac.buscarTbOficioRpta(solicitudServicios.getOficio_numero().longValue(),solicitudServicios.getOficio_anio());
                    if(tbOficioRpta.getTbFactibilidad()!=null){
                        flagTieneServicioRoturaPavimento=tbOficioRpta.getFlagTieneServicioRoturaPavimento();
                    }else{
                        flagSolicitudApartirOficioRpta = Boolean.FALSE;
                    }
                }                
                modelo.put("flagTieneServicioRoturaPavimento", flagTieneServicioRoturaPavimento);
                modelo.put("flagSolicitudApartirOficioRpta", flagSolicitudApartirOficioRpta);
                modelo.put("solicitud", solicitudServicios);
                view = "/reportes/solicitudAccesoServicios2";
            }
        } catch (RuntimeException r) {
            verlog.warn(r.toString(), r);
            return "#";
        } catch (Exception r) {
            verlog.warn(r.toString(), r);
            return "#";
        }
        return view;
    }

    @RequestMapping(value = "factibilidadServicios.htm", method = RequestMethod.GET)
    public String generarReporteFactibilidad(ModelMap modelo, HttpServletRequest request, HttpServletResponse response) {
        Long numFactibilidad = Util_Request.getLong(request, "numFactibilidad");
        FactibilidadServicios factibilidadServicios = null;
        int idProvincia = Integer.parseInt(servicioUsuario.getUsuarioLogueadoProvincia());
        int idDistrito = Integer.parseInt(servicioUsuario.getUsuarioLogueadoDistrito());
        boolean duplicado = esDuplicado(request);
        modelo.put("duplicado", duplicado);
        try {
            String provincia = servicioUsuario.getUsuarioLogueadoDescripcionProvincia();
            String distrito = servicioUsuario.getUsuarioLogueadoDescripcionDistrito();
            modelo.put("provincia", provincia);
            modelo.put("distrito", distrito);
            factibilidadServicios = servicioReportes.buscarFactibilidadServicios(numFactibilidad);
            verlog.debug(">factibilidadServicios:" + factibilidadServicios.toString());
            modelo.put("factibilidad", factibilidadServicios);
            int cantidadCiclos = delegateCatastro.numeroCiclosPorProvinciaDistrito(idProvincia, idDistrito);
            modelo.put("cantidadCiclos", cantidadCiclos);

        } catch (Exception r) {
            verlog.warn(r.toString(), r);
            return "#";
        }
        return "/reportes/factibilidadServicios";
    }

    @RequestMapping(value = "codigosLecturaMedicion.htm", method = RequestMethod.GET)
    public String buscarCodigosLecturaMedicion(ModelMap modelo, HttpServletRequest request, HttpServletResponse response) {
        List<TbMedicionCodigos> lista = null;
        try {
            lista = servicioReportes.buscarCodigosLecturaMedicion();
            ArrayList<TbMedicionCodigos> listaObservaciones = new ArrayList<TbMedicionCodigos>(1);
            ArrayList<TbMedicionCodigos> listaNormal = new ArrayList<TbMedicionCodigos>(1);
            ArrayList<TbMedicionCodigos> listaImpedimentos = new ArrayList<TbMedicionCodigos>(1);

            for (TbMedicionCodigos tbMedicionCodigos : lista) {
                if (tbMedicionCodigos.getNormal()) {
                    listaNormal.add(tbMedicionCodigos);
                } else if (tbMedicionCodigos.getObservacion()) {
                    listaObservaciones.add(tbMedicionCodigos);
                } else if (tbMedicionCodigos.getImpedimento()) {
                    listaImpedimentos.add(tbMedicionCodigos);
                }
            }
            modelo.put("listaObservaciones", listaObservaciones);
            modelo.put("listaNormal", listaNormal);
            modelo.put("listaImpedimentos", listaImpedimentos);
        } catch (RuntimeException r) {
            verlog.warn(r.toString(), r);
            return "#";
        }
        return "/reportes/codigosLecturaMedicion";
    }

    @RequestMapping(value = "ticket.htm", method = RequestMethod.GET)
    public String generarTicket(ModelMap modelo, HttpServletRequest request, HttpServletResponse response) {

        Long idCorrTicket = Util_Request.getLong(request, "idCorrTicket");
        Boolean duplicado = Util_Request.getBoolean(request, "duplicado");
        TO_Ticket toTicket;

        try {
            String provincia = servicioUsuario.getUsuarioLogueadoDescripcionProvincia();
            String distrito = servicioUsuario.getUsuarioLogueadoDescripcionDistrito();
            toTicket = servicioReportes.buscarRecaudacionDiariaTicket(idCorrTicket);
            modelo.put("provincia", provincia);
            modelo.put("distrito", distrito);            
            modelo.put("toTicket", toTicket);
            modelo.put("duplicado", duplicado);
        } catch (Exception r) {
            verlog.warn(r.toString(), r);
            return "#";
        }
        return "/reportes/ticket";
    }
    
    // METODO IGUAL QUE ticket.htm PERO DEVOLVIENDO JSON
    @RequestMapping(value = "ticket2.htm", method = RequestMethod.GET)
    public @ResponseBody String generarTicket2(ModelMap modelo, HttpServletRequest request, HttpServletResponse response) {

        Long idCorrTicket = Util_Request.getLong(request, "idCorrTicket");
        Boolean duplicado = Util_Request.getBoolean(request, "duplicado");
        TO_Respuesta rpta = new TO_Respuesta();
        try {
            System.out.println("ticket2.htm");            
            String provincia = servicioUsuario.getUsuarioLogueadoDescripcionProvincia();
            String distrito = servicioUsuario.getUsuarioLogueadoDescripcionDistrito();
            TO_Ticket toTicket = servicioReportes.buscarRecaudacionDiariaTicket(idCorrTicket);
            JSONObject json = new JSONObject();
            json.put("provincia", provincia);
            json.put("distrito", distrito);            
            json.put("toTicket", toTicket);
            json.put("duplicado", duplicado);
            rpta.setId(TO_Respuesta.EXITO);
            rpta.setData(JSONSerializer.toJSON(json).toString());
            rpta.setMensaje("TICKET OBTENIDO CORRECTAMENTE");
        } catch (ExceptionComercial e) {
            rpta.setId(TO_Respuesta.FRACASO);
            rpta.setMensaje(e.toString());
        } catch (Exception e) {
            rpta.setId(TO_Respuesta.ERROR_EXCEPCION);
            rpta.setMensaje(e.toString());
            verlog.warn("ticket2", e);
        }
        return JSONSerializer.toJSON(rpta).toString();
    }

    /**
     * Genera el ticket para el kiosko virtual
     *
     * @param modelo
     * @param request
     * @param response
     * @return
     */
    @RequestMapping(value = "ticketctacte.htm", method = RequestMethod.GET)
    public String generarTicketCuentaCorriente(ModelMap modelo, HttpServletRequest request, HttpServletResponse response) {

        Long numInscripcion = Util_Request.getLong(request, "ni");

        try {
//            TbSuministro suministro = delegateCatastro.buscarSuministro(numInscripcion, true);
            modelo.put("p_numero_inscripcion", numInscripcion);
            TO_TicketCtaCte ticket = servicioReportes.buscarCuentaCorrienteTicket(numInscripcion);
            modelo.put("p_nombre_cliente", ticket.getNombre_cliente());
            modelo.put("p_direccion_predio", ticket.getDireccion_predio());
            modelo.put("p_id_cliente", ticket.getId_cliente());
            modelo.put("p_codigo_catastral", ticket.getCodigo_catastral());
            MontosSuministro montos = delegateMac.obtenerMontosSuministro(numInscripcion);
            modelo.put("p_n_pensiones", montos.getRecibosFacturacion() != null ? montos.getRecibosFacturacion() : BigDecimal.ZERO);
            modelo.put("p_n_notas", montos.getRecibosNota() != null ? montos.getRecibosNota() : BigDecimal.ZERO);
            modelo.put("p_n_cuotas_facturadas", montos.getCuotasFacturadas() != null ? montos.getCuotasFacturadas() : BigDecimal.ZERO);
            modelo.put("p_n_notas_cobranza", montos.getNotasCobranza() != null ? montos.getNotasCobranza(): BigDecimal.ZERO);
            modelo.put("p_nn_judiciales", montos.getRecibosJudicial() != null ? montos.getRecibosJudicial() : BigDecimal.ZERO);
            modelo.put("p_nn_reclamo", montos.getRecibosReclamo() != null ? montos.getRecibosReclamo() : BigDecimal.ZERO);
            modelo.put("p_c_conexion", montos.getCuotasPendientesConvConexion() != null ? montos.getCuotasPendientesConvConexion() : BigDecimal.ZERO);
            modelo.put("p_c_deuda", montos.getCuotasPendientesConvDeuda() != null ? montos.getCuotasPendientesConvDeuda() : BigDecimal.ZERO);
            modelo.put("p_s_saneamiento", montos.getRecibosSaneamiento() != null ? montos.getRecibosSaneamiento() : BigDecimal.ZERO);
            modelo.put("p_cargos_facturar", montos.getCargosPorFacturar() != null ? montos.getCargosPorFacturar() : BigDecimal.ZERO);
        } catch (Exception r) {
            verlog.warn(r.toString(), r);
            return "#";
        }
        return "/reportes/ticket_cta_cte";
    }

    @RequestMapping(value = "resolucionzonal.htm", method = RequestMethod.GET)
    public String resolucionzonal(ModelMap modelo, HttpServletRequest request, HttpServletResponse response) {

        return "/reportes/resolucionzonal";
    }

    @RequestMapping(value = "reclamoAtencionCliente.htm", method = RequestMethod.GET)
    public String reclamoAtencionCliente(ModelMap modelo, HttpServletRequest request, HttpServletResponse response) {

        return "/reportes/reclamoAtencionCliente";
    }

    @RequestMapping(value = "resumenhistoricofacturacionreclamante.htm", method = RequestMethod.GET)
    public String resumenhistoricofacturacionreclamante(ModelMap modelo, HttpServletRequest request, HttpServletResponse response) {

        return "/reportes/resumenhistoricofacturacionreclamante";
    }

    @RequestMapping(value = "informefactibilidad.htm", method = RequestMethod.GET)
    public String informefactibilidad(ModelMap modelo, HttpServletRequest request, HttpServletResponse response) {

        return "/reportes/informefactibilidad_1";
    }

    @RequestMapping(value = "estadocuenta.htm", method = RequestMethod.GET)
    public String estadocuenta(ModelMap modelo, HttpServletRequest request, HttpServletResponse response) {

        return "/reportes/estadocuenta";
    }

    @RequestMapping(value = "negociacion.htm", method = RequestMethod.GET)
    public String negociacion(ModelMap modelo, HttpServletRequest request, HttpServletResponse response) {

        return "/reportes/negociacion";
    }

    @RequestMapping(value = "solicitudAtencionProblemaAG.htm", method = RequestMethod.GET)
    public String solicitudAtencionProblemaAG(ModelMap modelo, HttpServletRequest request, HttpServletResponse response) {
        verlog.debug("solicitudAtencionProblemaAG");
        return "/flujo/solicitudAtencionProblemaAG";
    }

    public boolean esDuplicado(HttpServletRequest request) {
        return (request.getParameter("duplicado") == null) ? false : Util_Request.getBoolean(request, "duplicado");
    }

    public void setServicioParametros(ServicioParametros servicioParametros) {
        this.servicioParametros = servicioParametros;
    }
}
