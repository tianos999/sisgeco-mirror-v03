/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package catastro.business;

import catastro.recurso.ObjetoRSMP;
import catastro.recurso.ObjetoRSUF;
import catastro.recurso.ObjetoRegistrarPredio;
import catastro.recurso.ObjetoRegistrarSuministro;
import catastro.recurso.ObjetoRptaCambioCodigoCatastralMasivo;
import catastro.recurso.RespuestaRegistrarSuministro;
import comercial.entity.TbCategoria;
import comercial.entity.TbCliente;
import comercial.entity.TbClientePK;
import comercial.entity.TbClienteRucEstablecimiento;
import comercial.entity.TbConexionAgua;
import comercial.entity.TbConexionDesague;
import comercial.entity.TbConsumoEps;
import comercial.entity.TbContratoSuministro;
import comercial.entity.TbDesagueIndustrialFacturado;
import comercial.entity.TbDesagueIndustrialInspeccion;
import comercial.entity.TbDesagueIndustrialInspeccionAnexo02;
import comercial.entity.TbDocumentosEscaneados;
import comercial.entity.TbIncidenciaOperacional;
import comercial.entity.TbPredio;
import comercial.entity.TbPredioDireccion;
import comercial.entity.TbPredioTitular;
import comercial.entity.TbRecuperoDirecto;
import comercial.entity.TbRecuperoDirectoHecho;
import comercial.entity.TbRutaLectura;
import comercial.entity.TbRutaReparto;
import comercial.entity.TbSecuenciaLectura;
import comercial.entity.TbSecuenciaReparto;
import comercial.entity.TbSecuenciaRepartoPK;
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
import exceptions.ExceptionAdministrarSuministro;
import exceptions.ExceptionComercial;
import exceptions.ExceptionUsuario;
import java.math.BigDecimal;
import java.util.Date;
import java.util.List;
import java.util.Map;
import org.hibernate.Session;
import otass.pojo.TO_FichaCatastralListas_Otass;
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
import pojo.TableBeanBinding_SecuenciaReparto;
import pojo.ca_Suministros_Secuenciar_x_Grupo;
import pojo.ca_TableBeanBinding_CambioCodCat;
import pojo.ca_TableBeanBinding_Suministros_Hijos;
import pojo.ca_TableBeanBinding_Suministros_x_CodCastastral;
import pojo.ca_TableBeanBinding_UnidadUso_Suministro;
import pojo.ca_TableBinding_SuministroPorPredio;
import pojo.med_TableBeanBinding_HistoricoConsumoPeriodo;
import to.TO_AdmUnidUsoSuministro;
import to.TO_AdministrarSuministro;
import to.TO_Cliente;
import to.TO_Cliente_Problema_Web;
import to.TO_DatosGuardarSuministro;
import to.TO_DatosRegSum;
import to.TO_DatosSuministro;
import to.TO_FichaCatastral;
import to.TO_PromedioSuministro;
import to.TO_SecuenciarSuministro_x_Grupo;
import pojo.DataSuministroFactibilidad;
import pojo.ParametrosFormularioOficinaVirtual;
import to.TO_Consulta;
import to.TO_FichaCatastral_Listas;
import to.TO_SuministroCiclos;
import to.TO_SuministroCorte;
import to.TO_SuministroFichaCatastral;
import to.TO_SuministroGrupo;
import to.TO_SuministroHeader;
import to.TO_SuministroSubsidiado;
import to.TO_TableBeanBinding_SumiUsuario;
import to.TO_UsuarioPotencialUnd;

/**
 *
 * @author cesar
 */
public interface BussinessSuministroLocal {

    public String registrarSuministro(TO_DatosGuardarSuministro to_datosGuardarSuministro) throws NullPointerException, IllegalArgumentException, Exception;

    public boolean actualizarSuministro(ObjetoRegistrarSuministro objetoRegistrarSuministro) throws NullPointerException, IllegalArgumentException, Exception;    

    public List<ca_TableBeanBinding_Suministros_x_CodCastastral> buscarSuministros_CodCastTodos(
            int id_provincia, int id_distrito, int id_sector, int id_manzana, int id_lote, int id_subLote) throws Exception;

    public String actualizar_codCatastral_individual(long num_inscripcion, int id_provincia, int id_distrito, int id_sector, int id_manzana, int id_lote, int id_subLote, TbSustentoCambio tbSustentoCambio) throws Exception;

