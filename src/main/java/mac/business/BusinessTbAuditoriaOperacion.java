package mac.business;

import org.hibernate.Session;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import comercial.entity.TbAuditoriaOperacion;
import comercial.helper.Sesion;
import mac.dao.AdministrarSolicitudesDAOLocal;
import mac.dao.AdministrarTbAuditoriaOperacionDAOLocal;

@Repository
public class BusinessTbAuditoriaOperacion implements BusinessTbAuditoriaOperacionLocal{
	
	@Autowired
	private AdministrarTbAuditoriaOperacionDAOLocal administrarTbAuditoriaOperacionDAOLocal;
	
	@Override
	public TbAuditoriaOperacion registrarAuditoria(TbAuditoriaOperacion tbAuditoriaOperacion) {
		Session s = null;
		try {
			s = Sesion.getSesionComercial();
			return administrarTbAuditoriaOperacionDAOLocal.registrarAuditoria(s, tbAuditoriaOperacion);
		} catch (Exception e) {
			throw e;
		} finally {
			Sesion.cerrarSession(s);
		}
	}
	
}