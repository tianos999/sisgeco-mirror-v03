/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package comercial.entity;

import java.io.Serializable;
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
 * @author jacos
 */
@Entity
@Table(name = "tb_recibo_facturacion_entregado")
@XmlRootElement
@NamedQueries({
    @NamedQuery(name = "TbReciboFacturacionEntregado.findAll", query = "SELECT t FROM TbReciboFacturacionEntregado t"),
    @NamedQuery(name = "TbReciboFacturacionEntregado.findByIdCorrReciboFacturacionEntregados", query = "SELECT t FROM TbReciboFacturacionEntregado t WHERE t.idCorrReciboFacturacionEntregados = :idCorrReciboFacturacionEntregados"),
    @NamedQuery(name = "TbReciboFacturacionEntregado.findByNumeroRecibo", query = "SELECT t FROM TbReciboFacturacionEntregado t WHERE t.numeroRecibo = :numeroRecibo"),
    @NamedQuery(name = "TbReciboFacturacionEntregado.findByDniUsuarioRegistro", query = "SELECT t FROM TbReciboFacturacionEntregado t WHERE t.dniUsuarioRegistro = :dniUsuarioRegistro"),
    @NamedQuery(name = "TbReciboFacturacionEntregado.findByNombreUsuarioRegistro", query = "SELECT t FROM TbReciboFacturacionEntregado t WHERE t.nombreUsuarioRegistro = :nombreUsuarioRegistro"),
    @NamedQuery(name = "TbReciboFacturacionEntregado.findByLongitud", query = "SELECT t FROM TbReciboFacturacionEntregado t WHERE t.longitud = :longitud"),
    @NamedQuery(name = "TbReciboFacturacionEntregado.findByLatitud", query = "SELECT t FROM TbReciboFacturacionEntregado t WHERE t.latitud = :latitud"),
    @NamedQuery(name = "TbReciboFacturacionEntregado.findByFechaRegistro", query = "SELECT t FROM TbReciboFacturacionEntregado t WHERE t.fechaRegistro = :fechaRegistro"),
    @NamedQuery(name = "TbReciboFacturacionEntregado.findByIdCorrRecfac", query = "SELECT t FROM TbReciboFacturacionEntregado t WHERE t.tbReciboFacturacion.idCorrRecfac = :idCorrRecfac")})
public class TbReciboFacturacionEntregado implements Serializable {

    private static final long serialVersionUID = 1L;
    @Id
    @Basic(optional = false)
    @Column(name = "id_corr_recibo_facturacion_entregados")
    @GeneratedValue(strategy = GenerationType.SEQUENCE,generator="myGeneradorTbReciboFacturacionEntregado")
    @SequenceGenerator(name="myGeneradorTbReciboFacturacionEntregado", sequenceName="tb_recibo_facturacion_entrega_id_corr_recibo_facturacion_en_seq",allocationSize=1)
    private Long idCorrReciboFacturacionEntregados;
    @Basic(optional = false)
    @Column(name = "numero_recibo")
    private String numeroRecibo;
    @Basic(optional = false)
    @Column(name = "dni_usuario_registro")
    private String dniUsuarioRegistro;
    @Basic(optional = false)
    @Column(name = "nombre_usuario_registro")
    private String nombreUsuarioRegistro;
    @Basic(optional = false)
    @Column(name = "longitud")
    private String longitud;
    @Basic(optional = false)
    @Column(name = "latitud")
    private String latitud;
    @Basic(optional = false)
    @Column(name = "fecha_registro")
    @Temporal(TemporalType.TIMESTAMP)
    private Date fechaRegistro;
    @JoinColumn(name = "num_inscripcion", referencedColumnName = "num_inscripcion")
    @ManyToOne(optional = false)
    private TbSuministro tbSuministro;
    @JoinColumn(name = "id_corr_recfac", referencedColumnName = "id_corr_recfac")
    @ManyToOne(optional = false)
    private TbReciboFacturacion tbReciboFacturacion;

    public TbReciboFacturacionEntregado() {
    }

    public TbReciboFacturacionEntregado(Long idCorrReciboFacturacionEntregados) {
        this.idCorrReciboFacturacionEntregados = idCorrReciboFacturacionEntregados;
    }

    public TbReciboFacturacionEntregado(Long idCorrReciboFacturacionEntregados, String numeroRecibo, String dniUsuarioRegistro, String nombreUsuarioRegistro, String longitud, String latitud, Date fechaRegistro) {
        this.idCorrReciboFacturacionEntregados = idCorrReciboFacturacionEntregados;
        this.numeroRecibo = numeroRecibo;
        this.dniUsuarioRegistro = dniUsuarioRegistro;
        this.nombreUsuarioRegistro = nombreUsuarioRegistro;
        this.longitud = longitud;
        this.latitud = latitud;
        this.fechaRegistro = fechaRegistro;
    }

    public Long getIdCorrReciboFacturacionEntregados() {
        return idCorrReciboFacturacionEntregados;
    }

    public void setIdCorrReciboFacturacionEntregados(Long idCorrReciboFacturacionEntregados) {
        this.idCorrReciboFacturacionEntregados = idCorrReciboFacturacionEntregados;
    }

    public String getNumeroRecibo() {
        return numeroRecibo;
    }

    public void setNumeroRecibo(String numeroRecibo) {
        this.numeroRecibo = numeroRecibo;
    }

    public String getDniUsuarioRegistro() {
        return dniUsuarioRegistro;
    }

    public void setDniUsuarioRegistro(String dniUsuarioRegistro) {
        this.dniUsuarioRegistro = dniUsuarioRegistro;
    }

    public String getNombreUsuarioRegistro() {
        return nombreUsuarioRegistro;
    }

    public void setNombreUsuarioRegistro(String nombreUsuarioRegistro) {
        this.nombreUsuarioRegistro = nombreUsuarioRegistro;
    }

    public String getLongitud() {
        return longitud;
    }

    public void setLongitud(String longitud) {
        this.longitud = longitud;
    }

    public String getLatitud() {
        return latitud;
    }

    public void setLatitud(String latitud) {
        this.latitud = latitud;
    }

    public Date getFechaRegistro() {
        return fechaRegistro;
    }

    public void setFechaRegistro(Date fechaRegistro) {
        this.fechaRegistro = fechaRegistro;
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

    @Override
    public int hashCode() {
        int hash = 0;
        hash += (idCorrReciboFacturacionEntregados != null ? idCorrReciboFacturacionEntregados.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof TbReciboFacturacionEntregado)) {
            return false;
        }
        TbReciboFacturacionEntregado other = (TbReciboFacturacionEntregado) object;
        if ((this.idCorrReciboFacturacionEntregados == null && other.idCorrReciboFacturacionEntregados != null) || (this.idCorrReciboFacturacionEntregados != null && !this.idCorrReciboFacturacionEntregados.equals(other.idCorrReciboFacturacionEntregados))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "comercial.entity.TbReciboFacturacionEntregado[ idCorrReciboFacturacionEntregados=" + idCorrReciboFacturacionEntregados + " ]";
    }
    
}
