/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor. ....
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
import comercial.helper.Sesion;
import exceptions.ExceptionAdministrarPagos;
import exceptions.ExceptionAdministrarSuministro;
import exceptions.ExceptionRecaudacion;
import exceptions.ExceptionUsuario;
import facturacion.bussiness.AdministrarReciboBusinessLocal;
import java.math.BigDecimal;
import java.util.Date;
import java.util.List;
import org.hibernate.Session;
import org.springframework.beans.factory.annotation.Autowired;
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
import recaudacion.business.BusinessPagosLocal;
import to.TO_DetallePagoDoble;
import to.TO_ComprobanteElectronico;
import to.TO_PagoReciboEntidadFinanciera;
import to.TO_ReciboPagado;
import to.TO_Respuesta;
import to.TO_SuministroHeader;

public class FacadePagos implements FacadePagosLocal {

    private BusinessPagosLocal businessPagosLocal;
    @Autowired
    private AdministrarReciboBusinessLocal administrarReciboBusinessLocal;

    public void setbusinessPagosLocal(BusinessPagosLocal businessPagosLocal) {
        this.businessPagosLocal = businessPagosLocal;
    }

    public BusinessPagosLocal getbusinessPagosLocal() {
        return businessPagosLocal;
    }

    @Override
    public TO_ReciboPagado pagarReciboColateral(TbReciboColateral tbReciboColateral, PagoRecibo pagoRecibo) throws Exception {
        return businessPagosLocal.pagarReciboColateral(tbReciboColateral, pagoRecibo);
    }
    
    @Override
    public TO_ReciboPagado pagarReciboFacturacionCheque(TbCheque tbCheque, List listaRecibos) throws Exception {
        return businessPagosLocal.pagarReciboFacturacionCheque(tbCheque, listaRecibos);
    }

    @Override
    public TbReciboColateral buscarReciboColateral(String reccol_serie, String reccol_codigo, String reccol_verificacion) throws Exception {
        return businessPagosLocal.buscarReciboColateral(reccol_serie, reccol_codigo, reccol_verificacion);
    }

    @Override
    public void verificarUsuarioRecaudador() throws ExceptionAdministrarPagos {
        businessPagosLocal.verificarUsuarioRecaudador();
    }

    @Override
    public TbReciboFacturacion buscarReciboFacturacion(String serie, String codigo, String verfi) throws ExceptionRecaudacion {
        return businessPagosLocal.buscarReciboFacturacion(serie, codigo, verfi);
    }
    
    @Override
    public TbReciboFacturacion buscarReciboFacturacionByMesAnioSuministro(Integer mes, Integer anio, Long suministro) throws ExceptionRecaudacion {
        return businessPagosLocal.buscarReciboFacturacionByMesAnioSuministro(mes, anio, suministro);
    }

    @Override
    public TO_ReciboPagado pagarReciboFacturacion(PagoRecibo pagoRecibo) throws Exception {
        return businessPagosLocal.pagarReciboFacturacion(pagoRecibo);
    }
    
    @Override
    public TO_ReciboPagado pagarRecibosFacturacionSuministro(PagoRecibo pagoRecibo, List<Long> recibosPagar,List<Long> notasPagar,List<Long> notasCredito,List<Long> notasCobranza, Long idCorrSuministroAutorizacionPagoEspecial) throws Exception{
        return businessPagosLocal.pagarDocumentosSuministro(pagoRecibo, recibosPagar,notasPagar,notasCredito,notasCobranza, idCorrSuministroAutorizacionPagoEspecial);
    }
    
    @Override
    public void pagarRecibosFacturacionPorEntidadFinanciera(String idEntidadFinancieraT, String planillaEntidadFinanciera, List<TO_PagoReciboEntidadFinanciera> listRecibos) throws Exception{
        administrarReciboBusinessLocal.pagarRecibosFacturacionPorEntidadFinanciera(idEntidadFinancieraT, planillaEntidadFinanciera, listRecibos);
    }
    
    @Override
    public void registrarPagosDobles(String idEntidadFinancieraT, String planillaEntidadFinanciera, List<TO_PagoReciboEntidadFinanciera> listRecibos) throws Exception{
        administrarReciboBusinessLocal.registrarPagosDobles(idEntidadFinancieraT, planillaEntidadFinanciera, listRecibos);
    }
    
