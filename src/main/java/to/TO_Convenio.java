/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package to;

import java.io.Serializable;

/**
 *
 * @author pablojesus
 */
public class TO_Convenio implements Serializable{

    private String fechaCelebracion;
    private String fechaTermino;
    private long idCorrConvenios;
    private String idEstadoConvenioT;
    private String estadoConvenioT;
    private String idTipoConvenioT;
    private String tipoConvenioT;
    private Integer cantMeses;
    private String fechaSuspension;

    public TO_Convenio() {
    }

    public String getEstadoConvenioT() {
        return estadoConvenioT;
    }

    public void setEstadoConvenioT(String estadoConvenioT) {
        this.estadoConvenioT = estadoConvenioT;
    }

    public String getFechaCelebracion() {
        return fechaCelebracion;
    }

    public void setFechaCelebracion(String fechaCelebracion) {
        this.fechaCelebracion = fechaCelebracion;
    }

    public String getFechaTermino() {
        return fechaTermino;
    }

    public void setFechaTermino(String fechaTermino) {
        this.fechaTermino = fechaTermino;
    }

    public long getIdCorrConvenios() {
        return idCorrConvenios;
    }

    public void setIdCorrConvenios(long idCorrConvenios) {
        this.idCorrConvenios = idCorrConvenios;
    }

    public String getIdEstadoConvenioT() {
        return idEstadoConvenioT;
    }

    public void setIdEstadoConvenioT(String idEstadoConvenioT) {
        this.idEstadoConvenioT = idEstadoConvenioT;
    }

    public String getIdTipoConvenioT() {
        return idTipoConvenioT;
    }

    public void setIdTipoConvenioT(String idTipoConvenioT) {
        this.idTipoConvenioT = idTipoConvenioT;
    }

    public String getTipoConvenioT() {
        return tipoConvenioT;
    }

    public void setTipoConvenioT(String tipoConvenioT) {
        this.tipoConvenioT = tipoConvenioT;
    }

    public Integer getCantMeses() {
        return cantMeses;
    }

    public void setCantMeses(Integer cantMeses) {
        this.cantMeses = cantMeses;
    }

    public String getFechaSuspension() {
        return fechaSuspension;
    }

    public void setFechaSuspension(String fechaSuspension) {
        this.fechaSuspension = fechaSuspension;
    }
    
}
