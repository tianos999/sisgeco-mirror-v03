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
public class TableBeanBinding_PeriodosProcesados implements Serializable{

    public TableBeanBinding_PeriodosProcesados() {
    }

    public TableBeanBinding_PeriodosProcesados(Integer id_provincia, String descripcion_provincia, Integer id_distrito, String descripcion_distrito, String id_periodo, String mes, String anio, String categoria, Integer num) {
        this.id_provincia = id_provincia;
        this.descripcion_provincia = descripcion_provincia;
        this.id_distrito = id_distrito;
        this.descripcion_distrito = descripcion_distrito;
        this.id_periodo = id_periodo;
        this.mes = mes;
        this.anio = anio;
        this.categoria = categoria;
        this.num = num;
    }

    public String getAnio() {
        return anio;
    }

    public void setAnio(String anio) {
        this.anio = anio;
    }

    public String getCategoria() {
        return categoria;
    }

    public void setCategoria(String categoria) {
        this.categoria = categoria;
    }

    public String getDescripcion_distrito() {
        return descripcion_distrito;
    }

    public void setDescripcion_distrito(String descripcion_distrito) {
        this.descripcion_distrito = descripcion_distrito;
    }

    public String getDescripcion_provincia() {
        return descripcion_provincia;
    }

    public void setDescripcion_provincia(String descripcion_provincia) {
        this.descripcion_provincia = descripcion_provincia;
    }

    public Integer getId_distrito() {
        return id_distrito;
    }

    public void setId_distrito(Integer id_distrito) {
        this.id_distrito = id_distrito;
    }

    public String getId_periodo() {
        return id_periodo;
    }

    public void setId_periodo(String id_periodo) {
        this.id_periodo = id_periodo;
    }

    public Integer getId_provincia() {
        return id_provincia;
    }

    public void setId_provincia(Integer id_provincia) {
        this.id_provincia = id_provincia;
    }

    public String getMes() {
        return mes;
    }

    public void setMes(String mes) {
        this.mes = mes;
    }

    public Integer getNum() {
        return num;
    }

    public void setNum(Integer num) {
        this.num = num;
    }
    
    private Integer id_provincia;
    private String descripcion_provincia;
    private Integer id_distrito ;
    private String descripcion_distrito;
    private String id_periodo;
    private String mes;
    private String anio;
    private String categoria;
    private Integer num;
}
