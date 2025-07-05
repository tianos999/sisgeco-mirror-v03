/*

 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 *//*
 * To change this template, choose Tools | Templates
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
import jakarta.persistence.NamedQueries;
import jakarta.persistence.NamedQuery;
import jakarta.persistence.OneToMany;
import jakarta.persistence.SequenceGenerator;
import jakarta.persistence.Table;
import jakarta.persistence.Temporal;
import jakarta.persistence.TemporalType;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import javax.xml.bind.annotation.XmlRootElement;
import javax.xml.bind.annotation.XmlTransient;

/**
 *
 * @author luico
 */
@Entity
@Table(name = "tb_liquidacion_diaria")
@XmlRootElement
@NamedQueries({
    @NamedQuery(name = "TbLiquidacionDiaria.findAll", query = "SELECT t FROM TbLiquidacionDiaria t"),
    @NamedQuery(name = "TbLiquidacionDiaria.findByIdLiquidacion", query = "SELECT t FROM TbLiquidacionDiaria t WHERE t.idLiquidacion = :idLiquidacion"),
    @NamedQuery(name = "TbLiquidacionDiaria.findByIdUsuario", query = "SELECT t FROM TbLiquidacionDiaria t WHERE t.idUsuario = :idUsuario"),
    @NamedQuery(name = "TbLiquidacionDiaria.findByFechaLiquidacion", query = "SELECT t FROM TbLiquidacionDiaria t WHERE t.fechaLiquidacion = :fechaLiquidacion"),
    @NamedQuery(name = "TbLiquidacionDiaria.findByHoraLiquidacion", query = "SELECT t FROM TbLiquidacionDiaria t WHERE t.horaLiquidacion = :horaLiquidacion"),
    @NamedQuery(name = "TbLiquidacionDiaria.findByIdProvincia", query = "SELECT t FROM TbLiquidacionDiaria t WHERE t.idProvincia = :idProvincia"),
    @NamedQuery(name = "TbLiquidacionDiaria.findByIdDistrito", query = "SELECT t FROM TbLiquidacionDiaria t WHERE t.idDistrito = :idDistrito")})
public class TbLiquidacionDiaria implements Serializable {

    private static final long serialVersionUID = 1L;
    @Id
    @Basic(optional = false)
    @NotNull
    @Column(name = "id_liquidacion")
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "myGeneradorTbLiquidacionDiaria")
    @SequenceGenerator(name = "myGeneradorTbLiquidacionDiaria", sequenceName = "se_corr_liquidacion_diaria", allocationSize = 1)
    private Long idLiquidacion;
    @Basic(optional = false)
    @NotNull
    @Size(min = 1, max = 8)
    @Column(name = "id_usuario")
    private String idUsuario;
    @Basic(optional = false)
    @NotNull
    @Column(name = "fecha_liquidacion")
    @Temporal(TemporalType.DATE)
    private Date fechaLiquidacion;
    @Basic(optional = false)
    @NotNull
    @Column(name = "hora_liquidacion")
    @Temporal(TemporalType.TIME)
    private Date horaLiquidacion;
    @Basic(optional = false)
    @NotNull
    @Column(name = "id_provincia")
    private int idProvincia;
    @Basic(optional = false)
    @NotNull
    @Column(name = "id_distrito")
    private int idDistrito;
    @OneToMany(cascade = CascadeType.ALL, mappedBy = "tbLiquidacionDiaria")
    private Collection<TbLiquidacionDiariaDetalle> tbLiquidacionDiariaDetalleCollection;

    public TbLiquidacionDiaria() {
    }

    public TbLiquidacionDiaria(Long idLiquidacion) {
        this.idLiquidacion = idLiquidacion;
    }

    public TbLiquidacionDiaria(Long idLiquidacion, String idUsuario, Date fechaLiquidacion, Date horaLiquidacion, int idProvincia, int idDistrito) {
        this.idLiquidacion = idLiquidacion;
        this.idUsuario = idUsuario;
        this.fechaLiquidacion = fechaLiquidacion;
        this.horaLiquidacion = horaLiquidacion;
        this.idProvincia = idProvincia;
        this.idDistrito = idDistrito;
    }

    public Long getIdLiquidacion() {
        return idLiquidacion;
    }

    public void setIdLiquidacion(Long idLiquidacion) {
        this.idLiquidacion = idLiquidacion;
    }

    public String getIdUsuario() {
        return idUsuario;
    }

    public void setIdUsuario(String idUsuario) {
        this.idUsuario = idUsuario;
    }

    public Date getFechaLiquidacion() {
        return fechaLiquidacion;
    }

    public void setFechaLiquidacion(Date fechaLiquidacion) {
        this.fechaLiquidacion = fechaLiquidacion;
    }

    public Date getHoraLiquidacion() {
        return horaLiquidacion;
    }

    public void setHoraLiquidacion(Date horaLiquidacion) {
        this.horaLiquidacion = horaLiquidacion;
    }

    public int getIdProvincia() {
        return idProvincia;
    }

    public void setIdProvincia(int idProvincia) {
        this.idProvincia = idProvincia;
    }

    public int getIdDistrito() {
        return idDistrito;
    }

    public void setIdDistrito(int idDistrito) {
        this.idDistrito = idDistrito;
    }

    @XmlTransient
    public Collection<TbLiquidacionDiariaDetalle> getTbLiquidacionDiariaDetalleCollection() {
        return tbLiquidacionDiariaDetalleCollection;
    }

    public void setTbLiquidacionDiariaDetalleCollection(Collection<TbLiquidacionDiariaDetalle> tbLiquidacionDiariaDetalleCollection) {
        this.tbLiquidacionDiariaDetalleCollection = tbLiquidacionDiariaDetalleCollection;
    }

    @Override
    public int hashCode() {
        int hash = 0;
        hash += (idLiquidacion != null ? idLiquidacion.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof TbLiquidacionDiaria)) {
            return false;
        }
        TbLiquidacionDiaria other = (TbLiquidacionDiaria) object;
        if ((this.idLiquidacion == null && other.idLiquidacion != null) || (this.idLiquidacion != null && !this.idLiquidacion.equals(other.idLiquidacion))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "TbLiquidacionDiaria{" + "idLiquidacion=" + idLiquidacion + ", idUsuario=" + idUsuario + ", fechaLiquidacion=" + fechaLiquidacion + ", horaLiquidacion=" + horaLiquidacion + ", idProvincia=" + idProvincia + ", idDistrito=" + idDistrito + ", tbLiquidacionDiariaDetalleCollection=" + tbLiquidacionDiariaDetalleCollection + '}';
    }

    
}
