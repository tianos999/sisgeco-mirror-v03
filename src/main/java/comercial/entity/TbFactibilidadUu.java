/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package comercial.entity;

import java.io.Serializable;
import jakarta.persistence.Basic;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.NamedQueries;
import jakarta.persistence.NamedQuery;
import jakarta.persistence.SequenceGenerator;
import jakarta.persistence.Table;
import javax.xml.bind.annotation.XmlRootElement;

/**
 *
 * @author jacosta
 */
@Entity
@Table(name = "tb_factibilidad_uu")
@XmlRootElement
@NamedQueries({
    @NamedQuery(name = "TbFactibilidadUu.findAll", query = "SELECT t FROM TbFactibilidadUu t"),
    @NamedQuery(name = "TbFactibilidadUu.findByIdFactUu", query = "SELECT t FROM TbFactibilidadUu t WHERE t.idFactUu = :idFactUu"),
    @NamedQuery(name = "TbFactibilidadUu.findByIdCategoriaTarifariaT", query = "SELECT t FROM TbFactibilidadUu t WHERE t.idCategoriaTarifariaT = :idCategoriaTarifariaT"),
    @NamedQuery(name = "TbFactibilidadUu.findByDescripcionUu", query = "SELECT t FROM TbFactibilidadUu t WHERE t.descripcionUu = :descripcionUu"),
    @NamedQuery(name = "TbFactibilidadUu.findByFlagTemporal", query = "SELECT t FROM TbFactibilidadUu t WHERE t.flagTemporal = :flagTemporal"),
    @NamedQuery(name = "TbFactibilidadUu.findByDuracion", query = "SELECT t FROM TbFactibilidadUu t WHERE t.duracion = :duracion"),
    @NamedQuery(name = "TbFactibilidadUu.findBynumFactibilidad", query = "SELECT t FROM TbFactibilidadUu t WHERE t.tbFactibilidad.numFactibilidad = :numFactibilidad")})
public class TbFactibilidadUu implements Serializable {
    private static final long serialVersionUID = 1L;
    @Id
    @Basic(optional = false)
    @Column(name = "id_fact_uu")
    @GeneratedValue(strategy = GenerationType.SEQUENCE,generator="myGeneradorTbFactibilidadUu")
    @SequenceGenerator(name="myGeneradorTbFactibilidadUu", sequenceName="se_corr_tbfact_uu",allocationSize=1)
    private Long idFactUu;
    @Basic(optional = false)
    @Column(name = "id_categoria_tarifaria_t")
    private short idCategoriaTarifariaT;
    @Column(name = "descripcion_uu")
    private String descripcionUu;
    @Column(name = "id_ciiu_t")
    private String idCiiuT;
    @Column(name = "flag_Temporal")
    private boolean flagTemporal;
    @Column(name = "duracion")
    private int duracion;
    @JoinColumn(name = "num_factibilidad", referencedColumnName = "num_factibilidad")
    @ManyToOne(fetch= FetchType.LAZY,optional = false)
    private TbFactibilidad tbFactibilidad;

    public TbFactibilidadUu() {
    }

    public TbFactibilidadUu(Long idFactUu) {
        this.idFactUu = idFactUu;
    }

    public TbFactibilidadUu(Long idFactUu, short idCategoriaTarifariaT) {
        this.idFactUu = idFactUu;
        this.idCategoriaTarifariaT = idCategoriaTarifariaT;
    }

    public Long getIdFactUu() {
        return idFactUu;
    }

    public void setIdFactUu(Long idFactUu) {
        this.idFactUu = idFactUu;
    }

    public short getIdCategoriaTarifariaT() {
        return idCategoriaTarifariaT;
    }

    public void setIdCategoriaTarifariaT(short idCategoriaTarifariaT) {
        this.idCategoriaTarifariaT = idCategoriaTarifariaT;
    }

    public String getDescripcionUu() {
        return descripcionUu;
    }

    public void setDescripcionUu(String descripcionUu) {
        this.descripcionUu = descripcionUu;
    }

    public String getIdCiiuT() {
        return idCiiuT;
    }

    public void setIdCiiuT(String idCiiuT) {
        this.idCiiuT = idCiiuT;
    }

    public TbFactibilidad getTbFactibilidad() {
        return tbFactibilidad;
    }

    public void setTbFactibilidad(TbFactibilidad tbFactibilidad) {
        this.tbFactibilidad = tbFactibilidad;
    }

    public int getDuracion() {
        return duracion;
    }

    public void setDuracion(int duracion) {
        this.duracion = duracion;
    }

    public boolean isFlagTemporal() {
        return flagTemporal;
    }

    public void setFlagTemporal(boolean flagTemporal) {
        this.flagTemporal = flagTemporal;
    }
    
    

    @Override
    public int hashCode() {
        int hash = 0;
        hash += (idFactUu != null ? idFactUu.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof TbFactibilidadUu)) {
            return false;
        }
        TbFactibilidadUu other = (TbFactibilidadUu) object;
        if ((this.idFactUu == null && other.idFactUu != null) || (this.idFactUu != null && !this.idFactUu.equals(other.idFactUu))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "comercial.entity.TbFactibilidadUu[ idFactUu=" + idFactUu + " ]";
    }
    
}
