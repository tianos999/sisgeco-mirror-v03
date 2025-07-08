/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package sisgeco.seguridad.helper;
// no copiarr estas funciones... copiar las de SISTEMA COMERCIAL.. se comentaron unas lineas para que corra sin copiar el resto de clases

//import comercial.helper.Parametro;
import java.lang.reflect.Field;
import java.math.BigDecimal;
import java.math.BigInteger;
import java.math.RoundingMode;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.StringTokenizer;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 *
 * @author pablojesus
 */
public class Funciones {

    private static String cadenaBase_minus = "abcdefghijklmnopqrstuvwxyz";
    private static String cadenaBase_mayus = "ABCDEFGHIJKLMNOPQRSTUVWXYZ";
    private static String cadenaBase_numeros = "1234567890";
    private static String cadenaBase_especial = ".+*-/()&%$#@";
    private static Logger verlog = LoggerFactory.getLogger(Funciones.class);

    public static BigDecimal redondeaMonto(BigDecimal monto) {
        double a = monto.doubleValue();
        double b = (a * 10);
        double h = (((int) (b)) + (((b - (int) (b)) * 10) < 5 ? 0.00 : 0.50)) / 10;
        return new BigDecimal(h).setScale(2, RoundingMode.HALF_EVEN);
    }

    public static String getNombreCompleto(String nombreCliente, String apellidoPaterno, String apellidoMaterno) {
        String aP = apellidoPaterno == null || apellidoPaterno.trim().isEmpty() ? "" : " " + apellidoPaterno.trim();
        String aM = apellidoMaterno == null || apellidoMaterno.trim().isEmpty() ? "" : " " + apellidoMaterno.trim();
        return nombreCliente + aP + aM;
    }

    public static void aNullString(Object o, boolean mayus, String... fields) {
        if (o != null) {
            for (Field f : o.getClass().getDeclaredFields()) {
                boolean accessible = f.isAccessible();
                f.setAccessible(true);
                try {
                    for (String string : fields) {
                        if (f.getName().equals(string)) {
                            continue;
                        }
                    }
                    if (f.getType().equals(String.class)) {
                        String value = (String) f.get(o);
                        if (value == null) {
                            continue;
                        }
                        if (value.trim().isEmpty()) {
                            f.set(o, null);
                        } else {
                            if (mayus) {
                                f.set(o, value.toUpperCase());
                            }
                        }
                    }
                } catch (Exception e) {
                    throw new RuntimeException(e.getMessage());
                } finally {
                    f.setAccessible(accessible);
                }
            }
        }

    }

    public static String parseId(java.lang.String id, java.lang.Integer cantidad) {
        StringBuilder pad = new StringBuilder();
        for (int i = 0; i < cantidad; i++) {
            pad.append("0");
        }
        pad.append(id);
        String substring = pad.substring(pad.length() - cantidad, pad.length());
        return substring;
    }

    public static BigDecimal productoIGV(BigDecimal decimalImporte, BigDecimal decimalIgv) {
        return decimalImporte.multiply(decimalIgv).setScale(2, RoundingMode.HALF_EVEN);
    }

    public static String getDireccion(String provincia, String distrito, String tzona, String zona, String tvia, String via, String mzn, Integer lote, Integer numero, String departamento) {
        String direccion = "";
        String dep = "";
        String localidad = "";
        if (departamento != null && !departamento.isEmpty()) {
            dep = " Dep." + departamento;
        }
        if (provincia != null && !provincia.isEmpty() && distrito != null && !distrito.isEmpty()) {
            localidad = ", " + provincia + "-" + distrito;
        }

        if (numero != null && numero > 0) {
            if ((mzn != null && !mzn.isEmpty()) && (lote != null && lote > 0)) {
                direccion = tvia + " " + via + " Nro " + numero + " - " + tzona + " " + zona + " MZ. " + mzn + " LT. " + lote + dep;
            } else if ((mzn == null || mzn.isEmpty()) && (lote == null || lote == 0)) {
                direccion = tvia + " " + via + " Nro " + numero + " - " + tzona + " " + zona + dep;
            }
        } else {
            if ((mzn != null && !mzn.isEmpty()) && (lote != null && lote > 0)) {
                direccion = tvia + " " + via + " - " + tzona + " " + zona + " MZ. " + mzn + " LT. " + lote + " " + dep;
            }
        }

        direccion = direccion + localidad;

        return direccion;
    }

