/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package catastro.dao;

import catastro.recurso.RespuestaRegistrarSuministro;
import comercial.entity.TbAmbitoTarifarioCategoriaVolumenesAsignados;
import comercial.entity.TbCategoria;
import comercial.entity.TbCliente;
import comercial.entity.TbClientePK;
import comercial.entity.TbConexionAgua;
import comercial.entity.TbConexionDesague;
import comercial.entity.TbContratoSuministro;
import comercial.entity.TbContratoSuministroPendiente;
import comercial.entity.TbDocumentosEscaneados;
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
import comercial.entity.TbOficioRpta;
import comercial.entity.TbPredio;
import comercial.entity.TbPredioDireccion;
import comercial.entity.TbPredioTitular;
import comercial.entity.TbRutaReparto;
import comercial.entity.TbSecuenciaLectura;
import comercial.entity.TbSecuenciaReparto;
import comercial.entity.TbSecuenciaRepartoPK;
import comercial.entity.TbSolicitudServicio;
import comercial.entity.TbSuministro;
import comercial.entity.TbSuministroSubsidiado;
import comercial.entity.TbSuministroTitular;
import comercial.entity.TbUnidadUso;
import comercial.entity.TbUnidadUsoCliente;
import comercial.entity.TbUnidadUsoNombreComercial;
import exceptions.ExceptionAdministrarSuministro;
import java.math.BigDecimal;
import java.util.List;
import org.hibernate.Session;
import pojo.Suministro;
import pojo.TableBeanBinding_BuscarPredioPorNumInscripcion;
import pojo.TableBeanBinding_Cliente;
import pojo.TableBeanBinding_ClienteDireccion;
import pojo.TableBeanBinding_ConexionAgua;
import pojo.TableBeanBinding_ConexionDesague;
import pojo.TableBeanBinding_SecuenciaReparto;
import pojo.TableBeanBinding_SuministroDireccion;
import pojo.TableBeanBinding_SuministroTitular;
import pojo.ca_Suministros_Secuenciar_x_Grupo;
import pojo.ca_TableBeanBinding_Suministros_Hijos;
import pojo.ca_TableBeanBinding_Suministros_x_CodCastastral;
import pojo.ca_TableBeanBinding_UnidadUso_Suministro;
import pojo.ca_TableBinding_SuministroPorPredio;
import pojo.med_TableBeanBinding_HistoricoConsumoPeriodo;
import to.TO_SecuenciarSuministro_x_Grupo;
import to.TO_SuministroGrupo;
import to.TO_TableBeanBinding_Cliente_UnidadUso;
import to.TO_TableBeanBinding_SumiUsuario;
import to.TO_TableBeanBinding_UnidadUso;

/**
 *
 * @author Propietario
 */
public interface AdministrarSuministroDAOLocal {

    public String guardarSuministro(Session sesion, TbSuministro tbSuministro, TbConexionAgua tbConexionAgua, TbConexionDesague tbConexionDesague, List<TO_TableBeanBinding_UnidadUso> listaTOUnidadUso, TbSuministroTitular tbSuministroUsuario, TbSolicitudServicio tbSolicitudServicio, TbPredio tbPredio) throws Exception;

    public RespuestaRegistrarSuministro registrarSuministro(Session sesion, TbSuministro tbSuministro, TbConexionAgua tbConexionAgua, TbConexionDesague tbConexionDesague, List<TbUnidadUso> listaTbUnidadUsos, List<TbUnidadUsoCliente> listaTbUnidadUsoClientes, TbSuministroTitular tbSuministroTitular, TbSolicitudServicio tbSolicitudServicio, TbPredio tbPredio) throws RuntimeException;

    public String actualizarSuministro(Session s, TbSuministro tbSuministro) throws Exception;

    public boolean actualizaSuministro(Session s, TbSuministro tbSuministro) throws Exception;

    public void actualizarUnidadUso(Session s, TbUnidadUso tbUnidadUso) throws Exception;

    public void registrarUnidadUso(Session s, TbUnidadUso tbUnidadUso) throws Exception;

    public void actualizarSuministroUsuario(Session s, TbSuministroTitular tbSuministroUsuario) throws Exception;

    public void eliminarUnidadUso(Session s, TbUnidadUso tbUnidadUso) throws Exception;

    public TbSuministro buscarSuministro_E(Session sesion, Long numInscripcion) throws RuntimeException;

    public TbSuministro buscarSuministro_L(Session sesion, Long numInscripcion) throws RuntimeException;

    public TbSuministro buscarSuministro(Session sesion, Long numInscripcion) throws RuntimeException;

    public List<TbContratoSuministro> buscarByNumSolicitud(Session s, Long numSolicitud) throws Exception;

