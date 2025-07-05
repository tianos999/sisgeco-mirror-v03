/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package comercial.entity;

import java.io.Serializable;
import java.util.Date;
import jakarta.persistence.Basic;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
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
 * @author christian
 */
@Entity
@Table(name = "tb_oficio_remision_expediente_a_sunass")
@XmlRootElement
@NamedQueries({
    @NamedQuery(name = "TbOficioRemisionExpedienteASunass.findAll", query = "SELECT t FROM TbOficioRemisionExpedienteASunass t"),
    @NamedQuery(name = "TbOficioRemisionExpedienteASunass.findByIdCorrOficioRemisionExpedienteASunass", query = "SELECT t FROM TbOficioRemisionExpedienteASunass t WHERE t.idCorrOficioRemisionExpedienteASunass = :idCorrOficioRemisionExpedienteASunass"),
    @NamedQuery(name = "TbOficioRemisionExpedienteASunass.findByFechaRegistro", query = "SELECT t FROM TbOficioRemisionExpedienteASunass t WHERE t.fechaRegistro = :fechaRegistro"),
    @NamedQuery(name = "TbOficioRemisionExpedienteASunass.findByOficioNumero", query = "SELECT t FROM TbOficioRemisionExpedienteASunass t WHERE t.oficioNumero = :oficioNumero"),
    @NamedQuery(name = "TbOficioRemisionExpedienteASunass.findByOficioAnio", query = "SELECT t FROM TbOficioRemisionExpedienteASunass t WHERE t.oficioAnio = :oficioAnio"),
    @NamedQuery(name = "TbOficioRemisionExpedienteASunass.findByCuerpoOficio", query = "SELECT t FROM TbOficioRemisionExpedienteASunass t WHERE t.cuerpoOficio = :cuerpoOficio")})
public class TbOficioRemisionExpedienteASunass implements Serializable {
    private static final long serialVersionUID = 1L;
    @Id
    @Basic(optional = false)
    @Column(name = "id_corr_oficio_remision_expediente_a_sunass")
    @GeneratedValue(strategy= GenerationType.SEQUENCE,generator="myGeneradorTbOficioRemisionExpedienteASunass")
    @SequenceGenerator(name="myGeneradorTbOficioRemisionExpedienteASunass",sequenceName="tb_oficio_remision_expediente_id_corr_oficio_remision_exped_seq",allocationSize=1)
    private Long idCorrOficioRemisionExpedienteASunass;
    @Basic(optional = false)
    @Column(name = "fecha_registro")
    @Temporal(TemporalType.TIMESTAMP)
    private Date fechaRegistro;
    @Basic(optional = false)
    @Column(name = "oficio_numero")
    private long oficioNumero;
    @Basic(optional = false)
    @Column(name = "oficio_anio")
    private int oficioAnio;
    @Basic(optional = false)
    @Column(name = "cuerpo_oficio")
    private String cuerpoOficio;
    @Basic(optional = false)
    @Column(name = "id_corr_zonal")
    private long idCorrZonal;
    @Column(name = "dni_usuario")
    private String dniUsuario;
    @JoinColumn(name = "id_corr_recurso_apelacion", referencedColumnName = "id_corr_recurso_apelacion")
    @OneToOne(fetch = FetchType.LAZY)
    private TbRecursoApelacion tbRecursoApelacion;

    public TbOficioRemisionExpedienteASunass() {
    }

    public TbOficioRemisionExpedienteASunass(Long idCorrOficioRemisionExpedienteASunass) {
        this.idCorrOficioRemisionExpedienteASunass = idCorrOficioRemisionExpedienteASunass;
    }

    public TbOficioRemisionExpedienteASunass(Long idCorrOficioRemisionExpedienteASunass, Date fechaRegistro, long oficioNumero, int oficioAnio, String cuerpoOficio) {
        this.idCorrOficioRemisionExpedienteASunass = idCorrOficioRemisionExpedienteASunass;
        this.fechaRegistro = fechaRegistro;
        this.oficioNumero = oficioNumero;
        this.oficioAnio = oficioAnio;
        this.cuerpoOficio = cuerpoOficio;
    }

    public Long getIdCorrOficioRemisionExpedienteASunass() {
        return idCorrOficioRemisionExpedienteASunass;
    }

    public void setIdCorrOficioRemisionExpedienteASunass(Long idCorrOficioRemisionExpedienteASunass) {
        this.idCorrOficioRemisionExpedienteASunass = idCorrOficioRemisionExpedienteASunass;
    }

    public Date getFechaRegistro() {
        return fechaRegistro;
    }

    public void setFechaRegistro(Date fechaRegistro) {
        this.fechaRegistro = fechaRegistro;
    }

    public long getOficioNumero() {
        return oficioNumero;
    }

    public void setOficioNumero(long oficioNumero) {
        this.oficioNumero = oficioNumero;
    }

    public int getOficioAnio() {
        return oficioAnio;
    }

    public void setOficioAnio(int oficioAnio) {
        this.oficioAnio = oficioAnio;
    }

    public String getCuerpoOficio() {
        return cuerpoOficio;
    }

    public void setCuerpoOficio(String cuerpoOficio) {
        this.cuerpoOficio = cuerpoOficio;
    }
    
    public long getIdCorrZonal() {
        return idCorrZonal;
    }

    public void setIdCorrZonal(long idCorrZonal) {
        this.idCorrZonal = idCorrZonal;
    }

    public String getDniUsuario() {
        return dniUsuario;
    }

    public void setDniUsuario(String dniUsuario) {
        this.dniUsuario = dniUsuario;
    }
    
    public TbRecursoApelacion getTbRecursoApelacion() {
        return tbRecursoApelacion;
    }

    public void setTbRecursoApelacion(TbRecursoApelacion tbRecursoApelacion) {
        this.tbRecursoApelacion = tbRecursoApelacion;
    }
    
    @Override
    public int hashCode() {
        int hash = 0;
        hash += (idCorrOficioRemisionExpedienteASunass != null ? idCorrOficioRemisionExpedienteASunass.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof TbOficioRemisionExpedienteASunass)) {
            return false;
        }
        TbOficioRemisionExpedienteASunass other = (TbOficioRemisionExpedienteASunass) object;
        if ((this.idCorrOficioRemisionExpedienteASunass == null && other.idCorrOficioRemisionExpedienteASunass != null) || (this.idCorrOficioRemisionExpedienteASunass != null && !this.idCorrOficioRemisionExpedienteASunass.equals(other.idCorrOficioRemisionExpedienteASunass))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "comercial.entity.TbOficioRemisionExpedienteASunass[ idCorrOficioRemisionExpedienteASunass=" + idCorrOficioRemisionExpedienteASunass + " ]";
    }
    
}
