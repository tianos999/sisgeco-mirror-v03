/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package recaudacion.dao;

import comercial.dao.entity.TbChequeFacadeLocal;
import comercial.dao.entity.TbChequePagosFacadeLocal;
import comercial.dao.entity.TbConceptosFacadeLocal;
import comercial.dao.entity.TbConvenioCuotasFacadeLocal;
import comercial.dao.entity.TbConvenioRecibosCargosFacadeLocal;
import comercial.dao.entity.TbConvenioRecibosFacadeLocal;
import comercial.dao.entity.TbLiquidacionDiariaFacadeLocal;
import comercial.dao.entity.TbNotaCobranzaFacadeLocal;
import comercial.dao.entity.TbPeriodoFacadeLocal;
import comercial.dao.entity.TbPredioDeudasPendientesRecibosFacadeLocal;
import comercial.dao.entity.TbProgramaCorteDetalleFacadeLocal;
import comercial.dao.entity.TbRecaudadorFacadeLocal;
import comercial.dao.entity.TbReciboColateralFacadeLocal;
import comercial.dao.entity.TbReciboElectronicoFacadeLocal;
import comercial.dao.entity.TbReciboFacturacionCargosFacadeLocal;
import comercial.dao.entity.TbReciboFacturacionFacadeLocal;
import comercial.dao.entity.TbReciboNotaFacadeLocal;
import comercial.dao.entity.TbSuministroFacadeLocal;
import comercial.dao.entity.facturacionelectronica.TbComprobantePagoFacadeLocal;
import comercial.entity.TbAfiliadoPagoProgramadoVisanet;
import comercial.entity.TbAsientosInterface;
import comercial.entity.TbCargosSuministro;
import comercial.entity.TbCheque;
import comercial.entity.TbChequePagos;
import comercial.entity.TbChequePagosPK;
import comercial.entity.TbCierreCajero;
import comercial.entity.TbCierreDiarioOficinaRecaudacion;
import comercial.entity.TbComprobantePago;
import comercial.entity.TbComprobantePagoDetalle;
import comercial.entity.TbConceptos;
import comercial.entity.TbConexionAgua;
import comercial.entity.TbConvenio;
import comercial.entity.TbConvenioCuotas;
import comercial.entity.TbConvenioCuotasPK;
import comercial.entity.TbConvenioRecibos;
import comercial.entity.TbConvenioRecibosCargos;
import comercial.entity.TbCorteServicioPeticion;
import comercial.entity.TbCuentaCorriente;
import comercial.entity.TbCuentaCorrienteDetalle;
import comercial.entity.TbLiquidacionDiaria;
import comercial.entity.TbMoraDescontar;
import comercial.entity.TbNota;
import comercial.entity.TbNotaCobranza;
import comercial.entity.TbNotaDetalleCargos;
import comercial.entity.TbOficinaRecaudacion;
import comercial.entity.TbPeriodo;
import comercial.entity.TbPredioDeudasPendientes;
import comercial.entity.TbPredioDeudasPendientesRecibos;
import comercial.entity.TbProgramaCorteDetalle;
import comercial.entity.TbRecaudacionDiaria;
import comercial.entity.TbRecaudacionDiariaSustento;
import comercial.entity.TbRecaudador;
import comercial.entity.TbRecaudadorPK;
import comercial.entity.TbReciboColateral;
import comercial.entity.TbReciboFacturacion;
import comercial.entity.TbReciboFacturacionCargos;
import comercial.entity.TbReclamo;
import comercial.entity.TbSeguimientoSolicitudServicio;
import comercial.entity.TbServicio;
import comercial.entity.TbSolicitudServicio;
import comercial.entity.TbSolicitudServiciosSolicitados;
import comercial.entity.TbSuministro;
import comercial.entity.TbTipoPagoRecibo;
import comercial.helper.Parametro;
import static comercial.helper.Parametro.IdTipoOrigenNotaCobranza_PAGO_DOBLE;
import contabilidad.dao.AdministrarAsientosContabilidadDAO;
import contabilidad.dao.entity.DAOTbAsientosContables;
import exceptions.ExceptionAdministrarPagos;
import exceptions.ExceptionComercial;
import exceptions.ExceptionRecaudacion;
import helper.Fecha;
import helper.OrdenaListas;
import java.io.Serializable;
import java.math.BigDecimal;
import java.sql.CallableStatement;
import java.sql.Connection;
import java.sql.SQLException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Collection;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import javax.sql.DataSource;
import org.hibernate.Criteria;
import org.hibernate.HibernateException;
import org.hibernate.Query;
import org.hibernate.Session;
import org.hibernate.Transaction;
import org.hibernate.criterion.Disjunction;
import org.hibernate.criterion.Expression;
import org.hibernate.criterion.Order;
import org.hibernate.criterion.Projections;
import org.hibernate.criterion.Restrictions;
import org.hibernate.transform.Transformers;
import org.hibernate.type.StandardBasicTypes;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import pojo.CabeceraArchivoBanco;
import pojo.DatosAfiliacionDebitoAutomatico;
import pojo.DatosPedidoPagoQR;
import pojo.DatosPedidoPagoWeb;
import pojo.DatosTicketPago;
import pojo.PagoCuotasConvenios;
import pojo.PagoRecibo;
import pojo.RecaudacionDiariaSustento;
import pojo.RegistroBanco;
import pojo.SolicitudSeguimiento;
import pojo.SuministroSaldoFavor;
import pojo.TableBeanBinding_Relacion_Comprobantes_Anulacion_Recaudacion;
import pojo.TableBeanBinding_SuministroReciboFacturacion;
import pojo.rec_TableBeanBinding_DetalleLiquidacion;
import pojo.rec_TableBeanBinding_DetalleReciboColat;
import pojo.rec_TableBeanBinding_DetalleReciboNota;
import seguridad.servicios.ServicioUsuario;
import to.TO_ReciboPagado;

/**
 *
 * @author cmop
 */
public class AdministrarPagos implements AdministrarPagosLocal {

    private TbReciboColateralFacadeLocal tbReciboColateralFacadeLocal;
    private TbReciboFacturacionFacadeLocal tbReciboFacturacionFacadeLocal;
    private TbReciboFacturacionCargosFacadeLocal tbReciboFacturacionCargosFacadeLocal;
    private TbReciboNotaFacadeLocal tbReciboNotaFacadeLocal;
    private TbReciboElectronicoFacadeLocal tbReciboElectronicoFacadeLocal;
    @Autowired
    private TbLiquidacionDiariaFacadeLocal tbLiquidacionDiariaFacadeLocal;
    @Autowired
    private ServicioUsuario servicioUsuario;
    @Autowired
    private BeanBindingRecaudacionDAO beanBindingRecaudacionDAO;
    private TbChequeFacadeLocal tbChequeFacadeLocal;
    private TbChequePagosFacadeLocal tbChequePagosFacadeLocal;
    private TbConvenioCuotasFacadeLocal tbConvenioCuotasFacadeLocal;
    private TbConvenioRecibosFacadeLocal tbConvenioRecibosFacadeLocal;
    private TbConvenioRecibosCargosFacadeLocal tbConvenioRecibosCargosFacadeLocal;
    private TbPredioDeudasPendientesRecibosFacadeLocal tbPredioDeudasPendientesRecibosFacadeLocal;
    @Autowired
    private AdministrarAsientosContabilidadDAO administrarAsientosContabilidadDAO;
    @Autowired
    private TbPeriodoFacadeLocal tbPeriodoFacadeLocal;
    @Autowired
    private TbRecaudadorFacadeLocal tbRecaudadorFacadeLocal;
    @Autowired
    private TbProgramaCorteDetalleFacadeLocal tbProgramaCorteDetalleFacadeLocal;
    @Autowired
    private TbNotaCobranzaFacadeLocal tbNotaCobranzaFacadeLocal;
    @Autowired
    private TbSuministroFacadeLocal tbSuministroFacadeLocal;
    @Autowired
    private TbComprobantePagoFacadeLocal tbComprobantePagoFacadeLocal;
    @Autowired
    private TbConceptosFacadeLocal tbConceptosFacadeLocal;

    public void setTbReciboColateralFacadeLocal(TbReciboColateralFacadeLocal tbReciboColateralFacadeLocal) {
        this.tbReciboColateralFacadeLocal = tbReciboColateralFacadeLocal;
    }

    public TbChequeFacadeLocal getTbChequeFacadeLocal() {
        return tbChequeFacadeLocal;
    }

    public void setTbChequeFacadeLocal(TbChequeFacadeLocal tbChequeFacadeLocal) {
        this.tbChequeFacadeLocal = tbChequeFacadeLocal;
    }

    public TbReciboColateralFacadeLocal getTbReciboColateralFacadeLocal() {
        return tbReciboColateralFacadeLocal;
    }

    public void setTbReciboFacturacionFacadeLocal(TbReciboFacturacionFacadeLocal tbReciboFacturacionFacadeLocal) {
        this.tbReciboFacturacionFacadeLocal = tbReciboFacturacionFacadeLocal;
    }

    public TbReciboFacturacionFacadeLocal getTbReciboFacturacionFacadeLocal() {
        return tbReciboFacturacionFacadeLocal;
    }

    public void setTbReciboFacturacionCargosFacadeLocal(TbReciboFacturacionCargosFacadeLocal tbReciboFacturacionCargosFacadeLocal) {
        this.tbReciboFacturacionCargosFacadeLocal = tbReciboFacturacionCargosFacadeLocal;
    }

    public TbReciboFacturacionCargosFacadeLocal getTbReciboFacturacionCargosFacadeLocal() {
        return tbReciboFacturacionCargosFacadeLocal;
    }

    public void setTbReciboNotaFacadeLocal(TbReciboNotaFacadeLocal tbReciboNotaFacadeLocal) {
        this.tbReciboNotaFacadeLocal = tbReciboNotaFacadeLocal;
    }

    public TbReciboNotaFacadeLocal getTbReciboNotaFacadeLocal() {
        return tbReciboNotaFacadeLocal;
    }

    public TbReciboElectronicoFacadeLocal getTbReciboElectronicoFacadeLocal() {
        return tbReciboElectronicoFacadeLocal;
    }

    public void setTbReciboElectronicoFacadeLocal(TbReciboElectronicoFacadeLocal tbReciboElectronicoFacadeLocal) {
        this.tbReciboElectronicoFacadeLocal = tbReciboElectronicoFacadeLocal;
    }
    
    public TbConvenioCuotasFacadeLocal getTbConvenioCuotasFacadeLocal() {
        return tbConvenioCuotasFacadeLocal;
    }

    public void setTbConvenioCuotasFacadeLocal(TbConvenioCuotasFacadeLocal tbConvenioCuotasFacadeLocal) {
        this.tbConvenioCuotasFacadeLocal = tbConvenioCuotasFacadeLocal;
    }

    public TbConvenioRecibosFacadeLocal getTbConvenioRecibosFacadeLocal() {
        return tbConvenioRecibosFacadeLocal;
    }

    public void setTbConvenioRecibosFacadeLocal(TbConvenioRecibosFacadeLocal tbConvenioRecibosFacadeLocal) {
        this.tbConvenioRecibosFacadeLocal = tbConvenioRecibosFacadeLocal;
    }

    public TbConvenioRecibosCargosFacadeLocal getTbConvenioRecibosCargosFacadeLocal() {
        return tbConvenioRecibosCargosFacadeLocal;
    }

    public void setTbConvenioRecibosCargosFacadeLocal(TbConvenioRecibosCargosFacadeLocal tbConvenioRecibosCargosFacadeLocal) {
        this.tbConvenioRecibosCargosFacadeLocal = tbConvenioRecibosCargosFacadeLocal;
    }

    public TbChequePagosFacadeLocal getTbChequePagosFacadeLocal() {
        return tbChequePagosFacadeLocal;
    }

    public void setTbChequePagosFacadeLocal(TbChequePagosFacadeLocal tbChequePagosFacadeLocal) {
        this.tbChequePagosFacadeLocal = tbChequePagosFacadeLocal;
    }

    public TbPredioDeudasPendientesRecibosFacadeLocal getTbPredioDeudasPendientesRecibosFacadeLocal() {
        return tbPredioDeudasPendientesRecibosFacadeLocal;
    }

    public void setTbPredioDeudasPendientesRecibosFacadeLocal(TbPredioDeudasPendientesRecibosFacadeLocal tbPredioDeudasPendientesRecibosFacadeLocal) {
        this.tbPredioDeudasPendientesRecibosFacadeLocal = tbPredioDeudasPendientesRecibosFacadeLocal;
    }

//******************************************************************************
    @Override
    public TbLiquidacionDiaria buscarLiquidacionDiariobyFecha(Session s, String fecha, int idProvincia, int idDistrito) throws Exception {
        return tbLiquidacionDiariaFacadeLocal.buscarLiquidacionDiariobyFecha(s, fecha, idProvincia, idDistrito);
    }

    @Override
    public boolean registrarReciboColateral(Session s, TbReciboColateral tbReciboColateral) throws Exception {
        tbReciboColateralFacadeLocal.create(s, tbReciboColateral);
        return true;
    }

    @Override
    public boolean actualizarReciboColateral(Session s, TbReciboColateral tbReciboColateral) throws Exception {
        tbReciboColateralFacadeLocal.edit(s, tbReciboColateral);
        return true;
    }

    @Override
    public TbReciboColateral buscarReciboColateral(Session s, String reccol_serie, String reccol_codigo, String reccol_verificacion) throws RuntimeException {
        return tbReciboColateralFacadeLocal.buscarReciboColateral(s, reccol_serie, reccol_codigo, reccol_verificacion);
    }

    @Override
    public List<rec_TableBeanBinding_DetalleReciboColat> getDetalleRecibo(Session s, String reccol_serie, String reccol_codigo, String reccol_verificacion) throws Exception {
        List<rec_TableBeanBinding_DetalleReciboColat> lista = null;
        try {

            Query consulta = s.getNamedQuery("rec_TableBeanBinding_DetalleReciboColat.getdetalleReciboColat").setString(0, reccol_serie).setString(1, reccol_codigo).setString(2, reccol_verificacion);

            lista = consulta.list();
        } catch (Exception e) {
            throw e;
        } finally {
        }
        if (lista.size() > 0) {
            return lista;
        } else {
            return null;
        }

    }

    @Override
    public List<rec_TableBeanBinding_DetalleReciboNota> getDetalleReciboNota(Session s, long idCorrNota) throws Exception {
        List<rec_TableBeanBinding_DetalleReciboNota> lista = null;
        try {

            Query consulta = s.getNamedQuery("rec_TableBeanBinding_DetalleReciboNota.getdetalleReciboNota").setLong(0, idCorrNota);

            lista = consulta.list();
        } catch (Exception e) {
            throw e;
        } finally {
        }
        if (lista.size() > 0) {
            return lista;
        } else {
            return null;
        }

    }

    @Override
    public TbReciboFacturacion buscarReciboFacturacion(Session s, String serie, String codigo, String verfi) throws ExceptionRecaudacion {
        return this.tbReciboFacturacionFacadeLocal.buscarReciboFacturacion(s, serie, codigo, verfi);
    }

    @Override
    public TbReciboFacturacion buscarReciboFacturacionXIdCorrRecFac(Session s, long idCorrRecfac) throws ExceptionRecaudacion {
        return tbReciboFacturacionFacadeLocal.find(s, idCorrRecfac);
    }
    
    @Override
    public TbReciboColateral buscarReciboColateralXIdCorrRecCol(Session s, long idCorrReccol) throws ExceptionRecaudacion {
        return tbReciboColateralFacadeLocal.find(s, idCorrReccol);
    }

    @Override
    public TbNota buscarNotaXIdCorrTbNota(Session s, long idCorrTbNota) throws ExceptionRecaudacion {
        return tbReciboNotaFacadeLocal.find(s, idCorrTbNota);
    }
    
    @Override
    public TbNotaCobranza buscarNotaCobranzaXIdCorrNcob(Session s, Long idCorrNcob) throws ExceptionRecaudacion{
        return tbNotaCobranzaFacadeLocal.find(s, idCorrNcob);
    }
    
    @Override
    public TbComprobantePago buscarReciboElectonicoXIdCorrRecEle(Session s, Long idCorrRecEle) throws ExceptionRecaudacion{
        return tbReciboElectronicoFacadeLocal.find(s, idCorrRecEle);
    }
    
    @Override
    public TbReciboFacturacion buscarUltimoReciboFacturacionSuministro(Session s, long num_inscripcion) throws ExceptionRecaudacion {
        return (TbReciboFacturacion) s.createCriteria(TbReciboFacturacion.class)
                .add(Restrictions.eq("tbSuministro.numInscripcion", num_inscripcion))
                .addOrder(Order.desc("idCorrRecfac"))
                .setMaxResults(1)
                .uniqueResult();
    }

    @Override
    public List<TbReciboFacturacionCargos> buscarTbReciboFacturacionCargos(Session s, long idCorrRecfac) throws ExceptionRecaudacion {
        return this.tbReciboFacturacionCargosFacadeLocal.buscarTbReciboFacturacionCargos(s, idCorrRecfac);
    }

    @Override
    public TbNota buscarReciboNota(Session s, String serie, String codigo, String verificacion) throws RuntimeException {
        return tbReciboNotaFacadeLocal.buscarReciboNota(s, serie, codigo, verificacion);
    }

    @Override
    public TbReciboFacturacion buscarReciboXFlag(Session s, String serie, String codigo, String verfi, int flag) throws Exception {
        return this.tbReciboFacturacionFacadeLocal.buscarReciboXFlag(s, serie, codigo, verfi, flag);
    }

    private void registrarSeguimientoSolicitudReciboColateral(Session s, TbReciboColateral tbReciboColateral, TbSolicitudServicio tbSolicitudServicio, Date ahora, String dniUsuario) {
        Integer numServicio=(Integer) s.createSQLQuery("select * from f_get_num_servicio_por_solicitud(?);").setLong(0, tbSolicitudServicio.getNumSolicitud()).uniqueResult(); 
        TbSeguimientoSolicitudServicio tbSeguimientoSolicitud, tbSeguimientoSolicitudUltimo;
        Query q = s.createQuery("from TbSeguimientoSolicitudServicio as o where o.tbSolicitudServicio.numSolicitud=?  order by o.numSeguimiento desc").setLong(0, tbSolicitudServicio.getNumSolicitud());
        tbSeguimientoSolicitudUltimo = (TbSeguimientoSolicitudServicio) q.list().get(0);
        tbSeguimientoSolicitud = new TbSeguimientoSolicitudServicio();
        tbSeguimientoSolicitud.setFechaSeguimiento(ahora);
        tbSeguimientoSolicitud.setFechaTareaRealizada(ahora);
        tbSeguimientoSolicitud.setIdAreaActualT(tbSeguimientoSolicitudUltimo.getIdAreaSiguienteT());
        tbSeguimientoSolicitud.setTareaAreaActual("RECAUDACION DE MONTO POR CONCEPTO DE PAGO");
        tbSeguimientoSolicitud.setTareaAreaSiguiente("CONTINUAR PROCESO");
        if(Parametro.SERVICIO_VENTA_AGUA_TANCADA.getInteger().equals(numServicio))tbSeguimientoSolicitud.setIdAreaSiguienteT(Parametro.IdArea_COMERCIALIZACION.toString());
        else tbSeguimientoSolicitud.setIdAreaSiguienteT(tbReciboColateral.getIdAreaSiguienteT());
        tbSeguimientoSolicitud.setIdUsuario(dniUsuario);
        tbSeguimientoSolicitud.setTbSolicitudServicio(tbSolicitudServicio);
        s.save(tbSeguimientoSolicitud);
        if(tbSolicitudServicio.getIdEstadoAtencionT().equals(Parametro.IdEstadoAtencionSolicitudT_ESPERA_DOCUMENTOS.toString()))
            tbSolicitudServicio.setIdEstadoAtencionT(Parametro.IdEstadoAtencionSolicitudT_ESPERA_DOCUMENTOS.toString());
        else tbSolicitudServicio.setIdEstadoAtencionT(Parametro.IdEstadoAtencionSolicitudT_EN_ATENCION.toString());                 
        tbSolicitudServicio.setNumSeguimientoUlt(tbSeguimientoSolicitud.getNumSeguimiento());
        tbSolicitudServicio.setFechaSeguimientoUlt(tbSeguimientoSolicitud.getFechaSeguimiento());
        s.update(tbSolicitudServicio);
        s.flush();
        if(Parametro.SERVICIO_LucroCesante.getInteger().equals(numServicio)){
                 tbSeguimientoSolicitud = new TbSeguimientoSolicitudServicio();
                 tbSeguimientoSolicitud.setFechaSeguimiento(ahora);
                 tbSeguimientoSolicitud.setFechaTareaRealizada(ahora);
                 tbSeguimientoSolicitud.setIdAreaActualT(Parametro.IdAreaCas_Comercializacion.toString());
                 tbSeguimientoSolicitud.setTareaAreaActual("ATENDIDO (DERIVACION AUTOMATICA).");
                 tbSeguimientoSolicitud.setTareaAreaSiguiente("ARCHIVAR.");
                 tbSeguimientoSolicitud.setIdAreaSiguienteT(Parametro.IdArea_CLIENTE.toString());
                 tbSeguimientoSolicitud.setIdUsuario("99999999");
                 tbSeguimientoSolicitud.setTbSolicitudServicio(tbSolicitudServicio);
                 s.save(tbSeguimientoSolicitud);
                 s.flush();
                 tbSolicitudServicio.setIdEstadoAtencionT(Parametro.IdEstadoAtencionSolicitudT_ATENDIDO.toString());        
                tbSolicitudServicio.setNumSeguimientoUlt(tbSeguimientoSolicitud.getNumSeguimiento());
                tbSolicitudServicio.setFechaSeguimientoUlt(tbSeguimientoSolicitud.getFechaSeguimiento());
                s.update(tbSolicitudServicio);
                s.flush();
                 
        }
    }

    private TbRecaudacionDiaria registrarRecaudacionReciboColateral(Session s, TbReciboColateral tbReciboColateral, Date ahora, PagoRecibo pagoRecibo, TbRecaudador recaudador, Integer idMedioPagoT) {
//        String dniUsuario = servicioUsuario.getDniUsuario();
//        TbRecaudador recaudador = (TbRecaudador) s.createQuery("from TbRecaudador as o where o.tbRecaudadorPK.dniRecaudador=?").setString(0, dniUsuario).uniqueResult();
        TbRecaudadorPK recaudadorPK = recaudador.getTbRecaudadorPK();
        Long secuencia = Long.parseLong(s.createSQLQuery("SELECT nextval('se_corr_recaudacion_diaria')").uniqueResult().toString());
        TbRecaudacionDiaria recaudacionDiaria = new TbRecaudacionDiaria();
        recaudacionDiaria.setIdCorrRecaudacionDiaria(secuencia);
        recaudacionDiaria.setIdCorrOficinaRecaudacion(recaudadorPK.getIdCorrOficinaRecaudacion());
        recaudacionDiaria.setDniRecaudador(recaudadorPK.getDniRecaudador());
        recaudacionDiaria.setDocumentoCodigo(tbReciboColateral.getReccolCodigo());
        recaudacionDiaria.setDocumentoSerie(tbReciboColateral.getReccolSerie());
        recaudacionDiaria.setDocumentoVerificacion(tbReciboColateral.getReccolVerificacion());
        recaudacionDiaria.setFecha(ahora);
        recaudacionDiaria.setHora(ahora);
        if (tbReciboColateral.getIdTipoDocumentoT().equals("" + Parametro.IdTipoDocumentoT_RUC.getInt())) recaudacionDiaria.setIdTipoComprobante(Parametro.IdTipoComprobante_FACTURA.getInt());
        else recaudacionDiaria.setIdTipoComprobante(Parametro.IdTipoComprobante_BOLETA.getInt());        
        recaudacionDiaria.setIdTipoDocumentoPagado(Parametro.IdTipoDocumentoPago_RC.getInt());
        recaudacionDiaria.setMontoRecaudado(tbReciboColateral.getTotalPendiente());
        recaudacionDiaria.setNumInscripcion(tbReciboColateral.getTbSolicitudServicio().getTbSuministro() != null ? tbReciboColateral.getTbSolicitudServicio().getTbSuministro().getNumInscripcion() : null);
        recaudacionDiaria.setMontoEntregado(pagoRecibo.getMontoEntregado());
        recaudacionDiaria.setMontoVuelto(pagoRecibo.getMontoVuelto());
        recaudacionDiaria.setIdCorrTicket(secuencia);
        recaudacionDiaria.setTbTipoPagoRecibo(tbReciboColateral.getTbTipoPagoRecibo());
        recaudacionDiaria.setNumeroOperacionPos(pagoRecibo.getNumOperacionPos());
        recaudacionDiaria.setTbCheque(pagoRecibo.getTbCheque());
        recaudacionDiaria.setIdGrupoRecaudadorT(recaudador.getIdGrupoRecaudadorT());
        if(idMedioPagoT != null){
            recaudacionDiaria.setIdMedioPagoT(idMedioPagoT);
        }else{
            recaudacionDiaria.setIdMedioPagoT(Parametro.idMedioPagoT_VENTANILLA.getInteger());
        }
        
        registrarAccionRecaudacionDiaria(s, recaudacionDiaria);
        s.flush();
        /*tbReciboColateral.setIdProvinciaCancelado(oficina.getIdProvincia());
         tbReciboColateral.setIdDistritoCancelado(oficina.getIdDistrito());
         s.update(tbReciboColateral);
         s.flush();*/
        return recaudacionDiaria;
    }

    private void actualizarSolicitudServicioReciboColateral(Session s, TbReciboColateral tbReciboColateral, TbSolicitudServicio tbSolicitudServicio, Date ahora, String dniUsuario) {
//        TbSolicitudServicio tbSolicitudServicio = (TbSolicitudServicio) s.get(TbSolicitudServicio.class, (Serializable) tbReciboColateral.getTbSolicitudServicio().getNumSolicitud());
        tbSolicitudServicio.setIdEstadoPagoT(Parametro.IdEstadoPagoSolicitudT_CANCELADA.getInt()); //CANCELADA
        if (tbSolicitudServicio.getIdTipoServicioT() != null && (tbSolicitudServicio.getIdTipoServicioT().equals(Parametro.IdTipoServicioT_AGUA_Y_DESAGUE.getVal()) || tbSolicitudServicio.getIdTipoServicioT().equals(Parametro.IdTipoServicioT_AGUA.getVal()) || tbSolicitudServicio.getIdTipoServicioT().equals(Parametro.IdTipoServicioT_DESAGUE.getVal())))
            tbSolicitudServicio.setFlagD4(true);        
        s.update(tbSolicitudServicio);
        s.flush();
        registrarSeguimientoSolicitudReciboColateral(s, tbReciboColateral, tbSolicitudServicio, ahora, dniUsuario);
    }

    private void registrarCancelacionReciboColateral(Session s, TbReciboColateral tbReciboColateral, Date ahora, String idUsuario, Integer idProv, Integer idDist) {
        tbReciboColateral.setIdEstadoReciboT(Long.parseLong(Parametro.IdEstadoPagoRC_CANCELADO.getVal())); //CANCELADO
        tbReciboColateral.setFechaCancelado(ahora);
        tbReciboColateral.setIdUsuarioPago(idUsuario);
        tbReciboColateral.setIdProvinciaCancelado(idProv);
        tbReciboColateral.setIdDistritoCancelado(idDist);
        s.update(tbReciboColateral);
        s.flush();
    }

    @Override
    public TO_ReciboPagado pagarReciboColateral(Session s, TbReciboColateral tbReciboColateral, PagoRecibo pagoRecibo, TbRecaudador tbRecaudador, String dniRecaudador, Integer idMedioPagoT) throws Exception {
        TO_ReciboPagado toReciboPagado;
        Long idCorrTicket;
        try {
            Date ahora = Calendar.getInstance().getTime();
            TbOficinaRecaudacion oficina = tbRecaudador.getTbOficinaRecaudacion();
            TbSolicitudServicio tbSolicitudServicio = (TbSolicitudServicio) s.get(TbSolicitudServicio.class, (Serializable) tbReciboColateral.getTbSolicitudServicio().getNumSolicitud());
            actualizarSolicitudServicioReciboColateral(s, tbReciboColateral, tbSolicitudServicio, ahora, dniRecaudador);
            TbRecaudacionDiaria tbRecaudacionDiaria = registrarRecaudacionReciboColateral(s, tbReciboColateral, ahora, pagoRecibo, tbRecaudador, idMedioPagoT);
            registrarCancelacionReciboColateral(s, tbReciboColateral, ahora, dniRecaudador, oficina.getIdProvincia(), oficina.getIdDistrito());
            idCorrTicket = tbRecaudacionDiaria.getIdCorrTicket();
            if (tbReciboColateral.getNumInscripcion() != null) registrarPagoRecibo_CuentaCorriente(s, tbReciboColateral, idCorrTicket);            
            registrarSolicitudCorteAguaPeticion(s, tbSolicitudServicio);//26/01/2022
            registrarPagoReciboColateralAsientoContableRecibo(s, tbReciboColateral, (List<TbSolicitudServiciosSolicitados>) tbSolicitudServicio.getTbSolicitudServiciosSolicitadosCollection(), tbSolicitudServicio, idCorrTicket, null);
            toReciboPagado = new TO_ReciboPagado();
            toReciboPagado.setIdCorrTicket(tbRecaudacionDiaria.getIdCorrTicket());
        } catch (Exception e) {
            verlog.warn("===pagarReciboColateral(AdministrarPagos.java)==> " + e.getMessage(), e);
            toReciboPagado = null;
            throw e;
        }
        return toReciboPagado;
    }

    @Override
    public void registrarSolicitudCorteAguaPeticion(Session s, TbSolicitudServicio tbSolicitudServicio) {
        if (solicitaCorteAguaPeticion(tbSolicitudServicio)) {
            TbCorteServicioPeticion tbCorteServicioPeticion = new TbCorteServicioPeticion();
            tbCorteServicioPeticion.setFechaRegistro(new Date());
            tbCorteServicioPeticion.setIdEstadoAtencion(Parametro.IdEstadoAtencionCortePendiente_RECEPCIONADO.getVal());
            tbCorteServicioPeticion.setIdTipoServicio(Parametro.IdTipoServicioT_AGUA.getVal());
            tbCorteServicioPeticion.setTbSolicitudServicio(tbSolicitudServicio);
            tbCorteServicioPeticion.setTbSuministro(tbSolicitudServicio.getTbSuministro());
            s.save(tbCorteServicioPeticion);
        }
    }

