/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package catastro.delegate;

import catastro.facade.FacadeActualizarSecuenciasLocal;
import catastro.facade.FacadeAdministrarTablasLocal;
import catastro.facade.FacadeAministrarDescuentoPlanillaLocal;
import catastro.facade.FacadeDiametroEjecucionLocal;
import catastro.facade.FacadeDocumentosLocal;
import catastro.facade.FacadeFactibilidadLocal;
import catastro.facade.FacadePredioLocal;
import catastro.facade.FacadeSuministroLocal;
import catastro.recurso.ObjetoRSMP;
import catastro.recurso.ObjetoRSUF;
import catastro.recurso.ObjetoRegistrarPredio;
import catastro.recurso.ObjetoRegistrarSuministro;
import catastro.recurso.ObjetoRptaCambioCodigoCatastralMasivo;
import catastro.recurso.RespuestaRegistrarSuministro;
import comercial.entity.TbCategoria;
import comercial.entity.TbCiclo;
import comercial.entity.TbCicloMedicion;
import comercial.entity.TbCicloMedicionPK;
import comercial.entity.TbCicloPK;
import comercial.entity.TbCiiu;
import comercial.entity.TbCiiuPK;
import comercial.entity.TbCliente;
import comercial.entity.TbClienteDireccion;
import comercial.entity.TbClienteOficinaVirtual;
import comercial.entity.TbClientePK;
import comercial.entity.TbClienteRucEstablecimiento;
import comercial.entity.TbConexionAgua;
import comercial.entity.TbConexionDesague;
import comercial.entity.TbConsumoEps;
import comercial.entity.TbContratoSuministro;
import comercial.entity.TbDesagueIndustrialFacturado;
import comercial.entity.TbDesagueIndustrialInspeccion;
import comercial.entity.TbDesagueIndustrialInspeccionAnexo02;
import comercial.entity.TbDescuentoPlanilla;
import comercial.entity.TbDiametroEjecutor;
import comercial.entity.TbDistrito;
import comercial.entity.TbDistritoPK;
import comercial.entity.TbDocumentosEscaneados;
import comercial.entity.TbFactibilidad;
import comercial.entity.TbFactibilidadUu;
import comercial.entity.TbGrupo;
import comercial.entity.TbIncidenciaOperacional;
import comercial.entity.TbManzana;
import comercial.entity.TbManzanaPK;
import comercial.entity.TbMaterialConexion;
import comercial.entity.TbOficioRpta;
import comercial.entity.TbOficioRptaDetalleServicios;
import comercial.entity.TbPeriodoPK;
import comercial.entity.TbPredio;
import comercial.entity.TbPredioComplementario;
import comercial.entity.TbPredioDireccion;
import comercial.entity.TbPredioTitular;
import comercial.entity.TbProyectoConexiones;
import comercial.entity.TbRecuperoDirecto;
import comercial.entity.TbRecuperoDirectoHecho;
import comercial.entity.TbRutaLectura;
import comercial.entity.TbRutaReparto;
import comercial.entity.TbSectorAgua;
import comercial.entity.TbSectorCalidadAgua;
import comercial.entity.TbSectorComercial;
import comercial.entity.TbSectorComercialPK;
import comercial.entity.TbSectorDesague;
import comercial.entity.TbSectorOperacional;
import comercial.entity.TbSecuenciaLectura;
import comercial.entity.TbSecuenciaReparto;
import comercial.entity.TbSecuenciaRepartoPK;
import comercial.entity.TbServicio;
import comercial.entity.TbSolicitudDatosComplementarios;
import comercial.entity.TbSolicitudDatosComplementariosPK;
import comercial.entity.TbSuministro;
import comercial.entity.TbSuministroSubsidiado;
import comercial.entity.TbSuministroTitular;
import comercial.entity.TbSustentoCambio;
import comercial.entity.TbUnidadUso;
import comercial.entity.TbUnidadUsoCliente;
import comercial.entity.TbUnidadUsoNombreComercial;
import comercial.entity.TbUsuarioPotencialUnd;
import comercial.entity.TbVia;
import comercial.entity.TbZona;
import controlmedidores.facade.GestionFacadeMedidores;
import exceptions.ExceptionAdministrarDescuentoPlanilla;
import exceptions.ExceptionAdministrarFactibilidad;
import exceptions.ExceptionAdministrarPredio;
import exceptions.ExceptionAdministrarSuministro;
import exceptions.ExceptionAdministrarTablas;
import exceptions.ExceptionComercial;
import exceptions.ExceptionUsuario;
import helper.Fecha;
import helper.OrdenaListas;
import helper.SeudoTO;
import helperWeb.NombreConsultaSQL;
import java.io.IOException;
import java.math.BigDecimal;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;
import java.util.Map;
import net.sf.jasperreports.engine.JRException;
import net.sf.jasperreports.engine.JasperPrint;
import net.sf.json.JSONArray;
import org.hibernate.HibernateException;
import otass.pojo.TO_FichaCatastralListas_Otass;
import pojo.BeanSectoresComerciales;
import pojo.ConexionesAgua;
import pojo.DataUsuariosEmpresa;
import pojo.DatosReclamoRegistrarSuministro;
import pojo.DatosSuministroRegistrarSuministro;
import pojo.ObjetoRegistrarFactibilidad;
import pojo.SolicitudSuministro;
import pojo.Suministro;
import pojo.SuministroConexiones;
import pojo.SuministroPadreConHIjos;
import pojo.SuministroSecuenciaRutasLecturas;
import pojo.SuministroUnidadesUso;
import pojo.TableBeanBinding_BuscarPredioPorNumInscripcion;
import pojo.TableBeanBinding_Cliente;
import pojo.TableBeanBinding_ClienteDireccion;
import pojo.TableBeanBinding_PredioTitular;
import pojo.TableBeanBinding_SecuenciaReparto;
import pojo.ca_FactibilidadToPredio;
import pojo.ca_Suministros_Secuenciar_x_Grupo;
import pojo.ca_TableBeanBinding_DiametroEjecucion;
import pojo.ca_TableBeanBinding_Documento_Esc;
import pojo.ca_TableBeanBinding_ManzanasBySectorComercial;
import pojo.ca_TableBeanBinding_ObjetoTipo;
import pojo.ca_TableBeanBinding_PredioPorSuministro;
import pojo.ca_TableBeanBinding_Predio_lote;
import pojo.ca_TableBeanBinding_Predios_x_ViaZona;
import pojo.ca_TableBeanBinding_Suministros_Hijos;
import pojo.ca_TableBeanBinding_Suministros_x_CodCastastral;
import pojo.ca_TableBeanBinding_UnidadUso_Suministro;
import pojo.ca_TableBeanBinding_ViasByProvinciaDistrito;
import pojo.ca_TableBeanBinding_ZonasByProvinciaDistrito;
import pojo.ca_TableBinding_SuministroPorPredio;
import pojo.med_TableBeanBinding_HistoricoConsumoPeriodo;
import to.TO_AdministrarSuministro;
import to.TO_BeneficiarioProyectoConexiones;
import to.TO_CicloMedicion;
import to.TO_Ciclos;
import to.TO_Cliente;
import to.TO_Cliente_Problema_Web;
import to.TO_Consulta;
import to.TO_DatosGuardarSuministro;
import to.TO_DatosRegSum;
import to.TO_DatosSuministro;
import to.TO_Distrito;
import to.TO_FactibilidadPredio;
import to.TO_FichaCatastral;
import to.TO_PromedioSuministro;
import to.TO_Provincia;
import to.TO_ProyectoConexiones;
import to.TO_SectorComercial;
import to.TO_SectorServicio;
import to.TO_SecuenciarSuministro_x_Grupo;
import pojo.DataSuministroFactibilidad;
import to.TO_FichaCatastral_Listas;
import to.TO_ObjetoTipo;
import to.TO_Respuesta;
import to.TO_SuministroCiclos;
import to.TO_SuministroFichaCatastral;
import to.TO_SuministroGrupo;
import to.TO_SuministroHeader;
import to.TO_SuministroSubsidiado;
import to.TO_TableBeanBinding_FactibilidadOficioRpta;
import to.TO_TableBeanBinding_SumiUsuario;
import to.TO_UsuarioPotencialUnd;

/**
 *
 * @author cesar
 */
public class DelegateCatastro {

    private FacadePredioLocal facadePredioLocal;
    private FacadeSuministroLocal facadeSuministroLocal;
    private FacadeDocumentosLocal facadeDocumentosLocal;
    private FacadeFactibilidadLocal facadeFactibilidadLocal;
    private GestionFacadeMedidores gestionFacadeRemote;
    private FacadeAdministrarTablasLocal facadeAdministrarTablasLocal;
    private FacadeDiametroEjecucionLocal facadeDiametroEjecucionLocal;
    private FacadeAministrarDescuentoPlanillaLocal facadeAministrarDescuentoPlanilla;
    private FacadeActualizarSecuenciasLocal facadeActualizarSecuenciasLocal;
    
    public GestionFacadeMedidores getGestionFacadeRemote() {
        return gestionFacadeRemote;
    }

    public FacadeActualizarSecuenciasLocal getFacadeActualizarSecuenciasLocal() {
        return facadeActualizarSecuenciasLocal;
    }

    public void setFacadeActualizarSecuenciasLocal(FacadeActualizarSecuenciasLocal facadeActualizarSecuenciasLocal) {
        this.facadeActualizarSecuenciasLocal = facadeActualizarSecuenciasLocal;
    }
    

    public FacadeDiametroEjecucionLocal getFacadeDiametroEjecucionLocal() {
        return facadeDiametroEjecucionLocal;
    }

    public void setFacadeDiametroEjecucionLocal(FacadeDiametroEjecucionLocal facadeDiametroEjecucionLocal) {
        this.facadeDiametroEjecucionLocal = facadeDiametroEjecucionLocal;
    }

    public void setGestionFacadeRemote(GestionFacadeMedidores gestionFacadeRemote) {
        this.gestionFacadeRemote = gestionFacadeRemote;
    }

    public void setFacadePredioLocal(FacadePredioLocal facadePredioLocal) {
        this.facadePredioLocal = facadePredioLocal;
    }

    public FacadeAministrarDescuentoPlanillaLocal getFacadeAministrarDescuentoPlanilla() {
        return facadeAministrarDescuentoPlanilla;
    }

    public void setFacadeAministrarDescuentoPlanilla(FacadeAministrarDescuentoPlanillaLocal facadeAministrarDescuentoPlanilla) {
        this.facadeAministrarDescuentoPlanilla = facadeAministrarDescuentoPlanilla;
    }

