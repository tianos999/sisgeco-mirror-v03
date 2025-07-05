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
import jakarta.persistence.NamedQueries;
import jakarta.persistence.NamedQuery;
import jakarta.persistence.SequenceGenerator;
import jakarta.persistence.Table;
import jakarta.persistence.Temporal;
import jakarta.persistence.TemporalType;
import jakarta.validation.constraints.NotNull;
import javax.xml.bind.annotation.XmlRootElement;

/**
 *
 * @author pablojesus
 */
@Entity
@Table(name = "tb_cierre_cajero_autorizado")
@XmlRootElement
@NamedQueries({
    @NamedQuery(name = "TbCierreCajeroAutorizado.findAll", query = "SELECT t FROM TbCierreCajeroAutorizado t"),
    @NamedQuery(name = "TbCierreCajeroAutorizado.findByIdCorrCierreCajeroAutorizado", query = "SELECT t FROM TbCierreCajeroAutorizado t WHERE t.idCorrCierreCajeroAutorizado = :idCorrCierreCajeroAutorizado"),
    @NamedQuery(name = "TbCierreCajeroAutorizado.findByDniSupervisor", query = "SELECT t FROM TbCierreCajeroAutorizado t WHERE t.dniSupervisor = :dniSupervisor"),
    @NamedQuery(name = "TbCierreCajeroAutorizado.findByDniRecaudador", query = "SELECT t FROM TbCierreCajeroAutorizado t WHERE t.dniRecaudador = :dniRecaudador"),
    @NamedQuery(name = "TbCierreCajeroAutorizado.findByFechaAutorizada", query = "SELECT t FROM TbCierreCajeroAutorizado t WHERE t.fechaAutorizada = :fechaAutorizada"),
    @NamedQuery(name = "TbCierreCajeroAutorizado.findByFlagPendiente", query = "SELECT t FROM TbCierreCajeroAutorizado t WHERE t.flagPendiente = :flagPendiente"),
    @NamedQuery(name = "TbCierreCajeroAutorizado.findByFechaAutorizacion", query = "SELECT t FROM TbCierreCajeroAutorizado t WHERE t.fechaAutorizacion = :fechaAutorizacion"),
    @NamedQuery(name = "TbCierreCajeroAutorizado.findByFechaCierre", query = "SELECT t FROM TbCierreCajeroAutorizado t WHERE t.fechaCierre = :fechaCierre")})
public class TbCierreCajeroAutorizado implements Serializable {
    private static final long serialVersionUID = 1L;
    @Id
    @Basic(optional = false)
    @NotNull
    @Column(name = "id_corr_cierre_cajero_autorizado")
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "myGeneradorTbCierreCajeroAutorizado")
    @SequenceGenerator(name = "myGeneradorTbCierreCajeroAutorizado", sequenceName = "tb_cierre_cajero_autorizado_id_corr_cierre_cajero_autorizad_seq", allocationSize = 1)    
    private Long idCorrCierreCajeroAutorizado;
    @Basic(optional = false)
    @Column(name = "dni_supervisor")
    private String dniSupervisor;
    @Basic(optional = false)
    @Column(name = "dni_recaudador")
    private String dniRecaudador;
    @Basic(optional = false)
    @Column(name = "fecha_autorizada")
    @Temporal(TemporalType.DATE)
    private Date fechaAutorizada;
    @Basic(optional = false)
    @Column(name = "flag_pendiente")
    private boolean flagPendiente;
    @Basic(optional = false)
    @Column(name = "fecha_autorizacion")
    @Temporal(TemporalType.TIMESTAMP)
    private Date fechaAutorizacion;    
    @Column(name = "fecha_cierre")
    @Temporal(TemporalType.TIMESTAMP)
    private Date fechaCierre;

    public TbCierreCajeroAutorizado() {
    }

    public TbCierreCajeroAutorizado(Long idCorrCierreCajeroAutorizado) {
        this.idCorrCierreCajeroAutorizado = idCorrCierreCajeroAutorizado;
    }

    public TbCierreCajeroAutorizado(Long idCorrCierreCajeroAutorizado, String dniSupervisor, String dniRecaudador, Date fechaAutorizada, boolean flagPendiente, Date fechaAutorizacion, Date fechaCierre) {
        this.idCorrCierreCajeroAutorizado = idCorrCierreCajeroAutorizado;
        this.dniSupervisor = dniSupervisor;
        this.dniRecaudador = dniRecaudador;
        this.fechaAutorizada = fechaAutorizada;
        this.flagPendiente = flagPendiente;
        this.fechaAutorizacion = fechaAutorizacion;
        this.fechaCierre = fechaCierre;
    }

    public Long getIdCorrCierreCajeroAutorizado() {
        return idCorrCierreCajeroAutorizado;
    }

    public void setIdCorrCierreCajeroAutorizado(Long idCorrCierreCajeroAutorizado) {
        this.idCorrCierreCajeroAutorizado = idCorrCierreCajeroAutorizado;
    }

    public String getDniSupervisor() {
        return dniSupervisor;
    }

    public void setDniSupervisor(String dniSupervisor) {
        this.dniSupervisor = dniSupervisor;
    }

    public String getDniRecaudador() {
        return dniRecaudador;
    }

    public void setDniRecaudador(String dniRecaudador) {
        this.dniRecaudador = dniRecaudador;
    }

    public Date getFechaAutorizada() {
        return fechaAutorizada;
    }

    public void setFechaAutorizada(Date fechaAutorizada) {
        this.fechaAutorizada = fechaAutorizada;
    }

    public boolean getFlagPendiente() {
        return flagPendiente;
    }

    public void setFlagPendiente(boolean flagPendiente) {
        this.flagPendiente = flagPendiente;
    }

    public Date getFechaAutorizacion() {
        return fechaAutorizacion;
    }

    public void setFechaAutorizacion(Date fechaAutorizacion) {
        this.fechaAutorizacion = fechaAutorizacion;
    }

    public Date getFechaCierre() {
        return fechaCierre;
    }

    public void setFechaCierre(Date fechaCierre) {
        this.fechaCierre = fechaCierre;
    }

    @Override
    public int hashCode() {
        int hash = 0;
        hash += (idCorrCierreCajeroAutorizado != null ? idCorrCierreCajeroAutorizado.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof TbCierreCajeroAutorizado)) {
            return false;
        }
        TbCierreCajeroAutorizado other = (TbCierreCajeroAutorizado) object;
        if ((this.idCorrCierreCajeroAutorizado == null && other.idCorrCierreCajeroAutorizado != null) || (this.idCorrCierreCajeroAutorizado != null && !this.idCorrCierreCajeroAutorizado.equals(other.idCorrCierreCajeroAutorizado))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "comercial.entity.TbCierreCajeroAutorizado[ idCorrCierreCajeroAutorizado=" + idCorrCierreCajeroAutorizado + " ]";
    }
    
}
