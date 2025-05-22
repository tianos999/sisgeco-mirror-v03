/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package recaudacion.business;

import comercial.entity.TbCars;
import comercial.entity.TbCierreCajeroAutorizado;
import comercial.entity.TbCierreOficinaAutorizado;
import comercial.entity.TbOficinaRecaudacion;
import comercial.entity.TbReaperturaCajeroAutorizado;
import comercial.entity.TbRecaudador;
import comercial.entity.TbRecaudadorCanalPago;
import comercial.entity.TbReciboFacturacion;
import comercial.entity.TbSesionPagoVisaDetalleRecibos;
import comercial.entity.TbSolicitudServicio;
import comercial.entity.TbSupervisor;
import java.math.BigDecimal;
import java.text.ParseException;
import java.util.Date;
import java.util.List;
import org.hibernate.Session;
import pojo.CierreCajaDiario;
import pojo.MontosVoucherBancario;
import pojo.ReaperturaCajaRecaudador;
import pojo.RecaudacionChequeDeposito;
import pojo.RecaudacionTarjetaDeposito;
import pojo.Recaudador;
import pojo.SuministroRecibosPendientes;
import pojo.Supervisor;
import pojo.TableBeanBinding_Cobranza_Actual;
import pojo.TableBeanBinding_SuministroMensajesReciboFacturacion;
import pojo.rec_TableBeanBinding_DetalleRecibo_Suministro;
import to.TO_Cars;
import to.TO_DepositoRemito;
import to.TO_InfoComprobanteParaPagoElectronico;
import to.TO_InfoDeudaSegunCantidadRecibosMasAntiguosSuministro;
import to.TO_InfoDeudaTotalSuministro;
import to.TO_InfoSuministroParaPagoElectronico;
import to.TO_OficinaCars;
import to.TO_RecaudacionDeposito;
import to.TO_RecaudacionRemito;
import to.TO_RecaudacionRemitoDetalle;
import to.TO_ReciboFacturacion;
import to.TO_TicketDeposito;
import to.TO_Voucher;
import pojo.TableBeanBinding_App_Gotita_Cliente;
import pojo.TableBeanBinding_App_Gotita_Pagos;
import pojo.TableBeanBinding_App_Gotita_Recibos;

/**
 *
 * @author jacosta
 */
public interface BusinessBeanBindingRecaudacionLocal {

    public List<TableBeanBinding_SuministroMensajesReciboFacturacion> buscarMensajesReciboFacturacionByCodCatasral(int id_provincia, int id_distrito, int id_sector, int id_manzana, int lote, int sublote, boolean islimitado, int idPeriodoAnio, int idPeriodMes, int idCiclo) throws Exception;

    public TableBeanBinding_SuministroMensajesReciboFacturacion buscarMensajesReciboFacturacionByNumInscripcion(Long numInscripcion, int idPeriodoAnio, int idPeriodMes) throws Exception;

    public List<TableBeanBinding_SuministroMensajesReciboFacturacion> buscarMensajesReciboFacturacionByRangoCodCatasral(int id_provincia_o, int id_distrito_o, int id_sector_o, int id_manzana_o, int lote_o, int sublote_o, int lote_f, int sublote_f, boolean islimitado, int idPeriodoAnio, int idPeriodMes, int idCiclo) throws Exception;

    public List<TbReciboFacturacion> buscarRecibos_del_Suministros(Long num_inscripcion) throws Exception;

    public List<rec_TableBeanBinding_DetalleRecibo_Suministro> buscarDetalle_Recibos_del_Suministros(Long id_recibo) throws Exception;

    public List<TbOficinaRecaudacion> buscarTodasOficinasRecaudacionHabilitadas() throws Exception;

    public List<TbOficinaRecaudacion> buscarTodasOficinasRecaudacion() throws Exception;

    public List<TbRecaudador> buscarRecaudadores_x_Oficina(Long id_oficina) throws Exception;

    public List<Recaudador> buscarTodosRecaudadores() throws RuntimeException;

    public Recaudador buscarRecaudador(String dniRecaudador) throws RuntimeException;

    public Supervisor buscarAutoSupervisor() throws RuntimeException;

    public Supervisor buscarAutoSupervisorAdmin() throws RuntimeException;

    public TbRecaudador registrarRecaudador(Recaudador recaudador) throws Exception;

    public TbRecaudador actualizarRecaudador(Recaudador recaudador) throws Exception;

    public CierreCajaDiario buscarCierreCajaDiariaCajero() throws RuntimeException;

