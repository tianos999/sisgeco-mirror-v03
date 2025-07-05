/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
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
import javax.xml.bind.annotation.XmlRootElement;

/**
 *
 * @author jacos
 */
@Entity
@Table(name = "tb_reapertura_cajero_autorizado")
@XmlRootElement
@NamedQueries({
    @NamedQuery(name = "TbReaperturaCajeroAutorizado.findAll", query = "SELECT t FROM TbReaperturaCajeroAutorizado t"),
    @NamedQuery(name = "TbReaperturaCajeroAutorizado.findByIdCorrReaperturaCajeroAutorizado", query = "SELECT t FROM TbReaperturaCajeroAutorizado t WHERE t.idCorrReaperturaCajeroAutorizado = :idCorrReaperturaCajeroAutorizado"),
    @NamedQuery(name = "TbReaperturaCajeroAutorizado.findByDniSupervisor", query = "SELECT t FROM TbReaperturaCajeroAutorizado t WHERE t.dniSupervisor = :dniSupervisor"),
    @NamedQuery(name = "TbReaperturaCajeroAutorizado.findByDniRecaudador", query = "SELECT t FROM TbReaperturaCajeroAutorizado t WHERE t.dniRecaudador = :dniRecaudador"),
    @NamedQuery(name = "TbReaperturaCajeroAutorizado.findByFechaAutorizadaReaperturaCaja", query = "SELECT t FROM TbReaperturaCajeroAutorizado t WHERE t.fechaAutorizadaReaperturaCaja = :fechaAutorizadaReaperturaCaja"),
    @NamedQuery(name = "TbReaperturaCajeroAutorizado.findByFlagPendiente", query = "SELECT t FROM TbReaperturaCajeroAutorizado t WHERE t.flagPendiente = :flagPendiente"),
    @NamedQuery(name = "TbReaperturaCajeroAutorizado.findByFechaAutorizacion", query = "SELECT t FROM TbReaperturaCajeroAutorizado t WHERE t.fechaAutorizacion = :fechaAutorizacion"),
    @NamedQuery(name = "TbReaperturaCajeroAutorizado.findByFechaUsoReaperturaCaja", query = "SELECT t FROM TbReaperturaCajeroAutorizado t WHERE t.fechaUsoReaperturaCaja = :fechaUsoReaperturaCaja")})
public class TbReaperturaCajeroAutorizado implements Serializable {

    private static final long serialVersionUID = 1L;
    @Id
    @Basic(optional = false)
    @Column(name = "id_corr_reapertura_cajero_autorizado")
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "myGeneradorTbReaperturaCajeroAutorizado")
    @SequenceGenerator(name = "myGeneradorTbReaperturaCajeroAutorizado", sequenceName = "tb_reapertura_cajero_autoriza_id_corr_reapertura_cajero_aut_seq", allocationSize = 1)
    private Long idCorrReaperturaCajeroAutorizado;
    @Basic(optional = false)
    @Column(name = "dni_supervisor")
    private String dniSupervisor;
    @Basic(optional = false)
    @Column(name = "dni_recaudador")
    private String dniRecaudador;
    @Basic(optional = false)
    @Column(name = "fecha_autorizada_reapertura_caja")
    @Temporal(TemporalType.DATE)
    private Date fechaAutorizadaReaperturaCaja;
    @Basic(optional = false)
    @Column(name = "flag_pendiente")
    private boolean flagPendiente;
    @Basic(optional = false)
    @Column(name = "fecha_autorizacion")
    @Temporal(TemporalType.TIMESTAMP)
    private Date fechaAutorizacion;
    @Column(name = "fecha_uso_reapertura_caja")
    @Temporal(TemporalType.TIMESTAMP)
    private Date fechaUsoReaperturaCaja;

    public TbReaperturaCajeroAutorizado() {
    }

    public TbReaperturaCajeroAutorizado(Long idCorrReaperturaCajeroAutorizado) {
        this.idCorrReaperturaCajeroAutorizado = idCorrReaperturaCajeroAutorizado;
    }

    public TbReaperturaCajeroAutorizado(Long idCorrReaperturaCajeroAutorizado, String dniSupervisor, String dniRecaudador, Date fechaAutorizadaReaperturaCaja, boolean flagPendiente, Date fechaAutorizacion) {
        this.idCorrReaperturaCajeroAutorizado = idCorrReaperturaCajeroAutorizado;
        this.dniSupervisor = dniSupervisor;
        this.dniRecaudador = dniRecaudador;
        this.fechaAutorizadaReaperturaCaja = fechaAutorizadaReaperturaCaja;
        this.flagPendiente = flagPendiente;
        this.fechaAutorizacion = fechaAutorizacion;
    }

    public Long getIdCorrReaperturaCajeroAutorizado() {
        return idCorrReaperturaCajeroAutorizado;
    }

    public void setIdCorrReaperturaCajeroAutorizado(Long idCorrReaperturaCajeroAutorizado) {
        this.idCorrReaperturaCajeroAutorizado = idCorrReaperturaCajeroAutorizado;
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

    public Date getFechaAutorizadaReaperturaCaja() {
        return fechaAutorizadaReaperturaCaja;
    }

    public void setFechaAutorizadaReaperturaCaja(Date fechaAutorizadaReaperturaCaja) {
        this.fechaAutorizadaReaperturaCaja = fechaAutorizadaReaperturaCaja;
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

    public Date getFechaUsoReaperturaCaja() {
        return fechaUsoReaperturaCaja;
    }

    public void setFechaUsoReaperturaCaja(Date fechaUsoReaperturaCaja) {
        this.fechaUsoReaperturaCaja = fechaUsoReaperturaCaja;
    }

    @Override
    public int hashCode() {
        int hash = 0;
        hash += (idCorrReaperturaCajeroAutorizado != null ? idCorrReaperturaCajeroAutorizado.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof TbReaperturaCajeroAutorizado)) {
            return false;
        }
        TbReaperturaCajeroAutorizado other = (TbReaperturaCajeroAutorizado) object;
        if ((this.idCorrReaperturaCajeroAutorizado == null && other.idCorrReaperturaCajeroAutorizado != null) || (this.idCorrReaperturaCajeroAutorizado != null && !this.idCorrReaperturaCajeroAutorizado.equals(other.idCorrReaperturaCajeroAutorizado))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "comercial.entity.TbReaperturaCajeroAutorizado[ idCorrReaperturaCajeroAutorizado=" + idCorrReaperturaCajeroAutorizado + " ]";
    }
    
}
