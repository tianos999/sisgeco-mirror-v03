/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package otass.entity;

import java.io.Serializable;
import java.util.Collection;
import java.util.Date;
import javax.persistence.Basic;
import javax.persistence.CascadeType;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.FetchType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.NamedQueries;
import javax.persistence.NamedQuery;
import javax.persistence.OneToMany;
import javax.persistence.Table;
import javax.persistence.Temporal;
import javax.persistence.TemporalType;
import javax.persistence.Transient;
import javax.xml.bind.annotation.XmlRootElement;
import javax.xml.bind.annotation.XmlTransient;

/**
 *
 * @author denyl
 */
@Entity
@Table(name = "tb_proyecto_otass_personal")
@XmlRootElement
@NamedQueries({
    @NamedQuery(name = "TbProyectoOtassPersonal.findAll", query = "SELECT t FROM TbProyectoOtassPersonal t"),
    @NamedQuery(name = "TbProyectoOtassPersonal.findByIdProyectoOtassPersonal", query = "SELECT t FROM TbProyectoOtassPersonal t WHERE t.idProyectoOtassPersonal = :idProyectoOtassPersonal"),
    @NamedQuery(name = "TbProyectoOtassPersonal.findByIdPersona", query = "SELECT t FROM TbProyectoOtassPersonal t WHERE t.idPersona = :idPersona"),    
    @NamedQuery(name = "TbProyectoOtassPersonal.findByNombres", query = "SELECT t FROM TbProyectoOtassPersonal t WHERE t.nombres = :nombres"),
    @NamedQuery(name = "TbProyectoOtassPersonal.findByApellidoPaterno", query = "SELECT t FROM TbProyectoOtassPersonal t WHERE t.apellidoPaterno = :apellidoPaterno"),
    @NamedQuery(name = "TbProyectoOtassPersonal.findByApellidoMaterno", query = "SELECT t FROM TbProyectoOtassPersonal t WHERE t.apellidoMaterno = :apellidoMaterno"),
    @NamedQuery(name = "TbProyectoOtassPersonal.findByIdSuperior", query = "SELECT t FROM TbProyectoOtassPersonal t WHERE t.idSuperior = :idSuperior"),
    @NamedQuery(name = "TbProyectoOtassPersonal.findByIdPersonaByIdProyectoOtass", query = "SELECT t FROM TbProyectoOtassPersonal t WHERE t.idPersona = :idPersona and t.tbProyectoOtass.idProyectoOtass = :idProyectoOtass")
})
public class TbProyectoOtassPersonal implements Serializable {

