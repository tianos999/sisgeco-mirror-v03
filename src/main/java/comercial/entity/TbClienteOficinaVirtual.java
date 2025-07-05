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
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.NamedQueries;
import jakarta.persistence.NamedQuery;
import jakarta.persistence.OneToOne;
import jakarta.persistence.Table;
import jakarta.persistence.Temporal;
import jakarta.persistence.TemporalType;
import javax.xml.bind.annotation.XmlRootElement;

/**
 *
 * @author denyl
 */
@Entity
@Table(name = "tb_cliente_oficina_virtual")
@XmlRootElement
@NamedQueries({
    @NamedQuery(name = "TbClienteOficinaVirtual.findAll", query = "SELECT t FROM TbClienteOficinaVirtual t"),
    @NamedQuery(name = "TbClienteOficinaVirtual.findByIdCorrClienteOficinaVirtual", query = "SELECT t FROM TbClienteOficinaVirtual t WHERE t.idCorrClienteOficinaVirtual = :idCorrClienteOficinaVirtual"),
    @NamedQuery(name = "TbClienteOficinaVirtual.findByIdTipoDocumentoT", query = "SELECT t FROM TbClienteOficinaVirtual t WHERE t.idTipoDocumentoT = :idTipoDocumentoT"),
    @NamedQuery(name = "TbClienteOficinaVirtual.findByIdCliente", query = "SELECT t FROM TbClienteOficinaVirtual t WHERE t.idCliente = :idCliente"),
    @NamedQuery(name = "TbClienteOficinaVirtual.findByDigitoVerificadorDni", query = "SELECT t FROM TbClienteOficinaVirtual t WHERE t.digitoVerificadorDni = :digitoVerificadorDni"),
    @NamedQuery(name = "TbClienteOficinaVirtual.findByContrasena", query = "SELECT t FROM TbClienteOficinaVirtual t WHERE t.contrasena = :contrasena"),
    @NamedQuery(name = "TbClienteOficinaVirtual.findByIdTipoClienteRegistradoOficinaVirtualT", query = "SELECT t FROM TbClienteOficinaVirtual t WHERE t.idTipoClienteRegistradoOficinaVirtualT = :idTipoClienteRegistradoOficinaVirtualT"),
    @NamedQuery(name = "TbClienteOficinaVirtual.findByNombreCliente", query = "SELECT t FROM TbClienteOficinaVirtual t WHERE t.nombreCliente = :nombreCliente"),
    @NamedQuery(name = "TbClienteOficinaVirtual.findByApellidoPaterno", query = "SELECT t FROM TbClienteOficinaVirtual t WHERE t.apellidoPaterno = :apellidoPaterno"),
    @NamedQuery(name = "TbClienteOficinaVirtual.findByApellidoMaterno", query = "SELECT t FROM TbClienteOficinaVirtual t WHERE t.apellidoMaterno = :apellidoMaterno"),
    @NamedQuery(name = "TbClienteOficinaVirtual.findByEmailCliente", query = "SELECT t FROM TbClienteOficinaVirtual t WHERE t.emailCliente = :emailCliente"),
    @NamedQuery(name = "TbClienteOficinaVirtual.findByCelularCliente", query = "SELECT t FROM TbClienteOficinaVirtual t WHERE t.celularCliente = :celularCliente"),
    @NamedQuery(name = "TbClienteOficinaVirtual.findByWhatsappCliente", query = "SELECT t FROM TbClienteOficinaVirtual t WHERE t.whatsappCliente = :whatsappCliente"),
    @NamedQuery(name = "TbClienteOficinaVirtual.findByObservacion", query = "SELECT t FROM TbClienteOficinaVirtual t WHERE t.observacion = :observacion"),
    @NamedQuery(name = "TbClienteOficinaVirtual.findByIdUsuarioRegistro", query = "SELECT t FROM TbClienteOficinaVirtual t WHERE t.idUsuarioRegistro = :idUsuarioRegistro"),
    @NamedQuery(name = "TbClienteOficinaVirtual.findByFechaActualizacion", query = "SELECT t FROM TbClienteOficinaVirtual t WHERE t.fechaActualizacion = :fechaActualizacion"),
    @NamedQuery(name = "TbClienteOficinaVirtual.findByIdUsuarioActualizacion", query = "SELECT t FROM TbClienteOficinaVirtual t WHERE t.idUsuarioActualizacion = :idUsuarioActualizacion"),
    @NamedQuery(name = "TbClienteOficinaVirtual.findByIdTipoDocumentoIdClienteConfirmado", query = "SELECT t FROM TbClienteOficinaVirtual t WHERE t.idTipoDocumentoT = :idTipoDocumentoT and t.idCliente = :idCliente and t.flagConfirmado = true"),
    @NamedQuery(name = "TbClienteOficinaVirtual.findByNumInscripcionClienteConfirmado", query = "SELECT t FROM TbClienteOficinaVirtual t WHERE t.tbSuministro.numInscripcion = :numInscripcion and t.flagConfirmado = :flagConfirmado"),
    @NamedQuery(name = "TbClienteOficinaVirtual.findByTokenConfirmacion", query = "SELECT t FROM TbClienteOficinaVirtual t WHERE t.tokenConfirmacion = :tokenConfirmacion"),
    @NamedQuery(name = "TbClienteOficinaVirtual.findByRegistroClienteOficinaVirtualConfirmado", query = "SELECT t FROM TbClienteOficinaVirtual t WHERE t.tbSuministro.numInscripcion = :numInscripcion and t.flagConfirmado = :flagConfirmado and t.tokenConfirmacion = :tokenConfirmacion"),
    @NamedQuery(name = "TbClienteOficinaVirtual.findByNumDocumentoClienteConfirmado", query = "SELECT t FROM TbClienteOficinaVirtual t WHERE t.idTipoDocumentoT = :idTipoDocumentoT and  t.idCliente = :idCliente and t.flagConfirmado = :flagConfirmado"),
    @NamedQuery(name = "TbClienteOficinaVirtual.findByNumInscripcionConfirmado", query = "SELECT t FROM TbClienteOficinaVirtual t WHERE t.tbSuministro.numInscripcion = :numInscripcion and t.flagConfirmado = :flagConfirmado"),
    @NamedQuery(name = "TbClienteOficinaVirtual.findByNumDocumentoClienteNumInscripcionConfirmado", query = "SELECT t FROM TbClienteOficinaVirtual t WHERE t.idTipoDocumentoT = :idTipoDocumentoT and  t.idCliente = :idCliente and t.tbSuministro.numInscripcion = :numInscripcion and t.flagConfirmado = :flagConfirmado")
})
public class TbClienteOficinaVirtual implements Serializable {

