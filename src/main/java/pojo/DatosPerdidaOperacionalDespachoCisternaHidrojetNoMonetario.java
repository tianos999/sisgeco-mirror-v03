/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package pojo;

import java.util.Date;

/**
 *
 * @author EPS GRAU
 */
public class DatosPerdidaOperacionalDespachoCisternaHidrojetNoMonetario {

    private Integer idProvincia;
    private Integer idDistrito;
    private Integer periodo;
    private Date fecha;
    private Integer idTipoVehiculo;
    private String placaVehiculo;
    private double capacidadAlmacenamiento;
    private String surtidor;
    private String destino;
    private double lecturaInicial;
    private double lecturaFinal;
    private double volumenDespachado;
    private String observacion;

    public DatosPerdidaOperacionalDespachoCisternaHidrojetNoMonetario() {
    }

    public Integer getIdProvincia() {
        return idProvincia;
    }

    public void setIdProvincia(Integer idProvincia) {
        this.idProvincia = idProvincia;
    }

    public Integer getIdDistrito() {
        return idDistrito;
    }

    public void setIdDistrito(Integer idDistrito) {
        this.idDistrito = idDistrito;
    }

    public Integer getPeriodo() {
        return periodo;
    }

    public void setPeriodo(Integer periodo) {
        this.periodo = periodo;
    }

    public Date getFecha() {
        return fecha;
    }

    public void setFecha(Date fecha) {
        this.fecha = fecha;
    }

    public Integer getIdTipoVehiculo() {
        return idTipoVehiculo;
    }

    public void setIdTipoVehiculo(Integer idTipoVehiculo) {
        this.idTipoVehiculo = idTipoVehiculo;
    }

    public String getPlacaVehiculo() {
        return placaVehiculo;
    }

    public void setPlacaVehiculo(String placaVehiculo) {
        this.placaVehiculo = placaVehiculo;
    }

    public double getCapacidadAlmacenamiento() {
        return capacidadAlmacenamiento;
    }

    public void setCapacidadAlmacenamiento(double capacidadAlmacenamiento) {
        this.capacidadAlmacenamiento = capacidadAlmacenamiento;
    }

    public String getSurtidor() {
        return surtidor;
    }

    public void setSurtidor(String surtidor) {
        this.surtidor = surtidor;
    }

    public String getDestino() {
        return destino;
    }

    public void setDestino(String destino) {
        this.destino = destino;
    }

    public double getLecturaInicial() {
        return lecturaInicial;
    }

    public void setLecturaInicial(double lecturaInicial) {
        this.lecturaInicial = lecturaInicial;
    }

    public double getLecturaFinal() {
        return lecturaFinal;
    }

    public void setLecturaFinal(double lecturaFinal) {
        this.lecturaFinal = lecturaFinal;
    }

    public double getVolumenDespachado() {
        return volumenDespachado;
    }

    public void setVolumenDespachado(double volumenDespachado) {
        this.volumenDespachado = volumenDespachado;
    }

    public String getObservacion() {
        return observacion;
    }

    public void setObservacion(String observacion) {
        this.observacion = observacion;
    }

    

}
