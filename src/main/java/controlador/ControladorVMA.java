/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package controlador;

import cas.delegate.DelegateCAS;
import cas.recurso.ObjetoRegistrarAccion;
import catastro.delegate.DelegateCatastro;
import comercial.entity.TbAccion;
import comercial.entity.TbAccionCliente;
import comercial.entity.TbConexionDesague;
import comercial.entity.TbDesagueIndustrialFacturado;
import comercial.entity.TbDesagueIndustrialInspeccion;
import comercial.entity.TbDesagueIndustrialInspeccionAnexo02;
import comercial.entity.TbPeriodo;
import comercial.entity.TbSuministro;
import comercial.entity.TbTipoClasificacionAccionArea;
import comercial.entity.TbUsuarioPotencialInspeccionado;
import comercial.entity.TbUsuarioPotencialUnd;
import controlmedidores.delegate.GestionDelegate;
import exceptions.ExceptionComercial;
import helper.Util_Request;
import helper.Utiles_Varios;
import java.text.ParseException;
import jakarta.servlet.http.HttpServletRequest;
import net.sf.json.JSONArray;
import net.sf.json.JSONObject;
import net.sf.json.JSONSerializer;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.ModelMap;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseBody;
import servicio.ServicioListas;
import helper.Fecha;
import to.TO_Respuesta;
import java.util.Date;
import java.util.List;
import java.util.Map;
import jakarta.servlet.http.HttpServletResponse;
import net.sf.jasperreports.engine.JRExporter;
import net.sf.jasperreports.engine.JRExporterParameter;
import net.sf.jasperreports.engine.JasperPrint;
import net.sf.jasperreports.engine.export.JRHtmlExporter;
import net.sf.jasperreports.engine.export.JRPdfExporter;
import net.sf.jasperreports.engine.export.JRXlsExporter;
import net.sf.jasperreports.engine.export.JRXlsExporterParameter;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import recaudacion.delegate.DelegateRecaudacion;
import seguridad.servicios.ServicioUsuario;
import to.TO_SuministroHeader;
import comercial.helper.Parametro;
import controlador.remoting.ControladorSOA;
import exceptions.ExceptionUsuario;
import helper.Utiles_Convert_Entidad_TO;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.HashMap;
import java.util.Set;
import jakarta.annotation.PostConstruct;
import medicion.delegate.DelegateMedicion;
import net.sf.jasperreports.engine.export.ooxml.JRDocxExporter;
import org.springframework.web.multipart.MultipartFile;
import pojo.TableBeanBinding_UndCorteReaperturaVMA;
import pojo.TableBeanBinding_UsuariosPotencialesVMA;
import pojo.TableBeanBinding_UsuariosPotencialesVMAInspeccionadosParaRegistroUnd;
import to.TO_Anexos_VMA;
import to.TO_Factor_ajuste;
import to.TO_HistoricoInspeccionesUnd;
import to.TO_TransferDesagueIndustrial;
import to.TO_UsuarioPotencialUnd;
import to.TO_UsuarioPotencialVMA;
import to.TO_UsuarioPotencialVerificacionVMA;
import to.TO_Usuario_Potencial_Asignacion_Plazos;
import to.To_UsuarioPotencialCorteReapertura;
import vma.delegate.DelegateVMA;

/**
 *
 * @author jacostap
 */
@Controller
@RequestMapping("/seguridadComercial")
public class ControladorVMA {

    @Autowired
    private ServicioUsuario servicioUsuario;
    @Autowired
    private ServicioListas servicioListas;
    @Autowired
    private GestionDelegate delegateCM;
    private DelegateRecaudacion delegateRecaudacion;
    private DelegateCatastro delegateCatastro;
    private DelegateVMA delegateVMA;
    private DelegateCAS delegateCAS;
    private DelegateMedicion delegateMedicion;
    private static final Logger verlog = LoggerFactory.getLogger(ControladorVMA.class);

    public ControladorVMA() {
    }

    public DelegateRecaudacion getDelegateRecaudacion() {
        return delegateRecaudacion;
    }

    public void setDelegateRecaudacion(DelegateRecaudacion delegateRecaudacion) {
        this.delegateRecaudacion = delegateRecaudacion;
    }

    public void setDelegateCatastro(DelegateCatastro delegateCatastro) {
        this.delegateCatastro = delegateCatastro;
    }

    public DelegateCatastro getDelegateCatastro() {
        return delegateCatastro;
    }

    public DelegateVMA getDelegateVMA() {
        return delegateVMA;
    }

    public void setDelegateVMA(DelegateVMA delegateVMA) {
        this.delegateVMA = delegateVMA;
    }

    public DelegateCAS getDelegateCAS() {
        return delegateCAS;
    }

    public void setDelegateCAS(DelegateCAS delegateCAS) {
        this.delegateCAS = delegateCAS;
    }

    public DelegateMedicion getDelegateMedicion() {
        return delegateMedicion;
    }

    public void setDelegateMedicion(DelegateMedicion delegateMedicion) {
        this.delegateMedicion = delegateMedicion;
    }
    
    @PostConstruct
    public void localizarControladorVMA() {
        ControladorSOA.setMiControladorVMA(this);
    }
    
    @RequestMapping(value = "cargarDatos_AdminDesaIndusSuministro.htm")
    public @ResponseBody
    String cargarDatos_AdminDesaIndusSuministro(ModelMap modelo, HttpServletRequest request) {
        Long numInscripcion = Util_Request.getLong(request, "numInscripcion");
        TO_Respuesta respuesta = new TO_Respuesta();
        Boolean conexionDesagueEsTipoDesechoIndustrial = Boolean.FALSE;
        try {
            TO_SuministroHeader obtenerSuministroDesaIndustrial = this.delegateRecaudacion.buscarSuministroNumInscripcion(numInscripcion);
            if (obtenerSuministroDesaIndustrial.getIdTipoServicio().equals(Parametro.IdTipoServicioT_AGUA.getVal())) {
                throw new ExceptionComercial("SUMINISTRO NO TIENE SERVICIO DE DESAGÚE");
            }

            JSONObject obj = new JSONObject();
            obj.put("data1", JSONSerializer.toJSON(obtenerSuministroDesaIndustrial).toString());

            TbConexionDesague tbConexionDesague = this.delegateCatastro.buscarConexionDesague(numInscripcion);
            if (tbConexionDesague.getIdTipoDesechoT().equals(Parametro.idTipoDesechoT_INDUSTRIAL.getVal())) {
                conexionDesagueEsTipoDesechoIndustrial = Boolean.TRUE;
            }
            JSONObject o3 = new JSONObject();
            String id_situacion_codesa = tbConexionDesague.getIdSituacionCodesaT();
            String id_material_marcotapa = tbConexionDesague.getIdMarcoTapaT();
            String id_material = tbConexionDesague.getIdMaterialDesagueT();
            String id_ubicacion_caja = tbConexionDesague.getIdUbicacionCajaDesagueT();
            String id_estadocaja = tbConexionDesague.getIdEstadoCajaDesagueT();
            String id_tipocaja = tbConexionDesague.getIdTipoCajaDesague();
            Boolean poseeTrampaGrasa = tbConexionDesague.getFlagPoseeTrampaGrasa() != null ? tbConexionDesague.getFlagPoseeTrampaGrasa() : Boolean.FALSE;
            Boolean tienePuntoMuestreo = tbConexionDesague.getFlagPuntoMuestreo() != null ? tbConexionDesague.getFlagPuntoMuestreo() : Boolean.FALSE;

//            String desc_situacion = this.delegateCatastro.f_getdescobjeto_idTabla(id_situacion_codesa, NombreTabla.situacion_conagua.getId()); //"id_situacion_conagua_t");
//            String desc_material_marcotapa = this.delegateCatastro.f_getdescobjeto_idTabla(id_material_marcotapa, NombreTabla.material_marco_tapa.getId()); //"id_material_marco_tapa_t");
//            String desc_material = this.delegateCatastro.f_getdescobjeto_idTabla(id_material, NombreTabla.material_conagua.getId()); //"id_material_conagua_t");
//            String desc_ubicacion_caja = this.delegateCatastro.f_getdescobjeto_idTabla(id_ubicacion_caja,NombreTabla.ubicacion_caja_conagua.getId()); // "id_ubicacion_caja_agua_t");
//            String desc_estadocaja = this.delegateCatastro.f_getdescobjeto_idTabla(id_estadocaja,NombreTabla.estado_caja.getId()); // "id_estado_caja_desague_t");
//            String desc_tipocaja = this.delegateCatastro.f_getdescobjeto_idTabla(id_tipocaja,NombreTabla.tipo_caja.getId()); // "id_tipo_caja_desague_t");            
            o3.put("conexion", id_situacion_codesa);
            o3.put("marcoTapa", id_material_marcotapa);
            o3.put("material", id_material);
            o3.put("ubicacion", id_ubicacion_caja);
            o3.put("estadoCaja", id_estadocaja);
            o3.put("tipoCaja", id_tipocaja);
            o3.put("trampaGrasa", poseeTrampaGrasa);
            o3.put("puntoMuestreo", tienePuntoMuestreo);
            o3.put("conexionDesagueEsTipoDesechoIndustrial", conexionDesagueEsTipoDesechoIndustrial);
//            o3.put("desc_conexion", desc_situacion);
//            o3.put("desc_material_marcotapa", desc_material_marcotapa);
//            o3.put("desc_material", desc_material);
//            o3.put("desc_ubicacion_caja", desc_ubicacion_caja);
//            o3.put("desc_estadocaja", desc_estadocaja);
//            o3.put("desc_tipocaja", desc_tipocaja);

            obj.put("data3", JSONSerializer.toJSON(o3).toString());

            JSONArray data_inspecciones = new JSONArray();
            List<TbDesagueIndustrialInspeccion> inspecciones = delegateCatastro.buscarInspeccionesDesagueIndustrialxSuministro(numInscripcion);

            for (TbDesagueIndustrialInspeccion inspecc : inspecciones) {
                JSONObject o = new JSONObject();
                o.put("fechaInspeccion", new Fecha(inspecc.getFechaInspeccion()).getFecha());
                Fecha hora = new Fecha(inspecc.getHoraInspeccion());
                hora.setDateFormat(Fecha.HORA_FORMAT_BD);
                o.put("hora", hora.getFecha());
                o.put("dbo", inspecc.getDbo());
                o.put("dqo", inspecc.getDqo());
                o.put("ayg", inspecc.getAyg());
                o.put("sst", inspecc.getSst());
                o.put("factorAjuste", inspecc.getFactorAjusteInspeccion());
                Parametro param = Parametro.getDesagueIndustrialInspeccion(inspecc.getIdEstadoDesagueIndustrialInspeccionT());
                o.put("id_estado", param.getDescripcion());
                o.put("id", inspecc.getIdCorrDesagueIndustrialInspeccion());
                o.put("fechaRegistro", new Fecha(inspecc.getFechaRegistro()).getFecha());
                o.put("tipoTomaMuestra", inspecc.getIdTipoTomaMuestraT());
                o.put("dniOperador", inspecc.getDniOperador());
                o.put("nombreOperador", inspecc.getNombresApellidosOperador());
                data_inspecciones.add(JSONSerializer.toJSON(o.toString()).toString());
            }

            obj.put("data2", JSONSerializer.toJSON(data_inspecciones).toString());
            JSONObject o4 = new JSONObject();
            TbDesagueIndustrialFacturado tbDesagueIndustrialFacturado = delegateCatastro.buscarUltimoTbDesagueIndustrialFacturadoxSuministro(numInscripcion);
            if (tbDesagueIndustrialFacturado != null) {
                o4.put("ultimoFactorAjusteFacturado", tbDesagueIndustrialFacturado.getFactorAjusteCalculadoResultante() + " %");
                o4.put("ultimoPeriodoFacturacionFactorAjuste", String.format("%02d", tbDesagueIndustrialFacturado.getMesFacturacion()) + "/" + tbDesagueIndustrialFacturado.getAnioFacturacion());
            } else {
                o4.put("ultimoFactorAjusteFacturado", "-");
                o4.put("ultimoPeriodoFacturacionFactorAjuste", "-");
            }
            obj.put("data4", JSONSerializer.toJSON(o4).toString());
            respuesta.setData(JSONSerializer.toJSON(obj.toString()).toString());

            respuesta.setId(TO_Respuesta.EXITO);
            respuesta.setMensaje("SE ENCONTR&Oacute; SUMINISTRO");
        } catch (ExceptionComercial ec) {
            respuesta.setId(TO_Respuesta.FRACASO);
            respuesta.setMensaje(ec.toString());
            verlog.warn("cargarDatos_AdminDesaIndusSuministro.htm --------- " + ec.getMessage(), ec);
        } catch (Exception ex) {
            verlog.warn(ex.toString(), ex);
            respuesta.setId(TO_Respuesta.ERROR_EXCEPCION);
            respuesta.setMensaje("EXCEPCI&Oacute;N: " + ex.toString());
        }
        return JSONSerializer.toJSON(respuesta).toString();
    }

    @RequestMapping(value = "cargarDetalle_InspeccionDesaIndusSuministro.htm")
    public @ResponseBody
    String cargarDetalle_InspeccionDesaIndusSuministro(ModelMap modelo, HttpServletRequest request) {
        Long id = Util_Request.getLong(request, "id");
        TO_Respuesta respuesta = new TO_Respuesta();
        try {
            TbDesagueIndustrialInspeccion tbDesagueIndustrialInspeccion = delegateCatastro.buscarInspeccionDesagueIndustrial(id);
            JSONObject o = new JSONObject();
            if (tbDesagueIndustrialInspeccion != null) {

                JSONObject jsono1 = new JSONObject();
                jsono1.put("fechaInspeccion", new Fecha(tbDesagueIndustrialInspeccion.getFechaInspeccion()).getFecha());
                jsono1.put("fechaComunicacionResultado", new Fecha(tbDesagueIndustrialInspeccion.getFecha_comunicacion_resultados()).getFecha());
                Fecha hora = new Fecha(tbDesagueIndustrialInspeccion.getHoraInspeccion());
                hora.setDateFormat(Fecha.HORA_FORMAT_BD);
                jsono1.put("horaInspeccion", hora.getFecha());
                jsono1.put("factorAjuste", tbDesagueIndustrialInspeccion.getFactorAjusteInspeccion());
                jsono1.put("dbo", tbDesagueIndustrialInspeccion.getDbo());
                jsono1.put("dqo", tbDesagueIndustrialInspeccion.getDqo());
                jsono1.put("ayg", tbDesagueIndustrialInspeccion.getAyg());
                jsono1.put("sst", tbDesagueIndustrialInspeccion.getSst());
                jsono1.put("idEstadoDesagueIndustrialInspeccionT", tbDesagueIndustrialInspeccion.getIdEstadoDesagueIndustrialInspeccionT());
                jsono1.put("idCorrDesagueIndustrialInspeccion", tbDesagueIndustrialInspeccion.getIdCorrDesagueIndustrialInspeccion());
                o.put("tbDesIndIns", JSONSerializer.toJSON(jsono1.toString()).toString());
//                System.out.println("tbDesagueIndustrialInspeccion: " + tbDesagueIndustrialInspeccion.toString());
//                System.out.println("tbDesagueIndustrialInspeccionAnexo02(): " + tbDesagueIndustrialInspeccion.getTbDesagueIndustrialInspeccionAnexo02());
                TbDesagueIndustrialInspeccionAnexo02 tbDesagueIndustrialInspeccionAnexo02 = tbDesagueIndustrialInspeccion.getTbDesagueIndustrialInspeccionAnexo02();
                if (tbDesagueIndustrialInspeccionAnexo02 != null) {
                    JSONObject jsono2 = JSONObject.fromObject(tbDesagueIndustrialInspeccionAnexo02.toStringParaJSON());
                    o.put("tbDesIndInsAne02", JSONSerializer.toJSON(jsono2.toString()).toString());
                }
                respuesta.setData(JSONSerializer.toJSON(o.toString()).toString());
                respuesta.setId(TO_Respuesta.EXITO);
                respuesta.setMensaje("SE ENCONTR&Oacute; INSPECCI&OacuteN DE DESAGUE INDUSTRIAL Nro " + id + " DE SUMINISTRO " + tbDesagueIndustrialInspeccion.getNumInscripcion());
            } else {
                respuesta.setId(TO_Respuesta.FRACASO);
                respuesta.setMensaje("INSPECCI&OacuteN DE DESAGUE INDUSTRIAL Nro " + id + " NO ENCONTRADA.");
            }
        } catch (ExceptionComercial ec) {
            respuesta.setId(TO_Respuesta.FRACASO);
            respuesta.setMensaje(ec.toString());
            verlog.warn("cargarDetalle_InspeccionDesaIndusSuministro.htm --------- " + ec.getMessage(), ec);
        } catch (Exception ex) {
            verlog.warn(ex.toString(), ex);
            respuesta.setId(TO_Respuesta.ERROR_EXCEPCION);
            respuesta.setMensaje("EXCEPCI&Oacute;N: " + ex.toString());
        }
        return JSONSerializer.toJSON(respuesta).toString();

    }

