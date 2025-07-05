/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package comercial.entity;

import java.io.Serializable;
import java.util.List;
import java.util.Date;
import jakarta.persistence.Basic;
import jakarta.persistence.CascadeType;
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
 * @author LuisGabriel
 */
@Entity
@Table(name = "tb_identificacion_consumo_atipico")
@XmlRootElement
@NamedQueries({
    @NamedQuery(name = "TbIdentificacionConsumoAtipico.findAll", query = "SELECT t FROM TbIdentificacionConsumoAtipico t"),
    @NamedQuery(name = "TbIdentificacionConsumoAtipico.findByIdCorrIdentificacionConsumoAtipico", query = "SELECT t FROM TbIdentificacionConsumoAtipico t WHERE t.idCorrIdentificacionConsumoAtipico = :idCorrIdentificacionConsumoAtipico"),
    @NamedQuery(name = "TbIdentificacionConsumoAtipico.findByIdTipoInformeAtipicoT", query = "SELECT t FROM TbIdentificacionConsumoAtipico t WHERE t.idTipoInformeAtipicoT = :idTipoInformeAtipicoT"),
    @NamedQuery(name = "TbIdentificacionConsumoAtipico.findByIdAreaResponsableT", query = "SELECT t FROM TbIdentificacionConsumoAtipico t WHERE t.idAreaResponsableT = :idAreaResponsableT"),
    @NamedQuery(name = "TbIdentificacionConsumoAtipico.findByIdPeriodoMes", query = "SELECT t FROM TbIdentificacionConsumoAtipico t WHERE t.idPeriodoMes = :idPeriodoMes"),
    @NamedQuery(name = "TbIdentificacionConsumoAtipico.findByIdPeriodoAnio", query = "SELECT t FROM TbIdentificacionConsumoAtipico t WHERE t.idPeriodoAnio = :idPeriodoAnio"),
    @NamedQuery(name = "TbIdentificacionConsumoAtipico.findByUnidadesDomestica1", query = "SELECT t FROM TbIdentificacionConsumoAtipico t WHERE t.unidadesDomestica1 = :unidadesDomestica1"),
    @NamedQuery(name = "TbIdentificacionConsumoAtipico.findByUnidadesDomestica2", query = "SELECT t FROM TbIdentificacionConsumoAtipico t WHERE t.unidadesDomestica2 = :unidadesDomestica2"),
    @NamedQuery(name = "TbIdentificacionConsumoAtipico.findByUnidadesComerciales", query = "SELECT t FROM TbIdentificacionConsumoAtipico t WHERE t.unidadesComerciales = :unidadesComerciales"),
    @NamedQuery(name = "TbIdentificacionConsumoAtipico.findByUnidadesIndustrial", query = "SELECT t FROM TbIdentificacionConsumoAtipico t WHERE t.unidadesIndustrial = :unidadesIndustrial"),
    @NamedQuery(name = "TbIdentificacionConsumoAtipico.findByUnidadesEstatal", query = "SELECT t FROM TbIdentificacionConsumoAtipico t WHERE t.unidadesEstatal = :unidadesEstatal"),
    @NamedQuery(name = "TbIdentificacionConsumoAtipico.findByUnidadesSocial", query = "SELECT t FROM TbIdentificacionConsumoAtipico t WHERE t.unidadesSocial = :unidadesSocial"),
    @NamedQuery(name = "TbIdentificacionConsumoAtipico.findByPromedioValido", query = "SELECT t FROM TbIdentificacionConsumoAtipico t WHERE t.promedioValido = :promedioValido"),
    @NamedQuery(name = "TbIdentificacionConsumoAtipico.findBySumaConsumoAsignado", query = "SELECT t FROM TbIdentificacionConsumoAtipico t WHERE t.sumaConsumoAsignado = :sumaConsumoAsignado"),
    @NamedQuery(name = "TbIdentificacionConsumoAtipico.findByObservaciones", query = "SELECT t FROM TbIdentificacionConsumoAtipico t WHERE t.observaciones = :observaciones"),
    @NamedQuery(name = "TbIdentificacionConsumoAtipico.findByFechaDeterminacionConsumoAtipico", query = "SELECT t FROM TbIdentificacionConsumoAtipico t WHERE t.fechaDeterminacionConsumoAtipico = :fechaDeterminacionConsumoAtipico"),
    @NamedQuery(name = "TbIdentificacionConsumoAtipico.findByFechaVerificacionConsumoAtipico", query = "SELECT t FROM TbIdentificacionConsumoAtipico t WHERE t.fechaVerificacionConsumoAtipico = :fechaVerificacionConsumoAtipico"),
    @NamedQuery(name = "TbIdentificacionConsumoAtipico.findByIdConclusionConsumoAtipicoT", query = "SELECT t FROM TbIdentificacionConsumoAtipico t WHERE t.idConclusionConsumoAtipicoT = :idConclusionConsumoAtipicoT"),
    @NamedQuery(name = "TbIdentificacionConsumoAtipico.findByIdUsuarioRegistro", query = "SELECT t FROM TbIdentificacionConsumoAtipico t WHERE t.idUsuarioRegistro = :idUsuarioRegistro"),
    @NamedQuery(name = "TbIdentificacionConsumoAtipico.findByFechaRegistro", query = "SELECT t FROM TbIdentificacionConsumoAtipico t WHERE t.fechaRegistro = :fechaRegistro")})
