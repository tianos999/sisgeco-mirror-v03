/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package comercial.entity;

import java.io.Serializable;
import java.math.BigDecimal;
import java.util.Date;
import jakarta.persistence.Basic;
import jakarta.persistence.Column;
import jakarta.persistence.EmbeddedId;
import jakarta.persistence.Entity;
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
 * @author jacostap
 */
@Entity
@Table(name = "tb_transaccion_pago_externa")
@XmlRootElement
@NamedQueries({
    @NamedQuery(name = "TbTransaccionPagoExterna.findAll", query = "SELECT t FROM TbTransaccionPagoExterna t"),
    @NamedQuery(name = "TbTransaccionPagoExterna.findByPkTransaccionPagoExterna", query = "SELECT t FROM TbTransaccionPagoExterna t WHERE t.tbTransaccionPagoExternaPK.idTransaccionPagoExterna = :idTransaccionPagoExterna AND t.tbTransaccionPagoExternaPK.dniRecaudador = :dniRecaudador"),
    @NamedQuery(name = "TbTransaccionPagoExterna.findByIdTransaccionPagoExterna", query = "SELECT t FROM TbTransaccionPagoExterna t WHERE t.tbTransaccionPagoExternaPK.idTransaccionPagoExterna = :idTransaccionPagoExterna"),
    @NamedQuery(name = "TbTransaccionPagoExterna.findByIdCorrTicket", query = "SELECT t FROM TbTransaccionPagoExterna t WHERE t.idCorrTicket = :idCorrTicket"),
    @NamedQuery(name = "TbTransaccionPagoExterna.findByFechaRegistro", query = "SELECT t FROM TbTransaccionPagoExterna t WHERE t.fechaRegistro = :fechaRegistro"),
    @NamedQuery(name = "TbTransaccionPagoExterna.findByHoraRegistro", query = "SELECT t FROM TbTransaccionPagoExterna t WHERE t.horaRegistro = :horaRegistro"),
    @NamedQuery(name = "TbTransaccionPagoExterna.findByFechaPago", query = "SELECT t FROM TbTransaccionPagoExterna t WHERE t.fechaPago = :fechaPago"),
    @NamedQuery(name = "TbTransaccionPagoExterna.findByHoraPago", query = "SELECT t FROM TbTransaccionPagoExterna t WHERE t.horaPago = :horaPago"),
    @NamedQuery(name = "TbTransaccionPagoExterna.findByDniRecaudador", query = "SELECT t FROM TbTransaccionPagoExterna t WHERE t.tbTransaccionPagoExternaPK.dniRecaudador = :dniRecaudador"),
    @NamedQuery(name = "TbTransaccionPagoExterna.findByNumInscripcion", query = "SELECT t FROM TbTransaccionPagoExterna t WHERE t.numInscripcion = :numInscripcion"),
    @NamedQuery(name = "TbTransaccionPagoExterna.findByMontoDeuda", query = "SELECT t FROM TbTransaccionPagoExterna t WHERE t.montoDeuda = :montoDeuda"),
    @NamedQuery(name = "TbTransaccionPagoExterna.findByReversoPago", query = "SELECT t FROM TbTransaccionPagoExterna t WHERE t.reversoPago = :reversoPago")
})
public class TbTransaccionPagoExterna implements Serializable {
    private static final long serialVersionUID = 1L;
    @EmbeddedId
    protected TbTransaccionPagoExternaPK tbTransaccionPagoExternaPK;
    @Column(name = "id_corr_ticket")
    private Long idCorrTicket;
    @Basic(optional = false)
    @Column(name = "fecha_registro")
    @Temporal(TemporalType.DATE)
    private Date fechaRegistro;
    @Basic(optional = false)
    @Column(name = "hora_registro")
    @Temporal(TemporalType.TIME)
    private Date horaRegistro;
    @Column(name = "fecha_pago")
    @Temporal(TemporalType.DATE)
    private Date fechaPago;
    @Column(name = "hora_pago")
    @Temporal(TemporalType.TIME)
    private Date horaPago;
    @Column(name = "num_inscripcion")
    private Long numInscripcion;
    @Column(name = "monto_deuda")
    private BigDecimal montoDeuda;
    @Column(name = "reverso_pago")
    private Boolean reversoPago;
    @Basic(optional = false)
    @Column(name = "es_pago_generico")
    private boolean esPagoGenerico;
    @JoinColumn(name = "id_corr_tipo_pago_recibo", referencedColumnName = "id_corr_tipo_pago_recibo")
    @ManyToOne
    private TbTipoPagoRecibo tbTipoPagoRecibo;

