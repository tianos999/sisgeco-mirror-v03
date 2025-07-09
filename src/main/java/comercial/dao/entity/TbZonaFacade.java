/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */

package comercial.dao.entity;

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
}
