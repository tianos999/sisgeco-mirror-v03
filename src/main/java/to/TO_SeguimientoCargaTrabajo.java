/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package to;

import java.io.Serializable;

/**
 *
 * @author Matrix
 */
public class TO_SeguimientoCargaTrabajo implements Serializable{
    
    private Integer idProvincia;
    private String descProvincia;
    private Integer idDistrito;
    private String descDistrito;
    private Integer idCiclo;
    private Integer reportadasEjecutadas;
    private Integer reportadasNoEjecutadas;
    private Integer totalReportadas;
    private Integer totalNoReportadas;
    private Integer totalEnviadas;
    private Integer totalNoEnviadas;
    private Integer totalAnuladas;
    private Integer totalAcciones;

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

    public Integer getIdCiclo() {
        return idCiclo;
    }

    public void setIdCiclo(Integer idCiclo) {
        this.idCiclo = idCiclo;
    }

    public Integer getReportadasEjecutadas() {
        return reportadasEjecutadas;
    }

    public void setReportadasEjecutadas(Integer reportadasEjecutadas) {
        this.reportadasEjecutadas = reportadasEjecutadas;
    }

    public Integer getReportadasNoEjecutadas() {
        return reportadasNoEjecutadas;
    }

    public void setReportadasNoEjecutadas(Integer reportadasNoEjecutadas) {
        this.reportadasNoEjecutadas = reportadasNoEjecutadas;
    }

    public Integer getTotalReportadas() {
        return totalReportadas;
    }

    public void setTotalReportadas(Integer totalReportadas) {
        this.totalReportadas = totalReportadas;
    }

    public Integer getTotalNoReportadas() {
        return totalNoReportadas;
    }

    public void setTotalNoReportadas(Integer totalNoReportadas) {
        this.totalNoReportadas = totalNoReportadas;
    }

    public Integer getTotalEnviadas() {
        return totalEnviadas;
    }

    public void setTotalEnviadas(Integer totalEnviadas) {
        this.totalEnviadas = totalEnviadas;
    }

    public Integer getTotalNoEnviadas() {
        return totalNoEnviadas;
    }

    public void setTotalNoEnviadas(Integer totalNoEnviadas) {
        this.totalNoEnviadas = totalNoEnviadas;
    }

    public Integer getTotalAnuladas() {
        return totalAnuladas;
    }

    public void setTotalAnuladas(Integer totalAnuladas) {
        this.totalAnuladas = totalAnuladas;
    }

    public Integer getTotalAcciones() {
        return totalAcciones;
    }

    public void setTotalAcciones(Integer totalAcciones) {
        this.totalAcciones = totalAcciones;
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
    
}
