/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package facturacion.delegate;

import comercial.entity.TbAfiliadoPagoProgramadoVisanet;
import comercial.entity.TbAmbitoTarifario;
import comercial.entity.TbAmbitoTarifarioCategoria;
import comercial.entity.TbAmbitoTarifarioTarifa;
import comercial.entity.TbAsientosInterface;
import comercial.entity.TbAvanceCicloConsumoImporte;
import comercial.entity.TbCargosSuministro;
import comercial.entity.TbCategoria;
import comercial.entity.TbConceptos;
import comercial.entity.TbCronogramaFacturacion;
import comercial.entity.TbCronogramaFacturacionPK;
import comercial.entity.TbDistritoAmbitoTarifario;
import comercial.entity.TbImpresionDuplicadosRecibos;
import comercial.entity.TbNota;
import comercial.entity.TbParametros;
import comercial.entity.TbPeriodo;
import comercial.entity.TbPeriodoEstadoDistrito;
import comercial.entity.TbPeriodoEstadoDistritoSimuladorFacturacion;
import comercial.entity.TbReciboFacturacion;
import comercial.entity.TbSuministrosReciboDigital;
import exceptions.ExceptionComercial;
import exceptions.ExceptionCronogramaFacturacion;
import facturacion.facade.AdministrarConsumosAguaFacadeLocal;
import facturacion.facade.AdministrarCronogramaFacturacionFacadeLocal;
import facturacion.facade.AdministrarNotaFacadeLocal;
import facturacion.facade.AdministrarReciboFacadeLocal;
import facturacion.facade.AdministrarTablasFacadeLocal;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;
import pojo.AmbitoTarifarioCategoriaVolumenesAsignados_TO;
import pojo.CronogramaFacturacion;
import pojo.DatosSuministroReciboDigital;
import pojo.Desabastecimientos;
import pojo.DetalleServConc;
import pojo.ImporteGeneradosConsumoCategoria;
import pojo.ImporteGeneradosSuministro;
import pojo.InfoSuministroReciboDigital;
import pojo.NotaCobranza;
import pojo.ReciboFacCol;
import pojo.SuministroParaEnvioReciboPorSMS;
import pojo.TablaBeanBinding_Conceptos;
import pojo.Table_Lecturas_Telemetria_Suministro;
import pojo.fa_TableBeanBinding_Importes_PreFacturacion;
import pojo.fa_TableBeanBinding_Recibo_Facturacion_Flag;
import to.ResponseAfiliaciacionVisanet;
import to.TO_AmbitoTarifario;
import to.TO_AmbitoTarifarioCategoria;
import to.TO_AmbitoTarifarioCategoriaVolumenesAsignados;
import to.TO_AmbitoTarifarioTarifa;
import to.TO_Cargo;
import to.TO_Categoria;
import to.TO_InfoImprimirReciboFacturacion;
import to.TO_Informacion_Suministro;
import to.TO_Periodo;
import to.TO_ReciboFacturacion;
import to.TO_Respuesta;
import to.TO_SuministroCargos;
import to.TO_SuministroHeader;

/**
 *
 * @author jacosta
 */
@Service
public class DelegateFacturacion {

    private AdministrarCronogramaFacturacionFacadeLocal administrarCronogramaFacturacionFacadeLocal;
    private AdministrarTablasFacadeLocal administrarTablasFacadeLocal;
    private AdministrarConsumosAguaFacadeLocal administrarConsumosAguaFacadeLocal;
    
    @Autowired
    private AdministrarReciboFacadeLocal administrarReciboFacadeLocal;
    @Autowired
    private AdministrarNotaFacadeLocal administrarNotaFacadeLocal;

    public AdministrarCronogramaFacturacionFacadeLocal getAdministrarCronogramaFacturacionFacadeLocal() {
        return administrarCronogramaFacturacionFacadeLocal;
    }

    public void setAdministrarCronogramaFacturacionFacadeLocal(AdministrarCronogramaFacturacionFacadeLocal administrarCronogramaFacturacionFacadeLocal) {
        this.administrarCronogramaFacturacionFacadeLocal = administrarCronogramaFacturacionFacadeLocal;
    }

    public AdministrarTablasFacadeLocal getAdministrarTablasFacadeLocal() {
        return administrarTablasFacadeLocal;
    }

    public void setAdministrarTablasFacadeLocal(AdministrarTablasFacadeLocal administrarTablasFacadeLocal) {
        this.administrarTablasFacadeLocal = administrarTablasFacadeLocal;
    }

    public AdministrarConsumosAguaFacadeLocal getAdministrarConsumosAguaFacadeLocal() {
        return administrarConsumosAguaFacadeLocal;
    }

    public void setAdministrarConsumosAguaFacadeLocal(AdministrarConsumosAguaFacadeLocal administrarConsumosAguaFacadeLocal) {
        this.administrarConsumosAguaFacadeLocal = administrarConsumosAguaFacadeLocal;
    }

    public void registrarCronogramaFacturacion(CronogramaFacturacion cronogramaFacturacion) throws ExceptionCronogramaFacturacion, Exception {
        administrarCronogramaFacturacionFacadeLocal.registrarCronogramaFacturacion(cronogramaFacturacion);
    }

    public void actualizarCronograma(CronogramaFacturacion cronogramaFacturacion) throws Exception {
        administrarCronogramaFacturacionFacadeLocal.actualizarCronograma(cronogramaFacturacion);
    }

