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
@Table(name = "tb_consumo_atipico_decision")
@XmlRootElement
@NamedQueries({
    @NamedQuery(name = "TbConsumoAtipicoDecision.findAll", query = "SELECT t FROM TbConsumoAtipicoDecision t"),
    @NamedQuery(name = "TbConsumoAtipicoDecision.findByIdCorrConsumoAtipicoDecision", query = "SELECT t FROM TbConsumoAtipicoDecision t WHERE t.idCorrConsumoAtipicoDecision = :idCorrConsumoAtipicoDecision"),
    @NamedQuery(name = "TbConsumoAtipicoDecision.findByIdModalidadFacturacion", query = "SELECT t FROM TbConsumoAtipicoDecision t WHERE t.idModalidadFacturacion = :idModalidadFacturacion"),
    @NamedQuery(name = "TbConsumoAtipicoDecision.findByVolumenFacturado", query = "SELECT t FROM TbConsumoAtipicoDecision t WHERE t.volumenFacturado = :volumenFacturado"),
    @NamedQuery(name = "TbConsumoAtipicoDecision.findByObservaciones", query = "SELECT t FROM TbConsumoAtipicoDecision t WHERE t.observaciones = :observaciones"),
    @NamedQuery(name = "TbConsumoAtipicoDecision.findByIdUsuarioRegistro", query = "SELECT t FROM TbConsumoAtipicoDecision t WHERE t.idUsuarioRegistro = :idUsuarioRegistro"),
    @NamedQuery(name = "TbConsumoAtipicoDecision.findByFechaRegistro", query = "SELECT t FROM TbConsumoAtipicoDecision t WHERE t.fechaRegistro = :fechaRegistro")})
public class TbConsumoAtipicoDecision implements Serializable {

