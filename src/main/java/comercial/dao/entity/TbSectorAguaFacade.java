package comercial.dao.entity;

import comercial.entity.TbDistrito;
import comercial.entity.TbDistritoPK;
import comercial.entity.TbSectorAgua;
import comercial.entity.TbSectorAguaPK;
import comercial.entity.TbZona;
import jakarta.persistence.Basic;
import jakarta.persistence.Column;

import java.util.List;
import org.hibernate.Session;
import org.springframework.stereotype.Repository;

@Repository
public class TbSectorAguaFacade extends AbstractFacade<TbSectorAgua> implements
    TbSectorAguaFacadeLocal {

  public TbSectorAguaFacade() {
    super(TbSectorAgua.class);
  }

  @Override
  public boolean findExiste(Session s, Object id) {
	    List<TbSectorAgua> lista;
	    TbSectorAguaPK tbSectorAguaPK = (TbSectorAguaPK)id;
	    int numSectorAgua = tbSectorAguaPK.getNumSectorAgua();
	    int idProvincia = tbSectorAguaPK.getIdProvincia();
	    int idDistrito = tbSectorAguaPK.getIdDistrito();
	    lista = s.createNamedQuery("TbSectorAgua.findByNumSectorAndProvinciaAndDistrito",
	        TbSectorAgua.class)
	    		.setParameter("numSectorAgua",tbSectorAguaPK.getNumSectorAgua())
	    		.setParameter("idProvincia", tbSectorAguaPK.getIdProvincia())
	    		.setParameter("idDistrito", tbSectorAguaPK.getIdDistrito())
	    		.getResultList();
	    TbSectorAgua tbSectorAguaResultado = new TbSectorAgua();
	    if(lista.size() > 0) {
	    	tbSectorAguaResultado = lista.get(0);	
	    	if(tbSectorAguaResultado.getTbSectorAguaPK().getNumSectorAgua() > 0) {
		    	return true;
			}
	    }
	    return false;
}
  
  @Override
  public List<TbSectorAgua> buscarSectorAgua(Session s, int idProvincia, int idDistrito)
      throws RuntimeException {
    String hql = """
        from TbSectorAgua sa
        join fetch sa.tbDistrito d
        where sa.tbSectorAguaPK.idProvincia = :provincia
        and sa.tbSectorAguaPK.idDistrito = :distrito
        """;
    return s.createQuery(hql, TbSectorAgua.class).setParameter("provincia", idProvincia)
        .setParameter("distrito", idDistrito).getResultList();
  }

  @Override
  public List<TbSectorAgua> buscarSectorAgua(Session s, int idProvincia) throws RuntimeException {
    String hql = """ 
            from TbSectorAgua sa
            join fetch sa.tbDistrito d
            where sa.tbSectorAguaPK.idProvincia = :provincia
        """;
    return s.createQuery(hql, TbSectorAgua.class).setParameter("provincia", idProvincia)
        .getResultList();
  }

  @Override
  public List<TbSectorAgua> buscarSectorAgua(Session s) throws RuntimeException {
    String hql = "from TbSectorAgua sa join fetch sa.tbDistrito";
    return s.createQuery(hql, TbSectorAgua.class).getResultList();
  }

  @Override
  public List<TbSectorAgua> findRange(int[] range) {
    return List.of();
  }

  @Override
  public TbSectorAgua buscarSectorAgua(Session s, int idProvincia, int idDistrito,
      int numSectorAgua) throws RuntimeException {
    String hql = """ 
        from TbSectorAgua sa
        join fetch sa.tbDistrito
        where sa.tbSectorAguaPK.idProvincia = :idProvincia
        and sa.tbSectorAguaPK.idDistrito = :idDistrito
        and sa.tbSectorAguaPK.numSectorAgua = :numSectorAgua
        """;
    return s.createQuery(hql, TbSectorAgua.class).setParameter("idProvincia", idProvincia)
        .setParameter("idDistrito", idDistrito).setParameter("numSectorAgua", numSectorAgua)
        .uniqueResult();
  }

  @Override
  public List<TbSectorAgua> buscarSectorAguaBySectorCalidad(Session s, int idSectorCalidadAgua)
      throws RuntimeException {
    String hql = """
        from TbSectorAgua sa
        where sa.tbSectorCalidadAgua.idCorrSectorCalidadAgua = :idSectorCalidadAgua
        order by sa.tbSectorAguaPK.numSectorAgua asc
        """;
    return s.createQuery(hql, TbSectorAgua.class)
        .setParameter("idSectorCalidadAgua", idSectorCalidadAgua).getResultList();
  }

}
