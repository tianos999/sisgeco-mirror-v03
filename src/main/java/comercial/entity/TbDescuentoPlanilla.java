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
import jakarta.persistence.JoinColumn;
import jakarta.persistence.NamedQueries;
import jakarta.persistence.NamedQuery;
import jakarta.persistence.OneToOne;
import jakarta.persistence.Table;
import javax.xml.bind.annotation.XmlRootElement;

/**
 *
 * @author jacosta
 */
@Entity
@Table(name = "tb_descuento_planilla")
@XmlRootElement
@NamedQueries({
    @NamedQuery(name = "TbDescuentoPlanilla.findAll", query = "SELECT t FROM TbDescuentoPlanilla t"),
    @NamedQuery(name = "TbDescuentoPlanilla.findByNumInscripcion", query = "SELECT t FROM TbDescuentoPlanilla t WHERE t.numInscripcion = :numInscripcion"),
    @NamedQuery(name = "TbDescuentoPlanilla.findByDniTrabajador", query = "SELECT t FROM TbDescuentoPlanilla t WHERE t.dniTrabajador = :dniTrabajador"),
    @NamedQuery(name = "TbDescuentoPlanilla.findByNombres", query = "SELECT t FROM TbDescuentoPlanilla t WHERE t.nombres = :nombres"),
    @NamedQuery(name = "TbDescuentoPlanilla.findByCodigoCatastral", query = "SELECT t FROM TbDescuentoPlanilla t WHERE t.codigoCatastral = :codigoCatastral")})
public class TbDescuentoPlanilla implements Serializable {
    private static final long serialVersionUID = 1L;
    @Id
    @Basic(optional = false)
    @Column(name = "num_inscripcion")
    private Long numInscripcion;
    @Basic(optional = false)
    @Column(name = "dni_trabajador")
    private String dniTrabajador;
    @Basic(optional = false)
    @Column(name = "nombres")
    private String nombres;
    @Basic(optional = false)
    @Column(name = "codigo_catastral")
    private String codigoCatastral;
    @JoinColumn(name = "num_inscripcion", referencedColumnName = "num_inscripcion", insertable = false, updatable = false)
    @OneToOne(optional = false)
    private TbSuministro tbSuministro;

    public TbDescuentoPlanilla() {
    }

    public TbDescuentoPlanilla(Long numInscripcion) {
        this.numInscripcion = numInscripcion;
    }

    public TbDescuentoPlanilla(Long numInscripcion, String dniTrabajador, String nombres, String codigoCatastral) {
        this.numInscripcion = numInscripcion;
        this.dniTrabajador = dniTrabajador;
        this.nombres = nombres;
        this.codigoCatastral = codigoCatastral;
    }

    public Long getNumInscripcion() {
        return numInscripcion;
    }

    public void setNumInscripcion(Long numInscripcion) {
        this.numInscripcion = numInscripcion;
    }

    public String getDniTrabajador() {
        return dniTrabajador;
    }

    public void setDniTrabajador(String dniTrabajador) {
        this.dniTrabajador = dniTrabajador;
    }    

    public String getNombres() {
        return nombres;
    }

    public void setNombres(String nombres) {
        this.nombres = nombres;
    }

    public String getCodigoCatastral() {
        return codigoCatastral;
    }

    public void setCodigoCatastral(String codigoCatastral) {
        this.codigoCatastral = codigoCatastral;
    }

    public TbSuministro getTbSuministro() {
        return tbSuministro;
    }

    public void setTbSuministro(TbSuministro tbSuministro) {
        this.tbSuministro = tbSuministro;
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
        if (!(object instanceof TbDescuentoPlanilla)) {
            return false;
        }
        TbDescuentoPlanilla other = (TbDescuentoPlanilla) object;
        if ((this.numInscripcion == null && other.numInscripcion != null) || (this.numInscripcion != null && !this.numInscripcion.equals(other.numInscripcion))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "entidades.TbDescuentoPlanilla[ numInscripcion=" + numInscripcion + " ]";
    }
    
}