    public TbSuministroTitular buscarSuministroUsuario(Session s, Integer numAuto) throws Exception;

    public TbUnidadUso buscarUnidadUso(Session sesion, Long numUnidad) throws RuntimeException;

    public TbUnidadUsoCliente buscarClienteUnidadUso(Session sesion, Long numUnidad);
    
    public TbUnidadUsoNombreComercial buscarUnidadUsoNombreComercial(Session sesion, Long numUnidad);

    public List<TbUnidadUso> buscarUnidadUsoPorSuministro(Session s, Long numInscripcion) throws RuntimeException;

    public List<TbUnidadUso> buscarUnidadUsobyNumInscri(Session s, Long numInscripcion) throws Exception;

    public List<TbSuministroTitular> findSumiTitularByNumInscripcion(Session s, Long numInscripcion) throws RuntimeException;

    public String ActualizarAllSuministro(Session sesion, TbSuministro tbSumini, TbConexionAgua tbConexionAgua, TbConexionDesague tbConexionDesague, List<TO_TableBeanBinding_UnidadUso> lista_tbUnidadUso, TbSuministroTitular lista_tbSuministroUsuario, String cod_catastral_antig) throws Exception;

    public TbUnidadUso findUnidUsobyNumInscriAndNumUnidad(Session s, Long numInscrip, Long numUnidad) throws Exception;

    public void guardarOrUpdate(Session sesion, TbUnidadUso tbUniduso, TbSuministro sumi) throws Exception;

    public void guardarOrUpdateUnidadUsoSuministro(Session sesion, List<TbUnidadUso> listaTbUniduso, TbSuministro tbSuministro, List<TO_TableBeanBinding_Cliente_UnidadUso> listaTOClienteUnidadUso, boolean noChangeProrrateo, boolean noChangeCliente) throws Exception;

    public void guardarDocumentoEscaneadoSuministro(Session s, TbDocumentosEscaneados tbDocumentosEscaneados) throws Exception;

    public List<ca_TableBeanBinding_Suministros_Hijos> buscarSuministrosHijos(Session sesion, long num_inscrip_padre) throws RuntimeException;

    public void guardarOrUpdateSuministroUsuario(Session sesion, TbSuministroTitular tbSuministroUsuario, TbSuministro tbSuministro, boolean actuSuministro) throws Exception;
    
    public void reemplazarTitularSuministro(Session sesion, TbSuministroTitular tbSuministroUsuarioBaja, TbSuministroTitular tbSuministroUsuarioAlta, TbSuministro tbSuministro) throws Exception;

    public List<TbUnidadUsoCliente> getListaClientesByUnidadUso(Session s, long numUnidadUso, long numInscripcion) throws Exception;

    public Boolean ingresarClienteUnidadUso(Session s, TbUnidadUsoCliente tbUnidadUsoCliente) throws Exception;

    public Boolean actualizarClienteUnidadUso(Session s, TbUnidadUsoCliente tbUnidadUsoCliente) throws Exception;

    public TbUnidadUsoCliente buscarClienteUnidadUso(Session s, Integer numAuto) throws Exception;

    public TbCliente buscarPropietario(Session sesion, long num_inscripcion) throws RuntimeException;

    public void darAltaUnidadUso(Session sesion, TbUnidadUso tbUniduso, TbSuministro sumi) throws Exception;

    public List<ca_TableBinding_SuministroPorPredio> buscarSuministrosPorNumPredio(Session sesion, Long numPredio) throws Exception;

    public String buscarMedidorAsignado(Session s, Long num_inscripcion) throws RuntimeException;

    public boolean registrarSuministroHijo(Session sesion, TbPredio tbPredioHijo, TbPredioDireccion tbPredioDireccionHijo, TbPredioTitular tbPredioTitularHijo, TbSuministro tbSuministroHijo, List<TbSuministroTitular> tbSuministroTitulars, TbConexionAgua tbConexionAguaHijo, TbConexionDesague tbConexionDesagueHijo) throws ExceptionAdministrarSuministro;

    public boolean existeSuministro(Session sesion, Long numInscripcion) throws Exception;

    public boolean verificarSuministroHabilitado(Session sesion, Long numInscripcion) throws RuntimeException;

    public boolean buscarSuministroxNumContrato(Session sesion, int numContrato) throws RuntimeException;

    public TbSuministro buscarSuministroTest(Session sesion, Long numInscripcion) throws Exception;

    public List<ca_TableBeanBinding_UnidadUso_Suministro> obtenerUnidadUso_Suministro(Session sesion, Long num_inscripcion) throws RuntimeException;