    private static final long serialVersionUID = 1L;
    @Id
    @Basic(optional = false)
    @Column(name = "id_corr_consumo_atipico_decision")
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "myGeneradorTbConsumoAtipicoDecision")
    @SequenceGenerator(name = "myGeneradorTbConsumoAtipicoDecision", sequenceName = "tb_consumo_atipico_decision_id_corr_consumo_atipico_decisio_seq", allocationSize = 1)
    private Long idCorrConsumoAtipicoDecision;
    @Column(name = "id_modalidad_facturacion")
    private String idModalidadFacturacion;
    @Column(name = "volumen_facturado")
    private Integer volumenFacturado;
    @Column(name = "observaciones")
    private String observaciones;
    @Column(name = "id_usuario_registro")
    private String idUsuarioRegistro;
    @Column(name = "fecha_registro")
    @Temporal(TemporalType.TIMESTAMP)
    private Date fechaRegistro;
    @Column(name = "flag_tiene_decision_promedio")
    private Boolean flagTieneDecisionPromedio;
    @Column(name = "id_tipo_decision_calculada")
    private String idTipoDecisionCalculada;
    @Column(name = "id_modalidad_faturacion_calculada")
    private String idModalidadFaturacionCalculada;
    @Column(name = "promedio_consumos_mostrado")
    private Integer promedioConsumosMostrado;
    @Column(name = "diferencia_lecturas_mostrado")
    private Integer diferenciaLecturasMostrado;
    @Column(name = "flag_modificar_modalidad")
    private Boolean flagModificarModalidad;
    @Column(name = "flag_procedimiento_valido")
    private Boolean flagProcedimientoValido;
    @Column(name = "flag_verificacion_lectura")
    private Boolean flagVerificacionLectura;
    @Column(name = "flag_notificacion_inspeccion_interna_externa")
    private Boolean flagNotificacionInspeccionInternaExterna;
    @Column(name = "flag_aviso_notificacion_segunda_visita")
    private Boolean flagAvisoNotificacionSegundaVisita;
    @Column(name = "flag_acta_inspeccion_interna_externa")
    private Boolean flagActaInspeccionInternaExterna;
    @Column(name = "flag_notificacion_reparacion_fugas_no_visibles")
    private Boolean flagNotificacionReparacionFugasNoVisibles;
    @Column(name = "flag_acta_inspeccion_fugas_no_visibles")
    private Boolean flagActaInspeccionFugasNoVisibles;

    public TbConsumoAtipicoDecision() {
    }

    public TbConsumoAtipicoDecision(Long idCorrConsumoAtipicoDecision) {
        this.idCorrConsumoAtipicoDecision = idCorrConsumoAtipicoDecision;
    }

    public Long getIdCorrConsumoAtipicoDecision() {
        return idCorrConsumoAtipicoDecision;
    }

    public void setIdCorrConsumoAtipicoDecision(Long idCorrConsumoAtipicoDecision) {
        this.idCorrConsumoAtipicoDecision = idCorrConsumoAtipicoDecision;
    }

    public String getIdModalidadFacturacion() {
        return idModalidadFacturacion;
    }

    public void setIdModalidadFacturacion(String idModalidadFacturacion) {
        this.idModalidadFacturacion = idModalidadFacturacion;
    }

    public Integer getVolumenFacturado() {
        return volumenFacturado;
    }

    public void setVolumenFacturado(Integer volumenFacturado) {
        this.volumenFacturado = volumenFacturado;
    }

    public String getObservaciones() {
        return observaciones;
    }

    public void setObservaciones(String observaciones) {
        this.observaciones = observaciones;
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

    public Boolean getFlagTieneDecisionPromedio() {
        return flagTieneDecisionPromedio;
    }

    public void setFlagTieneDecisionPromedio(Boolean flagTieneDecisionPromedio) {
        this.flagTieneDecisionPromedio = flagTieneDecisionPromedio;
    }

    public String getIdTipoDecisionCalculada() {
        return idTipoDecisionCalculada;
    }

    public void setIdTipoDecisionCalculada(String idTipoDecisionCalculada) {
        this.idTipoDecisionCalculada = idTipoDecisionCalculada;
    }

    public String getIdModalidadFaturacionCalculada() {
        return idModalidadFaturacionCalculada;
    }

    public void setIdModalidadFaturacionCalculada(String idModalidadFaturacionCalculada) {
        this.idModalidadFaturacionCalculada = idModalidadFaturacionCalculada;
    }

    public Integer getPromedioConsumosMostrado() {
        return promedioConsumosMostrado;
    }

    public void setPromedioConsumosMostrado(Integer promedioConsumosMostrado) {
        this.promedioConsumosMostrado = promedioConsumosMostrado;
    }

    public Integer getDiferenciaLecturasMostrado() {
        return diferenciaLecturasMostrado;
    }

    public void setDiferenciaLecturasMostrado(Integer diferenciaLecturasMostrado) {
        this.diferenciaLecturasMostrado = diferenciaLecturasMostrado;
    }

    public Boolean getFlagModificarModalidad() {
        return flagModificarModalidad;
    }

    public void setFlagModificarModalidad(Boolean flagModificarModalidad) {
        this.flagModificarModalidad = flagModificarModalidad;
    }

    public Boolean getFlagProcedimientoValido() {
        return flagProcedimientoValido;
    }

    public void setFlagProcedimientoValido(Boolean flagProcedimientoValido) {
        this.flagProcedimientoValido = flagProcedimientoValido;
    }

    public Boolean getFlagVerificacionLectura() {
        return flagVerificacionLectura;
    }

    public void setFlagVerificacionLectura(Boolean flagVerificacionLectura) {
        this.flagVerificacionLectura = flagVerificacionLectura;
    }

    public Boolean getFlagNotificacionInspeccionInternaExterna() {
        return flagNotificacionInspeccionInternaExterna;
    }

    public void setFlagNotificacionInspeccionInternaExterna(Boolean flagNotificacionInspeccionInternaExterna) {
        this.flagNotificacionInspeccionInternaExterna = flagNotificacionInspeccionInternaExterna;
    }

    public Boolean getFlagAvisoNotificacionSegundaVisita() {
        return flagAvisoNotificacionSegundaVisita;
    }

    public void setFlagAvisoNotificacionSegundaVisita(Boolean flagAvisoNotificacionSegundaVisita) {
        this.flagAvisoNotificacionSegundaVisita = flagAvisoNotificacionSegundaVisita;
    }

    public Boolean getFlagActaInspeccionInternaExterna() {
        return flagActaInspeccionInternaExterna;
    }

    public void setFlagActaInspeccionInternaExterna(Boolean flagActaInspeccionInternaExterna) {
        this.flagActaInspeccionInternaExterna = flagActaInspeccionInternaExterna;
    }

    public Boolean getFlagNotificacionReparacionFugasNoVisibles() {
        return flagNotificacionReparacionFugasNoVisibles;
    }

    public void setFlagNotificacionReparacionFugasNoVisibles(Boolean flagNotificacionReparacionFugasNoVisibles) {
        this.flagNotificacionReparacionFugasNoVisibles = flagNotificacionReparacionFugasNoVisibles;
    }

    public Boolean getFlagActaInspeccionFugasNoVisibles() {
        return flagActaInspeccionFugasNoVisibles;
    }

    public void setFlagActaInspeccionFugasNoVisibles(Boolean flagActaInspeccionFugasNoVisibles) {
        this.flagActaInspeccionFugasNoVisibles = flagActaInspeccionFugasNoVisibles;
    }

    @Override
    public int hashCode() {
        int hash = 0;
        hash += (idCorrConsumoAtipicoDecision != null ? idCorrConsumoAtipicoDecision.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof TbConsumoAtipicoDecision)) {
            return false;
        }
        TbConsumoAtipicoDecision other = (TbConsumoAtipicoDecision) object;
        if ((this.idCorrConsumoAtipicoDecision == null && other.idCorrConsumoAtipicoDecision != null) || (this.idCorrConsumoAtipicoDecision != null && !this.idCorrConsumoAtipicoDecision.equals(other.idCorrConsumoAtipicoDecision))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "comercial.entity.TbConsumoAtipicoDecision[ idCorrConsumoAtipicoDecision=" + idCorrConsumoAtipicoDecision + " ]";
    }
    
}