    public void eliminarCronograma(TbCronogramaFacturacion tbCronogramaFacturacion) throws Exception {
        administrarCronogramaFacturacionFacadeLocal.eliminarCronograma(tbCronogramaFacturacion);
    }

    public TbCronogramaFacturacion obtenerCronograma(TbCronogramaFacturacionPK tbCronogramaFacturacionPK) {
        return administrarCronogramaFacturacionFacadeLocal.obtenerCronograma(tbCronogramaFacturacionPK);
    }

    public TbCronogramaFacturacion buscarTbCronogramaFacturacionInmediatoAnteriorPosible(TbCronogramaFacturacionPK tbCronogramaFacturacionPK) {
        return administrarCronogramaFacturacionFacadeLocal.buscarTbCronogramaFacturacionInmediatoAnteriorPosible(tbCronogramaFacturacionPK);
    }

    public List<TbAvanceCicloConsumoImporte> consultarAvanceConsumoAgua() throws Exception {
        return administrarConsumosAguaFacadeLocal.consultarAvanceConsumoAgua();
    }

    public TbCategoria buscarCategoria(long idCategoria) throws Exception {
        return administrarTablasFacadeLocal.buscarCategoria(idCategoria);
    }

    public TO_Categoria buscarCategoriaTO(Long idCategoria) throws RuntimeException {
        return administrarTablasFacadeLocal.buscarCategoria(idCategoria);
    }

    public boolean eliminarCategoria(long idCategoria) throws Exception {
        return this.administrarTablasFacadeLocal.eliminarCategoria(idCategoria);
    }

    public List<TbCategoria> obtenerTodasCategoria() throws RuntimeException {
        return administrarTablasFacadeLocal.obtenerTodasCategoria();
    }

    public boolean buscarCategoriaPorDescripcion(String descripcion) throws Exception {
        return administrarTablasFacadeLocal.buscarCategoriaPorDescripcion(descripcion);
    }

    public TbAmbitoTarifarioCategoria buscarAmbitoTarifarioCategoria(long idAmbitoTarifarioCategoria) {
        return administrarTablasFacadeLocal.buscarAmbitoTarifarioCategoria(idAmbitoTarifarioCategoria);
    }

    public List<TbConceptos> buscarTodosTbConceptos() throws RuntimeException {
        return administrarTablasFacadeLocal.buscarTodosTbConceptos();
    }

    public List<TbAmbitoTarifario> obtenerTodosAmbitosTarifarios() throws RuntimeException {
        return administrarTablasFacadeLocal.obtenerTodosAmbitosTarifarios();
    }

    public TbAmbitoTarifario buscarAmbitoTarifario(long idAmbitoTarifario) throws RuntimeException {
        return administrarTablasFacadeLocal.buscarAmbitoTarifario(idAmbitoTarifario);
    }

    public List<TbAmbitoTarifarioCategoria> buscarAmbTarifarioCatPorAmbTarifario(long idAmbitoTarifario) throws Exception {
        return administrarTablasFacadeLocal.buscarAmbTarifarioCatPorAmbTarifario(idAmbitoTarifario);
    }

    public List<TbAmbitoTarifarioTarifa> buscarAmbTarifarioTarifPorAmbTarifarioCat(long idAmbitoTarifarioCat) throws Exception {
        return administrarTablasFacadeLocal.buscarAmbTarifarioTarifPorAmbTarifarioCat(idAmbitoTarifarioCat);
    }

    public TbAmbitoTarifarioTarifa buscarAmbTarifarioTarifa(long idAmbitoTarifarioTarifa) throws Exception {
        return administrarTablasFacadeLocal.buscarAmbTarifarioTarifa(idAmbitoTarifarioTarifa);
    }

    public boolean guardarActualizarAmbitoTarifario(TO_AmbitoTarifario to_AmbitoTarifario, boolean isNuevo) throws Exception {
        return administrarTablasFacadeLocal.guardarActualizarAmbitoTarifario(to_AmbitoTarifario, isNuevo);
    }

    public void guardarAmbitoTarifarioCategoria(TO_AmbitoTarifarioCategoria to_AmbitoTarifarioCategoria, List<TO_AmbitoTarifarioTarifa> listTO_AmbitoTarifarioTarifa, List<TO_AmbitoTarifarioCategoriaVolumenesAsignados> listVolumenAsignados) throws RuntimeException {
        administrarTablasFacadeLocal.guardarAmbitoTarifarioCategoria(to_AmbitoTarifarioCategoria, listTO_AmbitoTarifarioTarifa, listVolumenAsignados);
    }

    public void actualizarAmbitoTarifarioCategoria(TO_AmbitoTarifarioCategoria to_AmbitoTarifarioCategoria, List<TO_AmbitoTarifarioTarifa> listTO_AmbitoTarifarioTarifa, List<TO_AmbitoTarifarioCategoriaVolumenesAsignados> listVolumenAsignados) throws RuntimeException {
        administrarTablasFacadeLocal.actualizarAmbitoTarifarioCategoria(to_AmbitoTarifarioCategoria, listTO_AmbitoTarifarioTarifa, listVolumenAsignados);
    }

    public void deshabilitarAmbitoTarifario(long idAmbitoTarifario) throws Exception {
        administrarTablasFacadeLocal.deshabilitarAmbitoTarifario(idAmbitoTarifario);
    }

