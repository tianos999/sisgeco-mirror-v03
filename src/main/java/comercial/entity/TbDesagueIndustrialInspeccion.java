/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package comercial.entity;

import java.io.Serializable;
import java.math.BigDecimal;
import java.util.Date;
import jakarta.persistence.Basic;
import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.NamedQueries;
import jakarta.persistence.NamedQuery;
import jakarta.persistence.OneToOne;
import jakarta.persistence.SequenceGenerator;
import jakarta.persistence.Table;
import jakarta.persistence.Temporal;
import jakarta.persistence.TemporalType;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import javax.xml.bind.annotation.XmlRootElement;

/**
 *
 * @author luico
 */
@Entity
@Table(name = "tb_desague_industrial_inspeccion")
@XmlRootElement
@NamedQueries({
    @NamedQuery(name = "TbDesagueIndustrialInspeccion.findAll", query = "SELECT t FROM TbDesagueIndustrialInspeccion t"),
    @NamedQuery(name = "TbDesagueIndustrialInspeccion.findByIdCorrDesagueIndustrialInspeccion", query = "SELECT t FROM TbDesagueIndustrialInspeccion t WHERE t.idCorrDesagueIndustrialInspeccion = :idCorrDesagueIndustrialInspeccion"),
    @NamedQuery(name = "TbDesagueIndustrialInspeccion.findByFechaInspeccion", query = "SELECT t FROM TbDesagueIndustrialInspeccion t WHERE t.fechaInspeccion = :fechaInspeccion"),
    @NamedQuery(name = "TbDesagueIndustrialInspeccion.findByHoraInspeccion", query = "SELECT t FROM TbDesagueIndustrialInspeccion t WHERE t.horaInspeccion = :horaInspeccion"),
    @NamedQuery(name = "TbDesagueIndustrialInspeccion.findByNumInscripcion", query = "SELECT t FROM TbDesagueIndustrialInspeccion t WHERE t.numInscripcion = :numInscripcion"),
    @NamedQuery(name = "TbDesagueIndustrialInspeccion.findByDbo", query = "SELECT t FROM TbDesagueIndustrialInspeccion t WHERE t.dbo = :dbo"),
    @NamedQuery(name = "TbDesagueIndustrialInspeccion.findByDqo", query = "SELECT t FROM TbDesagueIndustrialInspeccion t WHERE t.dqo = :dqo"),
    @NamedQuery(name = "TbDesagueIndustrialInspeccion.findBySst", query = "SELECT t FROM TbDesagueIndustrialInspeccion t WHERE t.sst = :sst"),
    @NamedQuery(name = "TbDesagueIndustrialInspeccion.findByAyg", query = "SELECT t FROM TbDesagueIndustrialInspeccion t WHERE t.ayg = :ayg"),
    @NamedQuery(name = "TbDesagueIndustrialInspeccion.findByFechaRegistro", query = "SELECT t FROM TbDesagueIndustrialInspeccion t WHERE t.fechaRegistro = :fechaRegistro"),
    @NamedQuery(name = "TbDesagueIndustrialInspeccion.findByPrueba", query = "SELECT t FROM TbDesagueIndustrialInspeccion t WHERE t.tbUsuarioPotencialUnd = :tbUsuarioPotencialUnd order by t.idCorrDesagueIndustrialInspeccion desc"),

    @NamedQuery(name = "TbDesagueIndustrialInspeccion.findByIdEstadoDesagueIndustrialInspeccionT", query = "SELECT t FROM TbDesagueIndustrialInspeccion t WHERE t.idEstadoDesagueIndustrialInspeccionT = :idEstadoDesagueIndustrialInspeccionT")})
