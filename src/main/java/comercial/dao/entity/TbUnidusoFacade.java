/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package comercial.dao.entity;

import comercial.entity.TbUnidadUso;
import java.util.List;
import org.hibernate.FetchMode;
import org.hibernate.Session;
import org.hibernate.Transaction;
import org.hibernate.criterion.Expression;

public class TbUnidusoFacade extends AbstractFacade<TbUnidadUso> implements TbUnidusoFacadeLocal {

    public TbUnidusoFacade() {
        super(TbUnidadUso.class);
    }
   
    @Override
    public List<TbUnidadUso> findUnidUsobyNumInscri(Session s, Long numInscrip )throws Exception {
         List<TbUnidadUso> lista = null;
        try {
            lista=s.createQuery("from TbUnidadUso as o where o.tbSuministro.numInscripcion=?").setLong(0, numInscrip).list();
        } catch (Exception e) {
            throw e;
        }
        return lista;

    }
    @Override
    public TbUnidadUso findUnidUsobyNumInscriAndNumUnidad(Session s, Long numInscrip,Long numUnidad )throws Exception {
         TbUnidadUso tbUnidadUso = null;
        try {
            tbUnidadUso=(TbUnidadUso)s.createQuery("from TbUnidadUso as o where o.tbUnidadUsoPK.numInscripcion=? and o.tbUnidadUsoPK.numUnidadUso=?").setLong(0, numInscrip).setLong(1, numUnidad).uniqueResult();
        } catch (Exception e) {
            throw e;
        }
        return tbUnidadUso;

    }
    @Override
    public void guardarOrUpdate(Session s,TbUnidadUso tbUniduso)throws Exception {
        Transaction tx = null;
        try {            
            tx = s.beginTransaction();
            s.saveOrUpdate(tbUniduso);
            tx.commit();
        } catch (Exception e) {
            if (tx != null) {
                tx.rollback();
            }                        
            throw e;
        }
    }
    @Override
    public List<TbUnidadUso> buscarUnidadUsoPorNumInscripcion_DC(Session s, long num_inscripcion) throws RuntimeException{
        List<TbUnidadUso> listaUnidadUso = null;
        try {
            listaUnidadUso = s.createCriteria(TbUnidadUso.class).setFetchMode("tbSuministro", FetchMode.JOIN).setFetchMode("tbCategoria", FetchMode.JOIN).add(Expression.eq("tbSuministro.numInscripcion", num_inscripcion)).list();
        } catch (RuntimeException e) {            
            throw e;
        }
        return listaUnidadUso;
    }
}