    public void deshabilitarAmbitoTarifarioCategoria(long idAmbitoTarifarioCategoria) throws RuntimeException {
        administrarTablasFacadeLocal.deshabilitarAmbitoTarifarioCategoria(idAmbitoTarifarioCategoria);
    }
    //**************************************************************************

    public List<TbCategoria> obtenerCategoriasDisponiblesParaTarifas(long idAmbitoTarifario) throws RuntimeException {
        return administrarTablasFacadeLocal.obtenerCategoriasDisponiblesParaTarifas(idAmbitoTarifario);
    }

    public boolean guardaDistritoAmbitoTarifario(TbDistritoAmbitoTarifario tbDistritoAmbitoTarifario, long idAmbitoTarifario, String descripcion) throws Exception {
        return administrarTablasFacadeLocal.guardaDistritoAmbitoTarifario(tbDistritoAmbitoTarifario, idAmbitoTarifario, descripcion);
    }

    public TbAmbitoTarifario buscaDistritoAmbitoTarifario(int idProvincia, int idDistrito) throws Exception {
        return administrarTablasFacadeLocal.buscaDistritoAmbitoTarifario(idProvincia, idDistrito);
    }

    public boolean modificaDistritoAmbitoTarifario(int idProvincia, int idDistrito, long nuevoidAmbitoTarifario, long idAmbitoTarifario, String descripcion) throws Exception {
        return administrarTablasFacadeLocal.modificaDistritoAmbitoTarifario(idProvincia, idDistrito, nuevoidAmbitoTarifario, idAmbitoTarifario, descripcion);
    }

    public void guardarParametro(TbParametros tbParametros) throws Exception {
        administrarTablasFacadeLocal.guardarParametro(tbParametros);
    }

    public void actualizarParametro(TbParametros tbParametros) throws Exception {
        administrarTablasFacadeLocal.actualizarParametro(tbParametros);
    }

    public void eliminarParametro(TbParametros tbParametros) throws Exception {
        administrarTablasFacadeLocal.eliminarParametro(tbParametros);
    }

    public TbParametros obtenerParametro(String id) {
        return administrarTablasFacadeLocal.obtenerParametro(id);
    }

    public List<TbParametros> obtenerListaParametros() {
        return administrarTablasFacadeLocal.obtenerListaParametros();
    }

    public List<TbParametros> buscarListaParametrosSistema(String idSistemaResponsable) throws Exception {
        List<TbParametros> listafiltradaParametrosSistema = null;
        List<TbParametros> lista = null;
        lista = administrarTablasFacadeLocal.obtenerListaParametros();
        if (lista != null) {
            listafiltradaParametrosSistema = new ArrayList(1);
            for (TbParametros temp : lista) {
                if (temp.getIdSistemaResponsableT().equals(idSistemaResponsable.trim())) {
                    listafiltradaParametrosSistema.add(temp);
                }
            }
        }
        return listafiltradaParametrosSistema;
    }

    public List<TO_Periodo> obtenerListaPeriodosTO() {
        return administrarTablasFacadeLocal.obtenerListaPeriodosTO();
    }

    public void guardarActualizarTbConcepto(TbConceptos tbConcepto, boolean esNuevo) throws RuntimeException {
        administrarTablasFacadeLocal.guardarActualizarTbConcepto(tbConcepto, esNuevo);
    }

    public void habilitarTbConcepto(Long idConcepto, boolean habilitar) throws RuntimeException {
        administrarTablasFacadeLocal.habilitarTbConcepto(idConcepto, habilitar);
    }

    public TbNota emitirNotaFacturacion(String serie, String codigo, String verificacion, List<DetalleServConc> listaDetalleServConcs, Long numSolicitud, BigDecimal montoOriginal, BigDecimal montoNuevo) throws ExceptionComercial, Exception {
        return administrarNotaFacadeLocal.emitirNotaFacturacion(serie, codigo, verificacion, listaDetalleServConcs, numSolicitud, montoOriginal, montoNuevo);
    }

    public TbNota emitirNotaColateral(String serie, String codigo, String verificacion, List<DetalleServConc> detalleServConcs, Long numSolicitud, BigDecimal montoOriginal, BigDecimal montoNuevo) throws ExceptionComercial, Exception {
        return administrarNotaFacadeLocal.emitirNotaColateral(serie, codigo, verificacion, detalleServConcs, numSolicitud, montoOriginal, montoNuevo);
    }

    public ReciboFacCol buscarReciboColateralDetalle_Nota(String serie, String codigo, String verificacion, Long numSolicitud) throws ExceptionComercial, RuntimeException {
        return administrarNotaFacadeLocal.buscarReciboColateralDetalle_Nota(serie, codigo, verificacion, numSolicitud);
    }

    public ReciboFacCol buscarReciboFacturacionDetalle_Nota(String serie, String codigo, String verificacion, Long numSolicitud) throws ExceptionComercial, RuntimeException {
        return administrarNotaFacadeLocal.buscarReciboFacturacionDetalle_Nota(serie, codigo, verificacion, numSolicitud);
    }

    public ReciboFacCol buscarReciboFacturacionDetalle_Negociacion(long idCorrRecFac) throws ExceptionComercial, RuntimeException {
        return administrarNotaFacadeLocal.buscarReciboFacturacionDetalle_Negociacion(idCorrRecFac);
    }

