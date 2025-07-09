/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package comercial.dao.entity;

import comercial.entity.TbConveniosSuministro;
import comercial.helper.Parametro;
import exceptions.ExceptionComercial;
import java.util.List;
import org.hibernate.FetchMode;
import org.hibernate.Session;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Repository;

/**
 *
 * @author jacosta
 */
@Repository
public class TbConveniosSuministroFacade extends AbstractFacade<TbConveniosSuministro> implements TbConveniosSuministroFacadeLocal {

    private static Logger verlog = LoggerFactory.getLogger(TbConveniosSuministroFacade.class);
    
    public TbConveniosSuministroFacade() {
        super(TbConveniosSuministro.class);
    }

    @Override
    public List<TbConveniosSuministro> buscarConvenioFactibilidad_NumInscripcion(Session s, Long numSuministro) throws RuntimeException {
        List<TbConveniosSuministro> lista;
        try {
        	
        	String hql = """
        		SELECT t from TbConveniosSuministro t INNER JOIN t.tbConvenio cc 
                WHERE cc.idEstadoConvenioT = ? AND cc.idTipoConvenioT not in (?,?) 
                AND t.numInscripcion =? order by t.idCorrConvenioSuministro desc""";
        	
            lista = s.createQuery(hql)
	            .setParameter(0, Parametro.IdEstadoConvenio_ACTIVO.getVal())
	            .setParameter(1, Parametro.IdTipoConvenio_POR_DEUDA.getVal())
	            .setParameter(2, Parametro.IdTipoConvenio_POR_ENCARGATURA.getVal())
	            .setParameter(3, numSuministro)
	            .list();
            
        } catch (RuntimeException e) {
            verlog.warn(e.toString(),e);
            throw e;
        }
        return lista;
    }

    @Override
    public List<TbConveniosSuministro> buscarConvenio_NumInscripcion(Session s, long numIncripcion) throws RuntimeException {
        List<TbConveniosSuministro> list = null;
        
        String hql = """
			SELECT t from TbConveniosSuministro t 
			WHERE t.numInscripcion = :numInscripcionC""";
        
        list = s.createQuery(hql, TbConveniosSuministro.class)
    		.setParameter("numInscripcion", numIncripcion)
			.list();
			
        return list;
    }

    @Override
    public TbConveniosSuministro buscarConvenio_NumInscripcionActivo(Session s, long numInscripcion) throws ExceptionComercial, RuntimeException {
        List<TbConveniosSuministro> list = null;
        
        String hql = """
			FROM TbConveniosSuministro t 
			WHERE t.numInscripcion = :numInscripcion
			AND t.tbConvenio.idEstadoConvenioT = :idEstadoConvenioT""";
        
        list = s.createQuery(hql, TbConveniosSuministro.class)
                .setParameter("numInscripcion", numInscripcion)
                //.createCriteria("tbConvenio") // TODO JAFETH
                .setParameter("idEstadoConvenioT", Parametro.IdEstadoConvenio_ACTIVO.getVal())
                .list();
        
        if (list.isEmpty()) { 
            return null;
        }
        
        if (list.size() > 1) {
            throw new ExceptionComercial("EXISTE MAS DE UN CONVENIO ACTIVO CON EL SUMINISTRO " + numInscripcion);
        }
        return list.get(0);
    }

	@Override
	public List<TbConveniosSuministro> findRange(int[] range) {
		// TODO Auto-generated method stub
		return null;
	}
}
