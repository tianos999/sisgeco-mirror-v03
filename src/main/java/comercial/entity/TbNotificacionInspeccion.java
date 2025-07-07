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
import jakarta.persistence.SequenceGenerator;
import jakarta.persistence.Table;
import jakarta.persistence.Temporal;
import jakarta.persistence.TemporalType;
import javax.xml.bind.annotation.XmlRootElement;

/**
 *
 * @author pablojesus
 */
@Entity
@Table(name = "tb_notificacion_inspeccion")
@XmlRootElement
@NamedQueries({
    @NamedQuery(name = "TbNotificacionInspeccion.findAll", query = "SELECT t FROM TbNotificacionInspeccion t"),
    @NamedQuery(name = "TbNotificacionInspeccion.findByIdCorrNotificacionInspeccion", query = "SELECT t FROM TbNotificacionInspeccion t WHERE t.idCorrNotificacionInspeccion = :idCorrNotificacionInspeccion"),
    @NamedQuery(name = "TbNotificacionInspeccion.findByHoraInspeccion", query = "SELECT t FROM TbNotificacionInspeccion t WHERE t.horaInspeccion = :horaInspeccion"),
    @NamedQuery(name = "TbNotificacionInspeccion.findByPeriodoMes", query = "SELECT t FROM TbNotificacionInspeccion t WHERE t.periodoMes = :periodoMes"),
    @NamedQuery(name = "TbNotificacionInspeccion.findByIdUsuario", query = "SELECT t FROM TbNotificacionInspeccion t WHERE t.idUsuario = :idUsuario"),
    @NamedQuery(name = "TbNotificacionInspeccion.findByFechaInspeccion", query = "SELECT t FROM TbNotificacionInspeccion t WHERE t.fechaInspeccion = :fechaInspeccion"),
    @NamedQuery(name = "TbNotificacionInspeccion.findByFechaEmision", query = "SELECT t FROM TbNotificacionInspeccion t WHERE t.fechaEmision = :fechaEmision"),
    @NamedQuery(name = "TbNotificacionInspeccion.findByNumHistoricoLectura", query = "SELECT t FROM TbNotificacionInspeccion t WHERE t.numHistoricoLectura = :numHistoricoLectura")})
public class TbNotificacionInspeccion implements Serializable {

