/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package recaudacion.delegate;

import comercial.entity.TbAfiliadoPagoProgramadoVisanet;
import comercial.entity.TbCars;
import comercial.entity.TbCheque;
import comercial.entity.TbCierreCajeroAutorizado;
import comercial.entity.TbCierreOficinaAutorizado;
import comercial.entity.TbLiquidacionDiaria;
import comercial.entity.TbNota;
import comercial.entity.TbNotaCobranza;
import comercial.entity.TbOficinaRecaudacion;
import comercial.entity.TbPredioDeudasPendientesRecibos;
import comercial.entity.TbReaperturaCajeroAutorizado;
import comercial.entity.TbRecaudacionDiariaAnulacionAutorizada;
import comercial.entity.TbRecaudador;
import comercial.entity.TbRecaudadorCanalPago;
import comercial.entity.TbReciboColateral;
import comercial.entity.TbReciboFacturacion;
import comercial.entity.TbReciboFacturacionCargos;
import comercial.entity.TbSesionPagoVisaDetalleRecibos;
import comercial.entity.TbSolicitudServicio;
import comercial.entity.TbSuministroAutorizacionPagoEspecial;
import comercial.entity.TbSupervisor;
import comercial.entity.TbTipoPagoRecibo;
import comercial.entity.TbTransaccionPagoExterna;
import exceptions.ExceptionAdministrarPagos;
import exceptions.ExceptionAdministrarSuministro;
import exceptions.ExceptionRecaudacion;
import exceptions.ExceptionUsuario;
import helper.Fecha;
import java.math.BigDecimal;
import java.util.Date;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import pojo.CierreCajaDiario;
import pojo.DatosAfiliacionDebitoAutomatico;
import pojo.DatosParaPagoEspecialSinSesion;
import pojo.DatosPedidoPagoQR;
import pojo.DatosPedidoPagoWeb;
import pojo.DatosTicketPago;
import pojo.MontosVoucherBancario;
import pojo.PagoComprobanteElectronico;
import pojo.PagoRecibo;
import pojo.ReaperturaCajaRecaudador;
import pojo.RecaudacionChequeDeposito;
import pojo.RecaudacionTarjetaDeposito;
import pojo.Recaudador;
import pojo.ReciboFacturacionSanearCliente;
import pojo.SuministroRecibosPendientes;
import pojo.SuministroSaldoFavor;
import pojo.Supervisor;
import pojo.TableBeanBinding_App_Gotita_Cliente;
import pojo.TableBeanBinding_App_Gotita_Pagos;
import pojo.TableBeanBinding_App_Gotita_Recibos;
import pojo.TableBeanBinding_Relacion_Comprobantes_Anulacion_Recaudacion;
import pojo.TableBeanBinding_SuministroMensajesReciboFacturacion;
import pojo.TableBeanBinding_SuministroReciboFacturacion;
import pojo.rec_TablaBeanBinding_Cajeros_con_o_sin_Cierre;
import pojo.rec_TableBeanBinding_DetalleLiquidacion;
import pojo.rec_TableBeanBinding_DetalleReciboColat;
import pojo.rec_TableBeanBinding_DetalleReciboNota;
import pojo.rec_TableBeanBinding_DetalleRecibo_Suministro;
import pojo.rec_TableBeanBinding_Nota_Pago_Busqueda_Avanzada;
import pojo.rec_TableBeanBinding_Recibo_Colateral_Busqueda_Avanzada;
import pojo.rec_TableBeanBinding_Recibo_Facturacion_Busqueda_Avanzada;
import recaudacion.facade.FacadeBeanBindingRecaudacionLocal;
import recaudacion.facade.FacadePagosLocal;
import to.TO_Cars;
import to.TO_ComprobanteElectronico;
import to.TO_DepositoRemito;
import to.TO_DetallePagoDoble;
import to.TO_InfoComprobanteParaPagoElectronico;
import to.TO_InfoDeudaSegunCantidadRecibosMasAntiguosSuministro;
import to.TO_InfoDeudaTotalSuministro;
import to.TO_InfoSuministroParaPagoElectronico;
import to.TO_OficinaCars;
import to.TO_PagoReciboEntidadFinanciera;
import to.TO_RecaudacionDeposito;
import to.TO_RecaudacionRemito;
import to.TO_RecaudacionRemitoDetalle;
import to.TO_ReciboFacturacion;
import to.TO_ReciboPagado;
import to.TO_Respuesta;
import to.TO_SuministroHeader;
import to.TO_TicketDeposito;
import to.TO_Voucher;

/**
 *
 * @author cmop
 */
public class DelegateRecaudacion {

    private FacadePagosLocal facadePagosLocal;
    @Autowired
    private FacadeBeanBindingRecaudacionLocal facadeBeanBindingRecaudacionLocal;    

    public void setfacadePagosLocal(FacadePagosLocal facadePagosLocal) {
        this.facadePagosLocal = facadePagosLocal;
    }

    public FacadePagosLocal getfacadePagosLocal() {
        return facadePagosLocal;
    }

    public TO_ReciboPagado pagarReciboColateral(TbReciboColateral tbReciboColateral, PagoRecibo pagoRecibo) throws Exception {
        return facadePagosLocal.pagarReciboColateral(tbReciboColateral, pagoRecibo);
    }

//    public boolean pagarReciboNota(TbNota tbNota) throws Exception {
//        return facadePagosLocal.pagarReciboNota(tbNota);
//    }

//    public boolean pagarReciboFacturacionCheque(String num_cheque,int id_banco, float monto) throws Exception {
//        return facadePagosLocal.pagarReciboFacturacionCheque(num_cheque, id_banco,  monto);
//    }
    public TO_ReciboPagado pagarReciboFacturacionCheque(TbCheque tbCheque, List listaRecibos) throws Exception {
        return facadePagosLocal.pagarReciboFacturacionCheque(tbCheque, listaRecibos);
    }

    public TbReciboColateral buscarReciboColateral(String reccol_serie, String reccol_codigo, String reccol_verificacion) throws Exception {
        return facadePagosLocal.buscarReciboColateral(reccol_serie, reccol_codigo, reccol_verificacion);
    }

    public void verificarUsuarioRecaudador() throws ExceptionAdministrarPagos {
        facadePagosLocal.verificarUsuarioRecaudador();
    }

    public TbReciboFacturacion buscarReciboFacturacion(String serie, String codigo, String verfi) throws ExceptionRecaudacion {
        return facadePagosLocal.buscarReciboFacturacion(serie, codigo, verfi);
    }
    
    public TbReciboFacturacion buscarReciboFacturacionByMesAnioSuministro(Integer mes, Integer anio, Long suministro) throws ExceptionRecaudacion {
        return facadePagosLocal.buscarReciboFacturacionByMesAnioSuministro(mes, anio, suministro);
    }
    
