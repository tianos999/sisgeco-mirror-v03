/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */

package pojo;

import java.io.Serializable;

/**
 *
 * @author Cristina
 */
public class TableBeanBinding_HistoricoConsumoDiario implements Serializable{

public TableBeanBinding_HistoricoConsumoDiario(Integer id,String fechaConsumoDiario, Double lectura_inicial,Double lectura_final,Double consumoDiario,  String observaciones,String promedio) {
        this.id=id;
        this.fechaConsumoDiario = fechaConsumoDiario;
        this.lectura_inicial=lectura_inicial;
        this.lectura_final=lectura_final;
        this.consumoDiario=consumoDiario;
        this.observaciones=observaciones;
        this.promedio=promedio;

    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public Double getConsumoDiario() {
      
        return consumoDiario;
    }

    public void setConsumoDiario(Double consumoDiario) {
        this.consumoDiario = consumoDiario;
    }

    public String getFechaConsumoDiario() {
        return fechaConsumoDiario;
    }

    public void setFechaConsumoDiario(String fechaConsumoDiario) {
        this.fechaConsumoDiario = fechaConsumoDiario;
    }

    public Double getLectura_final() {
        return lectura_final;
    }

    public void setLectura_final(Double lectura_final) {
        this.lectura_final = lectura_final;
    }

    public Double getLectura_inicial() {
        return lectura_inicial;
    }

    public void setLectura_inicial(Double lectura_inicial) {
        this.lectura_inicial = lectura_inicial;
    }

    public String getObservaciones() {
        return observaciones;
    }

    public void setObservaciones(String observaciones) {
        this.observaciones = observaciones;
    }

    public String getPromedio() {
        return promedio;
    }

    public void setPromedio(String promedio) {
        this.promedio = promedio;
    }

    private String fechaConsumoDiario;
    private Double lectura_inicial;
    private Double lectura_final ;
    private Double consumoDiario;
    private String observaciones;
    private Integer id ;
    private String promedio;
}
