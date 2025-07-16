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
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.JoinColumns;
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
 * @author jacosta
 */
@Entity
@Table(name = "tb_accion")
@XmlRootElement
@NamedQueries({
    @NamedQuery(name = "TbAccion.findAll", query = "SELECT t FROM TbAccion t"),
    @NamedQuery(name = "TbAccion.findByIdAccion", query = "SELECT t FROM TbAccion t WHERE t.idAccion = :idAccion"),
    @NamedQuery(name = "TbAccion.findByFechaRegistro", query = "SELECT t FROM TbAccion t WHERE t.fechaRegistro = :fechaRegistro"),
    @NamedQuery(name = "TbAccion.findByIdProvincia", query = "SELECT t FROM TbAccion t WHERE t.idProvincia = :idProvincia"),
    @NamedQuery(name = "TbAccion.findByIdDistrito", query = "SELECT t FROM TbAccion t WHERE t.idDistrito = :idDistrito"),
    @NamedQuery(name = "TbAccion.findByFechaEnvio", query = "SELECT t FROM TbAccion t WHERE t.fechaEnvio = :fechaEnvio"),
    @NamedQuery(name = "TbAccion.findByObservacion", query = "SELECT t FROM TbAccion t WHERE t.observacion = :observacion"),
    @NamedQuery(name = "TbAccion.findByFlagAnulada", query = "SELECT t FROM TbAccion t WHERE t.flagAnulada = :flagAnulada"),
    @NamedQuery(name = "TbAccion.findByFlagIniciativaService", query = "SELECT t FROM TbAccion t WHERE t.flagIniciativaService = :flagIniciativaService"),
    @NamedQuery(name = "TbAccion.findByFlagAprobada", query = "SELECT t FROM TbAccion t WHERE t.flagAprobada = :flagAprobada"),
    @NamedQuery(name = "TbAccion.findByFlagPagada", query = "SELECT t FROM TbAccion t WHERE t.flagPagada = :flagPagada"),
    @NamedQuery(name = "TbAccion.findByIdUsuario", query = "SELECT t FROM TbAccion t WHERE t.idUsuario = :idUsuario"),
    @NamedQuery(name = "TbAccion.findByIdUsuarioAnulacion", query = "SELECT t FROM TbAccion t WHERE t.idUsuarioAnulacion = :idUsuarioAnulacion"),
    @NamedQuery(name = "TbAccion.findByMotivoAnulacion", query = "SELECT t FROM TbAccion t WHERE t.motivoAnulacion = :motivoAnulacion"),
    @NamedQuery(name = "TbAccion.findByCantidad", query = "SELECT t FROM TbAccion t WHERE t.cantidad = :cantidad"),
    @NamedQuery(name = "TbAccion.findByNroProgCorte", query = "SELECT t FROM TbAccion t WHERE t.nroProgCorte = :nroProgCorte"),
    @NamedQuery(name = "TbAccion.findByIdGrupoAccionT", query = "SELECT t FROM TbAccion t WHERE t.idGrupoAccionT = :idGrupoAccionT"),
    @NamedQuery(name = "TbAccion.findByIdCiclo", query = "SELECT t FROM TbAccion t WHERE t.idCiclo = :idCiclo"),
    @NamedQuery(name = "TbAccion.findByIdPeriodoAnio", query = "SELECT t FROM TbAccion t WHERE t.idPeriodoAnio = :idPeriodoAnio"),
    @NamedQuery(name = "TbAccion.findByIdPeriodoMes", query = "SELECT t FROM TbAccion t WHERE t.idPeriodoMes = :idPeriodoMes"),
    @NamedQuery(name = "TbAccion.findByIdUsuarioEnvio", query = "SELECT t FROM TbAccion t WHERE t.idUsuarioEnvio = :idUsuarioEnvio"),
    @NamedQuery(name = "TbAccion.findByFlagPorOcurrencia", query = "SELECT t FROM TbAccion t WHERE t.flagPorOcurrencia = :flagPorOcurrencia"),
    @NamedQuery(name = "TbAccion.findByUndTipoControl", query = "SELECT t FROM TbAccion t WHERE t.tbUsuarioPotencialUnd = :tbUsuarioPotencialUnd and t.tipoControl= :tipoControl")
})
public class TbAccion implements Serializable {
    private static final long serialVersionUID = 1L;
    @Id
    @Basic(optional = false)
    @Column(name = "id_accion")
    @GeneratedValue(strategy = GenerationType.SEQUENCE,generator="myGeneradorTbAccion")
    @SequenceGenerator(name="myGeneradorTbAccion", sequenceName="tb_accion_id_accion_seq",allocationSize=1)
    private Long idAccion;
    @Basic(optional = false)
    @Column(name = "fecha_registro")
    @Temporal(TemporalType.TIMESTAMP)
    private Date fechaRegistro;
    @Basic(optional = false)
    @Column(name = "id_provincia")
    private int idProvincia;
    @Basic(optional = false)
    @Column(name = "id_distrito")
    private int idDistrito;
    @Column(name = "fecha_envio")
    @Temporal(TemporalType.TIMESTAMP)
    private Date fechaEnvio;
    @Column(name = "observacion")
    private String observacion;
    @Basic(optional = false)
    @Column(name = "flag_anulada")
    private boolean flagAnulada;
    @Basic(optional = false)
    @Column(name = "flag_iniciativa_service")
    private boolean flagIniciativaService;    
    @Column(name = "flag_aprobada")
    private Boolean flagAprobada;
    @Basic(optional = false)
    @Column(name = "flag_pagada")
    private boolean flagPagada;
    @Basic(optional = false)
    @Column(name = "id_usuario")
    private String idUsuario;    
    @Column(name = "id_usuario_anulacion")
    private String idUsuarioAnulacion;
    @Column(name = "motivo_anulacion")
    private String motivoAnulacion;
    @Basic(optional = false)
    @Column(name = "cantidad")
    private int cantidad;
    @Column(name = "nro_prog_corte")
    private Long nroProgCorte;
    @Column(name = "id_grupo_accion_t")
    private String idGrupoAccionT;
    @Column(name = "id_ciclo")
    private Integer idCiclo;
    @Column(name = "id_periodo_anio")
    private Integer idPeriodoAnio;
    @Column(name = "id_periodo_mes")
    private Integer idPeriodoMes;
    @Column(name = "id_usuario_envio")
    private String idUsuarioEnvio;
    @Column(name = "flag_por_ocurrencia")
    private Boolean flagPorOcurrencia;
    @Column(name = "id_tipo_service_t")
    private String idTipoServiceT;
    @Column(name = "flag_con_cargo")
    private Boolean flagConCargo;
    @Column(name = "nro_prog_levantamiento")
    private Long nroProgLevantamiento;
    @Column(name = "id_caso_aplicacion_cierre_t")
    private String idCasoAplicacionCierreT;
    @Column(name = "id_caso_aplicacion_levantamiento_t")
    private String idCasoAplicacionLevantamientoT;
    @Column(name = "otro_caso_cierre_simple")
    private String otroCasoCierreSimple;
    @Column(name = "id_tipo_control_t")
    private String tipoControl;
    @JoinColumn(name = "id_corr_usuario_potencial_und", referencedColumnName = "id_corr_usuario_potencial_und")
    @ManyToOne
    private TbUsuarioPotencialUnd tbUsuarioPotencialUnd;
    @OneToOne(cascade = CascadeType.ALL, mappedBy = "tbAccion")
    private TbAccionCliente tbAccionCliente;
    @JoinColumns({
        @JoinColumn(name = "cod_tipo_accion", referencedColumnName = "cod_tipo_accion"),
        @JoinColumn(name = "id_clasificacion_accion_t", referencedColumnName = "id_clasificacion_accion_t"),
        @JoinColumn(name = "id_area_t", referencedColumnName = "id_area_t"),
        @JoinColumn(name = "cod_sistema", referencedColumnName = "cod_sistema")})
    @ManyToOne(optional = false)
    private TbTipoClasificacionAccionArea tbTipoClasificacionAccionArea;
    @OneToOne(cascade = CascadeType.ALL, mappedBy = "tbAccion")
    private TbResultados tbResultados;
    @OneToMany(cascade = CascadeType.ALL, mappedBy = "tbAccion")
    private Collection<TbValorizacion> tbValorizacionCollection;

