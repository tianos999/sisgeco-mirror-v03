/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package mac.business;

import comercial.entity.TbCartera;
import comercial.entity.TbCarteraDetalle;
import comercial.entity.TbConvenio;
import comercial.entity.TbConvenioSuspendido;
import comercial.entity.TbConvenioCuotas;
import comercial.entity.TbConvenioEncargatura;
import comercial.entity.TbConvenioRecibos;
import comercial.entity.TbConveniosSuministro;
import exceptions.ExceptionComercial;
import exceptions.ExceptionConvenio;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;
import mac.recurso.SimulacionConvenio;
import org.hibernate.Session;
import pojo.ConvenioCuota;
import pojo.ConvenioEncargatura;
import pojo.DesagueIndustrial;
import pojo.ObjetoRegistrarConvenio;
import pojo.RecursoApelacionResolucionSunass;
import pojo.RecursoApelacionResolucionSunassArticulos;
import pojo.RespuestaData;
import pojo.TableBeanBinding_ConveniosAnular;
import pojo.mac_TableBeanBinding_Consulta_Cuotas_Convenio;
import pojo.mac_TableBeanBinding_buscarConvenio;
import to.TO_Convenio;
import to.TO_ConveniosPorSuministro;
import to.TO_ConveniosPorSuministroCliente;
import to.TO_DataConvenio;
import to.TO_ParametroCarteraDetalle;
import to.TO_SimuladorConvenio;

/**
 *
 * @author pablojesus
 */
public interface ConvenioBusinessLocal {

    public RespuestaData verificarDisponibilidadConvenio(long numInscripcion, int idTipoConvenio) throws RuntimeException;

    public RespuestaData getListaCategoriasSuministro(long numInscripcion) throws RuntimeException;

    public List<TableBeanBinding_ConveniosAnular> obtenerConveniosAnularAutomatico(int idProvincia, int idDistrito, int idCiclo, int anioPeriodo, int mesPeriodo, String idSituacionConexion) throws ExceptionConvenio, Exception;

    public TbConvenio registrarConvenio(ObjetoRegistrarConvenio orc) throws Exception;

    public TbConvenio buscarConvenio(Long id_corr_convenio) throws RuntimeException;

    public List<TbConvenioCuotas> generarListaConvenioCuotas(final ConvenioCuota convenioCuota, BigDecimal montoInteresMoratorioCalculadoSuministro, BigDecimal montoInteresMoratorioIncluidoSuministro, boolean flagEsInstitucionEducativa);

    public boolean anularConvenioAutomatico(List<Long> listaConveniosAnular, String idMotivoAnulacionConvenioT) throws Exception;

//    public TbCarteraDetalle buscarTbCarteraDetalle(Integer idCategoria, Integer nroRecibos) throws Exception;
    public TO_ParametroCarteraDetalle buscarTO_CarteraDetalle(long idCategoria, int nroRecibos, Boolean flagPermiteUnRecibo, BigDecimal totalDeuda) throws Exception;

    public TbCarteraDetalle buscarTbCarteraDetalle(Long idCorrCarteraDetalle) throws Exception;

    public List<TbCartera> getListaTbCartera() throws Exception;

    public List<ConvenioEncargatura> buscarListaTbConvenioEncargadura();

    public List<TbCarteraDetalle> buscarTbCarteraDetalleXIdCartera(Long idCartera) throws Exception;

    public TbCartera buscarTbCarteraXIdCartera(Long idCartera) throws Exception;

    public TbConvenioEncargatura registrarConvenioEncargatura(ConvenioEncargatura convenioEncargatura);

    public Long registrarRecursoApelacionResolucionSunass(RecursoApelacionResolucionSunass r)throws Exception;

    //public boolean registrarRecursoApelacionResolucionSunassArticulos(RecursoApelacionResolucionSunassArticulos r);

    public boolean eliminarCarteraDetalle(TbCarteraDetalle tbCarteraDetalle) throws Exception;

    public boolean actualizarCarteraDetalle(TbCarteraDetalle tbCarteraDetalle) throws Exception;