    private boolean solicitaCorteAguaPeticion(TbSolicitudServicio tbSolicitudServicio) {

        Collection<TbSolicitudServiciosSolicitados> lista = tbSolicitudServicio.getTbSolicitudServiciosSolicitadosCollection();
        for (TbSolicitudServiciosSolicitados tbSolicitudServiciosSolicitados : lista) {
            if (tbSolicitudServiciosSolicitados.getTbServicio().getNumServicio() == Parametro.SERVICIO_CorteServicioAguaPeticion.getInt() || tbSolicitudServiciosSolicitados.getTbServicio().getNumServicio() == Parametro.SERVICIO_CierreSimpleConexionDeAgua.getInt() || tbSolicitudServiciosSolicitados.getTbServicio().getNumServicio() == Parametro.SERVICIO_CierreDrasticoConexionAgua.getInt()) {
                return true;
            }
        }
        return false;
    }

    @Override
    public void pagarReciboNota(Session s, TbNota tbNota, TbRecaudacionDiaria tbRecaudacionDiaria, PagoCuotasConvenios pcc, SolicitudSeguimiento solicitudUltimoSeguimiento) throws RuntimeException {
        Transaction tx = null;
        boolean ejecutarCommitRollbackEnEsteMetodo = true;
        try {
            /*Detectar si transaccion ya fue abierta desde metodo invocador*/
            if (s.getTransaction() == null) {
                tx = s.beginTransaction();
                tx.begin();
            } else {
                tx = s.getTransaction();
                if (!tx.isActive()) tx.begin();
                else ejecutarCommitRollbackEnEsteMetodo = false;                
            }
            /**/
            s.update(tbNota);
            TbReciboColateral tbReciboColateral = tbNota.getTbReciboColateral();
            if (tbReciboColateral != null) s.update(tbReciboColateral);            
            TbReciboFacturacion tbReciboFacturacion = tbNota.getTbReciboFacturacion();
            if (tbReciboFacturacion != null) s.update(tbReciboFacturacion);            
            if (solicitudUltimoSeguimiento != null) {
                if (solicitudUltimoSeguimiento.getTbSeguimientoSolicitudServicio() != null) s.save(solicitudUltimoSeguimiento.getTbSeguimientoSolicitudServicio());                
                if (solicitudUltimoSeguimiento.getTbSolicitudServicio() != null) {
                    solicitudUltimoSeguimiento.getTbSolicitudServicio().setNumSeguimientoUlt(solicitudUltimoSeguimiento.getTbSeguimientoSolicitudServicio().getNumSeguimiento());
                    s.update(solicitudUltimoSeguimiento.getTbSolicitudServicio());
                }
            }
        
            s.save(tbRecaudacionDiaria);
            s.flush();
            pcc.setIdCorrTicket(tbRecaudacionDiaria.getIdCorrTicket());
            List<TbConvenio> listTbConvenio = pcc.getListTbConvenio();
            if (listTbConvenio != null && !listTbConvenio.isEmpty()) {
                for (TbConvenioCuotas tbConvenioCuotas : pcc.getListTbConvenioCuotas()) {
                    tbConvenioCuotas.setFechaPagoCuota(tbNota.getFechaCancelado());
                    s.update(tbConvenioCuotas);
                }                
                for (TbConvenioRecibos tbConvenioRecibos : pcc.getListTbConvenioRecibos()) {
                    tbConvenioRecibos.setIdCorrTicket(pcc.getIdCorrTicket());
                    s.update(tbConvenioRecibos);
                }
                for (TbConvenioRecibosCargos tbConvenioRecibosCargos : pcc.getListTbConvenioRecibosCargos()) {
                    tbConvenioRecibosCargos.setIdCorrTicket(pcc.getIdCorrTicket());
                    s.update(tbConvenioRecibosCargos);
                }
                for (TbConvenio tbConvenio : listTbConvenio) s.update(tbConvenio);                
                for (TbReciboFacturacion tbReciboFacturacionEnConvenio : pcc.getListTbReciboFacturacionEnConvenio()) s.update(tbReciboFacturacionEnConvenio);                
                for (TbNota tbNotaEnconvenio : pcc.getListTbNotaEnConvenio()) s.update(tbNotaEnconvenio);                
                for (TbReciboColateral tbReciboColateralEnConvenio : pcc.getListTbReciboColateralEnConvenio()) s.update(tbReciboColateralEnConvenio);                
                for (TbNotaCobranza tbNotaCobranzaEnConvenio : pcc.getListTbNotaCobranzaEnConvenio()) s.update(tbNotaCobranzaEnConvenio);                
            }
            
            if (tbNota.getNumInscripcion() != null) {
                TbSuministro suministro = (TbSuministro) s.get(TbSuministro.class, tbNota.getNumInscripcion());
                if (suministro != null) registrarPagoRecibo_CuentaCorriente(s, tbNota, pcc.getListTbNotaDetalleCargos_Convenio(), tbRecaudacionDiaria);                
            }

            registrarPagoNotaAsientoContable(s, tbNota, (List<TbNotaDetalleCargos>) tbNota.getTbNotaDetalleCargosCollection(), tbRecaudacionDiaria.getIdCorrTicket());
            if (ejecutarCommitRollbackEnEsteMetodo) {
                tx.commit();
                s.flush();
            }
        } catch (RuntimeException e) {
            verlog.warn("===pagarReciboNota(AdministrarPagos.java)==> " + e.getMessage(), e);
            if (ejecutarCommitRollbackEnEsteMetodo) {
                if (tx != null) tx.rollback();                
            }
            throw e;
        } catch (Exception e) {
            verlog.warn("===pagarReciboNota(AdministrarPagos.java)==> " + e.getMessage(), e);
            if (ejecutarCommitRollbackEnEsteMetodo) {
                if (tx != null) tx.rollback();                
            }
        }
    }
    
    @Override
    public void pagarReciboNotaPago(Session s, TbNota tbNota, TbRecaudacionDiaria tbRecaudacionDiaria, PagoCuotasConvenios pcc, SolicitudSeguimiento solicitudUltimoSeguimiento, Long numeroAsiento) throws RuntimeException {
        Transaction tx = null;
        boolean ejecutarCommitRollbackEnEsteMetodo = true;
        try {
            /*Detectar si transaccion ya fue abierta desde metodo invocador*/
            if (s.getTransaction() == null) {
                tx = s.beginTransaction();
                tx.begin();
            } else {
                tx = s.getTransaction();
                if (!tx.isActive()) tx.begin();
                else ejecutarCommitRollbackEnEsteMetodo = false;                
            }
            /**/
            s.update(tbNota);
            TbReciboColateral tbReciboColateral = tbNota.getTbReciboColateral();
            if (tbReciboColateral != null) s.update(tbReciboColateral);            
            TbReciboFacturacion tbReciboFacturacion = tbNota.getTbReciboFacturacion();
            if (tbReciboFacturacion != null) s.update(tbReciboFacturacion);            
            if (solicitudUltimoSeguimiento != null) {
                if (solicitudUltimoSeguimiento.getTbSeguimientoSolicitudServicio() != null) s.save(solicitudUltimoSeguimiento.getTbSeguimientoSolicitudServicio());                
                if (solicitudUltimoSeguimiento.getTbSolicitudServicio() != null) {
                    solicitudUltimoSeguimiento.getTbSolicitudServicio().setNumSeguimientoUlt(solicitudUltimoSeguimiento.getTbSeguimientoSolicitudServicio().getNumSeguimiento());
                    s.update(solicitudUltimoSeguimiento.getTbSolicitudServicio());
                }
            }
        
            s.save(tbRecaudacionDiaria);
            s.flush();
            pcc.setIdCorrTicket(tbRecaudacionDiaria.getIdCorrTicket());
            List<TbConvenio> listTbConvenio = pcc.getListTbConvenio();
            if (listTbConvenio != null && !listTbConvenio.isEmpty()) {
                for (TbConvenioCuotas tbConvenioCuotas : pcc.getListTbConvenioCuotas()) s.update(tbConvenioCuotas);                
                for (TbConvenioRecibos tbConvenioRecibos : pcc.getListTbConvenioRecibos()) {
                    tbConvenioRecibos.setIdCorrTicket(pcc.getIdCorrTicket());
                    s.merge(tbConvenioRecibos);
                }
                for (TbConvenioRecibosCargos tbConvenioRecibosCargos : pcc.getListTbConvenioRecibosCargos()) {
                    tbConvenioRecibosCargos.setIdCorrTicket(pcc.getIdCorrTicket());
                    s.merge(tbConvenioRecibosCargos);
                }
                for (TbConvenio tbConvenio : listTbConvenio) s.update(tbConvenio);                
                for (TbReciboFacturacion tbReciboFacturacionEnConvenio : pcc.getListTbReciboFacturacionEnConvenio()) s.update(tbReciboFacturacionEnConvenio);                
                for (TbNota tbNotaEnconvenio : pcc.getListTbNotaEnConvenio()) s.update(tbNotaEnconvenio);                
                for (TbReciboColateral tbReciboColateralEnConvenio : pcc.getListTbReciboColateralEnConvenio()) s.update(tbReciboColateralEnConvenio);                
                for (TbNotaCobranza tbNotaCobranzaEnConvenio : pcc.getListTbNotaCobranzaEnConvenio()) s.update(tbNotaCobranzaEnConvenio);                
            }
            
            if (tbNota.getNumInscripcion() != null) {
                TbSuministro suministro = (TbSuministro) s.get(TbSuministro.class, tbNota.getNumInscripcion());
                if (suministro != null) registrarPagoRecibo_CuentaCorriente(s, tbNota, pcc.getListTbNotaDetalleCargos_Convenio(), tbRecaudacionDiaria);                
            }

            registrarPagoNotaPagoAsientoContable(s, tbNota, (List<TbNotaDetalleCargos>) tbNota.getTbNotaDetalleCargosCollection(), numeroAsiento);
            if (ejecutarCommitRollbackEnEsteMetodo) {
                tx.commit();
                s.flush();
            }
        } catch (RuntimeException e) {
            verlog.warn("===pagarReciboNota(AdministrarPagos.java)==> " + e.getMessage(), e);
            if (ejecutarCommitRollbackEnEsteMetodo) {
                if (tx != null) tx.rollback();                
            }
            throw e;
        } catch (Exception e) {
            verlog.warn("===pagarReciboNota(AdministrarPagos.java)==> " + e.getMessage(), e);
            if (ejecutarCommitRollbackEnEsteMetodo) {
                if (tx != null) tx.rollback();                
            }
        }
    }
    
    @Override
    @Deprecated
    public boolean pagarReciboNota(Session s, TbNota tbNota) throws Exception {
        boolean rpta = false;
        Date now = Calendar.getInstance().getTime();
        tbNota.setIdEstadoNotaT(Short.parseShort(Parametro.IdEstadoPagoRF_CANCELADO.getVal())); //CANCELADO
        tbNota.setFechaCancelado(now);
        tbNota.setFechaRegistroPago(now);
        tbNota.setIdUsuarioPago(servicioUsuario.getDniUsuario());
        TbRecaudador recaudador = (TbRecaudador) s.createQuery("from TbRecaudador as o where o.tbRecaudadorPK.dniRecaudador=?").setString(0, tbNota.getIdUsuarioPago()).uniqueResult();
        tbNota.setIdProvinciaCancelado(recaudador.getTbOficinaRecaudacion().getIdProvincia());
        tbNota.setIdDistritoCancelado(recaudador.getTbOficinaRecaudacion().getIdDistrito());
        Collection<TbNotaDetalleCargos> lista_detalle = tbNota.getTbNotaDetalleCargosCollection();

        Transaction tx = null;
        try {
            tx = s.beginTransaction();
            tx.begin();
            s.update(tbNota);

            TbSolicitudServicio tbSolicitudServicio = (TbSolicitudServicio) s.get(TbSolicitudServicio.class, (Serializable) tbNota.getNumSolicitud());
            if (tbSolicitudServicio != null) {
                TbSeguimientoSolicitudServicio tbSeguimientoSolicitud, tbSeguimientoSolicitudUltimo;
                //tbSeguimientoSolicitudUltimo 
                Query q = s.createQuery("from TbSeguimientoSolicitudServicio as o where o.tbSolicitudServicio.numSolicitud=?  order by o.numSeguimiento desc").setLong(0, tbSolicitudServicio.getNumSolicitud());
                tbSeguimientoSolicitudUltimo = (TbSeguimientoSolicitudServicio) q.list().get(0);
                // administrarSolicitudesDAOLocal.buscarUltimoSeguimientoSolicitudServicio(tbSolicitudServicio.getNumSolicitud());
                tbSeguimientoSolicitud = new TbSeguimientoSolicitudServicio();
                tbSeguimientoSolicitud.setFechaSeguimiento(new Fecha().getDate());

                tbSeguimientoSolicitud.setFechaTareaRealizada(new Fecha().getDate());

                tbSeguimientoSolicitud.setIdAreaActualT(tbSeguimientoSolicitudUltimo.getIdAreaSiguienteT());

                tbSeguimientoSolicitud.setTareaAreaActual("RECAUDACION DE MONTO POR CONCEPTO DE PAGO");
                tbSeguimientoSolicitud.setTareaAreaSiguiente("CONTINUAR PROCESO");
//            List<TbSolicitudServiciosSolicitados> tbSolicitudServiciosSolicitadosCollection = (List) tbSolicitudServicio.getTbSolicitudServiciosSolicitadosCollection();
                tbSeguimientoSolicitud.setIdAreaSiguienteT(Parametro.IdArea_CATASTRO_COMERCIAL.getVal());//tbSolicitudServiciosSolicitadosCollection.get(0).getTbServicio().getIdAreaReponsableT());
                tbSeguimientoSolicitud.setIdUsuario(servicioUsuario.getDniUsuario());

                tbSolicitudServicio.setIdEstadoAtencionT(Parametro.IdEstadoAtencionSolicitudT_EN_ATENCION.toString());
                tbSolicitudServicio.setIdEstadoPagoT(Parametro.IdEstadoPagoSolicitudT_CANCELADA.getInt());
                tbSeguimientoSolicitud.setTbSolicitudServicio(tbSolicitudServicio);
                //if (bussinessSolicitudesLocal.derivarSolicitud(tbSeguimientoSolicitud)) {
                s.save(tbSeguimientoSolicitud);
                TbSolicitudServicio obj = tbSeguimientoSolicitud.getTbSolicitudServicio();
                obj.setNumSeguimientoUlt(tbSeguimientoSolicitud.getNumSeguimiento());
                obj.setFechaSeguimientoUlt(tbSeguimientoSolicitud.getFechaSeguimiento());
                s.update(obj);
            }

            for (Iterator<TbNotaDetalleCargos> it = lista_detalle.iterator(); it.hasNext();) {
                TbNotaDetalleCargos detalle = it.next();
                if (detalle.getTbConvenio() != null) {
                    TbConvenioCuotas convenioCuotas = (TbConvenioCuotas) s.get(TbConvenioCuotas.class, new TbConvenioCuotasPK(detalle.getTbConvenio().getIdCorrConvenios(), detalle.getNumCuota()));
                    convenioCuotas.setIdEstadoCuotaT(Parametro.IdEstadoCuotaConvenioT_CANCELADA.getVal());
                    s.update(convenioCuotas);
                }

            }

            TbRecaudacionDiaria recaudacionDiaria = new TbRecaudacionDiaria();

            if (recaudador == null) {
                throw new ExceptionAdministrarPagos("UD NO ESTA REGISTRADO EN LA LISTA DE RECAUDADORES");
            } else {
                if (!recaudador.isFlagHabilitado()) {
                    throw new ExceptionAdministrarPagos("UD. NO SE ENCUENTRA HABILITADO PARA RECAUDAR ");
                }

            }
            recaudacionDiaria.setIdCorrOficinaRecaudacion(recaudador.getTbRecaudadorPK().getIdCorrOficinaRecaudacion());
            recaudacionDiaria.setDniRecaudador(tbNota.getIdUsuarioPago());
            recaudacionDiaria.setDocumentoCodigo(tbNota.getNotaCodigo());
            recaudacionDiaria.setDocumentoSerie(tbNota.getNotaSerie());
            recaudacionDiaria.setDocumentoVerificacion(tbNota.getNotaVerificacion());
            recaudacionDiaria.setFecha(tbNota.getFechaCancelado());
            recaudacionDiaria.setHora(tbNota.getFechaCancelado());
            recaudacionDiaria.setIdTipoComprobante(Parametro.IdTipoComprobante_BOLETA.getInt());
            recaudacionDiaria.setIdTipoDocumentoPagado(Parametro.IdTipoDocumentoPago_NOTA.getInt());
            recaudacionDiaria.setMontoRecaudado(tbNota.getTotalPagoUsuario());
            recaudacionDiaria.setNumInscripcion(tbNota.getNumInscripcion());
            recaudacionDiaria.setIdGrupoRecaudadorT(recaudador.getIdGrupoRecaudadorT());
            registrarAccionRecaudacionDiaria(s, recaudacionDiaria);
            s.flush();
            if (tbNota.getNumInscripcion() != null) {
                TbSuministro suministro = (TbSuministro) s.get(TbSuministro.class, tbNota.getNumInscripcion());
                if (suministro != null) {
                    registrarPagoRecibo_CuentaCorriente(s, tbNota, null, recaudacionDiaria);
                }
//                if (tbReciboFacturacionFacadeLocal.numRecibosFacturacionPendientesDeSuministro(s, tbNota.getNumInscripcion()) == 0) {
//                    regularizarSituacionConexionCortada(s, suministro);
//                }
            }
            registrarPagoNotaAsientoContable(s, tbNota, (List<TbNotaDetalleCargos>) tbNota.getTbNotaDetalleCargosCollection(), recaudacionDiaria.getIdCorrTicket());
            tx.commit();
            s.flush();
            rpta = true;
        } catch (Exception e) {
            verlog.warn("===pagarReciboNota(AdministrarPagos.java)==> " + e.getMessage(), e);
            rpta = false;

            if (tx != null) {
                tx.rollback();
            }
            throw e;
        } finally {
            return rpta;
        }
    }

    @Override
    public TO_ReciboPagado pagarReciboFacturacionCheque(Session s, TbCheque tbCheque, List listaRecibos) throws Exception {
//        Boolean rpta = null;
        TO_ReciboPagado toReciboPagado = null;
        try {
            tbChequeFacadeLocal.create(s, tbCheque);
            for (Object cod : listaRecibos) {
                String[] codigo = cod.toString().split("-");
                TbReciboFacturacion tbReciboFacturacion = buscarReciboFacturacion(s, codigo[0], codigo[1], codigo[2]);
                verlog.debug("" + tbReciboFacturacion.getIdCorrRecfac());
                if (tbReciboFacturacion != null) {
                    List<TbReciboFacturacionCargos> listTbReciboFacturacionCargos = new ArrayList<TbReciboFacturacionCargos>(tbReciboFacturacion.getTbReciboFacturacionCargosCollection());
                    OrdenaListas.ordenarTbReciboFacturacionCargos(listTbReciboFacturacionCargos, true);
                    for (TbReciboFacturacionCargos tbReciboFacturacionCargos : listTbReciboFacturacionCargos) {
                        Long idCorrConvenios = tbReciboFacturacionCargos.getIdCorrConvenios();
                        Integer numCuota = tbReciboFacturacionCargos.getNumCuota();
                        if (numCuota != null && idCorrConvenios != null) {
                            TbConvenio tbConvenioConcepto = (TbConvenio) s.getNamedQuery("TbConvenio.findByIdCorrConvenios").setLong("idCorrConvenios", idCorrConvenios).uniqueResult();
                            if (tbConvenioConcepto != null && !Parametro.IdEstadoConvenio_ACTIVO.getVal().equals(tbConvenioConcepto.getIdEstadoConvenioT())) {
                                Parametro miParamEstadoConvenio = Parametro.getEstadoConvenio(tbConvenioConcepto.getIdEstadoConvenioT());
                                throw new ExceptionAdministrarPagos("EN EL RECIBO N° " + cod.toString() + ", El CONVENIO N° " + idCorrConvenios + " SE ENCUENTRA EN ESTADO " + miParamEstadoConvenio.getDescripcion());
                            }
                        }
                    }
                    tbReciboFacturacion.setTbTipoPagoRecibo(new TbTipoPagoRecibo(Parametro.idTipoPagoRecibo_CHEQUE.getInt()));
                    toReciboPagado = pagarReciboFacturacion(s, tbReciboFacturacion, false, toReciboPagado == null ? null : toReciboPagado.getIdCorrTicket(), null); // el parametro pagoRecibo es null porque al pagar con cheque no guarda montoentregado y montovuelto
                    tbChequePagosFacadeLocal.create(s, new TbChequePagos(new TbChequePagosPK(tbCheque.getIdCorrCheque(), tbReciboFacturacion.getIdCorrRecfac()), Parametro.IdTipoDocumentoPago_RF.getInt()));
                }
            }
//            rpta = true;
        } catch (Exception e) {
            verlog.warn("AdministrarPagos-------->" + e.getMessage(), e);
            throw e;
        }
        return toReciboPagado;
    }

    @Override
    public List<rec_TableBeanBinding_DetalleLiquidacion> buscarConceptos_LiquidacionDiaria(Session s, String fecha, int id_provincia, int id_distrito) throws Exception {
        List<rec_TableBeanBinding_DetalleLiquidacion> lista = null;
        Query q = s.getNamedQuery("rec_TableBeanBinding_DetalleLiquidacion.getdetalleReciboColat").setString(0, fecha).setInteger(1, id_provincia).setInteger(2, id_distrito);
        lista = q.list();
        return lista;
    }

    @Override
    public List<TbTipoPagoRecibo> buscarTbTipoPagoRecibo(Session session) throws RuntimeException {
        List<TbTipoPagoRecibo> lista = null;
        try {
            //lista = session.createCriteria(TbTipoPagoRecibo.class).addOrder(Order.asc("idCorrTipoPagoRecibo")).list();
            Query consulta = session.createQuery("FROM TbTipoPagoRecibo as tpr where tpr.flagMostrarOperadorRecaudacion=?").setBoolean(0, true);
            lista = consulta.list();
        } catch (Exception e) {
            verlog.warn("AdministrarPagos-------->" + e.getMessage());
        }
        return lista;
    }

    @Override
    public List<TbTipoPagoRecibo> getTbTipoPagoRecibo(Session session) throws RuntimeException {
        List<TbTipoPagoRecibo> lista = null;
        try {
            lista = session.createCriteria(TbTipoPagoRecibo.class).list();
        } catch (Exception e) {
            verlog.warn("AdministrarPagos, getTbTipoPagoRecibo-------->" + e.getMessage());
        }
        return lista;
    }

    @Override
    public String getCodigoReciboNotaXIdCorrNota(Session s, long idCorrNota) throws Exception {
        return tbReciboNotaFacadeLocal.getCodigoReciboNotaXIdCorrNota(s, idCorrNota);
    }

    private void registrarPagoReciboColateralAsientoContableRecibo(Session s, TbReciboColateral tbReciboColateral, List<TbSolicitudServiciosSolicitados> listaServiciosSolicitados, TbSolicitudServicio tbSolicitudServicio, Long idCorrTicket, Long numeroAsiento) throws RuntimeException, Exception {
        String docuSerieOri = null;
        String docuNumeroOri = null;
        String docuVerificacionOri = null;
        String tipoReciboOrigen = null;
        // numeroAsiento == null es porque el pago es por la opcion de pagar recibo colateral, != null es por la opcion de saldo a favor
        Long numAsientoContableGenerado = (numeroAsiento == null ? administrarAsientosContabilidadDAO.insertarNumeroAsientoContable(s) : numeroAsiento);
        for (TbSolicitudServiciosSolicitados tbSolicitudServiciosSolicitados : listaServiciosSolicitados) {
            TbServicio tbServicio = tbSolicitudServiciosSolicitados.getTbServicio();
            TbConceptos tbConceptos = tbServicio.getTbConceptos();
            BigDecimal precioServicioSolicitado = tbSolicitudServiciosSolicitados.getPrecio();
//            if (tbServicio.getPrecio().compareTo(BigDecimal.ZERO) <= 0) {
//                precioServicioSolicitado = tbSolicitudServiciosSolicitados.getPrecio();
//            } else {
//                precioServicioSolicitado = tbServicio.getPrecio();
//            }
            Double cantidad;
            if (tbSolicitudServiciosSolicitados.getTbServicio().getNumServicio() == Parametro.SERVICIO_VENTA_AGUA_TANCADA.getInt()) cantidad = tbSolicitudServiciosSolicitados.getCantidad();
            else cantidad = new Double("1");            
            if (precioServicioSolicitado.compareTo(BigDecimal.ZERO) > 0)
                administrarAsientosContabilidadDAO.guardarAsientoContable(s, tbConceptos.getIdConcepto(), cantidad, Parametro.idTipoDocumentoSustentoRC_ASIENTOS_CONTABLES.getInt(), new Fecha(tbReciboColateral.getFechaEmision()).getAnio(), new Fecha(tbReciboColateral.getFechaEmision()).getMes() + 1, tbReciboColateral.getReccolSerie(), tbReciboColateral.getReccolCodigo(), tbReciboColateral.getReccolVerificacion(), Parametro.idMomento_COBRANZA_ASIENTOS_CONTABLES.getInt(), precioServicioSolicitado, tbSolicitudServicio.getIdProvincia(), tbSolicitudServicio.getIdDistrito(), tbReciboColateral.getNumInscripcion(), docuSerieOri, docuNumeroOri, docuVerificacionOri, tipoReciboOrigen, numAsientoContableGenerado, tbReciboColateral.getIdProvinciaCancelado(), tbReciboColateral.getIdDistritoCancelado(), new Fecha(tbReciboColateral.getFechaEmision()).getAnio(), new Fecha(tbReciboColateral.getFechaEmision()).getMes() + 1, null, null, null);            
        }
        // Insertando igv
        administrarAsientosContabilidadDAO.guardarAsientoContable(s, Parametro.IdConcepto_IGV.getInt(), 1, Parametro.idTipoDocumentoSustentoRC_ASIENTOS_CONTABLES.getInt(), new Fecha(tbReciboColateral.getFechaEmision()).getAnio(), new Fecha(tbReciboColateral.getFechaEmision()).getMes() + 1, tbReciboColateral.getReccolSerie(), tbReciboColateral.getReccolCodigo(), tbReciboColateral.getReccolVerificacion(), Parametro.idMomento_COBRANZA_ASIENTOS_CONTABLES.getInt(), tbReciboColateral.getIgvCalculado(), tbSolicitudServicio.getIdProvincia(), tbSolicitudServicio.getIdDistrito(), tbReciboColateral.getNumInscripcion(), docuSerieOri, docuNumeroOri, docuVerificacionOri, tipoReciboOrigen, numAsientoContableGenerado, tbReciboColateral.getIdProvinciaCancelado(), tbReciboColateral.getIdDistritoCancelado(), new Fecha(tbReciboColateral.getFechaEmision()).getAnio(), new Fecha(tbReciboColateral.getFechaEmision()).getMes() + 1, null, null, null);
        // Insertando redondeo
        administrarAsientosContabilidadDAO.guardarAsientoContable(s, Parametro.IdConcepto_REDONDEO.getInt(), 1, Parametro.idTipoDocumentoSustentoRC_ASIENTOS_CONTABLES.getInt(), new Fecha(tbReciboColateral.getFechaEmision()).getAnio(), new Fecha(tbReciboColateral.getFechaEmision()).getMes() + 1, tbReciboColateral.getReccolSerie(), tbReciboColateral.getReccolCodigo(), tbReciboColateral.getReccolVerificacion(), Parametro.idMomento_COBRANZA_ASIENTOS_CONTABLES.getInt(), tbReciboColateral.getRedondeo().abs(), tbSolicitudServicio.getIdProvincia(), tbSolicitudServicio.getIdDistrito(), tbReciboColateral.getNumInscripcion(), docuSerieOri, docuNumeroOri, docuVerificacionOri, tipoReciboOrigen, numAsientoContableGenerado, tbReciboColateral.getIdProvinciaCancelado(), tbReciboColateral.getIdDistritoCancelado(), new Fecha(tbReciboColateral.getFechaEmision()).getAnio(), new Fecha(tbReciboColateral.getFechaEmision()).getMes() + 1, null, null, null);
        
        if(numeroAsiento == null) { // Si pago es por ventanilla, no por aplicacion de saldo
            //INSERTANDO ASIENTO CAJA
            administrarAsientosContabilidadDAO.guardarAsientoContable(s, Parametro.IdConcepto_CAJA.getInt(), 1, Parametro.idTipoDocumentoSustentoRC_ASIENTOS_CONTABLES.getInt(), new Fecha(tbReciboColateral.getFechaEmision()).getAnio(), new Fecha(tbReciboColateral.getFechaEmision()).getMes() + 1, tbReciboColateral.getReccolSerie(), tbReciboColateral.getReccolCodigo(), tbReciboColateral.getReccolVerificacion(), Parametro.idMomento_COBRANZA_ASIENTOS_CONTABLES.getInt(), tbReciboColateral.getTotalPendiente().abs(), tbReciboColateral.getIdProvincia(), tbReciboColateral.getIdDistrito(), tbReciboColateral.getNumInscripcion(), docuSerieOri, docuNumeroOri, docuVerificacionOri, tipoReciboOrigen, numAsientoContableGenerado, tbReciboColateral.getIdProvinciaCancelado(), tbReciboColateral.getIdDistritoCancelado(), new Fecha(tbReciboColateral.getFechaEmision()).getAnio(), new Fecha(tbReciboColateral.getFechaEmision()).getMes() + 1, null, null, null);
            /*ACTUALIZANDO LOS ASIENTOS CON EL NUMERO DE TICKET*/
            DAOTbAsientosContables.actualizarAsientoContableRecaudacionTicket(s, idCorrTicket, numAsientoContableGenerado);
        }
        
    }

