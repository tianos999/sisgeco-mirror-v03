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
import java.util.Date;
import java.util.List;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import recaudacion.bancos.modelo.archivos.ArchivoInterpretado;
import recaudacion.bancos.modelo.registros.RegistroInterpretadoContinental;
import static recaudacion.bancos.util.Fechas.*;

/**
 *
 * @author Cmop
 */
public class ImportarContinental implements MetodosImportacion<RegistroInterpretadoContinental> {

    /**
     * En el caso del banco continental la primera y la ultima linea se deben
     * omitir pues representan cabecera y totalizador respectivamente. Las filas
     * intermedias representan los datos de cobranza por cada usuario.
     *
     * @param archivo
     * @return
     * @throws FileNotFoundException
     * @throws IOException
     */
    @Override
    public ArchivoInterpretado<RegistroInterpretadoContinental> ImportarArchivo(String archivo) throws FileNotFoundException, IOException, ParseException {
        ArchivoInterpretado<RegistroInterpretadoContinental> ai = new ArchivoInterpretado();
        try {
            BufferedReader buf = new BufferedReader(new FileReader(archivo));
            String string;
//            ai.setFechaCobranza(leerPrimeraLinea(buf.readLine()));
            leerPrimeraLinea(buf.readLine());
            while ((string = buf.readLine()) != null && string.trim().length() >= 139) {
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
    public RegistroInterpretadoContinental leerLinea(String linea) throws ParseException {
        RegistroInterpretadoContinental ri = new RegistroInterpretadoContinental();
        Long numInscripcion = Long.parseLong(linea.substring(32, 40));
        ri.setNumInscripcion(numInscripcion);
        Double impTot = Double.parseDouble(linea.substring(80, 93));
        impTot += (Double.parseDouble(linea.substring(93, 95)) / 100);
        ri.setnTotalPago(impTot);
        Date fechaCancelado = convertirStringDate(
                linea.substring(141, 143) + "/"
                + linea.substring(139, 141) + "/"
                + linea.substring(135, 139)
        );
        ri.setFechaPago(fechaCancelado);
        return ri;
    }

    /**
     * En el caso del BIF la primera line contiene cabecera, de la cual se
     * extraera la fecha de cobranza
     *
     * @param linea
     * @return
     */
    @Override
    public Date leerPrimeraLinea(String linea) {
        Long rpta = null;
        try {
            StringBuilder fechaCobranza = new StringBuilder();
            fechaCobranza.append(linea.substring(25, 27)).append("/");
            fechaCobranza.append(linea.substring(23, 25)).append("/");
            fechaCobranza.append(linea.substring(19, 23));
            return convertirStringDate(fechaCobranza.toString());
        } catch (NumberFormatException e) {
            throw new NumberFormatException("No se ha logrado interpretar numero de cuenta");
        } catch (ParseException ex) {
            throw new IllegalArgumentException("No se ha podido leer la fecha de Cobranza");
        }
    }
    
    @Override
    public TbPlanillaBancos obtenerTbPlanillaBanco(Parametro idEntFin, String nombre, ArchivoInterpretado<RegistroInterpretadoContinental> archivoInterpretado, String idUsuario) throws Exception{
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
            RegistroInterpretadoContinental ri = archivoInterpretado.get(i);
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
    
    private static Logger verlog = LoggerFactory.getLogger(ImportarContinental.class);

}