    @Override
    public void registrarPagosNoEncontrados(String idEntidadFinancieraT, String planillaEntidadFinanciera, List<TO_PagoReciboEntidadFinanciera> listPagos) throws Exception{
        administrarReciboBusinessLocal.registrarPagosNoEncontrados(idEntidadFinancieraT, planillaEntidadFinanciera, listPagos);
    }
    
    @Override
    public TO_DetallePagoDoble buscarReciboPagoDoble(Integer idTipoDocumentoPagoT, String codRecibo)throws Exception{
        return administrarReciboBusinessLocal.buscarReciboPagoDoble(idTipoDocumentoPagoT, codRecibo);
    }
    
    @Override
    public TO_ReciboPagado registrarPagoDobleManual(PagoRecibo pagoRecibo)throws Exception{
        return administrarReciboBusinessLocal.registrarPagoDobleManual(pagoRecibo);
    }
    
    @Override
    public SuministroRecibosPendientes buscarSuministroPagoAnticipo(Long suministro)throws Exception{
        return administrarReciboBusinessLocal.buscarSuministroPagoAnticipo(suministro);
    }
    
    @Override
    public TO_ReciboPagado realizarPagoAnticipo(PagoRecibo pagoRecibo)throws Exception{
        return administrarReciboBusinessLocal.realizarPagoAnticipo(pagoRecibo);
    }
    
    @Override
    public SuministroRecibosPendientes buscarSuministroPagoACuenta(Long suministro)throws Exception{
        return administrarReciboBusinessLocal.buscarSuministroPagoACuenta(suministro);
    }
    
    @Override
    public TO_ReciboPagado realizarPagoACuenta(PagoRecibo pagoRecibo)throws Exception{
        return administrarReciboBusinessLocal.realizarPagoACuenta(pagoRecibo);
    }
    
    @Override
    public TbNota buscarReciboNota(String serie, String codigo, String verificacion) throws Exception {
        return businessPagosLocal.buscarReciboNota(serie, codigo, verificacion);
    }

    @Override
    public List<TbReciboFacturacionCargos> buscarTbReciboFacturacionCargos(long idCorrRecfac) throws ExceptionRecaudacion {
        return businessPagosLocal.buscarTbReciboFacturacionCargos(idCorrRecfac);
    }

    @Override
    public List<rec_TableBeanBinding_DetalleReciboColat> getDetalleRecibo(String reccol_serie, String reccol_codigo, String reccol_verificacion) throws Exception {
        return businessPagosLocal.getDetalleRecibo(reccol_serie, reccol_codigo, reccol_verificacion);
    }

    @Override
    public List<rec_TableBeanBinding_DetalleReciboNota> getDetalleReciboNota(long idCorrNota) throws Exception {
        return businessPagosLocal.getDetalleReciboNota(idCorrNota);
    }

    @Override
    public TbLiquidacionDiaria buscarLiquidacionDiariobyFecha(String fecha, int idProvincia, int idDistrito) throws Exception {
        return businessPagosLocal.buscarLiquidacionDiariobyFecha(fecha, idProvincia, idDistrito);
    }

    @Override
    public boolean isLiquidacionDiaria(String fecha, int idProvincia, int idDistrito) throws Exception {
        return businessPagosLocal.isLiquidacionDiaria(fecha, idProvincia, idDistrito);
    }

    @Override
    public List<rec_TableBeanBinding_DetalleLiquidacion> buscarConceptos_LiquidacionDiaria(String fecha, int id_provincia, int id_distrito) throws Exception {
        return businessPagosLocal.buscarConceptos_LiquidacionDiaria(fecha, id_provincia, id_distrito);
    }

    @Override
    public Long guardarConceptos_LiquidacionDiaria(String fecha, int id_provincia, int id_distrito) throws Exception {
        return businessPagosLocal.guardarConceptos_LiquidacionDiaria(fecha, id_provincia, id_distrito);
    }

    @Override
    public void actualizarReciboFacturacion(TbReciboFacturacion tbReciboFacturacion) throws Exception {
        administrarReciboBusinessLocal.actualizarReciboFacturacion(tbReciboFacturacion);
    }

    @Override
    public String actualizarMensajesReciboFacturacionMasivoCodCatastral(int idProvincia, int idDistrito, int idSector, int idManzana, int lote, int sublote, String msjBasico, String msjAviso, String msjEspecial, String msjDirigido, int idPeriodoAnio, int idPeriodoMes, int idCiclo) throws Exception {
        return this.administrarReciboBusinessLocal.actualizarMensajesReciboFacturacionMasivoCodCatastral(idProvincia, idDistrito, idSector, idManzana, lote, sublote, msjBasico, msjAviso, msjEspecial, msjDirigido, idPeriodoAnio, idPeriodoMes, idCiclo);
    }

