/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package comercial.dao.entity;

import comercial.entity.TbFileExcelPadronLecturas;
import java.util.List;
import org.hibernate.Session;

/**
 *
 * @author jacosta
 */
public interface TbFileExcelPadronLecturasFacadeLocal {
    
    void create(Session s,TbFileExcelPadronLecturas tbFileExcelPadronLecturas) throws Exception;

    void edit(Session s,TbFileExcelPadronLecturas tbFileExcelPadronLecturas) throws Exception;

    void remove(Session s,TbFileExcelPadronLecturas tbFileExcelPadronLecturas) throws Exception;

    TbFileExcelPadronLecturas find(Session s,Object id);

    List<TbFileExcelPadronLecturas> findAll(Session s);

    List<TbFileExcelPadronLecturas> findRange(int[] range);

    int count(Session s);
}
