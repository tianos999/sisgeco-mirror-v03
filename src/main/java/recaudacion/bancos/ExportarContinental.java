/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package recaudacion.bancos;

import helper.Fecha;
import helper.Utiles_Cadena;
import java.math.BigDecimal;
import java.util.Date;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import pojo.RegistroBanco;
import recaudacion.bancos.util.ParametrosBanco;

/**
 *
 * @author cpulachev8
 */
public class ExportarContinental implements ExportadorBancos{
           
    private static Logger verlog = LoggerFactory.getLogger(ExportarContinental.class);
    
    @Override
    public String getNombreArchivo() {
        Fecha now = new Fecha();
        return ParametrosBanco.NombreArchivo_Continental.getId()+String.format("%02d", now.getDiaMes())+String.format("%02d", now.getMes() + 1) + ".TXT";
    }

    @Override
    public String generarCabeceraArchivo(long cantRegistros, BigDecimal totalEnvio) {
        verlog.info("Obteniendo cabecera Continental");
        String sHead;
        Fecha now = new Fecha();
        sHead = ParametrosBanco.TipoRegistroCabecera_Continental.getId() + ParametrosBanco.RUC_EPS.getId()
                + ParametrosBanco.CodigoIdentificador_Continental.getId() + ParametrosBanco.CodigoMoneda_Continental.getId()
                + Fecha.getFechaBanco(now.getDate()) + ParametrosBanco.CodigoRefresco_Continental.getId();
        return sHead;
    }

    @Override
    public String generarDetalleArchivo(RegistroBanco regBco) {
        verlog.info("Obteniendo registros para archivo Continental");
        String sDetalle;
        Fecha per = new Fecha(regBco.getFechaEmision());
        Fecha siguienteMes = new Fecha(per.sumarMesesFecha(per.getDate(), 1));
        Date ultimoDiaMes = siguienteMes.sumarDiasFecha(siguienteMes.getDate(), -1);
        String[] sMonto = regBco.getTotalDeuda().toString().split("\\.");
        String eMonto = String.format("%013d", Integer.parseInt(sMonto[0]));
        String dMonto = sMonto.length == 1 ? "00" : String.format("%02d", Integer.parseInt(sMonto[1]));
        sDetalle = "\n" + ParametrosBanco.TipoRegistroDetalle_Continental.getId()
                + Utiles_Cadena.completaEspaciosFinal(regBco.getNombreCompletoCliente().substring(0, regBco.getNombreCompletoCliente().length() > 30 ? 30 : regBco.getNombreCompletoCliente().length()), 30)
                + String.format("%08d", regBco.getNumInscripcion()) + per.getAnio() + String.format("%02d", (per.getMes() + 1))
                + Utiles_Cadena.completaEspaciosFinal("", 34)
                + Fecha.getFechaBanco(regBco.getFechaVencimiento()) + Fecha.getFechaBanco(ultimoDiaMes) + String.format("%02d", (per.getMes() + 1))
                + eMonto + dMonto + eMonto + dMonto
                + Utiles_Cadena.completaCeros("0", 180) + Utiles_Cadena.completaEspaciosFinal("", 52);
        verlog.info("detalle " + sDetalle);
        return sDetalle;
    }
    
    @Override
    public String generarPieArchivo(long cantRegistros, BigDecimal totalEnvio) {
        verlog.info("Obteniendo pie para archivo Continental");
        String sPie;
        String sTotal[] = totalEnvio.toString().split("\\.");
        String eTotal = String.format("%016d", Integer.parseInt(sTotal[0]));
        String dTotal = sTotal.length == 1 ? "00" : String.format("%02d", Integer.parseInt(sTotal[1]));
        sPie = "\n" + ParametrosBanco.TipoRegistroTotal_Continental.getId() + String.format("%09d", cantRegistros)
                + eTotal + dTotal + eTotal + dTotal + Utiles_Cadena.completaCeros("0", 18);
        return sPie;
    }
}
