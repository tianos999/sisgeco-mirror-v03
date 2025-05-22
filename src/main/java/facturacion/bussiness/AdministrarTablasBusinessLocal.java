/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package facturacion.bussiness;

import comercial.entity.TbAmbitoTarifario;
import comercial.entity.TbAmbitoTarifarioCategoria;
import comercial.entity.TbAmbitoTarifarioTarifa;
import comercial.entity.TbAsientosInterface;
import comercial.entity.TbBanco;
import comercial.entity.TbBancoEmpresa;
import comercial.entity.TbBancoEmpresaCuentaCorriente;
import comercial.entity.TbCargosSuministro;
import comercial.entity.TbCategoria;
import comercial.entity.TbCheque;
import comercial.entity.TbConceptos;
import comercial.entity.TbDistritoAmbitoTarifario;
import comercial.entity.TbParametros;
import comercial.entity.TbPeriodo;
import comercial.entity.TbPeriodoEstadoDistrito;
import comercial.entity.TbPeriodoEstadoDistritoSimuladorFacturacion;
import comercial.entity.TbSuministrosReciboDigital;
import exceptions.ExceptionComercial;
import java.util.List;
import org.springframework.web.multipart.MultipartFile;
import pojo.AmbitoTarifarioCategoriaVolumenesAsignados_TO;
import pojo.DatosSuministroReciboDigital;
import pojo.Desabastecimientos;
import pojo.ImporteGeneradosConsumoCategoria;
import pojo.ImporteGeneradosSuministro;
import pojo.InfoSuministroReciboDigital;
import to.ResponseAfiliaciacionVisanet;
import to.TO_AmbitoTarifario;
import to.TO_AmbitoTarifarioCategoria;
import to.TO_AmbitoTarifarioCategoriaVolumenesAsignados;
import to.TO_AmbitoTarifarioTarifa;
import to.TO_Cargo;
import to.TO_Categoria;
import to.TO_Periodo;
import to.TO_Respuesta;
import to.TO_SuministroCargos;
import to.TO_SuministroHeader;

/**
 *
 * @author kelly
 */
public interface AdministrarTablasBusinessLocal {

    public TbCategoria buscarCategoria(long idCategoria) throws Exception;

    public TO_Categoria buscarCategoria(Long idCategoria) throws RuntimeException;

    public boolean eliminarCategoria(long idCategoria) throws Exception;

    public List<TbCategoria> obtenerTodasCategoria() throws RuntimeException;

    public boolean buscarCategoriaPorDescripcion(String descripcion) throws Exception;

    public List<TbAmbitoTarifario> obtenerTodosAmbitosTarifarios() throws RuntimeException;

    public TbAmbitoTarifario buscarAmbitoTarifario(long idAmbitoTarifario) throws RuntimeException;

    public List<TbAmbitoTarifarioCategoria> buscarAmbTarifarioCatPorAmbTarifario(long idAmbitoTarifario) throws Exception;

    public List<TbAmbitoTarifarioTarifa> buscarAmbTarifarioTarifPorAmbTarifarioCat(long idAmbitoTarifarioCat) throws Exception;

    public TbAmbitoTarifarioTarifa buscarAmbTarifarioTarifa(long idAmbitoTarifarioTarifa) throws Exception;

    public boolean guardarActualizarAmbitoTarifario(TO_AmbitoTarifario to_AmbitoTarifario, boolean isNuevo) throws Exception;

    public void guardarAmbitoTarifarioCategoria(TO_AmbitoTarifarioCategoria to_AmbitoTarifarioCategoria, List<TO_AmbitoTarifarioTarifa> listTO_AmbitoTarifarioTarifa2, List<TO_AmbitoTarifarioCategoriaVolumenesAsignados> listVolumenAsignados) throws RuntimeException;

    public void actualizarAmbitoTarifarioCategoria(TO_AmbitoTarifarioCategoria to_AmbitoTarifarioCategoria, List<TO_AmbitoTarifarioTarifa> listTO_AmbitoTarifarioTarifa2, List<TO_AmbitoTarifarioCategoriaVolumenesAsignados> listVolumenAsignados) throws RuntimeException;

