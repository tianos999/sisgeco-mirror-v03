/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package mac.dao;

import catastro.dao.AdministrarPredioDAOLocal;
import comercial.dao.entity.TbFactibilidadDatosTecnicosFacadeLocal;
import comercial.dao.entity.TbOficioRptaFacadeLocal;
import comercial.dao.entity.TbReclamoFacadeLocal;
import comercial.dao.entity.TbServicioFacadeLocal;
import comercial.dao.entity.TbSolicitudDatosComplementariosFacadeLocal;
import comercial.dao.entity.TbSolicitudServicioFacadeLocal;
import comercial.dao.entity.TbZonalFacadeLocal;
import comercial.entity.TbComportamientoComercial;
import comercial.entity.TbContratoSuministro;
import comercial.entity.TbContratoSuministroPendiente;
import comercial.entity.TbConvenioDeudaParametrosAutorizados;
import comercial.entity.TbFactibilidad;
import comercial.entity.TbFactibilidadMat;
import comercial.entity.TbFactibilidadUu;
import comercial.entity.TbOficioRpta;
import comercial.entity.TbOficioRptaDetalleServicios;
import comercial.entity.TbOficioRptaPK;
import comercial.entity.TbPredio;
import comercial.entity.TbProyectoConexiones;
import comercial.entity.TbReciboColateral;
import comercial.entity.TbReciboFacturacion;
import comercial.entity.TbReciboFacturacionCargos;
import comercial.entity.TbReclamo;
import comercial.entity.TbReclamosResoluciones;
import comercial.entity.TbRecursoApelacion;
import comercial.entity.TbRecursoApelacionNotificacionRespuestaSunass;
import comercial.entity.TbRecursoApelacionResolucionSunass;
import comercial.entity.TbSeguimientoRecursoApelacion;
import comercial.entity.TbServicio;
import comercial.entity.TbSolicitudDatosComplementarios;
import comercial.entity.TbSolicitudServicio;
import comercial.entity.TbSolicitudServicioTipoUso;
import comercial.entity.TbSolicitudServiciosSolicitados;
import comercial.entity.TbSuministro;
import comercial.entity.TbVia;
import comercial.entity.TbZona;
import comercial.entity.TbZonal;
import comercial.entity.TbZonalCartas;
import comercial.helper.Parametro;
import exceptions.ExceptionComercial;
import helper.ConcatenableIlikeCriterion;
import helper.Fecha;
import helper.Funciones;
import java.math.BigDecimal;
import java.sql.Timestamp;
import java.text.ParseException;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Collection;
import java.util.Collections;
import java.util.Date;
import java.util.List;
import java.util.logging.Level;
import org.hibernate.Criteria;
import org.hibernate.FetchMode;
import org.hibernate.HibernateException;
import org.hibernate.Query;
import org.hibernate.Session;
import org.hibernate.Transaction;
import org.hibernate.criterion.Expression;
import org.hibernate.criterion.MatchMode;
import org.hibernate.criterion.Restrictions;
import org.hibernate.transform.Transformers;
import org.hibernate.type.IntegerType;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.multipart.MultipartFile;
import pojo.CargosSuministro;
import pojo.DatosBasicosSuministro;
import pojo.DetalleServConc;
import pojo.MontosSuministro;
import pojo.mac_TableBeanBinding_Consulta_Cuenta_Corriente_Cabecera;
import pojo.mac_TableBeanBinding_Detalle_Recibos_x_Suministro;
import pojo.mac_TableBeanBinding_Documento;
import pojo.mac_TableBeanBinding_Recibos_x_Suministro;
import pojo.mac_TableBeanBinding_buscarConvenio;
import pojo.mac_TableBeanBinding_buscarSuministro_Avanzada;
import seguridad.servicios.ServicioUsuario;
import servicio.AmazonClienteServicio;
import servicio.HuaweiClienteServicio;
import servicio.ServicioListas;
import sisgeco.mail.EnviaMail;
import to.TO_CartaRoturaPavimento;
import to.TO_Consulta_By_DNI_Nombre_Solicitud;
import to.TO_Consulta_Contrato;
import to.TO_DesagueIndustrialInspeccion;
import to.TO_EstadoArticulo;
import to.TO_Nota;
import to.TO_ReciboColateral;
import to.TO_RecursoApelacion;
import to.TO_Servicio;
import to.TO_ServiciosFactibilidad;

/**
 *
 * @author pablojesus
 */
public class ConsultaMACDAO implements ConsultaMACDAOLocal {
    
    private TbOficioRptaFacadeLocal tbOficioRptaFacadeLocal;
    @Autowired
    private TbFactibilidadDatosTecnicosFacadeLocal tbFactibilidadDatosTecnicosFacadeLocal;
    private TbServicioFacadeLocal tbServicioFacadeLocal;
    private TbSolicitudServicioFacadeLocal tbSolicitudServicioFacadeLocal;
    private TbSolicitudDatosComplementariosFacadeLocal tbSolicitudDatosComplementariosFacadeLocal;
    private TbZonalFacadeLocal tbZonalFacadeLocal;
    @Autowired
    private AdministrarPredioDAOLocal administrarPredioDAOLocal;
    @Autowired
    private TbReclamoFacadeLocal tbReclamoFacadeLocal;
    @Autowired
    private AmazonClienteServicio amazonClienteServicio;
    @Autowired
    private HuaweiClienteServicio huaweiClienteServicio;
    @Autowired
    private EnviaMail mensajero;
    @Autowired
    private ServicioUsuario servicioUsuario;
    @Autowired
    private ServicioListas servicioListas;
    private static Logger verlog = LoggerFactory.getLogger(ConsultaMACDAO.class);    

    //**************************************************************************
    public void setTbServicioFacadeLocal(TbServicioFacadeLocal tbServicioFacadeLocal) {
        this.tbServicioFacadeLocal = tbServicioFacadeLocal;
    }

    public TbServicioFacadeLocal getTbServicioFacadeLocal() {
        return tbServicioFacadeLocal;
    }

    public void setTbSolicitudDatosComplementariosFacadeLocal(TbSolicitudDatosComplementariosFacadeLocal tbSolicitudDatosComplementariosFacadeLocal) {
        this.tbSolicitudDatosComplementariosFacadeLocal = tbSolicitudDatosComplementariosFacadeLocal;
    }

    public void setTbSolicitudServicioFacadeLocal(TbSolicitudServicioFacadeLocal tbSolicitudServicioFacadeLocal) {
        this.tbSolicitudServicioFacadeLocal = tbSolicitudServicioFacadeLocal;
    }

    public TbSolicitudDatosComplementariosFacadeLocal getTbSolicitudDatosComplementariosFacadeLocal() {
        return tbSolicitudDatosComplementariosFacadeLocal;
    }

    public TbSolicitudServicioFacadeLocal getTbSolicitudServicioFacadeLocal() {
        return tbSolicitudServicioFacadeLocal;
    }

    public TbOficioRptaFacadeLocal getTbOficioRptaFacadeLocal() {
        return tbOficioRptaFacadeLocal;
    }

    public void setTbOficioRptaFacadeLocal(TbOficioRptaFacadeLocal tbOficioRptaFacadeLocal) {
        this.tbOficioRptaFacadeLocal = tbOficioRptaFacadeLocal;
    }

    public void setTbZonalFacadeLocal(TbZonalFacadeLocal tbZonalFacadeLocal) {
        this.tbZonalFacadeLocal = tbZonalFacadeLocal;
    }
    
    @Override
    public List<TO_Servicio> obtenerServiciosParaComprobantePago(Session s) throws HibernateException{
        return this.tbServicioFacadeLocal.obtenerServiciosParaComprobantePago(s);
    }  
    
    @Override
    public List<TbServicio> buscarServicios(Session s) throws HibernateException {
        List<TbServicio> servicios = null;
        servicios = tbServicioFacadeLocal.findAll(s);
        return servicios;
    }

    @Override
    public List<TbServicio> buscarServiciosSolicitudSimple(Session s) throws HibernateException {
        List<TbServicio> servicios = null;
        servicios = tbServicioFacadeLocal.buscarServiciosSolicitudSimple(s);
        return servicios;
    }

    @Override
    public List<TbServicio> buscarServiciosClaseSinCosto(Session s) throws HibernateException {
        List<TbServicio> servicios = null;
        servicios = tbServicioFacadeLocal.buscarServiciosClaseSinCosto(s);
        return servicios;
    }

    @Override
    public List<TbServicio> buscarServiciosClaseConCosto(Session s) throws HibernateException {
        List<TbServicio> servicios = null;
        servicios = tbServicioFacadeLocal.buscarServiciosClaseConCosto(s);
        return servicios;
    }

    @Override
    public List<TbServicio> buscarServiciosClaseColateral(Session s) throws HibernateException {
        List<TbServicio> servicios = null;
        servicios = tbServicioFacadeLocal.buscarServiciosClaseColateral(s);
        return servicios;
    }

    @Override
    public List<TbServicio> buscarServiciosClaseActividad(Session s) throws HibernateException {
        List<TbServicio> servicios = null;
        servicios = tbServicioFacadeLocal.buscarServiciosClaseActividad(s);
        return servicios;
    }

    @Override
    public List<TbServicio> buscarActividadesPorServicio(Session s, int numServicio) throws HibernateException {
        List<TbServicio> servicios = null;
        servicios = tbServicioFacadeLocal.buscarActividadesPorServicio(s, numServicio);
        return servicios;
    }

    @Override
    public List<TbServicio> buscarServicios(Session s, Integer... numServicios) {
        List<TbServicio> servicios = null;
        servicios = tbServicioFacadeLocal.buscarServicios(s, numServicios);
        return servicios;
    }

    @Override
    public List<TbServicio> buscarServicios_filtroFactibilidad(Session s, TbFactibilidad factibilidad) throws Exception {
        List<TbServicio> lista_todos = s.createQuery("from  TbServicio as o ").list();
        if (factibilidad.getCoaguaResultadoFactibilidad()) {
            List<TbServicio> lista_a_eliminar_tipo_terreno = s.createQuery("from  TbServicio as o where o.idActividadT=2 and  o.idClaseActividadT!=? ").setInteger(0, Integer.parseInt(factibilidad.getIdCoaguaTipoTerrenoT())).list();
            List<TbServicio> lista_a_eliminar_tipo_diametro = s.createQuery("from  TbServicio as o where o.idActividadT=3 and  o.idClaseActividadT!=? ").setInteger(0, Integer.parseInt(factibilidad.getIdCoaguaDiametroT())).list();
            lista_todos.removeAll(lista_a_eliminar_tipo_terreno);
            lista_todos.removeAll(lista_a_eliminar_tipo_diametro);
        } else {
            List<TbServicio> lista_a_eliminar_sin_agua = s.createQuery("from  TbServicio as o where o.idActividadT in(2,3) ").list();
            lista_todos.removeAll(lista_a_eliminar_sin_agua);
        }
        return lista_todos;
    }

