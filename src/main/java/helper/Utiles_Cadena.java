/*
 * Utiles_Cadena.java
 *
 * Created on 14 de julio de 2007, 03:28 AM
 *
 * To change this template, choose Tools | Template Manager
 * and open the template in the editor.
 */

package helper;
/**
 *
 * @author 
 */
public class Utiles_Cadena {
    
    /** Creates a new instance of Utiles_Cadena */
    public Utiles_Cadena() {
    }
    
    public static String completaCeros( String cad, int n ){
        
        int tam = cad.length();
        while( tam < n ){
            cad = "0" + cad;
            tam++;
        }
        return cad;
    }
    
    public static String completaCerosFinal( String cad, int n ){
        
        int tam = cad.length();
        while( tam < n ){
            cad = cad + "0";
            tam++;
        }
        return cad;
    }
    
    public static String completaEspaciosInicio( String cad, int n ){
        
        int tam = cad.length();
        while( tam < n ){
            cad = " " + cad;
            tam++;
        }
        return cad;
    }
    
    public static String completaEspaciosFinal( String cad, int n ){ 
        int tam = cad.length();
        while( tam < n ){
            cad += " ";
            tam++;
        }
        return cad;
    }
     
    public static boolean noEsDigito( String cad ){
        for( int i = 0; i < cad.length(); i++ ){
            if ( !Character.isDigit( cad.charAt( i ) ) ){
                return true;
            }
        }
        return false;
    }
    
    public static String imprimeDatosCliente(String[] cadenaSplit, int tipo){
        int sizeCadenaSplit = cadenaSplit.length;
        int posicionApellidoMaterno = sizeCadenaSplit - 1;
        int posicionApellidoPaterno = sizeCadenaSplit - 2;
        String nombre = "";
        int i = 0;
        // LA CADENA DEBE TENER EL SGTE ORDEN: NOMBRES+APELLIDO PATERNO+APELLIDO MATERNO
        switch (tipo) {
            case 1://NOMBRES
                if(sizeCadenaSplit == 1 || sizeCadenaSplit == 2){//TIENE UNO O DOS ELEMENTOS
                    nombre = cadenaSplit[0];
                }else if(sizeCadenaSplit>2){//TIENE MÁS DE DOS ELEMENTOS
                    for(String nombres:cadenaSplit){
                        if(i<posicionApellidoPaterno){
                            nombre += nombres+" ";
                        }else{
                            break;
                        }
                        i++;
                    }
                }
                break;
            case 2://APELLIDO PATERNO
                if(sizeCadenaSplit==2){//TIENE DOS ELEMENTOS
                    nombre = cadenaSplit[sizeCadenaSplit - 1];
                }else if(sizeCadenaSplit>2){
                    nombre = cadenaSplit[posicionApellidoPaterno];
                }
                break;
            case 3://APELLIDO MATERNO
                if(sizeCadenaSplit>2){//TIENE MÁS DE DOS ELEMENTOS
                    nombre = cadenaSplit[posicionApellidoMaterno];
                }
                break;
        }
        nombre = nombre.trim();
        return nombre;
    }
    //Este metodo se hizo para formatear un numero para la exportacion de dlas planillas electronicas
    public static String formatearNumero( String num ){
        String cad = null;
        String cad2 = null;        
        int pos = num.indexOf(".");
        int pos2 = num.indexOf("@");
        if( pos2 != -1 ){
            return null;
        }
        if( pos != -1 ){
            cad = num.substring( 0, pos );
            cad2 = num.substring( pos + 1, num.length() );
        }else{            
            return null;    //Me indica que no es un numero por lo que debo 
        }        
        cad2 = completaCerosFinal( cad2.trim(), 2 );
        if( noEsDigito( cad + cad2 ) ){ 
            return null;                     
        }
        return cad + cad2;
        
    }    
}