    public String findSumiTitularByNumInscripcionIdCliente(Session s, String numInscripcion, String idCliente) throws Exception;

    public List<ca_TableBeanBinding_Suministros_x_CodCastastral> buscarSuministrosPorIdCliente(Session s, String idCliente) throws Exception;

    public TbSuministroTitular buscarTbSuministroTitularDeSuministro(Session s, long numInscripcion) throws RuntimeException;

    public TbCliente buscarCliente_UnidadUso(Session sesion, Long numUnidad) throws Exception;

    public String obtenerTipoSuministro(Session sesion, Long numInscripcion) throws Exception;

    public Integer buscarContratoPorSuministro(Session sesion, Long numInscripcion) throws Exception;

    public List<TbSuministroTitular> findSumiTitularByNumInscripcionByNativeSQL(Session s, Long numInscripcion) throws Exception;

    public List<TO_TableBeanBinding_SumiUsuario> findSumiTitularByNumInscripcionByQuerySQL(Session s, Long numInscripcion) throws Exception;

    public TableBeanBinding_BuscarPredioPorNumInscripcion buscarPredioPorNumInscripcion(Session sesion, Long numInscripcion) throws RuntimeException;

    public Suministro buscarSuministroL(Session sesion, Long numInscripcion) throws RuntimeException;

    public void actualizarConexionAgua(Session s, TbConexionAgua tbConexionAgua) throws Exception;

    public void actualizarConexionDesague(Session s, TbConexionDesague tbConexionDesague) throws Exception;

    public void eliminarConexionAgua(Session s, TbConexionAgua tbConexionAgua) throws Exception;

    public void eliminarConexionDesague(Session s, TbConexionDesague tbConexionDesague) throws Exception;

    public TbConexionAgua buscarConexionAgua(Session s, Long numInscripcion) throws Exception;

    public TbConexionDesague buscarConexionDesague(Session s, Long numInscripcion) throws Exception;

    public String f_getdescobjeto_idTabla(Session s, String idObjeto, String idTabla) throws Exception;

    public boolean isAsignadoCliente_UnidadUso(Session sesion, Long numUnidad) throws Exception;

    public TbUnidadUso registrarUnidadUso(Session sesion, TbUnidadUso tbUnidadUso, TbClientePK cliente, List<TbUnidadUso> listaUnidProrr, TbUnidadUsoNombreComercial tbUnidadUsoNombreComercial) throws RuntimeException;

    public TbUnidadUso actualizarUnidadUso(Session sesion, TbUnidadUso tbUnidadUso, TbClientePK cliente, List<TbUnidadUso> listaUnidProrr,TbUnidadUsoNombreComercial tbUnidadUsoNombreComercial) throws RuntimeException;

    public Long buscarSuministroACPorNumInscripcionPadre(Session sesion, Long numInscripcion) throws Exception;

    public TableBeanBinding_Cliente buscarTableBeanBinding_Cliente(Session sesion, TbClientePK tbClientePK) throws RuntimeException;

    public TableBeanBinding_SuministroTitular buscarTableBeanBinding_SuministroTitular(Session sesion, Long numInscripcion) throws Exception;

    public TableBeanBinding_ConexionAgua buscarTableBeanBinding_ConexionAgua(Session sesion, Long numInscripcion) throws RuntimeException;

    public TableBeanBinding_ConexionDesague buscarTableBeanBinding_ConexionDesague(Session sesion, Long numInscripcion) throws RuntimeException;

    public TableBeanBinding_ClienteDireccion buscarTableBeanBinding_ClienteDireccion(Session sesion, Long idDireccionCliente) throws RuntimeException;

    public TableBeanBinding_SuministroDireccion buscarTableBeanBinding_SuministroDireccion(Session sesion, Long numSuministro) throws RuntimeException;
    
    public void anularSuministro(Session s, List<TbSuministro> listTbSuministro, List<TbPredio> listPredios) throws Exception;

    public List<TO_SuministroGrupo> asignarGruposASuministros(Session s, List<TO_SuministroGrupo> suministroGrupos, Boolean grupoParaImpresionRecibos) throws Exception;

    public boolean asignarGrupoASuministro(Session s, Long numInscripcion, Integer numGrupo, Boolean retirarDeGrupo, String motivo, Boolean grupoParaImpresionRecibos) throws ExceptionAdministrarSuministro, RuntimeException;

    public boolean actualizarCicloSuministro(Session sesion, long numInscripcion, int idCiclo) throws ExceptionAdministrarSuministro;

    public List<TbSecuenciaLectura> buscarSecuenciasRutaLectura(Session s, int id_Ruta) throws Exception;

