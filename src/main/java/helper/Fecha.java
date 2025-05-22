
/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package helper;

import comercial.helper.Parametro;
import java.io.Serializable;
import java.sql.Timestamp;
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

    public static final String DATE_FORMAT_DATETIME_12HOURS = "dd/MM/yyyy hh:mm a";
    public static final String DATE_FORMAT_hhmmss = "dd/MM/yyyy hh:mm:ss a";
    public static final String DATE_FORMAT_NOW = "dd/MM/yyyy HH:mm:ss";
    public static final String DATE_FORMAT_NOW_2 = "dd/MM/yyyy HH:mm";
    public static final String DATE_FORMAT_NOW_MSEC = "dd/MM/yyyy HH:mm:ss.SSS";
    public static final String DATE_FORMAT_BD = "dd-MM-yyyy HH:mm:ss.S";
    public static final String DATE_FORMAT_BD_2 = "yyyy-MM-dd HH:mm:ss.SSS";
    public static final String DATE_HORA_FORMAT_VISANET_PAGOPROGRAMADO = "yyyy-MM-dd HH:mm:ss";
    public static final String DATE_FORMAT_VISANET_PAGO_PROGRAMADO = "dd-MM-yyyy";
    public static final String HORA_FORMAT_BD = "HH:mm a"; // ej. 16:30 PM
    public static final String HORA_FORMAT_LOCALE = "hh:mm a"; // ej.  04:30 PM
    public static final String DATE_FORMAT_HOUR = "HH:mm:ss"; 
    public static final String DATE_FORMAT_HOUR_MSEC = "HH:mm:ss.SSS";
    public static final String DATE_FORMAT_DEFAULT = "dd/MM/yyyy";
    public static final String DATE_FULL = "EEEE, dd 'de' MMMM 'del' yyyy";
    public static final String DATE_DESCRIPTA = "dd ' de ' MMMM 'del' yyyy";
    public static final String DATE_DESCRIPTA_CON_HORA = "dd ' de ' MMMM 'del' yyyy, hh:mm a";
    public static final String DATE_PERIODO = "MMyyyy";
    public static final String DATE_FORMAT_SIMPLE = "yyyy-MM-dd";
    public static final String DATE_FORMAT_BASIC_1 = "yyyy-mm-dd";// para fechas traídas de BD
    public static final String DATE_FORMAT_BASIC_2 = "dd/mm/yyyy";
    public static final String DATE_FORMAT_NOW_FILE = "dd-MM-yyyy HH-mm-ss";
    public static final String DATE_FORMAT_BANCO = "yyyyMMdd";
    public static final String DATE_FORMAT_BANBIF = "ddMMyy";
    public static final String HORA_FORMAT_BANCO = "HHmmss";
    public static final String DATE_HORA_FORMAT_BANCO = "yyyyMMddHHmmss";
    public static final String DATE_DIA_HORA_FORMAT_VISANET = "yyMMddHHmmss";
    public static final String DATE_FORMAT_VISANET = "ddMMyyyy";
    public static final String DATE_FORMAT_VISANET_DIA_HORA = "ddMMyyyyhhmm";
    public static final String DATE_FORMAT_DESCRIPICION_INGLES = "EEE MMM dd HH:mm:ss zzz yyyy";
    public static final char CHAR_YEAR = 'y';
    public static final char CHAR_MONTH = 'M';
    public static final char CHAR_DAY = 'd';
    public static final char CHAR_WEEK = 'w';
    public static final char CHAR_HOUR = 'H';
    public static final char CHAR_MINUTE = 'm';
    public static final char CHAR_SECOND = 's';
    public static final long MILLSECS_PER_YEAR = (long) 12 * 4 * 7 * 24 * 60 * 60 * 1000;
    public static final long MILLSECS_PER_MONTH = (long) 4 * 7 * 24 * 60 * 60 * 1000;
    public static final long MILLSECS_PER_WEEK = (long) 7 * 24 * 60 * 60 * 1000;
    public static final long MILLSECS_PER_DAY = (long) 24 * 60 * 60 * 1000;
    public static final long MILLSECS_PER_HOUR = (long) 60 * 60 * 1000;
    public static final long MILLSECS_PER_MINUTE = (long) 60 * 1000;
    public static final long MILLSECS_PER_SECOND = (long) 1000;
    private Calendar calendar;
    private SimpleDateFormat dateFormat;
    private SimpleDateFormat horaFormat;
    private static final int tamNombrePlanilla = 8;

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
    
    public Fecha(Date date, Date time, String formato) throws ParseException {
        DateFormatSymbols dfs = getDateFormatSymbols();
        dateFormat = new SimpleDateFormat(formato, dfs);
        String fecha = cambiarFormatoInmediato(date, DATE_FORMAT_DEFAULT);
        System.out.println("fecha : " + fecha);
        String hora = cambiarFormatoInmediato(time, DATE_FORMAT_HOUR_MSEC);
        System.out.println("hora : " + hora);
        try {
        Date fechaHora =  dateFormat.parse(fecha + " " + hora);        
        calendar.setTime(fechaHora);
        } catch (ParseException ex) {
            System.out.println("EXCEPCION_FECHA: " + ex.toString());
            throw ex;
        }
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

    public String getFechaDiaAnterior() {
        calendar.add(Calendar.DAY_OF_YEAR, -1);
        return dateFormat.format(calendar.getTime());
    }
    
    public static Date sumarHoras(Date fecha, int horas) {
        Calendar calendar = Calendar.getInstance();
        calendar.setTime(fecha); // Configuramos la fecha que se recibe
        calendar.add(Calendar.HOUR, horas);  // numero de días a añadir, o restar en caso de días<0
        return calendar.getTime(); // Devuelve el objeto Date con los nuevos días añadidos
    }
    
    public Date sumarDiasFecha(Date fecha, int dias) {
        Calendar calendar = Calendar.getInstance();
        calendar.setTime(fecha); // Configuramos la fecha que se recibe
        calendar.add(Calendar.DAY_OF_YEAR, dias);  // numero de días a añadir, o restar en caso de días<0
        return calendar.getTime(); // Devuelve el objeto Date con los nuevos días añadidos
    }

    public static Date sumarDiasToFecha(Date fecha, int dias) {
        Calendar calendar = Calendar.getInstance();
        calendar.setTime(fecha); // Configuramos la fecha que se recibe
        calendar.add(Calendar.DAY_OF_YEAR, dias);  // numero de días a añadir, o restar en caso de días<0
        return calendar.getTime(); // Devuelve el objeto Date con los nuevos días añadidos
    }

    public static Date obtenerInicioDia(Date fecha) {
        Calendar cal;
        cal = Calendar.getInstance();
        cal.setTime(fecha);
        cal.set(Calendar.HOUR_OF_DAY, cal.getActualMinimum(Calendar.HOUR_OF_DAY));
        cal.set(Calendar.MINUTE, cal.getActualMinimum(Calendar.MINUTE));
        cal.set(Calendar.MILLISECOND, cal.getActualMinimum(Calendar.MILLISECOND));
        cal.set(Calendar.SECOND, cal.getActualMinimum(Calendar.SECOND));
        return new Timestamp(cal.getTimeInMillis());
    }

    public Date sumarMesesFecha(Date fecha, int meses) {
        Calendar calendar = Calendar.getInstance();
        calendar.setTime(fecha); // Configuramos la fecha que se recibe
        calendar.add(Calendar.MONTH, meses);  // numero de días a añadir, o restar en caso de días<0
        return calendar.getTime(); // Devuelve el objeto Date con los nuevos días añadidos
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

    public Date getDateConFormato(String formato) throws ParseException {
        return new SimpleDateFormat(formato).parse(this.getFecha());
    }
    
    public static Date getDateConFormato(String fecha, String formato) throws ParseException {
        return new SimpleDateFormat(formato).parse(fecha);
    }

    public static long getDiff(Date fechaMayor, Date fechaMenor, char tipo) {
//        System.out.println("Fecha Mayor: " + fechaMayor + "\nFecha Menor: " + fechaMenor);
        long mseg_mayor = fechaMayor.getTime();
        long mseg_menor = fechaMenor.getTime();
        long diff = mseg_mayor - mseg_menor;
        switch (tipo) {
            case Fecha.CHAR_YEAR:
                diff = diff / Fecha.MILLSECS_PER_YEAR;
                break;
            case Fecha.CHAR_MONTH:
                diff = diff / Fecha.MILLSECS_PER_MONTH;
                break;
            case Fecha.CHAR_WEEK:
                diff = diff / Fecha.MILLSECS_PER_WEEK;
                break;
            case Fecha.CHAR_DAY:
                diff = diff / Fecha.MILLSECS_PER_DAY;
                break;
            case Fecha.CHAR_HOUR:
                diff = diff / Fecha.MILLSECS_PER_HOUR;
                break;
            case Fecha.CHAR_MINUTE:
                diff = diff / Fecha.MILLSECS_PER_MINUTE;
                break;
            case Fecha.CHAR_SECOND:
                diff = diff / Fecha.MILLSECS_PER_SECOND;
                break;
        }
//        System.out.println("Diff: " + diff);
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
    
    public static String getFechaFull(Date date) {
        String string = "";
        Fecha f = new Fecha(date, DATE_FULL);
        string = f.getFecha();
        return string;
    }

    public String getFechaDescrita() {
        String string = "";
        this.setDateFormat(DATE_DESCRIPTA);
        string = this.getFecha();
        return string;
    }

    public String getFechaDescritaConHora() {
        String string = "";
        this.setDateFormat(DATE_DESCRIPTA_CON_HORA);
        string = this.getFecha();
        return string;
    }

    public static Date getTimeFromHourString(String hour) {
        Calendar hora = Calendar.getInstance();
        hora.set(Calendar.HOUR, Integer.parseInt(hour.substring(0, hour.indexOf(':'))));
        hora.set(Calendar.MINUTE, Integer.parseInt(hour.substring(hour.indexOf(':') + 1, hour.indexOf(' '))));
        String am = hour.substring(hour.indexOf(' ') + 1).toUpperCase();

        hora.set(Calendar.AM_PM, am.equals("AM") ? 0 : 1);

        return hora.getTime();
    }

    private static DateFormatSymbols getDateFormatSymbols() {
        Locale.setDefault(new Locale("es_PE"));
        DateFormatSymbols dfs = new DateFormatSymbols(Locale.getDefault());

        String[] newShortMonths = {"ene", "feb", "mar", "abr", "may", "jun", "jul", "ago", "sep", "oct", "nov", "dic"};
        dfs.setShortMonths(newShortMonths);

        String[] newMonths = {"Enero", "Febrero", "Marzo", "Abril", "Mayo", "Junio", "Julio", "Agosto", "Septiembre", "Octubre", "Noviembre", "Diciembre"};
        dfs.setMonths(newMonths);

        String[] newEras = {"AC", "DC"};
        dfs.setEras(newEras);

        String[] newWeekdays = {"", "Domingo", "Lunes", "Martes", "Miercoles", "Jueves", "Viernes", "Sabado"};
        dfs.setWeekdays(newWeekdays);

        String[] newShortWeekdays = {"", "dom", "lun", "mar", "mie", "jue", "vie", "sab"};
        dfs.setShortWeekdays(newShortWeekdays);

        String[] newAmpms = {"AM", "PM"};
        dfs.setAmPmStrings(newAmpms);
        return dfs;
    }

    public static String cambiarFormato(String fecha, String deFormato, String aFormato) throws ParseException {
        DateFormat formatter = new SimpleDateFormat(deFormato);
        Date date = (Date) formatter.parse(fecha);
        SimpleDateFormat formato = new SimpleDateFormat(aFormato);
        String fechaConFormato = formato.format(date);
        return fechaConFormato;
    }

    public static String cambiarFormatoInmediato(Date fecha, String aFormato) {
        return new SimpleDateFormat(aFormato).format(fecha);
    }

    public static Date cambiarFormatoInmediatoReturnDate(Date fecha, String aFormato) throws ParseException {
        //Ejm cambiarFormatoInmediatoReturnDate(fecha1 2017-06-02 11:50:02.499, Fecha.DATE_FORMAT_DEFAULT) = fecha2 Fri Jun 02 00:00:00 COT 2017
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat(aFormato);
        Date date = (Date) simpleDateFormat.parse(simpleDateFormat.format(fecha));
        return date;
    }
    
    @Override
    public String toString() {
        return "Fecha{" + "calendar=" + calendar + ", dateFormat=" + dateFormat + '}';
    }

    public static int numeroDeDiasEntreFechas(Calendar fechaInicial, Calendar fechaFinal) {
        int numDias = 0;
        while (fechaInicial.before(fechaFinal)) {
            numDias++;
            fechaInicial.add(Calendar.DATE, 1);
        }
        return numDias - 1;
    }
    
    public static int numeroDeDiasEntreFechas(Date fechaInicial, Date fechaFinal) {
        int numDias = 0;
//        System.out.println("fechaInicial: " + fechaInicial.toString());
//        System.out.println("fechaFinal: " + fechaFinal.toString());        
        Calendar fechaInicialCal = Calendar.getInstance();
        fechaInicialCal.setTime(fechaInicial);
        Calendar fechaFinalCal = Calendar.getInstance();
        fechaFinalCal.setTime(fechaFinal);
//        System.out.println("fechaInicialCal: " + fechaInicialCal.toString());
//        System.out.println("fechaFinalCal: " + fechaFinalCal.toString());
        
        while (fechaInicialCal.before(fechaFinalCal)) {
            numDias++;
            fechaInicialCal.add(Calendar.DATE, 1);
        }
//        System.out.println("numDias " + numDias);
        return numDias - 1;
    }
    
    public static boolean esIgualOMayorAFecha(Date fechaInicial, Date fechaFinal){
        return new Fecha(fechaInicial, Fecha.DATE_FORMAT_DEFAULT).getFecha().compareTo(new Fecha(fechaFinal, Fecha.DATE_FORMAT_DEFAULT).getFecha()) >= 0;
    }
    
    public static boolean esIgualAFecha(Date fechaInicial, Date fechaFinal){
        return new Fecha(fechaInicial, Fecha.DATE_FORMAT_DEFAULT).getFecha().equals(new Fecha(fechaFinal, Fecha.DATE_FORMAT_DEFAULT).getFecha());
    }

    public static int numeroDeDiasHabilesEntreFechas(Calendar fechaInicial, Calendar fechaFinal) {
        //System.out.println("========fechaInicial " + fechaInicial.getTime().toString());//Tue Oct 20 16:46:41 COT 2015
        //System.out.println("========fechaFinal " + fechaFinal.getTime().toString());// Tue Oct 20 16:46:43 COT 2015 días=0
        int numDias = 0;
        //add la condicion igual por si las fechas a comparar solo tienen date y no time. por ejm en ProblemaBussines.java buscarSeguimientoProblema()
        while (fechaInicial.before(fechaFinal) || fechaInicial.equals(fechaFinal)) {
            if (fechaInicial.get(Calendar.DAY_OF_WEEK) != Calendar.SUNDAY && fechaInicial.get(Calendar.DAY_OF_WEEK) != Calendar.SATURDAY) {
//                System.out.println("fecha: " + fechaInicial.getTime().toString() + "<" + fechaFinal.getTime().toString());
                numDias++;
            }
            fechaInicial.add(Calendar.DATE, 1);
        }
        return numDias - 1;
    }

    public static int numeroDeDiasCalendarioEntreFechas(Calendar fechaInicial, Calendar fechaFinal) {
        //Se recomienda el Calendar inicial tenga valores cero en la hora para que pueda pasar la condicion equals del if. Puede user metodo cambiarFormatoInmediatoReturnDate
        int numDias = 0;
        //add la condicion igual por si las fechas a comparar solo tienen date y no time. por ejm en ProblemasBussines.java buscarSeguimientoProblema()
        while (fechaInicial.before(fechaFinal) || fechaInicial.equals(fechaFinal)) {
            //if (fechaInicial.get(Calendar.DAY_OF_WEEK) != Calendar.SUNDAY && fechaInicial.get(Calendar.DAY_OF_WEEK) != Calendar.SATURDAY) {
            //System.out.println("fecha: " + fechaInicial.getTime().toString() + "<" + fechaFinal.getTime().toString());                
            numDias++;
            //}
            fechaInicial.add(Calendar.DATE, 1);
        }
        return numDias - 1;
    }

    public static int numeroDeHorasHabilesEntreFechas(Calendar horaInicial, Calendar horaFinal) {
        /*System.out.println("========horaInicial1 " + horaInicial.getTime().toString());
        System.out.println("========horaInicial2 " + horaInicial.toString());
        System.out.println("========horaFinal1 " + horaFinal.getTime().toString());
        System.out.println("========horaFinal2 " + horaFinal.toString());*/
        int numHoras = 0;
        while (horaInicial.before(horaFinal)) {
            if (horaInicial.get(Calendar.HOUR_OF_DAY) >= Parametro.HoraAtencionCliente_INCIO.getInt() && horaInicial.get(Calendar.HOUR_OF_DAY) <= Parametro.HoraAtencionCliente_FIN.getInt()) {
//                System.out.println("fecha: " + horaInicial.getTime().toString() + "<" + horaFinal.getTime().toString());
                numHoras++;
            }
            horaInicial.add(Calendar.HOUR_OF_DAY, 1);
        }
        return numHoras - 1;
    }

    public static Date obtenerfechaAPartirDeNumeroDeDias(int numDias) {
        Calendar instance = Calendar.getInstance();
        instance.add(Calendar.DATE, numDias);
        return instance.getTime();
    }

    public static String formatearPlanillaAFecha(String planilla) {
        if (!planilla.isEmpty() && planilla.length() == tamNombrePlanilla) {
            String year = planilla.substring(0, 4);
            String month = planilla.substring(4, 6);
            String day = planilla.substring(6, 8);
            return day + "/" + month + "/" + year;
        }
        return "";
    }

    public static boolean fechasIguales(Calendar fechaInicial, Calendar fechaFinal) {
        return !(fechaInicial.before(fechaFinal) || fechaInicial.after(fechaFinal));
    }

    public static boolean esPeriodoValido(int mes, int anio) {
        Fecha now = new Fecha();
        int mesActual = now.getMes() + 1;
        int anioActual = now.getAnio();
        return anio <= anioActual ? mes <= mesActual : false;
    }

    public String getHoraFormateada() {
        DateFormatSymbols dfs = getDateFormatSymbols();
        horaFormat = new SimpleDateFormat(HORA_FORMAT_LOCALE, dfs);
        return horaFormat.format(calendar.getTime());
    }

    public static String getFechaBanco(Date date) {
        String string;
        Fecha f = new Fecha(date, DATE_FORMAT_BANCO);
        string = f.getFecha();
        return string;
    }
    
    public static String getFechaVisanet(Date date) {
        String string;
        Fecha f = new Fecha(date, DATE_FORMAT_VISANET);
        string = f.getFecha();
        return string;
    }
    
    public static String getFechaVisanetDiaHora(Date date) {
        String string;
        Fecha f = new Fecha(date, DATE_FORMAT_VISANET_DIA_HORA);
        string = f.getFecha();
        return string;
    }

    public static String getFechaHoraBanco(Date date) {
        String string;
        Fecha f = new Fecha(date, DATE_HORA_FORMAT_BANCO);
        string = f.getFecha();
        return string;
    }
    
    public static String getFechaHoraVisanet(Date date) {
        String string;
        Fecha f = new Fecha(date, DATE_DIA_HORA_FORMAT_VISANET);
        string = f.getFecha();
        return string;
    }

    public static String getFechaSimple(Date date) {
        String string;
        Fecha f = new Fecha(date, DATE_FORMAT_SIMPLE);
        string = f.getFecha();
        return string;
    }

    public static String getHoraBanco(Date date) {
        String string;
        Fecha f = new Fecha(date, HORA_FORMAT_BANCO);
        string = f.getFecha();
        return string;
    }
    
    public static String getFechaBanBif(Date date) {
        String string;
        Fecha f = new Fecha(date, DATE_FORMAT_BANBIF);
        string = f.getFecha();
        return string;
    }
    
    public static String getHoraBD(Date date) {
        String string;
        Fecha f = new Fecha(date, HORA_FORMAT_BD);
        string = f.getFecha();
        return string;
    }
    
    public static String getHoraLocale(Date date) {
        String string;
        Fecha f = new Fecha(date, HORA_FORMAT_LOCALE);
        string = f.getFecha();
        return string;
    }
    
        public static String getFechaDefecto(Date date) {
        String string;
        Fecha f = new Fecha(date, DATE_FORMAT_DEFAULT);
        string = f.getFecha();
        return string;
    }
}