    public FacadeAdministrarTablasLocal getFacadeAdministrarTablasLocal() {
        return facadeAdministrarTablasLocal;
    }

    public void setFacadeAdministrarTablasLocal(FacadeAdministrarTablasLocal facadeAdministrarTablasLocal) {
        this.facadeAdministrarTablasLocal = facadeAdministrarTablasLocal;
    }

    public FacadeDocumentosLocal getFacadeDocumentosLocal() {
        return facadeDocumentosLocal;
    }

    public void setFacadeDocumentosLocal(FacadeDocumentosLocal facadeDocumentosLocal) {
        this.facadeDocumentosLocal = facadeDocumentosLocal;
    }

    public Boolean registrarCliente(TbCliente tbCliente, TbClienteDireccion tbClienteDireccion, TbSuministro tbSuministro) throws exceptions.ExceptionAdministrarCliente, Exception {
        return facadeAdministrarTablasLocal.registrarCliente(tbCliente, tbClienteDireccion, tbSuministro);
    }

    public TbCliente buscarCliente(TbClientePK tbClientePK) throws Exception {
        return facadeAdministrarTablasLocal.buscarCliente(tbClientePK);
    }

    public Boolean actualizarCliente(TbCliente tbCliente, TbClienteDireccion tbClienteDireccion, TbSuministro tbSuministro) throws exceptions.ExceptionAdministrarCliente, Exception {
        return facadeAdministrarTablasLocal.actualizarCliente(tbCliente, tbClienteDireccion, tbSuministro);
    }

    public TbClienteDireccion actualizarClienteDireccion(TbClienteDireccion tbClienteDireccion) throws exceptions.ExceptionAdministrarCliente {
        return facadeAdministrarTablasLocal.actualizarClienteDireccion(tbClienteDireccion);
    }

    public TbClienteDireccion registrarClienteDireccion(TbClienteDireccion tbClienteDireccion) throws Exception {
        return facadeAdministrarTablasLocal.registrarClienteDireccion(tbClienteDireccion);
    }

    public TbClienteDireccion buscarClienteDireccion(Long idDireccionCliente) {
        return facadeAdministrarTablasLocal.buscarClienteDireccion(idDireccionCliente);
    }

    public FacadePredioLocal getFacadePredioLocal() {
        return facadePredioLocal;
    }

    public void setFacadeSuministroLocal(FacadeSuministroLocal facadeSuministroLocal) {
        this.facadeSuministroLocal = facadeSuministroLocal;
    }

    public FacadeSuministroLocal getFacadeSuministroLocal() {
        return facadeSuministroLocal;
    }

    public FacadeFactibilidadLocal getFacadeFactibilidadLocal() {
        return facadeFactibilidadLocal;
    }

    public void setFacadeFactibilidadLocal(FacadeFactibilidadLocal facadeFactibilidadLocal) {
        this.facadeFactibilidadLocal = facadeFactibilidadLocal;
    }

    public boolean registrarPredio(ObjetoRegistrarPredio objetoRegistrarPredio) throws ExceptionAdministrarPredio, Exception {
        return facadePredioLocal.registrarPredio(objetoRegistrarPredio);
    }

    public List<ObjetoRegistrarPredio> registrarPredioMasivo(List<ObjetoRegistrarPredio> objetoRegistrarPredios) throws NullPointerException, Exception {
        return facadePredioLocal.registrarPredioMasivo(objetoRegistrarPredios);
    }

    public boolean actualizarPredio(TbPredio tbPredio) throws Exception {
        return facadePredioLocal.actualizarPredio(tbPredio);
    }

    public boolean actualizarPredioComplementario(TbPredioComplementario tbPredioComplementario) throws Exception {
        return facadePredioLocal.actualizarPredioComplementario(tbPredioComplementario);
    }

    public boolean actualizarDireccion(TbPredioDireccion tbDireccion) throws Exception {
        return facadePredioLocal.actualizarDireccion(tbDireccion);
    }

    public List<ca_TableBeanBinding_Predios_x_ViaZona> buscaPredioPorDireccion(int id_provincia, int id_distrito, int num_via, int num_zona, String id_manzana, int id_lote, int id_subLote) throws Exception {
        return facadePredioLocal.buscaPredioPorDireccion(id_provincia, id_distrito, num_via, num_zona, id_manzana, id_lote, id_subLote);
    }

    public String registrarSuministro(TO_DatosGuardarSuministro to_datosGuardarSuministro) throws NullPointerException, IllegalArgumentException, Exception {
        return facadeSuministroLocal.registrarSuministro(to_datosGuardarSuministro);
    }

    public boolean actualizarSuministro(TbSuministro tbSuministro) throws NullPointerException, IllegalArgumentException, Exception {
        return facadeSuministroLocal.actualizarSuministro(tbSuministro);
    }

    public boolean actualizarConexionAgua(TbConexionAgua tbConexionAgua) throws NullPointerException, IllegalArgumentException, Exception {
        return facadeSuministroLocal.actualizarConexionAgua(tbConexionAgua);
    }

    public boolean actualizarConexionDesague(TbConexionDesague tbConexionDesague) throws NullPointerException, IllegalArgumentException, Exception {
        return facadeSuministroLocal.actualizarConexionDesague(tbConexionDesague);
    }

    public boolean actualizarSuministroUsuario(TbSuministroTitular tbSuministroUsuario) throws NullPointerException, IllegalArgumentException, Exception {
        return facadeSuministroLocal.actualizarSuministroUsuario(tbSuministroUsuario);
    }

    public boolean actualizarUnidadesUso(List<TbUnidadUso> tbUnidadUso) throws NullPointerException, IllegalArgumentException, Exception {
        return facadeSuministroLocal.actualizarUnidadesUso(tbUnidadUso);
    }

//    public List<TbSubcategoria> getTbSubcategoriaFacadeLocal(int num_cat, int num_ambito) {
//        return facadeSuministroLocal.getTbSubcategoriaFacadeLocal(num_cat, num_ambito);
//    }
    public TbPredio buscarPredio(long idPredio) throws HibernateException, Exception {
        return facadePredioLocal.buscarPredio(idPredio);
    }

    public TbPredio buscarPredioxNumFactibilidad(long numFactibilidad) throws Exception {
        return facadePredioLocal.buscarPredioxNumFactibilidad(numFactibilidad);
    }

    public boolean verificarPredio_Disponible(int id_provincia, int id_distrito, int id_sector, int id_manzana, int id_lote, int id_subLote) throws HibernateException, Exception {
        return facadePredioLocal.verificarPredio_Disponible(id_provincia, id_distrito, id_sector, id_manzana, id_lote, id_subLote);
    }

    public boolean veriProvDisSec(int id_provincia, int id_distrito, int id_sector) throws Exception {
        return facadeAdministrarTablasLocal.veriProvDisSec(id_provincia, id_distrito, id_sector);
    }

    public boolean veriProvDisSecMan(int id_provincia, int id_distrito, int id_sector, int id_manzana) throws Exception {
        return facadeAdministrarTablasLocal.veriProvDisSecMzn(id_provincia, id_distrito, id_sector, id_manzana);
    }

    public List<TbManzana> getmanzanasbyProviDistriSector(int provincia, int distrito, int sector) throws Exception {
        return facadePredioLocal.getmanzanasbyProviDistriSector(provincia, distrito, sector);
    }

    public List<ca_TableBeanBinding_Suministros_x_CodCastastral> buscarSuministros_CodCastTodos(
            int id_provincia, int id_distrito, int id_sector, int id_manzana, int id_lote, int id_subLote) throws Exception {
        return facadeSuministroLocal.buscarSuministros_CodCastTodos(id_provincia, id_distrito, id_sector, id_manzana, id_lote, id_subLote);
    }

    public List<ObjetoRptaCambioCodigoCatastralMasivo> actualizar_codCatastral_masivo(List<Long> num_inscripcion, int id_provincia, int id_distrito, int id_sector, int id_manzana, int id_lote, int id_subLote, TbSustentoCambio tbSustentoCambio) {
        return facadeSuministroLocal.actualizar_codCatastral_masivo(num_inscripcion, id_provincia, id_distrito, id_sector, id_manzana, id_lote, id_subLote, tbSustentoCambio);
    }

    public String actualizar_codCatastral_individual(int num_inscripcion, int id_provincia, int id_distrito, int id_sector, int id_manzana, int id_lote, int id_subLote, TbSustentoCambio tbSustentoCambio) throws Exception {
        return facadeSuministroLocal.actualizar_codCatastral_individual(num_inscripcion, id_provincia, id_distrito, id_sector, id_manzana, id_lote, id_subLote, tbSustentoCambio);
    }

    public List<TbSectorAgua> buscarTodosSectorAgua() throws Exception {
        return facadeSuministroLocal.buscarTodosSectorAgua();
    }

    public List<TbSectorDesague> buscarTodosSectorDesague() throws Exception {
        return facadeSuministroLocal.buscarTodosSectorDesague();
    }

    public JasperPrint generarReporteSinConexion(String reporte, Map parametros, List lista) throws JRException, IOException {
        JasperPrint jp = null;
        jp = gestionFacadeRemote.generarReporteSinConexion(reporte, parametros, lista);
        return jp;
    }

    public TbSuministro buscarSuministro(Long numInscripcion, boolean permitirAnulados) throws RuntimeException {
        return this.facadeSuministroLocal.buscarSuministro(numInscripcion, permitirAnulados);
    }

    public TbSuministro consultarSuministro(Long numInscripcion) throws Exception {
        return this.facadeSuministroLocal.consultarSuministro(numInscripcion);
    }

    public TO_SuministroHeader buscarSuministroParaAnular(Long numInscripcion) throws ExceptionUsuario, ExceptionAdministrarSuministro, Exception {
        return this.facadeSuministroLocal.buscarSuministroParaAnular(numInscripcion);
    }

    public TbSuministro buscarSuministroParaActivar(Long numInscripcion) throws ExceptionUsuario, ExceptionAdministrarSuministro, Exception {
        return this.facadeSuministroLocal.buscarSuministroParaActivar(numInscripcion);
    }

    public SuministroConexiones buscarSuministroConexiones(Long numInscripcion) throws ExceptionUsuario, ExceptionAdministrarSuministro, Exception {
        return this.facadeSuministroLocal.buscarSuministroConexiones(numInscripcion);
    }

    public TbSuministro buscarSuministro_E(Long numInscripcion) throws Exception {
        return this.facadeSuministroLocal.buscarSuministro_E(numInscripcion);
    }

