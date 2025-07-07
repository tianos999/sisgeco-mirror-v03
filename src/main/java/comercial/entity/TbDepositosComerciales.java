/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */

package comercial.entity;

import java.io.Serializable;
import java.util.Collection;
import java.util.Date;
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
import jakarta.persistence.Temporal;
import jakarta.persistence.TemporalType;
import jakarta.validation.constraints.NotNull;
import javax.xml.bind.annotation.XmlRootElement;
import javax.xml.bind.annotation.XmlTransient;

/**
 *
 * @author jacostap
 */
@Entity
@Table(name = "tb_depositos_comerciales")
@XmlRootElement
@NamedQueries({
    @NamedQuery(name = "TbDepositosComerciales.findAll", query = "SELECT t FROM TbDepositosComerciales t"),
    @NamedQuery(name = "TbDepositosComerciales.findByIdCorrDepositosComerciales", query = "SELECT t FROM TbDepositosComerciales t WHERE t.idCorrDepositosComerciales = :idCorrDepositosComerciales"),
    @NamedQuery(name = "TbDepositosComerciales.findByIdEstadoDepositoComercialT", query = "SELECT t FROM TbDepositosComerciales t WHERE t.idEstadoDepositoComercialT = :idEstadoDepositoComercialT"),
    @NamedQuery(name = "TbDepositosComerciales.findByFechaGeneracion", query = "SELECT t FROM TbDepositosComerciales t WHERE t.fechaGeneracion = :fechaGeneracion"),
    @NamedQuery(name = "TbDepositosComerciales.findByIdUsuarioGeneracion", query = "SELECT t FROM TbDepositosComerciales t WHERE t.idUsuarioGeneracion = :idUsuarioGeneracion"),
    @NamedQuery(name = "TbDepositosComerciales.findByFechaRemito", query = "SELECT t FROM TbDepositosComerciales t WHERE t.fechaRemito = :fechaRemito"),
    @NamedQuery(name = "TbDepositosComerciales.findByIdUsuarioRemito", query = "SELECT t FROM TbDepositosComerciales t WHERE t.idUsuarioRemito = :idUsuarioRemito"),
    @NamedQuery(name = "TbDepositosComerciales.findByFechaRegistroVouchers", query = "SELECT t FROM TbDepositosComerciales t WHERE t.fechaRegistroVouchers = :fechaRegistroVouchers"),
    @NamedQuery(name = "TbDepositosComerciales.findByIdUsuarioRegistroVouchers", query = "SELECT t FROM TbDepositosComerciales t WHERE t.idUsuarioRegistroVouchers = :idUsuarioRegistroVouchers")})