    public TbPeriodoEstadoDistrito buscarPeriodoEstado(int id_provincia, int id_distrito, int id_ciclo, int anio, int mes) throws Exception {
        return administrarTablasFacadeLocal.buscarPeriodoEstado(id_provincia, id_distrito, id_ciclo, anio, mes);
    }

    public String generarPreFacturacion(int anio, int mes, int id_provincia, int id_distrito, int id_ciclo, String usuario_responsable) throws Exception {
        return administrarReciboFacadeLocal.generarPreFacturacion(anio, mes, id_provincia, id_distrito, id_ciclo, usuario_responsable);
    }

    public int buscarCantidadSuministros_a_Facturar(int anio, int mes, int id_provincia, int id_distrito, int id_ciclo) throws Exception {
        return administrarReciboFacadeLocal.buscarCantidadSuministros_a_Facturar(anio, mes, id_provincia, id_distrito, id_ciclo);
    }

    public String eliminarPreFacturacion(int anio, int mes, int id_provincia, int id_distrito, int id_ciclo) throws Exception {
        return administrarReciboFacadeLocal.eliminarPreFacturacion(anio, mes, id_provincia, id_distrito, id_ciclo);
    }

    public String[] buscarEstadoComercialDistrito(int anio, int mes, int id_provincia, int id_distrito, int id_ciclo) throws Exception {
        return administrarReciboFacadeLocal.buscarEstadoComercialDistrito(anio, mes, id_provincia, id_distrito, id_ciclo);
    }

    public String[] buscarEstadoComercialDistritoParaPersonalizarMensajesRecibo(int anio, int mes, int id_provincia, int id_distrito, int id_ciclo) throws Exception {
        return administrarReciboFacadeLocal.buscarEstadoComercialDistritoParaPersonalizarMensajesRecibo(anio, mes, id_provincia, id_distrito, id_ciclo);
    }

    public List<fa_TableBeanBinding_Importes_PreFacturacion> buscarImportesPreFacturacion(int anio, int mes, Long num_inscripcion) {
        return administrarReciboFacadeLocal.buscarImportesPreFacturacion(anio, mes, num_inscripcion);
    }

    public List<AmbitoTarifarioCategoriaVolumenesAsignados_TO> buscarAmbitoTarifarioCategoriaVolumenesAsignadosPorProvinciaDistritoCategoria(int id_provincia, int id_distrito, int id_corr_categoria) throws RuntimeException {
        return administrarTablasFacadeLocal.buscarAmbitoTarifarioCategoriaVolumenesAsignadosPorProvinciaDistritoCategoria(id_provincia, id_distrito, id_corr_categoria);
    }

    public void registrarCategoria(TbCategoria tbCategoria) throws RuntimeException {
        administrarTablasFacadeLocal.registrarCategoria(tbCategoria);
    }

    public void actualizarCategoria(TbCategoria tbCategoria) throws RuntimeException {
        administrarTablasFacadeLocal.actualizarCategoria(tbCategoria);
    }

    public void registrarAmbitoTarifario(TbAmbitoTarifario tbAmbitoTarifario) throws RuntimeException {
        administrarTablasFacadeLocal.registrarAmbitoTarifario(tbAmbitoTarifario);
    }

    public void actualizarAmbitoTarifario(TbAmbitoTarifario tbAmbitoTarifario) throws RuntimeException {
        administrarTablasFacadeLocal.actualizarAmbitoTarifario(tbAmbitoTarifario);
    }

    public List<TO_AmbitoTarifarioTarifa> buscarAmbitoTarifarioTarifas(long idAmbitoTarifarioCategoria) throws RuntimeException {
        return administrarTablasFacadeLocal.buscarAmbitoTarifarioTarifas(idAmbitoTarifarioCategoria);
    }

    public List<TO_AmbitoTarifarioCategoriaVolumenesAsignados> buscarAmbitoTarifarioCategoriaVolumenesAsignados(long idAmbitoTarifarioCategoria) throws RuntimeException {
        return administrarTablasFacadeLocal.buscarAmbitoTarifarioCategoriaVolumenesAsignados(idAmbitoTarifarioCategoria);
    }

    public List<fa_TableBeanBinding_Recibo_Facturacion_Flag> buscarReciboFacturacionFlag(int anio, int mes, int id_provincia, int id_distrito, int id_ciclo) throws Exception {
        return administrarReciboFacadeLocal.buscarReciboFacturacionFlag(anio, mes, id_provincia, id_distrito, id_ciclo);
    }

    public void refacturar_importes(Long num_inscripcion, int anio, int mes, Integer consumoNuevo, Integer consumoAnterior, String motivoRefacturacion) throws Exception {
        administrarReciboFacadeLocal.refacturar_importes(num_inscripcion, anio, mes,consumoNuevo, consumoAnterior, motivoRefacturacion);
    }

    public String generar_nota_recibo_refacturado(Long num_inscripcion, int anio, int mes, int consumo_agua, int consumo_desague, BigDecimal consumo_area, String codUsuario, Long numSolicitud) throws Exception {
        return administrarReciboFacadeLocal.generar_nota_recibo_refacturado(num_inscripcion, anio, mes, consumo_agua, consumo_desague, consumo_area, codUsuario, numSolicitud);
    }