    @RequestMapping(value = "guardarInspeccionDesagueIndustrial.htm")
    public @ResponseBody
    String guardarInspeccionDesagueIndustrial(ModelMap modelo, HttpServletRequest request) {
        TO_Respuesta rpta = new TO_Respuesta();
        try {

            Long id = request.getParameter("id").equals("POR GENERAR") ? -1 : Util_Request.getLong(request, "id");
            Long numInscripcion = Util_Request.getLong(request, "num_inscripcion");
            String fecha_inspeccion = Util_Request.getString(request, "fecha_inspeccion");
            String hora_inspeccion = Util_Request.getString(request, "hora_inspeccion").toUpperCase();
            Double ayg = Util_Request.getDouble(request, "ayg");
            Double dbo = Util_Request.getDouble(request, "dbo");
            Double dqo = Util_Request.getDouble(request, "dqo");
            Double sst = Util_Request.getDouble(request, "sst");
            String dni_operador = Util_Request.getString(request, "dni_operador");
            String idTipoTomaMuestra = Util_Request.getString(request, "idTipoTomaMuestra");
            String nombre_apellido_operador = Util_Request.getString(request, "nombres_apellidos_operador");
            String fecha_comunicacion_resultados = Util_Request.getString(request, "fecha_comunicacion_resultados");
            //Integer estado_inspeccion = Util_Request.getInt(request, "estado_inspeccion");
            BigDecimal costoInspeccionInopinada = Util_Request.getBigDecimal(request, "costoInspeccionInopinada");
            BigDecimal aluminio = Util_Request.getBigDecimal(request, "aluminio");
            BigDecimal arsenico = Util_Request.getBigDecimal(request, "arsenico");
            BigDecimal boro = Util_Request.getBigDecimal(request, "boro");
            BigDecimal cadmio = Util_Request.getBigDecimal(request, "cadmio");
            BigDecimal cianuro = Util_Request.getBigDecimal(request, "cianuro");
            BigDecimal cobre = Util_Request.getBigDecimal(request, "cobre");
            BigDecimal cromoExavalente = Util_Request.getBigDecimal(request, "cromoExavalente");
            BigDecimal cromoTotal = Util_Request.getBigDecimal(request, "cromoTotal");
            BigDecimal manganeso = Util_Request.getBigDecimal(request, "manganeso");
            BigDecimal mercurio = Util_Request.getBigDecimal(request, "mercurio");
            BigDecimal niquel = Util_Request.getBigDecimal(request, "niquel");
            BigDecimal plomo = Util_Request.getBigDecimal(request, "plomo");
            BigDecimal sulfatos = Util_Request.getBigDecimal(request, "sulfatos");
            BigDecimal sulfuros = Util_Request.getBigDecimal(request, "sulfuros");
            BigDecimal zinc = Util_Request.getBigDecimal(request, "zinc");
            BigDecimal nitrogenoAmoniacal = Util_Request.getBigDecimal(request, "nitrogenoAmoniacal");
            BigDecimal ph = Util_Request.getBigDecimal(request, "ph");
            BigDecimal solidosSedimentables = Util_Request.getBigDecimal(request, "solidosSedimentables");
            BigDecimal temperatura = Util_Request.getBigDecimal(request, "temperatura");
            boolean isUpdate = true;

            TbDesagueIndustrialInspeccion tbDesagueIndustrialInspeccion = delegateCatastro.buscarInspeccionDesagueIndustrial(id);
            TbDesagueIndustrialInspeccionAnexo02 tbDesagueIndustrialInspeccionAnexo02 = null;
            String mensajeMostrar = "";
            if (tbDesagueIndustrialInspeccion == null) {
                tbDesagueIndustrialInspeccion = new TbDesagueIndustrialInspeccion();
                tbDesagueIndustrialInspeccionAnexo02 = new TbDesagueIndustrialInspeccionAnexo02();
                tbDesagueIndustrialInspeccionAnexo02.setTbDesagueIndustrialInspeccion(tbDesagueIndustrialInspeccion);
                tbDesagueIndustrialInspeccionAnexo02.setCostoInspeccionFacturado(Boolean.FALSE);
                isUpdate = false;
            } else {
                tbDesagueIndustrialInspeccionAnexo02 = tbDesagueIndustrialInspeccion.getTbDesagueIndustrialInspeccionAnexo02();
            }
            tbDesagueIndustrialInspeccion.setAyg(new BigDecimal(ayg));
            tbDesagueIndustrialInspeccion.setDbo(new BigDecimal(dbo));
            tbDesagueIndustrialInspeccion.setDqo(new BigDecimal(dqo));
            tbDesagueIndustrialInspeccion.setSst(new BigDecimal(sst));
            tbDesagueIndustrialInspeccion.setDniOperador(dni_operador);
            tbDesagueIndustrialInspeccion.setNombresApellidosOperador(nombre_apellido_operador);
            tbDesagueIndustrialInspeccion.setFechaInspeccion(new Fecha(fecha_inspeccion).getDate());
            tbDesagueIndustrialInspeccion.setFechaRegistro(Calendar.getInstance().getTime());
            tbDesagueIndustrialInspeccion.setNumInscripcion(numInscripcion);
            tbDesagueIndustrialInspeccion.setHoraInspeccion(Fecha.getTimeFromHourString(hora_inspeccion));
            tbDesagueIndustrialInspeccion.setIdTipoTomaMuestraT(idTipoTomaMuestra);
            tbDesagueIndustrialInspeccion.setFecha_comunicacion_resultados(new Fecha(fecha_comunicacion_resultados).getDate());

            tbDesagueIndustrialInspeccionAnexo02.setCostoInspeccionInopinada(costoInspeccionInopinada);
            tbDesagueIndustrialInspeccionAnexo02.setAluminio(aluminio);
            tbDesagueIndustrialInspeccionAnexo02.setArsenico(arsenico);
            tbDesagueIndustrialInspeccionAnexo02.setBoro(boro);
            tbDesagueIndustrialInspeccionAnexo02.setCadmio(cadmio);
            tbDesagueIndustrialInspeccionAnexo02.setCianuro(cianuro);
            tbDesagueIndustrialInspeccionAnexo02.setCobre(cobre);
            tbDesagueIndustrialInspeccionAnexo02.setCromoExavalente(cromoExavalente);
            tbDesagueIndustrialInspeccionAnexo02.setCromoTotal(cromoTotal);
            tbDesagueIndustrialInspeccionAnexo02.setManganeso(manganeso);
            tbDesagueIndustrialInspeccionAnexo02.setMercurio(mercurio);
            tbDesagueIndustrialInspeccionAnexo02.setNiquel(niquel);
            tbDesagueIndustrialInspeccionAnexo02.setPlomo(plomo);
            tbDesagueIndustrialInspeccionAnexo02.setSulfatos(sulfatos);
            tbDesagueIndustrialInspeccionAnexo02.setSulfuros(sulfuros);
            tbDesagueIndustrialInspeccionAnexo02.setZinc(zinc);
            tbDesagueIndustrialInspeccionAnexo02.setNitrogenoAmoniacal(nitrogenoAmoniacal);
            tbDesagueIndustrialInspeccionAnexo02.setPh(ph);
            tbDesagueIndustrialInspeccionAnexo02.setSolidosSedimentables(solidosSedimentables);
            tbDesagueIndustrialInspeccionAnexo02.setTemperatura(temperatura);

            TbConexionDesague tbConexionDesague = delegateCatastro.buscarConexionDesague(numInscripcion);

            String conexion = Util_Request.getString(request, "conexion");
            String marcoTapa = Util_Request.getString(request, "marcoTapa");
            String material = Util_Request.getString(request, "material");
            String ubicacion = Util_Request.getString(request, "ubicacion");
            String estadoCaja = Util_Request.getString(request, "estadoCaja");
            String tipoCaja = Util_Request.getString(request, "tipoCaja");
            boolean trampaGrasa = Util_Request.getBoolean(request, "trampaGrasa");
            Boolean existePuntoMuestreo = Util_Request.getBoolean(request, "existePuntoMuestreo");
            tbConexionDesague.setIdSituacionCodesaT(conexion);
            tbConexionDesague.setIdMarcoTapaT(marcoTapa);
            tbConexionDesague.setIdMaterialDesagueT(material);
            tbConexionDesague.setIdUbicacionCajaDesagueT(ubicacion);
            tbConexionDesague.setIdEstadoCajaDesagueT(estadoCaja);
            tbConexionDesague.setIdTipoCajaDesagueT(tipoCaja);
            tbConexionDesague.setFlagPoseeTrampaGrasa(trampaGrasa);
            tbConexionDesague.setFlagPuntoMuestreo(existePuntoMuestreo);
            //tbDesagueIndustrialInspeccion.setIdEstadoDesagueIndustrialInspeccionT("" + estado_inspeccion);
            TO_Factor_ajuste tO_Factor_ajuste;
            BigDecimal factorAjusteTotal = null;
            BigDecimal factorAjusteDbo = null;
            BigDecimal factorAjusteDqo = null;
            BigDecimal factorAjusteSst = null;
            BigDecimal factorAjusteAyg = null;
            String mensaje = "";
            Long idInspeccion = null;
            Map<Long, Map> mapa = delegateCatastro.guardarInspeccionDesagueIndustrial(tbDesagueIndustrialInspeccion, tbDesagueIndustrialInspeccionAnexo02, tbConexionDesague);
            Set<Map.Entry<Long, Map>> entrySet = mapa.entrySet();
            for (Map.Entry<Long, Map> miEntry : entrySet) {
                idInspeccion = miEntry.getKey();
                Set<Map.Entry<TO_Factor_ajuste, String>> entryFactorMensaje = miEntry.getValue().entrySet();
                for (Map.Entry<TO_Factor_ajuste, String> miEntryFactorMensaje : entryFactorMensaje) {
                    tO_Factor_ajuste = miEntryFactorMensaje.getKey();
                    mensaje = miEntryFactorMensaje.getValue();
                    factorAjusteTotal = tO_Factor_ajuste.getFactorAjusteTotal();
                    factorAjusteDbo = tO_Factor_ajuste.getFactorAjusteDbo();
                    factorAjusteDqo = tO_Factor_ajuste.getFactorAjusteDqo();
                    factorAjusteSst = tO_Factor_ajuste.getFactorAjusteSst();
                    factorAjusteAyg = tO_Factor_ajuste.getFactorAjusteAyg();
                }
            }
            JSONObject obj = new JSONObject();
            obj.put("idInspeccion", idInspeccion);
            obj.put("factorAjusteDbo", factorAjusteDbo);
            obj.put("factorAjusteDqo", factorAjusteDqo);
            obj.put("factorAjusteSst", factorAjusteSst);
            obj.put("factorAjusteAyg", factorAjusteAyg);
            obj.put("factorAjuste", factorAjusteTotal);
            if (isUpdate) {
                mensajeMostrar = "LA INSPECCI&Oacute;N N&deg; " + idInspeccion + " SE ACTUALIZ&Oacute; SATISFACTORIAMENTE. CON UN FACTOR DE AJUSTE TOTAL DE " + factorAjusteTotal + ". ";
            } else {
                mensajeMostrar = "SE REGISTRO INSPECCI&Oacute;N SATISFACTORIAMENTE. CON UN FACTOR DE AJUSTE TOTAL DE " + factorAjusteTotal + ". ";
            }
            rpta.setId(TO_Respuesta.EXITO);
            rpta.setMensaje(mensajeMostrar + mensaje);
            rpta.setData(obj.toString());

        } catch (ExceptionUsuario eu) {
            rpta.setId(TO_Respuesta.FRACASO);
            rpta.setMensaje("" + eu.toString());
        } catch (Exception e) {
            rpta.setId(TO_Respuesta.ERROR_EXCEPCION);
            rpta.setMensaje("EXCEPTION: " + e.toString());
            verlog.warn("buscarPredio_AP_Cat.htm --------", e);
        } finally {
            return JSONSerializer.toJSON(rpta).toString();
        }
    }

    @RequestMapping(value = "buscarSuministroEmitirInspeccionVMA.htm")
    public @ResponseBody
    String buscarSuministroEmitirInspeccionVMA(ModelMap modelo, HttpServletRequest request) {
        Long numInscripcion = Util_Request.getLong(request, "numInscripcion");
        TO_Respuesta respuesta = new TO_Respuesta();
        try {
            TO_SuministroHeader suministroEIVMA = this.delegateCatastro.buscarSuministroEmitirInspeccionVMA(numInscripcion);
            respuesta.setId(TO_Respuesta.EXITO);
            respuesta.setMensaje("SE ENCONTR&Oacute; SUMINISTRO");
            respuesta.setData(JSONSerializer.toJSON(suministroEIVMA).toString());
        } catch (ExceptionComercial ec) {
            respuesta.setId(TO_Respuesta.FRACASO);
            respuesta.setMensaje(ec.toString());
            verlog.warn("buscarSuministroEmitirInspeccionVMA.htm --------- " + ec.getMessage(), ec);
        } catch (Exception ex) {
            verlog.warn(ex.toString(), ex);
            respuesta.setId(TO_Respuesta.ERROR_EXCEPCION);
            respuesta.setMensaje("EXCEPCI&Oacute;N: " + ex.toString());
        } finally {
            return JSONSerializer.toJSON(respuesta).toString();
        }

    }

    @RequestMapping(value = "guardarRecuperoDesIndNoFacturado.htm")
    public @ResponseBody
    String guardarRecuperoDesIndNoFacturado(HttpServletRequest request) {
        TO_Respuesta rpta = new TO_Respuesta();
        Long numInscripcion = Util_Request.getLong(request, "numInscripcion");
        String montoRecupero = Util_Request.getString(request, "montoRecupero");
        try {
            delegateCatastro.guardarRecuperoDesIndNoFacturado(numInscripcion, new BigDecimal(montoRecupero));
            rpta.setId(TO_Respuesta.EXITO);
            rpta.setMensaje("SE CARG&Oacute; SATISFACTORIAMENTE EL RECUPERO POR DESAG&Uuml;E INDUSTRIAL NO FACTURADO");
        } catch (RuntimeException ex) {
            rpta.setId(TO_Respuesta.FRACASO);
            rpta.setMensaje(ex.toString());
            verlog.warn("guardarRecuperoDesIndNoFacturado.htm", ex);
        } catch (Exception ex) {
            rpta.setId(TO_Respuesta.ERROR_EXCEPCION);
            rpta.setMensaje(ex.toString());
            verlog.warn("guardarRecuperoDesIndNoFacturado.htm", ex);
        }
        return JSONSerializer.toJSON(rpta).toString();
    }

