/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package sisgeco.seguridad.helper;

import java.io.Serializable;
import java.text.DateFormat;
import java.text.DateFormatSymbols;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.Locale;
import java.util.TimeZone;

/**
 *
 * @author pablojesus
 */
public class Fecha implements Serializable {

    public static final String DATE_FORMAT_NOW = "dd/MM/yyyy HH:mm:ss";
    public static final String DATE_FORMAT_BD = "dd-MM-yyyy HH:mm:ss.S";
    public static final String HORA_FORMAT_BD = "HH:mm a";
    public static final String DATE_FORMAT_HOUR = "HH:mm:ss";
    public static final String DATE_FORMAT_DEFAULT = "dd/MM/yyyy";
    private static final String DATE_FULL = "EEEE, dd 'de' MMMM 'del' yyyy";
    private static final String DATE_DESCRIPTA = "dd 'dias del mes de ' MMMM 'del' yyyy";
    private static final String DATE_PERIODO = "MMyyyy";
    public static final String DATE_FORMAT_SIMPLE = "yyyy-MM-dd";
    public static final String DATE_FORMAT_BASIC_1 = "yyyy-mm-dd";
    public static final String DATE_FORMAT_BASIC_2 = "dd/mm/yyyy";
    public static final String DATE_FORMAT_NOW_FILE = "dd-MM-yyyy HH-mm-ss";
    public static final char CHAR_DAY = 'd';
    public static final long MILLSECS_PER_DAY = 24 * 60 * 60 * 1000;
    
    private Calendar calendar;
    private SimpleDateFormat dateFormat;

    {
        calendar = Calendar.getInstance();
        calendar.setTimeZone(TimeZone.getDefault());
    }

    public Fecha(String fechaString, String formato) throws ParseException {
        DateFormatSymbols dfs = getDateFormatSymbols();
        dateFormat = new SimpleDateFormat(formato, dfs);
        dateFormat.setLenient(true);
        try {
            Date date = dateFormat.parse(fechaString);
            calendar.setTime(date);
        } catch (ParseException ex) {
            throw ex;
        }
    }

    public Fecha(String fechaString) throws ParseException {
        DateFormatSymbols dfs = getDateFormatSymbols();
        dateFormat = new SimpleDateFormat(DATE_FORMAT_DEFAULT, dfs);
        dateFormat.setLenient(true);
        try {
            Date date = dateFormat.parse(fechaString);
            calendar.setTime(date);
        } catch (ParseException ex) {
            throw ex;
        }
    }

    public Fecha(Date date) {
        DateFormatSymbols dfs = getDateFormatSymbols();
        dateFormat = new SimpleDateFormat(DATE_FORMAT_DEFAULT, dfs);
        calendar.setTime(date);
    }

    public Fecha(long millis) {
        DateFormatSymbols dfs = getDateFormatSymbols();
        dateFormat = new SimpleDateFormat(DATE_FORMAT_DEFAULT, dfs);
        calendar.setTimeInMillis(millis);
    }

    public Fecha(Date date, String formato) {
        DateFormatSymbols dfs = getDateFormatSymbols();
        dateFormat = new SimpleDateFormat(formato, dfs);
        calendar.setTimeInMillis(date.getTime());
    }

    public Fecha() {
        DateFormatSymbols dfs = getDateFormatSymbols();        
        dateFormat = new SimpleDateFormat(DATE_FORMAT_DEFAULT, dfs);
    }

    public void setDateFormat(String stringDateFormat) {
        DateFormatSymbols dfs = getDateFormatSymbols();
        dateFormat = new SimpleDateFormat(stringDateFormat, dfs);
    }

    public int getAnio() {
        return calendar.get(Calendar.YEAR);
    }

    public int getMes() {
        return calendar.get(Calendar.MONTH);
    }

    public int getDiaMes() {
        return calendar.get(Calendar.DAY_OF_MONTH);
    }

