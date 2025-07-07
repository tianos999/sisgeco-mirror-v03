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
import jakarta.persistence.NamedQueries;
import jakarta.persistence.NamedQuery;
import jakarta.persistence.SequenceGenerator;
import jakarta.persistence.Table;
import jakarta.persistence.Temporal;
import jakarta.persistence.TemporalType;
import javax.xml.bind.annotation.XmlRootElement;

/**
 *
 * @author Roberto Carlos
 */
@Entity
@Table(name = "tb_notificacion")
@XmlRootElement
@NamedQueries({
    @NamedQuery(name = "TbNotificacion.findAll", query = "SELECT t FROM TbNotificacion t"),
    @NamedQuery(name = "TbNotificacion.findByIdCorrNotificacion", query = "SELECT t FROM TbNotificacion t WHERE t.idCorrNotificacion = :idCorrNotificacion"),
    @NamedQuery(name = "TbNotificacion.findByIdCorrNotificacionRegistro", query = "SELECT t FROM TbNotificacion t WHERE t.idCorrNotificacionRegistro = :idCorrNotificacionRegistro"),
    @NamedQuery(name = "TbNotificacion.findByIdProvincia", query = "SELECT t FROM TbNotificacion t WHERE t.idProvincia = :idProvincia"),
    @NamedQuery(name = "TbNotificacion.findByIdDistrito", query = "SELECT t FROM TbNotificacion t WHERE t.idDistrito = :idDistrito"),
    @NamedQuery(name = "TbNotificacion.findByIdTipoDocumentoNotificarT", query = "SELECT t FROM TbNotificacion t WHERE t.idTipoDocumentoNotificarT = :idTipoDocumentoNotificarT"),    
    @NamedQuery(name = "TbNotificacion.findByIdCorrDocumentoNotificarT", query = "SELECT t FROM TbNotificacion t WHERE t.idCorrDocumentoNotificarT = :idCorrDocumentoNotificarT"),
    @NamedQuery(name = "TbNotificacion.findByIdTipoDocumentoAuxiliarT1", query = "SELECT t FROM TbNotificacion t WHERE t.idTipoDocumentoAuxiliarT1 = :idTipoDocumentoAuxiliarT1"),    
    @NamedQuery(name = "TbNotificacion.findByIdCorrDocumentoAuxiliarT1", query = "SELECT t FROM TbNotificacion t WHERE t.idCorrDocumentoAuxiliarT1 = :idCorrDocumentoAuxiliarT1"),
    @NamedQuery(name = "TbNotificacion.findByIdTipoDocumentoAuxiliarT2", query = "SELECT t FROM TbNotificacion t WHERE t.idTipoDocumentoAuxiliarT2 = :idTipoDocumentoAuxiliarT2"),    
    @NamedQuery(name = "TbNotificacion.findByIdCorrDocumentoAuxiliarT2", query = "SELECT t FROM TbNotificacion t WHERE t.idCorrDocumentoAuxiliarT2 = :idCorrDocumentoAuxiliarT2"),
    @NamedQuery(name = "TbNotificacion.findByIdTipoDocumentoAuxiliarT3", query = "SELECT t FROM TbNotificacion t WHERE t.idTipoDocumentoAuxiliarT3 = :idTipoDocumentoAuxiliarT3"),    
    @NamedQuery(name = "TbNotificacion.findByIdCorrDocumentoAuxiliarT3", query = "SELECT t FROM TbNotificacion t WHERE t.idCorrDocumentoAuxiliarT3 = :idCorrDocumentoAuxiliarT3"),
    @NamedQuery(name = "TbNotificacion.findByFechaRegistro", query = "SELECT t FROM TbNotificacion t WHERE t.fechaRegistro = :fechaRegistro"),
    @NamedQuery(name = "TbNotificacion.findByIdTipoDocumentoUsuarioRegistroT", query = "SELECT t FROM TbNotificacion t WHERE t.idTipoDocumentoUsuarioRegistroT = :idTipoDocumentoUsuarioRegistroT"),
    @NamedQuery(name = "TbNotificacion.findByIdUsuarioRegistro", query = "SELECT t FROM TbNotificacion t WHERE t.idUsuarioRegistro = :idUsuarioRegistro"),
    @NamedQuery(name = "TbNotificacion.findByNombreUsuarioRegistro", query = "SELECT t FROM TbNotificacion t WHERE t.nombreUsuarioRegistro = :nombreUsuarioRegistro"),
    @NamedQuery(name = "TbNotificacion.findByNumeroVisita", query = "SELECT t FROM TbNotificacion t WHERE t.numeroVisita = :numeroVisita"),
    @NamedQuery(name = "TbNotificacion.findByFlagNotificacionSede", query = "SELECT t FROM TbNotificacion t WHERE t.flagNotificacionSede = :flagNotificacionSede"),
    @NamedQuery(name = "TbNotificacion.findByFlagPredioDesocupado", query = "SELECT t FROM TbNotificacion t WHERE t.flagPredioDesocupado = :flagPredioDesocupado"),
    @NamedQuery(name = "TbNotificacion.findByFlagPredioEquivocado", query = "SELECT t FROM TbNotificacion t WHERE t.flagPredioEquivocado = :flagPredioEquivocado"),
    @NamedQuery(name = "TbNotificacion.findByFlagPredioInexistente", query = "SELECT t FROM TbNotificacion t WHERE t.flagPredioInexistente = :flagPredioInexistente"),
    @NamedQuery(name = "TbNotificacion.findByFechaNotificacion", query = "SELECT t FROM TbNotificacion t WHERE t.fechaNotificacion = :fechaNotificacion"),
    @NamedQuery(name = "TbNotificacion.findByIdTipoDocumentoUsuarioNotificacionT", query = "SELECT t FROM TbNotificacion t WHERE t.idTipoDocumentoUsuarioNotificacionT = :idTipoDocumentoUsuarioNotificacionT"),
    @NamedQuery(name = "TbNotificacion.findByIdUsuarioNotificacion", query = "SELECT t FROM TbNotificacion t WHERE t.idUsuarioNotificacion = :idUsuarioNotificacion"),
    @NamedQuery(name = "TbNotificacion.findByNombreUsuarioNotificacion", query = "SELECT t FROM TbNotificacion t WHERE t.nombreUsuarioNotificacion = :nombreUsuarioNotificacion"),
    @NamedQuery(name = "TbNotificacion.findByIdTipoEntregaNotificacionT", query = "SELECT t FROM TbNotificacion t WHERE t.idTipoEntregaNotificacionT = :idTipoEntregaNotificacionT"),
    @NamedQuery(name = "TbNotificacion.findByIdTipoFiliacionT", query = "SELECT t FROM TbNotificacion t WHERE t.idTipoFiliacionT = :idTipoFiliacionT"),
    @NamedQuery(name = "TbNotificacion.findByDesTipoFiliacionT", query = "SELECT t FROM TbNotificacion t WHERE t.desTipoFiliacionT = :desTipoFiliacionT"),
    @NamedQuery(name = "TbNotificacion.findByIdTipoDocumentoClienteRecepcionNotificacionT", query = "SELECT t FROM TbNotificacion t WHERE t.idTipoDocumentoClienteRecepcionNotificacionT = :idTipoDocumentoClienteRecepcionNotificacionT"),
    @NamedQuery(name = "TbNotificacion.findByIdClienteRecepcionNotificacion", query = "SELECT t FROM TbNotificacion t WHERE t.idClienteRecepcionNotificacion = :idClienteRecepcionNotificacion"),
    @NamedQuery(name = "TbNotificacion.findByNombreClienteRecepcionNotificacion", query = "SELECT t FROM TbNotificacion t WHERE t.nombreClienteRecepcionNotificacion = :nombreClienteRecepcionNotificacion"),
    @NamedQuery(name = "TbNotificacion.findByNumeroCedulaNotificacion", query = "SELECT t FROM TbNotificacion t WHERE t.numeroCedulaNotificacion = :numeroCedulaNotificacion"),
    @NamedQuery(name = "TbNotificacion.findByObservacionNotificacion", query = "SELECT t FROM TbNotificacion t WHERE t.observacionNotificacion = :observacionNotificacion"),
    @NamedQuery(name = "TbNotificacion.findByCaracteristicasFachada", query = "SELECT t FROM TbNotificacion t WHERE t.caracteristicasFachada = :caracteristicasFachada"),
    @NamedQuery(name = "TbNotificacion.findByNumeroSuministroEnergiaElectrica", query = "SELECT t FROM TbNotificacion t WHERE t.numeroSuministroEnergiaElectrica = :numeroSuministroEnergiaElectrica")})
