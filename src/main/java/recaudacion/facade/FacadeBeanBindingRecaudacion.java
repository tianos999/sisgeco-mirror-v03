/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package recaudacion.facade;

import comercial.entity.TbCars;
import comercial.entity.TbCierreCajeroAutorizado;
import comercial.entity.TbCierreOficinaAutorizado;
import comercial.entity.TbOficinaRecaudacion;
import comercial.entity.TbReaperturaCajeroAutorizado;
import comercial.entity.TbRecaudador;
import comercial.entity.TbRecaudadorCanalPago;
import comercial.entity.TbReciboFacturacion;
import comercial.entity.TbSesionPagoVisaDetalleRecibos;
import comercial.entity.TbSupervisor;
import helper.Utiles_Convert_Entidad_TO;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import pojo.CierreCajaDiario;
import pojo.MontosVoucherBancario;
import pojo.OficinaRecaudacion;
import pojo.ReaperturaCajaRecaudador;
import pojo.RecaudacionChequeDeposito;
import pojo.RecaudacionTarjetaDeposito;
import pojo.Recaudador;
import pojo.SuministroRecibosPendientes;
import pojo.Supervisor;
import pojo.TableBeanBinding_App_Gotita_Cliente;
import pojo.TableBeanBinding_App_Gotita_Pagos;
import pojo.TableBeanBinding_App_Gotita_Recibos;
import pojo.TableBeanBinding_Cobranza_Actual;
import pojo.TableBeanBinding_SuministroMensajesReciboFacturacion;
import pojo.rec_TableBeanBinding_DetalleRecibo_Suministro;
import recaudacion.business.BusinessBeanBindingRecaudacionLocal;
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

/**
 *
 * @author jacosta
 */
public class FacadeBeanBindingRecaudacion implements FacadeBeanBindingRecaudacionLocal {

    @Autowired
    private BusinessBeanBindingRecaudacionLocal businessBeanBindingRecaudacionLocal;

    @Override
    public List<TableBeanBinding_SuministroMensajesReciboFacturacion> buscarMensajesReciboFacturacionByCodCatasral(int id_provincia, int id_distrito, int id_sector, int id_manzana, int lote, int sublote, boolean islimitado, int idPeriodoAnio, int idPeriodMes, int idCiclo) throws Exception {
        return businessBeanBindingRecaudacionLocal.buscarMensajesReciboFacturacionByCodCatasral(id_provincia, id_distrito, id_sector, id_manzana, lote, sublote, islimitado, idPeriodoAnio, idPeriodMes, idCiclo);
    }

    @Override
    public TableBeanBinding_SuministroMensajesReciboFacturacion buscarMensajesReciboFacturacionByNumInscripcion(Long numInscripcion, int idPeriodoAnio, int idPeriodMes) throws Exception {
        return businessBeanBindingRecaudacionLocal.buscarMensajesReciboFacturacionByNumInscripcion(numInscripcion, idPeriodoAnio, idPeriodMes);
    }

    @Override
    public List<TableBeanBinding_SuministroMensajesReciboFacturacion> buscarMensajesReciboFacturacionByRangoCodCatasral(int id_provincia_o, int id_distrito_o, int id_sector_o, int id_manzana_o, int lote_o, int sublote_o, int lote_f, int sublote_f, boolean islimitado, int idPeriodoAnio, int idPeriodMes, int idCiclo) throws Exception {
        return businessBeanBindingRecaudacionLocal.buscarMensajesReciboFacturacionByRangoCodCatasral(id_provincia_o, id_distrito_o, id_sector_o, id_manzana_o, lote_o, sublote_o, lote_f, sublote_f, islimitado, idPeriodoAnio, idPeriodMes, idCiclo);
    }

    @Override
    public List<TableBeanBinding_SuministroMensajesReciboFacturacion> buscarMensajesReciboZona(int id_provincia, int id_distrito, int numZona, int idPeriodoAnio, int idPeriodMes, int idCiclo, boolean islimitado) throws Exception {
        return businessBeanBindingRecaudacionLocal.buscarMensajesReciboZona(id_provincia, id_distrito, numZona, idPeriodoAnio, idPeriodMes, idCiclo, islimitado);
    }

    @Override
    public List<TbReciboFacturacion> buscarRecibos_del_Suministros(Long num_inscripcion) throws Exception {
        return businessBeanBindingRecaudacionLocal.buscarRecibos_del_Suministros(num_inscripcion);
    }