public class TbDepositosComerciales implements Serializable {
    private static final long serialVersionUID = 1L;
    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE,generator="myGeneradorTbDepositosComerciales")
    @SequenceGenerator(name="myGeneradorTbDepositosComerciales", sequenceName="tb_depositos_comerciales_id_corr_depositos_comerciales_seq",allocationSize=1)
    @Basic(optional = false)
    @Column(name = "id_corr_depositos_comerciales")
    private Long idCorrDepositosComerciales;
    @Basic(optional = false)
    @Column(name = "id_estado_deposito_comercial_t")
    private long idEstadoDepositoComercialT;
    @Basic(optional = false)
    @Column(name = "fecha_generacion")
    @Temporal(TemporalType.TIMESTAMP)
    private Date fechaGeneracion;
    @Basic(optional = false)
    @Column(name = "id_usuario_generacion")
    private String idUsuarioGeneracion;
    @Column(name = "fecha_remito")
    @Temporal(TemporalType.TIMESTAMP)
    private Date fechaRemito;
    @Column(name = "id_usuario_remito")
    private String idUsuarioRemito;
    @Column(name = "fecha_registro_vouchers")
    @Temporal(TemporalType.TIMESTAMP)
    private Date fechaRegistroVouchers;
    @Column(name = "id_usuario_registro_vouchers")
    private String idUsuarioRegistroVouchers;
    @Basic(optional = false)
    @NotNull
    @Column(name = "fecha_recaudacion")
    @Temporal(TemporalType.DATE)
    private Date fechaRecaudacion;    
    @Column(name = "id_usuario_anulacion")
    private String idUsuarioAnulacion;
    @Column(name = "fecha_anulacion")
    @Temporal(TemporalType.TIMESTAMP)
    private Date fechaAnulacion;
    @OneToMany(mappedBy = "tbDepositosComerciales")
    private Collection<TbRecaudacionDiaria> tbRecaudacionDiariaCollection;
    @OneToMany(cascade = CascadeType.ALL, mappedBy = "tbDepositosComerciales")
    private Collection<TbDepositosComercialesVouchersBancarios> tbDepositosComercialesVouchersBancariosCollection;
    @OneToMany(cascade = CascadeType.ALL, mappedBy = "tbDepositosComerciales")
    private Collection<TbDepositosComercialesRemitoDetalle> tbDepositosComercialesRemitoDetalleCollection;
    @JoinColumn(name = "id_corr_oficina_recaudacion", referencedColumnName = "id_corr_oficina_recaudacion")
    @ManyToOne(optional = false)
    private TbOficinaRecaudacion tbOficinaRecaudacion;
    @JoinColumn(name = "id_corr_cars", referencedColumnName = "id_corr_cars")
    @ManyToOne
    private TbCars tbCars;
    public TbDepositosComerciales() {
    }

    public TbDepositosComerciales(Long idCorrDepositosComerciales) {
        this.idCorrDepositosComerciales = idCorrDepositosComerciales;
    }

    public TbDepositosComerciales(Long idCorrDepositosComerciales, long idEstadoDepositoComercialT, Date fechaGeneracion, String idUsuarioGeneracion) {
        this.idCorrDepositosComerciales = idCorrDepositosComerciales;
        this.idEstadoDepositoComercialT = idEstadoDepositoComercialT;
        this.fechaGeneracion = fechaGeneracion;
        this.idUsuarioGeneracion = idUsuarioGeneracion;
    }

    public Long getIdCorrDepositosComerciales() {
        return idCorrDepositosComerciales;
    }

    public void setIdCorrDepositosComerciales(Long idCorrDepositosComerciales) {
        this.idCorrDepositosComerciales = idCorrDepositosComerciales;
    }

    public long getIdEstadoDepositoComercialT() {
        return idEstadoDepositoComercialT;
    }

    public void setIdEstadoDepositoComercialT(long idEstadoDepositoComercialT) {
        this.idEstadoDepositoComercialT = idEstadoDepositoComercialT;
    }
    
    public Date getFechaGeneracion() {
        return fechaGeneracion;
    }

    public void setFechaGeneracion(Date fechaGeneracion) {
        this.fechaGeneracion = fechaGeneracion;
    }

    public String getIdUsuarioGeneracion() {
        return idUsuarioGeneracion;
    }

    public void setIdUsuarioGeneracion(String idUsuarioGeneracion) {
        this.idUsuarioGeneracion = idUsuarioGeneracion;
    }

    public Date getFechaRemito() {
        return fechaRemito;
    }

    public void setFechaRemito(Date fechaRemito) {
        this.fechaRemito = fechaRemito;
    }

    public String getIdUsuarioRemito() {
        return idUsuarioRemito;
    }

    public void setIdUsuarioRemito(String idUsuarioRemito) {
        this.idUsuarioRemito = idUsuarioRemito;
    }

    public Date getFechaRegistroVouchers() {
        return fechaRegistroVouchers;
    }

    public void setFechaRegistroVouchers(Date fechaRegistroVouchers) {
        this.fechaRegistroVouchers = fechaRegistroVouchers;
    }

    public String getIdUsuarioRegistroVouchers() {
        return idUsuarioRegistroVouchers;
    }

    public void setIdUsuarioRegistroVouchers(String idUsuarioRegistroVouchers) {
        this.idUsuarioRegistroVouchers = idUsuarioRegistroVouchers;
    }
    
    public TbOficinaRecaudacion getTbOficinaRecaudacion() {
        return tbOficinaRecaudacion;
    }

    public void setTbOficinaRecaudacion(TbOficinaRecaudacion tbOficinaRecaudacion) {
        this.tbOficinaRecaudacion = tbOficinaRecaudacion;
    }

    public void setFechaRecaudacion(Date fechaRecaudacion) {
        this.fechaRecaudacion = fechaRecaudacion;
    }

    public Date getFechaRecaudacion() {
        return fechaRecaudacion;
    }

    public String getIdUsuarioAnulacion() {
        return idUsuarioAnulacion;
    }

    public void setIdUsuarioAnulacion(String idUsuarioAnulacion) {
        this.idUsuarioAnulacion = idUsuarioAnulacion;
    }

    public Date getFechaAnulacion() {
        return fechaAnulacion;
    }

    public void setFechaAnulacion(Date fechaAnulacion) {
        this.fechaAnulacion = fechaAnulacion;
    }

    public TbCars getTbCars() {
        return tbCars;
    }

    public void setTbCars(TbCars tbCars) {
        this.tbCars = tbCars;
    }
    
    @XmlTransient
    public Collection<TbRecaudacionDiaria> getTbRecaudacionDiariaCollection() {
        return tbRecaudacionDiariaCollection;
    }

    public void setTbRecaudacionDiariaCollection(Collection<TbRecaudacionDiaria> tbRecaudacionDiariaCollection) {
        this.tbRecaudacionDiariaCollection = tbRecaudacionDiariaCollection;
    }

    @XmlTransient
    public Collection<TbDepositosComercialesVouchersBancarios> getTbDepositosComercialesVouchersBancariosCollection() {
        return tbDepositosComercialesVouchersBancariosCollection;
    }

    public void setTbDepositosComercialesVouchersBancariosCollection(Collection<TbDepositosComercialesVouchersBancarios> tbDepositosComercialesVouchersBancariosCollection) {
        this.tbDepositosComercialesVouchersBancariosCollection = tbDepositosComercialesVouchersBancariosCollection;
    }
    
    @XmlTransient
    public Collection<TbDepositosComercialesRemitoDetalle> getTbDepositosComercialesRemitoDetalleCollection() {
        return tbDepositosComercialesRemitoDetalleCollection;
    }

    public void setTbDepositosComercialesRemitoDetalleCollection(Collection<TbDepositosComercialesRemitoDetalle> tbDepositosComercialesRemitoDetalleCollection) {
        this.tbDepositosComercialesRemitoDetalleCollection = tbDepositosComercialesRemitoDetalleCollection;
    }
    
    @Override
    public int hashCode() {
        int hash = 0;
        hash += (idCorrDepositosComerciales != null ? idCorrDepositosComerciales.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof TbDepositosComerciales)) {
            return false;
        }
        TbDepositosComerciales other = (TbDepositosComerciales) object;
        if ((this.idCorrDepositosComerciales == null && other.idCorrDepositosComerciales != null) || (this.idCorrDepositosComerciales != null && !this.idCorrDepositosComerciales.equals(other.idCorrDepositosComerciales))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "entidades.TbDepositosComerciales[ idCorrDepositosComerciales=" + idCorrDepositosComerciales + " ]";
    }
    
}
