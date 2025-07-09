/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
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
        TbSuministroSubsidiado tbSuministroSubsidiado = null;
        tbSuministroSubsidiado = (TbSuministroSubsidiado) s.createQuery("from tb_suministro_subsidiado as ss where s.id_corr_suministro_subsidiado=?").setParameter(0, idCorrSuministroSubsidiado).uniqueResult();
        return tbSuministroSubsidiado;
    }
    
}