    public boolean registrarCarteraDetalle(TbCarteraDetalle tbCarteraDetalle) throws Exception;

    public TO_ConveniosPorSuministro obtenerConveniosPorSuministro(long numInscripcion) throws ExceptionComercial, RuntimeException;

    public TbConveniosSuministro obtenerConvenioActivoPorSuministro(long numInscripcion) throws ExceptionComercial, RuntimeException;

    public TO_DataConvenio obtenerDataConvenioPorSuministro(long numInscripcion) throws ExceptionComercial, RuntimeException;

    public TO_DataConvenio obtenerDataConvenioPorConvenio(long numConvenio) throws ExceptionComercial, RuntimeException;

    public List<mac_TableBeanBinding_Consulta_Cuotas_Convenio> buscarCuotasConvenios(Long id_convenio) throws Exception;

    public ArrayList<String> generarNota_Pago_Adelanto_Convenios(Long id_convenio, Integer cantidad_cuotas) throws Exception;

    public List<DesagueIndustrial> buscarListaTbDesagueIndustrial() throws Exception;

    public boolean anularConvenioIndividual(long numconvenio) throws Exception;

    public TO_DataConvenio obtenerDataConvenioParaPagoAdelantado(long numConvenio, double tam, double amortizacion, int cant_cuotas, double cuotaFija, String periodo_inicial);

    public TO_DataConvenio obtenerDataConvenioParaPagoAdelantado(long numConvenio, int cant_cuotas_pagar);

    public TO_DataConvenio obtenerDataConvenioParaPagoAdelantado(long numConvenio) throws RuntimeException, Exception ;

    public void registrarAnulacionConvenio_CtaCte(Session s, TbConvenio t, Boolean tienePagos, boolean isFraccionamiento);
    
    public void revetirEstadoRecibosAnularConvenio(Session s, List<TbConvenioRecibos> listaConvenioRecibos);

    public List<TbConveniosSuministro> buscarConvenio_NumInscripcion(long numIncripcion) throws Exception;

    public List<TO_Convenio> buscarConvenioPorNumInscripcion(long numIncripcion) throws Exception;

    public List<mac_TableBeanBinding_buscarConvenio> buscarConvenioNombreDireccionPaginado(String nombre, String direccion, int numRegistrosDevolver, int inicioPaginaActual) throws Exception;

    public List<mac_TableBeanBinding_buscarConvenio> buscarConvenioNumIncripcionPaginado(long numInscripcion, int numRegistrosDevolver, int inicioPaginaActual) throws Exception;

    public List<mac_TableBeanBinding_buscarConvenio> buscarConvenioNumeroDocumentoTitularSuministroPaginado(String idTipoDocumento, String numDocumento, int numRegistroDevolver, int inicioPaginaActual) throws Exception;
    
    public RespuestaData verificarDisponibilidadRefinanciamientoConvenio(long numInscripcion, int idTipoConvenio) throws Exception;

    public TO_SimuladorConvenio generarSimulacionCuotasConvenio(BigDecimal cuotaInicial, BigDecimal saldoFinanciar, BigDecimal numCuotas, BigDecimal cuotaFija, BigDecimal tasa, Long numSuministro) throws Exception;
    
    public TO_ConveniosPorSuministroCliente obtenerConveniosPorSuministroCliente(long numInscripcion) throws ExceptionComercial, RuntimeException;
    
    public void guardarSuspensionDeConvenio(TbConvenioSuspendido tbConvenioAplazado) throws Exception;
    
    public RespuestaData verificarDisponibilidadRefinanciamientoConvenio_POR_DECRETO_URGENCIA(long numInscripcion, String titularSuministro, String numeroRUC) throws Exception;
    
    public TbConvenio registrarSolicitudYConvenioPorDecretoUrgencia(ObjetoRegistrarConvenio orc) throws Exception;
    
    public RespuestaData evaluarSuministroParaAgregarReciboNotasAFraccionamientoPorDU(long numInscripcion) throws Exception;
    
    public TbConvenio agregandoReciboNotasAFraccionamientoPorDU(ObjetoRegistrarConvenio orc) throws Exception;
    
}
