/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package comercial.dao.entity;

import comercial.entity.TbPeriodoPK;
import comercial.entity.TbProgramaLevantamientoDetalle;
import comercial.entity.TbSuministro;
import java.util.List;
import org.hibernate.Session;

/**
 *
 * @author Luis Gabriel
 */
public interface TbProgramaLevantamientoDetalleFacadeLocal {
    
    void create(Session s,TbProgramaLevantamientoDetalle tbProgramaLevantamientoDetalle) throws Exception;

    void edit(Session s,TbProgramaLevantamientoDetalle tbProgramaLevantamientoDetalle) throws Exception;

    void remove(Session s,TbProgramaLevantamientoDetalle tbProgramaLevantamientoDetalle) throws Exception;

    TbProgramaLevantamientoDetalle find(Session s,Object id);

    List<TbProgramaLevantamientoDetalle> findAll(Session s);

    List<TbProgramaLevantamientoDetalle> findRange(int[] range);

    int count(Session s);    
    
    public TbProgramaLevantamientoDetalle buscarProgramaLevantamientoDellatePorNumProgramaYSuministro(Session s, Long numPrograma, Long numSuministro) throws RuntimeException;
    
    public TbProgramaLevantamientoDetalle obtenerInfoSuministroLevantamiento(Session s, TbSuministro tbSuministro, TbPeriodoPK tbPeriodoPK) throws RuntimeException;
    
    public TbProgramaLevantamientoDetalle obtenerUltimoProgramaLevantamientoSuministro(Session s, TbSuministro tbSuministro) throws RuntimeException;
    
}
