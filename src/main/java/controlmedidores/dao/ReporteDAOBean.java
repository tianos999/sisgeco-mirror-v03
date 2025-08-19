package controlmedidores.dao;

import java.io.IOException;
import java.io.InputStream;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import net.sf.jasperreports.engine.*;
import net.sf.jasperreports.engine.data.JRBeanCollectionDataSource;
import net.sf.jasperreports.engine.util.JRLoader;
import org.hibernate.Session;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.core.io.Resource;
import org.springframework.stereotype.Repository;
import pojo.entity.TableBeanBinding_DetalleMedidorZonaSICI;

@Repository
public class ReporteDAOBean  implements ReporteDAOLocal {

    @Override
    public List<TableBeanBinding_DetalleMedidorZonaSICI> buscarListaDatosArchivoSICIHistoricoClienteMedidor(Session session,
            int region, int zona, String fechaIni, String fechaFin) throws RuntimeException {
        return session.createNamedQuery("TableBeanBinding_DetalleMedidorZonaSICI.getActualizacionSici2", TableBeanBinding_DetalleMedidorZonaSICI.class)
    		.setParameter("region", region)
    		.setParameter("zona", zona)
    		.setParameter("fechaIni", fechaIni.trim())
    		.setParameter("fechaFin", fechaFin.trim()).list();
    }

    @Override
    public JasperPrint generarReporteSpring(Session session, String reporte, Map parametros) throws RuntimeException {
		try {
			return session.doReturningWork(connection -> {
				try {
					Resource resource = helper.Utiles_Recursos.generarRecursoSpring("report/" + reporte);
					InputStream is = resource.getInputStream();
					JasperReport report = (JasperReport) JRLoader.loadObject(is);

					Locale locale = new Locale("es", "PE");
					parametros.put(JRParameter.REPORT_LOCALE, locale);
					JasperPrint jp = JasperFillManager.fillReport(report, parametros, connection);
					return jp;
				} catch (JRException | IOException e) {
					verlog.warn("EXCEPTION", e);
					throw new RuntimeException(e);
				}
			});
		} catch (RuntimeException e) {
			throw e;
		}

    }

	@Override
	public JasperPrint generarReporte(Session session, String reporte, Map parametros) throws RuntimeException {
		try {
			return session.doReturningWork(connection -> {
				try {
					Resource resource = helper.Utiles_Recursos.generarRecursoSpring("report/" + reporte);
					InputStream is = resource.getInputStream();
					JasperReport report = (JasperReport) JRLoader.loadObject(is);

					Locale locale = new Locale("es", "PE");
					parametros.put(JRParameter.REPORT_LOCALE, locale);
					JasperPrint jp = JasperFillManager.fillReport(report, parametros, connection);
					return jp;
				} catch (JRException | IOException e) {
					verlog.warn("EXCEPTION", e);
					throw new RuntimeException(e);
				}
			});
		} catch (RuntimeException e) {
			throw e;
		}
	}

    @Override
    public JasperPrint generarReporteSinConexion(Session session, String reporte, Map parametros, List lista)
            throws RuntimeException {
        JasperReport report = null;
        JasperPrint jp = null;
        try {
            Resource resource = helper.Utiles_Recursos.generarRecursoSpring("report/" + reporte);
            InputStream is = resource.getInputStream();
            report = (JasperReport) JRLoader.loadObject(is);
            jp = JasperFillManager.fillReport(report, parametros, new JRBeanCollectionDataSource(lista));
        } catch (JRException e) {
            verlog.warn("SQLException", e);
            throw new RuntimeException(e);
        } catch (IOException e) {
            verlog.warn("SQLException", e);
            throw new RuntimeException(e);
        }
        return jp;
    }
    private static Logger verlog = LoggerFactory.getLogger(ReporteDAOBean.class);
}
