/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package recaudacion.bancos;

import comercial.entity.TbPlanillaBancos;
import comercial.entity.TbPlanillaBancosDetalle;
import comercial.helper.Parametro;
import helper.Fecha;
import java.io.BufferedReader;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;
import java.math.BigDecimal;
import java.text.ParseException;
import java.util.ArrayList;
import java.util.List;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import recaudacion.bancos.modelo.archivos.ArchivoInterpretado;
import recaudacion.bancos.modelo.registros.RegistroInterpretadoCrediBcp;
import static recaudacion.bancos.util.Fechas.*;
import recaudacion.bancos.util.ParametrosBanco;
/**
 *
 * @author cpulachev8
 */
public class ImportarCrediBcp implements MetodosImportacion<RegistroInterpretadoCrediBcp> {

    @Override
    public ArchivoInterpretado<RegistroInterpretadoCrediBcp> ImportarArchivo(String archivo) throws FileNotFoundException, IOException, ParseException {
        ArchivoInterpretado<RegistroInterpretadoCrediBcp> ai = new ArchivoInterpretado();
        try {
            BufferedReader buf = new BufferedReader(new FileReader(archivo));
            String string;
            /*Archivo no tiene cabecera, como los demás archivos de banco*/   
            while ((string = buf.readLine()) != null && string.trim().length() >= 104) {
                if(esPagoAceptadoCrediBcp(string)){
                    ai.add(leerLinea(string.trim()));
                }                
            }
        } catch (FileNotFoundException ex) {
            throw new FileNotFoundException("No se ha podido Acceder al archivo:" + archivo);
        } catch (IOException ex) {
            throw new IOException("No se ha podico leer el archivo");
        }
        return ai;
    }
    
    @Override
    public Long leerPrimeraLinea(String linea) throws NumberFormatException {
        return null;
    }
    
    private Boolean esPagoAceptadoCrediBcp(String linea){
        int SIMB_ACEP_INI = 191;
        int SIMB_ACEP_FIN = SIMB_ACEP_INI + 1;
        String cAceptado = linea.substring(SIMB_ACEP_INI,SIMB_ACEP_FIN);  
        return ParametrosBanco.SimboloPagoAceptado_CrediBcp.compare(cAceptado);
    }
    
    @Override
    public RegistroInterpretadoCrediBcp leerLinea(String linea) throws ParseException {
        /* */
        int POS_NI_INICIO = 34;
        int POS_NI_FINAL = POS_NI_INICIO + 8;
        int[] FECHA_PAGO = {9, 11, 7, 9, 3, 7};
        int[] IM_PAGO = {73, 86, 86, 88};
        int[] IM_MORA = {88, 101, 101, 103};
        int[] TOTAL = {79, 92, 92, 94};
        /* */
        RegistroInterpretadoCrediBcp ri = new RegistroInterpretadoCrediBcp();
        ri.setNumInscripcion(Long.parseLong(linea.substring(POS_NI_INICIO, POS_NI_FINAL).trim()));        
        ri.setFechaPago(convertirStringDate(
                linea.substring(FECHA_PAGO[0], FECHA_PAGO[1]) + "/"
                + linea.substring(FECHA_PAGO[2], FECHA_PAGO[3]) + "/"
                + linea.substring(FECHA_PAGO[4], FECHA_PAGO[5])
        ));
        verlog.info("suministro "+ ri.getNumInscripcion());
        verlog.info("Fecha Pago "+ ri.getFechaPago());
        Double total = Double.parseDouble(linea.substring(TOTAL[0], TOTAL[1])) + Double.parseDouble(linea.substring(TOTAL[2], TOTAL[3])) / 100;
        ri.setnTotalPago(total);
        verlog.info("Monto "+ ri.getnTotalPago());
        return ri;
    }
    
    @Override
    public TbPlanillaBancos obtenerTbPlanillaBanco(Parametro idEntFin, String nombre, ArchivoInterpretado<RegistroInterpretadoCrediBcp> archivoInterpretado, String idUsuario) throws Exception{
        verlog.info("Obteniendo planilla "+nombre);
        TbPlanillaBancos pb = new TbPlanillaBancos();
        TbPlanillaBancosDetalle pbd;
        List<TbPlanillaBancosDetalle> lDetalles = new ArrayList<TbPlanillaBancosDetalle>();
        pb.setNombrePlanilla(nombre);
        pb.setIdEntidadFinancieraT(idEntFin.getVal());
        pb.setIdUsuarioProceso(idUsuario);
        pb.setFlagProcesadoCompleto(Boolean.FALSE);
        pb.setFechaPlanilla(new Fecha(Fecha.formatearPlanillaAFecha(nombre)).getDate());//nombre de la planilla es la fecha de la planilla
        pb.setFechaRegistro(new Fecha().getDate());
        for(int i = 0; i<archivoInterpretado.size(); i++){
            RegistroInterpretadoCrediBcp ri = archivoInterpretado.get(i);
            pbd = new TbPlanillaBancosDetalle();
            pbd.setNumInscripcion(ri.getNumInscripcion());
            pbd.setFechaRealPago(ri.getFechaPago());
            pbd.setFlagProcesadoCompleto(Boolean.FALSE);
            pbd.setMontoOriginal(new BigDecimal(ri.getnTotalPago().toString()));
            pbd.setMontoActual(new BigDecimal(ri.getnTotalPago().toString()));
            pbd.setMomentoUltimoProceso(new Fecha().getDate());
            pbd.setTbPlanillaBancos(pb);
            lDetalles.add(pbd);
        }
        pb.setTbPlanillaBancosDetalleCollection(lDetalles);
        return pb;
    }
    
    private static Logger verlog = LoggerFactory.getLogger(ImportarCrediBcp.class);
}
