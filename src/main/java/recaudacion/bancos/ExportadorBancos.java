package recaudacion.bancos;

import java.math.BigDecimal;

import pojo.entity.RegistroBanco;

/**
 *
 * @author cpulachev8
 */
public interface ExportadorBancos {

	public String getNombreArchivo();

	public String generarCabeceraArchivo(long cantRegistros, BigDecimal totalEnvio);

	public String generarDetalleArchivo(RegistroBanco regBco);

	public String generarPieArchivo(long cantRegistros, BigDecimal totalEnvio);
}
