/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package facturacion.bussiness;

import comercial.entity.TbAfiliadoPagoProgramadoVisanet;
import comercial.entity.TbCliente;
import comercial.entity.TbCuentaCorrienteDetalle;
import comercial.entity.TbImpresionDuplicadosRecibos;
import comercial.entity.TbNotaCobranza;
import comercial.entity.TbRecaudacionDiaria;
import comercial.entity.TbReciboFacturacion;
import comercial.entity.TbSuministro;
import comercial.entity.TbSupervisor;
import comercial.helper.Parametro;
import java.math.BigDecimal;
import java.util.Date;
import java.util.List;
import org.hibernate.Session;
import pojo.NotaCobranza;
import pojo.PagoRecibo;
import pojo.SuministroParaEnvioReciboPorSMS;
import pojo.SuministroRecibosPendientes;
import pojo.entity.TablaBeanBinding_Conceptos;
import pojo.entity.Table_Lecturas_Telemetria_Suministro;
import pojo.entity.fa_TableBeanBinding_Importes_PreFacturacion;
import pojo.entity.fa_TableBeanBinding_Recibo_Facturacion_Flag;
import to.TO_DetallePagoDoble;
import to.TO_InfoImprimirReciboFacturacion;
import to.TO_Informacion_Suministro;
import to.TO_PagoReciboEntidadFinanciera;
import to.TO_ReciboFacturacion;
import to.TO_ReciboPagado;
import to.TO_SuministroHeader;

/**
 *
 * @author jacosta
 */
public interface AdministrarReciboBusinessLocal {

    public void actualizarReciboFacturacion(TbReciboFacturacion tbReciboFacturacion) throws Exception;

    public String actualizarMensajesReciboFacturacionMasivoCodCatastral(int idProvincia, int idDistrito, int idSector, int idManzana, int lote, int sublote, String msjBasico, String msjAviso, String msjEspecial, String msjDirigido, int idPeriodoAnio, int idPeriodoMes, int idCiclo) throws Exception;

    public String actualizarMensajesReciboFacturacionMasivoRangoCodCatastral(int idProvincia_o, int idDistrito_o, int idSector_o, int idManzana_o, int lote_o, int sublote_o, int lote_f, int sublote_f, String msjBasico, String msjAviso, String msjEspecial, String msjDirigido, int idPeriodoAnio, int idPeriodoMes, int idCiclo) throws Exception;

    public String generarPreFacturacion(int anio, int mes, int id_provincia, int id_distrito, int id_ciclo, String usuario_responsable) throws Exception;

    public int buscarCantidadSuministros_a_Facturar(int anio, int mes, int id_provincia, int id_distrito, int id_ciclo) throws Exception;

    public String eliminarPreFacturacion(int anio, int mes, int id_provincia, int id_distrito, int id_ciclo) throws Exception;

    public String[] buscarEstadoComercialDistrito(int anio, int mes, int id_provincia, int id_distrito, int id_ciclo) throws Exception;

    public String[] buscarEstadoComercialDistritoParaPersonalizarMensajesRecibo(int anio, int mes, int id_provincia, int id_distrito, int id_ciclo) throws Exception;

    public List<fa_TableBeanBinding_Importes_PreFacturacion> buscarImportesPreFacturacion(int id_provincia, int id_distrito, Long num_inscripcion);

    public List<fa_TableBeanBinding_Recibo_Facturacion_Flag> buscarReciboFacturacionFlag(int anio, int mes, int id_provincia, int id_distrito, int id_ciclo) throws Exception;

    public void refacturar_importes(Long num_inscripcion, int anio, int mes, Integer consumoNuevo, Integer consumoAnterior, String motivoRefacturacion) throws Exception;

    public void actualizar_consumos_suministro(Long num_inscripcion, int anio, int mes, int consumo_agua, int consumo_desague, BigDecimal consumo_area) throws Exception;

    public String bajarRecibosFacturacionParaImpresion(int id_provincia, int id_distrito, int id_ciclo, int anio, int mes,int idSector);

    public String bajarRecibosFacturacionParaImpresionBancos(int id_provincia, int id_distrito, int id_ciclo, int anio, int mes);

    public String generarFacturacion(int anio, int mes, int id_provincia, int id_distrito, int id_ciclo, String usuario_responsable, boolean dismimuirDuracionVolPromedioAsignadoSuministros) throws Exception;

