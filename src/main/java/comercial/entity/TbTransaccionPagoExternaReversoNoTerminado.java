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
 * @author jacostap
 */
@Entity
@Table(name = "tb_transaccion_pago_externa_reverso_no_terminado")
@XmlRootElement
@NamedQueries({
    @NamedQuery(name = "TbTransaccionPagoExternaReversoNoTerminado.findAll", query = "SELECT t FROM TbTransaccionPagoExternaReversoNoTerminado t"),
    @NamedQuery(name = "TbTransaccionPagoExternaReversoNoTerminado.findByIdTransaccionPagoExterna", query = "SELECT t FROM TbTransaccionPagoExternaReversoNoTerminado t WHERE t.idTransaccionPagoExterna = :idTransaccionPagoExterna"),
    @NamedQuery(name = "TbTransaccionPagoExternaReversoNoTerminado.findByFechaRegistro", query = "SELECT t FROM TbTransaccionPagoExternaReversoNoTerminado t WHERE t.fechaRegistro = :fechaRegistro"),
    @NamedQuery(name = "TbTransaccionPagoExternaReversoNoTerminado.findByHoraRegistro", query = "SELECT t FROM TbTransaccionPagoExternaReversoNoTerminado t WHERE t.horaRegistro = :horaRegistro"),
    @NamedQuery(name = "TbTransaccionPagoExternaReversoNoTerminado.findByDniUsuarioReverso", query = "SELECT t FROM TbTransaccionPagoExternaReversoNoTerminado t WHERE t.dniUsuarioReverso = :dniUsuarioReverso"),
    @NamedQuery(name = "TbTransaccionPagoExternaReversoNoTerminado.findByMotivoReverso", query = "SELECT t FROM TbTransaccionPagoExternaReversoNoTerminado t WHERE t.motivoReverso = :motivoReverso"),
    @NamedQuery(name = "TbTransaccionPagoExternaReversoNoTerminado.findByIdCorrTransaccionPagoExternaReversoNoTerminado", query = "SELECT t FROM TbTransaccionPagoExternaReversoNoTerminado t WHERE t.idCorrTransaccionPagoExternaReversoNoTerminado = :idCorrTransaccionPagoExternaReversoNoTerminado")})
public class TbTransaccionPagoExternaReversoNoTerminado implements Serializable {

    private static final long serialVersionUID = 1L;
    @Basic(optional = false)
    @Column(name = "id_transaccion_pago_externa")
    private String idTransaccionPagoExterna;
    @Basic(optional = false)
    @Column(name = "fecha_registro")
    @Temporal(TemporalType.DATE)
    private Date fechaRegistro;
    @Basic(optional = false)
    @Column(name = "hora_registro")
    @Temporal(TemporalType.TIME)
    private Date horaRegistro;
    @Column(name = "dni_usuario_reverso")
    private String dniUsuarioReverso;
    @Column(name = "motivo_reverso")
    private String motivoReverso;
    @Id
    @Basic(optional = false)
    @Column(name = "id_corr_transaccion_pago_externa_reverso_no_terminado")
    @GeneratedValue(strategy = GenerationType.SEQUENCE,generator="myGeneradorTbTransaccionPagoExternaReversoNoTerminado")
    @SequenceGenerator(name="myGeneradorTbTransaccionPagoExternaReversoNoTerminado", sequenceName="tb_transaccion_pago_externa_r_id_corr_transaccion_pago_exte_seq",allocationSize=1)
    private Long idCorrTransaccionPagoExternaReversoNoTerminado;

    public TbTransaccionPagoExternaReversoNoTerminado() {
    }

    public TbTransaccionPagoExternaReversoNoTerminado(Long idCorrTransaccionPagoExternaReversoNoTerminado) {
        this.idCorrTransaccionPagoExternaReversoNoTerminado = idCorrTransaccionPagoExternaReversoNoTerminado;
    }

    public TbTransaccionPagoExternaReversoNoTerminado(Long idCorrTransaccionPagoExternaReversoNoTerminado, String idTransaccionPagoExterna, Date fechaRegistro, Date horaRegistro) {
        this.idCorrTransaccionPagoExternaReversoNoTerminado = idCorrTransaccionPagoExternaReversoNoTerminado;
        this.idTransaccionPagoExterna = idTransaccionPagoExterna;
        this.fechaRegistro = fechaRegistro;
        this.horaRegistro = horaRegistro;
    }

    public String getIdTransaccionPagoExterna() {
        return idTransaccionPagoExterna;
    }

    public void setIdTransaccionPagoExterna(String idTransaccionPagoExterna) {
        this.idTransaccionPagoExterna = idTransaccionPagoExterna;
    }

    public Date getFechaRegistro() {
        return fechaRegistro;
    }

    public void setFechaRegistro(Date fechaRegistro) {
        this.fechaRegistro = fechaRegistro;
    }

    public Date getHoraRegistro() {
        return horaRegistro;
    }

    public void setHoraRegistro(Date horaRegistro) {
        this.horaRegistro = horaRegistro;
    }

    public String getDniUsuarioReverso() {
        return dniUsuarioReverso;
    }

    public void setDniUsuarioReverso(String dniUsuarioReverso) {
        this.dniUsuarioReverso = dniUsuarioReverso;
    }

    public String getMotivoReverso() {
        return motivoReverso;
    }

    public void setMotivoReverso(String motivoReverso) {
        this.motivoReverso = motivoReverso;
    }

    public Long getIdCorrTransaccionPagoExternaReversoNoTerminado() {
        return idCorrTransaccionPagoExternaReversoNoTerminado;
    }

    public void setIdCorrTransaccionPagoExternaReversoNoTerminado(Long idCorrTransaccionPagoExternaReversoNoTerminado) {
        this.idCorrTransaccionPagoExternaReversoNoTerminado = idCorrTransaccionPagoExternaReversoNoTerminado;
    }

    @Override
    public int hashCode() {
        int hash = 0;
        hash += (idCorrTransaccionPagoExternaReversoNoTerminado != null ? idCorrTransaccionPagoExternaReversoNoTerminado.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof TbTransaccionPagoExternaReversoNoTerminado)) {
            return false;
        }
        TbTransaccionPagoExternaReversoNoTerminado other = (TbTransaccionPagoExternaReversoNoTerminado) object;
        if ((this.idCorrTransaccionPagoExternaReversoNoTerminado == null && other.idCorrTransaccionPagoExternaReversoNoTerminado != null) || (this.idCorrTransaccionPagoExternaReversoNoTerminado != null && !this.idCorrTransaccionPagoExternaReversoNoTerminado.equals(other.idCorrTransaccionPagoExternaReversoNoTerminado))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "entidades.TbTransaccionPagoExternaReversoNoTerminado[ idCorrTransaccionPagoExternaReversoNoTerminado=" + idCorrTransaccionPagoExternaReversoNoTerminado + " ]";
    }
    
}
