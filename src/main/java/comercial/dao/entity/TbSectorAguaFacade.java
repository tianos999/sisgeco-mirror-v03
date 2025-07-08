package comercial.dao.entity;

import comercial.entity.TbSectorAgua;
import comercial.entity.TbSectorCalidadAgua;
import java.util.List;
import org.hibernate.Session;

public class TbSectorAguaFacade extends AbstractFacade<TbSectorAgua> implements TbSectorAguaFacadeLocal {

    public TbSectorAguaFacade() {
        super(TbSectorAgua.class);
    }

    @Override
    public List<TbSectorAgua> buscarSectorAgua(Session s, int idProvincia, int idDistrito) throws RuntimeException {
        List<TbSectorAgua> lista = null;
        
        String hql = """
			from TbSectorAgua
			where tbSectorAguaPK.idProvincia = :tbSectorAguaPK.idProvincia
			and tbSectorAguaPK.idDistrito = :tbSectorAguaPK.idDistrito
		""";
        
        lista = s.createNamedQuery(hql, TbSectorAgua.class)
    		.setParameter("tbSectorAguaPK.idProvincia", idProvincia)
    		.setParameter("tbSectorAguaPK.idDistrito", idDistrito)
    		//.setFetchMode("tbDistrito", FetchMode.JOIN) // TODO JAFETH
    		.list();
        
        return lista;
    }

    @Override
    public List<TbSectorAgua> buscarSectorAgua(Session s, int idProvincia) throws RuntimeException {
        List<TbSectorAgua> lista = null;
        
        String hql = """
			from TbSectorAgua
			where tbSectorAguaPK.idProvincia = :tbSectorAguaPK.idProvincia
		""";
        
        lista = s.createQuery(hql, TbSectorAgua.class)
    		.setParameter("tbSectorAguaPK.idProvincia", idProvincia)
    		//.setFetchMode("tbDistrito", FetchMode.JOIN) // TODO JAFETH
    		.list();
        return lista;
    }

    @Override
    public List<TbSectorAgua> buscarSectorAgua(Session s) throws RuntimeException {
        List<TbSectorAgua> lista = null;
        
        String hql = """
			from TbSectorAgua
		""";
        
        lista = s.createQuery(hql, TbSectorAgua.class)
    		//.setFetchMode("tbDistrito", FetchMode.JOIN)
    		.list();
        return lista;
    }
    
    @Override
    public TbSectorAgua buscarSectorAgua(Session s, int idProvincia, int idDistrito, int numSectorAgua) throws RuntimeException {
        TbSectorAgua tbSectorAgua = null;
        
        String hql = """
			from TbSectorAgua
			where tbSectorAguaPK.idProvincia = :tbSectorAguaPK.idProvincia
			and tbSectorAguaPK.idDistrito = :tbSectorAguaPK.idDistrito
			and tbSectorAguaPK.numSectorAgua = :tbSectorAguaPK.numSectorAgua
		""";
        
        tbSectorAgua = s.createNamedQuery(hql, TbSectorAgua.class)
    		.setParameter("tbSectorAguaPK.idProvincia", idProvincia)
    		.setParameter("tbSectorAguaPK.idDistrito", idDistrito)
    		.setParameter("tbSectorAguaPK.numSectorAgua", numSectorAgua)
    		//.setFetchMode("tbDistrito", FetchMode.JOIN) // TODO JAFETH
    		.uniqueResult();
        
        return tbSectorAgua;
    }
    
    @Override
    public List<TbSectorAgua> buscarSectorAguaBySectorCalidad(Session s, int idSectorCalidadAgua) throws RuntimeException {
        List<TbSectorAgua> lista = null;
        
        String hql = """
			from TbSectorAgua
			where tbSectorCalidadAgua = :tbSectorCalidadAgua
			order by tbSectorAguaPK.numSectorAgua
		""";
        
        lista = s.createNamedQuery(hql, TbSectorAgua.class)
    		.setParameter("tbSectorCalidadAgua", new TbSectorCalidadAgua(idSectorCalidadAgua))
    		.list();
        
        return lista;
    }
    
}
