/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package comercial.dao.entity;

import comercial.entity.TbCategoriaTasasConvenio;
import comercial.entity.TbCategoriaTasasConvenioPK;
import java.util.List;
import org.hibernate.Session;
import org.springframework.stereotype.Repository;
import org.springframework.stereotype.Service;

/**
 *
 * @author USUARIO
 */
@Repository
public class TbCategoriaTasasConvenioFacade extends AbstractFacade<TbCategoriaTasasConvenio> implements TbCategoriaTasasConvenioFacadeLocal {

    public TbCategoriaTasasConvenioFacade() {
        super(TbCategoriaTasasConvenio.class);
    }

  @Override
  public List<TbCategoriaTasasConvenio> findRange(int[] range) {
    return List.of();
  }

  @Override
    public TbCategoriaTasasConvenio buscar(Session s, TbCategoriaTasasConvenioPK tbCategoriaTasasConvenioPK) {
        TbCategoriaTasasConvenio categoriaTasasConvenio;
        categoriaTasasConvenio = find(s, tbCategoriaTasasConvenioPK);
        return categoriaTasasConvenio;
    }
}