    public List<ca_Suministros_Secuenciar_x_Grupo> buscarSuministros_x_Grupo(Session s, int id_Ruta) throws Exception;

    public List<Long> secuenciarSuministros_x_Grupo(Session s, List<TO_SecuenciarSuministro_x_Grupo> lista);

    public void darBajaUnidadUso(Session s, TbUnidadUso tbUnidadUso, List<TbUnidadUso> tbUnidadUsos) throws RuntimeException;

    public void registrarComportamientoComercial_CuentaCorriente_Inicial(Session s, Long num_inscripcion) throws RuntimeException;

    public List<TbRutaReparto> buscaRutasReparto(Session s, int idProvincia, int idDistrito) throws Exception;

    public TbSecuenciaReparto buscaSecuenciaRuta(Session s, long nunInscripcion) throws Exception;

    public boolean guardaSecuenciaReparto(Integer rutaReparto, Long inscripcion, Integer secuencia, String obs, Integer prov, Integer dist) throws Exception;

    public TbSecuenciaReparto buscarSecuenciaReparto(Session s, TbSecuenciaRepartoPK repartoPK) throws Exception;

    public TbSecuenciaReparto buscarSecuenciaRepartoPorRutaReparto(Session s, int idCorrRutaReparto) throws Exception;

    public TbRutaReparto buscarRutaReparto(Session s, int idCorrRutaReparto) throws Exception;

    public void realizarCambioTitularSuministro(Session s, TbSolicitudServicio tbSolicitudServicio, TbSuministro tbSuministro, TbCliente tbCliente, TbSuministroTitular tbSuministroTitular, TbSuministroTitular tbSuministroTitularOld, TbContratoSuministro contrato, TbContratoSuministroPendiente tbContratoSuministroPendiente, TbOficioRpta oficio, TbContratoSuministro contratoActual, TbSolicitudServicio tbSolicitudServicioCambioTitular) throws Exception;

    public List<TbUnidadUso> buscarUnidadUsoPorNumInscripcion_DC(Session s, long num_inscripcion) throws RuntimeException;

    public List<TbRutaReparto> buscarRutasRepartoHabilitado(Session s, int idProvincia, int idDistrito) throws RuntimeException;

    public List<TableBeanBinding_SecuenciaReparto> buscarTBBSecuenciasRutaReparto(Session s, int numCorrRuta);

    public List<med_TableBeanBinding_HistoricoConsumoPeriodo> obtenerHistoricoConsumoPorSuministro(Session s, Long numInscripcion) throws RuntimeException;
    
    public TbAmbitoTarifarioCategoriaVolumenesAsignados getVoumenAsignadoSuministroPorCategoria(Session s, TbSuministro tbSuministro, TbCategoria tbCategoria) throws RuntimeException;
        
    public Long registrarSuministroReclamo(Session session, long numInscripcion, String idUsuario, int idTipoFinalizacionReclamo, long numDocumentoReclamo, String idTipoDocumentoT, String numDocumentoTitular) throws Exception;
    
    public void actualizarIdCorrCategoriaSuministro(Session session, Long numInscripcion) throws RuntimeException;
    
    public void registrarFichaCatastral(Session s, TbFichaCatastral tbFicha, TbFichaCatastralCliente tbFichaCliente, TbFichaCatastralPredio tbFichaPredio, TbFichaCatastralPredioDireccion tbFichaPredioDireccion, TbFichaCatastralSuministro tbFichaSuministro, List<TbFichaCatastralUnidadUso> listFichaUnidadUso, TbFichaCatastralMedidor tbFichaMedidor, TbFichaCatastralConexionAgua tbFichaConexionAgua, TbFichaCatastralConexionDesague tbFichaConexionDesague, TbFichaCatastralCroquis tbFichaCatastralCroquis) throws Exception;
    
    public BigDecimal montoPendienteConvenioEnReciboNoDisponible(Session sesion, Long numInscripcion) throws RuntimeException;

    public BigDecimal montoPendienteNoNegociable(Session sesion, Long numInscripcion) throws RuntimeException;
    
    public List<TbSuministroSubsidiado> suministrosSubsidiados() throws RuntimeException;
    
    public BigDecimal montoInteresMoratorioCalculadoSuministro(Session sesion, Long numInscripcion) throws RuntimeException;
    
    public BigDecimal montoInteresMoratorioIncluidoSuministro(Session sesion, Long numInscripcion) throws RuntimeException;
    
    public String obtenerNombreTitularSuministro(Session sesion, long numInscripcion) throws Exception;
    
  //  public TbSuministroSubsidiado obtenerSuministroSubsidiado(Long idCorrSuministroSubsidiado)throws Exception;

}
