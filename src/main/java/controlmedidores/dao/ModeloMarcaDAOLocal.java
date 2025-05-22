/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */

package controlmedidores.dao;

import org.hibernate.Session;

/**
 *
 * @author Propietario
 */
public interface ModeloMarcaDAOLocal {
    
    public java.util.List<comercial.entity.TbModeloMarca> buscarModeloMarcaAll(Session s)throws Exception;

}
