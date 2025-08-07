package comercial.dao.entity;

import comercial.entity.TbSuministroSubsidiado;
import org.hibernate.Session;
import org.springframework.stereotype.Repository;


/**
 *
 * @author EYLER CRUZ
 */
@Repository
public class TbSuministroSubsidiadoFacade extends AbstractFacade<TbSuministroSubsidiado> implements TbSuministroSubsidiadoFacadeLocal{
    
    public TbSuministroSubsidiadoFacade() {
        super(TbSuministroSubsidiado.class);
    }
    
    @Override
    public TbSuministroSubsidiado buscar(Session s,Long idCorrSuministroSubsidiado) throws RuntimeException {
        
      String hql = """
        from tb_suministro_subsidiado as ss 
        where s.id_corr_suministro_subsidiado = :idCorrSuministroSubsidiado""";
      
      return s.createQuery(hql, TbSuministroSubsidiado.class)
          .setParameter("idCorrSuministroSubsidiado", idCorrSuministroSubsidiado)
          .uniqueResult();
    }
    
}
