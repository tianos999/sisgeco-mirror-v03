package recaudacion.dao;

import java.math.BigDecimal;
import java.util.Date;
import java.util.List;

import org.hibernate.Session;

import comercial.entity.TbAfiliadoPagoProgramadoVisanet;
import comercial.entity.TbCheque;
import comercial.entity.TbComprobantePago;
import comercial.entity.TbCuentaCorrienteDetalle;
import comercial.entity.TbLiquidacionDiaria;
import comercial.entity.TbNota;
import comercial.entity.TbNotaCobranza;
import comercial.entity.TbPredioDeudasPendientes;
import comercial.entity.TbPredioDeudasPendientesRecibos;
import comercial.entity.TbRecaudacionDiaria;
import comercial.entity.TbRecaudador;
import comercial.entity.TbReciboColateral;
import comercial.entity.TbReciboFacturacion;
import comercial.entity.TbReciboFacturacionCargos;
import comercial.entity.TbSolicitudServicio;
import comercial.entity.TbSuministro;
import comercial.entity.TbTipoPagoRecibo;
import comercial.helper.Parametro;
import exceptions.ExceptionRecaudacion;
import helper.Fecha;
import pojo.CabeceraArchivoBanco;
import pojo.entity.DatosAfiliacionDebitoAutomatico;
import pojo.entity.DatosPedidoPagoQR;
import pojo.entity.DatosPedidoPagoWeb;
import pojo.entity.DatosTicketPago;
import pojo.PagoCuotasConvenios;
import pojo.PagoRecibo;
import pojo.entity.RegistroBanco;
import pojo.SolicitudSeguimiento;
import pojo.entity.SuministroSaldoFavor;
import pojo.entity.TableBeanBinding_Relacion_Comprobantes_Anulacion_Recaudacion;
import pojo.entity.TableBeanBinding_SuministroReciboFacturacion;
import pojo.entity.rec_TableBeanBinding_DetalleLiquidacion;
import pojo.entity.rec_TableBeanBinding_DetalleReciboColat;
import pojo.entity.rec_TableBeanBinding_DetalleReciboNota;
import to.TO_ReciboPagado;

/**
 *
 * @author cmop
 */
public interface AdministrarPagosLocal {

  public boolean registrarReciboColateral(Session s, TbReciboColateral tbReciboColateral)
      throws Exception;

  public boolean actualizarReciboColateral(Session s, TbReciboColateral tbReciboColateral)
      throws Exception;

  public TbReciboColateral buscarReciboColateral(Session s, String reccol_serie,
      String reccol_codigo, String reccol_verificacion) throws RuntimeException;

  public List<rec_TableBeanBinding_DetalleReciboColat> getDetalleRecibo(Session s,
      String reccol_serie, String reccol_codigo, String reccol_verificacion) throws Exception;

  public TO_ReciboPagado pagarReciboColateral(Session s, TbReciboColateral tbReciboColateral,
      PagoRecibo pagoRecibo, TbRecaudador tbRecaudador, String dniRecaudador, Integer idMedioPagoT)
      throws Exception;

  public TbLiquidacionDiaria buscarLiquidacionDiariobyFecha(Session s, String fecha,
      int idProvincia, int idDistrito) throws Exception;

  public List<rec_TableBeanBinding_DetalleLiquidacion> buscarConceptos_LiquidacionDiaria(Session s,
      String fecha, int id_provincia, int id_distrito) throws Exception;

  public TbReciboFacturacion buscarReciboFacturacion(Session s, String serie, String codigo,
      String verfi) throws ExceptionRecaudacion;

  public TbReciboFacturacion buscarUltimoReciboFacturacionSuministro(Session s,
      long num_inscripcion) throws ExceptionRecaudacion;

  public List<TbReciboFacturacionCargos> buscarTbReciboFacturacionCargos(Session s,
      long idCorrRecfac) throws ExceptionRecaudacion;

  public List<TbTipoPagoRecibo> buscarTbTipoPagoRecibo(Session session) throws RuntimeException;

  public TbNota buscarReciboNota(Session s, String serie, String codigo, String verificacion)
      throws RuntimeException;

