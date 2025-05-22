/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package comercial.dao.entity;

import comercial.entity.TbCategoriaTasasConvenio;
import comercial.entity.TbCategoriaTasasConvenioPK;
import org.hibernate.Session;

/**
 *
 * @author USUARIO
 */
public class TbCategoriaTasasConvenioFacade extends AbstractFacade<TbCategoriaTasasConvenio> implements TbCategoriaTasasConvenioFacadeLocal {

    public TbCategoriaTasasConvenioFacade() {
        super(TbCategoriaTasasConvenio.class);
    }

    @Override
    public TbCategoriaTasasConvenio buscar(Session s, TbCategoriaTasasConvenioPK tbCategoriaTasasConvenioPK) {
        TbCategoriaTasasConvenio categoriaTasasConvenio;
        categoriaTasasConvenio = find(s, tbCategoriaTasasConvenioPK);
        return categoriaTasasConvenio;
    }
}
