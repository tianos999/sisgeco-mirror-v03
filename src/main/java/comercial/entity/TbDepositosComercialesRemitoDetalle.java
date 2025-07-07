/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */

package comercial.entity;

import java.io.Serializable;
import java.math.BigDecimal;
import java.util.Date;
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
import jakarta.persistence.Temporal;
import jakarta.persistence.TemporalType;
import javax.xml.bind.annotation.XmlRootElement;

/**
 *
 * @author jacostap
 */
@Entity
@Table(name = "tb_depositos_comerciales_remito_detalle")
@XmlRootElement
@NamedQueries({
    @NamedQuery(name = "TbDepositosComercialesRemitoDetalle.findAll", query = "SELECT t FROM TbDepositosComercialesRemitoDetalle t"),
    @NamedQuery(name = "TbDepositosComercialesRemitoDetalle.findByIdCorrDepositosComercialesRemitoDetalle", query = "SELECT t FROM TbDepositosComercialesRemitoDetalle t WHERE t.idCorrDepositosComercialesRemitoDetalle = :idCorrDepositosComercialesRemitoDetalle"),
    @NamedQuery(name = "TbDepositosComercialesRemitoDetalle.findByIdRecaudador", query = "SELECT t FROM TbDepositosComercialesRemitoDetalle t WHERE t.idRecaudador = :idRecaudador"),
    @NamedQuery(name = "TbDepositosComercialesRemitoDetalle.findByIdDenominacionMonedaT", query = "SELECT t FROM TbDepositosComercialesRemitoDetalle t WHERE t.idDenominacionMonedaT = :idDenominacionMonedaT"),
    @NamedQuery(name = "TbDepositosComercialesRemitoDetalle.findByCantidad", query = "SELECT t FROM TbDepositosComercialesRemitoDetalle t WHERE t.cantidad = :cantidad"),
    @NamedQuery(name = "TbDepositosComercialesRemitoDetalle.findByMontoTotalDenominacionNuevoSol", query = "SELECT t FROM TbDepositosComercialesRemitoDetalle t WHERE t.montoTotalDenominacionNuevoSol = :montoTotalDenominacionNuevoSol")})
