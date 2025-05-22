/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package comercial.dao.entity;

import comercial.entity.TbCheque;
import java.util.Date;
import java.util.List;
import org.hibernate.Session;
import org.hibernate.criterion.Restrictions;
import org.hibernate.transform.Transformers;
import org.hibernate.type.StandardBasicTypes;
import to.TO_ChequeTransferencia;

/**
 *
 * @author pk
 */
public class TbChequeFacade extends AbstractFacade<TbCheque> implements TbChequeFacadeLocal {

    public TbChequeFacade() {
        super(TbCheque.class);
    }
    
    @Override
    public TbCheque buscarXCodChequeGenAndTCheque(Session s, String codChequeGenerado, String idTipoChtT){
        return (TbCheque)s.createCriteria(TbCheque.class).add(Restrictions.eq("codigoGenerado", codChequeGenerado))
                .add(Restrictions.eq("idTipoChtT", idTipoChtT)).uniqueResult();
    }
    
    @Override
    public List<TO_ChequeTransferencia> buscarChequesTransferencias(Session s, String idTipoChtT, Long idBanco, Date fecRegistro, String dniRecaudador){
        return s.createSQLQuery("select codigo_generado \"codigoGenerado\", desc_banco \"descBanco\", codigo_cheque \"codigoCheque\", "
                +"num_operacion \"numOperacion\", num_cta_cte \"numCuentaBancoCtaCte\", fecha_emision \"fechaEmision\", monto \"monto\", "
                +"id_usuario_registro \"dniUsuarioRegistro\", usuario_registro \"datosUsuarioRegistro\", id_estado_cheque \"idEstadoChequeT\", desc_estado_cheque \"descEstadoChequeT\" from sp_cob_obtenerchequestransferencias(?, ?, ?, ?)").setString(0, idTipoChtT).setParameter(1, idBanco, StandardBasicTypes.LONG)
                .setDate(2, fecRegistro).setParameter(3, dniRecaudador, StandardBasicTypes.STRING).setResultTransformer(Transformers.aliasToBean(TO_ChequeTransferencia.class)).list();
    }
}
