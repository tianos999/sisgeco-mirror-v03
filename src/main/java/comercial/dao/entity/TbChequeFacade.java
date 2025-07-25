/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package comercial.dao.entity;

import comercial.entity.TbCheque;
import java.math.BigDecimal;
import java.util.ArrayList;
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
			codigo_generado as codigoGenerado,
			desc_banco as descBanco,
			codigo_cheque as codigoCheque,
			num_operacion as numOperacion,
			num_cta_cte as numCuentaBancoCtaCte,
			fecha_emision as fechaEmision,
			monto as monto,
			id_usuario_registro as dniUsuarioRegistro,
			usuario_registro as datosUsuarioRegistro,
			id_estado_cheque as idEstadoChequeT,
			desc_estado_cheque as descEstadoChequeT
			FROM sp_cob_obtenerchequestransferencias(:tipo, :banco, :fecha, :dni)
			""";

      List<Object[]> rows = s.createNativeQuery(hql, Object[].class)
          .setParameter("tipo", idTipoChtT)
          .setParameter("banco", idBanco)
          .setParameter("fecha", fecRegistro)
          .setParameter("dni", dniRecaudador)
          .getResultList();

      List<TO_ChequeTransferencia> resultado = new ArrayList<>();
      for (Object[] row : rows) {
        TO_ChequeTransferencia dto = new TO_ChequeTransferencia();
        dto.setCodigoGenerado((String) row[0]);
        dto.setDescBanco((String) row[1]);
        dto.setCodigoCheque((String) row[2]);
        dto.setNumOperacion((String) row[3]);
        dto.setNumCuentaBancoCtaCte((String) row[4]);
        dto.setFechaEmision((String) row[5]);
        dto.setMonto((BigDecimal) row[6]);
        dto.setDniUsuarioRegistro((String) row[7]);
        dto.setDatosUsuarioRegistro((String) row[8]);
        dto.setIdEstadoChequeT(row[9] != null ? ((Number) row[9]).shortValue() : null);
        dto.setDescEstadoChequeT((String) row[10]);
        resultado.add(dto);
      }

      return resultado;
    }
}