    @Override
    public TO_ServiciosFactibilidad buscarServiciosFactibilidad(Session s, TbFactibilidad tbFactibilidad) throws Exception {
        TO_ServiciosFactibilidad to = new TO_ServiciosFactibilidad();
        List<TbServicio> listaServiciosAgua = Collections.emptyList();
        List<TbServicio> listaServiciosDesague = Collections.emptyList();

        BigDecimal diametroConexionAgua;
        BigDecimal diametroConexionAguaRed;
        BigDecimal diametroConexionDesa;
        BigDecimal diametroConexionDesaRed;

        List<Integer> serviciosExcluidosAgua = new ArrayList<Integer>();
        List<Integer> serviciosExcluidosDesa = new ArrayList<Integer>();

        TbSolicitudServicio tbSolicitudServicio = tbFactibilidad.getTbSolicitudServicio();
        List<TbSolicitudServiciosSolicitados> servSolic = s.getNamedQuery("TbSolicitudServiciosSolicitados.findByNumSolicitud")
                .setLong("numSolicitud", tbSolicitudServicio.getNumSolicitud()).list();
        Parametro origenConexionFisica;
        if (tbFactibilidad.getCoaguaResultadoFactibilidad()) {
            origenConexionFisica = Parametro.getOrigenConexionFisica(tbFactibilidad.getIdOrigenConexionAguaT());
            TbServicio tbServicio;
            switch (origenConexionFisica) {
                case idOrigenConexionFisica_VEGETATIVA_SOLICITUD_DE_USUARIO:
                    /*Servicios para conexiones solicitadas por el Usuario (VEGETATIVA POR USUARIO)*/
                    List<Integer> serviciosExcluidosPorTipoTerreno;
                    List<Integer> serviciosExcluidosPorTipoPavimento;
                    String idDiametroT = tbFactibilidad.getIdCoaguaDiametroT();
                    String idDiametroRedT = tbFactibilidad.getIdDiametroRedConaguaT();
                    Parametro tipoDiametro = Parametro.getTipoDiametroCoagua(idDiametroT);
                    Parametro tipoDiametroRed = Parametro.getTipoDiametroRedAgua(idDiametroRedT);
                    Parametro tipoTerreno = Parametro.getTipoTerreno(tbFactibilidad.getIdCoaguaTipoTerrenoT());
                    List<Parametro> listTipoPavimento = tbFactibilidadDatosTecnicosFacadeLocal.obtenerTipoPavimentoAgua(s, tbFactibilidad.getNumFactibilidad());
                    diametroConexionAgua = new BigDecimal(tipoDiametro.getDescripcion());
                    diametroConexionAguaRed = new BigDecimal(tipoDiametroRed.getDescripcion());
                    serviciosExcluidosPorTipoTerreno = Parametro.getServiciosExcluidosPorTipoTerreno(tipoTerreno);
                    serviciosExcluidosPorTipoPavimento = Parametro.getServiciosExcluidosPorTipoPavimento(listTipoPavimento);
                    serviciosExcluidosAgua.addAll(serviciosExcluidosPorTipoTerreno);
                    serviciosExcluidosAgua.addAll(serviciosExcluidosPorTipoPavimento);
                    listaServiciosAgua = getServiciosParaFactibilidad(s, Parametro.IdTipoServicioT_AGUA, serviciosExcluidosAgua, diametroConexionAgua, diametroConexionAguaRed);
//                    agregarSeriviciosExtrasVegetativaDeUsuario(s, listaServiciosAgua, Parametro.IdTipoServicioT_AGUA);
                    TbServicio tbServicioRecuperoAgua1 = tbServicioFacadeLocal.find(s, Parametro.SERVICIO_RecuperoConsumoIndebidoAgua.getInt());
                    listaServiciosAgua.add(tbServicioRecuperoAgua1);
                    break;
                case idOrigenConexionFisica_VEGETATIVA_SERVICIO_DE_TERCEROS:
                    //agregar el servicio de apertura de conexion de agua solo si es de TERCEROS
                    listaServiciosAgua = new ArrayList<TbServicio>(1);
//                    tbServicio = tbServicioFacadeLocal.find(s, Parametro.SERVICIO_AperturaDeNuevaConexionDeAguaPotable.getInt());
//                    listaServiciosAgua.add(tbServicio);
//                    tbServicio = tbServicioFacadeLocal.find(s, Parametro.SERVICIO_AperturaDeServicioDeAgua.getInt());
//                    listaServiciosAgua.add(tbServicio);
//                    agregarSeriviciosAccesoriosFaltantes(s, listaServiciosAgua, Parametro.IdTipoServicioT_AGUA);
                    TbServicio tbServicioRecuperoAgua2 = tbServicioFacadeLocal.find(s, Parametro.SERVICIO_RecuperoConsumoIndebidoAgua.getInt());
                    listaServiciosAgua.add(tbServicioRecuperoAgua2);
                    break;
                case idOrigenConexionFisica_VEGETATIVA_PROYECTO:
                    validarOrigenParaConexionMasiva(tbSolicitudServicio, origenConexionFisica);
                    listaServiciosAgua = new ArrayList<TbServicio>(1);
                    agregarSeriviciosParaRecuperoDirecto(s, listaServiciosAgua, servSolic);
//                    tbServicio = tbServicioFacadeLocal.find(s, Parametro.SERVICIO_AperturaDelServicioDeAguaDeConexionesMasivas.getInt());
//                    listaServiciosAgua.add(tbServicio);
//                    agregarSeriviciosAccesoriosFaltantes(s, listaServiciosAgua, Parametro.IdTipoServicioT_AGUA);
                    tbServicio = tbServicioFacadeLocal.find(s, Parametro.SERVICIO_RecuperoConsumoIndebidoAgua.getInt());
                    listaServiciosAgua.add(tbServicio);
//                    agregarSeriviciosCierresYReaperturas(s, listaServiciosAgua, Parametro.SERVICIO_CierreyReaperturasServicios, Parametro.IdTipoServicioT_AGUA);//Debe dejar de usarse 24/01/2022
                    agregarSeriviciosCierresYReaperturas(s, listaServiciosAgua, Parametro.SERVICIO_CierreSimpleConexionDeAgua, Parametro.IdTipoServicioT_AGUA);//Cambio 24/01/2022
                    agregarSeriviciosCierresYReaperturas(s, listaServiciosAgua, Parametro.SERVICIO_CierreDrasticoConexionAgua, Parametro.IdTipoServicioT_AGUA);//Cambio 24/01/2022
                    agregarSeriviciosCierresYReaperturas(s, listaServiciosAgua, Parametro.SERVICIO_ReaperturaSimpleConexionAgua, Parametro.IdTipoServicioT_AGUA);//Cambio 24/01/2022
                    agregarSeriviciosCierresYReaperturas(s, listaServiciosAgua, Parametro.SERVICIO_ReaperturaDrasticaConexionAgua, Parametro.IdTipoServicioT_AGUA);//Cambio 24/01/2022
                    break;
                case idOrigenConexionFisica_ENDOGENA:
                    validarOrigenParaConexionMasiva(tbSolicitudServicio, origenConexionFisica);
                    listaServiciosAgua = new ArrayList<TbServicio>(1);
                    agregarSeriviciosParaRecuperoDirecto(s, listaServiciosAgua, servSolic);
                    tbServicio = tbServicioFacadeLocal.find(s, Parametro.SERVICIO_ConexionEndogenaAgua.getInt());
                    TbPredio tbPredio = administrarPredioDAOLocal.buscarPredio_E(s, tbSolicitudServicio.getNumPredio());
                    TbProyectoConexiones proyectoAgua;
                    /*SI ES ENDOGENA EL PRECIO DEL SERVICIO ES INDICADO POR LA GOI AL MOMENTO DE REGISTRAR EL PROYECTO*/
                    if (tbPredio != null && (proyectoAgua = tbPredio.getTbProyectoConexionesAgua()) != null) {
                        tbServicio.setPrecio(proyectoAgua.getCostoConexionAgua());
                    }
                    listaServiciosAgua.add(tbServicio);
                    agregarSeriviciosAccesoriosFaltantes(s, listaServiciosAgua, Parametro.IdTipoServicioT_AGUA);
                    tbServicio = tbServicioFacadeLocal.find(s, Parametro.SERVICIO_RecuperoConsumoIndebidoAgua.getInt());
                    listaServiciosAgua.add(tbServicio);
                    break;
                default:
                    break;
            }
        }

        if (tbFactibilidad.getCodesaResultadoFactibilidad()) {
            origenConexionFisica = Parametro.getOrigenConexionFisica(tbFactibilidad.getIdOrigenConexionDesaT());
            TbServicio tbServicio;
            switch (origenConexionFisica) {
                case idOrigenConexionFisica_VEGETATIVA_SOLICITUD_DE_USUARIO:
                    /*Servicios para conexiones solicitadas por el Usuario (VEGETATIVA POR USUARIO)*/
                    List<Integer> serviciosExcluidosPorTipoTerreno;
                    List<Integer> serviciosExcluidosPorTipoPavimento;
                    String idDiametroT = tbFactibilidad.getIdCodesaDiametroT();
                    String idDiametroRedT = tbFactibilidad.getIdDiametroRedCondesaT();
                    Parametro tipoDiametro = Parametro.getTipoDiametroCodesa(idDiametroT);
                    Parametro tipoDiametroRed = Parametro.getTipoDiametroRedDesague(idDiametroRedT);
                    Parametro tipoTerreno = Parametro.getTipoTerreno(tbFactibilidad.getIdCodesaTipoTerrenoT());
                    List<Parametro> listTipoPavimento = tbFactibilidadDatosTecnicosFacadeLocal.obtenerTipoPavimentoDesague(s, tbFactibilidad.getNumFactibilidad());
                    diametroConexionDesa = new BigDecimal(tipoDiametro.getDescripcion());
                    diametroConexionDesaRed = new BigDecimal(tipoDiametroRed.getDescripcion());
                    serviciosExcluidosPorTipoTerreno = Parametro.getServiciosExcluidosPorTipoTerreno(tipoTerreno);
                    serviciosExcluidosPorTipoPavimento = Parametro.getServiciosExcluidosPorTipoPavimento(listTipoPavimento);
                    serviciosExcluidosDesa.addAll(serviciosExcluidosPorTipoTerreno);
                    serviciosExcluidosDesa.addAll(serviciosExcluidosPorTipoPavimento);
                    listaServiciosDesague = getServiciosParaFactibilidad(s, Parametro.IdTipoServicioT_DESAGUE, serviciosExcluidosDesa, diametroConexionDesa, diametroConexionDesaRed);
//                    agregarSeriviciosExtrasVegetativaDeUsuario(s, listaServiciosDesague, Parametro.IdTipoServicioT_DESAGUE);
//                    TbServicio tbServicioRecuperoDesague = tbServicioFacadeLocal.find(s, Parametro.SERVICIO_RecuperoConsumoEnPresupuestoDesague.getInt());
//                    listaServiciosDesague.add(tbServicioRecuperoDesague);
                    break;
                case idOrigenConexionFisica_VEGETATIVA_SERVICIO_DE_TERCEROS:
                    //agregar el servicio de apertura de conexion de desague solo si es de TERCEROS
                    listaServiciosDesague = new ArrayList<TbServicio>(1);
//                    tbServicio = tbServicioFacadeLocal.find(s, Parametro.SERVICIO_AperturaDeNuevaConexionDeAlcantarillado.getInt());
//                    listaServiciosDesague.add(tbServicio);
//                    agregarSeriviciosAccesoriosFaltantes(s, listaServiciosDesague, Parametro.IdTipoServicioT_DESAGUE);
                    break;
                case idOrigenConexionFisica_VEGETATIVA_PROYECTO:
                    validarOrigenParaConexionMasiva(tbSolicitudServicio, origenConexionFisica);
                    listaServiciosDesague = new ArrayList<TbServicio>(1);
//                    tbServicio = tbServicioFacadeLocal.find(s, Parametro.SERVICIO_AperturaDelServicioDeAlcantarilladoDeConexionesMasivas.getInt());
//                    listaServiciosDesague.add(tbServicio);
//                    agregarSeriviciosAccesoriosFaltantes(s, listaServiciosDesague, Parametro.IdTipoServicioT_DESAGUE);
//                    agregarSeriviciosCierresYReaperturas(s, listaServiciosDesague, Parametro.SERVICIO_CierreYReaperturasConexionesDesague, Parametro.IdTipoServicioT_DESAGUE);//Debe dejar de usarse 24/01/2022
                    agregarSeriviciosCierresYReaperturas(s, listaServiciosDesague, Parametro.SERVICIO_CierreConexionAlcantarillado, Parametro.IdTipoServicioT_DESAGUE);//Cambio 24/01/2022
                    agregarSeriviciosCierresYReaperturas(s, listaServiciosDesague, Parametro.SERVICIO_ReaperturaConexionAlcantarillado, Parametro.IdTipoServicioT_DESAGUE);//Cambio 24/01/2022
                    break;
                case idOrigenConexionFisica_ENDOGENA:
                    validarOrigenParaConexionMasiva(tbSolicitudServicio, origenConexionFisica);
                    listaServiciosDesague = new ArrayList<TbServicio>(1);
                    tbServicio = tbServicioFacadeLocal.find(s, Parametro.SERVICIO_ConexionEndogenaDesague.getInt());
                    TbPredio tbPredio = administrarPredioDAOLocal.buscarPredio_E(s, tbSolicitudServicio.getNumPredio());
                    TbProyectoConexiones proyectoDesague;
                    /*SI ES ENDOGENA EL PRECIO DEL SERVICIO ES INDICADO POR LA GOI AL MOMENTO DE REGISTRAR EL PROYECTO*/
                    if (tbPredio != null && (proyectoDesague = tbPredio.getTbProyectoConexionesDesague()) != null) {
                        tbServicio.setPrecio(proyectoDesague.getCostoConexionDesague());
                    }
                    listaServiciosDesague.add(tbServicio);
                    agregarSeriviciosAccesoriosFaltantes(s, listaServiciosDesague, Parametro.IdTipoServicioT_DESAGUE);
                    break;
                default:
                    break;
            }
        }

        to.setListaServiciosAgua(listaServiciosAgua);
        to.setListaServiciosDesague(listaServiciosDesague);

        return to;
    }