    public List<ObjetoRptaCambioCodigoCatastralMasivo> actualizar_codCatastral_masivo(List<Long> num_inscripcion, int id_provincia, int id_distrito, int id_sector, int id_manzana, int id_lote, int id_subLote, TbSustentoCambio tbSustentoCambio);

    public TO_SuministroHeader buscarSuministroParaAnular(Long numInscripcion) throws ExceptionUsuario, ExceptionAdministrarSuministro, Exception;

    public TO_SuministroHeader buscarInfoSuministro(Long numInscripcion) throws RuntimeException;

    public TbSuministro buscarSuministroParaActivar(Long numInscripcion) throws ExceptionUsuario, ExceptionAdministrarSuministro, Exception;

    public TbSuministro buscarSuministro(Long numInscripcion,boolean permitirAnulados) throws RuntimeException;
    
    public TbSuministro consultarSuministro(Long numInscripcion) throws RuntimeException;

    public SuministroConexiones buscarSuministroConexiones(Long numInscripcion) throws ExceptionUsuario, ExceptionAdministrarSuministro, Exception;

    public List<TbUnidadUso> buscarUnidadUsobyNumInscri(Long numInscripcion) throws Exception;

    public List<TbSuministroTitular> buscarSumiTitularByNumInscripcion(Long numInscripcion) throws Exception;

    public TbConexionAgua buscarConexionAgua(Long numInscripcion) throws Exception;

    public TbConexionDesague buscarConexionDesague(Long numInscripcion) throws Exception;

    public String f_getdescobjeto_idTabla(String idObjeto, String idTabla) throws Exception;

    public boolean poseePredioContrato_Suministro(int numContrato) throws ExceptionAdministrarSuministro, Exception;

    public TO_SuministroHeader buscarContrato_Suministro(int numContrato, int tipoSuministro) throws ExceptionAdministrarSuministro, Exception;

    public boolean actualizarAllSuministro(ObjetoRegistrarSuministro objetoRegistrarSuministro, String cod_catastral_antig) throws NullPointerException, IllegalArgumentException, Exception;

    public List<TbCliente> buscarClientes(String nombre_cliente, String id_tipo_documento_t, String id_cliente) throws Exception;

    public TbSuministroTitular buscarSuministroUsuario(Integer numAuto) throws Exception;

    public TbUnidadUso buscarUnidUsobyNumInscriAndNumUnidad(Long numInscrip, Long numUnidad) throws Exception;

    public boolean darBajaUnidadUso(TbUnidadUso tbUniduso, TbSuministro sumi) throws Exception;

    public boolean guardarOrUpdateUnidadUsoSuministro(ObjetoRegistrarSuministro objRegis, boolean noChangeProrrateo, boolean noChangeCliente) throws Exception;

    public void guardarDocumentoEscaneadoSuministro(TbDocumentosEscaneados tbDocumentosEscaneados) throws Exception;

    public boolean darBajaSuministroUnifamiliar(TbSuministro tbSuministro) throws Exception;

    public TbZona buscarZona(int numZona) throws Exception;

    public TbVia buscarVia(int numVia) throws Exception;

    public List<ca_TableBeanBinding_Suministros_Hijos> buscarSuministrosHijos(long num_inscrip_padre) throws Exception;

    public boolean guardarOrUpdateSuministroUsuario(TbSuministroTitular tbSuministroUsuario, TbSuministro tbSuministro, boolean actuSuministro) throws Exception;
    
    public boolean reemplazarTitularSuministro(TbSuministroTitular tbSuministroUsuarioBaja, TbSuministroTitular tbSuministroUsuarioAlta, TbSuministro tbSuministro) throws Exception;

    public List<TbUnidadUsoCliente> getListaClientesByUnidadUso(long numUnidadUso, long numInscripcion) throws Exception;

    public Boolean registrarClienteUnidadUso(TbUnidadUsoCliente tbUnidadUsoCliente) throws Exception;

    public Boolean actualizarClienteUnidadUso(TbUnidadUsoCliente tbUnidadUsoCliente) throws Exception;

    public TbUnidadUsoCliente getClienteUnidadUso(Integer numAuto) throws Exception;

    public TbCliente buscarPropietario(long num_inscripcion) throws RuntimeException;

    public List<ca_TableBeanBinding_CambioCodCat> getRepCambioCodCatastral(String nro_documento) throws Exception;

