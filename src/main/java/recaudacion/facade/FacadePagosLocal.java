/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package recaudacion.facade;

import comercial.entity.TbAfiliadoPagoProgramadoVisanet;
import comercial.entity.TbCheque;
import comercial.entity.TbLiquidacionDiaria;
import comercial.entity.TbNota;
import comercial.entity.TbNotaCobranza;
import comercial.entity.TbOficinaRecaudacion;
import comercial.entity.TbPredioDeudasPendientesRecibos;
import comercial.entity.TbRecaudacionDiariaAnulacionAutorizada;
import comercial.entity.TbRecaudador;
import comercial.entity.TbReciboColateral;
import comercial.entity.TbReciboFacturacion;
import comercial.entity.TbReciboFacturacionCargos;
import comercial.entity.TbSolicitudServicio;
import comercial.entity.TbSuministroAutorizacionPagoEspecial;
import comercial.entity.TbTipoPagoRecibo;
import comercial.entity.TbTransaccionPagoExterna;
import exceptions.ExceptionAdministrarPagos;
import exceptions.ExceptionAdministrarSuministro;
import exceptions.ExceptionRecaudacion;
import exceptions.ExceptionUsuario;
import java.math.BigDecimal;
import java.util.Date;
import java.util.List;
import pojo.DatosAfiliacionDebitoAutomatico;
import pojo.DatosParaPagoEspecialSinSesion;
import pojo.DatosPedidoPagoQR;
import pojo.DatosPedidoPagoWeb;
import pojo.DatosTicketPago;
import pojo.PagoComprobanteElectronico;
import pojo.PagoRecibo;
import pojo.ReciboFacturacionSanearCliente;
import pojo.SuministroRecibosPendientes;
import pojo.SuministroSaldoFavor;
import pojo.TableBeanBinding_Relacion_Comprobantes_Anulacion_Recaudacion;
import pojo.TableBeanBinding_SuministroReciboFacturacion;
import pojo.rec_TablaBeanBinding_Cajeros_con_o_sin_Cierre;
import pojo.rec_TableBeanBinding_DetalleLiquidacion;
import pojo.rec_TableBeanBinding_DetalleReciboColat;
import pojo.rec_TableBeanBinding_DetalleReciboNota;
import pojo.rec_TableBeanBinding_Nota_Pago_Busqueda_Avanzada;
import pojo.rec_TableBeanBinding_Recibo_Colateral_Busqueda_Avanzada;
import pojo.rec_TableBeanBinding_Recibo_Facturacion_Busqueda_Avanzada;
import to.TO_DetallePagoDoble;
import to.TO_ComprobanteElectronico;
import to.TO_PagoReciboEntidadFinanciera;
import to.TO_ReciboPagado;
import to.TO_Respuesta;
import to.TO_SuministroHeader;

/**
 *
 * @author cmop
 */
public interface FacadePagosLocal {

    public TO_ReciboPagado pagarReciboColateral(TbReciboColateral tbReciboColateral, PagoRecibo pagoRecibo) throws Exception;

    public void verificarUsuarioRecaudador() throws ExceptionAdministrarPagos;

    public TbReciboColateral buscarReciboColateral(String reccol_serie, String reccol_codigo, String reccol_verificacion) throws Exception;

    public List<rec_TableBeanBinding_DetalleReciboColat> getDetalleRecibo(String reccol_serie, String reccol_codigo, String reccol_verificacion) throws Exception;

    public TbLiquidacionDiaria buscarLiquidacionDiariobyFecha(String fecha, int idProvincia, int idDistrito) throws Exception;

    public boolean isLiquidacionDiaria(String fecha, int idProvincia, int idDistrito) throws Exception;

    public List<rec_TableBeanBinding_DetalleLiquidacion> buscarConceptos_LiquidacionDiaria(String fecha, int id_provincia, int id_distrito) throws Exception;

    public Long guardarConceptos_LiquidacionDiaria(String fecha, int id_provincia, int id_distrito) throws Exception;

    public void actualizarReciboFacturacion(TbReciboFacturacion tbReciboFacturacion) throws Exception;

    public String actualizarMensajesReciboFacturacionMasivoCodCatastral(int idProvincia, int idDistrito, int idSector, int idManzana, int lote, int sublote, String msjBasico, String msjAviso, String msjEspecial, String msjDirigido, int idPeriodoAnio, int idPeriodoMes, int idCiclo) throws Exception;

