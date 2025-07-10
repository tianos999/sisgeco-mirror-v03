/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package facturacion.facade;

import comercial.entity.TbAmbitoTarifario;
import comercial.entity.TbAmbitoTarifarioCategoria;
import comercial.entity.TbAmbitoTarifarioTarifa;
import comercial.entity.TbAsientosInterface;
import comercial.entity.TbCargosSuministro;
import comercial.entity.TbCategoria;
import comercial.entity.TbConceptos;
import comercial.entity.TbDistritoAmbitoTarifario;
import comercial.entity.TbParametros;
import comercial.entity.TbPeriodo;
import comercial.entity.TbPeriodoEstadoDistrito;
import comercial.entity.TbPeriodoEstadoDistritoSimuladorFacturacion;
import comercial.entity.TbSuministrosReciboDigital;
import exceptions.ExceptionComercial;
import facturacion.bussiness.AdministrarTablasBusinessLocal;
import java.util.List;

import org.springframework.stereotype.Service;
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
@Service
public class AdministrarTablasFacade implements AdministrarTablasFacadeLocal {

    AdministrarTablasBusinessLocal administrarTablasBusinessLocal;

    public AdministrarTablasBusinessLocal getAdministrarTablasBusinessLocal() {
        return administrarTablasBusinessLocal;
    }

    public void setAdministrarTablasBusinessLocal(AdministrarTablasBusinessLocal administrarTablasBusinessLocal) {
        this.administrarTablasBusinessLocal = administrarTablasBusinessLocal;
    }

    @Override
    public TbCategoria buscarCategoria(long idCategoria) throws Exception {
        return administrarTablasBusinessLocal.buscarCategoria(idCategoria);
    }

    @Override
    public boolean eliminarCategoria(long tbCategoria) throws Exception {
        return this.administrarTablasBusinessLocal.eliminarCategoria(tbCategoria);
    }

    @Override
    public List<TbCategoria> obtenerTodasCategoria() throws RuntimeException {
        return administrarTablasBusinessLocal.obtenerTodasCategoria();
    }

    @Override
    public boolean buscarCategoriaPorDescripcion(String descripcion) throws Exception {
        return administrarTablasBusinessLocal.buscarCategoriaPorDescripcion(descripcion);
    }

    @Override
    public List<TbConceptos> buscarTodosTbConceptos() throws RuntimeException {
        return administrarTablasBusinessLocal.buscarTodosTbConceptos();
    }

    @Override
    public List<TbAmbitoTarifario> obtenerTodosAmbitosTarifarios() throws RuntimeException {
        return administrarTablasBusinessLocal.obtenerTodosAmbitosTarifarios();
    }

    @Override
    public TbAmbitoTarifario buscarAmbitoTarifario(long idAmbitoTarifario) throws RuntimeException {
        return administrarTablasBusinessLocal.buscarAmbitoTarifario(idAmbitoTarifario);
    }

    @Override
    public List<TbAmbitoTarifarioCategoria> buscarAmbTarifarioCatPorAmbTarifario(long idAmbitoTarifario) throws Exception {
        return administrarTablasBusinessLocal.buscarAmbTarifarioCatPorAmbTarifario(idAmbitoTarifario);
    }

    @Override
    public List<TbAmbitoTarifarioTarifa> buscarAmbTarifarioTarifPorAmbTarifarioCat(long idAmbitoTarifarioCat) throws Exception {
        return administrarTablasBusinessLocal.buscarAmbTarifarioTarifPorAmbTarifarioCat(idAmbitoTarifarioCat);
    }

    @Override
    public TbAmbitoTarifarioTarifa buscarAmbTarifarioTarifa(long idAmbitoTarifarioTarifa) throws Exception {
        return administrarTablasBusinessLocal.buscarAmbTarifarioTarifa(idAmbitoTarifarioTarifa);
    }

    @Override
    public boolean guardarActualizarAmbitoTarifario(TO_AmbitoTarifario to_AmbitoTarifario, boolean isNuevo) throws Exception {
        return administrarTablasBusinessLocal.guardarActualizarAmbitoTarifario(to_AmbitoTarifario, isNuevo);
    }