    private List<TbServicio> getServiciosParaFactibilidad(Session s, Parametro idTipoServicioT, List<Integer> listaIdServiciosExcluidos, BigDecimal diametroConexion, BigDecimal diametroConexionRed) {

        List<TbServicio> listaServicios = Collections.emptyList();
        final int idClaseActividad = Parametro.IdClaseActividadServ_ACTIVIDAD.getInt();
        final String idTipoServicioT2 = Parametro.IdTipoServicioT_AGUA_Y_DESAGUE.getVal();

        final String senia = " XXX ";

        final StringBuilder query2Serv = new StringBuilder();
        query2Serv.append(" FROM  TbServicio as t WHERE ");
        query2Serv.append(" t.idClaseActividadT = :idClaseActividadT AND t.generaPpto = TRUE AND " + senia);
        query2Serv.append(" ( ");
        query2Serv.append("     (t.idTipoServicioT = :idTipoServicioT AND ");
        query2Serv.append("         (");
        query2Serv.append("             ( t.diametroConexion = :diametroConexion AND t.diametroConexionRed = :diametroConexionRed ) ");
        query2Serv.append("             OR");
        query2Serv.append("             ( t.diametroConexion = 0 AND t.diametroConexionRed = 0 ) ");
        query2Serv.append("         )");
        query2Serv.append("     ) ");
        query2Serv.append("     OR ");
        query2Serv.append("     (t.idTipoServicioT = :idTipoServicioT2 )");
        query2Serv.append(" )");
        query2Serv.append(" ORDER BY descripcion ASC");

        final String servTerrenos = " t.numServicio NOT IN ( :numServicios ) ";

        Query query = null;

        String queryS = query2Serv.toString();

        if (listaIdServiciosExcluidos != null && !listaIdServiciosExcluidos.isEmpty()) {
            String qS = queryS.replaceFirst(senia, servTerrenos + "AND ");
            query = s.createQuery(qS);
            query.setParameterList("numServicios", listaIdServiciosExcluidos.toArray(), IntegerType.INSTANCE);
        } else {
            String qS = queryS.replaceFirst(senia, "");
            query = s.createQuery(qS);
        }

        query.setString("idTipoServicioT2", idTipoServicioT2);
        query.setInteger("idClaseActividadT", idClaseActividad);
        query.setString("idTipoServicioT", idTipoServicioT.getVal());
        query.setBigDecimal("diametroConexion", diametroConexion);
        query.setBigDecimal("diametroConexionRed", diametroConexionRed);

//        System.out.println("idTipoServicioT2 " + idTipoServicioT2);
//        System.out.println("idClaseActividadT " + idClaseActividad);
//        System.out.println("idTipoServicioT " + idTipoServicioT.getVal());
//        System.out.println("diametroConexion " + diametroConexion);
//        System.out.println("diametroConexionRed " + diametroConexionRed);

        listaServicios = query.list();

        return listaServicios;
    }

    private void validarOrigenParaConexionMasiva(TbSolicitudServicio tbSolicitudServicio, Parametro origenConexionFisica) {
        if (tbSolicitudServicio.getNumPredio() == null) {
            throw new ExceptionComercial("PARA QUE LA CONEXI&Oacute;N SEA " + origenConexionFisica.getVal() + "-" + origenConexionFisica.getDescripcion()
                    + " LA SOLICITUD DEBE PROVENIR POR CONEXI&Oacute;N MASIVA");
        }
    }

    private void agregarSeriviciosAccesoriosFaltantes(Session s, List<TbServicio> listaServicios, Parametro tipoServicioT) {
        List<TbServicio> accesoriosFaltantes = tbServicioFacadeLocal.buscarActividadesPorServicioYTipoServicio(s, Parametro.SERVICIO_AccesoriosConexionesMasivas.getInt(), tipoServicioT.getVal());
        if (accesoriosFaltantes != null && !accesoriosFaltantes.isEmpty()) {
            listaServicios.addAll(accesoriosFaltantes);
        }
    }

    private void agregarSeriviciosParaRecuperoDirecto(Session s, List<TbServicio> listaServicios, List<TbSolicitudServiciosSolicitados> servSolicitados) {
        TbServicio tbServicio = servSolicitados.get(0).getTbServicio();/*Para solicitudes de recupero directo*/

        if (tbServicio.getNumServicio() == Parametro.SERVICIO_RecuperoUsuariosNotificados.getInt()) {
            //tbServicio = tbServicioFacadeLocal.find(s, Parametro.SERVICIO_DerechoInscripcion.getInt());
            tbServicio = tbServicioFacadeLocal.find(s, Parametro.SERVICIO_ReaperturaCierreSimpleAguaNuevosClientes.getInt());
            listaServicios.add(tbServicio);
        }
    }

    private void agregarSeriviciosExtrasVegetativaDeUsuario(Session s, List<TbServicio> listaServicios, Parametro tipoServicioT) {
        TbServicio tbServicio;
        switch (tipoServicioT) {
            case IdTipoServicioT_AGUA:
                tbServicio = tbServicioFacadeLocal.find(s, Parametro.SERVICIO_AperturaDeServicioDeAgua.getInt());
                listaServicios.add(tbServicio);
                break;
            case IdTipoServicioT_DESAGUE:
                tbServicio = tbServicioFacadeLocal.find(s, Parametro.SERVICIO_AperturaDeNuevaConexionDeAlcantarillado.getInt());
                listaServicios.add(tbServicio);
                break;
        }
    }

    private void agregarSeriviciosCierresYReaperturas(Session s, List<TbServicio> listaServicios, Parametro idServicioPadreT, Parametro tipoServicioT) {
        List<TbServicio> lServicios = tbServicioFacadeLocal.buscarActividadesPorServicioYTipoServicio(s, idServicioPadreT.getInt(), tipoServicioT.getVal());
        if (lServicios != null && !lServicios.isEmpty()) {
            listaServicios.addAll(lServicios);
        }
    }

    @Override
    public TbServicio buscarServicio(Session s, int numServicio) throws Exception {
        TbServicio servicio = tbServicioFacadeLocal.find(s, numServicio);
        return servicio;
    }

    @Override
    public List<DetalleServConc> buscarDetalleServSol(Session s, Long numSolicitud) throws RuntimeException {
        List<DetalleServConc> lista;
        lista = s.createSQLQuery("select * from sp_rec_detalle_servicios(?)").setLong(0, numSolicitud).setResultTransformer(Transformers.aliasToBean(DetalleServConc.class)).list();
        return lista;
    }

    @Override
    public TbSolicitudServicio buscarSolicitud(Session s, Long numSolicitud) {
        TbSolicitudServicio tbSolicitudServicio;
        tbSolicitudServicio = (TbSolicitudServicio) s.createCriteria(TbSolicitudServicio.class).add(Expression.eq("numSolicitud", numSolicitud)).uniqueResult();
        return tbSolicitudServicio;
    }

    @Override
    public Long buscarSolicitudConOficioRespuesta(Session s, Long numOficioRespuesta, int anio) {
        Long numSolicitud = null;
        Object uniqueResult = s.createQuery("SELECT o.numSolicitud FROM TbSolicitudServicio AS o WHERE o.tbOficioRpta.tbOficioRptaPK.oficioNumero=? and o.tbOficioRpta.tbOficioRptaPK.oficioAnio=? and o.idEstadoAtencionT<>?")
                .setLong(0, numOficioRespuesta).setInteger(1, anio).setString(2, Parametro.IdEstadoAtencionSolicitudT_ANULADO.getVal()).setMaxResults(1).uniqueResult();
        numSolicitud = uniqueResult == null ? null : Long.parseLong(uniqueResult.toString());
        return numSolicitud;
    }

    @Override
    public TbOficioRpta buscarOficioRpta(Session s, long numOficio, int anio) throws RuntimeException {
        TbOficioRpta tbOficioRpta = null;
        tbOficioRpta = (TbOficioRpta) s.createCriteria(TbOficioRpta.class).setFetchMode("tbFactibilidad", FetchMode.JOIN).setFetchMode("tbSolicitudServicio", FetchMode.JOIN).add(Expression.eq("tbOficioRptaPK.oficioNumero", numOficio)).add(Expression.eq("tbOficioRptaPK.oficioAnio", anio)).uniqueResult();
        return tbOficioRpta;
    }

    @Override
    public List<TbFactibilidadUu> buscarListaUnidadesUsoFactibilidad(Session s, int numFactibilidad) throws Exception {
        List<TbFactibilidadUu> lista = null;
        lista = s.createQuery("from TbFactibilidadUu as o  where o.tbFactibilidad.numFactibilidad=?").setInteger(0, numFactibilidad).list();
        return lista;
    }

    @Override
    public List<TbFactibilidadMat> buscarListaMaterialesFactibilidad(Session s, int numFactibilidad) throws Exception {
        List<TbFactibilidadMat> lista = null;
        lista = s.createQuery("from TbFactibilidadMat as o  where o.tbFactibilidad.numFactibilidad=?").setInteger(0, numFactibilidad).list();
        return lista;
    }

    @Override
    public TbContratoSuministro buscarTbContratoSuministro(Session s, Integer idCorrNumContrato) throws Exception {
        TbContratoSuministro tbContratoSuministro = null;
        tbContratoSuministro = (TbContratoSuministro) s.createCriteria(TbContratoSuministro.class).add(Expression.eq("idCorrNumContrato", idCorrNumContrato)).uniqueResult();
        return tbContratoSuministro;
    }

    @Override
    public TbSolicitudServicio buscarTbSolicitudServicio(Session s, Long numSolicitud) throws Exception {
        TbSolicitudServicio tbSolicitudServicio = null;
        tbSolicitudServicio = (TbSolicitudServicio) s.createCriteria(TbSolicitudServicio.class).add(Expression.eq("numSolicitud", numSolicitud)).uniqueResult();
        return tbSolicitudServicio;
    }

    @Override
    public List<TbSolicitudDatosComplementarios> buscarTbSolicitudDatosComplementarioses(Session s, Long numSolicitud) throws Exception {
        List<TbSolicitudDatosComplementarios> tbSolicitudDatosComplementarioses = null;
        tbSolicitudDatosComplementarioses = s.createCriteria(TbSolicitudDatosComplementarios.class).add(Expression.eq("tbSolicitudDatosComplementariosPK.numSolicitud", numSolicitud)).list();
        return tbSolicitudDatosComplementarioses;
    }

    @Override
    public List<TbSolicitudServiciosSolicitados> buscarTbSolicitudServiciosSolicitadoses(Session s, Long numSolicitud) throws Exception {
        List<TbSolicitudServiciosSolicitados> tbSolicitudServiciosSolicitadoses = null;
        tbSolicitudServiciosSolicitadoses = s.createCriteria(TbSolicitudServiciosSolicitados.class).add(Expression.eq("tbSolicitudServiciosSolicitadosPK.numSolicitud", numSolicitud)).list();
        return tbSolicitudServiciosSolicitadoses;
    }

    @Override
    public List<TbSolicitudServicioTipoUso> buscarTbSolicitudTiposUso(Session s, Long numSolicitud) throws Exception {
        List<TbSolicitudServicioTipoUso> tbSolicitudServiciosTipoUso = null;
        tbSolicitudServiciosTipoUso = s.createCriteria(TbSolicitudServicioTipoUso.class).add(Expression.eq("tbSolicitudServicio", new TbSolicitudServicio(numSolicitud))).list();
        return tbSolicitudServiciosTipoUso;
    }

