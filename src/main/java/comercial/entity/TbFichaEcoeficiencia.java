/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package comercial.entity;

import java.io.Serializable;
import java.util.Collection;
import java.util.Date;
import jakarta.persistence.Basic;
import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.NamedQueries;
import jakarta.persistence.NamedQuery;
import jakarta.persistence.OneToMany;
import jakarta.persistence.SequenceGenerator;
import jakarta.persistence.Table;
import jakarta.persistence.Temporal;
import jakarta.persistence.TemporalType;
import javax.xml.bind.annotation.XmlRootElement;
import javax.xml.bind.annotation.XmlTransient;

/**
 *
 * @author jacos
 */
@Entity
@Table(name = "tb_ficha_ecoeficiencia")
@XmlRootElement
@NamedQueries({
    @NamedQuery(name = "TbFichaEcoeficiencia.findAll", query = "SELECT t FROM TbFichaEcoeficiencia t"),
    @NamedQuery(name = "TbFichaEcoeficiencia.findByIdCorrFichaEcoeficiencia", query = "SELECT t FROM TbFichaEcoeficiencia t WHERE t.idCorrFichaEcoeficiencia = :idCorrFichaEcoeficiencia"),
    @NamedQuery(name = "TbFichaEcoeficiencia.findByAnio", query = "SELECT t FROM TbFichaEcoeficiencia t WHERE t.anio = :anio"),
    @NamedQuery(name = "TbFichaEcoeficiencia.findByMes", query = "SELECT t FROM TbFichaEcoeficiencia t WHERE t.mes = :mes"),
    @NamedQuery(name = "TbFichaEcoeficiencia.findByAnioMesUsuarioEcoeficiencia", query = "SELECT t FROM TbFichaEcoeficiencia t WHERE t.anio = :anio AND t.mes = :mes AND t.tbUsuarioEcoeficiencia.idUsuarioEcoeficiencia = :idUsuarioEcoeficiencia"),
    @NamedQuery(name = "TbFichaEcoeficiencia.findByDniResponsable", query = "SELECT t FROM TbFichaEcoeficiencia t WHERE t.dniResponsable = :dniResponsable"),
    @NamedQuery(name = "TbFichaEcoeficiencia.findByNombreResponsable", query = "SELECT t FROM TbFichaEcoeficiencia t WHERE t.nombreResponsable = :nombreResponsable"),
    @NamedQuery(name = "TbFichaEcoeficiencia.findByUsuarioRegistro", query = "SELECT t FROM TbFichaEcoeficiencia t WHERE t.usuarioRegistro = :usuarioRegistro"),
    @NamedQuery(name = "TbFichaEcoeficiencia.findByFechaRegistro", query = "SELECT t FROM TbFichaEcoeficiencia t WHERE t.fechaRegistro = :fechaRegistro")})
public class TbFichaEcoeficiencia implements Serializable {

    private static final long serialVersionUID = 1L;
    @Id
    @Basic(optional = false)
    @Column(name = "id_corr_ficha_ecoeficiencia")
    @GeneratedValue(strategy = GenerationType.SEQUENCE,generator="myGeneradorTbFichaEcoeficiencia")
    @SequenceGenerator(name="myGeneradorTbFichaEcoeficiencia", sequenceName="tb_ficha_ecoeficiencia_id_corr_ficha_ecoeficiencia_seq",allocationSize=1)
    private Long idCorrFichaEcoeficiencia;
    @Basic(optional = false)
    @Column(name = "anio")
    private short anio;
    @Basic(optional = false)
    @Column(name = "mes")
    private short mes;
    @Basic(optional = false)
    @Column(name = "dni_responsable")
    private String dniResponsable;
    @Basic(optional = false)
    @Column(name = "nombre_responsable")
    private String nombreResponsable;
    @Basic(optional = false)
    @Column(name = "usuario_registro")
    private String usuarioRegistro;
    @Basic(optional = false)
    @Column(name = "fecha_registro")
    @Temporal(TemporalType.TIMESTAMP)
    private Date fechaRegistro;
    @Basic(optional = false)
    @Column(name = "modificacion_pendiente")
    private boolean modificacionPendiente;
    @JoinColumn(name = "id_usuario_ecoeficiencia", referencedColumnName = "id_usuario_ecoeficiencia")
    @ManyToOne(optional = false)
    private TbUsuarioEcoeficiencia tbUsuarioEcoeficiencia;
    @OneToMany(cascade = CascadeType.ALL, mappedBy = "tbFichaEcoeficiencia")
    private Collection<TbFichaEcoeficienciaDetalle> tbFichaEcoeficienciaDetalleCollection;

