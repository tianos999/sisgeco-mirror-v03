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
@Table(name = "tb_sesion_pago_visa_detalle_recibos")
@XmlRootElement
@NamedQueries({
    @NamedQuery(name = "TbSesionPagoVisaDetalleRecibos.findAll", query = "SELECT t FROM TbSesionPagoVisaDetalleRecibos t"),
    @NamedQuery(name = "TbSesionPagoVisaDetalleRecibos.findByIdCorrSesionPagoVisaDetalleRecibos", query = "SELECT t FROM TbSesionPagoVisaDetalleRecibos t WHERE t.idCorrSesionPagoVisaDetalleRecibos = :idCorrSesionPagoVisaDetalleRecibos"),
    @NamedQuery(name = "TbSesionPagoVisaDetalleRecibos.findByIdCorrRecibo", query = "SELECT t FROM TbSesionPagoVisaDetalleRecibos t WHERE t.idCorrRecibo = :idCorrRecibo"),
    @NamedQuery(name = "TbSesionPagoVisaDetalleRecibos.findByIdTipoDocumentoSustentoT", query = "SELECT t FROM TbSesionPagoVisaDetalleRecibos t WHERE t.idTipoDocumentoSustentoT = :idTipoDocumentoSustentoT"),
    @NamedQuery(name = "TbSesionPagoVisaDetalleRecibos.findByMontoRecibo", query = "SELECT t FROM TbSesionPagoVisaDetalleRecibos t WHERE t.montoRecibo = :montoRecibo"),
    @NamedQuery(name = "TbSesionPagoVisaDetalleRecibos.findByFechaGeneracion", query = "SELECT t FROM TbSesionPagoVisaDetalleRecibos t WHERE t.fechaGeneracion = :fechaGeneracion"),
    @NamedQuery(name = "TbSesionPagoVisaDetalleRecibos.findByIdTbSesionPagoVisa", query = "SELECT t FROM TbSesionPagoVisaDetalleRecibos t WHERE t.tbSesionPagoVisa.idCorrSesionPagoVisa = :idCorrSesionPagoVisa")})
public class TbSesionPagoVisaDetalleRecibos implements Serializable {

    private static final long serialVersionUID = 1L;
    @Id
    @Basic(optional = false)
    @Column(name = "id_corr_sesion_pago_visa_detalle_recibos")
    @GeneratedValue(strategy = GenerationType.SEQUENCE,generator="myGeneradorTbSesionPagoVisaDetalleRecibos")
    @SequenceGenerator(name="myGeneradorTbSesionPagoVisaDetalleRecibos", sequenceName="tb_sesion_pago_visa_detalle_r_id_corr_sesion_pago_visa_deta_seq",allocationSize=1)
    private Long idCorrSesionPagoVisaDetalleRecibos;
    @Basic(optional = false)
    @Column(name = "id_corr_recibo")
    private long idCorrRecibo;
    @Basic(optional = false)
    @Column(name = "id_tipo_documento_sustento_t")
    private String idTipoDocumentoSustentoT;
    // @Max(value=?)  @Min(value=?)//if you know range of your decimal fields consider using these annotations to enforce field validation
    @Basic(optional = false)
    @Column(name = "monto_recibo")
    private BigDecimal montoRecibo;
    @Basic(optional = false)
    @Column(name = "fecha_generacion")
    @Temporal(TemporalType.TIMESTAMP)
    private Date fechaGeneracion;
    @JoinColumn(name = "id_corr_sesion_pago_visa", referencedColumnName = "id_corr_sesion_pago_visa")
    @ManyToOne(optional = false)
    private TbSesionPagoVisa tbSesionPagoVisa;

    public TbSesionPagoVisaDetalleRecibos() {
    }

    public TbSesionPagoVisaDetalleRecibos(Long idCorrSesionPagoVisaDetalleRecibos) {
        this.idCorrSesionPagoVisaDetalleRecibos = idCorrSesionPagoVisaDetalleRecibos;
    }

    public TbSesionPagoVisaDetalleRecibos(Long idCorrSesionPagoVisaDetalleRecibos, long idCorrRecibo, String idTipoDocumentoSustentoT, BigDecimal montoRecibo, Date fechaGeneracion) {
        this.idCorrSesionPagoVisaDetalleRecibos = idCorrSesionPagoVisaDetalleRecibos;
        this.idCorrRecibo = idCorrRecibo;
        this.idTipoDocumentoSustentoT = idTipoDocumentoSustentoT;
        this.montoRecibo = montoRecibo;
        this.fechaGeneracion = fechaGeneracion;
    }

    public Long getIdCorrSesionPagoVisaDetalleRecibos() {
        return idCorrSesionPagoVisaDetalleRecibos;
    }

    public void setIdCorrSesionPagoVisaDetalleRecibos(Long idCorrSesionPagoVisaDetalleRecibos) {
        this.idCorrSesionPagoVisaDetalleRecibos = idCorrSesionPagoVisaDetalleRecibos;
    }

    public long getIdCorrRecibo() {
        return idCorrRecibo;
    }

    public void setIdCorrRecibo(long idCorrRecibo) {
        this.idCorrRecibo = idCorrRecibo;
    }

    public String getIdTipoDocumentoSustentoT() {
        return idTipoDocumentoSustentoT;
    }

    public void setIdTipoDocumentoSustentoT(String idTipoDocumentoSustentoT) {
        this.idTipoDocumentoSustentoT = idTipoDocumentoSustentoT;
    }

    public BigDecimal getMontoRecibo() {
        return montoRecibo;
    }

    public void setMontoRecibo(BigDecimal montoRecibo) {
        this.montoRecibo = montoRecibo;
    }

    public Date getFechaGeneracion() {
        return fechaGeneracion;
    }

    public void setFechaGeneracion(Date fechaGeneracion) {
        this.fechaGeneracion = fechaGeneracion;
    }

    public TbSesionPagoVisa getTbSesionPagoVisa() {
        return tbSesionPagoVisa;
    }

    public void setTbSesionPagoVisa(TbSesionPagoVisa tbSesionPagoVisa) {
        this.tbSesionPagoVisa = tbSesionPagoVisa;
    }

    @Override
    public int hashCode() {
        int hash = 0;
        hash += (idCorrSesionPagoVisaDetalleRecibos != null ? idCorrSesionPagoVisaDetalleRecibos.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof TbSesionPagoVisaDetalleRecibos)) {
            return false;
        }
        TbSesionPagoVisaDetalleRecibos other = (TbSesionPagoVisaDetalleRecibos) object;
        if ((this.idCorrSesionPagoVisaDetalleRecibos == null && other.idCorrSesionPagoVisaDetalleRecibos != null) || (this.idCorrSesionPagoVisaDetalleRecibos != null && !this.idCorrSesionPagoVisaDetalleRecibos.equals(other.idCorrSesionPagoVisaDetalleRecibos))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "entidades.TbSesionPagoVisaDetalleRecibos[ idCorrSesionPagoVisaDetalleRecibos=" + idCorrSesionPagoVisaDetalleRecibos + " ]";
    }
    
}
