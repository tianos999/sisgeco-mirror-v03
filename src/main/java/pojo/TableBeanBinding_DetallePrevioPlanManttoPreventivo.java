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
public class TableBeanBinding_DetallePrevioPlanManttoPreventivo implements Serializable {

    public TableBeanBinding_DetallePrevioPlanManttoPreventivo(){
        
    }
    public TableBeanBinding_DetallePrevioPlanManttoPreventivo(String tipo_plan, String medidor, String marca, String diametro, String fechaFabricacion, String fechaContrastacion, String fechaInstalacion, String region, String zona, String sector, String categoria, String grupo, String urbanizacion, String calle) {
        this.tipo_plan = tipo_plan;
        this.medidor = medidor;
        this.marca = marca;
        this.diametro = diametro;
        this.fechaFabricacion = fechaFabricacion;
        this.fechaContrastacion = fechaContrastacion;
        this.fechaInstalacion = fechaInstalacion;
        this.region = region;
        this.zona = zona;
        this.sector = sector;
        this.categoria = categoria;
        this.grupo = grupo;
        this.urbanizacion = urbanizacion;
        this.calle = calle;
    }

    public String getCalle() {
        return calle;
    }

    public void setCalle(String calle) {
        this.calle = calle;
    }

    public String getCategoria() {
        return categoria;
    }

    public void setCategoria(String categoria) {
        this.categoria = categoria;
    }

    public String getDiametro() {
        return diametro;
    }

    public void setDiametro(String diametro) {
        this.diametro = diametro;
    }

    public String getFechaContrastacion() {
        return fechaContrastacion;
    }

    public void setFechaContrastacion(String fechaContrastacion) {
        this.fechaContrastacion = fechaContrastacion;
    }

    public String getFechaFabricacion() {
        return fechaFabricacion;
    }

    public void setFechaFabricacion(String fechaFabricacion) {
        this.fechaFabricacion = fechaFabricacion;
    }

    public String getFechaInstalacion() {
        return fechaInstalacion;
    }

    public void setFechaInstalacion(String fechaInstalacion) {
        this.fechaInstalacion = fechaInstalacion;
    }

    public String getGrupo() {
        return grupo;
    }

    public void setGrupo(String grupo) {
        this.grupo = grupo;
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

    public String getRegion() {
        return region;
    }

    public void setRegion(String region) {
        this.region = region;
    }

    public String getSector() {
        return sector;
    }

    public void setSector(String sector) {
        this.sector = sector;
    }

    public String getTipo_plan() {
        return tipo_plan;
    }

    public void setTipo_plan(String tipo_plan) {
        this.tipo_plan = tipo_plan;
    }

    public String getUrbanizacion() {
        return urbanizacion;
    }

    public void setUrbanizacion(String urbanizacion) {
        this.urbanizacion = urbanizacion;
    }

    public String getZona() {
        return zona;
    }

    public void setZona(String zona) {
        this.zona = zona;
    }

    private String tipo_plan;
    private String medidor;
    private String marca;
    private String diametro;
    private String fechaFabricacion;
    private String fechaContrastacion;
    private String fechaInstalacion;
    private String region;
    private String zona;
    private String sector;
    private String categoria;
    private String grupo;
    private String urbanizacion;
    private String calle;
}
