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
import recaudacion.bancos.modelo.registros.RegistroInterpretadoCajaPiura;
import static recaudacion.bancos.util.Fechas.*;

/**
 *
 * @author Cmop
 */
public class ImportarCajaPiura implements MetodosImportacion<RegistroInterpretadoCajaPiura> {

    @Override
    public ArchivoInterpretado<RegistroInterpretadoCajaPiura> ImportarArchivo(String archivo) throws FileNotFoundException, IOException, ParseException {
        ArchivoInterpretado<RegistroInterpretadoCajaPiura> ai = new ArchivoInterpretado();
        try {
            BufferedReader buf = new BufferedReader(new FileReader(archivo));
            String string;
            //ai.setCuentaEPS(leerPrimeraLinea(buf.readLine()));
            buf.readLine();
            while ((string = buf.readLine()) != null && string.trim().length() >= 184) {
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
    public RegistroInterpretadoCajaPiura leerLinea(String linea) throws ParseException {
        /* */
        int POS_NI_INICIO = 62;
        int POS_NI_FINAL = POS_NI_INICIO + 24;
        /* */
        RegistroInterpretadoCajaPiura ri = new RegistroInterpretadoCajaPiura();
        ri.setNumInscripcion(Long.parseLong(linea.substring(POS_NI_INICIO, POS_NI_FINAL).trim()));
        ri.setFechaPago(convertirStringDate(linea.substring(282, 284) + "/" + linea.substring(284, 286) + "/" + linea.substring(286, 290)));
//        Double imPago = Double.parseDouble(linea.substring(352, 364).replace(",", ""));
        Double total = Double.parseDouble(linea.substring(352, 362)) + Double.parseDouble(linea.substring(362, 364)) / 100;
//        ri.setnImPago(imPago);
        ri.setnTotalPago(total);
        return ri;
    }
    
    @Override
    public TbPlanillaBancos obtenerTbPlanillaBanco(Parametro idEntFin, String nombre, ArchivoInterpretado<RegistroInterpretadoCajaPiura> archivoInterpretado, String idUsuario) throws Exception{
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
            RegistroInterpretadoCajaPiura ri = archivoInterpretado.get(i);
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
    
    private static Logger verlog = LoggerFactory.getLogger(ImportarCajaPiura.class);
}
