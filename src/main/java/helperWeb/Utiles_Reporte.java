/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */

package helperWeb;

import controlador.ControladorMAC;
import controlmedidores.business.ReporteBusinessLocal;
import controlmedidores.delegate.GestionDelegate;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import net.sf.jasperreports.engine.JRException;
import net.sf.jasperreports.engine.JRExporter;
import net.sf.jasperreports.engine.JRExporterParameter;
import net.sf.jasperreports.engine.JasperPrint;
import net.sf.jasperreports.engine.export.JRHtmlExporter;
import net.sf.jasperreports.engine.export.JRPdfExporter;
import net.sf.jasperreports.engine.export.JRXlsExporter;
import net.sf.jasperreports.engine.export.JRXlsExporterParameter;
import net.sf.jasperreports.view.JasperViewer;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

/**
 *
 * 
 */
@Service("utilesReporte")
public class Utiles_Reporte {
    
    GestionDelegate gestionDelegateReporte;
    @Autowired
    ReporteBusinessLocal reporteBusinessLocal;
    private static Logger verlog = LoggerFactory.getLogger(ControladorMAC.class);

    public Utiles_Reporte() {
    }

     public void generarReporte( String reporte, Map parametros ) throws SQLException, JRException{
        JasperViewer jv = null;

        JasperPrint jp = null;
        try {
            jp = gestionDelegateReporte.generarReporte( reporte , parametros);
            jv = new JasperViewer(jp, false);
            jv.setExtendedState(javax.swing.JFrame.MAXIMIZED_BOTH);
            jv.setVisible(true);
        } catch (Exception ex) {
            
        } 
    }

    public GestionDelegate getGestionDelegateReporte() {
        return gestionDelegateReporte;
    }

    public void setGestionDelegateReporte(GestionDelegate gestionDelegateReporte) {
        this.gestionDelegateReporte = gestionDelegateReporte;
    }
    
    public void generarReporteWeb(String tipo, Map<String, String> params, List<JasperPrint> listaJasper, String nomReporte, HttpServletRequest req, HttpServletResponse res, String fileName) throws ClassNotFoundException {        
        fileName = (fileName != null && !fileName.isEmpty()) ? fileName : "reporte";
        if (tipo.trim().equalsIgnoreCase("pdf")) {
            tipo = "application/pdf";
        } else if (tipo.trim().equalsIgnoreCase("xls")) {
            tipo = "application/vnd.ms-excel";
        } else {
            tipo = "text/html";
        }
        try {
            JRExporter exporter = null;
            JRExporterParameter exporterParameter = null;
            Object obj = null;
            JasperPrint jasperPrint = null;
            
            // PARA REPPRTES DIFERRENTES QUE VAN DENTRO DE OTRO REPORTE QUE TAMBIEN PUEDE CONTENER OTRO REPORTES
            if(params!=null){
                Iterator it = params.entrySet().iterator();
                List jasperPrintList = new ArrayList<JasperPrint>();
                while (it.hasNext()) {
                    Map.Entry e = (Map.Entry) it.next();
                    if (e.getValue() instanceof HashMap) {
                        Map parAux = (HashMap) e.getValue();
                        JasperPrint jasperPrintAux = reporteBusinessLocal.generarReporte(e.getKey().toString(), parAux);
                        jasperPrintList.add(jasperPrintAux);
                        System.out.println("==PK: " +e.getKey()  + " / " + e.getValue());                        
                    }            
                } 
                jasperPrint = (nomReporte != null) ? reporteBusinessLocal.generarReporte(nomReporte, params) : null; // si nomReporte is null, el reporte sera fromado por reportes indepemdientes. Si no es null, ademas de reportes independientes  hay un reporte que contiene otros reportes.
                boolean mayorAcero = jasperPrintList.size() > 0;  
                exporterParameter = (mayorAcero) ? JRExporterParameter.JASPER_PRINT_LIST : JRExporterParameter.JASPER_PRINT;
                obj = (mayorAcero) ? jasperPrintList : jasperPrint;
                if (mayorAcero && jasperPrint!=null) jasperPrintList.add(0, jasperPrint); //         
            }
            if(listaJasper!=null){
                obj = listaJasper;
                exporterParameter = JRExporterParameter.JASPER_PRINT_LIST;
            }

            HttpServletResponse response = res;
            if (req.getQueryString().indexOf("&visorpdf") == -1) response.setHeader("Content-Disposition", "attachment; filename=\"" + fileName + ".pdf\";");
            else response.setHeader("x-frame-options", "SAMEORIGIN");            
            response.setContentType(tipo);

            if ("application/pdf".equals(tipo)) {
                exporter = new JRPdfExporter();
                exporter.setParameter(exporterParameter, obj);
                exporter.setParameter(JRExporterParameter.OUTPUT_STREAM, response.getOutputStream());

            } else if ("text/html".equals(tipo)) {
                exporter = new JRHtmlExporter();
                exporter.setParameter(exporterParameter, obj);
                exporter.setParameter(JRExporterParameter.OUTPUT_WRITER, response.getWriter());
            } else if ("application/vnd.ms-excel".equals(tipo)) {
                response.setHeader("Content-Disposition", "attachment; filename=\"" + fileName + ".xls\";");
                response.setContentType(tipo);
                exporter = new JRXlsExporter();
                exporter.setParameter(exporterParameter, obj);
                exporter.setParameter(JRExporterParameter.OUTPUT_STREAM, response.getOutputStream());
                exporter.setParameter(JRXlsExporterParameter.IS_ONE_PAGE_PER_SHEET, Boolean.FALSE);
                exporter.setParameter(JRXlsExporterParameter.IS_DETECT_CELL_TYPE, Boolean.TRUE);
                exporter.setParameter(JRXlsExporterParameter.IS_WHITE_PAGE_BACKGROUND, Boolean.FALSE);
                exporter.setParameter(JRXlsExporterParameter.IS_REMOVE_EMPTY_SPACE_BETWEEN_ROWS, Boolean.TRUE);
            }
            if (exporter != null) exporter.exportReport();            

        } catch (Exception ex) {
            verlog.warn(ex.toString(), ex);
        }
    }
    
}
