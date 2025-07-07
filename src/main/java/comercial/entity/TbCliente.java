/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package comercial.entity;

import helper.Funciones;
import java.io.Serializable;
import java.util.Collection;
import java.util.Date;
import jakarta.persistence.Basic;
import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.EmbeddedId;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.JoinColumns;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.NamedQueries;
import jakarta.persistence.NamedQuery;
import jakarta.persistence.OneToMany;
import jakarta.persistence.SequenceGenerator;
import jakarta.persistence.Table;
import jakarta.persistence.Temporal;
import jakarta.persistence.TemporalType;
import javax.xml.bind.annotation.XmlRootElement;
import javax.xml.bind.annotation.XmlTransient;

/**
 *
 * @author jacosta
 */
@Entity
@Table(name = "tb_cliente")
@XmlRootElement
@NamedQueries({
    @NamedQuery(name = "TbCliente.findAll", query = "SELECT t FROM TbCliente t"),
    @NamedQuery(name = "TbCliente.findByIdTipoDocumentoT", query = "SELECT t FROM TbCliente t WHERE t.tbClientePK.idTipoDocumentoT = :idTipoDocumentoT"),
    @NamedQuery(name = "TbCliente.findByIdCliente", query = "SELECT t FROM TbCliente t WHERE t.tbClientePK.idCliente = :idCliente"),
    @NamedQuery(name = "TbCliente.findByApellidoPaterno", query = "SELECT t FROM TbCliente t WHERE t.apellidoPaterno = :apellidoPaterno"),
    @NamedQuery(name = "TbCliente.findByApellidoMaterno", query = "SELECT t FROM TbCliente t WHERE t.apellidoMaterno = :apellidoMaterno"),
    @NamedQuery(name = "TbCliente.findByNombreCliente", query = "SELECT t FROM TbCliente t WHERE t.nombreCliente = :nombreCliente"),
    @NamedQuery(name = "TbCliente.findByEmailCliente", query = "SELECT t FROM TbCliente t WHERE t.emailCliente = :emailCliente"),
    @NamedQuery(name = "TbCliente.findByTelefonoCliente", query = "SELECT t FROM TbCliente t WHERE t.telefonoCliente = :telefonoCliente"),
    @NamedQuery(name = "TbCliente.findByCelularCliente", query = "SELECT t FROM TbCliente t WHERE t.celularCliente = :celularCliente"),
    @NamedQuery(name = "TbCliente.findByFlagDescuentoPlanilla", query = "SELECT t FROM TbCliente t WHERE t.flagDescuentoPlanilla = :flagDescuentoPlanilla"),
    @NamedQuery(name = "TbCliente.findByRecibirEnCorreo", query = "SELECT t FROM TbCliente t WHERE t.recibirEnCorreo = :recibirEnCorreo"),
    @NamedQuery(name = "TbCliente.findByObservacion", query = "SELECT t FROM TbCliente t WHERE t.recibirEnCorreo = :recibirEnCorreo")
})
public class TbCliente implements Serializable {

