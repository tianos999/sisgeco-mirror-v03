/*
 * Utiles_Varios.java
 *
 * Created on 23 de agosto de 2007, 9:09
 *
 * To change this template, choose Tools | Template Manager
 * and open the template in the editor.
 */
package helper;

import comercial.helper.BASE64DecodedMultipartFile;
import comercial.helper.Parametro;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Properties;
import javax.swing.JComboBox;
import javax.swing.SwingConstants;
import javax.swing.table.DefaultTableCellRenderer;
import net.sf.json.JSONArray;
import net.sf.json.JSONObject;
import net.sf.json.JsonConfig;
import net.sf.json.processors.DefaultDefaultValueProcessor;
import net.sf.json.processors.JsonValueProcessor;
import org.apache.commons.codec.binary.Base64;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.web.multipart.MultipartFile;

/**
 *
 *
 */
public class Utiles_Varios {

    /**
     * Creates a new instance of Utiles_Varios
     */
    private static Logger verlog = LoggerFactory.getLogger(Utiles_Varios.class);

    public Utiles_Varios() {
    }

    public static String obtenerPropiedad(String propiedad) {
        try {
            //Cargando propiedades de archivo
            Properties propiedades = new Properties();
            propiedades.load(new FileInputStream("./config/config.properties"));
            //Asignando propiedades
            return propiedades.getProperty(propiedad);
        } catch (FileNotFoundException ex) {
            //Logger.getLogger(Utiles_Varios.class.getName()).log(Level.SEVERE, null, ex);
        } catch (IOException ex) {
            //  Logger.getLogger(Utiles_Varios.class.getName()).log(Level.SEVERE, null, ex);
        }
        return "S:\\Sistemas EJB\\";
    }

    public static double redondear(Double x) {
//        NumberFormat nf = NumberFormat.getInstance();
//        //Establecemos el numero de decimales
//        nf.setMaximumFractionDigits(2);
//        //Convertimos el numero
//        String st=nf.format(x);
//        
//        st = st.replace(".", "");
//        st = st.replace(",", ".");
//        return Double.valueOf(st);
        //System.out.println("Valor antes Redondear: "+x);
        Double valorRedondeado = Math.rint(x * 100) / 100;
        //System.out.println("Valor redondeado: "+valorRedondeado);
        return valorRedondeado;
    }

    public static double redondear(Double x, int numDecimales) {
        double base = Math.pow(10, numDecimales);
        Double valorRedondeado = Math.rint(x * base) / base;
        return valorRedondeado;
    }

    public static int[] clonarArreglo(int[] arr) {
        int[] arreglo = new int[arr.length];
        for (int i = 0; i < arr.length; i++) {
            arreglo[i] = arr[i];
        }
        return arreglo;
    }

    public static String getCadena(ArrayList al) {
        String cad = "";
        for (int i = 0; i < al.size(); i++) {
            cad = cad + " " + (al.get(i).toString()).trim();
        }
        return cad;
    }

    public static void centraCeldasTabla(javax.swing.JTable jt) {
        int c = jt.getColumnCount();
        DefaultTableCellRenderer tcr = new DefaultTableCellRenderer();
        tcr.setHorizontalAlignment(SwingConstants.CENTER);

        //Alineación de Detalle
        for (int i = 0; i < c; i++) {
            jt.getColumnModel().getColumn(i).setCellRenderer(tcr);
        }
    }

    public static void alineaColumnasTabla(javax.swing.JTable jt, int col[]) {
        int c = jt.getColumnCount();

        for (int i = 0; i < c; i++) {
            DefaultTableCellRenderer tcr = new DefaultTableCellRenderer();
            switch (col[i]) {
                case 0:
                    tcr.setHorizontalAlignment(SwingConstants.LEFT);
                    break;
                case 1:
                    tcr.setHorizontalAlignment(SwingConstants.CENTER);
                    break;
                case 2:
                    tcr.setHorizontalAlignment(SwingConstants.RIGHT);
                    break;
            }
            jt.getColumnModel().getColumn(i).setCellRenderer(tcr);
        }
    }

    public static void llenaComboString(ArrayList res, JComboBox cmb, int col) {
        ArrayList temp;
        for (int i = 0; i < res.size() - 2; i++) {
            temp = (ArrayList) res.get(i);
            cmb.addItem(temp.get(col - 1));
        }
    }

    public static HashMap getHashMapParametros(String[][] arr) {
        HashMap hm = new HashMap();
        for (int i = 0; i < arr.length; i++) {
            hm.put(arr[i][0], arr[i][1]);
        }
        return hm;
    }