    public TO_ReciboPagado pagarReciboFacturacion(PagoRecibo pagoRecibo) throws Exception{
        return facadePagosLocal.pagarReciboFacturacion(pagoRecibo);
    }

    public TbNota buscarReciboNota(String serie, String codigo, String verificacion) throws Exception {
        return facadePagosLocal.buscarReciboNota(serie, codigo, verificacion);
    }

    public List<TbReciboFacturacionCargos> buscarTbReciboFacturacionCargos(long idCorrRecfac) throws ExceptionRecaudacion {
        return facadePagosLocal.buscarTbReciboFacturacionCargos(idCorrRecfac);
    }

    public List<rec_TableBeanBinding_DetalleReciboColat> getDetalleRecibo(String reccol_serie, String reccol_codigo, String reccol_verificacion) throws Exception {
        return facadePagosLocal.getDetalleRecibo(reccol_serie, reccol_codigo, reccol_verificacion);
    }

    public List<rec_TableBeanBinding_DetalleReciboNota> getDetalleReciboNota(long idCorrNota) throws Exception {
        return facadePagosLocal.getDetalleReciboNota(idCorrNota);
    }

    public TbLiquidacionDiaria buscarLiquidacionDiariobyFecha(String fecha, int idProvincia, int idDistrito) throws Exception {
        return facadePagosLocal.buscarLiquidacionDiariobyFecha(fecha, idProvincia, idDistrito);
    }

    public boolean isLiquidacionDiaria(String fecha, int idProvincia, int idDistrito) throws Exception {
        return facadePagosLocal.isLiquidacionDiaria(fecha, idProvincia, idDistrito);
    }

    public List<rec_TableBeanBinding_DetalleLiquidacion> buscarConceptos_LiquidacionDiaria(String fecha, int id_provincia, int id_distrito) throws Exception {
        return facadePagosLocal.buscarConceptos_LiquidacionDiaria(fecha, id_provincia, id_distrito);
    }

    public String buscarFechaActual() {
        Fecha f = new Fecha();
        return f.getFecha();
    }

    public Long guardarConceptos_LiquidacionDiaria(String fecha, int id_provincia, int id_distrito) throws Exception {
        return facadePagosLocal.guardarConceptos_LiquidacionDiaria(fecha, id_provincia, id_distrito);
    }

    public List<TableBeanBinding_SuministroMensajesReciboFacturacion> buscarMensajesReciboFacturacionByCodCatasral(int id_provincia, int id_distrito, int id_sector, int id_manzana, int lote, int sublote, boolean islimitado, int idPeriodoAnio, int idPeriodMes, int idCiclo) throws Exception {
        return facadeBeanBindingRecaudacionLocal.buscarMensajesReciboFacturacionByCodCatasral(id_provincia, id_distrito, id_sector, id_manzana, lote, sublote, islimitado, idPeriodoAnio, idPeriodMes, idCiclo);
    }

    public TableBeanBinding_SuministroMensajesReciboFacturacion buscarMensajesReciboFacturacionByNumInscripcion(Long numInscripcion, int idPeriodoAnio, int idPeriodMes) throws Exception {
        return facadeBeanBindingRecaudacionLocal.buscarMensajesReciboFacturacionByNumInscripcion(numInscripcion, idPeriodoAnio, idPeriodMes);
    }

    public List<TableBeanBinding_SuministroReciboFacturacion> buscarReciboFacturacion(Long inscripcionOgrupo, int tipoBusqueda) throws Exception {
        return facadePagosLocal.buscarReciboFacturacion(inscripcionOgrupo, tipoBusqueda);
    }

    public ReciboFacturacionSanearCliente buscarReciboFacturacionSanearCliente(Long numInscripcion) throws Exception {
        return facadePagosLocal.buscarReciboFacturacionSanearCliente(numInscripcion);
    }

    public TO_SuministroHeader buscarSuministroNumInscripcion(Long numInscripcion) throws ExceptionUsuario, ExceptionAdministrarSuministro, Exception {
        return facadePagosLocal.buscarSuministroNumInscripcion(numInscripcion);
    }

    public void actualizarReciboFacturacion(TbReciboFacturacion tbReciboFacturacion) throws Exception {
        facadePagosLocal.actualizarReciboFacturacion(tbReciboFacturacion);
    }

    public String actualizarMensajesReciboFacturacionMasivoCodCatastral(int idProvincia, int idDistrito, int idSector, int idManzana, int lote, int sublote, String msjBasico, String msjAviso, String msjEspecial, String msjDirigido, int idPeriodoAnio, int idPeriodoMes, int idCiclo) throws Exception {
        return facadePagosLocal.actualizarMensajesReciboFacturacionMasivoCodCatastral(idProvincia, idDistrito, idSector, idManzana, lote, sublote, msjBasico, msjAviso, msjEspecial, msjDirigido, idPeriodoAnio, idPeriodoMes, idCiclo);
    }

    public String actualizarMensajesReciboFacturacionMasivoZona(int idProvincia, int idDistrito, String msjBasico, String msjAviso, String msjEspecial, String msjDirigido, int idPeriodoAnio, int idPeriodoMes, int numZona, int idCiclo) throws Exception {
        return facadePagosLocal.actualizarMensajesReciboFacturacionMasivoZona(idProvincia, idDistrito, msjBasico, msjAviso, msjEspecial, msjDirigido, idPeriodoAnio, idPeriodoMes, numZona, idCiclo);
    }

    public List<TableBeanBinding_SuministroMensajesReciboFacturacion> buscarMensajesReciboFacturacionByRangoCodCatasral(int id_provincia_o, int id_distrito_o, int id_sector_o, int id_manzana_o, int lote_o, int sublote_o, int lote_f, int sublote_f, boolean islimitado, int idPeriodoAnio, int idPeriodMes, int idCiclo) throws Exception {
        return facadeBeanBindingRecaudacionLocal.buscarMensajesReciboFacturacionByRangoCodCatasral(id_provincia_o, id_distrito_o, id_sector_o, id_manzana_o, lote_o, sublote_o, lote_f, sublote_f, islimitado, idPeriodoAnio, idPeriodMes, idCiclo);
    }

    public List<TableBeanBinding_SuministroMensajesReciboFacturacion> buscarMensajesReciboZona(int id_provincia, int id_distrito, int numZona, int idPeriodoAnio, int idPeriodMes, int idCiclo, boolean islimitado) throws Exception {
        return facadeBeanBindingRecaudacionLocal.buscarMensajesReciboZona(id_provincia, id_distrito, numZona, idPeriodoAnio, idPeriodMes, idCiclo, islimitado);
    }

    public String actualizarMensajesReciboFacturacionMasivoRangoCodCatastral(int idProvincia_o, int idDistrito_o, int idSector_o, int idManzana_o, int lote_o, int sublote_o, int lote_f, int sublote_f, String msjBasico, String msjAviso, String msjEspecial, String msjDirigido, int idPeriodoAnio, int idPeriodoMes, int idCiclo) throws Exception {
        return facadePagosLocal.actualizarMensajesReciboFacturacionMasivoRangoCodCatastral(idProvincia_o, idDistrito_o, idSector_o, idManzana_o, lote_o, sublote_o, lote_f, sublote_f, msjBasico, msjAviso, msjEspecial, msjDirigido, idPeriodoAnio, idPeriodoMes, idCiclo);
    }