    private static final long serialVersionUID = 1L;
    @EmbeddedId
    protected TbClientePK tbClientePK;
    @Column(name = "apellido_paterno")
    private String apellidoPaterno;
    @Column(name = "apellido_materno")
    private String apellidoMaterno;
    @Column(name = "nombre_cliente")
    private String nombreCliente;
    @Column(name = "email_cliente")
    private String emailCliente;
    @Column(name = "telefono_cliente")
    private String telefonoCliente;
    @Column(name = "celular_cliente")
    private String celularCliente;
    @Basic(optional = false)
    @Column(name = "flag_descuento_planilla")
    private boolean flagDescuentoPlanilla;
    @Basic(optional = false)
    @Column(name = "recibir_en_correo")
    private boolean recibirEnCorreo;
    @Column(name = "observacion")
    private String observacion;
    @OneToMany(cascade = CascadeType.ALL, mappedBy = "tbCliente")
    private Collection<TbSuministroTitular> tbSuministroTitularCollection;
    @JoinColumns({
        @JoinColumn(name = "id_cta", referencedColumnName = "id_cta"),
        @JoinColumn(name = "id_banco", referencedColumnName = "id_banco")})
    @ManyToOne(fetch = FetchType.LAZY)
    private TbCuentaBancaria tbCuentaBancaria;
    @JoinColumn(name = "id_direccion_cliente", referencedColumnName = "id_direccion_cliente")
    @ManyToOne(optional = false)
    private TbClienteDireccion tbClienteDireccion;
    @OneToMany(cascade = CascadeType.ALL, mappedBy = "tbCliente")
    private Collection<TbClienteRucEstablecimiento> tbClienteRucEstablecimientoCollection;
    @OneToMany(cascade = CascadeType.ALL, mappedBy = "tbCliente")
    private Collection<TbUnidadUsoCliente> tbUnidadUsoClienteCollection;
    @Column(name = "fecha_registro")
    @Temporal(TemporalType.TIMESTAMP)
    private Date fechaRegistro;
    @Column(name = "id_usuario_registro")
    private String idUsuarioRegistro;
    @Column(name = "nombre_usuario_registro")
    private String nombreUsuarioRegistro;
    @Column(name = "id_corr_cliente")
    @GeneratedValue(strategy= GenerationType.SEQUENCE, generator="myGeneradorTbClienteIdCorrCliente")
    @SequenceGenerator(name="myGeneradorTbClienteIdCorrCliente", sequenceName="tb_cliente_id_corr_cliente_seq", allocationSize=1)
    private Long idCorrCliente;
    @Column(name = "fecha_actualizacion")
    @Temporal(TemporalType.TIMESTAMP)
    private Date fechaActualizacion;
    @Column(name = "id_tipo_filiacion_t")
    private String idTipoFiliacionT;
    @Column(name = "filiacion_otro")
    private String filiacionOtro;    
    @Column(name = "digito_verificador_dni")
    private String digitoVerificadorDni;    
    @Column(name = "whatsapp_cliente")
    private String whatsappCliente;
    @Column(name = "id_tipo_cliente_empadronado_t")
    private String idTipoClienteEmpadronadoT;
    @Column(name = "id_orgien_registro_cliente_t")    
    private String idOrgienRegistroClienteT;    
    @Column(name = "flag_actualizado_por_ov")
    private Boolean flagActualizadoPorOv;

    
    public TbCliente() {
    }

    public TbCliente(TbClientePK tbClientePK) {
        this.tbClientePK = tbClientePK;
    }

    public TbCliente(TbClientePK tbClientePK, boolean flagDescuentoPlanilla, boolean recibirEnCorreo) {
        this.tbClientePK = tbClientePK;
        this.flagDescuentoPlanilla = flagDescuentoPlanilla;
        this.recibirEnCorreo = recibirEnCorreo;
    }

    public TbCliente(String idTipoDocumentoT, String idCliente) {
        this.tbClientePK = new TbClientePK(idTipoDocumentoT, idCliente);
    }

    public TbClientePK getTbClientePK() {
        return tbClientePK;
    }

