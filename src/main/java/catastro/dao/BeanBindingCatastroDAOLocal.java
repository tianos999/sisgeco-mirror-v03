/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */

package catastro.dao;

import comercial.entity.TbCliente;
import org.hibernate.Session;

/**
 *
 * @author Propietario
 */
public interface BeanBindingCatastroDAOLocal {

//    public List<TbSubcategoria> getTbSubcategoriaFacadeLocal(int num_cat, int num_ambito);
    
    public TbCliente getTbClienteTitularSuministro(Session s, Long numInscripcion) throws Exception;
    
}
