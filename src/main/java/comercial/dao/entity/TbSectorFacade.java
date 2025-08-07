package comercial.dao.entity;

import comercial.entity.TbSectorComercial;
import java.util.List;
import org.hibernate.Session;
import org.springframework.stereotype.Repository;

@Repository
public class TbSectorFacade extends AbstractFacade<TbSectorComercial> implements TbSectorFacadeLocal {

    public TbSectorFacade() {
        super(TbSectorComercial.class);
    }
    @Override
    public List<TbSectorComercial> findAllByRegCod(Session s, int regcod,int zoncod ) throws Exception{
        List<TbSectorComercial> lista = null;
        try {
          
          String hql = """
            from TbSectorComercial as o 
            where o.tbSectorComercialPK.idProvincia = :regcod 
            and o.tbSectorComercialPK.idDistrito = :zoncod""";
          
            lista = s.createQuery(hql, TbSectorComercial.class)
                .setParameter("regcod", regcod)
                .setParameter("zoncod", zoncod)
                .list();
        } catch (RuntimeException e) {
            throw e;
        }
        
        return lista;
    }
}
