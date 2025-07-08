/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package comercial.dao.entity;

import comercial.entity.TbGrupo;
import java.util.List;
import org.hibernate.Session;
import org.hibernate.query.Query;

public class TbGrupoFacade extends AbstractFacade<TbGrupo> implements TbGrupoFacadeLocal {

    public TbGrupoFacade() {
        super(TbGrupo.class);
    }

    @Override
    public List<TbGrupo> findAll(Session s) {
        List<TbGrupo> lista = null;
        
        String hql = """
    		FROM TbGrupo g 
    		ORDER BY g.numGrupo""";
        
        Query cq = s.createNamedQuery(hql, TbGrupo.class);
        lista = cq.list();
        return lista;
    }

    @Override
    public List<TbGrupo> findAllByRegCod(Session s,int regcod) throws Exception {
        throw new UnsupportedOperationException("Not supported yet.");
    }
}
