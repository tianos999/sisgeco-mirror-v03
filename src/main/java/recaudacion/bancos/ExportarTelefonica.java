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
public class ExportarTelefonica implements ExportadorBancos {

    private static Logger verlog = LoggerFactory.getLogger(ExportarTelefonica.class);

    @Override
    public String getNombreArchivo() {
        Fecha now = new Fecha();
        return ParametrosBanco.NombreArchivo_Telefonica.getId() + String.format("%02d", now.getMes() + 1) + "1" + ".TXT";
    }

    @Override
    public String generarCabeceraArchivo(long cantRegistros, BigDecimal totalEnvio) {
        verlog.info("Obteniendo cabecera Telefonica");
        String sHead;
        Fecha now = new Fecha();
        String sTotal[] = totalEnvio.toString().split("\\.");
        String eTotal = String.format("%016d", Integer.parseInt(sTotal[0]));
        String dTotal = sTotal.length == 1 ? "00" : String.format("%02d", Integer.parseInt(sTotal[1]));
        sHead = ParametrosBanco.TipoRegistroCabecera_Telefonica.getId() + String.format("%07d", (cantRegistros + 1))
                + eTotal + dTotal + Utiles_Cadena.completaCeros("0", 12) + Fecha.getFechaBanco(now.getDate())
                + ParametrosBanco.CodigoEPS_Telefonica.getId() + "20170228" + Utiles_Cadena.completaCeros("0", 41);
        return sHead;
    }

    @Override
    public String generarDetalleArchivo(RegistroBanco regBco) {
        verlog.info("Obteniendo registros para archivo telefonica");
        String sDetalle;
        String[] sMonto = regBco.getTotalDeuda().toString().split("\\.");
        String eMonto = String.format("%08d", Integer.parseInt(sMonto[0]));
        String dMonto = sMonto.length == 1 ? "00" : String.format("%02d", Integer.parseInt(sMonto[1]));
        sDetalle = "\r\n" + ParametrosBanco.TipoServicio_Telefonica.getId() + ParametrosBanco.CodigoSeccion_Telefonica.getId()
                + regBco.getReciboSerie() + Utiles_Cadena.completaCeros(regBco.getReciboNumero(), 11) + Fecha.getFechaBanco(regBco.getFechaEmision())
                + ParametrosBanco.MonedaSoles_Telefonica.getId()
                + Utiles_Cadena.completaEspaciosFinal(String.format("%08d", regBco.getNumInscripcion()), 15)
                + Utiles_Cadena.completaEspaciosFinal(regBco.getNombreCompletoCliente().substring(0, regBco.getNombreCompletoCliente().length() > 30 ? 30 : regBco.getNombreCompletoCliente().length()), 30)
                + ParametrosBanco.CentralEPS_Telefonica.getId()
                + Utiles_Cadena.completaEspaciosFinal(String.format("%08d", regBco.getNumInscripcion()), 15)
                + eMonto + dMonto + ParametrosBanco.CodigoEPS_Telefonica.getId() + ParametrosBanco.TipoDocumento_Telefonica.getId();
        verlog.info("detalle " + sDetalle);
        return sDetalle;
    }

    @Override
    public String generarPieArchivo(long cantRegistros, BigDecimal totalEnvio) {
        return "";
    }
}
