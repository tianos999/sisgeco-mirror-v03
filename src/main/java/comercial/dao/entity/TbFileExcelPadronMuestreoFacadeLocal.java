/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package comercial.dao.entity;

import comercial.entity.TbFileExcelPadronMuestreo;
import java.util.List;
import org.hibernate.Session;

/**
 *
 * @author jacostap
 */
public interface TbFileExcelPadronMuestreoFacadeLocal {
    void create(Session s,TbFileExcelPadronMuestreo tbFileExcelPadronLecturas) throws Exception;

    void edit(Session s,TbFileExcelPadronMuestreo tbFileExcelPadronLecturas) throws Exception;

    void remove(Session s,TbFileExcelPadronMuestreo tbFileExcelPadronLecturas) throws Exception;

    TbFileExcelPadronMuestreo find(Session s,Object id);

    List<TbFileExcelPadronMuestreo> findAll(Session s);

    List<TbFileExcelPadronMuestreo> findRange(int[] range);

    int count(Session s);
}
