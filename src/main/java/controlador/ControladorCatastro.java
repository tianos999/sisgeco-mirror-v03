/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package controlador;

import catastro.delegate.DelegateCatastro;
import catastro.recurso.Carta;
import catastro.recurso.ObjetoListaAfectados;
import catastro.recurso.ObjetoRSMP;
import catastro.recurso.ObjetoRSUF;
import catastro.recurso.ObjetoRegistrarPredio;
import catastro.recurso.ObjetoRptaCambioCodigoCatastralMasivo;
import catastro.recurso.RespuestaRegistrarSuministro;
import comercial.entity.TbCategoria;
import comercial.entity.TbCiclo;
import comercial.entity.TbCicloPK;
import comercial.entity.TbCiiu;
import comercial.entity.TbCliente;
import comercial.entity.TbClienteDireccion;
import comercial.entity.TbClienteOficinaVirtual;
import comercial.entity.TbClientePK;
import comercial.entity.TbClienteRucEstablecimiento;
import comercial.entity.TbConceptos;
import comercial.entity.TbConexionAgua;
import comercial.entity.TbConexionDesague;
import comercial.entity.TbConsumoEps;
import comercial.entity.TbContratoSuministro;
import comercial.entity.TbContratoSuministroPendiente;
import comercial.entity.TbConveniosSuministro;
import comercial.entity.TbDesagueIndustrialInspeccion;
import comercial.entity.TbDesagueIndustrialInspeccionAnexo02;
import comercial.entity.TbDescuentoPlanilla;
import comercial.entity.TbDistrito;
import comercial.entity.TbDistritoPK;
import comercial.entity.TbFactibilidad;
import comercial.entity.TbFactibilidadAguasResiduales;
import comercial.entity.TbFactibilidadCroquis;
import comercial.entity.TbFactibilidadDatosTecnicos;
import comercial.entity.TbFactibilidadEspeciales;
import comercial.entity.TbFactibilidadMat;
import comercial.entity.TbFactibilidadPredio;
import comercial.entity.TbFactibilidadUu;
import comercial.entity.TbGrupo;
import comercial.entity.TbManzana;
import comercial.entity.TbManzanaPK;
import comercial.entity.TbMaterialConexion;
import comercial.entity.TbObjetoTipo;
import comercial.entity.TbOficioRpta;
import comercial.entity.TbPredio;
import comercial.entity.TbPredioComplementario;
import comercial.entity.TbPredioDireccion;
import comercial.entity.TbPredioTitular;
import comercial.entity.TbProvincia;
import comercial.entity.TbProyectoConexiones;
import comercial.entity.TbReciboFacturacion;
import comercial.entity.TbRecuperoDirecto;
import comercial.entity.TbRecuperoDirectoHecho;
import comercial.entity.TbRutaLectura;
import comercial.entity.TbRutaReparto;
import comercial.entity.TbSectorAgua;
import comercial.entity.TbSectorAguaPK;
import comercial.entity.TbSectorCalidadAgua;
import comercial.entity.TbSectorComercial;
import comercial.entity.TbSectorComercialPK;
import comercial.entity.TbSectorDesague;
import comercial.entity.TbSectorDesaguePK;
import comercial.entity.TbSectorOperacional;
import comercial.entity.TbSecuenciaLectura;
import comercial.entity.TbSecuenciaReparto;
import comercial.entity.TbSecuenciaRepartoPK;
import comercial.entity.TbSeguimientoSolicitudServicio;
import comercial.entity.TbServicio;
import comercial.entity.TbSolicitudDatosComplementarios;
import comercial.entity.TbSolicitudDatosComplementariosPK;
import comercial.entity.TbSolicitudServicio;
import comercial.entity.TbSuministro;
import comercial.entity.TbSuministroSubsidiado;
import comercial.entity.TbSuministroTitular;
import comercial.entity.TbSustentoCambio;
import comercial.entity.TbUnidadUso;
import comercial.entity.TbUnidadUsoCliente;
import comercial.entity.TbUnidadUsoNombreComercial;
import comercial.entity.TbVia;
import comercial.entity.TbZona;
import comercial.helper.Parametro;
import controlador.remoting.ControladorSOA;
import controlmedidores.delegate.GestionDelegate;
import exceptions.ExceptionAdministrarFactibilidad;
import exceptions.ExceptionAdministrarPredio;
import exceptions.ExceptionAdministrarSuministro;
import exceptions.ExceptionComercial;
import exceptions.ExceptionUsuario;
import helper.Fecha;
import helper.Funciones;
import helper.JSON_Util;
import helper.Literales;
import helper.OrdenaListas;
import helper.Util_Request;
import helper.Utiles_Convert_Entidad_TO;
import helper.Utiles_Varios;
import helperWeb.HelperCadenas;
import helperWeb.NombreTabla;
import static helpers.Parametros.mes;
import java.io.File;
import java.io.FileInputStream;
import java.math.BigDecimal;
import java.math.BigInteger;
import java.sql.SQLException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Map.Entry;
import java.util.Set;
import jakarta.annotation.PostConstruct;
import jakarta.persistence.NoResultException;
import jakarta.servlet.ServletOutputStream;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import mac.delegate.DelegateMAC;
import medicion.delegate.DelegateMedicion;
import net.sf.jasperreports.engine.JRExporter;
import net.sf.jasperreports.engine.JRExporterParameter;
import net.sf.jasperreports.engine.JasperPrint;
import net.sf.jasperreports.engine.export.JRCsvExporter;
import net.sf.jasperreports.engine.export.JRCsvExporterParameter;
import net.sf.jasperreports.engine.export.JRHtmlExporter;
import net.sf.jasperreports.engine.export.JRPdfExporter;
import net.sf.jasperreports.engine.export.JRXlsExporter;
import net.sf.jasperreports.engine.export.JRXlsExporterParameter;
import net.sf.jasperreports.engine.export.ooxml.JRDocxExporter;
import net.sf.json.JSON;
import net.sf.json.JSONArray;
import net.sf.json.JSONObject;
import net.sf.json.JSONSerializer;
import net.sf.json.JsonConfig;
import net.sf.json.processors.DefaultDefaultValueProcessor;
import org.hibernate.HibernateException;
import org.hibernate.exception.ConstraintViolationException;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.ModelMap;
import org.springframework.web.bind.ServletRequestBindingException;
import org.springframework.web.bind.ServletRequestUtils;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;
import pojo.BeanSectoresComerciales;
import pojo.ConexionesAgua;
import pojo.DataSuministroEmpadronamientoCliente;
import pojo.DataUsuariosEmpresa;
import pojo.DatosReclamoRegistrarSuministro;
import pojo.DatosSuministroRegistrarSuministro;
import pojo.ObjetoRegistrarFactibilidad;
import pojo.SolicitudAtencion;
import pojo.SolicitudSuministro;
import pojo.Suministro;
import pojo.SuministroConexiones;
import pojo.SuministroPadreConHIjos;
import pojo.SuministroSecuenciaRutasLecturas;
import pojo.SuministroUnidadesUso;
import pojo.TableBeanBinding_Cliente;
import pojo.TableBeanBinding_ClienteDireccion;
import pojo.TableBeanBinding_SecuenciaReparto;
import pojo.ca_FactibilidadToPredio;
import pojo.ca_Suministros_Secuenciar_x_Grupo;
import pojo.ca_TableBeanBinding_Documento_Esc;
import pojo.ca_TableBeanBinding_ManzanasBySectorComercial;
import pojo.ca_TableBeanBinding_PredioPorSuministro;
import pojo.ca_TableBeanBinding_Predio_lote;
import pojo.ca_TableBeanBinding_SolicitudesPendientes;
import pojo.ca_TableBeanBinding_Suministros_Hijos;
import pojo.ca_TableBeanBinding_Suministros_x_CodCastastral;
import pojo.ca_TableBeanBinding_UnidadUso_Suministro;
import pojo.ca_TableBeanBinding_ViasByProvinciaDistrito;
import pojo.ca_TableBeanBinding_ZonasByProvinciaDistrito;
import pojo.ca_TableBinding_SuministroPorPredio;
import pojo.mac_TableBeanBinding_buscarSuministro_Avanzada;
import pojo.med_TableBeanBinding_HistoricoConsumoPeriodo;
import recaudacion.delegate.DelegateRecaudacion;
import seguridad.servicios.ServicioUsuario;
import servicio.ServicioDescObjetoTipo;
import servicio.ServicioFiltroListas;
import servicio.ServicioListas;
import servicio.ServicioParametros;
import to.TO_AdministrarSuministro;
import to.TO_BeneficiarioProyectoConexiones;
import to.TO_Ciclos;
import to.TO_Cliente;
import to.TO_Cliente_Nombre_Direccion;
import to.TO_Consulta;
import to.TO_DatosGuardarSuministro;
import to.TO_DatosSuministro;
import to.TO_Direccion;
import to.TO_Factibilidad;
import to.TO_FactibilidadPredio;
import to.TO_FichaCatastral;
import to.TO_FichaCatastralCliente;
import to.TO_FichaCatastralPredio;
import to.TO_FichaCatastralSuministro;
import to.TO_Medidor;
import to.TO_ObjetoTipo;
import to.TO_Predio;
import to.TO_ProyectoConexiones;
import to.TO_RecorridoSolicitud;
import to.TO_Respuesta;
import to.TO_SectorComercial;
import to.TO_SecuenciarSuministro_x_Grupo;
import pojo.DataSuministroFactibilidad;
import pojo.DatosEmpadronamientoCliente;
import pojo.DatosClienteOficinaVirtual;
import to.TO_SuministroCiclos;
import to.TO_SuministroFichaCatastral;
import to.TO_SuministroGrupo;
import to.TO_SuministroHeader;
import to.TO_SuministroSubsidiado;
import to.TO_TableBeanBinding_Cliente_UnidadUso;
import to.TO_TableBeanBinding_FactibilidadOficioRpta;
import to.TO_UnidadUso;

/**
 *
 * @author USUARIO
 */
@Controller
@RequestMapping("/seguridadComercial")
public class ControladorCatastro {

    private ServicioListas servicioListas1;
    private DelegateCatastro delegateCatastro;
    private GestionDelegate delegateCM;
    private String origenDocAdjuntos;
    private ServicioDescObjetoTipo servicioDescObjetoTipo;
    private DelegateMAC delegateMAC;
    private DelegateMedicion delegateMedicion;
    private ServicioFiltroListas servicioFiltroListas;
    @Autowired
    private ServicioUsuario servicioUsuario;
    private DelegateRecaudacion delegateRecaudacion;
    private ServicioParametros servicioParametros;
    @Autowired
    private ControladorLibre controladorLibre;
    private static Logger verlog = LoggerFactory.getLogger(ControladorCatastro.class);

    public ControladorCatastro() {
        String s = "";

    }

    public ServicioParametros getServicioParametros() {
        return servicioParametros;
    }

    public void setServicioParametros(ServicioParametros servicioParametros) {
        this.servicioParametros = servicioParametros;
    }

    public DelegateMedicion getDelegateMedicion() {
        return delegateMedicion;
    }

    public void setDelegateMedicion(DelegateMedicion delegateMedicion) {
        this.delegateMedicion = delegateMedicion;
    }

    public void setServicioFiltroListas(ServicioFiltroListas servicioFiltroListas) {
        this.servicioFiltroListas = servicioFiltroListas;
    }

    public ServicioFiltroListas getServicioFiltroListas() {
        return servicioFiltroListas;
    }

    public ServicioDescObjetoTipo getServicioDescObjetoTipo() {
        return servicioDescObjetoTipo;
    }

    public void setServicioDescObjetoTipo(ServicioDescObjetoTipo servicioDescObjetoTipo) {
        this.servicioDescObjetoTipo = servicioDescObjetoTipo;
    }

    public void setDelegateCatastro(DelegateCatastro delegateCatastro) {
        this.delegateCatastro = delegateCatastro;
    }

    public DelegateCatastro getDelegateCatastro() {
        return delegateCatastro;
    }

    public ServicioListas getServicioListas1() {
        return servicioListas1;
    }

    public void setServicioListas1(ServicioListas servicioListas1) {
        this.servicioListas1 = servicioListas1;
    }

    public GestionDelegate getDelegateCM() {
        return delegateCM;
    }

    public void setDelegateCM(GestionDelegate delegateCM) {
        this.delegateCM = delegateCM;
    }

    public void setOrigenDocAdjuntos(String origenDocAdjuntos) {
        this.origenDocAdjuntos = origenDocAdjuntos;
    }

    public String getOrigenDocAdjuntos() {
        return origenDocAdjuntos;
    }

    public DelegateMAC getDelegateMAC() {
        return delegateMAC;
    }

    public void setDelegateMAC(DelegateMAC delegateMAC) {
        this.delegateMAC = delegateMAC;
    }

    public DelegateRecaudacion getDelegateRecaudacion() {
        return delegateRecaudacion;
    }

    public void setDelegateRecaudacion(DelegateRecaudacion delegateRecaudacion) {
        this.delegateRecaudacion = delegateRecaudacion;
    }

    @RequestMapping(value = "buscarClientes.htm")
    public @ResponseBody
    String buscarClientes(HttpServletRequest request) throws Exception {
        List<TbCliente> listaCliente = null;
        TO_Respuesta respuesta = new TO_Respuesta();
        JSONArray jsonArray = new JSONArray();
        String valor = request.getParameter("valor_cliente").trim();
        String tipoDoc = request.getParameter("tipoDoc_cliente").trim();
        int op = Integer.parseInt(request.getParameter("op_cliente").trim());
        try {
            switch (op) {
                case 1: {
                    listaCliente = delegateCatastro.buscarClientes("", tipoDoc, valor);
                    break;
                }
                case 2: {
                    listaCliente = delegateCatastro.buscarClientes(valor, "", "");
                    break;
                }
            }
            if (listaCliente != null) {
                if (!listaCliente.isEmpty()) {
                    for (int i = 0; i < listaCliente.size(); i++) {
                        TO_Cliente to_cliente = new TO_Cliente();
                        to_cliente.setTbClientePK(listaCliente.get(i).getTbClientePK());
                        to_cliente.setApellidoMaterno(listaCliente.get(i).getApellidoMaterno());
                        to_cliente.setApellidoPaterno(listaCliente.get(i).getApellidoPaterno());
                        to_cliente.setNombreCliente(listaCliente.get(i).getNombreCliente());
                        int provincia = listaCliente.get(i).getTbClienteDireccion().getIdProvincia();
                        int distrito = listaCliente.get(i).getTbClienteDireccion().getIdDistrito();
                        to_cliente.setIdProvincia(provincia);
                        to_cliente.setIdDistrito(distrito);
                        TO_Direccion direccion = new TO_Direccion();
                        TbProvincia tbProvincia = servicioListas1.buscarProvincia(provincia);
                        TbDistrito tbDistrito = servicioListas1.buscarDistrito(provincia, distrito);
                        if (tbProvincia != null) {
                            direccion.setDescProvincia(tbProvincia.getDescripcionProvincia());
                        }
                        if (tbDistrito != null) {
                            direccion.setDescDistrito(tbDistrito.getDescripcionDistrito());
                        }
                        to_cliente.setTo_ClienteDireccion(direccion);
                        if (listaCliente.get(i).getTbClienteDireccion() != null) {
                            to_cliente.setDireccion(listaCliente.get(i).getTbClienteDireccion().getDireccion());
                        }
                        jsonArray.add(to_cliente);
                    }
                    respuesta.setId(TO_Respuesta.EXITO);
                    respuesta.setMensaje(listaCliente.size() + " CLIENTE(S)  ENCONTRADO(S)");
                    respuesta.setData(JSONSerializer.toJSON(jsonArray).toString());
                } else {
                    respuesta.setId(TO_Respuesta.FRACASO);
                    respuesta.setMensaje("CLIENTE NO ENCONTRADO");
                }
            } else {
                respuesta.setId(TO_Respuesta.FRACASO);
                respuesta.setMensaje("CLIENTE NO ENCONTRADO");
            }

        } catch (Exception e) {
            respuesta.setId(TO_Respuesta.ERROR_EXCEPCION);
            respuesta.setMensaje("EXCEPCI&Oacute;N: " + e.toString());
            verlog.warn(e.toString(), e);
        }
        return JSONSerializer.toJSON(respuesta).toString();
    }

    @RequestMapping(value = "buscar_ClienteADDU_Cat.htm")
    public @ResponseBody
    String buscar_ClienteADDU_Cat(HttpServletRequest request) throws Exception {
        TO_Respuesta respuesta = new TO_Respuesta();
        try {
            String idCliente = request.getParameter("idCliente").trim();
            String tipoDoc = request.getParameter("tipoDoc").trim();
            List<TO_Consulta> parametros = new ArrayList<TO_Consulta>();
            parametros.add(new TO_Consulta(Parametro.IdTipoDocumentoT_DNI.toString(), tipoDoc));
            parametros.add(new TO_Consulta(Parametro.IdTipoDocumentoT_RUC.toString(), idCliente));
            String nombre = delegateCatastro.buscarnombre_Cliente(parametros); //buscarnombre_Cliente(parametros);
            if (nombre != null) {
                JSONObject obj = new JSONObject();
                obj.put("nombre", nombre);
                respuesta.setId(TO_Respuesta.EXITO);
                respuesta.setMensaje("CLIENTE ENCONTRADO");
                respuesta.setData(JSONSerializer.toJSON(obj).toString());
            } else {
                respuesta.setId(TO_Respuesta.FRACASO);
                respuesta.setMensaje("CLIENTE NO EXISTE");
            }
        } catch (Exception e) {
            respuesta.setId(TO_Respuesta.ERROR_EXCEPCION);
            respuesta.setMensaje("EXCEPCI&Oacute;N: " + e.toString());
        }
        return JSONSerializer.toJSON(respuesta).toString();
    }

    @RequestMapping(value = "guardarCliente.htm")
    public @ResponseBody
    String guardarCliente(HttpServletRequest request) {
        boolean estCliente;
        TO_Respuesta respuesta = new TO_Respuesta();
        try {
            String idCliente = Util_Request.getStringUpper(request, "idCliente");
            String tipoDoc = Util_Request.getStringUpper(request, "tipoDoc");
            boolean isNuevo = Util_Request.getBoolean(request, "isNuevo");
            TbCliente tbCliente;
            TbClienteDireccion tbClienteDireccion;

            if (isNuevo) {
                tbCliente = new TbCliente(new TbClientePK(tipoDoc, idCliente));
                tbClienteDireccion = new TbClienteDireccion();
            } else {
                tbCliente = delegateCatastro.buscarCliente(new TbClientePK(tipoDoc, idCliente));
                tbClienteDireccion = tbCliente.getTbClienteDireccion();
            }

            tbCliente.setNombreCliente(Util_Request.getStringUpper(request, "nombres"));
            tbCliente.setApellidoPaterno(Util_Request.getStringUpper(request, "apPaterno"));
            tbCliente.setApellidoMaterno(Util_Request.getStringUpper(request, "apMaterno"));
            tbCliente.setTelefonoCliente(Util_Request.getString(request, "telefono"));
            tbCliente.setCelularCliente(Util_Request.getString(request, "celular"));
            tbCliente.setEmailCliente(Util_Request.getString(request, "email"));
            tbCliente.setFlagDescuentoPlanilla(Util_Request.getBoolean(request, "flagDesctPlani"));
            tbCliente.setRecibirEnCorreo(Util_Request.getBoolean(request, "flagReciMail"));
            tbCliente.setObservacion(Util_Request.getString(request, "observacion"));

            tbClienteDireccion.setIdProvincia(Util_Request.getInt(request, "idProvincia"));
            tbClienteDireccion.setIdDistrito(Util_Request.getInt(request, "idDistrito"));
            tbClienteDireccion.setNumZona(Util_Request.getInt(request, "numZona"));
            tbClienteDireccion.setNumVia(Util_Request.getInt(request, "numVia"));
            tbClienteDireccion.setNroMunicipal(Util_Request.getStringUpper(request, "numMunicipal"));
            tbClienteDireccion.setLote(Util_Request.getStringUpper(request, "lote"));
            tbClienteDireccion.setManzana(Util_Request.getStringUpper(request, "manzana"));
            tbClienteDireccion.setNroDepartamento(Util_Request.getStringUpper(request, "nroDepartamento"));
            tbClienteDireccion.setDireccion(Util_Request.getStringUpper(request, "direccion"));
            tbClienteDireccion.setReferencia(Util_Request.getStringUpper(request, "referencia"));

            if (isNuevo) estCliente = delegateCatastro.registrarCliente(tbCliente, tbClienteDireccion, null);
            else estCliente = delegateCatastro.actualizarCliente(tbCliente, tbClienteDireccion, null);
            
            if (estCliente) {
                respuesta.setId(TO_Respuesta.EXITO);
                respuesta.setMensaje("EL CLIENTE  SE GUARD&Oacute; SATISFACTORIAMENTE");
            } else {
                respuesta.setId(TO_Respuesta.FRACASO);
                respuesta.setMensaje("EL CLIENTE NO HA SIDO GUARDADO");
            }
        } catch (Exception e) {
            respuesta.setId(TO_Respuesta.ERROR_EXCEPCION);
            respuesta.setMensaje("EXCEPCI&Oacute;N: " + e.toString());
        } finally {
            return JSONSerializer.toJSON(respuesta).toString();
        }
    }

    @RequestMapping(value = "buscarContratoRegSuministro.htm")
    public @ResponseBody
    String buscarContratoRegSuministro(ModelMap modelo, HttpServletRequest request) throws ServletRequestBindingException {
        TO_Respuesta respuesta = new TO_Respuesta();
        int numContrato = Util_Request.getInt(request, "numContrato");
        int tipoSuministro = Util_Request.getInt(request, "tipoSuministro");
        try {
            TO_SuministroHeader to_SuministroHeader = delegateCatastro.buscarContrato_Suministro(numContrato, tipoSuministro);
            if (to_SuministroHeader != null) {
                respuesta.setId(TO_Respuesta.EXITO);
                respuesta.setMensaje("NUM. CONTRATO ENCONTRADO");
                respuesta.setData(JSONSerializer.toJSON(to_SuministroHeader).toString());
            } else {
                respuesta.setId(TO_Respuesta.FRACASO);
                respuesta.setMensaje("NUM. CONTRATO NO ENCONTRADO");
            }
        } catch (ExceptionUsuario ex) {
            respuesta.setId(TO_Respuesta.FRACASO);
            respuesta.setMensaje(ex.toString());
        } catch (ExceptionComercial ec) {
            respuesta.setId(TO_Respuesta.FRACASO);
            respuesta.setMensaje(ec.toString());
            verlog.warn("buscarContratoRegSuministro.htm --------- " + ec.getMessage(), ec);
        } catch (Exception ex) {
            verlog.warn(ex.toString(), ex);
            respuesta.setId(TO_Respuesta.ERROR_EXCEPCION);
            respuesta.setMensaje("EXCEPCI&Oacute;N: " + ex.toString());
        }
        return JSONSerializer.toJSON(respuesta).toString();
    }

    @RequestMapping(value = "guardarSuministroUF.htm")
    public @ResponseBody
    String guardarSuministroUF(ModelMap modelo, HttpServletRequest request) {
        TO_Respuesta respuesta = new TO_Respuesta();
        try {
            ObjetoRSUF objetoRSUF = new ObjetoRSUF();
            Integer numContr = Util_Request.getInt(request, "numContr");
            Integer opDireccionReparto = Util_Request.getInt(request, "opDireccionReparto");
            Boolean solicitudServ = Util_Request.getBoolean(request, "solicitudServ");
            TbConexionAgua tbConexionAgua;
            TbConexionDesague tbConexionDesague;
            List<TbUnidadUsoCliente> unidadUsoClientes;
            JSONArray arrayUnidUso;

            String conexionAgua = request.getParameter("objConexionAgua");
            tbConexionAgua = obtenerConexionAgua(conexionAgua);
            String conexionDesague = request.getParameter("objConexionDesague");
            tbConexionDesague = obtenerConexionDesague(conexionDesague);

            JSONObject objTitularDireccion = JSONObject.fromObject(request.getParameter("objTitularDireccion"));
            TbClienteDireccion tbClienteDireccion = (TbClienteDireccion) JSONObject.toBean(objTitularDireccion, TbClienteDireccion.class);
            Funciones.aNullString(tbClienteDireccion, true);

            arrayUnidUso = JSONArray.fromObject(request.getParameter("arrayUnidUso"));
            List<TbUnidadUso> unidadUsos = obtenerUnidadesDeUso(arrayUnidUso);
            unidadUsoClientes = obtenerUnidadDeUsoCliente(arrayUnidUso, unidadUsos);

            objetoRSUF.setTbConexionAgua(tbConexionAgua);
            objetoRSUF.setTbConexionDesague(tbConexionDesague);
            objetoRSUF.setNumContrato(numContr);
            objetoRSUF.setOpDireccionReparto(opDireccionReparto);
            objetoRSUF.setSolicitudServ(solicitudServ);
            objetoRSUF.setTbClienteDireccion(tbClienteDireccion);
            objetoRSUF.setUnidadUsoClientes(unidadUsoClientes);
            objetoRSUF.setUnidadUsos(unidadUsos);

            RespuestaRegistrarSuministro registrarSuministroUF = delegateCatastro.registrarSuministroUF(objetoRSUF);
            if (registrarSuministroUF != null) {
                respuesta.setData(JSONSerializer.toJSON(registrarSuministroUF).toString());
                respuesta.setId(TO_Respuesta.EXITO);
                respuesta.setMensaje(registrarSuministroUF.getMensaje());
            } else {
                respuesta.setId(TO_Respuesta.FRACASO);
                respuesta.setMensaje("NO SE HA GUARDAO SUMINISTRO");
            }
        } catch (RuntimeException re) {
            verlog.warn("guardarSuministroUF.htm", re);
            respuesta.setId(TO_Respuesta.EXITO);
            respuesta.setMensaje(re.toString());
        }
        return JSONSerializer.toJSON(respuesta).toString();
    }

    @RequestMapping(value = "guardarSuministroMP.htm")
    public @ResponseBody
    String guardarSuministroMP(ModelMap modelo, HttpServletRequest request) {
        TO_Respuesta respuesta = new TO_Respuesta();
        try {
            ObjetoRSMP objetoRSMP = new ObjetoRSMP();
            Integer numContr = Util_Request.getInt(request, "numContr");
            Integer opDireccionReparto = Util_Request.getInt(request, "opDireccionReparto");
            Boolean solicitudServ = Util_Request.getBoolean(request, "solicitudServ");
            TbConexionAgua tbConexionAgua = null;
            TbConexionDesague tbConexionDesague = null;

            String conexionAgua = request.getParameter("objConexionAgua");
            tbConexionAgua = obtenerConexionAgua(conexionAgua);
            String conexionDesague = request.getParameter("objConexionDesague");
            tbConexionDesague = obtenerConexionDesague(conexionDesague);

            JSONObject objTitularDireccion = JSONObject.fromObject(request.getParameter("objTitularDireccion"));
            TbClienteDireccion tbClienteDireccion = (TbClienteDireccion) JSONObject.toBean(objTitularDireccion, TbClienteDireccion.class);
            Funciones.aNullString(tbClienteDireccion, true);

            objetoRSMP.setTbConexionAgua(tbConexionAgua);
            objetoRSMP.setTbConexionDesague(tbConexionDesague);
            objetoRSMP.setNumContrato(numContr);
            objetoRSMP.setOpDireccionReparto(opDireccionReparto);
            objetoRSMP.setSolicitudServ(solicitudServ);
            objetoRSMP.setTbClienteDireccion(tbClienteDireccion);

            RespuestaRegistrarSuministro registrarSuministroUF = delegateCatastro.registrarSuministroMP(objetoRSMP);
            if (registrarSuministroUF != null) {
                respuesta.setData(JSONSerializer.toJSON(registrarSuministroUF).toString());
                respuesta.setId(TO_Respuesta.EXITO);
                respuesta.setMensaje(registrarSuministroUF.getMensaje());
            } else {
                respuesta.setId(TO_Respuesta.FRACASO);
                respuesta.setMensaje("NO SE HA GUARDAO SUMINISTRO");
            }
        } catch (RuntimeException re) {
            verlog.warn("guardarSuministroUF.htm", re);
            respuesta.setId(TO_Respuesta.EXITO);
            respuesta.setMensaje(re.toString());
        } finally {
            return JSONSerializer.toJSON(respuesta).toString();
        }
    }

    private TbConexionAgua obtenerConexionAgua(String conexionAgua) {
        TbConexionAgua tbConexionAgua = null;
        if (conexionAgua != null) {
            JSONObject objConexionAgua = JSONObject.fromObject(conexionAgua);
            if (!objConexionAgua.isEmpty()) {
                tbConexionAgua = (TbConexionAgua) JSONObject.toBean(objConexionAgua, TbConexionAgua.class);
                tbConexionAgua.setTbSectorAgua(new TbSectorAgua(objConexionAgua.getInt("tipoSecAgua"), 0, 0));
                Funciones.aNullString(tbConexionAgua, true);
            }
        }
        return tbConexionAgua;
    }

    private TbConexionDesague obtenerConexionDesague(String conexionDesague) {
        TbConexionDesague tbConexionDesague = null;
        if (conexionDesague != null) {
            JSONObject objConexionDesague = JSONObject.fromObject(conexionDesague);
            if (!objConexionDesague.isEmpty()) {
                tbConexionDesague = (TbConexionDesague) JSONObject.toBean(objConexionDesague, TbConexionDesague.class);
                tbConexionDesague.setTbSectorDesague(new TbSectorDesague(objConexionDesague.getInt("tipoSecDes"), 0, 0));
                Funciones.aNullString(tbConexionDesague, true);
            }
        }
        return tbConexionDesague;
    }

    private List<TbUnidadUsoCliente> obtenerUnidadDeUsoCliente(JSONArray arrayUnidUso, List<TbUnidadUso> unidadUsos) {
        List<TbUnidadUsoCliente> list = new ArrayList<TbUnidadUsoCliente>();
        if (arrayUnidUso != null) {
            for (int i = 0; i < arrayUnidUso.size(); i++) {
                TbCliente tbCliente = null;
                TbUnidadUsoCliente tbUnidadUsoCliente = new TbUnidadUsoCliente();
                TbClienteDireccion tbClienteDireccionUU = new TbClienteDireccion();
                TbUnidadUso tbUnidUso = unidadUsos.get(i);

                JSONObject objUnidUso = arrayUnidUso.getJSONObject(i);
                JSONObject objUnidUsoClienteDir = JSONObject.fromObject(objUnidUso.get("objClienteDirUnidUso"));
                JSONObject objUnidUsoCliente = JSONObject.fromObject(objUnidUso.get("objClienteUnidUso"));

                tbClienteDireccionUU = (TbClienteDireccion) JSONObject.toBean(objUnidUsoClienteDir, TbClienteDireccion.class);
                Funciones.aNullString(tbClienteDireccionUU, true);

                tbCliente = (TbCliente) JSONObject.toBean(objUnidUsoCliente, TbCliente.class);
                tbCliente.setTbClienteDireccion(tbClienteDireccionUU);
                tbCliente.setFlagDescuentoPlanilla(Boolean.FALSE);
                tbCliente.setRecibirEnCorreo(Boolean.FALSE);
                Funciones.aNullString(tbCliente, true);

                tbUnidadUsoCliente.setTbCliente(tbCliente);
                tbUnidadUsoCliente.setFechaAlta(Calendar.getInstance().getTime());
                tbUnidadUsoCliente.setHabilitado(Boolean.TRUE);
                tbUnidadUsoCliente.setTbUnidadUso(tbUnidUso);

                list.add(tbUnidadUsoCliente);
            }
        }
        return list;
    }

    private List<TbUnidadUso> obtenerUnidadesDeUso(JSONArray arrayUnidUso) {
        List<TbUnidadUso> list = new ArrayList<TbUnidadUso>();
        if (arrayUnidUso != null) {
            for (int i = 0; i < arrayUnidUso.size(); i++) {
                TbUnidadUso tbUnidUso = new TbUnidadUso();
                JSONObject objUnidUso = arrayUnidUso.getJSONObject(i);
                String idCIIU = objUnidUso.getString("idCIIU");
                int numHabitantes = objUnidUso.getInt("numHabitantes");
                double prorrateo = objUnidUso.getDouble("prorrateo");
                String idTipoConsumo = objUnidUso.getString("idTipoConsumo");
                long idCategoria = objUnidUso.getLong("idCategoria");
                tbUnidUso.setIdCiiuT(idCIIU);
                tbUnidUso.setNumHabitantes(numHabitantes);
                tbUnidUso.setProrrateo(prorrateo);
                tbUnidUso.setIdTipoConsumoT(idTipoConsumo);
                tbUnidUso.setTbCategoria(new TbCategoria(idCategoria));
                tbUnidUso.setVigente(Boolean.TRUE);
                Funciones.aNullString(tbUnidUso, true);
                list.add(tbUnidUso);
            }
        }
        return list;
    }

    @RequestMapping(value = "guardarSuministro.htm")
    public @ResponseBody
    String guardarSuministro(ModelMap modelo, HttpServletRequest request) {
        TO_Respuesta respuesta = new TO_Respuesta();
        try {
            TO_DatosGuardarSuministro to_datosGuardarSuministro = new TO_DatosGuardarSuministro();
            Integer numContr = Util_Request.getInt(request, "numContr");
            Long numPredio = Util_Request.getLong(request, "numPredio");
            int solicitudServ = (request.getParameter("solicitudServ") != null) ? Util_Request.getInt(request, "solicitudServ") : 0;
            int opDireccionReparto = (request.getParameter("opDireccionReparto") != null) ? Util_Request.getInt(request, "opDireccionReparto") : 0;

            String tipoSuministro = Util_Request.getString(request, "tipoSuministro");
            Long numInscripcionPadre = (request.getParameter("numInscripcionPadre") != null) ? Util_Request.getLong(request, "numInscripcionPadre") : null;
            String tipoResponsable = Util_Request.getString(request, "tipoResponsable");
            Integer idCiclo = Util_Request.getInt(request, "idCiclo");

            int idCorrRutaLectura = Util_Request.getInt(request, "idCorrRutaLectura");
            int idCorrRutaReparto = Util_Request.getInt(request, "idCorrRutaReparto");
            String observacionRutaLectura = Util_Request.getString(request, "observacionRutaLectura");
            String observacionRutaReparto = Util_Request.getString(request, "observacionRutaReparto");
            Boolean secuenciarLecturaAutomatico = Util_Request.getBoolean(request, "secuenciarLecturaAutomatico");
            Boolean secuenciarRepartoAutomatico = Util_Request.getBoolean(request, "secuenciarRepartoAutomatico");

            to_datosGuardarSuministro.setSecuenciarLecturaAutomatico(secuenciarLecturaAutomatico);
            to_datosGuardarSuministro.setSecuenciarRepartoAutomatico(secuenciarRepartoAutomatico);
            if (!secuenciarLecturaAutomatico) {
                int numSecuenciaLectura = Util_Request.getInt(request, "numSecuenciaLectura");
                to_datosGuardarSuministro.setNumSecuenciaLectura(numSecuenciaLectura);
            }
            if (!secuenciarRepartoAutomatico) {
                int numSecuenciaReparto = Util_Request.getInt(request, "numSecuenciaReparto");
                to_datosGuardarSuministro.setNumSecuenciaReparto(numSecuenciaReparto);
            }
            TbConexionAgua tbConexionAgua = null;
            TbConexionDesague tbConexionDesague = null;
            JSONArray arrayUnidUso = null;
            int opTitularDireccion = 0;
            int opTitular = 0;

            to_datosGuardarSuministro.setIdCorrRutaLectura(idCorrRutaLectura);
            to_datosGuardarSuministro.setIdCorrRutaReparto(idCorrRutaReparto);
            to_datosGuardarSuministro.setObservacionRutaLectura(observacionRutaLectura);
            to_datosGuardarSuministro.setObservacionRutaReparto(observacionRutaReparto);

            if (request.getParameter("objConexionAgua") != null) {
                JSONObject objConexionAgua = JSONObject.fromObject(request.getParameter("objConexionAgua"));
                if (!objConexionAgua.isEmpty()) {
                    tbConexionAgua = (TbConexionAgua) JSONObject.toBean(objConexionAgua, TbConexionAgua.class);
                    tbConexionAgua.setFechaConagua(new Fecha(objConexionAgua.getString("fechaConagua")).getDate());
                    tbConexionAgua.setTbSectorAgua(new TbSectorAgua(objConexionAgua.getInt("tipoSecAgua"), 0, 0));
                    if(objConexionAgua.getString("distanciaCajaAguaAlPredio") != null && !objConexionAgua.getString("distanciaCajaAguaAlPredio").isEmpty()) {
                        tbConexionAgua.setDistanciaCajaAlPredio(new BigDecimal(objConexionAgua.getString("distanciaCajaAguaAlPredio")));
                    }
                }
            }
            if (request.getParameter("objConexionDesague") != null) {
                JSONObject objConexionDesague = JSONObject.fromObject(request.getParameter("objConexionDesague"));
                if (!objConexionDesague.isEmpty()) {
                    tbConexionDesague = (TbConexionDesague) JSONObject.toBean(objConexionDesague, TbConexionDesague.class);
                    tbConexionDesague.setFechaCodesa(new Fecha(objConexionDesague.getString("fechaCodesa")).getDate());
                    tbConexionDesague.setTbSectorDesague(new TbSectorDesague(objConexionDesague.getInt("tipoSecDes"), 0, 0));
                    if(objConexionDesague.getString("distanciaCajaDesagueAlPredio") != null && !objConexionDesague.getString("distanciaCajaDesagueAlPredio").isEmpty()) {
                        tbConexionDesague.setDistanciaCajaAlPredio(new BigDecimal(objConexionDesague.getString("distanciaCajaDesagueAlPredio")));
                    }
                }
            }
            if (request.getParameter("objTitularDireccion") != null) {
                JSONObject objTitularDireccion = JSONObject.fromObject(request.getParameter("objTitularDireccion"));
                opTitularDireccion = objTitularDireccion.getInt("opTitularDireccion");
                TbClienteDireccion tbClienteDireccion = (TbClienteDireccion) JSONObject.toBean(objTitularDireccion, TbClienteDireccion.class);
                to_datosGuardarSuministro.setTbClienteDireccion(tbClienteDireccion);

            }
            if (request.getParameter("objTitular") != null) {
                JSONObject objTitular = JSONObject.fromObject(request.getParameter("objTitular"));
                opTitular = objTitular.getInt("opTitular");
                TbCliente tbCliente = (TbCliente) JSONObject.toBean(objTitular, TbCliente.class);
                to_datosGuardarSuministro.setTbCliente(tbCliente);

            }
            if (request.getParameter("arrayUnidUso") != null) {
                arrayUnidUso = JSONArray.fromObject(request.getParameter("arrayUnidUso"));
            }

            to_datosGuardarSuministro.setOpTitular(opTitular);
            to_datosGuardarSuministro.setNumPredio(numPredio);
            to_datosGuardarSuministro.setOpTitularDireccion(opTitularDireccion);
            to_datosGuardarSuministro.setTbConexionAgua(tbConexionAgua);
            to_datosGuardarSuministro.setTbConexionDesague(tbConexionDesague);
            to_datosGuardarSuministro.setTipoSuministro(tipoSuministro);
            to_datosGuardarSuministro.setNumContrato(numContr);
            to_datosGuardarSuministro.setOpDireccionReparto(opDireccionReparto);
            to_datosGuardarSuministro.setSolicitudServ(solicitudServ);
            to_datosGuardarSuministro.setArrayUnidUso(arrayUnidUso);
            to_datosGuardarSuministro.setNumInscripcionPadre(numInscripcionPadre);
            to_datosGuardarSuministro.setTipoResponsable(tipoResponsable);
            if (idCiclo != null) {
                to_datosGuardarSuministro.setIdCiclo(idCiclo);
            }
            String registrarSuministro = delegateCatastro.registrarSuministro(to_datosGuardarSuministro);
            //System.out.println(registrarSuministro);
            JSONObject objRespuesta = JSONObject.fromObject(registrarSuministro);
            if (objRespuesta.getBoolean("exito")) {
                JSONObject objDatos = new JSONObject();
                objDatos.put("num_inscripcion", objRespuesta.getLong("numInscripcion"));
                objDatos.put("num_solicitudServ", (!objRespuesta.getString("numSolicitud").isEmpty()) ? objRespuesta.getLong("numSolicitud") : "No tiene solicitud de servicio.");
                respuesta.setData(objDatos.toString());
                respuesta.setId(TO_Respuesta.EXITO);
                respuesta.setMensaje("EL SUMINISTRO SE GUARD&Oacute; SATISFACTORIAMENTE");
            } else {
                respuesta.setId(TO_Respuesta.FRACASO);
                respuesta.setMensaje("EL SUMINISTRO NO HA SIDO GUARDADO");
            }
        } catch (Exception ex) {
            respuesta.setId(TO_Respuesta.ERROR_EXCEPCION);
            respuesta.setMensaje("EXCEPCI&Oacute;N: " + ex.toString());
            verlog.warn("guardarSuministro.htm", ex);
        }
        return JSONSerializer.toJSON(respuesta).toString();
    }

    @RequestMapping(value = "obtenerManzanas.htm")
    public @ResponseBody
    String obtenerManzanas(ModelMap modelo, HttpServletRequest request) throws Exception {

        int idProvincia = Util_Request.getInt(request, "id_provincia");
        int idDistrito = Util_Request.getInt(request, "id_distrito");
        int idSector = Util_Request.getInt(request, "id_sector");
        JSONObject jsono = new JSONObject();
        JSONArray jsona = new JSONArray();
        boolean todos = Util_Request.getBoolean(request, "todos");
        try {
            if (idProvincia != 0 && idDistrito != 0 && idSector != -1) {
                List<TbManzana> manzanas = delegateCatastro.getmanzanasbyProviDistriSector(idProvincia, idDistrito, idSector);
                if (!manzanas.isEmpty()) {
                    if (todos) {
                        jsono.put("id", "0");
                        jsono.put("descripcion", "TODOS LAS MANZANAS");
                        jsona.add(0, jsono);
                    }
                    for (TbManzana tbManzana : manzanas) {
                        jsono.put("id", tbManzana.getTbManzanaPK().getIdManzana());
                        jsono.put("descripcion", (!tbManzana.getDescripcionManzana().trim().isEmpty()) ? tbManzana.getDescripcionManzana() : "SIN DESCRIPCION");
                        jsona.add(jsono);
                    }
                }
            } else if (todos && idSector == -1) {
                jsono.put("id", "0");
                jsono.put("descripcion", "TODOS LAS MANZANAS");
                jsona.add(0, jsono);
            }
        } catch (Exception ex) {
            verlog.warn(ex.toString());
        }
        return JSONSerializer.toJSON(jsona).toString();
    }

    @RequestMapping(value = "buscarSuministros_CodCat.htm")
    public @ResponseBody
    String buscarSuministros_CodCat(ModelMap modelo, HttpServletRequest request) {
        TO_Respuesta respuesta = new TO_Respuesta();
        int id_provincia = Util_Request.getInt(request, "id_provincia");
        int id_distrito = Util_Request.getInt(request, "id_distrito");
        int id_sector = Util_Request.getInt(request, "id_sector");
        int id_manzana = Util_Request.getInt(request, "id_manzana");
        Integer lote = Util_Request.getInt(request, "lote");
        Integer sub_lote = Util_Request.getInt(request, "sub_lote");
        List<ca_TableBeanBinding_Suministros_x_CodCastastral> lista;
        JSONObject resp = new JSONObject();
        try {
            lista = delegateCatastro.buscarSuministros_CodCast(id_provincia, id_distrito, id_sector, id_manzana, (lote == null ? -1 : lote), (sub_lote == null ? -1 : sub_lote));
            if (lista != null) {
                if (!lista.isEmpty()) {
                    int total = (int) lista.get(0).getId_ciclo();
                    resp.put("lista", lista.subList(1, lista.size()));
                    resp.put("total", total);
                    resp.put("isMax", (total >= 100));
                    if (total > 0) {
                        respuesta.setId(TO_Respuesta.EXITO);
                        respuesta.setMensaje("ENCONTRADOS " + total + " SUMINISTROS(S)");
                        respuesta.setData(resp.toString());
                    } else {
                        respuesta.setId(TO_Respuesta.FRACASO);
                        respuesta.setMensaje("NO SE ENCONTR&Oacute; SUMINISTROS CON LA INFORMACI&Oacute;N CATASTRAL INGRESADA");
                    }
                } else {
                    respuesta.setId(TO_Respuesta.FRACASO);
                    respuesta.setMensaje("NO SE ENCONTR&Oacute; SUMINISTROS CON LA INFORMACI&Oacute;N CATASTRAL INGRESADA");
                }
            } else {
                respuesta.setId(TO_Respuesta.FRACASO);
                respuesta.setMensaje("NO SE ENCONTR&Oacute; SUMINISTROS CON ESA INFORMACI&Oacute;N CATASTRAL");
            }

        } catch (Exception e) {
            respuesta.setId(TO_Respuesta.ERROR_EXCEPCION);
            respuesta.setMensaje("EXCEPCI&Oacute;N: " + e.toString());
        }
        return JSONSerializer.toJSON(respuesta).toString();
    }

    @RequestMapping(value = "actualizarCodigoCatatral_Individual.htm")
    public @ResponseBody
    String actualizarCodigoCatatral_Individual(ModelMap modelo, HttpServletRequest request) {
        TO_Respuesta respuesta = new TO_Respuesta();
        int id_provincia = Integer.parseInt(request.getParameter("id_provincia"));
        int id_distrito = Integer.parseInt(request.getParameter("id_distrito"));
        int id_sector = Integer.parseInt(request.getParameter("id_sector"));
        int id_manzana = Integer.parseInt(request.getParameter("id_manzana"));
        int lote = Integer.parseInt(request.getParameter("lote"));
        int sub_lote = Integer.parseInt(request.getParameter("sub_lote"));
        int num_inscripcion = Integer.parseInt(request.getParameter("num_inscripcion"));
        String nro_documento = request.getParameter("nro_documento");
        String motivo_cambio = request.getParameter("motivo_cambio");//cambio de codigo catastral
        try {
            TbSustentoCambio tbSustentoCambio = new TbSustentoCambio();
            tbSustentoCambio.setFecha(Calendar.getInstance().getTime());
            tbSustentoCambio.setNroDocumento(nro_documento);
            tbSustentoCambio.setMotivoCambio(motivo_cambio + ", por " + servicioUsuario.getDniUsuario());
            tbSustentoCambio.setTipoCambioT("1");
            if (delegateCatastro.verificarPredio_Disponible(id_provincia, id_distrito, id_sector, id_manzana, lote, sub_lote)) {
                delegateCatastro.actualizar_codCatastral_individual(num_inscripcion, id_provincia, id_distrito, id_sector, id_manzana, lote, sub_lote, tbSustentoCambio);
                respuesta.setId(TO_Respuesta.EXITO);
                respuesta.setMensaje("Se actualiz&oacute; correctamente el codigo catastral");
            } else {
                respuesta.setId(TO_Respuesta.FRACASO);
                respuesta.setMensaje("El Codigo Catastral ya est&aacute; asignado");
            }
        } catch (ExceptionComercial ec) {
            respuesta.setId(TO_Respuesta.FRACASO);
            respuesta.setMensaje(ec.toString());
            verlog.warn("actualizarCodigoCatatral_Individual.htm --------- " + ec.getMessage(), ec);
        } catch (Exception ex) {
            respuesta.setId(TO_Respuesta.ERROR_EXCEPCION);
            respuesta.setMensaje("EXCEPCI&Oacute;N: " + ex.toString());
            verlog.warn("actualizarCodigoCatatral_Individual.htm", ex);
        } finally {
            return JSONSerializer.toJSON(respuesta).toString();
        }

    }

    @RequestMapping(value = "actualizarCodigoCatatral_Masivo.htm")
    public @ResponseBody
    String actualizarCodigoCatatral_Masivo(ModelMap modelo, HttpServletRequest request) {
        TO_Respuesta respuesta = new TO_Respuesta();
        int id_provincia = Integer.parseInt(request.getParameter("id_provincia"));
        int id_distrito = Integer.parseInt(request.getParameter("id_distrito"));
        int id_sector = Integer.parseInt(request.getParameter("id_sector"));
        int id_manzana = Integer.parseInt(request.getParameter("id_manzana"));
        int lote = Integer.parseInt(request.getParameter("lote"));
        int sub_lote = Integer.parseInt(request.getParameter("sub_lote"));

        int id_provincia_c = Integer.parseInt(request.getParameter("id_provincia_c"));
        int id_distrito_c = Integer.parseInt(request.getParameter("id_distrito_c"));
        int id_sector_c = Integer.parseInt(request.getParameter("id_sector_c"));
        int id_manzana_c = Integer.parseInt(request.getParameter("id_manzana_c"));
        int lote_c = Integer.parseInt(request.getParameter("lote_c"));
        int sub_lote_c = Integer.parseInt(request.getParameter("sub_lote_c"));

        try {
            String nro_documento = request.getParameter("nro_documento");
            String motivo_cambio = request.getParameter("motivo_cambio");//cambio de codigo catastral
            //JSONArray arrayAfectados = JSONArray.fromObject(request.getParameter("afectados"));
            List<ca_TableBeanBinding_Suministros_x_CodCastastral> arrayAfectados = delegateCatastro.buscarSuministros_CodCastTodos(id_provincia_c, id_distrito_c, id_sector_c, id_manzana_c, lote_c, sub_lote_c);
            List<ObjetoRptaCambioCodigoCatastralMasivo> lista = null;

            List<Long> lista_numInscrip = new ArrayList<Long>();
            for (int i = 0; i < arrayAfectados.size(); i++) {

                lista_numInscrip.add(arrayAfectados.get(i).getNum_inscripcion().longValue());
            }

            TbSustentoCambio tbSustentoCambio = new TbSustentoCambio();
            tbSustentoCambio.setFecha(Calendar.getInstance().getTime());
            tbSustentoCambio.setNroDocumento(nro_documento);
            tbSustentoCambio.setMotivoCambio(motivo_cambio);
            tbSustentoCambio.setTipoCambioT("1");
            lista = delegateCatastro.actualizar_codCatastral_masivo(lista_numInscrip, id_provincia, id_distrito, id_sector, id_manzana, lote, sub_lote, tbSustentoCambio);
            respuesta.setData(JSONSerializer.toJSON(lista).toString());
            respuesta.setId(TO_Respuesta.EXITO);
            respuesta.setMensaje("Se actualiz&oacute; correctamente los codigos catastrales");
        } catch (Exception ex) {
            respuesta.setId(TO_Respuesta.ERROR_EXCEPCION);
            respuesta.setMensaje("EXCEPCI&Oacute;N: " + ex.toString());
            verlog.warn("actualizarCodigoCatatral_Masivo.htm", ex);
        } finally {
            return JSONSerializer.toJSON(respuesta).toString();
        }
    }

    @RequestMapping(value = "obtenerSectorAgua.htm")
    public @ResponseBody
    String obtenerSectorAgua(ModelMap modelo, HttpServletRequest request) throws Exception {
        int provincia = Integer.parseInt(request.getParameter("provincia"));
        int distrito = Integer.parseInt(request.getParameter("distrito"));
        List<TbSectorAgua> sectorAgua = delegateCM.buscarTodosSectorAgua_ProvDis(provincia, distrito);
        OrdenaListas.ordenarTbSectorAgua(sectorAgua, true);
        JSONArray jsona = new JSONArray();
        for (TbSectorAgua tbSectorAgua : sectorAgua) {
            JSONObject jsono = new JSONObject();
            jsono.put("id", tbSectorAgua.getTbSectorAguaPK().getNumSectorAgua());
            jsono.put("descripcion", tbSectorAgua.getDescripcion());
            jsona.add(jsono);
        }
        return JSONSerializer.toJSON(jsona).toString();
    }

    @RequestMapping(value = "obtenerSectorAguaBySectorCalidad.htm")
    public @ResponseBody
    String obtenerSectorAguaBySectorCalidadProvDist(ModelMap modelo, HttpServletRequest request) throws Exception {
        int idSectorCalidadAgua = Integer.parseInt(request.getParameter("idSectorCalidadAgua"));
        List<TbSectorAgua> sectorAgua = delegateCM.buscarSectorAguaBySectorCalidad(idSectorCalidadAgua);
        //OrdenaListas.ordenarTbSectorAgua(sectorAgua, true);
        JSONArray jsona = new JSONArray();
        for (TbSectorAgua tbSectorAgua : sectorAgua) {
            JSONObject jsono = new JSONObject();
            jsono.put("id", tbSectorAgua.getTbSectorAguaPK().getNumSectorAgua());
            jsono.put("descripcion", tbSectorAgua.getDescripcion());
            jsona.add(jsono);
        }
        return JSONSerializer.toJSON(jsona).toString();
    }

    @RequestMapping(value = "obtenerSectorCalidadAgua.htm")
    public @ResponseBody
    String obtenerSectorCalidadAgua(ModelMap modelo, HttpServletRequest request) throws Exception {
        int idProvincia = Integer.parseInt(request.getParameter("provincia"));
        int idDistrito = Integer.parseInt(request.getParameter("distrito"));
        List<TbSectorCalidadAgua> sectorCalidadAgua = delegateCatastro.buscarSectorCalidadAgua(idProvincia, idDistrito);
        OrdenaListas.ordenarTbSectorCalidadAgua(sectorCalidadAgua, true);
        JSONArray jsona = new JSONArray();
        for (TbSectorCalidadAgua tbSectorCalidadAgua : sectorCalidadAgua) {
            JSONObject jsono = new JSONObject();
            jsono.put("id", tbSectorCalidadAgua.getIdCorrSectorCalidadAgua());
            jsono.put("descripcion", tbSectorCalidadAgua.getDescripcion());
            jsona.add(jsono);
        }
        return JSONSerializer.toJSON(jsona).toString();
    }

    @RequestMapping(value = "getCliente.htm")
    public @ResponseBody
    String getCliente(ModelMap modelo, HttpServletRequest request) throws Exception {
        TO_Respuesta respuesta = new TO_Respuesta();
        try {
            int tipoBusqueda = Integer.parseInt(request.getParameter("tipoBusqueda"));
            String nombreCliente = request.getParameter("nombreCliente");
            String direccion = request.getParameter("direccion");
            List<TO_Cliente_Nombre_Direccion> clientes = delegateCM.buscarClienteByNombreDireccion(tipoBusqueda, nombreCliente, direccion);

            /*JSONArray jsona = new JSONArray();
             for (TO_Cliente_Nombre_Direccion obj : clientes) {
             JSONObject jsono = new JSONObject();
             jsono.put("idcliente", obj.getIdcliente());
             jsono.put("nombres", obj.getNombres());
             jsono.put("apellidos", obj.getApellidos());
             jsono.put("direccion", obj.getDireccion());
             jsona.add(jsono);
             }*/
            respuesta.setData(JSONSerializer.toJSON(clientes).toString());
            respuesta.setId(TO_Respuesta.EXITO);
            respuesta.setMensaje("CLIENTES ENCONTRADOS");
        } catch (RuntimeException ex) {
            respuesta.setId(TO_Respuesta.FRACASO);
            respuesta.setMensaje(ex.toString());
            verlog.warn("getCliente.htm", ex);
        } catch (Exception ex) {
            respuesta.setId(TO_Respuesta.ERROR_EXCEPCION);
            respuesta.setMensaje(ex.toString());
            verlog.warn("getCliente.htm", ex);
        } finally {
            return JSONSerializer.toJSON(respuesta).toString();
        }
    }

    @RequestMapping(value = "obtenerSectorDesague.htm")
    public @ResponseBody
    String obtenerSectorDesague(ModelMap modelo, HttpServletRequest request) throws Exception {
        int provincia = Integer.parseInt(request.getParameter("provincia"));
        int distrito = Integer.parseInt(request.getParameter("distrito"));
        List<TbSectorDesague> sectorDesague = delegateCM.buscarTodosSectorDesague_ProvDis(provincia, distrito);
        OrdenaListas.ordenarTbSectorDesague(sectorDesague, true);
        JSONArray jsona = new JSONArray();
        for (TbSectorDesague tbSectorDesague : sectorDesague) {
            JSONObject jsono = new JSONObject();
            jsono.put("id", tbSectorDesague.getTbSectorDesaguePK().getNumSectorDesague());
            jsono.put("descripcion", tbSectorDesague.getDescripcion());
            jsona.add(jsono);
        }
        return JSONSerializer.toJSON(jsona).toString();
    }

    @RequestMapping(value = "GenerarRep_Sumin_CCC.htm")
    public @ResponseBody
    String GenerarRep_Sumin_CCC(ModelMap modelo, HttpServletRequest req, HttpServletResponse res) throws Exception {
        JSONArray arrayAfectados = JSONArray.fromObject(req.getParameter("afectadosCCC"));
        List<ObjetoListaAfectados> listaAfectados = new ArrayList<ObjetoListaAfectados>();
        for (int i = 0; i < arrayAfectados.size(); i++) {
            JSONObject objectAfectados = arrayAfectados.getJSONObject(i);
            int num_inscripcion = Integer.parseInt(objectAfectados.getString("numinscripcion"));
            String motivo = objectAfectados.getString("motivo");
            listaAfectados.add(new ObjetoListaAfectados(num_inscripcion, motivo));
            Map parametros = new HashMap();
            parametros.put("SUBREPORT_DIR", helper.Utiles_Recursos.getSUBREPORT_DIR());
            generarReporteWebSinConexion("pdf", parametros, "Rep_ActCodCatas_Errores.jasper", listaAfectados, req, res);
        }
        return "";
    }

    public void generarReporteWebSinConexion(String tipo, Map<String, String> params, String reporte, List lista, HttpServletRequest req, HttpServletResponse res) throws ClassNotFoundException {
        if (tipo.trim().equalsIgnoreCase("pdf")) tipo = "application/pdf";
        else tipo = "text/html";        
        try {
            JRExporter exporter = null;
            JasperPrint jasperPrint = this.delegateCatastro.generarReporteSinConexion(reporte, params, lista);
            HttpServletResponse response = res;
            HttpServletRequest request = req;
            if (req.getQueryString().indexOf("&visorpdf") == -1) response.setHeader("Content-Disposition", "attachment; filename=\"reporte.pdf\";");
            else response.setHeader("x-frame-options", "SAMEORIGIN");            
            response.setContentType(tipo);

            if ("application/pdf".equals(tipo)) {
                exporter = new JRPdfExporter();
                exporter.setParameter(JRExporterParameter.JASPER_PRINT, jasperPrint);
                exporter.setParameter(JRExporterParameter.OUTPUT_STREAM, response.getOutputStream());
            } else if ("text/html".equals(tipo)) {
                exporter = new JRHtmlExporter();
                exporter.setParameter(JRExporterParameter.JASPER_PRINT, jasperPrint);
                exporter.setParameter(JRExporterParameter.OUTPUT_WRITER, response.getWriter());
            }
            if (exporter != null) {
                exporter.exportReport();
            }
        } catch (Exception ex) {
            verlog.warn("generarReporteWebSinConexion()", ex);
        }
    }

    @RequestMapping(value = "cargarDatos_AnularSuministro.htm")
    public @ResponseBody
    String cargarDatos_AnularSuministro(ModelMap modelo, HttpServletRequest request) {
        Long numInscripcion = Util_Request.getLong(request, "numInscripcion");
        TO_Respuesta respuesta = new TO_Respuesta();
        try {
            TO_SuministroHeader obtenerSuministroParaAnular = this.delegateCatastro.buscarSuministroParaAnular(numInscripcion);
            respuesta.setId(TO_Respuesta.EXITO);
            respuesta.setMensaje("SE ENCONTR&Oacute; SUMINISTRO");
            respuesta.setData(JSONSerializer.toJSON(obtenerSuministroParaAnular).toString());
        } catch (ExceptionComercial ec) {
            respuesta.setId(TO_Respuesta.FRACASO);
            respuesta.setMensaje(ec.toString());
            verlog.warn("cargarDatos_AnularSuministro.htm --------- " + ec.getMessage(), ec);
        } catch (Exception ex) {
            respuesta.setId(TO_Respuesta.ERROR_EXCEPCION);
            respuesta.setMensaje("EXCEPCI&Oacute;N: " + ex.toString());
        } finally {
            return JSONSerializer.toJSON(respuesta).toString();
        }

    }
    
    @RequestMapping(value = "cargarDatos_ActivarSuministro.htm")
    public @ResponseBody
    String cargarDatos_ActivarSuministro(ModelMap modelo, HttpServletRequest request) {
        Long numInscripcion = Util_Request.getLong(request, "numInscripcion");
        TO_Respuesta respuesta = new TO_Respuesta();
        JSONObject jSONObject = new JSONObject();
        try {
            TbSuministro tbSuministro = this.delegateCatastro.buscarSuministroParaActivar(numInscripcion);
            jSONObject.put("nombreCliente", tbSuministro.getNombreTitularSuministro());
            jSONObject.put("codCatastral", tbSuministro.getIdProvincia() + "." + tbSuministro.getIdDistrito() + "." + tbSuministro.getIdSector() + "." + tbSuministro.getIdManzana() + "." + tbSuministro.getLote() + "." + tbSuministro.getSublote());
            jSONObject.put("direccionPredio", tbSuministro.getDireccionPredio());
            jSONObject.put("tipoSuministro", tbSuministro.getIdTipoSuministroT());
            jSONObject.put("descTipoSuministro", servicioDescObjetoTipo.getDescObjeto(NombreTabla.tipo_suministro, tbSuministro.getIdTipoSuministroT()));
            jSONObject.put("tipoPredio", tbSuministro.getTbPredio().getIdEstadoPredioT());
            jSONObject.put("descTipoPredio", servicioDescObjetoTipo.getDescObjeto(NombreTabla.estado_predio, tbSuministro.getTbPredio().getIdEstadoPredioT()));
            jSONObject.put("flagActivarFacturacion", tbSuministro.getFlagFacturacion());

            respuesta.setId(TO_Respuesta.EXITO);
            respuesta.setMensaje("SUMINISTRO SE ENCUENTRA ANULADO");
            respuesta.setData(JSONSerializer.toJSON(jSONObject).toString());
        } catch (ExceptionComercial ec) {
            respuesta.setId(TO_Respuesta.FRACASO);
            respuesta.setMensaje(ec.toString());
            verlog.warn("cargarDatos_ActivarSuministro.htm --------- " + ec.getMessage(), ec);
        } catch (Exception ex) {
            respuesta.setId(TO_Respuesta.ERROR_EXCEPCION);
            respuesta.setMensaje("EXCEPCI&Oacute;N: " + ex.toString());
        }
        return JSONSerializer.toJSON(respuesta).toString();
    }

    @RequestMapping(value = "anularSuministro.htm")
    public @ResponseBody
    String anularSuministro(ModelMap modelo, HttpServletRequest request) {
        TO_Respuesta respuesta = new TO_Respuesta();
        long idSuministro = Long.parseLong(request.getParameter("idSuministro"));
        boolean opAnularPredio = Boolean.parseBoolean(request.getParameter("opAnularPredio"));
        boolean opAnularSuministroHijo = Boolean.parseBoolean(request.getParameter("opAnularSuministroHijo"));
        String observaciones = Util_Request.getString(request, "observaciones").toUpperCase();
        try {
            boolean est = delegateCatastro.anularSuministro(idSuministro, opAnularPredio, opAnularSuministroHijo, observaciones);
            if (est) {
                respuesta.setId(TO_Respuesta.EXITO);
                respuesta.setMensaje("EL SUMINISTRO " + idSuministro + " FUE ANULADO SATISFACTORIAMENTE");
            } else {
                respuesta.setId(TO_Respuesta.FRACASO);
                respuesta.setMensaje("EL SUMINISTRO NO PUDO SER ANULADO");
            }
        } catch (ExceptionAdministrarSuministro e) {

            respuesta.setId(TO_Respuesta.FRACASO);
            respuesta.setMensaje(e.toString());
        } catch (Exception e) {

            respuesta.setId(TO_Respuesta.ERROR_EXCEPCION);
            respuesta.setMensaje("EXCEPCI&Oacute;N: " + e.toString());
        }
        return JSONSerializer.toJSON(respuesta).toString();

    }

    @RequestMapping(value = "activarSuministro.htm")
    public @ResponseBody
    String activarSuministro(ModelMap modelo, HttpServletRequest request) {
        TO_Respuesta respuesta = new TO_Respuesta();
        long idSuministro = Long.parseLong(request.getParameter("numInscripcion"));
        boolean opActivarPredio = Boolean.parseBoolean(request.getParameter("opActivarPredio"));
        boolean opActivarSuministroHijo = Boolean.parseBoolean(request.getParameter("opActivarSuministroHijo"));
        Boolean flagActivarFacturacion = Boolean.parseBoolean(request.getParameter("flagActivarFacturacion"));
        String observaciones = Util_Request.getString(request, "observaciones").toUpperCase();
        try {
            boolean est = delegateCatastro.activarSuministro(idSuministro, opActivarPredio, opActivarSuministroHijo, flagActivarFacturacion, observaciones);
            if (est) {
                respuesta.setId(TO_Respuesta.EXITO);
                respuesta.setMensaje("EL SUMINISTRO " + idSuministro + " FUE ACTIVADO SATISFACTORIAMENTE");
            } else {
                respuesta.setId(TO_Respuesta.FRACASO);
                respuesta.setMensaje("EL SUMINISTRO NO PUDO SER ACTIVADO");
            }
        } catch (ExceptionAdministrarSuministro e) {

            respuesta.setId(TO_Respuesta.FRACASO);
            respuesta.setMensaje(e.toString());
        } catch (Exception e) {

            respuesta.setId(TO_Respuesta.ERROR_EXCEPCION);
            respuesta.setMensaje("EXCEPCI&Oacute;N: " + e.toString());
        }
        return JSONSerializer.toJSON(respuesta).toString();

    }

    @RequestMapping(value = "mostrarUnidadesUso.htm")
    public @ResponseBody
    String cargarListaUnidadesUso(ModelMap modelo, HttpServletRequest request) throws Exception {
        Long num_inscricpion = Util_Request.getLong(request, "numInscri");
        TO_Respuesta respuesta = new TO_Respuesta();
        TbSuministro tbSuministro;
        List<ca_TableBeanBinding_UnidadUso_Suministro> listaUnidadesUso;
        SuministroUnidadesUso suministroUnidadesUso;
        try {
            suministroUnidadesUso = delegateCatastro.buscarSuministroUnidadesUso(num_inscricpion);
            tbSuministro = suministroUnidadesUso.getTbSuministro();
            listaUnidadesUso = suministroUnidadesUso.getListaUnidadesUso();
            TO_SuministroHeader to_SuministroHeader = Utiles_Convert_Entidad_TO.convierteSuministroHeaderATO(tbSuministro);
            TbSuministroTitular suministroTitular = delegateCatastro.buscarTbSuministroTitularDeSuministro(num_inscricpion);
            to_SuministroHeader.setDni_cliente(suministroTitular.getTbCliente().getTbClientePK().getIdCliente());
            JSONObject obj = new JSONObject();
            obj.put("suministroHeader", to_SuministroHeader);
            obj.put("data", JSONSerializer.toJSON(listaUnidadesUso).toString());
            respuesta.setId(TO_Respuesta.EXITO);
            if (listaUnidadesUso.size() > 0)respuesta.setMensaje("SE ENCONTR&Oacute; UNIDADES DE USO PARA EL SUMINISTRO");
            else respuesta.setMensaje("NO SE ENCONTR&Oacute; UNIDADES DE USO PARA EL SUMINISTRO");            
            respuesta.setData(JSONSerializer.toJSON(obj).toString());

        } catch (ExceptionComercial ec) {
            respuesta.setId(TO_Respuesta.FRACASO);
            respuesta.setMensaje(ec.toString());
            verlog.warn("mostrarUnidadesUso.htm --------- " + ec.getMessage(), ec);
        } catch (RuntimeException ex) {
            respuesta.setId(TO_Respuesta.ERROR_EXCEPCION);
            respuesta.setMensaje("EXCEPCI&Oacute;N: " + ex.toString());
            verlog.warn(ex.toString(), ex);
        } catch (Exception ex) {
            respuesta.setId(TO_Respuesta.ERROR_EXCEPCION);
            respuesta.setMensaje("EXCEPCI&Oacute;N: " + ex.toString());
            verlog.warn(ex.toString(), ex);
        } finally {
            return JSONSerializer.toJSON(respuesta).toString();
        }
    }

    @RequestMapping(value = "derivarSolicitud.htm")
    public @ResponseBody
    String atenderSolicitud(ModelMap modelo, HttpServletRequest request) {
        TbSeguimientoSolicitudServicio tbSeguimientoSolicitud, tbSeguimientoSolicitudUltimo;
        TbSolicitudServicio tbSolicitud = null;
        TbFactibilidad tbFactibilidad = null;
        TbPredio tbPredio = null;
        boolean est = false;
        TO_Respuesta respuesta = new TO_Respuesta();
        JSONObject objRespuesta = new JSONObject();
        int numSolicitud = Integer.parseInt(request.getParameter("numSolicitud"));
        String fechaTareaRealizada = request.getParameter("fechaTareaRealizada");
        verlog.debug("fechaTareaRealizada: " + fechaTareaRealizada);
        String idAreaActual = request.getParameter("idAreaActual");
        String tareaRealizada = request.getParameter("tareaAreaActual");
        String idAreaSiguiente = request.getParameter("idAreaSiguiente");
        String tareaAreaSiguiente = request.getParameter("tareaAreaSiguiente");
        String idusuario = servicioUsuario.getDniUsuario();
        Integer areasPermitidas = Util_Request.getInt(request, "areasPermitidas");        

        try {
            tbSolicitud = this.delegateMAC.buscarSolicitudServicio(numSolicitud);
            tbSeguimientoSolicitudUltimo = this.delegateMAC.buscarUltimoSeguimientoSolicitudServicio(numSolicitud);           
            if (tbSolicitud != null && tbSeguimientoSolicitudUltimo != null) {
                tbFactibilidad = this.delegateCatastro.buscarFactibilidadxNumSolicitud(numSolicitud);
                long numFactibilidad = tbFactibilidad != null ? tbFactibilidad.getNumFactibilidad() : 0L;
                tbPredio = this.delegateCatastro.buscarPredioxNumFactibilidad(numFactibilidad);
                long numPredio = tbPredio != null ? tbPredio.getNumPredio() : 0L;
                TbOficioRpta tbOficioRpta = delegateCatastro.buscarActualOficioRpta(numSolicitud);
                List<TbContratoSuministro> lista = delegateMAC.buscarByNumSolicitud(Long.parseLong("" + numSolicitud));
                TbContratoSuministro contratoSuministro = null;
                String complementoTareaRealizada = "";                
                if (idAreaActual.compareTo(Parametro.IdArea_CATASTRO_COMERCIAL.toString()) == 0) complementoTareaRealizada = numFactibilidad != 0L ? ("\n Num. Factibilidad: " + numFactibilidad + ((numPredio != 0L) ? "\n Num. Predio: " + numPredio : "")) : "";
                else if (idAreaActual.compareTo(Parametro.IdArea_COMERCIALIZACION.toString()) == 0) {
                    if (tbOficioRpta != null) complementoTareaRealizada = " Num. Oficio: " + String.format("%04d", tbOficioRpta.getOficioNumLocal()) + "-" + tbOficioRpta.getTbOficioRptaPK().getOficioAnio();                    
                }
                int num_contrato = 0;
                long num_convenio = 0;
                long num_inscripcion = 0;
                if (lista.size() > 0) {
//                    contratoSuministro = delegateMAC.buscarByNumSolicitud(Long.parseLong("" + numSolicitud)).get(0);
                    contratoSuministro = lista.get(0);
                    num_contrato = contratoSuministro != null ? contratoSuministro.getIdCorrNumContrato() : 0;
                    num_inscripcion = contratoSuministro != null ? delegateMAC.buscarInscripcionContrato(Long.parseLong("" + numSolicitud)) : 0;
                    List<TbConveniosSuministro> tbConveniosSuministro = delegateMAC.buscarConvenioFactibilidad_NumInscripcion(contratoSuministro.getNumInscripcion());
                    num_convenio = (tbConveniosSuministro != null && !tbConveniosSuministro.isEmpty()) ? tbConveniosSuministro.get(0).getIdCorrConvenioSuministro() : 0;

                    if (idAreaActual.compareTo(Parametro.IdArea_COMERCIALIZACION.toString()) == 0) complementoTareaRealizada = complementoTareaRealizada + ", Nro Contrato :" + num_contrato;                    
                    if (num_convenio != 0) if (idAreaActual.compareTo(Parametro.IdArea_COMERCIALIZACION.toString()) == 0) complementoTareaRealizada = complementoTareaRealizada + ", Nro Convenio : " + num_convenio;                                            
                    if (idAreaActual.compareTo(Parametro.IdArea_CATASTRO_COMERCIAL.toString()) == 0) complementoTareaRealizada = complementoTareaRealizada + ", Nro Inscripcion : " + num_inscripcion;                    

                } else if (tbOficioRpta != null) {
                    if (tbOficioRpta.getIdCorrNumContratoPendiente() != null) {
                        TbContratoSuministroPendiente tbContratoSuministroPendiente = delegateMAC.buscarContratoPendiente(tbOficioRpta.getIdCorrNumContratoPendiente());
                        if (tbContratoSuministroPendiente != null) {
                            num_contrato = tbContratoSuministroPendiente != null ? tbContratoSuministroPendiente.getIdCorrNumContratoPendiente() : 0;
                            if (idAreaActual.compareTo(Parametro.IdArea_COMERCIALIZACION.toString()) == 0) complementoTareaRealizada = complementoTareaRealizada + ", Nro Contrato :" + num_contrato;                            
                        }
                    }
                }
                tbSeguimientoSolicitud = new TbSeguimientoSolicitudServicio();
                tbSeguimientoSolicitud.setFechaSeguimiento(Calendar.getInstance().getTime());
                tbSeguimientoSolicitud.setFechaTareaRealizada(Fecha.getDate(fechaTareaRealizada));
                tbSeguimientoSolicitud.setIdAreaActualT(tbSeguimientoSolicitudUltimo.getIdAreaSiguienteT());
                tbSeguimientoSolicitud.setTareaAreaActual(tareaRealizada.trim().toUpperCase() + complementoTareaRealizada.toUpperCase());
                tbSeguimientoSolicitud.setTareaAreaSiguiente(tareaAreaSiguiente.trim().toUpperCase());
                tbSeguimientoSolicitud.setIdAreaSiguienteT(idAreaSiguiente.trim());
                tbSeguimientoSolicitud.setIdUsuario(idusuario);
                //tbSolicitud.setIdEstadoAtencionT(Parametro.IdEstadoAtencionSolicitudT_EN_ATENCION.getVal());
                tbSeguimientoSolicitud.setTbSolicitudServicio(tbSolicitud);
                if (tbSeguimientoSolicitudUltimo.getIdAreaSiguienteT().trim().compareTo(idAreaActual.trim()) == 0) {                    
                    tbSolicitud.setIdEstadoAtencionT(Parametro.IdEstadoAtencionSolicitudT_EN_ATENCION.getVal());
                    est = delegateMAC.derivarSolicitud(tbSeguimientoSolicitud);
                    if (est) {
                        respuesta.setMensaje("LA SOLICITUD " + tbSolicitud.getNumSolicitud() + " FUE ATENDIDA CORRECTAMENTE CON NUM. DE SEGUIMIENTO " + tbSeguimientoSolicitud.getNumSeguimiento());
                        respuesta.setData(tbSeguimientoSolicitud.getNumSeguimiento().toString());
                        respuesta.setId(TO_Respuesta.EXITO);
                    } else {
                        respuesta.setId(TO_Respuesta.FRACASO);
                        respuesta.setMensaje("NO SE PUDO ATENDER LA SOLICITUD");
                    }
                } else {
                    respuesta.setId(TO_Respuesta.FRACASO);
                    respuesta.setMensaje("SOLICITUD NO SE ENCUENTRA EN EL ÁREA DE " + Parametro.getArea(idAreaActual.trim()).getDescripcion() + " SINO EN EL AREA DE " + Parametro.getArea(tbSeguimientoSolicitudUltimo.getIdAreaSiguienteT().trim()).getDescripcion());
                }
            } else {
                respuesta.setId(TO_Respuesta.FRACASO);
                respuesta.setMensaje("SOLICITUD NO EXISTE O NO TIENE SEGUIMIENTO");
            }
        } catch (ExceptionComercial e) {
            verlog.warn(e.toString(), e);
            respuesta.setMensaje(e.toString());
            respuesta.setId(TO_Respuesta.FRACASO);        
        } catch (Exception e) {
            verlog.warn(e.toString(), e);
            respuesta.setMensaje("EXCEPCI&Oacute;N: " + e.toString());
            respuesta.setId(TO_Respuesta.ERROR_EXCEPCION);
        } finally {
            return JSONSerializer.toJSON(respuesta).toString();
        }
    }

    @RequestMapping(value = "obtenerDatosCatastrales.htm")
    public @ResponseBody
    String obtenerDatosCatastrales(ModelMap modelo, HttpServletRequest request) {

        String num_inscripcion = request.getParameter("num_inscripcion");
        TbSuministro tbSuministro = new TbSuministro();
        JSONObject json = new JSONObject();
        boolean est;
        long idSuministro = Long.parseLong(num_inscripcion);
        boolean permitirAnulados = false;
        try {
            tbSuministro = delegateCatastro.buscarSuministro(idSuministro, permitirAnulados);
            if (tbSuministro != null) {
                json.put("provincia", tbSuministro.getIdProvincia());
                json.put("distrito", tbSuministro.getIdDistrito());
                json.put("sector", tbSuministro.getIdSector());
                json.put("manzana", tbSuministro.getIdManzana());
                json.put("lote", tbSuministro.getLote());
                json.put("sublote", tbSuministro.getSublote());
                json.put("direccion", tbSuministro.getDireccionPredio());
                json.put("num_predio", tbSuministro.getTbPredio().getNumPredio().toString());
                json.put("num_inscripcion", num_inscripcion);
            }
        } catch (Exception e) {
            json.put("mensaje", e.toString());
            json.put("num_inscripcion", "Error");
        } finally {
            return json.toString();
        }
    }

    @RequestMapping(value = "obtenerInfoPredio.htm")
    public @ResponseBody
    String obtenerInfoPredio(HttpServletRequest request) {
        TO_Respuesta respuesta = new TO_Respuesta();
        JSONObject json = new JSONObject();
        try {
            int id_provincia = Integer.parseInt(request.getParameter("id_provincia"));
            int id_distrito = Integer.parseInt(request.getParameter("id_distrito"));
            int id_sector = Integer.parseInt(request.getParameter("id_sector"));
            int id_manzana = Integer.parseInt(request.getParameter("id_manzana"));
            int id_lote = Integer.parseInt(request.getParameter("id_lote"));
            int id_sublote = Integer.parseInt(request.getParameter("id_sublote"));
            TbPredio tbPredio = delegateCatastro.buscarPredio(id_provincia, id_distrito, id_sector, id_manzana, id_lote, id_sublote);
            if (tbPredio != null) {
                json.put("direccion", tbPredio.getDireccionPredioConjunta());
                json.put("predio", tbPredio.getNumPredio());
            } else {
                respuesta.setId(TO_Respuesta.FRACASO);
                respuesta.setMensaje("PREDIO NO ENCONTRADO");
            }
        } catch (Exception ex) {
            respuesta.setId(TO_Respuesta.ERROR_EXCEPCION);
            respuesta.setMensaje("EXCEPCI&Oacute;N: " + ex.toString());
        } finally {
            return JSONSerializer.toJSON(respuesta).toString();
        }
    }

    @RequestMapping(value = "buscarPredio.htm")
    public @ResponseBody
    String cargarListaPredios(ModelMap modelo, HttpServletRequest request) throws Exception {
        String rpta = null;
        String provincia = request.getParameter("idProvi").toString().trim();
        String distrito = request.getParameter("idDistri").toString().trim();
        String sector = request.getParameter("idSector").toString().trim();
        String manzana = request.getParameter("idManzana").toString().trim();
        String lote = request.getParameter("idLote").toString().trim();
        String sublote = request.getParameter("idSubLote").toString().trim();
        List<TbPredio> listaPredios = null;
        List<TO_Predio> listaTOPredios = new ArrayList(1);
        if (provincia.length() > 0) {
            try {
                int idLote, idSubLote;
                if (lote.length() == 0) {
                    idLote = 0;
                } else {
                    idLote = Integer.parseInt(lote);
                }
                if (sublote.length() == 0) {
                    idSubLote = 0;
                } else {
                    idSubLote = Integer.parseInt(sublote);
                }
                listaPredios = delegateCatastro.buscarPredioCodiCatastral(Integer.parseInt(provincia), Integer.parseInt(distrito), Integer.parseInt(sector), Integer.parseInt(manzana), idLote, idSubLote);
                if (listaPredios != null) {
                    for (int i = 0; i < listaPredios.size(); i++) {
                        TbPredio predio = listaPredios.get(i);
                        int numZona = -1;
                        int numVia = -1;
                        if (predio.getTbPredioDireccion() != null) {
                            if (predio.getTbPredioDireccion().getTbVia() != null) {
                                numVia = predio.getTbPredioDireccion().getTbVia().getNumVia();
                            }
                            if (predio.getTbPredioDireccion().getTbZona() != null) {
                                numZona = predio.getTbPredioDireccion().getTbZona().getNumZona();
                            }
                        }
                        listaTOPredios.add(new TO_Predio(predio.getNumPredio(), predio.getTbManzana() != null ? predio.getTbManzana().getTbSectorComercial().getTbSectorComercialPK().getIdSectorComercial() : null, predio.getTbManzana() != null ? predio.getTbManzana().getTbManzanaPK().getIdManzana() : null, predio.getLote(), predio.getSublote(), predio.getTbManzana() != null ? predio.getTbManzana().getTbManzanaPK().getIdProvincia() : null, predio.getTbManzana() != null ? predio.getTbManzana().getTbManzanaPK().getIdDistrito() : null, predio.getDireccionPredioConjunta(), predio.getIdEstadoPredioT(), numVia, numZona));
                    }
                    return JSONSerializer.toJSON(listaTOPredios).toString();//Utiles_Convert_Entidad_TO.convierteSuministroToAdministrarSuministroTO(suministro, listaUnidadUso, listaSumiUsuario, tbConexionAgua, tbConexionDesague);
                }
            } catch (NoResultException e) {
                rpta = "EXCEPCI&Oacute;N****: No hay Predios con este Código Catastral";
            } catch (Exception ex) {
                rpta = "EXCEPCI&Oacute;N****: " + ex.toString();
            }
        }
        return rpta;
    }

    @RequestMapping(value = "GenerarReporteCatastro.htm")
    public @ResponseBody
    String GenerarReporteCatastro(ModelMap modelo, HttpServletRequest req, HttpServletResponse res) throws Exception {
        String parametros_request = Util_Request.getString(req, "parametros");
        JSONArray array_parametros = JSONArray.fromObject(parametros_request);
        int nro_rep = Util_Request.getInt(req, "nro_rep");
        Map parametros = Utiles_Varios.obtenerParametrosRequestFromArrayJSON(array_parametros);

        try {
            parametros.put("SUBREPORT_DIR", helper.Utiles_Recursos.getSUBREPORT_DIR());
            verlog.debug(">>>>>>>>>>>>>" + parametros.toString());
            String format = Util_Request.getString(req, "format");
            if (format.equals("xls")) {
                parametros.put("flag_excel", true);
            } else if (format.equals("pdf")) {
                parametros.put("flag_excel", false);
            }
            switch (nro_rep) {
                case 1: {
                    if (!Boolean.parseBoolean(parametros.get("impresion_masiva").toString())) {
                        boolean permitirAnulados = true;
                        TbSuministro suministro = delegateCatastro.buscarSuministro(Long.parseLong(parametros.get("num_inscripcion").toString()), permitirAnulados);
                        if (suministro != null) {
                            parametros.put("num_inscripcion", suministro.getNumInscripcion());
                            visualizarReporteWeb(parametros, "Rep_Cat_FichaCatastralCuentaCorriente", req, res, "FICHA CATASTRAL - SUMINISTRO: " + suministro.getNumInscripcion());
                        }
                    } else {
                        visualizarReporteWeb(parametros, "Rep_Ca_Fichas_Catastrales_Masivas", req, res, "FICHAS CATASTRALES MASIVAS");//fichas catastrales masivas
                    }
                }
                break;
                case 2:
//                    String nameReport = Boolean.valueOf(parametros.get("flagFichaMultifamiliarPrincipal").toString()) ? "Rep_Ca_Ficha_Catastal_Multi_Princ" : "Rep_Ca_Ficha_Catastal_Uni";
                    visualizarReporteWeb(parametros, "Rep_Cat_FichaCatastralEnBlanco", req, res, "Ficha Catastral en Blanco");
                    break;
                case 3:
                    visualizarReporteWeb(parametros, "Rep_Ca_Conexion_Estado_Tipo", req, res, "RESUMEN ESTADO_PREDIO TIPO_SERVICIO " + (parametros.get("id_provincia").equals("0") ? "*" : "" + parametros.get("id_provincia"))
                            + "-" + (parametros.get("id_distrito").equals("0") ? "*" : "" + parametros.get("id_distrito")));//prov,dist
                    break;
                case 4://
                    visualizarReporteWeb(parametros, "Rep_Ca_UnidadUso_Categoria", req, res, "UNIDADES USO POR CATEGORIAS " + (parametros.get("id_provincia").equals("0") ? "*" : "" + parametros.get("id_provincia")) + "-"
                            + (parametros.get("id_distrito").equals("0") ? "*" : "" + parametros.get("id_distrito")) + "-" + ((!parametros.get("id_distrito").equals("0") && !parametros.get("id_sector").equals("0")) ? "" + parametros.get("id_sector") : "*"));//prov,dist,sector
                    break;
                case 5:
                    visualizarReporteWeb(parametros, "Rep_Ca_Suministro_Detalle", req, res, "DETALLE DE SUMINISTROS");//varios
                    verlog.debug("detalle_suministro");
                    break;
                case 6://
                    visualizarReporteWeb(parametros, "Rep_Ca_Suministro_Cat_SubCat", req, res, "CANT. SUMINISTROS POR CATEGORIA_SUBCATEGORIA " + (parametros.get("id_provincia").equals("0") ? "*" : "" + parametros.get("id_provincia")) + "-"
                            + (parametros.get("id_distrito").equals("0") ? "*" : "" + parametros.get("id_distrito")) + "-" + ((!parametros.get("id_distrito").equals("0") && !parametros.get("id_sector").equals("0")) ? "" + parametros.get("id_sector") : "*"));//prov,dist,sector
                    break;
                case 7://
                    visualizarReporteWeb(parametros, "Rep_Ca_ConexionAguaDiametro", req, res, "CANT. SUMINISTROS POR DIAMETRO_CONEXION_AGUA");//prov,dist,sector,tipo_sumin, situacion_conexion
                    break;
                case 8://
                    if (parametros.get("id_usuario") != null && parametros.get("id_usuario").toString().length() > 0) {
                        visualizarReporteWeb(parametros, "Rep_CA_CambioDatosByFechaUsuario", req, res, "CANT. CAMBIO DE DATOS POR FECHA USUARIO");
                    } else {
                        visualizarReporteWeb(parametros, "Rep_Ca_CambioDatosByFecha", req, res, "CANT. CAMBIO DE DATOS POR FECHA");
                    }
                    break;
                case 9://
                    visualizarReporteWeb(parametros, "Rep_Ca_Suministro_Ciclo", req, res, "CANT. SUMINISTROS POR CICLOS");//prov,dist,sector,tipo_sumin
                    break;
                case 10://
                    visualizarReporteWeb(parametros, "Rep_Ca_ConexionesMatCaja", req, res, "CANT. SUMINISTROS POR MATERIAL CAJA " + (parametros.get("id_provincia").equals("0") ? "*" : "" + parametros.get("id_provincia")) + "-"
                            + (parametros.get("id_distrito").equals("0") ? "*" : "" + parametros.get("id_distrito")) + "-" + ((!parametros.get("id_distrito").equals("0") && !parametros.get("id_sector").equals("0")) ? "" + parametros.get("id_sector") : "*"));//prov,dist,sector,tipo_sumin
                    break;
                case 11://
                    visualizarReporteWebPorTipoDoc(format, parametros, "Rep_Ca_Suministros_Anulados", req, res, "SUMINISTROS ANULADOS");//prov,dist
                    break;
                case 12://
                    visualizarReporteWebPorTipoDoc(format, parametros, "Rep_CA_ConsultaSumPorCodCat", req, res, "CONSULTA SUMINISTROS POR COD.CATASTRAL");
                    break;
                case 13://
                    visualizarReporteWeb(parametros, "Rep_CA_CambioDatosSuministroByFecha", req, res, "SUMINISTROS MODIFICADOS POR FECHA");//prov,dist
                    break;
                case 14://
                    visualizarReporteWebPorTipoDoc(format, parametros, "Rep_Ca_DetallePrediosPorEstado", req, res, "DETALLE DE PREDIOS POR ESTADO");//prov,dist
                    break;
                case 15:
                case 17:
                case 18:
                    String descripcion_provincia = servicioUsuario.getUsuarioLogueadoDescripcionProvincia();
                    String descripcion_distrito = servicioUsuario.getUsuarioLogueadoDescripcionDistrito();
                    parametros.put("descripcion_provincia", descripcion_provincia);
                    parametros.put("descripcion_distrito", descripcion_distrito);
                    Calendar calMin = Calendar.getInstance();
                    calMin.set(Calendar.YEAR, (Integer.parseInt(parametros.get("anio_inferior").toString())));
                    calMin.set(Calendar.MONTH, (Integer.parseInt(parametros.get("mes_inferior").toString()) - 1));
                    calMin.set(Calendar.DAY_OF_MONTH, calMin.getActualMinimum(Calendar.DAY_OF_MONTH));
                    Calendar calSup = Calendar.getInstance();
                    calSup.set(Calendar.YEAR, (Integer.parseInt(parametros.get("anio_superior").toString())));
                    calSup.set(Calendar.MONTH, (Integer.parseInt(parametros.get("mes_superior").toString()) - 1));
                    calSup.set(Calendar.DAY_OF_MONTH, calSup.getActualMaximum(Calendar.DAY_OF_MONTH));
                    parametros.put("fecha_inicio", calMin.getTime());
                    parametros.put("fecha_fin", calSup.getTime());

                    switch (nro_rep) {
                        case 15:
                            visualizarReporteWeb(parametros, "Rep_Cat_SolFactPerProvDist", req, res, "DETALLE DE FACTIBILIDADES");//prov,dist
                            break;
                        case 17:
                            visualizarReporteWeb(parametros, "Rep_Cat_SolResultadoFact", req, res, "DETALLE DE FACTIBILIDADES NEGATIVAS");//prov,dist
                            break;
                        case 18:
                            visualizarReporteWeb(parametros, "Rep_Cat_SolFactibilidadAnulada", req, res, "DETALLE DE FACTIBILIDADES ANULADAS");//prov,dist
                            break;
                    }
                    break;
                case 16:
                    visualizarReporteWeb(parametros, "Rep_Cat_SuministrosParaDescuentoPlanilla", req, res, "Suministros para Decuentos por Planilla");//prov,dist
                    break;
                case 19:
                    visualizarReporteWeb(parametros, "Rep_Ca_Suministros_por_Usuario", req, res, "Suministros por Usuario");//prov,dist
                    break;
                case 20:
                    visualizarReporteWebPorTipoDoc(format, parametros, "Rep_Ca_Suministro_Detalle_Caract", req, res, "DETALLE DE CARACTERISTICAS SUMINISTROS");//varios
                    break;
                case 21:
                    visualizarReporteWeb(parametros, "Rep_Cat_Padron_Conexiones", req, res, "PADRON DE CONEXIONES CON DEUDA");
                    break;
                case 22:
                    parametros.put("conexion", 1); //conexion 1 es vegetativa
                    visualizarReporteWeb(parametros, "Rep_Cat_Conexiones_Vegetativas", req, res, "CONEXIONES VEGETATIVAS");
                    break;
                case 23:
                    parametros.put("conexion", 2); //conexion 1 es endogena
                    visualizarReporteWeb(parametros, "Rep_Cat_Conexiones_Endogenas", req, res, "CONEXIONES ENDOGENAS");
                    break;
                case 24:
                    visualizarReporteWeb(parametros, "Rep_Cat_ResumenConexiones", req, res, "RESUMEN DE CONEXIONES");
                    break;
                case 25:
                    visualizarReporteWebPorTipoDoc(format, parametros, "Rep_ConexionesNuevasInstaladas", req, res, "Conexiones Nuevas Instaladas");
                    break;
                case 26:
                    parametros.put("id_periodo_anio", parametros.get("v_anio"));
                    parametros.put("id_periodo_mes", parametros.get("v_mes"));
                    visualizarReporteWeb(parametros, "Rep_Mac_SolicitudesByPeriodoServicio", req, res, "Solicitudes por Periodo Servicio");
                    break;
                case 27:
                    visualizarReporteWeb(parametros, "Rep_Cat_HorarioServicioAguaXZona", req, res, "Horario de Distribucion de Servicio de Agua por Zona");
                    break;
                case 28:
                    if (format.equals("xls")) {
                    parametros.put("flag_excel", true);
                    visualizarReporteWebPorTipoDoc("xls", parametros, "Rep_Op_Sector_Agua_Zonas_H", req, res, "Reporte de Horarios de Suministros por sectores operacionales y zonas excel");
                    } else if (format.equals("pdf")) {
                    visualizarReporteWeb(parametros, "Rep_Op_Sector_Agua_Zonas", req, res, "Reporte de Horarios de Suministros por sectores operacionales y zonas");
                    }
                    break;
                case 29:
                    parametros.put("flag_excel", true);
                    visualizarReporteWebPorTipoDoc("xls", parametros, "Rep_Cat_HistoricoSolicitudesAccesoAServicios", req, res, "Hist&oacute;rico de solicitudes de acceso a los servicios");
                    break;
                case 30:
                    switch (Integer.parseInt(parametros.get("operacion").toString())) {
                        case 1:
                            visualizarReporteWebPorTipoDoc(format, parametros, "Rep_Cat_CambiosDeNombreByPeriodo", req, res, "REPORTE DE CAMBIO DE TITULAR DE SUMINISTRO POR PERIODO");
                            break;
                        case 2:
                            visualizarReporteWebPorTipoDoc(format, parametros, "Rep_Cat_CambiosDeCategoriaByPeriodo", req, res, "REPORTE DE CAMBIO DE CATEGORIA DE SUMINISTRO POR PERIODO");
                            break;
                    }
                    break;
                case 31:
                    Integer tipoFecha = Integer.parseInt(parametros.get("tipo_fecha").toString());
                    visualizarReporteWebPorTipoDoc(format, parametros, ((tipoFecha == 1 || tipoFecha == 2) ? "Rep_Cat_Factibilidades" : "Rep_Cat_Rep_Factibilidad"), req, res, "REPORTE DE FACTIBILIDADES");
                    break;
                case 32:
                    if (format.equals("xls")) {
                        visualizarReporteWebPorTipoDoc(format, parametros, "Rep_Cat_SuministrosConVMAtoExcel", req, res, "REPORTE DE SUMINISTROS CON VMA");
                    } else if (format.equals("pdf")) {
                        visualizarReporteWebPorTipoDoc(format, parametros, "Rep_Cat_SuministrosConVMA", req, res, "REPORTE DE SUMINISTROS CON VMA");
                    }
                    break;
                case 33:
                    visualizarReporteWebPorTipoDoc(format, parametros, "Rep_Cat_FichasCatastralesRegistradas", req, res, "REPORTE DE FICHAS CATASTRALES REGISTRADAS");
                    break;
                case 34:
                    visualizarReporteWebPorTipoDoc(format, parametros, "Rep_Cat_consumo_eps", req, res, "REPORTE CONSUMOS DE AGUA EPS");
                    break;                
                case 35:
                    visualizarReporteWebPorTipoDoc(format, parametros, "Rep_Cat_InformeTipoUnidadesUso", req, res, "INFORME DE TIPO Y UNIDADES DE USO POR USUARIO");
                    break;   
                case 36:
                    visualizarReporteWebPorTipoDoc(format, parametros, "Rep_Cat_SuministrosSubsidiados", req, res, "SUMINISTROS SUBSIDIADOS");
                    break;
                case 37:
                    visualizarReporteWebPorTipoDoc(format, parametros, "Rep_Cat_SeguimientoSolicitudCambioNombre", req, res, "CAMBIO DE NOMBRE");
                    break;      
            }
        } catch (Exception ex) {
            verlog.warn(ex.toString(), ex);
            verlog.warn("GenerarReporteCatastro.htm", ex);
        }
        return "#";
    }

    public void visualizarReporteWeb(Map parametros, String nomReporte, HttpServletRequest req, HttpServletResponse res, String fileName) {
        try {
            String name = (fileName != null && fileName != "") ? fileName : "reporte";
            this.generarReporteWeb("pdf", parametros, nomReporte + ".jasper", req, res, name);
        } catch (Exception ex) {
        }
    }

    public void visualizarReporteWebPorTipoDoc(String tipo, Map parametros, String nomReporte, HttpServletRequest req, HttpServletResponse res, String fileName) {
        try {
            String name = (fileName != null && fileName != "") ? fileName : "reporte";
            this.generarReporteWeb(tipo, parametros, nomReporte + ".jasper", req, res, name);
        } catch (Exception ex) {
        }
    }

    public void generarReporteWeb(String tipo, Map<String, String> params, String reporte, HttpServletRequest req, HttpServletResponse res, String fileName) throws ClassNotFoundException {
        if (tipo.trim().equalsIgnoreCase("pdf")) {
            tipo = "application/pdf";
        } else if (tipo.trim().equalsIgnoreCase("xls")) {
            tipo = "application/vnd.ms-excel";
        } else if (tipo.trim().equalsIgnoreCase("csv")) {
            tipo = "application/CSV";
        } else if (tipo.trim().equalsIgnoreCase("docx")) {
            tipo = "application/vnd.openxmlformats-officedocument.wordprocessingml.document";
        } else {
            tipo = "text/html";
        }
        try {
            JRExporter exporter = null;
            JasperPrint jasperPrint = delegateCM.generarReporte(reporte, params);
            HttpServletResponse response = res;
            HttpServletRequest request = req;
            if (req.getQueryString().indexOf("&visorpdf") == -1) response.setHeader("Content-Disposition", "attachment; filename=\"" + fileName + ".pdf\";");
            else response.setHeader("x-frame-options", "SAMEORIGIN");            
            response.setContentType(tipo);

            if ("application/pdf".equals(tipo)) {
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
            } else if ("application/CSV".equals(tipo)) {
                response.setHeader("Content-Disposition", "attachment; filename=\"" + fileName + ".csv\";");
                response.setContentType("application/CSV");
                exporter = new JRCsvExporter();
                exporter.setParameter(JRExporterParameter.JASPER_PRINT, jasperPrint);
                exporter.setParameter(JRExporterParameter.OUTPUT_STREAM, response.getOutputStream());
                exporter.setParameter(JRCsvExporterParameter.CHARACTER_ENCODING, "ISO-8859-1");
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
            verlog.warn("generarReporteWeb()", ex);
        }
    }

    @RequestMapping(value = "tienePredioPadre.htm")
    public @ResponseBody
    String tienePredioPadre(HttpServletRequest request) {
        try {
            int predio = Integer.parseInt(request.getParameter("predio"));
            TbPredio tbPredio = delegateCatastro.buscarPredio(predio);
            if (tbPredio != null) {
                int sublote_padre = 0;
                TbPredio tbPredioPadre;
                int idProvincia = tbPredio.getTbManzana().getTbManzanaPK().getIdDistrito();
                int idDistrito = tbPredio.getTbManzana().getTbManzanaPK().getIdProvincia();
                int idSectorComercial = tbPredio.getTbManzana().getTbManzanaPK().getIdSectorComercial();
                int idManzana = tbPredio.getTbManzana().getTbManzanaPK().getIdManzana();
                int lote = tbPredio.getLote();
                tbPredioPadre = delegateCatastro.buscarPredio(idProvincia, idDistrito, idSectorComercial, idManzana, lote, sublote_padre);
                if (tbPredioPadre != null) {
                    return "1"; // TIENE PREDIO PADRE
                } else {
                    return "2"; // NO TIENE PREDIO PADRE
                }
            } else {
                return "0";
            }
        } catch (NullPointerException ex) {

            return "***ERROR: " + ex.toString();
        } catch (NumberFormatException nfe) {
            return "***ERROR: " + nfe.toString();
        } catch (HibernateException he) {
            return "***ERROR: " + he.toString();
        } catch (Exception ex) {
            return "***ERROR: " + ex.toString();
        }
    }

    //NECESITA EL N&Uacute;MERO DE INSCRIPCI&Oacute;N DEL SUMINISTRO PADRE
    @RequestMapping(value = "verificarPredioAreaComunDisponible.htm")
    public @ResponseBody
    String verificarPredioAreaComunDisponible(HttpServletRequest request) {
        JSONObject json = new JSONObject();
        try {
            long num_inscripcion = Long.parseLong(request.getParameter("num_inscripcion"));
            boolean permitirAnulados = false;
            TbSuministro tbSuministro = delegateCatastro.buscarSuministro(num_inscripcion, permitirAnulados);
            if (tbSuministro != null) {
                int idProvincia = tbSuministro.getIdProvincia();
                int idDistrito = tbSuministro.getIdDistrito();
                int idSector = tbSuministro.getIdSector();
                int idManzana = tbSuministro.getIdManzana();
                int lote = tbSuministro.getLote();
                int sublote = 1;

                TbPredio areaComun = delegateCatastro.buscarPredio(idProvincia, idDistrito, idSector, idManzana, sublote, sublote);
                if (areaComun != null) {
                    json.put("sublote", sublote);
                    json.put("direccion", areaComun.getDireccionPredioConjunta());
                    json.put("numpredio", areaComun.getNumPredio());
                    return json.toString();
                } else {
                    return "1";
                }
            } else {
                return "0";
            }
        } catch (NullPointerException ex) {

            return "***ERROR: " + ex.toString();
        } catch (NumberFormatException nfe) {
            return "***ERROR: " + nfe.toString();
        } catch (HibernateException he) {
            return "***ERROR: " + he.toString();
        } catch (Exception ex) {
            return "***ERROR: " + ex.toString();
        }
    }

    @RequestMapping(value = "mostrarSuministroUsuarios.htm")
    public @ResponseBody
    String cargarListaSuministroUsuario(ModelMap modelo, HttpServletRequest request) throws Exception {
        String codigoSumi = request.getParameter("numInscri").toString().trim();
        TO_Respuesta respuesta = new TO_Respuesta();
        if (codigoSumi.length() > 0) {
            try {
                TO_AdministrarSuministro to_AdministrarSuministro = delegateCatastro.cargarListaSuministroUsuario(Long.parseLong(codigoSumi));
                if (to_AdministrarSuministro == null) {
                    respuesta.setMensaje("NO TIENE RESPONSABLE(S) ASIGNADO(S)");
                } else {
                    respuesta.setMensaje(to_AdministrarSuministro.getListaSumiUsu().size() + " RESPONSABLE(S) ENCONTRADO(S)");
                    respuesta.setId(TO_Respuesta.EXITO);
                    respuesta.setData(JSONSerializer.toJSON(to_AdministrarSuministro).toString());
                }
            } catch (ExceptionComercial ec) {
                respuesta.setId(TO_Respuesta.FRACASO);
                respuesta.setMensaje(ec.toString());
                verlog.warn("mostrarSuministroUsuarios.htm --------- " + ec.getMessage(), ec);
            } catch (Exception ex) {
                respuesta.setMensaje("EXCEPCION: " + ex.toString());
                respuesta.setId(TO_Respuesta.ERROR_EXCEPCION);
            }
        }

        return JSONSerializer.toJSON(respuesta).toString();
    }

    @RequestMapping(value = "buscarInfoSuministro.htm")
    public @ResponseBody
    String buscarInfoSuministro(ModelMap modelo, HttpServletRequest request) throws Exception {
        TO_Respuesta respuesta = new TO_Respuesta();
        try {
            long numInscricion = Util_Request.getLong(request, "numInscripcion");
            TO_SuministroHeader buscarInfoSuministro = delegateCatastro.buscarInfoSuministro(numInscricion);
            respuesta.setMensaje("SUMINISTRO ENCONTRADO");
            respuesta.setId(TO_Respuesta.EXITO);
            respuesta.setData(JSONSerializer.toJSON(buscarInfoSuministro).toString());
        } catch (ExceptionComercial ec) {
            respuesta.setId(TO_Respuesta.FRACASO);
            respuesta.setMensaje(ec.toString());
            verlog.warn("buscarInfoSuministro.htm --------- " + ec.getMessage(), ec);
        } catch (Exception ex) {
            respuesta.setMensaje("EXCEPCION " + ex.toString());
            respuesta.setId(TO_Respuesta.ERROR_EXCEPCION);
            verlog.warn("buscarInfoSuministro.htm --------- " + ex.getMessage(), ex);
        }

        return JSONSerializer.toJSON(respuesta).toString();
    }

    @RequestMapping(value = "buscarInfoRptaSimpleSolicitud.htm")
    public @ResponseBody
    String buscarInfoRptaSimpleSolicitud(ModelMap modelo, HttpServletRequest request) throws Exception {
        TO_Respuesta respuesta = new TO_Respuesta();
        try {
            long numSolicitud = Util_Request.getLong(request, "numSolicitud");
            SolicitudSuministro solicitudSuministro = delegateCatastro.buscarInfoRptaSimpleSolicitud(numSolicitud);
            respuesta.setMensaje("SOLICITUD ENCONTRADA");
            respuesta.setId(TO_Respuesta.EXITO);
            respuesta.setData(JSONSerializer.toJSON(solicitudSuministro).toString());
        } catch (ExceptionComercial ec) {
            respuesta.setId(TO_Respuesta.FRACASO);
            respuesta.setMensaje(ec.toString());
            verlog.warn("buscarInfoRptaSimpleSolicitud.htm --------- " + ec.getMessage(), ec);
        } catch (Exception ex) {
            respuesta.setMensaje("EXCEPCION " + ex.toString());
            respuesta.setId(TO_Respuesta.ERROR_EXCEPCION);
            verlog.warn("buscarInfoRptaSimpleSolicitud.htm --------- " + ex.getMessage(), ex);
        }

        return JSONSerializer.toJSON(respuesta).toString();
    }

    @RequestMapping(value = "darRespuestaCambioTitular.htm")
    public @ResponseBody
    String darRespuestaCambioTitular(ModelMap modelo, HttpServletRequest request) throws Exception {
        TO_Respuesta respuesta = new TO_Respuesta();
        try {
            Boolean rpta = Util_Request.getBoolean(request, "respuesta");
            long numSolicitud = Util_Request.getLong(request, "numSolicitud");
            String razon = Util_Request.getString(request, "razon");
            delegateCatastro.darRespuestaCambioTitular(rpta, numSolicitud, razon);
            respuesta.setMensaje("SE HA DADO RESPUESTA A LA SOLICITUD");
            respuesta.setId(TO_Respuesta.EXITO);
        } catch (ExceptionComercial ec) {
            respuesta.setId(TO_Respuesta.FRACASO);
            respuesta.setMensaje(ec.toString());
            verlog.warn("darRespuestaCambioTitular.htm --------- " + ec.getMessage(), ec);
        } catch (Exception ex) {
            respuesta.setMensaje("EXCEPCION " + ex.toString());
            respuesta.setId(TO_Respuesta.ERROR_EXCEPCION);
        }

        return JSONSerializer.toJSON(respuesta).toString();
    }

    @RequestMapping(value = "realizarCambioTitular.htm")
    public @ResponseBody
    String realizarCambioTitular(ModelMap modelo, HttpServletRequest request) throws Exception {
        TO_Respuesta respuesta = new TO_Respuesta();
        try {
            long numSolicitud = Util_Request.getLong(request, "numSolicitud");
            delegateCatastro.realizarCambioTitular(numSolicitud);
            respuesta.setMensaje("SE HA REALIZADO EL CAMBIO DE NOMBRE Y RAZON SOCIAL");
            respuesta.setId(TO_Respuesta.EXITO);
        } catch (ExceptionComercial ec) {
            respuesta.setId(TO_Respuesta.FRACASO);
            respuesta.setMensaje(ec.toString());
            verlog.warn("realizarCambioTitular.htm --------- " + ec.getMessage(), ec);
        } catch (Exception ex) {
            respuesta.setMensaje("EXCEPCION " + ex.toString());
            respuesta.setId(TO_Respuesta.ERROR_EXCEPCION);
            verlog.warn("realizarCambioTitular.htm --------- " + ex.getMessage(), ex);
            ex.printStackTrace();
        }

        return JSONSerializer.toJSON(respuesta).toString();
    }

    //
    //NECESITA EL N&Uacute;MERO DE INSCRIPCI&Oacute;N DEL SUMINISTRO PADRE
    @RequestMapping(value = "obtenerPrediosHijosDeSuministro.htm")
    public @ResponseBody
    String obtenerPrediosHijosDeSuministro(HttpServletRequest request) {
        JSONObject json = new JSONObject();
        try {
            long num_inscripcion = Long.parseLong(request.getParameter("num_inscripcion"));
            boolean permitirAnulados = false;
            TbSuministro tbSuministro = delegateCatastro.buscarSuministro(num_inscripcion, permitirAnulados);
            if (tbSuministro != null) {
                int idProvincia = tbSuministro.getIdProvincia();
                int idDistrito = tbSuministro.getIdDistrito();
                int idSector = tbSuministro.getIdSector();
                int idManzana = tbSuministro.getIdManzana();
                int lote = tbSuministro.getLote();
                int sublote = 1;
                List<ca_TableBeanBinding_Predio_lote> prediosxLote = delegateCatastro.getPrediosxLote(idProvincia, idDistrito, idSector, idManzana, lote);
                if (prediosxLote == null) {
                    return "***ERROR:NULL";
                } else if (prediosxLote.size() > 0) {
                    return JSONSerializer.toJSON(prediosxLote).toString();
                } else {
                    return "***ERROR:VACIO";
                }
            } else {
                return "***ERROR:SUMINISTRO NO EXISTE";//NO EXISTE SUMINISTRO
            }
        } catch (NullPointerException ex) {

            return "***ERROR: " + ex.toString();
        } catch (NumberFormatException nfe) {
            return "***ERROR: " + nfe.toString();
        } catch (HibernateException he) {
            return "***ERROR: " + he.toString();
        } catch (Exception ex) {
            return "***ERROR: " + ex.toString();
        }
    }

    @RequestMapping(value = "actualizarSuministroUsuario.htm")
    public @ResponseBody
    String actualizarSuministroUsuario(ModelMap modelo, HttpServletRequest request) {
        String rpta = null;
        TO_Respuesta respuesta = new TO_Respuesta();
        try {
            boolean band_instr = false;//bandera para saber si actualizamos o insertamos al cliente

            long num_inscripcion = Util_Request.getLong(request, "numInscri");
            int num_SuminUsuario = request.getParameter("numSumiUsu").equals("POR GENERAR") ? 0 : Integer.parseInt(request.getParameter("numSumiUsu"));
            int idTipoResponsable = Util_Request.getInt(request, "idTipoResponsable");
            String idTipoDocu = Util_Request.getString(request, "idTipoDocu");
            String idCliente = Util_Request.getString(request, "idCliente");

            boolean updateSuministro = false;
            JSONArray arrayUnidUso = JSONArray.fromObject(request.getParameter("listSumiUsuario"));
            JSONObject obj_json = arrayUnidUso.getJSONObject(0);

            TbCliente propietario = null;
            TbCliente tbCliente = null;
            boolean permitirAnulados = false;
            TbSuministro suministro = delegateCatastro.buscarSuministro(num_inscripcion, permitirAnulados);
            String usuarioAlreadyAsignado = delegateCatastro.findSumiTitularByNumInscripcionIdCliente(String.valueOf(num_inscripcion), idCliente.trim());
            if (usuarioAlreadyAsignado == null) {
                if (idTipoResponsable == 1) {

                    propietario = delegateCatastro.buscarPropietario(num_inscripcion);
                    if (propietario != null) {
                        respuesta.setMensaje("EL SUMINISTRO YA TIENE ASIGNADO UN PROPIETARIO. DAR DE BAJA AL PROPIETARIO PARA ASIGNAR UNO NUEVO ");
                        respuesta.setId(TO_Respuesta.FRACASO);
                    } else {
                        updateSuministro = true;
                        tbCliente = delegateCatastro.buscarCliente(new TbClientePK(idTipoDocu, idCliente));
                        suministro.setDireccionTitularSuministro(tbCliente.getTbClienteDireccion().getDireccion());

                        suministro.setNombreTitularSuministro(tbCliente.getNombreCompleto());
                        TbSuministroTitular sumUsu = null;
                        sumUsu = delegateCatastro.buscarSuministroUsuario(num_SuminUsuario);

                        if (sumUsu == null) {
                            sumUsu = new TbSuministroTitular();
                            sumUsu.setFechaAlta(Calendar.getInstance().getTime());
                            sumUsu.setHabilitado(true);
                            sumUsu.setIdProvincia(Util_Request.getInt(request, "idProvincia"));
                            sumUsu.setIdDistrito(Util_Request.getInt(request, "idDistrito"));
                            sumUsu.setIdUsuarioRegistroAlta(servicioUsuario.getDniUsuario());
                        } else if (sumUsu.getHabilitado()) {
                            sumUsu.setFechaBaja(Calendar.getInstance().getTime());
                            sumUsu.setHabilitado(false);
                            sumUsu.setIdUsuarioRegistroBaja(servicioUsuario.getDniUsuario());
                            delegateCatastro.guardarOrUpdateSuministroUsuario(sumUsu, suministro, updateSuministro);
                        }
                        sumUsu.setIdTipoResponsableT(Util_Request.getString(request, "idTipoResponsable"));
                        sumUsu.setTbCliente(tbCliente);
                        sumUsu.setTbSuministro(new TbSuministro(num_inscripcion));
                        delegateCatastro.guardarOrUpdateSuministroUsuario(sumUsu, suministro, updateSuministro);
                        respuesta.setMensaje("SE GUARDO SATISFACTORIAMENTE AL RESPONSABLE ");
                        respuesta.setId(TO_Respuesta.EXITO);
                    }
                } else {
                    tbCliente = delegateCatastro.buscarCliente(new TbClientePK(idTipoDocu, idCliente));
                    TbSuministroTitular sumUsu = null;
                    sumUsu = delegateCatastro.buscarSuministroUsuario(num_SuminUsuario);

                    if (sumUsu == null) {
                        sumUsu = new TbSuministroTitular();
                        sumUsu.setFechaAlta(Calendar.getInstance().getTime());
                        sumUsu.setHabilitado(true);
                        sumUsu.setIdProvincia(Util_Request.getInt(request, "idProvincia"));
                        sumUsu.setIdDistrito(Util_Request.getInt(request, "idDistrito"));
                        sumUsu.setIdUsuarioRegistroAlta(servicioUsuario.getDniUsuario());
                    } else if (sumUsu.getHabilitado()) {
                        sumUsu.setFechaBaja(Calendar.getInstance().getTime());
                        sumUsu.setHabilitado(false);
                        sumUsu.setIdUsuarioRegistroBaja(servicioUsuario.getDniUsuario());
                        delegateCatastro.guardarOrUpdateSuministroUsuario(sumUsu, suministro, updateSuministro);
                    }
                    sumUsu.setIdTipoResponsableT(Util_Request.getString(request, "idTipoResponsable"));
                    sumUsu.setTbCliente(tbCliente);
                    sumUsu.setTbSuministro(new TbSuministro(num_inscripcion));
                    delegateCatastro.guardarOrUpdateSuministroUsuario(sumUsu, suministro, updateSuministro);
                    respuesta.setMensaje("SE GUARDO SATISFACTORIAMENTE AL RESPONSABLE ");
                    respuesta.setId(TO_Respuesta.EXITO);
                }
            } else {
                respuesta.setMensaje("EL USUARIO YA ESTA ASIGNADO A ESTE SUMINISTRO COMO " + usuarioAlreadyAsignado);
                respuesta.setId(TO_Respuesta.FRACASO);
            }

        } catch (ExceptionComercial ex) {
            respuesta.setMensaje(ex.toString());
            respuesta.setId(TO_Respuesta.FRACASO);
        } catch (Exception ex) {

            respuesta.setMensaje("EXCEPCION: " + ex.toString());
            respuesta.setId(TO_Respuesta.ERROR_EXCEPCION);
        }

        return JSONSerializer.toJSON(respuesta).toString();
    }

    @RequestMapping(value = "darBajaSumiUsuario.htm")
    public @ResponseBody
    String darBajaSumiUsuario(ModelMap modelo, HttpServletRequest request) throws Exception {
        String rpta = null;
        String codigoSumi = request.getParameter("idSuministro").toString().trim();
        String numAutoSuministroUsuario = request.getParameter("numAuto").toString().trim();
        TbSuministroTitular tbSuministroUsuario;
        TO_Respuesta respuesta = new TO_Respuesta();
        boolean bandera = false;
        boolean permitirAnulados = false;
        if (codigoSumi.length() > 0) {
            try {
                tbSuministroUsuario = delegateCatastro.buscarSuministroUsuario(Integer.parseInt(numAutoSuministroUsuario));
                TbSuministro suministro = delegateCatastro.buscarSuministro(Long.parseLong(codigoSumi), permitirAnulados);
                boolean updateSuministro = false;
                if (tbSuministroUsuario != null) {
                    try {
                        tbSuministroUsuario.setHabilitado(false);
                        tbSuministroUsuario.setFechaBaja(Calendar.getInstance().getTime());
                        tbSuministroUsuario.setIdUsuarioRegistroBaja(servicioUsuario.getDniUsuario());
                        if (tbSuministroUsuario.getIdTipoResponsableT().trim().compareToIgnoreCase(Parametro.IdTipoResponsableT_PROPIETARIO.toString()) == 0) {
                            updateSuministro = true;
                            suministro.setDireccionTitularSuministro("");
                            suministro.setNombreTitularSuministro("");
                        }
                        bandera = delegateCatastro.guardarOrUpdateSuministroUsuario(tbSuministroUsuario, suministro, updateSuministro);
                        if (bandera) {
                            respuesta.setMensaje("SE DIO DE BAJA AL RESPONSABLE DE SUMINISTRO ");
                            respuesta.setId(TO_Respuesta.EXITO);
                        } else {
                            respuesta.setMensaje("NO SE PUDO DAR DE BAJA AL RESPONSABLE DE SUMINISTRO ");
                            respuesta.setId(TO_Respuesta.FRACASO);
                        }

                    } catch (Exception e) {

                        respuesta.setMensaje("EXCEPCION: " + e.toString());
                        respuesta.setId(TO_Respuesta.ERROR_EXCEPCION);
                    }

                } else {
                    respuesta.setMensaje("NO SE ENCONTR&Oacute; SUMINISTRO USUARIO ");
                    respuesta.setId(TO_Respuesta.FRACASO);
                }
            } catch (Exception ex) {

                respuesta.setMensaje("EXCEPCION: " + ex.toString());
                respuesta.setId(TO_Respuesta.ERROR_EXCEPCION);
            }
        }

        return JSONSerializer.toJSON(respuesta).toString();
    }

    //
    //NECESITA EL N&Uacute;MERO DE INSCRIPCI&Oacute;N DEL SUMINISTRO PADRE
    @RequestMapping(value = "obtenerDocumentosEscaneados.htm")
    public @ResponseBody
    String obtenerDocumentosEscaneados(HttpServletRequest request) {
        JSONObject json = new JSONObject();
        TO_Respuesta respuesta = new TO_Respuesta();
        try {
            Long num_inscripcion = Util_Request.getLong(request, "num_inscripcion");
            Long num_solicitud = Util_Request.getLong(request, "num_solicitud");

            List<ca_TableBeanBinding_Documento_Esc> documentoEsc = delegateCatastro.getDocumentoEsc(num_solicitud, num_inscripcion);
            JsonConfig jsonConfig = new JsonConfig();
            jsonConfig.setExcludes(new String[]{"fechaSubida"});
            JSON toJSON = JSONSerializer.toJSON(documentoEsc, jsonConfig);
            respuesta.setData(toJSON.toString());
            respuesta.setId(TO_Respuesta.EXITO);
            String documento = num_inscripcion == null ? "A LA SOLICITUD" : "AL SUMINISTRO";
            if (documentoEsc == null || documentoEsc.isEmpty()) {
                respuesta.setMensaje("NO SE HA ENCONTRADO DOCUMENTOS RELACIONADOS " + documento);
            } else {
                respuesta.setMensaje("SE HA ENCONTRADO " + documentoEsc.size() + " DOCUMENTO(S) RELACIONADO(S) " + documento);
            }
        } catch (ExceptionComercial ec) {
            respuesta.setId(TO_Respuesta.FRACASO);
            respuesta.setMensaje(ec.toString());
            verlog.warn("obtenerDocumentosEscaneados.htm --------- " + ec.getMessage(), ec);
        } catch (RuntimeException ex) {
            respuesta.setId(TO_Respuesta.FRACASO);
            respuesta.setMensaje(ex.toString());
            verlog.warn("ControladorCatastro -----> " + ex.toString(), ex);
        } catch (Exception ex) {
            respuesta.setId(TO_Respuesta.ERROR_EXCEPCION);
            respuesta.setMensaje(ex.toString());
            verlog.warn("ControladorCatastro -----> " + ex.toString(), ex);
        } finally {
            return JSONSerializer.toJSON(respuesta).toString();
        }
    }

    private void escribirArchivoEnCliente(String archivo, HttpServletResponse response) throws Exception {
        try {
            File file = new File(archivo);
            if (file.exists()) {
                FileInputStream fileIn = new FileInputStream(file);
                ServletOutputStream out = response.getOutputStream();
                response.setContentType("application/octet-stream");
                response.setHeader("Content-Disposition", "attachment;filename=" + file.getName());
                byte[] outputByte = new byte[512];
                int available = fileIn.available();
                int x = 0;
                while (fileIn.read(outputByte, 0, 512) != -1) {
                    if (x * 512 + 512 < available) {
                        out.write(outputByte, 0, 512);
                    } else {
                        out.write(outputByte, 0, available - x * 512);
                    }
                    x++;
                }
                fileIn.close();
                out.flush();
                out.close();
            } else {
                throw new Exception("ARCHIVO NO SE ENCUENTRA EN DIRECTORIO");
            }
        } catch (Exception e) {
            verlog.warn(e.toString(), e);
            verlog.warn("escribirArchivoEnCliente ----", e.getStackTrace());
            throw e;
        }
    }

    @RequestMapping(value = "descargarReciboFacturacion.htm")
    public @ResponseBody
    String descargarReciboFacturacion(HttpServletRequest request, HttpServletResponse response) throws Exception {
        try {
            long idReciboFacturacion = Util_Request.getLong(request, "idRecFac");
            TbReciboFacturacion tbReciboFacturacion = delegateMAC.buscarReciboFacturacion(idReciboFacturacion);
            if (tbReciboFacturacion == null) {
                throw new RuntimeException("RECIBO DE FACTURACION NO EXISTE");
            }
            if (tbReciboFacturacion.getTbSuministro() == null) {
                tbReciboFacturacion.setTbSuministro(new TbSuministro(idReciboFacturacion));
            }
            String archivo = controladorLibre.verReciboFacturacionWeb(tbReciboFacturacion);
            escribirArchivoEnCliente(archivo, response);
        } catch (Exception e) {
            verlog.warn(e.toString(), e);
            verlog.warn(" descargarReciboFacturacion.htm  ----", e.getStackTrace());
            throw e;
        }
        return "#";
    }

    @RequestMapping(value = "downloadDocumentoEsc.htm")
    public @ResponseBody
    String downloadDocumentoEsc(HttpServletRequest request, HttpServletResponse response) throws Exception {
        Fecha fecha = new Fecha(Calendar.getInstance().getTime(), Fecha.DATE_FORMAT_NOW_FILE);
        try {
            String archivo = Util_Request.getString(request, "id");
            String tipo = Util_Request.getString(request, "tipo");
            String numero = Util_Request.getString(request, "numero");
            String extension = "";
            String filename = "";
            int dotPos = archivo.lastIndexOf(".");
            extension = archivo.substring(dotPos);
            filename = numero + "_" + tipo + "_" + fecha.getFecha() + extension;
            filename = filename.replaceAll(" ", "");
            verlog.debug("origenDocAdjuntos:" + origenDocAdjuntos);
            String fullPath = origenDocAdjuntos + archivo;
            escribirArchivoEnCliente(fullPath, response);
        } catch (Exception e) {
            verlog.warn(e.toString(), e);
            verlog.warn(" downloadDocumentoEsc.htm ----", e.getStackTrace());
            throw e;
        }
        return "#";
    }

    @RequestMapping(value = "listasolpencat.htm")
    public @ResponseBody
    String listarSolicitudesPendientes(HttpServletRequest request) {
        TO_Respuesta respuesta = new TO_Respuesta();
        try {
            Long n = Util_Request.getLong(request, "insc");
            String idAreaSig = Util_Request.getString(request, "idAreaSig");
            //recibimos provincia distrito, fecha inicial y fecha final
            int idProvincia = Util_Request.getInt(request, "idProvincia");
            int idDistrito = Util_Request.getInt(request, "idDistrito");
            String fechaInicial = Util_Request.getString(request, "fechaInicial");
            fechaInicial = ((fechaInicial == null) ? ("") : (fechaInicial));
            String fechaFinal = Util_Request.getString(request, "fechaFinal");
            fechaFinal = ((fechaFinal == null) ? ("") : (fechaFinal));
            boolean todos = Util_Request.getBoolean(request, "todos");
            if (todos) {
                idAreaSig = "";
            }

            List<ca_TableBeanBinding_SolicitudesPendientes> listaPendienteses = delegateMAC.alertarSolicitudesPendientes(n, idAreaSig, idProvincia, idDistrito, fechaInicial, fechaFinal);

            if (listaPendienteses != null) {
                respuesta.setId(TO_Respuesta.EXITO);
                if (listaPendienteses.isEmpty()) {
                    if (n == -1) {
                        respuesta.setMensaje("NO EXISTEN SOLICITUDES PENDIENTES");
                    } else {
                        respuesta.setId(TO_Respuesta.FRACASO);
                        respuesta.setMensaje("NO SE ENCONTR&Oacute; LA SOLICITUD NUM. " + n);
                    }
                } else {
                    respuesta.setMensaje("SE ENCONTRARON " + listaPendienteses.size() + " SOLICITUD(ES)");
                }
                respuesta.setData(JSONSerializer.toJSON(listaPendienteses).toString());
            } else {
                respuesta.setId(TO_Respuesta.FRACASO);
                respuesta.setMensaje("NO SE OBTUVO RESULTADOS PARA LA SOLICITUD");
            }
        } catch (RuntimeException re) {
            respuesta.setId(TO_Respuesta.ERROR_EXCEPCION);
            respuesta.setMensaje(re.toString());
        } finally {
            return JSONSerializer.toJSON(respuesta).toString();
        }
    }

    @RequestMapping(value = "listarecorsol.htm")
    public @ResponseBody
    String listarecorsol(HttpServletRequest request) {
        TO_Respuesta respuesta = new TO_Respuesta();
        try {
            long numSolicitud = Long.parseLong(request.getParameter("numSol"));
            TO_RecorridoSolicitud recorridoSolicitud = delegateMAC.buscarRecorridoSolicitud(numSolicitud);
            if (recorridoSolicitud != null) {
                respuesta.setData(JSONSerializer.toJSON(recorridoSolicitud).toString());
                respuesta.setId(TO_Respuesta.EXITO);
                respuesta.setMensaje("SE ENCONTR&Oacute; " + recorridoSolicitud.getListSeguimientoSolicitud().size() + " RECORRIDO(S) PARA SOLICITUD " + numSolicitud);
            } else {
                respuesta.setId(TO_Respuesta.FRACASO);
                respuesta.setMensaje("RECORRIDO DE SOLICITUD NO ENCONTRADO");
            }
        } catch (ExceptionComercial ec) {
            respuesta.setId(TO_Respuesta.FRACASO);
            respuesta.setMensaje(ec.toString());
            verlog.warn("listarecorsol.htm --------- " + ec.getMessage(), ec);
        } catch (Exception e) {
            respuesta.setId(TO_Respuesta.ERROR_EXCEPCION);
            respuesta.setMensaje("OCURRIO UN ERROR AL BUSCAR");
            verlog.warn(e.getMessage(), e);
        } finally {
            return JSONSerializer.toJSON(respuesta).toString();
        }
    }

    @RequestMapping(value = "obtenerInfoSuministro.htm")
    public @ResponseBody
    String obtenerInfoSuministro(ModelMap modelo, HttpServletRequest request) {
        String numInscripcion = request.getParameter("numInscripcion");
        TbSuministro tbSuministro = new TbSuministro();
        TO_Respuesta respuesta = new TO_Respuesta();
        JSONObject json = new JSONObject();
        boolean est;
        try {
            long idSuministro = Long.parseLong(numInscripcion);
            boolean permitirAnulados = false;
            tbSuministro = delegateCatastro.buscarSuministro(idSuministro, permitirAnulados);
            if (tbSuministro != null) {
                String codCat = tbSuministro.getIdProvincia() + "-" + tbSuministro.getIdDistrito() + "-" + tbSuministro.getIdSector() + "-" + tbSuministro.getIdManzana() + "-" + tbSuministro.getLote() + "-" + tbSuministro.getSublote();
                json.put("numInscripcion", numInscripcion);
                json.put("cod_cat", codCat);
                json.put("direccion", tbSuministro.getDireccionPredio());
                json.put("nombre", tbSuministro.getNombreTitularSuministro());
                respuesta.setId(TO_Respuesta.EXITO);
                respuesta.setData(JSONSerializer.toJSON(json).toString());
                respuesta.setMensaje("SE ENCONTR&Oacute; COINCIDENCIA");
            } else {
                respuesta.setId(TO_Respuesta.FRACASO);
                respuesta.setMensaje("SUMINISTRO NO EXISTE");
            }
        } catch (Exception e) {
            respuesta.setId(TO_Respuesta.ERROR_EXCEPCION);
            respuesta.setMensaje(e.toString());
        }

        return JSONSerializer.toJSON(respuesta).toString();

    }

    @RequestMapping(value = "mostrarClientesUnidadesUso.htm")
    public @ResponseBody
    String cargarListaClientesUnidadesUso(ModelMap modelo, HttpServletRequest request) throws Exception {
        String rpta = null;
        String codigoSumi = request.getParameter("numInscri").toString().trim();
        String numUnidadUso = request.getParameter("numUnidad").toString().trim();
        List<TbUnidadUsoCliente> listaClienteUnidadUso = null;
        List<TO_TableBeanBinding_Cliente_UnidadUso> listaTOClienteUnidadUso = new ArrayList(1);
        if (codigoSumi.length() > 0) {
            try {
                listaClienteUnidadUso = delegateCatastro.getListaClientesByUnidadUso(Integer.parseInt(numUnidadUso), Long.parseLong(codigoSumi));
                if (listaClienteUnidadUso != null) {
                    listaTOClienteUnidadUso = helper.Utiles_Convert_Entidad_TO.convierteListaClienteUnidadUsoATO(listaClienteUnidadUso, servicioDescObjetoTipo);
                }
                return JSONSerializer.toJSON(listaTOClienteUnidadUso).toString();

            } catch (NoResultException e) {
                rpta = "EXCEPCI&Oacute;N****: Unidad de uso no existe";
            } catch (Exception ex) {

                rpta = "EXCEPCI&Oacute;N****: " + ex.toString();
            }
        }
        return rpta;
    }

    @RequestMapping(value = "GenerarReporteCambioCodCatastral.htm")
    public @ResponseBody
    String GenerarReporteCambioCodCatastral(ModelMap modelo, HttpServletRequest req, HttpServletResponse res) {
        String cad = "";
        String nro_documento = req.getParameter("numDocCambio");
        Map parametros = new HashMap();
        parametros.put("nro_documento", nro_documento);

        try {
            parametros.put("SUBREPORT_DIR", helper.Utiles_Recursos.getSUBREPORT_DIR());
        } catch (Exception ex) {
            verlog.warn("GenerarReporteCambioCodCatastral.htm", ex);
        }
        visualizarReporteWeb(parametros, "Rep_Ca_CambioCodCatastral", req, res, "CAMBIO COD_CATASTRAL: DOC. Nro " + nro_documento);//num_insc
        return "#";
    }

    @RequestMapping(value = "ImprimirFichaCatastral.htm")
    public @ResponseBody
    String ImprimirFichaCatastral(ModelMap modelo, HttpServletRequest req, HttpServletResponse res) {
        String cad = "";
        long numInscripcion = Util_Request.getLong(req, "numInscripcion");
        try {
            TbSuministro suministro = delegateCatastro.buscarSuministro(numInscripcion, true);
            if (suministro != null) {
                Map parametros = new HashMap();
                parametros.put("num_inscripcion", numInscripcion);
                parametros.put("SUBREPORT_DIR", helper.Utiles_Recursos.getSUBREPORT_DIR());
                visualizarReporteWeb(parametros, "Rep_Cat_FichaCatastralCuentaCorriente", req, res, "FICHA CATASTRAL - SUMINISTRO: " + numInscripcion);

//                if (Parametro.IdTipoSuministroT_MULTIFAMILIAR_PRINCIPAL.compare(suministro.getIdTipoSuministroT())) {
//                    visualizarReporteWeb(parametros, "Rep_Ca_Ficha_Catastal_Multi_Princ", req, res, "FICHA CATASTRAL - SUMINISTRO: " + numInscripcion);//num_insc
//                } else {
//                    visualizarReporteWeb(parametros, "Rep_Ca_Ficha_Catastal_Uni", req, res, "FICHA CATASTRAL - SUMINISTRO: " + numInscripcion);//num_insc
//                }
            } else {
                throw new RuntimeException("SUMINISTRO NO ENCONTRADO");
            }
        } catch (ExceptionComercial ex) {
            verlog.warn(ex.toString(), ex);
        } catch (Exception ex) {
            verlog.warn(ex.toString(), ex);
        } finally {
            return "#";
        }
    }

    @RequestMapping(value = "darAltaUnidadUso.htm")
    public @ResponseBody
    String darAltaUnidadUso(ModelMap modelo, HttpServletRequest request) throws Exception {
        String rpta = null;
        String codigoSumi = request.getParameter("idSuministro").toString().trim();
        String numUnidadUso = request.getParameter("numUnidad").toString().trim();
        TbUnidadUso tbUnidadUso;
        TbSuministro sumi;
        boolean bandera = false;
        boolean permitirAnulados = false;
        if (codigoSumi.length() > 0) {
            try {
                tbUnidadUso = delegateCatastro.findUnidUsobyNumInscriAndNumUnidad(Long.parseLong(codigoSumi), Long.parseLong(numUnidadUso));
                sumi = delegateCatastro.buscarSuministro(Long.parseLong(codigoSumi), permitirAnulados);
                if (tbUnidadUso != null) {
                    try {
                        tbUnidadUso.setVigente(true);
                        sumi.setNumUnidades(sumi.getNumUnidades() + 1);
                        bandera = delegateCatastro.darAltaUnidadUso(tbUnidadUso, sumi);
                        if (bandera) {
                            rpta = "BIEN****: Se diO de alta unidad uso";
                        } else {
                            rpta = "EXCEPCI&Oacute;N****: Hubo un problema al dar de alta unidad de uso";
                        }

                    } catch (Exception e) {

                        rpta = "EXCEPCI&Oacute;N****: " + e.toString();
                    }

                } else {
                    rpta = "ERROR****: Suministro no existe";
                }
            } catch (NoResultException e) {
                rpta = "EXCEPCI&Oacute;N****: Suministro no existe";
            } catch (Exception ex) {

                rpta = "EXCEPCI&Oacute;N****: " + ex.toString();
            }
        }

        return rpta;
    }

    @RequestMapping(value = "GenerarRep_Carta.htm")
    public @ResponseBody
    String GenerarRep_Carta(ModelMap modelo, HttpServletRequest req, HttpServletResponse res) throws Exception {

        int num_solc = Integer.parseInt(req.getParameter("txtNumSolicitudDS_Mac"));

        String codCatas = req.getParameter("codCatastralDS_Mac");
        String nombre = req.getParameter("nomClienteDS_Mac");
        String servSol = req.getParameter("servSolicitadoDS_Mac");
        String direccion = req.getParameter("direccionDS_Mac");
        String msg1 = req.getParameter("txtmsg1CartaAS");
        String msg2 = req.getParameter("txtmsg2CartaAS");

        Carta c = new Carta();
        c.setNum_solicitud(num_solc);
        TbSolicitudServicio s = delegateMAC.buscarSolicitudServicio(num_solc);

        //   c.setNum_inscripcion(s.getTbSuministro().getNumInscripcion());//no lo encontre en la vista
        c.setCod_catastral(codCatas);
        c.setNombre(nombre);
        c.setAsunto(servSol);
        c.setDireccion(direccion);
        c.setMsj1(msg1);
        c.setMsj2(msg2);

        List<Carta> cartalist = new ArrayList<Carta>();//siempre es de 1
        cartalist.add(c);

        Map parametros = new HashMap();
        parametros.put("SUBREPORT_DIR", helper.Utiles_Recursos.getSUBREPORT_DIR());

        generarReporteWebSinConexion("pdf", parametros, "Rep_CartaSolicitud.jasper", cartalist, req, res);

        return "";//JSONSerializer.toJSON(jsona).toString();
    }

    @RequestMapping(value = "guardarFactibilidad.htm")
    public @ResponseBody
    String guardarFactibilidad(ModelMap modelo, HttpServletRequest req, HttpServletResponse res) {
        TO_Respuesta respuesta = new TO_Respuesta();
        long numSolicitud = Util_Request.getLong(req, "numSolicitud");
        String razonFactibilidadNegAgua = Util_Request.getString(req, "razonFactibilidadNegAgua");
        String razonFactibilidadNegDesague = Util_Request.getString(req, "razonFactibilidadNegDesague");
        String observaciones = Util_Request.getString(req, "observaciones");
        Double presionAguaCoagua = Util_Request.getDouble(req, "presionAguaCoagua");
        verlog.debug("" + presionAguaCoagua);
        Integer continuidadServ = Util_Request.getInt(req, "continuidadServ");
        verlog.debug("" + continuidadServ);
        String diametroCoagua = Util_Request.getString(req, "diametroCoagua");
        String diametroRedConagua = Util_Request.getString(req, "diametroRedConagua");
        Double longitudCoagua = Util_Request.getDouble(req, "longitudCoagua");
//        Double longitudSolicitanteCoagua = Util_Request.getDouble(req, "longitudSolicitanteCoagua");
        Double profundidadCoagua = Util_Request.getDouble(req, "profundidadCoagua");
        boolean resultadoFactibilidadCoagua = (Util_Request.getBoolean(req, "resultadoFactibilidadCoagua") != null) ? Util_Request.getBoolean(req, "resultadoFactibilidadCoagua") : false;
        String tipoTerrenoCoagua = Util_Request.getString(req, "tipoTerrenoCoagua");
        String origenCoagua = Util_Request.getString(req, "origenCoagua");
        String estadoCoagua = Util_Request.getString(req, "estadoCoagua");
        String diametroCodesa = Util_Request.getString(req, "diametroCodesa");
        String diametroRedCondesa = Util_Request.getString(req, "diametroRedCondesa");
        Double longitudCodesa = Util_Request.getDouble(req, "longitudCodesa");
        //Double longitudSolicitanteCodesa = Util_Request.getDouble(req, "longitudSolicitanteCodesa");
        Double profundidadCodesa = Util_Request.getDouble(req, "profundidadCodesa");
        String tipoTerrenoCodesa = Util_Request.getString(req, "tipoTerrenoCodesa");
        String origenCodesa = Util_Request.getString(req, "origenCodesa");
        String tipoCodesa = Util_Request.getString(req, "tipoCodesa");
        String estadoCodesa = Util_Request.getString(req, "estadoCodesa");
        boolean resultadoFactibilidadCodesa = (Util_Request.getBoolean(req, "resultadoFactibilidadCodesa") != null) ? Util_Request.getBoolean(req, "resultadoFactibilidadCodesa") : false;
        boolean chkNoSolicitado = Util_Request.getBoolean(req, "chkNoSolicitado") == null ? false : Util_Request.getBoolean(req, "chkNoSolicitado");
        //TbFactibilidadPredio
        boolean chkHabitado = Util_Request.getBoolean(req, "chkHabitado");
        boolean chkDeshabitado = Util_Request.getBoolean(req, "chkDeshabitado");
        boolean chkTerrenoAConstruir = Util_Request.getBoolean(req, "chkTerrenoAConstruir");
        boolean chkConstruccionParalizada = Util_Request.getBoolean(req, "chkConstruccionParalizada");
        boolean chkAConstruir2Nivel = Util_Request.getBoolean(req, "chkAConstruir2Nivel");
        boolean chkCajaMedidorTapaAgua = Util_Request.getBoolean(req, "chkCajaMedidorTapaAgua");
        boolean chkConPuntoAguaInterno = Util_Request.getBoolean(req, "chkConPuntoAguaInterno");
        boolean chkCajaMedidorTapaDesague = Util_Request.getBoolean(req, "chkCajaMedidorTapaDesague");
        //TbFactibilidadEspeciales
        boolean chkDomestico = Util_Request.getBoolean(req, "chkDomestico");
        boolean chkNoDomestico = Util_Request.getBoolean(req, "chkNoDomestico");
        boolean chkEdiProHor = Util_Request.getBoolean(req, "chkEdiProHor");
        boolean chkIndep = Util_Request.getBoolean(req, "chkIndep");
        boolean chkSubDivPropiedad = Util_Request.getBoolean(req, "chkSubDivPropiedad");
        boolean chkAcumulacionPredios = Util_Request.getBoolean(req, "chkAcumulacionPredios");
        boolean chkSolicita2ConexAMAs = Util_Request.getBoolean(req, "chkSolicita2ConexAMAs");
        boolean chkAmpliacionDiaCon = Util_Request.getBoolean(req, "chkAmpliacionDiaCon");
        boolean chkReubicacionConex = Util_Request.getBoolean(req, "chkReubicacionConex");
        boolean chkNuevasHabUrb = Util_Request.getBoolean(req, "chkNuevasHabUrb");
        boolean chkPiletasPublicas = Util_Request.getBoolean(req, "chkPiletasPublicas");
        boolean chkServicioTemporal = Util_Request.getBoolean(req, "chkServicioTemporal");
        //boolean chkServTemp = Util_Request.getBoolean(req, "chkServTemp");

        //TbFactibilidadAguasResiduales
        //boolean chkDomesticoCasEsp = Util_Request.getBoolean(req, "chkDomesticoCasEsp");
        boolean chkNoDomesticoCasEsp = Util_Request.getBoolean(req, "chkNoDomesticoCasEsp");
        String txtIdCiiuCasEsp = Util_Request.getString(req, "txtIdCiiuCasEsp");
        /*Nuevo campos
         boolean rbtSiTraPunMuestreo = Util_Request.getBoolean(req, "rbtSiTraPunMuestreo");
         boolean rbtNoTraPunMuestreo = Util_Request.getBoolean(req, "rbtNoTraPunMuestreo");
         boolean chkPtoMuestreoExt = Util_Request.getBoolean(req, "chkPtoMuestreoExt");
         boolean chkPtoMuestreoInt = Util_Request.getBoolean(req, "chkPtoMuestreoInt");
         Boolean flagPotencialUsuarioNoDomestico = (!chkNoDomesticoCasEsp) ? null : chkNoDomesticoCasEsp;//antes flagDomestico
         Boolean flagTratamientoPuntoMuestreo = (!rbtSiTraPunMuestreo && !rbtNoTraPunMuestreo) ? null : rbtSiTraPunMuestreo;
         Boolean flagTratamientoPuntoMuestreoInterno = (!chkPtoMuestreoExt && !chkPtoMuestreoInt) ? null : chkPtoMuestreoInt;
         * */
        boolean rbtSiAIRNDIndARAPYD = Util_Request.getBoolean(req, "rbtSiAIRNDIndARAPYD");
        boolean rbtNoAIRNDIndARAPYD = Util_Request.getBoolean(req, "rbtNoAIRNDIndARAPYD");
        boolean rbtSiCCDIARND = Util_Request.getBoolean(req, "rbtSiCCDIARND");
        boolean rbtNoCCDIARND = Util_Request.getBoolean(req, "rbtNoCCDIARND");
        boolean rbtSiCCDIARAPDF = Util_Request.getBoolean(req, "rbtSiCCDIARAPDF");
        boolean rbtNoCCDIARAPDF = Util_Request.getBoolean(req, "rbtNoCCDIARAPDF");
        Boolean flagPotencialUsuarioNoDomestico = (!chkNoDomesticoCasEsp) ? null : chkNoDomesticoCasEsp;//antes flagDomestico
        Boolean flagAguasintresnodomesticasIndAguasresidualesaseoydesechos = (!rbtSiAIRNDIndARAPYD && !rbtNoAIRNDIndARAPYD) ? null : rbtSiAIRNDIndARAPYD;
        Boolean flagCuentacajadescargainternadeaguasresidualesNoDomesticas = (!rbtSiCCDIARND && !rbtNoCCDIARND) ? null : rbtSiCCDIARND;
        Boolean flagCuentacajadescargainternadeaguasresidualesAseoDesechos = (!rbtSiCCDIARAPDF && !rbtNoCCDIARAPDF) ? null : rbtSiCCDIARAPDF;

        //tbFactibilidadDatosTecnicos
        //agua
        Double txtAsfaltoAgua = Util_Request.getDouble(req, "txtAsfaltoAgua");
        Double txtConcretoAgua = Util_Request.getDouble(req, "txtConcretoAgua");
        Double txtAsfaltoCalAgua = Util_Request.getDouble(req, "txtAsfaltoCalAgua");
        Double txtVeredasAgua = Util_Request.getDouble(req, "txtVeredasAgua");
        Double txtSardinelAgua = Util_Request.getDouble(req, "txtSardinelAgua");
        Double txtBloquetasAgua = Util_Request.getDouble(req, "txtBloquetasAgua");
        Double txtNormalLAgua = Util_Request.getDouble(req, "txtNormalLAgua");
        Double txtNormalAAgua = Util_Request.getDouble(req, "txtNormalAAgua");
        Double txtNormalHAgua = Util_Request.getDouble(req, "txtNormalHAgua");
        Double txtRocosoLAgua = Util_Request.getDouble(req, "txtRocosoLAgua");
        Double txtRocosoAAgua = Util_Request.getDouble(req, "txtRocosoAAgua");
        Double txtRocosoHAgua = Util_Request.getDouble(req, "txtRocosoHAgua");
        Double txtSemiRocosoLAgua = Util_Request.getDouble(req, "txtSemiRocosoLAgua");
        Double txtSemiRocosoAAgua = Util_Request.getDouble(req, "txtSemiRocosoAAgua");
        Double txtSemiRocosoHAgua = Util_Request.getDouble(req, "txtSemiRocosoHAgua");
        Double txtExcavacionAgua = Util_Request.getDouble(req, "txtExcavacionAgua");
        Double txtCamaApoyoAgua = Util_Request.getDouble(req, "txtCamaApoyoAgua");
        Double txtEliDesmonteAgua = Util_Request.getDouble(req, "txtEliDesmonteAgua");
        //desague
        Double txtAsfaltoDesague = Util_Request.getDouble(req, "txtAsfaltoDesague");
        Double txtConcretoDesague = Util_Request.getDouble(req, "txtConcretoDesague");
        Double txtAsfaltoCalDesague = Util_Request.getDouble(req, "txtAsfaltoCalDesague");
        Double txtVeredasDesague = Util_Request.getDouble(req, "txtVeredasDesague");
        Double txtSardinelDesague = Util_Request.getDouble(req, "txtSardinelDesague");
        Double txtBloquetasDesague = Util_Request.getDouble(req, "txtBloquetasDesague");
        Double txtNormalLDesague = Util_Request.getDouble(req, "txtNormalLDesague");
        Double txtNormalADesague = Util_Request.getDouble(req, "txtNormalADesague");
        Double txtNormalHDesague = Util_Request.getDouble(req, "txtNormalHDesague");
        Double txtRocosoLDesague = Util_Request.getDouble(req, "txtRocosoLDesague");
        Double txtRocosoADesague = Util_Request.getDouble(req, "txtRocosoADesague");
        Double txtRocosoHDesague = Util_Request.getDouble(req, "txtRocosoHDesague");
        Double txtSemiRocosoLDesague = Util_Request.getDouble(req, "txtSemiRocosoLDesague");
        Double txtSemiRocosoADesague = Util_Request.getDouble(req, "txtSemiRocosoADesague");
        Double txtSemiRocosoHDesague = Util_Request.getDouble(req, "txtSemiRocosoHDesague");
        Double txtExcavacionDesague = Util_Request.getDouble(req, "txtExcavacionDesague");
        Double txtCamaApoyoDesague = Util_Request.getDouble(req, "txtCamaApoyoDesague");
        Double txtEliDesmonteDesague = Util_Request.getDouble(req, "txtEliDesmonteDesague");

        //Croquis
        String imagen_croquis = Util_Request.getString(req, "imagen_croquis");
        //si se completo factibilidad usando datos de GIS
        Boolean usandoGis = Util_Request.getBoolean(req, "usandoGis");
        Boolean servidumbre=Util_Request.getBoolean(req, "servidumbre");
//        Boolean ampliacionInfraestructura=Util_Request.getBoolean(req, "ampliacionInfraestructura");
//        Boolean ampliacionAgua=Util_Request.getBoolean(req, "ampliacionAgua");
//        Double montoAmpliacionAgua=Util_Request.getDouble(req, "montoAmpliacionAgua");
//        Boolean ampliacionDesague=Util_Request.getBoolean(req, "ampliacionDesague");
//        Double montoAmpliacionDesague=Util_Request.getDouble(req, "montoAmpliacionDesague");
        Boolean supervisionObra=Util_Request.getBoolean(req, "supervisionObra");
//        Boolean revisionProyecto=Util_Request.getBoolean(req, "revisionProyecto");
        Double horasSupervisionObra=Util_Request.getDouble(req, "horasSupervisionObra");
//        Double horasRevisionProyecto=Util_Request.getDouble(req, "horasRevisionProyecto");

        TbFactibilidad tbFactibilidad = new TbFactibilidad();
        tbFactibilidad.setCoaguaLongitud(longitudCoagua);
//        tbFactibilidad.setCoaguaLongitudSolicitante(longitudSolicitanteCoagua);
        tbFactibilidad.setCoaguaPresionAgua(presionAguaCoagua);
        tbFactibilidad.setCoaguaProfundidad(profundidadCoagua);
        tbFactibilidad.setCoaguaResultadoFactibilidad(resultadoFactibilidadCoagua);
        tbFactibilidad.setIdCoaguaDiametroT(diametroCoagua);
        tbFactibilidad.setIdDiametroRedConaguaT(diametroRedConagua);
        tbFactibilidad.setIdCoaguaEstadoT(estadoCoagua);
        tbFactibilidad.setIdCoaguaTipoTerrenoT(tipoTerrenoCoagua);
        tbFactibilidad.setCodesaLongitud(longitudCodesa);
//        tbFactibilidad.setCodesaLongitudSolicitante(longitudSolicitanteCodesa);
        tbFactibilidad.setCodesaProfundidad(profundidadCodesa);
        tbFactibilidad.setCodesaResultadoFactibilidad(resultadoFactibilidadCodesa);
        tbFactibilidad.setContinuidadServicio(continuidadServ);
        tbFactibilidad.setIdCodesaDiametroT(diametroCodesa);
        tbFactibilidad.setIdDiametroRedCondesaT(diametroRedCondesa);
        tbFactibilidad.setIdCodesaEstadoT(estadoCodesa);
        tbFactibilidad.setIdCodesaTipoTerrenoT(tipoTerrenoCodesa);
        tbFactibilidad.setIdOrigenConexionAguaT(origenCoagua);
        tbFactibilidad.setIdOrigenConexionDesaT(origenCodesa);
        tbFactibilidad.setIdTipoDesaT(tipoCodesa);
        tbFactibilidad.setFlagServidumbre(servidumbre);
//        tbFactibilidad.setFlagAmpliacionInfraestructura(ampliacionInfraestructura);
        tbFactibilidad.setFlagSupervisionObra(supervisionObra);
        tbFactibilidad.setHorasSupervisionObra(horasSupervisionObra);
//        tbFactibilidad.setFlagRevisionProyecto(revisionProyecto);
//        tbFactibilidad.setHorasRevisionProyecto(horasRevisionProyecto);
//        tbFactibilidad.setFlagAmpliacionAgua(ampliacionAgua);
//        tbFactibilidad.setMontoAmpliacionAgua(montoAmpliacionAgua);
//        tbFactibilidad.setFlagAmpliacionDesague(ampliacionDesague);
//        tbFactibilidad.setMontoAmpliacionDesague(montoAmpliacionDesague);
//        System.out.println(ampliacionAgua+"{}{}}}}{}"+montoAmpliacionAgua+"{}{}{}{}"+ampliacionDesague+"{}{}{}{}"+montoAmpliacionDesague);
        tbFactibilidad.setFechaProceso(new Fecha().getDate());
        tbFactibilidad.setObsFactibilidad(observaciones);
        tbFactibilidad.setRazonFactibilidadNegativaAgua(razonFactibilidadNegAgua);
        tbFactibilidad.setRazonFactibilidadNegativaDesague(razonFactibilidadNegDesague);
        tbFactibilidad.setDniUsuario(servicioUsuario.getDniUsuario());
        tbFactibilidad.setNombresUsuario(servicioUsuario.getUsuarioLogueado());
        tbFactibilidad.setFlagDatosGis(usandoGis);

        List<TbFactibilidadUu> listUnidUso = new ArrayList<TbFactibilidadUu>();
        JSONArray arrayUnidUso = JSONArray.fromObject(req.getParameter("listUnidUso"));
        for (int i = 0; i < arrayUnidUso.size(); i++) {
            JSONObject objUnidUso = arrayUnidUso.getJSONObject(i);
            TbFactibilidadUu tbFactUnidUso = new TbFactibilidadUu();
            tbFactUnidUso.setDescripcionUu(objUnidUso.getString("descripcion"));
            tbFactUnidUso.setIdCategoriaTarifariaT(Short.parseShort(objUnidUso.getString("idCategoria")));
            tbFactUnidUso.setIdCiiuT((!objUnidUso.getString("idciiu").isEmpty()) ? objUnidUso.getString("idciiu") : null);
            tbFactUnidUso.setFlagTemporal(objUnidUso.getBoolean("flagTemporal"));
            tbFactUnidUso.setDuracion(objUnidUso.getInt("duracion"));
            tbFactUnidUso.setTbFactibilidad(tbFactibilidad);
            listUnidUso.add(tbFactUnidUso);
        }

        List<TbFactibilidadMat> listMateriales = new ArrayList<TbFactibilidadMat>();
        JSONArray arrayMaterialesAgua = JSONArray.fromObject(req.getParameter("listMaterialesAgua"));
        for (int i = 0; i < arrayMaterialesAgua.size(); i++) {
            JSONObject objMaterialesAgua = arrayMaterialesAgua.getJSONObject(i);
            TbFactibilidadMat tbFactMaterialesAgua = new TbFactibilidadMat();
            TbMaterialConexion tbMaterialConexion = new TbMaterialConexion();
            tbMaterialConexion.setIdMaterialConexion(Integer.parseInt(objMaterialesAgua.getString("idMaterial")));
            tbFactMaterialesAgua.setIdMatDiametroT((!objMaterialesAgua.getString("idDiametro").isEmpty()) ? objMaterialesAgua.getString("idDiametro") : null);
            tbFactMaterialesAgua.setIdMatTipoMaterialT((!objMaterialesAgua.getString("idTipoMaterial").isEmpty()) ? objMaterialesAgua.getString("idTipoMaterial") : null);
            tbFactMaterialesAgua.setPptoCantidad(objMaterialesAgua.getDouble("cantidad"));
            String tipoServicio = objMaterialesAgua.getString("idTipoServicio");
            tbFactMaterialesAgua.setTipoConexion(tipoServicio.charAt(0));
            tbFactMaterialesAgua.setTbFactibilidad(tbFactibilidad);
            tbFactMaterialesAgua.setTbMaterialConexion(tbMaterialConexion);
            long a = 1;
            tbFactMaterialesAgua.setIdFactMat(a);
            listMateriales.add(tbFactMaterialesAgua);
        }
        JSONArray arrayMaterialesDesague = JSONArray.fromObject(req.getParameter("listMaterialesDesague"));
        for (int i = 0; i < arrayMaterialesDesague.size(); i++) {
            JSONObject objMaterialesDesague = arrayMaterialesDesague.getJSONObject(i);
            TbFactibilidadMat tbFactMaterialesDesague = new TbFactibilidadMat();
            TbMaterialConexion tbMaterialConexion = new TbMaterialConexion();
            tbMaterialConexion.setIdMaterialConexion(Integer.parseInt(objMaterialesDesague.getString("idMaterial")));
            tbFactMaterialesDesague.setIdMatDiametroT((!objMaterialesDesague.getString("idDiametro").isEmpty()) ? objMaterialesDesague.getString("idDiametro") : null);
            tbFactMaterialesDesague.setIdMatTipoMaterialT((!objMaterialesDesague.getString("idTipoMaterial").isEmpty()) ? objMaterialesDesague.getString("idTipoMaterial") : null);
            tbFactMaterialesDesague.setPptoCantidad(objMaterialesDesague.getDouble("cantidad"));
            String tipoServicio = objMaterialesDesague.getString("idTipoServicio");
            tbFactMaterialesDesague.setTipoConexion(tipoServicio.charAt(0));
            tbFactMaterialesDesague.setTbFactibilidad(tbFactibilidad);
            tbFactMaterialesDesague.setTbMaterialConexion(tbMaterialConexion);
            long a = 1;
            tbFactMaterialesDesague.setIdFactMat(a);
            listMateriales.add(tbFactMaterialesDesague);
        }

        TbFactibilidadPredio tbFactibilidadPredio = new TbFactibilidadPredio();
        tbFactibilidadPredio.setFlagAguaCajaTapa(chkCajaMedidorTapaAgua);
        tbFactibilidadPredio.setFlagConstruccionParalizada(chkConstruccionParalizada);
        tbFactibilidadPredio.setFlagConstruirSegundoNivel(chkAConstruir2Nivel);
        tbFactibilidadPredio.setFlagDesagueCajaTapa(chkCajaMedidorTapaDesague);
        tbFactibilidadPredio.setFlagHabitado(chkHabitado);
        tbFactibilidadPredio.setFlagDeshabitado(chkDeshabitado);
        tbFactibilidadPredio.setFlagPuntoAgua(chkConPuntoAguaInterno);
        tbFactibilidadPredio.setFlagTerrenoConstruir(chkTerrenoAConstruir);
        tbFactibilidadPredio.setTbFactibilidad(tbFactibilidad);
        //Casos especiales
        TbFactibilidadEspeciales tbFactibilidadEspeciales = new TbFactibilidadEspeciales();
        tbFactibilidadEspeciales.setFlagAcumulacionPredios(chkAcumulacionPredios);
        tbFactibilidadEspeciales.setFlagAmpliacionDiametro(chkAmpliacionDiaCon);
        tbFactibilidadEspeciales.setFlagDomestico(chkDomestico);
        tbFactibilidadEspeciales.setFlagEdificacionPropiedadHorizontal(chkEdiProHor);
        tbFactibilidadEspeciales.setFlagIndependizacion(chkIndep);
        tbFactibilidadEspeciales.setFlagNoDomestico(chkNoDomestico);
        tbFactibilidadEspeciales.setFlagSolicitaMultipleConexiones(chkSolicita2ConexAMAs);
        tbFactibilidadEspeciales.setFlagSubdivisionPropiedad(chkSubDivPropiedad);
        tbFactibilidadEspeciales.setFlagNuevasHabilitacionesUrbanas(chkNuevasHabUrb);
        tbFactibilidadEspeciales.setFlagReubicacionConexion(chkReubicacionConex);
        tbFactibilidadEspeciales.setFlagNuevasHabilitacionesUrbanas(chkSubDivPropiedad);
        tbFactibilidadEspeciales.setFlagPiletasPublicas(chkPiletasPublicas);
        tbFactibilidadEspeciales.setFlagServicioTemporal(chkServicioTemporal);
        tbFactibilidadEspeciales.setTbFactibilidad(tbFactibilidad);
        //Usuario potencial no domestico.
        TbFactibilidadAguasResiduales tbFactibilidadAguasResiduales = new TbFactibilidadAguasResiduales();
        tbFactibilidadAguasResiduales.setFlagPotencialUsuarioNoDomestico(flagPotencialUsuarioNoDomestico);//antes setFlagDomestico
        //tbFactibilidadAguasResiduales.setFlagTratamientoPuntoMuestreo(flagTratamientoPuntoMuestreo);
        //tbFactibilidadAguasResiduales.setFlagTratamientoPuntoMuestreoInterno(flagTratamientoPuntoMuestreoInterno);
        tbFactibilidadAguasResiduales.setFlagAguasintresnodomesticasIndAguasresidualesaseoydesechos(flagAguasintresnodomesticasIndAguasresidualesaseoydesechos);
        tbFactibilidadAguasResiduales.setFlagCuentacajadescargainternadeaguasresidualesAseoDesechos(flagCuentacajadescargainternadeaguasresidualesAseoDesechos);
        tbFactibilidadAguasResiduales.setFlagCuentacajadescargainternadeaguasresidualesNoDomesticas(flagCuentacajadescargainternadeaguasresidualesNoDomesticas);
        tbFactibilidadAguasResiduales.setIdCiiuT(txtIdCiiuCasEsp);
        tbFactibilidadAguasResiduales.setTbFactibilidad(tbFactibilidad);
        //DATOS TECNICOS
        TbFactibilidadDatosTecnicos tbFactibilidadDatosTecnicos = new TbFactibilidadDatosTecnicos();
        tbFactibilidadDatosTecnicos.setAguaTipoPavimentoAsfaltico(txtAsfaltoAgua);
        tbFactibilidadDatosTecnicos.setAguaTipoPavimentoConcreto(txtConcretoAgua);
        tbFactibilidadDatosTecnicos.setAguaTipoPavimentoMixto(txtAsfaltoCalAgua);
        tbFactibilidadDatosTecnicos.setAguaTipoPavimentoVeredaConcreto(txtVeredasAgua);
        tbFactibilidadDatosTecnicos.setAguaTipoPavimentoSardinel(txtSardinelAgua);
        tbFactibilidadDatosTecnicos.setAguaTipoPavimentoBloquetas(txtBloquetasAgua);
        tbFactibilidadDatosTecnicos.setAguaTipoTerrenoNormalLongitud(txtNormalLAgua);
        tbFactibilidadDatosTecnicos.setAguaTipoTerrenoNormalAncho(txtNormalAAgua);
        tbFactibilidadDatosTecnicos.setAguaTipoTerrenoNormalAltura(txtNormalHAgua);
        tbFactibilidadDatosTecnicos.setAguaTipoTerrenoRocosoLongitud(txtRocosoLAgua);
        tbFactibilidadDatosTecnicos.setAguaTipoTerrenoRocosoAncho(txtRocosoAAgua);
        tbFactibilidadDatosTecnicos.setAguaTipoTerrenoRocosoAltura(txtRocosoHAgua);
        tbFactibilidadDatosTecnicos.setAguaTipoTerrenoSemirocosoLongitud(txtSemiRocosoLAgua);
        tbFactibilidadDatosTecnicos.setAguaTipoTerrenoSemirocosoAncho(txtSemiRocosoAAgua);
        tbFactibilidadDatosTecnicos.setAguaTipoTerrenoSemirocosoAltura(txtSemiRocosoHAgua);
        tbFactibilidadDatosTecnicos.setAguaMovimientoTierraExcavacionRefine(txtExcavacionAgua);
        tbFactibilidadDatosTecnicos.setAguaMovimientoTierraCamaRellenoCompactacion(txtCamaApoyoAgua);
        tbFactibilidadDatosTecnicos.setAguaMovimientoTierraEliminacionDesmonte(txtEliDesmonteAgua);
        //desague        
        tbFactibilidadDatosTecnicos.setDesagueTipoPavimentoAsfaltico(txtAsfaltoDesague);
        tbFactibilidadDatosTecnicos.setDesagueTipoPavimentoConcreto(txtConcretoDesague);
        tbFactibilidadDatosTecnicos.setDesagueTipoPavimentoMixto(txtAsfaltoCalDesague);
        tbFactibilidadDatosTecnicos.setDesagueTipoPavimentoVeredaConcreto(txtVeredasDesague);
        tbFactibilidadDatosTecnicos.setDesagueTipoPavimentoSardinel(txtSardinelDesague);
        tbFactibilidadDatosTecnicos.setDesagueTipoPavimentoBloquetas(txtBloquetasDesague);
        tbFactibilidadDatosTecnicos.setDesagueTipoTerrenoNormalLongitud(txtNormalLDesague);
        tbFactibilidadDatosTecnicos.setDesagueTipoTerrenoNormalAncho(txtNormalADesague);
        tbFactibilidadDatosTecnicos.setDesagueTipoTerrenoNormalAltura(txtNormalHDesague);
        tbFactibilidadDatosTecnicos.setDesagueTipoTerrenoRocosoLongitud(txtRocosoLDesague);
        tbFactibilidadDatosTecnicos.setDesagueTipoTerrenoRocosoAncho(txtRocosoADesague);
        tbFactibilidadDatosTecnicos.setDesagueTipoTerrenoRocosoAltura(txtRocosoHDesague);
        tbFactibilidadDatosTecnicos.setDesagueTipoTerrenoSemirocosoLongitud(txtSemiRocosoLDesague);
        tbFactibilidadDatosTecnicos.setDesagueTipoTerrenoSemirocosoAncho(txtSemiRocosoADesague);
        tbFactibilidadDatosTecnicos.setDesagueTipoTerrenoSemirocosoAltura(txtSemiRocosoHDesague);
        tbFactibilidadDatosTecnicos.setDesagueMovimientoTierraExcavacionRefine(txtExcavacionDesague);
        tbFactibilidadDatosTecnicos.setDesagueMovimientoTierraCamaRellenoCompactacion(txtCamaApoyoDesague);
        tbFactibilidadDatosTecnicos.setDesagueMovimientoTierraEliminacionDesmonte(txtEliDesmonteDesague);
        tbFactibilidadDatosTecnicos.setTbFactibilidad(tbFactibilidad);

        TbFactibilidadCroquis tbFactibilidadCroquis = new TbFactibilidadCroquis();
        tbFactibilidadCroquis.setImagenCroquis(imagen_croquis);
        tbFactibilidadCroquis.setTbFactibilidad(tbFactibilidad);

        ObjetoRegistrarFactibilidad objetoRegistrarFactibilidad = new ObjetoRegistrarFactibilidad();
        objetoRegistrarFactibilidad.setTbFactibilidad(tbFactibilidad);
        objetoRegistrarFactibilidad.setListMateriales(listMateriales);
        objetoRegistrarFactibilidad.setListUnidUso(listUnidUso);
        objetoRegistrarFactibilidad.setTbFactibilidadPredio(tbFactibilidadPredio);
        objetoRegistrarFactibilidad.setTbFactibilidadEspeciales(tbFactibilidadEspeciales);
        objetoRegistrarFactibilidad.setTbFactibilidadAguasResiduales(tbFactibilidadAguasResiduales);
        objetoRegistrarFactibilidad.setTbFactibilidadDatosTecnicos(tbFactibilidadDatosTecnicos);
        objetoRegistrarFactibilidad.setTbFactibilidadCroquis(tbFactibilidadCroquis);

        try {
            boolean estado = delegateCatastro.registrarFactibilidad(numSolicitud, chkNoSolicitado, objetoRegistrarFactibilidad);
            if (estado) {
                respuesta.setId(TO_Respuesta.EXITO);
                respuesta.setData(tbFactibilidad.getNumFactibilidad().toString());
                respuesta.setMensaje("LA FACTIBILIDAD SE REGISTR&Oacute; SATISFACTORIAMENTE CON NUM. FACTIBILIDAD " + tbFactibilidad.getNumFactibilidad());
            } else {
                respuesta.setId(TO_Respuesta.FRACASO);
                respuesta.setMensaje("NO SE PUEDE REGISTRAR FACTIBILIDAD");
            }
        } catch (Exception ex) {
            verlog.warn("guardarFactibilidad.htm", ex);
            respuesta.setMensaje("EXCEPCI&Oacute;N: " + ex.toString());
            respuesta.setId(TO_Respuesta.ERROR_EXCEPCION);
        }
        return JSONSerializer.toJSON(respuesta).toString();
    }

    @RequestMapping(value = "buscarSolicitud_Fact.htm")
    public @ResponseBody
    String buscarSolicitud_Fact(ModelMap modelo, HttpServletRequest req, HttpServletResponse res) throws NumberFormatException {
        TO_Respuesta respuesta = new TO_Respuesta();
        TO_SuministroHeader suministroHeader = null;
        try {
            long numSolicitud = Util_Request.getLong(req, "numSolicitud");
            String idAreaConsulta = Util_Request.getString(req, "idAreaConsulta");
            suministroHeader = delegateCatastro.buscarSolicitud_Fact(numSolicitud, idAreaConsulta);
            JSONObject objeto = new JSONObject();
            objeto.put("suministroHeader", JSONSerializer.toJSON(suministroHeader).toString());
            objeto.put("croquisVacio", Literales.croquis_vacio);
            if (suministroHeader == null) {
                respuesta.setId(TO_Respuesta.FRACASO);
                respuesta.setMensaje("NUM. DE SOLICTUD NO ENCONTRADO");
            } else {
                Double factorCamaApoyoRelleno = servicioParametros.getFactorCamaApoyoRelleno();
                Double factorEliminacionDesmonte = servicioParametros.getFactorEliminacionDesmonte();
                objeto.put("factorCamaApoyoRelleno", factorCamaApoyoRelleno);
                objeto.put("factorEliminacionDesmonte", factorEliminacionDesmonte);
                respuesta.setData(JSONSerializer.toJSON(objeto).toString());
                respuesta.setId(TO_Respuesta.EXITO);
                respuesta.setMensaje("NUM. DE SOLICITUD ENCONTRADO");
            }

        } catch (ExceptionUsuario ex) {
            respuesta.setId(TO_Respuesta.FRACASO);
            respuesta.setMensaje(ex.toString());
        } catch (ExceptionAdministrarFactibilidad ex) {
            respuesta.setId(TO_Respuesta.FRACASO);
            respuesta.setMensaje(ex.toString());
        } catch (NumberFormatException ex) {
            respuesta.setId(TO_Respuesta.ERROR_EXCEPCION);
            respuesta.setMensaje("EXCEPTION :" + ex.toString());
        } catch (Exception ex) {
            verlog.warn("buscarSolicitud_Fact.htm", ex);
            respuesta.setId(TO_Respuesta.ERROR_EXCEPCION);
            respuesta.setMensaje("EXCEPTION: " + ex.toString());
        }
        return JSONSerializer.toJSON(respuesta).toString();
    }

    @RequestMapping(value = "buscarFactibilidad.htm")
    public @ResponseBody
    String buscarFactibilidad(ModelMap modelo, HttpServletRequest req, HttpServletResponse res) {
        TO_TableBeanBinding_FactibilidadOficioRpta obj = null;
        TO_Respuesta respuesta = new TO_Respuesta();
        try {
            long numFactibilidad = Util_Request.getLong(req, "numFactibilidad");
            obj = delegateCatastro.buscarFactibilidadOficioRpta(numFactibilidad);
            if (obj == null) {
                respuesta.setMensaje("FACTIBILIDAD NO ENCONTRADA");
                respuesta.setId(TO_Respuesta.FRACASO);
            } else {
                TbFactibilidad factibilidad = delegateCatastro.buscarFactibilidad(numFactibilidad);
                respuesta.setMensaje("FACTIBILIDAD ENCONTRADA");
                respuesta.setId(TO_Respuesta.EXITO);
                JSONObject objeto = new JSONObject();
                objeto.put("cuerpo", JSONSerializer.toJSON(obj).toString());

                objeto.put("servicios", servicioFiltroListas.getServicios_filtradoFactibilidad(factibilidad));
                respuesta.setData(JSONSerializer.toJSON(objeto).toString());
            }
        } catch (ExceptionComercial ec) {
            respuesta.setId(TO_Respuesta.FRACASO);
            respuesta.setMensaje(ec.toString());
            verlog.warn("buscarFactibilidad.htm --------- " + ec.getMessage(), ec);
        } catch (Exception ex) {
            verlog.warn(ex.toString(), ex);
            respuesta.setMensaje("EXCEPCI&Oacute;N: " + ex.toString());
            respuesta.setId(TO_Respuesta.ERROR_EXCEPCION);
            verlog.warn("buscarFactibilidad.htm", ex);
        } finally {
            return JSONSerializer.toJSON(respuesta).toString();
        }
    }

    @RequestMapping(value = "buscarPredioPorDireccion.htm")
    public @ResponseBody
    String buscarPredioPorDireccion(ModelMap modelo, HttpServletRequest request) throws ServletRequestBindingException {
        Integer idProvincia = Util_Request.getInt(request, "idProvincia");
        Integer idDistrito = Util_Request.getInt(request, "idDistrito");
        Integer idZona = Util_Request.getInt(request, "idZona");
        Integer idVia = Util_Request.getInt(request, "idVia");
        String manzana = Util_Request.getStringUpper(request, "manzana");
        String lote = Util_Request.getStringUpper(request, "lote");
        String numero = Util_Request.getStringUpper(request, "numero");
        TO_Respuesta respuesta = new TO_Respuesta();
        List<ca_TableBeanBinding_PredioPorSuministro> listaDirecciones = null;
        JSONArray jsona = new JSONArray();

        try {
            listaDirecciones = delegateCatastro.buscarDireccionbyDireccion(idProvincia, idDistrito, idZona, idVia, manzana, lote, numero);
            if (listaDirecciones.size() > 0) {
                for (int i = 0; i < listaDirecciones.size(); i++) {
                    ca_TableBeanBinding_PredioPorSuministro direccion = listaDirecciones.get(i);
                    JSONObject jsono = new JSONObject();
                    jsono.put("numPredio", direccion.getPredio());
                    jsono.put("referencia", direccion.getReferencia() == null ? "SIN REFERENCIA" : direccion.getReferencia());
                    jsono.put("codCatastral", direccion.getCodCatastral());
                    jsona.add(jsono);
                }
                respuesta.setId(TO_Respuesta.EXITO);
                respuesta.setMensaje("" + jsona.size());
                respuesta.setData(JSONSerializer.toJSON(jsona.toString()).toString());

            } else {
                respuesta.setId(TO_Respuesta.FRACASO);
                respuesta.setMensaje("NO HAY PREDIOS CON ESTOS PARÁMETROS");
            }
        } catch (NoResultException e) {
            respuesta.setId(TO_Respuesta.ERROR_EXCEPCION);
            respuesta.setMensaje(e.toString());
        } catch (Exception ex) {
            verlog.warn("buscarPredioPorDireccion.htm", ex);
            respuesta.setId(TO_Respuesta.ERROR_EXCEPCION);
            respuesta.setMensaje(ex.toString());
        } finally {
            return JSONSerializer.toJSON(respuesta).toString();
        }
    }

    @RequestMapping(value = "buscarInfoPredioPorNumPredio.htm")
    public @ResponseBody
    String buscarInfoPredioPorNumPredio(ModelMap modelo, HttpServletRequest request) throws Exception {
        Long numPredio = Util_Request.getLong(request, "numPredio");
        TO_Respuesta rpta = new TO_Respuesta();

        List<ca_TableBinding_SuministroPorPredio> listaSuministros = null;
        List<TbObjetoTipo> listaEstadoPredio = servicioListas1.getListaEstadoPredio();
        try {
            listaSuministros = delegateCatastro.buscarSuministroHabilitadoPorNumPredio(numPredio);
            if (listaSuministros != null) {
                JSONObject jsono = new JSONObject();
                TbPredio tbPredio = delegateCatastro.buscarPredio(numPredio);
                jsono.put("codCatastral", tbPredio.getTbPredioDireccion().getIdProvincia() + "-" + tbPredio.getTbPredioDireccion().getIdDistrito() + "-" + tbPredio.getTbManzana().getTbManzanaPK().getIdSectorComercial() + "-" + tbPredio.getTbManzana().getTbManzanaPK().getIdManzana() + "-" + +tbPredio.getLote() + "-" + tbPredio.getSublote());
                for (TbObjetoTipo tbObjetoTipo : listaEstadoPredio) {
                    if (tbObjetoTipo.getTbObjetoTipoPK().getIdObjetoTipo().compareTo(tbPredio.getIdEstadoPredioT()) == 0) {
                        jsono.put("estadoPredio", tbObjetoTipo.getDescripcion());
                        break;
                    }
                }

                if (listaSuministros.size() > 0) {
                    ca_TableBinding_SuministroPorPredio tbSuministro = listaSuministros.get(0);
                    if (tbSuministro != null) {
                        List<TbCategoria> listaCategorias = delegateCatastro.obtenerCategoriaDelSuministro(tbSuministro.getNumInscripcion());
                        List<TO_ObjetoTipo> listCategorias = Utiles_Convert_Entidad_TO.convierteCategoriaATO(listaCategorias);

                        jsono.put("tipoSuministro", tbSuministro.getIdsuministro());
                        jsono.put("titularSuministro", tbSuministro.getTitularSuministro());
                        jsono.put("tipoServicio", tbSuministro.getIdservicio());
                        jsono.put("montoDeuda", tbSuministro.getDeuda() != null ? tbSuministro.getDeuda() : "0.00");
                        jsono.put("existeSuministro", tbSuministro.getEstadoSuministro() ? "HABILITADO" : "DESHABILITADO");
                        jsono.put("numSuministro", tbSuministro.getNumInscripcion());
                        jsono.put("listaCategorias", listCategorias);
                        jsono.put("diametroConagua", tbSuministro.getDiametroConagua());
                        jsono.put("diametroCodesa", tbSuministro.getDiametroCodesa());
                        jsono.put("situacionConagua", tbSuministro.getSituacionConagua());
                        jsono.put("situacionCodesa", tbSuministro.getSituacionCodesa());

                    }
                }
                rpta.setId(TO_Respuesta.EXITO);
                rpta.setMensaje("DATOS DE PREDIO Y SUMINISTRO CARGADOS CORRECTAMENTE");
                rpta.setData(jsono.toString());

            } else {
                rpta.setId(TO_Respuesta.FRACASO);
                rpta.setMensaje("NO HAY SUMINISTRO RELACIONADO A ESTE PREDIO");

            }
        } catch (NoResultException e) {
            rpta.setId(TO_Respuesta.ERROR_EXCEPCION);
            rpta.setMensaje("EXCECPTION: " + e.toString());

        } catch (Exception ex) {
            verlog.warn("buscarInfoPredioPorNumPredio.htm", ex);
            rpta.setId(TO_Respuesta.ERROR_EXCEPCION);
            rpta.setMensaje("EXCEPTION: " + ex.toString());
        }
        return JSONSerializer.toJSON(rpta).toString();
    }

    /*  @RequestMapping(value = "buscarPredioPorNumPredio.htm")
     public @ResponseBody
     String buscarPredioPorNumPredio(ModelMap modelo, HttpServletRequest request) throws Exception {
    
     Integer numPredio = Util_Request.getInt(request, "numPredio");
     TbPredio tbPredio = null;
     try {
     tbPredio = delegateCatastro.buscarPredio(numPredio);
     JSONObject jsono = new JSONObject();
     jsono.put("numPredio", tbPredio.getNumPredio());
     jsono.put("idDistrito", tbPredio.getTbPredioDireccion().getIdDistrito());
     jsono.put("idProvincia", tbPredio.getTbPredioDireccion().getIdProvincia());
     if (tbPredio != null) {
     return jsono.toString();
     } else {
     return "EXCEPCI&Oacute;N****: NO EXISTE PREDIO";
     }
     } catch (Exception ex) {
     return "EXCEPCI&Oacute;N****: " + ex.toString();
     }
     }
     */
 /* @RequestMapping(value = "buscarCliente.htm")
     public @ResponseBody
     String buscarCliente(HttpServletRequest request) throws Exception {
     String idCliente = request.getParameter("idCliente").trim();
     String idTipoDocumentoT = request.getParameter("tipoDocumento").trim();
     try {
     TbClientePK tbClientePK = new TbClientePK(idTipoDocumentoT, idCliente);
     TbCliente tbCliente = delegateCatastro.buscarCliente(tbClientePK);
     if (tbCliente == null) {
     return "EXCEPCI&Oacute;N: CLIENTE NO ENCONTRADO";
     }
     TO_Cliente tO_Cliente = new TO_Cliente(tbCliente);
     JSON toJSON = JSONSerializer.toJSON(tO_Cliente);
     return toJSON.toString();
     } catch (Exception e) {
     return "EXCEPCI&Oacute;N: " + e.toString();
     }
     } */
    @RequestMapping(value = "guardarCiclos.htm")
    public @ResponseBody
    String guardarCiclo(ModelMap model, HttpServletRequest request) {
        String msg = "";
        TO_Respuesta respuesta = new TO_Respuesta();
        try {
            int idCiclo = Util_Request.getInt(request, "idCiclo");
            String descCiclo = Util_Request.getString(request, "desc");
            int idProvi = Util_Request.getInt(request, "idProvincia");
            int idDistri = Util_Request.getInt(request, "idDistrito");;
            boolean esUpdate = Util_Request.getBoolean(request, "isUpdate");
            TbCiclo tbCiclo = null;
            if (esUpdate) {
                tbCiclo = delegateCatastro.buscarTbCiclo(new TbCicloPK(idCiclo, idProvi, idDistri));
                if (tbCiclo == null) {
                    msg = "CICLO NO SE ENCUENTRA REGISTRADO";
                    respuesta.setMensaje(msg);
                    respuesta.setId(TO_Respuesta.FRACASO);
                } else {
                    tbCiclo.setDescripcion(descCiclo);
                    if (delegateCatastro.actualizarTbCiclo(tbCiclo)) {
                        servicioListas1.cargaListaCiclo();
                        msg = "SE GUARD&Oacute; SATISFACTORIAMENTE";
                        respuesta.setMensaje(msg);
                        respuesta.setId(TO_Respuesta.EXITO);
                    }
                }
            } else {
                tbCiclo = new TbCiclo(new TbCicloPK(idCiclo, idProvi, idDistri));
                tbCiclo.setDescripcion(descCiclo);
                tbCiclo.setVigente(Boolean.TRUE);
                if (delegateCatastro.guardarTbCiclo(tbCiclo)) {
                    servicioListas1.cargaListaCiclo();
                    msg = "SE GUARD&Oacute; SATISFACTORIAMENTE";
                    respuesta.setMensaje(msg);
                    respuesta.setId(TO_Respuesta.EXITO);
                }
            }
        } catch (ExceptionComercial ec) {
            respuesta.setId(TO_Respuesta.FRACASO);
            respuesta.setMensaje(ec.toString());
            verlog.warn("guardarCiclos.htm --------- " + ec.getMessage(), ec);
        } catch (Exception ex) {
            respuesta.setMensaje("EXCEPCI&Oacute;N: " + ex.toString());
            respuesta.setId(TO_Respuesta.ERROR_EXCEPCION);
        }
        return JSONSerializer.toJSON(respuesta).toString();
    }

    @RequestMapping(value = "eliminarCiclo.htm")
    public @ResponseBody
    String eliminarCiclo(ModelMap model, HttpServletRequest request) {
        String msg = "";
        TO_Respuesta respuesta = new TO_Respuesta();
        try {
            int idCiclo = Util_Request.getInt(request, "idCiclo");
            int idProvi = Util_Request.getInt(request, "idProvincia");
            int idDistri = Util_Request.getInt(request, "idDistrito");;
            if (idCiclo != -1) {
                TbCiclo tbCiclo = delegateCatastro.buscarTbCiclo(new TbCicloPK(idCiclo, idProvi, idDistri));
                if (tbCiclo != null) {
                    if (delegateCatastro.eliminarTbCiclo(tbCiclo)) {
                        servicioListas1.cargaListaMarca();
                        msg = "SE ELIMIN&Oacute; SATISFACTORIAMENTE";
                        respuesta.setMensaje(msg);
                        respuesta.setId(TO_Respuesta.EXITO);
                    } else {
                        msg = "" + idCiclo + "-" + idProvi + "-" + idDistri + " NO SE PUDO ELIMINAR";
                        respuesta.setMensaje(msg);
                        respuesta.setId(TO_Respuesta.FRACASO);
                    }
                }
            } else {
                msg = "" + idCiclo + "-" + idProvi + "-" + idDistri + " NO ENCONTRADO";
                respuesta.setMensaje(msg);
                respuesta.setId(TO_Respuesta.FRACASO);
            }
        } catch (Exception ex) {

            respuesta.setMensaje("EXCEPCI&Oacute;N: " + ex.toString());
            respuesta.setId(TO_Respuesta.ERROR_EXCEPCION);
        }
        return JSONSerializer.toJSON(respuesta).toString();
    }
//    @RequestMapping(value = "buscarTodosDiametrosEjecutores.htm")
//    public @ResponseBody
//    String buscarTodosDiametrosEjecutores(HttpServletRequest request) throws Exception {
//               
//        try {
//            
//            List<ca_TableBeanBinding_DiametroEjecucion> lista = delegateCatastro.getListaTodosDiametroEjecutor();
//            
//            JSON toJSON = JSONSerializer.toJSON(lista);
//            return toJSON.toString();
//        } catch (Exception e) {
//            return "EXCEPCI&Oacute;N: " + e.toString();
//        }        
//    }

    @RequestMapping(value = "buscarServicio.htm")
    public @ResponseBody
    String buscarServicio(ModelMap model, HttpServletRequest request) {
        TO_Respuesta rpta = new TO_Respuesta();
        try {
            int num_servicio = Util_Request.getInt(request, "num_servicio");

            TbServicio servicio = delegateCatastro.buscarServicio(num_servicio);
            if (servicio == null) {
                rpta.setId(TO_Respuesta.FRACASO);
                rpta.setMensaje("NO SE ENCONTR&Oacute; EL SERVICIO");
            } else {
                JSONObject obj = new JSONObject();
                obj.put("numServicio", servicio.getNumServicio());
                obj.put("descripcion", servicio.getDescripcion());
                obj.put("flagInscripcion", servicio.getFlagInscripcion());
                obj.put("flagPago", servicio.getFlagPago());
                obj.put("flagSolicitud", servicio.getFlagSolicitud());
                obj.put("generaFactibilidad", servicio.getGeneraFactibilidad());
                obj.put("tiempoAtencion", servicio.getTiempoAtencion());
                obj.put("generaPpto", servicio.getGeneraPpto());
                obj.put("grupoCompatible", servicio.getGrupoCompatible());
                obj.put("idAreaReponsableT", servicio.getIdAreaReponsableT());
                obj.put("idTipoClienteT", servicio.getIdTipoClienteT());
                obj.put("idTipoServicioT", servicio.getIdTipoServicioT());
                obj.put("idUnidadMedidaT", servicio.getIdUnidadMedidaT());
                obj.put("numConcepto", servicio.getTbConceptos().getIdConcepto());
                obj.put("precio", servicio.getPrecio());
                rpta.setId(TO_Respuesta.EXITO);
                rpta.setMensaje("SERVICIO ENCONTRADO");
                rpta.setData(obj.toString());
            }

        } catch (Exception e) {
            rpta.setId(TO_Respuesta.ERROR_EXCEPCION);
            rpta.setMensaje("EXCEPTION: " + e.toString());

        }
        return JSONSerializer.toJSON(rpta).toString();

    }

    @RequestMapping(value = "guardarServicio.htm")
    public @ResponseBody
    String guardarServicio(ModelMap model, HttpServletRequest request) {
        String msg = "";
        TO_Respuesta respuesta = new TO_Respuesta();
        TbServicio servicio;
        try {
            Integer numServicio = Util_Request.getInt(request, "numServicio");
            String descripcion = Util_Request.getStringUpper(request, "descripcion");
            boolean flagInscripcion = Util_Request.getBoolean(request, "flagInscripcion");
            boolean flagPago = Util_Request.getBoolean(request, "flagPago");
            boolean flagSolicitud = Util_Request.getBoolean(request, "flagSolicitud");
            boolean flagSolicitudSimple = Util_Request.getBoolean(request, "flagSolicitudSimple");
            boolean generaFactibilidad = Util_Request.getBoolean(request, "generaFactibilidad");
            boolean generaPpto = Util_Request.getBoolean(request, "generaPpto");
            boolean requiereCantidad = Util_Request.getBoolean(request, "requiereCantidad");
            //int grupoCompatible = Util_Request.getInt(request, "grupoCompatible");
            int tiempoAtencion = Util_Request.getInt(request, "tiempoAtencion");
            Long idConcepto = Util_Request.getLong(request, "idConcepto");
            String idAreaReponsableT = Util_Request.getString(request, "idAreaReponsableT");
            String idTipoClienteT = Util_Request.getString(request, "idTipoClienteT");
            String idTipoServicioT = Util_Request.getString(request, "idTipoServicioT");
            String idUnidadMedidaT = Util_Request.getString(request, "idUnidadMedidaT");
            Integer idClaseActividadT = Util_Request.getInt(request, "idClaseActividadT");
            //int idDistri = Util_Request.getInt(request, "numConcepto")No sabemos para ke vanesa usaba num de concepto
            BigDecimal precio = new BigDecimal(Util_Request.getDouble(request, "precio"));
            boolean isNuevo = (numServicio == null);
            servicio = isNuevo ? servicio = new TbServicio() : delegateCatastro.buscarServicio(numServicio);
            if (servicio.getDiametroConexion() == null) {
                servicio.setDiametroConexion(BigDecimal.ZERO);
            }
            if (servicio.getDiametroConexionRed() == null) {
                servicio.setDiametroConexionRed(BigDecimal.ZERO);
            }

            servicio.setDescripcion(descripcion);
            servicio.setFlagInscripcion(flagInscripcion);

            servicio.setFlagPago(flagPago);
            servicio.setFlagSolicitud(flagSolicitud);
            servicio.setFlagSolicitudSimple(flagSolicitudSimple);
            servicio.setGeneraFactibilidad(generaFactibilidad);
            servicio.setGeneraPpto(generaPpto);
            servicio.setFlagEspecificarCantidad(requiereCantidad);
            //servicio.setGrupoCompatible(grupoCompatible);
            servicio.setIdAreaReponsableT(idAreaReponsableT);
            servicio.setIdTipoClienteT(idTipoClienteT);
            servicio.setIdTipoServicioT(idTipoServicioT);
            servicio.setIdUnidadMedidaT(idUnidadMedidaT);
            servicio.setIdClaseActividadT(idClaseActividadT);
            servicio.setTiempoAtencion(tiempoAtencion);
            //servicio.setNumConcepto(numServicio);
            servicio.setTbConceptos(new TbConceptos(idConcepto));
            servicio.setPrecio(precio);
            servicio.setFlagHabilitado(Boolean.TRUE);
            if (isNuevo) {
                delegateMAC.guardarServicio(servicio);
            } else {
                delegateMAC.actualizarServicio(servicio);
            }
            respuesta.setId(TO_Respuesta.EXITO);
            respuesta.setMensaje("EL SERVICIO SE GUARD&Oacute; SATISFACTORIAMENTE");
            JSONObject data = new JSONObject();
            data.put("numServicio", servicio.getNumServicio());
            respuesta.setData(data.toString());
        } catch (Exception e) {
            respuesta.setId(TO_Respuesta.ERROR_EXCEPCION);
            respuesta.setMensaje("EXCEPTION:" + e.toString());
            verlog.warn(e.toString(), e);
        } finally {
            return JSONSerializer.toJSON(respuesta).toString();
        }
    }

    @RequestMapping(value = "guardarGrupo.htm")
    public @ResponseBody
    String guardarGrupo(ModelMap model, HttpServletRequest request) {
        String msg = "";
        TO_Respuesta respuesta = new TO_Respuesta();
        try {
            String numGrupo = Util_Request.getString(request, "numGrupo");
            if (numGrupo != null) {
                numGrupo = numGrupo.trim().toUpperCase();
            } else {
                numGrupo = "";
            }
            String descripcion = Util_Request.getString(request, "descripcion").toUpperCase().trim();
            Boolean flagHabilitado = Util_Request.getBoolean(request, "flagHabilitado");

            //SI LONGITUD NUMGRUPO >0 ENTONCES ACTUALIZAR OTRO CASO ES NUEVO
            if (numGrupo.length() > 0) {
                //SOLO SE ACTUALIZA LA DESCRIPCION
                int $numGrupo = Integer.parseInt(numGrupo);
                TbGrupo tbGrupo = delegateCatastro.buscarTbGrupo($numGrupo);
                if (tbGrupo == null) {
                    msg = "NO SE HA GUARDADO EL GRUPO POR MOTIVOS QUE NO SE ENCUENTRA EL GRUPO CON N&Uacute;MERO :" + $numGrupo;
                    respuesta.setMensaje(msg);
                    respuesta.setId(TO_Respuesta.FRACASO);
                } else {
                    tbGrupo.setDescripcionGrupo(descripcion);
                    tbGrupo.setFlagHabilitado(flagHabilitado);
                    boolean actualizar = delegateCatastro.actualizarTbGrupo(tbGrupo);
                    msg = "EL GRUPO SE HA ACTUALIZADO SATISFACTORIAMENTE";
                    respuesta.setMensaje(msg);
                    respuesta.setId(TO_Respuesta.EXITO);
                }
            } else {
                TbGrupo tbGrupo = new TbGrupo();
                tbGrupo.setDescripcionGrupo(descripcion);
                tbGrupo.setNumGrupoAntes(0);// A PEDIDO DE CMOP
                tbGrupo.setFechaRegistro(new Fecha().getDate());
                tbGrupo.setIdUsuarioRegistro(servicioUsuario.getDniUsuario());
                tbGrupo.setNombreUsuarioRegistro(servicioUsuario.getUsuarioLogueado());
                tbGrupo.setFlagHabilitado(flagHabilitado);
                boolean guardarTbGrupo = delegateCatastro.guardarTbGrupo(tbGrupo);
                if (guardarTbGrupo) {
                    msg = "EL GRUPO SE HA GUARDADO SATISFACTORIAMENTE";
                    respuesta.setMensaje(msg);
                    respuesta.setId(TO_Respuesta.EXITO);
                } else {
                    msg = "EL GRUPO NO SE HA GUARDADO";
                    respuesta.setMensaje(msg);
                    respuesta.setId(TO_Respuesta.FRACASO);
                }
            }
            servicioListas1.cargaListaGrupo();
            return JSONSerializer.toJSON(respuesta).toString();
        } catch (Exception ex) {

            respuesta.setMensaje("EXCEPCI&Oacute;N: " + ex.toString());
            respuesta.setId(TO_Respuesta.ERROR_EXCEPCION);
            verlog.warn(ex.toString(), ex);
            return JSONSerializer.toJSON(respuesta).toString();
        }
    }

    @RequestMapping(value = "eliminarGrupo.htm")
    public @ResponseBody
    String eliminarGrupo(ModelMap model, HttpServletRequest request) {
        String msg = "";
        TO_Respuesta respuesta = new TO_Respuesta();
        try {
            String numGrupo = Util_Request.getString(request, "numGrupo").trim().toUpperCase();
            int $numGrupo = Integer.parseInt(numGrupo);
            TbGrupo tbGrupo = delegateCatastro.buscarTbGrupo($numGrupo);
            if (tbGrupo == null) {
                msg = "NO SE HA ELIMINADO EL GRUPO POR MOTIVOS QUE NO SE EXISTE EL GRUPO CON N&Uacute;MERO :" + $numGrupo;
                respuesta.setMensaje(msg);
                respuesta.setId(TO_Respuesta.FRACASO);
            } else {
                boolean eliminar = delegateCatastro.eliminarTbGrupo(tbGrupo);
                msg = "EL GRUPO SE HA ELIMINADO SATISFACTORIAMENTE";
                respuesta.setMensaje(msg);
                respuesta.setId(TO_Respuesta.EXITO);
            }
            servicioListas1.cargaListaGrupo();
            return JSONSerializer.toJSON(respuesta).toString();
        } catch (Exception ex) {

            respuesta.setMensaje("EXCEPCI&Oacute;N: " + ex.toString());
            respuesta.setId(TO_Respuesta.ERROR_EXCEPCION);
            return JSONSerializer.toJSON(respuesta).toString();
        }
    }

    @RequestMapping(value = "eliminarServicio.htm")
    public @ResponseBody
    String eliminarServicio(ModelMap model, HttpServletRequest request) {

        TO_Respuesta respuesta = new TO_Respuesta();
        TbServicio servicio;
        try {
            int numServicio = Util_Request.getInt(request, "numServicio");
            servicio = delegateCatastro.buscarServicio(numServicio);
            delegateCatastro.eliminarServicio(servicio);
            respuesta.setId(TO_Respuesta.EXITO);
            respuesta.setMensaje("EL SERVICIO NUM:" + numServicio + " SE  ELIMIN&Oacute; SATISFACTORIAMENTE");
        } catch (Exception e) {
            respuesta.setId(TO_Respuesta.ERROR_EXCEPCION);
            respuesta.setMensaje("EXCEPTION: " + e.toString());

        }
        return JSONSerializer.toJSON(respuesta).toString();
    }

    @RequestMapping(value = "verificarSuministroPadre.htm")
    public @ResponseBody
    String verificarSuministroPadre(ModelMap model, HttpServletRequest request) {
        TO_Respuesta respuesta = new TO_Respuesta();
        TbServicio servicio;
        try {
            long numInscripcion = Util_Request.getInt(request, "numInscripcion");
            String tipoSuministro = Util_Request.getString(request, "tipoSuministro");
            Integer numContrato = Util_Request.getInt(request, "numContrato");
            boolean esPrincipal = delegateCatastro.verificaSuministroPadre(numInscripcion);
            if (esPrincipal) {
                if (Parametro.IdTipoSuministroT_MULTIFAMILIAR_AREA_COMUN.compare(tipoSuministro)) {
                    Long numInscripcionAC = delegateCatastro.buscarSuministroACPorNumInscripcionPadre(numInscripcion);
                    if (numInscripcionAC != null) {
                        respuesta.setId(TO_Respuesta.FRACASO);
                        respuesta.setMensaje("EL SUMINISTRO PADRE " + numInscripcion + " YA POSEE AREA COM&UacuteN");
                    }
                } else {
                    //                    boolean poseePredioContrato_Suministro = delegateCatastro.poseePredioContrato_Suministro(numContrato);
                    //                    if (!poseePredioContrato_Suministro) {
                    TbOficioRpta buscarActualOficioRptaNumContrato = delegateCatastro.buscarActualOficioRptaNumContrato(numContrato);
                    TbFactibilidad tbFactibilidad = buscarActualOficioRptaNumContrato.getTbFactibilidad();
                    TbPredio tbPredio = delegateCatastro.buscarPredioxNumFactibilidad(tbFactibilidad.getNumFactibilidad());

                    if (tbPredio != null) {
                        TO_Predio toPredio = new TO_Predio();
                        toPredio.setIdPredio(tbPredio.getNumPredio());
                        respuesta.setData(JSONSerializer.toJSON(toPredio).toString());
                        respuesta.setId(TO_Respuesta.EXITO);
                        respuesta.setMensaje("SE ENCONTR&Oacute; UN SUMINISTRO PADRE " + numInscripcion);
                    } else {
                        respuesta.setId(TO_Respuesta.FRACASO);
                        respuesta.setMensaje("NO EXISTE PREDIO PARA EL CONTRATO: " + numContrato);
                    }
                    //                    tbPredio.get(0).getNumPredio();
//                    TbContratoSuministro buscarContrato = delegateCatastro.buscarContrato(numContrato);
//                    buscarContrato.getNumSolicitud();
//                    if (buscarContrato != null) {
//                        Long numeroPredio = buscarContrato.getNumpredio();
//                        if (numeroPredio != null) {
//                            TbPredio tbPredio = delegateCatastro.buscarPredio(numeroPredio);
//                            TbPredioDireccion tbPredioDireccion = delegateCatastro.buscarDireccion(numeroPredio.intValue());
//                            TbPredioTitular tbPredioTitular = delegateCatastro.buscarPredioTitular(numeroPredio);

//                            TO_PredioDireccion toDireccion = new TO_PredioDireccion();
//                            toDireccion.setNumDepartamento(tbPredioDireccion.getNroDepartamento());
//                            toDireccion.setPiso(tbPredioDireccion.getPiso());
//                            toDireccion.setReferencia(tbPredioDireccion.getReferencia());
//                            toPredio.setTo_PredioDireccion(toDireccion);
//                            toPredio.setNumDocTitular(tbPredioTitular.getIdCliente());
//
//                            toPredio.setApMaternoTitular(tbPredioTitular.getApellidoMaterno());
//                            toPredio.setApPaternoTitular(tbPredioTitular.getApellidoPaterno());
//                            toPredio.setIdTipoDocTitular(tbPredioTitular.getIdTipoDocumentoT());
//                            toPredio.setNombreTitular(tbPredioTitular.getNombre());
//
//                            respuesta.setData(JSONSerializer.toJSON(toPredio).toString());
//                        } else {
//                            respuesta.setData(null);
//                        }
//                    } else {
//                        respuesta.setId(TO_Respuesta.FRACASO);
//                        respuesta.setMensaje("YA SE HA REGISTRADO UN PREDIO PARA EL CONTRATO: " + numContrato);
//                    }
//                    }
//                }
                }
            } else {
                respuesta.setId(TO_Respuesta.FRACASO);
                respuesta.setMensaje("EL SUMINISTRO: " + numInscripcion + " NO ES UN SUMINISTRO MULTIFAMILIAR PRINCIPAL");
            }
        } catch (ExceptionAdministrarSuministro ex) {
            respuesta.setId(TO_Respuesta.FRACASO);
            respuesta.setMensaje(ex.toString());
            verlog.warn(ex.toString(), ex);
        } catch (Exception ex) {
            respuesta.setId(TO_Respuesta.ERROR_EXCEPCION);
            respuesta.setMensaje("EXCEPTION: " + ex.toString());
            verlog.warn(ex.toString(), ex);
        } finally {
            return JSONSerializer.toJSON(respuesta).toString();
        }

    }

    @RequestMapping(value = "obtenerInfoPredioFromFactibilidad.htm")
    public @ResponseBody
    String obtenerInfoPredioFromFactibilidad(HttpServletRequest request) throws Exception {
        TO_Respuesta respuesta = new TO_Respuesta();
        try {
            long numFactibilidad = Long.parseLong(request.getParameter("numFactibilidad").trim());
            boolean numIncripcionEncontrado = delegateCatastro.buscarNumInscripcion_x_NumFactibilidad(numFactibilidad);
            if (!numIncripcionEncontrado) {
                ca_FactibilidadToPredio predioFromFactibilidad = delegateCatastro.getPredioFromFactibilidad(numFactibilidad);
                if (predioFromFactibilidad == null) {
                    respuesta.setMensaje("FACTIBILIDAD NO ENCONTRADA");
                    respuesta.setId(TO_Respuesta.FRACASO);
                } else if (predioFromFactibilidad.getFlagAnulada()) {
                    respuesta.setMensaje("FACTIBILIDAD ANULADA");
                    respuesta.setId(TO_Respuesta.FRACASO);
                } else {
                    predioFromFactibilidad.setDireccion(HelperCadenas.convierteComillasQuotHtml(predioFromFactibilidad.getDireccion()));
                    JSON toJSON = JSONSerializer.toJSON(predioFromFactibilidad);
                    respuesta.setMensaje("FACTIBILIDAD N&Uacute;MERO: " + numFactibilidad + " ENCONTRADA");
                    respuesta.setId(TO_Respuesta.EXITO);
                    respuesta.setData(toJSON.toString());
                }
            } else {
                respuesta.setMensaje("SOLICITUD DE SERVICIO PROVIENE DE SUMINISTRO EXISTENTE");
                respuesta.setId(TO_Respuesta.FRACASO);
            }
        } catch (Exception ex) {
            respuesta.setMensaje("EXCEPCI&Oacute;N : " + ex.toString());
            respuesta.setId(TO_Respuesta.ERROR_EXCEPCION);
            verlog.warn("obtenerInfoPredioFromFactibilidad.htm", ex);
        } finally {
            verlog.debug(JSONSerializer.toJSON(respuesta).toString());
            return JSONSerializer.toJSON(respuesta).toString();
        }
    }

    @RequestMapping(value = "existePredioPorCodigoCatastral.htm")
    public @ResponseBody
    String existePredioPorCodigoCatastral(HttpServletRequest request) {
        TO_Respuesta respuesta = new TO_Respuesta();
        try {

            int id_provincia = Util_Request.getInt(request, "provincia");//Integer.parseInt(request.getParameter("provincia").trim());
            int id_distrito = Util_Request.getInt(request, "distrito");//Integer.parseInt(request.getParameter("distrito").trim());
            int id_sector = Util_Request.getInt(request, "sector");//Integer.parseInt(request.getParameter("sector").trim());
            int id_manzana = Util_Request.getInt(request, "manzana");//Integer.parseInt(request.getParameter("manzana").trim());
            int id_lote = Util_Request.getInt(request, "lote");//Integer.parseInt(request.getParameter("lote").trim());
            int id_sublote = Util_Request.getInt(request, "sublote");//Util_Request.getInt(request, "sublote");
            boolean exProvDisSec = delegateCatastro.veriProvDisSec(id_provincia, id_distrito, id_sector);
            if (exProvDisSec) {
                boolean exProvDisSecMan = delegateCatastro.veriProvDisSecMan(id_provincia, id_distrito, id_sector, id_manzana);
                if (exProvDisSecMan) {

                    boolean disponible = delegateCatastro.verificarPredio_Disponible(id_provincia, id_distrito, id_sector, id_manzana, id_lote, id_sublote);
                    if (disponible) {
                        respuesta.setId(TO_Respuesta.EXITO);
                        respuesta.setMensaje("PREDIO DISPONIBLE. COMPLETE DATOS PARA REGISTRAR EL NUEVO PREDIO");
                    } else {
                        respuesta.setId(TO_Respuesta.FRACASO);
                        respuesta.setMensaje("YA EXISTE PREDIO CON ESE C&Oacute;DIGO CATASTRAL");
                    }
                } else {
                    respuesta.setId(TO_Respuesta.FRACASO);
                    respuesta.setMensaje("NO EXISTE MANZANA");
                }
            } else {
                respuesta.setId(TO_Respuesta.FRACASO);
                respuesta.setMensaje("NO EXISTE SECTOR");
            }
        } catch (Exception ex) {
            respuesta.setId(TO_Respuesta.ERROR_EXCEPCION);

            respuesta.setMensaje(ex.toString());
            verlog.warn(ex.toString(), ex);
        } finally {
            verlog.debug(JSONSerializer.toJSON(respuesta).toString());
            return JSONSerializer.toJSON(respuesta).toString();
        }
    }

    @RequestMapping(value = "guardarPredioDesdeFactibilidad.htm")
    public @ResponseBody
    String guardarPredioDesdeFactibilidad(HttpServletRequest request) {
        TO_Respuesta respuesta = new TO_Respuesta();
        try {
            //PREDIO            
            String estadoPredio = request.getParameter("estPredio").trim();
            int lotePredio = Integer.parseInt(request.getParameter("lote").trim());
            int sublotePredio = Integer.parseInt(request.getParameter("sublote").trim());
            int sectorPredio = Integer.parseInt(request.getParameter("sector").trim());
            int manzanaPredio = Integer.parseInt(request.getParameter("mzn").trim());
            String tipoConstruccion = request.getParameter("tConst").trim();
            String direccionPredio = request.getParameter("dir").trim().toUpperCase();
            Long numSuministroElectrico = Util_Request.getLong(request, "numSuministroElectrico");
            //DIRECCION DEL PREDIO
            String departamento = request.getParameter("nDep").trim().length() != 0 ? request.getParameter("nDep").trim().toUpperCase() : null;
            Integer piso = request.getParameter("piso").trim().length() != 0 ? new Integer(request.getParameter("piso").trim()) : null;
            String referencia = request.getParameter("ref").trim().length() != 0 ? request.getParameter("ref").trim().toUpperCase() : null;
            //COMPLEMENTARIO
            String tipoPropiedad = request.getParameter("tProp").trim().length() != 0 ? request.getParameter("tProp").trim() : null;
            String reservorio = request.getParameter("reser").trim().length() != 0 ? request.getParameter("reser").trim() : null;
            String piscina = request.getParameter("pisc").trim().length() != 0 ? request.getParameter("pisc").trim() : null;
            String materialConstruccion = request.getParameter("matConst").trim().length() != 0 ? request.getParameter("matConst").trim() : null;
            String tipoColectorDesague = request.getParameter("colDesa").trim().length() != 0 ? request.getParameter("colDesa").trim() : null;
            Integer numHabitantes = Util_Request.getInt(request, "numHabitantes");
            boolean flagHabitado = Util_Request.getBoolean(request, "flagHabitado");
            String idTipoHuertoJardinT = Util_Request.getString(request, "idTipoHuertoJardinT");
            Boolean flagTienePista = Util_Request.getBoolean(request, "flagTienePista");
            String idMaterialPistaT = Util_Request.getString(request, "idMaterialPistaT");
            Boolean flagTieneVereda = Util_Request.getBoolean(request, "flagTieneVereda");
            long numFactibilidad = Long.parseLong(request.getParameter("nFact").trim());
            ca_FactibilidadToPredio predioFromFactibilidad = delegateCatastro.getPredioFromFactibilidad(numFactibilidad);
            boolean disponible = delegateCatastro.verificarPredio_Disponible(predioFromFactibilidad.getIdProvincia(), predioFromFactibilidad.getIdDistrito(), sectorPredio, manzanaPredio, lotePredio, sublotePredio);
            if (disponible) {
                Long numSolicitud = predioFromFactibilidad.getNumSolicitud();
                TbSolicitudDatosComplementariosPK tbSolicitudDatosComplementariosPK = new TbSolicitudDatosComplementariosPK(numSolicitud, Parametro.IdTipoComplementoSolicitudT_SOLICITANTE.getVal());
                TbSolicitudDatosComplementarios tbSolicitudDatosComplementariosSolicitante = delegateCatastro.buscarTbSolicitudDatosComplementarios(tbSolicitudDatosComplementariosPK);

                Integer numeroPisos = request.getParameter("nPisos").trim().length() != 0 ? new Integer(request.getParameter("nPisos").trim()) : null;
                Double areaLote = request.getParameter("aLote").trim().length() != 0 ? new Double(request.getParameter("aLote").trim()) : null;
                Double frentera = request.getParameter("frente").trim().length() != 0 ? new Double(request.getParameter("frente").trim()) : null;
                Double areaConstruida = request.getParameter("aConst").trim().length() != 0 ? new Double(request.getParameter("aConst").trim()) : null;
                TbPredio tbPredio = new TbPredio();
                tbPredio.setDireccionPredioConjunta(direccionPredio);
                tbPredio.setFechaRegistro(Calendar.getInstance().getTime());
                tbPredio.setIdEstadoPredioT(estadoPredio);
                tbPredio.setIdTipoConstruccionT(tipoConstruccion);
                tbPredio.setNumSuministroElectrico(numSuministroElectrico);
                tbPredio.setLote(lotePredio);
                tbPredio.setSublote(sublotePredio);
                tbPredio.setTbFactibilidad(new TbFactibilidad(numFactibilidad));
                tbPredio.getTbFactibilidad().setNumFactibilidad(numFactibilidad);
                TbManzanaPK tbManzanaPK = new TbManzanaPK(manzanaPredio, sectorPredio, predioFromFactibilidad.getIdProvincia(), predioFromFactibilidad.getIdDistrito());
                TbManzana tbManzana = new TbManzana(tbManzanaPK);
                tbPredio.setTbManzana(tbManzana);
                tbPredio.setIdUsuarioRegistro(servicioUsuario.getUsuario().getIdUsuario());
                tbPredio.setNombreUsuarioRegistro(servicioUsuario.getUsuario().getNombreCalculado());

                TbPredioDireccion tbPredioDireccion = new TbPredioDireccion();
                tbPredioDireccion.setIdDistrito(predioFromFactibilidad.getIdDistrito());
                tbPredioDireccion.setIdProvincia(predioFromFactibilidad.getIdProvincia());
                tbPredioDireccion.setIdVia(predioFromFactibilidad.getIdVia());
                tbPredioDireccion.setIdZona(predioFromFactibilidad.getIdZona());
                tbPredioDireccion.setLote(predioFromFactibilidad.getLote());
                tbPredioDireccion.setManzana(predioFromFactibilidad.getManzana());
                tbPredioDireccion.setNroDepartamento(departamento);
                tbPredioDireccion.setNumero(predioFromFactibilidad.getNumMunicipal());
                tbPredioDireccion.setPiso(piso);
                tbPredioDireccion.setReferencia(referencia);
                tbPredioDireccion.setTbVia(new TbVia(predioFromFactibilidad.getNumVia()));
                tbPredioDireccion.setTbZona(new TbZona(predioFromFactibilidad.getNumZona()));

                TbPredioComplementario tbPredioComplementario = new TbPredioComplementario();
                tbPredioComplementario.setAreaConstruida(areaConstruida);
                tbPredioComplementario.setAreaLote(areaLote);
                tbPredioComplementario.setFrentera(frentera);
                tbPredioComplementario.setNumPisos(numeroPisos);
                tbPredioComplementario.setIdTipoColectorDesT(tipoColectorDesague);
                tbPredioComplementario.setIdTipoMaterialConstruccionT(tipoConstruccion);
                tbPredioComplementario.setIdTipoMaterialConstruccionT(materialConstruccion);
                tbPredioComplementario.setIdTipoPiscinaT(piscina);
                tbPredioComplementario.setIdTipoPropiedadT(tipoPropiedad);
                tbPredioComplementario.setIdTipoReservorioT(reservorio);
                tbPredioComplementario.setFlagHabitado(flagHabitado);
                tbPredioComplementario.setNumHabitantes(numHabitantes);
                tbPredioComplementario.setIdTipoHuertoJardinT(idTipoHuertoJardinT);
                tbPredioComplementario.setFlagTienePista(flagTienePista);
                tbPredioComplementario.setIdTipoMaterialPistaT(idMaterialPistaT);
                tbPredioComplementario.setFlagTieneVereda(flagTieneVereda);
                
                TbPredioTitular tbPredioTitular = new TbPredioTitular();
                tbPredioTitular.setApellidoMaterno(tbSolicitudDatosComplementariosSolicitante.getApellidoMaterno());
                tbPredioTitular.setApellidoPaterno(tbSolicitudDatosComplementariosSolicitante.getApellidoPaterno());
                tbPredioTitular.setFechaAlta(Calendar.getInstance().getTime());
                tbPredioTitular.setHabilitado(true);
                tbPredioTitular.setIdCliente(tbSolicitudDatosComplementariosSolicitante.getCodigoCliente());
                tbPredioTitular.setIdDistrito(tbSolicitudDatosComplementariosSolicitante.getIdDistrito());
                tbPredioTitular.setIdProvincia(tbSolicitudDatosComplementariosSolicitante.getIdProvincia());
                tbPredioTitular.setIdTipoDocumentoT(tbSolicitudDatosComplementariosSolicitante.getIdTipoDocumentoT());
                tbPredioTitular.setNombre(tbSolicitudDatosComplementariosSolicitante.getNombre());

                ObjetoRegistrarPredio orp = new ObjetoRegistrarPredio();
                orp.setTbPredioDireccion(tbPredioDireccion);
                orp.setTbPredio(tbPredio);
                orp.setTbPredioComplementario(tbPredioComplementario);
                orp.setTbPredioTitular(tbPredioTitular);
                boolean op = delegateCatastro.registrarPredio(orp);
                if (op) {
                    respuesta.setMensaje("SE HA REGISTRADO EL PREDIO SATISFACTORIAMENTE, N&Uacute;MERO DE PREDIO " + orp.getTbPredio().getNumPredio());
                    respuesta.setId(TO_Respuesta.EXITO);
                    respuesta.setData(orp.getTbPredio().getNumPredio().toString());
                } else {
                    respuesta.setMensaje("NO SE REGISTRADO EL PREDIO");
                    respuesta.setId(TO_Respuesta.FRACASO);
                }
            } else {
                respuesta.setId(TO_Respuesta.FRACASO);
                respuesta.setMensaje("UN PREDIO CON ESTE MISMO C&Oacute;DIGO CATASTRAL,A SIDO REGISTRADO HACE POCOS INSTANTES, ACTUALICE LOS DATOS");

            }
        } catch (ExceptionAdministrarPredio ex) {
            respuesta.setId(TO_Respuesta.FRACASO);
            respuesta.setMensaje(ex.toString());
            verlog.warn("guardarPredioDesdeFactibilidad.htm", ex);
        } catch (Exception ex) {
            respuesta.setId(TO_Respuesta.ERROR_EXCEPCION);
            respuesta.setMensaje("EXCEPCI&Oacute;N:" + ex.toString());
            verlog.warn("guardarPredioDesdeFactibilidad.htm", ex);

        } finally {
            verlog.debug(JSONSerializer.toJSON(respuesta).toString());
            return JSONSerializer.toJSON(respuesta).toString();
        }
    }

    @RequestMapping(value = "guardarPredioPorCatastro.htm")
    public @ResponseBody
    String guardarPredioPorCatastro(HttpServletRequest request) {
        TO_Respuesta respuesta = new TO_Respuesta();
        try {

            //PREDIO            
            int idProvinciaPredio = Util_Request.getInt(request, "idProv");
            int idDistritoPredio = Util_Request.getInt(request, "idDist");
            String estadoPredio = Util_Request.getString(request, "estPredio");
            int lotePredio = Util_Request.getInt(request, "lote");
            int sublotePredio = Util_Request.getInt(request, "sublote");
            int sectorPredio = Util_Request.getInt(request, "sector");
            int manzanaPredio = Util_Request.getInt(request, "mzn");
            String tipoConstruccion = Util_Request.getString(request, "tConst");
            String direccionPredio = Util_Request.getStringUpper(request, "dir");
            Long numSuministroElectrico = Util_Request.getLong(request, "numSuministroElectrico");
            /*DATOS COMPLEMENTARIOS Y TITULAR DEL PREDIO*/
            JSONObject jsonodcp = JSONObject.fromObject(Util_Request.getString(request, "toDatosConexionesPredio"), JSON_Util.getJsonConfigMayus());
            JSONObject jsono = JSONObject.fromObject(Util_Request.getString(request, "toTitularPredio"), JSON_Util.getJsonConfigMayus());

            boolean disponible = delegateCatastro.verificarPredio_Disponible(idProvinciaPredio, idDistritoPredio, sectorPredio, manzanaPredio, lotePredio, sublotePredio);
            if (disponible) {

                //DIRECCION DEL PREDIO            
                Integer numZona = Util_Request.getInt(request, "numZonaD");
                Integer numVia = Util_Request.getInt(request, "numViaD");
                String mznD = Util_Request.getString(request, "mznD");
                String loteD = Util_Request.getString(request, "loteD");
                String numeroD = Util_Request.getString(request, "numD");
                String departamento = Util_Request.getString(request, "nDep");
                Integer piso = Util_Request.getInt(request, "piso");
                String referencia = Util_Request.getStringUpper(request, "ref");
                //COMPLEMENTARIO
                String tipoPropiedad = Util_Request.getString(request, "tProp");
                String reservorio = Util_Request.getString(request, "reser");
                String piscina = Util_Request.getString(request, "pisc");
                String materialConstruccion = Util_Request.getString(request, "matConst");
                String tipoColectorDesague = Util_Request.getString(request, "colDesa");

                Integer numeroPisos = Util_Request.getInt(request, "nPisos");
                Double areaLote = Util_Request.getDouble(request, "aLote");
                Double frentera = Util_Request.getDouble(request, "frente");
                Double areaConstruida = Util_Request.getDouble(request, "aConst");
                Integer numHabitantes = Util_Request.getInt(request, "numHabitantes");
                boolean flagHabitado = Util_Request.getBoolean(request, "flagHabitado");
                String idTipoHuertoJardinT = Util_Request.getString(request, "idTipoHuertoJardinT");
                Boolean flagTienePista = Util_Request.getBoolean(request, "flagTienePista");
                String idMaterialPistaT = Util_Request.getString(request, "idMaterialPistaT");
                Boolean flagTieneVereda = Util_Request.getBoolean(request, "flagTieneVereda");

                TbPredio tbPredio = new TbPredio();
                tbPredio.setDireccionPredioConjunta(direccionPredio);
                tbPredio.setFechaRegistro(Calendar.getInstance().getTime());
                tbPredio.setIdEstadoPredioT(estadoPredio);
                tbPredio.setIdTipoConstruccionT(tipoConstruccion);
                tbPredio.setNumSuministroElectrico(numSuministroElectrico);
                tbPredio.setLote(lotePredio);
                tbPredio.setSublote(sublotePredio);
                tbPredio.setTbFactibilidad(null);
                tbPredio.setIdUsuarioRegistro(servicioUsuario.getUsuario().getIdUsuario());
                tbPredio.setNombreUsuarioRegistro(servicioUsuario.getUsuario().getNombreCalculado());
                TbManzanaPK tbManzanaPK = new TbManzanaPK(manzanaPredio, sectorPredio, idProvinciaPredio, idDistritoPredio);
                TbManzana tbManzana = new TbManzana(tbManzanaPK);
                tbPredio.setTbManzana(tbManzana);

                if (jsonodcp != null && !jsonodcp.isEmpty()) {
                    tbPredio.setFlagConexionAgua(jsonodcp.getBoolean("flagConexionAgua"));
                    tbPredio.setFlagConexionDesague(jsonodcp.getBoolean("flagConexionDesague"));
                    if (tbPredio.getFlagConexionAgua()) {
                        tbPredio.setIdOrigenCoaguaFisicaT(jsonodcp.getString("idOrigenCoaguaFisicaT"));
                        tbPredio.setTbProyectoConexionesAgua(new TbProyectoConexiones(jsonodcp.getLong("idCorrProyectoCoagua")));
                    }
                    if (tbPredio.getFlagConexionDesague()) {
                        tbPredio.setIdOrigenCodesaFisicaT(jsonodcp.getString("idOrigenCodesaFisicaT"));
                        tbPredio.setTbProyectoConexionesDesague(new TbProyectoConexiones(jsonodcp.getLong("idCorrProyectoCodesa")));
                    }
                }

                TbPredioTitular tbPredioTitular = null;
                if (jsono != null && !jsono.isEmpty()) {
                    //TITULAR DEL PREDIO
                    tbPredioTitular = new TbPredioTitular();
                    tbPredioTitular.setApellidoMaterno(jsono.getString("apellidoMaterno"));
                    tbPredioTitular.setApellidoPaterno(jsono.getString("apellidoPaterno"));
                    tbPredioTitular.setFechaAlta(Calendar.getInstance().getTime());
                    tbPredioTitular.setHabilitado(true);
                    tbPredioTitular.setIdCliente(jsono.getString("numDocumento"));
                    tbPredioTitular.setIdDistrito(idDistritoPredio);
                    tbPredioTitular.setIdProvincia(idProvinciaPredio);
                    tbPredioTitular.setIdTipoDocumentoT(jsono.getString("idTipoDocumentoT"));
                    tbPredioTitular.setNombre(Parametro.IdTipoDocumentoT_RUC.compare(tbPredioTitular.getIdTipoDocumentoT())
                            ? jsono.getString("razonSocial") : jsono.getString("nombres"));
                }

                TbPredioDireccion tbPredioDireccion = new TbPredioDireccion();
                tbPredioDireccion.setIdDistrito(idDistritoPredio);
                tbPredioDireccion.setIdProvincia(idProvinciaPredio);
                tbPredioDireccion.setLote(loteD);
                tbPredioDireccion.setManzana(mznD);
                tbPredioDireccion.setNroDepartamento(departamento);
                tbPredioDireccion.setNumero(numeroD);
                tbPredioDireccion.setPiso(piso);
                tbPredioDireccion.setReferencia(referencia);
                tbPredioDireccion.setTbVia(new TbVia(numVia));
                tbPredioDireccion.setTbZona(new TbZona(numZona));

                TbPredioComplementario tbPredioComplementario = new TbPredioComplementario();
                tbPredioComplementario.setAreaConstruida(areaConstruida);
                tbPredioComplementario.setAreaLote(areaLote);
                tbPredioComplementario.setFrentera(frentera);
                tbPredioComplementario.setNumPisos(numeroPisos);
                tbPredioComplementario.setIdTipoColectorDesT(tipoColectorDesague);
                tbPredioComplementario.setIdTipoMaterialConstruccionT(tipoConstruccion);
                tbPredioComplementario.setIdTipoMaterialConstruccionT(materialConstruccion);
                tbPredioComplementario.setIdTipoPiscinaT(piscina);
                tbPredioComplementario.setIdTipoPropiedadT(tipoPropiedad);
                tbPredioComplementario.setIdTipoReservorioT(reservorio);
                tbPredioComplementario.setFlagHabitado(flagHabitado);
                tbPredioComplementario.setNumHabitantes(numHabitantes);
                tbPredioComplementario.setIdTipoHuertoJardinT(idTipoHuertoJardinT);
                tbPredioComplementario.setFlagTienePista(flagTienePista);
                tbPredioComplementario.setIdTipoMaterialPistaT(idMaterialPistaT);
                tbPredioComplementario.setFlagTieneVereda(flagTieneVereda);
                

                ObjetoRegistrarPredio orp = new ObjetoRegistrarPredio();
                orp.setTbPredioDireccion(tbPredioDireccion);
                orp.setTbPredio(tbPredio);
                orp.setTbPredioComplementario(tbPredioComplementario);
                orp.setTbPredioTitular(tbPredioTitular != null ? tbPredioTitular : null);
                boolean op = delegateCatastro.registrarPredio(orp);
                if (op) {
                    respuesta.setMensaje("SE HA REGISTRADO EL PREDIO SATISFACTORIAMENTE, N&Uacute;MERO DE PREDIO: " + orp.getTbPredio().getNumPredio().toString());
                    respuesta.setId(TO_Respuesta.EXITO);
                    respuesta.setData(orp.getTbPredio().getNumPredio().toString());
                } else {
                    respuesta.setMensaje("NO SE GUARD&Oacute; EL PREDIO");
                    respuesta.setId(TO_Respuesta.FRACASO);
                }
            } else {
                respuesta.setId(TO_Respuesta.FRACASO);
                respuesta.setMensaje("UN PREDIO CON ESTE MISMO C&Oacute;DIGO CATASTRAL,A SIDO REGISTRADO HACE POCOS INSTANTES, ACTUALICE LOS DATOS");

            }

        } catch (ExceptionAdministrarPredio ex) {
            respuesta.setId(TO_Respuesta.FRACASO);
            respuesta.setMensaje(ex.toString());
            verlog.warn("guardarPredioPorCatastro.htm", ex);
        } catch (RuntimeException ex) {
            respuesta.setId(TO_Respuesta.ERROR_EXCEPCION);
            respuesta.setMensaje(ex.toString());
            verlog.warn("guardarPredioPorCatastro.htm", ex);
        } finally {
            verlog.debug(JSONSerializer.toJSON(respuesta).toString());
            return JSONSerializer.toJSON(respuesta).toString();
        }
    }

    @RequestMapping(value = "obtenerZonasPorProvinciaDistrito.htm")
    public @ResponseBody
    String obtenerZonasPorProvinciaDistrito(HttpServletRequest request) {
        TO_Respuesta respuesta = new TO_Respuesta();
        try {
            int idProvincia = Integer.parseInt(request.getParameter("idProvincia"));
            int idDistrito = Integer.parseInt(request.getParameter("idDistrito"));
            List<TbZona> listaZona = servicioListas1.getListaZona();
            JSONArray array = new JSONArray();
            boolean todos = Util_Request.getBoolean(request, "todos");
            if (idProvincia != 0 && idDistrito != 0) {
                if (listaZona != null && !listaZona.isEmpty()) {
                    servicioFiltroListas.asignarAbreviaturaTipoZona(listaZona, servicioListas1.getListaTipoZonas());
                    array = JSONArray.fromObject(servicioFiltroListas.getZonas(listaZona, idProvincia, idDistrito));
                    if (todos) {
                        JSONObject object = new JSONObject();
                        object.put("id", "-1");
                        object.put("idTipo", "SIN ID TIPO");
                        object.put("tipo", "SIN TIPO");
                        object.put("descripcion", "TODAS LAS ZONAS");
                        array.add(0, object);
                    }
                    respuesta.setId(TO_Respuesta.EXITO);
                    respuesta.setMensaje("");
                    respuesta.setData(JSONSerializer.toJSON(array).toString());
                } else {
                    respuesta.setId(TO_Respuesta.FRACASO);
                    respuesta.setMensaje("ZONAS NO ENCONTRADAS");
                }
            } else if (todos) {
                JSONObject object = new JSONObject();
                object.put("id", "0");
                object.put("tipo", "SIN TIPO");
                object.put("descripcion", "TODAS LAS ZONAS");
                array.add(object);
                respuesta.setId(TO_Respuesta.EXITO);
                respuesta.setMensaje("");
                respuesta.setData(JSONSerializer.toJSON(array).toString());
            }
        } catch (Exception ex) {
            respuesta.setId(TO_Respuesta.ERROR_EXCEPCION);
            respuesta.setMensaje(ex.toString());
            verlog.warn("obtenerZonasPorProvinciaDistrito.htm", ex);
        } finally {
            return JSONSerializer.toJSON(respuesta).toString();
        }
    }

    @RequestMapping(value = "obtenerViasPorProvinciaDistrito.htm")
    public @ResponseBody
    String obtenerViasPorProvinciaDistrito(HttpServletRequest request) {
        TO_Respuesta respuesta = new TO_Respuesta();
        try {
            int idProvincia = Integer.parseInt(request.getParameter("idProvincia"));
            int idDistrito = Integer.parseInt(request.getParameter("idDistrito"));
            List<TbVia> listaVia = servicioListas1.getListaVia();
            JSONArray array = new JSONArray();
            boolean todos = Util_Request.getBoolean(request, "todos");
            if (idProvincia != 0 && idDistrito != 0) {
                if (listaVia != null && !listaVia.isEmpty()) {
                    servicioFiltroListas.asignarAbreviaturaTipoVia(listaVia, servicioListas1.getListaTipoVia());
                    array = JSONArray.fromObject(servicioFiltroListas.getVias(listaVia, idProvincia, idDistrito));
                    if (todos) {
                        JSONObject object = new JSONObject();
                        object.put("id", "0");
                        object.put("tipo", "SIN TIPO");
                        object.put("descripcion", "TODAS LAS V&Iacute;AS");
                        array.add(object);
                    }
                    respuesta.setId(TO_Respuesta.EXITO);
                    respuesta.setMensaje("");
                    respuesta.setData(JSONSerializer.toJSON(array).toString());
                } else {
                    respuesta.setId(TO_Respuesta.FRACASO);
                    respuesta.setMensaje("V&Iacute;AS NO ENCONTRADAS");
                }
            } else if (todos) {
                JSONObject object = new JSONObject();
                object.put("id", "0");
                object.put("tipo", "SIN TIPO");
                object.put("descripcion", "TODAS LAS V&Iacute;AS");
                array.add(object);
                respuesta.setId(TO_Respuesta.EXITO);
                respuesta.setMensaje("");
                respuesta.setData(JSONSerializer.toJSON(array).toString());
            }
        } catch (Exception ex) {
            respuesta.setId(TO_Respuesta.ERROR_EXCEPCION);
            respuesta.setMensaje(ex.toString());
            verlog.warn("obtenerViasPorProvinciaDistrito.htm", ex);
        } finally {
            return JSONSerializer.toJSON(respuesta).toString();
        }
    }

    @RequestMapping(value = "obtenerCIUU.htm")
    public @ResponseBody
    String obtenerCIUU(HttpServletRequest request) {
        TO_Respuesta respuesta = new TO_Respuesta();
        List<TbCiiu> listaTbCiiu = null;
        try {
            listaTbCiiu = delegateCatastro.listarTbCiius();
            if (listaTbCiiu == null || listaTbCiiu.isEmpty()) {
                respuesta.setId(TO_Respuesta.FRACASO);
                respuesta.setMensaje("CIUU NO ENCONTRADO");
            } else {
                String toString = JSONSerializer.toJSON(Utiles_Convert_Entidad_TO.convierteCiiuToObjetoTipoATO(listaTbCiiu)).toString();
                respuesta.setId(TO_Respuesta.EXITO);
                respuesta.setMensaje("");
                respuesta.setData(toString);
            }
        } catch (Exception ex) {
            respuesta.setId(TO_Respuesta.ERROR_EXCEPCION);
            respuesta.setMensaje(ex.toString());
            verlog.warn("obtenerCIUU.htm", ex);
        } finally {
            return JSONSerializer.toJSON(respuesta).toString();
        }
    }

    @RequestMapping(value = "obtenerCiclos.htm")
    public @ResponseBody
    String obtenerCiclos(HttpServletRequest request) {
        JSONArray jsona = new JSONArray();
        JSONObject jsono = new JSONObject();
        int idProvincia = Util_Request.getInt(request, "idProvincia");
        int idDistrito = Util_Request.getInt(request, "idDistrito");
        boolean todos = Util_Request.getBoolean(request, "todos");
        try {
            if (idProvincia != 0 && idDistrito != 0) {
                List<TbCiclo> tbds = delegateCatastro.listarCiclos(idProvincia, idDistrito);
                if (!tbds.isEmpty()) {
                    if (todos) {
                        jsono.put("id", "0");
                        jsono.put("descripcion", "TODOS LOS CICLOS");
                        jsona.add(0, jsono);
                    }
                    for (TbCiclo tbd : tbds) {
                        jsono.put("id", tbd.getTbCicloPK().getIdCiclo());
                        jsono.put("descripcion", tbd.getDescripcion());
                        jsona.add(jsono);
                    }
                }
            } else if (todos) {
                jsono.put("id", "0");
                jsono.put("descripcion", "TODOS LOS CICLOS");
                jsona.add(0, jsono);
            }
        } catch (Exception ex) {
            verlog.warn(ex.toString());
        }
        return JSONSerializer.toJSON(jsona).toString();
    }

    @RequestMapping(value = "obtenerCiclosOpc.htm")
    public @ResponseBody
    String obtenerCiclosOpc(HttpServletRequest request) {
        JSONArray jsona = new JSONArray();
        JSONObject jsono = new JSONObject();
        int idProvincia = Util_Request.getInt(request, "idProvincia");
        int idDistrito = Util_Request.getInt(request, "idDistrito");
        boolean todos = Util_Request.getBoolean(request, "todos");
        try {
            if (idProvincia != 0 && idDistrito != 0) {
                //List<TbCiclo> tbds = delegateCatastro.listarCiclos(idProvincia, idDistrito);
                List<TO_Ciclos> tbds = delegateCatastro.getCiclos(idProvincia, idDistrito);
                if (!tbds.isEmpty()) {
                    /*if (todos) {
                     jsono.put("id", "0");
                     jsono.put("descripcion", "TODOS LOS CICLOS");
                     jsona.add(0, jsono);
                     }*/
                    for (TO_Ciclos tbd : tbds) {
                        jsono.put("id", tbd.getP_id_ciclo());
                        jsono.put("descripcion", tbd.getP_Descripcion());
                        jsona.add(jsono);
                    }
                }
            } else if (todos) {
                jsona.add(0, jsono);
            }
        } catch (Exception ex) {
            verlog.warn(ex.toString());
        }
        return JSONSerializer.toJSON(jsona).toString();
    }

    @RequestMapping(value = "obtenerSectoresOperacionales.htm")
    public @ResponseBody
    String obtenerSectoresOperacionales(
            @RequestParam(value = "idProvincia", defaultValue = "") int idProvincia,
            @RequestParam(value = "idDistrito", defaultValue = "") int idDistrito,
            @RequestParam(value = "todos", defaultValue = "") boolean todos
    ) throws Exception {
        JSONArray jsona = new JSONArray();
        JSONObject jsono = new JSONObject();
        if (idProvincia != 0 && idDistrito != 0) {
            List<TbSectorOperacional> tbds = delegateCatastro.buscaSectoresOperacionales(idProvincia, idDistrito);
            if (!tbds.isEmpty()) {
                if (todos) {
                    jsono.put("id", "0");
                    jsono.put("descripcion", "TODOS SECTORES OPERACIONALES");
                    jsona.add(0, jsono);
                }
                for (TbSectorOperacional tbd : tbds) {
                    JSONObject jsono2 = new JSONObject();
                    jsono2.put("id", tbd.getTbSectorOperacionalPK().getIdCorrSectorOperacional());
                    jsono2.put("descripcion", tbd.getDescripcion());
                    jsona.add(jsono2);
                }
            }
        } else if (todos) {
            jsono.put("id", "0");
            jsono.put("descripcion", "TODOS SECTORES OPERACIONALES");
            jsona.add(0, jsono);
        }
        return JSONSerializer.toJSON(jsona).toString();
    }

    @RequestMapping(value = "obtenerSectores.htm")
    public @ResponseBody
    String obtenerSectores(ModelMap modelo, HttpServletRequest request) throws Exception {
        int idProvincia = Util_Request.getInt(request, "idProvincia");
        int idDistrito = Util_Request.getInt(request, "idDistrito");
        boolean todos = Util_Request.getBoolean(request, "todos");
        JSONArray jsona = new JSONArray();
        JSONObject jsono = new JSONObject();
        if (idProvincia != 0 && idDistrito != 0) {
            List<TbSectorComercial> tbds = delegateCatastro.buscaSectoresComerciales(idProvincia, idDistrito);
            if (!tbds.isEmpty()) {
                if (todos) {
                    jsono.put("id", "-1");
                    jsono.put("descripcion", "TODOS LOS SECTORES");
                    jsona.add(0, jsono);
                }
                for (TbSectorComercial tbd : tbds) {
                    JSONObject jsono2 = new JSONObject();
                    jsono2.put("id", tbd.getTbSectorComercialPK().getIdSectorComercial());
                    jsono2.put("descripcion", tbd.getDescripcionSector());
                    jsona.add(jsono2);
                }
            }
        } else if (todos) {
            jsono.put("id", "0");
            jsono.put("descripcion", "TODOS LOS SECTORES");
            jsona.add(0, jsono);
        }
        return JSONSerializer.toJSON(jsona).toString();
    }

    @RequestMapping(value = "buscarUnidadUso_AUU.htm")
    public @ResponseBody
    String buscarUnidadUso_AUU(ModelMap modelo, HttpServletRequest request) {
        TO_Respuesta rpta = new TO_Respuesta();
        try {
            Long numUnidad = Util_Request.getLong(request, "numUnidad");
            if (numUnidad == null) {
                rpta.setId(TO_Respuesta.FRACASO);
                rpta.setMensaje("INGRESE EL Nro DE UNIDAD USO");
            } else {
                TbUnidadUso unidadUso = delegateCatastro.buscarUnidadUso(numUnidad);

                if (unidadUso != null) {
                    JSONObject obj = new JSONObject();
                    obj.put("numHabitantes", unidadUso.getNumHabitantes());
                    obj.put("ciiu", unidadUso.getIdCiiuT() == null ? "" : unidadUso.getIdCiiuT());
                    obj.put("id_tipo_consumo", unidadUso.getIdTipoConsumoT());
                    obj.put("prorrateo", unidadUso.getProrrateo());
                    obj.put("id_categoria", unidadUso.getTbCategoria().getIdCorrCategoria());
                    obj.put("vigente", unidadUso.getVigente());

                    TbCliente cliente = delegateCatastro.buscarCliente_UnidadUso(unidadUso.getNumUnidadUso());
                    if (cliente != null) {
                        obj.put("nombre", cliente.getNombreCompleto());
                        obj.put("id_cliente", cliente.getTbClientePK().getIdCliente());
                        obj.put("id_tipo_doc", cliente.getTbClientePK().getIdTipoDocumentoT());
                        rpta.setMensaje("UNIDAD DE USO ENCONTRADA");

                    } else {
                        rpta.setMensaje("NO ESTA ASIGNADO A UN CLIENTE");
                    }
                    rpta.setData(JSONSerializer.toJSON(obj).toString());
                    rpta.setId(TO_Respuesta.EXITO);

                } else {
                    rpta.setId(TO_Respuesta.FRACASO);
                    rpta.setMensaje("NO SE ENCONTR&Oacute; UNIDAD DE USO");
                }
            }
        } catch (ExceptionAdministrarSuministro ex) {
            rpta.setId(TO_Respuesta.FRACASO);
            rpta.setMensaje(ex.toString());

        } catch (Exception ex) {
            rpta.setId(TO_Respuesta.ERROR_EXCEPCION);
            rpta.setMensaje("EXCEPTION: " + ex.toString());

        }
        return JSONSerializer.toJSON(rpta).toString();
    }

    @RequestMapping(value = "obtenerUnidadProrrateo.htm")
    public @ResponseBody
    String obtenerUnidadProrrateo(ModelMap modelo, HttpServletRequest request) {
        TO_Respuesta rpta = new TO_Respuesta();
        try {
            Long numInscripcion = Util_Request.getLong(request, "numInscripcion");
            List<TbUnidadUso> lista = delegateCatastro.buscarUnidadUsobyNumInscri(numInscripcion);
            JSONObject obj = new JSONObject();
            JSONArray array = new JSONArray();
            for (TbUnidadUso tbUnidadUso : lista) {
                if (tbUnidadUso.getVigente()) {

                    if (delegateCatastro.isAsignadoCliente_UnidadUso(tbUnidadUso.getNumUnidadUso())) {
                        obj.put("num_unidad", tbUnidadUso.getNumUnidadUso());
                        obj.put("categoria", tbUnidadUso.getTbCategoria().getDescripcionCategoria());
                        obj.put("prorrateo", tbUnidadUso.getProrrateo());
                        array.add(obj);
                    }
                }
            }
            rpta.setId(TO_Respuesta.EXITO);
            rpta.setMensaje("LA SUMA DE PRORRATEOS DEBE SER 100");
            rpta.setData(JSONSerializer.toJSON(array).toString());
        } catch (Exception e) {
            rpta.setId(TO_Respuesta.ERROR_EXCEPCION);
            rpta.setMensaje("EXCEPCI&Oacute;N:" + e.toString());
        }
        return JSONSerializer.toJSON(rpta).toString();
    }

    @RequestMapping(value = "registrarUnidadUso.htm")
    public @ResponseBody
    String registrarUnidadUso(ModelMap modelo, HttpServletRequest request) {
        TO_Respuesta respuesta = new TO_Respuesta();
        try {

            int numHabitantes = Util_Request.getInt(request, "numHabitantes");
            int idConsumo = Util_Request.getInt(request, "idConsumo");
            Double prorrateo = Util_Request.getDouble(request, "prorrateo");
            long idCategoria = Util_Request.getLong(request, "idCategoria");
            Long numInscripcion = Util_Request.getLong(request, "numInscripcion");
            String idCiiu = Util_Request.getString(request, "idciiu");
            boolean flagTemporal = Util_Request.getBoolean(request, "flagTemporal");
            int duracion = Util_Request.getInt(request, "duracion");

            String idTipoDocumento = Util_Request.getString(request, "idTipoDocumento");
            String idCliente = Util_Request.getString(request, "idCliente");
            JSONArray arrayUnid_Prorra = JSONArray.fromObject(request.getParameter("unidades"));

            TbUnidadUsoNombreComercial tbUnidadUsoNombreComercial = null;
            if (Parametro.IdCategoria_DOMESTICA_I.getLong() != idCategoria && Parametro.IdCategoria_DOMESTICA_II.getLong() != idCategoria) {
                String idTipoNegocio = Util_Request.getString(request, "idTipoNegocio");
                String rucNegocio = Util_Request.getString(request, "rucNegocio");
                String nombreComercial = Util_Request.getString(request, "nombreComercial").toUpperCase();
                tbUnidadUsoNombreComercial = new TbUnidadUsoNombreComercial(rucNegocio, nombreComercial, idTipoNegocio);
            }

            TbUnidadUso tbUnidadUso = new TbUnidadUso(null);
            tbUnidadUso.setNumHabitantes(numHabitantes);
            tbUnidadUso.setIdCiiuT(idCiiu);
            tbUnidadUso.setIdTipoConsumoT("" + idConsumo);
            tbUnidadUso.setProrrateo(prorrateo);
            tbUnidadUso.setTbCategoria(new TbCategoria(idCategoria));
            tbUnidadUso.setVigente(true);
            tbUnidadUso.setFlagTemporal(flagTemporal);
            tbUnidadUso.setDuracion(duracion);

            TbClientePK cliente = new TbClientePK(idTipoDocumento, idCliente);

            List<TbUnidadUso> listaUnidProrr = new ArrayList<TbUnidadUso>();
            for (int i = 1; i < arrayUnid_Prorra.size(); i++) {
                JSONObject objUU = arrayUnid_Prorra.getJSONObject(i);
                TbUnidadUso unidadUso1 = new TbUnidadUso(Long.parseLong(objUU.getString("numUnidadUso")));
                unidadUso1.setProrrateo(Double.parseDouble(objUU.getString("prorrateo")));
                listaUnidProrr.add(unidadUso1);
            }
            delegateCatastro.registrarUnidadUso(tbUnidadUso, numInscripcion, cliente, listaUnidProrr, tbUnidadUsoNombreComercial);

            respuesta.setId(TO_Respuesta.EXITO);
            respuesta.setMensaje("LA UNIDAD DE USO SE GUARD&Oacute; CON &Eacute;XITO. Nro UNIDAD: " + tbUnidadUso.getNumUnidadUso());
        } catch (ExceptionComercial ec) {
            respuesta.setId(TO_Respuesta.FRACASO);
            respuesta.setMensaje(ec.toString());
            verlog.warn("registrarUnidadUso.htm --------- " + ec.getMessage(), ec);
        } catch (Exception e) {
            respuesta.setId(TO_Respuesta.ERROR_EXCEPCION);
            respuesta.setMensaje(e.toString());
            verlog.warn(e.toString(), e);
        } finally {
            return JSONSerializer.toJSON(respuesta).toString();
        }
    }

    @RequestMapping(value = "actualizarUnidadUso.htm")
    public @ResponseBody
    String actualizarUnidadUso(ModelMap modelo, HttpServletRequest request) {
        TO_Respuesta respuesta = new TO_Respuesta();
        try {
            int numHabitantes = Util_Request.getInt(request, "numHabitantes");
            int idConsumo = Util_Request.getInt(request, "idConsumo");
            Double prorrateo = Util_Request.getDouble(request, "prorrateo");
            long idCategoria = Util_Request.getLong(request, "idCategoria");
            String idCiiu = Util_Request.getString(request, "idciiu");
            Long numUnidadUso = Util_Request.getLong(request, "numUnidadUso");
            String idTipoDocumento = Util_Request.getString(request, "idTipoDocumento");
            String idCliente = Util_Request.getString(request, "idCliente");
            boolean flagTemporal = Util_Request.getBoolean(request, "flagTemporal");
            int duracion = Util_Request.getInt(request, "duracion");
            JSONArray arrayUnid_Prorra = JSONArray.fromObject(request.getParameter("unidades"));

            TbUnidadUsoNombreComercial tbUnidadUsoNombreComercial = null;
            if (Parametro.IdCategoria_DOMESTICA_I.getLong() != idCategoria && Parametro.IdCategoria_DOMESTICA_II.getLong() != idCategoria) {
                String idTipoNegocio = Util_Request.getString(request, "idTipoNegocio");
                String rucNegocio = Util_Request.getString(request, "rucNegocio");
                String nombreComercial = Util_Request.getString(request, "nombreComercial").toUpperCase();
                tbUnidadUsoNombreComercial = new TbUnidadUsoNombreComercial(rucNegocio, nombreComercial, idTipoNegocio);
            }

            TbUnidadUso tbUnidadUso = new TbUnidadUso(numUnidadUso);
            tbUnidadUso.setNumHabitantes(numHabitantes);
            tbUnidadUso.setIdCiiuT(idCiiu);
            tbUnidadUso.setIdTipoConsumoT("" + idConsumo);
            tbUnidadUso.setProrrateo(prorrateo);
            tbUnidadUso.setTbCategoria(new TbCategoria(idCategoria));
            tbUnidadUso.setVigente(true);
            tbUnidadUso.setFlagTemporal(flagTemporal);
            tbUnidadUso.setDuracion(duracion);

            TbClientePK cliente = new TbClientePK(idTipoDocumento, idCliente);

            List<TbUnidadUso> listaUnidProrr = new ArrayList<TbUnidadUso>();
            for (int i = 0; i < arrayUnid_Prorra.size(); i++) {
                JSONObject objUU = arrayUnid_Prorra.getJSONObject(i);
                TbUnidadUso unidadUso1 = new TbUnidadUso(Long.parseLong(objUU.getString("numUnidadUso")));
                unidadUso1.setProrrateo(Double.parseDouble(objUU.getString("prorrateo")));
                unidadUso1.setIdTipoConsumoT("" + idConsumo);

                listaUnidProrr.add(unidadUso1);
            }
            delegateCatastro.actualizarUnidadUso(tbUnidadUso, cliente, listaUnidProrr, tbUnidadUsoNombreComercial);

            respuesta.setId(TO_Respuesta.EXITO);
            respuesta.setMensaje("LA UNIDAD DE USO SE GUARD&Oacute; CON &Eacute;XITO. Nro UNIDAD: " + tbUnidadUso.getNumUnidadUso());
        } catch (ExceptionComercial ec) {
            respuesta.setId(TO_Respuesta.FRACASO);
            respuesta.setMensaje(ec.toString());
            verlog.warn("actualizarUnidadUso.htm --------- " + ec.getMessage(), ec);
        } catch (Exception e) {
            respuesta.setId(TO_Respuesta.ERROR_EXCEPCION);
            respuesta.setMensaje(e.toString());
            verlog.warn(e.toString(), e);
        } finally {
            return JSONSerializer.toJSON(respuesta).toString();
        }
    }

    @RequestMapping(value = "darBajaUnidadUso.htm")
    public @ResponseBody
    String darBajaUNidadUso_AUUD(HttpServletRequest request) throws Exception {
        TO_Respuesta rpta = new TO_Respuesta();
        try {
            Long numUnidadUso = Util_Request.getLong(request, "numUnidadUso");
            JSONArray jsonUU = JSONArray.fromObject(request.getParameter("unidades"));
            List<TbUnidadUso> tbUnidadUsos = new ArrayList<TbUnidadUso>();
            for (int i = 0; i < jsonUU.size(); i++) {
                JSONObject objUU = jsonUU.getJSONObject(i);
                TbUnidadUso unidadUso1 = new TbUnidadUso(Long.parseLong(objUU.getString("numUnidadUso")));
                unidadUso1.setProrrateo(Double.parseDouble(objUU.getString("prorrateo")));
                tbUnidadUsos.add(unidadUso1);
            }
            delegateCatastro.darBajaUnidadUso(numUnidadUso, tbUnidadUsos);
            rpta.setId(TO_Respuesta.EXITO);
            rpta.setMensaje("SE DIO DE BAJA A LA UNIDAD DE USO");

        } catch (Exception ex) {
            rpta.setId(TO_Respuesta.ERROR_EXCEPCION);
            rpta.setMensaje("EXCEPTION: " + ex.toString());
            verlog.warn("darBajaUNidadUso_AUUD.htm --------", ex);
        } finally {
            return JSONSerializer.toJSON(rpta).toString();
        }
    }

    @RequestMapping(value = "buscarClientePK.htm")
    public @ResponseBody
    String buscarClientePK(HttpServletRequest request) throws Exception {
        TO_Respuesta tO_Respuesta = new TO_Respuesta();
        String idCliente = request.getParameter("idCliente").trim();
        String idTipoDocumentoT = request.getParameter("tipoDocumento").trim();
        Boolean informadoInfocorp = false;
        try {
            TbClientePK tbClientePK = new TbClientePK(idTipoDocumentoT, idCliente);
            informadoInfocorp = delegateMAC.buscarClienteReportadoInfocorp(idTipoDocumentoT, idCliente);
            TableBeanBinding_Cliente tbbCliente = delegateCatastro.getTableBeanBinding_Cliente(tbClientePK);
            if (tbbCliente != null) {
                TableBeanBinding_ClienteDireccion tbbcd = delegateCatastro.getTableBeanBinding_ClienteDireccion(tbbCliente.getIdDireccionCliente());
                TO_Cliente tO_Cliente = new TO_Cliente(tbbCliente);
                tO_Cliente.setInformadoInfocorp(informadoInfocorp);
                TO_Direccion to_ClienteDireccion = new TO_Direccion(tbbcd);
                tO_Cliente.setTo_ClienteDireccion(to_ClienteDireccion);
                tO_Respuesta.setId(TO_Respuesta.EXITO);
                JsonConfig x = new JsonConfig();
                JSON_Util.registrarValorPorDefecto(x, Integer.class, "");

                tO_Respuesta.setData(JSONSerializer.toJSON(tO_Cliente, x).toString());
                tO_Respuesta.setMensaje("CLIENTE ENCONTRADO");
            } else {
                tO_Respuesta.setId(TO_Respuesta.FRACASO);
                tO_Respuesta.setMensaje("CLIENTE NO ENCONTRADO" + ((informadoInfocorp == true) ? ", PERO HA SIDO REPORTADO A INFOCORP" : ""));
            }
        } catch (Exception e) {
            tO_Respuesta.setId(TO_Respuesta.ERROR_EXCEPCION);
            tO_Respuesta.setMensaje(e.toString() + ((informadoInfocorp == true) ? ", PERO HA SIDO REPORTADO A INFOCORP" : ""));
        } finally {
            return JSONSerializer.toJSON(tO_Respuesta).toString();
        }
    }
    //Para cabeceras de busquedas. 

    @RequestMapping(value = "buscarSuministroCabecera.htm")
    public @ResponseBody
    String buscarSuministroCabecera(ModelMap modelo, HttpServletRequest request) throws Exception {

        Long num_inscricpion = Util_Request.getLong(request, "numInscripcion");
        TbSuministro tbSuministro;
        TO_Respuesta rpta = new TO_Respuesta();
        try {
            boolean permitirAnulados = false;
            tbSuministro = delegateCatastro.buscarSuministro(num_inscricpion, permitirAnulados);
            if (tbSuministro != null) {

                if (tbSuministro.getHabilitado()) {
                    JSONObject obj = new JSONObject();
                    obj.put("num_inscripcion", tbSuministro.getNumInscripcion());
                    obj.put("tipo", tbSuministro.getIdTipoSuministroT());
                    obj.put("nombre", tbSuministro.getNombreTitularSuministro());
                    obj.put("direccion", tbSuministro.getDireccionPredio());
                    obj.put("cod_catastral", tbSuministro.getIdProvincia() + "." + tbSuministro.getIdDistrito() + "." + tbSuministro.getIdSector() + "." + tbSuministro.getIdManzana() + "." + tbSuministro.getLote() + "." + tbSuministro.getSublote());
                    obj.put("tipoServicio", tbSuministro.getIdTipoServicioT());
                    obj.put("provincia", tbSuministro.getIdProvincia());
                    obj.put("distrito", tbSuministro.getIdDistrito());
                    rpta.setId(TO_Respuesta.EXITO);
                    rpta.setMensaje("SE ENCONTR&Oacute; UNIDADES DE USO PARA EL SUMINISTRO");
                    rpta.setData(JSONSerializer.toJSON(obj).toString());
                } else {
                    rpta.setId(TO_Respuesta.FRACASO);
                    rpta.setMensaje("EL SUMINISTRO SE ENCUENTRA ANULADO");
                }

            } else {
                rpta.setId(TO_Respuesta.FRACASO);
                rpta.setMensaje("EL SUMINISTRO NO EXISTE");
            }
        } catch (NoResultException e) {
            rpta.setId(TO_Respuesta.ERROR_EXCEPCION);
            rpta.setMensaje("EXCEPTION: " + e.toString());

        } catch (Exception ex) {

            rpta.setId(TO_Respuesta.ERROR_EXCEPCION);
            rpta.setMensaje("EXCEPTION: " + ex.toString());
        }

        return JSONSerializer.toJSON(rpta).toString();
    }

    @RequestMapping(value = "buscarSuministroSecuenciarReparto.htm")
    public @ResponseBody
    String buscarSuministroSecuenciarReparto(ModelMap modelo, HttpServletRequest request) throws Exception {
        Long numInscripcion = Util_Request.getLong(request, "numInscripcion");
        SuministroSecuenciaRutasLecturas secuenciaRutasLecturas;
        TO_Respuesta respuesta = new TO_Respuesta();
        try {
            secuenciaRutasLecturas = delegateCatastro.buscarSuministroSecuenciaReparto(numInscripcion);
            respuesta.setId(TO_Respuesta.EXITO);
            respuesta.setMensaje("SUMINISTRO ENCONTRADO");
            respuesta.setData(JSONSerializer.toJSON(secuenciaRutasLecturas).toString());
        } catch (ExceptionComercial ec) {
            respuesta.setId(TO_Respuesta.FRACASO);
            respuesta.setMensaje(ec.toString());
            verlog.warn("buscarSuministroSecuenciarReparto.htm --------- " + ec.getMessage(), ec);
        } catch (Exception ex) {
            respuesta.setId(TO_Respuesta.ERROR_EXCEPCION);
            respuesta.setMensaje("EXCEPTION: " + ex.toString());
        } finally {
            return JSONSerializer.toJSON(respuesta).toString();
        }
    }

    @RequestMapping(value = "buscarSuministroConexiones.htm")
    public @ResponseBody
    String buscarSuministroConexiones(ModelMap modelo, HttpServletRequest request) throws Exception {
        Long num_inscricpion = Util_Request.getLong(request, "numInscripcion");
        SuministroConexiones obtenerSuministroConexiones = null;
        TO_Respuesta respuesta = new TO_Respuesta();
        try {
            obtenerSuministroConexiones = delegateCatastro.buscarSuministroConexiones(num_inscricpion);
            respuesta.setId(TO_Respuesta.EXITO);
            respuesta.setData(JSONSerializer.toJSON(obtenerSuministroConexiones).toString());
            respuesta.setMensaje("SUMINISTRO ENCONTRADO");
        } catch (ExceptionComercial ec) {
            respuesta.setId(TO_Respuesta.FRACASO);
            respuesta.setMensaje(ec.toString());
            verlog.warn("buscarSuministroConexiones.htm --------- " + ec.getMessage(), ec);
        } catch (RuntimeException e) {
            respuesta.setId(TO_Respuesta.ERROR_EXCEPCION);
            respuesta.setMensaje("EXCEPTION: " + e.toString());
            verlog.warn(e.toString(), e);
        } catch (Exception ex) {
            respuesta.setId(TO_Respuesta.ERROR_EXCEPCION);
            respuesta.setMensaje("EXCEPTION: " + ex.toString());
            verlog.warn(ex.toString(), ex);
        } finally {

            return JSONSerializer.toJSON(respuesta).toString();
        }
    }

    @RequestMapping(value = "actualizarConexAgua.htm")
    public @ResponseBody
    String actualizarConexAgua(ModelMap modelo, HttpServletRequest request) throws Exception {

        Long numInscripcion = Util_Request.getLong(request, "numInscripcion");
        int numSector = Util_Request.getInt(request, "numSector");
        String idSituacion = Util_Request.getString(request, "idSituacion");
        String idCaracteristica = Util_Request.getString(request, "idCaracteristica");
        String idMaterial = Util_Request.getString(request, "idMaterial");
        String idDiametroRed = Util_Request.getString(request, "idDiametroRed");
        String idLongitud = Util_Request.getString(request, "idLongitud");
        String idMaterialCaja = Util_Request.getString(request, "idMaterialCaja");
        String idUbicacionCaja = Util_Request.getString(request, "idUbicacionCaja");
        String idDiametro = Util_Request.getString(request, "idDiametro");
        String idTipoAbas = Util_Request.getString(request, "idTipoAbas");
        String idEntidad = Util_Request.getString(request, "idEntidad");
        String idMarcoTapa = Util_Request.getString(request, "idMarcoTapa");
        String idOrigenConexion = Util_Request.getString(request, "idOrigenConexionFisica");
        String idSituacionCajaAgua = Util_Request.getString(request, "idSituacionCajaAgua");
        String numPapeletaInscripcion=Util_Request.getString(request, "numPapeletaInscripcion");        
        BigDecimal distanciaCajaAguaIzquierdaDerecha = Util_Request.getBigDecimal(request, "distanciaCajaAguaIzquierdaDerecha");
        BigDecimal distanciaCajaAguaDentroFuera = Util_Request.getBigDecimal(request, "distanciaCajaAguaDentroFuera");
        BigDecimal distanciaCajaAguaAlPredio = Util_Request.getBigDecimal(request, "distanciaCajaAguaAlPredio");
        TbConexionAgua tbConexionAgua;
        TO_Respuesta rpta = new TO_Respuesta();
        boolean resultado = true;
        try {
            TbSuministro tbSuministro = delegateCatastro.buscarSuministro_E(numInscripcion);
            tbConexionAgua = delegateCatastro.buscarConexionAgua(numInscripcion);
            TbSectorAgua tbsectorA = new TbSectorAgua(numSector, tbSuministro.getIdProvincia(), tbSuministro.getIdDistrito());
            tbConexionAgua.setTbSectorAgua(tbsectorA);
            tbConexionAgua.setIdSituacionConaguaT(idSituacion);
            tbConexionAgua.setIdCaracteristicaAguaT(idCaracteristica);
            tbConexionAgua.setIdMaterialConaguaT(idMaterial);
            tbConexionAgua.setIdDiametroRedAguaT(idDiametroRed);
            tbConexionAgua.setLongitudConagua(idLongitud);
            tbConexionAgua.setIdMaterialCajaAguaT(idMaterialCaja);
            tbConexionAgua.setIdUbicacionCajaAguaT(idUbicacionCaja);
            tbConexionAgua.setIdDiametroConaguaT(idDiametro);
            tbConexionAgua.setIdTipoAbastecimientoAguaT(idTipoAbas);
            tbConexionAgua.setIdEntidadEjecutoraT(idEntidad);
            tbConexionAgua.setIdMarcoTapaT(idMarcoTapa);
            tbConexionAgua.setIdOrigenConexionFisicaT(idOrigenConexion);
            tbConexionAgua.setDistanciaCajaIzquierdaDerecha(distanciaCajaAguaIzquierdaDerecha);
            tbConexionAgua.setDistanciaCajaDentroFuera(distanciaCajaAguaDentroFuera);
            tbConexionAgua.setDistanciaCajaAlPredio(distanciaCajaAguaAlPredio);
            tbConexionAgua.setNumPapeletaInscripcion(numPapeletaInscripcion);
            tbConexionAgua.setIdSituacionCajaAguaT(idSituacionCajaAgua);
            resultado = delegateCatastro.actualizarConexionAgua(tbConexionAgua);
            if (resultado) {
                rpta.setId(TO_Respuesta.EXITO);
                rpta.setMensaje("CONEXI&Oacute;N ACTUALIZADA SATIFACTORIAMENTE");

            } else {
                rpta.setId(TO_Respuesta.FRACASO);
                rpta.setMensaje("NO SE ACTUALIZ&Oacute; LA CONEXI&Oacute;N");
            }
        } catch (NoResultException e) {
            rpta.setId(TO_Respuesta.ERROR_EXCEPCION);
            rpta.setMensaje("EXCEPTION: " + e.toString());

        } catch (Exception ex) {

            rpta.setId(TO_Respuesta.ERROR_EXCEPCION);
            rpta.setMensaje("EXCEPTION: " + ex.toString());
        }

        return JSONSerializer.toJSON(rpta).toString();
    }

    @RequestMapping(value = "actualizarConexDesague.htm")
    public @ResponseBody
    String actualizarConexDesague(ModelMap modelo, HttpServletRequest request) throws Exception {

        Long numInscripcion = Util_Request.getLong(request, "numInscripcion");
        int numSector = Util_Request.getInt(request, "numSector");
        String idSituacion = Util_Request.getString(request, "idSituacion");
        String idCaracteristica = Util_Request.getString(request, "idCaracteristica");
        String idMaterial = Util_Request.getString(request, "idMaterial");
        String idDiametroRed = Util_Request.getString(request, "idDiametroRed");
        String idLongitud = Util_Request.getString(request, "idLongitud");
        String idMaterialCaja = Util_Request.getString(request, "idMaterialCaja");
        String idUbicacionCaja = Util_Request.getString(request, "idUbicacionCaja");
        String idDiametro = Util_Request.getString(request, "idDiametro");
        String idTipoDesague = Util_Request.getString(request, "idTipoDesague");
        String idTipoDesecho = Util_Request.getString(request, "idTipoDesecho");
        String idEntidad = Util_Request.getString(request, "idEntidad");
        String idOrigenConexion = Util_Request.getString(request, "idOrigenConexionFisica");
        String idMarcoTapaT = Util_Request.getString(request, "idMarcoTapaT");
        String idEstadoCajaDesagueT = Util_Request.getString(request, "idEstadoCajaDesagueT");
        String idTipoCajaDesagueT = Util_Request.getString(request, "idTipoCajaDesagueT");
        String numPapeletaInscripcionDes=Util_Request.getString(request, "numPapeletaInscripcionDes");
        BigDecimal distanciaCajaDesagueIzquierdaDerecha = Util_Request.getBigDecimal(request, "distanciaCajaDesagueIzquierdaDerecha");
        BigDecimal distanciaCajaDesagueDentroFuera = Util_Request.getBigDecimal(request, "distanciaCajaDesagueDentroFuera");
        BigDecimal distanciaCajaDesagueAlPredio = Util_Request.getBigDecimal(request, "distanciaCajaDesagueAlPredio");
        TbConexionDesague tbConexionDesague;
        TO_Respuesta rpta = new TO_Respuesta();
        boolean resultado = true;
        boolean permitirAnulados = false;
        try {
            TbSuministro tbSuministro = delegateCatastro.buscarSuministro(numInscripcion, permitirAnulados);
            tbConexionDesague = delegateCatastro.buscarConexionDesague(numInscripcion);
            TbSectorDesague tbSectorD = new TbSectorDesague(numSector, tbSuministro.getIdProvincia(), tbSuministro.getIdDistrito());
            tbConexionDesague.setTbSectorDesague(tbSectorD);
            tbConexionDesague.setIdSituacionCodesaT(idSituacion);
            tbConexionDesague.setIdCaracteristicaDesagueT(idCaracteristica);
            tbConexionDesague.setIdMaterialDesagueT(idMaterial);
            tbConexionDesague.setIdDiametroRedColectoraT(idDiametroRed);
            tbConexionDesague.setLongitudCodesa(idLongitud);
            tbConexionDesague.setIdMaterialCajaDesagueT(idMaterialCaja);
            tbConexionDesague.setIdUbicacionCajaDesagueT(idUbicacionCaja);
            tbConexionDesague.setIdDiametroCodesaT(idDiametro);
            tbConexionDesague.setIdTipoDesagueT(idTipoDesague);// obj tipo 3023: id_tipo_abastecimiento_desague_t
            tbConexionDesague.setIdTipoDesechoT(idTipoDesecho);
            tbConexionDesague.setIdEntidadEjecutoraT(idEntidad);
            tbConexionDesague.setIdOrigenConexionFisicaT(idOrigenConexion);
            tbConexionDesague.setIdMarcoTapaT(idMarcoTapaT);
            tbConexionDesague.setIdEstadoCajaDesagueT(idEstadoCajaDesagueT);
            tbConexionDesague.setIdTipoCajaDesagueT(idTipoCajaDesagueT);
            tbConexionDesague.setDistanciaCajaIzquierdaDerecha(distanciaCajaDesagueIzquierdaDerecha);
            tbConexionDesague.setDistanciaCajaDentroFuera(distanciaCajaDesagueDentroFuera);
            tbConexionDesague.setDistanciaCajaAlPredio(distanciaCajaDesagueAlPredio);
            tbConexionDesague.setNumPapeletaInscripcionDes(numPapeletaInscripcionDes);
            resultado = delegateCatastro.actualizarConexionDesague(tbConexionDesague);
            if (resultado) {
                rpta.setId(TO_Respuesta.EXITO);
                rpta.setMensaje("CONEXI&Oacute;N ACTUALIZADA SATIFACTORIAMENTE");

            } else {
                rpta.setId(TO_Respuesta.FRACASO);
                rpta.setMensaje("NO SE ACTUALIZ&Oacute; LA CONEXI&Oacute;N");
            }
        } catch (NoResultException e) {
            rpta.setId(TO_Respuesta.ERROR_EXCEPCION);
            rpta.setMensaje("EXCEPTION: " + e.toString());

        } catch (Exception ex) {

            rpta.setId(TO_Respuesta.ERROR_EXCEPCION);
            rpta.setMensaje("EXCEPTION: " + ex.toString());
        }

        return JSONSerializer.toJSON(rpta).toString();
    }

    @RequestMapping(value = "guardarPredioDesdeSuministroPadre.htm")
    public @ResponseBody
    String guardarPredioDesdeSuministroPadre(HttpServletRequest request) {
        TO_Respuesta respuesta = new TO_Respuesta();
        try {
            //PREDIO              
            Long numInscripcionPadre = Util_Request.getLong(request, "numInscripcionPadre");
            Long numeroPredio = Util_Request.getLong(request, "numPredio");
            String estadoPredio = request.getParameter("estPredio").trim();
            int sublotePredio = Integer.parseInt(request.getParameter("sublote").trim());
            String tipoConstruccion = request.getParameter("tConst").trim();
            String direccionPredio = request.getParameter("dir").trim().toUpperCase();
            int num_contrato = Util_Request.getInt(request, "numContrato");
            //DIRECCION DEL PREDIO
            String departamento = request.getParameter("nDep").trim().length() != 0 ? request.getParameter("nDep").trim().toUpperCase() : null;
            Integer piso = request.getParameter("piso").trim().length() != 0 ? new Integer(request.getParameter("piso").trim()) : null;
            String referencia = request.getParameter("ref").trim().length() != 0 ? request.getParameter("ref").trim().toUpperCase() : null;

            String tipoDoc = request.getParameter("tDoc").trim();
            String numDoc = request.getParameter("nDoc").trim();
            String nombres = request.getParameter("nombres").trim().length() != 0 ? request.getParameter("nombres").trim().toUpperCase() : request.getParameter("rSocial").trim().toUpperCase();
            String apePat = request.getParameter("apePat").trim().length() != 0 ? request.getParameter("apePat").trim().toUpperCase() : null;
            String apeMat = request.getParameter("apeMat").trim().length() != 0 ? request.getParameter("apeMat").trim().toUpperCase() : null;

            TbPredio tbPredio = null;
            TbPredioDireccion tbPredioDireccion = null;
            TbPredioTitular tbPredioTitular = null;
            if (numeroPredio == -1) {
                tbPredio = new TbPredio();
                tbPredio.setIdUsuarioRegistro(servicioUsuario.getUsuario().getIdUsuario());
                tbPredio.setNombreUsuarioRegistro(servicioUsuario.getUsuario().getNombreCalculado());
                tbPredioDireccion = new TbPredioDireccion();
                tbPredioTitular = new TbPredioTitular();
            } else {
                tbPredio = delegateCatastro.buscarPredio(numeroPredio);
                tbPredioDireccion = delegateCatastro.buscarDireccion(numeroPredio.intValue());
                tbPredioTitular = delegateCatastro.buscarPredioTitular(numeroPredio);
            }

            tbPredio.setDireccionPredioConjunta(direccionPredio);
            tbPredio.setIdEstadoPredioT(estadoPredio);
            tbPredio.setIdTipoConstruccionT(tipoConstruccion);
            tbPredio.setSublote(sublotePredio);

            tbPredioDireccion.setNroDepartamento(departamento);
            tbPredioDireccion.setPiso(piso);
            tbPredioDireccion.setReferencia(referencia);

            tbPredioTitular.setApellidoMaterno(apeMat);
            tbPredioTitular.setApellidoPaterno(apePat);
            tbPredioTitular.setIdCliente(numDoc);
            tbPredioTitular.setIdTipoDocumentoT(tipoDoc);
            tbPredioTitular.setNombre(nombres);

            ObjetoRegistrarPredio orp = new ObjetoRegistrarPredio();
            orp.setTbPredio(tbPredio);
            orp.setTbPredioTitular(tbPredioTitular);
            orp.setTbPredioDireccion(tbPredioDireccion);
            orp.setNumPredio(numeroPredio);

            Long numPredio = null;
            if (numeroPredio == -1) {
                numPredio = delegateCatastro.registrarPredioDesdeSuministroPadre(orp, numInscripcionPadre);
                TbContratoSuministro buscarContrato = delegateCatastro.buscarContrato(num_contrato);
                if (buscarContrato != null) {
                    buscarContrato.setNumpredio(numPredio);
                    delegateCatastro.actualizarContrato(buscarContrato);
                }
            } else {
                numPredio = delegateCatastro.actualizarPredioSinComplementario(tbPredio, tbPredioDireccion, tbPredioTitular);
            }

            if (numPredio != null) {
                respuesta.setMensaje("PREDIO GUARDADO SATISFACTORIAMENTE");
                respuesta.setData("" + numPredio.longValue());
                respuesta.setId(TO_Respuesta.EXITO);
            } else {
                respuesta.setMensaje("NO SE GUARD&Oacute; EL PREDIO");
                respuesta.setId(TO_Respuesta.FRACASO);
            }
        } catch (ExceptionAdministrarSuministro ex) {
            respuesta.setId(TO_Respuesta.FRACASO);
            respuesta.setMensaje(ex.toString());
        } catch (Exception ex) {
            respuesta.setId(TO_Respuesta.ERROR_EXCEPCION);
            respuesta.setMensaje(ex.toString());
            verlog.warn("guardarPredioDesdeSuministroPadre.htm-----------", ex);
        } finally {
            return JSONSerializer.toJSON(respuesta).toString();
        }
    }

    @RequestMapping(value = "mostrarSuministroYDependientes.htm")
    public @ResponseBody
    String mostrarSuministroYDependientes(ModelMap modelo, HttpServletRequest request) throws Exception {
        Long codigoSumi = Util_Request.getLong(request, "numInscri");
        SuministroPadreConHIjos suministroPadreConHIjos = null;
        TO_Respuesta respuesta = new TO_Respuesta();
        try {
            suministroPadreConHIjos = delegateCatastro.buscarSuministroPadreConHIjos(codigoSumi);
            TbSuministro tbSuministro = suministroPadreConHIjos.getTbSuministro();
            List<ca_TableBeanBinding_Suministros_Hijos> listaSuministroSon = suministroPadreConHIjos.getListaHijos();
            if (!listaSuministroSon.isEmpty()) {
                respuesta.setMensaje((listaSuministroSon.size()) + " SUMINISTRO(S) DEPENDIENTE(S)");
                List<TbCategoria> lCategorias;
                List<TO_ObjetoTipo> lTOCategorias;
                for (ca_TableBeanBinding_Suministros_Hijos suministroSon : listaSuministroSon) {
                    lCategorias = delegateCatastro.obtenerCategoriaDelSuministro(suministroSon.getNum_inscrip());
                    lTOCategorias = Utiles_Convert_Entidad_TO.convierteCategoriaATO(lCategorias);
                    suministroSon.setList_categorias(lTOCategorias);
                }
            } else {
                respuesta.setMensaje("NO TIENE SUMINISTRO(S) DEPENDIENTE(S) ");
            }
            if (!tbSuministro.getHabilitado()) {
                respuesta.setMensaje("EL SUMINISTRO : " + tbSuministro.getNumInscripcion() + " SE ENCUENTRA ANULADO");
            }
//            obtener categorias de suministro
            List<TbCategoria> listaCategorias = delegateCatastro.obtenerCategoriaDelSuministro(tbSuministro.getNumInscripcion());
            List<TO_ObjetoTipo> listCategorias = Utiles_Convert_Entidad_TO.convierteCategoriaATO(listaCategorias);
            //
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("listaCategorias", listCategorias);
            jSONObject.put("tbSuministro", helper.Utiles_Convert_Entidad_TO.convierteSuministroSumiSonsATO(tbSuministro, listaSuministroSon));
            //
//            respuesta.set
            respuesta.setId(TO_Respuesta.EXITO);
//            respuesta.setData(JSONSerializer.toJSON(helper.Utiles_Convert_Entidad_TO.convierteSuministroSumiSonsATO(tbSuministro, listaSuministroSon)).toString());
            respuesta.setData(JSONSerializer.toJSON(jSONObject).toString());
        } catch (ExceptionAdministrarSuministro ex) {
            respuesta.setMensaje(ex.toString());
            respuesta.setId(TO_Respuesta.FRACASO);
            verlog.warn("mostrarSuministroYDependientes--", ex);
        } catch (Exception ex) {
            respuesta.setMensaje("EXCEPCI&Oacute;N : " + ex.toString());
            respuesta.setId(TO_Respuesta.ERROR_EXCEPCION);
            verlog.warn("mostrarSuministroYDependientes.htm --------", ex);
        } finally {
            return JSONSerializer.toJSON(respuesta).toString();
        }
    }

    @RequestMapping(value = "buscarPredio_AP_Cat.htm")
    public @ResponseBody
    String buscarPredio_AP_Cat(ModelMap modelo, HttpServletRequest request) {
        TO_Respuesta rpta = new TO_Respuesta();
        try {
            Long numPredio = Long.parseLong(request.getParameter("numPredio") == null ? "0" : request.getParameter("numPredio"));//request, "idProvincia");
            Integer idProvincia = Integer.parseInt(request.getParameter("idProvincia") == null ? "0" : request.getParameter("idProvincia"));//request, "idProvincia");
            Integer idDistrito = Integer.parseInt(request.getParameter("idDistrito") == null ? "0" : request.getParameter("idDistrito"));// Util_Request.getInt(request, "idDistrito");
            Integer idSector = Integer.parseInt(request.getParameter("idSector") == null ? "0" : request.getParameter("idSector"));// Util_Request.getInt(request, "idSector");
            Integer idManzana = Integer.parseInt(request.getParameter("idManzana") == null ? "0" : request.getParameter("idManzana"));// Util_Request.getInt(request, "idManzana");
            Integer lote = Integer.parseInt(request.getParameter("idLote") == null ? "0" : request.getParameter("idLote"));// Util_Request.getInt(request, "idLote");
            Integer sublote = Integer.parseInt(request.getParameter("idSublote") == null ? "0" : request.getParameter("idSublote"));// Util_Request.getInt(request, "idSublote");
            String direccion = request.getParameter("direccion");
            Integer tipo_busq = Util_Request.getInt(request, "tipo_busq");
            Long numInscripcion = Util_Request.getLong(request, "numSuministro");
            List<TbPredio> lista = new ArrayList<TbPredio>(1);
            switch (tipo_busq) {
                case 1:
                    lista = delegateCatastro.buscarPredios_AP_Cat(numPredio, null, 1, 1, "", 0, 0, null);
                    break;
                case 2:
                    TbManzana manzana = new TbManzana(idManzana, idSector, idProvincia, idDistrito);
                    lista = delegateCatastro.buscarPredios_AP_Cat(null, manzana, lote == null ? 0 : lote, sublote == null ? 0 : sublote, "", 0, 0, null);
                    break;
                case 3:
                    lista = delegateCatastro.buscarPredios_AP_Cat(null, null, 0, 0, direccion, idProvincia, idDistrito, null);
                    break;
                case 4:
                    lista = delegateCatastro.buscarPredios_AP_Cat(null, null, 0, 0, "", 0, 0, numInscripcion);
                    break;
            }

            JSONArray data = new JSONArray();
            JSONObject objeto = new JSONObject();
            String titular;
            if (lista.size() > 0) {
                for (TbPredio predio : lista) {
                    JSONObject obj = new JSONObject();
                    obj.put("numPredio", predio.getNumPredio());
                    obj.put("estado", Parametro.getEstadoPredio(predio.getIdEstadoPredioT()).getDescripcion());
                    obj.put("codCatastral", predio.getTbManzana().getTbManzanaPK().getIdProvincia() + "." + predio.getTbManzana().getTbManzanaPK().getIdDistrito() + "." + predio.getTbManzana().getTbManzanaPK().getIdSectorComercial() + "." + predio.getTbManzana().getTbManzanaPK().getIdManzana() + "." + predio.getLote() + "." + predio.getSublote());
                    obj.put("direccion", predio.getDireccionPredioConjunta());
                    idProvincia = predio.getTbManzana().getTbManzanaPK().getIdProvincia();
                    idDistrito = predio.getTbManzana().getTbManzanaPK().getIdDistrito();
                    if (predio.getTbPredioTitular() != null) {
                        TbPredioTitular predioTitular = predio.getTbPredioTitular();
                        titular = Funciones.getNombreCompletoApellidosNombre(predioTitular.getNombre(), predioTitular.getApellidoPaterno(), predioTitular.getApellidoMaterno());
//                        if (predio.getTbPredioTitular().getApellidoPaterno() != null && predio.getTbPredioTitular().getApellidoPaterno() != null) {
//                            titular = predio.getTbPredioTitular().getApellidoPaterno() + " " + predio.getTbPredioTitular().getApellidoMaterno() + " " + predio.getTbPredioTitular().getNombre();
//                        } else {
//                            titular = predio.getTbPredioTitular().getNombre();
//                        }
                    } else {
                        titular = "NO TIENE ASIGNADO UN TITULAR";
                    }
                    obj.put("titular", titular);
                    data.add(obj);
                }
                objeto.put("idProvincia", idProvincia);
                objeto.put("idDistrito", idDistrito);
                objeto.put("data", data);
                rpta.setId(TO_Respuesta.EXITO);
                rpta.setMensaje("SE ENCONTRARON PREDIOS ");
                rpta.setData(JSONSerializer.toJSON(objeto).toString());
            } else {
                rpta.setId(TO_Respuesta.FRACASO);
                rpta.setMensaje("NO SE ENCONTRARON PREDIOS" + ((tipo_busq == 3) ? ", EN SU LOCALIDAD " : ""));
            }
        } catch (ExceptionComercial e) {
            rpta.setId(TO_Respuesta.FRACASO);
            rpta.setMensaje(e.toString());
        } catch (Exception e) {
            rpta.setId(TO_Respuesta.ERROR_EXCEPCION);
            rpta.setMensaje("EXCEPTION: " + e.toString());
            verlog.warn("buscarPredio_AP_Cat.htm --------", e);
        } finally {
            return JSONSerializer.toJSON(rpta).toString();
        }
    }

    @RequestMapping(value = "buscarSuministro_BSU.htm")
    public @ResponseBody
    String buscarSuministro__BSU(ModelMap modelo, HttpServletRequest request) {
        TO_Respuesta rpta = new TO_Respuesta();
        try {
            Long numInscripcion = Long.parseLong(request.getParameter("numInscripcion") == null ? "0" : request.getParameter("numInscripcion"));
            Integer idProvincia = Integer.parseInt(request.getParameter("idProvincia") == null ? "0" : request.getParameter("idProvincia"));
            Integer idDistrito = Integer.parseInt(request.getParameter("idDistrito") == null ? "0" : request.getParameter("idDistrito"));
            Integer idSector = Integer.parseInt(request.getParameter("idSector") == null ? "0" : request.getParameter("idSector"));
            Integer idManzana = Integer.parseInt(request.getParameter("idManzana") == null ? "0" : request.getParameter("idManzana"));
            Integer lote = Integer.parseInt(request.getParameter("idLote") == null ? "0" : request.getParameter("idLote"));
            Integer sublote = Integer.parseInt(request.getParameter("idSublote") == null ? "0" : request.getParameter("idSublote"));
            String direccionSuministro = request.getParameter("direccionSuministro");
            String nombreUsuarioSuministro = request.getParameter("nombreUsuarioSuministro");
            String tipoDocumento = Util_Request.getString(request, "tipoDocumento");
            String numeroDocumento = Util_Request.getString(request, "numeroDocumento");
            Integer tipo_busq = Util_Request.getInt(request, "tipo_busq");
            Integer numeroGrupo = Util_Request.getInt(request, "numeroGrupo");
            Integer idProvinciaBusquedaNombreDireccion = Integer.parseInt((request.getParameter("idProvinciaBusqueda") == null || request.getParameter("idProvinciaBusqueda").isEmpty()) ? "0" : request.getParameter("idProvinciaBusqueda"));
            Integer idDistritoBusquedaNombreDireccion = Integer.parseInt((request.getParameter("idDistritoBusqueda") == null || request.getParameter("idDistritoBusqueda").isEmpty()) ? "0" : request.getParameter("idDistritoBusqueda"));
            Boolean anulados = Util_Request.getBoolean(request, "anulados");
            if (anulados == null) {
                anulados = true;
            }

//            System.out.println("" + anulados);
            List<ca_TableBeanBinding_Suministros_x_CodCastastral> lista = null;
            JSONObject resp = new JSONObject();
            if (tipo_busq == 1) {
                lista = delegateCatastro.buscarSuministros_especifico(numInscripcion);
                if (lista != null && lista.size() > 0) {
                    ca_TableBeanBinding_Suministros_x_CodCastastral ca = lista.get(0);
                    if (anulados == false && !ca.isHabilitado()) {
                        throw new ExceptionComercial("SUMINISTRO SE ENCUENTRA ANULADO");
                    }
                    resp.put("isMax", false);
                    resp.put("lista", lista);
                    rpta.setId(TO_Respuesta.EXITO);
                    rpta.setMensaje("SUMINISTRO ENCONTRADO");
                    rpta.setData(resp.toString());
                } else {
                    rpta.setId(TO_Respuesta.FRACASO);
                    rpta.setMensaje("NO SE ENCONTR&Oacute; SUMINISTRO");
                }

            } else if (tipo_busq == 2) {
                lista = delegateCatastro.buscarSuministros_CodCast(idProvincia, idDistrito, idSector, idManzana, (lote == null ? -1 : lote), (sublote == null ? -1 : sublote));
                if (lista != null) {
                    List<ca_TableBeanBinding_Suministros_x_CodCastastral> listaf = new ArrayList<ca_TableBeanBinding_Suministros_x_CodCastastral>(lista.size());
                    for (ca_TableBeanBinding_Suministros_x_CodCastastral ca : lista) {
                        if (anulados == true || ca.isHabilitado()) {
                            listaf.add(ca);
                        }
                    }
                    if (!listaf.isEmpty()) {
//                        int total = (int) listaf.get(0).getId_ciclo();
                        int total;
                        if (!anulados) {
                            total = listaf.size();
                            resp.put("lista", listaf);
                        } else {
                            total = listaf.size() - 1;
                            resp.put("lista", listaf.subList(1, listaf.size()));
                        }
                        resp.put("total", total);
                        resp.put("isMax", (total >= 100) ? true : false);
                        if (total > 0) {
                            rpta.setId(TO_Respuesta.EXITO);
                            rpta.setMensaje("ENCONTRADOS " + total + " SUMINISTROS(S)");
                            rpta.setData(resp.toString());
                        } else {
                            rpta.setId(TO_Respuesta.FRACASO);
                            rpta.setMensaje("NO SE ENCONTR&Oacute; SUMINISTROS CON LA INFORMACI&Oacute;N CATASTRAL INGRESADA");
                        }
                    } else {
                        rpta.setId(TO_Respuesta.FRACASO);
                        rpta.setMensaje("NO SE ENCONTR&Oacute; SUMINISTROS CON LA INFORMACI&Oacute;N CATASTRAL INGRESADA");
                    }
                } else {
                    rpta.setId(TO_Respuesta.FRACASO);
                    rpta.setMensaje("NO SE ENCONTR&Oacute; SUMINISTROS CON ESA INFORMACI&Oacute;N CATASTRAL");
                }
            } else if (tipo_busq == 3) {
                if (nombreUsuarioSuministro != null && nombreUsuarioSuministro.length() > 0) {
                    nombreUsuarioSuministro = nombreUsuarioSuministro.replace(' ', '%');
                    nombreUsuarioSuministro = "%" + nombreUsuarioSuministro + "%";
                } else {
                    nombreUsuarioSuministro = "";
                }
                if (direccionSuministro != null && direccionSuministro.length() > 0) {
                    direccionSuministro = direccionSuministro.replace(' ', '%');
                    direccionSuministro = "%" + direccionSuministro + "%";
                } else {
                    direccionSuministro = "";
                }
                List<mac_TableBeanBinding_buscarSuministro_Avanzada> listaAvanzada = delegateMAC.buscarSuministro_Avanzada(nombreUsuarioSuministro, "", "", direccionSuministro, idProvinciaBusquedaNombreDireccion, idDistritoBusquedaNombreDireccion);
                if (listaAvanzada.size() > 0) {
                    lista = new ArrayList<ca_TableBeanBinding_Suministros_x_CodCastastral>();
                    for (mac_TableBeanBinding_buscarSuministro_Avanzada obj : listaAvanzada) {
                        if (anulados == false && !obj.getHabilitado()) {
                            continue;
                        }
                        ca_TableBeanBinding_Suministros_x_CodCastastral temp = new ca_TableBeanBinding_Suministros_x_CodCastastral();
                        temp.setNum_inscripcion(BigInteger.valueOf(obj.getNum_inscrip()));
                        temp.setCod_catastral(obj.getCod_catastral());
                        temp.setNom_completo(obj.getNombre());
                        temp.setDireccion(obj.getDireccion());
                        temp.setTipo_suministro(obj.getTipo_suministro());
                        temp.setHabilitado(obj.getHabilitado());
                        lista.add(temp);
                    }
                    resp.put("isMax", false);
                    resp.put("lista", lista);
                    rpta.setId(TO_Respuesta.EXITO);
                    rpta.setMensaje("SE ENCONTRARON " + lista.size() + " SUMINISTRO(S)");
                    rpta.setData(resp.toString());
                } else {
                    rpta.setId(TO_Respuesta.FRACASO);
                    rpta.setMensaje("NO SE ENCONTRARON SUMINISTROS QUE COINCIDAN CON LA BUSQUEDA");
                }
            } else if (tipo_busq == 4) {
                String msjFracaso = "";
                if (tipoDocumento.compareToIgnoreCase(Parametro.IdTipoDocumentoT_DNI.getVal()) == 0) {
                    if (numeroDocumento.length() != Parametro.cantidadDigitos_DNI.getInt()) {
                        msjFracaso = "EL DOCUMENTO DEL CLIENTE DEBE TENER " + Parametro.cantidadDigitos_DNI.getInt() + " CARACTERES";
                    }
                } else if (tipoDocumento.compareToIgnoreCase(Parametro.IdTipoDocumentoT_RUC.getVal()) == 0) {
                    if (numeroDocumento.length() != Parametro.cantidadDigitos_RUC.getInt()) {
                        msjFracaso = "EL DOCUMENTO DEL CLIENTE DEBE TENER " + Parametro.cantidadDigitos_RUC.getInt() + " CARACTERES";
                    }
                }
                if (msjFracaso.trim().length() == 0) {
                    List<mac_TableBeanBinding_buscarSuministro_Avanzada> suministrosTipoDocumento = delegateMAC.buscarSuministro_Tipo_Documento(tipoDocumento, numeroDocumento);
                    if (suministrosTipoDocumento.size() > 0) {
                        lista = new ArrayList<ca_TableBeanBinding_Suministros_x_CodCastastral>();
                        for (mac_TableBeanBinding_buscarSuministro_Avanzada obj : suministrosTipoDocumento) {
                            if (anulados == false && !obj.getHabilitado()) {
                                continue;
                            }
                            ca_TableBeanBinding_Suministros_x_CodCastastral temp = new ca_TableBeanBinding_Suministros_x_CodCastastral();
                            temp.setNum_inscripcion(BigInteger.valueOf(obj.getNum_inscrip()));
                            temp.setCod_catastral(obj.getCod_catastral());
                            temp.setNom_completo(obj.getNombre());
                            temp.setDireccion(obj.getDireccion());
                            temp.setTipo_suministro(obj.getTipo_suministro());
                            temp.setHabilitado(obj.getHabilitado());
                            lista.add(temp);
                        }
                        resp.put("isMax", false);
                        resp.put("lista", lista);
                        rpta.setId(TO_Respuesta.EXITO);
                        rpta.setMensaje("SE ENCONTRARON " + lista.size() + " SUMINISTRO(S)");
                        rpta.setData(resp.toString());
                    } else {
                        rpta.setId(TO_Respuesta.FRACASO);
                        rpta.setMensaje("NO SE ENCONTRARON SUMINISTROS QUE COINCIDAN CON LA BUSQUEDA");
                    }
                } else {
                    rpta.setId(TO_Respuesta.FRACASO);
                    rpta.setMensaje(msjFracaso);
                }
            } else if (tipo_busq == 5) {
                List<ca_Suministros_Secuenciar_x_Grupo> buscarSuministros_x_Grupo = delegateCatastro.buscarSuministros_x_Grupo(numeroGrupo);
                if (buscarSuministros_x_Grupo.size() > 0) {
                    lista = new ArrayList<ca_TableBeanBinding_Suministros_x_CodCastastral>();
                    for (ca_Suministros_Secuenciar_x_Grupo obj : buscarSuministros_x_Grupo) {
                        if (anulados == false && !obj.getEstadoSuministro()) {
                            continue;
                        }
                        ca_TableBeanBinding_Suministros_x_CodCastastral temp = new ca_TableBeanBinding_Suministros_x_CodCastastral();
                        temp.setNum_inscripcion(new BigInteger(obj.getNum_inscrip()));
                        temp.setCod_catastral(obj.getCod_catastral());
                        temp.setNom_completo(obj.getNombre());
                        temp.setDireccion(obj.getDireccion());
                        temp.setTipo_suministro(obj.getTipoSuministro());
                        temp.setHabilitado(obj.getEstadoSuministro());
                        lista.add(temp);
                    }

                    resp.put("isMax", false);
                    resp.put("lista", lista);
                    rpta.setId(TO_Respuesta.EXITO);
                    rpta.setMensaje("SE ENCONTRARON " + lista.size() + " SUMINISTRO(S)");
                    rpta.setData(resp.toString());
                } else {
                    rpta.setId(TO_Respuesta.FRACASO);
                    rpta.setMensaje("NO SE ENCONTRARON SUMINISTROS QUE COINCIDAN CON LA BUSQUEDA");
                }
            }
        } catch (ExceptionComercial e) {
            rpta.setId(TO_Respuesta.FRACASO);
            rpta.setMensaje(e.toString());
            verlog.warn("buscarSuministro_BSU.htm --------", e);
        } catch (Exception e) {
            rpta.setId(TO_Respuesta.ERROR_EXCEPCION);
            rpta.setMensaje("EXCEPTION: " + e.toString());
            verlog.warn("buscarSuministro_BSU.htm --------", e);
        } finally {
            return JSONSerializer.toJSON(rpta).toString();
        }
    }

    @RequestMapping(value = "buscaSectorComercial.htm")
    public @ResponseBody
    String buscaSectorComercial(ModelMap modelo, HttpServletRequest request) throws Exception {

        int idProv = Util_Request.getInt(request, "idProv");
        int idDist = Util_Request.getInt(request, "idDist");
        int idSector = Util_Request.getInt(request, "idSector");

        TbSectorComercial sectorComercial = null;

        TO_Respuesta respuesta = new TO_Respuesta();
        try {
            sectorComercial = delegateCatastro.buscarSectorComercial(idSector, idProv, idDist);
            if (sectorComercial != null) {
                JSONObject sectoro = new JSONObject();
                sectoro.put("descripcion", sectorComercial.getDescripcionSector());
                respuesta.setData(JSONSerializer.toJSON(sectoro).toString());
                respuesta.setId(TO_Respuesta.EXITO);
                respuesta.setMensaje("SE ENCONTR&Oacute; COINCIDENCIA");
            } else {
                respuesta.setId(TO_Respuesta.FRACASO);
                respuesta.setMensaje("NO SE ENCONTR&Oacute; COINCIDENCIA");
            }

        } catch (NoResultException e) {
            respuesta.setId(TO_Respuesta.ERROR_EXCEPCION);
            respuesta.setMensaje("EXCEPCI&Oacute;N: " + e.toString());
        } catch (Exception ex) {
            respuesta.setId(TO_Respuesta.ERROR_EXCEPCION);
            respuesta.setMensaje("EXCEPCI&Oacute;N: " + ex.toString());
        } finally {
            return JSONSerializer.toJSON(respuesta).toString();
        }
    }

    @RequestMapping(value = "guardarSectorComercial.htm")
    public @ResponseBody
    String guardarSectorComercial(ModelMap modelo, HttpServletRequest request) throws Exception {

        int idProvincia = Util_Request.getInt(request, "idProvincia");
        int idDistrito = Util_Request.getInt(request, "idDistrito");
        String descripcion = Util_Request.getStringUpper(request, "descripcion");
        Integer idSector = Util_Request.getInt(request, "idSector");
        TO_Respuesta respuesta = new TO_Respuesta();
        boolean guardado = true;
        try {
            idSector = (idSector == null ? 0 : idSector);
            TbSectorComercial tbSectorComercial = delegateCatastro.buscarSectorComercial(idSector, idProvincia, idDistrito);
            if(tbSectorComercial != null){
                tbSectorComercial.setDescripcionSector(descripcion);
                if(!tbSectorComercial.getHabilitado()){
                    throw new ExceptionComercial("SECTOR COMERCIAL SE ENCUENTRA DESHABILITADO");
                }
            }else{
                 tbSectorComercial = new TbSectorComercial(new TbSectorComercialPK(idSector, idProvincia, idDistrito), descripcion);
            }
            guardado = delegateCatastro.guardaSectorComercial(tbSectorComercial);
            if (guardado) {
                servicioListas1.cargaListaSectComercial();
                respuesta.setId(TO_Respuesta.EXITO);
                respuesta.setMensaje("SE GUARD&Oacute; SATISFACTORIAMENTE, REDIRECCIONANDO...");
            } else {
                respuesta.setId(TO_Respuesta.FRACASO);
                respuesta.setMensaje("NO SE GUARD&Oacute; EL SECTOR COMERCIAL");
            }
        } catch (NoResultException e) {
            respuesta.setId(TO_Respuesta.ERROR_EXCEPCION);
            respuesta.setMensaje("EXCEPCI&Oacute;N: " + e.toString());
        }    catch (ExceptionComercial e) {
            respuesta.setId(TO_Respuesta.FRACASO);
            respuesta.setMensaje(e.toString());
        } catch (Exception ex) {
            respuesta.setId(TO_Respuesta.ERROR_EXCEPCION);
            respuesta.setMensaje("EXCEPCI&Oacute;N: " + ex.toString());
        } finally {
            return JSONSerializer.toJSON(respuesta).toString();
        }
    }

    @RequestMapping(value = "eliminarSectorComercial.htm")
    public @ResponseBody
    String eliminarSectorComercial(ModelMap modelo, HttpServletRequest request) throws Exception {
        TO_Respuesta respuesta = new TO_Respuesta();
        boolean elimino = false;
        try {
            int idProvincia = Util_Request.getInt(request, "idProvincia");
            int idDistrito = Util_Request.getInt(request, "idDistrito");
            int idSector = Util_Request.getInt(request, "idSector");
            TbSectorComercialPK tbSectorComercialPK = new TbSectorComercialPK(idSector, idProvincia, idDistrito);
            elimino = delegateCatastro.eliminaSectorComercial(tbSectorComercialPK);
            if (elimino) {
                servicioListas1.cargaListaSectComercial();
                respuesta.setId(TO_Respuesta.EXITO);
                respuesta.setMensaje("EL SECTOR COMERCIAL SE ELIMIN&Oacute; SATISFACTORIAMENTE");
            } else {
                respuesta.setId(TO_Respuesta.FRACASO);
                respuesta.setMensaje("NO SE ELIMIN&Oacute; EL SECTOR COMERCIAL");
            }
        } catch (Exception ex) {
            respuesta.setId(TO_Respuesta.ERROR_EXCEPCION);
            respuesta.setMensaje("EXCEPCI&Oacute;N: NO SE PUEDE ELIMINAR SECTOR COMERCIAL - " + ex.toString());
            verlog.warn("eliminarSectorComercial.htm --------", ex.toString());
        } finally {
            return JSONSerializer.toJSON(respuesta).toString();
        }
    }

    @RequestMapping(value = "mostrarManzanasBySectorComercial.htm")
    public @ResponseBody
    String cargarListaManzanasBySectorComercial(ModelMap modelo, HttpServletRequest request) throws Exception {
        int idProv = Util_Request.getInt(request, "idProvi");
        int idDist = Util_Request.getInt(request, "idDistri");
        int idSector = Util_Request.getInt(request, "idSector");
        List<ca_TableBeanBinding_ManzanasBySectorComercial> listaManzanasbySectorcomercial = null;
        TO_Respuesta respuesta = new TO_Respuesta();
        try {
            listaManzanasbySectorcomercial = delegateCatastro.getManzanasBySectorComercial(idProv, idDist, idSector);
            if (listaManzanasbySectorcomercial != null) {
                if (listaManzanasbySectorcomercial.isEmpty()) {
                    respuesta.setMensaje("SECTOR COMERCIAL NO TIENE MANZANA(S) ASIGNADA(S)");
                } else {
                    respuesta.setMensaje(listaManzanasbySectorcomercial.size() + " MANZANA(S) ENCONTRADA(S)");
                }
                respuesta.setId(TO_Respuesta.EXITO);
                respuesta.setData(JSONSerializer.toJSON(listaManzanasbySectorcomercial).toString());
            } else {
                respuesta.setMensaje("MANZANAS NO ENCONTRADAS ");
                respuesta.setId(TO_Respuesta.FRACASO);
            }
        } catch (NoResultException e) {
            respuesta.setMensaje("EXCEPCI&Oacute;N: " + e.toString());
            respuesta.setId(TO_Respuesta.ERROR_EXCEPCION);
        } catch (Exception ex) {
            respuesta.setMensaje("EXCEPCI&Oacute;N: " + ex.toString());
            respuesta.setId(TO_Respuesta.ERROR_EXCEPCION);
            verlog.warn("mostrarManzanasBySectorComercial.htm --------", ex.toString());
        } finally {
            return JSONSerializer.toJSON(respuesta).toString();
        }
    }

    @RequestMapping(value = "guardarTbManzana.htm")
    public @ResponseBody
    String guardarTbManzana(ModelMap model, HttpServletRequest request) {
        String msg = "";
        TO_Respuesta respuesta = new TO_Respuesta();
        try {
            int idProv = Util_Request.getInt(request, "idProvi");
            int idDist = Util_Request.getInt(request, "idDistri");
            int idSector = Util_Request.getInt(request, "idSector");
            Integer idManzana = Util_Request.getInt(request, "idManzana");
            int nuevoIdManzana = Util_Request.getInt(request, "nuevoIdManzana");
            boolean esUpdate = Util_Request.getBoolean(request, "isUpdate");
            TbManzana tbManzana = null;
            String descManzana = "MANZANA " + nuevoIdManzana;
            if (esUpdate) {
                tbManzana = delegateCatastro.buscarTbManzana(new TbManzanaPK(nuevoIdManzana, idSector, idProv, idDist));
                if (tbManzana == null) {
                    msg = "MANZANA NO SE ENCUENTRA REGISTRADA";
                    respuesta.setMensaje(msg);
                    respuesta.setId(TO_Respuesta.FRACASO);
                } else {
                    tbManzana.setDescripcionManzana(descManzana);
                    delegateCatastro.actualizarTbManzana(tbManzana);
                    msg = "SE GUARD&Oacute; SATISFACTORIAMENTE";
                    respuesta.setMensaje(msg);
                    respuesta.setId(TO_Respuesta.EXITO);
                }

            } else {
                tbManzana = delegateCatastro.buscarTbManzana(new TbManzanaPK(nuevoIdManzana, idSector, idProv, idDist));
                if (tbManzana == null) {
                    tbManzana = new TbManzana(new TbManzanaPK(nuevoIdManzana, idSector, idProv, idDist));
                    tbManzana.setDescripcionManzana(descManzana);
                    delegateCatastro.guardarTbManzana(tbManzana);
                    msg = "SE GUARD&Oacute; SATISFACTORIAMENTE";
                    respuesta.setMensaje(msg);
                    respuesta.setId(TO_Respuesta.EXITO);
                } else {
                    msg = "MANZANA YA SE ENCUENTRA REGISTRADA";
                    respuesta.setMensaje(msg);
                    respuesta.setId(TO_Respuesta.FRACASO);
                }
            }
        } catch (Exception ex) {
            respuesta.setMensaje("EXCEPCI&Oacute;N: " + ex.toString());
            respuesta.setId(TO_Respuesta.ERROR_EXCEPCION);
            verlog.warn("guardarTbManzana.htm --------", ex.toString());
        } finally {
            return JSONSerializer.toJSON(respuesta).toString();
        }
    }

    @RequestMapping(value = "actualizarPredioAP_Cat.htm")
    public @ResponseBody
    String actualizarPredioAP_Cat(ModelMap model, HttpServletRequest request) {

        TO_Respuesta rpta = new TO_Respuesta();
        try {
            Long numPredio = Util_Request.getLong(request, "numPredio");
            String idEstado = Util_Request.getString(request, "idEstado");
            String idConstruccion = Util_Request.getString(request, "idConstruccion");
            String idPropiedad = Util_Request.getString(request, "idPropiedad");
            String idReservorio = Util_Request.getString(request, "idReservorio");
            String idPiscina = Util_Request.getString(request, "idPiscina");
            String idMatConst = Util_Request.getString(request, "idMatConst");
            String idColector = Util_Request.getString(request, "idColector");
            Integer numPisos = Util_Request.getInt(request, "numPisos");
            Integer numHabitantes = Util_Request.getInt(request, "numHabitantes");
            Double areaLote = Util_Request.getDouble(request, "areaLote");
            Double frentera = Util_Request.getDouble(request, "frentera");
            Double areaConst = Util_Request.getDouble(request, "areaConst");
            boolean flagHabitado = Util_Request.getBoolean(request, "flagHabitado");
            String idTipoHuertoJardinT = Util_Request.getString(request, "idTipoHuertoJardinT");
            Boolean flagTienePista = Util_Request.getBoolean(request, "flagTienePista");
            String idMaterialPistaT = Util_Request.getString(request, "idMaterialPistaT");
            Boolean flagTieneVereda = Util_Request.getBoolean(request, "flagTieneVereda");
            Integer idProvincia = Util_Request.getInt(request, "idProvincia");
            Integer idDistrito = Util_Request.getInt(request, "idDistrito");
            Integer idZona = Util_Request.getInt(request, "idZona");
            Integer idVia = Util_Request.getInt(request, "idVia");
            String mzn = Util_Request.getStringUpper(request, "mzn");// request.getParameter("mzn");
            String lote = Util_Request.getStringUpper(request, "lote");
            String numero = Util_Request.getStringUpper(request, "numero");
            Integer piso = Util_Request.getInt(request, "piso");
            String departamento = Util_Request.getString(request, "dep");
            String referencia = Util_Request.getStringUpper(request, "referencia");
            String dirConj = Util_Request.getStringUpper(request, "dirConj");
            String idTipoDoc = Util_Request.getString(request, "idTipoDoc");
            String idCliente = Util_Request.getString(request, "idCliente");
            String nombreTit = Util_Request.getStringUpper(request, "nombreTit");
            String apePaternoTit = Util_Request.getStringUpper(request, "apePaternoTit");
            String apeMaternoTit = Util_Request.getStringUpper(request, "apeMaternoTit");
            String idProvinciaTit = request.getParameter("idProvinciaTit");
            String idDistritoTit = request.getParameter("idDistritoTit");
            String isActClien = request.getParameter("isActClien");
            Long numSuministroElectrico = Util_Request.getLong(request, "numSuministroElectrico");
            /*DATOS PARA LAS CONEXIONES DEL PREDIO*/
            JSONObject jsonodcp = JSONObject.fromObject(Util_Request.getString(request, "toDatosConexionesPredio"), JSON_Util.getJsonConfigMayus());

            //------------------clases-------------------------
            TbPredio predio = new TbPredio(numPredio);
            predio.setIdTipoConstruccionT(idConstruccion);
            predio.setIdEstadoPredioT(idEstado);
            predio.setDireccionPredioConjunta(dirConj);
            predio.setNumSuministroElectrico(numSuministroElectrico);

            if (jsonodcp != null && !jsonodcp.isEmpty()) {
                predio.setFlagConexionAgua(jsonodcp.getBoolean("flagConexionAgua"));
                predio.setFlagConexionDesague(jsonodcp.getBoolean("flagConexionDesague"));
                if (predio.getFlagConexionAgua()) {
                    predio.setIdOrigenCoaguaFisicaT(jsonodcp.getString("idOrigenCoaguaFisicaT"));
                    predio.setTbProyectoConexionesAgua(new TbProyectoConexiones(jsonodcp.getLong("idCorrProyectoCoagua")));
                }
                if (predio.getFlagConexionDesague()) {
                    predio.setIdOrigenCodesaFisicaT(jsonodcp.getString("idOrigenCodesaFisicaT"));
                    predio.setTbProyectoConexionesDesague(new TbProyectoConexiones(jsonodcp.getLong("idCorrProyectoCodesa")));
                }
            }

            TbPredioComplementario predioComplementario = new TbPredioComplementario(numPredio);
            predioComplementario.setAreaConstruida(areaConst);
            predioComplementario.setAreaLote(areaLote);
            predioComplementario.setFrentera(frentera);
            predioComplementario.setIdTipoColectorDesT(idColector);
            predioComplementario.setIdTipoMaterialConstruccionT(idMatConst);
            predioComplementario.setIdTipoPiscinaT(idPiscina);
            predioComplementario.setIdTipoPropiedadT(idPropiedad);
            predioComplementario.setIdTipoReservorioT(idReservorio);
            predioComplementario.setNumPisos(numPisos);
            predioComplementario.setTbPredio(predio);
            predioComplementario.setNumHabitantes(numHabitantes);
            predioComplementario.setFlagHabitado(flagHabitado);
            predioComplementario.setIdTipoHuertoJardinT(idTipoHuertoJardinT);
            predioComplementario.setFlagTienePista(flagTienePista);
            predioComplementario.setIdTipoMaterialPistaT(idMaterialPistaT);
            predioComplementario.setFlagTieneVereda(flagTieneVereda);

            TbPredioDireccion predioDireccion = new TbPredioDireccion(numPredio);
            predioDireccion.setIdDistrito(idDistrito);
            predioDireccion.setIdProvincia(idProvincia);
            predioDireccion.setTbVia(new TbVia(idVia));
            predioDireccion.setTbZona(new TbZona(idZona));
            predioDireccion.setLote(lote);
            predioDireccion.setManzana(mzn);
            predioDireccion.setNroDepartamento(departamento);
            predioDireccion.setPiso(piso);
            predioDireccion.setNumPredio(numPredio);
            predioDireccion.setNumero(numero);
            predioDireccion.setReferencia(referencia);
            predioDireccion.setTbPredio(predio);
            TbPredioTitular predioTitular = null;
            if (!idTipoDoc.equals("0") && Boolean.parseBoolean(isActClien)) {
                predioTitular = new TbPredioTitular(numPredio);
                predioTitular.setIdCliente(idCliente);
                predioTitular.setIdTipoDocumentoT(idTipoDoc);
                predioTitular.setFechaAlta(Calendar.getInstance().getTime());
                predioTitular.setApellidoMaterno(apeMaternoTit);
                predioTitular.setApellidoPaterno(apePaternoTit);
                predioTitular.setFechaAlta(Calendar.getInstance().getTime());
                predioTitular.setHabilitado(true);
                predioTitular.setIdDistrito(Integer.parseInt(idDistritoTit));
                predioTitular.setIdProvincia(Integer.parseInt(idProvinciaTit));
                predioTitular.setNombre(nombreTit);
            }
            String msg = delegateCatastro.actualizarPredio(predio, predioComplementario, predioDireccion, predioTitular);
            String[] aux = msg.split("-");
            rpta.setId(Integer.parseInt(aux[0]));
            rpta.setMensaje(aux[1]);

        } catch (ExceptionAdministrarPredio ex) {
            rpta.setId(TO_Respuesta.FRACASO);
            rpta.setMensaje(ex.toString());
            verlog.warn("actualizarPredioAP_Cat.htm", ex);
        } catch (Exception ex) {
            rpta.setId(TO_Respuesta.ERROR_EXCEPCION);
            rpta.setMensaje("EXCEPTION: " + ex.toString());
            verlog.error("actualizarPredioAP_Cat.htm --", ex);
        }
        return JSONSerializer.toJSON(rpta).toString();
    }

    @RequestMapping(value = "mostrarZonasCatastroByProvinciaDistrito.htm")
    public @ResponseBody
    String cargarListaZonasByProvinciaDistrito(ModelMap modelo, HttpServletRequest request) throws Exception {
        int idProv = Util_Request.getInt(request, "idProvi");
        int idDist = Util_Request.getInt(request, "idDistri");
        List<ca_TableBeanBinding_ZonasByProvinciaDistrito> listaZonas;
        TO_Respuesta respuesta = new TO_Respuesta();
//        System.out.println("Buscando Zonas...");
        try {
            listaZonas = delegateCatastro.getZonasByProvinciaDistrito(idProv, idDist);
            if (listaZonas != null) {
                if (listaZonas.isEmpty()) {
                    respuesta.setMensaje("PROVINCIA DISTRITO NO TIENE ZONA(S) ASIGNADA(S)");
                } else {
                    respuesta.setMensaje(listaZonas.size() + " ZONA(S) ENCONTRADA(S)");
                }
                respuesta.setId(TO_Respuesta.EXITO);
                respuesta.setData(JSONSerializer.toJSON(listaZonas).toString());
            } else {
                respuesta.setMensaje("ERROR: ZONAS NO ENCONTRADAS ");
                respuesta.setId(TO_Respuesta.FRACASO);
            }
        } catch (NoResultException e) {
            respuesta.setMensaje("EXCEPCI&Oacute;N: " + e.toString());
            respuesta.setId(TO_Respuesta.ERROR_EXCEPCION);
        } catch (Exception ex) {
            respuesta.setMensaje("EXCEPCI&Oacute;N: " + ex.toString());
            respuesta.setId(TO_Respuesta.ERROR_EXCEPCION);
            verlog.warn("mostrarZonasCatastroByProvinciaDistrito.htm --------", ex.toString());
        }
        return JSONSerializer.toJSON(respuesta).toString();
    }

    @RequestMapping(value = "mostrarViasCatastroByProvinciaDistrito.htm")
    public @ResponseBody
    String cargarListaViasByProvinciaDistrito(ModelMap modelo, HttpServletRequest request) throws Exception {
        int idProv = Util_Request.getInt(request, "idProvi");
        int idDist = Util_Request.getInt(request, "idDistri");
        List<ca_TableBeanBinding_ViasByProvinciaDistrito> listaVias = null;
        TO_Respuesta respuesta = new TO_Respuesta();
        try {
            listaVias = delegateCatastro.getViasByProvinciaDistrito(idProv, idDist);
            if (listaVias != null) {
                if (listaVias.isEmpty()) {
                    respuesta.setMensaje("PROVINCIA DISTRITO NO TIENE V&Iacute;A(S) ASIGNADA(S)");
                } else {
                    respuesta.setMensaje(listaVias.size() + " V&Iacute;A(S) ENCONTRADA(S)");
                }
                respuesta.setId(TO_Respuesta.EXITO);
                respuesta.setData(JSONSerializer.toJSON(listaVias).toString());
            } else {
                respuesta.setMensaje("V&Iacute;AS NO ENCONTRADAS ");
                respuesta.setId(TO_Respuesta.FRACASO);
            }
        } catch (NoResultException e) {
            respuesta.setMensaje("EXCEPCI&Oacute;N: " + e.toString());
            respuesta.setId(TO_Respuesta.ERROR_EXCEPCION);
        } catch (Exception ex) {
            respuesta.setMensaje("EXCEPCI&Oacute;N: " + ex.toString());
            respuesta.setId(TO_Respuesta.ERROR_EXCEPCION);
            verlog.warn("mostrarViasCatastroByProvinciaDistrito.htm --------", ex);
        }
        return JSONSerializer.toJSON(respuesta).toString();
    }

    @RequestMapping(value = "obtenerProyectoConexionesByProvinciaDistrito.htm")
    public @ResponseBody
    String obtenerProyectoConexionesByProvinciaDistrito(ModelMap modelo, HttpServletRequest request) throws Exception {
        Integer idProvincia = Util_Request.getInt(request, "idProvincia");
        Integer idDististro = Util_Request.getInt(request, "idDistrito");
        List<TO_ProyectoConexiones> listaProyectos;
        TO_Respuesta respuesta = new TO_Respuesta();
        try {
            listaProyectos = delegateCatastro.obtenerProyectoConexionesByProvinciaDistrito(idProvincia, idDististro);
            if (listaProyectos != null && !listaProyectos.isEmpty()) {
                respuesta.setMensaje(listaProyectos.size() + " PROYECTO(S) DE CONEXION(ES) ENCONTRADO(S)");
                respuesta.setId(TO_Respuesta.EXITO);
                respuesta.setData(JSONSerializer.toJSON(listaProyectos).toString());
            } else {
                respuesta.setMensaje("PROVINCIA Y DISTRITO NO TIENE PROYECTO DE CONEXIONES ASIGNADOS");
                respuesta.setId(TO_Respuesta.FRACASO);
            }
        } catch (NoResultException e) {
            respuesta.setMensaje("EXCEPCI&Oacute;N: " + e.toString());
            respuesta.setId(TO_Respuesta.ERROR_EXCEPCION);
        } catch (Exception ex) {
            respuesta.setMensaje("EXCEPCI&Oacute;N: " + ex.toString());
            respuesta.setId(TO_Respuesta.ERROR_EXCEPCION);
            verlog.warn("mostrarViasCatastroByProvinciaDistrito.htm --------", ex);
        }
        return JSONSerializer.toJSON(respuesta).toString();
    }

    @RequestMapping(value = "guardarTbZona.htm")
    public @ResponseBody
    String guardarTbZona(ModelMap model, HttpServletRequest request) {
        String msg;
        TO_Respuesta respuesta = new TO_Respuesta();
        try {
            int idProv = Util_Request.getInt(request, "idProvi");
            int idDist = Util_Request.getInt(request, "idDistri");
            int idNumZona = Util_Request.getInt(request, "numZona");
            int idZona = Util_Request.getInt(request, "idZona");
            int idSectComerc = Util_Request.getInt(request, "idSectorComercial");
            int numSectAgua = Util_Request.getInt(request, "numSectorAgua");
            String idTipoZona = Util_Request.getString(request, "idTipoZona");
            String descZona = Util_Request.getString(request, "descZona");
            String horaIni = Util_Request.getString(request, "horaIni");
            String horaFin = Util_Request.getString(request, "horaFin");
            String horaIni2 = Util_Request.getString(request, "horaIni2");
            String horaFin2 = Util_Request.getString(request, "horaFin2");
            boolean esUpdate = Util_Request.getBoolean(request, "isUpdate");
            BigDecimal horasAbastecimiento = Util_Request.getBigDecimal(request, "horasAbastecimiento");
            BigDecimal diasAbastecimiento = Util_Request.getBigDecimal(request, "diasAbastecimiento");
            BigDecimal presionPromedioMca = Util_Request.getBigDecimal(request, "presionPromedioMca");
            
            TbZona tbZona;
            if (esUpdate) {
                tbZona = delegateCatastro.buscarZona(idNumZona);
                if (tbZona == null) {
                    msg = "ZONA NO SE ENCUENTRA REGISTRADA";
                    respuesta.setMensaje(msg);
                    respuesta.setId(TO_Respuesta.FRACASO);
                } else {
                    tbZona.setIdZona(idZona);
                    tbZona.setIdTipoZonaT(idTipoZona);
                    tbZona.setDescripcionZona(descZona);
                    tbZona.setHorarioAtencion(horaIni + "|" + horaFin);
                    if(horaIni2 != null && !horaIni2.isEmpty() &&  horaFin2 != null && !horaFin2.isEmpty()) {
                        tbZona.setHorarioAtencion2(horaIni2 + "|" + horaFin2);
                    }else {
                        tbZona.setHorarioAtencion2(null);
                    }
                    tbZona.setNumSectorAgua(numSectAgua);
                    tbZona.setGidSectorComercial(Long.valueOf(idSectComerc));
                    tbZona.setIdUsuarioActualiza(servicioUsuario.getDniUsuario());
                    tbZona.setFechaActualiza(new Fecha().getDate());
                    tbZona.setHorasAbastecimientoXDia(horasAbastecimiento);
                    tbZona.setDiasAbastecimientoXSemana(diasAbastecimiento);
                    tbZona.setPresionPromedioMca(presionPromedioMca);
                    delegateCatastro.actualizarTbZona(tbZona);
                    msg = "SE GUARD&Oacute; SATISFACTORIAMENTE";
                    servicioListas1.cargaListaZona();
                    respuesta.setMensaje(msg);
                    respuesta.setData("" + tbZona.getNumZona());
                    respuesta.setId(TO_Respuesta.EXITO);
                }
            } else {
                tbZona = new TbZona();
                tbZona.setTbDistrito(new TbDistrito(new TbDistritoPK(idProv, idDist)));
                tbZona.setIdZona(idZona);
                tbZona.setIdTipoZonaT(idTipoZona);
                tbZona.setDescripcionZona(descZona);
                tbZona.setHorarioAtencion(horaIni + "|" + horaFin);
                tbZona.setNumSectorAgua(numSectAgua);
                tbZona.setGidSectorComercial(Long.valueOf(idSectComerc));
                tbZona.setIdUsuarioRegistro(servicioUsuario.getDniUsuario());
                tbZona.setFechaRegistro(new Fecha().getDate());
                tbZona.setHorasAbastecimientoXDia(horasAbastecimiento);
                tbZona.setDiasAbastecimientoXSemana(diasAbastecimiento);
                tbZona.setPresionPromedioMca(presionPromedioMca);
                delegateCatastro.guardarTbZona(tbZona);
                msg = "SE GUARD&Oacute; SATISFACTORIAMENTE";
                servicioListas1.cargaListaZona();
                respuesta.setMensaje(msg);
                respuesta.setData("" + tbZona.getNumZona());
                respuesta.setId(TO_Respuesta.EXITO);
            }
        } catch (Exception ex) {
            respuesta.setMensaje("EXCEPCI&Oacute;N: " + ex.toString());
            respuesta.setId(TO_Respuesta.ERROR_EXCEPCION);
            verlog.warn("guardarTbZona.htm --------", ex);
        } finally {
            return JSONSerializer.toJSON(respuesta).toString();
        }
    }

    @RequestMapping(value = "guardarTbVia.htm")
    public @ResponseBody
    String guardarTbVia(ModelMap model, HttpServletRequest request) {
        String msg = "";
        TO_Respuesta respuesta = new TO_Respuesta();
        try {
            int idProv = Util_Request.getInt(request, "idProvi");
            int idDist = Util_Request.getInt(request, "idDistri");
            int idNumVia = Util_Request.getInt(request, "numVia");
            int idVia = Util_Request.getInt(request, "idVia");
            String idTipoVia = Util_Request.getString(request, "idTipoVia");
            String descTipoVia = Util_Request.getString(request, "descTipoVia");
            String descVia = Util_Request.getString(request, "descVia");
            boolean esUpdate = Util_Request.getBoolean(request, "isUpdate");
            TbVia tbVia = null;
            if (esUpdate) {
                tbVia = delegateCatastro.buscarVia(idNumVia);
                if (tbVia == null) {
                    msg = "V&Iacute;A NO SE ENCUENTRA REGISTRADA";
                    respuesta.setMensaje(msg);
                    respuesta.setId(TO_Respuesta.FRACASO);
                } else {
                    tbVia.setIdVia(idVia);
                    tbVia.setIdTipoViaT(idTipoVia);
                    tbVia.setDescripcionVia(descVia);
                    delegateCatastro.actualizarTbVia(tbVia);
                    msg = "SE GUARD&Oacute; SATISFACTORIAMENTE";
                    servicioListas1.cargaListaVia();
                    respuesta.setMensaje(msg);
                    respuesta.setData("" + tbVia.getNumVia());
                    respuesta.setId(TO_Respuesta.EXITO);
                }

            } else {
                tbVia = new TbVia();
                tbVia.setTbDistrito(new TbDistrito(new TbDistritoPK(idProv, idDist)));
                tbVia.setIdVia(idVia);
                tbVia.setIdTipoViaT(idTipoVia);
                tbVia.setDescripcionVia(descVia);
                delegateCatastro.guardarTbVia(tbVia);
                msg = "SE GUARD&Oacute; SATISFACTORIAMENTE";
                servicioListas1.cargaListaVia();
                respuesta.setMensaje(msg);
                respuesta.setData("" + tbVia.getNumVia());
                respuesta.setId(TO_Respuesta.EXITO);

            }
        } catch (Exception ex) {
            respuesta.setMensaje("EXCEPCI&Oacute;N: " + ex.toString());
            respuesta.setId(TO_Respuesta.ERROR_EXCEPCION);
            verlog.warn("guardarTbVia.htm --------", ex);
        } finally {
            return JSONSerializer.toJSON(respuesta).toString();
        }
    }

    @RequestMapping(value = "obtenerGrupos.htm")
    public @ResponseBody
    String obtenerGrupos(ModelMap model, HttpServletRequest request) {
        JSONArray jsona = new JSONArray();
        JSONObject jsono = new JSONObject();
        TO_Respuesta respuesta = new TO_Respuesta();
        try {
            boolean todos = Util_Request.getBoolean(request, "todos");
            if (todos) {
                jsono.put("id", "0");
                jsono.put("descripcion", "TODOS LOS GRUPOS");
                jsona.add(0, jsono);
            }
            List<TbGrupo> listaGrupo = delegateCatastro.getListaGrupo();
            OrdenaListas.ordenarTbGrupo(listaGrupo, true);
            for (TbGrupo tbGrupo : listaGrupo) {
                jsono = new JSONObject();
                jsono.put("id", tbGrupo.getNumGrupo());
                jsono.put("descripcion", tbGrupo.getDescripcionGrupo());
                jsona.add(jsono);
            }
            respuesta.setId(TO_Respuesta.EXITO);
            respuesta.setData(jsona.toString());
            respuesta.setMensaje("SE HAN OBTENIDO " + jsona.size() + " GRUPOS");
        } catch (Exception e) {
            respuesta.setId(TO_Respuesta.FRACASO);
            respuesta.setMensaje(e.toString());
            verlog.warn("EXCEPCI&Oacute;N ", e);
        } finally {
            return JSONSerializer.toJSON(respuesta).toString();
        }
    }

    @RequestMapping(value = "verificaSuministroGrupo.htm")
    public @ResponseBody
    String verificaSuministroGrupo(ModelMap model, HttpServletRequest request) {
        String msg = "";
        TO_Respuesta respuesta = new TO_Respuesta();
        try {
            long numInscripcion = Util_Request.getLong(request, "numInscripcion");
            TO_SuministroGrupo suministroGrupo = delegateCatastro.buscarTO_SuministroGrupo(numInscripcion);
            respuesta.setMensaje("SUMINISTRO ENCONTRADO");
            respuesta.setId(TO_Respuesta.EXITO);
            respuesta.setData(JSONSerializer.toJSON(suministroGrupo).toString());
        } catch (ExceptionComercial ec) {
            respuesta.setId(TO_Respuesta.FRACASO);
            respuesta.setMensaje(ec.toString());
            verlog.warn("verificaSuministroGrupo.htm --------- " + ec.getMessage(), ec);
        } catch (Exception ex) {
            respuesta.setMensaje("EXCEPCION: " + ex.toString());
            respuesta.setId(TO_Respuesta.ERROR_EXCEPCION);
            verlog.warn("verificaSuministroGrupo.htm --------", ex);
        } finally {
            return JSONSerializer.toJSON(respuesta).toString();
        }
    }

    @RequestMapping(value = "asignarGruposASuministros.htm")
    public @ResponseBody
    String asignarGruposASuministros(ModelMap model, HttpServletRequest request) {
        TO_Respuesta respuesta = new TO_Respuesta();
        List<TO_SuministroGrupo> lista = new ArrayList<TO_SuministroGrupo>();
        Boolean grupoParaImpresionRecibos = Util_Request.getBoolean(request, "grupoParaImpresionRecibos");
        try {
            JSONArray array = JSONArray.fromObject(request.getParameter("data"));
            for (int i = 0; i < array.size(); i++) {
                JSONObject jsono = array.getJSONObject(i);
                lista.add(new TO_SuministroGrupo(jsono.getLong("numInscripcion"), jsono.getInt("numGrupo")));
            }
            List<TO_SuministroGrupo> listaSuministroGrupos = delegateCatastro.asignarGruposASuministros(lista, grupoParaImpresionRecibos);
            //NO TOCAR
            if (listaSuministroGrupos == null || listaSuministroGrupos.isEmpty()) {
                respuesta.setMensaje("SE ASIGNARON LOS GRUPOS SATISFACTORIAMENTE");
                respuesta.setId(TO_Respuesta.FRACASO);
            } else {
                respuesta.setData(JSONSerializer.toJSON(listaSuministroGrupos).toString());
                respuesta.setId(TO_Respuesta.EXITO);
                respuesta.setMensaje("REVISE LOS SUMINISTROS MOSTRADOS ABAJO, POR QUE NO SE PUDO ASIGNAR SU GRUPO");
            }
        } catch (Exception ex) {
            respuesta.setMensaje("EXCEPCI&Oacute;N: " + ex.toString());
            respuesta.setId(TO_Respuesta.ERROR_EXCEPCION);
            verlog.warn("asignarGruposASuministros.htm --------", ex);
        } finally {
            return JSONSerializer.toJSON(respuesta).toString();
        }
    }

    @RequestMapping(value = "obtenerSuministroConGrupo.htm")
    public @ResponseBody
    String obtenerSuministroConGrupo(ModelMap model, HttpServletRequest request) {
        String msg = "";
        TO_Respuesta respuesta = new TO_Respuesta();
        try {
            long numInscripcion = Util_Request.getLong(request, "numInscripcion");
            TO_SuministroGrupo tO_SuministroGrupo = delegateCatastro.buscarTO_SuministroConGrupo(numInscripcion);
            if (tO_SuministroGrupo.getNumGrupo() != null) {
                respuesta.setMensaje("SUMINISTRO ENCONTRADO, PUEDE ACTUALIZAR SU GRUPO");
            }else if(tO_SuministroGrupo.getNumGrupoControl() != null){
                respuesta.setMensaje("SUMINISTRO ENCONTRADO, PUEDE ACTUALIZAR SU GRUPO");                
            }else{
                respuesta.setMensaje("SUMINISTRO ENCONTRADO, ASIGNE UN GRUPO ");
            }
            respuesta.setId(TO_Respuesta.EXITO);
            respuesta.setData(JSONSerializer.toJSON(tO_SuministroGrupo).toString());
        } catch (ExceptionComercial ec) {
            respuesta.setId(TO_Respuesta.FRACASO);
            respuesta.setMensaje(ec.toString());
            verlog.warn("obtenerSuministroConGrupo.htm --------- " + ec.getMessage(), ec);
        } catch (Exception ex) {
            respuesta.setMensaje("EXCEPCI&Oacute;N: " + ex.toString());
            respuesta.setId(TO_Respuesta.ERROR_EXCEPCION);
            verlog.warn("obtenerSuministroConGrupos.htm --------", ex);
        } finally {
            return JSONSerializer.toJSON(respuesta).toString();
        }
    }

    @RequestMapping(value = "obtenerServiciosFaltantesSuministro.htm")
    public @ResponseBody String obtenerServiciosFaltantesSuministro(ModelMap model, HttpServletRequest request) {
        TO_Respuesta respuesta = new TO_Respuesta();
        try {
            Long numInscripcion = Util_Request.getLong(request, "numInscripcion");
            Boolean independizacion=Util_Request.getBoolean(request, "independizacion");
            DataSuministroFactibilidad tosfs = delegateCatastro.buscarServiciosSuministro(numInscripcion,independizacion);
            if (tosfs.getFaltante() != null) {
                respuesta.setMensaje("EL SUMINISTRO " + numInscripcion + " PUEDE SOLICITAR CONEXIÓN DE " + tosfs.getFaltante().getDescripcion());
                respuesta.setId(TO_Respuesta.EXITO);
            } else {
                respuesta.setMensaje("EL SUMINISTRO " + numInscripcion + " YA TIENE EL SERVICIO DE AGUA Y DESAG&Uuml;E");
                respuesta.setId(TO_Respuesta.FRACASO);
            }
            JsonConfig x = new JsonConfig();
            JSON_Util.registrarValorPorDefecto(x, Integer.class, "");
            respuesta.setData(JSONSerializer.toJSON(tosfs, x).toString());                        
        } catch (ExceptionComercial ec) {
            respuesta.setId(TO_Respuesta.FRACASO);
            respuesta.setMensaje(ec.toString());
            verlog.warn("obtenerServiciosFaltantesSuministro.htm: ExceptionComercial->" + ec.getMessage(), ec);            
        } catch (Exception ex) {
            respuesta.setMensaje("EXCEPCI&Oacute;N:" + ex.toString());
            respuesta.setId(TO_Respuesta.ERROR_EXCEPCION);
            verlog.warn("obtenerServiciosFaltantesSuministro.htm: Exception->" + ex.toString(), ex);
        }
        return JSONSerializer.toJSON(respuesta).toString();
    }

    @RequestMapping(value = "obtenerDatosSuministro.htm")
    public @ResponseBody
    String obtenerDatosSuministro(ModelMap model, HttpServletRequest request) {
        TO_Respuesta respuesta = new TO_Respuesta();
        try {
            Long numInscripcion = Util_Request.getLong(request, "numInscripcion");
            TO_DatosSuministro tods = delegateCatastro.buscarDatosSuministro(numInscripcion);
            JsonConfig x = new JsonConfig();
            JSON_Util.registrarValorPorDefecto(x, Integer.class, "");
            respuesta.setData(JSONSerializer.toJSON(tods, x).toString());
            respuesta.setMensaje("SUMINISTRO ENCONTRADO");
            respuesta.setId(TO_Respuesta.EXITO);
        } catch (ExceptionComercial ec) {
            respuesta.setId(TO_Respuesta.FRACASO);
            respuesta.setMensaje(ec.toString());
            verlog.warn("obtenerServiciosFaltantesSuministro.htm --------- " + ec.getMessage(), ec);
        } catch (RuntimeException ex) {
            respuesta.setId(TO_Respuesta.FRACASO);
            respuesta.setMensaje(ex.toString());
            verlog.warn("ControladorCatastro.htm -------> " + ex.toString(), ex);
        } catch (Exception ex) {
            respuesta.setMensaje("EXCEPCI&Oacute;N:" + ex.toString());
            respuesta.setId(TO_Respuesta.ERROR_EXCEPCION);
            verlog.warn("ControladorCatastro.htm -------> " + ex.toString(), ex);
        }
        return JSONSerializer.toJSON(respuesta).toString();
    }

    @RequestMapping(value = "obtenerInfoDocumentosInvolucradosFactibilidad.htm")
    public @ResponseBody
    String obtenerInfoDocumentosInvolucradosFactibilidad(ModelMap model, HttpServletRequest request) {
        TO_Respuesta respuesta = new TO_Respuesta();
        try {
            Long numFactibilidad = Util_Request.getLong(request, "numFactibilidad");
            TO_SuministroHeader tosh = delegateCatastro.obtenerInfoDocumentosInvolucradosFactibilidad(numFactibilidad);
            TbFactibilidad tbfactibilidad = delegateCatastro.buscarFactibilidadPorNumFactibilidad(numFactibilidad);
            TO_Factibilidad toFactibilidad = new TO_Factibilidad(tbfactibilidad);
            JSONObject obj = new JSONObject();
            obj.put("SuministroHeader", tosh);
            obj.put("Factibilidad", toFactibilidad);
            JsonConfig x = new JsonConfig();
            JSON_Util.registrarValorPorDefecto(x, Integer.class, "");
            JSON_Util.registrarProcesoParaFecha(x);
            respuesta.setData(JSONSerializer.toJSON(obj, x).toString());
            respuesta.setId(TO_Respuesta.EXITO);
        } catch (ExceptionComercial ec) {
            respuesta.setId(TO_Respuesta.FRACASO);
            respuesta.setMensaje(ec.toString());
            verlog.warn("obtenerInfoDocumentosInvolucradosFactibilidad.htm --------- " + ec.getMessage(), ec);
        } catch (RuntimeException ex) {
            respuesta.setId(TO_Respuesta.FRACASO);
            respuesta.setMensaje(ex.toString());
            verlog.warn("ControladorCatastro.htm -------> " + ex.toString(), ex);
        } catch (Exception ex) {
            respuesta.setMensaje("EXCEPCI&Oacute;N:" + ex.toString());
            respuesta.setId(TO_Respuesta.ERROR_EXCEPCION);
            verlog.warn("ControladorCatastro.htm -------> " + ex.toString(), ex);
        }
        return JSONSerializer.toJSON(respuesta).toString();
    }

    @RequestMapping(value = "asignarGrupoASuministro.htm")
    public @ResponseBody
    String asignarGrupoASuministro(ModelMap model, HttpServletRequest request) {
        TO_Respuesta respuesta = new TO_Respuesta();
        try {
            Long numInscripcion = Util_Request.getLong(request, "numInscripcion");
            Integer numGrupo = Util_Request.getInt(request, "numGrupo");
            Boolean retirarDeGrupo = Util_Request.getBoolean(request, "retirarDeGrupo");
            Boolean grupoParaImpresionRecibos = Util_Request.getBoolean(request, "grupoParaImpresionRecibos");
            String motivo = Util_Request.getString(request, "motivo");

            boolean b = delegateCatastro.asignarGrupoASuministro(numInscripcion, numGrupo, retirarDeGrupo, motivo, grupoParaImpresionRecibos);
            if (b) {
                respuesta.setMensaje("SE ACTUALIZ&Oacute; EL GRUPO DEL SUMINISTRO: " + numInscripcion);
                respuesta.setId(TO_Respuesta.EXITO);
            } else {
                respuesta.setId(TO_Respuesta.FRACASO);
                respuesta.setMensaje("OCURRIÓ ERROR AL ASIGNAR GRUPO AL SUMINISTRO");
            }
        } catch (ExceptionComercial ec) {
            respuesta.setId(TO_Respuesta.FRACASO);
            respuesta.setMensaje(ec.toString());
            verlog.warn("asignarGrupoASuministro.htm --------- " + ec.getMessage(), ec);
        } catch (Exception ex) {
            respuesta.setMensaje("EXCEPCI&Oacute;N:" + ex.toString());
            respuesta.setId(TO_Respuesta.ERROR_EXCEPCION);
            verlog.warn("asignarGrupoASuministro.htm --------", ex);
        }
        return JSONSerializer.toJSON(respuesta).toString();
    }

    @RequestMapping(value = "GenerarRep_Cat_Factibilidad.htm")
    public @ResponseBody
    String generarRep_Cat_Factibilidad(ModelMap modelo, HttpServletRequest request, HttpServletResponse response) throws Exception {
        long numFactibilidad = Util_Request.getLong(request, "numFactibilidad");
        boolean duplicado = (request.getParameter("duplicado") == null) ? false : Util_Request.getBoolean(request, "duplicado");
        String mensaje = "";
        if (duplicado) {
            mensaje = "DUPLICADO ";
        }
        Map parametros = new HashMap();
        try {
            parametros.put("num_factibilidad", numFactibilidad);
            parametros.put("duplicado", duplicado);
            parametros.put("SUBREPORT_DIR", helper.Utiles_Recursos.getSUBREPORT_DIR());
        } catch (Exception ex) {
            verlog.warn("GenerarRep_Cat_Factibilidad.htm", ex);
        }

        visualizarReporteWeb(parametros, "Rep_Cat_Factibilidad", request, response, mensaje + "FACTIBILIDAD Nro " + numFactibilidad);

        return "#";
    }

    @RequestMapping(value = "GenerarRep_Cat_Formato_Factibilidad.htm")
    public @ResponseBody
    String GenerarRep_Cat_Formato_Factibilidad(ModelMap modelo, HttpServletRequest request, HttpServletResponse response) throws Exception {
        Integer num_solicitud = Util_Request.getInt(request, "num_solicitud");
        boolean duplicado = (request.getParameter("duplicado") == null) ? false : Util_Request.getBoolean(request, "duplicado");
        String mensaje = "";
        if (duplicado) {
            mensaje = "DUPLICADO ";
        }
        Map parametros = new HashMap();
        try {
            parametros.put("num_solicitud", num_solicitud);
            parametros.put("duplicado", duplicado);
            parametros.put("SUBREPORT_DIR", helper.Utiles_Recursos.getSUBREPORT_DIR());
        } catch (Exception ex) {
            verlog.warn("GenerarRep_Cat_Formato_Factibilidad.htm", ex);
        }

        visualizarReporteWeb(parametros, "Rep_Ca_Factibilidad_Nueva", request, response, mensaje + "FORMATO FACTIBILIDAD Nro SOLICITUD " + num_solicitud);

        return "#";
    }

    @RequestMapping(value = "GenerarRep_Cat_Formato_Inspeccion_VMA.htm")
    public @ResponseBody
    String GenerarRep_Cat_Formato_Inspeccion_VMA(ModelMap modelo, HttpServletRequest request, HttpServletResponse response) throws Exception {
        Long numInscripcion = Util_Request.getLong(request, "numInscripcion");
        String mensaje = "";
        Map parametros = new HashMap();
        try {
            parametros.put("numInscripcion", numInscripcion);
        } catch (Exception ex) {
            verlog.warn("GenerarRep_Cat_Formato_Inspeccion_VMA.htm", ex);
        }

        visualizarReporteWeb(parametros, "Rep_Cat_FormatoResultadoVMA", request, response, mensaje + "FORMATO INSPECCION VMA DEL SUMINISTRO " + numInscripcion);

        return "#";
    }

    @RequestMapping(value = "buscaSectoresComerciales.htm")
    public @ResponseBody
    String buscaSectoresComerciales(ModelMap modelo, HttpServletRequest request) throws Exception {
        List<TbSectorComercial> listaSectores = null;
        List<TO_SectorComercial> sectorComercials = new ArrayList<TO_SectorComercial>();
        TO_Respuesta respuesta = new TO_Respuesta();
        try {
            int idProvincia = Integer.parseInt(servicioUsuario.getUsuarioLogueadoProvincia());
            int idDistrito = Integer.parseInt(servicioUsuario.getUsuarioLogueadoDistrito());
            listaSectores = delegateCatastro.buscaSectoresComerciales(idProvincia, idDistrito);
            for (TbSectorComercial tbSectorComercial : listaSectores) {
                TO_SectorComercial sectorComercial = new TO_SectorComercial();
                sectorComercial.setIdSector(tbSectorComercial.getTbSectorComercialPK().getIdSectorComercial());
                sectorComercial.setIdProvincia(tbSectorComercial.getTbSectorComercialPK().getIdProvincia());
                sectorComercial.setIdDistrito(tbSectorComercial.getTbSectorComercialPK().getIdDistrito());
                sectorComercial.setDescripcion(tbSectorComercial.getDescripcionSector());
                sectorComercial.setProvincia(tbSectorComercial.getTbDistrito().getTbProvincia().getDescripcionProvincia());
                sectorComercial.setDistrito(tbSectorComercial.getTbDistrito().getDescripcionDistrito());
                sectorComercials.add(sectorComercial);
            }
            if (listaSectores.isEmpty()) {
                respuesta.setMensaje("NO SE ENCONTRARON SECTORES");
            } else {
                respuesta.setMensaje("SE ENCONTRARON SECTORES");
            }
            respuesta.setId(TO_Respuesta.EXITO);
            respuesta.setData(JSONSerializer.toJSON(sectorComercials).toString());
        } catch (Exception ex) {
            respuesta.setMensaje("EXCEPCI&Oacute;N: " + ex.toString());
            respuesta.setId(TO_Respuesta.ERROR_EXCEPCION);
            verlog.warn("buscaSectoresComerciales.htm --------", ex);
        } finally {
            return JSONSerializer.toJSON(respuesta).toString();
        }
    }

    @RequestMapping(value = "generarReporteConsSumCodCat.htm")
    public @ResponseBody
    String generarReporteConsSumCodCat(ModelMap modelo, HttpServletRequest req, HttpServletResponse res) {

        int idProvincia = Util_Request.getInt(req, "hddProvinciaCSCC_Cat");
        int idDistrito = Util_Request.getInt(req, "hddDistritoCSCC_Cat");
        int idSector = Util_Request.getInt(req, "hddSectorCSCC_Cat");
        int idManzana = Util_Request.getInt(req, "hddManzanaCSCC_Cat");
        Integer lote = Util_Request.getInt(req, "hddLoteCSCC_Cat");
        Integer subLote = Util_Request.getInt(req, "hddSubLoteCSCC_Cat");
        Map parametros = new HashMap();
        try {
            parametros.put("id_provincia", idProvincia);
            parametros.put("id_distrito", idDistrito);
            parametros.put("id_sector", idSector);
            parametros.put("id_manzana", idManzana);
            parametros.put("id_lote", lote == null ? -1 : lote);
            parametros.put("id_sublote", subLote == null ? -1 : subLote);
            parametros.put("id_tipoSuministro", "-1");
            parametros.put("SUBREPORT_DIR", helper.Utiles_Recursos.getSUBREPORT_DIR());
        } catch (Exception ex) {
            verlog.warn("GenerarReporteConsultaSumPorCodCat.htm", ex);
        }
        visualizarReporteWeb(parametros, "Rep_CA_ConsultaSumPorCodCat", req, res, "CONSULTA SUMINISTROS POR COD.CATASTRAL");
        return "#";
    }

    @RequestMapping(value = "cambiarCicloSuministro.htm")
    public @ResponseBody
    String cambiarCicloSuministro(ModelMap modelo, HttpServletRequest request) throws Exception {
        TO_Respuesta respuesta = new TO_Respuesta();
        try {
            long numInscripcion = Util_Request.getLong(request, "numInscripcion");
            TO_SuministroCiclos suministroCiclos = delegateCatastro.buscarCambiarSumnistroCiclo(numInscripcion);
            if (suministroCiclos != null) {
                respuesta.setMensaje("SUMINISTRO ENCONTRADO, PUEDE ACTUALIZAR SU CICLO");
            } else {
                respuesta.setMensaje("SUMINISTRO ENCONTRADO, ASIGNE UN GRUPO ");
            }
            respuesta.setId(TO_Respuesta.EXITO);
            respuesta.setData(JSONSerializer.toJSON(suministroCiclos).toString());
        } catch (ExceptionAdministrarSuministro ex) {
            respuesta.setMensaje(ex.toString());
            respuesta.setId(TO_Respuesta.FRACASO);

//            verlog.warn("====== EXCEPTIONCOMERCIAL: obtenerSuministroConGrupos.htm ===========", ex);
        } catch (Exception ex) {
            respuesta.setMensaje("EXCEPCI&Oacute;N: " + ex.toString());
            respuesta.setId(TO_Respuesta.ERROR_EXCEPCION);

//            verlog.warn("====== EXCEPTION: obtenerSuministroConGrupos.htm ===========", ex);
        } finally {
            return JSONSerializer.toJSON(respuesta).toString();
        }

    }

    @RequestMapping(value = "actualizarCicloSuministro.htm")
    public @ResponseBody
    String actualizarCicloSuministro(ModelMap model, HttpServletRequest request) {
        TO_Respuesta respuesta = new TO_Respuesta();
        try {
            long numInscripcion = Util_Request.getLong(request, "numInscripcion");
            int numCiclo = Util_Request.getInt(request, "numCiclo");

            boolean b = delegateCatastro.actualizarCicloSuministro(numInscripcion, numCiclo);
            if (b) {
                respuesta.setMensaje("SE ACTUALIZ&Oacute; EL CICLO DEL SUMINISTRO");
                respuesta.setId(TO_Respuesta.EXITO);
            } else {
                respuesta.setId(TO_Respuesta.FRACASO);
                respuesta.setMensaje("REVISE EL SUMINISTRO YA QUE NO SE HA PODIDO ASIGNAR EL CICLO");
            }
        } catch (ExceptionComercial ec) {
            respuesta.setId(TO_Respuesta.FRACASO);
            respuesta.setMensaje(ec.toString());
            verlog.warn("actualizarCicloSuministro.htm --------- " + ec.getMessage(), ec);
        } catch (Exception ex) {
            respuesta.setMensaje("EXCEPCI&Oacute;N:" + ex.toString());
            respuesta.setId(TO_Respuesta.ERROR_EXCEPCION);
            verlog.warn("asignarGrupoASuministro.htm --------", ex);
        }
        return JSONSerializer.toJSON(respuesta).toString();
    }

    @RequestMapping(value = "crearConexionAgua.htm")
    public @ResponseBody
    String crearConexionAgua(ModelMap modelo, HttpServletRequest request) throws Exception {

        Long numInscripcion = Util_Request.getLong(request, "numInscripcion");
        int numSector = Util_Request.getInt(request, "numSector");
        String idSituacion = Util_Request.getString(request, "idSituacion");
        String idCaracteristica = Util_Request.getString(request, "idCaracteristica");
        String idMaterial = Util_Request.getString(request, "idMaterial");
        String idDiametroRed = Util_Request.getString(request, "idDiametroRed");
        String idLongitud = Util_Request.getString(request, "idLongitud");
        String idMaterialCaja = Util_Request.getString(request, "idMaterialCaja");
        String idUbicacionCaja = Util_Request.getString(request, "idUbicacionCaja");
        String idDiametro = Util_Request.getString(request, "idDiametro");
        String idTipoAbas = Util_Request.getString(request, "idTipoAbas");
        String idEntidad = Util_Request.getString(request, "idEntidad");
        String idMarcoTapa = Util_Request.getString(request, "idMarcoTapa");
        String idOrigenConFisica = Util_Request.getString(request, "idOrigenConexFisica");
        Date fechaConexionAgua = Util_Request.getDate(request, "fechaConexionAgua");
        Boolean flagIndependizacion= Util_Request.getBoolean(request, "flagIndependizacion");
        String numPapeletaInscripcion=Util_Request.getString(request, "numPapeletaInscripcion");
        TO_Respuesta respuesta = new TO_Respuesta();
        try {
            TbConexionAgua tbConexionAgua = new TbConexionAgua();
            TbSectorAgua tbsectorA = new TbSectorAgua();
            TbSectorAguaPK tbSectorAguaPK = new TbSectorAguaPK();
            tbSectorAguaPK.setNumSectorAgua(numSector);
            tbsectorA.setTbSectorAguaPK(tbSectorAguaPK);
            tbConexionAgua.setTbSectorAgua(tbsectorA);
            tbConexionAgua.setIdCaracteristicaAguaT(idCaracteristica);
            tbConexionAgua.setIdDiametroRedAguaT(idDiametroRed);
            tbConexionAgua.setIdSituacionConaguaT(idSituacion);
            tbConexionAgua.setIdDiametroConaguaT(idDiametro);
            tbConexionAgua.setIdEntidadEjecutoraT(idEntidad);
            tbConexionAgua.setIdMarcoTapaT(idMarcoTapa);
            tbConexionAgua.setIdMaterialConaguaT(idMaterial);
            tbConexionAgua.setIdMaterialCajaAguaT(idMaterialCaja);
            tbConexionAgua.setIdUbicacionCajaAguaT(idUbicacionCaja);
            tbConexionAgua.setIdTipoAbastecimientoAguaT(idTipoAbas);
            tbConexionAgua.setLongitudConagua(idLongitud);
            tbConexionAgua.setNumInscripcion(numInscripcion);
            tbConexionAgua.setIdOrigenConexionFisicaT(idOrigenConFisica);
            tbConexionAgua.setFechaConagua(fechaConexionAgua);
            tbConexionAgua.setFlagIndependizacion(flagIndependizacion);
            tbConexionAgua.setNumPapeletaInscripcion(numPapeletaInscripcion);
            delegateCatastro.registrarConexionAgua(tbConexionAgua);
            respuesta.setId(TO_Respuesta.EXITO);
            respuesta.setMensaje("CONEXI&Oacute;N CREADA SATIFACTORIAMENTE");
        } catch (ExceptionComercial ec) {
            respuesta.setId(TO_Respuesta.FRACASO);
            respuesta.setMensaje(ec.toString());
            verlog.warn("crearConexionAgua.htm --------- " + ec.getMessage(), ec);
        } catch (RuntimeException e) {
            respuesta.setId(TO_Respuesta.ERROR_EXCEPCION);
            respuesta.setMensaje("EXCEPTION: " + e.toString());
            verlog.warn(e.toString(), e);
        }

        return JSONSerializer.toJSON(respuesta).toString();
    }

    @RequestMapping(value = "crearConexionDesague.htm")
    public @ResponseBody
    String crearConexionDesague(ModelMap modelo, HttpServletRequest request) throws Exception {

        Long numInscripcion = Util_Request.getLong(request, "numInscripcion");
        int numSector = Util_Request.getInt(request, "numSector");
        String idSituacion = Util_Request.getString(request, "idSituacion");
        String idCaracteristica = Util_Request.getString(request, "idCaracteristica");
        String idMaterial = Util_Request.getString(request, "idMaterial");
        String idDiametroRed = Util_Request.getString(request, "idDiametroRed");
        String idLongitud = Util_Request.getString(request, "idLongitud");
        String idMaterialCaja = Util_Request.getString(request, "idMaterialCaja");
        String idUbicacionCaja = Util_Request.getString(request, "idUbicacionCaja");
        String idDiametro = Util_Request.getString(request, "idDiametro");
        String idTipoDesague = Util_Request.getString(request, "idTipoDesague");
        String idTipoDesecho = Util_Request.getString(request, "idTipoDesecho");
        String idEntidad = Util_Request.getString(request, "idEntidad");
        String idOrigenConFisica = Util_Request.getString(request, "idOrigenConexFisica");
        String idMarcoTapaT = Util_Request.getString(request, "idMarcoTapaT");
        String idEstadoCajaDesagueT = Util_Request.getString(request, "idEstadoCajaDesagueT");
        String idTipoCajaDesagueT = Util_Request.getString(request, "idTipoCajaDesagueT");
        Date fechaConexionDesague = Util_Request.getDate(request, "fechaConexionDesague");
        Boolean flagIndependizacion= Util_Request.getBoolean(request, "flagIndependizacion");
        String numPapeletaInscripcionDes=Util_Request.getString(request, "numPapeletaInscripcionDes");
        TO_Respuesta respuesta = new TO_Respuesta();
        try {
            TbConexionDesague tbConexionDesague = new TbConexionDesague();
            TbSectorDesague tbsectorDesague = new TbSectorDesague();
            TbSectorDesaguePK tbSectorDesaguePK = new TbSectorDesaguePK();
            tbSectorDesaguePK.setNumSectorDesague(numSector);
            tbsectorDesague.setTbSectorDesaguePK(tbSectorDesaguePK);
            tbConexionDesague.setTbSectorDesague(tbsectorDesague);
            tbConexionDesague.setIdCaracteristicaDesagueT(idCaracteristica);
            tbConexionDesague.setIdDiametroRedColectoraT(idDiametroRed);
            tbConexionDesague.setIdDiametroCodesaT(idDiametro);
            tbConexionDesague.setIdEntidadEjecutoraT(idEntidad);
            tbConexionDesague.setIdMaterialCajaDesagueT(idMaterialCaja);
            tbConexionDesague.setIdMaterialDesagueT(idMaterial);
            tbConexionDesague.setIdTipoDesagueT(idTipoDesague);
            tbConexionDesague.setIdTipoDesechoT(idTipoDesecho);
            tbConexionDesague.setIdUbicacionCajaDesagueT(idUbicacionCaja);
            tbConexionDesague.setIdSituacionCodesaT(idSituacion);
            tbConexionDesague.setLongitudCodesa(idLongitud);
            tbConexionDesague.setNumInscripcion(numInscripcion);
            tbConexionDesague.setIdOrigenConexionFisicaT(idOrigenConFisica);
            tbConexionDesague.setIdMarcoTapaT(idMarcoTapaT);
            tbConexionDesague.setIdEstadoCajaDesagueT(idEstadoCajaDesagueT);
            tbConexionDesague.setIdTipoCajaDesagueT(idTipoCajaDesagueT);
            tbConexionDesague.setFechaCodesa(fechaConexionDesague);
            tbConexionDesague.setFlagIndependizacion(flagIndependizacion);
            tbConexionDesague.setNumPapeletaInscripcionDes(numPapeletaInscripcionDes);
            delegateCatastro.registrarConexionDesague(tbConexionDesague);
            respuesta.setId(TO_Respuesta.EXITO);
            respuesta.setMensaje("CONEXI&Oacute;N CREADA SATIFACTORIAMENTE");
        } catch (ExceptionComercial ec) {
            respuesta.setId(TO_Respuesta.FRACASO);
            respuesta.setMensaje(ec.toString());
            verlog.warn("crearConexionDesague.htm --------- " + ec.getMessage(), ec);
        } catch (RuntimeException e) {
            respuesta.setId(TO_Respuesta.ERROR_EXCEPCION);
            respuesta.setMensaje("EXCEPTION: " + e.toString());
            verlog.warn(e.toString(), e);
        }

        return JSONSerializer.toJSON(respuesta).toString();
    }

    @RequestMapping(value = "guardarSectorCalidadAgua.htm")
    public @ResponseBody
    String guardarSectorCalidadAgua(HttpServletRequest request) {
        TO_Respuesta respuesta = new TO_Respuesta();
        try {
            int idProvincia = Util_Request.getInt(request, "idProvincia");
            int idDistrito = Util_Request.getInt(request, "idDistrito");
            String descripcion = Util_Request.getStringUpper(request, "descripcion");
            boolean esNuevo = Util_Request.getBoolean(request, "esNuevo");
            boolean habilitado = Util_Request.getBoolean(request, "habilitado");
            boolean habilitadoSunass = Util_Request.getBoolean(request, "habilitadoSunass");
            Integer numSector = Util_Request.getInt(request, "numSector");
            Integer numeroSunass = Util_Request.getInt(request, "numeroSunass");
            TbSectorCalidadAgua tbSectorCalidadAgua = new TbSectorCalidadAgua();
            if (!esNuevo) {
                tbSectorCalidadAgua.setIdCorrSectorCalidadAgua(numSector);
            }
            tbSectorCalidadAgua.setTbDistrito(new TbDistrito(idProvincia, idDistrito));
            tbSectorCalidadAgua.setDescripcion(descripcion);
            tbSectorCalidadAgua.setHabilitado(esNuevo ? true : habilitado);
            tbSectorCalidadAgua.setHabilitadoSunass(esNuevo ? true : habilitadoSunass);
            tbSectorCalidadAgua.setNumSectorCalidadAguaSunass(numeroSunass == null ? 0 : numeroSunass);
            delegateCatastro.guardarSectorCalidadAgua(tbSectorCalidadAgua);
            respuesta.setId(TO_Respuesta.EXITO);
            respuesta.setData("" + tbSectorCalidadAgua.getIdCorrSectorCalidadAgua());
            respuesta.setMensaje("SE GUARD&Oacute; SATISFACTORIAMENTE EL SECTOR " + tbSectorCalidadAgua.getIdCorrSectorCalidadAgua() + "<br/> REDIRECCIONANDO...");
        } catch (ExceptionComercial ec) {
            respuesta.setId(TO_Respuesta.FRACASO);
            respuesta.setMensaje(ec.toString());
            verlog.warn("guardarSectorCalidadAgua.htm ---------- " + ec.getMessage(), ec);
        } catch (RuntimeException re) {
            verlog.warn(re.toString(), re);
            respuesta.setId(TO_Respuesta.ERROR_EXCEPCION);
            respuesta.setMensaje(re.toString());
        } finally {
            return JSONSerializer.toJSON(respuesta).toString();
        }
    }

    @RequestMapping(value = "guardarSectorAgua.htm")
    public @ResponseBody
    String guardarSectorAgua(HttpServletRequest request) {
        TO_Respuesta respuesta = new TO_Respuesta();
        try {
            int idProvincia = Util_Request.getInt(request, "idProvincia");
            int idDistrito = Util_Request.getInt(request, "idDistrito");
            String descripcion = Util_Request.getStringUpper(request, "descripcion");
            boolean esNuevo = Util_Request.getBoolean(request, "esNuevo");
            boolean habilitado = Util_Request.getBoolean(request, "habilitado");
            Integer numSector = null;
            try {
                numSector = Util_Request.getInt(request, "numSector");
            } catch (NumberFormatException nfe) {
                numSector = null;
                esNuevo = true;
            }

            TbSectorAgua tbSectorAgua = new TbSectorAgua();
            TbSectorAguaPK tbSectorAguaPK = new TbSectorAguaPK();
            tbSectorAguaPK.setIdDistrito(idDistrito);
            tbSectorAguaPK.setIdProvincia(idProvincia);
            tbSectorAgua.setTbSectorAguaPK(tbSectorAguaPK);
            tbSectorAgua.setDescripcion(descripcion);
            tbSectorAgua.setHabilitado(habilitado);
            if (esNuevo) {
                delegateCatastro.registrarSectorAgua(tbSectorAgua);
            } else {
                tbSectorAguaPK.setNumSectorAgua(numSector);
                delegateCatastro.actualizarSectorAgua(tbSectorAgua);
            }
            respuesta.setId(TO_Respuesta.EXITO);
            respuesta.setData("" + tbSectorAgua.getTbSectorAguaPK().getNumSectorAgua());
            respuesta.setMensaje("SE GUARD&Oacute; SATISFACTORIAMENTE EL SECTOR " + tbSectorAguaPK.getNumSectorAgua() + "<br/> REDIRECCIONANDO...");
        } catch (ExceptionComercial ec) {
            respuesta.setId(TO_Respuesta.FRACASO);
            respuesta.setMensaje(ec.toString());
            verlog.warn("guardarSectorAgua.htm --------- " + ec.getMessage(), ec);
        } catch (RuntimeException re) {
            verlog.warn(re.toString(), re);
            respuesta.setId(TO_Respuesta.ERROR_EXCEPCION);
            respuesta.setMensaje(re.toString());
        } finally {
            return JSONSerializer.toJSON(respuesta).toString();
        }
    }

    @RequestMapping(value = "guardarSectorDesague.htm")
    public @ResponseBody
    String guardarSectorDesague(HttpServletRequest request) {
        TO_Respuesta respuesta = new TO_Respuesta();
        try {
            int idProvincia = Util_Request.getInt(request, "idProvincia");
            int idDistrito = Util_Request.getInt(request, "idDistrito");
            String descripcion = Util_Request.getStringUpper(request, "descripcion");
            boolean esNuevo = Util_Request.getBoolean(request, "esNuevo");
            boolean habilitado = Util_Request.getBoolean(request, "habilitado");
            Integer numSector = null;
            try {
                numSector = Util_Request.getInt(request, "numSector");
            } catch (NumberFormatException nfe) {
                numSector = null;
                esNuevo = true;
            }

            TbSectorDesague tbSectorDesague = new TbSectorDesague();
            TbSectorDesaguePK tbSectorDesaguePK = new TbSectorDesaguePK();
            tbSectorDesaguePK.setIdDistrito(idDistrito);
            tbSectorDesaguePK.setIdProvincia(idProvincia);
            tbSectorDesague.setTbSectorDesaguePK(tbSectorDesaguePK);
            tbSectorDesague.setDescripcion(descripcion);
            tbSectorDesague.setHabilitado(habilitado);
            if (esNuevo) {
                delegateCatastro.registrarSectorDesague(tbSectorDesague);
            } else {
                tbSectorDesaguePK.setNumSectorDesague(numSector);
                delegateCatastro.actualizarSectorDesague(tbSectorDesague);
            }
            respuesta.setId(TO_Respuesta.EXITO);
            respuesta.setData("" + tbSectorDesague.getTbSectorDesaguePK().getNumSectorDesague());
            respuesta.setMensaje("SE GUARD&Oacute; SATISFACTORIAMENTE EL SECTOR " + tbSectorDesaguePK.getNumSectorDesague() + "<br/> REDIRECCIONANDO...");
        } catch (ExceptionComercial ec) {
            respuesta.setId(TO_Respuesta.FRACASO);
            respuesta.setMensaje(ec.toString());
            verlog.warn("guardarSectorDesague.htm --------- " + ec.getMessage(), ec);
        } catch (RuntimeException re) {
            verlog.warn(re.toString(), re);
            respuesta.setId(TO_Respuesta.ERROR_EXCEPCION);
            respuesta.setMensaje(re.toString());
        } finally {
            return JSONSerializer.toJSON(respuesta).toString();
        }
    }

//    @RequestMapping(value = "eliminarObjetoTipo.htm")
//    public @ResponseBody
//    String eliminarObjetoTipo(HttpServletRequest request) {
//        String idTabla = Util_Request.getString(request, "idTablaTipo");
//        String idObjetoTipo = Util_Request.getString(request, "idObjetoTipo");
//        TbObjetoTipoPK tbObjetoTipoPK = new TbObjetoTipoPK(idTabla, idObjetoTipo);
//        TO_Respuesta respuesta = new TO_Respuesta();
//        try {
//            gestionDelegate.eliminarObjetoTablaTipo(tbObjetoTipoPK);
//            respuesta.setMensaje("SE ELIMINO SATISFACTORIAMENTE");
//            respuesta.setId(TO_Respuesta.EXITO);
//        } catch (ExceptionComercial ec) {
//            verlog.warn(re.toString(), re);
//            respuesta.setId(TO_Respuesta.FRACASO);
//            respuesta.setMensaje(re.toString());
//        } catch (RuntimeException re) {
//            verlog.warn(re.toString(), re);
//            respuesta.setId(TO_Respuesta.ERROR_EXCEPCION);
//            respuesta.setMensaje(re.toString());
//        } finally {
//            return JSONSerializer.toJSON(respuesta).toString();
//        }
//    }
    @RequestMapping(value = "buscarGrupoSecuenciado_x_Ruta.htm")
    public @ResponseBody
    String buscarGrupoSecuenciado_x_Ruta(ModelMap modelo, HttpServletRequest req) {
        TO_Respuesta rpta = new TO_Respuesta();

        int idProvincia = Util_Request.getInt(req, "idProvincia");
        int idDistrito = Util_Request.getInt(req, "idDistrito");
        int idRuta = Util_Request.getInt(req, "idRuta");
        int numGrupo = Util_Request.getInt(req, "numGrupo");
        List<TbSecuenciaLectura> lista1 = null;
        List<ca_Suministros_Secuenciar_x_Grupo> lista2 = null;
        JSONObject obj = new JSONObject();
        JSONArray array = new JSONArray();
        boolean flag_existe_ruta_en_distrito = false;
        try {
            List<TbRutaLectura> rutaLectura = delegateMedicion.buscaRutaLectura(idProvincia, idDistrito);
            for (TbRutaLectura tbRutaLectura : rutaLectura) {
                if (tbRutaLectura.getNumCorrRutaLectura() == idRuta) {
                    flag_existe_ruta_en_distrito = true;
                    break;
                }
            }
            if (flag_existe_ruta_en_distrito) {
                lista1 = delegateCatastro.buscarSecuenciasRutaLectura(idRuta);
                if (lista1.size() > 0) {
                    rpta.setId(TO_Respuesta.FRACASO);
                    rpta.setMensaje("LA RUTA DEBE ESTAR VACIA PARA SER ASIGNADA A UN GRUPO");
                } else {
                    lista2 = delegateCatastro.buscarSuministros_x_Grupo(numGrupo);
                    if (lista2.size() > 0) {
                        rpta.setId(TO_Respuesta.EXITO);
                        rpta.setMensaje("SE ENCONTRARON " + lista2.size() + " SUMINISTROS ASIGNADOS");
                        for (ca_Suministros_Secuenciar_x_Grupo o : lista2) {
                            obj.put("num_inscripcion", o.getNum_inscrip());
                            obj.put("cod_catastral", o.getCod_catastral());
                            obj.put("nombre_direccion", o.getNombre() + "<br/>" + o.getDireccion());
                            obj.put("num_ruta", o.getNum_ruta());
                            obj.put("secuencia", o.getNum_secuencia());
                            array.add(obj);
                        }
                        rpta.setData(JSONSerializer.toJSON(array).toString());
                    } else {
                        rpta.setId(TO_Respuesta.FRACASO);
                        rpta.setMensaje("EL GRUPO NO CUENTA CON SUMINISTROS ASIGNADOS");
                    }

                }
            } else {
                rpta.setId(TO_Respuesta.FRACASO);
                rpta.setMensaje("LA RUTA LECTURA NO EXISTE EN ESTE DISTRITO");
            }

        } catch (Exception e) {
            rpta.setId(TO_Respuesta.ERROR_EXCEPCION);
            rpta.setMensaje("EXCEPTION:" + e.toString());

        } finally {
        }

        return JSONSerializer.toJSON(rpta).toString();
    }

    @RequestMapping(value = "secuenciarSuministros_x_Grupo.htm")
    public @ResponseBody
    String secuenciarSuministros_x_Grupo(ModelMap model, HttpServletRequest request) {
        TO_Respuesta respuesta = new TO_Respuesta();
        List<TO_SecuenciarSuministro_x_Grupo> lista_suministro = new ArrayList<TO_SecuenciarSuministro_x_Grupo>();
        try {
            JSONArray array = JSONArray.fromObject(request.getParameter("data"));
            for (int i = 0; i < array.size(); i++) {
                JSONObject jsono = array.getJSONObject(i);
                lista_suministro.add(new TO_SecuenciarSuministro_x_Grupo(jsono.getLong("numInscripcion"), jsono.getInt("numRuta"), jsono.getInt("secuencia")));
            }
            List<Long> listaSuministroGrupos = delegateCatastro.secuenciarSuministros_x_Grupo(lista_suministro);
            //NO TOCAR
            if (listaSuministroGrupos == null || listaSuministroGrupos.isEmpty()) {
                respuesta.setMensaje("SE ASIGNARON LOS GRUPOS SATISFACTORIAMENTE");
                respuesta.setId(TO_Respuesta.FRACASO);
            } else {
                respuesta.setData(JSONSerializer.toJSON(listaSuministroGrupos).toString());
                respuesta.setId(TO_Respuesta.EXITO);
                respuesta.setMensaje("REVISE LOS SUMINISTROS MOSTRADOS ABAJO, POR QUE NO SE PUDO ASIGNAR A LA RUTA");
            }
        } catch (Exception ex) {
            respuesta.setMensaje("EXCEPCI&Oacute;N: " + ex.toString());
            respuesta.setId(TO_Respuesta.ERROR_EXCEPCION);
            verlog.warn("secuenciarSuministros_x_Grupo.htm --------", ex);
        } finally {
            return JSONSerializer.toJSON(respuesta).toString();
        }
    }

    @RequestMapping(value = "verificarPredioFactibilidad.htm")
    public @ResponseBody
    String verificarPredioFactibilidad(ModelMap model, HttpServletRequest request) {
        TO_Respuesta respuesta = new TO_Respuesta();
        try {
            int idProvincia = Integer.parseInt(request.getParameter("idProvincia"));
            int idDistrito = Integer.parseInt(request.getParameter("idDistrito"));
            int numSector = Integer.parseInt(request.getParameter("numSector"));
            int manzana = Integer.parseInt(request.getParameter("manzana"));
            int lote = Integer.parseInt(request.getParameter("lote"));
            int subLote = Integer.parseInt(request.getParameter("subLote"));
            long numFactibilidad = Integer.parseInt(request.getParameter("numFactibilidad"));
            TO_FactibilidadPredio tofp = delegateCatastro.buscarTOPredioFactibilidad(numFactibilidad, idProvincia, idDistrito, numSector, manzana, lote, subLote);
            if (tofp != null) {
                respuesta.setData(JSONSerializer.toJSON(tofp).toString());
                respuesta.setId(TO_Respuesta.EXITO);
                respuesta.setMensaje("SE ENCONTR&Oacute; PREDIO Y FACTIBILIDAD");
            }
        } catch (ExceptionComercial ec) {
            respuesta.setId(TO_Respuesta.FRACASO);
            respuesta.setMensaje(ec.toString());
            verlog.warn("verificarPredioFactibilidad.htm --------- " + ec.getMessage(), ec);
        } catch (RuntimeException ex) {
            respuesta.setMensaje("EXCEPCI&Oacute;N: " + ex.toString());
            respuesta.setId(TO_Respuesta.ERROR_EXCEPCION);
            verlog.warn("verificarPredioFactibilidad.htm --------", ex);
        } finally {
            return JSONSerializer.toJSON(respuesta).toString();
        }
    }

    @RequestMapping(value = "asignarFactibilidadAPredio.htm")
    public @ResponseBody
    String asignarFactibilidadAPredio(ModelMap model, HttpServletRequest request) {
        TO_Respuesta respuesta = new TO_Respuesta();
        try {
            long numFactibilidad = Integer.parseInt(request.getParameter("numFactibilidad"));
            long numPredio = Integer.parseInt(request.getParameter("numPredio"));
            delegateCatastro.asignarFactibilidadAPredio(numFactibilidad, numPredio);
            respuesta.setId(TO_Respuesta.EXITO);
            respuesta.setMensaje("SE ASIGNO LA FACTIBILIDAD AL PREDIO");
        } catch (ExceptionComercial ec) {
            respuesta.setId(TO_Respuesta.FRACASO);
            respuesta.setMensaje(ec.toString());
            verlog.warn("asignarFactibilidadAPredio.htm --------- " + ec.getMessage(), ec);
        } catch (RuntimeException ex) {
            respuesta.setMensaje("EXCEPCI&Oacute;N: " + ex.toString());
            respuesta.setId(TO_Respuesta.ERROR_EXCEPCION);
            verlog.warn("asignarFactibilidadAPredio.htm --------", ex);
        } finally {
            return JSONSerializer.toJSON(respuesta).toString();
        }
    }

    @RequestMapping(value = "buscarSecuenciaReparto.htm")
    public @ResponseBody
    String buscarSecuenciaReparto(ModelMap modelo, HttpServletRequest request) {
        TO_Respuesta rpta = new TO_Respuesta();
        try {
            Long num_inscricpion = Util_Request.getLong(request, "numInscripcion");
            int numRuta = Util_Request.getInt(request, "idRuta");
            TbSecuenciaRepartoPK secuenciaRepartoPK = new TbSecuenciaRepartoPK(numRuta, num_inscricpion);
            TbSecuenciaReparto secuencia = delegateCatastro.buscarSecuenciaReparto(secuenciaRepartoPK);
//            verlog.debug("secuecnua: "+secuencia.toString());
            TbRutaReparto buscarRutaReparto = delegateCatastro.buscarRutaReparto(numRuta);
//            verlog.debug("ruta: "+buscarRutaReparto);
            JSONObject obj = new JSONObject();
            if (buscarRutaReparto != null) {
                obj.put("sectorComercialDeRuta", buscarRutaReparto.getIdSectorComercial());
                obj.put("idRutaReparto", buscarRutaReparto.getIdCorrRutaReparto());
                obj.put("descRutaReparto", buscarRutaReparto.getDescripcionRuta());
                if (secuencia != null) {
                    obj.put("numerosecuencia", secuencia.getNumSecuenciaReparto());
                    obj.put("observacion", secuencia.getObservacion());
                    obj.put("tipoRpta", '1');
                } else {
                    obj.put("tipoRpta", '0');
                }
                rpta.setId(TO_Respuesta.EXITO);
                rpta.setData(JSONSerializer.toJSON(obj).toString());
            } else {
                rpta.setId(TO_Respuesta.FRACASO);
                rpta.setMensaje("NO SE ENCONTR&Oacute; RUTA DE REPARTO");
            }

        } catch (Exception ex) {
            verlog.warn(ex.toString(), ex);
            rpta.setId(TO_Respuesta.ERROR_EXCEPCION);
            rpta.setMensaje("EXCEPTION: " + ex.toString());
        }
        return JSONSerializer.toJSON(rpta).toString();
    }

    @RequestMapping(value = "guardarSecuenciaReparto.htm")
    public @ResponseBody
    String guardarSecuenciaReparto(ModelMap modelo, HttpServletRequest request) {
        TO_Respuesta rpta = new TO_Respuesta();
        String msg = "";
        try {
            int numRuta = Util_Request.getInt(request, "idRuta");
            long numInscripcion = Util_Request.getLong(request, "numInscripcion");
            int numSecuencia = Util_Request.getInt(request, "numSecuencia");
            String obvs = Util_Request.getStringUpper(request, "obvs");
            int provincia = Util_Request.getInt(request, "idProv");
            int distrito = Util_Request.getInt(request, "idDist");
            boolean guardado = true;
            guardado = delegateCatastro.guardaSecuenciaReparto(numRuta, numInscripcion, numSecuencia, obvs, provincia, distrito);
            if (guardado) {
                msg = "SUMINISTRO SE HA SECUENCIADO SATISFACTORIAMENTE";
                rpta.setMensaje(msg);
                rpta.setId(TO_Respuesta.EXITO);
            } else {
                msg = "SUMINISTRO NO SE HA PODIDO SECUENCIAR";
                rpta.setMensaje(msg);
                rpta.setId(TO_Respuesta.FRACASO);
            }

        } catch (Exception e) {
            //verlog.warn("EXCEPTION", e);
            rpta.setId(TO_Respuesta.ERROR_EXCEPCION);
            rpta.setMensaje(e.toString());
        }
        return JSONSerializer.toJSON(rpta).toString();
    }

    @RequestMapping(value = "buscarAdminRutaReparto.htm")
    public @ResponseBody
    String buscarAdminRutaReparto(ModelMap modelo, HttpServletRequest request) {
        TO_Respuesta rpta = new TO_Respuesta();
        JSONObject obj = new JSONObject();
        Integer idCorrelRuta = Integer.parseInt(request.getParameter("idCorrelRuta"));

        TbRutaReparto rutaReparto = null;
        try {
            rutaReparto = delegateCatastro.buscarRutaReparto(idCorrelRuta);
            if (rutaReparto != null) {
                obj.put("descripcion", rutaReparto.getDescripcionRuta());
                obj.put("fechaAlta", rutaReparto.getFechaAlta() != null ? new Fecha(rutaReparto.getFechaAlta()).getFecha() : "");
                obj.put("fechaBaja", rutaReparto.getFechaBaja() != null ? new Fecha(rutaReparto.getFechaBaja()).getFecha() : "");
                obj.put("flagHabilitado", rutaReparto.getFlagHabilitado());
                obj.put("idGrupo", rutaReparto.getIdGrupo());
                obj.put("idCorrelRuta", rutaReparto.getIdCorrRutaReparto());
                obj.put("idSector", rutaReparto.getIdSectorComercial());
                obj.put("idRuta", rutaReparto.getNumRutaReparto());
                obj.put("idRutaAntes", rutaReparto.getNumRutaAntes());
                Integer cantSec = delegateCatastro.cantSecuencia_RutaReparto(idCorrelRuta);
                obj.put("cantSec", cantSec);
                if (rutaReparto.getFlagHabilitado()) {
                    rpta.setId(TO_Respuesta.EXITO);
                    rpta.setData(obj.toString());
                    rpta.setMensaje("RUTA DE REPARTO ENCONTRADA, " + cantSec + " SECUENCIAS ASIGNADAS A ESTA RUTA");
                } else {
                    rpta.setId(TO_Respuesta.EXITO);
                    rpta.setMensaje("RUTA DE REPARTO NO HABILITADA, " + cantSec + " SECUENCIAS ASIGNADAS A ESTA RUTA");
                    rpta.setData(obj.toString());
                }
            } else {
                rpta.setId(TO_Respuesta.FRACASO);
                rpta.setMensaje("RUTA DE REPARTO NO EXISTE");
            }

        } catch (Exception ex) {
            verlog.warn("EXECPTION", ex);
            rpta.setId(TO_Respuesta.FRACASO);
            rpta.setMensaje("EXCEPTION:" + ex.toString());
        }
        return JSONSerializer.toJSON(rpta).toString();
    }

    @RequestMapping(value = "darBajaRutasReparto.htm")
    public @ResponseBody
    String darBajaRutasReparto(ModelMap modelo, HttpServletRequest request) {
        TO_Respuesta rpta = new TO_Respuesta();
        Integer idCorrelRuta = Integer.parseInt(request.getParameter("idCorrelRuta"));
        TbRutaReparto reparto = null;
        try {
            reparto = delegateCatastro.buscarRutaReparto(idCorrelRuta);
            reparto.setFechaBaja(new Fecha().getDate());
            reparto.setFlagHabilitado(false);
            delegateCatastro.editarRutaReparto(reparto);
            rpta.setId(TO_Respuesta.EXITO);
            rpta.setMensaje("LA RUTA DE REPARTO SE DIO DE BAJA CON &Eacute;XITO");

        } catch (Exception e) {
            verlog.warn("EXCEPTION", e);
            rpta.setId(TO_Respuesta.ERROR_EXCEPCION);
            rpta.setMensaje("EXCEPTION:" + e.toString());
        }
        return JSONSerializer.toJSON(rpta).toString();
    }

    @RequestMapping(value = "buscarRutasReparto.htm")
    public @ResponseBody
    String buscarRutasReparto(ModelMap modelo, HttpServletRequest request) {
        TO_Respuesta rpta = new TO_Respuesta();
        JSONArray data = new JSONArray();
        List<TbRutaReparto> lista = null;
        try {
            int idProvincia = ServletRequestUtils.getIntParameter(request, "idProvincia");
            int idDistrito = ServletRequestUtils.getIntParameter(request, "idDistrito");
            lista = delegateCatastro.buscaRutasReparto(idProvincia, idDistrito);
            if (lista.size() > 0) {
                for (TbRutaReparto rutaReparto : lista) {
                    JSONObject obj = new JSONObject();
                    obj.put("id_corr_ruta", rutaReparto.getIdCorrRutaReparto());//oculto al cliente
                    obj.put("ruta", rutaReparto.getNumRutaReparto());
                    obj.put("Sector", rutaReparto.getIdSectorComercial());
                    obj.put("Grupo", rutaReparto.getIdGrupo());
                    obj.put("nombreAnterior", rutaReparto.getNumRutaAntes());
                    obj.put("fechaAlta", ((rutaReparto.getFechaAlta() != null) ? new Fecha(rutaReparto.getFechaAlta()).getFecha() : ""));
                    obj.put("fechaBaja", ((rutaReparto.getFechaBaja() != null) ? new Fecha(rutaReparto.getFechaBaja()).getFecha() : ""));
                    obj.put("habilitado", rutaReparto.getFlagHabilitado());
                    obj.put("distrito", rutaReparto.getTbDistrito().getDescripcionDistrito());
                    data.add(obj);
                }
                rpta.setId(TO_Respuesta.EXITO);
                rpta.setMensaje("SE ENCONTR&Oacute; " + lista.size() + " RUTAS DE REPARTO");
                rpta.setData(data.toString());
            } else {
                rpta.setId(TO_Respuesta.FRACASO);
                rpta.setMensaje("NO SE ENCONTR&Oacute; RUTAS");
            }

        } catch (Exception e) {
            verlog.warn("EXCEPTION", e);

            rpta.setId(TO_Respuesta.ERROR_EXCEPCION);
            rpta.setMensaje("EXCEPTION:" + e.toString());
        }
        return JSONSerializer.toJSON(rpta).toString();
    }

    @RequestMapping(value = "guardarRutasReparto.htm")
    public @ResponseBody
    String guardarRutasReparto(ModelMap modelo, HttpServletRequest request) {
        TO_Respuesta respuesta = new TO_Respuesta();

        String idCorrelRuta = request.getParameter("idCorrelRuta");
        Integer idProvincia = request.getParameter("idProvincia").length() > 0 ? Integer.parseInt(request.getParameter("idProvincia")) : null;
        Integer idDistrito = request.getParameter("idDistrito").length() > 0 ? Integer.parseInt(request.getParameter("idDistrito")) : null;
        Integer idRuta = Integer.parseInt(request.getParameter("idRuta"));
        Integer idSector = request.getParameter("idSector").length() > 0 ? Integer.parseInt(request.getParameter("idSector")) : null;
        Integer idGrupo = request.getParameter("idGrupo").length() > 0 ? Integer.parseInt(request.getParameter("idGrupo")) : null;
        String descripcion = request.getParameter("descripcion");
        Integer nombreAnt = request.getParameter("nombreAnt").length() > 0 ? Integer.parseInt(request.getParameter("nombreAnt")) : null;
        boolean flagIsNeo = false;
        try {
            TbRutaReparto rutaReparto;

            if (flagIsNeo = idCorrelRuta.equalsIgnoreCase("Por Generar")) {
                rutaReparto = new TbRutaReparto();
                rutaReparto.setFechaAlta(new Fecha().getDate());
                rutaReparto.setTbDistrito(new TbDistrito(idProvincia, idDistrito));
            } else {
                rutaReparto = delegateCatastro.buscarRutaReparto(Integer.parseInt(idCorrelRuta));
            }
            rutaReparto.setDescripcionRuta(descripcion.toUpperCase());
            rutaReparto.setFlagHabilitado(true);
            rutaReparto.setIdGrupo(idGrupo);
            rutaReparto.setNumRutaReparto(idRuta);
            rutaReparto.setIdSectorComercial(idSector);
            rutaReparto.setNumRutaAntes(nombreAnt);

            if (flagIsNeo) {
                delegateCatastro.guardarRutaReparto(rutaReparto);
            } else {
                delegateCatastro.editarRutaReparto(rutaReparto);
            }
            respuesta.setId(TO_Respuesta.EXITO);
            respuesta.setMensaje("SE GUARD&Oacute; SATISFACTORIAMENTE LA RUTA DE REPARTO");

        } catch (ExceptionComercial ec) {
            respuesta.setData(ec.getIdExcepcion());
            respuesta.setId(TO_Respuesta.FRACASO);
            respuesta.setMensaje(ec.toString());
            verlog.warn("guardarRutasReparto.htm --------- " + ec.getMessage(), ec);
        } catch (Exception e) {
            respuesta.setId(TO_Respuesta.ERROR_EXCEPCION);
            respuesta.setMensaje("EXCEPTION:" + e.toString());
            verlog.warn("EXCEPTION" + e.toString());
        }

        return JSONSerializer.toJSON(respuesta).toString();
    }

    @RequestMapping(value = "guardarProyectoConexion.htm")
    public @ResponseBody
    String guardarProyectoConexion(ModelMap modelo, HttpServletRequest request) {
        TO_Respuesta respuesta = new TO_Respuesta();

        Long idCorrProyectoConexion = Util_Request.getLong(request, "idCorrProyectoConexion");
        String nombreProyecto = Util_Request.getString(request, "nombreProyecto").toUpperCase();
        Integer idProvincia = Util_Request.getInt(request, "idProvincia");
        Integer idDistrito = Util_Request.getInt(request, "idDistrito");
        String idTipoServicioT = Util_Request.getString(request, "idTipoServicioT");
        String idOrigenConexionFisicaT = Util_Request.getString(request, "idOrigenConexionFisicaT");
        String fechaInicio = Util_Request.getString(request, "fechaInicio");
        String fechaFin = Util_Request.getString(request, "fechaFin");
        String costoConexionAgua = Util_Request.getString(request, "costoConexionAgua");
        String costoConexionDesague = Util_Request.getString(request, "costoConexionDesague");
        try {
            TO_ProyectoConexiones toProyectoConexiones = new TO_ProyectoConexiones();
            toProyectoConexiones.setIdCorrProyectoConexiones(idCorrProyectoConexion);
            toProyectoConexiones.setNombreProyecto(nombreProyecto);
            toProyectoConexiones.setIdProvincia(idProvincia);
            toProyectoConexiones.setIdDistrito(idDistrito);
            toProyectoConexiones.setFechaInicio(fechaInicio);
            toProyectoConexiones.setFechaFin(fechaFin);
            toProyectoConexiones.setIdTipoServicioT(idTipoServicioT);
            toProyectoConexiones.setIdOrigenConexionFisicaT(idOrigenConexionFisicaT);
            toProyectoConexiones.setCostoConexionAgua(new BigDecimal(costoConexionAgua));
            toProyectoConexiones.setCostoConexionDesague(new BigDecimal(costoConexionDesague));
            delegateCatastro.guardarProyectoConexiones(toProyectoConexiones);

            respuesta.setId(TO_Respuesta.EXITO);
            respuesta.setMensaje("SE GUARD&Oacute; SATISFACTORIAMENTE EL PROYECTO DE CONEXI&Oacute;N");

        } catch (ExceptionComercial ec) {
            respuesta.setData(ec.getIdExcepcion());
            respuesta.setId(TO_Respuesta.FRACASO);
            respuesta.setMensaje(ec.toString());
            verlog.warn("guardarRutasReparto.htm --------- " + ec.getMessage(), ec);
        } catch (Exception e) {
            respuesta.setId(TO_Respuesta.ERROR_EXCEPCION);
            respuesta.setMensaje("EXCEPTION:" + e.toString());
            verlog.warn("EXCEPTION" + e.toString());
        }
        return JSONSerializer.toJSON(respuesta).toString();
    }

    @RequestMapping(value = "obtenerDatosBeneficiarioProyectoConexiones.htm")
    public @ResponseBody
    String obtenerDatosBeneficiarioProyectoConexiones(ModelMap modelo, HttpServletRequest request) {
        TO_Respuesta respuesta = new TO_Respuesta();
        Long numPredio = Util_Request.getLong(request, "numPredio");
        try {
            TO_BeneficiarioProyectoConexiones tobpc;
            tobpc = delegateCatastro.obtenerDatosBeneficiarioProyectoConexiones(numPredio);
            respuesta.setId(TO_Respuesta.EXITO);
            respuesta.setMensaje("DATOS DEL BENEFICIARIO CARGADOS EXITOSAMENTE");
            respuesta.setData(JSONSerializer.toJSON(tobpc).toString());
        } catch (ExceptionComercial ec) {
            respuesta.setData(ec.getIdExcepcion());
            respuesta.setId(TO_Respuesta.FRACASO);
            respuesta.setMensaje(ec.toString());
            verlog.warn("guardarRutasReparto.htm --------- " + ec.getMessage(), ec);
        } catch (Exception e) {
            respuesta.setId(TO_Respuesta.ERROR_EXCEPCION);
            respuesta.setMensaje("EXCEPTION:" + e.toString());
            verlog.warn("EXCEPTION" + e.toString());
        }
        return JSONSerializer.toJSON(respuesta).toString();
    }

    @RequestMapping(value = "obtenerProyectoConexionesDeBeneficiario.htm")
    public @ResponseBody
    String obtenerProyectoConexionesDeBeneficiario(ModelMap modelo, HttpServletRequest request) {
        TO_Respuesta respuesta = new TO_Respuesta();
        String idTipoDocumentoT = Util_Request.getString(request, "idTipoDocumentoT");
        String numDocumento = Util_Request.getString(request, "numDocumento");
        Integer idProvincia = Util_Request.getInt(request, "idProvincia");
        Integer idDistrito = Util_Request.getInt(request, "idDistrito");
        try {
            List<TO_ProyectoConexiones> listaProyectos;
            listaProyectos = delegateCatastro.obtenerProyectoConexionesDeBeneficiario(idTipoDocumentoT, numDocumento, idProvincia, idDistrito);
            respuesta.setId(TO_Respuesta.EXITO);
            respuesta.setMensaje(listaProyectos.size() == 1 ? "SOLICITANTE SI ES BENEFICIARIO DE PROYECTO DE CONEXI&Oacute;N MASIVA"
                    : "SOLICITANTE ES BENEFICIARIO DE " + listaProyectos.size() + " PROYECTOS DE CONEXI&Oacute;N MASIVA");
            respuesta.setData(JSONSerializer.toJSON(listaProyectos).toString());
        } catch (ExceptionComercial ec) {
            respuesta.setData(ec.getIdExcepcion());
            respuesta.setId(TO_Respuesta.FRACASO);
            respuesta.setMensaje(ec.toString());
            verlog.warn("guardarRutasReparto.htm --------- " + ec.getMessage(), ec);
        } catch (Exception e) {
            respuesta.setId(TO_Respuesta.ERROR_EXCEPCION);
            respuesta.setMensaje("EXCEPTION:" + e.toString());
            verlog.warn("EXCEPTION" + e.toString());
        }
        return JSONSerializer.toJSON(respuesta).toString();
    }

    @RequestMapping(value = "verificarReportesCat.htm")
    public @ResponseBody
    String verificarReportesCat(ModelMap modelo, HttpServletRequest request) {

        TO_Respuesta rpta = new TO_Respuesta();
        try {
            Integer nro_reporte = Util_Request.getInt(request, "nro_reporte");
            Long num_inscripcion = Util_Request.getLong(request, "num_inscripcion");
            String id_tipo_cliente = request.getParameter("id_tipo_cliente").trim();
            String id_cliente = request.getParameter("id_cliente").trim();
            Boolean impresion_masiva = Util_Request.getBoolean(request, "impresion_masiva");
            List<TbCliente> listaCliente;
            switch (nro_reporte) {
                case 1:{
                    if (!impresion_masiva) {
                        TbSuministro suministro = delegateCM.buscarSuministro("" + num_inscripcion);
                        if (suministro != null) {
                            rpta.setId(TO_Respuesta.EXITO);
                            rpta.setMensaje("SUMINISTRO ENCONTRADO");
                        } else {
                            rpta.setId(TO_Respuesta.FRACASO);
                            rpta.setMensaje("EL SUMINISTRO NO EXISTE");
                        }
                    } else {
                        rpta.setId(TO_Respuesta.EXITO);
                        rpta.setMensaje("GENERANDO REPORTE");
                    }
                }
                break;
                case 19: {
                    listaCliente = delegateCatastro.buscarClientes("", id_tipo_cliente, id_cliente);

                    if (listaCliente != null) {
                        rpta.setId(TO_Respuesta.EXITO);
                        rpta.setMensaje("CLIENTE ENCONTRADO");
                    }
                    if (listaCliente.isEmpty()) {
                        rpta.setId(TO_Respuesta.FRACASO);
                        rpta.setMensaje("EL CLIENTE NO EXISTE");
                    }
                }
                break;
                default: {
                    rpta.setId(TO_Respuesta.EXITO);
                    rpta.setMensaje("GENERANDO REPORTE");
                }
            }
        } catch (Exception e) {
            rpta.setId(TO_Respuesta.ERROR_EXCEPCION);
            rpta.setMensaje(e.getMessage());
            verlog.warn(e.toString(), e);
        }
        return JSONSerializer.toJSON(rpta).toString();
    }

    @RequestMapping(value = "obtenerListaOT.htm")
    public @ResponseBody
    String obtenerListaOT(ModelMap modelo, HttpServletRequest request) {
        TO_Respuesta respuesta = new TO_Respuesta();
        try {
            String idTablaTipo = Util_Request.getString(request, "idTablaTipo");
            List<TbObjetoTipo> listaOT = servicioListas1.obtenerListaOT(idTablaTipo);
            List<TO_ObjetoTipo> listaObjetoTipos = Utiles_Convert_Entidad_TO.convierteObjetoTipo(listaOT);
            respuesta.setData(JSONSerializer.toJSON(listaObjetoTipos).toString());
            respuesta.setId(TO_Respuesta.EXITO);
            respuesta.setMensaje("LISTA CARGADA");
        } catch (Exception e) {
            verlog.warn(e.toString(), e);
            respuesta.setId(TO_Respuesta.FRACASO);
            respuesta.setMensaje("LISTA NO CARGADA");
        } finally {
            return JSONSerializer.toJSON(respuesta).toString();
        }
    }

    @RequestMapping(value = "obtenerSecuenciasReparto.htm")
    public @ResponseBody
    String obtenerSecuenciasReparto(ModelMap modelo, HttpServletRequest request) throws Exception {
        List<TableBeanBinding_SecuenciaReparto> listaSecuencia = null;
        TO_Respuesta respuesta = new TO_Respuesta();
        try {
            int numCorrRuta = Util_Request.getInt(request, "numCorrRuta");
            listaSecuencia = delegateCatastro.buscarTBBSecuenciasRutaReparto(numCorrRuta);
            respuesta.setId(TO_Respuesta.EXITO);
            respuesta.setMensaje("SECUENCIAS DE REPARTO ENCONTRADAS");
            respuesta.setData(JSONSerializer.toJSON(listaSecuencia).toString());
        } catch (ExceptionComercial ec) {
            respuesta.setId(TO_Respuesta.FRACASO);
            respuesta.setMensaje(ec.toString());
            verlog.warn("obtenerSecuenciasReparto.htm --------- " + ec.getMessage(), ec);
        } catch (Exception ex) {
            respuesta.setId(TO_Respuesta.ERROR_EXCEPCION);
            respuesta.setMensaje("EXCEPTION: " + ex.toString());
            verlog.warn(ex.toString(), ex);
        } finally {
            return JSONSerializer.toJSON(respuesta).toString();
        }
    }

    @RequestMapping(value = "buscarSuministroActivarDesactivar_DescuentoPlanilla.htm")
    public @ResponseBody
    String buscarSuministroActivarDesactivar_DescuentoPlanilla(ModelMap modelo, HttpServletRequest request) {
        TO_Respuesta rpta = new TO_Respuesta();
        try {
            Long numInscripcion = Util_Request.getLong(request, "num_inscripcion");
            String dniTrabajador = Util_Request.getString(request, "dni_trabajador");
            String nombreTrabajador = Util_Request.getString(request, "nombre_trabajador");
            boolean permitirAnulados = false;
            if (numInscripcion != null) {
                TbSuministro tbSuministro = delegateCatastro.buscarSuministro(numInscripcion, permitirAnulados);
                if (tbSuministro != null) {
                    if (tbSuministro.getHabilitado()) {
                        this.servicioUsuario.verificarUsuarioProvDist(tbSuministro.getIdProvincia(), tbSuministro.getIdDistrito());
                        List<ca_TableBeanBinding_Suministros_x_CodCastastral> lista = delegateCatastro.buscarSuministros_especifico(numInscripcion);
                        if (lista != null && lista.size() > 0) {
                            JSONArray jSONArray = new JSONArray();
                            for (ca_TableBeanBinding_Suministros_x_CodCastastral suministro : lista) {

                                JSONObject jsono = new JSONObject();
                                jsono.put("num_inscripcion", suministro.getNum_inscripcion());
                                jsono.put("tipo_suministro", suministro.getTipo_suministro());
                                jsono.put("cod_catastral", suministro.getCod_catastral());
                                jsono.put("nom_completo", suministro.getNom_completo());
                                jsono.put("direccion", suministro.getDireccion());
                                TbDescuentoPlanilla tbDescuentoPlanilla = delegateCatastro.buscarDescuentoPlanilla(suministro.getNum_inscripcion().longValue());
                                if (tbDescuentoPlanilla != null) {
                                    jsono.put("activado", true);
                                    jsono.put("dni_trabajador", tbDescuentoPlanilla.getDniTrabajador());
                                    jsono.put("nombre_trabajador", tbDescuentoPlanilla.getNombres().toUpperCase());
                                } else {
                                    jsono.put("activado", false);
                                }
                                jSONArray.add(jsono);

                            }
                            rpta.setData(JSONSerializer.toJSON(jSONArray).toString());
                            rpta.setId(TO_Respuesta.EXITO);
                            rpta.setMensaje("SUMINISTRO ENCONTRADO");
                        } else {
                            rpta.setId(TO_Respuesta.FRACASO);
                            rpta.setMensaje("NO SE ENCONTRARON RESULTADOS");
                        }
                    } else {
                        rpta.setId(TO_Respuesta.FRACASO);
                        rpta.setMensaje("EL SUMINISTRO : " + numInscripcion + " SE ENCUENTRA ANULADO");
                    }
                } else {
                    rpta.setId(TO_Respuesta.FRACASO);
                    rpta.setMensaje("NO SE ENCONTRO SUMINISTRO");
                }
            } else if (dniTrabajador != null) {
                List<TbDescuentoPlanilla> listaDescuentoPlanillaPorDniTrabajador = delegateCatastro.buscarDescuentoPlanillaPorDniTrabajador(dniTrabajador);
                if (listaDescuentoPlanillaPorDniTrabajador != null && listaDescuentoPlanillaPorDniTrabajador.size() > 0) {
                    JSONArray jSONArray = new JSONArray();
                    for (TbDescuentoPlanilla tbDescuentoPlanilla : listaDescuentoPlanillaPorDniTrabajador) {
                        JSONObject jsono = new JSONObject();
                        jsono.put("num_inscripcion", tbDescuentoPlanilla.getNumInscripcion());
                        jsono.put("tipo_suministro", Parametro.getTipoSuministro(tbDescuentoPlanilla.getTbSuministro().getIdTipoSuministroT()).getDescripcion());
                        jsono.put("cod_catastral", tbDescuentoPlanilla.getCodigoCatastral());
                        jsono.put("nom_completo", tbDescuentoPlanilla.getTbSuministro().getNombreTitularSuministro());
                        jsono.put("direccion", tbDescuentoPlanilla.getTbSuministro().getDireccionTitularSuministro());
                        jsono.put("activado", true);
                        jsono.put("dni_trabajador", tbDescuentoPlanilla.getDniTrabajador());
                        jsono.put("nombre_trabajador", tbDescuentoPlanilla.getNombres().toUpperCase());
                        jsono.put("habilitado", delegateCatastro.buscarSuministro(tbDescuentoPlanilla.getNumInscripcion(), permitirAnulados).getHabilitado());
                        jSONArray.add(jsono);
                    }
                    rpta.setData(JSONSerializer.toJSON(jSONArray).toString());
                    rpta.setId(TO_Respuesta.EXITO);
                    rpta.setMensaje("SUMINISTRO ENCONTRADO");
                } else {
                    rpta.setId(TO_Respuesta.FRACASO);
                    rpta.setMensaje("NO SE ENCONTRARON RESULTADOS");
                }
            } else if (nombreTrabajador != null) {
                List<TbDescuentoPlanilla> listaDescuentoPlanillaPorNombreTrabajador = delegateCatastro.buscarDescuentoPlanillaPorNombreTrabajador(nombreTrabajador);
                if (listaDescuentoPlanillaPorNombreTrabajador != null && listaDescuentoPlanillaPorNombreTrabajador.size() > 0) {
                    JSONArray jSONArray = new JSONArray();
                    for (TbDescuentoPlanilla tbDescuentoPlanilla : listaDescuentoPlanillaPorNombreTrabajador) {
                        JSONObject jsono = new JSONObject();
                        jsono.put("num_inscripcion", tbDescuentoPlanilla.getNumInscripcion());
                        jsono.put("tipo_suministro", Parametro.getTipoSuministro(tbDescuentoPlanilla.getTbSuministro().getIdTipoSuministroT()).getDescripcion());
                        jsono.put("cod_catastral", tbDescuentoPlanilla.getCodigoCatastral());
                        jsono.put("nom_completo", tbDescuentoPlanilla.getTbSuministro().getNombreTitularSuministro());
                        jsono.put("direccion", tbDescuentoPlanilla.getTbSuministro().getDireccionTitularSuministro());
                        jsono.put("activado", true);
                        jsono.put("dni_trabajador", tbDescuentoPlanilla.getDniTrabajador());
                        jsono.put("nombre_trabajador", tbDescuentoPlanilla.getNombres().toUpperCase());
                        jsono.put("habilitado", delegateCatastro.buscarSuministro(tbDescuentoPlanilla.getNumInscripcion(), permitirAnulados).getHabilitado());
                        jSONArray.add(jsono);
                    }
                    rpta.setData(JSONSerializer.toJSON(jSONArray).toString());
                    rpta.setId(TO_Respuesta.EXITO);
                    rpta.setMensaje("SUMINISTRO ENCONTRADO");
                } else {
                    rpta.setId(TO_Respuesta.FRACASO);
                    rpta.setMensaje("NO SE ENCONTRARON RESULTADOS");
                }
            }

        } catch (ExceptionUsuario eu) {
            rpta.setId(TO_Respuesta.FRACASO);
            rpta.setMensaje("" + eu.toString());
        } catch (ExceptionAdministrarSuministro eu) {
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

    @RequestMapping(value = "activarDesactivar_DescuentoPlanilla.htm")
    public @ResponseBody
    String activarDesactivar_DescuentoPlanilla(ModelMap modelo, HttpServletRequest request) {
        TO_Respuesta rpta = new TO_Respuesta();
        try {
            Long numInscripcion = Util_Request.getLong(request, "num_inscripcion");
            boolean activado = Util_Request.getBoolean(request, "activado");
            String dniTrabajador = Util_Request.getString(request, "dni_trabajador");
            String nombreTrabajador = Util_Request.getString(request, "nombre_trabajador").toUpperCase();
            List<ca_TableBeanBinding_Suministros_x_CodCastastral> lista = null;
            boolean permitirAnulados = false;
            TbSuministro tbSuministro = delegateCatastro.buscarSuministro(numInscripcion, permitirAnulados);
            if (tbSuministro != null) {
                this.servicioUsuario.verificarUsuarioProvDist(tbSuministro.getIdProvincia(), tbSuministro.getIdDistrito());
                lista = delegateCatastro.buscarSuministros_especifico(numInscripcion);
                if (lista != null && lista.size() > 0) {
                    boolean activarDesactivarDescuentoPlanilla = delegateCatastro.activarDesactivarDescuentoPlanilla(numInscripcion, dniTrabajador, nombreTrabajador, activado);
                    if (activarDesactivarDescuentoPlanilla) {
                        rpta.setId(TO_Respuesta.EXITO);
                        if (activado) {
                            rpta.setMensaje("DESCUENTO POR PLANILLA ACTIVADO EXITOSAMENTE");
                        } else {
                            rpta.setMensaje("DESCUENTO POR PLANILLA DESACTIVADO EXITOSAMENTE");
                        }
                        rpta.setData(JSONSerializer.toJSON(lista).toString());
                    } else {
                        rpta.setId(TO_Respuesta.FRACASO);
                        if (activado) {
                            rpta.setMensaje("NO SE PUDO ACTIVAR DESCUENTO POR PLANILLA");
                        } else {
                            rpta.setMensaje("NO SE PUDO DESACTIVAR DESCUENTO POR PLANILLA");
                        }
                    }

                }
            } else {
                rpta.setId(TO_Respuesta.FRACASO);
                rpta.setMensaje("NO SE ENCONTR&Oacute; SUMINISTRO");
            }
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
    
    @RequestMapping(value = "obtenerHistoricoConsumoPorSuministro.htm")
    public @ResponseBody
    String obtenerHistoricoConsumoPorSuministro(ModelMap modelo, HttpServletRequest request) throws RuntimeException {
        TO_Respuesta rpta = new TO_Respuesta();
        try {
            Long numInscripcion = Util_Request.getLong(request, "numInscripcion");
            List<med_TableBeanBinding_HistoricoConsumoPeriodo> listHistoricoConsumo;
            listHistoricoConsumo = delegateCatastro.obtenerHistoricoConsumoPorSuministro(numInscripcion);
            if (listHistoricoConsumo != null && !listHistoricoConsumo.isEmpty()) {
                rpta.setId(TO_Respuesta.EXITO);
                rpta.setMensaje("HISTORICO DE CONSUMOS DEL SUMINISTRO " + numInscripcion + " ENCONTRADOS");
                rpta.setData(JSONSerializer.toJSON(listHistoricoConsumo).toString());
            } else {
                rpta.setId(TO_Respuesta.FRACASO);
                rpta.setMensaje("NO SE ENCONTRO CONSUMOS DEL SUMINISTRO " + numInscripcion);
                rpta.setData(JSONSerializer.toJSON(listHistoricoConsumo).toString());
            }
        } catch (RuntimeException e) {
            rpta.setId(TO_Respuesta.ERROR_EXCEPCION);
            rpta.setMensaje("EXCEPTION: " + e.toString());
            verlog.warn("obtenerHistoricoConsumoPorSuministro.htm --------", e);
        } finally {
            return JSONSerializer.toJSON(rpta).toString();
        }
    }
    
    @RequestMapping(value = "buscarUsuarioParaNotificarRecupero.htm")
    public @ResponseBody
    String buscarUsuarioParaNotificarRecupero(ModelMap modelo, HttpServletRequest request) {
        TO_Respuesta rpta = new TO_Respuesta();
        try {
            Long numSuministro = Long.parseLong(request.getParameter("numSuministro") == null ? "0" : request.getParameter("numSuministro"));
            Integer idProvincia = Integer.parseInt(request.getParameter("idProvincia") == null ? "0" : request.getParameter("idProvincia"));
            Integer idDistrito = Integer.parseInt(request.getParameter("idDistrito") == null ? "0" : request.getParameter("idDistrito"));
            Integer idSector = Integer.parseInt(request.getParameter("idSector") == null ? "0" : request.getParameter("idSector"));
            Integer idManzana = Integer.parseInt(request.getParameter("idManzana") == null ? "0" : request.getParameter("idManzana"));
            Integer lote = Integer.parseInt(request.getParameter("idLote") == null ? "0" : request.getParameter("idLote"));
            Integer sublote = Integer.parseInt(request.getParameter("idSublote") == null ? "0" : request.getParameter("idSublote"));
            Integer tipo_busq = Util_Request.getInt(request, "tipo_busq");
            List<DataUsuariosEmpresa> lista = new ArrayList<DataUsuariosEmpresa>(1);
            switch (tipo_busq) {
                case 1:
                    DataUsuariosEmpresa dataUsuariosEmpresa = delegateCatastro.buscarUsuarioEmpresaByNumSuministro(numSuministro);
                    if (dataUsuariosEmpresa != null) {
                        lista.add(dataUsuariosEmpresa);
                    }
                    break;
                case 2:
                    lista = delegateCatastro.buscarUsuarioEmpresaByCodCatrastral(idProvincia, idDistrito, idSector, idManzana, lote, sublote);
                    break;
            }

            JSONArray data = new JSONArray();
            JSONObject objeto = new JSONObject();
            if (lista != null && !lista.isEmpty()) {
                for (DataUsuariosEmpresa dataUsuariosEmpresa : lista) {
                    JSONObject obj = new JSONObject();
                    obj.put("numSuministro", dataUsuariosEmpresa.getDataUsuariosEmpresaPK().getNumSuministro());
                    obj.put("numPredio", dataUsuariosEmpresa.getDataUsuariosEmpresaPK().getNumPredio());
                    obj.put("codCatastral", dataUsuariosEmpresa.getCodCatrastral());
                    obj.put("estadoPredio", dataUsuariosEmpresa.getEstadoPredio());
                    obj.put("nombreCompletoUsuario", dataUsuariosEmpresa.getNombreCompletoUsuario());
                    obj.put("nombreUsuario", dataUsuariosEmpresa.getNombreUsuario());
                    obj.put("apPaternoUsuario", dataUsuariosEmpresa.getApPaterno());
                    obj.put("apMaternoUsuario", dataUsuariosEmpresa.getApMaterno());
                    obj.put("direccionPredio", dataUsuariosEmpresa.getDireccionPredio());
                    data.add(obj);
                }
                objeto.put("idProvincia", idProvincia);
                objeto.put("idDistrito", idDistrito);
                objeto.put("data", data);
                rpta.setId(TO_Respuesta.EXITO);
                if (tipo_busq == 1) {
                    rpta.setMensaje("SUMINISTRO ENCONTRADO");
                } else {
                    rpta.setMensaje("SE ENCONTRÓ " + lista.size() + " COINCIDENCIA(S)");
                }

                rpta.setData(JSONSerializer.toJSON(objeto).toString());
            } else {
                rpta.setId(TO_Respuesta.FRACASO);
                rpta.setMensaje("LA BÚSQUEDA NO DEVUELVE RESULTADOS");
            }
        } catch (Exception e) {
            rpta.setId(TO_Respuesta.ERROR_EXCEPCION);
            rpta.setMensaje("EXCEPTION: " + e.toString());
            verlog.warn("buscarUsuarioParaNotificarRecupero.htm --------", e);
        } finally {
            return JSONSerializer.toJSON(rpta).toString();
        }
    }

    @RequestMapping(value = "registrarNotificacionRecuperoUsuario.htm")
    public @ResponseBody
    String registrarNotificacionRecuperoUsuario(HttpServletRequest request) {
        TO_Respuesta respuesta = new TO_Respuesta();
        try {
            Long numSuministro = Util_Request.getLong(request, "numSuministro");
            String nombreUsuario = Util_Request.getStringUpper(request, "nombreUsuario");
            String apPaternoUsuario = Util_Request.getStringUpper(request, "apPaternoUsuario");
            String apMaternoUsuario = Util_Request.getStringUpper(request, "apMaternoUsuario");
            String direccionPredio = Util_Request.getStringUpper(request, "direccionPredio");
            Integer idProvincia = Util_Request.getInt(request, "idProvincia");
            Integer idDistrito = Util_Request.getInt(request, "idDistrito");
            Integer idSector = Util_Request.getInt(request, "idSector");
            Integer idManzana = Util_Request.getInt(request, "idManzana");
            Integer lote = Util_Request.getInt(request, "idLote");
            Integer sublote = Util_Request.getInt(request, "idSublote");
            Integer tipo_busq = Util_Request.getInt(request, "tipo_busq");
            String listaHechoObservadoRealizadoMarcados = Util_Request.getString(request, "listaHechoObservado");
            JSONArray jsonListaHechoObservadoRealizadoMarcados = JSONArray.fromObject(listaHechoObservadoRealizadoMarcados);
            Date now = Calendar.getInstance().getTime();
            List<TbRecuperoDirectoHecho> listaTbRecuperoDirectoHecho = new ArrayList<TbRecuperoDirectoHecho>(1);
            TbRecuperoDirecto tbRecuperoDirecto = new TbRecuperoDirecto();
            if (numSuministro != null) {
                boolean permitirAnulados = Boolean.TRUE;
                TbSuministro tbSuministro = delegateCatastro.buscarSuministro(numSuministro, permitirAnulados);
                if (tbSuministro == null) {
                    throw new ExceptionComercial("SUMINISTRO NO ENCONTRADO");
                }
                tbRecuperoDirecto.setProvincia(tbSuministro.getIdProvincia());
                tbRecuperoDirecto.setDistrito(tbSuministro.getIdDistrito());
                tbRecuperoDirecto.setSector(tbSuministro.getIdSector());
                tbRecuperoDirecto.setManzana(tbSuministro.getIdManzana());
                tbRecuperoDirecto.setLote(tbSuministro.getLote());
                tbRecuperoDirecto.setSublote(tbSuministro.getSublote());
            } else if (tipo_busq == 2) { //NO ES SUMINISTRO PERO TIENE CODIGO CATASTRAL 
                tbRecuperoDirecto.setProvincia(idProvincia);
                tbRecuperoDirecto.setDistrito(idDistrito);
                tbRecuperoDirecto.setSector(idSector);
                tbRecuperoDirecto.setManzana(idManzana);
                tbRecuperoDirecto.setLote(lote);
                tbRecuperoDirecto.setSublote(sublote);
            }

            tbRecuperoDirecto.setFechaEmision(now);
            tbRecuperoDirecto.setNombres(nombreUsuario);
            tbRecuperoDirecto.setApellidoPaterno(apPaternoUsuario);
            tbRecuperoDirecto.setApellidoMaterno(apMaternoUsuario);
            tbRecuperoDirecto.setFlagRegularizada(Boolean.FALSE);
            tbRecuperoDirecto.setDniVerificador(servicioUsuario.getDniUsuario());
            tbRecuperoDirecto.setNombreVerificador(servicioUsuario.getUsuarioLogueado());
            tbRecuperoDirecto.setDireccion(direccionPredio);
            tbRecuperoDirecto.setNumInscripcion(numSuministro);

            for (int i = 0; i < jsonListaHechoObservadoRealizadoMarcados.size(); i++) {
                Object get = jsonListaHechoObservadoRealizadoMarcados.get(i);
                TbRecuperoDirectoHecho tempo = new TbRecuperoDirectoHecho();
                tempo.setIdRecuperoDirectoHechoObservadoT(get.toString());
                tempo.setTbRecuperoDirecto(tbRecuperoDirecto);
                listaTbRecuperoDirectoHecho.add(tempo);
            }
            Long idCorrRecuperoDirecto = this.delegateCatastro.registrarNotificacionRecuperoUsuario(tbRecuperoDirecto, listaTbRecuperoDirectoHecho);
            respuesta.setId(TO_Respuesta.EXITO);
            respuesta.setMensaje("SE REGISTRÓ SATISFACTORIAMENTE NOTIFICACIÓN Nro " + idCorrRecuperoDirecto);
            respuesta.setData(idCorrRecuperoDirecto.toString());
        } catch (ExceptionComercial ec) {
            respuesta.setId(TO_Respuesta.FRACASO);
            respuesta.setMensaje(ec.toString());
        } catch (Exception e) {
            respuesta.setId(TO_Respuesta.ERROR_EXCEPCION);
            respuesta.setMensaje("EXCEPCI&Oacute;N: " + e.toString());
        } finally {
            return JSONSerializer.toJSON(respuesta).toString();
        }
    }

    @RequestMapping(value = "generarReporteNotificacionRecuperoUsuario.htm")
    public @ResponseBody
    String generarReporteNotificacionRecuperoUsuario(ModelMap modelo, HttpServletRequest req, HttpServletResponse res) {
        try {
            Long idCorrRecuperoDirecto = Util_Request.getLong(req, "idCorrRecuperoDirecto");
            Boolean duplicado = (req.getParameter("duplicado") == null) ? false : Util_Request.getBoolean(req, "duplicado");
            TbRecuperoDirecto tbRecuperoDirecto = this.delegateCatastro.obtenerRecuperoDirectoById(idCorrRecuperoDirecto);
            if (tbRecuperoDirecto == null) {
                throw new ExceptionComercial("NO EXISTE RECUPERO DIRECTO " + idCorrRecuperoDirecto);
            }
            Map parametros = new HashMap();
            parametros.put("v_id_corr_recupero_directo", idCorrRecuperoDirecto);
            parametros.put("duplicado", duplicado);
            parametros.put("SUBREPORT_DIR", helper.Utiles_Recursos.getSUBREPORT_DIR());

            visualizarReporteWeb(parametros, "Rep_CA_Notificacion_Recupero_Usuario", req, res, "RECUPERO DIRECTO NÚMERO " + idCorrRecuperoDirecto);//num_insc
        } catch (Exception ex) {
            verlog.warn(ex.toString(), ex);
        }
        return "#";
    }
    
    @PostConstruct
    public void localizarControladorCatastro() {
        ControladorSOA.setMiControladorCatastro(this);
    }

    @RequestMapping(value = "buscarDocumentoParaRegistrarSuministro.htm")
    public @ResponseBody
    String buscarDocumentoParaRegistrarSuministro(HttpServletRequest request) {
        TO_Respuesta respuesta = new TO_Respuesta();
        JSONObject jsono = new JSONObject();
        try {
            long numDocumentoReclamo = Util_Request.getLong(request, "numDocumentoReclamo");
            int tipoDocumentoReclamo = Util_Request.getInt(request, "tipoDocumentoReclamo");
            String descripcionDocumento = "";
            DatosReclamoRegistrarSuministro datosReclamoRegistroSuministro = null;
            switch (tipoDocumentoReclamo) {
                case 1:
                    datosReclamoRegistroSuministro = delegateCatastro.buscarReclamoParaRegistrarSuministro(numDocumentoReclamo);
                    descripcionDocumento = "RECLAMO";
                    break;
                case 2:
                    datosReclamoRegistroSuministro = delegateCatastro.buscarReconsideracionParaRegistrarSuministro(numDocumentoReclamo);
                    descripcionDocumento = "RECONSIDERACION";
                    break;
                case 3:
                    datosReclamoRegistroSuministro = delegateCatastro.buscarSolicitudAplicacionParaRegistrarSuministro(numDocumentoReclamo);
                    descripcionDocumento = "SOLICITUD DE APLICACION";
                    break;
            }
            JsonConfig x = new JsonConfig();
            x.registerDefaultValueProcessor(Boolean.class, new DefaultDefaultValueProcessor() {
                @Override
                public Object getDefaultValue(Class type) {
                    return null;
                }
            });
            //Para flagPredioFactibleDeuda que viene con valor null y siga con null al pasar a json 
            respuesta.setData(JSONSerializer.toJSON(datosReclamoRegistroSuministro, x).toString());
            respuesta.setId(TO_Respuesta.EXITO);
            respuesta.setMensaje("SE ENCONTRÓ " + descripcionDocumento + " Nro " + numDocumentoReclamo);

        } catch (ExceptionComercial ec) {
            respuesta.setId(TO_Respuesta.FRACASO);
            respuesta.setMensaje(ec.toString());
            verlog.warn("buscarDocumentoParaRegistroSuministro.htm --------- " + ec.getMessage(), ec);
        } catch (Exception ex) {
            respuesta.setId(TO_Respuesta.ERROR_EXCEPCION);
            respuesta.setMensaje(ex.toString());
            verlog.warn(ex.toString(), ex);
        } finally {
            return JSONSerializer.toJSON(respuesta).toString();
        }
    }

    @RequestMapping(value = "registrarSuministroReclamo.htm")
    public @ResponseBody
    String registrarSuministroReclamo(HttpServletRequest request) {
        TO_Respuesta respuesta = new TO_Respuesta();
        JSONObject jsono = new JSONObject();
        try {
            long numInscripcion = Util_Request.getLong(request, "numInscripcion");
            long numDocumentoReclamo = Util_Request.getLong(request, "numDocumentoReclamo");
            int tipoDocumentoReclamo = Util_Request.getInt(request, "tipoDocumentoReclamo");
            String idTipoDocumentoTitular = Util_Request.getString(request, "idTipoDocumentoTitular");
            String numDocumentoTitular = Util_Request.getString(request, "numDocumentoTitular");

            DatosSuministroRegistrarSuministro datosSuministroRegistrarSuministro = null;
            datosSuministroRegistrarSuministro = delegateCatastro.registrarSuministroReclamo(numInscripcion, tipoDocumentoReclamo, numDocumentoReclamo, idTipoDocumentoTitular, numDocumentoTitular);
            respuesta.setData(JSONSerializer.toJSON(datosSuministroRegistrarSuministro).toString());
            respuesta.setId(TO_Respuesta.EXITO);

            respuesta.setMensaje("SE REGISTRÓ SUMINISTRO Nro " + datosSuministroRegistrarSuministro.getNumInscripcion() + ". " + datosSuministroRegistrarSuministro.getMensajeOpcional());

        } catch (ExceptionComercial ec) {
            respuesta.setId(TO_Respuesta.FRACASO);
            respuesta.setMensaje(ec.toString());
            verlog.info("registrarSuministroReclamo.htm --------- " + ec.getMessage(), ec);
        } catch (Exception ex) {
            respuesta.setId(TO_Respuesta.ERROR_EXCEPCION);
            respuesta.setMensaje(ex.toString());
            verlog.info(ex.toString(), ex);
        } finally {
            return JSONSerializer.toJSON(respuesta).toString();
        }
    }

    @RequestMapping(value = "obtenerZonasPorProvinciaDistritoSector.htm")
    public @ResponseBody
    String obtenerZonasPorProvinciaDistritoSector(HttpServletRequest request) {
        TO_Respuesta respuesta = new TO_Respuesta();
        try {
            int idProvincia = Integer.parseInt(request.getParameter("idProvincia"));
            int idDistrito = Integer.parseInt(request.getParameter("idDistrito"));
            int idSector = Integer.parseInt(request.getParameter("idSector"));
            List<TbZona> listaZona = servicioListas1.getListaZona();
            JSONArray array = new JSONArray();
            boolean todos = Util_Request.getBoolean(request, "todos");
            if (idProvincia != 0 && idDistrito != 0) {
                if (listaZona != null && !listaZona.isEmpty()) {
                    servicioFiltroListas.asignarAbreviaturaTipoZona(listaZona, servicioListas1.getListaTipoZonas());
                    array = JSONArray.fromObject(servicioFiltroListas.getZonas(listaZona, idProvincia, idDistrito));
                    if (todos) {
                        JSONObject object = new JSONObject();
                        object.put("id", "-1");
                        object.put("tipo", "SIN TIPO");
                        object.put("descripcion", "TODAS LAS ZONAS");
                        array.add(0, object);
                    }
                    respuesta.setId(TO_Respuesta.EXITO);
                    respuesta.setMensaje("");
                    respuesta.setData(JSONSerializer.toJSON(array).toString());
                } else {
                    respuesta.setId(TO_Respuesta.FRACASO);
                    respuesta.setMensaje("ZONAS NO ENCONTRADAS");
                }
            } else if (todos) {
                JSONObject object = new JSONObject();
                object.put("id", "0");
                object.put("tipo", "SIN TIPO");
                object.put("descripcion", "TODAS LAS ZONAS");
                array.add(object);
                respuesta.setId(TO_Respuesta.EXITO);
                respuesta.setMensaje("");
                respuesta.setData(JSONSerializer.toJSON(array).toString());
            }
        } catch (Exception ex) {
            respuesta.setId(TO_Respuesta.ERROR_EXCEPCION);
            respuesta.setMensaje(ex.toString());
            verlog.warn("obtenerZonasPorProvinciaDistrito.htm", ex);
        } finally {
            return JSONSerializer.toJSON(respuesta).toString();
        }
    }

    @RequestMapping(value = "buscarClienteRucEstablecimiento.htm")
    public @ResponseBody
    String buscarClienteRucEstablecimiento(ModelMap modelo, HttpServletRequest request) {
        TO_Respuesta rpta = new TO_Respuesta();
        try {
            Long numInscripcion = Util_Request.getLong(request, "numSuministro");
            TbSuministro suministro = delegateCatastro.consultarSuministro(numInscripcion);
            TbClienteRucEstablecimiento tbClienteRucEstablecimiento = delegateCatastro.buscarClienteRucEstablecimiento(numInscripcion);
            JSONObject obj = new JSONObject();
            obj.put("nombre", suministro.getNombreTitularSuministro());
            obj.put("habilitado", suministro.getHabilitado());
            obj.put("direccion", suministro.getDireccionPredio());
            obj.put("cod_catastral", suministro.getIdProvincia() + "." + suministro.getIdDistrito() + "." + suministro.getIdSector() + "." + suministro.getIdManzana() + "." + suministro.getLote() + "." + suministro.getSublote());
            List<TbCategoria> listaCategorias;
            List<TO_ObjetoTipo> listCategorias;
            listaCategorias = delegateCatastro.obtenerCategoriasDelSuministro(suministro.getNumInscripcion());
            listCategorias = Utiles_Convert_Entidad_TO.convierteCategoriaATO(listaCategorias);
            obj.put("listaCategorias", JSONSerializer.toJSON(listCategorias).toString());
            if (tbClienteRucEstablecimiento != null) {
                obj.put("idCorrClienteRucEstablecimiento", tbClienteRucEstablecimiento.getIdCorrClienteRucEstablecimiento());
                obj.put("numRuc", tbClienteRucEstablecimiento.getTbCliente().getTbClientePK().getIdCliente());
                obj.put("razonSocial", tbClienteRucEstablecimiento.getRazonSocial());
                rpta.setId(TO_Respuesta.EXITO);
                rpta.setMensaje("SE ENCONTRÓ ESTABLECIMIENTO DE SUMINISTRO Nro " + numInscripcion);
                rpta.setData(JSONSerializer.toJSON(obj).toString());
            } else {
                rpta.setId(TO_Respuesta.FRACASO);
                rpta.setMensaje("NO SE ENCONTRÓ ESTABLECIMIENTO ASOCIADO A SUMINISTRO Nro " + numInscripcion);
            }
        } catch (ExceptionComercial e) {
            rpta.setId(TO_Respuesta.FRACASO);
            rpta.setMensaje(e.toString());
        } catch (Exception e) {
            rpta.setId(TO_Respuesta.ERROR_EXCEPCION);
            rpta.setMensaje("EXCEPTION: " + e.toString());
            verlog.warn("buscarClienteRucEstablecimiento.htm --------", e);
        }
        return JSONSerializer.toJSON(rpta).toString();
    }

    @RequestMapping(value = "guardarClienteRucEstablecimiento.htm")
    public @ResponseBody
    String guardarClienteRucEstablecimiento(ModelMap modelo, HttpServletRequest request) {
        TO_Respuesta rpta = new TO_Respuesta();
        try {
            Long idCorrClienteRucEstablecimiento = Util_Request.getLong(request, "idCorrClienteRucEstablecimiento");
            Long numInscripcion = Util_Request.getLong(request, "numInscripcion");
            String razonSocial = Util_Request.getString(request, "razonSocial");
            delegateCatastro.guardarClienteRucEstablecimiento(numInscripcion, idCorrClienteRucEstablecimiento, razonSocial);
            JSONObject obj = new JSONObject();
            rpta.setId(TO_Respuesta.EXITO);
            rpta.setMensaje("SE CAMBIÓ ESTABLECIMIENTO CORRECTAMENTE");
            rpta.setData(JSONSerializer.toJSON(obj).toString());
        } catch (ExceptionComercial e) {
            rpta.setId(TO_Respuesta.FRACASO);
            rpta.setMensaje(e.toString());
        } catch (Exception e) {
            rpta.setId(TO_Respuesta.ERROR_EXCEPCION);
            rpta.setMensaje(e.toString());
            verlog.warn("guardarClienteRucEstablecimiento.htm --------", e);
        }
        return JSONSerializer.toJSON(rpta).toString();
    }

    @RequestMapping(value = "buscarFichasCatastralesSuministro.htm")
    public @ResponseBody
    String buscarFichasCatastralesSuministro(
            @RequestParam(required = false, defaultValue = "") Long numInscripcion) {
        TO_Respuesta rpta = new TO_Respuesta();
        try {
            TO_SuministroFichaCatastral tsfc = delegateCatastro.buscarFichasCatastralesSuministro(numInscripcion);
            rpta.setId(TO_Respuesta.EXITO);
            rpta.setMensaje("SE ENCONTR&Oacute; " + tsfc.getListFichas().size() + " FICHA(S) CATASTRAL(ES).");
            rpta.setData(JSONSerializer.toJSON(tsfc).toString());
        } catch (ExceptionComercial ec) {
            rpta.setId(TO_Respuesta.FRACASO);
            rpta.setMensaje(ec.getMessage());
        } catch (Exception ex) {
            rpta.setId(TO_Respuesta.ERROR_EXCEPCION);
            rpta.setMensaje(ex.getMessage());
        }
        return JSONSerializer.toJSON(rpta).toString();
    }

    @RequestMapping(value = "guardarFichaCatastral.htm")
    public @ResponseBody
    String guardarFichaCatastral(
            @RequestParam(required = false, defaultValue = "") String toFichaCatastral) {
        TO_Respuesta rpta = new TO_Respuesta();
        JSONObject jsono;
        try {
            TO_FichaCatastral toFicha;
            jsono = JSONObject.fromObject(toFichaCatastral);
            toFicha = (TO_FichaCatastral) JSONObject.toBean(jsono, getJsonConfigFichaCatastral());
            delegateCatastro.guardarFichaCatastral(toFicha);
            rpta.setId(TO_Respuesta.EXITO);
            rpta.setMensaje("SE REGISTR&Oacute; FICHA CATASTRAL SATISFACTORIAMENTE. FICHA N&deg; " + toFicha.getIdCorrFicha());
            rpta.setData(toFicha.getIdCorrFicha().toString());
        } catch (ExceptionComercial ec) {
            rpta.setId(TO_Respuesta.FRACASO);
            rpta.setMensaje(ec.getMessage());
        } catch (Exception ex) {
            rpta.setId(TO_Respuesta.ERROR_EXCEPCION);
            rpta.setMensaje("EXCEPTION : " + ex.getMessage());
            verlog.warn("guardarFichaCatastral.htm", ex);
        } finally {
            return JSONSerializer.toJSON(rpta).toString();
        }
    }

    private JsonConfig getJsonConfigFichaCatastral() {
        JsonConfig jsonConfig = new JsonConfig();
        jsonConfig.setRootClass(TO_FichaCatastral.class);
        Map<String, Class> classMap = new HashMap<String, Class>();
        classMap.put("toSuministro", TO_FichaCatastralSuministro.class);
        classMap.put("toPredio", TO_FichaCatastralPredio.class);
        classMap.put("toCliente", TO_FichaCatastralCliente.class);
        classMap.put("toMedidor", TO_Medidor.class);
        classMap.put("listUnidadesUso", TO_UnidadUso.class);
        jsonConfig.setClassMap(classMap);
        return jsonConfig;
    }

    @RequestMapping(value = "imprimirFichaCatastral.htm")
    public @ResponseBody
    String imprimirFichaCatastral(
            @RequestParam(required = false) Long idCorrFicha,
            HttpServletRequest req, HttpServletResponse res) {
        try {
            if (idCorrFicha != null) {
                Map parametros = new HashMap();
                parametros.put("id_corr_ficha", idCorrFicha);
                parametros.put("SUBREPORT_DIR", helper.Utiles_Recursos.getSUBREPORT_DIR());
                visualizarReporteWeb(parametros, "Rep_Cat_FichaCatastral", req, res, "FICHA CATASTRAL NUM. : " + idCorrFicha);
            }
        } catch (Exception ex) {
            verlog.error("Error imprimirFichaCatastral", ex);
        }
        return "#";
    }

    @RequestMapping(value = "buscarSuministro.htm")
    public @ResponseBody
    String buscarSuministro(ModelMap modelo, HttpServletRequest request) {
        TO_Respuesta rpta = new TO_Respuesta();
        try {
            Long numInscripcion = Util_Request.getLong(request, "numSuministro");
            TbSuministro suministro = delegateCatastro.consultarSuministro(numInscripcion);
            JSONObject obj = new JSONObject();
            obj.put("nombre", suministro.getNombreTitularSuministro());
            obj.put("habilitado", suministro.getHabilitado());
            obj.put("direccion", suministro.getDireccionPredio());
            obj.put("direccionReparto", suministro.getDireccionRepartoRecibo());
            obj.put("codCatastral", suministro.getIdProvincia() + "." + suministro.getIdDistrito() + "." + suministro.getIdSector() + "." + suministro.getIdManzana() + "." + suministro.getLote() + "." + suministro.getSublote());
            obj.put("idProvincia", suministro.getIdProvincia());
            obj.put("descProvincia", suministro.getTbPredio().getTbPredioDireccion().getTbZona().getTbDistrito().getTbProvincia().getDescripcionProvincia());
            obj.put("idDistrito", suministro.getIdDistrito());
            obj.put("descDistrito", suministro.getTbPredio().getTbPredioDireccion().getTbZona().getTbDistrito().getDescripcionDistrito());
            obj.put("numZona", suministro.getTbPredio().getTbPredioDireccion().getTbZona().getNumZona());
            obj.put("numVia", suministro.getTbPredio().getTbPredioDireccion().getTbVia().getNumVia());
            obj.put("manzana", suministro.getTbPredio().getTbPredioDireccion().getManzana());
            obj.put("lote", suministro.getTbPredio().getTbPredioDireccion().getLote());
            obj.put("numero", suministro.getTbPredio().getTbPredioDireccion().getNumero());
            obj.put("piso", suministro.getTbPredio().getTbPredioDireccion().getPiso());
            obj.put("departamento", suministro.getTbPredio().getTbPredioDireccion().getNroDepartamento());
            obj.put("referencia", suministro.getTbPredio().getTbPredioDireccion().getReferencia());
            List<TbCategoria> listaCategorias;
            List<TO_ObjetoTipo> listCategorias;
            listaCategorias = delegateCatastro.obtenerCategoriasDelSuministro(suministro.getNumInscripcion());
            listCategorias = Utiles_Convert_Entidad_TO.convierteCategoriaATO(listaCategorias);
            obj.put("listaCategorias", JSONSerializer.toJSON(listCategorias).toString());
            rpta.setData(JSONSerializer.toJSON(obj).toString());
            rpta.setId(TO_Respuesta.EXITO);
            rpta.setMensaje("SE ENCONTRÓ SUMINISTRO Nro " + numInscripcion + ", PROCEDA A ACTUALIZAR DIRECCIÓN DE REPARTO");
        } catch (ExceptionComercial e) {
            rpta.setId(TO_Respuesta.FRACASO);
            rpta.setMensaje(e.toString());
        } catch (Exception e) {
            rpta.setId(TO_Respuesta.ERROR_EXCEPCION);
            rpta.setMensaje("EXCEPTION: " + e.toString());
            verlog.warn("buscarSuministro.htm --------", e);
        }
        return JSONSerializer.toJSON(rpta).toString();
    }
    
    @RequestMapping(value = "guardarDireccionReparto.htm")
    public @ResponseBody
    String guardarDireccionReparto(ModelMap modelo, HttpServletRequest request) {
        TO_Respuesta rpta = new TO_Respuesta();
        try {
            Long numInscripcion = Util_Request.getLong(request, "numInscripcion");
            String direccionReparto = Util_Request.getString(request, "direccionReparto");
            delegateCatastro.guardarDireccionRepartoRecibo(numInscripcion, direccionReparto);
            JSONObject obj = new JSONObject();
            rpta.setId(TO_Respuesta.EXITO);
            rpta.setMensaje("SE CAMBIÓ DIRECCIÓN DE REPARTO DE RECIBO CORRECTAMENTE");
            rpta.setData(JSONSerializer.toJSON(obj).toString());
        } catch (ExceptionComercial e) {
            rpta.setId(TO_Respuesta.FRACASO);
            rpta.setMensaje(e.toString());
        } catch (Exception e) {
            rpta.setId(TO_Respuesta.ERROR_EXCEPCION);
            rpta.setMensaje(e.toString());
            verlog.warn("guardarDireccionReparto.htm --------", e);
        }
        return JSONSerializer.toJSON(rpta).toString();
    }
    
    @RequestMapping(value = "actualizarConexionesAgua.htm")
    public @ResponseBody
    String actualizarConexionesAgua(ModelMap modelo, HttpServletRequest request) {
        TO_Respuesta rpta = new TO_Respuesta();
        try {
            List<ConexionesAgua> lista = delegateCatastro.buscarConexionesAgua();
            JSONObject obj = new JSONObject();
            rpta.setId(TO_Respuesta.EXITO);
            rpta.setMensaje("OK");
            rpta.setData(JSONSerializer.toJSON(lista).toString());
        } catch (ExceptionComercial e) {
            rpta.setId(TO_Respuesta.FRACASO);
            rpta.setMensaje(e.toString());
        } catch (Exception e) {
            rpta.setId(TO_Respuesta.ERROR_EXCEPCION);
            rpta.setMensaje(e.toString());
            verlog.warn("actualizarConexionesAgua.htm --------", e);
        }
        return JSONSerializer.toJSON(rpta).toString();
    }
    
    @RequestMapping(value = "anularFichaCatastral.htm")
    public @ResponseBody
    String anularFichaCatastral(
            @RequestParam(required = false, defaultValue = "") Long idCorrFichaCatastral,
            @RequestParam(required = false, defaultValue = "") String motivoAnulacion) {
        TO_Respuesta rpta = new TO_Respuesta();
        try {
            delegateCatastro.anularFichaCatastral(idCorrFichaCatastral, motivoAnulacion);
            rpta.setId(TO_Respuesta.EXITO);
            rpta.setMensaje("SE ANULÓ FICHA CATASTRAL N&deg; " + idCorrFichaCatastral);
            rpta.setData("" + idCorrFichaCatastral);
        } catch (ExceptionComercial ec) {
            rpta.setId(TO_Respuesta.FRACASO);
            rpta.setMensaje(ec.getMessage());
        } catch (Exception ex) {
            rpta.setId(TO_Respuesta.ERROR_EXCEPCION);
            rpta.setMensaje("EXCEPTION : " + ex.getMessage());
            verlog.warn("anularFichaCatastral.htm", ex);
        } finally {
            return JSONSerializer.toJSON(rpta).toString();
        }
    }
    
    @RequestMapping(value = "registrarConsumo.htm")
    public @ResponseBody
    String registrarConsumo(ModelMap modelo, HttpServletRequest request) throws Exception {
        TO_Respuesta respuesta = new TO_Respuesta();
        String usuarioDni = "";
        Double igv=0.0;
        try {
            Long numInscripcion = Util_Request.getLong(request, "numInscripcion");
            Integer mes = Util_Request.getInt(request, "mes");
            Integer anio = Util_Request.getInt(request, "anio");
            Integer numTrabajadores=Util_Request.getInt(request, "numTrabajadores");
            Double consumoM3=Util_Request.getDouble(request, "consumoM3");
            Double importeAgua=Util_Request.getDouble(request, "importeAgua");
            Double importeDesague=Util_Request.getDouble(request, "importeDesague");
            Double cargoFjo=Util_Request.getDouble(request, "cargoFijo");
            String observacion=Util_Request.getString(request, "observacion");
            String idusuario = servicioUsuario.getDniUsuario();
            Date fechaRegistro = new Fecha().getDate();
            TbSuministro suministro = delegateCatastro.consultarSuministro(numInscripcion);
            String msje = null;
            igv=(importeAgua+importeDesague+cargoFjo)*0.18;
            TbConsumoEps consumo=new TbConsumoEps();
            consumo.setNumInscripcion(numInscripcion);
            consumo.setMes(mes);
            consumo.setAnio(anio);
            consumo.setNumTrabajadores(numTrabajadores);
            consumo.setIdProvincia(suministro.getIdProvincia());
            consumo.setIdDistrito(suministro.getIdDistrito());
            consumo.setConsumoM3(consumoM3);
            consumo.setImporteAgua(importeAgua);
            consumo.setImporteDesague(importeDesague);
            consumo.setCargoFijo(cargoFjo);
            consumo.setIgv(igv);
            consumo.setObservacion(observacion);
            consumo.setIdUsuario(idusuario);
            consumo.setFechaRegistro(fechaRegistro);
            delegateCatastro.registrarConsumoEps(consumo);
            msje = "SE REGISTRO SATISFACTORIAMENTE CONSUMO DE SUMINISTRO Nro: "+numInscripcion;
            respuesta.setId(TO_Respuesta.EXITO);
            respuesta.setMensaje(msje);
            respuesta.setData(numInscripcion+"");

        } catch (ConstraintViolationException ex) {
            respuesta.setId(TO_Respuesta.FRACASO);
            if("could not insert: [comercial.entity.TbConsumoEps]".equals(ex.getMessage())){
                respuesta.setMensaje("YA SE REGISTRO EL CONSUMO CON FECHA: "+Util_Request.getInt(request, "mes")+"/"+Util_Request.getInt(request, "anio")+" PARA SUMINISTRO Nro "+Util_Request.getLong(request, "numInscripcion"));
            }else{
                  respuesta.setMensaje("error al registrar");
            }
        } catch (Exception ex) {
            respuesta.setId(TO_Respuesta.ERROR_EXCEPCION);
            respuesta.setMensaje(ex.getMessage());
            verlog.warn("registrarConsumo.htm", ex);
            verlog.warn("registrarConsumo.htm", ((SQLException) ex).getNextException());
        }
        return JSONSerializer.toJSON(respuesta).toString();
      }
        
    @RequestMapping(value = "buscarTitularSuministro.htm")
    public @ResponseBody
    String buscarTitularSuministro(ModelMap modelo, HttpServletRequest request) throws Exception {
        String codigoSumi = request.getParameter("numInscri").toString().trim();
        TO_Respuesta respuesta = new TO_Respuesta();
        if (codigoSumi.length() > 0) {
            try {
                TO_AdministrarSuministro to_AdministrarSuministro = delegateCatastro.cargarListaSuministroUsuario(Long.parseLong(codigoSumi));
                if (to_AdministrarSuministro == null) {
                    respuesta.setMensaje("NO TIENE TITULAR ASIGNADO");
                } else {
                    respuesta.setMensaje("TITULAR ENCONTRADO");
                    respuesta.setId(TO_Respuesta.EXITO);
                    respuesta.setData(JSONSerializer.toJSON(to_AdministrarSuministro).toString());
                }
            } catch (ExceptionComercial ec) {
                respuesta.setId(TO_Respuesta.FRACASO);
                respuesta.setMensaje(ec.toString());
                verlog.warn("buscarTitularSuministro.htm --------- " + ec.getMessage(), ec);
            } catch (Exception ex) {
                respuesta.setMensaje("EXCEPCION: " + ex.toString());
                respuesta.setId(TO_Respuesta.ERROR_EXCEPCION);
            }
        }
        return JSONSerializer.toJSON(respuesta).toString();
    }
    
    @RequestMapping(value = "reemplazarTitularSuministro.htm")
    public @ResponseBody
    String reemplazarTitularSuministro(ModelMap modelo, HttpServletRequest request) {
        TO_Respuesta respuesta = new TO_Respuesta();
        TbSuministroTitular tbSuministroTitularBaja;
        TbSuministroTitular tbSuministroUsuarioNuevo;
        try {

            Long numInscripcion = Util_Request.getLong(request, "numInscri");
            Integer num_SuminUsuario = Util_Request.getInt(request,"numSumiUsu");
            String idTipoResponsable = Util_Request.getString(request, "idTipoResponsable");
            String idTipoDocu = Util_Request.getString(request, "idTipoDocu");
            String idCliente = Util_Request.getString(request, "idCliente");

            if (!(idTipoDocu.equals(Parametro.IdTipoDocumentoT_DNI.getVal()) || idTipoDocu.equals(Parametro.IdTipoDocumentoT_RUC.getVal()))) {
                throw new ExceptionAdministrarSuministro("TIPO DE DOCUMENTO DE NUEVO TITULAR DEBE SER DNI o RUC");
            }
            TbCliente propietario = null;
            TbCliente tbCliente = null;
            TbSuministro suministro = delegateCatastro.buscarSuministro_E(numInscripcion);
            String usuarioAlreadyAsignado = delegateCatastro.findSumiTitularByNumInscripcionIdCliente(String.valueOf(numInscripcion), idCliente.trim());
            if (usuarioAlreadyAsignado == null) {
                propietario = delegateCatastro.buscarPropietario(numInscripcion);
                if (propietario != null) {//Debe existir propietario
                    //Datos de Titular de Baja
                    tbSuministroTitularBaja = delegateCatastro.buscarSuministroUsuario(num_SuminUsuario);
                    tbSuministroTitularBaja.setFechaBaja(Calendar.getInstance().getTime());
                    tbSuministroTitularBaja.setHabilitado(false);
                    //Datos de Titular de Alta
                    tbCliente = delegateCatastro.buscarCliente(new TbClientePK(idTipoDocu, idCliente));
                    suministro.setDireccionTitularSuministro(tbCliente.getTbClienteDireccion().getDireccion());
                    suministro.setNombreTitularSuministro(tbCliente.getNombreCompleto());
                    tbSuministroUsuarioNuevo = new TbSuministroTitular();
                    tbSuministroUsuarioNuevo.setFechaAlta(Calendar.getInstance().getTime());
                    tbSuministroUsuarioNuevo.setHabilitado(true);
                    tbSuministroUsuarioNuevo.setIdProvincia(Util_Request.getInt(request, "idProvincia"));
                    tbSuministroUsuarioNuevo.setIdDistrito(Util_Request.getInt(request, "idDistrito"));
                    tbSuministroUsuarioNuevo.setIdTipoResponsableT(idTipoResponsable);
                    tbSuministroUsuarioNuevo.setTbCliente(tbCliente);
                    tbSuministroUsuarioNuevo.setTbSuministro(new TbSuministro(numInscripcion));
                    delegateCatastro.reemplazarTitularSuministro(tbSuministroTitularBaja, tbSuministroUsuarioNuevo, suministro);
                    respuesta.setMensaje("SE GUARDÓ SATISFACTORIAMENTE NUEVO TITULAR");
                    respuesta.setId(TO_Respuesta.EXITO);
                }
            } else {
                respuesta.setMensaje("EL USUARIO YA ESTA ASIGNADO A ESTE SUMINISTRO COMO " + usuarioAlreadyAsignado);
                respuesta.setId(TO_Respuesta.FRACASO);
            }
        } catch (ExceptionComercial ex) {
            respuesta.setMensaje(ex.toString());
            respuesta.setId(TO_Respuesta.FRACASO);
        } catch (Exception ex) {
            respuesta.setMensaje("EXCEPCION: " + ex.toString());
            respuesta.setId(TO_Respuesta.ERROR_EXCEPCION);
        }
        return JSONSerializer.toJSON(respuesta).toString();
    }  

    @RequestMapping(value = "buscarSuministroSubsidiado.htm")
    public @ResponseBody
    String buscarSuministroSubsidiado(ModelMap modelo, HttpServletRequest request) throws Exception {
        TO_Respuesta respuesta = new TO_Respuesta();
        String fechaVigencia = null;
        try {
            Long numInscripcion = Util_Request.getLong(request, "numInscripcion");
            TbSuministro suministro = delegateCatastro.consultarSuministro(numInscripcion);
            String msje = null;
            TbSuministroSubsidiado tbSuministroSubsidiado=new TbSuministroSubsidiado();
            TO_SuministroSubsidiado toSuministroSubsidiado=null;
            if(suministro!=null){
                tbSuministroSubsidiado=delegateCatastro.verificarSuministroSubsidiado(numInscripcion);
                toSuministroSubsidiado=new TO_SuministroSubsidiado();
                if(tbSuministroSubsidiado!=null){
                    SimpleDateFormat formatter = new SimpleDateFormat("dd/MM/yyyy");
                    fechaVigencia = formatter.format(tbSuministroSubsidiado.getFechaVigencia());
                    toSuministroSubsidiado.setIdCorrSuministroSubsidiado(tbSuministroSubsidiado.getIdCorrSuministroSubsidiado());
                    toSuministroSubsidiado.setSubsidioVigente(true);
                    toSuministroSubsidiado.setFechaVigencia(fechaVigencia);
                }
                toSuministroSubsidiado.setTitular(suministro.getNombreTitularSuministro());
                toSuministroSubsidiado.setDireccionPredio(suministro.getDireccionPredio());
            }
            respuesta.setData(JSONSerializer.toJSON(toSuministroSubsidiado).toString());
            respuesta.setId(TO_Respuesta.EXITO);
            respuesta.setMensaje("DATOS OBTENIDOS DEL SUMINISTRO Nro:"+numInscripcion);
        }catch (ExceptionComercial ex) {
            respuesta.setMensaje(ex.toString());
            respuesta.setId(TO_Respuesta.FRACASO);
        } catch (Exception ex) {
            respuesta.setMensaje("EXCEPCION: " + ex.toString());
            respuesta.setId(TO_Respuesta.ERROR_EXCEPCION);
        }
        return JSONSerializer.toJSON(respuesta).toString();
      }
    
    
    @RequestMapping(value = "registrarSuministroSubsidiado.htm")
    public @ResponseBody
    String registrarSuministroSubsidiado(ModelMap modelo, HttpServletRequest request) throws Exception {
        TO_Respuesta respuesta = new TO_Respuesta();
        String usuarioDni = "";
        try {
            Long idCorrSuministroSubsidiado=Util_Request.getLong(request, "idCorrSuministroSubsidiado");
            Long numInscripcion = Util_Request.getLong(request, "numInscripcion");
            Date fechaVigencia = Util_Request.getDate(request, "fechaVigencia");
            Boolean subsidioVigente=Util_Request.getBoolean(request, "subsidioVigente");
            Boolean isUpdate = Util_Request.getBoolean(request, "isUpdate");
            String idusuario = servicioUsuario.getDniUsuario();
            Date fechaRegistro = new Fecha().getDate();
            TbSuministro suministro = delegateCatastro.consultarSuministro(numInscripcion);
            String msje = null;
            TbSuministroSubsidiado tbSuministroSubsidiado=new TbSuministroSubsidiado();
            if(isUpdate)tbSuministroSubsidiado.setIdCorrSuministroSubsidiado(idCorrSuministroSubsidiado);
            tbSuministroSubsidiado.setTbSuministro(suministro);
            tbSuministroSubsidiado.setSubsidioVigente(subsidioVigente);
            tbSuministroSubsidiado.setFechaVigencia(fechaVigencia);
            tbSuministroSubsidiado.setIdUsuarioRegistro(idusuario);
            tbSuministroSubsidiado.setFechaRegistro(fechaRegistro);
            
            delegateCatastro.registrarSuministroSubsidiado(tbSuministroSubsidiado,isUpdate);
            respuesta.setData(tbSuministroSubsidiado.getIdCorrSuministroSubsidiado()+"");
            respuesta.setId(TO_Respuesta.EXITO);
            respuesta.setMensaje("SE "+(isUpdate?"ACTUALIZO":"REGISTRO")+" SATISFACTORIAMENTE SUMINISTRO SUBSIDIADO Nro: "+tbSuministroSubsidiado.getIdCorrSuministroSubsidiado());
        }catch (ExceptionComercial ex) {
            respuesta.setMensaje(ex.toString());
            respuesta.setId(TO_Respuesta.FRACASO);
        } catch (Exception ex) {
            respuesta.setMensaje("EXCEPCION: " + ex.toString());
            respuesta.setId(TO_Respuesta.ERROR_EXCEPCION);
        }
        return JSONSerializer.toJSON(respuesta).toString();
      }
      
    @RequestMapping(value = "anularSuministroSubsidiado.htm")
    public @ResponseBody
    String anularSuministroSubsidiado(ModelMap modelo, HttpServletRequest request) throws Exception {
        TO_Respuesta respuesta = new TO_Respuesta();
        try {
            Long idCorrSuministroSubsidiado=Util_Request.getLong(request, "numSuministroSubsidiado");
            String observacion=Util_Request.getString(request, "observacion");
            Long numInscripcion = Util_Request.getLong(request, "numInscripcion");
         //   String fechaRegistroSS = Util_Request.getString(request, "fechaRegistroSS");
            String idusuario = servicioUsuario.getDniUsuario();
            Date fechaRegistro = new Fecha().getDate();
            String msje = null;
            TbSuministro suministro = delegateCatastro.consultarSuministro(numInscripcion);
            TO_SuministroSubsidiado toSuministroSubsidiado = new TO_SuministroSubsidiado();
            toSuministroSubsidiado.setIdCorrSuministroSubsidiado(idCorrSuministroSubsidiado);
            toSuministroSubsidiado.setTbSuministro(suministro);
            toSuministroSubsidiado.setSubsidioVigente(false);
            toSuministroSubsidiado.setFechaBajaSubsidio(fechaRegistro);
            toSuministroSubsidiado.setIdUsuarioRegistroBaja(idusuario);
            toSuministroSubsidiado.setMotivoBajaSubsidio(observacion);
            delegateCatastro.anularSuministroSubsidiado(toSuministroSubsidiado);
            respuesta.setData(toSuministroSubsidiado.getIdCorrSuministroSubsidiado()+"");
            respuesta.setId(TO_Respuesta.EXITO);
            respuesta.setMensaje("SE ANULO SATISFACTORIAMENTE SUMINISTRO SUBSIDIADO Nro: "+toSuministroSubsidiado.getIdCorrSuministroSubsidiado());
        }catch (ExceptionComercial ex) {
            respuesta.setMensaje(ex.toString());
            respuesta.setId(TO_Respuesta.FRACASO);
        } catch (Exception ex) {
            respuesta.setMensaje("EXCEPCION: " + ex.toString());
            respuesta.setId(TO_Respuesta.ERROR_EXCEPCION);
        }
        return JSONSerializer.toJSON(respuesta).toString();
      }
    
    @RequestMapping(value = "obtenerSectoresComercialesPorProvinciaDistritoCiclo.htm")
    public @ResponseBody
    String obtenerSectoresComercialesPorProvinciaDistritoCiclo(ModelMap modelo, HttpServletRequest request) throws Exception {
        int idProvincia = Util_Request.getInt(request, "idProvincia");
        int idDistrito = Util_Request.getInt(request, "idDistrito");
        int idCiclo = Util_Request.getInt(request, "idCiclo");
        JSONArray jsona = new JSONArray();
        List<BeanSectoresComerciales> tbds = delegateCatastro.buscarSectoresComerciales(idProvincia, idDistrito, idCiclo);
        if (tbds != null && !tbds.isEmpty()) {
            for (BeanSectoresComerciales tbd : tbds) {
                JSONObject jsono2 = new JSONObject();
                jsono2.put("id", tbd.getBeanSectoresComercialesPK().getIdSectorComercial());
                jsono2.put("descripcion", tbd.getDescripcionSector());
                jsona.add(jsono2);
            }
        }
        return JSONSerializer.toJSON(jsona).toString();
    }
    
    @RequestMapping(value = "guardarClienteEmpadronado.htm")
    public @ResponseBody
    String guardarClienteEmpadronado(HttpServletRequest request) {
        boolean estCliente;
        TO_Respuesta respuesta = new TO_Respuesta();
        try {
            Long numInscripion = Util_Request.getLong(request, "numInscripion");
            String idTipoActividadNoDomesticaT = Util_Request.getString(request, "idTipoActividadNoDomesticaT");
            String nombreActividadNoDomestica = Util_Request.getString(request, "nombreActividadNoDomestica");
            JSONObject jsonDatosEmpadronamientoCliente = JSONObject.fromObject(request.getParameter("datosEmpadronamientoCliente"));
            DatosEmpadronamientoCliente datosEmpadronamientoCliente = (DatosEmpadronamientoCliente) JSONObject.toBean(jsonDatosEmpadronamientoCliente, DatosEmpadronamientoCliente.class);
                                    
            Boolean isNuevo;
            TbCliente tbCliente;
            TbCliente tbClienteAux = delegateCatastro.buscarCliente(new TbClientePK(datosEmpadronamientoCliente.getIdTipoDocumentoT(), datosEmpadronamientoCliente.getIdCliente()));
            TbClienteDireccion tbClienteDireccion;
            TbSuministro tbSuministro = delegateCatastro.buscarSuministro(numInscripion, true);
            tbSuministro.setIdTipoActividadNoDomesticaT(idTipoActividadNoDomesticaT);
            tbSuministro.setNombreActividadNoDomestica(nombreActividadNoDomestica);
            
            if ( tbClienteAux == null) {
                isNuevo = Boolean.TRUE;
                tbCliente = new TbCliente(new TbClientePK(datosEmpadronamientoCliente.getIdTipoDocumentoT(), datosEmpadronamientoCliente.getIdCliente()));
                tbCliente.setIdOrgienRegistroClienteT(Parametro.idOrigenRegistroClienteT_OFICINA_VIRTUAL_EMPADRONAMIENTO_UND.getVal());
                tbCliente.setFlagActualizadoPorOv(Boolean.FALSE);
                tbClienteDireccion = new TbClienteDireccion();
                
                TbPredio tbPredio = delegateCatastro.buscarPredio(tbSuministro.getTbPredio().getNumPredio());
                TbPredioDireccion tbPredioDireccion = tbPredio.getTbPredioDireccion();
                
                tbClienteDireccion.setIdProvincia(tbPredioDireccion.getIdProvincia());
                tbClienteDireccion.setIdDistrito(tbPredioDireccion.getIdDistrito());
                tbClienteDireccion.setNumZona(tbPredioDireccion.getTbZona().getNumZona());
                tbClienteDireccion.setNumVia(tbPredioDireccion.getTbVia().getNumVia());
                tbClienteDireccion.setNroMunicipal(tbPredioDireccion.getNumero());
                tbClienteDireccion.setLote(tbPredioDireccion.getLote());
                tbClienteDireccion.setManzana(tbPredioDireccion.getManzana());
                tbClienteDireccion.setNroDepartamento(tbPredioDireccion.getNroDepartamento());
                tbClienteDireccion.setDireccion(tbPredio.getDireccionPredioConjunta());
                tbClienteDireccion.setReferencia(tbPredioDireccion.getReferencia());
            } else {
                isNuevo = Boolean.FALSE;
                tbCliente = tbClienteAux; 
                tbClienteDireccion = tbCliente.getTbClienteDireccion();
//                tbCliente.setFechaActualizacion(Calendar.getInstance().getTime());
                tbCliente.setFlagActualizadoPorOv(Boolean.TRUE);
            }

            tbCliente.setIdTipoClienteEmpadronadoT(datosEmpadronamientoCliente.getIdTipoClienteEmpadronadoT());
            tbCliente.setDigitoVerificadorDni(datosEmpadronamientoCliente.getDigitoVerificadorDni());
            tbCliente.setNombreCliente(datosEmpadronamientoCliente.getNombreCliente());
            tbCliente.setApellidoPaterno(datosEmpadronamientoCliente.getApellidoPaterno());
            tbCliente.setApellidoMaterno(datosEmpadronamientoCliente.getApellidoMaterno());            
            tbCliente.setIdTipoFiliacionT(datosEmpadronamientoCliente.getIdTipoFiliacionT());
            tbCliente.setFiliacionOtro(datosEmpadronamientoCliente.getFiliacionOtro());
            tbCliente.setCelularCliente(datosEmpadronamientoCliente.getCelularCliente());
            tbCliente.setCelularCliente(datosEmpadronamientoCliente.getCelularCliente());            
            tbCliente.setWhatsappCliente(datosEmpadronamientoCliente.getWhatsappCliente());                                    
            tbCliente.setEmailCliente(datosEmpadronamientoCliente.getEmailCliente());
            
            if (isNuevo) estCliente = delegateCatastro.registrarCliente(tbCliente, tbClienteDireccion, tbSuministro);
            else estCliente = delegateCatastro.actualizarCliente(tbCliente, tbClienteDireccion, tbSuministro);
            
            if (estCliente) {                                
                String emailZonal = servicioUsuario.getEmailZonal(tbSuministro.getIdProvincia(), tbSuministro.getIdDistrito());                                        
                System.out.println("emailZonal_SISGECO: " + emailZonal);
                respuesta.setId(TO_Respuesta.EXITO);
                respuesta.setData("" + emailZonal + "," + servicioParametros.getParametro("EMAIL_RESPONSABLE_VMA_PARA_UND"));
                respuesta.setMensaje("SE REGISTRO SATISFACTORIAMENTE");
            } else {
                respuesta.setId(TO_Respuesta.FRACASO);
                respuesta.setMensaje("NO SE PUEDO REGISTRAR");
            }
        } catch (Exception e) {
            System.out.println("========== EXCEPTION " + e.toString());
            respuesta.setId(TO_Respuesta.ERROR_EXCEPCION);
            respuesta.setMensaje("EXCEPCI&Oacute;N: " + e.toString());
        } finally {
            return JSONSerializer.toJSON(respuesta).toString();
        }
    }    
}
