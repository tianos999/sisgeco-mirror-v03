/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package helperWeb;

/**
 *
 * @author cmop
 */
public class Utiles_Hora_Cliente {

    private int hora;
    private int minutos;
    private String amPm; //para identificar si el formato es de 12 horas
    private final String am = "am";
    private final String pm = "pm";

    public Utiles_Hora_Cliente(String hora, String minutos, String amPm) throws NumberFormatException {
        hora=hora.trim();minutos=minutos.trim();amPm=amPm.trim();
        if ((this.amPm = amPm) == null) {
            throw new NullPointerException("AM/PM no puede ser Null");
        }
        if (this.amPm.compareToIgnoreCase(am)!=0 && this.amPm.compareToIgnoreCase(pm)!=0) {
            throw new NullPointerException("AM/PM no puede ser:" + amPm);
        }

        if (hora == null) {
            throw new NullPointerException("Hora no puede ser Null");
        }
        if (minutos == null) {
            throw new NullPointerException("Los Minutos son Null");
        }
        try {
            this.hora = Integer.parseInt(hora);
            if (this.amPm.equals(am)) {
                if (this.hora < 0 || this.hora > 12) {
                    throw new NumberFormatException();
                }
            } else if (this.amPm.equals(pm)) {
                if (this.hora < 0 || this.hora > 23) {
                    throw new NumberFormatException();
                }
            }
        } catch (NumberFormatException e) {
            throw new NumberFormatException("Hora no puede tomar el valor: " + hora);
        }
        try {
            this.minutos = Integer.parseInt(minutos);
        } catch (NumberFormatException e) {
            throw new NumberFormatException("Minutos no puede tomar el valor: " + minutos);
        }
    }

    public Utiles_Hora_Cliente(String hora, String minutos) throws NumberFormatException {
        hora=hora.trim();minutos=minutos.trim();
        if (hora == null) {
            throw new NullPointerException("Hora no puede ser Null");
        }
        if (minutos == null) {
            throw new NullPointerException("Los Minutos son Null");
        }
        try {
            this.hora = Integer.parseInt(hora);
        } catch (NumberFormatException e) {
            throw new NumberFormatException("Hora no puede tomar el valor: " + hora);
        }
        try {
            this.minutos = Integer.parseInt(minutos);
        } catch (NumberFormatException e) {
            throw new NumberFormatException("Minutos no puede tomar el valor: " + minutos);
        }
    }

    public String getHoraToBD() throws NullPointerException {
        String rpta = "", rptaMinuto = "-1";
        int rptaHora = -1;
        rptaMinuto =String.valueOf(this.minutos);

        if ((rptaHora = this.hora) < 12 && rptaHora != 0) {
            if (this.amPm.equals("pm")) {
                rptaHora += 12;
            }
        } else if (rptaHora == 12) {
            if (this.amPm.equals("am")) {
                rptaHora = 0;
            }
        }
        rpta = rpta.concat("00").concat(String.valueOf(rptaHora));
        rpta = rpta.substring(rpta.length() - 2, rpta.length());
        rptaMinuto=rptaMinuto.concat("00").concat(String.valueOf(rptaMinuto));
        rptaMinuto = rptaMinuto.substring(rptaMinuto.length() - 2, rptaMinuto.length());
        rpta +=":"+ rptaMinuto;
        return rpta;
    }

    public String getHoraToCliente() throws NullPointerException {
        String rpta = "", rptaMinuto = "-1", rptaAmPm = "-1";
        int rptaHora = -1;
        rptaMinuto = String.valueOf(this.minutos);
        if ((rptaHora = this.hora) < 12) {
            rptaAmPm = am;
        } else if (rptaHora == 12) {
            rptaAmPm = pm;
        } else {
            rptaHora -= 12;
            rptaAmPm = pm;
        }
        rpta = rpta.concat("00").concat(String.valueOf(rptaHora));
        rpta = rpta.substring(rpta.length() - 2, rpta.length());
        rptaMinuto=rptaMinuto.concat("00").concat(String.valueOf(rptaMinuto));
        rptaMinuto = rptaMinuto.substring(rptaMinuto.length() - 2, rptaMinuto.length());
        rpta +=":"+rptaMinuto + " " + rptaAmPm;
        return rpta;
    }

    public static String parseToBD(String hora) {
        int posEsp = -1;
        String rpta = "-1";
        if ((posEsp = hora.indexOf(" ")) != -1) {
            String h = hora.substring(0, hora.indexOf(":"));
            String m = hora.substring(hora.indexOf(":") + 1, posEsp);
            rpta = new Utiles_Hora_Cliente(h, m, hora.substring(posEsp + 1)).getHoraToBD();
        }
        return rpta;
    }

    public static String parseToCliente(String hora) {
        int pos = -1;
        String rpta = "-1";
        if ((pos = hora.indexOf(":")) != -1) {
            String h = hora.substring(0, pos);
            String m = hora.substring(pos + 1);
            rpta = new Utiles_Hora_Cliente(h, m).getHoraToCliente();
        }
        return rpta;
    }
    /*para testear la clase */

//    public static void main(String[] args) {
//        
//        
//        Utiles_Hora_Cliente uhc1 = new helperWeb.Utiles_Hora_Cliente("12", "10", "pm");
//        
//        Utiles_Hora_Cliente uhc2 = new helperWeb.Utiles_Hora_Cliente("19", "10");
//        
//    }
    /*
     */
}