    private void registrarPagoNotaAsientoContable(Session s, TbNota tbNota, List<TbNotaDetalleCargos> listaDetalleCargosNota, Long idCorrTicket) throws RuntimeException, Exception {
        Parametro tipoDocSustento = null;
        boolean isNotaCredito = false;
        boolean isNotaDebito = false;
        boolean isNotaPago = false;
        Parametro tipoNota = Parametro.getTipoNota(tbNota.getIdTipoNota());
        String docuSerieOri = null;
        String docuNumeroOri = null;
        String docuVerificacionOri = null;
        String tipoReciboOrigen = null;
        String tipoCarteraContable = null;
        TbReciboFacturacion tbReciboFacturacion = tbNota.getTbReciboFacturacion();
        TbReciboColateral tbReciboColateral = tbNota.getTbReciboColateral();
        if (tbReciboFacturacion != null) {
            docuSerieOri = tbNota.getTbReciboFacturacion().getReccolSerie();
            docuNumeroOri = tbNota.getTbReciboFacturacion().getReccolCodigo();
            docuVerificacionOri = tbNota.getTbReciboFacturacion().getReccolVerificacion();
            tipoReciboOrigen = Parametro.IdTipoReciboT_FACTURACION.getVal();
            String idTipoCarteraContable = tbReciboFacturacion.getIdTipoCarteraContableT();
            Parametro param = Parametro.getTipoCarteraContable(idTipoCarteraContable);
            if(param != null){
                tipoCarteraContable = param.getDescripcion();
            }
        }
        if (tbReciboColateral != null) {
            docuSerieOri = tbNota.getTbReciboColateral().getReccolSerie();
            docuNumeroOri = tbNota.getTbReciboColateral().getReccolCodigo();
            docuVerificacionOri = tbNota.getTbReciboColateral().getReccolVerificacion();
            tipoReciboOrigen = Parametro.IdTipoReciboT_COLATERAL.getVal();
        }
        switch (tipoNota) {
            case IdTipoNotaT_CREDITO:
                tipoDocSustento = Parametro.idTipoDocumentoSustentoNC_ASIENTOS_CONTABLES;
                isNotaCredito = true;
                break;
            case IdTipoNotaT_DEBITO:
                tipoDocSustento = Parametro.idTipoDocumentoSustentoND_ASIENTOS_CONTABLES;
                isNotaDebito = true;
                break;
            case IdTipoNotaT_PAGO:
                tipoDocSustento = Parametro.idTipoDocumentoSustentoNP_ASIENTOS_CONTABLES;
                isNotaPago = true;
                break;
        }

        if (isNotaDebito) { // ASIENTO CONTABLE DE PAGO PARA EL RECIBO ORIGINAL
            /*
             if (tbReciboColateral != null && (tbReciboColateral.getIdEstadoReciboT() != Parametro.IdEstadoPagoRC_CANCELADO.getInt())) {
             TbSolicitudServicio tbSolicitudServicio = tbReciboColateral.getTbSolicitudServicio();
             registrarPagoReciboColateralAsientoContableRecibo(s, tbReciboColateral, (List<TbSolicitudServiciosSolicitados>) tbSolicitudServicio.getTbSolicitudServiciosSolicitadosCollection(), tbSolicitudServicio);
             }
             if (tbReciboFacturacion != null && (tbReciboFacturacion.getIdEstadoReciboT() != Parametro.IdEstadoPagoRF_CANCELADO.getInt())) {
             registrarPagoReciboFacturacionAsientoContableRecibo(s, tbReciboFacturacion, (List<TbReciboFacturacionCargos>) tbReciboFacturacion.getTbReciboFacturacionCargosCollection());
             }
             */
        }
        Long numAsientoContableGenerado = administrarAsientosContabilidadDAO.insertarNumeroAsientoContable(s);
        for (TbNotaDetalleCargos tbNotaDetalleCargos : listaDetalleCargosNota) {
            TbConceptos tbConceptos = tbNotaDetalleCargos.getTbConceptos();
            BigDecimal monto;
            monto = tbNotaDetalleCargos.getMontoCargado();
            /*if (isNotaCredito) {
             monto = tbNotaDetalleCargos.getMontoCargado(); //tbNotaDetalleCargos.getMontoOriginal().subtract(tbNotaDetalleCargos.getMontoCargado());
             } else if (isNotaDebito) {
             monto = tbNotaDetalleCargos.getMontoCargado();//.subtract(tbNotaDetalleCargos.getMontoOriginal());
             } else if (isNotaPago) {
             monto = tbNotaDetalleCargos.getMontoCargado();
             }*/
            administrarAsientosContabilidadDAO.guardarAsientoContable(s, tbConceptos.getIdConcepto(), 1, tipoDocSustento.getInt(), new Fecha(tbNota.getFechaEmision()).getAnio(), new Fecha(tbNota.getFechaEmision()).getMes() + 1, tbNota.getNotaSerie(), tbNota.getNotaCodigo(), tbNota.getNotaVerificacion(), Parametro.idMomento_COBRANZA_ASIENTOS_CONTABLES.getInt(), monto.abs(), tbNota.getIdProvincia(), tbNota.getIdDistrito(), tbNota.getNumInscripcion(), docuSerieOri, docuNumeroOri, docuVerificacionOri, tipoReciboOrigen, numAsientoContableGenerado, tbNota.getIdProvinciaCancelado(), tbNota.getIdDistritoCancelado(), new Fecha(tbNota.getFechaEmision()).getAnio(), new Fecha(tbNota.getFechaEmision()).getMes() + 1, null, null, tipoCarteraContable);
        }
        //INSERTANDO ASIENTO CAJA
        if (isNotaDebito) {
            administrarAsientosContabilidadDAO.guardarAsientoContable(s, Parametro.IdConcepto_CAJA.getInt(), 1, tipoDocSustento.getInt(), new Fecha(tbNota.getFechaEmision()).getAnio(), new Fecha(tbNota.getFechaEmision()).getMes() + 1, tbNota.getNotaSerie(), tbNota.getNotaCodigo(), tbNota.getNotaVerificacion(), Parametro.idMomento_COBRANZA_ASIENTOS_CONTABLES.getInt(), tbNota.getTotalPagoUsuario().abs(), tbNota.getIdProvincia(), tbNota.getIdDistrito(), tbNota.getNumInscripcion(), docuSerieOri, docuNumeroOri, docuVerificacionOri, tipoReciboOrigen, numAsientoContableGenerado, tbNota.getIdProvinciaCancelado(), tbNota.getIdDistritoCancelado(), new Fecha(tbNota.getFechaEmision()).getAnio(), new Fecha(tbNota.getFechaEmision()).getMes() + 1, null, null, tipoCarteraContable);
        } else {
            administrarAsientosContabilidadDAO.guardarAsientoContable(s, Parametro.IdConcepto_CAJA.getInt(), 1, tipoDocSustento.getInt(), new Fecha(tbNota.getFechaEmision()).getAnio(), new Fecha(tbNota.getFechaEmision()).getMes() + 1, tbNota.getNotaSerie(), tbNota.getNotaCodigo(), tbNota.getNotaVerificacion(), Parametro.idMomento_COBRANZA_ASIENTOS_CONTABLES.getInt(), tbNota.getTotalPagoUsuario().abs(), tbNota.getIdProvincia(), tbNota.getIdDistrito(), tbNota.getNumInscripcion(), docuSerieOri, docuNumeroOri, docuVerificacionOri, tipoReciboOrigen, numAsientoContableGenerado, tbNota.getIdProvinciaCancelado(), tbNota.getIdDistritoCancelado(), new Fecha(tbNota.getFechaEmision()).getAnio(), new Fecha(tbNota.getFechaEmision()).getMes() + 1, null, null, tipoCarteraContable);
        }
        DAOTbAsientosContables.actualizarAsientoContableRecaudacionTicket(s, idCorrTicket, numAsientoContableGenerado);

    }
    
    private void registrarPagoReciboColateralAsientoContable(Session s, TbReciboColateral tbReciboColateral, Long numeroAsiento) throws RuntimeException, Exception {            
        if (numeroAsiento == null) numeroAsiento = administrarAsientosContabilidadDAO.insertarNumeroAsientoContable(s);        
        TbSolicitudServicio tbSolicitudServicio = (TbSolicitudServicio) s.get(TbSolicitudServicio.class, (Serializable) tbReciboColateral.getTbSolicitudServicio().getNumSolicitud());                
        registrarPagoReciboColateralAsientoContableRecibo(s, tbReciboColateral, (List<TbSolicitudServiciosSolicitados>) tbSolicitudServicio.getTbSolicitudServiciosSolicitadosCollection(), tbSolicitudServicio, null, numeroAsiento);
    }
    
    private void registrarPagoNotaDebitoAsientoContable(Session s, TbNota tbNota, List<TbNotaDetalleCargos> listaCargos, Long numeroAsiento) throws RuntimeException {
        Parametro tipoDocSustento;
        String docuSerieOri = null;
        String docuNumeroOri = null;
        String docuVerificacionOri = null;
        String tipoReciboOrigen = null;
        String tipoCarteraContable = null;
        Integer idProv;
        Integer idDist;
        TbReciboFacturacion tbReciboFacturacion = tbNota.getTbReciboFacturacion();
        TbReciboColateral tbReciboColateral = tbNota.getTbReciboColateral();
        if (tbReciboFacturacion != null) {
            docuSerieOri = tbNota.getTbReciboFacturacion().getReccolSerie();
            docuNumeroOri = tbNota.getTbReciboFacturacion().getReccolCodigo();
            docuVerificacionOri = tbNota.getTbReciboFacturacion().getReccolVerificacion();
            tipoReciboOrigen = Parametro.IdTipoReciboT_FACTURACION.getVal();
            String idTipoCarteraContable = tbReciboFacturacion.getIdTipoCarteraContableT();
            Parametro param = Parametro.getTipoCarteraContable(idTipoCarteraContable);
            if(param != null){
                tipoCarteraContable = param.getDescripcion();
            }
        }
        if (tbReciboColateral != null) {
            docuSerieOri = tbNota.getTbReciboColateral().getReccolSerie();
            docuNumeroOri = tbNota.getTbReciboColateral().getReccolCodigo();
            docuVerificacionOri = tbNota.getTbReciboColateral().getReccolVerificacion();
            tipoReciboOrigen = Parametro.IdTipoReciboT_COLATERAL.getVal();
        }
        tipoDocSustento = Parametro.idTipoDocumentoSustentoND_ASIENTOS_CONTABLES;
        if (numeroAsiento == null) {
            numeroAsiento = administrarAsientosContabilidadDAO.insertarNumeroAsientoContable(s);
        }
        TbSuministro tbSuministroDocumento = (TbSuministro) s.createCriteria(TbSuministro.class).add(Restrictions.eq("numInscripcion", tbNota.getNumInscripcion())).uniqueResult();
        idProv = (tbSuministroDocumento != null ? tbSuministroDocumento.getIdProvincia() : tbNota.getIdProvincia());
        idDist = (tbSuministroDocumento != null ? tbSuministroDocumento.getIdDistrito() : tbNota.getIdDistrito());
        for (TbNotaDetalleCargos cargo : listaCargos) {
            TbConceptos tbConceptos = cargo.getTbConceptos();
            administrarAsientosContabilidadDAO.guardarAsientoContable(s, tbConceptos.getIdConcepto(), 1, tipoDocSustento.getInt(), new Fecha(tbNota.getFechaEmision()).getAnio(), new Fecha(tbNota.getFechaEmision()).getMes() + 1, tbNota.getNotaSerie(), tbNota.getNotaCodigo(), tbNota.getNotaVerificacion(), Parametro.idMomento_COBRANZA_ASIENTOS_CONTABLES.getInt(), cargo.getMontoNota().abs(), idProv, idDist, tbNota.getNumInscripcion(), docuSerieOri, docuNumeroOri, docuVerificacionOri, tipoReciboOrigen, numeroAsiento, tbNota.getIdProvinciaCancelado(), tbNota.getIdDistritoCancelado(), new Fecha(tbNota.getFechaEmision()).getAnio(), new Fecha(tbNota.getFechaEmision()).getMes() + 1, null, null, tipoCarteraContable);
        }
        //INSERTANDO ASIENTO CAJA
        //administrarAsientosContabilidadDAO.guardarAsientoContable(s, Parametro.IdConcepto_CAJA.getInt(), 1, tipoDocSustento.getInt(), new Fecha(tbNota.getFechaEmision()).getAnio(), new Fecha(tbNota.getFechaEmision()).getMes() + 1, tbNota.getNotaSerie(), tbNota.getNotaCodigo(), tbNota.getNotaVerificacion(), Parametro.idMomento_COBRANZA_ASIENTOS_CONTABLES.getInt(), tbNota.getTotalNota().abs(), tbNota.getIdProvincia(), tbNota.getIdDistrito(), tbNota.getNumInscripcion(), docuSerieOri, docuNumeroOri, docuVerificacionOri, tipoReciboOrigen, numeroAsiento, tbNota.getIdProvinciaCancelado(), tbNota.getIdDistritoCancelado());
    }
    
    private void registrarPagoNotaPagoAsientoContable(Session s, TbNota tbNota, List<TbNotaDetalleCargos> listaCargos, Long numeroAsiento) throws RuntimeException {
        Parametro tipoDocSustento;
        String docuSerieOri = null;
        String docuNumeroOri = null;
        String docuVerificacionOri = null;
        String tipoReciboOrigen = null;
        String tipoCarteraContable = null;
        Integer idProv;
        Integer idDist;
        TbReciboFacturacion tbReciboFacturacion = tbNota.getTbReciboFacturacion();
        TbReciboColateral tbReciboColateral = tbNota.getTbReciboColateral();
        if (tbReciboFacturacion != null) {
            docuSerieOri = tbNota.getTbReciboFacturacion().getReccolSerie();
            docuNumeroOri = tbNota.getTbReciboFacturacion().getReccolCodigo();
            docuVerificacionOri = tbNota.getTbReciboFacturacion().getReccolVerificacion();
            tipoReciboOrigen = Parametro.IdTipoReciboT_FACTURACION.getVal();
            String idTipoCarteraContable = tbReciboFacturacion.getIdTipoCarteraContableT();
            Parametro param = Parametro.getTipoCarteraContable(idTipoCarteraContable);
            if(param != null){
                tipoCarteraContable = param.getDescripcion();
            }
        }
        if (tbReciboColateral != null) {
            docuSerieOri = tbNota.getTbReciboColateral().getReccolSerie();
            docuNumeroOri = tbNota.getTbReciboColateral().getReccolCodigo();
            docuVerificacionOri = tbNota.getTbReciboColateral().getReccolVerificacion();
            tipoReciboOrigen = Parametro.IdTipoReciboT_COLATERAL.getVal();
        }
        tipoDocSustento = Parametro.idTipoDocumentoSustentoNP_ASIENTOS_CONTABLES;
        if (numeroAsiento == null) {
            numeroAsiento = administrarAsientosContabilidadDAO.insertarNumeroAsientoContable(s);
        }
        TbSuministro tbSuministroDocumento = (TbSuministro) s.createCriteria(TbSuministro.class).add(Restrictions.eq("numInscripcion", tbNota.getNumInscripcion())).uniqueResult();
        idProv = (tbSuministroDocumento != null ? tbSuministroDocumento.getIdProvincia() : tbNota.getIdProvincia());
        idDist = (tbSuministroDocumento != null ? tbSuministroDocumento.getIdDistrito() : tbNota.getIdDistrito());
        for (TbNotaDetalleCargos cargo : listaCargos) {
            TbConceptos tbConceptos = cargo.getTbConceptos();
            administrarAsientosContabilidadDAO.guardarAsientoContable(s, tbConceptos.getIdConcepto(), 1, tipoDocSustento.getInt(), new Fecha(tbNota.getFechaEmision()).getAnio(), new Fecha(tbNota.getFechaEmision()).getMes() + 1, tbNota.getNotaSerie(), tbNota.getNotaCodigo(), tbNota.getNotaVerificacion(), Parametro.idMomento_COBRANZA_ASIENTOS_CONTABLES.getInt(), cargo.getMontoCargado().abs(), idProv, idDist, tbNota.getNumInscripcion(), docuSerieOri, docuNumeroOri, docuVerificacionOri, tipoReciboOrigen, numeroAsiento, tbNota.getIdProvinciaCancelado(), tbNota.getIdDistritoCancelado(), new Fecha(tbNota.getFechaEmision()).getAnio(), new Fecha(tbNota.getFechaEmision()).getMes() + 1, null, null, tipoCarteraContable);
        }
    }

    private void registrarPagoNotaCobranzaAsientoContable(Session s, TbNotaCobranza tbNotaCobranza, Long numeroAsiento) throws RuntimeException {
        Parametro tipoDocSustento = Parametro.IdTipoDocumentoSustento_NCOB;        
        if (numeroAsiento == null) numeroAsiento = administrarAsientosContabilidadDAO.insertarNumeroAsientoContable(s);        
        TbSuministro tbSuministroDocumento = (TbSuministro) s.createCriteria(TbSuministro.class).add(Restrictions.eq("numInscripcion", tbNotaCobranza.getNumInscripcion())).uniqueResult();
        administrarAsientosContabilidadDAO.guardarAsientoContable(s, tbNotaCobranza.getIdConcepto()/*Parametro.IdConcepto_NOTA_COBRANZA_SALDO_PENDIENTE.getInt()*/, 1, tipoDocSustento.getInt(), new Fecha(tbNotaCobranza.getFechaEmision()).getAnio(), new Fecha(tbNotaCobranza.getFechaEmision()).getMes() + 1, tbNotaCobranza.getNcobSerie(), tbNotaCobranza.getNcobCodigo(), tbNotaCobranza.getNcobVerificacion(), Parametro.idMomento_COBRANZA_ASIENTOS_CONTABLES.getInt(), tbNotaCobranza.getTotalPendiente().abs(), tbSuministroDocumento.getIdProvincia(), tbSuministroDocumento.getIdDistrito(), tbNotaCobranza.getNumInscripcion(), null, null, null, null, numeroAsiento, tbNotaCobranza.getIdProvinciaCancelado(), tbNotaCobranza.getIdDistritoCancelado(), new Fecha(tbNotaCobranza.getFechaEmision()).getAnio(), new Fecha(tbNotaCobranza.getFechaEmision()).getMes() + 1, null, null, null);        
    }

    private void registrarGeneracionNotaCobranzaPagoDobleAsientoContable(Session s, TbNotaCobranza tbNotaCobranza, int idProvinciaCancelado, int idDistritoCancelado, Long idCorrTicket) throws RuntimeException, Exception {
        Parametro tipoDocSustento = Parametro.IdTipoDocumentoSustento_NCOB;
        Long numeroAsiento = administrarAsientosContabilidadDAO.insertarNumeroAsientoContable(s);
        administrarAsientosContabilidadDAO.guardarAsientoContable(s, Parametro.IdConcepto_NOTA_COBRANZA_PAGO_DOBLE.getInt(), 1, tipoDocSustento.getInt(), new Fecha(tbNotaCobranza.getFechaEmision()).getAnio(), new Fecha(tbNotaCobranza.getFechaEmision()).getMes() + 1, tbNotaCobranza.getNcobSerie(), tbNotaCobranza.getNcobCodigo(), tbNotaCobranza.getNcobVerificacion(), Parametro.idMomento_FACTURACION_ASIENTOS_CONTABLES.getInt(), tbNotaCobranza.getTotalPendiente().abs(), tbNotaCobranza.getIdProvincia(), tbNotaCobranza.getIdDistrito(), tbNotaCobranza.getNumInscripcion(), null, null, null, null, numeroAsiento, idProvinciaCancelado, idDistritoCancelado, null, null, Parametro.idMomento_COBRANZA_ASIENTOS_CONTABLES.getInt(), null, null);
        administrarAsientosContabilidadDAO.guardarAsientoContable(s, Parametro.IdConcepto_CAJA.getInt(), 1, tipoDocSustento.getInt(), new Fecha(tbNotaCobranza.getFechaEmision()).getAnio(), new Fecha(tbNotaCobranza.getFechaEmision()).getMes() + 1, tbNotaCobranza.getNcobSerie(), tbNotaCobranza.getNcobCodigo(), tbNotaCobranza.getNcobVerificacion(), Parametro.idMomento_COBRANZA_ASIENTOS_CONTABLES.getInt(), tbNotaCobranza.getTotalPendiente().abs(), tbNotaCobranza.getIdProvincia(), tbNotaCobranza.getIdDistrito(), tbNotaCobranza.getNumInscripcion(), null, null, null, null, numeroAsiento, idProvinciaCancelado, idDistritoCancelado, null, null, null, null, null);
        DAOTbAsientosContables.actualizarAsientoContableRecaudacionTicket(s, idCorrTicket, numeroAsiento);
    }

    private void registrarGeneracionNotaCobranzaPagoACuentaAsientoContable(Session s, TbNotaCobranza tbNotaCobranza, int idProvinciaCancelado, int idDistritoCancelado, Long idCorrTicket) throws RuntimeException, Exception {
        Parametro tipoDocSustento = Parametro.IdTipoDocumentoSustento_NCOB;
        Long numeroAsiento = administrarAsientosContabilidadDAO.insertarNumeroAsientoContable(s);
        administrarAsientosContabilidadDAO.guardarAsientoContable(s, Parametro.IdConcepto_NOTA_COBRANZA_PAGO_A_CUENTA.getInt(), 1, tipoDocSustento.getInt(), new Fecha(tbNotaCobranza.getFechaEmision()).getAnio(), new Fecha(tbNotaCobranza.getFechaEmision()).getMes() + 1, tbNotaCobranza.getNcobSerie(), tbNotaCobranza.getNcobCodigo(), tbNotaCobranza.getNcobVerificacion(), Parametro.idMomento_FACTURACION_ASIENTOS_CONTABLES.getInt(), tbNotaCobranza.getTotalPendiente().abs(), tbNotaCobranza.getIdProvincia(), tbNotaCobranza.getIdDistrito(), tbNotaCobranza.getNumInscripcion(), null, null, null, null, numeroAsiento, idProvinciaCancelado, idDistritoCancelado, null, null, Parametro.idMomento_COBRANZA_ASIENTOS_CONTABLES.getInt(), null, null);
        administrarAsientosContabilidadDAO.guardarAsientoContable(s, Parametro.IdConcepto_CAJA.getInt(), 1, tipoDocSustento.getInt(), new Fecha(tbNotaCobranza.getFechaEmision()).getAnio(), new Fecha(tbNotaCobranza.getFechaEmision()).getMes() + 1, tbNotaCobranza.getNcobSerie(), tbNotaCobranza.getNcobCodigo(), tbNotaCobranza.getNcobVerificacion(), Parametro.idMomento_COBRANZA_ASIENTOS_CONTABLES.getInt(), tbNotaCobranza.getTotalPendiente().abs(), tbNotaCobranza.getIdProvincia(), tbNotaCobranza.getIdDistrito(), tbNotaCobranza.getNumInscripcion(), null, null, null, null, numeroAsiento, idProvinciaCancelado, idDistritoCancelado, null, null, null, null, null);
        DAOTbAsientosContables.actualizarAsientoContableRecaudacionTicket(s, idCorrTicket, numeroAsiento);
    }

    private void registrarGeneracionNotaCobranzaAnticipoAsientoContable(Session s, TbNotaCobranza tbNotaCobranza, int idProvinciaCancelado, int idDistritoCancelado, Long idCorrTicket, Long numAsiento) throws RuntimeException, Exception {
        Parametro tipoDocSustento = Parametro.IdTipoDocumentoSustento_NCOB;
        Long numeroAsiento = numAsiento != null ? numAsiento : administrarAsientosContabilidadDAO.insertarNumeroAsientoContable(s);
        administrarAsientosContabilidadDAO.guardarAsientoContable(s, Parametro.IdConcepto_NOTA_COBRANZA_ANTICIPO.getInt(), 1, tipoDocSustento.getInt(), new Fecha(tbNotaCobranza.getFechaEmision()).getAnio(), new Fecha(tbNotaCobranza.getFechaEmision()).getMes() + 1, tbNotaCobranza.getNcobSerie(), tbNotaCobranza.getNcobCodigo(), tbNotaCobranza.getNcobVerificacion(), Parametro.idMomento_FACTURACION_ASIENTOS_CONTABLES.getInt(), tbNotaCobranza.getTotalPendiente().abs(), tbNotaCobranza.getIdProvincia(), tbNotaCobranza.getIdDistrito(), tbNotaCobranza.getNumInscripcion(), null, null, null, null, numeroAsiento, idProvinciaCancelado, idDistritoCancelado, null, null, Parametro.idMomento_COBRANZA_ASIENTOS_CONTABLES.getInt(), null, null);
        if (numAsiento == null) { //No agregar asiento de caja para aplicación de saldo a favor
            administrarAsientosContabilidadDAO.guardarAsientoContable(s, Parametro.IdConcepto_CAJA.getInt(), 1, tipoDocSustento.getInt(), new Fecha(tbNotaCobranza.getFechaEmision()).getAnio(), new Fecha(tbNotaCobranza.getFechaEmision()).getMes() + 1, tbNotaCobranza.getNcobSerie(), tbNotaCobranza.getNcobCodigo(), tbNotaCobranza.getNcobVerificacion(), Parametro.idMomento_COBRANZA_ASIENTOS_CONTABLES.getInt(), tbNotaCobranza.getTotalPendiente().abs(), tbNotaCobranza.getIdProvincia(), tbNotaCobranza.getIdDistrito(), tbNotaCobranza.getNumInscripcion(), null, null, null, null, numeroAsiento, idProvinciaCancelado, idDistritoCancelado, null, null, null, null, null);
        }
        DAOTbAsientosContables.actualizarAsientoContableRecaudacionTicket(s, idCorrTicket, numeroAsiento);
    }

    @Override
    public Long generarNumeroAsientoGeneral(Session s) throws Exception {
        return administrarAsientosContabilidadDAO.insertarNumeroAsientoContable(s);
    }

    private void registrarPagoReciboFacturacionAsientoContableRecibo(Session s, TbReciboFacturacion tbReciboFacturacion, List<TbReciboFacturacionCargos> listaCargosReciboFacturacion, Long numeroAsiento) throws RuntimeException {
        if (!tbReciboFacturacion.getFlagSaneado()) {
            String docuSerieOri = null;
            String docuNumeroOri = null;
            String docuVerificacionOri = null;
            String tipoReciboOrigen = null;
            String tipoCarteraContable = null;
            String idTipoCarteraContable = tbReciboFacturacion.getIdTipoCarteraContableT();
            Parametro param = Parametro.getTipoCarteraContable(idTipoCarteraContable);
            if(param != null){
                tipoCarteraContable = param.getDescripcion();
            }
            if (numeroAsiento == null) numeroAsiento = administrarAsientosContabilidadDAO.insertarNumeroAsientoContable(s);            
            for (TbReciboFacturacionCargos tbReciboFacturacionCargos : listaCargosReciboFacturacion) { // CUANDO PAGAN RECIBOS EN MASIVO LA LISTA listaCargosReciboFacturacion VIENE CON TODOS LOS CARGOS DE LOS RECIBOS A PAGAR
                verlog.debug("CARGO POSIBLE ASIENTO " + tbReciboFacturacionCargos);
                TbReciboFacturacion tt = tbReciboFacturacionCargos.getTbReciboFacturacion();
                Integer idProv = tt.getTbSuministro().getIdProvincia();
                Integer idDist = tt.getTbSuministro().getIdDistrito();
                if (tbReciboFacturacion.getIdCorrRecfac().compareTo(tt.getIdCorrRecfac()) == 0) { // POR ESO SE HACE ESTE FILTRO
                    TbConceptos tbConceptos = tbReciboFacturacionCargos.getTbConceptos();
                    verlog.debug("ASIENTO " + tbConceptos.getIdConcepto() + " " + Parametro.idTipoDocumentoSustentoRF_ASIENTOS_CONTABLES.getInt() + " ");
                    administrarAsientosContabilidadDAO.guardarAsientoContable(s, tbConceptos.getIdConcepto(), 1, Parametro.idTipoDocumentoSustentoRF_ASIENTOS_CONTABLES.getInt(), tbReciboFacturacion.getAnioFacturacion(), tbReciboFacturacion.getMesFacturacion(), tbReciboFacturacion.getReccolSerie(), tbReciboFacturacion.getReccolCodigo(), tbReciboFacturacion.getReccolVerificacion(), Parametro.idMomento_COBRANZA_ASIENTOS_CONTABLES.getInt(), tbReciboFacturacionCargos.getMontoCargado().abs(), idProv, idDist, tbReciboFacturacion.getTbSuministro().getNumInscripcion(), docuSerieOri, docuNumeroOri, docuVerificacionOri, tipoReciboOrigen, numeroAsiento, tbReciboFacturacion.getIdProvinciaCancelado(), tbReciboFacturacion.getIdDistritoCancelado(), tbReciboFacturacion.getAnioFacturacion(), tbReciboFacturacion.getMesFacturacion(), null, null, tipoCarteraContable);
                }
            }
            //INSERTANDO ASIENTO CAJA
            //verlog.debug("ASIENTO CAJA");
            //administrarAsientosContabilidadDAO.guardarAsientoContable(s, Parametro.IdConcepto_CAJA.getInt(), 1, Parametro.idTipoDocumentoSustentoRF_ASIENTOS_CONTABLES.getInt(), tbReciboFacturacion.getAnioFacturacion(), tbReciboFacturacion.getMesFacturacion(), tbReciboFacturacion.getReccolSerie(), tbReciboFacturacion.getReccolCodigo(), tbReciboFacturacion.getReccolVerificacion(), Parametro.idMomento_COBRANZA_ASIENTOS_CONTABLES.getInt(), tbReciboFacturacion.getTotalPendiente().abs(), tbReciboFacturacion.getIdProvincia(), tbReciboFacturacion.getIdDistrito(), tbReciboFacturacion.getTbSuministro().getNumInscripcion(), docuSerieOri, docuNumeroOri, docuVerificacionOri, tipoReciboOrigen, numeroAsiento, tbReciboFacturacion.getIdProvinciaCancelado(), tbReciboFacturacion.getIdDistritoCancelado());
        } else {
            //falta definir
        }
    }

    @Override
    public void registrarAsientoCajaPorPagoDocumento(Session s, double cantidadConcepto, int tipoDocumento, String serie_documento, String numero_documento, String verificacion_documento, BigDecimal monto, int idProvincia, int idDistrito, Long num_inscripcion, Long numAsientoContableGenerado, Integer idProvinciaCancelado, Integer idDistritoCancelado) {
        administrarAsientosContabilidadDAO.guardarAsientoContable(s, Parametro.IdConcepto_CAJA.getInt(), cantidadConcepto, tipoDocumento, 0, 0, serie_documento, numero_documento, verificacion_documento, Parametro.idMomento_COBRANZA_ASIENTOS_CONTABLES.getInt(), monto, idProvincia, idDistrito, num_inscripcion, "", "", "", "", numAsientoContableGenerado, idProvinciaCancelado, idDistritoCancelado, null, null, null, null, null);
    }
    
