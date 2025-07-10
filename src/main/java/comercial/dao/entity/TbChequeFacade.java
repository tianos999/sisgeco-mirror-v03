/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package comercial.dao.entity;

import comercial.entity.TbCheque;
import java.util.Date;
import java.util.List;
import org.hibernate.Session;
import org.hibernate.transform.Transformers;
import org.hibernate.type.StandardBasicTypes;
import org.springframework.stereotype.Repository;
import org.springframework.stereotype.Service;
import to.TO_ChequeTransferencia;

/**
 *
 * @author pk
 */
@Repository
public class TbChequeFacade extends AbstractFacade<TbCheque> implements TbChequeFacadeLocal {

    public TbChequeFacade() {
        super(TbCheque.class);
    }
    
    @Override
    public TbCheque buscarXCodChequeGenAndTCheque(Session s, String codChequeGenerado, String idTipoChtT) {
    	
    	String hql = """
    		FROM TbCheque c
			WHERE c.codigoGenerado = :codigoGenerado
			AND c.idTipoChtT = :idTipoChtT""";
    	
        return (TbCheque)s.createQuery(hql, TbCheque.class)
    		.setParameter("codigoGenerado", codChequeGenerado)
            .setParameter("idTipoChtT", idTipoChtT)
			.uniqueResult();
    }
    
    @Override
    public List<TO_ChequeTransferencia> buscarChequesTransferencias(Session s, String idTipoChtT, Long idBanco, Date fecRegistro, String dniRecaudador) {
    	
    	String hql = """
			SELECT 
			codigo_generado codigoGenerado, 
			desc_banco descBanco, 
			codigo_cheque codigoCheque, "
			+"num_operacion numOperacion, 
			num_cta_cte numCuentaBancoCtaCte, 
			fecha_emision fechaEmision, 
			monto monto, 
			id_usuario_registro dniUsuarioRegistro, 
			usuario_registro datosUsuarioRegistro, 
			id_estado_cheque idEstadoChequeT, 
			desc_estado_cheque descEstadoChequeT 
			FROM sp_cob_obtenerchequestransferencias(?0, ?1, ?2, ?3)""";
    	
        return s.createQuery(hql, TO_ChequeTransferencia.class)
    		.setParameter(0, idTipoChtT)
    		.setParameter(1, idBanco, StandardBasicTypes.LONG)
            .setParameter(2, fecRegistro)
            .setParameter(3, dniRecaudador, StandardBasicTypes.STRING)
            .setResultTransformer(Transformers.aliasToBean(TO_ChequeTransferencia.class))
            .list();
    }
}