    @RequestMapping(value = "GenerarReporteInspeccionVMA.htm")
    public @ResponseBody
    String GenerarReporteInspeccionVMA(ModelMap modelo, HttpServletRequest request, HttpServletResponse response) throws Exception {
        Long idCorrDesagueIndustrialInspeccion = Util_Request.getLong(request, "idCorrDesagueIndustrialInspeccion");
        Map parametros = new HashMap();
        try {
            parametros.put("idCorrDesagueIndustrialInspeccion", idCorrDesagueIndustrialInspeccion);
        } catch (Exception ex) {
            verlog.warn("Rep_Cat_InspeccionVMA.htm", ex);
        }
        visualizarReporteWeb("pdf", parametros, "Rep_Cat_InspeccionVMA", request, response, "INSPECCION VMA Nro " + idCorrDesagueIndustrialInspeccion);
        return "#";
    }

    @RequestMapping(value = "GenerarReporteVMA.htm")
    public @ResponseBody
    String GenerarReporteVMA(ModelMap modelo, HttpServletRequest req, HttpServletResponse res) throws ParseException, Exception {
//        System.out.println("*****: "+req.getParameter("nro_rep"));
        int nro_rep = Util_Request.getInt(req, "nro_rep");
        String parametros_request = Util_Request.getString(req, "parametros");
        JSONArray array_parametros = JSONArray.fromObject(parametros_request);
        Map parametros = Utiles_Varios.obtenerParametrosRequestFromArrayJSON(array_parametros);

        String format = Util_Request.getString(req, "format");
        if (format.equals("xls")) {
            parametros.put("flag_excel", true);
        } else if (format.equals("pdf")) {
            parametros.put("flag_excel", false);
        }
        try {
            parametros.put("SUBREPORT_DIR", helper.Utiles_Recursos.getSUBREPORT_DIR());
        } catch (Exception ex) {
            verlog.warn("GenerarReporteVMA.htm", ex);
        }
        switch (nro_rep) {
            case 1:
                if (format.equals("xls")) {
                    visualizarReporteWeb(format, parametros, "Rep_Cat_SuministrosConVMAtoExcel", req, res, "REPORTE DE SUMINISTROS CON VMA");
                } else if (format.equals("pdf")) {
                    visualizarReporteWeb(format, parametros, "Rep_Cat_SuministrosConVMA", req, res, "REPORTE DE SUMINISTROS CON VMA");
                }
                break;
            case 2:
                visualizarReporteWeb(format, parametros, "Rep_Vma_SuministrosSinVmaParaIdentificacion", req, res, "SUMINISTROS SIN VMA PARA IDENTIFICACION");
                break;
            case 3:
                visualizarReporteWeb(format, parametros, "Rep_Vma_usuarios_facturados_por_exceso_vma", req, res, "UND FACTURADOS POR EXCESO VMA");
                break;
            case 4:
                visualizarReporteWeb(format, parametros, "Rep_Vma_estado_de_avance_del_registro_und_actualizado", req, res, "ESTADO DE AVANCE DEL REGISTRO UND ACTUALIZADO");
                break;
            case 5:
                visualizarReporteWeb(format, parametros, "Rep_Vma_resultadosTomaMuestraUND", req, res, "RESULTADOS TOMA DE MUESTRA");
                break;
            case 6:
                visualizarReporteWeb(format, parametros, "Rep_Vma_asignacion_plazos", req, res, "ASIGNACION DE PLAZOS");
                break;
            case 7:
                visualizarReporteWeb("pdf", parametros, "Rep_vma_historico_und_by_suministro", req, res, "SEGUIMIENTO UND");
                break;
            case 8:
                visualizarReporteWeb(format, parametros, "Rep_Vma_reclamos_tipo_vma", req, res, "RECLAMO TIPO VMA");
                break;    
        }
        return "#";
    }

    public void visualizarReporteWeb(String tipo_archivo, Map parametros, String nomReporte, HttpServletRequest req, HttpServletResponse res, String fileName) {
        try {
            String name = (fileName != null && fileName != "") ? fileName : "reporte";
            this.generarReporteWeb(tipo_archivo, parametros, nomReporte + ".jasper", req, res, name);

        } catch (Exception ex) {
            ex.printStackTrace();
        }
    }

    public void generarReporteWeb(String tipo, Map<String, String> params, String reporte, HttpServletRequest req, HttpServletResponse res, String fileName) throws ClassNotFoundException {
        if (tipo.trim().equalsIgnoreCase("pdf")) {
            tipo = "application/pdf";
        } else if (tipo.trim().equalsIgnoreCase("txt")) {
            tipo = "text/html";
        } else if (tipo.trim().equalsIgnoreCase("xls")) {
            tipo = "application/vnd.ms-excel";
        } else if (tipo.trim().equalsIgnoreCase("docx")) {
            tipo = "application/vnd.openxmlformats-officedocument.wordprocessingml.document";
        }
        try {
            JRExporter exporter = null;
            JasperPrint jasperPrint = delegateCM.generarReporte(reporte, params);

            HttpServletResponse response = res;
            HttpServletRequest request = req;

            if ("application/pdf".equals(tipo)) {
                if (req.getQueryString().indexOf("&visorpdf") == -1) {
                    response.setHeader("Content-Disposition", "attachment; filename=\"" + fileName + ".pdf\";");
                } else {
                    response.setHeader("x-frame-options", "SAMEORIGIN");
                }
                response.setContentType(tipo);
                exporter = new JRPdfExporter();
                exporter.setParameter(JRExporterParameter.JASPER_PRINT, jasperPrint);
                exporter.setParameter(JRExporterParameter.OUTPUT_STREAM, response.getOutputStream());
            } else if ("text/html".equals(tipo)) {
                exporter = new JRHtmlExporter();
                exporter.setParameter(JRExporterParameter.JASPER_PRINT, jasperPrint);
                exporter.setParameter(JRExporterParameter.OUTPUT_WRITER, response.getWriter());
            } else if ("application/vnd.ms-excel".equals(tipo)) {
                response.setHeader("Content-Disposition", "attachment; filename=\"" + fileName + ".xls\";");
                response.setContentType(tipo);
                exporter = new JRXlsExporter();
                exporter.setParameter(JRExporterParameter.JASPER_PRINT, jasperPrint);
                exporter.setParameter(JRExporterParameter.OUTPUT_STREAM, response.getOutputStream());
                exporter.setParameter(JRXlsExporterParameter.IS_ONE_PAGE_PER_SHEET, Boolean.FALSE);
                exporter.setParameter(JRXlsExporterParameter.IS_DETECT_CELL_TYPE, Boolean.TRUE);
                exporter.setParameter(JRXlsExporterParameter.IS_WHITE_PAGE_BACKGROUND, Boolean.FALSE);
                exporter.setParameter(JRXlsExporterParameter.IS_REMOVE_EMPTY_SPACE_BETWEEN_ROWS, Boolean.TRUE);
            } else if ("application/vnd.openxmlformats-officedocument.wordprocessingml.document".equals(tipo)) {
                response.setHeader("Content-Disposition", "attachment; filename=\"" + fileName + ".docx\";");
                response.setContentType(tipo);
                exporter = new JRDocxExporter();
                exporter.setParameter(JRExporterParameter.JASPER_PRINT, jasperPrint);
                exporter.setParameter(JRExporterParameter.OUTPUT_STREAM, response.getOutputStream());
            }
            if (exporter != null) {
                exporter.exportReport();
            }
        } catch (Exception ex) {
            verlog.warn("GenerarReporteVMA, generarReporteWeb()", ex);
        }
    }

    @RequestMapping(value = "buscarInspeccionSuministroDesagueIndustrial.htm")
    public @ResponseBody
    String buscarInspeccionSuministroDesagueIndustrial(ModelMap modelo, HttpServletRequest request) {
        Long numInscripcion = Util_Request.getLong(request, "numInscripcion");
        TO_Respuesta respuesta = new TO_Respuesta();
        try {
            TO_SuministroHeader obtenerSuministroDesaIndustrial = this.delegateRecaudacion.buscarSuministroNumInscripcion(numInscripcion);
            if (obtenerSuministroDesaIndustrial.getIdTipoServicio().equals(Parametro.IdTipoServicioT_AGUA.getVal())) {
                throw new ExceptionComercial("SUMINISTRO NO TIENE SERVICIO DE DESAGÚE");
            }

            JSONObject obj = new JSONObject();
            obj.put("data1", JSONSerializer.toJSON(obtenerSuministroDesaIndustrial).toString());

            TbConexionDesague tbConexionDesague = this.delegateCatastro.buscarConexionDesague(numInscripcion);
            if (!tbConexionDesague.getIdTipoDesechoT().equals(Parametro.idTipoDesechoT_INDUSTRIAL.getVal())) {
                throw new ExceptionComercial("LA CONEXIÓN DE DESAGÚE DEL SUMINISTRO NO ES DEL TIPO DESECHO INDUSTRIAL");
            }

            TbDesagueIndustrialInspeccion tbDesagueIndustrialInspeccion = delegateCatastro.obtenerUltimoTbDesagueIndustrialInspeccionDeSuministro(numInscripcion);
            if (tbDesagueIndustrialInspeccion == null) {
                throw new ExceptionComercial("SUMINISTRO NO TIENE INSPECCIÓN DE DESAGÚE INDUSTRIAL.");
            }
            Parametro param = Parametro.getDesagueIndustrialInspeccion(tbDesagueIndustrialInspeccion.getIdEstadoDesagueIndustrialInspeccionT());
            if (param == null) {
                throw new ExceptionComercial("ESTADO ACTUAL: " + tbDesagueIndustrialInspeccion.getIdEstadoDesagueIndustrialInspeccionT() + " DE INSPECCIÓN DE DESAGÚE INDUSTRIAL Nro " + tbDesagueIndustrialInspeccion.getIdCorrDesagueIndustrialInspeccion() + " NO ES UN ESTADO VÁLIDO.");
            }
            switch (param) {
                case IdEstadoDesagueIndustrialInspeccionT_TERMINADA:
                    throw new ExceptionComercial("INSPECCIÓN DE DESAGÚE INDUSTRIAL Nro " + tbDesagueIndustrialInspeccion.getIdCorrDesagueIndustrialInspeccion() + " YA SE ENCUENTRA " + param.getDescripcion() + ".");
            }
            JSONObject obj_1 = new JSONObject();
            obj_1.put("fechaInspeccion", new Fecha(tbDesagueIndustrialInspeccion.getFechaInspeccion()).getFecha());
            Fecha hora = new Fecha(tbDesagueIndustrialInspeccion.getHoraInspeccion());
            hora.setDateFormat(Fecha.HORA_FORMAT_BD);
            obj_1.put("horaInspeccion", hora.getFecha());
            obj_1.put("dbo", tbDesagueIndustrialInspeccion.getDbo());
            obj_1.put("dqo", tbDesagueIndustrialInspeccion.getDqo());
            obj_1.put("ayg", tbDesagueIndustrialInspeccion.getAyg());
            obj_1.put("sst", tbDesagueIndustrialInspeccion.getSst());
            obj_1.put("factorAjusteInspeccion", tbDesagueIndustrialInspeccion.getFactorAjusteInspeccion());
            obj_1.put("estadoInspeccion", param.getDescripcion());
            obj_1.put("idCorrDesagueIndustrialInspeccion", tbDesagueIndustrialInspeccion.getIdCorrDesagueIndustrialInspeccion());
            obj_1.put("fechaRegistroInspeccion", new Fecha(tbDesagueIndustrialInspeccion.getFechaRegistro()).getFecha());

            obj.put("data2", JSONSerializer.toJSON(obj_1).toString());
            JSONObject obj_2 = new JSONObject();
            TbDesagueIndustrialFacturado tbDesagueIndustrialFacturado = delegateCatastro.buscarUltimoTbDesagueIndustrialFacturadoxSuministro(numInscripcion);
            if (tbDesagueIndustrialFacturado != null) {
                obj_2.put("ultimoFactorAjusteFacturado", tbDesagueIndustrialFacturado.getFactorAjusteCalculadoResultante() + " %");
                obj_2.put("ultimoPeriodoFacturacionFactorAjuste", String.format("%02d", tbDesagueIndustrialFacturado.getMesFacturacion()) + "/" + tbDesagueIndustrialFacturado.getAnioFacturacion());
            } else {
                obj_2.put("ultimoFactorAjusteFacturado", "-");
                obj_2.put("ultimoPeriodoFacturacionFactorAjuste", "-");
            }
            obj.put("data3", JSONSerializer.toJSON(obj_2).toString());
            respuesta.setData(JSONSerializer.toJSON(obj.toString()).toString());

            respuesta.setId(TO_Respuesta.EXITO);
            respuesta.setMensaje("SE ENCONTR&Oacute; SUMINISTRO");
        } catch (ExceptionComercial ec) {
            respuesta.setId(TO_Respuesta.FRACASO);
            respuesta.setMensaje(ec.toString());
            verlog.warn("buscarInspeccionSuministroDesagueIndustrial.htm --------- " + ec.getMessage(), ec);
        } catch (Exception ex) {
            verlog.warn(ex.toString(), ex);
            respuesta.setId(TO_Respuesta.ERROR_EXCEPCION);
            respuesta.setMensaje("EXCEPCI&Oacute;N: " + ex.toString());
        }
        return JSONSerializer.toJSON(respuesta).toString();
    }

    @RequestMapping(value = "inhabilitarInspeccionSuministroDesagueIndustrial.htm")
    public @ResponseBody
    String inhabilitarInspeccionSuministroDesagueIndustrial(HttpServletRequest request) {
        TO_Respuesta rpta = new TO_Respuesta();
        Long idCorrDesagueIndustrialInspeccion = Util_Request.getLong(request, "idCorrDesagueIndustrialInspeccion");
        String idMotivoInhabilitacion = Util_Request.getString(request, "idMotivoInhabilitacion");
        String observacionInhabilitacion = Util_Request.getString(request, "observacionInhabilitacion");
        try {
            TbDesagueIndustrialInspeccion tbDesagueIndustrialInspeccion = delegateCatastro.buscarInspeccionDesagueIndustrial(idCorrDesagueIndustrialInspeccion);
            if (tbDesagueIndustrialInspeccion == null) {
                throw new ExceptionComercial("SUMINISTRO NO TIENE INSPECCIÓN DE DESAGÚE INDUSTRIAL.");
            }
            Parametro param = Parametro.getDesagueIndustrialInspeccion(tbDesagueIndustrialInspeccion.getIdEstadoDesagueIndustrialInspeccionT());
            switch (param) {
                case IdEstadoDesagueIndustrialInspeccionT_TERMINADA:
                    throw new ExceptionComercial("INSPECCIÓN DE DESAGÚE INDUSTRIAL Nro " + tbDesagueIndustrialInspeccion.getIdCorrDesagueIndustrialInspeccion() + " YA SE ENCUENTRA " + param.getDescripcion() + ".");
            }
            Date now = Calendar.getInstance().getTime();
            tbDesagueIndustrialInspeccion.setFechaBaja(now);
            tbDesagueIndustrialInspeccion.setIdEstadoDesagueIndustrialInspeccionT(Parametro.IdEstadoDesagueIndustrialInspeccionT_TERMINADA.getVal());
            tbDesagueIndustrialInspeccion.setIdMotivoExclusionT(idMotivoInhabilitacion);
            tbDesagueIndustrialInspeccion.setObservacionExclusion(observacionInhabilitacion);
            tbDesagueIndustrialInspeccion.setUsuarioExclusion(servicioUsuario.getDniUsuario());
            tbDesagueIndustrialInspeccion.setNombreOperadorInhabilitacion(servicioUsuario.getUsuarioLogueado());
            this.delegateCatastro.actualizarTbDesagueIndustrialInspeccion(tbDesagueIndustrialInspeccion);
            rpta.setId(TO_Respuesta.EXITO);
            rpta.setMensaje("SE INHABILITÓ INSPECCIÓN DE DESAGÚE INDUSTRIAL SATISFACTORIAMENTE.");
        } catch (RuntimeException ex) {
            rpta.setId(TO_Respuesta.FRACASO);
            rpta.setMensaje(ex.toString());
            verlog.warn("inhabilitarInspeccionSuministroDesagueIndustrial.htm", ex);
        } catch (Exception ex) {
            rpta.setId(TO_Respuesta.ERROR_EXCEPCION);
            rpta.setMensaje(ex.toString());
            verlog.warn("inhabilitarInspeccionSuministroDesagueIndustrial.htm", ex);
        }
        return JSONSerializer.toJSON(rpta).toString();
    }