    public List<TbSupervisor> buscarTodosSupervisores() throws Exception;

    public TbSupervisor buscarTbSupervisor(String dniUsuario) throws Exception;

    public void guardarTbSupervisor(TbSupervisor supervisor) throws Exception;

    public void actualizarTbSupervisor(TbSupervisor supervisor) throws Exception;

    public void cerrarCajaDiariaPorRecaudador() throws Exception;

    public void cerrarCajaDiariaPorOficina() throws Exception;

    public void anularReaperturaCorte(Session s, TbSolicitudServicio solicitudServicio);

    public void anularCorteAPeticion(Session s, TbSolicitudServicio solicitudServicio);

    public CierreCajaDiario buscarCierreCajaDiariaOficina() throws RuntimeException;

    public TbSupervisor actualizarSupervisor(Supervisor supervisor);

    public TbSupervisor registrarSupervisor(Supervisor supervisor);

    public List<Recaudador> obtenerRecaudadoresPorSupervisor(String dniSupervisor);

    public TbCierreCajeroAutorizado registrarAutorizacionCierreCajaRecaudador(String dniRecaudador, Date fechaAutorizada);

    public TbCierreOficinaAutorizado registrarAutorizacionCierreCajaOficina(long idOficina, Date fechaAutorizada);

    public List<TableBeanBinding_SuministroMensajesReciboFacturacion> buscarMensajesReciboZona(int id_provincia, int id_distrito, int numZona, int idPeriodoAnio, int idPeriodMes, int idCiclo, boolean islimitado) throws Exception;

    public List<TO_ReciboFacturacion> buscarRecibos_del_SuministroTo(Long num_inscripcion) throws Exception;

    public List<TO_ReciboFacturacion> buscarRecibos_del_SuministrosSinReclamo(Session s, long num_inscripcion, int idTipoPlataformaT) throws ParseException;

    public List<TableBeanBinding_Cobranza_Actual> consultarCobranzaActual() throws Exception;

//    public SuministroRecibosPendientes buscarRecibos_del_SuministroPendiente(Long num_inscripcion) throws Exception;
    public SuministroRecibosPendientes buscarDocumentos_del_SuministroPendiente(Long num_inscripcion) throws Exception;

    public void generarTicketsDepositos(Date fechaRecaudacion, List<TO_OficinaCars> listOficinasCars) throws Exception;

    public List<TO_TicketDeposito> obtenerTicketDepositoGenerados() throws Exception;

    public String marcarRecaudacionParaDeposito(List<TO_RecaudacionDeposito> lRecDeposito, Boolean soloEfectivo) throws Exception;

    public boolean verificarCierreCajero(String dniUsuario, Date fechaCierre) throws Exception;

    public boolean verificarCierreOficina(Long idOficina, Date fechaCierre) throws Exception;

    public List<TO_RecaudacionDeposito> buscarRecaudacionPendienteDeposito(String dniRecaudador, Boolean soloEfectivo) throws Exception;

    public TO_TicketDeposito buscarTicketDeposito(Long idCorrTicket, Date fechaRecaudacion) throws Exception;

    public List<TO_DepositoRemito> obtenerDepositosARegistrarVouchers(Date fecRecaudacion) throws Exception;

    public void registrarVouchersDeposito(Long idCorrTicket, String codigoCheque, List<TO_Voucher> lVouchers) throws Exception;

    public List<TO_RecaudacionRemito> obtenerRecaudacionParaRemito() throws Exception;

    public String generarRemitoDeDeposito(List<TO_RecaudacionRemito> lRecRemito) throws Exception;

    public List<RecaudacionChequeDeposito> obtenerRecaudacionChequeDeposito(Date fechaRecaudacion) throws Exception;

    public List<RecaudacionTarjetaDeposito> obtenerRecaudacionTarjetaDeposito(Date fechaRecaudacion, Integer idTarjeta) throws Exception;

    public void verificarDuplicadoPlanillaDeposito(Long ticketDeposito, String dniRecaudador) throws Exception;

    public void verificarDuplicadoPlanillaRemito(Long ticketDeposito, Long idCorrOficina) throws Exception;

    public void verificarDuplicadoComprobanteVoucher(Long ticketDeposito, Long idCorrOficina) throws Exception;

    public List<TO_RecaudacionRemitoDetalle> obtenerDetallesRemitoXTicket(Long idCorrTicket) throws Exception;

    public List<TO_Cars> buscarTodosCars() throws Exception;

