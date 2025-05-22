/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package facturacion.facade;

import comercial.entity.TbAfiliadoPagoProgramadoVisanet;
import comercial.entity.TbImpresionDuplicadosRecibos;
import comercial.entity.TbReciboFacturacion;
import facturacion.bussiness.AdministrarReciboBusinessLocal;
import java.math.BigDecimal;
import java.util.Date;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import pojo.SuministroParaEnvioReciboPorSMS;
import pojo.TablaBeanBinding_Conceptos;
import pojo.Table_Lecturas_Telemetria_Suministro;
import pojo.fa_TableBeanBinding_Importes_PreFacturacion;
import pojo.fa_TableBeanBinding_Recibo_Facturacion_Flag;
import to.TO_InfoImprimirReciboFacturacion;
import to.TO_Informacion_Suministro;
import to.TO_ReciboFacturacion;

/**
 *
 * @author pablojesus
 */
public class AdministrarReciboFacade implements AdministrarReciboFacadeLocal {

    @Autowired
    private AdministrarReciboBusinessLocal administrarReciboBusinessLocal;

    @Override
    public String generarPreFacturacion(int anio, int mes, int id_provincia, int id_distrito, int id_ciclo, String usuario_responsable) throws Exception {
        return administrarReciboBusinessLocal.generarPreFacturacion(anio, mes, id_provincia, id_distrito, id_ciclo, usuario_responsable);
    }

    @Override
    public int buscarCantidadSuministros_a_Facturar(int anio, int mes, int id_provincia, int id_distrito, int id_ciclo) throws Exception {
        return administrarReciboBusinessLocal.buscarCantidadSuministros_a_Facturar(anio, mes, id_provincia, id_distrito, id_ciclo);
    }

    @Override
    public String eliminarPreFacturacion(int anio, int mes, int id_provincia, int id_distrito, int id_ciclo) throws Exception {
        return administrarReciboBusinessLocal.eliminarPreFacturacion(anio, mes, id_provincia, id_distrito, id_ciclo);
    }

    @Override
    public String[] buscarEstadoComercialDistrito(int anio, int mes, int id_provincia, int id_distrito, int id_ciclo) throws Exception {
        return administrarReciboBusinessLocal.buscarEstadoComercialDistrito(anio, mes, id_provincia, id_distrito, id_ciclo);
    }

    @Override
    public String[] buscarEstadoComercialDistritoParaPersonalizarMensajesRecibo(int anio, int mes, int id_provincia, int id_distrito, int id_ciclo) throws Exception {
        return administrarReciboBusinessLocal.buscarEstadoComercialDistritoParaPersonalizarMensajesRecibo(anio, mes, id_provincia, id_distrito, id_ciclo);
    }

    @Override
    public List<fa_TableBeanBinding_Importes_PreFacturacion> buscarImportesPreFacturacion(int anio, int mes, Long num_inscripcion) {
        return administrarReciboBusinessLocal.buscarImportesPreFacturacion(anio, mes, num_inscripcion);
    }

    @Override
    public List<fa_TableBeanBinding_Recibo_Facturacion_Flag> buscarReciboFacturacionFlag(int anio, int mes, int id_provincia, int id_distrito, int id_ciclo) throws Exception {
        return administrarReciboBusinessLocal.buscarReciboFacturacionFlag(anio, mes, id_provincia, id_distrito, id_ciclo);
    }

    @Override
    public void refacturar_importes(Long num_inscripcion, int anio, int mes,Integer consumoNuevo, Integer consumoAnterior, String motivoRefacturacion) throws Exception {
        administrarReciboBusinessLocal.refacturar_importes(num_inscripcion, anio, mes,consumoNuevo, consumoAnterior, motivoRefacturacion);
    }

    @Override
    public String generar_nota_recibo_refacturado(Long num_inscripcion, int anio, int mes, int consumo_agua, int consumo_desague, BigDecimal consumo_area, String codUsuario, Long numSolicitud) throws Exception {
        return administrarReciboBusinessLocal.generar_nota_recibo_refacturado(num_inscripcion, anio, mes, consumo_agua, consumo_desague, consumo_area, codUsuario, numSolicitud);
    }

