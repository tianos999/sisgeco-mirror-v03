/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */

package comercial.dao.entity;

import comercial.entity.TbHistoricoCortesReaperturas;
import java.util.List;
import org.hibernate.Session;

/**
 *
 * @author jacostap
 */
public interface TbHistoricoCortesReaperturasFacadeLocal {
    void create(Session s,TbHistoricoCortesReaperturas tbHistoricoCortesReaperturas) throws Exception;

    void edit(Session s,TbHistoricoCortesReaperturas tbHistoricoCortesReaperturas) throws Exception;

    void remove(Session s,TbHistoricoCortesReaperturas tbHistoricoCortesReaperturas) throws Exception;

    TbHistoricoCortesReaperturas find(Session s,Object id);

    List<TbHistoricoCortesReaperturas> findAll(Session s);

    List<TbHistoricoCortesReaperturas> findRange(int[] range);

    int count(Session s);
}
