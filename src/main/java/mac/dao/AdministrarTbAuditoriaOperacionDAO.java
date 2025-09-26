package mac.dao;

import org.hibernate.HibernateException;
import org.hibernate.Session;
import org.hibernate.Transaction;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import comercial.dao.entity.TbAuditoriaOperacionFacadeLocal;
import comercial.entity.TbAuditoriaOperacion;
import comercial.entity.TbSeguimientoSolicitudServicio;
import helper.Ses;

@Repository
public class AdministrarTbAuditoriaOperacionDAO implements AdministrarTbAuditoriaOperacionDAOLocal {
	private static Logger verlog = LoggerFactory.getLogger(AdministrarSolicitudesDAO.class);
	
	@Autowired
	TbAuditoriaOperacionFacadeLocal tbAuditoriaOperacionFacadeLocal;
	
	@Override
	  public TbAuditoriaOperacion registrarAuditoria(Session s, TbAuditoriaOperacion tbAuditoriaOperacion) {
	    
	    Transaction tx = Ses.beginTransaction(s);
	    
	    try {
	    	s.persist(tbAuditoriaOperacion);
	      s.flush();
	      tx.commit();
	      return tbAuditoriaOperacion;
	      
	    } catch (HibernateException e) {
	      verlog.warn("AdministrarTbAuditoriaOperacionDAO-------->" + e.getMessage());
	      if (tx != null) {
	        tx.rollback();
	      }
	      throw e;
	    }catch (Exception ex) {
		      verlog.warn("AdministrarTbAuditoriaOperacionDAO-------->" + ex.getMessage());

		}
	    return new TbAuditoriaOperacion();
	  }
}
