/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package comercial.dao.entity;

import comercial.entity.TbObjetoTipo;
import java.util.List;
import org.hibernate.query.Query;
import org.hibernate.Session;
import pojo.ca_TableBeanBinding_ObjetoTipo;

public class TbObjetoFacade extends AbstractFacade<TbObjetoTipo> implements TbObjetoFacadeLocal {

    public TbObjetoFacade() {
        super(TbObjetoTipo.class);
    }

    @Override
    public List<TbObjetoTipo> buscarObjeto(Session s, String idTabla) throws RuntimeException {
        List<TbObjetoTipo> obj = null;
        obj = s.createQuery("from TbObjeto as o where  o.tbObjetoPK.idTabla= ?").setParameter(0, idTabla).list();
        return obj;
    }
    
    @Override
    public List<ca_TableBeanBinding_ObjetoTipo> buscaSituacionConexion(Session s,String nombreColumna) throws Exception {

        List<ca_TableBeanBinding_ObjetoTipo> lista = null;
        try{
            
            Query q=s.getNamedQuery("ca_TableBeanBinding_ObjetoTipo.getSituacionConexion")
                    .setParameter(0, nombreColumna);
            lista=q.list();
        }catch(Exception e){
            throw new Exception("ERROR****:AL CARGAR EJECUCIONES POR DIAMETRO"+e.getMessage());
        }
        return lista;
        
    }

    @Override
    public TbObjetoTipo buscarObjeto(Session s, String idTabla, String idObjeto) throws RuntimeException {
        TbObjetoTipo obj = null;
        List l = s.createQuery("from TbObjetoTipo as o"
                + " where o.tbObjetoTipoPK.idObjetoTipo =? "
                + " and o.tbObjetoTipoPK.idTablaTipo= ?").setParameter(0, idObjeto).setParameter(1, idTabla).list();
        if (l.size() > 0) {
            obj = (TbObjetoTipo) l.get(0);
        }
        return obj;
    }
}
