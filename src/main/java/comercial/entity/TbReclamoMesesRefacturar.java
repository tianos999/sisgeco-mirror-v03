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
import javax.xml.bind.annotation.XmlTransient;

/**
 *
 * @author pjatoche
 */
@Entity
@Table(name = "tb_reclamo_meses_refacturar")
@NamedQueries({
    @NamedQuery(name = "TbReclamoMesesRefacturar.findAll", query = "SELECT t FROM TbReclamoMesesRefacturar t"),
    @NamedQuery(name = "TbReclamoMesesRefacturar.findByIdCorrReclamoMesesRefacturar", query = "SELECT t FROM TbReclamoMesesRefacturar t WHERE t.idCorrReclamoMesesRefacturar = :idCorrReclamoMesesRefacturar"),
    @NamedQuery(name = "TbReclamoMesesRefacturar.findByAnioReclamo", query = "SELECT t FROM TbReclamoMesesRefacturar t WHERE t.anioReclamo = :anioReclamo"),
    @NamedQuery(name = "TbReclamoMesesRefacturar.findByMesReclamo", query = "SELECT t FROM TbReclamoMesesRefacturar t WHERE t.mesReclamo = :mesReclamo"),
    @NamedQuery(name = "TbReclamoMesesRefacturar.findByMonto", query = "SELECT t FROM TbReclamoMesesRefacturar t WHERE t.monto = :monto"),
    @NamedQuery(name = "TbReclamoMesesRefacturar.findByIdTipoDocumentoPago", query = "SELECT t FROM TbReclamoMesesRefacturar t WHERE t.idTipoDocumentoPago = :idTipoDocumentoPago"),
    @NamedQuery(name = "TbReclamoMesesRefacturar.findByNumeroDocumento", query = "SELECT t FROM TbReclamoMesesRefacturar t WHERE t.numeroDocumento = :numeroDocumento"),
    @NamedQuery(name = "TbReclamoMesesRefacturar.findByVolumen", query = "SELECT t FROM TbReclamoMesesRefacturar t WHERE t.volumen = :volumen"),
    @NamedQuery(name = "TbReclamoMesesRefacturar.findByMontoNota", query = "SELECT t FROM TbReclamoMesesRefacturar t WHERE t.montoNota = :montoNota"),
    @NamedQuery(name = "TbReclamoMesesRefacturar.findByIdTipoNotaGeneradaT", query = "SELECT t FROM TbReclamoMesesRefacturar t WHERE t.idTipoNotaGeneradaT = :idTipoNotaGeneradaT")})
public class TbReclamoMesesRefacturar implements Serializable {
    private static final long serialVersionUID = 1L;
    @Id
    @Basic(optional = false)
    @Column(name = "id_corr_reclamo_meses_refacturar")
    @GeneratedValue(strategy = GenerationType.SEQUENCE,generator="myGeneradorTbReclamoMesesRefacturar")
    @SequenceGenerator(name="myGeneradorTbReclamoMesesRefacturar", sequenceName="tb_reclamo_meses_refacturar_id_corr_reclamo_meses_refactura_seq",allocationSize=1)
    private Long idCorrReclamoMesesRefacturar;
    @Basic(optional = false)
    @Column(name = "anio_reclamo")
    private int anioReclamo;
    @Basic(optional = false)
    @Column(name = "mes_reclamo")
    private int mesReclamo;
    // @Max(value=?)  @Min(value=?)//if you know range of your decimal fields consider using these annotations to enforce field validation
    @Basic(optional = false)
    @Column(name = "monto")
    private BigDecimal monto;
    @Basic(optional = false)
    @Column(name = "id_tipo_documento_pago")
    private int idTipoDocumentoPago;
    @Basic(optional = false)
    @Column(name = "numero_documento")
    private long numeroDocumento;
    @Basic(optional = false)
    @Column(name = "volumen")
    private int volumen;
    @Basic(optional = true)
    @Column(name = "monto_nota")
    private BigDecimal montoNota;
    @Basic(optional = true)
    @Column(name = "id_tipo_nota_generada_t")
    private Short idTipoNotaGeneradaT;
    @JoinColumn(name = "id_corr_negociacion", referencedColumnName = "id_corr_negociacion")
    @ManyToOne(fetch = FetchType.LAZY)
    private TbNegociacion tbNegociacion;
    @OneToMany(cascade = CascadeType.ALL, mappedBy = "tbReclamoMesesRefacturar")
    private Collection<TbReclamoMesesRefacturarConceptos> tbReclamoMesesRefacturarConceptosCollection;    