    @RequestMapping(value = "buscarUsuariosPotencialesUND.htm")
    public @ResponseBody
    String buscarUsuariosPotencialesUND(ModelMap modelo, HttpServletRequest request) {
        TO_Respuesta rpta = new TO_Respuesta();
        try {
            Integer tipoBusqueda = Util_Request.getInt(request, "tipoBusqueda");
            Long numInscripcion = Util_Request.getLong(request, "numInscripcion");
            Integer idProvincia = Util_Request.getInt(request, "idProvincia");
            Integer idDistrito = Util_Request.getInt(request, "idDistrito");
            Integer idCategoria = Util_Request.getInt(request, "idCategoria");
            String idEstadoDesague = Util_Request.getString(request, "idEstadoDesague");
            String codCiiu = Util_Request.getString(request, "codCiiu");
            Integer consumoMin = Util_Request.getInt(request, "consumoMin");
            Integer consumoMax = Util_Request.getInt(request, "consumoMax");
            String direccion = Util_Request.getString(request, "direccion");
            List<TO_UsuarioPotencialUnd> lista = delegateCatastro.buscarUsuariosPotencialesUnd(tipoBusqueda, numInscripcion, idProvincia, idDistrito, idCategoria, idEstadoDesague, codCiiu, consumoMin, consumoMax,direccion);
            rpta.setId(TO_Respuesta.EXITO);
            rpta.setMensaje("BÚSQUEDA EXITOSA");
            rpta.setData(JSONSerializer.toJSON(lista).toString());
        } catch (Exception e) {
            rpta.setId(TO_Respuesta.ERROR_EXCEPCION);
            rpta.setMensaje("EXCEPCI&Oacute;N :" + e.toString());
            rpta.setData("");
            verlog.warn("buscarUsuariosPotencialesUND.htm", e);
        }
        return JSONSerializer.toJSON(rpta).toString();
    }

    @RequestMapping(value = "guardarUsuariosPotencialesUnd.htm")
    public @ResponseBody
    String guardarUsuariosPotencialesUnd(ModelMap modelo, HttpServletRequest request) {
        TO_Respuesta rpta = new TO_Respuesta();
        JSONArray arrayUsuariosPotencialesUnd;
        try {
            arrayUsuariosPotencialesUnd = JSONArray.fromObject(request.getParameter("usuariosSeleccionados"));
            List<TbUsuarioPotencialUnd> listaUsuarios = new ArrayList<TbUsuarioPotencialUnd>();
            for (int i = 0; i < arrayUsuariosPotencialesUnd.size(); i++) {
                JSONObject objUsuarioPotencialUnd = arrayUsuariosPotencialesUnd.getJSONObject(i);
                TbUsuarioPotencialUnd tbUsuarioPotencialUnd = new TbUsuarioPotencialUnd();
                tbUsuarioPotencialUnd.setZonal(objUsuarioPotencialUnd.getString("zonal"));
                tbUsuarioPotencialUnd.setLocalidad(objUsuarioPotencialUnd.getString("localidad"));
                tbUsuarioPotencialUnd.setIdProvincia(objUsuarioPotencialUnd.getInt("idProvincia"));
                tbUsuarioPotencialUnd.setIdDistrito(objUsuarioPotencialUnd.getInt("idDistrito"));
                tbUsuarioPotencialUnd.setProvincia(objUsuarioPotencialUnd.getString("provincia"));
                tbUsuarioPotencialUnd.setDistrito(objUsuarioPotencialUnd.getString("distrito"));
                tbUsuarioPotencialUnd.setNumInscripcion(objUsuarioPotencialUnd.getLong("numInscripcion"));
                tbUsuarioPotencialUnd.setNumUnidadUso(objUsuarioPotencialUnd.getLong("unidadUso"));
                tbUsuarioPotencialUnd.setProrrateo(new BigDecimal(objUsuarioPotencialUnd.getString("prorrateo")));
                tbUsuarioPotencialUnd.setIdCategoria(objUsuarioPotencialUnd.getInt("idCategoria"));
                tbUsuarioPotencialUnd.setDescripcionCategoria(objUsuarioPotencialUnd.getString("descripcionCategoria"));
                tbUsuarioPotencialUnd.setCodCiiu(objUsuarioPotencialUnd.getString("codCiiu"));
                tbUsuarioPotencialUnd.setDescripcionCiiu(objUsuarioPotencialUnd.getString("descripcionCiiu"));
                tbUsuarioPotencialUnd.setSituacionAgua(objUsuarioPotencialUnd.getString("situacionAgua"));
                tbUsuarioPotencialUnd.setSituacionDesague(objUsuarioPotencialUnd.getString("situacionDesague"));
                tbUsuarioPotencialUnd.setNombreComercial(objUsuarioPotencialUnd.getString("nombreComercial"));
                tbUsuarioPotencialUnd.setTipoNegocio(objUsuarioPotencialUnd.getString("tipoNegocio"));
                tbUsuarioPotencialUnd.setVolumenPromedio(objUsuarioPotencialUnd.getInt("volumenPromedio"));
                tbUsuarioPotencialUnd.setIdEstadoUsuaPotencialT(Parametro.idEstadoUsuaPotencialT_INGRESADO.getInt());
                tbUsuarioPotencialUnd.setIdUsuarioRegistro(servicioUsuario.getDniUsuario());
                tbUsuarioPotencialUnd.setFechaRegistro(new Fecha().getDate());
                listaUsuarios.add(tbUsuarioPotencialUnd);
            }

            Integer cantidadAgregadas = delegateCatastro.guardarUsuariosPotencialesUnd(listaUsuarios);
            if (cantidadAgregadas > 0) {
                rpta.setId(TO_Respuesta.EXITO);
                rpta.setMensaje("SE AGREGARON " + cantidadAgregadas + " USUARIOS POTENCIALES UND");
            } else {
                rpta.setId(TO_Respuesta.FRACASO);
                rpta.setMensaje("ERROR AL GUARDAR USUARIOS POTENCIALES UND");
            }
        } catch (ExceptionComercial e) {
            rpta.setId(TO_Respuesta.FRACASO);
            rpta.setMensaje(e.toString());
        } catch (Exception e) {
            rpta.setId(TO_Respuesta.ERROR_EXCEPCION);
            rpta.setMensaje("EXCEPTION:" + e.toString());
        }
        return JSONSerializer.toJSON(rpta).toString();
    }

    @RequestMapping(value = "GenerarUsuariosUnd.htm")
    public @ResponseBody
    String generarInformeTecnicoOperacional(ModelMap modelo, HttpServletRequest request, HttpServletResponse response) throws Exception {
        Date fecha = Util_Request.getDate(request, "fecha");
        String formato = Util_Request.getString(request, "format");
        String mensaje = "";
        Map parametros = new HashMap();
        try {
            parametros.put("fecha_inicio", fecha);
            parametros.put("fecha_fin", fecha);
            parametros.put("formato", formato);
            parametros.put("SUBREPORT_DIR", helper.Utiles_Recursos.getSUBREPORT_DIR());
        } catch (Exception ex) {
            verlog.warn("GenerarUsuariosUnd.htm", ex);
        }
        visualizarReporteWeb(formato, parametros, "Rep_Vma_SuministrosSinVmaPotenciales", request, response, "USUARIOS POTENCIALES VMA");
        return "#";
    }

    @RequestMapping(value = "buscarUsuariosPotencialesVMAParaNotificar.htm")
    public @ResponseBody
    String buscarUsuariosPotencialesVMAParaNotificar(ModelMap modelo, HttpServletRequest request) {
        TO_Respuesta rpta = new TO_Respuesta();
        try {
            Integer tipoBusqueda = Util_Request.getInt(request, "tipoBusqueda");
            Integer idProvincia = Util_Request.getInt(request, "idProvincia");
            Integer idDistrito = Util_Request.getInt(request, "idDistrito");
            Integer idCategoria = Util_Request.getInt(request, "idCategoria");
            String idCiuu = Util_Request.getString(request, "idCiuu");
            Long numInscripcion = Util_Request.getLong(request, "numInscripcion");
            Integer idEstadoUsuarioPotencial = Util_Request.getInt(request, "idEstadoUsuarioPotencial");
            List<TableBeanBinding_UsuariosPotencialesVMA> lista = this.delegateVMA.obtenerUsuariosPotencialesVMAParaNotificar(tipoBusqueda, idProvincia, idDistrito, idCategoria, idCiuu, numInscripcion, idEstadoUsuarioPotencial);
            if (lista == null || lista.isEmpty()) {
                throw new ExceptionComercial("NO SE ENCONTRARON RESULTADOS SEGÚN CRITERIOS DE BÚSQUEDA");
            }
            rpta.setId(TO_Respuesta.EXITO);
            rpta.setMensaje("BÚSQUEDA EXITOSA");
            rpta.setData(JSONSerializer.toJSON(lista).toString());
        } catch (ExceptionComercial ec) {
            rpta.setId(TO_Respuesta.FRACASO);
            rpta.setMensaje(ec.toString());
            verlog.warn("buscarUsuariosPotencialesVMAParaNotificar.htm --------- " + ec.getMessage(), ec);
        } catch (Exception e) {
            rpta.setId(TO_Respuesta.ERROR_EXCEPCION);
            rpta.setMensaje("EXCEPCI&Oacute;N :" + e.toString());
            rpta.setData("");
            verlog.warn("buscarUsuariosPotencialesVMAParaNotificar.htm", e);
        }
        return JSONSerializer.toJSON(rpta).toString();
    }

    @RequestMapping(value = "notificarUsuarioPotencialVMA.htm")
    public @ResponseBody
    String notificarUsuarioPotencialVMA(ModelMap modelo, HttpServletRequest request) {
        TO_Respuesta rpta = new TO_Respuesta();
        try {
            Long idCorrUsuarioPotencialVMA = Util_Request.getLong(request, "idCorrUsuarioPotencialVMA");
            Long numInscripcion = Util_Request.getLong(request, "numInscripcion");
            String fechaNotificacion = Util_Request.getString(request, "fechaNotificacion");
            String cartaNPU_VMA = Util_Request.getString(request, "cartaNPU_VMA");
            String notificador = Util_Request.getString(request, "notificador");
            TO_UsuarioPotencialVMA tO_UsuarioPotencialVMA = Utiles_Convert_Entidad_TO.generateTO_UsuarioPotencialVMA(idCorrUsuarioPotencialVMA, numInscripcion, fechaNotificacion, cartaNPU_VMA, notificador);
            this.delegateVMA.notificarUsuarioPotencialVMA(tO_UsuarioPotencialVMA);
            rpta.setId(TO_Respuesta.EXITO);
            rpta.setMensaje("SE REGISTRÓ LA NOTIFICACIÓN SATISFACTORIAMENTE");
        } catch (ExceptionComercial e) {
            rpta.setId(TO_Respuesta.FRACASO);
            rpta.setMensaje(e.toString());
        } catch (Exception e) {
            verlog.warn("EXCEPTION", e);
            rpta.setId(TO_Respuesta.ERROR_EXCEPCION);
            rpta.setMensaje("EXCEPTION:" + e.toString());
        }
        return JSONSerializer.toJSON(rpta).toString();
    }

    @RequestMapping(value = "verificarUsuarioPotencialVMA.htm")
    public @ResponseBody
    String verificarUsuarioPotencialVMA(ModelMap modelo, HttpServletRequest request) {
        TO_Respuesta rpta = new TO_Respuesta();
        try {
            Long idCorrUsuarioPotencial = Util_Request.getLong(request, "idCorrUsuarioPotencial");
            Integer opcionVma = Util_Request.getInt(request, "opcionVma");
            TO_UsuarioPotencialVerificacionVMA tbUsuarioPotencialUnd = this.delegateVMA.verificarUsuarioPotencialVMA(idCorrUsuarioPotencial);
            Parametro param = Parametro.getTipoEstadoUsuarioPotencialVMA(String.valueOf(tbUsuarioPotencialUnd.getIdEstadoUsuarioVma()));
            if (param == null) {
                throw new ExceptionComercial("ESTADO DE USUARIO POTENCIAL VMA NO ENCONTRADO");
            }
            switch (param) {
                case idEstadoUsuaPotencialT_MONITOREADO:
                    tbUsuarioPotencialUnd.setUltimaInspeccionDesagueIndustrialTO(this.delegateVMA.buscarUltimoInspeccionesDesagueIndustrialxSuministro(tbUsuarioPotencialUnd.getNumInscripcion()));
                    break;
            }
            if (opcionVma != null) { //2= registrar inspeccion und
                if (opcionVma == 2) {
                    Long cantidadDiasPasados = Fecha.getDiff(tbUsuarioPotencialUnd.getFechaNotificado(),new Date(), Fecha.CHAR_DAY);
                    if (cantidadDiasPasados <= 5) {
                        throw new ExceptionComercial("NO SE PUEDE INSPECCIONAR EL USUARIO DEBIDO A QUE AUN NO HAN PASADO LOS 5 DIAS DESDE LA NOTIFICACION " + Fecha.getFechaDefecto(tbUsuarioPotencialUnd.getFechaNotificado()));
                    }
                }
            }
            rpta.setId(TO_Respuesta.EXITO);
            rpta.setMensaje("BÚSQUEDA EXITOSA");
            rpta.setData(JSONSerializer.toJSON(tbUsuarioPotencialUnd).toString());
        } catch (ExceptionComercial ec) {
            rpta.setId(TO_Respuesta.FRACASO);
            rpta.setMensaje(ec.toString());
            verlog.warn("buscarUsuariosPotencialIdentificado.htm --------- " + ec.getMessage(), ec);
        } catch (Exception e) {
            rpta.setId(TO_Respuesta.ERROR_EXCEPCION);
            rpta.setMensaje("EXCEPCI&Oacute;N :" + e.toString());
            rpta.setData("");
            verlog.warn("buscarUsuariosPotencialIdentificado.htm", e);
        }
        return JSONSerializer.toJSON(rpta).toString();
    }