    public String getCodigoReciboNotaXIdCorrNota(long idCorrNota) throws Exception {
        return facadePagosLocal.getCodigoReciboNotaXIdCorrNota(idCorrNota);
    }

    public TO_ReciboPagado pagarReciboFacturacion(TbReciboFacturacion tbReciboFacturacion, boolean estaEnSaneamiento, PagoRecibo pagoRecibo) throws Exception {
        return facadePagosLocal.pagarReciboFacturacion(tbReciboFacturacion, estaEnSaneamiento, pagoRecibo);
    }

    public List<TbReciboFacturacion> buscarRecibos_del_Suministros(Long num_inscripcion) throws Exception {
        return facadeBeanBindingRecaudacionLocal.buscarRecibos_del_Suministros(num_inscripcion);
    }

    public List<TO_ReciboFacturacion> buscarRecibos_del_SuministroTo(Long num_inscripcion) throws Exception {
        return this.facadeBeanBindingRecaudacionLocal.buscarRecibos_del_SuministroTo(num_inscripcion);
    }

    public List<rec_TableBeanBinding_DetalleRecibo_Suministro> buscarDetalle_Recibos_del_Suministros(Long id_recibo) throws Exception {
        return facadeBeanBindingRecaudacionLocal.buscarDetalle_Recibos_del_Suministros(id_recibo);
    }

    public List<TbOficinaRecaudacion> buscarTodasOficinasRecaudacion() throws Exception {
        return facadeBeanBindingRecaudacionLocal.buscarTodasOficinasRecaudacion();
    }

    public List<TbOficinaRecaudacion> buscarTodasOficinasRecaudacionHabilitadas() throws Exception {
        return facadeBeanBindingRecaudacionLocal.buscarTodasOficinasRecaudacionHabilitadas();
    }

    public List<TbRecaudador> buscarRecaudadores_x_Oficina(Long id_oficina) throws Exception {
        return facadeBeanBindingRecaudacionLocal.buscarRecaudadores_x_Oficina(id_oficina);
    }

    public List<Recaudador> buscarTodosRecaudadores() throws RuntimeException {
        return facadeBeanBindingRecaudacionLocal.buscarTodosRecaudadores();
    }

    public void registrarOficinaRecaudacion(TbOficinaRecaudacion oficinaRecaudacion) throws Exception {
        facadePagosLocal.registrarOficinaRecaudacion(oficinaRecaudacion);
    }

    public void actualizarOficinaRecaudacion(TbOficinaRecaudacion oficinaRecaudacion) throws Exception {
        facadePagosLocal.actualizarOficinaRecaudacion(oficinaRecaudacion);
    }

    public TbOficinaRecaudacion buscarOficinaRecaudacion(Long id_oficina) throws Exception {

        return facadePagosLocal.buscarOficinaRecaudacion(id_oficina);
    }

    public Recaudador buscarRecaudador(String dniRecaudador) throws RuntimeException {
        return facadeBeanBindingRecaudacionLocal.buscarRecaudador(dniRecaudador);
    }

    public Supervisor buscarAutoSupervisor() throws RuntimeException {
        return facadeBeanBindingRecaudacionLocal.buscarAutoSupervisor();
    }

    public Supervisor buscarAutoSupervisorAdmin() throws RuntimeException {
        return facadeBeanBindingRecaudacionLocal.buscarAutoSupervisorAdmin();
    }

    public TbRecaudador registrarRecaudador(Recaudador recaudador) throws Exception {
        return facadeBeanBindingRecaudacionLocal.registrarRecaudador(recaudador);
    }

    public TbRecaudador actualizarRecaudador(Recaudador recaudador) throws Exception {
        return facadeBeanBindingRecaudacionLocal.actualizarRecaudador(recaudador);
    }

    public boolean isCajeroCerrado(String dni) throws Exception {
        return facadePagosLocal.isCajeroCerrado(dni);
    }


    public boolean isOficinaCerrada(String dni) throws Exception {
        return facadePagosLocal.isOficinaCerrada(dni);
    }
    
    public boolean isOficinaCerradaPorSupervisor(String dni) throws Exception {
        return facadePagosLocal.isOficinaCerradaPorSupervisor(dni);
    }

    public String isUsuarioEsRecaudador(String dniRecaudador) throws Exception {
        Recaudador recaudador = facadeBeanBindingRecaudacionLocal.buscarRecaudador(dniRecaudador);
        if (recaudador != null) {
            if (recaudador.isHabilitado()) {
                return "true";
            } else {
                return "UD. NO ESTA HABILITADO PARA RECAUDAR DINERO";
            }
        } else {
            return "UD. NO SE ENCUENTRA EN LA LISTA DE RECAUDADORES";
        }
    }
    
    public String isUsuarioEsSupervisor(String dniSupervisor) throws Exception {
        TbSupervisor supervisor = facadeBeanBindingRecaudacionLocal.buscarTbSupervisor(dniSupervisor);
        if (supervisor != null) {
            if (supervisor.getFlagHabilitado()) {
                return "true";
            } else {
                return "USTED NO ESTA HABILITADO COMO SUPERVISOR";
            }
        } else {
            return "UD. NO SE ENCUENTRA EN LA LISTA DE SUPERVISORES";
        }
    }

    public CierreCajaDiario buscarCierreCajaDiariaCajero() throws RuntimeException {
        return facadeBeanBindingRecaudacionLocal.buscarCierreCajaDiariaCajero();
    }

    public CierreCajaDiario buscarCierreCajaDiariaOficina() throws RuntimeException {
        return facadeBeanBindingRecaudacionLocal.buscarCierreCajaDiariaOficina();
    }

    public List<TbSupervisor> buscarTodosSupervisores() throws Exception {
        return facadeBeanBindingRecaudacionLocal.buscarTodosSupervisores();
    }

    public TbSupervisor buscarTbSupervisor(String dniUsuario) throws Exception {
        return facadeBeanBindingRecaudacionLocal.buscarTbSupervisor(dniUsuario);
    }

    public void guardarTbSupervisor(TbSupervisor supervisor) throws Exception {
        facadeBeanBindingRecaudacionLocal.guardarTbSupervisor(supervisor);
    }

    public void actualizarTbSupervisor(TbSupervisor supervisor) throws Exception {
        facadeBeanBindingRecaudacionLocal.actualizarTbSupervisor(supervisor);
    }

    public void cerrarCajaDiariaPorRecaudador() throws Exception {
        facadeBeanBindingRecaudacionLocal.cerrarCajaDiariaPorRecaudador();
    }

