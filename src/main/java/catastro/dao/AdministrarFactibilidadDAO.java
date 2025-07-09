/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package catastro.dao;

import comercial.dao.entity.TbFactibilidadFacadeLocal;
import comercial.entity.TbFactibilidad;
import comercial.entity.TbFactibilidadAguasResiduales;
import comercial.entity.TbFactibilidadCroquis;
import comercial.entity.TbFactibilidadDatosTecnicos;
import comercial.entity.TbFactibilidadEspeciales;
import comercial.entity.TbFactibilidadMat;
import comercial.entity.TbFactibilidadPredio;
import comercial.entity.TbFactibilidadUu;
import comercial.entity.TbMaterialConexion;
import comercial.entity.TbOficioRpta;
import comercial.entity.TbOficioRptaDetalleServicios;
import comercial.entity.TbSolicitudDatosComplementarios;
import comercial.entity.TbSolicitudDatosComplementariosPK;
import comercial.entity.TbSolicitudServicioTipoUso;
import helper.PropiedadesSistema;
import java.util.List;
import org.hibernate.HibernateException;
import org.hibernate.Session;
import org.hibernate.Transaction;
import org.hibernate.query.NativeQuery;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Repository;
import pojo.FactibilidadNuevoServicio;
import pojo.ObjetoRegistrarFactibilidad;
import pojo.TablaTemporal;
import pojo.ca_TableBeanBinding_BuscarSolicitud_Fact;
import pojo.ca_TableBeanBinding_materiales_Fact;
import to.TO_FactibilidadUnidUso;

/**
 *
 * @author luico
 */
@Repository
public class AdministrarFactibilidadDAO implements AdministrarFactibilidadDAOLocal {

  @Override
  public boolean registrarFactibilidad(Session s,
      ObjetoRegistrarFactibilidad objetoRegistrarFactibilidad) throws Exception {
    Boolean bandera = null;
    TbFactibilidad factibilidad = objetoRegistrarFactibilidad.getTbFactibilidad();
    List<TbFactibilidadMat> factibilidadMats = objetoRegistrarFactibilidad.getListMateriales();
    List<TbFactibilidadUu> factibilidadUus = objetoRegistrarFactibilidad.getListUnidUso();
    TbFactibilidadPredio tbFactibilidadPredio = objetoRegistrarFactibilidad.getTbFactibilidadPredio();
    TbFactibilidadEspeciales tbFactibilidadEspeciales = objetoRegistrarFactibilidad.getTbFactibilidadEspeciales();
    TbFactibilidadAguasResiduales tbFactibilidadAguasResiduales = objetoRegistrarFactibilidad.getTbFactibilidadAguasResiduales();
    TbFactibilidadDatosTecnicos tbFactibilidadDatosTecnicos = objetoRegistrarFactibilidad.getTbFactibilidadDatosTecnicos();
    TbFactibilidadCroquis tbFactibilidadCroquis = objetoRegistrarFactibilidad.getTbFactibilidadCroquis();
    Transaction tx = s.beginTransaction();
    tx.begin();
    try {
      s.persist(factibilidad);
      if (!factibilidadMats.isEmpty()) {
        for (TbFactibilidadMat factibilidadMat : factibilidadMats) {
          s.persist(factibilidadMat);
        }
      }
      if (!factibilidadUus.isEmpty()) {
        for (TbFactibilidadUu tbFactibilidadUu : factibilidadUus) {
          s.persist(tbFactibilidadUu);
        }
      }
      tbFactibilidadPredio.setNumFactibilidad(factibilidad.getNumFactibilidad());
      s.persist(tbFactibilidadPredio);
      tbFactibilidadEspeciales.setNumFactibilidad(factibilidad.getNumFactibilidad());
      s.persist(tbFactibilidadEspeciales);
      tbFactibilidadAguasResiduales.setNumFactibilidad(factibilidad.getNumFactibilidad());
      s.persist(tbFactibilidadAguasResiduales);
      tbFactibilidadDatosTecnicos.setNumFactibilidad(factibilidad.getNumFactibilidad());
      s.persist(tbFactibilidadDatosTecnicos);
      tbFactibilidadCroquis.setNumFactibilidad(factibilidad.getNumFactibilidad());
      s.persist(tbFactibilidadCroquis);
      s.flush();
      tx.commit();
      bandera = true;
    } catch (Exception e) {
      verlog.warn("AdministrarFactibilidadDAO-------->" + e.getMessage());
      if (tx != null) {
        tx.rollback();
      }
      String message = e.getMessage();
      String contenido = "duplicate";
      if (message.contains(contenido)) {
        throw new RuntimeException(
            "YA EXITE UNA FACTIBILIDAD CON LA SOLICITUD " + factibilidad.getTbSolicitudServicio()
                .getNumSolicitud());
      }
      throw e;
    }
    return bandera;
  }