    public void actualizar_consumos_suministro(Long num_inscripcion, int anio, int mes, int consumo_agua, int consumo_desague, BigDecimal consumo_area) throws Exception {
        administrarReciboFacadeLocal.actualizar_consumos_suministro(num_inscripcion, anio, mes, consumo_agua, consumo_desague, consumo_area);
    }

    public String bajarRecibosFacturacionParaImpresion(int id_provincia, int id_distrito, int id_ciclo, int anio, int mes,int idSector) {
        return administrarReciboFacadeLocal.bajarRecibosFacturacionParaImpresion(id_provincia, id_distrito, id_ciclo, anio, mes, idSector);
    }

    public String bajarRecibosFacturacionParaImpresionBancos(int id_provincia, int id_distrito, int id_ciclo, int anio, int mes) {
        return administrarReciboFacadeLocal.bajarRecibosFacturacionParaImpresionBancos(id_provincia, id_distrito, id_ciclo, anio, mes);
    }

    public String generarFacturacion(int anio, int mes, int id_provincia, int id_distrito, int id_ciclo, String usuario_responsable, boolean dismimuirDuracionVolPromedioAsignadoSuministros) throws Exception {
        return administrarReciboFacadeLocal.generarFacturacion(anio, mes, id_provincia, id_distrito, id_ciclo, usuario_responsable, dismimuirDuracionVolPromedioAsignadoSuministros);
    }

    public String generarFacturacionDirecta(int anio, int mes, int id_provincia, int id_distrito, int id_ciclo, String usuario_responsable, boolean dismimuirDuracionVolPromedioAsignadoSuministros) throws Exception {
        return administrarReciboFacadeLocal.generarFacturacionDirecta(anio, mes, id_provincia, id_distrito, id_ciclo, usuario_responsable, dismimuirDuracionVolPromedioAsignadoSuministros);
    }

    public boolean generarCobroSaldoAFavor(int anio, int mes, int id_provincia, int id_distrito, int id_ciclo, String usuario_responsable) throws Exception {
        return administrarReciboFacadeLocal.generarCobroSaldoAFavor(anio, mes, id_provincia, id_distrito, id_ciclo, usuario_responsable);
    }

    public List<TbAsientosInterface> buscarConceptosAsientos(long idConcepto) throws Exception {
        return administrarTablasFacadeLocal.buscarConceptosAsientos(idConcepto);
    }

    public void guardarConceptosAsientos(List<TbAsientosInterface> listaTbAsientosInterface) throws Exception {
        administrarTablasFacadeLocal.guardarConceptosAsientos(listaTbAsientosInterface);
    }

    public String insertarAsientoContableRecibosFacturacionGenerados(int v_anio_facturacion, int v_mes_facturacion, int v_id_provincia, int v_id_distrito, int v_id_ciclo) throws Exception {
        return administrarReciboFacadeLocal.insertarAsientoContableRecibosFacturacionGenerados(v_anio_facturacion, v_mes_facturacion, v_id_provincia, v_id_distrito, v_id_ciclo);
    }

//    public TbDetalleUsuarioRol retornarDetalleUsuarioRol(String pk) {
//        return adminRolesDAOBeanLocal.retornarDetalleUsuarioRol(pk);
//    }
    /*
     public RecibosFacturacionCobradosPorBancosObservados LeerRecibosFacturacionCobradosPorBancos(SubirFicheroRecibosFacturacionCanceladosEnBancos subirFicheroRecibosFacturacionCanceladosEnBancos) throws Exception {
     return this.administrarReciboFacadeLocal.LeerRecibosFacturacionCobradosPorBancos(subirFicheroRecibosFacturacionCanceladosEnBancos);
     }
     */
    public TbReciboFacturacion obtenerReciboFacturacionByNumInscripcionPeriodo(long num_inscripcion, int anio, int mes) throws Exception {
        return administrarReciboFacadeLocal.obtenerReciboFacturacionByNumInscripcionPeriodo(num_inscripcion, anio, mes);
    }

    public TO_SuministroCargos buscarSuministroCargos(Long numInscripcion) throws Exception {
        return administrarTablasFacadeLocal.buscarSuministroCargos(numInscripcion);
    }
    
    public TO_SuministroCargos buscarSuministroCargosProximaFacturacion(Long numInscripcion) throws Exception {
        return administrarTablasFacadeLocal.buscarSuministroCargosProximaFacturacion(numInscripcion);
    }

    public List<TO_Cargo> buscarCargosSuministro(Long numInscripcion) throws Exception {
        return administrarTablasFacadeLocal.buscarCargosSuministro(numInscripcion);
    }

    public TbCargosSuministro buscarTbCargo(Long idCargo) throws Exception {
        return administrarTablasFacadeLocal.buscarTbCargo(idCargo);
    }

    public void eliminarCargo(Long idCargo, String observacion) throws Exception {
        administrarTablasFacadeLocal.eliminarCargo(idCargo, observacion);
    }

    public String generar_notas_recibo_facturacion_por_reclamo(Long numReclamo, Boolean clienteImpugna, String numRecibos, Boolean flagSinSeparacionDeuda) throws Exception {
        return administrarReciboFacadeLocal.generar_notas_recibo_facturacion_por_reclamo(numReclamo, clienteImpugna, numRecibos, flagSinSeparacionDeuda);
    }

