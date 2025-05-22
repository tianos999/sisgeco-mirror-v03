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
import recaudacion.bancos.modelo.registros.RegistroInterpretadoBanBif;
import recaudacion.bancos.util.Fechas;

/**
 *
 * @author jacostap
 */
public class ImportarBanBif implements MetodosImportacion<RegistroInterpretadoBanBif>{
    @Override
    public ArchivoInterpretado<RegistroInterpretadoBanBif> ImportarArchivo(String archivo) throws FileNotFoundException, IOException, ParseException{
        ArchivoInterpretado<RegistroInterpretadoBanBif> ai = new ArchivoInterpretado();
        try {
            BufferedReader buf = new BufferedReader(new FileReader(archivo));
            String string;
//            ai.setCuentaEPS(leerPrimeraLinea(buf.readLine()));
            while ((string = buf.readLine()) != null && string.trim().length() >= 222) {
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
    public RegistroInterpretadoBanBif leerLinea(String linea) throws ParseException {
        /* */
        int POS_NI_INICIO = 20;
        int POS_NI_FINAL = POS_NI_INICIO + 8;
        int POS_TOTAL_PAGO_INICIO = 221;
        int POS_TOTAL_PAGO_FINAL = POS_TOTAL_PAGO_INICIO + 14;
        int POS_FECHA_INICIO = 235;
        int POS_FECHA_FINAL = POS_FECHA_INICIO + 10;
        String numInscripcion = "";
        String fechaPago = "";
        String totalPago = "";
        /* */
        numInscripcion = linea.substring(POS_NI_INICIO, POS_NI_FINAL);
        fechaPago = linea.substring(POS_FECHA_INICIO, POS_FECHA_FINAL);
        totalPago = linea.substring(POS_TOTAL_PAGO_INICIO, POS_TOTAL_PAGO_FINAL);
        verlog.info("***numInscripcion: "+ numInscripcion);
        verlog.info("***fechaPago: "+ fechaPago);
        verlog.info("***totalPago: "+ totalPago);
        RegistroInterpretadoBanBif ri = new RegistroInterpretadoBanBif();
        ri.setNumInscripcion(Long.parseLong(numInscripcion.trim()));
        ri.setFechaPago(Fechas.convertirStringDate(fechaPago));
        Double total = Double.parseDouble(totalPago);
        ri.setnTotalPago(total);
        return ri;
    }
    
    @Override
    public TbPlanillaBancos obtenerTbPlanillaBanco(Parametro idEntFin, String nombre, ArchivoInterpretado<RegistroInterpretadoBanBif> archivoInterpretado, String idUsuario) throws Exception{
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
            RegistroInterpretadoBanBif ri = archivoInterpretado.get(i);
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
