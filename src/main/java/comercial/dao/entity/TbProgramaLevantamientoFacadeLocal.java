/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package comercial.dao.entity;

import comercial.entity.TbProgramaLevantamiento;
import java.util.List;
import org.hibernate.Session;

/**
 *
 * @author Luis Gabriel
 */
public interface TbProgramaLevantamientoFacadeLocal {

    void create(Session s, TbProgramaLevantamiento tbProgramaLevantamiento) throws Exception;

    void edit(Session s, TbProgramaLevantamiento tbProgramaLevantamiento) throws Exception;

    void remove(Session s, TbProgramaLevantamiento tbProgramaLevantamiento) throws Exception;

    TbProgramaLevantamiento find(Session s, Object id);

    List<TbProgramaLevantamiento> findAll(Session s);

    List<TbProgramaLevantamiento> findRange(int[] range);

    int count(Session s);
}
