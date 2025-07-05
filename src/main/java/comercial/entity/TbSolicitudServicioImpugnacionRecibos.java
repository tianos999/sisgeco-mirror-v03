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
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.NamedQueries;
import jakarta.persistence.NamedQuery;
import jakarta.persistence.Table;
import jakarta.persistence.Temporal;
import jakarta.persistence.TemporalType;
import javax.xml.bind.annotation.XmlRootElement;

/**
 *
 * @author Pk
 */
@Entity
@Table(name = "tb_solicitud_servicio_impugnacion_recibos")
@XmlRootElement
@NamedQueries({
    @NamedQuery(name = "TbSolicitudServicioImpugnacionRecibos.findAll", query = "SELECT t FROM TbSolicitudServicioImpugnacionRecibos t")
    , @NamedQuery(name = "TbSolicitudServicioImpugnacionRecibos.findByNumRecibo", query = "SELECT t FROM TbSolicitudServicioImpugnacionRecibos t WHERE t.numRecibo = :numRecibo")
    , @NamedQuery(name = "TbSolicitudServicioImpugnacionRecibos.findByIdTipoReciboT", query = "SELECT t FROM TbSolicitudServicioImpugnacionRecibos t WHERE t.idTipoReciboT = :idTipoReciboT")
    , @NamedQuery(name = "TbSolicitudServicioImpugnacionRecibos.findByIdCorrRecibo", query = "SELECT t FROM TbSolicitudServicioImpugnacionRecibos t WHERE t.idCorrRecibo = :idCorrRecibo")
    , @NamedQuery(name = "TbSolicitudServicioImpugnacionRecibos.findByIdEstadoReciboT", query = "SELECT t FROM TbSolicitudServicioImpugnacionRecibos t WHERE t.idEstadoReciboT = :idEstadoReciboT")
    , @NamedQuery(name = "TbSolicitudServicioImpugnacionRecibos.findByFechaEmision", query = "SELECT t FROM TbSolicitudServicioImpugnacionRecibos t WHERE t.fechaEmision = :fechaEmision")
    , @NamedQuery(name = "TbSolicitudServicioImpugnacionRecibos.findByMonto", query = "SELECT t FROM TbSolicitudServicioImpugnacionRecibos t WHERE t.monto = :monto")})
public class TbSolicitudServicioImpugnacionRecibos implements Serializable {

    private static final long serialVersionUID = 1L;
    
    @Id
    @Basic(optional = false)
    @Column(name = "num_recibo")
//    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "myGeneradorTbSolicitudServicioImpugnacionRecibos")
//    @SequenceGenerator(name = "myGeneradorTbSolicitudServicioImpugnacionRecibos", sequenceName = "se_solicitud_servicio_impugnacion_recibos", allocationSize = 1)       
    private Long numRecibo;
    @Basic(optional = false)
    @Column(name = "id_tipo_recibo_t")
    private String idTipoReciboT;
    @Basic(optional = false)
    @Column(name = "des_tipo_recibo_t")
    private String desTipoReciboT;
    @Basic(optional = false)
    @Column(name = "id_corr_recibo")
    private long idCorrRecibo;
    @Basic(optional = false)
    @Column(name = "codigo_recibo")
    private String codigoRecibo;
    @Basic(optional = false)
    @Column(name = "id_estado_recibo_t")
    private String idEstadoReciboT;
    @Basic(optional = false)
    @Column(name = "des_estado_recibo_t")
    private String desEstadoReciboT;
    @Basic(optional = false)
    @Column(name = "fecha_emision")
    @Temporal(TemporalType.TIMESTAMP)
    private Date fechaEmision;
    
    @Column(name = "anio_facturacion")
    private Integer anioFacturacion;       
    @Column(name = "mes_facturacion")
    private Integer mesFacturacion;
    
    // @Max(value=?)  @Min(value=?)//if you know range of your decimal fields consider using these annotations to enforce field validation
    @Basic(optional = false)
    @Column(name = "monto")
    private BigDecimal monto;
    @Column(name = "volumen")
    private Integer volumen;
    
    @JoinColumn(name = "num_solicitud_servicio_impugnacion", referencedColumnName = "num_solicitud_servicio_impugnacion")
    @ManyToOne(optional = false)
    private TbSolicitudServicioImpugnacion tbSolicitudServicioImpugnacion;
    @JoinColumn(name = "num_solicitud", referencedColumnName = "num_solicitud")
    @ManyToOne(optional = false)
    private TbSolicitudServicio tbSolicitudServicio;    
    @JoinColumn(name = "num_inscripcion", referencedColumnName = "num_inscripcion")
    @ManyToOne(optional = false)
    private TbSuministro tbSuministro;

