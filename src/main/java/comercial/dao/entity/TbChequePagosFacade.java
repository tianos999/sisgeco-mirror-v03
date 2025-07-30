package comercial.dao.entity;

import org.springframework.stereotype.Repository;

import comercial.entity.TbChequePagos;

/**
 *
 * @author pk
 */
@Repository
public class TbChequePagosFacade extends AbstractFacade<TbChequePagos> implements TbChequePagosFacadeLocal {

	public TbChequePagosFacade() {
	    super(TbChequePagos.class);
	}
}