    public TbAccion() {
    }

    public TbAccion(Long idAccion) {
        this.idAccion = idAccion;
    }

    public TbAccion(Long idAccion, Date fechaRegistro, int idProvincia, int idDistrito, boolean flagAnulada, boolean flagIniciativaService, Boolean flagAprobada, boolean flagPagada, String idUsuario, String idUsuarioAnulacion, String motivoAnulacion, int cantidad) {
        this.idAccion = idAccion;
        this.fechaRegistro = fechaRegistro;
        this.idProvincia = idProvincia;
        this.idDistrito = idDistrito;
        this.flagAnulada = flagAnulada;
        this.flagIniciativaService = flagIniciativaService;
        this.flagAprobada = flagAprobada;
        this.flagPagada = flagPagada;
        this.idUsuario = idUsuario;
        this.idUsuarioAnulacion = idUsuarioAnulacion;
        this.motivoAnulacion = motivoAnulacion;
        this.cantidad = cantidad;
    }

    public Long getIdAccion() {
        return idAccion;
    }

    public void setIdAccion(Long idAccion) {
        this.idAccion = idAccion;
    }

    public Date getFechaRegistro() {
        return fechaRegistro;
    }

    public void setFechaRegistro(Date fechaRegistro) {
        this.fechaRegistro = fechaRegistro;
    }

