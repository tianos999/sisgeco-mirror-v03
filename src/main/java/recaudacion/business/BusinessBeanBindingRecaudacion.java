/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package recaudacion.business;

import alertas.dao.AdministrarAlertasDAO;
import comercial.dao.entity.TbBancoEmpresaFacadeLocal;
import comercial.dao.entity.TbCarsFacadeLocal;
import comercial.dao.entity.TbChequeFacadeLocal;
import comercial.dao.entity.TbCierreCajeroAutorizadoFacadeLocal;
import comercial.dao.entity.TbCierreCajeroFacadeLocal;
import comercial.dao.entity.TbCierreDiarioOficinaRecaudacionFacadeLocal;
import comercial.dao.entity.TbCierreOficinaAutorizadoFacadeLocal;
import comercial.dao.entity.TbDepositosComercialesFacadeLocal;
import comercial.dao.entity.TbDistritoFacadeLocal;
import comercial.dao.entity.TbNotaFacadeLocal;
import comercial.dao.entity.TbOficinaRecaudacionFacadeLocal;
import comercial.dao.entity.TbProgramaCorteDetalleFacadeLocal;
import comercial.dao.entity.TbReaperturaCajeroAutorizadoFacadeLocal;
import comercial.dao.entity.TbRecaudacionDiariaFacadeLocal;
import comercial.dao.entity.TbRecaudadorFacadeLocal;
import comercial.dao.entity.TbSupervisorFacadeLocal;
import comercial.entity.TbBancoEmpresa;
import comercial.entity.TbCars;
import comercial.entity.TbCheque;
import comercial.entity.TbCierreCajero;
import comercial.entity.TbCierreCajeroAutorizado;
import comercial.entity.TbCierreDiarioOficinaRecaudacion;
import comercial.entity.TbCierreOficinaAutorizado;
import comercial.entity.TbComprobantePago;
import comercial.entity.TbConceptos;
import comercial.entity.TbConexionAgua;
import comercial.entity.TbConexionDesague;
import comercial.entity.TbContratoSuministro;
import comercial.entity.TbContratoSuministroPendiente;
import comercial.entity.TbConvenio;
import comercial.entity.TbConvenioCuotas;
import comercial.entity.TbConvenioRecibos;
import comercial.entity.TbCorteServicioPeticion;
import comercial.entity.TbCuentaCorriente;
import comercial.entity.TbCuentaCorrienteDetalle;
import comercial.entity.TbDepositosComerciales;
import comercial.entity.TbDepositosComercialesRemitoDetalle;
import comercial.entity.TbDepositosComercialesVouchersBancarios;
import comercial.entity.TbNota;
import comercial.entity.TbNotaCobranza;
import comercial.entity.TbNotaDetalleCargos;
import comercial.entity.TbOficinaRecaudacion;
import comercial.entity.TbOficioRpta;
import comercial.entity.TbProgramaCorteDetalle;
import comercial.entity.TbReaperturaCajeroAutorizado;
import comercial.entity.TbRecaudacionDiaria;
import comercial.entity.TbRecaudador;
import comercial.entity.TbRecaudadorCanalPago;
import comercial.entity.TbRecaudadorPK;
import comercial.entity.TbReciboColateral;
import comercial.entity.TbReciboFacturacion;
import comercial.entity.TbSesionPagoVisa;
import comercial.entity.TbSesionPagoVisaDetalleRecibos;
import comercial.entity.TbSistemaEps;
import comercial.entity.TbSolicitudServicio;
import comercial.entity.TbSolicitudServicioConvenio;
import comercial.entity.TbSolicitudServiciosSolicitados;
import comercial.entity.TbSuministro;
import comercial.entity.TbSuministroAutorizacionPagoEspecial;
import comercial.entity.TbSupervisor;
import comercial.helper.Parametro;
import static comercial.helper.Parametro.idEstadoSistemaT_FACTURACION;
import comercial.helper.Sesion;
import exceptions.ExceptionAdministrarSuministro;
import exceptions.ExceptionComercial;
import exceptions.ExceptionRecaudacion;
import helper.Fecha;
import helper.Funciones;
import helper.OrdenaListas;
import helper.Utiles_Convert_Entidad_TO;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.math.BigDecimal;
import java.math.BigInteger;
import java.math.RoundingMode;
import java.sql.SQLException;
import java.text.ParseException;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Collection;
import java.util.Collections;
import java.util.Comparator;
import java.util.Date;
import java.util.GregorianCalendar;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import mac.business.BussinessSolicitudesLocal;
import mac.business.ConvenioBusiness;
import net.sf.json.JSONSerializer;
import org.hibernate.Criteria;
import org.hibernate.FetchMode;
import org.hibernate.Query;
import org.hibernate.Session;
import org.hibernate.Transaction;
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
import pojo.CierreCajaDiario;
import pojo.MontosVoucherBancario;
import pojo.ReaperturaCajaRecaudador;
import pojo.RecaudacionChequeDeposito;
import pojo.RecaudacionDeposito;
import pojo.RecaudacionTarjetaDeposito;
import pojo.Recaudador;
import pojo.RegistroBanco;
import pojo.SuministroDocumentosNegocio;
import pojo.SuministroRecibosPendientes;
import pojo.Supervisor;
import pojo.TableBeanBinding_App_Gotita_Cliente;
import pojo.TableBeanBinding_App_Gotita_Pagos;
import pojo.TableBeanBinding_App_Gotita_Recibos;
import pojo.TableBeanBinding_Cobranza_Actual;
import pojo.TableBeanBinding_DetalleReciboParaPago;
import pojo.TableBeanBinding_SuministroMensajesReciboFacturacion;
import pojo.rec_TablaBeanBinding_Cajeros_con_o_sin_Cierre;
import pojo.rec_TableBeanBinding_DetalleRecibo_Suministro;
import recaudacion.bancos.ExportadorBancos;
import recaudacion.bancos.util.ParametrosBanco;
import recaudacion.dao.AdministrarPagosLocal;
import recaudacion.dao.BeanBindingRecaudacionDAOLocal;
import seguridad.servicios.ServicioUsuario;
import sisgeco.seguridad.delegate.SeguridadDelegate;
import sisgeco.seguridad.entity.TbUsuario;
import to.TO_Cars;
import to.TO_DepositoRemito;
import to.TO_InfoComprobanteParaPagoElectronico;
import to.TO_InfoDeudaSegunCantidadRecibosMasAntiguosSuministro;
import to.TO_InfoDeudaTotalSuministro;
import to.TO_InfoSuministroParaPagoElectronico;
import to.TO_ObjetoTipo;
import to.TO_OficinaCars;
import to.TO_RecaudacionDeposito;
import to.TO_RecaudacionDepositoDetalle;
import to.TO_RecaudacionRemito;
import to.TO_RecaudacionRemitoDetalle;
import to.TO_ReciboFacturacion;
import to.TO_SuministroHeader;
import to.TO_TicketDeposito;
import to.TO_Voucher;

/**
 *
 * @author jacosta
 */
public class BusinessBeanBindingRecaudacion implements BusinessBeanBindingRecaudacionLocal {

    private static Logger verlog = LoggerFactory.getLogger(BusinessBeanBindingRecaudacion.class);
    @Autowired
    private TbSupervisorFacadeLocal tbSupervisorFacadeLocal;
    @Autowired
    private TbCierreDiarioOficinaRecaudacionFacadeLocal tbCierreDiarioOficinaRecaudacionFacadeLocal;
    @Autowired
    private TbRecaudadorFacadeLocal tbRecaudadorFacadeLocal;
    @Autowired
    private TbRecaudacionDiariaFacadeLocal tbRecaudacionDiariaFacadeLocal;
    @Autowired
    private TbCierreCajeroFacadeLocal tbCierreCajeroFacadeLocal;
    @Autowired
    private ServicioUsuario servicioUsuario;
    @Autowired
    private TbCierreCajeroAutorizadoFacadeLocal tbCierreCajeroAutorizadoFacadeLocal;
    @Autowired
    private TbOficinaRecaudacionFacadeLocal tbOficinaRecaudacionFacadeLocal;
    @Autowired
    private TbCierreOficinaAutorizadoFacadeLocal tbCierreOficinaAutorizadoFacadeLocal;
    @Autowired
    private AdministrarAlertasDAO administrarAlertasDAO;
    @Autowired
    private BussinessSolicitudesLocal bussinessSolicitudesLocal;
    @Autowired
    private SeguridadDelegate seguridadDelegate;
    @Autowired
    private ConvenioBusiness bussinessConvenio;
    @Autowired
    private AdministrarPagosLocal administrarPagosLocal;
    @Autowired
    private TbProgramaCorteDetalleFacadeLocal tbProgramaCorteDetalleFacadeLocal;
    @Autowired
    private TbDepositosComercialesFacadeLocal tbDepositosComercialesFacadeLocal;
    @Autowired
    private TbChequeFacadeLocal tbChequeFacadeLocal;
    @Autowired
    private TbBancoEmpresaFacadeLocal tbBancoEmpresaFacadeLocal;
    @Autowired
    private TbDistritoFacadeLocal tbDistritoFacadeLocal;
    @Autowired
    private TbNotaFacadeLocal tbNotaFacadeLocal;
    @Autowired
    private TbCarsFacadeLocal tbCarsFacadeLocal;
    private TbReaperturaCajeroAutorizadoFacadeLocal tbReaperturaCajeroAutorizadoFacadeLocal;
    private ExportadorBancos exportarBcp;
    private ExportadorBancos exportarCajaPiura;
    private ExportadorBancos exportarCajaSullana;
    private ExportadorBancos exportarContinental;
    private ExportadorBancos exportarFalabella;
    private ExportadorBancos exportarTelefonica;
    private ExportadorBancos exportarCajaPaita;
    private ExportadorBancos exportarBanBif;
    private String directorio_tmp;
    

    public void setDirectorio_tmp(String directorio_tmp) {
        this.directorio_tmp = directorio_tmp;
    }

    public void setExportarBcp(ExportadorBancos exportarBcp) {
        this.exportarBcp = exportarBcp;
    }

    public void setExportarCajaPiura(ExportadorBancos exportarCajaPiura) {
        this.exportarCajaPiura = exportarCajaPiura;
    }

    public void setExportarCajaSullana(ExportadorBancos exportarCajaSullana) {
        this.exportarCajaSullana = exportarCajaSullana;
    }

    public void setExportarContinental(ExportadorBancos exportarContinental) {
        this.exportarContinental = exportarContinental;
    }

    public void setExportarFalabella(ExportadorBancos exportarFalabella) {
        this.exportarFalabella = exportarFalabella;
    }

    public void setExportarTelefonica(ExportadorBancos exportarTelefonica) {
        this.exportarTelefonica = exportarTelefonica;
    }

    public void setExportarCajaPaita(ExportadorBancos exportarCajaPaita) {
        this.exportarCajaPaita = exportarCajaPaita;
    }

    public void setExportarBanBif(ExportadorBancos exportarBanBif) {
        this.exportarBanBif = exportarBanBif;
    }

    public TbReaperturaCajeroAutorizadoFacadeLocal getTbReaperturaCajeroAutorizadoFacadeLocal() {
        return tbReaperturaCajeroAutorizadoFacadeLocal;
    }

    public void setTbReaperturaCajeroAutorizadoFacadeLocal(TbReaperturaCajeroAutorizadoFacadeLocal tbReaperturaCajeroAutorizadoFacadeLocal) {
        this.tbReaperturaCajeroAutorizadoFacadeLocal = tbReaperturaCajeroAutorizadoFacadeLocal;
    }
    
    @Override
    public List<TableBeanBinding_SuministroMensajesReciboFacturacion> buscarMensajesReciboFacturacionByCodCatasral(int id_provincia, int id_distrito, int id_sector, int id_manzana, int lote, int sublote, boolean islimitado, int idPeriodoAnio, int idPeriodMes, int idCiclo) throws Exception {
        List<TableBeanBinding_SuministroMensajesReciboFacturacion> lista = null;
        Session s = null;
        try {
            s = Sesion.getSesionComercial();
            lista = beanBindingRecaudacionDAOLocal.buscarMensajesReciboFacturacionByCodCatasral(s, id_provincia, id_distrito, id_sector, id_manzana, lote, sublote, islimitado, idPeriodoAnio, idPeriodMes, idCiclo);
        } catch (Exception e) {
            throw e;
        } finally {
            Sesion.cerrarSession(s);
        }
        return lista;
    }

    @Override
    public TableBeanBinding_SuministroMensajesReciboFacturacion buscarMensajesReciboFacturacionByNumInscripcion(Long numInscripcion, int idPeriodoAnio, int idPeriodMes) throws Exception {
        Session s = null;
        TableBeanBinding_SuministroMensajesReciboFacturacion tbbsmrf = null;
        try {
            s = Sesion.getSesionComercial();
            tbbsmrf = beanBindingRecaudacionDAOLocal.buscarMensajesReciboFacturacionByNumInscripcion(s, numInscripcion, idPeriodoAnio, idPeriodMes);
        } catch (Exception e) {
            throw e;
        } finally {
            Sesion.cerrarSession(s);
        }
        return tbbsmrf;
    }

    @Override
    public List<TableBeanBinding_SuministroMensajesReciboFacturacion> buscarMensajesReciboFacturacionByRangoCodCatasral(int id_provincia_o, int id_distrito_o, int id_sector_o, int id_manzana_o, int lote_o, int sublote_o, int lote_f, int sublote_f, boolean islimitado, int idPeriodoAnio, int idPeriodMes, int idCiclo) throws Exception {
        List<TableBeanBinding_SuministroMensajesReciboFacturacion> lista = null;
        Session s = null;
        try {
            s = Sesion.getSesionComercial();
            lista = beanBindingRecaudacionDAOLocal.buscarMensajesReciboFacturacionByRangoCodCatasral(s, id_provincia_o, id_distrito_o, id_sector_o, id_manzana_o, lote_o, sublote_o, lote_f, sublote_f, islimitado, idPeriodoAnio, idPeriodMes, idCiclo);
        } finally {
            Sesion.cerrarSession(s);
        }
        return lista;
    }

    @Override
    public List<TableBeanBinding_SuministroMensajesReciboFacturacion> buscarMensajesReciboZona(int id_provincia, int id_distrito, int numZona, int idPeriodoAnio, int idPeriodMes, int idCiclo, boolean islimitado) throws Exception {
        List<TableBeanBinding_SuministroMensajesReciboFacturacion> lista = null;
        Session s = null;
        try {
            s = Sesion.getSesionComercial();
            lista = beanBindingRecaudacionDAOLocal.buscarMensajesReciboZona(s, id_provincia, id_distrito, numZona, idPeriodoAnio, idPeriodMes, idCiclo, islimitado);
        } catch (Exception e) {
            throw e;
        } finally {
            Sesion.cerrarSession(s);
        }
        return lista;
    }

    @Override
    public List<TbReciboFacturacion> buscarRecibos_del_Suministros(Long num_inscripcion) throws Exception {
        Session s = null;
        List<TbReciboFacturacion> lista = null;
        //TableBeanBinding_SuministroReciboFacturacion tbbsrf = null;
        try {
            s = Sesion.getSesionComercial();
            lista = beanBindingRecaudacionDAOLocal.buscarRecibos_del_Suministros(s, num_inscripcion);
        } catch (Exception e) {
            throw e;
        } finally {
            Sesion.cerrarSession(s);
        }
        return lista;

    }

    @Override
    public List<TO_ReciboFacturacion> buscarRecibos_del_SuministroTo(Long num_inscripcion) throws Exception {
        Session s = null;
        List<TbReciboFacturacion> lista = null;
        List<TO_ReciboFacturacion> listaTO = null;
        try {
            s = Sesion.getSesionComercial();
            lista = beanBindingRecaudacionDAOLocal.buscarRecibos_del_Suministros(s, num_inscripcion);
            listaTO = obtenerListaTORecibosFacturacion(lista);
        } catch (Exception e) {
            throw e;
        } finally {
            Sesion.cerrarSession(s);
        }
        return listaTO;
    }

    @Override
    public List<TO_ReciboFacturacion> buscarRecibos_del_SuministrosSinReclamo(Session s, long num_inscripcion, int idTipoPlataformaT) throws ParseException{
        List<TbReciboFacturacion> lista = null;
        List<TO_ReciboFacturacion> listaTO = null;
        lista = beanBindingRecaudacionDAOLocal.buscarRecibos_del_SuministrosSinReclamo(s, num_inscripcion, idTipoPlataformaT);
        listaTO = obtenerListaTORecibosFacturacion(lista);
        return listaTO;
    }

    private List<TO_ReciboFacturacion> obtenerListaTORecibosFacturacion(List<TbReciboFacturacion> listaRF) {
        List<TO_ReciboFacturacion> lista = null;
        if (listaRF != null) {
            lista = new ArrayList<TO_ReciboFacturacion>(listaRF.size());
            for (TbReciboFacturacion tbReciboFacturacion : listaRF) {
                TO_ReciboFacturacion torf = null;
                torf = Utiles_Convert_Entidad_TO.convierteTbReciboFacturacionATO(tbReciboFacturacion, false);
                lista.add(torf);
            }
        }
        return lista;
    }

    @Override
    public List<rec_TableBeanBinding_DetalleRecibo_Suministro> buscarDetalle_Recibos_del_Suministros(Long id_recibo) throws Exception {
        Session s = null;
        List<rec_TableBeanBinding_DetalleRecibo_Suministro> lista = null;

        try {
            s = Sesion.getSesionComercial();
            lista = s.getNamedQuery("rec_TableBeanBinding_DetalleRecibo_Suministro.getDetalleRecibo").setLong(0, id_recibo).list();
        } catch (Exception e) {
            throw e;
        } finally {
            Sesion.cerrarSession(s);
        }
        return lista;
    }

    @Override
    public List<TbOficinaRecaudacion> buscarTodasOficinasRecaudacion() throws Exception {
        Session s = null;
        List<TbOficinaRecaudacion> lista = null;
        try {
            s = Sesion.getSesionComercial();
            lista = s.createQuery("from TbOficinaRecaudacion as o").list();
        } catch (Exception e) {
            lista = new ArrayList<TbOficinaRecaudacion>(1);
            verlog.warn(e.getMessage());
        } finally {
            Sesion.cerrarSession(s);
        }
        return lista;
    }

    @Override
    public List<TbOficinaRecaudacion> buscarTodasOficinasRecaudacionHabilitadas() throws Exception {
        Session s = null;
        List<TbOficinaRecaudacion> lista = null;
        try {
            s = Sesion.getSesionComercial();
            lista = s.createQuery("from TbOficinaRecaudacion as o  where o.flagHabilitado=true order by idCorrOficinaRecaudacion").list();
        } catch (Exception e) {
            lista = new ArrayList<TbOficinaRecaudacion>(1);
            verlog.warn(e.getMessage());
        } finally {
            Sesion.cerrarSession(s);
        }
        return lista;
    }

    @Override
    public List<TbRecaudador> buscarRecaudadores_x_Oficina(Long id_oficina) throws Exception {
        Session s = null;
        List<TbRecaudador> lista = null;
        //TableBeanBinding_SuministroReciboFacturacion tbbsrf = null;
        try {
            s = Sesion.getSesionComercial();
            lista = buscarRecaudadoresPorOficina(s, id_oficina);
        } finally {
            Sesion.cerrarSession(s);
        }
        return lista;
    }
    @Autowired
    private BeanBindingRecaudacionDAOLocal beanBindingRecaudacionDAOLocal;

    @Override
    public List<Recaudador> buscarTodosRecaudadores() throws RuntimeException {
        List<Recaudador> listaRecaudadors = null;
        Session s = null;
        try {
            s = Sesion.getSesionComercial();
            List<TbRecaudador> lista = tbRecaudadorFacadeLocal.findAll(s);
            if (lista != null) {
                listaRecaudadors = new ArrayList<Recaudador>(lista.size());
                for (TbRecaudador tbRecaudador : lista) {
                    Recaudador recaudador = Utiles_Convert_Entidad_TO.convierteRecaudadorATO(tbRecaudador);
                    listaRecaudadors.add(recaudador);
                }
            }
        } catch (RuntimeException e) {
            verlog.warn(e.getMessage(), e);
            throw e;
        } finally {
            Sesion.cerrarSession(s);
        }
        return listaRecaudadors;
    }

    @Override
    public Recaudador buscarRecaudador(String dniRecaudador) throws RuntimeException {
        Recaudador recaudador = null;
        Session s = null;
        try {
            s = Sesion.getSesionComercial();
            TbRecaudador tbRecaudador = tbRecaudadorFacadeLocal.buscar(s, dniRecaudador);
            recaudador = Utiles_Convert_Entidad_TO.convierteRecaudadorATO(tbRecaudador);
        } catch (RuntimeException e) {
            verlog.warn(e.getMessage(), e);
            throw e;
        } finally {
            Sesion.cerrarSession(s);
        }
        return recaudador;
    }

    @Override
    public Supervisor buscarAutoSupervisor() throws RuntimeException {
        Supervisor supervisor = null;
        Session s = null;
        try {
            s = Sesion.getSesionComercial();
            String dniUsuario = servicioUsuario.getDniUsuario();
            TbSupervisor tbSupervisor = tbSupervisorFacadeLocal.buscar(s, dniUsuario);
            if (tbSupervisor != null) {
                supervisor = Utiles_Convert_Entidad_TO.convierteSupervisorATO(tbSupervisor);
                List<TbRecaudador> listaTbRecaudadors = buscarRecaudadoresPorOficina(s, supervisor.getOficinaRecaudacion().getIdOficinaRecaudacion());
                List<Recaudador> listaRecaudadors = convertirListaTbRecaudadors(listaTbRecaudadors, true);
                supervisor.setListaRecaudadores(listaRecaudadors);
            }
        } catch (RuntimeException e) {
            verlog.warn(e.getMessage(), e);
            throw e;
        } finally {
            Sesion.cerrarSession(s);
        }
        return supervisor;
    }

    @Override
    public Supervisor buscarAutoSupervisorAdmin() throws RuntimeException {
        Supervisor supervisor = null;
        Session s = null;
        try {
            s = Sesion.getSesionComercial();
            String dniUsuario = servicioUsuario.getDniUsuario();
            TbSupervisor tbSupervisorAdmin = tbSupervisorFacadeLocal.buscar(s, dniUsuario);
            if (tbSupervisorAdmin != null) {
                supervisor = Utiles_Convert_Entidad_TO.convierteSupervisorATO(tbSupervisorAdmin);
                List<TbOficinaRecaudacion> listTbOficinaRecaudación = tbOficinaRecaudacionFacadeLocal.buscarTodasOficinasRecaudacionHabilitadas(s);
                List<TO_ObjetoTipo> listOficinaRecaudacion = Utiles_Convert_Entidad_TO.convierteListTbOficinaRecaudacionAListObjetoTipo(listTbOficinaRecaudación);
                supervisor.setListaOficinaRecaudacion(listOficinaRecaudacion);
            }
        } catch (RuntimeException e) {
            verlog.warn(e.getMessage(), e);
            throw e;
        } finally {
            Sesion.cerrarSession(s);
        }
        return supervisor;
    }

    private List<Recaudador> convertirListaTbRecaudadors(List<TbRecaudador> listaTbRecaudadors, boolean filtrarHabilitados) {
        List<Recaudador> listaRecaudadors = new ArrayList<Recaudador>(listaTbRecaudadors.size());
        for (TbRecaudador tbRecaudador : listaTbRecaudadors) {
            if (filtrarHabilitados) {
                if (!tbRecaudador.isFlagHabilitado()) {
                    continue;
                }
            }
            Recaudador recaudador = Utiles_Convert_Entidad_TO.convierteRecaudadorATO(tbRecaudador);
            listaRecaudadors.add(recaudador);
        }
        return listaRecaudadors;
    }

    @Override
    public List<Recaudador> obtenerRecaudadoresPorSupervisor(String dniSupervisor) {
        List<Recaudador> listaRecaudadors = null;
        Session s = null;
        try {
            s = Sesion.getSesionComercial();
            TbSupervisor tbSupervisor = tbSupervisorFacadeLocal.buscar(s, dniSupervisor);
            if (tbSupervisor != null) {
                Long idCorrOficinaRecaudacion = tbSupervisor.getTbOficinaRecaudacion().getIdCorrOficinaRecaudacion();
                List<TbRecaudador> listaTbRecaudadors = buscarRecaudadoresPorOficina(s, idCorrOficinaRecaudacion);
                listaRecaudadors = convertirListaTbRecaudadors(listaTbRecaudadors, true);
            }
        } catch (RuntimeException e) {
            verlog.warn(e.getMessage(), e);
            throw e;
        } finally {
            Sesion.cerrarSession(s);
        }
        return listaRecaudadors;
    }

    private List<TbRecaudador> buscarRecaudadoresPorOficina(Session s, long idOficina) {
        List<TbRecaudador> lista = null;
        lista = s.createQuery("from TbRecaudador as o where o.tbRecaudadorPK.idCorrOficinaRecaudacion=?").setLong(0, idOficina).list();
        return lista;
    }

    @Override
    public TbRecaudador registrarRecaudador(Recaudador recaudador) throws Exception {
        TbRecaudador tbRecaudador = null;
        Session s = null;
        TbCars tbCars;
        try {
            s = Sesion.getSesionComercial();
            tbRecaudador = tbRecaudadorFacadeLocal.buscar(s, recaudador.getDni());
            if (tbRecaudador == null) {
                TbUsuario tbUsuario = seguridadDelegate.buscarTbUsuario(recaudador.getDni());
                if (tbUsuario == null) {
                    throw new RuntimeException("NO EXISTE EL USUARIO " + recaudador.getDni() + " EN EL SISTEMA");
                }
                tbCars = obtenerCarsParaRecaudador(s, recaudador);
                tbRecaudador = new TbRecaudador();
                tbRecaudador.setNombres(tbUsuario.getNombreCalculado());
                tbRecaudador.setFlagHabilitado(recaudador.isHabilitado());
                tbRecaudador.setFlagCars(recaudador.getCars());
                tbRecaudador.setTbCars(tbCars);
                tbRecaudador.setFlagAdministradorCars(recaudador.getAdministradorCars());
                TbRecaudadorPK tbRecaudadorPK = new TbRecaudadorPK();
                tbRecaudadorPK.setDniRecaudador(recaudador.getDni());
                tbRecaudadorPK.setIdCorrOficinaRecaudacion(recaudador.getOficinaRecaudacion().getIdOficinaRecaudacion());
                tbRecaudador.setTbRecaudadorPK(tbRecaudadorPK);
                tbRecaudador.setIdGrupoRecaudadorT(recaudador.getIdGrupoRecaudador());
                tbRecaudadorFacadeLocal.create(s, tbRecaudador);
            } else {
                throw new RuntimeException("YA EXISTE UN RECAUDADOR CON DNI: " + recaudador.getDni());
            }
        } catch (Exception ex) {
            verlog.warn("TbRecaudador registrarRecaudador(Recaudador recaudador)", ex);
            throw ex;
        } finally {
            Sesion.cerrarSession(s);
        }
        return tbRecaudador;
    }

    @Override
    public TbRecaudador actualizarRecaudador(Recaudador recaudador) throws Exception {
        TbRecaudador tbRecaudador = null;
        Session s = null;
        TbCars tbCars;
        Transaction tx = null;
        try {
            s = Sesion.getSesionComercial();
            tbRecaudador = tbRecaudadorFacadeLocal.buscar(s, recaudador.getDni());
            if (tbRecaudador == null) {
                throw new RuntimeException("NO EXISTE UN RECAUDADOR CON DNI: " + recaudador.getDni());
            } else {
                tbCars = obtenerCarsParaRecaudador(s, recaudador);
                TbRecaudadorPK tbRecaudadorPK = tbRecaudador.getTbRecaudadorPK();
                long idOficinaRecaudacionNuevo = recaudador.getOficinaRecaudacion().getIdOficinaRecaudacion();
                tbRecaudador.setFlagHabilitado(recaudador.isHabilitado());
                tbRecaudador.setFlagCars(recaudador.getCars());
                tbRecaudador.setTbCars(tbCars);
                tbRecaudador.setFlagAdministradorCars(recaudador.getAdministradorCars());
                tbRecaudadorPK.setIdCorrOficinaRecaudacion(recaudador.getOficinaRecaudacion().getIdOficinaRecaudacion());
                tbRecaudador.setTbRecaudadorPK(tbRecaudadorPK);
                tbRecaudador.setIdGrupoRecaudadorT(recaudador.getIdGrupoRecaudador());
                tx = s.beginTransaction();
                tx.begin();
                s.update(tbRecaudador);
                s.createSQLQuery("update tb_recaudador set id_corr_oficina_recaudacion = " + idOficinaRecaudacionNuevo + " where dni_recaudador like '" + recaudador.getDni().trim() + "'").executeUpdate();
                tx.commit();
            }
        } catch (Exception e) {
            verlog.warn(e.getMessage(), e);
            if (tx != null) {
                tx.rollback();
            }
            throw e;
        } finally {
            Sesion.cerrarSession(s);
        }
        return tbRecaudador;
    }

    private TbCars obtenerCarsParaRecaudador(Session s, Recaudador recaudador) throws Exception {
        TbCars tbCars = null;
        if (recaudador.getCars()) {
            if (recaudador.getIdCorrCars() == null) {
                throw new ExceptionRecaudacion("DEBE INDICAR A QUE CARS PERTENECE EL RECAUDADOR " + recaudador.getDni() + " - " + recaudador.getNombres());
            }
            tbCars = tbCarsFacadeLocal.find(s, recaudador.getIdCorrCars());
            if (tbCars == null) {
                throw new ExceptionRecaudacion("NO EXISTE EL CARS INDICADO CON ID " + recaudador.getIdCorrCars());
            }
        }
        return tbCars;
    }

    @Override
    public TbSupervisor actualizarSupervisor(Supervisor supervisor) {
        TbSupervisor tbSupervisor = null;
        Session s = null;
        try {
            s = Sesion.getSesionComercial();
            tbSupervisor = tbSupervisorFacadeLocal.buscar(s, supervisor.getDniSupervisor());
            if (tbSupervisor == null) {
                throw new RuntimeException("NO EXISTE UN RECAUDADOR CON DNI: " + supervisor.getDniSupervisor());
            } else {
                long idOficinaRecaudacionNuevo = supervisor.getOficinaRecaudacion().getIdOficinaRecaudacion();
                Boolean administra = supervisor.getFlagAdmin();
                if (administra != null) {
                    tbSupervisor.setFlagAdmin(administra);
                }
                tbSupervisor.setFlagHabilitado(supervisor.isFlagHabilitado());
                tbSupervisor.setTbOficinaRecaudacion(new TbOficinaRecaudacion(idOficinaRecaudacionNuevo));
                tbSupervisorFacadeLocal.edit(s, tbSupervisor);
            }
        } catch (RuntimeException e) {
            verlog.warn(e.getMessage(), e);
            throw e;
        } finally {
            Sesion.cerrarSession(s);
        }
        return tbSupervisor;
    }

    @Override
    public TbSupervisor registrarSupervisor(Supervisor supervisor) {
        TbSupervisor tbSupervisor = null;
        Session s = null;
        try {
            s = Sesion.getSesionComercial();
            tbSupervisor = tbSupervisorFacadeLocal.buscar(s, supervisor.getDniSupervisor());
            if (tbSupervisor == null) {
                TbUsuario tbUsuario = seguridadDelegate.buscarTbUsuario(supervisor.getDniSupervisor());
                if (tbUsuario == null) {
                    throw new RuntimeException("NO EXISTE EL USUARIO " + supervisor.getDniSupervisor() + " EN EL SISTEMA");
                }
                long idOficinaRecaudacion = supervisor.getOficinaRecaudacion().getIdOficinaRecaudacion();
                tbSupervisor = new TbSupervisor();
                Boolean administra = supervisor.getFlagAdmin();
                if (administra != null) {
                    tbSupervisor.setFlagAdmin(administra);
                }
                tbSupervisor.setNombres(tbUsuario.getNombreCalculado());
                tbSupervisor.setFlagHabilitado(supervisor.isFlagHabilitado());
                tbSupervisor.setDniSupervisor(supervisor.getDniSupervisor());
                tbSupervisor.setTbOficinaRecaudacion(new TbOficinaRecaudacion(idOficinaRecaudacion));
                tbSupervisorFacadeLocal.create(s, tbSupervisor);
            } else {
                throw new RuntimeException("YA EXISTE UN SUPERVISOR CON DNI: " + supervisor.getDniSupervisor());
            }
        } catch (Exception ex) {
            verlog.warn("TbSupervisor registrarSupervisor(Supervisor supervisor)", ex);
        } finally {
            Sesion.cerrarSession(s);
        }
        return tbSupervisor;
    }

    @Override
    public TbCierreOficinaAutorizado registrarAutorizacionCierreCajaOficina(long idOficina, Date fechaAutorizada) {
        Session s = null;
        TbCierreOficinaAutorizado tbCierreOficinaAutorizado = null;
        try {
            s = Sesion.getSesionComercial();
            validarTbCierreOficinaAutorizado(s, idOficina, fechaAutorizada);
            tbCierreOficinaAutorizado = generarTbCierreOficinaAutorizado(idOficina, fechaAutorizada);
            tbCierreOficinaAutorizadoFacadeLocal.create(s, tbCierreOficinaAutorizado);
            autorizaRecaudadoresSinCierre(s, idOficina, fechaAutorizada);
            registrarNotificacionAutorizacionCierreOficina(s, tbCierreOficinaAutorizado);
        } finally {
            Sesion.cerrarSession(s);
        }
        return tbCierreOficinaAutorizado;
    }

    private void autorizaRecaudadoresSinCierre(Session s, long idOficina, Date fechaAutorizada) {
        List<rec_TablaBeanBinding_Cajeros_con_o_sin_Cierre> cajerosOficina = s.getNamedQuery("rec_TablaBeanBinding_Cajeros_con_o_sin_Cierre.getCajeros_CS_Cierre").setLong(0, idOficina).setString(1, new Fecha(fechaAutorizada).getFecha()).list();

        if (cajerosOficina != null) {
            for (rec_TablaBeanBinding_Cajeros_con_o_sin_Cierre t : cajerosOficina) {
                if (t.getTipo() == 1) {//cajeros pendientes
                    TbCierreCajeroAutorizado tbAutorizacionCierreCaja = null;
                    tbAutorizacionCierreCaja = generarTbAutorizacionCierreCaja(t.getDni_recaudador(), fechaAutorizada);
                    tbCierreCajeroAutorizadoFacadeLocal.create(s, tbAutorizacionCierreCaja);
                    registrarNotificacionAutorizacionCierreRecaudador(tbAutorizacionCierreCaja);
                }
            }
        }
    }

    private void registrarNotificacionCierreCajaRecaudador(Session s, TbRecaudador tbRecaudador, TbCierreCajero tbCierreCajero) {
        TbOficinaRecaudacion tbOficinaRecaudacion = tbRecaudador.getTbOficinaRecaudacion();
        String nombreRecaudador = tbRecaudador.getNombres();
        String dniAdmin = tbRecaudador.getTbRecaudadorPK().getDniRecaudador();
        long idOficina = tbOficinaRecaudacion.getIdCorrOficinaRecaudacion();
        List<TbSupervisor> listaSupervisor = tbSupervisorFacadeLocal.buscarPorOficina(s, idOficina);
        verlog.debug(listaSupervisor.toString());
        Date fCierreCaja = tbCierreCajero.getFecha();
        Date fProceso = tbCierreCajero.getFechaProceso();

        Fecha fechaCierreCaja = new Fecha(fCierreCaja);
        Fecha fechaProceso = new Fecha(fProceso, Fecha.DATE_FORMAT_NOW);

        String sformat = "RECAUDADOR: %s, HA CERRADO SU CAJA DEL %s EL %s";
        String mensaje = String.format(sformat, nombreRecaudador, fechaCierreCaja.getFecha(), fechaProceso.getFecha());
        try {
            for (TbSupervisor tbSupervisor : listaSupervisor) {
                if (!tbSupervisor.getFlagHabilitado()) {
                    continue;
                }
                String dniSupervisor = tbSupervisor.getDniSupervisor();
                administrarAlertasDAO.guardarNotificacion(dniAdmin, dniSupervisor, mensaje);
            }
        } catch (SQLException ex) {
            verlog.warn(ex.getMessage());
        }
    }

    private void registrarNotificacionAutorizacionCierreOficina(Session s, TbCierreOficinaAutorizado tbCierreOficinaAutorizado) {
        String dniAdmin = tbCierreOficinaAutorizado.getDniSupervisorAdmin();
        long idOficina = tbCierreOficinaAutorizado.getIdCorrOficinaRecaudacion();
        List<TbSupervisor> listaSupervisor = tbSupervisorFacadeLocal.buscarPorOficina(s, idOficina);
        verlog.debug(listaSupervisor.toString());
        TbOficinaRecaudacion tbOficinaRecaudacion = tbOficinaRecaudacionFacadeLocal.find(s, idOficina);
        String descripcionOficina = tbOficinaRecaudacion.getDescripcion();
        Fecha fechaAutorizada = new Fecha(tbCierreOficinaAutorizado.getFechaAutorizada());
        String sformat = "SE HA AUTORIZADO EL CIERRE DE CAJA DE OFICINA %s - %s, PARA EL DIA %s";
        String mensaje = String.format(sformat, "" + idOficina, descripcionOficina, fechaAutorizada.getFecha());
        try {
            for (TbSupervisor tbSupervisor : listaSupervisor) {
                if (!tbSupervisor.getFlagHabilitado()) {
                    continue;
                }
                String dniSupervisor = tbSupervisor.getDniSupervisor();
                administrarAlertasDAO.guardarNotificacion(dniAdmin, dniSupervisor, mensaje);
            }
        } catch (SQLException ex) {
            verlog.warn(ex.getMessage());
        }
    }

    private void validarTbCierreOficinaAutorizado(Session s, long idOficina, Date fechaAutorizada) {
        TbOficinaRecaudacion tbOficinaRecaudacion = tbOficinaRecaudacionFacadeLocal.find(s, idOficina);
        if (tbOficinaRecaudacion == null) {
            throw new ExceptionComercial("OFICINA: " + idOficina + " NO ENCONTRADO");
        }
        String descripcionOficina = tbOficinaRecaudacion.getIdCorrOficinaRecaudacion() + " - " + tbOficinaRecaudacion.getDescripcion();
        if (!tbOficinaRecaudacion.getFlagHabilitado()) {
            throw new ExceptionComercial("OFICINA: " + descripcionOficina + " NO HABILITADA");
        }
        TbCierreDiarioOficinaRecaudacion tbCierreDiarioOficinaRecaudacion = getTbCierreDiarioOficinaRecaudacion(s, idOficina, fechaAutorizada);
        if (tbCierreDiarioOficinaRecaudacion != null) {
            Fecha fechaAuto = new Fecha(fechaAutorizada);
            throw new ExceptionComercial("OFICINA: " + descripcionOficina + " YA HA REALIZADO CIERRE DE CAJA EL DIA " + fechaAuto.getFecha());
        }

        List<TbRecaudacionDiaria> tbRecaudacionDiaria = tbRecaudacionDiariaFacadeLocal.buscarRecaudacionPorOficinaFecha(s, idOficina, fechaAutorizada);
        if (tbRecaudacionDiaria == null) {
            Fecha fechaAuto = new Fecha(fechaAutorizada);
            throw new ExceptionComercial("NO EXISTE RECAUDACI&OacuteN; EL D&Iacute;A" + fechaAuto.getFecha());
        }

        boolean existeCierreDespuesDeFecha = tbCierreDiarioOficinaRecaudacionFacadeLocal.existeCierreDespuesDeFecha(s, idOficina, fechaAutorizada);
        if (existeCierreDespuesDeFecha) {
            Fecha fechaAuto = new Fecha(fechaAutorizada);
            throw new ExceptionComercial("OFICINA: " + descripcionOficina + " YA TIENE CIERRES POSTERIORES AL DIA " + fechaAuto.getFecha());
        }
        TbCierreOficinaAutorizado tbCierreOficinaAutorizado = tbCierreOficinaAutorizadoFacadeLocal.buscarOficinaPendiente(s, idOficina);
        if (tbCierreOficinaAutorizado != null) {
            Fecha fechaAuto = new Fecha(tbCierreOficinaAutorizado.getFechaAutorizada());
            throw new ExceptionComercial("OFICINA: " + descripcionOficina + " TIENE UN CIERRE AUTORIZADO PENDIENTE PARA EL DIA " + fechaAuto.getFecha());
        }
        Calendar cnow = Calendar.getInstance();
        cnow.add(Calendar.DATE, -1);
        if (cnow.getTime().before(fechaAutorizada)) {
            cnow.add(Calendar.DATE, 1);
            Fecha fechaAuto = new Fecha(cnow.getTime());
            throw new ExceptionComercial("FECHA AUTORIZADA DEBE SER ANTERIOR A " + fechaAuto.getFecha());
        }
    }

