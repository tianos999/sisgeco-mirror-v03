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
public class ExportarCajaPiura implements ExportadorBancos{
    
    private static Logger verlog = LoggerFactory.getLogger(ExportarCajaPiura.class);
    
    @Override
    public String getNombreArchivo() {
        Fecha now = new Fecha();
        //return ParametrosBanco.CodigoEmpresaCPiura.getId()+Fecha.getFechaBanco(now.getDate()) + "01" + ".TXT";
        return "COBRAC" + ParametrosBanco.CodigoEmpresaCPiura.getId() + Utiles_Cadena.completaEspaciosInicio("1", 10) + "" + Fecha.getFechaBanco(now.getDate()) + "001" + ".TXT";
    }

    @Override
    public String generarCabeceraArchivo(long cantRegistros, BigDecimal totalEnvio) {
        verlog.info("Obteniendo cabecera caja piura");
        String sHead;
        Fecha now = new Fecha();
        /*String sTotal[] = totalEnvio.toString().split("\\.");
        String eTotal = String.format("%014d", Integer.parseInt(sTotal[0]));
        String dTotal = sTotal.length == 1 ? "00" : String.format("%02d", Integer.parseInt(sTotal[1]));*/
        sHead = "CC"
                + ParametrosBanco.CodigoEmpresaCPiura.getId()
//                + String.format("%10d", 1)
                + Utiles_Cadena.completaEspaciosInicio("1", 10)
                + Fecha.getFechaVisanet(now.getDate())
                + Fecha.getHoraBanco(now.getDate())
                + "001"
                + String.format("%07d", cantRegistros)
                + "R";
        /*sHead = ParametrosBanco.IdentificadorCabeceraCPiura.getId() + ParametrosBanco.CodigoEmpresaCPiura.getId()
                + ParametrosBanco.RUC_EPS.getId() + String.format("%09d", cantRegistros) + String.format("%09d", 0)
                + String.format("%09d", 0) + Fecha.getFechaBanco(now.getDate())
                + eTotal + dTotal + Utiles_Cadena.completaEspaciosFinal("0", 16) + Utiles_Cadena.completaEspaciosFinal("0", 16)
                + ParametrosBanco.IdentificadorConservadorCPiura.getId();*/
        return sHead;
    }

    @Override
    public String generarDetalleArchivo(RegistroBanco regBco) {
        verlog.info("Obteniendo registros para archivo Caja Piura");
        String sDetalle;
        Fecha per = new Fecha(regBco.getFechaEmision());
        String []sMonto = regBco.getTotalDeuda().toString().split("\\.");
        String eMonto = String.format("%010d", Integer.parseInt(sMonto[0]));
        String dMonto = sMonto.length == 1 ? "00" : String.format("%02d", Integer.parseInt(sMonto[1]));
        sDetalle = "\n"+"DD"
                + Utiles_Cadena.completaEspaciosFinal(String.format("%08d", regBco.getNumInscripcion()), 20)
                + Utiles_Cadena.completaEspaciosFinal(regBco.getNombreCompletoCliente().substring(0, regBco.getNombreCompletoCliente().length() > 40 ? 40 : regBco.getNombreCompletoCliente().length()), 40)
                + Utiles_Cadena.completaEspaciosFinal("", 30) //Direccion¿INICIO O FINAL?
                + Utiles_Cadena.completaEspaciosFinal(regBco.getReciboSerie() + "-" + regBco.getReciboNumero(), 20) //Codigo Documento
                + Utiles_Cadena.completaEspaciosFinal("PENSIONES AGUA", 20) //Descripcion Documento
                + Fecha.getFechaVisanet(regBco.getFechaEmision()) //Fecha Emisión
                + Fecha.getFechaVisanet(regBco.getFechaVencimiento()) //Fecha Vencimiento
                + String.format("%02d", (per.getMes() + 1))
                + per.getAnio()
                + ParametrosBanco.NumeroCuotaCPiura.getId()
                + eMonto + dMonto
                + String.format("%036d", 0)//Importe Deuda 2,3 y 4 (12*3)
                + eMonto + dMonto//Pago Minimo
                + Utiles_Cadena.completaEspaciosFinal("", 30) //Informacion Adicional
                + "A";
        /*
        sDetalle = "\n"+ParametrosBanco.IdentificadorDetalleCPiura.getId() + Utiles_Cadena.completaEspaciosInicio(String.format("%08d", regBco.getNumInscripcion()), 15)
                + Utiles_Cadena.completaEspaciosFinal(regBco.getNombreCompletoCliente().substring(0, regBco.getNombreCompletoCliente().length()>60?60:regBco.getNombreCompletoCliente().length()), 60) 
                + Utiles_Cadena.completaEspaciosFinal(ParametrosBanco.AgrupacionDetalleCPiura.getId(), 10) 
                + Utiles_Cadena.completaEspaciosInicio("", 1) + Utiles_Cadena.completaEspaciosInicio("", 11)
                + Utiles_Cadena.completaEspaciosFinal(ParametrosBanco.PlanillaGeneralCPiura.getId(), 9)
                + Utiles_Cadena.completaEspaciosFinal(ParametrosBanco.PlanillaEspecificaCPiura.getId(), 9)
                + String.format("%02d", (per.getMes()+1)) + per.getAnio()
                + eMonto + dMonto + Fecha.getFechaBanco(regBco.getFechaVencimiento())
                + Utiles_Cadena.completaEspaciosFinal(ParametrosBanco.NumeroCreditoCPiura.getId(), 5) + ParametrosBanco.NumeroCuotaCPiura.getId();
*/
        verlog.info("detalle "+sDetalle);
        return sDetalle;
    }
    
    @Override
    public String generarPieArchivo(long cantRegistros, BigDecimal totalEnvio) {
        return "";
    }
}
