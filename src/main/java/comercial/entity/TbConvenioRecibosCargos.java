/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package comercial.entity;

import java.io.Serializable;
import java.math.BigDecimal;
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
import javax.xml.bind.annotation.XmlRootElement;

/**
 *
 * @author cesar
 */
@Entity
@Table(name = "tb_convenio_recibos_cargos")
@XmlRootElement
@NamedQueries({
    @NamedQuery(name = "TbConvenioRecibosCargos.findAll", query = "SELECT t FROM TbConvenioRecibosCargos t"),
    @NamedQuery(name = "TbConvenioRecibosCargos.findByIdCorrConvenioRecibosCargos", query = "SELECT t FROM TbConvenioRecibosCargos t WHERE t.idCorrConvenioRecibosCargos = :idCorrConvenioRecibosCargos"),
    @NamedQuery(name = "TbConvenioRecibosCargos.findByIdConcepto", query = "SELECT t FROM TbConvenioRecibosCargos t WHERE t.idConcepto = :idConcepto"),
    @NamedQuery(name = "TbConvenioRecibosCargos.findByIdCorrConvenioDocumentos", query = "SELECT t FROM TbConvenioRecibosCargos t WHERE t.tbConvenioRecibos.idCorrConvenioDocumentos = :idCorrConvenioDocumentos"),
    @NamedQuery(name = "TbConvenioRecibosCargos.findByNumServicio", query = "SELECT t FROM TbConvenioRecibosCargos t WHERE t.numServicio = :numServicio"),
    @NamedQuery(name = "TbConvenioRecibosCargos.findByConceptoCargo", query = "SELECT t FROM TbConvenioRecibosCargos t WHERE t.conceptoCargo = :conceptoCargo"),
    @NamedQuery(name = "TbConvenioRecibosCargos.findByMontoPendienteOriginal", query = "SELECT t FROM TbConvenioRecibosCargos t WHERE t.montoPendienteOriginal = :montoPendienteOriginal"),
    @NamedQuery(name = "TbConvenioRecibosCargos.findByMontoPendienteActual", query = "SELECT t FROM TbConvenioRecibosCargos t WHERE t.montoPendienteActual = :montoPendienteActual"),
    @NamedQuery(name = "TbConvenioRecibosCargos.findByFlagPendiente", query = "SELECT t FROM TbConvenioRecibosCargos t WHERE t.flagPendiente = :flagPendiente")})
public class TbConvenioRecibosCargos implements Serializable {

    private static final long serialVersionUID = 1L;
    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "myGeneradorTbConvenioRecibosCargos")
    @SequenceGenerator(name = "myGeneradorTbConvenioRecibosCargos", sequenceName = "tb_convenio_recibos_cargos_id_corr_convenio_recibos_cargos_seq", allocationSize = 1)
    @Basic(optional = false)
    @Column(name = "id_corr_convenio_recibos_cargos")
    private Long idCorrConvenioRecibosCargos;
    @Basic(optional = false)
    @Column(name = "id_concepto")
    private long idConcepto;
