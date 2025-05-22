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
public class ExportarCajaSullana implements ExportadorBancos {
    
    private static Logger verlog = LoggerFactory.getLogger(ExportarCajaSullana.class);
    
    @Override
    public String getNombreArchivo() {
        return ParametrosBanco.NombreArchivo_CSullana.getId() + ".TXT";
    }

    @Override
    public String generarCabeceraArchivo(long cantRegistros, BigDecimal totalEnvio) {
        verlog.info("Obteniendo cabecera caja Sullana");
        String sHead;
        String sCantRegistros = String.valueOf(cantRegistros);
        Fecha now = new Fecha();
        String sTotal[] = totalEnvio.toString().split("\\.");
        String eTotal = sTotal[0];
        String dTotal = sTotal.length == 1 ? "00" : String.format("%02d", Integer.parseInt(sTotal[1]));
        String _sTotal = eTotal + dTotal;
        sHead = ParametrosBanco.TipoRegistroCabecera_CSullana.getId() + Utiles_Cadena.completaEspaciosFinal(ParametrosBanco.CuentaEPS_CSullana.getId(), 18)
                + Utiles_Cadena.completaEspaciosFinal(ParametrosBanco.NombreEPS_CSullana.getId(), 30)
                + Utiles_Cadena.completaEspaciosFinal(ParametrosBanco.TipoCuentaEPS_CSullana.getId(), 20)
                + Fecha.getFechaBanco(now.getDate()) + Fecha.getFechaBanco(now.getDate()) + ParametrosBanco.TipoCobranzaNueva_CSullana.getId()
                + (sCantRegistros.length() < 6 ? String.format("%60d", cantRegistros) : sCantRegistros.substring(0, 6))
                + (_sTotal.length() < 10 ? Utiles_Cadena.completaCeros(_sTotal, 10) : _sTotal.substring(0, 10));
        return sHead;
    }

    @Override
    public String generarDetalleArchivo(RegistroBanco regBco) {
        verlog.info("Obteniendo registros para archivo Caja Sullana");
        String sDetalle;
        String[] sMonto = regBco.getTotalDeuda().toString().split("\\.");
        String eMonto = String.format("%08d", Integer.parseInt(sMonto[0]));
        String dMonto = sMonto.length == 1 ? "00" : String.format("%02d", Integer.parseInt(sMonto[1]));
        sDetalle = "\n" + ParametrosBanco.TipoRegistroDetalle_CSullana.getId() + Utiles_Cadena.completaEspaciosFinal(ParametrosBanco.CuentaEPS_CSullana.getId(), 18)
                + String.format("%015d", regBco.getNumInscripcion())
                + Utiles_Cadena.completaEspaciosFinal(regBco.getNombreCompletoCliente().substring(0, regBco.getNombreCompletoCliente().length() > 30 ? 30 : regBco.getNombreCompletoCliente().length()), 30)
                + Utiles_Cadena.completaEspaciosFinal(ParametrosBanco.DescripcionPago_CSullana.getId(), 20)
                + Fecha.getFechaBanco(regBco.getFechaEmision()) + Fecha.getFechaBanco(regBco.getFechaVencimiento())
                + ParametrosBanco.NroItem_CSullana.getId() + eMonto + dMonto 
                + ParametrosBanco.NoCobraMora_CSullana.getId() + eMonto + dMonto
                + ParametrosBanco.TipoDetalleCobNuevo_CSullana.getId();
        verlog.info("detalle " + sDetalle);
        return sDetalle;
    }
    
    @Override
    public String generarPieArchivo(long cantRegistros, BigDecimal totalEnvio) {
        return "";
    }
}