    private static final long serialVersionUID = 1L;
    @Id
//    @GeneratedValue(strategy= GenerationType.SEQUENCE, generator="myGeneradorTbClienteOficinaVirtualo")
//    @SequenceGenerator(name="myGeneradorTbClienteOficinaVirtualo", sequenceName="tb_cliente_oficina_virtual_seq", allocationSize=1)
    @Basic(optional = false)
    @Column(name = "id_corr_cliente_oficina_virtual")
    private Long idCorrClienteOficinaVirtual;
    @Basic(optional = false)
    @Column(name = "id_tipo_documento_t")
    private String idTipoDocumentoT;
    @Basic(optional = false)
    @Column(name = "id_cliente")
    private String idCliente;
    @Column(name = "digito_verificador_dni")
    private String digitoVerificadorDni;
    @Column(name = "id_tipo_cliente_registrado_oficina_virtual_t")
    private String idTipoClienteRegistradoOficinaVirtualT;
    @Column(name = "contrasena")
    private String contrasena;    
    @Column(name = "nombre_cliente")
    private String nombreCliente;
    @Column(name = "apellido_paterno")
    private String apellidoPaterno;
    @Column(name = "apellido_materno")
    private String apellidoMaterno;
    @Column(name = "email_cliente")
    private String emailCliente;
    @Column(name = "telefono_cliente")
    private String telefonoCliente;
    @Column(name = "celular_cliente")
    private String celularCliente;
    @Column(name = "whatsapp_cliente")
    private String whatsappCliente;
    @Column(name = "observacion")
    private String observacion;    
    @Column(name = "url_imagen_documento_identidad")
    private String urlImagenDocumentoIdentidad;    
    @Column(name = "url_imagen_documento_identidad_anverso")
    private String urlImagenDocumentoIdentidadAnverso;    
    @Column(name = "url_imagen_documento_identidad_reverso")
    private String urlImagenDocumentoIdentidadReverso;    
    @Column(name = "token_confirmacion")
    private String tokenConfirmacion;
    @Column(name = "fecha_solicitud_registro")
    @Temporal(TemporalType.TIMESTAMP)
    private Date fechaSolicitudRegistro;   
    @Column(name = "fecha_anulacion_registro")
    @Temporal(TemporalType.TIMESTAMP)    
    private Date fechaAnulacionRegistro;
    @Column(name = "fecha_confirmacion_registro")
    @Temporal(TemporalType.TIMESTAMP)    
    private Date fechaConfirmacionRegistro;    
    @Column(name = "fecha_actualizacion")
    @Temporal(TemporalType.TIMESTAMP)
    private Date fechaActualizacion;
    @Column(name = "id_usuario_registro")
    private String idUsuarioRegistro;     
    @Column(name = "id_usuario_anulacion")
    private String idUsuarioAnulacion;     
    @Column(name = "id_usuario_actualizacion")
    private String idUsuarioActualizacion;
    @Column(name = "flag_confirmado")
    private Boolean flagConfirmado;    
    @Column(name = "flag_habilitado")
    private Boolean flagHabilitado;            
    @Column(name = "id_tipo_plataforma_t")
    private Integer idTipoPlataformaT;            
    @JoinColumn(name = "num_inscripcion", referencedColumnName = "num_inscripcion")
    @OneToOne
    private TbSuministro tbSuministro;