    @Override
    public void registrarAsientoRedondeoPorPagoDocumento(Session s, double cantidadConcepto, int tipoDocumento, String serie_documento, String numero_documento, String verificacion_documento, BigDecimal monto, int idProvincia, int idDistrito, Long num_inscripcion, Long numAsientoContableGenerado, Integer idProvinciaCancelado, Integer idDistritoCancelado) {
        administrarAsientosContabilidadDAO.guardarAsientoContable(s, Parametro.IdConcepto_REDONDEO_EN_COBRANZA.getInt(), cantidadConcepto, tipoDocumento, 0, 0, serie_documento, numero_documento, verificacion_documento, Parametro.idMomento_COBRANZA_ASIENTOS_CONTABLES.getInt(), monto, idProvincia, idDistrito, num_inscripcion, "", "", "", "", numAsientoContableGenerado, idProvinciaCancelado, idDistritoCancelado, null, null, null, null, null);
    }

    @Override
    public void registrarAsientoAplicacionNotaCredito(Session s, long idConcepto, double cantidadConcepto, int anio, int mes, String serie_documento, String numero_documento, String verificacion_documento, BigDecimal monto, int idProvincia, int idDistrito, Long num_inscripcion, String serie_documentoOri, String numero_documentoOri, String verificacion_documentoOri, String tipoReciboOrigen, Long numAsientoContableGenerado, Integer idProvinciaCancelado, Integer idDistritoCancelado, Integer anioOrigen, Integer mesOrigen, String tipoCarteraContable) throws RuntimeException, Exception {
        administrarAsientosContabilidadDAO.guardarAsientoContableAplicacionNotaCredito(s, idConcepto, 1, Parametro.idTipoDocumentoSustentoNC_ASIENTOS_CONTABLES.getInt(),
                anio, mes, serie_documento, numero_documento, verificacion_documento, Parametro.idMomento_NC_ASIENTOS_CONTABLES.getInt(),
                monto.abs(), idProvincia, idDistrito, num_inscripcion, serie_documentoOri, numero_documentoOri,
                verificacion_documentoOri, tipoReciboOrigen, numAsientoContableGenerado, idProvinciaCancelado, idDistritoCancelado, anioOrigen, mesOrigen, tipoCarteraContable);
    }

    @Override
    public void registrarAsientoAplicacionNotaCobranza(Session s, long idConcepto, double cantidadConcepto, int anio, int mes, String serie_documento, String numero_documento, String verificacion_documento, BigDecimal monto, int idProvincia, int idDistrito, Long num_inscripcion, String serie_documentoOri, String numero_documentoOri, String verificacion_documentoOri, String tipoReciboOrigen, Long numAsientoContableGenerado, Integer idProvinciaCancelado, Integer idDistritoCancelado, Integer anioOrigen, Integer mesOrigen) throws RuntimeException, Exception {
        administrarAsientosContabilidadDAO.guardarAsientoContableAplicacionNotaCobranza(s, idConcepto, 1, Parametro.idTipoDocumentoSustentoNCOB_ASIENTOS_CONTABLES.getInt(),
                anio, mes, serie_documento, numero_documento, verificacion_documento, Parametro.idMomento_COBRANZA_ASIENTOS_CONTABLES.getInt(),
                monto.abs(), idProvincia, idDistrito, num_inscripcion, serie_documentoOri, numero_documentoOri,
                verificacion_documentoOri, tipoReciboOrigen, numAsientoContableGenerado, idProvinciaCancelado, idDistritoCancelado, anioOrigen, mesOrigen);
    }

    @Override
    public void regularizarSituacionConexionCortada(Session s, TbSuministro tbSuministro) throws RuntimeException, Exception {
        TbConexionAgua tbConexionAgua = tbSuministro.getTbConexionAgua();
        try {
            if (tbConexionAgua != null) {
                if (tbConexionAgua.getIdSituacionConaguaT().equals(Parametro.IdSituacionConexion_CORTADA.getVal())) {
                    //regularizar el detalle del programa corte
                    TbProgramaCorteDetalle tbProgramaCorteDetalle = tbProgramaCorteDetalleFacadeLocal.obtenerUltimoProgramaCorteSuministro(s, tbSuministro);
                    if (tbProgramaCorteDetalle != null && tbProgramaCorteDetalle.getFechaEjecucion() != null) {
                        tbProgramaCorteDetalle.setFlagRegularizar(Boolean.TRUE);//Al cambiar el true el cliente se acercó a regularizar su conexión de agua cortada
                        s.update(tbProgramaCorteDetalle);
                    }
                }
            }
        } catch (RuntimeException e) {
            verlog.warn("regularizarSituacionConexionCortada", e);
            throw e;
        }
    }
        
    private void pagarReciboFacturacionCore(Session s, TbReciboFacturacion tbReciboFacturacion, TbRecaudacionDiaria tbRecaudacionDiaria, PagoCuotasConvenios pcc, Long numeroAsiento, boolean calcularInteres) throws RuntimeException, Exception {
        pcc.setIdCorrTicket(tbRecaudacionDiaria.getIdCorrTicket());
        s.update(tbReciboFacturacion);
        //verlog.info("UPDATE RF: " + tbReciboFacturacion);
        registrarPagoCuotasDeConvenio(s, pcc);
        //verlog.info("SAVE CUOTAS DE CONVENIO: " + tbReciboFacturacion);
        int cantidadRegistrosSatisfactorios = this.registrarTbMoraDescontarPorPagoReciboFacturacion(s, tbReciboFacturacion, pcc, tbRecaudacionDiaria);
        //verlog.info("cantidadRegistrosSatisfactorios: " + cantidadRegistrosSatisfactorios);
        s.save(tbRecaudacionDiaria);
        s.flush();
        //verlog.info("SAVE RECAUDACION DIARIA: " + tbRecaudacionDiaria);
        if (calcularInteres) calcularInteresPorMora(s, tbReciboFacturacion, tbRecaudacionDiaria.getDniRecaudador());
        //verlog.info("CALCULAR INTERES POR MORA");
        registrarPagoReciboFacturacion_CuentaCorriente(s, tbReciboFacturacion, pcc.getListTbReciboFacturacionCargos_Convenio(), tbRecaudacionDiaria);
        //verlog.info("SAVE CUENTA CORRIENTE: " + pcc.getListTbReciboFacturacionCargos_Convenio());
//        for (TbReciboFacturacionCargos tbReciboFacturacionCargos : pcc.getListTbReciboFacturacionCargos_Convenio()) {
//            verlog.info("SAVE CUENTA CORRIENTE CARGO: " + tbReciboFacturacionCargos.getIdCorrConvenios() + " - " + tbReciboFacturacionCargos.getConceptoCargo());
//        }
        //verlog.info("ANTES DE registrarPagoReciboFacturacionAsientoContableRecibo");
        registrarPagoReciboFacturacionAsientoContableRecibo(s, tbReciboFacturacion, pcc.getListTbReciboFacturacionCargos(), numeroAsiento);
        //verlog.info("DESPUES registrarPagoReciboFacturacionAsientoContableRecibo");
//        if (tbReciboFacturacionFacadeLocal.numRecibosFacturacionPendientesDeSuministro(s, tbRecaudacionDiaria.getNumInscripcion()) == 0) {
//            regularizarSituacionConexionCortada(s, tbReciboFacturacion.getTbSuministro());
//        }
    }
    
    @Override
    public void pagarReciboFacturacion(Session s, TbReciboFacturacion tbReciboFacturacion, TbRecaudacionDiaria tbRecaudacionDiaria, PagoCuotasConvenios pcc, Long numeroAsiento, boolean calcularInteres) throws RuntimeException {
        try {
            pagarReciboFacturacionCore(s, tbReciboFacturacion, tbRecaudacionDiaria, pcc, numeroAsiento, calcularInteres);
        } catch (RuntimeException e) {
            verlog.warn("AdministrarPagos, pagarReciboFacturacion-------->" + e.getMessage(), e);
            throw e;
        } catch (Exception e) {
            verlog.warn("AdministrarPagos, pagarReciboFacturacion-------->" + e.getMessage(), e);
            throw new RuntimeException(e);
        }
    }
    
    @Override // (método copiado de nota de cobranza)
    public void pagarReciboColateral(Session s, TbReciboColateral tbReciboColateral, TbRecaudacionDiaria tbRecaudacionDiaria, Long numeroAsiento) throws RuntimeException {
        Transaction tx = null;
        boolean ejecutarCommitRollbackEnEsteMetodo = true;
        try {
            /*Detectar si transaccion ya fue abierta desde metodo invocador*/
            if (s.getTransaction() == null) {
                tx = s.beginTransaction();
                tx.begin();
            } else {
                tx = s.getTransaction();
                if (!tx.isActive()) tx.begin();
                else ejecutarCommitRollbackEnEsteMetodo = false;                
            }
            /**/

            s.update(tbReciboColateral);
            s.save(tbRecaudacionDiaria);
            s.flush();
            actualizarSolicitudServicioReciboColateral(s, tbReciboColateral, tbReciboColateral.getTbSolicitudServicio(), tbReciboColateral.getFechaCancelado(), tbRecaudacionDiaria.getDniRecaudador());
            if (tbReciboColateral.getNumInscripcion() != null) {
                TbSuministro suministro = (TbSuministro) s.get(TbSuministro.class, tbReciboColateral.getNumInscripcion());                
                if (suministro != null) {
                    registrarPagoReciboColateral_CuentaCorriente(s, tbReciboColateral, tbRecaudacionDiaria);
                    //Lo de abajo  queda comentado porque hay que hacer las preguntas sobre cortes y reaperturas
//                    if (tbReciboFacturacionFacadeLocal.numRecibosFacturacionPendientesDeSuministro(s, tbNotaCobranza.getNumInscripcion()) == 0) {
//                        regularizarSituacionConexionCortada(s, suministro);
//                    }
                }
            }
            registrarPagoReciboColateralAsientoContable(s, tbReciboColateral, numeroAsiento);
            if (ejecutarCommitRollbackEnEsteMetodo) {
                tx.commit();
                s.flush();
            }
        } catch (RuntimeException e) {
            verlog.warn("===pagarReciboColateral(AdministrarPagos.java)==> " + e.getMessage(), e);
            if (ejecutarCommitRollbackEnEsteMetodo) {
                if (tx != null) tx.rollback();                
            }
            throw e;
        } catch (Exception e) {
            verlog.warn("===pagarReciboColateral(AdministrarPagos.java)==> " + e.getMessage(), e);
            if (ejecutarCommitRollbackEnEsteMetodo) {
                if (tx != null) tx.rollback();                
            }
        }
    }
    
    @Override
    public void pagarReciboNotaDebito(Session s, TbNota tbNota, TbRecaudacionDiaria tbRecaudacionDiaria, PagoCuotasConvenios pcc, SolicitudSeguimiento solicitudUltimoSeguimiento, Long numeroAsiento) throws RuntimeException {
//        Collection<TbNotaDetalleCargos> lista_detalle = tbNota.getTbNotaDetalleCargosCollection();
        Transaction tx = null;
        boolean ejecutarCommitRollbackEnEsteMetodo = true;
        try {
            /*Detectar si transaccion ya fue abierta desde metodo invocador*/
            if (s.getTransaction() == null) {
                tx = s.beginTransaction();
                tx.begin();
            } else {
                tx = s.getTransaction();
                if (!tx.isActive()) tx.begin();
                else ejecutarCommitRollbackEnEsteMetodo = false;               
            }
            /**/
            s.update(tbNota);
            TbReciboColateral tbReciboColateral = tbNota.getTbReciboColateral();
            if (tbReciboColateral != null) s.update(tbReciboColateral);            
            TbReciboFacturacion tbReciboFacturacion = tbNota.getTbReciboFacturacion();
            if (tbReciboFacturacion != null) s.update(tbReciboFacturacion);            
            if (solicitudUltimoSeguimiento != null) {
                if (solicitudUltimoSeguimiento.getTbSeguimientoSolicitudServicio() != null) s.save(solicitudUltimoSeguimiento.getTbSeguimientoSolicitudServicio());                
                if (solicitudUltimoSeguimiento.getTbSolicitudServicio() != null) {
                    solicitudUltimoSeguimiento.getTbSolicitudServicio().setNumSeguimientoUlt(solicitudUltimoSeguimiento.getTbSeguimientoSolicitudServicio().getNumSeguimiento());
                    s.update(solicitudUltimoSeguimiento.getTbSolicitudServicio());
                }
            }

            List<TbConvenio> listTbConvenio = pcc.getListTbConvenio();
            if (listTbConvenio != null && !listTbConvenio.isEmpty()) {
                for (TbConvenioCuotas tbConvenioCuotas : pcc.getListTbConvenioCuotas()) s.update(tbConvenioCuotas);
                for (TbConvenioRecibos tbConvenioRecibos : pcc.getListTbConvenioRecibos()) s.update(tbConvenioRecibos);                
                for (TbConvenioRecibosCargos tbConvenioRecibosCargos : pcc.getListTbConvenioRecibosCargos()) s.update(tbConvenioRecibosCargos);                
                for (TbConvenio tbConvenio : listTbConvenio) s.update(tbConvenio);                
                for (TbReciboFacturacion tbReciboFacturacionEnConvenio : pcc.getListTbReciboFacturacionEnConvenio()) s.update(tbReciboFacturacionEnConvenio);                
                for (TbNota tbNotaEnconvenio : pcc.getListTbNotaEnConvenio()) s.update(tbNotaEnconvenio);                
                for (TbReciboColateral tbReciboColateralEnConvenio : pcc.getListTbReciboColateralEnConvenio()) s.update(tbReciboColateralEnConvenio);                
            }

            s.save(tbRecaudacionDiaria);
            s.flush();
            if (tbNota.getNumInscripcion() != null) {
                TbSuministro suministro = (TbSuministro) s.get(TbSuministro.class, tbNota.getNumInscripcion());
                if (suministro != null) registrarPagoReciboNotaDebito_CuentaCorriente(s, tbNota, pcc.getListTbNotaDetalleCargos_Convenio(), tbRecaudacionDiaria);                
            }

            registrarPagoNotaDebitoAsientoContable(s, tbNota, (List<TbNotaDetalleCargos>) tbNota.getTbNotaDetalleCargosCollection(), numeroAsiento);
            if (ejecutarCommitRollbackEnEsteMetodo) {
                tx.commit();
                s.flush();
            }
        } catch (RuntimeException e) {
            verlog.warn("===pagarReciboNota(AdministrarPagos.java)==> " + e.getMessage(), e);
            if (ejecutarCommitRollbackEnEsteMetodo)
                if (tx != null) tx.rollback();                            
            throw e;
        } catch (Exception e) {
            verlog.warn("===pagarReciboNota(AdministrarPagos.java)==> " + e.getMessage(), e);
            if (ejecutarCommitRollbackEnEsteMetodo)
                if (tx != null)
                    tx.rollback();            
        }
    }

    @Override
    public void pagarNotaCobranza(Session s, TbNotaCobranza tbNotaCobranza, TbRecaudacionDiaria tbRecaudacionDiaria, Long numeroAsiento) throws RuntimeException {
        Transaction tx = null;
        boolean ejecutarCommitRollbackEnEsteMetodo = true;
        try {
            /*Detectar si transaccion ya fue abierta desde metodo invocador*/
            if (s.getTransaction() == null) {
                tx = s.beginTransaction();
                tx.begin();
            } else {
                tx = s.getTransaction();
                if (!tx.isActive()) tx.begin();
                else ejecutarCommitRollbackEnEsteMetodo = false;                
            }
            /**/

            s.update(tbNotaCobranza);
            s.save(tbRecaudacionDiaria);
            s.flush();            
            if (tbNotaCobranza.getNumInscripcion() != null) {
                TbSuministro suministro = (TbSuministro) s.get(TbSuministro.class, tbNotaCobranza.getNumInscripcion());
                if (suministro != null) {
                    registrarPagoNotaCobranza_CuentaCorriente(s, tbNotaCobranza, tbRecaudacionDiaria);
                    //Lo de abajo  queda comentado porque hay que hacer las preguntas sobre cortes y reaperturas
//                    if (tbReciboFacturacionFacadeLocal.numRecibosFacturacionPendientesDeSuministro(s, tbNotaCobranza.getNumInscripcion()) == 0) {
//                        regularizarSituacionConexionCortada(s, suministro);
//                    }
                }
            }
            registrarPagoNotaCobranzaAsientoContable(s, tbNotaCobranza, numeroAsiento);
            if (ejecutarCommitRollbackEnEsteMetodo) {
                tx.commit();
                s.flush();
            }
        } catch (RuntimeException e) {
            verlog.warn("===pagarReciboNota(AdministrarPagos.java)==> " + e.getMessage(), e);
            if (ejecutarCommitRollbackEnEsteMetodo) {
                if (tx != null) tx.rollback();                
            }
            throw e;
        } catch (Exception e) {
            verlog.warn("===pagarReciboNota(AdministrarPagos.java)==> " + e.getMessage(), e);
            if (ejecutarCommitRollbackEnEsteMetodo) {
                if (tx != null) tx.rollback();                
            }
        }
    }
    
    public void validarRecibo_Pago(TbReciboFacturacion tbReciboFacturacion) {
        if (tbReciboFacturacion == null) {
            throw new ExceptionAdministrarPagos("EL RECIBO DE FACTURACION NO EXISTE");
        }

        short idEstadoReciboT = tbReciboFacturacion.getIdEstadoReciboT();
        Parametro estadoPagoRecibo = Parametro.getEstadoPagoRF(idEstadoReciboT);

        switch (estadoPagoRecibo) {
            case IdEstadoPagoRF_PENDIENTE:
            case IdEstadoPagoRF_EN_NOTA_DEBITO:
            case IdEstadoPagoRF_EN_NOTA_CREDITO:
                break;
            case IdEstadoPagoRF_CANCELADO:
                String fechaCancelado = (new Fecha(tbReciboFacturacion.getFechaCancelado())).getFecha();
                throw new ExceptionAdministrarPagos("EL RECIBO DE FACTURACION YA HA SIDO PAGADO EL " + fechaCancelado);
            default:
                throw new ExceptionAdministrarPagos("EL RECIBO DE FACTURACION NO PUEDE SER PAGADO POR ENCONTRARSE EN ESTADO \"" + estadoPagoRecibo.getDescripcion() + "\"");
        }
    }
    
    private void registrarPagoCuotasDeConvenio(Session s, PagoCuotasConvenios pcc) {
        List<TbConvenio> listTbConvenio = pcc.getListTbConvenio();
        if (listTbConvenio != null && !listTbConvenio.isEmpty()) {
            for (TbConvenioCuotas tbConvenioCuotas : pcc.getListTbConvenioCuotas()) {
                s.merge(tbConvenioCuotas);
            }            
            for (TbConvenioRecibos tbConvenioRecibos : pcc.getListTbConvenioRecibos()) {
                tbConvenioRecibos.setIdCorrTicket(pcc.getIdCorrTicket());
                s.merge(tbConvenioRecibos);
            }
            for (TbConvenioRecibosCargos tbConvenioRecibosCargos : pcc.getListTbConvenioRecibosCargos()) {
                tbConvenioRecibosCargos.setIdCorrTicket(pcc.getIdCorrTicket());
                s.merge(tbConvenioRecibosCargos);
            }
            for (TbConvenio tbConvenio : listTbConvenio) s.merge(tbConvenio);            
            for (TbReciboFacturacion tbReciboFacturacionEnConvenio : pcc.getListTbReciboFacturacionEnConvenio()) s.merge(tbReciboFacturacionEnConvenio);            
            for (TbNota tbNotaEnconvenio : pcc.getListTbNotaEnConvenio()) s.merge(tbNotaEnconvenio);            
            for (TbReciboColateral tbReciboColateralEnConvenio : pcc.getListTbReciboColateralEnConvenio()) s.merge(tbReciboColateralEnConvenio);            
            for (TbNotaCobranza tbNotaCobranzaEnConvenio : pcc.getListTbNotaCobranzaEnConvenio()) s.merge(tbNotaCobranzaEnConvenio);            
        }
    }

    @Override
    public TO_ReciboPagado pagarReciboFacturacion(Session s, TbReciboFacturacion tbReciboFacturacion, boolean estaEnSaneamiento, Long idCorrTicket, PagoRecibo pagoRecibo) throws RuntimeException {
//        boolean rpta = false;
        TO_ReciboPagado toReciboPagado = null;
        Date now = Calendar.getInstance().getTime();
        tbReciboFacturacion.setIdEstadoReciboT(Short.parseShort(Parametro.IdEstadoPagoRF_CANCELADO.getVal())); //CANCELADO
        tbReciboFacturacion.setFechaCancelado(now);
        tbReciboFacturacion.setFechaRegistroPago(now);
        tbReciboFacturacion.setIdUsuarioPago(servicioUsuario.getDniUsuario());

        String dniRecaudador = servicioUsuario.getDniUsuario();
        TbRecaudador recaudador = tbRecaudadorFacadeLocal.buscar(s, dniRecaudador);
        tbReciboFacturacion.setIdProvinciaCancelado(recaudador.getTbOficinaRecaudacion().getIdProvincia());
        tbReciboFacturacion.setIdDistritoCancelado(recaudador.getTbOficinaRecaudacion().getIdDistrito());
        List<TbReciboFacturacionCargos> lista_CargoCuotaConvenio = new ArrayList<TbReciboFacturacionCargos>(1);
        Transaction tx = null;
        try {
            tx = s.beginTransaction();
            tx.begin();
            s.update(tbReciboFacturacion);

//            rpta = true;
            //======================
            List<TbReciboFacturacionCargos> tbReciboFacturacionCargos = null;
            tbReciboFacturacionCargos = buscarTbReciboFacturacionCargos(s, tbReciboFacturacion.getIdCorrRecfac());
            if (tbReciboFacturacionCargos != null) {
                if (!tbReciboFacturacionCargos.isEmpty()) {
                    for (TbReciboFacturacionCargos tbReciboFacturacionCargo : tbReciboFacturacionCargos) {
                        if (tbReciboFacturacionCargo.getNumCuota() != null && tbReciboFacturacionCargo.getNumCuota() != 0) {
                            TbConvenioCuotas tbConvenioCuotas = buscarTbConvenioCuotas(s, new TbConvenioCuotasPK(tbReciboFacturacionCargo.getIdCorrConvenios(), tbReciboFacturacionCargo.getNumCuota()));
                            if (tbConvenioCuotas != null) {
                                lista_CargoCuotaConvenio.add(tbReciboFacturacionCargo);
                                //verlog.debug("/"+tbConvenioCuotas.getTbConvenioCuotasPK().getIdCorrConvenios()+"-"+tbConvenioCuotas.getTbConvenioCuotasPK().getNumCuota()+"/");
                                cambiarEstadoConvenioCuotas(s, tbConvenioCuotas, comercial.helper.Parametro.IdEstadoCuotaConvenioT_CANCELADA.getVal());
                                //======================================================                                
                                List<TbConvenioRecibos> listaTbConvenioRecibos = buscarTbConvenioRecibosXIdCorrConvenio(s, tbConvenioCuotas.getTbConvenioCuotasPK().getIdCorrConvenios());
                                BigDecimal montoCuotaConvenio = tbConvenioCuotas.getMonto();
                                BigDecimal montoCuotaConvenioRestante = montoCuotaConvenio;
                                BigDecimal montoPendienteActual = BigDecimal.ZERO;
                                verlog.debug("===========TbReciboFacturacionCargos===============");
                                //verlog.debug(tbConvenioCuotas.getTbConvenioCuotasPK().getIdCorrConvenios()+" - ");
                                for (TbConvenioRecibos tbConvenioRecibos : listaTbConvenioRecibos) {
                                    verlog.debug("===listaTbConvenioRecibos: IdCorrConvenioDocumentos: " + tbConvenioRecibos.getIdCorrConvenioDocumentos());
                                    if (tbConvenioRecibos.getFlagPendiente()) {
                                        montoPendienteActual = tbConvenioRecibos.getMontoPendienteActual();
                                        pagarConvenioRecibo(s, tbConvenioRecibos, montoCuotaConvenioRestante);
                                    }
                                    verlog.debug(montoCuotaConvenioRestante + " - " + montoPendienteActual);
                                    montoCuotaConvenioRestante = montoCuotaConvenio.subtract(montoPendienteActual);
                                    if (montoCuotaConvenioRestante.doubleValue() <= 0) {
                                        break;
                                    }
                                }
                            }
                        }
                    }
                }
            }
            TbRecaudacionDiaria tbRecaudacionDiaria = getTbRecaudacionDiaria_Pago_ReciboFacturacion(s, tbReciboFacturacion, estaEnSaneamiento, recaudador, idCorrTicket, pagoRecibo);
            s.save(tbRecaudacionDiaria);
            if (!estaEnSaneamiento) calcularInteresPorMora(s, tbReciboFacturacion, tbRecaudacionDiaria.getDniRecaudador());           
            registrarPagoReciboFacturacion_CuentaCorriente(s, tbReciboFacturacion, lista_CargoCuotaConvenio, tbRecaudacionDiaria);
            registrarPagoReciboFacturacionAsientoContableRecibo(s, tbReciboFacturacion, tbReciboFacturacionCargos, null);
//            if (tbReciboFacturacionFacadeLocal.numRecibosFacturacionPendientesDeSuministro(s, tbRecaudacionDiaria.getNumInscripcion()) == 0) {
//                regularizarSituacionConexionCortada(s, tbReciboFacturacion.getTbSuministro());
//            }
            toReciboPagado = new TO_ReciboPagado();
            toReciboPagado.setIdCorrTicket(tbRecaudacionDiaria.getIdCorrTicket());
            tx.commit();
            s.flush();
            //======================
        } catch (ExceptionAdministrarPagos e) {
            verlog.warn("AdministrarPagos, pagarReciboFacturacion-------->" + e.getMessage());
//            rpta = false;
            toReciboPagado = null;
            if (tx != null) {
                tx.rollback();
            }
            throw e;
        } catch (Exception e) {
            verlog.warn("AdministrarPagos, pagarReciboFacturacion-------->" + e.getMessage());
//            rpta = false;
            toReciboPagado = null;
            if (tx != null) {
                tx.rollback();
            }
            throw new RuntimeException(e.getMessage());
        }
        return toReciboPagado;
    }

    private TbRecaudacionDiaria getTbRecaudacionDiaria_Pago_ReciboFacturacion(Session s, TbReciboFacturacion tbReciboFacturacion, boolean estaEnSaneamiento, TbRecaudador tbRecaudador, Long idCorrTicket, PagoRecibo pagoRecibo) {
        Long secuencia = Long.parseLong(s.createSQLQuery("SELECT nextval('se_corr_recaudacion_diaria')").uniqueResult().toString());
        TbRecaudacionDiaria tbRecaudacionDiaria = new TbRecaudacionDiaria();
        tbRecaudacionDiaria.setIdCorrRecaudacionDiaria(secuencia);
        tbRecaudacionDiaria.setDniRecaudador(tbReciboFacturacion.getIdUsuarioPago());
        tbRecaudacionDiaria.setDocumentoCodigo(tbReciboFacturacion.getReccolCodigo());
        tbRecaudacionDiaria.setDocumentoSerie(tbReciboFacturacion.getReccolSerie());
        tbRecaudacionDiaria.setDocumentoVerificacion(tbReciboFacturacion.getReccolVerificacion());
        tbRecaudacionDiaria.setFecha(tbReciboFacturacion.getFechaCancelado());
        tbRecaudacionDiaria.setHora(tbReciboFacturacion.getFechaCancelado());
        tbRecaudacionDiaria.setIdTipoComprobante(Parametro.IdTipoComprobante_BOLETA.getInt());
        tbRecaudacionDiaria.setIdTipoDocumentoPagado(Parametro.IdTipoDocumentoPago_RF.getInt());
        if (estaEnSaneamiento) tbRecaudacionDiaria.setMontoRecaudado(getPredioDeudasPendientesRecibosXIdCorrRecFac(s, tbReciboFacturacion.getIdCorrRecfac()).getMontoSaneamiento());
        else tbRecaudacionDiaria.setMontoRecaudado(tbReciboFacturacion.getTotalPendiente());        
        tbRecaudacionDiaria.setNumInscripcion(tbReciboFacturacion.getTbSuministro().getNumInscripcion());
        tbRecaudacionDiaria.setFlagSaneamiento(estaEnSaneamiento);
        tbRecaudacionDiaria.setIdCorrOficinaRecaudacion(tbRecaudador.getTbRecaudadorPK().getIdCorrOficinaRecaudacion());
        if (pagoRecibo != null) {
            tbRecaudacionDiaria.setMontoEntregado(pagoRecibo.getMontoEntregado());
            tbRecaudacionDiaria.setMontoVuelto(pagoRecibo.getMontoVuelto());
            tbRecaudacionDiaria.setNumeroOperacionPos(pagoRecibo.getNumOperacionPos());
            tbRecaudacionDiaria.setTbCheque(pagoRecibo.getTbCheque());
        }
        tbRecaudacionDiaria.setIdCorrTicket(idCorrTicket == null ? secuencia : idCorrTicket);
        tbRecaudacionDiaria.setIdGrupoRecaudadorT(tbRecaudador.getIdGrupoRecaudadorT());
        return tbRecaudacionDiaria;
    }

