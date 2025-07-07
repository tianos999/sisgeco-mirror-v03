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
 * @author jacostap
 */
@Entity
@Table(name = "tb_suministros_recibo_digital")
@XmlRootElement
@NamedQueries({
    @NamedQuery(name = "TbSuministrosReciboDigital.findAll", query = "SELECT t FROM TbSuministrosReciboDigital t"),
    @NamedQuery(name = "TbSuministrosReciboDigital.findByIdSuministrosReciboDigital", query = "SELECT t FROM TbSuministrosReciboDigital t WHERE t.idSuministrosReciboDigital = :idSuministrosReciboDigital"),
    @NamedQuery(name = "TbSuministrosReciboDigital.findByEsPersonaJuridica", query = "SELECT t FROM TbSuministrosReciboDigital t WHERE t.esPersonaJuridica = :esPersonaJuridica"),
    @NamedQuery(name = "TbSuministrosReciboDigital.findByIdTipoSolicitante", query = "SELECT t FROM TbSuministrosReciboDigital t WHERE t.idTipoSolicitante = :idTipoSolicitante"),
    @NamedQuery(name = "TbSuministrosReciboDigital.findByDescripcionOtroTipoSolicitante", query = "SELECT t FROM TbSuministrosReciboDigital t WHERE t.descripcionOtroTipoSolicitante = :descripcionOtroTipoSolicitante"),
    @NamedQuery(name = "TbSuministrosReciboDigital.findByIdTipoDocumentoT", query = "SELECT t FROM TbSuministrosReciboDigital t WHERE t.idTipoDocumentoT = :idTipoDocumentoT"),
    @NamedQuery(name = "TbSuministrosReciboDigital.findByNumeroDocumento", query = "SELECT t FROM TbSuministrosReciboDigital t WHERE t.numeroDocumento = :numeroDocumento"),
    @NamedQuery(name = "TbSuministrosReciboDigital.findByApellidoPaterno", query = "SELECT t FROM TbSuministrosReciboDigital t WHERE t.apellidoPaterno = :apellidoPaterno"),
    @NamedQuery(name = "TbSuministrosReciboDigital.findByApellidoMaterno", query = "SELECT t FROM TbSuministrosReciboDigital t WHERE t.apellidoMaterno = :apellidoMaterno"),
    @NamedQuery(name = "TbSuministrosReciboDigital.findByNombres", query = "SELECT t FROM TbSuministrosReciboDigital t WHERE t.nombres = :nombres"),
    @NamedQuery(name = "TbSuministrosReciboDigital.findByTelefonoFijo", query = "SELECT t FROM TbSuministrosReciboDigital t WHERE t.telefonoFijo = :telefonoFijo"),
    @NamedQuery(name = "TbSuministrosReciboDigital.findByTelefonoCelular", query = "SELECT t FROM TbSuministrosReciboDigital t WHERE t.telefonoCelular = :telefonoCelular"),
    @NamedQuery(name = "TbSuministrosReciboDigital.findByCorreoElectronico", query = "SELECT t FROM TbSuministrosReciboDigital t WHERE t.correoElectronico = :correoElectronico"),
    @NamedQuery(name = "TbSuministrosReciboDigital.findByIdEstadoAfiliacion", query = "SELECT t FROM TbSuministrosReciboDigital t WHERE t.idEstadoAfiliacion = :idEstadoAfiliacion"),
    @NamedQuery(name = "TbSuministrosReciboDigital.findByFechaRegistro", query = "SELECT t FROM TbSuministrosReciboDigital t WHERE t.fechaRegistro = :fechaRegistro"),
    @NamedQuery(name = "TbSuministrosReciboDigital.findByHoraRegistro", query = "SELECT t FROM TbSuministrosReciboDigital t WHERE t.horaRegistro = :horaRegistro"),
    @NamedQuery(name = "TbSuministrosReciboDigital.findByTokenParaAfiliacion", query = "SELECT t FROM TbSuministrosReciboDigital t WHERE t.tokenParaAfiliacion = :tokenParaAfiliacion"),
    @NamedQuery(name = "TbSuministrosReciboDigital.findByFechaAfiliacion", query = "SELECT t FROM TbSuministrosReciboDigital t WHERE t.fechaAfiliacion = :fechaAfiliacion"),
    @NamedQuery(name = "TbSuministrosReciboDigital.findByHoraAfiliacion", query = "SELECT t FROM TbSuministrosReciboDigital t WHERE t.horaAfiliacion = :horaAfiliacion"),
    @NamedQuery(name = "TbSuministrosReciboDigital.findByTokenParaDesafiliacion", query = "SELECT t FROM TbSuministrosReciboDigital t WHERE t.tokenParaDesafiliacion = :tokenParaDesafiliacion"),
    @NamedQuery(name = "TbSuministrosReciboDigital.findByFechaDesafiliacion", query = "SELECT t FROM TbSuministrosReciboDigital t WHERE t.fechaDesafiliacion = :fechaDesafiliacion"),
    @NamedQuery(name = "TbSuministrosReciboDigital.findByHoraDesafiliacion", query = "SELECT t FROM TbSuministrosReciboDigital t WHERE t.horaDesafiliacion = :horaDesafiliacion"),
    @NamedQuery(name = "TbSuministrosReciboDigital.findBySuministroAfiliado", query = "SELECT t FROM TbSuministrosReciboDigital t WHERE t.tbSuministro.numInscripcion = :numInscripcion AND t.idEstadoAfiliacion = :idEstadoAfiliacion"),
    @NamedQuery(name = "TbSuministrosReciboDigital.findByDniUsuarioAfiliacion", query = "SELECT t FROM TbSuministrosReciboDigital t WHERE t.dniUsuarioAfiliacion = :dniUsuarioAfiliacion"),
    @NamedQuery(name = "TbSuministrosReciboDigital.findByDniUsuarioDesafiliacion", query = "SELECT t FROM TbSuministrosReciboDigital t WHERE t.dniUsuarioDesafiliacion = :dniUsuarioDesafiliacion")})
