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
import jakarta.persistence.Table;
import javax.xml.bind.annotation.XmlRootElement;
import javax.xml.bind.annotation.XmlTransient;

/**
 *
 * @author EYLER CRUZ
 */
@Entity
@Table(name = "tb_queja_resolucion_sunass_meses_refacturar")
@XmlRootElement
@NamedQueries({
    @NamedQuery(name = "TbQuejaResolucionSunassMesesRefacturar.findAll", query = "SELECT t FROM TbQuejaResolucionSunassMesesRefacturar t"),
    @NamedQuery(name = "TbQuejaResolucionSunassMesesRefacturar.findByIdCorrQuejaResolucionSunassMesesRefacturar", query = "SELECT t FROM TbQuejaResolucionSunassMesesRefacturar t WHERE t.idCorrQuejaResolucionSunassMesesRefacturar = :idCorrQuejaResolucionSunassMesesRefacturar"),
    @NamedQuery(name = "TbQuejaResolucionSunassMesesRefacturar.findByAnio", query = "SELECT t FROM TbQuejaResolucionSunassMesesRefacturar t WHERE t.anio = :anio"),
    @NamedQuery(name = "TbQuejaResolucionSunassMesesRefacturar.findByMes", query = "SELECT t FROM TbQuejaResolucionSunassMesesRefacturar t WHERE t.mes = :mes"),
    @NamedQuery(name = "TbQuejaResolucionSunassMesesRefacturar.findByMonto", query = "SELECT t FROM TbQuejaResolucionSunassMesesRefacturar t WHERE t.monto = :monto"),
    @NamedQuery(name = "TbQuejaResolucionSunassMesesRefacturar.findByIdTipoDocumentoPago", query = "SELECT t FROM TbQuejaResolucionSunassMesesRefacturar t WHERE t.idTipoDocumentoPago = :idTipoDocumentoPago"),
    @NamedQuery(name = "TbQuejaResolucionSunassMesesRefacturar.findByNumeroDocumento", query = "SELECT t FROM TbQuejaResolucionSunassMesesRefacturar t WHERE t.numeroDocumento = :numeroDocumento"),
    @NamedQuery(name = "TbQuejaResolucionSunassMesesRefacturar.findByVolumen", query = "SELECT t FROM TbQuejaResolucionSunassMesesRefacturar t WHERE t.volumen = :volumen"),
    @NamedQuery(name = "TbQuejaResolucionSunassMesesRefacturar.findByMontoNota", query = "SELECT t FROM TbQuejaResolucionSunassMesesRefacturar t WHERE t.montoNota = :montoNota"),
    @NamedQuery(name = "TbQuejaResolucionSunassMesesRefacturar.findByIdTipoNotaGeneradaT", query = "SELECT t FROM TbQuejaResolucionSunassMesesRefacturar t WHERE t.idTipoNotaGeneradaT = :idTipoNotaGeneradaT")})
public class TbQuejaResolucionSunassMesesRefacturar implements Serializable {

    private static final long serialVersionUID = 1L;
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Basic(optional = false)
    @Column(name = "id_corr_queja_resolucion_sunass_meses_refacturar")
    private Long idCorrQuejaResolucionSunassMesesRefacturar;
    @Basic(optional = false)
    @Column(name = "anio")
    private int anio;
    @Basic(optional = false)
    @Column(name = "mes")
    private int mes;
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
    @OneToMany(cascade = CascadeType.ALL, mappedBy = "tbQuejaResolucionSunassMesesRefacturar")
    private Collection<TbQuejaResolucionSunassMesesRefacturarConceptos> tbQuejaMesesRefacturarConceptosCollection;
    @JoinColumn(name = "id_corr_queja", referencedColumnName = "id_corr_queja")
    @ManyToOne(optional = false)
    private TbQueja tbQueja;

    public TbQuejaResolucionSunassMesesRefacturar() {
    }

    public TbQuejaResolucionSunassMesesRefacturar(Long idCorrQuejaResolucionSunassMesesRefacturar) {
        this.idCorrQuejaResolucionSunassMesesRefacturar = idCorrQuejaResolucionSunassMesesRefacturar;
    }

    public TbQuejaResolucionSunassMesesRefacturar(Long idCorrQuejaResolucionSunassMesesRefacturar, int anio, int mes, BigDecimal monto, int idTipoDocumentoPago, long numeroDocumento, int volumen) {
        this.idCorrQuejaResolucionSunassMesesRefacturar = idCorrQuejaResolucionSunassMesesRefacturar;
        this.anio = anio;
        this.mes = mes;
        this.monto = monto;
        this.idTipoDocumentoPago = idTipoDocumentoPago;
        this.numeroDocumento = numeroDocumento;
        this.volumen = volumen;
    }   

    public Long getIdCorrQuejaResolucionSunassMesesRefacturar() {
        return idCorrQuejaResolucionSunassMesesRefacturar;
    }

    public void setIdCorrQuejaResolucionSunassMesesRefacturar(Long idCorrQuejaResolucionSunassMesesRefacturar) {
        this.idCorrQuejaResolucionSunassMesesRefacturar = idCorrQuejaResolucionSunassMesesRefacturar;
    }
    
    public int getAnio() {
        return anio;
    }

    public void setAnio(int anio) {
        this.anio = anio;
    }

    public int getMes() {
        return mes;
    }

    public void setMes(int mes) {
        this.mes = mes;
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

    @XmlTransient
    public Collection<TbQuejaResolucionSunassMesesRefacturarConceptos> getTbQuejaResolucionSunassMesesRefacturarConceptosCollection() {
        return tbQuejaMesesRefacturarConceptosCollection;
    }

    public void setTbQuejaResolucionSunassMesesRefacturarConceptosCollection(Collection<TbQuejaResolucionSunassMesesRefacturarConceptos> tbQuejaMesesRefacturarConceptosCollection) {
        this.tbQuejaMesesRefacturarConceptosCollection = tbQuejaMesesRefacturarConceptosCollection;
    }

    public TbQueja getTbQueja() {
        return tbQueja;
    }

    public void setTbQueja(TbQueja tbQueja) {
        this.tbQueja = tbQueja;
    }
    
    @Override
    public int hashCode() {
        int hash = 0;
        hash += (idCorrQuejaResolucionSunassMesesRefacturar != null ? idCorrQuejaResolucionSunassMesesRefacturar.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof TbQuejaResolucionSunassMesesRefacturar)) {
            return false;
        }
        TbQuejaResolucionSunassMesesRefacturar other = (TbQuejaResolucionSunassMesesRefacturar) object;
        if ((this.idCorrQuejaResolucionSunassMesesRefacturar == null && other.idCorrQuejaResolucionSunassMesesRefacturar != null) || (this.idCorrQuejaResolucionSunassMesesRefacturar != null && !this.idCorrQuejaResolucionSunassMesesRefacturar.equals(other.idCorrQuejaResolucionSunassMesesRefacturar))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "entidades.TbQuejaResolucionSunassMesesRefacturar[ idCorrQuejaResolucionSunassMesesRefacturar=" + idCorrQuejaResolucionSunassMesesRefacturar + " ]";
    }
    
}
