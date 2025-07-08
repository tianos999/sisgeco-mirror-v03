/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package comercial.dao.entity;

import comercial.entity.TbCicloMedicion;
import java.util.List;
import org.hibernate.query.Query;
import org.hibernate.Session;

/**
 *
 * @author jacosta
 */
public class TbCicloMedicionFacade extends AbstractFacade<TbCicloMedicion> implements TbCicloMedicionFacadeLocal{

    public TbCicloMedicionFacade() {
        super(TbCicloMedicion.class);
    }
    
    @Override
    public TbCicloMedicion buscarTbCicloMedicion(Session s,int periodoAnio,int periodoMes,int idProvincia,int idDistrito,int idCiclo)throws Exception{
        TbCicloMedicion tbCicloMedicion= null;
        
        String hql = """
        	FROM TbCicloMedicion tcm "
			WHERE tcm.tbCicloMedicionPK.idPeriodoAnio = ?0 "
			AND tcm.tbCicloMedicionPK.idPeriodoMes = ?1 "
			AND tcm.tbCicloMedicionPK.idProvinciaCiclo = ?2 "
			AND tcm.tbCicloMedicionPK.idDistritoCiclo = ?3 "
			AND tcm.tbCicloMedicionPK.idCiclo = ?4""";
        
        Query q = s.createQuery(hql)
                .setParameter(0, periodoAnio)
                .setParameter(1, periodoMes)
                .setParameter(2, idProvincia)
                .setParameter(3, idDistrito)
                .setParameter(4, idCiclo);
        
        tbCicloMedicion = (TbCicloMedicion) q.uniqueResult();
        return tbCicloMedicion;
    }
    
    @Override
    public List<TbCicloMedicion> listarCiclosMedicion(Session s){
        List<TbCicloMedicion> lista = null;
        try {
            
        	String hql = """
				FROM TbCicloMedicion tcm 
				ORDER BY tcm.tbCicloMedicionPK.idPeriodoAnio DESC,
				tcm.tbCicloMedicionPK.idPeriodoMes DESC,
				tcm.tbCicloMedicionPK.idProvinciaCiclo ASC,
				tcm.tbCicloMedicionPK.idDistritoCiclo ASC,
				tcm.tbCicloMedicionPK.idCiclo ASC
    			""";
        	
        	lista = s.createQuery(hql, TbCicloMedicion.class)
	            //.setFetchMode("tbCiclo", FetchMode.JOIN) // TODO JAFETH
	            .list();
        } catch (Exception e) {
        }
        return lista;
    }
}