  @Override
  public List<TbMaterialConexion> buscarTodosMateriales(Session s) throws Exception {
    List<TbMaterialConexion> lista = null;
    try {
      lista = s.createQuery("FROM TbMaterialConexion", TbMaterialConexion.class)
          .getResultList();
    } catch (Exception e) {
      verlog.warn("AdministrarFactibilidadDAO-------->" + e.getMessage());
      throw e;
    }
    return lista;
  }

  @Override
  public ca_TableBeanBinding_BuscarSolicitud_Fact buscarSolicitud_Fact(Session s,
      long num_solicitud) throws Exception {
    List<ca_TableBeanBinding_BuscarSolicitud_Fact> lista = null;
    try {
      lista = s.createNamedQuery("ca_TableBeanBinding_BuscarSolicitud_Fact.getdatosSolic_Fact",
              ca_TableBeanBinding_BuscarSolicitud_Fact.class).setParameter(0, num_solicitud)
          .getResultList();
    } catch (Exception e) {
      verlog.warn("AdministrarFactibilidadDAO-------->" + e.getMessage());
      throw e;
    }
    if (!lista.isEmpty()) {
      return lista.getFirst();
    } else {
      return null;
    }
  }

  @Override
  public TbFactibilidad buscarFactibilidad(Session s, long numFactibilidad)
      throws RuntimeException {
    TbFactibilidad factibilidad = null;
    try {
      factibilidad = s.createQuery(
              "from TbFactibilidad f join fetch f.tbSolicitudServicio where f.numFactibilidad = :numFactibilidad",
              TbFactibilidad.class
          ).setParameter("numFactibilidad", numFactibilidad)
          .uniqueResult();
//          factibilidad = (TbFactibilidad) s.createCriteria(TbFactibilidad.class).setFetchMode("tbSolicitudServicio", FetchMode.JOIN).add(Expression.eq("numFactibilidad", numFactibilidad)).uniqueResult();
    } catch (RuntimeException e) {
      verlog.warn("AdministrarFactibilidadDAO-------->" + e.getMessage());
      throw e;
    }
    return factibilidad;
  }

  @Override
  public TbFactibilidad buscarFactibilidadxSolicitud(Session s, long numSolicitud)
      throws RuntimeException {
    return factibilidadFacadeLocal.buscarFactiblidad(s, numSolicitud);
  }

    @Override
    public Long buscarNumFactibilidadPorNumSolicitud(Session s, Long numSolicitud) throws HibernateException {
      try {
        String hql = """
                SELECT num_factibilidad
                FROM tb_factibilidad
                WHERE num_solicitud = :numSolicitud
                  AND flag_anulada = false
                ORDER BY num_factibilidad DESC
                LIMIT 1
            """;
        Object result = s.createNativeQuery(hql, Object.class)
            .setParameter("numSolicitud", numSolicitud)
            .uniqueResult();
        return result != null ? ((Number) result).longValue() : null;
      } catch (HibernateException e) {
        verlog.warn("AdministrarFactibilidadDAO-------->" + e.getMessage());
        throw e;
      }
    }