    @Override
    public List<TO_ReciboFacturacion> buscarRecibos_del_SuministroTo(Long num_inscripcion) throws Exception {
        return businessBeanBindingRecaudacionLocal.buscarRecibos_del_SuministroTo(num_inscripcion);
    }

    @Override
    public List<rec_TableBeanBinding_DetalleRecibo_Suministro> buscarDetalle_Recibos_del_Suministros(Long id_recibo) throws Exception {
        return businessBeanBindingRecaudacionLocal.buscarDetalle_Recibos_del_Suministros(id_recibo);
    }

    @Override
    public List<TbOficinaRecaudacion> buscarTodasOficinasRecaudacion() throws Exception {
        return businessBeanBindingRecaudacionLocal.buscarTodasOficinasRecaudacion();
    }

    @Override
    public List<TbOficinaRecaudacion> buscarTodasOficinasRecaudacionHabilitadas() throws Exception {
        return businessBeanBindingRecaudacionLocal.buscarTodasOficinasRecaudacionHabilitadas();
    }

    @Override
    public List<TbRecaudador> buscarRecaudadores_x_Oficina(Long id_oficina) throws Exception {
        return businessBeanBindingRecaudacionLocal.buscarRecaudadores_x_Oficina(id_oficina);
    }

    @Override
    public List<Recaudador> buscarTodosRecaudadores() throws RuntimeException {
        return businessBeanBindingRecaudacionLocal.buscarTodosRecaudadores();
    }

    @Override
    public Recaudador buscarRecaudador(String dniRecaudador) throws RuntimeException {
        return businessBeanBindingRecaudacionLocal.buscarRecaudador(dniRecaudador);
    }

    @Override
    public Supervisor buscarAutoSupervisor() throws RuntimeException {
        return businessBeanBindingRecaudacionLocal.buscarAutoSupervisor();
    }

    @Override
    public Supervisor buscarAutoSupervisorAdmin() throws RuntimeException {
        return businessBeanBindingRecaudacionLocal.buscarAutoSupervisorAdmin();
    }

    @Override
    public TbRecaudador registrarRecaudador(Recaudador recaudador) throws Exception {
        return businessBeanBindingRecaudacionLocal.registrarRecaudador(recaudador);
    }

    @Override
    public TbRecaudador actualizarRecaudador(Recaudador recaudador) throws Exception {
        return businessBeanBindingRecaudacionLocal.actualizarRecaudador(recaudador);
    }

    @Override
    public CierreCajaDiario buscarCierreCajaDiariaCajero() throws RuntimeException {
        return businessBeanBindingRecaudacionLocal.buscarCierreCajaDiariaCajero();
    }

    @Override
    public CierreCajaDiario buscarCierreCajaDiariaOficina() throws RuntimeException {
        return businessBeanBindingRecaudacionLocal.buscarCierreCajaDiariaOficina();
    }

    @Override
    public List<TbSupervisor> buscarTodosSupervisores() throws Exception {
        return businessBeanBindingRecaudacionLocal.buscarTodosSupervisores();
    }

    @Override
    public List<Supervisor> buscarTodosSupervisores2() throws Exception {
        List<TbSupervisor> lista = businessBeanBindingRecaudacionLocal.buscarTodosSupervisores();
        List<Supervisor> lista2 = new ArrayList<Supervisor>(lista.size());
        for (TbSupervisor tbSupervisor : lista) {
            Supervisor supervisor = Utiles_Convert_Entidad_TO.convierteSupervisorATO(tbSupervisor);
            lista2.add(supervisor);
        }
        return lista2;
    }

    @Override
    public TbSupervisor buscarTbSupervisor(String dniUsuario) throws Exception {
        return businessBeanBindingRecaudacionLocal.buscarTbSupervisor(dniUsuario);
    }