    public List<TbUnidadUso> buscarUnidadUsobyNumInscri(Long numInscripcion) throws Exception {
        return this.facadeSuministroLocal.buscarUnidadUsobyNumInscri(numInscripcion);
    }

    public TbUnidadUso buscarUnidadUso(Long numUnidad) throws Exception {
        return this.facadeSuministroLocal.buscarUnidadUso(numUnidad);
    }

    public List<TbSuministroTitular> findSumiTitularByNumInscripcion(Long numInscripcion) throws Exception {
        return this.facadeSuministroLocal.findSumiTitularByNumInscripcion(numInscripcion);
    }

    public TbConexionAgua buscarConexionAgua(Long numInscripcion) throws Exception {
        return this.facadeSuministroLocal.buscarConexionAgua(numInscripcion);
    }

    public TbConexionDesague buscarConexionDesague(Long numInscripcion) throws Exception {
        return this.facadeSuministroLocal.buscarConexionDesague(numInscripcion);
    }

    public String f_getdescobjeto_idTabla(String idObjeto, String idTabla) throws Exception {
        return this.facadeSuministroLocal.f_getdescobjeto_idTabla(idObjeto, idTabla);
    }

    public boolean actualizarAllSuministro(ObjetoRegistrarSuministro objetoRegistrarSuministro, String cod_catastral_antig) throws NullPointerException, IllegalArgumentException, Exception {
        return this.facadeSuministroLocal.actualizarAllSuministro(objetoRegistrarSuministro, cod_catastral_antig);
    }

    public List<TbCliente> buscarClientes(String nombre_cliente, String id_tipo_documento_t, String id_cliente) throws Exception {
        return this.facadeSuministroLocal.buscarClientes(nombre_cliente, id_tipo_documento_t, id_cliente);
    }

    public TbSuministroTitular buscarSuministroUsuario(Integer numAuto) throws Exception {
        return this.facadeSuministroLocal.buscarSuministroUsuario(numAuto);
    }

    public TbUnidadUso findUnidUsobyNumInscriAndNumUnidad(long numInscrip, Long numUnidad) throws Exception {
        return this.facadeSuministroLocal.findUnidUsobyNumInscriAndNumUnidad(numInscrip, numUnidad);
    }

    public boolean darBajaUnidadUso(TbUnidadUso tbUniduso, TbSuministro sumi) throws Exception {
        return this.facadeSuministroLocal.darBajaUnidadUso(tbUniduso, sumi);
    }

    public TbPredio buscarPredio(int id_provincia, int id_distrito, int id_sector, int id_manzana, int id_lote, int id_subLote) {
        return facadePredioLocal.buscarPredio(id_provincia, id_distrito, id_sector, id_manzana, id_lote, id_subLote);
    }

    public boolean guardarOrUpdateUnidadUsoSuministro(ObjetoRegistrarSuministro objRegis, boolean noChangeProrrateo, boolean noChangeCliente) throws Exception {
        return this.facadeSuministroLocal.guardarOrUpdateUnidadUsoSuministro(objRegis, noChangeProrrateo, noChangeCliente);
    }

    public void guardarDocumentoEscaneadoSuministro(TbDocumentosEscaneados tbDocumentosEscaneados) throws Exception {
        facadeSuministroLocal.guardarDocumentoEscaneadoSuministro(tbDocumentosEscaneados);
    }

    public List<TbPredio> buscarPredioCodiCatastral(int id_provincia, int id_distrito, int id_sector, int id_manzana, int id_lote, int id_subLote) throws Exception {
        return this.facadePredioLocal.buscarPredioCodiCatastral(id_provincia, id_distrito, id_sector, id_manzana, id_lote, id_subLote);
    }

    public List<TbPredio> buscarPrediobyDireccion(String direccion) throws Exception {
        return this.facadePredioLocal.buscarPrediobyDireccion(direccion);
    }

    public TbPredioComplementario buscarPredioComplementario(int numPredio) throws Exception {
        return this.facadePredioLocal.buscarPredioComplementario(numPredio);
    }

    public TbPredioDireccion buscarDireccion(int numPredio) throws Exception {
        return this.facadePredioLocal.buscarDireccion(numPredio);
    }

    public TbPredioTitular buscarPredioTitular(long numPredio) throws Exception {
        return this.facadePredioLocal.buscarPredioTitular(numPredio);
    }

    public boolean actualizarPredioAll(ObjetoRegistrarPredio objetoRegistrarPredio) throws NullPointerException, Exception {
        return this.facadePredioLocal.actualizarPredioAll(objetoRegistrarPredio);
    }

    public boolean darBajaSuministroUnifamiliar(TbSuministro tbSuministro) throws Exception {
        return this.facadeSuministroLocal.darBajaSuministroUnifamiliar(tbSuministro);
    }

    public TbZona buscarZona(int numZona) throws Exception {
        return this.facadeSuministroLocal.buscarZona(numZona);
    }

    public TbVia buscarVia(int numVia) throws Exception {
        return this.facadeSuministroLocal.buscarVia(numVia);
    }

    public List<ca_TableBeanBinding_Predio_lote> getPrediosxLote(int id_provincia, int id_distrito, int id_sector, int id_manzana, int id_lote) throws HibernateException, Exception {
        return facadePredioLocal.getPrediosxLote(id_provincia, id_distrito, id_sector, id_manzana, id_lote);
    }

    public List<ca_TableBeanBinding_Suministros_Hijos> buscarSuministrosHijos(long num_inscrip_padre) throws Exception {
        return facadeSuministroLocal.buscarSuministrosHijos(num_inscrip_padre);
    }

    public boolean guardarOrUpdateSuministroUsuario(TbSuministroTitular tbSuministroUsuario, TbSuministro tbSuministro, boolean actuSuministro) throws Exception {
        return this.facadeSuministroLocal.guardarOrUpdateSuministroUsuario(tbSuministroUsuario, tbSuministro, actuSuministro);
    }
    
    public boolean reemplazarTitularSuministro(TbSuministroTitular tbSuministroUsuarioBaja, TbSuministroTitular tbSuministroUsuarioAlta, TbSuministro tbSuministro) throws Exception {
        return this.facadeSuministroLocal.reemplazarTitularSuministro(tbSuministroUsuarioBaja, tbSuministroUsuarioAlta, tbSuministro);
    }

    public List<ca_TableBeanBinding_Documento_Esc> getDocumentoEsc(Long num_solicitud, Long num_inscripcion) throws ExceptionComercial, Exception {
        return facadeDocumentosLocal.getDocumentoEsc(num_solicitud, num_inscripcion);
    }

    public List<ca_TableBeanBinding_Predios_x_ViaZona> getTodosPredios_Direccion(int id_provincia, int id_distrito, int num_via, int num_zona, String id_manzana, int id_lote, int id_subLote) throws Exception {
        return facadePredioLocal.getTodosPredios_Direccion(id_provincia, id_distrito, num_via, num_zona, id_manzana, id_lote, id_subLote);
    }

    public List<TbUnidadUsoCliente> getListaClientesByUnidadUso(int numUnidadUso, long numInscripcion) throws Exception {
        return this.facadeSuministroLocal.getListaClientesByUnidadUso(numUnidadUso, numInscripcion);
    }

    public Boolean ingresarClienteUnidadUso(TbUnidadUsoCliente tbUnidadUsoCliente) throws Exception {
        return this.facadeSuministroLocal.ingresarClienteUnidadUso(tbUnidadUsoCliente);
    }

    public Boolean actualizarClienteUnidadUso(TbUnidadUsoCliente tbUnidadUsoCliente) throws Exception {
        return this.facadeSuministroLocal.actualizarClienteUnidadUso(tbUnidadUsoCliente);
    }

    public TbUnidadUsoCliente getClienteUnidadUso(Integer numAuto) throws Exception {
        return this.facadeSuministroLocal.getClienteUnidadUso(numAuto);
    }

    public TbCliente buscarPropietario(long num_inscripcion) throws Exception {
        return facadeSuministroLocal.buscarPropietario(num_inscripcion);
    }

    public boolean darAltaUnidadUso(TbUnidadUso tbUniduso, TbSuministro sumi) throws Exception {
        return this.facadeSuministroLocal.darAltaUnidadUso(tbUniduso, sumi);
    }

    public boolean registrarFactibilidad(long numSolicitud, boolean chkNoSolicitado, ObjetoRegistrarFactibilidad objetoRegistrarFactibilidad) throws NullPointerException, IllegalArgumentException, Exception {
        return facadeFactibilidadLocal.registrarFactibilidad(numSolicitud, chkNoSolicitado, objetoRegistrarFactibilidad);
    }

    public List<TbMaterialConexion> getTodosMateriales() throws Exception {
        return facadeFactibilidadLocal.getTodosMateriales();
    }

    public TO_SuministroHeader buscarSolicitud_Fact(long num_solicitud, String idAreaConsulta) throws ExceptionAdministrarFactibilidad, Exception {
        return facadeFactibilidadLocal.buscarSolicitud_Fact(num_solicitud, idAreaConsulta);
    }

    public TbFactibilidad buscarFactibilidad(long numFactibilidad) throws Exception {
        return facadeFactibilidadLocal.buscarFactibilidad(numFactibilidad);
    }

    public TbFactibilidad buscarFactibilidadxNumSolicitud(long numSolicitud) throws Exception {
        return facadeFactibilidadLocal.buscarFactibilidadxNumSolicitud(numSolicitud);
    }

    public TO_TableBeanBinding_FactibilidadOficioRpta buscarFactibilidadOficioRpta(long numFactibilidad) throws ExceptionAdministrarFactibilidad, Exception {
        return facadeFactibilidadLocal.buscarFactibilidadOficioRpta(numFactibilidad);
    }

    public ca_FactibilidadToPredio getPredioFromFactibilidad(Long numFactibilidad) throws Exception {
        return facadePredioLocal.getPredioFromFactibilidad(numFactibilidad);
    }

    public boolean buscarNumInscripcion_x_NumFactibilidad(Long numFactibilidad) throws Exception {
        return facadePredioLocal.buscarNumInscripcion_x_NumFactibilidad(numFactibilidad);
    }

    public Boolean registrarPresupuestoFactibilidadAndOficioRespuesta(TbOficioRpta tbOficioRpta, List<TbOficioRptaDetalleServicios> listaOficioRptaDetalleServicios) throws Exception {
        return facadeFactibilidadLocal.registrarPresupuestoFactibilidadAndOficioRespuesta(tbOficioRpta, listaOficioRptaDetalleServicios);
    }