    private TbCierreOficinaAutorizado generarTbCierreOficinaAutorizado(long idOficina, Date fechaAutorizada) {
        TbCierreOficinaAutorizado tbCierreOficinaAutorizado = new TbCierreOficinaAutorizado();
        Date now = Calendar.getInstance().getTime();
        String dniUsuario = servicioUsuario.getDniUsuario();
        tbCierreOficinaAutorizado.setDniSupervisorAdmin(dniUsuario);
        tbCierreOficinaAutorizado.setFechaAutorizada(fechaAutorizada);
        tbCierreOficinaAutorizado.setFechaAutorizacion(now);
        tbCierreOficinaAutorizado.setDniSupervisorCierre(null);
        tbCierreOficinaAutorizado.setFlagPendiente(true);
        tbCierreOficinaAutorizado.setIdCorrOficinaRecaudacion(idOficina);
        return tbCierreOficinaAutorizado;
    }

    @Override
    public TbCierreCajeroAutorizado registrarAutorizacionCierreCajaRecaudador(String dniRecaudador, Date fechaAutorizada) {
        Session s = null;
        TbCierreCajeroAutorizado tbAutorizacionCierreCaja = null;
        try {
            s = Sesion.getSesionComercial();
            validarTbAutorizacionCierreCaja(s, dniRecaudador, fechaAutorizada);
            tbAutorizacionCierreCaja = generarTbAutorizacionCierreCaja(dniRecaudador, fechaAutorizada);
            tbCierreCajeroAutorizadoFacadeLocal.create(s, tbAutorizacionCierreCaja);
            registrarNotificacionAutorizacionCierreRecaudador(tbAutorizacionCierreCaja);
        } finally {
            Sesion.cerrarSession(s);
        }
        return tbAutorizacionCierreCaja;
    }

    @Override
    public boolean verificarCierreCajero(String dniUsuario, Date fechaCierre) throws Exception {
        TbCierreCajero tbCierreCajero = null;
        Session s = null;
        Boolean cajaCerrada = Boolean.FALSE;
        try {
            s = Sesion.getSesionComercial();
            tbCierreCajero = tbCierreCajeroFacadeLocal.buscarPorRecaudadorFecha(s, dniUsuario, fechaCierre);
            if (tbCierreCajero != null) {
                cajaCerrada = Boolean.TRUE;
            }
        } finally {
            Sesion.cerrarSession(s);
        }
        return cajaCerrada;
    }

    @Override
    public boolean verificarCierreOficina(Long idOficina, Date fechaCierre) throws Exception {
        TbCierreDiarioOficinaRecaudacion tbCierreOficina;
        Session s = null;
        Boolean cajaCerrada = Boolean.FALSE;
        try {
            s = Sesion.getSesionComercial();
            tbCierreOficina = tbCierreDiarioOficinaRecaudacionFacadeLocal.buscarTbCierrePorOficinaFecha(s, idOficina, fechaCierre);
            cajaCerrada = tbCierreOficina != null;
        } finally {
            Sesion.cerrarSession(s);
        }
        return cajaCerrada;
    }

    private void registrarNotificacionAutorizacionCierreRecaudador(TbCierreCajeroAutorizado tbCierreCajeroAutorizado) {
        String dniSupervisor = tbCierreCajeroAutorizado.getDniSupervisor();
        String dniRecaudador = tbCierreCajeroAutorizado.getDniRecaudador();
        Fecha fechaAutorizada = new Fecha(tbCierreCajeroAutorizado.getFechaAutorizada());
        String sformat = "SE LE HA AUTORIZADO EL CIERRE DE CAJA, PARA EL DIA %s";
        String mensaje = String.format(sformat, "" + fechaAutorizada.getFecha());
        try {
//            administrarAlertasDAO.guardarNotificacion(dniSupervisor, dniRecaudador, mensaje);
        } catch (Exception e) {
            verlog.warn(e.getMessage());
        }
    }

    private void validarTbAutorizacionCierreCaja(Session s, String dniRecaudador, Date fechaAutorizada) {
        String dniSupervisor = servicioUsuario.getDniUsuario();
        TbSupervisor tbSupervisor = tbSupervisorFacadeLocal.buscar(s, dniSupervisor);
        if (tbSupervisor != null) {
            TbOficinaRecaudacion tbOficinaRecaudacion = tbSupervisor.getTbOficinaRecaudacion();
            TbCierreOficinaAutorizado tbCierreOficinaAutorizado = tbCierreOficinaAutorizadoFacadeLocal.buscarOficinaPendiente(s, tbOficinaRecaudacion.getIdCorrOficinaRecaudacion());
            String descripcionOficina = tbOficinaRecaudacion.getIdCorrOficinaRecaudacion() + " - " + tbOficinaRecaudacion.getDescripcion();
            if (tbCierreOficinaAutorizado == null) {
                throw new ExceptionComercial("NO EXISTE AUTORIZACION PENDIENTE DE CIERRE DE CAJA PARA LA OFICINA " + descripcionOficina);
            } else {
                Fecha fAutoSuperv = new Fecha(fechaAutorizada);
                Fecha fAutoCierre = new Fecha(tbCierreOficinaAutorizado.getFechaAutorizada());
                verlog.debug(fAutoCierre.getFecha() + "-" + fAutoSuperv.getFecha());
                if (fAutoCierre.getFecha() == null ? fAutoSuperv.getFecha() != null : !fAutoCierre.getFecha().equals(fAutoSuperv.getFecha())) {
                    Fecha f = new Fecha(fechaAutorizada);
                    throw new ExceptionComercial("NO EXISTE AUTORIZACION DE CIERRE DE CAJA PARA LA OFICINA " + descripcionOficina + " PARA EL DIA " + f.getFecha());
                } else {
                }
            }
        }
        TbRecaudador tbRecaudador = tbRecaudadorFacadeLocal.buscar(s, dniRecaudador);
        if (tbRecaudador == null) {
            throw new ExceptionComercial("RECAUDADOR: " + dniRecaudador + " NO ENCONTRADO");
        }
        if (!tbRecaudador.isFlagHabilitado()) {
            throw new ExceptionComercial("RECAUDADOR: " + dniRecaudador + " NO HABILITADO");
        }
        TbCierreCajero tbCierreCajero = tbCierreCajeroFacadeLocal.buscarPorRecaudadorFecha(s, dniRecaudador, fechaAutorizada);
        if (tbCierreCajero != null) {
            Fecha fechaAuto = new Fecha(fechaAutorizada);
            throw new ExceptionComercial("RECAUDADOR: " + dniRecaudador + " YA HA REALIZADO CIERRE DE CAJA EL DIA " + fechaAuto.getFecha());
        }
        TbCierreCajeroAutorizado tbCierreCajeroAutorizado = tbCierreCajeroAutorizadoFacadeLocal.buscarRecaudadorPendiente(s, dniRecaudador);
        if (tbCierreCajeroAutorizado != null) {
            Fecha fechaAuto = new Fecha(tbCierreCajeroAutorizado.getFechaAutorizada());
            throw new ExceptionComercial("RECAUDADOR: " + dniRecaudador + " TIENE UN CIERRE AUTORIZADO PENDIENTE PARA EL DIA " + fechaAuto.getFecha());
        }
        Calendar cnow = Calendar.getInstance();
        cnow.add(Calendar.DATE, -1);
        if (cnow.getTime().before(fechaAutorizada)) {
            cnow.add(Calendar.DATE, 1);
            Fecha fechaAuto = new Fecha(cnow.getTime());
            throw new ExceptionComercial("FECHA AUTORIZADA DEBE SER ANTERIOR A " + fechaAuto.getFecha());
        }
    }

    private TbCierreCajeroAutorizado generarTbAutorizacionCierreCaja(String dniRecaudador, Date fechaAutorizada) {
        TbCierreCajeroAutorizado tbCierreCajeroAutorizado = new TbCierreCajeroAutorizado();
        Date now = Calendar.getInstance().getTime();
        String dniUsuario = servicioUsuario.getDniUsuario();
        tbCierreCajeroAutorizado.setDniRecaudador(dniRecaudador);
        tbCierreCajeroAutorizado.setFechaAutorizada(fechaAutorizada);
        tbCierreCajeroAutorizado.setFechaAutorizacion(now);
        tbCierreCajeroAutorizado.setDniSupervisor(dniUsuario);
        tbCierreCajeroAutorizado.setFlagPendiente(true);
        return tbCierreCajeroAutorizado;
    }

    private void validarCierreCajaRecaudador(Session s, TbRecaudador tbRecaudador, String dniRecaudador) throws RuntimeException {
        if (tbRecaudador == null) {
            throw new ExceptionComercial("EL USUARIO: " + dniRecaudador + " NO SE ENCUENTRA REGISTRADO COMO RECAUDADOR");
        }
        if (!tbRecaudador.isFlagHabilitado()) {
            throw new ExceptionComercial("EL RECAUDADOR: " + dniRecaudador + " NO SE ENCUENTRA HABILITADO");
        }
        Date now = Calendar.getInstance().getTime();
        //
        String miFechaActual = new Fecha(now).getFecha();
        TbOficinaRecaudacion tbOficinaRecaudacion = tbRecaudador.getTbOficinaRecaudacion();
        TbRecaudacionDiaria tbRecaudacionDiaria_Ultima_Oficina = tbRecaudacionDiariaFacadeLocal.buscarUltimaRecaudacionOficinaADia(s, tbOficinaRecaudacion.getIdCorrOficinaRecaudacion(), now);
        if (tbRecaudacionDiaria_Ultima_Oficina != null) {
            Date fechaUltimaRecaudacion_Oficina = tbRecaudacionDiaria_Ultima_Oficina.getFecha();
            String ultimaFechaRecaudacion = new Fecha(fechaUltimaRecaudacion_Oficina).getFecha();
            if (tbRecaudacionDiaria_Ultima_Oficina != null) {
                if (tbRecaudacionDiaria_Ultima_Oficina.getDniRecaudador() != dniRecaudador) {
                    boolean cajeroCerrado = administrarPagosLocal.isCajeroCerradoFecha(s, tbRecaudacionDiaria_Ultima_Oficina.getDniRecaudador(), fechaUltimaRecaudacion_Oficina);
                    if (!cajeroCerrado) {
                        boolean isOficinaCerrada = administrarPagosLocal.isOficinaCerrada(s, (int) tbRecaudacionDiaria_Ultima_Oficina.getIdCorrOficinaRecaudacion(), fechaUltimaRecaudacion_Oficina);
                        if (isOficinaCerrada) {
//                    return "true"; // ha cerrado cajero  y cerrado oficina
                        } else {
                            if (!miFechaActual.equals(ultimaFechaRecaudacion)) {
                                TbCierreCajeroAutorizado tbCierreCajeroAutorizado = tbCierreCajeroAutorizadoFacadeLocal.buscarRecaudadorPendiente(s, dniRecaudador);
                                if (tbCierreCajeroAutorizado != null) {
                                    //tiene cierre autorizado
                                } else {
                                    Long tmpIdOfi = tbOficinaRecaudacion.getIdCorrOficinaRecaudacion();
                                    String tmpDesOfi = tbOficinaRecaudacion.getDescripcion();
                                    throw new ExceptionComercial("NO SE HA REALIZADO EL CIERRE DE LA OFICINA " + tmpIdOfi + " - " + tmpDesOfi + " EL DIA " + ultimaFechaRecaudacion);
                                }
                            }
                        }
                    } else {
                        /*True*/ }
                } else {
                    /*se analizará en la recaudacion diaria del recaudador*/

                }
            } else {
                /* return "true"; */

            }
        } else {/*LA OFICINA NUNCA HA TENIDO RECAUDACION // return "true";*/

        }

        TbRecaudacionDiaria tbRecaudacionDiaria_Ultima_Recaudador = tbRecaudacionDiariaFacadeLocal.buscarUltimaRecaudacionRecaudadorADia(s, dniRecaudador, now);
        if (tbRecaudacionDiaria_Ultima_Recaudador != null) {
            //TbCierreCajero tbCierreCajero = tbRecaudacionDiaria_Ultima_Recaudador.getTbCierreCajero();
            Date diaUltimaRecaudacion = tbRecaudacionDiaria_Ultima_Recaudador.getFecha();
            boolean cajeroCerrado = administrarPagosLocal.isCajeroCerradoFecha(s, tbRecaudacionDiaria_Ultima_Recaudador.getDniRecaudador(), diaUltimaRecaudacion);
            String fechaUltimaRecaudacion = new Fecha(diaUltimaRecaudacion).getFecha();
            String fechaActual = new Fecha(now).getFecha();
            if (!cajeroCerrado) {
                if (!fechaUltimaRecaudacion.equals(fechaActual)) {
                    TbCierreCajeroAutorizado tbCierreCajeroAutorizado = tbCierreCajeroAutorizadoFacadeLocal.buscarRecaudadorPendiente(s, dniRecaudador);
                    if (tbCierreCajeroAutorizado == null) {
                        throw new ExceptionComercial("EL RECAUDADOR: " + dniRecaudador + " NO HA REALIZADO CIERRE DE CAJA EL DIA " + fechaUltimaRecaudacion + ", SOLICITE UNA AUTORIZACION");
                    } else {
                        Fecha fechaAutorizada = new Fecha(tbCierreCajeroAutorizado.getFechaAutorizada());
                        if (fechaUltimaRecaudacion.equals(fechaAutorizada.getFecha())) {
                            verlog.debug(fechaUltimaRecaudacion + " - " + fechaAutorizada.getFecha());
                        } else {
                            throw new ExceptionComercial("EL RECAUDADOR:  " + dniRecaudador + ", TIENE UNA AUTORIZACION PARA UNA FECHA DIFERENTE A " + fechaUltimaRecaudacion);
                        }
                    }
                }

            } else {
                String mensaje = "YA CERRÓ CAJA DEL DÍA " + fechaUltimaRecaudacion + ", ";
                boolean isOficinaCerrada = administrarPagosLocal.isOficinaCerrada(s, tbRecaudador.getTbOficinaRecaudacion().getIdCorrOficinaRecaudacion().intValue(), diaUltimaRecaudacion);
                if (isOficinaCerrada) {
//                    return "true"; // ha cerrado cajero  y cerrado oficina
                } else {
                    Long tmpIdOfi = tbOficinaRecaudacion.getIdCorrOficinaRecaudacion();
                    String tmpDesOfi = tbOficinaRecaudacion.getDescripcion();
                    throw new ExceptionComercial(mensaje + "PERO NO SE HA REALIZADO EL CIERRE DE LA OFICINA " + tmpIdOfi + " - " + tmpDesOfi + " EL DIA " + fechaUltimaRecaudacion);
                }
            }
        } else {
            //recaudador no tuvo recaudacion
        }
    }

    private void validarCierreCajaSupervisor(Session s, TbSupervisor tbSupervisor, String dniUsuario, Fecha now) throws RuntimeException {
        if (tbSupervisor == null) {
            throw new ExceptionComercial("EL USUARIO: " + dniUsuario + " NO SE ENCUENTRA REGISTRADO COMO SUPERVISOR");
        }
        if (!tbSupervisor.getFlagHabilitado()) {
            throw new ExceptionComercial("EL SUPERVISOR: " + dniUsuario + " NO SE ENCUENTRA HABILITADO");
        }
        TbOficinaRecaudacion tbOficinaRecaudacion = tbSupervisor.getTbOficinaRecaudacion();
        Long idOficina = tbOficinaRecaudacion.getIdCorrOficinaRecaudacion();
        String descripcion = tbOficinaRecaudacion.getDescripcion();
        String descripcionOficina = idOficina + " - " + descripcion;
        TbRecaudacionDiaria tbRecaudacionDiaria = tbRecaudacionDiariaFacadeLocal.buscarUltimaRecaudacionOficinaADia(s, idOficina, now.getDate());
        if (tbRecaudacionDiaria != null) {
            //TbCierreCajero tbCierreCajero = tbRecaudacionDiaria.getTbCierreCajero();
            TbRecaudador tbRecaudador = (TbRecaudador) s.getNamedQuery("TbRecaudador.findByDniRecaudador")
                    .setString("dniRecaudador", tbRecaudacionDiaria.getDniRecaudador()).uniqueResult();
            Date diaUltimaRecaudacion = tbRecaudacionDiaria.getFecha();
            Fecha fechaUltimaRecaudacion = new Fecha(diaUltimaRecaudacion);
            Boolean isRecaudadorElectronico = tbRecaudador.getFlagRecaudadorElectronico();
            if (!isRecaudadorElectronico) {
                boolean cajeroCerrado = administrarPagosLocal.isCajeroCerradoFecha(s, tbRecaudacionDiaria.getDniRecaudador(), diaUltimaRecaudacion);
                if (!cajeroCerrado) {
                    TbCierreOficinaAutorizado tbCierreOficinaAutorizado = tbCierreOficinaAutorizadoFacadeLocal.buscarOficinaPendiente(s, idOficina);

                    if (tbCierreOficinaAutorizado == null) {
                        throw new ExceptionComercial("LA OFICINA: " + descripcionOficina + ", NO HA REALIZADO CIERRE DE OFICINA EL DIA " + fechaUltimaRecaudacion.getFecha() + ", SOLICITE UNA AUTORIZACION");
                    } else {
                        Fecha fechaAutorizada = new Fecha(tbCierreOficinaAutorizado.getFechaAutorizada());
                        if (fechaUltimaRecaudacion.getFecha().equals(fechaAutorizada.getFecha())) {
                            verlog.debug(fechaUltimaRecaudacion + " - " + fechaAutorizada.getFecha());
                        } else {
                            throw new ExceptionComercial("LA OFICINA: " + descripcionOficina + ", TIENE UNA AUTORIZACION PARA UNA FECHA DIFERENTE A " + fechaUltimaRecaudacion.getFecha());
                        }
                    }
                }
            }
        }
    }

    private void validarCierreCaja(TbCierreCajero tbCierreCajero) throws ExceptionComercial {
        if (tbCierreCajero != null) {
            String dia = (new Fecha(tbCierreCajero.getFecha())).getFecha();
            Fecha fecha = new Fecha(tbCierreCajero.getHora());
            String hora = fecha.getHora() + ":" + fecha.getMinuto() + ":" + fecha.getSegundo() + ":" + fecha.getMilisegundo();

            throw new ExceptionComercial("EL RECAUDADOR: " + tbCierreCajero.getDniRecaudador() + ", YA HA CERRADO CAJA EL DIA: " + dia + ", A LAS " + hora);
        }
    }

    private void validarCierreCajaOficina(TbCierreDiarioOficinaRecaudacion tbCierreDiarioOficinaRecaudacion) throws ExceptionComercial {
        if (tbCierreDiarioOficinaRecaudacion != null) {
            String dia = (new Fecha(tbCierreDiarioOficinaRecaudacion.getFecha())).getFecha();
            Fecha fecha = new Fecha(tbCierreDiarioOficinaRecaudacion.getHora());
            String hora = fecha.getHora() + ":" + fecha.getMinuto() + ":" + fecha.getSegundo() + ":" + fecha.getMilisegundo();
            throw new ExceptionComercial("EL SUPERVISOR: " + tbCierreDiarioOficinaRecaudacion.getDniUsuario() + ", YA HA CERRADO CAJA DE OFICINA EL DIA: " + dia + ", A LAS " + hora);
        }
    }

    private void llenarListasConFiltroCierreCajaDiarioPorRecaudador(List<TbRecaudacionDiaria> listaRecaudacionDiarias, List<TbRecaudacionDiaria> listaRD_NOTA, List<TbRecaudacionDiaria> listaRD_RECIBOFACTURACION, List<TbRecaudacionDiaria> listaRD_RECIBOCOLATERAL_B, List<TbRecaudacionDiaria> listaRD_RECIBOCOLATERAL_F, List<TbRecaudacionDiaria> listaRD_RECIBOSANEADO, List<TbRecaudacionDiaria> listaRD_NOTASCOBRANZA, List<TbRecaudacionDiaria> listaRD_COMPROBELECTR) {
        for (TbRecaudacionDiaria tbRecaudacionDiaria : listaRecaudacionDiarias) {
            int idTipo = tbRecaudacionDiaria.getIdTipoDocumentoPagado();
            Parametro documentoPagado = Parametro.getTipoDocumentoPagado(String.valueOf(idTipo));
            switch (documentoPagado) {
                case IdTipoDocumentoPago_NOTA:
                    if (!tbRecaudacionDiaria.isFlagSaneamiento()) {
                        listaRD_NOTA.add(tbRecaudacionDiaria);
                    }//
                    else {
                        listaRD_RECIBOSANEADO.add(tbRecaudacionDiaria);
                    }
                    break;
                case IdTipoDocumentoPago_RC:
                    int idTipoComprobante = tbRecaudacionDiaria.getIdTipoComprobante();
                    if (Parametro.IdTipoComprobante_BOLETA.compare(String.valueOf(idTipoComprobante))) {
                        if (!tbRecaudacionDiaria.isFlagSaneamiento()) {
                            listaRD_RECIBOCOLATERAL_B.add(tbRecaudacionDiaria);
                        }
                    }
                    if (Parametro.IdTipoComprobante_FACTURA.compare(String.valueOf(idTipoComprobante))) {
                        if (!tbRecaudacionDiaria.isFlagSaneamiento()) {
                            listaRD_RECIBOCOLATERAL_F.add(tbRecaudacionDiaria);
                        }
                    }
                    break;
                case IdTipoDocumentoPago_RF:
                    if (!tbRecaudacionDiaria.isFlagSaneamiento()) {
                        listaRD_RECIBOFACTURACION.add(tbRecaudacionDiaria);
                    } else {
                        listaRD_RECIBOSANEADO.add(tbRecaudacionDiaria);
                    }
                    break;
                case IdTipoDocumentoPago_NOTA_COBRANZA:
                    verlog.debug("Nota cobranza");
                    if (!tbRecaudacionDiaria.isFlagSaneamiento()) {
                        listaRD_NOTASCOBRANZA.add(tbRecaudacionDiaria);
                    }//
                    else {
                        listaRD_RECIBOSANEADO.add(tbRecaudacionDiaria);
                    }
                    break;
                case IdTipoDocumentoPago_COMPROBANTE_ELECTRONICO:
                    verlog.info("Comprobante Electrónico");
                    if (!tbRecaudacionDiaria.isFlagSaneamiento()) {
                        listaRD_COMPROBELECTR.add(tbRecaudacionDiaria);
                    }//
                    else {
                        listaRD_RECIBOSANEADO.add(tbRecaudacionDiaria);
                    }
                    break;
            }
        }
    }

    private void llenarListasConFiltroCierreCajaDiarioPorOficina(List<TbRecaudacionDiaria> listaRecaudacionDiarias, List<TbRecaudacionDiaria> listaRD_NOTA, List<TbRecaudacionDiaria> listaRD_RECIBOFACTURACION, List<TbRecaudacionDiaria> listaRD_RECIBOCOLATERAL_B, List<TbRecaudacionDiaria> listaRD_RECIBOCOLATERAL_F, List<TbRecaudacionDiaria> listaRD_RECIBOSANEADO, List<TbRecaudacionDiaria> listaRD_NOTASCOBRANZA, List<TbRecaudacionDiaria> listaRD_COMPROBELECTR) {
        for (TbRecaudacionDiaria tbRecaudacionDiaria : listaRecaudacionDiarias) {
            int idTipo = tbRecaudacionDiaria.getIdTipoDocumentoPagado();
            Parametro documentoPagado = Parametro.getTipoDocumentoPagado(String.valueOf(idTipo));
            switch (documentoPagado) {
                case IdTipoDocumentoPago_NOTA:
                    if (!tbRecaudacionDiaria.isFlagSaneamiento()) {
                        listaRD_NOTA.add(tbRecaudacionDiaria);
                    }//falta add nota saneada
                    else {
                        listaRD_RECIBOSANEADO.add(tbRecaudacionDiaria);
                    }
                    break;
                case IdTipoDocumentoPago_RC:
                    int idTipoComprobante = tbRecaudacionDiaria.getIdTipoComprobante();
                    if (Parametro.IdTipoComprobante_BOLETA.compare(String.valueOf(idTipoComprobante))) {
                        if (!tbRecaudacionDiaria.isFlagSaneamiento()) {
                            listaRD_RECIBOCOLATERAL_B.add(tbRecaudacionDiaria);
                        }
                    }
                    if (Parametro.IdTipoComprobante_FACTURA.compare(String.valueOf(idTipoComprobante))) {
                        if (!tbRecaudacionDiaria.isFlagSaneamiento()) {
                            listaRD_RECIBOCOLATERAL_F.add(tbRecaudacionDiaria);
                        }
                    }
                    break;
                case IdTipoDocumentoPago_RF:
                    if (!tbRecaudacionDiaria.isFlagSaneamiento()) {
                        listaRD_RECIBOFACTURACION.add(tbRecaudacionDiaria);
                    } else {
                        listaRD_RECIBOSANEADO.add(tbRecaudacionDiaria);
                    }
                    break;
                case IdTipoDocumentoPago_NOTA_COBRANZA:
                    if (!tbRecaudacionDiaria.isFlagSaneamiento()) {
                        listaRD_NOTASCOBRANZA.add(tbRecaudacionDiaria);
                    } else {
                        listaRD_RECIBOSANEADO.add(tbRecaudacionDiaria);
                    }
                    break;
                case IdTipoDocumentoPago_COMPROBANTE_ELECTRONICO:
                    if (!tbRecaudacionDiaria.isFlagSaneamiento()) {
                        listaRD_COMPROBELECTR.add(tbRecaudacionDiaria);
                    } else {
                        listaRD_RECIBOSANEADO.add(tbRecaudacionDiaria);
                    }
                    break;
            }
        }
    }

    private BigDecimal getMontoRecaudadoCierreCajaDiarioPorRecaudadorTodos(List<TbRecaudacionDiaria> lista) {
        BigDecimal monto = new BigDecimal(BigInteger.ZERO);
        for (TbRecaudacionDiaria tbRecaudacionDiaria : lista) {
            BigDecimal montoRecaudado = tbRecaudacionDiaria.getMontoRecaudado();
            monto = monto.add(montoRecaudado);
        }
        return monto;
    }

    private BigDecimal getMontoRecaudadoCierreCajaDiarioPorRecaudador(List<TbRecaudacionDiaria> lista, boolean saneados) {
        BigDecimal monto = new BigDecimal(BigInteger.ZERO);
        for (TbRecaudacionDiaria tbRecaudacionDiaria : lista) {
            BigDecimal montoRecaudado = tbRecaudacionDiaria.getMontoRecaudado();
            if (saneados) {
                if (tbRecaudacionDiaria.isFlagSaneamiento()) {
                    monto = monto.add(montoRecaudado);
                }
            } else {
                if (!tbRecaudacionDiaria.isFlagSaneamiento()) {
                    monto = monto.add(montoRecaudado);
                }
            }

            verlog.debug(monto.toString());
        }
        return monto;
    }

    private BigDecimal getMontoRecaudadoCierreCajaDiarioPorOficina(List<TbRecaudacionDiaria> lista, boolean saneados) {
        BigDecimal monto = new BigDecimal(BigInteger.ZERO);
        for (TbRecaudacionDiaria tbRecaudacionDiaria : lista) {
            BigDecimal montoRecaudado = tbRecaudacionDiaria.getMontoRecaudado();
            verlog.debug(montoRecaudado.toString());
            if (saneados) {
                if (tbRecaudacionDiaria.isFlagSaneamiento()) {
                    monto = monto.add(montoRecaudado);
                }
            } else {
                if (!tbRecaudacionDiaria.isFlagSaneamiento()) {
                    monto = monto.add(montoRecaudado);
                }
            }
            verlog.debug(monto.toString());
        }
        return monto;
    }

    private BigDecimal getMontoRecaudadoCierreCajaDiarioPorOficinaTodos(List<TbRecaudacionDiaria> lista) {
        BigDecimal monto = new BigDecimal(BigInteger.ZERO);
        for (TbRecaudacionDiaria tbRecaudacionDiaria : lista) {
            BigDecimal montoRecaudado = tbRecaudacionDiaria.getMontoRecaudado();
            monto = monto.add(montoRecaudado);
            verlog.debug(monto.toString());
        }
        return monto;
    }

    private CierreCajaDiario generarObjetoCierreCajaDiarioPorRecaudador(List<TbRecaudacionDiaria> listaRecaudacionDiarias) {
        List<TbRecaudacionDiaria> listaRD_NOTA = new ArrayList<TbRecaudacionDiaria>(1);
        List<TbRecaudacionDiaria> listaRD_RECIBOFACTURACION = new ArrayList<TbRecaudacionDiaria>(1);
        List<TbRecaudacionDiaria> listaRD_RECIBOCOLATERAL_B = new ArrayList<TbRecaudacionDiaria>(1);
        List<TbRecaudacionDiaria> listaRD_RECIBOCOLATERAL_F = new ArrayList<TbRecaudacionDiaria>(1);
        List<TbRecaudacionDiaria> listaRD_RECIBOSANEADO = new ArrayList<TbRecaudacionDiaria>(1);
        List<TbRecaudacionDiaria> listaRD_NOTASCOBRANZA = new ArrayList<TbRecaudacionDiaria>(1);
        List<TbRecaudacionDiaria> listaRD_COMPROBELECTR = new ArrayList<TbRecaudacionDiaria>(1);
        llenarListasConFiltroCierreCajaDiarioPorRecaudador(listaRecaudacionDiarias, listaRD_NOTA, listaRD_RECIBOFACTURACION, listaRD_RECIBOCOLATERAL_B, listaRD_RECIBOCOLATERAL_F, listaRD_RECIBOSANEADO, listaRD_NOTASCOBRANZA, listaRD_COMPROBELECTR);
        verlog.debug(listaRD_NOTA.toString());
        verlog.debug(listaRD_RECIBOFACTURACION.toString());
        verlog.debug(listaRD_RECIBOCOLATERAL_B.toString());
        verlog.debug(listaRD_RECIBOCOLATERAL_F.toString());
        verlog.debug(listaRD_RECIBOSANEADO.toString());
        verlog.debug("Not. Cobranza " + listaRD_NOTASCOBRANZA.toString());
        int cantidadRD_Nota = listaRD_NOTA.size();
        int cantidadRD_RECIBOFACTURACION = listaRD_RECIBOFACTURACION.size();
        int cantidadRD_RECIBOCOLATERAL_B = listaRD_RECIBOCOLATERAL_B.size();
        int cantidadRD_RECIBOCOLATERAL_F = listaRD_RECIBOCOLATERAL_F.size();
        int cantidadRD_RECIBOSANEADO = listaRD_RECIBOSANEADO.size();
        int cantidadRD_NOTASCOBRANZA = listaRD_NOTASCOBRANZA.size();
        int cantidadRD_COMPROBELECTR = listaRD_COMPROBELECTR.size();

        BigDecimal montoRecaudado_NOTA = getMontoRecaudadoCierreCajaDiarioPorRecaudador(listaRD_NOTA, false).setScale(2, RoundingMode.HALF_EVEN);
        BigDecimal montoRecaudado_RECIBOFACTURACION = getMontoRecaudadoCierreCajaDiarioPorRecaudador(listaRD_RECIBOFACTURACION, false).setScale(2, RoundingMode.HALF_EVEN);
        BigDecimal montoRecaudado_RECIBOCOLATERAL_B = getMontoRecaudadoCierreCajaDiarioPorRecaudador(listaRD_RECIBOCOLATERAL_B, false).setScale(2, RoundingMode.HALF_EVEN);
        BigDecimal montoRecaudado_RECIBOCOLATERAL_F = getMontoRecaudadoCierreCajaDiarioPorRecaudador(listaRD_RECIBOCOLATERAL_F, false).setScale(2, RoundingMode.HALF_EVEN);
        BigDecimal montoRecaudado_RECIBOSANEADO = getMontoRecaudadoCierreCajaDiarioPorRecaudador(listaRD_RECIBOSANEADO, true).setScale(2, RoundingMode.HALF_EVEN);
        BigDecimal montoRecaudado_RECIBOCOLATERAL = new BigDecimal(montoRecaudado_RECIBOCOLATERAL_B.doubleValue() + montoRecaudado_RECIBOCOLATERAL_F.doubleValue()).setScale(2, RoundingMode.HALF_EVEN);
        BigDecimal montoRecaudado_NOTASCOBRANZA = getMontoRecaudadoCierreCajaDiarioPorRecaudador(listaRD_NOTASCOBRANZA, false).setScale(2, RoundingMode.HALF_EVEN);
        BigDecimal montoRecaudado_COMPROBELECTR = getMontoRecaudadoCierreCajaDiarioPorRecaudador(listaRD_COMPROBELECTR, false).setScale(2, RoundingMode.HALF_EVEN);
        BigDecimal montoTotal = getMontoRecaudadoCierreCajaDiarioPorRecaudadorTodos(listaRecaudacionDiarias);

        CierreCajaDiario cierreCajaDiario = new CierreCajaDiario();
        cierreCajaDiario.setCantRecibosColateralB(cantidadRD_RECIBOCOLATERAL_B);
        cierreCajaDiario.setCantRecibosColateralF(cantidadRD_RECIBOCOLATERAL_F);
        cierreCajaDiario.setCantRecibosPensiones(cantidadRD_RECIBOFACTURACION);
        cierreCajaDiario.setCantRecibosNotas(cantidadRD_Nota);
        cierreCajaDiario.setCantRecibosSaneados(cantidadRD_RECIBOSANEADO);
        cierreCajaDiario.setCantNotasCobranza(cantidadRD_NOTASCOBRANZA);
        cierreCajaDiario.setCantComprobantesElectronicos(cantidadRD_COMPROBELECTR);
        cierreCajaDiario.setMontoRecibosColateralB(montoRecaudado_RECIBOCOLATERAL_B);
        cierreCajaDiario.setMontoRecibosColateralF(montoRecaudado_RECIBOCOLATERAL_F);
        cierreCajaDiario.setMontoRecibosNotas(montoRecaudado_NOTA);
        cierreCajaDiario.setMontoRecibosSaneados(montoRecaudado_RECIBOSANEADO);
        cierreCajaDiario.setMontoRecibosPensiones(montoRecaudado_RECIBOFACTURACION);
        cierreCajaDiario.setMontoNotasCobranza(montoRecaudado_NOTASCOBRANZA);
        cierreCajaDiario.setMontoComprobantesElectronicos(montoRecaudado_COMPROBELECTR);
        cierreCajaDiario.setSubTotalRecibosColateral(montoRecaudado_RECIBOCOLATERAL);
        cierreCajaDiario.setSubTotalRecibosNotas(montoRecaudado_NOTA);
        cierreCajaDiario.setSubTotalRecibosPensiones(montoRecaudado_RECIBOFACTURACION);
        cierreCajaDiario.setSubTotalRecibosSaneados(montoRecaudado_RECIBOSANEADO);
        cierreCajaDiario.setSubTotalNotasCobranza(montoRecaudado_NOTASCOBRANZA);
        cierreCajaDiario.setSubTotalComprobantesElectronicos(montoRecaudado_COMPROBELECTR);
        cierreCajaDiario.setTotalRecaudacion(montoTotal);
        return cierreCajaDiario;
    }

