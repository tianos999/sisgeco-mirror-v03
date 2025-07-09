/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package comercial.dao.entity;

import comercial.entity.TbCuentaCorrienteDetalle;
import comercial.entity.TbSuministro;
import java.math.BigDecimal;
import java.util.List;
import org.hibernate.Session;
import org.springframework.stereotype.Repository;

/**
 *
 * @author Propietario
 */
@Repository
public class TbSuministroFacade extends AbstractFacade<TbSuministro> implements TbSuministroFacadeLocal {

    public TbSuministroFacade() {
        super(TbSuministro.class);
    }

    @Override
    public List<TbSuministro> findAllByRegCod(Session s, String numInscripcion) throws Exception {
        List<TbSuministro> lista = null;
        try {
            lista = s.createQuery("from TbSuministro as o where o.numInscripcion =?").setParameter(0, Long.parseLong(numInscripcion.trim())).list();
        } catch (RuntimeException e) {
            throw e;
        }
        return lista;
    }

    @Override
    public List<TbSuministro> findAllByNumPredio(Session s, Long numPredio) throws Exception {

        List<TbSuministro> lista = null;
        try {
            lista = s.createQuery("from TbSuministro as o where o.tbPredio.numPredio = ? and o.habilitado=?").setParameter(0, 8).setParameter(1, true).list();
        } catch (RuntimeException e) {
            throw e;
        }
        return lista;
    }

    @Override
    public String buscarMedidorAsignado(Session s, Long num_inscripcion) throws RuntimeException {
        String id_medidor = "";
        id_medidor = s.createNativeQuery("select * from sp_cmed_buscar_medidor_asignado(?)").setParameter(0, num_inscripcion).uniqueResult().toString();

        return id_medidor;
    }

    @Override
    public String f_getdescobjeto_idTabla(Session s, String idObjeto, String idTabla) throws RuntimeException {
        String desc = "";
        desc = s.createNativeQuery("select * from f_getdescobjeto_idtabla(?,?)").setParameter(0, idObjeto).setParameter(1, idTabla).uniqueResult().toString();
        return desc;
    }
    
    @Override
    public BigDecimal getSaldoSuministroCtaCte(Session s, Long numInscripcion) throws Exception {
        BigDecimal saldo = BigDecimal.ZERO;
        TbCuentaCorrienteDetalle ultDetalle = (TbCuentaCorrienteDetalle) s.createQuery("from TbCuentaCorrienteDetalle as o where o.tbCuentaCorriente.numInscripcion=? order by o.idCorrTbCuentaCorrienteDetalle desc ").setParameter(0, numInscripcion).setMaxResults(1).uniqueResult();
        if (ultDetalle != null){
            saldo = ultDetalle.getMontoSaldo();
        }
        return saldo;
    }
}
