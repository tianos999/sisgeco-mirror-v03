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
import jakarta.persistence.NamedQueries;
import jakarta.persistence.NamedQuery;
import jakarta.persistence.SequenceGenerator;
import jakarta.persistence.Table;
import jakarta.persistence.Temporal;
import jakarta.persistence.TemporalType;
import javax.xml.bind.annotation.XmlRootElement;

/**
 *
 * @author Luis Gabriel
 */
@Entity
@Table(name = "tb_email_debito_automatico")
@XmlRootElement
@NamedQueries({
    @NamedQuery(name = "TbEmailDebitoAutomatico.findAll", query = "SELECT t FROM TbEmailDebitoAutomatico t"),
    @NamedQuery(name = "TbEmailDebitoAutomatico.findByIdEmailDebitoAutomatico", query = "SELECT t FROM TbEmailDebitoAutomatico t WHERE t.idEmailDebitoAutomatico = :idEmailDebitoAutomatico"),
    @NamedQuery(name = "TbEmailDebitoAutomatico.findByNumInscripcion", query = "SELECT t FROM TbEmailDebitoAutomatico t WHERE t.numInscripcion = :numInscripcion"),
    @NamedQuery(name = "TbEmailDebitoAutomatico.findByFechaEnvio", query = "SELECT t FROM TbEmailDebitoAutomatico t WHERE t.fechaEnvio = :fechaEnvio"),
    @NamedQuery(name = "TbEmailDebitoAutomatico.findByDebitoRealizado", query = "SELECT t FROM TbEmailDebitoAutomatico t WHERE t.debitoRealizado = :debitoRealizado"),
    @NamedQuery(name = "TbEmailDebitoAutomatico.findByMontoDebitado", query = "SELECT t FROM TbEmailDebitoAutomatico t WHERE t.montoDebitado = :montoDebitado"),
    @NamedQuery(name = "TbEmailDebitoAutomatico.findByEmailDestinatario", query = "SELECT t FROM TbEmailDebitoAutomatico t WHERE t.emailDestinatario = :emailDestinatario"),
    @NamedQuery(name = "TbEmailDebitoAutomatico.findByTicketPago", query = "SELECT t FROM TbEmailDebitoAutomatico t WHERE t.ticketPago = :ticketPago"),
    @NamedQuery(name = "TbEmailDebitoAutomatico.findByFechaPago", query = "SELECT t FROM TbEmailDebitoAutomatico t WHERE t.fechaPago = :fechaPago"),
    @NamedQuery(name = "TbEmailDebitoAutomatico.findByTarjetaAfiliada", query = "SELECT t FROM TbEmailDebitoAutomatico t WHERE t.tarjetaAfiliada = :tarjetaAfiliada"),
    @NamedQuery(name = "TbEmailDebitoAutomatico.findByIdCorrAfiliadoPagoProgramadoVisanetAutorizacion", query = "SELECT t FROM TbEmailDebitoAutomatico t WHERE t.idCorrAfiliadoPagoProgramadoVisanetAutorizacion = :idCorrAfiliadoPagoProgramadoVisanetAutorizacion"),
    @NamedQuery(name = "TbEmailDebitoAutomatico.findByIdCorrAfiliadoPagoProgramadoVisanet", query = "SELECT t FROM TbEmailDebitoAutomatico t WHERE t.idCorrAfiliadoPagoProgramadoVisanet = :idCorrAfiliadoPagoProgramadoVisanet"),
    @NamedQuery(name = "TbEmailDebitoAutomatico.findByIdTipoAsuntoEmailNiubizT", query = "SELECT t FROM TbEmailDebitoAutomatico t WHERE t.idTipoAsuntoEmailNiubizT = :idTipoAsuntoEmailNiubizT")})
public class TbEmailDebitoAutomatico implements Serializable {

