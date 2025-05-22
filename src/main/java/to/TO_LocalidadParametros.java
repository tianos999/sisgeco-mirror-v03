/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package to;

import comercial.entity.TbLocalidad;
import helper.Fecha;
import java.io.Serializable;
import java.util.Date;

/**
 *
 * @author test
 */
public class TO_LocalidadParametros implements Serializable{
    
    private Long idCorrLocalidadParametro;
    private Long idCorrLocalidad;
    private String horarioNegociacion01Inicio;
    private String horarioNegociacion01Fin;
    private String horarioNegociacion02Inicio;
    private String horarioNegociacion02Fin;
    private String horarioInspeccion01Inicio;
    private String horarioInspeccion01Fin;
    private String horarioInspeccion02Inicio;
    private String horarioInspeccion02Fin;
    private int intervaloNegociaciones;
    private int intervaloInspecciones;
    

    public TO_LocalidadParametros() {
    }

    public TO_LocalidadParametros(Long idCorrLocalidadParametro, Date horarioNegociacion01Inicio, Date horarioNegociacion01Fin, Date horarioNegociacion02Inicio, Date horarioNegociacion02Fin, Date horarioInspeccion01Inicio, Date horarioInspeccion01Fin, Date horarioInspeccion02Inicio, Date horarioInspeccion02Fin, int intervaloNegociaciones, int intervaloInspecciones, TbLocalidad idCorrLocalidad) {
        
        this.idCorrLocalidadParametro = idCorrLocalidadParametro;
        this.horarioNegociacion01Inicio = new Fecha(horarioNegociacion01Inicio, Fecha.DATE_FORMAT_NOW).getFecha(); 
        this.horarioNegociacion01Fin = new Fecha(horarioNegociacion01Fin, Fecha.DATE_FORMAT_NOW).getFecha(); 
        this.horarioNegociacion02Inicio = new Fecha(horarioNegociacion02Inicio, Fecha.DATE_FORMAT_NOW).getFecha(); 
        this.horarioNegociacion02Fin = new Fecha(horarioNegociacion02Fin, Fecha.DATE_FORMAT_NOW).getFecha(); 
        this.horarioInspeccion01Inicio = new Fecha(horarioInspeccion01Inicio, Fecha.DATE_FORMAT_NOW).getFecha(); 
        this.horarioInspeccion01Fin = new Fecha(horarioInspeccion01Fin, Fecha.DATE_FORMAT_NOW).getFecha(); 
        this.horarioInspeccion02Inicio = new Fecha(horarioInspeccion02Inicio, Fecha.DATE_FORMAT_NOW).getFecha(); 
        this.horarioInspeccion02Fin = new Fecha(horarioInspeccion02Fin, Fecha.DATE_FORMAT_NOW).getFecha(); 
        this.intervaloNegociaciones = intervaloNegociaciones;
        this.intervaloInspecciones = intervaloInspecciones;
        this.idCorrLocalidad = idCorrLocalidad.getIdCorrLocalidad();
    }
    
    public String getHorarioInspeccion01Fin() {
        return horarioInspeccion01Fin;
    }

    public void setHorarioInspeccion01Fin(String horarioInspeccion01Fin) {
        this.horarioInspeccion01Fin = horarioInspeccion01Fin;
    }

    public String getHorarioInspeccion01Inicio() {
        return horarioInspeccion01Inicio;
    }

    public void setHorarioInspeccion01Inicio(String horarioInspeccion01Inicio) {
        this.horarioInspeccion01Inicio = horarioInspeccion01Inicio;
    }

    public String getHorarioInspeccion02Fin() {
        return horarioInspeccion02Fin;
    }

    public void setHorarioInspeccion02Fin(String horarioInspeccion02Fin) {
        this.horarioInspeccion02Fin = horarioInspeccion02Fin;
    }

    public String getHorarioInspeccion02Inicio() {
        return horarioInspeccion02Inicio;
    }

    public void setHorarioInspeccion02Inicio(String horarioInspeccion02Inicio) {
        this.horarioInspeccion02Inicio = horarioInspeccion02Inicio;
    }

    public String getHorarioNegociacion01Fin() {
        return horarioNegociacion01Fin;
    }

    public void setHorarioNegociacion01Fin(String horarioNegociacion01Fin) {
        this.horarioNegociacion01Fin = horarioNegociacion01Fin;
    }

    public String getHorarioNegociacion01Inicio() {
        return horarioNegociacion01Inicio;
    }

    public void setHorarioNegociacion01Inicio(String horarioNegociacion01Inicio) {
        this.horarioNegociacion01Inicio = horarioNegociacion01Inicio;
    }

    public String getHorarioNegociacion02Fin() {
        return horarioNegociacion02Fin;
    }

    public void setHorarioNegociacion02Fin(String horarioNegociacion02Fin) {
        this.horarioNegociacion02Fin = horarioNegociacion02Fin;
    }

    public String getHorarioNegociacion02Inicio() {
        return horarioNegociacion02Inicio;
    }

    public void setHorarioNegociacion02Inicio(String horarioNegociacion02Inicio) {
        this.horarioNegociacion02Inicio = horarioNegociacion02Inicio;
    }

    public Long getIdCorrLocalidad() {
        return idCorrLocalidad;
    }

    public void setIdCorrLocalidad(Long idCorrLocalidad) {
        this.idCorrLocalidad = idCorrLocalidad;
    }

    public Long getIdCorrLocalidadParametro() {
        return idCorrLocalidadParametro;
    }

    public void setIdCorrLocalidadParametro(Long idCorrLocalidadParametro) {
        this.idCorrLocalidadParametro = idCorrLocalidadParametro;
    }

    public int getIntervaloInspecciones() {
        return intervaloInspecciones;
    }

    public void setIntervaloInspecciones(int intervaloInspecciones) {
        this.intervaloInspecciones = intervaloInspecciones;
    }

    public int getIntervaloNegociaciones() {
        return intervaloNegociaciones;
    }

    public void setIntervaloNegociaciones(int intervaloNegociaciones) {
        this.intervaloNegociaciones = intervaloNegociaciones;
    }
    
}