    public List<TbFactibilidadUu> getFactibilidadUu(long num_factibilidad) throws Exception {
        return facadeFactibilidadLocal.getFactibilidadUu(num_factibilidad);
    }

    public List<ca_TableBeanBinding_PredioPorSuministro> buscarDireccionbyDireccion(int idProvincia, int idDistrito, Integer numZona, Integer numVia, String manzana, String lote, String numero) throws Exception {
        return facadePredioLocal.buscarDireccionbyDireccion(idProvincia, idDistrito, numZona, numVia, manzana, lote, numero);
    }

    public List<TbOficioRptaDetalleServicios> getOficioDetalle(Long num_oficio, int anio) {
        return facadeFactibilidadLocal.getOficioDetalle(num_oficio, anio);
    }

    public TbOficioRpta buscarActualOficioRpta(long num_solicitud) {

        return facadeFactibilidadLocal.buscarActualOficioRpta(num_solicitud);
    }
    
    public TbOficioRpta buscarActualOficioRptaNumContrato(int num_contrato) throws Exception{
        return facadeFactibilidadLocal.buscarActualOficioRptaNumContrato(num_contrato);
    }

    public List<ca_TableBinding_SuministroPorPredio> buscarSuministroHabilitadoPorNumPredio(Long numPredio) throws Exception {
        return facadeSuministroLocal.buscarSuministroHabilitadoPorNumPredio(numPredio);
    }

    public TbOficioRpta buscarActualOficioRptaByNumSoliAndNumFactibi(long numSolicitud, long numFactibilidad) throws Exception {
        return facadeFactibilidadLocal.buscarActualOficioRptaByNumSoliAndNumFactibi(numSolicitud, numFactibilidad);
    }

    public Boolean verificarCaducidadFactibilidad(long num_solicitud) throws Exception {
        return facadeFactibilidadLocal.verificarCaducidadFactibilidad(num_solicitud);
    }

    public void insertarDiametroEjecucion(TbDiametroEjecutor diametroEjecutor) throws Exception {
        facadeDiametroEjecucionLocal.insertarDiametroEjecucion(diametroEjecutor);
    }

    public void actualizarDiametroEjecucion(TbDiametroEjecutor diametroEjecutor) throws Exception {
        facadeDiametroEjecucionLocal.actualizarDiametroEjecucion(diametroEjecutor);
    }

    public void darBajaDiametroEjecucion(TbDiametroEjecutor diametroEjecutor) throws Exception {
        facadeDiametroEjecucionLocal.actualizarDiametroEjecucion(diametroEjecutor);
    }

    public List<TbDiametroEjecutor> getListaDiametroEjecutor() {
        return facadeDiametroEjecucionLocal.getListaDiametroEjecutor();
    }

    public List<TbDiametroEjecutor> getListaDiametroEjecutor_ProvDist(int id_provincia, int id_distrito) throws Exception {
        return facadeDiametroEjecucionLocal.getListaDiametroEjecutor_ProvDist(id_provincia, id_distrito);
    }

    public TbDiametroEjecutor buscarDiametroEjecutor(long idDiametroEjecutor) {
        return facadeDiametroEjecucionLocal.buscarDiametroEjecutor(idDiametroEjecutor);
    }

    public List<ca_TableBeanBinding_DiametroEjecucion> getListaTodosDiametroEjecutor(int id_provincia, int id_distrito, long id_diamEjec) throws Exception {
        return facadeDiametroEjecucionLocal.getListaTodosDiametroEjecutor(id_provincia, id_distrito, id_diamEjec);
    }

    public List<ca_TableBeanBinding_DiametroEjecucion> getListaTodosDiametroEjecutor() throws Exception {
        return facadeDiametroEjecucionLocal.getListaTodosDiametroEjecutor(-1, -1, -1);
    }

    public String buscarMedidorAsignado(Long num_inscripcion) throws Exception {
        return facadeSuministroLocal.buscarMedidorAsignado(num_inscripcion);
    }

    public boolean guardarTbCiclo(TbCiclo tbCiclo) throws Exception {
        return this.facadeAdministrarTablasLocal.guardarTbCiclo(tbCiclo);
    }

    public boolean guardarTbGrupo(TbGrupo tbGrupo) throws Exception {
        return this.facadeAdministrarTablasLocal.guardarTbGrupo(tbGrupo);
    }

    public boolean actualizarTbCiclo(TbCiclo tbCiclo) throws Exception {
        return this.facadeAdministrarTablasLocal.actualizarTbCiclo(tbCiclo);
    }

    public boolean eliminarTbCiclo(TbCiclo tbCiclo) throws Exception {
        return this.facadeAdministrarTablasLocal.eliminarTbCiclo(tbCiclo);
    }

    public boolean guardarTbCicloMedicion(TbCicloMedicion tbCicloMedicion) throws Exception {
        return this.facadeAdministrarTablasLocal.guardarTbCicloMedicion(tbCicloMedicion);
    }

    public boolean actualizarTbCicloMedicion(TbCicloMedicion tbCicloMedicion) throws Exception {
        return this.facadeAdministrarTablasLocal.actualizarTbCicloMedicion(tbCicloMedicion);
    }

    public boolean eliminarTbCicloMedicion(TbCicloMedicion tbCicloMedicion) throws Exception {
        return this.facadeAdministrarTablasLocal.eliminarTbCicloMedicion(tbCicloMedicion);
    }

    public List<TbCiclo> listarCiclos() {
        return this.facadeAdministrarTablasLocal.listarCiclos();
    }

    public List<TbCicloMedicion> listarCiclosMedicion() {
        return this.facadeAdministrarTablasLocal.listarCiclosMedicion();
    }

    public TbCiclo buscarTbCiclo(TbCicloPK tbCicloPK) {
        return this.facadeAdministrarTablasLocal.buscarTbCiclo(tbCicloPK);
    }

    public TbCicloMedicion buscarTbCicloMedicion(TbCicloMedicionPK tbCicloMedicionPK) {
        return this.facadeAdministrarTablasLocal.buscarTbCicloMedicion(tbCicloMedicionPK);
    }

    public String getListaCiclo_STO() {
        JSONArray list = null;
        try {
            list = SeudoTO.getListaCiclos(this.facadeAdministrarTablasLocal.listarCiclos());
        } catch (Exception ex) {
        }
        return list.toString();
    }

    public String getListaGrupo_STO() {
        JSONArray list = null;
        try {
            List<TbGrupo> lista = this.facadeAdministrarTablasLocal.listarGrupos();
            OrdenaListas.ordenarTbGrupo(lista, true);
            list = SeudoTO.getListaGrupos(lista);
        } catch (Exception ex) {
        }
        return list.toString();
    }

    public List<TbGrupo> getListaGrupo() {
        return this.facadeAdministrarTablasLocal.listarGrupos();
    }

    public List<TbCiclo> listarCiclos(int provincia, int distrito) throws Exception {
        return this.facadeAdministrarTablasLocal.listarCiclos(provincia, distrito);
    }

    public List<TO_Ciclos> getCiclos(int provincia, int distrito) throws Exception {
        return this.facadeAdministrarTablasLocal.getCiclos(provincia, distrito);
    }

    public int numeroCiclosPorProvinciaDistrito(int provincia, int distrito) throws Exception {
        return this.facadeAdministrarTablasLocal.numeroCiclosPorProvinciaDistrito(provincia, distrito);
    }

    public List<TO_CicloMedicion> getListaCicloMedi_STO(int id_provincia_user, int id_distrito_user) {
        List<TO_CicloMedicion> list = null;
        try {
            list = SeudoTO.getListaCiclosMedicion(this.facadeAdministrarTablasLocal.listarCiclosMedicion(), id_provincia_user, id_distrito_user);
        } catch (Exception ex) {
        }
        return list;
    }

    /****/
    public TbServicio buscarServicio(int num_servicio) {
        return facadeAdministrarTablasLocal.buscarServicio(num_servicio);
    }

    public List<TbServicio> obtenerTodosServicios() {
        return facadeAdministrarTablasLocal.obtenerTodosServicios();
    }

    public void eliminarServicio(TbServicio servicio) throws Exception {
        facadeAdministrarTablasLocal.eliminarServicio(servicio);
    }

    public TbGrupo buscarTbGrupo(int numGrupo) {
        return facadeAdministrarTablasLocal.buscarTbGrupo(numGrupo);
    }

    public boolean actualizarTbGrupo(TbGrupo tbGrupo) throws ExceptionAdministrarTablas {
        return facadeAdministrarTablasLocal.actualizarTbGrupo(tbGrupo);
    }

    public boolean eliminarTbGrupo(TbGrupo tbGrupo) throws ExceptionAdministrarTablas {
        return facadeAdministrarTablasLocal.eliminarTbGrupo(tbGrupo);
    }

    public boolean verificaSuministroPadre(Long numInscripcion) throws ExceptionAdministrarSuministro {
        return facadeSuministroLocal.verificaSuministroPadre(numInscripcion);
    }

    public List<TbSolicitudDatosComplementarios> buscarTbSolicitudDatosComplementarios(Long numSolicitud) throws Exception {
        return this.facadeFactibilidadLocal.buscarTbSolicitudDatosComplementarios(numSolicitud);
    }

    public TbSolicitudDatosComplementarios buscarTbSolicitudDatosComplementarios(TbSolicitudDatosComplementariosPK tbSolicitudDatosComplementariosPK) throws Exception {
        return this.facadeFactibilidadLocal.buscarTbSolicitudDatosComplementarios(tbSolicitudDatosComplementariosPK);
    }

    public boolean buscarSuministroxNumContrato(int numContrato) throws Exception {
        return this.facadeSuministroLocal.buscarSuministroxNumContrato(numContrato);
    }

    public TO_DatosRegSum buscarDatosSuministro(Integer numContrato, String tipoSuministro) throws ExceptionAdministrarSuministro, Exception {
        return this.facadeSuministroLocal.buscarDatosSuministro(numContrato, tipoSuministro);
    }

    public TO_DatosRegSum buscarDatosSuministroSecundario(Integer numContrato, long numInscripcionPadre, Long numPredio, String tipoSuministro) throws ExceptionAdministrarSuministro, Exception {
        return this.facadeSuministroLocal.buscarDatosSuministroSecundario(numContrato, numInscripcionPadre, numPredio, tipoSuministro);
    }

    public TO_DatosRegSum buscarDatosSuministroHijo(long numInscripcionPadre, Long numPredio, String tipoSuministro) throws ExceptionAdministrarSuministro, Exception {
        return this.facadeSuministroLocal.buscarDatosSuministroHijo(numInscripcionPadre, numPredio, tipoSuministro);
    }

