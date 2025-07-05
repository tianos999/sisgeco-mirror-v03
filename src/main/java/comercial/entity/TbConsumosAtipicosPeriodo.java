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
 * @author LuisGabriel
 */
@Entity
@Table(name = "tb_consumos_atipicos_periodo")
@XmlRootElement
@NamedQueries({
    @NamedQuery(name = "TbConsumosAtipicosPeriodo.findAll", query = "SELECT t FROM TbConsumosAtipicosPeriodo t"),
    @NamedQuery(name = "TbConsumosAtipicosPeriodo.findByIdCorrConsumosAtipicosPeriodo", query = "SELECT t FROM TbConsumosAtipicosPeriodo t WHERE t.idCorrConsumosAtipicosPeriodo = :idCorrConsumosAtipicosPeriodo"),
    @NamedQuery(name = "TbConsumosAtipicosPeriodo.findByIdPeriodoAnio", query = "SELECT t FROM TbConsumosAtipicosPeriodo t WHERE t.idPeriodoAnio = :idPeriodoAnio"),
    @NamedQuery(name = "TbConsumosAtipicosPeriodo.findByIdPeriodoMes", query = "SELECT t FROM TbConsumosAtipicosPeriodo t WHERE t.idPeriodoMes = :idPeriodoMes"),
    @NamedQuery(name = "TbConsumosAtipicosPeriodo.findByIdProvincia", query = "SELECT t FROM TbConsumosAtipicosPeriodo t WHERE t.idProvincia = :idProvincia"),
    @NamedQuery(name = "TbConsumosAtipicosPeriodo.findByIdDistrito", query = "SELECT t FROM TbConsumosAtipicosPeriodo t WHERE t.idDistrito = :idDistrito"),
    @NamedQuery(name = "TbConsumosAtipicosPeriodo.findByIdCiclo", query = "SELECT t FROM TbConsumosAtipicosPeriodo t WHERE t.idCiclo = :idCiclo"),
    @NamedQuery(name = "TbConsumosAtipicosPeriodo.findByIdSector", query = "SELECT t FROM TbConsumosAtipicosPeriodo t WHERE t.idSector = :idSector"),
    @NamedQuery(name = "TbConsumosAtipicosPeriodo.findByNumInscripcion", query = "SELECT t FROM TbConsumosAtipicosPeriodo t WHERE t.numInscripcion = :numInscripcion"),
    @NamedQuery(name = "TbConsumosAtipicosPeriodo.findByLecturaPrimera", query = "SELECT t FROM TbConsumosAtipicosPeriodo t WHERE t.lecturaPrimera = :lecturaPrimera"),
    @NamedQuery(name = "TbConsumosAtipicosPeriodo.findByIdLecturaTipoCriticaT", query = "SELECT t FROM TbConsumosAtipicosPeriodo t WHERE t.idLecturaTipoCriticaT = :idLecturaTipoCriticaT"),
    @NamedQuery(name = "TbConsumosAtipicosPeriodo.findByIdCategoriaPrincipal", query = "SELECT t FROM TbConsumosAtipicosPeriodo t WHERE t.idCategoriaPrincipal = :idCategoriaPrincipal"),
    @NamedQuery(name = "TbConsumosAtipicosPeriodo.findByLecturaFinal", query = "SELECT t FROM TbConsumosAtipicosPeriodo t WHERE t.lecturaFinal = :lecturaFinal"),
    @NamedQuery(name = "TbConsumosAtipicosPeriodo.findByLecturaAnterior", query = "SELECT t FROM TbConsumosAtipicosPeriodo t WHERE t.lecturaAnterior = :lecturaAnterior"),
    @NamedQuery(name = "TbConsumosAtipicosPeriodo.findByDiferenciaLecturas", query = "SELECT t FROM TbConsumosAtipicosPeriodo t WHERE t.diferenciaLecturas = :diferenciaLecturas"),
    @NamedQuery(name = "TbConsumosAtipicosPeriodo.findByLimite", query = "SELECT t FROM TbConsumosAtipicosPeriodo t WHERE t.limite = :limite"),
    @NamedQuery(name = "TbConsumosAtipicosPeriodo.findByFlagAtipica", query = "SELECT t FROM TbConsumosAtipicosPeriodo t WHERE t.flagAtipica = :flagAtipica"),
    @NamedQuery(name = "TbConsumosAtipicosPeriodo.findByIdUsuarioRegistro", query = "SELECT t FROM TbConsumosAtipicosPeriodo t WHERE t.idUsuarioRegistro = :idUsuarioRegistro"),
    @NamedQuery(name = "TbConsumosAtipicosPeriodo.findByFechaRegistro", query = "SELECT t FROM TbConsumosAtipicosPeriodo t WHERE t.fechaRegistro = :fechaRegistro")})
