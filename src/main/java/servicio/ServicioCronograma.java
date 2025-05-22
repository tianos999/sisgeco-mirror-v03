/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package servicio;

import comercial.entity.TbCronogramaFacturacion;
import facturacion.bussiness.AdministrarCronogramaFacturacionBusinessLocal;
import helper.Fecha;
import java.util.Calendar;
import java.util.Date;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

/**
 *
 * @author pablojesus
 */
@Service
public class ServicioCronograma {

    @Autowired
    private AdministrarCronogramaFacturacionBusinessLocal cronogramaFacturacionBusinessLocal;

    private enum Proceso {
        NO_INICIO,
        INICIO,
        ESP_LECTUR,
        EN_LECTUR,
        ESP_FACTUR,
        EN_FACTUR,
        FIN_FACTUR,
        EN_VENCIM,
        EN_CORTE,
        FIN;
        @Override
        public String toString() {
            return super.toString();
        }
    }

    private enum Estado {

        NO_INICIA,
        INICIADO,
        FINALIZAD;

        @Override
        public String toString() {
            return super.toString();
        }
    }

    private Proceso obtenerProcesoNormal(TbCronogramaFacturacion tbCronogramaFacturacionActual) {
        Date fechaInicioCicloActual = tbCronogramaFacturacionActual.getFechaInicioCiclo();
        Date fechaInicioTomaLecturasActual = tbCronogramaFacturacionActual.getFechaInicioTomaLecturas();
        Date fechaFinTomaLecturasActual = tbCronogramaFacturacionActual.getFechaFinTomaLecturas();
        Date fechaFacturacionActual = tbCronogramaFacturacionActual.getFechaFacturacion();
        Date fechaFinCicloActual = tbCronogramaFacturacionActual.getFechaFinCiclo();
        Calendar instance = Calendar.getInstance();
        Date fechaActual = instance.getTime();
        setCeroElDia(fechaActual);
        Proceso procesoNormal = null;
        Estado estadoCiclo = getEstadoProcesoEntreFechas(fechaInicioCicloActual, fechaFinCicloActual, fechaActual);
        switch (estadoCiclo) {
            case NO_INICIA:
                procesoNormal = Proceso.NO_INICIO;
                break;
            case INICIADO:
                Estado estadoTomaLect = getEstadoProcesoEntreFechas(fechaInicioTomaLecturasActual, fechaFinTomaLecturasActual, fechaActual);
                switch (estadoTomaLect) {
                    case NO_INICIA:
                        procesoNormal = Proceso.ESP_LECTUR;
                        break;
                    case INICIADO:
                        procesoNormal = Proceso.EN_LECTUR;
                        break;
                    case FINALIZAD:
                        Estado estadoFact = getEstadoProcesoEntreFechas(fechaFacturacionActual, fechaFacturacionActual, fechaActual);
                        switch (estadoFact) {
                            case NO_INICIA:
                                procesoNormal = Proceso.ESP_FACTUR;
                                break;
                            case INICIADO:
                                procesoNormal = Proceso.EN_FACTUR;
                                break;
                            case FINALIZAD:
                                procesoNormal = Proceso.FIN_FACTUR;
                                break;
                        }
                        break;
                }
                break;
            case FINALIZAD:
                procesoNormal = Proceso.FIN;
                break;

        }
        return procesoNormal;
    }

    private boolean estaEnProcesoCorte(TbCronogramaFacturacion tbCronogramaFacturacionActual) {
        Proceso procesoCorte = null;
        Calendar instance = Calendar.getInstance();
        Date fechaActual = instance.getTime();
        setCeroElDia(fechaActual);
        TbCronogramaFacturacion tbCronogramaFacturacionAnterior = cronogramaFacturacionBusinessLocal.obtenerCronogramaFacturacionAnterior(tbCronogramaFacturacionActual);
        if (tbCronogramaFacturacionAnterior != null) {
            Date fechaInicioCortesAnterior = tbCronogramaFacturacionAnterior.getFechaInicioCortes();
            Date fechaFinCortesAnterior = tbCronogramaFacturacionAnterior.getFechaFinCortes();
            verlog.debug("CORT ANT: " + new Fecha(fechaInicioCortesAnterior).getFecha() + " - " + new Fecha(fechaFinCortesAnterior).getFecha());
            Estado estadoCAnt = getEstadoProcesoEntreFechas(fechaInicioCortesAnterior, fechaFinCortesAnterior, fechaActual);
            switch (estadoCAnt) {
                case NO_INICIA:
                case FINALIZAD:
                    procesoCorte = null;
                    break;
                case INICIADO:
                    procesoCorte = Proceso.EN_CORTE;
                    break;
            }
        }
        return procesoCorte != null;
    }  

    private Estado getEstadoProcesoEntreFechas(Date beforeDate, Date afterDate, final Date currentDate) {
        Estado pos = null;
        setCeroElDia(beforeDate);
        setCeroElDia(afterDate);
        setCeroElDia(currentDate);
        if (beforeDate.before(currentDate) || beforeDate.equals(currentDate)) {
            if (afterDate.equals(currentDate) || afterDate.after(currentDate)) {
                pos = Estado.INICIADO;
            } else {
                pos = Estado.FINALIZAD;
            }
        } else {
            pos = Estado.NO_INICIA;
        }
        return pos;
    }

    private void setCeroElDia(Date date) {
        Fecha f = new Fecha(date);
        Calendar c = f.getCalendar();
        c.set(c.get(Calendar.YEAR), c.get(Calendar.MONTH), c.get(Calendar.DAY_OF_MONTH), 0, 0, 0);
        long timeInMillis = c.getTimeInMillis();
        long time = timeInMillis / 1000;
        c.setTimeInMillis(time * 1000);
        date.setTime(c.getTimeInMillis());
    }
    private static Logger verlog = LoggerFactory.getLogger(ServicioCronograma.class);
}