    @RequestMapping(value = "registrarUsuarioPotencialIspeccionadoVMA.htm")
    public @ResponseBody
    String registrarUsuarioPotencialIspeccionadoVMA(ModelMap modelo, HttpServletRequest request) {
        TO_Respuesta rpta = new TO_Respuesta();
        try {
            Long idCorrUsuarioPotencialUnd = Util_Request.getLong(request, "idCorrUsuarioPotencialUnd");
            Long numInscripcion = Util_Request.getLong(request, "numInscripcion");
            String fechaInspeccion = Util_Request.getString(request, "fechaInspeccion");
            Date horaInspeccion = Fecha.getTimeFromHourString(Util_Request.getString(request, "horaInspeccion"));
            String inspeccionadoPor = Util_Request.getString(request, "inspeccionadoPor");
            String recepcionadoPor = Util_Request.getString(request, "recepcionadoPor");
            String nombreComercial = Util_Request.getString(request, "nombreComercial");
            String rucCliente = Util_Request.getString(request, "rucCliente");
            String email = Util_Request.getString(request, "correo");
            String codCiiu = Util_Request.getString(request, "codCiiu");
            String descCiiu = Util_Request.getString(request, "descCiiu");
            String ccPunto1 = Util_Request.getString(request, "ccPunto1");
            String ccPunto2 = Util_Request.getString(request, "ccPunto2");
            String ccPunto3 = Util_Request.getString(request, "ccPunto3");
            String ccPunto4 = Util_Request.getString(request, "ccPunto4");
            String idEstadoPuntoMuestra = Util_Request.getString(request, "idEstadoPuntoMuestra");
            String cbrDescarga = Util_Request.getString(request, "cbrDescarga");
            String ptarDescarga = Util_Request.getString(request, "ptarDescarga");
            String observacion = Util_Request.getString(request, "observacion");
            Boolean flagSinNotificar = Util_Request.getBoolean(request, "flagSinNotificar");
            String actaInspeccion = Util_Request.getString(request, "actaInspeccion");

            String archivoBase64Aux, nombreArchivo, extension, contentType;
            MultipartFile multiPartFileAdjunto = null;
            if (actaInspeccion != null) {
                JSONObject jsonArchivo = JSONObject.fromObject(actaInspeccion);
                archivoBase64Aux = jsonArchivo.getString("archivoBase64");
                nombreArchivo = jsonArchivo.getString("nombreArchivo");
                extension = jsonArchivo.getString("extension");
                contentType = jsonArchivo.getString("contentType");
                multiPartFileAdjunto = (Utiles_Varios.obteniendoMultipartFile(archivoBase64Aux, nombreArchivo, extension, contentType));
            }

            TO_UsuarioPotencialVMA tO_UsuarioPotencialVMA = Utiles_Convert_Entidad_TO.generateTO_UsuarioPotencialParaInspeccionVMA(idCorrUsuarioPotencialUnd, numInscripcion, fechaInspeccion, horaInspeccion, inspeccionadoPor, recepcionadoPor, nombreComercial, rucCliente, email, codCiiu, descCiiu, ccPunto1, ccPunto2, ccPunto3, ccPunto4, idEstadoPuntoMuestra, cbrDescarga, ptarDescarga, observacion, flagSinNotificar, multiPartFileAdjunto);
            Long idCorrUsuarioPotencialInspeccionado = this.delegateVMA.registrarUsuarioPotencialIspeccionadoVMA(tO_UsuarioPotencialVMA);
            rpta.setData(String.valueOf(idCorrUsuarioPotencialInspeccionado));
            rpta.setId(TO_Respuesta.EXITO);
            rpta.setMensaje("SE REGISTRÓ SATISFACTORIAMENTE LA INSPECCIÓN Nro " + idCorrUsuarioPotencialInspeccionado);
        } catch (ExceptionComercial e) {
            rpta.setId(TO_Respuesta.FRACASO);
            rpta.setMensaje(e.toString());
        } catch (Exception e) {
            verlog.warn("EXCEPTION", e);
            rpta.setId(TO_Respuesta.ERROR_EXCEPCION);
            rpta.setMensaje("EXCEPTION:" + e.toString());
        }
        return JSONSerializer.toJSON(rpta).toString();
    }

    @RequestMapping(value = "imprimirInspeccionUnd.htm")
    public @ResponseBody
    String imprimirInspeccionUnd(ModelMap modelo, HttpServletRequest request, HttpServletResponse response) throws Exception {
        long numInspeccionUnd = Util_Request.getLong(request, "numInspeccionUnd");
        boolean duplicado = (request.getParameter("duplicado") == null) ? false : Util_Request.getBoolean(request, "duplicado");
        String mensaje = "";
        if (duplicado) {
            mensaje = "DUPLICADO ";
        }
        Map parametros = new HashMap();
        try {
            parametros.put("numInspeccionUnd", numInspeccionUnd);
            parametros.put("duplicado", duplicado);
            parametros.put("SUBREPORT_DIR", helper.Utiles_Recursos.getSUBREPORT_DIR());
        } catch (Exception ex) {
            verlog.warn("imprimirInspeccionUnd.htm", ex);
        }
        visualizarReporteWeb("pdf", parametros, "Rep_Vma_formato_inspeccion_und", request, response, "INSPECCION UND Nro :" + numInspeccionUnd);
        return "#";
    }

    @RequestMapping(value = "buscarUsuariosPotencialesVMAInspeccionadosParaRegistroUnd.htm")
    public @ResponseBody
    String buscarUsuariosPotencialesVMAInspeccionadosParaRegistroUnd(ModelMap modelo, HttpServletRequest request) {
        TO_Respuesta rpta = new TO_Respuesta();
        try {
            Integer tipoBusqueda = Util_Request.getInt(request, "tipoBusqueda");
            Integer idProvincia = Util_Request.getInt(request, "idProvincia");
            Integer idDistrito = Util_Request.getInt(request, "idDistrito");
            String idCiuu = Util_Request.getString(request, "idCiuu");
            Long numInscripcion = Util_Request.getLong(request, "numInscripcion");
            List<TableBeanBinding_UsuariosPotencialesVMAInspeccionadosParaRegistroUnd> lista = this.delegateVMA.obtenerUsuariosPotencialesVMAInspeccionadosParaRegistroUnd(tipoBusqueda, idProvincia, idDistrito, idCiuu, numInscripcion);
            if (lista == null || lista.isEmpty()) {
                throw new ExceptionComercial("NO SE ENCONTRARON RESULTADOS SEGÚN CRITERIOS DE BÚSQUEDA");
            }
            rpta.setId(TO_Respuesta.EXITO);
            rpta.setMensaje("BÚSQUEDA EXITOSA");
            rpta.setData(JSONSerializer.toJSON(lista).toString());
        } catch (ExceptionComercial ec) {
            rpta.setId(TO_Respuesta.FRACASO);
            rpta.setMensaje(ec.toString());
            verlog.warn("buscarUsuariosPotencialesVMAInspeccionadosParaRegistroUnd.htm --------- " + ec.getMessage(), ec);
        } catch (Exception e) {
            rpta.setId(TO_Respuesta.ERROR_EXCEPCION);
            rpta.setMensaje("EXCEPCI&Oacute;N :" + e.toString());
            rpta.setData("");
            verlog.warn("buscarUsuariosPotencialesVMAInspeccionadosParaRegistroUnd.htm", e);
        }
        return JSONSerializer.toJSON(rpta).toString();
    }

    @RequestMapping(value = "registrarUsuarioPotencialRegistradoVMA.htm")
    public @ResponseBody
    String registrarUsuarioPotencialRegistradoVMA(ModelMap modelo, HttpServletRequest request) {
        TO_Respuesta rpta = new TO_Respuesta();
        try {
            JSONArray jArrayUsuariosPotencialesParaRegistrar = JSONArray.fromObject(request.getParameter("usuariosSeleccionados"));
            List<TO_UsuarioPotencialVMA> listaTO_UsuarioPotencialVMA = new ArrayList<TO_UsuarioPotencialVMA>();
            for (int i = 0; i < jArrayUsuariosPotencialesParaRegistrar.size(); i++) {
                JSONObject objUsuarioPotencialUnd = jArrayUsuariosPotencialesParaRegistrar.getJSONObject(i);
                TO_UsuarioPotencialVMA tO_UsuarioPotencialVMA = new TO_UsuarioPotencialVMA();
                tO_UsuarioPotencialVMA.setIdCorrUsuarioPotencialVMA(objUsuarioPotencialUnd.getLong("idCorrUsuarioPotencial"));
                tO_UsuarioPotencialVMA.setIdCorrUsuarioPotencialInspeccionado(objUsuarioPotencialUnd.getLong("idCorrUsuarioPotencialInspeccionado"));
                tO_UsuarioPotencialVMA.setNumInscripcion(objUsuarioPotencialUnd.getLong("numInscripcion"));
                tO_UsuarioPotencialVMA.setNombreTitularSuministro(objUsuarioPotencialUnd.getString("titularSuministro"));
                tO_UsuarioPotencialVMA.setDireccionPredio(objUsuarioPotencialUnd.getString("direccionPredio"));
                tO_UsuarioPotencialVMA.setCodCiiu(objUsuarioPotencialUnd.getString("codCiiu"));
                tO_UsuarioPotencialVMA.setDescripcionCiiu(objUsuarioPotencialUnd.getString("descripcionCiiu"));
                listaTO_UsuarioPotencialVMA.add(tO_UsuarioPotencialVMA);
            }
            if (listaTO_UsuarioPotencialVMA.isEmpty()) {
                throw new ExceptionComercial("NO HAY SUMINISTROS SELECCIONADOS PARA REGISTRAR");
            }
            int cantidadRegistrados = this.delegateVMA.registrarUsuarioPotencialVMA(listaTO_UsuarioPotencialVMA);
            rpta.setId(TO_Respuesta.EXITO);
            rpta.setMensaje("SE REGISTRARON " + cantidadRegistrados + " SUMINISTROS CON UND");
        } catch (ExceptionComercial e) {
            rpta.setId(TO_Respuesta.FRACASO);
            rpta.setMensaje(e.toString());
        } catch (Exception e) {
            verlog.warn("EXCEPTION", e);
            rpta.setId(TO_Respuesta.ERROR_EXCEPCION);
            rpta.setMensaje("EXCEPTION:" + e.toString());
        }
        return JSONSerializer.toJSON(rpta).toString();
    }

    @RequestMapping(value = "buscarDuplicadoVMA.htm")
    public @ResponseBody
    String buscarDuplicadoVMA(ModelMap modelo, HttpServletRequest request) {
        TO_Respuesta respuesta = new TO_Respuesta();
        try {
            String[] parametros = Util_Request.getString(request, "numDuplicado").split("-");
            String numDuplicado = parametros[0];
            int opcionDuplicado = Util_Request.getInt(request, "opcionDuplicado");
            switch (opcionDuplicado) {
                case 1: {
                    TbUsuarioPotencialInspeccionado tbUsuarioPotencialInspeccionado = this.delegateVMA.buscarTbUsuarioPotencialInspeccionado(Long.parseLong(numDuplicado));
                    if (tbUsuarioPotencialInspeccionado != null) {
                        respuesta.setId(TO_Respuesta.EXITO);
                        respuesta.setData(tbUsuarioPotencialInspeccionado.getIdCorrUsuarioPotencialInspeccionado().toString());
                        respuesta.setMensaje("USUARIO VMA POTENCIAL INSPECCIONADO ENCONTRADO");
                    }
                    break;
                }
                case 2:
                    TbDesagueIndustrialInspeccion tbDesagueIndustrialInspeccion = this.delegateVMA.buscarInspeccionesDesagueIndustrial(Long.parseLong(numDuplicado));
                    if (tbDesagueIndustrialInspeccion != null) {
                        respuesta.setId(TO_Respuesta.EXITO);
                        respuesta.setData(tbDesagueIndustrialInspeccion.getIdCorrDesagueIndustrialInspeccion().toString());
                        respuesta.setMensaje("TOMA DE MUESTRA UND ENCONTRADA");
                    }
                    break;
                case 3:
                    respuesta.setId(TO_Respuesta.EXITO);
                    respuesta.setMensaje("ASIGNACION DE PLAZO ENCONTRADA");
            }
        } catch (ExceptionComercial e) {
            respuesta.setId(TO_Respuesta.FRACASO);
            respuesta.setMensaje(e.getMessage());
            verlog.warn(e.toString(), e);
        } catch (Exception ex) {
            respuesta.setId(TO_Respuesta.ERROR_EXCEPCION);
            respuesta.setMensaje("EXCEPCI&Oacute;N: " + ex.toString());
            verlog.warn(ex.toString(), ex);
        }
        return JSONSerializer.toJSON(respuesta).toString();
    }

    @RequestMapping(value = "obtenerAnexosDesagueIndustrialVMA.htm")
    public @ResponseBody
    String obtenerAnexosDesagueIndustrialVMA(ModelMap modelo, HttpServletRequest request) {
        TO_Respuesta rpta = new TO_Respuesta();
        try {

            TO_Anexos_VMA tO_Anexos_VMA = this.delegateVMA.obtenerAnexosDesagueIndustrialVMA();
            rpta.setId(TO_Respuesta.EXITO);
            rpta.setMensaje("BÚSQUEDA EXITOSA");
            rpta.setData(JSONSerializer.toJSON(tO_Anexos_VMA).toString());
        } catch (ExceptionComercial ec) {
            rpta.setId(TO_Respuesta.FRACASO);
            rpta.setMensaje(ec.toString());
            verlog.warn("obtenerAnexosDesagueIndustrialVMA.htm --------- " + ec.getMessage(), ec);
        } catch (Exception e) {
            rpta.setId(TO_Respuesta.ERROR_EXCEPCION);
            rpta.setMensaje("EXCEPCI&Oacute;N :" + e.toString());
            rpta.setData("");
            verlog.warn("obtenerAnexosDesagueIndustrialVMA.htm", e);
        }
        return JSONSerializer.toJSON(rpta).toString();
    }