    @Override
    public TbZona buscarTbZona(Session s, Integer numZona) throws Exception {
        TbZona tbZona = null;
        tbZona = (TbZona) s.createCriteria(TbZona.class).add(Expression.eq("numZona", numZona)).uniqueResult();
        return tbZona;
    }

    @Override
    public TbVia buscarTbVia(Session s, Integer numVia) throws Exception {
        TbVia tbVia = null;
        tbVia = (TbVia) s.createCriteria(TbVia.class).add(Expression.eq("numVia", numVia)).uniqueResult();
        return tbVia;
    }

    @Override
    public TbOficioRpta buscarTbOficioRpta(Session s, Long oficioNumero, Integer oficioAnio) throws Exception {
        TbOficioRpta tbOficioRpta = null;
        tbOficioRpta = (TbOficioRpta) s.createCriteria(TbOficioRpta.class).add(Restrictions.eq("tbOficioRptaPK.oficioNumero", oficioNumero)).add(Restrictions.eq("tbOficioRptaPK.oficioAnio", oficioAnio)).add(Restrictions.eq("flagAnulado", false)).uniqueResult();
        return tbOficioRpta;
    }

    @Override
    public TbOficioRpta buscarTbOficioRptaJoinSolicitud(Session s, Long oficioNumero, int anio, Long idCorrZonal) throws Exception {
        TbOficioRpta tbOficioRpta = null;
        tbOficioRpta = (TbOficioRpta) s.createCriteria(TbOficioRpta.class).add(Restrictions.eq("oficioNumLocal", oficioNumero)).add(Restrictions.eq("tbOficioRptaPK.oficioAnio", anio)).add(Restrictions.eq("idCorrZonal", idCorrZonal)).setFetchMode("tbSolicitudServicio", FetchMode.JOIN).uniqueResult();
        return tbOficioRpta;
    }

    @Override
    public TbOficioRpta buscarTbOficioRpta(Session s, Long oficioNumero, int anio, Long idCorrZonal) throws Exception {
        TbOficioRpta tbOficioRpta = null;
        tbOficioRpta = (TbOficioRpta) s.createCriteria(TbOficioRpta.class).add(Restrictions.eq("oficioNumLocal", oficioNumero)).add(Restrictions.eq("tbOficioRptaPK.oficioAnio", anio)).add(Restrictions.eq("idCorrZonal", idCorrZonal)).uniqueResult();
        return tbOficioRpta;
    }

    @Override
    public List<TbOficioRptaDetalleServicios> buscarTbOficioRptaDetalleServicios(Session s, Long oficioNumero, int anio) throws Exception {
        List<TbOficioRptaDetalleServicios> listTbOficioRptaDetalleServicios = null;
        listTbOficioRptaDetalleServicios = s.createCriteria(TbOficioRptaDetalleServicios.class).setFetchMode("tbServicio", FetchMode.JOIN).add(Expression.eq("tbOficioRpta.tbOficioRptaPK.oficioNumero", oficioNumero)).add(Expression.eq("tbOficioRpta.tbOficioRptaPK.oficioAnio", anio)).list();
        return listTbOficioRptaDetalleServicios;
    }

    @Override
    public TbReciboColateral buscarReciboColateral(Session s, Long numSolicitud) throws Exception {
        List<TbReciboColateral> lista = null;
        TbReciboColateral colateral = null;
        lista = s.createQuery("from TbReciboColateral as o where o.tbSolicitudServicio.numSolicitud=?").setLong(0, numSolicitud).list();//puede ver mas de un recibo
        if (lista != null && !lista.isEmpty()) {
            colateral = lista.get(0);
        }
        return colateral;
    }

    @Override
    public List<TbSolicitudDatosComplementarios> buscarSolicitudesPorFecha(Session s, Date fechaInicio, Date fechaFin) throws RuntimeException {
        List<TbSolicitudDatosComplementarios> list = null;
        Fecha fi = new Fecha(fechaInicio);
        Fecha ff = new Fecha(fechaFin);
        ff.getCalendar().add(Calendar.DATE, 1);
        ff.getCalendar().add(Calendar.MILLISECOND, -1);
        Criteria criteria = s.createCriteria(TbSolicitudDatosComplementarios.class).setFetchMode("tbSolicitudServicio", FetchMode.JOIN).
                createAlias("tbSolicitudServicio", "sol").add(Restrictions.eq("tbSolicitudDatosComplementariosPK.idTipoComplementoSolicitudT", Parametro.IdTipoComplementoSolicitudT_SOLICITANTE.getVal()));
        criteria.add(Restrictions.between("sol.fecha", new Timestamp(fi.getTime()), new Timestamp(ff.getTime())));
        list = criteria.list();

        return list;
    }

    @Override
    public TO_RecursoApelacion buscarRecursoApelacionPorReclamoParaRegistrarResolucionSunass(Session s, Long numReclamo) throws Exception {
        TO_RecursoApelacion objRecursoApelacion = null;
        TbReclamo tbReclamo;
        TbRecursoApelacion tbRecursoApelacion = null;        
        TbRecursoApelacionResolucionSunass tbRecursoApelacionResolucionSunass = null;        
        try {
            tbReclamo = (TbReclamo) s.createCriteria(TbReclamo.class).add(Restrictions.eq("idCorrReclamo", numReclamo)).uniqueResult();
            if (tbReclamo == null) throw new ExceptionComercial("RECLAMO N° " + numReclamo + " NO EXISTE.");            
            if (Boolean.TRUE == tbReclamo.getFlagReclamoFinalizado()) throw new ExceptionComercial(tbReclamo.getObservacionFin());            
            tbRecursoApelacion = tbReclamo.getTbRecursoApelacion();
            if (tbRecursoApelacion == null) throw new ExceptionComercial("RECLAMO N° " + numReclamo + " NO PRESENTA RECURSO DE APELACIÓN.");            
            tbRecursoApelacionResolucionSunass = tbRecursoApelacion.getTbRecursoApelacionResolucionSunass();
            if (tbRecursoApelacionResolucionSunass != null) throw new ExceptionComercial("RECLAMO N° " + numReclamo + " YA CUENTA CON RESOLUCIÓN DE SUNASS N° " + tbRecursoApelacionResolucionSunass.getRsNumero() + "-" + tbRecursoApelacionResolucionSunass.getRsAnio() + ".");            
            // if (!Parametro.IdEstadoApelacion_REMITIDO_A_SUNASS.getVal().equals(tbRecursoApelacion.getIdEstadoApelacionT())) throw new ExceptionComercial("RECLAMO N° " + numReclamo + " TIENE APELACIÓN N° " + tbRecursoApelacion.getIdCorrRecursoApelacion() + " PERO NO HA SIDO REGISTRADO EL ENVIO A SUNASS.");
            if (tbRecursoApelacion.getIdUsuarioEnvioExpedienteSunass() == null) 
                throw new ExceptionComercial("RECLAMO N° " + numReclamo + " TIENE APELACIÓN N° " + tbRecursoApelacion.getIdCorrRecursoApelacion() + " PERO NO HA SIDO REGISTRADO EL ENVIO A SUNASS.");
            
            /* YA NO ENTRARA LA RESOLUCION DEL TRASS POR OAJ
            else
                if(tbRecursoApelacion.getFechaEnvioExpedienteSunass() != null && Fecha.esIgualOMayorAFecha(tbRecursoApelacion.getFechaEnvioExpedienteSunass(), Fecha.getDate("10/06/2024"))){
                    if (!Parametro.IdEstadoApelacion_NOTIFICACION_RESPUESTA_SUNASS_RESOLUCION.getVal().equals(tbRecursoApelacion.getIdEstadoApelacionT()) && !Parametro.IdEstadoApelacion_NOTIFICACION_RESPUESTA_SUNASS_OFICIO.getVal().equals(tbRecursoApelacion.getIdEstadoApelacionT())) 
                        throw new ExceptionComercial("RECLAMO N° " + numReclamo + " TIENE APELACIÓN N° " + tbRecursoApelacion.getIdCorrRecursoApelacion() + " PERO NO SE HA REGISTRADO NOTIFICACION EN LA CASILLA DE OAJ. EN OAJ DEBEN REGISTRAR LA NOTIFICACION DE LA RESOLUCIÓN PARA QUE SE PUEDA REGISTRAR LA RESOLUCIÓN.");
                }
            */
            objRecursoApelacion = (TO_RecursoApelacion) s.createSQLQuery("select * from sp_mac_buscarrecursoapelacionporreclamo(?)").setLong(0, tbReclamo.getIdCorrReclamo()).setResultTransformer(Transformers.aliasToBean(TO_RecursoApelacion.class)).uniqueResult();            
            objRecursoApelacion.setFechaHoraInicioAtencion(Fecha.cambiarFormatoInmediato(Calendar.getInstance().getTime(), Fecha.DATE_FORMAT_NOW_MSEC));
                    
            /* CUANDO SE BUSCABA POR NUMERO DE RESOLUCIÓN APELADA
             Query query1 = s.createSQLQuery("select id_corr_reclamo_resolucion from tb_reclamos_resoluciones where id_corr_reclamo_resolucion=?").setLong(0, numReclamo);
             if (query1.uniqueResult() == null) {
             return objRecursoApelacion;
             }
             Query query2 = s.createSQLQuery("select id_corr_recurso_apelacion from tb_recurso_apelacion where id_corr_reclamo_resolucion=?").setLong(0, numReclamo);
             if (query2.uniqueResult() != null) {
             idRecursoApelacion = Long.parseLong(query2.uniqueResult().toString());
             Criteria cri = s.createCriteria(TbRecursoApelacionResolucionSunass.class).add(Restrictions.eq("tbRecursoApelacion.idCorrRecursoApelacion", idRecursoApelacion));
             if (cri.list() != null && cri.list().size() > 0) {
             throw new ExceptionComercial("RESOLUCIÓN APELADA N° " + numReclamo + " YA CUENTA CON RESOLUCIÓN DE SUNASS");
             }
             } else {
             throw new ExceptionComercial("LA RESOLUCION N° " + numReclamo + " NO TIENE APELACION");
             }
             objRecursoApelacion = (TO_RecursoApelacion) s.createSQLQuery("select * from sp_mac_buscarbyrecursoapelacion(?)").setLong(0, numReclamo).setResultTransformer(Transformers.aliasToBean(TO_RecursoApelacion.class)).uniqueResult();
             */            
            
            // tbReclamoFacadeLocal.verificarTieneQueja(tbReclamo); // APEDIDO DEL SEÑOR PATIÑO POR CORREO DEL 22/05/2024
        } catch (Exception e) {
            throw e;
        }
        return objRecursoApelacion;
    }

    @Override
    public Long getReclamoByRecursoApelacion(Session s, Long id_corr_reclamo_resolucion) {
        Long idCorrReclamoResolucion = null;
        Object uniqueResult = s.createSQLQuery("select * from f_getidcorrreclamo(?)").setLong(0, id_corr_reclamo_resolucion).setMaxResults(1).uniqueResult();
        idCorrReclamoResolucion = uniqueResult == null ? null : Long.parseLong(uniqueResult.toString());
        return idCorrReclamoResolucion;
    }

    @Override
    public Long getNumServicioByNumSolicitud(Session s, Long numSolicitud) {
        Long numServicio = null;
        Object uniqueResult = s.createSQLQuery("select * from f_get_numservicio_by_numsolicitud(?)").setLong(0, numSolicitud).setMaxResults(1).uniqueResult();
        numServicio = uniqueResult == null ? null : Long.parseLong(uniqueResult.toString());
        return numServicio;
    }

    @Override
    public Long getIdCorrRecursoApelacion(Session s, long recursoApelacion) throws RuntimeException {
        Long id_corr_recurso_apelacion = null;
        Object uniqueResult = s.createSQLQuery("select * from f_getidcorrrecursoapelacion(?)").setLong(0, recursoApelacion).setMaxResults(1).uniqueResult();
        //Object uniqueResult = s.createQuery("SELECT o.numSolicitud FROM TbSolicitudServicio AS o WHERE o.tbOficioRpta.tbOficioRptaPK.oficioNumero=? and o.tbOficioRpta.tbOficioRptaPK.oficioAnio=?").setLong(0, numOficioRespuesta).setInteger(1, anio).setMaxResults(1).uniqueResult();
        id_corr_recurso_apelacion = uniqueResult == null ? null : Long.parseLong(uniqueResult.toString());
        return id_corr_recurso_apelacion;
    }

