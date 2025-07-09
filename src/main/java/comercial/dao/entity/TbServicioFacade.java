package comercial.dao.entity;

import comercial.entity.TbConceptos;
import comercial.entity.TbServicio;
import comercial.helper.Parametro;
import java.util.ArrayList;
import java.util.List;
import org.hibernate.Session;
import org.springframework.stereotype.Repository;
import to.TO_Servicio;

@Repository
public class TbServicioFacade extends AbstractFacade<TbServicio> implements TbServicioFacadeLocal {

  public TbServicioFacade() {
    super(TbServicio.class);
  }

  @Override
  public List<TbServicio> buscarServiciosSolicitudSimple(Session s) {
    String hql = """
            FROM TbServicio s
            WHERE s.flagSolicitudSimple = true
            ORDER BY s.numServicio
        """;
    return s.createQuery(hql, TbServicio.class).list();
  }

  @Override
  public List<TbServicio> buscarServiciosClaseSinCosto(Session s) {
    return buscarServiciosPorClaseActividad(s, Parametro.IdClaseActividadServ_SIN_COSTO);
  }

  @Override
  public List<TbServicio> buscarServiciosClaseConCosto(Session s) {
    return buscarServiciosPorClaseActividad(s, Parametro.IdClaseActividadServ_CON_COSTO);
  }

  @Override
  public List<TbServicio> buscarServiciosClaseColateral(Session s) {
    return buscarServiciosPorClaseActividad(s, Parametro.IdClaseActividadServ_COLATERAL);
  }

  @Override
  public List<TbServicio> buscarServiciosClaseActividad(Session s) {
    return buscarServiciosPorClaseActividad(s, Parametro.IdClaseActividadServ_ACTIVIDAD);
  }

  @Override
  public List<TbServicio> findRange(int[] range) {
    return List.of();
  }

  private List<TbServicio> buscarServiciosPorClaseActividad(Session s,
      Parametro idClaseActividadServ) {
    List<TbServicio> listaServicios;
    List<TbServicio> listaServiciosConceptosHabilitados = null;
    listaServicios = s.createNamedQuery("TbServicio.findByIdClaseActividadT", TbServicio.class)
        .setParameter("idClaseActividadT", idClaseActividadServ.getInt()).getResultList();
    if (listaServicios != null && !listaServicios.isEmpty()) {
      listaServiciosConceptosHabilitados = new ArrayList<>(1);
      for (TbServicio tbServicio : listaServicios) {
        if (tbServicio.getFlagHabilitado()) {
          TbConceptos tbConceptos = tbServicio.getTbConceptos();
          if (tbConceptos.isFlagHabilitado()) {//SOLO SERVICIOS QUE SU CONCEPTO ESTA HABILITADO
            listaServiciosConceptosHabilitados.add(tbServicio);
          }
        }
      }
    }
    return listaServiciosConceptosHabilitados;
  }

  @Override
  public List<TbServicio> buscarActividadesPorServicio(Session s, int numServicio) {
    List<TbServicio> servicios;
    servicios = s.createNamedQuery("TbServicio.findByIdServicioPadre", TbServicio.class)
        .setParameter("idServicioPadre", numServicio).getResultList();
    return servicios;
  }

  @Override
  public List<TbServicio> buscarActividadesPorServicioYTipoServicio(Session s, int numServicio,
      String idTipoServicioT) {
    List<TbServicio> servicios;
    servicios = s.createNamedQuery("TbServicio.findByIdServicioPadreAndTipoServicio",
            TbServicio.class).setParameter("idServicioPadre", numServicio)
        .setParameter("idTipoServicioT", idTipoServicioT).list();
    return servicios;
  }

  @Override
  public TbServicio buscarServicioComoConcepto(Session s, long idConcepto) {
    return this.buscarServicioComoConcepto(s, idConcepto,
        Parametro.IdClaseActividadServ_FACTURACION_COLATERAL.getInt());
  }

  private TbServicio buscarServicioComoConcepto(Session s, long idConcepto,
      Integer... clasesActividadServ) {
    String hql = """
            FROM TbServicio s
            WHERE s.tbConceptos.idConcepto = :idConcepto
            AND s.idClaseActividadT IN (:idClaseActividadT)
        """;
    return s.createQuery(hql, TbServicio.class).setParameter("idConcepto", idConcepto)
        .setParameterList("idClaseActividadT", clasesActividadServ).uniqueResult();
  }

  @Override
  public List<TbServicio> buscarServicios(Session s, Integer... numServicios) {
    return s.createNamedQuery("TbServicio.findByNumServicios", TbServicio.class)
        .setParameterList("numServicios", numServicios).getResultList();
  }

  @Override
  public TbConceptos obtenerConceptoDeServicio(Session s, Integer idServicio) {
    String hql = """
            select s.tbConceptos
            from TbServicio s
            where s.numServicio = :idServicio
        """;
    return s.createQuery(hql, TbConceptos.class).setParameter("idServicio", idServicio)
        .setMaxResults(1).uniqueResult();
  }

  @Override
  public List<TO_Servicio> obtenerServiciosParaComprobantePago(Session s) {
    //Se agrega IdClaseActividadServ_ACTIVIDAD 06/07/2021 a pedido de GC
    return obtenerServiciosPorClase(s, Parametro.IdClaseActividadServ_CON_COSTO.getInt(),
        Parametro.IdClaseActividadServ_COLATERAL.getInt(),
        Parametro.IdClaseActividadServ_FACTURACION_COLATERAL.getInt(),
        Parametro.IdClaseActividadServ_ACTIVIDAD.getInt());
  }

  @Override
  public List<TO_Servicio> obtenerServiciosPorClase(Session s, Integer... idsClaseActividadServ) {
    String hql = """
            select s.numServicio, s.descripcion, c.imponible
            from TbServicio s
            join s.tbConceptos c
            where s.idClaseActividadT in :clases
              and c.flagHabilitado = true
        """;

    List<Object[]> results = s.createQuery(hql, Object[].class)
        .setParameter("clases", List.of(idsClaseActividadServ)).getResultList();

    List<TO_Servicio> servicios = new ArrayList<>();
    for (Object[] row : results) {
      TO_Servicio servicio = new TO_Servicio();
      servicio.setId((Integer) row[0]);
      servicio.setDescripcion((String) row[1]);
      servicio.setImponible(Boolean.TRUE.equals(row[2]));
      servicios.add(servicio);
    }
    return servicios;
  }
}
