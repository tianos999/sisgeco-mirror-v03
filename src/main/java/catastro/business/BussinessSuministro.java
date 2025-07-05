/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package catastro.business;

import alertas.dao.AdministrarAlertasDAO;
import cas.dao.ConsultaCASDAOLocal;
import catastro.dao.ActualizarDatosCatastralesDAOLocal;
import catastro.dao.AdministrarConexionDAOLocal;
import catastro.dao.AdministrarFactibilidadDAOLocal;
import catastro.dao.AdministrarPredioDAOLocal;
import catastro.dao.AdministrarSuministroDAOLocal;
import catastro.dao.AdministrarTablasDAOLocal;
import catastro.dao.BeanBindingCatastroDAOLocal;
import catastro.dao.ConsultaTipoCatastroDAOLocal;
import catastro.recurso.ObjetoRSMP;
import catastro.recurso.ObjetoRSUF;
import catastro.recurso.ObjetoRegistrarPredio;
import catastro.recurso.ObjetoRegistrarSuministro;
import catastro.recurso.ObjetoRptaCambioCodigoCatastralMasivo;
import catastro.recurso.RespuestaRegistrarSuministro;
import cobranza.bussiness.AdministrarProgramaCortesBusiness;
import comercial.dao.entity.TbProgramaCorteDetalleFacadeLocal;
import comercial.dao.entity.TbReclamoFacadeLocal;
import comercial.dao.entity.TbRecursoReconsideracionFacadeLocal;
import comercial.dao.entity.TbSolicitudAplicacionFacadeLocal;
import comercial.entity.TbAmbitoTarifarioCategoriaVolumenesAsignados;
import comercial.entity.TbCargosSuministro;
import comercial.entity.TbCategoria;
import comercial.entity.TbCiclo;
import comercial.entity.TbCicloPK;
import comercial.entity.TbCiiu;
import comercial.entity.TbCliente;
import comercial.entity.TbClienteDireccion;
import comercial.entity.TbClienteMedidorHistorico;
import comercial.entity.TbClientePK;
import comercial.entity.TbClienteRucEstablecimiento;
import comercial.entity.TbComportamientoComercial;
import comercial.entity.TbConexionAgua;
import comercial.entity.TbConexionDesague;
import comercial.entity.TbConsumoEps;
import comercial.entity.TbContratoSuministro;
import comercial.entity.TbContratoSuministroPendiente;
import comercial.entity.TbCronogramaFacturacion;
import comercial.entity.TbCronogramaFacturacionPK;
import comercial.entity.TbCuentaCorrienteDetalle;
import comercial.entity.TbDesagueIndustrialFacturado;
import comercial.entity.TbDesagueIndustrialInspeccion;
import comercial.entity.TbDesagueIndustrialInspeccionAnexo02;
import comercial.entity.TbDesagueIndustrialRangos;
import comercial.entity.TbDetalleClienteMedidorHistorico;
import comercial.entity.TbDistrito;
import comercial.entity.TbDocumentosEscaneados;
import comercial.entity.TbEncuestador;
import comercial.entity.TbEncuestadorPK;
import comercial.entity.TbFactibilidad;
import comercial.entity.TbFichaCatastral;
import comercial.entity.TbFichaCatastralCliente;
import comercial.entity.TbFichaCatastralConexionAgua;
import comercial.entity.TbFichaCatastralConexionDesague;
import comercial.entity.TbFichaCatastralCroquis;
import comercial.entity.TbFichaCatastralMedidor;
import comercial.entity.TbFichaCatastralPredio;
import comercial.entity.TbFichaCatastralPredioDireccion;
import comercial.entity.TbFichaCatastralSuministro;
import comercial.entity.TbFichaCatastralUnidadUso;
import comercial.entity.TbIncidenciaOperacional;
import comercial.entity.TbManzana;
import comercial.entity.TbManzanaPK;
import comercial.entity.TbMedidor;
import comercial.entity.TbNegociacion;
import comercial.entity.TbNota;
import comercial.entity.TbObjetoTipo;
import comercial.entity.TbOficioRpta;
import comercial.entity.TbPeriodo;
import comercial.entity.TbPredio;
import comercial.entity.TbPredioComplementario;
import comercial.entity.TbPredioDireccion;
import comercial.entity.TbPredioTitular;
import comercial.entity.TbProgramaCorteDetalle;
import comercial.entity.TbProvincia;
import comercial.entity.TbReciboColateral;
import comercial.entity.TbReciboFacturacion;
import comercial.entity.TbReclamo;
import comercial.entity.TbReclamoDetalleRecibos;
import comercial.entity.TbReclamoSolicitante;
import comercial.entity.TbRecuperoDirecto;
import comercial.entity.TbRecuperoDirectoHecho;
import comercial.entity.TbRecursoReconsideracion;
import comercial.entity.TbRutaLectura;
import comercial.entity.TbRutaReparto;
import comercial.entity.TbSectorAgua;
import comercial.entity.TbSectorAguaPK;
import comercial.entity.TbSectorDesague;
import comercial.entity.TbSectorDesaguePK;
import comercial.entity.TbSecuenciaLectura;
import comercial.entity.TbSecuenciaReparto;
import comercial.entity.TbSecuenciaRepartoPK;
import comercial.entity.TbSeguimientoSolicitudServicio;
import comercial.entity.TbServicio;
import comercial.entity.TbSolicitudAplicacion;
import comercial.entity.TbSolicitudClienteRucEstablecimiento;
import comercial.entity.TbSolicitudDatosComplementarios;
import comercial.entity.TbSolicitudServicio;
import comercial.entity.TbSolicitudServiciosSolicitados;
import comercial.entity.TbSuministro;
import comercial.entity.TbSuministroSubsidiado;
import comercial.entity.TbSuministroTitular;
import comercial.entity.TbSupervisorEncuesta;
import comercial.entity.TbSupervisorEncuestaPK;
import comercial.entity.TbSustentoCambio;
import comercial.entity.TbTipoReclamoProblema;
import comercial.entity.TbUnidadUso;
import comercial.entity.TbUnidadUsoCliente;
import comercial.entity.TbUnidadUsoHistorico;
import comercial.entity.TbUnidadUsoNombreComercial;
import comercial.entity.TbUsuarioPotencialUnd;
import comercial.entity.TbVia;
import comercial.entity.TbZona;
import comercial.helper.Parametro;
import comercial.helper.Sesion;
import controlmedidores.dao.AdministrarMedidorDAOLocal;
import controlmedidores.dao.BeanBindingDAOLocal;
import controlmedidores.dao.MantenimientoTablasTipoDAO;
import exceptions.ExcepcionSolicitudByContrato;
import exceptions.ExceptionAdministrarPredio;
import exceptions.ExceptionAdministrarSolicitudes;
import exceptions.ExceptionAdministrarSuministro;
import exceptions.ExceptionComercial;
import exceptions.ExceptionReclamos;
import exceptions.ExceptionUsuario;
import facturacion.dao.ProgramaFacturacionDAOLocal;
import helper.Fecha;
import helper.Funciones;
import helper.ImporteDetalle;
import helper.ImporteIGVMontoTotal;
import helper.OrdenaListas;
import helper.Utiles_Convert_Entidad_TO;
import helperWeb.HelperCadenas;
import helperWeb.NombreTabla;
import java.math.BigDecimal;
import java.math.BigInteger;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Collection;
import java.util.Collections;
import java.util.Comparator;
import java.util.Date;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import mac.dao.AdministrarContratoDAOLocal;
import mac.dao.AdministrarSolicitudesDAOLocal;
import mac.dao.ConsultaMACDAOLocal;
import medicion.dao.AdministrarPadronLecturasDAOLocal;
import net.sf.json.JSONArray;
import net.sf.json.JSONObject;
import net.sf.json.JSONSerializer;
import org.hibernate.Query;
import org.hibernate.Session;
import org.hibernate.Transaction;
import org.hibernate.criterion.Expression;
import org.hibernate.criterion.Restrictions;
import org.hibernate.transform.Transformers;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetails;
import otass.pojo.TO_FichaCatastralListas_Otass;
import pojo.CargosSuministro;
import pojo.Ciclo;
import pojo.DataUsuariosEmpresa;
import pojo.DatosReclamoRegistrarSuministro;
import pojo.DatosSuministroRegistrarSuministro;
import pojo.SolicitudSuministro;
import pojo.Suministro;
import pojo.SuministroConexiones;
import pojo.SuministroPadreConHIjos;
import pojo.SuministroSecuenciaRutasLecturas;
import pojo.SuministroUnidadesUso;
import pojo.TableBeanBinding_BuscarPredioPorNumInscripcion;
import pojo.TableBeanBinding_Cliente;
import pojo.TableBeanBinding_ClienteDireccion;
import pojo.TableBeanBinding_ConexionAgua;
import pojo.TableBeanBinding_ConexionDesague;
import pojo.TableBeanBinding_DetalleClienteMedidor;
import pojo.TableBeanBinding_ImpedimentosPermanentesSuministro;
import pojo.TableBeanBinding_Predio;
import pojo.TableBeanBinding_PredioComplementario;
import pojo.TableBeanBinding_PredioDireccion;
import pojo.TableBeanBinding_PredioTitular;
import pojo.TableBeanBinding_SecuenciaReparto;
import pojo.TableBeanBinding_SuministroTitular;
import pojo.ca_Suministros_Secuenciar_x_Grupo;
import pojo.ca_TableBeanBinding_BuscarSolicitud_Fact;
import pojo.ca_TableBeanBinding_CambioCodCat;
import pojo.ca_TableBeanBinding_Suministros_Hijos;
import pojo.ca_TableBeanBinding_Suministros_x_CodCastastral;
import pojo.ca_TableBeanBinding_UnidadUso_Suministro;
import pojo.ca_TableBinding_SuministroPorPredio;
import pojo.mac_TableBeanBinding_Consulta_Cuenta_Corriente_Cabecera;
import pojo.med_TableBeanBinding_HistoricoConsumoPeriodo;
import recaudacion.dao.AdministrarPagosLocal;
import recaudacion.dao.BeanBindingRecaudacionDAOLocal;
import seguridad.pojo.se_TableBeanBinding_UsuariosPorSistema;
import seguridad.servicios.ServicioUsuario;
import servicio.Listas;
import servicio.ServicioDescObjetoTipo;
import servicio.ServicioListas;
import sisgeco.seguridad.delegate.SeguridadDelegate;
import sisgeco.seguridad.entity.TbUsuario;
import to.TO_AdmUnidUsoSuministro;
import to.TO_AdministrarSuministro;
import to.TO_Cliente;
import to.TO_Cliente_Problema_Web;
import to.TO_ConexionAgua;
import to.TO_ConexionDesague;
import to.TO_DatosGuardarSuministro;
import to.TO_DatosRegSum;
import to.TO_DatosSuministro;
import to.TO_Direccion;
import to.TO_Factibilidad;
import to.TO_FactibilidadUnidUso;
import to.TO_Factor_ajuste;
import to.TO_FichaCatastral;
import to.TO_FichaCatastralCliente;
import to.TO_FichaCatastralPredio;
import to.TO_FichaCatastralSuministro;
import to.TO_Medidor;
import to.TO_ObjetoTipo;
import to.TO_Predio;
import to.TO_PredioBeanBinding;
import to.TO_PredioDireccion;
import to.TO_PromedioSuministro;
import to.TO_SecuenciarSuministro_x_Grupo;
import pojo.DataSuministroFactibilidad;
import pojo.ParametrosFormularioOficinaVirtual;
import pojo.TableBeanBinding_SuministroDireccion;
import seguridad.servicios.servicioListasFiltrarZonal;
import servicio.ServicioParametros;
import to.TO_Consulta;
import to.TO_FichaCatastral_Listas;
import to.TO_Provincia;
import to.TO_SuministroCiclos;
import to.TO_SuministroCorte;
import to.TO_SuministroFichaCatastral;
import to.TO_SuministroGrupo;
import to.TO_SuministroHeader;
import to.TO_SuministroHijo;
import to.TO_SuministroSubsidiado;
import to.TO_TableBeanBinding_SumiUsuario;
import to.TO_TableBeanBinding_UnidadUso;
import to.TO_UnidadUso;
import to.TO_UsuarioPotencialUnd;

/**
 *
 * @author cesar
 */
public class BussinessSuministro implements BussinessSuministroLocal {

    private AdministrarSuministroDAOLocal administrarSuministroDAOLocal;
    private BeanBindingCatastroDAOLocal beanBindingCatastroDAOLocal;
    private ActualizarDatosCatastralesDAOLocal actualizarDatosCatastralesDAOLocal;
    private AdministrarConexionDAOLocal administrarConexionDAOLocal;
    private ConsultaTipoCatastroDAOLocal consultaTipoCatastroDAOLocal;
    private AdministrarTablasDAOLocal administrarClienteDAOLocal;
    private ConsultaMACDAOLocal consultaMACDAOLocal;
    private AdministrarPredioDAOLocal administrarPredioDAOLocal;
    private AdministrarContratoDAOLocal administrarContratoDAOLocal;
    private AdministrarSolicitudesDAOLocal administrarSolicitudesDAOLocal;
    private AdministrarFactibilidadDAOLocal administrarFactibilidadDAOLocal;
    @Autowired
    private ProgramaFacturacionDAOLocal programaFacturacionDAOLocal;
    @Autowired
    private ServicioDescObjetoTipo myServicioDescObjetoTipo;
    @Autowired
    private ServicioUsuario servicioUsuario;
    @Autowired
    private ServicioListas servicioListas;
    @Autowired
    private MantenimientoTablasTipoDAO mantenimientoTablasTipoDAO;
    @Autowired
    private AdministrarPadronLecturasDAOLocal administrarPadronLecturasDAOLocal;
    @Autowired
    private Listas listas;
    @Autowired
    private AdministrarTablasDAOLocal administrarTablasDAOLocal;
    @Autowired
    private AdministrarAlertasDAO administrarAlertasDAO;
    @Autowired
    private BeanBindingDAOLocal beanBindingDAOLocal;
    @Autowired
    private AdministrarPagosLocal administrarPagosLocal;
    @Autowired
    private SeguridadDelegate seguridadDelegate;
    @Autowired
    private TbProgramaCorteDetalleFacadeLocal tbProgramaCorteDetalleFacadeLocal;
    @Autowired
    private AdministrarProgramaCortesBusiness administrarProgramaCortesBusiness;
    @Autowired
    private TbReclamoFacadeLocal tbReclamoFacadeLocal;
    @Autowired
    private TbRecursoReconsideracionFacadeLocal tbRecursoReconsideracionFacadeLocal;
    @Autowired
    private TbSolicitudAplicacionFacadeLocal tbSolicitudAplicacionFacadeLocal;
    @Autowired
    private AdministrarMedidorDAOLocal administrarMedidorDAOLocal;
    @Autowired
    private BeanBindingRecaudacionDAOLocal beanBindingRecaudacionDAOLocal;
    @Autowired
    private ConsultaCASDAOLocal consultaCASDAOLocal;
    @Autowired
    private ServicioParametros servicioParametros;
    @Autowired
    private servicioListasFiltrarZonal servicioListasFiltrarZonal;
    
    private static Logger verlog = LoggerFactory.getLogger(BussinessSuministro.class);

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

    public AdministrarContratoDAOLocal getAdministrarContratoDAOLocal() {
        return administrarContratoDAOLocal;
    }

    public void setAdministrarContratoDAOLocal(AdministrarContratoDAOLocal administrarContratoDAOLocal) {
        this.administrarContratoDAOLocal = administrarContratoDAOLocal;
    }

    public AdministrarConexionDAOLocal getAdministrarConexionDAOLocal() {
        return administrarConexionDAOLocal;
    }

    public void setAdministrarConexionDAOLocal(AdministrarConexionDAOLocal administrarConexionDAOLocal) {
        this.administrarConexionDAOLocal = administrarConexionDAOLocal;
    }

    public AdministrarPredioDAOLocal getAdministrarPredioDAOLocal() {
        return administrarPredioDAOLocal;
    }

    public void setAdministrarPredioDAOLocal(AdministrarPredioDAOLocal administrarPredioDAOLocal) {
        this.administrarPredioDAOLocal = administrarPredioDAOLocal;
    }

    public AdministrarSuministroDAOLocal getAdministrarSuministroDAOLocal() {
        return administrarSuministroDAOLocal;
    }

    public void setAdministrarSuministroDAOLocal(AdministrarSuministroDAOLocal administrarSuministroDAOLocal) {
        this.administrarSuministroDAOLocal = administrarSuministroDAOLocal;
    }

    public BeanBindingCatastroDAOLocal getBeanBindingCatastroDAOLocal() {
        return beanBindingCatastroDAOLocal;
    }

    public void setBeanBindingCatastroDAOLocal(BeanBindingCatastroDAOLocal beanBindingCatastroDAOLocal) {
        this.beanBindingCatastroDAOLocal = beanBindingCatastroDAOLocal;
    }

    public ActualizarDatosCatastralesDAOLocal getActualizarDatosCatastralesDAOLocal() {
        return actualizarDatosCatastralesDAOLocal;
    }

    public void setActualizarDatosCatastralesDAOLocal(ActualizarDatosCatastralesDAOLocal actualizarDatosCatastralesDAOLocal) {
        this.actualizarDatosCatastralesDAOLocal = actualizarDatosCatastralesDAOLocal;
    }

    public ConsultaTipoCatastroDAOLocal getConsultaTipoCatastroDAOLocal() {
        return consultaTipoCatastroDAOLocal;
    }

    public void setAdministrarClienteDAOLocal(AdministrarTablasDAOLocal administrarClienteDAOLocal) {
        this.administrarClienteDAOLocal = administrarClienteDAOLocal;
    }

    public AdministrarTablasDAOLocal getAdministrarClienteDAOLocal() {
        return administrarClienteDAOLocal;
    }

    public void setConsultaTipoCatastroDAOLocal(ConsultaTipoCatastroDAOLocal consultaTipoCatastroDAOLocal) {
        this.consultaTipoCatastroDAOLocal = consultaTipoCatastroDAOLocal;
    }

    public ConsultaMACDAOLocal getConsultaMACDAOLocal() {
        return consultaMACDAOLocal;
    }

    public void setConsultaMACDAOLocal(ConsultaMACDAOLocal consultaMACDAOLocal) {
        this.consultaMACDAOLocal = consultaMACDAOLocal;
    }

    private TbPredio obtenerTbPredioPorNumContrato(Session sesion, Integer numContrato) {
        TbPredio tbPredio = null;
        Long numPredio = administrarPredioDAOLocal.buscarNumPredioPorNumContrato(sesion, numContrato);
        tbPredio = administrarPredioDAOLocal.buscarPredio_E(sesion, numPredio);
        return tbPredio;
    }

    private TbCliente convertirTbPredioTitularYTbClienteDireccionATbCliente(TbClienteDireccion tbClienteDireccion, TbPredioTitular tbPredioTitular) {
        TbCliente tbCliente = new TbCliente();
        TbClientePK tbClientePK = new TbClientePK(tbPredioTitular.getIdTipoDocumentoT(), tbPredioTitular.getIdCliente());
        tbCliente.setNombreCliente(tbPredioTitular.getNombre());
        tbCliente.setApellidoPaterno(tbPredioTitular.getApellidoPaterno());
        tbCliente.setApellidoMaterno(tbPredioTitular.getApellidoMaterno());
        tbCliente.setFlagDescuentoPlanilla(Boolean.FALSE);
        tbCliente.setRecibirEnCorreo(Boolean.FALSE);
        tbCliente.setTbClientePK(tbClientePK);
        tbCliente.setTbClienteDireccion(tbClienteDireccion);
        return tbCliente;
    }

    @Override
    public RespuestaRegistrarSuministro registrarSuministroMP(ObjetoRSMP objetoRSMP) throws RuntimeException {
        Session sesion = null;
        RespuestaRegistrarSuministro registrarSuministro = null;
        try {
            TbPredio tbPredio;
            TbCliente tbCliente;
            TbSuministroTitular tbSuministroTitular;
            TbSuministro tbSuministro;
            TbClienteDireccion tbClienteDireccion;
            TbConexionAgua tbConexionAgua;
            TbConexionDesague tbConexionDesague;
            TbPredioTitular tbPredioTitular;
            TbSolicitudServicio tbSolicitudServicio;
            boolean solicitudServ;
            Integer numContrato = objetoRSMP.getNumContrato();

            sesion = Sesion.getSesionComercial();

            tbClienteDireccion = objetoRSMP.getTbClienteDireccion();
            solicitudServ = objetoRSMP.isSolicitudServ();
            tbPredio = obtenerTbPredioPorNumContrato(sesion, numContrato);
            tbPredioTitular = tbPredio.getTbPredioTitular();
            tbCliente = convertirTbPredioTitularYTbClienteDireccionATbCliente(tbClienteDireccion, tbPredioTitular);
            evaluarObjetoRSMP(sesion, objetoRSMP);
            tbSuministro = convertirObjetoRSMP_TbSuministro(sesion, objetoRSMP, tbPredio, tbCliente);
            tbSuministroTitular = convertirTbSuministroTbCliente_TbSuministroTitular(tbSuministro, tbCliente);
            tbSolicitudServicio = obtenerTbSolicitudServicio(solicitudServ, tbSuministro, null, tbSuministroTitular);
            tbConexionAgua = obtenerTbConexionAgua_RSMP(objetoRSMP, tbSuministro, tbPredio);
            tbConexionDesague = obtenerTbConexionDesague_RSMP(objetoRSMP, tbSuministro, tbPredio);
            evaluarSuministro(sesion, tbSuministro, tbConexionAgua, tbConexionDesague);
            registrarSuministro = administrarSuministroDAOLocal.registrarSuministro(sesion, tbSuministro, tbConexionAgua, tbConexionDesague, null, null, tbSuministroTitular, tbSolicitudServicio, tbPredio);
            sesion.flush();
            //administrarSuministroDAOLocal.registrarComportamientoComercial_CuentaCorriente_Inicial(sesion, tbSuministro.getNumInscripcion());

        } catch (RuntimeException re) {
            throw re;
        } finally {
            Sesion.cerrarSession(sesion);
        }
        return registrarSuministro;
    }

    /**
     * ***********************************************************************
     */
    @Override
    public RespuestaRegistrarSuministro registrarSuministroUF(ObjetoRSUF objetoRSUF) throws RuntimeException {
        Session sesion = null;
        RespuestaRegistrarSuministro registrarSuministro = null;
        try {
            TbPredio tbPredio;
            TbCliente tbCliente;
            TbSuministroTitular tbSuministroTitular;
            TbSuministro tbSuministro;
            TbClienteDireccion tbClienteDireccion;
            TbConexionAgua tbConexionAgua;
            TbConexionDesague tbConexionDesague;
            List<TbUnidadUso> unidadesUso;
            TbPredioTitular tbPredioTitular;
            TbSolicitudServicio tbSolicitudServicio;
            boolean solicitudServ;
            Integer numContrato = objetoRSUF.getNumContrato();

            sesion = Sesion.getSesionComercial();

            tbClienteDireccion = objetoRSUF.getTbClienteDireccion();
            unidadesUso = objetoRSUF.getUnidadUsos();
            solicitudServ = objetoRSUF.isSolicitudServ();
            tbPredio = obtenerTbPredioPorNumContrato(sesion, numContrato);
            tbPredioTitular = tbPredio.getTbPredioTitular();
            tbCliente = convertirTbPredioTitularYTbClienteDireccionATbCliente(tbClienteDireccion, tbPredioTitular);
            evaluarObjetoRSUF(sesion, objetoRSUF);
            tbSuministro = convertirObjetoRSUF_TbSuministro(sesion, objetoRSUF, tbPredio, tbCliente);
            asignarTbSuministroAUnidadesUso(unidadesUso, tbSuministro);
            tbSuministroTitular = convertirTbSuministroTbCliente_TbSuministroTitular(tbSuministro, tbCliente);
            Collection<TbUnidadUso> tbUnidadUsoCollection = tbSuministro.getTbUnidadUsoCollection();
            tbSolicitudServicio = obtenerTbSolicitudServicio(solicitudServ, tbSuministro, tbUnidadUsoCollection, tbSuministroTitular);
            tbConexionAgua = obtenerTbConexionAgua_RSUF(objetoRSUF, tbSuministro, tbPredio);
            tbConexionDesague = obtenerTbConexionDesague_RSUF(objetoRSUF, tbSuministro, tbPredio);
            evaluarSuministro(sesion, tbSuministro, tbConexionAgua, tbConexionDesague);
            List<TbUnidadUsoCliente> unidadUsoClientes = objetoRSUF.getUnidadUsoClientes();
            registrarSuministro = administrarSuministroDAOLocal.registrarSuministro(sesion, tbSuministro, tbConexionAgua, tbConexionDesague, unidadesUso, unidadUsoClientes, tbSuministroTitular, tbSolicitudServicio, tbPredio);
            sesion.flush();
            //administrarSuministroDAOLocal.registrarComportamientoComercial_CuentaCorriente_Inicial(sesion, tbSuministro.getNumInscripcion());

        } catch (RuntimeException re) {
            throw re;
        } finally {
            Sesion.cerrarSession(sesion);
        }
        return registrarSuministro;
    }

    private TbConexionAgua obtenerTbConexionAgua_RSUF(ObjetoRSUF objetoRSUF, TbSuministro tbSuministro, TbPredio tbPredio) {
        TbConexionAgua tbConexionAgua = null;
        String tipoServ = tbSuministro.getIdTipoServicioT();
        if (tipoServ.equals(Parametro.IdTipoServicioT_AGUA_Y_DESAGUE.getVal()) || tipoServ.equals(Parametro.IdTipoServicioT_AGUA.getVal())) {
            tbConexionAgua = objetoRSUF.getTbConexionAgua();
            TbSectorAgua tbSectorAgua = tbConexionAgua.getTbSectorAgua();
            int numSectorAgua = tbSectorAgua.getTbSectorAguaPK().getNumSectorAgua();
            int idProvincia = tbPredio.getTbManzana().getTbManzanaPK().getIdProvincia();
            int idDistrito = tbPredio.getTbManzana().getTbManzanaPK().getIdDistrito();
            tbSectorAgua.setTbSectorAguaPK(new TbSectorAguaPK(numSectorAgua, idProvincia, idDistrito));
        }
        return tbConexionAgua;
    }

    private TbConexionDesague obtenerTbConexionDesague_RSUF(ObjetoRSUF objetoRSUF, TbSuministro tbSuministro, TbPredio tbPredio) {
        TbConexionDesague tbConexionDesague = null;
        String tipoServ = tbSuministro.getIdTipoServicioT();
        if (tipoServ.equals(Parametro.IdTipoServicioT_AGUA_Y_DESAGUE.getVal()) || tipoServ.equals(Parametro.IdTipoServicioT_DESAGUE.getVal())) {
            tbConexionDesague = objetoRSUF.getTbConexionDesague();
            TbSectorDesague tbSectorDesague = tbConexionDesague.getTbSectorDesague();
            int numSectorAgua = tbSectorDesague.getTbSectorDesaguePK().getNumSectorDesague();
            int idProvincia = tbPredio.getTbManzana().getTbManzanaPK().getIdProvincia();
            int idDistrito = tbPredio.getTbManzana().getTbManzanaPK().getIdDistrito();
            tbSectorDesague.setTbSectorDesaguePK(new TbSectorDesaguePK(numSectorAgua, idProvincia, idDistrito));
        }
        return tbConexionDesague;
    }

    private TbConexionAgua obtenerTbConexionAgua_RSMP(ObjetoRSMP objetoRSMP, TbSuministro tbSuministro, TbPredio tbPredio) {
        TbConexionAgua tbConexionAgua = null;
        String tipoServ = tbSuministro.getIdTipoServicioT();
        if (tipoServ.equals(Parametro.IdTipoServicioT_AGUA_Y_DESAGUE.getVal()) || tipoServ.equals(Parametro.IdTipoServicioT_AGUA.getVal())) {
            tbConexionAgua = objetoRSMP.getTbConexionAgua();
            TbSectorAgua tbSectorAgua = tbConexionAgua.getTbSectorAgua();
            int numSectorAgua = tbSectorAgua.getTbSectorAguaPK().getNumSectorAgua();
            int idProvincia = tbPredio.getTbManzana().getTbManzanaPK().getIdProvincia();
            int idDistrito = tbPredio.getTbManzana().getTbManzanaPK().getIdDistrito();
            tbSectorAgua.setTbSectorAguaPK(new TbSectorAguaPK(numSectorAgua, idProvincia, idDistrito));
        }
        return tbConexionAgua;
    }

    private TbConexionDesague obtenerTbConexionDesague_RSMP(ObjetoRSMP objetoRSMP, TbSuministro tbSuministro, TbPredio tbPredio) {
        TbConexionDesague tbConexionDesague = null;
        String tipoServ = tbSuministro.getIdTipoServicioT();
        if (tipoServ.equals(Parametro.IdTipoServicioT_AGUA_Y_DESAGUE.getVal()) || tipoServ.equals(Parametro.IdTipoServicioT_DESAGUE.getVal())) {
            tbConexionDesague = objetoRSMP.getTbConexionDesague();
            TbSectorDesague tbSectorDesague = tbConexionDesague.getTbSectorDesague();
            int numSectorAgua = tbSectorDesague.getTbSectorDesaguePK().getNumSectorDesague();
            int idProvincia = tbPredio.getTbManzana().getTbManzanaPK().getIdProvincia();
            int idDistrito = tbPredio.getTbManzana().getTbManzanaPK().getIdDistrito();
            tbSectorDesague.setTbSectorDesaguePK(new TbSectorDesaguePK(numSectorAgua, idProvincia, idDistrito));
        }
        return tbConexionDesague;
    }

    public void evaluarSuministro(Session session, TbSuministro tbSuministro, TbConexionAgua tbConexionAgua, TbConexionDesague tbConexionDesague) throws ExceptionAdministrarSuministro {
        String idTipoServicioT = tbSuministro.getIdTipoServicioT();
        if (Parametro.IdTipoServicioT_AGUA_Y_DESAGUE.compare(idTipoServicioT) || Parametro.IdTipoServicioT_AGUA.compare(idTipoServicioT)) {
            if (tbConexionAgua == null) {
                throw new ExceptionAdministrarSuministro("LA CONEXI&Oacute;N DE AGUA ES NULA");
            }
        }
        if (Parametro.IdTipoServicioT_AGUA_Y_DESAGUE.compare(idTipoServicioT) || Parametro.IdTipoServicioT_DESAGUE.compare(idTipoServicioT)) {
            if (tbConexionDesague == null) {
                throw new ExceptionAdministrarSuministro("LA CONEXI&Oacute;N DE DESAG&Uuml;E ES NULA");
            }
        }
        TbCiclo tbCiclo = tbSuministro.getTbCiclo();
        TbCicloPK tbCicloPK = tbCiclo.getTbCicloPK();
        TbCiclo buscarTbCiclo = administrarTablasDAOLocal.buscarTbCiclo(session, tbCicloPK);
        if (buscarTbCiclo == null) {
            TbProvincia tbProvincia = servicioListas.buscarProvincia(tbCicloPK.getIdProvinciaCiclo());
            TbDistrito tbDistrito = servicioListas.buscarDistrito(tbCicloPK.getIdProvinciaCiclo(), tbCicloPK.getIdDistritoCiclo());
            throw new ExceptionAdministrarSuministro("NO EXISTE UN CICLO REGISTRADO EN " + tbDistrito.getDescripcionDistrito() + " - " + tbProvincia.getDescripcionProvincia());
        }

    }

    private TbSolicitudServicio obtenerTbSolicitudServicio(boolean solicitudServ, TbSuministro tbSuministro, Collection<TbUnidadUso> listaUnidadUsos, TbSuministroTitular tbSuministroTitular) {
        TbSolicitudServicio tbSolicitudServicio = null;

        if (solicitudServ || poseeConsumoMedido(listaUnidadUsos)) {
            tbSolicitudServicio = new TbSolicitudServicio();
            tbSolicitudServicio.setFecha(new Fecha().getDate());
            tbSolicitudServicio.setTbSuministro(tbSuministro);
            tbSolicitudServicio.setIdProvincia(tbSuministro.getIdProvincia());
            tbSolicitudServicio.setIdDistrito(tbSuministro.getIdDistrito());
            tbSolicitudServicio.setIdEstadoPagoT(Parametro.IdEstadoPagoSolicitudT_EMITIDA.getInt());
            tbSolicitudServicio.setIdUsuario(((UserDetails) SecurityContextHolder.getContext().getAuthentication().getPrincipal()).getUsername().toUpperCase());
            tbSolicitudServicio.setIdTipoSolicitanteT(tbSuministroTitular.getIdTipoResponsableT());
            tbSolicitudServicio.setImporte(BigDecimal.ZERO);
            tbSolicitudServicio.setIgv(BigDecimal.ZERO);
            tbSolicitudServicio.setTotal(BigDecimal.ZERO);
            tbSolicitudServicio.setNumSeguimientoUlt(0);
            tbSolicitudServicio.setIdAreaInicialT(Parametro.IdArea_CATASTRO_COMERCIAL.getVal());
            tbSolicitudServicio.setFechaSeguimientoUlt(Calendar.getInstance().getTime());
            tbSolicitudServicio.setIdEstadoAtencionT(Parametro.IdEstadoAtencionSolicitudT_RECEPCIONADO.toString()); //NO ATENDIDO por lo dicho por martin
        }

        return tbSolicitudServicio;
    }

    private boolean poseeConsumoMedido(Collection<TbUnidadUso> listaUnidadUsos) {
        boolean isConsumoMedido = false;
        if (listaUnidadUsos != null) {
            for (TbUnidadUso tbUnidadUso : listaUnidadUsos) {
                String idTipoConsumoT = tbUnidadUso.getIdTipoConsumoT();
                if (Parametro.IdTipoConsumo_MEDIDO.compare(idTipoConsumoT)) {
                    isConsumoMedido = true;
                    break;
                }
            }
        }
        return isConsumoMedido;
    }

    private TbSuministroTitular convertirTbSuministroTbCliente_TbSuministroTitular(TbSuministro tbSuministro, TbCliente tbCliente) {
        TbClienteDireccion tbClienteDireccion = tbCliente.getTbClienteDireccion();
        TbSuministroTitular tbSuministroTitular = new TbSuministroTitular();
        tbSuministroTitular.setIdTipoResponsableT(Parametro.IdTipoResponsableT_PROPIETARIO.getVal());
        tbSuministroTitular.setFechaAlta(new Fecha().getDate());
        tbSuministroTitular.setHabilitado(Boolean.TRUE);
        tbSuministroTitular.setIdDistrito(tbClienteDireccion.getIdDistrito());
        tbSuministroTitular.setIdProvincia(tbClienteDireccion.getIdProvincia());
        tbSuministroTitular.setTbCliente(tbCliente);
        tbSuministroTitular.setTbSuministro(tbSuministro);
        return tbSuministroTitular;
    }

    private void asignarTbSuministroAUnidadesUso(List<TbUnidadUso> listaUnidadUso, TbSuministro tbSuministro) {
        int idDistrito = tbSuministro.getIdDistrito();
        int idProvincia = tbSuministro.getIdProvincia();
        for (TbUnidadUso tbUnidadUso : listaUnidadUso) {
            tbUnidadUso.setIdProvincia(idProvincia);
            tbUnidadUso.setIdDistrito(idDistrito);
            tbUnidadUso.setTbSuministro(tbSuministro);
        }
        int size = listaUnidadUso.size();
        tbSuministro.setNumUnidades(size);
        tbSuministro.setTbUnidadUsoCollection(listaUnidadUso);
    }

    private TbSuministro convertirObjetoRSUF_TbSuministro(Session sesion, ObjetoRSUF objetoRSUF, TbPredio tbPredio, TbCliente tbCliente) {
        Integer numContrato = objetoRSUF.getNumContrato();
        TbContratoSuministro contrato = this.administrarContratoDAOLocal.buscarContrato(sesion, numContrato);

        TbSuministro tbSuministro = new TbSuministro(contrato.getNumInscripcion());
        tbSuministro.setTbContratoSuministro(new TbContratoSuministro(numContrato));
        tbSuministro.setIdTipoServicioT(contrato.getIdTipoServicioT().trim());
        int idProvincia = tbPredio.getTbManzana().getTbManzanaPK().getIdProvincia();
        int idDistrito = tbPredio.getTbManzana().getTbManzanaPK().getIdDistrito();

        tbSuministro.setTbCiclo(new TbCiclo(new TbCicloPK(1, idProvincia, idDistrito)));

        Long idEstablecimiento = this.administrarSolicitudesDAOLocal.buscarEstablecimientoByIdContratoSuministro(sesion, Long.valueOf(numContrato));
        if (idEstablecimiento != null) {
            TbSolicitudClienteRucEstablecimiento tbSolicitudClienteRucEstablecimiento = administrarSolicitudesDAOLocal.buscarTbSolicitudClienteRucEstablecimiento(sesion, idEstablecimiento);
            if (tbSolicitudClienteRucEstablecimiento != null) {
                TbClienteRucEstablecimiento tbClienteRucEstablecimiento = new TbClienteRucEstablecimiento(tbSolicitudClienteRucEstablecimiento.getIdCorrSolicitudClienteRucEstablecimiento());
                tbClienteRucEstablecimiento.setRazonSocial(tbSolicitudClienteRucEstablecimiento.getRazonSocial());
                tbClienteRucEstablecimiento.setTbCliente(new TbCliente(tbSolicitudClienteRucEstablecimiento.getIdTipoDocumentoT(), tbSolicitudClienteRucEstablecimiento.getIdCliente()));
                tbSuministro.setTbClienteRucEstablecimiento(tbClienteRucEstablecimiento);
            }
        }

        if (objetoRSUF.getOpDireccionReparto() == 1) {
            tbSuministro.setDireccionRepartoRecibo(tbPredio.getDireccionPredioConjunta());
        } else if (objetoRSUF.getOpDireccionReparto() == 2) {
            tbSuministro.setDireccionRepartoRecibo(tbCliente.getTbClienteDireccion().getDireccion());
        }

        TbManzana tbManzana = tbPredio.getTbManzana();
        TbManzanaPK tbManzanaPK = tbManzana.getTbManzanaPK();

        tbPredio.setIdEstadoPredioT(Parametro.IdEstadoPredioT_REAL.getVal());
        tbSuministro.setIdTipoSuministroT(Parametro.IdTipoSuministroT_UNIFAMILIAR.getVal());
        tbSuministro.setFechaRegistro(new Fecha().getDate());
        tbSuministro.setFlagFacturacion(Boolean.TRUE);
        tbSuministro.setFlagEspecial(Boolean.FALSE);
        tbSuministro.setFlagReclamo(Boolean.FALSE);
        tbSuministro.setHabilitado(Boolean.TRUE);
        tbSuministro.setNombreTitularSuministro(tbCliente.getNombreCompleto());
        tbSuministro.setDireccionTitularSuministro(tbCliente.getTbClienteDireccion().getDireccion());
        tbSuministro.setTbPredio(tbPredio);
        tbSuministro.setDireccionPredio(tbPredio.getDireccionPredioConjunta());
        tbSuministro.setIdManzana(tbManzanaPK.getIdManzana());
        tbSuministro.setLote(tbPredio.getLote());
        tbSuministro.setSublote(tbPredio.getSublote());
        tbSuministro.setNumVia(tbPredio.getTbPredioDireccion().getTbVia().getNumVia());
        tbSuministro.setNumZona(tbPredio.getTbPredioDireccion().getTbZona().getNumZona());
        tbSuministro.setIdProvincia(tbManzanaPK.getIdProvincia());
        tbSuministro.setIdDistrito(tbManzanaPK.getIdDistrito());
        tbSuministro.setIdSector(tbManzanaPK.getIdSectorComercial());
        return tbSuministro;
    }

    private TbSuministro convertirObjetoRSMP_TbSuministro(Session sesion, ObjetoRSMP objetoRSMP, TbPredio tbPredio, TbCliente tbCliente) {
        Integer numContrato = objetoRSMP.getNumContrato();
        TbContratoSuministro contrato = this.administrarContratoDAOLocal.buscarContrato(sesion, numContrato);

        TbSuministro tbSuministro = new TbSuministro(contrato.getNumInscripcion());
        tbSuministro.setTbContratoSuministro(new TbContratoSuministro(numContrato));
        tbSuministro.setIdTipoServicioT(contrato.getIdTipoServicioT().trim());
        int idProvincia = tbPredio.getTbManzana().getTbManzanaPK().getIdProvincia();
        int idDistrito = tbPredio.getTbManzana().getTbManzanaPK().getIdDistrito();

        tbSuministro.setTbCiclo(new TbCiclo(new TbCicloPK(1, idProvincia, idDistrito)));

        Long idEstablecimiento = this.administrarSolicitudesDAOLocal.buscarEstablecimientoByIdContratoSuministro(sesion, Long.valueOf(numContrato));
        if (idEstablecimiento != null) {
            TbSolicitudClienteRucEstablecimiento tbSolicitudClienteRucEstablecimiento = administrarSolicitudesDAOLocal.buscarTbSolicitudClienteRucEstablecimiento(sesion, idEstablecimiento);
            if (tbSolicitudClienteRucEstablecimiento != null) {
                TbClienteRucEstablecimiento tbClienteRucEstablecimiento = new TbClienteRucEstablecimiento(tbSolicitudClienteRucEstablecimiento.getIdCorrSolicitudClienteRucEstablecimiento());
                tbClienteRucEstablecimiento.setRazonSocial(tbSolicitudClienteRucEstablecimiento.getRazonSocial());
                tbClienteRucEstablecimiento.setTbCliente(new TbCliente(tbSolicitudClienteRucEstablecimiento.getIdTipoDocumentoT(), tbSolicitudClienteRucEstablecimiento.getIdCliente()));
                tbSuministro.setTbClienteRucEstablecimiento(tbClienteRucEstablecimiento);
            }
        }

        if (objetoRSMP.getOpDireccionReparto() == 1) {
            tbSuministro.setDireccionRepartoRecibo(tbPredio.getDireccionPredioConjunta());
        } else if (objetoRSMP.getOpDireccionReparto() == 2) {
            tbSuministro.setDireccionRepartoRecibo(tbCliente.getTbClienteDireccion().getDireccion());
        }
        TbManzana tbManzana = tbPredio.getTbManzana();
        TbManzanaPK tbManzanaPK = tbManzana.getTbManzanaPK();

        tbPredio.setIdEstadoPredioT(Parametro.IdEstadoPredioT_REAL.getVal());
        tbSuministro.setIdTipoSuministroT(Parametro.IdTipoSuministroT_MULTIFAMILIAR_PRINCIPAL.getVal());
        tbSuministro.setFechaRegistro(new Fecha().getDate());
        tbSuministro.setFlagFacturacion(Boolean.TRUE);
        tbSuministro.setFlagEspecial(Boolean.FALSE);
        tbSuministro.setFlagReclamo(Boolean.FALSE);
        tbSuministro.setHabilitado(Boolean.TRUE);
        tbSuministro.setNombreTitularSuministro(tbCliente.getNombreCompleto());
        tbSuministro.setDireccionTitularSuministro(tbCliente.getTbClienteDireccion().getDireccion());
        tbSuministro.setTbPredio(tbPredio);
        tbSuministro.setDireccionPredio(tbPredio.getDireccionPredioConjunta());
        tbSuministro.setIdManzana(tbManzanaPK.getIdManzana());
        tbSuministro.setLote(tbPredio.getLote());
        tbSuministro.setSublote(tbPredio.getSublote());
        tbSuministro.setNumVia(tbPredio.getTbPredioDireccion().getTbVia().getNumVia());
        tbSuministro.setNumZona(tbPredio.getTbPredioDireccion().getTbZona().getNumZona());
        tbSuministro.setIdProvincia(tbManzanaPK.getIdProvincia());
        tbSuministro.setIdDistrito(tbManzanaPK.getIdDistrito());
        tbSuministro.setIdSector(tbManzanaPK.getIdSectorComercial());
        return tbSuministro;
    }

    private void evaluarObjetoRSUF(Session sesion, ObjetoRSUF objetoRSUF) {
        Integer numContrato = objetoRSUF.getNumContrato();
        TbContratoSuministro contrato = this.administrarContratoDAOLocal.buscarContrato(sesion, numContrato);
        if (contrato == null) {
            throw new ExceptionAdministrarSuministro("NO EXISTE NUM. DE CONTRATO " + numContrato);
        }
        if (administrarSuministroDAOLocal.buscarSuministroxNumContrato(sesion, contrato.getIdCorrNumContrato())) {
            throw new ExceptionAdministrarSuministro("YA EXISTE UN SUMINISTRO ASIGNADO CON ESE NUM. DE CONTRATO");
        }
        List<TbUnidadUsoCliente> list = objetoRSUF.getUnidadUsoClientes();
        if (list == null || list.isEmpty()) {
            throw new ExceptionAdministrarSuministro("LISTA DE UNIDADES ESTÁ VACÍA");
        }
    }

    private void evaluarObjetoRSMP(Session sesion, ObjetoRSMP objetoRSMP) {
        Integer numContrato = objetoRSMP.getNumContrato();
        TbContratoSuministro contrato = this.administrarContratoDAOLocal.buscarContrato(sesion, numContrato);
        if (contrato == null) {
            throw new ExceptionAdministrarSuministro("NO EXISTE NUM. DE CONTRATO " + numContrato);
        }
        if (administrarSuministroDAOLocal.buscarSuministroxNumContrato(sesion, contrato.getIdCorrNumContrato())) {
            throw new ExceptionAdministrarSuministro("YA EXISTE UN SUMINISTRO ASIGNADO CON ESE NUM. DE CONTRATO");
        }
    }

    @Override
    public String registrarSuministro(TO_DatosGuardarSuministro to_datosGuardarSuministro) throws NullPointerException, IllegalArgumentException, Exception {
        TbPredio tbPredio = null;
        TbSuministro suministroPadre = null;
        TbCliente tbCliente = null;
        List<TO_TableBeanBinding_UnidadUso> listTOUnidadUso = null;
        TbSuministroTitular tbSuministroTitular;
        Session sesion = null;
        ObjetoRegistrarSuministro objetoRegistrarSuministro;
        String cad = "";

        try {
            sesion = Sesion.getSesionComercial();
            objetoRegistrarSuministro = new ObjetoRegistrarSuministro();
            int tipoSuministro = Integer.parseInt(to_datosGuardarSuministro.getTipoSuministro());
            Long numPredio;
            switch (tipoSuministro) {

                case 1:
                    numPredio = administrarPredioDAOLocal.buscarNumPredioPorNumContrato(sesion, to_datosGuardarSuministro.getNumContrato());
                    tbPredio = administrarPredioDAOLocal.buscarPredio_E(sesion, numPredio);
                    tbCliente = verificarClienteRegSuministro(sesion, to_datosGuardarSuministro.getOpTitularDireccion(), 2, tbPredio,
                            to_datosGuardarSuministro.getTbClienteDireccion(), to_datosGuardarSuministro.getTbCliente());
                    listTOUnidadUso = verificarUnidUsoRegSuministro(sesion, to_datosGuardarSuministro.getArrayUnidUso(), tbPredio, tbCliente);
                    to_datosGuardarSuministro.setTipoResponsable(Parametro.IdTipoResponsableT_PROPIETARIO.getVal());
                    objetoRegistrarSuministro = registrarSuministroPadre(sesion, to_datosGuardarSuministro, tbPredio, tbCliente);
                    break;
                case 2:
                    numPredio = administrarPredioDAOLocal.buscarNumPredioPorNumContrato(sesion, to_datosGuardarSuministro.getNumContrato());
                    tbPredio = administrarPredioDAOLocal.buscarPredio_E(sesion, numPredio);
                    tbCliente = verificarClienteRegSuministro(sesion, to_datosGuardarSuministro.getOpTitularDireccion(), 2, tbPredio,
                            to_datosGuardarSuministro.getTbClienteDireccion(), to_datosGuardarSuministro.getTbCliente());
                    listTOUnidadUso = verificarUnidUsoRegSuministro(sesion, to_datosGuardarSuministro.getArrayUnidUso(), tbPredio, tbCliente);
                    to_datosGuardarSuministro.setTipoResponsable(Parametro.IdTipoResponsableT_PROPIETARIO.getVal());
                    objetoRegistrarSuministro = registrarSuministroPadre(sesion, to_datosGuardarSuministro, tbPredio, tbCliente);
                    break;
                case 3:
                    if (verificaSuministroPadre(sesion, to_datosGuardarSuministro.getNumInscripcionPadre())) {
                        suministroPadre = this.administrarSuministroDAOLocal.buscarSuministroL(sesion, to_datosGuardarSuministro.getNumInscripcionPadre());
                        verificarSuministro(suministroPadre);
                    } else {
                        throw new ExceptionAdministrarSuministro("NO SE PUEDE REGISTRAR MULTIFAMILIAR &Aacute;REA COM&Uacute;N - EL SUMINISTRO PADRE NO ES UN MULTIFAMILIAR PRINCIPAL");
                    }
                    listTOUnidadUso = null;
                    tbCliente = administrarSuministroDAOLocal.buscarPropietario(sesion, suministroPadre.getNumInscripcion());
                    tbPredio = suministroPadre.getTbPredio();
                    objetoRegistrarSuministro = registrarSuministroHijo(sesion, suministroPadre, tbPredio, tbCliente, null, null);
                    to_datosGuardarSuministro.setSolicitudServ(0);
                    to_datosGuardarSuministro.setTipoResponsable(Parametro.IdTipoResponsableT_PROPIETARIO.getVal());
                    break;
                case 4:
                    if (verificaSuministroPadre(sesion, to_datosGuardarSuministro.getNumInscripcionPadre())) {
                        suministroPadre = this.administrarSuministroDAOLocal.buscarSuministro_E(sesion, to_datosGuardarSuministro.getNumInscripcionPadre());//buscarSuministroL(sesion, to_datosGuardarSuministro.getNumInscripcionPadre());
                        verificarSuministro(suministroPadre);
                    } else {
                        throw new ExceptionAdministrarSuministro("NO SE PUEDE REGISTRAR MULTIFAMILIAR SECUNDARIO - EL SUMINISTRO PADRE NO ES UN MULTIFAMILIAR PRINCIPAL");
                    }
                    tbPredio = administrarPredioDAOLocal.buscarPredio_E(sesion, to_datosGuardarSuministro.getNumPredio());
                    tbCliente = verificarClienteRegSuministro(sesion, to_datosGuardarSuministro.getOpTitularDireccion(), to_datosGuardarSuministro.getOpTitular(), tbPredio,
                            to_datosGuardarSuministro.getTbClienteDireccion(), to_datosGuardarSuministro.getTbCliente());
                    listTOUnidadUso = verificarUnidUsoRegSuministro(sesion, to_datosGuardarSuministro.getArrayUnidUso(), tbPredio, tbCliente);
                    to_datosGuardarSuministro.setTipoResponsable(Parametro.IdTipoResponsableT_PROPIETARIO.getVal());
                    to_datosGuardarSuministro.setNumInscripcionPadre(suministroPadre.getNumInscripcion());
                    objetoRegistrarSuministro = registrarSuministroSecundario(sesion, to_datosGuardarSuministro, tbPredio, tbCliente, suministroPadre);
                    break;
            }

            TbSuministro tbSuministro = objetoRegistrarSuministro.getTbSuministro();
            evaluarSuministro(tipoSuministro, tbSuministro, tbPredio, tbCliente, objetoRegistrarSuministro.getTbConexionAgua(),
                    objetoRegistrarSuministro.getTbConexionDesague(), listTOUnidadUso);

            tbPredio.setIdEstadoPredioT(Parametro.IdEstadoPredioT_REAL.getVal());
            tbSuministro.setIdTipoSuministroT(to_datosGuardarSuministro.getTipoSuministro());
            tbSuministro.setFechaRegistro(new Fecha().getDate());
            tbSuministro.setFlagFacturacion(Boolean.TRUE);
            tbSuministro.setFlagEspecial(Boolean.FALSE);
            tbSuministro.setFlagReclamo(Boolean.FALSE);
            tbSuministro.setHabilitado(Boolean.TRUE);
            tbSuministro.setNombreTitularSuministro(tbCliente.getNombreCompleto());
            tbSuministro.setDireccionTitularSuministro(tbCliente.getTbClienteDireccion().getDireccion());
            tbSuministro.setNumUnidades((listTOUnidadUso != null) ? listTOUnidadUso.size() : 0);
            tbSuministro.setTbPredio(tbPredio);
            tbSuministro.setDireccionPredio(tbPredio.getDireccionPredioConjunta());
            tbSuministro.setIdManzana(tbPredio.getTbManzana().getTbManzanaPK().getIdManzana());
            tbSuministro.setLote(tbPredio.getLote());
            tbSuministro.setSublote(tbPredio.getSublote());
            tbSuministro.setNumVia(tbPredio.getTbPredioDireccion().getTbVia().getNumVia());
            tbSuministro.setNumZona(tbPredio.getTbPredioDireccion().getTbZona().getNumZona());
            tbSuministro.setIdProvincia(tbPredio.getTbManzana().getTbManzanaPK().getIdProvincia());
            tbSuministro.setIdDistrito(tbPredio.getTbManzana().getTbManzanaPK().getIdDistrito());
            tbSuministro.setIdSector(tbPredio.getTbManzana().getTbManzanaPK().getIdSectorComercial());

            tbSuministroTitular = new TbSuministroTitular();
            tbSuministroTitular.setIdTipoResponsableT(to_datosGuardarSuministro.getTipoResponsable());
            tbSuministroTitular.setFechaAlta(new Fecha().getDate());
            tbSuministroTitular.setHabilitado(Boolean.TRUE);
            tbSuministroTitular.setIdDistrito(tbCliente.getTbClienteDireccion().getIdDistrito());
            tbSuministroTitular.setIdProvincia(tbCliente.getTbClienteDireccion().getIdProvincia());
            tbSuministroTitular.setTbCliente(tbCliente);

            int solicitudServ = to_datosGuardarSuministro.getSolicitudServ();
            TbSolicitudServicio tbSolicitudServicio = null;
            boolean isConsumoMedido = false;

            if (listTOUnidadUso != null) {
                for (TO_TableBeanBinding_UnidadUso temp : listTOUnidadUso) {
                    if (temp.getTbUnidadUso().getIdTipoConsumoT().equals("1")) {
                        isConsumoMedido = true;
                        break;
                    }
                }
            }
            if (solicitudServ == 1 || isConsumoMedido) {
                tbSolicitudServicio = new TbSolicitudServicio();
                tbSolicitudServicio.setFecha(new Fecha().getDate());
                tbSolicitudServicio.setTbSuministro(tbSuministro);
                tbSolicitudServicio.setIdProvincia(tbSuministro.getIdProvincia());
                tbSolicitudServicio.setIdDistrito(tbSuministro.getIdDistrito());
                tbSolicitudServicio.setIdEstadoPagoT(Parametro.IdEstadoPagoSolicitudT_EMITIDA.getInt());
                tbSolicitudServicio.setIdUsuario(((UserDetails) SecurityContextHolder.getContext().getAuthentication().getPrincipal()).getUsername().toUpperCase());
                tbSolicitudServicio.setIdTipoSolicitanteT(tbSuministroTitular.getIdTipoResponsableT());
                tbSolicitudServicio.setImporte(BigDecimal.ZERO);
                tbSolicitudServicio.setIgv(BigDecimal.ZERO);
                tbSolicitudServicio.setTotal(BigDecimal.ZERO);
                tbSolicitudServicio.setNumSeguimientoUlt(0);
                tbSolicitudServicio.setIdAreaInicialT(Parametro.IdArea_CATASTRO_COMERCIAL.getVal());
                tbSolicitudServicio.setFechaSeguimientoUlt(Calendar.getInstance().getTime());
                tbSolicitudServicio.setIdEstadoAtencionT(Parametro.IdEstadoAtencionSolicitudT_RECEPCIONADO.toString()); //NO ATENDIDO por lo dicho por martin
            }
            cad = administrarSuministroDAOLocal.guardarSuministro(sesion, objetoRegistrarSuministro.getTbSuministro(), objetoRegistrarSuministro.getTbConexionAgua(), objetoRegistrarSuministro.getTbConexionDesague(),
                    listTOUnidadUso, tbSuministroTitular, tbSolicitudServicio, tbPredio);
            sesion.flush();
            TbContratoSuministro tbContratoSuministro = administrarContratoDAOLocal.buscarContratoPorNumInscrip(sesion, objetoRegistrarSuministro.getTbSuministro().getNumInscripcion());
            if (tbContratoSuministro != null) {
                TbSolicitudServicio tbSolicitudServicioSegunda = administrarSolicitudesDAOLocal.buscarSolicitudServicio(sesion, tbContratoSuministro.getNumSolicitud());
                if (tbSolicitudServicioSegunda != null) {//Actualizamos el Suministro en Segunda Solicitud
                    tbSolicitudServicioSegunda.setTbSuministro(tbSuministro);
                    sesion.update(tbSolicitudServicioSegunda);
                    sesion.flush();
                }
            }
            if (objetoRegistrarSuministro.getTbSuministro() != null) {
                if (to_datosGuardarSuministro.getSecuenciarRepartoAutomatico()) {
                    registrarRutaSecuenciaRepartoAutomatico(sesion, tbSuministro, to_datosGuardarSuministro);
                } else {
                    registrarRutaSecuenciaRepartoSuministro(sesion, objetoRegistrarSuministro.getTbSuministro(), to_datosGuardarSuministro);
                }
                if (to_datosGuardarSuministro.getSecuenciarLecturaAutomatico()) {
                    registrarRutaSecuenciaLecturaAutomatico(sesion, tbSuministro, to_datosGuardarSuministro);
                } else {
                    registrarRutaSecuenciaLecturaSuministro(sesion, objetoRegistrarSuministro.getTbSuministro(), to_datosGuardarSuministro);
                }
            }
//            notificarAsignacionRutaReparto(tbSuministro);   YA NO SE NOTIFICA..... PORQUE YA SE SECUENCIA...
        } catch (Exception e) {
            verlog.warn(e.getMessage(), e);
            cad = e.getMessage();
            throw e;
        } finally {
            Sesion.cerrarSession(sesion);
        }
        return cad;
    }

    private void registrarRutaSecuenciaRepartoSuministro(Session s, TbSuministro tbSuministro, TO_DatosGuardarSuministro to_datosGuardarSuministro) throws Exception {
        Long numInscripcion = tbSuministro.getNumInscripcion();
        int idCorrRutaReparto = to_datosGuardarSuministro.getIdCorrRutaReparto();
        int numSecuenciaReparto = to_datosGuardarSuministro.getNumSecuenciaReparto();
        String observacionRutaReparto = to_datosGuardarSuministro.getObservacionRutaReparto();
        String sql = "select * from f_secuenciar_reparto(?, ?, ?, ?)";
        boolean valor = (Boolean) s.createSQLQuery(sql).
                setInteger(0, idCorrRutaReparto).
                setLong(1, numInscripcion).
                setInteger(2, numSecuenciaReparto).
                setString(3, (observacionRutaReparto == null ? "" : observacionRutaReparto)).uniqueResult();
        ///boolean exito = this.administrarSuministroDAOLocal.guardaSecuenciaReparto(idCorrRutaReparto, numInscripcion, numSecuenciaReparto, observacionRutaReparto, idProvincia, idDistrito);
        TbRutaReparto tbRutaReparto = (TbRutaReparto) s.createCriteria(TbRutaReparto.class).add(Expression.eq("idCorrRutaReparto", idCorrRutaReparto)).uniqueResult();
        TbComportamientoComercial comportamientoComercial = new TbComportamientoComercial();
        comportamientoComercial.setDescripcion("ASIGNACIÓN RUTA REPARTO: " + tbRutaReparto.getNumRutaReparto() + ", CON SECUENCIA: " + numSecuenciaReparto + " POR USUARIO " + servicioUsuario.getDniUsuario() + " - " + servicioUsuario.getUsuarioLogueado());
        comportamientoComercial.setFechaProceso(Calendar.getInstance().getTime());
        comportamientoComercial.setIdTipoAnexo(Parametro.IdAnexo_SUMINISTRO_RUTA_REPARTO.getVal());
        comportamientoComercial.setNumAnexo(tbRutaReparto.getNumRutaReparto() + " - " + numSecuenciaReparto);
        comportamientoComercial.setTbSuministro(new TbSuministro(numInscripcion));
        s.save(comportamientoComercial);
        s.flush();

    }

    private void registrarRutaSecuenciaLecturaSuministro(Session s, TbSuministro tbSuministro, TO_DatosGuardarSuministro to_datosGuardarSuministro) throws Exception {
        Long numInscripcion = tbSuministro.getNumInscripcion();
        int idCorrRutaLectura = to_datosGuardarSuministro.getIdCorrRutaLectura();
        int numSecuenciaLectura = to_datosGuardarSuministro.getNumSecuenciaLectura();
        String observacionLectura = to_datosGuardarSuministro.getObservacionRutaLectura();
        String sql = "select * from f_secuenciar_lecturas(?, ?, ?, ?)";
        boolean valor = (Boolean) s.createSQLQuery(sql).setInteger(0, idCorrRutaLectura).
                setLong(1, numInscripcion).
                setInteger(2, numSecuenciaLectura).
                setString(3, (observacionLectura == null ? "" : observacionLectura)).uniqueResult();
        //boolean exito = administrarPadronLecturasDAOLocal.guardaSecuenciaLectura(idCorrRutaLectura, numInscripcion, numSecuenciaLectura, observacionLectura);
        TbRutaLectura tbRutaLectura = (TbRutaLectura) s.createCriteria(TbRutaLectura.class).add(Expression.eq("numCorrRutaLectura", idCorrRutaLectura)).uniqueResult();
        TbComportamientoComercial comportamientoComercial = new TbComportamientoComercial();
        comportamientoComercial.setDescripcion("ASIGNACIÓN RUTA LECTURA: " + tbRutaLectura.getIdRutaLectura() + ", CON SECUENCIA: " + numSecuenciaLectura + " POR USUARIO " + servicioUsuario.getDniUsuario() + " - " + servicioUsuario.getUsuarioLogueado());
        comportamientoComercial.setFechaProceso(Calendar.getInstance().getTime());
        comportamientoComercial.setIdTipoAnexo(Parametro.IdAnexo_SUMINISTRO_RUTA_LECTURA.getVal());
        comportamientoComercial.setNumAnexo(tbRutaLectura.getIdRutaLectura() + " - " + numSecuenciaLectura);
        comportamientoComercial.setTbSuministro(new TbSuministro(numInscripcion));
        s.save(comportamientoComercial);
        s.flush();
    }

    private void registrarRutaSecuenciaRepartoAutomatico(Session s, TbSuministro tbSuministro, TO_DatosGuardarSuministro to_datosGuardarSuministro) throws Exception {
        Long numInscripcion = tbSuministro.getNumInscripcion();
        int idCorrRutaReparto = to_datosGuardarSuministro.getIdCorrRutaReparto();
        String observacionRutaReparto = to_datosGuardarSuministro.getObservacionRutaReparto();
        String sql = "select * from sp_cat_secuenciar_reparto_automatico(?, ?, ?)";
        Integer numSecuenciaAsignada = (Integer) s.createSQLQuery(sql).
                setInteger(0, idCorrRutaReparto).
                setLong(1, numInscripcion).
                setString(2, (observacionRutaReparto == null ? "" : observacionRutaReparto)).uniqueResult();
        ///boolean exito = this.administrarSuministroDAOLocal.guardaSecuenciaReparto(idCorrRutaReparto, numInscripcion, numSecuenciaReparto, observacionRutaReparto, idProvincia, idDistrito);
        TbRutaReparto tbRutaReparto = (TbRutaReparto) s.createCriteria(TbRutaReparto.class).add(Expression.eq("idCorrRutaReparto", idCorrRutaReparto)).uniqueResult();
        TbComportamientoComercial comportamientoComercial = new TbComportamientoComercial();
        comportamientoComercial.setDescripcion("ASIGNACIÓN RUTA REPARTO: " + tbRutaReparto.getNumRutaReparto() + ", CON SECUENCIA: " + numSecuenciaAsignada + " POR USUARIO " + servicioUsuario.getDniUsuario() + " - " + servicioUsuario.getUsuarioLogueado());
        comportamientoComercial.setFechaProceso(Calendar.getInstance().getTime());
        comportamientoComercial.setIdTipoAnexo(Parametro.IdAnexo_SUMINISTRO_RUTA_REPARTO.getVal());
        comportamientoComercial.setNumAnexo(tbRutaReparto.getNumRutaReparto() + " - " + numSecuenciaAsignada);
        comportamientoComercial.setTbSuministro(new TbSuministro(numInscripcion));
        s.save(comportamientoComercial);
        s.flush();

    }

    private void registrarRutaSecuenciaLecturaAutomatico(Session s, TbSuministro tbSuministro, TO_DatosGuardarSuministro to_datosGuardarSuministro) throws Exception {
        Long numInscripcion = tbSuministro.getNumInscripcion();
        int idCorrRutaLectura = to_datosGuardarSuministro.getIdCorrRutaLectura();
        String observacionLectura = to_datosGuardarSuministro.getObservacionRutaLectura();
        String sql = "select * from sp_cat_secuenciar_lectura_automatico(?, ?, ?)";
        Integer numSecuenciaAsignada = (Integer) s.createSQLQuery(sql).setInteger(0, idCorrRutaLectura).
                setLong(1, numInscripcion).
                setString(2, (observacionLectura == null ? "" : observacionLectura)).uniqueResult();
        //boolean exito = administrarPadronLecturasDAOLocal.guardaSecuenciaLectura(idCorrRutaLectura, numInscripcion, numSecuenciaLectura, observacionLectura);
        TbRutaLectura tbRutaLectura = (TbRutaLectura) s.createCriteria(TbRutaLectura.class).add(Expression.eq("numCorrRutaLectura", idCorrRutaLectura)).uniqueResult();
        TbComportamientoComercial comportamientoComercial = new TbComportamientoComercial();
        comportamientoComercial.setDescripcion("ASIGNACIÓN RUTA LECTURA: " + tbRutaLectura.getIdRutaLectura() + ", CON SECUENCIA: " + numSecuenciaAsignada + " POR USUARIO " + servicioUsuario.getDniUsuario() + " - " + servicioUsuario.getUsuarioLogueado());
        comportamientoComercial.setFechaProceso(Calendar.getInstance().getTime());
        comportamientoComercial.setIdTipoAnexo(Parametro.IdAnexo_SUMINISTRO_RUTA_LECTURA.getVal());
        comportamientoComercial.setNumAnexo(tbRutaLectura.getIdRutaLectura() + " - " + numSecuenciaAsignada);
        comportamientoComercial.setTbSuministro(new TbSuministro(numInscripcion));
        s.save(comportamientoComercial);
        s.flush();
    }

    private void notificarAsignacionRutaReparto(TbSuministro tbSuministro) throws Exception {
        int idProvincia = tbSuministro.getIdProvincia();
        int idDistrito = tbSuministro.getIdDistrito();
        String idUsuario = ((UserDetails) SecurityContextHolder.getContext().getAuthentication().getPrincipal()).getUsername().toUpperCase();
        String msj = "ASIGNAR RUTA DE REPARTO AL  SUMINISTRO Nro:" + tbSuministro.getNumInscripcion();
        List<se_TableBeanBinding_UsuariosPorSistema> lista = seguridadDelegate.listaUsuariosPorSistema(Parametro.IdArea_CATASTRO_COMERCIAL.getInt());
        ArrayList<String> listaIdsUsuario = new ArrayList<String>(1);
        for (se_TableBeanBinding_UsuariosPorSistema usuarioCat : lista) {
            int idProvinciaUsuario = usuarioCat.getProvincia();
            int idDistritoUsuario = usuarioCat.getDistrito();
            if (idProvinciaUsuario == 0 || (idProvinciaUsuario == idProvincia && (idDistritoUsuario == 0 || idDistritoUsuario == idDistrito))) {
                listaIdsUsuario.add(usuarioCat.getId_usuario());
            }
        }
        administrarAlertasDAO.guardarLoteNotificacion(idUsuario, msj, listaIdsUsuario);
    }

    public ObjetoRegistrarSuministro registrarSuministroPadre(Session s, TO_DatosGuardarSuministro to_datosGuardarSuministro, TbPredio tbPredio, TbCliente tbCliente) throws ExceptionAdministrarSuministro, Exception {
        TbConexionAgua tbConexionAgua = null;
        TbConexionDesague tbConexionDesague = null;
        TbSuministro tbSuministro;
        ObjetoRegistrarSuministro objetoRegistrarSuministro = new ObjetoRegistrarSuministro();

        TbContratoSuministro contrato = this.administrarContratoDAOLocal.buscarContrato(s, to_datosGuardarSuministro.getNumContrato());
        if (contrato == null) {
            throw new ExceptionAdministrarSuministro("NO EXISTE NUM. DE CONTRATO " + to_datosGuardarSuministro.getNumContrato());
        }
        if (administrarSuministroDAOLocal.buscarSuministroxNumContrato(s, contrato.getIdCorrNumContrato())) {
            throw new ExceptionAdministrarSuministro("YA EXISTE UN SUMINISTRO ASIGNADO CON ESE NUM. DE CONTRATO");
        }
        tbSuministro = new TbSuministro(contrato.getNumInscripcion());
        tbSuministro.setTbContratoSuministro(new TbContratoSuministro(to_datosGuardarSuministro.getNumContrato()));
        tbSuministro.setIdTipoServicioT(contrato.getIdTipoServicioT().trim());
        tbSuministro.setTbCiclo(new TbCiclo(new TbCicloPK(to_datosGuardarSuministro.getIdCiclo(), tbPredio.getTbManzana().getTbManzanaPK().getIdProvincia(), tbPredio.getTbManzana().getTbManzanaPK().getIdDistrito())));
        Long idEstablecimiento = this.administrarSolicitudesDAOLocal.buscarEstablecimientoByIdContratoSuministro(s, Long.parseLong(to_datosGuardarSuministro.getNumContrato().toString()));
        if (idEstablecimiento != null) {
            TbSolicitudClienteRucEstablecimiento tbSolicitudClienteRucEstablecimiento = administrarSolicitudesDAOLocal.buscarTbSolicitudClienteRucEstablecimiento(s, idEstablecimiento);
            if (tbSolicitudClienteRucEstablecimiento != null) {
                TbClienteRucEstablecimiento tbClienteRucEstablecimiento = new TbClienteRucEstablecimiento(tbSolicitudClienteRucEstablecimiento.getIdCorrSolicitudClienteRucEstablecimiento());
                tbClienteRucEstablecimiento.setRazonSocial(tbSolicitudClienteRucEstablecimiento.getRazonSocial());
                tbClienteRucEstablecimiento.setTbCliente(new TbCliente(tbSolicitudClienteRucEstablecimiento.getIdTipoDocumentoT(), tbSolicitudClienteRucEstablecimiento.getIdCliente()));
                tbSuministro.setTbClienteRucEstablecimiento(tbClienteRucEstablecimiento);
            }
        }
        if (to_datosGuardarSuministro.getOpDireccionReparto() == 1) {
            tbSuministro.setDireccionRepartoRecibo(tbPredio.getDireccionPredioConjunta());
        } else if (to_datosGuardarSuministro.getOpDireccionReparto() == 2) {
            tbSuministro.setDireccionRepartoRecibo(tbCliente.getTbClienteDireccion().getDireccion());
        }

        String tipoServ = tbSuministro.getIdTipoServicioT();
        Date now = new Fecha().getDate();
        if (tipoServ.equals(Parametro.IdTipoServicioT_AGUA_Y_DESAGUE.getVal()) || tipoServ.equals(Parametro.IdTipoServicioT_AGUA.getVal())) {
            tbConexionAgua = to_datosGuardarSuministro.getTbConexionAgua();
            tbConexionAgua.setFechaRegistro(now);
            TbSectorAgua tbSectorAgua = tbConexionAgua.getTbSectorAgua();
            tbSectorAgua.setTbSectorAguaPK(new TbSectorAguaPK(tbSectorAgua.getTbSectorAguaPK().getNumSectorAgua(), tbPredio.getTbManzana().getTbManzanaPK().getIdProvincia(), tbPredio.getTbManzana().getTbManzanaPK().getIdDistrito()));
        }
        if (tipoServ.equals(Parametro.IdTipoServicioT_AGUA_Y_DESAGUE.getVal()) || tipoServ.equals(Parametro.IdTipoServicioT_DESAGUE.getVal())) {
            tbConexionDesague = to_datosGuardarSuministro.getTbConexionDesague();
            tbConexionDesague.setFechaRegistro(now);
            TbSectorDesague tbSectorDesague = tbConexionDesague.getTbSectorDesague();
            tbSectorDesague.setTbSectorDesaguePK(new TbSectorDesaguePK(tbSectorDesague.getTbSectorDesaguePK().getNumSectorDesague(), tbPredio.getTbManzana().getTbManzanaPK().getIdProvincia(), tbPredio.getTbManzana().getTbManzanaPK().getIdDistrito()));
        }
        objetoRegistrarSuministro.setTbSuministro(tbSuministro);
        objetoRegistrarSuministro.setTbConexionAgua(tbConexionAgua);
        objetoRegistrarSuministro.setTbConexionDesague(tbConexionDesague);
        return objetoRegistrarSuministro;
    }

    private ObjetoRegistrarSuministro registrarSuministroSecundario(Session s, TO_DatosGuardarSuministro to_datosGuardarSuministro, TbPredio tbPredio, TbCliente tbCliente, TbSuministro suministroPadre) throws ExceptionAdministrarSuministro, Exception {
        ObjetoRegistrarSuministro objetoRegistrarSuministro = new ObjetoRegistrarSuministro();
        TbConexionAgua tbConexionAgua = null;
        TbConexionDesague tbConexionDesague = null;
        TbSuministro tbSuministro = null;

        TbContratoSuministro tbContratoSuministro = this.administrarContratoDAOLocal.buscarContrato(s, to_datosGuardarSuministro.getNumContrato());
        if (tbContratoSuministro == null) {
            throw new ExceptionAdministrarSuministro("NO EXISTE CONTRATO DE SUMINISTRO MULTIFAMILIAR PRINCIPAL");
        }
        tbSuministro = new TbSuministro(tbContratoSuministro.getNumInscripcion());
        tbSuministro.setNumInscripcionPadre(to_datosGuardarSuministro.getNumInscripcionPadre());
        tbSuministro.setTbContratoSuministro(tbContratoSuministro);
        tbSuministro.setIdTipoServicioT(tbContratoSuministro.getIdTipoServicioT().trim());
        System.out.println("*****" + suministroPadre);
        System.out.println("*******" + suministroPadre.getTbCiclo());
        tbSuministro.setTbCiclo(suministroPadre.getTbCiclo());//new TbCiclo(new TbCicloPK(1, tbPredio.getTbManzana().getTbManzanaPK().getIdProvincia(), tbPredio.getTbManzana().getTbManzanaPK().getIdDistrito())));
        Long idEstablecimiento = this.administrarSolicitudesDAOLocal.buscarEstablecimientoByIdContratoSuministro(s, Long.parseLong(to_datosGuardarSuministro.getNumContrato().toString()));
        if (idEstablecimiento != null) {
            TbSolicitudClienteRucEstablecimiento tbSolicitudClienteRucEstablecimiento = administrarSolicitudesDAOLocal.buscarTbSolicitudClienteRucEstablecimiento(s, idEstablecimiento);
            if (tbSolicitudClienteRucEstablecimiento != null) {
                TbClienteRucEstablecimiento tbClienteRucEstablecimiento = new TbClienteRucEstablecimiento(tbSolicitudClienteRucEstablecimiento.getIdCorrSolicitudClienteRucEstablecimiento());
                tbClienteRucEstablecimiento.setRazonSocial(tbSolicitudClienteRucEstablecimiento.getRazonSocial());
                tbClienteRucEstablecimiento.setTbCliente(new TbCliente(tbSolicitudClienteRucEstablecimiento.getIdTipoDocumentoT(), tbSolicitudClienteRucEstablecimiento.getIdCliente()));
                tbSuministro.setTbClienteRucEstablecimiento(tbClienteRucEstablecimiento);
            }
        }
        if (to_datosGuardarSuministro.getOpDireccionReparto() == 1) {
            tbSuministro.setDireccionRepartoRecibo(tbPredio.getDireccionPredioConjunta());
        } else if (to_datosGuardarSuministro.getOpDireccionReparto() == 2) {
            tbSuministro.setDireccionRepartoRecibo(tbCliente.getTbClienteDireccion().getDireccion());
        }

        String tipoServ = tbSuministro.getIdTipoServicioT();
        if (tipoServ.equals(Parametro.IdTipoServicioT_AGUA_Y_DESAGUE.getVal()) || tipoServ.equals(Parametro.IdTipoServicioT_AGUA.getVal())) {
            tbConexionAgua = to_datosGuardarSuministro.getTbConexionAgua();
            TbSectorAgua tbSectorAgua = tbConexionAgua.getTbSectorAgua();
            tbSectorAgua.setTbSectorAguaPK(new TbSectorAguaPK(tbSectorAgua.getTbSectorAguaPK().getNumSectorAgua(), tbPredio.getTbManzana().getTbManzanaPK().getIdProvincia(), tbPredio.getTbManzana().getTbManzanaPK().getIdDistrito()));
        }
        if (tipoServ.equals(Parametro.IdTipoServicioT_AGUA_Y_DESAGUE.getVal()) || tipoServ.equals(Parametro.IdTipoServicioT_DESAGUE.getVal())) {
            tbConexionDesague = to_datosGuardarSuministro.getTbConexionDesague();
            TbSectorDesague tbSectorDesague = tbConexionDesague.getTbSectorDesague();
            tbSectorDesague.setTbSectorDesaguePK(new TbSectorDesaguePK(tbSectorDesague.getTbSectorDesaguePK().getNumSectorDesague(), tbPredio.getTbManzana().getTbManzanaPK().getIdProvincia(), tbPredio.getTbManzana().getTbManzanaPK().getIdDistrito()));
        }
        objetoRegistrarSuministro.setTbSuministro(tbSuministro);
        objetoRegistrarSuministro.setTbConexionAgua(tbConexionAgua);
        objetoRegistrarSuministro.setTbConexionDesague(tbConexionDesague);
        return objetoRegistrarSuministro;
    }

    public ObjetoRegistrarSuministro registrarSuministroHijo(Session s, TbSuministro suministroPadre, TbPredio tbPredio, TbCliente tbCliente, TbConexionAgua tbConexionAgua, TbConexionDesague tbConexionDesague) throws ExceptionAdministrarSuministro, Exception {
        ObjetoRegistrarSuministro objetoRegistrarSuministro = new ObjetoRegistrarSuministro();
        TbSuministro tbSuministroNuevo = null;

        TbContratoSuministro tbContratoSuministro = this.administrarContratoDAOLocal.buscarContratoPorNumInscrip(s, suministroPadre.getNumInscripcion());
        if (tbContratoSuministro == null) {
            throw new ExceptionAdministrarSuministro("NO EXISTE CONTRATO DE SUMINISTRO MULTIFAMILIAR PRINCIPAL");
        }
        tbSuministroNuevo = new TbSuministro(tbContratoSuministro.getNumInscripcion());
        tbSuministroNuevo.setNumInscripcionPadre(suministroPadre.getNumInscripcion());
        tbSuministroNuevo.setTbContratoSuministro(tbContratoSuministro);
        Long idEstablecimiento = this.administrarSolicitudesDAOLocal.buscarEstablecimientoByIdContratoSuministro(s, Long.parseLong(tbContratoSuministro.getIdCorrNumContrato().toString()));
        if (idEstablecimiento != null) {
            TbSolicitudClienteRucEstablecimiento tbSolicitudClienteRucEstablecimiento = administrarSolicitudesDAOLocal.buscarTbSolicitudClienteRucEstablecimiento(s, idEstablecimiento);
            if (tbSolicitudClienteRucEstablecimiento != null) {
                TbClienteRucEstablecimiento tbClienteRucEstablecimiento = new TbClienteRucEstablecimiento(tbSolicitudClienteRucEstablecimiento.getIdCorrSolicitudClienteRucEstablecimiento());
                tbClienteRucEstablecimiento.setRazonSocial(tbSolicitudClienteRucEstablecimiento.getRazonSocial());
                tbClienteRucEstablecimiento.setTbCliente(new TbCliente(tbSolicitudClienteRucEstablecimiento.getIdTipoDocumentoT(), tbSolicitudClienteRucEstablecimiento.getIdCliente()));
                tbSuministroNuevo.setTbClienteRucEstablecimiento(tbClienteRucEstablecimiento);
            }
        }
        tbSuministroNuevo.setIdOrigenT(suministroPadre.getIdOrigenT());
        tbSuministroNuevo.setIdTipoServicioT(suministroPadre.getIdTipoServicioT());
        tbSuministroNuevo.setTbCiclo(suministroPadre.getTbCiclo());
        tbSuministroNuevo.setDireccionRepartoRecibo(suministroPadre.getDireccionRepartoRecibo());
        objetoRegistrarSuministro.setTbSuministro(tbSuministroNuevo);
        objetoRegistrarSuministro.setTbConexionAgua(tbConexionAgua);
        objetoRegistrarSuministro.setTbConexionDesague(tbConexionDesague);
        return objetoRegistrarSuministro;
    }

    private TbCliente verificarClienteRegSuministro(Session s, int opTitularDireccion, int opTitular, TbPredio tbPredio, TbClienteDireccion TOtbClienteDireccion, TbCliente TOtbCliente) throws Exception {
        TbClienteDireccion tbClienteDireccion = null;
        TbCliente tbCliente = null;
        switch (opTitular) {
            case 0: {
                tbCliente = TOtbCliente;
                tbClienteDireccion = verificarClienteDirRegSuministro(opTitularDireccion, TOtbClienteDireccion, tbPredio);
                tbCliente.setTbClienteDireccion(tbClienteDireccion);
                break;
            }
            case 1: {
                tbCliente = this.administrarClienteDAOLocal.buscarCliente(s, TOtbCliente.getTbClientePK());
                break;
            }
            case 2: {
                tbCliente = new TbCliente();
                tbCliente.setNombreCliente(tbPredio.getTbPredioTitular().getNombre());
                tbCliente.setApellidoPaterno(tbPredio.getTbPredioTitular().getApellidoPaterno());
                tbCliente.setApellidoMaterno(tbPredio.getTbPredioTitular().getApellidoMaterno());
                tbCliente.setFlagDescuentoPlanilla(Boolean.FALSE);
                tbCliente.setRecibirEnCorreo(Boolean.FALSE);
                tbCliente.setTbClientePK(new TbClientePK(tbPredio.getTbPredioTitular().getIdTipoDocumentoT(), tbPredio.getTbPredioTitular().getIdCliente()));
                tbClienteDireccion = verificarClienteDirRegSuministro(opTitularDireccion, TOtbClienteDireccion, tbPredio);
                tbCliente.setTbClienteDireccion(tbClienteDireccion);
                break;
            }
        }
        return tbCliente;
    }

    public TbCliente verificarClienteRegSuministro(int opTitularDireccion, int opTitular, TbPredio tbPredio, TbClienteDireccion TOtbClienteDireccion, TbCliente TOtbCliente) throws Exception {
        Session s = null;
        TbCliente tbCliente = null;
        try {
            s = Sesion.getSesionComercial();
            tbCliente = verificarClienteRegSuministro(s, opTitularDireccion, opTitular, tbPredio, TOtbClienteDireccion, TOtbCliente);
        } finally {
            Sesion.cerrarSession(s);
        }
        return tbCliente;
    }

    public TbClienteDireccion verificarClienteDirRegSuministro(int opTitularDireccion, TbClienteDireccion TOtbClienteDireccion, TbPredio tbPredio) {
        TbClienteDireccion tbClienteDireccion = null;
        switch (opTitularDireccion) {
            case 0: {
                tbClienteDireccion = TOtbClienteDireccion;
                break;
            }
            case 1: {
                tbClienteDireccion = new TbClienteDireccion();
                tbClienteDireccion.setIdProvincia(tbPredio.getTbPredioDireccion().getIdProvincia());
                tbClienteDireccion.setIdDistrito(tbPredio.getTbPredioDireccion().getIdDistrito());
                tbClienteDireccion.setNumZona(tbPredio.getTbPredioDireccion().getTbZona().getNumZona());
                tbClienteDireccion.setNumVia(tbPredio.getTbPredioDireccion().getTbVia().getNumVia());
                tbClienteDireccion.setManzana(tbPredio.getTbPredioDireccion().getManzana());
                tbClienteDireccion.setLote(tbPredio.getTbPredioDireccion().getLote());
                tbClienteDireccion.setNroMunicipal(tbPredio.getTbPredioDireccion().getNumero());
                tbClienteDireccion.setNroDepartamento(tbPredio.getTbPredioDireccion().getNroDepartamento());
                tbClienteDireccion.setReferencia(tbPredio.getTbPredioDireccion().getReferencia());
                tbClienteDireccion.setDireccion(tbPredio.getDireccionPredioConjunta());
                break;
            }
        }
        return tbClienteDireccion;
    }

    private List<TO_TableBeanBinding_UnidadUso> verificarUnidUsoRegSuministro(Session s, JSONArray arrayUnidUso, TbPredio tbPredio, TbCliente tbCliente) throws Exception {
        List<TO_TableBeanBinding_UnidadUso> ListTOUnidadUso = new ArrayList<TO_TableBeanBinding_UnidadUso>();
        if (arrayUnidUso != null) {
            int cantProrrateoNoManual = 0;
            double sumProrrateoManual = 0;
            double prorrateo;
//            for (int j = 0; j < arrayUnidUso.size(); j++) {
//                JSONObject objUnidUso1 = arrayUnidUso.getJSONObject(j);
//                if (!objUnidUso1.getBoolean("prorrateoManual")) {
//                    cantProrrateoNoManual++;
//                } else {
//                    sumProrrateoManual += objUnidUso1.getDouble("prorrateo");
//                }
//            }
//            prorrateo = (100 - sumProrrateoManual) / cantProrrateoNoManual;
            for (int i = 0; i < arrayUnidUso.size(); i++) {
                TO_TableBeanBinding_UnidadUso TOUnidadUso = new TO_TableBeanBinding_UnidadUso();
                JSONObject objUnidUso = arrayUnidUso.getJSONObject(i);
                TbUnidadUso tbUnidUso = new TbUnidadUso();
                tbUnidUso.setNumHabitantes(objUnidUso.getInt("numHabitantes"));
                String idCIIU = objUnidUso.getString("idCIIU");
                tbUnidUso.setIdCiiuT((idCIIU == null || idCIIU.trim().isEmpty()) ? null : idCIIU);
                tbUnidUso.setProrrateo(objUnidUso.getDouble("prorrateo"));
                tbUnidUso.setFlagTemporal(objUnidUso.getBoolean("flagTemporal"));
                tbUnidUso.setDuracion(objUnidUso.getInt("duracion"));
//                if (objUnidUso.getBoolean("prorrateoManual")) {
//                    tbUnidUso.setProrrateo(objUnidUso.getDouble("prorrateo"));
//                } else {
//                    tbUnidUso.setProrrateo(prorrateo);
//                }
                tbUnidUso.setIdDistrito(tbPredio.getTbPredioDireccion().getIdDistrito());
                tbUnidUso.setIdProvincia(tbPredio.getTbPredioDireccion().getIdProvincia());
                tbUnidUso.setIdTipoConsumoT(objUnidUso.getString("idTipoConsumo"));
                tbUnidUso.setTbCategoria(new TbCategoria(objUnidUso.getLong("idCategoria")));
                tbUnidUso.setVigente(Boolean.TRUE);
                if (objUnidUso.getString("volAsig") != null && objUnidUso.getString("volAsig").trim().length() > 0) {
                    TbAmbitoTarifarioCategoriaVolumenesAsignados tbAmbitoTarifarioCategoriaVolumenesAsignados = (TbAmbitoTarifarioCategoriaVolumenesAsignados) s.getNamedQuery("TbAmbitoTarifarioCategoriaVolumenesAsignados.findByIdCorrCategoriaVolumenAsignado").setLong("idCorrCategoriaVolumenAsignado", objUnidUso.getLong("volAsig")).uniqueResult();
                    tbUnidUso.setTbAmbitoTarifarioCategoriaVolumenesAsignados(tbAmbitoTarifarioCategoriaVolumenesAsignados);
                }
                TbUnidadUsoCliente tbUnidadUsoCliente = new TbUnidadUsoCliente();
                TbClienteDireccion tbClienteDireccionUU;
                TbCliente tbclienteUU = null;
                JSONObject objUnidUsoClienteDir = JSONObject.fromObject(objUnidUso.get("objClienteDirUnidUso"));
                JSONObject objUnidUsoCliente = JSONObject.fromObject(objUnidUso.get("objClienteUnidUso"));
                switch (objUnidUsoCliente.getInt("opClienteUU")) {
                    case 0: { //nuevo                            
                        tbclienteUU = (TbCliente) JSONObject.toBean(objUnidUsoCliente, TbCliente.class);
                        tbclienteUU.setApellidoMaterno(tbclienteUU.getApellidoMaterno().toUpperCase());
                        tbclienteUU.setApellidoPaterno(tbclienteUU.getApellidoPaterno().toUpperCase());
                        tbclienteUU.setNombreCliente(tbclienteUU.getNombreCliente().toUpperCase());
                        tbClienteDireccionUU = verificarClienteDirUURegSuministro(objUnidUsoClienteDir.getInt("opClienteDirUU"), objUnidUsoClienteDir,
                                tbPredio, tbCliente);
                        tbclienteUU.setTbClienteDireccion(tbClienteDireccionUU);
                        break;
                    }
                    case 1: { //encontro
                        TbCliente tbcliente = (TbCliente) JSONObject.toBean(objUnidUsoCliente, TbCliente.class);
                        tbclienteUU = this.administrarClienteDAOLocal.buscarCliente(s, tbcliente.getTbClientePK());
                        break;
                    }
                    case 2: {//igual a titular Suministro                            
                        TbPredioTitular tbPredioTitular = tbPredio.getTbPredioTitular();
                        tbclienteUU = new TbCliente(tbPredioTitular.getIdTipoDocumentoT(), tbPredioTitular.getIdCliente().trim());
                        tbclienteUU.setNombreCliente(tbPredioTitular.getNombre().toUpperCase());
                        tbclienteUU.setApellidoMaterno(tbPredioTitular.getApellidoMaterno() != null ? tbPredioTitular.getApellidoMaterno().toUpperCase() : null);
                        tbclienteUU.setApellidoPaterno(tbPredioTitular.getApellidoMaterno() != null ? tbPredioTitular.getApellidoMaterno().toUpperCase() : null);
                        tbclienteUU.setFlagDescuentoPlanilla(Boolean.FALSE);
                        tbclienteUU.setRecibirEnCorreo(Boolean.FALSE);
                        tbClienteDireccionUU = verificarClienteDirUURegSuministro(objUnidUsoClienteDir.getInt("opClienteDirUU"), objUnidUsoClienteDir,
                                tbPredio, tbCliente);
                        tbclienteUU.setTbClienteDireccion(tbClienteDireccionUU);
                        break;
                    }
                }
                if (tbclienteUU == null) {
                    throw new ExceptionAdministrarSuministro("NO EXISTE CLIENTE DE LA UNIDAD DE USO");
                }
                tbUnidadUsoCliente.setTbCliente(tbclienteUU);
                tbUnidadUsoCliente.setFechaAlta(Calendar.getInstance().getTime());
                tbUnidadUsoCliente.setHabilitado(Boolean.TRUE);
                TOUnidadUso.setTbUnidadUso(tbUnidUso);
                TOUnidadUso.setTbUnidadUsoCliente(tbUnidadUsoCliente);
                ListTOUnidadUso.add(TOUnidadUso);
            }
        }
        return ListTOUnidadUso;
    }

    public List<TO_TableBeanBinding_UnidadUso> verificarUnidUsoRegSuministro(JSONArray arrayUnidUso, TbPredio tbPredio, TbCliente tbCliente) throws Exception {
        List<TO_TableBeanBinding_UnidadUso> listTOUnidadUso = new ArrayList<TO_TableBeanBinding_UnidadUso>();
        Session s = null;
        try {
            s = Sesion.getSesionComercial();
            listTOUnidadUso = verificarUnidUsoRegSuministro(s, arrayUnidUso, tbPredio, tbCliente);
        } finally {
            Sesion.cerrarSession(s);
        }
        return listTOUnidadUso;
    }

    public TbClienteDireccion verificarClienteDirUURegSuministro(int opClienteDirUU, JSONObject objUnidUsoClienteDir, TbPredio tbPredio, TbCliente tbCliente) {
        TbClienteDireccion tbClienteDireccionUU = null;
        switch (opClienteDirUU) {
            case 0: { //nuevo
                tbClienteDireccionUU = (TbClienteDireccion) JSONObject.toBean(objUnidUsoClienteDir, TbClienteDireccion.class);
                tbClienteDireccionUU.setDireccion((tbClienteDireccionUU.getDireccion().isEmpty()) ? null : tbClienteDireccionUU.getDireccion().toUpperCase());
                tbClienteDireccionUU.setManzana((tbClienteDireccionUU.getManzana().isEmpty()) ? null : tbClienteDireccionUU.getManzana());
                tbClienteDireccionUU.setReferencia((tbClienteDireccionUU.getReferencia().isEmpty()) ? null : tbClienteDireccionUU.getReferencia());
                break;
            }
            case 1: { //igual a direccion suministro
                TbPredioDireccion tbPredioDireccion = tbPredio.getTbPredioDireccion();
                tbClienteDireccionUU = new TbClienteDireccion();
                tbClienteDireccionUU.setDireccion(tbPredio.getDireccionPredioConjunta());
                tbClienteDireccionUU.setIdProvincia(tbPredioDireccion.getIdProvincia());
                tbClienteDireccionUU.setIdDistrito(tbPredioDireccion.getIdDistrito());
                tbClienteDireccionUU.setNumZona(tbPredioDireccion.getTbZona().getNumZona());
                tbClienteDireccionUU.setNumVia(tbPredioDireccion.getTbVia().getNumVia());
                tbClienteDireccionUU.setLote((tbPredioDireccion.getLote() != null) ? tbPredioDireccion.getLote() : null);
                tbClienteDireccionUU.setManzana((tbPredioDireccion.getManzana() != null) ? tbPredioDireccion.getManzana() : null);
                tbClienteDireccionUU.setNroMunicipal((tbPredioDireccion.getNumero() != null) ? tbPredioDireccion.getNumero() : null);
                break;
            }
            case 2: { //igual a direccion cliente
                tbClienteDireccionUU = tbCliente.getTbClienteDireccion();
            }
        }
        return tbClienteDireccionUU;
    }

    public void evaluarSuministro(int tipoSuministro, TbSuministro tbSuministro, TbPredio tbPredio, TbCliente tbCliente,
            TbConexionAgua tbConexionAgua, TbConexionDesague tbConexionDesague, List<TO_TableBeanBinding_UnidadUso> listTbUnidUso) {

        if (tbSuministro == null) {
            throw new NullPointerException("EXCEPCI&Oacute;N: EL SUMINISTRO ES NULO");
        }
        if (tbPredio == null) {
            throw new NullPointerException("EXCEPCI&Oacute;N: EL PREDIO ES NULO");
        }
        if (tbCliente == null) {
            throw new NullPointerException("EXCEPCI&Oacute;N: CLIENTE PARA SUMINISTRO_TITULAR ES NULO");
        }
        if (tipoSuministro == Parametro.IdTipoSuministroT_UNIFAMILIAR.getInt() || tipoSuministro == Parametro.IdTipoSuministroT_MULTIFAMILIAR_PRINCIPAL.getInt() || tipoSuministro == Parametro.IdTipoSuministroT_MULTIFAMILIAR_SECUNDARIA.getInt()) {
            if (tbSuministro.getIdTipoServicioT().equals(Parametro.IdTipoServicioT_AGUA_Y_DESAGUE.toString()) || tbSuministro.getIdTipoServicioT().equals(Parametro.IdTipoServicioT_AGUA.toString())) {
                if (tbConexionAgua == null) {
                    throw new NullPointerException("EXCEPCI&Oacute;N: LA CONEXI&Oacute;N DE AGUA ES NULA");
                }
            }
            if (tbSuministro.getIdTipoServicioT().equals(Parametro.IdTipoServicioT_AGUA_Y_DESAGUE.toString()) || tbSuministro.getIdTipoServicioT().equals(Parametro.IdTipoServicioT_DESAGUE.toString())) {
                if (tbConexionDesague == null) {
                    throw new NullPointerException("EXCEPCI&Oacute;N: LA CONEXI&Oacute;N DE DESAG&Uuml;E ES NULA");
                }
            }
        }
        if (tipoSuministro == Parametro.IdTipoSuministroT_UNIFAMILIAR.getInt() || tipoSuministro == Parametro.IdTipoSuministroT_MULTIFAMILIAR_SECUNDARIA.getInt()) {
            if (listTbUnidUso == null) {
                throw new NullPointerException("EXCEPCI&Oacute;N: LISTA DE UNIDADES DE USO ES NULA");
            }
            if (listTbUnidUso.isEmpty()) {
                throw new IllegalArgumentException("EXCEPCI&Oacute;N: LISTA DE UNIDADES ESTÁ VACÍA");
            }
            if (tipoSuministro == Parametro.IdTipoSuministroT_MULTIFAMILIAR_SECUNDARIA.getInt()) {
//                if (listTbUnidUso.size() != 1) {
//                    throw new IllegalArgumentException("EXCEPCI&Oacute;N: EL SUMINISTRO SECUNDARIO DEBE TENER SOLO UNA UNIDAD DE USO");
//                }
            }
        }
    }

    @Override
    public boolean poseePredioContrato_Suministro(int numContrato) throws ExceptionAdministrarSuministro, Exception {
        boolean b = false;
        Session s = null;
        try {
            s = Sesion.getSesionComercial();
            TbContratoSuministro tbContratoSuministro = administrarContratoDAOLocal.buscarContrato(s, numContrato);
            if (tbContratoSuministro != null) {
                if (administrarSuministroDAOLocal.buscarSuministroxNumContrato(s, numContrato)) {
                    throw new ExceptionAdministrarSuministro("YA EXISTE UN SUMINISTRO ASIGNADO CON ESE NUM. DE CONTRATO");
                }
                Long numSolInicial = administrarSolicitudesDAOLocal.buscarNumSolInicial_Contrato(s, numContrato);
                if (numSolInicial == null) {
                    throw new ExceptionAdministrarSuministro("NO EXISTE SOLICITUD DE SERVICIO ASOCIADA AL NUM. DE CONTRATO");
                }
                ca_TableBeanBinding_BuscarSolicitud_Fact sol = administrarFactibilidadDAOLocal.buscarSolicitud_Fact(s, numSolInicial);
                if (sol == null) {
                    throw new ExceptionAdministrarSuministro("NO EXISTE SOLICITUD DE SERVICIO PARA NUM CONTRATO : " + numContrato);
                }
                Long numFactibilidad = administrarFactibilidadDAOLocal.buscarNumFactibilidadPorNumSolicitud(s, numSolInicial);
                if (numFactibilidad == null) {
                    throw new ExceptionAdministrarSuministro("NO EXISTE FACTIBILIDAD PARA LA SOLICITUD DEL CONTRATO");
                }
                TbPredio tbPredio = administrarPredioDAOLocal.buscarPredioxNumFactibilidad(s, numFactibilidad);

                if (tbPredio != null) {
                    throw new ExceptionAdministrarSuministro("YA SE HA REGISTRADO UN PREDIO PARA EL CONTRATO: " + numContrato);
                }
            }
        } catch (RuntimeException r) {
            b = true;
            throw r;
        } finally {
            Sesion.cerrarSession(s);
        }
        return b;
    }

    /**
     * *****************************
     */
    @Override
    public TO_SuministroHeader buscarContrato_Suministro(int numContrato, int tipoSuministro) throws ExceptionAdministrarSuministro, Exception {
        TO_SuministroHeader tO_SuministroHeader = null;
        Session s = null;
        try {
            s = Sesion.getSesionComercial();
            TbContratoSuministro tbContratoSuministro = administrarContratoDAOLocal.buscarContrato(s, numContrato);
            if (tbContratoSuministro != null) {
                if (administrarSuministroDAOLocal.buscarSuministroxNumContrato(s, numContrato)) {
                    throw new ExceptionAdministrarSuministro("YA EXISTE UN SUMINISTRO ASIGNADO CON ESE NUM. DE CONTRATO");
                }
                Long numSolInicial = administrarSolicitudesDAOLocal.buscarNumSolInicial_Contrato(s, numContrato);
                if (numSolInicial == null) {
                    throw new ExceptionAdministrarSuministro("NO EXISTE SOLICITUD DE SERVICIO ASOCIADA AL NUM. DE CONTRATO");
                }
                ca_TableBeanBinding_BuscarSolicitud_Fact sol = administrarFactibilidadDAOLocal.buscarSolicitud_Fact(s, numSolInicial);
                if (sol == null) {
                    throw new ExceptionAdministrarSuministro("NO EXISTE SOLICITUD DE SERVICIO PARA NUM CONTRATO : " + numContrato);
                }
                TbReciboColateral tbReciboColateral = this.consultaMACDAOLocal.buscarReciboColateral(s, tbContratoSuministro.getNumSolicitud());

                //Un contrato ahora puede generarse a partir de una solicitud que no genero colateral
                /*if (tbReciboColateral == null) {
                 throw new ExceptionAdministrarSuministro("NO EXISTE RECIBO COLATERAL  ASOCIADO AL NUM. DE CONTRATO");
                 }*/
                if (tbReciboColateral != null) {
                    if (tbReciboColateral.getIdEstadoReciboT() == Long.parseLong(Parametro.IdEstadoPagoRC_PENDIENTE.getVal())) {
                        throw new ExceptionAdministrarSuministro("EL RECIBO DEL CONTRATO NO HA SIDO CANCELADO ");
                    }
                    if (tbReciboColateral.getIdEstadoReciboT() == Long.parseLong(Parametro.IdEstadoPagoRC_ANULADO.getVal())) {
                        throw new ExceptionAdministrarSuministro("EL RECIBO DEL CONTRATO HA SIDO ANULADO ");
                    }
                }
                if (tbContratoSuministro.getIdFormaPagoT().equals(Parametro.IdFormaPagoT_CREDITO.getVal())) {
                    //VERIFICAMOS QUE LA NOTA SEA CANCELADA Y NO TRAIGA LAS ANULADA
                    TbNota tbNota = (TbNota) s.getNamedQuery("TbNota.findByNumInscripcionNotaPagada").setLong("numInscripcion", tbContratoSuministro.getNumInscripcion()).setShort("idEstadoNotaT", Short.valueOf(Parametro.IdEstadoPagoN_CANCELADO.getVal())).uniqueResult();
                    if (tbNota == null) {
                        throw new ExceptionAdministrarSuministro("NO EXISTE NOTA DE PAGO ASOCIADA AL NUM. DE CONTRATO");
                    }
                    if (tbNota.getIdEstadoNotaT() == (short) Parametro.IdEstadoPagoN_PENDIENTE.getInt()) {
                        throw new ExceptionAdministrarSuministro("LA NOTA DE PAGO DEL CONTRATO NO HA SIDO CANCELADA ");
                    }
                    if (tbNota.getIdEstadoNotaT() == (short) Parametro.IdEstadoPagoN_ANULADO.getInt()) {
                        throw new ExceptionAdministrarSuministro("LA NOTA DE PAGO DEL CONTRATO HA SIDO ANULADA ");
                    }
                }
                Long numFactibilidad = administrarFactibilidadDAOLocal.buscarNumFactibilidadPorNumSolicitud(s, numSolInicial);
                if (numFactibilidad == null) {
                    throw new ExceptionAdministrarSuministro("NO EXISTE FACTIBILIDAD PARA LA SOLICITUD DEL CONTRATO");
                }
                TbPredio tbPredio = administrarPredioDAOLocal.buscarPredioxNumFactibilidad(s, numFactibilidad);
//                TbPredio tbPredio = administrarPredioDAOLocal.buscarPredioxNumFactibilidad(s, numFactibilidad);
//
//                if (Parametro.IdTipoSuministroT_MULTIFAMILIAR_SECUNDARIA.getInt() == tipoSuministro) {
//                    if (tbPredio != null) {
//                        throw new ExceptionAdministrarSuministro("YA SE HA REGISTRADO UN PREDIO PARA EL CONTRATO: " + numContrato);
//                    }
//                } else {
//                    if (tbPredio == null) {
//                        throw new ExceptionAdministrarSuministro("NO EXISTE PREDIO ASIGNADO PARA EL REGISTRO DE SUMINISTRO ");
//                    }
//                }
                if (Parametro.IdTipoSuministroT_MULTIFAMILIAR_SECUNDARIA.getInt() != tipoSuministro) {
                    if (tbPredio == null) {
                        boolean buscarNumInscripcion = administrarPredioDAOLocal.buscarNumInscripcion_x_NumFactibilidad(s, numFactibilidad);
                        String mensaje = "NO EXISTE PREDIO ASIGNADO PARA EL REGISTRO DE SUMINISTRO";
                        if (buscarNumInscripcion) {
                            mensaje += ", SOLICITUD DE SERVICIO PROVIENE DE SUMINISTRO EXISTENTE";
                        }
                        throw new ExceptionAdministrarSuministro(mensaje);
                    }
                    TbPredioTitular tbPredioTitular = tbPredio.getTbPredioTitular();
                    if (tbPredioTitular == null) {
                        throw new ExceptionAdministrarSuministro("NO SE HA ASIGNADO UN TITULAR AL PREDIO N&Uacute;MERO " + tbPredio.getNumPredio());
                    }
                    int id_prov = tbPredio.getTbManzana().getTbManzanaPK().getIdProvincia();
                    int id_dist = tbPredio.getTbManzana().getTbManzanaPK().getIdDistrito();
                    List<TbCiclo> listaCiclos = administrarTablasDAOLocal.listarCiclos(s, id_prov, id_dist);
                    if (listaCiclos == null || listaCiclos.isEmpty()) {
                        throw new ExceptionAdministrarSuministro("NO HAY CICLOS PARA LA PROVINCIA-DISTRITO DEL NUEVO SUMINISTRO");
                    }
                }
                TbFactibilidad tbFactibilidad = (TbFactibilidad) s.createCriteria(TbFactibilidad.class).add(Restrictions.eq("numFactibilidad", numFactibilidad))
                        .uniqueResult();
                TbOficioRpta tbOficioRpta = (TbOficioRpta) s.createCriteria(TbOficioRpta.class).add(Restrictions.eq("tbFactibilidad", tbFactibilidad)).add(Restrictions.eq("flagAnulado", false))
                        .uniqueResult();
                if (tbOficioRpta == null) {
                    throw new exceptions.ExcepcionSolicitudByContrato("NO SE ENCONTRÓ OFICIO DE RESPUESTA PARA FACTIBILIDAD Nro " + tbFactibilidad.getNumFactibilidad());
                }
                //Validar la autorizacion de rotura de pavimento
                if (tbOficioRpta.getFlagTieneServicioRoturaPavimento()) {
                    if (tbOficioRpta.getCorrCartaMunicipalidadRoturaPavimento() != null) {
                        if (tbOficioRpta.getFlagAutorizaRoturaPavimento() == null) {
                            throw new ExceptionComercial("NO SE HA REGISTRADO LA RESPUESTA DE LA MUNICIPALIDAD PARA CARTA Nro " + String.format("%04d", tbOficioRpta.getCorrCartaMunicipalidadRoturaPavimento()) + "-" + tbOficioRpta.getTbOficioRptaPK().getOficioAnio() + " SOBRE LA ROTURA DE PAVIMENTO.");
                        }
                        if (!tbOficioRpta.getFlagAutorizaRoturaPavimento()) {
                            throw new ExceptionComercial("LA MUNICIPALIDAD NO HA AUTORIZADO LA ROTURA DE PAVIMENTO. ");
                        }
                    } else {
                        throw new ExceptionComercial("OFICIO DE RESPUESTA N&deg; " + String.format("%04d", tbOficioRpta.getOficioNumLocal()) + "-" + tbOficioRpta.getTbOficioRptaPK().getOficioAnio() + " NO HA ENVIADO CARTA DE ROTURA DE PAVIMENTO A LA MUNICIPALIDAD");
                    }
                }
                verlog.debug("numSol: " + tbContratoSuministro.getNumSolicitud());
                TbSeguimientoSolicitudServicio ultimo = administrarSolicitudesDAOLocal.buscarUltimoSeguimientoSolicitudServicio(s, tbContratoSuministro.getNumSolicitud());
                boolean estaEnCatastro = Parametro.IdArea_CATASTRO_COMERCIAL.compare(ultimo.getIdAreaSiguienteT());
                if (!estaEnCatastro) {
                    throw new ExcepcionSolicitudByContrato("SOLICITUD SERVICIO NUM. " + tbContratoSuministro.getNumSolicitud() + ", DEBE SER DERIVADA A CATASTRO");
                }
                servicioUsuario.verificarUsuarioProvDist(sol.getProvincia(), sol.getDistrito());
                tO_SuministroHeader = new TO_SuministroHeader();
                tO_SuministroHeader.setDescTipoServFact(myServicioDescObjetoTipo.getDescObjeto(NombreTabla.tipo_servicio, tbContratoSuministro.getIdTipoServicioT()));
                tO_SuministroHeader.setNumFactibilidad(numFactibilidad);
                tO_SuministroHeader.setNombreCliente(sol.getCodigo() + " - " + sol.getNombre());
                tO_SuministroHeader.setDireccionPredio(sol.getDireccion());
                tO_SuministroHeader.setDescTipoServicio(sol.getServicios());
                tO_SuministroHeader.setNumSolicitud(numSolInicial);
            }
        } catch (ExceptionAdministrarSuministro ea) {
            throw ea;
        } catch (Exception e) {
            throw e;
        } finally {
            Sesion.cerrarSession(s);
        }
        return tO_SuministroHeader;
    }

    @Override
    public TbContratoSuministro buscarContrato(int numContrato) throws Exception {
        Session s = null;
        TbContratoSuministro tbContratoSuministro = null;
        try {
            s = Sesion.getSesionComercial();
            tbContratoSuministro = administrarContratoDAOLocal.buscarContrato(s, numContrato);
        } finally {
            Sesion.cerrarSession(s);
        }
        return tbContratoSuministro;

    }

    @Override
    public boolean actualizarAllSuministro(ObjetoRegistrarSuministro objetoRegistrarSuministro, String cod_catastral_antig) throws NullPointerException, IllegalArgumentException, Exception {
        evaluarSuministro(objetoRegistrarSuministro);
        Session s = Sesion.getSesionComercial();
        administrarSuministroDAOLocal.ActualizarAllSuministro(s, objetoRegistrarSuministro.getTbSuministro(),
                objetoRegistrarSuministro.getTbConexionAgua(), objetoRegistrarSuministro.getTbConexionDesague(),
                objetoRegistrarSuministro.getListaTO_TableBeanBinding_UnidadUso(), objetoRegistrarSuministro.getTbSuministroTitular(), cod_catastral_antig);
        return true;
    }

    @Override
    public String buscarMedidorAsignado(Long num_inscripcion) throws Exception {
        Session s = null;
        String cad = null;
        try {
            s = Sesion.getSesionComercial();
            cad = administrarSuministroDAOLocal.buscarMedidorAsignado(s, num_inscripcion);
        } catch (Exception e) {
            throw e;
        } finally {
            Sesion.cerrarSession(s);
        }
        return cad;
    }

    @Override
    public boolean actualizarSuministro(ObjetoRegistrarSuministro objetoRegistrarSuministro) throws NullPointerException, IllegalArgumentException, Exception {
        TbConexionAgua tbConexionAgua = objetoRegistrarSuministro.getTbConexionAgua();
        Session s = null;
        Transaction tx = null;
        try {
            s = Sesion.getSesionComercial();
            if (tbConexionAgua != null) {
                tx = s.beginTransaction();
                tx.begin();
                s.update(tbConexionAgua);
                Query q = s.createQuery("FROM TbDetalleClienteMedidorHistorico where numInscripcion=? order by numDetalle desc").setLong(0, tbConexionAgua.getNumInscripcion()).setMaxResults(1);
                TbDetalleClienteMedidorHistorico tbDetalleClienteMedidorHistorico = (TbDetalleClienteMedidorHistorico) q.uniqueResult();
                if (tbDetalleClienteMedidorHistorico != null) {
                    TbClienteMedidorHistorico tbClienteMedidorHistorico = tbDetalleClienteMedidorHistorico.getTbClienteMedidorHistorico();
                    if (tbClienteMedidorHistorico.getVigente()) {
                        tbDetalleClienteMedidorHistorico.setIdUbicacionMedidorT(tbConexionAgua.getIdUbicacionCajaAguaT());
                        tbDetalleClienteMedidorHistorico.setIdEstadoCajaMedidorT(tbConexionAgua.getIdMaterialMarcoTapaT());
                        tbDetalleClienteMedidorHistorico.setIdTipoCajaT(tbConexionAgua.getIdMaterialCajaAguaT());
                        s.update(tbDetalleClienteMedidorHistorico);
                    }
                }
                s.flush();
                tx.commit();
            }
        } catch (Exception e) {
            if (tx != null) {
                tx.rollback();
            }
            throw new Exception("EXCEPCI&Oacute;N: NO SE PUDO ACTUALIZAR LA CONEXI&Oacute;N DE AGUA - " + e.getMessage());
        } finally {
            Sesion.cerrarSession(s);
        }
        s = Sesion.getSesionComercial();
        TbConexionDesague tbConexionDesague = objetoRegistrarSuministro.getTbConexionDesague();
        try {
            if (tbConexionDesague != null) {
                administrarSuministroDAOLocal.actualizarConexionDesague(s, tbConexionDesague);
            }
        } catch (Exception e) {
            throw new Exception("EXCEPCI&Oacute;N: NO SE PUDO ACTUALIZAR LA CONEXI&Oacute;N DE DESAG&Uuml;E - " + e.getMessage());
        } finally {
            Sesion.cerrarSession(s);
        }
        s = Sesion.getSesionComercial();
        TbSuministro tbSuministro = objetoRegistrarSuministro.getTbSuministro();
        try {
            if (tbSuministro != null) {
                administrarSuministroDAOLocal.actualizarSuministro(s, tbSuministro);
            }
        } catch (Exception e) {
            throw new Exception("EXCEPCI&Oacute;N: NO SE PUDO ACTUALIZAR SUMINISTRO - " + e.getMessage());
        } finally {
            Sesion.cerrarSession(s);
        }
        return true;
    }

    public void evaluarSuministro(ObjetoRegistrarSuministro objetoRegistrarSuministro) throws NullPointerException, IllegalArgumentException {
        int tipoSuministro = Integer.parseInt(objetoRegistrarSuministro.getTbSuministro().getIdTipoSuministroT());
        if (objetoRegistrarSuministro == null) {
            throw new NullPointerException("EXCEPCI&Oacute;N: OBJETO REGISTRAR SUMINISTRO ES NULO");
        }
        if (objetoRegistrarSuministro.getTbSuministro() == null) {
            throw new NullPointerException("EXCEPCI&Oacute;N: EL SUMINISTRO ES NULO");
        }
        if (objetoRegistrarSuministro.getTbPredio() == null) {
            throw new NullPointerException("EXCEPCI&Oacute;N: EL PREDIO ES NULO");
        }
        if (objetoRegistrarSuministro.getTbSuministroTitular() == null) {
            throw new NullPointerException("EXCEPCI&Oacute;N: SUMINISTRO_TITULAR ES NULO");
        }
        if (tipoSuministro == Parametro.IdTipoSuministroT_UNIFAMILIAR.getInt() || tipoSuministro == Parametro.IdTipoSuministroT_MULTIFAMILIAR_PRINCIPAL.getInt() || tipoSuministro == Parametro.IdTipoSuministroT_MULTIFAMILIAR_SECUNDARIA.getInt()) {
            if (objetoRegistrarSuministro.getTbConexionAgua() == null && objetoRegistrarSuministro.getTbConexionDesague() == null) {
                throw new NullPointerException("EXCEPCI&Oacute;N: LAS CONEXIONES SON NULAS");
            }
        }
        if (tipoSuministro == Parametro.IdTipoSuministroT_UNIFAMILIAR.getInt() || tipoSuministro == Parametro.IdTipoSuministroT_MULTIFAMILIAR_SECUNDARIA.getInt()) {
            if (objetoRegistrarSuministro.getListaTO_TableBeanBinding_UnidadUso() == null) {
                throw new NullPointerException("EXCEPCI&Oacute;N: LISTA DE UNIDADES DE USO ES NULA");
            }
            if (objetoRegistrarSuministro.getListaTO_TableBeanBinding_UnidadUso().isEmpty()) {
                throw new IllegalArgumentException("EXCEPCI&Oacute;N: LISTA DE UNIDADES ESTÁ VACÍA");
            }
            if (tipoSuministro == Parametro.IdTipoSuministroT_MULTIFAMILIAR_SECUNDARIA.getInt()) {
                if (objetoRegistrarSuministro.getListaTO_TableBeanBinding_UnidadUso().size() != 1) {
                    throw new IllegalArgumentException("EXCEPCI&Oacute;N: EL SUMINISTRO SECUNDARIO DEBE TENER SOLO UNA UNIDAD DE USO");
                }
            }
        }
    }

    @Override
    public String actualizar_codCatastral_individual(long num_inscripcion,
            int id_provincia,
            int id_distrito,
            int id_sector,
            int id_manzana,
            int id_lote,
            int id_subLote, TbSustentoCambio tbSustentoCambio) throws Exception {
        Session s = null;
        String mensaje = "";
        try {
            s = Sesion.getSesionComercial();
            mensaje = actualizarDatosCatastralesDAOLocal.actualizar_codCatastral_individual(s, num_inscripcion, id_provincia, id_distrito, id_sector, id_manzana, id_lote, id_subLote, tbSustentoCambio);
        } catch (Exception ex) {
            TbSuministro suministro = (TbSuministro) s.get(TbSuministro.class, num_inscripcion);
            mensaje = "LA MANZANA " + suministro.getIdManzana() + " NO EXISTE EN EL SECTOR " + id_sector + ", O EL SECTOR " + suministro.getIdSector() + " NO EXISTE EN EL DISTRITO " + id_distrito;
            throw ex;
        } finally {
            Sesion.cerrarSession(s);
        }
        return mensaje;
    }

    @Override
    public List<ca_TableBeanBinding_Suministros_x_CodCastastral> buscarSuministros_especifico(long num_inscripcion) throws Exception {
        List<ca_TableBeanBinding_Suministros_x_CodCastastral> lista = null;
        Session s = null;
        try {
            s = Sesion.getSesionComercial();
            lista = actualizarDatosCatastralesDAOLocal.buscarSuministros_especifico(s, num_inscripcion);
        } finally {
            Sesion.cerrarSession(s);
        }
        return lista;
    }

    @Override
    public List<ca_TableBeanBinding_Suministros_x_CodCastastral> buscarSuministros_CodCast(int id_provincia, int id_distrito, int id_sector, int id_manzana, int id_lote, int id_subLote) throws Exception {
        Session s = null;

        List<ca_TableBeanBinding_Suministros_x_CodCastastral> lista = new ArrayList<ca_TableBeanBinding_Suministros_x_CodCastastral>();
        try {
            s = Sesion.getSesionComercial();
            lista = actualizarDatosCatastralesDAOLocal.buscarSuministros_CodCast(s, id_provincia, id_distrito, id_sector, id_manzana, id_lote, id_subLote);
        } finally {
            Sesion.cerrarSession(s);
        }
        return lista;
    }

    @Override
    public List<ca_TableBeanBinding_Suministros_x_CodCastastral> buscarSuministros_CodCastTodos(
            int id_provincia, int id_distrito, int id_sector, int id_manzana, int id_lote, int id_subLote) throws Exception {
        Session s = null;
        List<ca_TableBeanBinding_Suministros_x_CodCastastral> lista = new ArrayList<ca_TableBeanBinding_Suministros_x_CodCastastral>();
        try {
            s = Sesion.getSesionComercial();
            lista = actualizarDatosCatastralesDAOLocal.buscarSuministros_CodCastTodos(s, id_provincia, id_distrito, id_sector, id_manzana, id_lote, id_subLote);
        } finally {
            Sesion.cerrarSession(s);
        }
        return lista;
    }

    //Retorna los numeros de INSCRIPCI&Oacute;N que no se pudieron actualizar.
    @Override
    public List<ObjetoRptaCambioCodigoCatastralMasivo> actualizar_codCatastral_masivo(List<Long> num_inscripcion,
            int id_provincia,
            int id_distrito,
            int id_sector,
            int id_manzana,
            int id_lote,
            int id_subLote, TbSustentoCambio sustento) {
        List<ObjetoRptaCambioCodigoCatastralMasivo> rpta = new ArrayList();
        Session s = null;
        try {
            s = Sesion.getSesionComercial();
            for (Long i : num_inscripcion) {
                try {
                    TbSustentoCambio sustentoCambio_aux = new TbSustentoCambio();
                    sustentoCambio_aux.setFecha(Calendar.getInstance().getTime());
                    sustentoCambio_aux.setNroDocumento(sustento.getNroDocumento());
                    sustentoCambio_aux.setMotivoCambio(sustento.getMotivoCambio());
                    sustentoCambio_aux.setTipoCambioT(sustento.getTipoCambioT());
                    actualizarDatosCatastralesDAOLocal.actualizar_codCatastral_individual(s, i, id_provincia, id_distrito, id_sector, id_manzana, id_lote, id_subLote, sustentoCambio_aux);
                } catch (Exception ex) {
                    TbSuministro suministro = (TbSuministro) s.get(TbSuministro.class, i);

                    rpta.add(new ObjetoRptaCambioCodigoCatastralMasivo(i, "LA MANZANA " + suministro.getIdManzana() + " NO EXISTE EN EL SECTOR " + id_sector + ", O EL SECTOR " + suministro.getIdSector() + " NO EXISTE EN EL DISTRITO " + id_distrito,
                            "" + id_provincia + "-" + id_distrito
                            + "-" + id_sector + "-" + id_manzana
                            + "-" + id_lote + "-" + id_subLote));
                }
            }
        } finally {
            Sesion.cerrarSession(s);
        }

        return rpta;
    }

    @Override
    public TO_SuministroHeader buscarSuministroParaAnular(Long numInscripcion) throws ExceptionUsuario, ExceptionAdministrarSuministro, Exception {
        TO_SuministroHeader suministroHeader = null;
        Session s = null;
        try {
            s = Sesion.getSesionComercial();
            TbSuministro tbSuministro = this.administrarSuministroDAOLocal.buscarSuministroL(s, numInscripcion);
            verificarSuministro(tbSuministro);
            verificarSaldoCuentaCorrienteSuministro(s, tbSuministro);
            servicioUsuario.verificarUsuarioProvDist(tbSuministro.getIdProvincia(), tbSuministro.getIdDistrito());
            if (tbSuministro.getHabilitado()) {
                if (tbSuministro.getIdTipoSuministroT().equals(Parametro.IdTipoSuministroT_MULTIFAMILIAR_AREA_COMUN.toString())) {
                    throw new ExceptionAdministrarSuministro("NO SE PUEDE ANULAR SUMINISTRO AREA COMUN :" + numInscripcion);
                } else if (tbSuministro.getIdTipoSuministroT().equals(Parametro.IdTipoSuministroT_MULTIFAMILIAR_SECUNDARIA.toString())) {
                    TbSuministro tbSuministroPadre = this.administrarSuministroDAOLocal.buscarSuministroL(s, tbSuministro.getNumInscripcionPadre());
                    if (!tbSuministroPadre.getHabilitado()) {
                        throw new ExceptionAdministrarSuministro("EL SUMINISTRO MULTIFAMILIAR PRINCIPAL NO SE  ENCUENTRA HABILITADO");
                    }
                }
            }
            suministroHeader = Utiles_Convert_Entidad_TO.convierteSuministroHeaderATO(tbSuministro);
            TbSuministroTitular titular = administrarSuministroDAOLocal.buscarTbSuministroTitularDeSuministro(s, numInscripcion);
            suministroHeader.setDni_cliente(titular.getTbCliente().getTbClientePK().getIdCliente());
            TbSuministro suministro = (TbSuministro) s.createCriteria(TbSuministro.class).add(Restrictions.eq("numInscripcion", tbSuministro.getNumInscripcion()))
                    .uniqueResult();
            TbPredio tbPredio = (TbPredio) s.createCriteria(TbPredio.class).add(Restrictions.eq("numPredio", suministro.getTbPredio().getNumPredio()))
                    .uniqueResult();
            int cantSuministros = 0;
            List<Long> otrosSuministros = new ArrayList<Long>();
            suministroHeader.setFlagCompartePredio(Boolean.FALSE);
            suministroHeader.setNumPredio(tbPredio.getNumPredio());

            for (TbSuministro sumi : tbPredio.getTbSuministroCollection()) {
                if (!tbSuministro.getNumInscripcion().equals(sumi.getNumInscripcion()) && sumi.getHabilitado()) {
                    otrosSuministros.add(sumi.getNumInscripcion());
                    cantSuministros++;
                }
            }

            if (cantSuministros > 0) {
                suministroHeader.setFlagCompartePredio(Boolean.TRUE);
                suministroHeader.setOtrosSuministrosConPredio(otrosSuministros);
            }

        } catch (ExceptionAdministrarSuministro e) {
            throw e;
        } catch (Exception ed) {
            throw ed;
        } finally {
            Sesion.cerrarSession(s);
        }
        return suministroHeader;
    }

    @Override
    public TO_SuministroHeader buscarInfoSuministro(Long numInscripcion) throws RuntimeException {
        TO_SuministroHeader suministroHeader = null;
        Session s = null;
        try {
            s = Sesion.getSesionComercial();
            TbSuministro tbSuministro = this.administrarSuministroDAOLocal.buscarSuministroL(s, numInscripcion);
            verificarSuministro(tbSuministro);
            servicioUsuario.verificarUsuarioProvDist(tbSuministro.getIdProvincia(), tbSuministro.getIdDistrito());
            suministroHeader = Utiles_Convert_Entidad_TO.convierteSuministroHeaderATO(tbSuministro);
            TbSuministroTitular titular = administrarSuministroDAOLocal.buscarTbSuministroTitularDeSuministro(s, numInscripcion);
            Parametro tipoDocumento = Funciones.getTipoDocumento(titular.getTbCliente().getTbClientePK().getIdTipoDocumentoT());
            suministroHeader.setIdTipoDocumentoT(tipoDocumento.getVal());
            suministroHeader.setDescTipoDocumentoT(tipoDocumento.getDescripcion());
            suministroHeader.setNumeroDocumento(titular.getTbCliente().getTbClientePK().getIdCliente());
            suministroHeader.setDni_cliente(suministroHeader.getNumeroDocumento());
            TbPredio tbPredio = administrarPredioDAOLocal.buscarPredio(s, tbSuministro.getIdProvincia(), tbSuministro.getIdDistrito(), tbSuministro.getIdSector(), tbSuministro.getIdManzana(), tbSuministro.getLote(), tbSuministro.getSublote());
            suministroHeader.setToDireccionPredio(getTO_DireccionFromTbPredio(tbPredio));
        } finally {
            Sesion.cerrarSession(s);
        }
        return suministroHeader;
    }

    private TO_Direccion getTO_DireccionFromTbPredio(TbPredio tbPredio) {
        TO_Direccion toDireccionPredio = null;
        if (tbPredio != null) {
            toDireccionPredio = new TO_Direccion();
            TbPredioDireccion predioDireccion = tbPredio.getTbPredioDireccion();
            toDireccionPredio.setIdProvincia(predioDireccion.getIdProvincia());
            toDireccionPredio.setIdDistrito(predioDireccion.getIdDistrito());
            toDireccionPredio.setNumZona(predioDireccion.getTbZona().getNumZona());
            toDireccionPredio.setNumVia(predioDireccion.getTbVia().getNumVia());
            toDireccionPredio.setManzana(predioDireccion.getManzana());
            toDireccionPredio.setLote(predioDireccion.getLote());
            toDireccionPredio.setNumero(predioDireccion.getNumero());
            toDireccionPredio.setReferencia(predioDireccion.getReferencia());
            toDireccionPredio.setDireccionCompleta(tbPredio.getDireccionPredioConjunta());
        }
        return toDireccionPredio;
    }

    @Override
    public TbSuministro buscarSuministroParaActivar(Long numInscripcion) throws ExceptionUsuario, ExceptionAdministrarSuministro, Exception {
        TbSuministro tbSuministro = null;
        Session s = null;
        try {
            s = Sesion.getSesionComercial();
            tbSuministro = this.administrarSuministroDAOLocal.buscarSuministro_E(s, numInscripcion);

            if (tbSuministro == null) {
                throw new ExceptionAdministrarSuministro("SUMINISTRO NO EXISTE");
            }
            servicioUsuario.verificarUsuarioProvDist(tbSuministro.getIdProvincia(), tbSuministro.getIdDistrito());
            if (tbSuministro.getHabilitado()) {
                throw new ExceptionAdministrarSuministro("SUMINISTRO YA SE ENCUENTRA ACTIVADO");
            } else if (tbSuministro.getIdTipoSuministroT().equals(Parametro.IdTipoSuministroT_MULTIFAMILIAR_SECUNDARIA.toString())) {
                TbSuministro tbSuministroPadre = this.administrarSuministroDAOLocal.buscarSuministro_E(s, tbSuministro.getNumInscripcionPadre());
                if (!tbSuministroPadre.getHabilitado()) {
                    throw new ExceptionAdministrarSuministro("EL SUMINISTRO MULTIFAMILIAR PRINCIPAL SE  ENCUENTRA ANULADO");
                }
            }
        } catch (ExceptionAdministrarSuministro e) {
            throw e;
        } catch (Exception ed) {
            throw ed;
        } finally {
            Sesion.cerrarSession(s);
        }
        return tbSuministro;
    }

    @Override
    public TbSuministro buscarSuministro(Long numInscripcion, boolean permitirAnulados) throws RuntimeException {
        TbSuministro tbSuministro = null;
        Session s = null;
        try {
            s = Sesion.getSesionComercial();
            tbSuministro = administrarSuministroDAOLocal.buscarSuministro_L(s, numInscripcion);
            if (!permitirAnulados) {
                verificarSuministro(tbSuministro);
            }

        } catch (RuntimeException e) {
            throw e;
        } finally {
            Sesion.cerrarSession(s);
        }
        return tbSuministro;
    }

    @Override
    public TbSuministro consultarSuministro(Long numInscripcion) throws RuntimeException {
        TbSuministro tbSuministro = null;
        Session s = null;
        try {
            s = Sesion.getSesionComercial();
            tbSuministro = administrarSuministroDAOLocal.buscarSuministro_L(s, numInscripcion);
            if (tbSuministro == null) {
                throw new ExceptionComercial("SUMINISTRO NO EXISTE");
            }
        } catch (RuntimeException e) {
            throw e;
        } finally {
            Sesion.cerrarSession(s);
        }
        return tbSuministro;
    }

    @Override
    public SuministroConexiones buscarSuministroConexiones(Long numInscripcion) throws ExceptionUsuario, ExceptionAdministrarSuministro, Exception {
        SuministroConexiones suministroConexiones;
        Session s = null;
        try {
            s = Sesion.getSesionComercial();
            TbSuministro tbSuministro = this.administrarSuministroDAOLocal.buscarSuministro_L(s, numInscripcion);
            verificarSuministro(tbSuministro);
            servicioUsuario.verificarUsuarioProvDist(tbSuministro.getIdProvincia(), tbSuministro.getIdDistrito());
            String tipoServicio = tbSuministro.getIdTipoServicioT();
            TableBeanBinding_ConexionAgua tbConexionAgua = null;
            TableBeanBinding_ConexionDesague tbConexionDesague = null;
            List<TbSectorAgua> listaSectorAguas = null;
            List<TbSectorDesague> listaSectorDesagues = null;
            StringBuilder msgConexion = new StringBuilder("SUMINISTRO ESTA REGISTRADO CON SERVICIO DE ");
            if (Parametro.IdTipoServicioT_AGUA_Y_DESAGUE.compare(tipoServicio) || Parametro.IdTipoServicioT_AGUA.compare(tipoServicio)) {
                tbConexionAgua = this.administrarSuministroDAOLocal.buscarTableBeanBinding_ConexionAgua(s, numInscripcion);
                if (tbConexionAgua == null) {
                    msgConexion.append(Parametro.IdTipoServicioT_AGUA.compare(tipoServicio) ? Parametro.IdTipoServicioT_AGUA.getDescripcion() : Parametro.IdTipoServicioT_AGUA_Y_DESAGUE.getDescripcion());
                    throw new ExceptionAdministrarSuministro(msgConexion + " PERO NO SE ENCONTR&Oacute; LA CONEXI&Oacute;N DE AGUA");
                }
                listaSectorAguas = administrarTablasDAOLocal.buscarTodosSectorAgua(s, tbSuministro.getIdProvincia(), tbSuministro.getIdDistrito());
                /*for (TbSectorAgua tbSectorAgua : listaSectorAguas) {
                 tbSectorAgua.setTbConexionAguaCollection(null);
                 tbSectorAgua.setTbDistrito(null);
                 }*/
            }
            if (Parametro.IdTipoServicioT_AGUA_Y_DESAGUE.compare(tipoServicio) || Parametro.IdTipoServicioT_DESAGUE.compare(tipoServicio)) {
                tbConexionDesague = this.administrarSuministroDAOLocal.buscarTableBeanBinding_ConexionDesague(s, numInscripcion);
                if (tbConexionDesague == null) {
                    msgConexion.append(Parametro.IdTipoServicioT_AGUA.compare(tipoServicio) ? Parametro.IdTipoServicioT_DESAGUE.getDescripcion() : Parametro.IdTipoServicioT_AGUA_Y_DESAGUE.getDescripcion());
                    throw new ExceptionAdministrarSuministro(msgConexion + " PERO NO SE ENCONTR&Oacute; LA CONEXI&Oacute;N DE DESAG&Uuml;E");
                }
                listaSectorDesagues = mantenimientoTablasTipoDAO.buscarTodosSectorDesague_ProvDis(s, tbSuministro.getIdProvincia(), tbSuministro.getIdDistrito());
                /*for (TbSectorDesague tbSectorDesague : listaSectorDesagues) {
                 tbSectorDesague.setTbConexionDesagueCollection(null);
                 tbSectorDesague.setTbDistrito(null);
                 }*/
            }
            TO_SuministroHeader suministroHeader = Utiles_Convert_Entidad_TO.convierteSuministroHeaderATO(tbSuministro);
            if (suministroHeader != null) {
                suministroHeader.setIdNumContrato(tbSuministro.getTbContratoSuministro().getIdCorrNumContrato());
            }
            TbSuministroTitular titular = administrarSuministroDAOLocal.buscarTbSuministroTitularDeSuministro(s, numInscripcion);
            suministroHeader.setDni_cliente(titular.getTbCliente().getTbClientePK().getIdCliente());
            if (tbSuministro.getTbGrupo() != null) {
                suministroHeader.setDescGrupo(tbSuministro.getTbGrupo().getDescripcionGrupo());
            }
            suministroConexiones = new SuministroConexiones();
            suministroConexiones.setSuministroHeader(suministroHeader);
            suministroConexiones.setConexionAgua(tbConexionAgua);
            suministroConexiones.setConexionDesague(tbConexionDesague);
            suministroConexiones.setListaSectorAguas(Utiles_Convert_Entidad_TO.convierteListaTbSectorAguaATO_SectorAgua(listaSectorAguas));
            suministroConexiones.setListaSectorDesagues(Utiles_Convert_Entidad_TO.convierteListaTbSectorDesagueATO_SectorDesague(listaSectorDesagues));
        } catch (ExceptionAdministrarSuministro ed) {
            verlog.warn("buscarSuministroConexiones", ed);
            throw ed;
        } catch (Exception e) {
            verlog.warn("buscarSuministroConexiones", e);
            throw e;
        } finally {
            Sesion.cerrarSession(s);
        }
        return suministroConexiones;
    }

    @Override
    public TbSuministro buscarSuministro_E(Long numInscripcion) throws Exception {
        Session s = null;
        TbSuministro tbSuministro = null;
        try {
            s = Sesion.getSesionComercial();
            tbSuministro = administrarSuministroDAOLocal.buscarSuministro_E(s, numInscripcion);
        } catch (Exception e) {
            throw e;
        } finally {
            Sesion.cerrarSession(s);
        }

        return tbSuministro;
    }

    @Override
    public List<TbUnidadUso> buscarUnidadUsobyNumInscri(Long numInscripcion) throws Exception {
        Session s = null;
        List<TbUnidadUso> lista = null;
        try {
            s = Sesion.getSesionComercial();
            lista = this.administrarSuministroDAOLocal.buscarUnidadUsobyNumInscri(s, numInscripcion);
        } catch (Exception e) {
            throw e;
        } finally {
            Sesion.cerrarSession(s);
        }
        return lista;
    }

    @Override
    public TbUnidadUso buscarUnidadUso(Long numUnidad) throws Exception {
        Session s = null;
        TbUnidadUso tbUnidadUso = null;
        try {
            s = Sesion.getSesionComercial();
            tbUnidadUso = this.administrarSuministroDAOLocal.buscarUnidadUso(s, numUnidad);
        } catch (Exception e) {
            throw e;
        } finally {
            Sesion.cerrarSession(s);
        }
        return tbUnidadUso;
    }

    @Override
    public TO_AdmUnidUsoSuministro buscarAdmUnidUsoSuministro(Long numInscripcion, Long numUnidadUso) {
        TO_AdmUnidUsoSuministro toauus = null;
        Session s = null;
        try {
            s = Sesion.getSesionComercial();
            TO_UnidadUso unidadUso = null;
            List<TO_UnidadUso> listaUnidadesUso = null;
            boolean manual = false;
            Double nuevoProrrateo = 0.0;
            // nuevo            
            List<TbObjetoTipo> listaTipoConsumo = servicioListas.getListaTipoConsumo();
            List<TbObjetoTipo> listaTipoDocumento = servicioListas.getListaTipoDocumento();
            List<TbObjetoTipo> listaTipoNegocio = servicioListas.getListaTipoNegocio();
            List<TbCiiu> listaTbCiius = administrarTablasDAOLocal.listarTbCiius(s);
            List<TO_ObjetoTipo> listaTO_CIIU = Utiles_Convert_Entidad_TO.convierteCiiuToObjetoTipoATO(listaTbCiius);

            List<TbUnidadUso> lista = this.administrarSuministroDAOLocal.buscarUnidadUsoPorSuministro(s, numInscripcion);
            Collections.sort(lista, new Comparator<TbUnidadUso>() {
                @Override
                public int compare(TbUnidadUso o1, TbUnidadUso o2) {
                    return o1.getNumUnidadUso().compareTo(o2.getNumUnidadUso());
                }
            });

            if (lista != null) {
                listaUnidadesUso = new ArrayList<TO_UnidadUso>();
                for (TbUnidadUso tbUnidadUso : lista) {
                    if (!tbUnidadUso.getVigente()) {
                        continue;
                    }
                    TO_UnidadUso touu = new TO_UnidadUso();
                    touu.setNumUnidadUso(tbUnidadUso.getNumUnidadUso());
                    touu.setProrrateo(tbUnidadUso.getProrrateo());
                    touu.setIdCategoria(tbUnidadUso.getTbCategoria().getIdCorrCategoria());
                    touu.setDescCategoria(tbUnidadUso.getTbCategoria().getDescripcionCategoria());
                    touu.setFlagTemporal(tbUnidadUso.getFlagTemporal());
                    touu.setDuracion(tbUnidadUso.getDuracion());
                    listaUnidadesUso.add(touu);
                }
            }

            if (numUnidadUso != null) {
                unidadUso = new TO_UnidadUso();
                TbUnidadUso tbUnidadUso = this.administrarSuministroDAOLocal.buscarUnidadUso(s, numUnidadUso);
                if (tbUnidadUso != null) {
                    unidadUso = new TO_UnidadUso();

                    TbUnidadUsoCliente uucliente = this.administrarSuministroDAOLocal.buscarClienteUnidadUso(s, numUnidadUso);
                    String IdTipoDocumentoT = null;
                    if (uucliente != null) {
                        TbCliente tbCliente = uucliente.getTbCliente();
                        IdTipoDocumentoT = tbCliente.getTbClientePK().getIdTipoDocumentoT();
                        unidadUso.setNombreCliente(tbCliente.getNombreCliente());
                        unidadUso.setApellidoMaterno(tbCliente.getApellidoMaterno());
                        unidadUso.setApellidoPaterno(tbCliente.getApellidoPaterno());
                        unidadUso.setTbClientePK(tbCliente.getTbClientePK());
                        unidadUso.setNombreCompletoCliente(tbCliente.getNombreCompleto());
                        unidadUso.setIdCorrUnidadUsoUsuario(uucliente.getIdCorrUnidadUsoUsuario());
                    }

                    TbUnidadUsoNombreComercial uuNombreComercial = this.administrarSuministroDAOLocal.buscarUnidadUsoNombreComercial(s, numUnidadUso);
                    String idTipoNegocioT = null;
                    if (uuNombreComercial != null) {
                        idTipoNegocioT = uuNombreComercial.getIdTipoNegocioT();
                        unidadUso.setRucNegocio(uuNombreComercial.getRuc());
                        unidadUso.setNombreComercial(uuNombreComercial.getNombreComercial());
                        unidadUso.setIdCorrUnidadUsoNombreComercial(uuNombreComercial.getIdCorrUnidadUsoNombreComercial());
                        unidadUso.setIdTipoNegocioT(idTipoNegocioT);
                        TbObjetoTipo otNegocio = ServicioListas.obtenerTbObjetoTipo(listaTipoNegocio, idTipoNegocioT);
                        if (otNegocio != null) {
                            unidadUso.setDescTipoNegocioT(otNegocio.getDescripcion());
                        }
                    }

                    String idTipoConsumoT = tbUnidadUso.getIdTipoConsumoT();
                    TbObjetoTipo otConsumo = ServicioListas.obtenerTbObjetoTipo(listaTipoConsumo, idTipoConsumoT);

                    String idCIIUT = tbUnidadUso.getIdCiiuT();

                    TO_ObjetoTipo otCIIU = Utiles_Convert_Entidad_TO.obtenerTO_ObjetoTipoCiiu(listaTO_CIIU, idCIIUT);

                    TbObjetoTipo otDocumento = ServicioListas.obtenerTbObjetoTipo(listaTipoDocumento, IdTipoDocumentoT);

                    unidadUso.setNumUnidadUso(numUnidadUso);

                    if (otConsumo != null) {
                        unidadUso.setIdTipoConsumoT(otConsumo.getTbObjetoTipoPK().getIdObjetoTipo());
                        unidadUso.setDescTipoConsumoT(otConsumo.getDescripcion());
                    }

                    if (otCIIU != null) {
                        unidadUso.setIdCiiuT(otCIIU.getId());
                        unidadUso.setDescCiiuT(otCIIU.getDescripcion());
                    }

                    if (IdTipoDocumentoT != null) {
                        unidadUso.setDescTipoDocumentoT(otDocumento.getDescripcion());
                    }

                    unidadUso.setIdCategoria(tbUnidadUso.getTbCategoria().getIdCorrCategoria());
                    unidadUso.setDescCategoria(tbUnidadUso.getTbCategoria().getDescripcionCategoria());

                    unidadUso.setProrrateo(tbUnidadUso.getProrrateo());
                    unidadUso.setNumHabitantes(tbUnidadUso.getNumHabitantes());

                    nuevoProrrateo = unidadUso.getProrrateo();
                }
            } else {
                if (lista.size() > 1) {
                    for (int i = 0; i < lista.size() - 1; i++) {
                        TbUnidadUso tbUnidadUso = lista.get(i);
                        TbUnidadUso tbUnidadUso2 = lista.get(i + 1);
                        double dif = tbUnidadUso.getProrrateo() - tbUnidadUso2.getProrrateo();
                        dif = Math.abs(dif);
                        if (dif > 1) {
                            manual = true;
                        }
                    }
                }
                if (!manual) {
                    nuevoProrrateo = (double) (int) (100 / (lista.size() + 1));
                }
            }
            toauus = new TO_AdmUnidUsoSuministro();
            toauus.setNumInscripcion(numInscripcion);
            toauus.setUnidadUso(unidadUso);
            toauus.setListaUnidadesUsoSuministro(listaUnidadesUso);
            toauus.setManual(manual);
            toauus.setNuevoProrrateo(nuevoProrrateo);
        } catch (Exception e) {
            verlog.warn(e.getMessage(), e);
        } finally {
            Sesion.cerrarSession(s);
        }
        return toauus;
    }

    @Override
    public List<TbSuministroTitular> buscarSumiTitularByNumInscripcion(Long numInscripcion) throws Exception {
        List<TbSuministroTitular> lista = null;
        Session s = null;
        try {
            s = Sesion.getSesionComercial();
            lista = this.administrarSuministroDAOLocal.findSumiTitularByNumInscripcion(s, numInscripcion);
        } catch (Exception e) {
            throw e;
        } finally {
            Sesion.cerrarSession(s);
        }
        return lista;
    }

    @Override
    public TbConexionAgua buscarConexionAgua(Long numInscripcion) throws Exception {
        Session s = null;
        TbConexionAgua tbConexionAgua = null;
        try {
            s = Sesion.getSesionComercial();
            tbConexionAgua = this.administrarSuministroDAOLocal.buscarConexionAgua(s, numInscripcion);
        } catch (Exception e) {
            throw e;
        } finally {
            Sesion.cerrarSession(s);
        }
        return tbConexionAgua;
    }

    @Override
    public TbConexionDesague buscarConexionDesague(Long numInscripcion) throws Exception {
        Session s = null;
        TbConexionDesague tbConexionDesague = null;
        try {
            s = Sesion.getSesionComercial();
            tbConexionDesague = this.administrarSuministroDAOLocal.buscarConexionDesague(s, numInscripcion);
        } finally {
            Sesion.cerrarSession(s);
        }
        return tbConexionDesague;
    }

    @Override
    public String f_getdescobjeto_idTabla(String idObjeto, String idTabla) throws Exception {
        Session s = null;
        String desc = null;
        try {
            s = Sesion.getSesionComercial();
            desc = this.administrarSuministroDAOLocal.f_getdescobjeto_idTabla(s, idObjeto, idTabla);
        } finally {
            Sesion.cerrarSession(s);
        }
        return desc;
    }

    @Override
    public List<TbCliente> buscarClientes(String nombre_cliente, String id_tipo_documento_t, String id_cliente) throws Exception {
        Session s = null;
        List<TbCliente> lista = new ArrayList<TbCliente>();
        try {
            s = Sesion.getSesionComercial();
            lista = this.administrarClienteDAOLocal.buscarClientes(s, nombre_cliente, id_tipo_documento_t, id_cliente);
        } finally {
            Sesion.cerrarSession(s);
        }
        return lista;
    }

    @Override
    public TbSuministroTitular buscarSuministroUsuario(Integer numAuto) throws Exception {
        Session s = null;
        TbSuministroTitular tbSuministroTitular = null;
        try {
            s = Sesion.getSesionComercial();
            tbSuministroTitular = this.administrarSuministroDAOLocal.buscarSuministroUsuario(s, numAuto);
        } catch (Exception e) {
            throw e;
        } finally {
            Sesion.cerrarSession(s);
        }
        return tbSuministroTitular;
    }

    @Override
    public TbUnidadUso buscarUnidUsobyNumInscriAndNumUnidad(Long numInscrip, Long numUnidad) throws Exception {
        TbUnidadUso tbUnidadUso = null;
        Session s = null;
        try {
            s = Sesion.getSesionComercial();
            tbUnidadUso = this.administrarSuministroDAOLocal.findUnidUsobyNumInscriAndNumUnidad(s, numInscrip, numUnidad);
        } catch (Exception e) {
            throw e;
        } finally {
            Sesion.cerrarSession(s);
        }
        return tbUnidadUso;
    }

    @Override
    public boolean darBajaUnidadUso(TbUnidadUso tbUniduso, TbSuministro sumi) throws Exception {
        Session s = null;
        boolean flag = false;
        try {
            s = Sesion.getSesionComercial();
            this.administrarSuministroDAOLocal.guardarOrUpdate(s, tbUniduso, sumi);
            flag = true;
            TbComportamientoComercial comportamientoComercial = new TbComportamientoComercial();
            comportamientoComercial.setDescripcion("SE DIÓ DE BAJA UNIDAD DE USO POR USUARIO " + servicioUsuario.getDniUsuario() + " - " + servicioUsuario.getUsuarioLogueado());
            comportamientoComercial.setFechaProceso(Calendar.getInstance().getTime());
            comportamientoComercial.setIdTipoAnexo("302");
            comportamientoComercial.setNumAnexo("" + tbUniduso.getNumUnidadUso());
            comportamientoComercial.setTbSuministro(tbUniduso.getTbSuministro());
            s.save(comportamientoComercial);
            s.flush();
        } catch (Exception e) {
            throw e;
        } finally {
            Sesion.cerrarSession(s);
        }
        return flag;
    }

    @Override
    public boolean guardarOrUpdateUnidadUsoSuministro(ObjetoRegistrarSuministro objRegis,
            boolean noChangeProrrateo,
            boolean noChangeCliente) throws Exception {
        try {
//            this.administrarSuministroDAOLocal.guardarOrUpdateUnidadUsoSuministro(objRegis.getListaUnidadesUso(), objRegis.getTbSuministro(), objRegis.getListTO_TableBeanBinding_Cliente_UnidadUso(), noChangeProrrateo, noChangeCliente);
            return true;
        } catch (Exception e) {
        }
        return false;
    }

    @Override
    public void guardarDocumentoEscaneadoSuministro(TbDocumentosEscaneados tbDocumentosEscaneados) throws Exception {
        Session s = null;
        try {
            s = Sesion.getSesionComercial();
            administrarSuministroDAOLocal.guardarDocumentoEscaneadoSuministro(s, tbDocumentosEscaneados);
        } catch (Exception e) {
            throw e;
        } finally {
            Sesion.cerrarSession(s);
        }

    }

    @Override
    public boolean darBajaSuministroUnifamiliar(TbSuministro tbSuministro) throws Exception {
        Session s = null;
        try {
            s = Sesion.getSesionComercial();
            String mensaje = this.administrarSuministroDAOLocal.actualizarSuministro(s, tbSuministro);
            if (mensaje.indexOf("Correctamente") != -1) {
                return true;
            }
        } catch (Exception e) {
            throw e;
        } finally {
            Sesion.cerrarSession(s);
        }
        return false;
    }

    @Override
    public TbZona buscarZona(int numZona) throws Exception {
        Session s = null;
        TbZona tbZona = null;
        try {
            s = Sesion.getSesionComercial();
            tbZona = this.consultaTipoCatastroDAOLocal.buscarZona(s, numZona);
        } catch (Exception e) {
            throw e;
        } finally {
            Sesion.cerrarSession(s);
        }
        return tbZona;
    }

    @Override
    public TbVia buscarVia(int numVia) throws Exception {
        Session s = null;
        TbVia tbVia = null;
        try {
            s = Sesion.getSesionComercial();
            tbVia = this.consultaTipoCatastroDAOLocal.buscarVia(s, numVia);
        } catch (Exception e) {
            throw e;
        } finally {
            Sesion.cerrarSession(s);
        }
        return tbVia;
    }

    @Override
    public boolean guardarOrUpdateSuministroUsuario(TbSuministroTitular tbSuministroTitular, TbSuministro tbSuministro, boolean actuSuministro) throws Exception {
        Session s = null;
        boolean flag = false;
        try {
            s = Sesion.getSesionComercial();
            TbCliente tbCliente = tbSuministroTitular.getTbCliente();
            TbClientePK tbClientePK = tbCliente.getTbClientePK();
            if (!actuSuministro) {
                evaluarDarBajaAResponsable(tbSuministroTitular.getIdTipoResponsableT(), tbClientePK.getIdTipoDocumentoT(), tbClientePK.getIdCliente(), tbSuministro.getNumInscripcion());
            }
            this.administrarSuministroDAOLocal.guardarOrUpdateSuministroUsuario(s, tbSuministroTitular, tbSuministro, actuSuministro);
            flag = true;
            TbComportamientoComercial comportamientoComercial = new TbComportamientoComercial();
            if (tbSuministroTitular.getHabilitado()) {
                comportamientoComercial.setDescripcion("SE ASIGNÓ NUEVO RESPONSABLE " + tbClientePK.getIdCliente()
                        + " - " + Funciones.getNombreCompletoApellidosNombre(tbCliente.getNombreCliente(), tbCliente.getApellidoPaterno(), tbCliente.getApellidoMaterno())
                        + ". POR USUARIO " + servicioUsuario.getDniUsuario() + " - " + servicioUsuario.getUsuarioLogueado());
            } else {
                comportamientoComercial.setDescripcion("SE PROCEDIÓ A DAR DE BAJA AL RESPONSABLE " + tbClientePK.getIdCliente()
                        + " - " + Funciones.getNombreCompletoApellidosNombre(tbCliente.getNombreCliente(), tbCliente.getApellidoPaterno(), tbCliente.getApellidoMaterno())
                        + ". POR USUARIO " + servicioUsuario.getDniUsuario() + " - " + servicioUsuario.getUsuarioLogueado());
            }
            comportamientoComercial.setFechaProceso(Calendar.getInstance().getTime());
            comportamientoComercial.setIdTipoAnexo(Parametro.IdAnexo_ALTA_O_BAJA_RESPONSABLE_SUMINISTRO.getVal());
            comportamientoComercial.setNumAnexo("" + tbSuministroTitular.getTbCliente().getTbClientePK().getIdCliente());
            comportamientoComercial.setTbSuministro(tbSuministro);
            s.save(comportamientoComercial);
            s.flush();
        } catch (Exception e) {
            throw e;
        } finally {
            Sesion.cerrarSession(s);
        }
        return flag;
    }

    private void evaluarDarBajaAResponsable(String idTipoResponsableT, String idTipoDocT, String numDoc, Long numInscripcion) throws Exception {
        if (Parametro.IdTipoResponsableT_PROPIETARIO.compare(idTipoResponsableT)) {
            if (!(Parametro.IdTipoDocumentoT_CORRE_PRO_DIS.compare(idTipoDocT) && Long.parseLong(numDoc) == numInscripcion)) {
                throw new ExceptionComercial("NO EST&Aacute; PERMITIDO DAR DE BAJA A RESPONSABLE MEDIANTE ESTA OPCI&Oacute;N");
            }
        }
    }

    @Override
    public List<ca_TableBeanBinding_Suministros_Hijos> buscarSuministrosHijos(long num_inscrip_padre) throws Exception {
        Session s = null;
        List<ca_TableBeanBinding_Suministros_Hijos> lista = null;
        try {
            s = Sesion.getSesionComercial();
            lista = administrarSuministroDAOLocal.buscarSuministrosHijos(s, num_inscrip_padre);
        } catch (Exception e) {
            throw e;
        } finally {
            Sesion.cerrarSession(s);
        }
        return lista;
    }

    @Override
    public List<TbUnidadUsoCliente> getListaClientesByUnidadUso(long numUnidadUso,
            long numInscripcion) throws Exception {
        Session s = null;
        List<TbUnidadUsoCliente> lista = null;
        try {
            s = Sesion.getSesionComercial();
            lista = this.administrarSuministroDAOLocal.getListaClientesByUnidadUso(s, numUnidadUso, numInscripcion);
        } catch (Exception e) {
            throw e;
        } finally {
            Sesion.cerrarSession(s);
        }
        return lista;
    }

    @Override
    public Boolean registrarClienteUnidadUso(TbUnidadUsoCliente tbUnidadUsoCliente) throws Exception {
        Session s = null;
        boolean flag = false;
        try {
            s = Sesion.getSesionComercial();
            flag = this.administrarSuministroDAOLocal.ingresarClienteUnidadUso(s, tbUnidadUsoCliente);
        } catch (Exception e) {
            throw e;
        } finally {
            Sesion.cerrarSession(s);
        }
        return flag;
    }

    @Override
    public Boolean actualizarClienteUnidadUso(TbUnidadUsoCliente tbUnidadUsoCliente) throws Exception {
        Session s = null;
        boolean flag = false;
        try {
            s = Sesion.getSesionComercial();
            flag = this.administrarSuministroDAOLocal.actualizarClienteUnidadUso(s, tbUnidadUsoCliente);
            TbComportamientoComercial comportamientoComercial = new TbComportamientoComercial();
            comportamientoComercial.setDescripcion("ACTUALIZACIÓN DE CLIENTE DE LA UNIDAD DE USO, POR USUARIO " + servicioUsuario.getDniUsuario() + " - " + servicioUsuario.getUsuarioLogueado());
            comportamientoComercial.setFechaProceso(Calendar.getInstance().getTime());
            comportamientoComercial.setIdTipoAnexo("303");
            comportamientoComercial.setNumAnexo("" + tbUnidadUsoCliente.getTbUnidadUso().getNumUnidadUso());
            comportamientoComercial.setTbSuministro(tbUnidadUsoCliente.getTbUnidadUso().getTbSuministro());
            s.save(comportamientoComercial);
            s.flush();
        } catch (Exception e) {
            throw e;
        } finally {
            Sesion.cerrarSession(s);
        }
        return flag;
    }

    @Override
    public TbUnidadUsoCliente getClienteUnidadUso(Integer numAuto) throws Exception {
        Session s = null;
        TbUnidadUsoCliente tbUnidadUsoCliente = null;
        try {
            s = Sesion.getSesionComercial();
            tbUnidadUsoCliente = this.administrarSuministroDAOLocal.buscarClienteUnidadUso(s, numAuto);
        } catch (Exception e) {
            throw e;
        } finally {
            Sesion.cerrarSession(s);
        }
        return tbUnidadUsoCliente;
    }

    @Override
    public TbCliente buscarPropietario(long num_inscripcion) throws RuntimeException {
        Session s = null;
        TbCliente tbCliente = null;
        try {
            s = Sesion.getSesionComercial();
            tbCliente = administrarSuministroDAOLocal.buscarPropietario(s, num_inscripcion);
        } finally {
            Sesion.cerrarSession(s);
        }

        return tbCliente;
    }

    @Override
    public List<ca_TableBeanBinding_CambioCodCat> getRepCambioCodCatastral(String nro_documento) throws Exception {
        Session s = null;
        List<ca_TableBeanBinding_CambioCodCat> lista = new ArrayList<ca_TableBeanBinding_CambioCodCat>();
        try {
            s = Sesion.getSesionComercial();
            lista = actualizarDatosCatastralesDAOLocal.getRepCambioCodCatastral(s, nro_documento);
        } finally {
            Sesion.cerrarSession(s);
        }
        return lista;
    }

    @Override
    public boolean darAltaUnidadUso(TbUnidadUso tbUniduso, TbSuministro sumi) throws Exception {
        Session s = null;
        boolean flag = false;
        try {
            s = Sesion.getSesionComercial();
            this.administrarSuministroDAOLocal.darAltaUnidadUso(s, tbUniduso, sumi);
            flag = true;
        } catch (Exception e) {
            throw e;
        } finally {
            Sesion.cerrarSession(s);
        }
        return flag;
    }

    @Override
    public boolean verificaSuministroPadre(Long numInscripcion) throws ExceptionAdministrarSuministro {
        Session s = null;
        boolean bol = false;
        try {
            s = Sesion.getSesionComercial();
            bol = verificaSuministroPadre(s, numInscripcion);
        } catch (Exception ex) {
            throw new ExceptionAdministrarSuministro(ex.getMessage());
        } finally {
            Sesion.cerrarSession(s);
        }
        return bol;
    }

    private boolean verificaSuministroPadre(Session s, Long numInscripcion) throws ExceptionAdministrarSuministro {
        try {
            TbSuministro tbSuministro = administrarSuministroDAOLocal.buscarSuministro_L(s, numInscripcion);
            if (tbSuministro != null) {
                if (tbSuministro.getHabilitado()) {
                    String string = tbSuministro.getIdTipoSuministroT();
                    if (string != null) {
                        if (Parametro.IdTipoSuministroT_MULTIFAMILIAR_PRINCIPAL.compare(string)) {
                            return true;
                        } else {
                            return false;
                        }
                    } else {
                        throw new ExceptionAdministrarSuministro("EL SUMINISTRO : " + numInscripcion + " NO TIENE ASOCIADO UN SUMINISTRO");
                    }
                } else {
                    throw new ExceptionAdministrarSuministro("EL SUMINISTRO : " + numInscripcion + " SE ENCUENTRA ANULADO");
                }
            } else {
                throw new ExceptionAdministrarSuministro("SUMINISTRO NO ENCONTRADO");
            }
        } catch (Exception ex) {
            throw new ExceptionAdministrarSuministro(ex.getMessage());
        }
    }

    private List<TO_ObjetoTipo> obtenerListaOTRutaLectura(List<TbRutaLectura> listaRutaLectura) {
        List<TO_ObjetoTipo> listaLecturas = new ArrayList<TO_ObjetoTipo>(1);
        OrdenaListas.ordenarTbRutaLectura(listaRutaLectura, true);
        for (TbRutaLectura tbRutaLectura : listaRutaLectura) {
            if (!tbRutaLectura.getFlagHabilitado()) {
                continue;
            }
            TO_ObjetoTipo rl = new TO_ObjetoTipo("" + tbRutaLectura.getIdRutaLectura(), tbRutaLectura.getDescripcion(), "" + tbRutaLectura.getNumCorrRutaLectura());
            listaLecturas.add(rl);
        }
        return listaLecturas;
    }

    private void evaluarSuministroSecuenciaLecturas(TbSuministro suministro, List<TbRutaLectura> listaRutaLectura) {
        if (listaRutaLectura == null || listaRutaLectura.isEmpty()) {
            TbDistrito tbDistrito = servicioListas.buscarDistrito(suministro.getIdProvincia(), suministro.getIdDistrito());
            String zonal = tbDistrito.getTbProvincia().getDescripcionProvincia() + "-" + tbDistrito.getDescripcionDistrito();
            throw new ExceptionAdministrarSuministro("NO EXISTEN RUTAS DE LECTURAS HABILITADAS EN " + zonal);
        }
    }

    @Override
    public SuministroSecuenciaRutasLecturas buscarSuministroSecuenciaLecturas(long nunInscripcion) throws ExceptionUsuario, ExceptionAdministrarSuministro, Exception {
        Session s = null;
        SuministroSecuenciaRutasLecturas suministroSecuenciaLecturas = null;
        List<TO_ObjetoTipo> listaRutaLecturaOT = null;
        TO_SuministroHeader suministroHeader = null;
        List<TbRutaLectura> listaRutaLectura = null;
        TbSecuenciaLectura tbSecuenciaLectura = null;
        TbRutaLectura tbRutaLectura = null;
        try {
            s = Sesion.getSesionComercial();
            TbSuministro suministro = administrarSuministroDAOLocal.buscarSuministroL(s, nunInscripcion);
            verificarSuministro(suministro);
            String buscarMedidorAsignado = administrarSuministroDAOLocal.buscarMedidorAsignado(s, nunInscripcion);
            if (buscarMedidorAsignado.isEmpty()) {
                throw new ExceptionAdministrarSuministro("NO SE PUEDE SECUENCIAR PORQUE SUMINISTRO NO TIENE ASIGNADO UN MEDIDOR");
            }
            List<TableBeanBinding_DetalleClienteMedidor> ldcm = beanBindingDAOLocal.buscarListaDetalleClienteMedidor(s, suministro);
            String ultimo_mov = "";
            if (ldcm.size() > 0 && ldcm.get(0) != null) {
                ultimo_mov = ldcm.get(ldcm.size() - 1).getId_tipo_movimiento();
            }
            if (suministro.getIdTipoServicioT().equals(Parametro.IdTipoServicioT_AGUA.getVal()) || suministro.getIdTipoServicioT().equals(Parametro.IdTipoServicioT_AGUA_Y_DESAGUE.getVal())) {
                TbConexionAgua conexionAgua = administrarSuministroDAOLocal.buscarConexionAgua(s, nunInscripcion);
                if (!conexionAgua.getIdSituacionConaguaT().toString().equals(Parametro.IdSituacionConexion_ACTIVA.getVal())) {
                    Parametro miParam = Parametro.getSituacionConexion(conexionAgua.getIdSituacionConaguaT());
                    throw new ExceptionAdministrarSuministro("EL SUMINISTRO CUENTA CON LA CONEXIÓN DE AGUA " + miParam.getDescripcion());
                } else if (ultimo_mov.equals(Parametro.IdTipoMovimientoT_RETIRO_TEMPORAL.getVal())) {
                    throw new ExceptionAdministrarSuministro("NO SE PUEDE SECUENCIAR PORQUE EL MEDIDOR ESTÁ EN " + Parametro.IdTipoMovimientoT_RETIRO_TEMPORAL.getDescripcion());
                } else if (ultimo_mov.equals(Parametro.IdTipoMovimientoT_RETIRO_DEFINITIVO.getVal())) {
                    throw new ExceptionAdministrarSuministro("NO SE PUEDE SECUENCIAR PORQUE EL MEDIDOR ESTÁ EN " + Parametro.IdTipoMovimientoT_RETIRO_DEFINITIVO.getDescripcion());
                }//|| ultimo_mov.equals("R") || ldcm.isEmpty()
            } else {
                throw new ExceptionAdministrarSuministro("EL SUMINISTRO NO CUENTA CON EL SERVICIO DE AGUA");
            }

            servicioUsuario.verificarUsuarioProvDist(suministro.getIdProvincia(), suministro.getIdDistrito());
            listaRutaLectura = administrarPadronLecturasDAOLocal.buscaRutaLecturaHabilitadas(s, suministro.getIdProvincia(), suministro.getIdDistrito());
            evaluarSuministroSecuenciaLecturas(suministro, listaRutaLectura);
            List<TbRutaLectura> listaRutasPasanSectorSuministro = obtenerRutasLecturaDelSuministro(listaRutaLectura, suministro);
            suministroHeader = Utiles_Convert_Entidad_TO.convierteSuministroHeaderATO(suministro);
            listaRutaLecturaOT = obtenerListaOTRutaLectura(listaRutasPasanSectorSuministro);
            OrdenaListas.ordenarTO_ObjetoTipoPorId(listaRutaLecturaOT, true);
            tbSecuenciaLectura = administrarPadronLecturasDAOLocal.buscaSecuenciaLectura(s, nunInscripcion);
            suministroSecuenciaLecturas = new SuministroSecuenciaRutasLecturas();
            suministroSecuenciaLecturas.setSuministroHeader(suministroHeader);
            suministroSecuenciaLecturas.setListaRutas(listaRutaLecturaOT);
            suministroSecuenciaLecturas.setSectorComercialSuministro("" + suministro.getIdSector());
            if (tbSecuenciaLectura != null) {
                tbRutaLectura = tbSecuenciaLectura.getTbRutaLectura();
                int numCorrRutaLectura = tbRutaLectura.getNumCorrRutaLectura();
                suministroSecuenciaLecturas.setNumRutaLectura("" + tbRutaLectura.getIdRutaLectura());
                suministroSecuenciaLecturas.setNumCorrRutaLectura("" + numCorrRutaLectura);
                suministroSecuenciaLecturas.setObservacion(tbSecuenciaLectura.getObservacion());
                suministroSecuenciaLecturas.setSecuenciaLectura("" + tbSecuenciaLectura.getNumSecuenciaLectura());
                suministroSecuenciaLecturas.setSectorComercialRuta("" + tbRutaLectura.getIdSectorComercial());
            } else {
            }
        } catch (Exception e) {
            throw e;
        } finally {
            Sesion.cerrarSession(s);
        }
        return suministroSecuenciaLecturas;
    }

    private List<TbRutaReparto> obtenerRutasRepartoDelSuministro(List<TbRutaReparto> lista, TbSuministro tbSuministro) {
        List<TbRutaReparto> listaRutasPasanSectorSuministro = new ArrayList<TbRutaReparto>(1);

        for (TbRutaReparto tempLectura : lista) {
            if (tempLectura.getIdSectorComercial() == tbSuministro.getIdSector()) {
                listaRutasPasanSectorSuministro.add(tempLectura);
            }
        }

        return listaRutasPasanSectorSuministro;
    }

    private List<TbRutaLectura> obtenerRutasLecturaDelSuministro(List<TbRutaLectura> lista, TbSuministro tbSuministro) {
        List<TbRutaLectura> listaRutasPasanSectorSuministro = new ArrayList<TbRutaLectura>(1);
        for (TbRutaLectura tempLectura : lista) {
            if (tempLectura.getIdSectorComercial() == tbSuministro.getIdSector()) {
                listaRutasPasanSectorSuministro.add(tempLectura);
            }
        }
        return listaRutasPasanSectorSuministro;
    }

    @Override
    public SuministroSecuenciaRutasLecturas buscarSuministroSecuenciaReparto(Long nunInscripcion) throws ExceptionUsuario, ExceptionAdministrarSuministro, Exception {
        Session s = null;
        SuministroSecuenciaRutasLecturas suministroSecuenciaLecturas = null;
        try {
            s = Sesion.getSesionComercial();
            TbSuministro suministro = administrarSuministroDAOLocal.buscarSuministroL(s, nunInscripcion);
            verificarSuministro(suministro);
            TO_SuministroHeader suministroHeader = Utiles_Convert_Entidad_TO.convierteSuministroHeaderATO(suministro);
            List<TO_ObjetoTipo> listaRutaRepartoTO = new ArrayList<TO_ObjetoTipo>();
            List<TbRutaReparto> lista = administrarSuministroDAOLocal.buscarRutasRepartoHabilitado(s, suministro.getIdProvincia(), suministro.getIdDistrito());
            if (lista == null || lista.isEmpty()) {
                TbDistrito tbDistrito = servicioListas.buscarDistrito(suministro.getIdProvincia(), suministro.getIdDistrito());
                String zonal = tbDistrito.getTbProvincia().getDescripcionProvincia() + "-" + tbDistrito.getDescripcionDistrito();
                throw new ExceptionAdministrarSuministro("NO EXISTEN RUTAS DE REPARTO HABILITADAS EN " + zonal);
            }
            List<TbRutaReparto> listaRutasPasanSectorSuministro = obtenerRutasRepartoDelSuministro(lista, suministro);
            OrdenaListas.ordenarTbRutaReparto(listaRutasPasanSectorSuministro, true);
            for (TbRutaReparto tbRutaReparto : listaRutasPasanSectorSuministro) {
                listaRutaRepartoTO.add(new TO_ObjetoTipo("" + tbRutaReparto.getNumRutaReparto(), tbRutaReparto.getDescripcionRuta(), "" + tbRutaReparto.getIdCorrRutaReparto()));
            }
            OrdenaListas.ordenarTO_ObjetoTipoPorId(listaRutaRepartoTO, true);
            suministroSecuenciaLecturas = new SuministroSecuenciaRutasLecturas();
            suministroSecuenciaLecturas.setSuministroHeader(suministroHeader);
            suministroSecuenciaLecturas.setListaRutas(listaRutaRepartoTO);
            suministroSecuenciaLecturas.setSectorComercialSuministro("" + suministro.getIdSector());
            TbSecuenciaReparto buscaSecuenciaRuta = administrarSuministroDAOLocal.buscaSecuenciaRuta(s, nunInscripcion);
            if (buscaSecuenciaRuta != null) {
                suministroSecuenciaLecturas.setNumRutaLectura("" + buscaSecuenciaRuta.getTbRutaReparto().getNumRutaReparto());
                suministroSecuenciaLecturas.setNumCorrRutaLectura("" + buscaSecuenciaRuta.getTbSecuenciaRepartoPK().getIdCorrRutaReparto());
                suministroSecuenciaLecturas.setSectorComercialRuta("" + buscaSecuenciaRuta.getTbRutaReparto().getIdSectorComercial());
            } else {
                suministroSecuenciaLecturas.setNumCorrRutaLectura("");
            }

        } catch (Exception e) {
            throw e;
        } finally {
            Sesion.cerrarSession(s);
        }

        return suministroSecuenciaLecturas;
    }

    @Override
    public List<TableBeanBinding_SecuenciaReparto> buscarTBBSecuenciasRutaReparto(int numCorrRuta) {
        Session s = null;
        List<TableBeanBinding_SecuenciaReparto> tbbsr = null;
        try {
            s = Sesion.getSesionComercial();
            tbbsr = administrarSuministroDAOLocal.buscarTBBSecuenciasRutaReparto(s, numCorrRuta);
            filtrarHabilitadosSecuenciaRutaReparto(tbbsr);
        } finally {
            Sesion.cerrarSession(s);
        }
        return tbbsr;
    }

    private void filtrarHabilitadosSecuenciaRutaReparto(List<TableBeanBinding_SecuenciaReparto> tbbsr) {
        List<TableBeanBinding_SecuenciaReparto> listaSecuenciaDeshabilitada = new ArrayList<TableBeanBinding_SecuenciaReparto>(1);
        if (tbbsr != null && !tbbsr.isEmpty()) {
            for (TableBeanBinding_SecuenciaReparto secuenciaLectura : tbbsr) {
                if (!secuenciaLectura.isHabilitado()) {
                    listaSecuenciaDeshabilitada.add(secuenciaLectura);
                }
            }
            if (!listaSecuenciaDeshabilitada.isEmpty()) {
                tbbsr.removeAll(listaSecuenciaDeshabilitada);
            }
        }
    }

    @Override
    public SolicitudSuministro buscarInfoRptaSimpleSolicitud(long numSolicitud) throws RuntimeException {
        Session s = null;
        SolicitudSuministro solicitudSuministro = null;
        try {
            s = Sesion.getSesionComercial();
            Collection<TbSolicitudServiciosSolicitados> listaServiciosSolicitadoses = null;
            Collection<TbSolicitudDatosComplementarios> listaDatosComplementarioses = null;
            TbSolicitudDatosComplementarios tbSolicitudDatosComplementariosSolicitante = null;
            TbSuministro tbSuministro = null;
            TbSolicitudServicio tbSolicitudServicio = administrarSolicitudesDAOLocal.buscarSolicitudServicio_DC(s, numSolicitud);

            if (tbSolicitudServicio == null) throw new ExceptionAdministrarSolicitudes("NO EXISTE SOLICITUD DE SERVICIO");            
            TbSeguimientoSolicitudServicio tbSeguimientoSolicitudServicio = administrarSolicitudesDAOLocal.buscarUltimoSeguimientoSolicitudServicio(s, numSolicitud);
            if (tbSeguimientoSolicitudServicio == null) throw new ExceptionAdministrarSolicitudes("SOLICITUD " + numSolicitud + " NO CUENTA CON SEGUIMIENTO");            
            listaServiciosSolicitadoses = tbSolicitudServicio.getTbSolicitudServiciosSolicitadosCollection();
            listaDatosComplementarioses = tbSolicitudServicio.getTbSolicitudDatosComplementariosCollection();
            if (listaServiciosSolicitadoses == null || listaServiciosSolicitadoses.size() != 1) throw new ExceptionAdministrarSolicitudes("SOLICITUD DE SERVICIO DEBE CONTAR CON SOLO UN SERVICIO SOLICITADO");            
            if (listaDatosComplementarioses == null || listaDatosComplementarioses.isEmpty()) throw new ExceptionAdministrarSolicitudes("SOLICITUD DE SERVICIO NO CUENTA CON SOLICITANTE");           
            tbSuministro = tbSolicitudServicio.getTbSuministro();
            if (tbSuministro == null) throw new ExceptionAdministrarSolicitudes("SOLICITUD DE SERVICIO DEBE PROVENIR DE UN SUMINISTRO");            
            List<TbSolicitudServiciosSolicitados> listaServiciosSolicitados = (List<TbSolicitudServiciosSolicitados>) listaServiciosSolicitadoses;
            TbSolicitudServiciosSolicitados tbSolicitudServiciosSolicitado = listaServiciosSolicitados.get(0);
            TbOficioRpta tbOficioRpta = null;
            if (Parametro.SERVICIO_CAMBIO_TITULAR.getInt() != tbSolicitudServiciosSolicitado.getTbSolicitudServiciosSolicitadosPK().getNumServicio() && Parametro.SERVICIO_CONFIRMACION_CAMBIO_TITULAR.getInt() != tbSolicitudServiciosSolicitado.getTbSolicitudServiciosSolicitadosPK().getNumServicio()) 
                throw new ExceptionAdministrarSolicitudes("EL SERVICIO SOLICITADO DEBE SER AFIN AL PROCESO DE CAMBIO DE NOMBRE Y RAZON SOCIAL");            
            if (Parametro.SERVICIO_CAMBIO_TITULAR.getInt() == tbSolicitudServiciosSolicitado.getTbSolicitudServiciosSolicitadosPK().getNumServicio()) {
                if (tbSolicitudServicio.getFlagRespuestaSimple() != null) throw new ExceptionAdministrarSolicitudes("LA SOLICITUD YA TIENE RESPUESTA");                
            } else if (Parametro.SERVICIO_CONFIRMACION_CAMBIO_TITULAR.getInt() == tbSolicitudServiciosSolicitado.getTbSolicitudServiciosSolicitadosPK().getNumServicio()) {
                tbOficioRpta = tbSolicitudServicio.getTbOficioRpta();
                if (tbOficioRpta == null) throw new ExceptionAdministrarSolicitudes("LA SOLICITUD ES DE " + Parametro.SERVICIO_CONFIRMACION_CAMBIO_TITULAR.getDescripcion() + "POR LO TANTO DEBE PROVENIR DE UN OFICIO DE RESPUESTA");                
            }

            TbSolicitudServicio tbSolicitudServicioCambioTitular = (tbOficioRpta != null) ? tbOficioRpta.getTbSolicitudServicio() : tbSolicitudServicio;
            System.out.println("SE VA A VERIFICAR " + tbSolicitudServicioCambioTitular.getNumSolicitud());
            if (Boolean.TRUE.equals(tbSolicitudServicioCambioTitular.getFlagCambioTitularEjecutado())) throw new ExceptionAdministrarSolicitudes("YA SE HIZO EL CAMBIO DE TITULAR DE LA SOLICITUD Nro " + tbSolicitudServicioCambioTitular.getNumSolicitud() + " EL DÍA " + Fecha.cambiarFormatoInmediato(tbSolicitudServicioCambioTitular.getFechaCambioTitularEjecutado(), Fecha.DATE_FORMAT_DATETIME_12HOURS));            
            if (!Parametro.IdArea_CATASTRO_COMERCIAL.compare(tbSeguimientoSolicitudServicio.getIdAreaSiguienteT().trim())) throw new ExceptionAdministrarSolicitudes("LA SOLICITUD NO HA SIDO DERIVADA A CATASTRO");            
            for (TbSolicitudDatosComplementarios tbSolicitudDatosComplementarios : listaDatosComplementarioses) {
                if (Parametro.IdTipoComplementoSolicitudT_SOLICITANTE.compare(
                        tbSolicitudDatosComplementarios.getTbSolicitudDatosComplementariosPK().getIdTipoComplementoSolicitudT())) {
                    tbSolicitudDatosComplementariosSolicitante = tbSolicitudDatosComplementarios;
                }
            }
            String nombreTitularSuministro = tbSuministro.getNombreTitularSuministro();
            int idDistrito = tbSuministro.getIdDistrito();
            int idProvincia = tbSuministro.getIdProvincia();
            TbDistrito tbDistrito = servicioListas.buscarDistrito(idProvincia, idDistrito);
            String direccionPredio = tbSuministro.getDireccionPredio() + ", " + tbDistrito.getTbProvincia().getDescripcionProvincia() + "-" + tbDistrito.getDescripcionDistrito();
            Long numInscripcion = tbSuministro.getNumInscripcion();
            String nombre = tbSolicitudDatosComplementariosSolicitante.getNombre();
            String apellidoMaterno = tbSolicitudDatosComplementariosSolicitante.getApellidoMaterno();
            String apellidoPaterno = tbSolicitudDatosComplementariosSolicitante.getApellidoPaterno();
            String codigoCatastral = Funciones.generarCodigoCatastral(tbSuministro.getIdProvincia(), tbSuministro.getIdDistrito(), tbSuministro.getIdSector(), tbSuministro.getIdManzana(), tbSuministro.getLote(), tbSuministro.getSublote());
            String nombreSolicitante = Funciones.getNombreCompleto(nombre, apellidoPaterno, apellidoMaterno);
            String codigoSolicitante = tbSolicitudDatosComplementariosSolicitante.getCodigoCliente();
            String idTipoDocumentoT = tbSolicitudDatosComplementariosSolicitante.getIdTipoDocumentoT();
            Parametro tipoDocumento = Funciones.getTipoDocumento(idTipoDocumentoT);
            TbSolicitudClienteRucEstablecimiento tbSolicitudClienteRucEstablecimiento = tbSolicitudServicio.getTbSolicitudClienteRucEstablecimiento();
            String establecimiento = null;
            if (tbSolicitudClienteRucEstablecimiento != null) establecimiento = tbSolicitudClienteRucEstablecimiento.getRazonSocial();          
            TbSuministroTitular titular = administrarSuministroDAOLocal.buscarTbSuministroTitularDeSuministro(s, numInscripcion);
            Parametro tipoDocumentoCliente = Funciones.getTipoDocumento(titular.getTbCliente().getTbClientePK().getIdTipoDocumentoT());

            solicitudSuministro = new SolicitudSuministro();
            solicitudSuministro.setCodigoCatastral(codigoCatastral);
            solicitudSuministro.setDireccionPredio(direccionPredio);
            solicitudSuministro.setDocumentoSolicitante(codigoSolicitante);
            solicitudSuministro.setIdTipoDocumentoCliente(tipoDocumentoCliente.getVal());
            solicitudSuministro.setTipoDocumentoCliente(tipoDocumentoCliente.getDescripcion());
            solicitudSuministro.setDocumentoCliente(titular.getTbCliente().getTbClientePK().getIdCliente());
            solicitudSuministro.setNombreCliente(nombreTitularSuministro);
            solicitudSuministro.setNombreSolicitante(nombreSolicitante);
            solicitudSuministro.setNumInscripcion(numInscripcion);
            solicitudSuministro.setNumSolicitud(numSolicitud);
            solicitudSuministro.setTipoDocumentoSolicitante(tipoDocumento.getDescripcion());
            solicitudSuministro.setIdTipoDocumentoSolicitante(tipoDocumento.getVal());
            solicitudSuministro.setEstablecimiento(establecimiento);
            if (tbOficioRpta != null) solicitudSuministro.setOficioNumero(tbOficioRpta.getTbOficioRptaPK().getOficioNumero());           
            verlog.debug(JSONSerializer.toJSON(solicitudSuministro).toString());
        } finally {
            Sesion.cerrarSession(s);
        }
        return solicitudSuministro;
    }

    @Override
    public SolicitudSuministro buscarInfoRptaSimpleSolicitudOficioRespuesta(long numSolicitud) throws RuntimeException {
        Session s = null;
        SolicitudSuministro solicitudSuministro = null;
        try {
            s = Sesion.getSesionComercial();
            Collection<TbSolicitudServiciosSolicitados> listaServiciosSolicitadoses = null;
            Collection<TbSolicitudDatosComplementarios> listaDatosComplementarioses = null;
            TbSolicitudDatosComplementarios tbSolicitudDatosComplementariosSolicitante = null;
            TbSuministro tbSuministro = null;
            TbSolicitudServicio tbSolicitudServicio = administrarSolicitudesDAOLocal.buscarSolicitudServicio_DC(s, numSolicitud);

            if (tbSolicitudServicio == null) throw new ExceptionAdministrarSolicitudes("NO EXISTE SOLICITUD DE SERVICIO");            
            TbSeguimientoSolicitudServicio tbSeguimientoSolicitudServicio = administrarSolicitudesDAOLocal.buscarUltimoSeguimientoSolicitudServicio(s, numSolicitud);
            if (tbSeguimientoSolicitudServicio == null) throw new ExceptionAdministrarSolicitudes("SOLICITUD NO CUENTA CON SEGUIMIENTO");            
            if (!Parametro.IdArea_COMERCIALIZACION.compare(tbSeguimientoSolicitudServicio.getIdAreaSiguienteT().trim())) throw new ExceptionAdministrarSolicitudes("LA SOLICITUD NO HA SIDO DERIVADA A COMERCIALIZACION");            
            listaServiciosSolicitadoses = tbSolicitudServicio.getTbSolicitudServiciosSolicitadosCollection();
            listaDatosComplementarioses = tbSolicitudServicio.getTbSolicitudDatosComplementariosCollection();
            if (listaServiciosSolicitadoses == null || listaServiciosSolicitadoses.size() != 1) throw new ExceptionAdministrarSolicitudes("SOLICITUD DE SERVICIO DEBE CONTAR CON SOLO UN SERVICIO SOLICITADO");            
            if (listaDatosComplementarioses == null || listaDatosComplementarioses.isEmpty()) throw new ExceptionAdministrarSolicitudes("SOLICITUD DE SERVICIO NO CUENTA CON SOLICITANTE");            
            tbSuministro = tbSolicitudServicio.getTbSuministro();
            if (tbSuministro == null) throw new ExceptionAdministrarSolicitudes("SOLICITUD DE SERVICIO DEBE PROVENIR DE UN SUMINISTRO");            
            List<TbSolicitudServiciosSolicitados> listaServiciosSolicitados = (List<TbSolicitudServiciosSolicitados>) listaServiciosSolicitadoses;
            TbSolicitudServiciosSolicitados tbSolicitudServiciosSolicitado = listaServiciosSolicitados.get(0);
            if (Parametro.SERVICIO_CAMBIO_TITULAR.getInt() != tbSolicitudServiciosSolicitado.getTbSolicitudServiciosSolicitadosPK().getNumServicio()) throw new ExceptionAdministrarSolicitudes("EL SERVICIO SOLICITADO DEBE SER " + Parametro.SERVICIO_CAMBIO_TITULAR.getDescripcion());            
            if (tbSolicitudServicio.getFlagRespuestaSimple() == null) throw new ExceptionAdministrarSolicitudes("LA SOLICITUD NO TIENE RESPUESTA");            
            Collection<TbOficioRpta> tbOficioRptaCollection = tbSolicitudServicio.getTbOficioRptaCollection();
            if (tbOficioRptaCollection != null && !tbOficioRptaCollection.isEmpty()) {
                for(TbOficioRpta tbOficioRpta : tbOficioRptaCollection){
                    if(!tbOficioRpta.getFlagAnulado()) {
                        throw new ExceptionAdministrarSolicitudes("YA SE HA GENERADO UN OFICIO DE RESPUESTA PARA LA SOLICITUD N&Uacute;MERO " + numSolicitud);
                    }
                }
            }
            TbContratoSuministroPendiente tbContratoSuministroPendiente = (TbContratoSuministroPendiente) s.getNamedQuery("TbContratoSuministroPendiente.findByNumInscripcion").setLong("numInscripcion", tbSuministro.getNumInscripcion()).uniqueResult();
            if (tbContratoSuministroPendiente != null && Boolean.TRUE == !tbContratoSuministroPendiente.getTbOficioRpta().getFlagAnulado()) throw new ExceptionAdministrarSolicitudes("YA SE HA GENERADO EL PRE-CONTRATO " + tbContratoSuministroPendiente.getIdCorrNumContratoPendiente() + " POR OFICIO DE RESPUESTA DE " + (tbContratoSuministroPendiente.getTbOficioRpta().getIdTipoOficioRespuestaT().equals(Parametro.idTipoOficioRpta_OFICIO_SOLICITUD_FACTIBILIDAD.getVal()) ? "FACTIBILIDAD" : "CAMBIO DE TITULAR") + " DE SOLICITUD " + tbContratoSuministroPendiente.getTbOficioRpta().getTbSolicitudServicio().getNumSolicitud() + " PARA EL SUMINISTRO Nro " + tbSuministro.getNumInscripcion());
            for (TbSolicitudDatosComplementarios tbSolicitudDatosComplementarios : listaDatosComplementarioses) {
                if (Parametro.IdTipoComplementoSolicitudT_SOLICITANTE.compare(
                        tbSolicitudDatosComplementarios.getTbSolicitudDatosComplementariosPK().getIdTipoComplementoSolicitudT())) {
                    tbSolicitudDatosComplementariosSolicitante = tbSolicitudDatosComplementarios;
                }
            }

            String nombreTitularSuministro = tbSuministro.getNombreTitularSuministro();
            Long numInscripcion = tbSuministro.getNumInscripcion();
            int idDistrito = tbSuministro.getIdDistrito();
            int idProvincia = tbSuministro.getIdProvincia();
            TbDistrito tbDistrito = servicioListas.buscarDistrito(idProvincia, idDistrito);
            String direccionPredio = tbSuministro.getDireccionPredio() + ", " + tbDistrito.getTbProvincia().getDescripcionProvincia() + "-" + tbDistrito.getDescripcionDistrito();
            String nombre = tbSolicitudDatosComplementariosSolicitante.getNombre();
            String apellidoMaterno = tbSolicitudDatosComplementariosSolicitante.getApellidoMaterno();
            String apellidoPaterno = tbSolicitudDatosComplementariosSolicitante.getApellidoPaterno();
            String codigoCatastral = Funciones.generarCodigoCatastral(tbSuministro.getIdProvincia(), tbSuministro.getIdDistrito(), tbSuministro.getIdSector(), tbSuministro.getIdManzana(), tbSuministro.getLote(), tbSuministro.getSublote());
            String nombreSolicitante = Funciones.getNombreCompleto(nombre, apellidoPaterno, apellidoMaterno);
            String codigoSolicitante = tbSolicitudDatosComplementariosSolicitante.getCodigoCliente();
            Parametro tipoDocumentoSolicitante = Funciones.getTipoDocumento(tbSolicitudDatosComplementariosSolicitante.getIdTipoDocumentoT());
            TbSuministroTitular titular = administrarSuministroDAOLocal.buscarTbSuministroTitularDeSuministro(s, numInscripcion);
            Parametro tipoDocumentoCliente = Funciones.getTipoDocumento(titular.getTbCliente().getTbClientePK().getIdTipoDocumentoT());
            TbSolicitudClienteRucEstablecimiento tbSolicitudClienteRucEstablecimiento = tbSolicitudServicio.getTbSolicitudClienteRucEstablecimiento();
            String establecimiento = null;
            if (tbSolicitudClienteRucEstablecimiento != null) establecimiento = tbSolicitudClienteRucEstablecimiento.getRazonSocial();            
            solicitudSuministro = new SolicitudSuministro();
            solicitudSuministro.setCodigoCatastral(codigoCatastral);
            solicitudSuministro.setDireccionPredio(direccionPredio);
            solicitudSuministro.setIdTipoDocumentoSolicitante(tipoDocumentoSolicitante.getVal());
            solicitudSuministro.setTipoDocumentoSolicitante(tipoDocumentoSolicitante.getDescripcion());
            solicitudSuministro.setIdTipoDocumentoCliente(tipoDocumentoCliente.getVal());
            solicitudSuministro.setTipoDocumentoCliente(tipoDocumentoCliente.getDescripcion());
            solicitudSuministro.setDocumentoCliente(titular.getTbCliente().getTbClientePK().getIdCliente());
            solicitudSuministro.setDocumentoSolicitante(codigoSolicitante);
            solicitudSuministro.setNombreCliente(nombreTitularSuministro);
            solicitudSuministro.setNombreSolicitante(nombreSolicitante);
            solicitudSuministro.setNumInscripcion(numInscripcion);
            solicitudSuministro.setNumSolicitud(numSolicitud);
            solicitudSuministro.setFlagRespuestaSimple(tbSolicitudServicio.getFlagRespuestaSimple());
            solicitudSuministro.setTareaARealizar(tbSeguimientoSolicitudServicio.getTareaAreaSiguiente());
            solicitudSuministro.setEstablecimiento(establecimiento);
            verlog.debug(JSONSerializer.toJSON(solicitudSuministro).toString());
        } finally {
            Sesion.cerrarSession(s);
        }
        return solicitudSuministro;
    }

    @Override
    public List<TbRutaLectura> buscaRutaLectura(int idProvincia, int idDistrito) throws Exception {
        Session s = null;
        List<TbRutaLectura> lista = new ArrayList<TbRutaLectura>();
        try {
            s = Sesion.getSesionComercial();
            lista = administrarPadronLecturasDAOLocal.buscaRutaLectura(s, idProvincia, idDistrito);
        } catch (Exception ex) {
            throw ex;
        } finally {
            Sesion.cerrarSession(s);
        }
        return lista;
    }

    @Override
    public boolean guardaSecuenciaReparto(Integer rutaReparto, Long inscripcion, Integer secuencia, String obs, Integer prov, Integer dist) throws Exception {
        boolean exito = this.administrarSuministroDAOLocal.guardaSecuenciaReparto(rutaReparto, inscripcion, secuencia, obs, prov, dist);
        if (exito) {
            Session s = null;
            try {
                s = Sesion.getSesionComercial();
                TbRutaReparto tbRutaReparto = (TbRutaReparto) s.createCriteria(TbRutaReparto.class).add(Expression.eq("idCorrRutaReparto", rutaReparto)).uniqueResult();
                TbComportamientoComercial comportamientoComercial = new TbComportamientoComercial();
                comportamientoComercial.setDescripcion("ASIGNACIÓN RUTA REPARTO: " + tbRutaReparto.getNumRutaReparto() + ", CON SECUENCIA: " + secuencia + " POR USUARIO " + servicioUsuario.getDniUsuario() + " - " + servicioUsuario.getUsuarioLogueado());
                comportamientoComercial.setFechaProceso(Calendar.getInstance().getTime());
                comportamientoComercial.setIdTipoAnexo(Parametro.IdAnexo_SUMINISTRO_RUTA_REPARTO.getVal());
                comportamientoComercial.setNumAnexo(tbRutaReparto.getNumRutaReparto() + " - " + secuencia);
                comportamientoComercial.setTbSuministro(new TbSuministro(inscripcion));
                s.save(comportamientoComercial);
                s.flush();
            } finally {
                Sesion.cerrarSession(s);
            }
        }
        return exito;
    }

    @Override
    public TO_SuministroGrupo buscarTO_SuministroGrupo(Long nunInscripcion) throws ExceptionUsuario, ExceptionAdministrarSuministro, Exception {
        Session s = null;
        TO_SuministroGrupo suministroGrupo = new TO_SuministroGrupo();
        try {
            s = Sesion.getSesionComercial();
            TbSuministro suministro = administrarSuministroDAOLocal.buscarSuministroL(s, nunInscripcion);
            verificarSuministro(suministro);
            servicioUsuario.verificarUsuarioProvDist(suministro.getIdProvincia(), suministro.getIdDistrito());

            suministroGrupo.setNumInscripcion(nunInscripcion);
            suministroGrupo.setNombre(suministro.getNombreTitularSuministro());
            if (suministro.getTbGrupo() == null) {
                suministroGrupo.setNumGrupo(null);
            } else {
                throw new ExceptionAdministrarSuministro("EL SUMINISTRO YA TIENE ASIGNADO UN GRUPO");
            }
        } catch (ExceptionUsuario eu) {
            throw eu;
        } catch (ExceptionAdministrarSuministro ea) {
            throw ea;
        } catch (Exception e) {
            throw e;
        } finally {
            Sesion.cerrarSession(s);
        }
        return suministroGrupo;
    }

    @Override
    public Integer buscarContratoPorSuministro(Long numInscripcion) throws ExceptionAdministrarSuministro, Exception {
        Session s = null;
        Integer numContrato = null;
        try {
            s = Sesion.getSesionComercial();
            numContrato = this.administrarSuministroDAOLocal.buscarContratoPorSuministro(s, numInscripcion);
            if (numContrato == null) {
                throw new ExceptionAdministrarSuministro("EL SUMINISTRO " + numInscripcion + " NO POSEE CONTRATO");
            }
        } catch (ExceptionAdministrarSuministro ea) {
            throw ea;
        } catch (Exception e) {
            throw e;
        } finally {
            Sesion.cerrarSession(s);
        }
        return numContrato;
    }

    private void evaluarRegistroSuministroHijo(TO_SuministroHijo suministroHijo) throws NullPointerException, ExceptionAdministrarSuministro {

        if (suministroHijo == null) {
            throw new NullPointerException("DATOS DE SUMINISTRO HIJO ES NULO");
        }

        if (suministroHijo.getNumInscripcionPadre() == null) {
            throw new NullPointerException("NumInscripcionPadre ES NULO");
        }

        if (!(Parametro.IdTipoSuministroT_MULTIFAMILIAR_AREA_COMUN.compare(suministroHijo.getIdTipoSuministroT()) || Parametro.IdTipoSuministroT_MULTIFAMILIAR_SECUNDARIA.compare(suministroHijo.getIdTipoSuministroT()))) {
            throw new ExceptionAdministrarSuministro("EL SUMINISTRO A REGISTRAR DEBE SER MULTIFAMILIAR &Aacute;REA COMUN/SECUNDARIO");
        }

        if (suministroHijo.getDireccionPredio().isEmpty()) {
            throw new ExceptionAdministrarSuministro("DIRECCI&Oacute;N DEL PREDIO DEL SUMINISTRO HIJO ESTA VAC&Iacute;A");
        }
        if (suministroHijo.getIdTipoSuministroT().isEmpty()) {
            throw new ExceptionAdministrarSuministro("NO SE HA ASIGNADO UN TIPO DE SUMINISTRO (&Aacute;REA COMUN O SECUNARIA)");
        }
        if (suministroHijo.getTbSuministroTitulars() == null) {
            throw new NullPointerException("LA LISTA DE TITULARES DEL SUMINISTRO ES NULA");
        }
        if (suministroHijo.getTbSuministroTitulars().isEmpty()) {
            throw new ExceptionAdministrarSuministro("LA LISTA DE TITULARES ESTA VAC&Iacute;A");
        }

        if (Parametro.IdTipoSuministroT_MULTIFAMILIAR_SECUNDARIA.compare(suministroHijo.getIdTipoSuministroT())) {
            if (suministroHijo.getNumApartamentoPredioDireccion().isEmpty()) {
                throw new ExceptionAdministrarSuministro("NO SE HA ASIGNADO UN N&Uacute;MERO DE APARTAMENTO PARA LA DIRECCI&Oacute;N DEL PREDIO DEL SUMINISTRO MULTIFAMILIAR SECUNDARIO");
            }
            if (suministroHijo.getDireccionRepartoRecibo().isEmpty()) {
                throw new ExceptionAdministrarSuministro("NO SE HA ASIGNADO UNA DIRECCI&Oacute;N DE REPARTO PARA EL SUMINISTRO MULTIFAMILIAR SECUNDARIO");
            }
        }

        if (suministroHijo.getSublotePredio() <= 0) {
            throw new ExceptionAdministrarSuministro("EL N&Uacute;MERO DE SUBLOTE ESCOGIDO PARA EL PREDIO DEL SUMINISTRO MULTIFAMILIAR &Aacute;REA COMUN/SECUNDARIO DEBE SER MAYOR QUE 0");
        }

    }

    @Override
    public boolean registrarMultiFamiliarPrincipal(ObjetoRegistrarSuministro objetoRegistrarSuministro) throws NullPointerException, ExceptionAdministrarSuministro {
        evaluarRegistroMultiFamiliarPrincipal(objetoRegistrarSuministro);
        return true;
    }

    private void evaluarRegistroMultiFamiliarPrincipal(ObjetoRegistrarSuministro objetoRegistrarSuministro) throws NullPointerException, ExceptionAdministrarSuministro {
        if (objetoRegistrarSuministro == null) {
            throw new NullPointerException("OBJETO REGISTRAR SUMINISTRO ES NULO");
        }
        if (objetoRegistrarSuministro.getTbConexionAgua() == null && objetoRegistrarSuministro.getTbConexionDesague() == null) {
            throw new NullPointerException("LAS CONEXIONES DE AGUA Y/O DESAG&Uuml;E SON NULAS");
        }
        if (objetoRegistrarSuministro.getTbSuministro() == null) {
            throw new NullPointerException("EL SUMINISTRO ES NULO");
        }
        if (objetoRegistrarSuministro.getTbSuministroTitular() == null) {
            throw new NullPointerException("SUMINISTRO_TITULAR ES NULO");
        }
        if (!(objetoRegistrarSuministro.getListaTO_TableBeanBinding_UnidadUso() == null) || (objetoRegistrarSuministro.getListaTO_TableBeanBinding_UnidadUso().isEmpty())) {
            throw new ExceptionAdministrarSuministro("LISTA DE UNIDADES DEBE SER NULA O VAC&Iacute;A");
        }
        if (objetoRegistrarSuministro.getListaTO_TableBeanBinding_UnidadUso().isEmpty()) {
            throw new ExceptionAdministrarSuministro("LISTA DE UNIDADES ESTÁ VAC&Iacute;A");
        }
        if (!Parametro.IdTipoSuministroT_MULTIFAMILIAR_PRINCIPAL.compare(objetoRegistrarSuministro.getTbSuministro().getIdTipoSuministroT())) {
            throw new ExceptionAdministrarSuministro("EL TIPO DE SUMINISTRO DEBE SER :" + Parametro.IdTipoSuministroT_MULTIFAMILIAR_PRINCIPAL);
        }
        if (!Parametro.IdTipoSuministroT_MULTIFAMILIAR_PRINCIPAL.compare(objetoRegistrarSuministro.getTbSuministro().getIdTipoSuministroT())) {
            throw new ExceptionAdministrarSuministro("EL TIPO DE SUMINISTRO ELEGIDO NO CORRESPONDE A UN MULTIFAMILIAR PRINCIPAL");
        }
//        if (!Parametro.IdTipoResponsableT_PROPIETARIO.compare(objetoRegistrarSuministro.getTbSuministroTitular().getIdTipoResponsableT())) {
//            throw new ExceptionAdministrarSuministro("EL TIPO DE RESPONSABLE DEL SUMINISTRO DEBE SER PROPIETARIO");
//        }
    }

    @Override
    public boolean buscarSuministroxNumContrato(int numContrato) throws Exception {
        Session s = null;
        boolean flag = false;
        try {
            s = Sesion.getSesionComercial();
            flag = administrarSuministroDAOLocal.buscarSuministroxNumContrato(s, numContrato);
        } catch (Exception e) {
            throw e;
        } finally {
            Sesion.cerrarSession(s);
        }
        return flag;
    }

    @Override
    public String buscarSumiTitularByNumInscripcionIdCliente(String numInscripcion, String idCliente) throws Exception {
        String cad = null;
        Session s = null;
        try {
            s = Sesion.getSesionComercial();
            cad = administrarSuministroDAOLocal.findSumiTitularByNumInscripcionIdCliente(s, numInscripcion, idCliente);
        } catch (Exception e) {
            throw e;
        } finally {
            Sesion.cerrarSession(s);
        }
        return cad;
    }

    @Override
    public List<ca_TableBeanBinding_Suministros_x_CodCastastral> buscarSuministrosPorIdCliente(String idCliente) throws Exception {
        List<ca_TableBeanBinding_Suministros_x_CodCastastral> lista = new ArrayList<ca_TableBeanBinding_Suministros_x_CodCastastral>();
        Session s = null;
        try {
            s = Sesion.getSesionComercial();
            lista = administrarSuministroDAOLocal.buscarSuministrosPorIdCliente(s, idCliente);
        } finally {
            Sesion.cerrarSession(s);
        }
        return lista;
    }

    @Override
    public TO_DatosRegSum buscarDatosSuministro(Integer numContrato, String tipoSuministro) throws ExceptionAdministrarSuministro, Exception {
        TO_DatosRegSum tO_DatosRegSum = new TO_DatosRegSum();
        Session s = null;
        try {
            s = Sesion.getSesionComercial();
            if (administrarSuministroDAOLocal.buscarSuministroxNumContrato(s, numContrato)) {
                throw new ExceptionAdministrarSuministro("YA EXISTE UN SUMINISTRO ASIGNADO CON ESE NUM. DE CONTRATO");
            }
            TbContratoSuministro tbContratoSuministro = administrarContratoDAOLocal.buscarContrato(s, numContrato);
            if (tbContratoSuministro == null) {
                throw new ExceptionAdministrarSuministro("CONTRATO NO ENCONTRADO");
            }
            Long numSolInicial = administrarSolicitudesDAOLocal.buscarNumSolInicial_Contrato(s, numContrato);
            if (numSolInicial == null) {
                throw new ExceptionAdministrarSuministro("NO EXISTE SOLICITUD DE SERVICIO ASOCIADA AL NUM. DE CONTRATO");
            }
            TbSolicitudServicio tbSolicitudServicio = consultaMACDAOLocal.buscarSolicitud(s, numSolInicial);
            if (tbSolicitudServicio == null) {
                throw new ExceptionAdministrarSuministro("NO EXISTE SOLICITUD DE SERVICIO");
            }
            Long numFactibilidad = this.administrarFactibilidadDAOLocal.buscarNumFactibilidadPorNumSolicitud(s, tbSolicitudServicio.getNumSolicitud());
            if (numFactibilidad == null) {
                throw new ExceptionAdministrarSuministro("NO EXISTE FACTIBILIDAD PARA LA SOLICITUD DEL CONTRATO");
            }
            List<TO_FactibilidadUnidUso> listaUnidUsoFact = administrarFactibilidadDAOLocal.buscarTO_FactibilidadUus(s, numFactibilidad);
            if (listaUnidUsoFact == null || listaUnidUsoFact.isEmpty()) {
                throw new ExceptionAdministrarSuministro("NO EXISTEN FACTIBILIDADES DE UNIDADES DE USO ");
            }

            TbPredio tbPredio = this.administrarPredioDAOLocal.buscarPredioxNumFactibilidad(s, numFactibilidad);
            if (tbPredio == null) {
                throw new ExceptionAdministrarSuministro("NO EXISTE UN PREDIO ASIGNADO PARA EL REGISTRO DE SUMINISTRO");
            }

            TO_Predio to_predio = new TO_Predio();
            TO_Cliente to_cliente = new TO_Cliente();
            TO_Direccion to_clienteDireccion = new TO_Direccion();
            TO_Direccion to_predioDireccion = new TO_Direccion();

            to_predio.setIdPredio(tbPredio.getNumPredio());
            to_predio.setIdProvi(tbPredio.getTbManzana().getTbManzanaPK().getIdProvincia());
            to_predio.setIdDistri(tbPredio.getTbManzana().getTbManzanaPK().getIdDistrito());
            to_predio.setSectorComercial(tbPredio.getTbManzana().getTbManzanaPK().getIdSectorComercial());
            to_predio.setIdManzana(tbPredio.getTbManzana().getTbManzanaPK().getIdManzana());
            to_predio.setIdLote(tbPredio.getLote());
            to_predio.setIdSubLote(tbPredio.getSublote());
            to_predio.setNumSuministroElectrico(tbPredio.getNumSuministroElectrico());
            TbPredioTitular tbPredioTitular = tbPredio.getTbPredioTitular();
            if (tbPredioTitular != null) {
                to_predio.setNombreTitular(HelperCadenas.convierteComillasQuotHtml(tbPredioTitular.getNombre()));
                to_predio.setApPaternoTitular(HelperCadenas.convierteComillasQuotHtml(tbPredioTitular.getApellidoPaterno()));
                to_predio.setApMaternoTitular(HelperCadenas.convierteComillasQuotHtml(tbPredioTitular.getApellidoMaterno()));
                to_predio.setIdTipoDocTitular(HelperCadenas.convierteComillasQuotHtml(tbPredioTitular.getIdTipoDocumentoT()));
            }
            to_predio.setNombreCompletoTitular(HelperCadenas.convierteComillasQuotHtml(to_predio.getNombreCompletoTitular()));
            to_predioDireccion.setIdProvincia(tbPredio.getTbPredioDireccion().getIdProvincia());
            to_predioDireccion.setIdDistrito(tbPredio.getTbPredioDireccion().getIdDistrito());
            to_predioDireccion.setNumVia(tbPredio.getTbPredioDireccion().getTbVia().getNumVia());
            to_predioDireccion.setNumZona(tbPredio.getTbPredioDireccion().getTbZona().getNumZona());
            to_predioDireccion.setLote(tbPredio.getTbPredioDireccion().getLote());
            to_predioDireccion.setManzana(tbPredio.getTbPredioDireccion().getManzana());
            to_predioDireccion.setNumero(tbPredio.getTbPredioDireccion().getNumero());
            to_predioDireccion.setPiso(tbPredio.getTbPredioDireccion().getPiso());
            to_predioDireccion.setReferencia(HelperCadenas.convierteComillasQuotHtml(tbPredio.getTbPredioDireccion().getReferencia()));
            to_predioDireccion.setDescVia(HelperCadenas.convierteComillasQuotHtml(tbPredio.getTbPredioDireccion().getTbVia().getDescripcionVia()));
            to_predioDireccion.setDescZona(HelperCadenas.convierteComillasQuotHtml(tbPredio.getTbPredioDireccion().getTbZona().getDescripcionZona()));
            to_predioDireccion.setTipoVia(tbPredio.getTbPredioDireccion().getTbVia().getIdTipoViaT());
            to_predioDireccion.setTipoZona(tbPredio.getTbPredioDireccion().getTbZona().getIdTipoZonaT());
            to_predioDireccion.setDepartamento(tbPredio.getTbPredioDireccion().getNroDepartamento());
            to_predioDireccion.setDescDistrito(tbPredio.getTbPredioDireccion().getTbVia().getTbDistrito().getDescripcionDistrito());
            to_predioDireccion.setDescProvincia(tbPredio.getTbPredioDireccion().getTbVia().getTbDistrito().getTbProvincia().getDescripcionProvincia());
            to_predioDireccion.setDireccionCompleta(HelperCadenas.convierteComillasQuotHtml(tbPredio.getDireccionPredioConjunta()));
            to_cliente.setTbClientePK(new TbClientePK(tbPredio.getTbPredioTitular().getIdTipoDocumentoT(), tbPredio.getTbPredioTitular().getIdCliente()));
            to_cliente.setNombreCliente(HelperCadenas.convierteComillasQuotHtml(tbPredio.getTbPredioTitular().getNombre()));
            to_cliente.setApellidoPaterno(HelperCadenas.convierteComillasQuotHtml(tbPredio.getTbPredioTitular().getApellidoPaterno()));
            to_cliente.setApellidoMaterno(HelperCadenas.convierteComillasQuotHtml(tbPredio.getTbPredioTitular().getApellidoMaterno()));
            to_cliente.setNombreCompletoCliente(HelperCadenas.convierteComillasQuotHtml(to_cliente.getNombreCompletoCliente()));
            to_clienteDireccion = to_predioDireccion;
            // to_clienteDireccion.setDireccionCompleta(tbPredio.getDireccionPredioConjunta());

            TbFactibilidad tbFactibilidad = administrarFactibilidadDAOLocal.buscarFactibilidad(s, numFactibilidad);
            TO_Factibilidad to_factibilidad = new TO_Factibilidad();
            to_factibilidad.setCoaguaLongitud(tbFactibilidad.getCoaguaLongitud());
            to_factibilidad.setCodesaLongitud(tbFactibilidad.getCodesaLongitud());
            to_factibilidad.setIdCoaguaDiametro(tbFactibilidad.getIdCoaguaDiametroT());
            to_factibilidad.setIdCodesaDiametro(tbFactibilidad.getIdCodesaDiametroT());
            to_factibilidad.setIdOrigenConexionAgua(tbFactibilidad.getIdOrigenConexionAguaT());
            to_factibilidad.setIdOrigenConexionDesague(tbFactibilidad.getIdOrigenConexionDesaT());
            to_factibilidad.setIdTipoDesague(tbFactibilidad.getIdTipoDesaT());
            to_factibilidad.setIdDiametroRedConagua(tbFactibilidad.getIdDiametroRedConaguaT());
            to_factibilidad.setIdDiametroRedCondesa(tbFactibilidad.getIdDiametroRedCondesaT());

            tO_DatosRegSum.setTipoServicio(tbContratoSuministro.getIdTipoServicioT());
            tO_DatosRegSum.setDescTipoServicio(myServicioDescObjetoTipo.getDescObjeto(NombreTabla.tipo_servicio, tbContratoSuministro.getIdTipoServicioT()));
            tO_DatosRegSum.setTipoSuministro(Integer.parseInt(tipoSuministro));
            tO_DatosRegSum.setDescTipoSuministro(myServicioDescObjetoTipo.getDescObjeto(NombreTabla.tipo_suministro, tipoSuministro));
            tO_DatosRegSum.setTo_factibilidad(to_factibilidad);
            tO_DatosRegSum.setArrayUnidUsoFact(listaUnidUsoFact);
            tO_DatosRegSum.setTo_cliente(to_cliente);
            tO_DatosRegSum.setTo_clienteDireccion(to_clienteDireccion);
            tO_DatosRegSum.setTo_predio(to_predio);
            tO_DatosRegSum.setTo_predioDireccion(to_predioDireccion);
            tO_DatosRegSum.setProvincia(tbPredio.getTbPredioDireccion().getTbVia().getTbDistrito().getTbProvincia().getDescripcionProvincia());
            tO_DatosRegSum.setDistrito(tbPredio.getTbPredioDireccion().getTbVia().getTbDistrito().getDescripcionDistrito());
            tO_DatosRegSum.setIdProvincia(tbSolicitudServicio.getIdProvincia());
            tO_DatosRegSum.setIdDistrito(tbSolicitudServicio.getIdDistrito());
            tO_DatosRegSum.setNumContrato(numContrato);
            tO_DatosRegSum.setExito(true);
        } catch (ExceptionAdministrarSuministro e) {
            verlog.warn(e.toString(), e);
        } catch (Exception e) {
            verlog.warn(e.toString(), e);
            tO_DatosRegSum.setExito(false);
            tO_DatosRegSum.setMensaje(e.getMessage());
            verlog.warn(e.getMessage(), e);
        } finally {
            Sesion.cerrarSession(s);
        }
        return tO_DatosRegSum;
    }

    @Override
    public TO_DatosRegSum buscarDatosSuministroSecundario(Integer numContrato, long numInscripcionPadre, Long numPredio, String tipoSuministro) throws ExceptionAdministrarSuministro, Exception {
        TO_DatosRegSum tO_DatosRegSum = new TO_DatosRegSum();
        Session s = null;
        try {
            s = Sesion.getSesionComercial();
            TbSuministro tbSuministroPadre = administrarSuministroDAOLocal.buscarSuministro_L(s, numInscripcionPadre);// this.buscarSuministro(numInscripcionPadre);
            if (tbSuministroPadre == null) {
                throw new ExceptionAdministrarSuministro("NO EXISTE SUMINISTRO " + numInscripcionPadre);
            }
            TableBeanBinding_BuscarPredioPorNumInscripcion predioPadre = administrarSuministroDAOLocal.buscarPredioPorNumInscripcion(s, numInscripcionPadre);
            long numPredioPadre = predioPadre.getNumPredio();

            TbContratoSuministro tbContratoSuministro = administrarContratoDAOLocal.buscarContrato(s, numContrato);
            if (tbContratoSuministro == null) {
                throw new ExceptionAdministrarSuministro("CONTRATO NO ENCONTRADO");
            }
            Long numSolInicial = administrarSolicitudesDAOLocal.buscarNumSolInicial_Contrato(s, numContrato);
            if (numSolInicial == null) {
                throw new ExceptionAdministrarSuministro("NO EXISTE SOLICITUD DE SERVICIO ASOCIADA AL NUM. DE CONTRATO");
            }
            TbSolicitudServicio tbSolicitudServicio = consultaMACDAOLocal.buscarSolicitud(s, numSolInicial);
            if (tbSolicitudServicio == null) {
                throw new ExceptionAdministrarSuministro("NO EXISTE SOLICITUD DE SERVICIO");
            }
            Long numFactibilidad = this.administrarFactibilidadDAOLocal.buscarNumFactibilidadPorNumSolicitud(s, tbSolicitudServicio.getNumSolicitud());
            if (numFactibilidad == null) {
                throw new ExceptionAdministrarSuministro("NO EXISTE FACTIBILIDAD PARA LA SOLICITUD DEL CONTRATO");
            }
            TbFactibilidad tbFactibilidad = administrarFactibilidadDAOLocal.buscarFactibilidad(s, numFactibilidad);
            TO_Factibilidad to_factibilidad = new TO_Factibilidad();
            to_factibilidad.setCoaguaLongitud(tbFactibilidad.getCoaguaLongitud());
            to_factibilidad.setCodesaLongitud(tbFactibilidad.getCodesaLongitud());
            to_factibilidad.setIdCoaguaDiametro(tbFactibilidad.getIdCoaguaDiametroT());
            to_factibilidad.setIdCodesaDiametro(tbFactibilidad.getIdCodesaDiametroT());
            to_factibilidad.setIdCoaguaEstado(tbFactibilidad.getIdCoaguaEstadoT());
            to_factibilidad.setIdCodesaEstado(tbFactibilidad.getIdCodesaEstadoT());
            to_factibilidad.setIdOrigenConexionAgua(tbFactibilidad.getIdOrigenConexionAguaT());
            to_factibilidad.setIdOrigenConexionDesague(tbFactibilidad.getIdOrigenConexionDesaT());
            to_factibilidad.setIdTipoDesague(tbFactibilidad.getIdTipoDesaT());

            TO_PredioBeanBinding topbbPadre = this.getTO_PredioBeanBinding(s, numPredioPadre);

            if (topbbPadre == null) {
                throw new ExceptionAdministrarSuministro("NO EXISTE UN PREDIO ASIGNADO AL SUMINISTRO MULTIFAMILIAR PRINCIPAL ");
            }
            TO_PredioBeanBinding topbbHijo = (numPredio == null) ? topbbPadre : this.getTO_PredioBeanBinding(s, numPredio);
            if (topbbHijo == null) {
                throw new ExceptionAdministrarSuministro("NO EXISTE UN PREDIO ASIGNADO PARA EL REGISTRO DE SUMINISTRO ");
            }
            TableBeanBinding_SuministroTitular tbbSuministroTitular = this.administrarSuministroDAOLocal.buscarTableBeanBinding_SuministroTitular(s, numInscripcionPadre);
            if (tbbSuministroTitular == null) {
                throw new ExceptionAdministrarSuministro("NO EXISTE TITULAR ASOCIADO DEL SUMINISTRO MULTIFAMILIAR PRINCIPAL ");
            }
            TableBeanBinding_Cliente tbbClientePadre = this.administrarSuministroDAOLocal.buscarTableBeanBinding_Cliente(s, new TbClientePK(tbbSuministroTitular.getIdTipoDocumentoT(), tbbSuministroTitular.getIdCliente()));
            if (tbbClientePadre == null) {
                throw new ExceptionAdministrarSuministro("NO EXISTE CLIENTE ASOCIADO AL SUMINISTRO MULTIFAMILIAR PRINCIPAL ");
            }

            List<TO_FactibilidadUnidUso> listaUnidUsoFact = administrarFactibilidadDAOLocal.buscarTO_FactibilidadUus(s, numFactibilidad);
            if (listaUnidUsoFact == null || listaUnidUsoFact.isEmpty()) {
                throw new ExceptionAdministrarSuministro("NO EXISTEN FACTIBILIDADES DE UNIDADES DE USO ");
            }

            TO_Cliente to_cliente = new TO_Cliente();
            if (numPredio == null) {//Area Comun
                to_cliente.setTbClientePK(new TbClientePK(tbbClientePadre.getIdTipoDocumentoT(), tbbClientePadre.getIdCliente()));
                to_cliente.setNombreCliente(tbbClientePadre.getNombreCliente());
                to_cliente.setApellidoPaterno(tbbClientePadre.getApellidoPaterno());
                to_cliente.setApellidoMaterno(tbbClientePadre.getApellidoMaterno());
            } else {
                //Secundario
                TableBeanBinding_PredioTitular tbbPredioTitular = topbbHijo.getTbbPredioTitular();
                if (tbbPredioTitular == null) {
                    throw new ExceptionAdministrarSuministro("NO EXISTE TITULAR DEL PREDIO HIJO ");
                }
                to_cliente.setTbClientePK(new TbClientePK(tbbPredioTitular.getIdTipoDocumentoT(), tbbPredioTitular.getIdCliente()));
                to_cliente.setNombreCliente(tbbPredioTitular.getNombre());
                to_cliente.setApellidoPaterno(tbbPredioTitular.getApellidoPaterno());
                to_cliente.setApellidoMaterno(tbbPredioTitular.getApellidoMaterno());
            }
            Integer numContratoPadre = this.administrarSuministroDAOLocal.buscarContratoPorSuministro(s, numInscripcionPadre);//this.buscarContratoPorSuministro(numInscripcionPadre);
            if (numContratoPadre == null) {
                throw new ExceptionAdministrarSuministro("NO EXISTE CONTRATO ASOCIADO AL SUMINISTRO MULTIFAMILIAR PRINCIPAL ");
            }
            try {
                TO_Predio to_predio = new TO_Predio();
                TO_Direccion to_predioDireccion = new TO_Direccion();

                to_predio.setIdPredio(topbbHijo.getTbbPredio().getNumPredio());
                to_predio.setIdProvi(topbbHijo.getTbbPredio().getIdProvincia());
                to_predio.setIdDistri(topbbHijo.getTbbPredio().getIdDistrito());
                to_predio.setSectorComercial(topbbHijo.getTbbPredio().getIdSectorComercial());
                to_predio.setIdManzana(topbbHijo.getTbbPredio().getIdManzana());
                to_predio.setIdLote(topbbHijo.getTbbPredio().getLote());
                to_predio.setIdSubLote(topbbHijo.getTbbPredio().getSublote());
                to_predio.setNombreTitular(topbbHijo.getTbbPredioTitular().getNombre());
                to_predio.setApPaternoTitular(topbbHijo.getTbbPredioTitular().getApellidoPaterno());
                to_predio.setApMaternoTitular(topbbHijo.getTbbPredioTitular().getApellidoMaterno());
                to_predio.setIdTipoDocTitular(topbbHijo.getTbbPredioTitular().getIdTipoDocumentoT());
                to_predio.setNombreCompletoTitular(to_predio.getNombreCompletoTitular());
                to_predio.setNumSuministroElectrico(topbbHijo.getTbbPredio().getNumSuministroElectrico());
                to_predioDireccion.setIdProvincia(topbbHijo.getTbbPredioDireccion().getIdProvincia());
                to_predioDireccion.setIdDistrito(topbbHijo.getTbbPredioDireccion().getIdDistrito());
                to_predioDireccion.setNumVia(topbbHijo.getTbbPredioDireccion().getNumVia());
                to_predioDireccion.setNumZona(topbbHijo.getTbbPredioDireccion().getNumZona());
                to_predioDireccion.setLote(topbbHijo.getTbbPredioDireccion().getLote());
                to_predioDireccion.setManzana(topbbHijo.getTbbPredioDireccion().getManzana());
                to_predioDireccion.setNumero(topbbHijo.getTbbPredioDireccion().getNumero());
                to_predioDireccion.setPiso(topbbHijo.getTbbPredioDireccion().getPiso());
                to_predioDireccion.setReferencia(topbbHijo.getTbbPredioDireccion().getReferencia());
                to_predioDireccion.setDescVia(topbbHijo.getTbbPredioDireccion().getDescripcionVia());
                to_predioDireccion.setDescZona(topbbHijo.getTbbPredioDireccion().getDescripcionZona());
                to_predioDireccion.setTipoVia(topbbHijo.getTbbPredioDireccion().getIdTipoViaT());
                to_predioDireccion.setTipoZona(topbbHijo.getTbbPredioDireccion().getIdTipoZonaT());
                to_predioDireccion.setDescDistrito(topbbHijo.getTbbPredioDireccion().getDescripcionDistrito());
                to_predioDireccion.setDescProvincia(topbbHijo.getTbbPredioDireccion().getDescripcionProvincia());
                to_predioDireccion.setDepartamento(topbbHijo.getTbbPredioDireccion().getNumeroDepartamento());
                to_predioDireccion.setDireccionCompleta(topbbHijo.getTbbPredio().getDireccion());

                TO_Direccion to_clienteDireccion = to_predioDireccion;

                TableBeanBinding_ConexionAgua tbConexionAgua = null;
                TableBeanBinding_ConexionDesague tbConexionDesague = null;
                String idTipoServicio = tbSuministroPadre.getIdTipoServicioT().trim();
                if (idTipoServicio.equals(Parametro.IdTipoServicioT_AGUA_Y_DESAGUE.toString()) || idTipoServicio.equals(Parametro.IdTipoServicioT_AGUA.toString())) {
                    tbConexionAgua = this.administrarSuministroDAOLocal.buscarTableBeanBinding_ConexionAgua(s, numInscripcionPadre);
                }
                if (idTipoServicio.equals(Parametro.IdTipoServicioT_AGUA_Y_DESAGUE.toString()) || idTipoServicio.equals(Parametro.IdTipoServicioT_DESAGUE.toString())) {
                    tbConexionDesague = this.administrarSuministroDAOLocal.buscarTableBeanBinding_ConexionDesague(s, numInscripcionPadre);
                }

                tO_DatosRegSum = new TO_DatosRegSum();
                tO_DatosRegSum.setTo_factibilidad(to_factibilidad);
                String nombreCompleto = tbbClientePadre.getNombreCliente() + " " + ((tbbClientePadre.getApellidoPaterno() != null) ? tbbClientePadre.getApellidoPaterno() : "") + " " + ((tbbClientePadre.getApellidoMaterno() != null) ? tbbClientePadre.getApellidoMaterno() : "");
                tO_DatosRegSum.setTipoServicio(idTipoServicio);
                tO_DatosRegSum.setDescTipoServicio(myServicioDescObjetoTipo.getDescObjeto(NombreTabla.tipo_servicio, idTipoServicio));
                tO_DatosRegSum.setTipoSuministro(Integer.parseInt(tipoSuministro));
                tO_DatosRegSum.setDescTipoSuministro(myServicioDescObjetoTipo.getDescObjeto(NombreTabla.tipo_suministro, tipoSuministro));
                tO_DatosRegSum.setNumContrato(numContrato);
                tO_DatosRegSum.setTbConexionAgua(tbConexionAgua);
                tO_DatosRegSum.setTbConexionDesague(tbConexionDesague);
                tO_DatosRegSum.setNombreCompletoTitularPadre(nombreCompleto);
                tO_DatosRegSum.setNumInscripcionPadre(numInscripcionPadre);
                tO_DatosRegSum.setDepartamentoPadre((topbbPadre.getTbbPredioDireccion().getNumeroDepartamento() != null) ? topbbPadre.getTbbPredioDireccion().getNumeroDepartamento() : null);
                tO_DatosRegSum.setPisoPadre((topbbPadre.getTbbPredioDireccion().getPiso() != null) ? topbbPadre.getTbbPredioDireccion().getPiso() : 0);
                tO_DatosRegSum.setSubLotePadre(topbbPadre.getTbbPredio().getSublote());
                tO_DatosRegSum.setNumPredioPadre(numPredioPadre);
                tO_DatosRegSum.setDireccionPadre(topbbPadre.getTbbPredio().getDireccion());
                tO_DatosRegSum.setTo_cliente(to_cliente);
                tO_DatosRegSum.setTo_predio(to_predio);
                tO_DatosRegSum.setArrayUnidUsoFact(listaUnidUsoFact);
                tO_DatosRegSum.setTo_predioDireccion(to_predioDireccion);
                tO_DatosRegSum.setTo_clienteDireccion(to_clienteDireccion);
                tO_DatosRegSum.setOrigenConexionPadre(tbSuministroPadre.getIdOrigenT());
                tO_DatosRegSum.setProvincia(topbbPadre.getTbbPredioDireccion().getDescripcionProvincia());
                tO_DatosRegSum.setDistrito(topbbPadre.getTbbPredioDireccion().getDescripcionDistrito());
                tO_DatosRegSum.setExito(true);
            } catch (Exception ex) {
                tO_DatosRegSum.setExito(false);
                tO_DatosRegSum.setMensaje(ex.getMessage());
            }
        } catch (ExceptionAdministrarSuministro ea) {
            throw ea;
        } catch (Exception e) {
            throw e;
        } finally {
            Sesion.cerrarSession(s);
        }
        return tO_DatosRegSum;
    }

    @Override
    public TO_DatosRegSum buscarDatosSuministroHijo(long numInscripcionPadre, Long numPredio, String tipoSuministro) throws ExceptionAdministrarSuministro, Exception {
        TO_DatosRegSum tO_DatosRegSum = new TO_DatosRegSum();
        Session s = null;
        try {
            s = Sesion.getSesionComercial();
            TbSuministro tbSuministroPadre = administrarSuministroDAOLocal.buscarSuministro_L(s, numInscripcionPadre);// this.buscarSuministro(numInscripcionPadre);
            if (tbSuministroPadre == null) {
                throw new ExceptionAdministrarSuministro("NO EXISTE SUMINISTRO " + numInscripcionPadre);
            }
            TableBeanBinding_BuscarPredioPorNumInscripcion predioPadre = administrarSuministroDAOLocal.buscarPredioPorNumInscripcion(s, numInscripcionPadre);
            long numPredioPadre = predioPadre.getNumPredio();

            TO_PredioBeanBinding topbbPadre = this.getTO_PredioBeanBinding(s, numPredioPadre);

            if (topbbPadre == null) {
                throw new ExceptionAdministrarSuministro("NO EXISTE UN PREDIO ASIGNADO AL SUMINISTRO MULTIFAMILIAR PRINCIPAL ");
            }
            TO_PredioBeanBinding topbbHijo = (numPredio == null) ? topbbPadre : this.getTO_PredioBeanBinding(s, numPredio);
            if (topbbHijo == null) {
                throw new ExceptionAdministrarSuministro("NO EXISTE UN PREDIO ASIGNADO PARA EL REGISTRO DE SUMINISTRO ");
            }
            TableBeanBinding_SuministroTitular tbbSuministroTitular = this.administrarSuministroDAOLocal.buscarTableBeanBinding_SuministroTitular(s, numInscripcionPadre);
            if (tbbSuministroTitular == null) {
                throw new ExceptionAdministrarSuministro("NO EXISTE TITULAR ASOCIADO DEL SUMINISTRO MULTIFAMILIAR PRINCIPAL ");
            }
            TableBeanBinding_Cliente tbbClientePadre = this.administrarSuministroDAOLocal.buscarTableBeanBinding_Cliente(s, new TbClientePK(tbbSuministroTitular.getIdTipoDocumentoT(), tbbSuministroTitular.getIdCliente()));
            if (tbbClientePadre == null) {
                throw new ExceptionAdministrarSuministro("NO EXISTE CLIENTE ASOCIADO AL SUMINISTRO MULTIFAMILIAR PRINCIPAL ");
            }

            TO_Cliente to_cliente = new TO_Cliente();
            if (numPredio == null) {//Area Comun
                to_cliente.setTbClientePK(new TbClientePK(tbbClientePadre.getIdTipoDocumentoT(), tbbClientePadre.getIdCliente()));
                to_cliente.setNombreCliente(tbbClientePadre.getNombreCliente());
                to_cliente.setApellidoPaterno(tbbClientePadre.getApellidoPaterno());
                to_cliente.setApellidoMaterno(tbbClientePadre.getApellidoMaterno());
            } else {
                //Secundario
                TableBeanBinding_PredioTitular tbbPredioTitular = topbbHijo.getTbbPredioTitular();
                if (tbbPredioTitular == null) {
                    throw new ExceptionAdministrarSuministro("NO EXISTE TITULAR DEL PREDIO HIJO ");
                }
                to_cliente.setTbClientePK(new TbClientePK(tbbPredioTitular.getIdTipoDocumentoT(), tbbPredioTitular.getIdCliente()));
                to_cliente.setNombreCliente(tbbPredioTitular.getNombre());
                to_cliente.setApellidoPaterno(tbbPredioTitular.getApellidoPaterno());
                to_cliente.setApellidoMaterno(tbbPredioTitular.getApellidoMaterno());
            }
            Integer numContrato = this.administrarSuministroDAOLocal.buscarContratoPorSuministro(s, numInscripcionPadre);//this.buscarContratoPorSuministro(numInscripcionPadre);
            if (numContrato == null) {
                throw new ExceptionAdministrarSuministro("NO EXISTE CONTRATO ASOCIADO AL SUMINISTRO MULTIFAMILIAR PRINCIPAL ");
            }
            try {
                TO_Predio to_predio = new TO_Predio();
                TO_Direccion to_predioDireccion = new TO_Direccion();

                to_predio.setIdPredio(topbbHijo.getTbbPredio().getNumPredio());
                to_predio.setIdProvi(topbbHijo.getTbbPredio().getIdProvincia());
                to_predio.setIdDistri(topbbHijo.getTbbPredio().getIdDistrito());
                to_predio.setSectorComercial(topbbHijo.getTbbPredio().getIdSectorComercial());
                to_predio.setIdManzana(topbbHijo.getTbbPredio().getIdManzana());
                to_predio.setIdLote(topbbHijo.getTbbPredio().getLote());
                to_predio.setIdSubLote(topbbHijo.getTbbPredio().getSublote());
                to_predio.setNombreTitular(topbbHijo.getTbbPredioTitular().getNombre());
                to_predio.setApPaternoTitular(topbbHijo.getTbbPredioTitular().getApellidoPaterno());
                to_predio.setApMaternoTitular(topbbHijo.getTbbPredioTitular().getApellidoMaterno());
                to_predio.setIdTipoDocTitular(topbbHijo.getTbbPredioTitular().getIdTipoDocumentoT());
                to_predio.setNombreCompletoTitular(to_predio.getNombreCompletoTitular());
                to_predio.setNumSuministroElectrico(topbbHijo.getTbbPredio().getNumSuministroElectrico());
                to_predioDireccion.setIdProvincia(topbbHijo.getTbbPredioDireccion().getIdProvincia());
                to_predioDireccion.setIdDistrito(topbbHijo.getTbbPredioDireccion().getIdDistrito());
                to_predioDireccion.setNumVia(topbbHijo.getTbbPredioDireccion().getNumVia());
                to_predioDireccion.setNumZona(topbbHijo.getTbbPredioDireccion().getNumZona());
                to_predioDireccion.setLote(topbbHijo.getTbbPredioDireccion().getLote());
                to_predioDireccion.setManzana(topbbHijo.getTbbPredioDireccion().getManzana());
                to_predioDireccion.setNumero(topbbHijo.getTbbPredioDireccion().getNumero());
                to_predioDireccion.setPiso(topbbHijo.getTbbPredioDireccion().getPiso());
                to_predioDireccion.setReferencia(topbbHijo.getTbbPredioDireccion().getReferencia());
                to_predioDireccion.setDescVia(topbbHijo.getTbbPredioDireccion().getDescripcionVia());
                to_predioDireccion.setDescZona(topbbHijo.getTbbPredioDireccion().getDescripcionZona());
                to_predioDireccion.setTipoVia(topbbHijo.getTbbPredioDireccion().getIdTipoViaT());
                to_predioDireccion.setTipoZona(topbbHijo.getTbbPredioDireccion().getIdTipoZonaT());
                to_predioDireccion.setDescDistrito(topbbHijo.getTbbPredioDireccion().getDescripcionDistrito());
                to_predioDireccion.setDescProvincia(topbbHijo.getTbbPredioDireccion().getDescripcionProvincia());
                to_predioDireccion.setDepartamento(topbbHijo.getTbbPredioDireccion().getNumeroDepartamento());
                to_predioDireccion.setDireccionCompleta(topbbHijo.getTbbPredio().getDireccion());

                TO_Direccion to_clienteDireccion = to_predioDireccion;

                TableBeanBinding_ConexionAgua tbConexionAgua = null;
                TableBeanBinding_ConexionDesague tbConexionDesague = null;
                String idTipoServicio = tbSuministroPadre.getIdTipoServicioT().trim();
                if (idTipoServicio.equals(Parametro.IdTipoServicioT_AGUA_Y_DESAGUE.toString()) || idTipoServicio.equals(Parametro.IdTipoServicioT_AGUA.toString())) {
                    tbConexionAgua = this.administrarSuministroDAOLocal.buscarTableBeanBinding_ConexionAgua(s, numInscripcionPadre);
                }
                if (idTipoServicio.equals(Parametro.IdTipoServicioT_AGUA_Y_DESAGUE.toString()) || idTipoServicio.equals(Parametro.IdTipoServicioT_DESAGUE.toString())) {
                    tbConexionDesague = this.administrarSuministroDAOLocal.buscarTableBeanBinding_ConexionDesague(s, numInscripcionPadre);
                }

                tO_DatosRegSum = new TO_DatosRegSum();
                String nombreCompleto = tbbClientePadre.getNombreCliente() + " " + ((tbbClientePadre.getApellidoPaterno() != null) ? tbbClientePadre.getApellidoPaterno() : "") + " " + ((tbbClientePadre.getApellidoMaterno() != null) ? tbbClientePadre.getApellidoMaterno() : "");
                tO_DatosRegSum.setTipoServicio(idTipoServicio);
                tO_DatosRegSum.setDescTipoServicio(myServicioDescObjetoTipo.getDescObjeto(NombreTabla.tipo_servicio, idTipoServicio));
                tO_DatosRegSum.setTipoSuministro(Integer.parseInt(tipoSuministro));
                tO_DatosRegSum.setDescTipoSuministro(myServicioDescObjetoTipo.getDescObjeto(NombreTabla.tipo_suministro, tipoSuministro));
                tO_DatosRegSum.setNumContrato(numContrato);
                tO_DatosRegSum.setTbConexionAgua(tbConexionAgua);
                tO_DatosRegSum.setTbConexionDesague(tbConexionDesague);
                tO_DatosRegSum.setNombreCompletoTitularPadre(nombreCompleto);
                tO_DatosRegSum.setNumInscripcionPadre(numInscripcionPadre);
                tO_DatosRegSum.setDepartamentoPadre((topbbPadre.getTbbPredioDireccion().getNumeroDepartamento() != null) ? topbbPadre.getTbbPredioDireccion().getNumeroDepartamento() : null);
                tO_DatosRegSum.setPisoPadre((topbbPadre.getTbbPredioDireccion().getPiso() != null) ? topbbPadre.getTbbPredioDireccion().getPiso() : 0);
                tO_DatosRegSum.setSubLotePadre(topbbPadre.getTbbPredio().getSublote());
                tO_DatosRegSum.setNumPredioPadre(numPredioPadre);
                tO_DatosRegSum.setDireccionPadre(topbbPadre.getTbbPredio().getDireccion());
                tO_DatosRegSum.setTo_cliente(to_cliente);
                tO_DatosRegSum.setTo_predio(to_predio);
                tO_DatosRegSum.setTo_predioDireccion(to_predioDireccion);
                tO_DatosRegSum.setTo_clienteDireccion(to_clienteDireccion);
                tO_DatosRegSum.setOrigenConexionPadre(tbSuministroPadre.getIdOrigenT());
                tO_DatosRegSum.setProvincia(topbbPadre.getTbbPredioDireccion().getDescripcionProvincia());
                tO_DatosRegSum.setDistrito(topbbPadre.getTbbPredioDireccion().getDescripcionDistrito());
                tO_DatosRegSum.setExito(true);
            } catch (Exception ex) {
                tO_DatosRegSum.setExito(false);
                tO_DatosRegSum.setMensaje(ex.getMessage());
            }
        } catch (ExceptionAdministrarSuministro ea) {
            throw ea;
        } catch (Exception e) {
            throw e;
        } finally {
            Sesion.cerrarSession(s);
        }
        return tO_DatosRegSum;
    }

    public TO_PredioBeanBinding getTO_PredioBeanBinding(Session s, Long numPredio) throws Exception {
        TableBeanBinding_PredioDireccion tableBeanBinding_PredioDireccion = administrarPredioDAOLocal.getTableBeanBinding_PredioDireccion(s, numPredio);
        TableBeanBinding_PredioComplementario tableBeanBinding_PredioComplementario = administrarPredioDAOLocal.getTableBeanBinding_PredioComplementario(s, numPredio);
        TableBeanBinding_Predio tableBeanBinding_Predio = administrarPredioDAOLocal.getTableBeanBinding_Predio(s, numPredio);
        TableBeanBinding_PredioTitular tableBeanBinding_PredioTitular = administrarPredioDAOLocal.getTableBeanBinding_PredioTitular(s, numPredio);
        TO_PredioBeanBinding to_predioBeanBinding = new TO_PredioBeanBinding(tableBeanBinding_Predio, tableBeanBinding_PredioComplementario, tableBeanBinding_PredioDireccion, tableBeanBinding_PredioTitular);
        return to_predioBeanBinding;
    }

    @Override
    public Long registrarPredioDesdeSuministroPadre(ObjetoRegistrarPredio orp, Long numInscripcionPadre) throws ExceptionAdministrarSuministro, Exception {
        Session s = null;
        Long numPredio = null;
        try {
            s = Sesion.getSesionComercial();
            TableBeanBinding_BuscarPredioPorNumInscripcion tbbbppni = administrarSuministroDAOLocal.buscarPredioPorNumInscripcion(s, numInscripcionPadre);//this.buscarPredioPorNumInscripcion(numInscripcionPadre);
            if (tbbbppni == null) {
                throw new ExceptionAdministrarSuministro("EL PREDIO ASIGNADO AL SUMINISTRO PADRE NO SE ENCUENTRA");
            }
            TbPredio tbPredio = orp.getTbPredio();
            TbManzanaPK tbManzanaPK = new TbManzanaPK(tbbbppni.getIdManzana(), tbbbppni.getIdSectorComercial(), tbbbppni.getIdProvincia(), tbbbppni.getIdDistrito());
            TbManzana tbManzana = new TbManzana(tbManzanaPK);
            tbPredio.setTbManzana(tbManzana);
            tbPredio.setLote(tbbbppni.getLote());
            tbPredio.setFechaRegistro(Calendar.getInstance().getTime());
            //tbPredio.setTbFactibilidad(new TbFactibilidad(tbbbppni.getNumFactibilidad()));
            tbPredio.setTbFactibilidad(null);
            TbPredioDireccion tbPredioDireccion = orp.getTbPredioDireccion();
            tbPredioDireccion.setIdDistrito(tbbbppni.getIdDistrito());
            tbPredioDireccion.setIdProvincia(tbbbppni.getIdProvincia());
            tbPredioDireccion.setIdVia(tbbbppni.getIdVia());
            tbPredioDireccion.setIdZona(tbbbppni.getIdZona());
            tbPredioDireccion.setLote(tbbbppni.getLoteD());
            tbPredioDireccion.setManzana(tbbbppni.getManzana());
            tbPredioDireccion.setNumero(tbbbppni.getNumeroMunicipal());
            TbVia tbVia = new TbVia(tbbbppni.getNumVia(), tbbbppni.getIdTipoViaT(), tbbbppni.getDescripcionVia(), tbbbppni.getIdVia());
            TbZona tbZona = new TbZona(tbbbppni.getNumZona(), tbbbppni.getIdZona(), tbbbppni.getIdTipoZonaT(), tbbbppni.getDescripcionZona());
            tbPredioDireccion.setTbVia(tbVia);
            tbPredioDireccion.setTbZona(tbZona);

            TbPredioTitular tbPredioTitular = orp.getTbPredioTitular();
            tbPredioTitular.setIdDistrito(tbbbppni.getIdDistrito());
            tbPredioTitular.setIdProvincia(tbbbppni.getIdProvincia());
            tbPredioTitular.setIdProvincia(tbbbppni.getIdProvincia());
            tbPredioTitular.setFechaAlta(Calendar.getInstance().getTime());
            tbPredioTitular.setHabilitado(true);
            numPredio = this.registrarPredioSinComplementario(s, orp);
        } catch (ExceptionAdministrarSuministro ea) {
            throw ea;
        } catch (Exception e) {
            throw e;
        } finally {
            Sesion.cerrarSession(s);
        }
        return numPredio;
    }

    public Long registrarPredioSinComplementario(Session s, ObjetoRegistrarPredio objetoRegistrarPredio) throws ExceptionAdministrarPredio, Exception {
        Long numPredio = null;
        TbPredio tbPredio = objetoRegistrarPredio.getTbPredio();
        TbManzanaPK tbManzanaPK = tbPredio.getTbManzana().getTbManzanaPK();
        TbVia tbVia = objetoRegistrarPredio.getTbPredioDireccion().getTbVia();
        TbZona tbZona = objetoRegistrarPredio.getTbPredioDireccion().getTbZona();
        boolean existeVia = administrarPredioDAOLocal.existeVia(s, tbVia.getNumVia());
        boolean existeZona = administrarPredioDAOLocal.existeZona(s, tbZona.getNumZona());
        if (!existeVia) {
            throw new ExceptionAdministrarPredio("LA V&Iacute;A INDICADA NO EXISTE");
        }
        if (!existeZona) {
            throw new ExceptionAdministrarPredio("LA ZONA INDICADA NO EXISTE");
        }
        boolean verificarPredio_Disponible = administrarPredioDAOLocal.verificarPredio_Disponible(s, tbManzanaPK.getIdProvincia(), tbManzanaPK.getIdDistrito(), tbManzanaPK.getIdSectorComercial(), tbManzanaPK.getIdManzana(), tbPredio.getLote(), tbPredio.getSublote());
        if (verificarPredio_Disponible) {

            numPredio = administrarPredioDAOLocal.registrarPredioSinComplementario(s, objetoRegistrarPredio.getTbPredio(), objetoRegistrarPredio.getTbPredioDireccion(), objetoRegistrarPredio.getTbPredioTitular());

        } else {
            throw new ExceptionAdministrarPredio("PREDIO NO SE GUARD&Oacute; POR QUE EL C&Oacute;DIGO CATASTRAL ELEGIDO YA EXISTE");
        }
        return numPredio;
    }

    @Override
    public Long actualizarPredioSinComplementario(TbPredio tbPredio, TbPredioDireccion tbPredioDireccion, TbPredioTitular tbPredioTitular) throws Exception {
        Long numInscri = null;
        Session s = null;
        try {
            s = Sesion.getSesionComercial();
            numInscri = this.administrarPredioDAOLocal.actualizarPredioSinComplementario(s, tbPredio, tbPredioDireccion, tbPredioTitular);
        } catch (Exception e) {
            throw e;
        } finally {
            Sesion.cerrarSession(s);
        }
        return numInscri;
    }

    @Override
    public boolean actualizarContrato(TbContratoSuministro tbContratoSuministro) throws Exception {
        Session s = null;
        boolean exito = true;
        try {
            s = Sesion.getSesionComercial();
            exito = this.administrarContratoDAOLocal.actualizarContrato(s, tbContratoSuministro);
        } catch (Exception e) {
            throw e;
        } finally {
            Sesion.cerrarSession(s);
        }
        return exito;
    }

    @Override
    public Long buscarSuministroACPorNumInscripcionPadre(Long numInscripcion) throws Exception {
        Long numInscri = null;
        Session s = null;
        try {
            s = Sesion.getSesionComercial();
            numInscri = this.administrarSuministroDAOLocal.buscarSuministroACPorNumInscripcionPadre(s, numInscripcion);
        } catch (Exception e) {
            throw e;
        } finally {
            Sesion.cerrarSession(s);
        }
        return numInscri;
    }

    @Override
    public SuministroUnidadesUso buscarSuministroUnidadesUso(Long numInscripcion) throws ExceptionUsuario, ExceptionAdministrarSuministro, Exception {
        SuministroUnidadesUso suministroUnidadesUso = new SuministroUnidadesUso();
        List<ca_TableBeanBinding_UnidadUso_Suministro> lista = null;
        Session s = null;
        try {
            s = Sesion.getSesionComercial();
            TbSuministro tbSuministro = this.administrarSuministroDAOLocal.buscarSuministroL(s, numInscripcion);
            verificarSuministro(tbSuministro);
            servicioUsuario.verificarUsuarioProvDist(tbSuministro.getIdProvincia(), tbSuministro.getIdDistrito());
            if (tbSuministro.getIdTipoSuministroT().trim().equals(Parametro.IdTipoSuministroT_UNIFAMILIAR.toString()) || tbSuministro.getIdTipoSuministroT().trim().equals(Parametro.IdTipoSuministroT_MULTIFAMILIAR_SECUNDARIA.toString())) {
                lista = administrarSuministroDAOLocal.obtenerUnidadUso_Suministro(s, numInscripcion);//buscarUnidadUso_Suministro(numInscripcion);
            } else {
                throw new ExceptionAdministrarSuministro("NO SE PUEDEN ASIGNAR UNIDADES DE USO AL SUMINISTRO PRINCIPAL O AREA COMUN");
            }
            suministroUnidadesUso.setListaUnidadesUso(lista);
            suministroUnidadesUso.setTbSuministro(tbSuministro);
        } catch (ExceptionAdministrarSuministro ea) {
            throw ea;
        } catch (Exception e) {
            throw e;
        } finally {
            Sesion.cerrarSession(s);
        }

        return suministroUnidadesUso;
    }

    @Override
    public List<ca_TableBeanBinding_UnidadUso_Suministro> buscarUnidadUso_Suministro(Long num_inscripcion) throws Exception {
        List<ca_TableBeanBinding_UnidadUso_Suministro> lista = null;
        Session s = null;
        try {
            s = Sesion.getSesionComercial();
            lista = administrarSuministroDAOLocal.obtenerUnidadUso_Suministro(s, num_inscripcion);
        } catch (Exception e) {
            throw e;
        } finally {
            Sesion.cerrarSession(s);
        }
        return lista;
    }

    @Override
    public TbCliente buscarCliente_UnidadUso(Long numUnidad) throws Exception {
        TbCliente tbCliente = null;
        Session s = null;
        try {
            s = Sesion.getSesionComercial();
            tbCliente = administrarSuministroDAOLocal.buscarCliente_UnidadUso(s, numUnidad);
        } catch (Exception e) {
            throw e;
        } finally {
            Sesion.cerrarSession(s);
        }
        return tbCliente;
    }

    @Override
    public List<TbSuministroTitular> buscarSumiTitularByNumInscripcionByNativeSQL(Long numInscripcion) throws Exception {
        Session s = null;
        List<TbSuministroTitular> lista = null;
        try {
            s = Sesion.getSesionComercial();
            lista = administrarSuministroDAOLocal.findSumiTitularByNumInscripcionByNativeSQL(s, numInscripcion);
        } catch (Exception e) {
            throw e;
        } finally {
            Sesion.cerrarSession(s);
        }
        return lista;
    }

    @Override
    public List<TO_TableBeanBinding_SumiUsuario> buscarSumiTitularByNumInscripcionByQuerySQL(Long numInscripcion) throws Exception {
        Session s = null;
        List<TO_TableBeanBinding_SumiUsuario> lista = null;
        try {
            s = Sesion.getSesionComercial();
            lista = administrarSuministroDAOLocal.findSumiTitularByNumInscripcionByQuerySQL(s, numInscripcion);
        } catch (Exception e) {
            throw e;
        } finally {
            Sesion.cerrarSession(s);
        }
        return lista;
    }

    @Override
    public TableBeanBinding_BuscarPredioPorNumInscripcion buscarPredioPorNumInscripcion(Long numInscripcion) throws ExceptionAdministrarSuministro, Exception {
        Session s = null;
        TableBeanBinding_BuscarPredioPorNumInscripcion tabla = null;
        try {
            s = Sesion.getSesionComercial();
            tabla = administrarSuministroDAOLocal.buscarPredioPorNumInscripcion(s, numInscripcion);
        } catch (Exception e) {
            throw e;
        } finally {
            Sesion.cerrarSession(s);
        }
        return tabla;
    }

    @Override
    public void actualizarUnidadUso(TbUnidadUso tbUnidadUso) throws Exception {
        Session s = null;
        try {
            s = Sesion.getSesionComercial();
            this.administrarSuministroDAOLocal.actualizarUnidadUso(s, tbUnidadUso);
            TbComportamientoComercial comportamientoComercial = new TbComportamientoComercial();
            comportamientoComercial.setDescripcion("ACTUALIZACIÓN DE LA UNIDAD DE USO POR USUARIO " + servicioUsuario.getDniUsuario() + " - " + servicioUsuario.getUsuarioLogueado());
            comportamientoComercial.setFechaProceso(Calendar.getInstance().getTime());
            comportamientoComercial.setIdTipoAnexo("304");
            comportamientoComercial.setNumAnexo("" + tbUnidadUso.getNumUnidadUso());
            comportamientoComercial.setTbSuministro(tbUnidadUso.getTbSuministro());
            s.save(comportamientoComercial);
            s.flush();

        } catch (Exception e) {
            throw e;
        } finally {
            Sesion.cerrarSession(s);
        }
    }

    @Override
    public void eliminarUnidadUso(TbUnidadUso tbUnidadUso) throws Exception {
        Session s = null;
        try {
            s = Sesion.getSesionComercial();
            this.administrarSuministroDAOLocal.eliminarUnidadUso(s, tbUnidadUso);
        } catch (Exception e) {
            throw e;
        } finally {
            Sesion.cerrarSession(s);
        }
    }

    @Override
    public void registrarUnidadUso(TbUnidadUso tbUnidadUso) throws Exception {
        Session s = null;
        try {
            s = Sesion.getSesionComercial();
            this.administrarSuministroDAOLocal.registrarUnidadUso(s, tbUnidadUso);
            TbComportamientoComercial comportamientoComercial = new TbComportamientoComercial();
            comportamientoComercial.setDescripcion("REGISTRO UNIDAD DE USO POR USUARIO " + servicioUsuario.getDniUsuario() + " - " + servicioUsuario.getUsuarioLogueado());
            comportamientoComercial.setFechaProceso(Calendar.getInstance().getTime());
            comportamientoComercial.setIdTipoAnexo("305");
            comportamientoComercial.setNumAnexo("" + tbUnidadUso.getNumUnidadUso());
            comportamientoComercial.setTbSuministro(tbUnidadUso.getTbSuministro());
            s.save(comportamientoComercial);
            s.flush();

        } catch (Exception e) {
            throw e;
        } finally {
            Sesion.cerrarSession(s);
        }
    }

    @Override
    public boolean isAsignadoCliente_UnidadUso(Long numUnidad) throws Exception {
        Session s = null;
        boolean flag = false;
        try {
            s = Sesion.getSesionComercial();
            flag = administrarSuministroDAOLocal.isAsignadoCliente_UnidadUso(s, numUnidad);
        } catch (Exception e) {
            throw e;
        } finally {
            Sesion.cerrarSession(s);
        }
        return flag;
    }

    @Override
    public boolean existeSuministro(Long numInscripcion) throws Exception {
        Session s = null;
        boolean flag = false;
        try {
            s = Sesion.getSesionComercial();
            flag = administrarSuministroDAOLocal.existeSuministro(s, numInscripcion);
        } catch (Exception e) {
            throw e;
        } finally {
            Sesion.cerrarSession(s);
        }
        return flag;
    }

    @Override
    public TbUnidadUso registrarUnidadUso(TbUnidadUso tbUnidadUso, Long numInscripcion, TbClientePK cliente, List<TbUnidadUso> listaUnidProrr, TbUnidadUsoNombreComercial tbUnidadUsoNombreComercial) throws RuntimeException {
        Session s = null;
        Transaction tx = null;
        try {
            s = Sesion.getSesionComercial();
            tx = s.beginTransaction();
            tx.begin();
            TbSuministro tbSuministro = this.administrarSuministroDAOLocal.buscarSuministroL(s, numInscripcion);
            TbCategoria nuevaCategoria = tbUnidadUso.getTbCategoria();
            tbUnidadUso.setTbSuministro(tbSuministro);
            tbUnidadUso.setIdProvincia(tbSuministro.getIdProvincia());
            tbUnidadUso.setIdDistrito(tbSuministro.getIdDistrito());
            tbUnidadUso.setTbAmbitoTarifarioCategoriaVolumenesAsignados(administrarSuministroDAOLocal.getVoumenAsignadoSuministroPorCategoria(s, tbSuministro, nuevaCategoria));
            listaUnidProrr.add(tbUnidadUso);
            verificarDatosRegistrarUnidadUso(tbUnidadUso, listaUnidProrr);
            //desde aqui empece
            String unidadesCadenaAnterior = obtenerUnidadesdeUsoParaComportamientoComercial(s, numInscripcion);//antes de nueva unidad de uso
            tbUnidadUso = administrarSuministroDAOLocal.registrarUnidadUso(s, tbUnidadUso, cliente, listaUnidProrr, tbUnidadUsoNombreComercial);
            administrarSuministroDAOLocal.actualizarIdCorrCategoriaSuministro(s, tbSuministro.getNumInscripcion());
            String unidadesCadenaNueva = obtenerUnidadesdeUsoParaComportamientoComercial(s, numInscripcion);//despues de nueva unidad de uso
            String idUsuario = servicioUsuario.getDniUsuario();
            String descMovimiento = "SE REGISTRÓ UNIDAD DE USO NUM " + tbUnidadUso.getNumUnidadUso() + " - CATEGORIA: " + Parametro.getCategoria(nuevaCategoria.getIdCorrCategoria().toString()).getDescripcion() + ", POR USUARIO "
                    + idUsuario + " - " + servicioUsuario.getUsuarioLogueado();
            guardarTbUnidadUsoHistorico(s, numInscripcion);
            registrarComportamientoComercialMvtoUnidadUso(s, tbSuministro, Parametro.IdAnexo_NUEVA_UNIDAD_USO.getVal(), descMovimiento, tbUnidadUso.getNumUnidadUso().toString(), idUsuario, unidadesCadenaAnterior, unidadesCadenaNueva);
            tx.commit();
        } catch (RuntimeException e) {
            if (tx != null) {
                tx.rollback();
            }
            throw e;
        } finally {
            Sesion.cerrarSession(s);
        }
        return tbUnidadUso;
    }

    @Override
    public TbUnidadUso actualizarUnidadUso(TbUnidadUso tbUnidadUso, TbClientePK cliente, List<TbUnidadUso> listaUnidProrr, TbUnidadUsoNombreComercial tbUnidadUsoNombreComercial) throws RuntimeException {
        Session s = null;
        Transaction tx = null;
        TbSuministro tbSuministro;
        TbCategoria categoriaAnt, categoriaAct;
        try {
            s = Sesion.getSesionComercial();
            tx = s.beginTransaction();
            tx.begin();   
            TbUnidadUso tbUnidadUso1 = administrarSuministroDAOLocal.buscarUnidadUso(s, tbUnidadUso.getNumUnidadUso());
            tbSuministro = tbUnidadUso1.getTbSuministro();
            String unidadesCadenaAnterior = obtenerUnidadesdeUsoParaComportamientoComercial(s, tbSuministro.getNumInscripcion());//antes de actualizar unidad de uso
            
            categoriaAnt = tbUnidadUso1.getTbCategoria();
            categoriaAct = tbUnidadUso.getTbCategoria();
            tbUnidadUso1.setNumHabitantes(tbUnidadUso.getNumHabitantes());
            tbUnidadUso1.setIdCiiuT(tbUnidadUso.getIdCiiuT());
            tbUnidadUso1.setIdTipoConsumoT(tbUnidadUso.getIdTipoConsumoT());
            tbUnidadUso1.setProrrateo(tbUnidadUso.getProrrateo());
            tbUnidadUso1.setVigente(tbUnidadUso.getVigente());
            tbUnidadUso1.setTbCategoria(categoriaAct);
            tbUnidadUso1.setFlagTemporal(tbUnidadUso.getFlagTemporal());
            tbUnidadUso1.setDuracion(tbUnidadUso.getDuracion());
            tbUnidadUso1.setTbAmbitoTarifarioCategoriaVolumenesAsignados(administrarSuministroDAOLocal.getVoumenAsignadoSuministroPorCategoria(s, tbSuministro, categoriaAct));

            verificarDatosRegistrarUnidadUso(tbUnidadUso1, listaUnidProrr);
            tbUnidadUso = administrarSuministroDAOLocal.actualizarUnidadUso(s, tbUnidadUso1, cliente, listaUnidProrr, tbUnidadUsoNombreComercial);
            administrarSuministroDAOLocal.actualizarIdCorrCategoriaSuministro(s, tbSuministro.getNumInscripcion());
            String unidadesCadenaNueva = obtenerUnidadesdeUsoParaComportamientoComercial(s, tbSuministro.getNumInscripcion());//despues de actualizar unidad de uso
            String idUsuario = servicioUsuario.getDniUsuario();
            String descMovimiento = "SE ACTUALIZÓ UNIDAD DE USO NUM " + tbUnidadUso.getNumUnidadUso() + ", SE CAMBIÓ CATEGORÍA DE "
                    + categoriaAnt.getDescripcionCategoria() + " A " + Parametro.getCategoria(categoriaAct.getIdCorrCategoria().toString()).getDescripcion() + ", POR USUARIO "
                    + idUsuario + " - " + servicioUsuario.getUsuarioLogueado();
            if (!categoriaAnt.equals(categoriaAct)) {
                guardarTbUnidadUsoHistorico(s, tbSuministro.getNumInscripcion());
                registrarComportamientoComercialMvtoUnidadUso(s, tbSuministro, Parametro.IdAnexo_ACTUALIZACION_UNIDAD_USO.getVal(), descMovimiento, tbUnidadUso.getNumUnidadUso().toString(), idUsuario, unidadesCadenaAnterior, unidadesCadenaNueva);
            }

            tx.commit();
        } catch (RuntimeException e) {
            if (tx != null) {
                tx.rollback();
            }
            throw e;
        } finally {
            Sesion.cerrarSession(s);
        }
        return tbUnidadUso;
    }

    @Override
    public void darBajaUnidadUso(Long numUnidadUso, List<TbUnidadUso> tbUnidadUsos) throws RuntimeException {
        Session s = null;
        Transaction tx = null;
        TbSuministro tbSuministro;
        TbCategoria categoriaBaja;
        try {
            s = Sesion.getSesionComercial();
            tx = s.beginTransaction();
            tx.begin();
            TbUnidadUso tbUnidadUso = administrarSuministroDAOLocal.buscarUnidadUso(s, numUnidadUso);
            categoriaBaja = tbUnidadUso.getTbCategoria();
            tbSuministro = tbUnidadUso.getTbSuministro();
            String unidadesCadenaAnterior = obtenerUnidadesdeUsoParaComportamientoComercial(s, tbSuministro.getNumInscripcion());//antes de dar de baja unidad de uso
            tbUnidadUso.setVigente(false);
            verificarDatosRegistrarUnidadUso(tbUnidadUso, tbUnidadUsos);
            administrarSuministroDAOLocal.darBajaUnidadUso(s, tbUnidadUso, tbUnidadUsos);
            administrarSuministroDAOLocal.actualizarIdCorrCategoriaSuministro(s, tbSuministro.getNumInscripcion());
            String unidadesCadenaNueva = obtenerUnidadesdeUsoParaComportamientoComercial(s, tbSuministro.getNumInscripcion());//despues de dar de baja unidad de uso
            String idUsuario = servicioUsuario.getDniUsuario();
            String descMovimiento = "SE PROCEDIÓ A DAR DE BAJA UNIDAD DE USO NUM " + tbUnidadUso.getNumUnidadUso() + " - CATEGORÍA "
                    + categoriaBaja.getDescripcionCategoria() + ", POR USUARIO " + idUsuario + " - " + servicioUsuario.getUsuarioLogueado();
            guardarTbUnidadUsoHistorico(s, tbSuministro.getNumInscripcion());
            registrarComportamientoComercialMvtoUnidadUso(s, tbSuministro, Parametro.IdAnexo_DAR_BAJA_UNIDAD_USO.getVal(), descMovimiento, tbUnidadUso.getNumUnidadUso().toString(), idUsuario, unidadesCadenaAnterior, unidadesCadenaNueva);//categoriaBaja.getIdCorrCategoria().toString()
            tx.commit();
        } catch (RuntimeException e) {
            if (tx != null) {
                tx.rollback();
            }
            throw e;
        } finally {
            Sesion.cerrarSession(s);
        }
    }

    private void verificarDatosRegistrarUnidadUso(TbUnidadUso tbUnidadUso, List<TbUnidadUso> listaUnidProrr) throws RuntimeException {

        BigDecimal sumaProrrateo = BigDecimal.ZERO;
        double limite = 100;

        if (tbUnidadUso == null) {
            throw new ExceptionAdministrarSuministro("LA UNIDAD NO EXISTE.");
        }
        for (TbUnidadUso tbUnidadUso1 : listaUnidProrr) {
            sumaProrrateo = sumaProrrateo.add(new BigDecimal(String.valueOf(tbUnidadUso1.getProrrateo())));
        }
        verlog.debug("sumaProrrateo2: " + "- " + sumaProrrateo + " - " + sumaProrrateo.doubleValue());
        if (sumaProrrateo.doubleValue() != limite) {
            throw new ExceptionAdministrarSuministro("LA SUMA DE PRORRATEOS ES " + sumaProrrateo.doubleValue() + " Y DEBE SER 100");
        }

    }

    @Override
    public TableBeanBinding_Cliente buscarTableBeanBinding_Cliente(TbClientePK tbClientePK) throws Exception {
        Session s = null;
        TableBeanBinding_Cliente tabla = null;
        try {
            s = Sesion.getSesionComercial();
            tabla = this.administrarSuministroDAOLocal.buscarTableBeanBinding_Cliente(s, tbClientePK);
        } catch (Exception e) {
            throw e;
        } finally {
            Sesion.cerrarSession(s);
        }
        return tabla;
    }

    @Override
    public TableBeanBinding_ClienteDireccion buscarTableBeanBinding_ClienteDireccion(Long idDireccionCliente) throws Exception {
        Session s = null;
        TableBeanBinding_ClienteDireccion tabla = null;
        try {
            s = Sesion.getSesionComercial();
            tabla = this.administrarSuministroDAOLocal.buscarTableBeanBinding_ClienteDireccion(s, idDireccionCliente);
        } catch (Exception e) {
            throw e;
        } finally {
            Sesion.cerrarSession(s);
        }
        return tabla;
    }

    @Override
    public boolean anularSuministro(long idSuministro, boolean opAnularPredio, boolean opAnularSuministroHijo, String observaciones) throws ExceptionAdministrarSuministro {
        //businessPagos.ver
        TbSuministro tbSuministro;
        TbPredio tbPredio;
        boolean est = false;
        List<TbSuministro> listTbSuministro = new ArrayList<TbSuministro>();
        List<TbPredio> listPredios = new ArrayList<TbPredio>();
        Session s = null;
        Transaction tx = null;
        String descComportamiento, usuarioLogueado;
        String motivo;
        try {
            s = Sesion.getSesionComercial();
            tbSuministro = administrarSuministroDAOLocal.buscarSuministro_E(s, idSuministro);
            motivo = " POR MOTIVO: " + observaciones;
            if (tbSuministro != null) {
                if (tbSuministro.getHabilitado()) {
                    tx = s.beginTransaction();
                    tx.begin();
                    verificarRecibosFacturacion(s, tbSuministro.getNumInscripcion());
                    usuarioLogueado = servicioUsuario.getUsuarioLogueado();
                    tbSuministro.setHabilitado(false);//ANULADO
                    Calendar cal = Calendar.getInstance();
                    tbSuministro.setFechaAnulacion(cal.getTime());
                    tbSuministro.setIdUsuarioAnulacion(servicioUsuario.getDniUsuario());
                    listTbSuministro.add(tbSuministro);
                    tbPredio = tbSuministro.getTbPredio();
                    if (opAnularPredio) {
                        tbPredio.setIdEstadoPredioT(Parametro.IdEstadoPredioT_ANULADA.getVal());
                    } else {
                        tbPredio.setIdEstadoPredioT(Parametro.IdEstadoPredioT_FACTIBLE.getVal());//FACTIBLE
                    }
                    listPredios.add(tbPredio);
                    if (tbSuministro.getIdTipoSuministroT().equals(Parametro.IdTipoSuministroT_MULTIFAMILIAR_PRINCIPAL.getVal())) {
                        if (opAnularSuministroHijo) {
                            List<ca_TableBeanBinding_Suministros_Hijos> listSumiHijos = administrarSuministroDAOLocal.buscarSuministrosHijos(s, idSuministro);//this.buscarSuministrosHijos(idSuministro);
                            for (ca_TableBeanBinding_Suministros_Hijos suministroHijo : listSumiHijos) {
                                if (suministroHijo.getTipo_suministro().equals(Parametro.IdTipoSuministroT_MULTIFAMILIAR_SECUNDARIA.getVal())) {
                                    TbSuministro tbSuministroHijo = administrarSuministroDAOLocal.buscarSuministro_L(s, suministroHijo.getNum_inscrip());//this.buscarSuministro(listSumiHijos.get(i).getNum_inscrip());
                                    tbSuministroHijo.setHabilitado(false);
                                    listTbSuministro.add(tbSuministroHijo);
                                    tbPredio = tbSuministroHijo.getTbPredio();
                                    tbPredio.setIdEstadoPredioT(opAnularPredio ? Parametro.IdEstadoPredioT_ANULADA.getVal() : Parametro.IdEstadoPredioT_FACTIBLE.getVal());
                                    listPredios.add(tbPredio);
                                    descComportamiento = "ANULACION DE SUMINISTRO HIJO POR ANULAR SUMINISTRO PRINCIPAL " + idSuministro + " POR USUARIO " + servicioUsuario.getDniUsuario() + " - " + usuarioLogueado + motivo;
                                    registrarComportamientoComercialHabilitacionSuministo(s, tbSuministroHijo, Parametro.IdAnexo_ANULACION_SUMINISTRO, descComportamiento);
                                }
                            }
                        }
                    }
                    this.administrarSuministroDAOLocal.anularSuministro(s, listTbSuministro, listPredios);
                    descComportamiento = "ANULACION DEL SUMINISTRO POR USUARIO " + servicioUsuario.getDniUsuario() + " - " + usuarioLogueado + motivo;
                    registrarComportamientoComercialHabilitacionSuministo(s, tbSuministro, Parametro.IdAnexo_ANULACION_SUMINISTRO, descComportamiento);
                    est = true;
                    tx.commit();
                } else {
                    throw new ExceptionAdministrarSuministro("El suministro " + tbSuministro.getNumInscripcion() + " ya se encuentra anulado");
                }

            }

        } catch (ExceptionAdministrarSuministro ex) {
            if (tx != null) {
                tx.rollback();
            }
            throw new ExceptionAdministrarSuministro(ex.getMessage());
        } catch (Exception ex) {
            if (tx != null) {
                tx.rollback();
            }
            throw new ExceptionAdministrarSuministro("NO EXISTE SUMINISTRO");
        } finally {
            Sesion.cerrarSession(s);
        }
        return est;
    }

    @Override
    public boolean activarSuministro(long idSuministro, boolean opActivarPredio, boolean opAactivarSuministroHijo, Boolean flagActivarFacturacion, String observaciones) throws ExceptionAdministrarSuministro {
        TbSuministro tbSuministro;
        TbPredio tbPredio;
        boolean est = false;
        List<TbSuministro> listTbSuministro = new ArrayList<TbSuministro>();
        List<TbPredio> listPredios = new ArrayList<TbPredio>();
        Session s = null;
        Transaction tx = null;
        String descComportamiento, usuarioLogueado;
        String motivo;
        try {
            s = Sesion.getSesionComercial();
            tbSuministro = administrarSuministroDAOLocal.buscarSuministro_E(s, idSuministro);
            motivo = " POR MOTIVO: " + observaciones;
            if (tbSuministro != null) {
                if (!tbSuministro.getHabilitado()) {
                    tx = s.beginTransaction();
                    tx.begin();
                    usuarioLogueado = servicioUsuario.getUsuarioLogueado();
                    tbSuministro.setHabilitado(true);//ANULADO
                    listTbSuministro.add(tbSuministro);

                    tbPredio = tbSuministro.getTbPredio();
                    if (opActivarPredio) {
                        tbPredio.setIdEstadoPredioT(Parametro.IdEstadoPredioT_REAL.getVal());
                        listPredios.add(tbPredio);
                    }
                    if (tbSuministro.getIdTipoSuministroT().equals(Parametro.IdTipoSuministroT_MULTIFAMILIAR_PRINCIPAL.getVal())) {
                        if (opAactivarSuministroHijo) {
                            List<ca_TableBeanBinding_Suministros_Hijos> listSumiHijos = administrarSuministroDAOLocal.buscarSuministrosHijos(s, idSuministro);//this.buscarSuministrosHijos(idSuministro);
                            for (ca_TableBeanBinding_Suministros_Hijos suministroHijo : listSumiHijos) {
                                if (suministroHijo.getTipo_suministro().equals(Parametro.IdTipoSuministroT_MULTIFAMILIAR_SECUNDARIA.getVal())) {
                                    TbSuministro tbSuministroHijo = administrarSuministroDAOLocal.buscarSuministro_L(s, suministroHijo.getNum_inscrip());//this.buscarSuministro(listSumiHijos.get(i).getNum_inscrip());
                                    tbSuministroHijo.setHabilitado(true);
                                    listTbSuministro.add(tbSuministroHijo);
                                    tbPredio = tbSuministroHijo.getTbPredio();
                                    tbPredio.setIdEstadoPredioT(Parametro.IdEstadoPredioT_REAL.getVal());
                                    listPredios.add(tbPredio);
                                    descComportamiento = "HABILITACIÓN DEL SUMINISTRO HIJO AL HABILITAR SUMINISTRO PRINCIPAL " + idSuministro + " POR USUARIO " + servicioUsuario.getDniUsuario() + " - " + usuarioLogueado;
                                    descComportamiento = descComportamiento + motivo;
                                    registrarComportamientoComercialHabilitacionSuministo(s, tbSuministroHijo, Parametro.IdAnexo_HABILITAR_SUMINISTRO, descComportamiento);
                                }
                            }
                        }
                    } else/*Se activa la Facturacion solo si se trata de un suministro no Multifamiliar Principal*/ if (tbSuministro.getFlagFacturacion() != flagActivarFacturacion) {
                        tbSuministro.setFlagFacturacion(flagActivarFacturacion);
                        s.update(tbSuministro);
                        s.flush();
                        String observacion = " POR LA OPCIÓN DEL SISTEMA REACTIVAR SUMINISTRO ANULADO " + motivo;
                        administrarProgramaCortesBusiness.registrarComportamientoComercialActivarCortarFacturacion(s, tbSuministro, flagActivarFacturacion, observacion);
                        administrarProgramaCortesBusiness.activarCortarFacturacionSuministroPadre(s, tbSuministro, flagActivarFacturacion);
                    }
                    this.administrarSuministroDAOLocal.anularSuministro(s, listTbSuministro, listPredios);
                    descComportamiento = "HABILITACIÓN DEL SUMINISTRO POR USUARIO " + servicioUsuario.getDniUsuario() + " - " + usuarioLogueado;
                    descComportamiento = descComportamiento + motivo;
                    registrarComportamientoComercialHabilitacionSuministo(s, tbSuministro, Parametro.IdAnexo_HABILITAR_SUMINISTRO, descComportamiento);
                    est = true;
                    tx.commit();
                } else {
                    throw new ExceptionAdministrarSuministro("El suministro " + tbSuministro.getNumInscripcion() + " ya se encuentra activado");
                }
            } else {
                throw new ExceptionAdministrarSuministro("NO EXISTE SUMINISTRO");
            }
        } catch (Exception ex) {
            verlog.error("reactivar Suministro Anulado", ex);
            if (tx != null) {
                tx.rollback();
            }
        } finally {
            Sesion.cerrarSession(s);
        }
        return est;
    }

    private void registrarComportamientoComercialHabilitacionSuministo(Session s, TbSuministro tbSuministro, Parametro idAnexo, String descComportamiento) {
        TbComportamientoComercial comportamientoComercial = new TbComportamientoComercial();
        comportamientoComercial.setDescripcion(descComportamiento);
        comportamientoComercial.setFechaProceso(Calendar.getInstance().getTime());
        comportamientoComercial.setIdTipoAnexo(idAnexo.getVal());
        comportamientoComercial.setNumAnexo("" + tbSuministro.getNumInscripcion());
        comportamientoComercial.setTbSuministro(tbSuministro);
        s.save(comportamientoComercial);
        s.flush();
    }

    @Override
    public List<ca_TableBinding_SuministroPorPredio> buscarSuministroHabilitadoPorNumPredio(Long numPredio) throws Exception {
        Session s = null;
        List<ca_TableBinding_SuministroPorPredio> lista = null;
        try {
            s = Sesion.getSesionComercial();
            lista = this.administrarSuministroDAOLocal.buscarSuministrosPorNumPredio(s, numPredio);
        } catch (Exception e) {
            throw e;
        } finally {
            Sesion.cerrarSession(s);
        }
        return lista;
    }

    @Override
    public List<TO_SuministroGrupo> asignarGruposASuministros(List<TO_SuministroGrupo> suministroGrupos, Boolean grupoParaImpresionRecibos) throws Exception {
        Session s = null;
        List<TO_SuministroGrupo> lista = null;
        try {
            s = Sesion.getSesionComercial();
            lista = this.administrarSuministroDAOLocal.asignarGruposASuministros(s, suministroGrupos, grupoParaImpresionRecibos);
        } catch (Exception e) {
            throw e;
        } finally {
            Sesion.cerrarSession(s);
        }
        return lista;
    }

    @Override
    public TO_SuministroGrupo buscarTO_SuministroConGrupo(Long numInscripcion) throws ExceptionUsuario, ExceptionAdministrarSuministro, Exception {
        Session s = null;
        TO_SuministroGrupo tO_SuministroGrupo = null;
        TbSuministro tbSuministro = null;
        try {
            s = Sesion.getSesionComercial();
            tbSuministro = (TbSuministro) s.getNamedQuery("TbSuministro.findByNumInscripcion")
                    .setLong("numInscripcion", numInscripcion)
                    .uniqueResult();
            if (tbSuministro == null) {
                throw new ExceptionAdministrarSuministro("SUMINISTRO NO ENCONTRADO");
            }
            if (!tbSuministro.getHabilitado()) {
                throw new ExceptionAdministrarSuministro("EL SUMINISTRO : " + tbSuministro.getNumInscripcion() + " SE ENCUENTRA ANULADO");
            }
            servicioUsuario.verificarUsuarioProvDist(tbSuministro.getIdProvincia(), tbSuministro.getIdDistrito());
            tO_SuministroGrupo = new TO_SuministroGrupo();
            tO_SuministroGrupo.setNumInscripcion(numInscripcion);
            if (tbSuministro.getTbGrupo() != null) {
                tO_SuministroGrupo.setNumGrupo(tbSuministro.getTbGrupo().getNumGrupo());
            }
            tO_SuministroGrupo.setNumGrupoControl(tbSuministro.getNumGrupoControl());
            tO_SuministroGrupo.setNombre(tbSuministro.getNombreTitularSuministro());
        } finally {
            Sesion.cerrarSession(s);
        }
        return tO_SuministroGrupo;
    }

    @Override
    public TO_SuministroCiclos buscarCambiarSumnistroCiclo(Long numInscripcion) throws ExceptionUsuario, ExceptionAdministrarSuministro, Exception {
        Session s = null;
        TbSuministro suministro = null;
        TO_SuministroCiclos suministroCiclos = new TO_SuministroCiclos();
        try {
            s = Sesion.getSesionComercial();
            Boolean suministroEstaGeorreferenciado = null;
            suministro = this.administrarSuministroDAOLocal.buscarSuministro_E(s, numInscripcion);
            verificarSuministro(suministro);
            servicioUsuario.verificarUsuarioProvDist(suministro.getIdProvincia(), suministro.getIdDistrito());
            suministroEstaGeorreferenciado = this.verificarSuministroEstaGeorreferenciado(suministro.getNumInscripcion(), s);
            if (!suministroEstaGeorreferenciado) {
                throw new ExceptionAdministrarSuministro("SUMINISTRO NO ESTÁ GEORREFERENCIADO");
            }
            suministroCiclos.setNumInscripcion(numInscripcion);
            suministroCiclos.setIdProvincia(suministro.getIdProvincia());
            suministroCiclos.setIdDistrito(suministro.getIdDistrito());
            if (suministro.getTbCiclo() != null) {

                int idCiclo = suministro.getTbCiclo().getTbCicloPK().getIdCiclo();
                suministroCiclos.setNumCiclo(idCiclo);
                Fecha fecha = new Fecha();
                /*
                 * Mes sumado a '1' porque en la base de datos se registra con mes actual y la clase Fecha enumera los meses desde '0'
                 * "fecha.getMes() + 1"
                 */
                TbCronogramaFacturacionPK cronogramaFacturacionPK = new TbCronogramaFacturacionPK(fecha.getAnio(), fecha.getMes() + 1, suministro.getIdProvincia(), suministro.getIdDistrito(), idCiclo);
                TbCronogramaFacturacion obtenerCronograma = this.programaFacturacionDAOLocal.buscarTbCronogramaFacturacionInmediatoAnterior(s, cronogramaFacturacionPK);
                if (obtenerCronograma == null) {
                    throw new ExceptionAdministrarSuministro("EL SUMINISTRO " + numInscripcion + " TIENE UN CICLO " + idCiclo + " QUE NO SE LE HA GENERADO CRONOGRAMA DE FACTURACIÓN");
                }
                long diferencia = fecha.getDiff(fecha.getDate(), obtenerCronograma.getFechaFinCiclo(), Fecha.CHAR_DAY);

                if (diferencia > 5) {
                    throw new ExceptionAdministrarSuministro("NO SE PUEDE CAMBIAR EL CICLO AL SUMINISTRO, SE HA CERRADO EL CICLO");
                }

            }
            List<TbCiclo> listaCiclos = this.administrarClienteDAOLocal.listarCiclos(s, suministro.getIdProvincia(), suministro.getIdDistrito());
            if (listaCiclos == null || listaCiclos.isEmpty()) {
                throw new ExceptionAdministrarSuministro("NO EXISTEN CICLOS EN LA PROVINCIA Y DISTRITO DEL SUMINISTRO");
            }
            List<Ciclo> ciclos = new ArrayList<Ciclo>();
            for (TbCiclo tbCiclo : listaCiclos) {
                ciclos.add(new Ciclo(tbCiclo.getTbCicloPK().getIdCiclo(), tbCiclo.getTbCicloPK().getIdProvinciaCiclo(), tbCiclo.getTbCicloPK().getIdDistritoCiclo(), tbCiclo.getDescripcion()));
            }
            suministroCiclos.setListaCiclos(ciclos);
        } finally {
            Sesion.cerrarSession(s);
        }
        return suministroCiclos;
    }

    @Override
    public boolean asignarGrupoASuministro(Long numInscripcion, Integer numGrupo, Boolean retirarDeGrupo, String motivo, Boolean grupoParaImpresionRecibos) throws ExceptionAdministrarSuministro, Exception {
        Session s = null;
        boolean flag = false;
        try {
            s = Sesion.getSesionComercial();
            flag = this.administrarSuministroDAOLocal.asignarGrupoASuministro(s, numInscripcion, numGrupo, retirarDeGrupo, motivo, grupoParaImpresionRecibos);

        } catch (Exception e) {
            throw e;
        } finally {
            Sesion.cerrarSession(s);
        }
        return flag;
    }

    @Override
    public boolean actualizarCicloSuministro(long numInscripcion, int idCiclo) throws ExceptionAdministrarSuministro, RuntimeException {
        Session s = null;
        boolean flagExitoCambio = false;
        try {
            s = Sesion.getSesionComercial();
            List<Long> listaSuministros = new ArrayList<Long>(1);
            Suministro suministro = administrarSuministroDAOLocal.buscarSuministroL(s, numInscripcion);
            String idTipoSuministroT = suministro.getIdTipoSuministroT();
            if (!suministro.getHabilitado()) {
                throw new ExceptionAdministrarSuministro("EL SUMINISTRO SE ENCUENTRA ANULADO");
            }

            if (Parametro.IdTipoSuministroT_UNIFAMILIAR.compare(idTipoSuministroT)) {
                flagExitoCambio = this.administrarSuministroDAOLocal.actualizarCicloSuministro(s, numInscripcion, idCiclo);
                if (flagExitoCambio) {
                    listaSuministros.add(numInscripcion);
                }
            } else if (Parametro.IdTipoSuministroT_MULTIFAMILIAR_PRINCIPAL.compare(idTipoSuministroT)) {
                flagExitoCambio = this.administrarSuministroDAOLocal.actualizarCicloSuministro(s, numInscripcion, idCiclo);
                if (flagExitoCambio) {
                    listaSuministros.add(numInscripcion);
                }
                List<ca_TableBeanBinding_Suministros_Hijos> buscarSuministrosHijos = administrarSuministroDAOLocal.buscarSuministrosHijos(s, numInscripcion);
                for (ca_TableBeanBinding_Suministros_Hijos suministroHijo : buscarSuministrosHijos) {
                    long numInscripcionHijo = suministroHijo.getNum_inscrip();
                    boolean flagExitoCambioHijo = this.administrarSuministroDAOLocal.actualizarCicloSuministro(s, numInscripcionHijo, idCiclo);
                    if (flagExitoCambioHijo) {
                        listaSuministros.add(numInscripcionHijo);
                    } else {
                        verlog.debug("NO SE HA PIDO ASIGNAR EL CICLO AL SUMINISTRO:" + numInscripcionHijo + " DEPENDIENTE DEL SUMINISTRO:" + numInscripcion);
                    }
                }
            } else {
                Parametro tipoSuministro = Parametro.getTipoSuministro(idTipoSuministroT);
                throw new ExceptionAdministrarSuministro("NO SE HA PIDO ASIGNAR EL CICLO AL SUMINISTRO " + numInscripcion + "(" + tipoSuministro.getDescripcion() + ") DEBE CAMBIAR EL CICLO A SU SUMINISTRO MULTIFAMILIAR PRINCIPAL");
            }

            registrarCambioCicloAComportamientoComercial(s, listaSuministros, idCiclo);
        } finally {
            Sesion.cerrarSession(s);
        }

        return flagExitoCambio;
    }

    private void registrarCambioCicloAComportamientoComercial(Session sesion, List<Long> listaSuministros, int idCiclo) {
        Date date = Calendar.getInstance().getTime();
        for (Long numInscripcion : listaSuministros) {
            TbComportamientoComercial comportamientoComercial = new TbComportamientoComercial();
            comportamientoComercial.setDescripcion("SE ASIGNÓ SUMINISTRO AL CICLO Nro " + idCiclo + ", POR USUARIO " + servicioUsuario.getDniUsuario() + " - " + servicioUsuario.getUsuarioLogueado());
            comportamientoComercial.setFechaProceso(date);
            comportamientoComercial.setIdTipoAnexo(Parametro.IdAnexo_CAMBIO_CICLO.getVal());
            comportamientoComercial.setNumAnexo("" + idCiclo);
            comportamientoComercial.setTbSuministro(new TbSuministro(numInscripcion));
            sesion.save(comportamientoComercial);
            sesion.flush();
        }
    }

    @Override
    public TO_AdministrarSuministro cargarListaSuministroUsuario(long codigoSumi) throws ExceptionUsuario, ExceptionAdministrarSuministro, Exception {

        List<TO_TableBeanBinding_SumiUsuario> listaTOSumiUsuario = null;
        List<TO_TableBeanBinding_SumiUsuario> listaTOSumiUsuarioSend = new ArrayList(1);
        TbSuministro tbSuministro = null;
        Session s = null;
        try {
            s = Sesion.getSesionComercial();
            tbSuministro = this.administrarSuministroDAOLocal.buscarSuministroL(s, codigoSumi);
            verificarSuministro(tbSuministro);
            servicioUsuario.verificarUsuarioProvDist(tbSuministro.getIdProvincia(), tbSuministro.getIdDistrito());
            listaTOSumiUsuario = administrarSuministroDAOLocal.findSumiTitularByNumInscripcionByQuerySQL(s, codigoSumi);//buscarSumiTitularByNumInscripcionByQuerySQL(codigoSumi);
            if (listaTOSumiUsuario != null) {
                for (TO_TableBeanBinding_SumiUsuario temppr : listaTOSumiUsuario) {
                    if (!temppr.getHabilitado()) {//SOLO HABILITADOS
                        continue;
                    }
                    temppr.setDescTipoDocumento(myServicioDescObjetoTipo.getDescObjeto(NombreTabla.tipo_documento, temppr.getTipoDocu()));
                    temppr.setDescTipoResponsable(myServicioDescObjetoTipo.getDescObjeto(NombreTabla.tipo_responsable, temppr.getIdTipoResponsable()));
                    listaTOSumiUsuarioSend.add(temppr);
                }
            }
        } catch (Exception e) {
            throw e;
        } finally {
            Sesion.cerrarSession(s);
        }
        return helper.Utiles_Convert_Entidad_TO.convierteSuministroSumiUsuarioATO(tbSuministro, listaTOSumiUsuarioSend, servicioListas);
    }

    @Override
    public SuministroPadreConHIjos buscarSuministroPadreConHIjos(Long numInscrIpcion) throws ExceptionAdministrarSuministro, Exception {
        SuministroPadreConHIjos suministroPadreConHIjos = new SuministroPadreConHIjos();
        HashSet<ca_TableBeanBinding_Suministros_Hijos> listaHijos = new HashSet<ca_TableBeanBinding_Suministros_Hijos>();
        ca_TableBeanBinding_Suministros_Hijos padre = new ca_TableBeanBinding_Suministros_Hijos(numInscrIpcion);
        TbSuministro tbSuministro = null;
        Session s = null;
        try {
            s = Sesion.getSesionComercial();
            tbSuministro = administrarSuministroDAOLocal.buscarSuministro_E(s, numInscrIpcion);
            //verificarSuministro(tbSuministro);//Para evitar lanzar una exc cuando el suministro es anulado
            if (tbSuministro == null) {
                throw new ExceptionAdministrarSuministro("SUMINISTRO NO EXISTE");
            }
            String string = tbSuministro.getIdTipoSuministroT();
            if (string != null) {
                if (Parametro.IdTipoSuministroT_MULTIFAMILIAR_PRINCIPAL.compare(string)) {
                    listaHijos.addAll(administrarSuministroDAOLocal.buscarSuministrosHijos(s, numInscrIpcion));
                    listaHijos.remove(padre);
                }
            }
            ArrayList<ca_TableBeanBinding_Suministros_Hijos> arrayList = new ArrayList<ca_TableBeanBinding_Suministros_Hijos>(listaHijos);
            suministroPadreConHIjos.setListaHijos(arrayList);
            suministroPadreConHIjos.setTbSuministro(tbSuministro);
        } catch (ExceptionAdministrarSuministro ea) {
            throw ea;
        } catch (Exception e) {
            throw e;
        } finally {
            Sesion.cerrarSession(s);
        }
        return suministroPadreConHIjos;
    }
    
    @Override
    public DataSuministroFactibilidad buscarServiciosSuministro(Long numInscripcion, Boolean independizacion) throws ExceptionAdministrarSuministro, ExceptionUsuario, Exception {
        Session s = null;
        DataSuministroFactibilidad tosfs = null;
        try {
            s = Sesion.getSesionComercial();
            tosfs = buscarServiciosSuministro_x(s, numInscripcion,independizacion);
        } finally {
            Sesion.cerrarSession(s);
        }
        return tosfs;
    }
    
    private DataSuministroFactibilidad buscarServiciosSuministro_x(Session s, Long numInscripcion, Boolean independizacion) throws ExceptionAdministrarSuministro, ExceptionUsuario, Exception {
        Parametro servicioContenido = null;
        DataSuministroFactibilidad tosfs = new DataSuministroFactibilidad();
        try {
            TbSuministro tbSuministro = administrarSuministroDAOLocal.buscarSuministro_E(s, numInscripcion);
            verificarSuministro(tbSuministro);
            servicioUsuario.verificarUsuarioProvDist(tbSuministro.getIdProvincia(), tbSuministro.getIdDistrito());
            Collection<TbSuministroTitular> tbSuministroTitularCollection = this.administrarSuministroDAOLocal.findSumiTitularByNumInscripcion(s, numInscripcion);// buscarSumiTitularByNumInscripcion(numInscripcion);
            TbSuministroTitular tbSuministroTitular = null;
            for (TbSuministroTitular tbst : tbSuministroTitularCollection) {
                if (tbst.getHabilitado()) {
                    if (Parametro.IdTipoResponsableT_PROPIETARIO.compare(tbst.getIdTipoResponsableT())) {
                        tbSuministroTitular = tbst;
                        break;
                    }
                }
            }
            TO_Direccion direccionPredio = getTODireccionPredio(tbSuministro);
            TO_Direccion direccionTitular = getTODireccionTitular(tbSuministroTitular);
            TbCliente tbCliente = tbSuministroTitular.getTbCliente();
            TO_Cliente tO_Cliente = new TO_Cliente(tbCliente);            
            if (Parametro.IdTipoSuministroT_UNIFAMILIAR.compare(tbSuministro.getIdTipoSuministroT()) || Parametro.IdTipoSuministroT_MULTIFAMILIAR_PRINCIPAL.compare(tbSuministro.getIdTipoSuministroT())) {
                if (Parametro.IdTipoServicioT_AGUA_Y_DESAGUE.compare(tbSuministro.getIdTipoServicioT())) {
                    servicioContenido = Parametro.IdTipoServicioT_AGUA_Y_DESAGUE;
                } else if (Parametro.IdTipoServicioT_AGUA.compare(tbSuministro.getIdTipoServicioT())) {
                    servicioContenido = Parametro.IdTipoServicioT_AGUA;
                } else if (Parametro.IdTipoServicioT_DESAGUE.compare(tbSuministro.getIdTipoServicioT())) {
                    servicioContenido = Parametro.IdTipoServicioT_DESAGUE;
                } else {
                    throw new ExceptionAdministrarSuministro("NO SE PUEDE AGREGAR SERVICIOS AL SUMINISTRO");
                }
            } else throw new ExceptionAdministrarSuministro("EL SUMINISTRO DEBE SER DE TIPO UNIFAMILIAR O MULTIFAMILIAR PRINCIPAL");            
            Parametro faltante = null;
            List<TbServicio> servicios = consultaMACDAOLocal.buscarServicios(s);
            //verlog.debug(JSONSerializer.toJSON(servicios).toString());
            List<TbServicio> serviciosFiltro = new ArrayList<TbServicio>();
            if (Boolean.TRUE.equals(independizacion)) {
                tosfs.setFaltaDesague(true);
                tosfs.setFaltaAgua(true);
                faltante = Parametro.IdTipoServicioT_AGUA_Y_DESAGUE;
                for (TbServicio tbServicio : servicios) {
                    if (Parametro.SERVICIO_FactibilidadAgua1a3UnidadesUso.getInt() == tbServicio.getNumServicio()|| Parametro.SERVICIO_FactibilidadAgua4a100UnidadesUso.getInt() == tbServicio.getNumServicio()|| Parametro.SERVICIO_FactibilidadAgua101a500UnidadesUso.getInt() == tbServicio.getNumServicio()|| Parametro.SERVICIO_FactibilidadAgua500amasUnidadesUso.getInt() == tbServicio.getNumServicio()|| Parametro.SERVICIO_FactibilidadDesague1a3UnidadesUso.getInt() == tbServicio.getNumServicio()|| Parametro.SERVICIO_FactibilidadDesague4a100UnidadesUso.getInt() == tbServicio.getNumServicio()|| Parametro.SERVICIO_FactibilidadDesague101a500UnidadesUso.getInt() == tbServicio.getNumServicio()|| Parametro.SERVICIO_FactibilidadDesague500amasUnidadesUso.getInt() == tbServicio.getNumServicio()) serviciosFiltro.add(tbServicio);                    
                }                
            } else {
                switch (servicioContenido) {
                    case IdTipoServicioT_AGUA:
                        faltante = Parametro.IdTipoServicioT_DESAGUE;
                        tosfs.setFaltaDesague(true);
                        for (TbServicio tbServicio : servicios) {
                            if (Parametro.IdTipoServicioT_AGUA.compare(tbServicio.getIdTipoServicioT()) && Parametro.SERVICIO_FactibilidadAgua1a3UnidadesUso.getInt() != tbServicio.getNumServicio() && Parametro.SERVICIO_FactibilidadAgua4a100UnidadesUso.getInt() != tbServicio.getNumServicio() && Parametro.SERVICIO_FactibilidadAgua101a500UnidadesUso.getInt() != tbServicio.getNumServicio() && Parametro.SERVICIO_FactibilidadAgua500amasUnidadesUso.getInt() != tbServicio.getNumServicio()) {
                                serviciosFiltro.add(tbServicio);
                                continue;
                            }
                            if (Parametro.SERVICIO_FactibilidadDesague1a3UnidadesUso.getInt() == tbServicio.getNumServicio()|| Parametro.SERVICIO_FactibilidadDesague4a100UnidadesUso.getInt() == tbServicio.getNumServicio()|| Parametro.SERVICIO_FactibilidadDesague101a500UnidadesUso.getInt() == tbServicio.getNumServicio()|| Parametro.SERVICIO_FactibilidadDesague500amasUnidadesUso.getInt() == tbServicio.getNumServicio()) serviciosFiltro.add(tbServicio);                            
                        }
                        break;
                    case IdTipoServicioT_DESAGUE:
                        faltante = Parametro.IdTipoServicioT_AGUA;
                        tosfs.setFaltaAgua(true);
                        for (TbServicio tbServicio : servicios) {
                            if (Parametro.IdTipoServicioT_DESAGUE.compare(tbServicio.getIdTipoServicioT()) && Parametro.SERVICIO_FactibilidadDesague1a3UnidadesUso.getInt() != tbServicio.getNumServicio() && Parametro.SERVICIO_FactibilidadDesague4a100UnidadesUso.getInt() != tbServicio.getNumServicio() && Parametro.SERVICIO_FactibilidadDesague101a500UnidadesUso.getInt() != tbServicio.getNumServicio() && Parametro.SERVICIO_FactibilidadDesague500amasUnidadesUso.getInt() != tbServicio.getNumServicio()) {
                                serviciosFiltro.add(tbServicio);
                                continue;
                            }
                            if (Parametro.SERVICIO_FactibilidadAgua1a3UnidadesUso.getInt() == tbServicio.getNumServicio() || Parametro.SERVICIO_FactibilidadAgua4a100UnidadesUso.getInt() == tbServicio.getNumServicio() || Parametro.SERVICIO_FactibilidadAgua101a500UnidadesUso.getInt() == tbServicio.getNumServicio() || Parametro.SERVICIO_FactibilidadAgua500amasUnidadesUso.getInt() == tbServicio.getNumServicio()) serviciosFiltro.add(tbServicio);                            
                        }
                        break;
                    case IdTipoServicioT_AGUA_Y_DESAGUE:
                    default:
                        tosfs.setFaltaDesague(false);
                        tosfs.setFaltaAgua(false);
                        /*Verfifica si se puede agregar servicio que lo tenga sin conexion o sin levantado
                    if(Parametro.IdSituacionConexion_SIN_CONEXION.getVal().equals(tbSuministro.getTbConexionAgua().getIdSituacionConaguaT()
                    || Parametro.IdSituacionConexion_LEVANTADA.getVal().equals(tbSuministro.getTbConexionAgua().getIdSituacionConaguaT()))
                        tosfs.setFaltaAgua(true);
                    if(Parametro.IdSituacionConexion_SIN_CONEXION.getVal().equals(tbSuministro.getTbConexionDesague().getIdSituacionCodesaT()
                    || Parametro.IdSituacionConexion_SIN_CONEXION.getVal().equals(tbSuministro.getTbConexionDesague().getIdSituacionCodesaT()))
                        tosfs.setFaltaDesague(true);
                         */
                        faltante = null;
                        for (TbServicio tbServicio : servicios) {
                            if (Parametro.SERVICIO_FactibilidadAgua1a3UnidadesUso.getInt() == tbServicio.getNumServicio()|| Parametro.SERVICIO_FactibilidadAgua4a100UnidadesUso.getInt() == tbServicio.getNumServicio()|| Parametro.SERVICIO_FactibilidadAgua101a500UnidadesUso.getInt() == tbServicio.getNumServicio()|| Parametro.SERVICIO_FactibilidadAgua500amasUnidadesUso.getInt() == tbServicio.getNumServicio()|| Parametro.SERVICIO_FactibilidadDesague1a3UnidadesUso.getInt() == tbServicio.getNumServicio()|| Parametro.SERVICIO_FactibilidadDesague4a100UnidadesUso.getInt() == tbServicio.getNumServicio()|| Parametro.SERVICIO_FactibilidadDesague101a500UnidadesUso.getInt() == tbServicio.getNumServicio()|| Parametro.SERVICIO_FactibilidadDesague500amasUnidadesUso.getInt() == tbServicio.getNumServicio()) continue;                            
                            serviciosFiltro.add(tbServicio);
                        }
                }
            }
            List<TbUnidadUso> listaUnidadesUso = this.administrarSuministroDAOLocal.buscarUnidadUsoPorNumInscripcion_DC(s, numInscripcion);
            if (listaUnidadesUso != null) {
                int idCategoriaSuministro = obtenerCategoriaSuministro(listaUnidadesUso);
                tosfs.setIdCategoria(idCategoriaSuministro);
            }
            tosfs.setIdTipoServicioContenido(servicioContenido.getInt());
            tosfs.setFaltante(faltante);
            tosfs.setDireccionPredio(direccionPredio);
            tosfs.setDireccionTitular(direccionTitular);
            tosfs.setCliente(tO_Cliente);
            tosfs.setNumInscripcion(numInscripcion);
            //PARA WS //Analizar para WS 27/01/2022
            TO_SuministroHeader toSuministroHeader = new TO_SuministroHeader();
            toSuministroHeader.setIdCorrCategoria(tbSuministro.getIdCorrCategoria());
            toSuministroHeader.setDescCategoria(tbSuministro.getDescCategoria());
            tosfs.setSuministroHeader(toSuministroHeader);
            String tamMaxMb = servicioParametros.getParametro("MAXIMO_TAMANO_ARCHIVO_SUBIR_MB");            
            tosfs.setMaximoTamanoArchivoSubirMB(Integer.parseInt(tamMaxMb));
            List<TbServicio> lista = consultaMACDAOLocal.buscarActividadesPorServicio(s, Parametro.SERVICIO_FactibilidadServicios.getInt());
            Double costoFactibilidadAgua = null;
            Double costoFactibilidadDesague = null;
            for (TbServicio tbServicio : lista) {                
                if(tbServicio.getNumServicio().equals(Parametro.SERVICIO_FactibilidadAgua.getInteger())) 
                    costoFactibilidadAgua = ImporteIGVMontoTotal.calcularMontos(new ImporteDetalle(1, tbServicio.getPrecio(), true), BigDecimal.valueOf(servicioParametros.getIgv())).getMontoTotalPago().doubleValue();
                if(tbServicio.getNumServicio().equals(Parametro.SERVICIO_FactibilidadDesague.getInteger())) 
                    costoFactibilidadDesague = ImporteIGVMontoTotal.calcularMontos(new ImporteDetalle(1, tbServicio.getPrecio(), true), BigDecimal.valueOf(servicioParametros.getIgv())).getMontoTotalPago().doubleValue();
            }
            tosfs.setCostoFactibilidadAgua(costoFactibilidadAgua);
            tosfs.setCostoFactibilidadDesague(costoFactibilidadDesague);
            
            if (tbSuministro.getTbClienteRucEstablecimiento() != null) tosfs.setDescripcionEstablecimientoCliente(tbSuministro.getTbClienteRucEstablecimiento().getRazonSocial());            
        } catch (ExceptionAdministrarSuministro eas) {
            throw eas;
        } catch (ExceptionUsuario eu) {
            throw eu;
        }
        return tosfs;
    }

    private int obtenerCategoriaSuministro(List<TbUnidadUso> lista) {
        int idCategoria = 0;
        return idCategoria;
    }    
        
    @Override
    public DataSuministroFactibilidad buscarServiciosSuministro(Session s, Long numInscripcion,Boolean independizacion) throws ExceptionAdministrarSuministro, ExceptionUsuario, Exception {
        return buscarServiciosSuministro_x(s, numInscripcion,independizacion);
    }

    @Override
    public void verificarSuministro(TbSuministro tbSuministro) throws ExceptionAdministrarSuministro {
        if (tbSuministro == null) throw new ExceptionAdministrarSuministro("SUMINISTRO NO EXISTE");        
        if (!tbSuministro.getHabilitado()) throw new ExceptionAdministrarSuministro("EL SUMINISTRO : " + tbSuministro.getNumInscripcion() + " SE ENCUENTRA ANULADO");        
    }

    public void verificarSaldoCuentaCorrienteSuministro(Session s, TbSuministro tbSuministro) throws ExceptionAdministrarSuministro {

        TbCuentaCorrienteDetalle tbCuentaCorrienteDetalle = (TbCuentaCorrienteDetalle) s.createQuery("from TbCuentaCorrienteDetalle as o where o.tbCuentaCorriente.numInscripcion=? order by o.idCorrTbCuentaCorrienteDetalle desc limit 1").setLong(0, tbSuministro.getNumInscripcion()).setMaxResults(1).uniqueResult();
        if (tbCuentaCorrienteDetalle == null) {
            throw new ExceptionAdministrarSuministro("NO EXISTE DETALLE DE CUENTA CORRIENTE DE SUMINISTRO Nro " + tbSuministro.getNumInscripcion() + ".");
        } else {
            BigDecimal montoSaldo = tbCuentaCorrienteDetalle.getMontoSaldo();
            BigDecimal bigDecimalZero = BigDecimal.ZERO;
            if (montoSaldo.compareTo(bigDecimalZero) != 0) {
                throw new ExceptionAdministrarSuministro("SUMINISTRO " + tbSuministro.getNumInscripcion() + " TIENE UN SALDO PENDIENTE DE S/ " + montoSaldo + ". PARA ANULAR, EL SUMINISTRO NO DEBE PRESENTAR DEUDA.");
            }
        }
    }

    private TbSuministro buscarVerificarSuministroL(Long numInscripcion) throws ExceptionComercial {
        Session s = null;
        TbSuministro buscarSuministroL = null;
        try {
            s = Sesion.getSesionComercial();
            buscarSuministroL = buscarVerificarSuministroL(s, numInscripcion);
            verificarSuministro(buscarSuministroL);
        } catch (ExceptionComercial ea) {
            throw ea;
        } finally {
            Sesion.cerrarSession(s);
        }
        return buscarSuministroL;
    }

    @Override
    public TbSuministro buscarVerificarSuministroL(Session s, Long numInscripcion) throws ExceptionComercial {
        TbSuministro buscarSuministroL = null;
        try {
            buscarSuministroL = this.administrarSuministroDAOLocal.buscarSuministroL(s, numInscripcion);
            verificarSuministro(buscarSuministroL);
        } catch (ExceptionComercial ea) {
            throw ea;
        }
        return buscarSuministroL;
    }

    @Override
    public void registrarConexionAgua(TbConexionAgua tbConexionAgua) throws ExceptionComercial, Exception {
        if (tbConexionAgua == null) {
            throw new NullPointerException("CONEXI&Oacute;N DE AGUA ES NULA");
        }

        TbSuministro tbSuministro = buscarVerificarSuministroL(tbConexionAgua.getNumInscripcion());
        verificarSuministro(tbSuministro);
//        servicioUsuario.verificarUsuarioProvDist(tbSuministro.getIdProvincia(), tbSuministro.getIdDistrito());
        tbConexionAgua.getTbSectorAgua().getTbSectorAguaPK().setIdDistrito(tbSuministro.getIdDistrito());
        tbConexionAgua.getTbSectorAgua().getTbSectorAguaPK().setIdProvincia(tbSuministro.getIdProvincia());
//        tbConexionAgua.setFechaConagua(new Fecha().getDate());
        System.out.println("el flag es "+tbConexionAgua.getFlagIndependizacion());
        if(tbConexionAgua.getFlagIndependizacion()==null && Parametro.IdTipoServicioT_AGUA_Y_DESAGUE.compare(tbSuministro.getIdTipoServicioT())){
             throw new ExceptionAdministrarSuministro("SUMINISTRO YA CUENTA CON SERVICIO DE AGUA Y DESAG&Uuml;E");
        }
        else if (tbConexionAgua.getFlagIndependizacion()==false && Parametro.IdTipoServicioT_AGUA_Y_DESAGUE.compare(tbSuministro.getIdTipoServicioT())) {
            throw new ExceptionAdministrarSuministro("SUMINISTRO YA CUENTA CON SERVICIO DE AGUA Y DESAG&Uuml;E");
        }
        tbConexionAgua.setTbSuministro(tbSuministro);
        tbConexionAgua.setFechaRegistro(new Fecha().getDate());
        administrarConexionDAOLocal.crearConexionAgua(tbConexionAgua);

    }

    @Override
    public void registrarConexionDesague(TbConexionDesague tbConexionDesague) throws ExceptionComercial, Exception {
        if (tbConexionDesague == null) {
            throw new NullPointerException("CONEXI&Oacute;N DE DESAGUE ES NULA");
        }
        TbSuministro tbSuministro = buscarVerificarSuministroL(tbConexionDesague.getNumInscripcion());
        verificarSuministro(tbSuministro);
//        servicioUsuario.verificarUsuarioProvDist(tbSuministro.getIdProvincia(), tbSuministro.getIdDistrito());
        tbConexionDesague.getTbSectorDesague().getTbSectorDesaguePK().setIdDistrito(tbSuministro.getIdDistrito());
        tbConexionDesague.getTbSectorDesague().getTbSectorDesaguePK().setIdProvincia(tbSuministro.getIdProvincia());
//        tbConexionDesague.setFechaCodesa(new Fecha().getDate());
//        if (Parametro.IdTipoServicioT_AGUA_Y_DESAGUE.compare(tbSuministro.getIdTipoServicioT())) {
//            throw new ExceptionAdministrarSuministro("SUMINISTRO YA CUENTA CON SERVICIO DE AGUA Y DESAG&Uuml;E");
//        }
        tbConexionDesague.setTbSuministro(tbSuministro);
        tbConexionDesague.setFechaRegistro(new Fecha().getDate());
        administrarConexionDAOLocal.crearConexionDesague(tbConexionDesague);
    }

    @Override
    public List<TbSecuenciaLectura> buscarSecuenciasRutaLectura(int id_Ruta) throws Exception {
        Session s = null;
        List<TbSecuenciaLectura> lista = null;
        try {
            s = Sesion.getSesionComercial();
            lista = administrarSuministroDAOLocal.buscarSecuenciasRutaLectura(s, id_Ruta);

        } finally {
            Sesion.cerrarSession(s);
        }
        return lista;
    }

    @Override
    public List<ca_Suministros_Secuenciar_x_Grupo> buscarSuministros_x_Grupo(int num_grupo) throws Exception {
        Session s = null;
        List<ca_Suministros_Secuenciar_x_Grupo> lista = null;
        try {
            s = Sesion.getSesionComercial();
            lista = administrarSuministroDAOLocal.buscarSuministros_x_Grupo(s, num_grupo);
        } finally {
            Sesion.cerrarSession(s);
        }
        return lista;
    }

    @Override
    public List<Long> secuenciarSuministros_x_Grupo(List<TO_SecuenciarSuministro_x_Grupo> lista) {
        Session s = null;
        List<Long> lista_error = null;
        try {
            s = Sesion.getSesionComercial();
            lista_error = administrarSuministroDAOLocal.secuenciarSuministros_x_Grupo(s, lista);
        } finally {
            Sesion.cerrarSession(s);
        }
        return lista_error;
    }

    @Override
    public TO_PromedioSuministro buscarPromedioSuministro(Long numInscripcion) throws ExceptionAdministrarSuministro, Exception {
        Session s = null;
        TO_PromedioSuministro tops = null;
        String cadenaCategoriasAbreviatVigente = "";
        try {
            s = Sesion.getSesionComercial();
            Suministro suministro = administrarSuministroDAOLocal.buscarSuministroL(s, numInscripcion);
            if (suministro == null) {
                throw new ExceptionAdministrarSuministro("SUMINISTRO NO EXISTE");
            }
            cadenaCategoriasAbreviatVigente = beanBindingRecaudacionDAOLocal.obtenerCategoriasAbreviatVigenteSuministro(s, numInscripcion);
            List<ca_TableBeanBinding_Suministros_Hijos> listSuministrosDependientes = new ArrayList<ca_TableBeanBinding_Suministros_Hijos>();
            if (Parametro.IdTipoSuministroT_MULTIFAMILIAR_PRINCIPAL.compare(suministro.getIdTipoSuministroT())) {
                listSuministrosDependientes = administrarSuministroDAOLocal.buscarSuministrosHijos(s, numInscripcion);
            } else {
                ca_TableBeanBinding_Suministros_Hijos caSuministro = new ca_TableBeanBinding_Suministros_Hijos();
                caSuministro.setNum_inscrip(suministro.getNumInscripcion());
                caSuministro.setCod_catastral(suministro.getIdProvincia() + "-" + suministro.getIdDistrito() + "-" + suministro.getIdSector() + "-" + suministro.getIdManzana() + "-" + suministro.getLote() + "-" + suministro.getSublote());
                caSuministro.setNombre_cli(suministro.getNombreTitularSuministro());
                caSuministro.setDesc_tipo_suministro(Parametro.getTipoSuministro(suministro.getIdTipoSuministroT()).getDescripcion());
                caSuministro.setDireccion(suministro.getDireccionPredio());
                caSuministro.setCategoria_suministro(cadenaCategoriasAbreviatVigente);

                listSuministrosDependientes.add(caSuministro);
            }

            tops = new TO_PromedioSuministro();
            tops.setNombreCliente(suministro.getNombreTitularSuministro());
            tops.setNumInscripcion(numInscripcion);
            tops.setPromedioVolumen(suministro.getVolumenPromUlt());
            tops.setHabilitado(suministro.getHabilitado());
            tops.setDescTipoSuministro_t(Parametro.getTipoSuministro(suministro.getIdTipoSuministroT()).getDescripcion());
            if (cadenaCategoriasAbreviatVigente != null) {
                tops.setCategoriaSuministro(cadenaCategoriasAbreviatVigente);
            }
            tops.setListSuministrosDependientes(listSuministrosDependientes);
        } finally {
            Sesion.cerrarSession(s);
        }
        return tops;
    }

    @Override
    public TbSecuenciaReparto buscarSecuenciaReparto(TbSecuenciaRepartoPK repartoPK) throws Exception {
        Session s = null;
        TbSecuenciaReparto tbRutaReparto = null;
        try {
            s = Sesion.getSesionComercial();
            tbRutaReparto = this.administrarSuministroDAOLocal.buscarSecuenciaReparto(s, repartoPK);
        } finally {
            Sesion.cerrarSession(s);
        }
        return tbRutaReparto;
    }

    @Override
    public TbRutaReparto buscarRutaReparto(int idCorrRutaReparto) throws Exception {
        Session s = null;
        TbRutaReparto tbRutaReparto = null;
        try {
            s = Sesion.getSesionComercial();
            tbRutaReparto = this.administrarSuministroDAOLocal.buscarRutaReparto(s, idCorrRutaReparto);

        } finally {
            Sesion.cerrarSession(s);
        }
        return tbRutaReparto;
    }

    @Override
    public List<TbRutaReparto> buscaRutasReparto(int idProvincia, int idDistrito) throws Exception {
        Session s = null;
        List<TbRutaReparto> lista = null;
        try {
            s = Sesion.getSesionComercial();
            lista = this.administrarSuministroDAOLocal.buscaRutasReparto(s, idProvincia, idDistrito);
        } finally {
            Sesion.cerrarSession(s);
        }
        return lista;
    }

    @Override
    public void darRespuestaCambioTitular(Boolean rpta, long numSolicitud, String razon) throws java.lang.RuntimeException {
        Session s = null;
        try {
            s = Sesion.getSesionComercial();
            TbSolicitudServicio tbSolicitudServicio = administrarSolicitudesDAOLocal.buscarSolicitudServicio(s, numSolicitud);
            if (tbSolicitudServicio == null) {
                throw new ExceptionAdministrarSolicitudes("NO EXISTE SOLICITUD DE SERVICIO");
            }
            TbSeguimientoSolicitudServicio tbSeguimientoSolicitudServicio = administrarSolicitudesDAOLocal.buscarUltimoSeguimientoSolicitudServicio(s, numSolicitud);
            if (tbSeguimientoSolicitudServicio == null) throw new ExceptionAdministrarSolicitudes("SOLICITUD " + numSolicitud + " NO CUENTA CON SEGUIMIENTO");            
            if (!Parametro.IdArea_CATASTRO_COMERCIAL.compare(tbSeguimientoSolicitudServicio.getIdAreaSiguienteT().trim())) throw new ExceptionAdministrarSolicitudes("LA SOLICITUD NO HA SIDO DERIVADA A CATASTRO");            
            if (tbSolicitudServicio.getFlagRespuestaSimple() != null) throw new ExceptionAdministrarSolicitudes("LA SOLICITUD YA TIENE RESPUESTA");            
            tbSolicitudServicio.setIdEstadoAtencionT(Parametro.IdEstadoAtencionSolicitudT_EN_ATENCION.getVal());
            tbSolicitudServicio.setFlagRespuestaSimple(rpta);
            Date fechaProceso = Calendar.getInstance().getTime();
            agregarSeguimientoRespuestaCambioTitular(s, tbSolicitudServicio, tbSeguimientoSolicitudServicio, rpta, fechaProceso, razon);
            registrarComportamientoDarRespuestaCambioTitular(s, tbSolicitudServicio, rpta, fechaProceso);
            s.update(tbSolicitudServicio);
            s.flush();
        } finally {
            Sesion.cerrarSession(s);
        }
    }

    @Override
    public SolicitudSuministro buscarInfoRptaSimpleSolicitudOficioRespuesta(long oficioNumero, int oficioAnio, long idCorrZonal) throws Exception, RuntimeException {
        Session s = null;
        SolicitudSuministro solicitudSuministro = null;
        try {
            s = Sesion.getSesionComercial();
            Collection<TbSolicitudServiciosSolicitados> listaServiciosSolicitadoses = null;
            Collection<TbSolicitudDatosComplementarios> listaDatosComplementarioses = null;
            TbSolicitudDatosComplementarios tbSolicitudDatosComplementariosSolicitante = null;
            TbSuministro tbSuministro = null;

            TbOficioRpta tbOficioRpta = consultaMACDAOLocal.buscarTbOficioRpta(s, oficioNumero, oficioAnio, idCorrZonal);
            if (tbOficioRpta == null) {
                throw new ExceptionAdministrarSolicitudes("OFICIO DE RESPUESTA N&Uacute;MERO " + String.format("%04d", oficioNumero) + "-" + oficioAnio + " NO ENCONTRADO.");
            }
            if (Boolean.TRUE == tbOficioRpta.getFlagAnulado()) {
                throw new ExceptionAdministrarSolicitudes("OFICIO DE RESPUESTA N&Uacute;MERO " + String.format("%04d", oficioNumero) + "-" + oficioAnio + " ANULADO.");
            }

            if (tbOficioRpta.getTbFactibilidad() != null) {
                throw new ExceptionComercial("EL OFICIO RESPUESTA N&Uacute;MERO " + String.format("%04d", oficioNumero) + "-" + oficioAnio + " NO PROVIENE DE UNA SOLICITUD DE CAMBIO DE NOMBRE O RAZON SOCIAL.");
            }

            TbSolicitudServicio tbSolicitudServicio = tbOficioRpta.getTbSolicitudServicio();

            if (tbSolicitudServicio == null) {
                throw new ExceptionAdministrarSolicitudes("OFICIO DE RESPUESTA N&Uacute;MERO " + String.format("%04d", oficioNumero) + "-" + oficioAnio + " NO POSEE SOLICITUD DE SERVICIOS");
            }

            Long numSolicitud = tbSolicitudServicio.getNumSolicitud();

            listaServiciosSolicitadoses = tbSolicitudServicio.getTbSolicitudServiciosSolicitadosCollection();
            listaDatosComplementarioses = tbSolicitudServicio.getTbSolicitudDatosComplementariosCollection();

            if (listaServiciosSolicitadoses == null || listaServiciosSolicitadoses.size() != 1) {
                throw new ExceptionAdministrarSolicitudes("SOLICITUD DE SERVICIO DEBE CONTAR CON SOLO UN SERVICIO SOLICITADO");
            }

            if (listaDatosComplementarioses == null || listaDatosComplementarioses.isEmpty()) {
                throw new ExceptionAdministrarSolicitudes("SOLICITUD DE SERVICIO NO CUENTA CON SOLICITANTE");
            }

            tbSuministro = tbSolicitudServicio.getTbSuministro();
            if (tbSuministro == null) {
                throw new ExceptionAdministrarSolicitudes("SOLICITUD DE SERVICIO DEBE PROVENIR DE UN SUMINISTRO");
            }

            List<TbSolicitudServiciosSolicitados> listaServiciosSolicitados = (List<TbSolicitudServiciosSolicitados>) listaServiciosSolicitadoses;
            TbSolicitudServiciosSolicitados tbSolicitudServiciosSolicitado = listaServiciosSolicitados.get(0);

            if (Parametro.SERVICIO_CAMBIO_TITULAR.getInt() != tbSolicitudServiciosSolicitado.getTbSolicitudServiciosSolicitadosPK().getNumServicio()) {
                throw new ExceptionAdministrarSolicitudes("EL SERVICIO SOLICITADO DEBE SER " + Parametro.SERVICIO_CAMBIO_TITULAR.getDescripcion());
            }

            if (tbSolicitudServicio.getFlagRespuestaSimple() == null) {
                throw new ExceptionAdministrarSolicitudes("LA SOLICITUD NO TIENE RESPUESTA");
            }

            if (tbSolicitudServicio.getFlagRespuestaSimple() == Boolean.FALSE) {
                throw new ExceptionAdministrarSolicitudes(Parametro.SERVICIO_CAMBIO_TITULAR.getDescripcion() + "HA SIDO RECHAZADA");
            }

            Long solicitudConOficioRespuesta = consultaMACDAOLocal.buscarSolicitudConOficioRespuesta(s, tbOficioRpta.getTbOficioRptaPK().getOficioNumero(), oficioAnio);

            if (solicitudConOficioRespuesta != null) {
                throw new exceptions.ExcepcionSolicitudByContrato("YA EXISTE LA SOLICITUD N&Uacute;MERO " + solicitudConOficioRespuesta + " PROVENIENTE DEL OFICIO DE RESPUESTA N&Uacute;MERO " + String.format("%04d", oficioNumero) + "-" + oficioAnio);
            }

            TbSeguimientoSolicitudServicio tbSeguimientoSolicitudServicio = administrarSolicitudesDAOLocal.buscarUltimoSeguimientoSolicitudServicio(s, numSolicitud);
            if (tbSeguimientoSolicitudServicio == null) {
                throw new ExceptionAdministrarSolicitudes("SOLICITUD " + numSolicitud + " NO CUENTA CON SEGUIMIENTO");
            }

            if (!Parametro.IdArea_CLIENTE.getVal().equals(tbSeguimientoSolicitudServicio.getIdAreaSiguienteT())) {
                throw new ExceptionAdministrarSolicitudes("SOLICITUD " + tbSolicitudServicio.getNumSolicitud() + " NO SE HA DERIVADO A CLIENTE. SE ENCUENTRA EN " + (Parametro.getArea(tbSeguimientoSolicitudServicio.getIdAreaSiguienteT()).getDescripcion()));
            }

            for (TbSolicitudDatosComplementarios tbSolicitudDatosComplementarios : listaDatosComplementarioses) {
                if (Parametro.IdTipoComplementoSolicitudT_SOLICITANTE.compare(
                        tbSolicitudDatosComplementarios.getTbSolicitudDatosComplementariosPK().getIdTipoComplementoSolicitudT())) {
                    tbSolicitudDatosComplementariosSolicitante = tbSolicitudDatosComplementarios;
                }
            }
            String nombreTitularSuministro = tbSuministro.getNombreTitularSuministro();
            Long numInscripcion = tbSuministro.getNumInscripcion();
            int idDistrito = tbSuministro.getIdDistrito();
            int idProvincia = tbSuministro.getIdProvincia();
            Integer idProvinciaSolicitante = tbSolicitudDatosComplementariosSolicitante.getIdProvincia();
            Integer idDistritoSolicitante = tbSolicitudDatosComplementariosSolicitante.getIdDistrito();
            TbDistrito tbDistrito = servicioListas.buscarDistrito(idProvincia, idDistrito);
            TbDistrito tbDistritoSolicitante = servicioListas.buscarDistrito(idProvinciaSolicitante, idDistritoSolicitante);

            String direccionPredio = tbSuministro.getDireccionPredio() + ", " + tbDistrito.getTbProvincia().getDescripcionProvincia() + "-" + tbDistrito.getDescripcionDistrito();
            String direccionSolicitante = tbSolicitudDatosComplementariosSolicitante.getDireccion() + ", " + tbDistritoSolicitante.getTbProvincia().getDescripcionProvincia() + "-" + tbDistritoSolicitante.getDescripcionDistrito();
            String nombre = tbSolicitudDatosComplementariosSolicitante.getNombre();
            String apellidoMaterno = tbSolicitudDatosComplementariosSolicitante.getApellidoMaterno();
            String apellidoPaterno = tbSolicitudDatosComplementariosSolicitante.getApellidoPaterno();
            String codigoCatastral = Funciones.generarCodigoCatastral(tbSuministro.getIdProvincia(), tbSuministro.getIdDistrito(), tbSuministro.getIdSector(), tbSuministro.getIdManzana(), tbSuministro.getLote(), tbSuministro.getSublote());
            String nombreSolicitante = Funciones.getNombreCompleto(nombre, apellidoPaterno, apellidoMaterno);
            String codigoSolicitante = tbSolicitudDatosComplementariosSolicitante.getCodigoCliente();
            String idTipoDocumentoT = tbSolicitudDatosComplementariosSolicitante.getIdTipoDocumentoT();
            Parametro tipoDocumento = Funciones.getTipoDocumento(idTipoDocumentoT);
            TbSolicitudClienteRucEstablecimiento tbSolicitudClienteRucEstablecimiento = tbSolicitudServicio.getTbSolicitudClienteRucEstablecimiento();
            String establecimiento = null;
            if (tbSolicitudClienteRucEstablecimiento != null) {
                establecimiento = tbSolicitudClienteRucEstablecimiento.getRazonSocial();
            }

            solicitudSuministro = new SolicitudSuministro();
            solicitudSuministro.setCodigoCatastral(codigoCatastral);
            solicitudSuministro.setDireccionPredio(direccionPredio);
            solicitudSuministro.setDocumentoSolicitante(codigoSolicitante);
            solicitudSuministro.setNombreCliente(nombreTitularSuministro);
            solicitudSuministro.setNombreSolicitante(nombreSolicitante);
            solicitudSuministro.setNumInscripcion(numInscripcion);
            solicitudSuministro.setNumSolicitud(numSolicitud);
            solicitudSuministro.setTipoDocumentoSolicitante(tipoDocumento.getDescripcion());
            solicitudSuministro.setFlagRespuestaSimple(tbSolicitudServicio.getFlagRespuestaSimple());
            solicitudSuministro.setDireccionSolicitante(direccionSolicitante);
            solicitudSuministro.setIdTipoDocumentoSolicitante(tipoDocumento.getVal());
            solicitudSuministro.setEstablecimiento(establecimiento);
            solicitudSuministro.setOficioNumero(tbOficioRpta.getTbOficioRptaPK().getOficioNumero());
            verlog.debug(JSONSerializer.toJSON(solicitudSuministro).toString());

        } finally {
            Sesion.cerrarSession(s);
        }
        return solicitudSuministro;
    }

    @Override
    public void realizarCambioTitular(long numSolicitud) throws Exception {
        Session s = null;
        try {
            s = Sesion.getSesionComercial();
            Collection<TbSolicitudServiciosSolicitados> listaServiciosSolicitadoses;
            Collection<TbSolicitudDatosComplementarios> listaDatosComplementarioses;
            TbSolicitudDatosComplementarios tbsdcSol = null;
            TbSuministro tbSuministro;

            TbSolicitudServicio tbSolicitudServicioConfirmacionCambioTitular = administrarSolicitudesDAOLocal.buscarSolicitudServicio(s, numSolicitud);
            if (tbSolicitudServicioConfirmacionCambioTitular == null) {
                throw new ExceptionAdministrarSolicitudes("SOLICITUD DE SERVICIOS NO EXISTE");
            }
            TbSeguimientoSolicitudServicio tbSeguimientoSolicitudServicioCambioTitularUltimo = administrarSolicitudesDAOLocal.buscarUltimoSeguimientoSolicitudServicio(s, numSolicitud);
            if (tbSeguimientoSolicitudServicioCambioTitularUltimo == null) {
                throw new ExceptionAdministrarSolicitudes("SOLICITUD " + numSolicitud + " NO CUENTA CON SEGUIMIENTO");
            }
            if (!Parametro.IdArea_CATASTRO_COMERCIAL.compare(tbSeguimientoSolicitudServicioCambioTitularUltimo.getIdAreaSiguienteT().trim())) {
                throw new ExceptionAdministrarSolicitudes("LA SOLICITUD NO HA SIDO DERIVADA A CATASTRO COMERCIAL");
            }
            listaServiciosSolicitadoses = tbSolicitudServicioConfirmacionCambioTitular.getTbSolicitudServiciosSolicitadosCollection();
            listaDatosComplementarioses = tbSolicitudServicioConfirmacionCambioTitular.getTbSolicitudDatosComplementariosCollection();
            if (listaServiciosSolicitadoses == null || listaServiciosSolicitadoses.size() != 1) {
                throw new ExceptionAdministrarSolicitudes("SOLICITUD DE SERVICIO DEBE CONTAR CON SOLO UN SERVICIO SOLICITADO");
            }
            if (listaDatosComplementarioses == null || listaDatosComplementarioses.isEmpty()) {
                throw new ExceptionAdministrarSolicitudes("SOLICITUD DE SERVICIO NO CUENTA CON SOLICITANTE");
            }
            tbSuministro = tbSolicitudServicioConfirmacionCambioTitular.getTbSuministro();
            if (tbSuministro == null) {
                throw new ExceptionAdministrarSolicitudes("SOLICITUD DE SERVICIO DEBE PROVENIR DE UN SUMINISTRO");
            }
            List<TbSolicitudServiciosSolicitados> listaServiciosSolicitados = (List<TbSolicitudServiciosSolicitados>) listaServiciosSolicitadoses;
            TbSolicitudServiciosSolicitados tbSolicitudServicioConfirmacionCambioTitularsSolicitado = listaServiciosSolicitados.get(0);
            if (Parametro.SERVICIO_CONFIRMACION_CAMBIO_TITULAR.getInt() != tbSolicitudServicioConfirmacionCambioTitularsSolicitado.getTbSolicitudServiciosSolicitadosPK().getNumServicio()) {
                throw new ExceptionAdministrarSolicitudes("EL SERVICIO SOLICITADO DEBE SER " + Parametro.SERVICIO_CONFIRMACION_CAMBIO_TITULAR.getDescripcion());
            }
            if (tbSolicitudServicioConfirmacionCambioTitular.getFlagRespuestaSimple() == null) {
                throw new ExceptionAdministrarSolicitudes("LA SOLICITUD NO TIENE RESPUESTA");
            }
            if (!tbSolicitudServicioConfirmacionCambioTitular.getFlagRespuestaSimple()) {
                throw new ExceptionAdministrarSolicitudes(Parametro.SERVICIO_CAMBIO_TITULAR.getDescripcion() + "HA SIDO RECHAZADA");
            }
            for (TbSolicitudDatosComplementarios tbSolicitudDatosComplementarios : listaDatosComplementarioses) {
                if (Parametro.IdTipoComplementoSolicitudT_SOLICITANTE.compare(
                        tbSolicitudDatosComplementarios.getTbSolicitudDatosComplementariosPK().getIdTipoComplementoSolicitudT())) {
                    tbsdcSol = tbSolicitudDatosComplementarios;
                }
            }

            Fecha fecha = new Fecha();
            TbCliente tbCliente = new TbCliente();
            TbClientePK tbClientePK = new TbClientePK();
            TbClienteDireccion tbClienteDireccion = new TbClienteDireccion();
            tbClientePK.setIdCliente(tbsdcSol.getCodigoCliente());
            tbClientePK.setIdTipoDocumentoT(tbsdcSol.getIdTipoDocumentoT());

            tbClienteDireccion.setDireccion(tbsdcSol.getDireccion());
            tbClienteDireccion.setIdDistrito(tbsdcSol.getIdDistrito());
            tbClienteDireccion.setIdProvincia(tbsdcSol.getIdProvincia());
            tbClienteDireccion.setLote(tbsdcSol.getLote());
            tbClienteDireccion.setManzana(tbsdcSol.getManzana());
            tbClienteDireccion.setNroMunicipal(tbsdcSol.getNroMunicipal());
            tbClienteDireccion.setNumVia(tbsdcSol.getNumVia());
            tbClienteDireccion.setNumZona(tbsdcSol.getNumZona());
            tbClienteDireccion.setReferencia(tbsdcSol.getReferencia());

            tbCliente.setTbClientePK(tbClientePK);
            tbCliente.setTbClienteDireccion(tbClienteDireccion);
            tbCliente.setApellidoMaterno(tbsdcSol.getApellidoMaterno());
            tbCliente.setApellidoPaterno(tbsdcSol.getApellidoPaterno());
            tbCliente.setCelularCliente(tbsdcSol.getCelular());
            tbCliente.setNombreCliente(tbsdcSol.getNombre());
            tbCliente.setTelefonoCliente(tbsdcSol.getTelefono());
            tbCliente.setFechaRegistro(new Fecha().getDate());
            tbCliente.setIdUsuarioRegistro(servicioUsuario.getUsuario().getIdUsuario());
            tbCliente.setNombreUsuarioRegistro(servicioUsuario.getUsuario().getNombreCalculado());

            TbSuministroTitular tbSuministroTitular = new TbSuministroTitular();
            tbSuministroTitular.setFechaAlta(fecha.getDate());
            tbSuministroTitular.setTbCliente(tbCliente);
            tbSuministroTitular.setIdTipoResponsableT(Parametro.IdTipoResponsableT_PROPIETARIO.getVal());
            tbSuministroTitular.setHabilitado(true);
            tbSuministroTitular.setIdProvincia(tbClienteDireccion.getIdProvincia());
            tbSuministroTitular.setIdDistrito(tbClienteDireccion.getIdDistrito());
            tbSuministroTitular.setTbSuministro(tbSuministro);
            TbSuministroTitular tbSuministroTitularOld = administrarSuministroDAOLocal.buscarTbSuministroTitularDeSuministro(s, tbSuministro.getNumInscripcion());
            tbSuministroTitularOld.setFechaBaja(fecha.getDate());
            tbSuministroTitularOld.setHabilitado(false);

            tbSuministro.setDireccionTitularSuministro(tbClienteDireccion.getDireccion());
            tbSuministro.setNombreTitularSuministro(tbCliente.getNombreCompleto());

            /*SI SUMINISTRO A DAR DE BAJA TIENE RUC, HACER QUE SUMINISTRO NO APUNTE A ESTABLECIMIENTO DEL RUC*/
            if (Parametro.IdTipoDocumentoT_RUC.compare(tbSuministroTitularOld.getTbCliente().getTbClientePK().getIdTipoDocumentoT())) {
                tbSuministro.setTbClienteRucEstablecimiento(null);
            }

            /*SI SUMINISTRO A DAR DE ALTA (NUEVO TITULAR) TIENE RUC, HACER QUE SUMINISTRO APUNTE A ESTABLECIMIENTO DEL RUC*/
            if (Parametro.IdTipoDocumentoT_RUC.compare(tbClientePK.getIdTipoDocumentoT())) {
                TbSolicitudClienteRucEstablecimiento tbscre = tbSolicitudServicioConfirmacionCambioTitular.getTbSolicitudClienteRucEstablecimiento();
                if (tbscre != null) {
                    TbClienteRucEstablecimiento tbClienteRucEstablecimiento = new TbClienteRucEstablecimiento(tbscre.getIdCorrSolicitudClienteRucEstablecimiento());
                    tbClienteRucEstablecimiento.setRazonSocial(tbscre.getRazonSocial());
                    tbClienteRucEstablecimiento.setTbCliente(tbCliente);
                    tbSuministro.setTbClienteRucEstablecimiento(tbClienteRucEstablecimiento);
                }
            }

            /*PASAR PRECONTRATO A CONTRATO Y APUNTAR OFICIO A CONTRATO*/
            TbOficioRpta oficio = tbSolicitudServicioConfirmacionCambioTitular.getTbOficioRpta();
            TbSolicitudServicio tbSolicitudServicioCambioTitular = oficio.getTbSolicitudServicio();
            TbContratoSuministroPendiente tbContratoSuministroPendiente = null;
            TbContratoSuministro contrato = null;
            TbContratoSuministro contratoActual = tbSuministro.getTbContratoSuministro();
            Date fechaProceso = Calendar.getInstance().getTime();
            if (oficio != null) {
                if (oficio.getIdCorrNumContratoPendiente() == null) {
                    throw new ExceptionAdministrarSolicitudes("EL OFICIO DE RESPUESTA NO TIENE PRECONTRATO");
                }
                tbContratoSuministroPendiente = consultaMACDAOLocal.buscarContratoPendiente(s, oficio.getIdCorrNumContratoPendiente());
                if (tbContratoSuministroPendiente != null) {
                    contrato = new TbContratoSuministro(tbContratoSuministroPendiente.getIdCorrNumContratoPendiente());
                    contrato.setFechaInicio(tbContratoSuministroPendiente.getFechaInicio());
                    contrato.setFechaFin(tbContratoSuministroPendiente.getFechaFin());
                    contrato.setNumSolicitud(tbContratoSuministroPendiente.getNumSolicitud());
                    contrato.setNumInscripcion(tbContratoSuministroPendiente.getNumInscripcion());
                    contrato.setIdTipoServicioT(tbSuministro.getIdTipoServicioT());
                    contrato.setIdTipoDuracionContratoT(Parametro.IdDuracionContrato_PERMANENTE.getVal());
                    oficio.setTbContratoSuministro(contrato);
                    oficio.setIdCorrNumContratoPendiente(null);
                    tbSolicitudServicioCambioTitular.setFlagCambioTitularEjecutado(Boolean.TRUE); // FLAG QUE INDICA QUE EL PROCESO TERMINO
                    tbSolicitudServicioCambioTitular.setFechaCambioTitularEjecutado(fechaProceso);
                    if (contratoActual != null) {
                        contratoActual.setNumInscripcionOld(contratoActual.getNumInscripcion());
                        contratoActual.setNumInscripcion(-1L);
                    }
                    tbSuministro.setTbContratoSuministro(contrato);
                } else {
                    throw new ExceptionAdministrarSolicitudes("EL PRE-CONTRATO NUM. " + oficio.getIdCorrNumContratoPendiente() + " NO EXISTE.");
                }
            } else {
                throw new ExceptionAdministrarSolicitudes("LA SOLICITUD " + numSolicitud + " NO PROVIENE DE UN OFICIO DE RESPUESTA.");
            }
            //tbSolicitudServicioConfirmacionCambioTitular.setIdEstadoAtencionT(Parametro.IdEstadoAtencionSolicitudT_EN_ATENCION.getVal());
            administrarSuministroDAOLocal.realizarCambioTitularSuministro(s, tbSolicitudServicioConfirmacionCambioTitular, tbSuministro, tbCliente, tbSuministroTitular, tbSuministroTitularOld, contrato, tbContratoSuministroPendiente, oficio, contratoActual, tbSolicitudServicioCambioTitular);
            TbClientePK pkClienteOld = tbSuministroTitularOld.getTbCliente().getTbClientePK();
            TbClientePK pkClienteNew = tbSuministroTitular.getTbCliente().getTbClientePK();
            String descripcionEjecucionCambioTirular = "SE REALIZÓ CAMBIO DE TITULAR DE "
                    + Parametro.getTipoDocumento(pkClienteOld.getIdTipoDocumentoT()).getDescripcion()
                    + " " + pkClienteOld.getIdCliente() + " - " + tbSuministroTitularOld.getTbCliente().getNombreCompleto()
                    + " A " + Parametro.getTipoDocumento(pkClienteNew.getIdTipoDocumentoT()).getDescripcion()
                    + " " + pkClienteNew.getIdCliente() + " - " + tbSuministroTitular.getTbCliente().getNombreCompleto()
                    + " CON SOLICITUD DE CONFIRMACION Nro " + numSolicitud
                    + ". POR USUARIO " + servicioUsuario.getDniUsuario() + " - " + servicioUsuario.getUsuarioLogueado();

            agregarSeguimientoEjecutarCambioTitular(s, tbSolicitudServicioConfirmacionCambioTitular, tbSeguimientoSolicitudServicioCambioTitularUltimo, descripcionEjecucionCambioTirular, fechaProceso);
            registrarComportamientoComercialEjecutarCambioTitular(s, tbSuministro, descripcionEjecucionCambioTirular, tbSolicitudServicioCambioTitular.getNumSolicitud(), fechaProceso);
        } finally {
            Sesion.cerrarSession(s);
        }
    }

    @Override
    public TbSuministroTitular buscarTbSuministroTitularDeSuministro(long numInscripcion) throws RuntimeException {
        TbSuministroTitular tbSuministroTitular = null;
        Session s = null;
        try {
            s = Sesion.getSesionComercial();
            tbSuministroTitular = administrarSuministroDAOLocal.buscarTbSuministroTitularDeSuministro(s, numInscripcion);
        } finally {
            Sesion.cerrarSession(s);
        }
        return tbSuministroTitular;
    }

    @Override
    public List<TbCategoria> obtenerCategoriasDelSuministro(TbSuministro tbSuministro) {
        List<TbCategoria> listaCategorias = null;
        HashSet<TbCategoria> lista = new HashSet<TbCategoria>(0);
        if (tbSuministro != null) {
            Collection<TbUnidadUso> tbUnidadUsoCollection = tbSuministro.getTbUnidadUsoCollection();
            for (TbUnidadUso tbUnidadUso : tbUnidadUsoCollection) {
                if (tbUnidadUso.getVigente()) {
                    lista.add(tbUnidadUso.getTbCategoria());
                }
            }
            listaCategorias = new ArrayList<TbCategoria>(lista);
            Collections.sort(listaCategorias, new Comparator<TbCategoria>() {
                @Override
                public int compare(TbCategoria o1, TbCategoria o2) {
                    return (int) (o1.getIdCorrCategoria() - o2.getIdCorrCategoria());
                }
            });
        }
        return listaCategorias;
    }

    @Override
    public List<TbCategoria> obtenerCategoriaDelSuministro(long numInscripcion) throws Exception {
        Session s = null;
        List<TbCategoria> listaCategorias = new ArrayList<TbCategoria>(1);

        try {
            s = Sesion.getSesionComercial();
            TbSuministro tbSuministro = administrarSuministroDAOLocal.buscarSuministro(s, numInscripcion);
            listaCategorias = obtenerCategoriasDelSuministro(tbSuministro);
        } catch (Exception e) {
            verlog.warn(e.toString(), e);
            throw e;
        } finally {
            Sesion.cerrarSession(s);
        }
        return listaCategorias;
    }

    @Override
    public Map<Long, Map> guardarInspeccionDesagueIndustrial(TbDesagueIndustrialInspeccion tbDesagueIndustrialInspeccion, TbDesagueIndustrialInspeccionAnexo02 tbDesagueIndustrialInspeccionAnexo02, TbConexionDesague obj_toconexdesa) throws Exception {
        Session s = null;
        Map<Long, Map> mapa = new HashMap<Long, Map>();
        Map<TO_Factor_ajuste, String> mapaFactor = new HashMap<TO_Factor_ajuste, String>();
        String mensaje = "";
        Transaction tx = null;
        try {
            s = Sesion.getSesionComercial();
            tx = s.beginTransaction();
            tx.begin();
            TO_Factor_ajuste tO_Factor_ajuste = calcularFactorAjuste(s, tbDesagueIndustrialInspeccion);
            BigDecimal factorAjusteTotal = tO_Factor_ajuste.getFactorAjusteTotal();
            BigDecimal factorAjusteDbo = tO_Factor_ajuste.getFactorAjusteDbo();
            BigDecimal factorAjusteDqo = tO_Factor_ajuste.getFactorAjusteDqo();
            BigDecimal factorAjusteSst = tO_Factor_ajuste.getFactorAjusteSst();
            BigDecimal factorAjusteAyg = tO_Factor_ajuste.getFactorAjusteAyg();
//            verlog.info("factorAjusteTotal: " + factorAjusteTotal);
            tbDesagueIndustrialInspeccion.setFactorAjusteInspeccion(factorAjusteTotal);
            tbDesagueIndustrialInspeccion.setFactorAjusteDbo(factorAjusteDbo);
            tbDesagueIndustrialInspeccion.setFactorAjusteDqo(factorAjusteDqo);
            tbDesagueIndustrialInspeccion.setFactorAjusteSst(factorAjusteSst);
            tbDesagueIndustrialInspeccion.setFactorAjusteAyg(factorAjusteAyg);
            if (factorAjusteTotal.compareTo(new BigDecimal("0.00")) > 0) {
                tbDesagueIndustrialInspeccion.setIdEstadoDesagueIndustrialInspeccionT(Parametro.IdEstadoDesagueIndustrialInspeccionT_PENDIENTE.getVal());
                mensaje = "PARA LA PROXIMA FACTURACION SE COBRARA DESAGUE INDUSTRIAL";
            } else {
                tbDesagueIndustrialInspeccion.setIdEstadoDesagueIndustrialInspeccionT(Parametro.IdEstadoDesagueIndustrialInspeccionT_NOAFECTOAFACTURACION.getVal());
            }
            if (tbDesagueIndustrialInspeccion.getIdCorrDesagueIndustrialInspeccion() == null) {//null es nuevo registro
                List<TbDesagueIndustrialInspeccion> lTbDesIndInsp = administrarConexionDAOLocal.obtenerTbDesagueIndustrialXNumInscripcion(s, tbDesagueIndustrialInspeccion.getNumInscripcion());
                if (lTbDesIndInsp != null) {
                    for (TbDesagueIndustrialInspeccion tbDesaIndInsp : lTbDesIndInsp) {
                        if (!tbDesaIndInsp.getIdEstadoDesagueIndustrialInspeccionT().equals(Parametro.IdEstadoDesagueIndustrialInspeccionT_TERMINADA.getVal())) {
                            tbDesaIndInsp.setIdEstadoDesagueIndustrialInspeccionT(Parametro.IdEstadoDesagueIndustrialInspeccionT_TERMINADA.getVal());
                            s.update(tbDesaIndInsp);
                        }
                    }
                }
            }
            s.saveOrUpdate(tbDesagueIndustrialInspeccion);
            s.flush();
            tbDesagueIndustrialInspeccionAnexo02.setIdCorrDesagueIndustrialInspeccion(tbDesagueIndustrialInspeccion.getIdCorrDesagueIndustrialInspeccion());
            s.saveOrUpdate(tbDesagueIndustrialInspeccionAnexo02);
            s.saveOrUpdate(obj_toconexdesa);
            s.flush();
            mapaFactor.put(tO_Factor_ajuste, mensaje);
            mapa.put(tbDesagueIndustrialInspeccion.getIdCorrDesagueIndustrialInspeccion(), mapaFactor);
            tx.commit();
        } catch (Exception e) {
            if (tx != null) {
                tx.rollback();
            }
            throw e;
        } finally {
            Sesion.cerrarSession(s);
        }
        return mapa;
    }

    private TO_Factor_ajuste calcularFactorAjuste(Session s, TbDesagueIndustrialInspeccion desagueIndustrialInspeccion) throws Exception {
        List<TbDesagueIndustrialRangos> listaRangosDesagueIndustrial = null;
        Boolean isDbo, isDqo, isSst, isAyg;
        BigDecimal suma_factor = new BigDecimal("0.00");
        BigDecimal factorAjusteDbo = new BigDecimal("0.00");
        BigDecimal factorAjusteDqo = new BigDecimal("0.00");
        BigDecimal factorAjusteSst = new BigDecimal("0.00");
        BigDecimal factorAjusteAyg = new BigDecimal("0.00");
        listaRangosDesagueIndustrial = s.getNamedQuery("TbDesagueIndustrialRangos.findAll").list();
        TO_Factor_ajuste tO_Factor_ajuste = new TO_Factor_ajuste();
        if (listaRangosDesagueIndustrial != null && !listaRangosDesagueIndustrial.isEmpty()) {
            for (TbDesagueIndustrialRangos temp : listaRangosDesagueIndustrial) {
                isDbo = Boolean.FALSE;
                isDqo = Boolean.FALSE;
                isSst = Boolean.FALSE;
                isAyg = Boolean.FALSE;
                BigDecimal cantidad = new BigDecimal("0.00");
                Long idCorrDesagueIndustrial = temp.getTbDesagueIndustrial().getIdCorrDesagueIndustrial();
                switch (idCorrDesagueIndustrial.intValue()) {
                    case 1:
                        cantidad = desagueIndustrialInspeccion.getDbo();
                        isDbo = Boolean.TRUE;
                        break;
                    case 2:
                        cantidad = desagueIndustrialInspeccion.getDqo();
                        isDqo = Boolean.TRUE;
                        break;
                    case 3:
                        cantidad = desagueIndustrialInspeccion.getSst();
                        isSst = Boolean.TRUE;
                        break;
                    case 4:
                        cantidad = desagueIndustrialInspeccion.getAyg();
                        isAyg = Boolean.TRUE;
                        break;
                }
                if (cantidad.compareTo(temp.getRangoMin()) >= 0 && cantidad.compareTo(temp.getRangoMax()) <= 0) {
                    suma_factor = suma_factor.add(temp.getFactorAjuste());
                    if (isDbo) {
                        factorAjusteDbo = factorAjusteDbo.add(temp.getFactorAjuste());
                    }
                    if (isDqo) {
                        factorAjusteDqo = factorAjusteDqo.add(temp.getFactorAjuste());
                    }
                    if (isSst) {
                        factorAjusteSst = factorAjusteSst.add(temp.getFactorAjuste());
                    }
                    if (isAyg) {
                        factorAjusteAyg = factorAjusteAyg.add(temp.getFactorAjuste());
                    }
                }
            }
        }
        tO_Factor_ajuste.setFactorAjusteDbo(factorAjusteDbo);
        tO_Factor_ajuste.setFactorAjusteDqo(factorAjusteDqo);
        tO_Factor_ajuste.setFactorAjusteSst(factorAjusteSst);
        tO_Factor_ajuste.setFactorAjusteAyg(factorAjusteAyg);
        tO_Factor_ajuste.setFactorAjusteTotal(suma_factor);
        return tO_Factor_ajuste;
    }

    @Override
    public TbDesagueIndustrialInspeccion buscarInspeccionDesagueIndustrialxSuministro(Long num_inscripcion) throws Exception {
        Session s = null;
        TbDesagueIndustrialInspeccion desagueIndustrialInspeccion;
        try {
            s = Sesion.getSesionComercial();
            desagueIndustrialInspeccion = (TbDesagueIndustrialInspeccion) s.createQuery("from TbDesagueIndustrialInspeccion as o where o.numInscripcion=? order by o.fechaRegistro desc limit 1").setLong(0, num_inscripcion).setMaxResults(1).uniqueResult();

        } catch (Exception e) {
            throw e;
        } finally {
            Sesion.cerrarSession(s);
        }
        return desagueIndustrialInspeccion;
    }

    @Override
    public List<TbDesagueIndustrialInspeccion> buscarInspeccionesDesagueIndustrialxSuministro(Long num_inscripcion) throws Exception {
        Session s = null;
        List<TbDesagueIndustrialInspeccion> desagueIndustrialInspecciones;
        try {
            s = Sesion.getSesionComercial();
            desagueIndustrialInspecciones = administrarConexionDAOLocal.obtenerTbDesagueIndustrialXNumInscripcion(s, num_inscripcion);
        } catch (Exception e) {
            throw e;
        } finally {
            Sesion.cerrarSession(s);
        }
        return desagueIndustrialInspecciones;
    }

    @Override
    public TO_Cliente buscarSuministroTitular(Long numInscripcion) throws Exception {
        Session s = null;
        TO_Cliente cliente = null;
        try {
            s = Sesion.getSesionComercial();
//            TbSuministroTitular tbSuministroTitular = administrarSuministroDAOLocal.buscarTbSuministroTitularDeSuministro(s, numInscripcion);
            TbSuministro tbSuministro = administrarSuministroDAOLocal.buscarSuministro_L(s, numInscripcion);
            verificarSuministro(tbSuministro);
           // servicioUsuario.verificarUsuarioProvDist(tbSuministro.getIdProvincia(), tbSuministro.getIdDistrito());
            TbCliente tbCliente = administrarSuministroDAOLocal.buscarPropietario(s, numInscripcion);
            if (tbCliente == null) throw new ExceptionComercial("NO SE ENCUENTRA PROPIETARIO DEL SUMINISTRO");
            TbClienteDireccion tbClienteDireccion = tbCliente.getTbClienteDireccion();
            if (tbClienteDireccion == null) throw new ExceptionComercial("NO SE ENCUENTRA DIRECCION DEL PROPIETARIO DEL SUMINISTRO");
            TableBeanBinding_SuministroDireccion tbbcd=administrarSuministroDAOLocal.buscarTableBeanBinding_SuministroDireccion(s, numInscripcion);
           // TableBeanBinding_ClienteDireccion tbbcd = administrarSuministroDAOLocal.buscarTableBeanBinding_ClienteDireccion(s, tbClienteDireccion.getIdDireccionCliente());
            cliente = new TO_Cliente(tbCliente);
            /*Para mostrar en registrar problema*/
            cliente.setIdProvincia(tbSuministro.getIdProvincia());
            cliente.setDescripcionProvincia(servicioUsuario.getDescripcionProvincia(tbSuministro.getIdProvincia()));
            cliente.setIdDistrito(tbSuministro.getIdDistrito());
            cliente.setDescripcionDistrito(servicioUsuario.getDescripcionDistrito(tbSuministro.getIdProvincia(), tbSuministro.getIdDistrito()));
            TO_Direccion tod = new TO_Direccion(tbbcd);
//            cliente = new TO_Cliente(tbCliente,tbClienteDireccion);
            cliente.setTo_ClienteDireccion(tod);

        } catch (Exception e) {
            e.printStackTrace();
            throw e;
        } finally {
            Sesion.cerrarSession(s);
        }
        return cliente;
    }
    
    @Override
    public TO_Cliente buscarSuministroTitularService(Long numInscripcion) throws Exception {
        Session s = null;
        TO_Cliente cliente = null;
        try {
            s = Sesion.getSesionComercial();
//            TbSuministroTitular tbSuministroTitular = administrarSuministroDAOLocal.buscarTbSuministroTitularDeSuministro(s, numInscripcion);
            TbSuministro tbSuministro = administrarSuministroDAOLocal.buscarSuministro_L(s, numInscripcion);
            verificarSuministro(tbSuministro);
            TbCliente tbCliente = administrarSuministroDAOLocal.buscarPropietario(s, numInscripcion);
            if (tbCliente == null) {  //juan cornejo talara a negritos
                throw new ExceptionComercial("NO SE ENCUENTRA TITULAR DEL SUMINISTRO");
            }
            TbClienteDireccion tbClienteDireccion = tbCliente.getTbClienteDireccion();
            if (tbClienteDireccion == null) {
                throw new ExceptionComercial("NO SE ENCUENTRA DIRECCION DEL PROPIETARIO DEL SUMINISTRO");
            }
            TableBeanBinding_ClienteDireccion tbbcd = administrarSuministroDAOLocal.buscarTableBeanBinding_ClienteDireccion(s, tbClienteDireccion.getIdDireccionCliente());
            cliente = new TO_Cliente(tbCliente);
            /*Para mostrar en registrar problema*/
            cliente.setIdProvincia(tbSuministro.getIdProvincia());
            cliente.setDescripcionProvincia(servicioUsuario.getDescripcionProvincia(tbSuministro.getIdProvincia()));
            cliente.setIdDistrito(tbSuministro.getIdDistrito());
            cliente.setDescripcionDistrito(servicioUsuario.getDescripcionDistrito(tbSuministro.getIdProvincia(), tbSuministro.getIdDistrito()));
            TO_Direccion tod = new TO_Direccion(tbbcd);
//            cliente = new TO_Cliente(tbCliente,tbClienteDireccion);
            cliente.setTo_ClienteDireccion(tod);

        } catch (Exception e) {
            e.printStackTrace();
            throw e;
        } finally {
            Sesion.cerrarSession(s);
        }
        return cliente;
    }

    @Override
    public TbDesagueIndustrialInspeccion buscarInspeccionDesagueIndustrial(Long id) throws Exception {
        Session s = null;
        TbDesagueIndustrialInspeccion desagueIndustrialInspeccion;
        try {
            s = Sesion.getSesionComercial();
            desagueIndustrialInspeccion = (TbDesagueIndustrialInspeccion) s.get(TbDesagueIndustrialInspeccion.class, id);

        } catch (Exception e) {
            throw e;
        } finally {
            Sesion.cerrarSession(s);
        }
        return desagueIndustrialInspeccion;
    }

    public void verificarRecibosFacturacion(Session s, Long numInscripcion) {
        List<TbReciboFacturacion> recibosFacturacion = administrarPagosLocal.buscarReciboFacturacion(s, numInscripcion);
        String mensaje = "";
        if (!recibosFacturacion.isEmpty()) {
            for (TbReciboFacturacion tbReciboFacturacion : recibosFacturacion) {
                //verlog.debug("recbibo de facturacion: "+tbReciboFacturacion.getIdCorrRecfac());
                if (tbReciboFacturacion.getFlagJudicial()) {
                    mensaje = "CLIENTE TIENE RECIBO EN PROCESO JUDICIAL, Nro DE RECIBO: " + tbReciboFacturacion.getReccolSerie() + "-" + tbReciboFacturacion.getReccolCodigo() + "-" + tbReciboFacturacion.getReccolVerificacion();
                }
                if (tbReciboFacturacion.getIdEstadoReciboT() == Parametro.IdEstadoPagoRF_RECLAMO.getInt()) {
                    List<TbReclamoDetalleRecibos> trdrs = (List<TbReclamoDetalleRecibos>) tbReciboFacturacion.getTbReclamoDetalleRecibosCollection();
                    if (trdrs.isEmpty()) {
                        mensaje = "CLIENTE TIENE RECIBOS EN RECLAMO PENDIENTE";
                    } else {
                        mensaje = "CLIENTE TIENE UN RECIBO EN RECLAMO PENDIENTE, Nro DE RECLAMO: " + trdrs.get(0).getTbReclamo().getIdCorrReclamo();
                    }
                }
                if (tbReciboFacturacion.getFlagEnConvenio()) {
                    if (tbReciboFacturacion.getIdEstadoReciboT() == Parametro.IdEstadoPagoRF_PAGO_PARCIAL_CONVENIO.getInt() || tbReciboFacturacion.getIdEstadoReciboT() == Parametro.IdEstadoPagoRF_PENDIENTE_CONVENIO.getInt()) {
                        mensaje = "CLIENTE TIENE RECIBOS EN CONVENIO";
                    }
                }
//                if (mensaje.isEmpty() && tbReciboFacturacion.getIdEstadoReciboT() != Parametro.IdEstadoPagoRF_CANCELADO.getInt()) {
//
//                    torfs.add(Utiles_Convert_Entidad_TO.convierteTbReciboFacturacionATO(tbReciboFacturacion));
//                }
            }
            verlog.debug("mensaje: " + mensaje);
            if (!mensaje.isEmpty()) {
                verlog.debug("ExceptionAdministrarSuministro");
                throw new ExceptionAdministrarSuministro(mensaje);
            }
        }
    }

    @Override
    public List<med_TableBeanBinding_HistoricoConsumoPeriodo> obtenerHistoricoConsumoPorSuministro(Long numInscripcion) throws RuntimeException {
        Session s = null;
        List<med_TableBeanBinding_HistoricoConsumoPeriodo> listHistoricoConsumo = null;
        try {
            s = Sesion.getSesionComercial();
            Suministro suministro = administrarSuministroDAOLocal.buscarSuministroL(s, numInscripcion);
            if (suministro == null) {
                throw new ExceptionAdministrarSuministro("SUMINISTRO NO EXISTE");
            }
            listHistoricoConsumo = administrarSuministroDAOLocal.obtenerHistoricoConsumoPorSuministro(s, numInscripcion);
        } finally {
            Sesion.cerrarSession(s);
        }
        return listHistoricoConsumo;
    }

    @Override
    public TO_SuministroHeader buscarSuministroEmitirInspeccionVMA(Long numInscripcion) throws RuntimeException {
        Session s = null;
        TO_SuministroHeader toSuministro = null;
        try {
            s = Sesion.getSesionComercial();
            TbSuministro tbSuministro = administrarSuministroDAOLocal.buscarSuministro(s, numInscripcion);
            verificarSuministroTieneDesagueIndustrial(tbSuministro);
            toSuministro = Utiles_Convert_Entidad_TO.convierteSuministroHeaderATO(tbSuministro);
        } finally {
            Sesion.cerrarSession(s);
        }
        return toSuministro;
    }

    private TO_Direccion getTODireccionPredio(TbSuministro tbSuministro) {
        TO_Direccion direccion = new TO_Direccion();
        TbPredioDireccion tbPredioDireccion = tbSuministro.getTbPredio().getTbPredioDireccion();
        List<TbObjetoTipo> listaTipoZona = servicioListas.getListaTipoZonas();
        List<TbObjetoTipo> listaTipoVia = servicioListas.getListaTipoVia();
        TbObjetoTipo obtenerTbObjetoTipoZona = ServicioListas.obtenerTbObjetoTipo(listaTipoZona, tbPredioDireccion.getTbZona().getIdTipoZonaT());
        TbObjetoTipo obtenerTbObjetoTipoVia = ServicioListas.obtenerTbObjetoTipo(listaTipoVia, tbPredioDireccion.getTbVia().getIdTipoViaT());

        direccion.setIdProvincia(tbPredioDireccion.getIdProvincia());
        direccion.setIdDistrito(tbPredioDireccion.getIdDistrito());
        direccion.setNumZona(tbPredioDireccion.getTbZona().getNumZona());
        direccion.setNumVia(tbPredioDireccion.getTbVia().getNumVia());
        direccion.setLote(tbPredioDireccion.getLote());
        direccion.setManzana(tbPredioDireccion.getManzana());
        direccion.setNumero(tbPredioDireccion.getNumero());
        direccion.setPiso(tbPredioDireccion.getPiso());
        direccion.setReferencia(tbPredioDireccion.getReferencia());
        direccion.setDescZona(tbPredioDireccion.getTbZona().getDescripcionZona());
        direccion.setDescVia(tbPredioDireccion.getTbVia().getDescripcionVia());
        direccion.setTipoZona(obtenerTbObjetoTipoZona.getAbreviatura());// no ira el id del obj tipo, se debe mostrar la abrv en vista
        direccion.setTipoVia(obtenerTbObjetoTipoVia.getAbreviatura());// no ira el id del obj tipo, se debe mostrar la abrv en vista        
        //direccion.setTipoZona(tbPredioDireccion.getTbZona().getIdTipoZonaT());
        //direccion.setTipoVia(tbPredioDireccion.getTbVia().getIdTipoViaT());        
        direccion.setDepartamento(tbPredioDireccion.getNroDepartamento());
        direccion.setDescDistrito(tbPredioDireccion.getTbVia().getTbDistrito().getDescripcionDistrito());
        direccion.setDescProvincia(tbPredioDireccion.getTbVia().getTbDistrito().getTbProvincia().getDescripcionProvincia());
        direccion.setDireccionCompleta(tbSuministro.getTbPredio().getDireccionPredioConjunta());
        verlog.debug("direccion: " + direccion.toString());
        return direccion;
    }

    private TO_Direccion getTODireccionTitular(TbSuministroTitular tbSuministroTitular) {

        TO_Direccion direccionTitular = new TO_Direccion();

        TbCliente tbCliente = tbSuministroTitular.getTbCliente();
        TbClienteDireccion tbClienteDireccion = tbCliente.getTbClienteDireccion();

        TbZona zona = listas.obtenerZona(tbClienteDireccion.getNumZona());
        TbVia via = listas.obtenerVia(tbClienteDireccion.getNumVia());

        TbProvincia provincia = listas.obtenerProvincia(tbClienteDireccion.getIdProvincia());
        TbDistrito distrito = listas.obtenerDistrito(tbClienteDireccion.getIdProvincia(), tbClienteDireccion.getIdDistrito());

        List<TbObjetoTipo> listaTipoZona = servicioListas.getListaTipoZonas();
        List<TbObjetoTipo> listaTipoVia = servicioListas.getListaTipoVia();
        TbObjetoTipo obtenerTbObjetoTipoZona = ServicioListas.obtenerTbObjetoTipo(listaTipoZona, zona.getIdTipoZonaT());
        TbObjetoTipo obtenerTbObjetoTipoVia = ServicioListas.obtenerTbObjetoTipo(listaTipoVia, via.getIdTipoViaT());

        direccionTitular.setIdProvincia(tbClienteDireccion.getIdProvincia());
        direccionTitular.setIdDistrito(tbClienteDireccion.getIdDistrito());
        direccionTitular.setNumZona(zona.getNumZona());
        direccionTitular.setNumVia(via.getNumVia());
        direccionTitular.setLote(tbClienteDireccion.getLote());
        direccionTitular.setManzana(tbClienteDireccion.getManzana());
        direccionTitular.setNumero(tbClienteDireccion.getNroMunicipal());
        direccionTitular.setReferencia(tbClienteDireccion.getReferencia());
        direccionTitular.setDescZona(zona.getDescripcionZona());
        direccionTitular.setDescVia(via.getDescripcionVia());
        direccionTitular.setTipoZona(obtenerTbObjetoTipoZona.getAbreviatura());// no ira el id del obj tipo, se debe mostrar la abrv en vista
        direccionTitular.setTipoVia(obtenerTbObjetoTipoVia.getAbreviatura());// no ira el id del obj tipo, se debe mostrar la abrv en vista        
        //direccionTitular.setTipoZona(zona.getIdTipoZonaT());
        //direccionTitular.setTipoVia(via.getIdTipoViaT());        
        direccionTitular.setDepartamento(tbClienteDireccion.getNroDepartamento());
        direccionTitular.setDescProvincia(provincia.getDescripcionProvincia());
        direccionTitular.setDescDistrito(distrito.getDescripcionDistrito());
        direccionTitular.setDireccionCompleta(tbClienteDireccion.getDireccion());
        return direccionTitular;
    }

    @Override
    public TO_DatosSuministro buscarDatosSuministro(Long numInscripcion) throws Exception {
        TO_DatosSuministro tods = new TO_DatosSuministro();
        Session s = null;

        try {
            s = Sesion.getSesionComercial();
            TbSuministro tbSuministro = administrarSuministroDAOLocal.buscarSuministro_E(s, numInscripcion);
            verificarSuministro(tbSuministro);
            servicioUsuario.verificarUsuarioProvDist(tbSuministro.getIdProvincia(), tbSuministro.getIdDistrito());

            Collection<TbSuministroTitular> tbSuministroTitularCollection = this.administrarSuministroDAOLocal.findSumiTitularByNumInscripcion(s, numInscripcion);
            TbSuministroTitular tbSuministroTitular = null;
            for (TbSuministroTitular tbst : tbSuministroTitularCollection) {
                if (tbst.getHabilitado()) {
                    if (Parametro.IdTipoResponsableT_PROPIETARIO.compare(tbst.getIdTipoResponsableT())) {
                        tbSuministroTitular = tbst;
                        break;
                    }
                }
            }

            TO_Direccion direccionPredio = getTODireccionPredio(tbSuministro);
            TO_Direccion direccionTitular = getTODireccionTitular(tbSuministroTitular);
            TbCliente tbCliente = tbSuministroTitular.getTbCliente();

            TO_Cliente tO_Cliente = new TO_Cliente(tbCliente);

            tods.setDireccionPredio(direccionPredio);
            tods.setDireccionTitular(direccionTitular);
            tods.setTitular(tO_Cliente);
            tods.setNumInscripcion(numInscripcion);
            if (tbSuministro.getTbClienteRucEstablecimiento() != null) {
                tods.setDescripcionEstablecimientoCliente(tbSuministro.getTbClienteRucEstablecimiento().getRazonSocial());
            }
            tods.setIdMedidor(administrarSuministroDAOLocal.buscarMedidorAsignado(s, numInscripcion));
        } finally {
            Sesion.cerrarSession(s);
        }
        return tods;
    }

    @Override
    public TO_SuministroCorte obtenerTOSuministroCorte(Session s, TbSuministro tbSuministro) throws Exception {
        TO_SuministroCorte toSuministroCorte = new TO_SuministroCorte();
        TbProgramaCorteDetalle tbProgramaCorteDetalle = tbProgramaCorteDetalleFacadeLocal.obtenerUltimoProgramaCorteSuministro(s, tbSuministro);
        if (tbProgramaCorteDetalle != null && tbProgramaCorteDetalle.getMesesDeuda() > 0) {
            Date fechaEjecucion = tbProgramaCorteDetalle.getFechaEjecucion();
            CargosSuministro cargoCorte = tbProgramaCorteDetalle.getIdCorrCargosSuministro() != null ? consultaMACDAOLocal.buscarCargoDeProgramaCorte(s, tbProgramaCorteDetalle.getIdCorrCargosSuministro()) : null;
            toSuministroCorte.setCorteEjecutado(fechaEjecucion != null);
            toSuministroCorte.setFechaCorteEjecucion(fechaEjecucion == null ? "---" : new Fecha(fechaEjecucion).getFecha());
            toSuministroCorte.setNumInscripcion(tbSuministro.getNumInscripcion());
            toSuministroCorte.setProgramadoACorte(Boolean.TRUE);
            toSuministroCorte.setSolicitudReapertura(tbProgramaCorteDetalle.getFlagRegularizar());
            toSuministroCorte.setCargoCorteFacturado(cargoCorte != null ? !Parametro.IdEstadoCargoSuministro_POR_FACTURAR.compare(cargoCorte.getIdEstadoCargoT()) : Boolean.FALSE);
            toSuministroCorte.setCorteDrastico(tbProgramaCorteDetalle.getTbProgramaCorte().getCorteDrastico());
        } else {
            toSuministroCorte.setProgramadoACorte(Boolean.FALSE);
        }
        return toSuministroCorte;
    }

    @Override
    public DataUsuariosEmpresa buscarUsuarioEmpresaByNumSuministro(Long numSuministro) throws Exception {
        DataUsuariosEmpresa dataUsuariosEmpresa = null;
        Session s = null;
        try {
            s = Sesion.getSesionComercial();
            dataUsuariosEmpresa = (DataUsuariosEmpresa) s.getNamedQuery("DataUsuariosEmpresa.getDataUsuariosEmpresabySuministro")
                    .setLong(0, numSuministro)
                    .uniqueResult();
        } finally {
            Sesion.cerrarSession(s);
        }
        return dataUsuariosEmpresa;
    }

    @Override
    public List<DataUsuariosEmpresa> buscarUsuarioEmpresaByCodCatrastral(int idProvincia, int idDistrito, int idSector, int idManzana, int lote, int sublote) throws Exception {
        List<DataUsuariosEmpresa> listaDataUsuariosEmpresa = null;
        Session s = null;
        try {
            s = Sesion.getSesionComercial();
            listaDataUsuariosEmpresa = s.getNamedQuery("DataUsuariosEmpresa.getDataUsuariosEmpresabyCodCatastral")
                    .setInteger(0, idProvincia)
                    .setInteger(1, idDistrito)
                    .setInteger(2, idSector)
                    .setInteger(3, idManzana)
                    .setInteger(4, lote)
                    .setInteger(5, sublote)
                    .list();
        } finally {
            Sesion.cerrarSession(s);
        }
        return listaDataUsuariosEmpresa;
    }

    @Override
    public Long registrarNotificacionRecuperoUsuario(TbRecuperoDirecto tbRecuperoDirecto, List<TbRecuperoDirectoHecho> listaTbRecuperoDirectoHecho) throws Exception {
        Long idCorrRecuperoDirecto = null;
        Session s = null;
        Transaction tx = null;
        try {
            s = Sesion.getSesionComercial();
            tx = s.beginTransaction();
            tx.begin();
            s.save(tbRecuperoDirecto);
            for (TbRecuperoDirectoHecho tbRecuperoDirectoHecho : listaTbRecuperoDirectoHecho) {
                s.save(tbRecuperoDirectoHecho);
            }
            s.flush();
            tx.commit();
            idCorrRecuperoDirecto = tbRecuperoDirecto.getIdCorrRecuperoDirecto();
        } catch (Exception e) {
            if (tx != null) {
                tx.rollback();
            }
            throw e;
        } finally {
            Sesion.cerrarSession(s);
        }
        return idCorrRecuperoDirecto;
    }

    @Override
    public TbRecuperoDirecto obtenerRecuperoDirectoById(Long idCorrRecuperoDirecto) throws Exception {
        TbRecuperoDirecto tbRecuperoDirecto = null;
        Session s = null;
        try {
            s = Sesion.getSesionComercial();
            tbRecuperoDirecto = (TbRecuperoDirecto) s.getNamedQuery("TbRecuperoDirecto.findByIdCorrRecuperoDirecto")
                    .setLong("idCorrRecuperoDirecto", idCorrRecuperoDirecto)
                    .uniqueResult();
        } finally {
            Sesion.cerrarSession(s);
        }
        return tbRecuperoDirecto;
    }

    @Override
    public void guardarRecuperoDesIndNoFacturado(Long numInscripcion, BigDecimal montoRecupero) throws Exception {
        Session s = null;
        Transaction tx = null;
        try {
            s = Sesion.getSesionComercial();
            TbSuministro tbSuministro = administrarSuministroDAOLocal.buscarSuministro(s, numInscripcion);
            verificarSuministroTieneDesagueIndustrial(tbSuministro);
            if (montoRecupero.compareTo(BigDecimal.ZERO) < 1) {
                throw new ExceptionAdministrarSuministro("EL MONTO A CARGAR COMO RECUPERO DEBE SER MAYOR A CERO");
            }
            TbServicio tbServicio = (TbServicio) s.getNamedQuery("TbServicio.findByNumServicio").setLong("numServicio", Parametro.SERVICIO_RecuperoExcesoConcentracionVMANoFacturado.getInt()).uniqueResult();
            if (tbServicio != null) {
                Fecha now = new Fecha();
                tx = s.beginTransaction();
                tx.begin();
                registrarCargoSuministroRecupero(s, now.getAnio(), now.getMes() + 1, tbServicio, tbSuministro, montoRecupero);
                tx.commit();
            } else {
                throw new ExceptionAdministrarSuministro("NO EXISTE EL SERVICIO " + Parametro.SERVICIO_RecuperoExcesoConcentracionVMANoFacturado.getDescripcion() + " PARA GENERAR DICHO CARGO");
            }
        } catch (Exception e) {
            if (tx != null) {
                tx.rollback();
            }
            throw e;
        } finally {
            Sesion.cerrarSession(s);
        }
    }

    @Override
    public TO_SuministroGrupo verificaSuministroParaProgramaCorteLevantamiento(Long nunInscripcion, Integer codTipoAccion) throws ExceptionUsuario, ExceptionAdministrarSuministro, Exception {
        Session s = null;
        TO_SuministroGrupo suministroGrupo = new TO_SuministroGrupo();
        try {
            s = Sesion.getSesionComercial();
            TbSuministro suministro = administrarSuministroDAOLocal.buscarSuministroL(s, nunInscripcion);
            boolean situacionConAguaActiva = Boolean.FALSE;
            boolean situacionConDesagueActiva = Boolean.FALSE;
            boolean corteDrastico = Boolean.FALSE;
            boolean existeProgramaCortes = Boolean.FALSE;
            boolean existeProgramaLevantamiento = Boolean.FALSE;
            TbConexionAgua tbConexionAgua = null;
            verificarSuministro(suministro);
            suministroGrupo.setNumInscripcion(nunInscripcion);
            suministroGrupo.setNombre(suministro.getNombreTitularSuministro());
            servicioUsuario.verificarUsuarioProvDist(suministro.getIdProvincia(), suministro.getIdDistrito());
            TbPeriodo tbPeriodo = administrarPadronLecturasDAOLocal.buscarPeriodoActual(s);
            Parametro paramAccion = Parametro.getTipoAccionCorteReaperturaLevantamiento(codTipoAccion.toString());
            switch (paramAccion) {
                case IdTipoAccion_LevantamientoConexionAgua:
                case IdTipoAccion_LevantamientoConexionAguaVMA:
                    tbConexionAgua = (TbConexionAgua) s.getNamedQuery("TbConexionAgua.findByNumInscripcion")
                            .setLong("numInscripcion", suministro.getNumInscripcion())
                            .uniqueResult();
                    if (tbConexionAgua == null) {
                        throw new ExceptionAdministrarSuministro("SUMINISTRO NO TIENE CONEXIÓN DE AGUA");
                    } else {
                        String idDiametro = tbConexionAgua.getIdDiametroConaguaT();
                        if (!(idDiametro.equals(Parametro.idDiametroCoagua_MEDIA_PULGADA.getVal())
                                || idDiametro.equals(Parametro.idDiametroCoagua_TRES_CUARTOS_PULGADA.getVal())
                                || idDiametro.equals(Parametro.idDiametroCoagua_UNA_PULGADA.getVal())
//                                || idDiametro.equals(Parametro.idDiametroCoagua_UNA_MEDIA_PULGADA.getVal())
                                || idDiametro.equals(Parametro.idDiametroCoagua_DOS_PULGADAS.getVal())
                                || idDiametro.equals(Parametro.idDiametroCoagua_TRE_PULGADAS.getVal())
                                || idDiametro.equals(Parametro.idDiametroCoagua_CUATRO_PULGADAS.getVal()))) {
                            throw new ExceptionAdministrarSuministro("DIÁMETRO DE CONEXIÓN DE AGUA DEBE ESTAR COMPRENDIDAD ENTRE 15mm - 25mm Ó 50mm - 100 mm.");
                        }
                    }
                    break;
                case IdTipoAccion_LevantamientoConexionDesague:
                case IdTipoAccion_LevantamientoConexionDesagueVMA:
                    /*existeProgramaLevantamiento = consultaCASDAOLocal.verificarExisteProgramaMesCurso(s, nunInscripcion, tbPeriodo.getTbPeriodoPK().getIdPeriodoMes(), tbPeriodo.getTbPeriodoPK().getIdPeriodoAnio(), corteDrastico, Parametro.IdTipoServicioCortar_DESAGUE.getVal());
                    if (existeProgramaLevantamiento) {
                        throw new ExceptionAdministrarSuministro("SUMINISTRO YA FUE ASIGNADO EN UN PROGRAMA DE LEVANTAMIENTO EN EL MES EN CURSO");
                    }*/
                    
                    break;
                case IdTipoAccion_CierreSimpleActivos:
                case IdTipoAccion_CierreMedioMetroTuberia:
                case IdTipoAccion_CierreAguaPotableConElementoDeObturacion:
                    tbConexionAgua = (TbConexionAgua) s.getNamedQuery("TbConexionAgua.findByNumInscripcion")
                            .setLong("numInscripcion", suministro.getNumInscripcion())
                            .uniqueResult();
                    if (tbConexionAgua == null) {
                        throw new ExceptionAdministrarSuministro("SUMINISTRO NO TIENE CONEXIÓN DE AGUA");
                    }
                    Parametro param = Parametro.getSituacionConexion(tbConexionAgua.getIdSituacionConaguaT());
                    switch (param) {
                        case IdSituacionConexion_ACTIVA:
                            situacionConAguaActiva = Boolean.TRUE;
                            break;
                        case IdSituacionConexion_CORTADA:
                            break;
                        default:
                            throw new ExceptionAdministrarSuministro("EL SUMINISTRO NO PUEDE SER CONSIDERADO PARA CORTE PORQUE LA SITUACIÓN DE LA CONEXIÓN DE AGUA ES " + param.getDescripcion());
                    }
                    
                    if (situacionConAguaActiva) {
                        Long numMesesAtrasado = Long.parseLong(s.createSQLQuery("select * from f_meses_deuda_suministro_para_corte(?);")
                                .setLong(0, suministro.getNumInscripcion())
                                .uniqueResult()
                                .toString());
                        if (numMesesAtrasado == 0) {
                            throw new ExceptionAdministrarSuministro("EL SUMINISTRO NO PUEDE SER CONSIDERADO PARA CORTE PORQUE NO TIENE RECIBOS DEUDORES");
                        }
                        if (numMesesAtrasado == 1) {
                            Boolean suministroTieneConvenioActivo = Boolean.parseBoolean(s.createSQLQuery("select * from f_suministro_tiene_convenio_activo_ignorar_encargatura(?);")
                                    .setLong(0, suministro.getNumInscripcion())
                                    .uniqueResult()
                                    .toString());
                            if (!suministroTieneConvenioActivo) {
                                throw new ExceptionAdministrarSuministro("EL SUMINISTRO NO PUEDE SER CONSIDERADO PARA CORTE PORQUE SÓLO TIENE UN RECIBO DEUDOR");
                            }
                        }
                    }
                    //Verificar que no este en un programa de cortes en el periodo
                    corteDrastico = (((codTipoAccion.toString()).equals(Parametro.IdTipoAccion_CierreMedioMetroTuberia.getVal())));
                    existeProgramaCortes = consultaCASDAOLocal.verificarExisteProgramaCortesMesCurso(s, nunInscripcion, tbPeriodo.getTbPeriodoPK().getIdPeriodoMes(), tbPeriodo.getTbPeriodoPK().getIdPeriodoAnio(), corteDrastico, Parametro.IdTipoServicioCortar_AGUA.getVal());
                    if (existeProgramaCortes) {
                        throw new ExceptionAdministrarSuministro("SUMINISTRO YA FUE ASIGNADO EN UN PROGRAMA DE CORTES EN EL MES EN CURSO");
                    }
                    break;
                case IdTipoAccion_CierreDesague:
                    TbConexionDesague tbConexionDesague = (TbConexionDesague) s.getNamedQuery("TbConexionDesague.findByNumInscripcion")
                            .setLong("numInscripcion", suministro.getNumInscripcion())
                            .uniqueResult();
                    if (tbConexionDesague == null) {
                        throw new ExceptionAdministrarSuministro("SUMINISTRO NO TIENE CONEXIÓN DE DESAGUE");
                    }
                    //Agregamos validacion de Conexion Agua Cortada
                    /*tbConexionAgua = (TbConexionAgua) s.getNamedQuery("TbConexionAgua.findByNumInscripcion")
                            .setLong("numInscripcion", suministro.getNumInscripcion())
                            .uniqueResult();
                    if (tbConexionAgua != null) {
                        Parametro paramA = Parametro.getSituacionConexion(tbConexionAgua.getIdSituacionConaguaT());
                        switch (paramA) {
                            case IdSituacionConexion_CORTADA:
                                break;
                            default:
                                throw new ExceptionAdministrarSuministro("EL SUMINISTRO NO PUEDE SER CONSIDERADO PARA CORTE PORQUE LA SITUACION DE LA CONEXION DE AGUA ES " + paramA.getDescripcion() + "; DEBE SER 'CORTADA'");
                        }
                    }*/
                    //Agregamos validacion de Conexion Desague Activa
                    Parametro paramD = Parametro.getSituacionConexion(tbConexionDesague.getIdSituacionCodesaT());
                    switch (paramD) {
                        case IdSituacionConexion_ACTIVA:
                            break;
                        default:
                            throw new ExceptionAdministrarSuministro("EL SUMINISTRO NO PUEDE SER CONSIDERADO PARA CORTE PORQUE LA SITUACIÓN DE LA CONEXIÓN DE DESAGUE ES " + paramD.getDescripcion() + "; DEBE SER 'ACTIVA'");
                    }

                    existeProgramaCortes = consultaCASDAOLocal.verificarExisteProgramaCortesMesCurso(s, nunInscripcion, tbPeriodo.getTbPeriodoPK().getIdPeriodoMes(), tbPeriodo.getTbPeriodoPK().getIdPeriodoAnio(), corteDrastico, Parametro.IdTipoServicioCortar_DESAGUE.getVal());
                    if (existeProgramaCortes) {
                        throw new ExceptionAdministrarSuministro("SUMINISTRO YA FUE ASIGNADO EN UN PROGRAMA DE CORTES EN EL MES EN CURSO");
                    }
                    break;
            }
            
            List<TableBeanBinding_ImpedimentosPermanentesSuministro> lista = consultaCASDAOLocal.getListaImpedimentosPermanentesSuministro(s, suministro.getNumInscripcion());
            if (lista != null && !lista.isEmpty()) {
                String relacionImpedimento = "";
                for (TableBeanBinding_ImpedimentosPermanentesSuministro temp : lista) {
                    relacionImpedimento += temp.getImpedimento() + ", ";
                }
                throw new ExceptionAdministrarSuministro("EL SUMINISTRO TIENE IMPEDIMENTO(S) PERMANENTE(S): \"" + relacionImpedimento.substring(0, relacionImpedimento.lastIndexOf(", ")) + "\"");
            }
            boolean existe = consultaCASDAOLocal.verificarExisteAccion(s, suministro.getNumInscripcion(), codTipoAccion);
            if (existe) {
                Parametro paramTipoAccion = Parametro.getTipoAccionCorteReaperturaLevantamiento(String.valueOf(codTipoAccion));
                if (paramTipoAccion == null) {
                    throw new ExceptionAdministrarSuministro("EL CÓDIGO Nro " + codTipoAccion + " NO SE ENCUENTRA REGISTRADO COMO TIPO DE ACCIÓN");
                }
                throw new ExceptionAdministrarSuministro("SUMINISTRO YA CUENTA CON TIPO DE ACCIÓN: \"" + paramTipoAccion.getDescripcion() + "\" REGISTRADA.");
            }
        } catch (ExceptionUsuario eu) {
            throw eu;
        } catch (ExceptionAdministrarSuministro ea) {
            throw ea;
        } catch (Exception e) {
            throw e;
        } finally {
            Sesion.cerrarSession(s);
        }
        return suministroGrupo;
    }

    private void verificarSuministroTieneDesagueIndustrial(TbSuministro tbSuministro) {
        if (tbSuministro == null) {
            throw new ExceptionAdministrarSuministro("SUMINISTRO NO EXISTE");
        }
        if (tbSuministro.getIdTipoServicioT().equals(Parametro.IdTipoServicioT_AGUA.getVal())) {
            throw new ExceptionComercial("SUMINISTRO NO TIENE SERVICIO DE DESAGÚE");
        }
        TbConexionDesague tbConexionDesague = tbSuministro.getTbConexionDesague();
        if (!tbConexionDesague.getIdTipoDesechoT().equals(Parametro.idTipoDesechoT_INDUSTRIAL.getVal())) {
            throw new ExceptionComercial("LA CONEXION DEL DESAGUE DEL SUMINISTRO NO ES DEL TIPO DESECHO INDUSTRIAL");
        }
    }

    private void registrarCargoSuministroRecupero(Session s, int idPeriodoAnioAsignar, int idPeriodoMesAsignar, TbServicio tbServicio, TbSuministro tbSuministro, BigDecimal montoRecupero) {
        Date now = Calendar.getInstance().getTime();
        TbCargosSuministro tbCargosSuministro = new TbCargosSuministro();
        tbCargosSuministro.setFechaRegistro(now);
        tbCargosSuministro.setIdPeriodoAnio(idPeriodoAnioAsignar);
        tbCargosSuministro.setIdPeriodoMes(idPeriodoMesAsignar);
        tbCargosSuministro.setIdUsuarioRegistro(this.servicioUsuario.getDniUsuario());
        tbCargosSuministro.setMonto(montoRecupero);
        tbCargosSuministro.setTbConceptos(tbServicio.getTbConceptos());
        tbCargosSuministro.setTbSuministro(tbSuministro);
        tbCargosSuministro.setIdEstadoCargoT(Parametro.IdEstadoCargoSuministro_POR_FACTURAR.getVal());
        s.save(tbCargosSuministro);
    }

    private void registrarComportamientoComercialMvtoUnidadUso(Session s, TbSuministro tbSuministro, String idAnexo, String descMovimiento, String numAnexo, String idUsuarioRegistro, String valorAnterior, String valorNuevo) {
        TbComportamientoComercial comportamientoComercial = new TbComportamientoComercial();
        comportamientoComercial.setDescripcion(descMovimiento);
        comportamientoComercial.setFechaProceso(Calendar.getInstance().getTime());
        comportamientoComercial.setIdTipoAnexo(idAnexo);
        comportamientoComercial.setNumAnexo(numAnexo);
        comportamientoComercial.setTbSuministro(tbSuministro);
        comportamientoComercial.setIdUsuarioRegistro(idUsuarioRegistro);
        comportamientoComercial.setValorAnterior(valorAnterior);
        comportamientoComercial.setValorNuevo(valorNuevo);
        s.save(comportamientoComercial);
        s.flush();
    }

    private void registrarComportamientoComercialEjecutarCambioTitular(Session s, TbSuministro tbSuministro, String descripcionEjecucionCambioTitular, Long numSolicitudCambioDeNombre, Date fechaProceso) {
        //TbClientePK pkClienteOld = tbSuministroTitularOld.getTbCliente().getTbClientePK();
        //TbClientePK pkClienteNew = tbSuministroTitular.getTbCliente().getTbClientePK();
        TbComportamientoComercial comportamientoComercial = new TbComportamientoComercial();
        comportamientoComercial.setDescripcion(descripcionEjecucionCambioTitular);
        comportamientoComercial.setFechaProceso(fechaProceso);
        comportamientoComercial.setIdTipoAnexo(Parametro.IdAnexo_EJECUCION_CAMBIO_TITULAR.getVal());
        // comportamientoComercial.setNumAnexo(servicioUsuario.getDniUsuario());
        comportamientoComercial.setNumAnexo(numSolicitudCambioDeNombre.toString()); // Todo movimiento debe usar el misno umero de anexo.
        comportamientoComercial.setIdUsuarioRegistro(servicioUsuario.getDniUsuario());
        comportamientoComercial.setTbSuministro(tbSuministro);
        s.save(comportamientoComercial);
        s.flush();
    }

    @Override
    public DatosReclamoRegistrarSuministro buscarReclamoParaRegistrarSuministro(long numReclamo) throws Exception {
        Session s = null;
        DatosReclamoRegistrarSuministro datosReclamoRegistrarSuministro = null;
        try {
            s = Sesion.getSesionComercial();
            TbReclamo tbReclamo = tbReclamoFacadeLocal.find(s, numReclamo);
            verificarTbReclamoParaRegistrarSuministro(tbReclamo);
            tbReclamoFacadeLocal.verificarAreaReclamoReconsideracionApelacion(s, Parametro.IdArea_CATASTRO_COMERCIAL, tbReclamo);
            datosReclamoRegistrarSuministro = generarDatosReclamoRegistrarSuministro(s, tbReclamo, null, null);
        } finally {
            Sesion.cerrarSession(s);
        }
        return datosReclamoRegistrarSuministro;
    }

    @Override
    public DatosReclamoRegistrarSuministro buscarReconsideracionParaRegistrarSuministro(long idRecursoReconsideracion) throws Exception {
        Session s = null;
        DatosReclamoRegistrarSuministro datosReclamoRegistrarSuministro = null;
        try {
            s = Sesion.getSesionComercial();
            TbRecursoReconsideracion tbRecursoReconsideracion = this.tbRecursoReconsideracionFacadeLocal.find(s, idRecursoReconsideracion);
            verificaTbRecursoReconsideracionParaRegistrarSuministro(tbRecursoReconsideracion);
            tbReclamoFacadeLocal.verificarAreaReclamoReconsideracionApelacion(s, Parametro.IdArea_CATASTRO_COMERCIAL, tbRecursoReconsideracion);
            TbReclamo tbReclamo = tbRecursoReconsideracion.getTbReclamo();
            datosReclamoRegistrarSuministro = generarDatosReclamoRegistrarSuministro(s, tbReclamo, tbRecursoReconsideracion, null);
        } finally {
            Sesion.cerrarSession(s);
        }
        return datosReclamoRegistrarSuministro;
    }

    @Override
    public DatosReclamoRegistrarSuministro buscarSolicitudAplicacionParaRegistrarSuministro(long numSolicitudAplicacion) throws Exception {
        Session s = null;
        DatosReclamoRegistrarSuministro datosReclamoRegistrarSuministro = null;
        try {
            s = Sesion.getSesionComercial();
            TbSolicitudAplicacion tsa = tbSolicitudAplicacionFacadeLocal.find(s, numSolicitudAplicacion);
            verificaTbSolicitudAplicacionParaRegistrarSuministro(tsa);
            tbReclamoFacadeLocal.verificarAreaReclamoReconsideracionApelacion(s, Parametro.IdArea_CATASTRO_COMERCIAL, tsa.getTbRecursoApelacion());
            TbReclamo tbReclamo = tsa.getTbRecursoApelacion().getTbReclamo();
            datosReclamoRegistrarSuministro = generarDatosReclamoRegistrarSuministro(s, tbReclamo, null, tsa);
        } finally {
            Sesion.cerrarSession(s);
        }
        return datosReclamoRegistrarSuministro;
    }

    private void verificarTbReclamoParaRegistrarSuministro(TbReclamo tbReclamo) {
        if (tbReclamo == null) {
            throw new ExceptionComercial("RECLAMO NO EXISTE.");
        }
        if (Boolean.TRUE == tbReclamo.getFlagReclamoFinalizado()) {
            throw new ExceptionComercial(tbReclamo.getObservacionFin());
        }
        Parametro estadoReclamo = Parametro.getEstadoReclamo(tbReclamo.getIdEstadoReclamoT());
        TbNegociacion tbNegociacion = tbReclamo.getTbNegociacion();

        if (tbNegociacion == null) {
            throw new ExceptionComercial("RECLAMO EN ESTADO: " + estadoReclamo.getDescripcion() + ". NO PRESENTA NEGOCIACIÓN.");
        }
        if (!tbNegociacion.getFlagFundado()) {
            throw new ExceptionComercial("RECLAMO ES INFUNDADO SEGÚN NEGOCIACIÓN Nro " + tbNegociacion.getIdCorrNegociacion() + ".");
        }
        if (!Parametro.idTipoReclamoProblema_CONSUMO_ATRIBUIBLE_USUARIO_ANTERIOR.compare(tbReclamo.getTbTipoReclamoProblema().getIdCorrTipoReclamoProblema().toString())) {
            throw new ExceptionReclamos("RECLAMO Nro " + tbReclamo.getIdCorrReclamo() + " NO ES POR " + Parametro.idTipoReclamoProblema_CONSUMO_ATRIBUIBLE_USUARIO_ANTERIOR.getDescripcion());
        }
    }

    public void verificaTbRecursoReconsideracionParaRegistrarSuministro(TbRecursoReconsideracion tbRecursoReconsideracion) {
        if (tbRecursoReconsideracion == null) {
            throw new ExceptionComercial("RECURSO DE RECONSIDERACI&Oacute;N NO EXISTE.");
        }

        if (Boolean.TRUE == tbRecursoReconsideracion.getTbReclamo().getFlagReclamoFinalizado()) {
            throw new ExceptionComercial(tbRecursoReconsideracion.getTbReclamo().getObservacionFin());
        }

        Parametro estadoRecursoReconsideracion = Parametro.getEstadoReconsideracion(tbRecursoReconsideracion.getIdEstadoReconsideracionT());
        TbNegociacion tbNegociacion = tbRecursoReconsideracion.getTbNegociacion();

        if (tbNegociacion == null) {
            throw new ExceptionComercial("RECURSO DE RECONSIDERACIÓN EN ESTADO: " + estadoRecursoReconsideracion.getDescripcion() + ". NO PRESENTA NEGOCIACIÓN.");
        }

        if (!tbNegociacion.getFlagFundado()) {
            throw new ExceptionComercial("RECURSO DE RECONSIDERACIÓN ES INFUNDADO SEGÚN NEGOCIACIÓN Nro " + tbNegociacion.getIdCorrNegociacion() + ".");
        }
        if (!Parametro.idTipoReclamoProblema_CONSUMO_ATRIBUIBLE_USUARIO_ANTERIOR.compare(tbRecursoReconsideracion.getTbReclamo().getTbTipoReclamoProblema().getIdCorrTipoReclamoProblema().toString())) {
            throw new ExceptionReclamos("RECURSO DE RECONSIDERACIÓN DE RECLAMO Nro " + tbRecursoReconsideracion.getTbReclamo().getIdCorrReclamo() + " NO ES POR " + Parametro.idTipoReclamoProblema_CONSUMO_ATRIBUIBLE_USUARIO_ANTERIOR.getDescripcion());
        }
    }

    public void verificaTbSolicitudAplicacionParaRegistrarSuministro(TbSolicitudAplicacion tbSolicitudAplicacion) {
        if (tbSolicitudAplicacion == null) {
            throw new ExceptionComercial("RECURSO DE APLICACI&Oacute;N NO EXISTE");
        }

        if (Boolean.TRUE == tbSolicitudAplicacion.getTbRecursoApelacion().getTbReclamo().getFlagReclamoFinalizado()) {
            throw new ExceptionComercial(tbSolicitudAplicacion.getTbRecursoApelacion().getTbReclamo().getObservacionFin());
        }
        if (!Parametro.idTipoReclamoProblema_CONSUMO_ATRIBUIBLE_USUARIO_ANTERIOR.compare(tbSolicitudAplicacion.getTbRecursoApelacion().getTbReclamo().getTbTipoReclamoProblema().getIdCorrTipoReclamoProblema().toString())) {
            throw new ExceptionReclamos("RECURSO DE RECONSIDERACIÓN DE RECLAMO Nro " + tbSolicitudAplicacion.getTbRecursoApelacion().getTbReclamo().getIdCorrReclamo() + " NO ES POR " + Parametro.idTipoReclamoProblema_CONSUMO_ATRIBUIBLE_USUARIO_ANTERIOR.getDescripcion());
        }
    }

    private DatosReclamoRegistrarSuministro generarDatosReclamoRegistrarSuministro(Session s, TbReclamo tbReclamo, TbRecursoReconsideracion tbRecursoReconsideracion, TbSolicitudAplicacion tbSolicitudAplicacion) {
        DatosReclamoRegistrarSuministro datosReclamoRegistrarSuministro = null;
        TbNegociacion tbNegociacion = null;
        if (tbReclamo != null) {
            datosReclamoRegistrarSuministro = new DatosReclamoRegistrarSuministro();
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
            //String[] mensajeClientePresenteYPlazoVencidoImpugnar = getMensajeClientePresente(tbNegociacion);
            datosReclamoRegistrarSuministro.setNumNegociacion(tbNegociacion.getIdCorrNegociacion());
            datosReclamoRegistrarSuministro.setHoraIniNegociacion(new Fecha(tbNegociacion.getHoraFinNegociacion(), Fecha.DATE_FORMAT_HOUR).getFecha());
            datosReclamoRegistrarSuministro.setFechaNegociacion(new Fecha(tbNegociacion.getFechaNegociacion()).getFecha());
            datosReclamoRegistrarSuministro.setHoraReclamo(horaReclamo.toString());
            datosReclamoRegistrarSuministro.setFechaReclamo(new Fecha(fechaReclamo).getFecha());
            datosReclamoRegistrarSuministro.setDescEstadoReclamo(estadoReclamo.getDescripcion());
            datosReclamoRegistrarSuministro.setIdEstadoReclamo(estadoReclamo.getVal());
            datosReclamoRegistrarSuministro.setDescTipoReclamoProblema(tbTipoReclamoProblema.getDescripcion());
            datosReclamoRegistrarSuministro.setIdTipoReclamoProblema(tbTipoReclamoProblema.getIdCorrTipoReclamoProblema());
            datosReclamoRegistrarSuministro.setApMaterno(apMaterno);
            datosReclamoRegistrarSuministro.setApPaterno(apPaterno);
            datosReclamoRegistrarSuministro.setNombres(nombres);
            datosReclamoRegistrarSuministro.setRazonSocial(tbReclamoSolicitante.getRazonSocial());
            datosReclamoRegistrarSuministro.setFundamentoReclamo(tbReclamo.getFundamentoReclamo());
            datosReclamoRegistrarSuministro.setIdTipoDocumentoT(tbReclamoSolicitante.getIdTipoDocumentoT());
            datosReclamoRegistrarSuministro.setIdCliente(tbReclamoSolicitante.getIdCliente());
            datosReclamoRegistrarSuministro.setNumInscripcion(tbReclamo.getTbSuministro().getNumInscripcion());
            datosReclamoRegistrarSuministro.setNumReclamo(tbReclamo.getIdCorrReclamo());
            datosReclamoRegistrarSuministro.setFlagClientePresente(tbNegociacion.getFlagClientePresente());
            datosReclamoRegistrarSuministro.setFlagPredioFactibleDeuda(tbReclamo.getFlagPredioFactibleDeuda());
            //datosReclamoRegistrarSuministro.setMensajeClientePresente(mensajeClientePresenteYPlazoVencidoImpugnar[0]);
            //datosReclamoRegistrarSuministro.setFlagClienteNoPresentePlazoVencidoImpugnar((mensajeClientePresenteYPlazoVencidoImpugnar[1].equals("0")) ? null : (mensajeClientePresenteYPlazoVencidoImpugnar[1].equals("1")) ? Boolean.FALSE : Boolean.TRUE);
            List<mac_TableBeanBinding_Consulta_Cuenta_Corriente_Cabecera> cuentaCorrienteCabecera = consultaMACDAOLocal.buscarConsultaCuentaCorrienteDatos(s, tbReclamo.getTbSuministro().getNumInscripcion());
            DatosSuministroRegistrarSuministro datosSuministroRegistrarSuministro = generarDatosSuministroRegistrarSuministro(cuentaCorrienteCabecera.get(0));
            datosReclamoRegistrarSuministro.setDatosSuministroRegistrarSuministro(datosSuministroRegistrarSuministro);
        }
        return datosReclamoRegistrarSuministro;
    }

    private DatosSuministroRegistrarSuministro generarDatosSuministroRegistrarSuministro(mac_TableBeanBinding_Consulta_Cuenta_Corriente_Cabecera cuentaCorrienteCabecera) {

        DatosSuministroRegistrarSuministro datosSuministroRegistrarSuministro = new DatosSuministroRegistrarSuministro();
        datosSuministroRegistrarSuministro.setCodCatastral(cuentaCorrienteCabecera.getCod_catastral());
        datosSuministroRegistrarSuministro.setNumContrato(cuentaCorrienteCabecera.getContrato());
        datosSuministroRegistrarSuministro.setDireccion(cuentaCorrienteCabecera.getDireccion());
        datosSuministroRegistrarSuministro.setServicioActivo(cuentaCorrienteCabecera.getId_servicio_activo());
        datosSuministroRegistrarSuministro.setNombre(cuentaCorrienteCabecera.getNombre());
        datosSuministroRegistrarSuministro.setIdCliente(cuentaCorrienteCabecera.getNro_cliente());
        datosSuministroRegistrarSuministro.setNumInscripcion(cuentaCorrienteCabecera.getNum_inscrip());
        datosSuministroRegistrarSuministro.setIdTipoDocumento(cuentaCorrienteCabecera.getId_tipo_documento());
        datosSuministroRegistrarSuministro.setTipoDocumento(cuentaCorrienteCabecera.getTipo_documento());
        datosSuministroRegistrarSuministro.setTipoServicio(cuentaCorrienteCabecera.getTipo_servicio());
        datosSuministroRegistrarSuministro.setTipoSuministro(cuentaCorrienteCabecera.getTipo_suministro());
        datosSuministroRegistrarSuministro.setHabilitado(cuentaCorrienteCabecera.getHabilitado());
        datosSuministroRegistrarSuministro.setVolumenPromedio(cuentaCorrienteCabecera.getVolumenPromedio());
        datosSuministroRegistrarSuministro.setSituacionConAgua(cuentaCorrienteCabecera.getSituacionConeAgua());
        datosSuministroRegistrarSuministro.setSituacionConDesague(cuentaCorrienteCabecera.getSituacionConeDesague());
        datosSuministroRegistrarSuministro.setEstadoFacturacion(cuentaCorrienteCabecera.getEstadoFacturacion());
        datosSuministroRegistrarSuministro.setEstadoTomaLectura(cuentaCorrienteCabecera.getEstadoTomaLectura());
        datosSuministroRegistrarSuministro.setSaldoFavor(null);
        datosSuministroRegistrarSuministro.setEstadoPredio(cuentaCorrienteCabecera.getEstadoPredio());
        datosSuministroRegistrarSuministro.setNumMedidor(cuentaCorrienteCabecera.getNum_medidor());
        datosSuministroRegistrarSuministro.setCategorias(cuentaCorrienteCabecera.getCategorias());
        datosSuministroRegistrarSuministro.setCiclo(cuentaCorrienteCabecera.getCiclo());

        return datosSuministroRegistrarSuministro;
    }

    @Override
    public DatosSuministroRegistrarSuministro registrarSuministroReclamo(long numInscripcion, int tipoDocumentoReclamo, long numDocumentoReclamo, String idTipoDocumentoTitular, String numDocumentoTitular) throws Exception {
        Session s = null;
        Transaction tx = null;
        DatosSuministroRegistrarSuministro datosSuministroRegistrarSuministro = new DatosSuministroRegistrarSuministro();
        Long numInscripcionNuevo = null;
        String mensajeOpcional = "";
        try {
            s = Sesion.getSesionComercial();
            tx = s.beginTransaction();
            tx.begin();

            int idTipoFinalizacionReclamo = -1;
            switch (tipoDocumentoReclamo) {
                case 1:
                    idTipoFinalizacionReclamo = Parametro.IdTipoFinalizacionReclamoT_CONSUMO_ATRIBUIBLE_USUARIO_ANTERIOR_RECLAMO.getInt();
                    break;
                case 2:
                    idTipoFinalizacionReclamo = Parametro.IdTipoFinalizacionReclamoT_CONSUMO_ATRIBUIBLE_USUARIO_ANTERIOR_RECONSIDERACION.getInt();
                    break;
                case 3:
                    idTipoFinalizacionReclamo = Parametro.IdTipoFinalizacionReclamoT_CONSUMO_ATRIBUIBLE_USUARIO_ANTERIOR_SOLICITUD_APLICACION.getInt();
                    break;
            }
            numInscripcionNuevo = administrarSuministroDAOLocal.registrarSuministroReclamo(s, numInscripcion, servicioUsuario.getDniUsuario(), idTipoFinalizacionReclamo, numDocumentoReclamo, idTipoDocumentoTitular, numDocumentoTitular);
            System.out.println("numInscripcionNuevo " + numInscripcionNuevo);
            TbSuministro tbSuministroNuevo = (TbSuministro) s.get(TbSuministro.class, numInscripcionNuevo);
            datosSuministroRegistrarSuministro.setNumInscripcion(numInscripcionNuevo);
            datosSuministroRegistrarSuministro.setNumContrato(tbSuministroNuevo.getTbContratoSuministro().getIdCorrNumContrato());
            String numMedidor = administrarMedidorDAOLocal.obtenerMedidorAsignadoSuministro(s, numInscripcion);
            if (numMedidor != null) {
                mensajeOpcional = administrarMedidorDAOLocal.pasarMedidorANuevoSuministro(s, numInscripcion, numMedidor, numInscripcionNuevo, servicioUsuario.getDniUsuario());
            }
            datosSuministroRegistrarSuministro.setMensajeOpcional(mensajeOpcional);

            tx.commit();
        } catch (Exception e) {
            if (tx != null) {
                tx.rollback();
            }
            throw e;
        } finally {
            Sesion.cerrarSession(s);
        }
        return datosSuministroRegistrarSuministro;
    }

    /**
     *
     * @param s : Session
     * @param numInscripcion : Suministro
     * @return resumen para guardar en comportamiento comercial:
     * (categoria)-(cantidad)[,((categoria)-(cantidad))] Ejm 1-1,2-1
     */
    public String obtenerUnidadesdeUsoParaComportamientoComercial(Session s, Long numInscripcion) {
        String unidadesUso = "";
        int cantidadDomestica1 = 0, cantidadDomestica2 = 0, cantidadComercial = 0, cantidadIndustrial = 0, cantidadEstatal = 0, cantidadSocial = 0;
        List<TbUnidadUso> lista = this.administrarSuministroDAOLocal.buscarUnidadUsoPorSuministro(s, numInscripcion);
        for (TbUnidadUso tbUnidadUso : lista) {
            if (tbUnidadUso.getVigente()) {
                String idCategoria = tbUnidadUso.getTbCategoria().getIdCorrCategoria().toString();
                Parametro param = Parametro.getCategoria(idCategoria);
                switch (param) {
                    case IdCategoria_DOMESTICA_I:
                        cantidadDomestica1++;
                        break;
                    case IdCategoria_DOMESTICA_II:
                        cantidadDomestica2++;
                        break;
                    case IdCategoria_COMERCIAL:
                        cantidadComercial++;
                        break;
                    case IdCategoria_INDUSTRIAL:
                        cantidadIndustrial++;
                        break;
                    case IdCategoria_ESTATAL:
                        cantidadEstatal++;
                        break;
                    case IdCategoria_SOCIAL:
                        cantidadSocial++;
                        break;
                    default:
                        System.out.println("Categoria no parametrizada =/ ");
                        break;
                }
            }
        }
        unidadesUso = unidadesUso + (cantidadDomestica1 > 0 ? Parametro.IdCategoria_DOMESTICA_I.getVal() + "-" + cantidadDomestica1 + "," : "");
        unidadesUso = unidadesUso + (cantidadDomestica2 > 0 ? Parametro.IdCategoria_DOMESTICA_II.getVal() + "-" + cantidadDomestica2 + "," : "");
        unidadesUso = unidadesUso + (cantidadComercial > 0 ? Parametro.IdCategoria_COMERCIAL.getVal() + "-" + cantidadComercial + "," : "");
        unidadesUso = unidadesUso + (cantidadIndustrial > 0 ? Parametro.IdCategoria_INDUSTRIAL.getVal() + "-" + cantidadIndustrial + "," : "");
        unidadesUso = unidadesUso + (cantidadEstatal > 0 ? Parametro.IdCategoria_ESTATAL.getVal() + "-" + cantidadEstatal + "," : "");
        unidadesUso = unidadesUso + (cantidadSocial > 0 ? Parametro.IdCategoria_SOCIAL.getVal() + "-" + cantidadSocial + "," : "");
        if (unidadesUso.length() > 0) {
            unidadesUso = unidadesUso.substring(0, unidadesUso.length() - 1);
        }
        return unidadesUso;
    }
    
    public String obtenerUnidadesdeUsoParaNegociacion(Session s, Long numInscripcion) {
        String unidadesUso = "";
        int cantidadDomestica1 = 0, cantidadDomestica2 = 0, cantidadComercial = 0, cantidadIndustrial = 0, cantidadEstatal = 0, cantidadSocial = 0;
        List<TbUnidadUso> lista = this.administrarSuministroDAOLocal.buscarUnidadUsoPorSuministro(s, numInscripcion);
        for (TbUnidadUso tbUnidadUso : lista) {
            if (tbUnidadUso.getVigente()) {
                String idCategoria = tbUnidadUso.getTbCategoria().getIdCorrCategoria().toString();
                Parametro param = Parametro.getCategoria(idCategoria);
                switch (param) {
                    case IdCategoria_DOMESTICA_I:
                        cantidadDomestica1++;
                        break;
                    case IdCategoria_DOMESTICA_II:
                        cantidadDomestica2++;
                        break;
                    case IdCategoria_COMERCIAL:
                        cantidadComercial++;
                        break;
                    case IdCategoria_INDUSTRIAL:
                        cantidadIndustrial++;
                        break;
                    case IdCategoria_ESTATAL:
                        cantidadEstatal++;
                        break;
                    case IdCategoria_SOCIAL:
                        cantidadSocial++;
                        break;
                    default:
                        System.out.println("Categoria no parametrizada =/ ");
                        break;
                }
            }
        }
        unidadesUso = unidadesUso + (cantidadDomestica1 > 0 || cantidadDomestica2 > 0 ? cantidadDomestica1 + " " + Parametro.IdCategoria_DOMESTICA_I.getDescripcion() + ", " : "");
        //unidadesUso = unidadesUso + (cantidadDomestica2 > 0 ? cantidadDomestica2 + " " + Parametro.IdCategoria_DOMESTICA_II.getDescripcion() + ", " : "");
        unidadesUso = unidadesUso + (cantidadComercial > 0 ? cantidadComercial + " " + Parametro.IdCategoria_COMERCIAL.getDescripcion() + ", " : "");
        unidadesUso = unidadesUso + (cantidadIndustrial > 0 ? cantidadIndustrial + " " + Parametro.IdCategoria_INDUSTRIAL.getDescripcion() + ", " : "");
        unidadesUso = unidadesUso + (cantidadEstatal > 0 ? cantidadEstatal + " " + Parametro.IdCategoria_ESTATAL.getDescripcion() + ", " : "");
        unidadesUso = unidadesUso + (cantidadSocial > 0 ? cantidadSocial + " " + Parametro.IdCategoria_SOCIAL.getDescripcion() + ", " : "");
        if (unidadesUso.length() > 0) unidadesUso = unidadesUso.substring(0, unidadesUso.length() - 2);        
        return unidadesUso;
    }

    private void guardarTbUnidadUsoHistorico(Session s, Long numInscripcion) {
        TbUnidadUsoHistorico tbUnidadUsoHistorico = new TbUnidadUsoHistorico();
        int cantidadDomestica1 = 0, cantidadDomestica2 = 0, cantidadComercial = 0, cantidadIndustrial = 0, cantidadEstatal = 0, cantidadSocial = 0;
        List<TbUnidadUso> lista = this.administrarSuministroDAOLocal.buscarUnidadUsoPorSuministro(s, numInscripcion);
        for (TbUnidadUso tbUnidadUso : lista) {
            if (tbUnidadUso.getVigente()) {
                String idCategoria = tbUnidadUso.getTbCategoria().getIdCorrCategoria().toString();
                Parametro param = Parametro.getCategoria(idCategoria);
                switch (param) {
                    case IdCategoria_DOMESTICA_I:
                        cantidadDomestica1++;
                        break;
                    case IdCategoria_DOMESTICA_II:
                        cantidadDomestica2++;
                        break;
                    case IdCategoria_COMERCIAL:
                        cantidadComercial++;
                        break;
                    case IdCategoria_INDUSTRIAL:
                        cantidadIndustrial++;
                        break;
                    case IdCategoria_ESTATAL:
                        cantidadEstatal++;
                        break;
                    case IdCategoria_SOCIAL:
                        cantidadSocial++;
                        break;
                    default:
                        System.out.println("Categoria no parametrizada =/ ");
                        break;
                }
            }
        }
        tbUnidadUsoHistorico.setNumInscripcion(numInscripcion);
        tbUnidadUsoHistorico.setUnidadesDomestica1(cantidadDomestica1);
        tbUnidadUsoHistorico.setUnidadesDomestica2(cantidadDomestica2);
        tbUnidadUsoHistorico.setUnidadesComercial(cantidadComercial);
        tbUnidadUsoHistorico.setUnidadesIndustrial(cantidadIndustrial);
        tbUnidadUsoHistorico.setUnidadesEstatal(cantidadEstatal);
        tbUnidadUsoHistorico.setUnidadesSocial(cantidadSocial);
        tbUnidadUsoHistorico.setFechaMovimiento(Calendar.getInstance().getTime());
        tbUnidadUsoHistorico.setFechaRegistro(Calendar.getInstance().getTime());
        tbUnidadUsoHistorico.setIdUsuarioRegistro(servicioUsuario.getDniUsuario());
        s.save(tbUnidadUsoHistorico);
        s.flush();
    }
    
    public void derivarReclamoDespuesRegistarSuministroCatastro() {

    }

    @Override
    public TbClienteRucEstablecimiento buscarClienteRucEstablecimiento(long numInscripcion) throws RuntimeException {
        TbClienteRucEstablecimiento tbClienteRucEstablecimiento = null;
        Session s = null;
        try {
            s = Sesion.getSesionComercial();
            tbClienteRucEstablecimiento = (TbClienteRucEstablecimiento) s.createQuery("SELECT cre FROM TbSuministro s INNER JOIN s.tbClienteRucEstablecimiento cre"
                    + " WHERE s.numInscripcion = :numInscripcion").setLong("numInscripcion", numInscripcion).uniqueResult();
        } finally {
            Sesion.cerrarSession(s);
        }
        return tbClienteRucEstablecimiento;
    }

    @Override
    public void guardarClienteRucEstablecimiento(long numInscripcion, long idCorrClienteRucEstablecimiento, String razonSocial) throws Exception {
        Session s = null;
        Transaction tx = null;
        String anteriorEstablecimiento = "";
        try {
            s = Sesion.getSesionComercial();
            tx = s.beginTransaction();
            tx.begin();
            TbClienteRucEstablecimiento tbClienteRucEstablecimiento = (TbClienteRucEstablecimiento) s.createCriteria(TbClienteRucEstablecimiento.class).add(Restrictions.eq("idCorrClienteRucEstablecimiento", idCorrClienteRucEstablecimiento))
                    .uniqueResult();

            if (tbClienteRucEstablecimiento != null) {
                anteriorEstablecimiento = tbClienteRucEstablecimiento.getRazonSocial();
                if (razonSocial.equals(anteriorEstablecimiento)) {
                    throw new ExceptionComercial("NO SE ENCONTRÓ DIFERENCIA EN ESTABLECIMIENTO");
                }

                tbClienteRucEstablecimiento.setRazonSocial(razonSocial);
                s.update(tbClienteRucEstablecimiento);
                s.flush();

                TbComportamientoComercial tbComportamientoComercial = new TbComportamientoComercial();
                tbComportamientoComercial.setTbSuministro(new TbSuministro(numInscripcion));
                tbComportamientoComercial.setFechaProceso(new Fecha().getDate());
                tbComportamientoComercial.setIdTipoAnexo(Parametro.IdAnexo_CAMBIO_ESTABLECIMIENTO_SUMINISTRO.getVal());
                tbComportamientoComercial.setNumAnexo("" + idCorrClienteRucEstablecimiento);
                tbComportamientoComercial.setIdUsuarioRegistro(servicioUsuario.getDniUsuario());
                tbComportamientoComercial.setDescripcion("SE CAMBIÓ ESTABLECIMIENTO DE: '" + anteriorEstablecimiento + "' A: '" + razonSocial + "' POR USUARIO " + servicioUsuario.getDniUsuario() + " - " + servicioUsuario.getUsuarioLogueado());
                s.save(tbComportamientoComercial);
                s.flush();
            }
            tx.commit();
        } catch (Exception e) {
            if (tx != null) {
                tx.rollback();
            }
            throw e;
        } finally {
            Sesion.cerrarSession(s);
        }
    }

    @Override
    public TO_SuministroFichaCatastral buscarFichasCatastralesSuministro(Long numInscripcion) throws Exception {
        TO_SuministroFichaCatastral tsfc = null;
        Session s = null;
        try {
            s = Sesion.getSesionComercial();
            TbSuministro tbSuministro = administrarSuministroDAOLocal.buscarSuministro_L(s, numInscripcion);
            List<TO_FichaCatastral> listFichas;
            if (tbSuministro == null) {
                throw new ExceptionAdministrarSuministro("SUMINISTRO NO EXISTE");
            }
            servicioUsuario.verificarUsuarioProvDist(tbSuministro.getIdProvincia(), tbSuministro.getIdDistrito());
            tsfc = new TO_SuministroFichaCatastral();
            tsfc.setToSuministro(Utiles_Convert_Entidad_TO.convierteSuministroHeaderATO(tbSuministro));
            listFichas = getListaTOFichas(s, new ArrayList<TbFichaCatastral>(tbSuministro.getTbFichaCatastralCollection()));
            tsfc.setListFichas(listFichas);
        } catch (Exception e) {
            throw e;
        } finally {
            Sesion.cerrarSession(s);
        }
        return tsfc;
    }

    private List<TO_FichaCatastral> getListaTOFichas(Session s, List<TbFichaCatastral> listFichas) {
        List<TO_FichaCatastral> lToFichas = new ArrayList<TO_FichaCatastral>();
        TO_FichaCatastral tofc;
        TbEncuestador encuestador;
        TbSupervisorEncuesta supervisor;
        for (TbFichaCatastral tfc : listFichas) {
            tofc = new TO_FichaCatastral();
            encuestador = (TbEncuestador) s.get(TbEncuestador.class, new TbEncuestadorPK(Parametro.IdTipoDocumentoT_DNI.getVal(), tfc.getIdEncuestador()));
            supervisor = (TbSupervisorEncuesta) s.get(TbSupervisorEncuesta.class, new TbSupervisorEncuestaPK(Parametro.IdTipoDocumentoT_DNI.getVal(), tfc.getIdSupervisor()));
            tofc.setIdCorrFicha(tfc.getIdCorrFicha());
            tofc.setFechaEncuesta(new Fecha(tfc.getFechaEncuesta()).getFecha());
            tofc.setEncuestador(Parametro.idUsuarioSistema_USUARIO_SISTEMA_1.compare(tfc.getIdEncuestador()) || Parametro.idUsuarioSistema_USUARIO_SISTEMA_2.compare(tfc.getIdEncuestador()) ? Parametro.idUsuarioSistema_USUARIO_SISTEMA_1.getDescripcion() : (encuestador != null ? encuestador.getNombreEncuestador() : tfc.getIdEncuestador()));
            tofc.setSupervisor(Parametro.idUsuarioSistema_USUARIO_SISTEMA_1.compare(tfc.getIdEncuestador()) || Parametro.idUsuarioSistema_USUARIO_SISTEMA_2.compare(tfc.getIdSupervisor()) ? Parametro.idUsuarioSistema_USUARIO_SISTEMA_1.getDescripcion() : (supervisor != null ? supervisor.getNombreSupervisorEncuesta() : tfc.getIdSupervisor()));
            tofc.setOperador(Parametro.idUsuarioSistema_USUARIO_SISTEMA_1.compare(tfc.getIdUsuarioRegistro()) || Parametro.idUsuarioSistema_USUARIO_SISTEMA_2.compare(tfc.getIdUsuarioRegistro()) ? Parametro.idUsuarioSistema_USUARIO_SISTEMA_1.getDescripcion() : servicioUsuario.getUsuario(tfc.getIdUsuarioRegistro()).getNombreCalculado());
            tofc.setDescEstado(tfc.getFlagAnulada() ? "ANULADA" : "ACTIVA");
            lToFichas.add(tofc);
        }
        return lToFichas;
    }

    @Override
    public TO_FichaCatastral obtenerDatosFichaCatastral(Long numInscripcion) throws Exception {
        TO_FichaCatastral to_fichaCatastral = null;
        Session s = null;
        try {
            s = Sesion.getSesionComercial();
            TbSuministro tbSuministro = administrarSuministroDAOLocal.buscarSuministro(s, numInscripcion);
            if (tbSuministro == null) throw new ExceptionComercial("SUMINISTRO NO EXISTE");
            to_fichaCatastral = new TO_FichaCatastral();
            System.out.println("======= obtenerDatosFichaCatastral ===========");
            // CODIGO CATASTRAL
            to_fichaCatastral.setIdProvincia(tbSuministro.getIdProvincia());
            to_fichaCatastral.setIdDistrito(tbSuministro.getIdDistrito());
            to_fichaCatastral.setIdSector(tbSuministro.getIdSector());
            to_fichaCatastral.setIdManzana(tbSuministro.getIdManzana());
            to_fichaCatastral.setLote(tbSuministro.getLote());
            to_fichaCatastral.setSublote(tbSuministro.getSublote());
            to_fichaCatastral.setSublote(tbSuministro.getSublote());
            to_fichaCatastral.setIdCiclo(tbSuministro.getTbCiclo().getTbCicloPK().getIdCiclo());
            to_fichaCatastral.setToSuministro(getFichaCatastralSuministro(tbSuministro));
            to_fichaCatastral.setToPredio(getFichaCatastralPredio(tbSuministro.getTbPredio()));
            to_fichaCatastral.setToCliente(getFichaCatastralCliente(new ArrayList<TbSuministroTitular>(tbSuministro.getTbSuministroTitularCollection())));
            to_fichaCatastral.setToMedidor(getFichaCatastralMedidor(s, numInscripcion));
            to_fichaCatastral.setLongitud(tbSuministro.getLongitud());
            to_fichaCatastral.setLatitud(tbSuministro.getLatitud());
        } catch (Exception e) {
            throw e;
        } finally {
            Sesion.cerrarSession(s);
        }
        return to_fichaCatastral;
    }
    
    @Override
    public TO_FichaCatastralListas_Otass obtenerDatosFichaCatastralListas() throws Exception {
        TO_FichaCatastralListas_Otass toFichaCatastralListas = null;
        Session s = null;
        try {
            s = Sesion.getSesionComercial();
            toFichaCatastralListas = new TO_FichaCatastralListas_Otass();    
            
            // DATOS DEL CLIENTE
            List<TO_ObjetoTipo> listaTipoDocumento = Utiles_Convert_Entidad_TO.convierteObjetoTipoATO(servicioListas.getListaTipoDocumento());
            List<TO_ObjetoTipo> listaTipoResponsable = Utiles_Convert_Entidad_TO.convierteObjetoTipoATO(servicioListas.getListaTipoResponsable());
            
            toFichaCatastralListas.setListaTipoDocumento(listaTipoDocumento);
            toFichaCatastralListas.setListaTipoResponsable(listaTipoResponsable);
            
            // DATOS DEL PREDIO
            List<TO_Provincia> listaProvincias = Utiles_Convert_Entidad_TO.convierteProvinciasATO((ArrayList) servicioListasFiltrarZonal.filtrarListadoProvincias(0));            
            List<TO_ObjetoTipo> listaEstadoPredio = Utiles_Convert_Entidad_TO.convierteObjetoTipoATO(servicioListas.getListaEstadoPredio());
            List<TO_ObjetoTipo> listaTipoPropiedad =  Utiles_Convert_Entidad_TO.convierteObjetoTipoATO(servicioListas.getListaTipoPropiedad());
            List<TO_ObjetoTipo> listaSituacionPredio =  Utiles_Convert_Entidad_TO.convierteObjetoTipoATO(servicioListas.getListaSituacionPredio());
            List<TO_ObjetoTipo> listaTipoMaterialConstruccion =  Utiles_Convert_Entidad_TO.convierteObjetoTipoATO(servicioListas.getListaTipoMaterialConstruccion());
            List<TO_ObjetoTipo> listaTipoReservorio =  Utiles_Convert_Entidad_TO.convierteObjetoTipoATO(servicioListas.getListaTipoReservorio());
            List<TO_ObjetoTipo> listaTipoAbasteAgua =  Utiles_Convert_Entidad_TO.convierteObjetoTipoATO(servicioListas.getListaTipoAbasteAgua());
            List<TO_ObjetoTipo> listaTipoColectorDesague =  Utiles_Convert_Entidad_TO.convierteObjetoTipoATO(servicioListas.getListaTipoColectorDesague());
            List<TO_ObjetoTipo> listaTipoHuertoJardin =  Utiles_Convert_Entidad_TO.convierteObjetoTipoATO(servicioListas.getListaTipoHuertoJardin());
            
            toFichaCatastralListas.setListaProvincias(listaProvincias);            
            toFichaCatastralListas.setListaEstadoPredio(listaEstadoPredio);
            toFichaCatastralListas.setListaTipoPropiedad(listaTipoPropiedad);
            toFichaCatastralListas.setListaSituacionPredio(listaSituacionPredio);  
            toFichaCatastralListas.setListaTipoMaterialConstruccion(listaTipoMaterialConstruccion);
            toFichaCatastralListas.setListaTipoReservorio(listaTipoReservorio);
            toFichaCatastralListas.setListaTipoAbasteAgua(listaTipoAbasteAgua);
            toFichaCatastralListas.setListaTipoColectorDesague(listaTipoColectorDesague);
            toFichaCatastralListas.setListaTipoHuertoJardin(listaTipoHuertoJardin);
            
            // DATOS DEL SUMUNISTRO
            List<TO_ObjetoTipo> listaTipoObservacionSuministroT = Utiles_Convert_Entidad_TO.convierteObjetoTipoATO(servicioListas.getListaTipoObservacionFichaCatastral());            
            List<TO_ObjetoTipo> listaTipoSuministro = Utiles_Convert_Entidad_TO.convierteObjetoTipoATO(servicioListas.getListaTipoSuministro());            
            List<TO_ObjetoTipo> listaCategorias = Utiles_Convert_Entidad_TO.convierteCategoriaATO((ArrayList) servicioListas.getListaCategoria());
            List<TO_ObjetoTipo> listaTipoServicio = Utiles_Convert_Entidad_TO.convierteObjetoTipoATO(servicioListas.getListaTipoServicio());
            
            toFichaCatastralListas.setListaTipoSuministro(listaTipoObservacionSuministroT);
            toFichaCatastralListas.setListaTipoSuministro(listaTipoSuministro);
            toFichaCatastralListas.setListaCategorias(listaCategorias);
            toFichaCatastralListas.setListaTipoServicio(listaTipoServicio);
                        
            // DATOS UNIDADES DE USO           
            List<TO_ObjetoTipo> listaCIIU = Utiles_Convert_Entidad_TO.convierteCiiuToObjetoTipoATO((ArrayList) administrarClienteDAOLocal.listarTbCiius(s));
            toFichaCatastralListas.setListaCIIU(listaCIIU);
            
            // DATOS DEL MEDIDOR
            List<TO_ObjetoTipo> listaDiametroMedidor = Utiles_Convert_Entidad_TO.convierteObjetoTipoATO(servicioListas.getListaDiametro());
            List<TO_ObjetoTipo> listaEstadoMedidor = Utiles_Convert_Entidad_TO.convierteObjetoTipoATO(servicioListas.getListaEstadoConservacion());
            List<TO_ObjetoTipo> listaLlavesPasoMedidor = Utiles_Convert_Entidad_TO.convierteObjetoTipoATO(servicioListas.getListaLLavesPasoMedidor());
            List<TO_ObjetoTipo> listaPosicionMedidor = Utiles_Convert_Entidad_TO.convierteObjetoTipoATO(servicioListas.getListaPosicionMedidor());
            List<TO_ObjetoTipo> listaMarcaMedidor = Utiles_Convert_Entidad_TO.convierteMarcaATO((ArrayList) servicioListas.getListaMarca());
            
            toFichaCatastralListas.setListaDiametroMedidor(listaDiametroMedidor);
            toFichaCatastralListas.setListaEstadoMedidor(listaEstadoMedidor);
            toFichaCatastralListas.setListaLlavesPasoMedidor(listaLlavesPasoMedidor);
            toFichaCatastralListas.setListaPosicionMedidor(listaPosicionMedidor);
            toFichaCatastralListas.setListaMarcaMedidor(listaMarcaMedidor);
            
            // DATOS VMA
            List<TO_ObjetoTipo> listaTipoLocalizacion = Utiles_Convert_Entidad_TO.convierteObjetoTipoATO(servicioListas.getListaTipoLocalizacion());
            toFichaCatastralListas.setListaTipoLocalizacion(listaTipoLocalizacion);
            
            // DATOS DE CONEXION AGUA
            List<TO_ObjetoTipo> listaSituacionConAgua = Utiles_Convert_Entidad_TO.convierteObjetoTipoATO(servicioListas.getListaSituacionAgua());
            List<TO_ObjetoTipo> listaSituacionCajaAgua = Utiles_Convert_Entidad_TO.convierteObjetoTipoATO(servicioListas.getListaSituacionCajaAgua());
            List<TO_ObjetoTipo> listaUbicacionConCajaAgua = Utiles_Convert_Entidad_TO.convierteObjetoTipoATO(servicioListas.getListaUbicacionCajaAgua());
            List<TO_ObjetoTipo> listaDiametroConAgua = Utiles_Convert_Entidad_TO.convierteObjetoTipoATO(servicioListas.getListaDiametroConagua());
            List<TO_ObjetoTipo> listaMarcoTapaConAgua = Utiles_Convert_Entidad_TO.convierteObjetoTipoATO(servicioListas.getListaMarcoTapa());
            List<TO_ObjetoTipo> listaMaterialCajaConAgua = Utiles_Convert_Entidad_TO.convierteObjetoTipoATO(servicioListas.getListaMaterialCajaAgua());
            List<TO_ObjetoTipo> listaMaterialesMarcoTapaConAgua = Utiles_Convert_Entidad_TO.convierteObjetoTipoATO(servicioListas.getListaMaterialesMarcoTapa());
            List<TO_ObjetoTipo> listaEstadoMarcoTapaConAgua = Utiles_Convert_Entidad_TO.convierteObjetoTipoATO(servicioListas.getListaEstadoMarcoTapa());
            List<TO_ObjetoTipo> listaMaterialConagua = Utiles_Convert_Entidad_TO.convierteObjetoTipoATO(servicioListas.getListaMaterialConagua());
            List<TO_ObjetoTipo> listaEstadoCajaAgua = Utiles_Convert_Entidad_TO.convierteObjetoTipoATO(servicioListas.getListaEstadoCajaAgua());
            List<TO_ObjetoTipo> listaExistenFugasConAgua = Utiles_Convert_Entidad_TO.convierteObjetoTipoATO(servicioListas.getListaExistenFugas());
            
            toFichaCatastralListas.setListaSituacionConAgua(listaSituacionConAgua);
            toFichaCatastralListas.setListaSituacionCajaAgua(listaSituacionCajaAgua);
            toFichaCatastralListas.setListaUbicacionConCajaAgua(listaUbicacionConCajaAgua);
            toFichaCatastralListas.setListaDiametroConAgua(listaDiametroConAgua);
            toFichaCatastralListas.setListaMarcoTapaConAgua(listaMarcoTapaConAgua);
            toFichaCatastralListas.setListaMaterialCajaConAgua(listaMaterialCajaConAgua);
            toFichaCatastralListas.setListaMaterialesMarcoTapaConAgua(listaMaterialesMarcoTapaConAgua);
            toFichaCatastralListas.setListaEstadoMarcoTapaConAgua(listaEstadoMarcoTapaConAgua);
            toFichaCatastralListas.setListaMaterialConagua(listaMaterialConagua);
            toFichaCatastralListas.setListaEstadoCajaAgua(listaEstadoCajaAgua);
            toFichaCatastralListas.setListaExistenFugasConAgua(listaExistenFugasConAgua);

            // DATOS DE CONEXION DESAGUE
            List<TO_ObjetoTipo> listaSituacionConDesague = Utiles_Convert_Entidad_TO.convierteObjetoTipoATO(servicioListas.getListaSituacionAgua());
            List<TO_ObjetoTipo> listaUbicacionCajaConDesa = Utiles_Convert_Entidad_TO.convierteObjetoTipoATO(servicioListas.getListaUbicacionCajaDesague());
            List<TO_ObjetoTipo> listaDiametroConDesa = Utiles_Convert_Entidad_TO.convierteObjetoTipoATO(servicioListas.getListaDiametroCodesa());
            List<TO_ObjetoTipo> listaMarcoTapaConDesague = Utiles_Convert_Entidad_TO.convierteObjetoTipoATO(servicioListas.getListaMarcoTapa());
            List<TO_ObjetoTipo> listaMaterialCajaConDesa = Utiles_Convert_Entidad_TO.convierteObjetoTipoATO(servicioListas.getListaMaterialCajaDesague());
            List<TO_ObjetoTipo> listaMaterialTapaConDesa = Utiles_Convert_Entidad_TO.convierteObjetoTipoATO(servicioListas.getListaMaterialTapaDesague());
            List<TO_ObjetoTipo> listaEstadoTapaConDesa = Utiles_Convert_Entidad_TO.convierteObjetoTipoATO(servicioListas.getListaEstadoTapaDesague());
            List<TO_ObjetoTipo> listaEstadoCajaDesague = Utiles_Convert_Entidad_TO.convierteObjetoTipoATO(servicioListas.getListaEstadoCajaDesague());
            
            toFichaCatastralListas.setListaSituacionConDesague(listaSituacionConDesague);
            toFichaCatastralListas.setListaUbicacionCajaConDesa(listaUbicacionCajaConDesa);
            toFichaCatastralListas.setListaDiametroConDesa(listaDiametroConDesa);
            toFichaCatastralListas.setListaMarcoTapaConDesague(listaMarcoTapaConDesague);
            toFichaCatastralListas.setListaMaterialCajaConDesa(listaMaterialCajaConDesa);
            toFichaCatastralListas.setListaMaterialTapaConDesa(listaMaterialTapaConDesa);
            toFichaCatastralListas.setListaEstadoTapaConDesa(listaEstadoTapaConDesa);
            toFichaCatastralListas.setListaEstadoCajaDesague(listaEstadoCajaDesague);
            
            // DATOS COMPLEMENTARIOS
            List<TO_ObjetoTipo> listaRespuestaBasica = Utiles_Convert_Entidad_TO.convierteObjetoTipoATO(servicioListas.getListaRespuestaBasica());
            List<TO_ObjetoTipo> listaTipoMaterialPista = Utiles_Convert_Entidad_TO.convierteObjetoTipoATO(servicioListas.getListaTipoMaterialPista());
            List<TO_ObjetoTipo> listaNivelPresionConAgua = Utiles_Convert_Entidad_TO.convierteObjetoTipoATO(servicioListas.getListaNivelPresion());
            
            toFichaCatastralListas.setListaRespuestaBasica(listaRespuestaBasica);
            toFichaCatastralListas.setListaTipoMaterialPista(listaTipoMaterialPista);
            toFichaCatastralListas.setListaNivelPresionConAgua(listaNivelPresionConAgua);
            
//            toFichaCatastralListas.setToSuministro(getFichaCatastralSuministro(tbSuministro));
//            toFichaCatastralListas.setToPredio(getFichaCatastralPredio(tbSuministro.getTbPredio()));
//            toFichaCatastralListas.setToCliente(getFichaCatastralCliente(new ArrayList<TbSuministroTitular>(tbSuministro.getTbSuministroTitularCollection())));
//            toFichaCatastralListas.setToMedidor(getFichaCatastralMedidor(s, numInscripcion));
//            toFichaCatastralListas.setLongitud(tbSuministro.getLongitud());
//            toFichaCatastralListas.setLatitud(tbSuministro.getLatitud());

        } catch (Exception e) {
            throw e;
        } finally {
            Sesion.cerrarSession(s);
        }
        return toFichaCatastralListas;
    }

    private TO_FichaCatastralSuministro getFichaCatastralSuministro(TbSuministro suministro) throws Exception {
        TO_FichaCatastralSuministro fSuministro = new TO_FichaCatastralSuministro();
        fSuministro.setIdTipoSuministroT(suministro.getIdTipoSuministroT());
        fSuministro.setIdTipoServicioT(suministro.getIdTipoServicioT());
        fSuministro.setIdCorrCategoriaPrincipal(suministro.getIdCorrCategoria());
        List<TO_UnidadUso> listUnidades = new ArrayList<TO_UnidadUso>();
        TO_UnidadUso touu;
        TbCategoria categoria;
        for (TbUnidadUso uu : suministro.getTbUnidadUsoCollection()) {
            touu = new TO_UnidadUso();
            categoria = uu.getTbCategoria();
            touu.setNumUnidadUso(uu.getNumUnidadUso());
            touu.setIdCategoria(categoria.getIdCorrCategoria());
            touu.setDescCategoria(categoria.getDescripcionCategoria());
            touu.setNumHabitantes(uu.getNumHabitantes());
            listUnidades.add(touu);
        }
        fSuministro.setListUnidadesUso(listUnidades);
        fSuministro.setToConexionAgua(getFichaCatastralConexionAgua(suministro.getTbConexionAgua()));
        fSuministro.setToConexionDesague(getFichaCatastralConexionDesague(suministro.getTbConexionDesague()));
        return fSuministro;
    }

    private TO_FichaCatastralPredio getFichaCatastralPredio(TbPredio predio) throws Exception {
        TO_FichaCatastralPredio fPredio = new TO_FichaCatastralPredio();
        TbManzanaPK manzanaPk = predio.getTbManzana().getTbManzanaPK();
        fPredio.setIdProvincia(manzanaPk.getIdProvincia());
        fPredio.setIdDistrito(manzanaPk.getIdDistrito());
        fPredio.setIdSector(manzanaPk.getIdSectorComercial());
        fPredio.setIdManzana(manzanaPk.getIdManzana());
        fPredio.setLote(predio.getLote());
        fPredio.setSublote(predio.getSublote());
        fPredio.setDescProvincia(servicioUsuario.getDescripcionProvincia(fPredio.getIdProvincia()));
        fPredio.setDescDistrito(servicioUsuario.getDescripcionDistrito(fPredio.getIdProvincia(), fPredio.getIdDistrito()));
        fPredio.setIdEstadoPredioT(predio.getIdEstadoPredioT());
        TbPredioComplementario tbPredioCompl = predio.getTbPredioComplementario();
        fPredio.setIdTipoMaterialConstruccionT(tbPredioCompl.getIdTipoMaterialConstruccionT());
        fPredio.setIdTipoReservorioT(tbPredioCompl.getIdTipoReservorioT());
        fPredio.setNumPisos(tbPredioCompl.getNumPisos());
        fPredio.setNumHabitantes(tbPredioCompl.getNumHabitantes());
        fPredio.setIdTipoHuertoJardinT(tbPredioCompl.getIdTipoHuertoJardinT());
        fPredio.setIdTipoPropiedadT(tbPredioCompl.getIdTipoPropiedadT());
        fPredio.setIdSituacionPredioT(tbPredioCompl.getIdSituacionPredioT());
        fPredio.setFlagHabitado(tbPredioCompl.getFlagHabitado());
        fPredio.setIdTipoAlcantarilladoT(tbPredioCompl.getIdTipoColectorDesT());
        fPredio.setFrontera(tbPredioCompl.getFrentera() == null ? null : new BigDecimal(tbPredioCompl.getFrentera()).setScale(2, BigDecimal.ROUND_HALF_UP));
        fPredio.setAreaLote(tbPredioCompl.getAreaLote() == null ? null : new BigDecimal(tbPredioCompl.getAreaLote()).setScale(2, BigDecimal.ROUND_HALF_UP));
        fPredio.setAreaConstruida(tbPredioCompl.getAreaConstruida() == null ? null : new BigDecimal(tbPredioCompl.getAreaConstruida()).setScale(2, BigDecimal.ROUND_HALF_UP));
        fPredio.setFlagTienePista(tbPredioCompl.getFlagTienePista());
        fPredio.setIdMaterialPistaT(tbPredioCompl.getIdTipoMaterialPistaT());
        fPredio.setFlagTieneVereda(tbPredioCompl.getFlagTienePista());
        fPredio.setFlagTienePiscina(tbPredioCompl.getFlagTienePista());
        fPredio.setIdNivelPresionT(tbPredioCompl.getIdNivelPresionT());
        fPredio.setFlagConexionAguaExternaInterior(tbPredioCompl.getFlagConexionAguaInterior());
        fPredio.setFlagConexionDesagueExternaInterior(tbPredioCompl.getFlagConexionDesagueInterior());
        fPredio.setFlagCasaSirveNegocio(tbPredioCompl.getFlagCasaSirveNegocio());
        fPredio.setFlagAreaNegocioTienePuntoAgua(tbPredioCompl.getFlagAreaNegocioPuntoAgua());
        TbPredioDireccion tbDireccion = predio.getTbPredioDireccion();
        System.out.println("tbDireccion: " + tbDireccion.toString());
        TO_PredioDireccion direccion = new TO_PredioDireccion();
        direccion.setIdProvincia(tbDireccion.getIdProvincia());
        direccion.setDescProvincia(servicioUsuario.getDescripcionProvincia(tbDireccion.getIdProvincia()));       
        direccion.setIdDistrito(tbDireccion.getIdDistrito());
        direccion.setDescDistrito(servicioUsuario.getDescripcionDistrito(tbDireccion.getIdProvincia(), tbDireccion.getIdDistrito()));
        direccion.setNumZona(tbDireccion.getTbZona().getNumZona());
        direccion.setNumVia(tbDireccion.getTbVia().getNumVia());
        direccion.setManzana(tbDireccion.getManzana());
        direccion.setLote(tbDireccion.getLote());
        direccion.setNumero(tbDireccion.getNumero());
        direccion.setPiso(tbDireccion.getPiso());
        direccion.setReferencia(tbDireccion.getReferencia());
        direccion.setDireccionCompleta(predio.getDireccionPredioConjunta());
        fPredio.setToPredioDireccion(direccion);
        return fPredio;
    }

    private TO_FichaCatastralCliente getFichaCatastralCliente(List<TbSuministroTitular> responsables) throws Exception {
        TO_FichaCatastralCliente fCliente = new TO_FichaCatastralCliente();
        TbSuministroTitular propietario = null;
        for (TbSuministroTitular tit : responsables) {
            if (Parametro.IdTipoResponsableT_PROPIETARIO.compare(tit.getIdTipoResponsableT())) {
                propietario = tit;
                break;
            }
        }
        if (propietario != null) {
            TbCliente cliente = propietario.getTbCliente();
            TbClientePK clientePk = cliente.getTbClientePK();
            fCliente.setIdTipoDocT(clientePk.getIdTipoDocumentoT());
            fCliente.setIdCliente(clientePk.getIdCliente());
            fCliente.setNombres(cliente.getNombreCliente());
            fCliente.setApellidoPaterno(cliente.getApellidoPaterno());
            fCliente.setApellidoMaterno(cliente.getApellidoMaterno());
            fCliente.setRazonSocial(cliente.getNombreCompleto());
            fCliente.setIdTipoResponsableT(propietario.getIdTipoResponsableT());
            fCliente.setTelefono(cliente.getTelefonoCliente());
            fCliente.setCelular(cliente.getCelularCliente());
            fCliente.setEmail(cliente.getEmailCliente());
        }
        return fCliente;
    }

    private TO_Medidor getFichaCatastralMedidor(Session s, Long numInscripcion) throws Exception {
        TO_Medidor toMedidor = null;
        TbClienteMedidorHistorico ultMovimiento = administrarMedidorDAOLocal.obtenerUltimoDetalleClienteMedidor(s, numInscripcion);
        TbMedidor medidor;
        if (ultMovimiento != null && ultMovimiento.getVigente()) {
            toMedidor = new TO_Medidor();
            medidor = ultMovimiento.getTbMedidor();
            toMedidor.setIdMedidor(medidor.getIdMedidor());
            toMedidor.setIdDiametroMedidorT(medidor.getIdDiametroT());
            toMedidor.setIdEstadoMedidorT(medidor.getIdEstadoConservacionT());
            toMedidor.setIdMarcaMedidor(medidor.getTbModeloMarca().getTbMarca().getIdMarca());
            toMedidor.setIdSeguridadMedidorT(medidor.getIdSeguridadMedidorT());
            toMedidor.setIdPosicionMedidorT(medidor.getIdPosicionMedidorT());
            toMedidor.setIdLlavesPasoT(medidor.getIdLlavesPasoT());
        }
        return toMedidor;
    }

    private TO_ConexionAgua getFichaCatastralConexionAgua(TbConexionAgua conAgua) throws Exception {
        TO_ConexionAgua toConexionAgua = null;
        if (conAgua != null) {
            toConexionAgua = new TO_ConexionAgua();
            toConexionAgua.setIdSituConAgua(conAgua.getIdSituacionConaguaT());
            toConexionAgua.setIdUbiCajaAgua(conAgua.getIdUbicacionCajaAguaT());
            toConexionAgua.setIdDiametroConAgua(conAgua.getIdDiametroConaguaT());
            toConexionAgua.setIdMaterialCajaAgua(conAgua.getIdMaterialCajaAguaT());
            toConexionAgua.setIdMaterialConAgua(conAgua.getIdMaterialConaguaT());
            toConexionAgua.setIdMarcoTapaT(conAgua.getIdMarcoTapaT());
            toConexionAgua.setIdTipoAbasteAgua(conAgua.getIdTipoAbastecimientoAguaT());
            toConexionAgua.setIdMaterialMarcoTapaT(conAgua.getIdMaterialMarcoTapaT());
            toConexionAgua.setIdEstadoMarcoTapaT(conAgua.getIdEstadoMarcoTapaT());
            toConexionAgua.setIdEstadoCajaAguaT(conAgua.getIdEstadoCajaAguaT());
            toConexionAgua.setDistanciaExtremoIzqCaja((conAgua.getDistanciaCajaIzquierdaDerecha() == null ? null : conAgua.getDistanciaCajaIzquierdaDerecha().setScale(2, BigDecimal.ROUND_HALF_UP)));
            toConexionAgua.setDistanciaFronteraCaja((conAgua.getDistanciaCajaDentroFuera() == null ? null : conAgua.getDistanciaCajaDentroFuera().setScale(2, BigDecimal.ROUND_HALF_UP)));
        }
        return toConexionAgua;
    }

    private TO_ConexionDesague getFichaCatastralConexionDesague(TbConexionDesague conDesa) throws Exception {
        TO_ConexionDesague toConexionDesague = null;
        if (conDesa != null) {
            toConexionDesague = new TO_ConexionDesague();
            toConexionDesague.setIdSituCodesa(conDesa.getIdSituacionCodesaT());
            toConexionDesague.setIdDiametroCodesa(conDesa.getIdDiametroCodesaT());
            toConexionDesague.setIdUbiCajaDesague(conDesa.getIdUbicacionCajaDesagueT());
            toConexionDesague.setIdMaterialCajaDesague(conDesa.getIdMaterialCajaDesagueT());
            toConexionDesague.setIdMarcoTapaT(conDesa.getIdMarcoTapaT());
            toConexionDesague.setIdMaterialTapaT(conDesa.getIdMaterialTapaT());
            toConexionDesague.setIdEstadoTapaT(conDesa.getIdEstadoTapaT());
            toConexionDesague.setIdEstadoCajaDesagueT(conDesa.getIdEstadoCajaDesagueT());
            toConexionDesague.setDistanciaExtremoIzqCaja((conDesa.getDistanciaCajaIzquierdaDerecha() == null ? null : conDesa.getDistanciaCajaIzquierdaDerecha().setScale(2, BigDecimal.ROUND_HALF_UP)));
            toConexionDesague.setDistanciaFronteraCaja((conDesa.getDistanciaCajaDentroFuera() == null ? null : conDesa.getDistanciaCajaDentroFuera().setScale(2, BigDecimal.ROUND_HALF_UP)));
        }
        return toConexionDesague;
    }

    @Override
    public void guardarFichaCatastral(TO_FichaCatastral toFicha) throws Exception {
        Session s = null;
        Transaction tx = null;
        Fecha now;
        TbUsuario operador;
        try {
            s = Sesion.getSesionComercial();
            tx = s.beginTransaction();
            tx.begin();
            TbSuministro tbSuministro = null;
            if (toFicha.getNumInscripcion() != null) {
                tbSuministro = administrarSuministroDAOLocal.buscarSuministro(s, toFicha.getNumInscripcion());
                if (tbSuministro == null) {
                    throw new ExceptionAdministrarSuministro("SUMINISTRO NO EXISTE");
                }
                servicioUsuario.verificarUsuarioProvDist(tbSuministro.getIdProvincia(), tbSuministro.getIdDistrito());
            }
            now = new Fecha();
            operador = servicioUsuario.getUsuario();
            TbFichaCatastral tbFicha = getTbFichaCatastral(tbSuministro, toFicha, now, operador);
            administrarSuministroDAOLocal.registrarFichaCatastral(s, tbFicha, getTbFichaCatastralCliente(toFicha.getToCliente()), getTbFichaCatastralPredio(toFicha.getToPredio()),
                    getTbFichaCatastralPredioDireccion(toFicha.getToPredio()), getTbFichaCatastralSuministro(toFicha.getToSuministro()), getListTbFichaCatastralUnidadUso(toFicha.getToSuministro().getListUnidadesUso()),
                    getTbFichaCatastralMedidor(toFicha.getToMedidor()), getTbFichaCatastralConexionAgua(toFicha.getToSuministro().getToConexionAgua()), getTbFichaCatastralConexionDesague(toFicha.getToSuministro().getToConexionDesague()), getTbFichaCatastralCroquis(toFicha.getCroquis()));
            if (toFicha.getNumInscripcion() != null) {
                registrarComportamientoComercialFichaCatastral(s, tbSuministro, tbFicha, operador, now);
                actualizarCamposFichaEnSisgeco(s, tbSuministro, tbFicha, operador, now);
            }
            tx.commit();
            toFicha.setIdCorrFicha(tbFicha.getIdCorrFicha());
        } catch (Exception e) {
            if (tx != null) {
                tx.rollback();
            }
            throw e;
        } finally {
            Sesion.cerrarSession(s);
        }
    }

    private TbFichaCatastral getTbFichaCatastral(TbSuministro tbSuministro, TO_FichaCatastral toFicha, Fecha now, TbUsuario operador) throws Exception {
        TbFichaCatastral tbFicha = new TbFichaCatastral();
        tbFicha.setTbSuministro(tbSuministro);
        tbFicha.setFechaEncuesta(new Fecha(toFicha.getFechaEncuesta()).getDate());
        tbFicha.setIdProvincia(toFicha.getIdProvincia());
        tbFicha.setIdDistrito(toFicha.getIdDistrito());
        tbFicha.setIdSectorComercial(toFicha.getIdSector());
        tbFicha.setIdManzana(toFicha.getIdManzana());
        tbFicha.setLote(toFicha.getLote());
        tbFicha.setSublote(toFicha.getSublote());
        tbFicha.setFlagAnulada(false);
        tbFicha.setIdEncuestador(toFicha.getIdEncuestador());
        tbFicha.setIdSupervisor(toFicha.getIdSupervisor());
        tbFicha.setFechaSupervision(new Fecha(toFicha.getFechaSupervision()).getDate());
        tbFicha.setIdUsuarioRegistro(operador.getIdUsuario());
        tbFicha.setFechaRegistro(now.getDate());
        tbFicha.setObservaciones(toFicha.getObservaciones());
        tbFicha.setIdProvinciaNuevo(toFicha.getIdProvinciaNuevo());
        tbFicha.setIdDistritoNuevo(toFicha.getIdDistritoNuevo());
        tbFicha.setIdSectorNuevo(toFicha.getIdSectorNuevo());
        tbFicha.setIdManzanaNuevo(toFicha.getIdManzanaNuevo());
        tbFicha.setLoteNuevo(toFicha.getLoteNuevo());
        tbFicha.setSubloteNuevo(toFicha.getSubloteNuevo());
        tbFicha.setFechaSupervision(new Fecha(toFicha.getFechaSupervision()).getDate());
        tbFicha.setNumeroFicha(toFicha.getNumeroFicha());
//    if(tbSuministro!=null){
//        tbFicha.setIdSectorAgua;tbSuministro.get
//    tbFicha.setIdSectorDesague;
//    tbFicha.setNumRutaLectura;
//    tbFicha.setNumSecuenciaLectura;
//    tbFicha.setNumRutaReparto;
//    tbFicha.setIdCiclo;
//    }
        tbFicha.setIdTipoDocumentoEntrevistadoT(toFicha.getIdTipoDocumentoEntrevistadoT());
        tbFicha.setNumDocumentoEntrevistado(toFicha.getNumDocumentoEntrevistado());
        tbFicha.setIdTipoResponsableEntrevistadoT(toFicha.getIdTipoResponsableEntrevistadoT());
        tbFicha.setNombresEntrevistado(toFicha.getNombresEntrevistado());
        tbFicha.setApellidoPaternoEntrevistado(toFicha.getApellidoPaternoEntrevistado());
        tbFicha.setApellidoMaternoEntrevistado(toFicha.getApellidoMaternoEntrevistado());
        tbFicha.setIdTipoObservacionT(toFicha.getIdTipoObservacionT());
        tbFicha.setNumInscripcionNuevo(toFicha.getNumInscripcionNuevo());
        tbFicha.setLatitud(toFicha.getLatitud());
        tbFicha.setLongitud(toFicha.getLongitud());
        return tbFicha;
    }

    private TbFichaCatastralCliente getTbFichaCatastralCliente(TO_FichaCatastralCliente toFichaCliente) {
        TbFichaCatastralCliente tbFichaCliente = new TbFichaCatastralCliente();
        tbFichaCliente.setIdTipoDocumentoT(toFichaCliente.getIdTipoDocT());
        tbFichaCliente.setIdCliente(toFichaCliente.getIdCliente());
        tbFichaCliente.setIdTipoResponsableT(toFichaCliente.getIdTipoResponsableT());
        tbFichaCliente.setTelefonoCliente(toFichaCliente.getTelefono());
        tbFichaCliente.setCelularCliente(toFichaCliente.getCelular());
        tbFichaCliente.setEmailCliente(toFichaCliente.getEmail().toLowerCase());
        tbFichaCliente.setFlagNombresActualizados(toFichaCliente.getFlagNombresActualizados());
        if (Parametro.IdTipoDocumentoT_RUC.compare(toFichaCliente.getIdTipoDocT())) {
            tbFichaCliente.setNombreCliente(toFichaCliente.getRazonSocial());
        } else {
            tbFichaCliente.setNombreCliente(toFichaCliente.getNombres());
            tbFichaCliente.setApellidoPaterno(toFichaCliente.getApellidoPaterno());
            tbFichaCliente.setApellidoMaterno(toFichaCliente.getApellidoMaterno());
        }
        return tbFichaCliente;
    }

    private TbFichaCatastralPredio getTbFichaCatastralPredio(TO_FichaCatastralPredio toFichaPredio) {
        TbFichaCatastralPredio tbFichaPredio = new TbFichaCatastralPredio();
        tbFichaPredio.setIdEstadoPredioT(toFichaPredio.getIdEstadoPredioT());
        tbFichaPredio.setIdTipoPropiedadT(toFichaPredio.getIdTipoPropiedadT());
        tbFichaPredio.setIdTipoMaterialConstruccionT(toFichaPredio.getIdTipoMaterialConstruccionT());
        tbFichaPredio.setIdTipoReservorioT(toFichaPredio.getIdTipoReservorioT());
        tbFichaPredio.setNumHabitantes(toFichaPredio.getNumHabitantes());
        tbFichaPredio.setNumPisos(toFichaPredio.getNumPisos());
        tbFichaPredio.setFlagHabitado(toFichaPredio.isFlagHabitado());
        tbFichaPredio.setIdSituacionPredioT(toFichaPredio.getIdSituacionPredioT());
        tbFichaPredio.setIdTipoAlcantarilladoT(toFichaPredio.getIdTipoAlcantarilladoT());
        tbFichaPredio.setIdTipoHuertoJardinT(toFichaPredio.getIdTipoHuertoJardinT());
        tbFichaPredio.setFlagTienePista(toFichaPredio.getFlagTienePista());
        tbFichaPredio.setIdMaterialPistaT(toFichaPredio.getIdMaterialPistaT());
        tbFichaPredio.setFlagTieneVereda(toFichaPredio.getFlagTieneVereda());
        tbFichaPredio.setFlagTienePiscina(toFichaPredio.getFlagTienePiscina());
        tbFichaPredio.setIdNivelPresionT(toFichaPredio.getIdNivelPresionT());
        tbFichaPredio.setFlagConexionAguaExternaInterior(toFichaPredio.getFlagConexionAguaExternaInterior());
        tbFichaPredio.setFlagConexionDesagueExternaInterior(toFichaPredio.getFlagConexionDesagueExternaInterior());
        tbFichaPredio.setFlagCasaSirveNegocio(toFichaPredio.getFlagCasaSirveNegocio());
        tbFichaPredio.setFlagAreaNegocioTienePuntoAgua(toFichaPredio.getFlagAreaNegocioTienePuntoAgua());
        tbFichaPredio.setFrontera(toFichaPredio.getFrontera());
        tbFichaPredio.setAreaLote(toFichaPredio.getAreaLote());
        tbFichaPredio.setAreaConstruida(toFichaPredio.getAreaConstruida());
        tbFichaPredio.setIdTipoAbastecimientoT(toFichaPredio.getIdTipoAbastecimientoT());
        return tbFichaPredio;
    }

    private TbFichaCatastralPredioDireccion getTbFichaCatastralPredioDireccion(TO_FichaCatastralPredio toFichaPredio) {
        TbFichaCatastralPredioDireccion tbFichaDireccion = new TbFichaCatastralPredioDireccion();
        TO_PredioDireccion toDireccion = toFichaPredio.getToPredioDireccion();
        tbFichaDireccion.setIdProvincia(toDireccion.getIdProvincia());
        tbFichaDireccion.setIdDistrito(toDireccion.getIdDistrito());
        tbFichaDireccion.setNumZona(toDireccion.getNumZona());
        tbFichaDireccion.setNumVia(toDireccion.getNumVia());
        tbFichaDireccion.setManzana(toDireccion.getManzana());
        tbFichaDireccion.setLote(toDireccion.getLote());
        tbFichaDireccion.setNumero(toDireccion.getNumero());
        tbFichaDireccion.setPiso(toDireccion.getPiso());
        tbFichaDireccion.setReferencia(toDireccion.getReferencia());
        tbFichaDireccion.setBlock(toDireccion.getBlock());
        tbFichaDireccion.setNumeroMunicipal(toDireccion.getNumeroMunicipal());
        tbFichaDireccion.setDireccionConjunta(toDireccion.getDireccionCompleta());
        return tbFichaDireccion;
    }

    private List<TbFichaCatastralUnidadUso> getListTbFichaCatastralUnidadUso(List<TO_UnidadUso> listaUnidades) {
        List<TbFichaCatastralUnidadUso> listTbUnidades = new ArrayList<TbFichaCatastralUnidadUso>();
        TbFichaCatastralUnidadUso unidad;
        for (TO_UnidadUso uu : listaUnidades) {
            unidad = new TbFichaCatastralUnidadUso();
            unidad.setNumUnidadUso(uu.getFlagNueva() ? null : uu.getNumUnidadUso());
            unidad.setIdCorrCategoria(uu.getIdCategoria().intValue());
            unidad.setNumHabitantes(uu.getNumHabitantes());
            unidad.setTipoUso(uu.getTipoUso());
            unidad.setPiso(uu.getPiso());
            unidad.setPuntosAgua(uu.getPuntosAgua());
            unidad.setComplemento(uu.getComplemento());
            unidad.setFlagNueva(uu.getFlagNueva() == null ? Boolean.FALSE : uu.getFlagNueva());
            listTbUnidades.add(unidad);
        }
        return listTbUnidades;
    }

    private TbFichaCatastralMedidor getTbFichaCatastralMedidor(TO_Medidor toMedidor) {
        TbFichaCatastralMedidor tbMedidor = null;
        if (toMedidor.getIdMedidor() != null) {
            tbMedidor = new TbFichaCatastralMedidor();
            tbMedidor.setIdMedidor(toMedidor.getIdMedidor());
            tbMedidor.setIdDiametroMedidorT(toMedidor.getIdDiametroMedidorT());
            tbMedidor.setIdEstadoConservacionT(toMedidor.getIdEstadoMedidorT());
            tbMedidor.setIdMarca(toMedidor.getIdMarcaMedidor());
            tbMedidor.setIdLlavesPasoT(toMedidor.getIdLlavesPasoT());
            tbMedidor.setIdSeguridadMedidorT(toMedidor.getIdSeguridadMedidorT());
            tbMedidor.setIdPosicionMedidorT(toMedidor.getIdPosicionMedidorT());
            tbMedidor.setLecturaMedidor(toMedidor.getLectura());
            tbMedidor.setFlagNumeroMedidorIlegible(toMedidor.getFlagNumeroMedidorIlegible() == null ? Boolean.FALSE : toMedidor.getFlagNumeroMedidorIlegible());
            tbMedidor.setFlagLecturaIlegible(toMedidor.getFlagLecturaIlegible() == null ? Boolean.FALSE : toMedidor.getFlagLecturaIlegible());
            tbMedidor.setFlagTieneMedidor(Boolean.TRUE);
        }
        return tbMedidor;
    }

    private TbFichaCatastralConexionAgua getTbFichaCatastralConexionAgua(TO_ConexionAgua toConexionAgua) {
        TbFichaCatastralConexionAgua tbFichaCatastralConexionAgua = null;
        if (toConexionAgua != null) {
            tbFichaCatastralConexionAgua = new TbFichaCatastralConexionAgua();
            tbFichaCatastralConexionAgua.setIdSituacionConaguaT(toConexionAgua.getIdSituConAgua());
            tbFichaCatastralConexionAgua.setIdDiametroConaguaT(toConexionAgua.getIdDiametroConAgua());
            tbFichaCatastralConexionAgua.setIdMaterialConaguaT(toConexionAgua.getIdMaterialConAgua());
            tbFichaCatastralConexionAgua.setIdMarcoTapaT(toConexionAgua.getIdMarcoTapaT());
            tbFichaCatastralConexionAgua.setIdUbicacionCajaAguaT(toConexionAgua.getIdUbiCajaAgua());
            tbFichaCatastralConexionAgua.setIdMaterialCajaAguaT(toConexionAgua.getIdMaterialCajaAgua());
            tbFichaCatastralConexionAgua.setIdMaterialMarcoTapaT(toConexionAgua.getIdMaterialMarcoTapaT());
            tbFichaCatastralConexionAgua.setIdEstadoMarcoTapaT(toConexionAgua.getIdEstadoMarcoTapaT());
            tbFichaCatastralConexionAgua.setIdExistenFugasT(toConexionAgua.getIdExistenFugasT());
            tbFichaCatastralConexionAgua.setIdNivelPresionT(toConexionAgua.getIdNivelPresionT());
            tbFichaCatastralConexionAgua.setDistanciaExtremoIzqCaja(toConexionAgua.getDistanciaExtremoIzqCaja());
            tbFichaCatastralConexionAgua.setDistanciaFronteraCaja(toConexionAgua.getDistanciaFronteraCaja());
            tbFichaCatastralConexionAgua.setIdSituacionCajaAguaT(toConexionAgua.getIdSituacionCajaAguaT());
            tbFichaCatastralConexionAgua.setIdEstadoCajaAguaT(toConexionAgua.getIdEstadoCajaAguaT());
            tbFichaCatastralConexionAgua.setFlagCajaVisible(toConexionAgua.getFlagCajaVisible());
        }
        return tbFichaCatastralConexionAgua;
    }

    private TbFichaCatastralConexionDesague getTbFichaCatastralConexionDesague(TO_ConexionDesague toConexionDesague) {
        TbFichaCatastralConexionDesague tbConexionDesague = null;
        if (toConexionDesague != null) {
            tbConexionDesague = new TbFichaCatastralConexionDesague();
            tbConexionDesague.setIdSituacionCodesaT(toConexionDesague.getIdSituCodesa());
            tbConexionDesague.setIdDiametroCodesaT(toConexionDesague.getIdDiametroCodesa());
            tbConexionDesague.setIdUbicacionCajaDesagueT(toConexionDesague.getIdUbiCajaDesague());
            tbConexionDesague.setIdMaterialCajaDesagueT(toConexionDesague.getIdMaterialCajaDesague());
            tbConexionDesague.setIdMaterialTapaT(toConexionDesague.getIdMaterialTapaT());
            tbConexionDesague.setIdEstadoTapaT(toConexionDesague.getIdEstadoTapaT());
            tbConexionDesague.setDistanciaExtremoIzqCaja(toConexionDesague.getDistanciaExtremoIzqCaja());
            tbConexionDesague.setDistanciaFronteraCaja(toConexionDesague.getDistanciaFronteraCaja());
            tbConexionDesague.setIdMarcoTapaT(toConexionDesague.getIdMarcoTapaT());
            tbConexionDesague.setIdEstadoCajaDesagueT(toConexionDesague.getIdEstadoCajaDesagueT());
            tbConexionDesague.setFlagAtorosFugas(toConexionDesague.getFlagAtorosFugas() == null ? Boolean.FALSE : toConexionDesague.getFlagAtorosFugas());
            tbConexionDesague.setFlagPoseeTrampaGrasa(toConexionDesague.getFlagPoseeTrampaGrasa() == null ? Boolean.FALSE : toConexionDesague.getFlagPoseeTrampaGrasa());
            tbConexionDesague.setIdLocalizacionTrampaGrasa(toConexionDesague.getIdLocalizacionTrampaGrasa());
            tbConexionDesague.setFlagPuntoMuestreo(toConexionDesague.getFlagPuntoMuestreo() == null ? Boolean.FALSE : toConexionDesague.getFlagPuntoMuestreo());
            tbConexionDesague.setIdLocalizacionPuntoMuestreo(toConexionDesague.getIdLocalizacionPuntoMuestreo());
            tbConexionDesague.setIdCiuu(toConexionDesague.getIdCiuu());
            tbConexionDesague.setDescripcionCiuu(toConexionDesague.getDescripcionCiuu());
            tbConexionDesague.setRazonSocial(toConexionDesague.getRazonSocial());
            tbConexionDesague.setActividades(toConexionDesague.getActividades());
            tbConexionDesague.setFlagCajaVisible(toConexionDesague.getFlagCajaVisible());
        }
        return tbConexionDesague;
    }

    private TbFichaCatastralSuministro getTbFichaCatastralSuministro(TO_FichaCatastralSuministro toSuministro) {
        TbFichaCatastralSuministro tbSuministro = null;
        if (!toSuministro.getIdTipoSuministroT().equals("") || !toSuministro.getIdTipoServicioT().equals("") || toSuministro.getIdCorrCategoriaPrincipal() != null) {
            tbSuministro = new TbFichaCatastralSuministro();
            tbSuministro.setIdTipoSuministroT(toSuministro.getIdTipoSuministroT());
            tbSuministro.setIdTipoServicioT(toSuministro.getIdTipoServicioT());
            tbSuministro.setIdCorrCategoriaPrincipal(toSuministro.getIdCorrCategoriaPrincipal());
        }
        return tbSuministro;
    }

    private TbFichaCatastralCroquis getTbFichaCatastralCroquis(String croquis) {
        TbFichaCatastralCroquis tbFichaCatastralCroquis = new TbFichaCatastralCroquis();
        tbFichaCatastralCroquis.setImagenCroquis(croquis);
        return tbFichaCatastralCroquis;
    }

    private void registrarComportamientoComercialFichaCatastral(Session s, TbSuministro tbSuministro, TbFichaCatastral tbFicha, TbUsuario tbUsuario, Fecha now) {
        TbComportamientoComercial comportamientoComercial = new TbComportamientoComercial();
        comportamientoComercial.setDescripcion("SE REGISTRÓ FICHA CATASTRAL Nro " + tbFicha.getIdCorrFicha() + ", POR USUARIO " + tbUsuario.getIdUsuario() + " - " + tbUsuario.getNombreCalculado());
        comportamientoComercial.setFechaProceso(now.getDate());
        comportamientoComercial.setIdTipoAnexo(Parametro.IdAnexo_REGISTRAR_FICHA_CATASTRAL.getVal());
        comportamientoComercial.setNumAnexo(tbFicha.getIdCorrFicha().toString());
        comportamientoComercial.setTbSuministro(tbSuministro);
        comportamientoComercial.setIdUsuarioRegistro(tbUsuario.getIdUsuario());
        s.save(comportamientoComercial);
        s.flush();
    }

    private void actualizarCamposFichaEnSisgeco(Session s, TbSuministro tbSuministro, TbFichaCatastral tbFicha, TbUsuario tbUsuario, Fecha now) {
        TbComportamientoComercial comportamientoComercial = new TbComportamientoComercial();
        String sql = "select * from sp_actualizar_campos_ficha_en_sisgeco(?)";
        String respuesta = (String) s.createSQLQuery(sql).setLong(0, tbFicha.getIdCorrFicha()).uniqueResult();
        comportamientoComercial.setDescripcion("SE ACTUALIZARON DATOS EN SISGECO DESDE FICHA CATASTRAL Nro: " + tbFicha.getIdCorrFicha() + ", POR USUARIO " + tbUsuario.getIdUsuario() + " - " + tbUsuario.getNombreCalculado());
        comportamientoComercial.setFechaProceso(now.getDate());
        comportamientoComercial.setIdTipoAnexo(Parametro.IdAnexo_ACTUALIZAR_DATOS_SISGECO_DESDE_FICHA_CATASTRAL.getVal());
        comportamientoComercial.setNumAnexo(tbFicha.getIdCorrFicha().toString());
        comportamientoComercial.setTbSuministro(tbSuministro);
        comportamientoComercial.setIdUsuarioRegistro(tbUsuario.getIdUsuario());
        s.save(comportamientoComercial);
    }

    @Override
    public void guardarDireccionRepartoRecibo(long numInscripcion, String direccionReparto) throws Exception {
        Session s = null;
        Transaction tx = null;
        String anteriorDireccionReparto = "";
        try {
            s = Sesion.getSesionComercial();
            tx = s.beginTransaction();
            tx.begin();
            TbSuministro tbSuministro = (TbSuministro) s.createCriteria(TbSuministro.class).add(Restrictions.eq("numInscripcion", numInscripcion))
                    .uniqueResult();

            if (tbSuministro != null) {
                anteriorDireccionReparto = tbSuministro.getDireccionRepartoRecibo();
                if (direccionReparto.equals(anteriorDireccionReparto)) {
                    throw new ExceptionComercial("NO SE ENCONTRÓ DIFERENCIA EN DIRECCIÓN DE REPARTO");
                }

                tbSuministro.setDireccionRepartoRecibo(direccionReparto);
                s.update(tbSuministro);
                s.flush();

                TbComportamientoComercial tbComportamientoComercial = new TbComportamientoComercial();
                tbComportamientoComercial.setTbSuministro(tbSuministro);
                tbComportamientoComercial.setFechaProceso(new Fecha().getDate());
                tbComportamientoComercial.setIdTipoAnexo(Parametro.IdAnexo_ACTUALIZAR_DIRECCION_REPARTO_RECIBO.getVal());
                tbComportamientoComercial.setNumAnexo(servicioUsuario.getDniUsuario());
                tbComportamientoComercial.setIdUsuarioRegistro(servicioUsuario.getDniUsuario());
                tbComportamientoComercial.setDescripcion("SE CAMBIÓ DIRECCIÓN DE REPARTO RECIBO DE: '" + anteriorDireccionReparto + "' A: '" + direccionReparto + "'");
                s.save(tbComportamientoComercial);
                s.flush();
            }
            tx.commit();
        } catch (Exception e) {
            if (tx != null) {
                tx.rollback();
            }
            throw e;
        } finally {
            Sesion.cerrarSession(s);
        }
    }

    @Override
    public Boolean verificarSuministroEstaGeorreferenciado(Long numSuministro, Session s) throws Exception {
        Boolean suministroEstaGeorreferenciado = Boolean.parseBoolean(s.createSQLQuery("select * from sp_cat_suministro_esta_georreferenciado(?);")
                .setLong(0, numSuministro)
                .uniqueResult()
                .toString());
        return suministroEstaGeorreferenciado;
    }

    public void agregarSeguimientoRespuestaCambioTitular(Session s, TbSolicitudServicio tbSolicitudServicio, TbSeguimientoSolicitudServicio tbSeguimientoSolicitudServicioUltimo, Boolean rpta, Date fechaProceso, String razon) {
        TbSeguimientoSolicitudServicio tbSeguimientoSolicitudServicio = new TbSeguimientoSolicitudServicio();
        tbSeguimientoSolicitudServicio.setTbSolicitudServicio(tbSolicitudServicio);
        tbSeguimientoSolicitudServicio.setFechaTareaRealizada(fechaProceso);
        tbSeguimientoSolicitudServicio.setIdAreaActualT(tbSeguimientoSolicitudServicioUltimo.getIdAreaSiguienteT());
        tbSeguimientoSolicitudServicio.setTareaAreaActual("EL CAMBIO DE NOMBRE FUE " + (rpta ? "ACEPTADO" : "RECHAZADO") + ". RAZÓN: " + razon);
        tbSeguimientoSolicitudServicio.setIdAreaSiguienteT(Parametro.IdArea_COMERCIALIZACION.getVal());
        tbSeguimientoSolicitudServicio.setTareaAreaSiguiente("SEGUIR CON EL PROCESO. (DERIVACIÓN AUTOMÁTICA)");
        tbSeguimientoSolicitudServicio.setFechaSeguimiento(fechaProceso);
        tbSeguimientoSolicitudServicio.setIdUsuario(Parametro.idUsuarioSistema_USUARIO_SISTEMA_1.getVal());
        s.save(tbSeguimientoSolicitudServicio);
        s.flush();

        tbSolicitudServicio.setNumSeguimientoUlt(tbSeguimientoSolicitudServicio.getNumSeguimiento());
        tbSolicitudServicio.setFechaSeguimientoUlt(fechaProceso);
        s.update(tbSolicitudServicio);
        s.flush();
    }

    private void registrarComportamientoDarRespuestaCambioTitular(Session s, TbSolicitudServicio tbSolicitudServicio, Boolean rpta, Date fechaProceso) {
        TbComportamientoComercial comportamientoComercial = new TbComportamientoComercial();
        comportamientoComercial.setDescripcion("SOLICITUD DE CAMBIO DE TITULAR Nro " + tbSolicitudServicio.getNumSolicitud() + " FUE " + (rpta ? "ACEPTADO" : "RECHAZADO") + " POR USUARIO " + servicioUsuario.getDniUsuario() + " - " + servicioUsuario.getUsuarioLogueado());
        comportamientoComercial.setFechaProceso(fechaProceso);
        comportamientoComercial.setIdTipoAnexo(Parametro.IdAnexo_RESPUESTA_CAMBIO_TITULAR.getVal());
        comportamientoComercial.setNumAnexo(tbSolicitudServicio.getNumSolicitud().toString());
        comportamientoComercial.setIdUsuarioRegistro(servicioUsuario.getDniUsuario());
        comportamientoComercial.setTbSuministro(tbSolicitudServicio.getTbSuministro());
        s.save(comportamientoComercial);
        s.flush();
    }

    public void agregarSeguimientoEjecutarCambioTitular(Session s, TbSolicitudServicio tbSolicitudServicioConfimacion, TbSeguimientoSolicitudServicio tbSeguimientoSolicitudServicioConfirmacionUltimo, String descripcionEjecucionCambioTirular, Date fechaProceso) {
        TbSeguimientoSolicitudServicio tbSeguimientoSolicitudServicio = new TbSeguimientoSolicitudServicio();
        tbSeguimientoSolicitudServicio.setTbSolicitudServicio(tbSolicitudServicioConfimacion);
        tbSeguimientoSolicitudServicio.setFechaTareaRealizada(fechaProceso);
        tbSeguimientoSolicitudServicio.setIdAreaActualT(tbSeguimientoSolicitudServicioConfirmacionUltimo.getIdAreaSiguienteT());
        tbSeguimientoSolicitudServicio.setTareaAreaActual(descripcionEjecucionCambioTirular);
        tbSeguimientoSolicitudServicio.setIdAreaSiguienteT(Parametro.IdArea_COMERCIALIZACION.getVal());
        tbSeguimientoSolicitudServicio.setTareaAreaSiguiente("INFORMAR A CLIENTE. (DERIVACIÓN AUTOMÁTICA)");
        tbSeguimientoSolicitudServicio.setFechaSeguimiento(fechaProceso);
        tbSeguimientoSolicitudServicio.setIdUsuario(Parametro.idUsuarioSistema_USUARIO_SISTEMA_1.getVal());
        s.save(tbSeguimientoSolicitudServicio);
        s.flush();

        tbSeguimientoSolicitudServicioConfirmacionUltimo = administrarSolicitudesDAOLocal.buscarUltimoSeguimientoSolicitudServicio(s, tbSolicitudServicioConfimacion.getNumSolicitud());
        tbSeguimientoSolicitudServicio = new TbSeguimientoSolicitudServicio();
        tbSeguimientoSolicitudServicio.setTbSolicitudServicio(tbSolicitudServicioConfimacion);
        tbSeguimientoSolicitudServicio.setFechaTareaRealizada(fechaProceso);
        tbSeguimientoSolicitudServicio.setIdAreaActualT(tbSeguimientoSolicitudServicioConfirmacionUltimo.getIdAreaSiguienteT());
        tbSeguimientoSolicitudServicio.setTareaAreaActual("INFORMAR A CLIENTE. " + descripcionEjecucionCambioTirular);
        tbSeguimientoSolicitudServicio.setIdAreaSiguienteT(Parametro.IdArea_CLIENTE.getVal());
        tbSeguimientoSolicitudServicio.setTareaAreaSiguiente("ARCHIVAR SOLICITUD. (DERIVACIÓN AUTOMÁTICA)");
        tbSeguimientoSolicitudServicio.setFechaSeguimiento(fechaProceso);
        tbSeguimientoSolicitudServicio.setIdUsuario(Parametro.idUsuarioSistema_USUARIO_SISTEMA_1.getVal());
        s.save(tbSeguimientoSolicitudServicio);
        s.flush();

        tbSolicitudServicioConfimacion.setIdEstadoAtencionT(Parametro.IdEstadoAtencionSolicitudT_ATENDIDO.getVal());
        tbSolicitudServicioConfimacion.setNumSeguimientoUlt(tbSeguimientoSolicitudServicio.getNumSeguimiento());
        tbSolicitudServicioConfimacion.setFechaSeguimientoUlt(fechaProceso);
        s.update(tbSolicitudServicioConfimacion);
        s.flush();
//        System.out.println("SEGU 3 tbSeguimientoSolicitudServicio : " + tbSeguimientoSolicitudServicio.getNumSeguimiento());
    }

    @Override
    public void anularFichaCatastral(Long idCorrFichaCatastral, String motivoAnulacion) throws Exception {
        Session s = null;
        TbFichaCatastral tbFichaCatastral = null;
        Fecha now;
        TbUsuario operador;
        try {
            s = Sesion.getSesionComercial();
            now = new Fecha();
            operador = servicioUsuario.getUsuario();
            tbFichaCatastral = (TbFichaCatastral) s.createCriteria(TbFichaCatastral.class).add(Restrictions.eq("idCorrFicha", idCorrFichaCatastral)).uniqueResult();
            if (tbFichaCatastral == null) throw new ExceptionAdministrarSuministro("FICHA NO EXISTE");
            tbFichaCatastral.setFlagAnulada(true);
            tbFichaCatastral.setIdUsuarioAnulacion(operador.getIdUsuario());
            tbFichaCatastral.setFechaAnulacion(now.getDate());
            tbFichaCatastral.setMotivoAnulacion(motivoAnulacion);
            s.update(tbFichaCatastral);
            s.flush();
        } catch (Exception e) {
            throw e;
        } finally {
            Sesion.cerrarSession(s);
        }
    }
        
    @Override
    public void registrarConsumoEps(TbConsumoEps consumo) throws Exception {
        System.out.println("en registrar");
         Session s=null;
        try{
            s = Sesion.getSesionComercial();
            s.save(consumo);
            s.flush();
            System.out.println("prueba-------- "+consumo.getNumInscripcion()+"  ------ "+consumo.getIdConsumo());

        }catch(Exception e){
            throw e;
        }finally{
            Sesion.cerrarSession(s);
        }
    }
    
    @Override
    public boolean reemplazarTitularSuministro(TbSuministroTitular tbSuministroTitularBaja, TbSuministroTitular tbSuministroTitularAlta, TbSuministro tbSuministro) throws Exception {
        Session s = null;
        boolean flag = false;
        try {
            s = Sesion.getSesionComercial();
            TbCliente tbClienteBaja = tbSuministroTitularBaja.getTbCliente();
            TbClientePK tbClientePKBaja = tbClienteBaja.getTbClientePK();

            TbCliente tbClienteAlta = tbSuministroTitularAlta.getTbCliente();
            TbClientePK tbClientePKAlta = tbClienteAlta.getTbClientePK();

            if (Parametro.IdTipoResponsableT_PROPIETARIO.compare(tbSuministroTitularBaja.getIdTipoResponsableT())) {
                if (!(Parametro.IdTipoDocumentoT_CORRE_PRO_DIS.compare(tbClientePKBaja.getIdTipoDocumentoT()) && Long.parseLong(tbClientePKBaja.getIdCliente()) == tbSuministro.getNumInscripcion())) {
                    throw new ExceptionComercial("NO EST&Aacute; PERMITIDO DAR DE BAJA A TITULAR MEDIANTE ESTA OPCI&Oacute;N");
                }
            }
            administrarSuministroDAOLocal.reemplazarTitularSuministro(s, tbSuministroTitularBaja, tbSuministroTitularAlta, tbSuministro);

            flag = true;
            TbComportamientoComercial comportamientoComercial = new TbComportamientoComercial();
            comportamientoComercial.setDescripcion("SE ACTUALIZÓ TITULAR DE SUMINISTRO DE " + Parametro.getTipoDocumento(tbClientePKBaja.getIdTipoDocumentoT()).getDescripcion() + " " + tbClientePKBaja.getIdCliente()
                    + " - " + Funciones.getNombreCompletoApellidosNombre(tbClienteBaja.getNombreCliente(), tbClienteBaja.getApellidoPaterno(), tbClienteBaja.getApellidoMaterno())
                    + " A " + Parametro.getTipoDocumento(tbClientePKAlta.getIdTipoDocumentoT()).getDescripcion() + " " + tbClientePKAlta.getIdCliente()
                    + " - " + Funciones.getNombreCompletoApellidosNombre(tbClienteAlta.getNombreCliente(), tbClienteAlta.getApellidoPaterno(), tbClienteAlta.getApellidoMaterno())
                    + ". POR USUARIO " + servicioUsuario.getDniUsuario() + " - " + servicioUsuario.getUsuarioLogueado());

            comportamientoComercial.setFechaProceso(Calendar.getInstance().getTime());
            comportamientoComercial.setIdTipoAnexo(Parametro.IdAnexo_ACTUALIZACION_TITULAR_SUMINISTRO.getVal());
            comportamientoComercial.setNumAnexo("" + tbSuministroTitularAlta.getTbCliente().getTbClientePK().getIdCliente());
            comportamientoComercial.setTbSuministro(tbSuministro);
            comportamientoComercial.setIdUsuarioRegistro(servicioUsuario.getDniUsuario());
            s.save(comportamientoComercial);
            s.flush();
        } catch (Exception e) {
            throw e;
        } finally {
            Sesion.cerrarSession(s);
        }
        return flag;
    }
    
    @Override
    public TO_Cliente_Problema_Web buscarSuministroProblemaService(Long numInscripcion) throws Exception {
        Session s = null;
        TO_Cliente cliente = null;
        TO_Cliente_Problema_Web clienteWeb=null;
        try {
            s = Sesion.getSesionComercial();
            TbSuministro tbSuministro = administrarSuministroDAOLocal.buscarSuministro_L(s, numInscripcion);
            verificarSuministro(tbSuministro);
            TbCliente tbCliente = administrarSuministroDAOLocal.buscarPropietario(s, numInscripcion);
            if (tbCliente == null) {  //juan cornejo talara a negritos
                throw new ExceptionComercial("NO SE ENCUENTRA TITULAR DEL SUMINISTRO");
            }
            TbClienteDireccion tbClienteDireccion = tbCliente.getTbClienteDireccion();
            if (tbClienteDireccion == null) {
                throw new ExceptionComercial("NO SE ENCUENTRA DIRECCION DEL PROPIETARIO DEL SUMINISTRO");
            }
            TableBeanBinding_ClienteDireccion tbbcd = administrarSuministroDAOLocal.buscarTableBeanBinding_ClienteDireccion(s, tbClienteDireccion.getIdDireccionCliente());
            cliente = new TO_Cliente(tbCliente);
            clienteWeb=new TO_Cliente_Problema_Web();
            /*Para mostrar en registrar problema en la web*/
            clienteWeb.setDni(tbCliente.getTbClientePK().getIdCliente());
            clienteWeb.setTipoDocumento(tbCliente.getTbClientePK().getIdTipoDocumentoT());
            clienteWeb.setCelularCliente(tbCliente.getCelularCliente());
            clienteWeb.setEmailCliente(tbCliente.getEmailCliente());
            clienteWeb.setApellidoPaterno(tbCliente.getApellidoPaterno());
            clienteWeb.setApellidoMaterno(tbCliente.getApellidoMaterno());
            clienteWeb.setNombreCliente(tbCliente.getNombreCliente());
            clienteWeb.setNombreCompletoCliente(tbCliente.getNombreCompleto());
            clienteWeb.setIdProvincia(tbSuministro.getIdProvincia());
            clienteWeb.setDescripcionProvincia(servicioUsuario.getDescripcionProvincia(tbSuministro.getIdProvincia()));
            clienteWeb.setIdDistrito(tbSuministro.getIdDistrito());
            clienteWeb.setDescripcionDistrito(servicioUsuario.getDescripcionDistrito(tbSuministro.getIdProvincia(), tbSuministro.getIdDistrito()));
            clienteWeb.setNumZona(tbSuministro.getNumZona());
            clienteWeb.setDescZona(tbbcd.getDescripcionZona());
            clienteWeb.setNumVia(tbSuministro.getNumVia());
            clienteWeb.setDescVia(tbbcd.getDescripcionVia());
            clienteWeb.setManzana(tbbcd.getManzana());
            clienteWeb.setLote(tbbcd.getLote());
            clienteWeb.setNroMunicipal(tbbcd.getNroMunicipal());
            clienteWeb.setDireccionSuministro(tbSuministro.getDireccionPredio());
            TO_Direccion tod = new TO_Direccion(tbbcd);
            

        } catch (Exception e) {
            e.printStackTrace();
            throw e;
        } finally {
            Sesion.cerrarSession(s);
        }
        return clienteWeb;
    }
    
    @Override
    public TbDesagueIndustrialFacturado buscarUltimoTbDesagueIndustrialFacturadoxSuministro(Long num_inscripcion) throws Exception {
        Session s = null;
       TbDesagueIndustrialFacturado tbDesagueIndustrialFacturado;
        try {
            s = Sesion.getSesionComercial();
            tbDesagueIndustrialFacturado = (TbDesagueIndustrialFacturado)s.createQuery("FROM TbDesagueIndustrialFacturado t WHERE t.numInscripcion = :numInscripcion order by t.idCorrDesagueIndustrialFacturado desc")
                                .setLong("numInscripcion", num_inscripcion)
                                .setMaxResults(1)
                                .uniqueResult();
        } catch (Exception e) {
            throw e;
        } finally {
            Sesion.cerrarSession(s);
        }
        return tbDesagueIndustrialFacturado;
    }
    
    @Override
    public TbDesagueIndustrialInspeccion obtenerUltimoTbDesagueIndustrialInspeccionDeSuministro(Long num_inscripcion) throws Exception {
        Session s = null;
        TbDesagueIndustrialInspeccion tbDesagueIndustrialInspeccion;
        try {
            s = Sesion.getSesionComercial();
            tbDesagueIndustrialInspeccion = administrarConexionDAOLocal.obtenerUltimoTbDesagueIndustrialInspeccionDeSuministro(s, num_inscripcion);
        } catch (Exception e) {
            throw e;
        } finally {
            Sesion.cerrarSession(s);
        }
        return tbDesagueIndustrialInspeccion;
    }
    
    @Override
    public void actualizarTbDesagueIndustrialInspeccion(TbDesagueIndustrialInspeccion tbDesagueIndustrialInspeccion) throws Exception {
        Session s = null;
        try {
            s = Sesion.getSesionComercial();
            s.update(tbDesagueIndustrialInspeccion);
            s.flush();
        } finally {
            Sesion.cerrarSession(s);
        }
    }
    
      
    @Override
    public List<TO_SuministroSubsidiado> buscarSuministrosSubsidiados_To() throws Exception{
        List<TbSuministroSubsidiado> lista = administrarSuministroDAOLocal.suministrosSubsidiados();
        List<TO_SuministroSubsidiado> lista2 = new ArrayList<TO_SuministroSubsidiado>();
        for (TbSuministroSubsidiado obj : lista) {
            if( obj.getSubsidioVigente()==true){
                TO_SuministroSubsidiado ss = new TO_SuministroSubsidiado();
                ss.setIdCorrSuministroSubsidiado(obj.getIdCorrSuministroSubsidiado());
                SimpleDateFormat formatter = new SimpleDateFormat("dd/MM/yyyy");
                String fechaActual = formatter.format(obj.getFechaVigencia());
                ss.setFechaVigencia(fechaActual);
                ss.setTbSuministro(obj.getTbSuministro());
                ss.setSubsidioVigente(obj.getSubsidioVigente());
                lista2.add(ss);
            }
        }
        return lista2;
    }
    
    @Override
    public void registrarSuministroSubsidiado(TbSuministroSubsidiado tbSuministroSubsidiado,Boolean isUpdate) throws Exception {
        Session s=null;
        try{
            s = Sesion.getSesionComercial();
            if(isUpdate){
              s.update(tbSuministroSubsidiado);
            }else{
              s.save(tbSuministroSubsidiado);
            }
            s.flush();
            TbSuministro tbSuministro = (TbSuministro) s.createCriteria(TbSuministro.class).add(Restrictions.eq("numInscripcion", tbSuministroSubsidiado.getTbSuministro().getNumInscripcion()))
                    .uniqueResult();

            if (tbSuministro != null) {
                tbSuministro.setFlagSubsidiado(tbSuministroSubsidiado.getSubsidioVigente());
                s.update(tbSuministro);
                s.flush();
            }    
            //agregar comportamiento comercial
        }catch(Exception e){
            throw e;
        }finally{
            Sesion.cerrarSession(s);
        }
    }
    
    
    @Override
    public TbSuministroSubsidiado verificarSuministroSubsidiado(Long numInscripcion)throws NullPointerException,NumberFormatException,Exception {
        Session s = null;
        TbSuministroSubsidiado tbSuministroSubsidiado= null;
        try{
            s = Sesion.getSesionComercial();
             tbSuministroSubsidiado = (TbSuministroSubsidiado)s.createQuery("FROM TbSuministroSubsidiado t WHERE t.tbSuministro = :numInscripcion and t.subsidioVigente=:vigente order by t.idCorrSuministroSubsidiado desc")
                                .setLong("numInscripcion", numInscripcion)
                                .setBoolean("vigente", true)
                                .setMaxResults(1)
                                .uniqueResult();

        } catch (Exception e) {
            throw e;
        }finally{
            Sesion.cerrarSession(s);
        }
          return tbSuministroSubsidiado;
    }
    
    @Override
    public void anularSuministroSubsidiado(TO_SuministroSubsidiado toSuministroSubsidiado) throws Exception{
       Session s = null;
        try {
            s = Sesion.getSesionComercial();
            TbSuministroSubsidiado tbSS = (TbSuministroSubsidiado) s.createCriteria(TbSuministroSubsidiado.class).add(Restrictions.eq("idCorrSuministroSubsidiado", toSuministroSubsidiado.getIdCorrSuministroSubsidiado()))
                    .uniqueResult();
            tbSS.setSubsidioVigente(false);
            tbSS.setFechaBajaSubsidio(toSuministroSubsidiado.getFechaBajaSubsidio());
            tbSS.setIdUsuarioRegistroBaja(toSuministroSubsidiado.getIdUsuarioRegistroBaja());
            tbSS.setMotivoBajaSubsidio(toSuministroSubsidiado.getMotivoBajaSubsidio());
            s.update(tbSS);
            s.flush();
            TbSuministro tbSuministro = (TbSuministro) s.createCriteria(TbSuministro.class).add(Restrictions.eq("numInscripcion", toSuministroSubsidiado.getTbSuministro().getNumInscripcion()))
                    .uniqueResult();
            if (tbSuministro != null) {
                tbSuministro.setFlagSubsidiado(false);
                s.update(tbSuministro);
                s.flush();
            } 
        } finally {
            Sesion.cerrarSession(s);
        } 
    }
    
    @Override
    public List<TO_UsuarioPotencialUnd> buscarUsuariosPotencialesUnd(Integer tipoBusqueda, Long numInscripcion, Integer idProvincia, Integer idDistrito, Integer idCategoria, String idEstadoDesague, String codCiiu, Integer consumoMin, Integer consumoMax,String direccion) throws Exception {
        List<TO_UsuarioPotencialUnd> listaUsuarioPotencialesUnd = null;
        Session s = null;
        try {
            s = Sesion.getSesionComercial();
            if (tipoBusqueda == 1) {
                TbSuministro tbSuministro = administrarSuministroDAOLocal.buscarSuministro(s, numInscripcion);
                if (tbSuministro == null) {
                    throw new ExceptionAdministrarSuministro("SUMINISTRO NO EXISTE");
                }
            }
            idProvincia = ((idProvincia != null) ? idProvincia : -1);
            idDistrito = ((idDistrito != null) ? idDistrito : -1);
            idCategoria = ((idCategoria != null) ? idCategoria : -1);
            codCiiu = ((codCiiu != null) ? codCiiu : "-1");
            idEstadoDesague = ((idEstadoDesague != null) ? idEstadoDesague : "-1");
            consumoMin = ((consumoMin != null) ? consumoMin : -1);
            consumoMax = ((consumoMax != null) ? consumoMax : -1);
            numInscripcion = ((numInscripcion != null) ? numInscripcion : -1);
            System.out.println("...............-----idProvincia="+idProvincia+"   idDistrito="+idDistrito+"   codCiiu="+codCiiu+"     idEstadoDesague="+idEstadoDesague
            +"    consumoMi="+consumoMin+"     consumoMax="+consumoMax+"       numInscripcion="+numInscripcion);
            listaUsuarioPotencialesUnd = s.createSQLQuery("SELECT * FROM sp_vma_suministros_seleccion_potenciales_und(?,?,?,?,?,?,?,?,?,?)")
                    .setInteger(0, tipoBusqueda)
                    .setLong(1, numInscripcion)
                    .setInteger(2, idProvincia)
                    .setInteger(3, idDistrito)
                    .setInteger(4, idCategoria)
                    .setString(5, codCiiu)
                    .setInteger(6, consumoMin)
                    .setInteger(7, consumoMax)
                    .setString(8, idEstadoDesague)
                    .setString(9, direccion)
                    .setResultTransformer(Transformers.aliasToBean(TO_UsuarioPotencialUnd.class))
                    .list();
//            for (int i = 0; i < listaUsuarioPotencialesUnd.size(); i++) {
//                listaUsuarioPotencialesUnd.get(i).setSeleccionar("NO");
//            }
            System.out.println("cantidad de usuarios = " + listaUsuarioPotencialesUnd.size());
        } catch (Exception e) {
            throw e;
        } finally {
            Sesion.cerrarSession(s);
        }
        return listaUsuarioPotencialesUnd;
    }
    
    @Override
    public Integer guardarUsuariosPotencialesUnd(List<TbUsuarioPotencialUnd> lista) throws Exception {

        Session s = null;
        try {
            s = Sesion.getSesionComercial();
            for (TbUsuarioPotencialUnd o : lista) {
                s.save(o);
            }
            s.flush();

            System.out.println("cantidad de usuarios = " + lista.size());
        } catch (Exception e) {
            throw e;
        } finally {
            Sesion.cerrarSession(s);
        }
        return lista.size();
    }
    
    @Override
    public List<TO_Consulta> getListaSectoresOperacionalGis(int idProvincia, int idDistrito) throws Exception {
        Session s = null;
        List<TO_Consulta> lista = new ArrayList<TO_Consulta>();

        try {
            s = Sesion.getSesionComercial();
            lista = s.createSQLQuery("SELECT * FROM f_obtener_sector_operacional_gis(?,?)")
            .setInteger(0, idProvincia)
            .setInteger(1, idDistrito)  
            .setResultTransformer(Transformers.aliasToBean(TO_Consulta.class))
            .list();
        } catch (Exception e) {
            System.out.println("EXCEPTION :::: " + e);
            throw e;
        } finally {
            Sesion.cerrarSession(s);
        }
        return lista;
    }
    
    @Override
    public List<TO_Consulta> getListaInfraestructuraGis(int idProvincia, int idDistrito) throws Exception {
        Session s = null;
        List<TO_Consulta> lista = new ArrayList<TO_Consulta>();
        try {
            s = Sesion.getSesionComercial();
            lista = s.createSQLQuery("SELECT * FROM f_obtener_infraestructuras_gis(?,?)")
            .setInteger(0, idProvincia)
            .setInteger(1, idDistrito)  
            .setResultTransformer(Transformers.aliasToBean(TO_Consulta.class))
            .list();
        } catch (Exception e) {
            System.out.println("EXCEPTION :::: " + e);
            throw e;
        } finally {
            Sesion.cerrarSession(s);
        }
        return lista;
    }
    
    @Override
    public String obtenerNombreTitularSuministro(Long numInscripcion)throws Exception {
        Session s = null;
        String nombreTitularSuministro = null;
        try{
            s = Sesion.getSesionComercial();
            TbSuministro tbSuministro = administrarSuministroDAOLocal.buscarSuministro(s, numInscripcion);
            if (tbSuministro == null) {
                throw new ExceptionComercial("SUMINISTRO NO ENCONTRADO");
            }
            nombreTitularSuministro = this.administrarSuministroDAOLocal.obtenerNombreTitularSuministro(s, numInscripcion);
        } catch (Exception e) {
            throw e;
        }finally{
            Sesion.cerrarSession(s);
        }
        return nombreTitularSuministro;
    }
}
