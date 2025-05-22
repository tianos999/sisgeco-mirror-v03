/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package to;

import java.io.Serializable;

/**
 *
 * @author cmop
 */
public class TO_MovimientoMedidor implements Serializable {

    private Integer numMovimiento;
    private String fecha;
    private String idTipoMovimientoT;
    private String idMotivoT;
    private String proyecto;
    private String docReferencia;

    public TO_MovimientoMedidor() {
    }

    public Integer getNumMovimiento() {
        return numMovimiento;
    }

    public void setNumMovimiento(Integer numMovimiento) {
        this.numMovimiento = numMovimiento;
    }

    public String getFecha() {
        return fecha;
    }

    public void setFecha(String fecha) {
        this.fecha = fecha;
    }

    public String getIdTipoMovimientoT() {
        return idTipoMovimientoT;
    }

    public void setIdTipoMovimientoT(String idTipoMovimientoT) {
        this.idTipoMovimientoT = idTipoMovimientoT;
    }

    public String getIdMotivoT() {
        return idMotivoT;
    }

    public void setIdMotivoT(String idMotivoT) {
        this.idMotivoT = idMotivoT;
    }

    public String getProyecto() {
        return proyecto;
    }

    public void setProyecto(String proyecto) {
        this.proyecto = proyecto;
    }

    public String getDocReferencia() {
        return docReferencia;
    }

    public void setDocReferencia(String docReferencia) {
        this.docReferencia = docReferencia;
    }
}
