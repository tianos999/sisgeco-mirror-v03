/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package pojo;

import java.io.Serializable;

/**
 *
 * @author luico
 */
public class DesagueIndustrial implements Serializable {

    Long id_corr_desague_industrial;
    String abreviatura;
    String descripcion;
    Double vma;
    Double asignacion_porcentual;

    public DesagueIndustrial(Long id_corr_desague_industrial, String abreviatura, String descripcion, Double vma, Double asignacion_porcentual) {
        this.id_corr_desague_industrial = id_corr_desague_industrial;
        this.abreviatura = abreviatura;
        this.descripcion = descripcion;
        this.vma = vma;
        this.asignacion_porcentual = asignacion_porcentual;
    }

    public DesagueIndustrial() {
    }

    public String getAbreviatura() {
        return abreviatura;
    }

    public void setAbreviatura(String abreviatura) {
        this.abreviatura = abreviatura;
    }

    public Double getAsignacion_porcentual() {
        return asignacion_porcentual;
    }

    public void setAsignacion_porcentual(Double asignacion_porcentual) {
        this.asignacion_porcentual = asignacion_porcentual;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }

    public Long getId_corr_desague_industrial() {
        return id_corr_desague_industrial;
    }

    public void setId_corr_desague_industrial(Long id_corr_desague_industrial) {
        this.id_corr_desague_industrial = id_corr_desague_industrial;
    }

    public Double getVma() {
        return vma;
    }

    public void setVma(Double vma) {
        this.vma = vma;
    }
}