    public TbFichaEcoeficiencia() {
    }

    public TbFichaEcoeficiencia(Long idCorrFichaEcoeficiencia) {
        this.idCorrFichaEcoeficiencia = idCorrFichaEcoeficiencia;
    }

    public TbFichaEcoeficiencia(Long idCorrFichaEcoeficiencia, short anio, short mes, String dniResponsable, String nombreResponsable, String usuarioRegistro, Date fechaRegistro, boolean modificacionPendiente) {
        this.idCorrFichaEcoeficiencia = idCorrFichaEcoeficiencia;
        this.anio = anio;
        this.mes = mes;
        this.dniResponsable = dniResponsable;
        this.nombreResponsable = nombreResponsable;
        this.usuarioRegistro = usuarioRegistro;
        this.fechaRegistro = fechaRegistro;
        this.modificacionPendiente = modificacionPendiente;
    }

    public Long getIdCorrFichaEcoeficiencia() {
        return idCorrFichaEcoeficiencia;
    }

    public void setIdCorrFichaEcoeficiencia(Long idCorrFichaEcoeficiencia) {
        this.idCorrFichaEcoeficiencia = idCorrFichaEcoeficiencia;
    }

    public short getAnio() {
        return anio;
    }

    public void setAnio(short anio) {
        this.anio = anio;
    }

    public short getMes() {
        return mes;
    }

    public void setMes(short mes) {
        this.mes = mes;
    }

    public String getDniResponsable() {
        return dniResponsable;
    }

    public void setDniResponsable(String dniResponsable) {
        this.dniResponsable = dniResponsable;
    }

    public String getNombreResponsable() {
        return nombreResponsable;
    }

    public void setNombreResponsable(String nombreResponsable) {
        this.nombreResponsable = nombreResponsable;
    }

    public String getUsuarioRegistro() {
        return usuarioRegistro;
    }

    public void setUsuarioRegistro(String usuarioRegistro) {
        this.usuarioRegistro = usuarioRegistro;
    }

    public Date getFechaRegistro() {
        return fechaRegistro;
    }

    public void setFechaRegistro(Date fechaRegistro) {
        this.fechaRegistro = fechaRegistro;
    }

    public boolean isModificacionPendiente() {
        return modificacionPendiente;
    }

    public void setModificacionPendiente(boolean modificacionPendiente) {
        this.modificacionPendiente = modificacionPendiente;
    }
    
    public TbUsuarioEcoeficiencia getTbUsuarioEcoeficiencia() {
        return tbUsuarioEcoeficiencia;
    }

    public void setTbUsuarioEcoeficiencia(TbUsuarioEcoeficiencia tbUsuarioEcoeficiencia) {
        this.tbUsuarioEcoeficiencia = tbUsuarioEcoeficiencia;
    }

    @XmlTransient
    public Collection<TbFichaEcoeficienciaDetalle> getTbFichaEcoeficienciaDetalleCollection() {
        return tbFichaEcoeficienciaDetalleCollection;
    }

    public void setTbFichaEcoeficienciaDetalleCollection(Collection<TbFichaEcoeficienciaDetalle> tbFichaEcoeficienciaDetalleCollection) {
        this.tbFichaEcoeficienciaDetalleCollection = tbFichaEcoeficienciaDetalleCollection;
    }

    @Override
    public int hashCode() {
        int hash = 0;
        hash += (idCorrFichaEcoeficiencia != null ? idCorrFichaEcoeficiencia.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof TbFichaEcoeficiencia)) {
            return false;
        }
        TbFichaEcoeficiencia other = (TbFichaEcoeficiencia) object;
        if ((this.idCorrFichaEcoeficiencia == null && other.idCorrFichaEcoeficiencia != null) || (this.idCorrFichaEcoeficiencia != null && !this.idCorrFichaEcoeficiencia.equals(other.idCorrFichaEcoeficiencia))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "comercial.entity.TbFichaEcoeficiencia[ idCorrFichaEcoeficiencia=" + idCorrFichaEcoeficiencia + " ]";
    }
    
}
