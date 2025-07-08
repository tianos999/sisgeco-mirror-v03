/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package comercial.dao.entity;

import comercial.entity.TbSectorCalidadAgua;
import java.util.List;
import org.hibernate.FetchMode;
import org.hibernate.Session;

/**
 *
 * @author jacostap
 */
public class TbSectorCalidadAguaFacade extends AbstractFacade<TbSectorCalidadAgua> implements TbSectorCalidadAguaFacadeLocal{
    public TbSectorCalidadAguaFacade(){
        super(TbSectorCalidadAgua.class);
    }
    
    @Override
    public List<TbSectorCalidadAgua> buscarSectorCalidadAgua(Session s, int idProvincia, int idDistrito) throws RuntimeException {
        
        String hql = """
			from TbSectorCalidadAgua
			where tbDistrito.tbDistritoPK.idProvincia = :tbDistrito.tbDistritoPK.idProvincia
			and tbDistrito.tbDistritoPK.idDistrito = :tbDistrito.tbDistritoPK.idDistrito
		""";
    	
    	List<TbSectorCalidadAgua> lista = s.createNamedQuery(hql, TbSectorCalidadAgua.class)
    		.setParameter("tbDistrito.tbDistritoPK.idProvincia", idProvincia)
    		.setParameter("tbDistrito.tbDistritoPK.idDistrito", idDistrito)
    		//.setFetchMode("tbDistrito", FetchMode.JOIN) // TODO JAFETH
    		.list();
        
        return lista;
    }

    @Override
    public List<TbSectorCalidadAgua> buscarSectorCalidadAgua(Session s, int idProvincia) throws RuntimeException {
        
        String hql = """
			from TbSectorCalidadAgua
			where tbDistrito.tbDistritoPK.idProvincia = :tbDistrito.tbDistritoPK.idProvincia
		""";
    	
    	List<TbSectorCalidadAgua> lista = s.createNamedQuery(hql, TbSectorCalidadAgua.class)
    		.setParameter("tbDistrito.tbDistritoPK.idProvincia", idProvincia)
    		//.setFetchMode("tbDistrito", FetchMode.JOIN) // TODO JAFETH
    		.list();
        
        return lista;
    }

    @Override
    public List<TbSectorCalidadAgua> buscarSectorCalidadAgua(Session s) throws RuntimeException {
        
        String hql = """
        	from TbSectorCalidadAgua
		""";
    	
    	List<TbSectorCalidadAgua> lista = s.createNamedQuery(hql, TbSectorCalidadAgua.class)
    		//.setFetchMode("tbDistrito", FetchMode.JOIN) // TODO JAFETH
    		.list();
        
        return lista;
    }

    @Override
    public TbSectorCalidadAgua buscarSectorCalidadAguaByNumSector(Session s, int numSectorCalidadAgua) throws RuntimeException {
        
        String hql = """
			from TbSectorCalidadAgua
			where idCorrSectorCalidadAgua = :idCorrSectorCalidadAgua
		""";
    	
    	TbSectorCalidadAgua tbSectorCalidadAgua = (TbSectorCalidadAgua) s.createNamedQuery(hql, TbSectorCalidadAgua.class)
			.setParameter("idCorrSectorCalidadAgua", numSectorCalidadAgua)
            .uniqueResult();
    	
        return tbSectorCalidadAgua;
    }

    @Override
    public void guardarSectorCalidadAgua(Session s, TbSectorCalidadAgua tbSectorCalidadAgua) throws RuntimeException {
        s.saveOrUpdate(tbSectorCalidadAgua);
        s.flush();
        
        if (tbSectorCalidadAgua.getNumSectorCalidadAguaSunass()== 0) {
            tbSectorCalidadAgua.setNumSectorCalidadAguaSunass(tbSectorCalidadAgua.getIdCorrSectorCalidadAgua());
            s.saveOrUpdate(tbSectorCalidadAgua);
            s.flush();
        }
    }

}
