/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package controlmedidores.business;

import comercial.helper.Sesion;
import controlmedidores.dao.ReporteDAOLocal;
import java.util.List;
import java.util.Map;
import net.sf.jasperreports.engine.JasperPrint;
import org.hibernate.Session;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import pojo.entity.TableBeanBinding_DetalleMedidorZonaSICI;

@Service("reporteBusinessBean")
public class ReporteBusinessBean implements ReporteBusinessLocal {

    @Autowired
    private ReporteDAOLocal reporteDAOLocal;

    @Override
    public List<TableBeanBinding_DetalleMedidorZonaSICI> getListaDatosArchivoSICIHistoricoClienteMedidor(
            int region, int zona, String fechaIni, String fechaFin) throws RuntimeException {
        List<TableBeanBinding_DetalleMedidorZonaSICI> lista = null;
        Session session = null;
        try {
            session = Sesion.getSesionReporte();
            lista = reporteDAOLocal.buscarListaDatosArchivoSICIHistoricoClienteMedidor(session, region, zona, fechaIni, fechaFin);
        } finally {
            Sesion.cerrarSession(session);
        }
        return lista;
    }

    @Override
    public JasperPrint generarReporteSpring(String reporte, Map parametros)
            throws RuntimeException {
        Session session = null;
        JasperPrint jp = null;
        try {
            session = Sesion.getSesionReporte();
            jp = reporteDAOLocal.generarReporteSpring(session, reporte, parametros);
        } finally {
            Sesion.cerrarSession(session);
        }
        return jp;
    }

    @Override
    public JasperPrint generarReporte(String reporte, Map parametros)
            throws RuntimeException {
        Session session = null;
        JasperPrint jp = null;
        try {
            session = Sesion.getSesionReporte();
            jp = reporteDAOLocal.generarReporte(session, reporte, parametros);
        } finally {
            Sesion.cerrarSession(session);
        }
        return jp;
    }

    @Override
    public JasperPrint generarReporteSinConexion(String reporte, Map parametros, List lista)
            throws RuntimeException {
        Session session = null;
        JasperPrint jp = null;
        try {
            session = Sesion.getSesionReporte();
            jp = reporteDAOLocal.generarReporteSinConexion(session, reporte, parametros, lista);
        } finally {
            Sesion.cerrarSession(session);
        }
        return jp;
    }
}