//    @Basic(optional = false)
    @Column(name = "num_servicio")
    private Long numServicio;
    @Basic(optional = false)
    @Column(name = "concepto_cargo")
    private String conceptoCargo;
    // @Max(value=?)  @Min(value=?)//if you know range of your decimal fields consider using these annotations to enforce field validation
    @Basic(optional = false)
    @Column(name = "monto_pendiente_original")
    private BigDecimal montoPendienteOriginal;
    @Column(name = "id_corr_ticket")
    private Long idCorrTicket;
    @Basic(optional = false)
    @Column(name = "monto_pendiente_actual")
    private BigDecimal montoPendienteActual;
    @Basic(optional = false)
    @Column(name = "flag_pendiente")
    private boolean flagPendiente;
    @Column(name = "id_convenio")
    private Long idConvenio;
    @Column(name = "num_cuota")
    private Integer numCuota;
    @JoinColumn(name = "id_corr_convenio_documentos", referencedColumnName = "id_corr_convenio_documentos")
    @ManyToOne(optional = false)
    private TbConvenioRecibos tbConvenioRecibos;

    public TbConvenioRecibosCargos() {
    }
    
    public TbConvenioRecibosCargos(TbConvenioRecibosCargos tbConvenioRecibosCargos){
        this.tbConvenioRecibos = tbConvenioRecibosCargos.getTbConvenioRecibos();
        this.idConcepto = tbConvenioRecibosCargos.getIdConcepto();
        this.numServicio = tbConvenioRecibosCargos.getNumServicio();
        this.conceptoCargo = tbConvenioRecibosCargos.getConceptoCargo();
        this.montoPendienteOriginal = tbConvenioRecibosCargos.getMontoPendienteActual();/*No mover, es por el refinancimiento*/
        this.montoPendienteActual = tbConvenioRecibosCargos.getMontoPendienteActual();
        this.flagPendiente = tbConvenioRecibosCargos.getFlagPendiente();
    }

    public TbConvenioRecibosCargos(long idCorrConvenioRecibosCargos) {
        this.idCorrConvenioRecibosCargos = idCorrConvenioRecibosCargos;
    }

    public TbConvenioRecibosCargos(long idCorrConvenioRecibosCargos, long idConcepto, Long numServicio, String conceptoCargo, BigDecimal montoPendienteOriginal, BigDecimal montoPendienteActual, boolean flagPendiente) {
        this.idCorrConvenioRecibosCargos = idCorrConvenioRecibosCargos;
        this.idConcepto = idConcepto;
        this.numServicio = numServicio;
        this.conceptoCargo = conceptoCargo;
        this.montoPendienteOriginal = montoPendienteOriginal;
        this.montoPendienteActual = montoPendienteActual;
        this.flagPendiente = flagPendiente;
    }

    public Long getIdCorrTicket() {
        return idCorrTicket;
    }

    public void setIdCorrTicket(Long idCorrTicket) {
        this.idCorrTicket = idCorrTicket;
    }

    public Long getIdCorrConvenioRecibosCargos() {
        return idCorrConvenioRecibosCargos;
    }

    public void setIdCorrConvenioRecibosCargos(Long idCorrConvenioRecibosCargos) {
        this.idCorrConvenioRecibosCargos = idCorrConvenioRecibosCargos;
    }

    public long getIdConcepto() {
        return idConcepto;
    }

    public void setIdConcepto(long idConcepto) {
        this.idConcepto = idConcepto;
    }

    public Long getNumServicio() {
        return numServicio;
    }

    public void setNumServicio(Long numServicio) {
        this.numServicio = numServicio;
    }

    public String getConceptoCargo() {
        return conceptoCargo;
    }

    public void setConceptoCargo(String conceptoCargo) {
        this.conceptoCargo = conceptoCargo;
    }

    public BigDecimal getMontoPendienteOriginal() {
        return montoPendienteOriginal;
    }

    public void setMontoPendienteOriginal(BigDecimal montoPendienteOriginal) {
        this.montoPendienteOriginal = montoPendienteOriginal;
    }

    public BigDecimal getMontoPendienteActual() {
        return montoPendienteActual;
    }

    public void setMontoPendienteActual(BigDecimal montoPendienteActual) {
        this.montoPendienteActual = montoPendienteActual;
    }

    public boolean getFlagPendiente() {
        return flagPendiente;
    }

    public void setFlagPendiente(boolean flagPendiente) {
        this.flagPendiente = flagPendiente;
    }

    public Long getIdConvenio() {
        return idConvenio;
    }

    public void setIdConvenio(Long idConvenio) {
        this.idConvenio = idConvenio;
    }

    public Integer getNumCuota() {
        return numCuota;
    }

    public void setNumCuota(Integer numCuota) {
        this.numCuota = numCuota;
    }
    
    public TbConvenioRecibos getTbConvenioRecibos() {
        return tbConvenioRecibos;
    }

    public void setTbConvenioRecibos(TbConvenioRecibos tbConvenioRecibos) {
        this.tbConvenioRecibos = tbConvenioRecibos;
    }

    @Override
    public int hashCode() {
        int hash = 0;
        hash += (idCorrConvenioRecibosCargos != null ? idCorrConvenioRecibosCargos.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof TbConvenioRecibosCargos)) {
            return false;
        }
        TbConvenioRecibosCargos other = (TbConvenioRecibosCargos) object;
        if ((this.idCorrConvenioRecibosCargos == null && other.idCorrConvenioRecibosCargos != null) || (this.idCorrConvenioRecibosCargos != null && !this.idCorrConvenioRecibosCargos.equals(other.idCorrConvenioRecibosCargos))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "TbConvenioRecibosCargos{" + "idCorrConvenioRecibosCargos=" + idCorrConvenioRecibosCargos + ", idConcepto=" + idConcepto + ", numServicio=" + numServicio + ", conceptoCargo=" + conceptoCargo + ", montoPendienteOriginal=" + montoPendienteOriginal + ", idCorrTicket=" + idCorrTicket + ", montoPendienteActual=" + montoPendienteActual + ", flagPendiente=" + flagPendiente + '}';
    }    
}