    public boolean darAltaUnidadUso(TbUnidadUso tbUniduso, TbSuministro sumi) throws Exception;

    public List<ca_TableBinding_SuministroPorPredio> buscarSuministroHabilitadoPorNumPredio(Long numPredio) throws Exception;

    public String buscarMedidorAsignado(Long num_inscripcion) throws Exception;

    public boolean verificaSuministroPadre(Long numInscripcion) throws ExceptionAdministrarSuministro;

    public boolean registrarMultiFamiliarPrincipal(ObjetoRegistrarSuministro objetoRegistrarSuministro) throws NullPointerException, ExceptionAdministrarSuministro;

    public boolean buscarSuministroxNumContrato(int numContrato) throws Exception;

    public TO_DatosRegSum buscarDatosSuministro(Integer numContrato, String tipoSuministro) throws ExceptionAdministrarSuministro, Exception;

    public TO_DatosRegSum buscarDatosSuministroSecundario(Integer numContrato, long numInscripcionPadre, Long numPredio, String tipoSuministro) throws ExceptionAdministrarSuministro, Exception;

    public TO_DatosRegSum buscarDatosSuministroHijo(long numInscripcion, Long numPredio, String tipoSuministro) throws ExceptionAdministrarSuministro, Exception;

    public SuministroUnidadesUso buscarSuministroUnidadesUso(Long numInscripcion) throws ExceptionUsuario, ExceptionAdministrarSuministro, Exception;

    public List<ca_TableBeanBinding_UnidadUso_Suministro> buscarUnidadUso_Suministro(Long num_inscripcion) throws Exception;

    public String buscarSumiTitularByNumInscripcionIdCliente(String numInscripcion, String idCliente) throws Exception;

    public TbUnidadUso buscarUnidadUso(Long numUnidad) throws Exception;

    public TbCliente buscarCliente_UnidadUso(Long numUnidad) throws Exception;

    public TO_AdmUnidUsoSuministro buscarAdmUnidUsoSuministro(Long numInscripcion, Long numUnidadUso);

    public Integer buscarContratoPorSuministro(Long numInscripcion) throws ExceptionAdministrarSuministro, Exception;

    public List<TbSuministroTitular> buscarSumiTitularByNumInscripcionByNativeSQL(Long numInscripcion) throws Exception;

    public List<TO_TableBeanBinding_SumiUsuario> buscarSumiTitularByNumInscripcionByQuerySQL(Long numInscripcion) throws Exception;

    public TableBeanBinding_BuscarPredioPorNumInscripcion buscarPredioPorNumInscripcion(Long numInscripcion) throws ExceptionAdministrarSuministro, Exception;

    public void actualizarUnidadUso(TbUnidadUso tbUnidadUso) throws Exception;

    public void eliminarUnidadUso(TbUnidadUso tbUnidadUso) throws Exception;

    public void registrarUnidadUso(TbUnidadUso tbUnidadUso) throws Exception;

    public Long registrarPredioDesdeSuministroPadre(ObjetoRegistrarPredio orp, Long numInscripcionPadre) throws ExceptionAdministrarSuministro, Exception;

    public Long actualizarPredioSinComplementario(TbPredio tbPredio, TbPredioDireccion tbPredioDireccion, TbPredioTitular tbPredioTitular) throws Exception;

    public TbContratoSuministro buscarContrato(int numContrato) throws Exception;

    public boolean actualizarContrato(TbContratoSuministro tbContratoSuministro) throws Exception;

    public boolean isAsignadoCliente_UnidadUso(Long numUnidad) throws Exception;

    public Long buscarSuministroACPorNumInscripcionPadre(Long numInscripcion) throws Exception;

    public TbUnidadUso registrarUnidadUso(TbUnidadUso tbUnidadUso, Long numInscripcion, TbClientePK cliente, List<TbUnidadUso> listaUnidProrr, TbUnidadUsoNombreComercial tbUnidadUsoNombreComercial) throws RuntimeException;

    public TbUnidadUso actualizarUnidadUso(TbUnidadUso tbUnidadUso, TbClientePK cliente, List<TbUnidadUso> listaUnidProrr, TbUnidadUsoNombreComercial tbUnidadUsoNombreComercial) throws RuntimeException;

    public boolean existeSuministro(Long numInscripcion) throws Exception;