public class TbDesagueIndustrialInspeccion implements Serializable {
    private static final long serialVersionUID = 1L;
    @Id
    @Basic(optional = false)
    @NotNull
    @Column(name = "id_corr_desague_industrial_inspeccion")
    @GeneratedValue(strategy = GenerationType.SEQUENCE,generator="myGeneradorTbDesagueIndustrialInspeccion")
    @SequenceGenerator(name="myGeneradorTbDesagueIndustrialInspeccion", sequenceName="tb_desague_industrial_inspecc_id_corr_desague_industrial_in_seq",allocationSize=1)
    private Long idCorrDesagueIndustrialInspeccion;
    @Basic(optional = false)
    @NotNull
    @Column(name = "fecha_inspeccion") 
    @Temporal(TemporalType.DATE)
    private Date fechaInspeccion;
    @Basic(optional = false)
    @NotNull
    @Column(name = "hora_inspeccion")
    @Temporal(TemporalType.TIME)
    private Date horaInspeccion;
    @Column(name = "fecha_comunicacion_resultados") 
    @Temporal(TemporalType.DATE)
    private Date fecha_comunicacion_resultados;
    @Basic(optional = false)
    @NotNull
    @Column(name = "num_inscripcion")
    private long numInscripcion;
    @Basic(optional = false)
    @NotNull
    @Column(name = "dni_operador")
    private String dniOperador;
    @Basic(optional = false)
    @NotNull
    @Column(name = "nombres_apellidos_operador")
    private String nombresApellidosOperador;
    // @Max(value=?)  @Min(value=?)//if you know range of your decimal fields consider using these annotations to enforce field validation
    @Basic(optional = false)
    @NotNull
    @Column(name = "dbo")
    private BigDecimal dbo;
    @Basic(optional = false)
    @NotNull
    @Column(name = "dqo")
    private BigDecimal dqo;
    @Basic(optional = false)
    @NotNull
    @Column(name = "sst")
    private BigDecimal sst;
    @Basic(optional = false)
    @NotNull
    @Column(name = "ayg")
    private BigDecimal ayg;
    @Basic(optional = false)
    @NotNull
    @Column(name = "fecha_registro")
    @Temporal(TemporalType.TIMESTAMP)
    private Date fechaRegistro;
    @Basic(optional = false)
    @NotNull
    @Size(min = 1, max = 5)
    @Column(name = "id_estado_desague_industrial_inspeccion_t")
    private String idEstadoDesagueIndustrialInspeccionT;
    @Column(name = "usuario_exclusion")
    private String usuarioExclusion;
    @Column(name = "id_motivo_exclusion_t")
    private String idMotivoExclusionT;
    @Column(name = "observacion_exclusion")
    private String observacionExclusion;
    @Column(name = "factor_ajuste_inspeccion")
    private BigDecimal factorAjusteInspeccion;
    @Column(name = "id_tipo_toma_muestra_t")
    private String idTipoTomaMuestraT;
    @Column(name = "factor_ajuste_dbo")
    private BigDecimal factorAjusteDbo;
    @Column(name = "factor_ajuste_dqo")
    private BigDecimal factorAjusteDqo;
    @Column(name = "factor_ajuste_sst")
    private BigDecimal factorAjusteSst;
    @Column(name = "factor_ajuste_ayg")
    private BigDecimal factorAjusteAyg;
    @Column(name = "fecha_baja")
    @Temporal(TemporalType.TIMESTAMP)
    private Date fechaBaja;
    @Column(name = "nombre_operador_inhabilitacion")
    private String nombreOperadorInhabilitacion;
    @Column(name = "laboratorio_acreditado")
    private String laboratorioAcreditado;
    @Column(name = "num_informe_ensayo")
    private String numInformeEnsayo;
    @Column(name = "url_archivo")
    private String urlArchivo;
    @Column(name = "excede_anexo1")
    private Boolean excedeAnexo1;
    @JoinColumn(name = "id_corr_usuario_potencial_und", referencedColumnName = "id_corr_usuario_potencial_und")
    @ManyToOne
    private TbUsuarioPotencialUnd tbUsuarioPotencialUnd;
    @OneToOne(cascade = CascadeType.ALL, mappedBy = "tbDesagueIndustrialInspeccion")
    private TbDesagueIndustrialInspeccionAnexo02 tbDesagueIndustrialInspeccionAnexo02;

    public TbDesagueIndustrialInspeccion() {
    }

    public TbDesagueIndustrialInspeccion(Long idCorrDesagueIndustrialInspeccion) {
        this.idCorrDesagueIndustrialInspeccion = idCorrDesagueIndustrialInspeccion;
    }

    public TbDesagueIndustrialInspeccion(Long idCorrDesagueIndustrialInspeccion, Date fechaInspeccion, Date horaInspeccion, long numInscripcion, BigDecimal dbo, BigDecimal dqo, BigDecimal sst, BigDecimal ayg, Date fechaRegistro, String idEstadoDesagueIndustrialInspeccionT) {
        this.idCorrDesagueIndustrialInspeccion = idCorrDesagueIndustrialInspeccion;
        this.fechaInspeccion = fechaInspeccion;
        this.horaInspeccion = horaInspeccion;
        this.numInscripcion = numInscripcion;
        this.dbo = dbo;
        this.dqo = dqo;
        this.sst = sst;
        this.ayg = ayg;
        this.fechaRegistro = fechaRegistro;
        this.idEstadoDesagueIndustrialInspeccionT = idEstadoDesagueIndustrialInspeccionT;
    }

