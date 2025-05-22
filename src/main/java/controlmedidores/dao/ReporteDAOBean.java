/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package controlmedidores.dao;

import java.io.IOException;
import java.io.InputStream;
import java.sql.Connection;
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
import org.hibernate.Query;
import org.hibernate.Session;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.core.io.Resource;
import pojo.TableBeanBinding_DetalleMedidorZonaSICI;

public class ReporteDAOBean  implements ReporteDAOLocal {

    @Override
    public List<TableBeanBinding_DetalleMedidorZonaSICI> buscarListaDatosArchivoSICIHistoricoClienteMedidor(Session session,
            int region, int zona, String fechaIni, String fechaFin) throws RuntimeException {
        List<TableBeanBinding_DetalleMedidorZonaSICI> lista = null;
        Query consulta = session.getNamedQuery("TableBeanBinding_DetalleMedidorZonaSICI.getActualizacionSici2").setInteger(0, region).setInteger(1, zona).setString(2, fechaIni.trim()).setString(3, fechaFin.trim());//.createSQLQuery(cadenita).setResultTransformer(Transformers.aliasToBean(TableBeanBinding_DetalleMedidorZonaSICI.class));
        lista = consulta.list();
        return lista;
    }

    @Override
    public JasperPrint generarReporteSpring(Session session, String reporte, Map parametros)
            throws RuntimeException {
        JasperReport report = null;
        Connection cn = null;
        JasperPrint jp = null;
        try {
            cn = session.connection();
            Resource resource = helper.Utiles_Recursos.generarRecursoSpring("report/" + reporte);
            InputStream is = resource.getInputStream();
            report = (JasperReport) JRLoader.loadObject(is);
            Locale locale = new Locale("es", "PE");
            parametros.put(JRParameter.REPORT_LOCALE, locale);
            jp = JasperFillManager.fillReport(report, parametros, cn);
        } catch (JRException e) {
            verlog.warn("EXCEPTION", e);
            throw new RuntimeException(e);
        } catch (IOException e) {
            verlog.warn("EXCEPTION", e);
            throw new RuntimeException(e);
        }
        return jp;
    }

    @Override
    public JasperPrint generarReporte(Session session, String reporte, Map parametros)
            throws RuntimeException {
        JasperReport report = null;
        Connection cn = null;
        JasperPrint jp = null;
        try {
            cn = session.connection();
            Resource resource = helper.Utiles_Recursos.generarRecursoSpring("report/" + reporte);
            InputStream is = resource.getInputStream();
            report = (JasperReport) JRLoader.loadObject(is);
            Locale locale = new Locale("es", "PE");
            parametros.put(JRParameter.REPORT_LOCALE, locale);
            jp = JasperFillManager.fillReport(report, parametros, cn);
        } catch (JRException e) {
            verlog.warn("JRException", e);
            throw new RuntimeException(e);
        } catch (IOException e) {
            verlog.warn("IOException", e);
            throw new RuntimeException(e);
        }
        return jp;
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