    public void cerrarCajaDiariaPorOficina() throws Exception {
        facadeBeanBindingRecaudacionLocal.cerrarCajaDiariaPorOficina();
    }

    public Supervisor buscarSupervisor2(String dni) throws Exception {
        return facadeBeanBindingRecaudacionLocal.buscarSupervisor(dni);
    }

    public String isCajaDiaAnteriorCerrada(String dni_usuario) throws Exception {
        return facadePagosLocal.isCajaDiaAnteriorCerrada(dni_usuario);
    }
    
    public List<rec_TablaBeanBinding_Cajeros_con_o_sin_Cierre> buscarCajerosCerrados(Long idOficina, Date fec) throws Exception {
        return facadePagosLocal.buscarCajerosCerrados(idOficina, fec);
    }

    public List<Supervisor> buscarTodosSupervisores2() throws Exception {
        return facadeBeanBindingRecaudacionLocal.buscarTodosSupervisores2();
    }

    public TbSupervisor actualizarSupervisor(Supervisor supervisor) {
        return facadeBeanBindingRecaudacionLocal.actualizarSupervisor(supervisor);
    }

    public TbSupervisor registrarSupervisor(Supervisor supervisor) {
        return facadeBeanBindingRecaudacionLocal.registrarSupervisor(supervisor);
    }

    public List<Recaudador> obtenerRecaudadoresPorSupervisor(String dniSupervisor) {
        return facadeBeanBindingRecaudacionLocal.obtenerRecaudadoresPorSupervisor(dniSupervisor);
    }

    public TbCierreCajeroAutorizado registrarAutorizacionCierreCajaRecaudador(String dniRecaudador, Date fechaAutorizada) {
        return facadeBeanBindingRecaudacionLocal.registrarAutorizacionCierreCajaRecaudador(dniRecaudador, fechaAutorizada);
    }

    public TbCierreOficinaAutorizado registrarAutorizacionCierreCajaOficina(long idOficina, Date fechaAutorizada) {
        return facadeBeanBindingRecaudacionLocal.registrarAutorizacionCierreCajaOficina(idOficina, fechaAutorizada);
    }

    public TbReciboFacturacion buscarReciboXFlag(String serie, String codigo, String verfi, int flag) throws Exception {
        return facadePagosLocal.buscarReciboXFlag(serie, codigo, verfi, flag);
    }

    public TbPredioDeudasPendientesRecibos getPredioDeudasPendientesRecibosXIdCorrRecFac(Long idCorrRecfac) throws Exception {
        return facadePagosLocal.getPredioDeudasPendientesRecibosXIdCorrRecFac(idCorrRecfac);
    }

    public List<Long> guardarReciboFacturacionSanearCliente(Long numInscripcion, String numResolucion, Double montoTotal, Date fechaResolucion) throws Exception {
        return facadePagosLocal.guardarReciboFacturacionSanearCliente(numInscripcion, numResolucion, montoTotal, fechaResolucion);
    }

    public TO_ReciboPagado pagarReciboNota(PagoRecibo pagoRecibo) throws Exception {
        return facadePagosLocal.pagarReciboNota(pagoRecibo);
    }

    public boolean verificaOrigenRecaudador(int idProvincia, int idDistrito, String dni_recaudador) throws Exception {
        return facadePagosLocal.verificaOrigenRecaudador(idProvincia, idDistrito, dni_recaudador);
    }

    public List<TbOficinaRecaudacion> buscarOficinaxProvDist(int idProvincia, int idDistrito) throws Exception {
        return facadePagosLocal.buscarOficinaxProvDist(idProvincia, idDistrito);
    }

    public boolean isCajeroCerradoFecha(String dni_usuario, Date fecha)throws RuntimeException {
        return facadePagosLocal.isCajeroCerradoFecha(dni_usuario, fecha);
    }

    public boolean isOficinaCerrada(int numOficina, Date fecha) throws RuntimeException{
        return facadePagosLocal.isOficinaCerrada(numOficina, fecha);
    }

    public TO_Respuesta verificarPagarNota(TbNota tbNota, TbSolicitudServicio tbss) throws Exception {
         return facadePagosLocal.verificarPagarNota(tbNota, tbss);
    }

    public TO_Respuesta verificarPagarReciboFacturacion(TbReciboFacturacion tbReciboFacturacion) throws Exception {
        return facadePagosLocal.verificarPagarReciboFacturacion(tbReciboFacturacion);
    }

    public TO_Respuesta verificarPagarReciboColateral(TbReciboColateral recibocolateraltemporal, TbSolicitudServicio tbss)throws Exception {
         return facadePagosLocal.verificarPagarReciboColateral(recibocolateraltemporal , tbss);
    }
    
    public List<rec_TableBeanBinding_Recibo_Facturacion_Busqueda_Avanzada> buscarReciboFacturacion_x_numInscripcion(long num_inscripcion, Boolean anulados, Boolean soloRecibosPendientes) throws Exception {
        return facadePagosLocal.buscarReciboFacturacion_x_numInscripcion(num_inscripcion, anulados, soloRecibosPendientes);
    }
    
    public List<rec_TableBeanBinding_Recibo_Colateral_Busqueda_Avanzada> buscarReciboColateralBusquedaAvanzada(int opcion,long numSolicitud, long numInscripcion, String idTipoDoc, String numDoc, String nombre, String direccion, Boolean anulados) throws Exception {
        return facadePagosLocal.buscarReciboColateralBusquedaAvanzada(opcion,numSolicitud,numInscripcion,idTipoDoc,numDoc,nombre,direccion,anulados);
    }
    
    public List<rec_TableBeanBinding_Nota_Pago_Busqueda_Avanzada> buscarNotaPagoBusquedaAvanzada(int opcion,long numSolicitud, long numInscripcion, String idTipoDoc, String numDoc, String nombre, String direccion, Boolean anulados) throws Exception {
        return facadePagosLocal.buscarNotaPagoBusquedaAvanzada(opcion, numSolicitud, numInscripcion, idTipoDoc, numDoc, nombre, direccion, anulados);
    }
    public TbOficinaRecaudacion obtenerOficinaRecaudacionDeRecaudador(String dniRecaudador) throws Exception {
        return facadePagosLocal.obtenerOficinaRecaudacionDeRecaudador(dniRecaudador);
    }
    
    public List<TbTipoPagoRecibo> buscarTbTipoPagoRecibo() throws RuntimeException {
        return facadePagosLocal.buscarTbTipoPagoRecibo();
    }
   
    public List<TbTipoPagoRecibo> buscarTbTipoPagoReciboRecaudadorElectronico() throws RuntimeException {
        return facadePagosLocal.buscarTbTipoPagoReciboRecaudadorElectronico();
    }
    