    public int getDiaSemana() {
        return calendar.get(Calendar.DAY_OF_WEEK);
    }

    public int getDiaAnio() {
        return calendar.get(Calendar.DAY_OF_YEAR);
    }

    public int getHora() {
        return calendar.get(Calendar.HOUR_OF_DAY);
    }

    public int getMinuto() {
        return calendar.get(Calendar.MINUTE);
    }

    public int getSegundo() {
        return calendar.get(Calendar.SECOND);
    }

    public int getMilisegundo() {
        return calendar.get(Calendar.MILLISECOND);
    }

    public Date getDate() {
        return calendar.getTime();
    }

    public Calendar getCalendar() {
        return calendar;
    }

    public String getFecha() {
        return dateFormat.format(calendar.getTime());
    }

    public String getFechaFull() {
        SimpleDateFormat clone = (SimpleDateFormat) dateFormat.clone();
        clone.applyPattern(DATE_FULL);
        return clone.format(calendar.getTime());
    }

    public long getTime() {
        return calendar.getTimeInMillis();
    }

    public static Date getDate(String fechaString) throws ParseException {
        DateFormatSymbols dfs = getDateFormatSymbols();
        SimpleDateFormat sdf = new SimpleDateFormat(DATE_FORMAT_DEFAULT, dfs);
        sdf.setLenient(true);
        Date date = null;
        date = sdf.parse(fechaString);
        return date;
    }

    public long getDiff(Fecha fechaMayor, Fecha fechaMenor, char tipo) {
        long mseg_mayor = fechaMayor.getTime();
        long mseg_menor = fechaMenor.getTime();
        long diff = mseg_mayor - mseg_menor;
        switch (tipo) {
            case Fecha.CHAR_DAY:
                diff = diff / Fecha.MILLSECS_PER_DAY;
                break;               
        }
        return diff;

    }

    public static String getPeriodoActual() {
        Date d = Calendar.getInstance().getTime();
        SimpleDateFormat df = new SimpleDateFormat(DATE_PERIODO);
        return df.format(d);
    }

    public static String getFechaDescrita(Date date) { 
        String string = "";
        Fecha f = new Fecha(date, DATE_DESCRIPTA);
        string = f.getFecha();
        return string;
    }

    private static DateFormatSymbols getDateFormatSymbols() {
        Locale.setDefault(new Locale("es_PE"));
        DateFormatSymbols dfs = new DateFormatSymbols(Locale.getDefault());

        String[] newShortMonths = {"ene", "feb", "mar", "abr", "may", "jun", "jul", "ago", "sep", "oct", "nov", "dic"};
        dfs.setShortMonths(newShortMonths);

        String[] newMonths = {"enero", "febrero", "marzo", "abril", "mayo", "junio", "julio", "agosto", "septiembre", "octubre", "noviembre", "diciembre"};
        dfs.setMonths(newMonths);

        String[] newEras = {"AC", "DC"};
        dfs.setEras(newEras);

        String[] newWeekdays = {"", "domingo", "lunes", "martes", "miercoles", "jueves", "viernes", "sabado"};
        dfs.setWeekdays(newWeekdays);

        String[] newShortWeekdays = {"", "dom", "lun", "mar", "mie", "jue", "vie", "sab"};
        dfs.setShortWeekdays(newShortWeekdays);

        String[] newAmpms = {"AM", "PM"};
        dfs.setAmPmStrings(newAmpms);
        return dfs;
    }
    
    public static String cambiarFormato(String fecha, String deFormato,String aFormato) throws ParseException{
        DateFormat formatter = new SimpleDateFormat(deFormato); 
        Date date = (Date)formatter.parse(fecha); 
        SimpleDateFormat formato = new SimpleDateFormat(aFormato); 
        String fechaConFormato = formato.format(date); 
        return fechaConFormato;
    }

    @Override
    public String toString() {
        return "Fecha{" + "calendar=" + calendar + ", dateFormat=" + dateFormat + '}';
    }

    
}
