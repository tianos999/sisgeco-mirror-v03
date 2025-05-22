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
import recaudacion.bancos.modelo.registros.RegistroInterpretadoCajaSullana;
import static recaudacion.bancos.util.Fechas.*;

/**
 *
 * @author Cmop
 */
public class ImportarCajaSullana implements MetodosImportacion<RegistroInterpretadoCajaSullana> {

    @Override
    public ArchivoInterpretado<RegistroInterpretadoCajaSullana> ImportarArchivo(String archivo) throws FileNotFoundException, IOException, ParseException {
        ArchivoInterpretado<RegistroInterpretadoCajaSullana> ai = new ArchivoInterpretado();
        try {
            BufferedReader buf = new BufferedReader(new FileReader(archivo));
            String string;
            //ai.setCuentaEPS(leerPrimeraLinea(buf.readLine()));
            buf.readLine();
            while ((string = buf.readLine()) != null && string.trim().length() >= 133) {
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
        Long rpta = null;
        try {
            String cuentaEPS = linea.substring(2, 13);
            rpta = Long.parseLong(cuentaEPS);
            return rpta;
        } catch (NumberFormatException e) {
            throw new NumberFormatException("No se ha logrado interpretar numero de cuenta");
        }
    }

    @Override
    public RegistroInterpretadoCajaSullana leerLinea(String linea) throws ParseException {
        /* */
        int POS_NI_INICIO = 27;
        int POS_NI_FINAL = POS_NI_INICIO + 8;
        int[] FECHA_PAGO = {131, 133, 129, 131, 125, 129};
        int[] IM_PAGO = {95, 103, 103, 105};
        int[] IM_MORA = {105, 113, 113, 115};
        int[] TOTAL = {115, 123, 123, 125};
        int[] NOMBRE_USUARIO = {35, 65};
        int[] NUMERO_OPERACION = {139, 145};
        int[] ID_OPERACION = {155, 158};
        /* */
        RegistroInterpretadoCajaSullana ri = new RegistroInterpretadoCajaSullana();
        ri.setNumInscripcion(Long.parseLong(linea.substring(POS_NI_INICIO, POS_NI_FINAL)));
        ri.setFechaPago(convertirStringDate(
                linea.substring(FECHA_PAGO[0], FECHA_PAGO[1]) + "/"
                + linea.substring(FECHA_PAGO[2], FECHA_PAGO[3]) + "/"
                + linea.substring(FECHA_PAGO[4], FECHA_PAGO[5])
        ));
        ri.setNombreUsuario(linea.substring(NOMBRE_USUARIO[0], NOMBRE_USUARIO[1]).trim());
        Double imPago = Double.parseDouble(linea.substring(IM_PAGO[0], IM_PAGO[1])) + Double.parseDouble(linea.substring(IM_PAGO[2], IM_PAGO[3])) / 100;
        Double imMora = Double.parseDouble(linea.substring(IM_MORA[0], IM_MORA[1])) + Double.parseDouble(linea.substring(IM_MORA[2], IM_MORA[3])) / 100;
        Double total = Double.parseDouble(linea.substring(TOTAL[0], TOTAL[1])) + Double.parseDouble(linea.substring(TOTAL[2], TOTAL[3])) / 100;
        String operacion = linea.substring(NUMERO_OPERACION[0], NUMERO_OPERACION[1]);
        Integer agencia = Integer.parseInt(linea.substring(ID_OPERACION[0], ID_OPERACION[1]).trim());
        ri.setnImPago(imPago);
        ri.setnImpMora(imMora);
        ri.setnTotalPago(total);
        ri.setNumOperacion(operacion);
        ri.setNumAgencia(agencia);
        return ri;
    }
    
    @Override
    public TbPlanillaBancos obtenerTbPlanillaBanco(Parametro idEntFin, String nombre, ArchivoInterpretado<RegistroInterpretadoCajaSullana> archivoInterpretado, String idUsuario) throws Exception{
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
            RegistroInterpretadoCajaSullana ri = archivoInterpretado.get(i);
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
    private static Logger verlog = LoggerFactory.getLogger(ImportarCajaSullana.class);
}