    @Override
    public void actualizar_consumos_suministro(Long num_inscripcion, int anio, int mes, int consumo_agua, int consumo_desague, BigDecimal consumo_area) throws Exception {
        administrarReciboBusinessLocal.actualizar_consumos_suministro(num_inscripcion, anio, mes, consumo_agua, consumo_desague, consumo_area);
    }

    @Override
    public String bajarRecibosFacturacionParaImpresion(int id_provincia, int id_distrito, int id_ciclo, int anio, int mes,int idSector) {
        return administrarReciboBusinessLocal.bajarRecibosFacturacionParaImpresion(id_provincia, id_distrito, id_ciclo, anio, mes, idSector);
    }

    @Override
    public String bajarRecibosFacturacionParaImpresionBancos(int id_provincia, int id_distrito, int id_ciclo, int anio, int mes) {
        return administrarReciboBusinessLocal.bajarRecibosFacturacionParaImpresionBancos(id_provincia, id_distrito, id_ciclo, anio, mes);
    }

    @Override
    public String generarFacturacion(int anio, int mes, int id_provincia, int id_distrito, int id_ciclo, String usuario_responsable, boolean dismimuirDuracionVolPromedioAsignadoSuministros) throws Exception {
        return administrarReciboBusinessLocal.generarFacturacion(anio, mes, id_provincia, id_distrito, id_ciclo, usuario_responsable, dismimuirDuracionVolPromedioAsignadoSuministros);
    }

    @Override
    public String generarFacturacionDirecta(int anio, int mes, int id_provincia, int id_distrito, int id_ciclo, String usuario_responsable, boolean dismimuirDuracionVolPromedioAsignadoSuministros) throws Exception {
        return administrarReciboBusinessLocal.generarFacturacionDirecta(anio, mes, id_provincia, id_distrito, id_ciclo, usuario_responsable, dismimuirDuracionVolPromedioAsignadoSuministros);
    }

    @Override
    public boolean generarCobroSaldoAFavor(int anio, int mes, int id_provincia, int id_distrito, int id_ciclo, String usuario_responsable) throws Exception {
        return administrarReciboBusinessLocal.generarCobroSaldoAFavor(anio, mes, id_provincia, id_distrito, id_ciclo, usuario_responsable);
    }

    @Override
    public String insertarAsientoContableRecibosFacturacionGenerados(int v_anio_facturacion, int v_mes_facturacion, int v_id_provincia, int v_id_distrito, int v_id_ciclo) throws Exception {
        return administrarReciboBusinessLocal.insertarAsientoContableRecibosFacturacionGenerados(v_anio_facturacion, v_mes_facturacion, v_id_provincia, v_id_distrito, v_id_ciclo);
    }
    /*
     @Override
     public RecibosFacturacionCobradosPorBancosObservados LeerRecibosFacturacionCobradosPorBancos(SubirFicheroRecibosFacturacionCanceladosEnBancos subirFicheroRecibosFacturacionCanceladosEnBancos) throws Exception {
     return administrarReciboBusinessLocal.LeerRecibosFacturacionCobradosPorBancos(subirFicheroRecibosFacturacionCanceladosEnBancos);
     }
     */

    @Override
    public TbReciboFacturacion obtenerReciboFacturacionByNumInscripcionPeriodo(long num_inscripcion, int anio, int mes) throws Exception {
        return administrarReciboBusinessLocal.obtenerReciboFacturacionByNumInscripcionPeriodo(num_inscripcion, anio, mes);
    }

    @Override
    public String generar_notas_recibo_facturacion_por_reclamo(Long numReclamo, Boolean clienteImpugna, String numRecibos, Boolean flagSinSeparacionDeuda) throws Exception {
        return administrarReciboBusinessLocal.generar_notas_recibo_facturacion_por_reclamo(numReclamo, clienteImpugna, numRecibos, flagSinSeparacionDeuda);
    }

