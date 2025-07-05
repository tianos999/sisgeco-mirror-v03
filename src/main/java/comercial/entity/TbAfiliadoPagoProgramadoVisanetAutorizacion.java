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
import jakarta.validation.constraints.Size;
import javax.xml.bind.annotation.XmlRootElement;

/**
 *
 * @author Luis Gabriel
 */
@Entity
@Table(name = "tb_afiliado_pago_programado_visanet_autorizacion")
@XmlRootElement
@NamedQueries({
    @NamedQuery(name = "TbAfiliadoPagoProgramadoVisanetAutorizacion.findAll", query = "SELECT t FROM TbAfiliadoPagoProgramadoVisanetAutorizacion t"),
    @NamedQuery(name = "TbAfiliadoPagoProgramadoVisanetAutorizacion.findByIdCorrAfiliadoPagoProgramadoVisanetAutorizacion", query = "SELECT t FROM TbAfiliadoPagoProgramadoVisanetAutorizacion t WHERE t.idCorrAfiliadoPagoProgramadoVisanetAutorizacion = :idCorrAfiliadoPagoProgramadoVisanetAutorizacion"),
    @NamedQuery(name = "TbAfiliadoPagoProgramadoVisanetAutorizacion.findByMonto", query = "SELECT t FROM TbAfiliadoPagoProgramadoVisanetAutorizacion t WHERE t.monto = :monto"),
    @NamedQuery(name = "TbAfiliadoPagoProgramadoVisanetAutorizacion.findByFechaRegistro", query = "SELECT t FROM TbAfiliadoPagoProgramadoVisanetAutorizacion t WHERE t.fechaRegistro = :fechaRegistro"),
    @NamedQuery(name = "TbAfiliadoPagoProgramadoVisanetAutorizacion.findByIdUsuarioRegistro", query = "SELECT t FROM TbAfiliadoPagoProgramadoVisanetAutorizacion t WHERE t.idUsuarioRegistro = :idUsuarioRegistro"),
    @NamedQuery(name = "TbAfiliadoPagoProgramadoVisanetAutorizacion.findByCodigoAutorizacion", query = "SELECT t FROM TbAfiliadoPagoProgramadoVisanetAutorizacion t WHERE t.codigoAutorizacion = :codigoAutorizacion"),
    @NamedQuery(name = "TbAfiliadoPagoProgramadoVisanetAutorizacion.findByCodigoAccion", query = "SELECT t FROM TbAfiliadoPagoProgramadoVisanetAutorizacion t WHERE t.codigoAccion = :codigoAccion"),
    @NamedQuery(name = "TbAfiliadoPagoProgramadoVisanetAutorizacion.findByNumeroRastreo", query = "SELECT t FROM TbAfiliadoPagoProgramadoVisanetAutorizacion t WHERE t.numeroRastreo = :numeroRastreo"),
    @NamedQuery(name = "TbAfiliadoPagoProgramadoVisanetAutorizacion.findByFechaTransaccion", query = "SELECT t FROM TbAfiliadoPagoProgramadoVisanetAutorizacion t WHERE t.fechaTransaccion = :fechaTransaccion"),
    @NamedQuery(name = "TbAfiliadoPagoProgramadoVisanetAutorizacion.findByIdTransaccion", query = "SELECT t FROM TbAfiliadoPagoProgramadoVisanetAutorizacion t WHERE t.idTransaccion = :idTransaccion"),
    @NamedQuery(name = "TbAfiliadoPagoProgramadoVisanetAutorizacion.findByFlagProcesoCompleto", query = "SELECT t FROM TbAfiliadoPagoProgramadoVisanetAutorizacion t WHERE t.flagProcesoCompleto = :flagProcesoCompleto")})
public class TbAfiliadoPagoProgramadoVisanetAutorizacion implements Serializable {

    private static final long serialVersionUID = 1L;
    @Id
    @Basic(optional = false)
    @Column(name = "id_corr_afiliado_pago_programado_visanet_autorizacion")
//    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "myGeneradorTbAfiliadoPagoProgramadoVisanetAutorizacion")
//    @SequenceGenerator(name = "myGeneradorTbAfiliadoPagoProgramadoVisanetAutorizacion", sequenceName = "tb_afiliado_pago_programado_v_id_corr_afiliado_pago_progra_seq1", allocationSize = 1)
    private Long idCorrAfiliadoPagoProgramadoVisanetAutorizacion;
    @Column(name = "monto")
    private BigDecimal monto;
    @Column(name = "fecha_registro")
    @Temporal(TemporalType.TIMESTAMP)
    private Date fechaRegistro;
    @Size(max = 8)
    @Column(name = "id_usuario_registro")
    private String idUsuarioRegistro;
    @Size(max = 100)
    @Column(name = "codigo_autorizacion")
    private String codigoAutorizacion;
    @Size(max = 100)
    @Column(name = "codigo_accion")
    private String codigoAccion;
    @Size(max = 100)
    @Column(name = "numero_rastreo")
    private String numeroRastreo;
    @Size(max = 100)
    @Column(name = "fecha_transaccion")
    private String fechaTransaccion;
    @Size(max = 100)
    @Column(name = "id_transaccion")
    private String idTransaccion;
    @Column(name = "flag_proceso_completo")
    private Boolean flagProcesoCompleto;
    @Column(name = "status")
    private String status;
    @Column(name = "descripcion_accion")
    private String descripcionAccion;
    @JoinColumn(name = "id_corr_afiliado_pago_programado_visanet", referencedColumnName = "id_corr_afiliado_pago_programado_visanet")
    @ManyToOne
    private TbAfiliadoPagoProgramadoVisanet idCorrAfiliadoPagoProgramadoVisanet;
    @Column(name = "fecha_registro_pago")
    @Temporal(TemporalType.TIMESTAMP)
    private Date fechaRegistroPago;
    @Column(name = "id_usuario_registro_pago")
    private String idUsuarioRegistroPago;
    @Column(name = "id_corr_ticket")
    private Long idCorrTicket;