    @Override
    public List<TbSolicitudDatosComplementarios> buscarSolicitudesPorDocumento(Session s, String idTipoDoc, String doc) throws RuntimeException {
        List<TbSolicitudDatosComplementarios> list = null;
        Criteria criteria = s.createCriteria(TbSolicitudDatosComplementarios.class).setFetchMode("tbSolicitudServicio", FetchMode.JOIN).
                createAlias("tbSolicitudServicio", "sol").add(Expression.eq("tbSolicitudDatosComplementariosPK.idTipoComplementoSolicitudT", Parametro.IdTipoComplementoSolicitudT_SOLICITANTE.getVal()));
        criteria.add(Expression.eq("idTipoDocumentoT", idTipoDoc)).add(Expression.eq("codigoCliente", doc));
        list = criteria.list();
        return list;
    }

    @Override
    public List<TO_EstadoArticulo> listAllEstadoArticulo(Session s) throws RuntimeException {
        List<TO_EstadoArticulo> lista = null;
        Query q = s.createSQLQuery("select * from f_copy_getdescobjetos_desccampo(?)");
        q.setString(0, "id_tipo_estado_articulo_sunass_t");
        q.setResultTransformer(Transformers.aliasToBean(TO_EstadoArticulo.class));
        lista = q.list();
        return lista;
    }

    @Override
    public List<TbSolicitudDatosComplementarios> buscarSolicitudesPorNombreSolicitante(Session s, String nombreSolicitante) throws RuntimeException {
        List<TbSolicitudDatosComplementarios> list = null;
        Criteria criteria = s.createCriteria(TbSolicitudDatosComplementarios.class).
                add(Restrictions.eq("tbSolicitudDatosComplementariosPK.idTipoComplementoSolicitudT", Parametro.IdTipoComplementoSolicitudT_SOLICITANTE.getVal()));

//        criteria.add(Restrictions.disjunction().add(Restrictions.ilike("nombre", nombreSolicitante, MatchMode.ANYWHERE)).
//                add(Restrictions.ilike("apellidoPaterno", nombreSolicitante, MatchMode.ANYWHERE)).
//                add(Restrictions.ilike("apellidoMaterno", nombreSolicitante, MatchMode.ANYWHERE)));
        criteria.add(ConcatenableIlikeCriterion.ilike(nombreSolicitante, MatchMode.ANYWHERE, "apellidoPaterno", "apellidoMaterno", "nombre"));

        if (criteria != null) {
            list = criteria.list();
        }
        return list;
    }

    @Override
    public List<TbSolicitudDatosComplementarios> buscarSolicitudes(Session s, String idTipoDoc, String doc, Date fechaInicio, Date fechaFin) throws RuntimeException {
        List<TbSolicitudDatosComplementarios> list = null;
        Fecha fi = new Fecha(fechaInicio);
        Fecha ff = new Fecha(fechaFin);
        fi.getCalendar().add(Calendar.DATE, -1);
        ff.getCalendar().add(Calendar.DATE, 1);
        Criteria criteria = s.createCriteria(TbSolicitudDatosComplementarios.class).setFetchMode("tbSolicitudServicio", FetchMode.JOIN).
                createAlias("tbSolicitudServicio", "sol").add(Expression.eq("tbSolicitudDatosComplementariosPK.idTipoComplementoSolicitudT", Parametro.IdTipoComplementoSolicitudT_SOLICITANTE.getVal()));
        criteria.add(Expression.eq("idTipoDocumentoT", idTipoDoc)).add(Expression.eq("codigoCliente", doc));
        criteria.add(Expression.between("sol.fecha", fi.getDate(), ff.getDate()));
        list = criteria.list();
        return list;
    }

    @Override
    public List<mac_TableBeanBinding_Recibos_x_Suministro> buscarListaRecibos_x_Suministro(Session s, Long num_inscripcion, Date fecha1, Date fecha2) throws RuntimeException {
        List<mac_TableBeanBinding_Recibos_x_Suministro> list = null;
        Query q = s.getNamedQuery("mac_TableBeanBinding_Recibos_x_Suministro.getRecibosSumin").setLong(0, num_inscripcion).setDate(1, fecha1).setDate(2, fecha2);
        list = q.list();
        return list;
    }

    @Override
    public TbReciboFacturacion buscarReciboFacturacion(Session s, Long id_corr_recfac) throws RuntimeException {
        TbReciboFacturacion reciboFacturacion = null;
        List<TbReciboFacturacion> lista = s.createQuery("from TbReciboFacturacion as o where o.idCorrRecfac=?").setLong(0, id_corr_recfac).list();
        if (lista != null) {
            reciboFacturacion = lista.get(0);
        }
        return reciboFacturacion;
    }

    @Override
    public List<TbReciboFacturacionCargos> buscarDetalleReciboFacturacion(Session s, Long id_corr_recfac) throws RuntimeException {
        List<TbReciboFacturacionCargos> lista = null;
        lista = s.createQuery("from TbReciboFacturacionCargos as o where o.tbReciboFacturacion.idCorrRecfac=? order by o.codigoCargo ").setLong(0, id_corr_recfac).list();
        return lista;
    }

    @Override
    public List<mac_TableBeanBinding_Detalle_Recibos_x_Suministro> buscarDetalleReciboFacturacion_Pojo(Session s, Long id_corr_recfac) throws RuntimeException {
        List<mac_TableBeanBinding_Detalle_Recibos_x_Suministro> lista = null;
        lista = s.getNamedQuery("mac_TableBeanBinding_Detalle_Recibos_x_Suministro.getDetalleRecibosSumin").setLong(0, id_corr_recfac).list();
        return lista;
    }

    @Override
    public List<mac_TableBeanBinding_Detalle_Recibos_x_Suministro> buscarDetalleNota_Pojo(Session s, Long id_corrTbNota) throws RuntimeException {
        List<mac_TableBeanBinding_Detalle_Recibos_x_Suministro> lista = null;
        lista = s.getNamedQuery("mac_TableBeanBinding_Detalle_Recibos_x_Suministro.getDetalleNotaSumin").setLong(0, id_corrTbNota).list();
        return lista;
    }
    //BUSQUEDA AVANZADA

    @Override
    public List<mac_TableBeanBinding_buscarSuministro_Avanzada> buscarSuministro_Avanzada(Session s, String nombre, String via, String zona, String direccion, int idProvincia, int idDistrito) throws RuntimeException {
        List<mac_TableBeanBinding_buscarSuministro_Avanzada> lista = null;
        lista = s.getNamedQuery("mac_TableBeanBinding_buscarSuministro_Avanzada.getSuministrosEncontrados").setString(0, nombre)
                .setString(1, via).setString(2, zona)
                .setString(3, direccion).setInteger(4, idProvincia).setInteger(5, idDistrito).list();
        return lista;
    }

    @Override
    public List<mac_TableBeanBinding_buscarSuministro_Avanzada> buscarSuministro_Tipo_Documento(Session s, String tipoDocumento, String numeroDocumento) throws RuntimeException {
        List<mac_TableBeanBinding_buscarSuministro_Avanzada> lista = null;
        lista = s.getNamedQuery("mac_TableBeanBinding_buscarSuministro_Avanzada.getSuministroTipoDocumento").setString(0, tipoDocumento).setString(1, numeroDocumento).list();
        return lista;
    }
    ////////////////////////////////////

    @Override
    public List<mac_TableBeanBinding_Documento> buscarDocumentosApelacion(Session s, int tipoBusqueda, String nombre, String tipoDocumento, String numeroDocumento, Date fechaMenor, Date fechaMayor, Integer limite, Boolean anulados) throws RuntimeException {
        List<mac_TableBeanBinding_Documento> lista = null;

        Query q = s.getNamedQuery("mac_TableBeanBinding_Documento.getDocumentosApelacion");
        q.setInteger(0, tipoBusqueda);
        q.setString(1, nombre);
        q.setString(2, tipoDocumento);
        q.setString(3, numeroDocumento);
        q.setDate(4, fechaMenor);
        q.setDate(5, fechaMayor);
        q.setInteger(6, limite);
        q.setBoolean(7, anulados);
        lista = q.list();
        return lista;
    }

    @Override
    public List<mac_TableBeanBinding_Documento> buscarDocumentosAplicacion(Session s, int tipoBusqueda, String nombre, String tipoDocumento, String numeroDocumento, Date fechaMenor, Date fechaMayor, Integer limite, Boolean anulados) throws RuntimeException {
        List<mac_TableBeanBinding_Documento> lista = null;

        Query q = s.getNamedQuery("mac_TableBeanBinding_Documento.getDocumentosAplicacion");
        q.setInteger(0, tipoBusqueda);
        q.setString(1, nombre);
        q.setString(2, tipoDocumento);
        q.setString(3, numeroDocumento);
        q.setDate(4, fechaMenor);
        q.setDate(5, fechaMayor);
        q.setInteger(6, limite);
        q.setBoolean(7, anulados);
        lista = q.list();
        return lista;
    }

    @Override
    public List<mac_TableBeanBinding_Documento> buscarDocumentosReconsideracion(Session s, int tipoBusqueda, String nombre, String tipoDocumento, String numeroDocumento, Date fechaMenor, Date fechaMayor, Integer limite, Boolean anulados) throws RuntimeException {
        List<mac_TableBeanBinding_Documento> lista = null;

        Query q = s.getNamedQuery("mac_TableBeanBinding_Documento.getDocumentosReconsideracion");
        q.setInteger(0, tipoBusqueda);
        q.setString(1, nombre);
        q.setString(2, tipoDocumento);
        q.setString(3, numeroDocumento);
        q.setDate(4, fechaMenor);
        q.setDate(5, fechaMayor);
        q.setInteger(6, limite);
        q.setBoolean(7, anulados);
        lista = q.list();
        return lista;
    }

    @Override
    public List<mac_TableBeanBinding_Documento> buscarDocumentosReclamo(Session s, int tipoBusqueda, String nombre, String tipoDocumento, String numeroDocumento, Date fechaMenor, Date fechaMayor, Integer limite, Boolean anulados) throws RuntimeException {
        List<mac_TableBeanBinding_Documento> lista = null;

        Query q = s.getNamedQuery("mac_TableBeanBinding_Documento.getDocumentosReclamo");
        q.setInteger(0, tipoBusqueda);
        q.setString(1, nombre);
        q.setString(2, tipoDocumento);
        q.setString(3, numeroDocumento);
        q.setDate(4, fechaMenor);
        q.setDate(5, fechaMayor);
        q.setInteger(6, limite);
        q.setBoolean(7, anulados);
        lista = q.list();
        return lista;
    }

    @Override
    public List<mac_TableBeanBinding_Documento> buscarDocumentosProblema(Session s, int tipoBusqueda, String nombre, String tipoDocumento, String numeroDocumento, Date fechaMenor, Date fechaMayor, Integer limite, Boolean anulados) throws RuntimeException {
        List<mac_TableBeanBinding_Documento> lista = null;

        Query q = s.getNamedQuery("mac_TableBeanBinding_Documento.getDocumentosProblema");
        q.setInteger(0, tipoBusqueda);
        q.setString(1, nombre);
        q.setString(2, tipoDocumento);
        q.setString(3, numeroDocumento);
        q.setDate(4, fechaMenor);
        q.setDate(5, fechaMayor);
        q.setInteger(6, limite);
        q.setBoolean(7, anulados);
        lista = q.list();
        return lista;
    }

    @Override
    public List<mac_TableBeanBinding_Documento> buscarDocumentosSolicitud(Session s, int tipoBusqueda, String nombre, String tipoDocumento, String numeroDocumento, Date fechaMenor, Date fechaMayor, Integer limite, Boolean anulados) throws RuntimeException {
        List<mac_TableBeanBinding_Documento> lista = null;

        Query q = s.getNamedQuery("mac_TableBeanBinding_Documento.getDocumentosSolicitud");
        q.setInteger(0, tipoBusqueda);
        q.setString(1, nombre);
        q.setString(2, tipoDocumento);
        q.setString(3, numeroDocumento);
        q.setDate(4, fechaMenor);
        q.setDate(5, fechaMayor);
        q.setInteger(6, limite);
        q.setBoolean(7, anulados);
        lista = q.list();
        return lista;
    }