    public TbClienteOficinaVirtual() {
    }

    public long getIdCorrClienteOficinaVirtual() {
        return idCorrClienteOficinaVirtual;
    }

    public void setIdCorrClienteOficinaVirtual(long idCorrClienteOficinaVirtual) {
        this.idCorrClienteOficinaVirtual = idCorrClienteOficinaVirtual;
    }

    public String getIdTipoDocumentoT() {
        return idTipoDocumentoT;
    }

    public void setIdTipoDocumentoT(String idTipoDocumentoT) {
        this.idTipoDocumentoT = idTipoDocumentoT;
    }

    public String getIdCliente() {
        return idCliente;
    }

    public void setIdCliente(String idCliente) {
        this.idCliente = idCliente;
    }
    
    public String getDigitoVerificadorDni() {
        return digitoVerificadorDni;
    }

    public void setDigitoVerificadorDni(String digitoVerificadorDni) {
        this.digitoVerificadorDni = digitoVerificadorDni;
    }

    public String getContrasena() {
        return contrasena;
    }

    public void setContrasena(String contrasena) {
        this.contrasena = contrasena;
    }

    public String getIdTipoClienteRegistradoOficinaVirtualT() {
        return idTipoClienteRegistradoOficinaVirtualT;
    }

    public void setIdTipoClienteRegistradoOficinaVirtualT(String idTipoClienteRegistradoOficinaVirtualT) {
        this.idTipoClienteRegistradoOficinaVirtualT = idTipoClienteRegistradoOficinaVirtualT;
    }

    public String getNombreCliente() {
        return nombreCliente;
    }