public class TbNotificacion implements Serializable {

    private static final long serialVersionUID = 1L;
    @Id
    @Basic(optional = false)
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator="myGeneradorTbNotificacion")    
    @SequenceGenerator(name="myGeneradorTbNotificacion", sequenceName="se_notificacion",allocationSize=1)
    @Column(name = "id_corr_notificacion")
    private Long idCorrNotificacion;
    @Basic(optional = false)
    @Column(name = "id_corr_notificacion_registro")
    private long idCorrNotificacionRegistro;
    @Column(name = "id_provincia")
    private Integer idProvincia;
    @Column(name = "id_distrito")
    private Integer idDistrito;
    @Column(name = "id_tipo_documento_notificar_t")
    private String idTipoDocumentoNotificarT;    
    @Column(name = "id_corr_documento_notificar_t")
    private Long idCorrDocumentoNotificarT;    
    @Column(name = "id_tipo_documento_auxiliar_t_1")
    private String idTipoDocumentoAuxiliarT1;    
    @Column(name = "id_corr_documento_auxiliar_t_1")
    private Long idCorrDocumentoAuxiliarT1;    
    @Column(name = "id_tipo_documento_auxiliar_t_2")
    private String idTipoDocumentoAuxiliarT2;    
    @Column(name = "id_corr_documento_auxiliar_t_2")
    private Long idCorrDocumentoAuxiliarT2;    
    @Column(name = "id_tipo_documento_auxiliar_t_3")
    private String idTipoDocumentoAuxiliarT3;    
    @Column(name = "id_corr_documento_auxiliar_t_3")
    private Long idCorrDocumentoAuxiliarT3;    
    @Column(name = "fecha_registro")
    @Temporal(TemporalType.TIMESTAMP)
    private Date fechaRegistro;
    @Column(name = "id_tipo_documento_usuario_registro_t")
    private String idTipoDocumentoUsuarioRegistroT;
    @Column(name = "id_usuario_registro")
    private String idUsuarioRegistro;
    @Column(name = "nombre_usuario_registro")
    private String nombreUsuarioRegistro;
    @Column(name = "numero_visita")
    private Integer numeroVisita;
    @Column(name = "flag_notificacion_sede")
    private Boolean flagNotificacionSede;
    @Column(name = "flag_predio_desocupado")
    private Boolean flagPredioDesocupado;
    @Column(name = "flag_predio_equivocado")
    private Boolean flagPredioEquivocado;
    @Column(name = "flag_predio_inexistente")
    private Boolean flagPredioInexistente;
    @Column(name = "fecha_notificacion")
    @Temporal(TemporalType.TIMESTAMP)
    private Date fechaNotificacion;
    @Column(name = "id_tipo_documento_usuario_notificacion_t")
    private String idTipoDocumentoUsuarioNotificacionT;
    @Column(name = "id_usuario_notificacion")
    private String idUsuarioNotificacion;
    @Column(name = "nombre_usuario_notificacion")
    private String nombreUsuarioNotificacion;
    @Column(name = "id_tipo_entrega_notificacion_t")
    private String idTipoEntregaNotificacionT;
    @Column(name = "id_tipo_filiacion_t")
    private String idTipoFiliacionT;
    @Column(name = "des_tipo_filiacion_t")
    private String desTipoFiliacionT;     
    @Column(name = "id_tipo_documento_cliente_recepcion_notificacion_t")
    private String idTipoDocumentoClienteRecepcionNotificacionT;
    @Column(name = "id_cliente_recepcion_notificacion")
    private String idClienteRecepcionNotificacion;
    @Column(name = "nombre_cliente_recepcion_notificacion")
    private String nombreClienteRecepcionNotificacion;
    @Column(name = "numero_cedula_notificacion")
    private String numeroCedulaNotificacion;
    @Column(name = "caracteristicas_fachada")
    private String caracteristicasFachada;
    @Column(name = "numero_suministro_energia_electrica")
    private String numeroSuministroEnergiaElectrica;
    @Column(name = "observacion_notificacion")
    private String observacionNotificacion;    
    @Column(name = "fecha_programada")
    @Temporal(TemporalType.TIMESTAMP)
    private Date fechaProgramada;
    @Column(name = "id_periodo_mes")
    private Integer idPeriodoMes; 
    @Column(name = "id_periodo_anio")
    private Integer idPeriodoAnio; 
    @Column(name = "num_inscripcion")
    private Long numInscripcion; 
    /*
    @JoinColumn(name = "id_corr_documento_notificar", referencedColumnName = "id_corr_reclamo_resolucion")
    @ManyToOne(optional = false)
    private TbReclamosResoluciones tbReclamosResoluciones;    
    @JoinColumn(name = "id_corr_documento_auxiliar_1", referencedColumnName = "id_corr_negociacion")
    @ManyToOne(optional = false)
    private TbNegociacion TbNegociacion;
    */

    public TbNotificacion() {
    }

    public TbNotificacion(Long idCorrNotificacion) {
        this.idCorrNotificacion = idCorrNotificacion;
    }

    public TbNotificacion(Long idCorrNotificacion, long idCorrNotificacionRegistro) {
        this.idCorrNotificacion = idCorrNotificacion;
        this.idCorrNotificacionRegistro = idCorrNotificacionRegistro;
    }

    public Long getIdCorrNotificacion() {
        return idCorrNotificacion;
    }

    public void setIdCorrNotificacion(Long idCorrNotificacion) {
        this.idCorrNotificacion = idCorrNotificacion;
    }

    public long getIdCorrNotificacionRegistro() {
        return idCorrNotificacionRegistro;
    }

    public void setIdCorrNotificacionRegistro(long idCorrNotificacionRegistro) {
        this.idCorrNotificacionRegistro = idCorrNotificacionRegistro;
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

    public String getIdTipoDocumentoNotificarT() {
        return idTipoDocumentoNotificarT;
    }

    public void setIdTipoDocumentoNotificarT(String idTipoDocumentoNotificarT) {
        this.idTipoDocumentoNotificarT = idTipoDocumentoNotificarT;
    }

    public Long getIdCorrDocumentoNotificarT() {
        return idCorrDocumentoNotificarT;
    }

    public void setIdCorrDocumentoNotificarT(Long idCorrDocumentoNotificarT) {
        this.idCorrDocumentoNotificarT = idCorrDocumentoNotificarT;
    }

    public String getIdTipoDocumentoAuxiliarT1() {
        return idTipoDocumentoAuxiliarT1;
    }

    public void setIdTipoDocumentoAuxiliarT1(String idTipoDocumentoAuxiliarT1) {
        this.idTipoDocumentoAuxiliarT1 = idTipoDocumentoAuxiliarT1;
    }

    public Long getIdCorrDocumentoAuxiliarT1() {
        return idCorrDocumentoAuxiliarT1;
    }

    public void setIdCorrDocumentoAuxiliarT1(Long idCorrDocumentoAuxiliarT1) {
        this.idCorrDocumentoAuxiliarT1 = idCorrDocumentoAuxiliarT1;
    }

    public String getIdTipoDocumentoAuxiliarT2() {
        return idTipoDocumentoAuxiliarT2;
    }

    public void setIdTipoDocumentoAuxiliarT2(String idTipoDocumentoAuxiliarT2) {
        this.idTipoDocumentoAuxiliarT2 = idTipoDocumentoAuxiliarT2;
    }

    public Long getIdCorrDocumentoAuxiliarT2() {
        return idCorrDocumentoAuxiliarT2;
    }

    public void setIdCorrDocumentoAuxiliarT2(Long idCorrDocumentoAuxiliarT2) {
        this.idCorrDocumentoAuxiliarT2 = idCorrDocumentoAuxiliarT2;
    }

    public String getIdTipoDocumentoAuxiliarT3() {
        return idTipoDocumentoAuxiliarT3;
    }

    public void setIdTipoDocumentoAuxiliarT3(String idTipoDocumentoAuxiliarT3) {
        this.idTipoDocumentoAuxiliarT3 = idTipoDocumentoAuxiliarT3;
    }

    public Long getIdCorrDocumentoAuxiliarT3() {
        return idCorrDocumentoAuxiliarT3;
    }

    public void setIdCorrDocumentoAuxiliarT3(Long idCorrDocumentoAuxiliarT3) {
        this.idCorrDocumentoAuxiliarT3 = idCorrDocumentoAuxiliarT3;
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

    public String getIdTipoDocumentoUsuarioRegistroT() {
        return idTipoDocumentoUsuarioRegistroT;
    }

    public void setIdTipoDocumentoUsuarioRegistroT(String idTipoDocumentoUsuarioRegistroT) {
        this.idTipoDocumentoUsuarioRegistroT = idTipoDocumentoUsuarioRegistroT;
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

    public Integer getNumeroVisita() {
        return numeroVisita;
    }

    public void setNumeroVisita(Integer numeroVisita) {
        this.numeroVisita = numeroVisita;
    }

    public Boolean getFlagNotificacionSede() {
        return flagNotificacionSede;
    }

    public void setFlagNotificacionSede(Boolean flagNotificacionSede) {
        this.flagNotificacionSede = flagNotificacionSede;
    }

    public Boolean getFlagPredioDesocupado() {
        return flagPredioDesocupado;
    }

    public void setFlagPredioDesocupado(Boolean flagPredioDesocupado) {
        this.flagPredioDesocupado = flagPredioDesocupado;
    }

    public Boolean getFlagPredioEquivocado() {
        return flagPredioEquivocado;
    }

    public void setFlagPredioEquivocado(Boolean flagPredioEquivocado) {
        this.flagPredioEquivocado = flagPredioEquivocado;
    }

    public Boolean getFlagPredioInexistente() {
        return flagPredioInexistente;
    }

    public void setFlagPredioInexistente(Boolean flagPredioInexistente) {
        this.flagPredioInexistente = flagPredioInexistente;
    }    
    
    public Date getFechaNotificacion() {
        return fechaNotificacion;
    }

    public void setFechaNotificacion(Date fechaNotificacion) {
        this.fechaNotificacion = fechaNotificacion;
    }

    public String getIdTipoDocumentoUsuarioNotificacionT() {
        return idTipoDocumentoUsuarioNotificacionT;
    }

    public void setIdTipoDocumentoUsuarioNotificacionT(String idTipoDocumentoUsuarioNotificacionT) {
        this.idTipoDocumentoUsuarioNotificacionT = idTipoDocumentoUsuarioNotificacionT;
    }
    
    public String getIdUsuarioNotificacion() {
        return idUsuarioNotificacion;
    }

    public void setIdUsuarioNotificacion(String idUsuarioNotificacion) {
        this.idUsuarioNotificacion = idUsuarioNotificacion;
    }

    public String getNombreUsuarioNotificacion() {
        return nombreUsuarioNotificacion;
    }

    public void setNombreUsuarioNotificacion(String nombreUsuarioNotificacion) {
        this.nombreUsuarioNotificacion = nombreUsuarioNotificacion;
    }

    public String getIdTipoEntregaNotificacionT() {
        return idTipoEntregaNotificacionT;
    }

    public void setIdTipoEntregaNotificacionT(String idTipoEntregaNotificacionT) {
        this.idTipoEntregaNotificacionT = idTipoEntregaNotificacionT;
    }

    public String getIdTipoFiliacionT() {
        return idTipoFiliacionT;
    }

    public void setIdTipoFiliacionT(String idTipoFiliacionT) {
        this.idTipoFiliacionT = idTipoFiliacionT;
    }

    public String getDesTipoFiliacionT() {
        return desTipoFiliacionT;
    }

    public void setDesTipoFiliacionT(String desTipoFiliacionT) {
        this.desTipoFiliacionT = desTipoFiliacionT;
    }

    public String getIdTipoDocumentoClienteRecepcionNotificacionT() {
        return idTipoDocumentoClienteRecepcionNotificacionT;
    }

    public void setIdTipoDocumentoClienteRecepcionNotificacionT(String idTipoDocumentoClienteRecepcionNotificacionT) {
        this.idTipoDocumentoClienteRecepcionNotificacionT = idTipoDocumentoClienteRecepcionNotificacionT;
    }
    
    public String getIdClienteRecepcionNotificacion() {
        return idClienteRecepcionNotificacion;
    }
    
    public void setIdClienteRecepcionNotificacion(String idClienteRecepcionNotificacion) {
        this.idClienteRecepcionNotificacion = idClienteRecepcionNotificacion;
    }

    public String getNombreClienteRecepcionNotificacion() {
        return nombreClienteRecepcionNotificacion;
    }

    public void setNombreClienteRecepcionNotificacion(String nombreClienteRecepcionNotificacion) {
        this.nombreClienteRecepcionNotificacion = nombreClienteRecepcionNotificacion;
    }

    public String getNumeroCedulaNotificacion() {
        return numeroCedulaNotificacion;
    }

    public void setNumeroCedulaNotificacion(String numeroCedulaNotificacion) {
        this.numeroCedulaNotificacion = numeroCedulaNotificacion;
    }

    public String getObservacionNotificacion() {
        return observacionNotificacion;
    }

    public void setObservacionNotificacion(String observacionNotificacion) {
        this.observacionNotificacion = observacionNotificacion;
    }

    public String getCaracteristicasFachada() {
        return caracteristicasFachada;
    }

    public void setCaracteristicasFachada(String caracteristicasFachada) {
        this.caracteristicasFachada = caracteristicasFachada;
    }

    public String getNumeroSuministroEnergiaElectrica() {
        return numeroSuministroEnergiaElectrica;
    }

    public void setNumeroSuministroEnergiaElectrica(String numeroSuministroEnergiaElectrica) {
        this.numeroSuministroEnergiaElectrica = numeroSuministroEnergiaElectrica;
    }

    public Integer getIdPeriodoMes() {
        return idPeriodoMes;
    }

    public void setIdPeriodoMes(Integer idPeriodoMes) {
        this.idPeriodoMes = idPeriodoMes;
    }

    public Integer getIdPeriodoAnio() {
        return idPeriodoAnio;
    }

    public void setIdPeriodoAnio(Integer idPeriodoAnio) {
        this.idPeriodoAnio = idPeriodoAnio;
    }

    public Long getNumInscripcion() {
        return numInscripcion;
    }

    public void setNumInscripcion(Long numInscripcion) {
        this.numInscripcion = numInscripcion;
    }

    public Date getFechaProgramada() {
        return fechaProgramada;
    }

    public void setFechaProgramada(Date fechaProgramada) {
        this.fechaProgramada = fechaProgramada;
    }
    /*
    public TbReclamosResoluciones getTbReclamosResoluciones() {
        return tbReclamosResoluciones;
    }
    
    public void setTbReclamosResoluciones(TbReclamosResoluciones tbReclamosResoluciones) {
        this.tbReclamosResoluciones = tbReclamosResoluciones;
    }

    public TbNegociacion getTbNegociacion() {
        return TbNegociacion;
    }

    public void setTbNegociacion(TbNegociacion TbNegociacion) {
        this.TbNegociacion = TbNegociacion;
    }
    */
    @Override
    public int hashCode() {
        int hash = 0;
        hash += (idCorrNotificacion != null ? idCorrNotificacion.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof TbNotificacion)) {
            return false;
        }
        TbNotificacion other = (TbNotificacion) object;
        if ((this.idCorrNotificacion == null && other.idCorrNotificacion != null) || (this.idCorrNotificacion != null && !this.idCorrNotificacion.equals(other.idCorrNotificacion))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "entidades.TbNotificacion[ idCorrNotificacion=" + idCorrNotificacion + " ]";
    }

}
