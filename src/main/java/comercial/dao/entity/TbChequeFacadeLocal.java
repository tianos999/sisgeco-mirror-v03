/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package comercial.dao.entity;

import comercial.entity.TbCheque;
import java.util.Date;
import java.util.List;
import org.hibernate.Session;
import to.TO_ChequeTransferencia;
/**
 *
 * @author pk
 */
public interface TbChequeFacadeLocal {
    
    public void create(Session s, TbCheque tbCheque) throws Exception;

    public void edit(Session s, TbCheque tbCheque) throws Exception;

    public void remove(Session s, TbCheque tbCheque) throws Exception;

    public TbCheque find(Session s, Object id);

    public List<TbCheque> findAll(Session s);    

    public int count(Session s);
    
    public TbCheque buscarXCodChequeGenAndTCheque(Session s, String codChequeGenerado, String idTipoChtT);
    
    public List<TO_ChequeTransferencia> buscarChequesTransferencias(Session s, String idTipoChtT, Long idBanco, Date fecRegistro, String dniRecaudador);
    
}
