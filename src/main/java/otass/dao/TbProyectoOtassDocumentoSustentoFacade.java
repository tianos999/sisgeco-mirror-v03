
package otass.dao;

import java.util.List;

import org.springframework.stereotype.Repository;

import comercial.dao.entity.AbstractFacade;
import otass.entity.TbProyectoOtassDocumentoSustento;


@Repository
public class TbProyectoOtassDocumentoSustentoFacade extends AbstractFacade<TbProyectoOtassDocumentoSustento>
		implements TbProyectoOtassDocumentoSustentoFacadeLocal {

	public TbProyectoOtassDocumentoSustentoFacade() {
		super(TbProyectoOtassDocumentoSustento.class);
	}

	@Override
	public List<TbProyectoOtassDocumentoSustento> findRange(int[] range) {
		// TODO Auto-generated method stub
		return null;
	}
}