    private CierreCajaDiario generarObjetoCierreCajaDiarioPorOficina(List<TbRecaudacionDiaria> listaRecaudacionDiarias) {
        List<TbRecaudacionDiaria> listaRD_NOTA = new ArrayList<TbRecaudacionDiaria>(1);
        List<TbRecaudacionDiaria> listaRD_RECIBOFACTURACION = new ArrayList<TbRecaudacionDiaria>(1);
        List<TbRecaudacionDiaria> listaRD_RECIBOCOLATERAL_B = new ArrayList<TbRecaudacionDiaria>(1);
        List<TbRecaudacionDiaria> listaRD_RECIBOCOLATERAL_F = new ArrayList<TbRecaudacionDiaria>(1);
        List<TbRecaudacionDiaria> listaRD_RECIBOSANEADO = new ArrayList<TbRecaudacionDiaria>(1);
        List<TbRecaudacionDiaria> listaRD_NOTASCOBRANZA = new ArrayList<TbRecaudacionDiaria>(1);
        List<TbRecaudacionDiaria> listaRD_COMPROBELECTR = new ArrayList<TbRecaudacionDiaria>(1);
        llenarListasConFiltroCierreCajaDiarioPorOficina(listaRecaudacionDiarias, listaRD_NOTA, listaRD_RECIBOFACTURACION, listaRD_RECIBOCOLATERAL_B, listaRD_RECIBOCOLATERAL_F, listaRD_RECIBOSANEADO, listaRD_NOTASCOBRANZA, listaRD_COMPROBELECTR);
        int cantidadRD_Nota = listaRD_NOTA.size();
        int cantidadRD_RECIBOFACTURACION = listaRD_RECIBOFACTURACION.size();
        int cantidadRD_RECIBOCOLATERAL_B = listaRD_RECIBOCOLATERAL_B.size();
        int cantidadRD_RECIBOCOLATERAL_F = listaRD_RECIBOCOLATERAL_F.size();
        int cantidadRD_RECIBOSANEADO = listaRD_RECIBOSANEADO.size();
        int cantidadRD_NOTASCOBRANZA = listaRD_NOTASCOBRANZA.size();
        int cantidadRD_COMPROBELECTR = listaRD_COMPROBELECTR.size();
        BigDecimal montoRecaudado_NOTA = getMontoRecaudadoCierreCajaDiarioPorOficina(listaRD_NOTA, false).setScale(2, RoundingMode.HALF_EVEN);
        BigDecimal montoRecaudado_RECIBOFACTURACION = getMontoRecaudadoCierreCajaDiarioPorOficina(listaRD_RECIBOFACTURACION, false).setScale(2, RoundingMode.HALF_EVEN);
        BigDecimal montoRecaudado_RECIBOSANEADO = getMontoRecaudadoCierreCajaDiarioPorOficina(listaRD_RECIBOSANEADO, true).setScale(2, RoundingMode.HALF_EVEN);
        BigDecimal montoRecaudado_RECIBOCOLATERAL_B = getMontoRecaudadoCierreCajaDiarioPorOficina(listaRD_RECIBOCOLATERAL_B, false).setScale(2, RoundingMode.HALF_EVEN);
        BigDecimal montoRecaudado_RECIBOCOLATERAL_F = getMontoRecaudadoCierreCajaDiarioPorOficina(listaRD_RECIBOCOLATERAL_F, false).setScale(2, RoundingMode.HALF_EVEN);
        BigDecimal montoRecaudado_RECIBOCOLATERAL = new BigDecimal(montoRecaudado_RECIBOCOLATERAL_B.doubleValue() + montoRecaudado_RECIBOCOLATERAL_F.doubleValue()).setScale(2, RoundingMode.HALF_EVEN);
        BigDecimal montoRecaudado_NOTASCOBRANZA = getMontoRecaudadoCierreCajaDiarioPorOficina(listaRD_NOTASCOBRANZA, false).setScale(2, RoundingMode.HALF_EVEN);
        BigDecimal montoRecaudado_COMPROBELECTR = getMontoRecaudadoCierreCajaDiarioPorOficina(listaRD_COMPROBELECTR, false).setScale(2, RoundingMode.HALF_EVEN);
        BigDecimal montoTotal = getMontoRecaudadoCierreCajaDiarioPorOficinaTodos(listaRecaudacionDiarias);

        CierreCajaDiario cierreCajaDiario = new CierreCajaDiario();
        cierreCajaDiario.setCantRecibosColateralB(cantidadRD_RECIBOCOLATERAL_B);
        cierreCajaDiario.setCantRecibosColateralF(cantidadRD_RECIBOCOLATERAL_F);
        cierreCajaDiario.setCantRecibosPensiones(cantidadRD_RECIBOFACTURACION);
        cierreCajaDiario.setCantRecibosNotas(cantidadRD_Nota);
        cierreCajaDiario.setCantRecibosSaneados(cantidadRD_RECIBOSANEADO);
        cierreCajaDiario.setCantNotasCobranza(cantidadRD_NOTASCOBRANZA);
        cierreCajaDiario.setCantComprobantesElectronicos(cantidadRD_COMPROBELECTR);
        cierreCajaDiario.setMontoRecibosColateralB(montoRecaudado_RECIBOCOLATERAL_B);
        cierreCajaDiario.setMontoRecibosColateralF(montoRecaudado_RECIBOCOLATERAL_F);
        cierreCajaDiario.setMontoRecibosNotas(montoRecaudado_NOTA);
        cierreCajaDiario.setMontoRecibosPensiones(montoRecaudado_RECIBOFACTURACION);
        cierreCajaDiario.setMontoRecibosSaneados(montoRecaudado_RECIBOSANEADO);
        cierreCajaDiario.setMontoNotasCobranza(montoRecaudado_NOTASCOBRANZA);
        cierreCajaDiario.setMontoComprobantesElectronicos(montoRecaudado_COMPROBELECTR);
        cierreCajaDiario.setSubTotalRecibosColateral(montoRecaudado_RECIBOCOLATERAL);
        cierreCajaDiario.setSubTotalRecibosNotas(montoRecaudado_NOTA);
        cierreCajaDiario.setSubTotalRecibosPensiones(montoRecaudado_RECIBOFACTURACION);
        cierreCajaDiario.setSubTotalRecibosSaneados(montoRecaudado_RECIBOSANEADO);
        cierreCajaDiario.setSubTotalNotasCobranza(montoRecaudado_NOTASCOBRANZA);
        cierreCajaDiario.setSubTotalComprobantesElectronicos(montoRecaudado_COMPROBELECTR);
        cierreCajaDiario.setTotalRecaudacion(montoTotal);
        return cierreCajaDiario;
    }

//    private CierreCajaDiario generarObjetoCierreCajaDiarioPorOficina(List<TbCierreCajero> listaCierreCajero) {
//        verlog.debug(listaCierreCajero);
//        int cantidadRD_Nota = 0;
//        int cantidadRD_RECIBOFACTURACION = 0;
//        int cantidadRD_RECIBOCOLATERAL_B = 0;
//        int cantidadRD_RECIBOCOLATERAL_F = 0;
//        BigDecimal montoRecaudado_NOTA = BigDecimal.ZERO.setScale(2, RoundingMode.HALF_EVEN);
//        BigDecimal montoRecaudado_RECIBOFACTURACION = BigDecimal.ZERO.setScale(2, RoundingMode.HALF_EVEN);
//        BigDecimal montoRecaudado_RECIBOCOLATERAL_B = BigDecimal.ZERO.setScale(2, RoundingMode.HALF_EVEN);
//        BigDecimal montoRecaudado_RECIBOCOLATERAL_F = BigDecimal.ZERO.setScale(2, RoundingMode.HALF_EVEN);
//        BigDecimal montoRecaudado_RECIBOCOLATERAL = BigDecimal.ZERO.setScale(2, RoundingMode.HALF_EVEN);
//        BigDecimal montoTotal = BigDecimal.ZERO.setScale(2, RoundingMode.HALF_EVEN);
//
//        for (TbCierreCajero tbCierreCajero : listaCierreCajero) {
//            cantidadRD_Nota += tbCierreCajero.getNumeroNotas();
//            cantidadRD_RECIBOFACTURACION += tbCierreCajero.getNumeroRecibosFacturacion();
//            cantidadRD_RECIBOCOLATERAL_B += tbCierreCajero.getNumeroRecibosColateralesBoletas();
//            cantidadRD_RECIBOCOLATERAL_F += tbCierreCajero.getNumeroRecibosColateralesFacturas();
//            montoRecaudado_NOTA = montoRecaudado_NOTA.add(tbCierreCajero.getMontoNotas());
//            montoRecaudado_RECIBOFACTURACION = montoRecaudado_RECIBOFACTURACION.add(tbCierreCajero.getMontoRecibosFacturacion());
//            montoRecaudado_RECIBOCOLATERAL_B = montoRecaudado_RECIBOCOLATERAL_B.add(tbCierreCajero.getMontoRecibosColateralesBoletas());
//            montoRecaudado_RECIBOCOLATERAL_F = montoRecaudado_RECIBOCOLATERAL_F.add(tbCierreCajero.getMontoRecibosColateralesFacturas());
//            BigDecimal montoRecaudado_RECIBOCOLATERAL_TEMP = new BigDecimal(tbCierreCajero.getMontoRecibosColateralesBoletas().doubleValue() + tbCierreCajero.getMontoRecibosColateralesFacturas().doubleValue()).setScale(2, RoundingMode.HALF_EVEN);
//            montoRecaudado_RECIBOCOLATERAL = montoRecaudado_RECIBOCOLATERAL.add(montoRecaudado_RECIBOCOLATERAL_TEMP);
//            montoTotal = montoTotal.add(tbCierreCajero.getTotalCierre());
//        }
//
//        CierreCajaDiario cierreCajaDiario = new CierreCajaDiario();
//        cierreCajaDiario.setCantRecibosColateralB(cantidadRD_RECIBOCOLATERAL_B);
//        cierreCajaDiario.setCantRecibosColateralF(cantidadRD_RECIBOCOLATERAL_F);
//        cierreCajaDiario.setCantRecibosPensiones(cantidadRD_RECIBOFACTURACION);
//        cierreCajaDiario.setCantRecibosNotas(cantidadRD_Nota);
//        cierreCajaDiario.setMontoRecibosColateralB(montoRecaudado_RECIBOCOLATERAL_B);
//        cierreCajaDiario.setMontoRecibosColateralF(montoRecaudado_RECIBOCOLATERAL_F);
//        cierreCajaDiario.setMontoRecibosNotas(montoRecaudado_NOTA);
//        cierreCajaDiario.setMontoRecibosPensiones(montoRecaudado_RECIBOFACTURACION);
//        cierreCajaDiario.setSubTotalRecibosColateral(montoRecaudado_RECIBOCOLATERAL);
//        cierreCajaDiario.setSubTotalRecibosNotas(montoRecaudado_NOTA);
//        cierreCajaDiario.setSubTotalRecibosPensiones(montoRecaudado_RECIBOFACTURACION);
//        cierreCajaDiario.setTotalRecaudacion(montoTotal);
//        return cierreCajaDiario;
//    }
    private TbCierreCajero generarTbCierreCajaRecaudador(List<TbRecaudacionDiaria> listaTbRecaudacionDiarias, TbRecaudador tbRecaudador, Date fechaCierre) {
        CierreCajaDiario cierreCajaDiario = generarObjetoCierreCajaDiarioPorRecaudador(listaTbRecaudacionDiarias);
        TbCierreCajero tbCierreCajero = new TbCierreCajero();
        tbCierreCajero.setDniRecaudador(tbRecaudador.getTbRecaudadorPK().getDniRecaudador());
        tbCierreCajero.setIdCorrOficinaRecaudacion(tbRecaudador.getTbRecaudadorPK().getIdCorrOficinaRecaudacion());
        tbCierreCajero.setFecha(fechaCierre);
        tbCierreCajero.setHora(fechaCierre);
        tbCierreCajero.setFechaProceso(new Fecha().getDate());
        tbCierreCajero.setIdCorrCierreOficinaRecaudacion(null);
        tbCierreCajero.setIdCorrCierreOperador(null);
        tbCierreCajero.setMontoNotas(cierreCajaDiario.getMontoRecibosNotas());
        tbCierreCajero.setMontoRecibosColateralesBoletas(cierreCajaDiario.getMontoRecibosColateralB());
        tbCierreCajero.setMontoRecibosColateralesFacturas(cierreCajaDiario.getMontoRecibosColateralF());
        tbCierreCajero.setMontoRecibosFacturacion(cierreCajaDiario.getMontoRecibosPensiones());
        tbCierreCajero.setMontoRecibosSaneados(cierreCajaDiario.getMontoRecibosSaneados());
        tbCierreCajero.setMontoNotasCobranza(cierreCajaDiario.getMontoNotasCobranza());
        tbCierreCajero.setMontoComprobantesElectronicos(cierreCajaDiario.getMontoComprobantesElectronicos());
        tbCierreCajero.setNumeroNotas(cierreCajaDiario.getCantRecibosNotas());
        tbCierreCajero.setNumeroRecibosColateralesBoletas(cierreCajaDiario.getCantRecibosColateralB());
        tbCierreCajero.setNumeroRecibosColateralesFacturas(cierreCajaDiario.getCantRecibosColateralF());
        tbCierreCajero.setNumeroRecibosFacturacion(cierreCajaDiario.getCantRecibosPensiones());
        tbCierreCajero.setNumeroRecibosSaneados(cierreCajaDiario.getCantRecibosSaneados());
        tbCierreCajero.setNumeroNotasCobranza(cierreCajaDiario.getCantNotasCobranza());
        tbCierreCajero.setNumeroComprobantesElectronicos(cierreCajaDiario.getCantComprobantesElectronicos());
        tbCierreCajero.setTotalCierre(cierreCajaDiario.getTotalRecaudacion());
        return tbCierreCajero;
    }

    private TbCierreDiarioOficinaRecaudacion generarTbCierreDiarioOficinaRecaudacion(List<TbRecaudacionDiaria> listaTbRecaudacionDiarias, TbSupervisor tbSupervisor, Date fechaCierre, Fecha now) {
        CierreCajaDiario cierreCajaDiario = generarObjetoCierreCajaDiarioPorOficina(listaTbRecaudacionDiarias);
        TbCierreDiarioOficinaRecaudacion tbCierreDiarioOficinaRecaudacion = new TbCierreDiarioOficinaRecaudacion();
        TbOficinaRecaudacion tbOficinaRecaudacion = tbSupervisor.getTbOficinaRecaudacion();
        tbCierreDiarioOficinaRecaudacion.setIdCorrCierreOficinaRecaudacion(null);
        tbCierreDiarioOficinaRecaudacion.setTbOficinaRecaudacion(tbOficinaRecaudacion);
        tbCierreDiarioOficinaRecaudacion.setDniUsuario(tbSupervisor.getDniSupervisor());
        tbCierreDiarioOficinaRecaudacion.setFecha(fechaCierre);
        tbCierreDiarioOficinaRecaudacion.setHora(fechaCierre);
        tbCierreDiarioOficinaRecaudacion.setFechaProceso(now.getDate());
        tbCierreDiarioOficinaRecaudacion.setMontoNotas(cierreCajaDiario.getMontoRecibosNotas());
        tbCierreDiarioOficinaRecaudacion.setMontoRecibosColateralesBoletas(cierreCajaDiario.getMontoRecibosColateralB());
        tbCierreDiarioOficinaRecaudacion.setMontoRecibosColateralesFacturas(cierreCajaDiario.getMontoRecibosColateralF());
        tbCierreDiarioOficinaRecaudacion.setMontoRecibosFacturacion(cierreCajaDiario.getMontoRecibosPensiones());
        tbCierreDiarioOficinaRecaudacion.setMontoRecibosSaneados(cierreCajaDiario.getMontoRecibosSaneados());
        tbCierreDiarioOficinaRecaudacion.setMontoNotasCobranza(cierreCajaDiario.getMontoNotasCobranza());
        tbCierreDiarioOficinaRecaudacion.setMontoComprobantesElectronicos(cierreCajaDiario.getMontoComprobantesElectronicos());
        tbCierreDiarioOficinaRecaudacion.setNumeroNotas(cierreCajaDiario.getCantRecibosNotas());
        tbCierreDiarioOficinaRecaudacion.setNumeroRecibosColateralesBoletas(cierreCajaDiario.getCantRecibosColateralB());
        tbCierreDiarioOficinaRecaudacion.setNumeroRecibosColateralesFacturas(cierreCajaDiario.getCantRecibosColateralF());
        tbCierreDiarioOficinaRecaudacion.setNumeroRecibosFacturacion(cierreCajaDiario.getCantRecibosPensiones());
        tbCierreDiarioOficinaRecaudacion.setNumeroRecibosSaneados(cierreCajaDiario.getCantRecibosSaneados());
        tbCierreDiarioOficinaRecaudacion.setNumeroNotasCobranza(cierreCajaDiario.getCantNotasCobranza());
        tbCierreDiarioOficinaRecaudacion.setNumeroComprobantesElectronicos(cierreCajaDiario.getCantComprobantesElectronicos());
        tbCierreDiarioOficinaRecaudacion.setTotalCierre(cierreCajaDiario.getTotalRecaudacion());

        return tbCierreDiarioOficinaRecaudacion;
    }

    @Override
    public CierreCajaDiario buscarCierreCajaDiariaCajero() throws RuntimeException {
        CierreCajaDiario cierreCajaDiario = null;
        String mensajeAlert = null;
        Session s = null;
        try {
            s = Sesion.getSesionComercial();
            Calendar hoy = Calendar.getInstance();
            String dniUsuario = servicioUsuario.getDniUsuario();
            TbRecaudador tbRecaudador = tbRecaudadorFacadeLocal.buscar(s, dniUsuario);
            validarCierreCajaRecaudador(s, tbRecaudador, dniUsuario);
            TbCierreCajeroAutorizado tbCierreCajeroAutorizado = tbCierreCajeroAutorizadoFacadeLocal.buscarRecaudadorPendiente(s, dniUsuario);
            if (tbCierreCajeroAutorizado != null) {
                Fecha fechaAuto = new Fecha(tbCierreCajeroAutorizado.getFechaAutorizada());
                mensajeAlert = "RECAUDADOR: " + tbCierreCajeroAutorizado.getDniRecaudador() + " TIENE UN CIERRE AUTORIZADO PENDIENTE PARA EL DIA " + fechaAuto.getFecha();
                hoy.setTime(tbCierreCajeroAutorizado.getFechaAutorizada());
            }
            TbCierreCajero tbCierreCajero = tbCierreCajeroFacadeLocal.buscarPorRecaudadorFecha(s, dniUsuario, hoy.getTime());
            Recaudador recaudador = Utiles_Convert_Entidad_TO.convierteRecaudadorATO(tbRecaudador);
            List<TbRecaudacionDiaria> listaTbRecaudacionDiarias = tbRecaudacionDiariaFacadeLocal.buscarPorRecaudadorFecha(s, dniUsuario, hoy.getTime());
            cierreCajaDiario = generarObjetoCierreCajaDiarioPorRecaudador(listaTbRecaudacionDiarias);
            cierreCajaDiario.setRecaudador(recaudador);
            cierreCajaDiario.setFecha(new Fecha(hoy.getTime(), Fecha.DATE_FORMAT_DEFAULT).getFecha());
            cierreCajaDiario.setMensajeAlert(mensajeAlert);
            if (tbCierreCajero != null) {
                cierreCajaDiario.setCerrada(true);
            }
        } catch (ExceptionComercial e) {
            verlog.warn(e.getMessage());
            cierreCajaDiario = new CierreCajaDiario();
            cierreCajaDiario.setMensajeError(e.getMessage());
        } catch (RuntimeException e) {
            verlog.warn(e.getMessage(), e);
            throw e;
        } finally {
            Sesion.cerrarSession(s);
            verlog.debug(JSONSerializer.toJSON(cierreCajaDiario).toString());
            return cierreCajaDiario;
        }

    }

    private void validarListaTbCierreDiarioOficinaRecaudacion(List<TbCierreDiarioOficinaRecaudacion> listTbCierreDiarioOficinaRecaudacions) {
        if (listTbCierreDiarioOficinaRecaudacions != null && !listTbCierreDiarioOficinaRecaudacions.isEmpty()) {
            if (listTbCierreDiarioOficinaRecaudacions.size() > 1) {
                throw new ExceptionComercial("NO PUEDE EXISTIR DOS CIERRE DIARIO DE OFICINA EL MISMO DIA");
            }
        }
    }

    @Override
    public CierreCajaDiario buscarCierreCajaDiariaOficina() throws RuntimeException {
        CierreCajaDiario cierreCajaDiario = null;
        Session s = null;
        try {
            s = Sesion.getSesionComercial();
            Calendar fechaCierre = Calendar.getInstance();
            Fecha now = new Fecha();
            String dniUsuario = servicioUsuario.getDniUsuario();
            String mensajeAlert = null;
            TbSupervisor tbSupervisor = tbSupervisorFacadeLocal.buscar(s, dniUsuario);
            validarCierreCajaSupervisor(s, tbSupervisor, dniUsuario, now);
            TbOficinaRecaudacion tbOficinaRecaudacion = tbSupervisor.getTbOficinaRecaudacion();
            Long idCorrOficinaRecaudacion = tbOficinaRecaudacion.getIdCorrOficinaRecaudacion();
            TbCierreOficinaAutorizado tbCierreOficinaAutorizado = tbCierreOficinaAutorizadoFacadeLocal.buscarOficinaPendiente(s, idCorrOficinaRecaudacion);
            if (tbCierreOficinaAutorizado != null) {
                Fecha fechaAuto = new Fecha(tbCierreOficinaAutorizado.getFechaAutorizada());
                String descripcionOficina = tbOficinaRecaudacion.getIdCorrOficinaRecaudacion() + " - " + tbOficinaRecaudacion.getDescripcion();
                mensajeAlert = "OFICINA: " + descripcionOficina + " TIENE UN CIERRE AUTORIZADO PENDIENTE PARA EL DIA " + fechaAuto.getFecha();
                fechaCierre.setTime(tbCierreOficinaAutorizado.getFechaAutorizada());
            }
            Supervisor supervisor = Utiles_Convert_Entidad_TO.convierteSupervisorATO(tbSupervisor);

            List<TbCierreDiarioOficinaRecaudacion> listTbCierreDiarioOficinaRecaudacions = tbCierreDiarioOficinaRecaudacionFacadeLocal.buscarPorOficinaFecha(s, idCorrOficinaRecaudacion, fechaCierre.getTime());
            validarListaTbCierreDiarioOficinaRecaudacion(listTbCierreDiarioOficinaRecaudacions);
            List<TbRecaudacionDiaria> listRecaudacion = tbRecaudacionDiariaFacadeLocal.buscarRecaudacionPorOficinaFechaRecaudadoresNoElectronicos(s, idCorrOficinaRecaudacion, fechaCierre.getTime());
//            List<TbCierreCajero> listaCierreCajeros = tbCierreCajeroFacadeLocal.buscarPorOficinaFecha(s, idCorrOficinaRecaudacion, hoy.getTime());
            cierreCajaDiario = generarObjetoCierreCajaDiarioPorOficina(listRecaudacion);
            cierreCajaDiario.setSupervisor(supervisor);
            cierreCajaDiario.setMensajeAlert(mensajeAlert);
            cierreCajaDiario.setFecha(new Fecha(fechaCierre.getTime(), Fecha.DATE_FORMAT_DEFAULT).getFecha());
            if (listTbCierreDiarioOficinaRecaudacions != null && !listTbCierreDiarioOficinaRecaudacions.isEmpty()) {
                cierreCajaDiario.setCerrada(true);
            }
        } catch (ExceptionComercial e) {
            verlog.warn(e.getMessage());
            cierreCajaDiario = new CierreCajaDiario();
            cierreCajaDiario.setMensajeError(e.getMessage());
            throw e;
        } catch (RuntimeException e) {
            verlog.warn(e.getMessage(), e);
            throw e;
        } finally {
            Sesion.cerrarSession(s);
            verlog.debug(JSONSerializer.toJSON(cierreCajaDiario).toString());
            return cierreCajaDiario;
        }

    }

    @Override
    public void cerrarCajaDiariaPorRecaudador() throws Exception {
        Session s = null;
        try {
            s = Sesion.getSesionComercial();
            Calendar fechaCierre = Calendar.getInstance();
            String dniUsuario = servicioUsuario.getDniUsuario();
            TbRecaudador tbRecaudador = tbRecaudadorFacadeLocal.buscar(s, dniUsuario);
            validarCierreCajaRecaudador(s, tbRecaudador, dniUsuario);

            TbCierreCajeroAutorizado tbCierreCajeroAutorizado = tbCierreCajeroAutorizadoFacadeLocal.buscarRecaudadorPendiente(s, dniUsuario);
            if (tbCierreCajeroAutorizado != null) {
                fechaCierre.setTime(tbCierreCajeroAutorizado.getFechaAutorizada());
            }
            TbCierreCajero tbCierreCajero = tbCierreCajeroFacadeLocal.buscarPorRecaudadorFecha(s, dniUsuario, fechaCierre.getTime());
            validarCierreCaja(tbCierreCajero);
            List<TbRecaudacionDiaria> listaTbRecaudacionDiarias = tbRecaudacionDiariaFacadeLocal.buscarPorRecaudadorFecha(s, dniUsuario, fechaCierre.getTime());
            tbCierreCajero = generarTbCierreCajaRecaudador(listaTbRecaudacionDiarias, tbRecaudador, fechaCierre.getTime());
            tbCierreCajeroFacadeLocal.registrarCierreCajeroDiario(s, tbCierreCajero, listaTbRecaudacionDiarias, tbCierreCajeroAutorizado);
            registrarNotificacionCierreCajaRecaudador(s, tbRecaudador, tbCierreCajero);
        } catch (ExceptionComercial e) {
            verlog.warn(e.getMessage(), e);
            throw e;
        } catch (RuntimeException e) {
            verlog.warn(e.getMessage(), e);
            throw e;
        } finally {
            Sesion.cerrarSession(s);
        }
    }

    private TbCierreDiarioOficinaRecaudacion getTbCierreDiarioOficinaRecaudacion(Session s, long idCorrOficinaRecaudacion, Date hoy) {
        List<TbCierreDiarioOficinaRecaudacion> listaOficinaRecaudacions = tbCierreDiarioOficinaRecaudacionFacadeLocal.buscarPorOficinaFecha(s, idCorrOficinaRecaudacion, hoy);
        TbCierreDiarioOficinaRecaudacion tbCierreDiarioOficinaRecaudacion;
        if (listaOficinaRecaudacions == null || listaOficinaRecaudacions.isEmpty()) {
            tbCierreDiarioOficinaRecaudacion = null;
        } else {
            tbCierreDiarioOficinaRecaudacion = listaOficinaRecaudacions.get(0);
        }
        return tbCierreDiarioOficinaRecaudacion;
    }

    @Override
    public void cerrarCajaDiariaPorOficina() throws Exception {
        Session s = null;
        TbOficinaRecaudacion tbOficinaRecaudacion;
        Transaction tx = null;
        try {
            s = Sesion.getSesionComercial();
            tx = s.beginTransaction();
            tx.begin();
            TbUsuario operador = servicioUsuario.getUsuario();
            Fecha now = new Fecha();
            Calendar fechaCierre = Calendar.getInstance();
            String dniSupervisor = operador.getIdUsuario();
            TbSupervisor tbSupervisor = tbSupervisorFacadeLocal.buscar(s, dniSupervisor);
            validarCierreCajaSupervisor(s, tbSupervisor, dniSupervisor, now);
            tbOficinaRecaudacion = tbSupervisor.getTbOficinaRecaudacion();
            Long idCorrOficinaRecaudacion = tbOficinaRecaudacion.getIdCorrOficinaRecaudacion();
            TbCierreOficinaAutorizado tbCierreOficinaAutorizado = tbCierreOficinaAutorizadoFacadeLocal.buscarOficinaPendiente(s, idCorrOficinaRecaudacion);
            if (tbCierreOficinaAutorizado != null) {
                tbCierreOficinaAutorizado.setDniSupervisorCierre(dniSupervisor);
                fechaCierre.setTime(tbCierreOficinaAutorizado.getFechaAutorizada());
            }

            TbCierreDiarioOficinaRecaudacion tbCierreDiarioOficinaRecaudacion = getTbCierreDiarioOficinaRecaudacion(s, idCorrOficinaRecaudacion, fechaCierre.getTime());
            validarCierreCajaOficina(tbCierreDiarioOficinaRecaudacion);

            List<String> listaDniRecaudadoresConOperacion = tbRecaudacionDiariaFacadeLocal.buscarDnisRecaudadoresConOperacion(s, fechaCierre.getTime(), idCorrOficinaRecaudacion);
            List<TbCierreCajero> listaTbCierresCajero = tbCierreCajeroFacadeLocal.buscarPorOficinaFecha(s, idCorrOficinaRecaudacion, fechaCierre.getTime());
            verificarCierresCajero(s, listaTbCierresCajero, listaDniRecaudadoresConOperacion);

            List<TbRecaudacionDiaria> listRecaudacion = tbRecaudacionDiariaFacadeLocal.buscarRecaudacionPorOficinaFechaRecaudadoresNoElectronicos(s, idCorrOficinaRecaudacion, fechaCierre.getTime());
            tbCierreDiarioOficinaRecaudacion = generarTbCierreDiarioOficinaRecaudacion(listRecaudacion, tbSupervisor, fechaCierre.getTime(), now);

            List<Integer> idsDistritos = tbDistritoFacadeLocal.getIdsDistritosDeLocalidad(s, tbOficinaRecaudacion.getIdProvincia(), tbOficinaRecaudacion.getIdDistrito());
            anularNotas_CierreDiarioOficina(s, tbOficinaRecaudacion, fechaCierre.getTime(), idsDistritos, operador, now);
            anularColaterales_CierreDiarioOficina(s, tbOficinaRecaudacion, fechaCierre.getTime(), idsDistritos, operador, now);

            tbCierreDiarioOficinaRecaudacionFacadeLocal.registrarCierreOficinaDiario(s, tbCierreDiarioOficinaRecaudacion, listaTbCierresCajero, tbCierreOficinaAutorizado);
            tx.commit();
        } catch (ExceptionComercial e) {
            verlog.warn(e.getMessage(), e);
            if (tx != null) {
                tx.rollback();
            }
            throw e;
        } catch (RuntimeException e) {
            verlog.warn(e.getMessage(), e);
            if (tx != null) {
                tx.rollback();
            }
            throw e;
        } finally {
            Sesion.cerrarSession(s);
        }
    }

    public void anularColaterales_CierreDiarioOficina(Session s, TbOficinaRecaudacion tbOficinaRecaudacion, Date fechaAutorizadaCierre, List<Integer> idsDistritos, TbUsuario operador, Fecha now) throws Exception {
        int idProvincia = tbOficinaRecaudacion.getIdProvincia();
       // verlog.info("Id Oficina " + tbOficinaRecaudacion.getIdCorrOficinaRecaudacion());
        TbCierreDiarioOficinaRecaudacion UltCierre = tbCierreDiarioOficinaRecaudacionFacadeLocal.buscarUltimoCierreOficina(s, tbOficinaRecaudacion.getIdCorrOficinaRecaudacion());
        Date fechaUltCierre = UltCierre != null ? UltCierre.getFecha() : fechaAutorizadaCierre;
      //  verlog.info("Distritos " + idsDistritos.toString());
      //  verlog.info("ultCierre " + fechaUltCierre + " Fecha Cierre " + fechaAutorizadaCierre);
        List<TbReciboColateral> colaterales = administrarPagosLocal.getColateralesPendientesAnular(s, idProvincia, idsDistritos, fechaUltCierre, fechaAutorizadaCierre);
        verlog.info("NRO DE COLATERALES A ANULAR:" + colaterales.size());
        Calendar fecConv = new GregorianCalendar();
        Calendar fecCol = new GregorianCalendar();
        TbConvenio tbConvenio;
        boolean flagAnular;
        for (TbReciboColateral tbReciboColateral : colaterales) {
            flagAnular = true;
            List<TbConvenioRecibos> colsConvenio = new ArrayList<TbConvenioRecibos>(tbReciboColateral.getTbConvenioRecibosCollection());
            if (!colsConvenio.isEmpty()) {
                OrdenaListas.ordenarTbConvenioRecibos(colsConvenio, false);
                tbConvenio = colsConvenio.get(0).getTbConvenio();
                fecConv.setTime(tbConvenio.getFechaCelebracion());
                fecCol.setTime(tbReciboColateral.getFechaEmision());
                flagAnular = !tieneCuotasCanceladasConvenio(tbConvenio.getTbConvenioCuotasCollection()) && Fecha.fechasIguales(fecConv, fecCol);
            }
            if (flagAnular && !tbReciboColateral.getFlagArchivoGenerado()) {
                tbReciboColateral.setIdEstadoReciboT(Parametro.IdEstadoPagoRF_ANULADO.getInt());
                s.update(tbReciboColateral);
                TbSolicitudServicio solicitudServicio = tbReciboColateral.getTbSolicitudServicio();
                if (solicitudServicio != null) {
                    solicitudServicio.setIdEstadoAtencionT(Parametro.IdEstadoAtencionSolicitudT_ANULADO.getVal());
                    solicitudServicio.setIdEstadoPagoT(Parametro.IdEstadoPagoSolicitudT_ANULADA.getInt());
                    solicitudServicio.setFechaAnulacion(now.getDate());
                    solicitudServicio.setDniUsuarioAnulacion(operador.getIdUsuario());
                    solicitudServicio.setMotivoAnulacion("CIERRE DE OFICINA N° " + tbOficinaRecaudacion.getIdCorrOficinaRecaudacion() + " DEL DÍA " + new Fecha(fechaAutorizadaCierre).getFecha());
                    s.update(solicitudServicio);
                    anularReaperturaCorte(s, solicitudServicio);
                    anularCorteAPeticion(s, solicitudServicio);
                    pasandoContratoAPrecontrato(s, solicitudServicio);
                }

                bussinessSolicitudesLocal.anularFacturacionCargosDeReciboColateral(s, tbReciboColateral);
                if (tbReciboColateral.getNumInscripcion() != null) {
                    bussinessSolicitudesLocal.registrarAnulacionRecibo_CuentaCorriente(s, tbReciboColateral);
                }
            }
        }
    }

    @Override
    public void anularReaperturaCorte(Session s, TbSolicitudServicio solicitudServicio) {
        Collection<TbSolicitudServiciosSolicitados> collection = solicitudServicio.getTbSolicitudServiciosSolicitadosCollection();        
        if (contieneCorteYOReapertura(collection)) {
            TbSuministro tbSuministro = solicitudServicio.getTbSuministro();
            if (tbSuministro != null) {
                TbProgramaCorteDetalle tbProgramaCorteDetalle = tbProgramaCorteDetalleFacadeLocal.obtenerUltimoProgramaCorteSuministro(s, tbSuministro);
                if (tbProgramaCorteDetalle != null && tbProgramaCorteDetalle.getFechaEjecucion() != null) {
                    tbProgramaCorteDetalle.setFlagRegularizar(Boolean.FALSE);
                    s.update(tbProgramaCorteDetalle);
                }
            }

        }
    }

    @Override
    public void anularCorteAPeticion(Session s, TbSolicitudServicio solicitudServicio) {
        Collection<TbSolicitudServiciosSolicitados> collection = solicitudServicio.getTbSolicitudServiciosSolicitadosCollection();
        if (contieneCorteAguaPeticion(collection)) {
            Collection<TbCorteServicioPeticion> listaCorte = solicitudServicio.getTbCorteServicioPeticionCollection();
            for (TbCorteServicioPeticion tbCorteServicioPeticion : listaCorte) {
                tbCorteServicioPeticion.setIdEstadoAtencion(Parametro.IdEstadoAtencionCortePendiente_ANULADO.getVal());
                tbCorteServicioPeticion.setFechaAnulacion(new Date());
                tbCorteServicioPeticion.setUsuarioAnulacion(servicioUsuario.getDniUsuario());
                tbCorteServicioPeticion.setMotivoAnulacion("ANULACION DE CORTE PENDIENTE");
                s.update(tbCorteServicioPeticion);
            }
        }
    }
    
//    @Override
    public void anularSolicitudConvenio(Session s, TbSolicitudServicio solicitudServicio, String motivoAnulacion) {
        TbSolicitudServicioConvenio tbSolicitudServicioConvenio = solicitudServicio.getTbSolicitudServicioConvenio();        
//        tbSolicitudServicioConvenio.setIdEstadoAtencion(Parametro.IdEstadoAtencionCortePendiente_ANULADO.getVal());
//        tbSolicitudServicioConvenio.setFechaAnulacion(new Date());
//        tbSolicitudServicioConvenio.setUsuarioAnulacion(servicioUsuario.getDniUsuario());
//        tbSolicitudServicioConvenio.setMotivoAnulacion(motivoAnulacion);
        s.update(tbSolicitudServicioConvenio);                
    }

    private boolean contieneCorteAguaPeticion(Collection<TbSolicitudServiciosSolicitados> collection) {
        for (TbSolicitudServiciosSolicitados tbSolicitudServiciosSolicitados : collection) {
            int numServicio = tbSolicitudServiciosSolicitados.getTbServicio().getNumServicio();
            if (numServicio == Parametro.SERVICIO_CorteServicioAguaPeticion.getInt() || numServicio == Parametro.SERVICIO_CierreSimpleConexionDeAgua.getInt() || numServicio == Parametro.SERVICIO_CierreDrasticoConexionAgua.getInt()) {
                return true;
            }
        }
        return false;
    }

    private boolean contieneCorteYOReapertura(Collection<TbSolicitudServiciosSolicitados> collection) {
        boolean contieneCorteYOReapertura = Boolean.FALSE;
        for (TbSolicitudServiciosSolicitados tbSolicitudServiciosSolicitados : collection) {
            int numServicio = tbSolicitudServiciosSolicitados.getTbServicio().getNumServicio();
            Parametro tipoServicioCorteReaperturaAgua = Parametro.getTipoServicioCorteReaperturaAgua(String.valueOf(numServicio));
            if (tipoServicioCorteReaperturaAgua != null) {
                switch (tipoServicioCorteReaperturaAgua) {
                    case SERVICIO_ReaperturaConexionDomiciliariaAguaPotable:
                    case SERVICIO_REAPERTURA_CARGAR_PROXIMO_MES:
                    case SERVICIO_ReaperturaConexAguaPotableConcepCargarFacturacion:
                    case SERVICIO_ReaperturaReposicionMedioMetroTuberiaAguaPotable:
                    case SERVICIO_REAPERTURA_DRASTICA_CARGAR_PROXIMO_MES:
                    case SERVICIO_ReaperturaReposicionMedioMetroTuberiaConcepCargarFacturacion:
                    case SERVICIO_ReaperturaCortesEspeciales:
                        contieneCorteYOReapertura = Boolean.TRUE;
                        break;
                }
                if (contieneCorteYOReapertura) {
                    break;
                }
            }
        }
        return contieneCorteYOReapertura;
    }

    public void anularNotas_CierreDiarioOficina(Session s, TbOficinaRecaudacion tbOficinaRecaudacion, Date fechaAutorizadaCierre, List<Integer> idsDistritos, TbUsuario operador, Fecha now) throws RuntimeException, Exception {
        int idProvincia = tbOficinaRecaudacion.getIdProvincia();
        List<Long> idNotasCuotaInicial = administrarPagosLocal.getIdsNotasPagoConvenioAnular(s, idProvincia, idsDistritos, fechaAutorizadaCierre);
       // verlog.info("NRO NOTAS ANULAR " + idNotasCuotaInicial.size());
        for (Long i : idNotasCuotaInicial) {
            TbNota tbNota = tbNotaFacadeLocal.find(s, i);
            tbNota.setIdEstadoNotaT((short) Parametro.IdEstadoPagoN_ANULADO.getInt());
            List<TbNotaDetalleCargos> tbndc = (List<TbNotaDetalleCargos>) tbNota.getTbNotaDetalleCargosCollection();
            if (tbndc != null) {
                for (TbNotaDetalleCargos detalleNota : tbndc) {
                    TbConceptos tbConceptos = detalleNota.getTbConceptos();
                    if (tbConceptos.getIdConcepto() == Parametro.IdConcepto_CuotaConvenio.getInt() && detalleNota.getNumCuota() == 0) {
                        TbConvenio convenio = detalleNota.getTbConvenio();
                        anulaConvenioNota(s, convenio, operador, now);
                    }
                }
            }
        }
        // notas de credito o de abono de colateral
        /*List<BigInteger> idNotasColateral = s.createSQLQuery("select id_corr_tb_nota from tb_nota where id_corr_reccol notnull  and id_estado_nota_t = 1 and (id_tipo_nota  =1 or   id_tipo_nota  =2 ) and fecha_vencimiento<=?").setDate(0, fechaAutorizadaCierre).list();
        for (BigInteger i : idNotasColateral) {
            TbNota tbNota = (TbNota) s.getNamedQuery("TbNota.findByIdCorrTbNota").setLong("idCorrTbNota", i.longValue()).uniqueResult();
            tbNota.setIdEstadoNotaT((short) Parametro.IdEstadoPagoN_ANULADO.getInt());
            TbReciboColateral tbColateral = tbNota.getTbReciboColateral();
            tbColateral.setIdEstadoReciboT(Parametro.IdEstadoPagoRC_PENDIENTE.getInt());
            s.update(tbNota);
            s.update(tbColateral);
            if (tbColateral.getNumInscripcion() != null) {
                bussinessSolicitudesLocal.registrarAnulacionRecibo_CuentaCorriente(s, tbColateral);
            }

            //falta anular nota en ctacte
        }*/
    }