    private static final long serialVersionUID = 1L;
    @Id
    @Basic(optional = false)
    @Column(name = "id_email_debito_automatico")
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "myGeneradorTbEmailDebitoAutomatico")
    @SequenceGenerator(name = "myGeneradorTbEmailDebitoAutomatico", sequenceName = "tb_email_debito_automatico_id_email_debito_automatico_seq", allocationSize = 1)
    private Long idEmailDebitoAutomatico;
    @Column(name = "num_inscripcion")
    private Long numInscripcion;
    @Column(name = "fecha_envio")
    @Temporal(TemporalType.TIMESTAMP)
    private Date fechaEnvio;
    @Column(name = "debito_realizado")
    private Boolean debitoRealizado;
    // @Max(value=?)  @Min(value=?)//if you know range of your decimal fields consider using these annotations to enforce field validation
    @Column(name = "monto_debitado")
    private BigDecimal montoDebitado;
    @Column(name = "email_destinatario")
    private String emailDestinatario;
    @Column(name = "ticket_pago")
    private Long ticketPago;
    @Column(name = "fecha_pago")
    @Temporal(TemporalType.TIMESTAMP)
    private Date fechaPago;
    @Column(name = "tarjeta_afiliada")
    private String tarjetaAfiliada;
    @Column(name = "id_corr_afiliado_pago_programado_visanet_autorizacion")
    private Long idCorrAfiliadoPagoProgramadoVisanetAutorizacion;
    @Column(name = "id_corr_afiliado_pago_programado_visanet")
    private Long idCorrAfiliadoPagoProgramadoVisanet;
    @Column(name = "id_tipo_asunto_email_niubiz_t")
    private String idTipoAsuntoEmailNiubizT;
    @Column(name = "descripcion")
    private String descripcion;
    @Column(name = "id_usuario_envio")
    private String idUsuarioEnvio;

    public TbEmailDebitoAutomatico() {
    }

    public TbEmailDebitoAutomatico(Long idEmailDebitoAutomatico) {
        this.idEmailDebitoAutomatico = idEmailDebitoAutomatico;
    }

    public Long getIdEmailDebitoAutomatico() {
        return idEmailDebitoAutomatico;
    }

    public void setIdEmailDebitoAutomatico(Long idEmailDebitoAutomatico) {
        this.idEmailDebitoAutomatico = idEmailDebitoAutomatico;
    }

    public Long getNumInscripcion() {
        return numInscripcion;
    }

    public void setNumInscripcion(Long numInscripcion) {
        this.numInscripcion = numInscripcion;
    }

    public Date getFechaEnvio() {
        return fechaEnvio;
    }

    public void setFechaEnvio(Date fechaEnvio) {
        this.fechaEnvio = fechaEnvio;
    }

    public Boolean getDebitoRealizado() {
        return debitoRealizado;
    }

    public void setDebitoRealizado(Boolean debitoRealizado) {
        this.debitoRealizado = debitoRealizado;
    }

    public BigDecimal getMontoDebitado() {
        return montoDebitado;
    }

    public void setMontoDebitado(BigDecimal montoDebitado) {
        this.montoDebitado = montoDebitado;
    }

    public String getEmailDestinatario() {
        return emailDestinatario;
    }

    public void setEmailDestinatario(String emailDestinatario) {
        this.emailDestinatario = emailDestinatario;
    }

    public Long getTicketPago() {
        return ticketPago;
    }

    public void setTicketPago(Long ticketPago) {
        this.ticketPago = ticketPago;
    }

    public Date getFechaPago() {
        return fechaPago;
    }

    public void setFechaPago(Date fechaPago) {
        this.fechaPago = fechaPago;
    }

    public String getTarjetaAfiliada() {
        return tarjetaAfiliada;
    }

    public void setTarjetaAfiliada(String tarjetaAfiliada) {
        this.tarjetaAfiliada = tarjetaAfiliada;
    }

    public Long getIdCorrAfiliadoPagoProgramadoVisanetAutorizacion() {
        return idCorrAfiliadoPagoProgramadoVisanetAutorizacion;
    }

    public void setIdCorrAfiliadoPagoProgramadoVisanetAutorizacion(Long idCorrAfiliadoPagoProgramadoVisanetAutorizacion) {
        this.idCorrAfiliadoPagoProgramadoVisanetAutorizacion = idCorrAfiliadoPagoProgramadoVisanetAutorizacion;
    }

    public Long getIdCorrAfiliadoPagoProgramadoVisanet() {
        return idCorrAfiliadoPagoProgramadoVisanet;
    }

    public void setIdCorrAfiliadoPagoProgramadoVisanet(Long idCorrAfiliadoPagoProgramadoVisanet) {
        this.idCorrAfiliadoPagoProgramadoVisanet = idCorrAfiliadoPagoProgramadoVisanet;
    }

    public String getIdTipoAsuntoEmailNiubizT() {
        return idTipoAsuntoEmailNiubizT;
    }

    public void setIdTipoAsuntoEmailNiubizT(String idTipoAsuntoEmailNiubizT) {
        this.idTipoAsuntoEmailNiubizT = idTipoAsuntoEmailNiubizT;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }

    public String getIdUsuarioEnvio() {
        return idUsuarioEnvio;
    }

    public void setIdUsuarioEnvio(String idUsuarioEnvio) {
        this.idUsuarioEnvio = idUsuarioEnvio;
    }

    @Override
    public int hashCode() {
        int hash = 0;
        hash += (idEmailDebitoAutomatico != null ? idEmailDebitoAutomatico.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof TbEmailDebitoAutomatico)) {
            return false;
        }
        TbEmailDebitoAutomatico other = (TbEmailDebitoAutomatico) object;
        if ((this.idEmailDebitoAutomatico == null && other.idEmailDebitoAutomatico != null) || (this.idEmailDebitoAutomatico != null && !this.idEmailDebitoAutomatico.equals(other.idEmailDebitoAutomatico))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "comercial.entity.TbEmailDebitoAutomatico[ idEmailDebitoAutomatico=" + idEmailDebitoAutomatico + " ]";
    }
    
}
