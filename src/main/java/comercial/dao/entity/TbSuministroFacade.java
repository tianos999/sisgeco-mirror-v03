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
            lista = s.createQuery("from TbSuministro as o where o.numInscripcion = :numInscripcion", TbSuministro.class)
                .setParameter("numInscripcion", Long.parseLong(numInscripcion.trim()))
                .list();
        } catch (RuntimeException e) {
            throw e;
        }
        return lista;
    }

    @Override
    public List<TbSuministro> findAllByNumPredio(Session s, Long numPredio) throws Exception {

        List<TbSuministro> lista = null;
        try {
          
          String hql = """
            from TbSuministro as o 
            where o.tbPredio.numPredio = :param01 
            and o.habilitado = :param02""";
          
            lista = s.createQuery(hql, TbSuministro.class).setParameter("param01", 8).setParameter("param02", true).list();
        } catch (RuntimeException e) {
            throw e;
        }
        return lista;
    }

    @Override
    public String buscarMedidorAsignado(Session s, Long num_inscripcion) throws RuntimeException {
      
      String sql = """
        select * from sp_cmed_buscar_medidor_asignado(:num_inscripcion)""";
      
        return s.createNativeQuery(sql, String.class).setParameter("num_inscripcion", num_inscripcion).uniqueResult().toString();
    }

    @Override
    public String f_getdescobjeto_idTabla(Session s, String idObjeto, String idTabla) throws RuntimeException {
      
      String sql = """
              select * from f_getdescobjeto_idtabla(:idObjeto,:idTabla)""";
      
      return s.createNativeQuery(sql, String.class)
            .setParameter("idObjeto", idObjeto)
            .setParameter("idTabla", idTabla)
            .uniqueResult();
    }
    
    @Override
    public BigDecimal getSaldoSuministroCtaCte(Session s, Long numInscripcion) throws Exception {
        BigDecimal saldo = BigDecimal.ZERO;
        
        String hql = """
          from TbCuentaCorrienteDetalle as o 
          where o.tbCuentaCorriente.numInscripcion = :numInscripcion 
          order by o.idCorrTbCuentaCorrienteDetalle desc""";
        
        TbCuentaCorrienteDetalle ultDetalle = s.createQuery(hql, TbCuentaCorrienteDetalle.class)
            .setParameter("numInscripcion", numInscripcion)
            .setMaxResults(1)
            .uniqueResult();
        
        if (ultDetalle != null){
            saldo = ultDetalle.getMontoSaldo();
        }
        return saldo;
    }
}