    private static final long serialVersionUID = 1L;
    @Id    
    @Basic(optional = false)
    @Column(name = "id_proyecto_otass_personal")
    private Long idProyectoOtassPersonal;    
    @Basic(optional = false)
    @Column(name = "id_tipo_documento_t")
    private String idTipoDocumentoT;     
    @Basic(optional = false)
    @Column(name = "id_persona")
    private String idPersona;
    @Basic(optional = false)
    @Column(name = "nombre_proyecto_otass")
    private String nombreProyectoOtass;
    @Basic(optional = false)
    @Column(name = "id_provincia")
    private int idProvincia;    
    @Basic(optional = false)
    @Column(name = "des_provincia")
    private String desProvincia;
    @Basic(optional = false)
    @Column(name = "id_distrito")
    private int idDistrito;    
    @Basic(optional = false)
    @Column(name = "des_distrito")
    private String desDistrito;
    @Basic(optional = false)
    @Column(name = "id_tipo_personal_t")
    private int idTipoPersonalT;
    @Basic(optional = false)
    @Column(name = "des_tipo_personal_t")
    private String desTipoPersonalT;
    @Basic(optional = false)
    @Column(name = "nombres")
    private String nombres;
    @Basic(optional = false)
    @Column(name = "apellido_paterno")
    private String apellidoPaterno;
    @Basic(optional = false)
    @Column(name = "apellido_materno")
    private String apellidoMaterno;
    @Basic(optional = false)
    @Column(name = "nombre_completo")
    private String nombreCompleto;
    @Column(name = "id_superior")
    private String idSuperior;
    @Basic(optional = false)
    @Column(name = "fecha_inicio_trabajo")
    @Temporal(TemporalType.TIMESTAMP)
    private Date fechaInicioTrabajo;
    @Basic(optional = false)
    @Column(name = "fecha_fin_trabajo")
    @Temporal(TemporalType.TIMESTAMP)
    private Date fechaFinTrabajo;
    @Column(name = "nombre_archivo_legajo")
    private String nombreArchivoLegajo;
    @Column(name = "url_archivo_legajo")
    private String urlArchivoLegajo;
    @Basic(optional = false)
    @Column(name = "flag_vacante")
    private Boolean flagVacante;        
    @Basic(optional = false)
    @Column(name = "flag_habilitado")
    private Boolean flagHabilitado;        
    @Column(name = "fecha_cambia_flag_habilitado")
    @Temporal(TemporalType.TIMESTAMP)
    private Date fechaCambiaFlagHabilitado;    
    @Column(name = "id_usuario_cambia_flag_habilitado")
    private String idUsuarioCambiaFlagHabilitado;
    @Column(name = "observacion_cambia_flag_habilitado")
    private String observacionCambiaFlagHabilitado;  
    @Basic(optional = false)
    @Column(name = "fecha_registro")
    @Temporal(TemporalType.TIMESTAMP)
    private Date fechaRegistro;
    @Basic(optional = false)
    @Column(name = "id_usuario_registro")
    private String idUsuarioRegistro;
    @JoinColumn(name = "id_proyecto_otass_zonal", referencedColumnName = "id_proyecto_otass_zonal")
    @ManyToOne(optional = false)
    private TbProyectoOtassZonal tbProyectoOtassZonal;
    @JoinColumn(name = "id_proyecto_otass", referencedColumnName = "id_proyecto_otass")
    @ManyToOne(optional = false, fetch = FetchType.EAGER)
    private TbProyectoOtass tbProyectoOtass;  
    @OneToMany(cascade = CascadeType.ALL, mappedBy = "tbProyectoOtassPersonal")
    private Collection<TbProyectoOtassPersonalMeta> tbProyectoOtassPersonalMetaCollection;

    public TbProyectoOtassPersonal() {
    }

    public TbProyectoOtassPersonal(Long idProyectoOtassPersonal) {
        this.idProyectoOtassPersonal = idProyectoOtassPersonal;
    }

    public Long getIdProyectoOtassPersonal() {
        return idProyectoOtassPersonal;
    }

    public void setIdProyectoOtassPersonal(Long idProyectoOtassPersonal) {
        this.idProyectoOtassPersonal = idProyectoOtassPersonal;
    }

    public String getIdTipoDocumentoT() {
        return idTipoDocumentoT;
    }

    public void setIdTipoDocumentoT(String idTipoDocumentoT) {
        this.idTipoDocumentoT = idTipoDocumentoT;
    }

    public String getNombreProyectoOtass() {
        return nombreProyectoOtass;
    }

    public void setNombreProyectoOtass(String nombreProyectoOtass) {
        this.nombreProyectoOtass = nombreProyectoOtass;
    }
        
    public int getIdProvincia() {
        return idProvincia;
    }

    public void setIdProvincia(int idProvincia) {
        this.idProvincia = idProvincia;
    }

    public String getDesProvincia() {
        return desProvincia;
    }

    public void setDesProvincia(String desProvincia) {
        this.desProvincia = desProvincia;
    }

    public int getIdDistrito() {
        return idDistrito;
    }

    public void setIdDistrito(int idDistrito) {
        this.idDistrito = idDistrito;
    }
    
