/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package otass.dao;

import java.util.List;
import org.hibernate.Session;
import otass.entity.TbProyectoOtassSaldo;

public interface TbProyectoOtassSaldoFacadeLocal {

    void create(Session s,TbProyectoOtassSaldo tbProyectoOtassSaldo)throws Exception;

    void edit(Session s,TbProyectoOtassSaldo tbProyectoOtassSaldo) throws Exception;

    void remove(Session s,TbProyectoOtassSaldo tbProyectoOtassSaldo) throws Exception;

    TbProyectoOtassSaldo find(Session s,Object id);

    List<TbProyectoOtassSaldo> findAll(Session s);

    List<TbProyectoOtassSaldo> findRange(int[] range);

    int count(Session s);
}