    @Override
    public List<mac_TableBeanBinding_Documento> buscarDocumentosNegociacion(Session s, int tipoBusqueda, String nombre, String tipoDocumento, String numeroDocumento, Date fechaMenor, Date fechaMayor, Integer limite, Boolean anulados) {
        List<mac_TableBeanBinding_Documento> lista = null;
        Query q = s.getNamedQuery("mac_TableBeanBinding_Documento.getDocumentosNegociacion");
        q.setInteger(0, tipoBusqueda);
        q.setString(1, nombre);
        q.setString(2, tipoDocumento);
        q.setString(3, numeroDocumento);
        q.setDate(4, fechaMenor);
        q.setDate(5, fechaMayor);
        q.setInteger(6, limite);
        q.setBoolean(7, anulados);
        lista = q.list();
        return lista;
    }

    @Override
    public TbContratoSuministroPendiente buscarContratoPendiente(Session s, Integer numContrato) throws RuntimeException {
        TbContratoSuministroPendiente tbContratoSuministroPendiente = null;
        Query query = s.createQuery("from TbContratoSuministroPendiente as o where o.idCorrNumContratoPendiente=? ").setInteger(0, numContrato);
        if (query != null) {
            tbContratoSuministroPendiente = (TbContratoSuministroPendiente) query.uniqueResult();
        }

        return tbContratoSuministroPendiente;
    }

    @Override
    public TbOficioRptaPK buscarOficioRpta(Session s, Integer idCorrNumContratoPendiente) throws RuntimeException {
        TbOficioRptaPK oficioRptaPK = null;
        TbOficioRpta oficioRpta = null;
        Query query = s.createQuery("from TbOficioRpta as o where o.idCorrNumContratoPendiente=? and o.flagAnulado = false ").setInteger(0, idCorrNumContratoPendiente);
        if (query != null) {
            oficioRpta = (TbOficioRpta) query.uniqueResult();
        }

        return oficioRptaPK;
    }

    @Override
    public TbContratoSuministroPendiente buscarContratoPendienteNumeroSolicitud(Session s, Long numSolicitud) throws RuntimeException {
        TbContratoSuministroPendiente tbContratoSuministroPendiente = null;
        Query query = s.createQuery("from TbContratoSuministroPendiente as o where o.numSolicitud=? ").setLong(0, numSolicitud);
        if (query != null) {
            tbContratoSuministroPendiente = (TbContratoSuministroPendiente) query.uniqueResult();
        }

        return tbContratoSuministroPendiente;
    }

    @Override
    public List<TO_Consulta_Contrato> buscarContratoPendienteDniSolicitante(Session s, int tipoBusqueda, String idTipoDocumentoT, String numDocumento, String nombreSolicitante, int limite) {
        List<TO_Consulta_Contrato> lista = null;
        Query q = s.createSQLQuery("select * from sp_mac_buscar_contratos_pendientes_busqavanz(?,?,?,?,?)");
        q.setInteger(0, tipoBusqueda);
        q.setString(1, idTipoDocumentoT);
        q.setString(2, numDocumento);
        q.setString(3, nombreSolicitante);
        q.setInteger(4, limite);
        q.setResultTransformer(Transformers.aliasToBean(TO_Consulta_Contrato.class));
        lista = q.list();
        return lista;
    }

    @Override
    public List<TO_Consulta_By_DNI_Nombre_Solicitud> buscarOficioRespuesta(Session s, int tipoBusqueda, String idTipoDoc, String numDoc, String solicitante, int limite) {
        List<TO_Consulta_By_DNI_Nombre_Solicitud> lista = null;
        Query q = s.createSQLQuery("select * from sp_mac_buscar_oficiorpta_by_dni_nombre_sol(?,?,?,?,?)");
        q.setInteger(0, tipoBusqueda);
        q.setString(1, idTipoDoc);
        q.setString(2, numDoc);
        q.setString(3, solicitante);
        q.setInteger(4, limite);
        q.setResultTransformer(Transformers.aliasToBean(TO_Consulta_By_DNI_Nombre_Solicitud.class));
        lista = q.list();
        return lista;
    }

    @Override
    public List<mac_TableBeanBinding_buscarConvenio> buscarConvenioNombreDireccionPaginado(Session s, String nombre, String direccion, int numRegistrosDevolver, int inicioPaginaActual) throws Exception {
        List<mac_TableBeanBinding_buscarConvenio> lista = null;
        lista = s.getNamedQuery("mac_TableBeanBinding_buscarConvenio.getConvenioNombreDireccion").setString(0, nombre).setString(1, direccion).setInteger(2, numRegistrosDevolver).setInteger(3, inicioPaginaActual).list();
        return lista;
    }

    @Override
    public List<mac_TableBeanBinding_buscarConvenio> buscarConvenioNumIncripcionPaginado(Session s, long numInscripcion, int numRegistroDevolver, int inicioPaginaActual) throws Exception {
        List<mac_TableBeanBinding_buscarConvenio> lista = null;
        lista = s.getNamedQuery("mac_TableBeanBinding_buscarConvenio.getConvenioNumInscripcion").setLong(0, numInscripcion).setInteger(1, numRegistroDevolver).setInteger(2, inicioPaginaActual).list();
        return lista;
    }

    @Override
    public List<mac_TableBeanBinding_buscarConvenio> buscarConvenioNumeroDocumentoTitularSuministroPaginado(Session s, String idTipoDocumento, String numDocumento, int numRegistroDevolver, int inicioPaginaActual) throws Exception {
        List<mac_TableBeanBinding_buscarConvenio> lista = null;
        lista = s.getNamedQuery("mac_TableBeanBinding_buscarConvenio.getConvenioNumeroDocumentoTitularSuministro").setString(0, idTipoDocumento).setString(1, numDocumento).setInteger(2, numRegistroDevolver).setInteger(3, inicioPaginaActual).list();
        return lista;
    }

    @Override
    public List<TO_ReciboColateral> buscarColateralCRC__MAC(Session s, Integer opcBusqueda, String recColSerie, String recColCodigo, String recColVerificacion, Long numSolicitud, String idTipoDoc, String numDoc) throws Exception {
        List<TO_ReciboColateral> lista = null;
        Query q = s.createSQLQuery("select * from sp_mac_rep_buscar_recibo_colateral(?,?,?,?,?,?,?)");
        q.setInteger(0, opcBusqueda);
        q.setString(1, recColSerie);
        q.setString(2, recColCodigo);
        q.setString(3, recColVerificacion);
        q.setLong(4, numSolicitud);
        q.setString(5, idTipoDoc);
        q.setString(6, numDoc);
        q.setResultTransformer(Transformers.aliasToBean(TO_ReciboColateral.class));
        if (q != null) {
            lista = q.list();
        }
        return lista;
    }

    @Override
    public TO_DesagueIndustrialInspeccion detalleVMAImporteFacturado(Session s, Long suministro) throws Exception {
        TO_DesagueIndustrialInspeccion obj = null;
        Query q = s.createSQLQuery("select * from sp_mac_detalleVMAImporteFacturado(?)");
        q.setLong(0, suministro);
        obj = (TO_DesagueIndustrialInspeccion) q.setResultTransformer(Transformers.aliasToBean(TO_DesagueIndustrialInspeccion.class)).uniqueResult();
        return obj;

    }

    @Override
    public List<TO_Nota> buscarNotaCNP__MAC(Session s, Integer opcBusqueda, String notaSerie, String notaCodigo, String notaVerificacion, Long numSolicitud, String idTipoDoc, String numDoc) throws Exception {
        List<TO_Nota> lista = null;
        Query q = s.createSQLQuery("select * from sp_mac_rep_buscar_nota(?,?,?,?,?,?,?)");
        q.setInteger(0, opcBusqueda);
        q.setString(1, notaSerie);
        q.setString(2, notaCodigo);
        q.setString(3, notaVerificacion);
        q.setLong(4, numSolicitud);
        q.setString(5, idTipoDoc);
        q.setString(6, numDoc);
        q.setResultTransformer(Transformers.aliasToBean(TO_Nota.class));
        if (q != null) {
            lista = q.list();
        }
        return lista;
    }

    @Override
    public TbConvenioDeudaParametrosAutorizados buscarConvenioDeudaParametrosAutorizadosXSuministro(Session s, Long numInscripcion) throws RuntimeException {
        TbConvenioDeudaParametrosAutorizados tcdpa = null;
        try {
//            Query q = s.createQuery("FROM TbConvenioDeudaParametrosAutorizados t WHERE t.numInscripcion = ? AND t.dniUsuarioAutoriza=? AND date(t.fechaRegistro)=? AND t.flagConvenioGenerado=false ORDER BY t.fechaRegistro desc").setLong(0, numInscripcion).setString(1, dniUsuario).setDate(2, fecha);
            //Devuelve el ultimo registro ligado al suministro siempre y cuando aún no se haya registrado el convenio
            Query q = s.createQuery("FROM TbConvenioDeudaParametrosAutorizados t WHERE t.numInscripcion = ? AND t.flagConvenioGenerado=false ORDER BY t.fechaRegistro desc").setLong(0, numInscripcion);
            if (q.list() != null && !q.list().isEmpty()) {
                tcdpa = (TbConvenioDeudaParametrosAutorizados) q.list().get(0);
            }
        } catch (RuntimeException e) {
            throw e;
        }
        return tcdpa;
    }

    @Override
    public Long obtenerCorrelativoDocumento(Session s, String opcionCorr, Long idCorrZonal, Integer anio) throws RuntimeException {
        Long corrNumDocumento = null;
        TbZonal tbZonal = null;
        try {
            Parametro opcCorrNumOficio = Parametro.getOpcCorrNumDocumento(opcionCorr);
            tbZonal = tbZonalFacadeLocal.find(s, idCorrZonal);
            switch (opcCorrNumOficio) {
                case opcCorrNumOficio_ZONAL:
                    if (tbZonal.getCorrAnioOficio().equals(anio)) {
                        corrNumDocumento = tbZonal.getCorrNumOficio() + 1;
                    } else if (tbZonal.getCorrAnioOficio().intValue() < anio.intValue()) {
                        corrNumDocumento = new Long(1);
                        tbZonal.setCorrAnioOficio(anio);
                        tbZonal.setCorrNumCarta(corrNumDocumento);
                    }
                    tbZonal.setCorrNumOficio(corrNumDocumento);
                    s.update(tbZonal);
                    break;
                case opcCorrNumCarta_ZONAL:
                    if (tbZonal.getCorrAnioOficio().equals(anio)) {
                        corrNumDocumento = tbZonal.getCorrNumCarta() + 1;
                    } else if (tbZonal.getCorrAnioOficio().intValue() < anio.intValue()) {
                        corrNumDocumento = new Long(1);
                        tbZonal.setCorrAnioOficio(anio);
                        tbZonal.setCorrNumOficio(corrNumDocumento);
                    }
                    tbZonal.setCorrNumCarta(corrNumDocumento);
                    s.update(tbZonal);
                    break;
            }
        } catch (RuntimeException e) {
            verlog.warn("obtenerCorrelativoNumeroOficio", e);
            throw e;
        } catch (Exception ex) {
            verlog.warn("obtenerCorrelativoNumeroOficio", ex);
        }
        return corrNumDocumento;
    }

