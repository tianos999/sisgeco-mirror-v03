/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package exceptions;

import comercial.helper.Parametro;
import java.io.Serializable;

/**
 *
 * @author pablojesus
 */
public class ParseExcelException extends RuntimeException implements Serializable{

    /**
     * Constructs an instance of <code>ParseExcelException</code> with the specified detail message.
     * @param msg the detail message.
     */
    private int fila;
    private String columna;
    private String contenido;
    private ParseTipo tipo;

    public enum ParseTipo implements Serializable {

        NUMERO("NUMERO"),
        FECHA("FECHA"),
        NO_VACIO("NO VACIO"),
        NO_NEGATIVO("NO NEGATIVO"),
        MESES("MES"),
        NO_MAYOR_DIGITOS_LECTURA("NO MAYOR "+Parametro.maximoDigitosLectura.getVal()+" DÍGITOS"),
        DUPLICADO("DUPLICADO"),
        CODIGO_LECTURA_DESHABILITADO("CÓDIGO DE LECTURA DESHABILITADO"),
        CODIGO_IMPEDIMENTO_LECTURA_DESHABILITADO("CÓDIGO DE IMPEDIMENTO DE LECTURA DESHABILITADO"),
        CODIGO_OBSERVACION_LECTURA_DESHABILITADO("CÓDIGO DE OBSERVACIÓN DE LECTURA DESHABILITADO");
        
        private String descripcion;

        private ParseTipo(String descripcion) {
            this.descripcion = descripcion;
        }

        @Override
        public String toString() {
            return descripcion;
        }
    }

    public ParseExcelException(int fila, int columna, String contenido, ParseTipo tipo) {
        super("LA FILA " + (fila) + " Y COLUMNA '" + ((char) (64 + columna)) + "' CON CONTENIDO \"" + contenido + "\" DEBE SER " + tipo);
        int asciiArroba = 64;
        this.fila = fila;
        this.columna = String.valueOf((char) (asciiArroba + columna));
        this.contenido = contenido;
        this.tipo = tipo;
    }

    public String getColumna() {
        return columna;
    }

    public int getFila() {
        return fila;
    }

    public ParseTipo getTipo() {
        return tipo;
    }

    public String getContenido() {
        return contenido;
    }

    @Override
    public String toString() {
        return "ParseExcelException{" + "fila=" + fila + ", columna=" + columna + ", contenido=" + contenido + ", tipo=" + tipo + '}';
    }        
}