    public void setTbClientePK(TbClientePK tbClientePK) {
        this.tbClientePK = tbClientePK;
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

    public String getNombreCliente() {
        return nombreCliente;
    }

    public void setNombreCliente(String nombreCliente) {
        this.nombreCliente = nombreCliente;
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

    public boolean getFlagDescuentoPlanilla() {
        return flagDescuentoPlanilla;
    }

    public void setFlagDescuentoPlanilla(boolean flagDescuentoPlanilla) {
        this.flagDescuentoPlanilla = flagDescuentoPlanilla;
    }

    public boolean getRecibirEnCorreo() {
        return recibirEnCorreo;
    }

    public void setRecibirEnCorreo(boolean recibirEnCorreo) {
        this.recibirEnCorreo = recibirEnCorreo;
    }

    public String getObservacion() {
        return observacion;
    }

    public void setObservacion(String observacion) {
        this.observacion = observacion;
    }
    
    @XmlTransient
    public Collection<TbSuministroTitular> getTbSuministroTitularCollection() {
        return tbSuministroTitularCollection;
    }

    public void setTbSuministroTitularCollection(Collection<TbSuministroTitular> tbSuministroTitularCollection) {
        this.tbSuministroTitularCollection = tbSuministroTitularCollection;
    }

    public TbCuentaBancaria getTbCuentaBancaria() {
        return tbCuentaBancaria;
    }

    public void setTbCuentaBancaria(TbCuentaBancaria tbCuentaBancaria) {
        this.tbCuentaBancaria = tbCuentaBancaria;
    }

    public TbClienteDireccion getTbClienteDireccion() {
        return tbClienteDireccion;
    }

    public void setTbClienteDireccion(TbClienteDireccion tbClienteDireccion) {
        this.tbClienteDireccion = tbClienteDireccion;
    }

    @XmlTransient
    public Collection<TbUnidadUsoCliente> getTbUnidadUsoClienteCollection() {
        return tbUnidadUsoClienteCollection;
    }

    public void setTbUnidadUsoClienteCollection(Collection<TbUnidadUsoCliente> tbUnidadUsoClienteCollection) {
        this.tbUnidadUsoClienteCollection = tbUnidadUsoClienteCollection;
    }
    
    @XmlTransient
    public Collection<TbClienteRucEstablecimiento> getTbClienteRucEstablecimientoCollection() {
        return tbClienteRucEstablecimientoCollection;
    }

    public void setTbClienteRucEstablecimientoCollection(Collection<TbClienteRucEstablecimiento> tbClienteRucEstablecimientoCollection) {
        this.tbClienteRucEstablecimientoCollection = tbClienteRucEstablecimientoCollection;
    }    

    @Override
    public int hashCode() {
        int hash = 0;
        hash += (tbClientePK != null ? tbClientePK.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof TbCliente)) {
            return false;
        }
        TbCliente other = (TbCliente) object;
        if ((this.tbClientePK == null && other.tbClientePK != null) || (this.tbClientePK != null && !this.tbClientePK.equals(other.tbClientePK))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "comercial.entity.TbCliente[ tbClientePK=" + tbClientePK + " ]";
    }

    public String getNombreCompleto() {
        return Funciones.getNombreCompleto(nombreCliente, apellidoPaterno, apellidoMaterno);
    }

    public Date getFechaRegistro() {
        return fechaRegistro;
    }

    public void setFechaRegistro(Date fechaRegistro) {
        this.fechaRegistro = fechaRegistro;
    }

    public String getIdUsuarioRegistro() {
        return idUsuarioRegistro;
    }

    public void setIdUsuarioRegistro(String idUsuarioRegistro) {
        this.idUsuarioRegistro = idUsuarioRegistro;
    }

    public String getNombreUsuarioRegistro() {
        return nombreUsuarioRegistro;
    }

    public void setNombreUsuarioRegistro(String nombreUsuarioRegistro) {
        this.nombreUsuarioRegistro = nombreUsuarioRegistro;
    }

    public Long getIdCorrCliente() {
        return idCorrCliente;
    }

    public void setIdCorrCliente(Long idCorrCliente) {
        this.idCorrCliente = idCorrCliente;
    }

    public Date getFechaActualizacion() {
        return fechaActualizacion;
    }

    public void setFechaActualizacion(Date fechaActualizacion) {
        this.fechaActualizacion = fechaActualizacion;
    }

    public String getIdTipoFiliacionT() {
        return idTipoFiliacionT;
    }

    public void setIdTipoFiliacionT(String idTipoFiliacionT) {
        this.idTipoFiliacionT = idTipoFiliacionT;
    }

    public String getFiliacionOtro() {
        return filiacionOtro;
    }

    public void setFiliacionOtro(String filiacionOtro) {
        this.filiacionOtro = filiacionOtro;
    }

    public String getDigitoVerificadorDni() {
        return digitoVerificadorDni;
    }

    public void setDigitoVerificadorDni(String digitoVerificadorDni) {
        this.digitoVerificadorDni = digitoVerificadorDni;
    }

    public String getWhatsappCliente() {
        return whatsappCliente;
    }

    public void setWhatsappCliente(String whatsappCliente) {
        this.whatsappCliente = whatsappCliente;
    }

    public String getIdTipoClienteEmpadronadoT() {
        return idTipoClienteEmpadronadoT;
    }

    public void setIdTipoClienteEmpadronadoT(String idTipoClienteEmpadronadoT) {
        this.idTipoClienteEmpadronadoT = idTipoClienteEmpadronadoT;
    }

    public String getIdOrgienRegistroClienteT() {
        return idOrgienRegistroClienteT;
    }

    public void setIdOrgienRegistroClienteT(String idOrgienRegistroClienteT) {
        this.idOrgienRegistroClienteT = idOrgienRegistroClienteT;
    }

    public Boolean getFlagActualizadoPorOv() {
        return flagActualizadoPorOv;
    }

    public void setFlagActualizadoPorOv(Boolean flagActualizadoPorOv) {
        this.flagActualizadoPorOv = flagActualizadoPorOv;
    }
    
    }
