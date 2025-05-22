/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package recaudacion.bancos;

import helper.Fecha;
import helper.Utiles_Cadena;
import java.math.BigDecimal;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import pojo.RegistroBanco;
import recaudacion.bancos.util.ParametrosBanco;

/**
 *
 * @author cpulachev8
 */
public class ExportarBcp implements ExportadorBancos {

    private static Logger verlog = LoggerFactory.getLogger(ExportarBcp.class);
    
    @Override
    public String getNombreArchivo() {
        return ParametrosBanco.NombreArchivo_BCP.getId() + ".TXT";
    }

    @Override
    public String generarCabeceraArchivo(long cantRegistros, BigDecimal totalEnvio) {
        verlog.info("Obteniendo cabecera bcp");
        String sHead;
        Fecha now = new Fecha();
        String sTotal[] = totalEnvio.toString().split("\\.");
        String eTotal = String.format("%013d", Integer.parseInt(sTotal[0]));
        String dTotal = sTotal.length == 1 ? "00" : String.format("%02d", Integer.parseInt(sTotal[1]));
        sHead = ParametrosBanco.TipoRegistroCabecera_Bcp.getId() + ParametrosBanco.CodigoSucursal_Bcp.getId()
                + ParametrosBanco.CodigoMoneda_Bcp.getId() + ParametrosBanco.CuentaEPS_Bcp.getId() + ParametrosBanco.TipoValidacionCompleta_Bcp.getId()
                + Utiles_Cadena.completaEspaciosFinal(ParametrosBanco.NombreEPS_Bcp.getId(), 40) + Fecha.getFechaBanco(now.getDate())
                + String.format("%09d", cantRegistros) + eTotal + dTotal + Utiles_Cadena.completaEspaciosInicio("", 114);
        return sHead;
    }

    @Override
    public String generarDetalleArchivo(RegistroBanco regBco) {
        verlog.info("Obteniendo registros para archivo bcp");
        String sDetalle;
        String []sMonto = regBco.getTotalDeuda().toString().split("\\.");
        String eMonto = String.format("%013d", Integer.parseInt(sMonto[0]));
        String dMonto = sMonto.length == 1 ? "00" : String.format("%02d", Integer.parseInt(sMonto[1]));
        sDetalle = "\n"+ParametrosBanco.TipoRegistroDetalle_Bcp.getId() + ParametrosBanco.CodigoSucursal_Bcp.getId()
                + ParametrosBanco.CodigoMoneda_Bcp.getId() + ParametrosBanco.CuentaEPS_Bcp.getId() + String.format("%014d", regBco.getNumInscripcion())
                + Utiles_Cadena.completaEspaciosFinal(regBco.getNombreCompletoCliente().substring(0, regBco.getNombreCompletoCliente().length()>40?40:regBco.getNombreCompletoCliente().length()), 40)
                + Utiles_Cadena.completaEspaciosFinal("", 30)
                + Fecha.getFechaBanco(regBco.getFechaEmision()) + Fecha.getFechaBanco(regBco.getFechaVencimiento()) + eMonto + dMonto
                + Utiles_Cadena.completaCeros("", 15) + Utiles_Cadena.completaEspaciosFinal("", 57);
        verlog.info("detalle "+sDetalle);
        return sDetalle;
    }
    
    @Override
    public String generarPieArchivo(long cantRegistros, BigDecimal totalEnvio) {
        return "";
    }

}