    public List<TbRecaudador> buscarTbRecaudadoresElectronicos() throws RuntimeException {
        return facadePagosLocal.buscarTbRecaudadoresElectronicos();
    }
//    public SuministroRecibosPendientes buscarRecibos_del_SuministroPendiente(Long num_inscripcion) throws Exception{
//        return facadeBeanBindingRecaudacionLocal.buscarRecibos_del_SuministroPendiente(num_inscripcion);
//    }
    
    public SuministroRecibosPendientes buscarDocumentos_del_SuministroPendiente(Long num_inscripcion) throws Exception{
        return facadeBeanBindingRecaudacionLocal.buscarDocumentos_del_SuministroPendiente(num_inscripcion);
    }
    
    public TO_ReciboPagado pagarRecibosFacturacionSuministro(PagoRecibo pagoRecibo, List<Long> recibosPagar,List<Long> notasPagar,List<Long> notasCredito,List<Long> notasCobranza, Long idCorrSuministroAutorizacionPagoEspecial) throws Exception{
        return facadePagosLocal.pagarRecibosFacturacionSuministro(pagoRecibo, recibosPagar,notasPagar,notasCredito,notasCobranza, idCorrSuministroAutorizacionPagoEspecial);
    }
    
    public void pagarRecibosFacturacionPorEntidadFinanciera(String idEntidadFinancieraT, String planillaEntidadFinanciera, List<TO_PagoReciboEntidadFinanciera> listRecibos) throws Exception{
        facadePagosLocal.pagarRecibosFacturacionPorEntidadFinanciera(idEntidadFinancieraT, planillaEntidadFinanciera, listRecibos);
    }
    
    public void registrarPagosDobles(String idEntidadFinancieraT, String planillaEntidadFinanciera, List<TO_PagoReciboEntidadFinanciera> listRecibos) throws Exception{
        facadePagosLocal.registrarPagosDobles(idEntidadFinancieraT, planillaEntidadFinanciera, listRecibos);
    }
    
    public void registrarPagosNoEncontrados(String idEntidadFinancieraT, String planillaEntidadFinanciera, List<TO_PagoReciboEntidadFinanciera> listPagos) throws Exception{
        facadePagosLocal.registrarPagosNoEncontrados(idEntidadFinancieraT, planillaEntidadFinanciera, listPagos);
    }
    
    public TO_DetallePagoDoble buscarReciboPagoDoble(Integer idTipoDocumentoPagoT, String codRecibo)throws Exception{
        return facadePagosLocal.buscarReciboPagoDoble(idTipoDocumentoPagoT, codRecibo);
    }
    
    public SuministroRecibosPendientes buscarSuministroPagoAnticipo(Long suministro)throws Exception{
        return facadePagosLocal.buscarSuministroPagoAnticipo(suministro);
    }
    
    public TO_ReciboPagado realizarPagoAnticipo(PagoRecibo pagoRecibo)throws Exception{
        return facadePagosLocal.realizarPagoAnticipo(pagoRecibo);
    }
    
    public SuministroRecibosPendientes buscarSuministroPagoACuenta(Long suministro)throws Exception{
        return facadePagosLocal.buscarSuministroPagoACuenta(suministro);
    }
    
    public TO_ReciboPagado realizarPagoACuenta(PagoRecibo pagoRecibo)throws Exception{
        return facadePagosLocal.realizarPagoACuenta(pagoRecibo);
    }
    
    public TO_ReciboPagado registrarPagoDobleManual(PagoRecibo pagoRecibo)throws Exception{
        return facadePagosLocal.registrarPagoDobleManual(pagoRecibo);
    }
    
    public Long buscarTbRecaudacionDiariaPorTicket(Long numTicket) throws Exception{
        return facadePagosLocal.buscarTbRecaudacionDiariaPorTicket(numTicket);
    }
    
    public void generarTicketsDepositos(Date fechaRecaudacion, List<TO_OficinaCars> listOficinasCars) throws Exception{
        facadeBeanBindingRecaudacionLocal.generarTicketsDepositos(fechaRecaudacion, listOficinasCars);
    }
    
    public List<TO_TicketDeposito> obtenerTicketDepositoGenerados() throws Exception{
        return facadeBeanBindingRecaudacionLocal.obtenerTicketDepositoGenerados();
    }
    
    public String marcarRecaudacionParaDeposito(List<TO_RecaudacionDeposito> lRecDeposito, Boolean soloEfectivo) throws Exception{
        return facadeBeanBindingRecaudacionLocal.marcarRecaudacionParaDeposito(lRecDeposito, soloEfectivo);
    }
    
    public boolean verificarCierreCajero(String dniUsuario, Date fechaCierre) throws Exception{
        return facadeBeanBindingRecaudacionLocal.verificarCierreCajero(dniUsuario, fechaCierre);
    }
    
    public boolean verificarCierreOficina(Long idOficina, Date fechaCierre) throws Exception{
        return facadeBeanBindingRecaudacionLocal.verificarCierreOficina(idOficina, fechaCierre);
    }
    
    public List<TO_RecaudacionDeposito> buscarRecaudacionPendienteDeposito(String dniRecaudador, Boolean soloEfectivo)throws Exception{
        return facadeBeanBindingRecaudacionLocal.buscarRecaudacionPendienteDeposito(dniRecaudador, soloEfectivo);
    }
    
    public TO_TicketDeposito buscarTicketDeposito(Long idCorrTicket, Date fechaRecaudacion) throws Exception{
        return facadeBeanBindingRecaudacionLocal.buscarTicketDeposito(idCorrTicket, fechaRecaudacion);
    }
    
    public List<TO_DepositoRemito> obtenerDepositosARegistrarVouchers(Date fecRecaudacion)throws Exception{
        return facadeBeanBindingRecaudacionLocal.obtenerDepositosARegistrarVouchers(fecRecaudacion);
    }
    
    public void registrarVouchersDeposito(Long idCorrTicket, String codigoCheque, List<TO_Voucher> lVouchers)throws Exception{
        facadeBeanBindingRecaudacionLocal.registrarVouchersDeposito(idCorrTicket, codigoCheque, lVouchers);
    }
    
    public List<TO_RecaudacionRemito> obtenerRecaudacionParaRemito()throws Exception{
        return facadeBeanBindingRecaudacionLocal.obtenerRecaudacionParaRemito();
    }
    
    public String generarRemitoDeDeposito(List<TO_RecaudacionRemito> lRecRemito)throws Exception{
        return facadeBeanBindingRecaudacionLocal.generarRemitoDeDeposito(lRecRemito);
    }
    
    public List<RecaudacionChequeDeposito> obtenerRecaudacionChequeDeposito(Date fechaRecaudacion)throws Exception{
        return facadeBeanBindingRecaudacionLocal.obtenerRecaudacionChequeDeposito(fechaRecaudacion);
    }
    