    @Override
    public TO_CartaRoturaPavimento buscarCartaRoturaPavimento(Session s, Long corrCartaMunicipalidadRoturaPavimento, int cartaAnio, Long idCorrZonal) throws Exception {
        TO_CartaRoturaPavimento toCartaRoturaPavimento = null;
        try {
            TbOficioRpta tbOficioRpta = (TbOficioRpta) s.createCriteria(TbOficioRpta.class).add(
                    Restrictions.eq("corrCartaMunicipalidadRoturaPavimento", corrCartaMunicipalidadRoturaPavimento))
                    .add(Restrictions.eq("tbOficioRptaPK.oficioAnio", cartaAnio)).add(Restrictions.eq("idCorrZonal", idCorrZonal)).uniqueResult();
            if (tbOficioRpta != null) {
                if (Boolean.TRUE == tbOficioRpta.getFlagAnulado()) {
                    throw new ExceptionComercial("EL OFICIO DE RESPUESTA N° " + String.format("%04d", tbOficioRpta.getOficioNumLocal()) + "-" + tbOficioRpta.getTbOficioRptaPK().getOficioAnio() + " SE ENCUENTRA ANULADO ");
            }
                if (tbOficioRpta.getCorrCartaMunicipalidadRoturaPavimento() != null) {
                    TbSolicitudServicio tbSolicitudServicio = tbOficioRpta.getTbSolicitudServicio();
                    Collection<TbSolicitudDatosComplementarios> listSolDatosComplementarios = tbSolicitudServicio.getTbSolicitudDatosComplementariosCollection();
                    String nombreSolicitante = "";
                    String direccionSolicitante = "";
                    String direccionPredio = "";
                    for (TbSolicitudDatosComplementarios dc : listSolDatosComplementarios) {
                        if (dc.getTbSolicitudDatosComplementariosPK().getIdTipoComplementoSolicitudT().equals(Parametro.IdTipoComplementoSolicitudT_SOLICITANTE.getVal())) {
                            nombreSolicitante = dc.getCodigoCliente() + " - " + Funciones.getNombreCompleto(dc.getNombre(), dc.getApellidoPaterno(), dc.getApellidoMaterno());
                            direccionSolicitante = dc.getDireccion();
                        }
                        if (dc.getTbSolicitudDatosComplementariosPK().getIdTipoComplementoSolicitudT().equals(Parametro.IdTipoComplementoSolicitudT_PREDIO.getVal())) {
                            direccionPredio = dc.getDireccion();
                        }
                    }
                    TbZonal tbZonal = tbZonalFacadeLocal.find(s, tbOficioRpta.getIdCorrZonal());
                    toCartaRoturaPavimento = new TO_CartaRoturaPavimento();
                    toCartaRoturaPavimento.setCorrCartaMunicipalidadRoturaPavimento(tbOficioRpta.getCorrCartaMunicipalidadRoturaPavimento());
                    toCartaRoturaPavimento.setNumCarta(String.format("%04d", tbOficioRpta.getCorrCartaMunicipalidadRoturaPavimento()) + "-" + tbOficioRpta.getTbOficioRptaPK().getOficioAnio());
                    toCartaRoturaPavimento.setNumOficio(String.format("%04d", tbOficioRpta.getOficioNumLocal()) + "-" + tbOficioRpta.getTbOficioRptaPK().getOficioAnio() + "-" + tbZonal.getAbreviatura());
                    toCartaRoturaPavimento.setIdTipoServicioT(tbSolicitudServicio.getIdTipoServicioT());
                    toCartaRoturaPavimento.setDescTipoServicio(Parametro.getTipoServicio(tbSolicitudServicio.getIdTipoServicioT()).getDescripcion());
                    toCartaRoturaPavimento.setSolicitante(nombreSolicitante);
                    toCartaRoturaPavimento.setDireccionPredio(direccionPredio.equals("") ? direccionSolicitante : direccionPredio);
                    toCartaRoturaPavimento.setOficioAnio(tbOficioRpta.getTbOficioRptaPK().getOficioAnio());
                    toCartaRoturaPavimento.setOficioNumero(tbOficioRpta.getTbOficioRptaPK().getOficioNumero());
                    toCartaRoturaPavimento.setNumSolicitud(tbSolicitudServicio.getNumSolicitud());
                    toCartaRoturaPavimento.setFlagAutorizaRoturaPavimento(tbOficioRpta.getFlagAutorizaRoturaPavimento());
                    toCartaRoturaPavimento.setFlagTieneServicioRoturaPavimento(tbOficioRpta.getFlagTieneServicioRoturaPavimento());
                    toCartaRoturaPavimento.setDocumentoMunicipalidadRoturaPavimento(tbOficioRpta.getDocumentoMunicipalidadRoturaPavimento());
                    toCartaRoturaPavimento.setFechaDocumentoMunicipalidad(tbOficioRpta.getFechaDocumentoMunicipalidad() != null ? new Fecha(tbOficioRpta.getFechaDocumentoMunicipalidad()).getFecha() : "");
                    TbZonalCartas tbZonalCartas = (TbZonalCartas) s.createCriteria(TbZonalCartas.class).add(Restrictions.eq("oficioNumero", tbOficioRpta.getTbOficioRptaPK().getOficioNumero()))
                            .uniqueResult();
                    toCartaRoturaPavimento.setObservacion(tbZonalCartas.getObservacion());
                }
            }
        } catch (RuntimeException e) {
            verlog.warn("buscarCartaRoturaPavimento", e);
            throw e;
        } catch (Exception ex) {
            verlog.warn("buscarCartaRoturaPavimento", ex);
        }
        return toCartaRoturaPavimento;
    }

    @Override
    public MontosSuministro obtenerMontosSuministroCtaCte(Session s, Long numInscripcion) {
        return (MontosSuministro) s.getNamedQuery("MontosSuministro.getMontosCtaCte").setLong(0, numInscripcion).uniqueResult();
    }
    
    @Override
    public List<mac_TableBeanBinding_Consulta_Cuenta_Corriente_Cabecera> buscarConsultaCuentaCorrienteDatos(Session s, Long num_inscripcion) throws RuntimeException {
        List<mac_TableBeanBinding_Consulta_Cuenta_Corriente_Cabecera> lista;        
        try {            
            lista = s.getNamedQuery("mac_TableBeanBinding_Consulta_Cuenta_Corriente_Cabecera.getCabezaCuentaCorriente").setLong(0, num_inscripcion).list();
        } catch (RuntimeException e) {
            verlog.warn("AdministrarSuministroDAO-------->" + e.getMessage());
            throw e;
        }
        return lista;
    }
    
    @Override
    public mac_TableBeanBinding_Consulta_Cuenta_Corriente_Cabecera buscarConsultaCuentaCorrienteDatosPojo(Session s, Long num_inscripcion) throws RuntimeException {
        mac_TableBeanBinding_Consulta_Cuenta_Corriente_Cabecera datosSuministro;
        try {            
            datosSuministro = (mac_TableBeanBinding_Consulta_Cuenta_Corriente_Cabecera) s.getNamedQuery("mac_TableBeanBinding_Consulta_Cuenta_Corriente_Cabecera.getCabezaCuentaCorriente").setLong(0, num_inscripcion).uniqueResult();
        } catch (RuntimeException e) {
            verlog.warn("buscarConsultaCuentaCorrienteDatos-------->" + e.getMessage());
            throw e;
        }
        return datosSuministro;
    }
    
    @Override
    public List<CargosSuministro> buscarCargosPorSuministro(Session s, Long numInscripcion, String idEstCargoT, Long idConcepto, Boolean flagAnulados) throws Exception  {
        return s.getNamedQuery("CargosSuministro.getCargosSuministro")
                .setLong(0, numInscripcion)
                .setString(1, flagAnulados&&idEstCargoT.isEmpty()?"0":idEstCargoT)// 0:Solo Anulados
                .setLong(2, idConcepto == null ? -1L:idConcepto)
                .setBoolean(3, flagAnulados).list();
    }
    
    @Override
    public CargosSuministro buscarCargoDeProgramaCorte(Session s, Long idCorrCargosSuministro) throws Exception {
        return (CargosSuministro)s.getNamedQuery("CargosSuministro.getCargoSuministroById")
                .setLong(0, idCorrCargosSuministro).uniqueResult();
    }
    
    
    @Override
    public List<DatosBasicosSuministro> buscarSuministroBasico_Tipo_Documento(Session s, String tipoDocumento, String numeroDocumento) throws Exception {
        List<DatosBasicosSuministro> lista = null;
        lista = s.getNamedQuery("DatosBasicosSuministro.getSuministroPorNumeroDocumento").setString(0, tipoDocumento).setString(1, numeroDocumento).list();
        return lista;
    }

