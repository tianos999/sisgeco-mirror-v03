/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package comercial.dao.entity;

import comercial.entity.TbProgramaLevantamiento;
import java.util.List;

import org.springframework.stereotype.Repository;
import org.springframework.stereotype.Service;

/**
 *
 * @author Luis Gabriel
 */
@Repository
public class TbProgramaLevantamientoFacade extends AbstractFacade<TbProgramaLevantamiento> implements TbProgramaLevantamientoFacadeLocal{

    public TbProgramaLevantamientoFacade() {
        super(TbProgramaLevantamiento.class);
    }

  @Override
  public List<TbProgramaLevantamiento> findRange(int[] range) {
    return List.of();
  }
}
