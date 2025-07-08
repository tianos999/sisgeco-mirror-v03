package comercial.dao.entity;

import comercial.entity.TbDistritoPK;
import comercial.entity.TbSectorOperacional;
import java.util.List;
import org.hibernate.Session;
import org.hibernate.query.Query;

/**
 *
 * @author cesar
 * 
 */
public class TbSectorOperacionalFacade extends AbstractFacade<TbSectorOperacional> implements TbSectorOperacionalFacadeLocal {

    public TbSectorOperacionalFacade() {
        super(TbSectorOperacional.class);
    }

    @Override
    public List<TbSectorOperacional> buscaSectoresOperacionales(Session s, int idProvincia, int idDistrito) throws Exception {
        List<TbSectorOperacional> lista;
        
        String hql = """
			FROM TbSectorOperacional t
			WHERE t.tbSectorOperacionalPK.idProvincia = :tbSectorOperacionalPK.idProvincia
			AND t.tbSectorOperacionalPK.idDistrito = :tbSectorOperacionalPK.idDistrito
			AND t.habilitado = :habilitado
			ORDER BY t.tbSectorOperacionalPK.idProvincia, 
					 t.tbSectorOperacionalPK.idDistrito, 
					 t.tbSectorOperacionalPK.idCorrSectorOperacional
		""";
        
        Query cq = s.createNamedQuery(hql, TbSectorOperacional.class);
        cq = cq.setParameter("tbSectorOperacionalPK.idProvincia", idProvincia);
        cq = cq.setParameter("tbSectorOperacionalPK.idDistrito", idDistrito);
        
        lista = cq.list();
        
        return lista;
    }

}