public class TbIdentificacionConsumoAtipico implements Serializable {

    private static final long serialVersionUID = 1L;
    @Id
    @Basic(optional = false)
    @Column(name = "id_corr_identificacion_consumo_atipico")
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "myGeneradorTbIdentificacionConsumoAtipico")
    @SequenceGenerator(name = "myGeneradorTbIdentificacionConsumoAtipico", sequenceName = "tb_identificacion_consumo_ati_id_corr_identificacion_consum_seq", allocationSize = 1)
    private Long idCorrIdentificacionConsumoAtipico;
    @Column(name = "id_tipo_informe_atipico_t")
    private String idTipoInformeAtipicoT;
    @Column(name = "id_area_responsable_t")
    private String idAreaResponsableT;
    @Column(name = "num_inscripcion")
    private Long numInscripcion;
    @Column(name = "id_periodo_mes")
    private int idPeriodoMes;
    @Column(name = "id_periodo_anio")
    private int idPeriodoAnio;
    @Column(name = "unidades_domestica1")
    private Integer unidadesDomestica1;
    @Column(name = "unidades_domestica2")
    private Integer unidadesDomestica2;
    @Column(name = "unidades_comerciales")
    private Integer unidadesComerciales;
    @Column(name = "unidades_industrial")
    private Integer unidadesIndustrial;
    @Column(name = "unidades_estatal")
    private Integer unidadesEstatal;
    @Column(name = "unidades_social")
    private Integer unidadesSocial;
    @Column(name = "promedio_valido")
    private Integer promedioValido;
    @Column(name = "suma_consumo_asignado")
    private Integer sumaConsumoAsignado;
    @Column(name = "observaciones")
    private String observaciones;
    @Column(name = "fecha_determinacion_consumo_atipico")
    @Temporal(TemporalType.DATE)
    private Date fechaDeterminacionConsumoAtipico;
    @Column(name = "fecha_verificacion_consumo_atipico")
    @Temporal(TemporalType.DATE)
    private Date fechaVerificacionConsumoAtipico;
    @Column(name = "id_conclusion_consumo_atipico_t")
    private String idConclusionConsumoAtipicoT;
    @Column(name = "id_usuario_registro")
    private String idUsuarioRegistro;
    @Column(name = "fecha_registro")
    @Temporal(TemporalType.TIMESTAMP)
    private Date fechaRegistro;
    @Column(name = "fecha_verificacion_consumo_atipico_mostrada")
    @Temporal(TemporalType.DATE)
    private Date fechaVerificacionConsumoAtipicoMostrada;
    @Column(name = "lectura_final_levantada_modificada")
    private Integer lecturaFinalLevantadaModificada;
    @Column(name = "lectura_inicial_criticada")
    private Integer lecturaInicialCriticada;
    @Column(name = "lectura_final_levantada")
    private Integer lecturaFinalLevantada;
    @Column(name = "flag_consumo_atipico_inicial")
    private Boolean flagConsumoAtipicoInicial;
    @Column(name = "flag_consumo_atipico_final")
    private Boolean flagConsumoAtipicoFinal;
    @Column(name = "meses_tomados")
    private String mesesTomados;
    @Column(name = "flag_tuvo_mes_procedimiento_valido")
    private Boolean flagTuvoMesProcedimientoValido;
    @Column(name = "mes_procedimiento_valido")
    private String mesProcedimientoValido;
    @OneToMany(cascade = CascadeType.ALL, mappedBy = "idCorrIdentificacionConsumoAtipico")
    private List<TbIdentificacionConsumoAtipicoHistoricoConsumos> tbIdentificacionConsumoAtipicoHistoricoConsumosList;

    public TbIdentificacionConsumoAtipico() {
    }

    public TbIdentificacionConsumoAtipico(Long idCorrIdentificacionConsumoAtipico) {
        this.idCorrIdentificacionConsumoAtipico = idCorrIdentificacionConsumoAtipico;
    }

    public TbIdentificacionConsumoAtipico(Long idCorrIdentificacionConsumoAtipico, String idTipoInformeAtipicoT, String idAreaResponsableT, Long numInscripcion, int idPeriodoMes, int idPeriodoAnio, String idUsuarioRegistro, Date fechaRegistro) {
        this.idCorrIdentificacionConsumoAtipico = idCorrIdentificacionConsumoAtipico;
        this.idTipoInformeAtipicoT = idTipoInformeAtipicoT;
        this.idAreaResponsableT = idAreaResponsableT;
        this.numInscripcion = numInscripcion;
        this.idPeriodoMes = idPeriodoMes;
        this.idPeriodoAnio = idPeriodoAnio;
        this.idUsuarioRegistro = idUsuarioRegistro;
        this.fechaRegistro = fechaRegistro;
    }

    public Long getIdCorrIdentificacionConsumoAtipico() {
        return idCorrIdentificacionConsumoAtipico;
    }

    public void setIdCorrIdentificacionConsumoAtipico(Long idCorrIdentificacionConsumoAtipico) {
        this.idCorrIdentificacionConsumoAtipico = idCorrIdentificacionConsumoAtipico;
    }

    public String getIdTipoInformeAtipicoT() {
        return idTipoInformeAtipicoT;
    }

    public void setIdTipoInformeAtipicoT(String idTipoInformeAtipicoT) {
        this.idTipoInformeAtipicoT = idTipoInformeAtipicoT;
    }

    public String getIdAreaResponsableT() {
        return idAreaResponsableT;
    }

    public void setIdAreaResponsableT(String idAreaResponsableT) {
        this.idAreaResponsableT = idAreaResponsableT;
    }

    public Long getNumInscripcion() {
        return numInscripcion;
    }

    public void setNumInscripcion(Long numInscripcion) {
        this.numInscripcion = numInscripcion;
    }

    public int getIdPeriodoMes() {
        return idPeriodoMes;
    }

    public void setIdPeriodoMes(int idPeriodoMes) {
        this.idPeriodoMes = idPeriodoMes;
    }

    public int getIdPeriodoAnio() {
        return idPeriodoAnio;
    }

    public void setIdPeriodoAnio(int idPeriodoAnio) {
        this.idPeriodoAnio = idPeriodoAnio;
    }

    public Integer getUnidadesDomestica1() {
        return unidadesDomestica1;
    }

    public void setUnidadesDomestica1(Integer unidadesDomestica1) {
        this.unidadesDomestica1 = unidadesDomestica1;
    }

    public Integer getUnidadesDomestica2() {
        return unidadesDomestica2;
    }

    public void setUnidadesDomestica2(Integer unidadesDomestica2) {
        this.unidadesDomestica2 = unidadesDomestica2;
    }

    public Integer getUnidadesComerciales() {
        return unidadesComerciales;
    }

    public void setUnidadesComerciales(Integer unidadesComerciales) {
        this.unidadesComerciales = unidadesComerciales;
    }

    public Integer getUnidadesIndustrial() {
        return unidadesIndustrial;
    }

    public void setUnidadesIndustrial(Integer unidadesIndustrial) {
        this.unidadesIndustrial = unidadesIndustrial;
    }

    public Integer getUnidadesEstatal() {
        return unidadesEstatal;
    }

    public void setUnidadesEstatal(Integer unidadesEstatal) {
        this.unidadesEstatal = unidadesEstatal;
    }

    public Integer getUnidadesSocial() {
        return unidadesSocial;
    }

    public void setUnidadesSocial(Integer unidadesSocial) {
        this.unidadesSocial = unidadesSocial;
    }

    public Integer getPromedioValido() {
        return promedioValido;
    }

    public void setPromedioValido(Integer promedioValido) {
        this.promedioValido = promedioValido;
    }

    public Integer getSumaConsumoAsignado() {
        return sumaConsumoAsignado;
    }

    public void setSumaConsumoAsignado(Integer sumaConsumoAsignado) {
        this.sumaConsumoAsignado = sumaConsumoAsignado;
    }

    public String getObservaciones() {
        return observaciones;
    }

    public void setObservaciones(String observaciones) {
        this.observaciones = observaciones;
    }

    public Date getFechaDeterminacionConsumoAtipico() {
        return fechaDeterminacionConsumoAtipico;
    }

    public void setFechaDeterminacionConsumoAtipico(Date fechaDeterminacionConsumoAtipico) {
        this.fechaDeterminacionConsumoAtipico = fechaDeterminacionConsumoAtipico;
    }

    public Date getFechaVerificacionConsumoAtipico() {
        return fechaVerificacionConsumoAtipico;
    }

    public void setFechaVerificacionConsumoAtipico(Date fechaVerificacionConsumoAtipico) {
        this.fechaVerificacionConsumoAtipico = fechaVerificacionConsumoAtipico;
    }

    public String getIdConclusionConsumoAtipicoT() {
        return idConclusionConsumoAtipicoT;
    }

    public void setIdConclusionConsumoAtipicoT(String idConclusionConsumoAtipicoT) {
        this.idConclusionConsumoAtipicoT = idConclusionConsumoAtipicoT;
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

    public Date getFechaVerificacionConsumoAtipicoMostrada() {
        return fechaVerificacionConsumoAtipicoMostrada;
    }

    public void setFechaVerificacionConsumoAtipicoMostrada(Date fechaVerificacionConsumoAtipicoMostrada) {
        this.fechaVerificacionConsumoAtipicoMostrada = fechaVerificacionConsumoAtipicoMostrada;
    }

    public Integer getLecturaFinalLevantadaModificada() {
        return lecturaFinalLevantadaModificada;
    }

    public void setLecturaFinalLevantadaModificada(Integer lecturaFinalLevantadaModificada) {
        this.lecturaFinalLevantadaModificada = lecturaFinalLevantadaModificada;
    }

    public Integer getLecturaInicialCriticada() {
        return lecturaInicialCriticada;
    }

    public void setLecturaInicialCriticada(Integer lecturaInicialCriticada) {
        this.lecturaInicialCriticada = lecturaInicialCriticada;
    }

    public Integer getLecturaFinalLevantada() {
        return lecturaFinalLevantada;
    }

    public void setLecturaFinalLevantada(Integer lecturaFinalLevantada) {
        this.lecturaFinalLevantada = lecturaFinalLevantada;
    }

    public Boolean getFlagConsumoAtipicoInicial() {
        return flagConsumoAtipicoInicial;
    }

    public void setFlagConsumoAtipicoInicial(Boolean flagConsumoAtipicoInicial) {
        this.flagConsumoAtipicoInicial = flagConsumoAtipicoInicial;
    }

    public Boolean getFlagConsumoAtipicoFinal() {
        return flagConsumoAtipicoFinal;
    }

    public void setFlagConsumoAtipicoFinal(Boolean flagConsumoAtipicoFinal) {
        this.flagConsumoAtipicoFinal = flagConsumoAtipicoFinal;
    }

    public String getMesesTomados() {
        return mesesTomados;
    }

    public void setMesesTomados(String mesesTomados) {
        this.mesesTomados = mesesTomados;
    }

    public Boolean getFlagTuvoMesProcedimientoValido() {
        return flagTuvoMesProcedimientoValido;
    }

    public void setFlagTuvoMesProcedimientoValido(Boolean flagTuvoMesProcedimientoValido) {
        this.flagTuvoMesProcedimientoValido = flagTuvoMesProcedimientoValido;
    }

    public String getMesProcedimientoValido() {
        return mesProcedimientoValido;
    }

    public void setMesProcedimientoValido(String mesProcedimientoValido) {
        this.mesProcedimientoValido = mesProcedimientoValido;
    }

    @XmlTransient
    @JsonIgnore
    public List<TbIdentificacionConsumoAtipicoHistoricoConsumos> getTbIdentificacionConsumoAtipicoHistoricoConsumosList() {
        return tbIdentificacionConsumoAtipicoHistoricoConsumosList;
    }

    public void setTbIdentificacionConsumoAtipicoHistoricoConsumosList(List<TbIdentificacionConsumoAtipicoHistoricoConsumos> tbIdentificacionConsumoAtipicoHistoricoConsumosList) {
        this.tbIdentificacionConsumoAtipicoHistoricoConsumosList = tbIdentificacionConsumoAtipicoHistoricoConsumosList;
    }

    @Override
    public int hashCode() {
        int hash = 0;
        hash += (idCorrIdentificacionConsumoAtipico != null ? idCorrIdentificacionConsumoAtipico.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof TbIdentificacionConsumoAtipico)) {
            return false;
        }
        TbIdentificacionConsumoAtipico other = (TbIdentificacionConsumoAtipico) object;
        if ((this.idCorrIdentificacionConsumoAtipico == null && other.idCorrIdentificacionConsumoAtipico != null) || (this.idCorrIdentificacionConsumoAtipico != null && !this.idCorrIdentificacionConsumoAtipico.equals(other.idCorrIdentificacionConsumoAtipico))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "comercial.entity.TbIdentificacionConsumoAtipico[ idCorrIdentificacionConsumoAtipico=" + idCorrIdentificacionConsumoAtipico + " ]";
    }

}