public class TbConsumosAtipicosPeriodo implements Serializable {

    private static final long serialVersionUID = 1L;
    @Id
    @Basic(optional = false)
    @Column(name = "id_corr_consumos_atipicos_periodo")
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "myGeneradorTbConsumosAtipicosPeriodo")
    @SequenceGenerator(name = "myGeneradorTbConsumosAtipicosPeriodo", sequenceName = "tb_consumos_atipicos_periodo_id_corr_consumos_atipicos_peri_seq", allocationSize = 1)
    private Long idCorrConsumosAtipicosPeriodo;
    @Column(name = "id_periodo_anio")
    private Integer idPeriodoAnio;
    @Column(name = "id_periodo_mes")
    private Integer idPeriodoMes;
    @Column(name = "id_provincia")
    private Integer idProvincia;
    @Column(name = "id_distrito")
    private Integer idDistrito;
    @Column(name = "id_ciclo")
    private Integer idCiclo;
    @Column(name = "id_sector")
    private Integer idSector;
    @Column(name = "num_inscripcion")
    private Long numInscripcion;
    @Column(name = "lectura_primera")
    private Integer lecturaPrimera;
    @Column(name = "id_lectura_tipo_critica_t")
    private String idLecturaTipoCriticaT;
    @Column(name = "id_categoria_principal")
    private Integer idCategoriaPrincipal;
    @Column(name = "lectura_final")
    private Integer lecturaFinal;
    @Column(name = "lectura_anterior")
    private Integer lecturaAnterior;
    @Column(name = "diferencia_lecturas")
    private Integer diferenciaLecturas;
    @Column(name = "limite")
    private Integer limite;
    @Column(name = "flag_atipica")
    private Boolean flagAtipica;
    @Column(name = "id_usuario_registro")
    private String idUsuarioRegistro;
    @Column(name = "fecha_registro")
    @Temporal(TemporalType.TIMESTAMP)
    private Date fechaRegistro;
    @Column(name = "fecha_lectura_anterior")
    private Date fechaLecturaAnterior;
    @Column(name = "fecha_lectura_actual_inicial")
    private Date fechaLecturaActualInicial;
    @Column(name = "fecha_lectura_actual_final")
    private Date fechaLecturaActualFinal;
    @Column(name = "id_corr_identificacion")
    private Long idCorrIdentificacion;
    @Column(name = "id_corr_notificacion_inspeccion")
    private Long idCorrNotificacionInspeccion;
    @Column(name = "id_corr_inspeccion_interna")
    private Long idCorrInspeccionInterna;
    @Column(name = "id_corr_inspeccion_externa")
    private Long idCorrInspeccionExterna;
    @Column(name = "id_corr_notificacion_reparacion")
    private Long idCorrNotificacionReparacion;
    @Column(name = "id_corr_inspeccion_interna_reparacion")
    private Long idCorrInspeccionInternaReparacion;
    @Column(name = "id_corr_inspeccion_externa_reparacion")
    private Long idCorrInspeccionExternaReparacion;
    @Column(name = "id_corr_decision")
    private Long idCorrDecision;
    @Column(name = "flag_meses_guardados")
    private Boolean flagMesesGuardados;
    @Column(name = "promedio_guardado")
    private Integer promedioGuardado;
    @Column(name = "flag_cambio_consumo_atipico")
    private Boolean flagCambioConsumoAtipico;
    @Column(name = "fecha_lectura_final_supervision")
    private Date fechaLecturaFinalSupervision;
    @Column(name = "lectura_final_supervision")
    private Integer lecturaFinalSupervision;
    @Column(name = "id_medidor")
    private String idMedidor;

    public TbConsumosAtipicosPeriodo() {
    }

    public TbConsumosAtipicosPeriodo(Long idCorrConsumosAtipicosPeriodo) {
        this.idCorrConsumosAtipicosPeriodo = idCorrConsumosAtipicosPeriodo;
    }

    public Long getIdCorrConsumosAtipicosPeriodo() {
        return idCorrConsumosAtipicosPeriodo;
    }

    public void setIdCorrConsumosAtipicosPeriodo(Long idCorrConsumosAtipicosPeriodo) {
        this.idCorrConsumosAtipicosPeriodo = idCorrConsumosAtipicosPeriodo;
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

    public Integer getIdCiclo() {
        return idCiclo;
    }

    public void setIdCiclo(Integer idCiclo) {
        this.idCiclo = idCiclo;
    }

    public Integer getIdSector() {
        return idSector;
    }

    public void setIdSector(Integer idSector) {
        this.idSector = idSector;
    }

    public Long getNumInscripcion() {
        return numInscripcion;
    }

    public void setNumInscripcion(Long numInscripcion) {
        this.numInscripcion = numInscripcion;
    }

    public Integer getLecturaPrimera() {
        return lecturaPrimera;
    }

    public void setLecturaPrimera(Integer lecturaPrimera) {
        this.lecturaPrimera = lecturaPrimera;
    }

    public String getIdLecturaTipoCriticaT() {
        return idLecturaTipoCriticaT;
    }

    public void setIdLecturaTipoCriticaT(String idLecturaTipoCriticaT) {
        this.idLecturaTipoCriticaT = idLecturaTipoCriticaT;
    }

    public Integer getIdCategoriaPrincipal() {
        return idCategoriaPrincipal;
    }

    public void setIdCategoriaPrincipal(Integer idCategoriaPrincipal) {
        this.idCategoriaPrincipal = idCategoriaPrincipal;
    }

    public Integer getLecturaFinal() {
        return lecturaFinal;
    }

    public void setLecturaFinal(Integer lecturaFinal) {
        this.lecturaFinal = lecturaFinal;
    }

    public Integer getLecturaAnterior() {
        return lecturaAnterior;
    }

    public void setLecturaAnterior(Integer lecturaAnterior) {
        this.lecturaAnterior = lecturaAnterior;
    }

    public Integer getDiferenciaLecturas() {
        return diferenciaLecturas;
    }

    public void setDiferenciaLecturas(Integer diferenciaLecturas) {
        this.diferenciaLecturas = diferenciaLecturas;
    }

    public Integer getLimite() {
        return limite;
    }

    public void setLimite(Integer limite) {
        this.limite = limite;
    }

    public Boolean getFlagAtipica() {
        return flagAtipica;
    }

    public void setFlagAtipica(Boolean flagAtipica) {
        this.flagAtipica = flagAtipica;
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

    public Date getFechaLecturaAnterior() {
        return fechaLecturaAnterior;
    }

    public void setFechaLecturaAnterior(Date fechaLecturaAnterior) {
        this.fechaLecturaAnterior = fechaLecturaAnterior;
    }

    public Date getFechaLecturaActualInicial() {
        return fechaLecturaActualInicial;
    }

    public void setFechaLecturaActualInicial(Date fechaLecturaActualInicial) {
        this.fechaLecturaActualInicial = fechaLecturaActualInicial;
    }

    public Date getFechaLecturaActualFinal() {
        return fechaLecturaActualFinal;
    }

    public void setFechaLecturaActualFinal(Date fechaLecturaActualFinal) {
        this.fechaLecturaActualFinal = fechaLecturaActualFinal;
    }

    public Long getIdCorrIdentificacion() {
        return idCorrIdentificacion;
    }

    public void setIdCorrIdentificacion(Long idCorrIdentificacion) {
        this.idCorrIdentificacion = idCorrIdentificacion;
    }

    public Long getIdCorrNotificacionInspeccion() {
        return idCorrNotificacionInspeccion;
    }

    public void setIdCorrNotificacionInspeccion(Long idCorrNotificacionInspeccion) {
        this.idCorrNotificacionInspeccion = idCorrNotificacionInspeccion;
    }

    public Long getIdCorrInspeccionInterna() {
        return idCorrInspeccionInterna;
    }

    public void setIdCorrInspeccionInterna(Long idCorrInspeccionInterna) {
        this.idCorrInspeccionInterna = idCorrInspeccionInterna;
    }

    public Long getIdCorrInspeccionExterna() {
        return idCorrInspeccionExterna;
    }

    public void setIdCorrInspeccionExterna(Long idCorrInspeccionExterna) {
        this.idCorrInspeccionExterna = idCorrInspeccionExterna;
    }

    public Long getIdCorrNotificacionReparacion() {
        return idCorrNotificacionReparacion;
    }

    public void setIdCorrNotificacionReparacion(Long idCorrNotificacionReparacion) {
        this.idCorrNotificacionReparacion = idCorrNotificacionReparacion;
    }

    public Long getIdCorrInspeccionInternaReparacion() {
        return idCorrInspeccionInternaReparacion;
    }

    public void setIdCorrInspeccionInternaReparacion(Long idCorrInspeccionInternaReparacion) {
        this.idCorrInspeccionInternaReparacion = idCorrInspeccionInternaReparacion;
    }

    public Long getIdCorrInspeccionExternaReparacion() {
        return idCorrInspeccionExternaReparacion;
    }

    public void setIdCorrInspeccionExternaReparacion(Long idCorrInspeccionExternaReparacion) {
        this.idCorrInspeccionExternaReparacion = idCorrInspeccionExternaReparacion;
    }

    public Long getIdCorrDecision() {
        return idCorrDecision;
    }

    public void setIdCorrDecision(Long idCorrDecision) {
        this.idCorrDecision = idCorrDecision;
    }

    public Boolean getFlagMesesGuardados() {
        return flagMesesGuardados;
    }

    public void setFlagMesesGuardados(Boolean flagMesesGuardados) {
        this.flagMesesGuardados = flagMesesGuardados;
    }

    public Integer getPromedioGuardado() {
        return promedioGuardado;
    }

    public void setPromedioGuardado(Integer promedioGuardado) {
        this.promedioGuardado = promedioGuardado;
    }

    public Boolean getFlagCambioConsumoAtipico() {
        return flagCambioConsumoAtipico;
    }

    public void setFlagCambioConsumoAtipico(Boolean flagCambioConsumoAtipico) {
        this.flagCambioConsumoAtipico = flagCambioConsumoAtipico;
    }

    public Date getFechaLecturaFinalSupervision() {
        return fechaLecturaFinalSupervision;
    }

    public void setFechaLecturaFinalSupervision(Date fechaLecturaFinalSupervision) {
        this.fechaLecturaFinalSupervision = fechaLecturaFinalSupervision;
    }

    public Integer getLecturaFinalSupervision() {
        return lecturaFinalSupervision;
    }

    public void setLecturaFinalSupervision(Integer lecturaFinalSupervision) {
        this.lecturaFinalSupervision = lecturaFinalSupervision;
    }

    public String getIdMedidor() {
        return idMedidor;
    }

    public void setIdMedidor(String idMedidor) {
        this.idMedidor = idMedidor;
    }

    @Override
    public int hashCode() {
        int hash = 0;
        hash += (idCorrConsumosAtipicosPeriodo != null ? idCorrConsumosAtipicosPeriodo.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof TbConsumosAtipicosPeriodo)) {
            return false;
        }
        TbConsumosAtipicosPeriodo other = (TbConsumosAtipicosPeriodo) object;
        if ((this.idCorrConsumosAtipicosPeriodo == null && other.idCorrConsumosAtipicosPeriodo != null) || (this.idCorrConsumosAtipicosPeriodo != null && !this.idCorrConsumosAtipicosPeriodo.equals(other.idCorrConsumosAtipicosPeriodo))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "comercial.entity.TbConsumosAtipicosPeriodo[ idCorrConsumosAtipicosPeriodo=" + idCorrConsumosAtipicosPeriodo + " ]";
    }
    
}