    public List<ca_TableBeanBinding_UnidadUso_Suministro> buscarUnidadUso_Suministro(Long num_inscripcion) throws Exception {
        return facadeSuministroLocal.buscarUnidadUso_Suministro(num_inscripcion);
    }

    public SuministroUnidadesUso buscarSuministroUnidadesUso(Long numInscripcion) throws ExceptionUsuario, ExceptionAdministrarSuministro, Exception {
        return facadeSuministroLocal.buscarSuministroUnidadesUso(numInscripcion);
    }

    public String findSumiTitularByNumInscripcionIdCliente(String numInscripcion, String idCliente) throws Exception {
        return facadeSuministroLocal.findSumiTitularByNumInscripcionIdCliente(numInscripcion, idCliente);
    }

    public TbCliente buscarCliente_UnidadUso(Long numUnidad) throws Exception {
        return facadeSuministroLocal.buscarCliente_UnidadUso(numUnidad);
    }

    public List<TbSuministroTitular> findSumiTitularByNumInscripcionByNativeSQL(Long numInscripcion) throws Exception {
        return facadeSuministroLocal.findSumiTitularByNumInscripcionByNativeSQL(numInscripcion);
    }

    public List<TO_TableBeanBinding_SumiUsuario> findSumiTitularByNumInscripcionByQuerySQL(Long numInscripcion) throws Exception {
        return facadeSuministroLocal.findSumiTitularByNumInscripcionByQuerySQL(numInscripcion);
    }

    public TableBeanBinding_BuscarPredioPorNumInscripcion buscarPredioPorNumInscripcion(Long numInscripcion) throws ExceptionAdministrarSuministro, Exception {
        return facadeSuministroLocal.buscarPredioPorNumInscripcion(numInscripcion);
    }

    public void actualizarUnidadUso(TbUnidadUso tbUnidadUso) throws Exception {
        this.facadeSuministroLocal.actualizarUnidadUso(tbUnidadUso);
    }

    public void eliminarUnidadUso(TbUnidadUso tbUnidadUso) throws Exception {
        this.facadeSuministroLocal.eliminarUnidadUso(tbUnidadUso);
    }

    public void registrarUnidadUso(TbUnidadUso tbUnidadUso) throws Exception {
        this.facadeSuministroLocal.registrarUnidadUso(tbUnidadUso);
    }

    public Long registrarPredioDesdeSuministroPadre(ObjetoRegistrarPredio orp, Long numInscripcionPadre) throws ExceptionAdministrarSuministro, Exception {
        return this.facadeSuministroLocal.registrarPredioDesdeSuministroPadre(orp, numInscripcionPadre);
    }

    public Long actualizarPredioSinComplementario(TbPredio tbPredio, TbPredioDireccion tbPredioDireccion, TbPredioTitular tbPredioTitular) throws Exception {
        return this.facadeSuministroLocal.actualizarPredioSinComplementario(tbPredio, tbPredioDireccion, tbPredioTitular);
    }

    public boolean isAsignadoCliente_UnidadUso(Long numUnidad) throws Exception {
        return facadeSuministroLocal.isAsignadoCliente_UnidadUso(numUnidad);
    }

    public Long buscarSuministroACPorNumInscripcionPadre(Long numInscripcion) throws Exception {
        return this.facadeSuministroLocal.buscarSuministroACPorNumInscripcionPadre(numInscripcion);
    }

    public TbUnidadUso registrarUnidadUso(TbUnidadUso tbUnidadUso, Long numInscripcion, TbClientePK cliente, List<TbUnidadUso> listaUnidProrr, TbUnidadUsoNombreComercial tbUnidadUsoNombreComercial) throws RuntimeException {
        return facadeSuministroLocal.registrarUnidadUso(tbUnidadUso, numInscripcion, cliente, listaUnidProrr,tbUnidadUsoNombreComercial);
    }

    public TbUnidadUso actualizarUnidadUso(TbUnidadUso tbUnidadUso, TbClientePK cliente, List<TbUnidadUso> listaUnidProrr,TbUnidadUsoNombreComercial tbUnidadUsoNombreComercial) throws RuntimeException {
        return facadeSuministroLocal.actualizarUnidadUso(tbUnidadUso, cliente, listaUnidProrr,tbUnidadUsoNombreComercial);
    }

    public String buscarnombre_Cliente(List<TO_Consulta> parametros) throws Exception {
        return facadeAdministrarTablasLocal.consultaDirectaSQL(NombreConsultaSQL.NombreCLiente, parametros);
    }

    public TableBeanBinding_Cliente getTableBeanBinding_Cliente(TbClientePK tbClientePK) throws Exception {
        return this.facadeSuministroLocal.getTableBeanBinding_Cliente(tbClientePK);
    }

    public TableBeanBinding_ClienteDireccion getTableBeanBinding_ClienteDireccion(Long idDireccionCliente) throws Exception {
        return this.facadeSuministroLocal.getTableBeanBinding_ClienteDireccion(idDireccionCliente);
    }

    public boolean anularSuministro(long idSuministro, boolean opAnularPredio, boolean opAnularSuministroHijo, String observaciones) throws ExceptionAdministrarSuministro {
        return this.facadeSuministroLocal.anularSuministro(idSuministro, opAnularPredio, opAnularSuministroHijo, observaciones);
    }

    public boolean activarSuministro(long idSuministro, boolean opActivarPredio, boolean opAactivarSuministroHijo, Boolean flagActivarFacturacion, String observaciones) throws ExceptionAdministrarSuministro {
        return this.facadeSuministroLocal.activarSuministro(idSuministro, opActivarPredio, opAactivarSuministroHijo, flagActivarFacturacion, observaciones);
    }

    public List<TbPredio> buscarPredios_AP_Cat(Long numPredio, TbManzana manzana, int lote, int sublote, String direccion, int provincia, int distrito, Long numInscripcion) throws Exception {
        return facadePredioLocal.buscarPredios_AP_Cat(numPredio, manzana, lote, sublote, direccion, provincia, distrito, numInscripcion);
    }

    public TableBeanBinding_PredioTitular getTableBeanBinding_PredioTitular(Long numPredio) throws Exception {
        return facadePredioLocal.getTableBeanBinding_PredioTitular(numPredio);
    }

    public List<TbSectorComercial> buscaSectoresComerciales(int idProvincia, int idDistrito) throws Exception {
        return this.facadeAdministrarTablasLocal.buscaSectoresComerciales(idProvincia, idDistrito);
    }
    
    public List<TbSectorOperacional> buscaSectoresOperacionales(int idProvincia, int idDistrito) throws Exception {
        return this.facadeAdministrarTablasLocal.buscaSectoresOperacionales(idProvincia, idDistrito);
    }

    public List<ca_TableBeanBinding_ObjetoTipo> buscaSituacionConexion(String nombreColumna) throws Exception {
        return this.facadeAdministrarTablasLocal.buscaSituacionConexion(nombreColumna);
    }

    public TbSectorComercial buscarSectorComercial(int idSectorComercial, int idProvincia, int idDistrito) throws Exception {
        TbSectorComercialPK tbSectorComercialPK = new TbSectorComercialPK(idSectorComercial, idProvincia, idDistrito);
        return this.facadeAdministrarTablasLocal.buscaSectorComercial(tbSectorComercialPK);
    }

    public TO_SectorComercial buscarTO_SectorComercial(int idSectorComercial, int idProvincia, int idDistrito) throws Exception {
        TbSectorComercialPK tbSectorComercialPK = new TbSectorComercialPK(idSectorComercial, idProvincia, idDistrito);
        TO_SectorComercial sectorComercial = null;
        TbSectorComercial tbSectorComercial = this.facadeAdministrarTablasLocal.buscaSectorComercial(tbSectorComercialPK);
        if (tbSectorComercial != null) {
            sectorComercial = new TO_SectorComercial();
            sectorComercial.setIdSector(tbSectorComercial.getTbSectorComercialPK().getIdSectorComercial());
            sectorComercial.setIdProvincia(tbSectorComercial.getTbSectorComercialPK().getIdProvincia());
            sectorComercial.setIdDistrito(tbSectorComercial.getTbSectorComercialPK().getIdDistrito());
            sectorComercial.setDescripcion(tbSectorComercial.getDescripcionSector());
            sectorComercial.setProvincia(tbSectorComercial.getTbDistrito().getTbProvincia().getDescripcionProvincia());
            sectorComercial.setDistrito(tbSectorComercial.getTbDistrito().getDescripcionDistrito());
        }
        return sectorComercial;
    }

    public TO_SuministroHeader obtenerInfoDocumentosInvolucradosFactibilidad(Long numFactibilidad) throws ExceptionAdministrarFactibilidad, Exception {
        return this.facadeFactibilidadLocal.obtenerInfoDocumentosInvolucradosFactibilidad(numFactibilidad);
    }

    public TbFactibilidad buscarFactibilidadPorNumFactibilidad(Long numFactibilidad) throws ExceptionAdministrarFactibilidad, Exception {
        return this.facadeFactibilidadLocal.buscarFactibilidadPorNumFactibilidad(numFactibilidad);
    }

    public boolean guardaSectorComercial(TbSectorComercial tbSectorComercial) throws Exception {
        return this.facadeAdministrarTablasLocal.guardaSectorComercial(tbSectorComercial);
    }

    public boolean eliminaSectorComercial(TbSectorComercialPK tbSectorComercialPK) throws Exception {
        return this.facadeAdministrarTablasLocal.eliminaSectorComercial(tbSectorComercialPK);
    }

    public void guardarTbManzana(TbManzana tbManzana) throws Exception {
        facadeAdministrarTablasLocal.guardarTbManzana(tbManzana);
    }

    public void actualizarTbManzana(TbManzana tbManzana) throws Exception {
        facadeAdministrarTablasLocal.actualizarTbManzana(tbManzana);
    }

    public TbManzana buscarTbManzana(TbManzanaPK tbManzanaPK) {
        return facadeAdministrarTablasLocal.buscarTbManzana(tbManzanaPK);
    }

    public List<ca_TableBeanBinding_ManzanasBySectorComercial> getManzanasBySectorComercial(int idProvincia, int idDistrito, int idSectorComercial) throws Exception {
        return facadePredioLocal.getManzanasBySectorComercial(idProvincia, idDistrito, idSectorComercial);
    }

    public void guardarTbVia(TbVia tbVia) throws Exception {
        facadeAdministrarTablasLocal.guardarTbVia(tbVia);
    }

    public void actualizarTbVia(TbVia tbVia) throws Exception {
        facadeAdministrarTablasLocal.actualizarTbVia(tbVia);
    }