    @Override
    public void guardarAmbitoTarifarioCategoria(TO_AmbitoTarifarioCategoria to_AmbitoTarifarioCategoria, List<TO_AmbitoTarifarioTarifa> listTO_AmbitoTarifarioTarifa, List<TO_AmbitoTarifarioCategoriaVolumenesAsignados> listVolumenAsignados) throws RuntimeException {
        administrarTablasBusinessLocal.guardarAmbitoTarifarioCategoria(to_AmbitoTarifarioCategoria, listTO_AmbitoTarifarioTarifa, listVolumenAsignados);
    }

    @Override
    public void actualizarAmbitoTarifarioCategoria(TO_AmbitoTarifarioCategoria to_AmbitoTarifarioCategoria, List<TO_AmbitoTarifarioTarifa> listTO_AmbitoTarifarioTarifa, List<TO_AmbitoTarifarioCategoriaVolumenesAsignados> listVolumenAsignados) throws RuntimeException {
        administrarTablasBusinessLocal.actualizarAmbitoTarifarioCategoria(to_AmbitoTarifarioCategoria, listTO_AmbitoTarifarioTarifa, listVolumenAsignados);
    }

    @Override
    public void deshabilitarAmbitoTarifario(long idAmbitoTarifario) throws Exception {
        administrarTablasBusinessLocal.deshabilitarAmbitoTarifario(idAmbitoTarifario);
    }

    @Override
    public void deshabilitarAmbitoTarifarioCategoria(long idAmbitoTarifarioCategoria) throws RuntimeException {
        administrarTablasBusinessLocal.deshabilitarAmbitoTarifarioCategoria(idAmbitoTarifarioCategoria);
    }

    @Override
    public List<TbCategoria> obtenerCategoriasDisponiblesParaTarifas(long idAmbitoTarifario) throws RuntimeException {
        return administrarTablasBusinessLocal.obtenerCategoriasDisponiblesParaTarifas(idAmbitoTarifario);
    }

    @Override
    public boolean guardaDistritoAmbitoTarifario(TbDistritoAmbitoTarifario tbDistritoAmbitoTarifario, long idAmbitoTarifario, String descripcion) throws Exception {
        return administrarTablasBusinessLocal.guardaDistritoAmbitoTarifario(tbDistritoAmbitoTarifario, idAmbitoTarifario, descripcion);
    }

    @Override
    public TbAmbitoTarifario buscaDistritoAmbitoTarifario(int idProvincia, int idDistrito) throws Exception {
        return administrarTablasBusinessLocal.buscaDistritoAmbitoTarifario(idProvincia, idDistrito);
    }

    @Override
    public boolean modificaDistritoAmbitoTarifario(int idProvincia, int idDistrito, long nuevoidAmbitoTarifario, long idAmbitoTarifario, String descripcion) throws Exception {
        return administrarTablasBusinessLocal.modificaDistritoAmbitoTarifario(idProvincia, idDistrito, nuevoidAmbitoTarifario, idAmbitoTarifario, descripcion);
    }

    @Override
    public void guardarParametro(TbParametros tbParametros) throws Exception {
        administrarTablasBusinessLocal.guardarParametro(tbParametros);
    }

    @Override
    public void actualizarParametro(TbParametros tbParametros) throws Exception {
        administrarTablasBusinessLocal.actualizarParametro(tbParametros);
    }

    @Override
    public void eliminarParametro(TbParametros tbParametros) throws Exception {
        administrarTablasBusinessLocal.eliminarParametro(tbParametros);
    }

    @Override
    public TbParametros obtenerParametro(String id) {
        return administrarTablasBusinessLocal.obtenerParametro(id);
    }

    @Override
    public List<TbParametros> obtenerListaParametros() {
        return administrarTablasBusinessLocal.obtenerListaParametros();
    }

    @Override
    public List<TO_Periodo> obtenerListaPeriodosTO() {
        return administrarTablasBusinessLocal.obtenerListaPeriodosTO();
    }

    @Override
    public void guardarActualizarTbConcepto(TbConceptos tbConcepto, boolean esNuevo) throws ExceptionComercial {
        administrarTablasBusinessLocal.guardarActualizarTbConcepto(tbConcepto, esNuevo);
    }

    @Override
    public void habilitarTbConcepto(Long idConcepto, boolean habilitar) throws RuntimeException {
        administrarTablasBusinessLocal.habilitarTbConcepto(idConcepto, habilitar);
    }

