package recaudacion.bancos.util;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;

/**
 *
 * @author Cmop
 */
public class Fechas {

	private static final String DDMMYYYY = "dd/MM/yyyy";
	private static final SimpleDateFormat sdf = new SimpleDateFormat(DDMMYYYY);

	/**
	 * Convierte una cadena de texto a un Objeto Date
	 *
	 * @param fecha
	 * @return
	 */
	public static Date convertirStringDate(String fecha) throws ParseException {
		return fecha != null ? sdf.parse(fecha) : null;
	}

	/**
	 * Convierte un Objeto Date a una cadena de texto
	 *
	 * @param fecha
	 * @return
	 */
	public static String convertirDateString(Date fecha) {
		return fecha != null ? sdf.format(fecha) : null;
	}
}
