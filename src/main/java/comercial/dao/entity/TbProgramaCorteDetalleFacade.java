package comercial.dao.entity;

import comercial.entity.TbPeriodoPK;
import comercial.entity.TbProgramaCorteDetalle;
import comercial.entity.TbSuministro;
import exceptions.ExceptionComercial;
import java.util.List;
import org.hibernate.query.Query;
import org.springframework.stereotype.Repository;
import org.hibernate.Session;

/**
 *
 * @author christian
 */
@Repository
public class TbProgramaCorteDetalleFacade extends AbstractFacade<TbProgramaCorteDetalle> implements TbProgramaCorteDetalleFacadeLocal {

    public TbProgramaCorteDetalleFacade() {
        super(TbProgramaCorteDetalle.class);
    }

    @Override
    public TbProgramaCorteDetalle buscarProgramaCorteDellatePorNumProgramaYSuministro(Session s, Long numPrograma, Long numSuministro) throws RuntimeException {
        TbProgramaCorteDetalle tbProgramaCorteDetalle;
        
        String hql = """
        	FROM TbProgramaCorteDetalle as pc 
			WHERE pc.tbProgramaCorte.numPrograma = :numPrograma 
			AND pc.tbSuministro.numInscripcion = :numInscripcion""";
        
        tbProgramaCorteDetalle = (TbProgramaCorteDetalle) s.createQuery(hql, TbProgramaCorteDetalle.class)
    		.setParameter("tbProgramaCorte.numPrograma", numPrograma)
        	.setParameter("tbSuministro.numInscripcion", numSuministro)
        	.uniqueResult();
        
        return tbProgramaCorteDetalle;
    }

    @Override
    public TbProgramaCorteDetalle obtenerInfoSuministroCorte(Session s, TbSuministro tbSuministro, TbPeriodoPK periodoPK) throws RuntimeException {
        TbProgramaCorteDetalle tbProgramaCorteDetalle = null;
        try {
            String hql = "FROM TbProgramaCorteDetalle as pc "
                    + "WHERE pc.tbSuministro.numInscripcion = :numInscripcion "
                    + "AND pc.tbProgramaCorte.idPeriodoMes = :mes "
                    + "AND pc.tbProgramaCorte.idPeriodoAnio = :anio";

            Query queryDetalle = s.createQuery(hql)
                    .setParameter("anio", periodoPK.getIdPeriodoAnio())
                    .setParameter("mes", periodoPK.getIdPeriodoMes())
                    .setParameter("numInscripcion", tbSuministro.getNumInscripcion());

            List<TbProgramaCorteDetalle> lista = queryDetalle.list();
            if (lista != null && !lista.isEmpty()) {
                if (lista.size() == 1) {
                    tbProgramaCorteDetalle = lista.get(0);
                } else {
                    String mensaje = "EXISTE MÁS DE UN DETALLE PROGRAMA DE CORTE PARA EL SUMINISTRO %d EN EL PERIODO %d-%d ";
                    String salida = String.format(mensaje, tbSuministro.getNumInscripcion().intValue(), periodoPK.getIdPeriodoAnio(), periodoPK.getIdPeriodoMes());
                    throw new ExceptionComercial(salida);
                }
            }
        } catch (RuntimeException e) {
            verlog.warn("obtenerInfoSuministroCorte-------->" + e.getMessage());
            throw new RuntimeException(e);
        }
        return tbProgramaCorteDetalle;
    }
    
    @Override
    public TbProgramaCorteDetalle obtenerUltimoProgramaCorteSuministro(Session s, TbSuministro tbSuministro) throws RuntimeException {
        TbProgramaCorteDetalle tbProgramaCorteDetalle = null;
        try {

            String hql = """
                    FROM TbProgramaCorteDetalle pc
                    WHERE pc.tbSuministro.numInscripcion = :numInscripcion
                    ORDER BY pc.numDetalleProg desc""";


            Query queryDetalle = s.createQuery(hql)
				.setParameter("numInscripcion", tbSuministro.getNumInscripcion())
				.setMaxResults(1);

            tbProgramaCorteDetalle = (TbProgramaCorteDetalle)queryDetalle.uniqueResult();
        } catch (Exception e) {
            verlog.warn("obtenerInfoSuministroCorte-------->" + e.getMessage());
            throw new RuntimeException(e);
        }
        return tbProgramaCorteDetalle;
    }

	@Override
	public List<TbProgramaCorteDetalle> findRange(int[] range) {
		// TODO Auto-generated method stub
		return null;
	}
}
