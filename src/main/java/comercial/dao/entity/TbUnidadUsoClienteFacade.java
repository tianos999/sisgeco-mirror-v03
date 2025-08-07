package comercial.dao.entity;

import comercial.entity.TbUnidadUsoCliente;
import java.util.List;
import org.hibernate.Session;
import org.springframework.stereotype.Repository;

/**
 *
 * @author JACOSTA
 */
@Repository
public class TbUnidadUsoClienteFacade extends AbstractFacade<TbUnidadUsoCliente> implements TbUnidadUsoClienteFacadeLocal{
    
    public TbUnidadUsoClienteFacade(){
        super(TbUnidadUsoCliente.class);
    }
    
    @Override
    public List<TbUnidadUsoCliente> getListaClientesByUnidadUso(Session s, long numUnidadUso,long numInscripcion )throws Exception{
        List<TbUnidadUsoCliente> lista = null;
        try {
            
            String sql = """
             from TbUnidadUsoCliente as o 
             where o.tbUnidadUso.numUnidadUso = :numUnidadUso 
             and o.tbUnidadUso.tbSuministro.numInscripcion = :numInscripcion""";
            
            lista = s.createQuery(sql, TbUnidadUsoCliente.class)
                .setParameter("numUnidadUso", numUnidadUso)
                .setParameter("numInscripcion", numInscripcion).list();
                        
        } catch (Exception e) {
            throw e;
        }
        
        return lista;
    }

	@Override
	public List<TbUnidadUsoCliente> findRange(int[] range) {
		return null;
	}
}