    @Override
    public String generar_notas_recibo_facturacion_por_recurso_reconsideracion(Long idRecursoReconsideracion, Boolean clienteImpugna, String numRecibos, Boolean flagSinSeparacionDeuda) throws Exception {
        return administrarReciboBusinessLocal.generar_notas_recibo_facturacion_por_recurso_reconsideracion(idRecursoReconsideracion, clienteImpugna, numRecibos, flagSinSeparacionDeuda);
    }

    @Override
    public String generar_notas_recibo_facturacion_por_solicitud_aplicacion(Long numSolicitudAplicacion, String numRecibos, Boolean flagSinSeparacionDeuda) throws Exception {
        return administrarReciboBusinessLocal.generar_notas_recibo_facturacion_por_solicitud_aplicacion(numSolicitudAplicacion, numRecibos, flagSinSeparacionDeuda);
    }
    
    @Override
    public String generar_notas_recibo_facturacion_por_queja(Long numQueja, String numRecibos, Boolean flagSinSeparacionDeuda) throws Exception {
        return administrarReciboBusinessLocal.generar_notas_recibo_facturacion_por_queja(numQueja, numRecibos, flagSinSeparacionDeuda);
    }

    @Override
    public List<TablaBeanBinding_Conceptos> obtenerConceptosNoTienenAsientoInterface(int idMomento) {
        return administrarReciboBusinessLocal.obtenerConceptosNoTienenAsientoInterface(idMomento);
    }

    @Override
    public boolean verificarFacturacionGenerada(int idProvincia, int idDistrito, int idCiclo, int idPeriodoAnio, int idPeriodoMes) throws Exception {
        return administrarReciboBusinessLocal.verificarFacturacionGenerada(idProvincia, idDistrito, idCiclo, idPeriodoAnio, idPeriodoMes);
    }

    @Override
    public String bajarRecibosFacturacionPeriodoSuministrosParaImpresion(int anio, int mes, List<Long> suministros) throws Exception {
        return administrarReciboBusinessLocal.bajarRecibosFacturacionPeriodoSuministrosParaImpresion(anio, mes, suministros);
    }
    
    @Override
    public boolean suministroTieneDesagueIndustrialFacturado(int anio, int mes, Long numInscripcion) throws Exception{
        return administrarReciboBusinessLocal.suministroTieneDesagueIndustrialFacturado(anio, mes, numInscripcion);
    }
    
    @Override
    public void registrarTbImpresionDuplicadoRecibo(TbImpresionDuplicadosRecibos tbImpresionDuplicadosRecibos) throws Exception{
        administrarReciboBusinessLocal.registrarTbImpresionDuplicadoRecibo(tbImpresionDuplicadosRecibos);
    }
    
    @Override
    public String generarFacturacionSuministroEspecifico(int anio, int mes, long numSuministro, String usuario_responsable) throws Exception{
        return this.administrarReciboBusinessLocal.generarFacturacionSuministroEspecifico(anio, mes, numSuministro, usuario_responsable);
    }
    
    @Override
    public TO_InfoImprimirReciboFacturacion bajarRecibosFacturacionPeriodoSuministroParaImpresionEspecial(int anio, int mes, Long suministro) throws Exception{
        return this.administrarReciboBusinessLocal.bajarRecibosFacturacionPeriodoSuministroParaImpresionEspecial(anio, mes, suministro);
    }
    
    @Override
    public TO_Informacion_Suministro obtenerTO_Informacion_Suministro(Long numSuministro) throws Exception {
        return this.administrarReciboBusinessLocal.obtenerTO_Informacion_Suministro(numSuministro);
    }
    
    @Override
    public Table_Lecturas_Telemetria_Suministro obtenerTableLecturasTelemetriaSuministro(Long numSuministro, Date fecha_inicio, Date fecha_final, String variable, String unidad_medida) throws Exception{
        return this.administrarReciboBusinessLocal.obtenerTableLecturasTelemetriaSuministro(numSuministro, fecha_inicio, fecha_final, variable, unidad_medida);
    }
    
