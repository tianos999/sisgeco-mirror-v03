package comercial.dao.entity;

import comercial.entity.TbPruebaContrastacion;
import org.hibernate.Session;
import org.hibernate.query.Query;
import org.springframework.stereotype.Repository;

@Repository
public class TbPruebaContrastacionFacade extends AbstractFacade<TbPruebaContrastacion> implements TbPruebaContrastacionFacadeLocal {

    public TbPruebaContrastacionFacade() {
        super(TbPruebaContrastacion.class);
    }
    @Override
    public TbPruebaContrastacion buscaTbPruebaContrastacion_E(Session s,int numPrueba)throws Exception{
        TbPruebaContrastacion pruebaContrastacion;
        
        try {
        	
			String hql = """
				FROM TbPruebaContrastacion as pc 
				WHERE pc.numPrueba = :numPrueba""";
			
             Query criteria = s.createQuery(hql, TbPruebaContrastacion.class)
        		//.setFetchMode("tbMovimientoMedidor", FetchMode.JOIN) // TODO JAFETH
        		.setParameter("numPrueba", numPrueba);
             
            pruebaContrastacion = (TbPruebaContrastacion) criteria.uniqueResult();
        }catch(Exception e){
            throw e;
        }
        
        return pruebaContrastacion;
    }
    
}
