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
import helper.Fecha;
import helper.Funciones;
import jakarta.persistence.TypedQuery;
import jakarta.persistence.criteria.CriteriaBuilder;
import jakarta.persistence.criteria.CriteriaQuery;
import jakarta.persistence.criteria.Join;
import jakarta.persistence.criteria.Predicate;
import jakarta.persistence.criteria.Root;
import java.math.BigDecimal;
import java.sql.Timestamp;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Collection;
import java.util.Collections;
import java.util.Date;
import java.util.List;
import org.hibernate.HibernateException;
import org.hibernate.Session;
import org.hibernate.query.NativeQuery;
import org.hibernate.transform.Transformers;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;
import org.springframework.web.multipart.MultipartFile;
import pojo.entity.CargosSuministro;
import pojo.entity.DatosBasicosSuministro;
import pojo.DetalleServConc;
import pojo.entity.MontosSuministro;
import pojo.entity.mac_TableBeanBinding_Consulta_Cuenta_Corriente_Cabecera;
import pojo.entity.mac_TableBeanBinding_Detalle_Recibos_x_Suministro;
import pojo.entity.mac_TableBeanBinding_Documento;
import pojo.entity.mac_TableBeanBinding_Recibos_x_Suministro;
import pojo.entity.mac_TableBeanBinding_buscarConvenio;
import pojo.entity.mac_TableBeanBinding_buscarSuministro_Avanzada;
import seguridad.servicios.ServicioUsuario;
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

@Repository
public class ConsultaMACDAO implements ConsultaMACDAOLocal {

  private static Logger verlog = LoggerFactory.getLogger(ConsultaMACDAO.class);

  @Autowired
  private TbOficioRptaFacadeLocal tbOficioRptaFacadeLocal;
  @Autowired
  private TbFactibilidadDatosTecnicosFacadeLocal tbFactibilidadDatosTecnicosFacadeLocal;
  @Autowired
  private TbServicioFacadeLocal tbServicioFacadeLocal;
  @Autowired
  private TbSolicitudServicioFacadeLocal tbSolicitudServicioFacadeLocal;
  @Autowired
  private TbSolicitudDatosComplementariosFacadeLocal tbSolicitudDatosComplementariosFacadeLocal;
  @Autowired
  private TbZonalFacadeLocal tbZonalFacadeLocal;
  @Autowired
  private AdministrarPredioDAOLocal administrarPredioDAOLocal;
  @Autowired
  private TbReclamoFacadeLocal tbReclamoFacadeLocal;
  @Autowired
  private HuaweiClienteServicio huaweiClienteServicio;
  @Autowired
  private EnviaMail mensajero;
  @Autowired
  private ServicioUsuario servicioUsuario;
  @Autowired
  private ServicioListas servicioListas;

  public void setTbServicioFacadeLocal(TbServicioFacadeLocal tbServicioFacadeLocal) {
    this.tbServicioFacadeLocal = tbServicioFacadeLocal;
  }

  public TbServicioFacadeLocal getTbServicioFacadeLocal() {
    return tbServicioFacadeLocal;
  }

  public void setTbSolicitudDatosComplementariosFacadeLocal(
      TbSolicitudDatosComplementariosFacadeLocal tbSolicitudDatosComplementariosFacadeLocal) {
    this.tbSolicitudDatosComplementariosFacadeLocal = tbSolicitudDatosComplementariosFacadeLocal;
  }

