/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package comercial.entity;

import java.io.Serializable;
import jakarta.persistence.Basic;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.NamedQueries;
import jakarta.persistence.NamedQuery;
import jakarta.persistence.Table;
import javax.xml.bind.annotation.XmlRootElement;

/**
 *
 * @author pablojesus
 */
@Entity
@Table(name = "tb_medicion_codigos")
@XmlRootElement
@NamedQueries({
    @NamedQuery(name = "TbMedicionCodigos.findAll", query = "SELECT t FROM TbMedicionCodigos t order by t.id"),
    @NamedQuery(name = "TbMedicionCodigos.findById", query = "SELECT t FROM TbMedicionCodigos t WHERE t.id = :id"),
    @NamedQuery(name = "TbMedicionCodigos.findByDescripcion", query = "SELECT t FROM TbMedicionCodigos t WHERE t.descripcion = :descripcion"),
    @NamedQuery(name = "TbMedicionCodigos.findByNormal", query = "SELECT t FROM TbMedicionCodigos t WHERE t.normal = :normal"),
    @NamedQuery(name = "TbMedicionCodigos.findByImpedimento", query = "SELECT t FROM TbMedicionCodigos t WHERE t.impedimento = :impedimento"),
    @NamedQuery(name = "TbMedicionCodigos.findByObservacion", query = "SELECT t FROM TbMedicionCodigos t WHERE t.observacion = :observacion"),
    @NamedQuery(name = "TbMedicionCodigos.findByCodigoCas", query = "SELECT t FROM TbMedicionCodigos t WHERE t.codigoCas = :codigoCas"),
    @NamedQuery(name = "TbMedicionCodigos.findByFlagHabilitado", query = "SELECT t FROM TbMedicionCodigos t WHERE t.flagHabilitado = :flagHabilitado")})
public class TbMedicionCodigos implements Serializable {
    private static final long serialVersionUID = 1L;
    @Id
    @Basic(optional = false)
    @Column(name = "id")
    private Integer id;
    @Basic(optional = false)
    @Column(name = "descripcion")
    private String descripcion;
    @Basic(optional = false)
    @Column(name = "normal")
    private boolean normal;
    @Basic(optional = false)
    @Column(name = "impedimento")
    private boolean impedimento;
    @Basic(optional = false)
    @Column(name = "observacion")
    private boolean observacion;
    @Column(name = "codigo_cas")
    private String codigoCas;
    @Basic(optional = false)
    @Column(name = "flag_habilitado")
    private boolean flagHabilitado;
    public TbMedicionCodigos() {
    }

    public TbMedicionCodigos(Integer id) {
        this.id = id;
    }

    public TbMedicionCodigos(Integer id, String descripcion, boolean normal, boolean impedimento, boolean observacion, boolean flagHabilitado) {
        this.id = id;
        this.descripcion = descripcion;
        this.normal = normal;
        this.impedimento = impedimento;
        this.observacion = observacion;
        this.flagHabilitado = flagHabilitado;
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }

    public boolean getNormal() {
        return normal;
    }

    public void setNormal(boolean normal) {
        this.normal = normal;
    }

    public boolean getImpedimento() {
        return impedimento;
    }

    public void setImpedimento(boolean impedimento) {
        this.impedimento = impedimento;
    }

    public boolean getObservacion() {
        return observacion;
    }

    public void setObservacion(boolean observacion) {
        this.observacion = observacion;
    }
    public String getCodigoCas() {
        return codigoCas;
    }

    public void setCodigoCas(String codigoCas) {
        this.codigoCas = codigoCas;
    }
    
    public boolean getFlagHabilitado() {
        return flagHabilitado;
    }

    public void setFlagHabilitado(boolean flagHabilitado) {
        this.flagHabilitado = flagHabilitado;
    }
    
    @Override
    public int hashCode() {
        int hash = 0;
        hash += (id != null ? id.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof TbMedicionCodigos)) {
            return false;
        }
        TbMedicionCodigos other = (TbMedicionCodigos) object;
        if ((this.id == null && other.id != null) || (this.id != null && !this.id.equals(other.id))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "comercial.entity.TbMedicionCodigos[ id=" + id + " ]";
    }
    
}
