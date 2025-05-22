/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package pojo;

import java.io.Serializable;

/**
 *
 * @author pablojesus
 */
public class ConvenioEncargatura implements Serializable {

    private Long idCorrConvenioEncargatura;
    private String descripcion;
    private int numeroProyectoEps;
    private long idConcepto;
    private String descConcepto;

    public ConvenioEncargatura() {
    }

    public String getDescConcepto() {
        return descConcepto;
    }

    public void setDescConcepto(String descConcepto) {
        this.descConcepto = descConcepto;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }

    public long getIdConcepto() {
        return idConcepto;
    }

    public void setIdConcepto(long idConcepto) {
        this.idConcepto = idConcepto;
    }

    public Long getIdCorrConvenioEncargatura() {
        return idCorrConvenioEncargatura;
    }

    public void setIdCorrConvenioEncargatura(Long idCorrConvenioEncargatura) {
        this.idCorrConvenioEncargatura = idCorrConvenioEncargatura;
    }

    public int getNumeroProyectoEps() {
        return numeroProyectoEps;
    }

    public void setNumeroProyectoEps(int numeroProyectoEps) {
        this.numeroProyectoEps = numeroProyectoEps;
    }
}