    public void guardarTbZona(TbZona tbZona) throws Exception {
        facadeAdministrarTablasLocal.guardarTbZona(tbZona);
    }

    public void actualizarTbZona(TbZona tbZona) throws Exception {
        facadeAdministrarTablasLocal.actualizarTbZona(tbZona);
    }

    public String actualizarPredio(TbPredio predio, TbPredioComplementario predioComplementario, TbPredioDireccion predioDireccion, TbPredioTitular predioTitular) throws Exception {
        return facadePredioLocal.actualizarPredio(predio, predioComplementario, predioDireccion, predioTitular);
    }

    public List<ca_TableBeanBinding_ZonasByProvinciaDistrito> getZonasByProvinciaDistrito(int idProvincia, int idDistrito) throws Exception {
        return facadePredioLocal.getZonasByProvinciaDistrito(idProvincia, idDistrito);
    }

    public List<ca_TableBeanBinding_ViasByProvinciaDistrito> getViasByProvinciaDistrito(int idProvincia, int idDistrito) throws Exception {
        return facadePredioLocal.getViasByProvinciaDistrito(idProvincia, idDistrito);
    }
    
    public List<TO_ProyectoConexiones> obtenerProyectoConexionesByProvinciaDistrito(int idProvincia, int idDistrito) throws Exception {
        return facadePredioLocal.obtenerProyectoConexionesByProvinciaDistrito(idProvincia, idDistrito);
    }
    
    public TbProyectoConexiones obtenerProyectoConexionesById(Long idProyectoConexion) throws Exception {
        return facadePredioLocal.obtenerProyectoConexionesById(idProyectoConexion);
    }
    
    public void guardarProyectoConexiones(TO_ProyectoConexiones toProyectoConexiones) throws Exception {
        facadePredioLocal.guardarProyectoConexiones(toProyectoConexiones);
    }

    public TO_BeneficiarioProyectoConexiones obtenerDatosBeneficiarioProyectoConexiones(Long numPredio) throws Exception{
        return facadePredioLocal.obtenerDatosBeneficiarioProyectoConexiones(numPredio);
    }
    
    public List<TO_ProyectoConexiones> obtenerProyectoConexionesDeBeneficiario(String idTipoDocumentoT, String numDocumento, Integer idProvincia, Integer idDistrito) throws Exception{
        return facadePredioLocal.obtenerProyectoConexionesDeBeneficiario(idTipoDocumentoT, numDocumento, idProvincia, idDistrito);
    }
            
    public String buscarSuministro_Predio_AP_Cat(Long numPredio) throws Exception {
        return facadePredioLocal.buscarSuministro_Predio_AP_Cat(numPredio);
    }

    public TO_SuministroHeader buscarContrato_Suministro(int numContrato, int tipoSuministro) throws ExceptionAdministrarSuministro, Exception {
        return facadeSuministroLocal.buscarContrato_Suministro(numContrato, tipoSuministro);
    }

    public TbContratoSuministro buscarContrato(int numContrato) throws Exception {
        return facadeSuministroLocal.buscarContrato(numContrato);
    }

    public boolean actualizarContrato(TbContratoSuministro tbContratoSuministro) throws Exception {
        return facadeSuministroLocal.actualizarContrato(tbContratoSuministro);
    }

    public boolean poseePredioContrato_Suministro(int numContrato) throws ExceptionAdministrarSuministro, Exception {
        return facadeSuministroLocal.poseePredioContrato_Suministro(numContrato);
    }

    public TO_SuministroGrupo buscarTO_SuministroGrupo(Long nunInscripcion) throws ExceptionUsuario, ExceptionAdministrarSuministro, Exception {
        return facadeSuministroLocal.buscarTO_SuministroGrupo(nunInscripcion);
    }

    public List<TO_SuministroGrupo> asignarGruposASuministros(List<TO_SuministroGrupo> suministroGrupos, Boolean grupoParaImpresionRecibos) throws Exception {
        return facadeSuministroLocal.asignarGruposASuministros(suministroGrupos, grupoParaImpresionRecibos);
    }

    public TO_SuministroGrupo buscarTO_SuministroConGrupo(Long numInscripcion) throws ExceptionAdministrarSuministro, Exception {
        return facadeSuministroLocal.buscarTO_SuministroConGrupo(numInscripcion);
    }

    public TO_SuministroCiclos buscarCambiarSumnistroCiclo(Long numInscripcion) throws ExceptionUsuario, ExceptionAdministrarSuministro, Exception {
        return facadeSuministroLocal.buscarCambiarSumnistroCiclo(numInscripcion);
    }

    public boolean asignarGrupoASuministro(Long numInscripcion, Integer numGrupo, Boolean retirarDeGrupo, String motivo, Boolean grupoParaImpresionRecibos) throws ExceptionAdministrarSuministro, Exception {
        return facadeSuministroLocal.asignarGrupoASuministro(numInscripcion, numGrupo, retirarDeGrupo, motivo, grupoParaImpresionRecibos);
    }

    public boolean actualizarCicloSuministro(long numInscripcion, int idCiclo) throws ExceptionAdministrarSuministro, Exception {
        return facadeSuministroLocal.actualizarCicloSuministro(numInscripcion, idCiclo);
    }

    public TO_Provincia buscarProvincia(int idProvincia) throws Exception {
        return this.facadePredioLocal.buscarProvincia(idProvincia);
    }

    public TO_Distrito buscarDistrito(int idProvincia, int idDistrito) throws Exception {
        return this.facadePredioLocal.buscarDistrito(idProvincia, idDistrito);
    }

    public TO_AdministrarSuministro cargarListaSuministroUsuario(long codigoSumi) throws ExceptionUsuario, ExceptionAdministrarSuministro, Exception {
        return facadeSuministroLocal.cargarListaSuministroUsuario(codigoSumi);
    }

    public TO_SuministroHeader buscarInfoSuministro(Long numInscripcion) throws RuntimeException {
        return facadeSuministroLocal.buscarInfoSuministro(numInscripcion);
    }

    public SuministroPadreConHIjos buscarSuministroPadreConHIjos(Long numInscirpcion) throws ExceptionAdministrarSuministro, Exception {
        return facadeSuministroLocal.buscarSuministroPadreConHIjos(numInscirpcion);
    }

    public SuministroSecuenciaRutasLecturas buscarSuministroSecuenciaLecturas(long nunInscripcion) throws ExceptionUsuario, ExceptionAdministrarSuministro, Exception {
        return facadeSuministroLocal.buscarSuministroSecuenciaLecturas(nunInscripcion);
    }

    public List<TbRutaLectura> buscaRutaLectura(int idProvincia, int idDistrito) throws Exception {
        return facadeSuministroLocal.buscaRutaLectura(idProvincia, idDistrito);
    }

    public DataSuministroFactibilidad buscarServiciosSuministro(Long numInscripcion, Boolean independizacion) throws ExceptionAdministrarSuministro, ExceptionUsuario, Exception {
        return facadeSuministroLocal.buscarServiciosSuministro(numInscripcion,independizacion);
    }

    public List<TbCicloMedicion> buscarCiclosMedicionProvinciaDistrito(int id_provincia, int id_distrito, int idCiclo, TbPeriodoPK tbPeriodoPK) throws Exception {
        return facadeAdministrarTablasLocal.buscarCiclosMedicionProvinciaDistrito(id_provincia, id_distrito, idCiclo, tbPeriodoPK);
    }

    public void registrarConexionAgua(TbConexionAgua tbConexionAgua) throws ExceptionComercial, Exception {
        facadeSuministroLocal.registrarConexionAgua(tbConexionAgua);
    }

    public void registrarConexionDesague(TbConexionDesague tbConexionDesague) throws ExceptionComercial, Exception {
        facadeSuministroLocal.registrarConexionDesague(tbConexionDesague);
    }

    public TO_SectorServicio buscarSectorAgua(int idProvincia, int idDistrito, int numSectorAgua) throws RuntimeException {
        return facadeAdministrarTablasLocal.buscarSectorAgua(idProvincia, idDistrito, numSectorAgua);
    }

    public TO_SectorServicio buscarSectorDesague(int idProvincia, int idDistrito, int numSectorDesague) throws RuntimeException {
        return facadeAdministrarTablasLocal.buscarSectorDesague(idProvincia, idDistrito, numSectorDesague);
    }

    public List<TO_SectorServicio> buscarSectorAgua() throws RuntimeException {
        return facadeAdministrarTablasLocal.buscarTodosSectorAgua();
    }
    
    public List<TO_SectorServicio> buscarTodosSectorCalidadAgua() throws RuntimeException {
        return facadeAdministrarTablasLocal.buscarTodosSectorCalidadAgua();
    }
     
    public TO_SectorServicio buscarSectorCalidadAguaByNumSector(int numSectorCalidadAgua) throws RuntimeException {
        return facadeAdministrarTablasLocal.buscarSectorCalidadAguaByNumSector(numSectorCalidadAgua);
    }

    public List<TO_SectorServicio> buscarSectorDesague() throws RuntimeException {
        return facadeAdministrarTablasLocal.buscarTodosSectorDesague();
    }

    public void registrarSectorAgua(TbSectorAgua tbSectorAgua) throws Exception {
        facadeAdministrarTablasLocal.registrarSectorAgua(tbSectorAgua);
    }

    public void actualizarSectorAgua(TbSectorAgua tbSectorAgua) throws Exception {
        facadeAdministrarTablasLocal.actualizarSectorAgua(tbSectorAgua);
    }
    
    public void guardarSectorCalidadAgua(TbSectorCalidadAgua tbSectorCalidadAgua) throws Exception {
        facadeAdministrarTablasLocal.guardarSectorCalidadAgua(tbSectorCalidadAgua);
    }

    public void registrarSectorDesague(TbSectorDesague tbSectorDesague) throws Exception {
        facadeAdministrarTablasLocal.registrarSectorDesague(tbSectorDesague);
    }

    public void actualizarSectorDesague(TbSectorDesague tbSectorDesague) throws Exception {
        facadeAdministrarTablasLocal.actualizarSectorDesague(tbSectorDesague);
    }

    public List<TbSecuenciaLectura> buscarSecuenciasRutaLectura(int id_Ruta) throws Exception {
        return facadeSuministroLocal.buscarSecuenciasRutaLectura(id_Ruta);

    }

    public List<Long> secuenciarSuministros_x_Grupo(List<TO_SecuenciarSuministro_x_Grupo> lista) {
        return facadeSuministroLocal.secuenciarSuministros_x_Grupo(lista);
    }