    @Override
    public String actualizarMensajesReciboFacturacionMasivoRangoCodCatastral(int idProvincia_o, int idDistrito_o, int idSector_o, int idManzana_o, int lote_o, int sublote_o, int lote_f, int sublote_f, String msjBasico, String msjAviso, String msjEspecial, String msjDirigido, int idPeriodoAnio, int idPeriodoMes, int idCiclo) throws Exception {
        return administrarReciboBusinessLocal.actualizarMensajesReciboFacturacionMasivoRangoCodCatastral(idProvincia_o, idDistrito_o, idSector_o, idManzana_o, lote_o, sublote_o, lote_f, sublote_f, msjBasico, msjAviso, msjEspecial, msjDirigido, idPeriodoAnio, idPeriodoMes, idCiclo);
    }

    @Override
    public String actualizarMensajesReciboFacturacionMasivoZona(int idProvincia, int idDistrito, String msjBasico, String msjAviso, String msjEspecial, String msjDirigido, int idPeriodoAnio, int idPeriodoMes, int numZona, int idCiclo) throws Exception {
        return administrarReciboBusinessLocal.actualizarMensajesReciboFacturacionMasivoZona(idProvincia, idDistrito, msjBasico, msjAviso, msjEspecial, msjDirigido, idPeriodoAnio, idPeriodoMes, numZona, idCiclo);
    }

    @Override
    public String actualizarMensajesReciboFacturacionMasivoRangoCodCatastral(int idProvincia_o, int idDistrito_o, int idSector_o, int idManzana_o, int lote_o, int sublote_o, int idProvincia_f, int idDistrito_f, int idSector_f, int idManzana_f, int lote_f, int sublote_f, String msjBasico, String msjAviso, String msjEspecial, String msjDirigido, int idPeriodoAnio, int idPeriodoMes, int idCiclo) throws Exception {
        return administrarReciboBusinessLocal.actualizarMensajesReciboFacturacionMasivoRangoCodCatastral(idProvincia_o, idDistrito_o, idSector_o, idManzana_o, lote_o, sublote_o, lote_f, sublote_f, msjBasico, msjAviso, msjEspecial, msjDirigido, idPeriodoAnio, idPeriodoMes, idCiclo);
    }

    @Override
    public String getCodigoReciboNotaXIdCorrNota(long idCorrNota) throws Exception {
        return businessPagosLocal.getCodigoReciboNotaXIdCorrNota(idCorrNota);
    }

    @Override
    public TO_ReciboPagado pagarReciboFacturacion(TbReciboFacturacion tbReciboFacturacion, boolean estaEnSaneamiento, PagoRecibo pagoRecibo) throws Exception {
        return businessPagosLocal.pagarReciboFacturacion(tbReciboFacturacion, estaEnSaneamiento, pagoRecibo);
    }

    @Override
    public void registrarOficinaRecaudacion(TbOficinaRecaudacion oficinaRecaudacion) throws Exception {
        businessPagosLocal.registrarOficinaRecaudacion(oficinaRecaudacion);
    }

    @Override
    public void actualizarOficinaRecaudacion(TbOficinaRecaudacion oficinaRecaudacion) throws Exception {
        businessPagosLocal.actualizarOficinaRecaudacion(oficinaRecaudacion);
    }

    @Override
    public TbOficinaRecaudacion buscarOficinaRecaudacion(Long id_oficina) throws Exception {

        return businessPagosLocal.buscarOficinaRecaudacion(id_oficina);
    }

    @Override
    public boolean isCajeroCerrado(String dni) throws Exception {
        return businessPagosLocal.isCajeroCerrado(dni);
    }

    @Override
    public boolean isOficinaCerrada(String dni) throws Exception {
        return businessPagosLocal.isOficinaCerrada(dni);
    }
    
    @Override
    public boolean isOficinaCerradaPorSupervisor(String dni) throws Exception {
        return businessPagosLocal.isOficinaCerradaPorSupervisor(dni);
    }

    @Override
    public boolean isOficinaCerrada(int numOficina, Date fecha) throws RuntimeException {
        return businessPagosLocal.isOficinaCerrada(numOficina, fecha);
    }