public class TbSuministrosReciboDigital implements Serializable {

    private static final long serialVersionUID = 1L;
    @Id
    @Basic(optional = false)
    @Column(name = "id_suministros_recibo_digital")
    @GeneratedValue(strategy = GenerationType.SEQUENCE,generator="myGeneradorTbSuministrosReciboDigital")
    @SequenceGenerator(name="myGeneradorTbSuministrosReciboDigital", sequenceName="tb_suministros_recibo_digital_id_suministros_recibo_digital_seq",allocationSize=1)
    private Long idSuministrosReciboDigital;
    @Basic(optional = false)
    @Column(name = "es_persona_juridica")
    private boolean esPersonaJuridica;
    @Basic(optional = false)
    @Column(name = "id_tipo_solicitante")
    private String idTipoSolicitante;
    @Column(name = "descripcion_otro_tipo_solicitante")
    private String descripcionOtroTipoSolicitante;
    @Basic(optional = false)
    @Column(name = "id_tipo_documento_t")
    private String idTipoDocumentoT;
    @Basic(optional = false)
    @Column(name = "numero_documento")
    private String numeroDocumento;
    @Column(name = "apellido_paterno")
    private String apellidoPaterno;
    @Column(name = "apellido_materno")
    private String apellidoMaterno;
    @Column(name = "nombres")
    private String nombres;
    @Column(name = "telefono_fijo")
    private String telefonoFijo;
    @Column(name = "telefono_celular")
    private String telefonoCelular;
    @Column(name = "correo_electronico")
    private String correoElectronico;
    @Basic(optional = false)
    @Column(name = "id_estado_afiliacion")
    private String idEstadoAfiliacion;
    @Basic(optional = false)
    @Column(name = "fecha_registro")
    @Temporal(TemporalType.DATE)
    private Date fechaRegistro;
    @Basic(optional = false)
    @Column(name = "hora_registro")
    @Temporal(TemporalType.TIME)
    private Date horaRegistro;
    @Basic(optional = false)
    @Column(name = "token_para_afiliacion")
    private String tokenParaAfiliacion;
    @Column(name = "fecha_afiliacion")
    @Temporal(TemporalType.DATE)
    private Date fechaAfiliacion;
    @Column(name = "hora_afiliacion")
    @Temporal(TemporalType.TIME)
    private Date horaAfiliacion;
    @Column(name = "token_para_desafiliacion")
    private String tokenParaDesafiliacion;
    @Column(name = "fecha_desafiliacion")
    @Temporal(TemporalType.DATE)
    private Date fechaDesafiliacion;
    @Column(name = "hora_desafiliacion")
    @Temporal(TemporalType.TIME)
    private Date horaDesafiliacion;
    @Basic(optional = false)
    @Column(name = "dni_usuario_afiliacion")
    private String dniUsuarioAfiliacion;
    @Column(name = "dni_usuario_desafiliacion")
    private String dniUsuarioDesafiliacion;
    @Column(name = "motivo_desafiliacion")
    private String motivoDesafiliacion;
    @JoinColumn(name = "num_inscripcion", referencedColumnName = "num_inscripcion")
    @ManyToOne(optional = false)
    private TbSuministro tbSuministro;

