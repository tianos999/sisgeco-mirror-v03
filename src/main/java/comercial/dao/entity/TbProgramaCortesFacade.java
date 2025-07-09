/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package comercial.dao.entity;

import comercial.entity.TbProgramaCorte;
import java.util.List;

import org.springframework.stereotype.Repository;
import org.springframework.stereotype.Service;

/**
 *
 * @author jacosta
 */
@Repository
public class TbProgramaCortesFacade extends AbstractFacade<TbProgramaCorte> implements TbProgramaCortesFacadeLocal{

    public TbProgramaCortesFacade() {
        super(TbProgramaCorte.class);
    }

  @Override
  public List<TbProgramaCorte> findRange(int[] range) {
    return List.of();
  }
}
