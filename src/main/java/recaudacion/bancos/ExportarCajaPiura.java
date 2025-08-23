package recaudacion.bancos;

import java.math.BigDecimal;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import helper.Fecha;
import helper.Utiles_Cadena;
import pojo.entity.RegistroBanco;
import recaudacion.bancos.util.ParametrosBanco;

/**
 *
 * @author cpulachev8
 */
@Service
public class ExportarCajaPiura implements ExportadorBancos {

	private static Logger verlog = LoggerFactory.getLogger(ExportarCajaPiura.class);

	@Override
	public String getNombreArchivo() {
		Fecha now = new Fecha();
		return "COBRAC" + ParametrosBanco.CodigoEmpresaCPiura.getId() + Utiles_Cadena.completaEspaciosInicio("1", 10)
				+ "" + Fecha.getFechaBanco(now.getDate()) + "001" + ".TXT";
	}

	@Override
	public String generarCabeceraArchivo(long cantRegistros, BigDecimal totalEnvio) {
		verlog.info("Obteniendo cabecera caja piura");
		String sHead;
		Fecha now = new Fecha();
		sHead = "CC" + ParametrosBanco.CodigoEmpresaCPiura.getId()
				+ Utiles_Cadena.completaEspaciosInicio("1", 10) + Fecha.getFechaVisanet(now.getDate())
				+ Fecha.getHoraBanco(now.getDate()) + "001" + String.format("%07d", cantRegistros) + "R";
		return sHead;
	}

	@Override
	public String generarDetalleArchivo(RegistroBanco regBco) {
		verlog.info("Obteniendo registros para archivo Caja Piura");
		String sDetalle;
		Fecha per = new Fecha(regBco.getFechaEmision());
		String[] sMonto = regBco.getTotalDeuda().toString().split("\\.");
		String eMonto = String.format("%010d", Integer.parseInt(sMonto[0]));
		String dMonto = sMonto.length == 1 ? "00" : String.format("%02d", Integer.parseInt(sMonto[1]));
		sDetalle = "\n" + "DD"
				+ Utiles_Cadena.completaEspaciosFinal(String.format("%08d", regBco.getNumInscripcion()), 20)
				+ Utiles_Cadena.completaEspaciosFinal(regBco.getNombreCompletoCliente().substring(0,
						regBco.getNombreCompletoCliente().length() > 40 ? 40
								: regBco.getNombreCompletoCliente().length()),
						40)
				+ Utiles_Cadena.completaEspaciosFinal("", 30) // Direccion INICIO O FINAL?
				+ Utiles_Cadena.completaEspaciosFinal(regBco.getReciboSerie() + "-" + regBco.getReciboNumero(), 20) // Codigo
																													// Documento
				+ Utiles_Cadena.completaEspaciosFinal("PENSIONES AGUA", 20) // Descripcion Documento
				+ Fecha.getFechaVisanet(regBco.getFechaEmision()) // Fecha Emision
				+ Fecha.getFechaVisanet(regBco.getFechaVencimiento()) // Fecha Vencimiento
				+ String.format("%02d", (per.getMes() + 1)) + per.getAnio() + ParametrosBanco.NumeroCuotaCPiura.getId()
				+ eMonto + dMonto + String.format("%036d", 0)// Importe Deuda 2,3 y 4 (12*3)
				+ eMonto + dMonto// Pago Minimo
				+ Utiles_Cadena.completaEspaciosFinal("", 30) // Informacion Adicional
				+ "A";
		
		verlog.info("detalle " + sDetalle);
		return sDetalle;
	}

	@Override
	public String generarPieArchivo(long cantRegistros, BigDecimal totalEnvio) {
		return "";
	}
}
