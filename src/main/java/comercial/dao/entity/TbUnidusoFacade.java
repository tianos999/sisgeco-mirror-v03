package comercial.dao.entity;

import comercial.entity.TbUnidadUso;
import java.util.List;
import org.hibernate.Session;
import org.hibernate.Transaction;
import org.springframework.stereotype.Repository;

@Repository
public class TbUnidusoFacade extends AbstractFacade<TbUnidadUso> implements TbUnidusoFacadeLocal {

    public TbUnidusoFacade() {
        super(TbUnidadUso.class);
    }
   
    @Override
    public List<TbUnidadUso> findUnidUsobyNumInscri(Session s, Long numInscrip )throws Exception {
         List<TbUnidadUso> lista = null;
        try {
            lista=s.createQuery("from TbUnidadUso as o where o.tbSuministro.numInscripcion = :numInscrip", TbUnidadUso.class)
        		.setParameter("numInscrip", numInscrip)
        		.list();
        } catch (Exception e) {
            throw e;
        }
        return lista;
    }
    
    @Override
    public TbUnidadUso findUnidUsobyNumInscriAndNumUnidad(Session s, Long numInscrip,Long numUnidad )throws Exception {
         TbUnidadUso tbUnidadUso = null;
        try {
        	
        	String hql = """
    			from TbUnidadUso as o 
    			where o.tbUnidadUsoPK.numInscripcion = :numInscrip 
    			and o.tbUnidadUsoPK.numUnidadUso = :numUnidad
    			""";
        	
            tbUnidadUso = s.createQuery(hql, TbUnidadUso.class)
        		.setParameter("numInscrip", numInscrip)
        		.setParameter("numUnidad", numUnidad)
        		.uniqueResult();
            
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
        	
        	String hql = """
				from TbUnidadUso t
				inner join t.tbSuministro tbSuministro
				where tbSuministro.numInscripcion = :tbSuministro.numInscripcion
    			""";
        	
            listaUnidadUso = s.createNamedQuery(hql, TbUnidadUso.class)
        		//.setFetchMode("tbSuministro", FetchMode.JOIN) // TODO JAFETH
        		//.setFetchMode("tbCategoria", FetchMode.JOIN)
        		.setParameter("tbSuministro.numInscripcion", num_inscripcion)
        		.list();
            
        } catch (RuntimeException e) {
            throw e;
        }
        return listaUnidadUso;
    }
}
