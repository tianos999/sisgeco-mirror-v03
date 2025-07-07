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
@Table(name = "tb_usuario_potencial_notificado")
@XmlRootElement
@NamedQueries({
    @NamedQuery(name = "TbUsuarioPotencialNotificado.findAll", query = "SELECT t FROM TbUsuarioPotencialNotificado t"),
    @NamedQuery(name = "TbUsuarioPotencialNotificado.findByIdCorrUsuarioPotencialNotificado", query = "SELECT t FROM TbUsuarioPotencialNotificado t WHERE t.idCorrUsuarioPotencialNotificado = :idCorrUsuarioPotencialNotificado"),
    @NamedQuery(name = "TbUsuarioPotencialNotificado.findByFechaNotificacion", query = "SELECT t FROM TbUsuarioPotencialNotificado t WHERE t.fechaNotificacion = :fechaNotificacion"),
    @NamedQuery(name = "TbUsuarioPotencialNotificado.findByCartaNpuVma", query = "SELECT t FROM TbUsuarioPotencialNotificado t WHERE t.cartaNpuVma = :cartaNpuVma"),
    @NamedQuery(name = "TbUsuarioPotencialNotificado.findByNotificador", query = "SELECT t FROM TbUsuarioPotencialNotificado t WHERE t.notificador = :notificador"),
    @NamedQuery(name = "TbUsuarioPotencialNotificado.findByFechaRegistro", query = "SELECT t FROM TbUsuarioPotencialNotificado t WHERE t.fechaRegistro = :fechaRegistro"),
    @NamedQuery(name = "TbUsuarioPotencialNotificado.findByIdUsuarioRegistro", query = "SELECT t FROM TbUsuarioPotencialNotificado t WHERE t.idUsuarioRegistro = :idUsuarioRegistro"),
    @NamedQuery(name = "TbUsuarioPotencialNotificado.findByIdCorrUsuarioPotencialUnd", query = "SELECT t FROM TbUsuarioPotencialNotificado t WHERE t.tbUsuarioPotencialUnd.idCorrUsuarioPotencialUnd = :idCorrUsuarioPotencialUnd")})
public class TbUsuarioPotencialNotificado implements Serializable {

    private static final long serialVersionUID = 1L;
    @Id
    @Basic(optional = false)
    @Column(name = "id_corr_usuario_potencial_notificado")
    @GeneratedValue(strategy = GenerationType.SEQUENCE,generator="myGeneradorTbUsuarioPotencialNotificado")
    @SequenceGenerator(name="myGeneradorTbUsuarioPotencialNotificado", sequenceName="tb_usuario_potencial_notifica_id_corr_usuario_potencial_not_seq",allocationSize=1)
    private Long idCorrUsuarioPotencialNotificado;
    @Basic(optional = false)
    @Column(name = "fecha_notificacion")
    @Temporal(TemporalType.DATE)
    private Date fechaNotificacion;
    @Basic(optional = false)
    @Column(name = "carta_npu_vma")
    private String cartaNpuVma;
    @Basic(optional = false)
    @Column(name = "notificador")
    private String notificador;
    @Basic(optional = false)
    @Column(name = "fecha_registro")
    @Temporal(TemporalType.TIMESTAMP)
    private Date fechaRegistro;
    @Basic(optional = false)
    @Column(name = "id_usuario_registro")
    private String idUsuarioRegistro;
    @JoinColumn(name = "id_corr_usuario_potencial_und", referencedColumnName = "id_corr_usuario_potencial_und")
    @ManyToOne(optional = false)
    private TbUsuarioPotencialUnd tbUsuarioPotencialUnd;
    @JoinColumn(name = "num_inscripcion", referencedColumnName = "num_inscripcion")
    @ManyToOne(optional = false)
    private TbSuministro tbSuministro;
    @OneToMany(cascade = CascadeType.ALL, mappedBy = "tbUsuarioPotencialNotificado")
    private Collection<TbUsuarioPotencialInspeccionado> tbUsuarioPotencialInspeccionadoCollection;
    
