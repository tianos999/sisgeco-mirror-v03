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
import jakarta.persistence.Table;
import javax.xml.bind.annotation.XmlRootElement;
import javax.xml.bind.annotation.XmlTransient;

/**
 *
 * @author cesar
 */
@Entity
@Table(name = "tb_solicitud_aplicacion_meses_refacturar")
@XmlRootElement
@NamedQueries({
    @NamedQuery(name = "TbSolicitudAplicacionMesesRefacturar.findAll", query = "SELECT t FROM TbSolicitudAplicacionMesesRefacturar t"),
    @NamedQuery(name = "TbSolicitudAplicacionMesesRefacturar.findByIdCorrSolicitudAplicacionMesesRefacturar", query = "SELECT t FROM TbSolicitudAplicacionMesesRefacturar t WHERE t.idCorrSolicitudAplicacionMesesRefacturar = :idCorrSolicitudAplicacionMesesRefacturar"),
    @NamedQuery(name = "TbSolicitudAplicacionMesesRefacturar.findByAnioReclamo", query = "SELECT t FROM TbSolicitudAplicacionMesesRefacturar t WHERE t.anioReclamo = :anioReclamo"),
    @NamedQuery(name = "TbSolicitudAplicacionMesesRefacturar.findByMesReclamo", query = "SELECT t FROM TbSolicitudAplicacionMesesRefacturar t WHERE t.mesReclamo = :mesReclamo"),
    @NamedQuery(name = "TbSolicitudAplicacionMesesRefacturar.findByMonto", query = "SELECT t FROM TbSolicitudAplicacionMesesRefacturar t WHERE t.monto = :monto"),
    @NamedQuery(name = "TbSolicitudAplicacionMesesRefacturar.findByIdTipoDocumentoPago", query = "SELECT t FROM TbSolicitudAplicacionMesesRefacturar t WHERE t.idTipoDocumentoPago = :idTipoDocumentoPago"),
    @NamedQuery(name = "TbSolicitudAplicacionMesesRefacturar.findByNumeroDocumento", query = "SELECT t FROM TbSolicitudAplicacionMesesRefacturar t WHERE t.numeroDocumento = :numeroDocumento"),
    @NamedQuery(name = "TbSolicitudAplicacionMesesRefacturar.findByVolumen", query = "SELECT t FROM TbSolicitudAplicacionMesesRefacturar t WHERE t.volumen = :volumen")})
public class TbSolicitudAplicacionMesesRefacturar implements Serializable {
    private static final long serialVersionUID = 1L;
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Basic(optional = false)
    @Column(name = "id_corr_solicitud_aplicacion_meses_refacturar")
    private Long idCorrSolicitudAplicacionMesesRefacturar;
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
    @JoinColumn(name = "id_corr_tb_solicitud_aplicacion", referencedColumnName = "id_corr_tb_solicitud_aplicacion")
    @ManyToOne(optional = false)
    private TbSolicitudAplicacion tbSolicitudAplicacion;
    @OneToMany(cascade = CascadeType.ALL, mappedBy = "tbSolicitudAplicacionMesesRefacturar")
    private Collection<TbSolicitudAplicacionMesesRefacturarConceptos> tbSolicitudAplicacionMesesRefacturarConceptosCollection;

    public TbSolicitudAplicacionMesesRefacturar() {
    }

    public TbSolicitudAplicacionMesesRefacturar(Long idCorrSolicitudAplicacionMesesRefacturar) {
        this.idCorrSolicitudAplicacionMesesRefacturar = idCorrSolicitudAplicacionMesesRefacturar;
    }

    public TbSolicitudAplicacionMesesRefacturar(Long idCorrSolicitudAplicacionMesesRefacturar, int anioReclamo, int mesReclamo, BigDecimal monto, int idTipoDocumentoPago, long numeroDocumento, int volumen) {
        this.idCorrSolicitudAplicacionMesesRefacturar = idCorrSolicitudAplicacionMesesRefacturar;
        this.anioReclamo = anioReclamo;
        this.mesReclamo = mesReclamo;
        this.monto = monto;
        this.idTipoDocumentoPago = idTipoDocumentoPago;
        this.numeroDocumento = numeroDocumento;
        this.volumen = volumen;
    }

    public Long getIdCorrSolicitudAplicacionMesesRefacturar() {
        return idCorrSolicitudAplicacionMesesRefacturar;
    }

    public void setIdCorrSolicitudAplicacionMesesRefacturar(Long idCorrSolicitudAplicacionMesesRefacturar) {
        this.idCorrSolicitudAplicacionMesesRefacturar = idCorrSolicitudAplicacionMesesRefacturar;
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

    public TbSolicitudAplicacion getTbSolicitudAplicacion() {
        return tbSolicitudAplicacion;
    }

    public void setTbSolicitudAplicacion(TbSolicitudAplicacion tbSolicitudAplicacion) {
        this.tbSolicitudAplicacion = tbSolicitudAplicacion;
    }

    public Short getIdTipoNotaGeneradaT() {
        return idTipoNotaGeneradaT;
    }

    public void setIdTipoNotaGeneradaT(Short idTipoNotaGeneradaT) {
        this.idTipoNotaGeneradaT = idTipoNotaGeneradaT;
    }

    public BigDecimal getMontoNota() {
        return montoNota;
    }

    public void setMontoNota(BigDecimal montoNota) {
        this.montoNota = montoNota;
    }
    
    @XmlTransient
    public Collection<TbSolicitudAplicacionMesesRefacturarConceptos> getTbSolicitudAplicacionMesesRefacturarConceptosCollection() {
        return tbSolicitudAplicacionMesesRefacturarConceptosCollection;
    }

    public void setTbSolicitudAplicacionMesesRefacturarConceptosCollection(Collection<TbSolicitudAplicacionMesesRefacturarConceptos> tbSolicitudAplicacionMesesRefacturarConceptosCollection) {
        this.tbSolicitudAplicacionMesesRefacturarConceptosCollection = tbSolicitudAplicacionMesesRefacturarConceptosCollection;
    }
    
    @Override
    public int hashCode() {
        int hash = 0;
        hash += (idCorrSolicitudAplicacionMesesRefacturar != null ? idCorrSolicitudAplicacionMesesRefacturar.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof TbSolicitudAplicacionMesesRefacturar)) {
            return false;
        }
        TbSolicitudAplicacionMesesRefacturar other = (TbSolicitudAplicacionMesesRefacturar) object;
        if ((this.idCorrSolicitudAplicacionMesesRefacturar == null && other.idCorrSolicitudAplicacionMesesRefacturar != null) || (this.idCorrSolicitudAplicacionMesesRefacturar != null && !this.idCorrSolicitudAplicacionMesesRefacturar.equals(other.idCorrSolicitudAplicacionMesesRefacturar))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "pack.TbSolicitudAplicacionMesesRefacturar[ idCorrSolicitudAplicacionMesesRefacturar=" + idCorrSolicitudAplicacionMesesRefacturar + " ]";
    }
    
}