    // public TO_DatosRegSum buscarDatosParaRegistrarSuministroAreaComun(Long numInscripcion) throws ExceptionAdministrarSuministro, Exception;
    public TableBeanBinding_Cliente buscarTableBeanBinding_Cliente(TbClientePK tbClientePK) throws Exception;

    public TbSuministro buscarSuministro_E(Long numInscripcion) throws Exception;

    public TbSuministro buscarVerificarSuministroL(Session s, Long numInscripcion) throws ExceptionComercial;

    public TableBeanBinding_ClienteDireccion buscarTableBeanBinding_ClienteDireccion(Long idDireccionCliente) throws Exception;

    public boolean anularSuministro(long idSuministro, boolean opAnularPredio, boolean opAnularSuministroHijo, String observaciones) throws ExceptionAdministrarSuministro;

    public boolean activarSuministro(long idSuministro, boolean opActivarPredio, boolean opAactivarSuministroHijo, Boolean flagActivarFacturacion, String observaciones) throws ExceptionAdministrarSuministro;

    public SuministroSecuenciaRutasLecturas buscarSuministroSecuenciaLecturas(long nunInscripcion) throws ExceptionUsuario, ExceptionAdministrarSuministro, Exception;

    public List<TbRutaLectura> buscaRutaLectura(int idProvincia, int idDistrito) throws Exception;

    public TO_SuministroGrupo buscarTO_SuministroGrupo(Long nunInscripcion) throws ExceptionUsuario, ExceptionAdministrarSuministro, Exception;

    public List<TO_SuministroGrupo> asignarGruposASuministros(List<TO_SuministroGrupo> suministroGrupos, Boolean grupoParaImpresionRecibos) throws Exception;

    public TO_SuministroGrupo buscarTO_SuministroConGrupo(Long numInscripcion) throws ExceptionAdministrarSuministro, Exception;

    public TO_SuministroCiclos buscarCambiarSumnistroCiclo(Long numInscripcion) throws ExceptionUsuario, ExceptionAdministrarSuministro, Exception;

    public boolean asignarGrupoASuministro(Long numInscripcion, Integer numGrupo, Boolean retirarDeGrupo, String motivo, Boolean grupoParaImpresionRecibos) throws ExceptionAdministrarSuministro, Exception;

    public TO_AdministrarSuministro cargarListaSuministroUsuario(long codigoSumi) throws ExceptionUsuario, ExceptionAdministrarSuministro, Exception;

    public boolean actualizarCicloSuministro(long numInscripcion, int idCiclo) throws ExceptionAdministrarSuministro, Exception;

    public SuministroPadreConHIjos buscarSuministroPadreConHIjos(Long numInscirpcion) throws ExceptionAdministrarSuministro, Exception;

    public DataSuministroFactibilidad buscarServiciosSuministro(Long numInscripcion,Boolean independizacion) throws ExceptionAdministrarSuministro, ExceptionUsuario, Exception;

    public DataSuministroFactibilidad buscarServiciosSuministro(Session s, Long numInscripcion,Boolean independizacion) throws ExceptionAdministrarSuministro, ExceptionUsuario, Exception;

    public void verificarSuministro(TbSuministro tbSuministro) throws ExceptionAdministrarSuministro;

    public void registrarConexionAgua(TbConexionAgua tbConexionAgua) throws ExceptionComercial, Exception;

    public void registrarConexionDesague(TbConexionDesague tbConexionDesague) throws ExceptionComercial, Exception;

    public List<TbSecuenciaLectura> buscarSecuenciasRutaLectura(int id_Ruta) throws Exception;

    public List<ca_Suministros_Secuenciar_x_Grupo> buscarSuministros_x_Grupo(int num_grupo) throws Exception;

    public List<Long> secuenciarSuministros_x_Grupo(List<TO_SecuenciarSuministro_x_Grupo> lista);

    public TO_PromedioSuministro buscarPromedioSuministro(Long numInscripcion) throws ExceptionAdministrarSuministro, Exception;

    public RespuestaRegistrarSuministro registrarSuministroUF(ObjetoRSUF objetoRSUF) throws RuntimeException;

    public RespuestaRegistrarSuministro registrarSuministroMP(ObjetoRSMP objetoRSMP) throws RuntimeException;

    public void darBajaUnidadUso(Long numUnidadUso, List<TbUnidadUso> tbUnidadUsos) throws RuntimeException;