    public String generarFacturacionDirecta(int anio, int mes, int id_provincia, int id_distrito, int id_ciclo, String usuario_responsable, boolean dismimuirDuracionVolPromedioAsignadoSuministros) throws Exception;

    public boolean generarCobroSaldoAFavor(int anio, int mes, int id_provincia, int id_distrito, int id_ciclo, String usuario_responsable) throws Exception;

    public String actualizarMensajesReciboFacturacionMasivoZona(int idProvincia, int idDistrito, String msjBasico, String msjAviso, String msjEspecial, String msjDirigido, int idPeriodoAnio, int idPeriodoMes, int numZona, int idCiclo) throws Exception;

    public String insertarAsientoContableRecibosFacturacionGenerados(int v_anio_facturacion, int v_mes_facturacion, int v_id_provincia, int v_id_distrito, int v_id_ciclo) throws Exception;

//    public RecibosFacturacionCobradosPorBancosObservados LeerRecibosFacturacionCobradosPorBancos(SubirFicheroRecibosFacturacionCanceladosEnBancos subirFicheroRecibosFacturacionCanceladosEnBancos) throws Exception;
    
//    public RecibosFacturacionCobradosPorEntidadesFinancierasRechazados procesarReciboFacturacionCobradoPorEntidadesFinancieras(Session s, Parametro entidadFinanciera, String planillaEntidadFinanciera,Object registroInterpretadoBcp, TbReciboFacturacion tbReciboFacturacion) throws Exception;
    
//    public RecibosFacturacionCobradosPorEntidadesFinancierasRechazados asignarRecibosFacturacionCobradosPorEntidadesFinancierasRechazados(Parametro entidadFinanciera, Object registroInterpretadoBcp) ;
            
    public String generar_nota_recibo_refacturado(Long num_inscripcion, int anio, int mes, int consumo_agua, int consumo_desague, BigDecimal consumo_area, String codUsuario, Long numSolicitud) throws Exception;

    public TbReciboFacturacion obtenerReciboFacturacionByNumInscripcionPeriodo(long num_inscripcion, int anio, int mes) throws Exception;

    public String generar_notas_recibo_facturacion_por_reclamo(Long numReclamo, Boolean clienteImpugna, String numRecibos, Boolean flagSinSeparacionDeuda) throws Exception;

    public String generar_notas_recibo_facturacion_por_recurso_reconsideracion(Long idRecursoReconsideracion, Boolean clienteImpugna, String numRecibos, Boolean flagSinSeparacionDeuda) throws Exception;

    public String generar_notas_recibo_facturacion_por_solicitud_aplicacion(Long numSolicitudAplicacion, String numRecibos, Boolean flagSinSeparacionDeuda) throws Exception;

    public String generar_notas_recibo_facturacion_por_queja(Long numQueja, String numRecibos, Boolean flagSinSeparacionDeuda) throws Exception;

    public String bajarRecibosFacturacionPeriodoSuministrosParaImpresion(int anio, int mes, List<Long> suministros) throws Exception;

    public List<TablaBeanBinding_Conceptos> obtenerConceptosNoTienenAsientoInterface(int idMomento);

    public boolean verificarFacturacionGenerada(int idProvincia, int idDistrito, int idCiclo, int idPeriodoAnio, int idPeriodoMes) throws Exception;

    public void pagarRecibosFacturacionPorEntidadFinanciera(String idEntidadFinancieraT, String planillaEntidadFinanciera, List<TO_PagoReciboEntidadFinanciera> listRecibos) throws Exception;

    public void registrarPagosDobles(String idEntidadFinancieraT, String planillaEntidadFinanciera, List<TO_PagoReciboEntidadFinanciera> listRecibos) throws Exception;

    public void registrarPagosNoEncontrados(String idEntidadFinancieraT, String planillaEntidadFinanciera, List<TO_PagoReciboEntidadFinanciera> listPagos) throws Exception;

    public TO_DetallePagoDoble buscarReciboPagoDoble(Integer idTipoDocumentoPagoT, String codRecibo) throws Exception;

    public TO_ReciboPagado registrarPagoDobleManual(PagoRecibo pagoRecibo) throws Exception;

    public SuministroRecibosPendientes buscarSuministroPagoAnticipo(Long suministro) throws Exception;

