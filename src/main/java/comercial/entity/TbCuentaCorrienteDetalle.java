/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package comercial.entity;

import java.io.Serializable;
import java.math.BigDecimal;
import java.util.Collection;
import java.util.Date;
import jakarta.persistence.Basic;
import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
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
 * @author jacosta
 */
@Entity
@Table(name = "tb_cuenta_corriente_detalle")
@XmlRootElement
@NamedQueries({
    @NamedQuery(name = "TbCuentaCorrienteDetalle.findAll", query = "SELECT t FROM TbCuentaCorrienteDetalle t"),
    @NamedQuery(name = "TbCuentaCorrienteDetalle.findByIdCorrTbCuentaCorrienteDetalle", query = "SELECT t FROM TbCuentaCorrienteDetalle t WHERE t.idCorrTbCuentaCorrienteDetalle = :idCorrTbCuentaCorrienteDetalle"),
    @NamedQuery(name = "TbCuentaCorrienteDetalle.findByFecha", query = "SELECT t FROM TbCuentaCorrienteDetalle t WHERE t.fecha = :fecha"),
    @NamedQuery(name = "TbCuentaCorrienteDetalle.findByHora", query = "SELECT t FROM TbCuentaCorrienteDetalle t WHERE t.hora = :hora"),
    @NamedQuery(name = "TbCuentaCorrienteDetalle.findByIdCorrConceptoCuentaCorriente", query = "SELECT t FROM TbCuentaCorrienteDetalle t WHERE t.idCorrConceptoCuentaCorriente = :idCorrConceptoCuentaCorriente"),
    @NamedQuery(name = "TbCuentaCorrienteDetalle.findByMontoCargo", query = "SELECT t FROM TbCuentaCorrienteDetalle t WHERE t.montoCargo = :montoCargo"),
    @NamedQuery(name = "TbCuentaCorrienteDetalle.findByMontoAbono", query = "SELECT t FROM TbCuentaCorrienteDetalle t WHERE t.montoAbono = :montoAbono"),
    @NamedQuery(name = "TbCuentaCorrienteDetalle.findByMontoSaldo", query = "SELECT t FROM TbCuentaCorrienteDetalle t WHERE t.montoSaldo = :montoSaldo"),
    @NamedQuery(name = "TbCuentaCorrienteDetalle.findByNumCuota", query = "SELECT t FROM TbCuentaCorrienteDetalle t WHERE t.numCuota = :numCuota")})
public class TbCuentaCorrienteDetalle implements Serializable {