    @RequestMapping(value = "guardarInspeccionDesagueIndustrialNeo.htm")
    public @ResponseBody
    String guardarInspeccionDesagueIndustrialNeo(ModelMap modelo, HttpServletRequest request) {
        TO_Respuesta rpta = new TO_Respuesta();
        try {
            Long idCorrUsuarioPotencialUnd = Util_Request.getLong(request, "idCorrUsuarioPotencialUnd");
            Long numInscripcion = Util_Request.getLong(request, "numInscripcion");
            String idTipoTomaMuestra = Util_Request.getString(request, "idTipoTomaMuestra");
            String laboratorioAcreditado = Util_Request.getString(request, "laboratorioAcreditado");
            String fechaInspeccion = Util_Request.getString(request, "fechaInspeccion");
            String horaInspeccion = Util_Request.getString(request, "horaInspeccion").toUpperCase();
            String fechaComunicacionResultados = Util_Request.getString(request, "fechaComunicacionResultados");
            String numInformeEnsayo = Util_Request.getString(request, "numInformeEnsayo");
            BigDecimal costoInspeccionInopinada = Util_Request.getBigDecimal(request, "costoInspeccionInopinada");
            String anexo1 = Util_Request.getString(request, "anexo1");
            String anexo2 = Util_Request.getString(request, "anexo2");
            Boolean facturarInmediato = Util_Request.getBoolean(request, "facturarInmediato");
            Boolean excedeAnexo1 = Util_Request.getBoolean(request, "excedeAnexo1");
            Boolean excedeAnexo2 = Util_Request.getBoolean(request, "excedeAnexo2");

            String dniOperador = servicioUsuario.getDniUsuario();
            String nombreOperador = this.servicioUsuario.getUsuarioLogueado();
            JSONArray jsonAnexo1 = JSONArray.fromObject(anexo1);
            JSONArray jsonAnexo2 = JSONArray.fromObject(anexo2);
            String mensajeMostrar = "";
            boolean isUpdate = false;
            TbDesagueIndustrialInspeccion tbDesagueIndustrialInspeccion = generandoDesagueIndustrialInspeccionAnexo1(jsonAnexo1);
            tbDesagueIndustrialInspeccion.setDniOperador(dniOperador);
            tbDesagueIndustrialInspeccion.setNombresApellidosOperador(nombreOperador);
            tbDesagueIndustrialInspeccion.setFechaInspeccion(new Fecha(fechaInspeccion).getDate());
            tbDesagueIndustrialInspeccion.setFechaRegistro(Calendar.getInstance().getTime());
            tbDesagueIndustrialInspeccion.setNumInscripcion(numInscripcion);
            tbDesagueIndustrialInspeccion.setHoraInspeccion(Fecha.getTimeFromHourString(horaInspeccion));
            tbDesagueIndustrialInspeccion.setIdTipoTomaMuestraT(idTipoTomaMuestra);
            tbDesagueIndustrialInspeccion.setFecha_comunicacion_resultados(new Fecha(fechaComunicacionResultados).getDate());
            tbDesagueIndustrialInspeccion.setLaboratorioAcreditado(laboratorioAcreditado);
            tbDesagueIndustrialInspeccion.setNumInformeEnsayo(numInformeEnsayo);

            TbDesagueIndustrialInspeccionAnexo02 tbDesagueIndustrialInspeccionAnexo02 = generandoDesagueIndustrialInspeccionAnexo2(jsonAnexo2);
            tbDesagueIndustrialInspeccionAnexo02.setTbDesagueIndustrialInspeccion(tbDesagueIndustrialInspeccion);
            tbDesagueIndustrialInspeccionAnexo02.setCostoInspeccionFacturado(Boolean.FALSE);
            tbDesagueIndustrialInspeccionAnexo02.setCostoInspeccionInopinada(costoInspeccionInopinada);

            TO_Factor_ajuste tO_Factor_ajuste;
            BigDecimal factorAjusteTotal = null;
            BigDecimal factorAjusteDbo = null;
            BigDecimal factorAjusteDqo = null;
            BigDecimal factorAjusteSst = null;
            BigDecimal factorAjusteAyg = null;
            String mensaje = "";
            Long idInspeccion = null;
            Map<Long, Map> mapa = this.delegateVMA.guardarInspeccionDesagueIndustrialNeo(tbDesagueIndustrialInspeccion, tbDesagueIndustrialInspeccionAnexo02, idCorrUsuarioPotencialUnd, facturarInmediato, excedeAnexo1, excedeAnexo2);
            Set<Map.Entry<Long, Map>> entrySet = mapa.entrySet();
            for (Map.Entry<Long, Map> miEntry : entrySet) {
                idInspeccion = miEntry.getKey();
                Set<Map.Entry<TO_Factor_ajuste, String>> entryFactorMensaje = miEntry.getValue().entrySet();
                for (Map.Entry<TO_Factor_ajuste, String> miEntryFactorMensaje : entryFactorMensaje) {
                    tO_Factor_ajuste = miEntryFactorMensaje.getKey();
                    mensaje = miEntryFactorMensaje.getValue();
                    factorAjusteTotal = tO_Factor_ajuste.getFactorAjusteTotal();
                    factorAjusteDbo = tO_Factor_ajuste.getFactorAjusteDbo();
                    factorAjusteDqo = tO_Factor_ajuste.getFactorAjusteDqo();
                    factorAjusteSst = tO_Factor_ajuste.getFactorAjusteSst();
                    factorAjusteAyg = tO_Factor_ajuste.getFactorAjusteAyg();
                }
            }
            JSONObject obj = new JSONObject();
            obj.put("idInspeccion", idInspeccion);
            obj.put("factorAjusteDbo", factorAjusteDbo);
            obj.put("factorAjusteDqo", factorAjusteDqo);
            obj.put("factorAjusteSst", factorAjusteSst);
            obj.put("factorAjusteAyg", factorAjusteAyg);
            obj.put("factorAjuste", factorAjusteTotal);
            if (isUpdate) {
                mensajeMostrar = "LA INSPECCI&Oacute;N N&deg; " + idInspeccion + " SE ACTUALIZ&Oacute; SATISFACTORIAMENTE. CON UN FACTOR DE AJUSTE DE " + factorAjusteTotal + ". ";
            } else {
                mensajeMostrar = "SE REGISTRO EL RESULTADO UND Nro " + idInspeccion + " SATISFACTORIAMENTE. CON UN FACTOR DE AJUSTE DE " + factorAjusteTotal + ". ";
            }
            rpta.setId(TO_Respuesta.EXITO);
            rpta.setMensaje(mensajeMostrar + mensaje);
            rpta.setData(obj.toString());

        } catch (ExceptionUsuario eu) {
            rpta.setId(TO_Respuesta.FRACASO);
            rpta.setMensaje("" + eu.toString());
        } catch (Exception e) {
            rpta.setId(TO_Respuesta.ERROR_EXCEPCION);
            rpta.setMensaje("EXCEPTION: " + e.toString());
            verlog.warn("guardarInspeccionDesagueIndustrialNeo.htm --------", e);
        } finally {
            return JSONSerializer.toJSON(rpta).toString();
        }
    }

    private TbDesagueIndustrialInspeccion generandoDesagueIndustrialInspeccionAnexo1(JSONArray jsonAnexo) throws ExceptionComercial {
        TbDesagueIndustrialInspeccion tbDesagueIndustrialInspeccion = new TbDesagueIndustrialInspeccion();
        for (int i = 0; i < jsonAnexo.size(); i++) {
            JSONObject jSONObject = jsonAnexo.getJSONObject(i);
            String idCorrDesagueIndustrial = jSONObject.getString("id");
            Double valor_double = jSONObject.getDouble("resultado");
            BigDecimal resultado = new BigDecimal(valor_double);
            Parametro param = Parametro.getIdComponenteAnexosVMA(idCorrDesagueIndustrial);
            if (param == null) {
                throw new ExceptionComercial("ANEXO NO ENCONTRADO");
            }
            switch (param) {
                case idAnexo01_DBO:
                    tbDesagueIndustrialInspeccion.setDbo(resultado);
                    break;
                case idAnexo01_DQO:
                    tbDesagueIndustrialInspeccion.setDqo(resultado);
                    break;
                case idAnexo01_SST:
                    tbDesagueIndustrialInspeccion.setSst(resultado);
                    break;
                case idAnexo01_AYG:
                    tbDesagueIndustrialInspeccion.setAyg(resultado);
                    break;
            }
        }
        return tbDesagueIndustrialInspeccion;
    }

    private TbDesagueIndustrialInspeccionAnexo02 generandoDesagueIndustrialInspeccionAnexo2(JSONArray jsonAnexo) throws ExceptionComercial {
        TbDesagueIndustrialInspeccionAnexo02 tbDesagueIndustrialInspeccionAnexo02 = new TbDesagueIndustrialInspeccionAnexo02();
        for (int i = 0; i < jsonAnexo.size(); i++) {
            JSONObject jSONObject = jsonAnexo.getJSONObject(i);
            String idCorrDesagueIndustrial = jSONObject.getString("id");
            Double valor_double = jSONObject.getDouble("resultado");
            BigDecimal resultado = new BigDecimal(valor_double);
            Parametro param = Parametro.getIdComponenteAnexosVMA(idCorrDesagueIndustrial);
            if (param == null) {
                throw new ExceptionComercial("ANEXO NO ENCONTRADO");
            }
            switch (param) {
                case idAnexo02_ALUMINIO:
                    tbDesagueIndustrialInspeccionAnexo02.setAluminio(resultado);
                    break;
                case idAnexo02_ARSENICO:
                    tbDesagueIndustrialInspeccionAnexo02.setArsenico(resultado);
                    break;
                case idAnexo02_BORO:
                    tbDesagueIndustrialInspeccionAnexo02.setBoro(resultado);
                    break;
                case idAnexo02_CADMIO:
                    tbDesagueIndustrialInspeccionAnexo02.setCadmio(resultado);
                    break;
                case idAnexo02_CIANURO:
                    tbDesagueIndustrialInspeccionAnexo02.setCianuro(resultado);
                    break;
                case idAnexo02_COBRE:
                    tbDesagueIndustrialInspeccionAnexo02.setCobre(resultado);
                    break;
                case idAnexo02_CROMO_EXAVALENTE:
                    tbDesagueIndustrialInspeccionAnexo02.setCromoExavalente(resultado);
                    break;
                case idAnexo02_CROMO_TOTAL:
                    tbDesagueIndustrialInspeccionAnexo02.setCromoTotal(resultado);
                    break;
                case idAnexo02_MANGANESO:
                    tbDesagueIndustrialInspeccionAnexo02.setManganeso(resultado);
                    break;
                case idAnexo02_MERCURIO:
                    tbDesagueIndustrialInspeccionAnexo02.setMercurio(resultado);
                    break;
                case idAnexo02_NIQUEL:
                    tbDesagueIndustrialInspeccionAnexo02.setNiquel(resultado);
                    break;
                case idAnexo02_PLOMO:
                    tbDesagueIndustrialInspeccionAnexo02.setPlomo(resultado);
                    break;
                case idAnexo02_SULFATOS:
                    tbDesagueIndustrialInspeccionAnexo02.setSulfatos(resultado);
                    break;
                case idAnexo02_SULFUROS:
                    tbDesagueIndustrialInspeccionAnexo02.setSulfuros(resultado);
                    break;
                case idAnexo02_ZINC:
                    tbDesagueIndustrialInspeccionAnexo02.setZinc(resultado);
                    break;
                case idAnexo02_NITROGENO_MONIACAL:
                    tbDesagueIndustrialInspeccionAnexo02.setNitrogenoAmoniacal(resultado);
                    break;
                case idAnexo02_POTENCIAL_DE_HIDROGENO:
                    tbDesagueIndustrialInspeccionAnexo02.setPh(resultado);
                    break;
                case idAnexo02_SOLIDOS_SEDIMENTABLES:
                    tbDesagueIndustrialInspeccionAnexo02.setSolidosSedimentables(resultado);
                    break;
                case idAnexo02_TEMPERATURA:
                    tbDesagueIndustrialInspeccionAnexo02.setTemperatura(resultado);
                    break;
            }
        }
        return tbDesagueIndustrialInspeccionAnexo02;
    }

    @RequestMapping(value = "obtenerHistoricoInspeccionesDesagueIndustrial.htm")
    public @ResponseBody
    String obtenerHistoricoInspeccionesDesagueIndustrial(ModelMap modelo, HttpServletRequest request) {
        TO_Respuesta rpta = new TO_Respuesta();
        try {
            Long idCorrUsuarioPotencial = Util_Request.getLong(request, "idCorrUsuarioPotencial");
            TO_UsuarioPotencialVerificacionVMA tbUsuarioPotencialUnd = this.delegateVMA.verificarUsuarioPotencialVMA(idCorrUsuarioPotencial);
            Parametro param = Parametro.getTipoEstadoUsuarioPotencialVMA(String.valueOf(tbUsuarioPotencialUnd.getIdEstadoUsuarioVma()));
            if (param == null) {
                throw new ExceptionComercial("ESTADO DE USUARIO POTENCIAL VMA NO ENCONTRADO");
            }
            tbUsuarioPotencialUnd.setListaTODesagueIndustrialInspeccion(this.delegateVMA.buscarInspeccionesDesagueIndustrialxSuministro(tbUsuarioPotencialUnd.getNumInscripcion()));
            rpta.setId(TO_Respuesta.EXITO);
            rpta.setMensaje("BÚSQUEDA EXITOSA");
            rpta.setData(JSONSerializer.toJSON(tbUsuarioPotencialUnd).toString());
        } catch (ExceptionComercial ec) {
            rpta.setId(TO_Respuesta.FRACASO);
            rpta.setMensaje(ec.toString());
            verlog.warn("obtenerHistoricoInspeccionesDesagueIndustrial.htm --------- " + ec.getMessage(), ec);
        } catch (Exception e) {
            rpta.setId(TO_Respuesta.ERROR_EXCEPCION);
            rpta.setMensaje("EXCEPCI&Oacute;N :" + e.toString());
            rpta.setData("");
            verlog.warn("obtenerHistoricoInspeccionesDesagueIndustrial.htm", e);
        }
        return JSONSerializer.toJSON(rpta).toString();
    }

    @RequestMapping(value = "actualizarEstadoSubirArchivosInspeccionesDesagueIndustrial.htm")
    public @ResponseBody
    String actualizarEstadoSubirArchivosInspeccionesDesagueIndustrial(ModelMap modelo, HttpServletRequest request) {
        TO_Respuesta rpta = new TO_Respuesta();
        try {
            String dataInspecciones = Util_Request.getString(request, "dataInspecciones");
            JSONArray jsonDataInspecciones = JSONArray.fromObject(dataInspecciones);
            List<TO_TransferDesagueIndustrial> listaTO_TransferDesagueIndustrial = new ArrayList<TO_TransferDesagueIndustrial>();
            for (int i = 0; i < jsonDataInspecciones.size(); i++) {
                JSONObject jsonDataInspeccion = jsonDataInspecciones.getJSONObject(i);
                Long idCorrDesagueIndustrialInspeccion = jsonDataInspeccion.getLong("idCorrDesagueIndustrialInspeccion");
                boolean facturar = jsonDataInspeccion.getBoolean("facturar");
                TO_TransferDesagueIndustrial tO_TransferDesagueIndustrial = new TO_TransferDesagueIndustrial();
                tO_TransferDesagueIndustrial.setIdCorrDesagueIndustrialInspeccion(idCorrDesagueIndustrialInspeccion);
                tO_TransferDesagueIndustrial.setFacturar(facturar);
                if (jsonDataInspeccion.getString("archivo") != null && !jsonDataInspeccion.getString("archivo").isEmpty()) {
                    JSONObject jsonArchivo = JSONObject.fromObject(jsonDataInspeccion.getString("archivo"));
                    String archivoBase64Aux = jsonArchivo.getString("archivoBase64");
                    String nombreArchivo = jsonArchivo.getString("nombreArchivo");
                    String extension = jsonArchivo.getString("extension");
                    String contentType = jsonArchivo.getString("contentType");
                    tO_TransferDesagueIndustrial.setMultiPartFile(Utiles_Varios.obteniendoMultipartFile(archivoBase64Aux, nombreArchivo, extension, contentType));
                }
                listaTO_TransferDesagueIndustrial.add(tO_TransferDesagueIndustrial);
            }
            String mensajeMostrar = this.delegateVMA.actualizarEstadoSubirArchivosInspeccionesDesagueIndustrial(listaTO_TransferDesagueIndustrial);
            rpta.setId(TO_Respuesta.EXITO);
            rpta.setMensaje(mensajeMostrar);

        } catch (ExceptionUsuario eu) {
            rpta.setId(TO_Respuesta.FRACASO);
            rpta.setMensaje("" + eu.toString());
        } catch (Exception e) {
            rpta.setId(TO_Respuesta.ERROR_EXCEPCION);
            rpta.setMensaje("EXCEPTION: " + e.toString());
            verlog.warn("actualizarEstadoSubirArchivosInspeccionesDesagueIndustrial.htm --------", e);
        } finally {
            return JSONSerializer.toJSON(rpta).toString();
        }
    }

    @RequestMapping(value = "imprimirRegistroResultadosTomaMuestraUnd.htm")
    public @ResponseBody
    String imprimirRegistroResultadosTomaMuestraUnd(ModelMap modelo, HttpServletRequest request, HttpServletResponse response) throws Exception {
        long id_corr_desague_industrial_inspeccion = Util_Request.getLong(request, "id_corr_desague_industrial_inspeccion");
        boolean duplicado = (request.getParameter("duplicado") == null) ? false : Util_Request.getBoolean(request, "duplicado");
        String mensaje = "";
        if (duplicado) {
            mensaje = "DUPLICADO ";
        }
        Map parametros = new HashMap();
        try {
            parametros.put("id_corr_desague_industrial_inspeccion", id_corr_desague_industrial_inspeccion);
            parametros.put("duplicado", duplicado);
            parametros.put("SUBREPORT_DIR", helper.Utiles_Recursos.getSUBREPORT_DIR());
        } catch (Exception ex) {
            verlog.warn("imprimirRegistroResultadosTomaMuestraUnd.htm", ex);
        }
        visualizarReporteWeb("pdf", parametros, "Rep_Vma_formato_resultado_toma_muestra_und", request, response, "RESULTADO TOMA DE MUESTRA UND Nro :" + id_corr_desague_industrial_inspeccion);
        return "#";
    }

    @RequestMapping(value = "obtenerHistoricoInspeccionesUnd.htm")
    public @ResponseBody
    String obtenerHistoricoInspeccionesUnd(ModelMap modelo, HttpServletRequest request) {
        TO_Respuesta rpta = new TO_Respuesta();
        try {
            Long numInscripcion = Util_Request.getLong(request, "numInscripcion");

            TO_HistoricoInspeccionesUnd toHistoricoInspeccionesUnd = this.delegateVMA.buscarInspeccionesUNDxSuministro(numInscripcion);
            rpta.setId(TO_Respuesta.EXITO);
            rpta.setMensaje("BÚSQUEDA EXITOSA");
            rpta.setData(JSONSerializer.toJSON(toHistoricoInspeccionesUnd).toString());
        } catch (ExceptionComercial ec) {
            rpta.setId(TO_Respuesta.FRACASO);
            rpta.setMensaje(ec.toString());
            verlog.warn("------------------obtenerHistoricoInspeccionesDesagueIndustrial.htm --------- " + ec.getMessage(), ec);
        } catch (Exception e) {
            rpta.setId(TO_Respuesta.ERROR_EXCEPCION);
            rpta.setMensaje("EXCEPCI&Oacute;N :" + e.toString());
            rpta.setData("");
            verlog.warn("obtenerHistoricoInspeccionesDesagueIndustrial.htm", e);
        }
        return JSONSerializer.toJSON(rpta).toString();
    }