    public void setNombreCliente(String nombreCliente) {
        this.nombreCliente = nombreCliente;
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

    public String getEmailCliente() {
        return emailCliente;
    }

    public void setEmailCliente(String emailCliente) {
        this.emailCliente = emailCliente;
    }

    public String getTelefonoCliente() {
        return telefonoCliente;
    }

    public void setTelefonoCliente(String telefonoCliente) {
        this.telefonoCliente = telefonoCliente;
    }
    
    public String getCelularCliente() {
        return celularCliente;
    }

    public void setCelularCliente(String celularCliente) {
        this.celularCliente = celularCliente;
    }

    public String getWhatsappCliente() {
        return whatsappCliente;
    }

    public void setWhatsappCliente(String whatsappCliente) {
        this.whatsappCliente = whatsappCliente;
    }

    public String getObservacion() {
        return observacion;
    }

    public void setObservacion(String observacion) {
        this.observacion = observacion;
    }
    
    public String getUrlImagenDocumentoIdentidad() {
        return urlImagenDocumentoIdentidad;
    }

    public void setUrlImagenDocumentoIdentidad(String urlImagenDocumentoIdentidad) {
        this.urlImagenDocumentoIdentidad = urlImagenDocumentoIdentidad;
    }
    
    public String getUrlImagenDocumentoIdentidadAnverso() {
        return urlImagenDocumentoIdentidadAnverso;
    }

    public void setUrlImagenDocumentoIdentidadAnverso(String urlImagenDocumentoIdentidadAnverso) {
        this.urlImagenDocumentoIdentidadAnverso = urlImagenDocumentoIdentidadAnverso;
    }

    public String getUrlImagenDocumentoIdentidadReverso() {
        return urlImagenDocumentoIdentidadReverso;
    }

    public void setUrlImagenDocumentoIdentidadReverso(String urlImagenDocumentoIdentidadReverso) {
        this.urlImagenDocumentoIdentidadReverso = urlImagenDocumentoIdentidadReverso;
    }

    public String getTokenConfirmacion() {
        return tokenConfirmacion;
    }

    public void setTokenConfirmacion(String tokenConfirmacion) {
        this.tokenConfirmacion = tokenConfirmacion;
    }
    
    public Boolean getFlagHabilitado() {
        return flagHabilitado;
    }

    public void setFlagHabilitado(Boolean flagHabilitado) {
        this.flagHabilitado = flagHabilitado;
    }    

    public String getIdUsuarioRegistro() {
        return idUsuarioRegistro;
    }

    public void setIdUsuarioRegistro(String idUsuarioRegistro) {
        this.idUsuarioRegistro = idUsuarioRegistro;
    }

    public String getIdUsuarioAnulacion() {
        return idUsuarioAnulacion;
    }

    public void setIdUsuarioAnulacion(String idUsuarioAnulacion) {
        this.idUsuarioAnulacion = idUsuarioAnulacion;
    }
    
    public Date getFechaActualizacion() {
        return fechaActualizacion;
    }

    public void setFechaActualizacion(Date fechaActualizacion) {
        this.fechaActualizacion = fechaActualizacion;
    }

    public String getIdUsuarioActualizacion() {
        return idUsuarioActualizacion;
    }

    public void setIdUsuarioActualizacion(String idUsuarioActualizacion) {
        this.idUsuarioActualizacion = idUsuarioActualizacion;
    }

    public TbSuministro getTbSuministro() {
        return tbSuministro;
    }

    public void setTbSuministron(TbSuministro tbSuministro) {
        this.tbSuministro = tbSuministro;
    }

    public Date getFechaConfirmacionRegistro() {
        return fechaConfirmacionRegistro;
    }

    public void setFechaConfirmacionRegistro(Date fechaConfirmacionRegistro) {
        this.fechaConfirmacionRegistro = fechaConfirmacionRegistro;
    }

    public Date getFechaSolicitudRegistro() {
        return fechaSolicitudRegistro;
    }

    public void setFechaSolicitudRegistro(Date fechaSolicitudRegistro) {
        this.fechaSolicitudRegistro = fechaSolicitudRegistro;
    }

    public Date getFechaAnulacionRegistro() {
        return fechaAnulacionRegistro;
    }

    public void setFechaAnulacionRegistro(Date fechaAnulacionRegistro) {
        this.fechaAnulacionRegistro = fechaAnulacionRegistro;
    }
    
    public Boolean getFlagConfirmado() {
        return flagConfirmado;
    }

    public void setFlagConfirmado(Boolean flagConfirmado) {
        this.flagConfirmado = flagConfirmado;
    }

    public Integer getIdTipoPlataformaT() {
        return idTipoPlataformaT;
    }

    public void setIdTipoPlataformaT(Integer idTipoPlataformaT) {
        this.idTipoPlataformaT = idTipoPlataformaT;
    }
    
    @Override
    public int hashCode() {
        int hash = 0;
        hash += (idCorrClienteOficinaVirtual != null ? idCorrClienteOficinaVirtual.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof TbClienteOficinaVirtual)) {
            return false;
        }
        TbClienteOficinaVirtual other = (TbClienteOficinaVirtual) object;
        if ((this.idCorrClienteOficinaVirtual == null && other.idCorrClienteOficinaVirtual != null) || (this.idCorrClienteOficinaVirtual != null && !this.idCorrClienteOficinaVirtual.equals(other.idCorrClienteOficinaVirtual))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "TbClienteOficinaVirtual{" + "idCorrClienteOficinaVirtual=" + idCorrClienteOficinaVirtual + ", idTipoDocumentoT=" + idTipoDocumentoT + ", idCliente=" + idCliente + ", digitoVerificadorDni=" + digitoVerificadorDni + ", idTipoClienteRegistradoOficinaVirtualT=" + idTipoClienteRegistradoOficinaVirtualT + ", contrasena=" + contrasena + ", nombreCliente=" + nombreCliente + ", apellidoPaterno=" + apellidoPaterno + ", apellidoMaterno=" + apellidoMaterno + ", emailCliente=" + emailCliente + ", celularCliente=" + celularCliente + ", whatsappCliente=" + whatsappCliente + ", observacion=" + observacion + ", urlImagenDocumentoIdentidadAnverso=" + urlImagenDocumentoIdentidadAnverso + ", urlImagenDocumentoIdentidadReverso=" + urlImagenDocumentoIdentidadReverso + ", tokenConfirmacion=" + tokenConfirmacion + ", fechaSolicitudRegistro=" + fechaSolicitudRegistro + ", fechaAnulacionRegistro=" + fechaAnulacionRegistro + ", fechaConfirmacionRegistro=" + fechaConfirmacionRegistro + ", fechaActualizacion=" + fechaActualizacion + ", idUsuarioRegistro=" + idUsuarioRegistro + ", idUsuarioAnulacion=" + idUsuarioAnulacion + ", idUsuarioActualizacion=" + idUsuarioActualizacion + ", flagConfirmado=" + flagConfirmado + ", flagHabilitado=" + flagHabilitado + ", idTipoPlataformaT=" + idTipoPlataformaT + ", tbSuministro=" + tbSuministro + '}';
    }        
    
}
