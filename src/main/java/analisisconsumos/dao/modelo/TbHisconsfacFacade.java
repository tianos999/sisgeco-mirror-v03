/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */

package analisisconsumos.dao.modelo;

import java.util.List;

import org.hibernate.Session;
import org.springframework.stereotype.Repository;
import org.springframework.stereotype.Service;

import comercial.entity.TbHisconsfac;

/**
 *
 * @author vanessa
 */
@Repository
public class TbHisconsfacFacade implements TbHisconsfacFacadeLocal {

	@Override
	public void create(Session s, TbHisconsfac tbHisconsfac) {
		throw new UnsupportedOperationException("Not supported yet.");
	}

	@Override
	public void edit(Session s, TbHisconsfac tbHisconsfac) {
		throw new UnsupportedOperationException("Not supported yet.");
	}

	@Override
	public void remove(Session s, TbHisconsfac tbHisconsfac) {
		throw new UnsupportedOperationException("Not supported yet.");
	}

	@Override
	public TbHisconsfac find(Session s, Object id) {
		throw new UnsupportedOperationException("Not supported yet.");
	}

	@Override
	public List<TbHisconsfac> findAll(Session s) {
		throw new UnsupportedOperationException("Not supported yet.");
	}

	@Override
	public List<TbHisconsfac> findRange(int[] range) {
		throw new UnsupportedOperationException("Not supported yet.");
	}

	@Override
	public int count(Session s) {
		throw new UnsupportedOperationException("Not supported yet.");
	}

}