    private static final long serialVersionUID = 1L;
    @Id
    @Basic(optional = false)
    @Column(name = "id_corr_tb_cuenta_corriente_detalle")
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "myGeneradorTbCuentaCorrienteDetalle")
    @SequenceGenerator(name = "myGeneradorTbCuentaCorrienteDetalle", sequenceName = "se_corr_tb_cuenta_corriente_detalle", allocationSize = 1)
    private Long idCorrTbCuentaCorrienteDetalle;
    @Basic(optional = false)
    @Column(name = "fecha")
    @Temporal(TemporalType.DATE)
    private Date fecha;
    @Basic(optional = false)
    @Column(name = "hora")
    @Temporal(TemporalType.TIME)
    private Date hora;
    @Basic(optional = false)
    @Column(name = "id_corr_concepto_cuenta_corriente")
    private long idCorrConceptoCuentaCorriente;
    // @Max(value=?)  @Min(value=?)//if you know range of your decimal fields consider using these annotations to enforce field validation
    @Basic(optional = false)
    @Column(name = "monto_cargo")
    private BigDecimal montoCargo;
    @Basic(optional = false)
    @Column(name = "monto_abono")
    private BigDecimal montoAbono;
    @Basic(optional = false)
    @Column(name = "monto_saldo")
    private BigDecimal montoSaldo;
    @Column(name = "num_cuota")
    private Integer numCuota;
    @JoinColumn(name = "id_corr_recfac", referencedColumnName = "id_corr_recfac")
    @ManyToOne
    private TbReciboFacturacion tbReciboFacturacion;
    @JoinColumn(name = "id_corr_reccol", referencedColumnName = "id_corr_reccol")
    @ManyToOne
    private TbReciboColateral tbReciboColateral;
    @JoinColumn(name = "id_corr_tb_nota", referencedColumnName = "id_corr_tb_nota")
    @ManyToOne
    private TbNota tbNota;
    @JoinColumn(name = "id_corr_ncob", referencedColumnName = "id_corr_ncob")
    @ManyToOne
    private TbNotaCobranza tbNotaCobranza;
    @JoinColumn(name = "id_corr_comprobante", referencedColumnName = "id_corr_comprobante")
    @ManyToOne
    private TbComprobantePago tbComprobantePago;
    @JoinColumn(name = "num_inscripcion", referencedColumnName = "num_inscripcion")
    @ManyToOne
    private TbCuentaCorriente tbCuentaCorriente;
    @JoinColumn(name = "id_corr_convenios", referencedColumnName = "id_corr_convenios")
    @ManyToOne
    private TbConvenio tbConvenio;
    @OneToMany(cascade = CascadeType.ALL, mappedBy = "tbCuentaCorrienteDetalle")
    private Collection<TbPagoDoble> tbPagoDobleCollection;
    @Column(name = "id_corr_ticket")
    private Long idCorrTicket;
    
    public TbCuentaCorrienteDetalle() {
    }

    public TbCuentaCorrienteDetalle(Long idCorrTbCuentaCorrienteDetalle) {
        this.idCorrTbCuentaCorrienteDetalle = idCorrTbCuentaCorrienteDetalle;
    }

    public TbCuentaCorrienteDetalle(Long idCorrTbCuentaCorrienteDetalle, Date fecha, Date hora, long idCorrConceptoCuentaCorriente, BigDecimal montoCargo, BigDecimal montoAbono, BigDecimal montoSaldo) {
        this.idCorrTbCuentaCorrienteDetalle = idCorrTbCuentaCorrienteDetalle;
        this.fecha = fecha;
        this.hora = hora;
        this.idCorrConceptoCuentaCorriente = idCorrConceptoCuentaCorriente;
        this.montoCargo = montoCargo;
        this.montoAbono = montoAbono;
        this.montoSaldo = montoSaldo;
    }

    public Long getIdCorrTbCuentaCorrienteDetalle() {
        return idCorrTbCuentaCorrienteDetalle;
    }

    public Long getIdCorrTicket() {
        return idCorrTicket;
    }

    public void setIdCorrTicket(Long idCorrTicket) {
        this.idCorrTicket = idCorrTicket;
    }

    public void setIdCorrTbCuentaCorrienteDetalle(Long idCorrTbCuentaCorrienteDetalle) {
        this.idCorrTbCuentaCorrienteDetalle = idCorrTbCuentaCorrienteDetalle;
    }

    public Date getFecha() {
        return fecha;
    }

    public void setFecha(Date fecha) {
        this.fecha = fecha;
    }

    public Date getHora() {
        return hora;
    }

    public void setHora(Date hora) {
        this.hora = hora;
    }

    public long getIdCorrConceptoCuentaCorriente() {
        return idCorrConceptoCuentaCorriente;
    }

    public void setIdCorrConceptoCuentaCorriente(long idCorrConceptoCuentaCorriente) {
        this.idCorrConceptoCuentaCorriente = idCorrConceptoCuentaCorriente;
    }

    public BigDecimal getMontoCargo() {
        return montoCargo;
    }

    public void setMontoCargo(BigDecimal montoCargo) {
        this.montoCargo = montoCargo;
    }

    public BigDecimal getMontoAbono() {
        return montoAbono;
    }

    public void setMontoAbono(BigDecimal montoAbono) {
        this.montoAbono = montoAbono;
    }

    public BigDecimal getMontoSaldo() {
        return montoSaldo;
    }

    public void setMontoSaldo(BigDecimal montoSaldo) {
        this.montoSaldo = montoSaldo;
    }

    public Integer getNumCuota() {
        return numCuota;
    }

    public void setNumCuota(Integer numCuota) {
        this.numCuota = numCuota;
    }

    public TbReciboFacturacion getTbReciboFacturacion() {
        return tbReciboFacturacion;
    }

    public void setTbReciboFacturacion(TbReciboFacturacion tbReciboFacturacion) {
        this.tbReciboFacturacion = tbReciboFacturacion;
    }

    public TbReciboColateral getTbReciboColateral() {
        return tbReciboColateral;
    }

    public void setTbReciboColateral(TbReciboColateral tbReciboColateral) {
        this.tbReciboColateral = tbReciboColateral;
    }

    public TbNota getTbNota() {
        return tbNota;
    }

    public void setTbNota(TbNota tbNota) {
        this.tbNota = tbNota;
    }

    public TbNotaCobranza getTbNotaCobranza() {
        return tbNotaCobranza;
    }

    public void setTbNotaCobranza(TbNotaCobranza tbNotaCobranza) {
        this.tbNotaCobranza = tbNotaCobranza;
    }

    public TbComprobantePago getTbComprobantePago() {
        return tbComprobantePago;
    }

    public void setTbComprobantePago(TbComprobantePago tbComprobantePago) {
        this.tbComprobantePago = tbComprobantePago;
    }
    
    public TbCuentaCorriente getTbCuentaCorriente() {
        return tbCuentaCorriente;
    }

    public void setTbCuentaCorriente(TbCuentaCorriente tbCuentaCorriente) {
        this.tbCuentaCorriente = tbCuentaCorriente;
    }

    public TbConvenio getTbConvenio() {
        return tbConvenio;
    }

    public void setTbConvenio(TbConvenio tbConvenio) {
        this.tbConvenio = tbConvenio;
    }

    @XmlTransient
    public Collection<TbPagoDoble> getTbPagoDobleCollection() {
        return tbPagoDobleCollection;
    }

    public void setTbPagoDobleCollection(Collection<TbPagoDoble> tbPagoDobleCollection) {
        this.tbPagoDobleCollection = tbPagoDobleCollection;
    }

    @Override
    public int hashCode() {
        int hash = 0;
        hash += (idCorrTbCuentaCorrienteDetalle != null ? idCorrTbCuentaCorrienteDetalle.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof TbCuentaCorrienteDetalle)) {
            return false;
        }
        TbCuentaCorrienteDetalle other = (TbCuentaCorrienteDetalle) object;
        if ((this.idCorrTbCuentaCorrienteDetalle == null && other.idCorrTbCuentaCorrienteDetalle != null) || (this.idCorrTbCuentaCorrienteDetalle != null && !this.idCorrTbCuentaCorrienteDetalle.equals(other.idCorrTbCuentaCorrienteDetalle))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "TbCuentaCorrienteDetalle{" + "idCorrTbCuentaCorrienteDetalle=" + idCorrTbCuentaCorrienteDetalle + ", fecha=" + fecha + ", hora=" + hora + ", idCorrConceptoCuentaCorriente=" + idCorrConceptoCuentaCorriente + ", montoCargo=" + montoCargo + ", montoAbono=" + montoAbono + ", montoSaldo=" + montoSaldo + ", numCuota=" + numCuota;
    }
}
