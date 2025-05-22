/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package helper;

import comercial.helper.Parametro;
import exceptions.ParseExcelException;
import java.util.Calendar;
import java.util.TimeZone;
import jxl.Cell;
import jxl.DateCell;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 *
 * @author pablojesus
 */
public class ParseExcel {

    public static Integer getContenidoInt(Cell celda) throws ParseExcelException {
        int fila = celda.getRow() + 1;
        int columna = celda.getColumn() + 1;
        String contenido = celda.getContents().trim();
        Integer respuesta = null;
        try {
            respuesta = Integer.parseInt(contenido, 10);
        } catch (NumberFormatException nfe) {
            throw new ParseExcelException(fila, columna, contenido, ParseExcelException.ParseTipo.NUMERO);
        }
        return respuesta;
    }
    
    public static Integer getContenidoIntNoNegative(Cell celda) throws ParseExcelException {
        int fila = celda.getRow() + 1;
        int columna = celda.getColumn() + 1;
        String contenido = celda.getContents().trim();
        Integer respuesta = null;
        try {
            respuesta = Integer.parseInt(contenido, 10);
            if (respuesta < 0) {
                throw new ParseExcelException(fila, columna, contenido, ParseExcelException.ParseTipo.NO_NEGATIVO);
            }
        } catch (NumberFormatException nfe) {
            throw new ParseExcelException(fila, columna, contenido, ParseExcelException.ParseTipo.NUMERO);
        }
        return respuesta;
    }
    public static Integer getContenidoIntNoNegativeNoMayorDigitosLectura(Cell celda) throws ParseExcelException {
        int fila = celda.getRow() + 1;
        int columna = celda.getColumn() + 1;
        String contenido = celda.getContents().trim();
        Integer respuesta = null;
        try {
            respuesta = Integer.parseInt(contenido, 10);
            if (respuesta < 0) {
                throw new ParseExcelException(fila, columna, contenido, ParseExcelException.ParseTipo.NO_NEGATIVO);
            }
            if(contenido.length()>Parametro.maximoDigitosLectura.getInt()){
                throw new ParseExcelException(fila, columna, contenido, ParseExcelException.ParseTipo.NO_MAYOR_DIGITOS_LECTURA);
            }
        } catch (NumberFormatException nfe) {
            throw new ParseExcelException(fila, columna, contenido, ParseExcelException.ParseTipo.NUMERO);
        }
        return respuesta;
    }

//    public static Integer getContenidoIntEmpty(Cell celda) throws ParseExcelException {
//        int fila = celda.getRow() + 1;
//        int columna = celda.getColumn() + 1;
//        String contenido = celda.getContents().trim();
//        Integer respuesta = null;
//        try {
//            respuesta = Integer.parseInt(contenido, 10);
//        } catch (NumberFormatException nfe) {
//            throw new ParseExcelException(fila, columna, contenido, ParseExcelException.ParseTipo.NUMERO);
//        }
//        return respuesta;
//    }

    public static Long getContenidoLong(Cell celda) throws ParseExcelException {
        int fila = celda.getRow() + 1;
        int columna = celda.getColumn() + 1;
        String contenido = celda.getContents().trim();
        Long respuesta = null;
        try {
            respuesta = Long.parseLong(contenido, 10);
        } catch (NumberFormatException nfe) {
            throw new ParseExcelException(fila, columna, contenido, ParseExcelException.ParseTipo.NUMERO);
        }
        return respuesta;
    }

    public static Double getContenidoDouble(Cell celda) throws ParseExcelException {
        int fila = celda.getRow() + 1;
        int columna = celda.getColumn() + 1;
        String contenido = celda.getContents().trim();
        Double respuesta = null;
        try {
            respuesta = Double.parseDouble(contenido);
        } catch (NumberFormatException nfe) {
            throw new ParseExcelException(fila, columna, contenido, ParseExcelException.ParseTipo.NUMERO);
        }
        return respuesta;
    }

    public static Fecha getContenidoFecha(Cell celda) throws ParseExcelException {
        int fila = celda.getRow() + 1;
        int columna = celda.getColumn() + 1;
        String contenido = celda.getContents().trim();
        Fecha respuesta = null;
        try {
            DateCell dc = (DateCell) celda;
            Calendar calendar = dc.getDateFormat().getCalendar();
            calendar.set(Calendar.MILLISECOND, -1 * TimeZone.getDefault().getRawOffset());
            respuesta = new Fecha(calendar.getTimeInMillis());
        } catch (Exception ex) {
            throw new ParseExcelException(fila, columna, contenido, ParseExcelException.ParseTipo.FECHA);
        }
        return respuesta;
    }

    public static String getContenidoNoEmpty(Cell celda) throws ParseExcelException {
        int fila = celda.getRow() + 1;
        int columna = celda.getColumn() + 1;
        String contenido = celda.getContents().trim();
        if (contenido.isEmpty()) {
            verlog.debug(">>>>>>>>>>"+columna);
            throw new ParseExcelException(fila, columna, contenido, ParseExcelException.ParseTipo.NO_VACIO);
        }
        return contenido;
    }

    public static Long getContenidoNoNegative(Cell celda) throws ParseExcelException {
        int fila = celda.getRow() + 1;
        int columna = celda.getColumn() + 1;
        String contenido = celda.getContents().trim();
        Long respuesta = null;
        try {
            respuesta = Long.parseLong(contenido, 10);
            if (respuesta < 0) {
                throw new ParseExcelException(fila, columna, contenido, ParseExcelException.ParseTipo.NO_NEGATIVO);
            }
        } catch (NumberFormatException nfe) {
            throw new ParseExcelException(fila, columna, contenido, ParseExcelException.ParseTipo.NUMERO);
        }
        return respuesta;
    }

    public static Double getContenidoDoubleNoNegative(Cell celda) throws ParseExcelException {
        int fila = celda.getRow() + 1;
        int columna = celda.getColumn() + 1;
        String contenido = celda.getContents().trim();
        Double respuesta = null;
        try {
            respuesta = Double.parseDouble(contenido);
            if (respuesta < 0) {
                throw new ParseExcelException(fila, columna, contenido, ParseExcelException.ParseTipo.NO_NEGATIVO);
            }
        } catch (NumberFormatException nfe) {
            throw new ParseExcelException(fila, columna, contenido, ParseExcelException.ParseTipo.NUMERO);
        }
        return respuesta;
    }

    public static Integer getContenidoMeses(Cell celda) throws ParseExcelException {
        int fila = celda.getRow() + 1;
        int columna = celda.getColumn() + 1;
        String contenido = celda.getContents().trim();
        Long respuesta = null;
        try {
            respuesta = Long.parseLong(contenido, 10);
            if (respuesta <= 0 || respuesta >= 13) {
                throw new ParseExcelException(fila, columna, contenido, ParseExcelException.ParseTipo.MESES);
            }
        } catch (NumberFormatException nfe) {
            throw new ParseExcelException(fila, columna, contenido, ParseExcelException.ParseTipo.NUMERO);
        }
        return respuesta.intValue();
    }

    public static String getContenido(Cell celda) {
        int fila = celda.getRow() + 1;
        int columna = celda.getColumn() + 1;
        String contenido = celda.getContents().trim();
        if (contenido.isEmpty()) {
            return null;
        }
        return contenido;
    }
    
    private static Logger verlog = LoggerFactory.getLogger(ParseExcel.class);
}