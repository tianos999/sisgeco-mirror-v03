/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package controlmedidores.dao;

import java.io.IOException;
import java.io.InputStream;
import java.sql.Connection;
import java.sql.SQLException;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import net.sf.jasperreports.engine.JRException;
import net.sf.jasperreports.engine.JRParameter;
import net.sf.jasperreports.engine.JasperFillManager;
import net.sf.jasperreports.engine.JasperPrint;
import net.sf.jasperreports.engine.JasperReport;
import net.sf.jasperreports.engine.data.JRBeanCollectionDataSource;
import net.sf.jasperreports.engine.util.JRLoader;
import org.hibernate.query.Query;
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
        List<TableBeanBinding_DetalleMedidorZonaSICI> lista = null;
        Query consulta = session.createNamedQuery("TableBeanBinding_DetalleMedidorZonaSICI.getActualizacionSici2")
    		.setParameter(0, region)
    		.setParameter(1, zona)
    		.setParameter(2, fechaIni.trim())
    		.setParameter(3, fechaFin.trim());
        

        lista = consulta.list();
        return lista;
    }

    @Override
    public JasperPrint generarReporteSpring(Session session, String reporte, Map parametros)
            throws RuntimeException {
        
        session.doReturningWork(connection -> {
	        try {
	        	
	        	Connection cn = null;
	        	JasperReport report = null;
	        	JasperPrint jp = null;
	        	
		        Resource resource = helper.Utiles_Recursos.generarRecursoSpring("report/" + reporte);
		        InputStream is = resource.getInputStream();
		        report = (JasperReport) JRLoader.loadObject(is);
		        Locale locale = new Locale("es", "PE");
		        parametros.put(JRParameter.REPORT_LOCALE, locale);
		        jp = JasperFillManager.fillReport(report, parametros, cn);
		        
		        return jp;
		        
	        } catch (JRException e) {
	            verlog.warn("EXCEPTION", e);
	            throw new RuntimeException(e);
	        } catch (IOException e) {
	            verlog.warn("EXCEPTION", e);
	            throw new RuntimeException(e);
	        }
        });
        
        return null;
    }

    @Override
    public JasperPrint generarReporte(Session session, String reporte, Map parametros)
            throws RuntimeException {

        session.doReturningWork(connection -> {
	        try {
	        	
	        	Connection cn = null;
	        	JasperReport report = null;
	        	JasperPrint jp = null;
	        	
	            Resource resource = helper.Utiles_Recursos.generarRecursoSpring("report/" + reporte);
	            InputStream is = resource.getInputStream();
	            report = (JasperReport) JRLoader.loadObject(is);
	            Locale locale = new Locale("es", "PE");
	            parametros.put(JRParameter.REPORT_LOCALE, locale);
	            jp = JasperFillManager.fillReport(report, parametros, cn);
		        
		        return jp;
		        
	        } catch (JRException e) {
	            verlog.warn("EXCEPTION", e);
	            throw new RuntimeException(e);
	        } catch (IOException e) {
	            verlog.warn("EXCEPTION", e);
	            throw new RuntimeException(e);
	        }
        });
        
        return null;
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