    public int getIdProvincia() {
        return idProvincia;
    }

    public void setIdProvincia(int idProvincia) {
        this.idProvincia = idProvincia;
    }

    public int getIdDistrito() {
        return idDistrito;
    }

    public void setIdDistrito(int idDistrito) {
        this.idDistrito = idDistrito;
    }

    public Date getFechaEnvio() {
        return fechaEnvio;
    }

    public void setFechaEnvio(Date fechaEnvio) {
        this.fechaEnvio = fechaEnvio;
    }

    public String getObservacion() {
        return observacion;
    }

    public void setObservacion(String observacion) {
        this.observacion = observacion;
    }

    public boolean getFlagAnulada() {
        return flagAnulada;
    }

    public void setFlagAnulada(boolean flagAnulada) {
        this.flagAnulada = flagAnulada;
    }

    public boolean getFlagIniciativaService() {
        return flagIniciativaService;
    }

    public void setFlagIniciativaService(boolean flagIniciativaService) {
        this.flagIniciativaService = flagIniciativaService;
    }

    public Boolean getFlagAprobada() {
        return flagAprobada;
    }

    public void setFlagAprobada(Boolean flagAprobada) {
        this.flagAprobada = flagAprobada;
    }

    public boolean getFlagPagada() {
        return flagPagada;
    }

    public void setFlagPagada(boolean flagPagada) {
        this.flagPagada = flagPagada;
    }

    public String getIdUsuario() {
        return idUsuario;
    }

    public void setIdUsuario(String idUsuario) {
        this.idUsuario = idUsuario;
    }

    public String getIdUsuarioAnulacion() {
        return idUsuarioAnulacion;
    }

    public void setIdUsuarioAnulacion(String idUsuarioAnulacion) {
        this.idUsuarioAnulacion = idUsuarioAnulacion;
    }

    public String getMotivoAnulacion() {
        return motivoAnulacion;
    }

    public void setMotivoAnulacion(String motivoAnulacion) {
        this.motivoAnulacion = motivoAnulacion;
    }

    public int getCantidad() {
        return cantidad;
    }

    public void setCantidad(int cantidad) {
        this.cantidad = cantidad;
    }

    public Long getNroProgCorte() {
        return nroProgCorte;
    }

    public void setNroProgCorte(Long nroProgCorte) {
        this.nroProgCorte = nroProgCorte;
    }

    public String getIdGrupoAccionT() {
        return idGrupoAccionT;
    }

    public void setIdGrupoAccionT(String idGrupoAccionT) {
        this.idGrupoAccionT = idGrupoAccionT;
    }
    
    public Integer getIdCiclo() {
        return idCiclo;
    }

    public void setIdCiclo(Integer idCiclo) {
        this.idCiclo = idCiclo;
    }

    public Integer getIdPeriodoAnio() {
        return idPeriodoAnio;
    }

    public void setIdPeriodoAnio(Integer idPeriodoAnio) {
        this.idPeriodoAnio = idPeriodoAnio;
    }

