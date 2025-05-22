/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package helper;

import controlador.ControladorMAC;
import java.util.Locale;
import java.util.concurrent.atomic.AtomicReference;
import javax.print.DocFlavor;
import javax.print.DocPrintJob;
import javax.print.PrintException;
import javax.print.PrintService;
import javax.print.PrintServiceLookup;
import javax.print.SimpleDoc;
import javax.print.attribute.AttributeSet;
import javax.print.attribute.DocAttributeSet;
import javax.print.attribute.HashPrintRequestAttributeSet;
import javax.print.attribute.PrintRequestAttributeSet;
import javax.print.attribute.standard.JobName;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 *
 * @author denyl
 */
public class Impresora {
    
    private final String nombreImpresora;
    private final int numColumnasPapel;    
    private static final Logger verlog = LoggerFactory.getLogger(ControladorMAC.class);

    
    public Impresora(String nombreImpresora, int numColumnasPapel){
        this.nombreImpresora = nombreImpresora;
        this.numColumnasPapel = numColumnasPapel;
    }
    
    public String imprimirImpresora(String cadena) {
        String rpta = "NOPE";
        SimpleDoc doc = null;
        PrintService ps = null;
        
        try {
            
            AtomicReference<DocFlavor> docFlavor = new AtomicReference(DocFlavor.BYTE_ARRAY.AUTOSENSE);
            AtomicReference<DocAttributeSet> docAttr = new AtomicReference((Object)null);
            AtomicReference<PrintRequestAttributeSet> reqAttr = new AtomicReference(new HashPrintRequestAttributeSet());
            AtomicReference<String> jobName = new AtomicReference("ticket");            
            doc = new SimpleDoc(cadena.getBytes(), (DocFlavor)docFlavor.get(), (DocAttributeSet)docAttr.get());
            ((PrintRequestAttributeSet)reqAttr.get()).add(new JobName((String)jobName.get(), Locale.getDefault()));        
            PrintService[] arrayPrinters = PrintServiceLookup.lookupPrintServices((DocFlavor)null, (AttributeSet)null);           
            for(int i$ = 0; i$ < arrayPrinters.length; ++i$) {
               PrintService printService = arrayPrinters[i$];
               if (printService.getName().trim().toLowerCase().equals(nombreImpresora)) {
                  ps = printService;
                  break;
               }
            }
            if (ps == null) return "No se encontro Ticketera: " + nombreImpresora;                   
            DocPrintJob pj = ps.createPrintJob();
            pj.print(doc, (PrintRequestAttributeSet)reqAttr.get()); // IMPRIME
            rpta = "IMPOK";
        
        } catch (PrintException ex) {
            verlog.warn("PrintException: ", ex);
            return ex.getMessage();
         }
        return rpta;
    }
    
    public String centrarTexto(String texto){
        
        int numColumnasAux = this.numColumnasPapel - 1;
        int mitadColumnas = (numColumnasAux/2);
        int tamanoTexto = texto.length();
        int tamanoTextoAux = tamanoTexto - 1;
        int mitadTexto = (tamanoTextoAux/2);
        int numEspaciosEnBlancoParaCentrar = mitadColumnas - mitadTexto;
        String espaciosEnBlancoParaCentrar = "";
        for (int i = 0; i < numEspaciosEnBlancoParaCentrar; i++) espaciosEnBlancoParaCentrar +=" ";                                    
        texto = espaciosEnBlancoParaCentrar + texto;
        return texto;
    }
    
    public String acortarTexto(String texto){
        if (texto.length()>this.numColumnasPapel) texto = texto.substring(0, -1);         
        return texto;
    }
    
}
