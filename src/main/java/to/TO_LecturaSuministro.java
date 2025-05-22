/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package to;

import java.io.Serializable;
import java.util.Date;
import java.util.List;

/**
 *
 * @author jacostap
 */
public class TO_LecturaSuministro implements Serializable{
    private Long numHistoricoLectura;
    private Long numInscripcion;
    private int lecturaDiametroMayor;
    private int lecturaDiametroMenor;
    private Date fechaLectura;
    private Integer idImpedimento;
    private Integer idObservacion;
    private String latitud;
    private String longitud;
    private String dniUsuario;
    private String idTipoCritica;
    private Integer lecturaCriticada;
    private List<String> listaUrls;
    private int nuevaLectura;
    private Date fechaNuevaLectura;
    
    public TO_LecturaSuministro(){
        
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

    public int getLecturaDiametroMayor() {
        return lecturaDiametroMayor;
    }

    public void setLecturaDiametroMayor(int lecturaDiametroMayor) {
        this.lecturaDiametroMayor = lecturaDiametroMayor;
    }

    public int getLecturaDiametroMenor() {
        return lecturaDiametroMenor;
    }

    public void setLecturaDiametroMenor(int lecturaDiametroMenor) {
        this.lecturaDiametroMenor = lecturaDiametroMenor;
    }

    public Date getFechaLectura() {
        return fechaLectura;
    }

    public void setFechaLectura(Date fechaLectura) {
        this.fechaLectura = fechaLectura;
    }

    public Integer getIdImpedimento() {
        return idImpedimento;
    }

    public void setIdImpedimento(Integer idImpedimento) {
        this.idImpedimento = idImpedimento;
    }

    public Integer getIdObservacion() {
        return idObservacion;
    }

    public void setIdObservacion(Integer idObservacion) {
        this.idObservacion = idObservacion;
    }

    public String getLatitud() {
        return latitud;
    }

    public void setLatitud(String latitud) {
        this.latitud = latitud;
    }

    public String getLongitud() {
        return longitud;
    }

    public void setLongitud(String longitud) {
        this.longitud = longitud;
    }

    public String getDniUsuario() {
        return dniUsuario;
    }

    public void setDniUsuario(String dniUsuario) {
        this.dniUsuario = dniUsuario;
    }

    public String getIdTipoCritica() {
        return idTipoCritica;
    }

    public void setIdTipoCritica(String idTipoCritica) {
        this.idTipoCritica = idTipoCritica;
    }

    public Integer getLecturaCriticada() {
        return lecturaCriticada;
    }

    public void setLecturaCriticada(Integer lecturaCriticada) {
        this.lecturaCriticada = lecturaCriticada;
    }

    public List<String> getListaUrls() {
        return listaUrls;
    }

    public void setListaUrls(List<String> listaUrls) {
        this.listaUrls = listaUrls;
    }

    public int getNuevaLectura() {
        return nuevaLectura;
    }

    public void setNuevaLectura(int nuevaLectura) {
        this.nuevaLectura = nuevaLectura;
    }

    public Date getFechaNuevaLectura() {
        return fechaNuevaLectura;
    }

    public void setFechaNuevaLectura(Date fechaNuevaLectura) {
        this.fechaNuevaLectura = fechaNuevaLectura;
    }
    
}
