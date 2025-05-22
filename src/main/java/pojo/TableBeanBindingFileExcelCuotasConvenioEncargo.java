/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package pojo;

import java.io.Serializable;

/**
 *
 * @author jacosta
 */
public class TableBeanBindingFileExcelCuotasConvenioEncargo implements Serializable {

    public TableBeanBindingFileExcelCuotasConvenioEncargo(Long idProyecto, Long numInscripcion, Integer num_coutas, Double monto, Double comision, Integer mesInicio, Integer anioInicio) {
        this.idProyecto = idProyecto;
        this.numInscripcion = numInscripcion;
        this.num_coutas = num_coutas;
        this.monto = monto;
        this.comision = comision;
        this.mesInicio = mesInicio;
        this.anioInicio = anioInicio;
    }

    public Integer getAnioInicio() {
        return anioInicio;
    }

    public void setAnioInicio(Integer anioInicio) {
        this.anioInicio = anioInicio;
    }

    public Integer getMesInicio() {
        return mesInicio;
    }

    public void setMesInicio(Integer mesInicio) {
        this.mesInicio = mesInicio;
    }

    public TableBeanBindingFileExcelCuotasConvenioEncargo() {
    }

    public Double getComision() {
        return comision;
    }

    public void setComision(Double comision) {
        this.comision = comision;
    }

    public Double getMonto() {
        return monto;
    }

    public void setMonto(Double monto) {
        this.monto = monto;
    }

    public Long getNumInscripcion() {
        return numInscripcion;
    }

    public void setNumInscripcion(Long numInscripcion) {
        this.numInscripcion = numInscripcion;
    }

    public Integer getNum_coutas() {
        return num_coutas;
    }

    public void setNum_coutas(Integer num_coutas) {
        this.num_coutas = num_coutas;
    }

    public Long getIdProyecto() {
        return idProyecto;
    }

    public void setIdProyecto(Long idProyecto) {
        this.idProyecto = idProyecto;
    }

    @Override
    public boolean equals(Object obj) {
        if (obj == null) {
            return false;
        }
        if (getClass() != obj.getClass()) {
            return false;
        }
        final TableBeanBindingFileExcelCuotasConvenioEncargo other = (TableBeanBindingFileExcelCuotasConvenioEncargo) obj;
        if (this.numInscripcion != other.numInscripcion && (this.numInscripcion == null || !this.numInscripcion.equals(other.numInscripcion))) {
            return false;
        }
        return true;
    }

    @Override
    public int hashCode() {
        int hash = 7;
        hash = 97 * hash + (this.numInscripcion != null ? this.numInscripcion.hashCode() : 0);
        return hash;
    }

    @Override
    public String toString() {
        return "TableBeanBindingFileExcelCuotasConvenioEncargo{" + "numInscripcion=" + numInscripcion + ", num_coutas=" + num_coutas + ", monto=" + monto + ", comision=" + comision + ", mesInicion=" + mesInicio + ", anioInicio=" + anioInicio + '}';
    }
    private Long idProyecto;
    private Long numInscripcion;
    private Integer num_coutas;
    private Double monto;
    private Double comision;
    private Integer mesInicio;
    private Integer anioInicio;
}
