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
@Table(name = "tb_parametros_notificaciones_sms")
@XmlRootElement
@NamedQueries({
    @NamedQuery(name = "TbParametrosNotificacionesSms.findAll", query = "SELECT t FROM TbParametrosNotificacionesSms t"),
    @NamedQuery(name = "TbParametrosNotificacionesSms.findByIdCorrParametroNotificacionesSms", query = "SELECT t FROM TbParametrosNotificacionesSms t WHERE t.idCorrParametroNotificacionesSms = :idCorrParametroNotificacionesSms"),
    @NamedQuery(name = "TbParametrosNotificacionesSms.findByNumeroCelular", query = "SELECT t FROM TbParametrosNotificacionesSms t WHERE t.numeroCelular = :numeroCelular"),
    @NamedQuery(name = "TbParametrosNotificacionesSms.findByTokenScm", query = "SELECT t FROM TbParametrosNotificacionesSms t WHERE t.tokenScm = :tokenScm"),
    @NamedQuery(name = "TbParametrosNotificacionesSms.findByVigente", query = "SELECT t FROM TbParametrosNotificacionesSms t WHERE t.vigente = :vigente"),
    @NamedQuery(name = "TbParametrosNotificacionesSms.findByFechaAlta", query = "SELECT t FROM TbParametrosNotificacionesSms t WHERE t.fechaAlta = :fechaAlta"),
    @NamedQuery(name = "TbParametrosNotificacionesSms.findByFechaBaja", query = "SELECT t FROM TbParametrosNotificacionesSms t WHERE t.fechaBaja = :fechaBaja")})
public class TbParametrosNotificacionesSms implements Serializable {

    private static final long serialVersionUID = 1L;
    @Id
    @Basic(optional = false)
    @Column(name = "id_corr_parametro_notificaciones_sms")
    @GeneratedValue(strategy = GenerationType.SEQUENCE,generator="myGeneradorTbParametrosNotificacionesSms")
    @SequenceGenerator(name="myGeneradorTbParametrosNotificacionesSms", sequenceName="tb_parametros_notificaciones__id_corr_parametro_notificacio_seq",allocationSize=1)
    private Long idCorrParametroNotificacionesSms;
    @Basic(optional = false)
    @Column(name = "numero_celular")
    private String numeroCelular;
    @Basic(optional = false)
    @Column(name = "token_scm")
    private String tokenScm;
    @Basic(optional = false)
    @Column(name = "vigente")
    private boolean vigente;
    @Basic(optional = false)
    @Column(name = "fecha_alta")
    @Temporal(TemporalType.TIMESTAMP)
    private Date fechaAlta;
    @Column(name = "fecha_baja")
    @Temporal(TemporalType.TIMESTAMP)
    private Date fechaBaja;

    public TbParametrosNotificacionesSms() {
    }

    public TbParametrosNotificacionesSms(Long idCorrParametroNotificacionesSms) {
        this.idCorrParametroNotificacionesSms = idCorrParametroNotificacionesSms;
    }

    public TbParametrosNotificacionesSms(Long idCorrParametroNotificacionesSms, String numeroCelular, String tokenScm, boolean vigente, Date fechaAlta) {
        this.idCorrParametroNotificacionesSms = idCorrParametroNotificacionesSms;
        this.numeroCelular = numeroCelular;
        this.tokenScm = tokenScm;
        this.vigente = vigente;
        this.fechaAlta = fechaAlta;
    }

    public Long getIdCorrParametroNotificacionesSms() {
        return idCorrParametroNotificacionesSms;
    }

    public void setIdCorrParametroNotificacionesSms(Long idCorrParametroNotificacionesSms) {
        this.idCorrParametroNotificacionesSms = idCorrParametroNotificacionesSms;
    }

    public String getNumeroCelular() {
        return numeroCelular;
    }

    public void setNumeroCelular(String numeroCelular) {
        this.numeroCelular = numeroCelular;
    }

    public String getTokenScm() {
        return tokenScm;
    }

    public void setTokenScm(String tokenScm) {
        this.tokenScm = tokenScm;
    }

    public boolean getVigente() {
        return vigente;
    }

    public void setVigente(boolean vigente) {
        this.vigente = vigente;
    }

    public Date getFechaAlta() {
        return fechaAlta;
    }

    public void setFechaAlta(Date fechaAlta) {
        this.fechaAlta = fechaAlta;
    }

    public Date getFechaBaja() {
        return fechaBaja;
    }

    public void setFechaBaja(Date fechaBaja) {
        this.fechaBaja = fechaBaja;
    }

    @Override
    public int hashCode() {
        int hash = 0;
        hash += (idCorrParametroNotificacionesSms != null ? idCorrParametroNotificacionesSms.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof TbParametrosNotificacionesSms)) {
            return false;
        }
        TbParametrosNotificacionesSms other = (TbParametrosNotificacionesSms) object;
        if ((this.idCorrParametroNotificacionesSms == null && other.idCorrParametroNotificacionesSms != null) || (this.idCorrParametroNotificacionesSms != null && !this.idCorrParametroNotificacionesSms.equals(other.idCorrParametroNotificacionesSms))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "entidades.TbParametrosNotificacionesSms[ idCorrParametroNotificacionesSms=" + idCorrParametroNotificacionesSms + " ]";
    }
    
}
