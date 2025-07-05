/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package comercial.entity;

import java.io.Serializable;
import java.math.BigDecimal;
import java.util.Date;
import java.util.List;
import jakarta.persistence.Basic;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.NamedQueries;
import jakarta.persistence.NamedQuery;
import jakarta.persistence.OneToMany;
import jakarta.persistence.SequenceGenerator;
import jakarta.persistence.Table;
import jakarta.persistence.Temporal;
import jakarta.persistence.TemporalType;
import javax.xml.bind.annotation.XmlRootElement;
import javax.xml.bind.annotation.XmlTransient;
import org.codehaus.jackson.annotate.JsonIgnore;

/**
 *
 * @author Luis Gabriel
 */
@Entity
@Table(name = "tb_afiliado_pago_programado_visanet")
@XmlRootElement
@NamedQueries({
    @NamedQuery(name = "TbAfiliadoPagoProgramadoVisanet.findAll", query = "SELECT t FROM TbAfiliadoPagoProgramadoVisanet t"),
    @NamedQuery(name = "TbAfiliadoPagoProgramadoVisanet.findByIdCorrAfiliadoPagoProgramadoVisanet", query = "SELECT t FROM TbAfiliadoPagoProgramadoVisanet t WHERE t.idCorrAfiliadoPagoProgramadoVisanet = :idCorrAfiliadoPagoProgramadoVisanet"),
    @NamedQuery(name = "TbAfiliadoPagoProgramadoVisanet.findByIdEstadoAfiliacionT", query = "SELECT t FROM TbAfiliadoPagoProgramadoVisanet t WHERE t.idEstadoAfiliacionT = :idEstadoAfiliacionT"),
    @NamedQuery(name = "TbAfiliadoPagoProgramadoVisanet.findByToken", query = "SELECT t FROM TbAfiliadoPagoProgramadoVisanet t WHERE t.token = :token"),
    @NamedQuery(name = "TbAfiliadoPagoProgramadoVisanet.findByNumeroTarjeta", query = "SELECT t FROM TbAfiliadoPagoProgramadoVisanet t WHERE t.numeroTarjeta = :numeroTarjeta"),
    @NamedQuery(name = "TbAfiliadoPagoProgramadoVisanet.findByMesVencimiento", query = "SELECT t FROM TbAfiliadoPagoProgramadoVisanet t WHERE t.mesVencimiento = :mesVencimiento"),
    @NamedQuery(name = "TbAfiliadoPagoProgramadoVisanet.findByAnioVencimiento", query = "SELECT t FROM TbAfiliadoPagoProgramadoVisanet t WHERE t.anioVencimiento = :anioVencimiento"),
    @NamedQuery(name = "TbAfiliadoPagoProgramadoVisanet.findByEmisor", query = "SELECT t FROM TbAfiliadoPagoProgramadoVisanet t WHERE t.emisor = :emisor"),
    @NamedQuery(name = "TbAfiliadoPagoProgramadoVisanet.findByNombreTarjeta", query = "SELECT t FROM TbAfiliadoPagoProgramadoVisanet t WHERE t.nombreTarjeta = :nombreTarjeta"),
    @NamedQuery(name = "TbAfiliadoPagoProgramadoVisanet.findByIdTipoTarjetaT", query = "SELECT t FROM TbAfiliadoPagoProgramadoVisanet t WHERE t.idTipoTarjetaT = :idTipoTarjetaT"),
    @NamedQuery(name = "TbAfiliadoPagoProgramadoVisanet.findByIdTipoDocumentoTarjetahabienteT", query = "SELECT t FROM TbAfiliadoPagoProgramadoVisanet t WHERE t.idTipoDocumentoTarjetahabienteT = :idTipoDocumentoTarjetahabienteT"),
    @NamedQuery(name = "TbAfiliadoPagoProgramadoVisanet.findByIdDocumentoTarjetahabiente", query = "SELECT t FROM TbAfiliadoPagoProgramadoVisanet t WHERE t.idDocumentoTarjetahabiente = :idDocumentoTarjetahabiente"),
    @NamedQuery(name = "TbAfiliadoPagoProgramadoVisanet.findByNombreTarjetahabiente", query = "SELECT t FROM TbAfiliadoPagoProgramadoVisanet t WHERE t.nombreTarjetahabiente = :nombreTarjetahabiente"),
    @NamedQuery(name = "TbAfiliadoPagoProgramadoVisanet.findByApellidoPaternoTarjetahabiente", query = "SELECT t FROM TbAfiliadoPagoProgramadoVisanet t WHERE t.apellidoPaternoTarjetahabiente = :apellidoPaternoTarjetahabiente"),
    @NamedQuery(name = "TbAfiliadoPagoProgramadoVisanet.findByApellidoMaternoTarjetahabiente", query = "SELECT t FROM TbAfiliadoPagoProgramadoVisanet t WHERE t.apellidoMaternoTarjetahabiente = :apellidoMaternoTarjetahabiente"),
    @NamedQuery(name = "TbAfiliadoPagoProgramadoVisanet.findByCelularTarjetahabiente", query = "SELECT t FROM TbAfiliadoPagoProgramadoVisanet t WHERE t.celularTarjetahabiente = :celularTarjetahabiente"),
    @NamedQuery(name = "TbAfiliadoPagoProgramadoVisanet.findByCorreoTarjetahabiente", query = "SELECT t FROM TbAfiliadoPagoProgramadoVisanet t WHERE t.correoTarjetahabiente = :correoTarjetahabiente"),
    @NamedQuery(name = "TbAfiliadoPagoProgramadoVisanet.findByNumInscripcion", query = "SELECT t FROM TbAfiliadoPagoProgramadoVisanet t WHERE t.numInscripcion = :numInscripcion"),
    @NamedQuery(name = "TbAfiliadoPagoProgramadoVisanet.findByDiaPago", query = "SELECT t FROM TbAfiliadoPagoProgramadoVisanet t WHERE t.diaPago = :diaPago"),
    @NamedQuery(name = "TbAfiliadoPagoProgramadoVisanet.findByMontoMaximo", query = "SELECT t FROM TbAfiliadoPagoProgramadoVisanet t WHERE t.montoMaximo = :montoMaximo"),
    @NamedQuery(name = "TbAfiliadoPagoProgramadoVisanet.findByFechaAlta", query = "SELECT t FROM TbAfiliadoPagoProgramadoVisanet t WHERE t.fechaAlta = :fechaAlta"),
    @NamedQuery(name = "TbAfiliadoPagoProgramadoVisanet.findByFechaBaja", query = "SELECT t FROM TbAfiliadoPagoProgramadoVisanet t WHERE t.fechaBaja = :fechaBaja"),
    @NamedQuery(name = "TbAfiliadoPagoProgramadoVisanet.findByIdUsuarioBaja", query = "SELECT t FROM TbAfiliadoPagoProgramadoVisanet t WHERE t.idUsuarioBaja = :idUsuarioBaja")})