    @Override
    public Supervisor buscarSupervisor(String dniUsuario) throws Exception {
        if (dniUsuario.equalsIgnoreCase("-1")) {
            return null;
        }
        TbSupervisor tbSupervisor = buscarTbSupervisor(dniUsuario);
        Supervisor supervisor = new Supervisor();
        if (tbSupervisor != null) {
            supervisor.setDniSupervisor(tbSupervisor.getDniSupervisor());
            supervisor.setFlagHabilitado(tbSupervisor.getFlagHabilitado());
            supervisor.setIdCorrTbSupervisor(tbSupervisor.getIdCorrTbSupervisor());
            supervisor.setNombres(tbSupervisor.getNombres());
            supervisor.setFlagAdmin(tbSupervisor.isFlagAdmin());
            OficinaRecaudacion or = new OficinaRecaudacion();
            TbOficinaRecaudacion tbOficinaRecaudacion = tbSupervisor.getTbOficinaRecaudacion();
            or.setDescirpcion(tbOficinaRecaudacion.getDescripcion());
            or.setIdOficinaRecaudacion(tbOficinaRecaudacion.getIdCorrOficinaRecaudacion());
            supervisor.setOficinaRecaudacion(or);
        }
        return supervisor;
    }

    @Override
    public void guardarTbSupervisor(TbSupervisor supervisor) throws Exception {
        businessBeanBindingRecaudacionLocal.guardarTbSupervisor(supervisor);
    }

    @Override
    public void actualizarTbSupervisor(TbSupervisor supervisor) throws Exception {
        businessBeanBindingRecaudacionLocal.actualizarTbSupervisor(supervisor);
    }

    @Override
    public void cerrarCajaDiariaPorRecaudador() throws Exception {
        businessBeanBindingRecaudacionLocal.cerrarCajaDiariaPorRecaudador();
    }

    @Override
    public void cerrarCajaDiariaPorOficina() throws Exception {
        businessBeanBindingRecaudacionLocal.cerrarCajaDiariaPorOficina();
    }

    @Override
    public TbSupervisor actualizarSupervisor(Supervisor supervisor) {
        return businessBeanBindingRecaudacionLocal.actualizarSupervisor(supervisor);
    }

    @Override
    public TbSupervisor registrarSupervisor(Supervisor supervisor) {
        return businessBeanBindingRecaudacionLocal.registrarSupervisor(supervisor);
    }

    @Override
    public List<Recaudador> obtenerRecaudadoresPorSupervisor(String dniSupervisor) {
        return businessBeanBindingRecaudacionLocal.obtenerRecaudadoresPorSupervisor(dniSupervisor);
    }

    @Override
    public TbCierreCajeroAutorizado registrarAutorizacionCierreCajaRecaudador(String dniRecaudador, Date fechaAutorizada) {
        return businessBeanBindingRecaudacionLocal.registrarAutorizacionCierreCajaRecaudador(dniRecaudador, fechaAutorizada);
    }

    @Override
    public TbCierreOficinaAutorizado registrarAutorizacionCierreCajaOficina(long idOficina, Date fechaAutorizada) {
        return businessBeanBindingRecaudacionLocal.registrarAutorizacionCierreCajaOficina(idOficina, fechaAutorizada);
    }

    @Override
    public List<TableBeanBinding_Cobranza_Actual> consultarCobranzaActual() throws Exception {
        return businessBeanBindingRecaudacionLocal.consultarCobranzaActual();
    }

//    @Override
//    public SuministroRecibosPendientes buscarRecibos_del_SuministroPendiente(Long num_inscripcion) throws Exception {
//        return businessBeanBindingRecaudacionLocal.buscarRecibos_del_SuministroPendiente(num_inscripcion);
//    }
    @Override
    public SuministroRecibosPendientes buscarDocumentos_del_SuministroPendiente(Long num_inscripcion) throws Exception {
        return businessBeanBindingRecaudacionLocal.buscarDocumentos_del_SuministroPendiente(num_inscripcion);
    }

    @Override
    public void generarTicketsDepositos(Date fechaRecaudacion, List<TO_OficinaCars> listOficinasCars) throws Exception {
        businessBeanBindingRecaudacionLocal.generarTicketsDepositos(fechaRecaudacion, listOficinasCars);
    }

    @Override
    public List<TO_TicketDeposito> obtenerTicketDepositoGenerados() throws Exception {
        return businessBeanBindingRecaudacionLocal.obtenerTicketDepositoGenerados();
    }

    @Override
    public String marcarRecaudacionParaDeposito(List<TO_RecaudacionDeposito> lRecDeposito, Boolean soloEfectivo) throws Exception {
        return businessBeanBindingRecaudacionLocal.marcarRecaudacionParaDeposito(lRecDeposito, soloEfectivo);
    }

    @Override
    public boolean verificarCierreCajero(String dniUsuario, Date fechaCierre) throws Exception {
        return businessBeanBindingRecaudacionLocal.verificarCierreCajero(dniUsuario, fechaCierre);
    }