    public TbSecuenciaReparto buscarSecuenciaReparto(TbSecuenciaRepartoPK repartoPK) throws Exception;

    public TbRutaReparto buscarRutaReparto(int idCorrRutaReparto) throws Exception;

    public SuministroSecuenciaRutasLecturas buscarSuministroSecuenciaReparto(Long nunInscripcion) throws ExceptionUsuario, ExceptionAdministrarSuministro, Exception;

    public boolean guardaSecuenciaReparto(Integer rutaReparto, Long inscripcion, Integer secuencia, String obs, Integer prov, Integer dist) throws Exception;

    public SolicitudSuministro buscarInfoRptaSimpleSolicitud(long numSolicitud) throws RuntimeException;

    public SolicitudSuministro buscarInfoRptaSimpleSolicitudOficioRespuesta(long numSolicitud) throws RuntimeException;

    public List<TbRutaReparto> buscaRutasReparto(int idProvincia, int idDistrito) throws Exception;

    public void darRespuestaCambioTitular(Boolean rpta, long numSolicitud, String razon) throws RuntimeException;

    public SolicitudSuministro buscarInfoRptaSimpleSolicitudOficioRespuesta(long oficioNumero, int oficioAnio,long idCorrZonal) throws Exception,RuntimeException;

    public void realizarCambioTitular(long numSolicitud) throws Exception;

    public List<TableBeanBinding_SecuenciaReparto> buscarTBBSecuenciasRutaReparto(int numCorrRuta);

    public List<ca_TableBeanBinding_Suministros_x_CodCastastral> buscarSuministros_especifico(long num_inscripcion) throws Exception;
    
    public List<ca_TableBeanBinding_Suministros_x_CodCastastral> buscarSuministros_CodCast(int id_provincia, int id_distrito, int id_sector, int id_manzana, int id_lote, int id_subLote) throws Exception;

    public List<ca_TableBeanBinding_Suministros_x_CodCastastral> buscarSuministrosPorIdCliente(String idCliente) throws Exception;

    public TbSuministroTitular buscarTbSuministroTitularDeSuministro(long numInscripcion) throws RuntimeException;

    public List<TbCategoria> obtenerCategoriasDelSuministro(TbSuministro tbSuministro);
    
    public List<TbCategoria> obtenerCategoriaDelSuministro(long numInscripcion) throws Exception;

    public Map<Long, Map> guardarInspeccionDesagueIndustrial(TbDesagueIndustrialInspeccion desagueIndustrialInspeccion, TbDesagueIndustrialInspeccionAnexo02 tbDesagueIndustrialInspeccionAnexo02, TbConexionDesague obj_toconexdesa) throws Exception;

    public TbDesagueIndustrialInspeccion buscarInspeccionDesagueIndustrialxSuministro(Long num_inscripcion) throws Exception;

    public List<TbDesagueIndustrialInspeccion> buscarInspeccionesDesagueIndustrialxSuministro(Long num_inscripcion) throws Exception;
    
    public TbDesagueIndustrialInspeccion buscarInspeccionDesagueIndustrial(Long id) throws Exception ;

    public TO_Cliente buscarSuministroTitular(Long numSuministro)throws Exception;
    
    public TO_Cliente buscarSuministroTitularService(Long numSuministro)throws Exception;
    
    public TO_Cliente_Problema_Web buscarSuministroProblemaService(Long numSuministro)throws Exception;
    
    public List<med_TableBeanBinding_HistoricoConsumoPeriodo> obtenerHistoricoConsumoPorSuministro( Long numInscripcion) throws RuntimeException;
    
    public TO_SuministroHeader buscarSuministroEmitirInspeccionVMA( Long numInscripcion) throws RuntimeException;

    public TO_DatosSuministro buscarDatosSuministro(Long numInscripcion) throws Exception;
    
    public TO_SuministroCorte obtenerTOSuministroCorte(Session s, TbSuministro tbSuministro) throws Exception;
    
    public DataUsuariosEmpresa buscarUsuarioEmpresaByNumSuministro(Long numSuministro) throws Exception;
    
    public List<DataUsuariosEmpresa> buscarUsuarioEmpresaByCodCatrastral(int idProvincia,int idDistrito,int idSector,int idManzana,int lote,int sublote) throws Exception;
    