    public List<RecaudacionTarjetaDeposito> obtenerRecaudacionTarjetaDeposito(Date fechaRecaudacion, Integer idTarjeta)throws Exception{
        return facadeBeanBindingRecaudacionLocal.obtenerRecaudacionTarjetaDeposito(fechaRecaudacion, idTarjeta);
    }
    public TbNota buscarNotaXIdCorrTbNota(long idCorrTbNota) throws ExceptionRecaudacion{
        return facadePagosLocal.buscarNotaXIdCorrTbNota(idCorrTbNota);
    }
    
    public void verificarDuplicadoPlanillaDeposito(Long ticketDeposito, String dniRecaudador) throws Exception{
        facadeBeanBindingRecaudacionLocal.verificarDuplicadoPlanillaDeposito(ticketDeposito, dniRecaudador);
    }
    
    public void verificarDuplicadoPlanillaRemito(Long ticketDeposito, Long idCorrOficina) throws Exception{
        facadeBeanBindingRecaudacionLocal.verificarDuplicadoPlanillaRemito(ticketDeposito, idCorrOficina);
    }
    
    public void verificarDuplicadoComprobanteVoucher(Long ticketDeposito, Long idCorrOficina) throws Exception{
        facadeBeanBindingRecaudacionLocal.verificarDuplicadoComprobanteVoucher(ticketDeposito, idCorrOficina);
    }
    
    public List<TO_RecaudacionRemitoDetalle> obtenerDetallesRemitoXTicket(Long idCorrTicket)throws Exception{
        return facadeBeanBindingRecaudacionLocal.obtenerDetallesRemitoXTicket(idCorrTicket);
    }
    
    public List<TO_Cars> buscarTodosCars()throws Exception{
        return facadeBeanBindingRecaudacionLocal.buscarTodosCars();
    }
    
    public List<TbCars> buscarCarsPorOficina(Long idCorrOficina) throws Exception{
        return facadeBeanBindingRecaudacionLocal.buscarCarsPorOficina(idCorrOficina);
    }
    
    public void registrarCars(TO_Cars toCars)throws Exception{
        facadeBeanBindingRecaudacionLocal.registrarCars(toCars);
    }
    
    public TO_Cars buscarCarsPorId(Long idCorrCars) throws Exception{
        return facadeBeanBindingRecaudacionLocal.buscarCarsPorId(idCorrCars);
    }
    
    public void actualizarCars(TO_Cars toCars)throws Exception{
        facadeBeanBindingRecaudacionLocal.actualizarCars(toCars);
    }
    
    public List<TO_OficinaCars> obtenerOficinasCarsParaDeposito()throws Exception{
        return facadeBeanBindingRecaudacionLocal.obtenerOficinasCarsParaDeposito();
    }
    
    public String isUsuarioAdminCars(String dniRecaudador)throws Exception{
        return facadeBeanBindingRecaudacionLocal.isUsuarioAdminCars(dniRecaudador);
    }
    
    public List<TO_TicketDeposito> buscarDepositosParaRecaudador(Long idCorrOficina, Long idCorrCars, Date fechaRecaudacion) throws Exception{
        return facadeBeanBindingRecaudacionLocal.buscarDepositosParaRecaudador(idCorrOficina, idCorrCars, fechaRecaudacion);
    }
    
    public DatosTicketPago buscarTicketPagoCorregir(Long idCorrTicket) throws Exception{
        return facadePagosLocal.buscarTicketPagoCorregir(idCorrTicket);
    }
    
    public DatosTicketPago buscarTicketPago(Integer idTipoBusqueda, Long idCorrTicket, String numDocumento) throws Exception{
        return facadePagosLocal.buscarTicketPago(idTipoBusqueda, idCorrTicket, numDocumento);
    }
    
    public void corregirTipoPagoEnTicket(PagoRecibo pagoRecibo)throws Exception{
        facadePagosLocal.corregirTipoPagoEnTicket(pagoRecibo);
    }
    
    public String generarArchivoBanco(List<String> listaBancos) throws Exception{
        return facadeBeanBindingRecaudacionLocal.generarArchivoBanco(listaBancos);
    }
    
    public void anularTicketsDeposito(List<Long> listaTickets)throws Exception{
        facadeBeanBindingRecaudacionLocal.anularTicketsDeposito(listaTickets);
    }
    
    public List<TO_Voucher> obtenerVouchersAConfirmar(Long ticketDeposito) throws Exception{
        return facadeBeanBindingRecaudacionLocal.obtenerVouchersAConfirmar(ticketDeposito);
    }
    
    public void confirmarVoucherDeposito(Long idCorrVoucher) throws Exception{
        facadeBeanBindingRecaudacionLocal.confirmarVoucherDeposito(idCorrVoucher);
    }
    
    public void corregirVoucherDeposito(TO_Voucher tVoucher) throws Exception{
        facadeBeanBindingRecaudacionLocal.corregirVoucherDeposito(tVoucher);
    }
    
    public void aplicarSaldoAFavorMasivo(List<Long> listSuministros) throws Exception{
        facadePagosLocal.aplicarSaldoAFavorMasivo(listSuministros);
    }
    
    public List<SuministroSaldoFavor> obtenerSuministrosSaldoAFavor(int idProv, int idDist) throws Exception{
        return facadePagosLocal.obtenerSuministrosSaldoAFavor(idProv, idDist);
    }
    
    public PagoComprobanteElectronico buscarComprobanteElectronico(String codComprobante)throws Exception{
        return facadePagosLocal.buscarComprobanteElectronico(codComprobante);
    }
    
    public TO_ReciboPagado pagarComprobanteElectronico(PagoRecibo pagoRecibo, List<TO_ComprobanteElectronico> comprobantes) throws Exception{
        return facadePagosLocal.pagarComprobanteElectronico(pagoRecibo, comprobantes);
    }
    
    public void autorizarPagoEspecialRecibos(TbSuministroAutorizacionPagoEspecial tbSuministroAutorizacionPagoEspecial) throws Exception {
        facadePagosLocal.autorizarPagoEspecialRecibos(tbSuministroAutorizacionPagoEspecial);
    }
    
    public void verificarAccesoUsuarioHost() throws Exception {
        facadePagosLocal.verificarAccesoUsuarioHost();
    }
    
    public TbNotaCobranza buscarNotaCobranzaXIdCorrNcob(Long idCorrNcob) throws ExceptionRecaudacion{
        return this.facadePagosLocal.buscarNotaCobranzaXIdCorrNcob(idCorrNcob);
    }
    
    public MontosVoucherBancario obtenerMontosVoucherBancario(Long ticketDeposito) throws Exception{
        return facadeBeanBindingRecaudacionLocal.obtenerMontosVoucherBancario(ticketDeposito);
    }
    
    public TO_InfoSuministroParaPagoElectronico obtenerTO_InfoSuministroParaPagoElectronico(Long numSuministro)throws Exception{
        return facadeBeanBindingRecaudacionLocal.obtenerTO_InfoSuministroParaPagoElectronico(numSuministro);
    }
    
