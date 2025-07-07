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
import jakarta.persistence.NamedQueries;
import jakarta.persistence.NamedQuery;
import jakarta.persistence.OneToOne;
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
@Table(name = "tb_recibo_enviado_sms")
@XmlRootElement
@NamedQueries({
    @NamedQuery(name = "TbReciboEnviadoSms.findAll", query = "SELECT t FROM TbReciboEnviadoSms t"),
    @NamedQuery(name = "TbReciboEnviadoSms.findByIdCorrReciboEnviadoSms", query = "SELECT t FROM TbReciboEnviadoSms t WHERE t.idCorrReciboEnviadoSms = :idCorrReciboEnviadoSms"),
    @NamedQuery(name = "TbReciboEnviadoSms.findByFechaEnvio", query = "SELECT t FROM TbReciboEnviadoSms t WHERE t.fechaEnvio = :fechaEnvio"),
    @NamedQuery(name = "TbReciboEnviadoSms.findByNumeroCelular", query = "SELECT t FROM TbReciboEnviadoSms t WHERE t.numeroCelular = :numeroCelular"),
    @NamedQuery(name = "TbReciboEnviadoSms.findByIdCorrRecfacNumeroCelular", query = "SELECT t FROM TbReciboEnviadoSms t WHERE t.tbReciboFacturacion.idCorrRecfac = :idCorrRecfac AND t.numeroCelular = :numeroCelular")})
public class TbReciboEnviadoSms implements Serializable {

    private static final long serialVersionUID = 1L;
    @Id
    @Basic(optional = false)
    @Column(name = "id_corr_recibo_enviado_sms")
    @GeneratedValue(strategy = GenerationType.SEQUENCE,generator="myGeneradorTbReciboEnviadoSms")
    @SequenceGenerator(name="myGeneradorTbReciboEnviadoSms", sequenceName="tb_recibo_enviado_sms_id_corr_recibo_enviado_sms_seq",allocationSize=1)
    private Long idCorrReciboEnviadoSms;
    @Basic(optional = false)
    @Column(name = "fecha_envio")
    @Temporal(TemporalType.TIMESTAMP)
    private Date fechaEnvio;
    @Basic(optional = false)
    @Column(name = "numero_celular")
    private String numeroCelular;
    @JoinColumn(name = "id_corr_recfac", referencedColumnName = "id_corr_recfac")
    @OneToOne(optional = false)
    private TbReciboFacturacion tbReciboFacturacion;

    public TbReciboEnviadoSms() {
    }

    public TbReciboEnviadoSms(Long idCorrReciboEnviadoSms) {
        this.idCorrReciboEnviadoSms = idCorrReciboEnviadoSms;
    }

    public TbReciboEnviadoSms(Long idCorrReciboEnviadoSms, Date fechaEnvio, String numeroCelular) {
        this.idCorrReciboEnviadoSms = idCorrReciboEnviadoSms;
        this.fechaEnvio = fechaEnvio;
        this.numeroCelular = numeroCelular;
    }

    public Long getIdCorrReciboEnviadoSms() {
        return idCorrReciboEnviadoSms;
    }

    public void setIdCorrReciboEnviadoSms(Long idCorrReciboEnviadoSms) {
        this.idCorrReciboEnviadoSms = idCorrReciboEnviadoSms;
    }

    public Date getFechaEnvio() {
        return fechaEnvio;
    }

    public void setFechaEnvio(Date fechaEnvio) {
        this.fechaEnvio = fechaEnvio;
    }

    public String getNumeroCelular() {
        return numeroCelular;
    }

    public void setNumeroCelular(String numeroCelular) {
        this.numeroCelular = numeroCelular;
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
        hash += (idCorrReciboEnviadoSms != null ? idCorrReciboEnviadoSms.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof TbReciboEnviadoSms)) {
            return false;
        }
        TbReciboEnviadoSms other = (TbReciboEnviadoSms) object;
        if ((this.idCorrReciboEnviadoSms == null && other.idCorrReciboEnviadoSms != null) || (this.idCorrReciboEnviadoSms != null && !this.idCorrReciboEnviadoSms.equals(other.idCorrReciboEnviadoSms))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "entidades.TbReciboEnviadoSms[ idCorrReciboEnviadoSms=" + idCorrReciboEnviadoSms + " ]";
    }
    
}