    public static boolean isValidoRUC(String ruc) {

        boolean ind = false;

        int val_param[] = {5, 4, 3, 2, 7, 6, 5, 4, 3, 2};

        if (ruc.length() != 11) {
            ind = false;
        } else {
            int suma = 0;
            int resto = -1;
            int resta;
            for (int i = 0; i < 10; i++) {
                suma = suma + Integer.parseInt("" + ruc.charAt(i)) * val_param[i];
            }
            resto = suma % 11;
            resta = 11 - resto;
            if (resta == 10) {
                resta = 0;
            }
            if (resta == 11) {
                resta = 1;
            }
            if (resta == Integer.parseInt("" + ruc.charAt(10))) {
                ind = true;
            } else {
                ind = false;
            }
        }
        return ind;
    }

    public static String generarCodigoCatastral(int idProvincia, int idDistrito, int idSector, int idManzana, int lote, int sublote) {
        String codigoCatastral = "";
        codigoCatastral = codigoCatastral + idProvincia + "." + idDistrito + "." + idSector + "." + idManzana + "." + lote + "." + sublote;
        return codigoCatastral;
    }

    public static String[] getCodigosRecibo(String codRec) {
        String s1 = "", s2 = "", s3 = "", codigoRecibo[] = new String[4];
        StringTokenizer st = new StringTokenizer(codRec, "-");
        int countTokens = st.countTokens();
        s1 = st.nextToken();
        s1 = "000" + s1;
        s1 = s1.substring(s1.length() - 3);
        codigoRecibo[0] = s1;
        s2 = st.nextToken();
        s2 = "00000000" + s2;
        s2 = s2.substring(s2.length() - 8);
        codigoRecibo[1] = s2;
        s3 = st.nextToken();
        s3 = "00" + s3;
        s3 = s3.substring(s3.length() - 2);
        codigoRecibo[2] = s3;
        codRec = s1 + "-" + s2 + "-" + s3;
        codigoRecibo[3] = codRec;
        verlog.debug(codRec);
        verlog.debug("" + st.countTokens());
        if (codRec.length() != 15 || countTokens != 3) {
            throw new RuntimeException("C&Oacute;DIGO INV&Aacute;LIDO");
        }
        return codigoRecibo;
    }

    public static String generarCodigoRecibo(String reccolSerie, String reccolCodigo, String reccolVerificacion) {
        return reccolSerie + "-" + reccolCodigo + "-" + reccolVerificacion;
    }

    public static void setHoraCero(Calendar calendar) {
        calendar.set(Calendar.HOUR, 0);
        calendar.set(Calendar.MINUTE, 0);
        calendar.set(Calendar.SECOND, 0);
        calendar.set(Calendar.MILLISECOND, 0);
        calendar.set(Calendar.HOUR_OF_DAY, 0);
    }

    public static void setHoraFinDia(Calendar calendar) {
        calendar.set(Calendar.HOUR, 11);
        calendar.set(Calendar.MINUTE, 59);
        calendar.set(Calendar.SECOND, 59);
        calendar.set(Calendar.MILLISECOND, 999);
        calendar.set(Calendar.HOUR_OF_DAY, 23);
    }

    public static String convierteToMD5(String cadena) throws NoSuchAlgorithmException {
        String md5 = null;
        MessageDigest mdEnc = MessageDigest.getInstance("MD5"); // Encryption algorithm
        mdEnc.update(cadena.getBytes(), 0, cadena.length());
        md5 = new BigInteger(1, mdEnc.digest()).toString(16); // Encry
        md5 = String.format("%32s", md5).replace(" ", "0");
        return md5;
    }