    @Override
    public boolean verificarCierreOficina(Long idOficina, Date fechaCierre) throws Exception {
        return businessBeanBindingRecaudacionLocal.verificarCierreOficina(idOficina, fechaCierre);
    }

    @Override
    public List<TO_RecaudacionDeposito> buscarRecaudacionPendienteDeposito(String dniRecaudador, Boolean soloEfectivo) throws Exception {
        return businessBeanBindingRecaudacionLocal.buscarRecaudacionPendienteDeposito(dniRecaudador, soloEfectivo);
    }

    @Override
    public TO_TicketDeposito buscarTicketDeposito(Long idCorrTicket, Date fechaRecaudacion) throws Exception {
        return businessBeanBindingRecaudacionLocal.buscarTicketDeposito(idCorrTicket, fechaRecaudacion);
    }

    @Override
    public List<TO_DepositoRemito> obtenerDepositosARegistrarVouchers(Date fecRecaudacion) throws Exception {
        return businessBeanBindingRecaudacionLocal.obtenerDepositosARegistrarVouchers(fecRecaudacion);
    }

    @Override
    public void registrarVouchersDeposito(Long idCorrTicket, String codigoCheque, List<TO_Voucher> lVouchers) throws Exception {
        businessBeanBindingRecaudacionLocal.registrarVouchersDeposito(idCorrTicket, codigoCheque, lVouchers);
    }

    @Override
    public List<TO_RecaudacionRemito> obtenerRecaudacionParaRemito() throws Exception {
        return businessBeanBindingRecaudacionLocal.obtenerRecaudacionParaRemito();
    }

    @Override
    public String generarRemitoDeDeposito(List<TO_RecaudacionRemito> lRecRemito) throws Exception {
        return businessBeanBindingRecaudacionLocal.generarRemitoDeDeposito(lRecRemito);
    }

    @Override
    public List<RecaudacionChequeDeposito> obtenerRecaudacionChequeDeposito(Date fechaRecaudacion) throws Exception {
        return businessBeanBindingRecaudacionLocal.obtenerRecaudacionChequeDeposito(fechaRecaudacion);
    }

    @Override
    public List<RecaudacionTarjetaDeposito> obtenerRecaudacionTarjetaDeposito(Date fechaRecaudacion, Integer idTarjeta) throws Exception {
        return businessBeanBindingRecaudacionLocal.obtenerRecaudacionTarjetaDeposito(fechaRecaudacion, idTarjeta);
    }

    @Override
    public void verificarDuplicadoPlanillaDeposito(Long ticketDeposito, String dniRecaudador) throws Exception {
        businessBeanBindingRecaudacionLocal.verificarDuplicadoPlanillaDeposito(ticketDeposito, dniRecaudador);
    }

    @Override
    public void verificarDuplicadoPlanillaRemito(Long ticketDeposito, Long idCorrOficina) throws Exception {
        businessBeanBindingRecaudacionLocal.verificarDuplicadoPlanillaRemito(ticketDeposito, idCorrOficina);
    }

    @Override
    public void verificarDuplicadoComprobanteVoucher(Long ticketDeposito, Long idCorrOficina) throws Exception {
        businessBeanBindingRecaudacionLocal.verificarDuplicadoComprobanteVoucher(ticketDeposito, idCorrOficina);
    }

    @Override
    public List<TO_RecaudacionRemitoDetalle> obtenerDetallesRemitoXTicket(Long idCorrTicket) throws Exception {
        return businessBeanBindingRecaudacionLocal.obtenerDetallesRemitoXTicket(idCorrTicket);
    }

    @Override
    public List<TO_Cars> buscarTodosCars() throws Exception {
        return businessBeanBindingRecaudacionLocal.buscarTodosCars();
    }

    @Override
    public List<TbCars> buscarCarsPorOficina(Long idCorrOficina) throws Exception {
        return businessBeanBindingRecaudacionLocal.buscarCarsPorOficina(idCorrOficina);
    }

    @Override
    public void registrarCars(TO_Cars toCars) throws Exception {
        businessBeanBindingRecaudacionLocal.registrarCars(toCars);
    }

    @Override
    public TO_Cars buscarCarsPorId(Long idCorrCars) throws Exception {
        return businessBeanBindingRecaudacionLocal.buscarCarsPorId(idCorrCars);
    }

    @Override
    public void actualizarCars(TO_Cars toCars) throws Exception {
        businessBeanBindingRecaudacionLocal.actualizarCars(toCars);
    }