    @Override
    public TO_Categoria buscarCategoria(Long idCategoria) throws RuntimeException {
        return administrarTablasBusinessLocal.buscarCategoria(idCategoria);
    }

    @Override
    public TbPeriodoEstadoDistrito buscarPeriodoEstado(int id_provincia, int id_distrito, int id_ciclo, int anio, int mes) throws Exception {
        return administrarTablasBusinessLocal.buscarPeriodoEstado(id_provincia, id_distrito, id_ciclo, anio, mes);
    }

    @Override
    public List<AmbitoTarifarioCategoriaVolumenesAsignados_TO> buscarAmbitoTarifarioCategoriaVolumenesAsignadosPorProvinciaDistritoCategoria(int id_provincia, int id_distrito, int id_corr_categoria) throws RuntimeException {
        return administrarTablasBusinessLocal.buscarAmbitoTarifarioCategoriaVolumenesAsignadosPorProvinciaDistritoCategoria(id_provincia, id_distrito, id_corr_categoria);
    }

    @Override
    public void registrarCategoria(TbCategoria tbCategoria) throws RuntimeException {
        administrarTablasBusinessLocal.registrarCategoria(tbCategoria);
    }

    @Override
    public void actualizarCategoria(TbCategoria tbCategoria) throws RuntimeException {
        administrarTablasBusinessLocal.actualizarCategoria(tbCategoria);
    }

    @Override
    public void registrarAmbitoTarifario(TbAmbitoTarifario tbAmbitoTarifario) throws RuntimeException {
        administrarTablasBusinessLocal.registrarAmbitoTarifario(tbAmbitoTarifario);
    }

    @Override
    public void actualizarAmbitoTarifario(TbAmbitoTarifario tbAmbitoTarifario) throws RuntimeException {
        administrarTablasBusinessLocal.actualizarAmbitoTarifario(tbAmbitoTarifario);
    }

    @Override
    public TbAmbitoTarifarioCategoria buscarAmbitoTarifarioCategoria(long idAmbitoTarifarioCategoria) {
        return administrarTablasBusinessLocal.buscarAmbitoTarifarioCategoria(idAmbitoTarifarioCategoria);
    }

    @Override
    public List<TO_AmbitoTarifarioTarifa> buscarAmbitoTarifarioTarifas(long idAmbitoTarifarioCategoria) throws RuntimeException {
        return administrarTablasBusinessLocal.buscarAmbitoTarifarioTarifas(idAmbitoTarifarioCategoria);
    }

    @Override
    public List<TO_AmbitoTarifarioCategoriaVolumenesAsignados> buscarAmbitoTarifarioCategoriaVolumenesAsignados(long idAmbitoTarifarioCategoria) throws RuntimeException {
        return administrarTablasBusinessLocal.buscarAmbitoTarifarioCategoriaVolumenesAsignados(idAmbitoTarifarioCategoria);
    }

    @Override
    public List<TbAsientosInterface> buscarConceptosAsientos(long idConcepto) throws Exception {
        return administrarTablasBusinessLocal.buscarConceptosAsientos(idConcepto);
    }

    @Override
    public void guardarConceptosAsientos(List<TbAsientosInterface> listaTbAsientosInterface) throws Exception {
        administrarTablasBusinessLocal.guardarConceptosAsientos(listaTbAsientosInterface);
    }

    @Override
    public TO_SuministroCargos buscarSuministroCargos(Long numInscripcion) throws Exception {
        return administrarTablasBusinessLocal.buscarSuministroCargos(numInscripcion);
    }
    
    @Override
    public TO_SuministroCargos buscarSuministroCargosProximaFacturacion(Long numInscripcion) throws Exception {
        return administrarTablasBusinessLocal.buscarSuministroCargosProximaFacturacion(numInscripcion);
    }

    @Override
    public List<TO_Cargo> buscarCargosSuministro(Long numInscripcion) throws Exception {
        return administrarTablasBusinessLocal.buscarCargosSuministro(numInscripcion);
    }

    @Override
    public TbCargosSuministro buscarTbCargo(Long idCargo) throws Exception {
        return administrarTablasBusinessLocal.buscarTbCargo(idCargo);
    }