    public TO_InfoSuministroParaPagoElectronico obtenerTO_InfoSuministroParaPagoElectronicoVigente(String tokenParaPago) throws Exception{
        return facadeBeanBindingRecaudacionLocal.obtenerTO_InfoSuministroParaPagoElectronicoVigente(tokenParaPago);
    }
    
    public void actualizarFechaFinalizacionSesion(String tokenParaPago, Date fechaFinalizacionSesion) throws Exception{
        facadeBeanBindingRecaudacionLocal.actualizarFechaFinalizacionSesion(tokenParaPago, fechaFinalizacionSesion);
    }
    
    public String buscarIdRecaudadorElectronico(String idTipoRecaudadorElectronico) throws Exception{
        return facadePagosLocal.buscarIdRecaudadorElectronico(idTipoRecaudadorElectronico);
    }
    
    public void registroPagoElectronico(String tokenParaPago, String idRecaudadorElectronico, String tipoPagoElectronicoRecibo) throws Exception{
        this.facadePagosLocal.registroPagoElectronico(tokenParaPago, idRecaudadorElectronico, tipoPagoElectronicoRecibo);
    }
    
    public TO_InfoSuministroParaPagoElectronico obtenerTO_InfoSuministroParaPagoElectronicoSinSession(Long numSuministro) throws Exception{
        return this.facadeBeanBindingRecaudacionLocal.obtenerTO_InfoSuministroParaPagoElectronicoSinSession(numSuministro);
    }
    
    public Long registroPagoCajeroElectronicoSinSession(Long numSuministro, BigDecimal montoDeuda, String dniRecaudadorElectronico, String tipoPagoElectronicoRecibo, String idTransaccion) throws Exception{
        return this.facadePagosLocal.registroPagoCajeroElectronicoSinSession(numSuministro, montoDeuda, dniRecaudadorElectronico, tipoPagoElectronicoRecibo, idTransaccion);
    }
    
    public List<TableBeanBinding_Relacion_Comprobantes_Anulacion_Recaudacion> anularPagoTicketRecaudacion(Long nroTicket, String idUsuarioAnulacion, String motivoAnulacion, TbRecaudacionDiariaAnulacionAutorizada tbRecaudacionDiariaAnulacionAutorizada) throws Exception{
        return this.facadePagosLocal.anularPagoTicketRecaudacion(nroTicket, idUsuarioAnulacion, motivoAnulacion, tbRecaudacionDiariaAnulacionAutorizada);
    }
    
    public void autorizarAnulacionPagoTicketRecaudacion(TbRecaudacionDiariaAnulacionAutorizada tbRecaudacionDiariaAnulacionAutorizada) throws Exception{
        this.facadePagosLocal.autorizarAnulacionPagoTicketRecaudacion(tbRecaudacionDiariaAnulacionAutorizada);
    }
    
    public TbRecaudacionDiariaAnulacionAutorizada buscarTbRecaudacionDiariaAnulacionAutorizadaByTicket(Long idCorrTicket) throws Exception{
        return this.facadePagosLocal.buscarTbRecaudacionDiariaAnulacionAutorizadaByTicket(idCorrTicket);
    }
    
    public DatosTicketPago buscarTicketPagoParaAnulacion(Long idCorrTicket) throws Exception{
        return this.facadePagosLocal.buscarTicketPagoParaAnulacion(idCorrTicket);
    }
    
    public void registrarVouchersDepositoCorregir(Long idCorrTicket, String codigoCheque, List<TO_Voucher> lVouchers)throws Exception{
        facadeBeanBindingRecaudacionLocal.registrarVouchersDepositoCorregir(idCorrTicket, codigoCheque, lVouchers);
    }
    
    public void actualizarFechaFinalizacionSesionNeoVISA(String tokenParaPago, String tokenSeguridadVISA, String tokenSessionVISA, Date fechaFinalizacionSesion) throws Exception{
        facadeBeanBindingRecaudacionLocal.actualizarFechaFinalizacionSesionNeoVISA(tokenParaPago, tokenSeguridadVISA, tokenSessionVISA, fechaFinalizacionSesion);
    }
    
    public Boolean ultimoCorteSuministroEsCorteDrastico(Long num_inscripcion) throws Exception{
        return this.facadeBeanBindingRecaudacionLocal.ultimoCorteSuministroEsCorteDrastico(num_inscripcion);
    }
    
    public Boolean pagarSuministrosPagoProgramado() throws Exception {
        return facadePagosLocal.pagarSuministrosPagoProgramado();
    }
    
    public void registrarTbTransaccionPagoExterna(String idTransaccion, String dniRecaudadorElectronico, Long numSuministro, BigDecimal montoDeuda) throws Exception{
        facadePagosLocal.registrarTbTransaccionPagoExterna(idTransaccion, dniRecaudadorElectronico, numSuministro, montoDeuda);
    }
    
    public TbTransaccionPagoExterna buscarTbTransaccionPagoExterna(String idTransaccion, String dniRecaudadorElectronico) throws Exception {
        return facadePagosLocal.buscarTbTransaccionPagoExterna(idTransaccion, dniRecaudadorElectronico);
    }
    
    public TO_InfoDeudaTotalSuministro obtenerTO_InfoDeudaTotalSuministro(Long numSuministro) throws Exception{
        return facadeBeanBindingRecaudacionLocal.obtenerTO_InfoDeudaTotalSuministro(numSuministro);
    }
    
    public List<TableBeanBinding_Relacion_Comprobantes_Anulacion_Recaudacion> anularPagoTicketRecaudacionNoTRACE(Long nroTicket, String idUsuarioAnulacion, String motivoAnulacion, TbRecaudacionDiariaAnulacionAutorizada tbRecaudacionDiariaAnulacionAutorizada, TbTransaccionPagoExterna tbTransaccionPagoExterna) throws Exception{
        return this.facadePagosLocal.anularPagoTicketRecaudacionNoTRACE(nroTicket, idUsuarioAnulacion, motivoAnulacion, tbRecaudacionDiariaAnulacionAutorizada, tbTransaccionPagoExterna);
    }
    
    public void registrarTbTransaccionPagoExternaReversoNoTerminado(String idTransaccion, String idUsuarioAnulacion, String motivoAnulacion) throws Exception{
        this.facadePagosLocal.registrarTbTransaccionPagoExternaReversoNoTerminado(idTransaccion, idUsuarioAnulacion, motivoAnulacion);
    }
    
    public TO_InfoSuministroParaPagoElectronico obtenerInformacionSuministroParaPagoElectronico_Especial(Long numSuministro) throws Exception{
        return this.facadeBeanBindingRecaudacionLocal.obtenerInformacionSuministroParaPagoElectronico_Especial(numSuministro);
    }
    
