/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package otass.dao;

import org.springframework.stereotype.Repository;

import comercial.dao.entity.AbstractFacade;
import otass.entity.TbProyectoOtassSaldo;

@Repository
public class TbProyectoOtassSaldoFacade extends AbstractFacade<TbProyectoOtassSaldo>
		implements TbProyectoOtassSaldoFacadeLocal {

	public TbProyectoOtassSaldoFacade() {
		super(TbProyectoOtassSaldo.class);
	}
}