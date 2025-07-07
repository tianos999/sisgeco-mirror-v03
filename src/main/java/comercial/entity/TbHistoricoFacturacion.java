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
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.JoinColumns;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.NamedQueries;
import jakarta.persistence.NamedQuery;
import jakarta.persistence.OneToMany;
import jakarta.persistence.SequenceGenerator;
import jakarta.persistence.Table;
import jakarta.persistence.Temporal;
import jakarta.persistence.TemporalType;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import javax.xml.bind.annotation.XmlRootElement;
import javax.xml.bind.annotation.XmlTransient;

/**
 *
 * @author luico
 */
@Entity
@Table(name = "tb_historico_facturacion")
@XmlRootElement
@NamedQueries({
    @NamedQuery(name = "TbHistoricoFacturacion.findAll", query = "SELECT t FROM TbHistoricoFacturacion t"),
    @NamedQuery(name = "TbHistoricoFacturacion.findByIdCorrHistoricoFacturacion", query = "SELECT t FROM TbHistoricoFacturacion t WHERE t.idCorrHistoricoFacturacion = :idCorrHistoricoFacturacion"),
    @NamedQuery(name = "TbHistoricoFacturacion.findByIdOrigenFacturacionT", query = "SELECT t FROM TbHistoricoFacturacion t WHERE t.idOrigenFacturacionT = :idOrigenFacturacionT"),
    @NamedQuery(name = "TbHistoricoFacturacion.findByIdEstadoFacturacionT", query = "SELECT t FROM TbHistoricoFacturacion t WHERE t.idEstadoFacturacionT = :idEstadoFacturacionT"),
    @NamedQuery(name = "TbHistoricoFacturacion.findByFechaFacturacion", query = "SELECT t FROM TbHistoricoFacturacion t WHERE t.fechaFacturacion = :fechaFacturacion"),
    @NamedQuery(name = "TbHistoricoFacturacion.findByCodigoCargo", query = "SELECT t FROM TbHistoricoFacturacion t WHERE t.codigoCargo = :codigoCargo"),
    @NamedQuery(name = "TbHistoricoFacturacion.findByConceptoCargo", query = "SELECT t FROM TbHistoricoFacturacion t WHERE t.conceptoCargo = :conceptoCargo"),
    @NamedQuery(name = "TbHistoricoFacturacion.findByMontoCargado", query = "SELECT t FROM TbHistoricoFacturacion t WHERE t.montoCargado = :montoCargado"),
    @NamedQuery(name = "TbHistoricoFacturacion.findByImponible", query = "SELECT t FROM TbHistoricoFacturacion t WHERE t.imponible = :imponible"),
    @NamedQuery(name = "TbHistoricoFacturacion.findByNumCuota", query = "SELECT t FROM TbHistoricoFacturacion t WHERE t.numCuota = :numCuota"),
    @NamedQuery(name = "TbHistoricoFacturacion.findByTotalCuotas", query = "SELECT t FROM TbHistoricoFacturacion t WHERE t.totalCuotas = :totalCuotas")})