    @Override
    public String isCajaDiaAnteriorCerrada(String dni_usuario) throws Exception {
        return businessPagosLocal.isCajaDiaAnteriorCerrada(dni_usuario);
    }
    
    @Override
    public List<rec_TablaBeanBinding_Cajeros_con_o_sin_Cierre> buscarCajerosCerrados(Long idOficina, Date fec) throws Exception {
        return businessPagosLocal.buscarCajerosCerrados(idOficina, fec);
    }

    @Override
    public List<TableBeanBinding_SuministroReciboFacturacion> buscarReciboFacturacion(Long inscripcionOgrupo, int tipoBusqueda) throws Exception {
        return businessPagosLocal.buscarReciboFacturacion(inscripcionOgrupo, tipoBusqueda);
    }

    @Override
    public ReciboFacturacionSanearCliente buscarReciboFacturacionSanearCliente(Long numInscripcion) throws Exception {
        return businessPagosLocal.buscarReciboFacturacionSanearCliente(numInscripcion);
    }

    @Override
    public TO_SuministroHeader buscarSuministroNumInscripcion(Long numInscripcion) throws ExceptionUsuario, ExceptionAdministrarSuministro, Exception {
        return businessPagosLocal.buscarSuministroNumInscripcion(numInscripcion);
    }

    @Override
    public TbReciboFacturacion buscarReciboXFlag(String serie, String codigo, String verfi, int flag) throws Exception {
        return businessPagosLocal.buscarReciboXFlag(serie, codigo, verfi, flag);
    }

    @Override
    public TbPredioDeudasPendientesRecibos getPredioDeudasPendientesRecibosXIdCorrRecFac(Long idCorrRecfac) throws Exception {
        return businessPagosLocal.getPredioDeudasPendientesRecibosXIdCorrRecFac(idCorrRecfac);
    }

    @Override
    public List<Long> guardarReciboFacturacionSanearCliente(Long numInscripcion, String numResolucion, Double montoTotal, Date fechaResolucion) throws Exception {
        return businessPagosLocal.guardarReciboFacturacionSanearCliente(numInscripcion, numResolucion, montoTotal, fechaResolucion);
    }

    @Override
    public TO_ReciboPagado pagarReciboNota(PagoRecibo pagoRecibo) throws Exception {
        return businessPagosLocal.pagarReciboNota(pagoRecibo);
    }

    @Override
    public boolean verificaOrigenRecaudador(int idProvincia, int idDistrito, String dni_recaudador) throws Exception {
        return businessPagosLocal.verificaOrigenRecaudador(idProvincia, idDistrito, dni_recaudador);
    }

    @Override
    public List<TbOficinaRecaudacion> buscarOficinaxProvDist(int idProvincia, int idDistrito) throws Exception {
        return businessPagosLocal.buscarOficinaxProvDist(idProvincia, idDistrito);
    }

    @Override
    public boolean isCajeroCerradoFecha(String dni_usuario, Date fecha) throws RuntimeException {
        return businessPagosLocal.isCajeroCerradoFecha(dni_usuario, fecha);
    }

    @Override
    public TO_Respuesta verificarPagarNota(TbNota tbNota, TbSolicitudServicio tbss) throws Exception {
        return businessPagosLocal.verificarPagarNota(tbNota, tbss);
    }

    @Override
    public TO_Respuesta verificarPagarReciboFacturacion(TbReciboFacturacion tbReciboFacturacion) throws Exception {
        return businessPagosLocal.verificarPagarReciboFacturacion(tbReciboFacturacion);
    }

    @Override
    public TO_Respuesta verificarPagarReciboColateral(TbReciboColateral tbReciboColateral, TbSolicitudServicio tbss) throws Exception {
        return businessPagosLocal.verificarPagarReciboColateral(tbReciboColateral, tbss);
    }

    @Override
    public List<rec_TableBeanBinding_Recibo_Facturacion_Busqueda_Avanzada> buscarReciboFacturacion_x_numInscripcion(long numInscripcion, Boolean anulados, Boolean soloRecibosPendientes) throws Exception {
        return businessPagosLocal.buscarReciboFacturacion_x_numInscripcion(numInscripcion, anulados, soloRecibosPendientes);
    }
    
