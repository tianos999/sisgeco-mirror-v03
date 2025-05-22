/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package controlmedidores.business;

import java.util.List;
import java.util.Map;
import net.sf.jasperreports.engine.JasperPrint;

/**
 *
 * @author USUARIO
 */
public interface ReporteBusinessLocal {

    public JasperPrint generarReporteSpring(String reporte, Map parametros) throws RuntimeException;

    public JasperPrint generarReporte(String reporte, Map parametros) throws RuntimeException;

    public JasperPrint generarReporteSinConexion(String reporte, Map parametros, List lista) throws RuntimeException;

    public java.util.List<pojo.TableBeanBinding_DetalleMedidorZonaSICI> getListaDatosArchivoSICIHistoricoClienteMedidor(int region, int zona, java.lang.String fechaIni, java.lang.String fechaFin) throws RuntimeException;
}