public class TbDepositosComercialesRemitoDetalle implements Serializable {
    private static final long serialVersionUID = 1L;
    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE,generator="myGeneradorTbDepositosComercialesRemitoDetalle")
    @SequenceGenerator(name="myGeneradorTbDepositosComercialesRemitoDetalle", sequenceName="tb_depositos_comerciales_remi_id_corr_depositos_comerciales_seq",allocationSize=1)
    @Basic(optional = false)
    @Column(name = "id_corr_depositos_comerciales_remito_detalle")
    private Long idCorrDepositosComercialesRemitoDetalle;
    @Basic(optional = false)
    @Column(name = "id_recaudador")
    private String idRecaudador;
    @Basic(optional = false)
    @Column(name = "id_denominacion_moneda_t")
    private String idDenominacionMonedaT;
    @Basic(optional = false)
    @Column(name = "cantidad")
    private int cantidad;
    @Basic(optional = false)
    @Column(name = "tiene_voucher")
    private Boolean tieneVoucher;
    // @Max(value=?)  @Min(value=?)//if you know range of your decimal fields consider using these annotations to enforce field validation
    @Basic(optional = false)
    @Column(name = "monto_total_denominacion_nuevo_sol")
    private BigDecimal montoTotalDenominacionNuevoSol;
    @JoinColumn(name = "id_corr_depositos_comerciales", referencedColumnName = "id_corr_depositos_comerciales")
    @ManyToOne(optional = false)
    private TbDepositosComerciales tbDepositosComerciales;
    @JoinColumn(name = "id_corr_cheque", referencedColumnName = "id_corr_cheque")
    @ManyToOne
    private TbCheque tbCheque;
    @Column(name = "fecha_asignacion_marcacion_recaudador")
    @Temporal(TemporalType.TIMESTAMP)
    private Date fechaAsignacionMarcacionRecaudador;

    public TbDepositosComercialesRemitoDetalle() {
    }

    public TbDepositosComercialesRemitoDetalle(Long idCorrDepositosComercialesRemitoDetalle) {
        this.idCorrDepositosComercialesRemitoDetalle = idCorrDepositosComercialesRemitoDetalle;
    }

    public TbDepositosComercialesRemitoDetalle(Long idCorrDepositosComercialesRemitoDetalle, String idRecaudador, String idDenominacionMonedaT, int cantidad, BigDecimal montoTotalDenominacionNuevoSol) {
        this.idCorrDepositosComercialesRemitoDetalle = idCorrDepositosComercialesRemitoDetalle;
        this.idRecaudador = idRecaudador;
        this.idDenominacionMonedaT = idDenominacionMonedaT;
        this.cantidad = cantidad;
        this.montoTotalDenominacionNuevoSol = montoTotalDenominacionNuevoSol;
    }

    public Long getIdCorrDepositosComercialesRemitoDetalle() {
        return idCorrDepositosComercialesRemitoDetalle;
    }

    public void setIdCorrDepositosComercialesRemitoDetalle(Long idCorrDepositosComercialesRemitoDetalle) {
        this.idCorrDepositosComercialesRemitoDetalle = idCorrDepositosComercialesRemitoDetalle;
    }

    public String getIdRecaudador() {
        return idRecaudador;
    }

    public void setIdRecaudador(String idRecaudador) {
        this.idRecaudador = idRecaudador;
    }

    public String getIdDenominacionMonedaT() {
        return idDenominacionMonedaT;
    }

    public void setIdDenominacionMonedaT(String idDenominacionMonedaT) {
        this.idDenominacionMonedaT = idDenominacionMonedaT;
    }

    public int getCantidad() {
        return cantidad;
    }

    public void setCantidad(int cantidad) {
        this.cantidad = cantidad;
    }

    public Boolean getTieneVoucher() {
        return tieneVoucher;
    }

    public void setTieneVoucher(Boolean tieneVoucher) {
        this.tieneVoucher = tieneVoucher;
    }

    public BigDecimal getMontoTotalDenominacionNuevoSol() {
        return montoTotalDenominacionNuevoSol;
    }

    public void setMontoTotalDenominacionNuevoSol(BigDecimal montoTotalDenominacionNuevoSol) {
        this.montoTotalDenominacionNuevoSol = montoTotalDenominacionNuevoSol;
    }

    public TbDepositosComerciales getTbDepositosComerciales() {
        return tbDepositosComerciales;
    }

    public void setTbDepositosComerciales(TbDepositosComerciales tbDepositosComerciales) {
        this.tbDepositosComerciales = tbDepositosComerciales;
    }

    public TbCheque getTbCheque() {
        return tbCheque;
    }

    public void setTbCheque(TbCheque tbCheque) {
        this.tbCheque = tbCheque;
    }

    public Date getFechaAsignacionMarcacionRecaudador() {
        return fechaAsignacionMarcacionRecaudador;
    }

    public void setFechaAsignacionMarcacionRecaudador(Date fechaAsignacionMarcacionRecaudador) {
        this.fechaAsignacionMarcacionRecaudador = fechaAsignacionMarcacionRecaudador;
    }

    @Override
    public int hashCode() {
        int hash = 0;
        hash += (idCorrDepositosComercialesRemitoDetalle != null ? idCorrDepositosComercialesRemitoDetalle.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof TbDepositosComercialesRemitoDetalle)) {
            return false;
        }
        TbDepositosComercialesRemitoDetalle other = (TbDepositosComercialesRemitoDetalle) object;
        if ((this.idCorrDepositosComercialesRemitoDetalle == null && other.idCorrDepositosComercialesRemitoDetalle != null) || (this.idCorrDepositosComercialesRemitoDetalle != null && !this.idCorrDepositosComercialesRemitoDetalle.equals(other.idCorrDepositosComercialesRemitoDetalle))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "entidades.TbDepositosComercialesRemitoDetalle[ idCorrDepositosComercialesRemitoDetalle=" + idCorrDepositosComercialesRemitoDetalle + " ]";
    }
    
}