    @Override
    public List<TO_OficinaCars> obtenerOficinasCarsParaDeposito() throws Exception {
        return businessBeanBindingRecaudacionLocal.obtenerOficinasCarsParaDeposito();
    }

    @Override
    public String isUsuarioAdminCars(String dniRecaudador) throws Exception {
        return businessBeanBindingRecaudacionLocal.isUsuarioAdminCars(dniRecaudador);
    }

    @Override
    public List<TO_TicketDeposito> buscarDepositosParaRecaudador(Long idCorrOficina, Long idCorrCars, Date fechaRecaudacion) throws Exception {
        return businessBeanBindingRecaudacionLocal.buscarDepositosParaRecaudador(idCorrOficina, idCorrCars, fechaRecaudacion);
    }

    @Override
    public String generarArchivoBanco(List<String> listaBancos) throws Exception {
        return businessBeanBindingRecaudacionLocal.generarArchivoBanco(listaBancos);
    }

    @Override
    public void anularTicketsDeposito(List<Long> listaTickets) throws Exception {
        businessBeanBindingRecaudacionLocal.anularTicketsDeposito(listaTickets);
    }

    @Override
    public List<TO_Voucher> obtenerVouchersAConfirmar(Long ticketDeposito) throws Exception {
        return businessBeanBindingRecaudacionLocal.obtenerVouchersAConfirmar(ticketDeposito);
    }

    @Override
    public void confirmarVoucherDeposito(Long idCorrVoucher) throws Exception {
        businessBeanBindingRecaudacionLocal.confirmarVoucherDeposito(idCorrVoucher);
    }

    @Override
    public void corregirVoucherDeposito(TO_Voucher tVoucher) throws Exception {
        businessBeanBindingRecaudacionLocal.corregirVoucherDeposito(tVoucher);
    }
    
    @Override
    public MontosVoucherBancario obtenerMontosVoucherBancario(Long ticketDeposito) throws Exception {
        return businessBeanBindingRecaudacionLocal.obtenerMontosVoucherBancario(ticketDeposito);
    }
    
    @Override
    public TO_InfoSuministroParaPagoElectronico obtenerTO_InfoSuministroParaPagoElectronico(Long numSuministro)throws Exception{
        return businessBeanBindingRecaudacionLocal.obtenerTO_InfoSuministroParaPagoElectronico(numSuministro);
    }
    
    @Override
    public TO_InfoSuministroParaPagoElectronico obtenerTO_InfoSuministroParaPagoElectronicoVigente(String tokenParaPago) throws Exception{
        return businessBeanBindingRecaudacionLocal.obtenerTO_InfoSuministroParaPagoElectronicoVigente(tokenParaPago);
    }
    
    @Override
    public void actualizarFechaFinalizacionSesion(String tokenParaPago, Date fechaFinalizacionSesion) throws Exception{
        businessBeanBindingRecaudacionLocal.actualizarFechaFinalizacionSesion(tokenParaPago, fechaFinalizacionSesion);
    }
    
    @Override
    public TO_InfoSuministroParaPagoElectronico obtenerTO_InfoSuministroParaPagoElectronicoSinSession(Long numSuministro) throws Exception{
        return businessBeanBindingRecaudacionLocal.obtenerTO_InfoSuministroParaPagoElectronicoSinSession(numSuministro);
    }
    
    @Override
    public void registrarVouchersDepositoCorregir(Long idCorrTicket, String codigoCheque, List<TO_Voucher> lVouchers) throws Exception {
        businessBeanBindingRecaudacionLocal.registrarVouchersDepositoCorregir(idCorrTicket, codigoCheque, lVouchers);
    }
    
    @Override
    public void actualizarFechaFinalizacionSesionNeoVISA(String tokenParaPago, String tokenSeguridadVISA, String tokenSessionVISA, Date fechaFinalizacionSesion) throws Exception{
        businessBeanBindingRecaudacionLocal.actualizarFechaFinalizacionSesionNeoVISA(tokenParaPago, tokenSeguridadVISA, tokenSessionVISA, fechaFinalizacionSesion);
    }
    
    @Override
    public Boolean ultimoCorteSuministroEsCorteDrastico(Long num_inscripcion) throws Exception{
        return this.businessBeanBindingRecaudacionLocal.ultimoCorteSuministroEsCorteDrastico(num_inscripcion);
    }
    
