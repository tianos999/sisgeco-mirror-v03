package catastro.facade;

import catastro.business.BussinessDiametroEjecucionLocal;
import comercial.entity.TbDiametroEjecutor;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import pojo.entity.ca_TableBeanBinding_DiametroEjecucion;

@Service
public class FacadeDiametroEjecucion implements FacadeDiametroEjecucionLocal {

  private final BussinessDiametroEjecucionLocal bussinessDiametroEjecucionLocal;

  @Autowired
  public FacadeDiametroEjecucion(BussinessDiametroEjecucionLocal bussinessDiametroEjecucionLocal) {
    this.bussinessDiametroEjecucionLocal = bussinessDiametroEjecucionLocal;
  }

  @Override
  public void insertarDiametroEjecucion(TbDiametroEjecutor diametroEjecutor) throws Exception {
    bussinessDiametroEjecucionLocal.insertarDiametroEjecucion(diametroEjecutor);
  }

  @Override
  public void actualizarDiametroEjecucion(TbDiametroEjecutor diametroEjecutor) throws Exception {
    bussinessDiametroEjecucionLocal.actualizarDiametroEjecucion(diametroEjecutor);
  }

  @Override
  public void darBajaDiametroEjecucion(TbDiametroEjecutor diametroEjecutor) throws Exception {
    bussinessDiametroEjecucionLocal.actualizarDiametroEjecucion(diametroEjecutor);
  }

  @Override
  public List<TbDiametroEjecutor> getListaDiametroEjecutor() {
    return bussinessDiametroEjecucionLocal.getListaDiametroEjecutor();
  }

  @Override
  public List<TbDiametroEjecutor> getListaDiametroEjecutor_ProvDist(int id_provincia,
      int id_distrito) throws Exception {
    return bussinessDiametroEjecucionLocal.getListaDiametroEjecutor_ProvDist(id_provincia,
        id_distrito);
  }

  @Override
  public TbDiametroEjecutor buscarDiametroEjecutor(long idDiametroEjecutor) {
    return bussinessDiametroEjecucionLocal.buscarDiametroEjecutor(idDiametroEjecutor);
  }

  @Override
  public List<ca_TableBeanBinding_DiametroEjecucion> getListaTodosDiametroEjecutor(int id_provincia,
      int id_distrito, long id_diamEjec) throws Exception {
    return bussinessDiametroEjecucionLocal.getListaTodosDiametroEjecutor(id_provincia, id_distrito,
        id_diamEjec);
  }

  @Override
  public List<ca_TableBeanBinding_DiametroEjecucion> getListaTodosDiametroEjecutor()
      throws Exception {
    return bussinessDiametroEjecucionLocal.getListaTodosDiametroEjecutor(-1, -1, -1);
  }
}