
package comercial.entity;

import java.io.Serializable;
import java.util.Date;
import jakarta.persistence.Basic;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.NamedQueries;
import jakarta.persistence.NamedQuery;
import jakarta.persistence.Table;
import jakarta.persistence.Temporal;
import jakarta.persistence.TemporalType;
import javax.xml.bind.annotation.XmlRootElement;

/**
 *
 * @author test
 */
@Entity
@Table(name = "tb_zonal_jefe")
@XmlRootElement
@NamedQueries({
    @NamedQuery(name = "TbZonalJefe.findAll", query = "SELECT t FROM TbZonalJefe t"),
    @NamedQuery(name = "TbZonalJefe.findByIdCorrTbZonalJefe", query = "SELECT t FROM TbZonalJefe t WHERE t.idCorrTbZonalJefe = :idCorrTbZonalJefe"),
    @NamedQuery(name = "TbZonalJefe.findByUsuarioDni", query = "SELECT t FROM TbZonalJefe t WHERE t.usuarioDni = :usuarioDni"),
    @NamedQuery(name = "TbZonalJefe.findByUsuarioApellidoPaterno", query = "SELECT t FROM TbZonalJefe t WHERE t.usuarioApellidoPaterno = :usuarioApellidoPaterno"),
    @NamedQuery(name = "TbZonalJefe.findByUsuarioApellidoMaterno", query = "SELECT t FROM TbZonalJefe t WHERE t.usuarioApellidoMaterno = :usuarioApellidoMaterno"),
    @NamedQuery(name = "TbZonalJefe.findByUsuarioNombres", query = "SELECT t FROM TbZonalJefe t WHERE t.usuarioNombres = :usuarioNombres"),
    @NamedQuery(name = "TbZonalJefe.findByFechaRegistro", query = "SELECT t FROM TbZonalJefe t WHERE t.fechaRegistro = :fechaRegistro"),
    @NamedQuery(name = "TbZonalJefe.findByFlagActivo", query = "SELECT t FROM TbZonalJefe t WHERE t.flagActivo = :flagActivo")})
public class TbZonalJefe implements Serializable {
    private static final long serialVersionUID = 1L;
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Basic(optional = false)
    @Column(name = "id_corr_tb_zonal_jefe", nullable = false)
    private Long idCorrTbZonalJefe;
    @Basic(optional = false)
    @Column(name = "usuario_dni", nullable = false, length = 8)
    private String usuarioDni;
    @Basic(optional = false)
    @Column(name = "usuario_apellido_paterno", nullable = false, length = 30)
    private String usuarioApellidoPaterno;
    @Basic(optional = false)
    @Column(name = "usuario_apellido_materno", nullable = false, length = 30)
    private String usuarioApellidoMaterno;
    @Basic(optional = false)
    @Column(name = "usuario_nombres", nullable = false, length = 50)
    private String usuarioNombres;
    @Basic(optional = false)
    @Column(name = "fecha_registro", nullable = false)
    @Temporal(TemporalType.TIMESTAMP)
    private Date fechaRegistro;
    //@Basic(optional = false)
//    @Lob
//    @Type(type="org.hibernate.type.PrimitiveByteArrayBlobType")
    @Basic(optional = false)
    @Column(name = "firma_digital")
    private String firmaDigital;
    @Basic(optional = false)
    @Column(name = "flag_activo", nullable = false)
    private boolean flagActivo;
    @JoinColumn(name = "id_corr_zonal", referencedColumnName = "id_corr_zonal", nullable = false)
    @ManyToOne(optional = false)
    private TbZonal tbZonal;

    public TbZonalJefe() {
    }

    public TbZonalJefe(Long idCorrTbZonalJefe) {
        this.idCorrTbZonalJefe = idCorrTbZonalJefe;
    }

    public TbZonalJefe(Long idCorrTbZonalJefe, String usuarioDni, String usuarioApellidoPaterno, String usuarioApellidoMaterno, String usuarioNombres, Date fechaRegistro, String firmaDigital, boolean flagActivo) {
        this.idCorrTbZonalJefe = idCorrTbZonalJefe;
        this.usuarioDni = usuarioDni;
        this.usuarioApellidoPaterno = usuarioApellidoPaterno;
        this.usuarioApellidoMaterno = usuarioApellidoMaterno;
        this.usuarioNombres = usuarioNombres;
        this.fechaRegistro = fechaRegistro;
        this.firmaDigital = firmaDigital;
        this.flagActivo = flagActivo;
    }

    public Long getIdCorrTbZonalJefe() {
        return idCorrTbZonalJefe;
    }

    public void setIdCorrTbZonalJefe(Long idCorrTbZonalJefe) {
        this.idCorrTbZonalJefe = idCorrTbZonalJefe;
    }

    public String getUsuarioDni() {
        return usuarioDni;
    }

    public void setUsuarioDni(String usuarioDni) {
        this.usuarioDni = usuarioDni;
    }

    public String getUsuarioApellidoPaterno() {
        return usuarioApellidoPaterno;
    }

    public void setUsuarioApellidoPaterno(String usuarioApellidoPaterno) {
        this.usuarioApellidoPaterno = usuarioApellidoPaterno;
    }

    public String getUsuarioApellidoMaterno() {
        return usuarioApellidoMaterno;
    }

    public void setUsuarioApellidoMaterno(String usuarioApellidoMaterno) {
        this.usuarioApellidoMaterno = usuarioApellidoMaterno;
    }

    public String getUsuarioNombres() {
        return usuarioNombres;
    }

    public void setUsuarioNombres(String usuarioNombres) {
        this.usuarioNombres = usuarioNombres;
    }

    public Date getFechaRegistro() {
        return fechaRegistro;
    }

    public void setFechaRegistro(Date fechaRegistro) {
        this.fechaRegistro = fechaRegistro;
    }

    public String getFirmaDigital() {
        return firmaDigital;
    }

    public void setFirmaDigital(String firmaDigital) {
        this.firmaDigital = firmaDigital;
    }

    public boolean getFlagActivo() {
        return flagActivo;
    }

    public void setFlagActivo(boolean flagActivo) {
        this.flagActivo = flagActivo;
    }
    
    public TbZonal getTbZonal() {
        return tbZonal;
    }

    public void setTbZonal(TbZonal tbZonal) {
        this.tbZonal = tbZonal;
    }

    @Override
    public int hashCode() {
        int hash = 0;
        hash += (idCorrTbZonalJefe != null ? idCorrTbZonalJefe.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof TbZonalJefe)) {
            return false;
        }
        TbZonalJefe other = (TbZonalJefe) object;
        if ((this.idCorrTbZonalJefe == null && other.idCorrTbZonalJefe != null) || (this.idCorrTbZonalJefe != null && !this.idCorrTbZonalJefe.equals(other.idCorrTbZonalJefe))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "TbZonalJefe{" + "idCorrTbZonalJefe=" + idCorrTbZonalJefe + ", usuarioDni=" + usuarioDni + ", usuarioApellidoPaterno=" + usuarioApellidoPaterno + ", usuarioApellidoMaterno=" + usuarioApellidoMaterno + ", usuarioNombres=" + usuarioNombres + ", fechaRegistro=" + fechaRegistro + ", firmaDigital=" + firmaDigital + ", flagActivo=" + flagActivo + ", tbZonal=" + tbZonal + '}';
    }
    
}
