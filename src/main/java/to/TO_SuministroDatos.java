/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package to;

import java.io.Serializable;
import java.math.BigDecimal;

/**
 *
 * @author Roberto Carlos
 */
public class TO_SuministroDatos implements  Serializable{
    private Long numInscripcion;
    private Integer idProvincia;
    private String desProvincia;
    private Integer idDistrito;    
    private String desDistrito;
    private String codigoCatastral;
    private String nombreCliente;
    private String direccionPredio;
    private String desCategoria;
    private Integer valorUltimaLectura;
    private String fechaUltimaLectura;
    private String desSituacionConaguaT;
    private Integer numMesesDeuda;
    private BigDecimal montoDeuda;
    private BigDecimal saldoCtaCte; 

    public TO_SuministroDatos() {
    }

    public Long getNumInscripcion() {
        return numInscripcion;
    }

    public void setNumInscripcion(Long numInscripcion) {
        this.numInscripcion = numInscripcion;
    }

    public Integer getIdProvincia() {
        return idProvincia;
    }

    public void setIdProvincia(Integer idProvincia) {
        this.idProvincia = idProvincia;
    }

    public String getDesProvincia() {
        return desProvincia;
    }

    public void setDesProvincia(String desProvincia) {
        this.desProvincia = desProvincia;
    }

    public String getDesDistrito() {
        return desDistrito;
    }

    public void setDesDistrito(String desDistrito) {
        this.desDistrito = desDistrito;
    }
    
    public Integer getIdDistrito() {
        return idDistrito;
    }

    public void setIdDistrito(Integer idDistrito) {
        this.idDistrito = idDistrito;
    }
    
    public String getCodigoCatastral() {
        return codigoCatastral;
    }

    public void setCodigoCatastral(String codigoCatastral) {
        this.codigoCatastral = codigoCatastral;
    }

    public String getNombreCliente() {
        return nombreCliente;
    }

    public void setNombreCliente(String nombreCliente) {
        this.nombreCliente = nombreCliente;
    }

    public String getDireccionPredio() {
        return direccionPredio;
    }

    public void setDireccionPredio(String direccionPredio) {
        this.direccionPredio = direccionPredio;
    }        

    public String getDesCategoria() {
        return desCategoria;
    }

    public void setDesCategoria(String desCategoria) {
        this.desCategoria = desCategoria;
    }

    public Integer getValorUltimaLectura() {
        return valorUltimaLectura;
    }

    public void setValorUltimaLectura(Integer valorUltimaLectura) {
        this.valorUltimaLectura = valorUltimaLectura;
    }

    public String getFechaUltimaLectura() {
        return fechaUltimaLectura;
    }

    public void setFechaUltimaLectura(String fechaUltimaLectura) {
        this.fechaUltimaLectura = fechaUltimaLectura;
    }

    public String getDesSituacionConaguaT() {
        return desSituacionConaguaT;
    }

    public void setDesSituacionConaguaT(String desSituacionConaguaT) {
        this.desSituacionConaguaT = desSituacionConaguaT;
    }

    public Integer getNumMesesDeuda() {
        return numMesesDeuda;
    }

    public void setNumMesesDeuda(Integer numMesesDeuda) {
        this.numMesesDeuda = numMesesDeuda;
    }

    public BigDecimal getMontoDeuda() {
        return montoDeuda;
    }

    public void setMontoDeuda(BigDecimal montoDeuda) {
        this.montoDeuda = montoDeuda;
    }

    public BigDecimal getSaldoCtaCte() {
        return saldoCtaCte;
    }

    public void setSaldoCtaCte(BigDecimal saldoCtaCte) {
        this.saldoCtaCte = saldoCtaCte;
    }
    
}