    public static String formalizaMensajeDividido(Map<String, String> map) {
        String mensaje = "";
        Iterator it = map.entrySet().iterator();
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            mensaje += (String) entry.getValue() + ", ";
        }
        String nuevoMensaje = mensaje.substring(0, mensaje.length() - 2);
        int ultimapos = nuevoMensaje.lastIndexOf(", ");
        String mensajeFinal = nuevoMensaje;
        if (ultimapos != -1) {
            mensajeFinal = nuevoMensaje.substring(0, ultimapos) + " y" + nuevoMensaje.substring(ultimapos + 1, nuevoMensaje.length());
        }
        return mensajeFinal;
    }

    public static String getNombreMes(int mes) {
        String nombreMes = "";
        switch (mes) {
            case 1:
                nombreMes = "ENERO";
                break;
            case 2:
                nombreMes = "FEBRERO";
                break;
            case 3:
                nombreMes = "MARZO";
                break;
            case 4:
                nombreMes = "ABRIL";
                break;
            case 5:
                nombreMes = "MAYO";
                break;
            case 6:
                nombreMes = "JUNIO";
                break;
            case 7:
                nombreMes = "JULIO";
                break;
            case 8:
                nombreMes = "AGOSTO";
                break;
            case 9:
                nombreMes = "SEPTIEMBRE";
                break;
            case 10:
                nombreMes = "OCTUBRE";
                break;
            case 11:
                nombreMes = "NOVIEMBRE";
                break;
            case 12:
                nombreMes = "DICIEMBRE";
                break;
        }
        return nombreMes;
    }

    public static String lpadS(String valueToPad, String filler, int size) {
        StringBuilder builder = new StringBuilder();
        while (builder.length() + valueToPad.length() < size) {
            builder.append(filler);
        }
        builder.append(valueToPad);
        return builder.toString();
    }

    public static String rpadS(String valueToPad, String filler, int size) {
        StringBuilder builder = new StringBuilder();
        while (builder.length() + valueToPad.length() < size) {
            builder.append(filler);
        }
        builder.insert(0, filler);
        return builder.toString();
    }

    public static String rpad(String valueToPad, char filler, int size) {
        return rpadS(valueToPad, String.valueOf(filler), size);
    }

    public static String lpad(String valueToPad, char filler, int size) {
        return lpadS(valueToPad, String.valueOf(filler), size);
    }

    public static String generaContraseniaAleatoria() {
        StringBuilder sb = new StringBuilder();
        List<String> p = new ArrayList<String>();
        java.util.Random rnd = new java.util.Random(Calendar.getInstance().getTimeInMillis());
        for (int i = 0; i < 3; i++) {
            p.add(String.valueOf(cadenaBase_minus.charAt((int) (rnd.nextDouble() * cadenaBase_minus.length()))));
            p.add(String.valueOf(cadenaBase_mayus.charAt((int) (rnd.nextDouble() * cadenaBase_mayus.length()))));
            p.add(String.valueOf(cadenaBase_especial.charAt((int) (rnd.nextDouble() * cadenaBase_especial.length()))));
            p.add(String.valueOf(cadenaBase_numeros.charAt((int) (rnd.nextDouble() * cadenaBase_numeros.length()))));
        }
        Collections.shuffle(p);
        for (String s : p) {
            sb.append(s);
        }
        return sb.toString();
    }
    
    public static String generaTokenAleatorio() {
        StringBuilder sb = new StringBuilder();
        List<String> p = new ArrayList<String>();
        java.util.Random rnd = new java.util.Random(Calendar.getInstance().getTimeInMillis());
        for (int i = 0; i < 40; i++) {
            p.add(String.valueOf(cadenaBase_mayus.charAt((int) (rnd.nextDouble() * cadenaBase_mayus.length()))));
            p.add(String.valueOf(cadenaBase_numeros.charAt((int) (rnd.nextDouble() * cadenaBase_numeros.length()))));
        }
        Collections.shuffle(p);
        for (String s : p) {
            sb.append(s);
        }
        return sb.toString().substring(0, 50);
    }
}
