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
@Table(name = "tb_recibo_digital_enviado")
@XmlRootElement
@NamedQueries({
    @NamedQuery(name = "TbReciboDigitalEnviado.findAll", query = "SELECT t FROM TbReciboDigitalEnviado t"),
    @NamedQuery(name = "TbReciboDigitalEnviado.findByIdCorrReciboDigitalEnviado", query = "SELECT t FROM TbReciboDigitalEnviado t WHERE t.idCorrReciboDigitalEnviado = :idCorrReciboDigitalEnviado"),
    @NamedQuery(name = "TbReciboDigitalEnviado.findByFechaEnvio", query = "SELECT t FROM TbReciboDigitalEnviado t WHERE t.fechaEnvio = :fechaEnvio"),
    @NamedQuery(name = "TbReciboDigitalEnviado.findByHoraEnvio", query = "SELECT t FROM TbReciboDigitalEnviado t WHERE t.horaEnvio = :horaEnvio"),
    @NamedQuery(name = "TbReciboDigitalEnviado.findByCorreoElectronicoEmisor", query = "SELECT t FROM TbReciboDigitalEnviado t WHERE t.correoElectronicoEmisor = :correoElectronicoEmisor")})
public class TbReciboDigitalEnviado implements Serializable {

    private static final long serialVersionUID = 1L;
    @Id
    @Basic(optional = false)
    @Column(name = "id_corr_recibo_digital_enviado")
    @GeneratedValue(strategy = GenerationType.SEQUENCE,generator="myGeneradorTbReciboDigitalEnviado")
    @SequenceGenerator(name="myGeneradorTbReciboDigitalEnviado", sequenceName="tb_recibo_digital_enviado_id_corr_recibo_digital_enviado_seq",allocationSize=1)
    private Long idCorrReciboDigitalEnviado;
    @Basic(optional = false)
    @Column(name = "fecha_envio")
    @Temporal(TemporalType.DATE)
    private Date fechaEnvio;
    @Basic(optional = false)
    @Column(name = "hora_envio")
    @Temporal(TemporalType.TIME)
    private Date horaEnvio;
    @Basic(optional = false)
    @Column(name = "correo_electronico_emisor")
    private String correoElectronicoEmisor;
    @JoinColumn(name = "id_suministros_recibo_digital", referencedColumnName = "id_suministros_recibo_digital")
    @ManyToOne
    private TbSuministrosReciboDigital tbSuministrosReciboDigital;
    @JoinColumn(name = "id_corr_recfac", referencedColumnName = "id_corr_recfac")
    @OneToOne(optional = false)
    private TbReciboFacturacion tbReciboFacturacion;

    public TbReciboDigitalEnviado() {
    }

    public TbReciboDigitalEnviado(Long idCorrReciboDigitalEnviado) {
        this.idCorrReciboDigitalEnviado = idCorrReciboDigitalEnviado;
    }

    public TbReciboDigitalEnviado(Long idCorrReciboDigitalEnviado, Date fechaEnvio, Date horaEnvio) {
        this.idCorrReciboDigitalEnviado = idCorrReciboDigitalEnviado;
        this.fechaEnvio = fechaEnvio;
        this.horaEnvio = horaEnvio;
    }

    public Long getIdCorrReciboDigitalEnviado() {
        return idCorrReciboDigitalEnviado;
    }

    public void setIdCorrReciboDigitalEnviado(Long idCorrReciboDigitalEnviado) {
        this.idCorrReciboDigitalEnviado = idCorrReciboDigitalEnviado;
    }

    public Date getFechaEnvio() {
        return fechaEnvio;
    }

    public void setFechaEnvio(Date fechaEnvio) {
        this.fechaEnvio = fechaEnvio;
    }

    public Date getHoraEnvio() {
        return horaEnvio;
    }

    public void setHoraEnvio(Date horaEnvio) {
        this.horaEnvio = horaEnvio;
    }
    
    public String getCorreoElectronicoEmisor() {
        return correoElectronicoEmisor;
    }

    public void setCorreoElectronicoEmisor(String correoElectronicoEmisor) {
        this.correoElectronicoEmisor = correoElectronicoEmisor;
    }
    
    public TbSuministrosReciboDigital getTbSuministrosReciboDigital() {
        return tbSuministrosReciboDigital;
    }

    public void setTbSuministrosReciboDigital(TbSuministrosReciboDigital tbSuministrosReciboDigital) {
        this.tbSuministrosReciboDigital = tbSuministrosReciboDigital;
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
        hash += (idCorrReciboDigitalEnviado != null ? idCorrReciboDigitalEnviado.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof TbReciboDigitalEnviado)) {
            return false;
        }
        TbReciboDigitalEnviado other = (TbReciboDigitalEnviado) object;
        if ((this.idCorrReciboDigitalEnviado == null && other.idCorrReciboDigitalEnviado != null) || (this.idCorrReciboDigitalEnviado != null && !this.idCorrReciboDigitalEnviado.equals(other.idCorrReciboDigitalEnviado))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "entidades.TbReciboDigitalEnviado[ idCorrReciboDigitalEnviado=" + idCorrReciboDigitalEnviado + " ]";
    }
    
}
