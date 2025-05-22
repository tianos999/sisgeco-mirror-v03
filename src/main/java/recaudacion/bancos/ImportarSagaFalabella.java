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
import recaudacion.bancos.modelo.registros.RegistroInterpretadoSagaFalabella;
import static recaudacion.bancos.util.Fechas.*;

/**
 *
 * @author Cmop
 */
public class ImportarSagaFalabella implements MetodosImportacion<RegistroInterpretadoSagaFalabella> {

    @Override
    public ArchivoInterpretado<RegistroInterpretadoSagaFalabella> ImportarArchivo(String archivo) throws FileNotFoundException, IOException, ParseException {
        ArchivoInterpretado<RegistroInterpretadoSagaFalabella> ai = new ArchivoInterpretado();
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
        Long rpta;
        try {
            String cuentaEPS = linea.substring(2, 13);
            rpta = Long.parseLong(cuentaEPS);
            return rpta;
        } catch (NumberFormatException e) {
            throw new NumberFormatException("No se ha logrado interpretar numero de cuenta");
        }
    }

    @Override
    public RegistroInterpretadoSagaFalabella leerLinea(String linea) throws ParseException {
        /* */
        int POS_NI_INICIO = 21;
        int POS_NI_FINAL = POS_NI_INICIO + 8;
        int[] FECHA_PAGO = {120, 122, 118, 120, 114, 118};
        int[] IM_PAGO = {66, 76, 76, 78};
        RegistroInterpretadoSagaFalabella ri = new RegistroInterpretadoSagaFalabella();
        ri.setNumInscripcion(Long.parseLong(linea.substring(POS_NI_INICIO, POS_NI_FINAL)));
        ri.setFechaPago(convertirStringDate(
                linea.substring(FECHA_PAGO[0], FECHA_PAGO[1]) + "/"
                + linea.substring(FECHA_PAGO[2], FECHA_PAGO[3]) + "/"
                + linea.substring(FECHA_PAGO[4], FECHA_PAGO[5])
        ));
//        ri.setFechaVencimiento(convertirStringDate(linea.substring(71, 73) + "/" + linea.substring(69, 71) + "/" + linea.substring(65, 69)));
        Double imPago = Double.parseDouble(linea.substring(IM_PAGO[0], IM_PAGO[1])) + Double.parseDouble(linea.substring(IM_PAGO[2], IM_PAGO[3])) / 100;
        ri.setnImPago(imPago);
        return ri;
    }
    
    @Override
    public TbPlanillaBancos obtenerTbPlanillaBanco(Parametro idEntFin, String nombre, ArchivoInterpretado<RegistroInterpretadoSagaFalabella> archivoInterpretado, String idUsuario) throws Exception{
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
            RegistroInterpretadoSagaFalabella ri = archivoInterpretado.get(i);
            pbd = new TbPlanillaBancosDetalle();
            pbd.setNumInscripcion(ri.getNumInscripcion());
            pbd.setFechaRealPago(ri.getFechaPago());
            pbd.setFlagProcesadoCompleto(Boolean.FALSE);
            pbd.setMontoOriginal(new BigDecimal(ri.getnImPago().toString()));
            pbd.setMontoActual(new BigDecimal(ri.getnImPago().toString()));
            pbd.setMomentoUltimoProceso(new Fecha().getDate());
            pbd.setTbPlanillaBancos(pb);
            lDetalles.add(pbd);
        }
        pb.setTbPlanillaBancosDetalleCollection(lDetalles);
        return pb;
    }
    private static Logger verlog = LoggerFactory.getLogger(ImportarSagaFalabella.class);
}
