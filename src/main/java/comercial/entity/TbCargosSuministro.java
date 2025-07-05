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
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.NamedQueries;
import jakarta.persistence.NamedQuery;
import jakarta.persistence.SequenceGenerator;
import jakarta.persistence.Table;
import jakarta.persistence.Temporal;
import jakarta.persistence.TemporalType;
import jakarta.validation.constraints.NotNull;
import javax.xml.bind.annotation.XmlRootElement;
import javax.xml.bind.annotation.XmlTransient;

/**
 *
 * @author luico
 */
@Entity
@Table(name = "tb_cargos_suministro")
@XmlRootElement
@NamedQueries({
    @NamedQuery(name = "TbCargosSuministro.findAll", query = "SELECT t FROM TbCargosSuministro t"),
    @NamedQuery(name = "TbCargosSuministro.findByIdCorrCargosSuministro", query = "SELECT t FROM TbCargosSuministro t WHERE t.idCorrCargosSuministro = :idCorrCargosSuministro"),
    @NamedQuery(name = "TbCargosSuministro.findByMonto", query = "SELECT t FROM TbCargosSuministro t WHERE t.monto = :monto")})
public class TbCargosSuministro implements Serializable {

    private static final long serialVersionUID = 1L;
    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "myGeneradorTbCargosSuministro")
    @SequenceGenerator(name = "myGeneradorTbCargosSuministro", sequenceName = "se_corr_cargos_suministro", allocationSize = 1)
    @Basic(optional = false)
    @NotNull
    @Column(name = "id_corr_cargos_suministro")
    private Long idCorrCargosSuministro;
    // @Max(value=?)  @Min(value=?)//if you know range of your decimal fields consider using these annotations to enforce field validation
    @Basic(optional = false)
    @NotNull
    @Column(name = "monto")
    private BigDecimal monto;
    @JoinColumn(name = "num_inscripcion", referencedColumnName = "num_inscripcion")
    @ManyToOne(optional = false)
    private TbSuministro tbSuministro;
    @JoinColumn(name = "id_corr_historico_facturacion", referencedColumnName = "id_corr_historico_facturacion")
    @ManyToOne
    private TbHistoricoFacturacion tbHistoricoFacturacion;
    @JoinColumn(name = "id_concepto", referencedColumnName = "id_concepto")
    @ManyToOne(optional = false)
    private TbConceptos tbConceptos;
    @Column(name = "id_periodo_anio")
    private int idPeriodoAnio;
    @Column(name = "id_periodo_mes")
    private int idPeriodoMes;
    @Column(name = "id_estado_cargo_t")
    private String idEstadoCargoT;
    @Basic(optional = false)
    @Column(name = "fecha_registro")
    @Temporal(TemporalType.TIMESTAMP)
    private Date fechaRegistro;
    @Basic(optional = false)
    @Column(name = "id_usuario_registro")
    private String idUsuarioRegistro;
    @JoinColumn(name = "id_corr_compra_vales", referencedColumnName = "id_corr_compra_vales")
    @ManyToOne(fetch = FetchType.LAZY)
    private TbCompraVales tbCompraVales;
    @JoinColumn(name = "id_corr_reccol", referencedColumnName = "id_corr_reccol")
    @ManyToOne(fetch = FetchType.LAZY)
    private TbReciboColateral tbReciboColateral;
    @JoinColumn(name = "id_corr_recfac_generacion", referencedColumnName = "id_corr_recfac")
    @ManyToOne
    private TbReciboFacturacion tbReciboFacturacion;
    @Column(name = "num_solicitud")
    private Long numSolicitud;
    @Column(name = "num_servicio")
    private Integer numServicio;
    @Column(name = "observacion")
    private String observacion;
    @Column(name = "id_accion")
    private Long idAccion;

    public TbCargosSuministro() {
    }

    public int getIdPeriodoAnio() {
        return idPeriodoAnio;
    }

    public void setIdPeriodoAnio(int idPeriodoAnio) {
        this.idPeriodoAnio = idPeriodoAnio;
    }

    public int getIdPeriodoMes() {
        return idPeriodoMes;
    }

    public void setIdPeriodoMes(int idPeriodoMes) {
        this.idPeriodoMes = idPeriodoMes;
    }

    public TbCargosSuministro(Long idCorrCargosSuministro) {
        this.idCorrCargosSuministro = idCorrCargosSuministro;
    }

    public TbCargosSuministro(Long idCorrCargosSuministro, BigDecimal monto) {
        this.idCorrCargosSuministro = idCorrCargosSuministro;
        this.monto = monto;
    }

    public Long getIdCorrCargosSuministro() {
        return idCorrCargosSuministro;
    }

    public void setIdCorrCargosSuministro(Long idCorrCargosSuministro) {
        this.idCorrCargosSuministro = idCorrCargosSuministro;
    }

    public BigDecimal getMonto() {
        return monto;
    }

    public void setMonto(BigDecimal monto) {
        this.monto = monto;
    }

    public TbSuministro getTbSuministro() {
        return tbSuministro;
    }

    public void setTbSuministro(TbSuministro tbSuministro) {
        this.tbSuministro = tbSuministro;
    }

    public TbHistoricoFacturacion getTbHistoricoFacturacion() {
        return tbHistoricoFacturacion;
    }

    public void setTbHistoricoFacturacion(TbHistoricoFacturacion tbHistoricoFacturacion) {
        this.tbHistoricoFacturacion = tbHistoricoFacturacion;
    }

    public TbConceptos getTbConceptos() {
        return tbConceptos;
    }

    public void setTbConceptos(TbConceptos tbConceptos) {
        this.tbConceptos = tbConceptos;
    }

    public Date getFechaRegistro() {
        return fechaRegistro;
    }

    public void setFechaRegistro(Date fechaRegistro) {
        this.fechaRegistro = fechaRegistro;
    }

    public String getIdUsuarioRegistro() {
        return idUsuarioRegistro;
    }

    public void setIdUsuarioRegistro(String idUsuarioRegistro) {
        this.idUsuarioRegistro = idUsuarioRegistro;
    }

    public TbCompraVales getTbCompraVales() {
        return tbCompraVales;
    }

    public void setTbCompraVales(TbCompraVales tbCompraVales) {
        this.tbCompraVales = tbCompraVales;
    }

    public TbReciboColateral getTbReciboColateral() {
        return tbReciboColateral;
    }

    public void setTbReciboColateral(TbReciboColateral tbReciboColateral) {
        this.tbReciboColateral = tbReciboColateral;
    }
    
    public TbReciboFacturacion getTbReciboFacturacion() {
        return tbReciboFacturacion;
    }

    public void setTbReciboFacturacion(TbReciboFacturacion tbReciboFacturacion) {
        this.tbReciboFacturacion = tbReciboFacturacion;
    }
    
    public Long getNumSolicitud() {
        return numSolicitud;
    }

    public void setNumSolicitud(Long numSolicitud) {
        this.numSolicitud = numSolicitud;
    }

    public Integer getNumServicio() {
        return numServicio;
    }

    public void setNumServicio(Integer numServicio) {
        this.numServicio = numServicio;
    }

    public String getIdEstadoCargoT() {
        return idEstadoCargoT;
    }

    public void setIdEstadoCargoT(String idEstadoCargoT) {
        this.idEstadoCargoT = idEstadoCargoT;
    }

    public String getObservacion() {
        return observacion;
    }

    public void setObservacion(String observacion) {
        this.observacion = observacion;
    }

    public Long getIdAccion() {
        return idAccion;
    }

    public void setIdAccion(Long idAccion) {
        this.idAccion = idAccion;
    }

    @Override
    public int hashCode() {
        int hash = 0;
        hash += (idCorrCargosSuministro != null ? idCorrCargosSuministro.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof TbCargosSuministro)) {
            return false;
        }
        TbCargosSuministro other = (TbCargosSuministro) object;
        if ((this.idCorrCargosSuministro == null && other.idCorrCargosSuministro != null) || (this.idCorrCargosSuministro != null && !this.idCorrCargosSuministro.equals(other.idCorrCargosSuministro))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "a.TbCargosSuministro[ idCorrCargosSuministro=" + idCorrCargosSuministro + " ]";
    }
}