    public String generar_notas_recibo_facturacion_por_recurso_reconsideracion(Long idRecursoReconsideracion, Boolean clienteImpugna, String numRecibos, Boolean flagSinSeparacionDeuda) throws Exception {
        return administrarReciboFacadeLocal.generar_notas_recibo_facturacion_por_recurso_reconsideracion(idRecursoReconsideracion, clienteImpugna, numRecibos, flagSinSeparacionDeuda);
    }

    public String generar_notas_recibo_facturacion_por_solicitud_aplicacion(Long numSolicitudAplicacion, String numRecibos, Boolean flagSinSeparacionDeuda) throws Exception {
        return administrarReciboFacadeLocal.generar_notas_recibo_facturacion_por_solicitud_aplicacion(numSolicitudAplicacion, numRecibos, flagSinSeparacionDeuda);
    }
    
    public String generar_notas_recibo_facturacion_por_queja(Long numQueja, String numRecibos, Boolean flagSinSeparacionDeuda) throws Exception {
        return administrarReciboFacadeLocal.generar_notas_recibo_facturacion_por_queja(numQueja, numRecibos, flagSinSeparacionDeuda);
    }


    public List<TO_AmbitoTarifarioTarifa> buscarAmbitoTarifarioTarifaPorLocalidadCategoria(int idProvincia, int idDistrito, int idCategoria) throws RuntimeException {
        return administrarTablasFacadeLocal.buscarAmbitoTarifarioTarifaPorLocalidadCategoria(idProvincia, idDistrito, idCategoria);
    }

    public ImporteGeneradosConsumoCategoria calcularImporteConsumoByProvinciaDistritoCategoria(int consumo, int idProvincia, int idDistrito, int idCategoria) throws Exception {
        return administrarTablasFacadeLocal.calcularImporteConsumoByProvinciaDistritoCategoria(consumo, idProvincia, idDistrito, idCategoria);
    }

    public List<ImporteGeneradosSuministro> calcularImporteConsumoSuministro(int consumo, long num_inscripcion) throws Exception {
        return administrarTablasFacadeLocal.calcularImporteConsumoSuministro(consumo, num_inscripcion);
    }

    public List<TablaBeanBinding_Conceptos> obtenerConceptosNoTienenAsientoInterface(int idMomento) {
        return administrarReciboFacadeLocal.obtenerConceptosNoTienenAsientoInterface(idMomento);
    }

    public boolean verificarFacturacionGenerada(int idProvincia, int idDistrito, int idCiclo, int idPeriodoAnio, int idPeriodoMes) throws Exception {
        return administrarReciboFacadeLocal.verificarFacturacionGenerada(idProvincia, idDistrito, idCiclo, idPeriodoAnio, idPeriodoMes);
    }

    public TbPeriodo obtenerPeriodo(int anio, int mes) throws Exception {
        return administrarTablasFacadeLocal.obtenerPeriodo(anio, mes);
    }

    public String bajarRecibosFacturacionPeriodoSuministrosParaImpresion(int anio, int mes, List<Long> suministros) throws Exception {
        return administrarReciboFacadeLocal.bajarRecibosFacturacionPeriodoSuministrosParaImpresion(anio, mes, suministros);
    }
    
    public TO_Respuesta obtenerListaServicios(){
        return administrarTablasFacadeLocal.obtenerListaServicios();
    }
    
    public TO_Cargo buscarCargoByServicio(Integer numServicio){
        return administrarTablasFacadeLocal.buscarCargoByServicio(numServicio);
    }
    
    public Boolean guardarSuministroCargos(Long suministro,String cargos){
        return administrarTablasFacadeLocal.guardarSuministroCargos(suministro,cargos);
    }
    
    public boolean suministroTieneDesagueIndustrialFacturado(int anio, int mes, Long numInscripcion) throws Exception{
        return administrarReciboFacadeLocal.suministroTieneDesagueIndustrialFacturado(anio, mes, numInscripcion);
    }
    
    public void registrarTbImpresionDuplicadoRecibo(TbImpresionDuplicadosRecibos tbImpresionDuplicadosRecibos) throws Exception{
        administrarReciboFacadeLocal.registrarTbImpresionDuplicadoRecibo(tbImpresionDuplicadosRecibos);
    }
    
    public String generarFacturacionSuministroEspecifico(int anio, int mes, long numSuministro, String usuario_responsable) throws Exception{
        return this.administrarReciboFacadeLocal.generarFacturacionSuministroEspecifico(anio, mes, numSuministro, usuario_responsable);
    }
    
    public TO_InfoImprimirReciboFacturacion bajarRecibosFacturacionPeriodoSuministroParaImpresionEspecial(int anio, int mes, Long suministro) throws Exception{
        return this.administrarReciboFacadeLocal.bajarRecibosFacturacionPeriodoSuministroParaImpresionEspecial(anio, mes, suministro);
    }
    
    public String enviarPeticionQR(Integer mes, Integer anio, String fechaEmision, Integer cantidad) throws Exception {
        return administrarTablasFacadeLocal.enviarPeticionQR(mes, anio, fechaEmision, cantidad);
    }
    
    public Boolean actualizarAfiliacionesPagoProgramado() throws Exception {
        return administrarTablasFacadeLocal.actualizarAfiliacionesPagoProgramado();
    }
    
    public Boolean creacionCargosPagoProgramado() throws Exception {
        return administrarTablasFacadeLocal.creacionCargosPagoProgramado();
    }
    
