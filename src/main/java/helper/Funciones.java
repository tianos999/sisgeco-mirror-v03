/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package helper;

import comercial.helper.Parametro;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.PrintStream;
import java.lang.reflect.Field;
import java.math.BigDecimal;
import java.math.BigInteger;
import java.math.RoundingMode;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.text.DecimalFormat;
import java.text.DecimalFormatSymbols;
import java.util.Calendar;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Random;
import java.util.StringTokenizer;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.hibernate.Session;

/**
 *
 * @author pablojesus
 */
public class Funciones {

    private static Logger verlog = LoggerFactory.getLogger(Funciones.class);

    public static BigDecimal redondeaMontoCircularAnterior(BigDecimal monto) {
        double a = monto.doubleValue();
        double b = (a * 10);
        double h = (((int) (b)) + (((b - (int) (b)) * 10) < 5 ? 0.00 : 0.50)) / 10;
        return new BigDecimal(h).setScale(2, RoundingMode.HALF_EVEN);
    }
    public static boolean esMontoTotalConRedondeoAnterior(BigDecimal monto){
        boolean flagEsMontoTotalConRedondeoAnterior = false;
        double a = monto.doubleValue();
        double b = (a * 10);
        double h = (b - (int) (b)) * 10;
        if(h==5){
            flagEsMontoTotalConRedondeoAnterior = true;
        }
        return flagEsMontoTotalConRedondeoAnterior;
    }
    public static BigDecimal redondeaMonto(BigDecimal monto) {
        double a = monto.doubleValue();
        double b = (a * 10);
//        double h = (((int) (b)) + (((b - (int) (b)) * 10) < 5 ? 0.00 : 0.50)) / 10;
        double h = (double)((int) (b))/ 10;//CIRCULAR No. 0033-2018-BCRP del 31/10/2018.
        return new BigDecimal(h).setScale(2, RoundingMode.HALF_EVEN);
    }
    
    public static BigDecimal obtenerRedondeo(BigDecimal monto){//CIRCULAR No. 0033-2018-BCRP del 31/10/2018.
        double h = (monto.doubleValue()*100)%10;
        h = -(h/100);
        return new BigDecimal(h).setScale(2, RoundingMode.HALF_EVEN);
    }
    
    public static Parametro getTipoDocumento(String idTipoDocumento) {
        return Parametro.getTipoDocumento(idTipoDocumento);
    }

    public static Parametro getTipoServicio(String idTipoServicio) {
        return Parametro.getTipoServicio(idTipoServicio);
    }

    public static Parametro getTipoCliente(String idTipoCliente) {
        return Parametro.getTipoCliente(idTipoCliente);
    }

    public static String getNombreCompleto(String nombreCliente, String apellidoPaterno, String apellidoMaterno) {
        String aP = apellidoPaterno == null || apellidoPaterno.trim().isEmpty() ? "" : " " + apellidoPaterno.trim();
        String aM = apellidoMaterno == null || apellidoMaterno.trim().isEmpty() ? "" : " " + apellidoMaterno.trim();
        return nombreCliente + aP + aM;
    }

    public static String getNombreCompletoApellidosNombre(String nombreCliente, String apellidoPaterno, String apellidoMaterno) {
        String aP = apellidoPaterno == null || apellidoPaterno.trim().isEmpty() ? "" : apellidoPaterno.trim();
        String aM = apellidoMaterno == null || apellidoMaterno.trim().isEmpty() ? "" : " " + apellidoMaterno.trim();
        String nC = nombreCliente == null || nombreCliente.trim().isEmpty() ? "" : " " + nombreCliente.trim();
        return aP + aM + nC;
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
//        return decimalImporte.multiply(decimalIgv).setScale(2, RoundingMode.HALF_EVEN);
        return redondeaDecimales(decimalImporte.multiply(decimalIgv), 2);
    }