    @Override
    public void eliminarCargo(Long idCargo, String observacion) throws Exception {
        administrarTablasBusinessLocal.eliminarCargo(idCargo, observacion);
    }

    @Override
    public List<TO_AmbitoTarifarioTarifa> buscarAmbitoTarifarioTarifaPorLocalidadCategoria(int idProvincia, int idDistrito, int idCategoria) throws RuntimeException {
        return administrarTablasBusinessLocal.buscarAmbitoTarifarioTarifaPorLocalidadCategoria(idProvincia, idDistrito, idCategoria);
    }

    @Override
    public ImporteGeneradosConsumoCategoria calcularImporteConsumoByProvinciaDistritoCategoria(int consumo, int idProvincia, int idDistrito, int idCategoria) throws Exception {
        return administrarTablasBusinessLocal.calcularImporteConsumoByProvinciaDistritoCategoria(consumo, idProvincia, idDistrito, idCategoria);
    }

    @Override
    public List<ImporteGeneradosSuministro> calcularImporteConsumoSuministro(int consumo, long num_inscripcion) throws Exception {
        return administrarTablasBusinessLocal.calcularImporteConsumoSuministro(consumo, num_inscripcion);
    }

    @Override
    public TbPeriodo obtenerPeriodo(int anio, int mes) throws Exception {
        return administrarTablasBusinessLocal.obtenerPeriodo(anio, mes);
    }
    
    @Override
    public TO_Respuesta obtenerListaServicios(){
       return administrarTablasBusinessLocal.obtenerListaServicios();
    }
    
    @Override
    public TO_Cargo buscarCargoByServicio(Integer numServicio){
       return administrarTablasBusinessLocal.buscarCargoByServicio(numServicio);
    }

    @Override
    public Boolean guardarSuministroCargos(Long suministro,String cargos){
       return administrarTablasBusinessLocal.guardarSuministroCargos(suministro,cargos);
    }
    
    @Override
    public String enviarPeticionQR(Integer mes, Integer anio, String fechaEmision, Integer cantidad) throws Exception {
        return administrarTablasBusinessLocal.enviarPeticionQR(mes, anio, fechaEmision, cantidad);
    }
    
    @Override
    public Boolean actualizarAfiliacionesPagoProgramado() throws Exception {
        return administrarTablasBusinessLocal.actualizarAfiliacionesPagoProgramado();
    }
    
    @Override
    public Boolean creacionCargosPagoProgramado() throws Exception {
        return administrarTablasBusinessLocal.creacionCargosPagoProgramado();
    }
    
    @Override
    public String procesarRespuestaQR(String idProceso) throws Exception {
        return administrarTablasBusinessLocal.procesarRespuestaQR(idProceso);
    }
    
    @Override
    public ResponseAfiliaciacionVisanet afiliarConTokenPagoProgramado() throws Exception {
        return administrarTablasBusinessLocal.afiliarConTokenPagoProgramado();
    }

    @Override
    public String obtenerLibreriaJSVisa() throws Exception {
        return administrarTablasBusinessLocal.obtenerLibreriaJSVisa();
    }
    
    @Override
    public TbPeriodoEstadoDistritoSimuladorFacturacion buscarPeriodoEstadoDistritoSimuladorFacturacion(int anio, int mes, int id_provincia, int id_distrito) throws Exception{
        return administrarTablasBusinessLocal.buscarPeriodoEstadoDistritoSimuladorFacturacion(anio, mes, id_provincia, id_distrito);
    }
    
    @Override
    public String registrarSolicitudAfiliacionReciboDigital(DatosSuministroReciboDigital datosSuministroReciboDigital) throws Exception{
        return administrarTablasBusinessLocal.registrarSolicitudAfiliacionReciboDigital(datosSuministroReciboDigital);
    }
    
    @Override
    public void afiliarClienteAReciboDigital(String tokenParaAfiliacion) throws Exception{
        administrarTablasBusinessLocal.afiliarClienteAReciboDigital(tokenParaAfiliacion);
    }
    
    @Override
    public TbSuministrosReciboDigital buscarTbSuministroReciboDigitalParaDesafiliar(Long numInscripcion) throws Exception{
        return administrarTablasBusinessLocal.buscarTbSuministroReciboDigitalParaDesafiliar(numInscripcion);
    }
    