    public void anulaConvenioNota(Session s, TbConvenio tbConvenio, TbUsuario operador, Fecha now) throws Exception{
        //no utilizo el metodo de conveniobusiness porque este convenio no debió ser facturado
        tbConvenio.setIdEstadoConvenioT(Parametro.IdEstadoConvenio_ANULADO.getVal());
//        Calendar calendario = Calendar.getInstance();
//        Fecha miFecha = new Fecha(calendario.getTime());
        tbConvenio.setFechaTermino(now.getDate());
        tbConvenio.setIdMotivoAnulacionConvenioT(Parametro.IdMotivoAnulacionConvenio_AUTOMATICO_POR_CIERRE_DIARIO.toString());
        tbConvenio.setObservacionesAnulacionConvenio("SUPERVISOR " + servicioUsuario.getDniUsuario() + " - " + Funciones.getNombreCompleto(operador.getNombres(),
                operador.getApellidoPaterno(), operador.getApellidoMaterno()) + " ANULÓ EL CONVENIO " + tbConvenio.getIdCorrConvenios() + ". MOTIVO DE ANULACIÓN: "
                + Parametro.IdMotivoAnulacionConvenio_AUTOMATICO_POR_CIERRE_DIARIO.getDescripcion() + ", EL DIA: " + now.getFecha() + ".");
        tbConvenio.setIdUsuarioAnulado(operador.getIdUsuario());
        tbConvenio.setNombreUsuarioAnulado(operador.getNombreCalculado());
        s.update(tbConvenio);
        /*INICIO REVERTIR RECIBOS DEL CONVENIO A SU ESTADO ORIGINAL*/
        List<TbConvenioRecibos> listaConvenioRecibos = new ArrayList<TbConvenioRecibos>(tbConvenio.getTbConvenioRecibosCollection());
        bussinessConvenio.revetirEstadoRecibosAnularConvenio(s, listaConvenioRecibos);
        /*FIN REVERTIR RECIBOS DEL CONVENIO A SU ESTADO ORIGINAL*/
        Boolean tienePagos = false;//Al no pagar la nota el usuario pierde un intento de 3 para hacer convenios al año
        bussinessConvenio.registrarAnulacionConvenio_CtaCte(s, tbConvenio, tienePagos, false);
        //anular colateral, solicitud , limpiar oficionro de solicitud
        revertirConveniosAnuladosPorNotaNoPagada(s, tbConvenio);
        //LIBERANDO CARGOS QUE FUERON PUESTOS EN ESTADO EN_MORA_INCLUIDA
        if(tbConvenio.getIdTipoConvenioT().equals(Parametro.IdTipoConvenio_POR_DEUDA.getVal())) {
            this.liberandoCargosPorInteresMoraPendientesDeSuministro(s,tbConvenio.getTbConveniosSuministro().getNumInscripcion(), tbConvenio.getIdCorrConvenios());
        }
    }

    private void revertirConveniosAnuladosPorNotaNoPagada(Session s, TbConvenio tbConvenio) {
        List<TbConvenio> conveniosAnulados = obtenerConveniosAnuladosPorNuevoConvenio(s, tbConvenio.getIdCorrConvenios());
        if (conveniosAnulados != null && !conveniosAnulados.isEmpty()) {
            for (TbConvenio convAnul : conveniosAnulados) {
                verlog.info("Convenios a revertir " + convAnul.getIdCorrConvenios());
                TbConvenioCuotas cuotaInicial = obtenerCuotaInicialConvenio(new ArrayList<TbConvenioCuotas>(convAnul.getTbConvenioCuotasCollection()));
                if (Parametro.IdEstadoCuotaConvenioT_CANCELADA.compare(cuotaInicial.getIdEstadoCuotaT())) {
                    verlog.info("Reactivando convenio " + convAnul.getIdCorrConvenios());
                    convAnul.setIdEstadoConvenioT(Parametro.IdEstadoConvenio_ACTIVO.getVal());
                    convAnul.setIdUsuarioAnulado(null);
                    convAnul.setFechaTermino(null);
                    convAnul.setNombreUsuarioAnulado(null);
                    convAnul.setIdMotivoAnulacionConvenioT(null);
                    convAnul.setObservacionesAnulacionConvenio(null);
                    s.update(convAnul);
                    revertirEstadoRecibosDeConvenioAnulado(s, new ArrayList<TbConvenioRecibos>(convAnul.getTbConvenioRecibosCollection()));
                    registrarReversionConvenioAnuladoCtaCte(s, convAnul);
                } else {
                    verlog.info("Inicial de convenio " + convAnul.getIdCorrConvenios() + " no pagada");
                    revertirConveniosAnuladosPorNotaNoPagada(s, convAnul);
                }
            }
        }
    }

    private TbConvenioCuotas obtenerCuotaInicialConvenio(List<TbConvenioCuotas> cuotas) {
        for (TbConvenioCuotas cuota : cuotas) {
            if (cuota.getFlagCuotaInicial()) {
                verlog.info("Cuota " + cuota.getTbConvenioCuotasPK() + " Estado " + cuota.getIdEstadoCuotaT());
                return cuota;
            }
        }
        return null;
    }

    private void revertirEstadoRecibosDeConvenioAnulado(Session s, List<TbConvenioRecibos> recibos) {
        TbReciboFacturacion recfac;
        TbReciboColateral reccol;
        TbNota nota;
        TbNotaCobranza notcob;
        int compareMontos;
        for (TbConvenioRecibos convrec : recibos) {
            if (convrec.getFlagPendiente()) {
                compareMontos = convrec.getMontoPendienteOriginal().compareTo(convrec.getMontoPendienteActual());
                recfac = convrec.getTbReciboFacturacion();
                reccol = convrec.getTbReciboColateral();
                nota = convrec.getTbNota();
                notcob = convrec.getTbNotaCobranza();
                if (recfac != null) {
                    recfac.setIdEstadoReciboT(compareMontos > 0 ? Parametro.IdEstadoPagoRF_PAGO_PARCIAL_CONVENIO.getShort() : Parametro.IdEstadoPagoRF_PENDIENTE_CONVENIO.getShort());
                    recfac.setFlagEnConvenio(true);
                    s.update(recfac);
                }
                if (reccol != null) {
                    reccol.setIdEstadoReciboT(compareMontos > 0 ? Parametro.IdEstadoPagoRC_PAGO_PARCIAL_CONVENIO.getLong() : Parametro.IdEstadoPagoRC_PENDIENTE_CONVENIO.getLong());
                    reccol.setFlagEnConvenio(true);
                    s.update(reccol);
                }
                if (nota != null) {
                    nota.setIdEstadoNotaT(compareMontos > 0 ? Parametro.IdEstadoPagoN_PAGO_PARCIAL_CONVENIO.getShort() : Parametro.IdEstadoPagoN_PENDIENTE_CONVENIO.getShort());
                    nota.setFlagEnConvenio(true);
                    s.update(nota);
                }
                if (notcob != null) {
                    notcob.setIdEstadoReciboT(compareMontos > 0 ? Parametro.IdEstadoNotaCobranza_PAGO_PARCIAL_CONVENIO.getShort() : Parametro.IdEstadoNotaCobranza_PENDIENTE_CONVENIO.getShort());
                    notcob.setFlagEnConvenio(true);
                    s.update(notcob);
                }
            }
        }
    }

    private List<TbConvenio> obtenerConveniosAnuladosPorNuevoConvenio(Session s, Long idCorrConvenios) {
        /*return s.createQuery("select cn from TbConvenioCuotas as cc inner join cc.tbConvenio as cn where cn.idCorrConveniosAnula = ? and cc.tbConvenioCuotasPK.numCuota = ? and cc.idEstadoCuotaT = ? and cc.flagCuotaInicial is true")
                .setLong(0, tbConvenio.getIdCorrConvenios()).setInteger(1, 0).setString(2, Parametro.IdEstadoCuotaConvenioT_CANCELADA.getVal()).list();*/
        return s.createCriteria(TbConvenio.class).add(Restrictions.eq("idCorrConveniosAnula", idCorrConvenios)).list();
    }

    private void registrarReversionConvenioAnuladoCtaCte(Session s, TbConvenio tbConvenio) {
        long numInscripcion = tbConvenio.getNumInscripcion();
        Date now = Calendar.getInstance().getTime();
        TbCuentaCorrienteDetalle corrienteDetalle_actual = (TbCuentaCorrienteDetalle) s.createQuery("from TbCuentaCorrienteDetalle as o where o.tbCuentaCorriente.numInscripcion=? order by o.idCorrTbCuentaCorrienteDetalle desc limit 1").setLong(0, numInscripcion).setMaxResults(1).uniqueResult();
        BigDecimal montoSaldoCtaCte = BigDecimal.ZERO;
        BigDecimal montoAbono = BigDecimal.ZERO;
        if (corrienteDetalle_actual != null) {
            montoSaldoCtaCte = corrienteDetalle_actual.getMontoSaldo();
        }
        TbSuministro tbSuministro = (TbSuministro) s.getNamedQuery("TbSuministro.findByNumInscripcion").setLong("numInscripcion", numInscripcion).uniqueResult();
        if (tbSuministro != null) {
            TbCuentaCorrienteDetalle corrienteDetalle_anulacion = new TbCuentaCorrienteDetalle();
            corrienteDetalle_anulacion.setFecha(now);
            corrienteDetalle_anulacion.setHora(now);
            corrienteDetalle_anulacion.setTbCuentaCorriente(new TbCuentaCorriente(numInscripcion));
            corrienteDetalle_anulacion.setIdCorrConceptoCuentaCorriente(Parametro.IdConceptoCTACTE_REVERSION_CONVENIO_ANULADO.getInt());
            // PONER LOS MONTOS INVOLUCRADOS EN LA ANULACION DEL CONVENIO
            corrienteDetalle_anulacion.setMontoCargo(montoAbono);
            corrienteDetalle_anulacion.setMontoAbono(montoAbono);
            corrienteDetalle_anulacion.setMontoSaldo(montoSaldoCtaCte.subtract(montoAbono));
            corrienteDetalle_anulacion.setTbConvenio(tbConvenio);
            s.save(corrienteDetalle_anulacion);
        }
    }

    private void verificarCierresCajero(Session s, List<TbCierreCajero> listaCierresCajero, List<String> listaDniRecaudadoresConOperacion) throws Exception {
        List<String> listaDniRecaudadorCajaCerrada = new ArrayList<String>(1);
        for (TbCierreCajero tbCierreCajero : listaCierresCajero) {
            listaDniRecaudadorCajaCerrada.add(tbCierreCajero.getDniRecaudador());
        }

        verlog.debug("CIERRES CAJERO " + listaCierresCajero);
        verlog.debug("DNI CAJERO " + listaDniRecaudadorCajaCerrada);
        verlog.debug("DNI CAJERO OPERACION " + listaDniRecaudadoresConOperacion);
        int num_recaudadores_sin_cerrar_caja = 0;
        for (String dni : listaDniRecaudadoresConOperacion) {
            Boolean isRecaudadorElectronico = Boolean.FALSE;
            isRecaudadorElectronico = isRecaudadorElectronico(s, dni);
            if (!listaDniRecaudadorCajaCerrada.contains(dni) && !isRecaudadorElectronico) {
                num_recaudadores_sin_cerrar_caja++;
            }
        }
        if (num_recaudadores_sin_cerrar_caja > 0) {
            throw new ExceptionComercial("EXISTE " + num_recaudadores_sin_cerrar_caja + " RECAUDADOR(ES) QUE A&Uacute;N NO CIERRAN CAJA, CONSULTE EN LA OPCI&Oacute;N CIERRE DE CAJAS DEL SISTEMA");
        }
    }

    private Boolean isRecaudadorElectronico(Session s, String dni) throws Exception {
        Boolean isRecaudadorElectronico = Boolean.FALSE;
        TbRecaudador tbRecaudador = (TbRecaudador) s.getNamedQuery("TbRecaudador.findByDniRecaudador")
                .setString("dniRecaudador", dni)
                .uniqueResult();
        if (tbRecaudador == null) {
            throw new ExceptionComercial("RECAUDADOR NO ENCONTRADO");
        }

        if (tbRecaudador.getFlagRecaudadorElectronico()) {
            isRecaudadorElectronico = Boolean.TRUE;
        }

        return isRecaudadorElectronico;
    }

    @Override
    public List<TbSupervisor> buscarTodosSupervisores() throws Exception {
        List<TbSupervisor> lista = null;
        Session s = null;
        try {
            s = Sesion.getSesionComercial();
            lista = s.createQuery("from TbSupervisor as o  ").list();
        } finally {
            Sesion.cerrarSession(s);
        }
        return lista;
    }

    @Override
    public TbSupervisor buscarTbSupervisor(String dniUsuario) throws Exception {
        TbSupervisor supervisor = null;
        Session s = null;
        try {
            s = Sesion.getSesionComercial();
            supervisor = tbSupervisorFacadeLocal.buscar(s, dniUsuario);
        } finally {
            Sesion.cerrarSession(s);
        }
        return supervisor;
    }

    @Override
    public void guardarTbSupervisor(TbSupervisor supervisor) throws Exception {

        Session s = null;
        try {
            s = Sesion.getSesionComercial();
            s.save(supervisor);
            s.flush();

        } finally {
            Sesion.cerrarSession(s);
        }

    }

    @Override
    public void actualizarTbSupervisor(TbSupervisor supervisor) throws Exception {
        Session s = null;
        try {
            s = Sesion.getSesionComercial();
            s.update(supervisor);
            s.flush();
        } finally {
            Sesion.cerrarSession(s);
        }
    }

    @Override
    public List<TableBeanBinding_Cobranza_Actual> consultarCobranzaActual() throws Exception {

        Session s = null;
        List<TableBeanBinding_Cobranza_Actual> lista = null;
        try {
            s = Sesion.getSesionComercial();
            lista = beanBindingRecaudacionDAOLocal.consultarCobranzaActual(s);

        } finally {
            Sesion.cerrarSession(s);
        }
        return lista;
    }

    @Override
    public SuministroRecibosPendientes buscarDocumentos_del_SuministroPendiente(Long num_inscripcion) throws Exception {
        Session s = null;
        SuministroRecibosPendientes suministroRecibosPendientes = null;
        TO_SuministroHeader tO_SuministroHeader;
        TbSuministro tbSuministro;
        List<TbReciboFacturacion> listaRecibos;
        List<TbNota> listaNotas;
        List<TbNotaCobranza> listaNotasCobranza;
        List<SuministroDocumentosNegocio> pendientes = new ArrayList<SuministroDocumentosNegocio>();
        TbReciboFacturacion fact;
        TbReciboColateral col;
        int anioFact, mesFact;
        try {
            s = Sesion.getSesionComercial();
            tbSuministro = (TbSuministro) s.getNamedQuery("TbSuministro.findByNumInscripcion").setLong("numInscripcion", num_inscripcion).uniqueResult();
            verificarSuministro(tbSuministro);
            suministroRecibosPendientes = new SuministroRecibosPendientes();
            tO_SuministroHeader = Utiles_Convert_Entidad_TO.convierteSuministroHeaderATO(tbSuministro);
            if (tO_SuministroHeader != null) {
                String cadenaCategoriasAbreviatVigente = beanBindingRecaudacionDAOLocal.obtenerCategoriasAbreviatVigenteSuministro(s, num_inscripcion);
                tO_SuministroHeader.setCadenaCategoriasAbreviatVigente(cadenaCategoriasAbreviatVigente);
                TbConexionAgua tbConexionAgua = tbSuministro.getTbConexionAgua();
                Parametro param;
                if (tbConexionAgua != null) {
                    param = Parametro.getSituacionConexion(tbConexionAgua.getIdSituacionConaguaT());
                    if (param != null) {
                        tO_SuministroHeader.setSituacionConeAgua(param.getDescripcion());
                    }
                } else {
                    tO_SuministroHeader.setSituacionConeAgua("NO PRESENTA");
                }
                TbConexionDesague tbConexionDesague = tbSuministro.getTbConexionDesague();
                if (tbConexionDesague != null) {
                    param = Parametro.getSituacionConexion(tbConexionDesague.getIdSituacionCodesaT());
                    if (param != null) {
                        tO_SuministroHeader.setSituacionConeDesague(param.getDescripcion());
                    }
                } else {
                    tO_SuministroHeader.setSituacionConeDesague("NO PRESENTA");
                }
            }

            suministroRecibosPendientes.setSuministroHeader(tO_SuministroHeader);
            listaRecibos = beanBindingRecaudacionDAOLocal.buscarRecibos_del_SuministroPendiente(s, num_inscripcion);
            listaNotas = beanBindingRecaudacionDAOLocal.buscarNotas_del_SuministroPendiente(s, num_inscripcion);
            listaNotasCobranza = beanBindingRecaudacionDAOLocal.buscarNotasCobranza_del_SuministroPendiente(s, num_inscripcion);
            for (TbReciboFacturacion recibof : listaRecibos) {
                pendientes.add(new SuministroDocumentosNegocio(num_inscripcion, recibof.getIdCorrRecfac(),
                        recibof.getReccolSerie(), recibof.getReccolCodigo(), recibof.getReccolVerificacion(),
                        Parametro.IdTipoDocumentoSustento_RF.getInt(), recibof.getTotalPendiente(), recibof.getIgvCalculado(), recibof.getRedondeo(),
                        recibof.getMesFacturacion(), recibof.getAnioFacturacion(),
                        new Fecha(recibof.getFechaEmision()).getFecha(), new Fecha(recibof.getFechaVencimiento()).getFecha()));
            }
            for (TbNota nota : listaNotas) {
                fact = nota.getTbReciboFacturacion();
                col = nota.getTbReciboColateral();
                if (col != null) {
                    Fecha fecCol = new Fecha(col.getFechaEmision());
                    anioFact = fecCol.getAnio();
                    mesFact = fecCol.getMes() + 1;
                } else {
                    if (fact == null) {
                        if(nota.getIdTipoNota()== Parametro.IdTipoNotaT_PAGO.getShort()){
                            throw new ExceptionRecaudacion("TIENE NOTA DE PAGO PENDIENTE. DEBE PRIMERO PAGAR LA NOTA");
                        }else{
                            Fecha fechaNota = new Fecha(nota.getFechaEmision());
                            anioFact = fechaNota.getAnio();
                            mesFact = fechaNota.getMes()+1;
                        }
                    }else{
                        anioFact = fact.getAnioFacturacion();
                        mesFact = fact.getMesFacturacion();
                    }
                }
                if (Parametro.getTipoNota(nota.getIdTipoNota()) == Parametro.IdTipoNotaT_DEBITO) {
                    pendientes.add(new SuministroDocumentosNegocio(num_inscripcion, nota.getIdCorrTbNota(),
                            nota.getNotaSerie(), nota.getNotaCodigo(), nota.getNotaVerificacion(),
                            Parametro.IdTipoDocumentoSustento_ND.getInt(), nota.getTotalNota(), nota.getIgvCalculado(), nota.getRedondeo(),
                            mesFact, anioFact, new Fecha(nota.getFechaEmision()).getFecha(), new Fecha(nota.getFechaVencimiento()).getFecha()));
                } else if (Parametro.getTipoNota(nota.getIdTipoNota()) == Parametro.IdTipoNotaT_CREDITO) {
                    pendientes.add(new SuministroDocumentosNegocio(num_inscripcion, nota.getIdCorrTbNota(),
                            nota.getNotaSerie(), nota.getNotaCodigo(), nota.getNotaVerificacion(),
                            Parametro.IdTipoDocumentoSustento_NC.getInt(), nota.getTotalNota().negate(), nota.getIgvCalculado(), nota.getRedondeo(),
                            mesFact, anioFact, new Fecha(nota.getFechaEmision()).getFecha(), new Fecha(nota.getFechaVencimiento()).getFecha()));
                }
            }
            Calendar calendario = Calendar.getInstance();
            for (TbNotaCobranza ncob : listaNotasCobranza) {
                calendario.setTime(ncob.getFechaEmision());
                Parametro parametroTipoOrigenNotaCobranza = Parametro.getTipoOrigenNotaCobranza(ncob.getIdTipoOrigenNotaCobranzaT());
                if (parametroTipoOrigenNotaCobranza != null) {
                    switch (parametroTipoOrigenNotaCobranza) {
                        case IdTipoOrigenNotaCobranza_REGULARIZACION_POR_SALDO_PENDIENTE:
                        case IdTipoOrigenNotaCobranza_REGULARIZACION_DE_REFINANCIAMIENTO:
                        case IdTipoOrigenNotaCobranza_ANULACION_PAGO_FAVOR:
                        case IdTipoOrigenNotaCobranza_TRASLADO_SALDO_CARGO:                        
                            pendientes.add(new SuministroDocumentosNegocio(num_inscripcion, ncob.getIdCorrNcob(),
                                    ncob.getNcobSerie(), ncob.getNcobCodigo(), ncob.getNcobVerificacion(),
                                    Parametro.IdTipoDocumentoSustento_NCOB.getInt(), ncob.getTotalPendiente(), BigDecimal.ZERO, ncob.getRedondeo(),
                                    calendario.get(Calendar.MONTH) + 1, calendario.get(Calendar.YEAR),
                                    new Fecha(ncob.getFechaEmision()).getFecha(), new Fecha().getFecha()
                            ));
                            break;
                        default:
                            pendientes.add(new SuministroDocumentosNegocio(num_inscripcion, ncob.getIdCorrNcob(),
                                    ncob.getNcobSerie(), ncob.getNcobCodigo(), ncob.getNcobVerificacion(),
                                    Parametro.IdTipoDocumentoSustento_NCOB.getInt(), ncob.getTotalPendiente().negate(), BigDecimal.ZERO, ncob.getRedondeo(),
                                    calendario.get(Calendar.MONTH) + 1, calendario.get(Calendar.YEAR),
                                    new Fecha(ncob.getFechaEmision()).getFecha(), new Fecha().getFecha()
                            ));
                            break;
                    }
                }
            }

            if (pendientes.isEmpty()) {
                throw new ExceptionRecaudacion("SUMINISTRO NO TIENE RECIBOS DE FACTURACIÓN PENDIENTES DE PAGO");
            } else {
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
            }
            suministroRecibosPendientes.setListaDocumentosNegocioPendientes(pendientes);
            TbSuministroAutorizacionPagoEspecial tbSuministroAutorizacionPagoEspecial = beanBindingRecaudacionDAOLocal.getTbSuministroAutorizacionPagoEspecial(s, num_inscripcion);
            Boolean flagPagarCualquierRecibo = null;
            Long idCorrSuministroAutorizacionPagoEspecial = null;
            if (tbSuministroAutorizacionPagoEspecial != null) {
                Date now = Calendar.getInstance().getTime();
                Calendar fechaAutorizacon = Calendar.getInstance();
                fechaAutorizacon.setTime(new Fecha(tbSuministroAutorizacionPagoEspecial.getFechaAutorizacion()).getDate());
                fechaAutorizacon.add(Calendar.DATE, 1);
                if (now.after(fechaAutorizacon.getTime())) {
                    flagPagarCualquierRecibo = false;
                    idCorrSuministroAutorizacionPagoEspecial = null;
                } else {
                    flagPagarCualquierRecibo = !tbSuministroAutorizacionPagoEspecial.getFlagAutorizacionUsada();
                    idCorrSuministroAutorizacionPagoEspecial = tbSuministroAutorizacionPagoEspecial.getIdCorrSuministroAutorizacionPagoEspecial();
                }
            }
            suministroRecibosPendientes.setFlagPagarCualquierRecibo(flagPagarCualquierRecibo);
            suministroRecibosPendientes.setIdCorrSuministroAutorizacionPagoEspecial(idCorrSuministroAutorizacionPagoEspecial);

        } catch (Exception e) {
            throw e;
        } finally {
            Sesion.cerrarSession(s);
        }
        return suministroRecibosPendientes;
    }

    private void verificarSuministro(TbSuministro tbSuministro) throws ExceptionAdministrarSuministro {
        if (tbSuministro == null) {
            throw new ExceptionRecaudacion("SUMINISTRO NO ENCONTRADO");
        }
        if (!tbSuministro.getHabilitado()) {
            throw new ExceptionRecaudacion("EL SUMINISTRO : " + tbSuministro.getNumInscripcion() + " SE ENCUENTRA ANULADO");
        }
    }

    @Override
    public synchronized void generarTicketsDepositos(Date fechaRecaudacion, List<TO_OficinaCars> listOficinasCars) throws Exception {
        Session s = null;
        Transaction tx = null;
        String idUsuario;
        TbSupervisor tbSupervisor;
        TbUsuario usuario = servicioUsuario.getUsuario();
        List<TbDepositosComerciales> listaDepositos;
        if (usuario != null) {
            idUsuario = usuario.getIdUsuario();
            try {
                s = Sesion.getSesionComercial();
                tbSupervisor = tbSupervisorFacadeLocal.buscar(s, idUsuario);
                if (tbSupervisor != null && tbSupervisor.getFlagHabilitado()) {
                    TbOficinaRecaudacion oficina = tbSupervisor.getTbOficinaRecaudacion();
                    if (oficina != null) {
                        listaDepositos = getDepositosComercialesAGenerar(idUsuario, oficina, fechaRecaudacion, listOficinasCars);
                        tx = s.beginTransaction();
                        tx.begin();
                        for (TbDepositosComerciales deposito : listaDepositos) {
                            s.save(deposito);
                        }
                        tx.commit();
                    } else {
                        throw new ExceptionRecaudacion("LA OFICINA NO SE ENCUENTRA REGISTRADA");
                    }
                } else {
                    throw new ExceptionRecaudacion("PARA GENERAR TICKETS DE DEP&Oacute;SITOS DEBE SER SUPERVISOR O NO EST&Aacute; HABILITADO");
                }
            } catch (ExceptionComercial e) {
                verlog.warn(e.getMessage());
                if (tx != null) {
                    tx.rollback();
                }
                throw e;
            } catch (RuntimeException e) {
                verlog.warn(e.getMessage(), e);
                if (tx != null) {
                    tx.rollback();
                }
                throw e;
            } finally {
                Sesion.cerrarSession(s);
            }
        } else {
            throw new ExceptionRecaudacion("NO SE HA PODIDO IDENTIFICAR AL USUARIO");
        }
    }

    private List<TbDepositosComerciales> getDepositosComercialesAGenerar(String idUsuarioGeneracion, TbOficinaRecaudacion tbOficinaRecaudacion, Date fechaRecaudacion, List<TO_OficinaCars> listOficinasCars) {
        List<TbDepositosComerciales> listaDepositos = new ArrayList<TbDepositosComerciales>();
        TbDepositosComerciales deposito;
        for (TO_OficinaCars ofinCars : listOficinasCars) {
            for (int i = 0; i < ofinCars.getCantidad(); i++) {
                deposito = new TbDepositosComerciales();
                deposito.setFechaGeneracion(new Date());
                deposito.setIdUsuarioGeneracion(idUsuarioGeneracion);
                deposito.setIdEstadoDepositoComercialT(Parametro.idEstadoDepositoComercialT_GENERADO.getInt());
                deposito.setTbOficinaRecaudacion(tbOficinaRecaudacion);
                deposito.setFechaRecaudacion(fechaRecaudacion);
                deposito.setTbCars(ofinCars.getEsCars() ? new TbCars(ofinCars.getIdOficinaCars()) : null);
                listaDepositos.add(deposito);
            }
        }
        return listaDepositos;
    }

    @Override
    public List<TO_TicketDeposito> obtenerTicketDepositoGenerados() throws Exception {
        Session s = null;
        List<TO_TicketDeposito> lTickets = null;
        List<TbDepositosComerciales> lDepositos;
        TbUsuario usuario = servicioUsuario.getUsuario();
        if (usuario != null) {
            String idUsuario = usuario.getIdUsuario();
            try {
                s = Sesion.getSesionComercial();
                TbSupervisor tbSupervisor = tbSupervisorFacadeLocal.buscar(s, idUsuario);
                if (tbSupervisor != null && tbSupervisor.getFlagHabilitado()) {
                    lDepositos = s.createCriteria(TbDepositosComerciales.class).add(Restrictions.eq("tbOficinaRecaudacion", tbSupervisor.getTbOficinaRecaudacion()))
                            .add(Restrictions.eq("idEstadoDepositoComercialT", Long.parseLong(Parametro.idEstadoDepositoComercialT_GENERADO.getVal())))
                            .addOrder(Order.asc("fechaRecaudacion")).addOrder(Order.asc("idCorrDepositosComerciales"))
                            .list();
                    if (lDepositos != null && !lDepositos.isEmpty()) {
                        TO_TicketDeposito toTicket;
                        TbUsuario tbUsuario;
                        lTickets = new ArrayList<TO_TicketDeposito>();
                        TbCars tbCars;
                        for (TbDepositosComerciales tdc : lDepositos) {
                            toTicket = new TO_TicketDeposito();
                            tbUsuario = servicioUsuario.getUsuario(tdc.getIdUsuarioGeneracion());
                            tbCars = tdc.getTbCars();
                            toTicket.setIdCorrTicketDeposito(tdc.getIdCorrDepositosComerciales());
                            toTicket.setIdUsuarioGeneracion(tdc.getIdUsuarioGeneracion());
                            toTicket.setFechaGeneracion(new Fecha(tdc.getFechaGeneracion(), Fecha.DATE_FORMAT_DATETIME_12HOURS).getFecha());
                            toTicket.setUsuarioGeneracion(Funciones.getNombreCompletoApellidosNombre(tbUsuario.getNombres(), tbUsuario.getApellidoPaterno(), tbUsuario.getApellidoMaterno()));
                            toTicket.setFechaRecaudacion(new Fecha(tdc.getFechaRecaudacion()).getFecha());
                            toTicket.setOficinaCars(tbCars != null ? tbCars.getNombre() : tdc.getTbOficinaRecaudacion().getDescripcion());
                            lTickets.add(toTicket);
                        }
                    }
                }
            } catch (ExceptionComercial e) {
                verlog.warn(e.getMessage());
                throw e;
            } catch (RuntimeException e) {
                verlog.warn(e.getMessage(), e);
                throw e;
            } finally {
                Sesion.cerrarSession(s);
            }
        } else {
            throw new ExceptionRecaudacion("NO SE HA PODIDO IDENTIFICAR AL USUARIO");
        }
        return lTickets;
    }

    @Override
    public synchronized String marcarRecaudacionParaDeposito(List<TO_RecaudacionDeposito> lRecDeposito, Boolean soloEfectivo) throws Exception {
        String idsTickets = "";
        Session s = null;
        Transaction tx = null;
        TbUsuario usuario;
        List<RecaudacionDeposito> lRecPendiente;
        TbDepositosComerciales deposito;
        try {
            usuario = servicioUsuario.getUsuario();
            if (usuario != null) {
                s = Sesion.getSesionComercial();
                TbRecaudador recaudador = tbRecaudadorFacadeLocal.buscar(s, usuario.getIdUsuario());
                if (recaudador != null && recaudador.isFlagHabilitado()) {
                    lRecPendiente = s.getNamedQuery("RecaudacionDeposito.getRecaudacionPendienteDeposito").setString("v_dni_recaudador", usuario.getIdUsuario()).setBoolean("v_solo_efectivo", soloEfectivo).list();
                    validarMontosAMArcarParaDeposito(lRecDeposito, lRecPendiente);
                    tx = s.beginTransaction();
                    tx.begin();
                    Date fecRecaudacion;
                    for (TO_RecaudacionDeposito tord : lRecDeposito) {
                        deposito = tbDepositosComercialesFacadeLocal.find(s, tord.getIdCorrTicket());
                        validarTicketDeposito(deposito, tord.getIdCorrTicket(), recaudador, new Fecha(tord.getFecha()).getDate());
                        fecRecaudacion = new Fecha(tord.getFecha()).getDate();
                        guardarDetallesDepositoRemito(s, deposito, tord.getListaDetalles(), usuario.getIdUsuario(), fecRecaudacion);
                        marcarRecaudacionADepositar(s, deposito, usuario.getIdUsuario(), fecRecaudacion, soloEfectivo);
                        idsTickets += (idsTickets.isEmpty()) ? deposito.getIdCorrDepositosComerciales() : "," + deposito.getIdCorrDepositosComerciales();
                    }
                    tx.commit();
                } else {
                    throw new ExceptionRecaudacion("USTED NO SE ENCUENTRA REGISTRADO COMO RECAUDADOR O NO EST&Aacute; HABILITADO");
                }
            } else {
                throw new ExceptionRecaudacion("NO SE HA PODIDO IDENTIFICAR AL USUARIO");
            }
        } catch (ExceptionComercial e) {
            verlog.warn(e.getMessage());
            if (tx != null) {
                tx.rollback();
            }
            throw e;
        } catch (RuntimeException e) {
            verlog.warn(e.getMessage(), e);
            if (tx != null) {
                tx.rollback();
            }
            throw e;
        } finally {
            Sesion.cerrarSession(s);
        }
        return idsTickets;
    }

    public void validarMontosAMArcarParaDeposito(List<TO_RecaudacionDeposito> lRecDeposito, List<RecaudacionDeposito> lRecPendiente) throws Exception {
        TO_RecaudacionDeposito tord;
        RecaudacionDeposito rd;
        BigDecimal diferencia;
        if (lRecPendiente != null && !lRecPendiente.isEmpty()) {
            if (lRecDeposito.size() == lRecPendiente.size()) {
                for (int i = 0; i < lRecDeposito.size(); i++) {
                    tord = lRecDeposito.get(i);
                    rd = lRecPendiente.get(i);
                    Calendar fi = new GregorianCalendar(), ff = new GregorianCalendar();
                    fi.setTime(new Fecha(tord.getFecha()).getDate());
                    ff.setTime(rd.getFecha());
                    if (!Fecha.fechasIguales(fi, ff)) {
                        throw new ExceptionRecaudacion("NO SE PUEDE MARCAR RECAUDACI&Oacute;N DEL D&Iacute;A " + tord.getFecha());
                    }
                    diferencia = (tord.getMontoTotal().subtract(rd.getMonto())).abs();
                    if (diferencia.compareTo(new BigDecimal("0.05")) >= 0)/*EL TOTAL NO PUEDE DIFERIR EN MAYOR A 5 CENTIMOS*/ {
                        throw new ExceptionRecaudacion("EL TOTAL DE LA RECAUDACI&Oacute;N DEL D&Iacute;A " + tord.getFecha() + " NO COINCIDE CON EL MONTO A DEPOSITAR. POR FAVOR VUELVA A CARGAR EL FORMULARIO.");
                    }
                }
            } else {
                throw new ExceptionRecaudacion("LA RECAUDACI&Oacute;N A MARCAR NO COINCIDE CON LA RECAUDACI&Oacute;N PENDIENTE");
            }
        } else {
            throw new ExceptionRecaudacion("ESTIMADO RECAUDADOR NO TIENE RECAUDACI&Oacute;N PENDIENTE PARA DEPOSITAR");
        }
    }

    private void marcarRecaudacionADepositar(Session s, TbDepositosComerciales deposito, String dniRecaudador, Date fechaRec, Boolean soloEfectivo) {
        Query query;
        if (soloEfectivo) {
            query = s.createQuery("SELECT t FROM TbRecaudacionDiaria t WHERE t.dniRecaudador = :dniRecaudador and t.fecha = :fecha and t.tbDepositosComerciales is null and t.tbTipoPagoRecibo.idCorrTipoPagoRecibo = :tipoPagoEfectivo")
                    .setString("dniRecaudador", dniRecaudador).setDate("fecha", fechaRec).setInteger("tipoPagoEfectivo", Parametro.idTipoPagoRecibo_DINERO_EN_EFECTIVO.getInt());
        } else {
            query = s.createQuery("SELECT t FROM TbRecaudacionDiaria t WHERE t.dniRecaudador = :dniRecaudador and t.fecha = :fecha and t.tbDepositosComerciales is null")
                    .setString("dniRecaudador", dniRecaudador).setDate("fecha", fechaRec);
        }
        List<TbRecaudacionDiaria> recaudacionDepositar = query.list();
        for (TbRecaudacionDiaria recaudacion : recaudacionDepositar) {
            recaudacion.setTbDepositosComerciales(deposito);
            s.update(recaudacion);
        }
    }

    private void guardarDetallesDepositoRemito(Session s, TbDepositosComerciales deposito, List<TO_RecaudacionDepositoDetalle> lRDDetalles, String dniRecaudador, Date fecRecaudacion) {
        TbDepositosComercialesRemitoDetalle tdcrd;
        int cantidad;
        Parametro idTipoDenMon;
        List<TbCheque> pagosCheques;
        for (TO_RecaudacionDepositoDetalle tordd : lRDDetalles) {
            if (Parametro.idTipoPagoRecibo_DINERO_EN_EFECTIVO.compare(tordd.getIdTipoPago()) && !tordd.getDetalle().isEmpty() && (cantidad = Integer.parseInt(tordd.getDetalle())) > 0) {
                idTipoDenMon = Parametro.getTipoDenominacionMoneda(tordd.getIdTipoMoneda());
                tdcrd = new TbDepositosComercialesRemitoDetalle();
                tdcrd.setIdDenominacionMonedaT(tordd.getIdTipoMoneda());
                tdcrd.setCantidad(cantidad);
                tdcrd.setMontoTotalDenominacionNuevoSol(new BigDecimal(tordd.getDetalle()).multiply(new BigDecimal(idTipoDenMon.getAbreviatura())));
                tdcrd.setIdRecaudador(dniRecaudador);
                tdcrd.setTbDepositosComerciales(deposito);
                tdcrd.setTieneVoucher(false);
                tdcrd.setFechaAsignacionMarcacionRecaudador(new Fecha().getDate());
                s.save(tdcrd);
            } else if (Parametro.idTipoPagoRecibo_CHEQUE.compare(tordd.getIdTipoPago())) {
                pagosCheques = s.createSQLQuery("SELECT coalesce(tck.id_corr_cheque,rds.id_corr_cheque) \"idCorrCheque\", coalesce(tck.monto,0)+coalesce(rds.monto,0) monto from ("
                        + "SELECT id_corr_cheque, sum(monto_recaudado) monto FROM tb_recaudacion_diaria "
                        + "WHERE dni_recaudador = :dni_recaudador and id_corr_tipo_pago_recibo = :id_tipo_pago AND fecha = :fecha_recaudacion and id_corr_depositos_comerciales is null "
                        + "GROUP BY id_corr_cheque) tck "
                        + "FULL JOIN (SELECT rds.id_corr_cheque, sum(rds.monto_utilizado) monto FROM ("
                        + "	SELECT id_corr_ticket FROM tb_recaudacion_diaria "
                        + "	WHERE dni_recaudador = :dni_recaudador and fecha = :fecha_recaudacion and id_corr_tipo_pago_recibo = :id_tipo_pago_pm and id_corr_depositos_comerciales is null "
                        + "	GROUP BY id_corr_ticket) tck "
                        + "	INNER JOIN tb_recaudacion_diaria_sustento rds on tck.id_corr_ticket = rds.id_corr_recaudacion_diaria "
                        + "	WHERE rds.id_corr_tipo_pago_recibo = :id_tipo_pago GROUP BY rds.id_corr_cheque) rds "
                        + "on tck.id_corr_cheque = rds.id_corr_cheque").addScalar("idCorrCheque", StandardBasicTypes.LONG).addScalar("monto", StandardBasicTypes.BIG_DECIMAL)
                        .setString("dni_recaudador", dniRecaudador).setLong("id_tipo_pago", Parametro.idTipoPagoRecibo_CHEQUE.getLong())
                        .setDate("fecha_recaudacion", fecRecaudacion).setLong("id_tipo_pago_pm", Parametro.idTipoPagoRecibo_PAGO_MIXTO.getLong())
                        .setResultTransformer(Transformers.aliasToBean(TbCheque.class))
                        .list();
                if (pagosCheques != null && !pagosCheques.isEmpty()) {
                    for (TbCheque ch : pagosCheques) {
                        tdcrd = new TbDepositosComercialesRemitoDetalle();
                        tdcrd.setIdDenominacionMonedaT(Parametro.idDenominacionMonedaT_CHEQUE.getVal());
                        tdcrd.setCantidad(1);/*Para cheques siempre sera UNO*/

                        tdcrd.setMontoTotalDenominacionNuevoSol(ch.getMonto());
                        tdcrd.setTbCheque(ch);
                        tdcrd.setIdRecaudador(dniRecaudador);
                        tdcrd.setTbDepositosComerciales(deposito);
                        tdcrd.setTieneVoucher(false);
                        tdcrd.setFechaAsignacionMarcacionRecaudador(new Fecha().getDate());
                        s.save(tdcrd);
                    }
                }
            }
        }
    }

