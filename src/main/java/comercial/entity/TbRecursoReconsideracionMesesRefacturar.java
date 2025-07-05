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
@Table(name = "tb_recurso_reconsideracion_meses_refacturar")
@NamedQueries({
    @NamedQuery(name = "TbRecursoReconsideracionMesesRefacturar.findAll", query = "SELECT t FROM TbRecursoReconsideracionMesesRefacturar t"),
    @NamedQuery(name = "TbRecursoReconsideracionMesesRefacturar.findByIdCorrRecursoReconsideracionMesesRefacturar", query = "SELECT t FROM TbRecursoReconsideracionMesesRefacturar t WHERE t.idCorrRecursoReconsideracionMesesRefacturar = :idCorrRecursoReconsideracionMesesRefacturar"),
    @NamedQuery(name = "TbRecursoReconsideracionMesesRefacturar.findByAnioReclamo", query = "SELECT t FROM TbRecursoReconsideracionMesesRefacturar t WHERE t.anioReclamo = :anioReclamo"),
    @NamedQuery(name = "TbRecursoReconsideracionMesesRefacturar.findByMesReclamo", query = "SELECT t FROM TbRecursoReconsideracionMesesRefacturar t WHERE t.mesReclamo = :mesReclamo"),
    @NamedQuery(name = "TbRecursoReconsideracionMesesRefacturar.findByMonto", query = "SELECT t FROM TbRecursoReconsideracionMesesRefacturar t WHERE t.monto = :monto"),
    @NamedQuery(name = "TbRecursoReconsideracionMesesRefacturar.findByIdTipoDocumentoPago", query = "SELECT t FROM TbRecursoReconsideracionMesesRefacturar t WHERE t.idTipoDocumentoPago = :idTipoDocumentoPago"),
    @NamedQuery(name = "TbRecursoReconsideracionMesesRefacturar.findByNumeroDocumento", query = "SELECT t FROM TbRecursoReconsideracionMesesRefacturar t WHERE t.numeroDocumento = :numeroDocumento"),
    @NamedQuery(name = "TbRecursoReconsideracionMesesRefacturar.findByVolumen", query = "SELECT t FROM TbRecursoReconsideracionMesesRefacturar t WHERE t.volumen = :volumen"),
    @NamedQuery(name = "TbRecursoReconsideracionMesesRefacturar.findByMontoNota", query = "SELECT t FROM TbRecursoReconsideracionMesesRefacturar t WHERE t.montoNota = :montoNota"),
    @NamedQuery(name = "TbRecursoReconsideracionMesesRefacturar.findByIdTipoNotaGeneradaT", query = "SELECT t FROM TbRecursoReconsideracionMesesRefacturar t WHERE t.idTipoNotaGeneradaT = :idTipoNotaGeneradaT")})
public class TbRecursoReconsideracionMesesRefacturar implements Serializable {

    private static final long serialVersionUID = 1L;
    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "myGeneratorTbRecursoReconsideracionMesesRefacturar")
    @SequenceGenerator(name = "myGeneratorTbRecursoReconsideracionMesesRefacturar", sequenceName = "tb_recurso_reconsideracion_me_id_corr_recurso_reconsideraci_seq", allocationSize = 1)
    @Basic(optional = false)
    @Column(name = "id_corr_recurso_reconsideracion_meses_refacturar")
    private Long idCorrRecursoReconsideracionMesesRefacturar;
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
    @OneToMany(cascade = CascadeType.ALL, mappedBy = "tbRecursoReconsideracionMesesRefacturar")
    private Collection<TbRecursoReconsideracionMesesRefacturarConceptos> tbRecursoReconsideracionMesesRefacturarConceptosCollection;
    
    public TbRecursoReconsideracionMesesRefacturar() {
    }

    public TbRecursoReconsideracionMesesRefacturar(Long idCorrRecursoReconsideracionMesesRefacturar) {
        this.idCorrRecursoReconsideracionMesesRefacturar = idCorrRecursoReconsideracionMesesRefacturar;
    }

    public TbRecursoReconsideracionMesesRefacturar(Long idCorrRecursoReconsideracionMesesRefacturar, int anioReclamo, int mesReclamo, BigDecimal monto, int idTipoDocumentoPago, long numeroDocumento, int volumen) {
        this.idCorrRecursoReconsideracionMesesRefacturar = idCorrRecursoReconsideracionMesesRefacturar;
        this.anioReclamo = anioReclamo;
        this.mesReclamo = mesReclamo;
        this.monto = monto;
        this.idTipoDocumentoPago = idTipoDocumentoPago;
        this.numeroDocumento = numeroDocumento;
        this.volumen = volumen;
    }

    public Long getIdCorrRecursoReconsideracionMesesRefacturar() {
        return idCorrRecursoReconsideracionMesesRefacturar;
    }

    public void setIdCorrRecursoReconsideracionMesesRefacturar(Long idCorrRecursoReconsideracionMesesRefacturar) {
        this.idCorrRecursoReconsideracionMesesRefacturar = idCorrRecursoReconsideracionMesesRefacturar;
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
    public Collection<TbRecursoReconsideracionMesesRefacturarConceptos> getTbRecursoReconsideracionMesesRefacturarConceptosCollection() {
        return tbRecursoReconsideracionMesesRefacturarConceptosCollection;
    }

    public void setTbRecursoReconsideracionMesesRefacturarConceptosCollection(Collection<TbRecursoReconsideracionMesesRefacturarConceptos> tbRecursoReconsideracionMesesRefacturarConceptosCollection) {
        this.tbRecursoReconsideracionMesesRefacturarConceptosCollection = tbRecursoReconsideracionMesesRefacturarConceptosCollection;
    }
    
    @Override
    public int hashCode() {
        int hash = 0;
        hash += (idCorrRecursoReconsideracionMesesRefacturar != null ? idCorrRecursoReconsideracionMesesRefacturar.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof TbRecursoReconsideracionMesesRefacturar)) {
            return false;
        }
        TbRecursoReconsideracionMesesRefacturar other = (TbRecursoReconsideracionMesesRefacturar) object;
        if ((this.idCorrRecursoReconsideracionMesesRefacturar == null && other.idCorrRecursoReconsideracionMesesRefacturar != null) || (this.idCorrRecursoReconsideracionMesesRefacturar != null && !this.idCorrRecursoReconsideracionMesesRefacturar.equals(other.idCorrRecursoReconsideracionMesesRefacturar))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "comercial.entity.TbRecursoReconsideracionMesesRefacturar[ idCorrRecursoReconsideracionMesesRefacturar=" + idCorrRecursoReconsideracionMesesRefacturar + " ]";
    }
}