    public TbReclamoMesesRefacturar() {
    }

    public TbReclamoMesesRefacturar(Long idCorrReclamoMesesRefacturar) {
        this.idCorrReclamoMesesRefacturar = idCorrReclamoMesesRefacturar;
    }

    public TbReclamoMesesRefacturar(Long idCorrReclamoMesesRefacturar, int anioReclamo, int mesReclamo, BigDecimal monto, int idTipoDocumentoPago, long numeroDocumento, int volumen) {
        this.idCorrReclamoMesesRefacturar = idCorrReclamoMesesRefacturar;
        this.anioReclamo = anioReclamo;
        this.mesReclamo = mesReclamo;
        this.monto = monto;
        this.idTipoDocumentoPago = idTipoDocumentoPago;
        this.numeroDocumento = numeroDocumento;
        this.volumen = volumen;
    }

    public Long getIdCorrReclamoMesesRefacturar() {
        return idCorrReclamoMesesRefacturar;
    }

    public void setIdCorrReclamoMesesRefacturar(Long idCorrReclamoMesesRefacturar) {
        this.idCorrReclamoMesesRefacturar = idCorrReclamoMesesRefacturar;
    }

    public int getAnioReclamo() {
        return anioReclamo;
    }

    public void setAnioReclamo(int anioReclamo) {
        this.anioReclamo = anioReclamo;
    }

    public int getMesReclamo() {
        return mesReclamo;
    }

    public void setMesReclamo(int mesReclamo) {
        this.mesReclamo = mesReclamo;
    }

    public BigDecimal getMonto() {
        return monto;
    }

    public void setMonto(BigDecimal monto) {
        this.monto = monto;
    }

    public int getIdTipoDocumentoPago() {
        return idTipoDocumentoPago;
    }

    public void setIdTipoDocumentoPago(int idTipoDocumentoPago) {
        this.idTipoDocumentoPago = idTipoDocumentoPago;
    }

    public long getNumeroDocumento() {
        return numeroDocumento;
    }

    public void setNumeroDocumento(long numeroDocumento) {
        this.numeroDocumento = numeroDocumento;
    }

    public int getVolumen() {
        return volumen;
    }

    public void setVolumen(int volumen) {
        this.volumen = volumen;
    }

    public BigDecimal getMontoNota() {
        return montoNota;
    }

    public void setMontoNota(BigDecimal montoNota) {
        this.montoNota = montoNota;
    }

    public Short getIdTipoNotaGeneradaT() {
        return idTipoNotaGeneradaT;
    }

    public void setIdTipoNotaGeneradaT(Short idTipoNotaGeneradaT) {
        this.idTipoNotaGeneradaT = idTipoNotaGeneradaT;
    }
    
    public TbNegociacion getTbNegociacion() {
        return tbNegociacion;
    }

    public void setTbNegociacion(TbNegociacion tbNegociacion) {
        this.tbNegociacion = tbNegociacion;
    }
    
    @XmlTransient
    public Collection<TbReclamoMesesRefacturarConceptos> getTbReclamoMesesRefacturarConceptosCollection() {
        return tbReclamoMesesRefacturarConceptosCollection;
    }

    public void setTbReclamoMesesRefacturarConceptosCollection(Collection<TbReclamoMesesRefacturarConceptos> tbReclamoMesesRefacturarConceptosCollection) {
        this.tbReclamoMesesRefacturarConceptosCollection = tbReclamoMesesRefacturarConceptosCollection;
    }
    
    @Override
    public int hashCode() {
        int hash = 0;
        hash += (idCorrReclamoMesesRefacturar != null ? idCorrReclamoMesesRefacturar.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof TbReclamoMesesRefacturar)) {
            return false;
        }
        TbReclamoMesesRefacturar other = (TbReclamoMesesRefacturar) object;
        if ((this.idCorrReclamoMesesRefacturar == null && other.idCorrReclamoMesesRefacturar != null) || (this.idCorrReclamoMesesRefacturar != null && !this.idCorrReclamoMesesRefacturar.equals(other.idCorrReclamoMesesRefacturar))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "comercial.entity.TbReclamoMesesRefacturar[ idCorrReclamoMesesRefacturar=" + idCorrReclamoMesesRefacturar + " ]";
    }
    
}