    public TbUsuarioPotencialNotificado() {
    }

    public TbUsuarioPotencialNotificado(Long idCorrUsuarioPotencialNotificado) {
        this.idCorrUsuarioPotencialNotificado = idCorrUsuarioPotencialNotificado;
    }

    public TbUsuarioPotencialNotificado(Long idCorrUsuarioPotencialNotificado, Date fechaNotificacion, String cartaNpuVma, String notificador, Date fechaRegistro, String idUsuarioRegistro) {
        this.idCorrUsuarioPotencialNotificado = idCorrUsuarioPotencialNotificado;
        this.fechaNotificacion = fechaNotificacion;
        this.cartaNpuVma = cartaNpuVma;
        this.notificador = notificador;
        this.fechaRegistro = fechaRegistro;
        this.idUsuarioRegistro = idUsuarioRegistro;
    }

    public Long getIdCorrUsuarioPotencialNotificado() {
        return idCorrUsuarioPotencialNotificado;
    }

    public void setIdCorrUsuarioPotencialNotificado(Long idCorrUsuarioPotencialNotificado) {
        this.idCorrUsuarioPotencialNotificado = idCorrUsuarioPotencialNotificado;
    }

    public Date getFechaNotificacion() {
        return fechaNotificacion;
    }

    public void setFechaNotificacion(Date fechaNotificacion) {
        this.fechaNotificacion = fechaNotificacion;
    }

    public String getCartaNpuVma() {
        return cartaNpuVma;
    }

    public void setCartaNpuVma(String cartaNpuVma) {
        this.cartaNpuVma = cartaNpuVma;
    }

    public String getNotificador() {
        return notificador;
    }

    public void setNotificador(String notificador) {
        this.notificador = notificador;
    }

    public Date getFechaRegistro() {
        return fechaRegistro;
    }

    public void setFechaRegistro(Date fechaRegistro) {
        this.fechaRegistro = fechaRegistro;
    }

    public String getIdUsuarioRegistro() {
        return idUsuarioRegistro;
    }

    public void setIdUsuarioRegistro(String idUsuarioRegistro) {
        this.idUsuarioRegistro = idUsuarioRegistro;
    }

    public TbUsuarioPotencialUnd getTbUsuarioPotencialUnd() {
        return tbUsuarioPotencialUnd;
    }

    public void setTbUsuarioPotencialUnd(TbUsuarioPotencialUnd tbUsuarioPotencialUnd) {
        this.tbUsuarioPotencialUnd = tbUsuarioPotencialUnd;
    }

    public TbSuministro getTbSuministro() {
        return tbSuministro;
    }

    public void setTbSuministro(TbSuministro tbSuministro) {
        this.tbSuministro = tbSuministro;
    }
    
    @XmlTransient
    public Collection<TbUsuarioPotencialInspeccionado> getTbUsuarioPotencialInspeccionadoCollection() {
        return tbUsuarioPotencialInspeccionadoCollection;
    }

    public void setTbUsuarioPotencialInspeccionadoCollection(Collection<TbUsuarioPotencialInspeccionado> tbUsuarioPotencialInspeccionadoCollection) {
        this.tbUsuarioPotencialInspeccionadoCollection = tbUsuarioPotencialInspeccionadoCollection;
    }
    
    @Override
    public int hashCode() {
        int hash = 0;
        hash += (idCorrUsuarioPotencialNotificado != null ? idCorrUsuarioPotencialNotificado.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof TbUsuarioPotencialNotificado)) {
            return false;
        }
        TbUsuarioPotencialNotificado other = (TbUsuarioPotencialNotificado) object;
        if ((this.idCorrUsuarioPotencialNotificado == null && other.idCorrUsuarioPotencialNotificado != null) || (this.idCorrUsuarioPotencialNotificado != null && !this.idCorrUsuarioPotencialNotificado.equals(other.idCorrUsuarioPotencialNotificado))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "comercial.entity.TbUsuarioPotencialNotificado[ idCorrUsuarioPotencialNotificado=" + idCorrUsuarioPotencialNotificado + " ]";
    }
    
}