  @Override
  public List<ca_TableBeanBinding_materiales_Fact> buscarMaterialesFactibilidad(Session s,
      long numSolicitud) {
    List<ca_TableBeanBinding_materiales_Fact> lista = null;
    try {
      lista = s.createNamedQuery(
              "ca_TableBeanBinding_materiales_Fact.getdatosMateriales_Fact",
              ca_TableBeanBinding_materiales_Fact.class)
          .setParameter(0, numSolicitud)
          .getResultList();
    } catch (Exception e) {
      verlog.warn("AdministrarFactibilidadDAO-------->" + e.getMessage());
      throw e;
    }
    if (!lista.isEmpty()) {
      return lista;
    } else {
      return null;
    }
  }

  @Override
  public List<TbFactibilidadUu> buscarFactibilidadUu(Session s, long num_factibilidad) {
    List<TbFactibilidadUu> lista = null;
    try {
      lista = s.createQuery(
              "from TbFactibilidadUu as o where o.tbFactibilidad.numFactibilidad=? ", TbFactibilidadUu.class)
          .setParameter(0, num_factibilidad).getResultList();
    } catch (Exception e) {
      verlog.warn("AdministrarFactibilidadDAO-------->" + e.getMessage());
      throw e;
    }
    if (lista.size() > 0) {
      return lista;
    } else {
      return null;
    }
  }

  @Override
  public List<TO_FactibilidadUnidUso> buscarTO_FactibilidadUus(Session s, long num_factibilidad)
      throws Exception {
    List<TO_FactibilidadUnidUso> lista = null;
    try {
      List<Object[]> resultados = s.createNativeQuery(
              "SELECT id_categoria_tarifaria_t, id_ciiu_t, flag_temporal, duracion FROM tb_factibilidad_uu WHERE num_factibilidad = :num_factibilidad", Object[].class)
          .setParameter("num_factibilidad", num_factibilidad)
          .getResultList();
      for (Object[] row : resultados) {
        TO_FactibilidadUnidUso item = new TO_FactibilidadUnidUso();
        item.setIdCategoria(row[0] != null ? Short.parseShort(row[0].toString()) : null);
        item.setIdCiiu(row[1] != null ? row[1].toString() : null);
        item.setFlagTemporal(row[2] != null ? Boolean.parseBoolean(row[2].toString()) : null);
        item.setDuracion(row[3] != null ? Integer.parseInt(row[3].toString()) : null);
        assert false;
        lista.add(item);
      }
    } catch (Exception e) {
      verlog.warn("AdministrarFactibilidadDAO-------->" + e.getMessage());
      throw e;
    }
    return lista;
  }

  @Override
  public Boolean registrarPresupuestoFactibilidadAndOficioRespuesta(Session s,
      TbOficioRpta tbOficioRpta, List<TbOficioRptaDetalleServicios> listaOficioRptaDetalleServicios)
      throws Exception {
    Boolean bandera = null;
    Transaction transaccion = null;
    try {
      transaccion = s.beginTransaction();
      transaccion.begin();

      TablaTemporal tablaTemporal = s.createNamedQuery(
              "TablaTemporal.CreaTablaTemp", TablaTemporal.class)
          .setParameter(0, SecurityContextHolder.getContext().getAuthentication() != null
              ? ((UserDetails) SecurityContextHolder.getContext().getAuthentication()
              .getPrincipal()).getUsername() : "TestPrueba")
          .setParameter(1, PropiedadesSistema.getIp()).setParameter(2, PropiedadesSistema.getHost())
          .uniqueResult();

      s.persist(tbOficioRpta);
      s.flush();
      for (TbOficioRptaDetalleServicios temp : listaOficioRptaDetalleServicios) {
        temp.setTbOficioRpta(tbOficioRpta);
        s.persist(temp);
      }
      s.flush();
      transaccion.commit();
      bandera = true;

    } catch (Exception e) {
      verlog.warn("AdministrarFactibilidadDAO-------->" + e.getMessage());
      if (transaccion != null) {
        transaccion.rollback();
      }
      throw e;
    }
    return bandera;
  }

