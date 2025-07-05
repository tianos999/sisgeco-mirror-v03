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
@Table(name = "tb_factibilidad_mat")
@XmlRootElement
@NamedQueries({
    @NamedQuery(name = "TbFactibilidadMat.findAll", query = "SELECT t FROM TbFactibilidadMat t"),
    @NamedQuery(name = "TbFactibilidadMat.findByIdFactMat", query = "SELECT t FROM TbFactibilidadMat t WHERE t.idFactMat = :idFactMat"),
    @NamedQuery(name = "TbFactibilidadMat.findByTipoConexion", query = "SELECT t FROM TbFactibilidadMat t WHERE t.tipoConexion = :tipoConexion"),
    @NamedQuery(name = "TbFactibilidadMat.findByIdMatDiametroT", query = "SELECT t FROM TbFactibilidadMat t WHERE t.idMatDiametroT = :idMatDiametroT"),
    @NamedQuery(name = "TbFactibilidadMat.findByIdMatTipoMaterialT", query = "SELECT t FROM TbFactibilidadMat t WHERE t.idMatTipoMaterialT = :idMatTipoMaterialT"),
    @NamedQuery(name = "TbFactibilidadMat.findByPptoCantidad", query = "SELECT t FROM TbFactibilidadMat t WHERE t.pptoCantidad = :pptoCantidad")})
public class TbFactibilidadMat implements Serializable {
    private static final long serialVersionUID = 1L;
    @Id
    @Basic(optional = false)
    @Column(name = "id_fact_mat")
    @GeneratedValue(strategy = GenerationType.SEQUENCE,generator="myGeneradorTbFactibilidadMat")
    @SequenceGenerator(name="myGeneradorTbFactibilidadMat", sequenceName="se_corr_factibilidadmat",allocationSize=1)
    private Long idFactMat;
    @Basic(optional = false)
    @Column(name = "tipo_conexion")
    private char tipoConexion;
    @Column(name = "id_mat_diametro_t")
    private String idMatDiametroT;
    @Column(name = "id_mat_tipo_material_t")
    private String idMatTipoMaterialT;
    // @Max(value=?)  @Min(value=?)//if you know range of your decimal fields consider using these annotations to enforce field validation
    @Column(name = "ppto_cantidad")
    private Double pptoCantidad;
    @JoinColumn(name = "id_material_conexion", referencedColumnName = "id_material_conexion")
    @ManyToOne(fetch= FetchType.LAZY,optional = false)
    private TbMaterialConexion tbMaterialConexion;
    @JoinColumn(name = "num_factibilidad", referencedColumnName = "num_factibilidad")
    @ManyToOne(fetch= FetchType.LAZY,optional = false)
    private TbFactibilidad tbFactibilidad;

    public TbFactibilidadMat() {
    }

    public TbFactibilidadMat(Long idFactMat) {
        this.idFactMat = idFactMat;
    }

    public TbFactibilidadMat(Long idFactMat, char tipoConexion) {
        this.idFactMat = idFactMat;
        this.tipoConexion = tipoConexion;
    }

    public Long getIdFactMat() {
        return idFactMat;
    }

    public void setIdFactMat(Long idFactMat) {
        this.idFactMat = idFactMat;
    }

    public char getTipoConexion() {
        return tipoConexion;
    }

    public void setTipoConexion(char tipoConexion) {
        this.tipoConexion = tipoConexion;
    }

    public String getIdMatDiametroT() {
        return idMatDiametroT;
    }

    public void setIdMatDiametroT(String idMatDiametroT) {
        this.idMatDiametroT = idMatDiametroT;
    }

    public String getIdMatTipoMaterialT() {
        return idMatTipoMaterialT;
    }

    public void setIdMatTipoMaterialT(String idMatTipoMaterialT) {
        this.idMatTipoMaterialT = idMatTipoMaterialT;
    }

    public Double getPptoCantidad() {
        return pptoCantidad;
    }

    public void setPptoCantidad(Double pptoCantidad) {
        this.pptoCantidad = pptoCantidad;
    }

    public TbMaterialConexion getTbMaterialConexion() {
        return tbMaterialConexion;
    }

    public void setTbMaterialConexion(TbMaterialConexion tbMaterialConexion) {
        this.tbMaterialConexion = tbMaterialConexion;
    }

    public TbFactibilidad getTbFactibilidad() {
        return tbFactibilidad;
    }

    public void setTbFactibilidad(TbFactibilidad tbFactibilidad) {
        this.tbFactibilidad = tbFactibilidad;
    }

    @Override
    public int hashCode() {
        int hash = 0;
        hash += (idFactMat != null ? idFactMat.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof TbFactibilidadMat)) {
            return false;
        }
        TbFactibilidadMat other = (TbFactibilidadMat) object;
        if ((this.idFactMat == null && other.idFactMat != null) || (this.idFactMat != null && !this.idFactMat.equals(other.idFactMat))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "comercial.entity.TbFactibilidadMat[ idFactMat=" + idFactMat + " ]";
    }
    
}
