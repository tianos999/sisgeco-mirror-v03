/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package comercial.entity;

import java.io.Serializable;
import java.math.BigDecimal;
import java.util.Date;
import jakarta.persistence.Basic;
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
import jakarta.persistence.SequenceGenerator;
import jakarta.persistence.Table;
import jakarta.persistence.Temporal;
import jakarta.persistence.TemporalType;
import javax.xml.bind.annotation.XmlRootElement;

/**
 *
 * @author root
 */
@Entity
@Table(name = "tb_ficha_catastral")
@XmlRootElement
@NamedQueries({
    @NamedQuery(name = "TbFichaCatastral.findAll", query = "SELECT t FROM TbFichaCatastral t"),
    @NamedQuery(name = "TbFichaCatastral.findByIdCorrFicha", query = "SELECT t FROM TbFichaCatastral t WHERE t.idCorrFicha = :idCorrFicha"),
    @NamedQuery(name = "TbFichaCatastral.findByIdProvincia", query = "SELECT t FROM TbFichaCatastral t WHERE t.idProvincia = :idProvincia"),
    @NamedQuery(name = "TbFichaCatastral.findByIdDistrito", query = "SELECT t FROM TbFichaCatastral t WHERE t.idDistrito = :idDistrito"),
    @NamedQuery(name = "TbFichaCatastral.findByFechaEncuesta", query = "SELECT t FROM TbFichaCatastral t WHERE t.fechaEncuesta= :fechaEncuesta"),
    @NamedQuery(name = "TbFichaCatastral.findByFlagAnulada", query = "SELECT t FROM TbFichaCatastral t WHERE t.flagAnulada = :flagAnulada"),
    @NamedQuery(name = "TbFichaCatastral.findByIdEncuestador", query = "SELECT t FROM TbFichaCatastral t WHERE t.idEncuestador = :idEncuestador"),
    @NamedQuery(name = "TbFichaCatastral.findByIdSupervisor", query = "SELECT t FROM TbFichaCatastral t WHERE t.idSupervisor = :idSupervisor"),
    @NamedQuery(name = "TbFichaCatastral.findByIdUsuarioRegistro", query = "SELECT t FROM TbFichaCatastral t WHERE t.idUsuarioRegistro = :idUsuarioRegistro"),
    @NamedQuery(name = "TbFichaCatastral.findByFechaRegistro", query = "SELECT t FROM TbFichaCatastral t WHERE t.fechaRegistro = :fechaRegistro")})
public class TbFichaCatastral implements Serializable {