    private static final long serialVersionUID = 1L;
    @Id
    @Basic(optional = false)
    @Column(name = "id_corr_notificacion_inspeccion")
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "myGeneradorTbNotificacion")
    @SequenceGenerator(name = "myGeneradorTbNotificacion", sequenceName = "se_corr_notificacion_inspeccion", allocationSize = 1)
    private Long idCorrNotificacionInspeccion;
    @Column(name = "hora_inspeccion")
    @Temporal(TemporalType.TIME)
    private Date horaInspeccion;
    @Basic(optional = false)
    @Column(name = "periodo_mes")
    private String periodoMes;
    @Basic(optional = false)
    @Column(name = "id_usuario")
    private String idUsuario;
    @Basic(optional = false)
    @Column(name = "fecha_inspeccion")
    @Temporal(TemporalType.DATE)
    private Date fechaInspeccion;
    @Basic(optional = false)
    @Column(name = "fecha_emision")
    @Temporal(TemporalType.DATE)
    private Date fechaEmision;
    @Column(name = "flag_inspeccion_ejecutada")
    private Boolean flagInspeccionEjecutada;
    @Column(name = "flag_exiten_fugas")
    private Boolean flagExitenFugas;
    @Column(name = "flag_eps_culpable_inspeccion_no_ejecutada")
    private Boolean flagEpsCulpableInspeccionNoEjecutada;
    @JoinColumn(name = "num_inscripcion", referencedColumnName = "num_inscripcion")
    @ManyToOne(optional = false)
    private TbSuministro tbSuministro;
    @Basic(optional = false)
    @Column(name = "num_historico_lectura")
    private Long numHistoricoLectura;

    public TbNotificacionInspeccion() {
    }

    public TbNotificacionInspeccion(Long idCorrNotificacionInspeccion) {
        this.idCorrNotificacionInspeccion = idCorrNotificacionInspeccion;
    }

    public TbNotificacionInspeccion(Long idCorrNotificacionInspeccion, Date horaInspeccion, String periodoMes, String idUsuario, Date fechaInspeccion, Date fechaEmision, TbSuministro tbSuministro) {
        this.idCorrNotificacionInspeccion = idCorrNotificacionInspeccion;
        this.horaInspeccion = horaInspeccion;
        this.periodoMes = periodoMes;
        this.idUsuario = idUsuario;
        this.fechaInspeccion = fechaInspeccion;
        this.fechaEmision = fechaEmision;
        this.tbSuministro = tbSuministro;
    }

    public Long getNumHistoricoLectura() {
        return numHistoricoLectura;
    }

    public void setNumHistoricoLectura(Long numHistoricoLectura) {
        this.numHistoricoLectura = numHistoricoLectura;
    }

    public Boolean getFlagEpsCulpableInspeccionNoEjecutada() {
        return flagEpsCulpableInspeccionNoEjecutada;
    }

    public void setFlagEpsCulpableInspeccionNoEjecutada(Boolean flagEpsCulpableInspeccionNoEjecutada) {
        this.flagEpsCulpableInspeccionNoEjecutada = flagEpsCulpableInspeccionNoEjecutada;
    }

    public Boolean getFlagExitenFugas() {
        return flagExitenFugas;
    }

    public void setFlagExitenFugas(Boolean flagExitenFugas) {
        this.flagExitenFugas = flagExitenFugas;
    }

    public Boolean getFlagInspeccionEjecutada() {
        return flagInspeccionEjecutada;
    }

    public void setFlagInspeccionEjecutada(Boolean flagInspeccionEjecutada) {
        this.flagInspeccionEjecutada = flagInspeccionEjecutada;
    }

    public Long getIdCorrNotificacionInspeccion() {
        return idCorrNotificacionInspeccion;
    }

    public void setIdCorrNotificacionInspeccion(Long idCorrNotificacionInspeccion) {
        this.idCorrNotificacionInspeccion = idCorrNotificacionInspeccion;
    }

    public Date getHoraInspeccion() {
        return horaInspeccion;
    }

    public void setHoraInspeccion(Date horaInspeccion) {
        this.horaInspeccion = horaInspeccion;
    }

    public String getPeriodoMes() {
        return periodoMes;
    }

    public void setPeriodoMes(String periodoMes) {
        this.periodoMes = periodoMes;
    }

    public String getIdUsuario() {
        return idUsuario;
    }

    public void setIdUsuario(String idUsuario) {
        this.idUsuario = idUsuario;
    }

    public Date getFechaInspeccion() {
        return fechaInspeccion;
    }

    public void setFechaInspeccion(Date fechaInspeccion) {
        this.fechaInspeccion = fechaInspeccion;
    }

    public Date getFechaEmision() {
        return fechaEmision;
    }

    public void setFechaEmision(Date fechaEmision) {
        this.fechaEmision = fechaEmision;
    }

    public TbSuministro getTbSuministro() {
        return tbSuministro;
    }

    public void setTbSuministro(TbSuministro tbSuministro) {
        this.tbSuministro = tbSuministro;
    }

    @Override
    public int hashCode() {
        int hash = 0;
        hash += (idCorrNotificacionInspeccion != null ? idCorrNotificacionInspeccion.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof TbNotificacionInspeccion)) {
            return false;
        }
        TbNotificacionInspeccion other = (TbNotificacionInspeccion) object;
        if ((this.idCorrNotificacionInspeccion == null && other.idCorrNotificacionInspeccion != null) || (this.idCorrNotificacionInspeccion != null && !this.idCorrNotificacionInspeccion.equals(other.idCorrNotificacionInspeccion))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "comercial.entity.TbNotificacionInspeccion[ idCorrNotificacionInspeccion=" + idCorrNotificacionInspeccion + " ]";
    }
}
