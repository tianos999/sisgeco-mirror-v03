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
public interface TbRecursoApelacionResolucionSunassFacadeLocal {
    
    public void create(Session s, TbRecursoApelacionResolucionSunass tb_rars) throws RuntimeException;;
}
