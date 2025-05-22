/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package pojo;

import java.math.BigInteger;

/**
 *
 * @author EYLER CRUZ
 */
public class DataSuministrosZonaCmr {
    
    private BigInteger suministro;
    private String titular;
    private String ubicacion_predio;
    private String categoria;
    private String zona_cmr;

    public DataSuministrosZonaCmr() {
    }  

    public BigInteger getSuministro() {
        return suministro;
    }

    public void setSuministro(BigInteger suministro) {
        this.suministro = suministro;
    }

    public String getTitular() {
        return titular;
    }

    public void setTitular(String titular) {
        this.titular = titular;
    }

    public String getUbicacion_predio() {
        return ubicacion_predio;
    }

    public void setUbicacion_predio(String ubicacion_predio) {
        this.ubicacion_predio = ubicacion_predio;
    }

    public String getCategoria() {
        return categoria;
    }

    public void setCategoria(String categoria) {
        this.categoria = categoria;
    }

    public String getZona_cmr() {
        return zona_cmr;
    }

    public void setZona_cmr(String zona_cmr) {
        this.zona_cmr = zona_cmr;
    }
    
}
