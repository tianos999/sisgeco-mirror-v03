/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package pojo;

import java.io.Serializable;

/**
 *
 * @author root
 */

public class BeanGestionMedidores implements Serializable {
    
    private int idProvincia;
    private String descProvincia;
    private int idDistrito;
    private String descDistrito;
    private int idSector;
    private String descSector;
    private int idCategoria;
    private String descCategoria;
    private Integer actMedOpHasta5anios;
    private Integer actMedOpMas5anios;
    private Integer actMedAvHasta1anio;
    private Integer actMedAvMas1anio;
    private Integer actSinMedidor;
    private Integer cortMedOpHasta5anios;
    private Integer cortMedOpMas5anios;
    private Integer cortMedAvHasta1anio;
    private Integer cortMedAvMas1anio;
    private Integer cortSinMedidor;

    public BeanGestionMedidores() {
    }    

    public BeanGestionMedidores(BeanGestionMedidores bean) {
        this.idProvincia = bean.getIdProvincia();
        this.descProvincia = bean.getDescProvincia();
        this.idDistrito = bean.getIdDistrito();
        this.descDistrito = bean.getDescDistrito();
        this.idSector = bean.getIdSector();
        this.descSector = bean.getDescSector();
        this.idCategoria = -1;
        this.descCategoria = "<b>TOTAL</b>";
        this.actMedOpHasta5anios = 0;
        this.actMedOpMas5anios = 0;
        this.actMedAvHasta1anio = 0;
        this.actMedAvMas1anio = 0;
        this.actSinMedidor = 0;
        this.cortMedOpHasta5anios = 0;
        this.cortMedOpMas5anios = 0;
        this.cortMedAvHasta1anio = 0;
        this.cortMedAvMas1anio = 0;
        this.cortSinMedidor = 0;
    }

    public int getIdProvincia() {
        return idProvincia;
    }

    public void setIdProvincia(int idProvincia) {
        this.idProvincia = idProvincia;
    }

    public int getIdDistrito() {
        return idDistrito;
    }

    public void setIdDistrito(int idDistrito) {
        this.idDistrito = idDistrito;
    }

    public int getIdSector() {
        return idSector;
    }

    public void setIdSector(int idSector) {
        this.idSector = idSector;
    }

    public int getIdCategoria() {
        return idCategoria;
    }

    public void setIdCategoria(int idCategoria) {
        this.idCategoria = idCategoria;
    }

    public String getDescCategoria() {
        return descCategoria;
    }

    public void setDescCategoria(String descCategoria) {
        this.descCategoria = descCategoria;
    }

    public Integer getActMedOpHasta5anios() {
        return actMedOpHasta5anios;
    }

    public void setActMedOpHasta5anios(Integer actMedOpHasta5anios) {
        this.actMedOpHasta5anios = actMedOpHasta5anios;
    }

    public Integer getActMedOpMas5anios() {
        return actMedOpMas5anios;
    }

    public void setActMedOpMas5anios(Integer actMedOpMas5anios) {
        this.actMedOpMas5anios = actMedOpMas5anios;
    }

    public Integer getActMedAvHasta1anio() {
        return actMedAvHasta1anio;
    }

    public void setActMedAvHasta1anio(Integer actMedAvHasta1anio) {
        this.actMedAvHasta1anio = actMedAvHasta1anio;
    }

    public Integer getActMedAvMas1anio() {
        return actMedAvMas1anio;
    }

    public void setActMedAvMas1anio(Integer actMedAvMas1anio) {
        this.actMedAvMas1anio = actMedAvMas1anio;
    }

    public Integer getActSinMedidor() {
        return actSinMedidor;
    }

    public void setActSinMedidor(Integer actSinMedidor) {
        this.actSinMedidor = actSinMedidor;
    }

    public Integer getCortMedOpHasta5anios() {
        return cortMedOpHasta5anios;
    }

    public void setCortMedOpHasta5anios(Integer cortMedOpHasta5anios) {
        this.cortMedOpHasta5anios = cortMedOpHasta5anios;
    }

    public Integer getCortMedOpMas5anios() {
        return cortMedOpMas5anios;
    }

    public void setCortMedOpMas5anios(Integer cortMedOpMas5anios) {
        this.cortMedOpMas5anios = cortMedOpMas5anios;
    }

    public Integer getCortMedAvHasta1anio() {
        return cortMedAvHasta1anio;
    }

    public void setCortMedAvHasta1anio(Integer cortMedAvHasta1anio) {
        this.cortMedAvHasta1anio = cortMedAvHasta1anio;
    }

    public Integer getCortMedAvMas1anio() {
        return cortMedAvMas1anio;
    }

    public void setCortMedAvMas1anio(Integer cortMedAvMas1anio) {
        this.cortMedAvMas1anio = cortMedAvMas1anio;
    }

    public Integer getCortSinMedidor() {
        return cortSinMedidor;
    }

    public void setCortSinMedidor(Integer cortSinMedidor) {
        this.cortSinMedidor = cortSinMedidor;
    }

    public String getDescProvincia() {
        return descProvincia;
    }

    public void setDescProvincia(String descProvincia) {
        this.descProvincia = descProvincia;
    }

    public String getDescDistrito() {
        return descDistrito;
    }

    public void setDescDistrito(String descDistrito) {
        this.descDistrito = descDistrito;
    }

    public String getDescSector() {
        return descSector;
    }

    public void setDescSector(String descSector) {
        this.descSector = descSector;
    }
 
}