    @Override
    public List<rec_TableBeanBinding_Recibo_Colateral_Busqueda_Avanzada> buscarReciboColateralBusquedaAvanzada(int opcion,long numSolicitud, long numInscripcion, String idTipoDoc, String numDoc, String nombre, String direccion, Boolean anulados) throws Exception{
        return businessPagosLocal.buscarReciboColateralBusquedaAvanzada(opcion, numSolicitud, numInscripcion, idTipoDoc, numDoc, nombre, direccion, anulados);
    }
    
    @Override
    public List<rec_TableBeanBinding_Nota_Pago_Busqueda_Avanzada> buscarNotaPagoBusquedaAvanzada(int opcion,long numSolicitud, long numInscripcion, String idTipoDoc, String numDoc, String nombre, String direccion, Boolean anulados) throws Exception{
        return businessPagosLocal.buscarNotaPagoBusquedaAvanzada(opcion, numSolicitud, numInscripcion, idTipoDoc, numDoc, nombre, direccion, anulados);
    }
    
    @Override
    public TbOficinaRecaudacion obtenerOficinaRecaudacionDeRecaudador(String dniRecaudador) throws Exception {
        return businessPagosLocal.obtenerOficinaRecaudacionDeRecaudador(dniRecaudador);
    }
    
    @Override
    public List<TbTipoPagoRecibo> buscarTbTipoPagoRecibo() throws RuntimeException {
        return businessPagosLocal.buscarTbTipoPagoRecibo();
    }
    
    @Override
    public List<TbTipoPagoRecibo> buscarTbTipoPagoReciboRecaudadorElectronico() throws RuntimeException {
        return businessPagosLocal.buscarTbTipoPagoReciboRecaudadorElectronico();
    }
    
    @Override
    public List<TbRecaudador> buscarTbRecaudadoresElectronicos() throws RuntimeException {
        return businessPagosLocal.buscarTbRecaudadoresElectronicos();
    }
    
    @Override
    public Long buscarTbRecaudacionDiariaPorTicket(Long numTicket) throws Exception{
        return businessPagosLocal.buscarTbRecaudacionDiariaPorTicket(numTicket);
    }
    
    @Override
    public TbNota buscarNotaXIdCorrTbNota(long idCorrTbNota) throws ExceptionRecaudacion{
        return businessPagosLocal.buscarNotaXIdCorrTbNota(idCorrTbNota);
    }
    
    @Override
    public DatosTicketPago buscarTicketPagoCorregir(Long idCorrTicket) throws Exception{
        return businessPagosLocal.buscarTicketPagoCorregir(idCorrTicket);
    }
    
    @Override
    public DatosTicketPago buscarTicketPago(Integer idTipoBusqueda, Long idCorrTicket, String numDocumento) throws Exception {
        return businessPagosLocal.buscarTicketPago(idTipoBusqueda, idCorrTicket, numDocumento);
    }
    
    @Override
    public void corregirTipoPagoEnTicket(PagoRecibo pagoRecibo)throws Exception{
        businessPagosLocal.corregirTipoPagoEnTicket(pagoRecibo);
    }
    
    @Override
    public void aplicarSaldoAFavorMasivo(List<Long> listSuministros) throws Exception {
        businessPagosLocal.aplicarSaldoAFavorMasivo(listSuministros);
    }
    
    @Override
    public List<SuministroSaldoFavor> obtenerSuministrosSaldoAFavor(int idProv, int idDist) throws Exception {
        return businessPagosLocal.obtenerSuministrosSaldoAFavor(idProv, idDist);
    }
    
    @Override
    public PagoComprobanteElectronico buscarComprobanteElectronico(String codComprobante)throws Exception {
        return businessPagosLocal.buscarComprobanteElectronico(codComprobante);
    }
    
    @Override
    public TO_ReciboPagado pagarComprobanteElectronico(PagoRecibo pagoRecibo, List<TO_ComprobanteElectronico> comprobantes) throws Exception {
        return businessPagosLocal.pagarComprobanteElectronico(pagoRecibo, comprobantes);
    }
    
    @Override
    public void autorizarPagoEspecialRecibos(TbSuministroAutorizacionPagoEspecial tbSuministroAutorizacionPagoEspecial) throws Exception{
        businessPagosLocal.autorizarPagoEspecialRecibos(tbSuministroAutorizacionPagoEspecial);
    }
    
    @Override
    public void verificarAccesoUsuarioHost() throws Exception{
        businessPagosLocal.verificarAccesoUsuarioHost();
    }
    