    public TbSuministrosReciboDigital() {
    }

    public TbSuministrosReciboDigital(Long idSuministrosReciboDigital) {
        this.idSuministrosReciboDigital = idSuministrosReciboDigital;
    }

    public TbSuministrosReciboDigital(Long idSuministrosReciboDigital, boolean esPersonaJuridica, String idTipoSolicitante, String idTipoDocumentoT, String numeroDocumento, String idEstadoAfiliacion, Date fechaRegistro, Date horaRegistro, String tokenParaAfiliacion) {
        this.idSuministrosReciboDigital = idSuministrosReciboDigital;
        this.esPersonaJuridica = esPersonaJuridica;
        this.idTipoSolicitante = idTipoSolicitante;
        this.idTipoDocumentoT = idTipoDocumentoT;
        this.numeroDocumento = numeroDocumento;
        this.idEstadoAfiliacion = idEstadoAfiliacion;
        this.fechaRegistro = fechaRegistro;
        this.horaRegistro = horaRegistro;
        this.tokenParaAfiliacion = tokenParaAfiliacion;
    }

    public Long getIdSuministrosReciboDigital() {
        return idSuministrosReciboDigital;
    }

    public void setIdSuministrosReciboDigital(Long idSuministrosReciboDigital) {
        this.idSuministrosReciboDigital = idSuministrosReciboDigital;
    }

    public boolean getEsPersonaJuridica() {
        return esPersonaJuridica;
    }

    public void setEsPersonaJuridica(boolean esPersonaJuridica) {
        this.esPersonaJuridica = esPersonaJuridica;
    }

    public String getIdTipoSolicitante() {
        return idTipoSolicitante;
    }

    public void setIdTipoSolicitante(String idTipoSolicitante) {
        this.idTipoSolicitante = idTipoSolicitante;
    }

    public String getDescripcionOtroTipoSolicitante() {
        return descripcionOtroTipoSolicitante;
    }

    public void setDescripcionOtroTipoSolicitante(String descripcionOtroTipoSolicitante) {
        this.descripcionOtroTipoSolicitante = descripcionOtroTipoSolicitante;
    }

    public String getIdTipoDocumentoT() {
        return idTipoDocumentoT;
    }

    public void setIdTipoDocumentoT(String idTipoDocumentoT) {
        this.idTipoDocumentoT = idTipoDocumentoT;
    }

    public String getNumeroDocumento() {
        return numeroDocumento;
    }

