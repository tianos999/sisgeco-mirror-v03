package comercial.dao.entity;

import comercial.entity.TbTipoReclamoProblema;
import comercial.helper.Parametro;
import java.util.List;
import org.hibernate.Session;
import org.hibernate.query.Query;
import org.springframework.stereotype.Repository;

@Repository
public class TbTipoReclamoProblemaFacade extends AbstractFacade<TbTipoReclamoProblema> implements
    TbTipoReclamoProblemaFacadeLocal {

  public TbTipoReclamoProblemaFacade() {
    super(TbTipoReclamoProblema.class);
  }

  @Override //OPERACIONAL PARTICULAR(3 old form)(1 new)
  public List<TbTipoReclamoProblema> getListaTipoReclamoProblemaParticularOperacional(Session s) {
    try {
      //lista = session.createCriteria(TbTipoPagoRecibo.class).addOrder(Order.asc("idCorrTipoPagoRecibo")).list();
      Query<TbTipoReclamoProblema> consulta = s.createQuery(
              "FROM TbTipoReclamoProblema as tpr where tpr.flagEsProblema= :flagEsProblema and  tpr.idTipoReclamoT= :idTipoReclamoT",
              TbTipoReclamoProblema.class)
          .setParameter("flagEsProblema", true)
          .setParameter("idTipoReclamoT",
              Parametro.IdTipoProblemaReclamo_OPERACIONALPARTICULAR.getVal());
      return consulta.getResultList();
    } catch (Exception e) {
      verlog.warn(
          "TbTipoReclamoProblemaFacade, getListaTipoReclamoProblemaParticularOperacional-------->{}",
          e.getMessage());
      throw e;
    }
  }

  @Override //COMERCIAL-PARTICULAR NRF(1 old form)(2 new)
  public List<TbTipoReclamoProblema> getListaTipoReclamoProblemaParticularComercialNRF(Session s) {
    try {
      Query<TbTipoReclamoProblema> consulta = s.createQuery(
              "FROM TbTipoReclamoProblema as tpr where tpr.flagEsProblema=? and  tpr.idTipoReclamoT =?",
              TbTipoReclamoProblema.class)
          .setParameter(0, true)
          .setParameter(1, Parametro.IdTipoProblemaReclamo_COMERCIAL_PARTICULAR_NRF.getVal());
      return consulta.getResultList();
    } catch (Exception e) {
      verlog.warn(
          "TbTipoReclamoProblemaFacade, getListaTipoReclamoProblemaParticularComercialNRF-------->{}",
          e.getMessage());
      throw e;
    }
  }

  @Override //OPERACIONAL-GENERAL(4 old form)(3 new)
  public List<TbTipoReclamoProblema> getListaTipoReclamoProblemaOperacionalGeneral(Session s)
      throws Exception {
    try {
      //lista = session.createCriteria(TbTipoPagoRecibo.class).addOrder(Order.asc("idCorrTipoPagoRecibo")).list();
      Query<TbTipoReclamoProblema> consulta = s.createQuery(
              "FROM TbTipoReclamoProblema as tpr where tpr.flagEsProblema =:flagEsProblema and  tpr.idTipoReclamoT =:idTipoReclamoT",
              TbTipoReclamoProblema.class)
          .setParameter("flagEsProblema", true)
          .setParameter("idTipoReclamoT",
              Parametro.IdTipoProblemaReclamo_OPERACIONALGENERAL.getVal());
      return consulta.getResultList();
    } catch (Exception e) {
      verlog.warn(
          "TbTipoReclamoProblemaFacade, getListaTipoReclamoProblemaOperacionalGeneral-------->{}",
          e.getMessage());
      throw e;
    }
  }

  @Override //COMERCIAL-GENERAL NRF(2 old form)(4 new)
  public List<TbTipoReclamoProblema> getListaTipoReclamoProblemaGeneralComercialNRF(Session s) {
    try {
      //lista = session.createCriteria(TbTipoPagoRecibo.class).addOrder(Order.asc("idCorrTipoPagoRecibo")).list();
      Query<TbTipoReclamoProblema> consulta = s.createQuery(
              "FROM TbTipoReclamoProblema as tpr where tpr.flagEsProblema= :flagEsProblema and  tpr.idTipoReclamoT = :idTipoReclamoT",
              TbTipoReclamoProblema.class)
          .setParameter("flagEsProblema", true)
          .setParameter("idTipoReclamoT",
              Parametro.IdTipoProblemaReclamo_COMERCIAL_GENERAL_NRF.getVal());
      return consulta.getResultList();
    } catch (Exception e) {
      verlog.warn(
          "TbTipoReclamoProblemaFacade, getListaTipoReclamoProblemaGeneralComercialNRF-------->{}",
          e.getMessage());
      throw e;
    }
  }

  @Override
  public List<TbTipoReclamoProblema> getListaProblema(Session s) throws Exception {
    try {
      Query<TbTipoReclamoProblema> consulta = s.createQuery(
              "FROM TbTipoReclamoProblema as tpr where tpr.flagEsProblema=? order by tpr.idCorrTipoReclamoProblema",
              TbTipoReclamoProblema.class)
          .setParameter(0, true);
      return consulta.getResultList();
    } catch (Exception e) {
      verlog.warn("TbTipoReclamoProblemaFacade, getListaTipoProblema------->{}", e.getMessage());
      throw e;
    }
  }

  @Override
  public List<TbTipoReclamoProblema> getListaProblemasGenerales(Session s) {
    try {
      Query<TbTipoReclamoProblema> consulta = s.createQuery(
              "FROM TbTipoReclamoProblema as tpr where tpr.flagEsProblema= :flagEsProblema and  tpr.idTipoProblemaT in (:operacional,:comercialNrf,:comercialRf)",
              TbTipoReclamoProblema.class)
          .setParameter("flagEsProblema", true)
          .setParameter("operacional", Parametro.IdTipoProblema_GENERAL_OPERACIONAL.getVal())
          .setParameter("comercialNrf", Parametro.IdTipoProblema_GENERAL_COMERCIAL_NRF.getVal())
          .setParameter("comercialRf", Parametro.IdTipoProblema_GENERAL_COMERCIAL_RF.getVal());
      return consulta.getResultList();
    } catch (Exception e) {
      verlog.warn("TbTipoReclamoProblemaFacade, getListaProblemasGenerales-------->{}",
          e.getMessage());
      throw e;
    }
  }

  @Override
  public List<TbTipoReclamoProblema> getListaProblemasParticulares(Session s) {
    try {
      Query<TbTipoReclamoProblema> consulta = s.createQuery(
              "FROM TbTipoReclamoProblema as tpr where tpr.flagEsProblema= :flagEsProblema and  tpr.idTipoProblemaT in (:operacional, :comercialNrf)",
              TbTipoReclamoProblema.class)
          .setParameter("flagEsProblema", true)
          .setParameter("operacional", Parametro.IdTipoProblema_PARTICULAR_OPERACIONAL.getVal())
          .setParameter("comercialNrf", Parametro.IdTipoProblema_PARTICULAR_COMERCIAL_NRF.getVal());

      return consulta.getResultList();
    } catch (Exception e) {
      verlog.warn("TbTipoReclamoProblemaFacade, getListaProblemasParticulares-------->{}",
          e.getMessage());
      throw e;
    }
  }

  @Override //
  public List<TbTipoReclamoProblema> getListaTipoReclamoComercialRelativoFacturacion(Session s)
      throws Exception {
    try {
      Query<TbTipoReclamoProblema> consulta = s.createQuery(
              "FROM TbTipoReclamoProblema as tpr where tpr.flagEsReclamo= :flagEsReclamo and  tpr.idTipoReclamoT = :idTipoReclamoT",
              TbTipoReclamoProblema.class)
          .setParameter("flagEsReclamo", true)
          .setParameter("idTipoReclamoT", Parametro.IdTipoProblemaReclamo_COMERCIAL_RF.getVal());

      return consulta.getResultList();
    } catch (Exception e) {
      verlog.warn(
          "TbTipoReclamoProblemaFacade, getListaTipoReclamoComercialRelativoFacturacion-------->{}",
          e.getMessage());
      throw e;
    }
  }

  @Override
  public List<TbTipoReclamoProblema> getListaTipoReclamoComercialParticularNoRelativoFacturacion(
      Session s) throws Exception {
    try {
      Query<TbTipoReclamoProblema> consulta = s.createQuery(
              "FROM TbTipoReclamoProblema as tpr where tpr.flagEsReclamo= :flagEsReclamo and  tpr.idTipoReclamoT = :idTipoReclamoT",
              TbTipoReclamoProblema.class)
          .setParameter("flagEsReclamo", true)
          .setParameter("idTipoReclamoT",
              Parametro.IdTipoProblemaReclamo_COMERCIAL_PARTICULAR_NRF.getVal());
      return consulta.getResultList();
    } catch (Exception e) {
      verlog.warn(
          "TbTipoReclamoProblemaFacade, getListaTipoReclamoComercialParticularNoRelativoFacturacion-------->{}",
          e.getMessage());
      throw e;
    }
  }

  @Override
  public TbTipoReclamoProblema getTbTipoReclamoProblema(Session s, Long idCorrTipoReclamoProblema)
      throws Exception {
    //boolean requiereNumInscripcion = false;
    try {
      //lista = session.createCriteria(TbTipoPagoRecibo.class).addOrder(Order.asc("idCorrTipoPagoRecibo")).list();
      Query<TbTipoReclamoProblema> consulta = s.createQuery(
              "FROM TbTipoReclamoProblema as tpr where tpr.idCorrTipoReclamoProblema= :idCorrTipoReclamoProblema",
              TbTipoReclamoProblema.class)
          .setParameter("idCorrTipoReclamoProblema", idCorrTipoReclamoProblema);
      return consulta.uniqueResult();
    } catch (Exception e) {
      verlog.warn("TbTipoReclamoProblemaFacade, getTbTipoReclamoProblema-------->{}",
          e.getMessage());
      throw e;
    }
  }

  @Override
  public List<TbTipoReclamoProblema> getListaTipoReclamoRelativoVMA(Session s) throws Exception {
    try {
      Query<TbTipoReclamoProblema> consulta = s.createQuery(
              "FROM TbTipoReclamoProblema as tpr where tpr.flagEsReclamo= :flagEsReclamo and  tpr.idTipoReclamoT = :idTipoReclamoT order by tpr.abreviaturaSunass",
              TbTipoReclamoProblema.class)
          .setParameter("flagEsReclamo", true)
          .setParameter("idTipoReclamoT", Parametro.IdTipoProblemaReclamo_RELATIVO_VMA.getVal());
      return consulta.getResultList();
    } catch (Exception e) {
      verlog.warn("TbTipoReclamoProblemaFacade, getListaTipoReclamoRelativoVMA-------->{}",
          e.getMessage());
      throw e;
    }
  }

  /*METODOS CON NUEVA CLASIFICACION*/
  @Override
  public List<TbTipoReclamoProblema> getListaReclamoProblemaPorTipo(Session s, int reclamoProblema,
      String idTipoReclamoProblema, String idTipoReclamoProblemaAdicional) throws Exception {
    List<TbTipoReclamoProblema> lista = null; //1: RECLAMO, 2: PROBLEMA 3: TODOS LOS RECLAMOS 4: TODOS LOS PROBLEMAS
    String flagEsReclamoProblema;
    String idTipoReclamoProblemaT;
    Query<TbTipoReclamoProblema> consulta;
    try {
      flagEsReclamoProblema = (reclamoProblema == Parametro.ReclamoProblema_RECLAMO.getInt()
          || reclamoProblema == Parametro.ReclamoProblema_RECLAMO_TODOS.getInt())
          ? "tpr.flagEsReclamo = true and tpr.flagHabilitado = true"
          : ((reclamoProblema == Parametro.ReclamoProblema_PROBLEMA.getInt()
              || reclamoProblema == Parametro.ReclamoProblema_PROBLEMA_TODOS.getInt())
              ? "tpr.flagEsProblema = true and tpr.flagHabilitado = true" : "");
      idTipoReclamoProblemaT =
          (reclamoProblema == Parametro.ReclamoProblema_RECLAMO.getInt()) ? "tpr.idTipoReclamoT"
              : ((reclamoProblema == Parametro.ReclamoProblema_PROBLEMA.getInt())
                  ? "tpr.idTipoProblemaT" : "");
      if (reclamoProblema == Parametro.ReclamoProblema_RECLAMO_TODOS.getInt()
          || reclamoProblema == Parametro.ReclamoProblema_PROBLEMA_TODOS.getInt()) {
        consulta = s.createQuery("FROM TbTipoReclamoProblema as tpr where " + flagEsReclamoProblema
            + " order by tpr.idCorrTipoReclamoProblema", TbTipoReclamoProblema.class);
      } else {
        idTipoReclamoProblemaAdicional =
            idTipoReclamoProblemaAdicional == null ? idTipoReclamoProblema
                : idTipoReclamoProblemaAdicional;
        consulta = s.createQuery(
                "FROM TbTipoReclamoProblema as tpr where " + flagEsReclamoProblema + " and "
                    + idTipoReclamoProblemaT
                    + " in (:idTipoReclamoProblema, :idTipoReclamoProblemaAdicional) order by tpr.idCorrTipoReclamoProblema",
                TbTipoReclamoProblema.class)
            .setParameter("idTipoReclamoProblema", idTipoReclamoProblema)
            .setParameter("idTipoReclamoProblemaAdicional", idTipoReclamoProblemaAdicional);
      }

      if (consulta.list() != null) {
        lista = consulta.list();
      }
    } catch (Exception e) {
      verlog.warn("getListaReclamoProblemaPorTipo-------->{}", e.getMessage());
      throw e;
    }

    return lista;
  }

  @Override
  public List<TbTipoReclamoProblema> getListaReclamoProblemaPorClase(Session s, int reclamoProblema,
      String idClaseReclamoProblema) {
    String flagEsReclamoProblema;
    String idTipoReclamoProblemaT;
    try {
      flagEsReclamoProblema =
          (reclamoProblema == Parametro.ReclamoProblema_RECLAMO.getInt()) ? "flagEsReclamo"
              : ((reclamoProblema == Parametro.ReclamoProblema_PROBLEMA.getInt()) ? "flagEsProblema"
                  : "");
      idTipoReclamoProblemaT =
          (reclamoProblema == Parametro.ReclamoProblema_RECLAMO.getInt()) ? "idClaseReclamoT"
              : ((reclamoProblema == Parametro.ReclamoProblema_PROBLEMA.getInt())
                  ? "idClaseProblemaT" : "");

      String hql = """
            FROM TbTipoReclamoProblema tpr
            WHERE tpr.%s = :flag
            AND tpr.%s = :idClase
            ORDER BY tpr.idCorrTipoReclamoProblema
          """.formatted(flagEsReclamoProblema, idTipoReclamoProblemaT);

      Query<TbTipoReclamoProblema> consulta = s.createQuery(hql, TbTipoReclamoProblema.class)
          .setParameter("flag", true)
          .setParameter("idClase", idClaseReclamoProblema);

      return consulta.list();
    } catch (Exception e) {
      verlog.warn("getListaReclamoProblemaPorClase-------->{}", e.getMessage());
      throw e;
    }
  }

}