    public Long registrarNotificacionRecuperoUsuario(TbRecuperoDirecto tbRecuperoDirecto, List<TbRecuperoDirectoHecho> listaTbRecuperoDirectoHecho)throws Exception;
    
    public TbRecuperoDirecto obtenerRecuperoDirectoById(Long idCorrRecuperoDirecto) throws Exception;
    
    public void guardarRecuperoDesIndNoFacturado(Long numInscripcion, BigDecimal montoRecupero)throws Exception;
    
    public TO_SuministroGrupo verificaSuministroParaProgramaCorteLevantamiento(Long nunInscripcion, Integer codTipoAccion) throws ExceptionUsuario, ExceptionAdministrarSuministro, Exception;
    
    public DatosReclamoRegistrarSuministro buscarReclamoParaRegistrarSuministro(long numReclamo) throws Exception;

    public DatosReclamoRegistrarSuministro buscarReconsideracionParaRegistrarSuministro(long numRecursoReconsideracion) throws Exception;

    public DatosReclamoRegistrarSuministro buscarSolicitudAplicacionParaRegistrarSuministro(long numSolicitudAplicacion) throws Exception;
    
    public DatosSuministroRegistrarSuministro registrarSuministroReclamo(long numInscripcion, int tipoDocumentoReclamo, long numDocumentoReclamo, String idTipoDocumentoTitular, String numDocumentoTitular) throws Exception;
    
    public TbClienteRucEstablecimiento buscarClienteRucEstablecimiento(long numInscripcion) throws Exception;
    
    public void guardarClienteRucEstablecimiento(long numInscripcion, long idCorrClienteRucEstablecimiento, String razonSocial) throws Exception;
        
    public TO_SuministroFichaCatastral buscarFichasCatastralesSuministro(Long numInscripcion) throws Exception;
    
    public TO_FichaCatastral obtenerDatosFichaCatastral(Long numInscripcion) throws Exception;
    
    public TO_FichaCatastralListas_Otass obtenerDatosFichaCatastralListas() throws Exception;
    
    public void guardarFichaCatastral(TO_FichaCatastral toFicha) throws Exception ;
    
    public void guardarDireccionRepartoRecibo(long numInscripcion, String direccionReparto) throws Exception;
    
    public Boolean verificarSuministroEstaGeorreferenciado(Long numSuministro, Session s) throws Exception;
    
    public void anularFichaCatastral(Long idCorrFichaCatastral, String motivoAnulacion) throws Exception;
    
    public void registrarConsumoEps(TbConsumoEps consumo) throws Exception;
    
    public TbDesagueIndustrialFacturado buscarUltimoTbDesagueIndustrialFacturadoxSuministro(Long num_inscripcion) throws Exception;
    
    public TbDesagueIndustrialInspeccion obtenerUltimoTbDesagueIndustrialInspeccionDeSuministro(Long num_inscripcion) throws Exception;
    
    public void actualizarTbDesagueIndustrialInspeccion(TbDesagueIndustrialInspeccion tbDesagueIndustrialInspeccion) throws Exception;
    
    public List<TO_SuministroSubsidiado> buscarSuministrosSubsidiados_To() throws Exception;
    
    public void registrarSuministroSubsidiado(TbSuministroSubsidiado tbSuministroSubsidiado,Boolean isUpdate) throws Exception;
    
    public TbSuministroSubsidiado verificarSuministroSubsidiado(Long numSuministro) throws NullPointerException,Exception,NumberFormatException;

    public void anularSuministroSubsidiado(TO_SuministroSubsidiado toSuministroSubsidiado) throws Exception;
    
    public List<TO_UsuarioPotencialUnd> buscarUsuariosPotencialesUnd(Integer tipoBusqueda, Long numInscripcion, Integer idProvincia, Integer idDistrito, Integer idCategoria, String idEstadoDesague, String codCiiu, Integer consumoMin, Integer consumoMax,String direccion) throws Exception;
    
    public Integer guardarUsuariosPotencialesUnd(List<TbUsuarioPotencialUnd> lista) throws Exception;
    
    public List<TO_Consulta> getListaSectoresOperacionalGis(int idProvincia, int idDistrito) throws Exception;

    public List<TO_Consulta> getListaInfraestructuraGis(int idProvincia, int idDistrito) throws Exception;
    
    public String obtenerNombreTitularSuministro(Long numInscripcion)throws Exception;
    
}
