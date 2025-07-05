/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package comercial.entity;

import java.io.Serializable;
import java.math.BigDecimal;
import java.util.Collection;
import jakarta.persistence.Basic;
import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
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
import javax.xml.bind.annotation.XmlRootElement;
import javax.xml.bind.annotation.XmlTransient;

/**
 *
 * @author jacosta
 */
@Entity
@Table(name = "tb_convenio_recibos")
@XmlRootElement
@NamedQueries({
    @NamedQuery(name = "TbConvenioRecibos.findAll", query = "SELECT t FROM TbConvenioRecibos t"),
    @NamedQuery(name = "TbConvenioRecibos.findByIdCorrConvenios", query = "SELECT t FROM TbConvenioRecibos t WHERE t.tbConvenio.idCorrConvenios = :idCorrConvenios"),
    @NamedQuery(name = "TbConvenioRecibos.findByIdCorrConvenioDocumentos", query = "SELECT t FROM TbConvenioRecibos t WHERE t.idCorrConvenioDocumentos = :idCorrConvenioDocumentos"),
    @NamedQuery(name = "TbConvenioRecibos.findByFlagPendiente", query = "SELECT t FROM TbConvenioRecibos t WHERE t.flagPendiente = :flagPendiente"),
    @NamedQuery(name = "TbConvenioRecibos.findByMontoPendienteOriginal", query = "SELECT t FROM TbConvenioRecibos t WHERE t.montoPendienteOriginal = :montoPendienteOriginal"),
    @NamedQuery(name = "TbConvenioRecibos.findByMontoPendienteActual", query = "SELECT t FROM TbConvenioRecibos t WHERE t.montoPendienteActual = :montoPendienteActual")})
public class TbConvenioRecibos implements Serializable, Comparable<TbConvenioRecibos> {
    private static final long serialVersionUID = 1L;
    @Id
    @Basic(optional = false)
    @Column(name = "id_corr_convenio_documentos")
    @GeneratedValue(strategy = GenerationType.SEQUENCE,generator="myGeneradorTbConvenioRecibos")
    @SequenceGenerator(name="myGeneradorTbConvenioRecibos", sequenceName="se_corr_convenio_documentos",allocationSize=1)
    private Long idCorrConvenioDocumentos;
    @Basic(optional = false)
    @Column(name = "flag_pendiente")
    private boolean flagPendiente;
    // @Max(value=?)  @Min(value=?)//if you know range of your decimal fields consider using these annotations to enforce field validation
    @Basic(optional = false)
    @Column(name = "monto_pendiente_original")
    private BigDecimal montoPendienteOriginal;
    @Column(name = "id_corr_ticket")
    private Long idCorrTicket;
    @Basic(optional = false)
    @Column(name = "monto_pendiente_actual")
    private BigDecimal montoPendienteActual;
    @OneToMany(cascade = CascadeType.ALL, mappedBy = "tbConvenioRecibos")
    private Collection<TbConvenioRecibosCargos> tbConvenioRecibosCargosCollection;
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
    @JoinColumn(name = "id_corr_convenios", referencedColumnName = "id_corr_convenios")
    @ManyToOne(optional = false)
    private TbConvenio tbConvenio;
    
    public TbConvenioRecibos() {
    }

    public TbConvenioRecibos(Long idCorrConvenioDocumentos) {
        this.idCorrConvenioDocumentos = idCorrConvenioDocumentos;
    }

    public TbConvenioRecibos(Long idCorrConvenioDocumentos, boolean flagPendiente, BigDecimal montoPendienteOriginal, BigDecimal montoPendienteActual) {
        this.idCorrConvenioDocumentos = idCorrConvenioDocumentos;
        this.flagPendiente = flagPendiente;
        this.montoPendienteOriginal = montoPendienteOriginal;
        this.montoPendienteActual = montoPendienteActual;
    }
    
    public TbConvenioRecibos(TbConvenioRecibos tbConvenioRecibos) {
        this.flagPendiente = tbConvenioRecibos.getFlagPendiente();
        this.montoPendienteOriginal = tbConvenioRecibos.getMontoPendienteActual();/*No mover, es por el refinancimiento*/
        this.montoPendienteActual = tbConvenioRecibos.getMontoPendienteActual();
        this.tbReciboFacturacion = tbConvenioRecibos.getTbReciboFacturacion();
        this.tbReciboColateral = tbConvenioRecibos.getTbReciboColateral();
        this.tbNota = tbConvenioRecibos.getTbNota();
        this.tbNotaCobranza = tbConvenioRecibos.getTbNotaCobranza();
    }

    public Long getIdCorrConvenioDocumentos() {
        return idCorrConvenioDocumentos;
    }

    public void setIdCorrConvenioDocumentos(Long idCorrConvenioDocumentos) {
        this.idCorrConvenioDocumentos = idCorrConvenioDocumentos;
    }

    public Long getIdCorrTicket() {
        return idCorrTicket;
    }

    public void setIdCorrTicket(Long idCorrTicket) {
        this.idCorrTicket = idCorrTicket;
    }

    public boolean getFlagPendiente() {
        return flagPendiente;
    }

    public void setFlagPendiente(boolean flagPendiente) {
        this.flagPendiente = flagPendiente;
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

    @XmlTransient
    public Collection<TbConvenioRecibosCargos> getTbConvenioRecibosCargosCollection() {
        return tbConvenioRecibosCargosCollection;
    }

    public void setTbConvenioRecibosCargosCollection(Collection<TbConvenioRecibosCargos> tbConvenioRecibosCargosCollection) {
        this.tbConvenioRecibosCargosCollection = tbConvenioRecibosCargosCollection;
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
    
    public TbConvenio getTbConvenio() {
        return tbConvenio;
    }

    public void setTbConvenio(TbConvenio tbConvenio) {
        this.tbConvenio = tbConvenio;
    }

    @Override
    public int hashCode() {
        int hash = 0;
        hash += (idCorrConvenioDocumentos != null ? idCorrConvenioDocumentos.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof TbConvenioRecibos)) {
            return false;
        }
        TbConvenioRecibos other = (TbConvenioRecibos) object;
        if ((this.idCorrConvenioDocumentos == null && other.idCorrConvenioDocumentos != null) || (this.idCorrConvenioDocumentos != null && !this.idCorrConvenioDocumentos.equals(other.idCorrConvenioDocumentos))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "TbConvenioRecibos{" + "idCorrConvenioDocumentos=" + idCorrConvenioDocumentos + ", flagPendiente=" + flagPendiente + ", montoPendienteOriginal=" + montoPendienteOriginal + ", idCorrTicket=" + idCorrTicket + ", montoPendienteActual=" + montoPendienteActual + '}';
    }
    
    @Override
    public int compareTo(TbConvenioRecibos o) {
        return o.getIdCorrConvenioDocumentos().compareTo(this.idCorrConvenioDocumentos);
    }
    
}