    public List<TbCars> buscarCarsPorOficina(Long idCorrOficina) throws Exception;

    public void registrarCars(TO_Cars toCars) throws Exception;

    public TO_Cars buscarCarsPorId(Long idCorrCars) throws Exception;

    public void actualizarCars(TO_Cars toCars) throws Exception;

    public List<TO_OficinaCars> obtenerOficinasCarsParaDeposito() throws Exception;

    public String isUsuarioAdminCars(String dniRecaudador) throws Exception;

    public List<TO_TicketDeposito> buscarDepositosParaRecaudador(Long idCorrOficina, Long idCorrCars, Date fechaRecaudacion) throws Exception;

    public String generarArchivoBanco(List<String> listaBancos) throws Exception;

    public void anularTicketsDeposito(List<Long> listaTickets) throws Exception;

    public List<TO_Voucher> obtenerVouchersAConfirmar(Long ticketDeposito) throws Exception;

    public void confirmarVoucherDeposito(Long idCorrVoucher) throws Exception;

    public void corregirVoucherDeposito(TO_Voucher tVoucher) throws Exception;
    
    public MontosVoucherBancario obtenerMontosVoucherBancario(Long ticketDeposito) throws Exception;
    
    public TO_InfoSuministroParaPagoElectronico obtenerTO_InfoSuministroParaPagoElectronico(Long numSuministro)throws Exception;
    
    public TO_InfoSuministroParaPagoElectronico obtenerTO_InfoSuministroParaPagoElectronicoVigente(String tokenParaPago) throws Exception;
    
    public void actualizarFechaFinalizacionSesion(String tokenParaPago, Date fechaFinalizacionSesion) throws Exception;
    
    public TO_InfoSuministroParaPagoElectronico obtenerTO_InfoSuministroParaPagoElectronicoSinSession(Long numSuministro) throws Exception;
    
    public void registrarVouchersDepositoCorregir(Long idCorrTicket, String codigoCheque, List<TO_Voucher> lVouchers) throws Exception;
    
    public void actualizarFechaFinalizacionSesionNeoVISA(String tokenParaPago, String tokenSeguridadVISA, String tokenSessionVISA, Date fechaFinalizacionSesion) throws Exception;
    
    public Boolean ultimoCorteSuministroEsCorteDrastico(Long num_inscripcion) throws Exception;
    
    public TO_InfoDeudaTotalSuministro obtenerTO_InfoDeudaTotalSuministro(Long numSuministro) throws Exception;
    
    public TO_InfoSuministroParaPagoElectronico obtenerInformacionSuministroParaPagoElectronico_Especial(Long numSuministro) throws Exception;
    
    public void actualizarFechaFinalizacionSesion_PagoEspecial(String tokenParaPago, Date fechaFinalizacionSesion, List<TbSesionPagoVisaDetalleRecibos> listaSesionPagoVisaDetalleRecibos, BigDecimal montoTotalAPagar) throws Exception;
    
    public void validandoEstadoSistemaEPS(Integer numSistemaEPS) throws Exception;
    
    public TO_InfoComprobanteParaPagoElectronico obtenerTO_InfoComprobanteParaPagoElectronico(String serieRecibo, String codigoRecibo, String verificacionRecibo, String tipoComprobante) throws Exception;

    public List<TbReciboFacturacion> buscarRecibos_del_Suministros_con_nota(Long num_inscripcion) throws Exception;
    
    public TO_InfoDeudaSegunCantidadRecibosMasAntiguosSuministro obtenerTO_InfoDeudaSegunCantidadRecibosMasAntiguosSuministro(Long numSuministro, int cantidadRecibosAConsultar, boolean isBCP) throws Exception;
    
    public TbReaperturaCajeroAutorizado registrarAutorizacionReaperturaCajaRecaudador(String dniRecaudador, Date fechaAutorizada);
    
    public ReaperturaCajaRecaudador buscarParaReaperturaCajaACajero() throws Exception;
    
    public void reaperturandoCajaARecaudador() throws Exception;
    
    public TableBeanBinding_App_Gotita_Cliente obtenerCliente(Long numSuministro) throws Exception;
    
    public List<TableBeanBinding_App_Gotita_Recibos> obtenerRecibos(Long numSuministro) throws Exception;  
    
    public List<TableBeanBinding_App_Gotita_Pagos> obtenerPagos(Long numSuministro) throws Exception;
    
    public TbRecaudadorCanalPago buscarTbRecaudadorCanalPago(String dniRecaudador, String idCanal) throws Exception;
}