    @Override
    public TO_InfoDeudaTotalSuministro obtenerTO_InfoDeudaTotalSuministro(Long numSuministro) throws Exception{
        return this.businessBeanBindingRecaudacionLocal.obtenerTO_InfoDeudaTotalSuministro(numSuministro);
    }
    
    @Override
    public TO_InfoSuministroParaPagoElectronico obtenerInformacionSuministroParaPagoElectronico_Especial(Long numSuministro) throws Exception{
        return this.businessBeanBindingRecaudacionLocal.obtenerInformacionSuministroParaPagoElectronico_Especial(numSuministro);
    }
    
    @Override
    public void actualizarFechaFinalizacionSesion_PagoEspecial(String tokenParaPago, Date fechaFinalizacionSesion, List<TbSesionPagoVisaDetalleRecibos> listaSesionPagoVisaDetalleRecibos, BigDecimal montoTotalAPagar) throws Exception{
        this.businessBeanBindingRecaudacionLocal.actualizarFechaFinalizacionSesion_PagoEspecial(tokenParaPago, fechaFinalizacionSesion, listaSesionPagoVisaDetalleRecibos, montoTotalAPagar);
    }
    
    @Override
    public void validandoEstadoSistemaEPS(Integer numSistemaEPS) throws Exception{
        this.businessBeanBindingRecaudacionLocal.validandoEstadoSistemaEPS(numSistemaEPS);
    }
    
    @Override
    public TO_InfoComprobanteParaPagoElectronico obtenerTO_InfoComprobanteParaPagoElectronico(String serieRecibo, String codigoRecibo, String verificacionRecibo, String tipoComprobante) throws Exception{
        return this.businessBeanBindingRecaudacionLocal.obtenerTO_InfoComprobanteParaPagoElectronico(serieRecibo, codigoRecibo, verificacionRecibo, tipoComprobante);
    }
    
    @Override
    public List<TbReciboFacturacion> buscarRecibos_del_Suministros_con_nota(Long num_inscripcion) throws Exception {
        return businessBeanBindingRecaudacionLocal.buscarRecibos_del_Suministros_con_nota(num_inscripcion);
    }
    
    @Override
    public TO_InfoDeudaSegunCantidadRecibosMasAntiguosSuministro obtenerTO_InfoDeudaSegunCantidadRecibosMasAntiguosSuministro(Long numSuministro, int cantidadRecibosAConsultar, boolean isBCP) throws Exception {
        return businessBeanBindingRecaudacionLocal.obtenerTO_InfoDeudaSegunCantidadRecibosMasAntiguosSuministro(numSuministro, cantidadRecibosAConsultar, isBCP);
    }
    
    @Override
    public TbReaperturaCajeroAutorizado registrarAutorizacionReaperturaCajaRecaudador(String dniRecaudador, Date fechaAutorizada) {
        return this.businessBeanBindingRecaudacionLocal.registrarAutorizacionReaperturaCajaRecaudador(dniRecaudador, fechaAutorizada);
    }
    
    @Override
    public ReaperturaCajaRecaudador buscarParaReaperturaCajaACajero() throws Exception {
        return this.businessBeanBindingRecaudacionLocal.buscarParaReaperturaCajaACajero();
    }
    
    @Override
    public void reaperturandoCajaARecaudador() throws Exception {
        this.businessBeanBindingRecaudacionLocal.reaperturandoCajaARecaudador();
    }
    
    @Override
    public TableBeanBinding_App_Gotita_Cliente obtenerCliente(Long numSuministro) throws Exception {
        return this.businessBeanBindingRecaudacionLocal.obtenerCliente(numSuministro);
    }
    
    @Override
    public List<TableBeanBinding_App_Gotita_Recibos> obtenerRecibos(Long numSuministro) throws Exception { 
        return this.businessBeanBindingRecaudacionLocal.obtenerRecibos(numSuministro);
    }
    
    @Override
    public List<TableBeanBinding_App_Gotita_Pagos> obtenerPagos(Long numSuministro) throws Exception { 
        return this.businessBeanBindingRecaudacionLocal.obtenerPagos(numSuministro);
    }
    
    @Override
    public TbRecaudadorCanalPago buscarTbRecaudadorCanalPago(String dniRecaudador, String idCanal) throws Exception {
        return this.businessBeanBindingRecaudacionLocal.buscarTbRecaudadorCanalPago(dniRecaudador, idCanal);
    }
}