    public void calcularInteresPorMora(Session s, TbReciboFacturacion reciboFacturacion, String dniRecaudador) throws Exception {
        if(reciboFacturacion.getFechaCancelado()==null) throw new ExceptionRecaudacion("RECIBO DE FACTURACIÓN DEL PERIODO "+String.format("%02d",reciboFacturacion.getMesFacturacion())+"/"+reciboFacturacion.getAnioFacturacion()+" NO TIENE FECHA DE CANCELADO");        
        if(reciboFacturacion.getTbNota() == null){//RECIBO NO DEBE ESTAR EN NOTA
            long fechaDiaPago = reciboFacturacion.getFechaCancelado().getTime();
            long fechaVencimientoReciboAPagar = reciboFacturacion.getFechaVencimiento().getTime();
            if (fechaVencimientoReciboAPagar < fechaDiaPago) {
                TbPeriodo periodoActual = tbPeriodoFacadeLocal.buscarPeriodoActual(s);
                TbReciboFacturacion ultimoRecibo = (TbReciboFacturacion) s.createQuery("from TbReciboFacturacion as o where o.tbSuministro.numInscripcion=? and o.idEstadoReciboT<> 3 order by o.idCorrRecfac desc ").setLong(0, reciboFacturacion.getTbSuministro().getNumInscripcion()).setMaxResults(1).uniqueResult();
                long fechaVencimientoUltimoRecibo;
                if (ultimoRecibo.getTbNota() == null) fechaVencimientoUltimoRecibo = ultimoRecibo.getFechaVencimiento().getTime(); // si recibo no tiene nota calcular interes con fecha de vencimiento del recibo                    
                else fechaVencimientoUltimoRecibo = ultimoRecibo.getTbNota().getFechaVencimiento().getTime(); //si recibo tiene nota calcular interes con fecha de vencimiento de la nota                                    

                if (fechaVencimientoUltimoRecibo < fechaDiaPago) {
                    long diasVencido = (fechaDiaPago - fechaVencimientoUltimoRecibo) / (1000 * 60 * 60 * 24);
                    Double v_TAM = Double.parseDouble(periodoActual.getTasaInteres().toString());
                    // OBTENGO SUS CARGOS
                    List<TbReciboFacturacionCargos> listaDetalleReciboFacturacion = (List<TbReciboFacturacionCargos>) reciboFacturacion.getTbReciboFacturacionCargosCollection();
                    //t.deuda*(t.tasa/30)*t.dias
                    double interes_por_mora = getInteresMontoPorMora(listaDetalleReciboFacturacion, v_TAM, diasVencido);
                    if (interes_por_mora > 0) {
                        TbCargosSuministro cargosSuministro = new TbCargosSuministro();
                        TbSuministro tbSuministro = reciboFacturacion.getTbSuministro();
                        cargosSuministro.setIdUsuarioRegistro(dniRecaudador);
                        cargosSuministro.setFechaRegistro(new Fecha().getDate());
                        cargosSuministro.setMonto(BigDecimal.valueOf(interes_por_mora));
                        cargosSuministro.setIdEstadoCargoT(Parametro.IdEstadoCargoSuministro_POR_FACTURAR.getVal());
                        Parametro conceptoMora = Parametro.IdConcepto_INTERES_MORATORIO;
                        cargosSuministro.setTbConceptos(new TbConceptos((long) conceptoMora.getInt()));
                        cargosSuministro.setTbSuministro(tbSuministro);
                        cargosSuministro.setTbReciboFacturacion(reciboFacturacion);
                        TbReciboFacturacion ultimoReciboFacturadoProvinciaDistritoCiclo = (TbReciboFacturacion)s.getNamedQuery("TbReciboFacturacion.getUltimoReciboIdProvinciaDistritoCiclo")
                        .setInteger("idProvincia", tbSuministro.getIdProvincia())
                        .setInteger("idDistrito", tbSuministro.getIdDistrito())
                        .setInteger("idCiclo", tbSuministro.getTbCiclo().getTbCicloPK().getIdCiclo())
                        .setMaxResults(1)
                        .uniqueResult();
                        if(ultimoReciboFacturadoProvinciaDistritoCiclo != null){
                            if(ultimoReciboFacturadoProvinciaDistritoCiclo.getMesFacturacion() == 12){
                                cargosSuministro.setIdPeriodoAnio(ultimoReciboFacturadoProvinciaDistritoCiclo.getAnioFacturacion() + 1);
                                cargosSuministro.setIdPeriodoMes(1);
                            }else{
                                cargosSuministro.setIdPeriodoAnio(ultimoReciboFacturadoProvinciaDistritoCiclo.getAnioFacturacion());
                                cargosSuministro.setIdPeriodoMes(ultimoReciboFacturadoProvinciaDistritoCiclo.getMesFacturacion() + 1);
                            }
                        }else{
                            if (periodoActual.getTbPeriodoPK().getIdPeriodoMes() == 12) {
                                cargosSuministro.setIdPeriodoAnio(periodoActual.getTbPeriodoPK().getIdPeriodoAnio() + 1);
                                cargosSuministro.setIdPeriodoMes(1);
                            } else {
                                cargosSuministro.setIdPeriodoAnio(periodoActual.getTbPeriodoPK().getIdPeriodoAnio());
                                cargosSuministro.setIdPeriodoMes(periodoActual.getTbPeriodoPK().getIdPeriodoMes() + 1);
                            }
                        }

                        s.save(cargosSuministro);
                    }

                }
            }
        }
    }

    private double getInteresMontoPorMora(List<TbReciboFacturacionCargos> listaDetalleReciboFacturacion, Double v_TAM, long diasVencido) throws Exception {
        double interes_por_mora = 0.0;
        BigDecimal montoAfectoInteres = BigDecimal.ZERO;

        for (TbReciboFacturacionCargos tbReciboFacturacionCargos : listaDetalleReciboFacturacion) {
            String idConcepto = tbReciboFacturacionCargos.getTbConceptos().getIdConcepto().toString();
            Parametro parametroConceptosInafectosInteres = Parametro.getTipoConceptoInafectoInteres(idConcepto);
            if (parametroConceptosInafectosInteres == null) {
                montoAfectoInteres = montoAfectoInteres.add(tbReciboFacturacionCargos.getMontoCargado());
            } else { // ES CONCEPTO INAFECTO A INTERES MORATORIO
                montoAfectoInteres = montoAfectoInteres.add(BigDecimal.ZERO);
            }

        }
        interes_por_mora = montoAfectoInteres.doubleValue() * (v_TAM / 30) * diasVencido;
        return interes_por_mora;
    }

    public void registrarPagoRecibo_CuentaCorriente(Session s, TbReciboColateral tbReciboColateral, Long idCorrTicket) throws RuntimeException {
        Date now = Calendar.getInstance().getTime();
        long numInscripcion = tbReciboColateral.getNumInscripcion();
        String cadenaHQL = "from TbCuentaCorrienteDetalle as o "
                + "where o.tbCuentaCorriente.numInscripcion=? "
                + "order by o.idCorrTbCuentaCorrienteDetalle desc limit 1";
        TbCuentaCorrienteDetalle corrienteDetalle_actual = (TbCuentaCorrienteDetalle) s.createQuery(cadenaHQL).setLong(0, numInscripcion).setMaxResults(1).uniqueResult();
        TbCuentaCorrienteDetalle ccd = new TbCuentaCorrienteDetalle();
        ccd.setFecha(now);
        ccd.setHora(now);
        ccd.setTbCuentaCorriente(new TbCuentaCorriente(numInscripcion));
        ccd.setTbReciboColateral(tbReciboColateral);
        ccd.setIdCorrConceptoCuentaCorriente(Parametro.IdConceptoCTACTE_PAGO_COLATERAL.getInt());
        ccd.setMontoCargo(BigDecimal.ZERO);
        ccd.setMontoAbono(tbReciboColateral.getTotalPendiente());
        ccd.setMontoSaldo(corrienteDetalle_actual.getMontoSaldo().add(ccd.getMontoCargo()).subtract(ccd.getMontoAbono()));
        ccd.setIdCorrTicket(idCorrTicket);
        verlog.debug("PAGO DE RECIBO COLATERAL " + tbReciboColateral.toString() + " EN CTA CTE DE SUMINISTRO " + tbReciboColateral.getNumInscripcion());
        s.save(ccd);
        s.flush();        
    }

    public void registrarPagoRecibo_CuentaCorriente(Session s, TbNota tbNota, List<TbNotaDetalleCargos> listTbNotaDetalleCargos_Convenios, TbRecaudacionDiaria recaudacionDiaria) throws RuntimeException {
        Date now = Calendar.getInstance().getTime();
        long numInscripcion = tbNota.getNumInscripcion();
        long idCorrTbNota = tbNota.getIdCorrTbNota();
        String cadenaHQL = "from TbCuentaCorrienteDetalle as o "
                + "where o.tbCuentaCorriente.numInscripcion=? "
                + "order by o.idCorrTbCuentaCorrienteDetalle desc limit 1";
        TbCuentaCorrienteDetalle corrienteDetalle_actual = (TbCuentaCorrienteDetalle) s.createQuery(cadenaHQL)
                .setLong(0, numInscripcion)
                .setMaxResults(1).uniqueResult();
        BigDecimal montoSaldoCtaCte = BigDecimal.ZERO;
        if (corrienteDetalle_actual != null) {
            montoSaldoCtaCte = corrienteDetalle_actual.getMontoSaldo();
        }
        TbCuentaCorrienteDetalle ccd = new TbCuentaCorrienteDetalle();
        ccd.setFecha(now);
        ccd.setHora(now);
        ccd.setTbCuentaCorriente(new TbCuentaCorriente(numInscripcion));
        ccd.setTbNota(tbNota);
        ccd.setIdCorrConceptoCuentaCorriente(Parametro.IdConceptoCTACTE_PAGO_RECIBOS_PENSIONES.getInt());

        BigDecimal montoAbono = BigDecimal.ZERO;
        if (listTbNotaDetalleCargos_Convenios == null || listTbNotaDetalleCargos_Convenios.isEmpty()) montoAbono = tbNota.getTotalPagoUsuario();
        else {
            BigDecimal montoConvenios = BigDecimal.ZERO;
            for (TbNotaDetalleCargos cargos_CuotaConvenio : listTbNotaDetalleCargos_Convenios) montoConvenios = montoConvenios.add(cargos_CuotaConvenio.getMontoCargado());
            montoAbono = tbNota.getTotalPagoUsuario().subtract(montoConvenios);
        }
        ccd.setMontoCargo(BigDecimal.ZERO);
        ccd.setMontoAbono(montoAbono);
        ccd.setMontoSaldo(montoSaldoCtaCte.subtract(montoAbono));
        ccd.setIdCorrTicket(recaudacionDiaria.getIdCorrTicket());
//        verlog.debug("PAGO DE RECIBO NOTA " + tbNota.toString() + " EN CTA CTE DE SUMINISTRO " + tbNota.getNumInscripcion());
        if (!Parametro.IdTipoNotaT_PAGO.compare(String.valueOf(tbNota.getIdTipoNota()))) {
            s.save(ccd);
            s.flush();
        } else ccd.setMontoSaldo(montoSaldoCtaCte);

        if (listTbNotaDetalleCargos_Convenios != null && !listTbNotaDetalleCargos_Convenios.isEmpty()) {
            BigDecimal saldo = ccd.getMontoSaldo();
            verlog.debug(listTbNotaDetalleCargos_Convenios.toString());
            for (TbNotaDetalleCargos cargos_CuotaConvenio : listTbNotaDetalleCargos_Convenios) {
                TbCuentaCorrienteDetalle ccd_convenio = new TbCuentaCorrienteDetalle();
                Long idConcepto = cargos_CuotaConvenio.getTbConceptos().getIdConcepto();
                Long idCorrConceptoCtaCte = 0L;
                saldo = saldo.subtract(cargos_CuotaConvenio.getMontoCargado());
                ccd_convenio.setFecha(now);
                ccd_convenio.setHora(now);
                ccd_convenio.setMontoAbono(cargos_CuotaConvenio.getMontoCargado());
                ccd_convenio.setMontoCargo(BigDecimal.ZERO);
                ccd_convenio.setMontoSaldo(saldo);
                if (cargos_CuotaConvenio.getNumCuota() == 0) {
                    ccd_convenio.setIdCorrConceptoCuentaCorriente(Parametro.IdConceptoCTACTE_PAGO_INICIAL_POR_CONVENIO.getInt());
                } else {
                    if(idConcepto.intValue() == Parametro.IdConcepto_CuotaConvenio.getInt()){
                        idCorrConceptoCtaCte = Parametro.IdConceptoCTACTE_PAGO_CUOTAS_CONVENIO.getLong();
                    }else if(idConcepto.intValue() == Parametro.IdConcepto_FONAVI.getInt()){
                        idCorrConceptoCtaCte = Parametro.IdConceptoCTACTE_PAGO_DE_CUOTA_DE_FONAVI.getLong();
                    }else if(idConcepto.intValue() == Parametro.IdConcepto_CuotaFraccionamientoDU.getInt()){
                        idCorrConceptoCtaCte = Parametro.IdConceptoCTACTE_PAGO_CUOTA_FRACCIONAMIENTO_POR_DU.getLong();
                    }else{
                        idCorrConceptoCtaCte = -1L;
                    }
                    ccd_convenio.setIdCorrConceptoCuentaCorriente(idCorrConceptoCtaCte);
                }
                ccd_convenio.setTbNota(tbNota);
                ccd_convenio.setTbConvenio(cargos_CuotaConvenio.getTbConvenio());
                ccd_convenio.setNumCuota(cargos_CuotaConvenio.getNumCuota());
                ccd_convenio.setTbCuentaCorriente(new TbCuentaCorriente(numInscripcion));
                ccd_convenio.setIdCorrTicket(recaudacionDiaria.getIdCorrTicket());
//                verlog.debug("PAGO DE CONVENIO " + cargos_CuotaConvenio.getTbConvenio() + " CUOTA " + cargos_CuotaConvenio.getNumCuota() + " EN RECIBO NOTA " + tbNota.toString() + " EN CTA CTE DE SUMINISTRO " + tbNota.getNumInscripcion());
                s.save(ccd_convenio);
                s.flush();
            }
        }        
    }

    public void registrarPagoReciboNotaDebito_CuentaCorriente(Session s, TbNota tbNota, List<TbNotaDetalleCargos> listTbNotaDetalleCargos_Convenios, TbRecaudacionDiaria recaudacionDiaria) throws RuntimeException {
        Date now = Calendar.getInstance().getTime();
        long numInscripcion = tbNota.getNumInscripcion();
        long idCorrTbNota = tbNota.getIdCorrTbNota();
        String cadenaHQL = "from TbCuentaCorrienteDetalle as o "
                + "where o.tbCuentaCorriente.numInscripcion=? "
                + "order by o.idCorrTbCuentaCorrienteDetalle desc limit 1";
        TbCuentaCorrienteDetalle corrienteDetalle_actual = (TbCuentaCorrienteDetalle) s.createQuery(cadenaHQL).setLong(0, numInscripcion).setMaxResults(1).uniqueResult();
        BigDecimal montoSaldoCtaCte = BigDecimal.ZERO;
        if (corrienteDetalle_actual != null) montoSaldoCtaCte = corrienteDetalle_actual.getMontoSaldo();        
        TbCuentaCorrienteDetalle ccd = new TbCuentaCorrienteDetalle();
        ccd.setFecha(now);
        ccd.setHora(now);
        ccd.setTbCuentaCorriente(new TbCuentaCorriente(numInscripcion));
        ccd.setTbNota(tbNota);
        ccd.setIdCorrConceptoCuentaCorriente(Parametro.IdConceptoCTACTE_PAGO_RECIBOS_PENSIONES.getInt());
        ccd.setIdCorrTicket(recaudacionDiaria.getIdCorrTicket());
        BigDecimal montoAbono = BigDecimal.ZERO;
        if (listTbNotaDetalleCargos_Convenios == null || listTbNotaDetalleCargos_Convenios.isEmpty()) montoAbono = tbNota.getTotalNota();
        else {
            BigDecimal montoConvenios = BigDecimal.ZERO;
            for (TbNotaDetalleCargos cargos_CuotaConvenio : listTbNotaDetalleCargos_Convenios) montoConvenios = montoConvenios.add(cargos_CuotaConvenio.getMontoCargado());
            montoAbono = tbNota.getTotalNota().subtract(montoConvenios);
        }
        ccd.setMontoCargo(BigDecimal.ZERO);
        ccd.setMontoAbono(montoAbono);
        ccd.setMontoSaldo(montoSaldoCtaCte.subtract(montoAbono));

        verlog.debug("PAGO DE RECIBO NOTA " + tbNota.toString() + " EN CTA CTE DE SUMINISTRO " + tbNota.getNumInscripcion());
        if (!Parametro.IdTipoNotaT_PAGO.compare(String.valueOf(tbNota.getIdTipoNota()))) {
            s.save(ccd);
            s.flush();
        } else ccd.setMontoSaldo(montoSaldoCtaCte);        

        if (listTbNotaDetalleCargos_Convenios != null && !listTbNotaDetalleCargos_Convenios.isEmpty()) {
            BigDecimal saldo = ccd.getMontoSaldo();
            verlog.debug(listTbNotaDetalleCargos_Convenios.toString());
            for (TbNotaDetalleCargos cargos_CuotaConvenio : listTbNotaDetalleCargos_Convenios) {
                TbCuentaCorrienteDetalle ccd_convenio = new TbCuentaCorrienteDetalle();
                Long idConcepto = cargos_CuotaConvenio.getTbConceptos().getIdConcepto();
                Long idCorrConceptoCtaCte = 0L;
                saldo = saldo.subtract(cargos_CuotaConvenio.getMontoCargado().subtract(cargos_CuotaConvenio.getMontoOriginal()));
                ccd_convenio.setFecha(now);
                ccd_convenio.setHora(now);
                ccd_convenio.setMontoAbono(cargos_CuotaConvenio.getMontoCargado().subtract(cargos_CuotaConvenio.getMontoOriginal()));
                ccd_convenio.setMontoCargo(BigDecimal.ZERO);
                ccd_convenio.setMontoSaldo(saldo);
                if (cargos_CuotaConvenio.getNumCuota() == 0) {
                    ccd_convenio.setIdCorrConceptoCuentaCorriente(Parametro.IdConceptoCTACTE_PAGO_INICIAL_POR_CONVENIO.getInt());
                } else {
                    if(idConcepto.intValue() == Parametro.IdConcepto_CuotaConvenio.getInt()){
                        idCorrConceptoCtaCte = Parametro.IdConceptoCTACTE_PAGO_CUOTAS_CONVENIO.getLong();
                    }else if(idConcepto.intValue() == Parametro.IdConcepto_FONAVI.getInt()){
                        idCorrConceptoCtaCte = Parametro.IdConceptoCTACTE_PAGO_DE_CUOTA_DE_FONAVI.getLong();
                    }else if(idConcepto.intValue() == Parametro.IdConcepto_CuotaFraccionamientoDU.getInt()){
                        idCorrConceptoCtaCte = Parametro.IdConceptoCTACTE_PAGO_CUOTA_FRACCIONAMIENTO_POR_DU.getLong();
                    }else{
                        idCorrConceptoCtaCte = -1L;
                    }
                    ccd_convenio.setIdCorrConceptoCuentaCorriente(idCorrConceptoCtaCte);
                }
                ccd_convenio.setTbNota(tbNota);
                ccd_convenio.setTbConvenio(cargos_CuotaConvenio.getTbConvenio());
                ccd_convenio.setNumCuota(cargos_CuotaConvenio.getNumCuota());
                ccd_convenio.setTbCuentaCorriente(new TbCuentaCorriente(numInscripcion));
                verlog.debug("PAGO DE CONVENIO " + cargos_CuotaConvenio.getTbConvenio() + " CUOTA " + cargos_CuotaConvenio.getNumCuota() + " EN RECIBO NOTA " + tbNota.toString() + " EN CTA CTE DE SUMINISTRO " + tbNota.getNumInscripcion());
                s.save(ccd_convenio);
                s.flush();
            }
        }
    }

    /**
     * Metodo que aplica la Nota de credito en la cuenta corriente del usuario
     *
     * @param s La sesion de Hibernate
     * @param tbNota Instancia de la Nota
     * @throws RuntimeException
     */
    @Override
    public void registrarAplicacionNotaCredito_CuentaCorriente(Session s, TbNota tbNota, TbRecaudacionDiaria recaudacionDiaria) throws RuntimeException {
        Date now = Calendar.getInstance().getTime();
        long numInscripcion = tbNota.getNumInscripcion();
        TbCuentaCorrienteDetalle corrienteDetalle_actual = (TbCuentaCorrienteDetalle) s.createQuery("from TbCuentaCorrienteDetalle as o where o.tbCuentaCorriente.numInscripcion=? order by o.idCorrTbCuentaCorrienteDetalle desc limit 1").setLong(0, numInscripcion).setMaxResults(1).uniqueResult();
        BigDecimal montoSaldoCtaCte = BigDecimal.ZERO;
        if (corrienteDetalle_actual != null) {
            montoSaldoCtaCte = corrienteDetalle_actual.getMontoSaldo();
        }
        TbCuentaCorrienteDetalle ccd = new TbCuentaCorrienteDetalle();
        ccd.setFecha(now);
        ccd.setHora(now);
        ccd.setTbCuentaCorriente(corrienteDetalle_actual.getTbCuentaCorriente() != null ? corrienteDetalle_actual.getTbCuentaCorriente() : new TbCuentaCorriente(numInscripcion));
        ccd.setTbNota(tbNota);
        ccd.setIdCorrConceptoCuentaCorriente(Parametro.IdConceptoCTACTE_APLICACION_NOTA_CREDITO.getInt());

        ccd.setMontoCargo(tbNota.getTotalNota());
        ccd.setMontoAbono(BigDecimal.ZERO);
        ccd.setMontoSaldo(montoSaldoCtaCte.add(ccd.getMontoCargo()));
        ccd.setIdCorrTicket(recaudacionDiaria.getIdCorrTicket());
        s.save(ccd);
        s.save(recaudacionDiaria);
        verlog.debug("APLICACION DE NOTA CREDITO " + tbNota.toString() + " EN CTA CTE DE SUMINISTRO " + tbNota.getNumInscripcion());
    }

    /**
     * Metodo que aplica la Nota de credito en la cuenta corriente del usuario
     *
     * @param s La sesion de Hibernate
     * @param nota Instancia de la Nota
     * @throws RuntimeException
     */
    @Override
    public void registrarAplicacionNotaCobranza_CuentaCorriente(Session s, TbNotaCobranza nota, TbRecaudacionDiaria recaudacionDiaria) throws RuntimeException {
        Date now = Calendar.getInstance().getTime();
        long numInscripcion = nota.getNumInscripcion();
        TbCuentaCorrienteDetalle corrienteDetalle_actual = (TbCuentaCorrienteDetalle) s.createQuery("from TbCuentaCorrienteDetalle as o where o.tbCuentaCorriente.numInscripcion=? order by o.idCorrTbCuentaCorrienteDetalle desc limit 1").setLong(0, numInscripcion).setMaxResults(1).uniqueResult();
        BigDecimal montoSaldoCtaCte = BigDecimal.ZERO;
        if (corrienteDetalle_actual != null) {
            montoSaldoCtaCte = corrienteDetalle_actual.getMontoSaldo();
        }
        TbCuentaCorrienteDetalle ccd = new TbCuentaCorrienteDetalle();
        ccd.setFecha(now);
        ccd.setHora(now);
        ccd.setTbCuentaCorriente(corrienteDetalle_actual.getTbCuentaCorriente() != null ? corrienteDetalle_actual.getTbCuentaCorriente() : new TbCuentaCorriente(numInscripcion));
        ccd.setTbNotaCobranza(nota);
        ccd.setIdCorrTicket(recaudacionDiaria.getIdCorrTicket());
        switch (Parametro.getTipoOrigenNotaCobranza(nota.getIdTipoOrigenNotaCobranzaT())) {
            case IdTipoOrigenNotaCobranza_PAGO_DOBLE: {
                ccd.setIdCorrConceptoCuentaCorriente(Parametro.IdConceptoCTACTE_APLICACION_NOTA_COBRANZA_PAGO_DOBLE.getInt());
                break;
            }
            case IdTipoOrigenNotaCobranza_PAGO_ANTICIPO: {
                ccd.setIdCorrConceptoCuentaCorriente(Parametro.IdConceptoCTACTE_APLICACION_NOTA_COBRANZA_PAGO_ANTICIPO.getInt());
                break;
            }
            case IdTipoOrigenNotaCobranza_PAGO_A_CUENTA: {
                ccd.setIdCorrConceptoCuentaCorriente(Parametro.IdConceptoCTACTE_APLICACION_NOTA_COBRANZA_PAGO_A_CUENTA.getInt());
                break;
            }
            case IdTipoOrigenNotaCobranza_REGULARIZACION_POR_SALDO_A_FAVOR: {
                ccd.setIdCorrConceptoCuentaCorriente(Parametro.IdConceptoCTACTE_APLICACION_NOTA_COBRANZA_REGULARIZACION_POR_SALDO_A_FAVOR.getInt());
                break;
            }
            
            case IdTipoOrigenNotaCobranza_ANTICIPO_COMPENSADO: {
                ccd.setIdCorrConceptoCuentaCorriente(Parametro.IdConceptoCTACTE_NOTA_CONTABLE_APLICADA_ANTICIPO_COMPENSADO.getInt());
                break;
            }
            
            case IdTipoOrigenNotaCobranza_TRASLADO_SALDO_ABONO: {
                ccd.setIdCorrConceptoCuentaCorriente(Parametro.IdConceptoCTACTE_APLICACION_NOTA_COBRANZA_TRASLADO_SALDO_ABONO.getInt());
                break;
            }
            
            //YA NO EXISTE NC POR PAGO DE RECIBO PAGADO
//            case IdTipoOrigenNotaCobranza_REBAJA_RECIBO_PAGADO: {
//                ccd.setIdCorrConceptoCuentaCorriente(Parametro.IdConceptoCTACTE_APLICACION_NOTA_COBRANZA_REBAJA_RECIBO_PAGADO.getInt());
//                break;
//            }
        }
        ccd.setMontoCargo(nota.getTotalPendiente());
        ccd.setMontoAbono(BigDecimal.ZERO);
        ccd.setMontoSaldo(montoSaldoCtaCte.add(ccd.getMontoCargo()));
        s.save(ccd);
        s.save(recaudacionDiaria);
        verlog.debug("APLICACION DE NOTA CREDITO " + nota.toString() + " EN CTA CTE DE SUMINISTRO " + nota.getNumInscripcion());
    }

    public void registrarPagoReciboFacturacion_CuentaCorriente(Session s, TbReciboFacturacion tbReciboFacturacion, List<TbReciboFacturacionCargos> listTbReciboFacturacionCargos_Convenios, TbRecaudacionDiaria recaudacionDiaria) throws RuntimeException {
        Date now = Calendar.getInstance().getTime();
        long numInscripcion = tbReciboFacturacion.getTbSuministro().getNumInscripcion();        
        String cadenaHQL = "from TbCuentaCorrienteDetalle as o where o.tbCuentaCorriente.numInscripcion=? order by o.idCorrTbCuentaCorrienteDetalle desc limit 1";
        TbCuentaCorrienteDetalle corrienteDetalle_actual = (TbCuentaCorrienteDetalle) s.createQuery(cadenaHQL).setLong(0, numInscripcion).setMaxResults(1).uniqueResult();
        BigDecimal montoSaldoCtaCte = BigDecimal.ZERO;
        if (corrienteDetalle_actual != null) montoSaldoCtaCte = corrienteDetalle_actual.getMontoSaldo();        
        TbCuentaCorrienteDetalle ccd = new TbCuentaCorrienteDetalle();
        ccd.setFecha(now);
        ccd.setHora(now);
        ccd.setTbCuentaCorriente(new TbCuentaCorriente(numInscripcion));
        ccd.setTbReciboFacturacion(tbReciboFacturacion);
        ccd.setIdCorrConceptoCuentaCorriente(Parametro.IdConceptoCTACTE_PAGO_RECIBOS_PENSIONES.getInt());
        ccd.setIdCorrTicket(recaudacionDiaria.getIdCorrTicket());
        BigDecimal montoAbono = BigDecimal.ZERO;
        if (listTbReciboFacturacionCargos_Convenios == null || listTbReciboFacturacionCargos_Convenios.isEmpty()) montoAbono = tbReciboFacturacion.getTotalPendiente();
        else {
            BigDecimal montoConvenios = BigDecimal.ZERO;
            for (TbReciboFacturacionCargos cargos_CuotaConvenio : listTbReciboFacturacionCargos_Convenios) montoConvenios = montoConvenios.add(cargos_CuotaConvenio.getMontoCargado());            
            montoAbono = tbReciboFacturacion.getTotalPendiente().subtract(montoConvenios);
        }
        ccd.setMontoCargo(BigDecimal.ZERO);
        ccd.setMontoAbono(montoAbono);
        ccd.setMontoSaldo(montoSaldoCtaCte.subtract(montoAbono));
        verlog.debug("PAGO DE RECIBO FACTURACION " + tbReciboFacturacion.toString() + " EN CTA CTE DE SUMINISTRO " + tbReciboFacturacion.getTbSuministro().getNumInscripcion());
        s.save(ccd);
        s.flush();
        if (listTbReciboFacturacionCargos_Convenios != null && !listTbReciboFacturacionCargos_Convenios.isEmpty()) {
            BigDecimal saldo = ccd.getMontoSaldo();
            for (TbReciboFacturacionCargos cargos_CuotaConvenio : listTbReciboFacturacionCargos_Convenios) {
                TbCuentaCorrienteDetalle ccd_convenio = new TbCuentaCorrienteDetalle();
                Long idConcepto = cargos_CuotaConvenio.getTbConceptos().getIdConcepto();
                Long idCorrConceptoCtaCte = 0L;
                saldo = saldo.subtract(cargos_CuotaConvenio.getMontoCargado());
                ccd_convenio.setFecha(now);
                ccd_convenio.setHora(now);
                ccd_convenio.setMontoAbono(cargos_CuotaConvenio.getMontoCargado());
                ccd_convenio.setMontoCargo(BigDecimal.ZERO);
                ccd_convenio.setMontoSaldo(saldo);
                if(idConcepto.intValue() == Parametro.IdConcepto_CuotaConvenio.getInt()){
                    idCorrConceptoCtaCte = Parametro.IdConceptoCTACTE_PAGO_CUOTAS_CONVENIO.getLong();
                }else if(idConcepto.intValue() == Parametro.IdConcepto_FONAVI.getInt()){
                    idCorrConceptoCtaCte = Parametro.IdConceptoCTACTE_PAGO_DE_CUOTA_DE_FONAVI.getLong();
                }else if(idConcepto.intValue() == Parametro.IdConcepto_CuotaFraccionamientoDU.getInt()){
                    idCorrConceptoCtaCte = Parametro.IdConceptoCTACTE_PAGO_CUOTA_FRACCIONAMIENTO_POR_DU.getLong();
                }else{
                    idCorrConceptoCtaCte = -1L;
                }
                ccd_convenio.setIdCorrConceptoCuentaCorriente(idCorrConceptoCtaCte);
                ccd_convenio.setTbReciboFacturacion(tbReciboFacturacion);
                ccd_convenio.setTbConvenio(new TbConvenio(cargos_CuotaConvenio.getIdCorrConvenios()));
                ccd_convenio.setNumCuota(cargos_CuotaConvenio.getNumCuota());
                ccd_convenio.setTbCuentaCorriente(new TbCuentaCorriente(numInscripcion));
                ccd_convenio.setIdCorrTicket(recaudacionDiaria.getIdCorrTicket());
                verlog.debug("PAGO DE CONVENIO " + cargos_CuotaConvenio.getIdCorrConvenios() + " CUOTA " + cargos_CuotaConvenio.getNumCuota() + " EN RECIBO FACTURACION " + tbReciboFacturacion.toString() + " EN CTA CTE DE SUMINISTRO " + tbReciboFacturacion.getTbSuministro().getNumInscripcion());
                s.save(ccd_convenio);
                s.flush();
            }
        }        
    }
    