    public Long getIdCorrDesagueIndustrialInspeccion() {
        return idCorrDesagueIndustrialInspeccion;
    }

    public void setIdCorrDesagueIndustrialInspeccion(Long idCorrDesagueIndustrialInspeccion) {
        this.idCorrDesagueIndustrialInspeccion = idCorrDesagueIndustrialInspeccion;
    }

    public Date getFechaInspeccion() {
        return fechaInspeccion;
    }

    public void setFechaInspeccion(Date fechaInspeccion) {
        this.fechaInspeccion = fechaInspeccion;
    }

    public Date getHoraInspeccion() {
        return horaInspeccion;
    }

    public void setHoraInspeccion(Date horaInspeccion) {
        this.horaInspeccion = horaInspeccion;
    }

    public long getNumInscripcion() {
        return numInscripcion;
    }

    public void setNumInscripcion(long numInscripcion) {
        this.numInscripcion = numInscripcion;
    }

    public BigDecimal getDbo() {
        return dbo;
    }

    public void setDbo(BigDecimal dbo) {
        this.dbo = dbo;
    }

    public BigDecimal getDqo() {
        return dqo;
    }

    public void setDqo(BigDecimal dqo) {
        this.dqo = dqo;
    }

    public BigDecimal getSst() {
        return sst;
    }

    public void setSst(BigDecimal sst) {
        this.sst = sst;
    }

    public BigDecimal getAyg() {
        return ayg;
    }

    public void setAyg(BigDecimal ayg) {
        this.ayg = ayg;
    }

    public Date getFechaRegistro() {
        return fechaRegistro;
    }

    public void setFechaRegistro(Date fechaRegistro) {
        this.fechaRegistro = fechaRegistro;
    }

    public String getIdEstadoDesagueIndustrialInspeccionT() {
        return idEstadoDesagueIndustrialInspeccionT;
    }

    public void setIdEstadoDesagueIndustrialInspeccionT(String idEstadoDesagueIndustrialInspeccionT) {
        this.idEstadoDesagueIndustrialInspeccionT = idEstadoDesagueIndustrialInspeccionT;
    }

    public void setDniOperador(String dni){
        this.dniOperador = dni;
    }
    public String getDniOperador(){
        return dniOperador;
    }
    
    public void setNombresApellidosOperador(String nombres){
        this.nombresApellidosOperador = nombres;
    }
    public String getNombresApellidosOperador(){
        return nombresApellidosOperador;
    }

    public String getUsuarioExclusion() {
        return usuarioExclusion;
    }

    public void setUsuarioExclusion(String usuarioExclusion) {
        this.usuarioExclusion = usuarioExclusion;
    }

    public String getIdMotivoExclusionT() {
        return idMotivoExclusionT;
    }

    public void setIdMotivoExclusionT(String idMotivoExclusionT) {
        this.idMotivoExclusionT = idMotivoExclusionT;
    }

    public String getObservacionExclusion() {
        return observacionExclusion;
    }

    public void setObservacionExclusion(String observacionExclusion) {
        this.observacionExclusion = observacionExclusion;
    }

    public BigDecimal getFactorAjusteInspeccion() {
        return factorAjusteInspeccion;
    }

    public void setFactorAjusteInspeccion(BigDecimal factorAjusteInspeccion) {
        this.factorAjusteInspeccion = factorAjusteInspeccion;
    }
    
    public String getIdTipoTomaMuestraT() {
        return idTipoTomaMuestraT;
    }

    public void setIdTipoTomaMuestraT(String idTipoTomaMuestraT) {
        this.idTipoTomaMuestraT = idTipoTomaMuestraT;
    }
    
    public BigDecimal getFactorAjusteDbo() {
        return factorAjusteDbo;
    }

    public void setFactorAjusteDbo(BigDecimal factorAjusteDbo) {
        this.factorAjusteDbo = factorAjusteDbo;
    }

    public BigDecimal getFactorAjusteDqo() {
        return factorAjusteDqo;
    }

    public void setFactorAjusteDqo(BigDecimal factorAjusteDqo) {
        this.factorAjusteDqo = factorAjusteDqo;
    }

