/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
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
@Table(name = "tb_zonal_coordinador_comercial")
@XmlRootElement
@NamedQueries({
    @NamedQuery(name = "TbZonalCoordinadorComercial.findAll", query = "SELECT t FROM TbZonalCoordinadorComercial t"),
    @NamedQuery(name = "TbZonalCoordinadorComercial.findByIdCorrTbZonalCoordinadorComercial", query = "SELECT t FROM TbZonalCoordinadorComercial t WHERE t.idCorrTbZonalCoordinadorComercial = :idCorrTbZonalCoordinadorComercial"),
    @NamedQuery(name = "TbZonalCoordinadorComercial.findByUsuarioDni", query = "SELECT t FROM TbZonalCoordinadorComercial t WHERE t.usuarioDni = :usuarioDni"),
    @NamedQuery(name = "TbZonalCoordinadorComercial.findByUsuarioApellidoPaterno", query = "SELECT t FROM TbZonalCoordinadorComercial t WHERE t.usuarioApellidoPaterno = :usuarioApellidoPaterno"),
    @NamedQuery(name = "TbZonalCoordinadorComercial.findByUsuarioApellidoMaterno", query = "SELECT t FROM TbZonalCoordinadorComercial t WHERE t.usuarioApellidoMaterno = :usuarioApellidoMaterno"),
    @NamedQuery(name = "TbZonalCoordinadorComercial.findByUsuarioNombres", query = "SELECT t FROM TbZonalCoordinadorComercial t WHERE t.usuarioNombres = :usuarioNombres"),
    @NamedQuery(name = "TbZonalCoordinadorComercial.findByFechaRegistro", query = "SELECT t FROM TbZonalCoordinadorComercial t WHERE t.fechaRegistro = :fechaRegistro"),
    @NamedQuery(name = "TbZonalCoordinadorComercial.findByFlagActivo", query = "SELECT t FROM TbZonalCoordinadorComercial t WHERE t.flagActivo = :flagActivo")})

public class TbZonalCoordinadorComercial implements Serializable {
    private static final long serialVersionUID = 1L;
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Basic(optional = false)
    @Column(name = "id_corr_tb_zonal_coordinador_comercial")
    private Long idCorrTbZonalCoordinadorComercial;
    @Basic(optional = false)
    @Column(name = "usuario_dni")
    private String usuarioDni;
    @Basic(optional = false)
    @Column(name = "usuario_apellido_paterno")
    private String usuarioApellidoPaterno;
    @Basic(optional = false)
    @Column(name = "usuario_apellido_materno")
    private String usuarioApellidoMaterno;
    @Basic(optional = false)
    @Column(name = "usuario_nombres")
    private String usuarioNombres;
    @Basic(optional = false)
    @Column(name = "fecha_registro")
    @Temporal(TemporalType.TIMESTAMP)
    private Date fechaRegistro;
    @Basic(optional = false)
    @Column(name = "firma_digital")
    private String firmaDigital;
    @Basic(optional = false)
    @Column(name = "flag_activo")
    private boolean flagActivo;
    @JoinColumn(name = "id_corr_zonal", referencedColumnName = "id_corr_zonal")
    @ManyToOne(optional = false)
    private TbZonal tbZonal;

    public TbZonalCoordinadorComercial() {
    }

    public TbZonalCoordinadorComercial(Long idCorrTbZonalCoordinadorComercial) {
        this.idCorrTbZonalCoordinadorComercial = idCorrTbZonalCoordinadorComercial;
    }

    public TbZonalCoordinadorComercial(Long idCorrTbZonalCoordinadorComercial, String usuarioDni, String usuarioApellidoPaterno, String usuarioApellidoMaterno, String usuarioNombres, Date fechaRegistro, boolean flagActivo) {
        this.idCorrTbZonalCoordinadorComercial = idCorrTbZonalCoordinadorComercial;
        this.usuarioDni = usuarioDni;
        this.usuarioApellidoPaterno = usuarioApellidoPaterno;
        this.usuarioApellidoMaterno = usuarioApellidoMaterno;
        this.usuarioNombres = usuarioNombres;
        this.fechaRegistro = fechaRegistro;
        this.flagActivo = flagActivo;
    }

    public Long getIdCorrTbZonalCoordinadorComercial() {
        return idCorrTbZonalCoordinadorComercial;
    }

    public void setIdCorrTbZonalCoordinadorComercial(Long idCorrTbZonalCoordinadorComercial) {
        this.idCorrTbZonalCoordinadorComercial = idCorrTbZonalCoordinadorComercial;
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

    public boolean getFlagActivo() {
        return flagActivo;
    }

    public void setFlagActivo(boolean flagActivo) {
        this.flagActivo = flagActivo;
    }

    public String getFirmaDigital() {
        return firmaDigital;
    }

    public void setFirmaDigital(String firmaDigital) {
        this.firmaDigital = firmaDigital;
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
        hash += (idCorrTbZonalCoordinadorComercial != null ? idCorrTbZonalCoordinadorComercial.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof TbZonalCoordinadorComercial)) {
            return false;
        }
        TbZonalCoordinadorComercial other = (TbZonalCoordinadorComercial) object;
        if ((this.idCorrTbZonalCoordinadorComercial == null && other.idCorrTbZonalCoordinadorComercial != null) || (this.idCorrTbZonalCoordinadorComercial != null && !this.idCorrTbZonalCoordinadorComercial.equals(other.idCorrTbZonalCoordinadorComercial))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "newpackage.TbZonalCoordinadorComercial[ idCorrTbZonalCoordinadorComercial=" + idCorrTbZonalCoordinadorComercial + " ]";
    }
    
}