    public void deshabilitarAmbitoTarifario(long idAmbitoTarifario) throws Exception;

    public void deshabilitarAmbitoTarifarioCategoria(long idAmbitoTarifarioCategoria) throws RuntimeException;

    public List<TbCategoria> obtenerCategoriasDisponiblesParaTarifas(long idAmbitoTarifario) throws RuntimeException;

    public boolean guardaDistritoAmbitoTarifario(TbDistritoAmbitoTarifario tbDistritoAmbitoTarifario, long idAmbitoTarifario, String descripcion) throws Exception;

    public TbAmbitoTarifario buscaDistritoAmbitoTarifario(int idProvincia, int idDistrito) throws Exception;

    public boolean modificaDistritoAmbitoTarifario(int idProvincia, int idDistrito, long nuevoidAmbitoTarifario, long idAmbitoTarifario, String descripcion) throws Exception;

    public void guardarParametro(TbParametros tbParametros) throws Exception;

    public void actualizarParametro(TbParametros tbParametros) throws Exception;

    public void eliminarParametro(TbParametros tbParametros) throws Exception;

    public TbParametros obtenerParametro(String id);

    public List<TbParametros> obtenerListaParametros();

    public List<TbConceptos> buscarTodosTbConceptos();

    public TbConceptos buscarTbConceptos(Long idConcepto);

    public void actualizarTbConceptos(TbConceptos tbConceptos) throws RuntimeException;

    public void registrarTbConceptos(TbConceptos tbConceptos) throws RuntimeException;

    public void habilitarTbConcepto(Long idConcepto, boolean habilitar) throws RuntimeException;

    public void guardarActualizarTbConcepto(TbConceptos tbConcepto, boolean esNuevo) throws ExceptionComercial;

    public TbPeriodoEstadoDistrito buscarPeriodoEstado(int id_provincia, int id_distrito, int id_ciclo, int anio, int mes) throws Exception;

    public List<AmbitoTarifarioCategoriaVolumenesAsignados_TO> buscarAmbitoTarifarioCategoriaVolumenesAsignadosPorProvinciaDistritoCategoria(int id_provincia, int id_distrito, int id_corr_categoria) throws RuntimeException;

    public void registrarCategoria(TbCategoria tbCategoria) throws RuntimeException;

    public void actualizarCategoria(TbCategoria tbCategoria) throws RuntimeException;

    public void registrarAmbitoTarifario(TbAmbitoTarifario tbAmbitoTarifario) throws RuntimeException;

    public void actualizarAmbitoTarifario(TbAmbitoTarifario tbAmbitoTarifario) throws RuntimeException;

    public TbAmbitoTarifarioCategoria buscarAmbitoTarifarioCategoria(long idAmbitoTarifarioCategoria);

    public List<TO_AmbitoTarifarioTarifa> buscarAmbitoTarifarioTarifas(long idAmbitoTarifarioCategoria) throws RuntimeException;

    public List<TO_AmbitoTarifarioCategoriaVolumenesAsignados> buscarAmbitoTarifarioCategoriaVolumenesAsignados(long idAmbitoTarifarioCategoria) throws RuntimeException;

    public List<TbBanco> buscarTodosTbBanco() throws RuntimeException;
    
    public List<TbBancoEmpresa> buscarTodosTbBancoEmpresa() throws RuntimeException;

    public List<TbAsientosInterface> buscarConceptosAsientos(long idConcepto) throws Exception;

    public void guardarConceptosAsientos(List<TbAsientosInterface> listaTbAsientosInterface) throws Exception;

    public TO_SuministroCargos buscarSuministroCargos(Long numInscripcion) throws Exception;
    
    public TO_SuministroCargos buscarSuministroCargosProximaFacturacion(Long numInscripcion) throws Exception;

    public List<TO_Cargo> buscarCargosSuministro(Long numInscripcion) throws Exception;

    public TbCargosSuministro buscarTbCargo(Long idCargo) throws Exception;

    public void eliminarCargo(Long idCargo, String observacion) throws Exception;

    public List<TO_AmbitoTarifarioTarifa> buscarAmbitoTarifarioTarifaPorLocalidadCategoria(int idProvincia, int idDistrito, int idCategoria) throws RuntimeException;

