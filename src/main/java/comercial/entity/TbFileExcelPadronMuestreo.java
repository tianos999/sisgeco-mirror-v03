/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package comercial.entity;

import java.io.Serializable;
import jakarta.persistence.Basic;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.NamedQueries;
import jakarta.persistence.NamedQuery;
import jakarta.persistence.SequenceGenerator;
import jakarta.persistence.Table;
import javax.xml.bind.annotation.XmlRootElement;

/**
 *
 * @author jacostap
 */
@Entity
@Table(name = "tb_file_excel_padron_muestreo")
@XmlRootElement
@NamedQueries({
    @NamedQuery(name = "TbFileExcelPadronMuestreo.findAll", query = "SELECT t FROM TbFileExcelPadronMuestreo t"),
    @NamedQuery(name = "TbFileExcelPadronMuestreo.findByIdArchivo", query = "SELECT t FROM TbFileExcelPadronMuestreo t WHERE t.idArchivo = :idArchivo"),
    @NamedQuery(name = "TbFileExcelPadronMuestreo.findByFlagProcesado", query = "SELECT t FROM TbFileExcelPadronMuestreo t WHERE t.flagProcesado = :flagProcesado")})
public class TbFileExcelPadronMuestreo implements Serializable {
    private static final long serialVersionUID = 1L;
    @Id
    @Basic(optional = false)
    @Column(name = "id_archivo")
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "myGeneradorTbFileExcelPadronMuestreo")
    @SequenceGenerator(name = "myGeneradorTbFileExcelPadronMuestreo", sequenceName = "tb_file_excel_padron_muestreo_id_archivo_seq", allocationSize = 1)
    private Long idArchivo;
    @Basic(optional = false)
    @Column(name = "flag_procesado")
    private boolean flagProcesado;

    public TbFileExcelPadronMuestreo() {
    }

    public TbFileExcelPadronMuestreo(Long idArchivo) {
        this.idArchivo = idArchivo;
    }

    public TbFileExcelPadronMuestreo(Long idArchivo, boolean flagProcesado) {
        this.idArchivo = idArchivo;
        this.flagProcesado = flagProcesado;
    }

    public Long getIdArchivo() {
        return idArchivo;
    }

    public void setIdArchivo(Long idArchivo) {
        this.idArchivo = idArchivo;
    }

    public boolean getFlagProcesado() {
        return flagProcesado;
    }

    public void setFlagProcesado(boolean flagProcesado) {
        this.flagProcesado = flagProcesado;
    }

    @Override
    public int hashCode() {
        int hash = 0;
        hash += (idArchivo != null ? idArchivo.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof TbFileExcelPadronMuestreo)) {
            return false;
        }
        TbFileExcelPadronMuestreo other = (TbFileExcelPadronMuestreo) object;
        if ((this.idArchivo == null && other.idArchivo != null) || (this.idArchivo != null && !this.idArchivo.equals(other.idArchivo))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "entidades.TbFileExcelPadronMuestreo[ idArchivo=" + idArchivo + " ]";
    }
    
}