    private boolean tieneCuotasCanceladasConvenio(Collection<TbConvenioCuotas> lCuotas) {
        boolean tiene = false;
        for (TbConvenioCuotas cc : lCuotas) {
            if (Parametro.IdEstadoCuotaConvenioT_CANCELADA.compare(cc.getIdEstadoCuotaT())) {
                tiene = true;
                break;
            }
        }
        return tiene;
    }

    /**
     * *
     * Metodo que retorna la recaudación pendiente de depositar. En caso el
     *
     * @param soloEfectivo es TRUE sólo es consideradao el TIPO DE PAGO: DINEERO
     * EN EFECTIVO
     *
     * @param dniRecaudador
     * @return
     * @throws Exception
     */
    @Override
    public List<TO_RecaudacionDeposito> buscarRecaudacionPendienteDeposito(String dniRecaudador, Boolean soloEfectivo) throws Exception {
        List<RecaudacionDeposito> lRecPendiente;
        List<TO_RecaudacionDeposito> lToRecPendiente = null;
        List<TO_RecaudacionDepositoDetalle> lToDetalles;
        TO_RecaudacionDeposito tord;
        TO_RecaudacionDepositoDetalle todet;
        BigDecimal montoTotal;
        Session s = null;
        try {
            s = Sesion.getSesionComercial();
            lRecPendiente = s.getNamedQuery("RecaudacionDeposito.getRecaudacionPendienteDeposito").setString("v_dni_recaudador", dniRecaudador).setBoolean("v_solo_efectivo", soloEfectivo).list();
            if (lRecPendiente != null && !lRecPendiente.isEmpty()) {
                lToRecPendiente = new ArrayList<TO_RecaudacionDeposito>();
                for (RecaudacionDeposito rd : lRecPendiente) {
                    montoTotal = BigDecimal.ZERO;
                    tord = new TO_RecaudacionDeposito();
                    tord.setFecha(new Fecha(rd.getFecha()).getFecha());
                    lToDetalles = new ArrayList<TO_RecaudacionDepositoDetalle>();
                    /*DETALLES DE DEPOSITO PENDIENTE DINERO EN EFECTIVO*/
                    BigDecimal totalEfectivo = (BigDecimal) s.createSQLQuery("SELECT f_getmontorecaudadoxtipopago(?,?,?,?)").setString(0, dniRecaudador).setDate(1, rd.getFecha()).setInteger(2, Parametro.idTipoPagoRecibo_DINERO_EN_EFECTIVO.getInt()).setBoolean(3, soloEfectivo)
                            .uniqueResult();
                    if (totalEfectivo != null && totalEfectivo.compareTo(BigDecimal.ZERO) != 0) {
                        List<Parametro> lBillMon = Parametro.getListaTipoDenominacionMonedaEfectivo();
                        for (Parametro ot : lBillMon) {
                            todet = new TO_RecaudacionDepositoDetalle();
                            todet.setIdTipoPago(Parametro.idTipoPagoRecibo_DINERO_EN_EFECTIVO.getVal());
                            todet.setTipoPago(Parametro.idTipoPagoRecibo_DINERO_EN_EFECTIVO.getDescripcion());
                            todet.setMonto(totalEfectivo);
                            todet.setIdTipoMoneda(ot.getVal());
                            todet.setTipoMoneda(ot.getAbreviatura());
                            lToDetalles.add(todet);
                        }
                        montoTotal = montoTotal.add(Funciones.redondeaEfectivoDeposito(totalEfectivo));
                    }
                    if (!soloEfectivo) {
                        /*DETALLES CHEQUES*/
                        BigDecimal totalCheques = (BigDecimal) s.createSQLQuery("SELECT f_getmontorecaudadoxtipopago(?,?,?)").setString(0, dniRecaudador).setDate(1, rd.getFecha()).setInteger(2, Parametro.idTipoPagoRecibo_CHEQUE.getInt())
                                .uniqueResult();
                        if (totalCheques != null && totalCheques.compareTo(BigDecimal.ZERO) != 0) {
                            todet = new TO_RecaudacionDepositoDetalle();
                            todet.setIdTipoPago(Parametro.idTipoPagoRecibo_CHEQUE.getVal());
                            todet.setTipoPago(Parametro.idTipoPagoRecibo_CHEQUE.getDescripcion());
                            todet.setMonto(totalCheques);
                            todet.setTipoMoneda("CHEQUES DE GERENCIA");
                            lToDetalles.add(todet);
                            montoTotal = montoTotal.add(totalCheques);
                        }
                        /*DETALLES TRANSFERENCIAS*/
                        BigDecimal totalTransferencias = (BigDecimal) s.createSQLQuery("SELECT f_getmontorecaudadoxtipopago(?,?,?)").setString(0, dniRecaudador).setDate(1, rd.getFecha()).setInteger(2, Parametro.idTipoPagoRecibo_TRANSFERENCIA_ELECTRONICA.getInt())
                                .uniqueResult();
                        if (totalTransferencias != null && totalTransferencias.compareTo(BigDecimal.ZERO) != 0) {
                            todet = new TO_RecaudacionDepositoDetalle();
                            todet.setIdTipoPago(Parametro.idTipoPagoRecibo_TRANSFERENCIA_ELECTRONICA.getVal());
                            todet.setTipoPago(Parametro.idTipoPagoRecibo_TRANSFERENCIA_ELECTRONICA.getDescripcion());
                            todet.setMonto(totalTransferencias);
                            todet.setTipoMoneda("TRANSFERENCIAS ELECTRÓNICAS");
                            lToDetalles.add(todet);
                            montoTotal = montoTotal.add(totalTransferencias);
                        }
                        /*TARJETAS ELECTRONICAS*/
                        BigDecimal totalVisa = (BigDecimal) s.createSQLQuery("SELECT f_getmontorecaudadoxtipopago(?,?,?)").setString(0, dniRecaudador).setDate(1, rd.getFecha()).setInteger(2, Parametro.idTipoPagoRecibo_TARJETA_VISA.getInt())
                                .uniqueResult();
                        BigDecimal totalMastercard = (BigDecimal) s.createSQLQuery("SELECT f_getmontorecaudadoxtipopago(?,?,?)").setString(0, dniRecaudador).setDate(1, rd.getFecha()).setInteger(2, Parametro.idTipoPagoRecibo_TARJETA_MASTERCARD.getInt())
                                .uniqueResult();
                        if (totalVisa.add(totalMastercard).compareTo(BigDecimal.ZERO) != 0) {
                            todet = new TO_RecaudacionDepositoDetalle();
                            todet.setIdTipoPago(Parametro.idTipoPagoRecibo_TARJETA_VISA.getVal());
                            todet.setTipoPago(Parametro.idTipoPagoRecibo_TARJETAS_ELECTRONICAS.getDescripcion());
                            todet.setMonto(totalVisa);
                            todet.setTipoMoneda(Parametro.idTipoPagoRecibo_TARJETA_VISA.getDescripcion());
                            lToDetalles.add(todet);
                            todet = new TO_RecaudacionDepositoDetalle();
                            todet.setIdTipoPago(Parametro.idTipoPagoRecibo_TARJETA_MASTERCARD.getVal());
                            todet.setTipoPago(Parametro.idTipoPagoRecibo_TARJETAS_ELECTRONICAS.getDescripcion());
                            todet.setMonto(totalMastercard);
                            todet.setTipoMoneda(Parametro.idTipoPagoRecibo_TARJETA_MASTERCARD.getDescripcion());
                            lToDetalles.add(todet);
                            montoTotal = montoTotal.add(totalVisa).add(totalMastercard);
                        }
                        /*COMPROBANTE CAJA EGRESOS*/
                        //Por programar
                    }
                    tord.setListaDetalles(lToDetalles);
                    tord.setMontoTotal(montoTotal);
                    lToRecPendiente.add(tord);
                }
            } else {
                throw new ExceptionRecaudacion("USTED NO TIENE RECAUDACI&Oacute;N PENDIENTE POR DEPOSITAR");
            }
        } finally {
            Sesion.cerrarSession(s);
        }
        return lToRecPendiente;
    }

    @Override
    public synchronized TO_TicketDeposito buscarTicketDeposito(Long idCorrTicket, Date fechaRecaudacion) throws Exception {
        Session s = null;
        TbDepositosComerciales depCom;
        TO_TicketDeposito tdep = null;
        TbRecaudador tbRecaudador;
        TbUsuario tbUsuario;
        try {
            tbUsuario = servicioUsuario.getUsuario();
            if (tbUsuario != null) {
                s = Sesion.getSesionComercial();
                tbRecaudador = tbRecaudadorFacadeLocal.buscar(s, tbUsuario.getIdUsuario());
                if (tbRecaudador != null && tbRecaudador.isFlagHabilitado()) {
                    depCom = tbDepositosComercialesFacadeLocal.find(s, idCorrTicket);
                    validarTicketDeposito(depCom, idCorrTicket, tbRecaudador, fechaRecaudacion);
                    tdep = new TO_TicketDeposito();
                    tdep.setIdCorrTicketDeposito(depCom.getIdCorrDepositosComerciales());
                } else {
                    throw new ExceptionRecaudacion("RECAUDADOR NO SE ENCUENTRA REGISTRADO O NO ESTA HABILITADO");
                }
            } else {
                throw new ExceptionRecaudacion("NO SE HA PODIDO IDENTIFICAR AL USUARIO");
            }
        } catch (ExceptionComercial e) {
            verlog.warn(e.getMessage());
            throw e;
        } catch (RuntimeException e) {
            verlog.warn(e.getMessage(), e);
            throw e;
        } finally {
            Sesion.cerrarSession(s);
        }
        return tdep;
    }

    private void validarTicketDeposito(TbDepositosComerciales tdc, Long idCorrTicket, TbRecaudador tbRecaudador, Date fechaRecaudacion) throws Exception {
        TbOficinaRecaudacion ofRecaudador = tbRecaudador.getTbOficinaRecaudacion();
        if (tdc != null) {
            Parametro idEstadoDepComT = Parametro.getEstadoDepositoComercial(String.valueOf(tdc.getIdEstadoDepositoComercialT()));
            if (!tdc.getTbOficinaRecaudacion().equals(ofRecaudador)) {
                throw new ExceptionRecaudacion("EL TICKET DE DEP&Oacute;SITO NUM. " + tdc.getIdCorrDepositosComerciales() + " NO PERTENECE A SU OFICINA DE RECAUDACI&Oacute;N");
            }
            if (!Parametro.idEstadoDepositoComercialT_GENERADO.compare(idEstadoDepComT.getVal())) {
                throw new ExceptionRecaudacion("EL TICKET DE DEP&Oacute;SITO NUM. " + tdc.getIdCorrDepositosComerciales() + " SE ENCUENTRA EN ESTADO " + idEstadoDepComT.getDescripcion());
            }
            Calendar fTicket = new GregorianCalendar();
            fTicket.setTime(tdc.getFechaRecaudacion());
            Calendar fRecaudacion = new GregorianCalendar();
            fRecaudacion.setTime(fechaRecaudacion);
            if (!Fecha.fechasIguales(fTicket, fRecaudacion)) {
                throw new ExceptionRecaudacion("EL TICKET DE DEP&Oacute;SITO NUM. " + tdc.getIdCorrDepositosComerciales() + " NO EST&Aacute; ASIGNADO PARA LA RECAUDACI&Oacute;N DEL D&Iacute;A " + new Fecha(fechaRecaudacion).getFecha());
            }
//            Collection<TbDepositosComercialesRemitoDetalle> listaDetalleMarcado = tdc.getTbDepositosComercialesRemitoDetalleCollection();
//            for (TbDepositosComercialesRemitoDetalle detalle : listaDetalleMarcado) {
//                if (detalle.getIdRecaudador().equals(tbRecaudador.getTbRecaudadorPK().getDniRecaudador()) && detalle.getTbDepositosComerciales().equals(tdc) && !detalle.getIdDenominacionMonedaT().equals(Parametro.idDenominacionMonedaT_CHEQUE.getVal())) {
//                    throw new ExceptionRecaudacion("EL TICKET DE DEP&Oacute;SITO NUM. " + tdc.getIdCorrDepositosComerciales() + " YA HA SIDO USADO POR USUARIO " + tbRecaudador.getTbRecaudadorPK().getDniRecaudador() + " - " + tbRecaudador.getNombres());
//                }
//            }
            /*VALIDAR SI EL TICKET PERTENECE A UN CARS*/
            TbCars tbCars = tdc.getTbCars();
            if (tbRecaudador.getFlagCars()) {
                TbCars carsRecaudador = tbRecaudador.getTbCars();
                if (tbCars == null) {
                    throw new ExceptionRecaudacion("EL TICKET DE DEP&Oacute;SITO NUM. " + tdc.getIdCorrDepositosComerciales() + " NO EST&Aacute; ASIGNADO PARA UN CARS");
                }
                if (carsRecaudador == null) {
                    throw new ExceptionRecaudacion("RECAUDADOR " + tbRecaudador.getNombres() + " NO EST&Aacute; ASIGNADO A UN CARS");
                }
                if (!tbCars.equals(carsRecaudador)) {
                    throw new ExceptionRecaudacion("EL TICKET DE DEP&Oacute;SITO NUM. " + tdc.getIdCorrDepositosComerciales() + " NO PERTENECE AL CARS " + carsRecaudador.getNombre());
                }
            } else {
                if (tbCars != null) {
                    throw new ExceptionRecaudacion("EL TICKET DE DEP&Oacute;SITO NUM. " + tdc.getIdCorrDepositosComerciales() + " EST&Aacute; ASIGNADO PARA EL CARS " + tbCars.getNombre());
                }
            }
        } else {
            throw new ExceptionRecaudacion("NO EXISTE TICKET DE DEP&Oacute;SITO NUM. " + idCorrTicket);
        }
    }

    @Override
    public List<TO_DepositoRemito> obtenerDepositosARegistrarVouchers(Date fecRecaudacion) throws Exception {
        Session s = null;
        List<TO_DepositoRemito> lDepositos = null;
        TbUsuario usuario = servicioUsuario.getUsuario();
        if (usuario != null) {
            String idUsuario = usuario.getIdUsuario();
            try {
                s = Sesion.getSesionComercial();
                TbSupervisor tbSupervisor = tbSupervisorFacadeLocal.buscar(s, idUsuario);
                if (tbSupervisor != null && tbSupervisor.getFlagHabilitado()) {
                    lDepositos = s.createSQLQuery("select * from sp_rec_getdepositosaregistrarvouchers(:p_id_oficina, :p_fec_recaudacion)")
                            .addScalar("idCorrTicket", StandardBasicTypes.LONG).addScalar("idCorrCheque", StandardBasicTypes.LONG)
                            .addScalar("codigoCheque", StandardBasicTypes.STRING).addScalar("descTipoPago", StandardBasicTypes.STRING)
                            .addScalar("monto", StandardBasicTypes.BIG_DECIMAL).addScalar("descOficinaCars", StandardBasicTypes.STRING)
                            .setLong("p_id_oficina", tbSupervisor.getTbOficinaRecaudacion().getIdCorrOficinaRecaudacion())
                            .setDate("p_fec_recaudacion", fecRecaudacion)
                            .setResultTransformer(Transformers.aliasToBean(TO_DepositoRemito.class)).list();
                } else {
                    throw new ExceptionRecaudacion("SUPERVISOR NO SE ENCUENTRA REGISTRADO O NO EST&Aacute; HABILITADO");
                }
            } catch (ExceptionComercial e) {
                verlog.warn(e.getMessage());
                throw e;
            } catch (RuntimeException e) {
                verlog.warn(e.getMessage(), e);
                throw e;
            } finally {
                Sesion.cerrarSession(s);
            }
        } else {
            throw new ExceptionRecaudacion("NO SE HA PODIDO IDENTIFICAR AL USUARIO");
        }
        return lDepositos;
    }

    @Override
    public synchronized void registrarVouchersDeposito(Long idCorrTicket, String codigoCheque, List<TO_Voucher> lVouchers) throws Exception {
        Session s = null;
        Transaction tx = null;
        TbDepositosComercialesVouchersBancarios tbVoucher;
        TbCheque tbCheque;
        TbDepositosComerciales depositoComercial;
        TbBancoEmpresa banco;
        TbUsuario usuario = servicioUsuario.getUsuario();
        List<TbDepositosComercialesRemitoDetalle> listRemito;
        Boolean esCheque;
        if (usuario != null) {
            String idUsuario = usuario.getIdUsuario();
            try {
                s = Sesion.getSesionComercial();
                TbSupervisor tbSupervisor = tbSupervisorFacadeLocal.buscar(s, idUsuario);
                if (tbSupervisor != null && tbSupervisor.getFlagHabilitado()) {
                    tx = s.getTransaction();
                    tx.begin();
                    depositoComercial = tbDepositosComercialesFacadeLocal.find(s, idCorrTicket);
                    validarDepositoRegistroVoucher(depositoComercial, idCorrTicket);
                    listRemito = new ArrayList<TbDepositosComercialesRemitoDetalle>(depositoComercial.getTbDepositosComercialesRemitoDetalleCollection());
                    esCheque = (codigoCheque != null && !codigoCheque.isEmpty());
                    tbCheque = esCheque ? tbChequeFacadeLocal.buscarXCodChequeGenAndTCheque(s, codigoCheque, Parametro.idTipoChequeTransferenciaT_CHEQUE.getVal()) : null;
                    verificarMontoVouchersParaDeposito(lVouchers, listRemito, esCheque, tbCheque);
                    for (TO_Voucher voucher : lVouchers) {
                        banco = tbBancoEmpresaFacadeLocal.find(s, voucher.getIdCorrBanco());
                        validarBancoRegistroVoucher(banco, voucher.getIdCorrBanco());
                        tbVoucher = generarVoucherDeposito(voucher, depositoComercial, banco, tbCheque, idUsuario);
                        s.save(tbVoucher);
                    }
                    actualizarDetallesRemitoTieneVoucher(s, listRemito, esCheque, tbCheque);
                    actualizarDepositoComercialEnRegistroVouchers(s, depositoComercial, idUsuario, listRemito);
                    tx.commit();
                } else {
                    throw new ExceptionRecaudacion("SUPERVISOR NO SE ENCUENTRA REGISTRADO O NO EST&Aacute; HABILITADO");
                }
            } catch (ExceptionComercial e) {
                verlog.warn(e.getMessage());
                if (tx != null) {
                    tx.rollback();
                }
                throw e;
            } catch (RuntimeException e) {
                verlog.warn(e.getMessage(), e);
                if (tx != null) {
                    tx.rollback();
                }
                throw e;
            } finally {
                Sesion.cerrarSession(s);
            }
        } else {
            throw new ExceptionRecaudacion("NO SE HA PODIDO IDENTIFICAR AL USUARIO");
        }
    }

    private void actualizarDepositoComercialARemito(Session s, TbDepositosComerciales depositoComercial, String idUsuario) {
        depositoComercial.setIdEstadoDepositoComercialT(Parametro.idEstadoDepositoComercialT_REMITIDO.getLong());
        depositoComercial.setIdUsuarioRemito(idUsuario);
        depositoComercial.setFechaRemito(new Fecha().getDate());
        s.update(depositoComercial);
    }

    private void validarTicketDepositoARemitir(TbDepositosComerciales deposito, Long idCorrTicket) {
        if (deposito == null) {
            throw new ExceptionRecaudacion("TICKET DE DEP&Oacute;SITO NUM. " + idCorrTicket + " NO EXISTE.");
        }
        Parametro idEstadoDepComT = Parametro.getEstadoDepositoComercial(String.valueOf(deposito.getIdEstadoDepositoComercialT()));
        if (!Parametro.idEstadoDepositoComercialT_GENERADO.compare(idEstadoDepComT.getVal())) {
            throw new ExceptionRecaudacion("EL TICKET DE DEP&Oacute;SITO NUM. " + deposito.getIdCorrDepositosComerciales() + " SE ENCUENTRA EN ESTADO " + idEstadoDepComT.getDescripcion());
        }
    }

    private void actualizarDepositoComercialEnRegistroVouchers(Session s, TbDepositosComerciales depositoComercial, String idUsuario, List<TbDepositosComercialesRemitoDetalle> listRemito) {
        boolean todosTienenVoucher = true;
        for (TbDepositosComercialesRemitoDetalle dcr : listRemito) {
            if (!dcr.getTieneVoucher()) {
                todosTienenVoucher = false;
                break;
            }
        }
        if (todosTienenVoucher) {
            depositoComercial.setIdEstadoDepositoComercialT(Parametro.idEstadoDepositoComercialT_VOUCHERSREGISTRADOS.getLong());
            depositoComercial.setIdUsuarioRegistroVouchers(idUsuario);
            depositoComercial.setFechaRegistroVouchers(new Fecha().getDate());
            s.update(depositoComercial);
        }
    }

    private void verificarMontoVouchersParaDeposito(List<TO_Voucher> listVouchers, List<TbDepositosComercialesRemitoDetalle> listRemito, Boolean esCheque, TbCheque tbCheque) {
        BigDecimal montoTicket = BigDecimal.ZERO;
        BigDecimal montoVouchers = BigDecimal.ZERO;
        TbCheque cheque;
        for (TbDepositosComercialesRemitoDetalle dcr : listRemito) {
            cheque = dcr.getTbCheque();
            montoTicket = montoTicket.add(((esCheque && cheque != null && tbCheque.equals(cheque)) || (!esCheque && cheque == null)) ? dcr.getMontoTotalDenominacionNuevoSol() : BigDecimal.ZERO);
        }
        for (TO_Voucher voucher : listVouchers) {
            montoVouchers.add(voucher.getMontoDeposito());
        }
        if (montoTicket.compareTo(montoVouchers) < 0) {
            throw new ExceptionRecaudacion("LA SUMATORIA DE LOS VOUCHERS BANCARIOS NO DEBE SER MENOR AL MONTO DEL REMITIDO. VERIFIQUE POR FAVOR.");
        }
    }

    private void actualizarDetallesRemitoTieneVoucher(Session s, List<TbDepositosComercialesRemitoDetalle> listRemito, Boolean esCheque, TbCheque tbCheque) {
        TbCheque cheque;
        for (TbDepositosComercialesRemitoDetalle dcr : listRemito) {
            cheque = dcr.getTbCheque();
            if ((esCheque && cheque != null && tbCheque.equals(cheque)) || (!esCheque && cheque == null)) {
                dcr.setTieneVoucher(true);
                s.update(dcr);
            }
        }
    }

    private void validarDepositoRegistroVoucher(TbDepositosComerciales depositoComercial, Long idCorrTicket) {
        if (depositoComercial == null) {
            throw new ExceptionRecaudacion("NO EXISTE DEP&Oacute;SITO COMERCIAL CON TICKET NUM " + idCorrTicket);
        }
        Parametro idEstadoDepComT = Parametro.getEstadoDepositoComercial(String.valueOf(depositoComercial.getIdEstadoDepositoComercialT()));
        if (!Parametro.idEstadoDepositoComercialT_REMITIDO.compare(idEstadoDepComT.getVal())) {
            throw new ExceptionRecaudacion("EL TICKET DE DEP&Oacute;SITO NUM. " + depositoComercial.getIdCorrDepositosComerciales() + " SE ENCUENTRA EN ESTADO " + idEstadoDepComT.getDescripcion());
        }
    }

    private void validarBancoRegistroVoucher(TbBancoEmpresa banco, Long idCorrBanco) {
        if (banco == null) {
            throw new ExceptionRecaudacion("NO EXISTE BANCO CON C&Oacute;DIGO " + idCorrBanco + " SEÑALADO EN EL VOUCHER HA REGISTRAR");
        }
    }

    private TbDepositosComercialesVouchersBancarios generarVoucherDeposito(TO_Voucher voucher, TbDepositosComerciales depositoComercial, TbBancoEmpresa banco, TbCheque tbCheque, String idUsuario) throws Exception {
        TbDepositosComercialesVouchersBancarios tbVoucher = new TbDepositosComercialesVouchersBancarios();
        tbVoucher.setTbDepositosComerciales(depositoComercial);
        tbVoucher.setNumeroOperacion(voucher.getNumOperacion());
        tbVoucher.setFechaDeposito(new Fecha(voucher.getFechaDeposito()).getDate());
        tbVoucher.setHoraDeposito(Fecha.getTimeFromHourString(voucher.getHoraDeposito()));
        tbVoucher.setTbBancoEmpresa(banco);
        tbVoucher.setNumeroCuentaCorrienteDeposito(voucher.getNumCtaCte());
        tbVoucher.setTbCheque(tbCheque);
        tbVoucher.setImporteDeposito(voucher.getMontoDeposito());
        tbVoucher.setDiferencialDeposito(BigDecimal.ZERO);
        tbVoucher.setIdEstadoVoucherT(Parametro.idEstadoVoucherT_SIN_CONFIRMAR.getVal());
        tbVoucher.setIdUsuarioRegistro(idUsuario);
        tbVoucher.setFechaRegistro(new Fecha().getDate());
        return tbVoucher;
    }

    @Override
    public List<TO_RecaudacionRemito> obtenerRecaudacionParaRemito() throws Exception {
        Session s = null;
        List<TO_RecaudacionRemito> lRecRemito = null;
        TbUsuario usuario = servicioUsuario.getUsuario();
        if (usuario != null) {
            String idUsuario = usuario.getIdUsuario();
            try {
                s = Sesion.getSesionComercial();
                TbSupervisor tbSupervisor = tbSupervisorFacadeLocal.buscar(s, idUsuario);
                TbRecaudador tbRecaudador = tbRecaudadorFacadeLocal.buscar(s, idUsuario);
                TbCars tbCars;
                TbOficinaRecaudacion oficina = null;
                Boolean flagCars = false;
                Long idCorrCars = -1L;
                if (tbRecaudador != null && tbRecaudador.isFlagHabilitado() && tbRecaudador.getFlagCars() && tbRecaudador.getFlagAdministradorCars() != null && tbRecaudador.getFlagAdministradorCars()) {
                    tbCars = tbRecaudador.getTbCars();
                    if (tbCars != null) {
                        oficina = tbCars.getTbOficinaRecaudacion();
                        flagCars = true;
                        idCorrCars = tbCars.getIdCorrCars();
                    }
                }
                if (tbSupervisor != null && tbSupervisor.getFlagHabilitado()) {
                    oficina = tbSupervisor.getTbOficinaRecaudacion();
                }
                if (oficina != null) {
                    lRecRemito = s.createSQLQuery("select * from sp_rec_getrecaudacionpararemito(:v_id_oficina, :v_flag_cars, :v_id_corr_cars)")
                            .addScalar("idCorrTicket", StandardBasicTypes.LONG).addScalar("fechaRecaudacion", StandardBasicTypes.STRING)
                            .addScalar("totalEfectivo", StandardBasicTypes.BIG_DECIMAL).addScalar("totalCheque", StandardBasicTypes.BIG_DECIMAL)
                            .addScalar("totalRemito", StandardBasicTypes.BIG_DECIMAL)
                            .setLong("v_id_oficina", oficina.getIdCorrOficinaRecaudacion())
                            .setBoolean("v_flag_cars", flagCars)
                            .setLong("v_id_corr_cars", idCorrCars)
                            .setResultTransformer(Transformers.aliasToBean(TO_RecaudacionRemito.class)).list();
                }
            } catch (ExceptionComercial e) {
                verlog.warn(e.getMessage());
                throw e;
            } catch (RuntimeException e) {
                verlog.warn(e.getMessage(), e);
                throw e;
            } finally {
                Sesion.cerrarSession(s);
            }
        } else {
            throw new ExceptionRecaudacion("NO SE HA PODIDO IDENTIFICAR AL USUARIO");
        }
        return lRecRemito;
    }

    @Override
    public synchronized String generarRemitoDeDeposito(List<TO_RecaudacionRemito> lRecRemito) throws Exception {
        Session s = null;
        Transaction tx = null;
        BigDecimal montoRemitir;
        TbDepositosComerciales deposito;
        String idsTickets = "";
        TbUsuario usuario = servicioUsuario.getUsuario();
        if (usuario != null) {
            String idUsuario = usuario.getIdUsuario();
            try {
                s = Sesion.getSesionComercial();
                TbSupervisor tbSupervisor = tbSupervisorFacadeLocal.buscar(s, idUsuario);
                TbRecaudador tbRecaudador = tbRecaudadorFacadeLocal.buscar(s, idUsuario);
                String msjeException = "";
                boolean continuar = false;
                if (tbRecaudador != null && tbRecaudador.isFlagHabilitado() && tbRecaudador.getFlagCars()) {
                    if (tbRecaudador.getFlagAdministradorCars() != null && tbRecaudador.getFlagAdministradorCars()) {
                        continuar = true;
                    } else {
                        msjeException = "PARA GENERAR REMITO DEBE SER ADMINISTRADOR DEL CARS";
                    }
                }
                if (!continuar) {
                    if (tbSupervisor != null && tbSupervisor.getFlagHabilitado()) {
                        continuar = true;
                    } else {
                        msjeException = "SUPERVISOR NO SE ENCUENTRA REGISTRADO O NO EST&Aacute; HABILITADO";
                    }
                }
                if (!msjeException.isEmpty()) {
                    throw new ExceptionRecaudacion(msjeException);
                }
                if (continuar) {
                    tx = s.beginTransaction();
                    tx.begin();
                    for (TO_RecaudacionRemito torr : lRecRemito) {
                        deposito = tbDepositosComercialesFacadeLocal.find(s, torr.getIdCorrTicket());
                        validarTicketDepositoARemitir(deposito, torr.getIdCorrTicket());
                        montoRemitir = getMontoAGenerarRemitoDeposito(s, deposito);
                        validarMontoGenerarRemitoDeposito(torr.getTotalRemito(), montoRemitir, deposito.getIdCorrDepositosComerciales());
                        actualizarDepositoComercialARemito(s, deposito, idUsuario);
                        idsTickets += (idsTickets.isEmpty()) ? deposito.getIdCorrDepositosComerciales() : "," + deposito.getIdCorrDepositosComerciales();
                    }
                    tx.commit();
                }
            } catch (ExceptionComercial e) {
                verlog.warn(e.getMessage());
                if (tx != null) {
                    tx.rollback();
                }
                throw e;
            } catch (RuntimeException e) {
                verlog.warn(e.getMessage(), e);
                if (tx != null) {
                    tx.rollback();
                }
                throw e;
            } finally {
                Sesion.cerrarSession(s);
            }
        } else {
            throw new ExceptionRecaudacion("NO SE HA PODIDO IDENTIFICAR AL USUARIO");
        }
        return idsTickets;
    }

    private BigDecimal getMontoAGenerarRemitoDeposito(Session s, TbDepositosComerciales deposito) {
        BigDecimal monto = BigDecimal.ZERO;
        Object obj = s.createCriteria(TbDepositosComercialesRemitoDetalle.class).add(Restrictions.eq("tbDepositosComerciales", deposito))
                .setProjection(Projections.sum("montoTotalDenominacionNuevoSol")).uniqueResult();
        if (obj != null) {
            monto = new BigDecimal(obj.toString());
        }
        return monto;
    }

    private void validarMontoGenerarRemitoDeposito(BigDecimal montoTO, BigDecimal montoRemito, Long idCorrTicket) {
        if (montoTO.compareTo(montoRemito) != 0) {
            throw new ExceptionRecaudacion("EL MONTO ENVIADO PARA GENERAR REMITO ES DIFERENTE AL MONTO ACTUAL PARA GENERAR REMITO DE DEP&Oacute;SITO DEL TICKET " + idCorrTicket);
        }
    }

    @Override
    public List<RecaudacionChequeDeposito> obtenerRecaudacionChequeDeposito(Date fechaRecaudacion) throws Exception {
        Session s = null;
        List<RecaudacionChequeDeposito> listaRecaudacion = null;
        TbUsuario usuario;
        TbRecaudador tbRecaudador;
        try {
            usuario = servicioUsuario.getUsuario();
            if (usuario != null) {
                String idUsuario = usuario.getIdUsuario();
                s = Sesion.getSesionComercial();
                tbRecaudador = tbRecaudadorFacadeLocal.buscar(s, idUsuario);
                if (tbRecaudador != null && tbRecaudador.isFlagHabilitado()) {
                    listaRecaudacion = s.getNamedQuery("RecaudacionChequeDeposito.getDetallesRecaudacionChequeDeposito")
                            .setString("p_dni_recaudador", idUsuario).setDate("p_fecha", fechaRecaudacion).list();
                    if (listaRecaudacion.isEmpty()) {
                        throw new ExceptionRecaudacion("NO TIENE CHEQUES RECAUDADOS EN EL D&Iacute;A " + new Fecha(fechaRecaudacion).getFecha());
                    }
                } else {
                    throw new ExceptionRecaudacion("RECAUDADOR NO SE ENCUENTRA REGISTRADO O NO EST&Aacute; HABILITADO");
                }
            } else {
                throw new ExceptionRecaudacion("NO SE HA PODIDO IDENTIFICAR AL USUARIO");
            }
        } catch (ExceptionComercial e) {
            verlog.warn(e.getMessage());
            throw e;
        } catch (RuntimeException e) {
            verlog.warn(e.getMessage(), e);
            throw e;
        } finally {
            Sesion.cerrarSession(s);
        }
        return listaRecaudacion;
    }

    @Override
    public List<RecaudacionTarjetaDeposito> obtenerRecaudacionTarjetaDeposito(Date fechaRecaudacion, Integer idTarjeta) throws Exception {
        Session s = null;
        List<RecaudacionTarjetaDeposito> listaRecaudacion = null;
        TbUsuario usuario;
        TbRecaudador tbRecaudador;
        try {
            usuario = servicioUsuario.getUsuario();
            if (usuario != null) {
                String idUsuario = usuario.getIdUsuario();
                s = Sesion.getSesionComercial();
                tbRecaudador = tbRecaudadorFacadeLocal.buscar(s, idUsuario);
                if (tbRecaudador != null && tbRecaudador.isFlagHabilitado()) {
                    listaRecaudacion = s.getNamedQuery("RecaudacionTarjetaDeposito.getDetallesRecaudacionTarjetaDeposito")
                            .setString("p_dni_recaudador", idUsuario).setDate("p_fecha", fechaRecaudacion).setInteger("p_id_tarjeta", idTarjeta).list();
                    if (listaRecaudacion.isEmpty()) {
                        throw new ExceptionRecaudacion("NO TIENE OPERACIONES CON " + Parametro.getTipoPagoRecibo(idTarjeta.toString()).getDescripcion() + " RECAUDADOS EN EL D&Iacute;A " + new Fecha(fechaRecaudacion).getFecha());
                    }
                } else {
                    throw new ExceptionRecaudacion("RECAUDADOR NO SE ENCUENTRA REGISTRADO O NO EST&Aacute; HABILITADO");
                }
            } else {
                throw new ExceptionRecaudacion("NO SE HA PODIDO IDENTIFICAR AL USUARIO");
            }
        } catch (ExceptionComercial e) {
            verlog.warn(e.getMessage());
            throw e;
        } catch (RuntimeException e) {
            verlog.warn(e.getMessage(), e);
            throw e;
        } finally {
            Sesion.cerrarSession(s);
        }
        return listaRecaudacion;
    }

    @Override
    public void verificarDuplicadoPlanillaDeposito(Long ticketDeposito, String dniRecaudador) throws Exception {
        Session s = null;
        TbRecaudador tbRecaudador;
        TbDepositosComerciales deposito;
        try {
            s = Sesion.getSesionComercial();
            tbRecaudador = tbRecaudadorFacadeLocal.buscar(s, dniRecaudador);
            if (tbRecaudador == null || !tbRecaudador.isFlagHabilitado()) {
                throw new ExceptionRecaudacion("RECAUDADOR " + dniRecaudador + " NO SE ENCUENTRA REGISTRADO O NO EST&Aacute; HABILITADO");
            }
            deposito = tbDepositosComercialesFacadeLocal.find(s, ticketDeposito);
            if (deposito == null) {
                throw new ExceptionRecaudacion("TICKET DE DEP&Oacute;SITO " + ticketDeposito + " NO EXISTE");
            }
            if (Parametro.idEstadoDepositoComercialT_ANULADO.compare(String.valueOf(deposito.getIdEstadoDepositoComercialT()))) {
                throw new ExceptionRecaudacion("TICKET DE DEP&Oacute;SITO " + ticketDeposito + " EST&Aacute; ANULADO");
            }
            /*VERIFICAR SI RECAUDADOR HA USADO EL TICKET*/
            boolean flagUsoTicket;
            List<TbRecaudacionDiaria> listaDeposito = tbRecaudacionDiariaFacadeLocal.obtenerRecaudacionPorDepositoYRecaudador(s, ticketDeposito, dniRecaudador);
            flagUsoTicket = listaDeposito != null && !listaDeposito.isEmpty();
            if (!flagUsoTicket) {
                throw new ExceptionRecaudacion("RECAUDADOR " + dniRecaudador + " - " + tbRecaudador.getNombres() + " NO HA UTILIZADO EL TICKET DEP&Oacute;SITO " + ticketDeposito + " EN SU RECAUDACI&Oacute;N");
            }
            /*VERIFICAR SI RECAUDADOR HA USADO EL TICKET*/
        } catch (ExceptionComercial e) {
            verlog.warn(e.getMessage());
            throw e;
        } catch (RuntimeException e) {
            verlog.warn(e.getMessage(), e);
            throw e;
        } finally {
            Sesion.cerrarSession(s);
        }
    }

    @Override
    public void verificarDuplicadoPlanillaRemito(Long ticketDeposito, Long idCorrOficina) throws Exception {
        Session s = null;
        TbDepositosComerciales deposito;
        TbOficinaRecaudacion tbOficina;
        try {
            s = Sesion.getSesionComercial();
            tbOficina = tbOficinaRecaudacionFacadeLocal.find(s, idCorrOficina);
            if (tbOficina == null || !tbOficina.getFlagHabilitado()) {
                throw new ExceptionRecaudacion("OFICINA RECAUDACI&Oacute;N NO EST&Aacute; REGISTRADA O NO EST&Aacute; HABILITADA");
            }
            deposito = tbDepositosComercialesFacadeLocal.find(s, ticketDeposito);
            if (deposito == null) {
                throw new ExceptionRecaudacion("TICKET DE DEP&Oacute;SITO " + ticketDeposito + " NO EXISTE");
            }
            if (Parametro.idEstadoDepositoComercialT_ANULADO.compare(String.valueOf(deposito.getIdEstadoDepositoComercialT()))
                    || Parametro.idEstadoDepositoComercialT_GENERADO.compare(String.valueOf(deposito.getIdEstadoDepositoComercialT()))) {
                throw new ExceptionRecaudacion("TICKET DE DEP&Oacute;SITO " + ticketDeposito + " SE ENCUENTRA EN ESTADO " + Parametro.getEstadoDepositoComercial(String.valueOf(deposito.getIdEstadoDepositoComercialT())).getDescripcion());
            }
            if (!deposito.getTbOficinaRecaudacion().equals(tbOficina)) {
                throw new ExceptionRecaudacion("EL TICKET DE DEP&Oacute;SITO " + ticketDeposito + " NO PERTENECE A LA OFICINA DE RECAUDACI&Oacute;N " + tbOficina.getIdCorrOficinaRecaudacion() + " - " + tbOficina.getDescripcion());
            }
        } catch (ExceptionComercial e) {
            verlog.warn(e.getMessage());
            throw e;
        } catch (RuntimeException e) {
            verlog.warn(e.getMessage(), e);
            throw e;
        } finally {
            Sesion.cerrarSession(s);
        }
    }