    public BigDecimal getFactorAjusteSst() {
        return factorAjusteSst;
    }

    public void setFactorAjusteSst(BigDecimal factorAjusteSst) {
        this.factorAjusteSst = factorAjusteSst;
    }

    public BigDecimal getFactorAjusteAyg() {
        return factorAjusteAyg;
    }

    public void setFactorAjusteAyg(BigDecimal factorAjusteAyg) {
        this.factorAjusteAyg = factorAjusteAyg;
    }
    
    public TbDesagueIndustrialInspeccionAnexo02 getTbDesagueIndustrialInspeccionAnexo02() {
        return tbDesagueIndustrialInspeccionAnexo02;
    }

    public void setTbDesagueIndustrialInspeccionAnexo02(TbDesagueIndustrialInspeccionAnexo02 tbDesagueIndustrialInspeccionAnexo02) {
        this.tbDesagueIndustrialInspeccionAnexo02 = tbDesagueIndustrialInspeccionAnexo02;
    }

    public Date getFecha_comunicacion_resultados() {
        return fecha_comunicacion_resultados;
    }

    public void setFecha_comunicacion_resultados(Date fecha_comunicacion_resultados) {
        this.fecha_comunicacion_resultados = fecha_comunicacion_resultados;
    }
    
    public Date getFechaBaja() {
        return fechaBaja;
    }

    public void setFechaBaja(Date fechaBaja) {
        this.fechaBaja = fechaBaja;
    }

    public String getNombreOperadorInhabilitacion() {
        return nombreOperadorInhabilitacion;
    }
    public String getLaboratorioAcreditado() {
        return laboratorioAcreditado;
    }

    public void setLaboratorioAcreditado(String laboratorioAcreditado) {
        this.laboratorioAcreditado = laboratorioAcreditado;
    }

    public String getNumInformeEnsayo() {
        return numInformeEnsayo;
    }

    public void setNumInformeEnsayo(String numInformeEnsayo) {
        this.numInformeEnsayo = numInformeEnsayo;
    }
    
    public void setNombreOperadorInhabilitacion(String nombreOperadorInhabilitacion) {
        this.nombreOperadorInhabilitacion = nombreOperadorInhabilitacion;
    }
    
    public String getUrlArchivo() {
        return urlArchivo;
    }

    public void setUrlArchivo(String urlArchivo) {
        this.urlArchivo = urlArchivo;
    }

    public Boolean getExcedeAnexo1() {
        return excedeAnexo1;
    }

    public void setExcedeAnexo1(Boolean excedeAnexo1) {
        this.excedeAnexo1 = excedeAnexo1;
    }
    
    public TbUsuarioPotencialUnd getTbUsuarioPotencialUnd() {
        return tbUsuarioPotencialUnd;
    }

    public void setTbUsuarioPotencialUnd(TbUsuarioPotencialUnd tbUsuarioPotencialUnd) {
        this.tbUsuarioPotencialUnd = tbUsuarioPotencialUnd;
    }
    
    @Override
    public int hashCode() {
        int hash = 0;
        hash += (idCorrDesagueIndustrialInspeccion != null ? idCorrDesagueIndustrialInspeccion.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof TbDesagueIndustrialInspeccion)) {
            return false;
        }
        TbDesagueIndustrialInspeccion other = (TbDesagueIndustrialInspeccion) object;
        if ((this.idCorrDesagueIndustrialInspeccion == null && other.idCorrDesagueIndustrialInspeccion != null) || (this.idCorrDesagueIndustrialInspeccion != null && !this.idCorrDesagueIndustrialInspeccion.equals(other.idCorrDesagueIndustrialInspeccion))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "TbDesagueIndustrialInspeccion{" + "idCorrDesagueIndustrialInspeccion=" + idCorrDesagueIndustrialInspeccion + ", fechaInspeccion=" + fechaInspeccion + ", horaInspeccion=" + horaInspeccion + ", numInscripcion=" + numInscripcion + ", dniOperador=" + dniOperador + ", nombresApellidosOperador=" + nombresApellidosOperador + ", dbo=" + dbo + ", dqo=" + dqo + ", sst=" + sst + ", ayg=" + ayg + ", fechaRegistro=" + fechaRegistro + ", idEstadoDesagueIndustrialInspeccionT=" + idEstadoDesagueIndustrialInspeccionT + '}';
    }       
}