    public TO_ReciboPagado realizarPagoAnticipo(PagoRecibo pagoRecibo) throws Exception;

    public SuministroRecibosPendientes buscarSuministroPagoACuenta(Long suministro) throws Exception;

    public TO_ReciboPagado realizarPagoACuenta(PagoRecibo pagoRecibo) throws Exception;
    
    public boolean suministroTieneDesagueIndustrialFacturado(int anio, int mes, Long numInscripcion) throws Exception;
    
    public void registrarTbImpresionDuplicadoRecibo(TbImpresionDuplicadosRecibos tbImpresionDuplicadosRecibos) throws Exception;
    
    public TbSupervisor getTbSupervisor_CheckOficinaCierre_Pago(Session s, String dniUsuario);
    
    public NotaCobranza getNotaCobranzaPorPagoRecibo(Parametro idTipoOrigenNotaCobranza, PagoRecibo pagoRecibo, TbCliente titularSuministro, String usuarioFacturacion, TbSuministro tbSuministro, Date fechaPago) throws Exception;
    
    public TbCuentaCorrienteDetalle getCuentaCorrienteDetallePorNotaCobranza(Session s, TbNotaCobranza tbNotaCobranza, Parametro idConceptoCtaCteNotCob, Long idCorrTicket);
    
    public TbRecaudacionDiaria getRecaudacionDiaria_Pago(Session s, TbNotaCobranza tbNotaCobranza, PagoRecibo pagoRecibo, String dniRecaudador, Long idCorrOficina, Long idCorrTicket, Integer idMedioPagoT);
    
    public void verificarSiSuministroAptoRecaudar(TbSuministro tbSuministro);
    
    public String generarFacturacionSuministroEspecifico(int anio, int mes, long numSuministro, String usuario_responsable) throws Exception;
    
    public TO_InfoImprimirReciboFacturacion bajarRecibosFacturacionPeriodoSuministroParaImpresionEspecial(int anio, int mes, Long suministro) throws Exception;
    
    public TO_Informacion_Suministro obtenerTO_Informacion_Suministro(Long numSuministro) throws Exception;
    
    public Table_Lecturas_Telemetria_Suministro obtenerTableLecturasTelemetriaSuministro(Long numSuministro, Date fecha_inicio, Date fecha_final, String variable, String unidad_medida) throws Exception;
    
    public String generarSimulacionFacturacion(int anio, int mes, int id_provincia, int id_distrito) throws Exception;
    
    public TbAfiliadoPagoProgramadoVisanet registrarPedidoAfiliadoPagoProgramado(String idTipoDocumento, String idDocumento, String nombre, String apellidoPaterno, String apellidoMaterno, String celular, String email, Long numInscripcion, String diaPago, BigDecimal montoMaximo) throws Exception;

    public TbAfiliadoPagoProgramadoVisanet registrarAfiliadoPagoProgramado(Long idPedido, String token, String numTarjeta, Integer mesVencimiento, Integer anioVencimiento) throws Exception;
    
    public String envioMasivoReciboDigitalACorreosElectronicosDeClientes(Integer tipoEleccion) throws Exception;
    
    public String liberarReciboProrrateo(List<TO_ReciboFacturacion> listaRecibosConNota) throws Exception;
    
    public String obtenerTokenNotificacionSMS(String numeroTelefono) throws Exception;
    
    public void registarOrUpdateParametroNotificacionSMS(String numeroTelefono, String tokenScm) throws Exception;
    
    public List<SuministroParaEnvioReciboPorSMS> obtenerSuministrosParaEnvioReciboPorSMS() throws Exception;
    
    public void registrarEnvioReciboFacturacionPorSMS(Long idCorRecFac, String numeroCelular) throws Exception;
    
    public List<SuministroParaEnvioReciboPorSMS> obtenerSuministroParaEnvioReciboPorSMS(Long numSuministro) throws Exception;
    
    public String generarNotaCreditoPorNotaDebitoProrrateo(Long num_inscripcion, int anio, int mes, int consumo_agua, int consumo_desague, BigDecimal consumo_area, String codUsuario, Long numSolicitud) throws Exception;
    
    public String generarDevolucionNotaCobranza(String numNotaCobranza) throws Exception;
    
    public void registrarEntregaReciboDeFacturacion(String numeroRecibo, String longitud, String latitud, String dniUsuarioRegistro) throws Exception;
}
