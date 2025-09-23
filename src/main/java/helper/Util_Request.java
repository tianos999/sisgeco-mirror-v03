package helper;

import java.math.BigDecimal;
import java.sql.Time;
import java.text.ParseException;
import java.util.Date;
import java.util.Optional;

import org.apache.commons.lang3.StringUtils;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import jakarta.servlet.http.HttpServletRequest;
import net.sf.json.JSONArray;
import net.sf.json.JSONObject;

/**
 *
 * @author pablojesus
 */
public class Util_Request {

	private static Logger verlog = LoggerFactory.getLogger(Util_Request.class);

	public static String getStringUpper(HttpServletRequest request, String name) {
		String stringParameter = request.getParameter(name);
		return stringParameter == null || stringParameter.trim().isEmpty()
				|| stringParameter.trim().equalsIgnoreCase("null") ? null : stringParameter.trim().toUpperCase();
	}

	public static String getString(HttpServletRequest request, String name) {
		
		String stringParameter = request.getParameter(name);
		boolean condition01 = StringUtils.isBlank(stringParameter);

		if (condition01) {
			return null;
		}
		
		stringParameter = stringParameter.trim();
		boolean condition02 = stringParameter.equalsIgnoreCase("null");
		
		if (condition02) {
			return null;
		}
		
		return stringParameter;
	}

	public static String getStringEmpty(HttpServletRequest request, String name) {
		String stringParameter = request.getParameter(name);
		return stringParameter == null || stringParameter.trim().equalsIgnoreCase("null") ? null
				: stringParameter.trim();
	}

	public static String[] getListStringConSeparador(HttpServletRequest request, String name, String separador) {
		String stringParameter = request.getParameter(name);
		return stringParameter == null || stringParameter.trim().equalsIgnoreCase("null")
				|| stringParameter.trim().isEmpty() ? null : stringParameter.trim().split(separador);
	}

	private static void verificarLongitudCadena(String valor, String etiqueta, String atributo, Class entidad)
			throws Exception {
		if (valor != null && !valor.isEmpty()) {

			// TO DO JAFETH
			/*
			 * int longitudCadenaMaxima =
			 * entidad.getDeclaredField(atributo).getAnnotation(javax.persistence.Column.
			 * class).length(); if (valor.length() > longitudCadenaMaxima) { throw new
			 * RuntimeException(etiqueta + " EXCEDE EL TAMAÑO PERMITIDO (" +
			 * longitudCadenaMaxima + " CARACTERES)"); }
			 */

		}
	}

	public static String getStringConLimite(HttpServletRequest request, String nombreParametro, String descripcion,
			String atributoEntidad, Class entidad) throws Exception {
		String stringParameter = getString(request, nombreParametro);
		verificarLongitudCadena(stringParameter, descripcion, atributoEntidad, entidad);
		return stringParameter;
	}

	public static String getStringUpperConLimite(HttpServletRequest request, String nombreParametro, String descripcion,
			String atributo, Class entidad) throws Exception {
		String stringParameter = getStringUpper(request, nombreParametro);
		verificarLongitudCadena(stringParameter, descripcion, atributo, entidad);
		return stringParameter;
	}

	public static Integer getInt(HttpServletRequest request, String name) {

		Integer out = null;
		
		try {
			String stringParameter = request.getParameter(name);
			boolean condition01 = StringUtils.isNotBlank(stringParameter);
			
			if (condition01) {
				out = Integer.parseInt(stringParameter.trim(), 10);
			}
			
		} catch (NumberFormatException e) {
			verlog.error(e.toString(), e);
		} catch (Exception e) {
			verlog.error(e.toString(), e);
		}

		return out;
	}

	public static Double getDouble(HttpServletRequest request, String name) {
		String stringParameter = request.getParameter(name);
		return stringParameter == null || stringParameter.trim().isEmpty()
				|| stringParameter.trim().equalsIgnoreCase("null") ? null : Double.parseDouble(stringParameter.trim());
	}

