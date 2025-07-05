/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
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
 * @author Roberto Carlos
 */
@Entity
@Table(name = "tb_negociacion_edicion_autorizada_meses_refacturar")
@XmlRootElement
@NamedQueries({
    @NamedQuery(name = "TbNegociacionEdicionAutorizadaMesesRefacturar.findAll", query = "SELECT t FROM TbNegociacionEdicionAutorizadaMesesRefacturar t"),
    @NamedQuery(name = "TbNegociacionEdicionAutorizadaMesesRefacturar.findByIdCorrNegociacionEdicionAutorizadaMesesRefacturar", query = "SELECT t FROM TbNegociacionEdicionAutorizadaMesesRefacturar t WHERE t.idCorrNegociacionEdicionAutorizadaMesesRefacturar = :idCorrNegociacionEdicionAutorizadaMesesRefacturar"),
    @NamedQuery(name = "TbNegociacionEdicionAutorizadaMesesRefacturar.findByAnioReclamo", query = "SELECT t FROM TbNegociacionEdicionAutorizadaMesesRefacturar t WHERE t.anioReclamo = :anioReclamo"),
    @NamedQuery(name = "TbNegociacionEdicionAutorizadaMesesRefacturar.findByMesReclamo", query = "SELECT t FROM TbNegociacionEdicionAutorizadaMesesRefacturar t WHERE t.mesReclamo = :mesReclamo"),
    @NamedQuery(name = "TbNegociacionEdicionAutorizadaMesesRefacturar.findByMonto", query = "SELECT t FROM TbNegociacionEdicionAutorizadaMesesRefacturar t WHERE t.monto = :monto"),
    @NamedQuery(name = "TbNegociacionEdicionAutorizadaMesesRefacturar.findByIdTipoDocumentoPago", query = "SELECT t FROM TbNegociacionEdicionAutorizadaMesesRefacturar t WHERE t.idTipoDocumentoPago = :idTipoDocumentoPago"),
    @NamedQuery(name = "TbNegociacionEdicionAutorizadaMesesRefacturar.findByNumeroDocumento", query = "SELECT t FROM TbNegociacionEdicionAutorizadaMesesRefacturar t WHERE t.numeroDocumento = :numeroDocumento"),
    @NamedQuery(name = "TbNegociacionEdicionAutorizadaMesesRefacturar.findByVolumen", query = "SELECT t FROM TbNegociacionEdicionAutorizadaMesesRefacturar t WHERE t.volumen = :volumen"),
    @NamedQuery(name = "TbNegociacionEdicionAutorizadaMesesRefacturar.findByMontoNota", query = "SELECT t FROM TbNegociacionEdicionAutorizadaMesesRefacturar t WHERE t.montoNota = :montoNota"),
    @NamedQuery(name = "TbNegociacionEdicionAutorizadaMesesRefacturar.findByIdTipoNotaGeneradaT", query = "SELECT t FROM TbNegociacionEdicionAutorizadaMesesRefacturar t WHERE t.idTipoNotaGeneradaT = :idTipoNotaGeneradaT")})
public class TbNegociacionEdicionAutorizadaMesesRefacturar implements Serializable {

    private static final long serialVersionUID = 1L;
    @Id    
    @Basic(optional = false)
    @Column(name = "id_corr_negociacion_edicion_autorizada_meses_refacturar")
    @GeneratedValue(strategy = GenerationType.SEQUENCE,generator="myGeneradorTbNegociacionEdicionAutorizadaMesesRefacturar")
    @SequenceGenerator(name="myGeneradorTbNegociacionEdicionAutorizadaMesesRefacturar", sequenceName="se_negociacion_edicion_autorizada_meses_refacturar",allocationSize=1)
    private Long idCorrNegociacionEdicionAutorizadaMesesRefacturar;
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
    @Column(name = "monto_nota")
    private BigDecimal montoNota;
    @Column(name = "id_tipo_nota_generada_t")
    private Short idTipoNotaGeneradaT;
    @JoinColumn(name = "id_corr_negociacion_edicion_autorizada", referencedColumnName = "id_corr_negociacion_edicion_autorizada")
    @ManyToOne
    private TbNegociacionEdicionAutorizada tbNegociacionEdicionAutorizada;
    @OneToMany(cascade = CascadeType.ALL, mappedBy = "tbNegociacionEdicionAutorizadaMesesRefacturar")
    private Collection<TbNegociacionEdicionAutorizadaMesesRefacturarConceptos> tbNegociacionEdicionAutorizadaMesesRefacturarConceptosCollection;