    @Override
    public void verificarDuplicadoComprobanteVoucher(Long ticketDeposito, Long idCorrOficina) throws Exception {
        Session s = null;
        TbDepositosComerciales deposito;
        TbOficinaRecaudacion tbOficina;
        try {
            s = Sesion.getSesionComercial();
            tbOficina = tbOficinaRecaudacionFacadeLocal.find(s, idCorrOficina);
            if (tbOficina == null || !tbOficina.getFlagHabilitado()) {
                throw new ExceptionRecaudacion("OFICINA RECAUDACI&Oacute;N NO EST&Aacute; REGISTRADA O NO EST&Aacute; HABILITADA");
            }
            deposito = tbDepositosComercialesFacadeLocal.find(s, ticketDeposito);
            if (deposito == null) {
                throw new ExceptionRecaudacion("TICKET DE DEP&Oacute;SITO " + ticketDeposito + " NO EXISTE");
            }
            if (Parametro.idEstadoDepositoComercialT_ANULADO.compare(String.valueOf(deposito.getIdEstadoDepositoComercialT()))
                    || Parametro.idEstadoDepositoComercialT_GENERADO.compare(String.valueOf(deposito.getIdEstadoDepositoComercialT()))
                    || Parametro.idEstadoDepositoComercialT_REMITIDO.compare(String.valueOf(deposito.getIdEstadoDepositoComercialT()))) {
                throw new ExceptionRecaudacion("TICKET DE DEP&Oacute;SITO " + ticketDeposito + " SE ENCUENTRA EN ESTADO " + Parametro.getEstadoDepositoComercial(String.valueOf(deposito.getIdEstadoDepositoComercialT())).getDescripcion());
            }
            if (!deposito.getTbOficinaRecaudacion().equals(tbOficina)) {
                throw new ExceptionRecaudacion("EL TICKET DE DEP&Oacute;SITO " + ticketDeposito + " NO PERTENECE A LA OFICINA DE RECAUDACI&Oacute;N " + tbOficina.getIdCorrOficinaRecaudacion() + " - " + tbOficina.getDescripcion());
            }
        } catch (ExceptionComercial e) {
            verlog.warn(e.getMessage());
            throw e;
        } catch (RuntimeException e) {
            verlog.warn(e.getMessage(), e);
            throw e;
        } finally {
            Sesion.cerrarSession(s);
        }
    }

    @Override
    public List<TO_RecaudacionRemitoDetalle> obtenerDetallesRemitoXTicket(Long idCorrTicket) throws Exception {
        Session s = null;
        List<TO_RecaudacionRemitoDetalle> lista = null;
        TbDepositosComerciales deposito;
        try {
            s = Sesion.getSesionComercial();
            deposito = tbDepositosComercialesFacadeLocal.find(s, idCorrTicket);
            if (deposito != null) {
                if (Parametro.idEstadoDepositoComercialT_ANULADO.compare(String.valueOf(deposito.getIdEstadoDepositoComercialT()))) {
                    throw new ExceptionRecaudacion("TICKET DE DEP&Oacute;SITO NUM. " + deposito.getIdCorrDepositosComerciales() + " EST&Aacute; ANULADO");
                }
                lista = s.createSQLQuery("select * from sp_rec_getdetallesderemito(:v_id_corr_ticket)")
                        .setLong("v_id_corr_ticket", deposito.getIdCorrDepositosComerciales())
                        .setResultTransformer(Transformers.aliasToBean(TO_RecaudacionRemitoDetalle.class)).list();
                if (lista.isEmpty()) {
                    throw new ExceptionRecaudacion("NO HAY RECAUDACI&Oacute;N EN REMITO PARA EL TICKET DE DEP&Oacute;SITO " + deposito.getIdCorrDepositosComerciales());
                }
            } else {
                throw new ExceptionRecaudacion("TICKET DE DEP&Oacute;SITO NUM. " + idCorrTicket + " NO EXISTE");
            }
        } catch (ExceptionComercial e) {
            verlog.warn(e.getMessage());
            throw e;
        } catch (RuntimeException e) {
            verlog.warn(e.getMessage(), e);
            throw e;
        } finally {
            Sesion.cerrarSession(s);
        }
        return lista;
    }

    @Override
    public List<TO_Cars> buscarTodosCars() throws Exception {
        Session s = null;
        List<TbCars> lista;
        List<TO_Cars> listaTO = null;
        try {
            s = Sesion.getSesionComercial();
            lista = s.createQuery("from TbCars as o").list();
            listaTO = Utiles_Convert_Entidad_TO.convierteListaTbCarsATO(lista);
        } catch (Exception e) {
            verlog.warn(e.getMessage());
        } finally {
            Sesion.cerrarSession(s);
        }
        return listaTO;
    }

    @Override
    public List<TbCars> buscarCarsPorOficina(Long idCorrOficina) throws Exception {
        Session s = null;
        List<TbCars> lista = null;
        try {
            s = Sesion.getSesionComercial();
            lista = s.createQuery("from TbCars as o where o.tbOficinaRecaudacion.idCorrOficinaRecaudacion=:idCorrOficina and o.flagHabilitado=true")
                    .setLong("idCorrOficina", idCorrOficina).list();
        } catch (Exception e) {
            lista = new ArrayList<TbCars>(1);
            verlog.warn(e.getMessage());
        } finally {
            Sesion.cerrarSession(s);
        }
        return lista;
    }

    @Override
    public synchronized void registrarCars(TO_Cars toCars) throws Exception {
        Session s = null;
        TbCars tbCars;
        TbOficinaRecaudacion tbOficinaRecaudacion;
        try {
            s = Sesion.getSesionComercial();
            tbOficinaRecaudacion = tbOficinaRecaudacionFacadeLocal.find(s, toCars.getIdCorrOficina());
            if (tbOficinaRecaudacion == null || !tbOficinaRecaudacion.getFlagHabilitado()) {
                throw new ExceptionRecaudacion("OFICINA RECAUDACI&Oacute;N " + toCars.getIdCorrOficina() + " NO EST&Aacute; REGISTRADA O NO EST&Aacute; HABILITADA");
            }
            tbCars = new TbCars();
            tbCars.setNombre(toCars.getNombre());
            tbCars.setFlagHabilitado(toCars.getFlagHabilitado());
            tbCars.setTbOficinaRecaudacion(tbOficinaRecaudacion);
            tbCarsFacadeLocal.create(s, tbCars);
        } catch (Exception e) {
            verlog.warn(e.getMessage());
        } finally {
            Sesion.cerrarSession(s);
        }
    }

    @Override
    public TO_Cars buscarCarsPorId(Long idCorrCars) throws Exception {
        Session s = null;
        TbCars tbCars;
        TO_Cars toCars = null;
        try {
            s = Sesion.getSesionComercial();
            tbCars = tbCarsFacadeLocal.find(s, idCorrCars);
            toCars = Utiles_Convert_Entidad_TO.convierteTbCarsATO(tbCars);
        } catch (Exception e) {
            verlog.warn(e.getMessage());
        } finally {
            Sesion.cerrarSession(s);
        }
        return toCars;
    }

    @Override
    public synchronized void actualizarCars(TO_Cars toCars) throws Exception {
        Session s = null;
        TbCars tbCars;
        TbOficinaRecaudacion tbOficinaRecaudacion;
        try {
            s = Sesion.getSesionComercial();
            tbOficinaRecaudacion = tbOficinaRecaudacionFacadeLocal.find(s, toCars.getIdCorrOficina());
            if (tbOficinaRecaudacion == null || !tbOficinaRecaudacion.getFlagHabilitado()) {
                throw new ExceptionRecaudacion("OFICINA RECAUDACI&Oacute;N " + toCars.getIdCorrOficina() + " NO EST&Aacute; REGISTRADA O NO EST&Aacute; HABILITADA");
            }
            tbCars = tbCarsFacadeLocal.find(s, toCars.getIdCorrCars());
            if (tbCars == null) {
                throw new ExceptionRecaudacion("CARS CON ID " + toCars.getIdCorrCars() + " NO EXISTE");
            }
            tbCars.setNombre(toCars.getNombre());
            tbCars.setFlagHabilitado(toCars.getFlagHabilitado());
            tbCars.setTbOficinaRecaudacion(tbOficinaRecaudacion);
            tbCarsFacadeLocal.edit(s, tbCars);
        } catch (Exception e) {
            verlog.warn(e.getMessage());
        } finally {
            Sesion.cerrarSession(s);
        }
    }

    /**
     * *
     * METODO PARA OBTENER LA OFICINA DE RECAUDACION Y SUS CARS A LOS QUE SE LES
     * GENERARA UN TICKET DE DEPOSITO
     *
     * @return
     * @throws Exception
     */
    @Override
    public List<TO_OficinaCars> obtenerOficinasCarsParaDeposito() throws Exception {
        Session s = null;
        List<TO_OficinaCars> lista = null;
        TbUsuario usuario = servicioUsuario.getUsuario();
        List<TbCars> listaCars;
        TbOficinaRecaudacion tbOficina;
        try {
            if (usuario != null) {
                s = Sesion.getSesionComercial();
                String idUsuario = usuario.getIdUsuario();
                TbSupervisor tbSupervisor = tbSupervisorFacadeLocal.buscar(s, idUsuario);
                if (tbSupervisor != null && tbSupervisor.getFlagHabilitado()) {
                    lista = new ArrayList<TO_OficinaCars>();
                    tbOficina = tbSupervisor.getTbOficinaRecaudacion();
                    if (tbOficina != null && tbOficina.getFlagHabilitado()) {
                        lista.add(new TO_OficinaCars(tbOficina.getIdCorrOficinaRecaudacion(), tbOficina.getDescripcion(), false));
                        listaCars = new ArrayList<TbCars>(tbOficina.getTbCarsCollection());
                        for (TbCars cars : listaCars) {
                            if (cars.getFlagHabilitado()) {
                                lista.add(new TO_OficinaCars(cars.getIdCorrCars(), cars.getNombre(), true));
                            }
                        }
                    }
                }
            } else {
                throw new ExceptionRecaudacion("NO SE HA PODIDO IDENTIFICAR AL USUARIO");
            }
        } catch (ExceptionComercial e) {
            verlog.warn(e.getMessage());
            throw e;
        } catch (RuntimeException e) {
            verlog.warn(e.getMessage(), e);
            throw e;
        } finally {
            Sesion.cerrarSession(s);
        }

        return lista;
    }

    @Override
    public String isUsuarioAdminCars(String dniRecaudador) throws Exception {
        Session s = null;
        try {
            s = Sesion.getSesionComercial();
            TbRecaudador recaudador = tbRecaudadorFacadeLocal.buscar(s, dniRecaudador);
            if (recaudador != null && recaudador.isFlagHabilitado() && recaudador.getFlagCars()) {
                if (recaudador.getFlagAdministradorCars() != null && recaudador.getFlagAdministradorCars()) {
                    return "true";
                } else {
                    return "USTED NO ES EL ADMINISTRADOR DEL CARS";
                }
            } else {
                return "false";
            }
        } catch (Exception e) {
            verlog.warn(e.getMessage());
        } finally {
            Sesion.cerrarSession(s);
        }
        return "";
    }

    @Override
    public List<TO_TicketDeposito> buscarDepositosParaRecaudador(Long idCorrOficina, Long idCorrCars, Date fechaRecaudacion) throws Exception {
        Session s = null;
        List<TO_TicketDeposito> listaTO = null;
        List<TbDepositosComerciales> listaDepositos;
        boolean flagCars;
        Criteria criteria;
        try {
            s = Sesion.getSesionComercial();
            flagCars = idCorrCars != null;
            criteria = s.createCriteria(TbDepositosComerciales.class)
                    .add(Restrictions.eq("tbOficinaRecaudacion.idCorrOficinaRecaudacion", idCorrOficina))
                    .add(Restrictions.eq("fechaRecaudacion", fechaRecaudacion));
            if (flagCars) {
                criteria.add(Restrictions.eq("tbCars.idCorrCars", idCorrCars));
            } else {
                criteria.add(Restrictions.isNull("tbCars"));
            }
            listaDepositos = criteria.list();
            if (listaDepositos != null && !listaDepositos.isEmpty()) {
                listaTO = getListaTicketsTORecaudador(listaDepositos);
            } else {
                throw new ExceptionRecaudacion("NO HAY RESULTADOS DE LA B&Uacute;SQUEDA.");
            }
        } catch (ExceptionComercial e) {
            verlog.warn(e.getMessage());
            throw e;
        } catch (Exception e) {
            verlog.warn(e.getMessage());
        } finally {
            Sesion.cerrarSession(s);
        }
        return listaTO;
    }

    private List<TO_TicketDeposito> getListaTicketsTORecaudador(List<TbDepositosComerciales> lista) {
        List<TO_TicketDeposito> listaTO = new ArrayList<TO_TicketDeposito>();
        TO_TicketDeposito ticket;
        TbUsuario usuario;
        for (TbDepositosComerciales deposito : lista) {
            ticket = new TO_TicketDeposito();
            usuario = servicioUsuario.getUsuario(deposito.getIdUsuarioGeneracion());
            ticket.setIdCorrTicketDeposito(deposito.getIdCorrDepositosComerciales());
            ticket.setFechaGeneracion(new Fecha(deposito.getFechaGeneracion(), Fecha.DATE_FORMAT_DATETIME_12HOURS).getFecha());
            ticket.setFechaRecaudacion(new Fecha(deposito.getFechaRecaudacion()).getFecha());
            ticket.setIdUsuarioGeneracion(deposito.getIdUsuarioGeneracion());
            ticket.setUsuarioGeneracion(Funciones.getNombreCompletoApellidosNombre(usuario.getNombres(), usuario.getApellidoPaterno(), usuario.getApellidoMaterno()));
            ticket.setDescEstado(Parametro.getEstadoDepositoComercial(String.valueOf(deposito.getIdEstadoDepositoComercialT())).getDescripcion());
            listaTO.add(ticket);
        }
        return listaTO;
    }

    @Override
    public String generarArchivoBanco(List<String> listaBancos) throws Exception {
        Session s = null;
        Fecha now;
        int anio, mes;
        CabeceraArchivoBanco cabecera;
        String archivoComprimido = "";
        try {
            s = Sesion.getSesionComercial();
            now = new Fecha();
            anio = now.getAnio();
            mes = now.getMes() + 1;
            verlog.info("PASO 0: ELIMINACIÓN DE TABLA");
            administrarPagosLocal.eliminarTablaArchivoBanco(s, ParametrosBanco.NombreTablaArchivoBanco.getId());
            verlog.info("PASO I: CREAR TABLA PARA LLENAR ARCHIVO");
            administrarPagosLocal.crearTablaArchivoBanco(s, ParametrosBanco.NombreTablaArchivoBanco.getId(), anio, mes);
            verlog.info("PASO II: OBTENER DATOS DE CABECERA PARA ARCHIVO");
            cabecera = administrarPagosLocal.getDatosCabeceraArchivoBanco(s, ParametrosBanco.NombreTablaArchivoBanco.getId());
            verificarCabeceraArchivoBanco(cabecera);
            verlog.info("PASO III: INICIO DE GENERACIÓN DE ARCHIVOS POR BANCO.");
            archivoComprimido = directorio_tmp + "archivos_cobranza_banco_" + anio + "_" + mes;
            iniciarGeneracionArchivoBancos(s, archivoComprimido, listaBancos, cabecera, anio, mes);
            verlog.info("PASO IX: ELIMINACIÓN DE TABLA");
            administrarPagosLocal.eliminarTablaArchivoBanco(s, ParametrosBanco.NombreTablaArchivoBanco.getId());
        } catch (ExceptionComercial e) {
            verlog.warn(e.getMessage());
            throw e;
        } finally {
            Sesion.cerrarSession(s);
        }
        return archivoComprimido;
    }

    private void verificarCabeceraArchivoBanco(CabeceraArchivoBanco cabecera) throws Exception {
        if (cabecera == null || cabecera.getCantRegistros() == 0L) {
            throw new ExceptionRecaudacion("NO EXISTEN REGISTROS PARA GENERAR ARCHIVO DE BANCOS");
        }
    }

    private void iniciarGeneracionArchivoBancos(Session s, String archivoComprimido, List<String> listaBancos, CabeceraArchivoBanco cabecera, int anio, int mes) throws Exception {
        List<RegistroBanco> listRegistros;
        long cantRegistros, offset, cantRegistrosPaginado;
        BigDecimal totalPlanilla = cabecera.getTotalPlanilla();
        cantRegistros = cabecera.getCantRegistros();
        int limit;
        double maximoPartes = 6.0;
        boolean busqPaginada;
        Map<String, BufferedWriter> mapBcos = new HashMap<String, BufferedWriter>();
        Map<String, ExportadorBancos> mapExportadores = new HashMap<String, ExportadorBancos>();
        try {
            verlog.info("Cantidad de Registros para archivo " + cantRegistros + " - Total Planilla " + totalPlanilla);
            crearArchivosCobranzaBcos(listaBancos, mapBcos, mapExportadores, anio, mes, cantRegistros, totalPlanilla);
            busqPaginada = cantRegistros > ParametrosBanco.maximoRegistrosPermitidos.getLong();
            if (!busqPaginada) {
                listRegistros = administrarPagosLocal.obtenerRegistrosArchivoBanco(s);
                dibujarDetallesArchBco(mapBcos, mapExportadores, listRegistros);
                listRegistros.clear();
            } else {
                cantRegistrosPaginado = Math.round(cantRegistros / maximoPartes);
                limit = (int) cantRegistrosPaginado;
                offset = 0;
                while (offset < cantRegistros) {
                    listRegistros = administrarPagosLocal.obtenerRegistrosArchivoBancoPaginado(s, offset, limit);
                    dibujarDetallesArchBco(mapBcos, mapExportadores, listRegistros);
                    offset += limit;
                    listRegistros.clear();
                }
            }
            verlog.info("PASO IV.I: CREAR ARCHIVO .TAR QUE CONTIENE LOS ARCHIVOS");
            File archComprimido = new File(archivoComprimido);
            verlog.info("PASO IV.II: RECORRER BANCOS PARA GENERAR ARCHIVO A CADA UNO");
            verlog.info("PASO VII.2: ESCRIBIR PIE DEL ARCHIVO");
            dibujarPieArchBco(mapBcos, cantRegistros, totalPlanilla);
            verlog.info("PASO VIII: COMPRIMIR ARCHIVO GENERADO PARA ENVIAR AL USUARIO");
            comprimirArchivoBanco(archComprimido, anio, mes);
        } catch (Exception e) {
            e.printStackTrace();
            throw e;
        }
    }

    private void crearArchivosCobranzaBcos(List<String> listBancos, Map<String, BufferedWriter> mapBcos, Map<String, ExportadorBancos> mapExportadores, int anio, int mes, long cantRegistros, BigDecimal totalPlanilla) throws Exception {
        String nameFileBco = "", ruta;
        File fileBco;
        BufferedWriter bw;
        File dirBco;
        ExportadorBancos exportador = null;
        for (String idBanco : listBancos) {
            Parametro banco = Parametro.getEntidadFinanciera(idBanco);
            if(banco != null) {
                verlog.info("Generando Archivo para " + banco.getDescripcion());
                switch (banco) {
                    case idEntidadFinanciera_BCP:
                        nameFileBco = exportarBcp.getNombreArchivo();
                        exportador = exportarBcp;
                        break;
                    case idEntidadFinanciera_CMAC_PIURA:
                        nameFileBco = exportarCajaPiura.getNombreArchivo();
                        exportador = exportarCajaPiura;
                        break;
                    case idEntidadFinanciera_CMAC_SULLANA:
                        nameFileBco = exportarCajaSullana.getNombreArchivo();
                        exportador = exportarCajaSullana;
                        break;
                    case idEntidadFinanciera_CONTINENTAL:
                        nameFileBco = exportarContinental.getNombreArchivo();
                        exportador = exportarContinental;
                        break;
                    case idEntidadFinanciera_SAGA_FALABELLA:
                        nameFileBco = exportarFalabella.getNombreArchivo();
                        exportador = exportarFalabella;
                        break;
                    case idEntidadFinanciera_MULTIBANCO:
                        nameFileBco = exportarTelefonica.getNombreArchivo();
                        exportador = exportarTelefonica;
                        break;
                    case idEntidadFinanciera_CMAC_PAITA:
                        nameFileBco = exportarCajaPaita.getNombreArchivo();
                        exportador = exportarCajaPaita;
                        break;
                    case idEntidadFinanciera_BANBIF:
                        nameFileBco = exportarBanBif.getNombreArchivo();
                        exportador = exportarBanBif;
                        break;
                }
                /*CREANDO RUTA PARA EL ARCHIVO DEL BANCO*/
                ruta = directorio_tmp + "ARCHIVO_BANCOS_" + anio + "_" + mes + "/" + banco.getAbreviatura() + "/";
                verlog.info("directorio " + ruta);
                dirBco = new File(ruta);
                dirBco.mkdirs();
                try {
                    if (exportador != null) {
                        fileBco = crearArchivoBanco(banco.getAbreviatura(), nameFileBco, anio, mes);
                        bw = new BufferedWriter(new FileWriter(fileBco));
                        dibujarCabeceraArchBco(bw, exportador, cantRegistros, totalPlanilla);
                        mapBcos.put(idBanco, bw);
                        mapExportadores.put(idBanco, exportador);
                    }
                } catch (IOException e) {
                    e.printStackTrace();
                    throw e;
                }
            }
        }
    }

    private void dibujarCabeceraArchBco(BufferedWriter bw, ExportadorBancos exportador, long cantRegistros, BigDecimal totalPlanilla) {
        String head = exportador.generarCabeceraArchivo(cantRegistros, totalPlanilla);
        escribirArchivoBanco(bw, head);
    }

    private void dibujarDetallesArchBco(Map<String, BufferedWriter> mapBcos, Map<String, ExportadorBancos> mapExportadores, List<RegistroBanco> listRegistros) {
        String detalle;
        ExportadorBancos exportador;
        for (Map.Entry mpb : mapBcos.entrySet()) {
            exportador = mapExportadores.get(mpb.getKey().toString());
            for (RegistroBanco rb : listRegistros) {
                detalle = exportador.generarDetalleArchivo(rb);
                escribirArchivoBanco((BufferedWriter) mpb.getValue(), detalle);
            }
        }
    }

    private void dibujarPieArchBco(Map<String, BufferedWriter> mapBcos, long cantRegistros, BigDecimal totalPlanilla) throws Exception {
        String pie, idBanco;
        BufferedWriter bw;
        try {
            for (Map.Entry mpb : mapBcos.entrySet()) {
                idBanco = mpb.getKey().toString();
                bw = (BufferedWriter) mpb.getValue();
                Parametro idBancoT = Parametro.getEntidadFinanciera(idBanco);
                switch (idBancoT) {
                    case idEntidadFinanciera_CONTINENTAL:
                        pie = exportarContinental.generarPieArchivo(cantRegistros, totalPlanilla);
                        escribirArchivoBanco(bw, pie);
                        break;
                    case idEntidadFinanciera_SAGA_FALABELLA:
                        pie = exportarFalabella.generarPieArchivo(cantRegistros, totalPlanilla);
                        escribirArchivoBanco(bw, pie);
                        break;
                    default:
                        break;
                }
                bw.close();
            }
        } catch (Exception e) {
            throw e;
        }
    }

    private File crearArchivoBanco(String abrevBanco, String nombreArchivo, int anio, int mes) {
        File fileBco;
        String ruta = directorio_tmp + "ARCHIVO_BANCOS_" + anio + "_" + mes + "/" + abrevBanco + "/" + nombreArchivo;
        verlog.info("ruta " + ruta);
        fileBco = new File(ruta);
        return fileBco;
    }

    private void escribirArchivoBanco(BufferedWriter bw, String texto) {
        try {
            if (bw != null) {
                bw.write(texto);
            }
        } catch (IOException e) {
            e.printStackTrace();
            verlog.error(e.getMessage());
        }
    }

    private void comprimirArchivoBanco(File archComprimido, int anio, int mes) throws Exception {
        verlog.info("Archivo contenedor de comprimidos " + archComprimido);
        String ruta = directorio_tmp + "ARCHIVO_BANCOS_" + anio + "_" + mes + "/";
        File dirBcos = new File(ruta);
        try {
            if (dirBcos.exists()) {
                String comando = "tar -C " + directorio_tmp + " -czvf " + archComprimido.getAbsolutePath() + ".tar.gz " + dirBcos.getName();
                Process process = Runtime.getRuntime().exec(comando);
                process.waitFor();
                dirBcos.delete();
            }
        } catch (IOException e) {
            e.printStackTrace();
            throw e;
        }
    }

    @Override
    public synchronized void anularTicketsDeposito(List<Long> listaTickets) throws Exception {
        Session s = null;
        Transaction tx = null;
        TbDepositosComerciales deposito;
        try {
            s = Sesion.getSesionComercial();
            tx = s.beginTransaction();
            tx.begin();
            for (Long i : listaTickets) {
                deposito = tbDepositosComercialesFacadeLocal.find(s, i);
                validarTicketDepositoAAnular(deposito, i);
                anularTicketDeposito(s, deposito);
            }
            tx.commit();
        } catch (ExceptionComercial e) {
            verlog.warn(e.getMessage());
            if (tx != null) {
                tx.rollback();
            }
            throw e;
        } catch (Exception e) {
            if (tx != null) {
                tx.rollback();
            }
            verlog.warn(e.getMessage());
        } finally {
            Sesion.cerrarSession(s);
        }
    }

    private void validarTicketDepositoAAnular(TbDepositosComerciales deposito, Long idCorrTicket) {
        if (deposito == null) {
            throw new ExceptionRecaudacion("TICKET DE DEP&Oacute;SITO NUM. " + idCorrTicket + " NO EXISTE.");
        }
        Parametro idEstadoDepComT = Parametro.getEstadoDepositoComercial(String.valueOf(deposito.getIdEstadoDepositoComercialT()));
        if (Parametro.idEstadoDepositoComercialT_GENERADO.compare(idEstadoDepComT.getVal())) {
            Collection<TbRecaudacionDiaria> ticketsPago = deposito.getTbRecaudacionDiariaCollection();
            if (!ticketsPago.isEmpty()) {
                throw new ExceptionRecaudacion("TICKET DE DEP&Oacute;SITO NUM. " + deposito.getIdCorrDepositosComerciales() + " NO PUEDE SER ANULADO PORQUE EST&Aacute; UTILIZADO EN PLANILLAS DE DEP&Oacute;SITO");
            }
        } else {
            throw new ExceptionRecaudacion("EL TICKET DE DEP&Oacute;SITO NUM. " + deposito.getIdCorrDepositosComerciales() + " NO PUEDE SER ANULADO POR ENCONTRARSE EN ESTADO " + idEstadoDepComT.getDescripcion());
        }
    }

    private void anularTicketDeposito(Session s, TbDepositosComerciales deposito) {
        deposito.setIdUsuarioAnulacion(servicioUsuario.getDniUsuario());
        deposito.setFechaAnulacion(new Fecha().getDate());
        deposito.setIdEstadoDepositoComercialT(Parametro.idEstadoDepositoComercialT_ANULADO.getInt());
        s.update(deposito);
    }

    @Override
    public List<TO_Voucher> obtenerVouchersAConfirmar(Long ticketDeposito) throws Exception {
        Session s = null;
        TbDepositosComerciales deposito;
        List<TO_Voucher> listaTO = null;
        List<TbDepositosComercialesVouchersBancarios> listaVouchers;
        try {
            s = Sesion.getSesionComercial();
            deposito = tbDepositosComercialesFacadeLocal.find(s, ticketDeposito);
            validarDepositoConfirmarVoucher(deposito, ticketDeposito);
            listaVouchers = getVouchersPorDeposito(s, deposito);
            validarListaVouchers(listaVouchers, ticketDeposito);
            listaTO = Utiles_Convert_Entidad_TO.convierteListaVouchersATO(listaVouchers);
        } catch (ExceptionComercial e) {
            verlog.warn(e.getMessage());
            throw e;
        } catch (Exception e) {
            verlog.warn(e.getMessage());
        } finally {
            Sesion.cerrarSession(s);
        }
        return listaTO;
    }

    private void validarDepositoConfirmarVoucher(TbDepositosComerciales depositoComercial, Long idCorrTicket) {
        if (depositoComercial == null) {
            throw new ExceptionRecaudacion("NO EXISTE DEP&Oacute;SITO COMERCIAL CON TICKET NUM " + idCorrTicket);
        }
        Parametro idEstadoDepComT = Parametro.getEstadoDepositoComercial(String.valueOf(depositoComercial.getIdEstadoDepositoComercialT()));
        if (!Parametro.idEstadoDepositoComercialT_VOUCHERSREGISTRADOS.compare(idEstadoDepComT.getVal())) {
            throw new ExceptionRecaudacion("VOUCHERS NO REGISTRADOS. EL TICKET DE DEP&Oacute;SITO NUM. " + depositoComercial.getIdCorrDepositosComerciales() + " SE ENCUENTRA EN ESTADO " + idEstadoDepComT.getDescripcion());

        }
    }

    private List<TbDepositosComercialesVouchersBancarios> getVouchersPorDeposito(Session s, TbDepositosComerciales deposito) {
        return s.createCriteria(TbDepositosComercialesVouchersBancarios.class).add(Restrictions.eq("tbDepositosComerciales", deposito)).list();
    }

    private void validarListaVouchers(List<TbDepositosComercialesVouchersBancarios> listaVouchers, Long ticketDeposito) {
        if (listaVouchers == null || listaVouchers.isEmpty()) {
            throw new ExceptionRecaudacion("NO HAY VOUCHERS REGISTRADOS PARA EL TICKET DE DEP&Oacute;SITO NUM. " + ticketDeposito);
        }
    }

    @Override
    public synchronized void confirmarVoucherDeposito(Long idCorrVoucher) throws Exception {
        Session s = null;
        Transaction tx = null;
        TbDepositosComercialesVouchersBancarios voucher;
        try {
            s = Sesion.getSesionComercial();
            tx = s.beginTransaction();
            tx.begin();
            voucher = getTbDepositosComercialesVouchersBancarios(s, idCorrVoucher);
            validarVoucherAConfirmar(voucher, idCorrVoucher);
            realizarConfirmacionVoucherDeposito(s, voucher);
            tx.commit();
        } catch (ExceptionComercial e) {
            verlog.warn(e.getMessage());
            throw e;
        } catch (Exception e) {
            if (tx != null) {
                tx.rollback();
            }
            verlog.warn(e.getMessage());
        } finally {
            Sesion.cerrarSession(s);
        }
    }

    private TbDepositosComercialesVouchersBancarios getTbDepositosComercialesVouchersBancarios(Session s, Long idCorrVoucher) {
        return (TbDepositosComercialesVouchersBancarios) s.getNamedQuery("TbDepositosComercialesVouchersBancarios.findByIdCorrDepositosComercialesVouchersBancarios")
                .setLong("idCorrDepositosComercialesVouchersBancarios", idCorrVoucher).uniqueResult();
    }

    private void validarVoucherAConfirmar(TbDepositosComercialesVouchersBancarios voucher, Long idCorrVoucher) {
        if (voucher == null) {
            throw new ExceptionRecaudacion("NO EXISTE VOUCHER DE DEP&Oacute;SITO CON ID " + idCorrVoucher);
        }
        Parametro idEstadoVoucherT = Parametro.getEstadoVoucher(voucher.getIdEstadoVoucherT());
        if (Parametro.idEstadoVoucherT_CONFIRMADO.compare(idEstadoVoucherT.getVal())) {
            TbUsuario usuario = servicioUsuario.getUsuario(voucher.getIdUsuarioConfirmacion());
            throw new ExceptionRecaudacion("VOUCHER DE DEP&Oacute;SITO CON ID " + idCorrVoucher + " YA HA SIDO CONFIRMADO POR USUARIO " + usuario.getNombreCalculado() + " EL D&Iacute;A " + new Fecha(voucher.getFechaConfirmacion()).getFecha());
        }
    }

    private void realizarConfirmacionVoucherDeposito(Session s, TbDepositosComercialesVouchersBancarios voucher) {
        voucher.setIdEstadoVoucherT(Parametro.idEstadoVoucherT_CONFIRMADO.getVal());
        voucher.setIdUsuarioConfirmacion(servicioUsuario.getDniUsuario());
        voucher.setFechaConfirmacion(new Fecha().getDate());
        s.update(voucher);
    }

    @Override
    public synchronized void corregirVoucherDeposito(TO_Voucher tVoucher) throws Exception {
        Session s = null;
        Transaction tx = null;
        TbDepositosComercialesVouchersBancarios voucher;
        TbDepositosComerciales deposito;
        try {
            s = Sesion.getSesionComercial();
            tx = s.beginTransaction();
            tx.begin();
            voucher = getTbDepositosComercialesVouchersBancarios(s, tVoucher.getIdCorrVoucher());
            deposito = voucher.getTbDepositosComerciales();
            validarDepositoConfirmarVoucher(deposito, deposito.getIdCorrDepositosComerciales());
            validarVoucherAConfirmar(voucher, tVoucher.getIdCorrVoucher());
            realizarCorreccionVoucherDeposito(s, voucher, tVoucher);
            tx.commit();
        } catch (ExceptionComercial e) {
            verlog.warn(e.getMessage());
            throw e;
        } catch (Exception e) {
            if (tx != null) {
                tx.rollback();
            }
            verlog.warn(e.getMessage());
        } finally {
            Sesion.cerrarSession(s);
        }
    }

    private void realizarCorreccionVoucherDeposito(Session s, TbDepositosComercialesVouchersBancarios voucher, TO_Voucher tVoucher) throws Exception {
        TbBancoEmpresa banco = tbBancoEmpresaFacadeLocal.find(s, tVoucher.getIdCorrBanco());
        validarBancoRegistroVoucher(banco, tVoucher.getIdCorrBanco());
        voucher.setTbBancoEmpresa(banco);
        voucher.setNumeroOperacion(tVoucher.getNumOperacion());
        voucher.setNumeroCuentaCorrienteDeposito(tVoucher.getNumCtaCte());
        voucher.setFechaDeposito(new Fecha(tVoucher.getFechaDeposito()).getDate());
        voucher.setHoraDeposito(Fecha.getTimeFromHourString(tVoucher.getHoraDeposito()));
        voucher.setImporteDeposito(tVoucher.getMontoDeposito());
        voucher.setDiferencialDeposito(tVoucher.getDiferencialDeposito());
        voucher.setObservaciones(tVoucher.getObservaciones());
        s.update(voucher);
    }

    @Override
    public MontosVoucherBancario obtenerMontosVoucherBancario(Long ticketDeposito) throws Exception {
        Session s = null;
        MontosVoucherBancario montos = null;
        try {
            s = Sesion.getSesionComercial();
            montos = (MontosVoucherBancario) s.createSQLQuery("select * from f_obtener_montos_by_id_corr_deposito(" + ticketDeposito + ")").
                    setResultTransformer(Transformers.aliasToBean(MontosVoucherBancario.class)).uniqueResult();
        } catch (ExceptionComercial e) {
            verlog.warn(e.getMessage());
            throw e;
        } catch (Exception e) {
            verlog.warn(e.getMessage());
        } finally {
            Sesion.cerrarSession(s);
        }
        return montos;
    }

    @Override
    public TO_InfoSuministroParaPagoElectronico obtenerTO_InfoSuministroParaPagoElectronico(Long numSuministro) throws Exception {
        TO_InfoSuministroParaPagoElectronico tO_InfoSuministroParaPagoElectronico = null;
        Session s = null;
        try {
            s = Sesion.getSesionComercial();
            Integer numSistemaEPS = Parametro.codSistemaEPS_SISGECO.getInt();
            validandoEstadoSistemaEPS(s, numSistemaEPS);
            TbSuministro tbSuministro = (TbSuministro) s.getNamedQuery("TbSuministro.findByNumInscripcion")
                    .setLong("numInscripcion", numSuministro).uniqueResult();
            if (tbSuministro == null) {
                throw new ExceptionComercial("SUMINISTRO NO ENCONTRADO");
            }

            tO_InfoSuministroParaPagoElectronico = new TO_InfoSuministroParaPagoElectronico();
            tO_InfoSuministroParaPagoElectronico.setNumSuministro(tbSuministro.getNumInscripcion());
            tO_InfoSuministroParaPagoElectronico.setNombreTitularSuministro(tbSuministro.getNombreTitularSuministro());
            tO_InfoSuministroParaPagoElectronico.setDireccionPredio(tbSuministro.getDireccionPredio());
            BigDecimal deudaTotalSuministroParaPago = this.administrarPagosLocal.obtenerDeudaTotalSuministroParaPago(s, numSuministro);
            BigDecimal bigDecimalZERO = BigDecimal.ZERO;
            if (deudaTotalSuministroParaPago == null) {
                deudaTotalSuministroParaPago = bigDecimalZERO;
            }
            tO_InfoSuministroParaPagoElectronico.setDeudaTotalSuministroParaPago(deudaTotalSuministroParaPago);
            if (deudaTotalSuministroParaPago.compareTo(bigDecimalZERO) > 0) {
                String tokenGenerado = sisgeco.seguridad.helper.Funciones.generaTokenAleatorio();
                tO_InfoSuministroParaPagoElectronico.setTokenParaPago(tokenGenerado);
                generandoSessionPagoElectronico(s, tO_InfoSuministroParaPagoElectronico);
            }
        } finally {
            Sesion.cerrarSession(s);
        }
        return tO_InfoSuministroParaPagoElectronico;
    }

    private void generandoSessionPagoElectronico(Session s, TO_InfoSuministroParaPagoElectronico tO_InfoSuministroParaPagoElectronico) {
        if (tO_InfoSuministroParaPagoElectronico != null) {
            Date now = Calendar.getInstance().getTime();
            TbSesionPagoVisa tbSesionPagoVisa = new TbSesionPagoVisa();
            tbSesionPagoVisa.setNumInscripcion(tO_InfoSuministroParaPagoElectronico.getNumSuministro());
            tbSesionPagoVisa.setTotalDeuda(tO_InfoSuministroParaPagoElectronico.getDeudaTotalSuministroParaPago());
            tbSesionPagoVisa.setTokenParaPago(tO_InfoSuministroParaPagoElectronico.getTokenParaPago());
            tbSesionPagoVisa.setFechaGeneracion(now);
            s.persist(tbSesionPagoVisa);
            s.flush();
        }
    }

