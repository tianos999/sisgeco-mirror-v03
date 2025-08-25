package comercial.dao.entity;

import comercial.entity.TbDistrito;
import comercial.entity.TbDistritoPK;
import comercial.entity.TbZona;
import java.util.List;
import org.hibernate.Session;
import org.springframework.stereotype.Repository;

@Repository
public class TbZonaFacade extends AbstractFacade<TbZona> implements TbZonaFacadeLocal {

  public TbZonaFacade() {
    super(TbZona.class);
  }

  @Override
  public List<TbZona> findAllByRegCod(Session s, int provcod, int distcod) throws Exception {
    List<TbZona> lista;
    lista = s.createQuery(
        "from TbZona o where o.tbDistrito.tbDistritoPK.idProvincia = :prov and o.tbDistrito.tbDistritoPK.idDistrito = :dist",
        TbZona.class).setParameter("prov", provcod).setParameter("dist", distcod).list();
    return lista;
  }
  
  @Override
  public boolean findExiste(Session s, Object id) {
	    List<TbZona> lista;
	    TbZona tbZona = (TbZona)id;
	    TbDistrito tbDistrito = tbZona.getTbDistrito();
	    TbDistritoPK tbDistritoPK = tbDistrito.getTbDistritoPK();
	    lista = s.createQuery(
	        "from TbZona o where o.tbDistrito.tbDistritoPK.idProvincia = :prov and o.tbDistrito.tbDistritoPK.idDistrito = :dist "
	        + "and o.idZona =:idzona1",
	        TbZona.class)
	    		.setParameter("prov",tbDistritoPK.getIdProvincia())
	    		.setParameter("dist", tbDistritoPK.getIdDistrito())
	    		.setParameter("idzona1", tbZona.getIdZona())
	    		.getResultList();
	    TbZona tbZonaResultado = new TbZona();
	    tbZonaResultado.setNumZona(0);
	    if(lista.size() > 0) {
	    	tbZonaResultado = lista.get(0);	
	    }
	    if(tbZonaResultado.getNumZona() > 0) {
			  return true;
		}
	    return false;
}
}
