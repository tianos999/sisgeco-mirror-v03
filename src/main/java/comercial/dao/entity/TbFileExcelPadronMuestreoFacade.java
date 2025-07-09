/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package comercial.dao.entity;

import java.util.List;

import comercial.entity.TbFileExcelPadronMuestreo;

/**
 *
 * @author jacostap
 */
public class TbFileExcelPadronMuestreoFacade extends AbstractFacade<TbFileExcelPadronMuestreo>implements TbFileExcelPadronMuestreoFacadeLocal{
    public TbFileExcelPadronMuestreoFacade(){
        super(TbFileExcelPadronMuestreo.class);
    }

	@Override
	public List<TbFileExcelPadronMuestreo> findRange(int[] range) {
		// TODO Auto-generated method stub
		return null;
	}
}
