/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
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
 * @author EYLER CRUZ
 */
@Entity
@Table(name = "tb_queja_resolucion_sunass")
@XmlRootElement
@NamedQueries({
    @NamedQuery(name = "TbQuejaResolucionSunass.findAll", query = "SELECT t FROM TbQuejaResolucionSunass t"),
    @NamedQuery(name = "TbQuejaResolucionSunass.findByIdCorrTbQuejaResolucionSunass", query = "SELECT t FROM TbQuejaResolucionSunass t WHERE t.idCorrTbQuejaResolucionSunass = :idCorrTbQuejaResolucionSunass"),
    @NamedQuery(name = "TbQuejaResolucionSunass.findByRsNumero", query = "SELECT t FROM TbQuejaResolucionSunass t WHERE t.rsNumero = :rsNumero"),
    @NamedQuery(name = "TbQuejaResolucionSunass.findByRsAnio", query = "SELECT t FROM TbQuejaResolucionSunass t WHERE t.rsAnio = :rsAnio"),
    @NamedQuery(name = "TbQuejaResolucionSunass.findByRsAnioNumero", query = "SELECT t FROM TbQuejaResolucionSunass t WHERE t.rsAnio = :rsAnio and t.rsNumero = :rsNumero"),
    @NamedQuery(name = "TbQuejaResolucionSunass.findByRsComplemento", query = "SELECT t FROM TbQuejaResolucionSunass t WHERE t.rsComplemento = :rsComplemento"),
    @NamedQuery(name = "TbQuejaResolucionSunass.findByRsFechaEmision", query = "SELECT t FROM TbQuejaResolucionSunass t WHERE t.rsFechaEmision = :rsFechaEmision"),
    @NamedQuery(name = "TbQuejaResolucionSunass.findByIdUsuario", query = "SELECT t FROM TbQuejaResolucionSunass t WHERE t.idUsuario = :idUsuario"),
    @NamedQuery(name = "TbQuejaResolucionSunass.findByNombreUsuario", query = "SELECT t FROM TbQuejaResolucionSunass t WHERE t.nombreUsuario = :nombreUsuario"),
    @NamedQuery(name = "TbQuejaResolucionSunass.findByFechaRegistro", query = "SELECT t FROM TbQuejaResolucionSunass t WHERE t.fechaRegistro = :fechaRegistro"),
    @NamedQuery(name = "TbQuejaResolucionSunass.findByObservacion", query = "SELECT t FROM TbQuejaResolucionSunass t WHERE t.observacion = :observacion"),
    @NamedQuery(name = "TbQuejaResolucionSunass.findByIdTipoSalaT", query = "SELECT t FROM TbQuejaResolucionSunass t WHERE t.idTipoSalaT = :idTipoSalaT"),
    @NamedQuery(name = "TbQuejaResolucionSunass.findByFechaRecepcion", query = "SELECT t FROM TbQuejaResolucionSunass t WHERE t.fechaRecepcion = :fechaRecepcion"),
    @NamedQuery(name = "TbQuejaResolucionSunass.findByVisto", query = "SELECT t FROM TbQuejaResolucionSunass t WHERE t.visto = :visto"),
    @NamedQuery(name = "TbQuejaResolucionSunass.findByMateriaControvertida", query = "SELECT t FROM TbQuejaResolucionSunass t WHERE t.materiaControvertida = :materiaControvertida"),
    @NamedQuery(name = "TbQuejaResolucionSunass.findByAnalisis", query = "SELECT t FROM TbQuejaResolucionSunass t WHERE t.analisis = :analisis"),
    @NamedQuery(name = "TbQuejaResolucionSunass.findByResolucionSunass", query = "SELECT t FROM TbQuejaResolucionSunass t WHERE t.resolucionSunass = :resolucionSunass")})
public class TbQuejaResolucionSunass implements Serializable {