    public Integer getIdPeriodoMes() {
        return idPeriodoMes;
    }

    public void setIdPeriodoMes(Integer idPeriodoMes) {
        this.idPeriodoMes = idPeriodoMes;
    }

    public String getIdUsuarioEnvio() {
        return idUsuarioEnvio;
    }

    public void setIdUsuarioEnvio(String idUsuarioEnvio) {
        this.idUsuarioEnvio = idUsuarioEnvio;
    }

    public Boolean getFlagPorOcurrencia() {
        return flagPorOcurrencia;
    }

    public void setFlagPorOcurrencia(Boolean flagPorOcurrencia) {
        this.flagPorOcurrencia = flagPorOcurrencia;
    }
    
    public String getIdTipoServiceT() {
        return idTipoServiceT;
    }

    public void setIdTipoServiceT(String idTipoServiceT) {
        this.idTipoServiceT = idTipoServiceT;
    }

    public Boolean getFlagConCargo() {
        return flagConCargo;
    }

    public void setFlagConCargo(Boolean flagConCargo) {
        this.flagConCargo = flagConCargo;
    }
    
    public TbAccionCliente getTbAccionCliente() {
        return tbAccionCliente;
    }

    public void setTbAccionCliente(TbAccionCliente tbAccionCliente) {
        this.tbAccionCliente = tbAccionCliente;
    }

    public TbTipoClasificacionAccionArea getTbTipoClasificacionAccionArea() {
        return tbTipoClasificacionAccionArea;
    }

    public void setTbTipoClasificacionAccionArea(TbTipoClasificacionAccionArea tbTipoClasificacionAccionArea) {
        this.tbTipoClasificacionAccionArea = tbTipoClasificacionAccionArea;
    }

    public TbResultados getTbResultados() {
        return tbResultados;
    }

    public void setTbResultados(TbResultados tbResultados) {
        this.tbResultados = tbResultados;
    }

    @XmlTransient
    public Collection<TbValorizacion> getTbValorizacionCollection() {
        return tbValorizacionCollection;
    }

    public void setTbValorizacionCollection(Collection<TbValorizacion> tbValorizacionCollection) {
        this.tbValorizacionCollection = tbValorizacionCollection;
    }
    public Long getNroProgLevantamiento() {
        return nroProgLevantamiento;
    }

    public void setNroProgLevantamiento(Long nroProgLevantamiento) {
        this.nroProgLevantamiento = nroProgLevantamiento;
    }

    public String getIdCasoAplicacionCierreT() {
        return idCasoAplicacionCierreT;
    }

    public void setIdCasoAplicacionCierreT(String idCasoAplicacionCierreT) {
        this.idCasoAplicacionCierreT = idCasoAplicacionCierreT;
    }

    public String getIdCasoAplicacionLevantamientoT() {
        return idCasoAplicacionLevantamientoT;
    }

    public void setIdCasoAplicacionLevantamientoT(String idCasoAplicacionLevantamientoT) {
        this.idCasoAplicacionLevantamientoT = idCasoAplicacionLevantamientoT;
    }

    public String getOtroCasoCierreSimple() {
        return otroCasoCierreSimple;
    }

    public void setOtroCasoCierreSimple(String otroCasoCierreSimple) {
        this.otroCasoCierreSimple = otroCasoCierreSimple;
    }

    public TbUsuarioPotencialUnd getTbUsuarioPotencialUnd() {
        return tbUsuarioPotencialUnd;
    }

    public void setTbUsuarioPotencialUnd(TbUsuarioPotencialUnd tbUsuarioPotencialUnd) {
        this.tbUsuarioPotencialUnd = tbUsuarioPotencialUnd;
    }

    public String getTipoControl() {
        return tipoControl;
    }

    public void setTipoControl(String tipoControl) {
        this.tipoControl = tipoControl;
    }
    
    @Override
    public int hashCode() {
        int hash = 0;
        hash += (idAccion != null ? idAccion.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof TbAccion)) {
            return false;
        }
        TbAccion other = (TbAccion) object;
        if ((this.idAccion == null && other.idAccion != null) || (this.idAccion != null && !this.idAccion.equals(other.idAccion))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "comercial.entity.TbAccion[ idAccion=" + idAccion + " ]";
    }
    
}
