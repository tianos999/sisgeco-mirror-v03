/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package comercial.dao.entity;

import static comercial.dao.entity.AbstractFacade.verlog;
import comercial.entity.TbPeriodoPK;
import comercial.entity.TbProgramaLevantamientoDetalle;
import comercial.entity.TbSuministro;
import exceptions.ExceptionComercial;
import java.util.List;
import org.hibernate.Query;
import org.hibernate.Session;
import org.hibernate.criterion.Restrictions;

/**
 *
 * @author Luis Gabriel
 */
public class TbProgramaLevantamientoDetalleFacade extends AbstractFacade<TbProgramaLevantamientoDetalle> implements TbProgramaLevantamientoDetalleFacadeLocal {

    public TbProgramaLevantamientoDetalleFacade() {
        super(TbProgramaLevantamientoDetalle.class);
    }

    @Override
    public TbProgramaLevantamientoDetalle buscarProgramaLevantamientoDellatePorNumProgramaYSuministro(Session s, Long numPrograma, Long numSuministro) throws RuntimeException {
        TbProgramaLevantamientoDetalle tbProgramaLevantamientoDetalle;
        tbProgramaLevantamientoDetalle = (TbProgramaLevantamientoDetalle) s.createCriteria(TbProgramaLevantamientoDetalle.class).add(Restrictions.eq("tbProgramaLevantamiento.numPrograma", numPrograma))
                .add(Restrictions.eq("tbSuministro.numInscripcion", numSuministro)).uniqueResult();
        return tbProgramaLevantamientoDetalle;
    }

    @Override
    public TbProgramaLevantamientoDetalle obtenerInfoSuministroLevantamiento(Session s, TbSuministro tbSuministro, TbPeriodoPK periodoPK) throws RuntimeException {
        TbProgramaLevantamientoDetalle tbProgramaLevantamientoDetalle = null;
        try {
            String hql = "FROM TbProgramaLevantamientoDetalle as pc "
                    + "WHERE pc.tbSuministro.numInscripcion = :numInscripcion "
                    + "AND pc.tbProgramaLevantamiento.idPeriodoMes = :mes "
                    + "AND pc.tbProgramaLevantamiento.idPeriodoAnio = :anio";

            Query queryDetalle = s.createQuery(hql)
                    .setInteger("anio", periodoPK.getIdPeriodoAnio())
                    .setInteger("mes", periodoPK.getIdPeriodoMes())
                    .setLong("numInscripcion", tbSuministro.getNumInscripcion());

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
            String hql = "FROM TbProgramaLevantamientoDetalle as pc "
                    + "WHERE pc.tbSuministro.numInscripcion = :numInscripcion"
                    + " ORDER BY pc.numDetalleProg desc";

            Query queryDetalle = s.createQuery(hql)
                    .setLong("numInscripcion", tbSuministro.getNumInscripcion())
                    .setMaxResults(1);

            tbProgramaLevantamientoDetalle = (TbProgramaLevantamientoDetalle)queryDetalle.uniqueResult();
        } catch (Exception e) {
            verlog.warn("obtenerInfoSuministroLevantamiento-------->" + e.getMessage());
            throw new RuntimeException(e);
        }
        return tbProgramaLevantamientoDetalle;
    }
}
