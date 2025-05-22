/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */

package pojo;

import java.io.Serializable;

/**
 *
 * @author vanessa
 */
public class TableBeanBinding_DetalleMedidorRegionZona implements Serializable{

    public TableBeanBinding_DetalleMedidorRegionZona(){
        
    }
    public TableBeanBinding_DetalleMedidorRegionZona(String medidor, String modelo, String marca, String serie, String lote, String fechafab, String diametro, String lugarfab, String tipoTransmision, String tipoEsfera, String sentidoFlujo, String tipoLectura, String perCarga, String tipo, String subTipo, String clase, String capacidad, String procedencia, String estado) {
        this.medidor = medidor;
        this.modelo = modelo;
        this.marca = marca;
        this.serie = serie;
        this.lote = lote;
        this.fechafab = fechafab;
        this.diametro = diametro;
        this.lugarfab = lugarfab;
        this.tipoTransmision = tipoTransmision;
        this.tipoEsfera = tipoEsfera;
        this.sentidoFlujo = sentidoFlujo;
        this.tipoLectura = tipoLectura;
        this.perCarga = perCarga;
        this.tipo = tipo;
        this.subTipo = subTipo;
        this.clase = clase;
        this.capacidad = capacidad;
        this.procedencia = procedencia;
        this.estado = estado;
    }

    public String getCapacidad() {
        return capacidad;
    }

    public void setCapacidad(String capacidad) {
        this.capacidad = capacidad;
    }

    public String getClase() {
        return clase;
    }

    public void setClase(String clase) {
        this.clase = clase;
    }

    public String getDiametro() {
        return diametro;
    }

    public void setDiametro(String diametro) {
        this.diametro = diametro;
    }

    public String getEstado() {
        return estado;
    }

    public void setEstado(String estado) {
        this.estado = estado;
    }

    public String getFechafab() {
        return fechafab;
    }

    public void setFechafab(String fechafab) {
        this.fechafab = fechafab;
    }

    public String getLote() {
        return lote;
    }

    public void setLote(String lote) {
        this.lote = lote;
    }

    public String getLugarfab() {
        return lugarfab;
    }

    public void setLugarfab(String lugarfab) {
        this.lugarfab = lugarfab;
    }

    public String getMarca() {
        return marca;
    }

    public void setMarca(String marca) {
        this.marca = marca;
    }

    public String getMedidor() {
        return medidor;
    }

    public void setMedidor(String medidor) {
        this.medidor = medidor;
    }

    public String getModelo() {
        return modelo;
    }

    public void setModelo(String modelo) {
        this.modelo = modelo;
    }

    public String getPerCarga() {
        return perCarga;
    }

    public void setPerCarga(String perCarga) {
        this.perCarga = perCarga;
    }

    public String getProcedencia() {
        return procedencia;
    }

    public void setProcedencia(String procedencia) {
        this.procedencia = procedencia;
    }

    public String getSentidoFlujo() {
        return sentidoFlujo;
    }

    public void setSentidoFlujo(String sentidoFlujo) {
        this.sentidoFlujo = sentidoFlujo;
    }

    public String getSerie() {
        return serie;
    }

    public void setSerie(String serie) {
        this.serie = serie;
    }

    public String getSubTipo() {
        return subTipo;
    }

    public void setSubTipo(String subTipo) {
        this.subTipo = subTipo;
    }

    public String getTipo() {
        return tipo;
    }

    public void setTipo(String tipo) {
        this.tipo = tipo;
    }

    public String getTipoEsfera() {
        return tipoEsfera;
    }

    public void setTipoEsfera(String tipoEsfera) {
        this.tipoEsfera = tipoEsfera;
    }

    public String getTipoLectura() {
        return tipoLectura;
    }

    public void setTipoLectura(String tipoLectura) {
        this.tipoLectura = tipoLectura;
    }

    public String getTipoTransmision() {
        return tipoTransmision;
    }

    public void setTipoTransmision(String tipoTransmision) {
        this.tipoTransmision = tipoTransmision;
    }
    
    private String medidor;
    private String modelo;
    private String marca;
    private String serie;
    private String lote;
    private String fechafab;
    private String diametro;
    private String lugarfab;
    private String tipoTransmision;
    private String tipoEsfera;
    private String sentidoFlujo;
    private String tipoLectura;
    private String perCarga;
    private String tipo;
    private String subTipo;
    private String clase;
    private String capacidad;
    private String procedencia;
    private String estado;
 
}