    public String actualizarMensajesReciboFacturacionMasivoRangoCodCatastral(int idProvincia_o, int idDistrito_o, int idSector_o, int idManzana_o, int lote_o, int sublote_o, int lote_f, int sublote_f, String msjBasico, String msjAviso, String msjEspecial, String msjDirigido, int idPeriodoAnio, int idPeriodoMes, int idCiclo) throws Exception;

    public TbReciboFacturacion buscarReciboFacturacion(String serie, String codigo, String verfi) throws ExceptionRecaudacion;
    
    public TbReciboFacturacion buscarReciboFacturacionByMesAnioSuministro(Integer mes, Integer anio, Long suministro) throws ExceptionRecaudacion;

    public TO_ReciboPagado pagarReciboFacturacion(PagoRecibo pagoRecibo) throws Exception;

    public List<TbReciboFacturacionCargos> buscarTbReciboFacturacionCargos(long idCorrRecfac) throws ExceptionRecaudacion;

    public String actualizarMensajesReciboFacturacionMasivoRangoCodCatastral(int idProvincia_o, int idDistrito_o, int idSector_o, int idManzana_o, int lote_o, int sublote_o, int idProvincia_f, int idDistrito_f, int idSector_f, int idManzana_f, int lote_f, int sublote_f, String msjBasico, String msjAviso, String msjEspecial, String msjDirigido, int idPeriodoAnio, int idPeriodoMes, int idCiclo) throws Exception;

    public TbNota buscarReciboNota(String serie, String codigo, String verificacion) throws Exception;

    public List<TableBeanBinding_SuministroReciboFacturacion> buscarReciboFacturacion(Long inscripcionOgrupo, int tipoBusqueda) throws Exception;

    public ReciboFacturacionSanearCliente buscarReciboFacturacionSanearCliente(Long numInscripcion) throws Exception;

    public TO_SuministroHeader buscarSuministroNumInscripcion(Long numInscripcion) throws ExceptionUsuario, ExceptionAdministrarSuministro, Exception;

    public List<rec_TableBeanBinding_DetalleReciboNota> getDetalleReciboNota(long idCorrNota) throws Exception;

    //public boolean pagarReciboNota(TbNota tbNota) throws Exception;

    public TO_ReciboPagado pagarReciboFacturacionCheque(TbCheque tbCheque, List listaRecibos) throws Exception;

    public String getCodigoReciboNotaXIdCorrNota(long idCorrNota) throws Exception;

    public TO_ReciboPagado pagarReciboFacturacion(TbReciboFacturacion tbReciboFacturacion, boolean estaEnSaneamiento, PagoRecibo pagoRecibos) throws Exception;

    public void registrarOficinaRecaudacion(TbOficinaRecaudacion oficinaRecaudacion) throws Exception;

    public void actualizarOficinaRecaudacion(TbOficinaRecaudacion oficinaRecaudacion) throws Exception;

    public TbOficinaRecaudacion buscarOficinaRecaudacion(Long id_oficina) throws Exception;

    public boolean isCajeroCerrado(String dni) throws Exception;

    public String isCajaDiaAnteriorCerrada(String dni_usuario) throws Exception;
    
    public List<rec_TablaBeanBinding_Cajeros_con_o_sin_Cierre> buscarCajerosCerrados(Long idOficina, Date fec) throws Exception;

    public String actualizarMensajesReciboFacturacionMasivoZona(int idProvincia, int idDistrito, String msjBasico, String msjAviso, String msjEspecial, String msjDirigido, int idPeriodoAnio, int idPeriodoMes, int numZona, int idCiclo) throws Exception;

    public TbReciboFacturacion buscarReciboXFlag(String serie, String codigo, String verfi, int flag) throws Exception;

    public TbPredioDeudasPendientesRecibos getPredioDeudasPendientesRecibosXIdCorrRecFac(Long idCorrRecfac) throws Exception;

    public List<Long> guardarReciboFacturacionSanearCliente(Long numInscripcion, String numResolucion, Double montoTotal, Date fechaResolucion) throws Exception;

    public boolean isOficinaCerrada(String dni) throws Exception;
    
    public boolean isOficinaCerradaPorSupervisor(String dni) throws Exception;

    public TO_ReciboPagado pagarReciboNota(PagoRecibo pagoRecibo) throws Exception;

    public boolean verificaOrigenRecaudador(int idProvincia, int idDistrito, String dni_recaudador) throws Exception;

    public List<TbOficinaRecaudacion> buscarOficinaxProvDist(int idProvincia, int idDistrito)throws Exception;

    public boolean isCajeroCerradoFecha(String dni_usuario, Date fecha) throws RuntimeException;

    public boolean isOficinaCerrada(int numOficina, Date fecha) throws RuntimeException;