    public TbSolicitudServicioImpugnacionRecibos() {
    }

    public TbSolicitudServicioImpugnacionRecibos(Long numRecibo) {
        this.numRecibo = numRecibo;
    }

    public TbSolicitudServicioImpugnacionRecibos(Long numRecibo, String idTipoReciboT, long idCorrRecibo, String idEstadoReciboT, Date fechaEmision, BigDecimal monto) {
        this.numRecibo = numRecibo;
        this.idTipoReciboT = idTipoReciboT;
        this.idCorrRecibo = idCorrRecibo;
        this.idEstadoReciboT = idEstadoReciboT;
        this.fechaEmision = fechaEmision;
        this.monto = monto;
    }

    public Long getNumRecibo() {
        return numRecibo;
    }

    public void setNumRecibo(Long numRecibo) {
        this.numRecibo = numRecibo;
    }

    public String getIdTipoReciboT() {
        return idTipoReciboT;
    }

    public void setIdTipoReciboT(String idTipoReciboT) {
        this.idTipoReciboT = idTipoReciboT;
    }

    public String getDesTipoReciboT() {
        return desTipoReciboT;
    }

    public void setDesTipoReciboT(String desTipoReciboT) {
        this.desTipoReciboT = desTipoReciboT;
    }
    
    public long getIdCorrRecibo() {
        return idCorrRecibo;
    }

    public void setIdCorrRecibo(long idCorrRecibo) {
        this.idCorrRecibo = idCorrRecibo;
    }

    public String getCodigoRecibo() {
        return codigoRecibo;
    }

    public void setCodigoRecibo(String codigoRecibo) {
        this.codigoRecibo = codigoRecibo;
    }
    
    public String getIdEstadoReciboT() {
        return idEstadoReciboT;
    }

    public void setIdEstadoReciboT(String idEstadoReciboT) {
        this.idEstadoReciboT = idEstadoReciboT;
    }

    public String getDesEstadoReciboT() {
        return desEstadoReciboT;
    }

    public void setDesEstadoReciboT(String desEstadoReciboT) {
        this.desEstadoReciboT = desEstadoReciboT;
    }
    
    public Date getFechaEmision() {
        return fechaEmision;
    }

    public void setFechaEmision(Date fechaEmision) {
        this.fechaEmision = fechaEmision;
    }    

    public Integer getAnioFacturacion() {
        return anioFacturacion;
    }

    public void setAnioFacturacion(Integer anioFacturacion) {
        this.anioFacturacion = anioFacturacion;
    }

    public Integer getMesFacturacion() {
        return mesFacturacion;
    }
    
    public void setMesFacturacion(Integer mesFacturacion) {
        this.mesFacturacion = mesFacturacion;
    }
    
    public BigDecimal getMonto() {
        return monto;
    }

    public void setMonto(BigDecimal monto) {
        this.monto = monto;
    }

    public Integer getVolumen() {
        return volumen;
    }

    public void setVolumen(Integer volumen) {
        this.volumen = volumen;
    }        

    public TbSolicitudServicioImpugnacion getTbSolicitudServicioImpugnacion() {
        return tbSolicitudServicioImpugnacion;
    }

    public void setTbSolicitudServicioImpugnacion(TbSolicitudServicioImpugnacion tbSolicitudServicioImpugnacion) {
        this.tbSolicitudServicioImpugnacion = tbSolicitudServicioImpugnacion;
    }
    
    public TbSolicitudServicio getTbSolicitudServicio() {
        return tbSolicitudServicio;
    }

    public void setTbSolicitudServicio(TbSolicitudServicio tbSolicitudServicio) {
        this.tbSolicitudServicio = tbSolicitudServicio;
    }

    public TbSuministro getTbSuministro() {
        return tbSuministro;
    }

    public void setTbSuministro(TbSuministro tbSuministro) {
        this.tbSuministro = tbSuministro;
    }    

    @Override
    public int hashCode() {
        int hash = 0;
        hash += (numRecibo != null ? numRecibo.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof TbSolicitudServicioImpugnacionRecibos)) {
            return false;
        }
        TbSolicitudServicioImpugnacionRecibos other = (TbSolicitudServicioImpugnacionRecibos) object;
        if ((this.numRecibo == null && other.numRecibo != null) || (this.numRecibo != null && !this.numRecibo.equals(other.numRecibo))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "entidades.TbSolicitudServicioImpugnacionRecibos[ numRecibo=" + numRecibo + " ]";
    }
    
}
