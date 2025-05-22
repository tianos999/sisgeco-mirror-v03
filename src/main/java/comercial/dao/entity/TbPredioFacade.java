/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package comercial.dao.entity;

import comercial.entity.TbPredio;
import java.util.ArrayList;
import java.util.List;
import org.hibernate.HibernateException;
import org.hibernate.Query;
import org.hibernate.Session;

/**
 *
 * @author USUARIO
 */
public class TbPredioFacade extends AbstractFacade<TbPredio> implements TbPredioFacadeLocal {
      
    public TbPredioFacade() {
        super(TbPredio.class);
    }

    @Override
    public void edit(Session s, TbPredio tbPredio) throws RuntimeException {
        s.update(tbPredio);
    }

    @Override
    public boolean verificarPredio_Disponible(Session s, int id_provincia, int id_distrito, int id_sector, int id_manzana, int id_lote, int id_subLote) {

        Query q = s.createSQLQuery("select count(*) from tb_predio where id_provincia=? and id_distrito=? and id_sector_comercial=? and id_manzana=? and lote=? and subLote=?").setInteger(0, id_provincia).setInteger(1, id_distrito).setInteger(2, id_sector).setInteger(3, id_manzana).setInteger(4, id_lote).setInteger(5, id_subLote);
        int num = Integer.parseInt(q.uniqueResult().toString());

        return (num == 0);//significa ke no se reipte el sublote
    }

    @Override
    public TbPredio buscarPredio(Session s, int id_provincia, int id_distrito, int id_sector, int id_manzana, int id_lote, int id_subLote) throws RuntimeException {

        List l1 = null;
        TbPredio obj = null;
        Query q = s.createQuery(" from TbPredio as o  where o.tbManzana.tbManzanaPK.idProvincia=? and o.tbManzana.tbManzanaPK.idDistrito=? and o.tbManzana.tbManzanaPK.idSectorComercial=? and o.tbManzana.tbManzanaPK.idManzana=? and o.lote=? and o.sublote=?").setInteger(0, id_provincia).setInteger(1, id_distrito).setInteger(2, id_sector).setInteger(3, id_manzana).setInteger(4, id_lote).setInteger(5, id_subLote);
        l1 = q.list();
        if (l1.size() > 0) {
            obj = (TbPredio) l1.get(0);
        }
        return obj;
    }

    @Override
    public List<TbPredio> buscarPredioCodiCatastral(Session s,
            int id_provincia,
            int id_distrito,
            int id_sector,
            int id_manzana,
            int id_lote,
            int id_subLote) {
        List<TbPredio> l1 = null;
        TbPredio obj = null;
        String cadenaSql = " from TbPredio as o  where  o.tbManzana.tbManzanaPK.idProvincia=? and o.tbManzana.tbManzanaPK.idDistrito=? and o.tbManzana.tbManzanaPK.idSectorComercial=? and o.tbManzana.tbManzanaPK.idManzana=? ";
        try {
            if (id_lote > 0) {
                cadenaSql = cadenaSql + " and o.lote=" + id_lote;
            }
            if (id_subLote > 0) {
                cadenaSql = cadenaSql + " and o.sublote=" + id_subLote;
            }
            Query q = s.createQuery(cadenaSql).setInteger(0, id_provincia).setInteger(1, id_distrito).setInteger(2, id_sector).setInteger(3, id_manzana);
            l1 = q.list();

        } catch (Exception e) {
        }
        return l1;
    }

    @Override
    public List<TbPredio> buscarPrediobyDireccion(Session s, String direccion) {
        List<TbPredio> l1 = null;
        try {
//            DetachedCriteria criteria = DetachedCriteria.forClass(TbPredio.class);
//            criteria.add(Restrictions.ilike("direccionPredioConjunta", "%"+direccion.trim()+"%"));
//            l1=super.getHibernateTemplate().findByCriteria(criteria); 
            l1 = s.createQuery("from TbPredio as o where o.direccionPredioConjunta ilike %?% ").setString(0, direccion).list();
        } catch (Exception e) {
        }
        return l1;
    }

    @Override
    public void actualizarPredioConFactilidad(Session s, long numPredio, long numFactibilidad) throws HibernateException {
        Query query = s.createSQLQuery("update tb_predio set num_factibilidad = ? where num_predio = ?").setLong(0, numFactibilidad).setLong(1, numPredio);
        int executeUpdate = query.executeUpdate();
    }

    @Override
    public List<TbPredio> buscarPrediobyDireccion_ProvDist(Session s, String direccion, int idProvincia,
            int idDistrito) throws Exception{
        List<TbPredio> l1 = new ArrayList<TbPredio>();
        try {
            //DetachedCriteria criteria = DetachedCriteria.forClass(TbPredio.class);            
            if (idProvincia > 0) {
                if (idDistrito > 0) {
                    l1 = s.createQuery("from TbPredio as o where o.tbManzana.tbManzanaPK.idProvincia=? and o.tbManzana.tbManzanaPK.idDistrito=? and o.direccionPredioConjunta like upper(?)").setInteger(0, idProvincia).setInteger(1, idDistrito).setString(2, "%"+direccion+"%").list();
                    //  criteria.add(Expression.eq("tbManzana.tbManzanaPK.idDistrito", idDistrito));
                }else{
                    l1 = s.createQuery("from TbPredio as o where o.tbManzana.tbManzanaPK.idProvincia=?  and o.direccionPredioConjunta like upper(?)").setInteger(0, idProvincia).setString(1, "%"+direccion+"%").list();
                }
            } else {
                l1 = s.createQuery("from TbPredio as o where  o.direccionPredioConjunta like upper(?)").setString(0, "%"+direccion+"%").list();
            }

        } catch (Exception e) {
            verlog.warn(e.toString());
            throw e;
        }
        return l1;
    }    
    
    @Override
    public boolean verificarPrediosConNumFactibilidad(Session s, Long numFactibilidad) {

        Query q = s.createSQLQuery("select count(num_factibilidad) from tb_predio where num_factibilidad=?").setLong(0, numFactibilidad);
        long num = Long.parseLong(q.uniqueResult().toString());


        return (num == 0);//significa ke no se reipte el sublote
    }
}