public class TbHistoricoFacturacion implements Serializable {
    private static final long serialVersionUID = 1L;
    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "myGeneradorTbHistoricoFacturacion")
    @SequenceGenerator(name = "myGeneradorTbHistoricoFacturacion", sequenceName = "se_corr_historico_facturacion", allocationSize = 1)
    @Basic(optional = false)
    @NotNull
    @Column(name = "id_corr_historico_facturacion")
    private Long idCorrHistoricoFacturacion;
    @Basic(optional = false)
    @NotNull
    @Column(name = "id_origen_facturacion_t")
    private long idOrigenFacturacionT;
    @Basic(optional = false)
    @NotNull
    @Column(name = "id_estado_facturacion_t")
    private long idEstadoFacturacionT;
    @Basic(optional = false)
    @NotNull
    @Column(name = "fecha_facturacion")
    @Temporal(TemporalType.TIMESTAMP)
    private Date fechaFacturacion;
    @Basic(optional = false)
    @NotNull
    @Column(name = "codigo_cargo")
    private long codigoCargo;
    @Basic(optional = false)
    @NotNull
    @Size(min = 1, max = 50)
    @Column(name = "concepto_cargo")
    private String conceptoCargo;
    // @Max(value=?)  @Min(value=?)//if you know range of your decimal fields consider using these annotations to enforce field validation
    @Basic(optional = false)
    @NotNull
    @Column(name = "monto_cargado")
    private BigDecimal montoCargado;
    @Basic(optional = false)
    @NotNull
    @Column(name = "imponible")
    private boolean imponible;
    @Basic(optional = false)
    @NotNull
    @Column(name = "num_cuota")
    private int numCuota;
    @Basic(optional = false)
    @NotNull
    @Column(name = "total_cuotas")
    private int totalCuotas;
    @Column(name = "id_corr_categoria")
    private Long idCorrCategoria;
    @OneToMany(mappedBy = "tbHistoricoFacturacion")
    private Collection<TbCargosSuministro> tbCargosSuministroCollection;
    @JoinColumn(name = "num_unidad_uso", referencedColumnName = "num_unidad_uso")
    @ManyToOne
    private TbUnidadUso tbUnidadUso;
    @JoinColumn(name = "num_inscripcion", referencedColumnName = "num_inscripcion")
    @ManyToOne(optional = false)
    private TbSuministro tbSuministro;
    @JoinColumn(name = "id_corr_recfac", referencedColumnName = "id_corr_recfac")
    @ManyToOne
    private TbReciboFacturacion tbReciboFacturacion;
    @JoinColumns({
        @JoinColumn(name = "id_periodo_anio", referencedColumnName = "id_periodo_anio"),
        @JoinColumn(name = "id_periodo_mes", referencedColumnName = "id_periodo_mes")})
    @ManyToOne(optional = false)
    private TbPeriodo tbPeriodo;
    @JoinColumn(name = "num_historico_consumo", referencedColumnName = "num_historico_consumo")
    @ManyToOne
    private TbHistoricoConsumos tbHistoricoConsumos;
    @JoinColumn(name = "id_corr_convenios", referencedColumnName = "id_corr_convenios")
    @ManyToOne
    private TbConvenio tbConvenio;

    public TbHistoricoFacturacion() {
    }

    public TbHistoricoFacturacion(Long idCorrHistoricoFacturacion) {
        this.idCorrHistoricoFacturacion = idCorrHistoricoFacturacion;
    }

    public TbHistoricoFacturacion(Long idCorrHistoricoFacturacion, long idOrigenFacturacionT, long idEstadoFacturacionT, Date fechaFacturacion, long codigoCargo, String conceptoCargo, BigDecimal montoCargado, boolean imponible, int numCuota, int totalCuotas) {
        this.idCorrHistoricoFacturacion = idCorrHistoricoFacturacion;
        this.idOrigenFacturacionT = idOrigenFacturacionT;
        this.idEstadoFacturacionT = idEstadoFacturacionT;
        this.fechaFacturacion = fechaFacturacion;
        this.codigoCargo = codigoCargo;
        this.conceptoCargo = conceptoCargo;
        this.montoCargado = montoCargado;
        this.imponible = imponible;
        this.numCuota = numCuota;
        this.totalCuotas = totalCuotas;
    }

    public Long getIdCorrHistoricoFacturacion() {
        return idCorrHistoricoFacturacion;
    }

    public void setIdCorrHistoricoFacturacion(Long idCorrHistoricoFacturacion) {
        this.idCorrHistoricoFacturacion = idCorrHistoricoFacturacion;
    }

    public long getIdOrigenFacturacionT() {
        return idOrigenFacturacionT;
    }

    public void setIdOrigenFacturacionT(long idOrigenFacturacionT) {
        this.idOrigenFacturacionT = idOrigenFacturacionT;
    }

    public long getIdEstadoFacturacionT() {
        return idEstadoFacturacionT;
    }

    public void setIdEstadoFacturacionT(long idEstadoFacturacionT) {
        this.idEstadoFacturacionT = idEstadoFacturacionT;
    }

    public Date getFechaFacturacion() {
        return fechaFacturacion;
    }

    public void setFechaFacturacion(Date fechaFacturacion) {
        this.fechaFacturacion = fechaFacturacion;
    }

    public long getCodigoCargo() {
        return codigoCargo;
    }

    public void setCodigoCargo(long codigoCargo) {
        this.codigoCargo = codigoCargo;
    }

    public String getConceptoCargo() {
        return conceptoCargo;
    }

    public void setConceptoCargo(String conceptoCargo) {
        this.conceptoCargo = conceptoCargo;
    }

    public BigDecimal getMontoCargado() {
        return montoCargado;
    }

    public void setMontoCargado(BigDecimal montoCargado) {
        this.montoCargado = montoCargado;
    }

    public boolean getImponible() {
        return imponible;
    }

    public void setImponible(boolean imponible) {
        this.imponible = imponible;
    }

    public int getNumCuota() {
        return numCuota;
    }

    public void setNumCuota(int numCuota) {
        this.numCuota = numCuota;
    }

    public int getTotalCuotas() {
        return totalCuotas;
    }

    public void setTotalCuotas(int totalCuotas) {
        this.totalCuotas = totalCuotas;
    }
    
    public Long getIdCorrCategoria() {
        return idCorrCategoria;
    }

    public void setIdCorrCategoria(Long idCorrCategoria) {
        this.idCorrCategoria = idCorrCategoria;
    }
    
    @XmlTransient
    public Collection<TbCargosSuministro> getTbCargosSuministroCollection() {
        return tbCargosSuministroCollection;
    }

    public void setTbCargosSuministroCollection(Collection<TbCargosSuministro> tbCargosSuministroCollection) {
        this.tbCargosSuministroCollection = tbCargosSuministroCollection;
    }

    public TbUnidadUso getTbUnidadUso() {
        return tbUnidadUso;
    }

    public void setTbUnidadUso(TbUnidadUso tbUnidadUso) {
        this.tbUnidadUso = tbUnidadUso;
    }

    public TbSuministro getTbSuministro() {
        return tbSuministro;
    }

    public void setTbSuministro(TbSuministro tbSuministro) {
        this.tbSuministro = tbSuministro;
    }

    public TbReciboFacturacion getTbReciboFacturacion() {
        return tbReciboFacturacion;
    }

    public void setTbReciboFacturacion(TbReciboFacturacion tbReciboFacturacion) {
        this.tbReciboFacturacion = tbReciboFacturacion;
    }

    public TbPeriodo getTbPeriodo() {
        return tbPeriodo;
    }

    public void setTbPeriodo(TbPeriodo tbPeriodo) {
        this.tbPeriodo = tbPeriodo;
    }

    public TbHistoricoConsumos getTbHistoricoConsumos() {
        return tbHistoricoConsumos;
    }

    public void setTbHistoricoConsumos(TbHistoricoConsumos tbHistoricoConsumos) {
        this.tbHistoricoConsumos = tbHistoricoConsumos;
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
        hash += (idCorrHistoricoFacturacion != null ? idCorrHistoricoFacturacion.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof TbHistoricoFacturacion)) {
            return false;
        }
        TbHistoricoFacturacion other = (TbHistoricoFacturacion) object;
        if ((this.idCorrHistoricoFacturacion == null && other.idCorrHistoricoFacturacion != null) || (this.idCorrHistoricoFacturacion != null && !this.idCorrHistoricoFacturacion.equals(other.idCorrHistoricoFacturacion))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "d.TbHistoricoFacturacion[ idCorrHistoricoFacturacion=" + idCorrHistoricoFacturacion + " ]";
    }
    
}
