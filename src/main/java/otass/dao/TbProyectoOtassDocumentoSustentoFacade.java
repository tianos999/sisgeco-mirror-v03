
package otass.dao;

import org.springframework.stereotype.Repository;

import comercial.dao.entity.AbstractFacade;
import otass.entity.TbProyectoOtassDocumentoSustento;


@Repository
public class TbProyectoOtassDocumentoSustentoFacade extends AbstractFacade<TbProyectoOtassDocumentoSustento>
		implements TbProyectoOtassDocumentoSustentoFacadeLocal {

	public TbProyectoOtassDocumentoSustentoFacade() {
		super(TbProyectoOtassDocumentoSustento.class);
	}
}
