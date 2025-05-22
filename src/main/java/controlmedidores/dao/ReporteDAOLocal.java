/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package controlmedidores.dao;

import java.util.List;
import java.util.Map;
import net.sf.jasperreports.engine.JasperPrint;
import org.hibernate.Session;

/**
 *
 * @author USUARIO
 */
public interface ReporteDAOLocal {

    public JasperPrint generarReporteSpring(Session session, String reporte, Map parametros) throws RuntimeException;

    public JasperPrint generarReporte(Session session, String reporte, Map parametros) throws  RuntimeException;

    public JasperPrint generarReporteSinConexion(Session session, String reporte, Map parametros, List lista) throws RuntimeException;

    public java.util.List<pojo.TableBeanBinding_DetalleMedidorZonaSICI> buscarListaDatosArchivoSICIHistoricoClienteMedidor(Session session, int region, int zona, java.lang.String fechaIni, java.lang.String fechaFin) throws RuntimeException;
}