    public TbTransaccionPagoExterna() {
    }

    public TbTransaccionPagoExterna(TbTransaccionPagoExternaPK tbTransaccionPagoExternaPK) {
        this.tbTransaccionPagoExternaPK = tbTransaccionPagoExternaPK;
    }

    public TbTransaccionPagoExterna(TbTransaccionPagoExternaPK tbTransaccionPagoExternaPK, Date fechaRegistro, Date horaRegistro) {
        this.tbTransaccionPagoExternaPK = tbTransaccionPagoExternaPK;
        this.fechaRegistro = fechaRegistro;
        this.horaRegistro = horaRegistro;
    }

    public TbTransaccionPagoExterna(String idTransaccionPagoExterna, String dniRecaudador) {
        this.tbTransaccionPagoExternaPK = new TbTransaccionPagoExternaPK(idTransaccionPagoExterna, dniRecaudador);
    }

    public TbTransaccionPagoExternaPK getTbTransaccionPagoExternaPK() {
        return tbTransaccionPagoExternaPK;
    }

    public void setTbTransaccionPagoExternaPK(TbTransaccionPagoExternaPK tbTransaccionPagoExternaPK) {
        this.tbTransaccionPagoExternaPK = tbTransaccionPagoExternaPK;
    }

    public Long getIdCorrTicket() {
        return idCorrTicket;
    }

    public void setIdCorrTicket(Long idCorrTicket) {
        this.idCorrTicket = idCorrTicket;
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

    public Date getFechaPago() {
        return fechaPago;
    }

    public void setFechaPago(Date fechaPago) {
        this.fechaPago = fechaPago;
    }

    public Date getHoraPago() {
        return horaPago;
    }

    public void setHoraPago(Date horaPago) {
        this.horaPago = horaPago;
    }

    public Long getNumInscripcion() {
        return numInscripcion;
    }

    public void setNumInscripcion(Long numInscripcion) {
        this.numInscripcion = numInscripcion;
    }

    public BigDecimal getMontoDeuda() {
        return montoDeuda;
    }

    public void setMontoDeuda(BigDecimal montoDeuda) {
        this.montoDeuda = montoDeuda;
    }

    public Boolean getReversoPago() {
        return reversoPago;
    }

    public void setReversoPago(Boolean reversoPago) {
        this.reversoPago = reversoPago;
    }

    public TbTipoPagoRecibo getTbTipoPagoRecibo() {
        return tbTipoPagoRecibo;
    }

    public void setTbTipoPagoRecibo(TbTipoPagoRecibo tbTipoPagoRecibo) {
        this.tbTipoPagoRecibo = tbTipoPagoRecibo;
    }

    public boolean getEsPagoGenerico() {
        return esPagoGenerico;
    }

    public void setEsPagoGenerico(boolean esPagoGenerico) {
        this.esPagoGenerico = esPagoGenerico;
    }
    
    @Override
    public int hashCode() {
        int hash = 0;
        hash += (tbTransaccionPagoExternaPK != null ? tbTransaccionPagoExternaPK.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof TbTransaccionPagoExterna)) {
            return false;
        }
        TbTransaccionPagoExterna other = (TbTransaccionPagoExterna) object;
        if ((this.tbTransaccionPagoExternaPK == null && other.tbTransaccionPagoExternaPK != null) || (this.tbTransaccionPagoExternaPK != null && !this.tbTransaccionPagoExternaPK.equals(other.tbTransaccionPagoExternaPK))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "entidades.TbTransaccionPagoExterna[ tbTransaccionPagoExternaPK=" + tbTransaccionPagoExternaPK + " ]";
    }
}