  public List<rec_TableBeanBinding_DetalleReciboNota> getDetalleReciboNota(Session s,
      long idCorrNota) throws Exception;

  public boolean pagarReciboNota(Session s, TbNota tbNota) throws Exception;

  public void pagarReciboFacturacion(Session s, TbReciboFacturacion tbReciboFacturacion,
      TbRecaudacionDiaria tbRecaudacionDiaria, PagoCuotasConvenios pcc, Long numeroAsiento,
      boolean calcularInteres) throws RuntimeException;

  public void pagarReciboColateral(Session s, TbReciboColateral tbReciboColateral,
      TbRecaudacionDiaria tbRecaudacionDiaria, Long numeroAsiento) throws RuntimeException;

  public void pagarReciboNotaDebito(Session s, TbNota tbNota,
      TbRecaudacionDiaria tbRecaudacionDiaria, PagoCuotasConvenios pcc,
      SolicitudSeguimiento solicitudUltimoSeguimiento, Long numeroAsiento);

  public void pagarNotaCobranza(Session s, TbNotaCobranza tbNotaCobranza,
      TbRecaudacionDiaria tbRecaudacionDiaria, Long numeroAsiento);

  public void pagarReciboNota(Session s, TbNota tbNota, TbRecaudacionDiaria tbRecaudacionDiaria,
      PagoCuotasConvenios pcc, SolicitudSeguimiento solicitudUltimoSeguimiento);

  public void pagarReciboNotaPago(Session s, TbNota tbNota, TbRecaudacionDiaria tbRecaudacionDiaria,
      PagoCuotasConvenios pcc, SolicitudSeguimiento solicitudUltimoSeguimiento, Long numeroAsiento);

  public TO_ReciboPagado pagarReciboFacturacionCheque(Session s, TbCheque tbCheque,
      List listaRecibos) throws Exception;

  public List<TbTipoPagoRecibo> getTbTipoPagoRecibo(Session s) throws Exception;

  public String getCodigoReciboNotaXIdCorrNota(Session s, long idCorrNota) throws Exception;

  public TO_ReciboPagado pagarReciboFacturacion(Session s, TbReciboFacturacion tbReciboFacturacion,
      boolean estaEnSaneamiento, Long idCorrTicket, PagoRecibo pagoRecibo) throws RuntimeException;

  public void registrarAccionRecaudacionDiaria(Session s, TbRecaudacionDiaria recaudacionDiaria)
      throws Exception;

  public Long buscarReciboFacturacionAnterior(Long inscripcionOgrupo, Long idCorrRecFac)
      throws Exception;

  public List<Long> guardarReciboFacturacionSanearCliente(Session sesion,
      TbPredioDeudasPendientes deudasPendientes, List<TbPredioDeudasPendientesRecibos> list)
      throws RuntimeException;

  public List<TbReciboFacturacion> buscarReciboFacturacion(Session s, Long numInscripcion);

  public boolean buscarTbPredioDeudasPendientesSanearCliente(Session sesion, Long numInscripcion)
      throws RuntimeException;

  public List<TbReciboFacturacion> buscarRecibosFacturacionPorEstado(Session s, long numInscripcion,
      Parametro... estadoRecibo) throws RuntimeException;

  public List<TableBeanBinding_SuministroReciboFacturacion> buscarReciboFacturacion(Session sesion,
      Long inscripcionOgrupo, int tipoBusqueda);

  public TbReciboFacturacion buscarReciboXFlag(Session s, String serie, String codigo, String verfi,
      int flag) throws Exception;

  public TbPredioDeudasPendientesRecibos getPredioDeudasPendientesRecibosXIdCorrRecFac(Session s,
      Long idCorrRecfac) throws RuntimeException;

  public List<TbReciboColateral> buscarReciboColateral(Session s, Long numInscripcion)
      throws Exception;

  public boolean isCajeroCerradoFecha(Session s, String dni, Date date) throws RuntimeException;

  public boolean isOficinaCerrada(Session s, int oficina, Date date) throws RuntimeException;

  public Long generarNumeroAsientoGeneral(Session s) throws Exception;

