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
import jakarta.validation.constraints.Size;
import javax.xml.bind.annotation.XmlRootElement;

/**
 *
 * @author Luis Gabriel
 */
@Entity
@Table(name = "tb_convenio_suspendido")
@XmlRootElement
@NamedQueries({
    @NamedQuery(name = "TbConvenioSuspendido.findAll", query = "SELECT t FROM TbConvenioSuspendido t"),
    @NamedQuery(name = "TbConvenioSuspendido.findByIdCorrConvenioSuspendido", query = "SELECT t FROM TbConvenioSuspendido t WHERE t.idCorrConvenioSuspendido = :idCorrConvenioSuspendido"),
    @NamedQuery(name = "TbConvenioSuspendido.findByIdTipoSolicitanteT", query = "SELECT t FROM TbConvenioSuspendido t WHERE t.idTipoSolicitanteT = :idTipoSolicitanteT"),
    @NamedQuery(name = "TbConvenioSuspendido.findByIdTipoDocumentoT", query = "SELECT t FROM TbConvenioSuspendido t WHERE t.idTipoDocumentoT = :idTipoDocumentoT"),
    @NamedQuery(name = "TbConvenioSuspendido.findByIdSolicitante", query = "SELECT t FROM TbConvenioSuspendido t WHERE t.idSolicitante = :idSolicitante"),
    @NamedQuery(name = "TbConvenioSuspendido.findByApellidoPaternoSolicitante", query = "SELECT t FROM TbConvenioSuspendido t WHERE t.apellidoPaternoSolicitante = :apellidoPaternoSolicitante"),
    @NamedQuery(name = "TbConvenioSuspendido.findByApellidoMaternoSolicitante", query = "SELECT t FROM TbConvenioSuspendido t WHERE t.apellidoMaternoSolicitante = :apellidoMaternoSolicitante"),
    @NamedQuery(name = "TbConvenioSuspendido.findByNombreSolicitante", query = "SELECT t FROM TbConvenioSuspendido t WHERE t.nombreSolicitante = :nombreSolicitante"),
    @NamedQuery(name = "TbConvenioSuspendido.findByEmailSolicitante", query = "SELECT t FROM TbConvenioSuspendido t WHERE t.emailSolicitante = :emailSolicitante"),
    @NamedQuery(name = "TbConvenioSuspendido.findByTelefonoSolicitante", query = "SELECT t FROM TbConvenioSuspendido t WHERE t.telefonoSolicitante = :telefonoSolicitante"),
    @NamedQuery(name = "TbConvenioSuspendido.findByNumeroMeses", query = "SELECT t FROM TbConvenioSuspendido t WHERE t.numeroMeses = :numeroMeses"),
    @NamedQuery(name = "TbConvenioSuspendido.findByFechaSuspension", query = "SELECT t FROM TbConvenioSuspendido t WHERE t.fechaSuspension = :fechaSuspension"),
    @NamedQuery(name = "TbConvenioSuspendido.findByMesFinSuspension", query = "SELECT t FROM TbConvenioSuspendido t WHERE t.mesFinSuspension = :mesFinSuspension"),
    @NamedQuery(name = "TbConvenioSuspendido.findByAnioFinSuspension", query = "SELECT t FROM TbConvenioSuspendido t WHERE t.anioFinSuspension = :anioFinSuspension"),
    @NamedQuery(name = "TbConvenioSuspendido.findByIdUsuarioSuspension", query = "SELECT t FROM TbConvenioSuspendido t WHERE t.idUsuarioSuspension = :idUsuarioSuspension"),
    @NamedQuery(name = "TbConvenioSuspendido.findByNombreUsuarioSuspension", query = "SELECT t FROM TbConvenioSuspendido t WHERE t.nombreUsuarioSuspension = :nombreUsuarioSuspension"),
    @NamedQuery(name = "TbConvenioSuspendido.findByObservacion", query = "SELECT t FROM TbConvenioSuspendido t WHERE t.observacion = :observacion")})