    public String getDesDistrito() {
        return desDistrito;
    }

    public void setDesDistrito(String desDistrito) {
        this.desDistrito = desDistrito;
    }
    
    public String getIdPersona() {
        return idPersona;
    }

    public void setIdPersona(String idPersona) {
        this.idPersona = idPersona;
    }

    public int getIdTipoPersonalT() {
        return idTipoPersonalT;
    }

    public void setIdTipoPersonalT(int idTipoPersonalT) {
        this.idTipoPersonalT = idTipoPersonalT;
    }

    public String getDesTipoPersonalT() {
        return desTipoPersonalT;
    }

    public void setDesTipoPersonalT(String desTipoPersonalT) { 
        this.desTipoPersonalT = desTipoPersonalT;
    }

    public String getNombres() {
        return nombres;
    }

    public void setNombres(String nombres) {
        this.nombres = nombres;
    }

    public String getApellidoPaterno() {
        return apellidoPaterno;
    }

    public void setApellidoPaterno(String apellidoPaterno) {
        this.apellidoPaterno = apellidoPaterno;
    }

    public String getApellidoMaterno() {
        return apellidoMaterno;
    }

    public void setApellidoMaterno(String apellidoMaterno) {
        this.apellidoMaterno = apellidoMaterno;
    }

    public String getNombreCompleto() {
        return nombreCompleto;
    }

    public void setNombreCompleto(String nombreCompleto) {
        this.nombreCompleto = nombreCompleto;
    }

    public String getIdSuperior() {
        return idSuperior;
    }

    public void setIdSuperior(String idSuperior) {
        this.idSuperior = idSuperior;
    }

    public Date getFechaRegistro() {
        return fechaRegistro;
    }

    public void setFechaRegistro(Date fechaRegistro) {
        this.fechaRegistro = fechaRegistro;
    }

    public Boolean getFlagHabilitado() {
        return flagHabilitado;
    }

    public void setFlagHabilitado(Boolean flagHabilitado) {
        this.flagHabilitado = flagHabilitado;
    }    

    public Date getFechaCambiaFlagHabilitado() {
        return fechaCambiaFlagHabilitado;
    }

    public void setFechaCambiaFlagHabilitado(Date fechaCambiaFlagHabilitado) {
        this.fechaCambiaFlagHabilitado = fechaCambiaFlagHabilitado;
    }

    public String getIdUsuarioCambiaFlagHabilitado() {
        return idUsuarioCambiaFlagHabilitado;
    }

    public void setIdUsuarioCambiaFlagHabilitado(String idUsuarioCambiaFlagHabilitado) {
        this.idUsuarioCambiaFlagHabilitado = idUsuarioCambiaFlagHabilitado;
    }
    
    public String getObservacionCambiaFlagHabilitado() {
        return observacionCambiaFlagHabilitado;
    }

    public void setObservacionCambiaFlagHabilitado(String observacionCambiaFlagHabilitado) {
        this.observacionCambiaFlagHabilitado = observacionCambiaFlagHabilitado;
    }
    
    public String getIdUsuarioRegistro() {
        return idUsuarioRegistro;
    }

    public void setIdUsuarioRegistro(String idUsuarioRegistro) {
        this.idUsuarioRegistro = idUsuarioRegistro;
    }

    public TbProyectoOtassZonal getTbProyectoOtassZonal() {
        return tbProyectoOtassZonal;
    }

    public void setTbProyectoOtassZonal(TbProyectoOtassZonal tbProyectoOtassZonal) {
        this.tbProyectoOtassZonal = tbProyectoOtassZonal;
    }
    
    public TbProyectoOtass getTbProyectoOtass() {
        return tbProyectoOtass;
    }

    public void setTbProyectoOtass(TbProyectoOtass tbProyectoOtass) {
        this.tbProyectoOtass = tbProyectoOtass;
    }
    
