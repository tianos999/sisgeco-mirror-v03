/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package comercial.entity;

import java.io.Serializable;
import java.math.BigDecimal;
import java.math.BigInteger;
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
 * @author Matrix
 */
@Entity
@Table(name = "tb_recaudacion_movimientos")
@XmlRootElement
@NamedQueries({
    @NamedQuery(name = "TbRecaudacionMovimientos.findAll", query = "SELECT t FROM TbRecaudacionMovimientos t"),
    @NamedQuery(name = "TbRecaudacionMovimientos.findByIdCorrRecmov", query = "SELECT t FROM TbRecaudacionMovimientos t WHERE t.idCorrRecmov = :idCorrRecmov"),
    @NamedQuery(name = "TbRecaudacionMovimientos.findByIdCorrTicket", query = "SELECT t FROM TbRecaudacionMovimientos t WHERE t.idCorrTicket = :idCorrTicket"),
    @NamedQuery(name = "TbRecaudacionMovimientos.findByIdMovimientoRecaudacionT", query = "SELECT t FROM TbRecaudacionMovimientos t WHERE t.idMovimientoRecaudacionT = :idMovimientoRecaudacionT"),
    @NamedQuery(name = "TbRecaudacionMovimientos.findByDniRecaudador", query = "SELECT t FROM TbRecaudacionMovimientos t WHERE t.dniRecaudador = :dniRecaudador"),
    @NamedQuery(name = "TbRecaudacionMovimientos.findByIdUsuario", query = "SELECT t FROM TbRecaudacionMovimientos t WHERE t.idUsuario = :idUsuario"),
    @NamedQuery(name = "TbRecaudacionMovimientos.findByFechaMovimiento", query = "SELECT t FROM TbRecaudacionMovimientos t WHERE t.fechaMovimiento = :fechaMovimiento"),
    @NamedQuery(name = "TbRecaudacionMovimientos.findByObservaciones", query = "SELECT t FROM TbRecaudacionMovimientos t WHERE t.observaciones = :observaciones"),
    @NamedQuery(name = "TbRecaudacionMovimientos.findByMontoTicket", query = "SELECT t FROM TbRecaudacionMovimientos t WHERE t.montoTicket = :montoTicket"),
    @NamedQuery(name = "TbRecaudacionMovimientos.findByNumInscripcion", query = "SELECT t FROM TbRecaudacionMovimientos t WHERE t.numInscripcion = :numInscripcion")})
public class TbRecaudacionMovimientos implements Serializable {
    private static final long serialVersionUID = 1L;
    @Id
    @Basic(optional = false)
    @Column(name = "id_corr_recmov")
    @GeneratedValue(strategy = GenerationType.SEQUENCE,generator="myGeneradorTbRecaudacionMovimientos")
    @SequenceGenerator(name="myGeneradorTbRecaudacionMovimientos", sequenceName="se_corr_recmov",allocationSize=1)
    private Long idCorrRecmov;
    @Basic(optional = false)
    @Column(name = "id_corr_ticket")
    private Long idCorrTicket;
    @Basic(optional = false)
    @Column(name = "id_movimiento_recaudacion_t")
    private String idMovimientoRecaudacionT;
    @Basic(optional = false)
    @Column(name = "dni_recaudador")
    private String dniRecaudador;
    @Basic(optional = false)
    @Column(name = "id_usuario")
    private String idUsuario;
    @Basic(optional = false)
    @Column(name = "fecha_movimiento")
    @Temporal(TemporalType.TIMESTAMP)
    private Date fechaMovimiento;
    @Basic(optional = false)
    @Column(name = "observaciones")
    private String observaciones;
    // @Max(value=?)  @Min(value=?)//if you know range of your decimal fields consider using these annotations to enforce field validation
    @Basic(optional = false)
    @Column(name = "monto_ticket")
    private BigDecimal montoTicket;
    @Column(name = "num_inscripcion")
    private Long numInscripcion;
    @Column(name = "motivo_movimiento")
    private String motivoMovimiento;

    public TbRecaudacionMovimientos() {
    }

    public TbRecaudacionMovimientos(Long idCorrRecmov) {
        this.idCorrRecmov = idCorrRecmov;
    }

    public TbRecaudacionMovimientos(Long idCorrRecmov, Long idCorrTicket, String idMovimientoRecaudacionT, String dniRecaudador, String idUsuario, Date fechaMovimiento, String observaciones, BigDecimal montoTicket) {
        this.idCorrRecmov = idCorrRecmov;
        this.idCorrTicket = idCorrTicket;
        this.idMovimientoRecaudacionT = idMovimientoRecaudacionT;
        this.dniRecaudador = dniRecaudador;
        this.idUsuario = idUsuario;
        this.fechaMovimiento = fechaMovimiento;
        this.observaciones = observaciones;
        this.montoTicket = montoTicket;
    }

    public Long getIdCorrRecmov() {
        return idCorrRecmov;
    }

    public void setIdCorrRecmov(Long idCorrRecmov) {
        this.idCorrRecmov = idCorrRecmov;
    }

    public Long getIdCorrTicket() {
        return idCorrTicket;
    }

    public void setIdCorrTicket(Long idCorrTicket) {
        this.idCorrTicket = idCorrTicket;
    }

    public String getIdMovimientoRecaudacionT() {
        return idMovimientoRecaudacionT;
    }

    public void setIdMovimientoRecaudacionT(String idMovimientoRecaudacionT) {
        this.idMovimientoRecaudacionT = idMovimientoRecaudacionT;
    }

    public String getDniRecaudador() {
        return dniRecaudador;
    }

    public void setDniRecaudador(String dniRecaudador) {
        this.dniRecaudador = dniRecaudador;
    }

    public String getIdUsuario() {
        return idUsuario;
    }

    public void setIdUsuario(String idUsuario) {
        this.idUsuario = idUsuario;
    }

    public Date getFechaMovimiento() {
        return fechaMovimiento;
    }

    public void setFechaMovimiento(Date fechaMovimiento) {
        this.fechaMovimiento = fechaMovimiento;
    }

    public String getObservaciones() {
        return observaciones;
    }

    public void setObservaciones(String observaciones) {
        this.observaciones = observaciones;
    }

    public BigDecimal getMontoTicket() {
        return montoTicket;
    }

    public void setMontoTicket(BigDecimal montoTicket) {
        this.montoTicket = montoTicket;
    }

    public Long getNumInscripcion() {
        return numInscripcion;
    }

    public void setNumInscripcion(Long numInscripcion) {
        this.numInscripcion = numInscripcion;
    }

    public String getMotivoMovimiento() {
        return motivoMovimiento;
    }

    public void setMotivoMovimiento(String motivoMovimiento) {
        this.motivoMovimiento = motivoMovimiento;
    }

    @Override
    public int hashCode() {
        int hash = 0;
        hash += (idCorrRecmov != null ? idCorrRecmov.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof TbRecaudacionMovimientos)) {
            return false;
        }
        TbRecaudacionMovimientos other = (TbRecaudacionMovimientos) object;
        if ((this.idCorrRecmov == null && other.idCorrRecmov != null) || (this.idCorrRecmov != null && !this.idCorrRecmov.equals(other.idCorrRecmov))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "sisgecopruebas.TbRecaudacionMovimientos[ idCorrRecmov=" + idCorrRecmov + " ]";
    }
    
}