    public TO_FactibilidadPredio buscarTOPredioFactibilidad(long numFactibilidad, int idProvincia, int idDistrito, int numSector, int manzana, int lote, int subLote) throws ExceptionComercial, RuntimeException {
        return this.facadeFactibilidadLocal.buscarTOPredioFactibilidad(numFactibilidad, idProvincia, idDistrito, numSector, manzana, lote, subLote);
    }

    public void asignarFactibilidadAPredio(long numFactibilidad, long numPredio) throws ExceptionComercial, RuntimeException {
        facadeFactibilidadLocal.asignarFactibilidadAPredio(numFactibilidad, numPredio);
    }

    public TO_PromedioSuministro buscarPromedioSuministro(Long numInscripcion) throws ExceptionAdministrarSuministro, Exception {
        return facadeSuministroLocal.buscarPromedioSuministro(numInscripcion);
    }

    public List<TbCiiu> listarTbCiius() throws RuntimeException {
        return facadeAdministrarTablasLocal.listarTbCiius();
    }

    public TbCiiu buscarTbCiiu(TbCiiuPK tbCiiuPK) throws Exception {
        return facadeAdministrarTablasLocal.buscarTbCiiu(tbCiiuPK);
    }

    public void registrarTbCiiu(TbCiiu tbCiiu) throws Exception {
        facadeAdministrarTablasLocal.registrarTbCiiu(tbCiiu);
    }

    public void actualizarTbCiiu(TbCiiu tbCiiu) throws Exception {
        facadeAdministrarTablasLocal.actualizarTbCiiu(tbCiiu);
    }

    public void eliminarTbCiiu(TbCiiu tbCiiu) throws Exception {
        facadeAdministrarTablasLocal.eliminarTbCiiu(tbCiiu);
    }

    public RespuestaRegistrarSuministro registrarSuministroUF(ObjetoRSUF objetoRSUF) throws RuntimeException {
        return facadeSuministroLocal.registrarSuministroUF(objetoRSUF);
    }

    public RespuestaRegistrarSuministro registrarSuministroMP(ObjetoRSMP objetoRSMP) throws RuntimeException {
        return facadeSuministroLocal.registrarSuministroMP(objetoRSMP);
    }

    public void darBajaUnidadUso(Long numUnidadUso, List<TbUnidadUso> tbUnidadUsos) throws RuntimeException {
        facadeSuministroLocal.darBajaUnidadUso(numUnidadUso, tbUnidadUsos);
    }

    public TbSecuenciaReparto buscarSecuenciaReparto(TbSecuenciaRepartoPK repartoPK) throws Exception {
        return facadeSuministroLocal.buscarSecuenciaReparto(repartoPK);
    }

    public TbRutaReparto buscarRutaReparto(int idCorrRutaReparto) throws Exception {
        return facadeSuministroLocal.buscarRutaReparto(idCorrRutaReparto);
    }

    public SuministroSecuenciaRutasLecturas buscarSuministroSecuenciaReparto(Long nunInscripcion) throws ExceptionUsuario, ExceptionAdministrarSuministro, Exception {
        return facadeSuministroLocal.buscarSuministroSecuenciaReparto(nunInscripcion);
    }

    public boolean guardaSecuenciaReparto(Integer rutaReparto, Long inscripcion, Integer secuencia, String obs, Integer prov, Integer dist) throws Exception {
        return facadeSuministroLocal.guardaSecuenciaReparto(rutaReparto, inscripcion, secuencia, obs, prov, dist);
    }

    public SolicitudSuministro buscarInfoRptaSimpleSolicitud(long numSolicitud) throws RuntimeException {
        return facadeSuministroLocal.buscarInfoRptaSimpleSolicitud(numSolicitud);
    }

    public SolicitudSuministro buscarInfoRptaSimpleSolicitudOficioRespuesta(long numSolicitud) throws RuntimeException {
        return facadeSuministroLocal.buscarInfoRptaSimpleSolicitudOficioRespuesta(numSolicitud);
    }

    public SolicitudSuministro buscarInfoRptaSimpleSolicitudOficioRespuesta(long oficioNumero, int oficioAnio,long idCorrZonal) throws Exception,RuntimeException {
        return facadeSuministroLocal.buscarInfoRptaSimpleSolicitudOficioRespuesta(oficioNumero, oficioAnio,idCorrZonal);
    }

    public List<TbRutaReparto> buscaRutasReparto(int idProvincia, int idDistrito) throws Exception {
        return facadeSuministroLocal.buscaRutasReparto(idProvincia, idDistrito);
    }

    public void guardarRutaReparto(TbRutaReparto tbRutaReparto) throws Exception {
        facadeAdministrarTablasLocal.guardarRutaReparto(tbRutaReparto);
    }

    public void editarRutaReparto(TbRutaReparto tbRutaReparto) throws Exception {
        facadeAdministrarTablasLocal.editarRutaReparto(tbRutaReparto);
    }

    public void eliminarRutaReparto(TbRutaReparto tbRutaReparto) throws Exception {
        facadeAdministrarTablasLocal.eliminarRutaReparto(tbRutaReparto);
    }

    public Integer cantSecuencia_RutaReparto(int numCorreRutaReparto) throws Exception {
        return facadeAdministrarTablasLocal.cantSecuencia_RutaReparto(numCorreRutaReparto);
    }

    public void darRespuestaCambioTitular(Boolean rpta, long numSolicitud, String razon) throws RuntimeException {
        facadeSuministroLocal.darRespuestaCambioTitular(rpta, numSolicitud, razon);
    }

    public void realizarCambioTitular(long numSolicitud) throws Exception {
        facadeSuministroLocal.realizarCambioTitular(numSolicitud);
    }

    public TbDistrito buscarDistrito(TbDistritoPK tbDistritoPK) throws RuntimeException {
        return gestionFacadeRemote.buscarDistrito(tbDistritoPK);
    }

    public List<TableBeanBinding_SecuenciaReparto> buscarTBBSecuenciasRutaReparto(int numCorrRuta) {
        return facadeSuministroLocal.buscarTBBSecuenciasRutaReparto(numCorrRuta);
    }

    public List<ca_TableBeanBinding_Suministros_x_CodCastastral> buscarSuministros_especifico(long num_inscripcion) throws Exception {
        return facadeSuministroLocal.buscarSuministros_especifico(num_inscripcion);
    }

    public List<ca_TableBeanBinding_Suministros_x_CodCastastral> buscarSuministros_CodCast(int id_provincia, int id_distrito, int id_sector, int id_manzana, int id_lote, int id_subLote) throws Exception {
        return facadeSuministroLocal.buscarSuministros_CodCast(id_provincia, id_distrito, id_sector, id_manzana, id_lote, id_subLote);
    }

    public List<ca_Suministros_Secuenciar_x_Grupo> buscarSuministros_x_Grupo(int num_grupo) throws Exception {
        return facadeSuministroLocal.buscarSuministros_x_Grupo(num_grupo);
    }

    public boolean activarDesactivarDescuentoPlanilla(Long numInscripcion, String dniTrabajador, String nombreTrabajador, boolean activado) throws ExceptionAdministrarDescuentoPlanilla {
        return facadeAministrarDescuentoPlanilla.activarDesactivarDescuentoPlanilla(numInscripcion, dniTrabajador, nombreTrabajador, activado);
    }

    public TbDescuentoPlanilla buscarDescuentoPlanilla(Long numInscripcion) throws ExceptionAdministrarDescuentoPlanilla {
        return facadeAministrarDescuentoPlanilla.buscarDescuentoPlanilla(numInscripcion);
    }

    public List<ca_TableBeanBinding_Suministros_x_CodCastastral> buscarSuministrosPorIdCliente(String idCliente) throws Exception {
        return facadeSuministroLocal.buscarSuministrosPorIdCliente(idCliente);
    }

    public List<TbDescuentoPlanilla> buscarDescuentoPlanillaPorDniTrabajador(String dniTrabajador) throws ExceptionAdministrarDescuentoPlanilla {
        return facadeAministrarDescuentoPlanilla.buscarDescuentoPlanillaPorDniTrabajador(dniTrabajador);
    }

    public List<TbDescuentoPlanilla> buscarDescuentoPlanillaPorNombreTrabajador(String nombreTrabajador) throws ExceptionAdministrarDescuentoPlanilla {
        return facadeAministrarDescuentoPlanilla.buscarDescuentoPlanillaPorNombreTrabajador(nombreTrabajador);
    }

    public TbSuministroTitular buscarTbSuministroTitularDeSuministro(long numInscripcion) throws RuntimeException {
        return facadeSuministroLocal.buscarTbSuministroTitularDeSuministro(numInscripcion);
    }

    public List<TbCategoria> obtenerCategoriaDelSuministro(long numInscripcion) throws Exception {
        return facadeSuministroLocal.obtenerCategoriaDelSuministro(numInscripcion);
    }

    public Map<Long, Map> guardarInspeccionDesagueIndustrial(TbDesagueIndustrialInspeccion tbDesagueIndustrialInspeccion, TbDesagueIndustrialInspeccionAnexo02 tbDesagueIndustrialInspeccionAnexo02, TbConexionDesague obj_toconexdesa) throws Exception {
        return facadeSuministroLocal.guardarInspeccionDesagueIndustrial(tbDesagueIndustrialInspeccion, tbDesagueIndustrialInspeccionAnexo02, obj_toconexdesa);
    }

    public TbDesagueIndustrialInspeccion buscarInspeccionDesagueIndustrialxSuministro(Long num_inscripcion) throws Exception {
        return facadeSuministroLocal.buscarInspeccionDesagueIndustrialxSuministro(num_inscripcion);
    }

    public List<TbDesagueIndustrialInspeccion> buscarInspeccionesDesagueIndustrialxSuministro(Long num_inscripcion) throws Exception {
        return facadeSuministroLocal.buscarInspeccionesDesagueIndustrialxSuministro(num_inscripcion);
    }

    public TbDesagueIndustrialInspeccion buscarInspeccionDesagueIndustrial(Long id) throws Exception {
        return facadeSuministroLocal.buscarInspeccionDesagueIndustrial(id);
    }

    public TO_Cliente buscarSuministroTitular(Long numSuministro) throws Exception {
        return facadeSuministroLocal.buscarSuministroTitular(numSuministro);
    }
    
    public TO_Cliente buscarSuministroTitularService(Long numSuministro) throws Exception {
        return facadeSuministroLocal.buscarSuministroTitularService(numSuministro);
    }
     
    public void verificarSuministro(Long inscripcion) throws Exception {
        facadeSuministroLocal.verificarSuministro(inscripcion);
    }

