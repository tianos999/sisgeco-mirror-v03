/*
 * To change this template, choose Tools | Templates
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
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.NamedQueries;
import jakarta.persistence.NamedQuery;
import jakarta.persistence.OneToMany;
import jakarta.persistence.OneToOne;
import jakarta.persistence.SequenceGenerator;
import jakarta.persistence.Table;
import jakarta.persistence.Temporal;
import jakarta.persistence.TemporalType;
import javax.xml.bind.annotation.XmlRootElement;
import javax.xml.bind.annotation.XmlTransient;

/**
 *
 * @author jacostap
 */
@Entity
@Table(name = "tb_recurso_apelacion_resolucion_sunass")
@XmlRootElement
@NamedQueries({
    @NamedQuery(name = "TbRecursoApelacionResolucionSunass.findAll", query = "SELECT t FROM TbRecursoApelacionResolucionSunass t"),
    @NamedQuery(name = "TbRecursoApelacionResolucionSunass.findByIdCorrTbRecursoApelacionResolucionSunass", query = "SELECT t FROM TbRecursoApelacionResolucionSunass t WHERE t.idCorrTbRecursoApelacionResolucionSunass = :idCorrTbRecursoApelacionResolucionSunass"),
    @NamedQuery(name = "TbRecursoApelacionResolucionSunass.findByRsNumero", query = "SELECT t FROM TbRecursoApelacionResolucionSunass t WHERE t.rsNumero = :rsNumero"),
    @NamedQuery(name = "TbRecursoApelacionResolucionSunass.findByRsAnio", query = "SELECT t FROM TbRecursoApelacionResolucionSunass t WHERE t.rsAnio = :rsAnio"),
    @NamedQuery(name = "TbRecursoApelacionResolucionSunass.findByRsAnioNumero", query = "SELECT t FROM TbRecursoApelacionResolucionSunass t WHERE t.rsAnio = :rsAnio and t.rsNumero = :rsNumero"),
    @NamedQuery(name = "TbRecursoApelacionResolucionSunass.findByRsComplemento", query = "SELECT t FROM TbRecursoApelacionResolucionSunass t WHERE t.rsComplemento = :rsComplemento"),
    @NamedQuery(name = "TbRecursoApelacionResolucionSunass.findByRsFechaEmision", query = "SELECT t FROM TbRecursoApelacionResolucionSunass t WHERE t.rsFechaEmision = :rsFechaEmision"),
    @NamedQuery(name = "TbRecursoApelacionResolucionSunass.findByIdUsuario", query = "SELECT t FROM TbRecursoApelacionResolucionSunass t WHERE t.idUsuario = :idUsuario"),
    @NamedQuery(name = "TbRecursoApelacionResolucionSunass.findByNombreUsuario", query = "SELECT t FROM TbRecursoApelacionResolucionSunass t WHERE t.nombreUsuario = :nombreUsuario"),
    @NamedQuery(name = "TbRecursoApelacionResolucionSunass.findByObservacion", query = "SELECT t FROM TbRecursoApelacionResolucionSunass t WHERE t.observacion = :observacion"),
    @NamedQuery(name = "TbRecursoApelacionResolucionSunass.findByFechaRegistro", query = "SELECT t FROM TbRecursoApelacionResolucionSunass t WHERE t.fechaRegistro = :fechaRegistro"),
    @NamedQuery(name = "TbRecursoApelacionResolucionSunass.findByIdCorrRecursoApelacion", query = "SELECT t FROM TbRecursoApelacionResolucionSunass t WHERE t.tbRecursoApelacion = :tbRecursoApelacion")
})
public class TbRecursoApelacionResolucionSunass implements Serializable {
    private static final long serialVersionUID = 1L;
    @Id
    @Basic(optional = false)
    @Column(name = "id_corr_tb_recurso_apelacion_resolucion_sunass")
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "myGeneradorTbRecursoApelacionResolucionSunass")
    @SequenceGenerator(name = "myGeneradorTbRecursoApelacionResolucionSunass", sequenceName = "tb_recurso_apelacion_resoluci_id_corr_tb_recurso_apelacion__seq", allocationSize = 1)
    private Long idCorrTbRecursoApelacionResolucionSunass;
    @Basic(optional = false)
    @Column(name = "rs_numero")
    private String rsNumero;
    @Basic(optional = false)
    @Column(name = "rs_anio")
    private String rsAnio;
    @Column(name = "rs_complemento")
    private String rsComplemento;
    @Basic(optional = false)
    @Column(name = "rs_fecha_emision")
    @Temporal(TemporalType.DATE)
    private Date rsFechaEmision;    
    @Column(name = "id_usuario")
    private String idUsuario;    
    @Column(name = "nombre_usuario")
    private String nombreUsuario;
    @Column(name = "observacion")
    private String observacion;    
    @Column(name = "fecha_registro")
    @Temporal(TemporalType.TIMESTAMP)
    private Date fechaRegistro;    
    @Column(name = "id_tipo_sala_t")
    private String idTipoSalaT;  
    @Column(name = "fecha_recepcion")
    @Temporal(TemporalType.DATE)
    private Date fechaRecepcion;  
    @Column(name = "visto")
    private String visto;  
    @Column(name = "materia_controvertida")
    private String materiaControvertida;  
    @Column(name = "analisis")
    private String analisis;  
    @Column(name = "resolucion_sunass")
    private String resolucionSunass;  
    @Column(name = "fecha_hora_inicio_atencion")
    @Temporal(TemporalType.TIMESTAMP)
    private Date fechaHoraInicioAtencion;
        
    @OneToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "id_corr_recurso_apelacion", referencedColumnName = "id_corr_recurso_apelacion")    
    private TbRecursoApelacion tbRecursoApelacion;    
    @OneToMany(cascade = CascadeType.ALL, mappedBy = "tbRecursoApelacionResolucionSunass")
    private Collection<TbRecursoApelacionResolucionSunassArticulos> tbRecursoApelacionResolucionSunassArticulosCollection;    

    public TbRecursoApelacionResolucionSunass() {
    }

    public TbRecursoApelacionResolucionSunass(Long idCorrTbRecursoApelacionResolucionSunass) {
        this.idCorrTbRecursoApelacionResolucionSunass = idCorrTbRecursoApelacionResolucionSunass;
    }

    public TbRecursoApelacionResolucionSunass(Long idCorrTbRecursoApelacionResolucionSunass, String rsNumero, String rsAnio, String rsComplemento, Date rsFechaEmision) {
        this.idCorrTbRecursoApelacionResolucionSunass = idCorrTbRecursoApelacionResolucionSunass;
        this.rsNumero = rsNumero;
        this.rsAnio = rsAnio;
        this.rsComplemento = rsComplemento;
        this.rsFechaEmision = rsFechaEmision;
    }

    public Long getIdCorrTbRecursoApelacionResolucionSunass() {
        return idCorrTbRecursoApelacionResolucionSunass;
    }

    public void setIdCorrTbRecursoApelacionResolucionSunass(Long idCorrTbRecursoApelacionResolucionSunass) {
        this.idCorrTbRecursoApelacionResolucionSunass = idCorrTbRecursoApelacionResolucionSunass;
    }

    public String getRsNumero() {
        return rsNumero;
    }

    public void setRsNumero(String rsNumero) {
        this.rsNumero = rsNumero;
    }

    public String getRsAnio() {
        return rsAnio;
    }

    public void setRsAnio(String rsAnio) {
        this.rsAnio = rsAnio;
    }

    public String getRsComplemento() {
        return rsComplemento;
    }

    public void setRsComplemento(String rsComplemento) {
        this.rsComplemento = rsComplemento;
    }

    public Date getRsFechaEmision() {
        return rsFechaEmision;
    }

    public void setRsFechaEmision(Date rsFechaEmision) {
        this.rsFechaEmision = rsFechaEmision;
    }

    public String getIdUsuario() {
        return idUsuario;
    }

    public void setIdUsuario(String idUsuario) {
        this.idUsuario = idUsuario;
    }

    public String getNombreUsuario() {
        return nombreUsuario;
    }

    public void setNombreUsuario(String nombreUsuario) {
        this.nombreUsuario = nombreUsuario;
    }

    public String getIdTipoSalaT() {
        return idTipoSalaT;
    }

    public void setIdTipoSalaT(String idTipoSalaT) {
        this.idTipoSalaT = idTipoSalaT;
    }

    public Date getFechaRecepcion() {
        return fechaRecepcion;
    }

    public void setFechaRecepcion(Date fechaRecepcion) {
        this.fechaRecepcion = fechaRecepcion;
    }

    public String getVisto() {
        return visto;
    }

    public void setVisto(String visto) {
        this.visto = visto;
    }

    public String getMateriaControvertida() {
        return materiaControvertida;
    }

    public void setMateriaControvertida(String materiaControvertida) {
        this.materiaControvertida = materiaControvertida;
    }

    public String getAnalisis() {
        return analisis;
    }

    public void setAnalisis(String analisis) {
        this.analisis = analisis;
    }
    
    @XmlTransient
    public Collection<TbRecursoApelacionResolucionSunassArticulos> getTbRecursoApelacionResolucionSunassArticulosCollection() {
        return tbRecursoApelacionResolucionSunassArticulosCollection;
    }

    public void setTbRecursoApelacionResolucionSunassArticulosCollection(Collection<TbRecursoApelacionResolucionSunassArticulos> tbRecursoApelacionResolucionSunassArticulosCollection) {
        this.tbRecursoApelacionResolucionSunassArticulosCollection = tbRecursoApelacionResolucionSunassArticulosCollection;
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
        hash += (idCorrTbRecursoApelacionResolucionSunass != null ? idCorrTbRecursoApelacionResolucionSunass.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof TbRecursoApelacionResolucionSunass)) {
            return false;
        }
        TbRecursoApelacionResolucionSunass other = (TbRecursoApelacionResolucionSunass) object;
        if ((this.idCorrTbRecursoApelacionResolucionSunass == null && other.idCorrTbRecursoApelacionResolucionSunass != null) || (this.idCorrTbRecursoApelacionResolucionSunass != null && !this.idCorrTbRecursoApelacionResolucionSunass.equals(other.idCorrTbRecursoApelacionResolucionSunass))) {
            return false;
        }
        return true;
    }

    public String getObservacion() {
        return observacion;
    }

    public void setObservacion(String observacion) {
        this.observacion = observacion;
    }

    public Date getFechaRegistro() {
        return fechaRegistro;
    }

    public void setFechaRegistro(Date fechaRegistro) {
        this.fechaRegistro = fechaRegistro;
    }

    public String getResolucionSunass() {
        return resolucionSunass;
    }

    public void setResolucionSunass(String resolucionSunass) {
        this.resolucionSunass = resolucionSunass;
    }

    public Date getFechaHoraInicioAtencion() {
        return fechaHoraInicioAtencion;
    }

    public void setFechaHoraInicioAtencion(Date fechaHoraInicioAtencion) {
        this.fechaHoraInicioAtencion = fechaHoraInicioAtencion;
    }
    
    @Override
    public String toString() {
        return "TbRecursoApelacionResolucionSunass{" + "idCorrTbRecursoApelacionResolucionSunass=" + idCorrTbRecursoApelacionResolucionSunass + ", rsNumero=" + rsNumero + ", rsAnio=" + rsAnio + ", rsComplemento=" + rsComplemento + ", rsFechaEmision=" + rsFechaEmision + ", idUsuario=" + idUsuario + ", nombreUsuario=" + nombreUsuario + ", observacion=" + observacion + ", fechaRegistro=" + fechaRegistro + '}';
    }            
}
