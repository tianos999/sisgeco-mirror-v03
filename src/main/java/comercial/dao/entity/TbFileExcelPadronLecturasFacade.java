/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package comercial.dao.entity;

import java.util.List;

import org.springframework.stereotype.Repository;

import comercial.entity.TbFileExcelPadronLecturas;

/**
 *
 * @author jacosta
 */
@Repository
public class TbFileExcelPadronLecturasFacade extends AbstractFacade<TbFileExcelPadronLecturas> implements TbFileExcelPadronLecturasFacadeLocal{

    public TbFileExcelPadronLecturasFacade() {
        super(TbFileExcelPadronLecturas.class);
    }

	@Override
	public List<TbFileExcelPadronLecturas> findRange(int[] range) {
		// TODO Auto-generated method stub
		return null;
	}
    
}
