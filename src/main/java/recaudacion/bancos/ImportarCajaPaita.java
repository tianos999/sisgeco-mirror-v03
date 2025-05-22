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
import recaudacion.bancos.modelo.registros.RegistroInterpretadoCajaPaita;
import recaudacion.bancos.util.Fechas;

/**
 *
 * @author cpulachev8
 */
public class ImportarCajaPaita implements MetodosImportacion<RegistroInterpretadoCajaPaita>{
    
    @Override
    public ArchivoInterpretado<RegistroInterpretadoCajaPaita> ImportarArchivo(String archivo) throws FileNotFoundException, IOException, ParseException{
        ArchivoInterpretado<RegistroInterpretadoCajaPaita> ai = new ArchivoInterpretado();
        try {
            BufferedReader buf = new BufferedReader(new FileReader(archivo));
            String string;
            ai.setCuentaEPS(leerPrimeraLinea(buf.readLine()));
            while ((string = buf.readLine()) != null && string.trim().length() >= 118) {
                ai.add(leerLinea(string));            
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
        Long rpta ;
        try {
            String cuentaEPS = linea.substring(2, 13);
            rpta = Long.parseLong(cuentaEPS);
            return rpta;
        } catch (NumberFormatException e) {
            throw new NumberFormatException("No se ha logrado interpretar numero de cuenta");
        }
    }
    
    @Override
    public RegistroInterpretadoCajaPaita leerLinea(String linea) throws ParseException {
        /* */
        int POS_NI_INICIO = 82;
        int POS_NI_FINAL = POS_NI_INICIO + 8;
        int[] FECHA_PAGO = {181, 183, 179, 181, 175, 179};
        int[] IM_PAGO = {73, 86, 86, 88};
        int[] IM_MORA = {88, 101, 101, 103};
        int[] TOTAL = {117, 130, 130, 132};
        /* */
        RegistroInterpretadoCajaPaita ri = new RegistroInterpretadoCajaPaita();
        ri.setNumInscripcion(Long.parseLong(linea.substring(POS_NI_INICIO, POS_NI_FINAL).trim()));
        verlog.info("Suministro "+ ri.getNumInscripcion());        
        ri.setFechaPago(Fechas.convertirStringDate(
                linea.substring(FECHA_PAGO[0], FECHA_PAGO[1]) + "/"
                + linea.substring(FECHA_PAGO[2], FECHA_PAGO[3]) + "/"
                + linea.substring(FECHA_PAGO[4], FECHA_PAGO[5])
        ));        
        Double total = Double.parseDouble(linea.substring(TOTAL[0], TOTAL[1])) + Double.parseDouble(linea.substring(TOTAL[2], TOTAL[3])) / 100;
        ri.setnTotalPago(total);
        return ri;
    }
    
    @Override
    public TbPlanillaBancos obtenerTbPlanillaBanco(Parametro idEntFin, String nombre, ArchivoInterpretado<RegistroInterpretadoCajaPaita> archivoInterpretado, String idUsuario) throws Exception{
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
            RegistroInterpretadoCajaPaita ri = archivoInterpretado.get(i);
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
    
    private static Logger verlog = LoggerFactory.getLogger(ImportarCajaPaita.class);
}
