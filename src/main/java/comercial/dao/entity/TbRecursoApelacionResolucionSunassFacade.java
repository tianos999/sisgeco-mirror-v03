/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package comercial.dao.entity;

import comercial.entity.TbRecursoApelacionResolucionSunass;
import org.hibernate.Session;

/**
 *
 * @author pablojesus
 */
public class TbRecursoApelacionResolucionSunassFacade extends AbstractFacade<TbRecursoApelacionResolucionSunassFacade> implements TbRecursoApelacionResolucionSunassFacadeLocal {
    
    public TbRecursoApelacionResolucionSunassFacade() {
        super(TbRecursoApelacionResolucionSunassFacade.class);
    }

    @Override
    public void create(Session s, TbRecursoApelacionResolucionSunass tb_rars) throws RuntimeException {
        throw new UnsupportedOperationException("Not supported yet.");
    }
    
}