	public static Long getLong(HttpServletRequest request, String name) {
		String stringParameter = request.getParameter(name);
		return stringParameter == null || stringParameter.trim().isEmpty()
				|| stringParameter.trim().equalsIgnoreCase("null") ? null : Long.parseLong(stringParameter.trim());
	}

	public static Float getFloat(HttpServletRequest request, String name) {
		String stringParameter = request.getParameter(name);
		return stringParameter == null || stringParameter.trim().isEmpty()
				|| stringParameter.trim().equalsIgnoreCase("null") ? null : Float.parseFloat(stringParameter.trim());
	}

	public static Date getDate(HttpServletRequest request, String name) throws ParseException {
		String stringParameter = request.getParameter(name);
		return stringParameter == null || stringParameter.trim().isEmpty()
				|| stringParameter.trim().equalsIgnoreCase("null") ? null : Fecha.getDate(stringParameter.trim());
	}

	public static Date getDateFormato(HttpServletRequest request, String name, String formato) throws ParseException {
		String stringParameter = request.getParameter(name);
		return stringParameter == null || stringParameter.trim().isEmpty()
				|| stringParameter.trim().equalsIgnoreCase("null") ? null
						: Fecha.getDateConFormato(stringParameter.trim(), formato);
	}

	public static Boolean getBoolean(HttpServletRequest request, String name) {

		Boolean out = Boolean.FALSE;
		String stringParameter = request.getParameter(name);
		boolean condition01 = StringUtils.isBlank(stringParameter);

		if (condition01) {
			return out;
		}

		try {
			out = Boolean.valueOf(stringParameter);
		} catch (Exception e) {
			verlog.error(e.toString(), e);
		}

		return out;
	}

	public static Time getHora(HttpServletRequest request, String name) throws ParseException {
		String stringParameter = request.getParameter(name);

		if (stringParameter == null || stringParameter.trim().isEmpty()
				|| stringParameter.trim().equalsIgnoreCase("null")) {
			return null;
		} else {
			stringParameter = Fecha.cambiarFormato(stringParameter, "hh:mm a", "HH:mm");
			return new Time(Integer.parseInt(stringParameter.substring(0, 2)),
					Integer.parseInt(stringParameter.substring(3, 5)), 0);
		}

	}

	public static BigDecimal getBigDecimal(HttpServletRequest request, String name) {
		String stringParameter = request.getParameter(name);
		return stringParameter == null || stringParameter.trim().isEmpty()
				|| stringParameter.trim().equalsIgnoreCase("null") ? null : new BigDecimal(stringParameter.trim());
	}

	public static String getStringFromJSONArray(String StringJSONArray, String nombreKey) {
		String cadena = "";
		if (StringJSONArray == null || StringJSONArray.trim().isEmpty()
				|| StringJSONArray.trim().equalsIgnoreCase("null"))
			cadena = null;
		else {
			JSONArray jsona = JSONArray.fromObject(StringJSONArray);
			for (int i = 0; i < jsona.size(); i++) {
				JSONObject jSONObject = jsona.getJSONObject(i);
				cadena += jSONObject.getString(nombreKey) + (i == jsona.size() - 1 ? "" : ",");
			}
		}
		return cadena;
	}

	public static String getStringFromJSONObject(JSONObject jsonObject, String name) {
		String stringParameter = jsonObject.getString(name);
		return stringParameter == null || stringParameter.trim().isEmpty()
				|| stringParameter.trim().equalsIgnoreCase("null") ? null : stringParameter.trim();
	}

    public static Long getLongCleanHyphenatedCode(HttpServletRequest request, String name) {
        return Optional.ofNullable(request.getParameter(name))
                .map(String::trim)
                .filter(p -> !p.isEmpty() && !p.equalsIgnoreCase("null"))
                .map(p -> p.replaceAll("-", ""))
                .filter(p -> p.matches("\\d+"))
                .map(Long::parseLong)
                .orElseThrow(() -> new IllegalArgumentException(
                        "ERROR: El parámetro '" + name + "' contiene caracteres no numéricos o es nulo"));
    }

}
