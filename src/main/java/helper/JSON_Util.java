/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package helper;

import java.util.Date;
import net.sf.json.JsonConfig;
import net.sf.json.processors.DefaultValueProcessor;
import net.sf.json.processors.JsonValueProcessor;

/**
 *
 * @author pjatoche
 */
public class JSON_Util {

    public static void registrarValorPorDefecto(JsonConfig x, Class clase, final Object object) {

        x.registerDefaultValueProcessor(clase, new DefaultValueProcessor() {
            @Override
            public Object getDefaultValue(Class type) {
                return object;
            }
        });

    }

    public static void registrarProcesoParaFecha(JsonConfig x, final String patron) {
        x.registerJsonValueProcessor(Date.class, new JsonValueProcessor() {
            @Override
            public Object processArrayValue(Object value, JsonConfig jsonConfig) {
                return value;
            }

            @Override
            public Object processObjectValue(String key, Object value, JsonConfig jsonConfig) {
                if (value == null) {
                    return "";
                }
                Date d = (Date) value;
                Fecha f = new Fecha(d, patron);
                return f.getFecha();
            }
        });
    }

    public static void registrarProcesoParaFecha(JsonConfig x) {
        registrarProcesoParaFecha(x, Fecha.DATE_FORMAT_SIMPLE);
    }

    public static JsonConfig getJsonConfigMayus() {
        JsonConfig jsonConfig = new JsonConfig();
        jsonConfig.registerJsonValueProcessor(String.class, new JsonValueProcessor() {
            @Override
            public Object processArrayValue(Object value, JsonConfig jsonConfig) {
                return value;
            }

            @Override
            public Object processObjectValue(String key, Object value, JsonConfig jsonConfig) {
                Object nuevoValor = value;
//                System.out.println(key);
//                System.out.println(value);
//                System.out.println(jsonConfig);
//                System.out.println("____________________");
                if (nuevoValor != null && !nuevoValor.toString().contains("[{")) {
//                    System.out.println("**********");
                    return nuevoValor.toString().toUpperCase();
                }
                return nuevoValor;
            }
        });
        return jsonConfig;
    }
}
