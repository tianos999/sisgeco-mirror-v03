/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package helper;

import java.text.ParseException;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

/**
 *
 * @author Cristhian Davila
 */
public class CalculoDiasMesAnio {

    public List<Date> calculaDiasDelAnio(int anio)throws ParseException {
        List<Date> list = new ArrayList<Date>();
        for (int mes = 1; mes <= 12; mes++) {
            int calculaCantidadDias = calculaCantidadDias(anio, mes);
            for (int dia = 1; dia <= calculaCantidadDias; dia++) {
                list.add(new Fecha(formatoDiasMes(dia) + "/" + formatoDiasMes(mes) + "/" + anio).getDate());
            }
        }
        return list;
    }

    public List<Date> calculaDiasDelMes(int anio, int mes) throws ParseException {
        List<Date> list = new ArrayList<Date>();
        int calculaCantidadDias = calculaCantidadDias(anio, mes);
        for (int dia = 1; dia <= calculaCantidadDias; dia++) {
            list.add(new Fecha(formatoDiasMes(dia) + "/" + formatoDiasMes(mes) + "/" + anio).getDate());
        }

        return list;
    }

    public List<Date> calculaDiaEspecial(int diaEspecial, int Anio) throws ParseException {
        Fecha fecha = null;
        int diaSemana ;
        diaEspecial = diaEspecial == 7 ? diaEspecial - 6 : diaEspecial + 1;
        List<Date> diasEspeciales = new ArrayList<Date>();
        List<Date> list = calculaDiasDelAnio(Anio);
        for (Date fechaAnio : list) {
            fecha =  new Fecha(fechaAnio);
            diaSemana = fecha.getDiaSemana();
            if(diaSemana == diaEspecial){
                diasEspeciales.add(fechaAnio);
            }            
        }        

        return diasEspeciales;
    }

    public String formatoDiasMes(int diames) {
        return (diames < 10) ? ("0" + diames) : "" + diames;
    }

    private int calculaCantidadDias(int a, int m) {
        if ((m == 1) || (m == 3) || (m == 5) || (m == 7) || (m == 8) || (m == 10) || (m == 12)) {
            return 31;

        } else if ((m == 4) || (m == 6) || (m == 9) || (m == 11)) {
            return 30;

        } else if (m == 2) {

            if ((((a % 4) == 0) && ((a % 100)) != 100) || ((a % 400) == 0)) {
                return 29;
            }
            return 28;
        } else {
            return -1;
        }
    }
}