public class TbAfiliadoPagoProgramadoVisanet implements Serializable {

    private static final long serialVersionUID = 1L;
    @Id
    @Basic(optional = false)
    @Column(name = "id_corr_afiliado_pago_programado_visanet")
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "myGeneradorTbAfiliadoPagoProgramadoVisanet")
    @SequenceGenerator(name = "myGeneradorTbAfiliadoPagoProgramadoVisanet", sequenceName = "tb_afiliado_pago_programado_v_id_corr_afiliado_pago_program_seq", allocationSize = 1)
    private Long idCorrAfiliadoPagoProgramadoVisanet;
    @Column(name = "id_estado_afiliacion_t")
    private String idEstadoAfiliacionT;
    @Column(name = "token")
    private String token;
    @Column(name = "numero_tarjeta")
    private String numeroTarjeta;
    @Column(name = "mes_vencimiento")
    private Integer mesVencimiento;
    @Column(name = "anio_vencimiento")
    private Integer anioVencimiento;
    @Column(name = "num_inscripcion")
    private Long numInscripcion;
    @Column(name = "emisor")
    private String emisor;
    @Column(name = "nombre_tarjeta")
    private String nombreTarjeta;
    @Column(name = "id_tipo_tarjeta_t")
    private String idTipoTarjetaT;
    @Column(name = "id_tipo_documento_tarjetahabiente_t")
    private String idTipoDocumentoTarjetahabienteT;
    @Column(name = "id_documento_tarjetahabiente")
    private String idDocumentoTarjetahabiente;
    @Column(name = "nombre_tarjetahabiente")
    private String nombreTarjetahabiente;
    @Column(name = "apellido_paterno_tarjetahabiente")
    private String apellidoPaternoTarjetahabiente;
    @Column(name = "apellido_materno_tarjetahabiente")
    private String apellidoMaternoTarjetahabiente;
    @Column(name = "celular_tarjetahabiente")
    private String celularTarjetahabiente;
    @Column(name = "correo_tarjetahabiente")
    private String correoTarjetahabiente;
    @Column(name = "dia_pago")
    private String diaPago;
    // @Max(value=?)  @Min(value=?)//if you know range of your decimal fields consider using these annotations to enforce field validation
    @Column(name = "monto_maximo")
    private BigDecimal montoMaximo;
    @Column(name = "fecha_alta")
    @Temporal(TemporalType.TIMESTAMP)
    private Date fechaAlta;
    @Column(name = "fecha_baja")
    @Temporal(TemporalType.TIMESTAMP)
    private Date fechaBaja;
    @Column(name = "id_usuario_baja")
    private String idUsuarioBaja;
    @Column(name = "fecha_inicio_afiliacion")
    @Temporal(TemporalType.TIMESTAMP)
    private Date fechaInicioAfiliacion;
    @Column(name = "descripcion_desafiliacion")
    private String descripcionDesafiliacion;
    @OneToMany(mappedBy = "idCorrAfiliadoPagoProgramadoVisanet")
    private List<TbAfiliadoPagoProgramadoVisanetAutorizacion> tbAfiliadoPagoProgramadoVisanetAutorizacionList;

    public TbAfiliadoPagoProgramadoVisanet() {
    }

    public TbAfiliadoPagoProgramadoVisanet(Long idCorrAfiliadoPagoProgramadoVisanet) {
        this.idCorrAfiliadoPagoProgramadoVisanet = idCorrAfiliadoPagoProgramadoVisanet;
    }

    public Long getIdCorrAfiliadoPagoProgramadoVisanet() {
        return idCorrAfiliadoPagoProgramadoVisanet;
    }

    public void setIdCorrAfiliadoPagoProgramadoVisanet(Long idCorrAfiliadoPagoProgramadoVisanet) {
        this.idCorrAfiliadoPagoProgramadoVisanet = idCorrAfiliadoPagoProgramadoVisanet;
    }

    public String getIdEstadoAfiliacionT() {
        return idEstadoAfiliacionT;
    }

    public void setIdEstadoAfiliacionT(String idEstadoAfiliacionT) {
        this.idEstadoAfiliacionT = idEstadoAfiliacionT;
    }

    public String getToken() {
        return token;
    }

    public void setToken(String token) {
        this.token = token;
    }

    public String getNumeroTarjeta() {
        return numeroTarjeta;
    }

    public void setNumeroTarjeta(String numeroTarjeta) {
        this.numeroTarjeta = numeroTarjeta;
    }

    public Integer getMesVencimiento() {
        return mesVencimiento;
    }

    public void setMesVencimiento(Integer mesVencimiento) {
        this.mesVencimiento = mesVencimiento;
    }

    public Integer getAnioVencimiento() {
        return anioVencimiento;
    }

    public void setAnioVencimiento(Integer anioVencimiento) {
        this.anioVencimiento = anioVencimiento;
    }

    public String getEmisor() {
        return emisor;
    }

    public void setEmisor(String emisor) {
        this.emisor = emisor;
    }

    public String getNombreTarjeta() {
        return nombreTarjeta;
    }

    public void setNombreTarjeta(String nombreTarjeta) {
        this.nombreTarjeta = nombreTarjeta;
    }

    public String getIdTipoTarjetaT() {
        return idTipoTarjetaT;
    }

    public void setIdTipoTarjetaT(String idTipoTarjetaT) {
        this.idTipoTarjetaT = idTipoTarjetaT;
    }

    public String getIdTipoDocumentoTarjetahabienteT() {
        return idTipoDocumentoTarjetahabienteT;
    }

    public void setIdTipoDocumentoTarjetahabienteT(String idTipoDocumentoTarjetahabienteT) {
        this.idTipoDocumentoTarjetahabienteT = idTipoDocumentoTarjetahabienteT;
    }

    public String getIdDocumentoTarjetahabiente() {
        return idDocumentoTarjetahabiente;
    }

    public void setIdDocumentoTarjetahabiente(String idDocumentoTarjetahabiente) {
        this.idDocumentoTarjetahabiente = idDocumentoTarjetahabiente;
    }

    public String getNombreTarjetahabiente() {
        return nombreTarjetahabiente;
    }

    public void setNombreTarjetahabiente(String nombreTarjetahabiente) {
        this.nombreTarjetahabiente = nombreTarjetahabiente;
    }

    public String getApellidoPaternoTarjetahabiente() {
        return apellidoPaternoTarjetahabiente;
    }

    public void setApellidoPaternoTarjetahabiente(String apellidoPaternoTarjetahabiente) {
        this.apellidoPaternoTarjetahabiente = apellidoPaternoTarjetahabiente;
    }

    public String getApellidoMaternoTarjetahabiente() {
        return apellidoMaternoTarjetahabiente;
    }

    public void setApellidoMaternoTarjetahabiente(String apellidoMaternoTarjetahabiente) {
        this.apellidoMaternoTarjetahabiente = apellidoMaternoTarjetahabiente;
    }

    public String getCelularTarjetahabiente() {
        return celularTarjetahabiente;
    }

    public void setCelularTarjetahabiente(String celularTarjetahabiente) {
        this.celularTarjetahabiente = celularTarjetahabiente;
    }

    public String getCorreoTarjetahabiente() {
        return correoTarjetahabiente;
    }

    public void setCorreoTarjetahabiente(String correoTarjetahabiente) {
        this.correoTarjetahabiente = correoTarjetahabiente;
    }

    public Long getNumInscripcion() {
        return numInscripcion;
    }

    public void setNumInscripcion(Long numInscripcion) {
        this.numInscripcion = numInscripcion;
    }

    public String getDiaPago() {
        return diaPago;
    }

    public void setDiaPago(String diaPago) {
        this.diaPago = diaPago;
    }

    public BigDecimal getMontoMaximo() {
        return montoMaximo;
    }

    public void setMontoMaximo(BigDecimal montoMaximo) {
        this.montoMaximo = montoMaximo;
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

    public String getIdUsuarioBaja() {
        return idUsuarioBaja;
    }

    public void setIdUsuarioBaja(String idUsuarioBaja) {
        this.idUsuarioBaja = idUsuarioBaja;
    }

    public Date getFechaInicioAfiliacion() {
        return fechaInicioAfiliacion;
    }

    public void setFechaInicioAfiliacion(Date fechaInicioAfiliacion) {
        this.fechaInicioAfiliacion = fechaInicioAfiliacion;
    }

    public String getDescripcionDesafiliacion() {
        return descripcionDesafiliacion;
    }

    public void setDescripcionDesafiliacion(String descripcionDesafiliacion) {
        this.descripcionDesafiliacion = descripcionDesafiliacion;
    }

    @Override
    public int hashCode() {
        int hash = 0;
        hash += (idCorrAfiliadoPagoProgramadoVisanet != null ? idCorrAfiliadoPagoProgramadoVisanet.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof TbAfiliadoPagoProgramadoVisanet)) {
            return false;
        }
        TbAfiliadoPagoProgramadoVisanet other = (TbAfiliadoPagoProgramadoVisanet) object;
        if ((this.idCorrAfiliadoPagoProgramadoVisanet == null && other.idCorrAfiliadoPagoProgramadoVisanet != null) || (this.idCorrAfiliadoPagoProgramadoVisanet != null && !this.idCorrAfiliadoPagoProgramadoVisanet.equals(other.idCorrAfiliadoPagoProgramadoVisanet))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "comercial.entity.TbAfiliadoPagoProgramadoVisanet[ idCorrAfiliadoPagoProgramadoVisanet=" + idCorrAfiliadoPagoProgramadoVisanet + " ]";
    }

    @XmlTransient
    @JsonIgnore
    public List<TbAfiliadoPagoProgramadoVisanetAutorizacion> getTbAfiliadoPagoProgramadoVisanetAutorizacionList() {
        return tbAfiliadoPagoProgramadoVisanetAutorizacionList;
    }

    public void setTbAfiliadoPagoProgramadoVisanetAutorizacionList(List<TbAfiliadoPagoProgramadoVisanetAutorizacion> tbAfiliadoPagoProgramadoVisanetAutorizacionList) {
        this.tbAfiliadoPagoProgramadoVisanetAutorizacionList = tbAfiliadoPagoProgramadoVisanetAutorizacionList;
    }
    
}