    public void registrarPagoReciboColateral_CuentaCorriente(Session s, TbReciboColateral tbReciboColateral, TbRecaudacionDiaria recaudacionDiaria) throws RuntimeException {
        Date now = Calendar.getInstance().getTime();
        long numInscripcion = tbReciboColateral.getNumInscripcion();
        String cadenaHQL = "from TbCuentaCorrienteDetalle as o where o.tbCuentaCorriente.numInscripcion=? order by o.idCorrTbCuentaCorrienteDetalle desc limit 1";
        TbCuentaCorrienteDetalle corrienteDetalle_actual = (TbCuentaCorrienteDetalle) s.createQuery(cadenaHQL).setLong(0, numInscripcion).setMaxResults(1).uniqueResult();
        BigDecimal montoSaldoCtaCte = BigDecimal.ZERO;
        if (corrienteDetalle_actual != null) montoSaldoCtaCte = corrienteDetalle_actual.getMontoSaldo();        
        TbCuentaCorrienteDetalle ccd = new TbCuentaCorrienteDetalle();
        ccd.setFecha(now);
        ccd.setHora(now);
        ccd.setTbCuentaCorriente(new TbCuentaCorriente(numInscripcion));
        //ccd.setTbReciboFacturacion(tbNotaCobranza);
        ccd.setIdCorrConceptoCuentaCorriente(Parametro.IdConceptoCTACTE_PAGO_COLATERAL.getInt());
        ccd.setTbReciboColateral(tbReciboColateral);
        BigDecimal montoAbono = tbReciboColateral.getTotalPendiente();
        ccd.setMontoCargo(BigDecimal.ZERO);
        ccd.setMontoAbono(montoAbono);
        ccd.setMontoSaldo(montoSaldoCtaCte.subtract(montoAbono));
        ccd.setIdCorrTicket(recaudacionDiaria.getIdCorrTicket());
        verlog.debug("RECIBO COLATERAL" + tbReciboColateral.toString() + " EN CTA CTE DE SUMINISTRO " + tbReciboColateral.getNumInscripcion());
        s.save(ccd);
        s.flush();
        verlog.debug("salio");
    }
    
    public void registrarPagoNotaCobranza_CuentaCorriente(Session s, TbNotaCobranza tbNotaCobranza, TbRecaudacionDiaria recaudacionDiaria) throws RuntimeException {
        Date now = Calendar.getInstance().getTime();
        long numInscripcion = tbNotaCobranza.getNumInscripcion();
        String cadenaHQL = "from TbCuentaCorrienteDetalle as o where o.tbCuentaCorriente.numInscripcion=? order by o.idCorrTbCuentaCorrienteDetalle desc limit 1";
        TbCuentaCorrienteDetalle corrienteDetalle_actual = (TbCuentaCorrienteDetalle) s.createQuery(cadenaHQL).setLong(0, numInscripcion).setMaxResults(1).uniqueResult();
        BigDecimal montoSaldoCtaCte = BigDecimal.ZERO;
        if (corrienteDetalle_actual != null) montoSaldoCtaCte = corrienteDetalle_actual.getMontoSaldo();        
        TbCuentaCorrienteDetalle ccd = new TbCuentaCorrienteDetalle();
        ccd.setFecha(now);
        ccd.setHora(now);
        ccd.setTbCuentaCorriente(new TbCuentaCorriente(numInscripcion));
        //ccd.setTbReciboFacturacion(tbNotaCobranza);
        switch (Parametro.getTipoOrigenNotaCobranza(tbNotaCobranza.getIdTipoOrigenNotaCobranzaT())) {
            case IdTipoOrigenNotaCobranza_REGULARIZACION_POR_SALDO_PENDIENTE: {
                ccd.setIdCorrConceptoCuentaCorriente(Parametro.IdConceptoCTACTE_PAGO_NOTA_COBRANZA_SALDO_PENDIENTE.getInt());
                break;
            }
            case IdTipoOrigenNotaCobranza_ANULACION_PAGO_FAVOR: {
                ccd.setIdCorrConceptoCuentaCorriente(Parametro.IdConceptoCTACTE_PAGO_NOTA_COBRANZA_ANULACION_PAGO_FAVOR.getInt());
                break;
            }
            case IdTipoOrigenNotaCobranza_REGULARIZACION_DE_REFINANCIAMIENTO: {
                ccd.setIdCorrConceptoCuentaCorriente(Parametro.IdConceptoCTACTE_PAGO_NOTA_COBRANZA_REGULARIZACION_REFINANCIAMIENTO.getInt());
                break;
            }
            case IdTipoOrigenNotaCobranza_ANTICIPO_FACTURADO: {
                ccd.setIdCorrConceptoCuentaCorriente(Parametro.IdConceptoCTACTE_PAGO_NOTA_CONTABLE_ANTICIPO_FACTURADO.getInt());
                break;
            }
            
            case IdTipoOrigenNotaCobranza_TRASLADO_SALDO_CARGO: {
                ccd.setIdCorrConceptoCuentaCorriente(Parametro.IdConceptoCTACTE_PAGO_COBRANZA_TRASLADO_SALDO_CARGO.getInt());
                break;
            }
        }
        //ccd.setIdCorrConceptoCuentaCorriente(Parametro.IdConceptoCTACTE_PAGO_NOTA_COBRANZA_SALDO_PENDIENTE.getInt());
        ccd.setTbNotaCobranza(tbNotaCobranza);
        BigDecimal montoAbono = tbNotaCobranza.getTotalPendiente();
        ccd.setMontoCargo(BigDecimal.ZERO);
        ccd.setMontoAbono(montoAbono);
        ccd.setMontoSaldo(montoSaldoCtaCte.subtract(montoAbono));
        ccd.setIdCorrTicket(recaudacionDiaria.getIdCorrTicket());
        verlog.debug("PAGO DE NOTA DE COBRANZA " + tbNotaCobranza.toString() + " EN CTA CTE DE SUMINISTRO " + tbNotaCobranza.getNumInscripcion());
        s.save(ccd);
        s.flush();
        verlog.debug("salio");
    }

//    public void registrarPagoRecibo_CuentaCorriente(Session s, TbReciboColateral colateral, TbReciboFacturacion facturacion, TbNota nota, List<TbReciboFacturacionCargos> listTbReciboFacturacionCargos_Convenios) throws RuntimeException {
//        Date now = Calendar.getInstance().getTime();
//        TbCuentaCorrienteDetalle corrienteDetalle_actual = (TbCuentaCorrienteDetalle) s.createQuery("from TbCuentaCorrienteDetalle as o where o.tbCuentaCorriente.numInscripcion=? order by o.idCorrTbCuentaCorrienteDetalle desc limit 1").setLong(0, num_inscripcion).setMaxResults(1).uniqueResult();
//        System.out.println("ENTRO>>>>>>>>>>>>>>>>>>" + corrienteDetalle_actual.getMontoSaldo());
//        TbCuentaCorrienteDetalle corrienteDetalle_pagoPension = new TbCuentaCorrienteDetalle();
//        corrienteDetalle_pagoPension.setFecha(now);
//        corrienteDetalle_pagoPension.setHora(now);
//        if (colateral != null) {
//            long numInscripcion = colateral.getNumInscripcion().longValue();
//            corrienteDetalle_pagoPension.setMontoAbono(colateral.getTotalPendiente());
//            corrienteDetalle_pagoPension.setTbReciboColateral(colateral);
//            corrienteDetalle_pagoPension.setMontoCargo(BigDecimal.ZERO);
//            corrienteDetalle_pagoPension.setMontoSaldo(corrienteDetalle_actual.getMontoSaldo().subtract(corrienteDetalle_pagoPension.getMontoAbono()));
//            corrienteDetalle_pagoPension.setTbCuentaCorriente(new TbCuentaCorriente(numInscripcion));
//            corrienteDetalle_pagoPension.setIdCorrConceptoCuentaCorriente(Parametro.IdConceptoCTACTE_PAGO_RECIBOS_PENSIONES.getInt());
//            verlog.debug("pago pension " + corrienteDetalle_pagoPension.getTbReciboFacturacion().toString());
//            s.save(corrienteDetalle_pagoPension);
//        }
//
//        if (facturacion != null) {
//            long numInscripcion = facturacion.getTbSuministro().getNumInscripcion();
//            
//        }
//        if (nota != null) {
//            long numInscripcion = nota.getNumInscripcion();
//            corrienteDetalle_pagoPension.setMontoAbono(nota.getTotalNota());
//            corrienteDetalle_pagoPension.setTbNota(nota);
//            corrienteDetalle_pagoPension.setMontoCargo(BigDecimal.ZERO);
//            corrienteDetalle_pagoPension.setMontoSaldo(corrienteDetalle_actual.getMontoSaldo().subtract(corrienteDetalle_pagoPension.getMontoAbono()));
//            corrienteDetalle_pagoPension.setTbCuentaCorriente(new TbCuentaCorriente(numInscripcion));
//            corrienteDetalle_pagoPension.setIdCorrConceptoCuentaCorriente(Parametro.IdConceptoCTACTE_PAGO_RECIBOS_PENSIONES.getInt());
//            verlog.debug("pago pension " + corrienteDetalle_pagoPension.getTbReciboFacturacion().toString());
//            s.save(corrienteDetalle_pagoPension);
//        }
//        verlog.debug("salio");
//    }
    public boolean cambiarEstadoConvenioCuotas(Session s, TbConvenioCuotas tbConvenioCuotas, String estadoCuota) throws Exception {
        boolean rpta = false;
        tbConvenioCuotas.setIdEstadoCuotaT(estadoCuota);
        // Transaction tx = null;
        try {
//            tx = s.beginTransaction();
//            tx.begin();
            s.update(tbConvenioCuotas);
//            tx.commit();
//            s.flush();
            rpta = true;
        } catch (Exception e) {
            verlog.warn("AdministrarPagos, cambiarEstadoConvenioCuotas---------> " + e.getMessage());
            rpta = false;
//            if (tx != null) {
//                tx.rollback();
//            }
        }
        return rpta;

    }

    public TbConvenioCuotas buscarTbConvenioCuotas(Session s, TbConvenioCuotasPK tbConvenioCuotasPK) throws RuntimeException {
        return tbConvenioCuotasFacadeLocal.find(s, tbConvenioCuotasPK);
    }

    public List<TbConvenioRecibos> buscarTbConvenioRecibosXIdCorrConvenio(Session s, Long idCorrConvenios) throws RuntimeException {
        return tbConvenioRecibosFacadeLocal.buscarTbConvenioRecibosXIdCorrConvenio(s, idCorrConvenios);
    }

    public void pagarConvenioRecibo(Session s, TbConvenioRecibos tbConvenioRecibos, BigDecimal montoCuotaConvenio) throws Exception {

        BigDecimal dif = tbConvenioRecibos.getMontoPendienteActual().subtract(montoCuotaConvenio);
        if (dif.signum() <= 0) {
            tbConvenioRecibos.setFlagPendiente(false);
            tbConvenioRecibos.setMontoPendienteActual(BigDecimal.ZERO);
        } else {
            tbConvenioRecibos.setMontoPendienteActual(dif);
        }

        List<TbConvenioRecibosCargos> listaTbConvenioRecibosCargos = buscarTbConvenioRecibosCargosXIdCorrConvDocXPrioridad(s, tbConvenioRecibos);
        if (listaTbConvenioRecibosCargos != null) {
            //for(TbConvenioRecibosCargos aux:listaTbConvenioRecibosCargos)verlog.debug("/"+aux.getTbConvenioRecibosCargosPK().getIdCorrConvenioDocumentos()+"-"+aux.getTbConvenioRecibosCargosPK().getIdConcepto()+"-"+aux.getConceptoCargo()+"/");
            BigDecimal montoConvenioRestante = montoCuotaConvenio;
            BigDecimal montoPendienteActual = BigDecimal.ZERO;
            verlog.debug("===========pagarConvenioRecibos:cargos===============");
            for (TbConvenioRecibosCargos aux : listaTbConvenioRecibosCargos) {
//                verlog.debug("/" + aux.getTbConvenioRecibosCargosPK().getIdConcepto() + " - " + aux.getTbConvenioRecibosCargosPK().getIdCorrConvenioDocumentos() + "/");
                verlog.debug("/" + aux.getIdConcepto() + " - " + aux.getTbConvenioRecibos().getIdCorrConvenioDocumentos() + "/");
                montoPendienteActual = aux.getMontoPendienteActual();
                if (aux.getFlagPendiente()) {
                    pagarConvenioReciboCargo(s, aux, montoConvenioRestante);
                }
                //verlog.debug(montoConvenioRestante.doubleValue()+"-"+montoPendienteActual+"="+(montoConvenioRestante.doubleValue() - montoPendienteActual));
                montoConvenioRestante = montoConvenioRestante.subtract(montoPendienteActual);
                if (montoConvenioRestante.doubleValue() <= 0) {
                    break;
                }
            }
        }
        s.update(tbConvenioRecibos);
    }

    public void pagarConvenioReciboCargo(Session s, TbConvenioRecibosCargos tbConvenioRecibosCargos, BigDecimal montoConvenio) throws RuntimeException {
        BigDecimal dif = tbConvenioRecibosCargos.getMontoPendienteActual().subtract(montoConvenio);
        if (dif.signum() <= 0) {
            tbConvenioRecibosCargos.setFlagPendiente(false);
            tbConvenioRecibosCargos.setMontoPendienteActual(BigDecimal.ZERO);
        } else {
            tbConvenioRecibosCargos.setMontoPendienteActual(dif);
        }
        s.update(tbConvenioRecibosCargos);
    }

    @Override
    public List<TableBeanBinding_SuministroReciboFacturacion> buscarReciboFacturacion(Session sesion, Long inscripcionOgrupo, int tipoBusqueda) {
        List<TableBeanBinding_SuministroReciboFacturacion> lista = null;
        Query query = sesion.getNamedQuery("TableBeanBinding_SuministroReciboFacturacion.getReciboNumInscripcion").setLong(0, inscripcionOgrupo).setInteger(1, tipoBusqueda);

        lista = query.list();
        return lista;
    }

    @Override
    public List<TbReciboFacturacion> buscarReciboFacturacion(Session s, Long numInscripcion) {
        List<TbReciboFacturacion> facturaciones = new ArrayList<TbReciboFacturacion>();
        StringBuilder filtroPago = new StringBuilder();
        filtroPago.append(" AND (t.idEstadoReciboT=").append(Parametro.IdEstadoPagoRF_PENDIENTE.getInt());//1
        filtroPago.append(" OR t.idEstadoReciboT=").append(Parametro.IdEstadoPagoRF_EN_NOTA_CREDITO.getInt());//5
        filtroPago.append(" OR t.idEstadoReciboT=").append(Parametro.IdEstadoPagoRF_EN_NOTA_DEBITO.getInt());//6
        filtroPago.append(" OR t.idEstadoReciboT=").append(Parametro.IdEstadoPagoRF_PAGO_PARCIAL_CONVENIO.getInt());//7
        filtroPago.append(" OR t.idEstadoReciboT=").append(Parametro.IdEstadoPagoRF_PENDIENTE_CONVENIO.getInt());//9
        filtroPago.append(" OR t.idEstadoReciboT=").append(Parametro.IdEstadoPagoRF_RECLAMO.getInt()).append(")");//12

        Query query = s.createQuery("FROM TbReciboFacturacion t WHERE t.tbSuministro.numInscripcion = ? " + filtroPago).setLong(0, numInscripcion);
        if (query.list() != null) {
            facturaciones = query.list();
        }
        return facturaciones;
    }

    public List<TbReclamo> buscarReclamosReciboFacturacion(Session s, Long numeroRecibo) {
        List<TbReclamo> reclamos = new ArrayList<TbReclamo>();
        Query query = s.createSQLQuery("SELECT tr.* FROM tb_reclamo_detalle_recibos as trdr inner join tb_reclamo as tr on trdr.id_corr_reclamo = tr.id_corr_reclamo WHERE trdr.id_corr_recfac=?").addEntity(TbReclamo.class).setLong(0, numeroRecibo);
        if (query.list() != null) {
            reclamos = query.list();
        }
        return reclamos;
    }

    public List<TbConvenio> buscarConvenioReciboFacturacion(Session s, Long numeroRecibo) {
        List<TbConvenio> convenios = new ArrayList<TbConvenio>();
        Query query = s.createSQLQuery("SELECT tc.* FROM tb_convenio_recibos as tcr inner join tb_convenio as tc on tcr.id_corr_convenios = tc.id_corr_convenios WHERE tcr.id_corr_recfac=?").addEntity(TbConvenio.class).setLong(0, numeroRecibo);
        if (query.list() != null) {
            convenios = query.list();
        }
        return convenios;
    }

    @Override
    public Long buscarReciboFacturacionAnterior(Long inscripcionOgrupo, Long idCorrRecFac) throws Exception {
        Connection cn = null;
        CallableStatement cs = null;
        Long codigoRecibo;

        DataSource dsComercial = beanBindingRecaudacionDAO.getDsComercial();
        try {
            cn = dsComercial.getConnection();
            cs = cn.prepareCall("{ call sp_rec_buscarrecibofacanterior_numins(?,?,?) }");
            cs.setLong(1, inscripcionOgrupo);
            cs.setLong(2, idCorrRecFac);
            cs.registerOutParameter(3, java.sql.Types.BIGINT);
            //cs.registerOutParameter(4, java.sql.Types.INTEGER);
            cs.execute();
            codigoRecibo = cs.getLong(3);

            cs.close();
        } catch (Exception e) {
            codigoRecibo = 0L;

            //throw new RuntimeException(e.getMessage());
        } finally {
            try {
                if (cn != null && !cn.isClosed()) {
                    cn.close();
                }
            } catch (SQLException ex) {
                verlog.warn("buscarReciboFacturacionAnterior sp_rec_buscarrecibofacanterior_numins ---", ex);
                throw new RuntimeException(ex.getMessage());
            }
        }
        return codigoRecibo;
    }

    @Override
    public List<Long> guardarReciboFacturacionSanearCliente(Session sesion, TbPredioDeudasPendientes deudasPendientes, List<TbPredioDeudasPendientesRecibos> list) throws RuntimeException {
        Transaction tx = null;
        List<Long> listaNumCodigoNotas = new ArrayList<Long>(1);
        try {
            tx = sesion.beginTransaction();
            tx.begin();
            sesion.saveOrUpdate(deudasPendientes);
            sesion.flush();
            for (TbPredioDeudasPendientesRecibos tbPredioDeudasPendientesRecibos : list) {
                tbPredioDeudasPendientesRecibos.setTbPredioDeudasPendientes(deudasPendientes);
                sesion.saveOrUpdate(tbPredioDeudasPendientesRecibos);
                sesion.flush();
                TbReciboFacturacion tbReciboFacturacion = tbPredioDeudasPendientesRecibos.getTbReciboFacturacion();

                Long numCodigoNota = null;
                if (tbPredioDeudasPendientesRecibos.getTbNota() != null) {
                    TbNota tbNota = tbPredioDeudasPendientesRecibos.getTbNota();
                    tbNota.setFlagSaneado(true);
                    sesion.saveOrUpdate(tbNota);
                    sesion.flush();
                    //numCodigoNota = guardaTbNotaDeTbNotaSaneado(sesion, tbReciboFacturacion, tbNota);
                } else {
                    //numCodigoNota = guardaTbNotaDeTbFacturacionSaneado(sesion, tbReciboFacturacion);
                    tbReciboFacturacion.setFlagSaneado(true);
                    sesion.saveOrUpdate(tbReciboFacturacion);
                    sesion.flush();
                }
                // guarda la nota del recibo saneado
                if (numCodigoNota != null) {
                    listaNumCodigoNotas.add(numCodigoNota);
                }

            }
            sesion.clear();
            tx.commit();

        } catch (RuntimeException e) {
            verlog.warn("SanearCliente-------->" + e.getMessage());
            if (tx != null) {
                tx.rollback();
            }
            throw e;
        }
        return listaNumCodigoNotas;
    }

    private Long guardaTbNotaDeTbFacturacionSaneado(Session sesion, TbReciboFacturacion tbReciboFacturacion) throws RuntimeException {
        Long numCodigoRuta = 0l;
        try {
            TbNota tbNota = new TbNota();
            Date now = Calendar.getInstance().getTime();
            TbSuministro tbSuministro = tbReciboFacturacion.getTbSuministro();
            tbNota.setNotaSerie(tbReciboFacturacion.getReccolSerie());
            String codigoNotaSiguiente = getSiguienteCodNota(sesion, tbNota);
            tbNota.setNotaCodigo(codigoNotaSiguiente);
            tbNota.setNotaVerificacion(tbReciboFacturacion.getReccolVerificacion());
            tbNota.setIdEstadoNotaT((short) Parametro.IdEstadoPagoN_PENDIENTE.getInt());
            tbNota.setFechaEmision(now);
            tbNota.setFechaVencimiento(now);
            tbNota.setFechaCancelado(null);
            tbNota.setFechaRegistroPago(null);
            tbNota.setMontoPendiente(tbReciboFacturacion.getMontoPendiente());
            tbNota.setIgvCalculado(tbReciboFacturacion.getIgvCalculado());
            tbNota.setIgvUtilizado(tbReciboFacturacion.getIgvUtilizado());
            tbNota.setTotalNota(tbReciboFacturacion.getTotalPendiente());
            tbNota.setTotalPagoUsuario(BigDecimal.ZERO);
            tbNota.setRedondeo(BigDecimal.valueOf(Math.abs(tbReciboFacturacion.getRedondeo().longValue())));
            tbNota.setMensajeBasico(tbReciboFacturacion.getMensajeBasico());
            tbNota.setMensajeAviso(tbReciboFacturacion.getMensajeAviso());
            tbNota.setMensajeEspecial(tbReciboFacturacion.getMensajeEspecial());
            tbNota.setMensajeDirigido(tbReciboFacturacion.getMensajeDirigido());
            tbNota.setIdCliente(tbReciboFacturacion.getIdCliente());
            tbNota.setNombreCompletoCliente(tbReciboFacturacion.getNombreCompletoCliente());
            tbNota.setIdTipoDocumentoT(tbReciboFacturacion.getIdTipoDocumentoT());
            tbNota.setTbReciboFacturacion(tbReciboFacturacion);
            tbNota.setIdUsuarioGeneracion(servicioUsuario.getDniUsuario());
            tbNota.setNumInscripcion(tbSuministro.getNumInscripcion());
            tbNota.setIdTipoNota((short) Parametro.IdTipoNotaT_CREDITO.getInt());
            tbNota.setIdDistrito(tbReciboFacturacion.getIdDistrito());
            tbNota.setIdDistritoCancelado(null);
            tbNota.setIdProvincia(tbReciboFacturacion.getIdProvincia());
            tbNota.setIdProvinciaCancelado(null);
            tbNota.setDireccionCompleta(tbReciboFacturacion.getDireccionCompleta());
            tbNota.setIdCiclo(tbReciboFacturacion.getIdCiclo());
            tbNota.setNumSolicitud(Long.valueOf(0));
            tbNota.setFlagJudicial(false);
            tbNota.setFlagEnConvenio(false);
            tbNota.setFlagSaneado(false);
            sesion.saveOrUpdate(tbNota);
            sesion.flush();
            numCodigoRuta = tbNota.getIdCorrTbNota();
            List<TbReciboFacturacionCargos> cargosRecibo = (List<TbReciboFacturacionCargos>) tbReciboFacturacion.getTbReciboFacturacionCargosCollection();
            for (TbReciboFacturacionCargos tbReciboFacturacionCargos : cargosRecibo) {
                TbNotaDetalleCargos tbNotaDetalleCargos = new TbNotaDetalleCargos();
                tbNotaDetalleCargos.setTbNota(tbNota);
                tbNotaDetalleCargos.setConceptoCargo(tbReciboFacturacionCargos.getConceptoCargo());
                tbNotaDetalleCargos.setMontoCargado(tbReciboFacturacionCargos.getMontoCargado());
                tbNotaDetalleCargos.setMontoOriginal(tbReciboFacturacionCargos.getMontoCargado());
                tbNotaDetalleCargos.setImponible(tbReciboFacturacionCargos.getImponible());
                tbNotaDetalleCargos.setNumCuota(tbReciboFacturacionCargos.getNumCuota());
                tbNotaDetalleCargos.setTotalCuotas(tbReciboFacturacionCargos.getTotalCuotas());
                tbNotaDetalleCargos.setTbConceptos(tbReciboFacturacionCargos.getTbConceptos());
                sesion.saveOrUpdate(tbNotaDetalleCargos);
                sesion.flush();
            }

        } catch (RuntimeException e) {
            verlog.warn("SanearCliente-------->" + e.getMessage());
            throw e;
        }
        return numCodigoRuta;
    }

    private Long guardaTbNotaDeTbNotaSaneado(Session sesion, TbReciboFacturacion tbReciboFacturacion, TbNota tbNota) throws RuntimeException {
        Long numCodigoRuta = 0l;
        try {
            TbNota tbNotaGuardar = new TbNota();
            Date now = Calendar.getInstance().getTime();
            Long num_inscripcion = tbNota.getNumInscripcion();//tbReciboFacturacion.getTbSuministro();
            tbNotaGuardar.setNotaSerie(tbNota.getNotaSerie());
            String codigoNotaSiguiente = getSiguienteCodNota(sesion,tbNotaGuardar);
            tbNotaGuardar.setNotaCodigo(codigoNotaSiguiente);
            tbNotaGuardar.setNotaVerificacion(tbNota.getNotaVerificacion());
            tbNotaGuardar.setIdEstadoNotaT((short) Parametro.IdEstadoPagoN_PENDIENTE.getInt());
            tbNotaGuardar.setFechaEmision(now);
            tbNotaGuardar.setFechaVencimiento(now);
            tbNotaGuardar.setFechaCancelado(null);
            tbNotaGuardar.setFechaRegistroPago(null);
            tbNotaGuardar.setMontoPendiente(tbNota.getMontoPendiente());
            tbNotaGuardar.setIgvCalculado(tbNota.getIgvCalculado());
            tbNotaGuardar.setIgvUtilizado(tbNota.getIgvUtilizado());
            tbNotaGuardar.setTotalNota(tbNota.getTotalNota());
            tbNotaGuardar.setTotalPagoUsuario(BigDecimal.ZERO);
            tbNotaGuardar.setRedondeo(BigDecimal.valueOf(Math.abs(tbNota.getRedondeo().longValue())));
            tbNotaGuardar.setMensajeBasico(tbNota.getMensajeBasico());
            tbNotaGuardar.setMensajeAviso(tbNota.getMensajeAviso());
            tbNotaGuardar.setMensajeEspecial(tbNota.getMensajeEspecial());
            tbNotaGuardar.setMensajeDirigido(tbNota.getMensajeDirigido());
            tbNotaGuardar.setIdCliente(tbNota.getIdCliente());
            tbNotaGuardar.setNombreCompletoCliente(tbNota.getNombreCompletoCliente());
            tbNotaGuardar.setIdTipoDocumentoT(tbNota.getIdTipoDocumentoT());
            tbNotaGuardar.setTbReciboFacturacion(tbReciboFacturacion);
            tbNotaGuardar.setIdUsuarioGeneracion(servicioUsuario.getDniUsuario());
            tbNotaGuardar.setNumInscripcion(num_inscripcion);
            tbNotaGuardar.setIdTipoNota((short) Parametro.IdTipoNotaT_CREDITO.getInt());
            tbNotaGuardar.setIdDistrito(tbNota.getIdDistrito());
            tbNotaGuardar.setIdDistritoCancelado(null);
            tbNotaGuardar.setIdProvincia(tbNota.getIdProvincia());
            tbNotaGuardar.setIdProvinciaCancelado(null);
            tbNotaGuardar.setDireccionCompleta(tbNota.getDireccionCompleta());
            tbNotaGuardar.setIdCiclo(tbNota.getIdCiclo());
            tbNotaGuardar.setNumSolicitud(-1l);
            tbNotaGuardar.setFlagJudicial(false);
            tbNotaGuardar.setFlagEnConvenio(false);
            tbNotaGuardar.setFlagSaneado(false);
            sesion.saveOrUpdate(tbNotaGuardar);
            sesion.flush();
            numCodigoRuta = tbNotaGuardar.getIdCorrTbNota();
            List<TbNotaDetalleCargos> cargosNotas = (List<TbNotaDetalleCargos>) tbNota.getTbNotaDetalleCargosCollection();

            for (TbNotaDetalleCargos tbNotasDetallesCargos : cargosNotas) {
                TbNotaDetalleCargos tbNotaDetalleCargos = new TbNotaDetalleCargos();
                tbNotaDetalleCargos.setTbNota(tbNotaGuardar);
                tbNotaDetalleCargos.setConceptoCargo(tbNotasDetallesCargos.getConceptoCargo());
                tbNotaDetalleCargos.setMontoCargado(tbNotasDetallesCargos.getMontoCargado());
                tbNotaDetalleCargos.setMontoOriginal(tbNotasDetallesCargos.getMontoCargado());
                tbNotaDetalleCargos.setImponible(tbNotasDetallesCargos.getImponible());
                tbNotaDetalleCargos.setNumCuota(tbNotasDetallesCargos.getNumCuota());
                tbNotaDetalleCargos.setTotalCuotas(tbNotasDetallesCargos.getTotalCuotas());
                tbNotaDetalleCargos.setTbConceptos(tbNotasDetallesCargos.getTbConceptos());
                sesion.saveOrUpdate(tbNotaDetalleCargos);
                sesion.flush();
            }

        } catch (RuntimeException e) {
            verlog.warn("SanearCliente-------->" + e.getMessage());
            throw e;
        }
        return numCodigoRuta;
    }

    public String getSiguienteCodNota(Session s, TbNota tbNotaGenerar) throws HibernateException {
        String siguiente = "1";
        try {
            Query query = s.createQuery("FROM TbNota o WHERE o.notaSerie = ? ORDER BY o.notaCodigo DESC")
                    .setString(0, tbNotaGenerar.getNotaSerie())
                    .setMaxResults(1);
            if (query.uniqueResult() != null) {
                TbNota tbNota = (TbNota) query.uniqueResult();
                if (tbNota != null) {
                    long reccolCodigo = Long.parseLong(tbNota.getNotaCodigo());
                    reccolCodigo = reccolCodigo + 1;
                    siguiente = "" + reccolCodigo;
                }
            }
        } catch (HibernateException ex) {
            throw ex;
        } finally {
            String siguienteReccolCodigo = "00000000" + siguiente;
            siguiente = siguienteReccolCodigo.substring(siguienteReccolCodigo.length() - 8);
            return siguiente;
        }
    }

