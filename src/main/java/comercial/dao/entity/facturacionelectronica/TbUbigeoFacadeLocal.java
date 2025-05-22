/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package comercial.dao.entity.facturacionelectronica;

import comercial.entity.TbUbigeo;
import java.util.List;
import org.hibernate.Session;
import to.TO_Ubigeo;

/**
 *
 * @author jacostap
 */
public interface TbUbigeoFacadeLocal {
    void create(Session s, TbUbigeo tbUbigeo) throws Exception;

    void edit(Session s, TbUbigeo tbUbigeo) throws Exception;

    void remove(Session s, TbUbigeo tbUbigeo) throws Exception;

    TbUbigeo find(Session s, Object id);

    List<TbUbigeo> findAll(Session s);

    List<TbUbigeo> findRange(int[] range);

    int count(Session s);
    
    List<TO_Ubigeo> findAllTOByTipo(Session s,String tipo);
}