    public TbNegociacionEdicionAutorizadaMesesRefacturar() {
    }

    public TbNegociacionEdicionAutorizadaMesesRefacturar(Long idCorrNegociacionEdicionAutorizadaMesesRefacturar) {
        this.idCorrNegociacionEdicionAutorizadaMesesRefacturar = idCorrNegociacionEdicionAutorizadaMesesRefacturar;
    }

    public TbNegociacionEdicionAutorizadaMesesRefacturar(Long idCorrNegociacionEdicionAutorizadaMesesRefacturar, int anioReclamo, int mesReclamo, BigDecimal monto, int idTipoDocumentoPago, long numeroDocumento, int volumen) {
        this.idCorrNegociacionEdicionAutorizadaMesesRefacturar = idCorrNegociacionEdicionAutorizadaMesesRefacturar;
        this.anioReclamo = anioReclamo;
        this.mesReclamo = mesReclamo;
        this.monto = monto;
        this.idTipoDocumentoPago = idTipoDocumentoPago;
        this.numeroDocumento = numeroDocumento;
        this.volumen = volumen;
    }

    public Long getIdCorrNegociacionEdicionAutorizadaMesesRefacturar() {
        return idCorrNegociacionEdicionAutorizadaMesesRefacturar;
    }

    public void setIdCorrNegociacionEdicionAutorizadaMesesRefacturar(Long idCorrNegociacionEdicionAutorizadaMesesRefacturar) {
        this.idCorrNegociacionEdicionAutorizadaMesesRefacturar = idCorrNegociacionEdicionAutorizadaMesesRefacturar;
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

    public TbNegociacionEdicionAutorizada getTbNegociacionEdicionAutorizada() {
        return tbNegociacionEdicionAutorizada;
    }

    public void setTbNegociacionEdicionAutorizada(TbNegociacionEdicionAutorizada tbNegociacionEdicionAutorizada) {
        this.tbNegociacionEdicionAutorizada = tbNegociacionEdicionAutorizada;
    }    

    @XmlTransient
    public Collection<TbNegociacionEdicionAutorizadaMesesRefacturarConceptos> getTbNegociacionEdicionAutorizadaMesesRefacturarConceptosCollection() {
        return tbNegociacionEdicionAutorizadaMesesRefacturarConceptosCollection;
    }

    public void setTbNegociacionEdicionAutorizadaMesesRefacturarConceptosCollection(Collection<TbNegociacionEdicionAutorizadaMesesRefacturarConceptos> tbNegociacionEdicionAutorizadaMesesRefacturarConceptosCollection) {
        this.tbNegociacionEdicionAutorizadaMesesRefacturarConceptosCollection = tbNegociacionEdicionAutorizadaMesesRefacturarConceptosCollection;
    }

    @Override
    public int hashCode() {
        int hash = 0;
        hash += (idCorrNegociacionEdicionAutorizadaMesesRefacturar != null ? idCorrNegociacionEdicionAutorizadaMesesRefacturar.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof TbNegociacionEdicionAutorizadaMesesRefacturar)) {
            return false;
        }
        TbNegociacionEdicionAutorizadaMesesRefacturar other = (TbNegociacionEdicionAutorizadaMesesRefacturar) object;
        if ((this.idCorrNegociacionEdicionAutorizadaMesesRefacturar == null && other.idCorrNegociacionEdicionAutorizadaMesesRefacturar != null) || (this.idCorrNegociacionEdicionAutorizadaMesesRefacturar != null && !this.idCorrNegociacionEdicionAutorizadaMesesRefacturar.equals(other.idCorrNegociacionEdicionAutorizadaMesesRefacturar))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "entidades3.TbNegociacionEdicionAutorizadaMesesRefacturar[ idCorrNegociacionEdicionAutorizadaMesesRefacturar=" + idCorrNegociacionEdicionAutorizadaMesesRefacturar + " ]";
    }
    
}