    private void validandoEstadoSistemaEPS(Session s, Integer numSistemaEPS) throws ExceptionComercial {
        TbSistemaEps tbSistemaEps = (TbSistemaEps) s.getNamedQuery("TbSistemaEps.findByIdSistema")
                .setInteger("idSistema", numSistemaEPS).uniqueResult();
        if (tbSistemaEps == null) {
            throw new ExceptionComercial("SISTEMA NO ENCONTRADO");
        }
        String estadoSistemaEPS = tbSistemaEps.getIdEstadoSistemaT();
        Parametro param = Parametro.getEstadoSistemaEPS(estadoSistemaEPS);
        String mensajeSistema = "";
        Boolean sistemaBloqueado = Boolean.FALSE;
        switch (param) {
            case idEstadoSistemaT_FACTURACION:
                mensajeSistema = "SISTEMA EN ESTADO: " + param.getDescripcion();
                sistemaBloqueado = Boolean.TRUE;
                break;
            case idEstadoSistemaT_ACTUALIZACIONSISTEMA:
                mensajeSistema = param.getDescripcion();
                sistemaBloqueado = Boolean.TRUE;
                break;
        }
        if(sistemaBloqueado){
            throw new ExceptionComercial(mensajeSistema);
        }
    }

    @Override
    public TO_InfoSuministroParaPagoElectronico obtenerTO_InfoSuministroParaPagoElectronicoVigente(String tokenParaPago) throws Exception {
        TO_InfoSuministroParaPagoElectronico tO_InfoSuministroParaPagoElectronico = null;
        Session s = null;
        try {
            s = Sesion.getSesionComercial();
            Integer numSistemaEPS = Parametro.codSistemaEPS_SISGECO.getInt();
            validandoEstadoSistemaEPS(s, numSistemaEPS);
            TbSesionPagoVisa tbSesionPagoVisa = (TbSesionPagoVisa) s.getNamedQuery("TbSesionPagoVisa.findByTokenParaPago").setString("tokenParaPago", tokenParaPago).uniqueResult();

            if (tbSesionPagoVisa == null) {
                throw new ExceptionComercial("NO SE ENCONTRÓ SESIÓN DE PAGO");
            }
            if (tbSesionPagoVisa.getFlagSesionPagoFinalizada()) {
                throw new ExceptionComercial("SESIÓN DE PAGO FINALIZADA");
            }
            if (tbSesionPagoVisa.getFechaFinalizacionSesion() != null) {
                long fechaFinalizacionSesionLong = tbSesionPagoVisa.getFechaFinalizacionSesion().getTime();
                long fechaActualLong = new Date().getTime();
                long tresMinutosEnMilisegundos = 3 * 60 * 1000L; //3 MINUTOS
                long fechaActualLongMasTresMinutos = fechaActualLong + tresMinutosEnMilisegundos;
                if (fechaFinalizacionSesionLong <= fechaActualLongMasTresMinutos) {
                    tbSesionPagoVisa.setFlagSesionPagoFinalizada(Boolean.TRUE);
                    s.update(tbSesionPagoVisa);
                    s.flush();
                    throw new ExceptionComercial("SESIÓN DE PAGO A EXPIRADO");
                }
            }
            tO_InfoSuministroParaPagoElectronico = convierteTbSesionPagoVisaATO(tbSesionPagoVisa);
        } finally {
            Sesion.cerrarSession(s);
        }
        return tO_InfoSuministroParaPagoElectronico;
    }

    @Override
    public void actualizarFechaFinalizacionSesion(String tokenParaPago, Date fechaFinalizacionSesion) throws Exception {
        Session s = null;
        try {
            s = Sesion.getSesionComercial();
            TbSesionPagoVisa tbSesionPagoVisa = (TbSesionPagoVisa) s.getNamedQuery("TbSesionPagoVisa.findByTokenParaPago")
                    .setString("tokenParaPago", tokenParaPago).uniqueResult();
            if (tbSesionPagoVisa == null) {
                throw new ExceptionComercial("NO SE ENCONTRÓ SESIÓN DE PAGO");
            }
            if (tbSesionPagoVisa.getFlagSesionPagoFinalizada()) {
                throw new ExceptionComercial("SESIÓN DE PAGO FINALIZADA");
            }
            if (tbSesionPagoVisa.getFechaFinalizacionSesion() != null) {
                throw new ExceptionComercial("SESIÓN DE PAGO YA TIENE FECHA DE FINALIZACIÓN");
            }
            tbSesionPagoVisa.setFechaFinalizacionSesion(fechaFinalizacionSesion);
            s.update(tbSesionPagoVisa);
            s.flush();
        } finally {
            Sesion.cerrarSession(s);
        }
    }

    private TO_InfoSuministroParaPagoElectronico convierteTbSesionPagoVisaATO(TbSesionPagoVisa tbSesionPagoVisa) {
        TO_InfoSuministroParaPagoElectronico tO_InfoSuministroParaPagoElectronico = null;
        if (tbSesionPagoVisa != null) {
            tO_InfoSuministroParaPagoElectronico = new TO_InfoSuministroParaPagoElectronico();
            tO_InfoSuministroParaPagoElectronico.setIdCorrSesionPagoVisa(tbSesionPagoVisa.getIdCorrSesionPagoVisa());
            tO_InfoSuministroParaPagoElectronico.setNumSuministro(tbSesionPagoVisa.getNumInscripcion());
            tO_InfoSuministroParaPagoElectronico.setDeudaTotalSuministroParaPago(tbSesionPagoVisa.getTotalDeuda());
            tO_InfoSuministroParaPagoElectronico.setFlagFinSessionEstablecido(tbSesionPagoVisa.getFechaFinalizacionSesion() != null);
            tO_InfoSuministroParaPagoElectronico.setTokenSeguridadVisa(tbSesionPagoVisa.getTokenSeguridadVisa());
            tO_InfoSuministroParaPagoElectronico.setTokenSessionVisa(tbSesionPagoVisa.getTokenSessionVisa());
        }
        return tO_InfoSuministroParaPagoElectronico;
    }

    @Override
    public TO_InfoSuministroParaPagoElectronico obtenerTO_InfoSuministroParaPagoElectronicoSinSession(Long numSuministro) throws Exception {
        TO_InfoSuministroParaPagoElectronico tO_InfoSuministroParaPagoElectronico = null;
        Session s = null;
        try {
            s = Sesion.getSesionComercial();
            Integer numSistemaEPS = Parametro.codSistemaEPS_SISGECO.getInt();
            validandoEstadoSistemaEPS(s, numSistemaEPS);
            TbSuministro tbSuministro = (TbSuministro) s.getNamedQuery("TbSuministro.findByNumInscripcion")
                    .setLong("numInscripcion", numSuministro).uniqueResult();
            if (tbSuministro == null) {
                throw new ExceptionComercial("SUMINISTRO NO ENCONTRADO");
            }

            tO_InfoSuministroParaPagoElectronico = new TO_InfoSuministroParaPagoElectronico();
            tO_InfoSuministroParaPagoElectronico.setNumSuministro(tbSuministro.getNumInscripcion());
            tO_InfoSuministroParaPagoElectronico.setNombreTitularSuministro(tbSuministro.getNombreTitularSuministro());
            tO_InfoSuministroParaPagoElectronico.setDireccionPredio(tbSuministro.getDireccionPredio());
            BigDecimal deudaTotalSuministroParaPago = this.administrarPagosLocal.obtenerDeudaTotalSuministroParaPago(s, numSuministro);
            BigDecimal bigDecimalZERO = BigDecimal.ZERO;
            if (deudaTotalSuministroParaPago == null) {
                deudaTotalSuministroParaPago = bigDecimalZERO;
            }
            tO_InfoSuministroParaPagoElectronico.setDeudaTotalSuministroParaPago(deudaTotalSuministroParaPago);
        } finally {
            Sesion.cerrarSession(s);
        }
        return tO_InfoSuministroParaPagoElectronico;
    }

    @Override
    public synchronized void registrarVouchersDepositoCorregir(Long idCorrTicket, String codigoCheque, List<TO_Voucher> lVouchers) throws Exception {
        Session s = null;
        Transaction tx = null;
        TbDepositosComercialesVouchersBancarios tbVoucher;
        TbCheque tbCheque;
        TbDepositosComerciales depositoComercial;
        TbBancoEmpresa banco;
        TbUsuario usuario = servicioUsuario.getUsuario();
        List<TbDepositosComercialesRemitoDetalle> listRemito;
        Boolean esCheque;
        if (usuario != null) {
            String idUsuario = usuario.getIdUsuario();
            try {
                s = Sesion.getSesionComercial();
                TbSupervisor tbSupervisor = tbSupervisorFacadeLocal.buscar(s, idUsuario);
                if (tbSupervisor != null && tbSupervisor.getFlagHabilitado()) {
                    tx = s.getTransaction();
                    tx.begin();
                    depositoComercial = tbDepositosComercialesFacadeLocal.find(s, idCorrTicket);
                    if (depositoComercial == null) {
                        throw new ExceptionRecaudacion("NO EXISTE DEP&Oacute;SITO COMERCIAL CON TICKET NUM " + idCorrTicket);
                    }
                    listRemito = new ArrayList<TbDepositosComercialesRemitoDetalle>(depositoComercial.getTbDepositosComercialesRemitoDetalleCollection());
                    esCheque = (codigoCheque != null && !codigoCheque.isEmpty());
                    tbCheque = esCheque ? tbChequeFacadeLocal.buscarXCodChequeGenAndTCheque(s, codigoCheque, Parametro.idTipoChequeTransferenciaT_CHEQUE.getVal()) : null;
                    verificarMontoVouchersParaDeposito(lVouchers, listRemito, esCheque, tbCheque);
                    for (TO_Voucher voucher : lVouchers) {
                        banco = tbBancoEmpresaFacadeLocal.find(s, voucher.getIdCorrBanco());
                        validarBancoRegistroVoucher(banco, voucher.getIdCorrBanco());
                        tbVoucher = generarVoucherDeposito(voucher, depositoComercial, banco, tbCheque, idUsuario);
                        tbVoucher.setObservaciones("SE AGREGÓ EN OPCIÓN CORREGIR VOUCHER DE DEPÓSITO");
                        s.save(tbVoucher);
                    }
                    tx.commit();
                } else {
                    throw new ExceptionRecaudacion("SUPERVISOR NO SE ENCUENTRA REGISTRADO O NO EST&Aacute; HABILITADO");
                }
            } catch (ExceptionComercial e) {
                verlog.warn(e.getMessage());
                if (tx != null) {
                    tx.rollback();
                }
                throw e;
            } catch (RuntimeException e) {
                verlog.warn(e.getMessage(), e);
                if (tx != null) {
                    tx.rollback();
                }
                throw e;
            } finally {
                Sesion.cerrarSession(s);
            }
        } else {
            throw new ExceptionRecaudacion("NO SE HA PODIDO IDENTIFICAR AL USUARIO");
        }
    }

    @Override
    public void actualizarFechaFinalizacionSesionNeoVISA(String tokenParaPago, String tokenSeguridadVISA, String tokenSessionVISA, Date fechaFinalizacionSesion) throws Exception {
        Session s = null;
        try {
            s = Sesion.getSesionComercial();
            TbSesionPagoVisa tbSesionPagoVisa = (TbSesionPagoVisa) s.getNamedQuery("TbSesionPagoVisa.findByTokenParaPago")
                    .setString("tokenParaPago", tokenParaPago).uniqueResult();
            if (tbSesionPagoVisa == null) {
                throw new ExceptionComercial("NO SE ENCONTRÓ SESIÓN DE PAGO");
            }
            if (tbSesionPagoVisa.getFlagSesionPagoFinalizada()) {
                throw new ExceptionComercial("SESIÓN DE PAGO FINALIZADA");
            }
            if (tbSesionPagoVisa.getFechaFinalizacionSesion() != null) {
                throw new ExceptionComercial("SESIÓN DE PAGO YA TIENE FECHA DE FINALIZACIÓN");
            }
            tbSesionPagoVisa.setFechaFinalizacionSesion(fechaFinalizacionSesion);
            tbSesionPagoVisa.setTokenSeguridadVisa(tokenSeguridadVISA);
            tbSesionPagoVisa.setTokenSessionVisa(tokenSessionVISA);
            s.update(tbSesionPagoVisa);
            s.flush();
        } finally {
            Sesion.cerrarSession(s);
        }
    }

    @Override
    public Boolean ultimoCorteSuministroEsCorteDrastico(Long num_inscripcion) throws Exception {
        Session s = null;
        Boolean ultimoCorteSuministroEsCorteDrastico = Boolean.FALSE;
        try {
            s = Sesion.getSesionComercial();
            ultimoCorteSuministroEsCorteDrastico = this.beanBindingRecaudacionDAOLocal.ultimoCorteSuministroEsCorteDrastico(s, num_inscripcion);
        } finally {
            Sesion.cerrarSession(s);
        }
        return ultimoCorteSuministroEsCorteDrastico;
    }

    @Override
    public TO_InfoDeudaTotalSuministro obtenerTO_InfoDeudaTotalSuministro(Long numSuministro) throws Exception {
        TO_InfoDeudaTotalSuministro tO_InfoDeudaTotalSuministro = null;
        Session s = null;
        try {
            s = Sesion.getSesionComercial();
            TbSuministro tbSuministro = (TbSuministro) s.getNamedQuery("TbSuministro.findByNumInscripcion")
                    .setLong("numInscripcion", numSuministro).uniqueResult();
            if (tbSuministro == null) {
                throw new ExceptionComercial("SUMINISTRO NO ENCONTRADO");
            }

            tO_InfoDeudaTotalSuministro = new TO_InfoDeudaTotalSuministro();
            tO_InfoDeudaTotalSuministro.setNumSuministro(tbSuministro.getNumInscripcion());
            tO_InfoDeudaTotalSuministro.setNombreTitularSuministro(tbSuministro.getNombreTitularSuministro());
            tO_InfoDeudaTotalSuministro.setDireccionPredio(tbSuministro.getDireccionPredio());
            BigDecimal deudaTotalSuministroParaPago = this.administrarPagosLocal.obtenerDeudaTotalSuministroParaPago(s, numSuministro);
            BigDecimal bigDecimalZERO = BigDecimal.ZERO;
            if (deudaTotalSuministroParaPago == null) {
                deudaTotalSuministroParaPago = bigDecimalZERO;
            }
            tO_InfoDeudaTotalSuministro.setDeudaTotalSuministroParaPago(deudaTotalSuministroParaPago);
            Short estadoReciboFacturacionPendiente = Parametro.IdEstadoPagoRF_PENDIENTE.getShort();
            Short estadoReciboFacturacionEnNC = Parametro.IdEstadoPagoRF_EN_NOTA_CREDITO.getShort();
            Short estadoReciboFacturacionEnND = Parametro.IdEstadoPagoRF_EN_NOTA_DEBITO.getShort();
            Short[] arregloEstadosReciboFacturacion = {estadoReciboFacturacionPendiente, estadoReciboFacturacionEnNC, estadoReciboFacturacionEnND};
            Boolean booleanFalse = Boolean.FALSE;
            TbReciboFacturacion tbReciboFacturacion = (TbReciboFacturacion) s.createCriteria(TbReciboFacturacion.class)
                    .add(Restrictions.eq("tbSuministro.numInscripcion", numSuministro))
                    .add(Restrictions.in("idEstadoReciboT", arregloEstadosReciboFacturacion))
                    .add(Restrictions.eq("flagEnConvenio", booleanFalse))
                    .add(Restrictions.eq("flagJudicial", booleanFalse))
                    .add(Restrictions.eq("flagSaneado", booleanFalse))
                    .add(Restrictions.eq("flagCanceladoAnticipo", booleanFalse))
                    .add(Restrictions.eq("flagResponsabilidadPago", booleanFalse))
                    .addOrder(Order.asc("idCorrRecfac"))
                    .setMaxResults(1)
                    .uniqueResult();
            if (tbReciboFacturacion != null) {
                tO_InfoDeudaTotalSuministro.setNumeroUltimoReciboPendientePago(tbReciboFacturacion.getReccolSerie() + "-" + tbReciboFacturacion.getReccolCodigo() + "-" + tbReciboFacturacion.getReccolVerificacion());
                Fecha fechaVencimiento = new Fecha(tbReciboFacturacion.getFechaVencimiento());
                tO_InfoDeudaTotalSuministro.setFechaVencimientoUltimoReciboPendientePago(fechaVencimiento.getFecha());
            }
        } finally {
            Sesion.cerrarSession(s);
        }
        return tO_InfoDeudaTotalSuministro;
    }
    
    @Override
    public TO_InfoSuministroParaPagoElectronico obtenerInformacionSuministroParaPagoElectronico_Especial(Long numSuministro) throws Exception {
        TO_InfoSuministroParaPagoElectronico tO_InfoSuministroParaPagoElectronico = null;
        Session s = null;
        try {
            s = Sesion.getSesionComercial();
            Integer numSistemaEPS = Parametro.codSistemaEPS_SISGECO.getInt();
            validandoEstadoSistemaEPS(s, numSistemaEPS);
            TbSuministro tbSuministro = (TbSuministro) s.getNamedQuery("TbSuministro.findByNumInscripcion")
                    .setLong("numInscripcion", numSuministro).uniqueResult();
            if (tbSuministro == null) {
                throw new ExceptionComercial("SUMINISTRO NO ENCONTRADO");
            }

            tO_InfoSuministroParaPagoElectronico = new TO_InfoSuministroParaPagoElectronico();
            tO_InfoSuministroParaPagoElectronico.setNumSuministro(tbSuministro.getNumInscripcion());
            tO_InfoSuministroParaPagoElectronico.setNombreTitularSuministro(tbSuministro.getNombreTitularSuministro());
            tO_InfoSuministroParaPagoElectronico.setDireccionPredio(tbSuministro.getDireccionPredio());
            BigDecimal deudaTotalSuministroParaPago = this.administrarPagosLocal.obtenerDeudaTotalSuministroParaPago(s, numSuministro);
            BigDecimal bigDecimalZERO = BigDecimal.ZERO;
            if (deudaTotalSuministroParaPago == null) {
                deudaTotalSuministroParaPago = bigDecimalZERO;
            }
            tO_InfoSuministroParaPagoElectronico.setDeudaTotalSuministroParaPago(deudaTotalSuministroParaPago);
            if (deudaTotalSuministroParaPago.compareTo(bigDecimalZERO) > 0) {
                List<SuministroDocumentosNegocio> listaSuministroDocumentosNegocio = this.pendientesobtenerListaSuministroDocumentosNegocio(s, numSuministro);
                tO_InfoSuministroParaPagoElectronico.setListaDocumentosNegocioPendientes(listaSuministroDocumentosNegocio);
                String tokenGenerado = sisgeco.seguridad.helper.Funciones.generaTokenAleatorio();
                tO_InfoSuministroParaPagoElectronico.setTokenParaPago(tokenGenerado);
                generandoSessionPagoElectronico(s, tO_InfoSuministroParaPagoElectronico);
            }
        } finally {
            Sesion.cerrarSession(s);
        }
        return tO_InfoSuministroParaPagoElectronico;
    }
    private List<SuministroDocumentosNegocio> pendientesobtenerListaSuministroDocumentosNegocio(Session s, Long numSuministro) throws Exception{
        List<SuministroDocumentosNegocio> pendientes = new ArrayList<SuministroDocumentosNegocio>(1);
        List<TbReciboFacturacion> listaRecibos;
        List<TbNota> listaNotas;
        List<TbNotaCobranza> listaNotasCobranza;
        int anioFact, mesFact;
        TbReciboFacturacion fact;
        TbReciboColateral col;
        listaRecibos = beanBindingRecaudacionDAOLocal.buscarRecibos_del_SuministroPendiente(s, numSuministro);
        listaNotas = beanBindingRecaudacionDAOLocal.buscarNotas_del_SuministroPendiente(s, numSuministro);
        listaNotasCobranza = beanBindingRecaudacionDAOLocal.buscarNotasCobranza_del_SuministroPendiente(s, numSuministro);
        for (TbReciboFacturacion recibof : listaRecibos) {
            pendientes.add(new SuministroDocumentosNegocio(numSuministro, recibof.getIdCorrRecfac(),
                    recibof.getReccolSerie(), recibof.getReccolCodigo(), recibof.getReccolVerificacion(),
                    Parametro.IdTipoDocumentoSustento_RF.getInt(), recibof.getTotalPendiente(), recibof.getIgvCalculado(), recibof.getRedondeo(),
                    recibof.getMesFacturacion(), recibof.getAnioFacturacion(),
                    new Fecha(recibof.getFechaEmision()).getFecha(), new Fecha(recibof.getFechaVencimiento()).getFecha()));
        }
        for (TbNota nota : listaNotas) {
            fact = nota.getTbReciboFacturacion();
            col = nota.getTbReciboColateral();
            if (col != null) {
                Fecha fecCol = new Fecha(col.getFechaEmision());
                anioFact = fecCol.getAnio();
                mesFact = fecCol.getMes() + 1;
            } else {
                if (fact == null) {
                    if(nota.getIdTipoNota()== Parametro.IdTipoNotaT_PAGO.getShort()){
                        throw new ExceptionRecaudacion("TIENE NOTA DE PAGO PENDIENTE. DEBE PRIMERO PAGAR LA NOTA");
                    }else{
                        Fecha fechaNota = new Fecha(nota.getFechaEmision());
                        anioFact = fechaNota.getAnio();
                        mesFact = fechaNota.getMes()+1;
                    }
                }else{
                    anioFact = fact.getAnioFacturacion();
                    mesFact = fact.getMesFacturacion();
                }
            }
            if (Parametro.getTipoNota(nota.getIdTipoNota()) == Parametro.IdTipoNotaT_DEBITO) {
                pendientes.add(new SuministroDocumentosNegocio(numSuministro, nota.getIdCorrTbNota(),
                        nota.getNotaSerie(), nota.getNotaCodigo(), nota.getNotaVerificacion(),
                        Parametro.IdTipoDocumentoSustento_ND.getInt(), nota.getTotalNota(), nota.getIgvCalculado(), nota.getRedondeo(),
                        mesFact, anioFact, new Fecha(nota.getFechaEmision()).getFecha(), new Fecha(nota.getFechaVencimiento()).getFecha()));
            } else if (Parametro.getTipoNota(nota.getIdTipoNota()) == Parametro.IdTipoNotaT_CREDITO) {
                pendientes.add(new SuministroDocumentosNegocio(numSuministro, nota.getIdCorrTbNota(),
                        nota.getNotaSerie(), nota.getNotaCodigo(), nota.getNotaVerificacion(),
                        Parametro.IdTipoDocumentoSustento_NC.getInt(), nota.getTotalNota().negate(), nota.getIgvCalculado(), nota.getRedondeo(),
                        mesFact, anioFact, new Fecha(nota.getFechaEmision()).getFecha(), new Fecha(nota.getFechaVencimiento()).getFecha()));
            }
        }
        Calendar calendario = Calendar.getInstance();
        for (TbNotaCobranza ncob : listaNotasCobranza) {
            calendario.setTime(ncob.getFechaEmision());
            Parametro parametroTipoOrigenNotaCobranza = Parametro.getTipoOrigenNotaCobranza(ncob.getIdTipoOrigenNotaCobranzaT());
            if (parametroTipoOrigenNotaCobranza != null) {
                switch (parametroTipoOrigenNotaCobranza) {
                    case IdTipoOrigenNotaCobranza_REGULARIZACION_POR_SALDO_PENDIENTE:
                    case IdTipoOrigenNotaCobranza_REGULARIZACION_DE_REFINANCIAMIENTO:
                    case IdTipoOrigenNotaCobranza_ANULACION_PAGO_FAVOR:
                    case IdTipoOrigenNotaCobranza_ANTICIPO_FACTURADO:
                        pendientes.add(new SuministroDocumentosNegocio(numSuministro, ncob.getIdCorrNcob(),
                                ncob.getNcobSerie(), ncob.getNcobCodigo(), ncob.getNcobVerificacion(),
                                Parametro.IdTipoDocumentoSustento_NCOB.getInt(), ncob.getTotalPendiente(), BigDecimal.ZERO, ncob.getRedondeo(),
                                calendario.get(Calendar.MONTH) + 1, calendario.get(Calendar.YEAR),
                                new Fecha(ncob.getFechaEmision()).getFecha(), new Fecha().getFecha()
                        ));
                        break;
                    default:
                        pendientes.add(new SuministroDocumentosNegocio(numSuministro, ncob.getIdCorrNcob(),
                                ncob.getNcobSerie(), ncob.getNcobCodigo(), ncob.getNcobVerificacion(),
                                Parametro.IdTipoDocumentoSustento_NCOB.getInt(), ncob.getTotalPendiente().negate(), BigDecimal.ZERO, ncob.getRedondeo(),
                                calendario.get(Calendar.MONTH) + 1, calendario.get(Calendar.YEAR),
                                new Fecha(ncob.getFechaEmision()).getFecha(), new Fecha().getFecha()
                        ));
                        break;
                }
            }
        }

        if (pendientes.isEmpty()) {
            throw new ExceptionRecaudacion("SUMINISTRO NO TIENE RECIBOS DE FACTURACIÓN PENDIENTES DE PAGO");
        } else {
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
        }
        return pendientes;
    }
    
    @Override
    public void actualizarFechaFinalizacionSesion_PagoEspecial(String tokenParaPago, Date fechaFinalizacionSesion, List<TbSesionPagoVisaDetalleRecibos> listaSesionPagoVisaDetalleRecibos, BigDecimal montoTotalAPagar) throws Exception {
        Session s = null;
        try {
            s = Sesion.getSesionComercial();
            TbSesionPagoVisa tbSesionPagoVisa = (TbSesionPagoVisa) s.getNamedQuery("TbSesionPagoVisa.findByTokenParaPago")
                    .setString("tokenParaPago", tokenParaPago).uniqueResult();
            if (tbSesionPagoVisa == null) {
                throw new ExceptionComercial("NO SE ENCONTRÓ SESIÓN DE PAGO");
            }
            if (tbSesionPagoVisa.getFlagSesionPagoFinalizada()) {
                throw new ExceptionComercial("SESIÓN DE PAGO FINALIZADA");
            }
            if (tbSesionPagoVisa.getFechaFinalizacionSesion() != null) {
                throw new ExceptionComercial("SESIÓN DE PAGO YA TIENE FECHA DE FINALIZACIÓN");
            }
            tbSesionPagoVisa.setFechaFinalizacionSesion(fechaFinalizacionSesion);
            tbSesionPagoVisa.setMontoPagado(montoTotalAPagar);
            s.update(tbSesionPagoVisa);
            s.flush();
            for(TbSesionPagoVisaDetalleRecibos tbSesionPagoVisaDetalleRecibos : listaSesionPagoVisaDetalleRecibos){
                tbSesionPagoVisaDetalleRecibos.setTbSesionPagoVisa(tbSesionPagoVisa);
                s.save(tbSesionPagoVisaDetalleRecibos);
                s.flush();
            }
        } finally {
            Sesion.cerrarSession(s);
        }
    }
    
    @Override
    public void validandoEstadoSistemaEPS(Integer numSistemaEPS) throws Exception {
        Session s = null;
        try {
            s = Sesion.getSesionComercial();
            TbSistemaEps tbSistemaEps = (TbSistemaEps) s.getNamedQuery("TbSistemaEps.findByIdSistema")
                    .setInteger("idSistema", numSistemaEPS).uniqueResult();
            if (tbSistemaEps == null) {
                throw new ExceptionComercial("SISTEMA NO ENCONTRADO");
            }
            String estadoSistemaEPS = tbSistemaEps.getIdEstadoSistemaT();
            Parametro param = Parametro.getEstadoSistemaEPS(estadoSistemaEPS);
            String mensajeSistema = "";
            Boolean sistemaBloqueado = Boolean.FALSE;
            switch (param) {
                case idEstadoSistemaT_FACTURACION:
                    mensajeSistema = "SISTEMA EN ESTADO: " + param.getDescripcion();
                    sistemaBloqueado = Boolean.TRUE;
                    break;
                case idEstadoSistemaT_ACTUALIZACIONSISTEMA:
                    mensajeSistema = param.getDescripcion();
                    sistemaBloqueado = Boolean.TRUE;
                    break;
            }
            if(sistemaBloqueado){
                throw new ExceptionComercial(mensajeSistema);
            }
        } finally {
            Sesion.cerrarSession(s);
        }
    }
    
    @Override
    public TO_InfoComprobanteParaPagoElectronico obtenerTO_InfoComprobanteParaPagoElectronico(String serieRecibo, String codigoRecibo, String verificacionRecibo, String tipoComprobante) throws Exception {
        TO_InfoComprobanteParaPagoElectronico tO_InfoComprobanteParaPagoElectronico = null;
        Session s = null;
        try {
            s = Sesion.getSesionComercial();
            Integer numSistemaEPS = Parametro.codSistemaEPS_SISGECO.getInt();
            validandoEstadoSistemaEPS(s, numSistemaEPS);
            Parametro param = Parametro.getTipoComprobantePagarPaginaWEB(tipoComprobante);
            if(param == null){
                throw new ExceptionComercial("TIPO DE COMPROBANTE A PAGAR NO ENCONTRADO");
            }
            switch (param) {
                case idTipoComprobantePagarPaginaWEB_NOTA_DE_PAGO:
                    tO_InfoComprobanteParaPagoElectronico = obteniendoInformacionNotaPago(s, serieRecibo, codigoRecibo, verificacionRecibo);
                    break;
                case idTipoComprobantePagarPaginaWEB_RECIBO_COLATERAL:
                    tO_InfoComprobanteParaPagoElectronico = obteniendoInformacionReciboColateral(s, serieRecibo, codigoRecibo, verificacionRecibo);
                    break;
                case idTipoComprobantePagarPaginaWEB_COMPROBANTE_ELECTRONICO:
                    tO_InfoComprobanteParaPagoElectronico = obteniendoInformacionComprobanteElectronico(s, serieRecibo, codigoRecibo, verificacionRecibo);
                    break;
                default:
                    throw new ExceptionComercial("TIPO DE COMPROBANTE A PAGAR: " + param.getDescripcion() + ". NO SE PUEDE CANCELAR EN ESTA OPCIÓN.");
            }
        } finally {
            Sesion.cerrarSession(s);
        }
        return tO_InfoComprobanteParaPagoElectronico;
    }
    
    private TO_InfoComprobanteParaPagoElectronico obteniendoInformacionNotaPago(Session s, String serieRecibo, String codigoRecibo, String verificacionRecibo){
        TO_InfoComprobanteParaPagoElectronico tO_InfoComprobanteParaPagoElectronico = null;
        TbNota tbNotaTemp = (TbNota) s.createCriteria(TbNota.class).add(Expression.eq("notaSerie", serieRecibo))
                .add(Expression.eq("notaCodigo", codigoRecibo))
                .add(Expression.eq("notaVerificacion", verificacionRecibo))
                .setMaxResults(1)
                .uniqueResult();
        if (tbNotaTemp == null) {
            throw new ExceptionComercial("NOTA DE PAGO NO ENCONTRADA");
        }
        Parametro tipoNota = Parametro.getTipoNota(tbNotaTemp.getIdTipoNota());
        if (tipoNota == null) {
            throw new ExceptionComercial("TIPO DE NOTA NO ENCONTRADO");
        }
        switch (tipoNota) {
            case IdTipoNotaT_PAGO:
                break;
            default:
                throw new ExceptionComercial("ES NOTA DE " + tipoNota.getDescripcion() + ". NO SE PUEDE CANCELAR EN ESTA OPCIÓN.");
        }
        if (tbNotaTemp.getFlagSaneado()) {
            throw new ExceptionComercial("NOTA DE PAGO SE ENCUENTRA SANEADA");
        }
        if (tbNotaTemp.getFlagJudicial()) {
            throw new ExceptionComercial("NOTA DE PAGO SE ENCUENTRA EN JUDICIAL");
        }
        Parametro estadoPagoNota = Parametro.getEstadoPagoN(tbNotaTemp.getIdEstadoNotaT());
        if(estadoPagoNota == null){
            throw new ExceptionComercial("ESTADO DE NOTA NO ENCONTRADO");
        }
        switch (estadoPagoNota) {
            case IdEstadoPagoN_PENDIENTE:
                break;
            default:
                throw new ExceptionComercial("LA NOTA DE PAGO SE ENCUENTRA EN ESTADO: " + estadoPagoNota.getDescripcion() + ". ");
        }

        tO_InfoComprobanteParaPagoElectronico = new TO_InfoComprobanteParaPagoElectronico();
        tO_InfoComprobanteParaPagoElectronico.setNumSuministro(tbNotaTemp.getNumInscripcion());
        tO_InfoComprobanteParaPagoElectronico.setNombreTitularSuministro(tbNotaTemp.getNombreCompletoCliente());
        tO_InfoComprobanteParaPagoElectronico.setDireccionPredio(tbNotaTemp.getDireccionCompleta());
        tO_InfoComprobanteParaPagoElectronico.setNumeroDocumentoPagar(tbNotaTemp.getNotaSerie()+""+tbNotaTemp.getNotaCodigo());
        BigDecimal montoTotalPagarComprobante = tbNotaTemp.getTotalPagoUsuario();
        BigDecimal bigDecimalZERO = BigDecimal.ZERO;
        if (montoTotalPagarComprobante == null) {
            montoTotalPagarComprobante = bigDecimalZERO;
        }
        tO_InfoComprobanteParaPagoElectronico.setDeudaTotalSuministroParaPago(montoTotalPagarComprobante);
        if (montoTotalPagarComprobante.compareTo(bigDecimalZERO) > 0) {
            List<SuministroDocumentosNegocio> listaSuministroDocumentosNegocio = new ArrayList<SuministroDocumentosNegocio>(1);
            Fecha fechaNota = new Fecha(tbNotaTemp.getFechaEmision());
            int anioFact = fechaNota.getAnio();
            int mesFact = fechaNota.getMes()+1;
            SuministroDocumentosNegocio suminitroDocumentosNegocio = new SuministroDocumentosNegocio(tbNotaTemp.getNumInscripcion(), tbNotaTemp.getIdCorrTbNota(),
                        tbNotaTemp.getNotaSerie(), tbNotaTemp.getNotaCodigo(), tbNotaTemp.getNotaVerificacion(),
                        Parametro.IdTipoDocumentoSustento_NP.getInt(), tbNotaTemp.getTotalPagoUsuario(), tbNotaTemp.getIgvCalculado(), tbNotaTemp.getRedondeo(),
                        mesFact, anioFact, new Fecha(tbNotaTemp.getFechaEmision()).getFecha(), new Fecha(tbNotaTemp.getFechaVencimiento()).getFecha());
            listaSuministroDocumentosNegocio.add(suminitroDocumentosNegocio);
            tO_InfoComprobanteParaPagoElectronico.setListaDocumentosNegocioPendientes(listaSuministroDocumentosNegocio);
            String tokenGenerado = sisgeco.seguridad.helper.Funciones.generaTokenAleatorio();
            tO_InfoComprobanteParaPagoElectronico.setTokenParaPago(tokenGenerado);
            generandoSessionPagoElectronicoDeComprobante(s, tO_InfoComprobanteParaPagoElectronico);
        }else{
            throw new ExceptionComercial("MONTO A PAGAR DE NOTA DE PAGO ES DE S/. "+montoTotalPagarComprobante+". MONTO A PAGAR DEBE SER MAYO A CERO");
        }
        
        return tO_InfoComprobanteParaPagoElectronico;
    }
    
    private void generandoSessionPagoElectronicoDeComprobante(Session s, TO_InfoComprobanteParaPagoElectronico tO_InfoComprobanteParaPagoElectronico) {
        if (tO_InfoComprobanteParaPagoElectronico != null) {
            Date now = Calendar.getInstance().getTime();
            TbSesionPagoVisa tbSesionPagoVisa = new TbSesionPagoVisa();
            if(tO_InfoComprobanteParaPagoElectronico.getNumSuministro() != null){
                tbSesionPagoVisa.setNumInscripcion(tO_InfoComprobanteParaPagoElectronico.getNumSuministro());
            }else{
                tbSesionPagoVisa.setNumeroDocumentoPagar(tO_InfoComprobanteParaPagoElectronico.getNumeroDocumentoPagar());
            }
            tbSesionPagoVisa.setTotalDeuda(tO_InfoComprobanteParaPagoElectronico.getDeudaTotalSuministroParaPago());
            tbSesionPagoVisa.setTokenParaPago(tO_InfoComprobanteParaPagoElectronico.getTokenParaPago());
            tbSesionPagoVisa.setFechaGeneracion(now);
            s.persist(tbSesionPagoVisa);
            s.flush();
        }
    }
    
    private TO_InfoComprobanteParaPagoElectronico obteniendoInformacionReciboColateral(Session s, String serieRecibo, String codigoRecibo, String verificacionRecibo){
        TO_InfoComprobanteParaPagoElectronico tO_InfoComprobanteParaPagoElectronico = null;
        TbReciboColateral tbReciboColateral = (TbReciboColateral) s.createCriteria(TbReciboColateral.class)
                .setFetchMode("tbSolicitudServicio", FetchMode.JOIN)
                .add(Expression.eq("reccolSerie", serieRecibo))
                .add(Expression.eq("reccolCodigo", codigoRecibo))
                .add(Expression.eq("reccolVerificacion", verificacionRecibo))
                .setMaxResults(1).uniqueResult();
        if (tbReciboColateral == null) {
            throw new ExceptionComercial("RECIBO COLATERAL NO ENCONTRAD0");
        }
        if (tbReciboColateral.getFlagEnConvenio()) {
            throw new ExceptionComercial("RECIBO COLATERAL EN CONVENIO");
        }
        Parametro estadoPagoReciboColateral = Parametro.getEstadoPagoRC((short)tbReciboColateral.getIdEstadoReciboT());
        if(estadoPagoReciboColateral == null){
            throw new ExceptionComercial("ESTADO DE RECIBO COLATERAL NO ENCONTRADO");
        }
        switch (estadoPagoReciboColateral) {
            case IdEstadoPagoRC_PENDIENTE:
            case IdEstadoPagoRC_EN_NOTA_DEBITO:
                break;
            default:
                throw new ExceptionComercial("RECIBO COLATERAL SE ENCUENTRA EN ESTADO: " + estadoPagoReciboColateral.getDescripcion() + ". ");
        }

        tO_InfoComprobanteParaPagoElectronico = new TO_InfoComprobanteParaPagoElectronico();
        tO_InfoComprobanteParaPagoElectronico.setNumSuministro(tbReciboColateral.getNumInscripcion());
        tO_InfoComprobanteParaPagoElectronico.setNombreTitularSuministro(tbReciboColateral.getNombreCompletoCliente());
        tO_InfoComprobanteParaPagoElectronico.setDireccionPredio(tbReciboColateral.getDireccionCompleta());
        tO_InfoComprobanteParaPagoElectronico.setNumeroDocumentoPagar(tbReciboColateral.getReccolSerie()+""+tbReciboColateral.getReccolCodigo());
        BigDecimal montoTotalPagarComprobante = tbReciboColateral.getTotalPendiente();
        BigDecimal bigDecimalZERO = BigDecimal.ZERO;
        if (montoTotalPagarComprobante == null) {
            montoTotalPagarComprobante = bigDecimalZERO;
        }
        tO_InfoComprobanteParaPagoElectronico.setDeudaTotalSuministroParaPago(montoTotalPagarComprobante);
        if (montoTotalPagarComprobante.compareTo(bigDecimalZERO) > 0) {
            List<SuministroDocumentosNegocio> listaSuministroDocumentosNegocio = new ArrayList<SuministroDocumentosNegocio>(1);
            Fecha fechaNota = new Fecha(tbReciboColateral.getFechaEmision());
            int anioFact = fechaNota.getAnio();
            int mesFact = fechaNota.getMes()+1;
            SuministroDocumentosNegocio suminitroDocumentosNegocio = new SuministroDocumentosNegocio(tbReciboColateral.getNumInscripcion(), tbReciboColateral.getIdCorrReccol(),
                        tbReciboColateral.getReccolSerie(), tbReciboColateral.getReccolCodigo(), tbReciboColateral.getReccolVerificacion(),
                        Parametro.IdTipoDocumentoSustento_RC.getInt(), tbReciboColateral.getTotalPendiente(), tbReciboColateral.getIgvCalculado(), tbReciboColateral.getRedondeo(),
                        mesFact, anioFact, new Fecha(tbReciboColateral.getFechaEmision()).getFecha(), new Fecha(tbReciboColateral.getFechaVencimiento()).getFecha());
            listaSuministroDocumentosNegocio.add(suminitroDocumentosNegocio);
            tO_InfoComprobanteParaPagoElectronico.setListaDocumentosNegocioPendientes(listaSuministroDocumentosNegocio);
            String tokenGenerado = sisgeco.seguridad.helper.Funciones.generaTokenAleatorio();
            tO_InfoComprobanteParaPagoElectronico.setTokenParaPago(tokenGenerado);
            generandoSessionPagoElectronicoDeComprobante(s, tO_InfoComprobanteParaPagoElectronico);
        }else{
            throw new ExceptionComercial("MONTO A PAGAR DE RECIBO COLATERAL ES DE S/. "+montoTotalPagarComprobante+". MONTO A PAGAR DEBE SER MAYO A CERO");
        }
        
        return tO_InfoComprobanteParaPagoElectronico;
    }
    