    public ImporteGeneradosConsumoCategoria calcularImporteConsumoByProvinciaDistritoCategoria(int consumo, int idProvincia, int idDistrito, int idCategoria) throws Exception;

    public List<ImporteGeneradosSuministro> calcularImporteConsumoSuministro(int consumo, long num_inscripcion) throws Exception;
    
    public List<TO_Periodo> obtenerListaPeriodosTO();

    public TbPeriodo obtenerPeriodo(int anio, int mes) throws Exception;
    
    public List<TbBancoEmpresaCuentaCorriente> buscarTodosTbBancoEmpresaCuentaCorriente();
    
    public TO_Respuesta obtenerListaServicios();
    
    public TO_Cargo buscarCargoByServicio(Integer numServicio);
    
    public Boolean guardarSuministroCargos(Long suministro,String cargos);
    
    public TbCheque buscarTbCheque(Long idCorrCheque) throws Exception;

    public TbCheque actualizarTbCheque(TbCheque tbCheque) throws Exception;
    
    public TbCheque anularChequeTransferencia(Long idCorrCheque) throws Exception;
    
    public String enviarPeticionQR(Integer mes, Integer anio, String fechaEmision, Integer cantidad) throws Exception;
    
    public Boolean actualizarAfiliacionesPagoProgramado() throws Exception;
    
    public Boolean creacionCargosPagoProgramado() throws Exception;
    
    public String procesarRespuestaQR(String idProceso) throws Exception;
       
    public ResponseAfiliaciacionVisanet afiliarConTokenPagoProgramado() throws Exception;
    
    public String obtenerLibreriaJSVisa() throws Exception;
    
    public TbPeriodoEstadoDistritoSimuladorFacturacion buscarPeriodoEstadoDistritoSimuladorFacturacion(int anio, int mes, int id_provincia, int id_distrito) throws Exception;
    
    public String registrarSolicitudAfiliacionReciboDigital(DatosSuministroReciboDigital datosSuministroReciboDigital) throws Exception;
    
    public void afiliarClienteAReciboDigital(String tokenParaAfiliacion) throws Exception;
    
    public TbSuministrosReciboDigital buscarTbSuministroReciboDigitalParaDesafiliar(Long numInscripcion) throws Exception;
    
    public void desafiliarClienteAReciboDigital(String tokenParaDesafiliacion) throws Exception;
    
    public List<Desabastecimientos> verificarSuministrosParaDesabastecimientos(int mes, int anio, int idProvincia, MultipartFile archiv) throws Exception;
    
    public List<Desabastecimientos> verificarSuministrosParaDesabastecimientos2(int mes, int anio, int idProvincia, MultipartFile archiv) throws Exception;  
    
    public List<Desabastecimientos> cargarDesabastecimientos(int mes, int anio, int idProvincia, MultipartFile archiv) throws Exception;
    
    public List<Desabastecimientos> cargarDesabastecimientos3(int mes, int anio, int idProvincia, MultipartFile archiv) throws Exception;
    
    public Object[] cargarDesabastecimientos2(int mes, int anio, int idProvincia, MultipartFile archiv) throws Exception;
    
    public Object[] cargarDesabastecimientos4(int idPeriodoMes, int idPeriodoAnio, int idProvincia, MultipartFile archivo) throws Exception;
    
    public void eliminarDesabastecimientos(int idPeriodoMes, int idPeriodoAnio, int idProvincia) throws Exception;
    
    public void verificarDesabastecimientos(int idPeriodoMes, int idPeriodoAnio, int idProvincia) throws Exception;
    
    public InfoSuministroReciboDigital buscarTbSuministroParaDesafiliarReciboDigital(Long numInscripcion) throws Exception;
    
    public void desafiliarClienteAReciboDigital(Long idSuministroReciboDigital, String tokenParaDesafiliacion, String motivoDesafiliacion) throws Exception;
    
    public TO_SuministroHeader buscarTbSuministroParaAfiliarReciboDigital(Long numInscripcion) throws Exception;
    
    public void registrarAfiliacionSuministroReciboDigital(DatosSuministroReciboDigital datosSuministroReciboDigital) throws Exception;
}