    @Override
    public void desafiliarClienteAReciboDigital(String tokenParaDesafiliacion) throws Exception{
        this.administrarTablasBusinessLocal.desafiliarClienteAReciboDigital(tokenParaDesafiliacion);
    }
    
    @Override
    public List<Desabastecimientos> verificarSuministrosParaDesabastecimientos(int idPeriodoMes, int idPeriodoAnio, int idProvincia, MultipartFile archivos) throws Exception {
        return this.administrarTablasBusinessLocal.verificarSuministrosParaDesabastecimientos(idPeriodoMes, idPeriodoAnio, idProvincia, archivos);
    }
    
    @Override
    public List<Desabastecimientos> verificarSuministrosParaDesabastecimientos2(int idPeriodoMes, int idPeriodoAnio, int idProvincia, MultipartFile archivos) throws Exception {
        return this.administrarTablasBusinessLocal.verificarSuministrosParaDesabastecimientos2(idPeriodoMes, idPeriodoAnio, idProvincia, archivos);
    }  
    
    @Override
    public List<Desabastecimientos> cargarDesabastecimientos(int idPeriodoMes, int idPeriodoAnio, int idProvincia, MultipartFile archivos) throws Exception {
        return this.administrarTablasBusinessLocal.cargarDesabastecimientos(idPeriodoMes, idPeriodoAnio, idProvincia, archivos);
    }
    
    @Override
    public List<Desabastecimientos> cargarDesabastecimientos3(int idPeriodoMes, int idPeriodoAnio, int idProvincia, MultipartFile archivos) throws Exception {
        return this.administrarTablasBusinessLocal.cargarDesabastecimientos3(idPeriodoMes, idPeriodoAnio, idProvincia, archivos); 
    }
    
    @Override
    public Object[] cargarDesabastecimientos2(int idPeriodoMes, int idPeriodoAnio, int idProvincia, MultipartFile archivos) throws Exception {
        return this.administrarTablasBusinessLocal.cargarDesabastecimientos2(idPeriodoMes, idPeriodoAnio, idProvincia, archivos);
    }
    
    @Override
    public Object[] cargarDesabastecimientos4(int idPeriodoMes, int idPeriodoAnio, int idProvincia, MultipartFile archivos) throws Exception {
        return this.administrarTablasBusinessLocal.cargarDesabastecimientos4(idPeriodoMes, idPeriodoAnio, idProvincia, archivos);
    } 
              
    @Override
    public void eliminarDesabastecimientos(int idPeriodoMes, int idPeriodoAnio, int idProvincia) throws Exception {
        this.administrarTablasBusinessLocal.eliminarDesabastecimientos(idPeriodoMes, idPeriodoAnio, idProvincia);
    }
    
    @Override
    public void verificarDesabastecimientos(int idPeriodoMes, int idPeriodoAnio, int idProvincia) throws Exception {
        this.administrarTablasBusinessLocal.verificarDesabastecimientos(idPeriodoMes, idPeriodoAnio, idProvincia);
    }
    
    @Override
    public InfoSuministroReciboDigital buscarTbSuministroParaDesafiliarReciboDigital(Long numInscripcion) throws Exception {
        return this.administrarTablasBusinessLocal.buscarTbSuministroParaDesafiliarReciboDigital(numInscripcion);
    }
    
    @Override
    public void desafiliarClienteAReciboDigital(Long idSuministroReciboDigital, String tokenParaDesafiliacion, String motivoDesafiliacion) throws Exception {
        this.administrarTablasBusinessLocal.desafiliarClienteAReciboDigital(idSuministroReciboDigital, tokenParaDesafiliacion, motivoDesafiliacion);
    }
    
    @Override
    public TO_SuministroHeader buscarTbSuministroParaAfiliarReciboDigital(Long numInscripcion) throws Exception {
        return this.administrarTablasBusinessLocal.buscarTbSuministroParaAfiliarReciboDigital(numInscripcion);
    }
    
    @Override
    public void registrarAfiliacionSuministroReciboDigital(DatosSuministroReciboDigital datosSuministroReciboDigital) throws Exception {
        this.administrarTablasBusinessLocal.registrarAfiliacionSuministroReciboDigital(datosSuministroReciboDigital);
    }
}
