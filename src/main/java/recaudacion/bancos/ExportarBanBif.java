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
 * @author jacostap
 */
public class ExportarBanBif implements ExportadorBancos{
    private static Logger verlog = LoggerFactory.getLogger(ExportarBanBif.class);
    @Override
    public String getNombreArchivo() {
        Fecha now = new Fecha();
        return ParametrosBanco.NombreArchivo_BanBif.getId() +Fecha.getFechaBanBif(now.getDate())+"_"+ParametrosBanco.RUC_EPS.getId()+"_R.TXT";
    }

    @Override
    public String generarCabeceraArchivo(long cantRegistros, BigDecimal totalEnvio) {
        verlog.info("Obteniendo cabecera BanBif");
        String sHead;
        Fecha now = new Fecha();
        String sTotal[] = totalEnvio.toString().split("\\.");
        String eTotal = String.format("%016d", Integer.parseInt(sTotal[0]));
        String dTotal = sTotal.length == 1 ? "00" : String.format("%02d", Integer.parseInt(sTotal[1]));
        sHead = ParametrosBanco.TipoRegistroCabecera_Telefonica.getId() + String.format("%07d", (cantRegistros + 1))
                + eTotal + dTotal + Utiles_Cadena.completaCeros("0", 12) + Fecha.getFechaBanco(now.getDate())
                + ParametrosBanco.CodigoEPS_Telefonica.getId() + "20170228" + Utiles_Cadena.completaCeros("0", 41);
        return "";
    }

    @Override
    public String generarDetalleArchivo(RegistroBanco regBco) {
        verlog.info("Obteniendo registros para archivo BanBif");
        String sDetalle;
        String[] sMonto = regBco.getTotalDeuda().toString().split("\\.");
        String eMonto = String.format("%08d", Integer.parseInt(sMonto[0]));
        String dMonto = sMonto.length == 1 ? "00" : String.format("%02d", Integer.parseInt(sMonto[1]));
        String[] nombreCompletoCliente = regBco.getNombreCompletoCliente().split(" ");
        String nombres = Utiles_Cadena.imprimeDatosCliente(nombreCompletoCliente,1);
        String apellidoPaterno = Utiles_Cadena.imprimeDatosCliente(nombreCompletoCliente,2);
        String apellidoMaterno = Utiles_Cadena.imprimeDatosCliente(nombreCompletoCliente,3);
        String codigoGrupo = "0001";
        String codigoReferenciaCliente = "";
        String descripcionBreveCobro = "RECIBO";
        String observacionRecibo = "";
        String indicadorCobroMora = "1";
        String codigoConceptoObligatorio = "001";
        String montoPagarConceptoObligatorio = eMonto + dMonto;
        String codigoConceptoOpcional ="000";
        String importePagarConceptoOpcional ="0";
        if(nombres.isEmpty()){
            nombres = ".";
        }
        if(apellidoPaterno.isEmpty()){
            apellidoPaterno = ".";
        }
        if(apellidoMaterno.isEmpty()){
            apellidoMaterno = ".";
        }
        sDetalle = Utiles_Cadena.completaCeros(regBco.getReciboNumero(),20)
                + Utiles_Cadena.completaEspaciosFinal(""+regBco.getNumInscripcion(),20)
                + Utiles_Cadena.completaEspaciosFinal(apellidoPaterno.substring(0, apellidoPaterno.length() > 20 ? 20 : apellidoPaterno.length()),20)
                + Utiles_Cadena.completaEspaciosFinal(apellidoMaterno.substring(0, apellidoMaterno.length() > 20 ? 20 : apellidoMaterno.length()),20)
                + Utiles_Cadena.completaEspaciosFinal(nombres.substring(0, nombres.length() > 20 ? 20 : nombres.length()),20)
                + codigoGrupo
                + Utiles_Cadena.completaCeros(Fecha.getFechaBanco(regBco.getFechaEmision()),8)
                + Utiles_Cadena.completaCeros(Fecha.getFechaBanco(regBco.getFechaVencimiento()),8)
                + ParametrosBanco.CodigoMoneda_BanBif.getId()
                + Utiles_Cadena.completaEspaciosFinal(codigoReferenciaCliente,12)
                + Utiles_Cadena.completaEspaciosFinal(descripcionBreveCobro,40)
                + Utiles_Cadena.completaEspaciosFinal(observacionRecibo,60)
                + indicadorCobroMora
                + codigoConceptoObligatorio
                + montoPagarConceptoObligatorio
                + codigoConceptoOpcional
                + Utiles_Cadena.completaCeros(importePagarConceptoOpcional,10)
                + codigoConceptoOpcional
                + Utiles_Cadena.completaCeros(importePagarConceptoOpcional,10)
                + codigoConceptoOpcional
                + Utiles_Cadena.completaCeros(importePagarConceptoOpcional,10)
                + codigoConceptoOpcional
                + Utiles_Cadena.completaCeros(importePagarConceptoOpcional,10)
                + codigoConceptoOpcional
                + Utiles_Cadena.completaCeros(importePagarConceptoOpcional,10)
                + "\r\n";
        verlog.info("detalle " + sDetalle);
        return sDetalle;
    }

    @Override
    public String generarPieArchivo(long cantRegistros, BigDecimal totalEnvio) {
        return "";
    }
}