  public TO_ReciboPagado generarNotaCobranzaPrincipal(Session s, TbNotaCobranza tbNotaCobranza,
      TbCuentaCorrienteDetalle tbCuentaCorrienteDetalle, TbRecaudacionDiaria tbRecaudacionDiaria,
      Long numAsiento) throws Exception;

  public void registrarAsientoCajaPorPagoDocumento(Session s, double cantidadConcepto,
      int tipoDocumento, String serie_documento, String numero_documento,
      String verificacion_documento, BigDecimal monto, int idProvincia, int idDistrito,
      Long num_inscripcion, Long numAsientoContableGenerado, Integer idProvinciaCancelado,
      Integer idDistritoCancelado) throws RuntimeException, Exception;

  public void registrarAsientoRedondeoPorPagoDocumento(Session s, double cantidadConcepto,
      int tipoDocumento, String serie_documento, String numero_documento,
      String verificacion_documento, BigDecimal monto, int idProvincia, int idDistrito,
      Long num_inscripcion, Long numAsientoContableGenerado, Integer idProvinciaCancelado,
      Integer idDistritoCancelado) throws RuntimeException, Exception;

  public void registrarAsientoAplicacionNotaCredito(Session s, long idConcepto,
      double cantidadConcepto, int anio, int mes, String serie_documento, String numero_documento,
      String verificacion_documento, BigDecimal monto, int idProvincia, int idDistrito,
      Long num_inscripcion, String serie_documentoOri, String numero_documentoOri,
      String verificacion_documentoOri, String tipoReciboOrigen, Long numAsientoContableGenerado,
      Integer idProvinciaCancelado, Integer idDistritoCancelado, Integer anioOrigen,
      Integer mesOrigen, String tipoCarteraContable) throws RuntimeException, Exception;

  public void registrarAsientoAplicacionNotaCobranza(Session s, long idConcepto,
      double cantidadConcepto, int anio, int mes, String serie_documento, String numero_documento,
      String verificacion_documento, BigDecimal monto, int idProvincia, int idDistrito,
      Long num_inscripcion, String serie_documentoOri, String numero_documentoOri,
      String verificacion_documentoOri, String tipoReciboOrigen, Long numAsientoContableGenerado,
      Integer idProvinciaCancelado, Integer idDistritoCancelado, Integer anioOrigen,
      Integer mesOrigen) throws RuntimeException, Exception;

  public void registrarAplicacionNotaCredito_CuentaCorriente(Session s, TbNota tbNota,
      TbRecaudacionDiaria recaudacionDiaria) throws RuntimeException;

  public void registrarAplicacionNotaCobranza_CuentaCorriente(Session s, TbNotaCobranza tbNota,
      TbRecaudacionDiaria recaudacionDiaria) throws RuntimeException;

  public void validarMontoPagoConCheque(Session s, PagoRecibo pagoRecibo) throws Exception;

  public void registrarDetallesPagoMixto(Session s, PagoRecibo pagoRecibo, Long idCorrTicket)
      throws Exception;

  public BigDecimal getMontoRecaudadoDeCheque(Session s, TbCheque cheque);

  public DatosTicketPago getDatosTicketPagoCorregir(Session s, Long idCorrTicket) throws Exception;

  public TbNotaCobranza buscarNotaCobranza(Session s, String serie, String codigo,
      String verificacion) throws RuntimeException;

  public void regularizarSituacionConexionCortada(Session s, TbSuministro tbSuministro)
      throws RuntimeException, Exception;

  public void crearTablaArchivoBanco(Session s, String nombreTabla, int anio, int mes)
      throws Exception;

  public CabeceraArchivoBanco getDatosCabeceraArchivoBanco(Session s, String nombreTabla)
      throws Exception;

  public List<RegistroBanco> obtenerRegistrosArchivoBanco(Session s) throws Exception;

  public List<RegistroBanco> obtenerRegistrosArchivoBancoPaginado(Session s, long offset, int limit)
      throws Exception;

  public void eliminarTablaArchivoBanco(Session s, String nombreTabla) throws Exception;

  public List<Long> getIdsNotasPagoConvenioAnular(Session s, int idProv, List<Integer> idsDist,
      Date fechaCierre) throws Exception;

