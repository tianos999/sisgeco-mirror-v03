package comercial.dao.entity;

import comercial.entity.TbPeriodoPK;
import comercial.entity.TbProgramaLevantamientoDetalle;
import comercial.entity.TbSuministro;
import exceptions.ExceptionComercial;
import java.util.List;
import org.hibernate.query.Query;
import org.springframework.stereotype.Repository;
import org.hibernate.Session;

/**
 *
 * @author Luis Gabriel
 */
@Repository
public class TbProgramaLevantamientoDetalleFacade extends AbstractFacade<TbProgramaLevantamientoDetalle> implements TbProgramaLevantamientoDetalleFacadeLocal {

    public TbProgramaLevantamientoDetalleFacade() {
        super(TbProgramaLevantamientoDetalle.class);
    }

    @Override
    public TbProgramaLevantamientoDetalle buscarProgramaLevantamientoDellatePorNumProgramaYSuministro(Session s, Long numPrograma, Long numSuministro) throws RuntimeException {
        TbProgramaLevantamientoDetalle tbProgramaLevantamientoDetalle;
        
        String hql = """
        	FROM TbProgramaLevantamientoDetalle as pc 
			WHERE pc.tbProgramaLevantamiento.numPrograma = :tbProgramaLevantamiento.numPrograma 
			AND pc.tbSuministro.numInscripcion = :tbSuministro.numInscripcion""";
        
        tbProgramaLevantamientoDetalle = (TbProgramaLevantamientoDetalle) s.createQuery(hql, TbProgramaLevantamientoDetalle.class)
    		.setParameter("tbProgramaLevantamiento.numPrograma", numPrograma)
            .setParameter("tbSuministro.numInscripcion", numSuministro)
            .uniqueResult();
        
        return tbProgramaLevantamientoDetalle;
    }

    @Override
    public TbProgramaLevantamientoDetalle obtenerInfoSuministroLevantamiento(Session s, TbSuministro tbSuministro, TbPeriodoPK periodoPK) throws RuntimeException {
        TbProgramaLevantamientoDetalle tbProgramaLevantamientoDetalle = null;
        try {
            String hql = """
            	FROM TbProgramaLevantamientoDetalle as pc 
            	WHERE pc.tbSuministro.numInscripcion = :numInscripcion 
            	AND pc.tbProgramaLevantamiento.idPeriodoMes = :mes 
            	AND pc.tbProgramaLevantamiento.idPeriodoAnio = :anio""";

            Query<TbProgramaLevantamientoDetalle> queryDetalle = s.createQuery(hql, TbProgramaLevantamientoDetalle.class)
                    .setParameter("anio", periodoPK.getIdPeriodoAnio())
                    .setParameter("mes", periodoPK.getIdPeriodoMes())
                    .setParameter("numInscripcion", tbSuministro.getNumInscripcion());

            List<TbProgramaLevantamientoDetalle> lista = queryDetalle.list();
            if (lista != null && !lista.isEmpty()) {
                if (lista.size() == 1) {
                    tbProgramaLevantamientoDetalle = lista.get(0);
                } else {
                    String mensaje = "EXISTE MÁS DE UN DETALLE PROGRAMA DE CORTE PARA EL SUMINISTRO %d EN EL PERIODO %d-%d ";
                    String salida = String.format(mensaje, tbSuministro.getNumInscripcion().intValue(), periodoPK.getIdPeriodoAnio(), periodoPK.getIdPeriodoMes());
                    throw new ExceptionComercial(salida);
                }
            }
        } catch (RuntimeException e) {
            verlog.warn("obtenerInfoSuministroLevantamiento-------->" + e.getMessage());
            throw new RuntimeException(e);
        }
        return tbProgramaLevantamientoDetalle;
    }
    
    @Override
    public TbProgramaLevantamientoDetalle obtenerUltimoProgramaLevantamientoSuministro(Session s, TbSuministro tbSuministro) throws RuntimeException {
        TbProgramaLevantamientoDetalle tbProgramaLevantamientoDetalle = null;
        try {
            String hql = """
            	FROM TbProgramaLevantamientoDetalle as pc 
            	WHERE pc.tbSuministro.numInscripcion = :numInscripcion 
            	ORDER BY pc.numDetalleProg desc""";

            Query<TbProgramaLevantamientoDetalle> queryDetalle = s.createQuery(hql, TbProgramaLevantamientoDetalle.class)
                    .setParameter("numInscripcion", tbSuministro.getNumInscripcion())
                    .setMaxResults(1);

            tbProgramaLevantamientoDetalle = queryDetalle.uniqueResult();
        } catch (Exception e) {
            verlog.warn("obtenerInfoSuministroLevantamiento-------->" + e.getMessage());
            throw new RuntimeException(e);
        }
        return tbProgramaLevantamientoDetalle;
    }

	@Override
	public List<TbProgramaLevantamientoDetalle> findRange(int[] range) {
		return null;
	}
}