    private TO_InfoComprobanteParaPagoElectronico obteniendoInformacionComprobanteElectronico(Session s, String serieRecibo, String codigoRecibo, String verificacionRecibo){
        TO_InfoComprobanteParaPagoElectronico tO_InfoComprobanteParaPagoElectronico = null;
        int tipoDocumentoElectronico = -1;
        TbComprobantePago tbComprobantePago = (TbComprobantePago) s.createCriteria(TbComprobantePago.class)
                .add(Restrictions.eq("reccolSerie", serieRecibo))
                .add(Restrictions.eq("reccolCodigo", codigoRecibo))
                .add(Restrictions.eq("reccolVerificacion", verificacionRecibo))
                .uniqueResult();
        if (tbComprobantePago == null) {
            throw new ExceptionComercial("COMPROBANTE ELECTRÓNICO NO ENCONTRAD0");
        }
        Parametro tipoComprobanteElectronico = Parametro.getTipoComprobanteFacturacionElectronica(tbComprobantePago.getIdTipoComprobanteT());
        if(tipoComprobanteElectronico == null){
            throw new ExceptionComercial("TIPO DE COMPROBANTE ELECTRÓNICO NO ENCONTRADO");
        }
        switch (tipoComprobanteElectronico) {
            case idTipoComprobanteFE_FACTURA:
                tipoDocumentoElectronico = Parametro.IdTipoDocumentoSustento_FE.getInt();
                break;
            case idTipoComprobanteFE_NOTA_DEBITO:
                tipoDocumentoElectronico = Parametro.IdTipoDocumentoSustento_NDE.getInt();
                break;
            default:
                throw new ExceptionComercial("TIPO DE COMPROBANTE ELECTRÓNICO: " + tipoComprobanteElectronico.getDescripcion() + ". NO SE PUEDE PAGAR POR ESTA OPCIÓN");
        }
        Parametro estadoPagoComprobanteElectronico = Parametro.getEstadoPagoComprobanteElectronico(tbComprobantePago.getIdEstadoReciboT());
        if(estadoPagoComprobanteElectronico == null){
            throw new ExceptionComercial("ESTADO DE COMPROBANTE ELECTRÓNICO NO ENCONTRADO");
        }
        switch (estadoPagoComprobanteElectronico) {
            case idEstadoReciboFE_PENDIENTE:
            case idEstadoReciboFE_EN_NOTA_DEBITO:
                break;
            default:
                throw new ExceptionComercial("COMPROBANTE ELECTRÓNICO SE ENCUENTRA EN ESTADO: " + estadoPagoComprobanteElectronico.getDescripcion() + ". ");
        }

        tO_InfoComprobanteParaPagoElectronico = new TO_InfoComprobanteParaPagoElectronico();
        tO_InfoComprobanteParaPagoElectronico.setNumSuministro(tbComprobantePago.getNumInscripcion());
        tO_InfoComprobanteParaPagoElectronico.setNombreTitularSuministro(tbComprobantePago.getNombreCompletoCliente());
        tO_InfoComprobanteParaPagoElectronico.setDireccionPredio(tbComprobantePago.getDireccionCompleta());
        BigDecimal montoTotalPagarComprobante = tbComprobantePago.getTotalPendiente();
        tO_InfoComprobanteParaPagoElectronico.setNumeroDocumentoPagar(tbComprobantePago.getReccolSerie()+""+tbComprobantePago.getReccolCodigo());
        BigDecimal bigDecimalZERO = BigDecimal.ZERO;
        if (montoTotalPagarComprobante == null) {
            montoTotalPagarComprobante = bigDecimalZERO;
        }
        tO_InfoComprobanteParaPagoElectronico.setDeudaTotalSuministroParaPago(montoTotalPagarComprobante);
        if (montoTotalPagarComprobante.compareTo(bigDecimalZERO) > 0) {
            List<SuministroDocumentosNegocio> listaSuministroDocumentosNegocio = new ArrayList<SuministroDocumentosNegocio>(1);
            Fecha fechaNota = new Fecha(tbComprobantePago.getFechaEmision());
            int anioFact = fechaNota.getAnio();
            int mesFact = fechaNota.getMes()+1;
            SuministroDocumentosNegocio suminitroDocumentosNegocio = new SuministroDocumentosNegocio(tbComprobantePago.getNumInscripcion(), tbComprobantePago.getIdCorrComprobante(),
                        tbComprobantePago.getReccolSerie(), tbComprobantePago.getReccolCodigo(), tbComprobantePago.getReccolVerificacion(),
                        tipoDocumentoElectronico, tbComprobantePago.getTotalPendiente(), tbComprobantePago.getIgvCalculado(), tbComprobantePago.getRedondeo(),
                        mesFact, anioFact, new Fecha(tbComprobantePago.getFechaEmision()).getFecha(), null);
            listaSuministroDocumentosNegocio.add(suminitroDocumentosNegocio);
            tO_InfoComprobanteParaPagoElectronico.setListaDocumentosNegocioPendientes(listaSuministroDocumentosNegocio);
            String tokenGenerado = sisgeco.seguridad.helper.Funciones.generaTokenAleatorio();
            tO_InfoComprobanteParaPagoElectronico.setTokenParaPago(tokenGenerado);
            generandoSessionPagoElectronicoDeComprobante(s, tO_InfoComprobanteParaPagoElectronico);
        }else{
            throw new ExceptionComercial("MONTO A PAGAR DE RECIBO ELECTRÓNICO ES DE S/. "+montoTotalPagarComprobante+". MONTO A PAGAR DEBE SER MAYO A CERO");
        }
        
        return tO_InfoComprobanteParaPagoElectronico;
    }
    
    @Override
    public List<TbReciboFacturacion> buscarRecibos_del_Suministros_con_nota(Long num_inscripcion) throws Exception {
        Session s = null;
        List<TbReciboFacturacion> lista = null;
        //TableBeanBinding_SuministroReciboFacturacion tbbsrf = null;
        try {
            s = Sesion.getSesionComercial();
            lista = beanBindingRecaudacionDAOLocal.buscarRecibos_del_Suministros_con_nota(s, num_inscripcion);
        } catch (Exception e) {
            throw e;
        } finally {
            Sesion.cerrarSession(s);
        }
        return lista;
    }
    
    @Override
    public TO_InfoDeudaSegunCantidadRecibosMasAntiguosSuministro obtenerTO_InfoDeudaSegunCantidadRecibosMasAntiguosSuministro(Long numSuministro, int cantidadRecibosAConsultar, boolean isBCP) throws Exception {
        TO_InfoDeudaSegunCantidadRecibosMasAntiguosSuministro tO_InfoDeudaSegunCantidadRecibosMasAntiguosSuministro = null;
        Session s = null;
        try {
            s = Sesion.getSesionComercial();
            TbSuministro tbSuministro = (TbSuministro) s.getNamedQuery("TbSuministro.findByNumInscripcion")
                    .setLong("numInscripcion", numSuministro).uniqueResult();
            if (tbSuministro == null) {
                throw new ExceptionComercial("SUMINISTRO NO ENCONTRADO");
            }

            tO_InfoDeudaSegunCantidadRecibosMasAntiguosSuministro = new TO_InfoDeudaSegunCantidadRecibosMasAntiguosSuministro();
            tO_InfoDeudaSegunCantidadRecibosMasAntiguosSuministro.setNumSuministro(tbSuministro.getNumInscripcion());
            tO_InfoDeudaSegunCantidadRecibosMasAntiguosSuministro.setNombreTitularSuministro(tbSuministro.getNombreTitularSuministro());
            tO_InfoDeudaSegunCantidadRecibosMasAntiguosSuministro.setDireccionPredio(tbSuministro.getDireccionPredio());
            
            List<TableBeanBinding_DetalleReciboParaPago> listaDetalleReciboParaPago = null;
            if(!isBCP) {
                listaDetalleReciboParaPago = s.getNamedQuery("TableBeanBinding_DetalleReciboParaPago.getDetalleRecibosParaPagoPorCantidadRecibosConsultar").setLong(0, numSuministro).setInteger(1, cantidadRecibosAConsultar).list();
            } else {
                listaDetalleReciboParaPago = s.getNamedQuery("TableBeanBinding_DetalleReciboParaPago.getDetalleRecibosParaPagoPorCantidadRecibosConsultarBCP").setLong(0, numSuministro).list();
            }
            if(listaDetalleReciboParaPago !=null && !listaDetalleReciboParaPago.isEmpty()){
                BigDecimal deudaTotalSuministroParaPago = BigDecimal.ZERO;
                for(TableBeanBinding_DetalleReciboParaPago reciboParaPago :listaDetalleReciboParaPago){
                    deudaTotalSuministroParaPago = deudaTotalSuministroParaPago.add(reciboParaPago.getMontoTotalFinal());
                }
                tO_InfoDeudaSegunCantidadRecibosMasAntiguosSuministro.setMontoDeudaSuministroParaPago(deudaTotalSuministroParaPago);
            }
            tO_InfoDeudaSegunCantidadRecibosMasAntiguosSuministro.setListaDetalleReciboParaPago(listaDetalleReciboParaPago);
        } finally {
            Sesion.cerrarSession(s);
        }
        return tO_InfoDeudaSegunCantidadRecibosMasAntiguosSuministro;
    }
    
    private void pasandoContratoAPrecontrato(Session s, TbSolicitudServicio solicitudServicio) {
        TbOficioRpta  tbOficioRpta = solicitudServicio.getTbOficioRpta();
        if (tbOficioRpta != null) {
            TbContratoSuministro tbContratoSuministro= tbOficioRpta.getTbContratoSuministro();
            if(tbContratoSuministro != null){
                TbContratoSuministroPendiente tbContratoSuministroPendiente = new TbContratoSuministroPendiente();
                tbContratoSuministroPendiente.setIdCorrNumContratoPendiente(tbContratoSuministro.getIdCorrNumContrato());
                tbContratoSuministroPendiente.setFechaInicio(tbContratoSuministro.getFechaInicio());
                tbContratoSuministroPendiente.setFechaFin(tbContratoSuministro.getFechaFin());
                tbContratoSuministroPendiente.setNumSolicitud(tbOficioRpta.getTbSolicitudServicio().getNumSolicitud());
                tbContratoSuministroPendiente.setNumInscripcion(tbContratoSuministro.getNumInscripcion());
                tbContratoSuministroPendiente.setIdTipoServicioT(tbContratoSuministro.getIdTipoServicioT());
                tbContratoSuministroPendiente.setIdDiametroConexionT(tbContratoSuministro.getIdDiametroConexionT());
                tbContratoSuministroPendiente.setIdDiametroDesagueT(tbContratoSuministro.getIdDiametroDesagueT());
                tbContratoSuministroPendiente.setCantUnidadUso(tbContratoSuministro.getCantUnidadUso());
                tbContratoSuministroPendiente.setUnidadesUso(tbContratoSuministro.getUnidadesUso());
                tbContratoSuministroPendiente.setFlagPtoAgua(tbContratoSuministro.getFlagPtoAgua());
                tbContratoSuministroPendiente.setIdCategoria(tbContratoSuministro.getIdCategoria());
                tbContratoSuministroPendiente.setTbOficioRpta(tbOficioRpta);
                tbContratoSuministroPendiente.setOficioNumLocal(tbOficioRpta.getOficioNumLocal());
                s.save(tbContratoSuministroPendiente);
                tbOficioRpta.setIdCorrNumContratoPendiente(tbContratoSuministroPendiente.getIdCorrNumContratoPendiente());
                tbOficioRpta.setTbContratoSuministro(null);
                s.update(tbOficioRpta);
                s.delete(tbContratoSuministro);
            }
        }
    }
    
    @Override
    public TbReaperturaCajeroAutorizado registrarAutorizacionReaperturaCajaRecaudador(String dniRecaudador, Date fechaAutorizada) {
        Session s = null;
        TbReaperturaCajeroAutorizado tbReaperturaCajeroAutorizado = null;
        try {
            s = Sesion.getSesionComercial();
            validarTbAutorizacionReaperturaCajaRecaudador(s, dniRecaudador, fechaAutorizada);
            tbReaperturaCajeroAutorizado = generarTbReaperturaCajeroAutorizado(dniRecaudador, fechaAutorizada);
            tbReaperturaCajeroAutorizadoFacadeLocal.create(s, tbReaperturaCajeroAutorizado);
        } finally {
            Sesion.cerrarSession(s);
        }
        return tbReaperturaCajeroAutorizado;
    }
    
    private void validarTbAutorizacionReaperturaCajaRecaudador(Session s, String dniRecaudador, Date fechaAutorizada) {
        String dniSupervisor = servicioUsuario.getDniUsuario();
        TbSupervisor tbSupervisor = tbSupervisorFacadeLocal.buscar(s, dniSupervisor);
        Fecha fechaAuto = new Fecha(fechaAutorizada);
        if (tbSupervisor != null) {
            TbOficinaRecaudacion tbOficinaRecaudacion = tbSupervisor.getTbOficinaRecaudacion();
            TbCierreDiarioOficinaRecaudacion tbCierreDiarioOficinaRecaudacion = tbCierreDiarioOficinaRecaudacionFacadeLocal.buscarTbCierrePorOficinaFecha(s, tbOficinaRecaudacion.getIdCorrOficinaRecaudacion(), fechaAutorizada);
            String descripcionOficina = tbOficinaRecaudacion.getIdCorrOficinaRecaudacion() + " - " + tbOficinaRecaudacion.getDescripcion();
            if (tbCierreDiarioOficinaRecaudacion != null) {
                throw new ExceptionComercial("OFICINA DE RECAUDACIÓN: " + descripcionOficina + " YA CERRÓ EL DÍA " + fechaAuto.getFecha() + ". NO SE PUEDE AUTORIZAR REAPERTURA DE CAJA A RECAUDADOR.");
            }
        }
        TbRecaudador tbRecaudador = tbRecaudadorFacadeLocal.buscar(s, dniRecaudador);
        if (tbRecaudador == null) {
            throw new ExceptionComercial("RECAUDADOR: " + dniRecaudador + " NO ENCONTRADO");
        }
        if (!tbRecaudador.isFlagHabilitado()) {
            throw new ExceptionComercial("RECAUDADOR: " + dniRecaudador + " - " +tbRecaudador.getNombres() + " NO HABILITADO");
        }
        List<TbRecaudacionDiaria> listaRecaudacionDiariaRecaudador = s.getNamedQuery("TbRecaudacionDiaria.findByDniRecaudadorFechaOficinaRecaudacion")
                .setDate("fecha", fechaAutorizada)
                .setString("dniRecaudador", dniRecaudador)
                .setLong("idCorrOficinaRecaudacion",tbRecaudador.getTbOficinaRecaudacion().getIdCorrOficinaRecaudacion())
                .list();
        if(listaRecaudacionDiariaRecaudador == null || listaRecaudacionDiariaRecaudador.isEmpty()){
            throw new ExceptionComercial("RECAUDADOR: " + dniRecaudador + " - " +tbRecaudador.getNombres() + " NO HA RECAUDADO EL DIA " + fechaAuto.getFecha());
        }
        TbCierreCajero tbCierreCajero = tbCierreCajeroFacadeLocal.buscarPorRecaudadorFecha(s, dniRecaudador, fechaAutorizada);
        if (tbCierreCajero == null) {
            throw new ExceptionComercial("RECAUDADOR: " + dniRecaudador + " - " +tbRecaudador.getNombres() + " NO HA REALIZADO CIERRE DE CAJA EL DIA " + fechaAuto.getFecha());
        }
        TbReaperturaCajeroAutorizado tbReaperturaCajeroAutorizado = tbReaperturaCajeroAutorizadoFacadeLocal.buscarTbReaperturaCajeroAutorizadoPendiente(s, dniRecaudador);
        if (tbReaperturaCajeroAutorizado != null) {
            fechaAuto = new Fecha(tbReaperturaCajeroAutorizado.getFechaAutorizadaReaperturaCaja());
            throw new ExceptionComercial("RECAUDADOR: " + dniRecaudador + " TIENE UN REAPERTURA DE CAJA AUTORIZADA PENDIENTE PARA EL DIA " + fechaAuto.getFecha());
        }
    }
    
    private TbReaperturaCajeroAutorizado generarTbReaperturaCajeroAutorizado(String dniRecaudador, Date fechaAutorizada) {
        TbReaperturaCajeroAutorizado tbReaperturaCajeroAutorizado = new TbReaperturaCajeroAutorizado();
        Date now = Calendar.getInstance().getTime();
        String dniUsuario = servicioUsuario.getDniUsuario();
        tbReaperturaCajeroAutorizado.setDniRecaudador(dniRecaudador);
        tbReaperturaCajeroAutorizado.setFechaAutorizadaReaperturaCaja(fechaAutorizada);
        tbReaperturaCajeroAutorizado.setFechaAutorizacion(now);
        tbReaperturaCajeroAutorizado.setDniSupervisor(dniUsuario);
        tbReaperturaCajeroAutorizado.setFlagPendiente(true);
        return tbReaperturaCajeroAutorizado;
    }
    
    @Override
    public ReaperturaCajaRecaudador buscarParaReaperturaCajaACajero() throws Exception {
        ReaperturaCajaRecaudador reaperturaCajaRecaudador = null;
        String mensajeAlert = null;
        Session s = null;
        try {
            s = Sesion.getSesionComercial();
            Calendar hoy = Calendar.getInstance();
            Fecha fechaAutorizacionReapertura = new Fecha(hoy.getTime());
            String dniRecaudador = servicioUsuario.getDniUsuario();
            TbRecaudador tbRecaudador = tbRecaudadorFacadeLocal.buscar(s, dniRecaudador);
            validarReaperturaCajaRecaudador(s, tbRecaudador, dniRecaudador, fechaAutorizacionReapertura);
            List<TbRecaudacionDiaria> listaRecaudacionDiariaRecaudador = s.getNamedQuery("TbRecaudacionDiaria.findByDniRecaudadorFechaOficinaRecaudacion")
                .setDate("fecha",  fechaAutorizacionReapertura.getDate())
                .setString("dniRecaudador", dniRecaudador)
                .setLong("idCorrOficinaRecaudacion",tbRecaudador.getTbOficinaRecaudacion().getIdCorrOficinaRecaudacion())
                .list();
            if(listaRecaudacionDiariaRecaudador == null || listaRecaudacionDiariaRecaudador.isEmpty()){
                throw new ExceptionComercial("RECAUDADOR: " + dniRecaudador + " - " +tbRecaudador.getNombres() + " NO HA RECAUDADO EL DIA " + fechaAutorizacionReapertura.getFecha());
            }
            mensajeAlert = "RECAUDADOR: " + dniRecaudador + " TIENE UNA AUTORIZACIÓN DE REAPERTURA DE CAJA PENDIENTE PARA EL DIA " + fechaAutorizacionReapertura.getFecha();
            Recaudador recaudador = Utiles_Convert_Entidad_TO.convierteRecaudadorATO(tbRecaudador);
            reaperturaCajaRecaudador = generarObjetoReaperturaCajaRecaudador(listaRecaudacionDiariaRecaudador);
            reaperturaCajaRecaudador.setRecaudador(recaudador);
            reaperturaCajaRecaudador.setFecha(new Fecha(fechaAutorizacionReapertura.getDate(), Fecha.DATE_FORMAT_DEFAULT).getFecha());
            reaperturaCajaRecaudador.setMensajeAlert(mensajeAlert);
            reaperturaCajaRecaudador.setCajaCerrada(true);
        } catch (ExceptionComercial e) {
            verlog.warn(e.getMessage());
            reaperturaCajaRecaudador = new ReaperturaCajaRecaudador();
            reaperturaCajaRecaudador.setMensajeError(e.getMessage());
        } catch (RuntimeException e) {
            verlog.warn(e.getMessage(), e);
            throw e;
        } finally {
            Sesion.cerrarSession(s);
            verlog.debug(JSONSerializer.toJSON(reaperturaCajaRecaudador).toString());
            return reaperturaCajaRecaudador;
        }
    }
    
    private void validarReaperturaCajaRecaudador(Session s, TbRecaudador tbRecaudador, String dniRecaudador, Fecha fechaAutorizacionReapertura) throws ExceptionComercial {
        if (tbRecaudador == null) {
                throw new ExceptionComercial("RECAUDADOR: " + dniRecaudador + " NO ENCONTRADO");
            }
            if (!tbRecaudador.isFlagHabilitado()) {
                throw new ExceptionComercial("RECAUDADOR: " + dniRecaudador + " - " +tbRecaudador.getNombres() + " NO HABILITADO");
            }
            TbReaperturaCajeroAutorizado tbReaperturaCajeroAutorizado = tbReaperturaCajeroAutorizadoFacadeLocal.buscarTbReaperturaCajeroAutorizadoPendiente(s, dniRecaudador);
            if (tbReaperturaCajeroAutorizado == null) {
                throw new ExceptionComercial("RECAUDADOR: " + dniRecaudador + " NO TIENE UNA AUTORIZACIÓN DE REAPERTURA DE CAJA PENDIENTE PARA EL DIA " + fechaAutorizacionReapertura.getFecha());
            }
            Fecha fechaAutorizacion = new Fecha(tbReaperturaCajeroAutorizado.getFechaAutorizadaReaperturaCaja());
            if (!fechaAutorizacionReapertura.getFecha().equals(fechaAutorizacion.getFecha())) {
                throw new ExceptionComercial("EL RECAUDADOR:  " + dniRecaudador + ", TIENE UNA AUTORIZACIÓN DE REAPERTURA DE CAJA PARA UNA FECHA DIFERENTE A " + fechaAutorizacionReapertura.getFecha());
            }
            if(!tbReaperturaCajeroAutorizado.getFlagPendiente()) {
                throw new ExceptionComercial("RECAUDADOR: " + dniRecaudador + " YA UTILIZÓ LA AUTORIZACIÓN DE REAPERTURA DE CAJA PARA EL DIA " + fechaAutorizacionReapertura.getFecha());
            }
            TbCierreCajero tbCierreCajero = tbCierreCajeroFacadeLocal.buscarPorRecaudadorFecha(s, dniRecaudador, fechaAutorizacionReapertura.getDate());
            if (tbCierreCajero == null) {
                throw new ExceptionComercial("RECAUDADOR: " + dniRecaudador + " - " +tbRecaudador.getNombres() + " NO HA REALIZADO CIERRE DE CAJA EL DIA " + fechaAutorizacionReapertura.getFecha());
            }
    }
    
    private ReaperturaCajaRecaudador generarObjetoReaperturaCajaRecaudador(List<TbRecaudacionDiaria> listaRecaudacionDiarias) {
        List<TbRecaudacionDiaria> listaRD_NOTA = new ArrayList<TbRecaudacionDiaria>(1);
        List<TbRecaudacionDiaria> listaRD_RECIBOFACTURACION = new ArrayList<TbRecaudacionDiaria>(1);
        List<TbRecaudacionDiaria> listaRD_RECIBOCOLATERAL_B = new ArrayList<TbRecaudacionDiaria>(1);
        List<TbRecaudacionDiaria> listaRD_RECIBOCOLATERAL_F = new ArrayList<TbRecaudacionDiaria>(1);
        List<TbRecaudacionDiaria> listaRD_RECIBOSANEADO = new ArrayList<TbRecaudacionDiaria>(1);
        List<TbRecaudacionDiaria> listaRD_NOTASCOBRANZA = new ArrayList<TbRecaudacionDiaria>(1);
        List<TbRecaudacionDiaria> listaRD_COMPROBELECTR = new ArrayList<TbRecaudacionDiaria>(1);
        llenarListasConFiltroCierreCajaDiarioPorRecaudador(listaRecaudacionDiarias, listaRD_NOTA, listaRD_RECIBOFACTURACION, listaRD_RECIBOCOLATERAL_B, listaRD_RECIBOCOLATERAL_F, listaRD_RECIBOSANEADO, listaRD_NOTASCOBRANZA, listaRD_COMPROBELECTR);
        verlog.debug(listaRD_NOTA.toString());
        verlog.debug(listaRD_RECIBOFACTURACION.toString());
        verlog.debug(listaRD_RECIBOCOLATERAL_B.toString());
        verlog.debug(listaRD_RECIBOCOLATERAL_F.toString());
        verlog.debug(listaRD_RECIBOSANEADO.toString());
        verlog.debug("Not. Cobranza " + listaRD_NOTASCOBRANZA.toString());
        int cantidadRD_Nota = listaRD_NOTA.size();
        int cantidadRD_RECIBOFACTURACION = listaRD_RECIBOFACTURACION.size();
        int cantidadRD_RECIBOCOLATERAL_B = listaRD_RECIBOCOLATERAL_B.size();
        int cantidadRD_RECIBOCOLATERAL_F = listaRD_RECIBOCOLATERAL_F.size();
        int cantidadRD_RECIBOSANEADO = listaRD_RECIBOSANEADO.size();
        int cantidadRD_NOTASCOBRANZA = listaRD_NOTASCOBRANZA.size();
        int cantidadRD_COMPROBELECTR = listaRD_COMPROBELECTR.size();

        BigDecimal montoRecaudado_NOTA = getMontoRecaudadoCierreCajaDiarioPorRecaudador(listaRD_NOTA, false).setScale(2, RoundingMode.HALF_EVEN);
        BigDecimal montoRecaudado_RECIBOFACTURACION = getMontoRecaudadoCierreCajaDiarioPorRecaudador(listaRD_RECIBOFACTURACION, false).setScale(2, RoundingMode.HALF_EVEN);
        BigDecimal montoRecaudado_RECIBOCOLATERAL_B = getMontoRecaudadoCierreCajaDiarioPorRecaudador(listaRD_RECIBOCOLATERAL_B, false).setScale(2, RoundingMode.HALF_EVEN);
        BigDecimal montoRecaudado_RECIBOCOLATERAL_F = getMontoRecaudadoCierreCajaDiarioPorRecaudador(listaRD_RECIBOCOLATERAL_F, false).setScale(2, RoundingMode.HALF_EVEN);
        BigDecimal montoRecaudado_RECIBOSANEADO = getMontoRecaudadoCierreCajaDiarioPorRecaudador(listaRD_RECIBOSANEADO, true).setScale(2, RoundingMode.HALF_EVEN);
        BigDecimal montoRecaudado_RECIBOCOLATERAL = new BigDecimal(montoRecaudado_RECIBOCOLATERAL_B.doubleValue() + montoRecaudado_RECIBOCOLATERAL_F.doubleValue()).setScale(2, RoundingMode.HALF_EVEN);
        BigDecimal montoRecaudado_NOTASCOBRANZA = getMontoRecaudadoCierreCajaDiarioPorRecaudador(listaRD_NOTASCOBRANZA, false).setScale(2, RoundingMode.HALF_EVEN);
        BigDecimal montoRecaudado_COMPROBELECTR = getMontoRecaudadoCierreCajaDiarioPorRecaudador(listaRD_COMPROBELECTR, false).setScale(2, RoundingMode.HALF_EVEN);
        BigDecimal montoTotal = getMontoRecaudadoCierreCajaDiarioPorRecaudadorTodos(listaRecaudacionDiarias);

        ReaperturaCajaRecaudador reaperturaCajaRecaudador = new ReaperturaCajaRecaudador();
        reaperturaCajaRecaudador.setCantRecibosColateralB(cantidadRD_RECIBOCOLATERAL_B);
        reaperturaCajaRecaudador.setCantRecibosColateralF(cantidadRD_RECIBOCOLATERAL_F);
        reaperturaCajaRecaudador.setCantRecibosPensiones(cantidadRD_RECIBOFACTURACION);
        reaperturaCajaRecaudador.setCantRecibosNotas(cantidadRD_Nota);
        reaperturaCajaRecaudador.setCantRecibosSaneados(cantidadRD_RECIBOSANEADO);
        reaperturaCajaRecaudador.setCantNotasCobranza(cantidadRD_NOTASCOBRANZA);
        reaperturaCajaRecaudador.setCantComprobantesElectronicos(cantidadRD_COMPROBELECTR);
        reaperturaCajaRecaudador.setMontoRecibosColateralB(montoRecaudado_RECIBOCOLATERAL_B);
        reaperturaCajaRecaudador.setMontoRecibosColateralF(montoRecaudado_RECIBOCOLATERAL_F);
        reaperturaCajaRecaudador.setMontoRecibosNotas(montoRecaudado_NOTA);
        reaperturaCajaRecaudador.setMontoRecibosSaneados(montoRecaudado_RECIBOSANEADO);
        reaperturaCajaRecaudador.setMontoRecibosPensiones(montoRecaudado_RECIBOFACTURACION);
        reaperturaCajaRecaudador.setMontoNotasCobranza(montoRecaudado_NOTASCOBRANZA);
        reaperturaCajaRecaudador.setMontoComprobantesElectronicos(montoRecaudado_COMPROBELECTR);
        reaperturaCajaRecaudador.setSubTotalRecibosColateral(montoRecaudado_RECIBOCOLATERAL);
        reaperturaCajaRecaudador.setSubTotalRecibosNotas(montoRecaudado_NOTA);
        reaperturaCajaRecaudador.setSubTotalRecibosPensiones(montoRecaudado_RECIBOFACTURACION);
        reaperturaCajaRecaudador.setSubTotalRecibosSaneados(montoRecaudado_RECIBOSANEADO);
        reaperturaCajaRecaudador.setSubTotalNotasCobranza(montoRecaudado_NOTASCOBRANZA);
        reaperturaCajaRecaudador.setSubTotalComprobantesElectronicos(montoRecaudado_COMPROBELECTR);
        reaperturaCajaRecaudador.setTotalRecaudacion(montoTotal);
        return reaperturaCajaRecaudador;
    }
    
    @Override
    public void reaperturandoCajaARecaudador() throws Exception {
        Session s = null;
        try {
            s = Sesion.getSesionComercial();
            Calendar fechaReaperturaCaja = Calendar.getInstance();
            Fecha fechaAutorizacionReapertura = new Fecha(fechaReaperturaCaja.getTime());
            String dniRecaudador = servicioUsuario.getDniUsuario();
            TbRecaudador tbRecaudador = tbRecaudadorFacadeLocal.buscar(s, dniRecaudador);
            validarReaperturaCajaRecaudador(s, tbRecaudador, dniRecaudador, fechaAutorizacionReapertura);

            TbReaperturaCajeroAutorizado tbReaperturaCajeroAutorizado = tbReaperturaCajeroAutorizadoFacadeLocal.buscarTbReaperturaCajeroAutorizadoPendiente(s, dniRecaudador);
            if (tbReaperturaCajeroAutorizado == null) {
                throw new ExceptionComercial("RECAUDADOR: " + dniRecaudador + " NO TIENE UNA AUTORIZACIÓN DE REAPERTURA DE CAJA PENDIENTE PARA EL DIA " + fechaAutorizacionReapertura.getFecha());
            }
            TbCierreCajero tbCierreCajero = tbCierreCajeroFacadeLocal.buscarPorRecaudadorFecha(s, dniRecaudador, fechaAutorizacionReapertura.getDate());
            if (tbCierreCajero == null) {
                throw new ExceptionComercial("RECAUDADOR: " + dniRecaudador + " - " +tbRecaudador.getNombres() + " NO HA REALIZADO CIERRE DE CAJA EL DIA " + fechaAutorizacionReapertura.getFecha());
            }
            List<TbRecaudacionDiaria> listaRecaudacionDiariaRecaudador = s.getNamedQuery("TbRecaudacionDiaria.findByDniRecaudadorFechaOficinaRecaudacion")
                .setDate("fecha",  fechaAutorizacionReapertura.getDate())
                .setString("dniRecaudador", dniRecaudador)
                .setLong("idCorrOficinaRecaudacion",tbRecaudador.getTbOficinaRecaudacion().getIdCorrOficinaRecaudacion())
                .list();
            if(listaRecaudacionDiariaRecaudador == null || listaRecaudacionDiariaRecaudador.isEmpty()){
                throw new ExceptionComercial("RECAUDADOR: " + dniRecaudador + " - " +tbRecaudador.getNombres() + " NO HA RECAUDADO EL DIA " + fechaAutorizacionReapertura.getFecha());
            }
            tbReaperturaCajeroAutorizadoFacadeLocal.reaperturarCajaARecaudador(s, tbCierreCajero, listaRecaudacionDiariaRecaudador, tbReaperturaCajeroAutorizado);
            registrarNotificacionReaperturaCajaRecaudador(s, tbRecaudador, tbReaperturaCajeroAutorizado);
        } catch (ExceptionComercial e) {
            verlog.warn(e.getMessage(), e);
            throw e;
        } catch (RuntimeException e) {
            verlog.warn(e.getMessage(), e);
            throw e;
        } finally {
            Sesion.cerrarSession(s);
        }
    }
    
    private void registrarNotificacionReaperturaCajaRecaudador(Session s, TbRecaudador tbRecaudador, TbReaperturaCajeroAutorizado tbReaperturaCajeroAutorizado) {
        TbOficinaRecaudacion tbOficinaRecaudacion = tbRecaudador.getTbOficinaRecaudacion();
        String nombreRecaudador = tbRecaudador.getNombres();
        String dniAdmin = tbRecaudador.getTbRecaudadorPK().getDniRecaudador();
        long idOficina = tbOficinaRecaudacion.getIdCorrOficinaRecaudacion();
        List<TbSupervisor> listaSupervisor = tbSupervisorFacadeLocal.buscarPorOficina(s, idOficina);
        verlog.debug(listaSupervisor.toString());
        Date fReaperturaCaja = tbReaperturaCajeroAutorizado.getFechaAutorizadaReaperturaCaja();
        Date fProceso = tbReaperturaCajeroAutorizado.getFechaUsoReaperturaCaja();

        Fecha fechaReaperturaCaja = new Fecha(fReaperturaCaja);
        Fecha fechaProceso = new Fecha(fProceso, Fecha.DATE_FORMAT_NOW);

        String sformat = "RECAUDADOR: %s, HA REAPERTURADO SU CAJA DEL %s EL %s";
        String mensaje = String.format(sformat, nombreRecaudador, fechaReaperturaCaja.getFecha(), fechaProceso.getFecha());
        try {
            for (TbSupervisor tbSupervisor : listaSupervisor) {
                if (!tbSupervisor.getFlagHabilitado()) {
                    continue;
                }
                String dniSupervisor = tbSupervisor.getDniSupervisor();
                administrarAlertasDAO.guardarNotificacion(dniAdmin, dniSupervisor, mensaje);
            }
        } catch (SQLException ex) {
            verlog.warn(ex.getMessage());
        }
    }
    
    @Override
    public TableBeanBinding_App_Gotita_Cliente obtenerCliente(Long numSuministro) throws Exception {
        TableBeanBinding_App_Gotita_Cliente tableBeanBinding_App_Gotita_Cliente = null;
        Session s = null;
        try {
            s = Sesion.getSesionComercial();            
            tableBeanBinding_App_Gotita_Cliente = (TableBeanBinding_App_Gotita_Cliente) s.getNamedQuery("TableBeanBinding_App_Gotita_Cliente.sp_app_gotita_cliente").setLong(0, numSuministro).uniqueResult();
        } catch (Exception ex) {
            verlog.warn(ex.getMessage());
            throw ex;
        } finally {
            Sesion.cerrarSession(s);
        }
        return tableBeanBinding_App_Gotita_Cliente;
    }
    
    @Override
    public List<TableBeanBinding_App_Gotita_Recibos> obtenerRecibos(Long numSuministro ) throws Exception {
        List<TableBeanBinding_App_Gotita_Recibos> listaRecibos = null;
        Session s = null;
        try {
            s = Sesion.getSesionComercial();              
            listaRecibos = s.getNamedQuery("TableBeanBinding_App_Gotita_Recibos.sp_app_gotita_recibos").setLong(0, numSuministro).list();
        } catch (Exception ex) {
            verlog.warn(ex.getMessage());
            throw ex;
        } finally {
            Sesion.cerrarSession(s);
        }
        return listaRecibos;
    }
    
    @Override
    public List<TableBeanBinding_App_Gotita_Pagos> obtenerPagos(Long numSuministro) throws Exception {
        List<TableBeanBinding_App_Gotita_Pagos> listaPagos = null;
        Session s = null;
        try {
            s = Sesion.getSesionComercial();              
            listaPagos = s.getNamedQuery("TableBeanBinding_App_Gotita_Pagos.sp_app_gotita_pagos").setLong(0, numSuministro).list();
        } catch (Exception ex) {
            verlog.warn(ex.getMessage());
            throw ex;
        } finally {
            Sesion.cerrarSession(s);
        }
        return listaPagos;
    }
    
    @Override
    public TbRecaudadorCanalPago buscarTbRecaudadorCanalPago(String dniRecaudador, String idCanal) throws Exception {
        TbRecaudadorCanalPago tbRecaudadorCanalPago = null;
        Session s = null;
        try {
            s = Sesion.getSesionComercial();
            tbRecaudadorCanalPago = (TbRecaudadorCanalPago)s.getNamedQuery("TbRecaudadorCanalPago.findByDniRecaudadorIdCanal")
                    .setString("dniRecaudador", dniRecaudador)
                    .setString("idCanal", idCanal)
                    .uniqueResult();
        } catch (Exception e) {
            verlog.warn(e.getMessage(), e);
            throw e;
        } finally {
            Sesion.cerrarSession(s);
        }
        return tbRecaudadorCanalPago;
    }
    
    private String liberandoCargosPorInteresMoraPendientesDeSuministro(Session sesion, Long numInscripcion, Long idCorrConvenios) throws Exception {
        String mensaje = "";
        try {
            mensaje = (String) sesion.createSQLQuery("SELECT * FROM liberandoCargosPorInteresMoraPendientesDeSuministro(?,?)")
                    .setLong(0, numInscripcion)
                    .setLong(1, idCorrConvenios)
                    .uniqueResult();
        } catch (Exception e) {
            verlog.warn("montoInteresMoratorioCalculadoSuministro-------->" + e.getMessage());
            throw e;
        }
        return mensaje;
    }
}