    public String procesarRespuestaQR(String idProceso) throws Exception {
        return administrarTablasFacadeLocal.procesarRespuestaQR(idProceso);
    }
    
    public TO_Informacion_Suministro obtenerTO_Informacion_Suministro(Long numSuministro) throws Exception {
        return administrarReciboFacadeLocal.obtenerTO_Informacion_Suministro(numSuministro);
    }
    
    public Table_Lecturas_Telemetria_Suministro obtenerTableLecturasTelemetriaSuministro(Long numSuministro, Date fecha_inicio, Date fecha_final, String variable, String unidad_medida) throws Exception{
        return administrarReciboFacadeLocal.obtenerTableLecturasTelemetriaSuministro(numSuministro, fecha_inicio, fecha_final, variable, unidad_medida);
    }
    
    public ResponseAfiliaciacionVisanet afiliarConTokenPagoProgramado() throws Exception {
        return administrarTablasFacadeLocal.afiliarConTokenPagoProgramado();
    }
    
    public String obtenerLibreriaJSVisa() throws Exception {
        return administrarTablasFacadeLocal.obtenerLibreriaJSVisa();
    }
    
    public TbPeriodoEstadoDistritoSimuladorFacturacion buscarPeriodoEstadoDistritoSimuladorFacturacion(int anio, int mes, int id_provincia, int id_distrito) throws Exception{
        return administrarTablasFacadeLocal.buscarPeriodoEstadoDistritoSimuladorFacturacion(anio, mes, id_provincia, id_distrito);
    }
    
    public String generarSimulacionFacturacion(int anio, int mes, int id_provincia, int id_distrito) throws Exception{
        return this.administrarReciboFacadeLocal.generarSimulacionFacturacion(anio, mes, id_provincia, id_distrito);
    }
    
    public TbAfiliadoPagoProgramadoVisanet registrarPedidoAfiliadoPagoProgramado(String idTipoDocumento, String idDocumento, String nombre, String apellidoPaterno, String apellidoMaterno, String celular, String email, Long numInscripcion, String diaPago, BigDecimal montoMaximo) throws Exception {
        return this.administrarReciboFacadeLocal.registrarPedidoAfiliadoPagoProgramado(idTipoDocumento, idDocumento, nombre, apellidoPaterno, apellidoMaterno, celular, email, numInscripcion, diaPago, montoMaximo);
    }
    
    public TbAfiliadoPagoProgramadoVisanet registrarAfiliadoPagoProgramado(Long idPedido, String token, String numTarjeta, Integer mesVencimiento, Integer anioVencimiento) throws Exception {
        return this.administrarReciboFacadeLocal.registrarAfiliadoPagoProgramado(idPedido, token, numTarjeta, mesVencimiento, anioVencimiento);
    }
    
    public String registrarSolicitudAfiliacionReciboDigital(DatosSuministroReciboDigital datosSuministroReciboDigital) throws Exception{
        return this.administrarTablasFacadeLocal.registrarSolicitudAfiliacionReciboDigital(datosSuministroReciboDigital);
    }
    
    public void afiliarClienteAReciboDigital(String tokenParaAfiliacion) throws Exception{
        this.administrarTablasFacadeLocal.afiliarClienteAReciboDigital(tokenParaAfiliacion);
    }
    
    public TbSuministrosReciboDigital buscarTbSuministroReciboDigitalParaDesafiliar(Long numInscripcion) throws Exception{
        return this.administrarTablasFacadeLocal.buscarTbSuministroReciboDigitalParaDesafiliar(numInscripcion);
    }
    
    public void desafiliarClienteAReciboDigital(String tokenParaDesafiliacion) throws Exception{
        this.administrarTablasFacadeLocal.desafiliarClienteAReciboDigital(tokenParaDesafiliacion);
    }
    
    public String envioMasivoReciboDigitalACorreosElectronicosDeClientes(Integer tipoEleccion) throws Exception {
        return this.administrarReciboFacadeLocal.envioMasivoReciboDigitalACorreosElectronicosDeClientes(tipoEleccion);
    }
    
    public String liberarReciboProrrateo(List<TO_ReciboFacturacion> listaRecibosConNota) throws Exception {
        return this.administrarReciboFacadeLocal.liberarReciboProrrateo( listaRecibosConNota);
    }
    
    public String obtenerTokenNotificacionSMS(String numeroTelefono) throws Exception{
        return this.administrarReciboFacadeLocal.obtenerTokenNotificacionSMS(numeroTelefono);
    }
    
    public void registarOrUpdateParametroNotificacionSMS(String numeroTelefono, String tokenScm) throws Exception{
        this.administrarReciboFacadeLocal.registarOrUpdateParametroNotificacionSMS(numeroTelefono, tokenScm);
    }
    
    public List<SuministroParaEnvioReciboPorSMS> obtenerSuministrosParaEnvioReciboPorSMS() throws Exception {
        return this.administrarReciboFacadeLocal.obtenerSuministrosParaEnvioReciboPorSMS();
    }
    
    public void registrarEnvioReciboFacturacionPorSMS(Long idCorRecFac, String numeroCelular) throws Exception {
        this.administrarReciboFacadeLocal.registrarEnvioReciboFacturacionPorSMS(idCorRecFac, numeroCelular);
    }
    