    public TO_Respuesta verificarPagarNota(TbNota tbNota , TbSolicitudServicio tbss)throws Exception;

    public TO_Respuesta verificarPagarReciboFacturacion(TbReciboFacturacion tbReciboFacturacion)throws Exception;
    
    public TO_Respuesta verificarPagarReciboColateral(TbReciboColateral recibocolateraltemporal, TbSolicitudServicio tbss) throws Exception;

    public List<rec_TableBeanBinding_Recibo_Facturacion_Busqueda_Avanzada> buscarReciboFacturacion_x_numInscripcion(long num_inscripcion, Boolean anulados, Boolean soloRecibosPendientes) throws Exception;
    
    public List<rec_TableBeanBinding_Recibo_Colateral_Busqueda_Avanzada> buscarReciboColateralBusquedaAvanzada(int opcion,long numSolicitud, long numInscripcion, String idTipoDoc, String numDoc, String nombre, String direccion, Boolean anulados) throws Exception; 
    
    public List<rec_TableBeanBinding_Nota_Pago_Busqueda_Avanzada> buscarNotaPagoBusquedaAvanzada(int opcion,long numSolicitud, long numInscripcion, String idTipoDoc, String numDoc, String nombre, String direccion, Boolean anulados) throws Exception; 
    
    public TbOficinaRecaudacion obtenerOficinaRecaudacionDeRecaudador(String dniRecaudador) throws Exception;
    
    public List<TbTipoPagoRecibo> buscarTbTipoPagoRecibo() throws RuntimeException ;
    
    public List<TbTipoPagoRecibo> buscarTbTipoPagoReciboRecaudadorElectronico() throws RuntimeException ;
    
    public List<TbRecaudador> buscarTbRecaudadoresElectronicos() throws RuntimeException ;
    
    public TO_ReciboPagado pagarRecibosFacturacionSuministro(PagoRecibo pagoRecibo, List<Long> recibosPagar,List<Long> notasPagar,List<Long> notasCredito,List<Long> notasCobranza, Long idCorrSuministroAutorizacionPagoEspecial) throws Exception;
    
    public void pagarRecibosFacturacionPorEntidadFinanciera(String idEntidadFinancieraT, String planillaEntidadFinanciera, List<TO_PagoReciboEntidadFinanciera> listRecibos) throws Exception;
    
    public void registrarPagosDobles(String idEntidadFinancieraT, String planillaEntidadFinanciera, List<TO_PagoReciboEntidadFinanciera> listRecibos) throws Exception;
    
    public void registrarPagosNoEncontrados(String idEntidadFinancieraT, String planillaEntidadFinanciera, List<TO_PagoReciboEntidadFinanciera> listPagos) throws Exception;
    
    public TO_DetallePagoDoble buscarReciboPagoDoble(Integer idTipoDocumentoPagoT, String codRecibo)throws Exception;
    
    public SuministroRecibosPendientes buscarSuministroPagoAnticipo(Long suministro)throws Exception;
    
    public TO_ReciboPagado realizarPagoAnticipo(PagoRecibo pagoRecibo)throws Exception;
    
    public TO_ReciboPagado realizarPagoACuenta(PagoRecibo pagoRecibo)throws Exception;
    
    public SuministroRecibosPendientes buscarSuministroPagoACuenta(Long suministro)throws Exception;
    
    public TO_ReciboPagado registrarPagoDobleManual(PagoRecibo pagoRecibo)throws Exception;
    
    public Long buscarTbRecaudacionDiariaPorTicket(Long numTicket) throws Exception;
    
    public TbNota buscarNotaXIdCorrTbNota(long idCorrTbNota) throws ExceptionRecaudacion;
    
    public DatosTicketPago buscarTicketPagoCorregir(Long idCorrTicket) throws Exception;
    
    public DatosTicketPago buscarTicketPago(Integer idTipoBusqueda, Long idCorrTicket, String numDocumento) throws Exception;
    
    public void corregirTipoPagoEnTicket(PagoRecibo pagoRecibo)throws Exception;
    
    public void aplicarSaldoAFavorMasivo(List<Long> listSuministros) throws Exception;
    
    public List<SuministroSaldoFavor> obtenerSuministrosSaldoAFavor(int idProv, int idDist) throws Exception;
    
    public PagoComprobanteElectronico buscarComprobanteElectronico(String codComprobante)throws Exception;
    
    public TO_ReciboPagado pagarComprobanteElectronico(PagoRecibo pagoRecibo, List<TO_ComprobanteElectronico> comprobantes) throws Exception;
    