    @Override
    public TbNotaCobranza buscarNotaCobranzaXIdCorrNcob(Long idCorrNcob) throws ExceptionRecaudacion{
        return this.businessPagosLocal.buscarNotaCobranzaXIdCorrNcob(idCorrNcob);
    }
    
    @Override
    public String buscarIdRecaudadorElectronico(String idTipoRecaudadorElectronico) throws Exception{
        return this.businessPagosLocal.buscarIdRecaudadorElectronico(idTipoRecaudadorElectronico);
    }
    
    @Override
    public void registroPagoElectronico(String tokenParaPago, String idRecaudadorElectronico, String tipoPagoElectronicoRecibo) throws Exception{
        this.businessPagosLocal.registroPagoElectronico(tokenParaPago, idRecaudadorElectronico, tipoPagoElectronicoRecibo);
    }
    
    @Override
    public Long registroPagoCajeroElectronicoSinSession(Long numSuministro, BigDecimal montoDeuda, String dniRecaudadorElectronico, String tipoPagoElectronicoRecibo, String idTransaccion) throws Exception {
        Session s = Sesion.getSesionComercial();
        Long idCorrTicket = null;
        try {
            idCorrTicket = this.businessPagosLocal.registroPagoCajeroElectronicoSinSession(s, numSuministro, montoDeuda, dniRecaudadorElectronico, tipoPagoElectronicoRecibo, idTransaccion);
        } finally {
            Sesion.cerrarSession(s);
        }
        return idCorrTicket;
    }
    
    @Override
    public List<TableBeanBinding_Relacion_Comprobantes_Anulacion_Recaudacion> anularPagoTicketRecaudacion(Long nroTicket, String idUsuarioAnulacion, String motivoAnulacion, TbRecaudacionDiariaAnulacionAutorizada tbRecaudacionDiariaAnulacionAutorizada) throws Exception{
        return this.businessPagosLocal.anularPagoTicketRecaudacion(nroTicket, idUsuarioAnulacion, motivoAnulacion, tbRecaudacionDiariaAnulacionAutorizada);
    }
    
    @Override
    public void autorizarAnulacionPagoTicketRecaudacion(TbRecaudacionDiariaAnulacionAutorizada tbRecaudacionDiariaAnulacionAutorizada) throws Exception{
        this.businessPagosLocal.autorizarAnulacionPagoTicketRecaudacion(tbRecaudacionDiariaAnulacionAutorizada);
    }
    
    @Override
    public TbRecaudacionDiariaAnulacionAutorizada buscarTbRecaudacionDiariaAnulacionAutorizadaByTicket(Long idCorrTicket) throws Exception{
        return this.businessPagosLocal.buscarTbRecaudacionDiariaAnulacionAutorizadaByTicket(idCorrTicket);
    }
    
    @Override
    public DatosTicketPago buscarTicketPagoParaAnulacion(Long idCorrTicket) throws Exception{
        return this.businessPagosLocal.buscarTicketPagoParaAnulacion(idCorrTicket);
    }
    
     @Override
    public Boolean pagarSuministrosPagoProgramado() throws Exception {
        return businessPagosLocal.pagarSuministrosPagoProgramado();
    }
    
    @Override
    public void registrarTbTransaccionPagoExterna(String idTransaccion, String dniRecaudadorElectronico, Long numSuministro, BigDecimal montoDeuda) throws Exception{
        businessPagosLocal.registrarTbTransaccionPagoExterna(idTransaccion, dniRecaudadorElectronico, numSuministro, montoDeuda);
    }
    
    @Override
    public TbTransaccionPagoExterna buscarTbTransaccionPagoExterna(String idTransaccion, String dniRecaudadorElectronico) throws Exception {
        return businessPagosLocal.buscarTbTransaccionPagoExterna(idTransaccion, dniRecaudadorElectronico);
    }
    
    @Override
    public List<TableBeanBinding_Relacion_Comprobantes_Anulacion_Recaudacion> anularPagoTicketRecaudacionNoTRACE(Long nroTicket, String idUsuarioAnulacion, String motivoAnulacion, TbRecaudacionDiariaAnulacionAutorizada tbRecaudacionDiariaAnulacionAutorizada, TbTransaccionPagoExterna tbTransaccionPagoExterna) throws Exception{
        return this.businessPagosLocal.anularPagoTicketRecaudacionNoTRACE(nroTicket, idUsuarioAnulacion, motivoAnulacion, tbRecaudacionDiariaAnulacionAutorizada, tbTransaccionPagoExterna);
    }
    
