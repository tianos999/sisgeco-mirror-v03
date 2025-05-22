/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package to;

import java.io.Serializable;

/**
 *
 * @author jacosta
 */
public class TableBeanBindingFileExcelCriticas implements Serializable{
                    
    private Long numHisto;
    private Integer ruta;
    private Integer sector;
    private Long numInscripcion;
    private String codCatastral;
    private String codMedidor;
    private String nombre;
    private String direccion;
    private String codCritica;
    private String codObservacion;
    private String lecturaCritica;
    private String lecturaNeo;
    private String fechaLectura;
    
    public TableBeanBindingFileExcelCriticas() {
    }

    public String getCodCatastral() {
        return codCatastral;
    }

    public void setCodCatastral(String codCatastral) {
        this.codCatastral = codCatastral;
    }

    public String getCodCritica() {
        return codCritica;
    }

    public void setCodCritica(String codCritica) {
        this.codCritica = codCritica;
    }

    public String getCodMedidor() {
        return codMedidor;
    }

    public void setCodMedidor(String codMedidor) {
        this.codMedidor = codMedidor;
    }

    public String getCodObservacion() {
        return codObservacion;
    }

    public void setCodObservacion(String codObservacion) {
        this.codObservacion = codObservacion;
    }

    public String getDireccion() {
        return direccion;
    }

    public void setDireccion(String direccion) {
        this.direccion = direccion;
    }

    public String getLecturaCritica() {
        return lecturaCritica;
    }

    public void setLecturaCritica(String lecturaCritica) {
        this.lecturaCritica = lecturaCritica;
    }

    public String getLecturaNeo() {
        return lecturaNeo;
    }

    public void setLecturaNeo(String lecturaNeo) {
        this.lecturaNeo = lecturaNeo;
    }

    public Long getNumInscripcion() {
        return numInscripcion;
    }

    public void setNumInscripcion(Long numInscripcion) {
        this.numInscripcion = numInscripcion;
    }

    public Integer getRuta() {
        return ruta;
    }

    public void setRuta(Integer ruta) {
        this.ruta = ruta;
    }

    public Integer getSector() {
        return sector;
    }

    public void setSector(Integer sector) {
        this.sector = sector;
    }

    public Long getNumHisto() {
        return numHisto;
    }

    public void setNumHisto(Long numHisto) {
        this.numHisto = numHisto;
    }

    public String getFechaLectura() {
        return fechaLectura;
    }

    public void setFechaLectura(String fechaLectura) {
        this.fechaLectura = fechaLectura;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }
    
    @Override
    public int hashCode() {
        int hash = 0;
        hash += (numInscripcion != null ? numInscripcion.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof TableBeanBindingFileExcelCriticas)) {
            return false;
        }
        TableBeanBindingFileExcelCriticas other = (TableBeanBindingFileExcelCriticas) object;
        if ((this.numInscripcion == null && other.numInscripcion != null) || (this.numInscripcion != null && !this.numInscripcion.equals(other.numInscripcion))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "TableBeanBindingFileExcelCriticas{" + "numHisto=" + numHisto + ", numInscripcion=" + numInscripcion + ", lecturaCritica=" + lecturaCritica + '}';
    }
}