public class TbConvenioSuspendido implements Serializable {
    private static final long serialVersionUID = 1L;
    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "myGeneradorTbConvenioSuspendido")
    @SequenceGenerator(name = "myGeneradorTbConvenioSuspendido", sequenceName = "se_convenio_suspendido", allocationSize = 1)
    @Basic(optional = false)
    @Column(name = "id_corr_convenio_suspendido")
    private Long idCorrConvenioSuspendido;
    @Column(name = "id_tipo_solicitante_t")
    private String idTipoSolicitanteT;
    @Column(name = "id_tipo_documento_t")
    private String idTipoDocumentoT;
    @Column(name = "id_solicitante")
    private String idSolicitante;
    @Column(name = "apellido_paterno_solicitante")
    private String apellidoPaternoSolicitante;
    @Column(name = "apellido_materno_solicitante")
    private String apellidoMaternoSolicitante;
    @Column(name = "nombre_solicitante")
    private String nombreSolicitante;
    @Column(name = "email_solicitante")
    private String emailSolicitante;
    @Column(name = "telefono_solicitante")
    private String telefonoSolicitante;
    @Column(name = "numero_meses")
    private Integer numeroMeses;
    @Column(name = "fecha_suspension")
    @Temporal(TemporalType.TIMESTAMP)
    private Date fechaSuspension;
    @Column(name = "mes_fin_suspension")
    private Integer mesFinSuspension;
    @Column(name = "anio_fin_suspension")
    private Integer anioFinSuspension;
    @Column(name = "id_tipo_filiacion_t")
    private String idTipoFiliacionT;
    @Column(name = "filiacion_otro")
    private String filiacionOtro;
    @Column(name = "motivo")
    private String motivo;
    @Column(name = "id_usuario_suspension")
    private String idUsuarioSuspension;
    @Column(name = "nombre_usuario_suspension")
    private String nombreUsuarioSuspension;
    @Column(name = "observacion")
    private String observacion;
    @JoinColumn(name = "id_corr_convenios", referencedColumnName = "id_corr_convenios")
    @ManyToOne(optional = false)
    private TbConvenio tbConvenio;

    public TbConvenioSuspendido() {
    }

    public TbConvenioSuspendido(Long idCorrConvenioSuspendido) {
        this.idCorrConvenioSuspendido = idCorrConvenioSuspendido;
    }

    public Long getIdCorrConvenioSuspendido() {
        return idCorrConvenioSuspendido;
    }

    public void setIdCorrConvenioSuspendido(Long idCorrConvenioSuspendido) {
        this.idCorrConvenioSuspendido = idCorrConvenioSuspendido;
    }

    public String getIdTipoSolicitanteT() {
        return idTipoSolicitanteT;
    }

    public void setIdTipoSolicitanteT(String idTipoSolicitanteT) {
        this.idTipoSolicitanteT = idTipoSolicitanteT;
    }

    public String getIdTipoDocumentoT() {
        return idTipoDocumentoT;
    }

    public void setIdTipoDocumentoT(String idTipoDocumentoT) {
        this.idTipoDocumentoT = idTipoDocumentoT;
    }

    public String getIdSolicitante() {
        return idSolicitante;
    }

    public void setIdSolicitante(String idSolicitante) {
        this.idSolicitante = idSolicitante;
    }

    public String getApellidoPaternoSolicitante() {
        return apellidoPaternoSolicitante;
    }

    public void setApellidoPaternoSolicitante(String apellidoPaternoSolicitante) {
        this.apellidoPaternoSolicitante = apellidoPaternoSolicitante;
    }

    public String getApellidoMaternoSolicitante() {
        return apellidoMaternoSolicitante;
    }

    public void setApellidoMaternoSolicitante(String apellidoMaternoSolicitante) {
        this.apellidoMaternoSolicitante = apellidoMaternoSolicitante;
    }

    public String getNombreSolicitante() {
        return nombreSolicitante;
    }

    public void setNombreSolicitante(String nombreSolicitante) {
        this.nombreSolicitante = nombreSolicitante;
    }

    public String getEmailSolicitante() {
        return emailSolicitante;
    }

    public void setEmailSolicitante(String emailSolicitante) {
        this.emailSolicitante = emailSolicitante;
    }

    public String getTelefonoSolicitante() {
        return telefonoSolicitante;
    }

    public void setTelefonoSolicitante(String telefonoSolicitante) {
        this.telefonoSolicitante = telefonoSolicitante;
    }

    public Integer getNumeroMeses() {
        return numeroMeses;
    }

    public void setNumeroMeses(Integer numeroMeses) {
        this.numeroMeses = numeroMeses;
    }

    public Date getFechaSuspension() {
        return fechaSuspension;
    }

    public void setFechaSuspension(Date fechaSuspension) {
        this.fechaSuspension = fechaSuspension;
    }

    public Integer getMesFinSuspension() {
        return mesFinSuspension;
    }

    public void setMesFinSuspension(Integer mesFinSuspension) {
        this.mesFinSuspension = mesFinSuspension;
    }

    public Integer getAnioFinSuspension() {
        return anioFinSuspension;
    }

    public void setAnioFinSuspension(Integer anioFinSuspension) {
        this.anioFinSuspension = anioFinSuspension;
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

    public String getMotivo() {
        return motivo;
    }

    public void setMotivo(String motivo) {
        this.motivo = motivo;
    }

    public String getIdUsuarioSuspension() {
        return idUsuarioSuspension;
    }

    public void setIdUsuarioSuspension(String idUsuarioSuspension) {
        this.idUsuarioSuspension = idUsuarioSuspension;
    }

    public String getNombreUsuarioSuspension() {
        return nombreUsuarioSuspension;
    }

    public void setNombreUsuarioSuspension(String nombreUsuarioSuspension) {
        this.nombreUsuarioSuspension = nombreUsuarioSuspension;
    }

    public String getObservacion() {
        return observacion;
    }

    public void setObservacion(String observacion) {
        this.observacion = observacion;
    }

    public TbConvenio getTbConvenio() {
        return tbConvenio;
    }

    public void setTbConvenio(TbConvenio tbConvenio) {
        this.tbConvenio = tbConvenio;
    }

    @Override
    public int hashCode() {
        int hash = 0;
        hash += (idCorrConvenioSuspendido != null ? idCorrConvenioSuspendido.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof TbConvenioSuspendido)) {
            return false;
        }
        TbConvenioSuspendido other = (TbConvenioSuspendido) object;
        if ((this.idCorrConvenioSuspendido == null && other.idCorrConvenioSuspendido != null) || (this.idCorrConvenioSuspendido != null && !this.idCorrConvenioSuspendido.equals(other.idCorrConvenioSuspendido))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "comercial.entity.TbConvenioSuspendido[ idCorrConvenioSuspendido=" + idCorrConvenioSuspendido + " ]";
    }
    
}