    @Override
    public void registrarTbTransaccionPagoExternaReversoNoTerminado(String idTransaccion, String idUsuarioAnulacion, String motivoAnulacion) throws Exception{
        this.businessPagosLocal.registrarTbTransaccionPagoExternaReversoNoTerminado(idTransaccion, idUsuarioAnulacion, motivoAnulacion);
    }
    
    @Override
    public void registroPagoElectronico_Especial(String tokenParaPago, String idRecaudadorElectronico, String tipoPagoElectronicoRecibo) throws Exception{
        this.businessPagosLocal.registroPagoElectronico_Especial(tokenParaPago, idRecaudadorElectronico, tipoPagoElectronicoRecibo);
    }
    
    @Override
    public void registrarPagoOtrosComprobantes_WS(String tokenParaPago, String idRecaudadorElectronico, String tipoPagoElectronicoRecibo) throws Exception{
        this.businessPagosLocal.registrarPagoOtrosComprobantes_WS(tokenParaPago, idRecaudadorElectronico, tipoPagoElectronicoRecibo);
    }
    
    @Override
    public DatosAfiliacionDebitoAutomatico buscarDatosAfiliacionDebitoAutomatico(Long numInscripcion) throws Exception {
        return this.businessPagosLocal.buscarDatosAfiliacionDebitoAutomatico(numInscripcion);
    }
    
    @Override
    public TbAfiliadoPagoProgramadoVisanet getAfiliadoDebitoAutomatico(Long idCorrAfiliadoPagoProgramadoVisanet) throws Exception {
        return this.businessPagosLocal.getAfiliadoDebitoAutomatico(idCorrAfiliadoPagoProgramadoVisanet);
    }
    
    @Override
    public TbAfiliadoPagoProgramadoVisanet actualizarAfiliadoPagoProgramadoVisanet(TbAfiliadoPagoProgramadoVisanet tbAfiliadoPagoProgramadoVisanet, String idAsuntoEmail, String descripcion) throws Exception {
        return this.businessPagosLocal.actualizarAfiliadoPagoProgramadoVisanet(tbAfiliadoPagoProgramadoVisanet, idAsuntoEmail, descripcion);
    }

    @Override
    public DatosPedidoPagoWeb buscarDatosPedidoPagoWeb(Long numPedido) throws Exception {
        return this.businessPagosLocal.buscarDatosPedidoPagoWeb(numPedido);
    }
    
    @Override
    public DatosPedidoPagoQR buscarDatosPedidoPagoQR(Long numPedido) throws Exception {
        return this.businessPagosLocal.buscarDatosPedidoPagoQR(numPedido);
    }
    
    @Override
    public Long registroPagoEspecialCajeroElectronicoSinSession(DatosParaPagoEspecialSinSesion datosParaPagoEspecialSinSesion) throws Exception {
        Session s = Sesion.getSesionComercial();
        Long idCorrTicket = null;
        try {
            idCorrTicket = this.businessPagosLocal.registroPagoEspecialCajeroElectronicoSinSession(s, datosParaPagoEspecialSinSesion);
        } finally {
            Sesion.cerrarSession(s);
        }
        return idCorrTicket;
    }
    
    @Override
    public Long registroPagoElectronicoGenericoDeRecaudadoresE(DatosParaPagoEspecialSinSesion datosParaPagoEspecialSinSesion) throws Exception {
        return this.businessPagosLocal.registroPagoElectronicoGenericoDeRecaudadoresE(datosParaPagoEspecialSinSesion);
    }
    
    @Override
    public SuministroSaldoFavor obtenerSuministrosSaldoAFavorPorSuministro(Long numSuministro) throws Exception {
        return this.businessPagosLocal.obtenerSuministrosSaldoAFavorPorSuministro(numSuministro);
    }
    
    @Override
    public DatosTicketPago buscarTicketPagoCambioRecaudador(  Long idCorrTicket) throws Exception {
        return businessPagosLocal.buscarTicketPagoCambioRecaudador( idCorrTicket );
    }

    @Override
    public void cambiarTicketPagoCambioRecaudador(Long idCorrTicket, String dniRecaudador) throws Exception {
        this.businessPagosLocal.cambiarTicketPagoCambioRecaudador(idCorrTicket,dniRecaudador);
    }
}