    @Override
    public String generarSimulacionFacturacion(int anio, int mes, int id_provincia, int id_distrito) throws Exception {
        return this.administrarReciboBusinessLocal.generarSimulacionFacturacion(anio, mes, id_provincia, id_distrito);
    }
    
    @Override
    public TbAfiliadoPagoProgramadoVisanet registrarPedidoAfiliadoPagoProgramado(String idTipoDocumento, String idDocumento, String nombre, String apellidoPaterno, String apellidoMaterno, String celular, String email, Long numInscripcion, String diaPago, BigDecimal montoMaximo) throws Exception {
        return this.administrarReciboBusinessLocal.registrarPedidoAfiliadoPagoProgramado(idTipoDocumento, idDocumento, nombre, apellidoPaterno, apellidoMaterno, celular, email, numInscripcion, diaPago, montoMaximo);
    }

    @Override
    public TbAfiliadoPagoProgramadoVisanet registrarAfiliadoPagoProgramado(Long idPedido, String token, String numTarjeta, Integer mesVencimiento, Integer anioVencimiento) throws Exception {
        return this.administrarReciboBusinessLocal.registrarAfiliadoPagoProgramado(idPedido, token, numTarjeta, mesVencimiento, anioVencimiento);
    }
    
    @Override
    public String envioMasivoReciboDigitalACorreosElectronicosDeClientes(Integer tipoEleccion) throws Exception {
        return this.administrarReciboBusinessLocal.envioMasivoReciboDigitalACorreosElectronicosDeClientes(tipoEleccion);
    }
    
    @Override
    public String liberarReciboProrrateo(List<TO_ReciboFacturacion> listaRecibosConNota) throws Exception {
        return this.administrarReciboBusinessLocal.liberarReciboProrrateo(listaRecibosConNota);
    }
    
    @Override
    public String obtenerTokenNotificacionSMS(String numeroTelefono) throws Exception{
        return this.administrarReciboBusinessLocal.obtenerTokenNotificacionSMS(numeroTelefono);
    }
    
    @Override
    public void registarOrUpdateParametroNotificacionSMS(String numeroTelefono, String tokenScm) throws Exception{
        this.administrarReciboBusinessLocal.registarOrUpdateParametroNotificacionSMS(numeroTelefono, tokenScm);
    }
    
    @Override
    public List<SuministroParaEnvioReciboPorSMS> obtenerSuministrosParaEnvioReciboPorSMS() throws Exception {
        return this.administrarReciboBusinessLocal.obtenerSuministrosParaEnvioReciboPorSMS();
    }
    
    @Override
    public void registrarEnvioReciboFacturacionPorSMS(Long idCorRecFac, String numeroCelular) throws Exception {
        this.administrarReciboBusinessLocal.registrarEnvioReciboFacturacionPorSMS(idCorRecFac, numeroCelular);
    }
    
    @Override
    public List<SuministroParaEnvioReciboPorSMS> obtenerSuministroParaEnvioReciboPorSMS(Long numSuministro) throws Exception{
        return this.administrarReciboBusinessLocal.obtenerSuministroParaEnvioReciboPorSMS(numSuministro);
    }
    
    @Override
    public String generarNotaCreditoPorNotaDebitoProrrateo(Long num_inscripcion, int anio, int mes, int consumo_agua, int consumo_desague, BigDecimal consumo_area, String codUsuario, Long numSolicitud) throws Exception {
        return administrarReciboBusinessLocal.generarNotaCreditoPorNotaDebitoProrrateo(num_inscripcion, anio, mes, consumo_agua, consumo_desague, consumo_area, codUsuario, numSolicitud);
    }
    
    @Override
    public String generarDevolucionNotaCobranza(String numNotaCobranza) throws Exception {
        return this.administrarReciboBusinessLocal.generarDevolucionNotaCobranza(numNotaCobranza);
    }
    
    @Override
    public void registrarEntregaReciboDeFacturacion(String numeroRecibo, String longitud, String latitud, String dniUsuarioRegistro) throws Exception {
        this.administrarReciboBusinessLocal.registrarEntregaReciboDeFacturacion(numeroRecibo, longitud, latitud, dniUsuarioRegistro);
    }
}
