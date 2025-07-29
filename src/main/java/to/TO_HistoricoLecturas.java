/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package to;

import java.io.Serializable;
import pojo.entity.me_TableBeanBinding_DataLecturaAnteriorParaCriticar;

/**
 *
 * @author pablojesus
 */
public class TO_HistoricoLecturas implements Serializable{

    private Long numHistoricoLectura;
    private Long numInscripcion;
    private String idMedidor;
    private int lectura;
    private boolean lecturaFlagCriticada;
    private boolean lecturaFlagFinal;
    private boolean flagAplicaGradualidad;
    private String lecturaLevantamientoCritica;
    private String fechaLectura;
    private String lecturaTipoCriticaT;
    private String tipoObservacion;
    private String periodo;
    private String nombreTitularSuministro;
    private int volumenPromedioSuministro;
    private me_TableBeanBinding_DataLecturaAnteriorParaCriticar meAnteriorParaCriticar;
    
    public TO_HistoricoLecturas() {
    }

    public TO_HistoricoLecturas(Long numHistoricoLectura, Long numInscripcion, String idMedidor, int lectura, boolean lecturaFlagCriticada, boolean lecturaFlagFinal, boolean flagAplicaGradualidad, String lecturaLevantamientoCritica, String fechaLectura, String lecturaTipoCriticaT, String tipoObservacion, String periodo) {
        this.numHistoricoLectura = numHistoricoLectura;
        this.numInscripcion = numInscripcion;
        this.idMedidor = idMedidor;
        this.lectura = lectura;
        this.lecturaFlagCriticada = lecturaFlagCriticada;
        this.lecturaFlagFinal = lecturaFlagFinal;
        this.flagAplicaGradualidad = flagAplicaGradualidad;
        this.lecturaLevantamientoCritica = lecturaLevantamientoCritica;
        this.fechaLectura = fechaLectura;
        this.lecturaTipoCriticaT = lecturaTipoCriticaT;
        this.tipoObservacion = tipoObservacion;
        this.periodo = periodo;
    }

    public String getFechaLectura() {
        return fechaLectura;
    }

    public void setFechaLectura(String fechaLectura) {
        this.fechaLectura = fechaLectura;
    }

    public boolean getFlagAplicaGradualidad() {
        return flagAplicaGradualidad;
    }

    public void setFlagAplicaGradualidad(boolean flagAplicaGradualidad) {
        this.flagAplicaGradualidad = flagAplicaGradualidad;
    }

    public String getIdMedidor() {
        return idMedidor;
    }

    public void setIdMedidor(String idMedidor) {
        this.idMedidor = idMedidor;
    }

    public int getLectura() {
        return lectura;
    }

    public void setLectura(int lectura) {
        this.lectura = lectura;
    }

    public boolean getLecturaFlagCriticada() {
        return lecturaFlagCriticada;
    }

    public void setLecturaFlagCriticada(boolean lecturaFlagCriticada) {
        this.lecturaFlagCriticada = lecturaFlagCriticada;
    }

    public boolean getLecturaFlagFinal() {
        return lecturaFlagFinal;
    }

    public void setLecturaFlagFinal(boolean lecturaFlagFinal) {
        this.lecturaFlagFinal = lecturaFlagFinal;
    }

    public String getLecturaLevantamientoCritica() {
        return lecturaLevantamientoCritica;
    }

    public void setLecturaLevantamientoCritica(String lecturaLevantamientoCritica) {
        this.lecturaLevantamientoCritica = lecturaLevantamientoCritica;
    }

    public String getLecturaTipoCriticaT() {
        return lecturaTipoCriticaT;
    }

    public void setLecturaTipoCriticaT(String lecturaTipoCriticaT) {
        this.lecturaTipoCriticaT = lecturaTipoCriticaT;
    }

    public Long getNumHistoricoLectura() {
        return numHistoricoLectura;
    }

    public void setNumHistoricoLectura(Long numHistoricoLectura) {
        this.numHistoricoLectura = numHistoricoLectura;
    }

    public Long getNumInscripcion() {
        return numInscripcion;
    }

    public void setNumInscripcion(Long numInscripcion) {
        this.numInscripcion = numInscripcion;
    }

    public String getPeriodo() {
        return periodo;
    }

    public void setPeriodo(String periodo) {
        this.periodo = periodo;
    }

    public String getTipoObservacion() {
        return tipoObservacion;
    }

    public void setTipoObservacion(String tipoObservacion) {
        this.tipoObservacion = tipoObservacion;
    }

    public me_TableBeanBinding_DataLecturaAnteriorParaCriticar getMeAnteriorParaCriticar() {
        return meAnteriorParaCriticar;
    }

    public void setMeAnteriorParaCriticar(me_TableBeanBinding_DataLecturaAnteriorParaCriticar meAnteriorParaCriticar) {
        this.meAnteriorParaCriticar = meAnteriorParaCriticar;
    }

    public String getNombreTitularSuministro() {
        return nombreTitularSuministro;
    }

    public void setNombreTitularSuministro(String nombreTitularSuministro) {
        this.nombreTitularSuministro = nombreTitularSuministro;
    }

    public int getVolumenPromedioSuministro() {
        return volumenPromedioSuministro;
    }

    public void setVolumenPromedioSuministro(int volumenPromedioSuministro) {
        this.volumenPromedioSuministro = volumenPromedioSuministro;
    }
    
}
