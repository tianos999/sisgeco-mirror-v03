/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package mac.business;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Collection;
import java.util.Collections;
import java.util.Date;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;

import org.hibernate.Session;
import org.hibernate.Transaction;
import org.hibernate.query.NativeQuery;
import org.hibernate.query.Query;
import org.hibernate.transform.Transformers;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;

import catastro.business.BussinessSuministroLocal;
import catastro.dao.AdministrarSuministroDAOLocal;
import catastro.dao.BeanBindingCatastroDAOLocal;
import comercial.dao.entity.TbCarteraDetalleFacadeLocal;
import comercial.dao.entity.TbCarteraFacadeLocal;
import comercial.dao.entity.TbCategoriaTasasConvenioFacadeLocal;
import comercial.dao.entity.TbConvenioEncargaturaFacadeLocal;
import comercial.dao.entity.TbConvenioFacadeLocal;
import comercial.dao.entity.TbConveniosSuministroFacadeLocal;
import comercial.dao.entity.TbNotaFacadeLocal;
import comercial.dao.entity.TbReciboColateralFacade;
import comercial.dao.entity.TbReclamoFacadeLocal;
import comercial.dao.entity.TbServicioFacadeLocal;
import comercial.dao.entity.TbSuministroFacadeLocal;
import comercial.dao.entity.TbSuministroUsuarioFacadeLocal;
import comercial.entity.TbCartera;
import comercial.entity.TbCarteraDetalle;
import comercial.entity.TbCategoria;
import comercial.entity.TbCategoriaTasasConvenio;
import comercial.entity.TbCategoriaTasasConvenioPK;
import comercial.entity.TbCliente;
import comercial.entity.TbComportamientoComercial;
import comercial.entity.TbConceptos;
import comercial.entity.TbConvenio;
import comercial.entity.TbConvenioCuotas;
import comercial.entity.TbConvenioCuotasPK;
import comercial.entity.TbConvenioDeclaracionJurada01;
import comercial.entity.TbConvenioDeclaracionJurada02;
import comercial.entity.TbConvenioDeudaParametrosAutorizados;
import comercial.entity.TbConvenioEncargatura;
import comercial.entity.TbConvenioRecibos;
import comercial.entity.TbConvenioRecibosCargos;
import comercial.entity.TbConvenioSolicitante;
import comercial.entity.TbConvenioSuspendido;
import comercial.entity.TbConveniosSuministro;
import comercial.entity.TbCuentaCorriente;
import comercial.entity.TbCuentaCorrienteDetalle;
import comercial.entity.TbDesagueIndustrial;
import comercial.entity.TbNota;
import comercial.entity.TbNotaCobranza;
import comercial.entity.TbNotaDetalleCargos;
import comercial.entity.TbPeriodoEstadoDistrito;
import comercial.entity.TbPeriodoEstadoDistritoPK;
import comercial.entity.TbReciboColateral;
import comercial.entity.TbReciboFacturacion;
import comercial.entity.TbReciboFacturacionCargos;
import comercial.entity.TbReclamo;
import comercial.entity.TbRecursoApelacion;
import comercial.entity.TbRecursoApelacionResolucionSunass;
import comercial.entity.TbRecursoApelacionResolucionSunassArticulos;
import comercial.entity.TbSeguimientoRecursoApelacion;
import comercial.entity.TbServicio;
import comercial.entity.TbSistemaEps;
import comercial.entity.TbSolicitudServicio;
import comercial.entity.TbSolicitudServiciosSolicitados;
import comercial.entity.TbSuministro;
import comercial.entity.TbSuministroTitular;
import comercial.entity.TbUnidadUso;
import comercial.helper.Constantes;
import comercial.helper.Parametro;
import comercial.helper.Sesion;
import exceptions.ExceptionComercial;
import exceptions.ExceptionConvenio;
import facturacion.dao.AdministrarReciboDAOLocal;
import facturacion.dao.AdministrarTablasDAOLocal;
import helper.Fecha;
import helper.Funciones;
import helper.ImporteDetalle;
import helper.ImporteIGVMontoTotal;
import helper.OrdenaListas;
import helper.Utiles_Convert_Entidad_TO;
import helper.Utiles_Varios;
import jakarta.persistence.criteria.CriteriaBuilder;
import jakarta.persistence.criteria.CriteriaQuery;
import jakarta.persistence.criteria.JoinType;
import jakarta.persistence.criteria.Predicate;
import jakarta.persistence.criteria.Root;
import mac.dao.ConsultaMACDAOLocal;
import mac.dao.ConvenioDaoLocal;
import mac.recurso.SimulacionConvenio;
import net.sf.json.JSONArray;
import net.sf.json.JSONObject;
import pojo.ConvenioCuota;
import pojo.ConvenioEncargatura;
import pojo.DatoSolicitanteDeclaraciones;
import pojo.DesagueIndustrial;
import pojo.ObjetoRegistrarConvenio;
import pojo.RecursoApelacionResolucionSunass;
import pojo.RecursoApelacionResolucionSunassArticulos;
import pojo.RespuestaData;
import pojo.TableBeanBinding_ConveniosAnular;
import pojo.TableBeanBinding_ConveniosSuministro;
import pojo.mac_TableBeanBinding_Consulta_Cuotas_Convenio;
import pojo.mac_TableBeanBinding_buscarConvenio;
import seguridad.servicios.ServicioUsuario;
import servicio.ServicioListas;
import servicio.ServicioParametros;
import sisgeco.seguridad.entity.TbUsuario;
import to.TO_Cliente;
import to.TO_Convenio;
import to.TO_ConveniosPorSuministro;
import to.TO_ConveniosPorSuministroCliente;
import to.TO_Cuota;
import to.TO_DataConvenio;
import to.TO_Nota_Detalle;
import to.TO_ObjetoTipo;
import to.TO_ParametroCarteraDetalle;
import to.TO_ReciboFacturacion;
import to.TO_RecibosConvenio;
import to.TO_Servicio;
import to.TO_SimuladorConvenio;
import to.TO_SuministroCorte;
import to.TO_SuministroHeader;

/**
 *
 * @author pablojesus
 */
public class ConvenioBusiness implements ConvenioBusinessLocal {

    @Autowired
    private TbServicioFacadeLocal tbServicioFacadeLocal;
    //*****************************************************************************************
    @Autowired
    private TbConvenioFacadeLocal tbConvenioFacadeLocal;
    @Autowired
    private TbNotaFacadeLocal tbNotaFacadeLocal;
    @Autowired
    private TbReciboColateralFacade tbReciboColateralFacade;
    @Autowired
    private TbConveniosSuministroFacadeLocal tbConveniosSuministroFacadeLocal;
    @Autowired
    private TbConvenioEncargaturaFacadeLocal tbConvenioEncargaturaFacadeLocal;
    @Autowired
    private BussinessSuministroLocal bussinessSuministroLocal;
    @Autowired
    private AdministrarSuministroDAOLocal administrarSuministroDAOLocal;
    @Autowired
    private ConvenioDaoLocal convenioDaoLocal;
    @Autowired
    private ServicioParametros servicioParametros;
    @Autowired
    private ServicioUsuario servicioUsuario;
    @Autowired
    private AdministrarReciboDAOLocal administrarReciboDAOLocal;
    @Autowired
    private TbCategoriaTasasConvenioFacadeLocal tbCategoriaTasasConvenioFacadeLocal;
    @Autowired
    private TbSuministroUsuarioFacadeLocal tbSuministroUsuarioFacadeLocal;
    @Autowired
    private TbCarteraFacadeLocal tbCarteraFacadeLocal;
    @Autowired
    private TbCarteraDetalleFacadeLocal tbCarteraDetalleFacadeLocal;
    @Autowired
    private ConsultaMACDAOLocal consultaMACDAOLocal;
    @Autowired
    private TbReclamoFacadeLocal tbReclamoFacadeLocal;
    @Autowired
    private TbSuministroFacadeLocal tbSuministroFacadeLocal;
    @Autowired
    private AdministrarTablasDAOLocal administrarTablasDAOLocal;
    @Autowired
    private BeanBindingCatastroDAOLocal beanBindingCatastroDAOLocal;
    @Autowired
    private ServicioListas servicioListas;
    
    private static Logger verlog = LoggerFactory.getLogger(ConvenioBusiness.class);

    public TbCarteraFacadeLocal getTbCarteraFacadeLocal() {
        return tbCarteraFacadeLocal;
    }

    public void setTbCarteraFacadeLocal(TbCarteraFacadeLocal tbCarteraFacadeLocal) {
        this.tbCarteraFacadeLocal = tbCarteraFacadeLocal;
    }

    @Override
    public RespuestaData verificarDisponibilidadConvenio(long numInscripcion, int idTipoConvenio) throws RuntimeException {
        Parametro tipoConvenio = Parametro.getTipoConvenio(String.valueOf(idTipoConvenio));
        switch (tipoConvenio) {
            case IdTipoConvenio_POR_DEUDA:
                return verificarDisponibilidadConvenio_POR_DEUDA(numInscripcion);
            case IdTipoConvenio_POR_CONEXION_AGUA:
            case IdTipoConvenio_POR_CONEXION_DESAGUE:
            case IdTipoConvenio_POR_CONEXION_AGUA_DESAGUE:
            case IdTipoConvenio_POR_ENCARGATURA:
            default:
                throw new RuntimeException("LOGICA PARA CONVENIO " + tipoConvenio.getDescripcion() + " NO DEFINIDO");
        }
    }

    private RespuestaData verificarDisponibilidadConvenio_POR_DEUDA(long numInscripcion) {
        Session session = null;
        RespuestaData rptaConvenioSuministro = null;
        try {
            session = Sesion.getSesionComercial();
            Parametro tipoConvenio = Parametro.IdTipoConvenio_POR_DEUDA;
            int maxCantidadPermitida = 1;
            TbSuministro tbSuministro = administrarSuministroDAOLocal.buscarSuministro_L(session, numInscripcion);
            bussinessSuministroLocal.verificarSuministro(tbSuministro);
            servicioUsuario.verificarUsuarioProvDist(tbSuministro.getIdProvincia(), tbSuministro.getIdDistrito());
            List<TbConveniosSuministro> conveniosSuministros = convenioDaoLocal.buscarConveniosPendientes(session, numInscripcion);
            validarSuministroExcedeNumMaxConveniosPorDeuda(session, numInscripcion);
            evaluarCantidadTipoConvenio(conveniosSuministros, tipoConvenio, maxCantidadPermitida);
            List<TbReciboFacturacion> recibos = convenioDaoLocal.buscarRecibosFacturacionPorEstado(session, numInscripcion, Parametro.IdEstadoPagoRF_PENDIENTE, Parametro.IdEstadoPagoRF_EN_NOTA_CREDITO, Parametro.IdEstadoPagoRF_EN_NOTA_DEBITO, Parametro.IdEstadoPagoRF_PAGO_PARCIAL_CONVENIO);
            List<TbReciboFacturacion> recibosEnReclamo = convenioDaoLocal.buscarRecibosFacturacionPorEstado(session, numInscripcion, Parametro.IdEstadoPagoRF_RECLAMO);
            List<TbReciboColateral> recColaterales = convenioDaoLocal.buscarRecibosColateralPorEstado(session, numInscripcion, Parametro.IdEstadoPagoRC_PENDIENTE, Parametro.IdEstadoPagoRC_PAGO_PARCIAL_CONVENIO, Parametro.IdEstadoPagoRC_EN_NOTA_CREDITO, Parametro.IdEstadoPagoRC_EN_NOTA_DEBITO);
            List<TbNotaCobranza> notasCobranza = convenioDaoLocal.buscarNotasCobranzaPorEstado(session, numInscripcion, Parametro.IdEstadoNotaCobranza_PENDIENTE, Parametro.IdEstadoNotaCobranza_PAGO_PARCIAL_CONVENIO);
            List<TbNota> notas = convenioDaoLocal.buscarNotasPorEstado(session, numInscripcion, Parametro.IdEstadoPagoN_PENDIENTE, Parametro.IdEstadoPagoN_PAGO_PARCIAL_CONVENIO);
            tieneReciboEnReclamo(recibosEnReclamo);
            recibos = filtrarRecibosPOR_DEUDA(recibos);
            notas = filtrarNotasPOR_DEUDA(notas);
            recColaterales = filtrarColateralesPOR_DEUDA(session, recColaterales);
//            asignarMontosReciboFacturacion_PAGO_PARCIAL_CONVENIO(recibos);
            //En esta lista se retorna todos los recibos que entraran en convenio tanto colaterales como de pensiones
            List<TO_ReciboFacturacion> listaTOReciboFacturacion = obtenerListaTORecibosFacturacion(recibos, recColaterales, notasCobranza, notas);
            Collections.sort(listaTOReciboFacturacion);
            TO_SuministroHeader suministroHeader = Utiles_Convert_Entidad_TO.convierteSuministroHeaderATO(tbSuministro);
            TO_SuministroCorte toSuministroCorte = bussinessSuministroLocal.obtenerTOSuministroCorte(session, tbSuministro);
            suministroHeader.setToSuministroCorte(toSuministroCorte);
            List<TO_Servicio> listaServicioCortes = getListaServicioCortes(session, toSuministroCorte);

//            BigDecimal tasa = getTasa(session, 1, tipoConvenio.getVal());
            TO_Cliente tbClientePropietario = getClientePropietarioSuministro(session, numInscripcion);
            List<TO_ObjetoTipo> tOCategoriasSuministro = getTOCategoriasSuministro(tbSuministro);
            //obtener paramateros del convenio por suministro
            TbConvenioDeudaParametrosAutorizados tcdpa = consultaMACDAOLocal.
                    buscarConvenioDeudaParametrosAutorizadosXSuministro(session, numInscripcion);
            rptaConvenioSuministro = new RespuestaData();
            rptaConvenioSuministro.setSuministroHeader(suministroHeader);
            rptaConvenioSuministro.setListaReciboFacturacion(listaTOReciboFacturacion);
            rptaConvenioSuministro.setCliente(tbClientePropietario);
            rptaConvenioSuministro.setListCategorias(tOCategoriasSuministro);
            rptaConvenioSuministro.setFlagAutorizaCuotaInicial(tcdpa != null ? tcdpa.getFlagAutorizaCuotaInicial() : false);
            rptaConvenioSuministro.setFlagAutorizaNumeroCuotas(tcdpa != null ? tcdpa.getFlagAutorizaNumeroCuotas() : false);
            rptaConvenioSuministro.setFlagPermiteUnRecibo(tcdpa != null ? tcdpa.isFlagPermiteUnRecibo() : false);
            rptaConvenioSuministro.setListaServiciosCortes(listaServicioCortes);
            verlog.debug("RECIBOS ACEPTADOS " + recibos);
        } catch (RuntimeException e) {
            throw e;
        } catch (Exception e) {
        }finally {
            Sesion.cerrarSession(session);
        }
        return rptaConvenioSuministro;
    }

    private void tieneReciboEnReclamo(List<TbReciboFacturacion> recibosEnReclamo) {
        if (recibosEnReclamo != null && !recibosEnReclamo.isEmpty()) {
            throw new ExceptionConvenio("SUMINISTRO TIENE " + recibosEnReclamo.size() + " RECIBO(S) EN RECLAMO");
        }
    }

    private List<TO_Servicio> getListaServicioCortes(Session s, TO_SuministroCorte toSuministroCorte) {
        List<TO_Servicio> lista = null;
        List<TbServicio> list = new ArrayList<TbServicio>();
        if (toSuministroCorte.getNumInscripcion() > 0L) {
            int reaperturaSimple = Parametro.SERVICIO_ReaperturaConexionDomiciliariaAguaPotable.getInt();
            int cierreSimple = Parametro.SERVICIO_CierreConexionDomiciliariaAguaPotable.getInt();//170 y 96
            int reaperturaDrastica = Parametro.SERVICIO_ReaperturaReposicionMedioMetroTuberiaAguaPotable.getInt();
            int cierreDrastico = Parametro.SERVICIO_CierreRetiroMedioMetroConexionDomiciliariaAguaPotable.getInt();
            if (!toSuministroCorte.isSolicitudReapertura()) {
                if (toSuministroCorte.isCorteDrastico()){
                    list.add(tbServicioFacadeLocal.find(s, reaperturaDrastica));
                } else {
                    list.add(tbServicioFacadeLocal.find(s, reaperturaSimple));
                }                
            }
            if (!toSuministroCorte.isCargoCorteFacturado()) {
                if (toSuministroCorte.isCorteDrastico()) {
                    list.add(tbServicioFacadeLocal.find(s, cierreDrastico));
                } else {
                    list.add(tbServicioFacadeLocal.find(s, cierreSimple));
                }                
            }
            lista = Utiles_Convert_Entidad_TO.convierteListaServicioATO(list);
        }
        return lista;
    }

    private List<TableBeanBinding_ConveniosSuministro> getListaConveniosActivos(Session s, Long numSuministro) {
        List<TableBeanBinding_ConveniosSuministro> lista;
        lista =
        	    s.createNamedQuery("TableBeanBinding_ConveniosSuministro.getConveniosActivosSuministro", TableBeanBinding_ConveniosSuministro.class)
        	     .setParameter(1, numSuministro)
        	     .list();
        
        return lista;
    }
    private void obtenerListaConvenioARefinanciarOFraccionamientoDU(List<TableBeanBinding_ConveniosSuministro> listaConvenioActivos, List<TableBeanBinding_ConveniosSuministro> listaConvenioARefinanciar,List<TableBeanBinding_ConveniosSuministro> listaConvenioFraccionamientoDU){
        String idTipoConvenioFraccionamientoDU = Parametro.IdTipoConvenio_POR_DECRETO_URGENCIA_036_2020.getVal();
        if(listaConvenioActivos != null && !listaConvenioActivos.isEmpty()){
            for(TableBeanBinding_ConveniosSuministro convenioActivo: listaConvenioActivos){
                String idTipoConvenioActivo = convenioActivo.getIdTipoConvenio();
                listaConvenioARefinanciar.add(convenioActivo);
                /*
                if(idTipoConvenioActivo.compareTo(idTipoConvenioFraccionamientoDU) != 0){
                    listaConvenioARefinanciar.add(convenioActivo);
                }else{
                    listaConvenioFraccionamientoDU.add(convenioActivo);
                }
                */
            }
        }
    }
    
    private List<TO_ObjetoTipo> getTOCategoriasSuministro(TbSuministro tbSuministro) {
        HashSet<TbCategoria> hs = new HashSet<TbCategoria>(1);
        List<TO_ObjetoTipo> lista;
        Collection<TbUnidadUso> tbUnidadUsoCollection = tbSuministro.getTbUnidadUsoCollection();
        for (TbUnidadUso tbUnidadUso : tbUnidadUsoCollection) {
            boolean vigente = tbUnidadUso.getVigente();
            if (vigente) {
                TbCategoria tbCategoria = tbUnidadUso.getTbCategoria();
                hs.add(tbCategoria);
            }
        }
        ArrayList<TbCategoria> arrayList = new ArrayList<TbCategoria>(hs);
        lista = Utiles_Convert_Entidad_TO.convierteCategoriaATO(arrayList);
//        System.out.println("tamanio de lista : " + lista.get(0).toString());
        return lista;
    }

    private TO_Cliente getClientePropietarioSuministro(Session s, long numInscripcion) {
        TO_Cliente tbCliente = new TO_Cliente();
        TbSuministroTitular tbSuministroTitular = tbSuministroUsuarioFacadeLocal.buscarTbSuministroTitularDeSuministro(s, numInscripcion);
        if (tbSuministroTitular != null) tbCliente = new TO_Cliente(tbSuministroTitular.getTbCliente());        
        return tbCliente;
    }

    private BigDecimal getTasa(Session s, long idCorrCategoria, String idTipoConvenioT) {
        TbCategoriaTasasConvenioPK tbCategoriaTasasConvenioPK = new TbCategoriaTasasConvenioPK(idCorrCategoria, idTipoConvenioT);
        TbCategoriaTasasConvenio tbCategoriaTasasConvenio = tbCategoriaTasasConvenioFacadeLocal.buscar(s, tbCategoriaTasasConvenioPK);
        if (tbCategoriaTasasConvenio != null) {
            return tbCategoriaTasasConvenio.getTasa().setScale(2);
        }
        throw new ExceptionConvenio("NO SE HA ENCONTRADO TASA PARA " + tbCategoriaTasasConvenioPK);
    }

    private List<TbReciboFacturacion> filtrarRecibosPOR_DEUDA(List<TbReciboFacturacion> recibos) {
        List<TbReciboFacturacion> lista = null;
        if (recibos != null) {
            lista = new ArrayList<TbReciboFacturacion>(1);
            for (TbReciboFacturacion tbReciboFacturacion : recibos) {
                filtrarReciboFacturacionPOR_DEUDA(lista, tbReciboFacturacion);
            }
        }
        return lista;
    }

    private List<TbReciboColateral> filtrarColateralesPOR_DEUDA(Session s, List<TbReciboColateral> recibos) {
        List<TbReciboColateral> lista = null;
        if (recibos != null) {
            lista = new ArrayList<TbReciboColateral>(1);
            for (TbReciboColateral tbReciboColateral : recibos) {
                filtrarColateralPOR_DEUDA(s, lista, tbReciboColateral);
            }
        }
        return lista;
    }

    private List<TbNota> filtrarNotasPOR_DEUDA(List<TbNota> notas) {
        List<TbNota> lista = null;
        if (notas != null) {
            lista = new ArrayList<TbNota>(1);
            for (TbNota tbNota : notas) {
                filtrarNotaPOR_DEUDA(lista, tbNota);
            }
        }
        return lista;
    }
    
    private List<TbNotaCobranza> filtrarNotasCobranzaPOR_DEUDA(List<TbNotaCobranza> notasCobranza) {
        List<TbNotaCobranza> lista = null;
        if (notasCobranza != null) {
            lista = new ArrayList<TbNotaCobranza>(1);
            for (TbNotaCobranza tbNota : notasCobranza) {
                filtrarNotaCobranzaPOR_DEUDA(lista, tbNota);
            }
        }
        return lista;
    }

    private void filtrarReciboPOR_DEUDA(List<TbReciboFacturacion> lista, TbReciboFacturacion tbReciboFacturacion) {
        //segun cmop no flag nota no convenio, no judicial
        if (!tbReciboFacturacion.getFlagJudicial() && !tbReciboFacturacion.getFlagEnConvenio()) {
            if (tbReciboFacturacion.getFlagAfectadoNota()) {
                TbNota tbNota = tbReciboFacturacion.getTbNota();
                if (tbNota == null) {
                    throw new ExceptionConvenio("RECIBO DE FACTURACION " + tbReciboFacturacion + " TIENE FLAG EN NOTA PERO NO SE ENCUENTRA NOTA");
                }
                short idEstadoNotaT = tbNota.getIdEstadoNotaT();
                if (Parametro.IdEstadoPagoN_PENDIENTE.compare(String.valueOf(idEstadoNotaT))) {
                    lista.add(tbReciboFacturacion);
                } else if ((Parametro.IdEstadoPagoN_PAGO_PARCIAL_CONVENIO.compare(String.valueOf(idEstadoNotaT)))) {
                    String estadoConnvenio = null;
                    List<TbConvenioRecibos> listaTbConvenioRecibosFacturacion = new ArrayList<TbConvenioRecibos>(tbNota.getTbConvenioRecibosCollection());
                    if (listaTbConvenioRecibosFacturacion.size() > 0) {
                        estadoConnvenio = listaTbConvenioRecibosFacturacion.get(0).getTbConvenio().getIdEstadoConvenioT();
                    }
                    if (Parametro.IdEstadoConvenio_ANULADO.compare(estadoConnvenio)) {
                        lista.add(tbReciboFacturacion);
                    }
                } else {
                    verlog.debug("RECIBO FILTRADO(DEBE SER PENDIENTE) : " + tbReciboFacturacion.getIdCorrRecfac() + " POR ESTADO NOTA " + idEstadoNotaT);
                }
            } else {
                lista.add(tbReciboFacturacion);
            }
        } else {
            verlog.debug("RECIBO FILTRADO : " + tbReciboFacturacion.getIdCorrRecfac() + " POR JUDICIAL O CONVENIO");
        }
    }

    private void filtrarReciboFacturacionPOR_DEUDA(List<TbReciboFacturacion> lista, TbReciboFacturacion tbReciboFacturacion) {
        //segun cmop no flag nota no convenio, no judicial
        if (!tbReciboFacturacion.getFlagJudicial() && !tbReciboFacturacion.getFlagEnConvenio()) {
            lista.add(tbReciboFacturacion);
        } else {
            verlog.debug("RECIBO FILTRADO : " + tbReciboFacturacion.getIdCorrRecfac() + " POR JUDICIAL O CONVENIO");
        }
    }

    private void filtrarNotaPOR_DEUDA(List<TbNota> lista, TbNota tbNota) {
        //segun cmop no flag nota no convenio, no judicial
        if (!tbNota.getFlagJudicial() && !tbNota.getFlagEnConvenio()) {
            lista.add(tbNota);
        } else {
            verlog.debug("RECIBO FILTRADO : " + tbNota.getIdCorrTbNota() + " POR JUDICIAL O CONVENIO");
        }
    }
    
    private void filtrarColateralPOR_DEUDA(Session s, List<TbReciboColateral> lista, TbReciboColateral tbReciboColateral) {
        //segun cmop no flag nota no convenio, no judicial
        if (!tbReciboColateral.getFlagEnConvenio()) {
            if (tbReciboColateral.getFlagAfectadoNota()) {
                TbNota tbNota = tbNotaFacadeLocal.findXReciboColateral(s, tbReciboColateral);
                if (tbNota == null) {
                    throw new ExceptionConvenio("RECIBO COLATERAL " + tbReciboColateral + " TIENE FLAG EN NOTA PERO NO SE ENCUENTRA NOTA");
                }
                short idEstadoNotaT = tbNota.getIdEstadoNotaT();
                if (Parametro.IdEstadoPagoN_PENDIENTE.compare(String.valueOf(idEstadoNotaT))) {
                    lista.add(tbReciboColateral);
                } else {
                    verlog.debug("RECIBO FILTRADO(DEBE SER PENDIENTE) : " + tbReciboColateral.getIdCorrReccol() + " POR ESTADO NOTA " + idEstadoNotaT);
                }
            } else {
                lista.add(tbReciboColateral);
            }
        } else {
            verlog.debug("RECIBO COLATERAL FILTRADO : " + tbReciboColateral.getIdCorrReccol() + " POR CONVENIO");
        }
    }
    
    private void filtrarNotaCobranzaPOR_DEUDA(List<TbNotaCobranza> lista, TbNotaCobranza tbNotaCobranza) {
        //segun cmop no flag nota no convenio, no judicial
        if (!tbNotaCobranza.getFlagJudicial() && !tbNotaCobranza.getFlagEnConvenio()) {
            lista.add(tbNotaCobranza);
        } else {
            verlog.debug("RECIBO FILTRADO : " + tbNotaCobranza.getIdCorrNcob()+ " POR JUDICIAL O CONVENIO");
        }
    }

    private List<TO_ReciboFacturacion> obtenerListaTORecibosFacturacion(List<TbReciboFacturacion> listaRF, List<TbReciboColateral> listaRC, List<TbNotaCobranza> notasCobranza, List<TbNota> notas) {
        List<TO_ReciboFacturacion> lista = null;
        if (listaRF != null) {
            lista = new ArrayList<TO_ReciboFacturacion>();
            for (TbReciboFacturacion tbReciboFacturacion : listaRF) {
                TO_ReciboFacturacion torf;
                torf = Utiles_Convert_Entidad_TO.convierteTbReciboFacturacionATO(tbReciboFacturacion, false);
                lista.add(torf);
            }
        }
        if (listaRC != null) {
            lista = lista == null ? new ArrayList<TO_ReciboFacturacion>() : lista;
            for (TbReciboColateral tbReciboColateral : listaRC) {
                TO_ReciboFacturacion torc;
                torc = Utiles_Convert_Entidad_TO.convierteTbReciboFacturacionATO(tbReciboColateral);
                lista.add(torc);
            }
        }
        if (notas != null) {
            lista = lista == null ? new ArrayList<TO_ReciboFacturacion>() : lista;
            for (TbNota tbNota : notas) {
                TO_ReciboFacturacion torc;
                torc = Utiles_Convert_Entidad_TO.convierteTbReciboFacturacionATO(tbNota, false);
                if(torc!=null)lista.add(torc);
            }
        }
        if (notasCobranza != null) {
            lista = lista == null ? new ArrayList<TO_ReciboFacturacion>() : lista;
            for (TbNotaCobranza tbNotaCobranza : notasCobranza) {
                TO_ReciboFacturacion torc;
                torc = Utiles_Convert_Entidad_TO.convierteTbReciboFacturacionATO(tbNotaCobranza);
                lista.add(torc);
            }
        }
        return lista;
    }

    private void evaluarCantidadTipoConvenio(List<TbConveniosSuministro> listaConveniosSuministro, Parametro tipoConvenio, int maxCantidadPermitida) throws ExceptionConvenio {
        int maxCantidad = maxCantidadPermitida;
        for (TbConveniosSuministro tbConveniosSuministro : listaConveniosSuministro) {
            String idTipoConvenioT = tbConveniosSuministro.getTbConvenio().getIdTipoConvenioT();
            if (tipoConvenio.compare(idTipoConvenioT)) {
                maxCantidadPermitida--;
                verlog.info("maxCantidadPermitida ----> " + maxCantidadPermitida);
                if (maxCantidadPermitida < 1) {
                    throw new ExceptionConvenio("EL SUMINISTRO EXCEDE LA CANTIDAD PERMITIDA (" + maxCantidad + ") DE CONVENIOS " + tipoConvenio.getDescripcion());
                }
            }
        }
    }

    @Override
    public List<TableBeanBinding_ConveniosAnular> obtenerConveniosAnularAutomatico(int idProvincia, int idDistrito, int idCiclo, int anioPeriodo, int mesPeriodo, String idSituacionConexion) throws ExceptionConvenio, Exception {
        List<TableBeanBinding_ConveniosAnular> lista = null;
        Session s = null;
        try {
            s = Sesion.getSesionComercial();
            TbPeriodoEstadoDistrito estadoDistrito = (TbPeriodoEstadoDistrito) s.get(TbPeriodoEstadoDistrito.class, new TbPeriodoEstadoDistritoPK(anioPeriodo, mesPeriodo, idProvincia, idDistrito, idCiclo));
            if (estadoDistrito == null) {
                throw new ExceptionConvenio("ESTADO DE PERIODO DISTRITO NO ENCONTRADO");
            }
            if (estadoDistrito.getFlagTerminado()) {
                throw new ExceptionConvenio("ESTADO DE PERIODO DISTRITO SE ENCUENTRA TERMINADO");
            }
            if (estadoDistrito.getIdEstadoFacturacion().equals(Parametro.IdEstadoFacturacionPeriodoDistrito_FACTURACION_EN_PROCESO.getInt())) {
                throw new ExceptionConvenio("NO PUEDE ANULAR CONVENIOS PORQUE SE HA EMPEZADO CON EL PROCESO DE FACTURACION");
            }
            if (estadoDistrito.getIdEstadoFacturacion().equals(Parametro.IdEstadoFacturacionPeriodoDistrito_FACTURACION_TERMINADA.getInt())) {
                throw new ExceptionConvenio("NO PUEDE ANULAR CONVENIOS PORQUE YA SE HA FACTURADO");
            }
            
            
            Query<TableBeanBinding_ConveniosAnular> consulta =
            	    s.createNamedQuery("TableBeanBinding_ConveniosAnular.getConveniosAnularAutomatico", TableBeanBinding_ConveniosAnular.class)
            	    .setParameter(1, idProvincia)
            		.setParameter(2, idDistrito)
            		.setParameter(3, idCiclo)
            		.setParameter(4, anioPeriodo)
            		.setParameter(5, mesPeriodo)
            		.setParameter(6, idSituacionConexion);
            
            lista = consulta.list();
        } finally {
            Sesion.cerrarSession(s);
        }
        return lista;
    }

    private void evaluarConvenioAnulacion(TbConvenio tbConvenio) {
        if (tbConvenio == null) {
            throw new ExceptionConvenio("CONVENIO NO EXISTE");
        }
        if (Parametro.IdEstadoConvenio_ANULADO.compare(tbConvenio.getIdEstadoConvenioT())) {
            throw new ExceptionConvenio("CONVENIO YA SE ENCUENTRA ANULADO");
        }
        if (Parametro.IdEstadoConvenio_CONCLUIDO.compare(tbConvenio.getIdEstadoConvenioT())) {
            throw new ExceptionConvenio("CONVENIO HA SIDO CONCLUIDO");
        }

        String idTipoConvenioT = tbConvenio.getIdTipoConvenioT();
        Parametro tipoConvenio = Parametro.getTipoConvenio(idTipoConvenioT);
        switch (tipoConvenio) {
            case IdTipoConvenio_POR_ENCARGATURA:
                throw new ExceptionConvenio("NO SE PUEDE ANULAR CONVENIO " + tbConvenio.getIdCorrConvenios() + " DE TIPO " + tipoConvenio.getDescripcion() + ", LOGICA NO IMPLEMENTADA");
            default:
                break;
        }

    }

    @Override
    public boolean anularConvenioIndividual(long numconvenio) throws Exception {
        Session s = null;
        boolean var = false;
        try {
            s = Sesion.getSesionComercial();
            TbConvenio tbConvenio = tbConvenioFacadeLocal.find(s, Long.valueOf(numconvenio));
            evaluarConvenioAnulacion(tbConvenio);
            TbConveniosSuministro tbConveniosSuministro = tbConvenio.getTbConveniosSuministro();
            if (tbConveniosSuministro != null) {
                validarSuministroExcedeNumMaxConveniosPorDeuda(s, tbConveniosSuministro.getNumInscripcion());
            }
            if (s != null && s.isOpen()) {
                s.close();
            }
            ArrayList<Long> lista = new ArrayList<Long>(1);
            lista.add(numconvenio);
            var = anularConvenioAutomatico(lista, Parametro.IdMotivoAnulacionConvenio_MANUAL.getVal());//Manual porque es anulacion de convenio individual
        } catch (Exception ex) {
            throw ex;
        } finally {
            Sesion.cerrarSession(s);
        }
        return var;
    }

    private boolean anularConvenioIndividualParaRefinanciar(Session s, TbConvenio tbConvenio, TbSuministro tbSuministro, TbUsuario usuario) throws Exception {
        boolean var = false;
        boolean tienePagosConvenio;
        boolean isFraccionamiento = false;
        try {
            Fecha now = new Fecha();
            evaluarConvenioAnulacion(tbConvenio);
            tienePagosConvenio = tienePagosConvenioAAnular(tbConvenio);
            String idTipoConvenioT = tbConvenio.getIdTipoConvenioT();
            Parametro tipoConvenio = Parametro.getTipoConvenio(idTipoConvenioT);
            String tipoConvenioString = "CONVENIO";
            if(tipoConvenio.getInt() == Parametro.IdTipoConvenio_POR_DECRETO_URGENCIA_036_2020.getInt()) {
                tipoConvenioString = "FRACCIONAMIENTO";
                isFraccionamiento = true;
            }
            String idMotivoAnulacionConvenioT = tienePagosConvenio ? Parametro.IdMotivoAnulacionConvenio_MANUAL.getVal() : Parametro.IdMotivoAnulacionConvenio_ERROR_OPERARIO.getVal();
            String motivoObservacion = "SE ANULÓ EL " + tipoConvenioString + " " + tbConvenio.getIdCorrConvenios() + " EL DÍA " + now.getFecha() + ", MOTIVO DE ANULACIÓN: " + Parametro.getMotivoAnulacionConvenio(idMotivoAnulacionConvenioT).getDescripcion() + ". POR USUARIO " + usuario.getIdUsuario() + " - " + usuario.getNombreCalculado();
            actualizarDatosConvenioAnular(s, tbConvenio, now, motivoObservacion, usuario, idMotivoAnulacionConvenioT);
            TbNota tbNota = tbNotaFacadeLocal.buscarNotaPagoXNumInscripcionAndEstado(s, tbConvenio.getNumInscripcion(), (short) Parametro.IdEstadoPagoN_PENDIENTE.getInt());
            actualizarNotaPagoAnular(s, tbNota);
            registrarAnulacionConvenio_CtaCte(s, tbConvenio, tienePagosConvenio, isFraccionamiento);
            registrarAnulacionConvenioComportamientoComercial(s, tbSuministro, tbConvenio, motivoObservacion, now);
            s.flush();
        } catch (Exception ex) {
            throw ex;
        }
        return var;
    }

    private void actualizarDatosConvenioAnular(Session s, TbConvenio tbConvenio, Fecha now, String motivoObservacion, TbUsuario usuario, String idMotivoAnulacionConvenioT) {
        tbConvenio.setIdEstadoConvenioT(Parametro.IdEstadoConvenio_ANULADO.getVal());
        tbConvenio.setFechaTermino(now.getDate());
        tbConvenio.setIdMotivoAnulacionConvenioT(idMotivoAnulacionConvenioT);
        tbConvenio.setObservacionesAnulacionConvenio(motivoObservacion);
        tbConvenio.setIdUsuarioAnulado(usuario.getIdUsuario());
        tbConvenio.setNombreUsuarioAnulado(usuario.getNombreCalculado());
        s.merge(tbConvenio);
    }

    private List<TbConvenioRecibos> getRecibosEnConvenio(Session s, Long idCorrConvenio) {
        CriteriaBuilder cb = s.getCriteriaBuilder();
        CriteriaQuery<TbConvenioRecibos> cq = cb.createQuery(TbConvenioRecibos.class);
        Root<TbConvenioRecibos> root = cq.from(TbConvenioRecibos.class);

        // JOIN FETCH de las relaciones
        root.fetch("tbConvenio", JoinType.LEFT);
        root.fetch("tbReciboFacturacion", JoinType.LEFT);
        root.fetch("tbReciboColateral", JoinType.LEFT);
        root.fetch("tbNota", JoinType.LEFT);

        // Restricción por idCorrConvenios
        Predicate predicate = cb.equal(root.get("tbConvenio").get("idCorrConvenios"), idCorrConvenio);

        cq.select(root).where(predicate);

        return s.createQuery(cq).getResultList();
    }

    private void actualizarNotaPagoAnular(Session s, TbNota tbNota) {
        if (tbNota != null) {
            tbNota.setIdEstadoNotaT((short) Parametro.IdEstadoPagoN_ANULADO.getInt());
            s.merge(tbNota);
        }
    }

    private void registrarAnulacionConvenioComportamientoComercial(Session s, TbSuministro tbSuministro, TbConvenio tbConvenio, String motivoObservacion, Fecha now) {
        TbComportamientoComercial comportamientoComercial = new TbComportamientoComercial();
        comportamientoComercial.setDescripcion(motivoObservacion);
        comportamientoComercial.setFechaProceso(now.getDate());
        comportamientoComercial.setIdTipoAnexo(Parametro.IdAnexo_CONVENIO.getVal());
        comportamientoComercial.setNumAnexo("" + tbConvenio.getIdCorrConvenios());
        comportamientoComercial.setTbSuministro(tbSuministro);
        s.persist(comportamientoComercial);
    }

    private TbConveniosSuministro getTbConveniosSuministro(ObjetoRegistrarConvenio orc) {
        TbConveniosSuministro tbConveniosSuministro = new TbConveniosSuministro();
        tbConveniosSuministro.setIdTipoSolicitanteConvenioT(orc.getIdTipoSolicitanteConvenioT().getVal());
        tbConveniosSuministro.setNumInscripcion(orc.getNumInscripcion());
        return tbConveniosSuministro;
    }

    private TbConvenioSolicitante getTbConvenioSolicitante(ObjetoRegistrarConvenio orc) {
        TbConvenioSolicitante tbConvenioSolicitante = new TbConvenioSolicitante();
        DatoSolicitanteDeclaraciones solicitante = orc.getSolicitante();
        tbConvenioSolicitante.setApellidoMaterno(solicitante.getApellidoMaterno());
        tbConvenioSolicitante.setApellidoPaterno(solicitante.getApellidoPaterno());
        tbConvenioSolicitante.setEmailCliente(solicitante.getEmailCliente());
        tbConvenioSolicitante.setIdSolicitante(solicitante.getIdCliente());
        tbConvenioSolicitante.setIdTipoDocumentoT(solicitante.getIdTipoDocumentoT());
        tbConvenioSolicitante.setNombreCliente(solicitante.getNombreCliente());
        tbConvenioSolicitante.setTelefonoCliente(solicitante.getTelefonoCliente());
        return tbConvenioSolicitante;
    }

    private TbConvenioDeclaracionJurada01 getTbConvenioDeclaracionJurada01(ObjetoRegistrarConvenio orc, TbConvenio tbConvenio, TbSuministro tbSuministro) {
        TbConvenioDeclaracionJurada01 tbConvenioDeclaracionJurada01 = null;
        DatoSolicitanteDeclaraciones solicitante = orc.getSolicitante();
        if (orc.getIdTipoSolicitanteConvenioT() != null && !Parametro.IdTipoSolicitanteConvenio_TITULAR.compare(orc.getIdTipoSolicitanteConvenioT().getVal())) {
            tbConvenioDeclaracionJurada01 = new TbConvenioDeclaracionJurada01();
            tbConvenioDeclaracionJurada01.setApPaterno(solicitante.getApellidoPaterno());
            tbConvenioDeclaracionJurada01.setApMaterno(solicitante.getApellidoMaterno());
            tbConvenioDeclaracionJurada01.setNombres(solicitante.getNombreCliente());
            tbConvenioDeclaracionJurada01.setDocumentoIdentidad(solicitante.getIdCliente());
            tbConvenioDeclaracionJurada01.setMotivo(solicitante.getMotivo());
            tbConvenioDeclaracionJurada01.setIdTipoFinalidadT(Parametro.IdTipoFinalidadConvenio_DEUDA.getVal());
            tbConvenioDeclaracionJurada01.setIdTipoFiliacionT(solicitante.getIdTipoFiliacion());
            tbConvenioDeclaracionJurada01.setFiliacionOtro(solicitante.getEspecifiqueOther());
            tbConvenioDeclaracionJurada01.setDireccionPredio(tbSuministro.getDireccionPredio());
            tbConvenioDeclaracionJurada01.setNumInscripcion(tbSuministro.getNumInscripcion());
            tbConvenioDeclaracionJurada01.setIdProvincia(tbSuministro.getIdProvincia());
            tbConvenioDeclaracionJurada01.setIdDistrito(tbSuministro.getIdDistrito());
            tbConvenioDeclaracionJurada01.setTbConvenio(tbConvenio);
        }
        return tbConvenioDeclaracionJurada01;
    }

    private TbConvenioDeclaracionJurada02 getTbConvenioDeclaracionJurada02(ObjetoRegistrarConvenio orc, TbConvenio tbConvenio, TbSuministro tbSuministro, List<TbConvenioCuotas> listaCuotas) {
        BigDecimal montoDeuda = BigDecimal.ZERO;
        for (TbConvenioCuotas cuota : listaCuotas) {
            montoDeuda = montoDeuda.add(cuota.getMonto());
        }

        TbConvenioDeclaracionJurada02 tbConvenioDeclaracionJurada02 = null;
        DatoSolicitanteDeclaraciones solicitante = orc.getSolicitante();
        if (solicitante.getIdTipoCalidad() != null) {
            tbConvenioDeclaracionJurada02 = new TbConvenioDeclaracionJurada02();
            tbConvenioDeclaracionJurada02.setApPaterno(solicitante.getApellidoPaterno());
            tbConvenioDeclaracionJurada02.setApMaterno(solicitante.getApellidoMaterno());
            tbConvenioDeclaracionJurada02.setNombres(solicitante.getNombreCliente());
            tbConvenioDeclaracionJurada02.setDocumentoIdentidad(solicitante.getIdCliente());
            tbConvenioDeclaracionJurada02.setIdTipoCalidadDeT(solicitante.getIdTipoCalidad());
            tbConvenioDeclaracionJurada02.setCalidadDeOtro(solicitante.getEspecifiqueOtherTipoCalidad());
            tbConvenioDeclaracionJurada02.setFlagCategoriaDomestica1(solicitante.getFlagCateDomI());
            tbConvenioDeclaracionJurada02.setFlagCategoriaDomestica2(solicitante.getFlagCateDomII());
            tbConvenioDeclaracionJurada02.setFlagCategoriaComercial(solicitante.getFlagCateCome());
            tbConvenioDeclaracionJurada02.setFlagCategoriaIndustrial(solicitante.getFlagCateIndr());
            tbConvenioDeclaracionJurada02.setFlagCategoriaEstatal(solicitante.getFlagCateEsta());
            tbConvenioDeclaracionJurada02.setFlagCategoriaSocial(solicitante.getFlagCateSoci());
            tbConvenioDeclaracionJurada02.setIdProvincia(tbSuministro.getIdProvincia());
            tbConvenioDeclaracionJurada02.setIdDistrito(tbSuministro.getIdDistrito());
            tbConvenioDeclaracionJurada02.setFecha(tbConvenio.getFechaCelebracion());
            tbConvenioDeclaracionJurada02.setMontoDeuda(montoDeuda);
            tbConvenioDeclaracionJurada02.setDireccionPredio(tbSuministro.getDireccionPredio());
            tbConvenioDeclaracionJurada02.setNumInscripcion(tbSuministro.getNumInscripcion());
            tbConvenioDeclaracionJurada02.setTbConvenio(tbConvenio);
        }
        return tbConvenioDeclaracionJurada02;
    }

    private TbNota getTbNota_Convenio_POR_DEUDA(Session s, ObjetoRegistrarConvenio orc, TbSuministro tbSuministro, TbUsuario usuario) throws Exception{
        TbNota tbNota = new TbNota();
        Date date = Calendar.getInstance().getTime();
        BigDecimal cuotaInicial = orc.getConvenioCuota().getCuotaInicial();
        BigDecimal igv = BigDecimal.ZERO.setScale(2);
        ImporteDetalle importeDetalle = new ImporteDetalle(1, cuotaInicial, false);
        ImporteIGVMontoTotal iigvmt = ImporteIGVMontoTotal.calcularMontos(importeDetalle, igv);

        DatoSolicitanteDeclaraciones solicitante = orc.getSolicitante();
        tbNota.setNotaCodigo(administrarReciboDAOLocal.getSiguienteCodNotaPago(s));
        tbNota.setNotaSerie(servicioParametros.getSerie_nota_pago());
        tbNota.setNotaVerificacion(administrarReciboDAOLocal.getCodigoVerificacionNota());
        tbNota.setIdEstadoNotaT((short) Parametro.IdEstadoPagoN_PENDIENTE.getInt());
        tbNota.setFechaEmision(date);
        tbNota.setFechaVencimiento(date);
        tbNota.setMontoPendiente(iigvmt.getMontoBruto());
        tbNota.setIgvUtilizado(iigvmt.getIGV().toString());
        tbNota.setIgvCalculado(iigvmt.getMontoIGV());
        tbNota.setTotalNota(iigvmt.getMontoTotal());
        tbNota.setTotalPagoUsuario(iigvmt.getMontoTotalPago());
        tbNota.setRedondeo(iigvmt.getRedondeo());
        tbNota.setIdUsuarioGeneracion(usuario.getIdUsuario());
        if(orc.getIdTipoSolicitanteConvenioT().equals(Parametro.IdTipoSolicitanteConvenio_REPRESENTANTE)) {
            TbCliente titularSuministro = this.beanBindingCatastroDAOLocal.getTbClienteTitularSuministro(s, tbSuministro.getNumInscripcion());
            if(titularSuministro == null) {
                throw new ExceptionComercial("TITULAR DE SUMINISTRO NO ENCONTRADO");
            }
            tbNota.setIdCliente(titularSuministro.getTbClientePK().getIdCliente());
            tbNota.setIdTipoDocumentoT(titularSuministro.getTbClientePK().getIdTipoDocumentoT());
            tbNota.setNombreCompletoCliente(Funciones.getNombreCompletoApellidosNombre(titularSuministro.getNombreCliente(), titularSuministro.getApellidoPaterno(), titularSuministro.getApellidoMaterno()));
        } else{
            tbNota.setIdCliente(solicitante.getIdCliente());
            tbNota.setIdTipoDocumentoT(solicitante.getIdTipoDocumentoT());
            tbNota.setNombreCompletoCliente(solicitante.getNombreCompleto());
        }
        tbNota.setNumSolicitud(Long.valueOf(0));
        tbNota.setNumInscripcion(orc.getNumInscripcion());
        tbNota.setIdTipoNota((short) Parametro.IdTipoNotaT_PAGO.getInt());
        tbNota.setIdProvincia(tbSuministro.getIdProvincia());
        tbNota.setIdDistrito(tbSuministro.getIdDistrito());
        tbNota.setDireccionCompleta(tbSuministro.getDireccionPredio());
        tbNota.setMensajeAviso("");
        tbNota.setMensajeBasico("");
        tbNota.setMensajeDirigido("");
        tbNota.setMensajeEspecial("");
        tbNota.setFlagResponsabilidadPago(Boolean.FALSE);
        return tbNota;
    }

    private TbNotaDetalleCargos getNotaDetalleCargosInicial(Session s, ObjetoRegistrarConvenio orc) {
        TbNotaDetalleCargos tbNotaDetalleCargos = new TbNotaDetalleCargos();
        tbNotaDetalleCargos.setMontoCargado(orc.getConvenioCuota().getCuotaInicial());
        tbNotaDetalleCargos.setNumCuota(0);// inicial, no tocar, es para diferenciar al momento de llenar la cta cte
        tbNotaDetalleCargos.setTotalCuotas(orc.getConvenioCuota().getCantidadCuotas());
        tbNotaDetalleCargos.setImponible(false);
        TbConceptos tbConceptos = new TbConceptos((long) Parametro.IdConcepto_CuotaConvenio.getInt());
        tbNotaDetalleCargos.setConceptoCargo("CONVENIO N°  CUOTA INICIAL");
        tbNotaDetalleCargos.setTbConceptos(tbConceptos);
        return tbNotaDetalleCargos;
    }

    private List<TbReciboFacturacion> getListaTbReciboFacturacion(Session s, ObjetoRegistrarConvenio orc) {
        List<TbReciboFacturacion> listaTbReciboFacturacions = new ArrayList<TbReciboFacturacion>(1);
        List<Long> listIdsRecFac = orc.getListIdsRecFac();
        Collections.sort(listIdsRecFac);
        for (Long idRecFac : listIdsRecFac) {
            TbReciboFacturacion tbReciboFacturacion = administrarReciboDAOLocal.buscarReciboFacturacion(s, idRecFac);
            listaTbReciboFacturacions.add(tbReciboFacturacion);
        }
        return listaTbReciboFacturacions;
    }

    private List<TbNota> getListaTbNota(Session s, ObjetoRegistrarConvenio orc) {
        List<TbNota> listaTbNotas = new ArrayList<TbNota>(1);
        List<Long> listIdsRecNota = orc.getListIdsRecNota();
        Collections.sort(listIdsRecNota);
        for (Long idRecNota : listIdsRecNota) {
            TbNota tbNota = tbNotaFacadeLocal.find(s, idRecNota);
            listaTbNotas.add(tbNota);
        }
        return listaTbNotas;
    }

    private List<TbReciboColateral> getListaTbColateral(Session s, ObjetoRegistrarConvenio orc) {
        List<TbReciboColateral> listaTbColaterales = new ArrayList<TbReciboColateral>(1);
        List<Long> listIdsRecCol = orc.getListIdsRecCol();
        Collections.sort(listIdsRecCol);
        for (Long idRecCol : listIdsRecCol) {
            TbReciboColateral tbReciboColateral = tbReciboColateralFacade.find(s, idRecCol);
            listaTbColaterales.add(tbReciboColateral);
        }
        return listaTbColaterales;
    }

    private List<TbNotaCobranza> getListaTbNotaCobranza(Session s, ObjetoRegistrarConvenio orc) {
        List<TbNotaCobranza> listaTbNotaCobranza = new ArrayList<TbNotaCobranza>(1);
        List<Long> listIdsRecNotaCobranza = orc.getListIdsRecNotaCobranza();
        Collections.sort(listIdsRecNotaCobranza);
        for (Long idRecNotaCobranza : listIdsRecNotaCobranza) {
            TbNotaCobranza tbNotaCobranza =
            	    s.createNamedQuery("TbNotaCobranza.findByIdCorrNcob", TbNotaCobranza.class)
            	    .setParameter("idCorrNcob", idRecNotaCobranza)
             		.getSingleResult();
            
            
            listaTbNotaCobranza.add(tbNotaCobranza);
        }
        return listaTbNotaCobranza;
    }

    private List<TbConvenioRecibos> getListaTbConvenioRecibos(List<TbReciboFacturacion> listaTbReciboFacturacions, List<TbNota> listaTbNotas, List<TbReciboColateral> listaTbReciboColaterals, List<TbNotaCobranza> listaTbNotaCobranza) {
        List<TbConvenioRecibos> listaTbConvenioReciboses = new ArrayList<TbConvenioRecibos>(1);
        verlog.info("facts " + listaTbReciboFacturacions.toString());
        verlog.info("notas " + listaTbNotas.toString());
        verlog.info("colaterales " + listaTbReciboColaterals.toString());
        for (TbReciboFacturacion tbReciboFacturacion : listaTbReciboFacturacions) {
            verlog.debug(tbReciboFacturacion.toString() + " " + tbReciboFacturacion.getIdEstadoReciboT());
            TbConvenioRecibos tbConvenioRecibos = new TbConvenioRecibos();
            tbConvenioRecibos.setFlagPendiente(Boolean.TRUE);
            // si convenio se saca del convenio
            if (Parametro.IdEstadoPagoRF_PAGO_PARCIAL_CONVENIO.compare(String.valueOf(tbReciboFacturacion.getIdEstadoReciboT()))) {
                Collection<TbConvenioRecibos> tbConvenioRecibosCollection = tbReciboFacturacion.getTbConvenioRecibosCollection();
                if (tbConvenioRecibosCollection != null && !tbConvenioRecibosCollection.isEmpty()) {
                    List<TbConvenioRecibos> listaConvenioReciboses = new ArrayList<TbConvenioRecibos>(tbConvenioRecibosCollection);
                    OrdenaListas.ordenarTbConvenioRecibos(listaConvenioReciboses, false);
                    TbConvenioRecibos tbConvenioRecibosPendiente = listaConvenioReciboses.get(0);
                    if (Parametro.IdEstadoConvenio_ANULADO.compare(String.valueOf(tbConvenioRecibosPendiente.getTbConvenio().getIdEstadoConvenioT()))) {
                        BigDecimal montoPendientePendiente = getMontoPendienteConvenioRecibosSinCuotaConvenio(tbConvenioRecibosPendiente);
                        tbConvenioRecibos.setMontoPendienteActual(montoPendientePendiente);
                        tbConvenioRecibos.setMontoPendienteOriginal(montoPendientePendiente);
                    }
                }
            } else {
                //el monto pendiente original es la sumatoria de todos los cargos sin la cuota de convenio
                BigDecimal montoPendienteOriginal = getMontoPendienteOriginalReciboFacturacionSinCuotaConvenio(tbReciboFacturacion.getTbReciboFacturacionCargosCollection());
                tbConvenioRecibos.setMontoPendienteActual(montoPendienteOriginal);
                tbConvenioRecibos.setMontoPendienteOriginal(montoPendienteOriginal);
            }
            tbConvenioRecibos.setTbReciboFacturacion(tbReciboFacturacion);
            tbConvenioRecibos.setTbReciboColateral(null);
            tbConvenioRecibos.setTbNota(null);
            listaTbConvenioReciboses.add(tbConvenioRecibos);
        }
        for (TbNota tbNota : listaTbNotas) {
            TbConvenioRecibos tbConvenioRecibos = new TbConvenioRecibos();
            tbConvenioRecibos.setFlagPendiente(Boolean.TRUE);
            // si convenio se saca del convenio
            if (Parametro.IdEstadoPagoN_PAGO_PARCIAL_CONVENIO.compare(String.valueOf(tbNota.getIdEstadoNotaT()))) {
                Collection<TbConvenioRecibos> tbConvenioRecibosCollection = tbNota.getTbConvenioRecibosCollection();
                if (tbConvenioRecibosCollection != null && !tbConvenioRecibosCollection.isEmpty()) {
                    List<TbConvenioRecibos> listaConvenioReciboses = new ArrayList<TbConvenioRecibos>(tbConvenioRecibosCollection);
                    OrdenaListas.ordenarTbConvenioRecibos(listaConvenioReciboses, false);
                    TbConvenioRecibos tbConvenioRecibosPendiente = listaConvenioReciboses.get(0);
                    if (Parametro.IdEstadoConvenio_ANULADO.compare(String.valueOf(tbConvenioRecibosPendiente.getTbConvenio().getIdEstadoConvenioT()))) {
                        BigDecimal montoPendientePendiente = getMontoPendienteConvenioRecibosSinCuotaConvenio(tbConvenioRecibosPendiente);
                        tbConvenioRecibos.setMontoPendienteActual(montoPendientePendiente);
                        tbConvenioRecibos.setMontoPendienteOriginal(montoPendientePendiente);
                    }
                }
            } else {
                //el monto pendiente original es la sumatoria de todos los cargos sin la cuota de convenio
                BigDecimal montoPendienteOriginal = getMontoPendienteOriginalNotaSinCuotaConvenio(tbNota.getTbNotaDetalleCargosCollection());
                tbConvenioRecibos.setMontoPendienteActual(montoPendienteOriginal);
                tbConvenioRecibos.setMontoPendienteOriginal(montoPendienteOriginal);
                tbConvenioRecibos.setFlagPendiente(montoPendienteOriginal.compareTo(BigDecimal.ZERO) != 0);
            }
            tbConvenioRecibos.setTbReciboFacturacion(null);
            tbConvenioRecibos.setTbReciboColateral(null);
            tbConvenioRecibos.setTbNota(tbNota);
            listaTbConvenioReciboses.add(tbConvenioRecibos);
        }
        for (TbReciboColateral tbReciboColateral : listaTbReciboColaterals) {
            verlog.debug(tbReciboColateral.toString() + " " + tbReciboColateral.getIdEstadoReciboT());
            TbConvenioRecibos tbConvenioRecibos = new TbConvenioRecibos();
            tbConvenioRecibos.setFlagPendiente(Boolean.TRUE);
            // si convenio se saca del convenio
            if (Parametro.IdEstadoPagoRF_PAGO_PARCIAL_CONVENIO.compare(String.valueOf(tbReciboColateral.getIdEstadoReciboT()))) {
                Collection<TbConvenioRecibos> tbConvenioRecibosCollection = tbReciboColateral.getTbConvenioRecibosCollection();
                if (tbConvenioRecibosCollection != null && !tbConvenioRecibosCollection.isEmpty()) {
                    List<TbConvenioRecibos> listaConvenioReciboses = new ArrayList<TbConvenioRecibos>(tbConvenioRecibosCollection);
                    OrdenaListas.ordenarTbConvenioRecibos(listaConvenioReciboses, false);
                    TbConvenioRecibos tbConvenioRecibosPendiente = listaConvenioReciboses.get(0);
                    if (Parametro.IdEstadoConvenio_ANULADO.compare(String.valueOf(tbConvenioRecibosPendiente.getTbConvenio().getIdEstadoConvenioT()))) {
                        BigDecimal montoPendientePendiente = tbConvenioRecibosPendiente.getMontoPendienteActual();
                        tbConvenioRecibos.setMontoPendienteActual(montoPendientePendiente);
                        tbConvenioRecibos.setMontoPendienteOriginal(montoPendientePendiente);
                    }
                }
            } else {
                tbConvenioRecibos.setMontoPendienteActual(tbReciboColateral.getTotalPendiente());
                tbConvenioRecibos.setMontoPendienteOriginal(tbReciboColateral.getTotalPendiente());
            }
            tbConvenioRecibos.setTbReciboFacturacion(null);
            tbConvenioRecibos.setTbReciboColateral(tbReciboColateral);
            tbConvenioRecibos.setTbNota(null);
            listaTbConvenioReciboses.add(tbConvenioRecibos);
        }
        for (TbNotaCobranza tbNotaCobranza : listaTbNotaCobranza) {
            verlog.debug(tbNotaCobranza.toString() + " " + tbNotaCobranza.getIdEstadoReciboT());
            TbConvenioRecibos tbConvenioRecibos = new TbConvenioRecibos();
            tbConvenioRecibos.setFlagPendiente(Boolean.TRUE);
            // si convenio se saca del convenio
            if (Parametro.IdEstadoNotaCobranza_PAGO_PARCIAL_CONVENIO.compare(String.valueOf(tbNotaCobranza.getIdEstadoReciboT()))) {
                Collection<TbConvenioRecibos> tbConvenioRecibosCollection = tbNotaCobranza.getTbConvenioRecibosCollection();
                if (tbConvenioRecibosCollection != null && !tbConvenioRecibosCollection.isEmpty()) {
                    List<TbConvenioRecibos> listaConvenioReciboses = new ArrayList<TbConvenioRecibos>(tbConvenioRecibosCollection);
                    OrdenaListas.ordenarTbConvenioRecibos(listaConvenioReciboses, false);
                    TbConvenioRecibos tbConvenioRecibosPendiente = listaConvenioReciboses.get(0);
                    if (Parametro.IdEstadoConvenio_ANULADO.compare(String.valueOf(tbConvenioRecibosPendiente.getTbConvenio().getIdEstadoConvenioT()))) {
                        BigDecimal montoPendientePendiente = tbConvenioRecibosPendiente.getMontoPendienteActual();
                        tbConvenioRecibos.setMontoPendienteActual(montoPendientePendiente);
                        tbConvenioRecibos.setMontoPendienteOriginal(montoPendientePendiente);
                    }
                }
            } else {
                tbConvenioRecibos.setMontoPendienteActual(tbNotaCobranza.getTotalPendiente());
                tbConvenioRecibos.setMontoPendienteOriginal(tbNotaCobranza.getTotalPendiente());
            }
            tbConvenioRecibos.setTbReciboFacturacion(null);
            tbConvenioRecibos.setTbReciboColateral(null);
            tbConvenioRecibos.setTbNota(null);
            tbConvenioRecibos.setTbNotaCobranza(tbNotaCobranza);
            listaTbConvenioReciboses.add(tbConvenioRecibos);
        }
        return listaTbConvenioReciboses;
    }
    
    //OBTIENE MONTO PENDIENTE ORIGINAL DEL RECIBO SUMANDO LOS CARGOS SIN LA CUOTA DE CONVENIO Y SIN LA CUOTA DE FRACCIONAMIENTO
    private BigDecimal getMontoPendienteConvenioRecibosSinCuotaConvenio(TbConvenioRecibos tbConvenioRecibosPendiente) {
        BigDecimal montoPendienteActual = tbConvenioRecibosPendiente.getMontoPendienteActual();
        Collection<TbConvenioRecibosCargos> listCargos = tbConvenioRecibosPendiente.getTbConvenioRecibosCargosCollection();
        for (TbConvenioRecibosCargos cargo : listCargos) {
            if (cargo.getIdConcepto() == Parametro.IdConcepto_CuotaConvenio.getLong() || cargo.getIdConcepto() == Parametro.IdConcepto_CuotaFraccionamientoDU.getLong()) {
                montoPendienteActual = montoPendienteActual.subtract(cargo.getMontoPendienteActual());
            }
        }
        return montoPendienteActual;
    }
    
    //OBTIENE MONTO PENDIENTE ORIGINAL DEL RECIBO SUMANDO LOS CARGOS SIN LA CUOTA DE CONVENIO Y SIN LA CUOTA DE FRACCIONAMIENTO
    private BigDecimal getMontoPendienteOriginalReciboFacturacionSinCuotaConvenio(Collection<TbReciboFacturacionCargos> listCargos) {
        BigDecimal montoPendienteOriginal = new BigDecimal(0);
        for (TbReciboFacturacionCargos cargo : listCargos) {
            if (!cargo.getTbConceptos().getIdConcepto().toString().equals(Parametro.IdConcepto_CuotaConvenio.getVal()) && !cargo.getTbConceptos().getIdConcepto().toString().equals(Parametro.IdConcepto_CuotaFraccionamientoDU.getVal())) {
                montoPendienteOriginal = montoPendienteOriginal.add(cargo.getMontoCargado());
            }
        }
        return montoPendienteOriginal;
    }

    //OBTIENE MONTO PENDIENTE ORIGINAL DE LA NOTA SUMANDO LOS CARGOS SIN LA CUOTA DE CONVENIO Y SIN LA CUOTA DE FRACCIONAMIENTO
    private BigDecimal getMontoPendienteOriginalNotaSinCuotaConvenio(Collection<TbNotaDetalleCargos> listCargos) {
        BigDecimal montoPendienteOriginal = new BigDecimal(0);
        for (TbNotaDetalleCargos cargo : listCargos) {
            if (!cargo.getTbConceptos().getIdConcepto().toString().equals(Parametro.IdConcepto_CuotaConvenio.getVal()) && !cargo.getTbConceptos().getIdConcepto().toString().equals(Parametro.IdConcepto_CuotaFraccionamientoDU.getVal())) {
//                montoPendienteOriginal = montoPendienteOriginal.add(cargo.getMontoCargado());
                montoPendienteOriginal = montoPendienteOriginal.add(cargo.getMontoNota());
            }
        }
        return montoPendienteOriginal;
    }

    //REVISAR RECIBOS CON NOTA Y CONVENIO ANULADO **********
    private Map<Object, List<TbConvenioRecibosCargos>> getMapListaConvenioRecibosCargosFacturacion(List<TbConvenioRecibos> listaConvenioReciboses) {
        HashMap<Object, List<TbConvenioRecibosCargos>> hm = new HashMap<Object, List<TbConvenioRecibosCargos>>(1);
        for (TbConvenioRecibos tbConvenioRecibos : listaConvenioReciboses) {
            TbReciboFacturacion tbReciboFacturacion = tbConvenioRecibos.getTbReciboFacturacion();
            TbNota tbNota = tbConvenioRecibos.getTbNota();
            TbReciboColateral tbReciboColateral = tbConvenioRecibos.getTbReciboColateral();
            TbNotaCobranza tbNotaCobranza = tbConvenioRecibos.getTbNotaCobranza();
            if (tbReciboFacturacion != null) {
                List<TbConvenioRecibosCargos> listaConvenioRecibosCargos = getListaConvenioRecibosCargos(tbReciboFacturacion);
                hm.put(tbReciboFacturacion, listaConvenioRecibosCargos);
            } else if (tbNota != null) {
                List<TbConvenioRecibosCargos> listaConvenioRecibosCargos = getListaConvenioRecibosCargos(tbNota);
                hm.put(tbNota, listaConvenioRecibosCargos);
            } else if (tbReciboColateral != null) {
                List<TbConvenioRecibosCargos> listaConvenioRecibosCargos = getListaConvenioRecibosCargos(tbReciboColateral);
                hm.put(tbReciboColateral, listaConvenioRecibosCargos);
            } else if (tbNotaCobranza != null) {
                List<TbConvenioRecibosCargos> listaConvenioRecibosCargos = getListaConvenioRecibosCargos(tbNotaCobranza);
                hm.put(tbNotaCobranza, listaConvenioRecibosCargos);
            }
        }
        return hm;
    }

    private List<TbConvenioRecibosCargos> getListaConvenioRecibosCargos(TbReciboFacturacion tbReciboFacturacion) {
        verlog.debug("\tREC FAC " + tbReciboFacturacion.getIdCorrRecfac());
        List<TbConvenioRecibosCargos> lista = new ArrayList<TbConvenioRecibosCargos>(1);
        if (Parametro.IdEstadoPagoRF_PAGO_PARCIAL_CONVENIO.compare(String.valueOf(tbReciboFacturacion.getIdEstadoReciboT()))) {
            verlog.debug("\t\tPAGO PARCIAL EN CONVENIO");
            Collection<TbConvenioRecibos> tbConvenioRecibosCollection = tbReciboFacturacion.getTbConvenioRecibosCollection();
            if (tbConvenioRecibosCollection != null && !tbConvenioRecibosCollection.isEmpty()) {
                List<TbConvenioRecibos> listaConvenioReciboses = new ArrayList<TbConvenioRecibos>(tbConvenioRecibosCollection);
                OrdenaListas.ordenarTbConvenioRecibos(listaConvenioReciboses, false);
                TbConvenioRecibos tbConvenioRecibosPendiente = listaConvenioReciboses.get(0);
                if (Parametro.IdEstadoConvenio_ANULADO.compare(String.valueOf(tbConvenioRecibosPendiente.getTbConvenio().getIdEstadoConvenioT()))) {
                        Collection<TbConvenioRecibosCargos> tbConvenioRecibosCargosCollection = tbConvenioRecibosPendiente.getTbConvenioRecibosCargosCollection();
                        for (TbConvenioRecibosCargos tbConvenioRecibosCargosPendiente : tbConvenioRecibosCargosCollection) {
                            if (tbConvenioRecibosCargosPendiente.getFlagPendiente() && !Parametro.IdConcepto_CuotaConvenio.compare(String.valueOf(tbConvenioRecibosCargosPendiente.getIdConcepto())) && !Parametro.IdConcepto_CuotaFraccionamientoDU.compare(String.valueOf(tbConvenioRecibosCargosPendiente.getIdConcepto()))) {
                                TbConvenioRecibosCargos tbConvenioRecibosCargos = new TbConvenioRecibosCargos();
                                tbConvenioRecibosCargos.setTbConvenioRecibos(tbConvenioRecibosPendiente);
                                tbConvenioRecibosCargos.setIdConcepto(tbConvenioRecibosCargosPendiente.getIdConcepto());
                                tbConvenioRecibosCargos.setConceptoCargo(tbConvenioRecibosCargosPendiente.getConceptoCargo());
                                tbConvenioRecibosCargos.setFlagPendiente(tbConvenioRecibosCargosPendiente.getMontoPendienteActual().compareTo(BigDecimal.ZERO) != 0);
                                tbConvenioRecibosCargos.setMontoPendienteActual(tbConvenioRecibosCargosPendiente.getMontoPendienteActual());
                                tbConvenioRecibosCargos.setMontoPendienteOriginal(tbConvenioRecibosCargosPendiente.getMontoPendienteActual());
                                tbConvenioRecibosCargos.setNumServicio(tbConvenioRecibosCargosPendiente.getNumServicio());
                                if(tbConvenioRecibosCargosPendiente.getIdConcepto() == Parametro.IdConcepto_CuotaFraccionamientoDU.getLong()) {
                                    tbConvenioRecibosCargos.setIdConvenio(tbConvenioRecibosCargosPendiente.getIdConvenio());
                                    tbConvenioRecibosCargos.setNumCuota(tbConvenioRecibosCargosPendiente.getNumCuota());
                                }
                                lista.add(tbConvenioRecibosCargos);
                            }
                        }
                    }
                }                
        } else {
            verlog.debug("\t\tRECIBO PENDIENTE");
            Collection<TbReciboFacturacionCargos> tbReciboFacturacionCargosCollection = tbReciboFacturacion.getTbReciboFacturacionCargosCollection();
            for (TbReciboFacturacionCargos tbReciboFacturacionCargos : tbReciboFacturacionCargosCollection) {
                if (!Parametro.IdConcepto_CuotaConvenio.compare(String.valueOf(tbReciboFacturacionCargos.getTbConceptos().getIdConcepto())) && !Parametro.IdConcepto_CuotaFraccionamientoDU.compare(String.valueOf(tbReciboFacturacionCargos.getTbConceptos().getIdConcepto()))) {
                    TbConvenioRecibosCargos tbConvenioRecibosCargos = new TbConvenioRecibosCargos();
                    tbConvenioRecibosCargos.setIdConcepto(tbReciboFacturacionCargos.getTbConceptos().getIdConcepto());
                    tbConvenioRecibosCargos.setConceptoCargo(tbReciboFacturacionCargos.getConceptoCargo());
                    tbConvenioRecibosCargos.setFlagPendiente(tbReciboFacturacionCargos.getMontoCargado().compareTo(BigDecimal.ZERO) != 0);
                    tbConvenioRecibosCargos.setMontoPendienteActual(tbReciboFacturacionCargos.getMontoCargado());
                    tbConvenioRecibosCargos.setMontoPendienteOriginal(tbReciboFacturacionCargos.getMontoCargado());
                    if(tbReciboFacturacionCargos.getTbConceptos().getIdConcepto() == Parametro.IdConcepto_CuotaFraccionamientoDU.getLong()) {
                        tbConvenioRecibosCargos.setIdConvenio(tbReciboFacturacionCargos.getIdCorrConvenios());
                        tbConvenioRecibosCargos.setNumCuota(tbReciboFacturacionCargos.getNumCuota());
                    }
                    lista.add(tbConvenioRecibosCargos);
                }
            }
        }

        /*for (TbConvenioRecibosCargos tbConvenioRecibosCargos : lista) {
         verlog.debug("\t\tREC FAC CARG " + tbConvenioRecibosCargos.getConceptoCargo() + "\t" + tbConvenioRecibosCargos.getMontoPendienteActual());
         }*/
        return lista;
    }

    private List<TbConvenioRecibosCargos> getListaConvenioRecibosCargos(TbReciboColateral tbReciboColateral) {
        verlog.debug("\tREC COL " + tbReciboColateral.getIdCorrReccol());
        List<TbConvenioRecibosCargos> lista = new ArrayList<TbConvenioRecibosCargos>(1);
        if (Parametro.IdEstadoPagoRF_PAGO_PARCIAL_CONVENIO.compare(String.valueOf(tbReciboColateral.getIdEstadoReciboT()))) {
            verlog.debug("\t\tPAGO PARCIAL EN CONVENIO");
            Collection<TbConvenioRecibos> tbConvenioRecibosCollection = tbReciboColateral.getTbConvenioRecibosCollection();
            if (tbConvenioRecibosCollection != null && !tbConvenioRecibosCollection.isEmpty()) {
                List<TbConvenioRecibos> listaConvenioReciboses = new ArrayList<TbConvenioRecibos>(tbConvenioRecibosCollection);
                OrdenaListas.ordenarTbConvenioRecibos(listaConvenioReciboses, false);
                TbConvenioRecibos tbConvenioRecibosPendiente = listaConvenioReciboses.get(0);
                if (Parametro.IdEstadoConvenio_ANULADO.compare(String.valueOf(tbConvenioRecibosPendiente.getTbConvenio().getIdEstadoConvenioT()))) {
                    Collection<TbConvenioRecibosCargos> tbConvenioRecibosCargosCollection = tbConvenioRecibosPendiente.getTbConvenioRecibosCargosCollection();
                    List<TbConvenioRecibosCargos> listaRecibosCargoses = new ArrayList<TbConvenioRecibosCargos>(tbConvenioRecibosCargosCollection);
                    for (TbConvenioRecibosCargos tbConvenioRecibosCargosPendiente : listaRecibosCargoses) {
                        if (tbConvenioRecibosCargosPendiente.getFlagPendiente()) {
                            TbConvenioRecibosCargos tbConvenioRecibosCargos = new TbConvenioRecibosCargos();
                            tbConvenioRecibosCargos.setTbConvenioRecibos(tbConvenioRecibosPendiente);
                            tbConvenioRecibosCargos.setIdConcepto(tbConvenioRecibosCargosPendiente.getIdConcepto());
                            tbConvenioRecibosCargos.setConceptoCargo(tbConvenioRecibosCargosPendiente.getConceptoCargo());
                            tbConvenioRecibosCargos.setFlagPendiente(tbConvenioRecibosCargosPendiente.getMontoPendienteActual().compareTo(BigDecimal.ZERO) != 0);
                            tbConvenioRecibosCargos.setMontoPendienteActual(tbConvenioRecibosCargosPendiente.getMontoPendienteActual());
                            tbConvenioRecibosCargos.setMontoPendienteOriginal(tbConvenioRecibosCargosPendiente.getMontoPendienteActual());
                            tbConvenioRecibosCargos.setNumServicio(tbConvenioRecibosCargosPendiente.getNumServicio());
                            lista.add(tbConvenioRecibosCargos);
                        }
                    }
                }
            }
        } else {
            verlog.debug("\t\tRECIBO PENDIENTE");
            TbSolicitudServicio tbSolicitudServicio = tbReciboColateral.getTbSolicitudServicio();
            if (tbSolicitudServicio != null) {
                Collection<TbSolicitudServiciosSolicitados> tbSolicitudServiciosSolicitadoses = tbSolicitudServicio.getTbSolicitudServiciosSolicitadosCollection();
                for (TbSolicitudServiciosSolicitados servicioSolicitado : tbSolicitudServiciosSolicitadoses) {
                    if (!Parametro.IdConcepto_CuotaConvenio.compare(String.valueOf(servicioSolicitado.getTbServicio().getTbConceptos().getIdConcepto()))
                            && servicioSolicitado.getPrecio().compareTo(BigDecimal.ZERO) != 0) {
                        TbConvenioRecibosCargos tbConvenioRecibosCargos = new TbConvenioRecibosCargos();
                        //                tbConvenioRecibosCargos.setTbConvenioRecibos();
                        TbConceptos tbConcepto = servicioSolicitado.getTbServicio().getTbConceptos();
                        tbConvenioRecibosCargos.setIdConcepto(tbConcepto.getIdConcepto());
                        tbConvenioRecibosCargos.setConceptoCargo(servicioSolicitado.getTbServicio().getDescripcion());
                        tbConvenioRecibosCargos.setFlagPendiente(true);
                        tbConvenioRecibosCargos.setMontoPendienteActual(servicioSolicitado.getPrecio());
                        tbConvenioRecibosCargos.setMontoPendienteOriginal(servicioSolicitado.getPrecio());
                        tbConvenioRecibosCargos.setNumServicio(Long.valueOf(servicioSolicitado.getTbServicio().getNumServicio()));
                        lista.add(tbConvenioRecibosCargos);
                    }
                }
                //incluyendo IGV
                TbConvenioRecibosCargos cargoIGV = new TbConvenioRecibosCargos();
                cargoIGV.setIdConcepto(Parametro.IdConcepto_IGV.getInt());
                cargoIGV.setConceptoCargo(Parametro.IdConcepto_IGV.getDescripcion());
                cargoIGV.setFlagPendiente(tbReciboColateral.getIgvCalculado().compareTo(BigDecimal.ZERO) != 0);
                cargoIGV.setMontoPendienteActual(tbReciboColateral.getIgvCalculado());
                cargoIGV.setMontoPendienteOriginal(tbReciboColateral.getIgvCalculado());
                lista.add(cargoIGV);
                //incluyendo redondeo
                TbConvenioRecibosCargos cargoRedondeo = new TbConvenioRecibosCargos();
                cargoRedondeo.setIdConcepto(Parametro.IdConcepto_REDONDEO.getInt());
                cargoRedondeo.setConceptoCargo(Parametro.IdConcepto_REDONDEO.getDescripcion());
                cargoRedondeo.setFlagPendiente(tbReciboColateral.getRedondeo().compareTo(BigDecimal.ZERO) != 0);
                cargoRedondeo.setMontoPendienteActual(tbReciboColateral.getRedondeo());
                cargoRedondeo.setMontoPendienteOriginal(tbReciboColateral.getRedondeo());
                lista.add(cargoRedondeo);
            } else {
                verlog.debug("EL REC COL " + tbReciboColateral.getIdCorrReccol() + " NO TIENE SOLICITUD ASOCIADA");
            }
        }

        for (TbConvenioRecibosCargos tbConvenioRecibosCargos : lista) {
            verlog.debug("\t\tREC COL CARG " + tbConvenioRecibosCargos.getConceptoCargo() + "\t" + tbConvenioRecibosCargos.getMontoPendienteActual());
        }

        return lista;
    }

    private List<TbConvenioRecibosCargos> getListaConvenioRecibosCargos(TbNotaCobranza tbNotaCobranza) {
        verlog.debug("\tNOTA COBRANZA IDCORR " + tbNotaCobranza.getIdCorrNcob());
        List<TbConvenioRecibosCargos> lista = new ArrayList<TbConvenioRecibosCargos>(1);
        if (Parametro.IdEstadoNotaCobranza_PAGO_PARCIAL_CONVENIO.compare(String.valueOf(tbNotaCobranza.getIdEstadoReciboT()))) {
            verlog.debug("\t\tPAGO PARCIAL EN CONVENIO");
            Collection<TbConvenioRecibos> tbConvenioRecibosCollection = tbNotaCobranza.getTbConvenioRecibosCollection();
            if (tbConvenioRecibosCollection != null && !tbConvenioRecibosCollection.isEmpty()) {
                List<TbConvenioRecibos> listaConvenioReciboses = new ArrayList<TbConvenioRecibos>(tbConvenioRecibosCollection);
                OrdenaListas.ordenarTbConvenioRecibos(listaConvenioReciboses, false);
                TbConvenioRecibos tbConvenioRecibosPendiente = listaConvenioReciboses.get(0);
                if (Parametro.IdEstadoConvenio_ANULADO.compare(String.valueOf(tbConvenioRecibosPendiente.getTbConvenio().getIdEstadoConvenioT()))) {
                    Collection<TbConvenioRecibosCargos> tbConvenioRecibosCargosCollection = tbConvenioRecibosPendiente.getTbConvenioRecibosCargosCollection();
                    List<TbConvenioRecibosCargos> listaRecibosCargoses = new ArrayList<TbConvenioRecibosCargos>(tbConvenioRecibosCargosCollection);
                    for (TbConvenioRecibosCargos tbConvenioRecibosCargosPendiente : listaRecibosCargoses) {
                        if (tbConvenioRecibosCargosPendiente.getFlagPendiente()) {
                            TbConvenioRecibosCargos tbConvenioRecibosCargos = new TbConvenioRecibosCargos();
                            tbConvenioRecibosCargos.setTbConvenioRecibos(tbConvenioRecibosPendiente);
                            tbConvenioRecibosCargos.setIdConcepto(tbConvenioRecibosCargosPendiente.getIdConcepto());
                            tbConvenioRecibosCargos.setConceptoCargo(tbConvenioRecibosCargosPendiente.getConceptoCargo());
                            tbConvenioRecibosCargos.setFlagPendiente(tbConvenioRecibosCargosPendiente.getMontoPendienteActual().compareTo(BigDecimal.ZERO) != 0);
                            tbConvenioRecibosCargos.setMontoPendienteActual(tbConvenioRecibosCargosPendiente.getMontoPendienteActual());
                            tbConvenioRecibosCargos.setMontoPendienteOriginal(tbConvenioRecibosCargosPendiente.getMontoPendienteActual());
                            tbConvenioRecibosCargos.setNumServicio(tbConvenioRecibosCargosPendiente.getNumServicio());
                            lista.add(tbConvenioRecibosCargos);
                        }
                    }
                }
            }
        } else {
            verlog.debug("\t\tNOTA COBRANZA PENDIENTE");
            TbConvenioRecibosCargos tbConvenioRecibosCargos = new TbConvenioRecibosCargos();
            tbConvenioRecibosCargos.setIdConcepto(tbNotaCobranza.getIdConcepto());
            tbConvenioRecibosCargos.setConceptoCargo(tbNotaCobranza.getDescripcionConcepto());
            tbConvenioRecibosCargos.setFlagPendiente(tbNotaCobranza.getTotalPendiente().compareTo(BigDecimal.ZERO) != 0);
            tbConvenioRecibosCargos.setMontoPendienteActual(tbNotaCobranza.getTotalPendiente());
            tbConvenioRecibosCargos.setMontoPendienteOriginal(tbNotaCobranza.getTotalPendiente());
            lista.add(tbConvenioRecibosCargos);
        }

        for (TbConvenioRecibosCargos tbConvenioRecibosCargos : lista) {
            verlog.debug("\t\tNOTA COBRANZA CARG " + tbConvenioRecibosCargos.getConceptoCargo() + "\t" + tbConvenioRecibosCargos.getMontoPendienteActual());
        }

        return lista;
    }

    private List<TbConvenioRecibosCargos> getListaConvenioRecibosCargos(TbNota tbNota) {
        verlog.debug("\tNOTA " + tbNota.getIdCorrTbNota());
        List<TbConvenioRecibosCargos> lista = new ArrayList<TbConvenioRecibosCargos>(1);
        if (Parametro.IdEstadoPagoN_PAGO_PARCIAL_CONVENIO.compare(String.valueOf(tbNota.getIdEstadoNotaT()))) {
            verlog.debug("\t\tPAGO PARCIAL EN CONVENIO");
            Collection<TbConvenioRecibos> tbConvenioRecibosCollection = tbNota.getTbConvenioRecibosCollection();
            if (tbConvenioRecibosCollection != null && !tbConvenioRecibosCollection.isEmpty()) {
                List<TbConvenioRecibos> listaConvenioReciboses = new ArrayList<TbConvenioRecibos>(tbConvenioRecibosCollection);
                OrdenaListas.ordenarTbConvenioRecibos(listaConvenioReciboses, false);
                TbConvenioRecibos tbConvenioRecibosPendiente = listaConvenioReciboses.get(0);
                if (Parametro.IdEstadoConvenio_ANULADO.compare(String.valueOf(tbConvenioRecibosPendiente.getTbConvenio().getIdEstadoConvenioT()))) {
                    Collection<TbConvenioRecibosCargos> tbConvenioRecibosCargosCollection = tbConvenioRecibosPendiente.getTbConvenioRecibosCargosCollection();
                    List<TbConvenioRecibosCargos> listaRecibosCargoses = new ArrayList<TbConvenioRecibosCargos>(tbConvenioRecibosCargosCollection);
                    for (TbConvenioRecibosCargos tbConvenioRecibosCargosPendiente : listaRecibosCargoses) {
                        if (tbConvenioRecibosCargosPendiente.getFlagPendiente() && !Parametro.IdConcepto_CuotaConvenio.compare(String.valueOf(tbConvenioRecibosCargosPendiente.getIdConcepto())) && !Parametro.IdConcepto_CuotaFraccionamientoDU.compare(String.valueOf(tbConvenioRecibosCargosPendiente.getIdConcepto()))) {
                            TbConvenioRecibosCargos tbConvenioRecibosCargos = new TbConvenioRecibosCargos();
                            tbConvenioRecibosCargos.setIdConcepto(tbConvenioRecibosCargosPendiente.getIdConcepto());
                            tbConvenioRecibosCargos.setConceptoCargo(tbConvenioRecibosCargosPendiente.getConceptoCargo());
                            tbConvenioRecibosCargos.setFlagPendiente(tbConvenioRecibosCargosPendiente.getMontoPendienteActual().compareTo(BigDecimal.ZERO) != 0);
                            tbConvenioRecibosCargos.setMontoPendienteActual(tbConvenioRecibosCargosPendiente.getMontoPendienteActual());
                            tbConvenioRecibosCargos.setMontoPendienteOriginal(tbConvenioRecibosCargosPendiente.getMontoPendienteActual());
                            tbConvenioRecibosCargos.setNumServicio(tbConvenioRecibosCargosPendiente.getNumServicio());
                            lista.add(tbConvenioRecibosCargos);
                        }
                    }
                }
            }
        } else {
            verlog.debug("\t\tRECIBO PENDIENTE");
            Collection<TbNotaDetalleCargos> tbNotaDetalleCargosCollection = tbNota.getTbNotaDetalleCargosCollection();
            for (TbNotaDetalleCargos tbNotaDetalleCargos : tbNotaDetalleCargosCollection) {
                if (!Parametro.IdConcepto_CuotaConvenio.compare(String.valueOf(tbNotaDetalleCargos.getTbConceptos().getIdConcepto())) && !Parametro.IdConcepto_CuotaFraccionamientoDU.compare(String.valueOf(tbNotaDetalleCargos.getTbConceptos().getIdConcepto()))) {
                    TbConvenioRecibosCargos tbConvenioRecibosCargos = new TbConvenioRecibosCargos();
                    tbConvenioRecibosCargos.setIdConcepto(tbNotaDetalleCargos.getTbConceptos().getIdConcepto());
                    tbConvenioRecibosCargos.setConceptoCargo(tbNotaDetalleCargos.getConceptoCargo());
                    tbConvenioRecibosCargos.setFlagPendiente(tbNotaDetalleCargos.getMontoNota().compareTo(BigDecimal.ZERO) != 0);
                    tbConvenioRecibosCargos.setMontoPendienteActual(tbNotaDetalleCargos.getMontoNota());
                    tbConvenioRecibosCargos.setMontoPendienteOriginal(tbNotaDetalleCargos.getMontoNota());
                    lista.add(tbConvenioRecibosCargos);
                }
            }
        }

//        for (TbConvenioRecibosCargos tbConvenioRecibosCargos : lista) {
//            verlog.debug("\t\tNOTA CARG  " + tbConvenioRecibosCargos.getConceptoCargo() + "\t" + tbConvenioRecibosCargos.getMontoPendienteActual());
//        }
        return lista;
    }

    @Override
    public TbConvenio registrarConvenio(ObjetoRegistrarConvenio orc) throws Exception {
        Parametro tipoConvenio = Parametro.getTipoConvenio(String.valueOf(orc.getIdTipoConvenioT().getInt()));
        TbConvenio tbConvenio = null;
        switch (tipoConvenio) {
            case IdTipoConvenio_POR_DEUDA:
                tbConvenio = refinanciarConvenio(orc);
                break;
            case IdTipoConvenio_POR_CONEXION_AGUA:
            case IdTipoConvenio_POR_CONEXION_DESAGUE:
            case IdTipoConvenio_POR_CONEXION_AGUA_DESAGUE:
            case IdTipoConvenio_POR_ENCARGATURA:
            default:
                throw new RuntimeException("LOGICA PARA CONVENIO " + tipoConvenio.getDescripcion() + " NO DEFINIDO");
        }
        return tbConvenio;
    }

    private TbConvenio refinanciarConvenio(ObjetoRegistrarConvenio orc) throws Exception {
        Session s = null;
        TbSuministro tbSuministro;
        Transaction tx = null;
        List<TbConvenio> listConvAnular;
        TbUsuario usuario;
        TbConvenio tbConvenio = null;
        try {
            s = Sesion.getSesionComercial();
            tx = s.beginTransaction();
            tx.begin();
            tbSuministro = administrarSuministroDAOLocal.buscarSuministro_L(s, orc.getNumInscripcion());
            usuario = servicioUsuario.getUsuario();
            verificarSuministroPuedeRefinanciar(s, tbSuministro);
            Parametro param = Parametro.getCategoria(String.valueOf(tbSuministro.getIdCorrCategoria()));
            boolean paraCalculoInteresMoratorio = Boolean.FALSE;
            if(param == null) {
                throw new ExceptionComercial("SUMINISTRO NO TIENE CATEGORÍA DEFINIDA");
            }
            switch (param) {
                case IdCategoria_DOMESTICA_I:
                case IdCategoria_DOMESTICA_II:
                case IdCategoria_SOCIAL:
                case IdCategoria_COMERCIAL:
                    if(!tbSuministro.getFlagEsInstitucionEducativa()) {
                        this.interesMorarotioSuministroParaRefinanciar(orc, s);
                        paraCalculoInteresMoratorio = Boolean.TRUE;
                    }
                    break;
            }
            listConvAnular = getListConveniosAnularRefinanciamiento(s, orc);
            anularConveniosParaRefinanciar(s, listConvAnular, tbSuministro, usuario);
            tbConvenio = registrarConvenioRefinanciar(s, orc, tbSuministro, listConvAnular, usuario);
            if(paraCalculoInteresMoratorio) {
                this.actualizEstadoCargosPorInteresMoraPendientesDeSuministro(s, tbSuministro.getNumInscripcion(), tbConvenio.getIdCorrConvenios(), Parametro.IdEstadoCargoSuministro_EN_MORA_INCLUIDA.getVal());
            }
            tx.commit();
        } catch (Exception e) {
            if (tx != null) {
                tx.rollback();
            }
            e.printStackTrace();
            throw e;
        } finally {
            Sesion.cerrarSession(s);
        }
        return tbConvenio;
    }

    private void anularConveniosParaRefinanciar(Session s, List<TbConvenio> listConvenios, TbSuministro tbSuministro, TbUsuario usuario) throws Exception {
        for (TbConvenio tbConvenio: listConvenios) {            
            anularConvenioIndividualParaRefinanciar(s, tbConvenio, tbSuministro, usuario);
        }
    }
    
    private List<TbConvenio> getListConveniosAnularRefinanciamiento(Session s, ObjetoRegistrarConvenio orc) {
        List<Long> listConvenios = orc.getListConvenios();
        List<TbConvenio> listaConvenios = new ArrayList<TbConvenio>();
        for (Long idCorrConvenio : listConvenios) {
            TbConvenio tbConvenio = tbConvenioFacadeLocal.find(s, idCorrConvenio);
            listaConvenios.add(tbConvenio);
        }
        return listaConvenios;
    }

    @Override
    public TbConvenio buscarConvenio(Long id_corr_convenio) throws RuntimeException {
        Session s = null;
        TbConvenio convenio = null;
        try {
            s = Sesion.getSesionComercial();
            convenio = (TbConvenio) s.get(TbConvenio.class, id_corr_convenio);

        } catch (Exception e) {
        } finally {
            Sesion.cerrarSession(s);
        }
        return convenio;
    }

    private void asignarEstadosRecibosEnConvenio(List<TbReciboFacturacion> listaTbReciboFacturacion, List<TbNota> listaTbNota, List<TbReciboColateral> listTbReciboColateral, List<TbNotaCobranza> listaTbNotaCobranza) {
        for (TbReciboFacturacion rf : listaTbReciboFacturacion) {
            if (rf.getIdEstadoReciboT() != Short.parseShort(Parametro.IdEstadoPagoRF_PAGO_PARCIAL_CONVENIO.getVal())) {
                rf.setIdEstadoReciboT(Short.valueOf(Parametro.IdEstadoPagoRF_PENDIENTE_CONVENIO.getVal()));
            }
            rf.setFlagEnConvenio(Boolean.TRUE);
        }
        for (TbNota nota : listaTbNota) {
            if (nota.getIdEstadoNotaT() != Short.parseShort(Parametro.IdEstadoPagoN_PAGO_PARCIAL_CONVENIO.getVal())) {
                BigDecimal totalDetallesNota = getMontoPendienteOriginalNotaSinCuotaConvenio(nota.getTbNotaDetalleCargosCollection());
                nota.setIdEstadoNotaT(totalDetallesNota.compareTo(BigDecimal.ZERO) == 0 ? Short.valueOf(Parametro.IdEstadoPagoN_PAGO_TOTAL_CONVENIO.getVal())
                        : Short.valueOf(Parametro.IdEstadoPagoN_PENDIENTE_CONVENIO.getVal()));
            }
            nota.setFlagEnConvenio(Boolean.TRUE);
        }
        for (TbReciboColateral rc : listTbReciboColateral) {
            if (rc.getIdEstadoReciboT() != Long.parseLong(Parametro.IdEstadoPagoRC_PAGO_PARCIAL_CONVENIO.getVal())) {
                rc.setIdEstadoReciboT(Long.parseLong(Parametro.IdEstadoPagoRC_PENDIENTE_CONVENIO.getVal()));
            }
            rc.setFlagEnConvenio(Boolean.TRUE);
        }
        for (TbNotaCobranza tbNotaCobranza : listaTbNotaCobranza) {
            if (tbNotaCobranza.getIdEstadoReciboT() != Short.parseShort(Parametro.IdEstadoNotaCobranza_PAGO_PARCIAL_CONVENIO.getVal())) {
                tbNotaCobranza.setIdEstadoReciboT(Short.valueOf(Parametro.IdEstadoNotaCobranza_PENDIENTE_CONVENIO.getVal()));
            }
            tbNotaCobranza.setFlagEnConvenio(Boolean.TRUE);
        }
    }

    private TbConvenio registrarConvenio_POR_DEUDA(ObjetoRegistrarConvenio orc) throws Exception {
        Session s = null;
        TbConvenio tbConvenio = null;
        TbUsuario usuario;
        try {
            s = Sesion.getSesionComercial();
            TbSuministro tbSuministro = administrarSuministroDAOLocal.buscarSuministro(s, orc.getNumInscripcion());
            TbConveniosSuministro tbConveniosSuministro = getTbConveniosSuministro(orc);
            TbConvenioSolicitante tbConvenioSolicitante = getTbConvenioSolicitante(orc);
            usuario = servicioUsuario.getUsuario();
            TbNota tbNota = getTbNota_Convenio_POR_DEUDA(s, orc, tbSuministro, usuario);
            TbNotaDetalleCargos tbNotaDetalleCargosInicial = getNotaDetalleCargosInicial(s, orc);
            List<TbReciboFacturacion> listaTbReciboFacturacion = getListaTbReciboFacturacion(s, orc);
            List<TbNota> listaTbNota = getListaTbNota(s, orc);
            List<TbReciboColateral> listaTbReciboColateral = getListaTbColateral(s, orc);
            List<TbNotaCobranza> listaTbNotaCobranza = getListaTbNotaCobranza(s, orc);
            List<TbConvenioRecibos> listaTbConvenioRecibos = getListaTbConvenioRecibos(listaTbReciboFacturacion, listaTbNota, listaTbReciboColateral, listaTbNotaCobranza);
            Map<Object, List<TbConvenioRecibosCargos>> mapListaConvenioRecibosCargosFacturacion = getMapListaConvenioRecibosCargosFacturacion(listaTbConvenioRecibos);
            asignarEstadosRecibosEnConvenio(listaTbReciboFacturacion, listaTbNota, listaTbReciboColateral, listaTbNotaCobranza);
            tbConvenio = getTbConvenio_POR_DEUDA(orc, tbConveniosSuministro, listaTbConvenioRecibos, tbSuministro, usuario);//se agrego tbsuministro
            List<TbConvenioCuotas> listConvenioCuotases = generarListaConvenioCuotas(orc.getConvenioCuota(), orc.getMontoInteresMoratorioCalculadoSuministro(), orc.getMontoInteresMoratorioIncluidoSuministro(), tbSuministro.getFlagEsInstitucionEducativa());
            TbConvenioDeclaracionJurada01 tbConvenioDeclaracionJurada01 = getTbConvenioDeclaracionJurada01(orc, tbConvenio, tbSuministro);
            TbConvenioDeclaracionJurada02 tbConvenioDeclaracionJurada02 = getTbConvenioDeclaracionJurada02(orc, tbConvenio, tbSuministro, listConvenioCuotases);
            TbCuentaCorrienteDetalle cuentaCorrienteDetalle = getCuentaCorrienteDetalle_POR_DEUDA(s, tbConvenio);
            TbConvenioDeudaParametrosAutorizados tcdpa = consultaMACDAOLocal.
                    buscarConvenioDeudaParametrosAutorizadosXSuministro(s, orc.getNumInscripcion());

            TO_SuministroCorte toSuministroCorte = bussinessSuministroLocal.obtenerTOSuministroCorte(s, tbSuministro);
            if (toSuministroCorte.getNumInscripcion() > 0L && toSuministroCorte.isProgramadoACorte() && !toSuministroCorte.isCorteEjecutado()) {
                verlog.debug("AQUÍ!!! NOTIFICAR CANCELAR CORTE FÍSICO");
            }
            convenioDaoLocal.registrarConvenio(s, tbConvenio, tbConvenioSolicitante, listConvenioCuotases, tbNota, tbNotaDetalleCargosInicial, listaTbReciboFacturacion, listaTbNota, listaTbReciboColateral, mapListaConvenioRecibosCargosFacturacion, tbConvenioDeclaracionJurada01, tbConvenioDeclaracionJurada02, cuentaCorrienteDetalle, tcdpa, listaTbNotaCobranza);
            orc.setIdCorrTbNotaGenerada(tbNota.getIdCorrTbNota());
        } finally {
            Sesion.cerrarSession(s);
        }
        return tbConvenio;
    }

    private TbConvenio registrarConvenioRefinanciar(Session s, ObjetoRegistrarConvenio orc, TbSuministro tbSuministro, List<TbConvenio> listConvAnular, TbUsuario usuario) throws Exception{
        TbConvenio tbConvenio;
        TbConvenioSolicitante tbConvenioSolicitante = getTbConvenioSolicitante(orc);
        TbConveniosSuministro tbConveniosSuministro = getTbConveniosSuministro(orc);
        TbNota tbNota = getTbNota_Convenio_POR_DEUDA(s, orc, tbSuministro, usuario);
        TbNotaDetalleCargos tbNotaDetalleCargosInicial = getNotaDetalleCargosInicial(s, orc);
        List<TbReciboFacturacion> listaTbReciboFacturacion = getListaTbReciboFacturacion(s, orc);
        List<TbNota> listaTbNota = getListaTbNota(s, orc);
        List<TbReciboColateral> listaTbReciboColateral = getListaTbColateral(s, orc);
        List<TbNotaCobranza> listaTbNotaCobranza = getListaTbNotaCobranza(s, orc);
        List<TbConvenioRecibos> listRecibosConvAnulado = getRecibosDeConveniosAnulados(s, orc.getListConvenios());
        List<TbConvenioRecibos> listaTbConvenioRecibos = getListaTbConvenioRecibos(listaTbReciboFacturacion, listaTbNota, listaTbReciboColateral, listaTbNotaCobranza);
        Map<Object, List<TbConvenioRecibosCargos>> mapListaConvenioRecibosCargosFacturacion = getMapListaConvenioRecibosCargosFacturacion(listaTbConvenioRecibos);
        agregarRecibosYCargosDeConvenioAnuladoARefinanciar(listaTbConvenioRecibos, listRecibosConvAnulado, mapListaConvenioRecibosCargosFacturacion);
        tbConvenio = getTbConvenio_POR_DEUDA(orc, tbConveniosSuministro, listaTbConvenioRecibos, tbSuministro, usuario);
        List<TbConvenioCuotas> listConvenioCuotases = generarListaConvenioCuotas(orc.getConvenioCuota(), orc.getMontoInteresMoratorioCalculadoSuministro(), orc.getMontoInteresMoratorioIncluidoSuministro(), tbSuministro.getFlagEsInstitucionEducativa());
        verificarMontosConvenioRefinanciar(s, tbSuministro, listaTbConvenioRecibos, listConvenioCuotases, listConvAnular);
        asignarEstadosRecibosEnConvenio(listaTbReciboFacturacion, listaTbNota, listaTbReciboColateral, listaTbNotaCobranza);
        TbConvenioDeclaracionJurada01 tbConvenioDeclaracionJurada01 = getTbConvenioDeclaracionJurada01(orc, tbConvenio, tbSuministro);
        TbConvenioDeclaracionJurada02 tbConvenioDeclaracionJurada02 = null/*getTbConvenioDeclaracionJurada02(orc, tbConvenio, tbSuministro, listConvenioCuotases)*/;
        TbCuentaCorrienteDetalle cuentaCorrienteDetalle = getCuentaCorrienteDetalle_POR_DEUDA(s, tbConvenio);
        TbConvenioDeudaParametrosAutorizados tcdpa = consultaMACDAOLocal.buscarConvenioDeudaParametrosAutorizadosXSuministro(s, orc.getNumInscripcion());
        convenioDaoLocal.registrarConvenioRefinanciar(s, tbConvenio, tbConvenioSolicitante, listConvenioCuotases, tbNota, tbNotaDetalleCargosInicial, listaTbReciboFacturacion, listaTbNota, listaTbReciboColateral, mapListaConvenioRecibosCargosFacturacion, tbConvenioDeclaracionJurada01, tbConvenioDeclaracionJurada02, cuentaCorrienteDetalle, tcdpa, listaTbNotaCobranza, tbSuministro, usuario);
        orc.setIdCorrTbNotaGenerada(tbNota.getIdCorrTbNota());
        actualizarConveniosAnuladosPorRefinanciamiento(s, listConvAnular, tbConvenio);
        return tbConvenio;
    }
    
    private void verificarMontosConvenioRefinanciar(Session s, TbSuministro tbSuministro, List<TbConvenioRecibos> listConvRecibos, List<TbConvenioCuotas> listCuotas, List<TbConvenio> listConvAnular) throws Exception {
        /*Verifica si la diferencia entre el total de deuda y el saldo del suministro es mayor a 1*/
        BigDecimal totalDeudaARefinanciar = BigDecimal.ZERO;
        BigDecimal totalDeudaSuministro = BigDecimal.ZERO;
        BigDecimal totalCuotas = BigDecimal.ZERO;
        BigDecimal totalDeudaConvenioFraccionamientoDU =BigDecimal.ZERO;
        BigDecimal totalMontoCuotasConvenioQuePasaronAFraccionamientoDU =BigDecimal.ZERO;
        BigDecimal saldoSuministro;
        BigDecimal diferencia;
        BigDecimal montorecibo;
        Boolean estanPasandoRecibosEnConvenioANuevoConvenio = Boolean.FALSE;
        Boolean tieneCuotasDeConvenioPorDeudaEnFraccionamientoDUActivo = Boolean.FALSE;
        Long idCorrConvenioPorDeudaQueTieneCuotasEnFraccionamiento = null;
        Boolean convenioPorDeudaEstaEnListaConvAnular = Boolean.FALSE;
        if (listConvRecibos != null && !listConvRecibos.isEmpty()){
            /*
            List<TableBeanBinding_ConveniosSuministro> listaConvenioActivos = getListaConveniosActivos(s, tbSuministro.getNumInscripcion());
            List<TableBeanBinding_ConveniosSuministro> listaConvenioFraccionamientoDU = new ArrayList<TableBeanBinding_ConveniosSuministro>(1);
            String idTipoConvenioFraccionamientoDU = Parametro.IdTipoConvenio_POR_DECRETO_URGENCIA_036_2020.getVal();
            if(listaConvenioActivos != null && !listaConvenioActivos.isEmpty()){
                for(TableBeanBinding_ConveniosSuministro convenioActivo: listaConvenioActivos){
                    String idTipoConvenioActivo = convenioActivo.getIdTipoConvenio();
                    if(idTipoConvenioActivo.compareTo(idTipoConvenioFraccionamientoDU) == 0){
                        listaConvenioFraccionamientoDU.add(convenioActivo);
                    }
                }
            }
            for(TableBeanBinding_ConveniosSuministro convenioFraccionamientoDU:listaConvenioFraccionamientoDU) {
                totalDeudaConvenioFraccionamientoDU = totalDeudaConvenioFraccionamientoDU.add(convenioFraccionamientoDU.getMontoPendiente());
                //BUSCANDO SI EL FRACCIONAMIENTO TIENE EN TABLA TB_CONVENIO_RECIBOS_CARGOS CUOTAS DE CONVENIO
                Long idCorrFraccionamientoDU = convenioFraccionamientoDU.getNumConvenio();
                List<TbConvenioRecibos> listaTbConvenioRecibos = s.getNamedQuery("TbConvenioRecibos.findByIdCorrConvenios")
                        .setLong("idCorrConvenios", idCorrFraccionamientoDU)
                        .list();
                if(listaTbConvenioRecibos !=null && !listaTbConvenioRecibos.isEmpty()){
                    for(TbConvenioRecibos tempo: listaTbConvenioRecibos){
                        if(tempo.getFlagPendiente()){
                            Collection<TbConvenioRecibosCargos> collectionTbConvenioRecibosCargos = tempo.getTbConvenioRecibosCargosCollection();
                            for(TbConvenioRecibosCargos tbConvenioRecibosCargos : collectionTbConvenioRecibosCargos){
                                long idConceptoReciboHaEntradoAFraccionamiento = tbConvenioRecibosCargos.getIdConcepto();
                                if(idConceptoReciboHaEntradoAFraccionamiento == Parametro.IdConcepto_CuotaConvenio.getLong() && tbConvenioRecibosCargos.getIdConvenio() != null){
                                    TbConvenio tbConvenioQueCuotaEntroFraccionamiento = (TbConvenio)s.getNamedQuery("TbConvenio.findByIdCorrConvenios")
                                            .setLong("idCorrConvenios", tbConvenioRecibosCargos.getIdConvenio())
                                            .uniqueResult();
                                    if(tbConvenioQueCuotaEntroFraccionamiento == null) {
                                        throw new ExceptionConvenio("CONVENIO QUE CUOTA ENTRÓ EN FRACCIONAMIENTO NO ENCONTRADO");
                                    }
                                    Parametro param = Parametro.getEstadoConvenio(tbConvenioQueCuotaEntroFraccionamiento.getIdEstadoConvenioT());
                                    if(param == null) {
                                        throw new ExceptionConvenio("ESTADO DE CONVENIO QUE CUOTA ENTRÓ EN FRACCIONAMIENTO NO ENCONTRADO");
                                    }
                                    if(param.getInt() == Parametro.IdEstadoConvenio_ACTIVO.getInt() || convenioEstaListaConvenioAnular(tbConvenioQueCuotaEntroFraccionamiento.getIdCorrConvenios(), listConvAnular)) {
                                        tieneCuotasDeConvenioPorDeudaEnFraccionamientoDUActivo = Boolean.TRUE;
                                        totalMontoCuotasConvenioQuePasaronAFraccionamientoDU = totalMontoCuotasConvenioQuePasaronAFraccionamientoDU.add(tbConvenioRecibosCargos.getMontoPendienteOriginal());
                                        idCorrConvenioPorDeudaQueTieneCuotasEnFraccionamiento = tbConvenioRecibosCargos.getIdConvenio();
                                    }
                                }
                            }
                        }
                    }
                }
            }
            if(idCorrConvenioPorDeudaQueTieneCuotasEnFraccionamiento != null){
                convenioPorDeudaEstaEnListaConvAnular = convenioEstaListaConvenioAnular(idCorrConvenioPorDeudaQueTieneCuotasEnFraccionamiento, listConvAnular);
            }
            */
            for (TbConvenioRecibos recibo:listConvRecibos) {                
                TbNota nota = recibo.getTbNota();
                TbNotaCobranza notcob = recibo.getTbNotaCobranza();
                TbReciboFacturacion reciboFacturacion = recibo.getTbReciboFacturacion();
                TbReciboColateral reciboColateral = recibo.getTbReciboColateral();
                if((nota != null && Parametro.IdTipoNotaT_CREDITO.compare(String.valueOf(nota.getIdTipoNota()))) || (notcob != null && (!Parametro.IdTipoOrigenNotaCobranza_REGULARIZACION_POR_SALDO_PENDIENTE.compare(notcob.getIdTipoOrigenNotaCobranzaT()) && !Parametro.IdTipoOrigenNotaCobranza_REGULARIZACION_DE_REFINANCIAMIENTO.compare(notcob.getIdTipoOrigenNotaCobranzaT()) && !Parametro.IdTipoOrigenNotaCobranza_ANULACION_PAGO_FAVOR.compare(notcob.getIdTipoOrigenNotaCobranzaT()) && !Parametro.IdTipoOrigenNotaCobranza_ANTICIPO_FACTURADO.compare(notcob.getIdTipoOrigenNotaCobranzaT()) && !Parametro.IdTipoOrigenNotaCobranza_TRASLADO_SALDO_CARGO.compare(notcob.getIdTipoOrigenNotaCobranzaT()))))
                    montorecibo = recibo.getMontoPendienteOriginal().negate();
                else montorecibo = recibo.getMontoPendienteOriginal();                
                
                verlog.info("TbConvenioRecibos. Deuda: "+ montorecibo + " - "+ (recibo.getTbReciboFacturacion()!=null ? 
                        "RF: " + recibo.getTbReciboFacturacion().getIdCorrRecfac() + " | " + recibo.getTbReciboFacturacion().getReccolSerie()+ "-" + recibo.getTbReciboFacturacion().getReccolCodigo() + " | " + recibo.getTbReciboFacturacion().getAnioFacturacion() + "-"+  recibo.getTbReciboFacturacion().getMesFacturacion() :(recibo.getTbReciboColateral()!=null ? 
                        "RC: " + recibo.getTbReciboColateral().getIdCorrReccol() + " | " + recibo.getTbReciboColateral().getReccolSerie()+ "-" + recibo.getTbReciboColateral().getReccolCodigo() + " | " + recibo.getTbReciboColateral().getFechaEmision() : (recibo.getTbNota()!=null ? 
                        "N: " + recibo.getTbNota().getIdCorrTbNota() + " | " + recibo.getTbNota().getNotaSerie()+ "-" + recibo.getTbNota().getNotaCodigo()+ " | " + recibo.getTbNota().getFechaEmision() : (recibo.getTbNotaCobranza()!=null ? 
                        "NC: " + recibo.getTbNotaCobranza().getIdCorrNcob() + " | " + recibo.getTbNotaCobranza().getNcobSerie()+ "-" + recibo.getTbNotaCobranza().getNcobCodigo()+ " | " + recibo.getTbNotaCobranza().getFechaEmision() :"")))) + 
                        " TotalDeudaARefinanciar: " + totalDeudaARefinanciar);
                
                //System.out.println("RF: " + (recibo.getTbReciboFacturacion()==null ? null:recibo.getTbReciboFacturacion().getIdCorrRecfac())); System.out.println("RC: " + (recibo.getTbReciboColateral()==null ? null:recibo.getTbReciboColateral().getIdCorrReccol())); System.out.println("NO: " + (recibo.getTbNota()==null ? null:recibo.getTbNota().getIdCorrTbNota())); System.out.println("NC: " + (recibo.getTbNotaCobranza()==null ? null:recibo.getTbNotaCobranza().getIdCorrNcob())); 
                totalDeudaARefinanciar = totalDeudaARefinanciar.add(montorecibo);
                if((reciboFacturacion != null && reciboFacturacion.getFlagEnConvenio())||(reciboColateral != null && reciboColateral.getFlagEnConvenio())){
                    estanPasandoRecibosEnConvenioANuevoConvenio = Boolean.TRUE;
                }
            }
            System.out.println("totalDeudaARefinanciar : " + totalDeudaARefinanciar);
        }        
        saldoSuministro = tbSuministroFacadeLocal.getSaldoSuministroCtaCte(s, tbSuministro.getNumInscripcion());
        //SUMAR NO NEGOCIABLE PENDIENTE
        BigDecimal montoPendienteNoNegociable = administrarSuministroDAOLocal.montoPendienteNoNegociable(s, tbSuministro.getNumInscripcion());        
        System.out.println("montoPendienteNoNegociable : " + montoPendienteNoNegociable);        
        saldoSuministro = saldoSuministro.subtract(montoPendienteNoNegociable);
        verlog.info("===VERIFICACION 1: totalDeudaSuministro: "+totalDeudaSuministro+" , totalDeudaARefinanciar: "+totalDeudaARefinanciar + " , totalDeudaConvenioFraccionamientoDU: "+totalDeudaConvenioFraccionamientoDU);
        totalDeudaSuministro = totalDeudaSuministro.add(totalDeudaARefinanciar).add(totalDeudaConvenioFraccionamientoDU);        
        /*
        if(estanPasandoRecibosEnConvenioANuevoConvenio && tieneCuotasDeConvenioPorDeudaEnFraccionamientoDUActivo && convenioPorDeudaEstaEnListaConvAnular){
            verlog.info("===VERIFICACION 2: totalDeudaSuministro: "+totalDeudaSuministro+" , totalMontoCuotasConvenioQuePasaronAFraccionamientoDU: "+totalMontoCuotasConvenioQuePasaronAFraccionamientoDU);
            totalDeudaSuministro = totalDeudaSuministro.subtract(totalMontoCuotasConvenioQuePasaronAFraccionamientoDU);
        }
        */
        diferencia = (totalDeudaSuministro.subtract(saldoSuministro)).abs();
        verlog.info("===VERIFICACION 3: totalDeudaSuministro: "+totalDeudaSuministro+" , saldo: "+saldoSuministro + " , diferencia: "+diferencia);
        if (diferencia.compareTo(BigDecimal.ONE) >= 0) {
            throw new ExceptionConvenio("EL SISTEMA NO PERMITE REFINANCIAR LA DEUDA DEL SUMINISTRO "+tbSuministro.getNumInscripcion()+", PORQUE EXISTE UNA DIFERENCIA DE "
            + diferencia + " MAYOR IGUAL A UNO, ENTRE EL TOTAL DE LA DEUDA(DEUDA A FINANCIAR: S/. "+totalDeudaARefinanciar+") EN RECIBOS Y EL SALDO DEL SUMINISTRO: S/."+saldoSuministro);
        }
        /*Verifica si el monto de las cuotas coincide con el total de deuda*/
        if (listCuotas != null && !listCuotas.isEmpty()) {
            for (TbConvenioCuotas cuota:listCuotas) {
                System.out.println("TbConvenioCuotas: " + cuota.getMonto());
                totalCuotas = totalCuotas.add(cuota.getMonto());
            }
        }
//        verlog.info("******MONTO DE CUOTAS DEBE COINCIDIR CON EL TOTAL DEUDA A REFINANCIAR(QUE ES EL MONTO PENDIENTE ACTUAL DE LOS RECIBOS QUE ENTRAN A CONVENIO)");
        /*
        if(estanPasandoRecibosEnConvenioANuevoConvenio && tieneCuotasDeConvenioPorDeudaEnFraccionamientoDUActivo && convenioPorDeudaEstaEnListaConvAnular){
             totalDeudaARefinanciar = totalDeudaARefinanciar.subtract(totalMontoCuotasConvenioQuePasaronAFraccionamientoDU);
        }
        */
        diferencia = (totalDeudaARefinanciar.subtract(totalCuotas)).abs();        
        verlog.info("=====VERIFICACION 4: totalDeudaARefinanciar: " + totalDeudaARefinanciar + ", totalCuotas: " + totalCuotas);        
        if (diferencia.compareTo(BigDecimal.ONE) >= 0)
            throw new ExceptionConvenio("SISTEMA NO PERMITE REFINANCIAR LA DEUDA DEL SUMINISTRO "+tbSuministro.getNumInscripcion()+", PORQUE EXISTE UNA DIFERENCIA DE " + diferencia + " MAYOR IGUAL A UNO, ENTRE EL TOTAL DE LA DEUDA EN RECIBOS Y EL MONTO TOTAL DE LAS CUOTAS");                
    }
    
    public List<TbConvenioRecibos> getRecibosDeConveniosAnulados(Session s, List<Long> listConvenios) {
        List<TbConvenioRecibos> listRecibosConvenio = null;
        if (listConvenios != null && !listConvenios.isEmpty()) {
            listRecibosConvenio = new ArrayList<TbConvenioRecibos>();
            for (Long idCorrConvenio : listConvenios) {
                listRecibosConvenio.addAll(getRecibosEnConvenio(s, idCorrConvenio));
            }
        }        
        return listRecibosConvenio;
    }

    /***
     * Recibe los recibos de los convenios a anular para insertarlos en el nuevo convenio, siempre y cuando esten pendientes.
     * @param listRecibosConvenio lista de recibos del nuevo convenio
     * @param listRecibosConvAnulado lista los recibos de los convenios anulados
     * @param mapListaConvenioRecibosCargosFacturacion 
     */
    private void agregarRecibosYCargosDeConvenioAnuladoARefinanciar(List<TbConvenioRecibos> listRecibosConvenio, List<TbConvenioRecibos> listRecibosConvAnulado, Map<Object, List<TbConvenioRecibosCargos>> mapListaConvenioRecibosCargosFacturacion) {
        List<TbConvenioRecibosCargos> listCargos;
        List<TbConvenioRecibosCargos> listCargosNeo;
        TbConvenioRecibos convrecneo;
        TbConvenioRecibosCargos convreccargneo;
        TbReciboFacturacion recfac; TbReciboColateral reccol; TbNota nota; TbNotaCobranza notcob;
        if (listRecibosConvAnulado != null && !listRecibosConvAnulado.isEmpty()){
            for (TbConvenioRecibos recConv : listRecibosConvAnulado) {
                if (recConv.getFlagPendiente()) {
                    listCargos = new ArrayList<TbConvenioRecibosCargos>(recConv.getTbConvenioRecibosCargosCollection());
                    listCargosNeo = new ArrayList<TbConvenioRecibosCargos>();
                    BigDecimal montoCargoRestar = new BigDecimal(0);
                    for (TbConvenioRecibosCargos cargo:listCargos){
                        if (cargo.getFlagPendiente()) {
                            if(cargo.getIdConcepto()!=Parametro.IdConcepto_CuotaConvenio.getLong() && cargo.getIdConcepto()!=Parametro.IdConcepto_CuotaFraccionamientoDU.getLong()){
                                convreccargneo = new TbConvenioRecibosCargos(cargo);
                                listCargosNeo.add(convreccargneo);
                            } else {
                                montoCargoRestar = montoCargoRestar.add(cargo.getMontoPendienteActual());
                            }
                        }
                    }
                    recfac = recConv.getTbReciboFacturacion();
                    reccol = recConv.getTbReciboColateral();
                    nota = recConv.getTbNota();
                    notcob = recConv.getTbNotaCobranza();
                    convrecneo = new TbConvenioRecibos(recConv);
                    //System.out.println("=======================");
                    //System.out.println("monto_pendiente_actual: " + convrecneo.getMontoPendienteActual().subtract(montoCargoRestar) + "(" + convrecneo.getMontoPendienteActual() + "-"+ montoCargoRestar + ")" );
                    //System.out.println("monto_pendiente_orginal: " + convrecneo.getMontoPendienteOriginal().subtract(montoCargoRestar) + "(" + convrecneo.getMontoPendienteOriginal() + "-"+ montoCargoRestar + ")" );
                    convrecneo.setMontoPendienteActual(convrecneo.getMontoPendienteActual().subtract(montoCargoRestar));
                    convrecneo.setMontoPendienteOriginal(convrecneo.getMontoPendienteOriginal().subtract(montoCargoRestar));
                    listRecibosConvenio.add(convrecneo);
                    if(recfac != null){mapListaConvenioRecibosCargosFacturacion.put(recfac, listCargosNeo); 
                        //System.out.println("RF: " + recfac.getIdCorrRecfac() + " - " + recfac.getReccolCodigo());
                    }
                    if(reccol != null){mapListaConvenioRecibosCargosFacturacion.put(reccol, listCargosNeo); 
                        //System.out.println("RC: " + reccol.getIdCorrReccol()+ " - " + reccol.getReccolCodigo());
                    }
                    if(nota != null){mapListaConvenioRecibosCargosFacturacion.put(nota, listCargosNeo); 
                        //System.out.println("N: " + nota.getIdCorrTbNota()+ " - " + nota.getNotaCodigo());
                    }
                    if(notcob != null){mapListaConvenioRecibosCargosFacturacion.put(notcob, listCargosNeo); 
                        //System.out.println("NC: " + notcob.getIdCorrNcob()+ " - " + notcob.getNcobCodigo());
                    }
                    
                } else {
                    verlog.info("Recibo IdCorrDocumento " + recConv.getIdCorrConvenioDocumentos() + " ya ha sido cancelado");
                }
            }
        }                
    }
    
    private void actualizarConveniosAnuladosPorRefinanciamiento(Session s, List<TbConvenio> listConvenios, TbConvenio tbConvNuevo){
        for (TbConvenio tbConvenio:listConvenios) {
            tbConvenio.setIdCorrConveniosAnula(tbConvNuevo.getIdCorrConvenios());
            s.update(tbConvenio);
        }
    }

    private TbConvenio getTbConvenio_POR_DEUDA(ObjetoRegistrarConvenio orc, TbConveniosSuministro tbConveniosSuministro, List<TbConvenioRecibos> listaTbConvenioRecibos, TbSuministro tbSuministro, TbUsuario usuario) {
        TbConvenio tbConvenio = new TbConvenio();
        Date date = Calendar.getInstance().getTime();
        tbConvenio.setFechaCelebracion(date);
        tbConvenio.setFechaTermino(null);
        tbConvenio.setHoraCelebracion(date);
        tbConvenio.setIdProvincia(tbSuministro.getIdProvincia());
        tbConvenio.setIdDistrito(tbSuministro.getIdDistrito());
        tbConvenio.setNumInscripcion(tbSuministro.getNumInscripcion());
        tbConvenio.setIdUsuarioRegistro(usuario.getIdUsuario());
        tbConvenio.setNombreUsuarioRegistro(usuario.getNombreCalculado());
        tbConvenio.setIdUsuarioAnulado(null);
        tbConvenio.setNombreUsuarioAnulado(null);
        tbConvenio.setIdTipoSolicitanteConvenioT(orc.getIdTipoSolicitanteConvenioT().getVal());

        tbConvenio.setIdEstadoConvenioT(Parametro.IdEstadoConvenio_ACTIVO.getVal());
        tbConvenio.setIdTipoConvenioT(orc.getIdTipoConvenioT().getVal());
        tbConvenio.setTbConveniosSuministro(tbConveniosSuministro);
        tbConvenio.setTbConvenioRecibosCollection(listaTbConvenioRecibos);
        tbConvenio.setNumCuotas(orc.getConvenioCuota().getCantidadCuotas());
        if(tbSuministro.getFlagEsInstitucionEducativa()) {
            tbConvenio.setDescripcion(Constantes.DISPOSICION_MINISTERIO_VIVIENDA);
        }
        return tbConvenio;
    }

    private TbCuentaCorrienteDetalle getCuentaCorrienteDetalle_POR_DEUDA(Session s, TbConvenio tbConvenio) throws Exception {
        List<TbConvenioRecibos> listaTbConvenioRecibosFacturacion = new ArrayList<TbConvenioRecibos>(tbConvenio.getTbConvenioRecibosCollection());
        BigDecimal montoDeuda = BigDecimal.ZERO;
        for (TbConvenioRecibos temRecibos : listaTbConvenioRecibosFacturacion) {
            BigDecimal montoPendienteOriginal = BigDecimal.ZERO;
            TbNotaCobranza tbNotaCobranza = temRecibos.getTbNotaCobranza();
            TbNota tbNota = temRecibos.getTbNota();
            if (tbNotaCobranza != null) {
                Parametro tipoOrigenNotaCobranza = Parametro.getTipoOrigenNotaCobranza(tbNotaCobranza.getIdTipoOrigenNotaCobranzaT());
                if (tipoOrigenNotaCobranza != null) {
                    switch (tipoOrigenNotaCobranza) {
                        case IdTipoOrigenNotaCobranza_REGULARIZACION_POR_SALDO_PENDIENTE:
                        case IdTipoOrigenNotaCobranza_REGULARIZACION_DE_REFINANCIAMIENTO:
                        case IdTipoOrigenNotaCobranza_ANULACION_PAGO_FAVOR:
                        case IdTipoOrigenNotaCobranza_ANTICIPO_FACTURADO:                            
                            montoPendienteOriginal = temRecibos.getMontoPendienteOriginal();
                            break;
                        default:
                            montoPendienteOriginal = temRecibos.getMontoPendienteOriginal().negate();
                            break;
                    }
                }
            } else if (tbNota != null) {
                Parametro tipoNota = Parametro.getTipoNota(tbNota.getIdTipoNota());
                if (tipoNota != null) {
                    switch (tipoNota) {
                        case IdTipoNotaT_CREDITO:
                            montoPendienteOriginal = temRecibos.getMontoPendienteOriginal().negate();
                            break;
                        case IdTipoNotaT_DEBITO:
                            montoPendienteOriginal = temRecibos.getMontoPendienteOriginal();
                            break;
                    }
                }
            } else {
                montoPendienteOriginal = temRecibos.getMontoPendienteOriginal();
            }
            montoDeuda = montoDeuda.add(montoPendienteOriginal);
        }
        long numInscripcion = tbConvenio.getNumInscripcion();
        Date now = Calendar.getInstance().getTime();
        BigDecimal saldoSuministro = tbSuministroFacadeLocal.getSaldoSuministroCtaCte(s, numInscripcion);

        TbCuentaCorrienteDetalle corrienteDetalle = new TbCuentaCorrienteDetalle();
        corrienteDetalle.setFecha(now);
        corrienteDetalle.setHora(now);
        corrienteDetalle.setIdCorrConceptoCuentaCorriente(Parametro.IdConceptoCTACTE_GENERACION_CONVENIO_PAGO.getInt());
        corrienteDetalle.setMontoAbono(montoDeuda);
        corrienteDetalle.setMontoCargo(montoDeuda);
        corrienteDetalle.setMontoSaldo(saldoSuministro);
        corrienteDetalle.setTbConvenio(tbConvenio);
        corrienteDetalle.setTbCuentaCorriente(new TbCuentaCorriente(numInscripcion));
        return corrienteDetalle;
    }

    @Override
    public List<TbConvenioCuotas> generarListaConvenioCuotas(final ConvenioCuota convenioCuota, BigDecimal montoInteresMoratorioCalculadoSuministro, BigDecimal montoInteresMoratorioIncluidoSuministro, boolean flagEsInstitucionEducativa) {
        List<TbConvenioCuotas> listaTbConvenioCuotases = new ArrayList<TbConvenioCuotas>(1);
        Fecha miFecha;
        Calendar calendario = Calendar.getInstance();
        BigDecimal montoPlazo = convenioCuota.getMontoPlazo();
        BigDecimal tasaInteresContrato = convenioCuota.getTasaInteresContrato();
        BigDecimal interesCuotaPagar;
        BigDecimal amortizacionCapitalPagar;
        BigDecimal montoMoraCalculada = montoInteresMoratorioCalculadoSuministro != null ? montoInteresMoratorioCalculadoSuministro : BigDecimal.ZERO;
        BigDecimal montoMoraIncluida = montoInteresMoratorioIncluidoSuministro != null ? montoInteresMoratorioIncluidoSuministro : BigDecimal.ZERO;
        BigDecimal montoCuotaMoraCalculada = montoMoraCalculada.divide(BigDecimal.valueOf(convenioCuota.getCantidadCuotas()), RoundingMode.HALF_EVEN);
        BigDecimal montoCuotaMoraIncluida = montoMoraIncluida.divide(BigDecimal.valueOf(convenioCuota.getCantidadCuotas()), RoundingMode.HALF_EVEN);
        BigDecimal saldoMontoMoraCalculada = montoMoraCalculada;
        BigDecimal saldoMontoMoraIncluida = montoMoraIncluida;
        
        for (int i = 0; i <= convenioCuota.getCantidadCuotas(); i++) {
            TbConvenioCuotasPK tbConvenioCuotasPK = new TbConvenioCuotasPK(convenioCuota.getIdCorrConvenios(), i);
            TbConvenioCuotas tbConvenioCuotas = new TbConvenioCuotas(tbConvenioCuotasPK);
            tbConvenioCuotas.setIdEstadoCuotaT(Parametro.IdEstadoCuotaConvenioT_PENDIENTE.getVal());

            if (i == 0) {
                tbConvenioCuotas.setMonto(convenioCuota.getCuotaInicial());
                tbConvenioCuotas.setFlagCuotaInicial(true);
                tbConvenioCuotas.setInteres(BigDecimal.ZERO);
            } else {
                if (tasaInteresContrato.compareTo(BigDecimal.ZERO) <= 0) {
                    tbConvenioCuotas.setInteres(BigDecimal.ZERO);
                    amortizacionCapitalPagar = convenioCuota.getCuotaMensual();
                } else {
                    interesCuotaPagar = Funciones.redondeaDecimales(montoPlazo.multiply(tasaInteresContrato), 2);
                    if(!flagEsInstitucionEducativa) {
                        tbConvenioCuotas.setInteres(interesCuotaPagar);
                    } else {
                        tbConvenioCuotas.setInteres(BigDecimal.ZERO);
                    }
                    amortizacionCapitalPagar = convenioCuota.getCuotaMensual().subtract(interesCuotaPagar);
                }
                if (i == convenioCuota.getCantidadCuotas()) {
                    tbConvenioCuotas.setMonto(montoPlazo);
                } else {
                    tbConvenioCuotas.setMonto(amortizacionCapitalPagar);
                    montoPlazo = montoPlazo.subtract(amortizacionCapitalPagar);
                }
                tbConvenioCuotas.setFlagCuotaInicial(false);
                calendario.add(Calendar.MONTH, 1);
                //ASIGNANDO MONTO CUOTA MORA CALCULADA
                if(saldoMontoMoraCalculada.compareTo(montoCuotaMoraCalculada) >= 0 && i != convenioCuota.getCantidadCuotas()) {
                    tbConvenioCuotas.setMoraCalculada(montoCuotaMoraCalculada);
                } else {
                    if(saldoMontoMoraCalculada.compareTo(BigDecimal.ZERO) > 0) {
                        tbConvenioCuotas.setMoraCalculada(saldoMontoMoraCalculada);
                    } else {
                        tbConvenioCuotas.setMoraCalculada(BigDecimal.ZERO.setScale(2));
                    }
                }
                saldoMontoMoraCalculada = saldoMontoMoraCalculada.subtract(montoCuotaMoraCalculada);
                //ASIGNANDO MONTO CUOTA MORA INCLUIDA
                if(saldoMontoMoraIncluida.compareTo(montoCuotaMoraIncluida) >= 0 && i != convenioCuota.getCantidadCuotas()) {
                    tbConvenioCuotas.setMoraIncluida(montoCuotaMoraIncluida);
                } else {
                    if(saldoMontoMoraIncluida.compareTo(BigDecimal.ZERO) > 0) {
                        tbConvenioCuotas.setMoraIncluida(saldoMontoMoraIncluida);
                    } else {
                        tbConvenioCuotas.setMoraIncluida(BigDecimal.ZERO.setScale(2));
                    }
                }
                saldoMontoMoraIncluida = saldoMontoMoraIncluida.subtract(montoCuotaMoraIncluida);
            }
            miFecha = new Fecha(calendario.getTime());
            tbConvenioCuotas.setAnio(miFecha.getAnio());
            int mesSiguiente = miFecha.getMes() + 1;
            tbConvenioCuotas.setMes(mesSiguiente);
            listaTbConvenioCuotases.add(tbConvenioCuotas);
        }
        return listaTbConvenioCuotases;
    }

    //@Override
    public List<TbConvenioCuotas> generarListaConvenioCuotasModalidad1(final ConvenioCuota convenioCuota) {
        List<TbConvenioCuotas> listaTbConvenioCuotases = new ArrayList<TbConvenioCuotas>(1);
        Fecha miFecha = null;
        Calendar calendario = Calendar.getInstance();
        BigDecimal montoPlazo = convenioCuota.getMontoPlazo();
        BigDecimal tasaInteresContrato = convenioCuota.getTasaInteresContrato();
        BigDecimal interesCuotaPagar = montoPlazo.multiply(tasaInteresContrato);
        BigDecimal amortizacionCapitalPagar = null;

        for (int i = 0; i <= convenioCuota.getCantidadCuotas(); i++) {
            TbConvenioCuotasPK tbConvenioCuotasPK = new TbConvenioCuotasPK(convenioCuota.getIdCorrConvenios(), i);
            TbConvenioCuotas tbConvenioCuotas = new TbConvenioCuotas(tbConvenioCuotasPK);
            tbConvenioCuotas.setIdEstadoCuotaT(Parametro.IdEstadoCuotaConvenioT_PENDIENTE.getVal());

            if (i == 0) {
                tbConvenioCuotas.setMonto(convenioCuota.getCuotaInicial());
                tbConvenioCuotas.setFlagCuotaInicial(true);
                tbConvenioCuotas.setInteres(BigDecimal.ZERO);
            } else {
                if (tasaInteresContrato.compareTo(BigDecimal.ZERO) <= 0) {
                    tbConvenioCuotas.setInteres(BigDecimal.ZERO);
                    amortizacionCapitalPagar = convenioCuota.getCuotaMensual();
                } else {
                    interesCuotaPagar = montoPlazo.multiply(tasaInteresContrato);
                    tbConvenioCuotas.setInteres(interesCuotaPagar);
                    amortizacionCapitalPagar = convenioCuota.getCuotaMensual().subtract(interesCuotaPagar);

                }
                if (i == convenioCuota.getCantidadCuotas()) {
                    tbConvenioCuotas.setMonto(montoPlazo);
                } else {
                    tbConvenioCuotas.setMonto(amortizacionCapitalPagar);
                    montoPlazo = montoPlazo.subtract(amortizacionCapitalPagar);
                }
                tbConvenioCuotas.setFlagCuotaInicial(false);
                calendario.add(Calendar.MONTH, 1);
            }
            miFecha = new Fecha(calendario.getTime());
            tbConvenioCuotas.setAnio(miFecha.getAnio());
            int mesSiguiente = miFecha.getMes() + 1;
            tbConvenioCuotas.setMes(mesSiguiente);
            listaTbConvenioCuotases.add(tbConvenioCuotas);
        }
        return listaTbConvenioCuotases;
    }

    @Override
    public boolean anularConvenioAutomatico(List<Long> listaConveniosAnular, String idMotivoAnulacionConvenioT) throws Exception {//se agrego parametro idMotivoAnulacionConvenioT para especificar en la anulacion del convenios
        boolean todosConveniosAnulados = false;
        Session s = null;
        Transaction transaccion = null;
        Boolean tienePagosConvenio;
        try {
            s = Sesion.getSesionComercial();
            transaccion = s.beginTransaction();
            transaccion.begin();
            for (Long idCorrConvenio : listaConveniosAnular) {
                TbConvenio tbConvenio =
                	    s.createNamedQuery("TbConvenio.findByIdCorrConvenios", TbConvenio.class)
                	     .setParameter("idCorrConvenios", idCorrConvenio)
                	     .getSingleResult();
                
                TbConveniosSuministro tbConveniosSuministro = tbConvenio.getTbConveniosSuministro();
                tbConvenio.setIdEstadoConvenioT(Parametro.IdEstadoConvenio_ANULADO.getVal());
                Calendar calendario = Calendar.getInstance();
                Fecha miFecha = new Fecha(calendario.getTime());
                String motivoObservacion = "SE ANULÓ EL CONVENIO " + tbConvenio.getIdCorrConvenios() + " EL DÍA " + miFecha.getFecha() + ", MOTIVO DE ANULACIÓN: " + Parametro.getMotivoAnulacionConvenio(idMotivoAnulacionConvenioT).getDescripcion() + ". POR USUARIO " + servicioUsuario.getDniUsuario() + " - " + servicioUsuario.getUsuarioLogueado();
                tbConvenio.setFechaTermino(miFecha.getDate());
                tienePagosConvenio = tienePagosConvenioAAnular(tbConvenio);
                idMotivoAnulacionConvenioT = tienePagosConvenio ? idMotivoAnulacionConvenioT : Parametro.IdMotivoAnulacionConvenio_ERROR_OPERARIO.getVal();
                tbConvenio.setIdMotivoAnulacionConvenioT(idMotivoAnulacionConvenioT);
                tbConvenio.setObservacionesAnulacionConvenio(motivoObservacion);
                tbConvenio.setIdUsuarioAnulado(servicioUsuario.getUsuario().getIdUsuario());
                tbConvenio.setNombreUsuarioAnulado(servicioUsuario.getUsuario().getNombreCalculado());

                s.merge(tbConvenio);
                
                
                CriteriaBuilder cb = s.getCriteriaBuilder();
                CriteriaQuery<TbConvenioRecibos> cq = cb.createQuery(TbConvenioRecibos.class);
                Root<TbConvenioRecibos> root = cq.from(TbConvenioRecibos.class);

                root.fetch("tbConvenio", JoinType.LEFT);
                root.fetch("tbReciboFacturacion", JoinType.LEFT);
                root.fetch("tbReciboColateral", JoinType.LEFT);
                root.fetch("tbNota", JoinType.LEFT);

                Predicate predicate = cb.equal(root.get("tbConvenio").get("idCorrConvenios"), idCorrConvenio);

                cq.select(root).where(predicate);

                List<TbConvenioRecibos> listaConvenioRecibos = s.createQuery(cq).getResultList();
                
                
                // ojo este algoritmo no toma en cuenta la pare de cuenta facturada
                revetirEstadoRecibosAnularConvenio(s, listaConvenioRecibos);
                //anular nota de cuota inicial
                TbNota tbNota = tbNotaFacadeLocal.buscarNotaPagoXNumInscripcionAndEstado(s, tbConvenio.getTbConveniosSuministro().getNumInscripcion(), (short) Parametro.IdEstadoPagoN_PENDIENTE.getInt());
                if (tbNota != null) {
                    tbNota.setIdEstadoNotaT((short) Parametro.IdEstadoPagoN_ANULADO.getInt());
                    s.merge(tbNota);
                }
                // registro en cuenta corriente
                registrarAnulacionConvenio_CtaCte(s, tbConvenio, tienePagosConvenio, false);
                // REGISTRANDO ANULACIÓN EN COMPORTAMIENTO COMERCIAL
                if (tbConveniosSuministro != null) {
                    TbComportamientoComercial comportamientoComercial = new TbComportamientoComercial();
                    comportamientoComercial.setDescripcion(motivoObservacion);
                    comportamientoComercial.setFechaProceso(miFecha.getDate());
                    comportamientoComercial.setIdTipoAnexo(Parametro.IdAnexo_CONVENIO.getVal());
                    comportamientoComercial.setNumAnexo("" + tbConvenio.getIdCorrConvenios());
                    TbSuministro tbSuministro =
                    	    s.createNamedQuery("mac_TableBeanBinding_Presion_Continuidad.getPresionContinuidad", TbSuministro.class)
                    	     
                    	     .setParameter("numInscripcion", tbConveniosSuministro.getNumInscripcion())
                     		.getSingleResult();
                    
                    comportamientoComercial.setTbSuministro(tbSuministro);
                    s.persist(comportamientoComercial);
                }

                s.flush();

            }
            transaccion.commit();
            todosConveniosAnulados = true;
        } catch (Exception e) {
            if (transaccion != null) {
                transaccion.rollback();
            }
            throw e;
        } finally {
            Sesion.cerrarSession(s);
        }
        return todosConveniosAnulados;
    }

    @Override
    public void registrarAnulacionConvenio_CtaCte(Session s, TbConvenio tbConvenio, Boolean tienePagos, boolean isFraccionamiento) {
        Parametro conceptoCtaCte;
        long numInscripcion = tbConvenio.getTbConveniosSuministro().getNumInscripcion();
        Date now = Calendar.getInstance().getTime();
        conceptoCtaCte = tienePagos ? Parametro.IdConceptoCTACTE_ANULACION_CONVENIO_POR_REFINANCIAMIENTO : Parametro.IdConceptoCTACTE_ANULACION_NOTA_CONV_NO_PAGADO;
        if(isFraccionamiento){
            conceptoCtaCte = Parametro.IdConceptoCTACTE_ANULACION_FRACCIONAMIENTO_POR_REFINANCIAMIENTO;
        }
        
        TbCuentaCorrienteDetalle corrienteDetalle_actual = s.createQuery(
        	    "from TbCuentaCorrienteDetalle o where o.tbCuentaCorriente.numInscripcion = :numInscripcion order by o.idCorrTbCuentaCorrienteDetalle desc",
        	    TbCuentaCorrienteDetalle.class
        	)
        	.setParameter("numInscripcion", numInscripcion)
        	.setMaxResults(1)
        	.uniqueResultOptional()
        	.orElse(null);
        
        
        BigDecimal montoSaldoCtaCte = BigDecimal.ZERO;
        BigDecimal montoAbono = BigDecimal.ZERO;
        if (corrienteDetalle_actual != null) {
            montoSaldoCtaCte = corrienteDetalle_actual.getMontoSaldo();
        }

        TbSuministro tbSuministro =
        	    s.createNamedQuery("TbSuministro.findByNumInscripcion", TbSuministro.class)
        	     .setParameter("numInscripcion", numInscripcion)
        	     .uniqueResultOptional()
             	.orElse(null);
        
        
        if (tbSuministro != null) {
            TbCuentaCorrienteDetalle corrienteDetalle_anulacion = new TbCuentaCorrienteDetalle();
            corrienteDetalle_anulacion.setFecha(now);
            corrienteDetalle_anulacion.setHora(now);
            corrienteDetalle_anulacion.setTbCuentaCorriente(new TbCuentaCorriente(numInscripcion));
            corrienteDetalle_anulacion.setIdCorrConceptoCuentaCorriente(conceptoCtaCte.getInt());
            // PONER LOS MONTOS INVOLUCRADOS EN LA ANULACION DEL CONVENIO
            corrienteDetalle_anulacion.setMontoCargo(montoAbono);
            corrienteDetalle_anulacion.setMontoAbono(montoAbono);
            corrienteDetalle_anulacion.setMontoSaldo(montoSaldoCtaCte.subtract(montoAbono));
            corrienteDetalle_anulacion.setTbConvenio(tbConvenio);
            s.persist(corrienteDetalle_anulacion);
        }

    }

    @Override
    public void revetirEstadoRecibosAnularConvenio(Session s, List<TbConvenioRecibos> listaConvenioRecibos) {
        for (TbConvenioRecibos tbConvenioRecibos : listaConvenioRecibos) {
            if (tbConvenioRecibos.getFlagPendiente()) {
                BigDecimal montoPendienteOriginal = tbConvenioRecibos.getMontoPendienteOriginal();
                BigDecimal montoPendienteActual = tbConvenioRecibos.getMontoPendienteActual();
                int compareTo = montoPendienteOriginal.compareTo(montoPendienteActual);
                TbReciboColateral tbReciboColateral;
                TbReciboFacturacion tbReciboFacturacion;
                TbNota tbNota;
                TbNotaCobranza tbNotaCobranza;
                Parametro idEstadoReciboCuota;
                if ((tbReciboColateral = tbConvenioRecibos.getTbReciboColateral()) != null) {
                    idEstadoReciboCuota = Parametro.IdEstadoPagoRC_PAGO_PARCIAL_CONVENIO;
                    if (compareTo > 0) {
                        idEstadoReciboCuota = Parametro.IdEstadoPagoRC_PAGO_PARCIAL_CONVENIO;
                    } else if (compareTo == 0 && tbReciboColateral.getIdEstadoReciboT() != (long) Parametro.IdEstadoPagoRC_PAGO_PARCIAL_CONVENIO.getInt()) {
                        idEstadoReciboCuota = Parametro.IdEstadoPagoRC_PENDIENTE;
                    }
                    tbReciboColateral.setIdEstadoReciboT((long) idEstadoReciboCuota.getInt());
                    tbReciboColateral.setFlagEnConvenio(Boolean.FALSE);
                    s.update(tbReciboColateral);
                } else if ((tbReciboFacturacion = tbConvenioRecibos.getTbReciboFacturacion()) != null) {
                    idEstadoReciboCuota = Parametro.IdEstadoPagoRF_PAGO_PARCIAL_CONVENIO;
                    if (compareTo > 0) {
                        idEstadoReciboCuota = Parametro.IdEstadoPagoRF_PAGO_PARCIAL_CONVENIO;
                    } else if (compareTo == 0 && tbReciboFacturacion.getIdEstadoReciboT() != (short) Parametro.IdEstadoPagoRF_PAGO_PARCIAL_CONVENIO.getInt()) {
                        TbNota notaRecibo = tbReciboFacturacion.getTbNota();
                        if (notaRecibo != null) {
                            Parametro tipoNota = Parametro.getTipoNota(notaRecibo.getIdTipoNota());
                            switch (tipoNota) {
                                case IdTipoNotaT_CREDITO:
                                    idEstadoReciboCuota = Parametro.IdEstadoPagoRF_EN_NOTA_CREDITO;
                                    break;
                                case IdTipoNotaT_DEBITO:
                                    idEstadoReciboCuota = Parametro.IdEstadoPagoRF_EN_NOTA_DEBITO;
                                    break;
                            }
                        } else {
                            idEstadoReciboCuota = Parametro.IdEstadoPagoRF_PENDIENTE;
                        }
                    }
                    tbReciboFacturacion.setIdEstadoReciboT((short) idEstadoReciboCuota.getInt());
                    tbReciboFacturacion.setFlagEnConvenio(Boolean.FALSE);
                    s.merge(tbReciboFacturacion);
                } else if ((tbNota = tbConvenioRecibos.getTbNota()) != null) {
                    idEstadoReciboCuota = Parametro.IdEstadoPagoN_PAGO_PARCIAL_CONVENIO;
                    if (compareTo > 0) {
                        idEstadoReciboCuota = Parametro.IdEstadoPagoN_PAGO_PARCIAL_CONVENIO;
                    } else if (compareTo == 0 && tbNota.getIdEstadoNotaT() != (short) Parametro.IdEstadoPagoN_PAGO_PARCIAL_CONVENIO.getInt()) {
                        idEstadoReciboCuota = Parametro.IdEstadoPagoN_PENDIENTE;
                    }
                    tbNota.setIdEstadoNotaT((short) idEstadoReciboCuota.getInt());
                    tbNota.setFlagEnConvenio(Boolean.FALSE);
                    s.merge(tbNota);
                } else if ((tbNotaCobranza = tbConvenioRecibos.getTbNotaCobranza()) != null) {
                    idEstadoReciboCuota = Parametro.IdEstadoNotaCobranza_PAGO_PARCIAL_CONVENIO;
                    if (compareTo > 0) {
                        idEstadoReciboCuota = Parametro.IdEstadoNotaCobranza_PAGO_PARCIAL_CONVENIO;
                    } else if (compareTo == 0 && tbNotaCobranza.getIdEstadoReciboT() != (short) Parametro.IdEstadoNotaCobranza_PAGO_PARCIAL_CONVENIO.getInt()) {
                        idEstadoReciboCuota = Parametro.IdEstadoNotaCobranza_PENDIENTE;
                    }
                    tbNotaCobranza.setIdEstadoReciboT((short) idEstadoReciboCuota.getInt());
                    tbNotaCobranza.setFlagEnConvenio(Boolean.FALSE);
                    s.merge(tbNotaCobranza);
                }
            }
            s.flush();
        }
    }

//    @Override
//    public TbCarteraDetalle buscarTbCarteraDetalle(Integer idCategoria, Integer nroRecibos) throws Exception {
//        Session s = null;
//        TbCarteraDetalle tbCarteraDetalle = null;
//        try {
//            s = Sesion.getSesionComercial();
//            tbCarteraDetalle = convenioDaoLocal.buscarTbCarteraDetalle(s, idCategoria, nroRecibos);
//        } finally {
//            if (s != null && s.isOpen()) {
//                s.close();
//            }
//        }
//        return tbCarteraDetalle;
//
//    }
    @Override
    public TO_ParametroCarteraDetalle buscarTO_CarteraDetalle(long idCategoria, int nroRecibos, Boolean flagPermiteUnRecibo, BigDecimal totalDeuda) throws Exception {
        Session s = null;
        TO_ParametroCarteraDetalle topcd = null;
        try {
            s = Sesion.getSesionComercial();             
            Parametro clasePorCategoria = Parametro.getClasePorCategoria(idCategoria);
            if (nroRecibos == 1 && flagPermiteUnRecibo) nroRecibos++;            
            TbCartera tbCartera = tbCarteraFacadeLocal.buscar(s, nroRecibos, clasePorCategoria.getInt());
            if (tbCartera == null) throw new ExceptionComercial("NO EXISTE CARTERA PARA LA CLASE " + clasePorCategoria.getDescripcion() + " CON " + nroRecibos + " RECIBO(S)", Parametro.idException_SOLICITUD_CONVENIO_CARTERA_SUMINISTRO_NO_PERMITE_ESA_CANTIDAD_RECIBOS, nroRecibos + " RECIBO(S) PENDIENTE(S).");
            int cantidadMinimaRecibos = tbCarteraDetalleFacadeLocal.buscarCantidadMinimaRecibos(s, tbCartera.getIdCorrCartera(), idCategoria);
            TbCarteraDetalle tbCarteraDetalle = tbCarteraDetalleFacadeLocal.buscar(s, tbCartera.getIdCorrCartera(), idCategoria, nroRecibos);
            if (tbCarteraDetalle == null) throw new ExceptionComercial("NO EXISTEN PARÁMETROS PARA LA CARTERA " + tbCartera.getIdCorrCartera() + ", CATEGORÍA: " + idCategoria + "-" + Parametro.getCategoria(String.valueOf(idCategoria)).getDescripcion());            
            BigDecimal tasa = getTasa(s, idCategoria, Parametro.IdTipoConvenio_POR_DEUDA.getVal()); // NO UTILIZADO            
            BigDecimal tam = new BigDecimal(servicioParametros.getParametro("TAM"));
            topcd = new TO_ParametroCarteraDetalle();
            topcd.setTam(tam);
            topcd.setTasa(tam.multiply(new BigDecimal(100)).setScale(2, RoundingMode.HALF_EVEN));                
            topcd.setNumeroMinimoRecibos(cantidadMinimaRecibos);
            topcd.setPorcentajeCuotaInicialMinima(tbCarteraDetalle.getCuotaInicialMinima());            
            topcd.setMontoCuotaInicialMinima(tbCarteraDetalle.getCuotaInicialMinima().multiply(totalDeuda).setScale(2, RoundingMode.HALF_EVEN));
            topcd.setNumeroCuotasMaximo(tbCarteraDetalle.getNumeroCuotasMaximo());
        } finally {
            Sesion.cerrarSession(s);
        }
        return topcd;
    }

    @Override
    public TbCarteraDetalle buscarTbCarteraDetalle(Long idCorrCarteraDetalle) throws Exception {
        Session s = null;
        TbCarteraDetalle tbCarteraDetalle = null;
        try {
            s = Sesion.getSesionComercial();
            tbCarteraDetalle = convenioDaoLocal.buscarTbCarteraDetalle(s, idCorrCarteraDetalle);
        } finally {
            Sesion.cerrarSession(s);
        }
        return tbCarteraDetalle;

    }

    @Override
    public List<TbCartera> getListaTbCartera() throws Exception {
        Session s = null;
        List<TbCartera> tbCartera = null;
        try {
            s = Sesion.getSesionComercial();
            tbCartera = tbCarteraFacadeLocal.findAll(s);
        } finally {
            Sesion.cerrarSession(s);
        }
        return tbCartera;
    }

    @Override
    public List<TbCarteraDetalle> buscarTbCarteraDetalleXIdCartera(Long idCartera) throws Exception {
        Session s = null;
        List<TbCarteraDetalle> tbCarteraDetalle = null;
        try {
            s = Sesion.getSesionComercial();
            tbCarteraDetalle = convenioDaoLocal.buscarTbCarteraDetalleXIdCartera(s, idCartera);
        } finally {
            Sesion.cerrarSession(s);
        }
        return tbCarteraDetalle;

    }

    @Override
    public TbCartera buscarTbCarteraXIdCartera(Long idCartera) throws Exception {
        Session s = null;
        TbCartera tbCartera = null;
        try {
            s = Sesion.getSesionComercial();
            tbCartera = convenioDaoLocal.buscarTbCarteraXIdCartera(s, idCartera);
        } finally {
            Sesion.cerrarSession(s);
        }
        return tbCartera;
    }

    @Override
    public List<ConvenioEncargatura> buscarListaTbConvenioEncargadura() {
        Session s = null;
        List<ConvenioEncargatura> lista = null;
        try {
            s = Sesion.getSesionComercial();
            List<TbConvenioEncargatura> findAll = tbConvenioEncargaturaFacadeLocal.findAll(s);
            lista = new ArrayList<ConvenioEncargatura>(findAll.size());
            for (TbConvenioEncargatura tbConvenioEncargatura : findAll) {
                ConvenioEncargatura convenioEncargatura = Utiles_Convert_Entidad_TO.convierteTbConvenioEncargaturaATO(tbConvenioEncargatura);
                lista.add(convenioEncargatura);
            }
        } finally {
            Sesion.cerrarSession(s);
        }
        return lista;
    }

    @Override
    public List<DesagueIndustrial> buscarListaTbDesagueIndustrial() throws Exception {
        Session s = null;
        List<DesagueIndustrial> lista = null;
        try {
            s = Sesion.getSesionComercial();
            List<TbDesagueIndustrial> findAll = s.createQuery("from TbDesagueIndustrial as o ").list();

            lista = new ArrayList<DesagueIndustrial>(findAll.size());
            for (TbDesagueIndustrial desagueIndustrial : findAll) {
                DesagueIndustrial desagueTO = Utiles_Convert_Entidad_TO.convierteTbDesagueIndustrialATO(desagueIndustrial);
                lista.add(desagueTO);
            }
        } finally {
            Sesion.cerrarSession(s);
        }
        return lista;
    }

    @Override
    public TbConvenioEncargatura registrarConvenioEncargatura(ConvenioEncargatura convenioEncargatura) {
        Session s = null;
        TbConvenioEncargatura tbConvenioEncargatura = null;
        try {
            s = Sesion.getSesionComercial();
            tbConvenioEncargatura = new TbConvenioEncargatura();
            tbConvenioEncargatura.setDescripcion(convenioEncargatura.getDescripcion().toUpperCase().trim());
            tbConvenioEncargatura.setTbConceptos(new TbConceptos(convenioEncargatura.getIdConcepto()));
            tbConvenioEncargatura.setNumeroProyectoEps(convenioEncargatura.getNumeroProyectoEps());
            tbConvenioEncargaturaFacadeLocal.create(s, tbConvenioEncargatura);
        } finally {
            Sesion.cerrarSession(s);
        }
        return tbConvenioEncargatura;
    }

    @Override
    public Long registrarRecursoApelacionResolucionSunass(RecursoApelacionResolucionSunass r) throws Exception {
        Session s = null;
        TbRecursoApelacionResolucionSunass tbRecursoApelacionResolucionSunass = null;
        Long idCorrTbRecursoApelacionResolucionSunassTmp = null;
        Transaction transaccion = null;
        try {
            s = Sesion.getSesionComercial();
            transaccion = s.beginTransaction();
            transaccion.begin();
            String anio = r.getAnio();
            String numero = r.getNumero();
            tbRecursoApelacionResolucionSunass =
            	    s.createNamedQuery("TbRecursoApelacionResolucionSunass.findByRsAnioNumero", TbRecursoApelacionResolucionSunass.class)
            	     .setParameter("rsAnio", anio)
            	     .setParameter("rsNumero", numero)
            	     .getSingleResult();
            
            
            Boolean poseeArticuloFundado = Boolean.FALSE;
            if (tbRecursoApelacionResolucionSunass != null) throw new ExceptionComercial("RESOLUCION DE SUNASS " + numero + "-" + anio + " YA FUE REGISTRADO A PARTIR DEL RECURSO DE APELACION " + tbRecursoApelacionResolucionSunass.getTbRecursoApelacion().getIdCorrRecursoApelacion());            
            tbRecursoApelacionResolucionSunass = new TbRecursoApelacionResolucionSunass();
         
            CriteriaBuilder cb = s.getCriteriaBuilder();
            CriteriaQuery<TbRecursoApelacion> cq = cb.createQuery(TbRecursoApelacion.class);
            Root<TbRecursoApelacion> root = cq.from(TbRecursoApelacion.class);
            cq.select(root).where(cb.equal(root.get("idCorrRecursoApelacion"), r.getId_corr_recurso_apelacion()));
            TbRecursoApelacion tbRecursoApelacion = s.createQuery(cq).uniqueResultOptional().orElse(null);
            
            
            
            tbRecursoApelacionResolucionSunass.setRsNumero(numero);
            tbRecursoApelacionResolucionSunass.setRsAnio(anio);            
            Fecha miFecha = new Fecha(r.getFechaEmision());
            Date fechaEmision = miFecha.getDate();
            tbRecursoApelacionResolucionSunass.setRsFechaEmision(fechaEmision);
            tbRecursoApelacionResolucionSunass.setIdUsuario(servicioUsuario.getDniUsuario());
            tbRecursoApelacionResolucionSunass.setNombreUsuario(servicioUsuario.getUsuarioLogueado());
            tbRecursoApelacionResolucionSunass.setTbRecursoApelacion(tbRecursoApelacion);
            tbRecursoApelacionResolucionSunass.setObservacion(r.getObservacion());
            tbRecursoApelacionResolucionSunass.setFechaRegistro(Calendar.getInstance().getTime());
            tbRecursoApelacionResolucionSunass.setFechaRecepcion((new Fecha(r.getFechaRecepcion()).getDate()));
            tbRecursoApelacionResolucionSunass.setIdTipoSalaT(r.getIdTipoSalaT());
            tbRecursoApelacionResolucionSunass.setVisto(r.getVisto());
            tbRecursoApelacionResolucionSunass.setMateriaControvertida(r.getMateriaControvertida());
            tbRecursoApelacionResolucionSunass.setAnalisis(r.getAnalisis());
            tbRecursoApelacionResolucionSunass.setResolucionSunass(r.getResolucionSunass());
            tbRecursoApelacionResolucionSunass.setFechaHoraInicioAtencion(r.getFechaHoraInicioAtencion());
            s.save(tbRecursoApelacionResolucionSunass);
            s.flush();
            idCorrTbRecursoApelacionResolucionSunassTmp = tbRecursoApelacionResolucionSunass.getIdCorrTbRecursoApelacionResolucionSunass();
            //ADD RecursoApelacionResolucionSunassArticulos           
            if (idCorrTbRecursoApelacionResolucionSunassTmp != null) {
                JSONArray arrayArticulos = r.getResolucionSunassArticulos();
                for (int i = 0; i < arrayArticulos.size(); i++) {
                    JSONObject objArticulo = arrayArticulos.getJSONObject(i);
                    RecursoApelacionResolucionSunassArticulos objRARSA = new RecursoApelacionResolucionSunassArticulos();
                    String idEstadoArticuloSunass = objArticulo.getString("estado");
                    objRARSA.setArt_numero(objArticulo.getString("articulo"));
                    objRARSA.setArt_descripcion(objArticulo.getString("descripcion"));
                    objRARSA.setId_tipo_estado_articulo_sunass(objArticulo.getString("estado"));
                    objRARSA.setId_corr_tb_recurso_apelacion_resolucion_sunass(idCorrTbRecursoApelacionResolucionSunassTmp);
                    registrarRecursoApelacionResolucionSunassArticulos(objRARSA, s);
                    if (Parametro.idEstadoArticuloResolucionSunass_FUNDADO.getVal().equals(idEstadoArticuloSunass))poseeArticuloFundado = Boolean.TRUE;                    
                }
            } else throw new Exception("NO SE PUDO REGISTRAR LA RESOLUCI\u00D3N SUNASS ");            
            tbRecursoApelacion.setIdEstadoApelacionT(Parametro.IdEstadoApelacion_RESUELTO_POR_SUNASS.getVal());
            tbRecursoApelacion.setTbRecursoApelacionResolucionSunass(tbRecursoApelacionResolucionSunass);
            s.update(tbRecursoApelacion);
            s.flush();
            derivarRecursoApelacionRegistroResolucionSunass(s, tbRecursoApelacion, r.getIdTipoSalaT(), poseeArticuloFundado);
            registrarComportamientoComercialRegistroResolucionSunass(s, tbRecursoApelacionResolucionSunass);
            if (!poseeArticuloFundado) {
                TbReclamo tbReclamo = (TbReclamo) s.get(TbReclamo.class, tbRecursoApelacion.getTbReclamo().getIdCorrReclamo());
                String numDocumentoFinalizacion = String.format("%1$04d", Integer.valueOf(tbRecursoApelacionResolucionSunass.getRsNumero())) + '-' + tbRecursoApelacionResolucionSunass.getRsAnio();
                tbReclamoFacadeLocal.finalizarProcesoReclamo(s, tbReclamo, Parametro.IdTipoFinalizacionReclamoT_RESOLUCION_SUNASS_NO_FUNDADO, null, "", numDocumentoFinalizacion, r.getReingreso(), null, Boolean.FALSE);
            }
            transaccion.commit();

        } catch (Exception ex) {
            verlog.error("registrarRecursoApelacionResolucionSunass", ex);
            if (transaccion != null) transaccion.rollback();
            throw ex;
        } finally {
            Sesion.cerrarSession(s);
        }
        return idCorrTbRecursoApelacionResolucionSunassTmp;
    }

    public boolean registrarRecursoApelacionResolucionSunassArticulos(RecursoApelacionResolucionSunassArticulos r, Session s) {
        //Session s = null;
        boolean b = false;
        TbRecursoApelacionResolucionSunassArticulos tb_rarsa = null;
        try {
            tb_rarsa = new TbRecursoApelacionResolucionSunassArticulos();
            tb_rarsa.setArtDescripcion(r.getArt_descripcion());
            tb_rarsa.setArtNumero(r.getArt_numero());
            tb_rarsa.setIdTipoEstadoArticuloSunassT(r.getId_tipo_estado_articulo_sunass());
            tb_rarsa.setDesTipoEstadoArticuloSunassT(ServicioListas.descripcionIdObjetoTipo(servicioListas.getListaTipoEstadoArticuloSunass(), r.getId_tipo_estado_articulo_sunass()));
            tb_rarsa.setTbRecursoApelacionResolucionSunass(new TbRecursoApelacionResolucionSunass(r.getId_corr_tb_recurso_apelacion_resolucion_sunass()));

            //s = Sesion.getSesionComercial();
            s.save(tb_rarsa);
            s.flush();
            b = true;
        } catch (Exception ex) {
            verlog.warn("registrarRecursoApelacionResolucionSunassArticulos", ex);
        } finally {
            //Sesion.cerrarSession(s);
        }
        return b;
    }

    @Override
    public boolean eliminarCarteraDetalle(TbCarteraDetalle tbCarteraDetalle) throws Exception {
        Transaction transaccion = null;
        boolean rpta = false;
        Session s = null;
        try {
            s = Sesion.getSesionComercial();
            transaccion = s.beginTransaction();
            transaccion.begin();
            s.delete(tbCarteraDetalle);
            s.flush();
            transaccion.commit();
            rpta = true;
        } catch (Exception e) {
            throw e;
        } finally {
            Sesion.cerrarSession(s);
        }
        return rpta;
    }

    @Override
    public boolean actualizarCarteraDetalle(TbCarteraDetalle tbCarteraDetalle) throws Exception {
        boolean b = false;
        Session s = null;
        try {
            s = Sesion.getSesionComercial();
            s.update(tbCarteraDetalle);
            s.flush();
            b = true;
        } catch (Exception e) {
            b = false;
            throw e;
        } finally {
            Sesion.cerrarSession(s);
        }
        return b;
    }

    @Override
    public boolean registrarCarteraDetalle(TbCarteraDetalle tbCarteraDetalle) throws Exception {
        boolean b = false;
        Session s = null;
        try {
            s = Sesion.getSesionComercial();
            s.save(tbCarteraDetalle);
            s.flush();
            b = true;
        } catch (Exception e) {
            b = false;
            throw e;
        } finally {
            Sesion.cerrarSession(s);
        }
        return b;
    }

    @Override
    public TO_ConveniosPorSuministro obtenerConveniosPorSuministro(long numInscripcion) throws ExceptionComercial, RuntimeException {
        Session s = null;
        TO_ConveniosPorSuministro conveniosPorSuministro = null;
        try {
            s = Sesion.getSesionComercial();
            TbSuministro tbSuministro = administrarSuministroDAOLocal.buscarSuministroL(s, numInscripcion);
            if (tbSuministro == null) {
                throw new ExceptionComercial("SUMINISTRO NO EXISTE");
            }
            List<TbConveniosSuministro> listaTbConveniosSuministros = tbConveniosSuministroFacadeLocal.buscarConvenio_NumInscripcion(s, numInscripcion);
            conveniosPorSuministro = generarObjetoConveniosPorSuministro(s, tbSuministro, listaTbConveniosSuministros);
        } finally {
            Sesion.cerrarSession(s);
        }
        return conveniosPorSuministro;
    }

    private TO_ConveniosPorSuministro generarObjetoConveniosPorSuministro(Session s, TbSuministro tbSuministro, List<TbConveniosSuministro> listaTbConveniosSuministros) {
        ArrayList<TO_Convenio> listDataConvenios = new ArrayList<TO_Convenio>(1);
        for (TbConveniosSuministro tbConveniosSuministro : listaTbConveniosSuministros) {
            TbConvenio tbConvenio = tbConveniosSuministro.getTbConvenio();
            String fechaCelebracion = tbConvenio.getFechaCelebracion() == null ? "" : new Fecha(tbConvenio.getFechaCelebracion()).getFecha();
            String fechaTermino = tbConvenio.getFechaTermino() == null ? "" : new Fecha(tbConvenio.getFechaTermino()).getFecha();
            Long idCorrConvenios = tbConvenio.getIdCorrConvenios();
            String idEstadoConvenioT = tbConvenio.getIdEstadoConvenioT();
            String idTipoConvenioT = tbConvenio.getIdTipoConvenioT();
            Parametro tipoConvenio = Parametro.getTipoConvenio(idTipoConvenioT);
            Parametro estadoConvenio = Parametro.getEstadoConvenio(idEstadoConvenioT);

            TO_Convenio dataConvenio = new TO_Convenio();
            dataConvenio.setIdCorrConvenios(idCorrConvenios);
            dataConvenio.setFechaCelebracion(fechaCelebracion);
            dataConvenio.setFechaTermino(fechaTermino);
            dataConvenio.setIdEstadoConvenioT(idEstadoConvenioT);
            dataConvenio.setIdTipoConvenioT(idTipoConvenioT);
            dataConvenio.setTipoConvenioT(tipoConvenio.getDescripcion());
            dataConvenio.setEstadoConvenioT(estadoConvenio.getDescripcion());
            if (dataConvenio.getIdEstadoConvenioT().equals(Parametro.IdEstadoConvenio_SUSPENDIDO.getVal())) {
            	CriteriaBuilder cb = s.getCriteriaBuilder();
            	CriteriaQuery<TbConvenioSuspendido> cq = cb.createQuery(TbConvenioSuspendido.class);
            	Root<TbConvenioSuspendido> root = cq.from(TbConvenioSuspendido.class);

            	cq.select(root).where(cb.equal(root.get("tbConvenio"), tbConvenio));

            	TbConvenioSuspendido tbConvenioSuspendido = s.createQuery(cq).uniqueResultOptional().orElse(null);
                
                
                dataConvenio.setFechaSuspension(new Fecha(tbConvenioSuspendido.getFechaSuspension()).getFecha());
            } else {
                dataConvenio.setFechaSuspension("");
            }
            listDataConvenios.add(dataConvenio);
        }

        TO_ConveniosPorSuministro conveniosPorSuministro = new TO_ConveniosPorSuministro();
        conveniosPorSuministro.setDireccionPredio(tbSuministro.getDireccionPredio());
        conveniosPorSuministro.setNombreCliente(tbSuministro.getNombreTitularSuministro());
        conveniosPorSuministro.setNumInscripcion(tbSuministro.getNumInscripcion());
        conveniosPorSuministro.setHabilitado(tbSuministro.getHabilitado());
        conveniosPorSuministro.setListaDataConvenio(listDataConvenios);
        return conveniosPorSuministro;
    }

    @Override
    public TO_DataConvenio obtenerDataConvenioPorSuministro(long numInscripcion) throws ExceptionComercial, RuntimeException {
        Session s = null;
        TO_DataConvenio dataConvenio = null;
        try {
            s = Sesion.getSesionComercial();
            TbSuministro tbSuministro = administrarSuministroDAOLocal.buscarSuministroL(s, numInscripcion);
            if (tbSuministro == null) {
                throw new ExceptionComercial("SUMINISTRO NO EXISTE");
            }
            TbConveniosSuministro tbConveniosSuministro = tbConveniosSuministroFacadeLocal.buscarConvenio_NumInscripcionActivo(s, numInscripcion);
            TbConvenio tbConvenio = tbConveniosSuministro.getTbConvenio();
            evaluarTbConvenioSuministro(tbConveniosSuministro);
            dataConvenio = obtenerTO_DataConvenio(s, tbConvenio, tbSuministro);
        } finally {
            Sesion.cerrarSession(s);
        }
        return dataConvenio;
    }

    @Override
    public TbConveniosSuministro obtenerConvenioActivoPorSuministro(long numInscripcion) throws ExceptionComercial, RuntimeException {
        Session s = null;
        TbConveniosSuministro tbConveniosSuministro = null;
        try {
            s = Sesion.getSesionComercial();
            TbSuministro tbSuministro = administrarSuministroDAOLocal.buscarSuministroL(s, numInscripcion);
            if (tbSuministro == null) {
                throw new ExceptionComercial("SUMINISTRO " + numInscripcion + " NO EXISTE");
            }
            tbConveniosSuministro = tbConveniosSuministroFacadeLocal.buscarConvenio_NumInscripcionActivo(s, numInscripcion);
            evaluarTbConvenioSuministro(tbConveniosSuministro);
        } finally {
            Sesion.cerrarSession(s);
        }
        return tbConveniosSuministro;
    }

    private void evaluarTbConvenioConsulta(TbConvenio tbConvenio) throws ExceptionComercial {
        if (tbConvenio == null) {
            throw new ExceptionComercial("EL CONVENIO NO EXISTE");
        }
//        if (tbConvenio.getIdEstadoConvenioT().equals(Parametro.IdEstadoConvenio_ANULADO.getVal())) {
//            throw new ExceptionComercial("EL CONVENIO SE ENCUENTRA ANULADO");
//        }
//        if (tbConvenio.getIdEstadoConvenioT().equals(Parametro.IdEstadoConvenio_CONCLUIDO.getVal())) {
//            throw new ExceptionComercial("CONVENIO CONCLUIDO");
//        }
    }

    private void evaluarTbConvenioConsultaParaPagoAdelantado(TbConvenio tbConvenio) throws ExceptionComercial {
        if (tbConvenio == null) {
            throw new ExceptionComercial("EL CONVENIO NO EXISTE");
        }
        String idEstadoConvenio = tbConvenio.getIdEstadoConvenioT();
        Parametro estadoConvenio = Parametro.getEstadoConvenio(idEstadoConvenio);

        switch (estadoConvenio) {
            case IdEstadoConvenio_CONCLUIDO:
            case IdEstadoConvenio_ANULADO:
                throw new ExceptionComercial("CONVENIO " + tbConvenio.getIdCorrConvenios() + " SE ENCUENTRA " + estadoConvenio.getDescripcion());
        }

        List<TbConvenioCuotas> listaTbCuotas = (List<TbConvenioCuotas>) tbConvenio.getTbConvenioCuotasCollection();
        for (TbConvenioCuotas tbConvenioCuotas : listaTbCuotas) {
            if (tbConvenioCuotas.getFlagCuotaInicial()) {
                String idEstadoCuotaT = tbConvenioCuotas.getIdEstadoCuotaT();
                Parametro estadoCuotaConvenio = Parametro.getEstadoCuotaConvenio(idEstadoCuotaT);
                if (!estadoCuotaConvenio.equals(Parametro.IdEstadoCuotaConvenioT_CANCELADA)) {
                    throw new ExceptionComercial("LA CUOTA INICIAL DEL CONVENIO NUM. " + tbConvenio.getIdCorrConvenios() + " NO HA SIDO CANCELADA");
                }
                break;
            }
        }
    }

    @Override
    public TO_DataConvenio obtenerDataConvenioParaPagoAdelantado(long numConvenio) throws RuntimeException, Exception {
        Session s = null;
        TO_DataConvenio dataConvenio = null;
        try {
            s = Sesion.getSesionComercial();
            TbConvenio tbConvenio = tbConvenioFacadeLocal.find(s, numConvenio);
            evaluarTbConvenioConsultaParaPagoAdelantado(tbConvenio);
            TbConveniosSuministro tbConveniosSuministro = tbConvenio.getTbConveniosSuministro();
            long numInscripcion = tbConveniosSuministro.getNumInscripcion();
            verlog.debug("numConvenio " + numConvenio);
            verlog.debug("numInscripcion " + numInscripcion);

            TbSuministro tbSuministro = administrarSuministroDAOLocal.buscarSuministro(s, numInscripcion);

            if (tbSuministro == null) {
                throw new ExceptionConvenio("EL SUMINISTRO ASOCIADO AL CONVENIO " + numConvenio + " NO EXISTE");
            }
            verlog.debug(tbSuministro.toString());
            dataConvenio = obtenerTO_DataConvenio(s, tbConvenio, tbSuministro);
            //Se seteo aqui las categorias porque sólo se pidio cargar para pago adelantado
            List<TbCategoria> listaCategorias = bussinessSuministroLocal.obtenerCategoriasDelSuministro(tbSuministro);
            dataConvenio.setListCategorias(Utiles_Convert_Entidad_TO.convierteCategoriaATO(listaCategorias));
        } catch (Exception e) {
            verlog.warn("obtenerDataConvenioParaPagoAdelantado", e);
            throw e;
        } finally {
            Sesion.cerrarSession(s);
        }
        return dataConvenio;
    }

    @Override
    public TO_DataConvenio obtenerDataConvenioParaPagoAdelantado(long numConvenio, int cant_cuotas_pagar) throws ExceptionComercial, RuntimeException {
        Session s = null;
        TO_DataConvenio dataConvenio = null;
        try {
            s = Sesion.getSesionComercial();
            TbConvenio tbConvenio = tbConvenioFacadeLocal.find(s, numConvenio);
            evaluarTbConvenioConsultaParaPagoAdelantado(tbConvenio);
            TbConveniosSuministro tbConveniosSuministro = tbConvenio.getTbConveniosSuministro();
            long numInscripcion = tbConveniosSuministro.getNumInscripcion();
            verlog.debug("numConvenio " + numConvenio);
            verlog.debug("numInscripcion " + numInscripcion);

            TbSuministro tbSuministro = administrarSuministroDAOLocal.buscarSuministro(s, numInscripcion);

            if (tbSuministro == null) {
                throw new ExceptionConvenio("EL SUMINISTRO ASOCIADO AL CONVENIO " + numConvenio + " NO EXISTE");
            }
            verlog.debug(tbSuministro.toString());
            dataConvenio = obtenerTO_DataConvenio(s, tbConvenio, tbSuministro, cant_cuotas_pagar);
            //Se seteo aqui las categorias porque sólo se pidio cargar para pago adelantado
            List<TbCategoria> listaCategorias = bussinessSuministroLocal.obtenerCategoriasDelSuministro(tbSuministro);
            dataConvenio.setListCategorias(Utiles_Convert_Entidad_TO.convierteCategoriaATO(listaCategorias));
        } finally {
            Sesion.cerrarSession(s);
        }
        return dataConvenio;
    }

    @Override
    public TO_DataConvenio obtenerDataConvenioParaPagoAdelantado(long numConvenio, double tam, double amortizacion, int cant_cuotas, double cuotaFija, String periodo_inicial) throws ExceptionComercial, RuntimeException {
        Session s = null;
        TO_DataConvenio dataConvenio = null;
        ConvenioCuota convenioCuota = new ConvenioCuota();

        try {
            s = Sesion.getSesionComercial();
            TbConvenio tbConvenio = tbConvenioFacadeLocal.find(s, numConvenio);
            evaluarTbConvenioConsultaParaPagoAdelantado(tbConvenio);
            TbConveniosSuministro tbConveniosSuministro = tbConvenio.getTbConveniosSuministro();
            long numInscripcion = tbConveniosSuministro.getNumInscripcion();

            convenioCuota.setCantidadCuotas(cant_cuotas);
            convenioCuota.setIdCorrConvenios(numConvenio);
            convenioCuota.setMontoPlazo(BigDecimal.valueOf(amortizacion));
            convenioCuota.setTasaInteresContrato(BigDecimal.valueOf(tam));
            convenioCuota.setCuotaMensual(BigDecimal.valueOf(cuotaFija));

            TbSuministro tbSuministro = administrarSuministroDAOLocal.buscarSuministro(s, numInscripcion);

            if (tbSuministro == null) {
                throw new ExceptionConvenio("EL SUMINISTRO ASOCIADO AL CONVENIO " + numConvenio + " NO EXISTE");
            }
            verlog.debug(tbSuministro.toString());
            dataConvenio = obtenerTO_DataConvenio(s, tbConvenio, tbSuministro, convenioCuota, periodo_inicial);
            List<TbCategoria> listaCategorias = bussinessSuministroLocal.obtenerCategoriasDelSuministro(tbSuministro);
            dataConvenio.setListCategorias(Utiles_Convert_Entidad_TO.convierteCategoriaATO(listaCategorias));

        } finally {
            Sesion.cerrarSession(s);
        }
        return dataConvenio;
    }

    @Override
    public TO_DataConvenio obtenerDataConvenioPorConvenio(long numConvenio) throws ExceptionComercial, RuntimeException {
        Session s = null;
        TO_DataConvenio dataConvenio = null;
        try {
            s = Sesion.getSesionComercial();
            TbConvenio tbConvenio = tbConvenioFacadeLocal.find(s, numConvenio);
            evaluarTbConvenioConsulta(tbConvenio);
            TbConveniosSuministro tbConveniosSuministro = tbConvenio.getTbConveniosSuministro();
            if (tbConveniosSuministro == null) {
                throw new ExceptionConvenio("EL CONVENIO N° " + numConvenio + " NO TIENE SUMINISTRO ASOCIADO");
            }
            long numInscripcion = tbConveniosSuministro.getNumInscripcion();
            verlog.debug("numConvenio " + numConvenio);
            verlog.debug("numInscripcion " + numInscripcion);

            TbSuministro tbSuministro = administrarSuministroDAOLocal.buscarSuministroL(s, numInscripcion);
            if (tbSuministro == null) {
                throw new ExceptionConvenio("EL SUMINISTRO ASOCIADO AL CONVENIO " + numConvenio + " NO SE ENCUENTRA REGISTRADO");
            }
            servicioUsuario.verificarUsuarioProvDist(tbSuministro.getIdProvincia(), tbSuministro.getIdDistrito());
            verlog.debug(tbSuministro.toString());
//            TbCliente tbCliente = suministroDAOLocal.buscarPropietario(s, tbSuministro.getNumInscripcion());
            dataConvenio = obtenerTO_DataConvenio(s, tbConvenio, tbSuministro);
        } finally {
            Sesion.cerrarSession(s);
        }
        return dataConvenio;
    }

    private TO_DataConvenio obtenerTO_DataConvenio(Session s, TbConvenio tbConvenio, TbSuministro tbSuministro) {
//        System.out.println("tbConvenio.idCorrConvenio=" + tbConvenio.getIdCorrConvenios());
        TO_DataConvenio dataConvenio = null;
        List<TbConvenioCuotas> listaTbCuotas = (List<TbConvenioCuotas>) tbConvenio.getTbConvenioCuotasCollection();
        List<TO_RecibosConvenio> listaRecibosConvenio = null;
        Fecha fecha = new Fecha(tbConvenio.getFechaCelebracion());

        TbCliente tbCliente = administrarSuministroDAOLocal.buscarPropietario(s, tbSuministro.getNumInscripcion());

        String idEstadoConvenioT = tbConvenio.getIdEstadoConvenioT();
        Parametro estadoConvenio = Parametro.getEstadoConvenio(idEstadoConvenioT);
        String idTipoDocumentoT = tbCliente.getTbClientePK().getIdTipoDocumentoT();
        Parametro tipoDocumento = Parametro.getTipoDocumento(idTipoDocumentoT);
        String idTipoConvenioT = tbConvenio.getIdTipoConvenioT();
        Parametro tipoConvenio = Parametro.getTipoConvenio(idTipoConvenioT);

        dataConvenio = new TO_DataConvenio();
        asignarMontosCuotasTO_DataConvenio(s, listaTbCuotas, dataConvenio, tbSuministro.getNumInscripcion());
        
        NativeQuery<TO_RecibosConvenio> query = s.createNativeQuery(
    	    "select * from f_get_recibos_convenio(?)",
    	    TO_RecibosConvenio.class 
    	);

    	query.setParameter(1, tbConvenio.getIdCorrConvenios());

    	// Si necesitas el transformer:
    	query.setTupleTransformer(Transformers.aliasToBean(TO_RecibosConvenio.class));

    	listaRecibosConvenio = query.getResultList();
        
        
        dataConvenio.setListaRecibosConvenio(listaRecibosConvenio);
        dataConvenio.setFechaFinanciamiento(fecha.getFecha());
        dataConvenio.setNumeroCuotas(Parametro.IdTipoConvenio_POR_ENCARGATURA.compare(tbConvenio.getIdTipoConvenioT()) ? listaTbCuotas.size() : listaTbCuotas.size() - 1);//INICIAL
        dataConvenio.setNumConvenio(tbConvenio.getIdCorrConvenios());
        dataConvenio.setDireccionPredio(tbSuministro.getDireccionPredio());
        dataConvenio.setNombreCliente(tbSuministro.getNombreTitularSuministro());
        dataConvenio.setNumInscripcion(tbSuministro.getNumInscripcion());
        dataConvenio.setCod_catastral(tbSuministro.getIdProvincia() + "." + tbSuministro.getIdDistrito() + "." + tbSuministro.getIdSector() + "." + tbSuministro.getIdManzana() + "." + tbSuministro.getLote() + "." + tbSuministro.getSublote());
        dataConvenio.setEstadoSuministro(tbSuministro.getHabilitado() ? "HABILITADO" : "DESHABILITADO");
        dataConvenio.setTipoSuministro(Parametro.getTipoSuministro(tbSuministro.getIdTipoSuministroT()).getDescripcion());
        dataConvenio.setTipoServicio(Parametro.getTipoServicio(tbSuministro.getIdTipoServicioT()).getDescripcion());
        dataConvenio.setEstadoConvenio(estadoConvenio.toTO_ObjetoTipo());
        dataConvenio.setTipoDocumento(tipoDocumento.toTO_ObjetoTipo());
        dataConvenio.setNumeroDocumento(tbCliente.getTbClientePK().getIdCliente());
        dataConvenio.setTipoConvenio(tipoConvenio.toTO_ObjetoTipo());
        dataConvenio.setIdFuenteFinanciamiento(null);
        dataConvenio.setDescFuenteFinanciamiento(null);
        return dataConvenio;
    }

    private TO_DataConvenio obtenerTO_DataConvenio(Session s, TbConvenio tbConvenio, TbSuministro tbSuministro, int cant_cuotas) {
        TO_DataConvenio dataConvenio = null;
        List<TbConvenioCuotas> listaTbCuotas = (List<TbConvenioCuotas>) tbConvenio.getTbConvenioCuotasCollection();
        Fecha fecha = new Fecha(tbConvenio.getFechaCelebracion());

        TbCliente tbCliente = administrarSuministroDAOLocal.buscarPropietario(s, tbSuministro.getNumInscripcion());

        String idEstadoConvenioT = tbConvenio.getIdEstadoConvenioT();
        Parametro estadoConvenio = Parametro.getEstadoConvenio(idEstadoConvenioT);
        String idTipoDocumentoT = tbCliente.getTbClientePK().getIdTipoDocumentoT();
        Parametro tipoDocumento = Parametro.getTipoDocumento(idTipoDocumentoT);
        String idTipoConvenioT = tbConvenio.getIdTipoConvenioT();
        Parametro tipoConvenio = Parametro.getTipoConvenio(idTipoConvenioT);

        dataConvenio = new TO_DataConvenio();
        asignarMontosCuotasTO_DataConvenio(listaTbCuotas, dataConvenio, cant_cuotas);
        dataConvenio.setFechaFinanciamiento(fecha.getFecha());
        dataConvenio.setNumeroCuotas(listaTbCuotas.size() - 1);//INICIAL
        dataConvenio.setNumConvenio(tbConvenio.getIdCorrConvenios());
        dataConvenio.setDireccionPredio(tbSuministro.getDireccionPredio());
        dataConvenio.setNombreCliente(tbSuministro.getNombreTitularSuministro());
        dataConvenio.setNumInscripcion(tbSuministro.getNumInscripcion());
        dataConvenio.setCod_catastral(tbSuministro.getIdProvincia() + "." + tbSuministro.getIdDistrito() + "." + tbSuministro.getIdSector() + "." + tbSuministro.getIdManzana() + "." + tbSuministro.getLote() + "." + tbSuministro.getSublote());
        dataConvenio.setEstadoSuministro(tbSuministro.getHabilitado() ? "HABILITADO" : "DESHABILITADO");
        dataConvenio.setTipoSuministro(Parametro.getTipoSuministro(tbSuministro.getIdTipoSuministroT()).getDescripcion());
        dataConvenio.setTipoServicio(Parametro.getTipoServicio(tbSuministro.getIdTipoServicioT()).getDescripcion());
        dataConvenio.setEstadoConvenio(estadoConvenio.toTO_ObjetoTipo());
        dataConvenio.setTipoDocumento(tipoDocumento.toTO_ObjetoTipo());
        dataConvenio.setNumeroDocumento(tbCliente.getTbClientePK().getIdCliente());
        dataConvenio.setTipoConvenio(tipoConvenio.toTO_ObjetoTipo());
        dataConvenio.setIdFuenteFinanciamiento(null);
        dataConvenio.setDescFuenteFinanciamiento(null);
        return dataConvenio;
    }

    private TO_DataConvenio obtenerTO_DataConvenio(Session s, TbConvenio tbConvenio, TbSuministro tbSuministro, ConvenioCuota convenioCuota, String periodo_inicial) {
        TO_DataConvenio dataConvenio = null;

        //List<TbConvenioCuotas> listaTbCuotas = (List<TbConvenioCuotas>) tbConvenio.getTbConvenioCuotasCollection();
        List<TbConvenioCuotas> listaTbCuotas = generarListaConvenioCuotasModalidad1(convenioCuota);
        Fecha fecha = new Fecha(tbConvenio.getFechaCelebracion());

        TbCliente tbCliente = administrarSuministroDAOLocal.buscarPropietario(s, tbSuministro.getNumInscripcion());

        String idEstadoConvenioT = tbConvenio.getIdEstadoConvenioT();
        Parametro estadoConvenio = Parametro.getEstadoConvenio(idEstadoConvenioT);
        String idTipoDocumentoT = tbCliente.getTbClientePK().getIdTipoDocumentoT();
        Parametro tipoDocumento = Parametro.getTipoDocumento(idTipoDocumentoT);
        String idTipoConvenioT = tbConvenio.getIdTipoConvenioT();
        Parametro tipoConvenio = Parametro.getTipoConvenio(idTipoConvenioT);

        dataConvenio = new TO_DataConvenio();
        asignarMontosCuotasTO_DataConvenio(listaTbCuotas, dataConvenio, convenioCuota, periodo_inicial);
        dataConvenio.setFechaFinanciamiento(fecha.getFecha());
        dataConvenio.setNumeroCuotas(listaTbCuotas.size() - 1);//INICIAL
        dataConvenio.setNumConvenio(tbConvenio.getIdCorrConvenios());
        dataConvenio.setDireccionPredio(tbSuministro.getDireccionPredio());
        dataConvenio.setNombreCliente(tbSuministro.getNombreTitularSuministro());
        dataConvenio.setNumInscripcion(tbSuministro.getNumInscripcion());
        dataConvenio.setCod_catastral(tbSuministro.getIdProvincia() + "." + tbSuministro.getIdDistrito() + "." + tbSuministro.getIdSector() + "." + tbSuministro.getIdManzana() + "." + tbSuministro.getLote() + "." + tbSuministro.getSublote());
        dataConvenio.setEstadoSuministro(tbSuministro.getHabilitado() ? "HABILITADO" : "DESHABILITADO");
        dataConvenio.setTipoSuministro(Parametro.getTipoSuministro(tbSuministro.getIdTipoSuministroT()).getDescripcion());
        dataConvenio.setTipoServicio(Parametro.getTipoServicio(tbSuministro.getIdTipoServicioT()).getDescripcion());
        dataConvenio.setEstadoConvenio(estadoConvenio.toTO_ObjetoTipo());
        dataConvenio.setTipoDocumento(tipoDocumento.toTO_ObjetoTipo());
        dataConvenio.setNumeroDocumento(tbCliente.getTbClientePK().getIdCliente());
        dataConvenio.setTipoConvenio(tipoConvenio.toTO_ObjetoTipo());
        dataConvenio.setIdFuenteFinanciamiento(null);
        dataConvenio.setDescFuenteFinanciamiento(null);
        return dataConvenio;
    }

    private void evaluarTbConvenioSuministro(TbConveniosSuministro tbConveniosSuministro) throws ExceptionComercial {
        if (tbConveniosSuministro == null) {
            throw new ExceptionComercial("EL SUMINISTRO NO POSEE NINGUN CONVENIO ACTIVO");
        }
        TbConvenio tbConvenio = tbConveniosSuministro.getTbConvenio();
        if (!tbConvenio.getIdEstadoConvenioT().equals(Parametro.IdEstadoConvenio_ACTIVO.getVal())) {
            throw new ExceptionComercial("EL CONVENIO DEL SUMINISTRO NO ESTA ACTIVO");
        }
    }

    private void asignarMontosCuotasTO_DataConvenio(Session s, List<TbConvenioCuotas> listaTbCuotas, TO_DataConvenio dataConvenio, Long suministro) {
        verlog.debug(listaTbCuotas.toString());

        List<TO_Cuota> listaCuotas = new ArrayList<TO_Cuota>(1);
        OrdenaListas.ordenarTbConvenioCuotas(listaTbCuotas, true);
        BigDecimal montoSaldoTmp = BigDecimal.ZERO;
        BigDecimal montoAmortizado = BigDecimal.ZERO;
        BigDecimal montoCanceladoConvenio = BigDecimal.ZERO;
        BigDecimal montoTotalConvenio = BigDecimal.ZERO;
        for (TbConvenioCuotas tbConvenioCuotas : listaTbCuotas) {
            BigDecimal montoCuota = tbConvenioCuotas.getMonto();
            montoTotalConvenio = montoTotalConvenio.add(montoCuota);
        }
        montoSaldoTmp = montoTotalConvenio;
        for (TbConvenioCuotas tbConvenioCuotas : listaTbCuotas) {
            String reciboCuota = "";
            verlog.debug(tbConvenioCuotas.getMonto() + "-" + tbConvenioCuotas.getIdEstadoCuotaT());
            Parametro estadoCuota = Parametro.getEstadoCuotaConvenio(tbConvenioCuotas.getIdEstadoCuotaT());
            TO_Cuota cuota = new TO_Cuota();
            BigDecimal montoCuota = tbConvenioCuotas.getMonto();
            cuota.setCuotas(montoCuota);
            cuota.setAmortizado(montoAmortizado);
            cuota.setSaldo(montoSaldoTmp);
            cuota.setIgv(BigDecimal.ZERO);
            cuota.setInteres(BigDecimal.ZERO);
            cuota.setNumero(tbConvenioCuotas.getTbConvenioCuotasPK().getNumCuota());
            cuota.setEstadoCuota(estadoCuota.toTO_ObjetoTipo());
            cuota.setInteres(tbConvenioCuotas.getInteres());
            cuota.setEsCuotaInicial(tbConvenioCuotas.getFlagCuotaInicial());
            //aqui se pondrá el recibo de la cuota facturado
            if (estadoCuota.getInt() != 0) {//cuando es 0 pendiente no tiene recibo
                
                reciboCuota = s.createNativeQuery("SELECT * FROM sp_getperiodo_recibo_cuota_convenio(?,?,?)", String.class)
                        .setParameter(1, tbConvenioCuotas.getTbConvenioCuotasPK().getIdCorrConvenios())
                        .setParameter(2, tbConvenioCuotas.getTbConvenioCuotasPK().getNumCuota())
                        .setParameter(3, suministro)
                        .getSingleResult();
            }
            String[] valores = new String[2];
            if (reciboCuota != null && !("").equals(reciboCuota)) {
                valores = reciboCuota.split("=");
            }
            cuota.setRecibo(reciboCuota == null && ("").equals(reciboCuota) ? "" : valores[0]);
            cuota.setEstadoRecibo(reciboCuota == null && ("").equals(reciboCuota) ? "" : valores[1]);
            String mes = Funciones.lpad(String.valueOf(tbConvenioCuotas.getMes()), '0', 2);
            cuota.setFechaVencimiento(mes + "/" + tbConvenioCuotas.getAnio());
            listaCuotas.add(cuota);
            montoSaldoTmp = montoSaldoTmp.subtract(montoCuota);
            montoAmortizado = montoAmortizado.add(montoCuota);
            if (estadoCuota.equals(Parametro.IdEstadoCuotaConvenioT_CANCELADA)) {
                montoCanceladoConvenio = montoCanceladoConvenio.add(montoCuota);
            }
        }

        dataConvenio.setTotal(montoTotalConvenio);
        dataConvenio.setSaldoPendiente(montoTotalConvenio.subtract(montoCanceladoConvenio));
        dataConvenio.setListaCuotas(listaCuotas);
    }

    private void asignarMontosCuotasTO_DataConvenio(List<TbConvenioCuotas> listaTbCuotas, TO_DataConvenio dataConvenio, int cant_cuotas) {
        verlog.debug(listaTbCuotas.toString());
        List<TO_Cuota> listaCuotas = new ArrayList<TO_Cuota>(1);
        List<TbConvenioCuotas> listaTbCuotasAux = new ArrayList<TbConvenioCuotas>();
        OrdenaListas.ordenarTbConvenioCuotas(listaTbCuotas, true);

        listaTbCuotasAux = listaTbCuotas.subList(listaTbCuotas.size() - cant_cuotas, listaTbCuotas.size());
        OrdenaListas.ordenarTbConvenioCuotas(listaTbCuotasAux, true);
        BigDecimal montoSaldoTmp = BigDecimal.ZERO;
        BigDecimal montoAmortizado = BigDecimal.ZERO;
        BigDecimal montoCanceladoConvenio = BigDecimal.ZERO;
        BigDecimal montoTotalConvenio = BigDecimal.ZERO;
        for (TbConvenioCuotas tbConvenioCuotas : listaTbCuotasAux) {
            BigDecimal montoCuota = tbConvenioCuotas.getMonto();
            montoTotalConvenio = montoTotalConvenio.add(montoCuota);
        }
        montoSaldoTmp = montoTotalConvenio;
        int cont = 0;
        for (TbConvenioCuotas tbConvenioCuotas : listaTbCuotasAux) {

            Parametro estadoCuota = Parametro.getEstadoCuotaConvenio(tbConvenioCuotas.getIdEstadoCuotaT());
            TO_Cuota cuota = new TO_Cuota();
            BigDecimal montoCuota = tbConvenioCuotas.getMonto();
            cuota.setCuotas(montoCuota);
            cuota.setAmortizado(montoAmortizado);
            cuota.setSaldo(montoSaldoTmp);
            cuota.setIgv(BigDecimal.ZERO);
            cuota.setInteres(BigDecimal.ZERO);
            cuota.setNumero(tbConvenioCuotas.getTbConvenioCuotasPK().getNumCuota());
            cuota.setEstadoCuota(estadoCuota.toTO_ObjetoTipo());
            cuota.setInteres(tbConvenioCuotas.getInteres());
            String mes = Funciones.lpad(String.valueOf(tbConvenioCuotas.getMes()), '0', 2);
            cuota.setFechaVencimiento(mes + "/" + tbConvenioCuotas.getAnio());
            cont++;
            if (cont == 1) {
                //verlog.debug("fecha inicial" + mes + "/" + tbConvenioCuotas.getAnio());               
            }
            listaCuotas.add(cuota);
            montoSaldoTmp = montoSaldoTmp.subtract(montoCuota);
            montoAmortizado = montoAmortizado.add(montoCuota);
            if (estadoCuota.equals(Parametro.IdEstadoCuotaConvenioT_CANCELADA)) {
                montoCanceladoConvenio = montoCanceladoConvenio.add(montoCuota);
            }
        }

        dataConvenio.setTotal(montoTotalConvenio);
        dataConvenio.setSaldoPendiente(montoTotalConvenio.subtract(montoCanceladoConvenio));
        dataConvenio.setListaCuotas(listaCuotas);
    }

    private void asignarMontosCuotasTO_DataConvenio(List<TbConvenioCuotas> listaTbCuotas, TO_DataConvenio dataConvenio, ConvenioCuota convenioCuota, String periodo_inicial) {
        verlog.debug(listaTbCuotas.toString());
        List<TO_Cuota> listaCuotas = new ArrayList<TO_Cuota>(1);
        List<TbConvenioCuotas> listaTbCuotasAux = new ArrayList<TbConvenioCuotas>();
        listaTbCuotasAux = listaTbCuotas.subList(1, listaTbCuotas.size());
        OrdenaListas.ordenarTbConvenioCuotas(listaTbCuotasAux, true);

        BigDecimal montoSaldoTmp = BigDecimal.ZERO;
        BigDecimal montoAmortizado = BigDecimal.ZERO;
        BigDecimal montoCanceladoConvenio = BigDecimal.ZERO;
        //BigDecimal montoTotalConvenio = BigDecimal.ZERO;
        BigDecimal montoTotalConvenio = convenioCuota.getMontoPlazo();
        BigDecimal montoPlazo = convenioCuota.getMontoPlazo();
        BigDecimal tasaInteres = convenioCuota.getTasaInteresContrato();
        BigDecimal interes;
        BigDecimal amortizacion;
        BigDecimal costoFijo;
        BigDecimal capital;
        capital = montoPlazo;
        montoSaldoTmp = montoTotalConvenio;
        String array_periodo[] = periodo_inicial.split("/");
        int mes_periodo = Integer.parseInt(array_periodo[0]);
        int anio_periodo = Integer.parseInt(array_periodo[1]);
        for (TbConvenioCuotas tbConvenioCuotas : listaTbCuotasAux) {

            interes = capital.multiply(tasaInteres);
            costoFijo = convenioCuota.getCuotaMensual().subtract(interes);
            amortizacion = costoFijo.subtract(interes);
            Parametro estadoCuota = Parametro.getEstadoCuotaConvenio(tbConvenioCuotas.getIdEstadoCuotaT());
            TO_Cuota cuota = new TO_Cuota();
            BigDecimal montoCuota = tbConvenioCuotas.getMonto();
            cuota.setCuotas(amortizacion);
            cuota.setAmortizado(montoAmortizado);
            cuota.setSaldo(montoSaldoTmp);
            cuota.setIgv(BigDecimal.ZERO);

            BigDecimal interesRound;
            interesRound = BigDecimal.valueOf(Utiles_Varios.redondear(interes.doubleValue(), 2));
            cuota.setInteres(interesRound);
            cuota.setNumero(tbConvenioCuotas.getTbConvenioCuotasPK().getNumCuota());
            cuota.setEstadoCuota(estadoCuota.toTO_ObjetoTipo());
            //cuota.setInteres(tbConvenioCuotas.getInteres());
            String mes = Funciones.lpad(String.valueOf(tbConvenioCuotas.getMes()), '0', 2);
            cuota.setFechaVencimiento(Funciones.lpad(String.valueOf(mes_periodo), '0', 2) + "/" + anio_periodo);
            mes_periodo++;
            if (mes_periodo > 12) {
                mes_periodo = 1;
                anio_periodo++;
            }
            listaCuotas.add(cuota);
            montoSaldoTmp = montoSaldoTmp.subtract(montoCuota);
            montoAmortizado = montoAmortizado.add(montoCuota);
            if (estadoCuota.equals(Parametro.IdEstadoCuotaConvenioT_CANCELADA)) {
                montoCanceladoConvenio = montoCanceladoConvenio.add(montoCuota);
            }
            interes = capital.multiply(tasaInteres);
            amortizacion = costoFijo.subtract(capital.subtract(tasaInteres));
            capital = capital.subtract(amortizacion);
        }

        dataConvenio.setTotal(montoTotalConvenio);
        dataConvenio.setSaldoPendiente(montoTotalConvenio.subtract(montoCanceladoConvenio));
        dataConvenio.setListaCuotas(listaCuotas);
    }

    @Override
    public List<mac_TableBeanBinding_Consulta_Cuotas_Convenio> buscarCuotasConvenios(Long id_convenio) throws Exception {
        List<mac_TableBeanBinding_Consulta_Cuotas_Convenio> lista = null;
        Session s = null;
        try {
            s = Sesion.getSesionComercial();

            lista =
            	    s.createNamedQuery("mac_TableBeanBinding_Consulta_Cuotas_Convenio.getConsultarCuotasConvenio", mac_TableBeanBinding_Consulta_Cuotas_Convenio.class)
            	     .setParameter(1, id_convenio)
            	     .list();
            
            
        } catch (Exception e) {

            throw e;
        } finally {
            Sesion.cerrarSession(s);
        }
        return lista;
    }

    @Override
    public ArrayList<String> generarNota_Pago_Adelanto_Convenios(Long id_convenio, Integer cantidad_cuotas) throws Exception {
        List<mac_TableBeanBinding_Consulta_Cuotas_Convenio> lista = null;
        Session s = null;
        int contador = 0;
        BigDecimal sumaCuotas = BigDecimal.ZERO;
        ArrayList<String> notas = new ArrayList<String>();
        TbNota tbNota = null;
        ArrayList<TO_Nota_Detalle> listaCuotasPorBajar = new ArrayList<TO_Nota_Detalle>();
        Transaction tx = null;
        long idConcepto = 0;
        String mensajeConcepto = "";
        try {
            s = Sesion.getSesionComercial();
            tx = s.beginTransaction();
            TbConvenio tbConvenio =
            	    s.createNamedQuery("TbConvenio.findByIdCorrConvenios", TbConvenio.class)
            	     .setParameter("idCorrConvenios", id_convenio)
            	     .getSingleResult();
            
            if(tbConvenio == null){
                throw new ExceptionConvenio("CONVENIO NO ENCONTRADO");
            }
            Parametro param = Parametro.getTipoConvenio(tbConvenio.getIdTipoConvenioT());
            if(param == null){
                throw new ExceptionConvenio("TIPO DE CONVENIO NO ENCONTRADO");
            }
            switch (param) {
                case IdTipoConvenio_POR_DEUDA:
                case IdTipoConvenio_POR_CONEXION_AGUA_DESAGUE:
                case IdTipoConvenio_POR_CONEXION_AGUA:
                case IdTipoConvenio_POR_CONEXION_DESAGUE:
                    idConcepto = Parametro.IdConcepto_CuotaConvenio.getLong();
                    mensajeConcepto = "DE CONVENIO";
                    break;
                case IdTipoConvenio_POR_DECRETO_URGENCIA_036_2020:
                    idConcepto = Parametro.IdConcepto_CuotaFraccionamientoDU.getLong();
                    mensajeConcepto = "DE FRACCIONAMIENTO";
                    break;
                case IdTipoConvenio_POR_ENCARGATURA:
                    idConcepto = Parametro.IdConcepto_FONAVI.getLong();
                    mensajeConcepto = "FONAVI";
                    break;
                default:
                    throw new ExceptionComercial("TIPO DE CONVENIO NO APTO PARA ADELANTAR CUOTAS: " + param.getDescripcion() + ". ");
            }
            
            lista =
            	    s.createNamedQuery("mac_TableBeanBinding_Consulta_Cuotas_Convenio.getConsultarCuotasConvenio", mac_TableBeanBinding_Consulta_Cuotas_Convenio.class)
            	     .setParameter(1, id_convenio)
            	     .list();
            
            
            verlog.debug("cantidad" + lista.size());

            for (mac_TableBeanBinding_Consulta_Cuotas_Convenio cuota : lista) {
                if (cuota.getId_estado_cuota() == Parametro.IdEstadoCuotaConvenioT_PENDIENTE.getInt() && contador < cantidad_cuotas) {
                    sumaCuotas = sumaCuotas.add(BigDecimal.valueOf(cuota.getMonto()));
                    contador++;
                    listaCuotasPorBajar.add(new TO_Nota_Detalle(cuota.getNumero_cuota(), cuota.getMonto()));
                }
            }
            mac_TableBeanBinding_Consulta_Cuotas_Convenio cuotaGuia = lista.get(0);
            final int cantidadMaxCuotasPorNota = servicioParametros.getMaxConveniosPorReciboNota();
            final int cantidadTotalCuotas = listaCuotasPorBajar.size();
            int contadorCuotasEnNota = 0;
            verlog.debug("CUOTAS DEL CONVENIO: " + lista);
            verlog.debug("CUOTAS POR BAJAR CONVENIO: " + listaCuotasPorBajar);
            verlog.debug("CUOTA GUIA: " + cuotaGuia);
            for (int indiceCuota = 0; indiceCuota < cantidadTotalCuotas; indiceCuota++) {
                TO_Nota_Detalle to_nota = listaCuotasPorBajar.get(indiceCuota);
                if (contadorCuotasEnNota == cantidadMaxCuotasPorNota || contadorCuotasEnNota == 0) {
                    sumaCuotas = BigDecimal.ZERO;
                    contadorCuotasEnNota = 0;
                    tbNota = getTbNotaCuotaConvenio(s, cuotaGuia, mensajeConcepto);
                    s.save(tbNota);
                    verlog.debug("NOTA CREADA: " + tbNota);
                    notas.add(tbNota.getNotaSerie() + "-" + tbNota.getNotaCodigo() + "-" + tbNota.getNotaVerificacion());
                }
                sumaCuotas = sumaCuotas.add(BigDecimal.valueOf(to_nota.getMonto()));
                asignarMontoTbNotaCuotaConvenio(tbNota, sumaCuotas);
                s.update(tbNota);
                verlog.debug("NOTA ACTUALIZADA: " + tbNota);
                verlog.debug("**** " + to_nota.getNum_cuota());
                TbNotaDetalleCargos notaDetalleCargos = getNotaDetalleCargosCuotaConvenio(tbNota, to_nota.getNum_cuota(), cuotaGuia.getCant_cuotas(), to_nota.getMonto(), tbConvenio, mensajeConcepto, idConcepto);
                s.save(notaDetalleCargos);
                verlog.debug("CARGO AGREGADO: " + notaDetalleCargos + " NOTA " + notaDetalleCargos.getTbNota());
                if (indiceCuota == (cantidadTotalCuotas - 1) || contadorCuotasEnNota == (cantidadMaxCuotasPorNota - 1)) {
                    TbNotaDetalleCargos notaDetalleCargosRedondeo = getNotaDetalleCargosRedondeoCuotaConvenio(tbNota);
                    s.save(notaDetalleCargosRedondeo);
                    verlog.debug("REDONDEO AGREGADO: " + notaDetalleCargosRedondeo);
                }
                contadorCuotasEnNota++;
            }

            s.flush();
            s.clear();
            tx.commit();
        } catch (Exception e) {
            if (tx != null) {
                tx.rollback();
            }
            throw e;
        } finally {
            Sesion.cerrarSession(s);
        }
        return notas;
    }

    private TbNota getTbNotaCuotaConvenio(Session s, mac_TableBeanBinding_Consulta_Cuotas_Convenio cuota0, String mensajeConcepto) {
        TbNota tbNota = new TbNota();
        tbNota.setFechaEmision(Calendar.getInstance().getTime());
        tbNota.setFechaVencimiento(Calendar.getInstance().getTime());
        tbNota.setIdCliente(cuota0.getId_cliente());
        tbNota.setIdDistrito(cuota0.getDistrito());
        tbNota.setIdEstadoNotaT(Short.parseShort(Parametro.IdEstadoPagoRF_PENDIENTE.getVal()));
        tbNota.setIdProvincia(cuota0.getProvincia());
        tbNota.setIdTipoDocumentoT(cuota0.getId_tipo_documento());
        tbNota.setIdTipoNota(Short.parseShort(Parametro.IdTipoNotaT_PAGO.getVal()));
        tbNota.setIdUsuarioGeneracion(servicioUsuario.getDniUsuario());
        tbNota.setMensajeAviso("CANCELE A LA BREVEDAD POSIBLE SU NOTA DE PAGO");
        tbNota.setMensajeBasico("PAGO ADELANTADO DE CUOTAS "+mensajeConcepto);
        tbNota.setMensajeDirigido("CANCELE A LA BREVEDA POSIBLE SU NOTA DE PAGO");
        tbNota.setMensajeEspecial("PAGO ADELANTADO DE CUOTAS "+mensajeConcepto);

        tbNota.setNumInscripcion(cuota0.getInscripcion());
        tbNota.setNombreCompletoCliente(cuota0.getNombre());
        tbNota.setNumSolicitud(Long.valueOf(0));
        tbNota.setDireccionCompleta(cuota0.getDireccion());

        tbNota.setNotaCodigo(administrarReciboDAOLocal.getSiguienteCodNotaPago(s));
        tbNota.setNotaSerie(servicioParametros.getSerie_nota_pago());
        tbNota.setNotaVerificacion(administrarReciboDAOLocal.getCodigoVerificacionNota());

        ImporteDetalle id = new ImporteDetalle(1, BigDecimal.ZERO, false);
        BigDecimal igv = BigDecimal.ZERO.setScale(2);
        ImporteIGVMontoTotal iigvmt = ImporteIGVMontoTotal.calcularMontos(id, igv);
        tbNota.setMontoPendiente(iigvmt.getMontoBruto());
        tbNota.setIgvUtilizado(iigvmt.getIGV().toString());
        tbNota.setIgvCalculado(iigvmt.getMontoIGV());
        tbNota.setTotalNota(iigvmt.getMontoTotal());
        tbNota.setTotalPagoUsuario(iigvmt.getMontoTotalPago());
        tbNota.setRedondeo(iigvmt.getRedondeo());
        tbNota.setFlagResponsabilidadPago(Boolean.FALSE);
        return tbNota;
    }

    private void asignarMontoTbNotaCuotaConvenio(TbNota tbNota, BigDecimal sumaCuotas) {
        ImporteDetalle id = new ImporteDetalle(1, sumaCuotas, false);
        BigDecimal igv = BigDecimal.ZERO.setScale(2);
        ImporteIGVMontoTotal iigvmt = ImporteIGVMontoTotal.calcularMontos(id, igv);
        tbNota.setMontoPendiente(iigvmt.getMontoBruto());
        tbNota.setIgvUtilizado(iigvmt.getIGV().toString());
        tbNota.setIgvCalculado(iigvmt.getMontoIGV());
        tbNota.setTotalNota(iigvmt.getMontoTotal());
        tbNota.setTotalPagoUsuario(iigvmt.getMontoTotalPago());
        tbNota.setRedondeo(iigvmt.getRedondeo());
    }

    private TbNotaDetalleCargos getNotaDetalleCargosCuotaConvenio(TbNota tbNota, Integer numeroCuota, Integer totalCuotas, double monto, TbConvenio tbConvenio, String mensajeConcepto, long idConcepto) {
        TbNotaDetalleCargos notaDetalleCargos = new TbNotaDetalleCargos();        
        notaDetalleCargos.setConceptoCargo("CUOTA N° " + numeroCuota + " " + mensajeConcepto + " " + tbConvenio.getIdCorrConvenios());
        notaDetalleCargos.setImponible(true);
        notaDetalleCargos.setMontoCargado(new BigDecimal(monto));
        notaDetalleCargos.setNumCuota(numeroCuota);
        notaDetalleCargos.setTbNota(tbNota);
        notaDetalleCargos.setTbConceptos(new TbConceptos(idConcepto));
        notaDetalleCargos.setTbConvenio(tbConvenio);
        notaDetalleCargos.setTotalCuotas(totalCuotas);
        return notaDetalleCargos;
    }

    private TbNotaDetalleCargos getNotaDetalleCargosRedondeoCuotaConvenio(TbNota tbNota) {
        TbNotaDetalleCargos notaDetalleCargos = new TbNotaDetalleCargos();
        Parametro paramRedondeo = Parametro.IdConcepto_REDONDEO;
        notaDetalleCargos.setConceptoCargo(paramRedondeo.getDescripcion());
        notaDetalleCargos.setImponible(false);
        notaDetalleCargos.setMontoCargado(tbNota.getRedondeo());
        notaDetalleCargos.setNumCuota(null);
        notaDetalleCargos.setTbNota(tbNota);
        notaDetalleCargos.setTbConceptos(new TbConceptos((long) paramRedondeo.getInt()));
        notaDetalleCargos.setTbConvenio(null);
        notaDetalleCargos.setTotalCuotas(null);
        return notaDetalleCargos;
    }

    @Override
    public List<TbConveniosSuministro> buscarConvenio_NumInscripcion(long numIncripcion) throws Exception {
        List<TbConveniosSuministro> listaConveniosSuministro = null;
        Session s = null;
        try {
            s = Sesion.getSesionComercial();
            listaConveniosSuministro = tbConveniosSuministroFacadeLocal.buscarConvenio_NumInscripcion(s, numIncripcion);
        } catch (Exception e) {
            throw e;
        } finally {
            Sesion.cerrarSession(s);
        }
        return listaConveniosSuministro;

    }

    @Override
    public List<TO_Convenio> buscarConvenioPorNumInscripcion(long numIncripcion) throws Exception {
        List<TbConveniosSuministro> listaConveniosSuministro = null;
        List<TO_Convenio> listaConvenioSuministroTO = null;
        Session s = null;
        try {
            s = Sesion.getSesionComercial();
            listaConveniosSuministro = tbConveniosSuministroFacadeLocal.buscarConvenio_NumInscripcion(s, numIncripcion);
            if (listaConveniosSuministro != null) {
                listaConvenioSuministroTO = new ArrayList<TO_Convenio>(1);
                for (TbConveniosSuministro tbConveniosSuministro : listaConveniosSuministro) {
                    TbConvenio tbConvenio = tbConveniosSuministro.getTbConvenio();
                    TO_Convenio dataConvenio = Utiles_Convert_Entidad_TO.convierteConvenioATO(tbConvenio);
                    listaConvenioSuministroTO.add(dataConvenio);
                }
            }
        } catch (Exception e) {
            throw e;
        } finally {
            Sesion.cerrarSession(s);
        }
        return listaConvenioSuministroTO;

    }

    @Override
    public List<mac_TableBeanBinding_buscarConvenio> buscarConvenioNombreDireccionPaginado(String nombre, String direccion, int numRegistrosDevolver, int inicioPaginaActual) throws Exception {
        List<mac_TableBeanBinding_buscarConvenio> listaConvenios = null;
        Session s = null;
        try {
            s = Sesion.getSesionComercial();
            listaConvenios = this.consultaMACDAOLocal.buscarConvenioNombreDireccionPaginado(s, nombre, direccion, numRegistrosDevolver, inicioPaginaActual);
        } catch (Exception e) {
            throw e;
        } finally {
            Sesion.cerrarSession(s);
        }
        return listaConvenios;
    }

    @Override
    public List<mac_TableBeanBinding_buscarConvenio> buscarConvenioNumIncripcionPaginado(long numInscripcion, int numRegistrosDevolver, int inicioPaginaActual) throws Exception {
        List<mac_TableBeanBinding_buscarConvenio> listaConvenios = null;
        Session s = null;
        try {
            s = Sesion.getSesionComercial();
            listaConvenios = this.consultaMACDAOLocal.buscarConvenioNumIncripcionPaginado(s, numInscripcion, numRegistrosDevolver, inicioPaginaActual);
        } catch (Exception e) {
            throw e;
        } finally {
            Sesion.cerrarSession(s);
        }
        return listaConvenios;
    }

    @Override
    public List<mac_TableBeanBinding_buscarConvenio> buscarConvenioNumeroDocumentoTitularSuministroPaginado(String idTipoDocumento, String numDocumento, int numRegistroDevolver, int inicioPaginaActual) throws Exception {
        List<mac_TableBeanBinding_buscarConvenio> listaConvenios = null;
        Session s = null;
        try {
            s = Sesion.getSesionComercial();
            listaConvenios = this.consultaMACDAOLocal.buscarConvenioNumeroDocumentoTitularSuministroPaginado(s, idTipoDocumento, numDocumento, numRegistroDevolver, inicioPaginaActual);
        } catch (Exception e) {
            throw e;
        } finally {
            Sesion.cerrarSession(s);
        }
        return listaConvenios;
    }

    private Boolean tienePagosConvenioAAnular(TbConvenio tbConvenio) {
        Parametro conceptoCtaCte = null;
        Collection<TbConvenioCuotas> tbConvenioCuotasCollection = tbConvenio.getTbConvenioCuotasCollection();
        forCC:
        for (TbConvenioCuotas tbConvenioCuotas : tbConvenioCuotasCollection) {
            Parametro estadoCuotaConvenio = Parametro.getEstadoCuotaConvenio(tbConvenioCuotas.getIdEstadoCuotaT());
            switchCC:
            switch (estadoCuotaConvenio) {//HAY AL MENOS UNA CUOTA FACTURADA O CANCELADA
//                case IdEstadoCuotaConvenioT_FACTURADA:
                case IdEstadoCuotaConvenioT_CANCELADA:
                    conceptoCtaCte = Parametro.IdConceptoCTACTE_ANULACION_CONVENIO_POR_REFINANCIAMIENTO;
                    break forCC;
            }
        }
        return conceptoCtaCte != null;
    }

    private void validarSuministroExcedeNumMaxConveniosPorDeuda(Session s, Long numInscripcion) {
        List<TbConveniosSuministro> listaConvenios = tbConveniosSuministroFacadeLocal.buscarConvenio_NumInscripcion(s, numInscripcion);
        int numConveniosDeuda = 0;
        int numeroMaximoConveniosDeuda = servicioParametros.getMaxConveniosDeuda();
        int anioActual = new Fecha().getAnio();
        Parametro estadoConvenioT;
        for (TbConveniosSuministro cs : listaConvenios) {
            TbConvenio tbConvenio = cs.getTbConvenio();
            if (tbConvenio != null) {
                if (convenioEsDeAnioActual(anioActual, tbConvenio)) {
                    if (Parametro.IdTipoConvenio_POR_DEUDA.compare(tbConvenio.getIdTipoConvenioT())) {
                        estadoConvenioT = Parametro.getEstadoConvenio(tbConvenio.getIdEstadoConvenioT());
                        switch (estadoConvenioT) {
                            case IdEstadoConvenio_ACTIVO:
                                numConveniosDeuda++;
                                break;
                            case IdEstadoConvenio_ANULADO:
                                if (!Parametro.IdMotivoAnulacionConvenio_ERROR_OPERARIO.compare(tbConvenio.getIdMotivoAnulacionConvenioT()) && !Parametro.IdMotivoAnulacionConvenio_AUTOMATICO_POR_CIERRE_DIARIO.compare(tbConvenio.getIdMotivoAnulacionConvenioT())) {
                                    numConveniosDeuda++;
                                }
                                break;
                            case IdEstadoConvenio_CONCLUIDO:
                                break;
                        }
                    }
                }
            }
            if (numConveniosDeuda == numeroMaximoConveniosDeuda) {
                throw new ExceptionConvenio("EL SUMINISTRO " + String.format("%08d", numInscripcion) + " YA ALCANZ&Oacute; EL N&Uacute;MERO M&Aacute;XIMO DE CONVENIOS POR DEUDA AL A&Ntilde;O. N&Uacute;MERO M&Aacute;XIMO DE CONVENIOS " + numeroMaximoConveniosDeuda + ".");
            }
        }
    }

    @Override
    public RespuestaData getListaCategoriasSuministro(long numInscripcion) throws RuntimeException {
        Session session = null;
        RespuestaData rptaConvenioSuministro = null;
        try {
            session = Sesion.getSesionComercial();
            TbSuministro tbSuministro = administrarSuministroDAOLocal.buscarSuministro_L(session, numInscripcion);

            List<TO_ObjetoTipo> tOCategoriasSuministro = getTOCategoriasSuministro(tbSuministro);
            rptaConvenioSuministro = new RespuestaData();
            rptaConvenioSuministro.setListCategorias(tOCategoriasSuministro);
        } catch (RuntimeException e) {
            throw e;
        } finally {
            Sesion.cerrarSession(session);
        }
        return rptaConvenioSuministro;
    }

    @Override
    public RespuestaData verificarDisponibilidadRefinanciamientoConvenio(long numInscripcion, int idTipoConvenio) throws Exception {
        Parametro tipoConvenio = Parametro.getTipoConvenio(String.valueOf(idTipoConvenio));
        switch (tipoConvenio) {
            case IdTipoConvenio_POR_DEUDA:
                return verificarDisponibilidadRefinanciamientoConvenio_POR_DEUDA(numInscripcion);
            case IdTipoConvenio_POR_CONEXION_AGUA:
            case IdTipoConvenio_POR_CONEXION_DESAGUE:
            case IdTipoConvenio_POR_CONEXION_AGUA_DESAGUE:
            case IdTipoConvenio_POR_ENCARGATURA:
            default:
                throw new RuntimeException("LOGICA PARA CONVENIO " + tipoConvenio.getDescripcion() + " NO DEFINIDO");
        }
    }   

    private void verificarSuministroPuedeRefinanciar(Session s, TbSuministro tbSuministro) throws Exception {
        bussinessSuministroLocal.verificarSuministro(tbSuministro);
        servicioUsuario.verificarUsuarioProvDist(tbSuministro.getIdProvincia(), tbSuministro.getIdDistrito());
        validarSuministroExcedeNumMaxConveniosPorDeuda(s, tbSuministro.getNumInscripcion());
        List<TbReciboFacturacion> recibosEnReclamo = convenioDaoLocal.buscarRecibosFacturacionPorEstado(s, tbSuministro.getNumInscripcion(), Parametro.IdEstadoPagoRF_RECLAMO);
        tieneReciboEnReclamo(null);//Referencia Memorando N° 286 - 2019
    }

    private Boolean convenioEsDeAnioActual(int anioActual, TbConvenio tbConvenio) {
        int anioConvenio = new Fecha(tbConvenio.getFechaCelebracion()).getAnio();
        return anioActual == anioConvenio;
    }
    
    private BigDecimal getTotalDeudaRefinanciarConvenio(List<TO_ReciboFacturacion> listRecibos, List<TableBeanBinding_ConveniosSuministro> listaConvenios) {
        BigDecimal totalDeuda = BigDecimal.ZERO;
        if(listRecibos != null && !listRecibos.isEmpty()){
            for(TO_ReciboFacturacion recibo:listRecibos){
                totalDeuda = totalDeuda.add(recibo.getMontoPendiente());
            }
        }
        if (listaConvenios != null && !listaConvenios.isEmpty()) {
            for(TableBeanBinding_ConveniosSuministro conv:listaConvenios) {
                totalDeuda = totalDeuda.add(conv.getMontoPendiente());
            }
        }
        return totalDeuda;
    }    

    private void registrarComportamientoComercialRegistroResolucionSunass(Session s, TbRecursoApelacionResolucionSunass tbRecursoApelacionResolucionSunass) throws Exception {
        // REGISTRANDO COMPORTAMIENTO COMERCIAL REGISTRO RESOLUCIÓN SUNASS
        if(tbRecursoApelacionResolucionSunass.getTbRecursoApelacion().getTbReclamo().getTbSuministro() != null){
            TbComportamientoComercial comportamientoComercial = new TbComportamientoComercial();
            TbRecursoApelacion tbRecursoApelacion = tbRecursoApelacionResolucionSunass.getTbRecursoApelacion();   
            comportamientoComercial.setDescripcion("REGISTRO DE RESOLUCIÓN SUNASS DE RECLAMO N° " + tbRecursoApelacion.getTbReclamo().getIdCorrReclamo() + " POR USUARIO " + servicioUsuario.getDniUsuario() + " - " + servicioUsuario.getUsuarioLogueado());
            comportamientoComercial.setFechaProceso(new Fecha().getDate());
            comportamientoComercial.setIdTipoAnexo(Parametro.IdAnexo_RESOLUCION_SUNASS.getVal());
            comportamientoComercial.setNumAnexo("" + String.format("%1$04d", Integer.valueOf(tbRecursoApelacionResolucionSunass.getRsNumero())) + '-' + tbRecursoApelacionResolucionSunass.getRsAnio());
            comportamientoComercial.setTbSuministro(tbRecursoApelacion.getTbReclamo().getTbSuministro());
            s.save(comportamientoComercial);
        }        
    }

    private void derivarRecursoApelacionRegistroResolucionSunass(Session s, TbRecursoApelacion tbRecursoApelacion, String idTipoSalaT, Boolean poseeArticuloFundado) {
        Date fecha = Calendar.getInstance().getTime();
        TbRecursoApelacionResolucionSunass tbRecursoApelacionResolucionSunass = tbRecursoApelacion.getTbRecursoApelacionResolucionSunass();        
        TbSeguimientoRecursoApelacion tbSeguimientoRecursoApelacion = new TbSeguimientoRecursoApelacion();
        TbSeguimientoRecursoApelacion tbSeguimientoRecursoApelacionUltimo = tbReclamoFacadeLocal.buscarUltimoSeguimientoRecursoApelacion(s, tbRecursoApelacion.getIdCorrRecursoApelacion());        
        String numResSunass = String.format("%1$04d", Integer.valueOf(tbRecursoApelacionResolucionSunass.getRsNumero())) + '-' + tbRecursoApelacionResolucionSunass.getRsAnio();
        String tareaSiguiente = poseeArticuloFundado ? "LA RESOLUCIÓN SUNASS POSEE ARTÍCULO(S) FUNDADO(S). REGISTRAR SOLICITUD DE APLICACIÓN." : "ARCHIVAR APELACIÓN.";        
        String tipoSala = " SALA " + Parametro.getTipoSala(idTipoSalaT).getDescripcion();
        tbSeguimientoRecursoApelacion.setTbRecursoApelacion(tbRecursoApelacion);
        tbSeguimientoRecursoApelacion.setFechaTareaRealizada(fecha);
        tbSeguimientoRecursoApelacion.setIdAreaActualT(tbSeguimientoRecursoApelacionUltimo.getIdAreaSiguienteT());
        tbSeguimientoRecursoApelacion.setTareaAreaActual("SE REGISTRÓ RESOLUCIÓN DE SUNASS N° " + numResSunass + tipoSala + ", DE APELACIÓN N° " + tbRecursoApelacion.getIdCorrRecursoApelacion() + ", DE RECLAMO N° " + tbRecursoApelacion.getTbReclamo().getIdCorrReclamo());
        tbSeguimientoRecursoApelacion.setIdAreaSiguienteT(Parametro.IdArea_COMERCIALIZACION.getVal());
        tbSeguimientoRecursoApelacion.setTareaAreaSiguiente(tareaSiguiente + ". (DERIVACIÓN AUTOMÁTICA)");
        tbSeguimientoRecursoApelacion.setFechaSeguimiento(fecha);
        tbSeguimientoRecursoApelacion.setIdUsuario(Parametro.idUsuarioSistema_USUARIO_SISTEMA_1.getVal());
        s.save(tbSeguimientoRecursoApelacion);
        s.flush();
        tbRecursoApelacion.setNumSeguimientoUlt(tbSeguimientoRecursoApelacion.getIdCorrSeguimientoRecursoApelacion().intValue());
        tbRecursoApelacion.setFechaSeguimientoUlt(fecha);
        s.update(tbRecursoApelacion);
        s.flush();
        //}        
    }

    @Override
    public TO_SimuladorConvenio generarSimulacionCuotasConvenio(BigDecimal cuotaInicial, BigDecimal saldoFinanciar, BigDecimal numCuotas, BigDecimal cuotaFija, BigDecimal tasa, Long numSuministro) throws Exception {
        Session session = null;
        TO_SimuladorConvenio to_SimuladorConvenio = new TO_SimuladorConvenio();
        List<SimulacionConvenio> lista = new ArrayList<SimulacionConvenio>();
        try {
            if(numSuministro != null) {
                session = Sesion.getSesionComercial();
                TbSuministro tbSuministro = administrarSuministroDAOLocal.buscarSuministro_L(session, numSuministro);
                verificarSuministroPuedeRefinanciar(session, tbSuministro);
                Parametro param = Parametro.getCategoria(String.valueOf(tbSuministro.getIdCorrCategoria()));
                if(param == null) {
                    throw new ExceptionComercial("SUMINISTRO NO TIENE CATEGORÍA DEFINIDA");
                }
                switch (param) {
                    case IdCategoria_DOMESTICA_I:
                    case IdCategoria_DOMESTICA_II:
                    case IdCategoria_SOCIAL:
                    case IdCategoria_COMERCIAL:
                        to_SimuladorConvenio.setNumSuministro(numSuministro);
                        to_SimuladorConvenio.setMontoInteresMoratorioCalculadoSuministro(this.administrarSuministroDAOLocal.montoInteresMoratorioCalculadoSuministro(session, numSuministro));
                        to_SimuladorConvenio.setMontoInteresMoratorioIncluidoSuministro(this.administrarSuministroDAOLocal.montoInteresMoratorioIncluidoSuministro(session, numSuministro));
                        break;
                }
            }
            
            SimulacionConvenio sc = new SimulacionConvenio();
            sc.setNum_cuota("CUOTA INICIAL");
            Fecha fecha = new Fecha();
            sc.setId("000");
            sc.setPeriodo(String.format("%02d", (fecha.getMes() + 1)) + "/" + fecha.getAnio());
            sc.setCapital(cuotaInicial);
            sc.setIntereses(new BigDecimal(0).setScale(2));
            sc.setMoraCalculada(new BigDecimal(0).setScale(2));
            sc.setMoraIncluida(new BigDecimal(0).setScale(2));
            sc.setTotal_cuota(cuotaInicial);
            lista.add(sc);
            BigDecimal capital = saldoFinanciar;
            BigDecimal sumCapital = new BigDecimal(0);
            BigDecimal montoMoraCalculada = to_SimuladorConvenio.getMontoInteresMoratorioCalculadoSuministro() != null ? to_SimuladorConvenio.getMontoInteresMoratorioCalculadoSuministro() : BigDecimal.ZERO;
            BigDecimal montoMoraIncluida = to_SimuladorConvenio.getMontoInteresMoratorioIncluidoSuministro() != null ? to_SimuladorConvenio.getMontoInteresMoratorioIncluidoSuministro() : BigDecimal.ZERO;
            BigDecimal montoCuotaMoraCalculada = montoMoraCalculada.divide(BigDecimal.valueOf(numCuotas.intValue()), RoundingMode.HALF_EVEN);
            BigDecimal montoCuotaMoraIncluida = montoMoraIncluida.divide(BigDecimal.valueOf(numCuotas.intValue()), RoundingMode.HALF_EVEN);
            BigDecimal saldoMontoMoraCalculada = montoMoraCalculada;
            BigDecimal saldoMontoMoraIncluida = montoMoraIncluida;
            for (int i = 0; i < numCuotas.intValue(); i++) {
                sc = new SimulacionConvenio();
                sc.setId(String.format("%03d", (i + 1)));
    //            System.out.println("ID = " + sc.getId());
                sc.setNum_cuota("CUOTA " + (i + 1));
                fecha = new Fecha(fecha.sumarMesesFecha(fecha.getDate(), 1));
                sc.setPeriodo(String.format("%02d", (fecha.getMes() + 1)) + "/" + fecha.getAnio());
                if (i == (numCuotas.intValue() - 1)) {
                    sc.setCapital((saldoFinanciar.subtract(sumCapital)).setScale(2, RoundingMode.HALF_UP));
                    sc.setIntereses((capital.multiply(tasa)).setScale(2, RoundingMode.HALF_UP));
                    sc.setTotal_cuota((sc.getCapital().add(sc.getIntereses())).setScale(2, RoundingMode.HALF_UP));
                } else {
                    sc.setIntereses((capital.multiply(tasa)).setScale(2, RoundingMode.HALF_UP));
                    sc.setTotal_cuota(cuotaFija.setScale(2, RoundingMode.HALF_UP));
                    sc.setCapital((sc.getTotal_cuota().subtract(sc.getIntereses())).setScale(2, RoundingMode.HALF_UP));
                }
                //ASIGNANDO MONTO CUOTA MORA CALCULADA
                if(saldoMontoMoraCalculada.compareTo(montoCuotaMoraCalculada) >= 0 && i != (numCuotas.intValue() - 1)) {
                    sc.setMoraCalculada(montoCuotaMoraCalculada);
                } else {
                    if(saldoMontoMoraCalculada.compareTo(BigDecimal.ZERO) > 0) {
                        sc.setMoraCalculada(saldoMontoMoraCalculada);
                    } else {
                        sc.setMoraCalculada(BigDecimal.ZERO.setScale(2));
                    }
                }
                sc.setTotal_cuota(sc.getTotal_cuota().add(sc.getMoraCalculada()));
                saldoMontoMoraCalculada = saldoMontoMoraCalculada.subtract(montoCuotaMoraCalculada);
                //ASIGNANDO MONTO CUOTA MORA INCLUIDA
                if(saldoMontoMoraIncluida.compareTo(montoCuotaMoraIncluida) >= 0 && i != (numCuotas.intValue() - 1)) {
                    sc.setMoraIncluida(montoCuotaMoraIncluida);
                } else {
                    if(saldoMontoMoraIncluida.compareTo(BigDecimal.ZERO) > 0) {
                        sc.setMoraIncluida(saldoMontoMoraIncluida);
                    } else {
                        sc.setMoraIncluida(BigDecimal.ZERO.setScale(2));
                    }
                }
                sc.setTotal_cuota(sc.getTotal_cuota().add(sc.getMoraIncluida()));
                saldoMontoMoraIncluida = saldoMontoMoraIncluida.subtract(montoCuotaMoraIncluida);
                
                capital = capital.subtract(sc.getCapital());
                sumCapital = sumCapital.add(sc.getCapital());
                lista.add(sc);
            }
            to_SimuladorConvenio.setListaSimulacionConvenio(lista);
        } catch (RuntimeException e) {  
            throw e;
        } finally {
            Sesion.cerrarSession(session);
        }
        
        return to_SimuladorConvenio;
    }

    @Override
    public TO_ConveniosPorSuministroCliente obtenerConveniosPorSuministroCliente(long numInscripcion) throws ExceptionComercial, RuntimeException {
        Session s = null;
        TO_ConveniosPorSuministroCliente conveniosPorSuministro = null;
        try {
            s = Sesion.getSesionComercial();
            TbSuministro tbSuministro = administrarSuministroDAOLocal.buscarSuministroL(s, numInscripcion);
            if (tbSuministro == null) {
                throw new ExceptionComercial("SUMINISTRO NO EXISTE");
            }
            servicioUsuario.verificarUsuarioProvDist(tbSuministro.getIdProvincia(), tbSuministro.getIdDistrito());
            List<TbConveniosSuministro> listaTbConveniosSuministros = tbConveniosSuministroFacadeLocal.buscarConvenio_NumInscripcion(s, numInscripcion);
            TO_Cliente tbCliente = getClientePropietarioSuministro(s, numInscripcion);
            conveniosPorSuministro = new TO_ConveniosPorSuministroCliente();
            conveniosPorSuministro.setNumInscripcion(tbSuministro.getNumInscripcion());
            conveniosPorSuministro.setCliente(tbCliente);
            conveniosPorSuministro.setDireccionPredio(tbSuministro.getDireccionPredio());
            conveniosPorSuministro.setNombreCliente(tbSuministro.getNombreTitularSuministro());
            conveniosPorSuministro.setHabilitado(tbSuministro.getHabilitado());
            conveniosPorSuministro.setServicios(Parametro.getTipoServicio(tbSuministro.getIdTipoServicioT()).getDescripcion());
            //agregar numero de meses
            ArrayList<TO_Convenio> listDataConvenios = new ArrayList<TO_Convenio>(1);
            for (TbConveniosSuministro tbConveniosSuministro : listaTbConveniosSuministros) {

                TbConvenio tbConvenio = tbConveniosSuministro.getTbConvenio();
                String fechaCelebracion = tbConvenio.getFechaCelebracion() == null ? "" : new Fecha(tbConvenio.getFechaCelebracion()).getFecha();
                String fechaTermino = tbConvenio.getFechaTermino() == null ? "" : new Fecha(tbConvenio.getFechaTermino()).getFecha();
                Long idCorrConvenios = tbConvenio.getIdCorrConvenios();
                String idEstadoConvenioT = tbConvenio.getIdEstadoConvenioT();
                String idTipoConvenioT = tbConvenio.getIdTipoConvenioT();
                Parametro tipoConvenio = Parametro.getTipoConvenio(idTipoConvenioT);
                Parametro estadoConvenio = Parametro.getEstadoConvenio(idEstadoConvenioT);

                if (idEstadoConvenioT.equals(Parametro.IdEstadoConvenio_ACTIVO.getVal()) || idEstadoConvenioT.equals(Parametro.IdEstadoConvenio_SUSPENDIDO.getVal())) {
                    if (idEstadoConvenioT.equals(Parametro.IdEstadoConvenio_ACTIVO.getVal())) { // está activo
                        boolean cuotasPendientes = false;
                        for (TbConvenioCuotas tbConvenioCuotas : tbConvenio.getTbConvenioCuotasCollection()) {
                            if (tbConvenioCuotas.getIdEstadoCuotaT().equals(Parametro.IdEstadoCuotaConvenioT_PENDIENTE.getVal())) {
                                cuotasPendientes = true;
                                break;
                            }
                        }
                        if (cuotasPendientes) {
                            TO_Convenio dataConvenio = new TO_Convenio();
                            dataConvenio.setIdCorrConvenios(idCorrConvenios);
                            dataConvenio.setFechaCelebracion(fechaCelebracion);
                            dataConvenio.setFechaTermino(fechaTermino);
                            dataConvenio.setIdEstadoConvenioT(idEstadoConvenioT);
                            dataConvenio.setIdTipoConvenioT(idTipoConvenioT);
                            dataConvenio.setTipoConvenioT(tipoConvenio.getDescripcion());
                            dataConvenio.setEstadoConvenioT(estadoConvenio.getDescripcion());
                            dataConvenio.setCantMeses(0);
                            //dataConvenio.setFechaSuspension("");
                            listDataConvenios.add(dataConvenio);
                        }
                    } else {//Esta suspendido
                        TO_Convenio dataConvenio = new TO_Convenio();
                        dataConvenio.setIdCorrConvenios(idCorrConvenios);
                        dataConvenio.setFechaCelebracion(fechaCelebracion);
                        dataConvenio.setFechaTermino(fechaTermino);
                        dataConvenio.setIdEstadoConvenioT(idEstadoConvenioT);
                        dataConvenio.setIdTipoConvenioT(idTipoConvenioT);
                        dataConvenio.setTipoConvenioT(tipoConvenio.getDescripcion());
                        dataConvenio.setEstadoConvenioT(estadoConvenio.getDescripcion());
                        
                        
                        CriteriaBuilder cb = s.getCriteriaBuilder();
                        CriteriaQuery<TbConvenioSuspendido> cq = cb.createQuery(TbConvenioSuspendido.class);
                        Root<TbConvenioSuspendido> root = cq.from(TbConvenioSuspendido.class);
                        cq.select(root).where(cb.equal(root.get("tbConvenio"), tbConvenio));
                        TbConvenioSuspendido tbConvenioSuspendido = s.createQuery(cq).uniqueResultOptional().orElse(null);
                        
                        
                        dataConvenio.setCantMeses(tbConvenioSuspendido.getNumeroMeses());
                        dataConvenio.setFechaSuspension(new Fecha(tbConvenioSuspendido.getFechaSuspension()).getFecha());
                        listDataConvenios.add(dataConvenio);
                    }
                }
            }
            conveniosPorSuministro.setListaDataConvenio(listDataConvenios);

        } finally {
            Sesion.cerrarSession(s);
        }
        return conveniosPorSuministro;
    }

    @Override
    public void guardarSuspensionDeConvenio(TbConvenioSuspendido tbConvenioAplazado) throws Exception {
        Session s = null;
        Transaction transaccion = null;
        try {
            s = Sesion.getSesionComercial();
            transaccion = s.beginTransaction();
            transaccion.begin();

            
            
            CriteriaBuilder cb = s.getCriteriaBuilder();
            CriteriaQuery<TbConvenio> cq = cb.createQuery(TbConvenio.class);
            Root<TbConvenio> root = cq.from(TbConvenio.class);
            cq.select(root).where(
                cb.equal(root.get("idCorrConvenios"), tbConvenioAplazado.getTbConvenio().getIdCorrConvenios())
            );
            TbConvenio tbConvenio = s.createQuery(cq).uniqueResultOptional().orElse(null);
            
            
            tbConvenio.setIdEstadoConvenioT(Parametro.IdEstadoConvenio_SUSPENDIDO.getVal());
            s.merge(tbConvenio);
            s.flush();
            s.persist(tbConvenioAplazado);
            s.flush();

            TbComportamientoComercial comportamientoComercial = new TbComportamientoComercial();
            comportamientoComercial.setDescripcion("SUSPENSIÓN DE CONVENIO " + tbConvenio.getIdCorrConvenios() + " (" + tbConvenioAplazado.getNumeroMeses() + (tbConvenioAplazado.getNumeroMeses() > 1 ? " MESES )" : " MES )") + " POR USUARIO " + servicioUsuario.getDniUsuario() + " - " + servicioUsuario.getUsuarioLogueado());
            comportamientoComercial.setFechaProceso(Calendar.getInstance().getTime());
            comportamientoComercial.setIdTipoAnexo(Parametro.IdAnexo_SUSPENSION_CONVENIO.getVal());
            comportamientoComercial.setNumAnexo("" + tbConvenio.getIdCorrConvenios());
            comportamientoComercial.setIdUsuarioRegistro(servicioUsuario.getDniUsuario());
            TbSuministro tbSuministro = s.createNamedQuery("TbSuministro.findByNumInscripcion", TbSuministro.class)
            	    .setParameter("numInscripcion", tbConvenio.getNumInscripcion())
            	    .uniqueResultOptional()
            	    .orElse(null);
            
            
            comportamientoComercial.setTbSuministro(tbSuministro);
            s.persist(comportamientoComercial);
            s.flush();

            transaccion.commit();
        } catch (Exception e) {
            if (transaccion != null) {
                transaccion.rollback();
            }
            throw e;
        } finally {
            Sesion.cerrarSession(s);
        }
    }
    
    private RespuestaData verificarDisponibilidadRefinanciamientoConvenio_POR_DEUDA(long numInscripcion) throws Exception{        
        Session session = null;
        RespuestaData respuestaData = null;
        boolean tieneConvenios;
        try {            
            session = Sesion.getSesionComercial();
            TbSuministro tbSuministro = administrarSuministroDAOLocal.buscarSuministro_L(session, numInscripcion);
            verificarSuministroPuedeRefinanciar(session, tbSuministro);
            List<TbReciboFacturacion> recibos = convenioDaoLocal.buscarRecibosFacturacionPorEstado(session, numInscripcion, Parametro.IdEstadoPagoRF_PENDIENTE, Parametro.IdEstadoPagoRF_EN_NOTA_CREDITO, Parametro.IdEstadoPagoRF_EN_NOTA_DEBITO, Parametro.IdEstadoPagoRF_PAGO_PARCIAL_CONVENIO);
            List<TbReciboColateral> recColaterales = convenioDaoLocal.buscarRecibosColateralPorEstado(session, numInscripcion, Parametro.IdEstadoPagoRC_PENDIENTE, Parametro.IdEstadoPagoRC_PAGO_PARCIAL_CONVENIO, Parametro.IdEstadoPagoRC_EN_NOTA_CREDITO, Parametro.IdEstadoPagoRC_EN_NOTA_DEBITO);
            List<TbNotaCobranza> notasCobranza = convenioDaoLocal.buscarNotasCobranzaPorEstado(session, numInscripcion, Parametro.IdEstadoNotaCobranza_PENDIENTE, Parametro.IdEstadoNotaCobranza_PAGO_PARCIAL_CONVENIO);
            List<TbNota> notas = convenioDaoLocal.buscarNotasPorEstado(session, numInscripcion, Parametro.IdEstadoPagoN_PENDIENTE, Parametro.IdEstadoPagoN_PAGO_PARCIAL_CONVENIO);
            recibos = filtrarRecibosPOR_DEUDA(recibos);
            notas = filtrarNotasPOR_DEUDA(notas);
            recColaterales = filtrarColateralesPOR_DEUDA(session, recColaterales);
            notasCobranza = filtrarNotasCobranzaPOR_DEUDA(notasCobranza);
            //En esta lista se retorna todos los recibos que entraran en convenio tanto colaterales como de pensiones
            List<TO_ReciboFacturacion> listaTOReciboFacturacion = obtenerListaTORecibosFacturacion(recibos, recColaterales, notasCobranza, notas);            
            Collections.sort(listaTOReciboFacturacion);
            boolean suministroTieneClaseResidencial = validarSuministroSoloTieneClaseResidencial_FRACCIONAMIENTO_POR_DECRETO_URGENCIA(tbSuministro); //validarCategoriaSuministroConvenio_POR_DECRETO_URGENCIA(tbSuministro);
            boolean isSuministroSubsidiadoOrCategoriaSocial = Boolean.FALSE;
            if(tbSuministro.getIdCorrCategoria() == null) throw new ExceptionComercial("SUMINISTRO NO CUENTA CON CATEGORÍA");            
            if (tbSuministro.getIdCorrCategoria() == Parametro.IdCategoria_SOCIAL.getInt() || tbSuministro.getFlagSubsidiado()) isSuministroSubsidiadoOrCategoriaSocial = Boolean.TRUE;            
            validarNoTengaRecibosConsiderados_EN_DECRETO_URGENCIA(numInscripcion, recibos, suministroTieneClaseResidencial, isSuministroSubsidiadoOrCategoriaSocial, session);
            TO_SuministroHeader suministroHeader = Utiles_Convert_Entidad_TO.convierteSuministroHeaderATO(tbSuministro);
            TO_SuministroCorte toSuministroCorte = bussinessSuministroLocal.obtenerTOSuministroCorte(session, tbSuministro);
            suministroHeader.setToSuministroCorte(toSuministroCorte);
            List<TO_Servicio> listaServicioCortes = getListaServicioCortes(session, toSuministroCorte);
            TO_Cliente tbClientePropietario = getClientePropietarioSuministro(session, numInscripcion);
//            tbClientePropietario.setNombreTitularSuministro(tbSuministro.getNombreTitularSuministro());
            List<TO_ObjetoTipo> tOCategoriasSuministro = getTOCategoriasSuministro(tbSuministro);
            //obtener paramateros del convenio por suministro
            TbConvenioDeudaParametrosAutorizados tcdpa = consultaMACDAOLocal.buscarConvenioDeudaParametrosAutorizadosXSuministro(session, numInscripcion);
            List<TableBeanBinding_ConveniosSuministro> listaConvenioActivos = getListaConveniosActivos(session, numInscripcion);
            List<TableBeanBinding_ConveniosSuministro> listaConvenioARefinanciar = new ArrayList<TableBeanBinding_ConveniosSuministro>(1);
            List<TableBeanBinding_ConveniosSuministro> listaConvenioFraccionamientoDU = new ArrayList<TableBeanBinding_ConveniosSuministro>(1);
            obtenerListaConvenioARefinanciarOFraccionamientoDU(listaConvenioActivos, listaConvenioARefinanciar,listaConvenioFraccionamientoDU);
            verlog.info("listaConvenioARefinanciar.size(): " + listaConvenioARefinanciar.size());
            tieneConvenios = !listaConvenioARefinanciar.isEmpty();
            respuestaData = new RespuestaData();
            respuestaData.setSuministroHeader(suministroHeader);
            respuestaData.setListaReciboFacturacion(listaTOReciboFacturacion);
            respuestaData.setCliente(tbClientePropietario);
            respuestaData.setListCategorias(tOCategoriasSuministro);
            respuestaData.setFlagAutorizaCuotaInicial(tcdpa != null ? tcdpa.getFlagAutorizaCuotaInicial() : false);
            respuestaData.setFlagAutorizaNumeroCuotas(tcdpa != null ? tcdpa.getFlagAutorizaNumeroCuotas() : false);
            respuestaData.setFlagPermiteUnRecibo(tcdpa != null ? tcdpa.isFlagPermiteUnRecibo() : tieneConvenios);
            respuestaData.setListaServiciosCortes(listaServicioCortes);
            respuestaData.setListaConveniosActivos(listaConvenioARefinanciar);
            respuestaData.setTotalDeuda(getTotalDeudaRefinanciarConvenio(listaTOReciboFacturacion, listaConvenioARefinanciar));
            respuestaData.setTotalRecibos(listaTOReciboFacturacion.size() + listaConvenioARefinanciar.size());
            BigDecimal montoCuotasConvenio = administrarSuministroDAOLocal.montoPendienteConvenioEnReciboNoDisponible(session, numInscripcion);          
            if (montoCuotasConvenio.compareTo(BigDecimal.ZERO) > 0) throw new ExceptionComercial("EXISTEN CUOTAS DE CONVENIO FACTURADAS QUE NO PUEDEN SER REFINANCIADAS DEBIDO A QUE RECIBO DE FACTURACIÓN SE ENCUENTRA EN RECLAMO O PROCESO JUDICIAL, POR UN TOTAL DE S/ " + montoCuotasConvenio + " ");            
            BigDecimal montoPendienteNoNegociable = administrarSuministroDAOLocal.montoPendienteNoNegociable(session, numInscripcion);
            //Obtener Deuda No negociable
            BigDecimal totalDeudaConvenioFraccionamientoDU =BigDecimal.ZERO;
            for(TableBeanBinding_ConveniosSuministro convenioFraccionamientoDU:listaConvenioFraccionamientoDU) totalDeudaConvenioFraccionamientoDU = totalDeudaConvenioFraccionamientoDU.add(convenioFraccionamientoDU.getMontoPendiente());            
            BigDecimal totalDeudaSuministro = respuestaData.getTotalDeuda().add(montoPendienteNoNegociable).add(totalDeudaConvenioFraccionamientoDU);
            BigDecimal totalDeudaSinNegociablesSuministro = respuestaData.getTotalDeuda().add(totalDeudaConvenioFraccionamientoDU);
            verlog.info("TOTAL_DEUDA_SUMINISTRO: " + totalDeudaSuministro);
            respuestaData.setTotalDeuda(totalDeudaSuministro);
            respuestaData.setTotalDeudaSinMontoNoNegociable(totalDeudaSinNegociablesSuministro);  
            respuestaData.setSaldoSuministro(tbSuministroFacadeLocal.getSaldoSuministroCtaCte(session, numInscripcion));
            respuestaData.setDiferenciaSaldoDeuda((respuestaData.getTotalDeuda().subtract(respuestaData.getSaldoSuministro())).abs());
            //TbParametros parametro = administrarTablasDAOLocal.obtenerParametro(session, "MAXIMO_TAMANO_ARCHIVO_SUBIR_MB");
            String tamMaxMb = servicioParametros.getParametro("MAXIMO_TAMANO_ARCHIVO_SUBIR_MB");            
            //verlog.info("tamMaxMb: " + tamMaxMb);
            respuestaData.setMaximoTamanoArchivoSubirMB(Integer.parseInt(tamMaxMb));
            if(respuestaData.getListaReciboFacturacion().isEmpty() && respuestaData.getListaConveniosActivos().isEmpty()) throw new ExceptionComercial("SUMINISTRO NO PRESENTA RECIBOS PENDIENTES O CONVENIOS ACTIVOS");
            if((respuestaData.getTotalDeuda()).doubleValue() <= 0) throw new ExceptionComercial("PARA REFINANCIAR UN CONVENIO EL TOTAL DE LA DEUDA DEBE SER MAYOR A CERO. SUMINISTRO TIENE SALDO " + respuestaData.getTotalDeuda());
            if((respuestaData.getDiferenciaSaldoDeuda()).doubleValue() > 0) throw new ExceptionComercial("EXISTE UNA DIFERENCIA ENTRE EL TOTAL DE DEUDA DE RECIBOS Y EL SALDO DEL SUMINISTRO POR "+ respuestaData.getDiferenciaSaldoDeuda() + ". EL SISTEMA NO PERMITE CONTINUAR CON EL REFINANCIAMIENTO, DEBERIA REVISAR EL PROBLEMA PARA SOLUCIONARLO O COMUNICARSE CON EL AREA RESPONSABLE. DEUDA EN RECIBOS: " +  respuestaData.getTotalDeuda() + " - SALDO DEL SUMINISTRO: " + respuestaData.getSaldoSuministro());
            verlog.debug("RECIBOS ACEPTADOS " + recibos);
            this.interesMorarotioSuministro(respuestaData, session, numInscripcion);
            respuestaData.setFlagEsInstitucionEducativa(tbSuministro.getFlagEsInstitucionEducativa());
            
        } catch (RuntimeException e) {  
            throw e;
        } finally {
            Sesion.cerrarSession(session);
        }
        return respuestaData;
    }
    
    @Override
    public RespuestaData verificarDisponibilidadRefinanciamientoConvenio_POR_DECRETO_URGENCIA(long numInscripcion, String titularSuministro, String numeroRUC) throws Exception {
        Session session = null;
        RespuestaData rptaConvenioSuministro = null;
        try {            
            session = Sesion.getSesionComercial();
            Integer numSistemaEPS = Parametro.codSistemaEPS_SISGECO.getInt();
            validandoEstadoSistemaEPS(session, numSistemaEPS);
            TbSuministro tbSuministro = administrarSuministroDAOLocal.buscarSuministro_L(session, numInscripcion);
            int maximoCuotasClaseResidencialConvenioUrgencia = servicioParametros.getMaxNumCuotasClaseResidencialConvenioDU();
            int maximoCuotasClaseNOResidencialConvenioUrgencia = servicioParametros.getMaxNumCuotasClaseNOResidencialConvenioDU();
            int maximoCuotasPermitidas;
            if (tbSuministro == null)throw new ExceptionComercial("SUMINISTRO NO ENCONTRADO");            
            if (!tbSuministro.getHabilitado()) throw new ExceptionComercial("SUMINISTRO : " + tbSuministro.getNumInscripcion() + " SE ENCUENTRA ANULADO");
            boolean isSuministroSubsidiadoOrCategoriaSocial = Boolean.TRUE;
            String mensajeEspecial = "";
            if(tbSuministro.getIdCorrCategoria() != null) {
                Parametro paramCategoriaPrincipalSuministro = Parametro.getCategoria(String.valueOf(tbSuministro.getIdCorrCategoria()));
                switch (paramCategoriaPrincipalSuministro) {
                    case IdCategoria_SOCIAL:
                        break;
                    default:
                         if (!tbSuministro.getFlagSubsidiado()) {
                             isSuministroSubsidiadoOrCategoriaSocial= Boolean.FALSE;
                             mensajeEspecial = "SUMINISTRO NO ES SUBSIDIADO. POR LO TANTO NO ES BENEFICIARIO DEL FRACCIONAMIENTO POR DU N° 036-2020";
                         }
                        break;
                }
             }else {
                throw new ExceptionComercial("SUMINISTRO NO CUENTA CON CATEGORÍA");
            }
              
            String nombreTitularSuministro = tbSuministro.getNombreTitularSuministro();
            boolean suministroTieneClaseResidencial = validarSuministroSoloTieneClaseResidencial_FRACCIONAMIENTO_POR_DECRETO_URGENCIA(tbSuministro); //validarCategoriaSuministroConvenio_POR_DECRETO_URGENCIA(tbSuministro);
            if(suministroTieneClaseResidencial) maximoCuotasPermitidas = maximoCuotasClaseResidencialConvenioUrgencia;
            else{
                maximoCuotasPermitidas = maximoCuotasClaseNOResidencialConvenioUrgencia;
                throw new ExceptionComercial("SUMINISTRO ES DE CLASE NO RESIDENCIAL. NO ES BENEFICIARIO DEL DECRETO DE URGENCIA");
            }
            List<TbReciboFacturacion> listaRecibos = convenioDaoLocal.buscarRecibosFacturacionPorEstado(session, numInscripcion, Parametro.IdEstadoPagoRF_PENDIENTE, Parametro.IdEstadoPagoRF_EN_NOTA_CREDITO, Parametro.IdEstadoPagoRF_EN_NOTA_DEBITO);
            List<TbReciboFacturacion> listaRecibosConvenioDU = filtrarRecibosConvenio_POR_DECRETO_URGENCIA(numInscripcion, listaRecibos, isSuministroSubsidiadoOrCategoriaSocial, session);
            if(listaRecibosConvenioDU == null) throw new ExceptionComercial("NO TIENE RECIBOS PENDIENTES DE PAGO");            
            if(listaRecibosConvenioDU.isEmpty()) throw new ExceptionComercial(!mensajeEspecial.isEmpty()?mensajeEspecial:"NO SE ENCONTRARON RECIBOS PENDIENTES DE PAGO QUE ESTÉN DENTRO DEL PERIODO DE DECRETO DE URGENCIA");
            listaRecibosConvenioDU = filtrandoRecibosQueCumplanConvenio_POR_DECRETO_URGENCIA(numInscripcion, listaRecibosConvenioDU, suministroTieneClaseResidencial, isSuministroSubsidiadoOrCategoriaSocial, session);
            List<TbConvenio> listaConvenioPOR_DECRETO_URGENCIA = session.createNamedQuery("TbSuministro.findByNumInscripcion", TbConvenio.class)
            	    .setParameter("numInscripcion", numInscripcion)
                    .setParameter("idTipoConvenioT", Parametro.IdTipoConvenio_POR_DECRETO_URGENCIA_036_2020.getVal())
                    .setParameter("idEstadoConvenioT", Parametro.IdEstadoConvenio_ACTIVO.getVal())
                    .list();
            
            if(listaConvenioPOR_DECRETO_URGENCIA != null && !listaConvenioPOR_DECRETO_URGENCIA.isEmpty()){
                throw new ExceptionComercial("YA TIENE "+listaConvenioPOR_DECRETO_URGENCIA.size()+" FRACCIONAMIENTO(S) POR DECRETO DE URGENCIA REGISTRADOS.");
            }
            List<TbNota> listaNotas = convenioDaoLocal.buscarNotasPorEstado(session, numInscripcion, Parametro.IdEstadoPagoN_PENDIENTE);
            List<TbNota> listaNotasConvenioDU = filtrarNotasConvenio_POR_DECRETO_URGENCIA(numInscripcion, listaNotas, isSuministroSubsidiadoOrCategoriaSocial, session);
            List<TO_ReciboFacturacion> listaTOReciboFacturacion = obtenerListaTORecibosFacturacionNotasConvenio_DU(listaRecibosConvenioDU, listaNotasConvenioDU);
            verlog.info("n.° recibos a comparar " + listaTOReciboFacturacion.size());
            Collections.sort(listaTOReciboFacturacion);
            validandoListaRecibosParaFraccionamiento_POR_DECRETO_URGENCIA(listaTOReciboFacturacion);
            TO_SuministroHeader suministroHeader = Utiles_Convert_Entidad_TO.convierteSuministroHeaderATO(tbSuministro);            
            TO_Cliente tbClientePropietario = getClientePropietarioSuministro(session, numInscripcion);
            tbClientePropietario.setNombreTitularSuministro(nombreTitularSuministro);
            List<TO_ObjetoTipo> tOCategoriasSuministro = getTOCategoriasSuministro(tbSuministro);
            rptaConvenioSuministro = new RespuestaData();
            rptaConvenioSuministro.setSuministroHeader(suministroHeader);
            rptaConvenioSuministro.setListaReciboFacturacion(listaTOReciboFacturacion);
            rptaConvenioSuministro.setCliente(tbClientePropietario);
            rptaConvenioSuministro.setListCategorias(tOCategoriasSuministro);
            rptaConvenioSuministro.setMaximoCuotasPermitidas(maximoCuotasPermitidas);            
            verlog.debug("RECIBOS ACEPTADOS " + listaRecibosConvenioDU);
        } catch (Exception e) {
            throw e;
        } finally {
            Sesion.cerrarSession(session);
        }
        return rptaConvenioSuministro;
    }
    private void validandoListaRecibosParaFraccionamiento_POR_DECRETO_URGENCIA(List<TO_ReciboFacturacion> listaTOReciboFacturacion) throws ExceptionComercial {
        if(listaTOReciboFacturacion != null && !listaTOReciboFacturacion.isEmpty()){
            BigDecimal montoSumatoriaRecibosParaFraccionamiento = BigDecimal.ZERO;
            BigDecimal bigDecimalZero = BigDecimal.ZERO;
            for(TO_ReciboFacturacion tO_ReciboFacturacion : listaTOReciboFacturacion){
                montoSumatoriaRecibosParaFraccionamiento = montoSumatoriaRecibosParaFraccionamiento.add(tO_ReciboFacturacion.getMontoTotal());
            }
            if(montoSumatoriaRecibosParaFraccionamiento.compareTo(bigDecimalZero) < 0){
                throw new ExceptionComercial("SUMATORIA DE DOCUMENTOS QUE VAN A ENTRAR A FRACCIONAMIENTO ES NEGATIVA: "+montoSumatoriaRecibosParaFraccionamiento+". NO SE PUEDE GENERAR FRACCIONAMIENTO POR DECRETO DE URGENCIA");
            }
        }
    }
    private boolean validarCategoriaSuministroConvenio_POR_DECRETO_URGENCIA(TbSuministro tbSuministro) throws ExceptionComercial {
        boolean suministroTieneClaseResidencial = Boolean.FALSE;
        if(tbSuministro != null){
            Collection<TbUnidadUso> tbUnidadUsoCollection = tbSuministro.getTbUnidadUsoCollection();
            for (TbUnidadUso tbUnidadUso : tbUnidadUsoCollection) {
                boolean vigente = tbUnidadUso.getVigente();
                if (vigente) {
                    TbCategoria tbCategoria = tbUnidadUso.getTbCategoria();
                    Parametro param = Parametro.getCategoria(tbCategoria.getIdCorrCategoria().toString());
                    if(param != null){
                        switch (param) {
                            case IdCategoria_DOMESTICA_I:
                            case IdCategoria_DOMESTICA_II:
                            case IdCategoria_SOCIAL:
                                suministroTieneClaseResidencial = Boolean.TRUE;
                                break;
                        }
                    }
                }
                if(suministroTieneClaseResidencial){
                    break;
                }
            }
        }
        return suministroTieneClaseResidencial;
    }
    
    private boolean validarSuministroSoloTieneClaseResidencial_FRACCIONAMIENTO_POR_DECRETO_URGENCIA(TbSuministro tbSuministro) throws ExceptionComercial {
        boolean suministroSoloTieneClaseResidencial = Boolean.TRUE;
        if(tbSuministro != null){
            Collection<TbUnidadUso> tbUnidadUsoCollection = tbSuministro.getTbUnidadUsoCollection();
            for (TbUnidadUso tbUnidadUso : tbUnidadUsoCollection) {
                boolean vigente = tbUnidadUso.getVigente();
                if (vigente) {
                    TbCategoria tbCategoria = tbUnidadUso.getTbCategoria();
                    Parametro param = Parametro.getCategoria(tbCategoria.getIdCorrCategoria().toString());
                    if(param != null){
                        switch (param) {
                            case IdCategoria_COMERCIAL:
                            case IdCategoria_INDUSTRIAL:
                            case IdCategoria_ESTATAL:
                                suministroSoloTieneClaseResidencial = Boolean.FALSE;
                                break;
                        }
                    }
                }
                if(!suministroSoloTieneClaseResidencial){
                    break;
                }
            }
        }
        return suministroSoloTieneClaseResidencial;
    }
    
    private List<TbReciboFacturacion> filtrarRecibosConvenio_POR_DECRETO_URGENCIA(Long numInscripcion, List<TbReciboFacturacion> recibos, boolean isSuministroSubsidiadoOrCategoriaSocial, Session session) throws ExceptionComercial {
        List<TbReciboFacturacion> lista = null;
        int rangoInferiorAnioFacturacionReciboParaConvenioPorDecretoUrgencia = servicioParametros.getAnioInferiorReciboConvenioDU();
        int rangoSuperiorAnioFacturacionReciboParaConvenioPorDecretoUrgencia = servicioParametros.getAnioSuperiorReciboConvenioDU();
        int rangoInferiorMesFacturacionReciboParaConvenioPorDecretoUrgencia = servicioParametros.getRangoInferiorMesReciboConvenioDU();
        int rangoSuperiorMesFacturacionReciboParaConvenioPorDecretoUrgencia = servicioParametros.getRangoSuperiorMesReciboConvenioDU();
        int rangoInferiorEnMeses = rangoInferiorAnioFacturacionReciboParaConvenioPorDecretoUrgencia*12 + rangoInferiorMesFacturacionReciboParaConvenioPorDecretoUrgencia;
        int ragoSuperiorEnMeses = rangoSuperiorAnioFacturacionReciboParaConvenioPorDecretoUrgencia*12 + rangoSuperiorMesFacturacionReciboParaConvenioPorDecretoUrgencia;
        if (recibos != null) {
            if(!isSuministroSubsidiadoOrCategoriaSocial) {
                int rangoAnioNoSubsidiadoOrCategoriaSocial = 2022;
                int rangoMesNoSubsidiadoOrCategoriaSocial = 2;
                if(isSuministroConsumoAsignadoPeriodoBase(numInscripcion, rangoAnioNoSubsidiadoOrCategoriaSocial, 1, session)){
                    rangoMesNoSubsidiadoOrCategoriaSocial = 1;
                }
                ragoSuperiorEnMeses = rangoAnioNoSubsidiadoOrCategoriaSocial*12 + rangoMesNoSubsidiadoOrCategoriaSocial;
            }
            lista = new ArrayList<TbReciboFacturacion>(1);
            for (TbReciboFacturacion tbReciboFacturacion : recibos) {
                int anioFacturacionRecibo = tbReciboFacturacion.getAnioFacturacion();
                int mesFacturacionRecibo = tbReciboFacturacion.getMesFacturacion();
                int periodoReciboEnMeses = anioFacturacionRecibo*12 + mesFacturacionRecibo;
                if(periodoReciboEnMeses >= rangoInferiorEnMeses && periodoReciboEnMeses <= ragoSuperiorEnMeses){
                    if (!tbReciboFacturacion.getFlagJudicial() && !tbReciboFacturacion.getFlagEnConvenio()) {
                        lista.add(tbReciboFacturacion);
                    }
                }
            }
        }
        return lista;
    }
    
    private List<TbNota> filtrarNotasConvenio_POR_DECRETO_URGENCIA(Long numInscripcion, List<TbNota> notas, boolean isSuministroSubsidiadoOrCategoriaSocial, Session session) {
        List<TbNota> lista = null;
        if (notas != null) {
            int rangoInferiorAnioFacturacionReciboParaConvenioPorDecretoUrgencia = servicioParametros.getAnioInferiorReciboConvenioDU();
            int rangoSuperiorAnioFacturacionReciboParaConvenioPorDecretoUrgencia = servicioParametros.getAnioSuperiorReciboConvenioDU();
            int rangoInferiorMesFacturacionReciboParaConvenioPorDecretoUrgencia = servicioParametros.getRangoInferiorMesReciboConvenioDU();
            int rangoSuperiorMesFacturacionReciboParaConvenioPorDecretoUrgencia = servicioParametros.getRangoSuperiorMesReciboConvenioDU();
            int rangoInferiorEnMeses = rangoInferiorAnioFacturacionReciboParaConvenioPorDecretoUrgencia*12 + rangoInferiorMesFacturacionReciboParaConvenioPorDecretoUrgencia;
            int ragoSuperiorEnMeses = rangoSuperiorAnioFacturacionReciboParaConvenioPorDecretoUrgencia*12 + rangoSuperiorMesFacturacionReciboParaConvenioPorDecretoUrgencia;
            int rangoMaximoConsumoDU = servicioParametros.getRangoMaxConsumoConvenioDU();
            int rangoMinConsumo = 0;
            int volumenFacturado;
            if(!isSuministroSubsidiadoOrCategoriaSocial) {
                int rangoAnioNoSubsidiadoOrCategoriaSocial = 2022;
                int rangoMesNoSubsidiadoOrCategoriaSocial = 2;
                if(isSuministroConsumoAsignadoPeriodoBase(numInscripcion, rangoAnioNoSubsidiadoOrCategoriaSocial, 1, session)){
                    rangoMesNoSubsidiadoOrCategoriaSocial = 1;
                }
                ragoSuperiorEnMeses = rangoAnioNoSubsidiadoOrCategoriaSocial*12 + rangoMesNoSubsidiadoOrCategoriaSocial;
            }
            lista = new ArrayList<TbNota>(1);
            for (TbNota tbNota : notas) {
               if (!tbNota.getFlagJudicial() && !tbNota.getFlagEnConvenio()) {
                   volumenFacturado = 0;
                   TbReciboFacturacion tbReciboFacturacionAfectadoPorNota = tbNota.getTbReciboFacturacion();
                   if(tbReciboFacturacionAfectadoPorNota != null){
                       boolean reciboCumpleSuEstado = false;
                       Parametro parametro = Parametro.getEstadoPagoRF(tbReciboFacturacionAfectadoPorNota.getIdEstadoReciboT());
                       if(parametro == null) throw new ExceptionComercial("ESTADO DE RECIBO DE NOTA NO ENCONTRADO");
                       switch (parametro) {
                           case IdEstadoPagoRF_PENDIENTE:
                           case IdEstadoPagoRF_EN_NOTA_CREDITO:
                           case IdEstadoPagoRF_EN_NOTA_DEBITO:
                               reciboCumpleSuEstado = true;
                               break;
                       }
                       if(reciboCumpleSuEstado){
                           int anioRecibo = tbReciboFacturacionAfectadoPorNota.getAnioFacturacion();
                           int mesRecibo = tbReciboFacturacionAfectadoPorNota.getMesFacturacion();
                           int periodoReciboEnMeses = anioRecibo*12 + mesRecibo;
                           if(periodoReciboEnMeses >= rangoInferiorEnMeses && periodoReciboEnMeses <= ragoSuperiorEnMeses){
                               if(tbNota.getVolAguaPeriodo() != null){
                                   volumenFacturado = tbNota.getVolAguaPeriodo();
                               }else if(tbNota.getVolDesaguePeriodo() != null){
                                    volumenFacturado = tbNota.getVolDesaguePeriodo();
                               }else{
                                   volumenFacturado = tbReciboFacturacionAfectadoPorNota.getVolumenAgua()>0?tbReciboFacturacionAfectadoPorNota.getVolumenAgua():tbReciboFacturacionAfectadoPorNota.getVolumenDesague();
                               }
                               if(volumenFacturado > rangoMinConsumo && volumenFacturado <= rangoMaximoConsumoDU){
                                   lista.add(tbNota);
                               }
                           }
                       }
                   }
                }
            }
        }
        return lista;
    }
    private List<TbReciboFacturacion> filtrandoRecibosQueCumplanConvenio_POR_DECRETO_URGENCIA(Long numInscripcion, List<TbReciboFacturacion> listaRecibosConvenioDU, boolean suministroTieneClaseResidencial, boolean isSuministroSubsidiadoOrCategoriaSocial, Session session) throws ExceptionComercial {
        int rangoInferiorAnioFacturacionReciboParaConvenioPorDecretoUrgencia = servicioParametros.getAnioInferiorReciboConvenioDU();
        int rangoSuperiorAnioFacturacionReciboParaConvenioPorDecretoUrgencia = servicioParametros.getAnioSuperiorReciboConvenioDU();
        int rangoInferiorMesFacturacionReciboParaConvenioPorDecretoUrgencia = servicioParametros.getRangoInferiorMesReciboConvenioDU();
        int rangoSuperiorMesFacturacionReciboParaConvenioPorDecretoUrgencia = servicioParametros.getRangoSuperiorMesReciboConvenioDU();
        int rangoInferiorEnMeses = rangoInferiorAnioFacturacionReciboParaConvenioPorDecretoUrgencia*12 + rangoInferiorMesFacturacionReciboParaConvenioPorDecretoUrgencia;
        int ragoSuperiorEnMeses = rangoSuperiorAnioFacturacionReciboParaConvenioPorDecretoUrgencia*12 + rangoSuperiorMesFacturacionReciboParaConvenioPorDecretoUrgencia;
        int rangoMaximoConsumoDU = servicioParametros.getRangoMaxConsumoConvenioDU();
        int rangoMinConsumo = 0;
        long idConceptoCuotaConvenio = Parametro.IdConcepto_CuotaConvenio.getLong();
        long idConceptoCuotaFraccionamiento = Parametro.IdConcepto_CuotaFraccionamientoDU.getLong();
        List<TbReciboFacturacion> listaRecibosConvenioDUFinal = new ArrayList<TbReciboFacturacion>(1);
        if (listaRecibosConvenioDU != null) {
            if(!isSuministroSubsidiadoOrCategoriaSocial) {
                int rangoAnioNoSubsidiadoOrCategoriaSocial = 2022;
                int rangoMesNoSubsidiadoOrCategoriaSocial = 2;
                if(isSuministroConsumoAsignadoPeriodoBase(numInscripcion, rangoAnioNoSubsidiadoOrCategoriaSocial, 1, session)){
                    rangoMesNoSubsidiadoOrCategoriaSocial = 1;
                }
                ragoSuperiorEnMeses = rangoAnioNoSubsidiadoOrCategoriaSocial*12 + rangoMesNoSubsidiadoOrCategoriaSocial;
            }
            for (TbReciboFacturacion tbReciboFacturacion : listaRecibosConvenioDU) {
                int anioRecibo = tbReciboFacturacion.getAnioFacturacion();
                int mesRecibo = tbReciboFacturacion.getMesFacturacion();
                int periodoReciboEnMeses = anioRecibo*12 + mesRecibo;
                if(!(periodoReciboEnMeses >= rangoInferiorEnMeses && periodoReciboEnMeses <= ragoSuperiorEnMeses)){
                    throw new ExceptionComercial("PERIODO DEL RECIBO ESTÁ FUERA DEL RANGO DEL PERIODO DEL DECRETO DE URGENCIA");
                }
                Collection<TbReciboFacturacionCargos> listaTbReciboFacturacionCargos = tbReciboFacturacion.getTbReciboFacturacionCargosCollection();
                for(TbReciboFacturacionCargos tbReciboFacturacionCargos : listaTbReciboFacturacionCargos){
                    long idConceptoFacturadoReciboPensiones = tbReciboFacturacionCargos.getTbConceptos().getIdConcepto();
                    TbConvenio tbConvenio = null;
                    if(idConceptoFacturadoReciboPensiones == idConceptoCuotaConvenio || idConceptoFacturadoReciboPensiones == idConceptoCuotaFraccionamiento){
                        
                        tbConvenio = session.createNamedQuery("TbConvenio.findByIdCorrConvenios", TbConvenio.class)
                        	    .setParameter("idCorrConvenios", tbReciboFacturacionCargos.getIdCorrConvenios())
                        	    .uniqueResultOptional()
                        	    .orElse(null);
                        
                        if(tbConvenio == null){
                            throw new ExceptionComercial("RECIBO DEL PERIODO "+String.format("%02d", mesRecibo)+"/"+anioRecibo+", CONTIENE CUOTA DE CONVENIO. PERO EL CONVENIO N° "+tbReciboFacturacionCargos.getIdCorrConvenios()+" NO SE ENCUENTRA REGISTRADO EN EL SISTEMA. DEBE ACERCARSE A NUESTRA OFICINA PRINCIPAL.");
                        }
                    }
                    if(tbConvenio != null){
                        Parametro paramTipoConvenio = Parametro.getTipoConvenio(tbConvenio.getIdTipoConvenioT());
                        String IdEstadoConvenio = tbConvenio.getIdEstadoConvenioT();
                        if(IdEstadoConvenio.compareTo(Parametro.IdEstadoConvenio_ANULADO.getVal()) == 0){
                            throw new ExceptionComercial("RECIBO DEL PERIODO "+String.format("%02d", mesRecibo)+"/"+anioRecibo+", CONTIENE CUOTA DE CONVENIO "+paramTipoConvenio.getDescripcion()+" PERO EL CONVENIO ESTÁ "+Parametro.IdEstadoConvenio_ANULADO.getDescripcion()+". ");
                        }
                        if(paramTipoConvenio.equals(Parametro.IdTipoConvenio_POR_DECRETO_URGENCIA_036_2020)){
                            throw new ExceptionComercial("RECIBO DEL PERIODO "+String.format("%02d", mesRecibo)+"/"+anioRecibo+", CONTIENE CUOTA DE CONVENIO "+paramTipoConvenio.getDescripcion()+". NO SE PREOCUPE, NOSOTROS AGREGAREMOS LOS RECIBOS QUE ESTÁN DENTRO DEL PERIODO DE URGENCIA Y QUE NO FUERON CONSIDERADOS EN SU SOLICITUD DE FRACCIONAMIENTO.");
                        }
                    }
                }
                int volumenFacturado;
                TbNota tbNota = tbReciboFacturacion.getTbNota();
                if(tbNota != null){
                    if(tbNota.getVolAguaPeriodo() != null){
                        volumenFacturado = tbNota.getVolAguaPeriodo();
                    }else if(tbNota.getVolDesaguePeriodo() != null){
                         volumenFacturado = tbNota.getVolDesaguePeriodo();
                    }else{
                        volumenFacturado = tbReciboFacturacion.getVolumenAgua()>0?tbReciboFacturacion.getVolumenAgua():tbReciboFacturacion.getVolumenDesague();
                    }
                }else{
                    volumenFacturado = tbReciboFacturacion.getVolumenAgua()>0?tbReciboFacturacion.getVolumenAgua():tbReciboFacturacion.getVolumenDesague();
                }
                if(suministroTieneClaseResidencial){
                    if(volumenFacturado > rangoMinConsumo && volumenFacturado <= rangoMaximoConsumoDU){
                        listaRecibosConvenioDUFinal.add(tbReciboFacturacion);
                    }
                }
            }
        }
        if(listaRecibosConvenioDUFinal.isEmpty()){
            throw new ExceptionComercial("NO ES BENEFICIARIO DEL DECRETO DE URGENCIA, TIENE QUE HACER CONVENIO POR DEUDA.");
        }
        return listaRecibosConvenioDUFinal;
    }
    
    private void validarRecibosConvenio_POR_DECRETO_URGENCIA(Long numInscripcion, List<TbReciboFacturacion> listaRecibosConvenioDU, boolean suministroTieneClaseResidencial, boolean isSuministroSubsidiadoOrCategoriaSocial, Session session) throws ExceptionComercial {
        int rangoInferiorAnioFacturacionReciboParaConvenioPorDecretoUrgencia = servicioParametros.getAnioInferiorReciboConvenioDU();
        int rangoSuperiorAnioFacturacionReciboParaConvenioPorDecretoUrgencia = servicioParametros.getAnioSuperiorReciboConvenioDU();
        int rangoInferiorMesFacturacionReciboParaConvenioPorDecretoUrgencia = servicioParametros.getRangoInferiorMesReciboConvenioDU();
        int rangoSuperiorMesFacturacionReciboParaConvenioPorDecretoUrgencia = servicioParametros.getRangoSuperiorMesReciboConvenioDU();
        int rangoInferiorEnMeses = rangoInferiorAnioFacturacionReciboParaConvenioPorDecretoUrgencia*12 + rangoInferiorMesFacturacionReciboParaConvenioPorDecretoUrgencia;
        int ragoSuperiorEnMeses = rangoSuperiorAnioFacturacionReciboParaConvenioPorDecretoUrgencia*12 + rangoSuperiorMesFacturacionReciboParaConvenioPorDecretoUrgencia;
        int rangoMaximoConsumoDU = servicioParametros.getRangoMaxConsumoConvenioDU();
        int rangoMinConsumo = 0;
        long idConceptoCuotaConvenio = Parametro.IdConcepto_CuotaConvenio.getLong();
        long idConceptoCuotaFraccionamiento = Parametro.IdConcepto_CuotaFraccionamientoDU.getLong();
        if (listaRecibosConvenioDU != null) {
            if(!isSuministroSubsidiadoOrCategoriaSocial) {
                int rangoAnioNoSubsidiadoOrCategoriaSocial = 2022;
                int rangoMesNoSubsidiadoOrCategoriaSocial = 2;
                if(isSuministroConsumoAsignadoPeriodoBase(numInscripcion, rangoAnioNoSubsidiadoOrCategoriaSocial, 1, session)){
                    rangoMesNoSubsidiadoOrCategoriaSocial = 1;
                }
                ragoSuperiorEnMeses = rangoAnioNoSubsidiadoOrCategoriaSocial*12 + rangoMesNoSubsidiadoOrCategoriaSocial;
            }
            for (TbReciboFacturacion tbReciboFacturacion : listaRecibosConvenioDU) {
                int anioRecibo = tbReciboFacturacion.getAnioFacturacion();
                int mesRecibo = tbReciboFacturacion.getMesFacturacion();
                int periodoReciboEnMeses = anioRecibo*12 + mesRecibo;
                if(!(periodoReciboEnMeses >= rangoInferiorEnMeses && periodoReciboEnMeses <= ragoSuperiorEnMeses)){
                    throw new ExceptionComercial("PERIODO DEL RECIBO ESTÁ FUERA DEL RANGO DEL PERIODO DEL DECRETO DE URGENCIA");
                }
                int volumenFacturado;
                TbNota tbNota = tbReciboFacturacion.getTbNota();
                if(tbNota != null){
                    if(tbNota.getVolAguaPeriodo() != null){
                        volumenFacturado = tbNota.getVolAguaPeriodo();
                    }else if(tbNota.getVolDesaguePeriodo() != null){
                         volumenFacturado = tbNota.getVolDesaguePeriodo();
                    }else{
                        volumenFacturado = tbReciboFacturacion.getVolumenAgua()>0?tbReciboFacturacion.getVolumenAgua():tbReciboFacturacion.getVolumenDesague();
                    }
                }else{
                    volumenFacturado = tbReciboFacturacion.getVolumenAgua()>0?tbReciboFacturacion.getVolumenAgua():tbReciboFacturacion.getVolumenDesague();
                }
                if(volumenFacturado <= rangoMinConsumo){
                    throw new ExceptionComercial("RECIBO DEL PERIODO TIENE CONSUMO FACTURADO POR "+volumenFacturado+" M3.");
                }
                if(suministroTieneClaseResidencial){
                    if(volumenFacturado>rangoMaximoConsumoDU){
                        throw new ExceptionComercial("RECIBO DEL PERIODO "+String.format("%02d", mesRecibo)+"/"+anioRecibo+", TIENE CONSUMO FACTURADO POR "+volumenFacturado+" M3 Y ES MAYOR AL CONSUMO MÁXIMO("+rangoMaximoConsumoDU+" M3) PARA PODER SOLICITAR CONVENIO POR DECRETO DE URGENCIA");
                    }
                }
                Collection<TbReciboFacturacionCargos> listaTbReciboFacturacionCargos = tbReciboFacturacion.getTbReciboFacturacionCargosCollection();
                for(TbReciboFacturacionCargos tbReciboFacturacionCargos : listaTbReciboFacturacionCargos){
                    long idConceptoFacturadoReciboPensiones = tbReciboFacturacionCargos.getTbConceptos().getIdConcepto();
                    TbConvenio tbConvenio = null;
                    if(idConceptoFacturadoReciboPensiones == idConceptoCuotaConvenio || idConceptoFacturadoReciboPensiones == idConceptoCuotaFraccionamiento){
                        
                        tbConvenio =
                        		session.createNamedQuery("TbConvenio.findByIdCorrConvenios", TbConvenio.class)
                        	     .setParameter("idCorrConvenios", tbReciboFacturacionCargos.getIdCorrConvenios())
                        	     .uniqueResultOptional()
                        	     .orElse(null);
                        
                        if(tbConvenio == null){
                            throw new ExceptionComercial("RECIBO DEL PERIODO "+String.format("%02d", mesRecibo)+"/"+anioRecibo+", CONTIENE CUOTA DE CONVENIO. PERO EL CONVENIO N° "+tbReciboFacturacionCargos.getIdCorrConvenios()+" NO SE ENCUENTRA REGISTRADO EN EL SISTEMA. DEBE ACERCARSE A NUESTRA OFICINA PRINCIPAL.");
                        }
                    }
                    if(tbConvenio != null){
                        Parametro paramTipoConvenio = Parametro.getTipoConvenio(tbConvenio.getIdTipoConvenioT());
                        String IdEstadoConvenio = tbConvenio.getIdEstadoConvenioT();
                        if(IdEstadoConvenio.compareTo(Parametro.IdEstadoConvenio_ANULADO.getVal()) == 0){
                            throw new ExceptionComercial("RECIBO DEL PERIODO "+String.format("%02d", mesRecibo)+"/"+anioRecibo+", CONTIENE CUOTA DE CONVENIO "+paramTipoConvenio.getDescripcion()+" PERO EL CONVENIO ESTÁ "+Parametro.IdEstadoConvenio_ANULADO.getDescripcion()+". ");
                        }
                        if(paramTipoConvenio.equals(Parametro.IdTipoConvenio_POR_DECRETO_URGENCIA_036_2020)){
                            throw new ExceptionComercial("RECIBO DEL PERIODO "+String.format("%02d", mesRecibo)+"/"+anioRecibo+", CONTIENE CUOTA DE CONVENIO "+paramTipoConvenio.getDescripcion()+". NO SE PREOCUPE, NOSOTROS AGREGAREMOS LOS RECIBOS QUE ESTÁN DENTRO DEL PERIODO DE URGENCIA Y QUE NO FUERON CONSIDERADOS EN SU SOLICITUD DE FRACCIONAMIENTO.");
                        }
                    }
                }
            }
        }
    }
    
    private void validarNoTengaRecibosConsiderados_EN_DECRETO_URGENCIA(Long numInscripcion, List<TbReciboFacturacion> listaRecibosParaConvenio, boolean suministroTieneClaseResidencial, boolean isSuministroSubsidiadoOrCategoriaSocial, Session session) throws ExceptionComercial {
        int rangoInferiorAnioFacturacionReciboParaConvenioPorDecretoUrgencia = servicioParametros.getAnioInferiorReciboConvenioDU();
        int rangoSuperiorAnioFacturacionReciboParaConvenioPorDecretoUrgencia = servicioParametros.getAnioSuperiorReciboConvenioDU();
        int rangoInferiorMesFacturacionReciboParaConvenioPorDecretoUrgencia = servicioParametros.getRangoInferiorMesReciboConvenioDU();
        int rangoSuperiorMesFacturacionReciboParaConvenioPorDecretoUrgencia = servicioParametros.getRangoSuperiorMesReciboConvenioDU();
        int rangoInferiorEnMeses = rangoInferiorAnioFacturacionReciboParaConvenioPorDecretoUrgencia*12 + rangoInferiorMesFacturacionReciboParaConvenioPorDecretoUrgencia;
        int ragoSuperiorEnMeses = rangoSuperiorAnioFacturacionReciboParaConvenioPorDecretoUrgencia*12 + rangoSuperiorMesFacturacionReciboParaConvenioPorDecretoUrgencia;
        int rangoMaximoConsumoDU = servicioParametros.getRangoMaxConsumoConvenioDU();
        int rangoMinConsumo = 0;
        int cantidadRecibosEnDecretoUrgencia = 0;
        StringBuilder recibosEnDecretoUrgencia = new StringBuilder();
        if(!isSuministroSubsidiadoOrCategoriaSocial) {
            int rangoAnioNoSubsidiadoOrCategoriaSocial = 2022;
            int rangoMesNoSubsidiadoOrCategoriaSocial = 2;
            if(isSuministroConsumoAsignadoPeriodoBase(numInscripcion, rangoAnioNoSubsidiadoOrCategoriaSocial, 1, session)){
                rangoMesNoSubsidiadoOrCategoriaSocial = 1;
            }
            ragoSuperiorEnMeses = rangoAnioNoSubsidiadoOrCategoriaSocial*12 + rangoMesNoSubsidiadoOrCategoriaSocial;
        }
        if (listaRecibosParaConvenio != null) {
            for (TbReciboFacturacion tbReciboFacturacion : listaRecibosParaConvenio) {
                int anioRecibo = tbReciboFacturacion.getAnioFacturacion();
                int mesRecibo = tbReciboFacturacion.getMesFacturacion();
                int periodoReciboEnMeses = anioRecibo*12 + mesRecibo;
                if(suministroTieneClaseResidencial){
                    if((periodoReciboEnMeses >= rangoInferiorEnMeses && periodoReciboEnMeses <= ragoSuperiorEnMeses)){
                        int volumenFacturado;
                        TbNota tbNota = tbReciboFacturacion.getTbNota();
                        if(tbNota != null){
                            if(tbNota.getVolAguaPeriodo() != null){
                                volumenFacturado = tbNota.getVolAguaPeriodo();
                            }else if(tbNota.getVolDesaguePeriodo() != null){
                                 volumenFacturado = tbNota.getVolDesaguePeriodo();
                            }else{
                                volumenFacturado = tbReciboFacturacion.getVolumenAgua()>0?tbReciboFacturacion.getVolumenAgua():tbReciboFacturacion.getVolumenDesague();
                            }
                        }else{
                            volumenFacturado = tbReciboFacturacion.getVolumenAgua()>0?tbReciboFacturacion.getVolumenAgua():tbReciboFacturacion.getVolumenDesague();
                        }
                        if(volumenFacturado > rangoMinConsumo && volumenFacturado<=rangoMaximoConsumoDU){
                            //throw new ExceptionComercial("CONTIENE RECIBOS QUE ESTÁN DENTRO DEL PERIODO DEL DECRETO DE URGENCIA. PRIMERO DEBE DE SOLICITAR FRACCIONAMIENTO A TRAVÉS DE NUESTRA PÁGINA INSTITUCIONAL. LUEGO HACER CONVENIO POR DEUDA DE LOS RECIBOS QUE NO ESTÉN DENTRO DEL PERIODO DEL DECRETO DE URGENCIA");
                            if(cantidadRecibosEnDecretoUrgencia > 0) recibosEnDecretoUrgencia.append(", ");
                            recibosEnDecretoUrgencia.append(String.format("%02d", mesRecibo)); 
                            recibosEnDecretoUrgencia.append("/");
                            recibosEnDecretoUrgencia.append(String.valueOf(anioRecibo).substring(2, 4));                                
                            cantidadRecibosEnDecretoUrgencia++;
                        }                              
                    }
                }
            }
        }        
        if(cantidadRecibosEnDecretoUrgencia > 0) throw new ExceptionComercial("SUMINISTRO TIENE " + cantidadRecibosEnDecretoUrgencia + " RECIBOS (" + recibosEnDecretoUrgencia + ") QUE ESTÁN DENTRO DEL PERIODO DEL DECRETO DE URGENCIA 036-2020. PRIMERO DEBE HACER EL CONVENIO POR FRACCIONAMIENTO A TRAVÉS DE NUESTRA PÁGINA INSTITUCIONAL Y LUEGO PODRÁ HACER CONVENIO POR REFINANCIAMIENTO.", Parametro.idException_SOLICITUD_CONVENIO_RECIBOS_PARA_DU);
    }
    
    private List<TO_ReciboFacturacion> obtenerListaTORecibosFacturacion(List<TbReciboFacturacion> listaRF) {
        List<TO_ReciboFacturacion> lista = null;
        if (listaRF != null) {
            lista = new ArrayList<TO_ReciboFacturacion>();
            for (TbReciboFacturacion tbReciboFacturacion : listaRF) {
                TO_ReciboFacturacion torf;
                torf = Utiles_Convert_Entidad_TO.convierteTbReciboFacturacionATO(tbReciboFacturacion, false);
                lista.add(torf);
            }
        }
        return lista;
    }
    private List<TO_ReciboFacturacion> obtenerListaTORecibosFacturacionNotasConvenio_DU(List<TbReciboFacturacion> listaRF, List<TbNota> listaNotas) {
        List<TO_ReciboFacturacion> lista = null;
        if (listaRF != null) {
            lista = new ArrayList<TO_ReciboFacturacion>();
            for (TbReciboFacturacion tbReciboFacturacion : listaRF) {
                TO_ReciboFacturacion torf;
                torf = Utiles_Convert_Entidad_TO.convierteTbReciboFacturacionATO(tbReciboFacturacion, true);
                lista.add(torf);
            }
        }
        if (listaNotas != null) {
            lista = lista == null ? new ArrayList<TO_ReciboFacturacion>() : lista;
            for (TbNota tbNota : listaNotas) {
                TO_ReciboFacturacion torc;
                torc = Utiles_Convert_Entidad_TO.convierteTbReciboFacturacionATO(tbNota, true);
                if(torc!=null)lista.add(torc);
            }
        }
        return lista;
    }
    
    @Override
    public TbConvenio registrarSolicitudYConvenioPorDecretoUrgencia(ObjetoRegistrarConvenio orc) throws Exception {
        Session s = null;
        TbSuministro tbSuministro;
        Transaction tx = null;
        TbConvenio tbConvenio = null;
        try {
            s = Sesion.getSesionComercial();
            Integer numSistemaEPS = Parametro.codSistemaEPS_SISGECO.getInt();
            validandoEstadoSistemaEPS(s, numSistemaEPS);
            tx = s.beginTransaction();
            tx.begin();
            tbSuministro = administrarSuministroDAOLocal.buscarSuministro_L(s, orc.getNumInscripcion());
            if (tbSuministro == null) {
                throw new ExceptionComercial("SUMINISTRO NO ENCONTRADO");
            }        
            if (!tbSuministro.getHabilitado()) {
                throw new ExceptionComercial("EL SUMINISTRO : " + tbSuministro.getNumInscripcion() + " SE ENCUENTRA ANULADO");
            }
            boolean isSuministroSubsidiadoOrCategoriaSocial = Boolean.TRUE;
            if(tbSuministro.getIdCorrCategoria() != null) {
                Parametro paramCategoriaPrincipalSuministro = Parametro.getCategoria(String.valueOf(tbSuministro.getIdCorrCategoria()));
                switch (paramCategoriaPrincipalSuministro) {
                    case IdCategoria_SOCIAL:
                        break;
                    default:
                         if (!tbSuministro.getFlagSubsidiado()) {
                             isSuministroSubsidiadoOrCategoriaSocial = Boolean.FALSE;
                         }
                        break;
                }
             }else {
                throw new ExceptionComercial("SUMINISTRO NO CUENTA CON CATEGORÍA");
            }
            validarTitularSuministroConvenioPorDecretoUrgencia(s, orc);
            tbConvenio = registrarConvenioPorDecretoUrgencia(s, orc, tbSuministro, isSuministroSubsidiadoOrCategoriaSocial);
            tx.commit();
        } catch (Exception e) {
            if (tx != null) {
                tx.rollback();
            }
            throw e;
        } finally {
            Sesion.cerrarSession(s);
        }
        return tbConvenio;
    }
    
    private void validarTitularSuministroConvenioPorDecretoUrgencia(Session session, ObjetoRegistrarConvenio orc) throws Exception{
        Parametro parametroTipoSolicitanteFraccionamiento = orc.getIdTipoSolicitanteConvenioT();
        Long numInscripcion = orc.getNumInscripcion();
        DatoSolicitanteDeclaraciones solicitante = orc.getSolicitante();
        switch (parametroTipoSolicitanteFraccionamiento) {
            case IdTipoSolicitanteConvenio_TITULAR:
                TbSuministroTitular tbSuministroTitular = session.createNamedQuery("TbSuministroTitular.findTitularSuministroHabilitadoBySuministro", TbSuministroTitular.class)
                	    .setParameter("numInscripcion", numInscripcion)
                        .setParameter("habilitado", Boolean.TRUE)
                	    .uniqueResultOptional()
                	    .orElse(null);
                
                if(tbSuministroTitular == null){
                    throw new ExceptionComercial("SUMINISTRO NO TIENE TITULAR HABILITADO");
                }
                String idTipoDocumentoSolicitante = solicitante.getIdTipoDocumentoT();
                String numDocumentoSolicitante = solicitante.getIdCliente();
                String idTipoDocumentoTitularSuministro = tbSuministroTitular.getTbCliente().getTbClientePK().getIdTipoDocumentoT();
                String numeroDocumentoTitularSuministro = tbSuministroTitular.getTbCliente().getTbClientePK().getIdCliente();
                String tipoDocumentoCarnetExtranjeria = Parametro.IdTipoDocumentoT_CARNET_EXTRANJERIA.getVal();
                if(tipoDocumentoCarnetExtranjeria.equals(idTipoDocumentoTitularSuministro) || tipoDocumentoCarnetExtranjeria.equals(idTipoDocumentoSolicitante)){
                    if(idTipoDocumentoSolicitante.compareTo(idTipoDocumentoTitularSuministro)!=0){
                        throw new ExceptionComercial("TIPO DE DOCUMENTO DEL SOLICITANTE ES DIFERENTE AL TIPO DE DOCUMENTO DEL TITULAR DE SUMINISTRO");
                    }
                    
                    if(numDocumentoSolicitante.compareTo(numeroDocumentoTitularSuministro)!=0){
                        throw new ExceptionComercial("NÚMERO DE DOCUMENTO DEL SOLICITANTE ES DIFERENTE AL NÚMERO DE DOCUMENTO DEL TITULAR DE SUMINISTRO");
                    }
                }
                break;
        }
    }
    private TbConvenio registrarConvenioPorDecretoUrgencia(Session s, ObjetoRegistrarConvenio orc, TbSuministro tbSuministro, boolean isSuministroSubsidiadoOrCategoriaSocial) throws Exception{
        TbConvenio tbConvenio;
        boolean suministroTieneClaseResidencial = validarSuministroSoloTieneClaseResidencial_FRACCIONAMIENTO_POR_DECRETO_URGENCIA(tbSuministro); //validarCategoriaSuministroConvenio_POR_DECRETO_URGENCIA(tbSuministro);
        TbConvenioSolicitante tbConvenioSolicitante = getTbConvenioSolicitante(orc);
        TbConveniosSuministro tbConveniosSuministro = getTbConveniosSuministro(orc);
        List<TbReciboFacturacion> listaTbReciboFacturacion = getListaTbReciboFacturacion(s, orc);
        List<TbNota> listaTbNota = getListaTbNota(s, orc);
        validarRecibosConvenio_POR_DECRETO_URGENCIA(tbSuministro.getNumInscripcion(), listaTbReciboFacturacion, suministroTieneClaseResidencial, isSuministroSubsidiadoOrCategoriaSocial, s);
        List<TbConvenioRecibos> listaTbConvenioRecibos = getListaTbConvenioRecibosPorDecretoUrgencia(listaTbReciboFacturacion, listaTbNota, s);
        Map<Object, List<TbConvenioRecibosCargos>> mapListaConvenioRecibosCargosFacturacion = getMapListaConvenioPorDecretoUrgenciaRecibosCargosFacturacion(listaTbConvenioRecibos, s);
        asignarEstadosRecibosEnConvenioPorDecretoUrgencia(listaTbReciboFacturacion, listaTbNota);
        tbConvenio = getTbConvenioPorDecretoUrgencia(orc, tbConveniosSuministro, listaTbConvenioRecibos, tbSuministro);
        List<TbConvenioCuotas> listConvenioCuotases = generarListaConvenioDecretoUrgenciaCuotas(orc.getConvenioCuota(), suministroTieneClaseResidencial);
        verificarMontosConvenioPorDecretoUrgencia(tbSuministro, listaTbConvenioRecibos, listConvenioCuotases);
        TbConvenioDeclaracionJurada01 tbConvenioDeclaracionJurada01 = getTbConvenioDeclaracionJurada01(orc, tbConvenio, tbSuministro);
        TbCuentaCorrienteDetalle cuentaCorrienteDetalle = getCuentaCorrienteDetalleParaConvenioPorDecretoUrgencia(s, tbConvenio);
        convenioDaoLocal.registrarConvenioPorDecretoUrgencia(s, tbConvenio, tbConvenioSolicitante, listConvenioCuotases, listaTbReciboFacturacion, listaTbNota, mapListaConvenioRecibosCargosFacturacion, tbConvenioDeclaracionJurada01, cuentaCorrienteDetalle, tbSuministro);
        return tbConvenio;
    }
    
    private List<TbConvenioRecibos> getListaTbConvenioRecibosPorDecretoUrgencia(List<TbReciboFacturacion> listaTbReciboFacturaciones, List<TbNota> listaTbNotas, Session s) throws Exception{
        List<TbConvenioRecibos> listaTbConvenioReciboses = new ArrayList<TbConvenioRecibos>(1);
        for (TbReciboFacturacion tbReciboFacturacion : listaTbReciboFacturaciones) {
            verlog.debug(tbReciboFacturacion.toString() + " " + tbReciboFacturacion.getIdEstadoReciboT());
            TbConvenioRecibos tbConvenioRecibos = new TbConvenioRecibos();
            tbConvenioRecibos.setFlagPendiente(Boolean.TRUE);
            Parametro param = Parametro.getEstadoPagoRF(tbReciboFacturacion.getIdEstadoReciboT());
            switch (param) {
                case IdEstadoPagoRF_PENDIENTE:
                case IdEstadoPagoRF_EN_NOTA_CREDITO:
                case IdEstadoPagoRF_EN_NOTA_DEBITO:    
                    break;
                default:
                    throw new ExceptionComercial("ESTADO ACTUAL DE RECIBO DE PENSIONES ES "+param.getDescripcion()+". NO SE PUEDE GENERAR FRACCIONAMIENTO POR DECRETO DE URGENCIA");
            }
            BigDecimal montoPendienteOriginal = getMontoPendienteOriginalReciboFacturacionConvenioDecretoUrgencia(tbReciboFacturacion.getTbReciboFacturacionCargosCollection(), s);
            tbConvenioRecibos.setMontoPendienteActual(montoPendienteOriginal);
            tbConvenioRecibos.setMontoPendienteOriginal(montoPendienteOriginal);
            tbConvenioRecibos.setTbReciboFacturacion(tbReciboFacturacion);
            tbConvenioRecibos.setTbReciboColateral(null);
            tbConvenioRecibos.setTbNota(null);
            listaTbConvenioReciboses.add(tbConvenioRecibos);
        }
        for (TbNota tbNota : listaTbNotas) {
            TbConvenioRecibos tbConvenioRecibos = new TbConvenioRecibos();
            tbConvenioRecibos.setFlagPendiente(Boolean.TRUE);
            //el monto pendiente original es la sumatoria de todos los cargos sin la cuota de convenio
            BigDecimal montoPendienteOriginal = getMontoPendienteOriginalNotaSinCuotaConvenio(tbNota.getTbNotaDetalleCargosCollection());
            tbConvenioRecibos.setMontoPendienteActual(montoPendienteOriginal);
            tbConvenioRecibos.setMontoPendienteOriginal(montoPendienteOriginal);
            tbConvenioRecibos.setFlagPendiente(montoPendienteOriginal.compareTo(BigDecimal.ZERO) != 0);
            tbConvenioRecibos.setTbReciboFacturacion(null);
            tbConvenioRecibos.setTbReciboColateral(null);
            tbConvenioRecibos.setTbNota(tbNota);
            listaTbConvenioReciboses.add(tbConvenioRecibos);
        }
        return listaTbConvenioReciboses;
    }
    private Map<Object, List<TbConvenioRecibosCargos>> getMapListaConvenioPorDecretoUrgenciaRecibosCargosFacturacion(List<TbConvenioRecibos> listaConvenioReciboses, Session s) throws Exception{
        HashMap<Object, List<TbConvenioRecibosCargos>> hm = new HashMap<Object, List<TbConvenioRecibosCargos>>(1);
        for (TbConvenioRecibos tbConvenioRecibos : listaConvenioReciboses) {
            TbReciboFacturacion tbReciboFacturacion = tbConvenioRecibos.getTbReciboFacturacion();
            TbNota tbNota = tbConvenioRecibos.getTbNota();
            if (tbReciboFacturacion != null) {
                List<TbConvenioRecibosCargos> listaConvenioRecibosCargos = getListaConvenioDecretoUrgenciaRecibosCargos(tbReciboFacturacion, s);
                hm.put(tbReciboFacturacion, listaConvenioRecibosCargos);
            } else if (tbNota != null) {
                List<TbConvenioRecibosCargos> listaConvenioRecibosCargos = getListaConvenioDecretoUrgenciaRecibosCargos(tbNota);
                hm.put(tbNota, listaConvenioRecibosCargos);
            }
        }
        return hm;
    }
    
    private List<TbConvenioRecibosCargos> getListaConvenioDecretoUrgenciaRecibosCargos(TbNota tbNota) {
        verlog.debug("\tNOTA " + tbNota.getIdCorrTbNota());
        List<TbConvenioRecibosCargos> lista = new ArrayList<TbConvenioRecibosCargos>(1);
        verlog.debug("\t\tRECIBO PENDIENTE");
        Collection<TbNotaDetalleCargos> tbNotaDetalleCargosCollection = tbNota.getTbNotaDetalleCargosCollection();
        for (TbNotaDetalleCargos tbNotaDetalleCargos : tbNotaDetalleCargosCollection) {
            if (!Parametro.IdConcepto_CuotaConvenio.compare(String.valueOf(tbNotaDetalleCargos.getTbConceptos().getIdConcepto()))) {
                TbConvenioRecibosCargos tbConvenioRecibosCargos = new TbConvenioRecibosCargos();
                tbConvenioRecibosCargos.setIdConcepto(tbNotaDetalleCargos.getTbConceptos().getIdConcepto());
                tbConvenioRecibosCargos.setConceptoCargo(tbNotaDetalleCargos.getConceptoCargo());
                tbConvenioRecibosCargos.setFlagPendiente(tbNotaDetalleCargos.getMontoNota().compareTo(BigDecimal.ZERO) != 0);
                tbConvenioRecibosCargos.setMontoPendienteActual(tbNotaDetalleCargos.getMontoNota());
                tbConvenioRecibosCargos.setMontoPendienteOriginal(tbNotaDetalleCargos.getMontoNota());
                lista.add(tbConvenioRecibosCargos);
            }
        }
        return lista;
    }
    
    private void asignarEstadosRecibosEnConvenioPorDecretoUrgencia(List<TbReciboFacturacion> listaTbReciboFacturacion, List<TbNota> listaTbNota) throws Exception{
        for (TbReciboFacturacion rf : listaTbReciboFacturacion) {
            Parametro param = Parametro.getEstadoPagoRF(rf.getIdEstadoReciboT());
            switch (param) {
                case IdEstadoPagoRF_PENDIENTE:
                case IdEstadoPagoRF_EN_NOTA_CREDITO:
                case IdEstadoPagoRF_EN_NOTA_DEBITO:    
                    break;
                default:
                    throw new ExceptionComercial("ESTADO ACTUAL DE RECIBO DE PENSIONES ES "+param.getDescripcion()+". NO SE PUEDE GENERAR FRACCIONAMIENTO POR DECRETO DE URGENCIA");
            }
            rf.setIdEstadoReciboT(Short.valueOf(Parametro.IdEstadoPagoRF_PENDIENTE_CONVENIO.getVal()));
            rf.setFlagEnConvenio(Boolean.TRUE);
        }
        for (TbNota nota : listaTbNota) {
            if (nota.getIdEstadoNotaT() != Short.parseShort(Parametro.IdEstadoPagoN_PENDIENTE.getVal())) {
                Parametro param = Parametro.getEstadoPagoN(nota.getIdEstadoNotaT());
                throw new ExceptionComercial("ESTADO ACTUAL DE NOTA ES "+param.getDescripcion()+". NO SE PUEDE GENERAR CONVENIO");
            }
            nota.setIdEstadoNotaT(Short.valueOf(Parametro.IdEstadoPagoN_PENDIENTE_CONVENIO.getVal()));
            nota.setFlagEnConvenio(Boolean.TRUE);
        }
    }
    private TbConvenio getTbConvenioPorDecretoUrgencia(ObjetoRegistrarConvenio orc, TbConveniosSuministro tbConveniosSuministro, List<TbConvenioRecibos> listaTbConvenioRecibos, TbSuministro tbSuministro) {
        TbConvenio tbConvenio = new TbConvenio();
        Date date = Calendar.getInstance().getTime();
        Parametro parametro = Parametro.idUsuarioSistema_USUARIO_WEB;
        tbConvenio.setFechaCelebracion(date);
        tbConvenio.setFechaTermino(null);
        tbConvenio.setHoraCelebracion(date);
        tbConvenio.setIdProvincia(tbSuministro.getIdProvincia());
        tbConvenio.setIdDistrito(tbSuministro.getIdDistrito());
        tbConvenio.setNumInscripcion(tbSuministro.getNumInscripcion());
        tbConvenio.setIdUsuarioRegistro(parametro.getVal());
        tbConvenio.setNombreUsuarioRegistro(parametro.getDescripcion());
        tbConvenio.setIdUsuarioAnulado(null);
        tbConvenio.setNombreUsuarioAnulado(null);
        tbConvenio.setIdTipoSolicitanteConvenioT(orc.getIdTipoSolicitanteConvenioT().getVal());

        tbConvenio.setIdEstadoConvenioT(Parametro.IdEstadoConvenio_ACTIVO.getVal());
        tbConvenio.setIdTipoConvenioT(orc.getIdTipoConvenioT().getVal());
        tbConvenio.setTbConveniosSuministro(tbConveniosSuministro);
        tbConvenio.setTbConvenioRecibosCollection(listaTbConvenioRecibos);
        tbConvenio.setNumCuotas(orc.getConvenioCuota().getCantidadCuotas()); 
        tbConvenio.setIdTipoPlataformaT(Parametro.idTipoPlataformaT_PAGINA_WEB.getInt()); 
        return tbConvenio;
    }
    private void verificarMontosConvenioPorDecretoUrgencia(TbSuministro tbSuministro, List<TbConvenioRecibos> listConvRecibos, List<TbConvenioCuotas> listCuotas) throws Exception {
        BigDecimal totalDeuda = BigDecimal.ZERO;
        BigDecimal totalCuotas = BigDecimal.ZERO;
        BigDecimal diferencia;
        TbNota nota;
        BigDecimal montorecibo;
        if (listConvRecibos != null && !listConvRecibos.isEmpty()){
            for (TbConvenioRecibos recibo:listConvRecibos) {
                nota = recibo.getTbNota();            
                if((nota != null && Parametro.IdTipoNotaT_CREDITO.compare(String.valueOf(nota.getIdTipoNota())))){
                    montorecibo = recibo.getMontoPendienteOriginal().negate();
                } else {
                    montorecibo = recibo.getMontoPendienteOriginal();
                }
                totalDeuda = totalDeuda.add(montorecibo);
            }
        }
        /*Verifica si el monto de las cuotas coincide con el total de deuda*/
        if (listCuotas != null && !listCuotas.isEmpty()) {
            for (TbConvenioCuotas cuota:listCuotas) {
                totalCuotas = totalCuotas.add(cuota.getMonto());
            }
        }
        diferencia = (totalDeuda.subtract(totalCuotas)).abs();
        if (diferencia.compareTo(BigDecimal.ZERO) > 0)
            throw new ExceptionConvenio("EL SISTEMA NO PERMITE REFINANCIAR LA DEUDA DEL SUMINISTRO "+tbSuministro.getNumInscripcion()+", PORQUE EXISTE UNA DIFERENCIA DE " + diferencia + " MAYOR IGUAL A UNO, ENTRE EL TOTAL DE LA DEUDA EN RECIBOS Y EL MONTO TOTAL DE LAS CUOTAS");        
    }
    
    private TbCuentaCorrienteDetalle getCuentaCorrienteDetalleParaConvenioPorDecretoUrgencia(Session s, TbConvenio tbConvenio) throws Exception {
        List<TbConvenioRecibos> listaTbConvenioRecibosFacturacion = new ArrayList<TbConvenioRecibos>(tbConvenio.getTbConvenioRecibosCollection());
        BigDecimal montoDeuda = BigDecimal.ZERO;
        for (TbConvenioRecibos temRecibos : listaTbConvenioRecibosFacturacion) {
            BigDecimal montoPendienteOriginal = BigDecimal.ZERO;
            TbNota tbNota = temRecibos.getTbNota();
            if (tbNota != null) {
                Parametro tipoNota = Parametro.getTipoNota(tbNota.getIdTipoNota());
                if (tipoNota != null) {
                    switch (tipoNota) {
                        case IdTipoNotaT_CREDITO:
                            montoPendienteOriginal = temRecibos.getMontoPendienteOriginal().negate();
                            break;
                        case IdTipoNotaT_DEBITO:
                            montoPendienteOriginal = temRecibos.getMontoPendienteOriginal();
                            break;
                    }
                }
            }else{
                montoPendienteOriginal = temRecibos.getMontoPendienteOriginal();
            }
            montoDeuda = montoDeuda.add(montoPendienteOriginal);
        }
        long numInscripcion = tbConvenio.getNumInscripcion();
        Date now = Calendar.getInstance().getTime();
        BigDecimal saldoSuministro = tbSuministroFacadeLocal.getSaldoSuministroCtaCte(s, numInscripcion);

        TbCuentaCorrienteDetalle corrienteDetalle = new TbCuentaCorrienteDetalle();
        corrienteDetalle.setFecha(now);
        corrienteDetalle.setHora(now);
        corrienteDetalle.setIdCorrConceptoCuentaCorriente(Parametro.IdConceptoCTACTE_GENERACION_FRACCIONAMIENTO_DU.getInt());
        corrienteDetalle.setMontoAbono(montoDeuda);
        corrienteDetalle.setMontoCargo(montoDeuda);
        corrienteDetalle.setMontoSaldo(saldoSuministro);
        corrienteDetalle.setTbConvenio(tbConvenio);
        corrienteDetalle.setTbCuentaCorriente(new TbCuentaCorriente(numInscripcion));
        return corrienteDetalle;
    }
    
    public List<TbConvenioCuotas> generarListaConvenioDecretoUrgenciaCuotas(final ConvenioCuota convenioCuota, boolean suministroTieneClaseResidencial) throws Exception{
        List<TbConvenioCuotas> listaTbConvenioCuotases = new ArrayList<TbConvenioCuotas>(1);
        Fecha miFecha;
        Calendar calendario = Calendar.getInstance();
        BigDecimal montoPlazo = convenioCuota.getMontoPlazo();
        BigDecimal amortizacionCapitalPagar;
        int maximoCuotasClaseResidencialConvenioUrgencia = servicioParametros.getMaxNumCuotasClaseResidencialConvenioDU();
        int maximoCuotasClaseNOResidencialConvenioUrgencia = servicioParametros.getMaxNumCuotasClaseNOResidencialConvenioDU();
        int maximoCuotasPermitadas;
        String mensajeEspecial;
        BigDecimal cantidadCuotasEnviadaPorVista = new BigDecimal(convenioCuota.getCantidadCuotas());
        BigDecimal montoCuotaMensualEnviadaPorVista = convenioCuota.getCuotaMensual();
        BigDecimal montoCuotaCalculada = montoPlazo.divide(cantidadCuotasEnviadaPorVista,2,BigDecimal.ROUND_HALF_UP);
        if(suministroTieneClaseResidencial){
            maximoCuotasPermitadas = maximoCuotasClaseResidencialConvenioUrgencia;
            mensajeEspecial = "RESIDENCIAL";
        }else{
           maximoCuotasPermitadas = maximoCuotasClaseNOResidencialConvenioUrgencia; 
           mensajeEspecial = "NO RESIDENCIAL";
        }
        if(convenioCuota.getCantidadCuotas() > maximoCuotasPermitadas){
            throw new ExceptionComercial("NÚMERO DE "+cantidadCuotasEnviadaPorVista+" CUOTAS SUPERA EL MÁXIMO DE NÚMERO DE CUOTAS PERMITIDAS("+maximoCuotasClaseResidencialConvenioUrgencia+") PARA LA CLASE "+mensajeEspecial);
        }
        if(montoCuotaMensualEnviadaPorVista.compareTo(montoCuotaCalculada)!=0){
            throw new ExceptionComercial("MONTO DE CUOTA CALCULADA DE S/"+montoCuotaCalculada+" ES DIFERENTE AL MONTO DE LA CUOTA ENVIADA POR VISTA DE S/"+montoCuotaMensualEnviadaPorVista);
        }
        for (int i = 0; i <= convenioCuota.getCantidadCuotas(); i++) {
            TbConvenioCuotasPK tbConvenioCuotasPK = new TbConvenioCuotasPK(convenioCuota.getIdCorrConvenios(), i);
            TbConvenioCuotas tbConvenioCuotas = new TbConvenioCuotas(tbConvenioCuotasPK);
            tbConvenioCuotas.setInteres(BigDecimal.ZERO);
            if (i == 0) {
                tbConvenioCuotas.setIdEstadoCuotaT(Parametro.IdEstadoCuotaConvenioT_CANCELADA.getVal());
                tbConvenioCuotas.setMonto(BigDecimal.ZERO);
                tbConvenioCuotas.setFlagCuotaInicial(Boolean.TRUE);
            } else {
                tbConvenioCuotas.setIdEstadoCuotaT(Parametro.IdEstadoCuotaConvenioT_PENDIENTE.getVal());
                amortizacionCapitalPagar = convenioCuota.getCuotaMensual();
                if (i == convenioCuota.getCantidadCuotas()) {
                    tbConvenioCuotas.setMonto(montoPlazo);
                } else {
                    tbConvenioCuotas.setMonto(amortizacionCapitalPagar);
                    montoPlazo = montoPlazo.subtract(amortizacionCapitalPagar);
                }
                tbConvenioCuotas.setFlagCuotaInicial(Boolean.FALSE);
                calendario.add(Calendar.MONTH, 1);
            }
            miFecha = new Fecha(calendario.getTime());
            tbConvenioCuotas.setAnio(miFecha.getAnio());
            int mesSiguiente = miFecha.getMes() + 1;
            tbConvenioCuotas.setMes(mesSiguiente);
            listaTbConvenioCuotases.add(tbConvenioCuotas);
        }
        return listaTbConvenioCuotases;
    }
    
    private BigDecimal getMontoPendienteOriginalReciboFacturacionConvenioDecretoUrgencia(Collection<TbReciboFacturacionCargos> listCargos, Session s) {
        BigDecimal montoPendienteOriginal = new BigDecimal(0);
        for (TbReciboFacturacionCargos cargo : listCargos) {
            String idConceptoRecibo = cargo.getTbConceptos().getIdConcepto().toString();
            boolean sumarMontoConcepto = Boolean.TRUE;
            if (idConceptoRecibo.equals(Parametro.IdConcepto_CuotaConvenio.getVal())) {
                Long idConvenioQueCuotaVaEntrarFraccionamiento = cargo.getIdCorrConvenios();
                TbConvenio tbConvenio = s.createNamedQuery("TbConvenio.findByIdCorrConvenios", TbConvenio.class)
                	    .setParameter("idCorrConvenios", idConvenioQueCuotaVaEntrarFraccionamiento)
                	    .uniqueResultOptional()
                	    .orElse(null);
                
                if(tbConvenio == null){
                    throw new ExceptionComercial("CONVENIO N° "+idConvenioQueCuotaVaEntrarFraccionamiento+"NO SE ENCUENTRA REGISTRADO EN EL SISTEMA.");
                }
                String IdEstadoConvenio = tbConvenio.getIdEstadoConvenioT();
                if(IdEstadoConvenio.compareTo(Parametro.IdEstadoConvenio_ANULADO.getVal()) == 0){
                    sumarMontoConcepto = Boolean.FALSE;
                }
            }
            if(sumarMontoConcepto){
                montoPendienteOriginal = montoPendienteOriginal.add(cargo.getMontoCargado());
            }
        }
        return montoPendienteOriginal;
    }
    
    private List<TbConvenioRecibosCargos> getListaConvenioDecretoUrgenciaRecibosCargos(TbReciboFacturacion tbReciboFacturacion, Session s) throws Exception{
        List<TbConvenioRecibosCargos> lista = new ArrayList<TbConvenioRecibosCargos>(1);
        Parametro param = Parametro.getEstadoPagoRF(tbReciboFacturacion.getIdEstadoReciboT());
        switch (param) {
            case IdEstadoPagoRF_PENDIENTE:
            case IdEstadoPagoRF_EN_NOTA_CREDITO:
            case IdEstadoPagoRF_EN_NOTA_DEBITO:    
                break;
            default:
                throw new ExceptionComercial("ESTADO ACTUAL DE RECIBO DE PENSIONES ES "+param.getDescripcion()+". NO SE PUEDE GENERAR FRACCIONAMIENTO POR DECRETO DE URGENCIA");
        }
        
        Collection<TbReciboFacturacionCargos> tbReciboFacturacionCargosCollection = tbReciboFacturacion.getTbReciboFacturacionCargosCollection();
        for (TbReciboFacturacionCargos tbReciboFacturacionCargos : tbReciboFacturacionCargosCollection) {
            TbConvenioRecibosCargos tbConvenioRecibosCargos = null;
            String idConcepto = String.valueOf(tbReciboFacturacionCargos.getTbConceptos().getIdConcepto());
            if (Parametro.IdConcepto_CuotaConvenio.compare(idConcepto)) {
                Long idConvenioQueCuotaVaEntrarFraccionamiento = tbReciboFacturacionCargos.getIdCorrConvenios();
                TbConvenio tbConvenio = s.createNamedQuery("TbConvenio.findByIdCorrConvenios", TbConvenio.class)
                	    .setParameter("idCorrConvenios", idConvenioQueCuotaVaEntrarFraccionamiento)
                	    .uniqueResultOptional()
                	    .orElse(null);

                
                if(tbConvenio == null){
                    throw new ExceptionComercial("CONVENIO N° "+idConvenioQueCuotaVaEntrarFraccionamiento+"NO SE ENCUENTRA REGISTRADO EN EL SISTEMA.");
                }
                String IdEstadoConvenio = tbConvenio.getIdEstadoConvenioT();
                if(IdEstadoConvenio.compareTo(Parametro.IdEstadoConvenio_ANULADO.getVal()) != 0){
                    tbConvenioRecibosCargos = new TbConvenioRecibosCargos();
                    tbConvenioRecibosCargos.setIdConcepto(tbReciboFacturacionCargos.getTbConceptos().getIdConcepto());
                    tbConvenioRecibosCargos.setConceptoCargo(tbReciboFacturacionCargos.getConceptoCargo());
                    tbConvenioRecibosCargos.setFlagPendiente(tbReciboFacturacionCargos.getMontoCargado().compareTo(BigDecimal.ZERO) != 0);
                    tbConvenioRecibosCargos.setMontoPendienteActual(tbReciboFacturacionCargos.getMontoCargado());
                    tbConvenioRecibosCargos.setMontoPendienteOriginal(tbReciboFacturacionCargos.getMontoCargado());
                    tbConvenioRecibosCargos.setIdConvenio(tbReciboFacturacionCargos.getIdCorrConvenios());
                    tbConvenioRecibosCargos.setNumCuota(tbReciboFacturacionCargos.getNumCuota());
                    lista.add(tbConvenioRecibosCargos);
                }
            }else{
                tbConvenioRecibosCargos = new TbConvenioRecibosCargos();
                tbConvenioRecibosCargos.setIdConcepto(tbReciboFacturacionCargos.getTbConceptos().getIdConcepto());
                tbConvenioRecibosCargos.setConceptoCargo(tbReciboFacturacionCargos.getConceptoCargo());
                tbConvenioRecibosCargos.setFlagPendiente(tbReciboFacturacionCargos.getMontoCargado().compareTo(BigDecimal.ZERO) != 0);
                tbConvenioRecibosCargos.setMontoPendienteActual(tbReciboFacturacionCargos.getMontoCargado());
                tbConvenioRecibosCargos.setMontoPendienteOriginal(tbReciboFacturacionCargos.getMontoCargado());
                if(Parametro.IdConcepto_FONAVI.compare(idConcepto)) {
                    tbConvenioRecibosCargos.setIdConvenio(tbReciboFacturacionCargos.getIdCorrConvenios());
                    tbConvenioRecibosCargos.setNumCuota(tbReciboFacturacionCargos.getNumCuota());
                }
                lista.add(tbConvenioRecibosCargos);
            }
        }
        
        return lista;
    }
    
    private void validandoEstadoSistemaEPS(Session s, Integer numSistemaEPS) throws ExceptionComercial {
        TbSistemaEps tbSistemaEps = s.createNamedQuery("TbSistemaEps.findByIdSistema", TbSistemaEps.class)
        	    .setParameter("idSistema", numSistemaEPS)
        	    .uniqueResultOptional()
        	    .orElse(null);

        
        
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
    
     private void validarRecibosConvenioParaSolicitudConvenio(List<TbReciboFacturacion> listaRecibos, Session session) throws ExceptionComercial {        
        long idConceptoCuotaConvenio = Parametro.IdConcepto_CuotaConvenio.getLong();
        long idConceptoCuotaFraccionamiento = Parametro.IdConcepto_CuotaFraccionamientoDU.getLong();
        if (listaRecibos != null) {
            for (TbReciboFacturacion tbReciboFacturacion : listaRecibos) {
                int anioRecibo = tbReciboFacturacion.getAnioFacturacion();
                int mesRecibo = tbReciboFacturacion.getMesFacturacion();
                Collection<TbReciboFacturacionCargos> listaTbReciboFacturacionCargos = tbReciboFacturacion.getTbReciboFacturacionCargosCollection();
                for(TbReciboFacturacionCargos tbReciboFacturacionCargos : listaTbReciboFacturacionCargos){
                    long idConceptoFacturadoReciboPensiones = tbReciboFacturacionCargos.getTbConceptos().getIdConcepto();
                    TbConvenio tbConvenio = null;
                    if(idConceptoFacturadoReciboPensiones == idConceptoCuotaConvenio || idConceptoFacturadoReciboPensiones == idConceptoCuotaFraccionamiento){
                        
                        tbConvenio = session.createNamedQuery("TbConvenio.findByIdCorrConvenios", TbConvenio.class)
                        	    .setParameter("idCorrConvenios", tbReciboFacturacionCargos.getIdCorrConvenios())
                        	    .uniqueResultOptional()
                        	    .orElse(null);
                        
                        
                        if(tbConvenio == null) throw new ExceptionComercial("RECIBO DEL PERIODO "+String.format("%02d", mesRecibo)+"/"+anioRecibo+", CONTIENE CUOTA DE CONVENIO. PERO EL CONVENIO N° "+tbReciboFacturacionCargos.getIdCorrConvenios()+" NO SE ENCUENTRA REGISTRADO EN EL SISTEMA. DEBE ACERCARSE A NUESTRA OFICINA PRINCIPAL.");                        
                    }
                    if(tbConvenio != null){
                        Parametro paramTipoConvenio = Parametro.getTipoConvenio(tbConvenio.getIdTipoConvenioT());
                        String IdEstadoConvenio = tbConvenio.getIdEstadoConvenioT();
                        if(IdEstadoConvenio.compareTo(Parametro.IdEstadoConvenio_ANULADO.getVal()) == 0) throw new ExceptionComercial("RECIBO DEL PERIODO "+String.format("%02d", mesRecibo)+"/"+anioRecibo+", CONTIENE CUOTA DE CONVENIO "+paramTipoConvenio.getDescripcion()+" PERO EL CONVENIO ESTÁ "+Parametro.IdEstadoConvenio_ANULADO.getDescripcion()+". ");                        
                        if(paramTipoConvenio.equals(Parametro.IdTipoConvenio_POR_DECRETO_URGENCIA_036_2020)) throw new ExceptionComercial("RECIBO DEL PERIODO "+String.format("%02d", mesRecibo)+"/"+anioRecibo+", CONTIENE CUOTA DE CONVENIO "+paramTipoConvenio.getDescripcion()+". NO SE PREOCUPE, NOSOTROS AGREGAREMOS LOS RECIBOS QUE ESTÁN DENTRO DEL PERIODO DE URGENCIA Y QUE NO FUERON CONSIDERADOS EN SU SOLICITUD DE FRACCIONAMIENTO.");                        
                    }
                }
            }
        }
    }
     
    private boolean isSuministroConsumoAsignadoPeriodoBase(Long numInscripcion, int anio, int mes, Session s) {
        boolean isSuministroConsumoAsignadoPeriodoBase = Boolean.TRUE;
        TbReciboFacturacion tbReciboFacturacion = s.createNamedQuery("TbReciboFacturacion.findByNumInscripcionPeriodo", TbReciboFacturacion.class)
        	    .setParameter("numInscripcion", numInscripcion)
        		.setParameter("anioFacturacion", anio)
        		.setParameter("mesFacturacion", mes)
        	    .uniqueResultOptional()
        	    .orElse(null);
        
        
        if(tbReciboFacturacion != null) {
            String idOrigenConsumo = tbReciboFacturacion.getIdOrigenConsumoT();
            if(idOrigenConsumo != null && !idOrigenConsumo.equals(Parametro.IdOrigenConsumo_Asignado.getVal())) {
                isSuministroConsumoAsignadoPeriodoBase = Boolean.FALSE;
            }
        }
        return isSuministroConsumoAsignadoPeriodoBase;
    }
    
    @Override
    public RespuestaData evaluarSuministroParaAgregarReciboNotasAFraccionamientoPorDU(long numInscripcion) throws Exception {        
        Session session = null;
        RespuestaData respuestaData = new RespuestaData();
        try {            
            session = Sesion.getSesionComercial();
            TbSuministro tbSuministro = administrarSuministroDAOLocal.buscarSuministro_L(session, numInscripcion);
            verificarSuministroTieneFraccionamientoPorDU(session, tbSuministro, respuestaData);
            List<TbReciboFacturacion> listaRecibos = convenioDaoLocal.buscarRecibosFacturacionPorEstado(session, numInscripcion, Parametro.IdEstadoPagoRF_PENDIENTE, Parametro.IdEstadoPagoRF_EN_NOTA_CREDITO, Parametro.IdEstadoPagoRF_EN_NOTA_DEBITO);
            List<TbNota> listaNotas = convenioDaoLocal.buscarNotasPorEstado(session, numInscripcion, Parametro.IdEstadoPagoN_PENDIENTE);
            listaRecibos = filtrarRecibosPOR_DEUDA(listaRecibos);
            listaNotas = filtrarNotasPOR_DEUDA(listaNotas);
            boolean suministroTieneClaseResidencial = validarSuministroSoloTieneClaseResidencial_FRACCIONAMIENTO_POR_DECRETO_URGENCIA(tbSuministro);
            boolean isSuministroSubsidiadoOrCategoriaSocial = Boolean.FALSE;
            if(tbSuministro.getIdCorrCategoria() == null) {
                throw new ExceptionComercial("SUMINISTRO NO CUENTA CON CATEGORÍA");
            }
            if (tbSuministro.getIdCorrCategoria() == Parametro.IdCategoria_SOCIAL.getInt() || tbSuministro.getFlagSubsidiado()) {
                isSuministroSubsidiadoOrCategoriaSocial = Boolean.TRUE;
            }
            //***************
            List<TbReciboFacturacion> listaRecibosConvenioDU = filtrarRecibosConvenio_POR_DECRETO_URGENCIA(numInscripcion, listaRecibos, isSuministroSubsidiadoOrCategoriaSocial, session);
            if(listaRecibosConvenioDU == null) throw new ExceptionComercial("NO TIENE RECIBOS PENDIENTES DE PAGO");            
            if(listaRecibosConvenioDU.isEmpty()) throw new ExceptionComercial("NO SE ENCONTRARON RECIBOS PENDIENTES DE PAGO QUE ESTÉN DENTRO DEL PERIODO DE DECRETO DE URGENCIA");
            listaRecibosConvenioDU = filtrandoRecibosQueCumplanConvenio_POR_DECRETO_URGENCIA(numInscripcion, listaRecibosConvenioDU, suministroTieneClaseResidencial, isSuministroSubsidiadoOrCategoriaSocial, session);
            
            List<TbNota> listaNotasConvenioDU = filtrarNotasConvenio_POR_DECRETO_URGENCIA(numInscripcion, listaNotas, isSuministroSubsidiadoOrCategoriaSocial, session);
            List<TO_ReciboFacturacion> listaTOReciboFacturacion = obtenerListaTORecibosFacturacionNotasConvenio_DU(listaRecibosConvenioDU, listaNotasConvenioDU);
            Collections.sort(listaTOReciboFacturacion);
            validandoListaRecibosParaAgregarAFraccionamiento_POR_DECRETO_URGENCIA(listaTOReciboFacturacion);
           //****************
            TO_SuministroHeader suministroHeader = Utiles_Convert_Entidad_TO.convierteSuministroHeaderATO(tbSuministro);
            TO_Cliente tbClientePropietario = getClientePropietarioSuministro(session, numInscripcion);
            tbClientePropietario.setNombreTitularSuministro(tbSuministro.getNombreTitularSuministro());
            List<TO_ObjetoTipo> tOCategoriasSuministro = getTOCategoriasSuministro(tbSuministro);
            
            respuestaData.setSuministroHeader(suministroHeader);
            respuestaData.setListaReciboFacturacion(listaTOReciboFacturacion);
            respuestaData.setCliente(tbClientePropietario);
            respuestaData.setListCategorias(tOCategoriasSuministro);
            respuestaData.setTotalDeuda(getTotalDeudaRefinanciarConvenio(listaTOReciboFacturacion, null));
            respuestaData.setTotalRecibos(listaTOReciboFacturacion.size());
        } catch (RuntimeException e) {  
            throw e;
        } finally {
            Sesion.cerrarSession(session);
        }
        return respuestaData;
    }
    
    private void verificarSuministroTieneFraccionamientoPorDU(Session session, TbSuministro tbSuministro, RespuestaData respuestaData) {
        if(tbSuministro == null) {
            throw new ExceptionComercial("SUMINISTRO NO ENCONTRADO");
        }
        if (!tbSuministro.getHabilitado()) {
            throw new ExceptionComercial("SUMINISTRO : " + tbSuministro.getNumInscripcion() + " SE ENCUENTRA ANULADO");
        }
        List<TbConvenio> listaTbConvenio = session.createNamedQuery("TbConvenio.findByNumInscripcionIdTipoConvenioTIdEstadoConvenioT", TbConvenio.class)
                .setParameter("numInscripcion", tbSuministro.getNumInscripcion())
                .setParameter("idTipoConvenioT", Parametro.IdTipoConvenio_POR_DECRETO_URGENCIA_036_2020.getVal())
                .setParameter("idEstadoConvenioT", Parametro.IdEstadoConvenio_ACTIVO.getVal())
                .list();
        
        if(listaTbConvenio == null || listaTbConvenio.isEmpty()) {
            throw new ExceptionComercial("SUMINISTRO NO TIENE FRACCIONAMIENTO POR DECRETO DE URGENCIA N° 036-2020");
        }
        
        for(TbConvenio tbConvenio: listaTbConvenio){
            List<TbConvenioCuotas> listaCuotasPendientes =  session.createNamedQuery("TbConvenioCuotas.findByConvenioCuotaPorIdCorrConveniosIdEstadoCuotaT", TbConvenioCuotas.class)
                    .setParameter("idCorrConvenios", tbConvenio.getIdCorrConvenios())
                    .setParameter("idEstadoCuotaT", Parametro.IdEstadoCuotaConvenioT_PENDIENTE.getVal())
                    .list();
                
            
            if(listaCuotasPendientes == null || listaCuotasPendientes.size() == 0) {
                throw new ExceptionComercial("FRACCIONAMIENTO POR DU NO TIENE CUOTAS PENDIENTES");
            }
            if(respuestaData != null){
                int cuotasMaximasAGenerar = servicioParametros.getMaxNumCuotasClaseResidencialConvenioDU() - (tbConvenio.getNumCuotas() - listaCuotasPendientes.size());
                respuestaData.setIdCorrFraccionamientoAgregarRecibos(tbConvenio.getIdCorrConvenios());
                respuestaData.setCuotasMaximasAGenerar(cuotasMaximasAGenerar);
                respuestaData.setNumCuotasPendientesFraccionamiento(listaCuotasPendientes.size());
            }
            break;
        }
    }
    
    private void validandoListaRecibosParaAgregarAFraccionamiento_POR_DECRETO_URGENCIA(List<TO_ReciboFacturacion> listaTOReciboFacturacion) throws ExceptionComercial {
        if(listaTOReciboFacturacion != null && !listaTOReciboFacturacion.isEmpty()){
            BigDecimal montoSumatoriaRecibosParaFraccionamiento = BigDecimal.ZERO;
            BigDecimal bigDecimalZero = BigDecimal.ZERO;
            for(TO_ReciboFacturacion tO_ReciboFacturacion : listaTOReciboFacturacion){
                System.out.println("CodigoRecibo: "+tO_ReciboFacturacion.getCodigoRecibo()+", CodigoNota: "+tO_ReciboFacturacion.getCodigoNota()+", MontoTotal: "+tO_ReciboFacturacion.getMontoTotal());
                montoSumatoriaRecibosParaFraccionamiento = montoSumatoriaRecibosParaFraccionamiento.add(tO_ReciboFacturacion.getMontoTotal());
            }
            if(montoSumatoriaRecibosParaFraccionamiento.compareTo(bigDecimalZero) < 0){
                throw new ExceptionComercial("SUMATORIA DE DOCUMENTOS QUE VAN A ENTRAR A FRACCIONAMIENTO ES NEGATIVA: "+montoSumatoriaRecibosParaFraccionamiento+". NO SE PUEDEN AGREGAR A FRACCIONAMIENTO POR DECRETO DE URGENCIA");
            }
        }
    }
    
    @Override
    public TbConvenio agregandoReciboNotasAFraccionamientoPorDU(ObjetoRegistrarConvenio orc) throws Exception {
        TbConvenio tbConvenio = null;
        Session s = null;
        TbSuministro tbSuministro;
        Transaction tx = null;
        TbUsuario usuario;
        try {
            s = Sesion.getSesionComercial();
            tx = s.beginTransaction();
            tx.begin();
            tbSuministro = administrarSuministroDAOLocal.buscarSuministro_L(s, orc.getNumInscripcion());
            usuario = servicioUsuario.getUsuario();
            boolean isSuministroSubsidiadoOrCategoriaSocial = Boolean.TRUE;
            if(tbSuministro.getIdCorrCategoria() != null) {
                Parametro paramCategoriaPrincipalSuministro = Parametro.getCategoria(String.valueOf(tbSuministro.getIdCorrCategoria()));
                switch (paramCategoriaPrincipalSuministro) {
                    case IdCategoria_SOCIAL:
                        break;
                    default:
                         if (!tbSuministro.getFlagSubsidiado()) {
                             isSuministroSubsidiadoOrCategoriaSocial = Boolean.FALSE;
                         }
                        break;
                }
             }else {
                throw new ExceptionComercial("SUMINISTRO NO CUENTA CON CATEGORÍA");
            }
            verificarSuministroTieneFraccionamientoPorDU(s, tbSuministro, null);
            tbConvenio = agregandoReciboNotasAFraccionamientoPorDU(s, orc, tbSuministro, usuario, isSuministroSubsidiadoOrCategoriaSocial);
            tx.commit();
        } catch (Exception e) {
            if (tx != null) {
                tx.rollback();
            }
            throw e;
        } finally {
            Sesion.cerrarSession(s);
        }
        return tbConvenio;
    }
    
    private TbConvenio agregandoReciboNotasAFraccionamientoPorDU(Session s, ObjetoRegistrarConvenio orc, TbSuministro tbSuministro, TbUsuario usuario, boolean isSuministroSubsidiadoOrCategoriaSocial) throws Exception{
        TbConvenio tbConvenio;
        List<TbReciboFacturacion> listaTbReciboFacturacion = getListaTbReciboFacturacion(s, orc);
        List<TbNota> listaTbNota = getListaTbNota(s, orc);
        boolean suministroTieneClaseResidencial = validarSuministroSoloTieneClaseResidencial_FRACCIONAMIENTO_POR_DECRETO_URGENCIA(tbSuministro);
        validarRecibosConvenio_POR_DECRETO_URGENCIA(tbSuministro.getNumInscripcion(), listaTbReciboFacturacion, suministroTieneClaseResidencial, isSuministroSubsidiadoOrCategoriaSocial, s);
        List<TbConvenioRecibos> listaTbConvenioRecibos = getListaTbConvenioRecibosPorDecretoUrgencia(listaTbReciboFacturacion, listaTbNota, s);
        Map<Object, List<TbConvenioRecibosCargos>> mapListaConvenioRecibosCargosFacturacion = getMapListaConvenioPorDecretoUrgenciaRecibosCargosFacturacion(listaTbConvenioRecibos, s);
        asignarEstadosRecibosEnConvenioPorDecretoUrgencia(listaTbReciboFacturacion, listaTbNota);
        tbConvenio = getTbConvenioPorDecretoUrgenciaParaAgregarReciboNotasAFraccionamientoPorDU(s, orc, usuario);
        List<TbConvenioCuotas> listConvenioCuotases = actualizarCuotasConvenioDecretoUrgencia(s, tbConvenio, listaTbConvenioRecibos, orc.getNuevoNumCuotasFraccionamiento());
        TbCuentaCorrienteDetalle cuentaCorrienteDetalle = getCuentaCorrienteDetalleParaAgregarReciboNotasAFraccionamientoPorDU(s, tbConvenio, listaTbConvenioRecibos);
        convenioDaoLocal.agregandoReciboNotasAFraccionamientoPorDU(s, tbConvenio, listConvenioCuotases, listaTbReciboFacturacion, listaTbNota, listaTbConvenioRecibos, mapListaConvenioRecibosCargosFacturacion, cuentaCorrienteDetalle, tbSuministro);
        return tbConvenio;
    }
    
    private TbConvenio getTbConvenioPorDecretoUrgenciaParaAgregarReciboNotasAFraccionamientoPorDU(Session s, ObjetoRegistrarConvenio orc, TbUsuario usuario) {
        TbConvenio tbConvenio = s.createNamedQuery("TbConvenio.findByIdCorrConvenios", TbConvenio.class)
                .setParameter("idCorrConvenios", orc.getNumFraccionamientoAAgregarRecibosNotas())
                .uniqueResultOptional()
                .orElse(null);
        
        if(tbConvenio == null) {
            throw new ExceptionComercial("FRACCIONAMIENTO POR DU NO ENCONTRADO");
        }
        Parametro parametro = Parametro.getEstadoConvenio(tbConvenio.getIdEstadoConvenioT());
        if(parametro == null) {
            throw new ExceptionComercial("ESTADO DE FRACCIONAMIENTO POR DU NO ENCONTRADO");
        }
        switch (parametro) {
            case IdEstadoConvenio_ANULADO:
            case IdEstadoConvenio_CONCLUIDO:
            case IdEstadoConvenio_SUSPENDIDO:
                throw new ExceptionComercial("ESTADO DE FRACCIONAMIENTO POR DU ES: "+parametro.getDescripcion()+". NO SE PUEDE AGREGAR RECIBOS Y/O NOTAS A FRACCIONAMIENTO POR DU.");
        }
        tbConvenio.setIdUsuarioAgregacionRecibos(usuario.getIdUsuario());
        tbConvenio.setNombreUsuarioAgregacionRecibos(usuario.getNombreCalculado());
        return tbConvenio;
    }
    
    private List<TbConvenioCuotas> actualizarCuotasConvenioDecretoUrgencia(Session s, TbConvenio tbConvenio, List<TbConvenioRecibos> listaTbConvenioRecibos, Integer nuevoNumCuotasFraccionamiento) throws Exception{
        List<TbConvenioCuotas> listaTbConvenioCuotases = new ArrayList<TbConvenioCuotas>(1);
        BigDecimal montoDeudaReciboPasanAFraccionamientoPorDU = obtenerMontoDeudaReciboPasanAFraccionamientoPorDU(listaTbConvenioRecibos);
        BigDecimal montoPendienteCuotasFraccionamiento = BigDecimal.ZERO;
        BigDecimal amortizacionCapitalPagar;
        if(nuevoNumCuotasFraccionamiento == null) {
             throw new ExceptionComercial("NUEVO NÚMERO DE CUOTAS PARA FRACCIONAMIENTO POR DU NO PUEDE SER VACÍO");
        }
        List<TbConvenioCuotas> listaCuotasPendientes =  s.createNamedQuery("TbConvenioCuotas.findByConvenioCuotaPorIdCorrConveniosIdEstadoCuotaT", TbConvenioCuotas.class)
                .setParameter("idCorrConvenios", tbConvenio.getIdCorrConvenios())
                .setParameter("idEstadoCuotaT", Parametro.IdEstadoCuotaConvenioT_PENDIENTE.getVal())
                .list();
        
        if(listaCuotasPendientes == null || listaCuotasPendientes.size() == 0) {
            throw new ExceptionComercial("FRACCIONAMIENTO POR DU NO TIENE CUOTAS PENDIENTES");
        }
        if(nuevoNumCuotasFraccionamiento < listaCuotasPendientes.size()) {
            throw new ExceptionComercial("NUEVO NÚMERO DE CUOTAS PARA FRACCIONAMIENTO POR DU NO PUEDE SER MENOR AL NÚMERO DE CUOTAS PENDIENTES");
        }
        for(TbConvenioCuotas tbConvenioCuotas : listaCuotasPendientes) {
            montoPendienteCuotasFraccionamiento = montoPendienteCuotasFraccionamiento.add(tbConvenioCuotas.getMonto());
        }
        BigDecimal cantidadCuotasPendientes = new BigDecimal(nuevoNumCuotasFraccionamiento);
        BigDecimal montoDeudaParaCalcularCuota= montoDeudaReciboPasanAFraccionamientoPorDU.add(montoPendienteCuotasFraccionamiento);
        BigDecimal montoCuotaCalculada = montoDeudaParaCalcularCuota.divide(cantidadCuotasPendientes,2,BigDecimal.ROUND_HALF_UP);
        int cantidadCuotasPendientesInt = cantidadCuotasPendientes.intValue();
        int cantidadActualCuotasPendiente = listaCuotasPendientes.size();
        int anioUltimaCuotaPendiente = listaCuotasPendientes.get(listaCuotasPendientes.size() - 1).getAnio();
        int mesUltimaCuotaPendiente = listaCuotasPendientes.get(listaCuotasPendientes.size() - 1).getMes();
        int ultimoNumCuotaActual = tbConvenio.getNumCuotas() + 1;
        for (int i = 0; i < cantidadCuotasPendientesInt; i++) {
            TbConvenioCuotas tbConvenioCuotas = null;
            if(i < cantidadActualCuotasPendiente) {
                tbConvenioCuotas = listaCuotasPendientes.get(i);
            } else {
                tbConvenioCuotas = new TbConvenioCuotas(new TbConvenioCuotasPK(tbConvenio.getIdCorrConvenios(), ultimoNumCuotaActual));
                tbConvenioCuotas.setFlagCuotaInicial(Boolean.FALSE);
                tbConvenioCuotas.setInteres(BigDecimal.ZERO);
                tbConvenioCuotas.setIdEstadoCuotaT(Parametro.IdEstadoCuotaConvenioT_PENDIENTE.getVal());
                if(mesUltimaCuotaPendiente == 12) {
                    anioUltimaCuotaPendiente++;
                    mesUltimaCuotaPendiente = 1;
                } else {
                    mesUltimaCuotaPendiente++;
                }
                tbConvenioCuotas.setAnio(anioUltimaCuotaPendiente);
                tbConvenioCuotas.setMes(mesUltimaCuotaPendiente);
                ultimoNumCuotaActual++;
            }
            amortizacionCapitalPagar = montoCuotaCalculada;
            if (i == cantidadCuotasPendientesInt - 1) {
                tbConvenioCuotas.setMonto(montoDeudaParaCalcularCuota);
            } else {
                tbConvenioCuotas.setMonto(amortizacionCapitalPagar);
                montoDeudaParaCalcularCuota = montoDeudaParaCalcularCuota.subtract(amortizacionCapitalPagar);
            }
            listaTbConvenioCuotases.add(tbConvenioCuotas);
        }
        tbConvenio.setNumCuotas(ultimoNumCuotaActual - 1);
        return listaTbConvenioCuotases;
    }
    
    private TbCuentaCorrienteDetalle getCuentaCorrienteDetalleParaAgregarReciboNotasAFraccionamientoPorDU(Session s, TbConvenio tbConvenio, List<TbConvenioRecibos> listaTbConvenioRecibos) throws Exception {
        BigDecimal montoDeuda = obtenerMontoDeudaReciboPasanAFraccionamientoPorDU(listaTbConvenioRecibos);
        long numInscripcion = tbConvenio.getNumInscripcion();
        Date now = Calendar.getInstance().getTime();
        BigDecimal saldoSuministro = tbSuministroFacadeLocal.getSaldoSuministroCtaCte(s, numInscripcion);

        TbCuentaCorrienteDetalle corrienteDetalle = new TbCuentaCorrienteDetalle();
        corrienteDetalle.setFecha(now);
        corrienteDetalle.setHora(now);
        corrienteDetalle.setIdCorrConceptoCuentaCorriente(Parametro.IdConceptoCTACTE_AGREGACION_FRACCIONAMIENTO_DU.getInt());
        corrienteDetalle.setMontoAbono(montoDeuda);
        corrienteDetalle.setMontoCargo(montoDeuda);
        corrienteDetalle.setMontoSaldo(saldoSuministro);
        corrienteDetalle.setTbConvenio(tbConvenio);
        corrienteDetalle.setTbCuentaCorriente(new TbCuentaCorriente(numInscripcion));
        return corrienteDetalle;
    }
    
    private BigDecimal obtenerMontoDeudaReciboPasanAFraccionamientoPorDU(List<TbConvenioRecibos> listaTbConvenioRecibos) {
        BigDecimal montoDeuda = BigDecimal.ZERO;
        for (TbConvenioRecibos temRecibos : listaTbConvenioRecibos) {
            BigDecimal montoPendienteOriginal = BigDecimal.ZERO;
            TbNota tbNota = temRecibos.getTbNota();
            if (tbNota != null) {
                Parametro tipoNota = Parametro.getTipoNota(tbNota.getIdTipoNota());
                if (tipoNota != null) {
                    switch (tipoNota) {
                        case IdTipoNotaT_CREDITO:
                            montoPendienteOriginal = temRecibos.getMontoPendienteOriginal().negate();
                            break;
                        case IdTipoNotaT_DEBITO:
                            montoPendienteOriginal = temRecibos.getMontoPendienteOriginal();
                            break;
                    }
                }
            }else{
                montoPendienteOriginal = temRecibos.getMontoPendienteOriginal();
            }
            montoDeuda = montoDeuda.add(montoPendienteOriginal);
        }
        return montoDeuda;
    }
    
    private boolean convenioEstaListaConvenioAnular(Long idCorrConvenioPorDeudaQueTieneCuotasEnFraccionamiento, List<TbConvenio> listConvAnular) {
        boolean convenioPorDeudaEstaEnListaConvAnular =  Boolean.FALSE;
        if(listConvAnular != null && !listConvAnular.isEmpty()){
            for(TbConvenio tbConvenioAnular: listConvAnular){
                Long idCorrConvenioAnular = tbConvenioAnular.getIdCorrConvenios();
                if(idCorrConvenioPorDeudaQueTieneCuotasEnFraccionamiento.compareTo(idCorrConvenioAnular) == 0){
                    convenioPorDeudaEstaEnListaConvAnular = Boolean.TRUE;
                    break;
                }
            }
        }
        return convenioPorDeudaEstaEnListaConvAnular;
    }
    
    private void interesMorarotioSuministro(RespuestaData respuestaData, Session session, long numInscripcion) {
        if(respuestaData != null) {
            BigDecimal montoInteresMoratorioCalculadoSuministro = this.administrarSuministroDAOLocal.montoInteresMoratorioCalculadoSuministro(session, numInscripcion);
            BigDecimal montoInteresMoratorioIncluidoSuministro = this.administrarSuministroDAOLocal.montoInteresMoratorioIncluidoSuministro(session, numInscripcion);
            respuestaData.setMontoInteresMoratorioCalculadoSuministro(montoInteresMoratorioCalculadoSuministro);
            respuestaData.setMontoInteresMoratorioIncluidoSuministro(montoInteresMoratorioIncluidoSuministro);
        }
    }
    
    private void interesMorarotioSuministroParaRefinanciar(ObjetoRegistrarConvenio objetoRegistrarConvenio, Session session) {
        if(objetoRegistrarConvenio != null) {
            BigDecimal montoInteresMoratorioCalculadoSuministro = this.administrarSuministroDAOLocal.montoInteresMoratorioCalculadoSuministro(session, objetoRegistrarConvenio.getNumInscripcion());
            BigDecimal montoInteresMoratorioIncluidoSuministro = this.administrarSuministroDAOLocal.montoInteresMoratorioIncluidoSuministro(session, objetoRegistrarConvenio.getNumInscripcion());
            objetoRegistrarConvenio.setMontoInteresMoratorioCalculadoSuministro(montoInteresMoratorioCalculadoSuministro);
            objetoRegistrarConvenio.setMontoInteresMoratorioIncluidoSuministro(montoInteresMoratorioIncluidoSuministro);
        }
    }
    
    private String actualizEstadoCargosPorInteresMoraPendientesDeSuministro(Session sesion, Long numInscripcion, Long idCorrConvenios, String idEstadoCargoSuministro) throws Exception {
        String mensaje = "";
        try {
            
            mensaje = sesion.createNativeQuery("SELECT * FROM actualizEstadoCargosPorInteresMoraPendientesDeSuministro(?,?,?)", String.class)
                    .setParameter(1, numInscripcion)
                    .setParameter(2, idCorrConvenios)
                    .setParameter(3, idEstadoCargoSuministro)
                    .uniqueResultOptional()
                    .orElse(null);

            
        } catch (Exception e) {
            verlog.warn("montoInteresMoratorioCalculadoSuministro-------->" + e.getMessage());
            throw e;
        }
        return mensaje;
    }
}