    @Override
    public boolean buscarTbPredioDeudasPendientesSanearCliente(Session sesion, Long numInscripcion) throws RuntimeException {
        boolean clienteSaneado = false;
        Query query = sesion.createQuery("FROM TbPredioDeudasPendientes t WHERE t.numInscripcion=?").setLong(0, numInscripcion);
        if (query.uniqueResult() != null) {
            clienteSaneado = true;
        }
        return clienteSaneado;

    }

    @Override
    public List<TbReciboFacturacion> buscarRecibosFacturacionPorEstado(Session s, long numInscripcion, Parametro... estadoRecibo) {
        List<TbReciboFacturacion> list = null;
        Criteria criteria = s.createCriteria(TbReciboFacturacion.class);
        criteria.add(Expression.eq("tbSuministro.numInscripcion", numInscripcion));
        if (estadoRecibo.length > 0) {
            Disjunction disjunction = Restrictions.disjunction();
            for (Parametro estado : estadoRecibo) {
                disjunction.add(Expression.eq("idEstadoReciboT", Short.valueOf(estado.getVal())));
            }
            criteria.add(disjunction);
        }
        list = criteria.list();
        return list;
    }

    @Override
    public void registrarAccionRecaudacionDiaria(Session s, TbRecaudacionDiaria recaudacionDiaria) throws RuntimeException {
        s.save(recaudacionDiaria);
    }

    public List<TbConvenioRecibosCargos> buscarTbConvenioRecibosCargosXIdCorrConvDoc(Session s, Long idCorrConvenioDocumentos) throws RuntimeException {
        return tbConvenioRecibosCargosFacadeLocal.buscarTbConvenioRecibosCargosXIdCorrConvDoc(s, idCorrConvenioDocumentos);
    }

    public List<TbConvenioRecibosCargos> buscarTbConvenioRecibosCargosXIdCorrConvDocXPrioridad(Session s, TbConvenioRecibos tcr) throws Exception {
        return tbConvenioRecibosCargosFacadeLocal.buscarTbConvenioRecibosCargosXIdCorrConvDocXPrioridad(s, tcr);
    }

    @Override
    public TbPredioDeudasPendientesRecibos getPredioDeudasPendientesRecibosXIdCorrRecFac(Session s, Long idCorrRecfac) throws RuntimeException {
        return tbPredioDeudasPendientesRecibosFacadeLocal.getPredioDeudasPendientesRecibosXIdCorrRecFac(s, idCorrRecfac);
    }

    @Override
    public List<TbReciboColateral> buscarReciboColateral(Session s, Long numInscripcion) throws Exception {
        List<TbReciboColateral> lista;
        lista = s.getNamedQuery("TbReciboColateral.findByNumInscripcion").setLong("numInscripcion", numInscripcion).list();
        return lista;
    }

    @Override
    public boolean isCajeroCerradoFecha(Session s, String dni_usuario, Date fecha) throws RuntimeException {
        boolean boo = false;
        TbCierreCajero cierreCajero;
        //PARA CONTEMPLAR CASO EN QUE RECAUDADOR PUEDE COBRAR EN MAS DE UNA OFICINA POR DÍA
        //cierreCajero = (TbCierreCajero) s.createQuery("from TbCierreCajero as o where o.dniRecaudador=? order by o.idCorrCierreOperador desc ").setString(0, dni_usuario).setMaxResults(1).uniqueResult();
        //cierreCajero = (TbCierreCajero) s.createQuery("from TbCierreCajero as o where o.dniRecaudador = ? and o.idCorrOficinaRecaudacion in (select tbOficinaRecaudacion.idCorrOficinaRecaudacion from TbRecaudador as r where tbRecaudadorPK.dniRecaudador = ?) order by o.idCorrCierreOperador desc ").setString(0, dni_usuario).setString(1, dni_usuario).setMaxResults(1).uniqueResult();       
        cierreCajero = (TbCierreCajero) s.createQuery("from TbCierreCajero as o where o.dniRecaudador = ? and o.idCorrOficinaRecaudacion in (select tbOficinaRecaudacion.idCorrOficinaRecaudacion from TbRecaudador as r where tbRecaudadorPK.dniRecaudador = ?) and o.fecha=? order by o.idCorrCierreOperador desc ").setString(0, dni_usuario).setString(1, dni_usuario).setDate(2, fecha).setMaxResults(1).uniqueResult();       

        if (cierreCajero != null) {
            String fechaParametro = new Fecha(fecha).getFecha();
            String fechaCierre = new Fecha(cierreCajero.getFecha()).getFecha();
            if (fechaParametro.equals(fechaCierre)) {
                boo = true;
            }
        }
        return boo;
    }

    @Override
    public boolean isOficinaCerrada(Session s, int oficina, Date fecha) throws RuntimeException {
        boolean boo = false;
        TbCierreDiarioOficinaRecaudacion tbCierreDiarioOficinaRecaudacion;
        tbCierreDiarioOficinaRecaudacion = (TbCierreDiarioOficinaRecaudacion) s.createQuery("from TbCierreDiarioOficinaRecaudacion as o where o.tbOficinaRecaudacion.idCorrOficinaRecaudacion=? and fecha=?").setInteger(0, oficina).setDate(1, fecha).setMaxResults(1).uniqueResult();
        if (tbCierreDiarioOficinaRecaudacion != null) {
            boo = true;
        }

        return boo;
    }

    @Override
    public TO_ReciboPagado generarNotaCobranzaPrincipal(Session s, TbNotaCobranza tbNotaCobranza, TbCuentaCorrienteDetalle tbCuentaCorrienteDetalle, TbRecaudacionDiaria tbRecaudacionDiaria, Long numAsiento) throws Exception {
        TO_ReciboPagado toReciboPagado;
        verlog.debug("GUARDANDO NOTA DE COBRANZA");
        s.save(tbNotaCobranza);
        s.flush();
        verlog.debug("GUARDANDO LA RECAUDACION DIARIA");
        if (tbRecaudacionDiaria != null) {
            s.save(tbRecaudacionDiaria);
        }
        s.flush();
        verlog.debug("GUARDANDO MOVIMIENTO EN LA CUENTA CORRIENTE");
        if (tbCuentaCorrienteDetalle != null) {
            s.save(tbCuentaCorrienteDetalle);
        }
        s.flush();
        verlog.debug("REGISTRAR LOS ASIENTOS CONTABLES");
        if (tbRecaudacionDiaria != null) {
            TbOficinaRecaudacion tbOficinaRecaudacion = (TbOficinaRecaudacion) s.getNamedQuery("TbOficinaRecaudacion.findByIdCorrOficinaRecaudacion").setLong("idCorrOficinaRecaudacion", tbRecaudacionDiaria.getIdCorrOficinaRecaudacion()).uniqueResult();
            Parametro tipoOrigenNotaCobranza = Parametro.getTipoOrigenNotaCobranza(tbNotaCobranza.getIdTipoOrigenNotaCobranzaT());
            switch (tipoOrigenNotaCobranza) {
                case IdTipoOrigenNotaCobranza_PAGO_DOBLE:
                    registrarGeneracionNotaCobranzaPagoDobleAsientoContable(s, tbNotaCobranza, tbOficinaRecaudacion.getIdProvincia(), tbOficinaRecaudacion.getIdDistrito(), tbRecaudacionDiaria.getIdCorrTicket());
                    break;
                case IdTipoOrigenNotaCobranza_PAGO_ANTICIPO:
                    registrarGeneracionNotaCobranzaAnticipoAsientoContable(s, tbNotaCobranza, tbOficinaRecaudacion.getIdProvincia(), tbOficinaRecaudacion.getIdDistrito(), tbRecaudacionDiaria.getIdCorrTicket(), numAsiento);
                    break;
                case IdTipoOrigenNotaCobranza_PAGO_A_CUENTA:
                    registrarGeneracionNotaCobranzaPagoACuentaAsientoContable(s, tbNotaCobranza, tbOficinaRecaudacion.getIdProvincia(), tbOficinaRecaudacion.getIdDistrito(), tbRecaudacionDiaria.getIdCorrTicket());
                    break;
            }
            s.flush();
        }

        toReciboPagado = new TO_ReciboPagado();
        if (tbRecaudacionDiaria != null) {
            toReciboPagado.setIdCorrTicket(tbRecaudacionDiaria.getIdCorrTicket());
        }
        toReciboPagado.setNumReciboPagado(tbNotaCobranza.getNcobSerie() + "-" + tbNotaCobranza.getNcobCodigo() + "-" + tbNotaCobranza.getNcobVerificacion());
        return toReciboPagado;
    }

    @Override
    public void validarMontoPagoConCheque(Session s, PagoRecibo pagoRecibo) throws Exception {
        try {
            Parametro tipoPagoT = Parametro.getTipoPagoRecibo(String.valueOf(pagoRecibo.getIdTipoPagoT()));
            Parametro idTipoChtT = null;
            if(tipoPagoT == null){
                throw new ExceptionRecaudacion("TIPO DE PAGO NO ENCONTRADO");
            }
            switch (tipoPagoT) {
                case idTipoPagoRecibo_CHEQUE:
                    idTipoChtT = Parametro.idTipoChequeTransferenciaT_CHEQUE;
                    break;
                case idTipoPagoRecibo_TRANSFERENCIA_ELECTRONICA:
                    idTipoChtT = Parametro.idTipoChequeTransferenciaT_TRANSFERENCIA;
                    break;
            }
            if (idTipoChtT != null) {
                validarDisponibilidadDeCheque(s, pagoRecibo.getCodCheque(), pagoRecibo.getTotalAPagar(), pagoRecibo, idTipoChtT);
            }
        } catch (Exception e) {
            verlog.error("", e);
            throw e;
        }
    }

    private void validarDisponibilidadDeCheque(Session s, String codigoCheque, BigDecimal totalPagar, PagoRecibo pagoRecibo, Parametro idTipoChtT) {
        TbCheque cheque = tbChequeFacadeLocal.buscarXCodChequeGenAndTCheque(s, codigoCheque, idTipoChtT.getVal());
        BigDecimal montoDisponible;
        if (cheque != null) {
            if (Parametro.IdEstadoCheque_ACTIVO.getShort() == cheque.getIdEstadoChequeT()) {
                montoDisponible = cheque.getMonto().subtract(getMontoRecaudadoDeCheque(s, cheque));
                if (montoDisponible.compareTo(totalPagar) == -1) {
                    throw new ExceptionRecaudacion("EL MONTO RECAUDADADO ES MAYOR AL MONTO DISPONIBLE EN " + idTipoChtT.getDescripcion() + " - "
                            + cheque.getCodigoGenerado() + ". MONTO DISPONIBLE " + montoDisponible);
                } else {
                    pagoRecibo.setTbCheque(cheque);
                }
            } else {
                throw new ExceptionRecaudacion(idTipoChtT.getDescripcion() + " " + codigoCheque + " SE ENCUENTRA ANULADO");
            }
        } else {
            throw new ExceptionRecaudacion("NO EST&Aacute; REGISTRADO " + idTipoChtT.getDescripcion() + " CON C&Oacute;DIGO GENERADO " + codigoCheque);
        }
    }

    @Override
    public BigDecimal getMontoRecaudadoDeCheque(Session s, TbCheque cheque) {
        BigDecimal montoRD;
        BigDecimal montoPM;
        Object objRD = s.createCriteria(TbRecaudacionDiaria.class)
                .add(Restrictions.eq("tbCheque", cheque)).setProjection(Projections.sum("montoRecaudado")).uniqueResult();
        Object objPM = s.createCriteria(TbRecaudacionDiariaSustento.class)
                .add(Restrictions.eq("tbCheque", cheque)).setProjection(Projections.sum("montoUtilizado")).uniqueResult();
        montoRD = objRD == null ? BigDecimal.ZERO : new BigDecimal(objRD.toString());
        montoPM = objPM == null ? BigDecimal.ZERO : new BigDecimal(objPM.toString());
        return montoRD.add(montoPM);
    }

    @Override
    public void registrarDetallesPagoMixto(Session s, PagoRecibo pagoRecibo, Long idCorrTicket) throws Exception {
        List<RecaudacionDiariaSustento> detalles = pagoRecibo.getListaDetallesRecaudacion();
        TbRecaudacionDiariaSustento rds;
        Parametro tipoPago;
        Parametro idTipoChtT;
        BigDecimal totalPagoMixto = BigDecimal.ZERO;
        if (Parametro.idTipoPagoRecibo_PAGO_MIXTO.getInt() == pagoRecibo.getIdTipoPagoT()) {
            if (detalles != null && !detalles.isEmpty()) {
                s.flush();
                for (RecaudacionDiariaSustento det : detalles) {
                    tipoPago = Parametro.getTipoPagoRecibo(String.valueOf(det.getIdTipoPago()));
                    rds = new TbRecaudacionDiariaSustento();
                    rds.setTbTipoPagoRecibo(new TbTipoPagoRecibo(det.getIdTipoPago()));
                    rds.setMontoUtilizado(det.getMonto());
                    switch (tipoPago) {
                        case idTipoPagoRecibo_CHEQUE:
                            idTipoChtT = Parametro.idTipoChequeTransferenciaT_CHEQUE;
                            validarDisponibilidadDeCheque(s, det.getDetalle(), det.getMonto(), pagoRecibo, idTipoChtT);
                            rds.setTbCheque(pagoRecibo.getTbCheque());
                            break;
                        case idTipoPagoRecibo_TRANSFERENCIA_ELECTRONICA:
                            idTipoChtT = Parametro.idTipoChequeTransferenciaT_TRANSFERENCIA;
                            validarDisponibilidadDeCheque(s, det.getDetalle(), det.getMonto(), pagoRecibo, idTipoChtT);
                            rds.setTbCheque(pagoRecibo.getTbCheque());
                            break;
                        case idTipoPagoRecibo_TARJETA_VISA:
                        case idTipoPagoRecibo_TARJETA_MASTERCARD:
                            rds.setNumeroOperacionPos(Long.valueOf(det.getDetalle()));
                            break;
                    }
                    rds.setTbRecaudacionDiaria(new TbRecaudacionDiaria(idCorrTicket));
                    totalPagoMixto = totalPagoMixto.add(rds.getMontoUtilizado());
                    s.save(rds);
                }
                if (pagoRecibo.getTotalAPagar().compareTo(totalPagoMixto) != 0) {
                    throw new ExceptionRecaudacion("EL TOTAL DE LOS DETALLES DEL PAGO MIXTO DEBE SER IGUAL AL TOTAL DE LA TRANSACCI&Oacute;N");
                }
            } else {
                throw new ExceptionRecaudacion("NO HA INDICADO LOS DETALLES DEL PAGO MIXTO. POR FAVOR DEBE INDICARLOS PARA REALIZAR LA TRANSACCI&Oacute;N");
            }
        }
    }

    @Override
    public DatosTicketPago getDatosTicketPagoCorregir(Session s, Long idCorrTicket) throws Exception {
        DatosTicketPago ticket;
        ticket = (DatosTicketPago) s.getNamedQuery("DatosTicketPago.getDatosTicketPagoCorregir")
                .setLong("v_id_corr_ticket", idCorrTicket).uniqueResult();
        return ticket;
    }

    @Override
    public void crearTablaArchivoBanco(Session s, String nombreTabla, int anio, int mes) throws Exception {
        String query = "create table %s AS (select * from sp_rec_obtenerregistrosarchivobanco(%d, %d));";
        query = String.format(query, nombreTabla, anio, mes);
        s.createSQLQuery(query).executeUpdate();
        s.clear();
    }

    @Override
    public CabeceraArchivoBanco getDatosCabeceraArchivoBanco(Session s, String nombreTabla) throws Exception {
        CabeceraArchivoBanco head;
        try {
           verlog.info("Obteniendo datos cabecera ------------> ");
            String query = "select count(*) \"cantRegistros\", sum(total_deuda) \"totalPlanilla\" from %s";
            query = String.format(query, nombreTabla);
            head = (CabeceraArchivoBanco) s.createSQLQuery(query)
                    .addScalar("cantRegistros", StandardBasicTypes.LONG).addScalar("totalPlanilla", StandardBasicTypes.BIG_DECIMAL)
                    .setResultTransformer(Transformers.aliasToBean(CabeceraArchivoBanco.class)).uniqueResult();
        } catch (Exception e) {
            e.printStackTrace();
            throw e;
        }
        return head;
    }

    @Override
    public List<RegistroBanco> obtenerRegistrosArchivoBanco(Session s) throws Exception {
        List<RegistroBanco> lista = s.getNamedQuery("RegistroBanco.getRegistrosBanco").list();
        return lista;
    }

    @Override
    public List<RegistroBanco> obtenerRegistrosArchivoBancoPaginado(Session s, long offset, int limit) throws Exception {
        List<RegistroBanco> lista = s.getNamedQuery("RegistroBanco.getRegistrosBancoPaginado").setLong(0, offset).setInteger(1, limit).list();
        return lista;
    }

    @Override
    public void eliminarTablaArchivoBanco(Session s, String nombreTabla) throws Exception {
        String query = "drop table if exists %s";
        query = String.format(query, nombreTabla);
        verlog.info("---------> " + query);
        s.createSQLQuery(query).executeUpdate();
        s.clear();
    }

    @Override
    public TbNotaCobranza buscarNotaCobranza(Session s, String serie, String codigo, String verificacion) throws RuntimeException {
        return tbNotaCobranzaFacadeLocal.buscarNotaCobranza(s, serie, codigo, verificacion);
    }
    
    @Override
    public List<Long> getIdsNotasPagoConvenioAnular(Session s, int idProv, List<Integer> idsDist, Date fechaCierre) throws Exception {
        List<Long> idsNotasPago;
        int estadoReciboNota = Parametro.IdEstadoPagoN_PENDIENTE.getInt();
        int tipoNotaPago = Parametro.IdTipoNotaT_PAGO.getInt();
        idsNotasPago = s.createSQLQuery("select distinct n.id_corr_tb_nota from (select id_corr_tb_nota from tb_nota where id_provincia=:idProvincia and id_distrito in(:idsDistritos) and id_estado_nota_t=:idEstadoNotaT and id_tipo_nota=:idTipoNota and fecha_vencimiento<= :fechaVencimiento) n inner join tb_nota_detalle_cargos nd using(id_corr_tb_nota) where nd.id_corr_convenios notnull").addScalar("id_corr_tb_nota", StandardBasicTypes.LONG).setInteger("idProvincia", idProv).setParameterList("idsDistritos", idsDist).setLong("idEstadoNotaT", estadoReciboNota).setLong("idTipoNota", tipoNotaPago).setDate("fechaVencimiento", fechaCierre).list();
        return idsNotasPago;
    }
    
    @Override
    public List<TbReciboColateral> getColateralesPendientesAnular(Session s, int idProv, List<Integer> idsDist, Date fechaUltCierre, Date fechaCierre) throws Exception {
        List<TbReciboColateral> colaterales;
        int estadoRecibo = Parametro.IdEstadoPagoRF_PENDIENTE.getInt();
        colaterales = s.createQuery("from TbReciboColateral as o where o.idProvincia=:idProvincia and o.idDistrito in(:idsDistritos) and o.idEstadoReciboT=:idEstadoReciboT and (o.fechaVencimiento BETWEEN :fecUltCierre AND :fecCierre)").setInteger("idProvincia", idProv).setParameterList("idsDistritos", idsDist).setLong("idEstadoReciboT", estadoRecibo).setDate("fecUltCierre", fechaUltCierre).setDate("fecCierre", fechaCierre).list();
        return colaterales;
    }
    
    @Override
    public List<SuministroSaldoFavor> obtenerSuministrosSaldoAFavor(Session s, int idProv, int idDist) throws Exception {
        return s.getNamedQuery("SuministroSaldoFavor.getSuministrosSaldoAFavor").setInteger(0, idProv).setInteger(1, idDist).list();
    }
    
    @Override
    public SuministroSaldoFavor obtenerSuministrosSaldoAFavorPorSuministro(Session s, Long numSuministro) throws Exception {
        return (SuministroSaldoFavor)s.getNamedQuery("SuministroSaldoFavor.getSuministrosSaldoAFavorPorSuministro").setLong(0, numSuministro).uniqueResult();
    }
    
    @Override
    public void pagarComprobanteElectronico(Session s, TbComprobantePago tbComprobante, Parametro tipoComprobante, TbComprobantePago tbComprobanteAfecto, TbRecaudacionDiaria tbRecaudacionDiaria, Long numeroAsiento, Fecha now) throws RuntimeException, Exception {
        s.update(tbComprobante);
        verlog.debug("UPDATE COMPR ELECTR : " + tbComprobante);
        s.save(tbRecaudacionDiaria);
        verlog.debug("SAVE RECAUDACION DIARIA: " + tbRecaudacionDiaria);
        registrarPagoComprobanteCuentaCorriente(s, tbComprobante, tipoComprobante, tbComprobanteAfecto, tbRecaudacionDiaria, now);
        registrarAsientoContablePagoComprobanteElectronico(s, tbComprobante, tipoComprobante, tbComprobanteAfecto, numeroAsiento);        
    }
    
    @Override
    public void aplicarComprobanteElectronico(Session s, TbComprobantePago tbComprobante, Parametro tipoComprobante, TbComprobantePago tbComprobanteAfecto, TbRecaudacionDiaria tbRecaudacionDiaria, Long numeroAsiento, Fecha now) throws RuntimeException, Exception {
        s.update(tbComprobante);
        verlog.debug("UPDATE COMPR ELECTR : " + tbComprobante);
        s.save(tbRecaudacionDiaria);
        verlog.debug("SAVE RECAUDACION DIARIA: " + tbRecaudacionDiaria);
        registrarPagoComprobanteCuentaCorriente(s, tbComprobante, tipoComprobante, tbComprobanteAfecto, tbRecaudacionDiaria, now);
        registrarAsientoContableAplicacionComprobanteElectronico(s, tbComprobante, tipoComprobante, tbComprobanteAfecto, numeroAsiento);        
    }
    
    public void registrarPagoComprobanteCuentaCorriente(Session s, TbComprobantePago tbComprobante, Parametro tipoComprobante, TbComprobantePago tbComprobanteAfecto, TbRecaudacionDiaria recaudacionDiaria, Fecha now) throws RuntimeException, Exception {
        Long numInscripcion = tbComprobante.getNumInscripcion();
        if (numInscripcion != null) {
            BigDecimal montoAbono = BigDecimal.ZERO, montoCargo = BigDecimal.ZERO;
            int idConceptoCtaCte = -1;
            BigDecimal montoSaldoCtaCte = tbSuministroFacadeLocal.getSaldoSuministroCtaCte(s, numInscripcion);
            TbCuentaCorrienteDetalle ccd = new TbCuentaCorrienteDetalle();
            Date now2 = Calendar.getInstance().getTime();
            ccd.setFecha(now2);
            ccd.setHora(now2);
            ccd.setTbCuentaCorriente(new TbCuentaCorriente(numInscripcion));
            ccd.setTbComprobantePago(tbComprobante);            
            switch(tipoComprobante) {
                case idTipoComprobanteFE_FACTURA:
                    idConceptoCtaCte = Parametro.IdConceptoCTACTE_PAGO_FACTURA_ELECTRONICA.getInt();
                    montoCargo = BigDecimal.ZERO;
                    montoAbono = tbComprobante.getTotalPendiente();
                    break;
                case idTipoComprobanteFE_BOLETA_VENTA:
                    idConceptoCtaCte = Parametro.IdConceptoCTACTE_PAGO_BV_ELECTRONICA.getInt();
                    montoCargo = BigDecimal.ZERO;
                    montoAbono = tbComprobante.getTotalPendiente();
                    break;
                case idTipoComprobanteFE_NOTA_CREDITO:
                    if (Parametro.idTipoComprobanteFE_FACTURA.compare(tbComprobanteAfecto.getIdTipoComprobanteT())){
                        idConceptoCtaCte = Parametro.IdConceptoCTACTE_APLICACION_REBAJA_FACTURA_ELECTRONICA.getInt();
                    } else if (Parametro.idTipoComprobanteFE_BOLETA_VENTA.compare(tbComprobanteAfecto.getIdTipoComprobanteT())){
                        idConceptoCtaCte = Parametro.IdConceptoCTACTE_APLICACION_REBAJA_BV_ELECTRONICA.getInt();
                    }
                    montoCargo = tbComprobante.getTotalPendiente();
                    montoAbono = BigDecimal.ZERO;
                    break;
                case idTipoComprobanteFE_NOTA_DEBITO:
                    if (Parametro.idTipoComprobanteFE_FACTURA.compare(tbComprobanteAfecto.getIdTipoComprobanteT())){
                        idConceptoCtaCte = Parametro.IdConceptoCTACTE_PAGO_INCREMENTO_FACTURA_ELECTRONICA.getInt();
                    } else if (Parametro.idTipoComprobanteFE_BOLETA_VENTA.compare(tbComprobanteAfecto.getIdTipoComprobanteT())){
                        idConceptoCtaCte = Parametro.IdConceptoCTACTE_PAGO_INCREMENTO_BV_ELECTRONICA.getInt();
                    }
                    montoCargo = tbComprobante.getTotalPendiente();
                    montoAbono = BigDecimal.ZERO;
                    break;
            }
            ccd.setIdCorrConceptoCuentaCorriente(idConceptoCtaCte);
            ccd.setMontoCargo(montoCargo);
            ccd.setMontoAbono(montoAbono);
            ccd.setMontoSaldo(montoSaldoCtaCte.subtract(montoAbono).add(montoCargo));            
            ccd.setIdCorrTicket(recaudacionDiaria.getIdCorrTicket());
            s.save(ccd);
            s.flush();
        }
    }
    