    @Override
    public int hashCode() {
        int hash = 0;
        hash += (idProyectoOtassPersonal != null ? idProyectoOtassPersonal.hashCode() : 0);
        return hash;
    }

    public Date getFechaInicioTrabajo() {
        return fechaInicioTrabajo;
    }

    public void setFechaInicioTrabajo(Date fechaInicioTrabajo) {
        this.fechaInicioTrabajo = fechaInicioTrabajo;
    }

    public Date getFechaFinTrabajo() {
        return fechaFinTrabajo;
    }

    public void setFechaFinTrabajo(Date fechaFinTrabajo) {
        this.fechaFinTrabajo = fechaFinTrabajo;
    }

    public String getNombreArchivoLegajo() {
        return nombreArchivoLegajo;
    }

    public void setNombreArchivoLegajo(String nombreArchivoLegajo) {
        this.nombreArchivoLegajo = nombreArchivoLegajo;
    }

    public String getUrlArchivoLegajo() {
        return urlArchivoLegajo;
    }

    public void setUrlArchivoLegajo(String urlArchivoLegajo) {
        this.urlArchivoLegajo = urlArchivoLegajo;
    }

    public Boolean getFlagVacante() {
        return flagVacante;
    }

    public void setFlagVacante(Boolean flagVacante) {
        this.flagVacante = flagVacante;
    }
    
    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof TbProyectoOtassPersonal)) {
            return false;
        }
        TbProyectoOtassPersonal other = (TbProyectoOtassPersonal) object;
        if ((this.idProyectoOtassPersonal == null && other.idProyectoOtassPersonal != null) || (this.idProyectoOtassPersonal != null && !this.idProyectoOtassPersonal.equals(other.idProyectoOtassPersonal))) {
            return false;
        }
        return true;
    }
    @XmlTransient
    public Collection<TbProyectoOtassPersonalMeta> getTbProyectoOtassPersonalMetaCollection() {
        return tbProyectoOtassPersonalMetaCollection;
    }

    public void setTbProyectoOtassPersonalMetaCollection(Collection<TbProyectoOtassPersonalMeta> tbProyectoOtassPersonalMetaCollection) {
        this.tbProyectoOtassPersonalMetaCollection = tbProyectoOtassPersonalMetaCollection;
    }

    @Override
    public String toString() {
        return "TbProyectoOtassPersonal{" + "idProyectoOtassPersonal=" + idProyectoOtassPersonal + ", idTipoDocumentoT=" + idTipoDocumentoT + ", idPersona=" + idPersona + ", nombreProyectoOtass=" + nombreProyectoOtass + 
        ", idProvincia=" + idProvincia + ", desProvincia=" + desProvincia + ", idDistrito=" + idDistrito + ", desDistrito=" + desDistrito + ", idTipoPersonalT=" + idTipoPersonalT + ", desTipoPersonalT=" + desTipoPersonalT + 
        ", nombres=" + nombres + ", apellidoPaterno=" + apellidoPaterno + ", apellidoMaterno=" + apellidoMaterno + ", nombreCompleto=" + nombreCompleto + ", idSuperior=" + idSuperior + ", fechaInicioTrabajo=" + fechaInicioTrabajo + 
        ", fechaFinTrabajo=" + fechaFinTrabajo + ", nombreArchivoLegajo=" + nombreArchivoLegajo + ", urlArchivoLegajo=" + urlArchivoLegajo + ", flagVacante=" + flagVacante + ", flagHabilitado=" + flagHabilitado + 
        ", fechaCambiaFlagHabilitado=" + fechaCambiaFlagHabilitado + ", idUsuarioCambiaFlagHabilitado=" + idUsuarioCambiaFlagHabilitado + ", observacionCambiaFlagHabilitado=" + observacionCambiaFlagHabilitado + 
        ", fechaRegistro=" + fechaRegistro + ", idUsuarioRegistro=" + idUsuarioRegistro + '}';
    }
    
    
}
