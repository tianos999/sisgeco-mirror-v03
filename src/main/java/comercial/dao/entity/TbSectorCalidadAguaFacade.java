package comercial.dao.entity;

import static helper.HibernateUtil.persistOrMerge;

import comercial.entity.TbSectorCalidadAgua;
import helper.Ses;

import java.util.List;
import org.hibernate.Session;
import org.hibernate.Transaction;
import org.springframework.stereotype.Repository;

@Repository
public class TbSectorCalidadAguaFacade extends AbstractFacade<TbSectorCalidadAgua> implements
    TbSectorCalidadAguaFacadeLocal {

  public TbSectorCalidadAguaFacade() {
    super(TbSectorCalidadAgua.class);
  }

  @Override
  public List<TbSectorCalidadAgua> findRange(int[] range) {
    return List.of();
  }

  @Override
  public List<TbSectorCalidadAgua> buscarSectorCalidadAgua(Session s, int idProvincia,
      int idDistrito) throws RuntimeException {
    String hql = """ 
        from TbSectorCalidadAgua sca
        where sca.tbDistrito.tbDistritoPK.idProvincia = :idProvincia
        and sca.tbDistrito.tbDistritoPK.idDistrito = :idDistrito""";
    
    return s.createQuery(hql, TbSectorCalidadAgua.class)
    	.setParameter("idProvincia", idProvincia)
        .setParameter("idDistrito", idDistrito)
        .getResultList();
  }

  @Override
  public List<TbSectorCalidadAgua> buscarSectorCalidadAgua(Session s, int idProvincia)
      throws RuntimeException {
    String hql = "from TbSectorCalidadAgua sca where sca.tbDistrito.tbDistritoPK.idProvincia = :idProvincia";
    return s.createQuery(hql, TbSectorCalidadAgua.class)
    	.setParameter("idProvincia", idProvincia)
        .getResultList();
  }

  @Override
  public List<TbSectorCalidadAgua> buscarSectorCalidadAgua(Session s) throws RuntimeException {
    String hql = "from TbSectorCalidadAgua";
    return s.createQuery(hql, TbSectorCalidadAgua.class).getResultList();
  }

  @Override
  public TbSectorCalidadAgua buscarSectorCalidadAguaByNumSector(Session s, int numSectorCalidadAgua)
      throws RuntimeException {
    String hql = "from TbSectorCalidadAgua sca where sca.idCorrSectorCalidadAgua = :numSector";
    return s.createQuery(hql, TbSectorCalidadAgua.class)
        .setParameter("numSector", numSectorCalidadAgua)
        .uniqueResult();
  }

  @Override
  public void guardarSectorCalidadAgua(Session s, TbSectorCalidadAgua tbSectorCalidadAgua) throws RuntimeException {
    
	Transaction tx = Ses.beginTransaction(s);
	persistOrMerge(s, tbSectorCalidadAgua);
    s.flush();
    
    if (tbSectorCalidadAgua.getNumSectorCalidadAguaSunass() == 0) {
      tbSectorCalidadAgua.setNumSectorCalidadAguaSunass(tbSectorCalidadAgua.getIdCorrSectorCalidadAgua());
      persistOrMerge(s, tbSectorCalidadAgua);
      s.flush();
    }
    
    tx.commit();
  }

}
