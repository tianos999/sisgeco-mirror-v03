/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package pojo;

import comercial.entity.TbCronogramaFacturacion;
import java.io.Serializable;
import java.util.Date;

/**
 *
 * @author pablojesus
 */
public class CronogramaFacturacion implements Serializable {

    private int anio;
    private int mes;
    private int idProvincia;
    private int idDistrito;
    private int ciclo;
    private Date fechaInicioTomaLecturas;
    private Date fechaFinTomaLecturas;
    private Date fechaFacturacion;
    private Date fechaInicioCortes;
    private Date fechaFinCortes;
    private Date fechaInicioCiclo;
    private Date fechaFinCiclo;
    private Date fechaAcuerdo;
    private boolean flagPendiente;
    private Date fechaVencimientoRecibos;
    private Date fechaVencimientoRecibosConvenio;
    private Date fechaInicioEmisionRecibos;
    private Date fechaFinEmisionRecibos;

    public CronogramaFacturacion() {
    }

    public CronogramaFacturacion(TbCronogramaFacturacion tbCronogramaFacturacion) {
        this.anio = tbCronogramaFacturacion.getTbCronogramaFacturacionPK().getAnio();
        this.mes = tbCronogramaFacturacion.getTbCronogramaFacturacionPK().getMes();
        this.idProvincia = tbCronogramaFacturacion.getTbCronogramaFacturacionPK().getIdProvincia();
        this.idDistrito = tbCronogramaFacturacion.getTbCronogramaFacturacionPK().getIdDistrito();
        this.ciclo = tbCronogramaFacturacion.getTbCronogramaFacturacionPK().getCiclo();
        this.fechaInicioTomaLecturas = tbCronogramaFacturacion.getFechaInicioTomaLecturas();
        this.fechaFinTomaLecturas = tbCronogramaFacturacion.getFechaFinTomaLecturas();
        this.fechaFacturacion = tbCronogramaFacturacion.getFechaFacturacion();
        this.fechaInicioCortes = tbCronogramaFacturacion.getFechaInicioCortes();
        this.fechaFinCortes = tbCronogramaFacturacion.getFechaFinCortes();
        this.fechaInicioCiclo = tbCronogramaFacturacion.getFechaInicioCiclo();
        this.fechaFinCiclo = tbCronogramaFacturacion.getFechaFinCiclo();
        this.fechaAcuerdo = tbCronogramaFacturacion.getFechaAcuerdo();
        this.flagPendiente = tbCronogramaFacturacion.isFlagPendiente();
        this.fechaVencimientoRecibos = tbCronogramaFacturacion.getFechaVencimientoRecibos();
        this.fechaVencimientoRecibosConvenio = tbCronogramaFacturacion.getFechaVencimientoRecibosConvenio();
        this.fechaInicioEmisionRecibos = tbCronogramaFacturacion.getFechaInicioEmisionRecibos();
        this.fechaFinEmisionRecibos = tbCronogramaFacturacion.getFechaFinEmisionRecibos();
    }
    
    

    public int getAnio() {
        return anio;
    }

    public void setAnio(int anio) {
        this.anio = anio;
    }

    public int getCiclo() {
        return ciclo;
    }

    public void setCiclo(int ciclo) {
        this.ciclo = ciclo;
    }

    public Date getFechaAcuerdo() {
        return fechaAcuerdo;
    }

    public void setFechaAcuerdo(Date fechaAcuerdo) {
        this.fechaAcuerdo = fechaAcuerdo;
    }

    public Date getFechaFacturacion() {
        return fechaFacturacion;
    }

    public void setFechaFacturacion(Date fechaFacturacion) {
        this.fechaFacturacion = fechaFacturacion;
    }

    public Date getFechaFinCiclo() {
        return fechaFinCiclo;
    }

    public void setFechaFinCiclo(Date fechaFinCiclo) {
        this.fechaFinCiclo = fechaFinCiclo;
    }

    public Date getFechaFinCortes() {
        return fechaFinCortes;
    }

    public void setFechaFinCortes(Date fechaFinCortes) {
        this.fechaFinCortes = fechaFinCortes;
    }

    public Date getFechaFinEmisionRecibos() {
        return fechaFinEmisionRecibos;
    }

    public void setFechaFinEmisionRecibos(Date fechaFinEmisionRecibos) {
        this.fechaFinEmisionRecibos = fechaFinEmisionRecibos;
    }

    public Date getFechaFinTomaLecturas() {
        return fechaFinTomaLecturas;
    }

    public void setFechaFinTomaLecturas(Date fechaFinTomaLecturas) {
        this.fechaFinTomaLecturas = fechaFinTomaLecturas;
    }

    public Date getFechaInicioCiclo() {
        return fechaInicioCiclo;
    }

    public void setFechaInicioCiclo(Date fechaInicioCiclo) {
        this.fechaInicioCiclo = fechaInicioCiclo;
    }

    public Date getFechaInicioCortes() {
        return fechaInicioCortes;
    }

    public void setFechaInicioCortes(Date fechaInicioCortes) {
        this.fechaInicioCortes = fechaInicioCortes;
    }

    public Date getFechaInicioEmisionRecibos() {
        return fechaInicioEmisionRecibos;
    }

    public void setFechaInicioEmisionRecibos(Date fechaInicioEmisionRecibos) {
        this.fechaInicioEmisionRecibos = fechaInicioEmisionRecibos;
    }

    public Date getFechaInicioTomaLecturas() {
        return fechaInicioTomaLecturas;
    }

    public void setFechaInicioTomaLecturas(Date fechaInicioTomaLecturas) {
        this.fechaInicioTomaLecturas = fechaInicioTomaLecturas;
    }

    public Date getFechaVencimientoRecibos() {
        return fechaVencimientoRecibos;
    }

    public void setFechaVencimientoRecibos(Date fechaVencimientoRecibos) {
        this.fechaVencimientoRecibos = fechaVencimientoRecibos;
    }

    public Date getFechaVencimientoRecibosConvenio() {
        return fechaVencimientoRecibosConvenio;
    }

    public void setFechaVencimientoRecibosConvenio(Date fechaVencimientoRecibosConvenio) {
        this.fechaVencimientoRecibosConvenio = fechaVencimientoRecibosConvenio;
    }

    public boolean isFlagPendiente() {
        return flagPendiente;
    }

    public void setFlagPendiente(boolean flagPendiente) {
        this.flagPendiente = flagPendiente;
    }

    public int getIdDistrito() {
        return idDistrito;
    }

    public void setIdDistrito(int idDistrito) {
        this.idDistrito = idDistrito;
    }

    public int getIdProvincia() {
        return idProvincia;
    }

    public void setIdProvincia(int idProvincia) {
        this.idProvincia = idProvincia;
    }

    public int getMes() {
        return mes;
    }

    public void setMes(int mes) {
        this.mes = mes;
    }
}