    public List<TbCategoria> obtenerCategoriasDelSuministro(Long numInscripcion) throws Exception {
        return facadeSuministroLocal.obtenerCategoriasDelSuministro(numInscripcion);
    }
    
    public List<med_TableBeanBinding_HistoricoConsumoPeriodo> obtenerHistoricoConsumoPorSuministro(Long numInscripcion) throws RuntimeException{
        return facadeSuministroLocal.obtenerHistoricoConsumoPorSuministro(numInscripcion);
    }
    
    public TO_SuministroHeader buscarSuministroEmitirInspeccionVMA(Long numInscripcion) throws RuntimeException{
        return facadeSuministroLocal.buscarSuministroEmitirInspeccionVMA(numInscripcion);
    }

    public TO_DatosSuministro buscarDatosSuministro(Long numInscripcion) throws Exception{
        return facadeSuministroLocal.buscarDatosSuministro(numInscripcion);
    }
    public void servicioActualizarSecuenciasDependientes() throws Exception{
        facadeActualizarSecuenciasLocal.servicioActualizarSecuenciasDependientes();
    }
    
    public DataUsuariosEmpresa buscarUsuarioEmpresaByNumSuministro(Long numSuministro) throws Exception{
        return facadeSuministroLocal.buscarUsuarioEmpresaByNumSuministro(numSuministro);
    }
    
    public List<DataUsuariosEmpresa> buscarUsuarioEmpresaByCodCatrastral(int idProvincia,int idDistrito,int idSector,int idManzana,int lote,int sublote) throws Exception{
        return facadeSuministroLocal.buscarUsuarioEmpresaByCodCatrastral(idProvincia, idDistrito, idSector, idManzana, lote, sublote);
    }
    
    public Long registrarNotificacionRecuperoUsuario(TbRecuperoDirecto tbRecuperoDirecto, List<TbRecuperoDirectoHecho> listaTbRecuperoDirectoHecho)throws Exception{
        return facadeSuministroLocal.registrarNotificacionRecuperoUsuario(tbRecuperoDirecto, listaTbRecuperoDirectoHecho);
    }
    
    public TbRecuperoDirecto obtenerRecuperoDirectoById(Long idCorrRecuperoDirecto) throws Exception{
        return facadeSuministroLocal.obtenerRecuperoDirectoById(idCorrRecuperoDirecto);
    }
    
    public void guardarRecuperoDesIndNoFacturado(Long numInscripcion, BigDecimal montoRecupero)throws Exception{
        facadeSuministroLocal.guardarRecuperoDesIndNoFacturado(numInscripcion, montoRecupero);
    }
    
    public TO_SuministroGrupo verificaSuministroParaProgramaCorteLevantamiento(Long nunInscripcion, Integer codTipoAccion) throws ExceptionUsuario, ExceptionAdministrarSuministro, Exception{
        return this.facadeSuministroLocal.verificaSuministroParaProgramaCorteLevantamiento(nunInscripcion, codTipoAccion);
    }
    
    public DatosReclamoRegistrarSuministro buscarReclamoParaRegistrarSuministro(long numReclamo) throws Exception {
        return facadeSuministroLocal.buscarReclamoParaRegistrarSuministro(numReclamo);
    }

    public DatosReclamoRegistrarSuministro buscarReconsideracionParaRegistrarSuministro(long numRecursoReconsideracion) throws Exception {
        return facadeSuministroLocal.buscarReconsideracionParaRegistrarSuministro(numRecursoReconsideracion);
    }

    public DatosReclamoRegistrarSuministro buscarSolicitudAplicacionParaRegistrarSuministro(long numSolicitudAplicacion) throws Exception {
        return facadeSuministroLocal.buscarSolicitudAplicacionParaRegistrarSuministro(numSolicitudAplicacion);
    }
    
    public DatosSuministroRegistrarSuministro registrarSuministroReclamo(long numInscripcion, int tipoDocumentoReclamo, long numDocumentoReclamo, String idTipoDocumentoTitular, String numDocumentoTitular) throws Exception {
        return facadeSuministroLocal.registrarSuministroReclamo(numInscripcion, tipoDocumentoReclamo, numDocumentoReclamo, idTipoDocumentoTitular, numDocumentoTitular);
    }
    
    public TbClienteRucEstablecimiento buscarClienteRucEstablecimiento(long numInscripcion) throws Exception {
        return facadeSuministroLocal.buscarClienteRucEstablecimiento(numInscripcion);
    }
    
    public void guardarClienteRucEstablecimiento(long numInscripcion, long idCorrClienteRucEstablecimiento, String razonSocial) throws Exception {
        facadeSuministroLocal.guardarClienteRucEstablecimiento(numInscripcion, idCorrClienteRucEstablecimiento, razonSocial);
    }
    
    public TO_SuministroFichaCatastral buscarFichasCatastralesSuministro(Long numInscripcion) throws Exception {
        return facadeSuministroLocal.buscarFichasCatastralesSuministro(numInscripcion);
    }
    
    public TO_FichaCatastral obtenerDatosFichaCatastral(Long numInscripcion) throws Exception {
        return facadeSuministroLocal.obtenerDatosFichaCatastral(numInscripcion);
    }
        
    public TO_FichaCatastralListas_Otass obtenerDatosFichaCatastralListas() throws Exception {
        return facadeSuministroLocal.obtenerDatosFichaCatastralListas();    
    }
    
    public void guardarFichaCatastral(TO_FichaCatastral toFicha) throws Exception {
        facadeSuministroLocal.guardarFichaCatastral(toFicha);
    }
    
    public List<TbSectorCalidadAgua> buscarSectorCalidadAgua(int idProvincia, int idDistrito) throws Exception {
        return facadeAdministrarTablasLocal.buscarSectorCalidadAgua(idProvincia, idDistrito);
    }
    
    public void guardarDireccionRepartoRecibo(long numInscripcion, String direccionReparto) throws Exception {
        facadeSuministroLocal.guardarDireccionRepartoRecibo(numInscripcion, direccionReparto);
    }
    
    public List<ConexionesAgua> buscarConexionesAgua() throws Exception {
        return facadeAdministrarTablasLocal.buscarConexionesAgua();
    }
    
    public void anularFichaCatastral(Long idCorrFichaCatastral, String motivoAnulacion) throws Exception {
        facadeSuministroLocal.anularFichaCatastral(idCorrFichaCatastral, motivoAnulacion);
    }
    public void registrarConsumoEps(TbConsumoEps consumo) throws Exception {
        facadeSuministroLocal.registrarConsumoEps(consumo);
    }
    
    public TO_Cliente_Problema_Web buscarSuministroProblemaService(Long numSuministro) throws Exception {
        return facadeSuministroLocal.buscarSuministroProblemaService(numSuministro);
    }
    
    public TbDesagueIndustrialFacturado buscarUltimoTbDesagueIndustrialFacturadoxSuministro(Long num_inscripcion) throws Exception {
        return facadeSuministroLocal.buscarUltimoTbDesagueIndustrialFacturadoxSuministro(num_inscripcion);
    }
    
    public TbDesagueIndustrialInspeccion obtenerUltimoTbDesagueIndustrialInspeccionDeSuministro(Long num_inscripcion) throws Exception {
        return facadeSuministroLocal.obtenerUltimoTbDesagueIndustrialInspeccionDeSuministro(num_inscripcion);
    }
    
    public void actualizarTbDesagueIndustrialInspeccion(TbDesagueIndustrialInspeccion tbDesagueIndustrialInspeccion) throws Exception {
        facadeSuministroLocal.actualizarTbDesagueIndustrialInspeccion(tbDesagueIndustrialInspeccion);
    }
    
    public List<TO_SuministroSubsidiado> buscarSuministrosSubsidiados_To() throws Exception {
        return facadeSuministroLocal.buscarSuministrosSubsidiados_To();
    }
    
    public void registrarSuministroSubsidiado (TbSuministroSubsidiado tbSuministroSubsidiado, Boolean isUpdate)throws Exception {
         facadeSuministroLocal.registrarSuministroSubsidiado(tbSuministroSubsidiado,isUpdate);
    }
    
    public TbSuministroSubsidiado verificarSuministroSubsidiado(Long numIncripcion) throws NullPointerException,Exception,NumberFormatException {
        return facadeSuministroLocal.verificarSuministroSubsidiado(numIncripcion);
    }
    
    public void anularSuministroSubsidiado (TO_SuministroSubsidiado toSuministroSubsidiado)throws Exception {
         facadeSuministroLocal.anularSuministroSubsidiado(toSuministroSubsidiado);
    }

    public List<TO_UsuarioPotencialUnd> buscarUsuariosPotencialesUnd(Integer tipoBusqueda, Long numInscripcion, Integer idProvincia, Integer idDistrito, Integer idCategoria, String idEstadoDesague, String codCiiu, Integer consumoMin, Integer consumoMax,String direccion) throws Exception {
        return facadeSuministroLocal.buscarUsuariosPotencialesUnd(tipoBusqueda, numInscripcion, idProvincia, idDistrito, idCategoria, idEstadoDesague, codCiiu, consumoMin, consumoMax,direccion);
    }
    
    public Integer guardarUsuariosPotencialesUnd(List<TbUsuarioPotencialUnd> lista) throws Exception {
        return facadeSuministroLocal.guardarUsuariosPotencialesUnd(lista);
    }
     public List<TO_Consulta> getListaSectoresOperacionalGis(Integer idProvincia, Integer idDistrito) throws Exception {
        return facadeSuministroLocal.getListaSectoresOperacionalGis(idProvincia, idDistrito);
    }
    
     public List<TO_Consulta> getListaInfraestructuraGis(Integer idProvincia, Integer idDistrito) throws Exception {
        return facadeSuministroLocal.getListaInfraestructuraGis(idProvincia, idDistrito);
    }
     
    public List<BeanSectoresComerciales> buscarSectoresComerciales(int idProvincia, int idDistrito, int idCiclo) throws Exception {
        return this.facadeAdministrarTablasLocal.buscarSectoresComerciales(idProvincia, idDistrito, idCiclo);
    }
        
    public void registrarClienteOficinaVirtual(TbClienteOficinaVirtual tbClienteOficinaVirtual) throws exceptions.ExceptionAdministrarCliente, Exception {
        facadeAdministrarTablasLocal.registrarClienteOficinaVirtual(tbClienteOficinaVirtual);
    }
    
    public String obtenerNombreTitularSuministro(Long numInscripcion) throws Exception {
        return this.facadeSuministroLocal.obtenerNombreTitularSuministro(numInscripcion);
    }
}
