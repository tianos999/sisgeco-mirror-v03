package catastro.dao;

import comercial.dao.entity.TbDiametroEjecutorFacadeLocal;
import comercial.entity.TbDiametroEjecutor;
import java.util.List;
import org.hibernate.Session;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;
import pojo.entity.ca_TableBeanBinding_DiametroEjecucion;

/**
 *
 * @author luico
 */
@Repository
public class AdministrarDiametroEjecucionDAO implements AdministrarDiametroEjecucionDAOLocal {

  @Autowired
  TbDiametroEjecutorFacadeLocal tbDiametroEjecutorFacadeLocal;

  @Override
  public void insertarDiametroEjecucion(Session s, TbDiametroEjecutor diametroEjecutor)
      throws Exception {
    tbDiametroEjecutorFacadeLocal.create(s, diametroEjecutor);
  }

  @Override
  public void actualizarDiametroEjecucion(Session s, TbDiametroEjecutor diametroEjecutor)
      throws Exception {
    tbDiametroEjecutorFacadeLocal.edit(s, diametroEjecutor);
  }

  @Override
  public List<TbDiametroEjecutor> buscarListaDiametroEjecutor(Session s) {
    return tbDiametroEjecutorFacadeLocal.findAll(s);
  }

  @Override
  public List<TbDiametroEjecutor> buscarListaDiametroEjecutor_ProvDist(Session s, int id_provincia,
      int id_distrito) throws Exception {
    return tbDiametroEjecutorFacadeLocal.getListaDiametroEjecutor_ProvDist(s, id_provincia,
        id_distrito);
  }

  @Override
  public TbDiametroEjecutor buscarDiametroEjecutor(Session s, long idDiametroEjecutor) {
    return tbDiametroEjecutorFacadeLocal.find(s, idDiametroEjecutor);
  }

  @Override
  public List<ca_TableBeanBinding_DiametroEjecucion> buscarListaTodosDiametroEjecutor(Session s,
      int id_provincia, int id_distrito, long id_diamEjec) throws Exception {
    return tbDiametroEjecutorFacadeLocal.getListaTodosDiametroEjecutor(s, id_provincia, id_distrito,
        id_diamEjec);
  }

  public TbDiametroEjecutorFacadeLocal getTbDiametroEjecutorFacadeLocal() {
    return tbDiametroEjecutorFacadeLocal;
  }

  public void setTbDiametroEjecutorFacadeLocal(
      TbDiametroEjecutorFacadeLocal tbDiametroEjecutorFacadeLocal) {
    this.tbDiametroEjecutorFacadeLocal = tbDiametroEjecutorFacadeLocal;
  }
}