    public static BigDecimal redondeaDecimales(BigDecimal valor, int escala) {
        BigDecimal rpta = null;
        BigDecimal valor3d = valor.setScale(escala + 1, RoundingMode.HALF_EVEN);
        StringBuilder escalastring = new StringBuilder("#.");
        for (int i = 0; i <= escala; i++) {
            escalastring.append("#");
        }
//        System.out.println("-->" + escalastring.toString());
        DecimalFormat formato = new DecimalFormat(escalastring.toString(), new DecimalFormatSymbols(Locale.UK));
        String valor3dString = formato.format(valor3d);
        String ultimo = valor3dString.substring(valor3dString.length() - 1);
        Integer ultimoInt = Integer.parseInt(ultimo);
        if (ultimoInt >= 5) {
            rpta = valor.setScale(escala, RoundingMode.HALF_UP);
        } else if (ultimoInt < 5) {
            rpta = valor.setScale(escala, RoundingMode.HALF_DOWN);
        }
        return rpta;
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
                direccion = tvia + " " + via + " N° " + numero + " - " + tzona + " " + zona + " MZ. " + mzn + " LT. " + lote + dep;
            } else if ((mzn == null || mzn.isEmpty()) && (lote == null || lote == 0)) {
                direccion = tvia + " " + via + " N° " + numero + " - " + tzona + " " + zona + dep;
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
        if(s1.indexOf("S")==0){
            s1 = "000" + s1;
            s1 = s1.substring(s1.length() - 4);
        }else{
            s1 = "000" + s1;
            s1 = s1.substring(s1.length() - 3);
        }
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
        if (countTokens != 3) {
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

    public static String obtenerInicialZonalPorProvincia(int idProvincia) {
        String letraInicial = "";
        switch (idProvincia) {
            case 1://piura
                letraInicial = "P";
                break;
            case 4://morropon (chulucanas)
                letraInicial = "C";
                break;
            case 5://paita
                letraInicial = "PAI";
                break;
            case 6://sullana
                letraInicial = "S";
                break;
            case 7://talara
                letraInicial = "T";
                break;
        }
        return letraInicial;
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

    public static String convierteToMD5(String cadena) throws NoSuchAlgorithmException {
        String md5 = null;
        MessageDigest mdEnc = MessageDigest.getInstance("MD5"); // Encryption algorithm
        mdEnc.update(cadena.getBytes(), 0, cadena.length());
        md5 = new BigInteger(1, mdEnc.digest()).toString(16); // Encry
        md5 = String.format("%32s", md5).replace(" ", "0");
        return md5;
    }

    public static String obtenerFechaVencimientoSoloDíasHabiles(Fecha fechaInicial, int dias_vencimiento) throws Exception {
        int diasRealesTomar = 0;
        int i = 0;
        Calendar miCalendario = Calendar.getInstance();
        Calendar miCalendarioReal = Calendar.getInstance();
        miCalendarioReal.setTime(fechaInicial.getDate());
        miCalendario.setTime(fechaInicial.getDate());

        while (i < dias_vencimiento) {
            miCalendario.add(Calendar.DATE, 1);
            if (miCalendario.get(Calendar.DAY_OF_WEEK) != Calendar.SUNDAY && miCalendario.get(Calendar.DAY_OF_WEEK) != Calendar.SATURDAY) {
                i++;
            }
            diasRealesTomar++;
        }

        miCalendarioReal.add(Calendar.DATE, diasRealesTomar);
        return new Fecha(miCalendarioReal.getTime()).getFecha();
    }

    public static int obtenerTamanioMuestra(int poblacion) {
        int tamanioMuestra = 0;
        float z = 1.96f;
        float p = 0.5f;
        float q = 0.5f;
        float error = 0.05f;
        float dividendo = (float) (Math.pow(z, 2) * p * q * poblacion);
        float divisor = (float) (((poblacion - 1) * Math.pow(error, 2)) + Math.pow(z, 2) * p * q);
        tamanioMuestra = (int) (dividendo / divisor);
        return tamanioMuestra;
    }

    public static boolean isNumeric(String cadena) {
        try {
            Integer.parseInt(cadena);
            return true;
        } catch (NumberFormatException nfe) {
            return false;
        }
    }

    /**
     * *
     * calcula que la cifra de las centimas del monto recaudado sea 0 ó 5.
     *
     * @param total
     * @return
     */
    public static BigDecimal redondeaEfectivoDeposito(BigDecimal total) {
        BigDecimal a = total;
        BigDecimal cien = new BigDecimal("100");
        BigDecimal diez = new BigDecimal("10");
        BigDecimal h;
        Integer c;
        int b = a.multiply(cien).intValue() - a.multiply(diez).intValue() * 10;
        if (b > 0) {
            c = (b <= 5 ? (5 - b) : (10 - b));
//            c = 10-b;
            h = a.add(new BigDecimal(c.toString()).divide(cien));
        } else {
            h = a;
        }
        return redondeaDecimales(h, 2);
    }

    public static String completarNumeroConCeros(Integer len, Long value) {
        return String.format("%0" + len + "d", value);
    }

    public static void escribirArchivo(List<String> lista, String rutaArchivo, String nombreArchivo, Boolean escribirVacio) throws FileNotFoundException {
        PrintStream stream;
        String ruta;

        if (escribirVacio || !lista.isEmpty()) {
            ruta = rutaArchivo + nombreArchivo;
            stream = new PrintStream(new FileOutputStream(ruta));
            for (String linea : lista) {
                stream.println(linea);
            }
            stream.close();
        }
    }

    public static void escribirArchivo(String linea, String rutaArchivo, String nombreArchivo, Boolean escribirVacio) throws FileNotFoundException {
        PrintStream stream;
        String ruta;
        if (escribirVacio || linea != null) {
            ruta = rutaArchivo + nombreArchivo;
            stream = new PrintStream(new FileOutputStream(ruta));
            stream.println(linea);
            stream.close();
        }
    }
    
    public static String[] getCodigosComprobanteElectronico(String codRec) {
        String s1 = "", s2 = "", s3 = "", codigoRecibo[] = new String[4];
        StringTokenizer st = new StringTokenizer(codRec, "-");
        int countTokens = st.countTokens();
        s1 = st.nextToken();
        s1 = "0000" + s1;
        s1 = s1.substring(s1.length() - 4);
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
        if (codRec.length() != 16 || countTokens != 3) {
            throw new RuntimeException("C&Oacute;DIGO INV&Aacute;LIDO");
        }
        return codigoRecibo;
    }
    
    public static String[] getCodigoComprobantePagarPorWEB(String codRec) {
        String s1 = "", s2 = "", codigoRecibo[] = new String[3];
        StringTokenizer st = new StringTokenizer(codRec, "-");
        int countTokens = st.countTokens();
        s1 = st.nextToken();
        if(s1.indexOf("S")==0 || s1.indexOf("F")==0){
            s1 = "000" + s1;
            s1 = s1.substring(s1.length() - 4);
        }else{
            s1 = "000" + s1;
            s1 = s1.substring(s1.length() - 3);
        }
        codigoRecibo[0] = s1;
        s2 = st.nextToken();
        s2 = "00000000" + s2;
        s2 = s2.substring(s2.length() - 8);
        codigoRecibo[1] = s2;
        codRec = s1 + "-" + s2;
        codigoRecibo[2] = codRec;
        verlog.debug(codRec);
        verlog.debug("" + st.countTokens());
        if (countTokens != 2) {
            throw new RuntimeException("C&Oacute;DIGO INV&Aacute;LIDO");
        }
        return codigoRecibo;
    }
    
    
    public static Long getSiguienteCorrelativoTabla(Session s, String nombreTabla, String nombreColumnaId) {        
        Object object = s.createQuery("SELECT MAX(t."+nombreColumnaId+ ") FROM " + nombreTabla + " t").setMaxResults(1).uniqueResult();
        //else System.out.println("VALOR: " + ((Long) object + 1));                       
        Long siguiente = object == null ? 1 : ((Long) object + 1);
        return siguiente;
    }
    
    public static String generarClave(String cad1, String cad2, String cad3) {
        String[] sufijos = {"!", "@", "#", "Xyz", "ABC", "2025"};
        Random random = new Random();
        String iniciales = cad1.substring(0, 1).toUpperCase() + cad2.substring(0, 1).toUpperCase() + cad3.substring(0, 1).toUpperCase();
        int numeroAleatorio = 100 + random.nextInt(900); // Número de 3 dígitos aleatorio
        String sufijo = sufijos[new Random().nextInt(sufijos.length)]; // Método para agregar un sufijo especial
        
        return iniciales + numeroAleatorio + sufijo;
    }    
}
