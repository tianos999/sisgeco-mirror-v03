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
public class ExportarSagaFalabella implements ExportadorBancos{
    
    private static Logger verlog = LoggerFactory.getLogger(ExportarSagaFalabella.class);
    
    @Override
    public String getNombreArchivo() {
        return ParametrosBanco.NombreArchivo_Falabella.getId() + ".DAT";
    }

    @Override
    public String generarCabeceraArchivo(long cantRegistros, BigDecimal totalEnvio) {
        verlog.info("Obteniendo cabecera Falabella");
        String sHead;
        Fecha now = new Fecha();
        String sTotal[] = totalEnvio.toString().split("\\.");
        String eTotal = String.format("%010d", Integer.parseInt(sTotal[0]));
        String dTotal = sTotal.length == 1 ? "00" : String.format("%02d", Integer.parseInt(sTotal[1]));
        sHead = ParametrosBanco.TipoRegistroCabecera_Falabella.getId() + Utiles_Cadena.completaEspaciosInicio(ParametrosBanco.RUC_EPS.getId(), 14)                
                + Fecha.getFechaBanco(now.getDate()) + Fecha.getHoraBanco(now.getDate()) + eTotal + dTotal + String.format("%012d", 0)
                + String.format("%08d", cantRegistros) + Utiles_Cadena.completaEspaciosFinal("", 388);
        return sHead;
    }

    @Override
    public String generarDetalleArchivo(RegistroBanco regBco) {
        verlog.info("Obteniendo registros para archivo Falabella");
        String sDetalle;
        String[] sMonto = regBco.getTotalDeuda().toString().split("\\.");
        String eMonto = String.format("%010d", Integer.parseInt(sMonto[0]));
        String dMonto = sMonto.length == 1 ? "00" : String.format("%02d", Integer.parseInt(sMonto[1]));
        sDetalle = "\n" + ParametrosBanco.TipoRegistroDetalle_Falabella.getId() + Utiles_Cadena.completaEspaciosFinal("", 19)
                + Utiles_Cadena.completaEspaciosFinal(String.format("%08d", regBco.getNumInscripcion()), 19) + Utiles_Cadena.completaEspaciosFinal(ParametrosBanco.CodigoServicio_Falabella.getId(), 4)
                + Utiles_Cadena.completaEspaciosFinal(regBco.getReciboSerie() + "-" + regBco.getReciboNumero(), 19)
                + ParametrosBanco.MonedaSoles_Falabella.getId() + ParametrosBanco.ModoPagoTotal_Falabella.getId()
                + Utiles_Cadena.completaEspaciosFinal("", 20) + eMonto + dMonto + String.format("%012d", 0) + String.format("%012d", 0)
                + Utiles_Cadena.completaEspaciosFinal("", 1) + Utiles_Cadena.completaEspaciosFinal("", 20)
                + Utiles_Cadena.completaEspaciosFinal(regBco.getNombreCompletoCliente().substring(0, regBco.getNombreCompletoCliente().length()>40?40:regBco.getNombreCompletoCliente().length()), 40) 
                + Fecha.getFechaBanco(regBco.getFechaEmision()) + Fecha.getFechaBanco(regBco.getFechaVencimiento()) + String.format("%02d", 0)
                + Utiles_Cadena.completaEspaciosFinal(regBco.getNombreCompletoCliente().substring(0, regBco.getNombreCompletoCliente().length()>30?30:regBco.getNombreCompletoCliente().length()), 30) 
                + Utiles_Cadena.completaEspaciosFinal("", 218);
        verlog.info("detalle " + sDetalle);
        return sDetalle;
    }
    
    @Override
    public String generarPieArchivo(long cantRegistros, BigDecimal totalEnvio) {
        verlog.info("Obteniendo pie para archivo Falabella");
        String sPie;
        sPie = "\n" + ParametrosBanco.TipoRegistroPie_Falabella.getId() + Utiles_Cadena.completaEspaciosFinal("", 448);
        return sPie;
    }
}
