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
public class TableBeanBinding_DetallePrevioPlanManttoCorrectivo implements Serializable {

    public TableBeanBinding_DetallePrevioPlanManttoCorrectivo(){
        
    }
    public TableBeanBinding_DetallePrevioPlanManttoCorrectivo(String tipo_plan, String medidor, String numInscrip, String codRegion, String codZona, String nombre, String direccion, String region, String zona, String sector, String urbanizacion, String calle, String grupo, boolean reclamo, String estado, String tipoAnalisis) {
        this.tipo_plan = tipo_plan;
        this.medidor = medidor;
        this.numInscrip = numInscrip;
        this.codRegion = codRegion;
        this.codZona = codZona;
        this.nombre = nombre;
        this.direccion = direccion;
        this.region = region;
        this.zona = zona;
        this.sector = sector;
        this.urbanizacion = urbanizacion;
        this.calle = calle;
        this.grupo = grupo;
        this.reclamo = reclamo;
        this.estado = estado;
        this.tipoAnalisis = tipoAnalisis;
    }

    public String getCalle() {
        return calle;
    }

    public void setCalle(String calle) {
        this.calle = calle;
    }

    public String getCodRegion() {
        return codRegion;
    }

    public void setCodRegion(String codRegion) {
        this.codRegion = codRegion;
    }

    public String getCodZona() {
        return codZona;
    }

    public void setCodZona(String codZona) {
        this.codZona = codZona;
    }

    public String getDireccion() {
        return direccion;
    }

    public void setDireccion(String direccion) {
        this.direccion = direccion;
    }

    public String getEstado() {
        return estado;
    }

    public void setEstado(String estado) {
        this.estado = estado;
    }

    public String getGrupo() {
        return grupo;
    }

    public void setGrupo(String grupo) {
        this.grupo = grupo;
    }

    public String getMedidor() {
        return medidor;
    }

    public void setMedidor(String medidor) {
        this.medidor = medidor;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getNumInscrip() {
        return numInscrip;
    }

    public void setNumInscrip(String numInscrip) {
        this.numInscrip = numInscrip;
    }

    public boolean isReclamo() {
        return reclamo;
    }

    public void setReclamo(boolean reclamo) {
        this.reclamo = reclamo;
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

    public String getTipoAnalisis() {
        return tipoAnalisis;
    }

    public void setTipoAnalisis(String tipoAnalisis) {
        this.tipoAnalisis = tipoAnalisis;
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
    private String numInscrip;
    private String codRegion;
    private String codZona;
    private String nombre;
    private String direccion;
    private String region;
    private String zona;
    private String sector;
    private String urbanizacion;
    private String calle;
    private String grupo;
    private boolean reclamo;
    private String estado;
    private String tipoAnalisis;

}
