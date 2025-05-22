/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package comercial.dao.entity;

import comercial.entity.TbPeriodoPK;
import comercial.entity.TbProgramaCorteDetalle;
import comercial.entity.TbSuministro;
import java.util.List;
import org.hibernate.Session;

/**
 *
 * @author christian
 */
public interface TbProgramaCorteDetalleFacadeLocal {
    
    void create(Session s,TbProgramaCorteDetalle tbProgramaCorteDetalle) throws Exception;

    void edit(Session s,TbProgramaCorteDetalle tbProgramaCorteDetalle) throws Exception;

    void remove(Session s,TbProgramaCorteDetalle tbProgramaCorteDetalle) throws Exception;

    TbProgramaCorteDetalle find(Session s,Object id);

    List<TbProgramaCorteDetalle> findAll(Session s);

    List<TbProgramaCorteDetalle> findRange(int[] range);

    int count(Session s);    
    
    public TbProgramaCorteDetalle buscarProgramaCorteDellatePorNumProgramaYSuministro(Session s, Long numPrograma, Long numSuministro) throws RuntimeException;
    
    public TbProgramaCorteDetalle obtenerInfoSuministroCorte(Session s, TbSuministro tbSuministro, TbPeriodoPK tbPeriodoPK) throws RuntimeException;
    
    public TbProgramaCorteDetalle obtenerUltimoProgramaCorteSuministro(Session s, TbSuministro tbSuministro) throws RuntimeException;
    
}