    private static final long serialVersionUID = 1L;
    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "myGeneradorTbFichaCatastral")
    @SequenceGenerator(name = "myGeneradorTbFichaCatastral", sequenceName = "tb_ficha_catastral_id_corr_ficha_seq", allocationSize = 1)
    @Basic(optional = false)
    @Column(name = "id_corr_ficha")
    private Long idCorrFicha;
    @Column(name = "id_provincia")
    private Integer idProvincia;
    @Column(name = "id_distrito")
    private Integer idDistrito;
    @Column(name = "fecha_encuesta")
    @Temporal(TemporalType.DATE)
    private Date fechaEncuesta;
    @Basic(optional = false)
    @Column(name = "flag_anulada")
    private Boolean flagAnulada;
    @Basic(optional = false)
    @Column(name = "id_encuestador")
    private String idEncuestador;
    @Basic(optional = false)
    @Column(name = "id_supervisor")
    private String idSupervisor;
    @Basic(optional = false)
    @Column(name = "id_usuario_registro")
    private String idUsuarioRegistro;
    @Basic(optional = false)
    @Column(name = "fecha_registro")
    @Temporal(TemporalType.TIMESTAMP)
    private Date fechaRegistro;
    @Column(name = "observaciones")
    private String observaciones;
    @JoinColumn(name = "num_inscripcion", referencedColumnName = "num_inscripcion")
    @ManyToOne
    private TbSuministro tbSuministro;
    @Column(name = "id_sector_comercial")
    private Integer idSectorComercial;
    @Column(name = "id_manzana")
    private Integer idManzana;
    @Column(name = "lote")
    private Integer lote;
    @Column(name = "sublote")
    private Integer sublote;
    @Column(name = "id_provincia_nuevo")
    private Integer idProvinciaNuevo;
    @Column(name = "id_distrito_nuevo")
    private Integer idDistritoNuevo;
    @Column(name = "id_sector_nuevo")
    private Integer idSectorNuevo;
    @Column(name = "id_manzana_nuevo")
    private Integer idManzanaNuevo;
    @Column(name = "lote_nuevo")
    private Integer loteNuevo;
    @Column(name = "sublote_nuevo")
    private Integer subloteNuevo;
    @Column(name = "fecha_supervision")
    @Temporal(TemporalType.TIMESTAMP)
    private Date fechaSupervision;
    @Column(name = "id_sector_agua")
    private Integer idSectorAgua;
    @Column(name = "id_sector_desague")
    private Integer idSectorDesague;
    @Column(name = "num_ruta_lectura")
    private Integer numRutaLectura;
    @Column(name = "num_secuencia_lectura")
    private Integer numSecuenciaLectura;
    @Column(name = "num_ruta_reparto")
    private Integer numRutaReparto;
    @Column(name = "num_secuencia_reparto")
    private Integer numSecuenciaReparto;
    @Column(name = "id_ciclo")
    private Integer idCiclo;
    @Column(name = "id_tipo_documento_entrevistado_t")
    private String idTipoDocumentoEntrevistadoT;
    @Column(name = "num_documento_entrevistado")
    private String numDocumentoEntrevistado;
    @Column(name = "id_tipo_responsable_entrevistado_t")
    private String idTipoResponsableEntrevistadoT;
    @Column(name = "nombres_entrevistado")
    private String nombresEntrevistado;
    @Column(name = "apellido_paterno_entrevistado")
    private String apellidoPaternoEntrevistado;
    @Column(name = "apellido_materno_entrevistado")
    private String apellidoMaternoEntrevistado;
    @Column(name = "id_usuario_anulacion")
    private String idUsuarioAnulacion;
    @Column(name = "fecha_anulacion")
    @Temporal(TemporalType.TIMESTAMP)
    private Date fechaAnulacion;
    @Column(name = "motivo_anulacion")
    private String motivoAnulacion;
    @Column(name = "id_tipo_observacion_t")
    private String idTipoObservacionT;
    @Column(name = "num_inscripcion_nuevo")
    private Long numInscripcionNuevo;
    @Column(name = "numero_ficha")
    private Long numeroFicha;
    @Column(name = "latitud")
    private BigDecimal latitud;
    @Column(name = "longitud")
    private BigDecimal longitud;
    
    public TbFichaCatastral() {
    }

    public TbFichaCatastral(Long idCorrFicha) {
        this.idCorrFicha = idCorrFicha;
    }

    public TbFichaCatastral(Long idCorrFicha, Integer idProvincia, Integer idDistrito, Boolean flagAnulada, String idEncuestador, String idSupervisor, String idUsuarioRegistro, Date fechaRegistro) {
        this.idCorrFicha = idCorrFicha;
        this.idProvincia = idProvincia;
        this.idDistrito = idDistrito;
        this.flagAnulada = flagAnulada;
        this.idEncuestador = idEncuestador;
        this.idSupervisor = idSupervisor;
        this.idUsuarioRegistro = idUsuarioRegistro;
        this.fechaRegistro = fechaRegistro;
    }

    public Long getIdCorrFicha() {
        return idCorrFicha;
    }

    public void setIdCorrFicha(Long idCorrFicha) {
        this.idCorrFicha = idCorrFicha;
    }

    public Integer getIdProvincia() {
        return idProvincia;
    }

    public void setIdProvincia(Integer idProvincia) {
        this.idProvincia = idProvincia;
    }

    public Integer getIdDistrito() {
        return idDistrito;
    }

    public void setIdDistrito(Integer idDistrito) {
        this.idDistrito = idDistrito;
    }

    public Date getFechaEncuesta() {
        return fechaEncuesta;
    }

    public void setFechaEncuesta(Date fechaEncuesta) {
        this.fechaEncuesta = fechaEncuesta;
    }

    public String getIdEncuestador() {
        return idEncuestador;
    }

    public void setIdEncuestador(String idEncuestador) {
        this.idEncuestador = idEncuestador;
    }

    public String getIdSupervisor() {
        return idSupervisor;
    }

    public void setIdSupervisor(String idSupervisor) {
        this.idSupervisor = idSupervisor;
    }

    public String getIdUsuarioRegistro() {
        return idUsuarioRegistro;
    }

    public void setIdUsuarioRegistro(String idUsuarioRegistro) {
        this.idUsuarioRegistro = idUsuarioRegistro;
    }

    public Date getFechaRegistro() {
        return fechaRegistro;
    }

    public void setFechaRegistro(Date fechaRegistro) {
        this.fechaRegistro = fechaRegistro;
    }

    public TbSuministro getTbSuministro() {
        return tbSuministro;
    }

    public void setTbSuministro(TbSuministro tbSuministro) {
        this.tbSuministro = tbSuministro;
    }

    public String getObservaciones() {
        return observaciones;
    }

    public void setObservaciones(String observaciones) {
        this.observaciones = observaciones;
    }

    public Integer getIdSectorComercial() {
        return idSectorComercial;
    }

    public void setIdSectorComercial(Integer idSectorComercial) {
        this.idSectorComercial = idSectorComercial;
    }

    public Integer getIdManzana() {
        return idManzana;
    }

    public void setIdManzana(Integer idManzana) {
        this.idManzana = idManzana;
    }

    public Integer getLote() {
        return lote;
    }

    public void setLote(Integer lote) {
        this.lote = lote;
    }

    public Integer getSublote() {
        return sublote;
    }

    public void setSublote(Integer sublote) {
        this.sublote = sublote;
    }

    public Integer getIdProvinciaNuevo() {
        return idProvinciaNuevo;
    }

    public void setIdProvinciaNuevo(Integer idProvinciaNuevo) {
        this.idProvinciaNuevo = idProvinciaNuevo;
    }

    public Integer getIdDistritoNuevo() {
        return idDistritoNuevo;
    }

    public void setIdDistritoNuevo(Integer idDistritoNuevo) {
        this.idDistritoNuevo = idDistritoNuevo;
    }

    public Integer getIdSectorNuevo() {
        return idSectorNuevo;
    }

    public void setIdSectorNuevo(Integer idSectorNuevo) {
        this.idSectorNuevo = idSectorNuevo;
    }

    public Integer getIdManzanaNuevo() {
        return idManzanaNuevo;
    }

    public void setIdManzanaNuevo(Integer idManzanaNuevo) {
        this.idManzanaNuevo = idManzanaNuevo;
    }

    public Integer getLoteNuevo() {
        return loteNuevo;
    }

    public void setLoteNuevo(Integer loteNuevo) {
        this.loteNuevo = loteNuevo;
    }

    public Integer getSubloteNuevo() {
        return subloteNuevo;
    }

    public void setSubloteNuevo(Integer subloteNuevo) {
        this.subloteNuevo = subloteNuevo;
    }

    public Date getFechaSupervision() {
        return fechaSupervision;
    }

    public void setFechaSupervision(Date fechaSupervision) {
        this.fechaSupervision = fechaSupervision;
    }

    public Integer getIdSectorAgua() {
        return idSectorAgua;
    }

    public void setIdSectorAgua(Integer idSectorAgua) {
        this.idSectorAgua = idSectorAgua;
    }

    public Integer getIdSectorDesague() {
        return idSectorDesague;
    }

    public void setIdSectorDesague(Integer idSectorDesague) {
        this.idSectorDesague = idSectorDesague;
    }

    public Integer getNumRutaLectura() {
        return numRutaLectura;
    }

    public void setNumRutaLectura(Integer numRutaLectura) {
        this.numRutaLectura = numRutaLectura;
    }

    public Integer getNumSecuenciaLectura() {
        return numSecuenciaLectura;
    }

    public void setNumSecuenciaLectura(Integer numSecuenciaLectura) {
        this.numSecuenciaLectura = numSecuenciaLectura;
    }

    public Integer getNumRutaReparto() {
        return numRutaReparto;
    }

    public void setNumRutaReparto(Integer numRutaReparto) {
        this.numRutaReparto = numRutaReparto;
    }

    public Integer getNumSecuenciaReparto() {
        return numSecuenciaReparto;
    }

    public void setNumSecuenciaReparto(Integer numSecuenciaReparto) {
        this.numSecuenciaReparto = numSecuenciaReparto;
    }

    public Integer getIdCiclo() {
        return idCiclo;
    }

    public void setIdCiclo(Integer idCiclo) {
        this.idCiclo = idCiclo;
    }

    public String getIdTipoDocumentoEntrevistadoT() {
        return idTipoDocumentoEntrevistadoT;
    }

    public void setIdTipoDocumentoEntrevistadoT(String idTipoDocumentoEntrevistadoT) {
        this.idTipoDocumentoEntrevistadoT = idTipoDocumentoEntrevistadoT;
    }

    public String getNumDocumentoEntrevistado() {
        return numDocumentoEntrevistado;
    }

    public void setNumDocumentoEntrevistado(String numDocumentoEntrevistado) {
        this.numDocumentoEntrevistado = numDocumentoEntrevistado;
    }

    public String getIdTipoResponsableEntrevistadoT() {
        return idTipoResponsableEntrevistadoT;
    }

    public void setIdTipoResponsableEntrevistadoT(String idTipoResponsableEntrevistadoT) {
        this.idTipoResponsableEntrevistadoT = idTipoResponsableEntrevistadoT;
    }

    public String getNombresEntrevistado() {
        return nombresEntrevistado;
    }

    public void setNombresEntrevistado(String nombresEntrevistado) {
        this.nombresEntrevistado = nombresEntrevistado;
    }

    public String getApellidoPaternoEntrevistado() {
        return apellidoPaternoEntrevistado;
    }

    public void setApellidoPaternoEntrevistado(String apellidoPaternoEntrevistado) {
        this.apellidoPaternoEntrevistado = apellidoPaternoEntrevistado;
    }

    public String getApellidoMaternoEntrevistado() {
        return apellidoMaternoEntrevistado;
    }

    public void setApellidoMaternoEntrevistado(String apellidoMaternoEntrevistado) {
        this.apellidoMaternoEntrevistado = apellidoMaternoEntrevistado;
    }

    public Boolean getFlagAnulada() {
        return flagAnulada;
    }

    public void setFlagAnulada(Boolean flagAnulada) {
        this.flagAnulada = flagAnulada;
    }

    public String getIdUsuarioAnulacion() {
        return idUsuarioAnulacion;
    }

    public void setIdUsuarioAnulacion(String idUsuarioAnulacion) {
        this.idUsuarioAnulacion = idUsuarioAnulacion;
    }

    public Date getFechaAnulacion() {
        return fechaAnulacion;
    }

    public void setFechaAnulacion(Date fechaAnulacion) {
        this.fechaAnulacion = fechaAnulacion;
    }

    public String getMotivoAnulacion() {
        return motivoAnulacion;
    }

    public void setMotivoAnulacion(String motivoAnulacion) {
        this.motivoAnulacion = motivoAnulacion;
    }

    public String getIdTipoObservacionT() {
        return idTipoObservacionT;
    }

    public void setIdTipoObservacionT(String idTipoObservacionT) {
        this.idTipoObservacionT = idTipoObservacionT;
    }

    public Long getNumInscripcionNuevo() {
        return numInscripcionNuevo;
    }

    public void setNumInscripcionNuevo(Long numInscripcionNuevo) {
        this.numInscripcionNuevo = numInscripcionNuevo;
    }

    public Long getNumeroFicha() {
        return numeroFicha;
    }

    public void setNumeroFicha(Long numeroFicha) {
        this.numeroFicha = numeroFicha;
    }

    public BigDecimal getLatitud() {
        return latitud;
    }

    public void setLatitud(BigDecimal latitud) {
        this.latitud = latitud;
    }

    public BigDecimal getLongitud() {
        return longitud;
    }

    public void setLongitud(BigDecimal longitud) {
        this.longitud = longitud;
    }

    @Override
    public int hashCode() {
        int hash = 0;
        hash += (idCorrFicha != null ? idCorrFicha.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof TbFichaCatastral)) {
            return false;
        }
        TbFichaCatastral other = (TbFichaCatastral) object;
        if ((this.idCorrFicha == null && other.idCorrFicha != null) || (this.idCorrFicha != null && !this.idCorrFicha.equals(other.idCorrFicha))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "TbFichaCatastral{" + "idCorrFicha=" + idCorrFicha + ", idProvincia=" + idProvincia + ", idDistrito=" + idDistrito + ", fechaEncuesta=" + fechaEncuesta + ", flagAnulada=" + flagAnulada + ", idEncuestador=" + idEncuestador + ", idSupervisor=" + idSupervisor + ", idUsuarioRegistro=" + idUsuarioRegistro + ", fechaRegistro=" + fechaRegistro + ", observaciones=" + observaciones + ", tbSuministro=" + tbSuministro + ", idSectorComercial=" + idSectorComercial + ", idManzana=" + idManzana + ", lote=" + lote + ", sublote=" + sublote + ", idProvinciaNuevo=" + idProvinciaNuevo + ", idDistritoNuevo=" + idDistritoNuevo + ", idSectorNuevo=" + idSectorNuevo + ", idManzanaNuevo=" + idManzanaNuevo + ", loteNuevo=" + loteNuevo + ", subloteNuevo=" + subloteNuevo + ", fechaSupervision=" + fechaSupervision + ", idSectorAgua=" + idSectorAgua + ", idSectorDesague=" + idSectorDesague + ", numRutaLectura=" + numRutaLectura + ", numSecuenciaLectura=" + numSecuenciaLectura + ", numRutaReparto=" + numRutaReparto + ", numSecuenciaReparto=" + numSecuenciaReparto + ", idCiclo=" + idCiclo + ", idTipoDocumentoEntrevistadoT=" + idTipoDocumentoEntrevistadoT + ", numDocumentoEntrevistado=" + numDocumentoEntrevistado + ", idTipoResponsableEntrevistadoT=" + idTipoResponsableEntrevistadoT + ", nombresEntrevistado=" + nombresEntrevistado + ", apellidoPaternoEntrevistado=" + apellidoPaternoEntrevistado + ", apellidoMaternoEntrevistado=" + apellidoMaternoEntrevistado + ", idUsuarioAnulacion=" + idUsuarioAnulacion + ", fechaAnulacion=" + fechaAnulacion + ", motivoAnulacion=" + motivoAnulacion + '}';
    }
    
}