    public void setNumeroDocumento(String numeroDocumento) {
        this.numeroDocumento = numeroDocumento;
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

    public String getNombres() {
        return nombres;
    }

    public void setNombres(String nombres) {
        this.nombres = nombres;
    }

    public String getTelefonoFijo() {
        return telefonoFijo;
    }

    public void setTelefonoFijo(String telefonoFijo) {
        this.telefonoFijo = telefonoFijo;
    }

    public String getTelefonoCelular() {
        return telefonoCelular;
    }

    public void setTelefonoCelular(String telefonoCelular) {
        this.telefonoCelular = telefonoCelular;
    }

    public String getCorreoElectronico() {
        return correoElectronico;
    }

    public void setCorreoElectronico(String correoElectronico) {
        this.correoElectronico = correoElectronico;
    }

    public String getIdEstadoAfiliacion() {
        return idEstadoAfiliacion;
    }

    public void setIdEstadoAfiliacion(String idEstadoAfiliacion) {
        this.idEstadoAfiliacion = idEstadoAfiliacion;
    }

    public Date getFechaRegistro() {
        return fechaRegistro;
    }

    public void setFechaRegistro(Date fechaRegistro) {
        this.fechaRegistro = fechaRegistro;
    }

    public Date getHoraRegistro() {
        return horaRegistro;
    }

    public void setHoraRegistro(Date horaRegistro) {
        this.horaRegistro = horaRegistro;
    }

    public String getTokenParaAfiliacion() {
        return tokenParaAfiliacion;
    }

    public void setTokenParaAfiliacion(String tokenParaAfiliacion) {
        this.tokenParaAfiliacion = tokenParaAfiliacion;
    }

    public Date getFechaAfiliacion() {
        return fechaAfiliacion;
    }

    public void setFechaAfiliacion(Date fechaAfiliacion) {
        this.fechaAfiliacion = fechaAfiliacion;
    }

    public Date getHoraAfiliacion() {
        return horaAfiliacion;
    }

    public void setHoraAfiliacion(Date horaAfiliacion) {
        this.horaAfiliacion = horaAfiliacion;
    }

    public String getTokenParaDesafiliacion() {
        return tokenParaDesafiliacion;
    }

    public void setTokenParaDesafiliacion(String tokenParaDesafiliacion) {
        this.tokenParaDesafiliacion = tokenParaDesafiliacion;
    }

    public Date getFechaDesafiliacion() {
        return fechaDesafiliacion;
    }

    public void setFechaDesafiliacion(Date fechaDesafiliacion) {
        this.fechaDesafiliacion = fechaDesafiliacion;
    }

    public Date getHoraDesafiliacion() {
        return horaDesafiliacion;
    }

    public void setHoraDesafiliacion(Date horaDesafiliacion) {
        this.horaDesafiliacion = horaDesafiliacion;
    }
    
    public String getDniUsuarioAfiliacion() {
        return dniUsuarioAfiliacion;
    }

    public void setDniUsuarioAfiliacion(String dniUsuarioAfiliacion) {
        this.dniUsuarioAfiliacion = dniUsuarioAfiliacion;
    }

    public String getDniUsuarioDesafiliacion() {
        return dniUsuarioDesafiliacion;
    }

    public void setDniUsuarioDesafiliacion(String dniUsuarioDesafiliacion) {
        this.dniUsuarioDesafiliacion = dniUsuarioDesafiliacion;
    }

    public String getMotivoDesafiliacion() {
        return motivoDesafiliacion;
    }

    public void setMotivoDesafiliacion(String motivoDesafiliacion) {
        this.motivoDesafiliacion = motivoDesafiliacion;
    }
    
    public TbSuministro getTbSuministro() {
        return tbSuministro;
    }

    public void setTbSuministro(TbSuministro tbSuministro) {
        this.tbSuministro = tbSuministro;
    }

    @Override
    public int hashCode() {
        int hash = 0;
        hash += (idSuministrosReciboDigital != null ? idSuministrosReciboDigital.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof TbSuministrosReciboDigital)) {
            return false;
        }
        TbSuministrosReciboDigital other = (TbSuministrosReciboDigital) object;
        if ((this.idSuministrosReciboDigital == null && other.idSuministrosReciboDigital != null) || (this.idSuministrosReciboDigital != null && !this.idSuministrosReciboDigital.equals(other.idSuministrosReciboDigital))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "entidades.TbSuministrosReciboDigital[ idSuministrosReciboDigital=" + idSuministrosReciboDigital + " ]";
    }
    
}
