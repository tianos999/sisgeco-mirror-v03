/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */

package analisisconsumos.dao;

import org.hibernate.Session;



/**
 *
 * @author Vanessa Velarde Silva
 */

public interface PaginacionDAOLocal {

    public java.util.List getConsulta(Session s,java.lang.String consulta, int pag_actual, int pag_tamanio);

    public java.util.List getConsulta(Session s,java.lang.String consulta);
    
}