    @Override
    public BigDecimal obtenerDeudaTotalSuministroParaPago(Session s, Long numSuministro) throws Exception{
        BigDecimal deudaTotalSuministroParaPago = null;
        String query = "select * from sp_rec_obtener_total_deuda_suministro_visanet(?)";        
        Object resultado = s.createSQLQuery(query).setLong(0, numSuministro).uniqueResult();
        if(resultado != null) deudaTotalSuministroParaPago = new BigDecimal(resultado.toString());       
        return deudaTotalSuministroParaPago;
    }
    private void registrarAsientoContablePagoComprobanteElectronico(Session s, TbComprobantePago tbComprobante, Parametro tipoComprobante, TbComprobantePago tbComprobanteAfecto, Long numeroAsiento) throws RuntimeException {        
        int idTipoDocSustento = -1, anioOrigen = -1, mesOrigen = -1;
        String docuSerieOri = null, docuNumeroOri = null, docuVerificacionOri = null, tipoReciboOrigen = null;
        boolean isNotaCreditoElectronica = Boolean.FALSE;
        if (numeroAsiento == null) numeroAsiento = administrarAsientosContabilidadDAO.insertarNumeroAsientoContable(s);        
        switch(tipoComprobante) {
            case idTipoComprobanteFE_FACTURA:
                idTipoDocSustento = Parametro.idTipoDocumentoSustentoFELEC_ASIENTOS_CONTABLES.getInt();
                anioOrigen = tbComprobante.getAnioFacturacion();
                mesOrigen = tbComprobante.getMesFacturacion();
                break;
            case idTipoComprobanteFE_BOLETA_VENTA:
                idTipoDocSustento = Parametro.idTipoDocumentoSustentoBVELEC_ASIENTOS_CONTABLES.getInt();
                anioOrigen = tbComprobante.getAnioFacturacion();
                mesOrigen = tbComprobante.getMesFacturacion();
                break;
            case idTipoComprobanteFE_NOTA_CREDITO:
                isNotaCreditoElectronica = Boolean.TRUE;
                idTipoDocSustento = Parametro.idTipoDocumentoSustentoNCELEC_ASIENTOS_CONTABLES.getInt();
                docuSerieOri = tbComprobanteAfecto.getReccolSerie();
                docuNumeroOri = tbComprobanteAfecto.getReccolCodigo();
                docuVerificacionOri = tbComprobanteAfecto.getReccolVerificacion();
                anioOrigen = tbComprobanteAfecto.getAnioFacturacion();
                mesOrigen = tbComprobanteAfecto.getMesFacturacion();
                tipoReciboOrigen = Parametro.idTipoComprobanteFE_FACTURA.compare(tbComprobanteAfecto.getIdTipoComprobanteT())?Parametro.IdTipoReciboT_FACTURA_ELECTRONICA.getVal():null;
                break;
            case idTipoComprobanteFE_NOTA_DEBITO:
                idTipoDocSustento = Parametro.idTipoDocumentoSustentoNDELEC_ASIENTOS_CONTABLES.getInt();
                if(tbComprobanteAfecto != null){
                    docuSerieOri = tbComprobanteAfecto.getReccolSerie();
                    docuNumeroOri = tbComprobanteAfecto.getReccolCodigo();
                    docuVerificacionOri = tbComprobanteAfecto.getReccolVerificacion();
                    anioOrigen = tbComprobanteAfecto.getAnioFacturacion();
                    mesOrigen = tbComprobanteAfecto.getMesFacturacion();
                    tipoReciboOrigen = Parametro.idTipoComprobanteFE_FACTURA.compare(tbComprobanteAfecto.getIdTipoComprobanteT())?Parametro.IdTipoReciboT_FACTURA_ELECTRONICA.getVal():null;
                }
                break;
        }
        List<TbComprobantePagoDetalle> detalles = new ArrayList<TbComprobantePagoDetalle>(tbComprobante.getTbComprobantePagoDetalleCollection());
        boolean esConceptoConCuentaContableDieciSeis = Boolean.FALSE;
        for (TbComprobantePagoDetalle det : detalles) {
            TbConceptos tbConcepto = tbConceptosFacadeLocal.find(s, det.getIdConcepto());
            if (tbConcepto != null) {
                verlog.info("ASIENTO " + tbConcepto.getIdConcepto() + " " + tipoComprobante.getDescripcion() + " ");
                esConceptoConCuentaContableDieciSeis = esConceptoConCuentaContableDieciSeis(s, tbConcepto.getIdConcepto(), Parametro.idMomento_COBRANZA_ASIENTOS_CONTABLES.getInt());
                if(!isNotaCreditoElectronica){
                    administrarAsientosContabilidadDAO.guardarAsientoContable(s, tbConcepto.getIdConcepto(), 1, idTipoDocSustento, 
                        tbComprobante.getAnioFacturacion(), tbComprobante.getMesFacturacion(), tbComprobante.getReccolSerie(), tbComprobante.getReccolCodigo(), tbComprobante.getReccolVerificacion(), 
                        Parametro.idMomento_COBRANZA_ASIENTOS_CONTABLES.getInt(), det.getMontoTotal().abs(), tbComprobante.getIdProvinciaGeneracion(), tbComprobante.getIdDistritoGeneracion(), 
                        tbComprobante.getNumInscripcion(), docuSerieOri, docuNumeroOri, docuVerificacionOri, tipoReciboOrigen, numeroAsiento, tbComprobante.getIdProvinciaCancelado(), 
                        tbComprobante.getIdDistritoCancelado(), anioOrigen, mesOrigen, null, null, null);
                }else{
                    administrarAsientosContabilidadDAO.guardarAsientoContableAplicacionNotaCreditoElectronica(s, tbConcepto.getIdConcepto(), 1, idTipoDocSustento, 
                        tbComprobante.getAnioFacturacion(), tbComprobante.getMesFacturacion(), tbComprobante.getReccolSerie(), tbComprobante.getReccolCodigo(), tbComprobante.getReccolVerificacion(), 
                        Parametro.idMomento_COBRANZA_ASIENTOS_CONTABLES.getInt(), det.getMontoTotal().abs(), tbComprobante.getIdProvinciaGeneracion(), tbComprobante.getIdDistritoGeneracion(), 
                        tbComprobante.getNumInscripcion(), docuSerieOri, docuNumeroOri, docuVerificacionOri, tipoReciboOrigen, numeroAsiento, tbComprobante.getIdProvinciaCancelado(), 
                        tbComprobante.getIdDistritoCancelado(), anioOrigen, mesOrigen, null, null);
                }
            }            
        }
        if(esConceptoConCuentaContableDieciSeis){
            if(!isNotaCreditoElectronica){
                // Insertando igv
                administrarAsientosContabilidadDAO.guardarAsientoContable(s, Parametro.IdConcepto_IGV.getInt(), 1, idTipoDocSustento, tbComprobante.getAnioFacturacion(), tbComprobante.getMesFacturacion(), 
                        tbComprobante.getReccolSerie(), tbComprobante.getReccolCodigo(), tbComprobante.getReccolVerificacion(), Parametro.idMomento_COBRANZA_ASIENTOS_CONTABLES.getInt(), tbComprobante.getIgvCalculado(), 
                        tbComprobante.getIdProvinciaGeneracion(), tbComprobante.getIdDistritoGeneracion(), tbComprobante.getNumInscripcion(), docuSerieOri, docuNumeroOri, docuVerificacionOri, tipoReciboOrigen, numeroAsiento, 
                        tbComprobante.getIdProvinciaCancelado(), tbComprobante.getIdDistritoCancelado(), anioOrigen, mesOrigen, null,Parametro.numCuentaContableMomentoCobranza_IGV_CTA_DIECISEIS.getDescripcion(), null);
                // Insertando redondeo
                administrarAsientosContabilidadDAO.guardarAsientoContable(s, Parametro.IdConcepto_REDONDEO.getInt(), 1, idTipoDocSustento, tbComprobante.getAnioFacturacion(), tbComprobante.getMesFacturacion(), 
                        tbComprobante.getReccolSerie(), tbComprobante.getReccolCodigo(), tbComprobante.getReccolVerificacion(), Parametro.idMomento_COBRANZA_ASIENTOS_CONTABLES.getInt(), tbComprobante.getRedondeo().abs(), 
                        tbComprobante.getIdProvinciaGeneracion(), tbComprobante.getIdDistritoGeneracion(), tbComprobante.getNumInscripcion(), docuSerieOri, docuNumeroOri, docuVerificacionOri, tipoReciboOrigen, numeroAsiento, 
                        tbComprobante.getIdProvinciaCancelado(), tbComprobante.getIdDistritoCancelado(), anioOrigen, mesOrigen, null,Parametro.numCuentaContableMomentoCobranza_REDONDEO_CTA_DIECISEIS.getDescripcion(), null);
            }else{
                // Insertando igv
                administrarAsientosContabilidadDAO.guardarAsientoContableAplicacionNotaCreditoElectronica(s, Parametro.IdConcepto_IGV.getInt(), 1, idTipoDocSustento, tbComprobante.getAnioFacturacion(), tbComprobante.getMesFacturacion(), 
                        tbComprobante.getReccolSerie(), tbComprobante.getReccolCodigo(), tbComprobante.getReccolVerificacion(), Parametro.idMomento_COBRANZA_ASIENTOS_CONTABLES.getInt(), tbComprobante.getIgvCalculado(), 
                        tbComprobante.getIdProvinciaGeneracion(), tbComprobante.getIdDistritoGeneracion(), tbComprobante.getNumInscripcion(), docuSerieOri, docuNumeroOri, docuVerificacionOri, tipoReciboOrigen, numeroAsiento, 
                        tbComprobante.getIdProvinciaCancelado(), tbComprobante.getIdDistritoCancelado(), anioOrigen, mesOrigen, Parametro.numCuentaContableMomentoCobranza_IGV_CTA_DIECISEIS.getDescripcion(), null);
                // Insertando redondeo
                administrarAsientosContabilidadDAO.guardarAsientoContableAplicacionNotaCreditoElectronica(s, Parametro.IdConcepto_REDONDEO.getInt(), 1, idTipoDocSustento, tbComprobante.getAnioFacturacion(), tbComprobante.getMesFacturacion(), 
                        tbComprobante.getReccolSerie(), tbComprobante.getReccolCodigo(), tbComprobante.getReccolVerificacion(), Parametro.idMomento_COBRANZA_ASIENTOS_CONTABLES.getInt(), tbComprobante.getRedondeo().abs(), 
                        tbComprobante.getIdProvinciaGeneracion(), tbComprobante.getIdDistritoGeneracion(), tbComprobante.getNumInscripcion(), docuSerieOri, docuNumeroOri, docuVerificacionOri, tipoReciboOrigen, numeroAsiento, 
                        tbComprobante.getIdProvinciaCancelado(), tbComprobante.getIdDistritoCancelado(), anioOrigen, mesOrigen, Parametro.numCuentaContableMomentoCobranza_REDONDEO_CTA_DIECISEIS.getDescripcion(), null);
            }
        }else{
            if(!isNotaCreditoElectronica){
                // Insertando igv
                administrarAsientosContabilidadDAO.guardarAsientoContable(s, Parametro.IdConcepto_IGV.getInt(), 1, idTipoDocSustento, tbComprobante.getAnioFacturacion(), tbComprobante.getMesFacturacion(), 
                        tbComprobante.getReccolSerie(), tbComprobante.getReccolCodigo(), tbComprobante.getReccolVerificacion(), Parametro.idMomento_COBRANZA_ASIENTOS_CONTABLES.getInt(), tbComprobante.getIgvCalculado(), 
                        tbComprobante.getIdProvinciaGeneracion(), tbComprobante.getIdDistritoGeneracion(), tbComprobante.getNumInscripcion(), docuSerieOri, docuNumeroOri, docuVerificacionOri, tipoReciboOrigen, numeroAsiento, 
                        tbComprobante.getIdProvinciaCancelado(), tbComprobante.getIdDistritoCancelado(), anioOrigen, mesOrigen, null,Parametro.numCuentaContableMomentoCobranza_IGV_CTA_DOCE.getDescripcion(), null);
                // Insertando redondeo
                administrarAsientosContabilidadDAO.guardarAsientoContable(s, Parametro.IdConcepto_REDONDEO.getInt(), 1, idTipoDocSustento, tbComprobante.getAnioFacturacion(), tbComprobante.getMesFacturacion(), 
                        tbComprobante.getReccolSerie(), tbComprobante.getReccolCodigo(), tbComprobante.getReccolVerificacion(), Parametro.idMomento_COBRANZA_ASIENTOS_CONTABLES.getInt(), tbComprobante.getRedondeo().abs(), 
                        tbComprobante.getIdProvinciaGeneracion(), tbComprobante.getIdDistritoGeneracion(), tbComprobante.getNumInscripcion(), docuSerieOri, docuNumeroOri, docuVerificacionOri, tipoReciboOrigen, numeroAsiento, 
                        tbComprobante.getIdProvinciaCancelado(), tbComprobante.getIdDistritoCancelado(), anioOrigen, mesOrigen, null,Parametro.numCuentaContableMomentoCobranza_REDONDEO_CTA_DOCE.getDescripcion(), null);
            }else{
                // Insertando igv
                administrarAsientosContabilidadDAO.guardarAsientoContableAplicacionNotaCreditoElectronica(s, Parametro.IdConcepto_IGV.getInt(), 1, idTipoDocSustento, tbComprobante.getAnioFacturacion(), tbComprobante.getMesFacturacion(), 
                        tbComprobante.getReccolSerie(), tbComprobante.getReccolCodigo(), tbComprobante.getReccolVerificacion(), Parametro.idMomento_COBRANZA_ASIENTOS_CONTABLES.getInt(), tbComprobante.getIgvCalculado(), 
                        tbComprobante.getIdProvinciaGeneracion(), tbComprobante.getIdDistritoGeneracion(), tbComprobante.getNumInscripcion(), docuSerieOri, docuNumeroOri, docuVerificacionOri, tipoReciboOrigen, numeroAsiento, 
                        tbComprobante.getIdProvinciaCancelado(), tbComprobante.getIdDistritoCancelado(), anioOrigen, mesOrigen, Parametro.numCuentaContableMomentoCobranza_IGV_CTA_DOCE.getDescripcion(), null);
                // Insertando redondeo
                administrarAsientosContabilidadDAO.guardarAsientoContableAplicacionNotaCreditoElectronica(s, Parametro.IdConcepto_REDONDEO.getInt(), 1, idTipoDocSustento, tbComprobante.getAnioFacturacion(), tbComprobante.getMesFacturacion(), 
                        tbComprobante.getReccolSerie(), tbComprobante.getReccolCodigo(), tbComprobante.getReccolVerificacion(), Parametro.idMomento_COBRANZA_ASIENTOS_CONTABLES.getInt(), tbComprobante.getRedondeo().abs(), 
                        tbComprobante.getIdProvinciaGeneracion(), tbComprobante.getIdDistritoGeneracion(), tbComprobante.getNumInscripcion(), docuSerieOri, docuNumeroOri, docuVerificacionOri, tipoReciboOrigen, numeroAsiento, 
                        tbComprobante.getIdProvinciaCancelado(), tbComprobante.getIdDistritoCancelado(), anioOrigen, mesOrigen, Parametro.numCuentaContableMomentoCobranza_REDONDEO_CTA_DOCE.getDescripcion(), null);
            }
            
        }
    }
    //copiado de registrarAsientoContablePagoComprobanteElectronico()
    private void registrarAsientoContableAplicacionComprobanteElectronico(Session s, TbComprobantePago tbComprobante, Parametro tipoComprobante, TbComprobantePago tbComprobanteAfecto, Long numeroAsiento) throws RuntimeException {        
        int idTipoDocSustento = -1, anioOrigen = -1, mesOrigen = -1;
        String docuSerieOri = null, docuNumeroOri = null, docuVerificacionOri = null, tipoReciboOrigen = null;
        if (numeroAsiento == null) {
            numeroAsiento = administrarAsientosContabilidadDAO.insertarNumeroAsientoContable(s);
        }
        switch(tipoComprobante) {
            case idTipoComprobanteFE_FACTURA:
                idTipoDocSustento = Parametro.idTipoDocumentoSustentoFELEC_ASIENTOS_CONTABLES.getInt();
                anioOrigen = tbComprobante.getAnioFacturacion();
                mesOrigen = tbComprobante.getMesFacturacion();
                break;
            case idTipoComprobanteFE_BOLETA_VENTA:
                idTipoDocSustento = Parametro.idTipoDocumentoSustentoBVELEC_ASIENTOS_CONTABLES.getInt();
                anioOrigen = tbComprobante.getAnioFacturacion();
                mesOrigen = tbComprobante.getMesFacturacion();
                break;
            case idTipoComprobanteFE_NOTA_CREDITO:
                idTipoDocSustento = Parametro.idTipoDocumentoSustentoNCELEC_ASIENTOS_CONTABLES.getInt();
                docuSerieOri = tbComprobanteAfecto.getReccolSerie();
                docuNumeroOri = tbComprobanteAfecto.getReccolCodigo();
                docuVerificacionOri = tbComprobanteAfecto.getReccolVerificacion();
                anioOrigen = tbComprobanteAfecto.getAnioFacturacion();
                mesOrigen = tbComprobanteAfecto.getMesFacturacion();
                tipoReciboOrigen = Parametro.idTipoComprobanteFE_FACTURA.compare(tbComprobanteAfecto.getIdTipoComprobanteT())?Parametro.IdTipoReciboT_FACTURA_ELECTRONICA.getVal():null;
                break;
            case idTipoComprobanteFE_NOTA_DEBITO:
                idTipoDocSustento = Parametro.idTipoDocumentoSustentoNDELEC_ASIENTOS_CONTABLES.getInt();
                docuSerieOri = tbComprobanteAfecto.getReccolSerie();
                docuNumeroOri = tbComprobanteAfecto.getReccolCodigo();
                docuVerificacionOri = tbComprobanteAfecto.getReccolVerificacion();
                anioOrigen = tbComprobanteAfecto.getAnioFacturacion();
                mesOrigen = tbComprobanteAfecto.getMesFacturacion();
                tipoReciboOrigen = Parametro.idTipoComprobanteFE_BOLETA_VENTA.compare(tbComprobanteAfecto.getIdTipoComprobanteT())?Parametro.IdTipoReciboT_BV_ELECTRONICA.getVal():null;
                break;
        }
        List<TbComprobantePagoDetalle> detalles = new ArrayList<TbComprobantePagoDetalle>(tbComprobante.getTbComprobantePagoDetalleCollection());
        boolean esConceptoConCuentaContableDieciSeis = Boolean.FALSE;
        for (TbComprobantePagoDetalle det : detalles) {
            TbConceptos tbConcepto = tbConceptosFacadeLocal.find(s, det.getIdConcepto());
            if (tbConcepto != null) {
                verlog.info("ASIENTO " + tbConcepto.getIdConcepto() + " " + tipoComprobante.getDescripcion() + " ");
                esConceptoConCuentaContableDieciSeis = esConceptoConCuentaContableDieciSeis(s, tbConcepto.getIdConcepto(), Parametro.idMomento_COBRANZA_ASIENTOS_CONTABLES.getInt());
                administrarAsientosContabilidadDAO.guardarAsientoContableAplicacionNotaCreditoElectronica(s, tbConcepto.getIdConcepto(), 1, idTipoDocSustento, 
                        tbComprobante.getAnioFacturacion(), tbComprobante.getMesFacturacion(), tbComprobante.getReccolSerie(), tbComprobante.getReccolCodigo(), tbComprobante.getReccolVerificacion(), 
                        Parametro.idMomento_COBRANZA_ASIENTOS_CONTABLES.getInt(), det.getMontoTotal().abs(), tbComprobante.getIdProvinciaGeneracion(), tbComprobante.getIdDistritoGeneracion(), 
                        tbComprobante.getNumInscripcion(), docuSerieOri, docuNumeroOri, docuVerificacionOri, tipoReciboOrigen, numeroAsiento, tbComprobante.getIdProvinciaCancelado(), 
                        tbComprobante.getIdDistritoCancelado(), anioOrigen, mesOrigen, null, null);                
            }            
        }
                    // Insertando igv
            administrarAsientosContabilidadDAO.guardarAsientoContableAplicacionNotaCreditoElectronica(s, Parametro.IdConcepto_IGV.getInt(), 1, idTipoDocSustento, tbComprobante.getAnioFacturacion(), tbComprobante.getMesFacturacion(), 
                    tbComprobante.getReccolSerie(), tbComprobante.getReccolCodigo(), tbComprobante.getReccolVerificacion(), Parametro.idMomento_COBRANZA_ASIENTOS_CONTABLES.getInt(), tbComprobante.getIgvCalculado(), 
                    tbComprobante.getIdProvinciaGeneracion(), tbComprobante.getIdDistritoGeneracion(), tbComprobante.getNumInscripcion(), docuSerieOri, docuNumeroOri, docuVerificacionOri, tipoReciboOrigen, numeroAsiento, 
                    tbComprobante.getIdProvinciaCancelado(), tbComprobante.getIdDistritoCancelado(), anioOrigen, mesOrigen, null, null);
            // Insertando redondeo
            administrarAsientosContabilidadDAO.guardarAsientoContableAplicacionNotaCreditoElectronica(s, Parametro.IdConcepto_REDONDEO.getInt(), 1, idTipoDocSustento, tbComprobante.getAnioFacturacion(), tbComprobante.getMesFacturacion(), 
                    tbComprobante.getReccolSerie(), tbComprobante.getReccolCodigo(), tbComprobante.getReccolVerificacion(), Parametro.idMomento_COBRANZA_ASIENTOS_CONTABLES.getInt(), tbComprobante.getRedondeo().abs(), 
                    tbComprobante.getIdProvinciaGeneracion(), tbComprobante.getIdDistritoGeneracion(), tbComprobante.getNumInscripcion(), docuSerieOri, docuNumeroOri, docuVerificacionOri, tipoReciboOrigen, numeroAsiento, 
                    tbComprobante.getIdProvinciaCancelado(), tbComprobante.getIdDistritoCancelado(), anioOrigen, mesOrigen, null, null);
    }
    
    private boolean esConceptoConCuentaContableDieciSeis(Session s, long idConcepto, int idMomentoAsientoContable){
        boolean esConceptoConCuentaContableDieciSeis = Boolean.FALSE;
        String dieciSeis = "16";
        List<TbAsientosInterface> listaAsientosInterface = s.createCriteria(TbAsientosInterface.class)
                .add(Expression.eq("tbConceptos.idConcepto", idConcepto)).list();
        if (listaAsientosInterface != null && listaAsientosInterface.size() > 0) {
            for (TbAsientosInterface temp : listaAsientosInterface) {
                if (idMomentoAsientoContable == temp.getTbAsientosInterfacePK().getIdMomento()) {
                    String cuentaContable ="";
                    if(idMomentoAsientoContable == Parametro.idMomento_COBRANZA_ASIENTOS_CONTABLES.getInt() || idMomentoAsientoContable == Parametro.idMomento_NC_ELECTRONICA_ASIENTOS_CONTABLES.getInt()){
                        cuentaContable = temp.getNroCuentaHaber();
                    }else{
                        cuentaContable = temp.getNroCuentaDebe();
                    }
                    String substringCuentaContable = cuentaContable.substring(0, 2);
                    if(substringCuentaContable.compareTo(dieciSeis) == 0){
                        esConceptoConCuentaContableDieciSeis = Boolean.TRUE;
                    }
                }
            }
        }
        return esConceptoConCuentaContableDieciSeis;
    }
    
    @Override
    public List<TableBeanBinding_Relacion_Comprobantes_Anulacion_Recaudacion> anularPagoTicketRecaudacion(Session sesion, Long nroTicket, String idUsuarioAnulacion, String motivoAnulacion) throws Exception{
        List<TableBeanBinding_Relacion_Comprobantes_Anulacion_Recaudacion> listaComprobantes = sesion.getNamedQuery("TableBeanBinding_Relacion_Comprobantes_Anulacion_Recaudacion.getRelacionComprobantesAnulacionRecaudacion")
                .setLong(0, nroTicket)
                .setString(1,idUsuarioAnulacion)
                .setString(2,motivoAnulacion)
                .list();
        if(listaComprobantes == null){
            throw new ExceptionComercial("NO SE ANULÓ TICKET DE PAGO");
        }
        return listaComprobantes;
    }
    
    @Override
    public void registrarAsientoRedondeoEnCobranza(Session s, double cantidadConcepto, int tipoDocumento, String serie_documento, String numero_documento, String verificacion_documento, BigDecimal monto, int idProvincia, int idDistrito, Long num_inscripcion, Long numAsientoContableGenerado, Integer idProvinciaCancelado, Integer idDistritoCancelado) {
        administrarAsientosContabilidadDAO.guardarAsientoContable(s, Parametro.IdConcepto_REDONDEO_EN_COBRANZA.getInt(), cantidadConcepto, tipoDocumento, 0, 0, serie_documento, numero_documento, verificacion_documento, Parametro.idMomento_COBRANZA_ASIENTOS_CONTABLES.getInt(), monto, idProvincia, idDistrito, num_inscripcion, "", "", "", "", numAsientoContableGenerado, idProvinciaCancelado, idDistritoCancelado, null, null, null, null, null);
    }
    
    @Override
    public List<TableBeanBinding_Relacion_Comprobantes_Anulacion_Recaudacion> anularPagoTicketRecaudacionNoTRACE(Session sesion, Long nroTicket, String idUsuarioAnulacion, String motivoAnulacion) throws Exception {
        List<TableBeanBinding_Relacion_Comprobantes_Anulacion_Recaudacion> listaComprobantes = sesion.getNamedQuery("TableBeanBinding_Relacion_Comprobantes_Anulacion_Recaudacion.getRelacionComprobantesAnulacionRecaudacionNoTRACE")
                .setLong(0, nroTicket)
                .setString(1,idUsuarioAnulacion)
                .setString(2,motivoAnulacion)
                .list();
        if(listaComprobantes == null){
            throw new ExceptionComercial("NO SE ANULÓ TICKET DE PAGO");
        }
        return listaComprobantes;
    }
    
    @Override
    public DatosAfiliacionDebitoAutomatico getDatosAfiliacionDebitoAutomatico(Session s, Long numInscripcion) throws Exception {
        DatosAfiliacionDebitoAutomatico afiliacion;
        afiliacion = (DatosAfiliacionDebitoAutomatico) s.getNamedQuery("DatosAfiliacionDebitoAutomatico.getDatosAfiliacionDebitoAutomatico")
                .setLong("v_num_inscripcion", numInscripcion).uniqueResult();
        return afiliacion;
    }
    
    @Override
    public TbAfiliadoPagoProgramadoVisanet getAfiliadoDebitoAutomatico(Session s, Long idCorrAfiliadoPagoProgramadoVisanet) throws Exception {
        TbAfiliadoPagoProgramadoVisanet afiliado;
        afiliado = (TbAfiliadoPagoProgramadoVisanet) s.createCriteria(TbAfiliadoPagoProgramadoVisanet.class).add(Restrictions.eq("idCorrAfiliadoPagoProgramadoVisanet", idCorrAfiliadoPagoProgramadoVisanet))
                .uniqueResult();
        return afiliado;
    }

    @Override
    public TbAfiliadoPagoProgramadoVisanet actualizarAfiliadoPagoProgramadoVisanet(Session s, TbAfiliadoPagoProgramadoVisanet tbAfiliadoPagoProgramadoVisanet) throws Exception {
        s.update(tbAfiliadoPagoProgramadoVisanet);
        s.flush();
        return tbAfiliadoPagoProgramadoVisanet;
    }

    @Override
    public DatosPedidoPagoWeb getDatosPedidoPagoWeb(Session s, Long numPedido) throws Exception {
        DatosPedidoPagoWeb pedido;
        pedido = (DatosPedidoPagoWeb) s.getNamedQuery("DatosPedidoPagoWeb.getDatosPedidoPagoWeb")
                .setLong("v_num_pedido", numPedido).uniqueResult();
        return pedido;
    }
    
    @Override
    public DatosPedidoPagoQR getDatosPedidoPagoQR(Session s, Long numPedido) throws Exception {
        DatosPedidoPagoQR pedido;
        pedido = (DatosPedidoPagoQR) s.getNamedQuery("DatosPedidoPagoQR.getDatosPedidoPagoQR")
                .setLong("v_num_pedido", numPedido).uniqueResult();
        return pedido;
    }

    @Override
    public List<TbTipoPagoRecibo> buscarTbTipoPagoReciboRecaudadorElectronico(Session session) throws RuntimeException {
        List<TbTipoPagoRecibo> lista = null;
        try {
            Query consulta = session.createQuery("FROM TbTipoPagoRecibo as tpr where tpr.flagUsadoRecaudadorElectronico=?").setBoolean(0, true);
            lista = consulta.list();
        } catch (Exception e) {
            verlog.warn("buscarTbTipoPagoReciboRecaudadorElectronico-------->" + e.getMessage());
        }
        return lista;
    }
    
    @Override
    public List<TbRecaudador> buscarTbRecaudadoresElectronicos(Session session) throws RuntimeException {
        List<TbRecaudador> lista = null;
        try {
            Query consulta = session.createQuery("FROM TbRecaudador as tr where tr.flagRecaudadorElectronico=?").setBoolean(0, true);
            lista = consulta.list();
        } catch (Exception e) {
            verlog.warn("buscarTbRecaudadoresElectronicos-------->" + e.getMessage());
        }
        return lista;
    }
    
    private int registrarTbMoraDescontarPorPagoReciboFacturacion(Session s, TbReciboFacturacion tbReciboFacturacion, PagoCuotasConvenios pcc, TbRecaudacionDiaria tbRecaudacionDiaria) throws Exception{
        int cantidadRegistrosSatisfactorios = 0;
        try {
            if(tbReciboFacturacion != null) {
                String fechaVencimiento = new Fecha(tbReciboFacturacion.getFechaVencimiento()).getFecha();
                String fechaRecaudacion = new Fecha(tbRecaudacionDiaria.getFecha()).getFecha();
                SimpleDateFormat formato = new SimpleDateFormat(Fecha.DATE_FORMAT_DEFAULT);
                Date fechaVencimientoRecibo = formato.parse(fechaVencimiento);
                Date fechaRecaudacionRecibo = formato.parse(fechaRecaudacion);
                if(fechaVencimientoRecibo.compareTo(fechaRecaudacionRecibo) >= 0) {
                    List<TbConvenio> listTbConvenio = pcc.getListTbConvenio();
                    if (listTbConvenio != null && !listTbConvenio.isEmpty()) {
                        List<TbConvenioCuotas> listTbConvenioCuotas = pcc.getListTbConvenioCuotas();
                        if(listTbConvenioCuotas != null && !listTbConvenioCuotas.isEmpty()) {
                            for(TbConvenioCuotas tbConvenioCuotas : listTbConvenioCuotas) {
                                BigDecimal moraCalculada = tbConvenioCuotas.getMoraCalculada() != null ? tbConvenioCuotas.getMoraCalculada() : BigDecimal.ZERO.setScale(2);
                                BigDecimal moraIncluida = tbConvenioCuotas.getMoraIncluida() != null ? tbConvenioCuotas.getMoraIncluida() : BigDecimal.ZERO.setScale(2);
                                if(moraCalculada.compareTo(BigDecimal.ZERO) > 0 || moraIncluida.compareTo(BigDecimal.ZERO) > 0) {
                                    TbMoraDescontar tbMoraDescontar = new TbMoraDescontar();
                                    tbMoraDescontar.setTbSuministro(tbReciboFacturacion.getTbSuministro());
                                    tbMoraDescontar.setTbConvenio(tbConvenioCuotas.getTbConvenio());
                                    tbMoraDescontar.setNumCuota(tbConvenioCuotas.getTbConvenioCuotasPK().getNumCuota());
                                    tbMoraDescontar.setMoraCalculada(moraCalculada);
                                    tbMoraDescontar.setMoraIncluida(moraIncluida);
                                    tbMoraDescontar.setFechaRegistro(tbReciboFacturacion.getFechaCancelado());
                                    tbMoraDescontar.setIdUsuarioRegistro(tbRecaudacionDiaria.getDniRecaudador());
                                    tbMoraDescontar.setNombreUsuarioRegistro(this.servicioUsuario.getUsuarioPorID(tbRecaudacionDiaria.getDniRecaudador()).getNombreCompleto());
                                    tbMoraDescontar.setIdCorrTicket(tbRecaudacionDiaria.getIdCorrTicket());
                                    tbMoraDescontar.setDescontadoEnRecibo(Boolean.FALSE);
                                    s.save(tbMoraDescontar);
                                    cantidadRegistrosSatisfactorios ++;
                                }
                            }
                        }
                    }
                }
            }
            
        } catch(Exception e) {
            throw e;
        }
        return cantidadRegistrosSatisfactorios;
    }
    
    private int registrarTbMoraDescontarPorPagoNotaPago(Session s, TbNota tbNota, TbConvenioCuotas tbConvenioCuotas, TbRecaudacionDiaria tbRecaudacionDiaria) throws Exception{
        int cantidadRegistrosSatisfactorios = 0;
        try {
            if(tbNota != null && tbRecaudacionDiaria.getNumInscripcion() != null) {
                if(tbConvenioCuotas != null) {
                    BigDecimal moraCalculada = tbConvenioCuotas.getMoraCalculada() != null ? tbConvenioCuotas.getMoraCalculada() : BigDecimal.ZERO.setScale(2);
                    BigDecimal moraIncluida = tbConvenioCuotas.getMoraIncluida() != null ? tbConvenioCuotas.getMoraIncluida() : BigDecimal.ZERO.setScale(2);
                    if(moraCalculada.compareTo(BigDecimal.ZERO) > 0 || moraIncluida.compareTo(BigDecimal.ZERO) > 0) {
                        TbSuministro tbSuministro = (TbSuministro)s.getNamedQuery("TbSuministro.findByNumInscripcion")
                                .setLong("numInscripcion", tbRecaudacionDiaria.getNumInscripcion())
                                .uniqueResult();
                        if(tbSuministro == null) {
                            throw new ExceptionComercial("SUMINISTRO NO ENCONTRADO");
                        }
                        TbMoraDescontar tbMoraDescontar = new TbMoraDescontar();
                        tbMoraDescontar.setTbSuministro(tbSuministro);
                        tbMoraDescontar.setTbConvenio(tbConvenioCuotas.getTbConvenio());
                        tbMoraDescontar.setNumCuota(tbConvenioCuotas.getTbConvenioCuotasPK().getNumCuota());
                        tbMoraDescontar.setMoraCalculada(moraCalculada);
                        tbMoraDescontar.setMoraIncluida(moraIncluida);
                        tbMoraDescontar.setFechaRegistro(tbNota.getFechaCancelado());
                        tbMoraDescontar.setIdUsuarioRegistro(tbRecaudacionDiaria.getDniRecaudador());
                        tbMoraDescontar.setNombreUsuarioRegistro(this.servicioUsuario.getUsuarioPorID(tbRecaudacionDiaria.getDniRecaudador()).getNombreCompleto());
                        tbMoraDescontar.setIdCorrTicket(tbRecaudacionDiaria.getIdCorrTicket());
                        tbMoraDescontar.setDescontadoEnRecibo(Boolean.FALSE);
                        s.save(tbMoraDescontar);
                        cantidadRegistrosSatisfactorios ++;
                    }
                }
            }
        } catch(Exception e) {
            throw e;
        }
        return cantidadRegistrosSatisfactorios;
    }
    
    private static Logger verlog = LoggerFactory.getLogger(AdministrarPagos.class);
}
