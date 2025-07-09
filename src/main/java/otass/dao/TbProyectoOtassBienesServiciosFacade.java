/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package otass.dao;

import java.util.List;

import org.springframework.stereotype.Repository;

import comercial.dao.entity.AbstractFacade;
import otass.entity.TbProyectoOtassBienesServicios;

@Repository
public class TbProyectoOtassBienesServiciosFacade extends AbstractFacade<TbProyectoOtassBienesServicios>
		implements TbProyectoOtassBienesServiciosFacadeLocal {

	public TbProyectoOtassBienesServiciosFacade() {
		super(TbProyectoOtassBienesServicios.class);
	}

	@Override
	public List<TbProyectoOtassBienesServicios> findRange(int[] range) {
		// TODO Auto-generated method stub
		return null;
	}
}