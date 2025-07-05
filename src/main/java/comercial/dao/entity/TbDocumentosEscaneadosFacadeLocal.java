/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package comercial.dao.entity;

import comercial.entity.TbDocumentosEscaneados;
import java.util.List;
import jakarta.ejb.Local;
import org.hibernate.Session;

/**
 *
 * @author USUARIO
 */
@Local
public interface TbDocumentosEscaneadosFacadeLocal {

    void create(Session s,TbDocumentosEscaneados tbDocumentosEscaneados) throws Exception;

    void edit(Session s,TbDocumentosEscaneados tbDocumentosEscaneados) throws Exception;

    void remove(Session s,TbDocumentosEscaneados tbDocumentosEscaneados) throws Exception;

    TbDocumentosEscaneados find(Session s,Object id);

    List<TbDocumentosEscaneados> findAll(Session s);

    List<TbDocumentosEscaneados> findRange(int[] range);

    int count(Session s);    
}