    public List<SuministroParaEnvioReciboPorSMS> obtenerSuministroParaEnvioReciboPorSMS(Long numSuministro) throws Exception {
        return this.administrarReciboFacadeLocal.obtenerSuministroParaEnvioReciboPorSMS(numSuministro);
    }
    
    public String generarNotaCreditoPorNotaDebitoProrrateo(Long num_inscripcion, int anio, int mes, int consumo_agua, int consumo_desague, BigDecimal consumo_area, String codUsuario, Long numSolicitud) throws Exception {
        return administrarReciboFacadeLocal.generarNotaCreditoPorNotaDebitoProrrateo(num_inscripcion, anio, mes, consumo_agua, consumo_desague, consumo_area, codUsuario, numSolicitud);
    }
    
    public NotaCobranza buscarNotaCobranzaParaDevolucion(String serie, String codigo, String verificacion, Long numSolicitud) throws ExceptionComercial, RuntimeException {
        return administrarNotaFacadeLocal.buscarNotaCobranzaParaDevolucion(serie, codigo, verificacion, numSolicitud);
    }
    
    public String generarDevolucionNotaCobranza(String numNotaCobranza) throws Exception {
        return this.administrarReciboFacadeLocal.generarDevolucionNotaCobranza(numNotaCobranza );
    }
    
    public void registrarEntregaReciboDeFacturacion(String numeroRecibo, String longitud, String latitud, String dniUsuarioRegistro) throws Exception {
        this.administrarReciboFacadeLocal.registrarEntregaReciboDeFacturacion(numeroRecibo, longitud, latitud, dniUsuarioRegistro);
    }
    
    public List<Desabastecimientos> verificarSuministrosParaDesabastecimientos(int idPeriodoMes, int idPeriodoAnio, int idProvincia, MultipartFile archivo) throws Exception {        
        return this.administrarTablasFacadeLocal.verificarSuministrosParaDesabastecimientos(idPeriodoMes, idPeriodoAnio, idProvincia, archivo);
    }
    
    public List<Desabastecimientos> verificarSuministrosParaDesabastecimientos2(int idPeriodoMes, int idPeriodoAnio, int idProvincia, MultipartFile archivo) throws Exception {        
        return this.administrarTablasFacadeLocal.verificarSuministrosParaDesabastecimientos2(idPeriodoMes, idPeriodoAnio, idProvincia, archivo);
    }  

    public List<Desabastecimientos> cargarDesabastecimientos(int idPeriodoMes, int idPeriodoAnio, int idProvincia, MultipartFile archivo) throws Exception {
        return this.administrarTablasFacadeLocal.cargarDesabastecimientos(idPeriodoMes, idPeriodoAnio, idProvincia, archivo);
    }
    
    public List<Desabastecimientos> cargarDesabastecimientos3(int idPeriodoMes, int idPeriodoAnio, int idProvincia, MultipartFile archivo) throws Exception {
        return this.administrarTablasFacadeLocal.cargarDesabastecimientos3(idPeriodoMes, idPeriodoAnio, idProvincia, archivo);
    }
    
    public Object[] cargarDesabastecimientos2(int idPeriodoMes, int idPeriodoAnio, int idProvincia, MultipartFile archivo) throws Exception {
        return this.administrarTablasFacadeLocal.cargarDesabastecimientos2(idPeriodoMes, idPeriodoAnio, idProvincia, archivo);
    }
    
    public Object[] cargarDesabastecimientos4(int idPeriodoMes, int idPeriodoAnio, int idProvincia, MultipartFile archivo) throws Exception {
        return this.administrarTablasFacadeLocal.cargarDesabastecimientos4(idPeriodoMes, idPeriodoAnio, idProvincia, archivo);
    }
    
    public void eliminarDesabastecimientos(int idPeriodoMes, int idPeriodoAnio, int idProvincia) throws Exception {
        this.administrarTablasFacadeLocal.eliminarDesabastecimientos(idPeriodoMes, idPeriodoAnio, idProvincia);
    }
    
    public void verificarDesabastecimientos(int idPeriodoMes, int idPeriodoAnio, int idProvincia) throws Exception {
        this.administrarTablasFacadeLocal.verificarDesabastecimientos(idPeriodoMes, idPeriodoAnio, idProvincia);
    }
    
    public InfoSuministroReciboDigital buscarTbSuministroParaDesafiliarReciboDigital(Long numInscripcion) throws Exception {
        return this.administrarTablasFacadeLocal.buscarTbSuministroParaDesafiliarReciboDigital(numInscripcion);
    }
    
    public void desafiliarClienteAReciboDigital(Long idSuministroReciboDigital, String tokenParaDesafiliacion, String motivoDesafiliacion) throws Exception {
        this.administrarTablasFacadeLocal.desafiliarClienteAReciboDigital(idSuministroReciboDigital, tokenParaDesafiliacion, motivoDesafiliacion);
    }
    
    public TO_SuministroHeader buscarTbSuministroParaAfiliarReciboDigital(Long numInscripcion) throws Exception {
        return this.administrarTablasFacadeLocal.buscarTbSuministroParaAfiliarReciboDigital(numInscripcion);
    }
    
    public void registrarAfiliacionSuministroReciboDigital(DatosSuministroReciboDigital datosSuministroReciboDigital) throws Exception {
        this.administrarTablasFacadeLocal.registrarAfiliacionSuministroReciboDigital(datosSuministroReciboDigital);
    }
}