  @Override
  public TbFactibilidad buscarFactibilidadPorNumSolicitud(Session s, long numSolicitud) {
    TbFactibilidad tbFactibilidad = null;
    try {
      String hql = """
        FROM TbFactibilidad f
        JOIN FETCH f.tbSolicitudServicio s
        WHERE f.flagAnulada = false AND s.numSolicitud = :numSolicitud
        """;
      tbFactibilidad = s.createQuery(hql, TbFactibilidad.class)
          .setParameter("numSolicitud", numSolicitud)
          .uniqueResult();
    } catch (Exception e) {
      verlog.warn("AdministrarFactibilidadDAO-------->" + e.getMessage());
    }
    return tbFactibilidad;
  }

  @Override
  public List<TbOficioRptaDetalleServicios> buscarOficioDetalle(Session s, Long num_oficio,
      int anio) {
    List<TbOficioRptaDetalleServicios> lista = null;
    try {
      String hql = """
                    SELECT d
                    FROM TbOficioRptaDetalleServicios d
                    JOIN FETCH d.tbOficioRpta r
                    JOIN FETCH d.tbServicio s
                    WHERE r.tbOficioRptaPK.oficioNumero = :numOficio
                      AND r.tbOficioRptaPK.oficioAnio = :anio
                """;
      lista = s.createNamedQuery(hql, TbOficioRptaDetalleServicios.class)
          .setParameter("numOficio", num_oficio)
          .setParameter("anio", anio)
          .getResultList();//s.createNamedQuery("from TbOficioRptaDetalleServicios as o  where o.tbOficioRpta.tbOficioRptaPK.oficioNumero=? and o.tbOficioRpta.tbOficioRptaPK.oficioAnio=?").setParameter(0, num_oficio).setInteger(1, anio);
    } catch (Exception e) {
      verlog.warn("AdministrarFactibilidadDAO-------->" + e.getMessage());
    }
    return lista;
  }

  @Override
  public TbOficioRpta buscarActualOficioRpta(Session s, long num_solicitud) {
    List<TbOficioRpta> lista = null;
      String hql = """
        FROM TbOficioRpta o
        WHERE o.tbSolicitudServicio.numSolicitud = :numSolicitud
          AND o.flagAnulado = false
        ORDER BY o.tbOficioRptaPK.oficioNumero DESC
        """;
      lista = s.createQuery(hql, TbOficioRpta.class)
          .setParameter("numSolicitud", num_solicitud)
          .getResultList();
      return (lista != null && !lista.isEmpty()) ? lista.get(0) : null;
  }

  @Override
  public TbOficioRpta buscarActualOficioRptaNumContrato(Session s, int num_contrato)
      throws Exception {
    String hql = """
        FROM TbOficioRpta o
        JOIN FETCH o.tbFactibilidad f
        JOIN FETCH o.tbContratoSuministro cs
        WHERE o.flagAnulado = false
        AND cs.idCorrNumContrato = :numContrato
    """;
    return s.createQuery(hql, TbOficioRpta.class)
        .setParameter("numContrato", num_contrato)
        .uniqueResult();
  }

  @Override
  public TbOficioRpta buscarActualOficioRptaByNumSoliAndNumFactibi(Session s, long numSolicitud,
      long numFactibilidad) {
    String hql = """
        FROM TbOficioRpta o
        WHERE o.tbSolicitudServicio.numSolicitud = :numSolicitud
          AND o.tbFactibilidad.numFactibilidad = :numFactibilidad
          AND o.flagAnulado = false
          AND o.tbFactibilidad.flagAnulada = false
        ORDER BY o.tbOficioRptaPK.oficioNumero DESC
    """;

    List<TbOficioRpta> lista = s.createQuery(hql, TbOficioRpta.class)
        .setParameter("numSolicitud", numSolicitud)
        .setParameter("numFactibilidad", numFactibilidad)
        .list();
    return (lista != null && !lista.isEmpty()) ? lista.getFirst() : null;
  }