    public void autorizarPagoEspecialRecibos(TbSuministroAutorizacionPagoEspecial tbSuministroAutorizacionPagoEspecial) throws Exception;
    
    public void verificarAccesoUsuarioHost() throws Exception;
    
    public TbNotaCobranza buscarNotaCobranzaXIdCorrNcob(Long idCorrNcob) throws ExceptionRecaudacion;
    
    public String buscarIdRecaudadorElectronico(String idTipoRecaudadorElectronico) throws Exception;
    
    public void registroPagoElectronico(String tokenParaPago, String idRecaudadorElectronico, String tipoPagoElectronicoRecibo) throws Exception;
    
    public Long registroPagoCajeroElectronicoSinSession(Long numSuministro, BigDecimal montoDeuda, String dniRecaudadorElectronico, String tipoPagoElectronicoRecibo, String idTransaccion) throws Exception;
    
    public List<TableBeanBinding_Relacion_Comprobantes_Anulacion_Recaudacion> anularPagoTicketRecaudacion(Long nroTicket, String idUsuarioAnulacion, String motivoAnulacion, TbRecaudacionDiariaAnulacionAutorizada tbRecaudacionDiariaAnulacionAutorizada) throws Exception;
    
    public void autorizarAnulacionPagoTicketRecaudacion(TbRecaudacionDiariaAnulacionAutorizada tbRecaudacionDiariaAnulacionAutorizada) throws Exception;
    
    public TbRecaudacionDiariaAnulacionAutorizada buscarTbRecaudacionDiariaAnulacionAutorizadaByTicket(Long idCorrTicket) throws Exception;
    
    public DatosTicketPago buscarTicketPagoParaAnulacion(Long idCorrTicket) throws Exception;
    
    public Boolean pagarSuministrosPagoProgramado() throws Exception;
    
    public void registrarTbTransaccionPagoExterna(String idTransaccion, String dniRecaudadorElectronico, Long numSuministro, BigDecimal montoDeuda) throws Exception;
    
    public TbTransaccionPagoExterna buscarTbTransaccionPagoExterna(String idTransaccion, String dniRecaudadorElectronico) throws Exception;
    
    public List<TableBeanBinding_Relacion_Comprobantes_Anulacion_Recaudacion> anularPagoTicketRecaudacionNoTRACE(Long nroTicket, String idUsuarioAnulacion, String motivoAnulacion, TbRecaudacionDiariaAnulacionAutorizada tbRecaudacionDiariaAnulacionAutorizada, TbTransaccionPagoExterna tbTransaccionPagoExterna) throws Exception;
    
    public void registrarTbTransaccionPagoExternaReversoNoTerminado(String idTransaccion, String idUsuarioAnulacion, String motivoAnulacion) throws Exception;
    
    public void registroPagoElectronico_Especial(String tokenParaPago, String idRecaudadorElectronico, String tipoPagoElectronicoRecibo) throws Exception;
    
    public void registrarPagoOtrosComprobantes_WS(String tokenParaPago, String idRecaudadorElectronico, String tipoPagoElectronicoRecibo) throws Exception;

    public DatosAfiliacionDebitoAutomatico buscarDatosAfiliacionDebitoAutomatico(Long numInscripcion) throws Exception;

    public TbAfiliadoPagoProgramadoVisanet getAfiliadoDebitoAutomatico(Long idCorrAfiliadoPagoProgramadoVisanet) throws Exception;

    public TbAfiliadoPagoProgramadoVisanet actualizarAfiliadoPagoProgramadoVisanet(TbAfiliadoPagoProgramadoVisanet tbAfiliadoPagoProgramadoVisanet, String idAsuntoEmail, String descripcion) throws Exception;

    public DatosPedidoPagoWeb buscarDatosPedidoPagoWeb(Long numPedido) throws Exception;
    
    public DatosPedidoPagoQR buscarDatosPedidoPagoQR(Long numPedido) throws Exception;
    
    public Long registroPagoEspecialCajeroElectronicoSinSession(DatosParaPagoEspecialSinSesion datosParaPagoEspecialSinSesion) throws Exception;
    
    public Long registroPagoElectronicoGenericoDeRecaudadoresE(DatosParaPagoEspecialSinSesion datosParaPagoEspecialSinSesion) throws Exception;
    
    public SuministroSaldoFavor obtenerSuministrosSaldoAFavorPorSuministro(Long numSuministro) throws Exception;
    
    public DatosTicketPago buscarTicketPagoCambioRecaudador(Long idCorrTicket ) throws Exception;
    
    public void cambiarTicketPagoCambioRecaudador(Long idCorrTicket,String dniRecaudador ) throws Exception;


}