  public List<TbReciboColateral> getColateralesPendientesAnular(Session s, int idProv,
      List<Integer> idsDist, Date fechaUltCierre, Date fechaCierre) throws Exception;

  public List<SuministroSaldoFavor> obtenerSuministrosSaldoAFavor(Session s, int idProv, int idDist)
      throws Exception;

  public void pagarComprobanteElectronico(Session s, TbComprobantePago tbComprobante,
      Parametro tipoComprobante, TbComprobantePago tbComprobanteAfecto,
      TbRecaudacionDiaria tbRecaudacionDiaria, Long numeroAsiento, Fecha now)
      throws RuntimeException, Exception;

  public void aplicarComprobanteElectronico(Session s, TbComprobantePago tbComprobante,
      Parametro tipoComprobante, TbComprobantePago tbComprobanteAfecto,
      TbRecaudacionDiaria tbRecaudacionDiaria, Long numeroAsiento, Fecha now)
      throws RuntimeException, Exception;

  public void registrarSolicitudCorteAguaPeticion(Session s,
      TbSolicitudServicio tbSolicitudServicio);

  public TbReciboColateral buscarReciboColateralXIdCorrRecCol(Session s, long idCorrRecfac)
      throws ExceptionRecaudacion;

  public TbReciboFacturacion buscarReciboFacturacionXIdCorrRecFac(Session s, long idCorrRecfac)
      throws ExceptionRecaudacion;

  public TbNota buscarNotaXIdCorrTbNota(Session s, long idCorrTbNota) throws ExceptionRecaudacion;

  public TbNotaCobranza buscarNotaCobranzaXIdCorrNcob(Session s, Long idCorrNcob)
      throws ExceptionRecaudacion;

  public TbComprobantePago buscarReciboElectonicoXIdCorrRecEle(Session s, Long idCorrRecEle)
      throws ExceptionRecaudacion;

  public BigDecimal obtenerDeudaTotalSuministroParaPago(Session s, Long numSuministro)
      throws Exception;

  public List<TableBeanBinding_Relacion_Comprobantes_Anulacion_Recaudacion> anularPagoTicketRecaudacion(
      Session sesion, Long nroTicket, String idUsuarioAnulacion, String motivoAnulacion)
      throws Exception;

  public void registrarAsientoRedondeoEnCobranza(Session s, double cantidadConcepto,
      int tipoDocumento, String serie_documento, String numero_documento,
      String verificacion_documento, BigDecimal monto, int idProvincia, int idDistrito,
      Long num_inscripcion, Long numAsientoContableGenerado, Integer idProvinciaCancelado,
      Integer idDistritoCancelado) throws RuntimeException, Exception;

  public List<TableBeanBinding_Relacion_Comprobantes_Anulacion_Recaudacion> anularPagoTicketRecaudacionNoTRACE(
      Session sesion, Long nroTicket, String idUsuarioAnulacion, String motivoAnulacion)
      throws Exception;

  public DatosAfiliacionDebitoAutomatico getDatosAfiliacionDebitoAutomatico(Session s,
      Long numInscripcion) throws Exception;

  public TbAfiliadoPagoProgramadoVisanet getAfiliadoDebitoAutomatico(Session s,
      Long idCorrAfiliadoPagoProgramadoVisanet) throws Exception;

  public TbAfiliadoPagoProgramadoVisanet actualizarAfiliadoPagoProgramadoVisanet(Session s,
      TbAfiliadoPagoProgramadoVisanet tbAfiliadoPagoProgramadoVisanet) throws Exception;

  public DatosPedidoPagoWeb getDatosPedidoPagoWeb(Session s, Long numPedido) throws Exception;

  public DatosPedidoPagoQR getDatosPedidoPagoQR(Session s, Long numPedido) throws Exception;

  public List<TbTipoPagoRecibo> buscarTbTipoPagoReciboRecaudadorElectronico(Session session)
      throws RuntimeException;

  public List<TbRecaudador> buscarTbRecaudadoresElectronicos(Session session)
      throws RuntimeException;

  public SuministroSaldoFavor obtenerSuministrosSaldoAFavorPorSuministro(Session s,
      Long numSuministro) throws Exception;

}
