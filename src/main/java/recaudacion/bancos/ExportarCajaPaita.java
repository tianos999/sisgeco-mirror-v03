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
public class ExportarCajaPaita implements ExportadorBancos {

    private static Logger verlog = LoggerFactory.getLogger(ExportarCajaPaita.class);

    @Override
    public String getNombreArchivo() {
        Fecha now = new Fecha();
        return ParametrosBanco.NombreArchivo_CPaita.getId() + ParametrosBanco.TipoServicio_CPaita.getId() + ParametrosBanco.CodigoMoneda_CPaita.getId() + Fecha.getFechaBanco(now.getDate()) + ".TXT";
    }

    @Override
    public String generarCabeceraArchivo(long cantRegistros, BigDecimal totalEnvio) {
        verlog.info("Obteniendo cabecera Caja Paita");
        String sHead;
        Fecha now = new Fecha();
        String sTotal[] = totalEnvio.toString().split("\\.");
        String eTotal = String.format("%013d", Integer.parseInt(sTotal[0]));
        String dTotal = sTotal.length == 1 ? "00" : String.format("%02d", Integer.parseInt(sTotal[1]));
        sHead = ParametrosBanco.TipoRegistroCabecera_CPaita.getId() + ParametrosBanco.RUC_EPS.getId()
                + ParametrosBanco.CodigoMoneda_CPaita.getId() + Fecha.getFechaBanco(now.getDate())
                + ParametrosBanco.ProcesoTotal_CPaita.getId() + String.format("%09d", cantRegistros)
                + eTotal + dTotal + Utiles_Cadena.completaEspaciosInicio(ParametrosBanco.TipoServicio_CPaita.getId(), 10)
                + Utiles_Cadena.completaEspaciosFinal("", 191);
        return sHead;
    }

    @Override
    public String generarDetalleArchivo(RegistroBanco regBco) {
        verlog.info("Obteniendo registros para archivo caja paita");
        String sDetalle;
        Fecha per = new Fecha(regBco.getFechaEmision());
        String[] sMonto = regBco.getTotalDeuda().toString().split("\\.");
        String eMonto = String.format("%013d", Integer.parseInt(sMonto[0]));
        String dMonto = sMonto.length == 1 ? "00" : String.format("%02d", Integer.parseInt(sMonto[1]));
        sDetalle = "\n" + ParametrosBanco.TipoRegistroDetalle_CPaita.getId()
                + Utiles_Cadena.completaEspaciosFinal(regBco.getNombreCompletoCliente().substring(0, regBco.getNombreCompletoCliente().length() > 80 ? 80 : regBco.getNombreCompletoCliente().length()), 80)
                + Utiles_Cadena.completaEspaciosInicio(regBco.getNumInscripcion().toString(), 20) + Fecha.getFechaBanco(regBco.getFechaVencimiento())
                + per.getAnio() + String.format("%02d", per.getMes() + 1) + eMonto + dMonto + eMonto + dMonto
                + Utiles_Cadena.completaEspaciosFinal("", 2) + Utiles_Cadena.completaCeros("0", 12)
                + Utiles_Cadena.completaEspaciosFinal("", 2) + Utiles_Cadena.completaCeros("0", 12)
                + Utiles_Cadena.completaEspaciosFinal("", 2) + Utiles_Cadena.completaCeros("0", 12)
                + Utiles_Cadena.completaEspaciosFinal("", 2) + Utiles_Cadena.completaCeros("0", 12)
                + Utiles_Cadena.completaEspaciosFinal("", 2) + Utiles_Cadena.completaCeros("0", 12)
                + Utiles_Cadena.completaEspaciosFinal("", 34);
        verlog.info("detalle " + sDetalle);
        return sDetalle;
    }

    @Override
    public String generarPieArchivo(long cantRegistros, BigDecimal totalEnvio) {
        return "";
    }
}