    @Override
    public void registrarNotificacionRespuestaSunass(Session s, Long numInscripcion, String idTipoAsuntoNotificacionRespuestaSunassT, Long numApelacion, String numDocumentoNotificacionRespuestaSunass, String idUsuarioRegistro, String nombreUsuarioRegistro, MultipartFile archivoDocumentoSunass) throws Exception {        
        TbSuministro tbSuministro;
        TbReclamo tbReclamo;
        TbRecursoApelacion tbRecursoApelacion;                
        TbRecursoApelacionResolucionSunass tbRecursoApelacionResolucionSunass;
        String urlDocumentoNotificacionRespuestaSunass = "";
        String descripcionComportamientoComercial = "";
        String asuntoCorreo = "";        
        String idTipoAnexo = "";
        String numAnexo = "";
        String mensajeReclamoFinalizado = "";
        String mensajeExisteResolucionYaRegistrada = "";
        numDocumentoNotificacionRespuestaSunass = numDocumentoNotificacionRespuestaSunass.replace("/", "-");
        try {            
            Date fecha = Calendar.getInstance().getTime();
            String descripcionTipoAsuntoNotificacionRespuestaSunassT = Parametro.getIdTipoAsuntoNotificacionRespuestaSunassT(idTipoAsuntoNotificacionRespuestaSunassT).getDescripcion();        
            String nombreArchiivoPartes [] = archivoDocumentoSunass.getOriginalFilename().split("\\.");
            String extension = nombreArchiivoPartes[nombreArchiivoPartes.length-1];          
            // VALIDACION
            tbSuministro = (TbSuministro) s.get(TbSuministro.class, numInscripcion);            
            if(tbSuministro == null) throw new ExceptionComercial("SUMINISTRO N° " + numInscripcion + " NO EXISTE.");            
            //if(Parametro.idTipoAsuntoNotificacionRespuestaSunassT_RESOLUCION_SUNASS_APELACION.getVal().equals(idTipoAsuntoNotificacionRespuestaSunassT)){
            if(numApelacion != null){
                tbRecursoApelacion = (TbRecursoApelacion) s.get(TbRecursoApelacion.class, numApelacion);
                if(tbRecursoApelacion == null) throw new ExceptionComercial("APELACION N° " + numApelacion + " NO EXISTE.");                
                Long numInscripcionAux = tbRecursoApelacion.getNumInscripcion();
                if (!numInscripcion.equals(numInscripcionAux)) throw new ExceptionComercial("APELACION N° " + numApelacion + " NO PERTENECE A SUMINISTRO N° " + numInscripcion + " SINO AL SUMINISTRO N° " + numInscripcionAux);            
                tbReclamo = tbRecursoApelacion.getTbReclamo();            
//                if (Boolean.TRUE == tbReclamo.getFlagReclamoFinalizado()) throw new ExceptionComercial(tbReclamo.getObservacionFin());
                tbRecursoApelacionResolucionSunass = tbRecursoApelacion.getTbRecursoApelacionResolucionSunass();
//                if (tbRecursoApelacionResolucionSunass != null) throw new ExceptionComercial("APELACION N° " + numApelacion + " YA CUENTA CON RESOLUCIÓN DE SUNASS N° " + tbRecursoApelacionResolucionSunass.getRsNumero() + "-" + tbRecursoApelacionResolucionSunass.getRsAnio() + ".");            
                if (tbRecursoApelacion.getIdUsuarioEnvioExpedienteSunass() == null) 
                    throw new ExceptionComercial("APELACION N° " + numApelacion + " NO HA SIDO ENVIADO A SUNASS");           
//                if (!Parametro.IdEstadoApelacion_REMITIDO_A_SUNASS.getVal().equals(tbRecursoApelacion.getIdEstadoApelacionT())) 
//                    throw new ExceptionComercial("APELACION N° " + numApelacion + " ESTÁ EN ESTADO '" + Parametro.getEstadoApelacion(tbRecursoApelacion.getIdEstadoApelacionT()).getDescripcion() + "', DEBE ESTAR EN ESTADO '" + Parametro.IdEstadoApelacion_REMITIDO_A_SUNASS.getDescripcion() + "'");           
                // tbReclamoFacadeLocal.verificarTieneQueja(tbReclamo);// APEDIDO DEL SEÑOR PATIÑO POR CORREO DEL 22/05/2024
                //SUBIR ARCHIVO                
                String nombreArchivoResolucionTrass = numInscripcion + "_" + tbReclamo.getIdCorrReclamo() + "_" + numApelacion + "_" + numDocumentoNotificacionRespuestaSunass + "." + extension;
                urlDocumentoNotificacionRespuestaSunass = huaweiClienteServicio.uploadFileTos3bucketNameSisgecoProcesoReclamoNotificacionRespuestaSunassDocumentos(archivoDocumentoSunass, nombreArchivoResolucionTrass);                
                String hipervinculoDocumentoSunass = "<a style=\"color:blue\" href=\""+ urlDocumentoNotificacionRespuestaSunass + "\"target=_blank\">"+ numDocumentoNotificacionRespuestaSunass +"</a>";
                //ACTUALIZACION APELACION                
                
                //  SE AGREGA SEGUNDA CONDICIÓN PARA QUE PERMITA INGRESO EN OAJ DE RESOLUCIONES QUE EN EN SISGECO YA HAYAN SIDO REGISTRADO
                // SI HAY UNA RESULUCIÓN ENTONCES NO SE DEBE REGISTRAR LA RESOLUCIÓN NI EL SEGUIMIENTO.
                if (tbRecursoApelacionResolucionSunass == null && Boolean.FALSE == tbReclamo.getFlagReclamoFinalizado()){ 
                
                    Integer numNotificacionRespuestaSunassInteger = (Integer) s.createSQLQuery("select cast((count(*) +1) as int4) from tb_recurso_apelacion_notificacion_respuesta_sunass where id_corr_recurso_apelacion = ?").setLong(0, numApelacion).uniqueResult();

                    TbRecursoApelacionNotificacionRespuestaSunass tbRecursoApelacionNotificacionRespuestaSunass = new TbRecursoApelacionNotificacionRespuestaSunass();
                    tbRecursoApelacionNotificacionRespuestaSunass.setIdCorrNotificacionRespuestaSunass(Funciones.getSiguienteCorrelativoTabla(s, "TbRecursoApelacionNotificacionRespuestaSunass", "idCorrNotificacionRespuestaSunass"));
                    tbRecursoApelacionNotificacionRespuestaSunass.setTbRecursoApelacion(tbRecursoApelacion);
                    tbRecursoApelacionNotificacionRespuestaSunass.setNumNotificacionRespuestaSunass(numNotificacionRespuestaSunassInteger);
                    tbRecursoApelacionNotificacionRespuestaSunass.setIdTipoAsuntoNotificacionRespuestaSunassT(idTipoAsuntoNotificacionRespuestaSunassT);
                    tbRecursoApelacionNotificacionRespuestaSunass.setDesTipoAsuntoNotificacionRespuestaSunassT(ServicioListas.descripcionIdObjetoTipo(servicioListas.getListaTipoAsuntooNotificacionRespuestaSunass(), idTipoAsuntoNotificacionRespuestaSunassT));
                    tbRecursoApelacionNotificacionRespuestaSunass.setNumDocumentoNotificacionRespuestaSunass(numDocumentoNotificacionRespuestaSunass);
                    tbRecursoApelacionNotificacionRespuestaSunass.setFechaRegistroNotificacionRespuestaSunass(fecha);               
                    tbRecursoApelacionNotificacionRespuestaSunass.setIdUsuarioRegistroNotificacionRespuestaSunass(idUsuarioRegistro);
                    tbRecursoApelacionNotificacionRespuestaSunass.setNombreUsuarioRegistroNotificacionRespuestaSunass(nombreUsuarioRegistro);
                    tbRecursoApelacionNotificacionRespuestaSunass.setUrlDocumentoNotificacionRespuestaSunass(urlDocumentoNotificacionRespuestaSunass);

                    s.saveOrUpdate(tbRecursoApelacionNotificacionRespuestaSunass);

                    tbRecursoApelacion.setIdEstadoApelacionT(Parametro.IdEstadoApelacion_NOTIFICACION_RESPUESTA_SUNASS_RESOLUCION.getVal());
                    tbRecursoApelacion.setTbRecursoApelacionNotificacionRespuestaSunass(tbRecursoApelacionNotificacionRespuestaSunass);
                    tbRecursoApelacion.setIdTipoAsuntoNotificacionRespuestaSunassT(idTipoAsuntoNotificacionRespuestaSunassT);
                    tbRecursoApelacion.setNumDocumentoNotificacionRespuestaSunass(numDocumentoNotificacionRespuestaSunass);
                    tbRecursoApelacion.setFechaRegistroNotificacionRespuestaSunass(fecha);               
                    tbRecursoApelacion.setUrlDocumentoNotificacionRespuestaSunass(urlDocumentoNotificacionRespuestaSunass);

                    s.saveOrUpdate(tbRecursoApelacion);                


                    //DERIVACION                                
                    TbSeguimientoRecursoApelacion tbSeguimientoRecursoApelacion = new TbSeguimientoRecursoApelacion();
                    TbSeguimientoRecursoApelacion tbSeguimientoRecursoApelacionUltimo = tbReclamoFacadeLocal.buscarUltimoSeguimientoRecursoApelacion(s, tbRecursoApelacion.getIdCorrRecursoApelacion());                                            
                    tbSeguimientoRecursoApelacion.setTbRecursoApelacion(tbRecursoApelacion);
                    tbSeguimientoRecursoApelacion.setFechaTareaRealizada(fecha);
                    tbSeguimientoRecursoApelacion.setIdAreaActualT(tbSeguimientoRecursoApelacionUltimo.getIdAreaSiguienteT());
                    tbSeguimientoRecursoApelacion.setTareaAreaActual("SE REGISTRÓ NOTIFICACION DE RESOLUCIÓN DE SUNASS N° " + hipervinculoDocumentoSunass  + " EN OAJ POR USUARIO: " + idUsuarioRegistro + " - "+ nombreUsuarioRegistro);
                    tbSeguimientoRecursoApelacion.setIdAreaSiguienteT(Parametro.IdArea_COMERCIALIZACION.getVal());
                    tbSeguimientoRecursoApelacion.setTareaAreaSiguiente( "REGISTRAR RESOLUCIÓN SUNASS. (DERIVACIÓN AUTOMÁTICA)");
                    tbSeguimientoRecursoApelacion.setFechaSeguimiento(fecha);
                    tbSeguimientoRecursoApelacion.setIdUsuario(Parametro.idUsuarioSistema_USUARIO_SISTEMA_1.getVal());
                    s.save(tbSeguimientoRecursoApelacion);
                    s.flush();
                    tbRecursoApelacion.setNumSeguimientoUlt(tbSeguimientoRecursoApelacion.getIdCorrSeguimientoRecursoApelacion().intValue());
                    tbRecursoApelacion.setFechaSeguimientoUlt(fecha);
                    s.update(tbRecursoApelacion);
                    s.flush();
                    
                } else{
                    if (tbRecursoApelacionResolucionSunass != null) mensajeExisteResolucionYaRegistrada  = "APELACION N° " + numApelacion + " YA CUENTA CON RESOLUCIÓN DE SUNASS N° " + tbRecursoApelacionResolucionSunass.getRsNumero() + "-" + tbRecursoApelacionResolucionSunass.getRsAnio() + ". ";
                    if(Boolean.TRUE == tbReclamo.getFlagReclamoFinalizado()) mensajeReclamoFinalizado = "(PROCESO DE RECLAMO " + tbReclamo.getIdCorrReclamo() + " FINALIZADO). ";
                }                    
                
                descripcionComportamientoComercial = "REGISTRO DE NOTIFICACION DE " + hipervinculoDocumentoSunass + " (" + descripcionTipoAsuntoNotificacionRespuestaSunassT + ")" +" DE SUMINISTRO " + numInscripcion + " DE RECLAMO N° " + tbReclamo.getIdCorrReclamo() + " DE APELACION N° " + numApelacion + " EN OAJ POR USUARIO: " + idUsuarioRegistro + " - "+ nombreUsuarioRegistro + ". " + mensajeExisteResolucionYaRegistrada + mensajeReclamoFinalizado;
                asuntoCorreo = "REGISTRO DE NOTIFICACION DE " + numDocumentoNotificacionRespuestaSunass + " DE TIPO " + descripcionTipoAsuntoNotificacionRespuestaSunassT + " DE SUMINISTRO " + numInscripcion +  " DE RECLAMO N° " + tbReclamo.getIdCorrReclamo() + " DE APELACION N° " + numApelacion + ". " + mensajeExisteResolucionYaRegistrada + mensajeReclamoFinalizado;
                idTipoAnexo = Parametro.IdAnexo_REGISTRO_NOTIFICACION_RESPUESTA_SUNASS_RESOLUCION.getVal();
                numAnexo = numApelacion.toString();
            } else{
                String nombreArchivoResolucionTrass = numInscripcion + "_" + numDocumentoNotificacionRespuestaSunass +  "_" + descripcionTipoAsuntoNotificacionRespuestaSunassT + "." + extension;
                urlDocumentoNotificacionRespuestaSunass = huaweiClienteServicio.uploadFileTos3bucketNameSisgecoProcesoReclamoNotificacionRespuestaSunassDocumentos(archivoDocumentoSunass, nombreArchivoResolucionTrass);                
                String hipervinculoDocumentoSunass = "<a style=\"color:blue\" href=\""+ urlDocumentoNotificacionRespuestaSunass + "\"target=_blank\">"+ numDocumentoNotificacionRespuestaSunass +"</a>";
                
                descripcionComportamientoComercial = "REGISTRO DE NOTIFICACION DE " + hipervinculoDocumentoSunass + " (" + descripcionTipoAsuntoNotificacionRespuestaSunassT + ")" + " DE SUMINISTRO " + numInscripcion + " EN OAJ POR USUARIO: " + idUsuarioRegistro + " - "+ nombreUsuarioRegistro;
                asuntoCorreo = "REGISTRO DE NOTIFICACION DE " + numDocumentoNotificacionRespuestaSunass + " DE TIPO " + descripcionTipoAsuntoNotificacionRespuestaSunassT + " DE SUMINISTRO " + numInscripcion;
                idTipoAnexo = Parametro.idTipoAsuntoNotificacionRespuestaSunassT_AMPLIACION_PLAZO.getInteger().equals(idTipoAsuntoNotificacionRespuestaSunassT) ? Parametro.IdAnexo_REGISTRO_NOTIFICACION_RESPUESTA_SUNASS_OFICIO_AMPLIACION_PLAZO.getVal():Parametro.IdAnexo_REGISTRO_NOTIFICACION_RESPUESTA_SUNASS_OFCIIO_REQUERIMIENTO_INFORMACION.getVal();
                numAnexo = numInscripcion.toString();
            }
            //COMPORTAMIENTO COMERCIAL
            TbComportamientoComercial comportamientoComercial = new TbComportamientoComercial();            
            comportamientoComercial.setDescripcion(descripcionComportamientoComercial);
            comportamientoComercial.setFechaProceso(fecha);
            comportamientoComercial.setIdTipoAnexo(idTipoAnexo);
            comportamientoComercial.setNumAnexo(numAnexo);
            comportamientoComercial.setTbSuministro(tbSuministro);
            s.save(comportamientoComercial);
            //ENVIAR CORREO
            String hipervinculoCorreo = "<a style=\"color:blue\" href=\""+ urlDocumentoNotificacionRespuestaSunass + "\"target=_blank\">"+ urlDocumentoNotificacionRespuestaSunass +"</a>";
//            String emailZonal = "denyls@hotmail.com";
            String emailMACZonal = servicioUsuario.getEmailZonal(tbSuministro.getIdProvincia());
            String mensaje = "Se le informa que OAJ registró la notificación del documento: " + numDocumentoNotificacionRespuestaSunass + ", con asunto: " + descripcionTipoAsuntoNotificacionRespuestaSunassT + ".<br><br>";
            mensaje += "El documento de SUNASS lo puede ver aquí:<br><br>" + hipervinculoCorreo;
            if (!mensajero.sendEmail(emailMACZonal, asuntoCorreo, mensaje, null, null, null, null)) throw new ExceptionComercial("OCURRIÓ UN PROBLEMA AL ENVIAR CORREO");
            
        } catch (Exception e) {           
            verlog.warn("registrarNotificacionRespuestaSunass-------->" + e.getMessage());
            throw e;
        }        
    }        
          
}