    private static final long serialVersionUID = 1L;
    @Id
    //@GeneratedValue(strategy = GenerationType.IDENTITY)
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "myGeneradorTbQuejaResolucionSunass")
    @SequenceGenerator(name = "myGeneradorTbQuejaResolucionSunass", sequenceName = "se_tb_queja_resolucion_sunass", allocationSize = 1)
    @Basic(optional = false)
    @Column(name = "id_corr_tb_queja_resolucion_sunass")
    private Long idCorrTbQuejaResolucionSunass;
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
    @Column(name = "fecha_registro")
    @Temporal(TemporalType.TIMESTAMP)
    private Date fechaRegistro;
    @Column(name = "observacion")
    private String observacion;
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
    
    @OneToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "id_corr_queja", referencedColumnName = "id_corr_queja")    
    private TbQueja tbQueja;    
    @OneToMany(cascade = CascadeType.ALL, mappedBy = "tbQuejaResolucionSunass")
    private Collection<TbQuejaResolucionSunassArticulos> tbQuejaResolucionSunassArticulosCollection;

    public TbQuejaResolucionSunass() {
    }

    public TbQuejaResolucionSunass(Long idCorrTbQuejaResolucionSunass) {
        this.idCorrTbQuejaResolucionSunass = idCorrTbQuejaResolucionSunass;
    }

    public TbQuejaResolucionSunass(Long idCorrTbQuejaResolucionSunass, String rsNumero, String rsAnio, Date rsFechaEmision) {
        this.idCorrTbQuejaResolucionSunass = idCorrTbQuejaResolucionSunass;
        this.rsNumero = rsNumero;
        this.rsAnio = rsAnio;
        this.rsFechaEmision = rsFechaEmision;
    }

    public Long getIdCorrTbQuejaResolucionSunass() {
        return idCorrTbQuejaResolucionSunass;
    }

    public void setIdCorrTbQuejaResolucionSunass(Long idCorrTbQuejaResolucionSunass) {
        this.idCorrTbQuejaResolucionSunass = idCorrTbQuejaResolucionSunass;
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

    public Date getFechaRegistro() {
        return fechaRegistro;
    }

    public void setFechaRegistro(Date fechaRegistro) {
        this.fechaRegistro = fechaRegistro;
    }

    public String getObservacion() {
        return observacion;
    }

    public void setObservacion(String observacion) {
        this.observacion = observacion;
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

    public String getResolucionSunass() {
        return resolucionSunass;
    }

    public void setResolucionSunass(String resolucionSunass) {
        this.resolucionSunass = resolucionSunass;
    }

    public TbQueja getTbQueja() {
        return tbQueja;
    }

    public void setTbQueja(TbQueja tbQueja) {
        this.tbQueja = tbQueja;
    }
    
    @XmlTransient
    public Collection<TbQuejaResolucionSunassArticulos> getTbQuejaResolucionSunassArticulosCollection() {
        return tbQuejaResolucionSunassArticulosCollection;
    }

    public void setTbQuejaResolucionSunassArticulosCollection(Collection<TbQuejaResolucionSunassArticulos> tbQuejaResolucionSunassArticulosCollection) {
        this.tbQuejaResolucionSunassArticulosCollection = tbQuejaResolucionSunassArticulosCollection;
    }

    @Override
    public int hashCode() {
        int hash = 0;
        hash += (idCorrTbQuejaResolucionSunass != null ? idCorrTbQuejaResolucionSunass.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof TbQuejaResolucionSunass)) {
            return false;
        }
        TbQuejaResolucionSunass other = (TbQuejaResolucionSunass) object;
        if ((this.idCorrTbQuejaResolucionSunass == null && other.idCorrTbQuejaResolucionSunass != null) || (this.idCorrTbQuejaResolucionSunass != null && !this.idCorrTbQuejaResolucionSunass.equals(other.idCorrTbQuejaResolucionSunass))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "entidades.TbQuejaResolucionSunass[ idCorrTbQuejaResolucionSunass=" + idCorrTbQuejaResolucionSunass + " ]";
    }
    
}