    public TbAfiliadoPagoProgramadoVisanetAutorizacion() {
    }

    public TbAfiliadoPagoProgramadoVisanetAutorizacion(Long idCorrAfiliadoPagoProgramadoVisanetAutorizacion) {
        this.idCorrAfiliadoPagoProgramadoVisanetAutorizacion = idCorrAfiliadoPagoProgramadoVisanetAutorizacion;
    }

    public Long getIdCorrAfiliadoPagoProgramadoVisanetAutorizacion() {
        return idCorrAfiliadoPagoProgramadoVisanetAutorizacion;
    }

    public void setIdCorrAfiliadoPagoProgramadoVisanetAutorizacion(Long idCorrAfiliadoPagoProgramadoVisanetAutorizacion) {
        this.idCorrAfiliadoPagoProgramadoVisanetAutorizacion = idCorrAfiliadoPagoProgramadoVisanetAutorizacion;
    }

    public BigDecimal getMonto() {
        return monto;
    }

    public void setMonto(BigDecimal monto) {
        this.monto = monto;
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

    public String getCodigoAutorizacion() {
        return codigoAutorizacion;
    }

    public void setCodigoAutorizacion(String codigoAutorizacion) {
        this.codigoAutorizacion = codigoAutorizacion;
    }

    public String getCodigoAccion() {
        return codigoAccion;
    }

    public void setCodigoAccion(String codigoAccion) {
        this.codigoAccion = codigoAccion;
    }

    public String getNumeroRastreo() {
        return numeroRastreo;
    }

    public void setNumeroRastreo(String numeroRastreo) {
        this.numeroRastreo = numeroRastreo;
    }

    public String getFechaTransaccion() {
        return fechaTransaccion;
    }

    public void setFechaTransaccion(String fechaTransaccion) {
        this.fechaTransaccion = fechaTransaccion;
    }

    public String getIdTransaccion() {
        return idTransaccion;
    }

    public void setIdTransaccion(String idTransaccion) {
        this.idTransaccion = idTransaccion;
    }

    public Boolean getFlagProcesoCompleto() {
        return flagProcesoCompleto;
    }

    public void setFlagProcesoCompleto(Boolean flagProcesoCompleto) {
        this.flagProcesoCompleto = flagProcesoCompleto;
    }

    public TbAfiliadoPagoProgramadoVisanet getIdCorrAfiliadoPagoProgramadoVisanet() {
        return idCorrAfiliadoPagoProgramadoVisanet;
    }

    public void setIdCorrAfiliadoPagoProgramadoVisanet(TbAfiliadoPagoProgramadoVisanet idCorrAfiliadoPagoProgramadoVisanet) {
        this.idCorrAfiliadoPagoProgramadoVisanet = idCorrAfiliadoPagoProgramadoVisanet;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public String getDescripcionAccion() {
        return descripcionAccion;
    }

    public void setDescripcionAccion(String descripcionAccion) {
        this.descripcionAccion = descripcionAccion;
    }

    public Date getFechaRegistroPago() {
        return fechaRegistroPago;
    }

    public void setFechaRegistroPago(Date fechaRegistroPago) {
        this.fechaRegistroPago = fechaRegistroPago;
    }

    public String getIdUsuarioRegistroPago() {
        return idUsuarioRegistroPago;
    }

    public void setIdUsuarioRegistroPago(String idUsuarioRegistroPago) {
        this.idUsuarioRegistroPago = idUsuarioRegistroPago;
    }

    public Long getIdCorrTicket() {
        return idCorrTicket;
    }

    public void setIdCorrTicket(Long idCorrTicket) {
        this.idCorrTicket = idCorrTicket;
    }

    @Override
    public int hashCode() {
        int hash = 0;
        hash += (idCorrAfiliadoPagoProgramadoVisanetAutorizacion != null ? idCorrAfiliadoPagoProgramadoVisanetAutorizacion.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof TbAfiliadoPagoProgramadoVisanetAutorizacion)) {
            return false;
        }
        TbAfiliadoPagoProgramadoVisanetAutorizacion other = (TbAfiliadoPagoProgramadoVisanetAutorizacion) object;
        if ((this.idCorrAfiliadoPagoProgramadoVisanetAutorizacion == null && other.idCorrAfiliadoPagoProgramadoVisanetAutorizacion != null) || (this.idCorrAfiliadoPagoProgramadoVisanetAutorizacion != null && !this.idCorrAfiliadoPagoProgramadoVisanetAutorizacion.equals(other.idCorrAfiliadoPagoProgramadoVisanetAutorizacion))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "comercial.entity.TbAfiliadoPagoProgramadoVisanetAutorizacion[ idCorrAfiliadoPagoProgramadoVisanetAutorizacion=" + idCorrAfiliadoPagoProgramadoVisanetAutorizacion + " ]";
    }

}
