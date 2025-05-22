/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package helperWeb;

/**
 *
 * @author cesar
 */
public class HelperCadenas {

    public static String convierteComillasQuotHtml(String entrada) {
        if (entrada == null) {
            return entrada;
        }
        return entrada.replaceAll("\"", "&quot;").replaceAll("'", "&apos;").replace("\\", "&#92;");
    }
    public static String convierteQuotHtmlComillas(String entrada) {
        if (entrada == null) {
            return entrada;
        }
        return entrada.replaceAll("&quot;","\"").replaceAll("&apos;","'").replace(" \"&#92;","\\");
    }
    public static String convierteEnterHtml(String entrada){
        if (entrada == null) {
            return "";
        }
        return entrada.replaceAll("\n","&NewLine;" );
    }
}
