/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package mac.dao;

import org.hibernate.Session;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Repository;

/**
 *
 * @author pjatoche
 */

@Repository
public class ValeMACDAO implements ValeMACDAOLocal {

	public Session session;
	private static Logger verlog = LoggerFactory.getLogger(ValeMACDAO.class);

	@Override
	public String getZonal(Session s, long id_corr_vale) throws RuntimeException {
		String zonal = "";
		try {
			zonal = s.createNativeQuery("select * from f_get_zonal(:id_corr_vale)", String.class)
					.setParameter("id_corr_vale", id_corr_vale)
					.uniqueResultOptional()
					.orElse("");
			
		} catch (RuntimeException e) {
			verlog.warn("AdministrarZonalDAO-------->" + e.getMessage());
			throw e;
		}
		return zonal;
	}
}
