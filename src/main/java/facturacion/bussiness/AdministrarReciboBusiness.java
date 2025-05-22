/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package facturacion.bussiness;

import alertas.dao.AdministrarAlertasDAO;
import catastro.dao.BeanBindingCatastroDAOLocal;
import comercial.dao.entity.TbCierreCajeroFacadeLocal;
import comercial.dao.entity.TbCierreDiarioOficinaRecaudacionFacadeLocal;
import comercial.dao.entity.TbConvenioCuotasFacadeLocal;
import comercial.dao.entity.TbConvenioRecibosCargosFacadeLocal;
import comercial.dao.entity.TbNotaCobranzaFacadeLocal;
import comercial.dao.entity.TbPeriodoFacadeLocal;
import comercial.dao.entity.TbPlanillaBancosFacadeLocal;
import comercial.dao.entity.TbQuejaFacadeLocal;
import comercial.dao.entity.TbRecaudadorFacadeLocal;
import comercial.dao.entity.TbReclamoFacadeLocal;
import comercial.dao.entity.TbSuministroFacadeLocal;
import comercial.dao.entity.TbSupervisorFacadeLocal;
import comercial.entity.TbAccion;
import comercial.entity.TbAfiliadoPagoProgramadoVisanet;
import comercial.entity.TbCheque;
import comercial.entity.TbCierreCajero;
import comercial.entity.TbCierreDiarioOficinaRecaudacion;
import comercial.entity.TbCliente;
import comercial.entity.TbClientePK;
import comercial.entity.TbConvenio;
import comercial.entity.TbConvenioCuotas;
import comercial.entity.TbConvenioCuotasPK;
import comercial.entity.TbConvenioRecibos;
import comercial.entity.TbConvenioRecibosCargos;
import comercial.entity.TbCuentaCorriente;
import comercial.entity.TbCuentaCorrienteDetalle;
import comercial.entity.TbDistrito;
import comercial.entity.TbDistritoPK;
import comercial.entity.TbGrupo;
import comercial.entity.TbHistoricoFacturacionTemporales;
import comercial.entity.TbHistoricoFacturacionTemporalesPK;
import comercial.entity.TbHistoricoRefacturacion;
import comercial.entity.TbImpresionDuplicadosRecibos;
import comercial.entity.TbNegociacion;
import comercial.entity.TbNota;
import comercial.entity.TbNotaCobranza;
import comercial.entity.TbNotaDetalleCargos;
import comercial.entity.TbOficinaRecaudacion;
import comercial.entity.TbPagoDoble;
import comercial.entity.TbParametrosNotificacionesSms;
import comercial.entity.TbPeriodo;
import comercial.entity.TbPeriodoEstadoDistrito;
import comercial.entity.TbPeriodoEstadoDistritoPK;
import comercial.entity.TbPeriodoEstadoDistritoSimuladorFacturacion;
import comercial.entity.TbPeriodoEstadoDistritoSimuladorFacturacionPK;
import comercial.entity.TbPlanillaBancos;
import comercial.entity.TbPlanillaBancosDetalle;
import comercial.entity.TbPredioDeudasPendientesRecibos;
import comercial.entity.TbQueja;
import comercial.entity.TbQuejaResolucionSunassMesesRefacturar;
import comercial.entity.TbRecaudacionDiaria;
import comercial.entity.TbRecaudador;
import comercial.entity.TbRecaudadorPK;
import comercial.entity.TbReciboColateral;
import comercial.entity.TbReciboDigitalEnviado;
import comercial.entity.TbReciboEnviadoSms;
import comercial.entity.TbReciboFacturacion;
import comercial.entity.TbReciboFacturacionCargos;
import comercial.entity.TbReciboFacturacionEntregado;
import comercial.entity.TbReclamo;
import comercial.entity.TbReclamoMesesRefacturar;
import comercial.entity.TbRecursoReconsideracion;
import comercial.entity.TbRecursoReconsideracionMesesRefacturar;
import comercial.entity.TbRutaReparto;
import comercial.entity.TbSecuenciaReparto;
import comercial.entity.TbSolicitudAplicacion;
import comercial.entity.TbSolicitudAplicacionMesesRefacturar;
import comercial.entity.TbSolicitudClienteRucEstablecimiento;
import comercial.entity.TbSolicitudDatosComplementarios;
import comercial.entity.TbSolicitudServicio;
import comercial.entity.TbSuministro;
import comercial.entity.TbSuministrosReciboDigital;
import comercial.entity.TbSupervisor;
import comercial.entity.TbTipoClasificacionAccionArea;
import comercial.entity.TbTipoPagoRecibo;
import comercial.helper.Parametro;
import comercial.helper.Sesion;
import contabilidad.dao.AdministrarAsientosContabilidadDAO;
import contabilidad.dao.entity.DAOTbAsientosContables;
import exceptions.ExceptionAdministrarPagos;
import exceptions.ExceptionComercial;
import exceptions.ExceptionConvenio;
import facturacion.dao.AdministrarReciboDAOLocal;
import helper.Fecha;
import helper.Funciones;
import helper.OrdenaListas;
import helper.Utiles_Convert_Entidad_TO;
import java.io.File;
import java.io.Serializable;
import java.math.BigDecimal;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Collection;
import java.util.Collections;
import java.util.Comparator;
import java.util.Date;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import javax.sql.DataSource;
import org.hibernate.Session;
import org.hibernate.Transaction;
import org.hibernate.criterion.Order;
import org.hibernate.criterion.Restrictions;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.datasource.DataSourceTransactionManager;
import pojo.CuentaCorrienteDetalle;
import pojo.MontosPagosSuministro;
import pojo.NotaCobranza;
import pojo.PagoCuotasConvenios;
import pojo.PagoRecibo;
import pojo.RecaudacionDiaria;
import pojo.SuministroDocumentosNegocio;
import pojo.SuministroParaEnvioReciboDigital;
import pojo.SuministroParaEnvioReciboPorSMS;
import pojo.SuministroRecibosPendientes;
import pojo.TablaBeanBinding_Conceptos;
import pojo.TablaBeanBinding_SeisUltimosConsumos;
import pojo.Table_ConsumoSuministro;
import pojo.Table_FacturacionSuministro;
import pojo.Table_FichaCatastralSISGECO;
import pojo.Table_LecturasSuministro;
import pojo.Table_Lecturas_Telemetria_Suministro;
import pojo.Tb_Global;
import pojo.fa_TableBeanBinding_Importes_PreFacturacion;
import pojo.fa_TableBeanBinding_Recibo_Facturacion_Flag;
import pojo.fac_TableBeanBinding_Baja_Desague_Industrial_Facturado;
import pojo.fac_TableBeanBinding_Baja_QR_Visa_Suministro;
import pojo.fac_TableBeanBinding_Baja_Recibo_Facturacion;
import pojo.fac_TableBeanBinding_Baja_Recibo_Facturacion_Cargos;
import pojo.fac_TableBeanBinding_Baja_Recibo_Facturacion_Para_Bancos;
import pojo.fac_TableBeanBinding_Baja_Recibos_Datos1;
import pojo.fac_TableBeanBinding_Baja_Recibos_Datos2;
import pojo.fac_TableBeanBinding_Baja_Recibos_Datos3;
import pojo.fac_TableBeanBinding_Baja_Recibos_Datos3PK;
import pojo.fac_TableBeanBinding_Baja_Recibos_Datos4;
import pojo.fac_TableBeanBinding_Baja_Recibos_Grupos;
import pojo.fac_TableBeanBinding_Baja_Recibos_RutasReparto;
import pojo.fac_TableBeanBinding_Baja_Recibos_SectoresComerciales;
import pojo.rec_TableBeanBinding_DetalleReciboColat;
import recaudacion.dao.AdministrarPagosLocal;
import recaudacion.dao.BeanBindingRecaudacionDAOLocal;
import seguridad.pojo.se_TableBeanBinding_UsuariosPorSistema;
import seguridad.servicios.ServicioUsuario;
import servicio.SQLiteRecibos;
import servicio.SQLiteRecibosParaBancos;
import sisgeco.impresor.gui.main.InicioRemoto;
import sisgeco.mail.EnviaMail;
import sisgeco.mail.EnviaReciboDigitalMail;
import sisgeco.mail.EnviaRecibosPensionesAClientesMail;
import sisgeco.seguridad.delegate.SeguridadDelegate;
import sisgeco.seguridad.entity.TbUsuario;
import to.TO_DetallePagoDoble;
import to.TO_DetalleReciboFacturacion;
import to.TO_InfoImprimirReciboFacturacion;
import to.TO_Informacion_Suministro;
import to.TO_PagoReciboEntidadFinanciera;
import to.TO_ReciboFacturacion;
import to.TO_ReciboFacturacionCabecera;
import to.TO_ReciboFacturacionCargos;
import to.TO_ReciboPagado;
import to.TO_RecibosFacturacionDatos1;
import to.TO_RecibosFacturacionDatos2;
import to.TO_RecibosFacturacionDatos3;
import to.TO_RecibosFacturacionDatos4;
import to.TO_RecibosSaldoAFavor;
import to.TO_SuministroHeader;
//import to.TO_ResultadoArchivoCobradoEntidadFinanciera;

/**
 *
 * @author jacosta
 */
public class AdministrarReciboBusiness implements AdministrarReciboBusinessLocal {

    @Autowired
    private AdministrarReciboDAOLocal administrarReciboDAOLocal;
    private DataSourceTransactionManager traComercial;
    private DataSource dataSource;
    private DataSourceTransactionManager traComercialProceso;
    private DataSource dataSourceProceso;
    private AdministrarAlertasDAO administrarAlertasDAO;
    private String dir_recibo;
    @Autowired
    private ServicioUsuario servicioUsuario;
    @Autowired
    private AdministrarAsientosContabilidadDAO administrarAsientosContabilidadDAO;
    @Autowired
    private TbSupervisorFacadeLocal tbSupervisorFacadeLocal;
    @Autowired
    private TbRecaudadorFacadeLocal tbRecaudadorFacadeLocal;
    @Autowired
    private TbCierreCajeroFacadeLocal tbCierreCajeroFacadeLocal;
    @Autowired
    private TbCierreDiarioOficinaRecaudacionFacadeLocal tbCierreDiarioOficinaRecaudacionFacadeLocal;
    @Autowired
    private TbConvenioRecibosCargosFacadeLocal tbConvenioRecibosCargosFacadeLocal;
    @Autowired
    private TbConvenioCuotasFacadeLocal tbConvenioCuotasFacadeLocal;
    @Autowired
    private AdministrarPagosLocal administrarPagosLocal;
    @Autowired
    private SeguridadDelegate seguridadDelegate;
    @Autowired
    private TbReclamoFacadeLocal tbReclamoFacadeLocal;
    @Autowired
    private BeanBindingRecaudacionDAOLocal beanBindingRecaudacionDAOLocal;
    @Autowired
    private TbNotaCobranzaFacadeLocal tbNotaCobranzaFacadeLocal;
    @Autowired
    private TbSuministroFacadeLocal tbSuministroFacadeLocal;
    @Autowired
    private BeanBindingCatastroDAOLocal beanBindingCatastroDAOLocal;
    @Autowired
    private TbPlanillaBancosFacadeLocal tbPlanillaBancosFacadeLocal;
    @Autowired
    private EnviaMail mensajero;
    @Autowired
    private EnviaReciboDigitalMail mensajeroReciboDigitalMail;
    @Autowired
    private EnviaRecibosPensionesAClientesMail mensajeroRecibosPensionesAClientesMail;
    @Autowired
    private TbPeriodoFacadeLocal tbPeriodoFacadeLocal;
    @Autowired
    private TbQuejaFacadeLocal tbQuejaFacadeLocal;

    public String getDir_recibo() {
        return dir_recibo;
    }

    public void setDir_recibo(String dir_recibo) {
        this.dir_recibo = dir_recibo;
    }

    public DataSourceTransactionManager getTraComercialProceso() {
        return traComercialProceso;
    }

    public void setTraComercialProceso(DataSourceTransactionManager traComercialProceso) {
        this.traComercialProceso = traComercialProceso;
        dataSourceProceso = traComercialProceso.getDataSource();
    }

    public DataSourceTransactionManager getTraComercial() {
        return traComercial;
    }

    public void setTraComercial(DataSourceTransactionManager traComercial) {
        this.traComercial = traComercial;
        dataSource = traComercial.getDataSource();
    }

    public AdministrarAlertasDAO getAdministrarAlertasDAO() {
        return administrarAlertasDAO;
    }

    public void setAdministrarAlertasDAO(AdministrarAlertasDAO administrarAlertasDAO) {
        this.administrarAlertasDAO = administrarAlertasDAO;
    }

    public EnviaMail getMensajero() {
        return mensajero;
    }

    public void setMensajero(EnviaMail mensajero) {
        this.mensajero = mensajero;
    }

    public EnviaReciboDigitalMail getMensajeroReciboDigitalMail() {
        return mensajeroReciboDigitalMail;
    }

    public void setMensajeroReciboDigitalMail(EnviaReciboDigitalMail mensajeroReciboDigitalMail) {
        this.mensajeroReciboDigitalMail = mensajeroReciboDigitalMail;
    }

    public EnviaRecibosPensionesAClientesMail getMensajeroRecibosPensionesAClientesMail() {
        return mensajeroRecibosPensionesAClientesMail;
    }

    public void setMensajeroRecibosPensionesAClientesMail(EnviaRecibosPensionesAClientesMail mensajeroRecibosPensionesAClientesMail) {
        this.mensajeroRecibosPensionesAClientesMail = mensajeroRecibosPensionesAClientesMail;
    }
    
    
    @Override
    public void actualizarReciboFacturacion(TbReciboFacturacion tbReciboFacturacion) throws Exception {
        Session s = null;
        try {
            s = Sesion.getSesionComercial();
            administrarReciboDAOLocal.actualizarReciboFacturacion(s, tbReciboFacturacion);
        } finally {
            Sesion.cerrarSession(s);
        }
    }

    @Override
    public String actualizarMensajesReciboFacturacionMasivoCodCatastral(int idProvincia, int idDistrito, int idSector, int idManzana, int lote, int sublote, String msjBasico, String msjAviso, String msjEspecial, String msjDirigido, int idPeriodoAnio, int idPeriodoMes, int idCiclo) throws Exception {
        return administrarReciboDAOLocal.actualizarMensajesReciboFacturacionMasivoCodCatastral(idProvincia, idDistrito, idSector, idManzana, lote, sublote, msjBasico, msjAviso, msjEspecial, msjDirigido, idPeriodoAnio, idPeriodoMes, idCiclo);
    }

    @Override
    public String actualizarMensajesReciboFacturacionMasivoRangoCodCatastral(int idProvincia_o, int idDistrito_o, int idSector_o, int idManzana_o, int lote_o, int sublote_o, int lote_f, int sublote_f, String msjBasico, String msjAviso, String msjEspecial, String msjDirigido, int idPeriodoAnio, int idPeriodoMes, int idCiclo) throws Exception {
        return administrarReciboDAOLocal.actualizarMensajesReciboFacturacionMasivoRangoCodCatastral(idProvincia_o, idDistrito_o, idSector_o, idManzana_o, lote_o, sublote_o, lote_f, sublote_f, msjBasico, msjAviso, msjEspecial, msjDirigido, idPeriodoAnio, idPeriodoMes, idCiclo);
    }

    @Override
    public String actualizarMensajesReciboFacturacionMasivoZona(int idProvincia, int idDistrito, String msjBasico, String msjAviso, String msjEspecial, String msjDirigido, int idPeriodoAnio, int idPeriodoMes, int numZona, int idCiclo) throws Exception {
        return administrarReciboDAOLocal.actualizarMensajesReciboFacturacionMasivoZona(idProvincia, idDistrito, msjBasico, msjAviso, msjEspecial, msjDirigido, idPeriodoAnio, idPeriodoMes, numZona, idCiclo);
    }

    @Override
    public String generarPreFacturacion(int anio, int mes, int id_provincia, int id_distrito, int id_ciclo, String usuario_responsable) throws Exception {
        Session s = null;
        String cad = "";
        TbPeriodoEstadoDistrito estadoDistrito = null;
        TbHistoricoFacturacionTemporales facturacionTemporales = null;
        Date fechaGeneracionPrefacturacion = null;
        try {
            s = Sesion.getSesionComercial();
            estadoDistrito = (TbPeriodoEstadoDistrito) s.get(TbPeriodoEstadoDistrito.class, new TbPeriodoEstadoDistritoPK(anio, mes, id_provincia, id_distrito, id_ciclo));// new TbPeriodoEstadoDistrito(anio, mes, id_provincia, id_distrito, id_ciclo);
            estadoDistrito.setIdEstadoPrefacturacion(Parametro.IdEstadoPreFacturacionPeriodoDistrito_PREFACTURACION_EN_PROCESO.getInt());
            estadoDistrito.setPorcentajeAvanceProceso(Parametro.PorcentajeAvanceProceso_INICIAL.getInt());
            administrarReciboDAOLocal.actualizarPeriodoEstadoDistrito(s, estadoDistrito);
            facturacionTemporales = new TbHistoricoFacturacionTemporales(anio, mes, id_provincia, id_distrito, id_ciclo);
            facturacionTemporales.setNombreTabla("tb_historico_facturacion_" + id_provincia + "_" + id_distrito + "_" + id_ciclo + "_" + anio + "_" + mes + "");
            s.save(facturacionTemporales);
            s.flush();
            s.close();
            System.out.println("*************Inicio de Generar Prefacturacion******************");
            cad = administrarReciboDAOLocal.generarPreFacturacion(dataSourceProceso, anio, mes, id_provincia, id_distrito, id_ciclo);
            s = Sesion.getSesionComercial();
            estadoDistrito = (TbPeriodoEstadoDistrito) s.get(TbPeriodoEstadoDistrito.class, new TbPeriodoEstadoDistritoPK(anio, mes, id_provincia, id_distrito, id_ciclo));// new TbPeriodoEstadoDistrito(anio, mes, id_provincia, id_distrito, id_ciclo);
            estadoDistrito.setIdEstadoPrefacturacion(Parametro.IdEstadoPreFacturacionPeriodoDistrito_PREFACTURACION_TERMINADA.getInt());
            estadoDistrito.setPorcentajeAvanceProceso(Parametro.PorcentajeAvanceProceso_FINAL.getInt());
            if (estadoDistrito.getFechaGeneracionPrefacturacion() == null) {
                fechaGeneracionPrefacturacion = Calendar.getInstance().getTime();
                estadoDistrito.setFechaGeneracionPrefacturacion(fechaGeneracionPrefacturacion);
            }
            administrarReciboDAOLocal.actualizarPeriodoEstadoDistrito(s, estadoDistrito);
            s.close();
            notificarUsuariosSistema(id_provincia, id_distrito, Parametro.IdArea_FACTURACION.getInt(), usuario_responsable, "<strong>" + cad + "</strong>");

        } catch (Exception e) {
            verlog.warn(e.toString(), e);
            if (!s.isOpen()) {
                s = Sesion.getSesionComercial();
            }
            estadoDistrito.setIdEstadoPrefacturacion(Parametro.IdEstadoPreFacturacionPeriodoDistrito_PREFACTURACION_SIN_GENERAR.getInt());
            estadoDistrito.setPorcentajeAvanceProceso(Parametro.PorcentajeAvanceProceso_ERROR.getInt());
            administrarReciboDAOLocal.actualizarPeriodoEstadoDistrito(s, estadoDistrito);
            s.delete(facturacionTemporales);
            s.flush();
            notificarUsuariosSistema(id_provincia, id_distrito, Parametro.IdArea_FACTURACION.getInt(), usuario_responsable, "<span class='lbFracaso'>" + e.getMessage() + "</span>");
            throw e;
        } finally {
            Sesion.cerrarSession(s);
        }
        return cad;
    }

    @Override
    public String generarFacturacion(int anio, int mes, int id_provincia, int id_distrito, int id_ciclo, String usuario_responsable, boolean dismimuirDuracionVolPromedioAsignadoSuministros) throws Exception {
        Session s = null;
        String cad = "";
        TbPeriodoEstadoDistrito estadoDistrito = null;
        Date fechaGeneracionFacturacion = null;
        try {
            s = Sesion.getSesionComercial();
            estadoDistrito = (TbPeriodoEstadoDistrito) s.get(TbPeriodoEstadoDistrito.class, new TbPeriodoEstadoDistritoPK(anio, mes, id_provincia, id_distrito, id_ciclo));// new TbPeriodoEstadoDistrito(anio, mes, id_provincia, id_distrito, id_ciclo);
            estadoDistrito.setIdEstadoFacturacion(Parametro.IdEstadoFacturacionPeriodoDistrito_FACTURACION_EN_PROCESO.getInt());
            estadoDistrito.setPorcentajeAvanceProceso(Parametro.PorcentajeAvanceProceso_INICIAL.getInt());
            administrarReciboDAOLocal.actualizarPeriodoEstadoDistrito(s, estadoDistrito);

            verlog.debug("EMPEZO LA FACTURACION");
            s.close();

            cad = administrarReciboDAOLocal.generarFacturacion(dataSourceProceso, anio, mes, id_provincia, id_distrito, id_ciclo, dismimuirDuracionVolPromedioAsignadoSuministros, usuario_responsable);
            s = Sesion.getSesionComercial();
            estadoDistrito = (TbPeriodoEstadoDistrito) s.get(TbPeriodoEstadoDistrito.class, new TbPeriodoEstadoDistritoPK(anio, mes, id_provincia, id_distrito, id_ciclo));// new TbPeriodoEstadoDistrito(anio, mes, id_provincia, id_distrito, id_ciclo);
            estadoDistrito.setIdEstadoFacturacion(Parametro.IdEstadoFacturacionPeriodoDistrito_FACTURACION_TERMINADA.getInt());
            estadoDistrito.setPorcentajeAvanceProceso(Parametro.PorcentajeAvanceProceso_FINAL.getInt());
            if (estadoDistrito.getFechaGeneracionFacturacion() == null) {
                fechaGeneracionFacturacion = Calendar.getInstance().getTime();
                estadoDistrito.setFechaGeneracionFacturacion(fechaGeneracionFacturacion);
            }
            administrarReciboDAOLocal.actualizarPeriodoEstadoDistrito(s, estadoDistrito);
            TbHistoricoFacturacionTemporales facturacionTemporales = new TbHistoricoFacturacionTemporales(anio, mes, id_provincia, id_distrito, id_ciclo);
            s.delete(facturacionTemporales);
            s.flush();
            verlog.debug("TERMINO LA FACTURACION");
            notificarUsuariosSistema(id_provincia, id_distrito, Parametro.IdArea_FACTURACION.getInt(), usuario_responsable, "<strong>" + cad + "</strong>");

        } catch (Exception e) {
            verlog.warn(e.toString(), e);
            if (!s.isOpen()) {
                s = Sesion.getSesionComercial();
            }
            estadoDistrito.setIdEstadoFacturacion(Parametro.IdEstadoFacturacionPeriodoDistrito_FACTURACION_SIN_GENERAR.getInt());
            estadoDistrito.setPorcentajeAvanceProceso(Parametro.PorcentajeAvanceProceso_ERROR.getInt());
            administrarReciboDAOLocal.actualizarPeriodoEstadoDistrito(s, estadoDistrito);
            notificarUsuariosSistema(id_provincia, id_distrito, Parametro.IdArea_FACTURACION.getInt(), usuario_responsable, "<span class='lbFracaso'>" + e.getMessage() + "</span>");
            throw e;
        } finally {
            Sesion.cerrarSession(s);
        }
        return cad;
    }

    @Override
    public String generarFacturacionDirecta(int anio, int mes, int id_provincia, int id_distrito, int id_ciclo, String usuario_responsable, boolean dismimuirDuracionVolPromedioAsignadoSuministros) throws Exception {
        Session s = null;
        String cad = "";
        TbPeriodoEstadoDistrito estadoDistrito = null;
        Date fechaGeneracionPrefacturacion = null;
        Date fechaGeneracionFacturacion = null;
        try {
            s = Sesion.getSesionComercial();
            estadoDistrito = (TbPeriodoEstadoDistrito) s.get(TbPeriodoEstadoDistrito.class, new TbPeriodoEstadoDistritoPK(anio, mes, id_provincia, id_distrito, id_ciclo));// new TbPeriodoEstadoDistrito(anio, mes, id_provincia, id_distrito, id_ciclo);
            estadoDistrito.setIdEstadoPrefacturacion(Parametro.IdEstadoPreFacturacionPeriodoDistrito_PREFACTURACION_TERMINADA.getInt());
            estadoDistrito.setIdEstadoFacturacion(Parametro.IdEstadoFacturacionPeriodoDistrito_FACTURACION_EN_PROCESO.getInt());
            estadoDistrito.setPorcentajeAvanceProceso(0);
            verlog.debug("INICIO LA FACTURACION DIRECTA");
            administrarReciboDAOLocal.actualizarPeriodoEstadoDistrito(s, estadoDistrito);
            TbHistoricoFacturacionTemporales facturacionTemporales = new TbHistoricoFacturacionTemporales(anio, mes, id_provincia, id_distrito, id_ciclo);
            facturacionTemporales.setNombreTabla("tb_historico_facturacion_" + id_provincia + "_" + id_distrito + "_" + id_ciclo + "_" + anio + "_" + mes + "");
            s.save(facturacionTemporales);
            s.flush();
            s.close();

            cad = administrarReciboDAOLocal.generarFacturacion_Directa(dataSourceProceso, anio, mes, id_provincia, id_distrito, id_ciclo, dismimuirDuracionVolPromedioAsignadoSuministros, usuario_responsable);
            s = Sesion.getSesionComercial();
            estadoDistrito = (TbPeriodoEstadoDistrito) s.get(TbPeriodoEstadoDistrito.class, new TbPeriodoEstadoDistritoPK(anio, mes, id_provincia, id_distrito, id_ciclo));// new TbPeriodoEstadoDistrito(anio, mes, id_provincia, id_distrito, id_ciclo);
            estadoDistrito.setIdEstadoFacturacion(Parametro.IdEstadoFacturacionPeriodoDistrito_FACTURACION_TERMINADA.getInt());
            if (estadoDistrito.getFechaGeneracionPrefacturacion() == null) {
                fechaGeneracionPrefacturacion = Calendar.getInstance().getTime();
                estadoDistrito.setFechaGeneracionPrefacturacion(fechaGeneracionPrefacturacion);
            }
            if (estadoDistrito.getFechaGeneracionFacturacion() == null) {
                fechaGeneracionFacturacion = Calendar.getInstance().getTime();
                estadoDistrito.setFechaGeneracionFacturacion(fechaGeneracionFacturacion);
            }
            administrarReciboDAOLocal.actualizarPeriodoEstadoDistrito(s, estadoDistrito);
            facturacionTemporales = new TbHistoricoFacturacionTemporales(anio, mes, id_provincia, id_distrito, id_ciclo);
            s.delete(facturacionTemporales);
            s.flush();
            verlog.debug("TERMINO LA FACTURACION DIRECTA");
            notificarUsuariosSistema(id_provincia, id_distrito, Parametro.IdArea_FACTURACION.getInt(), usuario_responsable, "<strong>" + cad + "</strong>");

        } catch (Exception e) {
            verlog.warn(e.toString(), e);
            if (!s.isOpen()) {
                s = Sesion.getSesionComercial();
            }
            estadoDistrito.setIdEstadoFacturacion(1);
            estadoDistrito.setPorcentajeAvanceProceso(-1);
            notificarUsuariosSistema(id_provincia, id_distrito, Parametro.IdArea_FACTURACION.getInt(), usuario_responsable, "<span class='lbFracaso'>" + e.getMessage() + "</span>");
            administrarReciboDAOLocal.actualizarPeriodoEstadoDistrito(s, estadoDistrito);
            throw e;
        } finally {
            Sesion.cerrarSession(s);
        }
        return cad;
    }

    private void notificarUsuariosSistema(int id_provincia, int id_distrito, int area, String usuario_responsable, String mensaje) throws Exception {
        List<se_TableBeanBinding_UsuariosPorSistema> listaUsu = seguridadDelegate.listaUsuariosPorSistema(area);
        for (se_TableBeanBinding_UsuariosPorSistema usuarioMed : listaUsu) {
            int idProvinciaUsuario = usuarioMed.getProvincia();
            int idDistritoUsuario = usuarioMed.getDistrito();
            if (idProvinciaUsuario == 0 || (idProvinciaUsuario == id_provincia && (idDistritoUsuario == 0 || idDistritoUsuario == id_distrito))) {
                administrarAlertasDAO.guardarNotificacion(usuario_responsable, usuarioMed.getId_usuario(), mensaje);
            }
        }
    }

    @Override
    public boolean generarCobroSaldoAFavor(int anio, int mes, int id_provincia, int id_distrito, int id_ciclo, String usuario_responsable) throws Exception {
        Session s = null;
        boolean rpta = false;
        String cad = "";
        try {
            s = Sesion.getSesionComercial();
            //  cad = administrarReciboDAOLocal.generarCobroSaldoAFavor(dataSourceProceso, anio, mes, id_provincia, id_distrito, id_ciclo);
            List<TO_RecibosSaldoAFavor> listRecibosSaldoAFavor = administrarReciboDAOLocal.buscarRecibosCobroSaldoAFavor(s, anio, mes, id_provincia, id_distrito, id_ciclo);
            for (TO_RecibosSaldoAFavor reciboSaldoAFavor : listRecibosSaldoAFavor) {
                BigDecimal diferencia = reciboSaldoAFavor.getSaldoPendiente().subtract(reciboSaldoAFavor.getMontoRecibo());
                if (diferencia.compareTo(BigDecimal.ZERO) >= 0) {
                    verlog.debug("pagando recibo con saldo a favor " + reciboSaldoAFavor.getCorrRecFac());
                    rpta = pagarReciboFacturacionSaldoAFavor(s, reciboSaldoAFavor, diferencia);
                } else {
                }
            }

        } finally {
            Sesion.cerrarSession(s);
        }
        return rpta;
    }

    private boolean pagarReciboFacturacionSaldoAFavor(Session s, TO_RecibosSaldoAFavor torsaf, BigDecimal saldoPendiente) throws Exception {
        boolean rpta = false;
        try {
            String dniSupervisor = servicioUsuario.getDniUsuario();
            TbSupervisor tbSupervisor = getTbSupervisor_CheckOficinaCierre_Pago(s, dniSupervisor);

            TbReciboFacturacion tbReciboFacturacion = administrarReciboDAOLocal.buscarReciboFacturacion(s, torsaf.getCorrRecFac());
            Date now = Calendar.getInstance().getTime();
            tbReciboFacturacion.setIdEstadoReciboT(Short.parseShort(Parametro.IdEstadoPagoRF_CANCELADO.getVal())); //CANCELADO        
            tbReciboFacturacion.setFechaRegistroPago(now);
            tbReciboFacturacion.setFechaCancelado(now);
            tbReciboFacturacion.setIdUsuarioPago(dniSupervisor);
            tbReciboFacturacion.setIdProvinciaCancelado(tbSupervisor.getTbOficinaRecaudacion().getIdProvincia());
            tbReciboFacturacion.setIdDistritoCancelado(tbSupervisor.getTbOficinaRecaudacion().getIdDistrito());
            tbReciboFacturacion.setTbTipoPagoRecibo(new TbTipoPagoRecibo(Parametro.idTipoPagoRecibo_SALDO_A_FAVOR.getInt()));
            tbReciboFacturacion.setFlagCanceladoAnticipo(Boolean.TRUE);
            tbReciboFacturacion = getTbReciboFacturacion_Pago(tbReciboFacturacion, tbSupervisor);
            PagoCuotasConvenios pcc = getPagoCuotasConvenio(s, tbReciboFacturacion);
            TbRecaudacionDiaria tbRecaudacionDiaria = getTbRecaudacionDiaria_Pago(s, tbReciboFacturacion, tbSupervisor, false, null);
            administrarPagosLocal.pagarReciboFacturacion(s, tbReciboFacturacion, tbRecaudacionDiaria, pcc, null, true);
            verlog.debug("Actualizando saldo pendiente suministro " + torsaf.getNumInscripcion());
            TbSuministro tbSuministro = (TbSuministro) s.getNamedQuery("TbSuministro.findByNumInscripcion").setLong("numInscripcion", torsaf.getNumInscripcion()).uniqueResult();
            tbSuministro.setSaldoPendiente(saldoPendiente.doubleValue());
            s.update(tbSuministro);
            rpta = true;
        } catch (Exception ex) {
            verlog.warn(ex.getMessage(), ex);
            throw new Exception(ex.getMessage());
        }

        return rpta;

    }

    @Override
    public int buscarCantidadSuministros_a_Facturar(int anio, int mes, int id_provincia, int id_distrito, int id_ciclo) throws Exception {
        Session s = null;
        int cantidad = 0;
        try {
            s = Sesion.getSesionComercial();
            cantidad = administrarReciboDAOLocal.buscarCantidadSuministros_a_Facturar(s, anio, mes, id_provincia, id_distrito, id_ciclo);

        } finally {
            Sesion.cerrarSession(s);
        }

        return cantidad;
    }

    @Override
    public String eliminarPreFacturacion(int anio, int mes, int id_provincia, int id_distrito, int id_ciclo) throws Exception {
        String salida = "";
        TbPeriodoEstadoDistrito estadoDistrito;

        Session s = null;
        try {
            s = Sesion.getSesionComercial();
            salida = administrarReciboDAOLocal.eliminarHistoricoFacturacion(dataSource, anio, mes, id_provincia, id_distrito, id_ciclo);
            s = Sesion.getSesionComercial();
            estadoDistrito = (TbPeriodoEstadoDistrito) s.get(TbPeriodoEstadoDistrito.class, new TbPeriodoEstadoDistritoPK(anio, mes, id_provincia, id_distrito, id_ciclo));// new TbPeriodoEstadoDistrito(anio, mes, id_provincia, id_distrito, id_ciclo);
            estadoDistrito.setIdEstadoPrefacturacion(1);
            estadoDistrito.setPorcentajeAvanceProceso(0);
            TbHistoricoFacturacionTemporales facturacionTemporales = (TbHistoricoFacturacionTemporales) s.get(TbHistoricoFacturacionTemporales.class, new TbHistoricoFacturacionTemporalesPK(anio, mes, id_provincia, id_distrito, id_ciclo));
            if (facturacionTemporales != null) {
                s.delete(facturacionTemporales);
                s.flush();
            }
            administrarReciboDAOLocal.actualizarPeriodoEstadoDistrito(s, estadoDistrito);
        } finally {
            Sesion.cerrarSession(s);
        }

        return salida;
    }

    @Override
    public String[] buscarEstadoComercialDistrito(int anio, int mes, int id_provincia, int id_distrito, int id_ciclo) throws Exception {
        return administrarReciboDAOLocal.buscarEstadoComercialDistrito(dataSource, anio, mes, id_provincia, id_distrito, id_ciclo);
    }

    @Override
    public String[] buscarEstadoComercialDistritoParaPersonalizarMensajesRecibo(int anio, int mes, int id_provincia, int id_distrito, int id_ciclo) throws Exception {
        return administrarReciboDAOLocal.buscarEstadoComercialDistritoParaPersonalizarMensajesRecibo(dataSource, anio, mes, id_provincia, id_distrito, id_ciclo);
    }

    @Override
    public List<fa_TableBeanBinding_Importes_PreFacturacion> buscarImportesPreFacturacion(int anio, int mes, Long num_inscripcion) {
        Session s = null;
        List<fa_TableBeanBinding_Importes_PreFacturacion> lista = null;
        try {
            s = Sesion.getSesionComercial();
            lista = administrarReciboDAOLocal.buscarImportesPreFacturacion(s, anio, mes, num_inscripcion);
        } finally {
            Sesion.cerrarSession(s);
        }
        return lista;

    }
    private static Logger verlog = LoggerFactory.getLogger(AdministrarReciboBusiness.class);

    @Override
    public List buscarReciboFacturacionFlag(int anio, int mes, int id_provincia, int id_distrito, int id_ciclo) throws RuntimeException, Exception {
        List<fa_TableBeanBinding_Recibo_Facturacion_Flag> listaReciboFacturacionFlag = null;
        Session s = null;
        try {
            s = Sesion.getSesionComercial();
            listaReciboFacturacionFlag = administrarReciboDAOLocal.buscarReciboFacturacionFlag(s, anio, mes, id_provincia, id_distrito, id_ciclo);

//            if (listaReciboFacturacionFlag.size() > 0) {
//
            List<TbGrupo> listaGrupo = null;
            List<TbRutaReparto> listaRutaReparto = null;
            List<TbSecuenciaReparto> listaSecuenciaReparto = new ArrayList<TbSecuenciaReparto>();
//                listaGrupo = servicioListas.getListaGrupo();
//                listaRutaReparto = administrarSuministroDAOLocal.buscaRutasReparto(s, id_provincia, id_distrito);
//                if (listaRutaReparto.size() > 0) {
//                    for (TbRutaReparto aux : listaRutaReparto) {
//                        //verlog.debug("auxID: " + aux.getIdCorrRutaReparto());
//                        if (aux.getIdCorrRutaReparto() != null) {
//                            TbSecuenciaReparto tbSecuenciaReparto = administrarSuministroDAOLocal.buscarSecuenciaRepartoPorRutaReparto(s, aux.getIdCorrRutaReparto().intValue());
//                            if (tbSecuenciaReparto != null) {
//                                listaSecuenciaReparto.add(tbSecuenciaReparto);
//                            }
//                        }
//                    }
////                }
            List<TbReciboFacturacionCargos> listaReciboFacturacionCargosTodos = new ArrayList<TbReciboFacturacionCargos>();
            List<TablaBeanBinding_SeisUltimosConsumos> listaSeisUltimosConsumosTodos = new ArrayList<TablaBeanBinding_SeisUltimosConsumos>();
//                for (fa_TableBeanBinding_Recibo_Facturacion_Flag aux : listaReciboFacturacionFlag) {
//                    //cargos
//                    List<TbReciboFacturacionCargos> listaReciboFacturacionCargos=null;
//                    listaReciboFacturacionCargos= administrarReciboDAOLocal.buscarReciboFacturacionCargos(s, aux.getIdCorrRecfac());
//                    if(listaReciboFacturacionCargos!=null && listaReciboFacturacionCargos.size()>0){
//                        for (TbReciboFacturacionCargos auxCargos : listaReciboFacturacionCargos) {
//                            //auxSeis.setNumInscripcion(aux.getNumInscripcion());
//                            listaReciboFacturacionCargosTodos.add(auxCargos);
//                        }
//                    }
//                    //consumos
            List<TablaBeanBinding_SeisUltimosConsumos> listaSeisUltimosConsumos = null;
//                    listaSeisUltimosConsumos=beanBindingMedicionDAOLocal.getSeisUltimosConsumos(s, aux.getNumInscripcion());
//                    if(listaSeisUltimosConsumos!=null ||listaSeisUltimosConsumos.size()>0){
//                        for (TablaBeanBinding_SeisUltimosConsumos auxSeis : listaSeisUltimosConsumos) {
//                            auxSeis.setNumInscripcion(aux.getNumInscripcion());
//                            listaSeisUltimosConsumosTodos.add(auxSeis);
//                        }
//                    }
//                    //monto
//                    int parteEntera=0;
//                    String montoTotalTexto="";
//                    BigDecimal total=aux.getTotalPendiente();
//                    if(total!=null){
//                        parteEntera=total.intValue();
//                        double parteDecimal= total.doubleValue() -parteEntera;
//                        montoTotalTexto=NumerosALetrasScriptlet.convertirLetras(parteEntera)+" CON "+String.valueOf(parteDecimal).substring(2)+ "/100 SOLES";
//                        //verlog.debug("montoTexto: " + montoTotalTexto);
//                    }
//                    aux.setTotalTexto(montoTotalTexto);
//                }
//            SQLiteReciboFacturacionFlag.getInstance().guardar("f:/tempSQLite.sqlite", listaReciboFacturacionFlag, listaReciboFacturacionCargosTodos, listaGrupo, listaRutaReparto, listaSecuenciaReparto, listaSeisUltimosConsumosTodos);
//                SQLiteReciboFacturacionFlag.getInstance().abrir("tempSQLite.sqlite");
//            }
        } finally {
            Sesion.cerrarSession(s);
        }
        return new ArrayList<Object>();
        //return listaReciboFacturacionFlag;
    }

    @Override
    public String generar_nota_recibo_refacturado(Long num_inscripcion, int anio, int mes, int consumo_agua, int consumo_desague, BigDecimal consumo_area, String codUsuario, Long numSolicitud) throws Exception {
        Session s = null;
        String mensaje = null;
        try {
            s = Sesion.getSesionComercial();
            TbSuministro suministro = (TbSuministro) s.get(TbSuministro.class, num_inscripcion);
            if (suministro == null) throw new ExceptionComercial("SUMINISTRO NO ENCONTRADO");            
            int id_provincia = suministro.getIdProvincia();
            int id_distrito = suministro.getIdDistrito();
            int id_ciclo = suministro.getTbCiclo().getTbCicloPK().getIdCiclo();
            //s.close();
            mensaje = administrarReciboDAOLocal.generar_nota_recibo_refacturado_by_volumen(s, num_inscripcion, anio, mes, id_provincia, id_distrito, id_ciclo, consumo_agua, consumo_desague, consumo_area, codUsuario, numSolicitud);//Se agregó campo numSolicitud para emision de notas por Volumen
            TbNota tbNota = (TbNota) s.get(TbNota.class, Long.parseLong(mensaje));
            Date now = Calendar.getInstance().getTime();
            administrarReciboDAOLocal.registrarComportamientoComercialEmitirNota(s, tbNota, Parametro.IdAnexo_EMITIR_NOTA_REGULARIZACION_VOLUMEN, now);

        } finally {
            Sesion.cerrarSession(s);
        }
        return mensaje;
    }

    @Override
    public void refacturar_importes(Long num_inscripcion, int anio, int mes, Integer consumoNuevo, Integer consumoAnterior, String motivoRefacturacion) throws Exception {
        Session s = null;
        try {
            s = Sesion.getSesionComercial();
            TbSuministro suministro = (TbSuministro) s.get(TbSuministro.class, num_inscripcion);
            int id_provincia = suministro.getIdProvincia();
            int id_distrito = suministro.getIdDistrito();
            int id_ciclo = suministro.getTbCiclo().getTbCicloPK().getIdCiclo();
            administrarReciboDAOLocal.refacturar_importes(s, num_inscripcion, anio, mes, id_provincia, id_distrito, id_ciclo);
            registrarTbHistoricoRefacturacion(s, suministro, anio, mes, consumoNuevo, consumoAnterior, motivoRefacturacion);
        } finally {
            Sesion.cerrarSession(s);
        }
    }

    private void registrarTbHistoricoRefacturacion(Session s, TbSuministro suministro, int anio, int mes, Integer consumoNuevo, Integer consumoAnterior, String motivoRefacturacion) {
        TbHistoricoRefacturacion tbHistoricoRefacturacion = null;
        if (suministro != null) {
            Date fechaRefacturacion = new Date();
            TbPeriodo tbPeriodo = new TbPeriodo(anio, mes);
            tbHistoricoRefacturacion = new TbHistoricoRefacturacion();
            tbHistoricoRefacturacion.setDniUsuario(servicioUsuario.getDniUsuario());
            tbHistoricoRefacturacion.setTbSuministro(suministro);
            tbHistoricoRefacturacion.setFechaRefacturacion(fechaRefacturacion);
            tbHistoricoRefacturacion.setHoraRefacturacion(fechaRefacturacion);
            tbHistoricoRefacturacion.setTbPeriodo(tbPeriodo);
            tbHistoricoRefacturacion.setVolumenNuevo(consumoNuevo);
            tbHistoricoRefacturacion.setVolumenAnterior(consumoAnterior);
            tbHistoricoRefacturacion.setMotivoRefacturacion(motivoRefacturacion);
            s.persist(tbHistoricoRefacturacion);
            s.flush();
        }
    }

    @Override
    public void actualizar_consumos_suministro(Long num_inscripcion, int anio, int mes, int consumo_agua, int consumo_desague, BigDecimal consumo_area) throws Exception {
        try {
            administrarReciboDAOLocal.actualizar_consumos_suministro(dataSource, num_inscripcion, anio, mes, consumo_agua, consumo_desague, consumo_area);
        } finally {
        }
    }

    @Override
    public String bajarRecibosFacturacionParaImpresion(int id_provincia, int id_distrito, int id_ciclo, int anio, int mes, int idSector) {
        Session s = null;
        SQLiteRecibos sqlr = new SQLiteRecibos();
        StringBuilder archivo = null;
        TbDistrito tbDistritoImpresion = null;
        String nombreDistritoConcatenado = "";
        String nombreMes = "";
        String nombreCiclo = "";
        String nombreSector = "";
        String nombreArchivo = "";
        try {
            s = Sesion.getSesionComercial();
            tbDistritoImpresion = (TbDistrito) s.getNamedQuery("TbDistrito.findByIdProvinciaIdDistrito")
                    .setInteger("idProvincia", id_provincia)
                    .setInteger("idDistrito", id_distrito)
                    .uniqueResult();
            nombreDistritoConcatenado = obtenerNombreDistritoConcatenado(tbDistritoImpresion);
            nombreCiclo = "CICLO" + String.format("%02d", id_ciclo);
            nombreMes = sisgeco.seguridad.helper.Funciones.getNombreMes(mes);
            nombreArchivo = "recibos" + nombreDistritoConcatenado + nombreCiclo;
            if (idSector > 0) {
                nombreSector = "SECTOR" + String.format("%02d", idSector);
                nombreArchivo += nombreSector;
            }
            nombreArchivo += nombreMes + anio;
            archivo = new StringBuilder(this.dir_recibo + nombreArchivo);
            SimpleDateFormat sdf = new SimpleDateFormat("yyyy_MM_dd_HH_mm_ss");
            SimpleDateFormat sdf1 = new SimpleDateFormat("HH_mm_ss");
            Date miDate1 = Calendar.getInstance().getTime();
            archivo.append("_" + sdf1.format(miDate1));
            archivo.append(".sqlite");
            int totalRecibos = 0, limit = 10000;
            long offset = 0;
            long superaMaximoRegistrosPermitidos = 200000;
            double maximoPartes = 4.0;
            long cantidadRegistroSegunMaximoParte = 0;
            verlog.info("INICIO: " + sdf.format(new Date()));
            if (sqlr.preparar(archivo.toString())) {
                /////////////////////////////////////////////////////////////////
                /////////////////////////////////////////////////////////////////
                verlog.info("*********Consulta de Recibos*********");
                List<fac_TableBeanBinding_Baja_Recibo_Facturacion> listaRecibos = new ArrayList<fac_TableBeanBinding_Baja_Recibo_Facturacion>(1);
                listaRecibos = administrarReciboDAOLocal.BajarReciboFacturacion(s, anio, mes, id_provincia, id_distrito, id_ciclo, idSector);
                verlog.info("-->Total Recibos = " + (totalRecibos = listaRecibos.size()));
                sqlr.guardarReciboFacturacion(listaRecibos);
                registrarAccion(s, id_provincia, id_distrito, id_ciclo, anio, mes, listaRecibos.size());
                listaRecibos.clear();
                listaRecibos = null;
                /////////////////////////////////////////////////////////////////
                /////////////////////////////////////////////////////////////////
                verlog.info("*********Consulta de Cargos*********");
                List<fac_TableBeanBinding_Baja_Recibo_Facturacion_Cargos> listaCargos = new ArrayList<fac_TableBeanBinding_Baja_Recibo_Facturacion_Cargos>(1);
//                listaCargos = administrarReciboDAOLocal.BajarReciboFacturacionCargosDirecto(s, anio, mes, id_provincia, id_distrito, id_ciclo, idSector);
//                verlog.debug("-->Total Cargos = " + listaCargos.size());
//                sqlr.guardarReciboFacturacionCargos(listaCargos);
//                listaCargos.clear();
//                listaCargos = null;
                Long totalCargos = administrarReciboDAOLocal.BajarReciboFacturacionCargosCountPaginado(s, anio, mes, id_provincia, id_distrito, id_ciclo, idSector);
                verlog.info("-->Total Cargos = " + totalCargos);
                if (totalCargos <= superaMaximoRegistrosPermitidos) {
                    listaCargos = administrarReciboDAOLocal.BajarReciboFacturacionCargosDirecto(s, anio, mes, id_provincia, id_distrito, id_ciclo, idSector);
                    sqlr.guardarReciboFacturacionCargos(listaCargos);
                    listaCargos.clear();
                    listaCargos = null;
                } else {
                    cantidadRegistroSegunMaximoParte = Math.round(totalCargos / maximoPartes);
                    offset = 0;
                    limit = (int) cantidadRegistroSegunMaximoParte;
                    while (offset < totalCargos) {
                        listaCargos = administrarReciboDAOLocal.BajarReciboFacturacionCargosPaginado(s, anio, mes, id_provincia, id_distrito, id_ciclo, idSector, offset, limit);
                        sqlr.guardarReciboFacturacionCargos(listaCargos);
                        offset += limit;
                        listaCargos.clear();
                        listaCargos = null;
                        verlog.debug("listaCargos offset = " + offset);
                    }
                }

                /////////////////////////////////////////////////////////////////
                verlog.info("*********Consulta Datos1*********");
                offset = 0;
                List<fac_TableBeanBinding_Baja_Recibos_Datos1> listaDatos1 = new ArrayList<fac_TableBeanBinding_Baja_Recibos_Datos1>(1);
                listaDatos1 = administrarReciboDAOLocal.BajarReciboDatos1Directo(s, anio, mes, id_provincia, id_distrito, id_ciclo, idSector);
                verlog.info("---> Total Datos1 = " + listaDatos1.size());
                sqlr.guardarReciboFacturacionDatos1(listaDatos1);
                listaDatos1.clear();
                listaDatos1 = null;
//                Long totalDatos1 = administrarReciboDAOLocal.BajarReciboDatos1Count(s, anio, mes, id_provincia, id_distrito, id_ciclo, idSector);
//                verlog.info("---> Total Datos1 = " + totalDatos1);
//                while (offset < totalDatos1) {
//                    listaDatos1 = administrarReciboDAOLocal.BajarReciboDatos1(s, anio, mes, id_provincia, id_distrito, id_ciclo, idSector, offset, limit);
//                    sqlr.guardarReciboFacturacionDatos1(listaDatos1);
//                    offset += limit;
//                    listaDatos1.clear();
//                    listaDatos1 = null;
//                    verlog.debug("listaDatos1 offset = " + offset);
//                }

                /////////////////////////////////////////////////////////////////
                /////////////////////////////////////////////////////////////////
                verlog.info("*********Consulta Datos2*********");
                offset = 0;
                List<fac_TableBeanBinding_Baja_Recibos_Datos2> listaDatos2 = new ArrayList<fac_TableBeanBinding_Baja_Recibos_Datos2>(1);
                listaDatos2 = administrarReciboDAOLocal.BajarReciboDatos2Directo(s, anio, mes, id_provincia, id_distrito, id_ciclo, idSector);
                verlog.info("---> Total Datos2 = " + listaDatos2.size());
                sqlr.guardarReciboFacturacionDatos2(listaDatos2);
                listaDatos2.clear();
                listaDatos2 = null;
//                Long totalDatos2 = administrarReciboDAOLocal.BajarReciboDatos2Count(s, anio, mes, id_provincia, id_distrito, id_ciclo, idSector);
//                verlog.info("---> Total Datos2 = " + totalDatos2);
//                while (offset < totalDatos2) {
//                    listaDatos2 = administrarReciboDAOLocal.BajarReciboDatos2(s, anio, mes, id_provincia, id_distrito, id_ciclo, idSector, offset, limit);
//                    sqlr.guardarReciboFacturacionDatos2(listaDatos2);
//                    offset += limit;
//                    verlog.debug("listaDatos2 offset = " + offset);
//                    listaDatos2.clear();
//                    listaDatos2 = null;
//                }
                /////////////////////////////////////////////////////////////////
                /////////////////////////////////////////////////////////////////
                verlog.info("*********Consulta Datos3*********");
                List<fac_TableBeanBinding_Baja_Recibos_Datos3> listaDatos3 = new ArrayList<fac_TableBeanBinding_Baja_Recibos_Datos3>(1);
//                listaDatos3 = administrarReciboDAOLocal.BajarReciboDatos3Directo(s, anio, mes, id_provincia, id_distrito, id_ciclo, idSector);
//                verlog.debug("---> Total Datos3 = " + listaDatos3.size());
//                sqlr.guardarReciboFacturacionDatos3(listaDatos3);
//                listaDatos3.clear();
//                listaDatos3 = null;
                Long totalDatos3 = administrarReciboDAOLocal.BajarReciboDatos3Count(s, anio, mes, id_provincia, id_distrito, id_ciclo, idSector);
                verlog.info("---> Total Datos3 = " + totalDatos3);
                if (totalDatos3 <= superaMaximoRegistrosPermitidos) {
                    listaDatos3 = administrarReciboDAOLocal.BajarReciboDatos3Directo(s, anio, mes, id_provincia, id_distrito, id_ciclo, idSector);
                    sqlr.guardarReciboFacturacionDatos3(listaDatos3);
                    listaDatos3.clear();
                    listaDatos3 = null;
                } else {
                    cantidadRegistroSegunMaximoParte = Math.round(totalDatos3 / maximoPartes);
                    offset = 0;
                    limit = (int) cantidadRegistroSegunMaximoParte;
                    while (offset < totalDatos3) {
                        listaDatos3 = administrarReciboDAOLocal.BajarReciboDatos3(s, anio, mes, id_provincia, id_distrito, id_ciclo, idSector, offset, limit);
                        sqlr.guardarReciboFacturacionDatos3(listaDatos3);
                        offset += limit;
                        verlog.debug("listaDatos3 offset = " + offset);
                        listaDatos3.clear();
                        listaDatos3 = null;
                    }
                }

                /////////////////////////////////////////////////////////////////
                /////////////////////////////////////////////////////////////////
                verlog.info("*********Consulta Datos4*********");
                offset = 0;
                List<fac_TableBeanBinding_Baja_Recibos_Datos4> listaDatos4 = new ArrayList<fac_TableBeanBinding_Baja_Recibos_Datos4>(1);
                listaDatos4 = administrarReciboDAOLocal.BajarReciboDatos4Directo(s, anio, mes, id_provincia, id_distrito, id_ciclo, idSector);
                verlog.info("---> Total Datos4 = " + listaDatos4.size());
                sqlr.guardarReciboFacturacionDatos4(listaDatos4);
                listaDatos4.clear();
                listaDatos4 = null;
//                Long totalDatos4 = administrarReciboDAOLocal.BajarReciboDatos4Count(s, anio, mes, id_provincia, id_distrito, id_ciclo, idSector);
//                verlog.info("---> Total Datos4 = " + totalDatos4);
//                while (offset < totalDatos4) {
//                    listaDatos4 = administrarReciboDAOLocal.BajarReciboDatos4(s, anio, mes, id_provincia, id_distrito, id_ciclo, idSector, offset, limit);
//                    sqlr.guardarReciboFacturacionDatos4(listaDatos4);
//                    offset += limit;
//                    verlog.debug("listaDatos4 offset = " + offset);
//                    listaDatos4.clear();
//                    listaDatos4 = null;
//                }
                /////////////////////////////////////////////////////////////////
                /////////////////////////////////////////////////////////////////
                TbDistrito tbDistrito = (TbDistrito) s.get(TbDistrito.class, (Serializable) new TbDistritoPK(id_provincia, id_distrito));
                Tb_Global global = new Tb_Global();
                global.setAnio(anio);
                global.setMes(mes);
                global.setId_provincia(id_provincia);
                global.setId_distrito(id_distrito);
                global.setCiclo(id_ciclo);
                global.setDesc_provincia(tbDistrito.getTbProvincia().getDescripcionProvincia());
                global.setDesc_distrito(tbDistrito.getDescripcionDistrito());
                global.setTotal_recibos(totalRecibos);
                sqlr.guardarGlobal(global);
                /////////////////////////////////////////////////////////////////
                List<fac_TableBeanBinding_Baja_Recibos_Grupos> BajarReciboGrupos = administrarReciboDAOLocal.BajarReciboGrupos(s, id_provincia, id_distrito);
                List<fac_TableBeanBinding_Baja_Recibos_SectoresComerciales> BajarReciboSectoresComerciales = administrarReciboDAOLocal.BajarReciboSectoresComerciales(s, id_provincia, id_distrito, idSector);
                List<fac_TableBeanBinding_Baja_Recibos_RutasReparto> BajarReciboRutasReparto = administrarReciboDAOLocal.BajarReciboRutasReparto(s, id_provincia, id_distrito, idSector);
                verlog.info("Total Grupos = " + BajarReciboGrupos.size());
                sqlr.guardarReciboFacturacionGrupos(BajarReciboGrupos);
                verlog.info("Total Sectores Comerciales = " + BajarReciboSectoresComerciales.size());
                sqlr.guardarReciboFacturacionSectoresComerciales(BajarReciboSectoresComerciales);
                verlog.info("Total Rutas Reparto = " + BajarReciboRutasReparto.size());
                sqlr.guardarReciboFacturacionRutasReparto(BajarReciboRutasReparto);

                verlog.info("Consulta de Desagüe industrial facturado");
                List<fac_TableBeanBinding_Baja_Desague_Industrial_Facturado> listaDesagueIndustrialFacturado = administrarReciboDAOLocal.bajarDesagueIndustrialFacturado(s, anio, mes, id_provincia, id_distrito, id_ciclo, idSector);
                verlog.info("Total Desagüe industrial facturado = " + listaDesagueIndustrialFacturado.size());
                sqlr.guardarDesagueIndustrialFacturado(listaDesagueIndustrialFacturado);

//                verlog.info("Consulta de Caritas Suministro");
//                List<fac_TableBeanBinding_Baja_Caritas_Suministro> listaCaritasSuministro = administrarReciboDAOLocal.BajarReciboCaritasSuministroDirecto(s, anio, mes, id_provincia, id_distrito, id_ciclo, idSector);
//                verlog.info("Total Caritas Suministro = " + listaCaritasSuministro.size());
//                sqlr.guardarCaritasSuministro(listaCaritasSuministro);
                verlog.info("Consulta QR VISA Suministro");
                List<fac_TableBeanBinding_Baja_QR_Visa_Suministro> listaQRVisaSuministro = administrarReciboDAOLocal.BajarReciboQRVisaSuministroDirecto(s, anio, mes, id_provincia, id_distrito, id_ciclo, idSector);
                verlog.info("Total QR VISA Suministro = " + listaQRVisaSuministro.size());
                sqlr.guardarCodigoQRVisauministro(listaQRVisaSuministro);
                /////////////////////////////////////////////////////////////////
                verlog.info("Generando Ruteador...");
                sqlr.generarRuteador();
                verlog.info("FIN: " + sdf.format(new Date()));
            }
        } catch (Exception e) {
            verlog.warn("Excepcion-->bajarRecibosFacturacionParaImpresion", e);
            archivo = null;
        } finally {
            Sesion.cerrarSession(s);
            sqlr.desconectar();
            sqlr = null;
        }

        return archivo != null ? archivo.toString() : null;
    }

    @Override
    public String bajarRecibosFacturacionParaImpresionBancos(int id_provincia, int id_distrito, int id_ciclo, int anio, int mes) {
        Session s = null;
        SQLiteRecibosParaBancos sqlr = new SQLiteRecibosParaBancos();
        StringBuilder archivo = null;
        try {
            archivo = new StringBuilder(this.dir_recibo + "recibosBancos");
            SimpleDateFormat sdf = new SimpleDateFormat("yyyy_MM_dd_HH_mm_ss");
            Date miDate = Calendar.getInstance().getTime();
            archivo.append(sdf.format(miDate));
            archivo.append(".sqlite");
            int totalRecibos = 0, limit = 10000;
            long offset = 0;
            verlog.debug("inicio en " + Calendar.getInstance().getTimeInMillis());
            if (sqlr.preparar(archivo.toString())) {
                s = Sesion.getSesionComercial();
                /////////////////////////////////////////////////////////////////
                /////////////////////////////////////////////////////////////////
                verlog.debug("Consulta de Recibos");
                List<fac_TableBeanBinding_Baja_Recibo_Facturacion_Para_Bancos> listaRecibos = new ArrayList<fac_TableBeanBinding_Baja_Recibo_Facturacion_Para_Bancos>();
                listaRecibos = s.getNamedQuery("fac_TableBeanBinding_Baja_Recibo_Facturacion_Para_Bancos.bajarRecibosBancos").
                        setInteger(0, anio).
                        setInteger(1, mes).
                        setInteger(2, id_provincia).
                        setInteger(3, id_distrito).
                        setInteger(4, id_ciclo).
                        list();
                verlog.debug("-->Total Recibos = " + (totalRecibos = listaRecibos.size()));
                sqlr.guardarReciboFacturacion(listaRecibos);
                listaRecibos.clear();
                listaRecibos = null;
                /////////////////////////////////////////////////////////////////
                verlog.debug("finalizo en " + Calendar.getInstance().getTimeInMillis());
            }
        } catch (Exception e) {
            verlog.warn("Excepcion-->bajarRecibosFacturacionParaImpresionBancos", e);
            archivo = null;
        } finally {
            Sesion.cerrarSession(s);
            sqlr.desconectar();
            sqlr = null;
        }

        return archivo != null ? archivo.toString() : null;
    }

    /*
     @Override
     public RecibosFacturacionCobradosPorBancosObservados LeerRecibosFacturacionCobradosPorBancos(SubirFicheroRecibosFacturacionCanceladosEnBancos subirFicheroRecibosFacturacionCanceladosEnBancos) throws Exception {
     Session s = null;
     SQLiteRecibosParaBancos sqlr = new SQLiteRecibosParaBancos();
     StringBuilder archivo = null;
     RecibosFacturacionCobradosPorBancosObservados recibosFacturacionCobradosPorBancosObservados = null;
     try {
     archivo = new StringBuilder(this.dir_recibo + subirFicheroRecibosFacturacionCanceladosEnBancos.getNombreNeoFile());
     if (sqlr.prepararParaConsultar(archivo.toString())) {
     s = Sesion.getSesionComercial();
     /////////////////////////////////////////////////////////////////
     /////////////////////////////////////////////////////////////////
     verlog.debug("Consulta de Recibos");
     List<RecibosFacturacionCobradosPorBancos> lista = sqlr.obtenerReciboFacturacionCobradosPorBanco();
     if (lista != null && !lista.isEmpty()) {
     recibosFacturacionCobradosPorBancosObservados = new RecibosFacturacionCobradosPorBancosObservados();
     ArrayList<RecibosFacturacionCobradosPorBancosRechazados> listaRecibosObservados = new ArrayList<RecibosFacturacionCobradosPorBancosRechazados>(1);
     for (RecibosFacturacionCobradosPorBancos temp : lista) {
     RecibosFacturacionCobradosPorBancosRechazados recibosFacturacionCobradosPorBancosRechazados = null;
     TbReciboFacturacion tbReciboFacturacion = null;
     if (temp.getIdCorrRecfac() != null) {
     tbReciboFacturacion = (TbReciboFacturacion) s.getNamedQuery("TbReciboFacturacion.findByIdCorrRecfac").setLong("idCorrRecfac", temp.getIdCorrRecfac()).uniqueResult();
     if (tbReciboFacturacion != null) {
     recibosFacturacionCobradosPorBancosRechazados = procesarReciboFacturacionCobradoPorBancos(s, temp, tbReciboFacturacion);
     } else {
     recibosFacturacionCobradosPorBancosRechazados = asignarRecibosFacturacionCobradosPorBancosRechazados(temp);
     recibosFacturacionCobradosPorBancosRechazados.setMotivoObservacion("RECIBO DE FACTURACION NO ENCONTRADO");
     }
     } else if (temp.getReccolSerie() != null && temp.getReccolCodigo() != null && temp.getReccolVerificacion() != null) {
     tbReciboFacturacion = (TbReciboFacturacion) s.getNamedQuery("TbReciboFacturacion.findBySerieCodigoVerificacion").setString("reccolSerie", temp.getReccolSerie()).setString("reccolCodigo", temp.getReccolCodigo()).setString("reccolVerificacion", temp.getReccolVerificacion()).uniqueResult();
     if (tbReciboFacturacion != null) {
     recibosFacturacionCobradosPorBancosRechazados = procesarReciboFacturacionCobradoPorBancos(s, temp, tbReciboFacturacion);
     } else {
     recibosFacturacionCobradosPorBancosRechazados = asignarRecibosFacturacionCobradosPorBancosRechazados(temp);
     recibosFacturacionCobradosPorBancosRechazados.setMotivoObservacion("RECIBO DE FACTURACION NO ENCONTRADO");
     }
     } else if (temp.getNumInscripcion() != null) {
     //Pendiente
     }
     if (recibosFacturacionCobradosPorBancosRechazados != null) {
     listaRecibosObservados.add(recibosFacturacionCobradosPorBancosRechazados);
     }
     }
     recibosFacturacionCobradosPorBancosObservados.setListaRecibosObservados(listaRecibosObservados);
     }

     }
     } catch (Exception e) {
     archivo = null;
     e.printStackTrace();
     throw e;
     } finally {
     Sesion.cerrarSession(s);
     sqlr.desconectar();
     sqlr = null;
     }

     return recibosFacturacionCobradosPorBancosObservados;
     }

     private RecibosFacturacionCobradosPorBancosRechazados asignarRecibosFacturacionCobradosPorBancosRechazados(RecibosFacturacionCobradosPorBancos recibosFacturacionCobradosPorBancos) {
     RecibosFacturacionCobradosPorBancosRechazados rechazado = new RecibosFacturacionCobradosPorBancosRechazados();
     rechazado.setCodigoCatastral(recibosFacturacionCobradosPorBancos.getCodigoCatastral());
     rechazado.setDni(recibosFacturacionCobradosPorBancos.getDni());
     rechazado.setFechaPago(recibosFacturacionCobradosPorBancos.getFechaPago());
     rechazado.setIdCorrRecfac(recibosFacturacionCobradosPorBancos.getIdCorrRecfac());
     rechazado.setNombreCompletoCliente(recibosFacturacionCobradosPorBancos.getNombreCompletoCliente());
     rechazado.setNumInscripcion(recibosFacturacionCobradosPorBancos.getNumInscripcion());
     rechazado.setReccolCodigo(recibosFacturacionCobradosPorBancos.getReccolCodigo());
     rechazado.setReccolSerie(recibosFacturacionCobradosPorBancos.getReccolSerie());
     rechazado.setReccolVerificacion(recibosFacturacionCobradosPorBancos.getReccolVerificacion());
     rechazado.setRuc(recibosFacturacionCobradosPorBancos.getRuc());
     rechazado.setTotalPendiente(recibosFacturacionCobradosPorBancos.getTotalPendiente());
     return rechazado;
     }
    
     @Override
     public RecibosFacturacionCobradosPorEntidadesFinancierasRechazados asignarRecibosFacturacionCobradosPorEntidadesFinancierasRechazados(Parametro entidadFinanciera, Object registroInterpretado) {
     RecibosFacturacionCobradosPorEntidadesFinancierasRechazados rechazado = new RecibosFacturacionCobradosPorEntidadesFinancierasRechazados();
     switch (entidadFinanciera) {
     case idEntidadFinanciera_BCP:
     RegistroInterpretadoBcp regBCP = (RegistroInterpretadoBcp) registroInterpretado;
     rechazado.setNumInscripcion(regBCP.getNumInscripcion());
     rechazado.setFechaVencimiento(regBCP.getFechaVencimiento());
     rechazado.setFechaPago(regBCP.getFechaPago());
     rechazado.setImpMora(regBCP.getnImpMora());
     rechazado.setImpPago(regBCP.getnImPago());
     rechazado.setImpTotalPago(regBCP.getnTotalPago());
     break;
     case idEntidadFinanciera_CMAC_PIURA:
     RegistroInterpretadoCajaPiura regCajaPiura = (RegistroInterpretadoCajaPiura) registroInterpretado;
     rechazado.setNumInscripcion(regCajaPiura.getNumInscripcion());
     rechazado.setFechaVencimiento(regCajaPiura.getFechaVencimiento());
     rechazado.setFechaPago(regCajaPiura.getFechaPago());
     rechazado.setImpMora(regCajaPiura.getnImpMora());
     rechazado.setImpPago(regCajaPiura.getnImPago());
     rechazado.setImpTotalPago(regCajaPiura.getnTotalPago());
     break;
     case idEntidadFinanciera_CMAC_SULLANA:
     RegistroInterpretadoCajaSullana regCajaSullana = (RegistroInterpretadoCajaSullana) registroInterpretado;
     rechazado.setNumInscripcion(regCajaSullana.getNumInscripcion());
     rechazado.setFechaPago(regCajaSullana.getFechaPago());
     rechazado.setImpMora(regCajaSullana.getnImpMora());
     rechazado.setImpPago(regCajaSullana.getnImPago());
     rechazado.setImpTotalPago(regCajaSullana.getnTotalPago());
     break;
     case idEntidadFinanciera_CONTINENTAL:
     RegistroInterpretadoContinental regContinental = (RegistroInterpretadoContinental) registroInterpretado;
     rechazado.setNumInscripcion(regContinental.getNumInscripcion());
     rechazado.setFechaPago(regContinental.getFechaPago());
     rechazado.setImpPago(regContinental.getnTotalPago());
     rechazado.setImpTotalPago(regContinental.getnTotalPago());
     break;
     case idEntidadFinanciera_SAGA_FALABELLA:
     RegistroInterpretadoSagaFalabella regSagaFalabella = (RegistroInterpretadoSagaFalabella) registroInterpretado;
     rechazado.setNumInscripcion(regSagaFalabella.getNumInscripcion());
     rechazado.setFechaVencimiento(regSagaFalabella.getFechaVencimiento());
     rechazado.setFechaPago(regSagaFalabella.getFechaPago());
     rechazado.setImpMora(regSagaFalabella.getnImpMora());
     rechazado.setImpPago(regSagaFalabella.getnImPago());
     rechazado.setImpTotalPago(regSagaFalabella.getnImPago());
     break;
     case idEntidadFinanciera_TELEFONICA:
     RegistroInterpretadoTelefonica regTelefonica = (RegistroInterpretadoTelefonica) registroInterpretado;
     rechazado.setNumInscripcion(regTelefonica.getNumInscripcion());
     rechazado.setFechaVencimiento(regTelefonica.getFechaVencimiento());
     rechazado.setFechaPago(regTelefonica.getFechaPago());
     rechazado.setImpMora(regTelefonica.getnImpMora());
     rechazado.setImpPago(regTelefonica.getnTotalPago());
     rechazado.setImpTotalPago(regTelefonica.getnTotalPago());
     break;
     }
     return rechazado;
     }

     private RecibosFacturacionCobradosPorBancosRechazados procesarReciboFacturacionCobradoPorBancos(Session s, RecibosFacturacionCobradosPorBancos recibosFacturacionCobradosPorBancos, TbReciboFacturacion tbReciboFacturacion) throws Exception {
     RecibosFacturacionCobradosPorBancosRechazados rechazado = null;
     int idEstadoReciboFacturacion = tbReciboFacturacion.getIdEstadoReciboT();

     if (!tbReciboFacturacion.getFlagSaneado()) {
     if (!tbReciboFacturacion.getFlagJudicial()) {
     if (!tbReciboFacturacion.getFlagCanceladoAnticipo()) {
     switch (idEstadoReciboFacturacion) {
     case 1://pendiente de pago
     if (tbReciboFacturacion.getTotalPendiente().equals(recibosFacturacionCobradosPorBancos.getTotalPendiente())) {
     //Pago Todo El recibo
     tbReciboFacturacion.setFechaCancelado(recibosFacturacionCobradosPorBancos.getFechaPago());
     System.out.println("***********recibosFacturacionCobradosPorBancos.getFechaPago(): " + recibosFacturacionCobradosPorBancos.getFechaPago());
     TbSupervisor tbSupervisor = getTbSupervisor_CheckOficinaCierre_Pago(s);
     tbReciboFacturacion = getTbReciboFacturacion_Pago(tbReciboFacturacion, tbSupervisor);
     PagoCuotasConvenios pcc = getPagoCuotasConvenio(s, tbReciboFacturacion);
     TbRecaudacionDiaria tbRecaudacionDiaria = getTbRecaudacionDiaria_Pago(s, tbReciboFacturacion, tbSupervisor, false);
     administrarPagosLocal.pagarReciboFacturacion(s, tbReciboFacturacion, tbRecaudacionDiaria, pcc);
     } else if (tbReciboFacturacion.getTotalPendiente().compareTo(recibosFacturacionCobradosPorBancos.getTotalPendiente()) < 0) {
     rechazado = (RecibosFacturacionCobradosPorBancosRechazados) recibosFacturacionCobradosPorBancos;
     rechazado.setMotivoObservacion("PAGO REALIZADO ES MAYOR A TOTAL PENDIENTE DE RECIBO");
     } else {
     rechazado = (RecibosFacturacionCobradosPorBancosRechazados) recibosFacturacionCobradosPorBancos;
     rechazado.setMotivoObservacion("PAGO REALIZADO ES MENOR A TOTAL PENDIENTE DE RECIBO");
     }
     break;
     case 2://recibo pagado
     if (tbReciboFacturacion.getTbTipoPagoRecibo() != null) {
     String fechaCancelado = (new Fecha(tbReciboFacturacion.getFechaCancelado())).getFecha();
     rechazado = asignarRecibosFacturacionCobradosPorBancosRechazados(recibosFacturacionCobradosPorBancos);
     if (tbReciboFacturacion.getTbTipoPagoRecibo().getIdCorrTipoPagoRecibo() != Parametro.idTipoPagoRecibo_TRANSFERENCIA_ELECTRONICA.getInt()) {
     rechazado.setMotivoObservacion("EL RECIBO YA HA SIDO CANCELADO EL " + fechaCancelado + ". MODALIDAD DE PAGO: " + tbReciboFacturacion.getTbTipoPagoRecibo().getDescripcion());
     registrarPagosDobles(s, tbReciboFacturacion);

     } else {
     String fechaPagadoEnBancos = new Fecha(recibosFacturacionCobradosPorBancos.getFechaPago()).getFecha();
     if (fechaCancelado.equals(fechaPagadoEnBancos)) {
     rechazado.setMotivoObservacion("EL RECIBO YA HA SIDO PROCESADO ANTERIORMENTE. FECHA DE PROCESO: " + new Fecha(tbReciboFacturacion.getFechaRegistroPago()).getFecha() + ".");
     } else {
     rechazado.setMotivoObservacion("EL RECIBO YA HA SIDO CANCELADO EL " + fechaCancelado + ". MODALIDAD DE PAGO: " + tbReciboFacturacion.getTbTipoPagoRecibo().getDescripcion());
     registrarPagosDobles(s, tbReciboFacturacion);
     }
     }
     }

     break;
     case 3:
     rechazado = asignarRecibosFacturacionCobradosPorBancosRechazados(recibosFacturacionCobradosPorBancos);
     rechazado.setMotivoObservacion("ESTADO DEL RECIBO: " + Parametro.IdEstadoPagoRF_ANULADO.getDescripcion());
     break;
     case 4:
     rechazado = asignarRecibosFacturacionCobradosPorBancosRechazados(recibosFacturacionCobradosPorBancos);
     rechazado.setMotivoObservacion("ESTADO DEL RECIBO: " + Parametro.IdEstadoPagoRF_EXONERADO.getDescripcion());
     break;
     case 5:
     rechazado = asignarRecibosFacturacionCobradosPorBancosRechazados(recibosFacturacionCobradosPorBancos);
     rechazado.setMotivoObservacion("ESTADO DEL RECIBO: " + Parametro.IdEstadoPagoRF_EN_NOTA_CREDITO.getDescripcion());
     break;
     case 6:
     rechazado = asignarRecibosFacturacionCobradosPorBancosRechazados(recibosFacturacionCobradosPorBancos);
     rechazado.setMotivoObservacion("ESTADO DEL RECIBO: " + Parametro.IdEstadoPagoRF_EN_NOTA_DEBITO.getDescripcion());
     break;
     case 7:
     rechazado = asignarRecibosFacturacionCobradosPorBancosRechazados(recibosFacturacionCobradosPorBancos);
     rechazado.setMotivoObservacion("ESTADO DEL RECIBO: " + Parametro.IdEstadoPagoRF_PAGO_PARCIAL_CONVENIO.getDescripcion());
     break;
     case 8:
     rechazado = asignarRecibosFacturacionCobradosPorBancosRechazados(recibosFacturacionCobradosPorBancos);
     rechazado.setMotivoObservacion("ESTADO DEL RECIBO: " + Parametro.IdEstadoPagoRF_PAGO_TOTAL_CONVENIO.getDescripcion());
     break;
     case 9:
     rechazado = asignarRecibosFacturacionCobradosPorBancosRechazados(recibosFacturacionCobradosPorBancos);
     rechazado.setMotivoObservacion("ESTADO DEL RECIBO: " + Parametro.IdEstadoPagoRF_PENDIENTE_CONVENIO.getDescripcion());
     break;
     case 10:
     rechazado = asignarRecibosFacturacionCobradosPorBancosRechazados(recibosFacturacionCobradosPorBancos);
     rechazado.setMotivoObservacion("ESTADO DEL RECIBO: " + Parametro.IdEstadoPagoRF_PAGO_CREDITO.getDescripcion());
     break;
     case 11:
     rechazado = asignarRecibosFacturacionCobradosPorBancosRechazados(recibosFacturacionCobradosPorBancos);
     rechazado.setMotivoObservacion("ESTADO DEL RECIBO: " + Parametro.IdEstadoPagoRF_PAGO_DEBITO.getDescripcion());
     break;
     case 12:
     rechazado = asignarRecibosFacturacionCobradosPorBancosRechazados(recibosFacturacionCobradosPorBancos);
     rechazado.setMotivoObservacion("ESTADO DEL RECIBO: " + Parametro.IdEstadoPagoRF_RECLAMO.getDescripcion());
     break;
     }
     } else {
     rechazado.setMotivoObservacion("RECIBO SE ENCUENTRA CANCELADO EN ANTICIPO");
     }
     } else {
     rechazado.setMotivoObservacion("RECIBO SE ENCUENTRA EN PROCESO JUDICIAL");
     }
     } else {
     rechazado.setMotivoObservacion("RECIBO SE ENCUENTRA EN SANEAMIENTO");
     }
     return rechazado;
     }
    
     @Override
     public RecibosFacturacionCobradosPorEntidadesFinancierasRechazados procesarReciboFacturacionCobradoPorEntidadesFinancieras(Session s, Parametro entidadFinanciera, String planillaEntidadFinanciera, Object registroInterpretado, TbReciboFacturacion tbReciboFacturacion) throws Exception {
     RecibosFacturacionCobradosPorEntidadesFinancierasRechazados rechazado = null;
     Parametro estadoReciboFacturacion = Parametro.getEstadoPagoRF(tbReciboFacturacion.getIdEstadoReciboT());
     Date fechaPagoRegistro = null;
     switch (entidadFinanciera) {
     case idEntidadFinanciera_BCP:
     RegistroInterpretadoBcp regBCP = (RegistroInterpretadoBcp) registroInterpretado;
     fechaPagoRegistro = regBCP.getFechaPago();
     break;
     case idEntidadFinanciera_CMAC_PIURA:
     RegistroInterpretadoCajaPiura regCajaPiura = (RegistroInterpretadoCajaPiura) registroInterpretado;
     fechaPagoRegistro = regCajaPiura.getFechaPago();
     break;
     case idEntidadFinanciera_CMAC_SULLANA:
     RegistroInterpretadoCajaSullana regCajaSullana = (RegistroInterpretadoCajaSullana) registroInterpretado;
     fechaPagoRegistro = regCajaSullana.getFechaPago();
     break;
     case idEntidadFinanciera_CONTINENTAL:
     RegistroInterpretadoContinental regContinental = (RegistroInterpretadoContinental) registroInterpretado;
     fechaPagoRegistro = regContinental.getFechaPago();
     break;
     case idEntidadFinanciera_SAGA_FALABELLA:
     RegistroInterpretadoSagaFalabella regSagaFalabella = (RegistroInterpretadoSagaFalabella) registroInterpretado;
     fechaPagoRegistro = regSagaFalabella.getFechaPago();
     break;
     case idEntidadFinanciera_TELEFONICA:
     RegistroInterpretadoTelefonica regTelefonica = (RegistroInterpretadoTelefonica) registroInterpretado;
     fechaPagoRegistro = regTelefonica.getFechaPago();
     break;
     }
     if (!tbReciboFacturacion.getFlagSaneado()) {
     if (!tbReciboFacturacion.getFlagJudicial()) {
     if (!tbReciboFacturacion.getFlagCanceladoAnticipo()) {
     switch (estadoReciboFacturacion) {
     case IdEstadoPagoRF_PENDIENTE://pendiente de pago
     //Pago Todo El recibo
     tbReciboFacturacion.setFechaCancelado(fechaPagoRegistro);
     verlog.debug("***********recibosFacturacionCobradosPorBancos.getFechaPago(): " + fechaPagoRegistro);
     TbSupervisor tbSupervisor = getTbSupervisor_CheckOficinaCierre_Pago(s);
     tbReciboFacturacion = getTbReciboFacturacion_Pago(tbReciboFacturacion, tbSupervisor);
     PagoCuotasConvenios pcc = getPagoCuotasConvenio(s, tbReciboFacturacion);
     TbRecaudacionDiaria tbRecaudacionDiaria = getTbRecaudacionDiaria_Pago(s, tbReciboFacturacion, tbSupervisor, false);
     tbRecaudacionDiaria.setFecha(new Fecha().getDate());
     tbRecaudacionDiaria.setIdEntidadFinanciera((short) entidadFinanciera.getInt());
     tbRecaudacionDiaria.setPlanillaEntidadFinanciera(planillaEntidadFinanciera);
     pagarReciboEntidadFinanciera(s, tbReciboFacturacion, tbRecaudacionDiaria, pcc);
     verlog.debug("Recibo "+tbReciboFacturacion.getIdCorrRecfac()+" ha sido pagado satisfactoriamente");
     break;
     case IdEstadoPagoRF_CANCELADO://recibo pagado
     if (tbReciboFacturacion.getTbTipoPagoRecibo() != null) {
     String fechaCancelado = (new Fecha(tbReciboFacturacion.getFechaCancelado())).getFecha();
     rechazado = asignarRecibosFacturacionCobradosPorEntidadesFinancierasRechazados(entidadFinanciera, registroInterpretado);
     if (tbReciboFacturacion.getTbTipoPagoRecibo().getIdCorrTipoPagoRecibo() != Parametro.idTipoPagoRecibo_TRANSFERENCIA_ELECTRONICA.getInt()) {
     rechazado.setMotivoObservacion("EL RECIBO YA HA SIDO CANCELADO EL " + fechaCancelado + ". MODALIDAD DE PAGO: " + tbReciboFacturacion.getTbTipoPagoRecibo().getDescripcion());
     registrarPagosDobles(s, tbReciboFacturacion);

     } else {
     String fechaPagadoEnBancos = new Fecha(fechaPagoRegistro).getFecha();
     if (fechaCancelado.equals(fechaPagadoEnBancos)) {
     rechazado.setMotivoObservacion("EL RECIBO YA HA SIDO PROCESADO ANTERIORMENTE. FECHA DE PROCESO: " + new Fecha(tbReciboFacturacion.getFechaRegistroPago()).getFecha() + ".");
     } else {
     rechazado.setMotivoObservacion("EL RECIBO YA HA SIDO CANCELADO EL " + fechaCancelado + ". MODALIDAD DE PAGO: " + tbReciboFacturacion.getTbTipoPagoRecibo().getDescripcion());
     registrarPagosDobles(s, tbReciboFacturacion);
     }
     }
     }
     break;
     default:
     rechazado = asignarRecibosFacturacionCobradosPorEntidadesFinancierasRechazados(entidadFinanciera, registroInterpretado);
     rechazado.setMotivoObservacion("ESTADO DEL RECIBO: " + estadoReciboFacturacion.getDescripcion());
     break;
     }
     } else {
     rechazado.setMotivoObservacion("RECIBO SE ENCUENTRA CANCELADO EN ANTICIPO");
     }
     } else {
     rechazado.setMotivoObservacion("RECIBO SE ENCUENTRA EN PROCESO JUDICIAL");
     }
     } else {
     rechazado.setMotivoObservacion("RECIBO SE ENCUENTRA EN SANEAMIENTO");
     }
     return rechazado;
     }
     */

    @Override
    public void pagarRecibosFacturacionPorEntidadFinanciera(String idEntidadFinancieraT, String planillaEntidadFinanciera, List<TO_PagoReciboEntidadFinanciera> listRecibos) throws Exception {
        Session s = null;
        Transaction tx = null;
        Long idCorrTicket, numeroAsiento;
        Fecha now;
        BigDecimal montoCaja;
        BigDecimal montoRedondeo;
        TbReciboFacturacion recAux;
        TbPlanillaBancos planillaBco;
        try {
            String dniRecaudador = servicioUsuario.getDniUsuario();
            s = Sesion.getSesionComercial();
            /*INICIO:VERIFCANDO SI ARHCIVO YA HA SIDO PROCESADO*/
            planillaBco = tbPlanillaBancosFacadeLocal.buscarXIdEntFinAndNombre(s, idEntidadFinancieraT, planillaEntidadFinanciera);
            verificarPlanillaBco(planillaEntidadFinanciera, planillaBco);
            /*FIN:VERIFCANDO SI ARHCIVO YA HA SIDO PROCESADO*/
            TbSupervisor tbSupervisor = getTbSupervisor_CheckOficinaCierre_Pago(s, dniRecaudador);
            List<TbPlanillaBancosDetalle> detallesBco = new ArrayList<TbPlanillaBancosDetalle>(planillaBco.getTbPlanillaBancosDetalleCollection());
            Collections.sort(detallesBco, new Comparator<TbPlanillaBancosDetalle>() {
                @Override
                public int compare(TbPlanillaBancosDetalle o1, TbPlanillaBancosDetalle o2) {
                    return (int) (o1.getNumInscripcion() - o2.getNumInscripcion());
                }
            });
            Collections.sort(listRecibos, new Comparator<TO_PagoReciboEntidadFinanciera>() {
                @Override
                public int compare(TO_PagoReciboEntidadFinanciera o1, TO_PagoReciboEntidadFinanciera o2) {
                    return (int) (o1.getNumInscripcion() - o2.getNumInscripcion());
                }
            });
            if (!detallesBco.isEmpty()) {
                for (TbPlanillaBancosDetalle bcoDet : detallesBco) {
                    if (!bcoDet.getFlagProcesadoCompleto() && bcoDet.getMontoActual().compareTo(BigDecimal.ZERO) > 0) {
                        List<TO_PagoReciboEntidadFinanciera> recSum = getRecibosPagarBcoXSuministro(bcoDet.getNumInscripcion(), listRecibos);
                        if (!recSum.isEmpty()) {
                            numeroAsiento = administrarPagosLocal.generarNumeroAsientoGeneral(s);
                            montoCaja = BigDecimal.ZERO;
                            montoRedondeo = BigDecimal.ZERO;
                            idCorrTicket = null;
                            recAux = null;
                            tx = s.beginTransaction();
                            tx.begin();
                            for (TO_PagoReciboEntidadFinanciera pagoRecibo : recSum) {
                                TbReciboFacturacion tbReciboFacturacion = (TbReciboFacturacion) s.getNamedQuery("TbReciboFacturacion.findByIdCorrRecfac")
                                        .setLong("idCorrRecfac", pagoRecibo.getIdCorrRecFac()).uniqueResult();
                                if (tbReciboFacturacion != null) {
                                    recAux = recAux == null ? tbReciboFacturacion : recAux;
                                    Parametro estadoReciboFacturacion = Parametro.getEstadoPagoRF(tbReciboFacturacion.getIdEstadoReciboT());
                                    if (!tbReciboFacturacion.getFlagSaneado() && !tbReciboFacturacion.getFlagJudicial() && !tbReciboFacturacion.getFlagCanceladoAnticipo()) {
                                        switch (estadoReciboFacturacion) {
                                            case IdEstadoPagoRF_PENDIENTE://pendiente de pago
                                                //Pagar Todo El recibo  
                                                tbReciboFacturacion.setFechaCancelado(new Fecha(pagoRecibo.getFechaPago()).getDate());
                                                tbReciboFacturacion = getTbReciboFacturacion_Pago(tbReciboFacturacion, tbSupervisor);
                                                PagoCuotasConvenios pcc = getPagoCuotasConvenio(s, tbReciboFacturacion);
                                                TbRecaudacionDiaria tbRecaudacionDiaria = getTbRecaudacionDiaria_Pago(s, tbReciboFacturacion, tbSupervisor, false, idCorrTicket);
                                                now = new Fecha();
                                                if ((pagoRecibo.getMontoRedondeo()).doubleValue() == (-0.05)) {
                                                    tbRecaudacionDiaria.setMontoRecaudado(pagoRecibo.getMonto());
                                                    tbRecaudacionDiaria.setMontoRedondeo(pagoRecibo.getMontoRedondeo());
                                                    montoRedondeo = montoRedondeo.add((pagoRecibo.getMontoRedondeo()).setScale(2, BigDecimal.ROUND_HALF_UP));
                                                }
                                                tbRecaudacionDiaria.setFecha(now.getDate());
                                                tbRecaudacionDiaria.setHora(now.getDate());
                                                tbRecaudacionDiaria.setIdEntidadFinanciera(Short.valueOf(idEntidadFinancieraT));
                                                tbRecaudacionDiaria.setPlanillaEntidadFinanciera(planillaEntidadFinanciera);
                                                pagarReciboEntidadFinanciera(s, tbReciboFacturacion, tbRecaudacionDiaria, pcc, numeroAsiento);
                                                pagoRecibo.setFlagPago(Boolean.TRUE);
                                                idCorrTicket = tbRecaudacionDiaria.getIdCorrTicket();
                                                montoCaja = montoCaja.add((tbRecaudacionDiaria.getMontoRecaudado()).setScale(2, BigDecimal.ROUND_HALF_UP));
                                                break;
                                            default:
                                                break;
                                        }
                                    }
                                }
                            }
                            if (recAux != null) {
                                if (recSum.size() == 1) { //Hay que identificar si es un documento unico o multiples
                                    administrarPagosLocal.registrarAsientoCajaPorPagoDocumento(s, 1, Parametro.idTipoDocumentoSustentoRF_ASIENTOS_CONTABLES.getInt(),
                                            recAux.getReccolSerie(), recAux.getReccolCodigo(), recAux.getReccolVerificacion(),
                                            montoCaja, recAux.getTbSuministro().getIdProvincia(), recAux.getTbSuministro().getIdDistrito(), bcoDet.getNumInscripcion(), numeroAsiento,
                                            recAux.getIdProvinciaCancelado(), recAux.getIdDistritoCancelado());
                                    if (montoRedondeo.compareTo(BigDecimal.ZERO) < 0) {
                                        administrarPagosLocal.registrarAsientoRedondeoEnCobranza(s, 1, Parametro.idTipoDocumentoSustentoRF_ASIENTOS_CONTABLES.getInt(),
                                                recAux.getReccolSerie(), recAux.getReccolCodigo(), recAux.getReccolVerificacion(),
                                                montoRedondeo.abs(), recAux.getTbSuministro().getIdProvincia(), recAux.getTbSuministro().getIdDistrito(), bcoDet.getNumInscripcion(), numeroAsiento,
                                                recAux.getIdProvinciaCancelado(), recAux.getIdDistritoCancelado());
                                    }
                                } else {
                                    administrarPagosLocal.registrarAsientoCajaPorPagoDocumento(s, 1, -1,
                                            "", "", "", montoCaja, recAux.getTbSuministro().getIdProvincia(), recAux.getTbSuministro().getIdDistrito(), bcoDet.getNumInscripcion(),
                                            numeroAsiento, recAux.getIdProvinciaCancelado(), recAux.getIdDistritoCancelado());
                                    if (montoRedondeo.compareTo(BigDecimal.ZERO) < 0) {
                                        administrarPagosLocal.registrarAsientoRedondeoEnCobranza(s, 1, -1,
                                                "", "", "", montoRedondeo.abs(), recAux.getTbSuministro().getIdProvincia(), recAux.getTbSuministro().getIdDistrito(), bcoDet.getNumInscripcion(),
                                                numeroAsiento, recAux.getIdProvinciaCancelado(), recAux.getIdDistritoCancelado());
                                    }
                                }

                                DAOTbAsientosContables.actualizarAsientoContableRecaudacionTicket(s, idCorrTicket, numeroAsiento);
                            }
                            actualizarDetallePlanillaBco(s, montoCaja, bcoDet);
                            tx.commit();
                            if (listRecibos.isEmpty()) {
                                break;
                            }
                        }
                    }
                }
                /*INICIO:VERIFICAR SI PLANILLA SE PROCESO COMPLETA*/
                if (listRecibos.isEmpty()) {
                    actualizarPlanillaBco(s, planillaBco);
                }
                /*FIN:VERIFICAR SI PLANILLA SE PROCESO COMPLETA*/
            }
        } catch (ExceptionAdministrarPagos e) {
            verlog.warn("AdministrarRecibosBusiness, pagarReciboEntidadFinanciera-------->" + e.getMessage());
            if (tx != null) {
                tx.rollback();
            }
            throw e;
        } catch (Exception e) {
            verlog.warn("AdministrarRecibosBusiness, pagarReciboEntidadFinanciera-------->" + e.getMessage());
            if (tx != null) {
                tx.rollback();
            }
            throw new RuntimeException(e.getMessage());
        } finally {
            Sesion.cerrarSession(s);
        }
    }

    private void pagarReciboEntidadFinanciera(Session s, TbReciboFacturacion tbReciboFacturacion, TbRecaudacionDiaria tbRecaudacionDiaria, PagoCuotasConvenios pcc, Long numeroAsiento) {
//        Transaction tx = null;
        try {
//            tx = s.beginTransaction();
//            tx.begin();                        
            administrarPagosLocal.pagarReciboFacturacion(s, tbReciboFacturacion, tbRecaudacionDiaria, pcc, numeroAsiento, true);
//            administrarPagosLocal.registrarAsientoCajaPorPagoDocumento(s, 1,Parametro.idTipoDocumentoSustentoRF_ASIENTOS_CONTABLES.getInt(),
//                            tbReciboFacturacion.getReccolSerie(), tbReciboFacturacion.getReccolCodigo(), tbReciboFacturacion.getReccolVerificacion(), tbRecaudacionDiaria.getMontoRecaudado(), tbReciboFacturacion.getIdProvincia(), tbReciboFacturacion.getIdDistrito(), tbReciboFacturacion.getTbSuministro().getNumInscripcion(), numeroAsiento, tbReciboFacturacion.getIdProvinciaCancelado(), tbReciboFacturacion.getIdDistritoCancelado());            
//            tx.commit();
        } catch (ExceptionAdministrarPagos e) {
            verlog.warn("AdministrarRecibosBusiness, pagarReciboEntidadFinanciera-------->" + e.getMessage());
//            if (tx != null) {
//                tx.rollback();
//            }
//            throw e;
        } catch (Exception e) {
            verlog.warn("AdministrarRecibosBusiness, pagarReciboEntidadFinanciera-------->" + e.getMessage());
//            if (tx != null) {
//                tx.rollback();
//            }
//            throw new RuntimeException(e.getMessage());
        }
    }

    private void registrarPagoDoble(Session s, TbReciboFacturacion tbReciboFacturacion, TbReciboColateral tbReciboColateral, TbNota tbNota, TbPagoDoble tbPagoDoble) {
        TbSuministro tbSuministro = null;
        if (tbReciboFacturacion != null) {
            tbSuministro = tbReciboFacturacion.getTbSuministro();
        } else if (tbReciboColateral != null) {
            if (tbReciboColateral.getNumInscripcion() != null) {
                tbSuministro = (TbSuministro) s.getNamedQuery("TbSuministro.findByNumInscripcion").setLong("numInscripcion", tbReciboColateral.getNumInscripcion()).uniqueResult();
            }
        } else if (tbNota != null) {
            if (tbNota.getNumInscripcion() != null) {
                tbSuministro = (TbSuministro) s.getNamedQuery("TbSuministro.findByNumInscripcion").setLong("numInscripcion", tbNota.getNumInscripcion()).uniqueResult();
            }
        }
        Date now = Calendar.getInstance().getTime();
        if (tbSuministro != null) {
            BigDecimal saldoPendiente = new BigDecimal(tbSuministro.getSaldoPendiente()).add(tbPagoDoble.getMonto());
            tbSuministro.setSaldoPendiente(new Double(saldoPendiente.toString()));
            s.update(tbSuministro);
            //Registrando movimiento en cuenta corriente
            TbCuentaCorrienteDetalle corrienteDetalle_actual = (TbCuentaCorrienteDetalle) s.createQuery("from TbCuentaCorrienteDetalle as o where o.tbCuentaCorriente.numInscripcion=? order by o.idCorrTbCuentaCorrienteDetalle desc limit 1")
                    .setLong(0, tbPagoDoble.getNumInscripcion()).setMaxResults(1).uniqueResult();
            TbCuentaCorrienteDetalle tccd = new TbCuentaCorrienteDetalle();
            tccd.setFecha(now);
            tccd.setHora(now);
            tccd.setTbCuentaCorriente(new TbCuentaCorriente(tbPagoDoble.getNumInscripcion()));
            tccd.setTbReciboFacturacion(tbReciboFacturacion);
            tccd.setTbReciboColateral(tbReciboColateral);
            tccd.setTbNota(tbNota);
            tccd.setIdCorrConceptoCuentaCorriente(Parametro.IdConceptoCTACTE_PAGO_DOBLE.getInt());
            tccd.setMontoCargo(BigDecimal.ZERO);
            tccd.setMontoAbono(tbPagoDoble.getMonto());
            tccd.setMontoSaldo(corrienteDetalle_actual.getMontoSaldo().subtract(tccd.getMontoAbono()));
            s.save(tccd);
            s.flush();
            tbPagoDoble.setTbCuentaCorrienteDetalle(tccd);
        } else {
            throw new ExceptionAdministrarPagos("EL PAGO DEL RECIBO NO EST&Aacute; RELACIONADO CON UN SUMINISTRO");
        }
        tbPagoDoble.setFechaRegistro(now);
        s.save(tbPagoDoble);
    }

    @Override
    public void registrarPagosDobles(String idEntidadFinancieraT, String planillaEntidadFinanciera, List<TO_PagoReciboEntidadFinanciera> listRecibos) throws Exception {
        Session s = null;
        Transaction tx = null;
        TbPlanillaBancos planillaBco;
        BigDecimal monto;
        try {
            TbPagoDoble tbPagoDoble;
            TbSupervisor tbSupervisor;
            String dniRecaudador = servicioUsuario.getDniUsuario();
            s = Sesion.getSesionComercial();
            /*INICIO:VERIFCANDO SI ARHCIVO YA HA SIDO PROCESADO*/
            planillaBco = tbPlanillaBancosFacadeLocal.buscarXIdEntFinAndNombre(s, idEntidadFinancieraT, planillaEntidadFinanciera);
            verificarPlanillaBco(planillaEntidadFinanciera, planillaBco);
            /*FIN:VERIFCANDO SI ARHCIVO YA HA SIDO PROCESADO*/
            tbSupervisor = getTbSupervisor_CheckOficinaCierre_Pago(s, dniRecaudador);
            List<TbPlanillaBancosDetalle> detallesBco = new ArrayList<TbPlanillaBancosDetalle>(planillaBco.getTbPlanillaBancosDetalleCollection());
            Collections.sort(detallesBco, new Comparator<TbPlanillaBancosDetalle>() {
                @Override
                public int compare(TbPlanillaBancosDetalle o1, TbPlanillaBancosDetalle o2) {
                    return (int) (o1.getNumInscripcion() - o2.getNumInscripcion());
                }
            });
            Collections.sort(listRecibos, new Comparator<TO_PagoReciboEntidadFinanciera>() {
                @Override
                public int compare(TO_PagoReciboEntidadFinanciera o1, TO_PagoReciboEntidadFinanciera o2) {
                    return (int) (o1.getNumInscripcion() - o2.getNumInscripcion());
                }
            });
            if (!detallesBco.isEmpty()) {
                for (TbPlanillaBancosDetalle bcoDet : detallesBco) {
                    if (!bcoDet.getFlagProcesadoCompleto() && bcoDet.getMontoActual().compareTo(BigDecimal.ZERO) > 0) {
                        List<TO_PagoReciboEntidadFinanciera> recSum = getRecibosPagarBcoXSuministro(bcoDet.getNumInscripcion(), listRecibos);
                        if (!recSum.isEmpty()) {
                            tx = s.beginTransaction();
                            tx.begin();
                            monto = BigDecimal.ZERO;
                            for (TO_PagoReciboEntidadFinanciera pagoRecibo : recSum) {
                                Parametro tipoDocumentoPago = Parametro.getTipoDocumentoPagado(pagoRecibo.getIdTipoDocumentoPagado().toString());
                                switch (tipoDocumentoPago) {
                                    case IdTipoDocumentoPago_RF:
                                        tbPagoDoble = (TbPagoDoble) s.createCriteria(TbPagoDoble.class).add(Restrictions.eq("idCorrRecfac", pagoRecibo.getIdCorrRecFac()))
                                                .add(Restrictions.eq("idEntidadFinanciera", Short.valueOf(idEntidadFinancieraT)))
                                                .add(Restrictions.eq("planillaEntidadFinanciera", planillaEntidadFinanciera)).uniqueResult();
                                        TbReciboFacturacion tbReciboFacturacion = (TbReciboFacturacion) s.getNamedQuery("TbReciboFacturacion.findByIdCorrRecfac")
                                                .setLong("idCorrRecfac", pagoRecibo.getIdCorrRecFac()).uniqueResult();
                                        if (tbPagoDoble == null && tbReciboFacturacion != null) {
                                            Parametro estadoRecibo = Parametro.getEstadoPagoRF(tbReciboFacturacion.getIdEstadoReciboT());
                                            if (estadoRecibo.compare(Parametro.IdEstadoPagoRF_CANCELADO.getVal())) {
                                                tbPagoDoble = new TbPagoDoble();
                                                tbPagoDoble.setNumInscripcion(pagoRecibo.getNumInscripcion());
                                                tbPagoDoble.setIdTipoDocumentoPagado(tipoDocumentoPago.getInt());
                                                tbPagoDoble.setIdCorrRecfac(pagoRecibo.getIdCorrRecFac());
                                                tbPagoDoble.setIdCorrReccol(-1L);
                                                tbPagoDoble.setIdCorrTbNota(-1L);
                                                tbPagoDoble.setMonto(pagoRecibo.getMonto());
                                                tbPagoDoble.setIdUsuario(servicioUsuario.getDniUsuario());
                                                tbPagoDoble.setIdEntidadFinanciera(Short.valueOf(idEntidadFinancieraT));
                                                tbPagoDoble.setPlanillaEntidadFinanciera(planillaEntidadFinanciera);
                                                tbPagoDoble.setFechaPagoReal(new Fecha(pagoRecibo.getFechaPago()).getDate());
                                                tbPagoDoble.setIdCorrOficinaRecaudacion(tbSupervisor.getTbOficinaRecaudacion().getIdCorrOficinaRecaudacion());
                                                registrarPagoDoble(s, tbReciboFacturacion, tbPagoDoble, new PagoRecibo(Parametro.idTipoPagoRecibo_TRANSFERENCIA_ELECTRONICA.getInt()));
                                                pagoRecibo.setFlagPago(Boolean.TRUE);
                                                monto = monto.add(pagoRecibo.getMonto());
                                            } else {
                                                verlog.debug("NO SE PUEDE REGISTRAR PAGO DOBLE. RECIBO EN ESTADO " + estadoRecibo.getDescripcion());
                                            }
                                        } else {
                                            verlog.debug("ESTE RECIBO " + pagoRecibo.getIdCorrRecFac() + " YA TIENE PAGO DOBLE");
                                        }
                                        break;
                                    case IdTipoDocumentoPago_RC:
                                        break;
                                    case IdTipoDocumentoPago_NOTA:
                                        break;
                                }
                            }
                            actualizarDetallePlanillaBco(s, monto, bcoDet);
                            tx.commit();
                            if (listRecibos.isEmpty()) {
                                break;
                            }
                        }
                    }
                }
                /*INICIO:VERIFICAR SI PLANILLA SE PROCESO COMPLETA*/
                if (listRecibos.isEmpty()) {
                    actualizarPlanillaBco(s, planillaBco);
                }
                /*FIN:VERIFICAR SI PLANILLA SE PROCESO COMPLETA*/
            }
        } catch (ExceptionAdministrarPagos e) {
            verlog.warn("AdministrarRecibosBusiness, registrarPagosDobles-------->" + e.getMessage());
            if (tx != null) {
                tx.rollback();
            }
        } catch (Exception e) {
            verlog.warn("AdministrarRecibosBusiness, registrarPagosDobles-------->" + e.getMessage());
            if (tx != null) {
                tx.rollback();
            }
            throw e;
        } finally {
            Sesion.cerrarSession(s);
        }
    }

    @Override
    public void registrarPagosNoEncontrados(String idEntidadFinancieraT, String planillaEntidadFinanciera, List<TO_PagoReciboEntidadFinanciera> listPagos) throws Exception {
        Session s = null;
        Transaction tx = null;
        TbPlanillaBancos planillaBco;
        TbSuministro tbSuministro;
        PagoRecibo pagoRecibo;
        TbCliente titularSuministro;
        BigDecimal monto;
        try {
            TbSupervisor tbSupervisor;
            String dniRecaudador = servicioUsuario.getDniUsuario();
            s = Sesion.getSesionComercial();
            /*INICIO:VERIFCANDO SI ARHCIVO YA HA SIDO PROCESADO*/
            planillaBco = tbPlanillaBancosFacadeLocal.buscarXIdEntFinAndNombre(s, idEntidadFinancieraT, planillaEntidadFinanciera);
            verificarPlanillaBco(planillaEntidadFinanciera, planillaBco);
            /*FIN:VERIFCANDO SI ARHCIVO YA HA SIDO PROCESADO*/
            tbSupervisor = getTbSupervisor_CheckOficinaCierre_Pago(s, dniRecaudador);
            List<TbPlanillaBancosDetalle> detallesBco = new ArrayList<TbPlanillaBancosDetalle>(planillaBco.getTbPlanillaBancosDetalleCollection());
            Collections.sort(detallesBco, new Comparator<TbPlanillaBancosDetalle>() {
                @Override
                public int compare(TbPlanillaBancosDetalle o1, TbPlanillaBancosDetalle o2) {
                    return (int) (o1.getNumInscripcion() - o2.getNumInscripcion());
                }
            });
            Collections.sort(listPagos, new Comparator<TO_PagoReciboEntidadFinanciera>() {
                @Override
                public int compare(TO_PagoReciboEntidadFinanciera o1, TO_PagoReciboEntidadFinanciera o2) {
                    return (int) (o1.getNumInscripcion() - o2.getNumInscripcion());
                }
            });
            if (!detallesBco.isEmpty()) {
                for (TbPlanillaBancosDetalle bcoDet : detallesBco) {
                    if (!bcoDet.getFlagProcesadoCompleto() && bcoDet.getMontoActual().compareTo(BigDecimal.ZERO) > 0) {
                        tx = s.beginTransaction();
                        tx.begin();
                        tbSuministro = (TbSuministro) s.getNamedQuery("TbSuministro.findByNumInscripcion").setLong("numInscripcion", bcoDet.getNumInscripcion()).uniqueResult();
                        List<TO_PagoReciboEntidadFinanciera> recSum = getRecibosPagarBcoXSuministro(bcoDet.getNumInscripcion(), listPagos);
                        monto = BigDecimal.ZERO;
                        if (!recSum.isEmpty() && tbSuministro != null) {
                            for (TO_PagoReciboEntidadFinanciera pago : recSum) {
                                pagoRecibo = new PagoRecibo();
                                pagoRecibo.setNum_inscripcion(tbSuministro.getNumInscripcion());
                                pagoRecibo.setIdTipoPagoT(Parametro.idTipoPagoRecibo_TRANSFERENCIA_ELECTRONICA.getInt());
                                pagoRecibo.setTotalAPagar(pago.getMonto());
                                titularSuministro = beanBindingCatastroDAOLocal.getTbClienteTitularSuministro(s, tbSuministro.getNumInscripcion());
                                if (suministroTieneRecibosPendientes(s, tbSuministro.getNumInscripcion(), null)) {
                                    NotaCobranza ncPagoACuenta = getNotaCobranzaPorPagoRecibo(Parametro.IdTipoOrigenNotaCobranza_PAGO_A_CUENTA, pagoRecibo, titularSuministro, tbSupervisor.getDniSupervisor(), tbSuministro, new Fecha(pago.getFechaPago()).getDate());
                                    TbNotaCobranza tbNotaCobranza = tbNotaCobranzaFacadeLocal.getTbNotaCobranza(s, ncPagoACuenta);
                                    TbRecaudacionDiaria tbRecaudacionDiaria = getRecaudacionDiaria_Pago(s, tbNotaCobranza, pagoRecibo, tbSupervisor.getDniSupervisor(), tbSupervisor.getTbOficinaRecaudacion().getIdCorrOficinaRecaudacion(), null, Parametro.idMedioPagoT_BANCO.getInteger());
                                    tbRecaudacionDiaria.setIdEntidadFinanciera(Short.valueOf(idEntidadFinancieraT));
                                    tbRecaudacionDiaria.setPlanillaEntidadFinanciera(planillaEntidadFinanciera);
                                    TbCuentaCorrienteDetalle tbCuentaCorrienteDetalle = getCuentaCorrienteDetallePorNotaCobranza(s, tbNotaCobranza, Parametro.IdConceptoCTACTE_NOTA_COBRANZA_POR_PAGO_A_CUENTA, tbRecaudacionDiaria.getIdCorrTicket());
                                    administrarPagosLocal.generarNotaCobranzaPrincipal(s, tbNotaCobranza, tbCuentaCorrienteDetalle, tbRecaudacionDiaria, null);
                                } else {
                                    NotaCobranza ncPagoAnticipo = getNotaCobranzaPorPagoRecibo(Parametro.IdTipoOrigenNotaCobranza_PAGO_ANTICIPO, pagoRecibo, titularSuministro, tbSupervisor.getDniSupervisor(), tbSuministro, new Fecha(pago.getFechaPago()).getDate());
                                    TbNotaCobranza tbNotaCobranza = tbNotaCobranzaFacadeLocal.getTbNotaCobranza(s, ncPagoAnticipo);
                                    TbRecaudacionDiaria tbRecaudacionDiaria = getRecaudacionDiaria_Pago(s, tbNotaCobranza, pagoRecibo, tbSupervisor.getDniSupervisor(), tbSupervisor.getTbOficinaRecaudacion().getIdCorrOficinaRecaudacion(), null, Parametro.idMedioPagoT_BANCO.getInteger());
                                    tbRecaudacionDiaria.setIdEntidadFinanciera(Short.valueOf(idEntidadFinancieraT));
                                    tbRecaudacionDiaria.setPlanillaEntidadFinanciera(planillaEntidadFinanciera);
                                    TbCuentaCorrienteDetalle tbCuentaCorrienteDetalle = getCuentaCorrienteDetallePorNotaCobranza(s, tbNotaCobranza, Parametro.IdConceptoCTACTE_NOTA_COBRANZA_POR_ANTICIPO, tbRecaudacionDiaria.getIdCorrTicket());
                                    administrarPagosLocal.generarNotaCobranzaPrincipal(s, tbNotaCobranza, tbCuentaCorrienteDetalle, tbRecaudacionDiaria, null);
                                }
                                pago.setFlagPago(Boolean.TRUE);
                                monto = monto.add(pago.getMonto());
                            }
                            actualizarDetallePlanillaBco(s, monto, bcoDet);
                            tx.commit();
                            if (listPagos.isEmpty()) {
                                break;
                            }
                        }
                    }
                }
                /*INICIO:VERIFICAR SI PLANILLA SE PROCESO COMPLETA*/
                if (listPagos.isEmpty()) {
                    actualizarPlanillaBco(s, planillaBco);
                }
                /*FIN:VERIFICAR SI PLANILLA SE PROCESO COMPLETA*/
            }
        } catch (ExceptionAdministrarPagos e) {
            verlog.warn("AdministrarRecibosBusiness, registrarPagosDobles-------->" + e.getMessage());
            if (tx != null) {
                tx.rollback();
            }
        } catch (Exception e) {
            verlog.warn("AdministrarRecibosBusiness, registrarPagosDobles-------->" + e.getMessage());
            if (tx != null) {
                tx.rollback();
            }
            throw e;
        } finally {
            Sesion.cerrarSession(s);
        }
    }

    @Override
    public TO_DetallePagoDoble buscarReciboPagoDoble(Integer idTipoDocumentoPagoT, String codRecibo) throws Exception {
        Session s = null;
        String[] codigoRecibo = new String[4];
        TO_DetallePagoDoble toDetallePagoDoble = null;
        try {
            s = Sesion.getSesionComercial();
            codigoRecibo = Funciones.getCodigosRecibo(codRecibo);
            verificarCodigoRecibo(codigoRecibo[3]);
            getTbRecaudador_VerificarDisponilidadCajayOficina(s);
            Parametro tipoDocumentoPago = Parametro.getTipoDocumentoPagado(idTipoDocumentoPagoT.toString());
            switch (tipoDocumentoPago) {
                case IdTipoDocumentoPago_RF:
                    TbReciboFacturacion tbReciboFacturacion = administrarPagosLocal.buscarReciboFacturacion(s, codigoRecibo[0], codigoRecibo[1], codigoRecibo[2]);
                    toDetallePagoDoble = obtenerDetalleReciboFacturacion(s, codigoRecibo[3], tbReciboFacturacion);
                    break;
                case IdTipoDocumentoPago_RC:
                    TbReciboColateral tbReciboColateral = administrarPagosLocal.buscarReciboColateral(s, codigoRecibo[0], codigoRecibo[1], codigoRecibo[2]);
                    toDetallePagoDoble = obtenerDetalleReciboColateral(s, codigoRecibo[3], tbReciboColateral);
                    break;
                case IdTipoDocumentoPago_NOTA:
                    TbNota tbNota = administrarPagosLocal.buscarReciboNota(s, codigoRecibo[0], codigoRecibo[1], codigoRecibo[2]);
                    toDetallePagoDoble = obtenerDetalleNota(s, codigoRecibo[3], tbNota);
                    break;
            }
        } finally {
            Sesion.cerrarSession(s);
        }
        return toDetallePagoDoble;
    }

    @Override
    public TO_ReciboPagado registrarPagoDobleManual(PagoRecibo pagoRecibo) throws Exception {
        Session s = null;
        String[] codigoRecibo = new String[4];
        Transaction tx = null;
        TO_ReciboPagado toReciboPagado = null;
        try {
            s = Sesion.getSesionComercial();
            tx = s.beginTransaction();
            tx.begin();
            codigoRecibo = Funciones.getCodigosRecibo(pagoRecibo.getCodigoRecibo());
            verificarCodigoRecibo(codigoRecibo[3]);
            TbRecaudador tbRecaudador = getTbRecaudador_VerificarDisponilidadCajayOficina(s);
            Parametro tipoDocumentoPago = Parametro.getTipoDocumentoPagado(pagoRecibo.getIdTipoDocumentoSustento().toString());
            administrarPagosLocal.validarMontoPagoConCheque(s, pagoRecibo);
            switch (tipoDocumentoPago) {
                case IdTipoDocumentoPago_RF:
                    TbReciboFacturacion tbReciboFacturacion = administrarPagosLocal.buscarReciboFacturacion(s, codigoRecibo[0], codigoRecibo[1], codigoRecibo[2]);
                    if (tbReciboFacturacion != null) {
                        Parametro estadoRecibo = Parametro.getEstadoPagoRF(tbReciboFacturacion.getIdEstadoReciboT());
                        if (estadoRecibo.compare(Parametro.IdEstadoPagoRF_CANCELADO.getVal())) {
                            TbPagoDoble tbPagoDoble = new TbPagoDoble();
                            tbPagoDoble.setNumInscripcion(tbReciboFacturacion.getTbSuministro().getNumInscripcion());
                            tbPagoDoble.setIdTipoDocumentoPagado(tipoDocumentoPago.getInt());
                            tbPagoDoble.setIdCorrRecfac(tbReciboFacturacion.getIdCorrRecfac());
                            tbPagoDoble.setIdCorrReccol(-1L);
                            tbPagoDoble.setIdCorrTbNota(-1L);
                            tbPagoDoble.setMonto(tbReciboFacturacion.getTotalPendiente());
                            tbPagoDoble.setIdUsuario(servicioUsuario.getDniUsuario());
                            tbPagoDoble.setFechaPagoReal(new Fecha().getDate());
                            tbPagoDoble.setIdCorrOficinaRecaudacion(tbRecaudador.getTbOficinaRecaudacion().getIdCorrOficinaRecaudacion());
                            tbPagoDoble.setIdEntidadFinanciera(null);
                            tbPagoDoble.setPlanillaEntidadFinanciera(null);
                            //registrarPagoDoble(s, tbReciboFacturacion, null, null, tbPagoDoble);
                            toReciboPagado = registrarPagoDoble(s, tbReciboFacturacion, tbPagoDoble, pagoRecibo);
                        } else {
                            throw new ExceptionAdministrarPagos("NO SE PUEDE REGISTRAR PAGO DOBLE. RECIBO EN ESTADO " + estadoRecibo.getDescripcion());
                        }
                    } else {
                        throw new ExceptionAdministrarPagos("NO SE ENCONTR&Oacute; RECIBO CON C&Oacute;DIGO " + codigoRecibo[3]);
                    }
                    break;
                case IdTipoDocumentoPago_RC:
                    TbReciboColateral tbReciboColateral = administrarPagosLocal.buscarReciboColateral(s, codigoRecibo[0], codigoRecibo[1], codigoRecibo[2]);
                    if (tbReciboColateral != null) {
                        Parametro estadoRecibo = Parametro.getEstadoPagoRC(Short.parseShort("" + tbReciboColateral.getIdEstadoReciboT()));
                        if (estadoRecibo.compare(Parametro.IdEstadoPagoRC_CANCELADO.getVal())) {
                            TbPagoDoble tbPagoDoble = new TbPagoDoble();
                            tbPagoDoble.setNumInscripcion(tbReciboColateral.getNumInscripcion() != null ? tbReciboColateral.getNumInscripcion() : -1L);
                            tbPagoDoble.setIdTipoDocumentoPagado(tipoDocumentoPago.getInt());
                            tbPagoDoble.setIdCorrRecfac(-1L);
                            tbPagoDoble.setIdCorrReccol(tbReciboColateral.getIdCorrReccol());
                            tbPagoDoble.setIdCorrTbNota(-1L);
                            tbPagoDoble.setMonto(tbReciboColateral.getTotalPendiente());
                            tbPagoDoble.setIdUsuario(servicioUsuario.getDniUsuario());
                            tbPagoDoble.setFechaPagoReal(tbReciboColateral.getFechaCancelado());
                            tbPagoDoble.setIdCorrOficinaRecaudacion(tbRecaudador.getTbOficinaRecaudacion().getIdCorrOficinaRecaudacion());
                            tbPagoDoble.setIdEntidadFinanciera(null);
                            tbPagoDoble.setPlanillaEntidadFinanciera(null);
                            //registrarPagoDoble(s, null, tbReciboColateral, null, tbPagoDoble);
                            toReciboPagado = registrarPagoDoble(s, tbReciboColateral, tbPagoDoble, pagoRecibo);
                        } else {
                            throw new ExceptionAdministrarPagos("NO SE PUEDE REGISTRAR PAGO DOBLE. RECIBO COLATERAL EN ESTADO " + estadoRecibo.getDescripcion());
                        }
                    } else {
                        throw new ExceptionAdministrarPagos("NO SE ENCONTR&Oacute; RECIBO COLATERAL CON C&Oacute;DIGO " + codigoRecibo[3]);
                    }
                    break;
                case IdTipoDocumentoPago_NOTA:
                    TbNota tbNota = administrarPagosLocal.buscarReciboNota(s, codigoRecibo[0], codigoRecibo[1], codigoRecibo[2]);
                    if (tbNota != null) {
                        Parametro estadoRecibo = Parametro.getEstadoPagoN(tbNota.getIdEstadoNotaT());
                        if (estadoRecibo.compare(Parametro.IdEstadoPagoN_CANCELADO.getVal())) {
                            TbPagoDoble tbPagoDoble = new TbPagoDoble();
                            tbPagoDoble.setNumInscripcion(tbNota.getNumInscripcion() != null ? tbNota.getNumInscripcion() : -1L);
                            tbPagoDoble.setIdTipoDocumentoPagado(tipoDocumentoPago.getInt());
                            tbPagoDoble.setIdCorrRecfac(-1L);
                            tbPagoDoble.setIdCorrReccol(-1L);
                            tbPagoDoble.setIdCorrTbNota(tbNota.getIdCorrTbNota());
                            tbPagoDoble.setMonto(tbNota.getTotalPagoUsuario());
                            tbPagoDoble.setIdUsuario(servicioUsuario.getDniUsuario());
                            tbPagoDoble.setFechaPagoReal(tbNota.getFechaCancelado());
                            tbPagoDoble.setIdCorrOficinaRecaudacion(tbRecaudador.getTbOficinaRecaudacion().getIdCorrOficinaRecaudacion());
                            tbPagoDoble.setIdEntidadFinanciera(null);
                            tbPagoDoble.setPlanillaEntidadFinanciera(null);
                            //registrarPagoDoble(s, null, null, tbNota, tbPagoDoble);
                            toReciboPagado = registrarPagoDoble(s, tbNota, tbPagoDoble, pagoRecibo);
                        } else {
                            throw new ExceptionAdministrarPagos("NO SE PUEDE REGISTRAR PAGO DOBLE. NOTA EN ESTADO " + estadoRecibo.getDescripcion());
                        }
                    } else {
                        throw new ExceptionAdministrarPagos("NO SE ENCONTR&Oacute; NOTA CON C&Oacute;DIGO " + codigoRecibo[3]);
                    }
                    break;
            }
            administrarPagosLocal.registrarDetallesPagoMixto(s, pagoRecibo, toReciboPagado.getIdCorrTicket());
            tx.commit();
        } catch (ExceptionAdministrarPagos e) {
            verlog.warn("AdministrarRecibosBusiness, registrarPagoDobleManual-------->" + e.getMessage());
            if (tx != null) {
                tx.rollback();
            }
            throw e;
        } catch (Exception e) {
            verlog.warn("AdministrarRecibosBusiness, registrarPagoDobleManual-------->" + e.getMessage());
            if (tx != null) {
                tx.rollback();
            }
            throw e;
        } finally {
            Sesion.cerrarSession(s);
        }
        return toReciboPagado;
    }

    @Override
    public SuministroRecibosPendientes buscarSuministroPagoAnticipo(Long suministro) throws Exception {
        Session s = null;
        SuministroRecibosPendientes srp = null;
        TO_SuministroHeader toSuministroHeader = null;
        TbSuministro tbSuministro;
        List<TbReciboFacturacion> recibosFacturacion = null;
        List<TO_ReciboFacturacion> recibosMostrados = null;
        try {
            s = Sesion.getSesionComercial();
            srp = new SuministroRecibosPendientes();
            tbSuministro = tbSuministroFacadeLocal.find(s, suministro);
            verificarSiSuministroAptoRecaudar(tbSuministro);
            getTbRecaudador_VerificarDisponilidadCajayOficina(s);
            verificarSituacionSuministroPagoAnticipo(s, suministro);
            toSuministroHeader = Utiles_Convert_Entidad_TO.convierteSuministroHeaderATO(tbSuministro);
            //buscar recibos facturacion en Reclamo v En Judicial
            recibosFacturacion = beanBindingRecaudacionDAOLocal.buscarRecibos_del_Suministros(s, suministro);
            recibosMostrados = new ArrayList<TO_ReciboFacturacion>();
            for (TbReciboFacturacion recibo : recibosFacturacion) {
                if (recibo.getFechaCancelado() == null && (recibo.getFlagJudicial() || Parametro.IdEstadoPagoRF_RECLAMO.getVal().equals(String.valueOf(recibo.getIdEstadoReciboT())))) {
                    TO_ReciboFacturacion toReciboFacturacion = Utiles_Convert_Entidad_TO.convierteTbReciboFacturacionATO(recibo, false);
                    recibosMostrados.add(toReciboFacturacion);
                }
            }
            srp.setSuministroHeader(toSuministroHeader);
            srp.setListaRecibosPendientesFacturacion(recibosMostrados);
        } finally {
            Sesion.cerrarSession(s);
        }
        return srp;
    }

    @Override
    public TO_ReciboPagado realizarPagoAnticipo(PagoRecibo pagoRecibo) throws Exception {
        Session s = null;
        Transaction tx = null;
        TO_ReciboPagado toReciboPagado = null;
        TbSuministro tbSuministro;
        TbRecaudador tbRecaudador;
        TbCliente titularSuministro;
        try {
            s = Sesion.getSesionComercial();
            tbSuministro = tbSuministroFacadeLocal.find(s, pagoRecibo.getNum_inscripcion());
            verificarSiSuministroAptoRecaudar(tbSuministro);
            tbRecaudador = getTbRecaudador_VerificarDisponilidadCajayOficina(s);
            TbRecaudadorPK pkRecaudador = tbRecaudador.getTbRecaudadorPK();
            verificarSituacionSuministroPagoAnticipo(s, pagoRecibo.getNum_inscripcion());
            administrarPagosLocal.validarMontoPagoConCheque(s, pagoRecibo);
            titularSuministro = beanBindingCatastroDAOLocal.getTbClienteTitularSuministro(s, pagoRecibo.getNum_inscripcion());
            tx = s.getTransaction();
            tx.begin();
            NotaCobranza ncPagoAnticipo = getNotaCobranzaPorPagoRecibo(Parametro.IdTipoOrigenNotaCobranza_PAGO_ANTICIPO, pagoRecibo, titularSuministro, pkRecaudador.getDniRecaudador(), tbSuministro, null);
            TbNotaCobranza tbNotaCobranza = tbNotaCobranzaFacadeLocal.getTbNotaCobranza(s, ncPagoAnticipo);
            TbRecaudacionDiaria tbRecaudacionDiaria = getRecaudacionDiaria_Pago(s, tbNotaCobranza, pagoRecibo, pkRecaudador.getDniRecaudador(), pkRecaudador.getIdCorrOficinaRecaudacion(), null, Parametro.idMedioPagoT_VENTANILLA.getInteger());
            TbCuentaCorrienteDetalle tbCuentaCorrienteDetalle = getCuentaCorrienteDetallePorNotaCobranza(s, tbNotaCobranza, Parametro.IdConceptoCTACTE_NOTA_COBRANZA_POR_ANTICIPO, tbRecaudacionDiaria.getIdCorrTicket());
            toReciboPagado = administrarPagosLocal.generarNotaCobranzaPrincipal(s, tbNotaCobranza, tbCuentaCorrienteDetalle, tbRecaudacionDiaria, null);
            administrarPagosLocal.registrarDetallesPagoMixto(s, pagoRecibo, toReciboPagado.getIdCorrTicket());
            tx.commit();
        } catch (ExceptionAdministrarPagos e) {
            verlog.warn("AdministrarRecibosBusiness, realizarPagoAnticipo-------->" + e.getMessage());
            if (tx != null) {
                tx.rollback();
            }
            throw e;
        } catch (Exception e) {
            verlog.warn("AdministrarRecibosBusiness, realizarPagoAnticipo-------->" + e.getMessage());
            if (tx != null) {
                tx.rollback();
            }
            throw e;
        } finally {
            Sesion.cerrarSession(s);
        }
        return toReciboPagado;
    }

    @Override
    public SuministroRecibosPendientes buscarSuministroPagoACuenta(Long suministro) throws Exception {
        Session s = null;
        SuministroRecibosPendientes srp = null;
        TO_SuministroHeader toSuministroHeader;
        List<TbReciboFacturacion> recibosFacturacion = null;
        List<TO_ReciboFacturacion> recibosMostrados = null;
        TbSuministro tbSuministro;
        try {
            s = Sesion.getSesionComercial();
            tbSuministro = tbSuministroFacadeLocal.find(s, suministro);
            verificarSiSuministroAptoRecaudar(tbSuministro);
            getTbRecaudador_VerificarDisponilidadCajayOficina(s);
            srp = new SuministroRecibosPendientes();
            verificarSituacionSuministroPagoACuenta(s, suministro, srp);
            toSuministroHeader = Utiles_Convert_Entidad_TO.convierteSuministroHeaderATO(tbSuministro);
            //buscar recibos facturacion pendiente
            recibosFacturacion = beanBindingRecaudacionDAOLocal.buscarRecibos_del_Suministros(s, suministro);
            recibosMostrados = new ArrayList<TO_ReciboFacturacion>();
            for (TbReciboFacturacion recibo : recibosFacturacion) {
                if (Parametro.IdEstadoPagoRF_PENDIENTE.getVal().equals(String.valueOf(recibo.getIdEstadoReciboT())) && !recibo.getFlagJudicial() && !recibo.getFlagSaneado()) {
                    TO_ReciboFacturacion toReciboFacturacion = Utiles_Convert_Entidad_TO.convierteTbReciboFacturacionATO(recibo, false);
                    recibosMostrados.add(toReciboFacturacion);
                }
            }
            srp.setListaRecibosPendientesFacturacion(recibosMostrados);
            srp.setSuministroHeader(toSuministroHeader);
        } finally {
            Sesion.cerrarSession(s);
        }
        return srp;
    }

    @Override
    public TO_ReciboPagado realizarPagoACuenta(PagoRecibo pagoRecibo) throws Exception {
        Session s = null;
        Transaction tx = null;
        TO_ReciboPagado toReciboPagado = null;
        TbSuministro tbSuministro;
        TbRecaudador tbRecaudador;
        TbCliente titularSuministro;
        SuministroRecibosPendientes srp;
        try {
            s = Sesion.getSesionComercial();
            tbSuministro = tbSuministroFacadeLocal.find(s, pagoRecibo.getNum_inscripcion());
            verificarSiSuministroAptoRecaudar(tbSuministro);
            tbRecaudador = getTbRecaudador_VerificarDisponilidadCajayOficina(s);
            TbRecaudadorPK pkRecaudador = tbRecaudador.getTbRecaudadorPK();
            srp = new SuministroRecibosPendientes();
            verificarSituacionSuministroPagoACuenta(s, pagoRecibo.getNum_inscripcion(), srp);
            verificarMontoPagoACta(pagoRecibo.getTotalAPagar(), srp.getMontosPagosSuministro());
            administrarPagosLocal.validarMontoPagoConCheque(s, pagoRecibo);
            titularSuministro = beanBindingCatastroDAOLocal.getTbClienteTitularSuministro(s, pagoRecibo.getNum_inscripcion());
            tx = s.getTransaction();
            tx.begin();
            NotaCobranza ncPagoAnticipo = getNotaCobranzaPorPagoRecibo(Parametro.IdTipoOrigenNotaCobranza_PAGO_A_CUENTA, pagoRecibo, titularSuministro, pkRecaudador.getDniRecaudador(), tbSuministro, null);
            TbNotaCobranza tbNotaCobranza = tbNotaCobranzaFacadeLocal.getTbNotaCobranza(s, ncPagoAnticipo);
            TbRecaudacionDiaria tbRecaudacionDiaria = getRecaudacionDiaria_Pago(s, tbNotaCobranza, pagoRecibo, pkRecaudador.getDniRecaudador(), pkRecaudador.getIdCorrOficinaRecaudacion(), null, Parametro.idMedioPagoT_VENTANILLA.getInteger());
            TbCuentaCorrienteDetalle tbCuentaCorrienteDetalle = getCuentaCorrienteDetallePorNotaCobranza(s, tbNotaCobranza, Parametro.IdConceptoCTACTE_NOTA_COBRANZA_POR_PAGO_A_CUENTA, tbRecaudacionDiaria.getIdCorrTicket());
            toReciboPagado = administrarPagosLocal.generarNotaCobranzaPrincipal(s, tbNotaCobranza, tbCuentaCorrienteDetalle, tbRecaudacionDiaria, null);
            administrarPagosLocal.registrarDetallesPagoMixto(s, pagoRecibo, toReciboPagado.getIdCorrTicket());
            tx.commit();
        } catch (ExceptionAdministrarPagos e) {
            verlog.warn("AdministrarRecibosBusiness, realizarPagoAnticipo-------->" + e.getMessage());
            if (tx != null) {
                tx.rollback();
            }
            throw e;
        } catch (Exception e) {
            verlog.warn("AdministrarRecibosBusiness, realizarPagoAnticipo-------->" + e.getMessage());
            if (tx != null) {
                tx.rollback();
            }
            throw e;
        } finally {
            Sesion.cerrarSession(s);
        }
        return toReciboPagado;
    }

    @Override
    public void verificarSiSuministroAptoRecaudar(TbSuministro tbSuministro) {
        if (tbSuministro == null) {
            throw new ExceptionComercial("SUMINISTRO NO EXISTE");
        }

        if (!tbSuministro.getHabilitado()) {
            throw new ExceptionComercial("SUMINISTRO " + tbSuministro.getNumInscripcion() + " SE ENCUENTRA ANULADO");
        }
    }

    private void verificarSituacionSuministroPagoAnticipo(Session s, Long numInscripcion) throws Exception {
        if (suministroTieneRecibosPendientes(s, numInscripcion, null)) {
            throw new ExceptionAdministrarPagos("NO PUEDE REALIZAR ANTICIPO PORQUE TIENE RECIBOS PENDIENTES DE PAGO");
        }
    }

    private void verificarSituacionSuministroPagoACuenta(Session s, Long numInscripcion, SuministroRecibosPendientes srp) throws Exception {
        if (!suministroTieneRecibosPendientes(s, numInscripcion, srp)) {
            throw new ExceptionAdministrarPagos("PARA REALIZAR PAGO A CUENTA EL SUMINISTRO DEBE TENER AL MENOS UN RECIBO PENDIENTE DE PAGO");
        }
    }

    private void verificarMontoPagoACta(BigDecimal montoPagar, MontosPagosSuministro mps) {
        if (montoPagar.compareTo(mps.getMontoRecPendAnt()) > 0) {
            throw new ExceptionAdministrarPagos("EXISTE RECIBO PENDIENTE POR " + mps.getMontoRecPendAnt() + " QUE PUEDE SER PAGADO CON EL MONTO INGRESADO. IR A PAGAR RECIBOS FACTURACI&Oacute;N SUMINISTRO");
        }
    }

    private void verificarCodigoRecibo(String codRecibo) {
        if (codRecibo.length() != 15 && codRecibo.length() != 16) {
            throw new ExceptionAdministrarPagos("C&Oacute;DIGO DE RECIBO INCORRECTO");
        }
    }

    private TO_DetallePagoDoble obtenerDetalleReciboFacturacion(Session s, String codigoRecibo, TbReciboFacturacion tbReciboFacturacion) {
        TO_DetallePagoDoble toDetallePagoDoble = null;
        if (tbReciboFacturacion != null) {
            TbPredioDeudasPendientesRecibos tbPredioDeudasPendientesRecibos = administrarPagosLocal.getPredioDeudasPendientesRecibosXIdCorrRecFac(s, tbReciboFacturacion.getIdCorrRecfac());
            if (tbReciboFacturacion.getFlagSaneado() && tbPredioDeudasPendientesRecibos == null) {
                throw new ExceptionAdministrarPagos("RECIBO SE ENCUENTRA SANEADO PERO NO EXISTE EN DEUDAS PENDIENTES DEL PREDIO");
            }
            Collection<TbReciboFacturacionCargos> lista = tbReciboFacturacion.getTbReciboFacturacionCargosCollection();
            if (lista != null && !lista.isEmpty()) {
                List<TO_DetalleReciboFacturacion> detalleReciboFacturacions = new ArrayList<TO_DetalleReciboFacturacion>();
                for (TbReciboFacturacionCargos tbReciboFacturacionCargos : lista) {
                    if (tbReciboFacturacionCargos.getTbConceptos().getIdConcepto() != Parametro.IdConcepto_IGV.getInt()
                            && tbReciboFacturacionCargos.getTbConceptos().getIdConcepto() != Parametro.IdConcepto_REDONDEO.getInt()) {
                        detalleReciboFacturacions.add(new TO_DetalleReciboFacturacion(
                                tbReciboFacturacionCargos.getTbConceptos().getIdConcepto(),
                                tbReciboFacturacionCargos.getConceptoCargo(),
                                tbReciboFacturacionCargos.getImponible() ? BigDecimal.ZERO : tbReciboFacturacionCargos.getMontoCargado(),
                                tbReciboFacturacionCargos.getImponible() ? tbReciboFacturacionCargos.getMontoCargado() : BigDecimal.ZERO));
                    }
                }
                Collections.sort(detalleReciboFacturacions, new Comparator<TO_DetalleReciboFacturacion>() {
                    @Override
                    public int compare(TO_DetalleReciboFacturacion o1, TO_DetalleReciboFacturacion o2) {
                        return (int) (o1.getServicio() - o2.getServicio());
                    }
                });
                detalleReciboFacturacions.add(new TO_DetalleReciboFacturacion(-1, "SUBTOTAL", tbReciboFacturacion.getMontoPendienteNoImponible(), tbReciboFacturacion.getMontoPendiente()));
                detalleReciboFacturacions.add(new TO_DetalleReciboFacturacion(-1, "IGV " + String.format("%.2f", Double.parseDouble(tbReciboFacturacion.getIgvUtilizado()) * 100) + " %", BigDecimal.ZERO, tbReciboFacturacion.getIgvCalculado()));
                detalleReciboFacturacions.add(new TO_DetalleReciboFacturacion(-1, "REDONDEO", BigDecimal.ZERO, tbReciboFacturacion.getRedondeo()));
                detalleReciboFacturacions.add(new TO_DetalleReciboFacturacion(-1, "TOTAL A PAGAR "
                        + ((tbReciboFacturacion.getFlagSaneado()) ? "(MODIFICADO)" : ""), BigDecimal.ZERO, tbReciboFacturacion.getFlagSaneado()
                        ? tbPredioDeudasPendientesRecibos.getMontoSaneamiento() : tbReciboFacturacion.getTotalPendiente()));
                /*SETTEAR TO*/
                toDetallePagoDoble = new TO_DetallePagoDoble();
                toDetallePagoDoble.setCodRecibo(codigoRecibo);
                toDetallePagoDoble.setNombreCliente(tbReciboFacturacion.getIdCliente() + " - " + tbReciboFacturacion.getNombreCompletoCliente());
                toDetallePagoDoble.setDireccionSuministro(tbReciboFacturacion.getDireccionCompleta());
                toDetallePagoDoble.setNumInscripcion(tbReciboFacturacion.getTbSuministro().getNumInscripcion());
                toDetallePagoDoble.setDetalleRecibo(detalleReciboFacturacions);
                toDetallePagoDoble.setIdEstadoReciboT(Integer.parseInt("" + tbReciboFacturacion.getIdEstadoReciboT()));
                TbTipoPagoRecibo tipoPago = tbReciboFacturacion.getTbTipoPagoRecibo();
                toDetallePagoDoble.setIdTipoPagoReciboT(tipoPago == null ? 0 : tipoPago.getIdCorrTipoPagoRecibo());
                toDetallePagoDoble.setFechaVencimiento(new Fecha(tbReciboFacturacion.getFechaVencimiento()).getFecha());
                toDetallePagoDoble.setFechaCancelado(tbReciboFacturacion.getFechaCancelado() != null ? new Fecha(tbReciboFacturacion.getFechaCancelado()).getFecha() : "");
            } else {
                throw new ExceptionAdministrarPagos("NO SE ENCONTR&Oacute; CARGOS DE RECIBO CON C&Oacute;DIGO " + codigoRecibo);
            }
        } else {
            throw new ExceptionAdministrarPagos("NO SE ENCONTR&Oacute; RECIBO CON C&Oacute;DIGO " + codigoRecibo);
        }
        return toDetallePagoDoble;
    }

    private TO_DetallePagoDoble obtenerDetalleNota(Session s, String codigoRecibo, TbNota tbNota) {
        TO_DetallePagoDoble toDetallePagoDoble = null;
        if (tbNota != null) {
            Collection<TbNotaDetalleCargos> lista = tbNota.getTbNotaDetalleCargosCollection();
            if (lista != null && !lista.isEmpty()) {
                List<TO_DetalleReciboFacturacion> detallesNota = new ArrayList<TO_DetalleReciboFacturacion>();
                for (TbNotaDetalleCargos ndc : lista) {
                    if (ndc.getTbConceptos().getIdConcepto() != Parametro.IdConcepto_IGV.getInt()
                            && ndc.getTbConceptos().getIdConcepto() != Parametro.IdConcepto_REDONDEO.getInt()) {
                        detallesNota.add(new TO_DetalleReciboFacturacion(
                                ndc.getTbConceptos().getIdConcepto(),
                                ndc.getConceptoCargo(),
                                ndc.getMontoNota()));
                    }
                }
                Collections.sort(detallesNota, new Comparator<TO_DetalleReciboFacturacion>() {
                    @Override
                    public int compare(TO_DetalleReciboFacturacion o1, TO_DetalleReciboFacturacion o2) {
                        return (int) (o1.getServicio() - o2.getServicio());
                    }
                });
                detallesNota.add(new TO_DetalleReciboFacturacion(-1, "SUBTOTAL", tbNota.getMontoPendiente()));
                detallesNota.add(new TO_DetalleReciboFacturacion(-1, "IGV " + String.format("%.2f", Double.parseDouble(tbNota.getIgvUtilizado()) * 100) + " %", tbNota.getIgvCalculado()));
                detallesNota.add(new TO_DetalleReciboFacturacion(-1, "REDONDEO", tbNota.getRedondeo()));
                detallesNota.add(new TO_DetalleReciboFacturacion(-1, "TOTAL A PAGAR ", tbNota.getTotalNota()));

                TbSolicitudServicio tbSolicitudServicio = tbNota.getTbReciboColateral() != null ? tbNota.getTbReciboColateral().getTbSolicitudServicio() : null;
                TbSolicitudClienteRucEstablecimiento tsre = tbSolicitudServicio != null ? tbSolicitudServicio.getTbSolicitudClienteRucEstablecimiento() : null;
                List<TbSolicitudDatosComplementarios> datosComp = tbSolicitudServicio != null ? new ArrayList<TbSolicitudDatosComplementarios>(tbSolicitudServicio.getTbSolicitudDatosComplementariosCollection())
                        : new ArrayList<TbSolicitudDatosComplementarios>();
                String nomCliente = "", dirPredio = "";
                for (TbSolicitudDatosComplementarios tsdc : datosComp) {
                    if (Parametro.IdTipoComplementoSolicitudT_PREDIO.compare(tsdc.getTbSolicitudDatosComplementariosPK().getIdTipoComplementoSolicitudT())) {
                        dirPredio = tsdc.getDireccion();
                    }
                }
                verlog.debug("cliente " + !nomCliente.isEmpty() + " predio " + !dirPredio.isEmpty());

                /*SETTEAR TO*/
                toDetallePagoDoble = new TO_DetallePagoDoble();
                toDetallePagoDoble.setCodRecibo(codigoRecibo);
                toDetallePagoDoble.setNombreCliente(tbNota.getIdCliente() + " - " + tbNota.getNombreCompletoCliente());
                toDetallePagoDoble.setDireccionSuministro(!dirPredio.isEmpty() ? dirPredio : tbNota.getDireccionCompleta());
                toDetallePagoDoble.setNumInscripcion(tbNota.getNumInscripcion());
                toDetallePagoDoble.setDetalleRecibo(detallesNota);
                toDetallePagoDoble.setIdEstadoReciboT(Integer.parseInt("" + tbNota.getIdEstadoNotaT()));
                TbTipoPagoRecibo tipoPago = tbNota.getTbTipoPagoRecibo();
                toDetallePagoDoble.setIdTipoPagoReciboT(tipoPago == null ? 0 : tipoPago.getIdCorrTipoPagoRecibo());
                toDetallePagoDoble.setFechaVencimiento(new Fecha(tbNota.getFechaVencimiento()).getFecha());
                toDetallePagoDoble.setFechaCancelado(tbNota.getFechaCancelado() != null ? new Fecha(tbNota.getFechaCancelado()).getFecha() : "");
                toDetallePagoDoble.setEstablecimiento(tsre != null ? tsre.getRazonSocial() : "");
                toDetallePagoDoble.setNumSolicitud(tbSolicitudServicio != null ? tbSolicitudServicio.getNumSolicitud() : null);
            } else throw new ExceptionAdministrarPagos("NO SE ENCONTR&Oacute; DETALLES DE NOTA CON C&Oacute;DIGO " + codigoRecibo);            
        } else throw new ExceptionAdministrarPagos("NO SE ENCONTR&Oacute; NOTA CON C&Oacute;DIGO " + codigoRecibo);
        return toDetallePagoDoble;
    }

    private TO_DetallePagoDoble obtenerDetalleReciboColateral(Session s, String codigoRecibo, TbReciboColateral tbReciboColateral) throws Exception {
        TO_DetallePagoDoble toDetallePagoDoble = null;
        if (tbReciboColateral != null) {
            List<rec_TableBeanBinding_DetalleReciboColat> detallesColateral = administrarPagosLocal.getDetalleRecibo(s, tbReciboColateral.getReccolSerie(), tbReciboColateral.getReccolCodigo(), tbReciboColateral.getReccolVerificacion());
            if (detallesColateral != null && !detallesColateral.isEmpty()) {
                /*SETTEAR DETALLES COLATERAL A TO_FACTURACION*/
                List<TO_DetalleReciboFacturacion> toDetallesColateral = new ArrayList<TO_DetalleReciboFacturacion>();
                for (rec_TableBeanBinding_DetalleReciboColat dc : detallesColateral) {
                    toDetallesColateral.add(new TO_DetalleReciboFacturacion(dc.getNum_servicio(), dc.getDescripcion(), dc.getTotal()));
                }
                Collections.sort(toDetallesColateral, new Comparator<TO_DetalleReciboFacturacion>() {
                    @Override
                    public int compare(TO_DetalleReciboFacturacion o1, TO_DetalleReciboFacturacion o2) {
                        return (int) (o1.getServicio() - o2.getServicio());
                    }
                });
                toDetallesColateral.add(new TO_DetalleReciboFacturacion(-1, "SUB-TOTAL", tbReciboColateral.getMontoPendiente()));
                toDetallesColateral.add(new TO_DetalleReciboFacturacion(-1, "IGV " + String.format("%.2f", Double.parseDouble(tbReciboColateral.getIgvUtilizado()) * 100) + " %", tbReciboColateral.getIgvCalculado()));
                toDetallesColateral.add(new TO_DetalleReciboFacturacion(-1, "REDONDEO", tbReciboColateral.getRedondeo()));
                toDetallesColateral.add(new TO_DetalleReciboFacturacion(-1, "TOTAL", tbReciboColateral.getTotalPendiente()));

                /*SETTEAR TO*/
                TbSolicitudServicio tbSolicitudServicio = tbReciboColateral.getTbSolicitudServicio();
                TbSolicitudClienteRucEstablecimiento tsre = tbSolicitudServicio.getTbSolicitudClienteRucEstablecimiento();
                List<TbSolicitudDatosComplementarios> datosComp = new ArrayList<TbSolicitudDatosComplementarios>(tbSolicitudServicio.getTbSolicitudDatosComplementariosCollection());
                String nomCliente = "", idCliente = "", dirCliente = "", dirPredio = "";
                for (TbSolicitudDatosComplementarios tsdc : datosComp) {
                    if (Parametro.IdTipoComplementoSolicitudT_SOLICITANTE.compare(tsdc.getTbSolicitudDatosComplementariosPK().getIdTipoComplementoSolicitudT())) {
                        nomCliente = Funciones.getNombreCompletoApellidosNombre(tsdc.getNombre(), tsdc.getApellidoPaterno(), tsdc.getApellidoMaterno());
                        idCliente = tsdc.getCodigoCliente().trim();
                        dirCliente = tsdc.getDireccion();
                    } else if (Parametro.IdTipoComplementoSolicitudT_PREDIO.compare(tsdc.getTbSolicitudDatosComplementariosPK().getIdTipoComplementoSolicitudT())) {
                        dirPredio = tsdc.getDireccion();
                    }
                }
                verlog.debug("cliente " + !nomCliente.isEmpty() + " predio " + !dirPredio.isEmpty());
                toDetallePagoDoble = new TO_DetallePagoDoble();
                toDetallePagoDoble.setCodRecibo(codigoRecibo);
                toDetallePagoDoble.setNombreCliente(!nomCliente.isEmpty() ? (idCliente + " - " + nomCliente) : (tbReciboColateral.getIdCliente() + " - " + tbReciboColateral.getNombreCompletoCliente()));
                toDetallePagoDoble.setDireccionSuministro(!dirPredio.isEmpty() ? dirPredio : dirCliente);
                toDetallePagoDoble.setNumInscripcion(tbReciboColateral.getNumInscripcion());
                toDetallePagoDoble.setIdEstadoReciboT(Integer.parseInt("" + tbReciboColateral.getIdEstadoReciboT()));
                toDetallePagoDoble.setDetalleRecibo(toDetallesColateral);
                TbTipoPagoRecibo tipoPago = tbReciboColateral.getTbTipoPagoRecibo();
                toDetallePagoDoble.setIdTipoPagoReciboT(tipoPago == null ? 0 : tipoPago.getIdCorrTipoPagoRecibo());
                toDetallePagoDoble.setFechaVencimiento(new Fecha(tbReciboColateral.getFechaVencimiento()).getFecha());
                toDetallePagoDoble.setFechaCancelado(tbReciboColateral.getFechaCancelado() != null ? new Fecha(tbReciboColateral.getFechaCancelado()).getFecha() : "");
                toDetallePagoDoble.setEstablecimiento(tsre != null ? tsre.getRazonSocial() : "");
                toDetallePagoDoble.setNumSolicitud(tbSolicitudServicio.getNumSolicitud());
            } else {
                throw new ExceptionAdministrarPagos("NO SE ENCONTR&Oacute; DETALLES DEL RECIBO COLATERAL CON C&Oacute;DIGO " + codigoRecibo);
            }
        } else {
            throw new ExceptionAdministrarPagos("NO SE ENCONTR&Oacute; RECIBO COLATERAL CON C&Oacute;DIGO " + codigoRecibo);
        }
        return toDetallePagoDoble;
    }

    @Override
    public TbSupervisor getTbSupervisor_CheckOficinaCierre_Pago(Session s, String dniRecaudador) {
        TbSupervisor supervisor = tbSupervisorFacadeLocal.buscar(s, dniRecaudador);
        TbOficinaRecaudacion tbOficinaRecaudacion;
        if (supervisor == null) {
            throw new ExceptionAdministrarPagos("UD NO ESTA REGISTRADO EN LA LISTA DE SUPERVISORES");
        }
        if (!supervisor.getFlagHabilitado()) {
            throw new ExceptionAdministrarPagos("UD. NO SE ENCUENTRA HABILITADO COMO SUPERVISOR");
        }

        tbOficinaRecaudacion = supervisor.getTbOficinaRecaudacion();
        if (supervisor.getTbOficinaRecaudacion() == null) {
            throw new ExceptionAdministrarPagos("UD NO ESTA ASIGNADO A UNA OFICINA DE RECAUDACION");
        }
        if (!supervisor.getTbOficinaRecaudacion().getFlagHabilitado()) {
            throw new ExceptionAdministrarPagos("SU OFICINA NO SE ENCUENTRA HABILITADA PARA RECAUDAR");
        }

        TbCierreCajero tbCierreCajero = tbCierreCajeroFacadeLocal.buscarPorRecaudadorFecha(s, dniRecaudador, Calendar.getInstance().getTime());
        if (tbCierreCajero != null) {
            throw new ExceptionAdministrarPagos("UD. YA HA CERRADO CAJA. NO SE PUEDE RECAUDAR");
        }
        List<TbCierreDiarioOficinaRecaudacion> listaTbCierreDiarioOficinaRecaudacions = tbCierreDiarioOficinaRecaudacionFacadeLocal.buscarPorOficinaFecha(s, tbOficinaRecaudacion.getIdCorrOficinaRecaudacion(), Calendar.getInstance().getTime());
        if (listaTbCierreDiarioOficinaRecaudacions != null && !listaTbCierreDiarioOficinaRecaudacions.isEmpty()) {
            throw new ExceptionAdministrarPagos("OFICINA YA HA CERRADO CAJA. NO SE PUEDE RECAUDAR");
        }
        return supervisor;
    }

    private TbRecaudador getTbRecaudador_VerificarDisponilidadCajayOficina(Session s) {
        String dniRecaudador = servicioUsuario.getDniUsuario();
        /*EVALUANDO SI USUARIO ES RECAUDADOR Y SI SE ENCUENTRA HABILITADO*/
        TbRecaudador recaudador = tbRecaudadorFacadeLocal.buscar(s, dniRecaudador);
        if (recaudador == null) {
            throw new ExceptionAdministrarPagos("UD NO ESTA REGISTRADO EN LA LISTA DE RECAUDADORES");
        } else {
            if (!recaudador.isFlagHabilitado()) {
                throw new ExceptionAdministrarPagos("UD. NO SE ENCUENTRA HABILITADO PARA RECAUDAR ");
            }
        }
        /*EVALUANDO SI LA OFICINA DEL RECAUDADOR EXISTE Y ESTA HABILITADA*/
        TbOficinaRecaudacion tbOficinaRecaudacion = recaudador.getTbOficinaRecaudacion();
        if (tbOficinaRecaudacion == null) {
            throw new ExceptionAdministrarPagos("UD NO ESTA ASIGNADO A UNA OFICINA DE RECAUDACION");
        }
        if (!tbOficinaRecaudacion.getFlagHabilitado()) {
            throw new ExceptionAdministrarPagos("SU OFICINA NO SE ENCUENTRA HABILITADA PARA RECAUDAR");
        }
        /*EVALUANDO SI EL RECAUDADOR YA CERRO CAJA*/
        TbCierreCajero tbCierreCajero = tbCierreCajeroFacadeLocal.buscarPorRecaudadorFecha(s, dniRecaudador, Calendar.getInstance().getTime());
        if (tbCierreCajero != null) {
            throw new ExceptionAdministrarPagos("UD. YA HA CERRADO CAJA. NO SE PUEDE RECAUDAR");
        }
        /*EVALUANDO SI LA OFICINA ESTA CERRADA*/
        List<TbCierreDiarioOficinaRecaudacion> listaTbCierreDiarioOficinaRecaudacions = tbCierreDiarioOficinaRecaudacionFacadeLocal.buscarPorOficinaFecha(s, tbOficinaRecaudacion.getIdCorrOficinaRecaudacion(), Calendar.getInstance().getTime());
        if (listaTbCierreDiarioOficinaRecaudacions != null && !listaTbCierreDiarioOficinaRecaudacions.isEmpty()) {
            throw new ExceptionAdministrarPagos("OFICINA YA HA CERRADO CAJA. NO SE PUEDE RECAUDAR");
        }
        return recaudador;
    }

    private TbReciboFacturacion getTbReciboFacturacion_Pago(TbReciboFacturacion tbReciboFacturacion, TbSupervisor tbSupervisor) {
        String dniSupervisor = servicioUsuario.getDniUsuario();
        Date now = Calendar.getInstance().getTime();
        tbReciboFacturacion.setIdEstadoReciboT(Short.parseShort(Parametro.IdEstadoPagoRF_CANCELADO.getVal())); //CANCELADO        
        tbReciboFacturacion.setFechaRegistroPago(now);
        tbReciboFacturacion.setIdUsuarioPago(dniSupervisor);
        tbReciboFacturacion.setIdProvinciaCancelado(tbSupervisor.getTbOficinaRecaudacion().getIdProvincia());
        tbReciboFacturacion.setIdDistritoCancelado(tbSupervisor.getTbOficinaRecaudacion().getIdDistrito());
        tbReciboFacturacion.setTbTipoPagoRecibo(new TbTipoPagoRecibo(Parametro.idTipoPagoRecibo_TRANSFERENCIA_ELECTRONICA.getInt()));
        return tbReciboFacturacion;
    }

    private PagoCuotasConvenios getPagoCuotasConvenio(Session s, TbReciboFacturacion tbReciboFacturacion) throws Exception {

        List<TbReciboFacturacionCargos> listTbReciboFacturacionCargos = new ArrayList<TbReciboFacturacionCargos>(tbReciboFacturacion.getTbReciboFacturacionCargosCollection());
        List<TbReciboFacturacionCargos> listTbReciboFacturacionCargos_Convenio = new ArrayList<TbReciboFacturacionCargos>(1);
        OrdenaListas.ordenarTbReciboFacturacionCargos(listTbReciboFacturacionCargos, true);

        verlog.debug(listTbReciboFacturacionCargos.toString());

        HashSet<TbConvenioCuotas> hsConvenioCuotases = new HashSet<TbConvenioCuotas>();
        HashSet<TbConvenio> hsConvenios = new HashSet<TbConvenio>();
        for (TbReciboFacturacionCargos tbReciboFacturacionCargos : listTbReciboFacturacionCargos) {
            Long idCorrConvenios = null;
            Integer numCuota = tbReciboFacturacionCargos.getNumCuota();
            if (numCuota != null && (idCorrConvenios = tbReciboFacturacionCargos.getIdCorrConvenios()) != null
                    && (Parametro.IdConcepto_CuotaConvenio.compare(tbReciboFacturacionCargos.getTbConceptos().getIdConcepto().toString())
                    || Parametro.IdConcepto_CuotaFraccionamientoDU.compare(tbReciboFacturacionCargos.getTbConceptos().getIdConcepto().toString())
                    || Parametro.IdConcepto_FONAVI.compare(tbReciboFacturacionCargos.getTbConceptos().getIdConcepto().toString()))) {
                TbConvenioCuotas tbConvenioCuotas = tbConvenioCuotasFacadeLocal.find(s, new TbConvenioCuotasPK(idCorrConvenios, numCuota));
                if (tbConvenioCuotas == null) {
                    throw new ExceptionConvenio("CUOTA " + numCuota + " DE CONVENIO " + idCorrConvenios + " NO ENCONTRADA");
                }
                TbConvenio tbConvenioTmp = new TbConvenio(idCorrConvenios);
                if (!hsConvenios.contains(tbConvenioTmp)) {
                    TbConvenio tbConvenio = tbConvenioCuotas.getTbConvenio();
                    hsConvenios.add(tbConvenio);
                }
                hsConvenioCuotases.add(tbConvenioCuotas);
                listTbReciboFacturacionCargos_Convenio.add(tbReciboFacturacionCargos);
            }
        }

        PagoCuotasConvenios pcc = calcularBajadaCuotaEnConvenio(s, hsConvenios, hsConvenioCuotases, tbReciboFacturacion, null);
        pcc.setListTbReciboFacturacionCargos(listTbReciboFacturacionCargos);
        pcc.setListTbReciboFacturacionCargos_Convenio(listTbReciboFacturacionCargos_Convenio);
        return pcc;
    }

    private PagoCuotasConvenios calcularBajadaCuotaEnConvenio(Session s, HashSet<TbConvenio> hsConvenios, HashSet<TbConvenioCuotas> hsConvenioCuotases, TbReciboFacturacion tbReciboFacturacion, TbNota tbNota) throws Exception {
        PagoCuotasConvenios pcc;
        List<TbConvenioRecibos> listaTbConvenioRecibos = new ArrayList<TbConvenioRecibos>();
        List<TbConvenioRecibosCargos> listaTbConvenioRecibosCargos = new ArrayList<TbConvenioRecibosCargos>();

        Map<TbConvenio, List<TbConvenioCuotas>> mapConvenioCuotas = new HashMap<TbConvenio, List<TbConvenioCuotas>>(hsConvenios.size());
        for (TbConvenio tbConvenio : hsConvenios) {
            String idEstadoConvenioT = tbConvenio.getIdEstadoConvenioT();
            Parametro estadoConvenio = Parametro.getEstadoConvenio(idEstadoConvenioT);
            switchConvenio:
            switch (estadoConvenio) {
                case IdEstadoConvenio_ACTIVO:
                    break switchConvenio;
//                case IdEstadoConvenio_ANULADO:
//                    throw new ExceptionConvenio("NO SE PUEDE BAJAR CONVENIO " + tbConvenio.getIdCorrConvenios() + " DEBIDO A QUE SE ENCUENTRA ANULADO");
                case IdEstadoConvenio_CONCLUIDO:
                    throw new ExceptionConvenio("NO SE PUEDE BAJAR CONVENIO " + tbConvenio.getIdCorrConvenios() + " DEBIDO A QUE HA CULMINADO");
                default:
                    throw new ExceptionConvenio("NO SE PUEDE BAJAR CONVENIO " + tbConvenio.getIdCorrConvenios() + " NO PRESENTA ESTADO " + estadoConvenio);
            }

            List<TbConvenioCuotas> lista = new ArrayList<TbConvenioCuotas>(1);
            for (TbConvenioCuotas tbConvenioCuotas : hsConvenioCuotases) {
                if (tbConvenio.equals(tbConvenioCuotas.getTbConvenio())) {
                    Parametro estadoCuotaConvenio = Parametro.getEstadoCuotaConvenio(tbConvenioCuotas.getIdEstadoCuotaT());
                    switchCuotaConvenio:
                    switch (estadoCuotaConvenio) {
                        case IdEstadoCuotaConvenioT_PENDIENTE:
                        case IdEstadoCuotaConvenioT_FACTURADA:
                        case IdEstadoCuotaConvenioT_REFINANCIADA: // preguntar a martin                           
                            lista.add(tbConvenioCuotas);
//                            hsConvenioCuotases.remove(tbConvenioCuotas);
                            break switchCuotaConvenio;
                        case IdEstadoCuotaConvenioT_ANULADA:
//                            hsConvenioCuotases.remove(tbConvenioCuotas);
                            verlog.debug("CUOTA DE CONVENIO " + tbConvenioCuotas + " ESTA ANULADA");
                            break switchCuotaConvenio;
                        case IdEstadoCuotaConvenioT_CANCELADA:
                            String mensaje = "NO SE PUEDE BAJAR CONVENIO " + tbConvenio.getIdCorrConvenios() + " DEBIDO A QUE YA TIENE CANCELADA LA CUOTA " + tbConvenioCuotas.getTbConvenioCuotasPK().getNumCuota();
                            throw new ExceptionConvenio(mensaje);
                    }
                }
            }
            mapConvenioCuotas.put(tbConvenio, lista);
        }

        verlog.debug(mapConvenioCuotas.toString());

        Set<TbConvenio> keySetTbConvenios = mapConvenioCuotas.keySet();

        forConvenio:
        for (TbConvenio tbConvenio : keySetTbConvenios) {
            if (!Parametro.getTipoConvenio(tbConvenio.getIdTipoConvenioT()).compare(Parametro.IdTipoConvenio_POR_ENCARGATURA.getVal())) {
                //            int countByTbConvenio = tbConvenioCuotasFacadeLocal.countByTbConvenio(s, tbConvenio.getIdCorrConvenios());
                List<TbConvenioCuotas> listaTbConvenioCuotases = mapConvenioCuotas.get(tbConvenio);
                List<TbConvenioRecibos> tbConvenioReciboses = (List<TbConvenioRecibos>) tbConvenio.getTbConvenioRecibosCollection();
                OrdenaListas.ordenarTbConvenioCuotas(listaTbConvenioCuotases, true);
                OrdenaListas.ordenarTbConvenioRecibos(tbConvenioReciboses, true);
                forConvenioCuota:
                for (TbConvenioCuotas tbConvenioCuotas : listaTbConvenioCuotases) {
                    BigDecimal montoCuotaConvenio = tbConvenioCuotas.getMonto();
                    String pkRecibo = tbConvenioCuotas.getTbConvenioCuotasPK().getIdCorrConvenios() + " - " + tbConvenioCuotas.getTbConvenioCuotasPK().getNumCuota();
                    verlog.debug("CUOTA DE CONVENIO  " + pkRecibo + " monto convenido " + montoCuotaConvenio + " tipo de convenio " + tbConvenio.getIdTipoConvenioT());

                    forConvenioRecibo:
                    for (TbConvenioRecibos tbConvenioRecibos : tbConvenioReciboses) {
                        if (!tbConvenioRecibos.getFlagPendiente()) {
                            continue forConvenioRecibo;
                        }
                        TbNota tbNotaConvenio = tbConvenioRecibos.getTbNota();
                        if (tbNotaConvenio != null && Parametro.IdTipoNotaT_CREDITO.compare(String.valueOf(tbNotaConvenio.getIdTipoNota()))) {
                            continue forConvenioRecibo;
                        }
                        TbNotaCobranza tbNotaCobranzaConvenio = tbConvenioRecibos.getTbNotaCobranza();
                        if (tbNotaCobranzaConvenio != null && (!Parametro.IdTipoOrigenNotaCobranza_REGULARIZACION_POR_SALDO_PENDIENTE.compare(tbNotaCobranzaConvenio.getIdTipoOrigenNotaCobranzaT()) && !Parametro.IdTipoOrigenNotaCobranza_REGULARIZACION_DE_REFINANCIAMIENTO.compare(tbNotaCobranzaConvenio.getIdTipoOrigenNotaCobranzaT()) && !Parametro.IdTipoOrigenNotaCobranza_ANULACION_PAGO_FAVOR.compare(tbNotaCobranzaConvenio.getIdTipoOrigenNotaCobranzaT()) && !Parametro.IdTipoOrigenNotaCobranza_ANTICIPO_FACTURADO.compare(tbNotaCobranzaConvenio.getIdTipoOrigenNotaCobranzaT())) && !Parametro.IdTipoOrigenNotaCobranza_TRASLADO_SALDO_CARGO.compare(tbNotaCobranzaConvenio.getIdTipoOrigenNotaCobranzaT())) {
                            continue forConvenioRecibo;
                        }
                        BigDecimal montoCuotaConvenioPendienteCargo = montoCuotaConvenio;
                        verlog.debug("\tRECIBO " + tbConvenioRecibos.getIdCorrConvenioDocumentos() + " MONTO PENDIENTE " + tbConvenioRecibos.getMontoPendienteActual() + " SALDO MONTO CONVENIO " + montoCuotaConvenio);

                        List<TbConvenioRecibosCargos> listaTbConvenioRecibosCargosPorPrioridad = tbConvenioRecibosCargosFacadeLocal.buscarTbConvenioRecibosCargosXIdCorrConvDocXPrioridad(s, tbConvenioRecibos);
                        //                    verlog.debug("\t\tCARGOS "+listaTbConvenioRecibosCargosPorPrioridad);
                        forConvenioReciboCargo:
                        for (TbConvenioRecibosCargos tbConvenioRecibosCargos : listaTbConvenioRecibosCargosPorPrioridad) {
                            boolean existe = listaTbConvenioRecibosCargos.contains(tbConvenioRecibosCargos);
                            if (existe) {
                                int indexOf = listaTbConvenioRecibosCargos.indexOf(tbConvenioRecibosCargos);
                                TbConvenioRecibosCargos tbConvenioRecibosCargosEvaluado = listaTbConvenioRecibosCargos.get(indexOf);
                                tbConvenioRecibosCargos = tbConvenioRecibosCargosEvaluado;//                         
                            }

                            if (!tbConvenioRecibosCargos.getFlagPendiente()) {
                                continue forConvenioReciboCargo;
                            }
                            String pkCargo = tbConvenioRecibosCargos.getTbConvenioRecibos().getIdCorrConvenioDocumentos() + " - " + tbConvenioRecibosCargos.getIdConcepto();
                            verlog.debug("\t\tCARGO " + pkCargo + " MONTO PENDIENTE " + tbConvenioRecibosCargos.getMontoPendienteActual() + " SALDO MONTO CONVENIO " + montoCuotaConvenioPendienteCargo);
                            BigDecimal diferencia = montoCuotaConvenioPendienteCargo.subtract(tbConvenioRecibosCargos.getMontoPendienteActual());
                            if (diferencia.signum() >= 0) {
                                verlog.debug("\t\t\tCARGO PAGADO, SALDO " + diferencia);
                                tbConvenioRecibosCargos.setFlagPendiente(false);
                                tbConvenioRecibosCargos.setMontoPendienteActual(BigDecimal.ZERO);
                                montoCuotaConvenioPendienteCargo = diferencia;
                                if (!existe) {
                                    listaTbConvenioRecibosCargos.add(tbConvenioRecibosCargos);
                                }
                                /*
                                 * VERIFICAR SI EL CARGO PAGADO ES CUOTA DE FONAVI PARA BAJAR LA CUOTA DEL CONVENIO
                                 */
                                if (Parametro.IdConcepto_FONAVI.compare("" + tbConvenioRecibosCargos.getIdConcepto())) {
                                    TbConvenioCuotas cuotaFonavi = obtenerCuotaFonaviCargoConvenio(s, tbConvenioRecibosCargos);
                                    if (cuotaFonavi != null) {
                                        hsConvenioCuotases.add(cuotaFonavi);
                                        /*VERIFICAR QUE NO EXISTEN CUOTAS PENDIENTES EN CONVENIO DE FONAVI*/
                                        TbConvenio convenioFonavi = cuotaFonavi.getTbConvenio();
                                        boolean finalizarConvenioFonavi = verificarCuotasPendientesConvenio(convenioFonavi);
                                        if (finalizarConvenioFonavi) {
                                            convenioFonavi.setIdEstadoConvenioT(Parametro.IdEstadoConvenio_CONCLUIDO.getVal());
                                            convenioFonavi.setFechaTermino(Calendar.getInstance().getTime());
                                            hsConvenios.add(convenioFonavi);
                                            verlog.debug("CONVENIO DE FONAVI " + tbConvenio.getIdCorrConvenios() + " SE TERMINO DE PAGAR ");
                                        }
                                        /*VERIFICAR QUE NO EXISTEN CUOTAS PENDIENTES*/
                                    }
                                }
                                /*
                                 * FIN VERIFICAR CUOTA FONAVI
                                 */
                            } else {
                                verlog.debug("\t\t\tCARGO PENDIENTE, SALDO " + diferencia.negate());
                                tbConvenioRecibosCargos.setMontoPendienteActual(diferencia.negate());
                                montoCuotaConvenioPendienteCargo = BigDecimal.ZERO;
                                if (!existe) {
                                    listaTbConvenioRecibosCargos.add(tbConvenioRecibosCargos);
                                }
                                break forConvenioReciboCargo;
                            }
                        }

                        BigDecimal diferencia = montoCuotaConvenio.subtract(tbConvenioRecibos.getMontoPendienteActual());
                        if (diferencia.signum() >= 0) {
                            verlog.debug("\tRECIBO PAGADO, SALDO " + diferencia);
                            tbConvenioRecibos.setFlagPendiente(false);
                            tbConvenioRecibos.setMontoPendienteActual(BigDecimal.ZERO);
                            montoCuotaConvenio = diferencia;
                            if (!listaTbConvenioRecibos.contains(tbConvenioRecibos)) {
                                listaTbConvenioRecibos.add(tbConvenioRecibos);
                            }
                        } else {
                            verlog.debug("\tRECIBO PENDIENTE, SALDO " + diferencia.negate());
                            tbConvenioRecibos.setMontoPendienteActual(diferencia.negate());
                            montoCuotaConvenio = BigDecimal.ZERO;
                            if (!listaTbConvenioRecibos.contains(tbConvenioRecibos)) {
                                listaTbConvenioRecibos.add(tbConvenioRecibos);
                            }
                            break forConvenioRecibo;
                        }
                    }
                    tbConvenioCuotas.setIdEstadoCuotaT(Parametro.IdEstadoCuotaConvenioT_CANCELADA.getVal());
                    if(tbReciboFacturacion != null) {
                        tbConvenioCuotas.setFechaPagoCuota(tbReciboFacturacion.getFechaCancelado());
                    }
                    verlog.debug("CUOTA CONVENIO " + pkRecibo + " SE TERMINO DE BAJAR, SALDO " + montoCuotaConvenio);
                }
            } else if (Parametro.getTipoConvenio(tbConvenio.getIdTipoConvenioT()).compare(Parametro.IdTipoConvenio_POR_ENCARGATURA.getVal())) {
                List<TbConvenioCuotas> listaTbConvenioCuotases = mapConvenioCuotas.get(tbConvenio);
                OrdenaListas.ordenarTbConvenioCuotas(listaTbConvenioCuotases, true);
                for (TbConvenioCuotas tbConvenioCuotas : listaTbConvenioCuotases) {
                    tbConvenioCuotas.setIdEstadoCuotaT(Parametro.IdEstadoCuotaConvenioT_CANCELADA.getVal());
                    if(tbReciboFacturacion != null) {
                        tbConvenioCuotas.setFechaPagoCuota(tbReciboFacturacion.getFechaCancelado());
                    }
                    verlog.debug("CUOTA CONVENIO FONAVI " + tbConvenioCuotas.getTbConvenioCuotasPK().getNumCuota() + " SE TERMINO DE BAJAR ");
                }
            }
            /*VERIFICAR QUE NO EXISTEN CUOTAS PENDIENTES*/
            boolean finalizarConvenio = verificarCuotasPendientesConvenio(tbConvenio);
            if (finalizarConvenio) {
                tbConvenio.setIdEstadoConvenioT(Parametro.IdEstadoConvenio_CONCLUIDO.getVal());
                tbConvenio.setFechaTermino(Calendar.getInstance().getTime());
                for (TbConvenioRecibos tbConvenioRecibos : tbConvenio.getTbConvenioRecibosCollection()) {
                    if (tbConvenioRecibos.getFlagPendiente()) {
                        tbConvenioRecibos.setFlagPendiente(Boolean.FALSE);
                        tbConvenioRecibos.setMontoPendienteActual(BigDecimal.ZERO);
                        for (TbConvenioRecibosCargos tempo : tbConvenioRecibos.getTbConvenioRecibosCargosCollection()) {
                            if (tempo.getFlagPendiente()) {
                                tempo.setFlagPendiente(Boolean.FALSE);
                                tempo.setMontoPendienteActual(BigDecimal.ZERO);
                                boolean existeCargo = listaTbConvenioRecibosCargos.contains(tempo);
                                if (existeCargo) {
                                    verlog.debug("*********** existe cargo ************");
                                    int indexOf = listaTbConvenioRecibosCargos.indexOf(tempo);
                                    listaTbConvenioRecibosCargos.set(indexOf, tempo);
                                } else {
                                    listaTbConvenioRecibosCargos.add(tempo);
                                }
                            }
                        }
                        boolean existeRecibo = listaTbConvenioRecibos.contains(tbConvenioRecibos);
                        if (existeRecibo) {
                            verlog.debug("*********** existe recibo ************");
                            int indexOf = listaTbConvenioRecibos.indexOf(tbConvenioRecibos);
                            listaTbConvenioRecibos.set(indexOf, tbConvenioRecibos);
                        } else {
                            listaTbConvenioRecibos.add(tbConvenioRecibos);
                        }
                    }
                }
                verlog.debug("CONVENIO " + tbConvenio.getIdCorrConvenios() + " SE TERMINO DE PAGAR ");
            }
            /*VERIFICAR QUE NO EXISTEN CUOTAS PENDIENTES*/
        }

        List<TbReciboFacturacion> listTbReciboFacturacionAfectados = new ArrayList<TbReciboFacturacion>(1);
        List<TbReciboColateral> listTbReciboColateralAfectados = new ArrayList<TbReciboColateral>(1);
        List<TbNota> listTbNotaAfectados = new ArrayList<TbNota>(1);
        List<TbNotaCobranza> listaNotasCobranzaAfectadas = new ArrayList<TbNotaCobranza>(1);
        for (TbConvenioRecibos tbConvenioRecibos : listaTbConvenioRecibos) {
            boolean flagPendiente = tbConvenioRecibos.getFlagPendiente();
            Parametro idEstadoReciboRF = Parametro.IdEstadoPagoRF_PAGO_PARCIAL_CONVENIO;
            Parametro idEstadoReciboRC = Parametro.IdEstadoPagoRC_PAGO_PARCIAL_CONVENIO;
            Parametro idEstadoReciboN = Parametro.IdEstadoPagoN_PAGO_PARCIAL_CONVENIO;
            Parametro idEstadoReciboNC = Parametro.IdEstadoNotaCobranza_PAGO_PARCIAL_CONVENIO;
            TbTipoPagoRecibo tbTipoPagoRecibo = null;
            Integer idProvinciaCancelado = null;
            Integer idDistritoCancelado = null;
            Date fechaCancelado = null;
            String idUsuarioPago = null;

            if (!flagPendiente) {
                idEstadoReciboRF = Parametro.IdEstadoPagoRF_PAGO_TOTAL_CONVENIO;
                idEstadoReciboRC = Parametro.IdEstadoPagoRC_PAGO_TOTAL_CONVENIO;
                idEstadoReciboN = Parametro.IdEstadoPagoN_PAGO_TOTAL_CONVENIO;
                idEstadoReciboNC = Parametro.IdEstadoNotaCobranza_APLICADA_CONVENIO;
                tbTipoPagoRecibo = new TbTipoPagoRecibo(Parametro.idTipoPagoRecibo_CONVENIO.getInt());
                idProvinciaCancelado = tbReciboFacturacion != null ? tbReciboFacturacion.getIdProvinciaCancelado() : tbNota.getIdProvinciaCancelado();
                idDistritoCancelado = tbReciboFacturacion != null ? tbReciboFacturacion.getIdDistritoCancelado() : tbNota.getIdDistritoCancelado();
                fechaCancelado = tbReciboFacturacion != null ? tbReciboFacturacion.getFechaCancelado() : tbNota.getFechaCancelado();
            }
            TbReciboFacturacion tbReciboFacturacionEnConvenio = tbConvenioRecibos.getTbReciboFacturacion();
            if (tbReciboFacturacionEnConvenio != null) {
                tbReciboFacturacionEnConvenio.setIdEstadoReciboT((short) idEstadoReciboRF.getInt());
                tbReciboFacturacionEnConvenio.setFechaCancelado(fechaCancelado);
                tbReciboFacturacionEnConvenio.setFechaRegistroPago(fechaCancelado);
                tbReciboFacturacionEnConvenio.setIdProvinciaCancelado(idProvinciaCancelado);
                tbReciboFacturacionEnConvenio.setIdDistritoCancelado(idDistritoCancelado);
                tbReciboFacturacionEnConvenio.setIdUsuarioPago(idUsuarioPago);
                tbReciboFacturacionEnConvenio.setTbTipoPagoRecibo(tbTipoPagoRecibo);
                listTbReciboFacturacionAfectados.add(tbReciboFacturacionEnConvenio);
            } else {
                TbNota tbNotaEnConvenio = tbConvenioRecibos.getTbNota();
                if (tbNotaEnConvenio != null) {
                    tbNotaEnConvenio.setIdEstadoNotaT((short) idEstadoReciboN.getInt());
                    tbNotaEnConvenio.setFechaCancelado(fechaCancelado);
                    tbNotaEnConvenio.setFechaRegistroPago(fechaCancelado);
                    tbNotaEnConvenio.setIdProvinciaCancelado(idProvinciaCancelado);
                    tbNotaEnConvenio.setIdDistritoCancelado(idDistritoCancelado);
                    tbNotaEnConvenio.setIdUsuarioPago(idUsuarioPago);
                    tbNotaEnConvenio.setTbTipoPagoRecibo(tbTipoPagoRecibo);
                    listTbNotaAfectados.add(tbNotaEnConvenio);
                } else {
                    TbReciboColateral tbReciboColateralEnConvenio = tbConvenioRecibos.getTbReciboColateral();
                    if (tbReciboColateralEnConvenio != null) {
                        tbReciboColateralEnConvenio.setIdEstadoReciboT((short) idEstadoReciboRC.getInt());
                        tbReciboColateralEnConvenio.setFechaCancelado(fechaCancelado);
                        tbReciboColateralEnConvenio.setIdProvinciaCancelado(idProvinciaCancelado);
                        tbReciboColateralEnConvenio.setIdDistritoCancelado(idDistritoCancelado);
                        tbReciboColateralEnConvenio.setIdUsuarioPago(idUsuarioPago);
                        tbReciboColateralEnConvenio.setTbTipoPagoRecibo(tbTipoPagoRecibo);
                        listTbReciboColateralAfectados.add(tbReciboColateralEnConvenio);
                    } else {
                        TbNotaCobranza tbNotaCobranzaEnConvenio = tbConvenioRecibos.getTbNotaCobranza();
                        if (tbNotaCobranzaEnConvenio != null) {
                            tbNotaCobranzaEnConvenio.setIdEstadoReciboT((Parametro.IdTipoOrigenNotaCobranza_REGULARIZACION_POR_SALDO_PENDIENTE.compare(tbNotaCobranzaEnConvenio.getIdTipoOrigenNotaCobranzaT()) || Parametro.IdTipoOrigenNotaCobranza_REGULARIZACION_DE_REFINANCIAMIENTO.compare(tbNotaCobranzaEnConvenio.getIdTipoOrigenNotaCobranzaT()) || Parametro.IdTipoOrigenNotaCobranza_ANULACION_PAGO_FAVOR.compare(tbNotaCobranzaEnConvenio.getIdTipoOrigenNotaCobranzaT()) || Parametro.IdTipoOrigenNotaCobranza_ANTICIPO_FACTURADO.compare(tbNotaCobranzaEnConvenio.getIdTipoOrigenNotaCobranzaT()) || Parametro.IdTipoOrigenNotaCobranza_TRASLADO_SALDO_CARGO.compare(tbNotaCobranzaEnConvenio.getIdTipoOrigenNotaCobranzaT()))
                                    ? (short) idEstadoReciboNC.getInt() : (short) Parametro.IdEstadoNotaCobranza_PAGO_TOTAL_CONVENIO.getInt());
                            tbNotaCobranzaEnConvenio.setFechaCancelado(fechaCancelado);
                            tbNotaCobranzaEnConvenio.setIdProvinciaCancelado(idProvinciaCancelado);
                            tbNotaCobranzaEnConvenio.setIdDistritoCancelado(idDistritoCancelado);
                            tbNotaCobranzaEnConvenio.setIdUsuarioPago(idUsuarioPago);
                            tbNotaCobranzaEnConvenio.setIdCorrTipoPagoRecibo(tbTipoPagoRecibo != null ? tbTipoPagoRecibo.getIdCorrTipoPagoRecibo() : null);
                            listaNotasCobranzaAfectadas.add(tbNotaCobranzaEnConvenio);
                        }
                    }
                }
            }
        }

        pcc = new PagoCuotasConvenios();
        pcc.setListTbConvenio(new ArrayList<TbConvenio>(hsConvenios));
        pcc.setListTbConvenioCuotas(new ArrayList<TbConvenioCuotas>(hsConvenioCuotases));

        pcc.setListTbConvenioRecibos(listaTbConvenioRecibos);
        pcc.setListTbConvenioRecibosCargos(listaTbConvenioRecibosCargos);

        pcc.setListTbNotaEnConvenio(listTbNotaAfectados);
        pcc.setListTbReciboColateralEnConvenio(listTbReciboColateralAfectados);
        pcc.setListTbReciboFacturacionEnConvenio(listTbReciboFacturacionAfectados);
        pcc.setListTbNotaCobranzaEnConvenio(listaNotasCobranzaAfectadas);

        verlog.debug("CONVENIOS A ACTUALIZAR");
        verlog.debug(pcc.getListTbConvenio().toString());
        verlog.debug("CUOTAS DE CONVENIO A ACTUALIZAR");
        verlog.debug(pcc.getListTbConvenioCuotas().toString());
        verlog.debug("RECIBOS DE CONVENIO A ACTUALIZAR");
        verlog.debug(pcc.getListTbConvenioRecibos().toString());
        verlog.debug("CARGOS DE LOS RECIBOS DE CONVENIO A ACTUALIZAR");
        verlog.debug(pcc.getListTbConvenioRecibosCargos().toString());
        verlog.debug("RECIBOS COLATERALES ASOCIADAS A CONVENIO A ACTUALIZAR");
        verlog.debug(pcc.getListTbReciboColateralEnConvenio().toString());
        verlog.debug("RECIBOS FACTURACION ASOCIADAS A CONVENIO A ACTUALIZAR");
        verlog.debug(pcc.getListTbReciboFacturacionEnConvenio().toString());
        verlog.debug("NOTAS ASOCIADAS A CONVENIO A ACTUALIZAR");
        verlog.debug(pcc.getListTbNotaEnConvenio().toString());
        return pcc;
    }

    private TbRecaudacionDiaria getTbRecaudacionDiaria_Pago(Session s, TbReciboFacturacion tbReciboFacturacion, TbSupervisor tbsupervisor, boolean estaEnSaneamiento, Long idCorrTicket) {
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
        if (estaEnSaneamiento) {
            tbRecaudacionDiaria.setMontoRecaudado(administrarPagosLocal.getPredioDeudasPendientesRecibosXIdCorrRecFac(s, tbReciboFacturacion.getIdCorrRecfac()).getMontoSaneamiento());
        } else {
            tbRecaudacionDiaria.setMontoRecaudado(tbReciboFacturacion.getTotalPendiente());
        }
        tbRecaudacionDiaria.setNumInscripcion(tbReciboFacturacion.getTbSuministro().getNumInscripcion());
        tbRecaudacionDiaria.setFlagSaneamiento(estaEnSaneamiento);
        tbRecaudacionDiaria.setIdCorrOficinaRecaudacion(tbsupervisor.getTbOficinaRecaudacion().getIdCorrOficinaRecaudacion());
        Long idCorrTicketInsertar = (idCorrTicket != null ? idCorrTicket : secuencia);
        tbRecaudacionDiaria.setIdCorrTicket(idCorrTicketInsertar);
        tbRecaudacionDiaria.setTbTipoPagoRecibo(tbReciboFacturacion.getTbTipoPagoRecibo());
        TbRecaudador tbRecaudador = tbRecaudadorFacadeLocal.buscar(s, tbReciboFacturacion.getIdUsuarioPago());
        tbRecaudacionDiaria.setIdGrupoRecaudadorT(tbRecaudador.getIdGrupoRecaudadorT());
        return tbRecaudacionDiaria;
    }

    @Override
    //USADO PARA GENERAR NNOTA DE COBRANZA POR SALDO A FAVOR EN PAGO POR APLICACION DE SALDO POSITIVO, PAGO DE PLANILLAS POR BANCOS, PAGO A CUENTA Y ANTICIPO
    public TbRecaudacionDiaria getRecaudacionDiaria_Pago(Session s, TbNotaCobranza tbNotaCobranza, PagoRecibo pagoRecibo, String dniRecaudador, Long idCorrOficina, Long idCorrTicket, Integer idMedioPagoT) {
        Fecha now = new Fecha();
        Long secuencia = Long.parseLong(s.createSQLQuery("SELECT nextval('se_corr_recaudacion_diaria')").uniqueResult().toString());
        TbRecaudacionDiaria recaudacionDiaria = new TbRecaudacionDiaria();
        recaudacionDiaria.setIdCorrRecaudacionDiaria(secuencia);
        recaudacionDiaria.setDniRecaudador(dniRecaudador);
        recaudacionDiaria.setDocumentoCodigo(tbNotaCobranza.getNcobCodigo());
        recaudacionDiaria.setDocumentoSerie(tbNotaCobranza.getNcobSerie());
        recaudacionDiaria.setDocumentoVerificacion(tbNotaCobranza.getNcobVerificacion());
        recaudacionDiaria.setFecha(now.getDate());
        recaudacionDiaria.setHora(now.getDate());
        recaudacionDiaria.setIdTipoComprobante(Parametro.IdTipoComprobante_BOLETA.getInt());
        recaudacionDiaria.setIdTipoDocumentoPagado(Parametro.IdTipoDocumentoPago_NOTA_COBRANZA.getInt());
        recaudacionDiaria.setMontoRecaudado(tbNotaCobranza.getTotalPendiente());
        recaudacionDiaria.setMontoRedondeo(BigDecimal.ZERO); // NO SE APLICARÁ REDONDEO
        recaudacionDiaria.setNumInscripcion(tbNotaCobranza.getNumInscripcion());
        recaudacionDiaria.setFlagSaneamiento(Boolean.FALSE);
        recaudacionDiaria.setIdCorrOficinaRecaudacion(idCorrOficina);
        recaudacionDiaria.setMontoEntregado(pagoRecibo.getMontoEntregado());
        recaudacionDiaria.setMontoVuelto(pagoRecibo.getMontoVuelto());
        recaudacionDiaria.setIdCorrTicket(idCorrTicket != null ? idCorrTicket : secuencia);
        recaudacionDiaria.setTbTipoPagoRecibo(new TbTipoPagoRecibo(tbNotaCobranza.getIdCorrTipoPagoRecibo()));
        recaudacionDiaria.setNumeroOperacionPos(pagoRecibo.getNumOperacionPos());
        recaudacionDiaria.setTbCheque(pagoRecibo.getTbCheque());
        TbRecaudador tbRecaudador = tbRecaudadorFacadeLocal.buscar(s, dniRecaudador);
        recaudacionDiaria.setIdGrupoRecaudadorT(tbRecaudador.getIdGrupoRecaudadorT());
        recaudacionDiaria.setIdMedioPagoT(idMedioPagoT);
        return recaudacionDiaria;
    }

    private void registrarAccion(Session s, int id_provincia, int id_distrito, int id_ciclo, int anio, int mes, int cantidad) throws Exception {
        Date now = Calendar.getInstance().getTime();
        TbAccion tbAccion = new TbAccion();
        tbAccion.setFechaRegistro(now);
        tbAccion.setIdProvincia(id_provincia);
        tbAccion.setIdDistrito(id_distrito);
        tbAccion.setIdCiclo(id_ciclo);
        tbAccion.setIdPeriodoAnio(anio);
        tbAccion.setIdPeriodoMes(mes);
        tbAccion.setIdUsuario(servicioUsuario.getDniUsuario());
        tbAccion.setFechaEnvio(now);
        tbAccion.setCantidad(cantidad);
        tbAccion.setFlagPorOcurrencia(Boolean.FALSE);
        tbAccion.setIdTipoServiceT(Parametro.IdTipoServiceT_CONTRATISTA.getVal());
        TbTipoClasificacionAccionArea tbTipoClasificacionAccionArea = (TbTipoClasificacionAccionArea) s.createQuery("from TbTipoClasificacionAccionArea as o where o.tbTipoClasificacionAccionAreaPK.idAreaT =? and o.tbTipoClasificacionAccionAreaPK.codTipoAccion =? and o.tbTipoClasificacionAccionAreaPK.idClasificacionAccionT ='M'").setInteger(0, Parametro.IdAreaCas_Facturacion.getInt()).setInteger(1, Parametro.IdTipoAccion_DistribucionRecibos.getInt()).uniqueResult();
        tbAccion.setTbTipoClasificacionAccionArea(tbTipoClasificacionAccionArea);
        s.persist(tbAccion);
    }

    /*
     * Cancelar cuota de FONAVI al pagar cargo de fonavi en convenio
     */
    private TbConvenioCuotas obtenerCuotaFonaviCargoConvenio(Session s, TbConvenioRecibosCargos cargoConvenio) {
        TbReciboFacturacion recFac = cargoConvenio.getTbConvenioRecibos().getTbReciboFacturacion();
        TbNota nt = cargoConvenio.getTbConvenioRecibos().getTbNota();
        Integer numCuota;
        Long idCorrConvenios;
        TbConvenioCuotas cuota = null;
        if (recFac != null) {
//            System.out.println("recFac: " + recFac.getIdCorrRecfac());
            for (TbReciboFacturacionCargos rfcargo : recFac.getTbReciboFacturacionCargosCollection()) {
                if (Parametro.IdConcepto_FONAVI.compare("" + rfcargo.getTbConceptos().getIdConcepto())) {
                    numCuota = rfcargo.getNumCuota();
                    idCorrConvenios = rfcargo.getIdCorrConvenios();
                    cuota = tbConvenioCuotasFacadeLocal.getCuotaConvenioXNumCuotaAndIdConvenio(s, numCuota, idCorrConvenios);
                    if (cuota != null) {
                        cuota.setIdEstadoCuotaT(Parametro.IdEstadoCuotaConvenioT_CANCELADA.getVal());
                    } else {
                        throw new ExceptionConvenio("*CUOTA NO ENCONTRADA " + numCuota + " DEL CONVENIO " + idCorrConvenios + ". RECIBO: " + recFac.getIdCorrRecfac());
                    }
                }
            }
        } else if (nt != null) {
            for (TbNotaDetalleCargos ntcargo : nt.getTbNotaDetalleCargosCollection()) {
                if (Parametro.IdConcepto_FONAVI.compare("" + ntcargo.getTbConceptos().getIdConcepto())) {
                    numCuota = ntcargo.getNumCuota();
                    idCorrConvenios = ntcargo.getTbConvenio().getIdCorrConvenios();
                    cuota = tbConvenioCuotasFacadeLocal.getCuotaConvenioXNumCuotaAndIdConvenio(s, numCuota, idCorrConvenios);
                    if (cuota != null) {
                        cuota.setIdEstadoCuotaT(Parametro.IdEstadoCuotaConvenioT_CANCELADA.getVal());
                    } else {
                        throw new ExceptionConvenio("*CUOTA NO ENCONTRADA " + numCuota + " DEL CONVENIO " + idCorrConvenios + ". NOTA: " + nt.getIdCorrTbNota());
                    }
                }
            }
        }
        return cuota;
    }

    /*
     * Verificar que existen cuotas pendientes de un convenio
     */

    private Boolean verificarCuotasPendientesConvenio(TbConvenio tbConvenio) {
        for (TbConvenioCuotas cuota : tbConvenio.getTbConvenioCuotasCollection()) {
            verlog.debug("convenio=" + cuota.getTbConvenioCuotasPK().getIdCorrConvenios() + " cuota=" + cuota.getTbConvenioCuotasPK().getNumCuota() + " estado=" + cuota.getIdEstadoCuotaT() + "---");
            if (cuota.getIdEstadoCuotaT().equals(Parametro.IdEstadoCuotaConvenioT_PENDIENTE.getVal())
                    || cuota.getIdEstadoCuotaT().equals(Parametro.IdEstadoCuotaConvenioT_FACTURADA.getVal())
                    || cuota.getIdEstadoCuotaT().equals(Parametro.IdEstadoCuotaConvenioT_REFINANCIADA.getVal())) {
                return false;
            }
        }
        return true;
    }

    @Override
    public String insertarAsientoContableRecibosFacturacionGenerados(int v_anio_facturacion, int v_mes_facturacion, int v_id_provincia, int v_id_distrito, int v_id_ciclo) throws Exception {
        Session s = null;
        String msj = null;
        try {
            s = Sesion.getSesionComercial();
            msj = administrarAsientosContabilidadDAO.insertarAsientoContableRecibosFacturacionGenerados(s, v_anio_facturacion, v_mes_facturacion, v_id_provincia, v_id_distrito, v_id_ciclo);
        } catch (Exception e) {
            throw e;
        } finally {
            Sesion.cerrarSession(s);
        }
        return msj;
    }

    @Override
    public TbReciboFacturacion obtenerReciboFacturacionByNumInscripcionPeriodo(long num_inscripcion, int anio, int mes) throws Exception {
        TbReciboFacturacion tbReciboFacturacion = null;
        Session s = null;
        try {
            s = Sesion.getSesionComercial();
            tbReciboFacturacion = (TbReciboFacturacion) s.getNamedQuery("TbReciboFacturacion.findByNumInscripcionPeriodo").setLong("numInscripcion", num_inscripcion).setInteger("anioFacturacion", anio).setInteger("mesFacturacion", mes).uniqueResult();
        } catch (Exception e) {
            throw e;
        } finally {
            Sesion.cerrarSession(s);
        }
        return tbReciboFacturacion;
    }

    private void pagarNotaReciboFacturacionPagoCero(TbReciboFacturacion tbReciboFacturacion, Session s) {
        Date now = Calendar.getInstance().getTime();
        TbNota tbNota = (TbNota) s.getNamedQuery("TbNota.findByIdCorrRecfac").setLong("idCorrRecfac", tbReciboFacturacion.getIdCorrRecfac()).uniqueResult();
        if (tbNota != null && (tbNota.getTotalPagoUsuario().compareTo(BigDecimal.ZERO) == 0)) {
            tbReciboFacturacion.setIdEstadoReciboT((short) Parametro.IdEstadoPagoRF_PAGO_CREDITO.getInt());
            tbReciboFacturacion.setFechaCancelado(now);
            tbNota.setIdEstadoNotaT((short) Parametro.IdEstadoPagoN_CANCELADO.getInt());
            tbNota.setFechaCancelado(now);
            s.update(tbNota);
            s.update(tbReciboFacturacion);
            s.flush();
        }

    }

    private void pagarNotaReciboColateralPagoCero(TbReciboColateral tbReciboColateral, Session s) {
        Date now = Calendar.getInstance().getTime();
        TbNota tbNota = (TbNota) s.getNamedQuery("TbNota.findByIdCorrReccol").setLong("idCorrReccol", tbReciboColateral.getIdCorrReccol()).uniqueResult();
        if (tbNota != null && (tbNota.getTotalPagoUsuario().compareTo(BigDecimal.ZERO) == 0)) {
            tbReciboColateral.setIdEstadoReciboT((short) Parametro.IdEstadoPagoRC_PAGO_CREDITO.getInt());
            tbReciboColateral.setFechaCancelado(now);
            tbNota.setIdEstadoNotaT((short) Parametro.IdEstadoPagoN_CANCELADO.getInt());
            tbNota.setFechaCancelado(now);
            s.update(tbNota);
            s.update(tbReciboColateral);
            s.flush();
        }

    }

    @Override
    public String generar_notas_recibo_facturacion_por_solicitud_aplicacion(Long numSolicitudAplicacion, String numRecibos, Boolean flagSinSeparacionDeuda) throws Exception {
        Session s = null;
        String mensaje = null;
        Transaction tx = null;
        int cantNotasCredito = 0, cantNotasDebito = 0, cantNotasCobranza = 0;
        try {
            s = Sesion.getSesionConsultasComercial();
            tx = s.beginTransaction();
            tx.begin();
            TbSolicitudAplicacion tbSolicitudAplicacion = (TbSolicitudAplicacion) s.get(TbSolicitudAplicacion.class, numSolicitudAplicacion);
            if (tbSolicitudAplicacion == null) throw new ExceptionComercial("SOLICITUD DE APLICACION NO EXISTE");
            TbReclamo tbReclamo = tbSolicitudAplicacion.getTbRecursoApelacion().getTbReclamo();
            if (tbReclamo == null) throw new ExceptionComercial("RECLAMO NO ENCONTRADO");
            TbSuministro suministro = tbReclamo.getTbSuministro();
            int idTipoServicioSuministro = Integer.parseInt(suministro.getIdTipoServicioT());
            if (suministro == null) throw new ExceptionComercial("SUMINISTRO NO ENCONTRADO");
            int id_provincia = suministro.getIdProvincia();
            int id_distrito = suministro.getIdDistrito();
            int id_ciclo = suministro.getTbCiclo().getTbCicloPK().getIdCiclo();
            int tipoTablaConsultar = Parametro.idTipoTablaConsultar_TB_SOLICITUD_APLICACION_MESES_REFACTURAR_CONCEPTOS.getInt();
            String recibosRefacturados = " ";
            if (tbReclamo.getTbTipoReclamoProblema().getIdCorrTipoReclamoProblema() != (long) Parametro.idTipoReclamoProblema_CONSUMO_ATRIBUIBLE_USUARIO_ANTERIOR.getInt()) { //No es por consumo atribuíble            
                Collection<TbSolicitudAplicacionMesesRefacturar> tbSolicitudAplicacionMesesRefacturarCollection = tbSolicitudAplicacion.getTbSolicitudAplicacionMesesRefacturarCollection();
                for (TbSolicitudAplicacionMesesRefacturar tbSolicitudAplicacionMesesRefacturar : tbSolicitudAplicacionMesesRefacturarCollection) {
                    BigDecimal numeroPatron = new BigDecimal("0.00");
                    if (tbSolicitudAplicacionMesesRefacturar.getIdTipoDocumentoPago() == Parametro.IdTipoDocumentoPago_RF.getInt()) {
                        TbReciboFacturacion tbReciboFacturacion = (TbReciboFacturacion) s.getNamedQuery("TbReciboFacturacion.findByIdCorrRecfac").setLong("idCorrRecfac", tbSolicitudAplicacionMesesRefacturar.getNumeroDocumento()).uniqueResult();
                        verlog.debug("monto: " + tbSolicitudAplicacionMesesRefacturar.getMonto() + " volumen: " + tbSolicitudAplicacionMesesRefacturar.getVolumen());
                        if (tbReciboFacturacion.getIdEstadoReciboT() == Parametro.IdEstadoPagoRF_RECLAMO.getInt()) {
                            recibosRefacturados = recibosRefacturados + tbReciboFacturacion.getReccolSerie() + "-" + tbReciboFacturacion.getReccolCodigo() + "-" + tbReciboFacturacion.getReccolVerificacion() + (" (") + String.format("%02d", tbReciboFacturacion.getMesFacturacion()) + "/" + ("" + tbReciboFacturacion.getAnioFacturacion()).substring(2) + "), ";
                            if (tbSolicitudAplicacionMesesRefacturar.getMonto().compareTo(numeroPatron) > 0) {
                                mensaje = administrarReciboDAOLocal.generar_nota_recibo_refacturado_by_monto(s, tipoTablaConsultar, tbSolicitudAplicacionMesesRefacturar.getIdTipoDocumentoPago(), tbReciboFacturacion.getIdCorrRecfac(), servicioUsuario.getDniUsuario(), tbSolicitudAplicacionMesesRefacturar.getIdCorrSolicitudAplicacionMesesRefacturar());
                            } else if (tbSolicitudAplicacionMesesRefacturar.getVolumen() >= 0) {
                                    mensaje = administrarReciboDAOLocal.generar_nota_recibo_refacturado_by_volumen(s, suministro.getNumInscripcion(), tbReciboFacturacion.getAnioFacturacion(), tbReciboFacturacion.getMesFacturacion(), id_provincia, id_distrito, id_ciclo, tbReciboFacturacion.getVolumenAgua() == 0 ? 0 : tbSolicitudAplicacionMesesRefacturar.getVolumen(), tbReciboFacturacion.getVolumenDesague() == 0 ? 0 : tbSolicitudAplicacionMesesRefacturar.getVolumen(), BigDecimal.ZERO, servicioUsuario.getDniUsuario(), Long.valueOf(0));//Se agregó campo numSolicitud para emision de notas por Volumen    
                            } else mensaje = administrarReciboDAOLocal.generar_nota_recibo_refacturado_by_monto(s, tipoTablaConsultar, tbSolicitudAplicacionMesesRefacturar.getIdTipoDocumentoPago(), tbReciboFacturacion.getIdCorrRecfac(), servicioUsuario.getDniUsuario(), tbSolicitudAplicacionMesesRefacturar.getIdCorrSolicitudAplicacionMesesRefacturar());//pagarNotaReciboFacturacionPagoCero(tbReciboFacturacion, s); SIGNIFICA QUE LA FACTURA SE VA A REBAJAR EN SU TOTALIDAD                                                                               
                            
                            if (mensaje.contains("EXITO") && Short.valueOf(Parametro.IdTipoNotaGeneradaT_CREDITO.getVal()).equals(tbSolicitudAplicacionMesesRefacturar.getIdTipoNotaGeneradaT()))  cantNotasCredito++;
                            if (mensaje.contains("EXITO") && Short.valueOf(Parametro.IdTipoNotaGeneradaT_DEBITO.getVal()).equals(tbSolicitudAplicacionMesesRefacturar.getIdTipoNotaGeneradaT())) cantNotasDebito++;
                        }
                    } else if (tbSolicitudAplicacionMesesRefacturar.getIdTipoDocumentoPago() == Parametro.IdTipoDocumentoPago_RC.getInt()) {
                        TbReciboColateral tbReciboColateral = (TbReciboColateral) s.getNamedQuery("TbReciboColateral.findByIdCorrReccol").setLong("idCorrReccol", tbSolicitudAplicacionMesesRefacturar.getNumeroDocumento()).uniqueResult();
                        if (tbReciboColateral.getIdEstadoReciboT() == Parametro.IdEstadoPagoRC_RECLAMO.getInt()) {
                            if (tbSolicitudAplicacionMesesRefacturar.getMonto().compareTo(numeroPatron) > 0) {} 
                            else if (tbSolicitudAplicacionMesesRefacturar.getVolumen() > 0) {}
                        }
                    } else if (tbSolicitudAplicacionMesesRefacturar.getIdTipoDocumentoPago() == Parametro.IdTipoDocumentoPago_NOTA.getInt()) {
                        TbNota tbNota = (TbNota) s.getNamedQuery("TbNota.findByIdCorrTbNota").setLong("idCorrTbNota", tbSolicitudAplicacionMesesRefacturar.getNumeroDocumento()).uniqueResult();
                        if (tbNota.getIdEstadoNotaT() == Parametro.IdEstadoPagoN_RECLAMO.getInt()) {
                            if (tbSolicitudAplicacionMesesRefacturar.getMonto().compareTo(numeroPatron) > 0) {} 
                            else if (tbSolicitudAplicacionMesesRefacturar.getVolumen() > 0) {}
                        }
                    }
                }
                if (cantNotasCredito != 0 || cantNotasDebito != 0) mensaje = "SE GENERÓ " + cantNotasCredito + " NOTA(S) DE CRÉDITO, " + cantNotasDebito + " NOTA(S) DE DÉBITO.";
                else mensaje = "SE GENERARON NOTAS SATISFACTORIAMENTE.";
            } else {
                if(!flagSinSeparacionDeuda) mensaje = administrarReciboDAOLocal.atenderReclamoConsumoAtribuibleUsuarioAnterior(s, suministro.getNumInscripcion(), servicioUsuario.getDniUsuario(), Parametro.IdTipoFinalizacionReclamoT_CONSUMO_ATRIBUIBLE_USUARIO_ANTERIOR_SOLICITUD_APLICACION.getInt(), numSolicitudAplicacion, numRecibos);
                else mensaje = "SE FINALIZÓ SOLICITUD DE APLICACIÓN SATISFACTORIAMENTE.";
            }
            tx.commit();
            s.close();//Para tener actualizados los atributos de la entidad modificados por SP, cerrar y abrir sesion
            s = Sesion.getSesionConsultasComercial();
            tx = s.beginTransaction();
            tbReclamo = (TbReclamo) s.get(TbReclamo.class, tbReclamo.getIdCorrReclamo());
            //tbReclamoFacadeLocal.revertirEstadoOriginalRecibosEnReclamo(s, tbReclamo);
            //tbReclamoFacadeLocal.derivarReclamoFinalizado(s, tbReclamo, Parametro.IdTipoFinalizacionReclamoT_REFACTURACION.getInt(), recibosRefacturados);
            tbReclamoFacadeLocal.finalizarProcesoReclamo(s, tbReclamo, (numRecibos == null) ? Parametro.IdTipoFinalizacionReclamoT_REFACTURACION_SOLICITUD_APLICACION : Parametro.IdTipoFinalizacionReclamoT_CONSUMO_ATRIBUIBLE_USUARIO_ANTERIOR_SOLICITUD_APLICACION, null, recibosRefacturados, tbSolicitudAplicacion.getIdCorrTbSolicitudAplicacion().toString(), false, null, Boolean.FALSE);
            tx.commit();
        } catch (Exception e) {
            verlog.warn("AdministrarRecibosBusiness, generar_notas_recibo_refacturado_por_solicitud_aplicacion-------->" + e.getMessage());
            if (tx != null) tx.rollback();
            throw e;
        } finally {
            Sesion.cerrarSession(s);
        }
        return mensaje;
    }

    @Override
    public String generar_notas_recibo_facturacion_por_queja(Long numQueja, String numRecibos, Boolean flagSinSeparacionDeuda) throws Exception {
        Session s = null;
        String mensaje = null;
        Transaction tx = null;
        int cantNotasCredito = 0, cantNotasDebito = 0, cantNotasCobranza = 0;
        try {
            s = Sesion.getSesionConsultasComercial();
            tx = s.beginTransaction();
            tx.begin();
            TbQueja tbQueja = (TbQueja) s.get(TbQueja.class, numQueja);
            if (tbQueja == null) throw new ExceptionComercial("QUEJA NO EXISTE");
            TbReclamo tbReclamo = (TbReclamo) s.get(TbReclamo.class, tbQueja.getIdCorrProblemaReclamo());
            if (tbReclamo == null) throw new ExceptionComercial("RECLAMO NO ENCONTRADO");
            TbSuministro suministro = tbQueja.getTbSuministro();
            int idTipoServicioSuministro = Integer.parseInt(suministro.getIdTipoServicioT());
            if (suministro == null) throw new ExceptionComercial("SUMINISTRO NO ENCONTRADO");
            int id_provincia = suministro.getIdProvincia();
            int id_distrito = suministro.getIdDistrito();
            int id_ciclo = suministro.getTbCiclo().getTbCicloPK().getIdCiclo();
            int tipoTablaConsultar = Parametro.idTipoTablaConsultar_TB_QUEJA_MESES_REFACTURAR_CONCEPTOS.getInt();
            String recibosRefacturados = " ";
            if (tbQueja.getTbTipoReclamoProblema().getIdCorrTipoReclamoProblema() != (long) Parametro.idTipoReclamoProblema_CONSUMO_ATRIBUIBLE_USUARIO_ANTERIOR.getInt()) { //No es por consumo atribuíble            
                Collection<TbQuejaResolucionSunassMesesRefacturar> tbQuejaRefacturarCollection = tbQueja.getTbQuejaResolucionSunassMesesRefacturarCollection();
                for (TbQuejaResolucionSunassMesesRefacturar tbQuejaResolucionSunassMesesRefacturar : tbQuejaRefacturarCollection) {
                    BigDecimal numeroPatron = new BigDecimal("0.00");
                    if (tbQuejaResolucionSunassMesesRefacturar.getIdTipoDocumentoPago() == Parametro.IdTipoDocumentoPago_RF.getInt()) {
                        TbReciboFacturacion tbReciboFacturacion = (TbReciboFacturacion) s.getNamedQuery("TbReciboFacturacion.findByIdCorrRecfac").setLong("idCorrRecfac", tbQuejaResolucionSunassMesesRefacturar.getNumeroDocumento()).uniqueResult();
                        verlog.debug("monto: " + tbQuejaResolucionSunassMesesRefacturar.getMonto() + " volumen: " + tbQuejaResolucionSunassMesesRefacturar.getVolumen());
                        if (tbReciboFacturacion.getIdEstadoReciboT() == Parametro.IdEstadoPagoRF_RECLAMO.getInt() /*|| tbReciboFacturacion.getIdEstadoReciboT() == Parametro.IdEstadoPagoRF_QUEJA.getInt()*/) {
                            recibosRefacturados = recibosRefacturados + tbReciboFacturacion.getReccolSerie() + "-" + tbReciboFacturacion.getReccolCodigo() + "-" + tbReciboFacturacion.getReccolVerificacion() + (" (") + String.format("%02d", tbReciboFacturacion.getMesFacturacion()) + "/" + ("" + tbReciboFacturacion.getAnioFacturacion()).substring(2) + "), ";
                            if (tbQuejaResolucionSunassMesesRefacturar.getMonto().compareTo(numeroPatron) > 0) {
                                mensaje = administrarReciboDAOLocal.generar_nota_recibo_refacturado_by_monto(s, tipoTablaConsultar, tbQuejaResolucionSunassMesesRefacturar.getIdTipoDocumentoPago(), tbReciboFacturacion.getIdCorrRecfac(), servicioUsuario.getDniUsuario(), tbQuejaResolucionSunassMesesRefacturar.getIdCorrQuejaResolucionSunassMesesRefacturar());
                            } else if (tbQuejaResolucionSunassMesesRefacturar.getVolumen() >= 0) {                                                               
                                mensaje = administrarReciboDAOLocal.generar_nota_recibo_refacturado_by_volumen(s, suministro.getNumInscripcion(), 
                                        tbReciboFacturacion.getAnioFacturacion(), tbReciboFacturacion.getMesFacturacion(), id_provincia, id_distrito, id_ciclo, 
                                        tbReciboFacturacion.getVolumenAgua() == 0 ? 0 : tbQuejaResolucionSunassMesesRefacturar.getVolumen(), 
                                        tbReciboFacturacion.getVolumenDesague() == 0 ? 0 : tbQuejaResolucionSunassMesesRefacturar.getVolumen(), 
                                        BigDecimal.ZERO, servicioUsuario.getDniUsuario(), Long.valueOf(0));//Se agregó campo numSolicitud para emision de notas por Volumen    
                            } else mensaje = administrarReciboDAOLocal.generar_nota_recibo_refacturado_by_monto(s, tipoTablaConsultar, tbQuejaResolucionSunassMesesRefacturar.getIdTipoDocumentoPago(), tbReciboFacturacion.getIdCorrRecfac(), servicioUsuario.getDniUsuario(), tbQuejaResolucionSunassMesesRefacturar.getIdCorrQuejaResolucionSunassMesesRefacturar());//pagarNotaReciboFacturacionPagoCero(tbReciboFacturacion, s); SIGNIFICA QUE LA FACTURA SE VA A REBAJAR EN SU TOTALIDAD                                                   
                            
                            if (mensaje.contains("EXITO") && Short.valueOf(Parametro.IdTipoNotaGeneradaT_CREDITO.getVal()).equals(tbQuejaResolucionSunassMesesRefacturar.getIdTipoNotaGeneradaT())) cantNotasCredito++;
                            if (mensaje.contains("EXITO") && Short.valueOf(Parametro.IdTipoNotaGeneradaT_DEBITO.getVal()).equals(tbQuejaResolucionSunassMesesRefacturar.getIdTipoNotaGeneradaT())) cantNotasDebito++;
                        }
                    } else if (tbQuejaResolucionSunassMesesRefacturar.getIdTipoDocumentoPago() == Parametro.IdTipoDocumentoPago_RC.getInt()) {
                        TbReciboColateral tbReciboColateral = (TbReciboColateral) s.getNamedQuery("TbReciboColateral.findByIdCorrReccol").setLong("idCorrReccol", tbQuejaResolucionSunassMesesRefacturar.getNumeroDocumento()).uniqueResult();
                        System.out.println(tbReciboColateral.getIdEstadoReciboT()+"-----");
                        if (tbReciboColateral.getIdEstadoReciboT() == Parametro.IdEstadoPagoRC_QUEJA.getInt()) {
                            if (tbQuejaResolucionSunassMesesRefacturar.getMonto().compareTo(numeroPatron) > 0) {} 
                            else if (tbQuejaResolucionSunassMesesRefacturar.getVolumen() > 0) {}
                        }
                    } else if (tbQuejaResolucionSunassMesesRefacturar.getIdTipoDocumentoPago() == Parametro.IdTipoDocumentoPago_NOTA.getInt()) {
                        TbNota tbNota = (TbNota) s.getNamedQuery("TbNota.findByIdCorrTbNota").setLong("idCorrTbNota", tbQuejaResolucionSunassMesesRefacturar.getNumeroDocumento()).uniqueResult();
                        if (tbNota.getIdEstadoNotaT() == Parametro.IdEstadoPagoN_QUEJA.getInt()) {
                            if (tbQuejaResolucionSunassMesesRefacturar.getMonto().compareTo(numeroPatron) > 0) {} 
                            else if (tbQuejaResolucionSunassMesesRefacturar.getVolumen() > 0) {}
                        }
                    }
                }
                if (cantNotasCredito != 0 || cantNotasDebito != 0) mensaje = "SE GENERÓ " + cantNotasCredito + " NOTA(S) DE CRÉDITO, " + cantNotasDebito + " NOTA(S) DE DÉBITO.";
                else mensaje = "SE GENERARON NOTAS SATISFACTORIAMENTE.";               
            } else {
                //System.out.println("falta programar por separacion de deuda :(");
                if(!flagSinSeparacionDeuda) mensaje = administrarReciboDAOLocal.atenderReclamoConsumoAtribuibleUsuarioAnterior(s, suministro.getNumInscripcion(), servicioUsuario.getDniUsuario(), Parametro.IdTipoFinalizacionReclamoT_REFACTURACION_QUEJA.getInt(), numQueja, numRecibos);
                else mensaje = "SE FINALIZÓ QUEJA SATISFACTORIAMENTE.";
            }
            tx.commit();
            s.close();//Para tener actualizados los atributos de la entidad modificados por SP, cerrar y abrir sesion
            s = Sesion.getSesionConsultasComercial();
            tx = s.beginTransaction();
            tbReclamo = (TbReclamo) s.get(TbReclamo.class, tbReclamo.getIdCorrReclamo());
            tbQueja = (TbQueja) s.get(TbQueja.class, tbQueja.getIdCorrQueja());
            if(!Boolean.TRUE.equals(tbReclamo.getFlagReclamoFinalizado())) tbReclamoFacadeLocal.finalizarProcesoReclamo(s, tbReclamo, Parametro.IdTipoFinalizacionReclamoT_REFACTURACION_QUEJA, null, recibosRefacturados, tbQueja.getIdCorrQueja().toString(), false, null, Boolean.FALSE);
            tbQuejaFacadeLocal.finalizarProcesoQueja(s, tbQueja, Parametro.IdTipoFinalizacionQuejaT_REFACTURACION, recibosRefacturados, tbQueja.getIdCorrQueja().toString(), null, Boolean.FALSE);
            tx.commit();
        } catch (Exception e) {
            verlog.warn("AdministrarRecibosBusiness, generar_notas_recibo_refacturado_por_queja-------->" + e.getMessage());
            if (tx != null) tx.rollback();
            throw e;
        } finally {
            Sesion.cerrarSession(s);
        }
        return mensaje;
    }
    
    @Override
    public String generar_notas_recibo_facturacion_por_recurso_reconsideracion(Long numRecursoReconsideracion, Boolean clienteImpugna, String numRecibos, Boolean flagSinSeparacionDeuda) throws Exception {
        Session s = null;
        String mensaje = null;
        Transaction tx = null;
        int cantNotasCredito = 0, cantNotasDebito = 0, cantNotasCobranza = 0;
        try {
            s = Sesion.getSesionConsultasComercial();
            tx = s.beginTransaction();
            tx.begin();
            TbRecursoReconsideracion tbRecursoReconsideracion = (TbRecursoReconsideracion) s.get(TbRecursoReconsideracion.class, numRecursoReconsideracion);
            if (tbRecursoReconsideracion == null) throw new ExceptionComercial("RECURSO DE RECONSIDERACIÓN NO ENCONTRADO");
            TbReclamo tbReclamo = tbRecursoReconsideracion.getTbReclamo();
            if (tbReclamo == null) throw new ExceptionComercial("RECLAMO NO ENCONTRADO");           
            TbSuministro suministro = tbReclamo.getTbSuministro();
            if (suministro == null) throw new ExceptionComercial("SUMINISTRO NO ENCONTRADO");
            //int idTipoServicioSuministro = Integer.parseInt(suministro.getIdTipoServicioT());//SE VERIFICA SI EL VOLUMEN DE AGUA Y/O DESAGUA DEL RECIBO
            int id_provincia = suministro.getIdProvincia();
            int id_distrito = suministro.getIdDistrito();
            int id_ciclo = suministro.getTbCiclo().getTbCicloPK().getIdCiclo();
            int tipoTablaConsultar = Parametro.idTipoTablaConsultar_TB_RECURSO_RECONSIDERACION_MESES_REFACTURAR_CONCEPTOS.getInt();
            String recibosRefacturados = " ";
            TbNegociacion tbNegociacion = (TbNegociacion) s.getNamedQuery("TbNegociacion.findByIdRecursoReconsideracion").setLong("idCorrRecursoReconsideracion", tbRecursoReconsideracion.getIdCorrRecursoReconsideracion()).uniqueResult();
            if (tbNegociacion != null) {
                if (tbReclamo.getTbTipoReclamoProblema().getIdCorrTipoReclamoProblema() != (long) Parametro.idTipoReclamoProblema_CONSUMO_ATRIBUIBLE_USUARIO_ANTERIOR.getInt()) { //No es por consumo atribuíble
                    Collection<TbRecursoReconsideracionMesesRefacturar> tbRecursoReconsideracionMesesRefacturarCollection = tbNegociacion.getTbRecursoReconsideracionMesesRefacturarCollection();
                    for (TbRecursoReconsideracionMesesRefacturar tbRecursoReconsideracionMesesRefacturar : tbRecursoReconsideracionMesesRefacturarCollection) {
                        BigDecimal numeroPatron = new BigDecimal("0.00");
                        if (tbRecursoReconsideracionMesesRefacturar.getIdTipoDocumentoPago() == Parametro.IdTipoDocumentoPago_RF.getInt()) {
                            TbReciboFacturacion tbReciboFacturacion = (TbReciboFacturacion) s.getNamedQuery("TbReciboFacturacion.findByIdCorrRecfac").setLong("idCorrRecfac", tbRecursoReconsideracionMesesRefacturar.getNumeroDocumento()).uniqueResult();
                            if (tbReciboFacturacion.getIdEstadoReciboT() == Parametro.IdEstadoPagoRF_RECLAMO.getInt()) {
                                recibosRefacturados = recibosRefacturados + tbReciboFacturacion.getReccolSerie() + "-" + tbReciboFacturacion.getReccolCodigo() + "-" + tbReciboFacturacion.getReccolVerificacion() + (" (") + String.format("%02d", tbReciboFacturacion.getMesFacturacion()) + "/" + ("" + tbReciboFacturacion.getAnioFacturacion()).substring(2) + "), ";
                                if (tbRecursoReconsideracionMesesRefacturar.getMonto().compareTo(numeroPatron) > 0) {
                                    mensaje = administrarReciboDAOLocal.generar_nota_recibo_refacturado_by_monto(s, tipoTablaConsultar, tbRecursoReconsideracionMesesRefacturar.getIdTipoDocumentoPago(), tbReciboFacturacion.getIdCorrRecfac(), servicioUsuario.getDniUsuario(), tbRecursoReconsideracionMesesRefacturar.getIdCorrRecursoReconsideracionMesesRefacturar());
                                } else if (tbRecursoReconsideracionMesesRefacturar.getVolumen() >= 0) {
                                    mensaje = administrarReciboDAOLocal.generar_nota_recibo_refacturado_by_volumen(s, suministro.getNumInscripcion(), tbReciboFacturacion.getAnioFacturacion(), tbReciboFacturacion.getMesFacturacion(), id_provincia, id_distrito, id_ciclo, tbReciboFacturacion.getVolumenAgua() == 0 ? 0 : tbRecursoReconsideracionMesesRefacturar.getVolumen(), tbReciboFacturacion.getVolumenDesague() == 0 ? 0 : tbRecursoReconsideracionMesesRefacturar.getVolumen(), BigDecimal.ZERO, servicioUsuario.getDniUsuario(), Long.valueOf(0));//Se agregó campo numSolicitud para emision de notas por Volumen                             
                                } else mensaje = administrarReciboDAOLocal.generar_nota_recibo_refacturado_by_monto(s, tipoTablaConsultar, tbRecursoReconsideracionMesesRefacturar.getIdTipoDocumentoPago(), tbReciboFacturacion.getIdCorrRecfac(), servicioUsuario.getDniUsuario(), tbRecursoReconsideracionMesesRefacturar.getIdCorrRecursoReconsideracionMesesRefacturar());//pagarNotaReciboFacturacionPagoCero(tbReciboFacturacion, s); SIGNIFICA QUE LA FACTURA SE VA A REBAJAR EN SU TOTALIDAD                                            
                                
                                if (mensaje.contains("EXITO") && Short.valueOf(Parametro.IdTipoNotaGeneradaT_CREDITO.getVal()).equals(tbRecursoReconsideracionMesesRefacturar.getIdTipoNotaGeneradaT())) cantNotasCredito++;
                                if (mensaje.contains("EXITO") && Short.valueOf(Parametro.IdTipoNotaGeneradaT_DEBITO.getVal()).equals(tbRecursoReconsideracionMesesRefacturar.getIdTipoNotaGeneradaT())) cantNotasDebito++;
                            }
                        } else if (tbRecursoReconsideracionMesesRefacturar.getIdTipoDocumentoPago() == Parametro.IdTipoDocumentoPago_RC.getInt()) {
                            TbReciboColateral tbReciboColateral = (TbReciboColateral) s.getNamedQuery("TbReciboColateral.findByIdCorrReccol").setLong("idCorrReccol", tbRecursoReconsideracionMesesRefacturar.getNumeroDocumento()).uniqueResult();
                            if (tbReciboColateral.getIdEstadoReciboT() == Parametro.IdEstadoPagoRC_RECLAMO.getInt()) {
                                if (tbRecursoReconsideracionMesesRefacturar.getMonto().compareTo(numeroPatron) > 0) {} 
                                else if (tbRecursoReconsideracionMesesRefacturar.getVolumen() > 0) {}
                            }
                        } else if (tbRecursoReconsideracionMesesRefacturar.getIdTipoDocumentoPago() == Parametro.IdTipoDocumentoPago_NOTA.getInt()) {
                            TbNota tbNota = (TbNota) s.getNamedQuery("TbNota.findByIdCorrTbNota").setLong("idCorrTbNota", tbRecursoReconsideracionMesesRefacturar.getNumeroDocumento()).uniqueResult();
                            if (tbNota.getIdEstadoNotaT() == Parametro.IdEstadoPagoN_RECLAMO.getInt()) {
                                if (tbRecursoReconsideracionMesesRefacturar.getMonto().compareTo(numeroPatron) > 0) {} 
                                else if (tbRecursoReconsideracionMesesRefacturar.getVolumen() > 0) {}
                            }
                        }
                    }
                    if (cantNotasCredito != 0 || cantNotasDebito != 0) mensaje = "SE GENERÓ " + cantNotasCredito + " NOTA(S) DE CRÉDITO, " + cantNotasDebito + " NOTA(S) DE DÉBITO.";
                    else mensaje = "SE GENERARON NOTAS SATISFACTORIAMENTE.";
                } else {
                    if(!flagSinSeparacionDeuda) mensaje = administrarReciboDAOLocal.atenderReclamoConsumoAtribuibleUsuarioAnterior(s, suministro.getNumInscripcion(), servicioUsuario.getDniUsuario(), Parametro.IdTipoFinalizacionReclamoT_CONSUMO_ATRIBUIBLE_USUARIO_ANTERIOR_RECONSIDERACION.getInt(), numRecursoReconsideracion, numRecibos);
                    else mensaje = "SE FINALIZÓ RECURSO DE RECONSIDERACIÓN SATISFACTORIAMENTE.";                    
                }
                tx.commit();
                s.close();//Para tener actualizados los atributos de la entidad modificados por SP, cerrar y abrir sesion
                s = Sesion.getSesionConsultasComercial();
                tx = s.beginTransaction();
                tbReclamo = (TbReclamo) s.get(TbReclamo.class, tbReclamo.getIdCorrReclamo());
                if (clienteImpugna != null) tbRecursoReconsideracion.getTbNegociacion().setFlagClienteImpugna(clienteImpugna);
                //tbReclamoFacadeLocal.revertirEstadoOriginalRecibosEnReclamo(s, tbReclamo);
                //tbReclamoFacadeLocal.derivarReclamoFinalizado(s, tbReclamo, Parametro.IdTipoFinalizacionReclamoT_REFACTURACION.getInt(), recibosRefacturados);
                tbReclamoFacadeLocal.finalizarProcesoReclamo(s, tbReclamo, (numRecibos == null) ? Parametro.IdTipoFinalizacionReclamoT_REFACTURACION_RECONSIDERACION : Parametro.IdTipoFinalizacionReclamoT_CONSUMO_ATRIBUIBLE_USUARIO_ANTERIOR_RECONSIDERACION, null, recibosRefacturados, tbRecursoReconsideracion.getIdCorrRecursoReconsideracion().toString(), false, null, Boolean.FALSE);
                tx.commit();
            } else throw new ExceptionComercial("NEGOCIACIÓN NO ENCONTRADA");
        } catch (Exception e) {
            verlog.warn("AdministrarRecibosBusiness, generar_notas_recibo_refacturado_por_recurso_reconsideracion-------->" + e.getMessage());
            if (tx != null) tx.rollback();
            throw e;
        } finally {
            Sesion.cerrarSession(s);
        }
        return mensaje;
    }

    @Override
    public String generar_notas_recibo_facturacion_por_reclamo(Long numReclamo, Boolean clienteImpugna, String numRecibos, Boolean flagSinSeparacionDeuda) throws Exception {
        Session s = null;
        String mensaje = null;
        Transaction tx = null;
        int cantNotasCredito = 0, cantNotasDebito = 0, cantNotasCobranza = 0;
        try {
            s = Sesion.getSesionConsultasComercial();
            tx = s.beginTransaction();
            tx.begin();
            TbReclamo tbReclamo = (TbReclamo) s.get(TbReclamo.class, numReclamo);
            TbSuministro suministro = tbReclamo.getTbSuministro();
            if (suministro == null) throw new ExceptionComercial("SUMINISTRO NO ENCONTRADO");
            int id_provincia = suministro.getIdProvincia();
            int id_distrito = suministro.getIdDistrito();
            int id_ciclo = suministro.getTbCiclo().getTbCicloPK().getIdCiclo();
            int tipoTablaConsultar = Parametro.idTipoTablaConsultar_TB_RECLAMO_MESES_REFACTURAR_CONCEPTOS.getInt();
            String recibosRefacturados = " ";
            if (tbReclamo != null) {
//                 System.out.println("1");
                if (tbReclamo.getTbTipoReclamoProblema().getIdCorrTipoReclamoProblema() != (long) Parametro.idTipoReclamoProblema_CONSUMO_ATRIBUIBLE_USUARIO_ANTERIOR.getInt()) { //No es por consumo atribuíble                     
                    Collection<TbReclamoMesesRefacturar> tbReclamoMesesRefacturarCollection = tbReclamo.getTbNegociacion().getTbReclamoMesesRefacturarCollection();
                    for (TbReclamoMesesRefacturar tbReclamoMesesRefacturar : tbReclamoMesesRefacturarCollection) {
                        BigDecimal numeroPatron = new BigDecimal("0.00");
                        if (tbReclamoMesesRefacturar.getIdTipoDocumentoPago() == Parametro.IdTipoDocumentoPago_RF.getInt()) {
                            TbReciboFacturacion tbReciboFacturacion = (TbReciboFacturacion) s.getNamedQuery("TbReciboFacturacion.findByIdCorrRecfac").setLong("idCorrRecfac", tbReclamoMesesRefacturar.getNumeroDocumento()).uniqueResult();
                            if (tbReciboFacturacion.getIdEstadoReciboT() == Parametro.IdEstadoPagoRF_RECLAMO.getInt()) {
                                recibosRefacturados = recibosRefacturados + tbReciboFacturacion.getReccolSerie() + "-" + tbReciboFacturacion.getReccolCodigo() + "-" + tbReciboFacturacion.getReccolVerificacion() + (" (") + String.format("%02d", tbReciboFacturacion.getMesFacturacion()) + "/" + ("" + tbReciboFacturacion.getAnioFacturacion()).substring(2) + "), ";
                                if (tbReclamoMesesRefacturar.getMonto().compareTo(numeroPatron) > 0) {
                                    mensaje = administrarReciboDAOLocal.generar_nota_recibo_refacturado_by_monto(s, tipoTablaConsultar, tbReclamoMesesRefacturar.getIdTipoDocumentoPago(), tbReciboFacturacion.getIdCorrRecfac(), servicioUsuario.getDniUsuario(), tbReclamoMesesRefacturar.getIdCorrReclamoMesesRefacturar());
                                } else if (tbReclamoMesesRefacturar.getVolumen() >= 0) {
                                    mensaje = administrarReciboDAOLocal.generar_nota_recibo_refacturado_by_volumen(s, suministro.getNumInscripcion(), tbReciboFacturacion.getAnioFacturacion(), tbReciboFacturacion.getMesFacturacion(), id_provincia, id_distrito, id_ciclo, tbReciboFacturacion.getVolumenAgua() == 0 ? 0 : tbReclamoMesesRefacturar.getVolumen(), tbReciboFacturacion.getVolumenDesague() == 0 ? 0 : tbReclamoMesesRefacturar.getVolumen(), BigDecimal.ZERO, servicioUsuario.getDniUsuario(), Long.valueOf(0));//Se agregó campo numSolicitud para emision de notas por Volumen
                                } else mensaje = administrarReciboDAOLocal.generar_nota_recibo_refacturado_by_monto(s, tipoTablaConsultar, tbReclamoMesesRefacturar.getIdTipoDocumentoPago(), tbReciboFacturacion.getIdCorrRecfac(), servicioUsuario.getDniUsuario(), tbReclamoMesesRefacturar.getIdCorrReclamoMesesRefacturar()); //pagarNotaReciboFacturacionPagoCero(tbReciboFacturacion, s); SIGNIFICA QUE LA FACTURA SE VA A REBAJAR EN SU TOTALIDAD                                            
                                
                                if (mensaje.contains("EXITO") && Short.valueOf(Parametro.IdTipoNotaGeneradaT_CREDITO.getVal()).equals(tbReclamoMesesRefacturar.getIdTipoNotaGeneradaT()))  cantNotasCredito++;
                                if (mensaje.contains("EXITO") && Short.valueOf(Parametro.IdTipoNotaGeneradaT_DEBITO.getVal()).equals(tbReclamoMesesRefacturar.getIdTipoNotaGeneradaT())) cantNotasDebito++;
                            }
                        } else if (tbReclamoMesesRefacturar.getIdTipoDocumentoPago() == Parametro.IdTipoDocumentoPago_RC.getInt()) {
                            TbReciboColateral tbReciboColateral = (TbReciboColateral) s.getNamedQuery("TbReciboColateral.findByIdCorrReccol").setLong("idCorrReccol", tbReclamoMesesRefacturar.getNumeroDocumento()).uniqueResult();
                            if (tbReciboColateral.getIdEstadoReciboT() == Parametro.IdEstadoPagoRC_RECLAMO.getInt()) {
                                if (tbReclamoMesesRefacturar.getMonto().compareTo(numeroPatron) > 0) {} 
                                else if (tbReclamoMesesRefacturar.getVolumen() > 0) {}
                            }
                        } else if (tbReclamoMesesRefacturar.getIdTipoDocumentoPago() == Parametro.IdTipoDocumentoPago_NOTA.getInt()) {
                            TbNota tbNota = (TbNota) s.getNamedQuery("TbNota.findByIdCorrTbNota").setLong("idCorrTbNota", tbReclamoMesesRefacturar.getNumeroDocumento()).uniqueResult();
                            if (tbNota.getIdEstadoNotaT() == Parametro.IdEstadoPagoN_RECLAMO.getInt()) {
                                if (tbReclamoMesesRefacturar.getMonto().compareTo(numeroPatron) > 0) {} 
                                else if (tbReclamoMesesRefacturar.getVolumen() > 0) {}
                            }
                        }
                    }
                    if (cantNotasCredito != 0 || cantNotasDebito != 0) mensaje = "SE GENERÓ " + cantNotasCredito + " NOTA(S) DE CRÉDITO, " + cantNotasDebito + " NOTA(S) DE DÉBITO.";
                    else mensaje = "SE GENERARON NOTAS SATISFACTORIAMENTE.";                    
                } else {
                    if(!flagSinSeparacionDeuda) mensaje = administrarReciboDAOLocal.atenderReclamoConsumoAtribuibleUsuarioAnterior(s, suministro.getNumInscripcion(), servicioUsuario.getDniUsuario(), Parametro.IdTipoFinalizacionReclamoT_CONSUMO_ATRIBUIBLE_USUARIO_ANTERIOR_RECLAMO.getInt(), numReclamo, numRecibos);
                    else mensaje = "SE FINALIZÓ RECLAMO SATISFACTORIAMENTE.";
                }
                tx.commit();
                s.close();//Para tener actualizados los atributos de la entidad modificados por SP, cerrar y abrir sesion
                s = Sesion.getSesionConsultasComercial();
                tx = s.beginTransaction();
                tbReclamo = (TbReclamo) s.get(TbReclamo.class, numReclamo);
                if (clienteImpugna != null) tbReclamo.getTbNegociacion().setFlagClienteImpugna(clienteImpugna);
                /*tbReclamoFacadeLocal.revertirEstadoOriginalRecibosEnReclamo(s, tbReclamo);
                tbReclamoFacadeLocal.derivarReclamoFinalizado(s, tbReclamo, Parametro.IdTipoFinalizacionReclamoT_REFACTURACION.getInt(), recibosRefacturados);*/
                tbReclamoFacadeLocal.finalizarProcesoReclamo(s, tbReclamo, (numRecibos == null) ? Parametro.IdTipoFinalizacionReclamoT_REFACTURACION_RECLAMO : Parametro.IdTipoFinalizacionReclamoT_CONSUMO_ATRIBUIBLE_USUARIO_ANTERIOR_RECLAMO, null, (numRecibos == null) ? recibosRefacturados : "", tbReclamo.getIdCorrReclamo().toString(), false, null, Boolean.FALSE);
                tx.commit();
            } else throw new ExceptionComercial("RECLAMO NO ENCONTRADO");
        } catch (Exception e) {
            verlog.warn("AdministrarRecibosBusiness, generar_notas_recibo_refacturado_por_reclamo-------->" + e.getMessage());
            if (tx != null) tx.rollback();
            throw e;
        } finally {
            Sesion.cerrarSession(s);
        }
        return mensaje;
    }
    //**************************************************************************

    @Override
    public String bajarRecibosFacturacionPeriodoSuministrosParaImpresion(int anio, int mes, List<Long> suministros) throws Exception {
        Session s = null;
        SQLiteRecibos sqlr = new SQLiteRecibos();
        StringBuilder archivo = null;
        String suministrosParaImpresion = "";
        try {
            String nombreArchivo = "recibosPeriodoSuministros_";
            if (suministros.size() == 1) {
                nombreArchivo+=suministros.get(0)+"_";
            }
            archivo = new StringBuilder(this.dir_recibo + nombreArchivo);
            SimpleDateFormat sdf = new SimpleDateFormat("yyyy_MM_dd_HH_mm_ss");
            Date miDate = Calendar.getInstance().getTime();
            archivo.append(sdf.format(miDate));
            archivo.append(".sqlite");
            int totalRecibos = 0, limit = 10000;
            long offset = 0;
            for (Long numInscripcion : suministros) {
                suministrosParaImpresion = suministrosParaImpresion + numInscripcion + ",";
            }
            int ultimaComa = suministrosParaImpresion.lastIndexOf(",");
            suministrosParaImpresion = suministrosParaImpresion.substring(0, ultimaComa);
            verlog.debug("********************suministrosParaImpresion: " + suministrosParaImpresion);
            verlog.debug("inicio en " + Calendar.getInstance().getTimeInMillis());
            if (sqlr.preparar(archivo.toString())) {
                s = Sesion.getSesionComercial();
                /////////////////////////////////////////////////////////////////
                /////////////////////////////////////////////////////////////////
                verlog.debug("Consulta de Recibos");
                List<fac_TableBeanBinding_Baja_Recibo_Facturacion> listaRecibos = new ArrayList<fac_TableBeanBinding_Baja_Recibo_Facturacion>(1);
                listaRecibos = administrarReciboDAOLocal.BajarReciboFacturacionPeriodoSuministros(s, anio, mes, suministrosParaImpresion);
                verlog.debug("-->Total Recibos = " + (totalRecibos = listaRecibos.size()));
                sqlr.guardarReciboFacturacion(listaRecibos);
                listaRecibos.clear();
                listaRecibos = null;
                /////////////////////////////////////////////////////////////////
                /////////////////////////////////////////////////////////////////
                verlog.debug("Consulta de Cargos");
                List<fac_TableBeanBinding_Baja_Recibo_Facturacion_Cargos> cargos = new ArrayList<fac_TableBeanBinding_Baja_Recibo_Facturacion_Cargos>(1);
                Long totalCargos = administrarReciboDAOLocal.BajarReciboFacturacionCargosPeriodoSuministrosCountPaginado(s, anio, mes, suministrosParaImpresion);
                verlog.debug("---> Total Cargos = " + totalCargos);
                offset = 0;
                while (offset < totalCargos) {
                    cargos = administrarReciboDAOLocal.BajarReciboFacturacionCargosPeriodoSuministrosPaginado(s, anio, mes, suministrosParaImpresion, offset, limit);
                    sqlr.guardarReciboFacturacionCargos(cargos);
                    offset += limit;
                    cargos = null;
                    verlog.debug("offset = " + offset);
                }
                /////////////////////////////////////////////////////////////////
                verlog.debug("Consulta Datos1");
                offset = 0;
                List<fac_TableBeanBinding_Baja_Recibos_Datos1> datos1 = new ArrayList<fac_TableBeanBinding_Baja_Recibos_Datos1>(1);
                Long totalDatos1 = administrarReciboDAOLocal.BajarReciboPeriodoSuministrosDatos1Count(s, anio, mes, suministrosParaImpresion);
                verlog.debug("---> Total Datos1 = " + totalDatos1);
                while (offset < totalDatos1) {
                    datos1 = administrarReciboDAOLocal.BajarReciboPeriodoSuministrosDatos1(s, anio, mes, suministrosParaImpresion, offset, limit);
                    sqlr.guardarReciboFacturacionDatos1(datos1);
                    offset += limit;
                    datos1 = null;
                    verlog.debug("offset = " + offset);
                }

                /////////////////////////////////////////////////////////////////
                /////////////////////////////////////////////////////////////////
                verlog.debug("Consulta Datos2");
                offset = 0;
                List<fac_TableBeanBinding_Baja_Recibos_Datos2> datos2 = new ArrayList<fac_TableBeanBinding_Baja_Recibos_Datos2>(1);
                Long totalDatos2 = administrarReciboDAOLocal.BajarReciboPeriodoSuministrosDatos2Count(s, anio, mes, suministrosParaImpresion);
                verlog.debug("---> Total Datos2 = " + totalDatos2);
                while (offset < totalDatos2) {
                    datos2 = administrarReciboDAOLocal.BajarReciboPeriodoSuministrosDatos2(s, anio, mes, suministrosParaImpresion, offset, limit);
                    sqlr.guardarReciboFacturacionDatos2(datos2);
                    offset += limit;
                    verlog.debug("offset = " + offset);
                    datos2 = null;
                }
                /////////////////////////////////////////////////////////////////
                /////////////////////////////////////////////////////////////////
                verlog.debug("Consulta Datos3");
                offset = 0;
                List<fac_TableBeanBinding_Baja_Recibos_Datos3> datos3 = new ArrayList<fac_TableBeanBinding_Baja_Recibos_Datos3>(1);
                Long totalDatos3 = administrarReciboDAOLocal.BajarReciboPeriodoSuministrosDatos3Count(s, anio, mes, suministrosParaImpresion);
                verlog.debug("---> Total Datos3 = " + totalDatos3);
                while (offset < totalDatos3) {
                    datos3 = administrarReciboDAOLocal.BajarReciboPeriodoSuministrosDatos3(s, anio, mes, suministrosParaImpresion, offset, limit);
                    sqlr.guardarReciboFacturacionDatos3(datos3);
                    offset += limit;
                    verlog.debug("offset = " + offset);
                    datos3 = null;
                }
                /////////////////////////////////////////////////////////////////
                /////////////////////////////////////////////////////////////////
                verlog.debug("Consulta Datos4");
                offset = 0;
                List<fac_TableBeanBinding_Baja_Recibos_Datos4> datos4 = new ArrayList<fac_TableBeanBinding_Baja_Recibos_Datos4>(1);
                Long totalDatos4 = administrarReciboDAOLocal.BajarReciboPeriodoSuministrosDatos4Count(s, anio, mes, suministrosParaImpresion);
                verlog.debug("---> Total Datos4 = " + totalDatos4);
                while (offset < totalDatos4) {
                    datos4 = administrarReciboDAOLocal.BajarReciboPeriodoSuministrosDatos4(s, anio, mes, suministrosParaImpresion, offset, limit);
                    sqlr.guardarReciboFacturacionDatos4(datos4);
                    offset += limit;
                    verlog.debug("offset = " + offset);
                    datos4 = null;
                }
                /////////////////////////////////////////////////////////////////
                /////////////////////////////////////////////////////////////////
                //TbDistrito tbDistrito = (TbDistrito) s.get(TbDistrito.class, (Serializable) new TbDistritoPK(id_provincia, id_distrito));;
                Tb_Global global = new Tb_Global();
                global.setAnio(anio);
                global.setMes(mes);
                if (suministros.size() == 1) {
                    TbSuministro tbSuministro = (TbSuministro) s.getNamedQuery("TbSuministro.findByNumInscripcion")
                            .setLong("numInscripcion", suministros.get(0))
                            .uniqueResult();
                    TbDistrito tbDistrito = (TbDistrito) s.get(TbDistrito.class, (Serializable) new TbDistritoPK(tbSuministro.getIdProvincia(), tbSuministro.getIdDistrito()));
                    global.setId_provincia(tbSuministro.getIdProvincia());
                    global.setId_distrito(tbSuministro.getIdDistrito());
                    global.setCiclo(tbSuministro.getTbCiclo().getTbCicloPK().getIdCiclo());
                    global.setDesc_provincia(tbDistrito.getTbProvincia().getDescripcionProvincia());
                    global.setDesc_distrito(tbDistrito.getDescripcionDistrito());
                } else {
                    global.setId_provincia(0);
                    global.setId_distrito(0);
                    global.setCiclo(0);
                    global.setDesc_provincia("TODAS LAS PROVINCIAS");
                    global.setDesc_distrito("TODOS LOS DISTRITOS");
                }

                global.setTotal_recibos(totalRecibos);
                sqlr.guardarGlobal(global);
                /////////////////////////////////////////////////////////////////
                List<fac_TableBeanBinding_Baja_Recibos_Grupos> BajarReciboGrupos = administrarReciboDAOLocal.BajarReciboGrupos(s);
                List<fac_TableBeanBinding_Baja_Recibos_SectoresComerciales> BajarReciboSectoresComerciales = administrarReciboDAOLocal.BajarReciboSectoresComerciales(s);
                List<fac_TableBeanBinding_Baja_Recibos_RutasReparto> BajarReciboRutasReparto = administrarReciboDAOLocal.BajarReciboRutasReparto(s);
                verlog.debug("Total Grupos = " + BajarReciboGrupos.size());
                sqlr.guardarReciboFacturacionGrupos(BajarReciboGrupos);
                verlog.debug("Total Sectores Comerciales = " + BajarReciboSectoresComerciales.size());
                sqlr.guardarReciboFacturacionSectoresComerciales(BajarReciboSectoresComerciales);
                verlog.debug("Total Rutas de Reparto = " + BajarReciboRutasReparto.size());
                sqlr.guardarReciboFacturacionRutasReparto(BajarReciboRutasReparto);
                verlog.debug("Consulta de Desagüe industrial facturado");
                List<fac_TableBeanBinding_Baja_Desague_Industrial_Facturado> listaDesagueIndustrialFacturado = administrarReciboDAOLocal.bajarDesagueIndustrialFacturadoPeriodoSuministros(s, anio, mes, suministrosParaImpresion);
                verlog.debug("Total Desagüe industrial facturado = " + listaDesagueIndustrialFacturado.size());
                sqlr.guardarDesagueIndustrialFacturado(listaDesagueIndustrialFacturado);
//                List<fac_TableBeanBinding_Baja_Caritas_Suministro> listaCaritasSuministro = administrarReciboDAOLocal.BajarReciboCaritasSuministroIndividual(s, anio, mes, suministrosParaImpresion);
//                sqlr.guardarCaritasSuministro(listaCaritasSuministro);
                List<fac_TableBeanBinding_Baja_QR_Visa_Suministro> listaQRVIsaSuministro = administrarReciboDAOLocal.BajarReciboQRVisaSuministroIndividual(s, anio, mes, suministrosParaImpresion);
                sqlr.guardarCodigoQRVisauministro(listaQRVIsaSuministro);
                /////////////////////////////////////////////////////////////////
                verlog.debug("finalizo en " + Calendar.getInstance().getTimeInMillis());
            }
        } catch (Exception e) {
            e.printStackTrace();
            verlog.warn("Excepcion-->bajarRecibosFacturacionPeriodoSuministrosParaImpresion", e);
            archivo = null;
            throw e;
        } finally {
            Sesion.cerrarSession(s);
            sqlr.desconectar();
            sqlr = null;
        }

        return archivo != null ? archivo.toString() : null;
    }

//    @Override
    public String bajarRecibosFacturacionPeriodoSuministrosParaImpresion(int anio, int mes, Long suministro) {
        Session s = null;
        SQLiteRecibos sqlr = new SQLiteRecibos();
        StringBuilder archivo = null;
//        String suministrosParaImpresion = "";
        try {
            String nombreArchivo = "recibosPeriodoSuministros_"+suministro+"_";
            archivo = new StringBuilder(this.dir_recibo + nombreArchivo);
            SimpleDateFormat sdf = new SimpleDateFormat("yyyy_MM_dd_HH_mm_ss");
            Date miDate = Calendar.getInstance().getTime();
            archivo.append(sdf.format(miDate));
            archivo.append(".sqlite");
            int totalRecibos = 0, limit = 10000;
            long offset = 0;
            String suministrosParaImpresion = String.valueOf(suministro);
            verlog.debug("********************suministroParaImpresion: " + suministro);
            verlog.debug("inicio en " + Calendar.getInstance().getTimeInMillis());
            if (sqlr.preparar(archivo.toString())) {
                s = Sesion.getSesionComercial();
                /////////////////////////////////////////////////////////////////
                /////////////////////////////////////////////////////////////////
                verlog.debug("Consulta de Recibos");
                List<fac_TableBeanBinding_Baja_Recibo_Facturacion> listaRecibos = new ArrayList<fac_TableBeanBinding_Baja_Recibo_Facturacion>(1);
                listaRecibos = administrarReciboDAOLocal.BajarReciboFacturacionPeriodoSuministros(s, anio, mes, suministrosParaImpresion);
                verlog.debug("-->Total Recibos = " + (totalRecibos = listaRecibos.size()));
                sqlr.guardarReciboFacturacion(listaRecibos);
                listaRecibos.clear();
                listaRecibos = null;
                /////////////////////////////////////////////////////////////////
                /////////////////////////////////////////////////////////////////
                verlog.debug("Consulta de Cargos");
                List<fac_TableBeanBinding_Baja_Recibo_Facturacion_Cargos> cargos = new ArrayList<fac_TableBeanBinding_Baja_Recibo_Facturacion_Cargos>(1);
                Long totalCargos = administrarReciboDAOLocal.BajarReciboFacturacionCargosPeriodoSuministrosCountPaginado(s, anio, mes, suministrosParaImpresion);
                verlog.debug("---> Total Cargos = " + totalCargos);
                offset = 0;
                while (offset < totalCargos) {
                    cargos = administrarReciboDAOLocal.BajarReciboFacturacionCargosPeriodoSuministrosPaginado(s, anio, mes, suministrosParaImpresion, offset, limit);
                    sqlr.guardarReciboFacturacionCargos(cargos);
                    offset += limit;
                    cargos = null;
                    verlog.debug("offset = " + offset);
                }
                /////////////////////////////////////////////////////////////////
                verlog.debug("Consulta Datos1");
                offset = 0;
                List<fac_TableBeanBinding_Baja_Recibos_Datos1> datos1 = new ArrayList<fac_TableBeanBinding_Baja_Recibos_Datos1>(1);
//                Long totalDatos1 = administrarReciboDAOLocal.BajarReciboPeriodoSuministrosDatos1Count(s, anio, mes, suministrosParaImpresion);
//                verlog.debug("---> Total Datos1 = " + totalDatos1);
//                while (offset < totalDatos1) {
                datos1 = administrarReciboDAOLocal.BajarReciboPeriodoSuministrosDatos1(s, anio, mes, suministrosParaImpresion, offset, limit);
                sqlr.guardarReciboFacturacionDatos1(datos1);
                offset += limit;
                datos1 = null;
                verlog.debug("offset = " + offset);
//                }

                /////////////////////////////////////////////////////////////////
                /////////////////////////////////////////////////////////////////
                verlog.debug("Consulta Datos2");
                offset = 0;
                List<fac_TableBeanBinding_Baja_Recibos_Datos2> datos2 = new ArrayList<fac_TableBeanBinding_Baja_Recibos_Datos2>(1);
                Long totalDatos2 = administrarReciboDAOLocal.BajarReciboPeriodoSuministrosDatos2Count(s, anio, mes, suministrosParaImpresion);
                verlog.debug("---> Total Datos2 = " + totalDatos2);
                while (offset < totalDatos2) {
                    datos2 = administrarReciboDAOLocal.BajarReciboPeriodoSuministrosDatos2(s, anio, mes, suministrosParaImpresion, offset, limit);
                    sqlr.guardarReciboFacturacionDatos2(datos2);
                    offset += limit;
                    verlog.debug("offset = " + offset);
                    datos2 = null;
                }
                /////////////////////////////////////////////////////////////////
                /////////////////////////////////////////////////////////////////
                verlog.debug("Consulta Datos3");
                offset = 0;
                List<fac_TableBeanBinding_Baja_Recibos_Datos3> datos3 = new ArrayList<fac_TableBeanBinding_Baja_Recibos_Datos3>(1);
                Long totalDatos3 = administrarReciboDAOLocal.BajarReciboPeriodoSuministrosDatos3Count(s, anio, mes, suministrosParaImpresion);
                verlog.debug("---> Total Datos3 = " + totalDatos3);
                while (offset < totalDatos3) {
                    datos3 = administrarReciboDAOLocal.BajarReciboPeriodoSuministrosDatos3(s, anio, mes, suministrosParaImpresion, offset, limit);
                    sqlr.guardarReciboFacturacionDatos3(datos3);
                    offset += limit;
                    verlog.debug("offset = " + offset);
                    datos3 = null;
                }
                /////////////////////////////////////////////////////////////////
                /////////////////////////////////////////////////////////////////
                verlog.debug("Consulta Datos4");
                offset = 0;
                List<fac_TableBeanBinding_Baja_Recibos_Datos4> datos4 = new ArrayList<fac_TableBeanBinding_Baja_Recibos_Datos4>(1);
                Long totalDatos4 = administrarReciboDAOLocal.BajarReciboPeriodoSuministrosDatos4Count(s, anio, mes, suministrosParaImpresion);
                verlog.debug("---> Total Datos4 = " + totalDatos4);
                while (offset < totalDatos4) {
                    datos4 = administrarReciboDAOLocal.BajarReciboPeriodoSuministrosDatos4(s, anio, mes, suministrosParaImpresion, offset, limit);
                    sqlr.guardarReciboFacturacionDatos4(datos4);
                    offset += limit;
                    verlog.debug("offset = " + offset);
                    datos4 = null;
                }
                /////////////////////////////////////////////////////////////////
                /////////////////////////////////////////////////////////////////
                //TbDistrito tbDistrito = (TbDistrito) s.get(TbDistrito.class, (Serializable) new TbDistritoPK(id_provincia, id_distrito));;
                Tb_Global global = new Tb_Global();
                global.setAnio(anio);
                global.setMes(mes);
                global.setId_provincia(0);
                global.setId_distrito(0);
                global.setCiclo(0);
                global.setDesc_provincia("TODAS LAS PROVINCIAS");//tbDistrito.getTbProvincia().getDescripcionProvincia());
                global.setDesc_distrito("TODOS LOS DISTRITOS");//tbDistrito.getDescripcionDistrito());
                global.setTotal_recibos(totalRecibos);
                sqlr.guardarGlobal(global);
                /////////////////////////////////////////////////////////////////
                List<fac_TableBeanBinding_Baja_Recibos_Grupos> BajarReciboGrupos = administrarReciboDAOLocal.BajarReciboGrupos(s);
                List<fac_TableBeanBinding_Baja_Recibos_SectoresComerciales> BajarReciboSectoresComerciales = administrarReciboDAOLocal.BajarReciboSectoresComerciales(s);
                List<fac_TableBeanBinding_Baja_Recibos_RutasReparto> BajarReciboRutasReparto = administrarReciboDAOLocal.BajarReciboRutasReparto(s);
                verlog.debug("Total Grupos = " + BajarReciboGrupos.size());
                sqlr.guardarReciboFacturacionGrupos(BajarReciboGrupos);
                verlog.debug("Total Sectores Comerciales = " + BajarReciboSectoresComerciales.size());
                sqlr.guardarReciboFacturacionSectoresComerciales(BajarReciboSectoresComerciales);
                verlog.debug("Total Rutas de Reparto = " + BajarReciboRutasReparto.size());
                sqlr.guardarReciboFacturacionRutasReparto(BajarReciboRutasReparto);
//                List<fac_TableBeanBinding_Baja_Caritas_Suministro> listaCaritasSuministro = administrarReciboDAOLocal.BajarReciboCaritasSuministroIndividual(s, anio, mes, suministrosParaImpresion);
//                sqlr.guardarCaritasSuministro(listaCaritasSuministro);
                List<fac_TableBeanBinding_Baja_QR_Visa_Suministro> listaQRVIsaSuministro = administrarReciboDAOLocal.BajarReciboQRVisaSuministroIndividual(s, anio, mes, suministrosParaImpresion);
                sqlr.guardarCodigoQRVisauministro(listaQRVIsaSuministro);
                /////////////////////////////////////////////////////////////////
                verlog.debug("finalizo en " + Calendar.getInstance().getTimeInMillis());
            }
        } catch (Exception e) {
            e.printStackTrace();
            verlog.warn("Excepcion-->bajarRecibosFacturacionPeriodoSuministrosParaImpresion", e);
            archivo = null;
        } finally {
            Sesion.cerrarSession(s);
            sqlr.desconectar();
            sqlr = null;
        }

        return archivo != null ? archivo.toString() : null;
    }

    @Override
    public List<TablaBeanBinding_Conceptos> obtenerConceptosNoTienenAsientoInterface(int idMomento) {
        List<TablaBeanBinding_Conceptos> lista = null;
        Session s = null;
        try {
            s = Sesion.getSesionComercial();
            lista = s.getNamedQuery("TablaBeanBinding_Conceptos.getConceptosNoTienenAsientoInterfaceByMomento").setInteger(0, idMomento).list();
        } finally {
            Sesion.cerrarSession(s);
        }
        return lista;
    }

    @Override
    public boolean verificarFacturacionGenerada(int idProvincia, int idDistrito, int idCiclo, int idPeriodoAnio, int idPeriodoMes) throws Exception {
        Session s = null;
        boolean facturacionGenerada;
        try {
            s = Sesion.getSesionComercial();
            facturacionGenerada = this.administrarReciboDAOLocal.verificarFacturacionGenerada(s, idProvincia, idDistrito, idCiclo, idPeriodoAnio, idPeriodoMes);
        } finally {
            Sesion.cerrarSession(s);
        }
        return facturacionGenerada;
    }

    @Override
    public NotaCobranza getNotaCobranzaPorPagoRecibo(Parametro idTipoOrigenNotaCobranza, PagoRecibo pagoRecibo,
            TbCliente titularSuministro, String usuarioFacturacion, TbSuministro tbSuministro, Date fechaPago) throws Exception {
        TbClientePK pkTitular = titularSuministro.getTbClientePK();
        NotaCobranza notaCobranza = new NotaCobranza();
        Date fecha = Calendar.getInstance().getTime();
        notaCobranza.setIdEstadoReciboT((short) Parametro.IdEstadoNotaCobranza_PENDIENTE.getInt());
        notaCobranza.setFechaEmision(fecha);
        notaCobranza.setTotalPendiente(pagoRecibo.getTotalAPagar());
        notaCobranza.setRedondeo(BigDecimal.ZERO);
        notaCobranza.setIdTipoDocumentoT(pkTitular.getIdTipoDocumentoT());
        notaCobranza.setIdCliente(pkTitular.getIdCliente());
        notaCobranza.setNombreCompletoCliente(Funciones.getNombreCompletoApellidosNombre(titularSuministro.getNombreCliente(), titularSuministro.getApellidoPaterno(), titularSuministro.getApellidoMaterno()));
        notaCobranza.setIdUsuarioFacturacion(usuarioFacturacion);
        notaCobranza.setNumInscripcion(pagoRecibo.getNum_inscripcion());
        notaCobranza.setIdTipoOrigenNotaCobranzaT(idTipoOrigenNotaCobranza.getVal());
        notaCobranza.setIdCorrTipoPagoRecibo(pagoRecibo.getIdTipoPagoT());
        notaCobranza.setDireccionCompleta(tbSuministro.getDireccionPredio());
        notaCobranza.setIdProvincia(tbSuministro.getIdProvincia());
        notaCobranza.setIdDistrito(tbSuministro.getIdDistrito());
        notaCobranza.setFechaRegistroPago(fechaPago != null ? fechaPago : fecha);
        notaCobranza.setIdCorrRecFac(pagoRecibo.getIdCorrRecFac());
        switch (idTipoOrigenNotaCobranza) {
            case IdTipoOrigenNotaCobranza_PAGO_ANTICIPO:
                notaCobranza.setIdConcepto(Parametro.IdConcepto_NOTA_COBRANZA_POR_ANTICIPO.getInt());
                notaCobranza.setDescripcionConcepto(Parametro.IdConcepto_NOTA_COBRANZA_POR_ANTICIPO.getDescripcion());
                break;
            case IdTipoOrigenNotaCobranza_PAGO_A_CUENTA:
                notaCobranza.setIdConcepto(Parametro.IdConcepto_NOTA_COBRANZA_POR_PAGO_A_CUENTA.getInt());
                notaCobranza.setDescripcionConcepto(Parametro.IdConcepto_NOTA_COBRANZA_POR_PAGO_A_CUENTA.getDescripcion());
                break;
        }
        return notaCobranza;
    }

    @Override
    public TbCuentaCorrienteDetalle getCuentaCorrienteDetallePorNotaCobranza(Session s, TbNotaCobranza tbNotaCobranza, Parametro idConceptoCtaCteNotCob, Long idCorrTicket) {
        TbCuentaCorrienteDetalle ccd = new TbCuentaCorrienteDetalle();
        TbCuentaCorrienteDetalle corrienteDetalleActual = (TbCuentaCorrienteDetalle) s.createQuery("from TbCuentaCorrienteDetalle as o where o.tbCuentaCorriente.numInscripcion=? order by o.idCorrTbCuentaCorrienteDetalle desc limit 1")
                .setLong(0, tbNotaCobranza.getNumInscripcion()).setMaxResults(1).uniqueResult();
        BigDecimal abono = BigDecimal.ZERO, cargo = BigDecimal.ZERO, saldo;
        Fecha now = new Fecha();
        if (idConceptoCtaCteNotCob.getInt() == Parametro.IdConceptoCTACTE_NOTA_COBRANZA_POR_SALDO_PENDIENTE.getInt()) {
            cargo = tbNotaCobranza.getTotalPendiente();
            saldo = corrienteDetalleActual.getMontoSaldo().add(cargo);
        } else {
            abono = tbNotaCobranza.getTotalPendiente();
            saldo = corrienteDetalleActual.getMontoSaldo().subtract(abono);
        }
        ccd.setTbCuentaCorriente(new TbCuentaCorriente(tbNotaCobranza.getNumInscripcion()));
        ccd.setMontoAbono(abono);
        ccd.setTbNotaCobranza(tbNotaCobranza);
        ccd.setIdCorrConceptoCuentaCorriente(idConceptoCtaCteNotCob.getInt());
        ccd.setMontoCargo(cargo);
        ccd.setFecha(now.getDate());
        ccd.setHora(now.getDate());
        ccd.setMontoSaldo(saldo);
        ccd.setIdCorrTicket(idCorrTicket);
        return ccd;
    }

    private Boolean suministroTieneRecibosPendientes(Session s, Long suministro, SuministroRecibosPendientes srp) throws Exception {
        List<TbReciboFacturacion> recibosPendientes = beanBindingRecaudacionDAOLocal.buscarRecibos_del_SuministroPendiente(s, suministro);
        List<TbNota> notasPendientes = beanBindingRecaudacionDAOLocal.buscarNotas_del_SuministroPendiente(s, suministro);
        List<TbNota> notPendientes = new ArrayList<TbNota>();
        List<TbNotaCobranza> notasCobranzaPendientes = beanBindingRecaudacionDAOLocal.buscarNotasCobranza_del_SuministroPendiente(s, suministro);
        List<TbNotaCobranza> notCobSalPendientes = new ArrayList<TbNotaCobranza>();
        for (TbNota nt : notasPendientes) {
            if (Parametro.IdTipoNotaT_DEBITO.getInt() == nt.getIdTipoNota()) {
                notPendientes.add(nt);
            }
        }
        for (TbNotaCobranza nc : notasCobranzaPendientes) {
            if (Parametro.IdTipoOrigenNotaCobranza_REGULARIZACION_POR_SALDO_PENDIENTE.compare(nc.getIdTipoOrigenNotaCobranzaT()) || Parametro.IdTipoOrigenNotaCobranza_REGULARIZACION_DE_REFINANCIAMIENTO.compare(nc.getIdTipoOrigenNotaCobranzaT()) || Parametro.IdTipoOrigenNotaCobranza_ANULACION_PAGO_FAVOR.compare(nc.getIdTipoOrigenNotaCobranzaT()) || Parametro.IdTipoOrigenNotaCobranza_ANTICIPO_FACTURADO.compare(nc.getIdTipoOrigenNotaCobranzaT()) || Parametro.IdTipoOrigenNotaCobranza_TRASLADO_SALDO_CARGO.compare(nc.getIdTipoOrigenNotaCobranzaT())) {
                notCobSalPendientes.add(nc);
            }
        }
        if (srp != null) {
            MontosPagosSuministro mps = new MontosPagosSuministro();
            mps.setMontoRecPendAnt(obtenerMontoTopePagoACta(recibosPendientes, notasPendientes, notasCobranzaPendientes));
            srp.setMontosPagosSuministro(mps);
        }
        return (!recibosPendientes.isEmpty() || !notPendientes.isEmpty() || !notCobSalPendientes.isEmpty());
    }

    //obtener NotaCobranza PorPago Doble O PagoReciboCancelado
    public NotaCobranza getNotaCobranza(Object ojectDocumentoPagado, Parametro idConceptoNotaCobranza, Date fechaPago, Integer idTipoPagoT) {
        NotaCobranza notaCobranza = new NotaCobranza();
        Date fecha = Calendar.getInstance().getTime();
        //SETERAR ATRIBUTOS DE ACUERDO EL TIPODE ORIGEN DE NOTA DE COBRANZA        
        String idTipoOrigenNotaCobranzaT = null;
        if (idConceptoNotaCobranza.getInt() == Parametro.IdConcepto_NOTA_COBRANZA_POR_PAGO_DOBLE.getInt()) {
            idTipoOrigenNotaCobranzaT = Parametro.IdTipoOrigenNotaCobranza_PAGO_DOBLE.getVal();
        }
//        if(idConceptoNotaCobranza.getInt()==Parametro.IdConcepto_NOTA_COBRANZA_POR_REBAJA_RECIBO_PAGADO.getInt())
        // El tipo IdTipoOrigenNotaCobranza_REBAJA_RECIBO_PAGADO se cambio por IdTipoOrigenNotaCobranza_ANULACION_PAGO_FAVOR porque el pago de recibos cancelado nunca genero NC.
        // idTipoOrigenNotaCobranzaT=Parametro.IdTipoOrigenNotaCobranza_REBAJA_RECIBO_PAGADO.getVal();                                                         
        //===================        

        if (ojectDocumentoPagado instanceof TbReciboFacturacion) {
            TbReciboFacturacion tbReciboFacturacion = (TbReciboFacturacion) ojectDocumentoPagado;
            notaCobranza.setIdEstadoReciboT((short) Parametro.IdEstadoNotaCobranza_PENDIENTE.getInt());
            notaCobranza.setFechaEmision(fecha);
            notaCobranza.setTotalPendiente(tbReciboFacturacion.getTotalPendiente());
            notaCobranza.setIdTipoDocumentoT(tbReciboFacturacion.getIdTipoDocumentoT());//
            notaCobranza.setIdCliente(tbReciboFacturacion.getIdCliente());//
            notaCobranza.setNombreCompletoCliente(tbReciboFacturacion.getNombreCompletoCliente());//
            notaCobranza.setIdUsuarioFacturacion(servicioUsuario.getDniUsuario());//
            notaCobranza.setIdProvincia(tbReciboFacturacion.getIdProvincia());
            notaCobranza.setIdDistrito(tbReciboFacturacion.getIdDistrito());
            notaCobranza.setIdCorrTipoPagoRecibo(idTipoPagoT);
            notaCobranza.setFechaRegistroPago(fechaPago);
            notaCobranza.setNumInscripcion(tbReciboFacturacion.getTbSuministro().getNumInscripcion());
            notaCobranza.setDireccionCompleta(tbReciboFacturacion.getDireccionCompleta());
        }
        if (ojectDocumentoPagado instanceof TbReciboColateral) {
            TbReciboColateral tbReciboColateral = (TbReciboColateral) ojectDocumentoPagado;
            notaCobranza.setTotalPendiente(tbReciboColateral.getTotalPendiente());//
            //No hay pagos dobles de colateral
        }
        if (ojectDocumentoPagado instanceof TbNota) {
            TbNota tbNota = (TbNota) ojectDocumentoPagado;
            notaCobranza.setTotalPendiente(tbNota.getTotalNota());//
            //No hay pagos dobles de notas
        }
        notaCobranza.setIdConcepto(idConceptoNotaCobranza.getInt());
        notaCobranza.setDescripcionConcepto(idConceptoNotaCobranza.getDescripcion());
        notaCobranza.setIdTipoOrigenNotaCobranzaT(idTipoOrigenNotaCobranzaT);

        return notaCobranza;
    }

    public CuentaCorrienteDetalle getCuentaCorrienteDetalle(Object ojectDocumentoPagado, TbNotaCobranza tbNotaCobranza, Parametro idConceptoCTACTE, Long idCorrTicket) {

        CuentaCorrienteDetalle cuentaCorrienteDetalle = new CuentaCorrienteDetalle();

        if (ojectDocumentoPagado instanceof TbReciboFacturacion) {
            verlog.debug("*******ES TbReciboFacturacion*****");
            TbReciboFacturacion tbReciboFacturacion = (TbReciboFacturacion) ojectDocumentoPagado;
            cuentaCorrienteDetalle.setTbCuentaCorriente(new TbCuentaCorriente(tbReciboFacturacion.getTbSuministro().getNumInscripcion()));
        }

        if (ojectDocumentoPagado instanceof TbReciboColateral) {
            TbReciboColateral tbReciboColateral = (TbReciboColateral) ojectDocumentoPagado;
            cuentaCorrienteDetalle.setTbCuentaCorriente(new TbCuentaCorriente(tbReciboColateral.getNumInscripcion() != null ? tbReciboColateral.getNumInscripcion() : -1L));
        }
        if (ojectDocumentoPagado instanceof TbNota) {
            TbNota tbNota = (TbNota) ojectDocumentoPagado;
            cuentaCorrienteDetalle.setTbCuentaCorriente(new TbCuentaCorriente(tbNota.getNumInscripcion() != null ? tbNota.getNumInscripcion() : -1L));
        }
        cuentaCorrienteDetalle.setTbNotaCobranza(tbNotaCobranza);
        cuentaCorrienteDetalle.setIdCorrConceptoCuentaCorriente(idConceptoCTACTE.getInt());
        cuentaCorrienteDetalle.setIdCorrTicket(idCorrTicket);

        return cuentaCorrienteDetalle;
    }

    public RecaudacionDiaria getRecaudacionDiaria(Object ojectDocumentoPagado, TbNotaCobranza tbNotaCobranza, TbRecaudador tbRecaudador, TbPagoDoble tbPagoDoble, PagoRecibo pagoRecibo) {
        RecaudacionDiaria recaudacionDiaria = new RecaudacionDiaria();
        TbCheque cheque = pagoRecibo.getTbCheque();
        recaudacionDiaria.setFecha(tbNotaCobranza.getFechaEmision());
        recaudacionDiaria.setHora(tbNotaCobranza.getFechaEmision());
        recaudacionDiaria.setDniRecaudador(tbRecaudador.getTbRecaudadorPK().getDniRecaudador());
        recaudacionDiaria.setDocumentoCodigo(tbNotaCobranza.getNcobCodigo());
        recaudacionDiaria.setDocumentoSerie(tbNotaCobranza.getNcobSerie());
        recaudacionDiaria.setDocumentoVerificacion(tbNotaCobranza.getNcobVerificacion());
        recaudacionDiaria.setIdTipoComprobante(Parametro.IdTipoComprobante_BOLETA.getInt());
        recaudacionDiaria.setIdTipoDocumentoPagado(Parametro.IdTipoDocumentoPago_NOTA_COBRANZA.getInt());
        recaudacionDiaria.setMontoRecaudado(tbNotaCobranza.getTotalPendiente());
        recaudacionDiaria.setNumInscripcion(tbNotaCobranza.getNumInscripcion());
        recaudacionDiaria.setFlagSaneamiento(Boolean.FALSE);
        recaudacionDiaria.setIdCorrOficinaRecaudacion(tbRecaudador.getTbOficinaRecaudacion().getIdCorrOficinaRecaudacion());
        recaudacionDiaria.setMontoEntregado(pagoRecibo.getMontoEntregado());
        recaudacionDiaria.setMontoVuelto(pagoRecibo.getMontoVuelto());
        recaudacionDiaria.setIdEntidadFinanciera(tbPagoDoble.getIdEntidadFinanciera());
        recaudacionDiaria.setPlanillaEntidadFinanciera(tbPagoDoble.getPlanillaEntidadFinanciera());
        recaudacionDiaria.setIdTipoPagoReciboT(pagoRecibo.getIdTipoPagoT());
        recaudacionDiaria.setNumeroOperacionPos(pagoRecibo.getNumOperacionPos());
        recaudacionDiaria.setIdCorrCheque(cheque != null ? cheque.getIdCorrCheque() : null);
        return recaudacionDiaria;
    }

    @Override
    public boolean suministroTieneDesagueIndustrialFacturado(int anio, int mes, Long numInscripcion) throws Exception {
        Session s = null;
        boolean tieneDesagueIndustrialFacturado = Boolean.FALSE;
        try {
            s = Sesion.getSesionComercial();
            tieneDesagueIndustrialFacturado = Boolean.parseBoolean(s.createSQLQuery("select * from sp_fa_tiene_desague_industrial_facturado_suministro(?,?,?);")
                    .setInteger(0, anio)
                    .setInteger(1, mes)
                    .setLong(2, numInscripcion)
                    .uniqueResult()
                    .toString());
        } finally {
            Sesion.cerrarSession(s);
        }
        return tieneDesagueIndustrialFacturado;
    }

    private TO_ReciboPagado registrarPagoDoble(Session s, Object objectDocumentoPagado, TbPagoDoble tbPagoDoble, PagoRecibo pagoRecibo) throws Exception {
        //Solo contemplado para recibos de facturacion
        TO_ReciboPagado toReciboPagado;
        NotaCobranza notaCobranza = getNotaCobranza((TbReciboFacturacion) objectDocumentoPagado, Parametro.IdConcepto_NOTA_COBRANZA_PAGO_DOBLE, tbPagoDoble.getFechaPagoReal(), pagoRecibo.getIdTipoPagoT());
        TbNotaCobranza tbNotaCobranza = tbNotaCobranzaFacadeLocal.getTbNotaCobranza(s, notaCobranza);
        TbRecaudador tbRecaudador = getTbRecaudador_VerificarDisponilidadCajayOficina(s);
        RecaudacionDiaria recaudacionDiaria = getRecaudacionDiaria((TbReciboFacturacion) objectDocumentoPagado, tbNotaCobranza, tbRecaudador, tbPagoDoble, pagoRecibo);
        TbRecaudacionDiaria tbRecaudacionDiaria = tbNotaCobranzaFacadeLocal.getTbRecaudacionDiaria(s, recaudacionDiaria);
        tbRecaudacionDiaria.setIdGrupoRecaudadorT(tbRecaudador.getIdGrupoRecaudadorT());
        CuentaCorrienteDetalle cuentaCorrienteDetalle = getCuentaCorrienteDetalle((TbReciboFacturacion) objectDocumentoPagado, tbNotaCobranza, Parametro.IdConceptoCTACTE_NOTA_COBRANZA_POR_PAGO_DOBLE, tbRecaudacionDiaria.getIdCorrTicket());
        TbCuentaCorrienteDetalle tbCuentaCorrienteDetalle = tbNotaCobranzaFacadeLocal.getTbCuentaCorrienteDetalle(s, cuentaCorrienteDetalle);
        toReciboPagado = administrarPagosLocal.generarNotaCobranzaPrincipal(s, tbNotaCobranza, tbCuentaCorrienteDetalle, tbRecaudacionDiaria, null);
        tbPagoDoble.setFechaRegistro(tbNotaCobranza.getFechaEmision());
        tbPagoDoble.setTbCuentaCorrienteDetalle(tbCuentaCorrienteDetalle);
        s.save(tbPagoDoble);
        return toReciboPagado;
    }

    /*
    public TO_ReciboPagado registrarRebajaReciboCancelado(Session s, Object objectDocumentoPagado, BigDecimal montoNota, Parametro IdTipoRebajaRecibo) throws Exception {
        //Solo contemplado para recibos de facturacion        
        TO_ReciboPagado toReciboPagado=null; 
        switch (IdTipoRebajaRecibo) {
            case IdTipoRebajaRecibo_MONTO:
                toReciboPagado = registrarRebajaReciboCanceladoPorMonto(s, objectDocumentoPagado, montoNota);
                break;
            case IdTipoRebajaRecibo_VOLUMEN:                
                toReciboPagado = registrarRebajaReciboCanceladoPorVolumen(s, objectDocumentoPagado, montoNota);
                break;
            default:
                throw new ExceptionComercial("TIPO DE REBAJA DE RECIBO DIFERENTE A MONTO Y VOLUMEN");
        }
        return toReciboPagado;    
    }
     */
    public TO_ReciboPagado registrarRebajaReciboCancelado(Session s, Object objectDocumentoPagado, BigDecimal montoNota) throws Exception {
        TO_ReciboPagado toReciboPagado;
        NotaCobranza notaCobranza = getNotaCobranza((TbReciboFacturacion) objectDocumentoPagado, Parametro.IdConcepto_NOTA_COBRANZA_POR_REBAJA_RECIBO_PAGADO, null, null);
        notaCobranza.setTotalPendiente(montoNota);// Es por rebaja de recibo cancelado, total de nota debe ser el mono rebajado 
        TbNotaCobranza tbNotaCobranza = tbNotaCobranzaFacadeLocal.getTbNotaCobranza(s, notaCobranza);
        TbRecaudacionDiaria tbRecaudacionDiaria = null;
        CuentaCorrienteDetalle cuentaCorrienteDetalle = getCuentaCorrienteDetalle((TbReciboFacturacion) objectDocumentoPagado, tbNotaCobranza, Parametro.IdConceptoCTACTE_NOTA_COBRANZA_POR_REBAJA_RECIBO_PAGADO, null);
        TbCuentaCorrienteDetalle tbCuentaCorrienteDetalle = tbNotaCobranzaFacadeLocal.getTbCuentaCorrienteDetalle(s, cuentaCorrienteDetalle);
        toReciboPagado = administrarPagosLocal.generarNotaCobranzaPrincipal(s, tbNotaCobranza, tbCuentaCorrienteDetalle, tbRecaudacionDiaria, null);
        return toReciboPagado;
    }

    private void verificarPlanillaBco(String planillaEntidadFinanciera, TbPlanillaBancos planillaBco) throws Exception {
        if (planillaBco == null) {
            throw new ExceptionAdministrarPagos("ERROR AL PAGAR, PLANILLA " + planillaEntidadFinanciera + " NO ENCONTRADA. POR FAVOR PROCESE OTRA VEZ EL ARCHIVO");
        }
        if (planillaBco.getFlagProcesadoCompleto()) {
            throw new ExceptionAdministrarPagos("PLANILLA " + planillaBco.getNombrePlanilla() + " YA HA SIDO PROCESADA POR EL RECAUDADOR " + planillaBco.getIdUsuarioProceso());
        }
    }

    private void actualizarDetallePlanillaBco(Session s, BigDecimal monto, TbPlanillaBancosDetalle detallePlanilla) throws Exception {
//        TbPlanillaBancosDetalle detallePlanilla = tbPlanillaBancosFacadeLocal.buscarDetallePlanilla(s, planillaBco, numInscripcion);
        if (detallePlanilla != null) {
            if (!detallePlanilla.getFlagProcesadoCompleto() && detallePlanilla.getMontoActual().compareTo(monto) > -1) {
                detallePlanilla.setMontoActual(detallePlanilla.getMontoActual().subtract(monto));
                detallePlanilla.setFlagProcesadoCompleto(detallePlanilla.getMontoActual().compareTo(BigDecimal.ZERO) == 0);
                detallePlanilla.setMomentoUltimoProceso(new Fecha().getDate());
                s.update(detallePlanilla);
            }
        } else {
            throw new ExceptionAdministrarPagos("NO EXISTE PAGO DEL SUMINISTRO EN LA PLANILLA");
        }
    }

    private void actualizarPlanillaBco(Session s, TbPlanillaBancos planillaBco) throws Exception {
        Boolean fCompletado = Boolean.TRUE;
        Transaction tx;
        for (TbPlanillaBancosDetalle det : planillaBco.getTbPlanillaBancosDetalleCollection()) {
            if (!det.getFlagProcesadoCompleto()) {
                fCompletado = Boolean.FALSE;
                break;
            }
        }
        if (fCompletado) {
            tx = s.beginTransaction();
            tx.begin();
            planillaBco.setFlagProcesadoCompleto(fCompletado);
            s.update(planillaBco);
            tx.commit();
        }
    }

    private static BigDecimal obtenerMontoTopePagoACta(List<TbReciboFacturacion> recPendientes, List<TbNota> notPendientes, List<TbNotaCobranza> ncobPendientes) {
        List<SuministroDocumentosNegocio> pendientes = new ArrayList<SuministroDocumentosNegocio>();
//        BigDecimal monto
        if (recPendientes != null && !recPendientes.isEmpty()) {
            for (TbReciboFacturacion rf : recPendientes) {
                pendientes.add(new SuministroDocumentosNegocio(rf.getTotalPendiente(), rf.getMesFacturacion(), rf.getAnioFacturacion()));
            }
        }
        if (notPendientes != null && !notPendientes.isEmpty()) {
            for (TbNota nota : notPendientes) {
                if (Parametro.IdTipoNotaT_DEBITO.getInt() == nota.getIdTipoNota()) {
                    pendientes.add(new SuministroDocumentosNegocio(nota.getTotalNota(), nota.getTbReciboFacturacion().getMesFacturacion(), nota.getTbReciboFacturacion().getAnioFacturacion()));
                } else {

                }
            }
        }
        if (ncobPendientes != null && !ncobPendientes.isEmpty()) {
            Calendar calendario = Calendar.getInstance();
            for (TbNotaCobranza ncob : ncobPendientes) {
                calendario.setTime(ncob.getFechaEmision());
                if (Parametro.IdTipoOrigenNotaCobranza_REGULARIZACION_POR_SALDO_PENDIENTE.compare(ncob.getIdTipoOrigenNotaCobranzaT()) || Parametro.IdTipoOrigenNotaCobranza_REGULARIZACION_DE_REFINANCIAMIENTO.compare(ncob.getIdTipoOrigenNotaCobranzaT()) || Parametro.IdTipoOrigenNotaCobranza_ANULACION_PAGO_FAVOR.compare(ncob.getIdTipoOrigenNotaCobranzaT()) || Parametro.IdTipoOrigenNotaCobranza_ANTICIPO_FACTURADO.compare(ncob.getIdTipoOrigenNotaCobranzaT()) || Parametro.IdTipoOrigenNotaCobranza_TRASLADO_SALDO_CARGO.compare(ncob.getIdTipoOrigenNotaCobranzaT())) {
                    pendientes.add(new SuministroDocumentosNegocio(ncob.getTotalPendiente(), calendario.get(Calendar.MONTH) + 1, calendario.get(Calendar.YEAR)));
                } else {

                }
            }
        }
        if (!pendientes.isEmpty()) {
            Collections.sort(pendientes, new Comparator<SuministroDocumentosNegocio>() {
                @Override
                public int compare(SuministroDocumentosNegocio o1, SuministroDocumentosNegocio o2) {
                    if (o1.getAnio().equals(o2.getAnio())) {
                        return o1.getMes().compareTo(o2.getMes());
                    } else {
                        return o1.getAnio().compareTo(o2.getAnio());
                    }
                }
            });
            return pendientes.get(0).getMonto();
        }
        return BigDecimal.ZERO;
    }

    public List<TO_PagoReciboEntidadFinanciera> getRecibosPagarBcoXSuministro(Long numInscripcion, List<TO_PagoReciboEntidadFinanciera> recibos) {
        List<TO_PagoReciboEntidadFinanciera> lRecibos = new ArrayList<TO_PagoReciboEntidadFinanciera>();
        for (TO_PagoReciboEntidadFinanciera pago : recibos) {
            if (pago.getNumInscripcion().compareTo(numInscripcion) == 0) {
                lRecibos.add(pago);
            } else {
                break;
            }
        }
        recibos.removeAll(lRecibos);
        return lRecibos;
    }

    private String obtenerNombreDistritoConcatenado(TbDistrito tbDistrito) throws Exception {
        String nombreDistritoConcatenado = "";
        if (tbDistrito == null) {
            throw new Exception("DISTRITO NO ENCONTRADO");
        }
        String[] arrayNombreDistrito = tbDistrito.getDescripcionDistrito().split("\\s"); //EL TOKEN SEA EL ESPACIO EN BLANCO
        for (String nombre : arrayNombreDistrito) {
            nombreDistritoConcatenado += nombre;
        }
        return nombreDistritoConcatenado;
    }

    @Override
    public void registrarTbImpresionDuplicadoRecibo(TbImpresionDuplicadosRecibos tbImpresionDuplicadosRecibos) throws Exception {
        Session s = null;
        try {
            if (tbImpresionDuplicadosRecibos != null) {
                s = Sesion.getSesionComercial();
                Date now = Calendar.getInstance().getTime();
                tbImpresionDuplicadosRecibos.setFechaImpresion(now);
                s.save(tbImpresionDuplicadosRecibos);
                s.flush();
            }
        } finally {
            Sesion.cerrarSession(s);
        }
    }

    @Override
    public String generarFacturacionSuministroEspecifico(int anio, int mes, long numSuministro, String usuario_responsable) throws Exception {
        Session s = null;
        String cad = "";
        try {
            verlog.info("**************************OBTENIENDO SESION PARA GENERAR FACTURACION A SUMINISTRO********************");
            s = Sesion.getSesionProcesosComerciales();
            cad = this.administrarReciboDAOLocal.generacionFacturacionSuministro(s, anio, mes, numSuministro, usuario_responsable);
        } finally {
            Sesion.cerrarSession(s);
        }
        return cad;
    }

    @Override
    public TO_InfoImprimirReciboFacturacion bajarRecibosFacturacionPeriodoSuministroParaImpresionEspecial(int anio, int mes, Long suministro) throws Exception {
        Session s = null;
        TO_InfoImprimirReciboFacturacion tO_InfoImprimirReciboFacturacion = null;
        try {
            int limit = 10000;
            long offset = 0;
            String suministrosParaImpresion = String.valueOf(suministro);
            verlog.debug("********************suministroParaImpresionEspecial: " + suministro);
            verlog.debug("inicio en " + Calendar.getInstance().getTimeInMillis());
            s = Sesion.getSesionComercial();
            verlog.debug("Consulta de Recibos");
            List<fac_TableBeanBinding_Baja_Recibo_Facturacion> listaRecibos = new ArrayList<fac_TableBeanBinding_Baja_Recibo_Facturacion>(1);
            listaRecibos = administrarReciboDAOLocal.BajarReciboFacturacionEspecialPeriodoSuministros(s, anio, mes, suministrosParaImpresion);
            if (listaRecibos == null) {
                throw new Exception("SUMINISTRO NO TIENE RECIBO GENERADO DEL PERIODO " + mes + "/" + anio);
            }
            tO_InfoImprimirReciboFacturacion = new TO_InfoImprimirReciboFacturacion();
            TO_ReciboFacturacionCabecera tO_ReciboFacturacionCabecera = convierteTO_ReciboFacturacionCabecera(listaRecibos);
            tO_InfoImprimirReciboFacturacion.settO_ReciboFacturacionCabecera(tO_ReciboFacturacionCabecera);
            verlog.debug("Consulta de Cargos");
            List<fac_TableBeanBinding_Baja_Recibo_Facturacion_Cargos> listaCargos = new ArrayList<fac_TableBeanBinding_Baja_Recibo_Facturacion_Cargos>(1);
            listaCargos = administrarReciboDAOLocal.BajarReciboFacturacionEspecialCargosPeriodoSuministrosPaginado(s, anio, mes, suministrosParaImpresion, offset, limit);
            List<TO_ReciboFacturacionCargos> listaTOReciboFacturacionCargos = convierteTO_ReciboFacturacionCargos(listaCargos);
            tO_InfoImprimirReciboFacturacion.setListaTOReciboFacturacionCargos(listaTOReciboFacturacionCargos);
            verlog.debug("Consulta Datos1");
            List<fac_TableBeanBinding_Baja_Recibos_Datos1> datos1 = new ArrayList<fac_TableBeanBinding_Baja_Recibos_Datos1>(1);
            datos1 = administrarReciboDAOLocal.BajarReciboEspecialPeriodoSuministrosDatos1(s, anio, mes, suministrosParaImpresion, offset, limit);
            TO_RecibosFacturacionDatos1 tO_RecibosFacturacionDatos1 = convierteTO_ReciboFacturacionDatos1(datos1);
            tO_InfoImprimirReciboFacturacion.settO_RecibosFacturacionDatos1(tO_RecibosFacturacionDatos1);
            verlog.debug("Consulta Datos2");
            List<fac_TableBeanBinding_Baja_Recibos_Datos2> datos2 = new ArrayList<fac_TableBeanBinding_Baja_Recibos_Datos2>(1);
            datos2 = administrarReciboDAOLocal.BajarReciboEspecialPeriodoSuministrosDatos2(s, anio, mes, suministrosParaImpresion, offset, limit);
            TO_RecibosFacturacionDatos2 tO_RecibosFacturacionDatos2 = convierteTO_ReciboFacturacionDatos2(datos2);
            tO_InfoImprimirReciboFacturacion.settO_RecibosFacturacionDatos2(tO_RecibosFacturacionDatos2);
            verlog.debug("Consulta Datos3");
            List<fac_TableBeanBinding_Baja_Recibos_Datos3> datos3 = new ArrayList<fac_TableBeanBinding_Baja_Recibos_Datos3>(1);
            datos3 = administrarReciboDAOLocal.BajarReciboEspecialPeriodoSuministrosDatos3(s, anio, mes, suministrosParaImpresion, offset, limit);
            List<TO_RecibosFacturacionDatos3> listaTOReciboFacturacionDatos3 = convierteTO_ReciboFacturacionDatos3(datos3);
            tO_InfoImprimirReciboFacturacion.setListaTOReciboFacturacionDatos3(listaTOReciboFacturacionDatos3);
            verlog.debug("Consulta Datos4");
            List<fac_TableBeanBinding_Baja_Recibos_Datos4> datos4 = new ArrayList<fac_TableBeanBinding_Baja_Recibos_Datos4>(1);
            datos4 = administrarReciboDAOLocal.BajarReciboEspecialPeriodoSuministrosDatos4(s, anio, mes, suministrosParaImpresion, offset, limit);
            TO_RecibosFacturacionDatos4 tO_RecibosFacturacionDatos4 = convierteTO_ReciboFacturacionDatos4(datos4);
            tO_InfoImprimirReciboFacturacion.settO_RecibosFacturacionDatos4(tO_RecibosFacturacionDatos4);
            verlog.debug("finalizo en " + Calendar.getInstance().getTimeInMillis());
        } catch (Exception e) {
            e.printStackTrace();
            verlog.warn("Excepcion-->bajarRecibosFacturacionPeriodoSuministroParaImpresionEspecial", e);
            throw e;
        } finally {
            Sesion.cerrarSession(s);
        }
        return tO_InfoImprimirReciboFacturacion;
    }

    private TO_ReciboFacturacionCabecera convierteTO_ReciboFacturacionCabecera(List<fac_TableBeanBinding_Baja_Recibo_Facturacion> listaRecibos) {
        TO_ReciboFacturacionCabecera tO_ReciboFacturacionCabecera = new TO_ReciboFacturacionCabecera();
        for (fac_TableBeanBinding_Baja_Recibo_Facturacion recibo : listaRecibos) {
            tO_ReciboFacturacionCabecera.setAnioFacturacion(recibo.getAnioFacturacion());
            tO_ReciboFacturacionCabecera.setDireccionCompleta(recibo.getDireccionCompleta());
            Fecha fechaEmision = new Fecha(recibo.getFechaEmision());
            Fecha fechaVencimiento = new Fecha(recibo.getFechaVencimiento());
            tO_ReciboFacturacionCabecera.setFechaEmision(fechaEmision.getFecha());
            tO_ReciboFacturacionCabecera.setFechaVencimiento(fechaVencimiento.getFecha());
            tO_ReciboFacturacionCabecera.setIdCiclo(recibo.getIdCiclo());
            tO_ReciboFacturacionCabecera.setIdCliente(recibo.getIdCliente());
            tO_ReciboFacturacionCabecera.setIdCorrRecfac(recibo.getIdCorrRecfac().longValue());
            tO_ReciboFacturacionCabecera.setIdTipoDocumentoT(recibo.getIdTipoDocumentoT());
            tO_ReciboFacturacionCabecera.setIgvCalculado(recibo.getIgvCalculado());
            tO_ReciboFacturacionCabecera.setIgvUtilizado(recibo.getIgvUtilizado());
            tO_ReciboFacturacionCabecera.setMesFacturacion(recibo.getMesFacturacion());
            tO_ReciboFacturacionCabecera.setMontoPendiente(recibo.getMontoPendiente());
            tO_ReciboFacturacionCabecera.setMontoPendienteNoImponible(recibo.getMontoPendienteNoImponible());
            tO_ReciboFacturacionCabecera.setNombreCompletoCliente(recibo.getNombreCompletoCliente());
            tO_ReciboFacturacionCabecera.setNumInscripcion(recibo.getNumInscripcion().longValue());
            tO_ReciboFacturacionCabecera.setNumMesesAtrasados(recibo.getNumMesesAtrasados());
            tO_ReciboFacturacionCabecera.setReccolCodigo(recibo.getReccolCodigo());
            tO_ReciboFacturacionCabecera.setReccolSerie(recibo.getReccolSerie());
            tO_ReciboFacturacionCabecera.setReccolVerificacion(recibo.getReccolVerificacion());
            tO_ReciboFacturacionCabecera.setReciboAnterior(recibo.getReciboAnterior());
            tO_ReciboFacturacionCabecera.setRedondeo(recibo.getRedondeo());
            tO_ReciboFacturacionCabecera.setSaldoRecibosAnteriores(recibo.getSaldoRecibosAnteriores());
            tO_ReciboFacturacionCabecera.setTotalPendiente(recibo.getTotalPendiente());
            tO_ReciboFacturacionCabecera.setVolumenAgua(recibo.getVolumenAgua());
            tO_ReciboFacturacionCabecera.setVolumenDesague(recibo.getVolumenDesague());
        }
        return tO_ReciboFacturacionCabecera;
    }

    private List<TO_ReciboFacturacionCargos> convierteTO_ReciboFacturacionCargos(List<fac_TableBeanBinding_Baja_Recibo_Facturacion_Cargos> listaCargos) {
        List<TO_ReciboFacturacionCargos> listaTOReciboFacturacionCargos = new ArrayList<TO_ReciboFacturacionCargos>(1);
        if (listaCargos != null && !listaCargos.isEmpty()) {
            for (fac_TableBeanBinding_Baja_Recibo_Facturacion_Cargos cargo : listaCargos) {
                TO_ReciboFacturacionCargos tO_ReciboFacturacionCargos = new TO_ReciboFacturacionCargos();
                tO_ReciboFacturacionCargos.setConceptoCargo(cargo.getConceptoCargo());
                tO_ReciboFacturacionCargos.setIdConcepto(cargo.getIdConcepto().longValue());
                if (cargo.getIdCorrConvenios() != null) {
                    tO_ReciboFacturacionCargos.setIdCorrConvenios(cargo.getIdCorrConvenios().longValue());
                }
                tO_ReciboFacturacionCargos.setIdCorrRecfac(cargo.getIdCorrRecfac().longValue());
                tO_ReciboFacturacionCargos.setIdCorrReciboFacturacionCargos(cargo.getIdCorrReciboFacturacionCargos().longValue());
                tO_ReciboFacturacionCargos.setImponible(cargo.getImponible());
                tO_ReciboFacturacionCargos.setMontoCargado(cargo.getMontoCargado());
                tO_ReciboFacturacionCargos.setNumCuota(cargo.getNumCuota());
                tO_ReciboFacturacionCargos.setTotalCuotas(cargo.getTotalCuotas());
                listaTOReciboFacturacionCargos.add(tO_ReciboFacturacionCargos);
            }
        }
        return listaTOReciboFacturacionCargos;
    }

    private TO_RecibosFacturacionDatos1 convierteTO_ReciboFacturacionDatos1(List<fac_TableBeanBinding_Baja_Recibos_Datos1> listaDatos1) {
        TO_RecibosFacturacionDatos1 tO_RecibosFacturacionDatos1 = new TO_RecibosFacturacionDatos1();
        for (fac_TableBeanBinding_Baja_Recibos_Datos1 dato1 : listaDatos1) {
            tO_RecibosFacturacionDatos1.setNumInscripcion(dato1.getNumInscripcion().longValue());
            tO_RecibosFacturacionDatos1.setConsumoAgua(dato1.getConsumoAgua());
            tO_RecibosFacturacionDatos1.setConsumoDesague(dato1.getConsumoDesague());
            tO_RecibosFacturacionDatos1.setIdCorrRecfac(dato1.getIdCorrRecfac().longValue());
            tO_RecibosFacturacionDatos1.setIdMedidor(dato1.getIdMedidor());
            tO_RecibosFacturacionDatos1.setIdOrigenConsumoT(dato1.getIdOrigenConsumoT());
            if (dato1.getLecturaActual() != null) {
                tO_RecibosFacturacionDatos1.setLecturaActual(dato1.getLecturaActual().longValue());
            }
            if (dato1.getLecturaAnterior() != null) {
                tO_RecibosFacturacionDatos1.setLecturaAnterior(dato1.getLecturaAnterior().longValue());
            }
            if (dato1.getFechaLectura() != null) {
                Fecha fechaLectura = new Fecha(dato1.getFechaLectura());
                tO_RecibosFacturacionDatos1.setFechaLectura(fechaLectura.getFecha());
            }
            if (dato1.getFechaLecturaAnterior() != null) {
                Fecha fechaLecturaAnterior = new Fecha(dato1.getFechaLecturaAnterior());
                tO_RecibosFacturacionDatos1.setFechaLecturaAnterior(fechaLecturaAnterior.getFecha());
            }
        }
        return tO_RecibosFacturacionDatos1;
    }

    private TO_RecibosFacturacionDatos2 convierteTO_ReciboFacturacionDatos2(List<fac_TableBeanBinding_Baja_Recibos_Datos2> listaDatos2) {
        TO_RecibosFacturacionDatos2 tO_RecibosFacturacionDatos2 = new TO_RecibosFacturacionDatos2();
        for (fac_TableBeanBinding_Baja_Recibos_Datos2 dato2 : listaDatos2) {
            tO_RecibosFacturacionDatos2.setNumInscripcion(dato2.getNumInscripcion().longValue());
            tO_RecibosFacturacionDatos2.setIdCorrRutaReparto(dato2.getIdCorrRutaReparto());
            tO_RecibosFacturacionDatos2.setNumGrupo(dato2.getNumGrupo());
            tO_RecibosFacturacionDatos2.setNumSecuenciaReparto(dato2.getNumSecuenciaReparto());
            tO_RecibosFacturacionDatos2.setRutacon(dato2.getRutacon());
            tO_RecibosFacturacionDatos2.setfGetcodigocatastral(dato2.getFGetcodigocatastral());
        }
        return tO_RecibosFacturacionDatos2;
    }

    private List<TO_RecibosFacturacionDatos3> convierteTO_ReciboFacturacionDatos3(List<fac_TableBeanBinding_Baja_Recibos_Datos3> listaDatos3) {
        List<TO_RecibosFacturacionDatos3> listaTOReciboFacturacionDatos3 = new ArrayList<TO_RecibosFacturacionDatos3>(1);
        if (listaDatos3 != null && !listaDatos3.isEmpty()) {
            for (fac_TableBeanBinding_Baja_Recibos_Datos3 dato3 : listaDatos3) {
                TO_RecibosFacturacionDatos3 tO_RecibosFacturacionDatos3 = new TO_RecibosFacturacionDatos3();
                fac_TableBeanBinding_Baja_Recibos_Datos3PK baja_Recibos_Datos3PK = dato3.getId();
                tO_RecibosFacturacionDatos3.setNumInscripcion(baja_Recibos_Datos3PK.getNumInscripcion().longValue());
                tO_RecibosFacturacionDatos3.setIdPeriodoAnio(baja_Recibos_Datos3PK.getIdPeriodoAnio());
                tO_RecibosFacturacionDatos3.setIdPeriodoMes(baja_Recibos_Datos3PK.getIdPeriodoMes());
                tO_RecibosFacturacionDatos3.setConsumoFacturadoPeriodo(dato3.getTotal().longValue());
                listaTOReciboFacturacionDatos3.add(tO_RecibosFacturacionDatos3);
            }
        }
        return listaTOReciboFacturacionDatos3;
    }

    private TO_RecibosFacturacionDatos4 convierteTO_ReciboFacturacionDatos4(List<fac_TableBeanBinding_Baja_Recibos_Datos4> listaDatos4) {
        TO_RecibosFacturacionDatos4 tO_RecibosFacturacionDatos4 = new TO_RecibosFacturacionDatos4();
        for (fac_TableBeanBinding_Baja_Recibos_Datos4 datos4 : listaDatos4) {
            tO_RecibosFacturacionDatos4.setNumInscripcion(datos4.getNumInscripcion().longValue());
            tO_RecibosFacturacionDatos4.setCuu(datos4.getCuu());
            tO_RecibosFacturacionDatos4.setHorario(datos4.getHorario());
            tO_RecibosFacturacionDatos4.setNuu(datos4.getNuu());
            tO_RecibosFacturacionDatos4.setTarifa(datos4.getTarifa());
        }
        return tO_RecibosFacturacionDatos4;
    }

    @Override
    public TO_Informacion_Suministro obtenerTO_Informacion_Suministro(Long numSuministro) throws Exception {
        TO_Informacion_Suministro tO_Informacion_Suministro = null;
        Session s = null;
        try {
            s = Sesion.getSesionComercial();
            TbSuministro tbSuministro = (TbSuministro) s.getNamedQuery("TbSuministro.findByNumInscripcion")
                    .setLong("numInscripcion", numSuministro)
                    .uniqueResult();
            if (tbSuministro == null) {
                throw new ExceptionComercial("SUMINISTRO NO ENCONTRADO");
            }
            Table_FichaCatastralSISGECO table_FichaCatastralSISGECO;
            List<Table_LecturasSuministro> listaLecturasSuministro;
            List<Table_ConsumoSuministro> listaConsumosSuministro;
            List<Table_FacturacionSuministro> listaFacturacionesSuministro;
            tO_Informacion_Suministro = new TO_Informacion_Suministro();
            table_FichaCatastralSISGECO = (Table_FichaCatastralSISGECO) s.getNamedQuery("Table_FichaCatastralSISGECO.getFichaCatastralSISGECO")
                    .setLong(0, numSuministro)
                    .uniqueResult();
            listaLecturasSuministro = s.getNamedQuery("Table_LecturasSuministro.getLecturasSuministro")
                    .setLong(0, numSuministro)
                    .list();
            listaConsumosSuministro = s.getNamedQuery("Table_ConsumoSuministro.getConsumoSuministro")
                    .setLong(0, numSuministro)
                    .list();
            listaFacturacionesSuministro = s.getNamedQuery("Table_FacturacionSuministro.getFacturacionSuministro")
                    .setLong(0, numSuministro)
                    .list();
            tO_Informacion_Suministro.setTable_FichaCatastralSISGECO(table_FichaCatastralSISGECO);
            tO_Informacion_Suministro.setListaLecturasSuministro(listaLecturasSuministro);
            tO_Informacion_Suministro.setListaConsumosSuministro(listaConsumosSuministro);
            tO_Informacion_Suministro.setListaFacturacionesSuministro(listaFacturacionesSuministro);
        } catch (Exception e) {
            throw e;
        } finally {
            Sesion.cerrarSession(s);
        }
        return tO_Informacion_Suministro;
    }

    @Override
    public Table_Lecturas_Telemetria_Suministro obtenerTableLecturasTelemetriaSuministro(Long numSuministro, Date fecha_inicio, Date fecha_final, String variable, String unidad_medida) throws Exception {
        Table_Lecturas_Telemetria_Suministro tableLecturasTelemetriaSuministro = null;
        Session s = null;
        try {
            s = Sesion.getSesionComercial();
            TbSuministro tbSuministro = (TbSuministro) s.getNamedQuery("TbSuministro.findByNumInscripcion")
                    .setLong("numInscripcion", numSuministro)
                    .uniqueResult();
            if (tbSuministro == null) {
                throw new ExceptionComercial("SUMINISTRO NO ENCONTRADO");
            }
            tableLecturasTelemetriaSuministro = (Table_Lecturas_Telemetria_Suministro) s.getNamedQuery("Table_Lecturas_Telemetria_Suministro.getLecturasTelemetriaSuministro")
                    .setLong(0, numSuministro)
                    .setDate(1, fecha_inicio)
                    .setDate(2, fecha_final)
                    .setString(3, variable)
                    .setString(4, unidad_medida)
                    .uniqueResult();
        } catch (Exception e) {
            throw e;
        } finally {
            Sesion.cerrarSession(s);
        }
        return tableLecturasTelemetriaSuministro;
    }

    @Override
    public String generarSimulacionFacturacion(int anio, int mes, int id_provincia, int id_distrito) throws Exception {
        Session s = null;
        String cad = "";
        TbPeriodoEstadoDistritoSimuladorFacturacion estadoDistrito = null;
        Date fechaGeneracionSimulacionFacturacion = null;
        try {
            s = Sesion.getSesionComercial();
            TbPeriodoEstadoDistritoSimuladorFacturacionPK tbPeriodoEstadoDistritoSimuladorFacturacionPK = new TbPeriodoEstadoDistritoSimuladorFacturacionPK(anio, mes, id_provincia, id_distrito);
            estadoDistrito = (TbPeriodoEstadoDistritoSimuladorFacturacion) s.get(TbPeriodoEstadoDistritoSimuladorFacturacion.class, tbPeriodoEstadoDistritoSimuladorFacturacionPK);
            if (estadoDistrito != null) {
                if (estadoDistrito.getIdEstadoSimulacionFacturacion() == Parametro.idEstadoSimulacionFacturacion_FACTURACION_GENERADA.getInt()) {
                    throw new Exception("YA SE HA GENERADO LA SIMULACION DE FACTURACION");
                }
                if (estadoDistrito.getIdEstadoSimulacionFacturacion() == Parametro.idEstadoSimulacionFacturacion_GENERANDO_FACTURACION.getInt()) {
                    throw new Exception("SIMULACION DE FACTURACION EN PROCESO");
                }
                estadoDistrito.setIdEstadoSimulacionFacturacion(Parametro.idEstadoSimulacionFacturacion_GENERANDO_FACTURACION.getInt());
                estadoDistrito.setPorcentajeAvanceProceso(Parametro.PorcentajeAvanceProceso_INICIAL.getInt());
                s.update(estadoDistrito);
            } else {
                estadoDistrito = new TbPeriodoEstadoDistritoSimuladorFacturacion(tbPeriodoEstadoDistritoSimuladorFacturacionPK);
                estadoDistrito.setIdEstadoSimulacionFacturacion(Parametro.idEstadoSimulacionFacturacion_GENERANDO_FACTURACION.getInt());
                estadoDistrito.setPorcentajeAvanceProceso(Parametro.PorcentajeAvanceProceso_INICIAL.getInt());
                s.save(estadoDistrito);
            }
            s.flush();
            s.close();
            System.out.println("*************Inicio de Generar Simulacion de Facturacion******************");
            cad = administrarReciboDAOLocal.generarSimulacionFacturacion(dataSourceProceso, anio, mes, id_provincia, id_distrito);
            s = Sesion.getSesionComercial();
            estadoDistrito = (TbPeriodoEstadoDistritoSimuladorFacturacion) s.get(TbPeriodoEstadoDistritoSimuladorFacturacion.class, tbPeriodoEstadoDistritoSimuladorFacturacionPK);
            estadoDistrito.setIdEstadoSimulacionFacturacion(Parametro.idEstadoSimulacionFacturacion_FACTURACION_GENERADA.getInt());
            estadoDistrito.setPorcentajeAvanceProceso(Parametro.PorcentajeAvanceProceso_FINAL.getInt());
            if (estadoDistrito.getFechaGeneracionSimulacionFacturacion() == null) {
                fechaGeneracionSimulacionFacturacion = Calendar.getInstance().getTime();
                estadoDistrito.setFechaGeneracionSimulacionFacturacion(fechaGeneracionSimulacionFacturacion);
            }
            s.update(estadoDistrito);
            s.flush();
            s.close();
        } catch (Exception e) {
            verlog.warn(e.toString(), e);
            if (!s.isOpen()) {
                s = Sesion.getSesionComercial();
            }
            if (estadoDistrito != null) {
                estadoDistrito.setIdEstadoSimulacionFacturacion(Parametro.IdEstadoPreFacturacionPeriodoDistrito_PREFACTURACION_SIN_GENERAR.getInt());
                estadoDistrito.setPorcentajeAvanceProceso(Parametro.PorcentajeAvanceProceso_ERROR.getInt());
                s.update(estadoDistrito);
                s.flush();
            }
            throw e;
        } finally {
            Sesion.cerrarSession(s);
        }
        return cad;
    }

    @Override
    public TbAfiliadoPagoProgramadoVisanet registrarPedidoAfiliadoPagoProgramado(String idTipoDocumento, String idDocumento, String nombre, String apellidoPaterno, String apellidoMaterno, String celular, String email, Long numInscripcion, String diaPago, BigDecimal montoMaximo) throws Exception {
        TbAfiliadoPagoProgramadoVisanet tbAfiliadoPagoProgramadoVisanet = null;
        List<TbAfiliadoPagoProgramadoVisanet> listaTbAfiliadoPagoProgramadoVisanet = null;
        Session s = null;
        try {
            s = Sesion.getSesionComercial();
            Map condiciones = new HashMap();
            condiciones.put("numInscripcion", numInscripcion);
            condiciones.put("idEstadoAfiliacionT", Parametro.idEstadoAfiliacionVisanetPagoProgramado_AFILIADO.getVal());
            listaTbAfiliadoPagoProgramadoVisanet = s.createCriteria(TbAfiliadoPagoProgramadoVisanet.class).add(Restrictions.allEq(condiciones)).list();

            if (listaTbAfiliadoPagoProgramadoVisanet != null && !listaTbAfiliadoPagoProgramadoVisanet.isEmpty()) {
                throw new ExceptionComercial("YA EXISTE UNA TARJETA TOKENIZADA PARA EL SUMINISTRO " + numInscripcion);
            } else {//GENERAMOS EL PEDIDO
                tbAfiliadoPagoProgramadoVisanet = new TbAfiliadoPagoProgramadoVisanet();
                tbAfiliadoPagoProgramadoVisanet.setIdTipoDocumentoTarjetahabienteT(idTipoDocumento);
                tbAfiliadoPagoProgramadoVisanet.setIdDocumentoTarjetahabiente(idDocumento);
                tbAfiliadoPagoProgramadoVisanet.setNombreTarjetahabiente(nombre);
                tbAfiliadoPagoProgramadoVisanet.setApellidoPaternoTarjetahabiente(apellidoPaterno);
                tbAfiliadoPagoProgramadoVisanet.setApellidoMaternoTarjetahabiente(apellidoMaterno);
                tbAfiliadoPagoProgramadoVisanet.setCelularTarjetahabiente(celular);
                tbAfiliadoPagoProgramadoVisanet.setCorreoTarjetahabiente(email);
                tbAfiliadoPagoProgramadoVisanet.setNumInscripcion(numInscripcion);
                tbAfiliadoPagoProgramadoVisanet.setDiaPago(diaPago);
                tbAfiliadoPagoProgramadoVisanet.setMontoMaximo(montoMaximo);
                tbAfiliadoPagoProgramadoVisanet.setFechaInicioAfiliacion(new Fecha().getDate());
                tbAfiliadoPagoProgramadoVisanet.setIdEstadoAfiliacionT(Parametro.idEstadoAfiliacionVisanetPagoProgramado_SIN_COMPLETAR_AFILIACION.getVal());
                s.save(tbAfiliadoPagoProgramadoVisanet);
                s.flush();
            }
        } catch (Exception e) {
            verlog.warn(e.toString(), e);
            throw e;
        } finally {
            Sesion.cerrarSession(s);
        }
        return tbAfiliadoPagoProgramadoVisanet;
    }

    @Override
    public TbAfiliadoPagoProgramadoVisanet registrarAfiliadoPagoProgramado(Long idPedido, String token, String numTarjeta, Integer mesVencimiento, Integer anioVencimiento) throws Exception {
        TbAfiliadoPagoProgramadoVisanet tbAfiliadoPagoProgramadoVisanet = null;
        Session s = null;
        try {
            s = Sesion.getSesionComercial();
            Map condiciones = new HashMap();
            condiciones.put("idCorrAfiliadoPagoProgramadoVisanet", idPedido);
            tbAfiliadoPagoProgramadoVisanet = (TbAfiliadoPagoProgramadoVisanet) s.createCriteria(TbAfiliadoPagoProgramadoVisanet.class).add(Restrictions.allEq(condiciones)).uniqueResult();

            if (tbAfiliadoPagoProgramadoVisanet == null) {
                throw new ExceptionComercial("NO SE ENCONTRÓ PEDIDO " + idPedido);
            } else {//GENERAMOS EL PEDIDO
                tbAfiliadoPagoProgramadoVisanet.setToken(token);
                tbAfiliadoPagoProgramadoVisanet.setNumeroTarjeta(numTarjeta);
                tbAfiliadoPagoProgramadoVisanet.setMesVencimiento(mesVencimiento);
                tbAfiliadoPagoProgramadoVisanet.setAnioVencimiento(anioVencimiento);
                tbAfiliadoPagoProgramadoVisanet.setFechaAlta(new Fecha().getDate());
                tbAfiliadoPagoProgramadoVisanet.setIdEstadoAfiliacionT(Parametro.idEstadoAfiliacionVisanetPagoProgramado_AFILIADO.getVal());
                s.save(tbAfiliadoPagoProgramadoVisanet);
                s.flush();
                //Enviamos mensaje a correo
                String asuntoEmail = "AFILIACIÓN A DÉBITO AUTOMÁTICO. ";
                
                String mensajeMail = "";
                String inicioDocumento = "<!DOCTYPE html><html lang='es'><head><meta charset='utf-8'></head><body style='font-family: Candara;'>";
                String inicioContainer = "<div style='margin:0 auto;text-align:center;'>";
                String findiv = "</div>";
                String finDocumento = " </body></html>";

                mensajeMail += inicioDocumento;
                mensajeMail += inicioContainer;
                mensajeMail += "<img style='max-width: 100%' src='https://www.epsgrau.pe/webpage/controlador/archivos/20517.png'/>";
                mensajeMail += "<br><br><p style='color: #071877;display: inline;font-family:Candara;font-size:15px;'>¡HOLA " + tbAfiliadoPagoProgramadoVisanet.getNombreTarjetahabiente().toUpperCase() + ", GRACIAS POR AFILIARTE A DÉBITO AUTOMÁTICO!</p>";

                mensajeMail += "<br><p style='color: #071877;font-family:Candara;font-size:14px;'>SUMINISTRO: " + tbAfiliadoPagoProgramadoVisanet.getNumInscripcion();
                mensajeMail += "<br><br>DÍA DE PAGO: " + "DÍA " + tbAfiliadoPagoProgramadoVisanet.getDiaPago() + " DE CADA MES";
                mensajeMail += "<br><br>MONTO MÁXIMO:  S/ " + tbAfiliadoPagoProgramadoVisanet.getMontoMaximo();
                mensajeMail += "<br><br>FECHA AFILIACIÓN: " + Fecha.cambiarFormatoInmediato(tbAfiliadoPagoProgramadoVisanet.getFechaAlta(), "dd/MM/YYYY hh:mm:ss a") + "</p>";
                mensajeMail += "<br><br><p><img style='max-width: 100%' src='https://www.epsgrau.pe/webpage/controlador/archivos/20523.png'/></p>";
                mensajeMail += "<br><br><p style='margin:0 auto;text-align:left;color: #071877;font-family:Candara;font-size:13px;'>La fecha indicada como \"Dia de Pago\" será el primer dia en que se intentará debitar el monto total de su deuda, de su tarjeta afiliada, en caso no sea posible debitar la deuda(Por diversos motivos, por ejemplo: Saldo insuficiente), se realizarán como máximo 4 intentos más cada dos días.<br>"
                        + "Ejemplo día de pago asignado: 4 de cada mes<br>"
                        + "Primer Intento: día 4.<br>"
                        + "Segundo Intento: día 6.<br>"
                        + "Tercer Intento: día 8.<br>"
                        + "Cuarto Intento: dia 10.<br>"
                        + "Quinto Intento: día 12, en caso no sea posible debitar en el quinto intento, ya no se debitará en el mes.<br>";
                mensajeMail += "El monto indicado como \"Monto Máximo\" será verificado antes de realizar el débito automatico, en caso la deuda total sea superior al monto máximo indicado, no se realizará el débito automático.<br><br>";
                mensajeMail += "<strong style='font-family:Candara;font-size:13px;'>Por favor, no respondas a este correo electrónico.</strong> Esta comunicación ha sido enviada por EPS GRAU S.A. El contenido de este email es confidencial, si lo ha recibido por error ignórelo.<br></p>";
                mensajeMail += "<img style='max-width: 100%' src='https://www.epsgrau.pe/webpage/controlador/archivos/20519.png'/>";
//                mensajeMail += Fecha.cambiarFormatoInmediato(new Date(), "dd/MM/YYYY hh:mm:ss a");
                mensajeMail += findiv;//fin de container
                mensajeMail += finDocumento;//fin de documento

                if (mensajero.conectarServidorMail()) {
                    mensajero.completaDatos(mensajero.getUsuario(), tbAfiliadoPagoProgramadoVisanet.getCorreoTarjetahabiente(), asuntoEmail, mensajeMail, null, null, null, null);
                    mensajero.ejecutarEnvio();
                }
            }
        } catch (Exception e) {
            verlog.warn(e.toString(), e);
            throw e;
        } finally {
            Sesion.cerrarSession(s);
        }
        return tbAfiliadoPagoProgramadoVisanet;
    }

    @Override
    public String envioMasivoReciboDigitalACorreosElectronicosDeClientes(Integer tipoEleccion) throws Exception {
        List<SuministroParaEnvioReciboDigital> listaSuministroParaEnvioReciboDigital;
        String mensajeEnvio = "";
        String namedQuery = "";
        Session s = null;
        Transaction tx = null;
        int cantidadRecibosEnviados = 0;
        boolean envioParaAfiliadosReciboDigital = Boolean.FALSE;
        String correoElectronicoEmisor = "";
        try {
            switch (tipoEleccion) {
                case 1:
                    namedQuery = "SuministroParaEnvioReciboDigital.getSuministrosAfiliadosParaElEnvioReciboDigital";
                    correoElectronicoEmisor = this.mensajeroReciboDigitalMail.obtenerCorreoElectronicoEmisor();
                    envioParaAfiliadosReciboDigital = Boolean.TRUE;
                    break;
                case 2:
                    namedQuery = "SuministroParaEnvioReciboDigital.getSuministrosNOAfiliadosParaElEnvioReciboDigital";
                    correoElectronicoEmisor = this.mensajeroRecibosPensionesAClientesMail.obtenerCorreoElectronicoEmisor();
                    break;
                default:
                    throw new ExceptionComercial("TIPO DE ELECCIÓN INCORRECTA.");
            }
            
            s = Sesion.getSesionProcesosComerciales();
            Fecha fechaActual = new Fecha();
            Boolean sePuedeEnviarRecibos = Boolean.FALSE;
            sePuedeEnviarRecibos = Boolean.parseBoolean(s.createSQLQuery("select * from f_se_puede_enviar_recibos_por_correo_electronico_fecha_envio(?,?);")
                    .setString(0, fechaActual.getFecha())
                    .setString(1, correoElectronicoEmisor)
                    .uniqueResult()
                    .toString());
            if(!sePuedeEnviarRecibos){
                throw new ExceptionComercial("YA NO SE PUEDE SEGUIR ENVIADO RECIBOS DE PENSIONES POR CORREO ELECTRÓNICO. HA LLEGADO A LA CUOTA MÁXIMA DE ENVÍO. INTÉNTELO PASANDO 24 HORAS.");
            }
            TbPeriodo tbPeriodo = this.tbPeriodoFacadeLocal.buscarPeriodoActual(s);
            int periodoAnioActual = tbPeriodo.getTbPeriodoPK().getIdPeriodoAnio();
            int periodoMesActual = tbPeriodo.getTbPeriodoPK().getIdPeriodoMes();
            listaSuministroParaEnvioReciboDigital = s.getNamedQuery(namedQuery)
                    .setInteger(0, periodoAnioActual)
                    .setInteger(1, periodoMesActual)
                    .list();

            if (listaSuministroParaEnvioReciboDigital == null) {
                throw new ExceptionComercial("NO SE ENCONTRARON RECIBOS PENDIENTES PARA ENVIAR");
            }
            for (SuministroParaEnvioReciboDigital suministroParaEnvioReciboDigital : listaSuministroParaEnvioReciboDigital) {
                tx = s.beginTransaction();
                tx.begin();
                Long idReciboFacturacion = suministroParaEnvioReciboDigital.getIdReciboFacturacion();
                Long idSuministroReciboDigital = suministroParaEnvioReciboDigital.getIdSuministroReciboDigital();
                Date fechaEnvio = Calendar.getInstance().getTime();
                enviarReciboDigitalCorreo(suministroParaEnvioReciboDigital, envioParaAfiliadosReciboDigital);
                TbReciboDigitalEnviado tbReciboDigitalEnviado = new TbReciboDigitalEnviado();
                tbReciboDigitalEnviado.setTbReciboFacturacion(new TbReciboFacturacion(idReciboFacturacion));
                if(idSuministroReciboDigital != null){
                    tbReciboDigitalEnviado.setTbSuministrosReciboDigital(new TbSuministrosReciboDigital(idSuministroReciboDigital));
                }
                tbReciboDigitalEnviado.setFechaEnvio(fechaEnvio);
                tbReciboDigitalEnviado.setHoraEnvio(fechaEnvio);
                tbReciboDigitalEnviado.setCorreoElectronicoEmisor(correoElectronicoEmisor);
                s.save(tbReciboDigitalEnviado);
                s.flush();
                tx.commit();
                cantidadRecibosEnviados++;
            }
            mensajeEnvio = "SE ENVIARON " + cantidadRecibosEnviados + " RECIBOS DE PENSIONES A LOS CORREOS ELECTRÓNICOS DE LOS CLIENTES.";
        } catch (Exception e) {
            if (tx != null) {
                tx.rollback();
            }
            e.printStackTrace();
            throw e;
        } finally {
            Sesion.cerrarSession(s);
        }
        return mensajeEnvio;
    }

    private void enviarReciboDigitalCorreo(SuministroParaEnvioReciboDigital suministroParaEnvioReciboDigital, boolean envioParaAfiliadosReciboDigital) throws Exception {
        String correoElectronico = suministroParaEnvioReciboDigital.getCorreoElectronico();
        int anioFacturacionRecibo = suministroParaEnvioReciboDigital.getAnioFacturacion();
        int mesFacturacionRecibo = suministroParaEnvioReciboDigital.getMesFacturacion();
        Long numSuministro = suministroParaEnvioReciboDigital.getNumSuministro();
        String asuntoEmail = "RECIBO DIGITAL EPSGRAU S.A. ";
        String mensajeMail = generaMensajeMailParaEnvioRecibosPensionesAClientes(suministroParaEnvioReciboDigital, envioParaAfiliadosReciboDigital);
        String rutaArchivoEnviarAdjunto = generarRutaArchivoReciboFacturacion(numSuministro, anioFacturacionRecibo, mesFacturacionRecibo);
        if(envioParaAfiliadosReciboDigital){
            if (mensajeroReciboDigitalMail.conectarServidorDeCorreo()) {
                mensajeroReciboDigitalMail.completaDatosParaEnvio(correoElectronico, asuntoEmail, mensajeMail, rutaArchivoEnviarAdjunto);
                mensajeroReciboDigitalMail.enviarCorreo();
            }
        }else{
            if (mensajeroRecibosPensionesAClientesMail.conectarServidorDeCorreo()) {
                mensajeroRecibosPensionesAClientesMail.completaDatosParaEnvio(correoElectronico, asuntoEmail, mensajeMail, rutaArchivoEnviarAdjunto);
                mensajeroRecibosPensionesAClientesMail.enviarCorreo();
            }
        }
        
        if (rutaArchivoEnviarAdjunto != null && rutaArchivoEnviarAdjunto.trim().length() > 0) {
            File miDir = new File(rutaArchivoEnviarAdjunto);
            miDir.delete();//ELIMINANDO ARCHIVO PDF
        }
    }
    private String generaMensajeMailParaEnvioRecibosPensionesAClientes(SuministroParaEnvioReciboDigital suministroParaEnvioReciboDigital, boolean envioParaAfiliadosReciboDigital){
        String fechaVencimientoRecibo = suministroParaEnvioReciboDigital.getFechaVencimientoRecibo();
        BigDecimal totalPendienteRecibo = suministroParaEnvioReciboDigital.getTotalPendienteRecibo();
        String mensajeMail = "";
        String inicioDocumento = "<!DOCTYPE html><html lang='es'><head><meta charset='utf-8'></head><body style='font-family: Helvetica;'>";
        String inicioContainer = "<div style='margin:0 auto;text-align:center;'>";
        String findiv = "</div>";
        String finDocumento = " </body></html>";
        
        mensajeMail += inicioDocumento;
        mensajeMail += inicioContainer;
        if(envioParaAfiliadosReciboDigital){
            mensajeMail += "<img style='max-width: 100%' src='https://www.epsgrau.pe/webpage/controlador/archivos/20057.png'/>";
            mensajeMail += "<br><br><p style='color: #26457C;display: inline;'>A continuación te enviamos la información de tu recibo</p>";
            mensajeMail += "<br><br><br><br><p style='color: #26457C'>TOTAL: <strong>" + totalPendienteRecibo.toString() + "</strong>";
            mensajeMail += "<br><br>Fecha de vencimiento: " + fechaVencimientoRecibo + "</p>";
            mensajeMail += "<br><br><p><img style='max-width: 100%' src='https://www.epsgrau.pe/webpage/controlador/archivos/20056.png'/></p>";
            mensajeMail += "<br><br><p><a href='https://www.epsgrau.pe/webpage/oficinavirtual/pagos-digitales/'><img style='max-width: 100%' src='https://www.epsgrau.pe/webpage/controlador/archivos/23513.png'/></a></p>";
            mensajeMail += "<br><br><p style='color: #26457C'>Adicionalmente, ten en cuenta lo siguiente:<br><br>"
                    + "* Solo puedes realizar tus pagos con el código de tu suministro.<br>"
                    + "* Los pagos realizados en la web institucional, código QR, débito automático, CARs, oficinas y agente red digital se registran en tiempo real.<br>"
                    + "* El uso de la web o las oficinas de otros bancos o agentes autorizados están sujetos a restricciones y condiciones de la entidad.<br>"
                    + "</p>";
            mensajeMail += "<img style='max-width: 100%' src='https://www.epsgrau.pe/webpage/controlador/archivos/35891.png'/>";
        }else{
            mensajeMail += "<img style='max-width: 100%' src='https://www.epsgrau.pe/webpage/controlador/archivos/23772.png'/>";
            mensajeMail += "<br><br><p style='color: #26457C;display: inline;'><strong>Estimado usuario</strong></p>";
            mensajeMail += "<br><br><p style='color: #26457C;text-align:justify;max-width:1000px;display:inline-block;'>Agosto, mes de la Patrona de las Américas Santa Rosa de Lima, nos encomendamos a ella por la salud, la familia, el trabajo y la unión.<br><br>"
                    + "Gracias por ser parte fundamental de esta empresa, y aportar a su cadena de valor, con tu aporte "
                    + "y el de otros usuarios podremos seguir creciendo para llegar a más Piuranos y mejorar cada día "
                    + "nuestros servicios.<br><br>"
                    + "Comprometidos con tu salud y tu bienestar; que agosto sea un mes lleno de prosperidad, salud, "
                    + "unión familiar y trabajo.<br><br></p>";
            mensajeMail += "<br><br><p><a href='https://www.epsgrau.pe/webpage/oficinavirtual/pagos-digitales/'><img style='max-width: 100%' src='https://www.epsgrau.pe/webpage/controlador/archivos/23513.png'/></a></p><br><br>";
            mensajeMail += "<img style='max-width: 100%' src='https://www.epsgrau.pe/webpage/controlador/archivos/23488.png'/>";
        }
        mensajeMail += findiv;//fin de container
        mensajeMail += finDocumento;//fin de documento
        
        return mensajeMail;
    }
    private String generarRutaArchivoReciboFacturacion(Long numSuministro, int anioFacturacionRecibo, int mesFacturacionRecibo) throws Exception {
        boolean duplicado = Boolean.FALSE;
        boolean suministroTieneDesagueIndustrialFacturado = Boolean.FALSE;
        String archivo = null;
        String directorioSalida;
        List<Long> nis = new ArrayList<Long>(1);
        nis.add(numSuministro);
        String bd = bajarRecibosFacturacionPeriodoSuministrosParaImpresion(anioFacturacionRecibo, mesFacturacionRecibo, nis);
        verlog.debug(bd);

        InicioRemoto inicioRemoto = new InicioRemoto();
        directorioSalida = bd.substring(0, bd.lastIndexOf('/')) + "/";
        suministroTieneDesagueIndustrialFacturado = suministroTieneDesagueIndustrialFacturado(anioFacturacionRecibo, mesFacturacionRecibo, numSuministro);
        archivo = inicioRemoto.obtenerRecibo("PDF", "MUL", "NOR", directorioSalida, bd, nis, duplicado, suministroTieneDesagueIndustrialFacturado);
        if (bd != null && bd.trim().length() > 0) {
            File archivoSqlite = new File(bd);//ELIMINANDO ARCHIVO SQLITE
            archivoSqlite.delete();
        }
        return archivo;
    }
    
    
    @Override
    public String liberarReciboProrrateo(List<TO_ReciboFacturacion> listaRecibosConNota) throws Exception {
        boolean se_libero_recibo = Boolean.FALSE;
        Session s = null;
        String mensaje="RECIBOS LIBERADOS : ";
        try {
            s = Sesion.getSesionComercial();
            for (int i = 0; i < listaRecibosConNota.size(); i++) {
                se_libero_recibo = Boolean.parseBoolean(s.createSQLQuery("select * from sp_fa_liberarReciboProrrateo(?,?);")
                    .setLong(0, listaRecibosConNota.get(i).getNumInscripcion())
                    .setString(1, listaRecibosConNota.get(i).getCodigoRecibo())
                    .uniqueResult()
                    .toString());
                System.out.println("se_libero_recibo==>"+i+" "+se_libero_recibo);
                if(se_libero_recibo){
                    mensaje=mensaje+" "+listaRecibosConNota.get(i).getCodigoRecibo();
                    System.out.println(mensaje+" mensaje");
                }
            }
           
        } finally {
            Sesion.cerrarSession(s);
        }
        return mensaje;
    }
    
    @Override
    public String obtenerTokenNotificacionSMS(String numeroTelefono) throws Exception {
        String tokenNotificacionSMS = null;
        Session s = null;
        try{
            s = Sesion.getSesionComercial();
            TbParametrosNotificacionesSms tbParametrosNotificacionesSms = (TbParametrosNotificacionesSms)s.createCriteria(TbParametrosNotificacionesSms.class)
                    .add(Restrictions.eq("numeroCelular", numeroTelefono))
                    .addOrder(Order.desc("idCorrParametroNotificacionesSms"))
                    .setMaxResults(1)
                    .uniqueResult();
            if(tbParametrosNotificacionesSms == null){
                throw new ExceptionComercial("NÚMERO DE TELÉFONO NO ENCONTRADO");
            }
            if(!tbParametrosNotificacionesSms.getVigente()){
                throw new ExceptionComercial("NÚMERO DE TELÉFONO NO VIGENTE");
            }
            tokenNotificacionSMS = tbParametrosNotificacionesSms.getTokenScm();
        }finally{
            Sesion.cerrarSession(s);
        }
        return tokenNotificacionSMS;
    }
    
    @Override
    public void registarOrUpdateParametroNotificacionSMS(String numeroTelefono, String tokenScm) throws Exception {
        Session s = null;
        try{
            s = Sesion.getSesionComercial();
            TbParametrosNotificacionesSms tbParametrosNotificacionesSms = (TbParametrosNotificacionesSms)s.createCriteria(TbParametrosNotificacionesSms.class)
                    .add(Restrictions.eq("numeroCelular", numeroTelefono))
                    .addOrder(Order.desc("idCorrParametroNotificacionesSms"))
                    .setMaxResults(1)
                    .uniqueResult();
            if(tbParametrosNotificacionesSms == null || !tbParametrosNotificacionesSms.getVigente()){
                Date now = Calendar.getInstance().getTime();
                tbParametrosNotificacionesSms = new TbParametrosNotificacionesSms();
                tbParametrosNotificacionesSms.setFechaAlta(now);
                tbParametrosNotificacionesSms.setNumeroCelular(numeroTelefono);
                tbParametrosNotificacionesSms.setTokenScm(tokenScm);
                tbParametrosNotificacionesSms.setVigente(Boolean.TRUE);
                s.persist(tbParametrosNotificacionesSms);
            }else{
                tbParametrosNotificacionesSms.setTokenScm(tokenScm);
                s.update(tbParametrosNotificacionesSms);
            }
            s.flush();
        }finally{
            Sesion.cerrarSession(s);
        }
    }
    
    @Override
    public List<SuministroParaEnvioReciboPorSMS> obtenerSuministrosParaEnvioReciboPorSMS() throws Exception {
        List<SuministroParaEnvioReciboPorSMS> listaSuministroParaEnvioReciboPorSMS;
        Session s = null;
        try{
            s = Sesion.getSesionComercial();
            TbPeriodo tbPeriodo = this.tbPeriodoFacadeLocal.buscarPeriodoActual(s);
            int periodoAnioActual = tbPeriodo.getTbPeriodoPK().getIdPeriodoAnio();
            int periodoMesActual = tbPeriodo.getTbPeriodoPK().getIdPeriodoMes();
            listaSuministroParaEnvioReciboPorSMS = s.getNamedQuery("SuministroParaEnvioReciboPorSMS.getSuministroParaEnvioReciboPorSMS")
                    .setInteger(0, periodoAnioActual)
                    .setInteger(1, periodoMesActual)
                    .list();
            if (listaSuministroParaEnvioReciboPorSMS == null) {
                throw new ExceptionComercial("NO SE ENCONTRARON RECIBOS DE FACTIRACIÓN PENDIENTES PARA ENVIAR");
            }
        }finally{
            Sesion.cerrarSession(s);
        }
        return listaSuministroParaEnvioReciboPorSMS;
    }
    
    @Override
    public void registrarEnvioReciboFacturacionPorSMS(Long idCorRecFac, String numeroCelular) throws Exception {
        Session s = null;
        try{
            s = Sesion.getSesionComercial();
            TbReciboFacturacion tbReciboFacturacion = (TbReciboFacturacion)s.getNamedQuery("TbReciboFacturacion.findByIdCorrRecfac")
                    .setLong("idCorrRecfac", idCorRecFac)
                    .uniqueResult();
            if(tbReciboFacturacion == null){
                throw new ExceptionComercial("RECIBO DE FACTURACIÓN NO ENCONTRADO");
            }
            TbReciboEnviadoSms tbReciboYaEnviadoPorSMS = (TbReciboEnviadoSms)s.getNamedQuery("TbReciboEnviadoSms.findByIdCorrRecfacNumeroCelular")
                    .setLong("idCorrRecfac", idCorRecFac)
                    .setString("numeroCelular", numeroCelular)
                    .uniqueResult();
            if(tbReciboYaEnviadoPorSMS != null){
                throw new ExceptionComercial("RECIBO DE FACTURACIÓN YA FUE ENVIADO AL CELULAR N° "+numeroCelular+" POR SMS.");
            }
            Date fechaEnvio = Calendar.getInstance().getTime();
            TbReciboEnviadoSms tbReciboEnviadoSms = new TbReciboEnviadoSms();
            tbReciboEnviadoSms.setTbReciboFacturacion(tbReciboFacturacion);
            tbReciboEnviadoSms.setFechaEnvio(fechaEnvio);
            tbReciboEnviadoSms.setNumeroCelular(numeroCelular);
            s.save(tbReciboEnviadoSms);
            s.flush();
        }finally{
            Sesion.cerrarSession(s);
        }
    }
    
    @Override
    public List<SuministroParaEnvioReciboPorSMS> obtenerSuministroParaEnvioReciboPorSMS(Long numSuministro) throws Exception {
        List<SuministroParaEnvioReciboPorSMS> listaSuministroParaEnvioReciboPorSMS;
        Session s = null;
        try{
            s = Sesion.getSesionComercial();
            TbPeriodo tbPeriodo = this.tbPeriodoFacadeLocal.buscarPeriodoActual(s);
            int periodoAnioActual = tbPeriodo.getTbPeriodoPK().getIdPeriodoAnio();
            int periodoMesActual = tbPeriodo.getTbPeriodoPK().getIdPeriodoMes();
            listaSuministroParaEnvioReciboPorSMS = s.getNamedQuery("SuministroParaEnvioReciboPorSMS.getSuministroParaEnvioReciboPorSMS_Individual")
                    .setLong(0, numSuministro)
                    .setInteger(1, periodoAnioActual)
                    .setInteger(2, periodoMesActual)
                    .list();
            if (listaSuministroParaEnvioReciboPorSMS == null || listaSuministroParaEnvioReciboPorSMS.isEmpty()) {
                throw new ExceptionComercial("NO SE ENCONTRÓ RECIBO DE FACTURACIÓN DE ESTE PERIODO PARA ENVIAR");
            }
            for(SuministroParaEnvioReciboPorSMS suministroParaEnvioReciboPorSMS : listaSuministroParaEnvioReciboPorSMS){
                String numeroCelularTitularSuministro = suministroParaEnvioReciboPorSMS.getSuministroParaEnvioReciboPorSMSPK().getCelularCliente();
                if(numeroCelularTitularSuministro == null || numeroCelularTitularSuministro.isEmpty()){
                    throw new ExceptionComercial("SUMINISTRO NO TIENE REGISTRADO CELULAR DEL TITULAR PARA ENVIAR RECIBO DE FACTURACIÓN POR SMS");
                }
                if(numeroCelularTitularSuministro.length()<9){
                    throw new ExceptionComercial("CELULAR N° "+numeroCelularTitularSuministro+" DEL TITULAR NO ES VÁLIDO. YA QUE LA CANTIDAD DE CARACTERES ES "+numeroCelularTitularSuministro.length());
                }
            }
        }finally{
            Sesion.cerrarSession(s);
        }
        return listaSuministroParaEnvioReciboPorSMS;
    }
    
    @Override
    public String generarNotaCreditoPorNotaDebitoProrrateo(Long num_inscripcion, int anio, int mes, int consumo_agua, int consumo_desague, BigDecimal consumo_area, String codUsuario, Long numSolicitud) throws Exception {
        Session s = null;
        String mensaje = null;
        try {
            s = Sesion.getSesionComercial();
            TbSuministro suministro = (TbSuministro) s.get(TbSuministro.class, num_inscripcion);
            if (suministro == null) {
                throw new ExceptionComercial("SUMINISTRO NO ENCONTRADO");
            }
            int id_provincia = suministro.getIdProvincia();
            int id_distrito = suministro.getIdDistrito();
            int id_ciclo = suministro.getTbCiclo().getTbCicloPK().getIdCiclo();
            
            mensaje = administrarReciboDAOLocal.generarNotaCreditoPorNotaDebitoProrrateo(s, num_inscripcion, anio, mes, id_provincia, id_distrito, id_ciclo, consumo_agua, consumo_desague, consumo_area, codUsuario, numSolicitud);
            TbNota tbNota = (TbNota) s.get(TbNota.class, Long.parseLong(mensaje));
            Date now = Calendar.getInstance().getTime();
            administrarReciboDAOLocal.registrarComportamientoComercialEmitirNota(s, tbNota, Parametro.IdAnexo_EMITIR_NOTA_REGULARIZACION_VOLUMEN_PRORRATEO_DU, now);

        } finally {
            Sesion.cerrarSession(s);
        }
        return mensaje;
    }
    
    @Override
    public String generarDevolucionNotaCobranza(String numNotaCobranza) throws Exception {        
        Session s = null;
        String mensaje="";
        try {
            s = Sesion.getSesionComercial();            
            mensaje = s.createSQLQuery("select * from f_generar_nota_devolucion_cheque(?);").setString(0, numNotaCobranza).uniqueResult().toString();           
            System.out.println("MENSAJE: ");
            System.out.println(mensaje);
        } finally {
            Sesion.cerrarSession(s);
        }
        return mensaje;
    }
    
    @Override
    public void registrarEntregaReciboDeFacturacion(String numeroRecibo, String longitud, String latitud, String dniUsuarioRegistro) throws Exception {
        Session s = null;
        Transaction tx = null;
        String serieRecibo = "";
        String codigoRecibo = "";
        String verificacionRecibo = ""; 
        try {
            serieRecibo = numeroRecibo.split("-")[0];
            codigoRecibo = numeroRecibo.split("-")[1];
            verificacionRecibo = numeroRecibo.split("-")[2];
            s = Sesion.getSesionComercial();
            TbUsuario tbUsuario = servicioUsuario.getUsuario(dniUsuarioRegistro);
            if(tbUsuario == null) {
                throw new ExceptionComercial("USUARIO DE SISTEMA NO ENCONTRADO");
            }
            TbReciboFacturacion tbReciboFacturacion = (TbReciboFacturacion) s.getNamedQuery("TbReciboFacturacion.findBySerieCodigoVerificacion")
                    .setString("reccolSerie", serieRecibo)
                    .setString("reccolCodigo", codigoRecibo)
                    .setString("reccolVerificacion", verificacionRecibo)
                    .uniqueResult();
            if (tbReciboFacturacion == null) {
                throw new ExceptionComercial("RECIBO DE FACTURACIÓN NO ENCONTRADO");
            }
            
            TbReciboFacturacionEntregado tbReciboFacturacionEntregadoExistente = (TbReciboFacturacionEntregado) s.getNamedQuery("TbReciboFacturacionEntregado.findByIdCorrRecfac")
                    .setLong("idCorrRecfac", tbReciboFacturacion.getIdCorrRecfac())
                    .uniqueResult();
            if (tbReciboFacturacionEntregadoExistente != null) {
                throw new ExceptionComercial("RECIBO DE FACTURACIÓN YA HA SIDO ENTREGADO");
            }
            tx = s.beginTransaction();
            tx.begin();
            TbReciboFacturacionEntregado tbReciboFacturacionEntregado = new TbReciboFacturacionEntregado();
            tbReciboFacturacionEntregado.setTbReciboFacturacion(tbReciboFacturacion);
            tbReciboFacturacionEntregado.setTbSuministro(tbReciboFacturacion.getTbSuministro());
            tbReciboFacturacionEntregado.setNumeroRecibo(numeroRecibo);
            tbReciboFacturacionEntregado.setDniUsuarioRegistro(tbUsuario.getIdUsuario());
            tbReciboFacturacionEntregado.setNombreUsuarioRegistro(tbUsuario.getNombreCalculado());
            tbReciboFacturacionEntregado.setLongitud(longitud);
            tbReciboFacturacionEntregado.setLatitud(latitud);
            tbReciboFacturacionEntregado.setFechaRegistro(new Fecha().getDate());
            s.save(tbReciboFacturacionEntregado);
            s.flush();
            String sql = "SELECT * FROM sp_actualiza_tb_recibo_facturacion_entregado(?)";
            String mensajeActualizacion = (String) s.createSQLQuery(sql).
                setLong(0, tbReciboFacturacionEntregado.getIdCorrReciboFacturacionEntregados()).uniqueResult();
            System.out.println("mensajeActualizacion: " + mensajeActualizacion);
            tx.commit();
        } catch (Exception re) {
            if (tx != null) {
                tx.rollback();
            }
            throw re;
        } finally {
            Sesion.cerrarSession(s);
        }
    }
}