    @RequestMapping(value = "registrarAsignacionPlazoUnd.htm")
    public @ResponseBody
    String registrarAsignacionPlazoUnd(ModelMap modelo, HttpServletRequest request) {
        TO_Respuesta rpta = new TO_Respuesta();
        try {
            TO_Usuario_Potencial_Asignacion_Plazos ap = new TO_Usuario_Potencial_Asignacion_Plazos();
            Long idCorrUsuarioPotencialVMA = Util_Request.getLong(request, "idCorrUsuarioPotencialUnd");
            String idTipoControl = Util_Request.getString(request, "idTipoControl");
            Date fechaNotificacion = Util_Request.getDate(request, "fechaNotificacion");
            Date fechaPlazoMaximoNotificacion = Util_Request.getDate(request, "fechaPlazoMaximoNotificacion");
            String numCarta = Util_Request.getString(request, "numCarta");
            String archivoCarta = Util_Request.getString(request, "archivoCarta");
            Boolean flagEntregaDocumentos = Util_Request.getBoolean(request, "flagEntregaDocumentos");
            String archivoEntregado = Util_Request.getString(request, "archivoEntregado");
            String idEstadoSituacional = Util_Request.getString(request, "idEstadoSituacional");
            String archivoActa = Util_Request.getString(request, "archivoActa");
            String observacion = Util_Request.getString(request, "observacion");
            //obteniendo primer archivo
            JSONObject jsonArchivo1 = JSONObject.fromObject(archivoCarta);
            String archivoBase64Aux1 = jsonArchivo1.getString("archivoBase64");
            String nombreArchivo1 = jsonArchivo1.getString("nombreArchivo");
            String extension1 = jsonArchivo1.getString("extension");
            String contentType1 = jsonArchivo1.getString("contentType");
            //obteniendo segundo archivo
            if (flagEntregaDocumentos) {
                JSONObject jsonArchivo2 = JSONObject.fromObject(archivoEntregado);
                String archivoBase64Aux2 = jsonArchivo2.getString("archivoBase64");
                String nombreArchivo2 = jsonArchivo2.getString("nombreArchivo");
                String extension2 = jsonArchivo2.getString("extension");
                String contentType2 = jsonArchivo2.getString("contentType");
                ap.setMultiPartFileAdjunto(Utiles_Varios.obteniendoMultipartFile(archivoBase64Aux2, nombreArchivo2, extension2, contentType2));
            }
            //obteniendo tercer archivo
            if (Parametro.idTipoControlObstaculizacion.getVal().equals(idTipoControl)) {
                JSONObject jsonArchivo3 = JSONObject.fromObject(archivoActa);
                String archivoBase64Aux3 = jsonArchivo3.getString("archivoBase64");
                String nombreArchivo3 = jsonArchivo3.getString("nombreArchivo");
                String extension3 = jsonArchivo3.getString("extension");
                String contentType3 = jsonArchivo3.getString("contentType");
                ap.setMultiPartFileActa(Utiles_Varios.obteniendoMultipartFile(archivoBase64Aux3, nombreArchivo3, extension3, contentType3));
            }
            //------
            ap.setIdCorrUsuarioPotencialVMA(idCorrUsuarioPotencialVMA);
            ap.setIdTipoControlT(idTipoControl);
            ap.setNumCarta(numCarta);
            ap.setMultiPartFileCarta(Utiles_Varios.obteniendoMultipartFile(archivoBase64Aux1, nombreArchivo1, extension1, contentType1));
            ap.setFechaNotificacion(fechaNotificacion);
            ap.setFechaPlazoMaximoNotificacion(fechaPlazoMaximoNotificacion);
            ap.setFlagEntregoDocumentos(flagEntregaDocumentos);
            ap.setIdEstadoSituacional(idEstadoSituacional);
            ap.setObservacion(observacion);
            System.out.println("============================>>>>>>>"+idTipoControl);
            Long idAmplicacion = this.delegateVMA.registrarAsignacionPlazoUnd(ap);
            rpta.setId(TO_Respuesta.EXITO);
            rpta.setMensaje("SE REGISTRÓ LA AMPLIACIÓN DE PLAZO Nro " + idAmplicacion);
            rpta.setData(idAmplicacion + "");
        } catch (ExceptionComercial e) {
            rpta.setId(TO_Respuesta.FRACASO);
            rpta.setMensaje(e.toString());
        } catch (Exception e) {
            verlog.warn("EXCEPTION", e);
            rpta.setId(TO_Respuesta.ERROR_EXCEPCION);
            rpta.setMensaje("EXCEPTION:" + e.toString());
        }
        return JSONSerializer.toJSON(rpta).toString();
    }

    @RequestMapping(value = "obtenerFechaDiasHabiles.htm")
    public @ResponseBody
    String obtenerFechaDiasHabiles(ModelMap modelo, HttpServletRequest request) {
        TO_Respuesta rpta = new TO_Respuesta();
        try {
            TO_Usuario_Potencial_Asignacion_Plazos ap = new TO_Usuario_Potencial_Asignacion_Plazos();
            Date fechaNotificacion = Util_Request.getDate(request, "fechaNotificacion");
            Integer dias = Util_Request.getInt(request, "dias");
            System.out.println(fechaNotificacion+"----------------"+dias);
            Date fecha = this.delegateVMA.obtenerFechaDiasHabiles(fechaNotificacion, dias);
            rpta.setId(TO_Respuesta.EXITO);
            rpta.setMensaje("SE OBTUVO CORRECTAMENTE EL PLAZO MÁXIMO " + fecha);
            rpta.setData(new Fecha(fecha, Fecha.DATE_FORMAT_DEFAULT).getFecha());
        } catch (ExceptionComercial e) {
            rpta.setId(TO_Respuesta.FRACASO);
            rpta.setMensaje(e.toString());
        } catch (Exception e) {
            verlog.warn("EXCEPTION", e);
            rpta.setId(TO_Respuesta.ERROR_EXCEPCION);
            rpta.setMensaje("EXCEPTION:" + e.toString());
        }
        return JSONSerializer.toJSON(rpta).toString();
    }

    @RequestMapping(value = "imprimirAsignacionPlazoUnd.htm")
    public @ResponseBody
    String imprimirAsignacionPlazoUnd(ModelMap modelo, HttpServletRequest request, HttpServletResponse response) throws Exception {
        Long id_corr_ampliacion_plazo = Util_Request.getLong(request, "id_corr_asignacion_plazo");
        Map parametros = new HashMap();
        try {
            parametros.put("id_corr_asignacion_plazo", id_corr_ampliacion_plazo);
            parametros.put("SUBREPORT_DIR", helper.Utiles_Recursos.getSUBREPORT_DIR());
        } catch (Exception ex) {
            verlog.warn("imprimirAmpliacionPlazoUnd.htm", ex);
        }
        visualizarReporteWeb("pdf", parametros, "Rep_vma_formato_asignacion_plazos", request, response, "ASIGNACION DE PLAZOS Nro :" + id_corr_ampliacion_plazo);
        return "#";
    }

    @RequestMapping(value = "obtenerUndAPControlDocumentacion.htm")
    public @ResponseBody
    String obtenerUndAPControlDocumentacion(ModelMap modelo, HttpServletRequest request) {
        TO_Respuesta rpta = new TO_Respuesta();
        try {
            Long idCorrUsuarioPotencia = Util_Request.getLong(request, "idCorrUsuarioPotencial");
            TO_UsuarioPotencialVerificacionVMA controlDocumentacion = this.delegateVMA.obtenerUndAPControlDocumentacion(idCorrUsuarioPotencia);
            rpta.setId(TO_Respuesta.EXITO);
            rpta.setMensaje("BÚSQUEDA EXITOSA");
            rpta.setData(JSONSerializer.toJSON(controlDocumentacion).toString());
        } catch (ExceptionComercial ec) {
            rpta.setId(TO_Respuesta.FRACASO);
            rpta.setMensaje(ec.toString());
            verlog.warn("------------------obtenerUndAPControlDocumentacion.htm --------- " + ec.getMessage(), ec);
        } catch (Exception e) {
            rpta.setId(TO_Respuesta.ERROR_EXCEPCION);
            rpta.setMensaje("EXCEPCI&Oacute;N :" + e.toString());
            rpta.setData("");
            verlog.warn("obtenerUndAPControlDocumentacion.htm", e);
        }
        return JSONSerializer.toJSON(rpta).toString();
    }

    @RequestMapping(value = "buscarAsignacionPlazoUnd.htm")
    public @ResponseBody
    String buscarAsignacionPlazoUnd(ModelMap modelo, HttpServletRequest request) {
        TO_Respuesta rpta = new TO_Respuesta();
        try {
            Long numAsignacionPlazo = Util_Request.getLong(request, "numAsignacionPlazo");
            TO_Usuario_Potencial_Asignacion_Plazos upap = this.delegateVMA.buscarAsignacionPlazoUnd(numAsignacionPlazo);
            System.out.println("''''''''''''''''''''''''''" + upap.getFechaNotificacion());
            rpta.setId(TO_Respuesta.EXITO);
            rpta.setMensaje("BÚSQUEDA EXITOSA");
            rpta.setData(JSONSerializer.toJSON(upap).toString());
        } catch (ExceptionComercial ec) {
            rpta.setId(TO_Respuesta.FRACASO);
            rpta.setMensaje(ec.toString());
            verlog.warn("------------------buscarAsignacionPlazoUnd.htm --------- " + ec.getMessage(), ec);
        } catch (Exception e) {
            rpta.setId(TO_Respuesta.ERROR_EXCEPCION);
            rpta.setMensaje("EXCEPCI&Oacute;N :" + e.toString());
            rpta.setData("");
            verlog.warn("buscarAsignacionPlazoUnd.htm", e);
        }
        return JSONSerializer.toJSON(rpta).toString();
    }

    @RequestMapping(value = "ampliarPlazoUnd.htm")
    public @ResponseBody
    String ampliarPlazoUnd(ModelMap modelo, HttpServletRequest request) {
        TO_Respuesta rpta = new TO_Respuesta();
        try {
            Long numAsignacionPlazo = Util_Request.getLong(request, "id_corr_ampliacion_plazo_und");
            Date fecha_ampliacion = Util_Request.getDate(request, "fecha_ampliacion");
            String observacion_autorizacion = Util_Request.getString(request, "observacion_autorizacion");
            String mensaje = this.delegateVMA.ampliarPlazoUnd(numAsignacionPlazo, fecha_ampliacion, observacion_autorizacion);
            rpta.setId(TO_Respuesta.EXITO);
            rpta.setMensaje(mensaje);
        } catch (ExceptionComercial ec) {
            rpta.setId(TO_Respuesta.FRACASO);
            rpta.setMensaje(ec.toString());
            verlog.warn("------------------buscarAsignacionPlazoUnd.htm --------- " + ec.getMessage(), ec);
        } catch (Exception e) {
            rpta.setId(TO_Respuesta.ERROR_EXCEPCION);
            rpta.setMensaje("EXCEPCI&Oacute;N :" + e.toString());
            rpta.setData("");
            verlog.warn("buscarAsignacionPlazoUnd.htm", e);
        }
        return JSONSerializer.toJSON(rpta).toString();
    }

    @RequestMapping(value = "imprimirCartasVma.htm")
    public @ResponseBody
    String imprimirCartasVma(ModelMap modelo, HttpServletRequest request, HttpServletResponse response) throws Exception {
        long numSuministro = Util_Request.getLong(request, "numInscripcion");
        Integer opcion = Util_Request.getInt(request, "opcion");
        String mensaje = "";
        Map parametros = new HashMap();
        try {
            parametros.put("numInscripcion", numSuministro);
            parametros.put("SUBREPORT_DIR", helper.Utiles_Recursos.getSUBREPORT_DIR());
        } catch (Exception ex) {
            verlog.warn("imprimirInspeccionUnd.htm", ex);
        }
        switch (opcion) {
            case 1:
                visualizarReporteWebPorTipoDoc("docx", parametros, "Rep_Vma_carta0001", request, response, "CARTA IMPRESA PARA EL SUMINISTROS :" + numSuministro);
                break;
            case 2:
                visualizarReporteWebPorTipoDoc("docx", parametros, "Rep_Vma_carta0002", request, response, "CARTA ACTUALIZACIÓN REGISTRO UND DEL SUMINISTRO :" + numSuministro);
                break;
            case 3:
                visualizarReporteWebPorTipoDoc("docx", parametros, "Rep_Vma_carta0003", request, response, "CARTA CIERRE DE LOS SERVICIOS POR MANTENER EXCESO VMA ANEXO Nro 2 DEL SUMINISTRO :" + numSuministro);
                break;
            case 4:
                visualizarReporteWebPorTipoDoc("docx", parametros, "Rep_Vma_carta0004", request, response, "CARTA INSCRIPCIÓN REGISTRO UND DEL SUMINISTRO :" + numSuministro);
                break;
            case 5:
                visualizarReporteWebPorTipoDoc("docx", parametros, "Rep_Vma_carta0005", request, response, "CARTA OTORGAMIENTO PLAZO DE AMPLIACIÓN ADECUACIÓN DEL SUMINISTRO :" + numSuministro);
                break;
            case 6:
                visualizarReporteWebPorTipoDoc("docx", parametros, "Rep_Vma_carta0006", request, response, "CARTA RECORDATORIO ADECUACIÓN VMA-UND ANEXO Nro02 DEL SUMINISTRO :" + numSuministro);
                break;
            case 7:
                visualizarReporteWebPorTipoDoc("pdf", parametros, "Rep_Vma_carta0007", request, response, "CARTA RESULTADOS MONITOREO VMA-UND EXCEDE ANEXO Nro01 Y Nro02 DEL SUMINISTRO :" + numSuministro);
                break;
        }

        return "#";
    }

    @RequestMapping(value = "verificarCartaUsuarioUnd.htm")
    public @ResponseBody
    String verificarCartaUsuarioUnd(ModelMap modelo, HttpServletRequest request) {
        TO_Respuesta rpta = new TO_Respuesta();
        long numSuministro = Util_Request.getLong(request, "numInscripcion");
        Integer opcion = Util_Request.getInt(request, "opcion");
        try {
            Boolean upap = this.delegateVMA.verificarCartaUsuarioUnd(numSuministro, opcion);
            System.out.println("''''''''''''''''''''''''''" + upap);
            rpta.setId(TO_Respuesta.EXITO);
            rpta.setMensaje("BÚSQUEDA EXITOSA");
            rpta.setData(upap.toString());
        } catch (ExceptionComercial ec) {
            rpta.setId(TO_Respuesta.FRACASO);
            rpta.setMensaje(ec.toString());
            verlog.warn("------------------buscarAsignacionPlazoUnd.htm --------- " + ec.getMessage(), ec);
        } catch (Exception e) {
            rpta.setId(TO_Respuesta.ERROR_EXCEPCION);
            rpta.setMensaje("EXCEPCI&Oacute;N :" + e.toString());
            rpta.setData("");
            verlog.warn("buscarAsignacionPlazoUnd.htm", e);
        }
        return JSONSerializer.toJSON(rpta).toString();
    }

    public void visualizarReporteWebPorTipoDoc(String tipo, Map parametros, String nomReporte, HttpServletRequest req, HttpServletResponse res, String fileName) {
        try {
            String name = (fileName != null && fileName != "") ? fileName : "reporte";
            this.generarReporteWeb(tipo, parametros, nomReporte + ".jasper", req, res, name);
        } catch (Exception ex) {
        }
    }