    public static boolean isContenido(int[] arr, int n) {
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] == n) {
                return true;
            }
        }
        return false;
    }

    public static ArrayList convertirListToArrayList(List datos) {
        ArrayList arrayList = new ArrayList(1), temp = new ArrayList(1);
        String d1;
        for (Object obj : datos) {
            List array = ((List) obj);
            temp = new ArrayList(1);
            for (Object obj1 : array) {
                try {
                    d1 = obj1.toString();
                } catch (Exception e) {
                    d1 = "";
                }
                temp.add(d1);
            }
            arrayList.add(temp);
        }
        return arrayList;
    }

    public static Map obtenerParametrosRequestFromArrayJSON(JSONArray jsonArray) throws Exception {
        Map parametros = new HashMap();
        for (int i = 0; i < jsonArray.size(); i++) {
            JSONObject jSONObject = jsonArray.getJSONObject(i);
            Parametro tipoDato = Parametro.getTipoDato(jSONObject.getString("tipoDato"));
//            verlog.info("tipoDato: " + tipoDato.getDescripcion());
//            verlog.info("valor: " + jSONObject.get("value"));
            switch (tipoDato) {
                case TipoDato_STRING:
                    parametros.put(jSONObject.getString("key"), "null".equals(jSONObject.getString("value")) ? null : jSONObject.getString("value"));
                    break;
                case TipoDato_INTEGER:
                    parametros.put(jSONObject.getString("key"), ((jSONObject.get("value") != null && jSONObject.get("value").toString().length() > 0) ? jSONObject.getInt("value") : -1));
                    break;
                case TipoDato_LONG:
                    parametros.put(jSONObject.getString("key"), ((jSONObject.get("value") != null && jSONObject.get("value").toString().length() > 0) ? jSONObject.getLong("value") : -1));
                    break;
                case TipoDato_BOOLEAN:
                    parametros.put(jSONObject.getString("key"), jSONObject.getBoolean("value"));
                    break;
                case TipoDato_DATE:
                    parametros.put(jSONObject.getString("key"), ((jSONObject.get("value") != null && jSONObject.get("value").toString().length() > 0) ? Fecha.getDate(jSONObject.getString("value")) : null));
                    break;
                case TipoDato_BIGDECIMAL:
                    parametros.put(jSONObject.getString("key"), ((jSONObject.get("value") != null && jSONObject.get("value").toString().length() > 0) ? BigDecimal.valueOf(jSONObject.getDouble("value")) : null));
                    break;
                default:
                    parametros.put(jSONObject.getString("key"), jSONObject.get("value"));
                    break;
            }
        }
        return parametros;
    }

    public static String getEspaciosEnBlancoHTML(int numeroEspaciosEnBlanco) {
        String nbsp = "";
        for (int i = 0; i < numeroEspaciosEnBlanco; i++) {
            nbsp = nbsp + "&nbsp;";
        }
        return nbsp;
    }

    public static JsonConfig obtenerDateSqlJsonConfig() {
        JsonConfig x = new JsonConfig();
        x.registerDefaultValueProcessor(java.sql.Date.class, new DefaultDefaultValueProcessor() {

            @Override
            public Object getDefaultValue(Class type) {
                return "";
            }
        });
        x.registerJsonValueProcessor(java.sql.Date.class, new JsonValueProcessor() {

            @Override
            public Object processArrayValue(Object value, JsonConfig jsonConfig) {
                return value;
            }

            @Override
            public Object processObjectValue(String key, Object value, JsonConfig jsonConfig) {
                if (value == null) {
                    return "";
                }
                Date d = (java.sql.Date) value;
                Fecha f = new Fecha(d);
                return f.getFecha();
            }
        });
        return x;
    }
    
    public static MultipartFile obteniendoMultipartFile(String archivoBase64Aux, String nombreArchivo, String extension, String contentType) {
        String archivoBase64 = archivoBase64Aux.substring(archivoBase64Aux.indexOf(",") + 1, archivoBase64Aux.length());
        byte[] decodedBytes = Base64.decodeBase64(archivoBase64);
        MultipartFile multipartFile = new BASE64DecodedMultipartFile(decodedBytes, nombreArchivo, extension, contentType); 
        return multipartFile;
    }
    
    public final static int ALINEA_IZQUIERDA = 0;
    public final static int ALINEA_CENTRO = 1;
    public final static int ALINEA_DERECHA = 2;
}
