/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package comercial.dao.entity;

import comercial.entity.TbDiametroEjecutor;
import java.util.List;
import jakarta.ejb.Stateless;
import org.hibernate.query.Query;
import org.springframework.stereotype.Repository;
import org.hibernate.Session;
import pojo.entity.ca_TableBeanBinding_DiametroEjecucion;

/**
 *
 * @author luico
 */
@Stateless
@Repository
public class TbDiametroEjecutorFacade extends AbstractFacade<TbDiametroEjecutor> implements TbDiametroEjecutorFacadeLocal {

    public TbDiametroEjecutorFacade() {
    super(TbDiametroEjecutor.class);
    }
    
    @Override
    public List<TbDiametroEjecutor> getListaDiametroEjecutor_ProvDist(Session s,int id_provincia,int id_distrito)throws Exception{
        List<TbDiametroEjecutor>lista =null;
        try{
          
          String hql = """
                  from TbDiametroEjecutor as o 
                  where o.tbDistrito.tbDistritoPK.idProvincia = :id_provincia 
                  and o.tbDistrito.tbDistritoPK.idDistrito = :id_distrito""";
         
            Query<TbDiametroEjecutor> q=s.createQuery(hql, TbDiametroEjecutor.class)
                    .setParameter("id_provincia", id_provincia)
                    .setParameter("id_distrito", id_distrito);
            
            lista = q.list();
        }catch(Exception e){
            throw new Exception("ERROR****:AL CARGAR EJECUCIONES POR DIAMETRO"+e.getMessage());
        }
        
        return lista;
    }
    
    @Override
    public List<ca_TableBeanBinding_DiametroEjecucion> getListaTodosDiametroEjecutor(Session s,int id_provincia,int id_distrito,long id_diamEjec)throws Exception{
        List<ca_TableBeanBinding_DiametroEjecucion>lista =null;
        try{
            
            Query q=s.createNamedQuery("ca_TableBeanBinding_DiametroEjecucion.getDiameEjec", ca_TableBeanBinding_DiametroEjecucion.class)
                        .setParameter("id_provincia", id_provincia)
                        .setParameter("id_distrito", id_distrito)
                        .setParameter("id_diamEjec", id_diamEjec);
            lista = q.list();
        }catch(Exception e){
            throw new Exception("ERROR****:AL CARGAR EJECUCIONES POR DIAMETRO"+e.getMessage());
        }
        
        return lista;
    }

	@Override
	public List<TbDiametroEjecutor> findRange(int[] range) {
		// TODO Auto-generated method stub
		return null;
	}
    
}