    public void actualizarFechaFinalizacionSesion_PagoEspecial(String tokenParaPago, Date fechaFinalizacionSesion, List<TbSesionPagoVisaDetalleRecibos> listaSesionPagoVisaDetalleRecibos, BigDecimal montoTotalAPagar) throws Exception{
        this.facadeBeanBindingRecaudacionLocal.actualizarFechaFinalizacionSesion_PagoEspecial(tokenParaPago, fechaFinalizacionSesion, listaSesionPagoVisaDetalleRecibos, montoTotalAPagar);
    }
    
    public void registroPagoElectronico_Especial(String tokenParaPago, String idRecaudadorElectronico, String tipoPagoElectronicoRecibo) throws Exception{
        this.facadePagosLocal.registroPagoElectronico_Especial(tokenParaPago, idRecaudadorElectronico, tipoPagoElectronicoRecibo);
    }
    
    public void validandoEstadoSistemaEPS(Integer numSistemaEPS) throws Exception{
        this.facadeBeanBindingRecaudacionLocal.validandoEstadoSistemaEPS(numSistemaEPS);
    }
    
    public TO_InfoComprobanteParaPagoElectronico obtenerTO_InfoComprobanteParaPagoElectronico(String serieRecibo, String codigoRecibo, String verificacionRecibo, String tipoComprobante) throws Exception{
        return this.facadeBeanBindingRecaudacionLocal.obtenerTO_InfoComprobanteParaPagoElectronico(serieRecibo, codigoRecibo, verificacionRecibo, tipoComprobante);
    }
    
    public void registrarPagoOtrosComprobantes_WS(String tokenParaPago, String idRecaudadorElectronico, String tipoPagoElectronicoRecibo) throws Exception{
        this.facadePagosLocal.registrarPagoOtrosComprobantes_WS(tokenParaPago, idRecaudadorElectronico, tipoPagoElectronicoRecibo);
    }

    public DatosAfiliacionDebitoAutomatico buscarDatosAfiliacionDebitoAutomatico(Long numInscripcion) throws Exception {
        return this.facadePagosLocal.buscarDatosAfiliacionDebitoAutomatico(numInscripcion);
    }
    
    public TbAfiliadoPagoProgramadoVisanet getAfiliadoDebitoAutomatico(Long idCorrAfiliadoPagoProgramadoVisanet) throws Exception {
        return this.facadePagosLocal.getAfiliadoDebitoAutomatico(idCorrAfiliadoPagoProgramadoVisanet);
    }

    public TbAfiliadoPagoProgramadoVisanet actualizarAfiliadoPagoProgramadoVisanet(TbAfiliadoPagoProgramadoVisanet tbAfiliadoPagoProgramadoVisanet, String idAsuntoEmail, String descripcion) throws Exception {
        return this.facadePagosLocal.actualizarAfiliadoPagoProgramadoVisanet(tbAfiliadoPagoProgramadoVisanet, idAsuntoEmail, descripcion);
    }
    
    public DatosPedidoPagoWeb buscarDatosPedidoPagoWeb(Long numPedido) throws Exception {
        return this.facadePagosLocal.buscarDatosPedidoPagoWeb(numPedido);
    }
    
    public List<TbReciboFacturacion> buscarRecibos_del_Suministros_con_nota(Long num_inscripcion) throws Exception {
        return facadeBeanBindingRecaudacionLocal.buscarRecibos_del_Suministros_con_nota(num_inscripcion);
    }

    public DatosPedidoPagoQR buscarDatosPedidoPagoQR(Long numPedido) throws Exception {
        return this.facadePagosLocal.buscarDatosPedidoPagoQR(numPedido);
    }
    
    public TO_InfoDeudaSegunCantidadRecibosMasAntiguosSuministro obtenerTO_InfoDeudaSegunCantidadRecibosMasAntiguosSuministro(Long numSuministro, int cantidadRecibosAConsultar, boolean isBCP) throws Exception {
        return this.facadeBeanBindingRecaudacionLocal.obtenerTO_InfoDeudaSegunCantidadRecibosMasAntiguosSuministro(numSuministro, cantidadRecibosAConsultar, isBCP);
    }
    
    public Long registroPagoEspecialCajeroElectronicoSinSession(DatosParaPagoEspecialSinSesion datosParaPagoEspecialSinSesion) throws Exception {
        return this.facadePagosLocal.registroPagoEspecialCajeroElectronicoSinSession(datosParaPagoEspecialSinSesion);
    }
    
    public TbReaperturaCajeroAutorizado registrarAutorizacionReaperturaCajaRecaudador(String dniRecaudador, Date fechaAutorizada) {
        return this.facadeBeanBindingRecaudacionLocal.registrarAutorizacionReaperturaCajaRecaudador(dniRecaudador, fechaAutorizada);
    }
    
    public ReaperturaCajaRecaudador buscarParaReaperturaCajaACajero() throws Exception {
        return this.facadeBeanBindingRecaudacionLocal.buscarParaReaperturaCajaACajero();
    }
    
    public void reaperturandoCajaARecaudador() throws Exception {
        this.facadeBeanBindingRecaudacionLocal.reaperturandoCajaARecaudador();
    }
    
    public Long registroPagoElectronicoGenericoDeRecaudadoresE(DatosParaPagoEspecialSinSesion datosParaPagoEspecialSinSesion) throws Exception {
        return this.facadePagosLocal.registroPagoElectronicoGenericoDeRecaudadoresE(datosParaPagoEspecialSinSesion);
    }
    
    public TableBeanBinding_App_Gotita_Cliente obtenerCliente(Long numSuministro) throws Exception {
        return this.facadeBeanBindingRecaudacionLocal.obtenerCliente(numSuministro);  
    }
    
    public List<TableBeanBinding_App_Gotita_Recibos> obtenerRecibos(Long numSuministro) throws Exception {
        return this.facadeBeanBindingRecaudacionLocal.obtenerRecibos(numSuministro);  
    }
    
    public List<TableBeanBinding_App_Gotita_Pagos> obtenerPagos(Long numSuministro) throws Exception {
        return this.facadeBeanBindingRecaudacionLocal.obtenerPagos(numSuministro);  
    }
    
    public SuministroSaldoFavor obtenerSuministrosSaldoAFavorPorSuministro(Long numSuministro) throws Exception {
        return this.facadePagosLocal.obtenerSuministrosSaldoAFavorPorSuministro(numSuministro);
    }
    
    public TbRecaudadorCanalPago buscarTbRecaudadorCanalPago(String dniRecaudador, String idCanal) throws Exception {
        return this.facadeBeanBindingRecaudacionLocal.buscarTbRecaudadorCanalPago(dniRecaudador, idCanal);
    }
    
    public DatosTicketPago buscarTicketPagoCambioRecaudador(Long idCorrTicket) throws Exception{
        return facadePagosLocal.buscarTicketPagoCambioRecaudador( idCorrTicket);
    }
    
    public void cambiarTicketPagoCambioRecaudador(Long idCorrTicket,String dniRecaudador) throws Exception {
        this.facadePagosLocal.cambiarTicketPagoCambioRecaudador(idCorrTicket,dniRecaudador);
    }
    
}
