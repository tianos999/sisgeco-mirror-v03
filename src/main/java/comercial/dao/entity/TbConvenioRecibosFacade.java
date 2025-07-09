/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package comercial.dao.entity;

import comercial.entity.TbConvenioRecibos;
import java.util.List;
import org.hibernate.Session;
import org.springframework.stereotype.Repository;

/**
 *
 * @author jacosta
 */
@Repository
public class TbConvenioRecibosFacade extends AbstractFacade<TbConvenioRecibos> implements TbConvenioRecibosFacadeLocal{
    public TbConvenioRecibosFacade(){
        super(TbConvenioRecibos.class);
    }

    @Override
    public List<TbConvenioRecibos> buscarTbConvenioRecibosXIdCorrConvenio(Session s, Long idCorrConvenios) throws RuntimeException {
        List<TbConvenioRecibos> tbConvenioRecibos = null;        
        try {
        	
        	String hql = """
				FROM TbConvenioRecibos tbConvenioRecibos
				WHERE tbConvenioRecibos.tbConvenio.idCorrConvenios = :tbConvenio.idCorrConvenios
				ORDER BY tbConvenioRecibos.idCorrConvenioDocumentos
			""";
        	
            tbConvenioRecibos =  s.createQuery(hql, TbConvenioRecibos.class)
        		.setParameter("tbConvenio.idCorrConvenios", idCorrConvenios)
				.list();
        } catch (RuntimeException e) {
            verlog.warn(e.getMessage(), e);
            throw e;
        }
        return tbConvenioRecibos;
    }

	@Override
	public List<TbConvenioRecibos> findRange(int[] range) {
		// TODO Auto-generated method stub
		return null;
	}
}