  @Override
  public TbSolicitudDatosComplementarios buscarTbSolicitudDatosComplementarios(Session s,
      TbSolicitudDatosComplementariosPK tbSolicitudDatosComplementariosPK) throws Exception {
    String hql = """
      FROM TbSolicitudDatosComplementarios o
      WHERE o.tbSolicitudDatosComplementariosPK.numSolicitud = :numSolicitud
        AND o.tbSolicitudDatosComplementariosPK.idTipoComplementoSolicitudT = :idTipo
      """;
    return s.createQuery(hql, TbSolicitudDatosComplementarios.class)
        .setParameter("numSolicitud", tbSolicitudDatosComplementariosPK.getNumSolicitud())
        .setParameter("idTipo", tbSolicitudDatosComplementariosPK.getIdTipoComplementoSolicitudT())
        .uniqueResult();
  }

  @Override
  public List<TbSolicitudDatosComplementarios> buscarTbSolicitudDatosComplementarios(Session s,
      Long numSolicitud) throws Exception {
      String hql = """
      FROM TbSolicitudDatosComplementarios o
      WHERE o.tbSolicitudDatosComplementariosPK.numSolicitud = :numSolicitud
      """;
    return s.createQuery(hql, TbSolicitudDatosComplementarios.class)
        .setParameter("numSolicitud", numSolicitud)
        .getResultList();
  }

//    @Override
//    public TbSolicitudServicioTipoUso buscarTbSolicitudServicioTipoUso(Session s, TbSolicitudServicioTipoUsoPK tbSolicitudServicioTipoUsoPK) throws Exception {
//        TbSolicitudServicioTipoUso tbSolicitudServicioTipoUso = null;
//        try {
//            tbSolicitudServicioTipoUso = (TbSolicitudServicioTipoUso) s.createNamedQuery("FROM TbSolicitudServicioTipoUso as o where o.tbSolicitudServicioTipoUsoPK.numSolicitud=?").setParameter(0, tbSolicitudServicioTipoUsoPK.getNumSolicitud()).uniqueResult();
//        } catch (Exception e) {

  /// /            verlog.warn("AdministrarFactibilidadDAO-------->" + e.getMessage());
//            throw e;
//        }
//        return tbSolicitudServicioTipoUso;
//    }
  @Override
  public List<TbSolicitudServicioTipoUso> buscarTbSolicitudServicioTipoUso(Session s,
      Long numSolicitud) {
    String hql = """
      FROM TbSolicitudServicioTipoUso o
      WHERE o.tbSolicitudServicioTipoUsoPK.numSolicitud = :numSolicitud
      """;
    return s.createNamedQuery(hql, TbSolicitudServicioTipoUso.class)
        .setParameter("numSolicitud", numSolicitud)
        .getResultList();
  }

  @Override
  public FactibilidadNuevoServicio buscarInfoDocumentosInvolucradosFactibilidad(Session s,
      Long numFactibilidad) throws HibernateException {
    String sql = """
        SELECT * FROM sp_cat_getinfodocumentosinvolucradosdefactibilidad(:numFactibilidad)
        """;
    NativeQuery<FactibilidadNuevoServicio> query = s.createNativeQuery(sql, FactibilidadNuevoServicio.class);
    query.setParameter("numFactibilidad", numFactibilidad);

    return query.uniqueResultOptional().orElse(null);
  }

  @Override
  public TbFactibilidad buscarFactibilidadPorNumFactibilidad(Session s, Long numFactibilidad)
      throws HibernateException {
    return s.createNamedQuery("TbFactibilidad.findByNumFactibilidad", TbFactibilidad.class)
        .setParameter("numFactibilidad", numFactibilidad)
        .uniqueResultOptional()
        .orElse(null);
  }

  //-----------------------------------------------------------------------------
  TbFactibilidadFacadeLocal factibilidadFacadeLocal;

  public TbFactibilidadFacadeLocal getFactibilidadFacadeLocal() {
    return factibilidadFacadeLocal;
  }

  public void setFactibilidadFacadeLocal(TbFactibilidadFacadeLocal factibilidadFacadeLocal) {
    this.factibilidadFacadeLocal = factibilidadFacadeLocal;
  }

  private static Logger verlog = LoggerFactory.getLogger(AdministrarFactibilidadDAO.class);
}