  public void setTbSolicitudServicioFacadeLocal(
      TbSolicitudServicioFacadeLocal tbSolicitudServicioFacadeLocal) {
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
  public List<TO_Servicio> obtenerServiciosParaComprobantePago(Session s)
      throws HibernateException {
    return this.tbServicioFacadeLocal.obtenerServiciosParaComprobantePago(s);
  }

  @Override
  public List<TbServicio> buscarServicios(Session s) throws HibernateException {
    return tbServicioFacadeLocal.findAll(s);
  }

  @Override
  public List<TbServicio> buscarServiciosSolicitudSimple(Session s) throws HibernateException {
    return tbServicioFacadeLocal.buscarServiciosSolicitudSimple(s);
  }

  @Override
  public List<TbServicio> buscarServiciosClaseSinCosto(Session s) throws HibernateException {
    return tbServicioFacadeLocal.buscarServiciosClaseSinCosto(s);
  }

  @Override
  public List<TbServicio> buscarServiciosClaseConCosto(Session s) throws HibernateException {
    return tbServicioFacadeLocal.buscarServiciosClaseConCosto(s);
  }

  @Override
  public List<TbServicio> buscarServiciosClaseColateral(Session s) throws HibernateException {
    return tbServicioFacadeLocal.buscarServiciosClaseColateral(s);
  }

  @Override
  public List<TbServicio> buscarServiciosClaseActividad(Session s) throws HibernateException {
    return tbServicioFacadeLocal.buscarServiciosClaseActividad(s);
  }

  @Override
  public List<TbServicio> buscarActividadesPorServicio(Session s, int numServicio)
      throws HibernateException {
    return tbServicioFacadeLocal.buscarActividadesPorServicio(s, numServicio);
  }

  @Override
  public List<TbServicio> buscarServicios(Session s, Integer... numServicios) {
    return tbServicioFacadeLocal.buscarServicios(s, numServicios);
  }

  @Override
  public List<TbServicio> buscarServicios_filtroFactibilidad(Session s, TbFactibilidad factibilidad)
      throws Exception {
    List<TbServicio> lista_todos = s.createQuery("from  TbServicio as o ").list();
    if (factibilidad.getCoaguaResultadoFactibilidad()) {

      String hql01 = """
          from TbServicio as o
          where o.idActividadT = 2
          and o.idClaseActividadT != :idCoaguaTipoTerreno""";

      List<TbServicio> lista_a_eliminar_tipo_terreno =
          s.createQuery(hql01, TbServicio.class).setParameter("idCoaguaTipoTerreno",
              Integer.parseInt(factibilidad.getIdCoaguaTipoTerrenoT())).list();

      String hql02 = """
          from TbServicio as o
          where o.idActividadT = 3
          and o.idClaseActividadT != :idCoaguaDiametro""";

      List<TbServicio> lista_a_eliminar_tipo_diametro = s.createQuery(hql02, TbServicio.class)
          .setParameter("idCoaguaDiametro", Integer.parseInt(factibilidad.getIdCoaguaDiametroT()))
          .list();

      lista_todos.removeAll(lista_a_eliminar_tipo_terreno);
      lista_todos.removeAll(lista_a_eliminar_tipo_diametro);
    } else {
      List<TbServicio> lista_a_eliminar_sin_agua =
          s.createQuery("from  TbServicio as o where o.idActividadT in(2,3) ").list();

      lista_todos.removeAll(lista_a_eliminar_sin_agua);
    }
    return lista_todos;
  }

  @Override
  public TO_ServiciosFactibilidad buscarServiciosFactibilidad(Session s,
      TbFactibilidad tbFactibilidad) throws Exception {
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
    List<TbSolicitudServiciosSolicitados> servSolic = s
        .createNamedQuery("TbSolicitudServiciosSolicitados.findByNumSolicitud",
            TbSolicitudServiciosSolicitados.class)
        .setParameter("numSolicitud", tbSolicitudServicio.getNumSolicitud()).list();

    Parametro origenConexionFisica;
    if (tbFactibilidad.getCoaguaResultadoFactibilidad()) {
      origenConexionFisica =
          Parametro.getOrigenConexionFisica(tbFactibilidad.getIdOrigenConexionAguaT());
      TbServicio tbServicio;
      switch (origenConexionFisica) {
        case idOrigenConexionFisica_VEGETATIVA_SOLICITUD_DE_USUARIO:
          /*
           * Servicios para conexiones solicitadas por el Usuario (VEGETATIVA POR USUARIO)
           */
          List<Integer> serviciosExcluidosPorTipoTerreno;
          List<Integer> serviciosExcluidosPorTipoPavimento;
          String idDiametroT = tbFactibilidad.getIdCoaguaDiametroT();
          String idDiametroRedT = tbFactibilidad.getIdDiametroRedConaguaT();
          Parametro tipoDiametro = Parametro.getTipoDiametroCoagua(idDiametroT);
          Parametro tipoDiametroRed = Parametro.getTipoDiametroRedAgua(idDiametroRedT);
          Parametro tipoTerreno =
              Parametro.getTipoTerreno(tbFactibilidad.getIdCoaguaTipoTerrenoT());
          List<Parametro> listTipoPavimento = tbFactibilidadDatosTecnicosFacadeLocal
              .obtenerTipoPavimentoAgua(s, tbFactibilidad.getNumFactibilidad());
          diametroConexionAgua = new BigDecimal(tipoDiametro.getDescripcion());
          diametroConexionAguaRed = new BigDecimal(tipoDiametroRed.getDescripcion());
          serviciosExcluidosPorTipoTerreno =
              Parametro.getServiciosExcluidosPorTipoTerreno(tipoTerreno);
          serviciosExcluidosPorTipoPavimento =
              Parametro.getServiciosExcluidosPorTipoPavimento(listTipoPavimento);
          serviciosExcluidosAgua.addAll(serviciosExcluidosPorTipoTerreno);
          serviciosExcluidosAgua.addAll(serviciosExcluidosPorTipoPavimento);
          listaServiciosAgua = getServiciosParaFactibilidad(s, Parametro.IdTipoServicioT_AGUA,
              serviciosExcluidosAgua, diametroConexionAgua, diametroConexionAguaRed);
          TbServicio tbServicioRecuperoAgua1 = tbServicioFacadeLocal.find(s,
              Parametro.SERVICIO_RecuperoConsumoIndebidoAgua.getInt());
          listaServiciosAgua.add(tbServicioRecuperoAgua1);
          break;
        case idOrigenConexionFisica_VEGETATIVA_SERVICIO_DE_TERCEROS:
          // agregar el servicio de apertura de conexion de agua solo si es de TERCEROS
          listaServiciosAgua = new ArrayList<TbServicio>(1);
          TbServicio tbServicioRecuperoAgua2 = tbServicioFacadeLocal.find(s,
              Parametro.SERVICIO_RecuperoConsumoIndebidoAgua.getInt());
          listaServiciosAgua.add(tbServicioRecuperoAgua2);
          break;
        case idOrigenConexionFisica_VEGETATIVA_PROYECTO:
          validarOrigenParaConexionMasiva(tbSolicitudServicio, origenConexionFisica);
          listaServiciosAgua = new ArrayList<TbServicio>(1);
          agregarSeriviciosParaRecuperoDirecto(s, listaServiciosAgua, servSolic);
          tbServicio = tbServicioFacadeLocal.find(s,
              Parametro.SERVICIO_RecuperoConsumoIndebidoAgua.getInt());
          listaServiciosAgua.add(tbServicio);
          agregarSeriviciosCierresYReaperturas(s, listaServiciosAgua,
              Parametro.SERVICIO_CierreSimpleConexionDeAgua, Parametro.IdTipoServicioT_AGUA);// Cambio
          // 24/01/2022
          agregarSeriviciosCierresYReaperturas(s, listaServiciosAgua,
              Parametro.SERVICIO_CierreDrasticoConexionAgua, Parametro.IdTipoServicioT_AGUA);// Cambio
          // 24/01/2022
          agregarSeriviciosCierresYReaperturas(s, listaServiciosAgua,
              Parametro.SERVICIO_ReaperturaSimpleConexionAgua, Parametro.IdTipoServicioT_AGUA);// Cambio
          // 24/01/2022
          agregarSeriviciosCierresYReaperturas(s, listaServiciosAgua,
              Parametro.SERVICIO_ReaperturaDrasticaConexionAgua, Parametro.IdTipoServicioT_AGUA);// Cambio
          // 24/01/2022
          break;
        case idOrigenConexionFisica_ENDOGENA:
          validarOrigenParaConexionMasiva(tbSolicitudServicio, origenConexionFisica);
          listaServiciosAgua = new ArrayList<TbServicio>(1);
          agregarSeriviciosParaRecuperoDirecto(s, listaServiciosAgua, servSolic);
          tbServicio =
              tbServicioFacadeLocal.find(s, Parametro.SERVICIO_ConexionEndogenaAgua.getInt());
          TbPredio tbPredio =
              administrarPredioDAOLocal.buscarPredio_E(s, tbSolicitudServicio.getNumPredio());
          TbProyectoConexiones proyectoAgua;
          /*
           * SI ES ENDOGENA EL PRECIO DEL SERVICIO ES INDICADO POR LA GOI AL MOMENTO DE REGISTRAR EL
           * PROYECTO
           */
          if (tbPredio != null && (proyectoAgua = tbPredio.getTbProyectoConexionesAgua()) != null) {
            tbServicio.setPrecio(proyectoAgua.getCostoConexionAgua());
          }
          listaServiciosAgua.add(tbServicio);
          agregarSeriviciosAccesoriosFaltantes(s, listaServiciosAgua,
              Parametro.IdTipoServicioT_AGUA);
          tbServicio = tbServicioFacadeLocal.find(s,
              Parametro.SERVICIO_RecuperoConsumoIndebidoAgua.getInt());
          listaServiciosAgua.add(tbServicio);
          break;
        default:
          break;
      }
    }

    if (tbFactibilidad.getCodesaResultadoFactibilidad()) {
      origenConexionFisica =
          Parametro.getOrigenConexionFisica(tbFactibilidad.getIdOrigenConexionDesaT());
      TbServicio tbServicio;
      switch (origenConexionFisica) {
        case idOrigenConexionFisica_VEGETATIVA_SOLICITUD_DE_USUARIO:
          /*
           * Servicios para conexiones solicitadas por el Usuario (VEGETATIVA POR USUARIO)
           */
          List<Integer> serviciosExcluidosPorTipoTerreno;
          List<Integer> serviciosExcluidosPorTipoPavimento;
          String idDiametroT = tbFactibilidad.getIdCodesaDiametroT();
          String idDiametroRedT = tbFactibilidad.getIdDiametroRedCondesaT();
          Parametro tipoDiametro = Parametro.getTipoDiametroCodesa(idDiametroT);
          Parametro tipoDiametroRed = Parametro.getTipoDiametroRedDesague(idDiametroRedT);
          Parametro tipoTerreno =
              Parametro.getTipoTerreno(tbFactibilidad.getIdCodesaTipoTerrenoT());
          List<Parametro> listTipoPavimento = tbFactibilidadDatosTecnicosFacadeLocal
              .obtenerTipoPavimentoDesague(s, tbFactibilidad.getNumFactibilidad());
          diametroConexionDesa = new BigDecimal(tipoDiametro.getDescripcion());
          diametroConexionDesaRed = new BigDecimal(tipoDiametroRed.getDescripcion());
          serviciosExcluidosPorTipoTerreno =
              Parametro.getServiciosExcluidosPorTipoTerreno(tipoTerreno);
          serviciosExcluidosPorTipoPavimento =
              Parametro.getServiciosExcluidosPorTipoPavimento(listTipoPavimento);
          serviciosExcluidosDesa.addAll(serviciosExcluidosPorTipoTerreno);
          serviciosExcluidosDesa.addAll(serviciosExcluidosPorTipoPavimento);
          listaServiciosDesague = getServiciosParaFactibilidad(s, Parametro.IdTipoServicioT_DESAGUE,
              serviciosExcluidosDesa, diametroConexionDesa, diametroConexionDesaRed);
          break;
        case idOrigenConexionFisica_VEGETATIVA_SERVICIO_DE_TERCEROS:
          // agregar el servicio de apertura de conexion de desague solo si es de TERCEROS
          listaServiciosDesague = new ArrayList<TbServicio>(1);
          break;
        case idOrigenConexionFisica_VEGETATIVA_PROYECTO:
          validarOrigenParaConexionMasiva(tbSolicitudServicio, origenConexionFisica);
          listaServiciosDesague = new ArrayList<TbServicio>(1);
          agregarSeriviciosCierresYReaperturas(s, listaServiciosDesague,
              Parametro.SERVICIO_CierreConexionAlcantarillado, Parametro.IdTipoServicioT_DESAGUE);// Cambio
          // 24/01/2022
          agregarSeriviciosCierresYReaperturas(s, listaServiciosDesague,
              Parametro.SERVICIO_ReaperturaConexionAlcantarillado,
              Parametro.IdTipoServicioT_DESAGUE);// Cambio
          // 24/01/2022
          break;
        case idOrigenConexionFisica_ENDOGENA:
          validarOrigenParaConexionMasiva(tbSolicitudServicio, origenConexionFisica);
          listaServiciosDesague = new ArrayList<TbServicio>(1);
          tbServicio =
              tbServicioFacadeLocal.find(s, Parametro.SERVICIO_ConexionEndogenaDesague.getInt());
          TbPredio tbPredio =
              administrarPredioDAOLocal.buscarPredio_E(s, tbSolicitudServicio.getNumPredio());
          TbProyectoConexiones proyectoDesague;
          /*
           * SI ES ENDOGENA EL PRECIO DEL SERVICIO ES INDICADO POR LA GOI AL MOMENTO DE REGISTRAR EL
           * PROYECTO
           */
          if (tbPredio != null
              && (proyectoDesague = tbPredio.getTbProyectoConexionesDesague()) != null) {
            tbServicio.setPrecio(proyectoDesague.getCostoConexionDesague());
          }
          listaServiciosDesague.add(tbServicio);
          agregarSeriviciosAccesoriosFaltantes(s, listaServiciosDesague,
              Parametro.IdTipoServicioT_DESAGUE);
          break;
        default:
          break;
      }
    }

    to.setListaServiciosAgua(listaServiciosAgua);
    to.setListaServiciosDesague(listaServiciosDesague);

    return to;
  }

  private List<TbServicio> getServiciosParaFactibilidad(Session s, Parametro idTipoServicioT,
      List<Integer> listaIdServiciosExcluidos, BigDecimal diametroConexion,
      BigDecimal diametroConexionRed) {

    final int idClaseActividad = Parametro.IdClaseActividadServ_ACTIVIDAD.getInt();
    final String idTipoServicioT2 = Parametro.IdTipoServicioT_AGUA_Y_DESAGUE.getVal();

    CriteriaBuilder cb = s.getCriteriaBuilder();
    CriteriaQuery<TbServicio> cq = cb.createQuery(TbServicio.class);
    Root<TbServicio> root = cq.from(TbServicio.class);

    Predicate claseActividad = cb.equal(root.get("idClaseActividadT"), idClaseActividad);
    Predicate generaPpto = cb.isTrue(root.get("generaPpto"));
    Predicate tipoServicio1 = cb.equal(root.get("idTipoServicioT"), idTipoServicioT.getVal());
    Predicate diametrosIguales = cb.and(cb.equal(root.get("diametroConexion"), diametroConexion),
        cb.equal(root.get("diametroConexionRed"), diametroConexionRed));
    Predicate diametrosCero = cb.and(cb.equal(root.get("diametroConexion"), BigDecimal.ZERO),
        cb.equal(root.get("diametroConexionRed"), BigDecimal.ZERO));
    Predicate diametros = cb.or(diametrosIguales, diametrosCero);
    Predicate bloque1 = cb.and(tipoServicio1, diametros);
    Predicate bloque2 = cb.equal(root.get("idTipoServicioT"), idTipoServicioT2);

    Predicate tipoServicio = cb.or(bloque1, bloque2);

    Predicate where = cb.and(claseActividad, generaPpto, tipoServicio);

    // Excluir servicios si corresponde
    if (listaIdServiciosExcluidos != null && !listaIdServiciosExcluidos.isEmpty()) {
      where = cb.and(where, cb.not(root.get("numServicio").in(listaIdServiciosExcluidos)));
    }

    cq.select(root).where(where).orderBy(cb.asc(root.get("descripcion")));

    List<TbServicio> listaServicios = s.createQuery(cq).getResultList();

    return listaServicios != null ? listaServicios : Collections.emptyList();
  }

  private void validarOrigenParaConexionMasiva(TbSolicitudServicio tbSolicitudServicio,
      Parametro origenConexionFisica) {
    if (tbSolicitudServicio.getNumPredio() == null) {
      throw new ExceptionComercial("PARA QUE LA CONEXI&Oacute;N SEA "
          + origenConexionFisica.getVal() + "-" + origenConexionFisica.getDescripcion()
          + " LA SOLICITUD DEBE PROVENIR POR CONEXI&Oacute;N MASIVA");
    }
  }

  private void agregarSeriviciosAccesoriosFaltantes(Session s, List<TbServicio> listaServicios,
      Parametro tipoServicioT) {
    List<TbServicio> accesoriosFaltantes =
        tbServicioFacadeLocal.buscarActividadesPorServicioYTipoServicio(s,
            Parametro.SERVICIO_AccesoriosConexionesMasivas.getInt(), tipoServicioT.getVal());
    if (accesoriosFaltantes != null && !accesoriosFaltantes.isEmpty()) {
      listaServicios.addAll(accesoriosFaltantes);
    }
  }

  private void agregarSeriviciosParaRecuperoDirecto(Session s, List<TbServicio> listaServicios,
      List<TbSolicitudServiciosSolicitados> servSolicitados) {
    TbServicio tbServicio =
        servSolicitados.get(0).getTbServicio();/* Para solicitudes de recupero directo */

    if (tbServicio.getNumServicio() == Parametro.SERVICIO_RecuperoUsuariosNotificados.getInt()) {
      tbServicio = tbServicioFacadeLocal.find(s,
          Parametro.SERVICIO_ReaperturaCierreSimpleAguaNuevosClientes.getInt());
      listaServicios.add(tbServicio);
    }
  }

  private void agregarSeriviciosExtrasVegetativaDeUsuario(Session s,
      List<TbServicio> listaServicios, Parametro tipoServicioT) {
    TbServicio tbServicio;
    switch (tipoServicioT) {
      case IdTipoServicioT_AGUA:
        tbServicio =
            tbServicioFacadeLocal.find(s, Parametro.SERVICIO_AperturaDeServicioDeAgua.getInt());
        listaServicios.add(tbServicio);
        break;
      case IdTipoServicioT_DESAGUE:
        tbServicio = tbServicioFacadeLocal.find(s,
            Parametro.SERVICIO_AperturaDeNuevaConexionDeAlcantarillado.getInt());
        listaServicios.add(tbServicio);
        break;
    }
  }

  private void agregarSeriviciosCierresYReaperturas(Session s, List<TbServicio> listaServicios,
      Parametro idServicioPadreT, Parametro tipoServicioT) {
    List<TbServicio> lServicios = tbServicioFacadeLocal.buscarActividadesPorServicioYTipoServicio(s,
        idServicioPadreT.getInt(), tipoServicioT.getVal());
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
  public List<DetalleServConc> buscarDetalleServSol(Session s, Long numSolicitud)
      throws RuntimeException {
    List<DetalleServConc> lista;

    lista = s
        .createNativeQuery("select * from sp_rec_detalle_servicios(:numSolicitud)",
            DetalleServConc.class)
        .setParameter("numSolicitud", numSolicitud)
        .setResultTransformer(Transformers.aliasToBean(DetalleServConc.class)).list();

    return lista;
  }

  @Override
  public TbSolicitudServicio buscarSolicitud(Session s, Long numSolicitud) {
    TbSolicitudServicio tbSolicitudServicio;

    CriteriaBuilder cb = s.getCriteriaBuilder();
    CriteriaQuery<TbSolicitudServicio> cq = cb.createQuery(TbSolicitudServicio.class);
    Root<TbSolicitudServicio> root = cq.from(TbSolicitudServicio.class);

    cq.select(root).where(cb.equal(root.get("numSolicitud"), numSolicitud));

    tbSolicitudServicio = s.createQuery(cq).uniqueResultOptional().orElse(null);

    return tbSolicitudServicio;
  }

  @Override
  public Long buscarSolicitudConOficioRespuesta(Session s, Long numOficioRespuesta, int anio) {

    String sql = """
        SELECT o.numSolicitud
        FROM TbSolicitudServicio AS o
        WHERE o.tbOficioRpta.tbOficioRptaPK.oficioNumero = :numOficioRespuesta
        and o.tbOficioRpta.tbOficioRptaPK.oficioAnio = :anio
        and o.idEstadoAtencionT <> :idEstadoAtencionSolicitud""";

    Long uniqueResult = s.createQuery(sql, Long.class)
        .setParameter("numOficioRespuesta", numOficioRespuesta).setParameter("anio", anio)
        .setParameter("idEstadoAtencionSolicitud",
            Parametro.IdEstadoAtencionSolicitudT_ANULADO.getVal())
        .setMaxResults(1).uniqueResultOptional().orElse(null);

    return uniqueResult;
  }

  @Override
  public TbOficioRpta buscarOficioRpta(Session s, long numOficio, int anio)
      throws RuntimeException {
    CriteriaBuilder cb = s.getCriteriaBuilder();
    CriteriaQuery<TbOficioRpta> cq = cb.createQuery(TbOficioRpta.class);
    Root<TbOficioRpta> root = cq.from(TbOficioRpta.class);

    root.fetch("tbFactibilidad", jakarta.persistence.criteria.JoinType.LEFT);
    root.fetch("tbSolicitudServicio", jakarta.persistence.criteria.JoinType.LEFT);

    Predicate numOficioPred = cb.equal(root.get("tbOficioRptaPK").get("oficioNumero"), numOficio);
    Predicate anioPred = cb.equal(root.get("tbOficioRptaPK").get("oficioAnio"), anio);

    cq.select(root).where(cb.and(numOficioPred, anioPred));

    TypedQuery<TbOficioRpta> query = s.createQuery(cq);

    List<TbOficioRpta> resultados = query.getResultList();
    TbOficioRpta tbOficioRpta = resultados.isEmpty() ? null : resultados.get(0);

    return tbOficioRpta;
  }

  @Override
  public List<TbFactibilidadUu> buscarListaUnidadesUsoFactibilidad(Session s, int numFactibilidad)
      throws Exception {
    List<TbFactibilidadUu> lista = s.createQuery(
        "from TbFactibilidadUu as o  where o.tbFactibilidad.numFactibilidad = :numFactibilidad",
        TbFactibilidadUu.class).setParameter("numFactibilidad", numFactibilidad).list();
    return lista;
  }

  @Override
  public List<TbFactibilidadMat> buscarListaMaterialesFactibilidad(Session s, int numFactibilidad)
      throws Exception {
    List<TbFactibilidadMat> lista = s.createQuery(
        "from TbFactibilidadMat as o where o.tbFactibilidad.numFactibilidad = :numFactibilidad",
        TbFactibilidadMat.class).setParameter("numFactibilidad", numFactibilidad).list();
    return lista;
  }

  @Override
  public TbContratoSuministro buscarTbContratoSuministro(Session s, Integer idCorrNumContrato)
      throws Exception {

    CriteriaBuilder cb = s.getCriteriaBuilder();
    CriteriaQuery<TbContratoSuministro> cq = cb.createQuery(TbContratoSuministro.class);
    Root<TbContratoSuministro> root = cq.from(TbContratoSuministro.class);

    cq.select(root).where(cb.equal(root.get("idCorrNumContrato"), idCorrNumContrato));

    List<TbContratoSuministro> results = s.createQuery(cq).getResultList();
    TbContratoSuministro tbContratoSuministro = results.isEmpty() ? null : results.get(0);

    return tbContratoSuministro;
  }

  @Override
  public TbSolicitudServicio buscarTbSolicitudServicio(Session s, Long numSolicitud)
      throws Exception {

    CriteriaBuilder cb = s.getCriteriaBuilder();
    CriteriaQuery<TbSolicitudServicio> cq = cb.createQuery(TbSolicitudServicio.class);
    Root<TbSolicitudServicio> root = cq.from(TbSolicitudServicio.class);

    cq.select(root).where(cb.equal(root.get("numSolicitud"), numSolicitud));

    List<TbSolicitudServicio> results = s.createQuery(cq).getResultList();
    TbSolicitudServicio tbSolicitudServicio = results.isEmpty() ? null : results.get(0);

    return tbSolicitudServicio;
  }

  @Override
  public List<TbSolicitudDatosComplementarios> buscarTbSolicitudDatosComplementarioses(Session s,
      Long numSolicitud) throws Exception {

    CriteriaBuilder cb = s.getCriteriaBuilder();
    CriteriaQuery<TbSolicitudDatosComplementarios> cq =
        cb.createQuery(TbSolicitudDatosComplementarios.class);
    Root<TbSolicitudDatosComplementarios> root = cq.from(TbSolicitudDatosComplementarios.class);

    cq.select(root).where(
        cb.equal(root.get("tbSolicitudDatosComplementariosPK").get("numSolicitud"), numSolicitud));

    List<TbSolicitudDatosComplementarios> tbSolicitudDatosComplementarioses =
        s.createQuery(cq).getResultList();

    return tbSolicitudDatosComplementarioses;
  }

  @Override
  public List<TbSolicitudServiciosSolicitados> buscarTbSolicitudServiciosSolicitadoses(Session s,
      Long numSolicitud) throws Exception {

    CriteriaBuilder cb = s.getCriteriaBuilder();
    CriteriaQuery<TbSolicitudServiciosSolicitados> cq =
        cb.createQuery(TbSolicitudServiciosSolicitados.class);
    Root<TbSolicitudServiciosSolicitados> root = cq.from(TbSolicitudServiciosSolicitados.class);

    cq.select(root).where(
        cb.equal(root.get("tbSolicitudServiciosSolicitadosPK").get("numSolicitud"), numSolicitud));

    List<TbSolicitudServiciosSolicitados> tbSolicitudServiciosSolicitadoses =
        s.createQuery(cq).getResultList();

    return tbSolicitudServiciosSolicitadoses;
  }

  @Override
  public List<TbSolicitudServicioTipoUso> buscarTbSolicitudTiposUso(Session s, Long numSolicitud)
      throws Exception {

    CriteriaBuilder cb = s.getCriteriaBuilder();
    CriteriaQuery<TbSolicitudServicioTipoUso> cq = cb.createQuery(TbSolicitudServicioTipoUso.class);
    Root<TbSolicitudServicioTipoUso> root = cq.from(TbSolicitudServicioTipoUso.class);
    TbSolicitudServicio tbSolicitudServicio = new TbSolicitudServicio(numSolicitud);
    Predicate pred = cb.equal(root.get("tbSolicitudServicio"), tbSolicitudServicio);
    cq.select(root).where(pred);
    List<TbSolicitudServicioTipoUso> tbSolicitudServiciosTipoUso =
        s.createQuery(cq).getResultList();

    return tbSolicitudServiciosTipoUso;
  }

  @Override
  public TbZona buscarTbZona(Session s, Integer numZona) throws Exception {

    CriteriaBuilder cb = s.getCriteriaBuilder();
    CriteriaQuery<TbZona> cq = cb.createQuery(TbZona.class);
    Root<TbZona> root = cq.from(TbZona.class);

    cq.select(root).where(cb.equal(root.get("numZona"), numZona));

    List<TbZona> results = s.createQuery(cq).getResultList();
    TbZona tbZona = results.isEmpty() ? null : results.get(0);

    return tbZona;
  }

  @Override
  public TbVia buscarTbVia(Session s, Integer numVia) throws Exception {

    CriteriaBuilder cb = s.getCriteriaBuilder();
    CriteriaQuery<TbVia> cq = cb.createQuery(TbVia.class);
    Root<TbVia> root = cq.from(TbVia.class);

    cq.select(root).where(cb.equal(root.get("numVia"), numVia));

    List<TbVia> results = s.createQuery(cq).getResultList();
    TbVia tbVia = results.isEmpty() ? null : results.get(0);

    return tbVia;
  }

  @Override
  public TbOficioRpta buscarTbOficioRpta(Session s, Long oficioNumero, Integer oficioAnio)
      throws Exception {

    CriteriaBuilder cb = s.getCriteriaBuilder();
    CriteriaQuery<TbOficioRpta> cq = cb.createQuery(TbOficioRpta.class);
    Root<TbOficioRpta> root = cq.from(TbOficioRpta.class);

    Predicate p1 = cb.equal(root.get("tbOficioRptaPK").get("oficioNumero"), oficioNumero);
    Predicate p2 = cb.equal(root.get("tbOficioRptaPK").get("oficioAnio"), oficioAnio);
    Predicate p3 = cb.equal(root.get("flagAnulado"), false);

    cq.select(root).where(cb.and(p1, p2, p3));

    List<TbOficioRpta> results = s.createQuery(cq).getResultList();
    TbOficioRpta tbOficioRpta = results.isEmpty() ? null : results.get(0);

    return tbOficioRpta;
  }

  @Override
  public TbOficioRpta buscarTbOficioRptaJoinSolicitud(Session s, Long oficioNumero, int anio,
      Long idCorrZonal) throws Exception {

    CriteriaBuilder cb = s.getCriteriaBuilder();
    CriteriaQuery<TbOficioRpta> cq = cb.createQuery(TbOficioRpta.class);
    Root<TbOficioRpta> root = cq.from(TbOficioRpta.class);

    // Fetch join para tbSolicitudServicio
    root.fetch("tbSolicitudServicio", jakarta.persistence.criteria.JoinType.LEFT);

    // Predicados
    Predicate p1 = cb.equal(root.get("oficioNumLocal"), oficioNumero);
    Predicate p2 = cb.equal(root.get("tbOficioRptaPK").get("oficioAnio"), anio);
    Predicate p3 = cb.equal(root.get("idCorrZonal"), idCorrZonal);

    cq.select(root).where(cb.and(p1, p2, p3));

    List<TbOficioRpta> results = s.createQuery(cq).getResultList();
    TbOficioRpta tbOficioRpta = results.isEmpty() ? null : results.get(0);

    return tbOficioRpta;
  }

  @Override
  public TbOficioRpta buscarTbOficioRpta(Session s, Long oficioNumero, int anio, Long idCorrZonal)
      throws Exception {

    CriteriaBuilder cb = s.getCriteriaBuilder();
    CriteriaQuery<TbOficioRpta> cq = cb.createQuery(TbOficioRpta.class);
    Root<TbOficioRpta> root = cq.from(TbOficioRpta.class);

    Predicate p1 = cb.equal(root.get("oficioNumLocal"), oficioNumero);
    Predicate p2 = cb.equal(root.get("tbOficioRptaPK").get("oficioAnio"), anio);
    Predicate p3 = cb.equal(root.get("idCorrZonal"), idCorrZonal);

    cq.select(root).where(cb.and(p1, p2, p3));

    List<TbOficioRpta> results = s.createQuery(cq).getResultList();
    TbOficioRpta tbOficioRpta = results.isEmpty() ? null : results.get(0);

    return tbOficioRpta;
  }

  @Override
  public List<TbOficioRptaDetalleServicios> buscarTbOficioRptaDetalleServicios(Session s,
      Long oficioNumero, int anio) throws Exception {

    CriteriaBuilder cb = s.getCriteriaBuilder();
    CriteriaQuery<TbOficioRptaDetalleServicios> cq =
        cb.createQuery(TbOficioRptaDetalleServicios.class);
    Root<TbOficioRptaDetalleServicios> root = cq.from(TbOficioRptaDetalleServicios.class);

    // Fetch join para tbServicio
    root.fetch("tbServicio", jakarta.persistence.criteria.JoinType.LEFT);

    // Join para tbOficioRpta
    Join<?, ?> joinOficioRpta = root.join("tbOficioRpta");

    // Predicados sobre la clave primaria embebida de TbOficioRpta
    Predicate p1 = cb.equal(joinOficioRpta.get("tbOficioRptaPK").get("oficioNumero"), oficioNumero);
    Predicate p2 = cb.equal(joinOficioRpta.get("tbOficioRptaPK").get("oficioAnio"), anio);

    cq.select(root).where(cb.and(p1, p2));

    List<TbOficioRptaDetalleServicios> listTbOficioRptaDetalleServicios =
        s.createQuery(cq).getResultList();

    return listTbOficioRptaDetalleServicios;
  }

  @Override
  public TbReciboColateral buscarReciboColateral(Session s, Long numSolicitud) throws Exception {
    List<TbReciboColateral> lista = null;
    TbReciboColateral colateral = null;
    
    String hql = """
      from TbReciboColateral o 
      where o.tbSolicitudServicio.numSolicitud = :numSolicitud""";
    
    lista = s.createQuery(hql, TbReciboColateral.class)
        .setParameter("numSolicitud", numSolicitud)
        .list();// puede ver mas de un recibo

    if (lista != null && !lista.isEmpty()) {
      colateral = lista.get(0);
    }
    return colateral;
  }

  @Override
  public List<TbSolicitudDatosComplementarios> buscarSolicitudesPorFecha(
          Session s,
          Date fechaInicio,
          Date fechaFin
  ) throws RuntimeException {

    Fecha fi = new Fecha(fechaInicio);
    Fecha ff = new Fecha(fechaFin);
    ff.getCalendar().add(Calendar.DATE, 1);
    ff.getCalendar().add(Calendar.MILLISECOND, -1);

    CriteriaBuilder cb = s.getCriteriaBuilder();
    CriteriaQuery<TbSolicitudDatosComplementarios> cq = cb.createQuery(TbSolicitudDatosComplementarios.class);
    Root<TbSolicitudDatosComplementarios> root = cq.from(TbSolicitudDatosComplementarios.class);
    Join<TbSolicitudDatosComplementarios, TbSolicitudServicio> sol =
            root.join("tbSolicitudServicio", jakarta.persistence.criteria.JoinType.LEFT);
    Predicate tipoComp = cb.equal(root.get("tbSolicitudDatosComplementariosPK").get("idTipoComplementoSolicitudT"),
            Parametro.IdTipoComplementoSolicitudT_SOLICITANTE.getVal());
    Predicate fechaBetween = cb.between(sol.get("fecha"), new Timestamp(fi.getTime()), new Timestamp(ff.getTime()));
    cq.select(root).where(cb.and(tipoComp, fechaBetween));
    List<TbSolicitudDatosComplementarios> list = s.createQuery(cq).getResultList();
    return list;
  }

  @Override
  public TO_RecursoApelacion buscarRecursoApelacionPorReclamoParaRegistrarResolucionSunass(
      Session s, Long numReclamo) throws Exception {
    TO_RecursoApelacion objRecursoApelacion = null;
    TbReclamo tbReclamo;
    TbRecursoApelacion tbRecursoApelacion = null;
    TbRecursoApelacionResolucionSunass tbRecursoApelacionResolucionSunass = null;

    try {
      // Criteria API para obtener TbReclamo
      CriteriaBuilder cb = s.getCriteriaBuilder();
      CriteriaQuery<TbReclamo> cq = cb.createQuery(TbReclamo.class);
      Root<TbReclamo> root = cq.from(TbReclamo.class);
      cq.select(root).where(cb.equal(root.get("idCorrReclamo"), numReclamo));
      tbReclamo = s.createQuery(cq).uniqueResult();

      if (tbReclamo == null) {
        throw new ExceptionComercial("RECLAMO N° " + numReclamo + " NO EXISTE.");
      }
      if (Boolean.TRUE.equals(tbReclamo.getFlagReclamoFinalizado())) {
        throw new ExceptionComercial(tbReclamo.getObservacionFin());
      }
      tbRecursoApelacion = tbReclamo.getTbRecursoApelacion();
      if (tbRecursoApelacion == null) {
        throw new ExceptionComercial(
            "RECLAMO N° " + numReclamo + " NO PRESENTA RECURSO DE APELACIÓN.");
      }
      tbRecursoApelacionResolucionSunass =
          tbRecursoApelacion.getTbRecursoApelacionResolucionSunass();
      if (tbRecursoApelacionResolucionSunass != null) {
        throw new ExceptionComercial(
            "RECLAMO N° " + numReclamo + " YA CUENTA CON RESOLUCIÓN DE SUNASS N° "
                + tbRecursoApelacionResolucionSunass.getRsNumero() + "-"
                + tbRecursoApelacionResolucionSunass.getRsAnio() + ".");
      }
      if (tbRecursoApelacion.getIdUsuarioEnvioExpedienteSunass() == null) {
        throw new ExceptionComercial("RECLAMO N° " + numReclamo + " TIENE APELACIÓN N° "
            + tbRecursoApelacion.getIdCorrRecursoApelacion()
            + " PERO NO HA SIDO REGISTRADO EL ENVIO A SUNASS.");
      }

      // Consulta nativa al procedimiento almacenado
      NativeQuery<?> query = s.createNativeQuery(
          "select * from sp_mac_buscarrecursoapelacionporreclamo(:idCorrReclamo)",
          TO_RecursoApelacion.class);
      query.setParameter("idCorrReclamo", tbReclamo.getIdCorrReclamo());
      objRecursoApelacion = (TO_RecursoApelacion) query.getSingleResult();

      objRecursoApelacion.setFechaHoraInicioAtencion(Fecha
          .cambiarFormatoInmediato(Calendar.getInstance().getTime(), Fecha.DATE_FORMAT_NOW_MSEC));
    } catch (Exception e) {
      throw e;
    }
    return objRecursoApelacion;
  }

  @Override
  public Long getReclamoByRecursoApelacion(Session s, Long id_corr_reclamo_resolucion) {
    Long uniqueResult = s
        .createNativeQuery("select * from f_getidcorrreclamo(:id_corr_reclamo_resolucion)",
            Long.class)
        .setParameter("id_corr_reclamo_resolucion", id_corr_reclamo_resolucion).setMaxResults(1)
        .uniqueResultOptional().orElse(null);
    return uniqueResult;
  }

  @Override
  public Long getNumServicioByNumSolicitud(Session s, Long numSolicitud) {
    Long uniqueResult = s
        .createNativeQuery("select * from f_get_numservicio_by_numsolicitud(:numSolicitud)",
            Long.class)
        .setParameter("numSolicitud", numSolicitud).setMaxResults(1).uniqueResultOptional()
        .orElse(null);
    return uniqueResult;
  }

  @Override
  public Long getIdCorrRecursoApelacion(Session s, long recursoApelacion) throws RuntimeException {

    String sql = """
        select * from f_getidcorrrecursoapelacion(:recursoApelacion)
        """;

    Long uniqueResult =
        s.createNativeQuery(sql, Long.class).setParameter("recursoApelacion", recursoApelacion)
            .setMaxResults(1).uniqueResultOptional().orElse(null);

    return uniqueResult;
  }

  /**@Override
  public List<TbSolicitudDatosComplementarios> buscarSolicitudesPorDocumento(Session s,
      String idTipoDoc, String doc) throws RuntimeException {
    CriteriaBuilder cb = s.getCriteriaBuilder();
    CriteriaQuery<TbSolicitudDatosComplementarios> cq =
        cb.createQuery(TbSolicitudDatosComplementarios.class);
    Root<TbSolicitudDatosComplementarios> root = cq.from(TbSolicitudDatosComplementarios.class);
    root.fetch("tbSolicitudServicio", jakarta.persistence.criteria.JoinType.LEFT);
    Join<?, ?> sol = root.join("tbSolicitudServicio");
    Predicate tipoComp =
        cb.equal(root.get("tbSolicitudDatosComplementariosPK").get("idTipoComplementoSolicitudT"),
            Parametro.IdTipoComplementoSolicitudT_SOLICITANTE.getVal());
    Predicate tipoDoc = cb.equal(root.get("idTipoDocumentoT"), idTipoDoc);
    Predicate codigo = cb.equal(root.get("codigoCliente"), doc);
    cq.select(root).where(cb.and(tipoComp, tipoDoc, codigo));
    List<TbSolicitudDatosComplementarios> list = s.createQuery(cq).getResultList();
    return list;
  }*/

  @Override
  public List<TbSolicitudDatosComplementarios> buscarSolicitudesPorDocumento(
          Session s,
          String idTipoDoc,
          String doc
  ) throws RuntimeException {

    CriteriaBuilder cb = s.getCriteriaBuilder();
    CriteriaQuery<TbSolicitudDatosComplementarios> cq = cb.createQuery(TbSolicitudDatosComplementarios.class);
    Root<TbSolicitudDatosComplementarios> root = cq.from(TbSolicitudDatosComplementarios.class);
    root.fetch("tbSolicitudServicio", jakarta.persistence.criteria.JoinType.LEFT);

    Predicate tipoComp = cb.equal(root.get("tbSolicitudDatosComplementariosPK").get("idTipoComplementoSolicitudT"),
            Parametro.IdTipoComplementoSolicitudT_SOLICITANTE.getVal());

    Predicate tipoDoc = cb.equal(root.get("idTipoDocumentoT"), idTipoDoc);
    Predicate codigo = cb.equal(root.get("codigoCliente"), doc);
    cq.select(root).where(cb.and(tipoComp, tipoDoc, codigo));
    List<TbSolicitudDatosComplementarios> list = s.createQuery(cq).getResultList();
    return list;
  }

  @Override
  public List<TO_EstadoArticulo> listAllEstadoArticulo(Session s) throws RuntimeException {
    List<TO_EstadoArticulo> lista = null;

    String sql = """
        select * from f_copy_getdescobjetos_desccampo(:id_tipo_estado_articulo_sunass_t)""";

    NativeQuery<TO_EstadoArticulo> q = s.createNativeQuery(sql, TO_EstadoArticulo.class);
    q.setParameter("id_tipo_estado_articulo_sunass_t", "id_tipo_estado_articulo_sunass_t");
    q.setResultTransformer(Transformers.aliasToBean(TO_EstadoArticulo.class));
    lista = q.list();
    return lista;
  }

  @Override
  public List<TbSolicitudDatosComplementarios> buscarSolicitudesPorNombreSolicitante(Session s,
      String nombreSolicitante) throws RuntimeException {
    CriteriaBuilder cb = s.getCriteriaBuilder();
    CriteriaQuery<TbSolicitudDatosComplementarios> cq =
        cb.createQuery(TbSolicitudDatosComplementarios.class);
    Root<TbSolicitudDatosComplementarios> root = cq.from(TbSolicitudDatosComplementarios.class);
    Predicate tipoComp =
        cb.equal(root.get("tbSolicitudDatosComplementariosPK").get("idTipoComplementoSolicitudT"),
            Parametro.IdTipoComplementoSolicitudT_SOLICITANTE.getVal());
    String pattern = "%" + nombreSolicitante.toLowerCase() + "%";
    List<Predicate> likePredicates = new ArrayList<>();
    likePredicates.add(cb.like(cb.lower(root.get("apellidoPaterno")), pattern));
    likePredicates.add(cb.like(cb.lower(root.get("apellidoMaterno")), pattern));
    likePredicates.add(cb.like(cb.lower(root.get("nombre")), pattern));
    Predicate nombrePredicate = cb.or(likePredicates.toArray(new Predicate[0]));
    cq.select(root).where(cb.and(tipoComp, nombrePredicate));
    return s.createQuery(cq).getResultList();
  }

  @Override
  public List<TbSolicitudDatosComplementarios> buscarSolicitudes(Session s, String idTipoDoc,
      String doc, Date fechaInicio, Date fechaFin) throws RuntimeException {
    Fecha fi = new Fecha(fechaInicio);
    Fecha ff = new Fecha(fechaFin);
    fi.getCalendar().add(java.util.Calendar.DATE, -1);
    ff.getCalendar().add(java.util.Calendar.DATE, 1);
    CriteriaBuilder cb = s.getCriteriaBuilder();
    CriteriaQuery<TbSolicitudDatosComplementarios> cq =
        cb.createQuery(TbSolicitudDatosComplementarios.class);

    Root<TbSolicitudDatosComplementarios> root = cq.from(TbSolicitudDatosComplementarios.class);
    root.fetch("tbSolicitudServicio", jakarta.persistence.criteria.JoinType.LEFT);
    Join<?, ?> sol = root.join("tbSolicitudServicio");

    Predicate tipoComp =
        cb.equal(root.get("tbSolicitudDatosComplementariosPK").get("idTipoComplementoSolicitudT"),
            Parametro.IdTipoComplementoSolicitudT_SOLICITANTE.getVal());

    Predicate tipoDoc = cb.equal(root.get("idTipoDocumentoT"), idTipoDoc);
    Predicate codigo = cb.equal(root.get("codigoCliente"), doc);
    Predicate fechaBetween = cb.between(sol.get("fecha"), fi.getDate(), ff.getDate());
    cq.select(root).where(cb.and(tipoComp, tipoDoc, codigo, fechaBetween));
    return s.createQuery(cq).getResultList();
  }

  @Override
  public List<mac_TableBeanBinding_Recibos_x_Suministro> buscarListaRecibos_x_Suministro(Session s,
      Long num_inscripcion, Date fecha1, Date fecha2) throws RuntimeException {
    return s
        .createNamedQuery("mac_TableBeanBinding_Recibos_x_Suministro.getRecibosSumin", mac_TableBeanBinding_Recibos_x_Suministro.class)
        .setParameter("num_inscripcion", num_inscripcion)
        .setParameter("fecha1", fecha1)
        .setParameter("fecha2", fecha2)
        .list();
  }

  @Override
  public TbReciboFacturacion buscarReciboFacturacion(Session s, Long id_corr_recfac)
      throws RuntimeException {
    TbReciboFacturacion reciboFacturacion = null;

    String hql = """
        select new comercial.entity.TbReciboFacturacion(
          t1.idCorrRecfac,
          t1.reccolSerie,
          t1.reccolCodigo,
          t1.reccolVerificacion,
          t1.idEstadoReciboT,
          t1.fechaEmision,
          t1.fechaVencimiento,
          t1.montoPendiente,
          t1.montoPendienteNoImponible,
          t1.igvCalculado,
          t1.igvUtilizado,
          t1.totalPendiente,
          t1.redondeo,
          t1.mensajeBasico,
          t1.mensajeAviso,
          t1.mensajeEspecial,
          t1.mensajeDirigido,
          t1.idTipoDocumentoT,
          t1.idCliente,
          t1.nombreCompletoCliente,
          t1.flagAfectadoNota,
          t1.flagEnConvenio,
          t1.anioFacturacion,
          t1.mesFacturacion,
          t1.idUsuarioFacturacion,
          t1.volumenAgua,
          t1.volumenDesague,
          t1.idProvincia,
          t1.idDistrito,
          t1.direccionCompleta,
          t1.flagJudicial,
          t1.flagSaneado) 
        from TbReciboFacturacion t1
        where t1.idCorrRecfac = :id_corr_recfac
        ORDER BY t1.idCorrRecfac DESC
        LIMIT 100""";

    List<TbReciboFacturacion> lista = s.createQuery(hql, TbReciboFacturacion.class)
        .setParameter("id_corr_recfac", id_corr_recfac).list();

    if (lista != null) {
      reciboFacturacion = lista.get(0);
    }
    return reciboFacturacion;
  }

  @Override
  public List<TbReciboFacturacionCargos> buscarDetalleReciboFacturacion(Session s,
      Long id_corr_recfac) throws RuntimeException {
    List<TbReciboFacturacionCargos> lista = null;

    String hql = """
        from TbReciboFacturacionCargos as o
        where o.tbReciboFacturacion.idCorrRecfac = :id_corr_recfac
        order by o.codigoCargo""";

    lista = s.createNativeQuery(hql, TbReciboFacturacionCargos.class)
        .setParameter("id_corr_recfac", id_corr_recfac)
        .list();

    return lista;
  }

  @Override
  public List<mac_TableBeanBinding_Detalle_Recibos_x_Suministro> buscarDetalleReciboFacturacion_Pojo(
      Session s, Long id_corr_recfac) throws RuntimeException {
    List<mac_TableBeanBinding_Detalle_Recibos_x_Suministro> lista = s
        .createNamedQuery(
            "mac_TableBeanBinding_Detalle_Recibos_x_Suministro.getDetalleRecibosSumin",
            mac_TableBeanBinding_Detalle_Recibos_x_Suministro.class)
        .setParameter("id_corr_recfac", id_corr_recfac).list();
    return lista;
  }

  @Override
  public List<mac_TableBeanBinding_Detalle_Recibos_x_Suministro> buscarDetalleNota_Pojo(Session s,
      Long id_corrTbNota) throws RuntimeException {
    List<mac_TableBeanBinding_Detalle_Recibos_x_Suministro> lista = null;
    lista = s
        .createNamedQuery("mac_TableBeanBinding_Detalle_Recibos_x_Suministro.getDetalleNotaSumin",
            mac_TableBeanBinding_Detalle_Recibos_x_Suministro.class)
        .setParameter("id_corrTbNota", id_corrTbNota).list();
    return lista;
  }
  
  @Override
  public List<mac_TableBeanBinding_buscarSuministro_Avanzada> buscarSuministro_Avanzada(Session s,
      String nombre, String via, String zona, String direccion, int idProvincia, int idDistrito)
      throws RuntimeException {
    return s
        .createNamedQuery(
            "mac_TableBeanBinding_buscarSuministro_Avanzada.getSuministrosEncontrados",
            mac_TableBeanBinding_buscarSuministro_Avanzada.class)
        .setParameter("nombre", nombre)
        .setParameter("via", via)
        .setParameter("zona", zona)
        .setParameter("direccion", direccion)
        .setParameter("idProvincia", idProvincia)
        .setParameter("idDistrito", idDistrito)
        .list();
  }

  @Override
  public List<mac_TableBeanBinding_buscarSuministro_Avanzada> buscarSuministro_Tipo_Documento(
      Session s, String tipoDocumento, String numeroDocumento) throws RuntimeException {
    return s
        .createNamedQuery(
            "mac_TableBeanBinding_buscarSuministro_Avanzada.getSuministroTipoDocumento",
            mac_TableBeanBinding_buscarSuministro_Avanzada.class)
        .setParameter("tipoDocumento", tipoDocumento)
        .setParameter("numeroDocumento", numeroDocumento)
        .list();
  }

  @Override
  public List<mac_TableBeanBinding_Documento> buscarDocumentosApelacion(Session s, int tipoBusqueda,
      String nombre, String tipoDocumento, String numeroDocumento, Date fechaMenor, Date fechaMayor,
      Integer limite, Boolean anulados) throws RuntimeException {
    return s
        .createNamedQuery("mac_TableBeanBinding_Documento.getDocumentosApelacion",
            mac_TableBeanBinding_Documento.class)
        .setParameter("tipoBusqueda", tipoBusqueda)
        .setParameter("nombre", nombre)
        .setParameter("tipoDocumento", tipoDocumento)
        .setParameter("numeroDocumento", numeroDocumento)
        .setParameter("fechaMenor", fechaMenor)
        .setParameter("fechaMayor", fechaMayor)
        .setParameter("limite", limite)
        .setParameter("anulados", anulados)
        .list();
  }

  @Override
  public List<mac_TableBeanBinding_Documento> buscarDocumentosAplicacion(Session s,
      int tipoBusqueda, String nombre, String tipoDocumento, String numeroDocumento,
      Date fechaMenor, Date fechaMayor, Integer limite, Boolean anulados) throws RuntimeException {
    return s
        .createNamedQuery("mac_TableBeanBinding_Documento.getDocumentosAplicacion",
            mac_TableBeanBinding_Documento.class)
        .setParameter("tipoBusqueda", tipoBusqueda)
        .setParameter("nombre", nombre)
        .setParameter("tipoDocumento", tipoDocumento)
        .setParameter("numeroDocumento", numeroDocumento)
        .setParameter("fechaMenor", fechaMenor)
        .setParameter("fechaMayor", fechaMayor)
        .setParameter("limite", limite)
        .setParameter("anulados", anulados)
        .list();
  }

  @Override
  public List<mac_TableBeanBinding_Documento> buscarDocumentosReconsideracion(Session s,
      int tipoBusqueda, String nombre, String tipoDocumento, String numeroDocumento,
      Date fechaMenor, Date fechaMayor, Integer limite, Boolean anulados) throws RuntimeException {
    return s
        .createNamedQuery("mac_TableBeanBinding_Documento.getDocumentosReconsideracion",
            mac_TableBeanBinding_Documento.class)
        .setParameter("tipoBusqueda", tipoBusqueda)
        .setParameter("nombre", nombre)
        .setParameter("tipoDocumento", tipoDocumento)
        .setParameter("numeroDocumento", numeroDocumento)
        .setParameter("fechaMenor", fechaMenor)
        .setParameter("fechaMayor", fechaMayor)
        .setParameter("limite", limite)
        .setParameter("anulados", anulados)
        .list();
  }

  @Override
  public List<mac_TableBeanBinding_Documento> buscarDocumentosReclamo(Session s, int tipoBusqueda,
      String nombre, String tipoDocumento, String numeroDocumento, Date fechaMenor, Date fechaMayor,
      Integer limite, Boolean anulados) throws RuntimeException {
    return s
        .createNamedQuery("mac_TableBeanBinding_Documento.getDocumentosReclamo",
            mac_TableBeanBinding_Documento.class)
        .setParameter("tipoBusqueda", tipoBusqueda)
        .setParameter("nombre", nombre)
        .setParameter("tipoDocumento", tipoDocumento)
        .setParameter("numeroDocumento", numeroDocumento)
        .setParameter("fechaMenor", fechaMenor)
        .setParameter("fechaMayor", fechaMayor)
        .setParameter("limite", limite)
        .setParameter("anulados", anulados)
        .list();
  }

  @Override
  public List<mac_TableBeanBinding_Documento> buscarDocumentosProblema(Session s, int tipoBusqueda,
      String nombre, String tipoDocumento, String numeroDocumento, Date fechaMenor, Date fechaMayor,
      Integer limite, Boolean anulados) throws RuntimeException {
    return s
        .createNamedQuery("mac_TableBeanBinding_Documento.getDocumentosProblema",
            mac_TableBeanBinding_Documento.class)
        .setParameter("tipoBusqueda", tipoBusqueda)
        .setParameter("nombre", nombre)
        .setParameter("tipoDocumento", tipoDocumento)
        .setParameter("numeroDocumento", numeroDocumento)
        .setParameter("fechaMenor", fechaMenor)
        .setParameter("fechaMayor", fechaMayor)
        .setParameter("limite", limite)
        .setParameter("anulados", anulados)
        .list();
  }

  @Override
  public List<mac_TableBeanBinding_Documento> buscarDocumentosSolicitud(Session s, int tipoBusqueda,
      String nombre, String tipoDocumento, String numeroDocumento, Date fechaMenor, Date fechaMayor,
      Integer limite, Boolean anulados) throws RuntimeException {
    return s
        .createNamedQuery("mac_TableBeanBinding_Documento.getDocumentosSolicitud",
            mac_TableBeanBinding_Documento.class)
        .setParameter("tipoBusqueda", tipoBusqueda)
        .setParameter("nombre", nombre)
        .setParameter("tipoDocumento", tipoDocumento)
        .setParameter("numeroDocumento", numeroDocumento)
        .setParameter("fechaMenor", fechaMenor)
        .setParameter("fechaMayor", fechaMayor)
        .setParameter("limite", limite)
        .setParameter("anulados", anulados)
        .list();
  }

  @Override
  public List<mac_TableBeanBinding_Documento> buscarDocumentosNegociacion(Session s,
      int tipoBusqueda, String nombre, String tipoDocumento, String numeroDocumento,
      Date fechaMenor, Date fechaMayor, Integer limite, Boolean anulados) {
    return s
        .createNamedQuery("mac_TableBeanBinding_Documento.getDocumentosNegociacion",
            mac_TableBeanBinding_Documento.class)
        .setParameter("tipoBusqueda", tipoBusqueda)
        .setParameter("nombre", nombre)
        .setParameter("tipoDocumento", tipoDocumento)
        .setParameter("numeroDocumento", numeroDocumento)
        .setParameter("fechaMenor", fechaMenor)
        .setParameter("fechaMayor", fechaMayor)
        .setParameter("limite", limite)
        .setParameter("anulados", anulados)
        .list();
  }

  @Override
  public TbContratoSuministroPendiente buscarContratoPendiente(Session s, Integer numContrato)
      throws RuntimeException {
    TbContratoSuministroPendiente tbContratoSuministroPendiente = null;

    String hql = """
        from TbContratoSuministroPendiente as o
        where o.idCorrNumContratoPendiente = :numContrato
        """;

    tbContratoSuministroPendiente = s.createQuery(hql, TbContratoSuministroPendiente.class)
        .setParameter("numContrato", numContrato).uniqueResultOptional().orElse(null);

    return tbContratoSuministroPendiente;
  }

  @Override
  public TbOficioRptaPK buscarOficioRpta(Session s, Integer idCorrNumContratoPendiente)
      throws RuntimeException {
    TbOficioRptaPK oficioRptaPK = null;

    String hql = """
        from TbOficioRpta as o
        where o.idCorrNumContratoPendiente = :idCorrNumContratoPendiente
        and o.flagAnulado = false""";

    oficioRptaPK = s.createNativeQuery(hql, TbOficioRptaPK.class)
        .setParameter("idCorrNumContratoPendiente", idCorrNumContratoPendiente)
        .uniqueResultOptional().orElse(null);

    return oficioRptaPK;
  }

  @Override
  public TbContratoSuministroPendiente buscarContratoPendienteNumeroSolicitud(Session s,
      Long numSolicitud) throws RuntimeException {
    TbContratoSuministroPendiente tbContratoSuministroPendiente = null;

    String hql = """
              from TbContratoSuministroPendiente as o
              where o.numSolicitud = :numSolicitud
        """;

    tbContratoSuministroPendiente = s.createNativeQuery(hql, TbContratoSuministroPendiente.class)
        .setParameter("numSolicitud", numSolicitud).uniqueResultOptional().orElse(null);
    return tbContratoSuministroPendiente;
  }

  @Override
  public List<TO_Consulta_Contrato> buscarContratoPendienteDniSolicitante(Session s,
      int tipoBusqueda, String idTipoDocumentoT, String numDocumento, String nombreSolicitante,
      int limite) {
    List<TO_Consulta_Contrato> lista = null;

    String sql = """
        select
        numero_contrato as numeroContrato,
        nombre_solicitante as nombreSolicitante,
        desc_tipo_documento_t as descTipoDocumentoT,
        num_documento as numDocumento
        from sp_mac_buscar_contratos_pendientes_busqavanz(
        :tipoBusqueda,
        :idTipoDocumentoT,
        :numDocumento,
        :nombreSolicitante,
        :limite
        )""";

    lista = s.createNativeQuery(sql, TO_Consulta_Contrato.class)
        .setParameter("tipoBusqueda", tipoBusqueda)
        .setParameter("idTipoDocumentoT", idTipoDocumentoT)
        .setParameter("numDocumento", numDocumento)
        .setParameter("nombreSolicitante", nombreSolicitante).setParameter("limite", limite)
        .getResultList();

    return lista;
  }

  @Override
  public List<TO_Consulta_By_DNI_Nombre_Solicitud> buscarOficioRespuesta(Session s,
      int tipoBusqueda, String idTipoDoc, String numDoc, String solicitante, int limite) {
    List<TO_Consulta_By_DNI_Nombre_Solicitud> lista = null;

    String sql = """
           select *
           from sp_mac_buscar_oficiorpta_by_dni_nombre_sol(
           :tipoBusqueda, :idTipoDoc, :numDoc, :solicitante, :limite
           )
        """;

    lista = s.createNativeQuery(sql, TO_Consulta_By_DNI_Nombre_Solicitud.class)
        .setParameter("tipoBusqueda", tipoBusqueda).setParameter("idTipoDoc", idTipoDoc)
        .setParameter("numDoc", numDoc).setParameter("solicitante", solicitante)
        .setParameter("limite", limite).getResultList();
    return lista;
  }

  @Override
  public List<mac_TableBeanBinding_buscarConvenio> buscarConvenioNombreDireccionPaginado(Session s,
      String nombre, String direccion, int numRegistrosDevolver, int inicioPaginaActual)
      throws Exception {
    return s
        .createNamedQuery("mac_TableBeanBinding_buscarConvenio.getConvenioNombreDireccion",
            mac_TableBeanBinding_buscarConvenio.class)
        .setParameter("nombre", nombre)
        .setParameter("direccion", direccion)
        .setParameter("numRegistrosDevolver", numRegistrosDevolver)
        .setParameter("inicioPaginaActual", inicioPaginaActual)
        .getResultList();
  }

  @Override
  public List<mac_TableBeanBinding_buscarConvenio> buscarConvenioNumIncripcionPaginado(Session s,
      long numInscripcion, int numRegistroDevolver, int inicioPaginaActual) throws Exception {
    return s
        .createNamedQuery("mac_TableBeanBinding_buscarConvenio.getConvenioNumInscripcion",
            mac_TableBeanBinding_buscarConvenio.class)
        .setParameter("numInscripcion", numInscripcion)
        .setParameter("numRegistroDevolver", numRegistroDevolver)
        .setParameter("inicioPaginaActual", inicioPaginaActual)
        .getResultList();
  }

  @Override
  public List<mac_TableBeanBinding_buscarConvenio> buscarConvenioNumeroDocumentoTitularSuministroPaginado(
      Session s, String idTipoDocumento, String numDocumento, int numRegistroDevolver,
      int inicioPaginaActual) throws Exception {
    return s
        .createNamedQuery(
            "mac_TableBeanBinding_buscarConvenio.getConvenioNumeroDocumentoTitularSuministro",
            mac_TableBeanBinding_buscarConvenio.class)
        .setParameter("idTipoDocumento", idTipoDocumento)
        .setParameter("numDocumento", numDocumento)
        .setParameter("numRegistroDevolver", numRegistroDevolver)
        .setParameter("inicioPaginaActual", inicioPaginaActual)
        .getResultList();
  }

  @Override
  public List<TO_ReciboColateral> buscarColateralCRC__MAC(Session s, Integer opcBusqueda,
      String recColSerie, String recColCodigo, String recColVerificacion, Long numSolicitud,
      String idTipoDoc, String numDoc) throws Exception {
    
    String sql = """
            select *
            from sp_mac_rep_buscar_recibo_colateral(
            :opcBusqueda,:recColSerie,:recColCodigo,:recColVerificacion,:numSolicitud,:idTipoDoc,:numDoc)""";

    return s
        .createNativeQuery(sql, TO_ReciboColateral.class)
        .setParameter("opcBusqueda", opcBusqueda)
        .setParameter("recColSerie", recColSerie)
        .setParameter("recColCodigo", recColCodigo)
        .setParameter("recColVerificacion", recColVerificacion)
        .setParameter("numSolicitud", numSolicitud)
        .setParameter("idTipoDoc", idTipoDoc)
        .setParameter("numDoc", numDoc)
        .getResultList();
  }

  @Override
  public TO_DesagueIndustrialInspeccion detalleVMAImporteFacturado(Session s, Long suministro)
      throws Exception {
    return s
        .createNativeQuery("select * from sp_mac_detalleVMAImporteFacturado(:suministro)",
            TO_DesagueIndustrialInspeccion.class)
        .setParameter("suministro", suministro).uniqueResultOptional().orElse(null);
  }

  @Override
  public List<TO_Nota> buscarNotaCNP__MAC(Session s, Integer opcBusqueda, String notaSerie,
      String notaCodigo, String notaVerificacion, Long numSolicitud, String idTipoDoc,
      String numDoc) throws Exception {
    
    String sql = """
      select * from sp_mac_rep_buscar_nota(
      :opcBusqueda,:notaSerie,:notaCodigo,:notaVerificacion,:numSolicitud,:idTipoDoc,:numDoc)""";
    
    return
        s.createNativeQuery(sql, TO_Nota.class)
            .setParameter("opcBusqueda", opcBusqueda)
            .setParameter("notaSerie", notaSerie)
            .setParameter("notaCodigo", notaCodigo)
            .setParameter("notaVerificacion", notaVerificacion)
            .setParameter("numSolicitud", numSolicitud)
            .setParameter("idTipoDoc", idTipoDoc)
            .setParameter("numDoc", numDoc)
            .getResultList();
  }

  @Override
  public TbConvenioDeudaParametrosAutorizados buscarConvenioDeudaParametrosAutorizadosXSuministro(
      Session s, Long numInscripcion) throws RuntimeException {
    TbConvenioDeudaParametrosAutorizados tcdpa = null;
    try {
      // Devuelve el ultimo registro ligado al suministro siempre y cuando aún no se
      // haya registrado el convenio
      
      String hql = """
        FROM TbConvenioDeudaParametrosAutorizados t
        WHERE t.numInscripcion = :numInscripcion
        AND t.flagConvenioGenerado = false
        ORDER BY t.fechaRegistro desc""";

      List<TbConvenioDeudaParametrosAutorizados> lista = s.createQuery(hql,
          TbConvenioDeudaParametrosAutorizados.class)
          .setParameter("numInscripcion", numInscripcion)
          .getResultList();

      if (lista != null && !lista.isEmpty()) {
        tcdpa = lista.get(0);
      }
    } catch (RuntimeException e) {
      throw e;
    }
    return tcdpa;
  }

  @Override
  public Long obtenerCorrelativoDocumento(Session s, String opcionCorr, Long idCorrZonal,
      Integer anio) throws RuntimeException {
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
            corrNumDocumento = 1L;
            tbZonal.setCorrAnioOficio(anio);
            tbZonal.setCorrNumCarta(corrNumDocumento);
          }
          tbZonal.setCorrNumOficio(corrNumDocumento);
          s.merge(tbZonal);
          break;
        case opcCorrNumCarta_ZONAL:
          if (tbZonal.getCorrAnioOficio().equals(anio)) {
            corrNumDocumento = tbZonal.getCorrNumCarta() + 1;
          } else if (tbZonal.getCorrAnioOficio().intValue() < anio.intValue()) {
            corrNumDocumento = 1L;
            tbZonal.setCorrAnioOficio(anio);
            tbZonal.setCorrNumOficio(corrNumDocumento);
          }
          tbZonal.setCorrNumCarta(corrNumDocumento);
          s.merge(tbZonal);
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
  public TO_CartaRoturaPavimento buscarCartaRoturaPavimento(Session s,
      Long corrCartaMunicipalidadRoturaPavimento, int cartaAnio, Long idCorrZonal)
      throws Exception {
    TO_CartaRoturaPavimento toCartaRoturaPavimento = null;
    try {
      
      String hql = """
        FROM TbOficioRpta t 
        WHERE t.corrCartaMunicipalidadRoturaPavimento = :corr 
        AND t.tbOficioRptaPK.oficioAnio = :anio 
        AND t.idCorrZonal = :zonal""";
      
      TbOficioRpta tbOficioRpta = s
          .createQuery(hql, TbOficioRpta.class)
          .setParameter("corr", corrCartaMunicipalidadRoturaPavimento)
          .setParameter("anio", cartaAnio).setParameter("zonal", idCorrZonal).uniqueResult();

      if (tbOficioRpta != null) {
        if (Boolean.TRUE == tbOficioRpta.getFlagAnulado()) {
          throw new ExceptionComercial("EL OFICIO DE RESPUESTA N° "
              + String.format("%04d", tbOficioRpta.getOficioNumLocal()) + "-"
              + tbOficioRpta.getTbOficioRptaPK().getOficioAnio() + " SE ENCUENTRA ANULADO ");
        }
        if (tbOficioRpta.getCorrCartaMunicipalidadRoturaPavimento() != null) {
          TbSolicitudServicio tbSolicitudServicio = tbOficioRpta.getTbSolicitudServicio();
          Collection<TbSolicitudDatosComplementarios> listSolDatosComplementarios =
              tbSolicitudServicio.getTbSolicitudDatosComplementariosCollection();
          String nombreSolicitante = "";
          String direccionSolicitante = "";
          String direccionPredio = "";
          for (TbSolicitudDatosComplementarios dc : listSolDatosComplementarios) {
            if (dc.getTbSolicitudDatosComplementariosPK().getIdTipoComplementoSolicitudT()
                .equals(Parametro.IdTipoComplementoSolicitudT_SOLICITANTE.getVal())) {
              nombreSolicitante =
                  dc.getCodigoCliente() + " - " + Funciones.getNombreCompleto(dc.getNombre(),
                      dc.getApellidoPaterno(), dc.getApellidoMaterno());
              direccionSolicitante = dc.getDireccion();
            }
            if (dc.getTbSolicitudDatosComplementariosPK().getIdTipoComplementoSolicitudT()
                .equals(Parametro.IdTipoComplementoSolicitudT_PREDIO.getVal())) {
              direccionPredio = dc.getDireccion();
            }
          }
          TbZonal tbZonal = tbZonalFacadeLocal.find(s, tbOficioRpta.getIdCorrZonal());
          toCartaRoturaPavimento = new TO_CartaRoturaPavimento();
          toCartaRoturaPavimento.setCorrCartaMunicipalidadRoturaPavimento(
              tbOficioRpta.getCorrCartaMunicipalidadRoturaPavimento());
          toCartaRoturaPavimento.setNumCarta(
              String.format("%04d", tbOficioRpta.getCorrCartaMunicipalidadRoturaPavimento()) + "-"
                  + tbOficioRpta.getTbOficioRptaPK().getOficioAnio());
          toCartaRoturaPavimento
              .setNumOficio(String.format("%04d", tbOficioRpta.getOficioNumLocal()) + "-"
                  + tbOficioRpta.getTbOficioRptaPK().getOficioAnio() + "-"
                  + tbZonal.getAbreviatura());
          toCartaRoturaPavimento.setIdTipoServicioT(tbSolicitudServicio.getIdTipoServicioT());
          toCartaRoturaPavimento.setDescTipoServicio(
              Parametro.getTipoServicio(tbSolicitudServicio.getIdTipoServicioT()).getDescripcion());
          toCartaRoturaPavimento.setSolicitante(nombreSolicitante);
          toCartaRoturaPavimento.setDireccionPredio(
              direccionPredio.equals("") ? direccionSolicitante : direccionPredio);
          toCartaRoturaPavimento.setOficioAnio(tbOficioRpta.getTbOficioRptaPK().getOficioAnio());
          toCartaRoturaPavimento
              .setOficioNumero(tbOficioRpta.getTbOficioRptaPK().getOficioNumero());
          toCartaRoturaPavimento.setNumSolicitud(tbSolicitudServicio.getNumSolicitud());
          toCartaRoturaPavimento
              .setFlagAutorizaRoturaPavimento(tbOficioRpta.getFlagAutorizaRoturaPavimento());
          toCartaRoturaPavimento.setFlagTieneServicioRoturaPavimento(
              tbOficioRpta.getFlagTieneServicioRoturaPavimento());
          toCartaRoturaPavimento.setDocumentoMunicipalidadRoturaPavimento(
              tbOficioRpta.getDocumentoMunicipalidadRoturaPavimento());
          toCartaRoturaPavimento
              .setFechaDocumentoMunicipalidad(tbOficioRpta.getFechaDocumentoMunicipalidad() != null
                  ? new Fecha(tbOficioRpta.getFechaDocumentoMunicipalidad()).getFecha()
                  : "");
          TbZonalCartas tbZonalCartas = s
              .createQuery("FROM TbZonalCartas t WHERE t.oficioNumero = :oficioNumero",
                  TbZonalCartas.class)
              .setParameter("oficioNumero", tbOficioRpta.getTbOficioRptaPK().getOficioNumero())
              .uniqueResultOptional().orElse(null);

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
    MontosSuministro monto =
        s.createNamedQuery("MontosSuministro.getMontosCtaCte", MontosSuministro.class)
            .setParameter("numInscripcion", numInscripcion).uniqueResultOptional().orElse(null);
    return monto;
  }

  @Override
  public List<mac_TableBeanBinding_Consulta_Cuenta_Corriente_Cabecera> buscarConsultaCuentaCorrienteDatos(
      Session s, Long num_inscripcion) throws RuntimeException {
    List<mac_TableBeanBinding_Consulta_Cuenta_Corriente_Cabecera> lista;
    try {
      lista = s
          .createNamedQuery(
              "mac_TableBeanBinding_Consulta_Cuenta_Corriente_Cabecera.getCabezaCuentaCorriente",
              mac_TableBeanBinding_Consulta_Cuenta_Corriente_Cabecera.class)
          .setParameter("num_inscripcion", num_inscripcion).getResultList();
    } catch (RuntimeException e) {
      verlog.warn("AdministrarSuministroDAO-------->" + e.getMessage());
      throw e;
    }
    return lista;
  }

  @Override
  public mac_TableBeanBinding_Consulta_Cuenta_Corriente_Cabecera buscarConsultaCuentaCorrienteDatosPojo(
      Session s, Long num_inscripcion) throws RuntimeException {
    mac_TableBeanBinding_Consulta_Cuenta_Corriente_Cabecera datosSuministro;
    try {
      datosSuministro = s
          .createNamedQuery(
              "mac_TableBeanBinding_Consulta_Cuenta_Corriente_Cabecera.getCabezaCuentaCorriente",
              mac_TableBeanBinding_Consulta_Cuenta_Corriente_Cabecera.class)
          .setParameter("num_inscripcion", num_inscripcion).uniqueResultOptional().orElse(null);

    } catch (RuntimeException e) {
      verlog.warn("buscarConsultaCuentaCorrienteDatos-------->" + e.getMessage());
      throw e;
    }
    return datosSuministro;
  }

  @Override
  public List<CargosSuministro> buscarCargosPorSuministro(Session s, Long numInscripcion,
      String idEstCargoT, Long idConcepto, Boolean flagAnulados) throws Exception {
    List<CargosSuministro> retorno =
        s.createNamedQuery("CargosSuministro.getCargosSuministro", CargosSuministro.class)
            .setParameter("numInscripcion", numInscripcion)
            .setParameter("idEstCargo", flagAnulados && idEstCargoT.isEmpty() ? "0" : idEstCargoT)// 0:Solo
                                                                                       // Anulados
            .setParameter("idConcepto", idConcepto == null ? -1L : idConcepto)
            .setParameter("flagAnulados", flagAnulados)
            .getResultList();
    return retorno;
  }

  @Override
  public CargosSuministro buscarCargoDeProgramaCorte(Session s, Long idCorrCargosSuministro)
      throws Exception {
    CargosSuministro cargoSuministro =
        s.createNamedQuery("CargosSuministro.getCargoSuministroById", CargosSuministro.class)
            .setParameter("idCorrCargosSuministro", idCorrCargosSuministro).uniqueResultOptional().orElse(null);
    return cargoSuministro;
  }

  @Override
  public List<DatosBasicosSuministro> buscarSuministroBasico_Tipo_Documento(Session s,
      String tipoDocumento, String numeroDocumento) throws Exception {
    return s
        .createNamedQuery("DatosBasicosSuministro.getSuministroPorNumeroDocumento",
            DatosBasicosSuministro.class)
        .setParameter("tipoDocumento", tipoDocumento)
        .setParameter("numeroDocumento", numeroDocumento)
        .getResultList();
  }

  @Override
  public void registrarNotificacionRespuestaSunass(Session s, Long numInscripcion,
      String idTipoAsuntoNotificacionRespuestaSunassT, Long numApelacion,
      String numDocumentoNotificacionRespuestaSunass, String idUsuarioRegistro,
      String nombreUsuarioRegistro, MultipartFile archivoDocumentoSunass) throws Exception {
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
    numDocumentoNotificacionRespuestaSunass =
        numDocumentoNotificacionRespuestaSunass.replace("/", "-");
    try {
      Date fecha = Calendar.getInstance().getTime();
      String descripcionTipoAsuntoNotificacionRespuestaSunassT = Parametro
          .getIdTipoAsuntoNotificacionRespuestaSunassT(idTipoAsuntoNotificacionRespuestaSunassT)
          .getDescripcion();
      String nombreArchiivoPartes[] = archivoDocumentoSunass.getOriginalFilename().split("\\.");
      String extension = nombreArchiivoPartes[nombreArchiivoPartes.length - 1];
      // VALIDACION
      tbSuministro = (TbSuministro) s.get(TbSuministro.class, numInscripcion);
      if (tbSuministro == null) {
        throw new ExceptionComercial("SUMINISTRO N° " + numInscripcion + " NO EXISTE.");
      }
      
      if (numApelacion != null) {
        tbRecursoApelacion = (TbRecursoApelacion) s.get(TbRecursoApelacion.class, numApelacion);
        if (tbRecursoApelacion == null) {
          throw new ExceptionComercial("APELACION N° " + numApelacion + " NO EXISTE.");
        }
        Long numInscripcionAux = tbRecursoApelacion.getNumInscripcion();
        if (!numInscripcion.equals(numInscripcionAux)) {
          throw new ExceptionComercial(
              "APELACION N° " + numApelacion + " NO PERTENECE A SUMINISTRO N° " + numInscripcion
                  + " SINO AL SUMINISTRO N° " + numInscripcionAux);
        }
        tbReclamo = tbRecursoApelacion.getTbReclamo();
        tbRecursoApelacionResolucionSunass =
            tbRecursoApelacion.getTbRecursoApelacionResolucionSunass();
        
        if (tbRecursoApelacion.getIdUsuarioEnvioExpedienteSunass() == null) {
          throw new ExceptionComercial(
              "APELACION N° " + numApelacion + " NO HA SIDO ENVIADO A SUNASS");
        }
        
        // tbReclamoFacadeLocal.verificarTieneQueja(tbReclamo);// APEDIDO DEL SEÑOR
        // PATIÑO POR CORREO DEL 22/05/2024
        // SUBIR ARCHIVO
        String nombreArchivoResolucionTrass = numInscripcion + "_" + tbReclamo.getIdCorrReclamo()
            + "_" + numApelacion + "_" + numDocumentoNotificacionRespuestaSunass + "." + extension;
        urlDocumentoNotificacionRespuestaSunass = huaweiClienteServicio
            .uploadFileTos3bucketNameSisgecoProcesoReclamoNotificacionRespuestaSunassDocumentos(
                archivoDocumentoSunass, nombreArchivoResolucionTrass);
        String hipervinculoDocumentoSunass =
            "<a style=\"color:blue\" href=\"" + urlDocumentoNotificacionRespuestaSunass
                + "\"target=_blank\">" + numDocumentoNotificacionRespuestaSunass + "</a>";
        // ACTUALIZACION APELACION

        // SE AGREGA SEGUNDA CONDICIÓN PARA QUE PERMITA INGRESO EN OAJ DE RESOLUCIONES
        // QUE EN EN SISGECO YA HAYAN SIDO REGISTRADO
        // SI HAY UNA RESULUCIÓN ENTONCES NO SE DEBE REGISTRAR LA RESOLUCIÓN NI EL
        // SEGUIMIENTO.
        if (tbRecursoApelacionResolucionSunass == null
            && Boolean.FALSE == tbReclamo.getFlagReclamoFinalizado()) {
          
          String sql = """
            select cast((count(*) +1) as int4) 
            from tb_recurso_apelacion_notificacion_respuesta_sunass 
            where id_corr_recurso_apelacion = :numApelacion""";

          Integer numNotificacionRespuestaSunassInteger = s.createNativeQuery(sql, Integer.class)
              .setParameter("numApelacion", numApelacion)
              .uniqueResultOptional()
              .orElse(null);

          TbRecursoApelacionNotificacionRespuestaSunass tbRecursoApelacionNotificacionRespuestaSunass =
              new TbRecursoApelacionNotificacionRespuestaSunass();
          tbRecursoApelacionNotificacionRespuestaSunass
              .setIdCorrNotificacionRespuestaSunass(Funciones.getSiguienteCorrelativoTabla(s,
                  "TbRecursoApelacionNotificacionRespuestaSunass",
                  "idCorrNotificacionRespuestaSunass"));
          tbRecursoApelacionNotificacionRespuestaSunass.setTbRecursoApelacion(tbRecursoApelacion);
          tbRecursoApelacionNotificacionRespuestaSunass
              .setNumNotificacionRespuestaSunass(numNotificacionRespuestaSunassInteger);
          tbRecursoApelacionNotificacionRespuestaSunass.setIdTipoAsuntoNotificacionRespuestaSunassT(
              idTipoAsuntoNotificacionRespuestaSunassT);
          tbRecursoApelacionNotificacionRespuestaSunass
              .setDesTipoAsuntoNotificacionRespuestaSunassT(ServicioListas.descripcionIdObjetoTipo(
                  servicioListas.getListaTipoAsuntooNotificacionRespuestaSunass(),
                  idTipoAsuntoNotificacionRespuestaSunassT));
          tbRecursoApelacionNotificacionRespuestaSunass
              .setNumDocumentoNotificacionRespuestaSunass(numDocumentoNotificacionRespuestaSunass);
          tbRecursoApelacionNotificacionRespuestaSunass
              .setFechaRegistroNotificacionRespuestaSunass(fecha);
          tbRecursoApelacionNotificacionRespuestaSunass
              .setIdUsuarioRegistroNotificacionRespuestaSunass(idUsuarioRegistro);
          tbRecursoApelacionNotificacionRespuestaSunass
              .setNombreUsuarioRegistroNotificacionRespuestaSunass(nombreUsuarioRegistro);
          tbRecursoApelacionNotificacionRespuestaSunass
              .setUrlDocumentoNotificacionRespuestaSunass(urlDocumentoNotificacionRespuestaSunass);

          s.merge(tbRecursoApelacionNotificacionRespuestaSunass);

          tbRecursoApelacion.setIdEstadoApelacionT(
              Parametro.IdEstadoApelacion_NOTIFICACION_RESPUESTA_SUNASS_RESOLUCION.getVal());
          tbRecursoApelacion.setTbRecursoApelacionNotificacionRespuestaSunass(
              tbRecursoApelacionNotificacionRespuestaSunass);
          tbRecursoApelacion.setIdTipoAsuntoNotificacionRespuestaSunassT(
              idTipoAsuntoNotificacionRespuestaSunassT);
          tbRecursoApelacion
              .setNumDocumentoNotificacionRespuestaSunass(numDocumentoNotificacionRespuestaSunass);
          tbRecursoApelacion.setFechaRegistroNotificacionRespuestaSunass(fecha);
          tbRecursoApelacion
              .setUrlDocumentoNotificacionRespuestaSunass(urlDocumentoNotificacionRespuestaSunass);

          s.merge(tbRecursoApelacion);

          // DERIVACION
          TbSeguimientoRecursoApelacion tbSeguimientoRecursoApelacion =
              new TbSeguimientoRecursoApelacion();
          TbSeguimientoRecursoApelacion tbSeguimientoRecursoApelacionUltimo =
              tbReclamoFacadeLocal.buscarUltimoSeguimientoRecursoApelacion(s,
                  tbRecursoApelacion.getIdCorrRecursoApelacion());
          tbSeguimientoRecursoApelacion.setTbRecursoApelacion(tbRecursoApelacion);
          tbSeguimientoRecursoApelacion.setFechaTareaRealizada(fecha);
          tbSeguimientoRecursoApelacion
              .setIdAreaActualT(tbSeguimientoRecursoApelacionUltimo.getIdAreaSiguienteT());
          tbSeguimientoRecursoApelacion.setTareaAreaActual(
              "SE REGISTRÓ NOTIFICACION DE RESOLUCIÓN DE SUNASS N° " + hipervinculoDocumentoSunass
                  + " EN OAJ POR USUARIO: " + idUsuarioRegistro + " - " + nombreUsuarioRegistro);
          tbSeguimientoRecursoApelacion
              .setIdAreaSiguienteT(Parametro.IdArea_COMERCIALIZACION.getVal());
          tbSeguimientoRecursoApelacion
              .setTareaAreaSiguiente("REGISTRAR RESOLUCIÓN SUNASS. (DERIVACIÓN AUTOMÁTICA)");
          tbSeguimientoRecursoApelacion.setFechaSeguimiento(fecha);
          tbSeguimientoRecursoApelacion
              .setIdUsuario(Parametro.idUsuarioSistema_USUARIO_SISTEMA_1.getVal());
          s.persist(tbSeguimientoRecursoApelacion);
          s.flush();
          tbRecursoApelacion.setNumSeguimientoUlt(
              tbSeguimientoRecursoApelacion.getIdCorrSeguimientoRecursoApelacion().intValue());
          tbRecursoApelacion.setFechaSeguimientoUlt(fecha);
          s.merge(tbRecursoApelacion);
          s.flush();

        } else {
          if (tbRecursoApelacionResolucionSunass != null) {
            mensajeExisteResolucionYaRegistrada =
                "APELACION N° " + numApelacion + " YA CUENTA CON RESOLUCIÓN DE SUNASS N° "
                    + tbRecursoApelacionResolucionSunass.getRsNumero() + "-"
                    + tbRecursoApelacionResolucionSunass.getRsAnio() + ". ";
          }
          if (Boolean.TRUE == tbReclamo.getFlagReclamoFinalizado()) {
            mensajeReclamoFinalizado =
                "(PROCESO DE RECLAMO " + tbReclamo.getIdCorrReclamo() + " FINALIZADO). ";
          }
        }

        descripcionComportamientoComercial = "REGISTRO DE NOTIFICACION DE "
            + hipervinculoDocumentoSunass + " (" + descripcionTipoAsuntoNotificacionRespuestaSunassT
            + ")" + " DE SUMINISTRO " + numInscripcion + " DE RECLAMO N° "
            + tbReclamo.getIdCorrReclamo() + " DE APELACION N° " + numApelacion
            + " EN OAJ POR USUARIO: " + idUsuarioRegistro + " - " + nombreUsuarioRegistro + ". "
            + mensajeExisteResolucionYaRegistrada + mensajeReclamoFinalizado;
        asuntoCorreo = "REGISTRO DE NOTIFICACION DE " + numDocumentoNotificacionRespuestaSunass
            + " DE TIPO " + descripcionTipoAsuntoNotificacionRespuestaSunassT + " DE SUMINISTRO "
            + numInscripcion + " DE RECLAMO N° " + tbReclamo.getIdCorrReclamo()
            + " DE APELACION N° " + numApelacion + ". " + mensajeExisteResolucionYaRegistrada
            + mensajeReclamoFinalizado;
        idTipoAnexo = Parametro.IdAnexo_REGISTRO_NOTIFICACION_RESPUESTA_SUNASS_RESOLUCION.getVal();
        numAnexo = numApelacion.toString();
      } else {
        String nombreArchivoResolucionTrass =
            numInscripcion + "_" + numDocumentoNotificacionRespuestaSunass + "_"
                + descripcionTipoAsuntoNotificacionRespuestaSunassT + "." + extension;
        urlDocumentoNotificacionRespuestaSunass = huaweiClienteServicio
            .uploadFileTos3bucketNameSisgecoProcesoReclamoNotificacionRespuestaSunassDocumentos(
                archivoDocumentoSunass, nombreArchivoResolucionTrass);
        String hipervinculoDocumentoSunass =
            "<a style=\"color:blue\" href=\"" + urlDocumentoNotificacionRespuestaSunass
                + "\"target=_blank\">" + numDocumentoNotificacionRespuestaSunass + "</a>";

        descripcionComportamientoComercial = "REGISTRO DE NOTIFICACION DE "
            + hipervinculoDocumentoSunass + " (" + descripcionTipoAsuntoNotificacionRespuestaSunassT
            + ")" + " DE SUMINISTRO " + numInscripcion + " EN OAJ POR USUARIO: " + idUsuarioRegistro
            + " - " + nombreUsuarioRegistro;
        asuntoCorreo = "REGISTRO DE NOTIFICACION DE " + numDocumentoNotificacionRespuestaSunass
            + " DE TIPO " + descripcionTipoAsuntoNotificacionRespuestaSunassT + " DE SUMINISTRO "
            + numInscripcion;
        idTipoAnexo = Parametro.idTipoAsuntoNotificacionRespuestaSunassT_AMPLIACION_PLAZO
            .getInteger().equals(idTipoAsuntoNotificacionRespuestaSunassT)
                ? Parametro.IdAnexo_REGISTRO_NOTIFICACION_RESPUESTA_SUNASS_OFICIO_AMPLIACION_PLAZO
                    .getVal()
                : Parametro.IdAnexo_REGISTRO_NOTIFICACION_RESPUESTA_SUNASS_OFCIIO_REQUERIMIENTO_INFORMACION
                    .getVal();
        numAnexo = numInscripcion.toString();
      }
      // COMPORTAMIENTO COMERCIAL
      TbComportamientoComercial comportamientoComercial = new TbComportamientoComercial();
      comportamientoComercial.setDescripcion(descripcionComportamientoComercial);
      comportamientoComercial.setFechaProceso(fecha);
      comportamientoComercial.setIdTipoAnexo(idTipoAnexo);
      comportamientoComercial.setNumAnexo(numAnexo);
      comportamientoComercial.setTbSuministro(tbSuministro);
      s.persist(comportamientoComercial);
      // ENVIAR CORREO
      String hipervinculoCorreo =
          "<a style=\"color:blue\" href=\"" + urlDocumentoNotificacionRespuestaSunass
              + "\"target=_blank\">" + urlDocumentoNotificacionRespuestaSunass + "</a>";
      String emailMACZonal = servicioUsuario.getEmailZonal(tbSuministro.getIdProvincia());
      String mensaje = "Se le informa que OAJ registró la notificación del documento: "
          + numDocumentoNotificacionRespuestaSunass + ", con asunto: "
          + descripcionTipoAsuntoNotificacionRespuestaSunassT + ".<br><br>";
      mensaje += "El documento de SUNASS lo puede ver aquí:<br><br>" + hipervinculoCorreo;
      if (!mensajero.sendEmail(emailMACZonal, asuntoCorreo, mensaje, null, null, null, null)) {
        throw new ExceptionComercial("OCURRIÓ UN PROBLEMA AL ENVIAR CORREO");
      }

    } catch (Exception e) {
      verlog.warn("registrarNotificacionRespuestaSunass-------->" + e.getMessage());
      throw e;
    }
  }

}