    @RequestMapping(value = "verificarUsuarioUndCorteReapertura.htm")
    public @ResponseBody
    String verificarUsuarioUndCorteReapertura(ModelMap modelo, HttpServletRequest request) {
        TO_Respuesta rpta = new TO_Respuesta();
        Long idCorrUsuarioPotencial = Util_Request.getLong(request, "idCorrUsuarioPotencial");
        String tipoAccion = Util_Request.getString(request, "tipoControl");
        Integer opcion = Util_Request.getInt(request, "opcion");
        try {
            TableBeanBinding_UndCorteReaperturaVMA data = this.delegateVMA.verificarUsuarierificaroUndCorteReapertura(idCorrUsuarioPotencial, tipoAccion);
            rpta.setId(TO_Respuesta.EXITO);
            rpta.setMensaje("BÚSQUEDA EXITOSA");
            rpta.setData(JSONSerializer.toJSON(data).toString());
        } catch (ExceptionComercial ec) {
            rpta.setId(TO_Respuesta.FRACASO);
            rpta.setMensaje(ec.toString());
            verlog.warn("------------------buscarAsignacionPlazoUnd.htm --------- " + ec.getMessage(), ec);
        } catch (Exception e) {
            rpta.setId(TO_Respuesta.ERROR_EXCEPCION);
            rpta.setMensaje("EXCEPCI&Oacute;N :" + e.toString());
            rpta.setData("");
            verlog.warn("buscarAsignacionPlazoUnd.htm", e);
        }
        return JSONSerializer.toJSON(rpta).toString();
    }

    @RequestMapping(value = "cierreReaperturaDeServiciosVMA.htm")
    public @ResponseBody
    String cierreReaperturaDeServiciosVMA(ModelMap modelo, HttpServletRequest request) {
        TO_Respuesta respuesta = new TO_Respuesta();
        try {
            Long numInscripcion = Util_Request.getLong(request, "numInscripcion");
            Long idCorrUsuarioPotencialUnd =Util_Request.getLong(request, "idCorrUsuarioPotencialUnd");
            Boolean isAccionDrastica = Util_Request.getBoolean(request, "isAccionDrastica");
            String observacion = Util_Request.getStringUpper(request, "observacion");
            String idTipoControlVMA = Util_Request.getStringUpper(request, "idTipoControlVMA");
            String idTipoServicio = Util_Request.getStringUpper(request, "idTipoServicio");
            Integer tipoAccionPorVMA = Util_Request.getInt(request,"tipoAccion");
            boolean esReapertura = false;
            boolean esLevantamiento = false;
            if(tipoAccionPorVMA.equals(Parametro.idTipoAccionPorVMA_REAPERTURA.getInt())) {
                esReapertura = true;
                
            } else if(tipoAccionPorVMA.equals(Parametro.idTipoAccionPorVMA_LEVANTAMIENTO.getInt())) {
                esLevantamiento = true;
            }

            String idUsuarioRegistro = this.servicioUsuario.getDniUsuario();
            TbSuministro tbSuministro = this.delegateCatastro.buscarSuministro_E(numInscripcion);
            if (tbSuministro == null) {
                throw new ExceptionComercial("SUMINISTRO NO ENCONTRADO");
            }
            List<ObjetoRegistrarAccion> listaObjetoRegistrarAccion = new ArrayList<ObjetoRegistrarAccion>();
            String idTipoService = Parametro.IdTipoServiceT_EPSGRAU_VMA.getVal();
            int codAreaEjecutar = Parametro.IdAreaCas_Cobranza.getInt();
            Boolean flagConCargo = Boolean.TRUE;
            TbPeriodo tbPeriodo = delegateMedicion.obtenerPeriodoActual();
            int codTipoAccion = -1;
            Date fechaActual = Calendar.getInstance().getTime();
            Parametro parametroTipoServicio = Parametro.getTipoServicio(idTipoServicio);
            if (parametroTipoServicio == null) {
                throw new ExceptionComercial("SERVICIO NO ENCONTRADO");
            }
            switch (parametroTipoServicio) {
                case IdTipoServicioT_AGUA_Y_DESAGUE:
                    codTipoAccion = this.obteniendoCodAccionTipoServicioAgua(esReapertura, isAccionDrastica, idTipoControlVMA, esLevantamiento);
                    listaObjetoRegistrarAccion.add(this.obtenerObjetoRegistrarAccion(tbSuministro, fechaActual, idUsuarioRegistro, observacion, tbPeriodo, idTipoService, flagConCargo, codAreaEjecutar, codTipoAccion, idTipoControlVMA));
                    codTipoAccion = this.obteniendoCodAccionTipoServicioDesague(esReapertura, idTipoControlVMA, esLevantamiento);
                    listaObjetoRegistrarAccion.add(this.obtenerObjetoRegistrarAccion(tbSuministro, fechaActual, idUsuarioRegistro, observacion, tbPeriodo, idTipoService, flagConCargo, codAreaEjecutar, codTipoAccion, idTipoControlVMA));
                    break;
                case IdTipoServicioT_AGUA:
                    codTipoAccion = this.obteniendoCodAccionTipoServicioAgua(esReapertura, isAccionDrastica, idTipoControlVMA, esLevantamiento);
                    listaObjetoRegistrarAccion.add(this.obtenerObjetoRegistrarAccion(tbSuministro, fechaActual, idUsuarioRegistro, observacion, tbPeriodo, idTipoService, flagConCargo, codAreaEjecutar, codTipoAccion, idTipoControlVMA));
                    break;
                case IdTipoServicioT_DESAGUE:
                    codTipoAccion = this.obteniendoCodAccionTipoServicioDesague(esReapertura, idTipoControlVMA, esLevantamiento);
                    listaObjetoRegistrarAccion.add(this.obtenerObjetoRegistrarAccion(tbSuministro, fechaActual, idUsuarioRegistro, observacion, tbPeriodo, idTipoService, flagConCargo, codAreaEjecutar, codTipoAccion, idTipoControlVMA));
                    break;
            }
            boolean registraCierreReaperturaDeServiciosVMA = this.delegateVMA.registraCierreReaperturaDeServiciosVMA(listaObjetoRegistrarAccion, idCorrUsuarioPotencialUnd);
            if (registraCierreReaperturaDeServiciosVMA) {
                respuesta.setId(TO_Respuesta.EXITO);
                respuesta.setMensaje("SE GUARD&Oacute; ACCI&Oacute;N SATISFACTORIAMENTE");
            } else {
                respuesta.setId(TO_Respuesta.FRACASO);
                respuesta.setMensaje("LA OCURRENCIA NO SE PUDO REGISTRAR");
            } 
        } catch (ExceptionComercial ec) {
            respuesta.setId(TO_Respuesta.FRACASO);
            respuesta.setMensaje(ec.toString());
        } catch (Exception e) {
            e.printStackTrace();
            respuesta.setId(TO_Respuesta.ERROR_EXCEPCION);
            respuesta.setMensaje("EXCEPCI&;OacuteN :" + e.toString());
        }
        return JSONSerializer.toJSON(respuesta).toString();
    }

    private ObjetoRegistrarAccion obtenerObjetoRegistrarAccion(TbSuministro tbSuministro, Date fechaActual, String idUsuarioRegistro, String observacion, TbPeriodo tbPeriodo, String idTipoService, Boolean flagConCargo, int codAreaEjecutar, int codTipoAccion, String idTipoControlVMA) throws Exception {
        TbAccion tbAccion = new TbAccion();
        tbAccion.setFechaRegistro(fechaActual);
        tbAccion.setIdProvincia(tbSuministro.getIdProvincia());
        tbAccion.setIdDistrito(tbSuministro.getIdDistrito());
        tbAccion.setIdCiclo(tbSuministro.getTbCiclo().getTbCicloPK().getIdCiclo());
        tbAccion.setIdUsuario(idUsuarioRegistro);
        tbAccion.setObservacion(observacion);

        tbAccion.setIdPeriodoAnio(tbPeriodo.getTbPeriodoPK().getIdPeriodoAnio());
        tbAccion.setIdPeriodoMes(tbPeriodo.getTbPeriodoPK().getIdPeriodoMes());
        tbAccion.setFlagPorOcurrencia(Boolean.TRUE);
        tbAccion.setIdTipoServiceT(idTipoService);
        tbAccion.setFlagConCargo(flagConCargo);
        tbAccion.setTipoControl(idTipoControlVMA);

        TbAccionCliente tbAccionCliente = new TbAccionCliente();
        tbAccionCliente.setTbSuministro(tbSuministro);
        tbAccionCliente.setDireccion(tbSuministro.getDireccionPredio());
        tbAccionCliente.setNombreCliente(tbSuministro.getNombreTitularSuministro());
        tbAccionCliente.setTbAccion(tbAccion);

        TbTipoClasificacionAccionArea tbTipoClasificacionAccionArea = this.delegateCAS.getTipoAccionBySistemaIndividuales(codAreaEjecutar, codTipoAccion);

        ObjetoRegistrarAccion objetoRegistrarAccion = new ObjetoRegistrarAccion();
        objetoRegistrarAccion.setTbAccion(tbAccion);
        objetoRegistrarAccion.setTbAccionCliente(tbAccionCliente);
        objetoRegistrarAccion.setTbTipoClasificacionAccionArea(tbTipoClasificacionAccionArea);
        return objetoRegistrarAccion;
    }

    private int obteniendoCodAccionTipoServicioAgua(boolean esReapertura, Boolean isAccionDrastica, String idTipoControlVMA, boolean esLevantamiento) throws ExceptionComercial {
        int codTipoAccion = -1;
        Parametro parametroTipoControlPlazoUND = Parametro.getTipoControlPlazoUND(idTipoControlVMA);
        if (parametroTipoControlPlazoUND == null) {
            throw new ExceptionComercial("TIPO DE CONTROL DE PLAZO UND VMA NO ENCONTRADO");
        }
        switch (parametroTipoControlPlazoUND) {
            case idTipoControlDocumentacion:
                if (esReapertura) {
                    if (isAccionDrastica) {
                        codTipoAccion = Parametro.IdTipoAccion_ReaperturaMedioMetroPorControlDocumentacionVMA.getInt();
                    }
                    codTipoAccion = Parametro.IdTipoAccion_ReaperturaSimpleAguaPorControlDocumentacionVMA.getInt();
                } else if(esLevantamiento) {
                    codTipoAccion = Parametro.IdTipoAccion_LevantamientoConexionAguaVMA.getInt();
                } else if (isAccionDrastica) {
                    codTipoAccion = Parametro.IdTipoAccion_CierreMedioMetroPorControlDocumentacionVMA.getInt();
                } else {
                    codTipoAccion = Parametro.IdTipoAccion_CierreSimpleAguaPorControlDocumentacionVMA.getInt();
                }
                break;
            case idTipoControlAdecuacion:
                if (esReapertura) {
                    if (isAccionDrastica) {
                        codTipoAccion = Parametro.IdTipoAccion_ReaperturaMedioMetroPorAdecuacionVMA.getInt();
                    }
                    codTipoAccion = Parametro.IdTipoAccion_ReaperturaSimpleAguaPorAdecuacionVMA.getInt();
                } else if(esLevantamiento) {
                    codTipoAccion = Parametro.IdTipoAccion_LevantamientoConexionAguaVMA.getInt();
                } else if (isAccionDrastica) {
                    codTipoAccion = Parametro.IdTipoAccion_CierreMedioMetroPorExcesoVMA.getInt();
                } else {
                    codTipoAccion = Parametro.IdTipoAccion_CierreSimpleAguaPorExcesoVMA.getInt();
                }
                break;
            case idTipoControlObstaculizacion:
                if (esReapertura) {
                    if (isAccionDrastica) {
                        codTipoAccion = Parametro.IdTipoAccion_ReaperturaMedioMetroPorConfirmacionMuestroInopinadoVMA.getInt();
                    }
                    codTipoAccion = Parametro.IdTipoAccion_ReaperturaSimpleAguaPorConfirmacionMuestroInopinadoVMA.getInt();
                } else if(esLevantamiento) {
                    codTipoAccion = Parametro.IdTipoAccion_LevantamientoConexionAguaVMA.getInt();
                } else if (isAccionDrastica) {
                    codTipoAccion = Parametro.IdTipoAccion_CierreMedioMetroPorOposicionMuestroInopinadoVMA.getInt();
                } else {
                    codTipoAccion = Parametro.IdTipoAccion_CierreSimpleAguaPorOposicionMuestroInopinadoVMA.getInt();
                }
                break;
        }
        return codTipoAccion;
    }

    private int obteniendoCodAccionTipoServicioDesague(Boolean esReapertura, String idTipoControlVMA, boolean esLevantamiento) throws ExceptionComercial {
        int codTipoAccion = -1;
        Parametro parametroTipoControlPlazoUND = Parametro.getTipoControlPlazoUND(idTipoControlVMA);
        if (parametroTipoControlPlazoUND == null) {
            throw new ExceptionComercial("TIPO DE CONTROL DE PLAZO UND VMA NO ENCONTRADO");
        }
        switch (parametroTipoControlPlazoUND) {
            case idTipoControlDocumentacion:
                if (esReapertura) {
                    codTipoAccion = Parametro.IdTipoAccion_ReaperturaServicioAlcantarilladoPorControlDocumentacionVMA.getInt();
                } else if(esLevantamiento) {
                    codTipoAccion = Parametro.IdTipoAccion_LevantamientoConexionDesagueVMA.getInt();
                } else {
                    codTipoAccion = Parametro.IdTipoAccion_CierreServicioAlcantarilladoPorControlDocumentacionVMA.getInt();
                }
                break;
            case idTipoControlAdecuacion:
                if (esReapertura) {
                    codTipoAccion = Parametro.IdTipoAccion_ReaperturaServicioAlcantarilladoAdecuacionVMA.getInt();
                } else if(esLevantamiento) {
                    codTipoAccion = Parametro.IdTipoAccion_LevantamientoConexionDesagueVMA.getInt();
                } else {
                    codTipoAccion = Parametro.IdTipoAccion_CierreServicioAlcantarilladoExcesoVMA.getInt();
                }
                break;
            case idTipoControlObstaculizacion:
                if (esReapertura) {
                    codTipoAccion = Parametro.IdTipoAccion_ReaperturaServicioAlcantarilladoConfirmacionMuestreoInopinadoVMA.getInt();
                } else if(esLevantamiento) {
                    codTipoAccion = Parametro.IdTipoAccion_LevantamientoConexionDesagueVMA.getInt();
                } else {
                    codTipoAccion = Parametro.IdTipoAccion_CierreServicioAlcantarilladoOposicionMuestreoInopinadoVMA.getInt();
                }
                break;
        }
        return codTipoAccion;
    }
    
    public String obtenerFechaSegunFechaBaseYDiasHabiles(HttpServletRequest request) {
        TO_Respuesta rpta = new TO_Respuesta();
        try {
            Date fechaBase = Util_Request.getDate(request, "fechaBase");
            Integer dias = Util_Request.getInt(request, "dias");
            Date fecha = this.delegateVMA.obtenerFechaDiasHabiles(fechaBase, dias);
            rpta.setId(TO_Respuesta.EXITO);
            rpta.setMensaje("SE OBTUVO CORRECTAMENTE LA NUEVA FECHA SEGÚN LOS DÍAS: " + fecha);
            rpta.setData(new Fecha(fecha, Fecha.DATE_FORMAT_DEFAULT).getFecha());
        } catch (ExceptionComercial e) {
            rpta.setId(TO_Respuesta.FRACASO);
            rpta.setMensaje(e.toString());
        } catch (Exception e) {
            verlog.warn("EXCEPTION", e);
            rpta.setId(TO_Respuesta.ERROR_EXCEPCION);
            rpta.setMensaje("EXCEPTION:" + e.toString());
        }
        return JSONSerializer.toJSON(rpta).toString();
    }
}
