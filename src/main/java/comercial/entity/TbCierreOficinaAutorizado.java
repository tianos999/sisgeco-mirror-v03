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
@Table(name = "tb_cierre_oficina_autorizado")
@XmlRootElement
@NamedQueries({
    @NamedQuery(name = "TbCierreOficinaAutorizado.findAll", query = "SELECT t FROM TbCierreOficinaAutorizado t"),
    @NamedQuery(name = "TbCierreOficinaAutorizado.findByIdCorrCierreOficinaAutorizado", query = "SELECT t FROM TbCierreOficinaAutorizado t WHERE t.idCorrCierreOficinaAutorizado = :idCorrCierreOficinaAutorizado"),
    @NamedQuery(name = "TbCierreOficinaAutorizado.findByDniSupervisorAdmin", query = "SELECT t FROM TbCierreOficinaAutorizado t WHERE t.dniSupervisorAdmin = :dniSupervisorAdmin"),
    @NamedQuery(name = "TbCierreOficinaAutorizado.findByIdCorrOficinaRecaudacion", query = "SELECT t FROM TbCierreOficinaAutorizado t WHERE t.idCorrOficinaRecaudacion = :idCorrOficinaRecaudacion"),
    @NamedQuery(name = "TbCierreOficinaAutorizado.findByDniSupervisorCierre", query = "SELECT t FROM TbCierreOficinaAutorizado t WHERE t.dniSupervisorCierre = :dniSupervisorCierre"),
    @NamedQuery(name = "TbCierreOficinaAutorizado.findByFechaAutorizada", query = "SELECT t FROM TbCierreOficinaAutorizado t WHERE t.fechaAutorizada = :fechaAutorizada"),
    @NamedQuery(name = "TbCierreOficinaAutorizado.findByFlagPendiente", query = "SELECT t FROM TbCierreOficinaAutorizado t WHERE t.flagPendiente = :flagPendiente"),
    @NamedQuery(name = "TbCierreOficinaAutorizado.findByFechaAutorizacion", query = "SELECT t FROM TbCierreOficinaAutorizado t WHERE t.fechaAutorizacion = :fechaAutorizacion"),
    @NamedQuery(name = "TbCierreOficinaAutorizado.findByFechaCierre", query = "SELECT t FROM TbCierreOficinaAutorizado t WHERE t.fechaCierre = :fechaCierre")})
public class TbCierreOficinaAutorizado implements Serializable {

    private static final long serialVersionUID = 1L;
    @Id
    @Basic(optional = false)
    @NotNull
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "myGeneradorTbCierreOficinaAutorizado")
    @SequenceGenerator(name = "myGeneradorTbCierreOficinaAutorizado", sequenceName = "tb_cierre_oficina_autorizado_id_corr_cierre_oficina_autorizad_s", allocationSize = 1)
    @Column(name = "id_corr_cierre_oficina_autorizado")
    private Long idCorrCierreOficinaAutorizado;
    @Basic(optional = false)
    @Column(name = "dni_supervisor_admin")
    private String dniSupervisorAdmin;
    @Basic(optional = false)
    @Column(name = "id_corr_oficina_recaudacion")
    private long idCorrOficinaRecaudacion;
    @Column(name = "dni_supervisor_cierre")
    private String dniSupervisorCierre;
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

    public TbCierreOficinaAutorizado() {
    }

    public TbCierreOficinaAutorizado(Long idCorrCierreOficinaAutorizado) {
        this.idCorrCierreOficinaAutorizado = idCorrCierreOficinaAutorizado;
    }

    public TbCierreOficinaAutorizado(Long idCorrCierreOficinaAutorizado, String dniSupervisorAdmin, long idCorrOficinaRecaudacion, String dniSupervisorCierre, Date fechaAutorizada, boolean flagPendiente, Date fechaAutorizacion) {
        this.idCorrCierreOficinaAutorizado = idCorrCierreOficinaAutorizado;
        this.dniSupervisorAdmin = dniSupervisorAdmin;
        this.idCorrOficinaRecaudacion = idCorrOficinaRecaudacion;
        this.dniSupervisorCierre = dniSupervisorCierre;
        this.fechaAutorizada = fechaAutorizada;
        this.flagPendiente = flagPendiente;
        this.fechaAutorizacion = fechaAutorizacion;
    }

    public Long getIdCorrCierreOficinaAutorizado() {
        return idCorrCierreOficinaAutorizado;
    }

    public void setIdCorrCierreOficinaAutorizado(Long idCorrCierreOficinaAutorizado) {
        this.idCorrCierreOficinaAutorizado = idCorrCierreOficinaAutorizado;
    }

    public String getDniSupervisorAdmin() {
        return dniSupervisorAdmin;
    }

    public void setDniSupervisorAdmin(String dniSupervisorAdmin) {
        this.dniSupervisorAdmin = dniSupervisorAdmin;
    }

    public long getIdCorrOficinaRecaudacion() {
        return idCorrOficinaRecaudacion;
    }

    public void setIdCorrOficinaRecaudacion(long idCorrOficinaRecaudacion) {
        this.idCorrOficinaRecaudacion = idCorrOficinaRecaudacion;
    }

    public String getDniSupervisorCierre() {
        return dniSupervisorCierre;
    }

    public void setDniSupervisorCierre(String dniSupervisorCierre) {
        this.dniSupervisorCierre = dniSupervisorCierre;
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
        hash += (idCorrCierreOficinaAutorizado != null ? idCorrCierreOficinaAutorizado.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof TbCierreOficinaAutorizado)) {
            return false;
        }
        TbCierreOficinaAutorizado other = (TbCierreOficinaAutorizado) object;
        if ((this.idCorrCierreOficinaAutorizado == null && other.idCorrCierreOficinaAutorizado != null) || (this.idCorrCierreOficinaAutorizado != null && !this.idCorrCierreOficinaAutorizado.equals(other.idCorrCierreOficinaAutorizado))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "comercial.entity.TbCierreOficinaAutorizado[ idCorrCierreOficinaAutorizado=" + idCorrCierreOficinaAutorizado + " ]";
    }
}
