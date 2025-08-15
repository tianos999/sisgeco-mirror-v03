/*
 * To change this template, choose Tools | Templates and open the template in the editor.
 */
package comercial.entity;

import java.io.Serializable;
import java.util.Collection;
import java.util.Date;
import jakarta.persistence.Basic;
import jakarta.persistence.CascadeType;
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
import jakarta.persistence.OneToMany;
import jakarta.persistence.OneToOne;
import jakarta.persistence.SequenceGenerator;
import jakarta.persistence.Table;
import jakarta.persistence.Temporal;
import jakarta.persistence.TemporalType;
import jakarta.xml.bind.annotation.XmlRootElement;
import jakarta.xml.bind.annotation.XmlTransient;
import org.hibernate.annotations.LazyCollection;
import org.hibernate.annotations.LazyCollectionOption;

/**
 *
 * @author jacosta
 */
@Entity
@Table(name = "tb_factibilidad")
@XmlRootElement
@NamedQueries({
    @NamedQuery(name = "TbFactibilidad.findAll", query = "SELECT t FROM TbFactibilidad t"),
    @NamedQuery(name = "TbFactibilidad.findByNumFactibilidad",
        query = "SELECT t FROM TbFactibilidad t WHERE t.numFactibilidad = :numFactibilidad"),
    @NamedQuery(name = "TbFactibilidad.findByTipoFactibilidad",
        query = "SELECT t FROM TbFactibilidad t WHERE t.tipoFactibilidad = :tipoFactibilidad"),
    @NamedQuery(name = "TbFactibilidad.findByIdCoaguaDiametroT",
        query = "SELECT t FROM TbFactibilidad t WHERE t.idCoaguaDiametroT = :idCoaguaDiametroT"),
    @NamedQuery(name = "TbFactibilidad.findByCoaguaLongitud",
        query = "SELECT t FROM TbFactibilidad t WHERE t.coaguaLongitud = :coaguaLongitud"),
    @NamedQuery(name = "TbFactibilidad.findByCoaguaLongitudSolicitante",
        query = "SELECT t FROM TbFactibilidad t WHERE t.coaguaLongitudSolicitante = :coaguaLongitudSolicitante"),
    @NamedQuery(name = "TbFactibilidad.findByCoaguaProfundidad",
        query = "SELECT t FROM TbFactibilidad t WHERE t.coaguaProfundidad = :coaguaProfundidad"),
    @NamedQuery(name = "TbFactibilidad.findByIdCoaguaTipoTerrenoT",
        query = "SELECT t FROM TbFactibilidad t WHERE t.idCoaguaTipoTerrenoT = :idCoaguaTipoTerrenoT"),
    @NamedQuery(name = "TbFactibilidad.findByIdCodesaDiametroT",
        query = "SELECT t FROM TbFactibilidad t WHERE t.idCodesaDiametroT = :idCodesaDiametroT"),
    @NamedQuery(name = "TbFactibilidad.findByCodesaLongitud",
        query = "SELECT t FROM TbFactibilidad t WHERE t.codesaLongitud = :codesaLongitud"),
    @NamedQuery(name = "TbFactibilidad.findByCodesaLongitudSolicitante",
        query = "SELECT t FROM TbFactibilidad t WHERE t.codesaLongitudSolicitante = :codesaLongitudSolicitante"),
    @NamedQuery(name = "TbFactibilidad.findByCodesaProfundidad",
        query = "SELECT t FROM TbFactibilidad t WHERE t.codesaProfundidad = :codesaProfundidad"),
    @NamedQuery(name = "TbFactibilidad.findByIdCodesaTipoTerrenoT",
        query = "SELECT t FROM TbFactibilidad t WHERE t.idCodesaTipoTerrenoT = :idCodesaTipoTerrenoT"),
    @NamedQuery(name = "TbFactibilidad.findByCoaguaPresionAgua",
        query = "SELECT t FROM TbFactibilidad t WHERE t.coaguaPresionAgua = :coaguaPresionAgua"),
    @NamedQuery(name = "TbFactibilidad.findByCoaguaResultadoFactibilidad",
        query = "SELECT t FROM TbFactibilidad t WHERE t.coaguaResultadoFactibilidad = :coaguaResultadoFactibilidad"),
    @NamedQuery(name = "TbFactibilidad.findByCodesaResultadoFactibilidad",
        query = "SELECT t FROM TbFactibilidad t WHERE t.codesaResultadoFactibilidad = :codesaResultadoFactibilidad"),
    @NamedQuery(name = "TbFactibilidad.findByRazonFactibilidadNegativaAgua",
        query = "SELECT t FROM TbFactibilidad t WHERE t.razonFactibilidadNegativaAgua = :razonFactibilidadNegativaAgua"),
    @NamedQuery(name = "TbFactibilidad.findByObsFactibilidad",
        query = "SELECT t FROM TbFactibilidad t WHERE t.obsFactibilidad = :obsFactibilidad"),
    @NamedQuery(name = "TbFactibilidad.findByIdCoaguaEstadoT",
        query = "SELECT t FROM TbFactibilidad t WHERE t.idCoaguaEstadoT = :idCoaguaEstadoT"),
    @NamedQuery(name = "TbFactibilidad.findByIdCodesaEstadoT",
        query = "SELECT t FROM TbFactibilidad t WHERE t.idCodesaEstadoT = :idCodesaEstadoT"),
    @NamedQuery(name = "TbFactibilidad.findByContinuidadServicio",
        query = "SELECT t FROM TbFactibilidad t WHERE t.continuidadServicio = :continuidadServicio"),
    @NamedQuery(name = "TbFactibilidad.findByFechaProceso",
        query = "SELECT t FROM TbFactibilidad t WHERE t.fechaProceso = :fechaProceso"),
    @NamedQuery(name = "TbFactibilidad.findByIdTipoServicioFactibleT",
        query = "SELECT t FROM TbFactibilidad t WHERE t.idTipoServicioFactibleT = :idTipoServicioFactibleT"),
    @NamedQuery(name = "TbFactibilidad.findByIdDiametroRedConaguaT",
        query = "SELECT t FROM TbFactibilidad t WHERE t.idDiametroRedConaguaT = :idDiametroRedConaguaT"),
    @NamedQuery(name = "TbFactibilidad.findByIdDiametroRedCondesaT",
        query = "SELECT t FROM TbFactibilidad t WHERE t.idDiametroRedCondesaT = :idDiametroRedCondesaT"),
    @NamedQuery(name = "TbFactibilidad.findByDniUsuario",
        query = "SELECT t FROM TbFactibilidad t WHERE t.dniUsuario = :dniUsuario"),
    @NamedQuery(name = "TbFactibilidad.findByNombresUsuario",
        query = "SELECT t FROM TbFactibilidad t WHERE t.nombresUsuario = :nombresUsuario")})
public class TbFactibilidad implements Serializable {

  private static final long serialVersionUID = 1L;
  @Id
  @Basic(optional = false)
  @Column(name = "num_factibilidad")
  @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "myGeneradorTbFactibilidad")
  @SequenceGenerator(name = "myGeneradorTbFactibilidad", sequenceName = "se_tb_factibilidad",
      allocationSize = 1)
  private Long numFactibilidad;
  @Basic(optional = false)
  @Column(name = "tipo_factibilidad")
  private short tipoFactibilidad;
  @Column(name = "id_coagua_diametro_t")
  private String idCoaguaDiametroT;
  // @Max(value=?) @Min(value=?)//if you know range of your decimal fields consider using these
  // annotations to enforce field validation
  @Column(name = "coagua_longitud")
  private Double coaguaLongitud;
  @Column(name = "coagua_longitud_solicitante")
  private Double coaguaLongitudSolicitante;
  @Column(name = "coagua_profundidad")
  private Double coaguaProfundidad;
  @Column(name = "id_coagua_tipo_terreno_t")
  private String idCoaguaTipoTerrenoT;
  @Column(name = "id_codesa_diametro_t")
  private String idCodesaDiametroT;
  @Column(name = "codesa_longitud")
  private Double codesaLongitud;
  @Column(name = "codesa_longitud_solicitante")
  private Double codesaLongitudSolicitante;
  @Column(name = "codesa_profundidad")
  private Double codesaProfundidad;
  @Column(name = "id_codesa_tipo_terreno_t")
  private String idCodesaTipoTerrenoT;
  @Column(name = "coagua_presion_agua")
  private Double coaguaPresionAgua;
  @Basic(optional = false)
  @Column(name = "coagua_resultado_factibilidad")
  private boolean coaguaResultadoFactibilidad;
  @Basic(optional = false)
  @Column(name = "codesa_resultado_factibilidad")
  private boolean codesaResultadoFactibilidad;
  @Column(name = "razon_factibilidad_negativa_agua")
  private String razonFactibilidadNegativaAgua;
  @Column(name = "razon_factibilidad_negativa_desague")
  private String razonFactibilidadNegativaDesague;
  @Column(name = "obs_factibilidad")
  private String obsFactibilidad;
  @Column(name = "id_coagua_estado_t")
  private String idCoaguaEstadoT;
  @Column(name = "id_codesa_estado_t")
  private String idCodesaEstadoT;
  @Column(name = "continuidad_servicio")
  private Integer continuidadServicio;
  @Column(name = "fecha_proceso")
  @Temporal(TemporalType.TIMESTAMP)
  private Date fechaProceso;
  @Column(name = "id_tipo_servicio_factible_t")
  private String idTipoServicioFactibleT;
  @Column(name = "id_origen_conexion_agua_t")
  private String idOrigenConexionAguaT;
  @Column(name = "id_origen_conexion_desa_t")
  private String idOrigenConexionDesaT;
  @Column(name = "id_tipo_desa_t")
  private String idTipoDesaT;
  @Column(name = "id_diametro_red_conagua_t")
  private String idDiametroRedConaguaT;
  @Column(name = "id_diametro_red_condesa_t")
  private String idDiametroRedCondesaT;
  @Column(name = "dni_usuario")
  private String dniUsuario;
  @Column(name = "nombres_usuario")
  private String nombresUsuario;
  @Column(name = "flag_servidumbre")
  private Boolean flagServidumbre;
  @Column(name = "flag_ampliacion_infraestructura")
  private Boolean flagAmpliacionInfraestructura;
  @Column(name = "flag_ampliacion_agua")
  private Boolean flagAmpliacionAgua;
  @Column(name = "monto_ampliacion_agua")
  private Double montoAmpliacionAgua;
  @Column(name = "flag_ampliacion_desague")
  private Boolean flagAmpliacionDesague;
  @Column(name = "monto_ampliacion_desague")
  private Double montoAmpliacionDesague;
  @Column(name = "flag_revision_proyecto")
  private Boolean flagRevisionProyecto;
  @Column(name = "horas_revision_proyecto")
  private Double horasRevisionProyecto;
  @Column(name = "flag_supervision_obra")
  private Boolean flagSupervisionObra;
  @Column(name = "horas_supervision_obra")
  private Double horasSupervisionObra;
  @LazyCollection(LazyCollectionOption.FALSE)
  @OneToMany(cascade = CascadeType.ALL, mappedBy = "tbFactibilidad")
  private Collection<TbFactibilidadMat> tbFactibilidadMatCollection;
  @LazyCollection(LazyCollectionOption.FALSE)
  @OneToMany(mappedBy = "tbFactibilidad")
  private Collection<TbPredio> tbPredioCollection;
  @LazyCollection(LazyCollectionOption.FALSE)
  @OneToMany(mappedBy = "tbFactibilidad")
  private Collection<TbFactibilidadPpto> tbFactibilidadPptoCollection;
  @LazyCollection(LazyCollectionOption.FALSE)
  @OneToMany(mappedBy = "tbFactibilidad")
  private Collection<TbOficioRpta> tbOficioRptaCollection;
  @JoinColumn(name = "num_solicitud", referencedColumnName = "num_solicitud")
  @ManyToOne(fetch = FetchType.LAZY, optional = false)
  private TbSolicitudServicio tbSolicitudServicio;
  @LazyCollection(LazyCollectionOption.FALSE)
  @OneToMany(cascade = CascadeType.ALL, mappedBy = "tbFactibilidad")
  private Collection<TbFactibilidadUu> tbFactibilidadUuCollection;
  @OneToOne(cascade = CascadeType.ALL, mappedBy = "tbFactibilidad")
  private TbFactibilidadDatosTecnicos tbFactibilidadDatosTecnicos;
  @OneToOne(cascade = CascadeType.ALL, mappedBy = "tbFactibilidad")
  private TbFactibilidadEspeciales tbFactibilidadEspeciales;
  @OneToOne(cascade = CascadeType.ALL, mappedBy = "tbFactibilidad")
  private TbFactibilidadPredio tbFactibilidadPredio;
  @Column(name = "flag_anulada")
  private boolean flagAnulada;
  @JoinColumn(name = "id_corr_factibilidad_anulacion_autorizada",
      referencedColumnName = "id_corr_factibilidad_anulacion_autorizada")
  @ManyToOne
  private TbFactibilidadAnulacionAutorizada tbFactibilidadAnulacionAutorizada;
  @Column(name = "flag_datos_gis")
  private Boolean flagDatosGis;

  public TbFactibilidad() {}

  public TbFactibilidad(Long numFactibilidad) {
    this.numFactibilidad = numFactibilidad;
  }

  public TbFactibilidad(Long numFactibilidad, short tipoFactibilidad,
      boolean coaguaResultadoFactibilidad, boolean codesaResultadoFactibilidad) {
    this.numFactibilidad = numFactibilidad;
    this.tipoFactibilidad = tipoFactibilidad;
    this.coaguaResultadoFactibilidad = coaguaResultadoFactibilidad;
    this.codesaResultadoFactibilidad = codesaResultadoFactibilidad;
  }

  public String getIdTipoServicioFactibleT() {
    return idTipoServicioFactibleT;
  }

  public void setIdTipoServicioFactibleT(String idTipoServicioFactibleT) {
    this.idTipoServicioFactibleT = idTipoServicioFactibleT;
  }

  public Long getNumFactibilidad() {
    return numFactibilidad;
  }

  public void setNumFactibilidad(Long numFactibilidad) {
    this.numFactibilidad = numFactibilidad;
  }

  public short getTipoFactibilidad() {
    return tipoFactibilidad;
  }

  public void setTipoFactibilidad(short tipoFactibilidad) {
    this.tipoFactibilidad = tipoFactibilidad;
  }

  public String getIdCoaguaDiametroT() {
    return idCoaguaDiametroT;
  }

  public void setIdCoaguaDiametroT(String idCoaguaDiametroT) {
    this.idCoaguaDiametroT = idCoaguaDiametroT;
  }

  public Double getCoaguaLongitud() {
    return coaguaLongitud;
  }

  public void setCoaguaLongitud(Double coaguaLongitud) {
    this.coaguaLongitud = coaguaLongitud;
  }

  public Double getCoaguaLongitudSolicitante() {
    return coaguaLongitudSolicitante;
  }

  public void setCoaguaLongitudSolicitante(Double coaguaLongitudSolicitante) {
    this.coaguaLongitudSolicitante = coaguaLongitudSolicitante;
  }

  public Double getCoaguaProfundidad() {
    return coaguaProfundidad;
  }

  public void setCoaguaProfundidad(Double coaguaProfundidad) {
    this.coaguaProfundidad = coaguaProfundidad;
  }

  public String getIdCoaguaTipoTerrenoT() {
    return idCoaguaTipoTerrenoT;
  }

  public void setIdCoaguaTipoTerrenoT(String idCoaguaTipoTerrenoT) {
    this.idCoaguaTipoTerrenoT = idCoaguaTipoTerrenoT;
  }

  public String getIdCodesaDiametroT() {
    return idCodesaDiametroT;
  }

  public void setIdCodesaDiametroT(String idCodesaDiametroT) {
    this.idCodesaDiametroT = idCodesaDiametroT;
  }

  public Double getCodesaLongitud() {
    return codesaLongitud;
  }

  public void setCodesaLongitud(Double codesaLongitud) {
    this.codesaLongitud = codesaLongitud;
  }

  public Double getCodesaLongitudSolicitante() {
    return codesaLongitudSolicitante;
  }

  public void setCodesaLongitudSolicitante(Double codesaLongitudSolicitante) {
    this.codesaLongitudSolicitante = codesaLongitudSolicitante;
  }

  public Double getCodesaProfundidad() {
    return codesaProfundidad;
  }

  public void setCodesaProfundidad(Double codesaProfundidad) {
    this.codesaProfundidad = codesaProfundidad;
  }

  public String getIdCodesaTipoTerrenoT() {
    return idCodesaTipoTerrenoT;
  }

  public void setIdCodesaTipoTerrenoT(String idCodesaTipoTerrenoT) {
    this.idCodesaTipoTerrenoT = idCodesaTipoTerrenoT;
  }

  public Double getCoaguaPresionAgua() {
    return coaguaPresionAgua;
  }

  public void setCoaguaPresionAgua(Double coaguaPresionAgua) {
    this.coaguaPresionAgua = coaguaPresionAgua;
  }

  public boolean getCoaguaResultadoFactibilidad() {
    return coaguaResultadoFactibilidad;
  }

  public void setCoaguaResultadoFactibilidad(boolean coaguaResultadoFactibilidad) {
    this.coaguaResultadoFactibilidad = coaguaResultadoFactibilidad;
  }

  public boolean getCodesaResultadoFactibilidad() {
    return codesaResultadoFactibilidad;
  }

  public void setCodesaResultadoFactibilidad(boolean codesaResultadoFactibilidad) {
    this.codesaResultadoFactibilidad = codesaResultadoFactibilidad;
  }

  public String getRazonFactibilidadNegativaAgua() {
    return razonFactibilidadNegativaAgua;
  }

  public void setRazonFactibilidadNegativaAgua(String razonFactibilidadNegativaAgua) {
    this.razonFactibilidadNegativaAgua = razonFactibilidadNegativaAgua;
  }

  public String getRazonFactibilidadNegativaDesague() {
    return razonFactibilidadNegativaDesague;
  }

  public void setRazonFactibilidadNegativaDesague(String razonFactibilidadNegativaDesague) {
    this.razonFactibilidadNegativaDesague = razonFactibilidadNegativaDesague;
  }

  public String getObsFactibilidad() {
    return obsFactibilidad;
  }

  public void setObsFactibilidad(String obsFactibilidad) {
    this.obsFactibilidad = obsFactibilidad;
  }

  public String getIdCoaguaEstadoT() {
    return idCoaguaEstadoT;
  }

  public void setIdCoaguaEstadoT(String idCoaguaEstadoT) {
    this.idCoaguaEstadoT = idCoaguaEstadoT;
  }

  public String getIdCodesaEstadoT() {
    return idCodesaEstadoT;
  }

  public void setIdCodesaEstadoT(String idCodesaEstadoT) {
    this.idCodesaEstadoT = idCodesaEstadoT;
  }

  public Integer getContinuidadServicio() {
    return continuidadServicio;
  }

  public void setContinuidadServicio(Integer continuidadServicio) {
    this.continuidadServicio = continuidadServicio;
  }

  public Date getFechaProceso() {
    return fechaProceso;
  }

  public void setFechaProceso(Date fechaProceso) {
    this.fechaProceso = fechaProceso;
  }

  public String getIdDiametroRedConaguaT() {
    return idDiametroRedConaguaT;
  }

  public void setIdDiametroRedConaguaT(String idDiametroRedConaguaT) {
    this.idDiametroRedConaguaT = idDiametroRedConaguaT;
  }

  public String getIdDiametroRedCondesaT() {
    return idDiametroRedCondesaT;
  }

  public void setIdDiametroRedCondesaT(String idDiametroRedCondesaT) {
    this.idDiametroRedCondesaT = idDiametroRedCondesaT;
  }

  public TbFactibilidadDatosTecnicos getTbFactibilidadDatosTecnicos() {
    return tbFactibilidadDatosTecnicos;
  }

  public void setTbFactibilidadDatosTecnicos(
      TbFactibilidadDatosTecnicos tbFactibilidadDatosTecnicos) {
    this.tbFactibilidadDatosTecnicos = tbFactibilidadDatosTecnicos;
  }

  public TbFactibilidadEspeciales getTbFactibilidadEspeciales() {
    return tbFactibilidadEspeciales;
  }

  public void setTbFactibilidadEspeciales(TbFactibilidadEspeciales tbFactibilidadEspeciales) {
    this.tbFactibilidadEspeciales = tbFactibilidadEspeciales;
  }

  @XmlTransient
  public Collection<TbFactibilidadMat> getTbFactibilidadMatCollection() {
    return tbFactibilidadMatCollection;
  }

  public void setTbFactibilidadMatCollection(
      Collection<TbFactibilidadMat> tbFactibilidadMatCollection) {
    this.tbFactibilidadMatCollection = tbFactibilidadMatCollection;
  }

  @XmlTransient
  public Collection<TbPredio> getTbPredioCollection() {
    return tbPredioCollection;
  }

  public void setTbPredioCollection(Collection<TbPredio> tbPredioCollection) {
    this.tbPredioCollection = tbPredioCollection;
  }

  @XmlTransient
  public Collection<TbFactibilidadPpto> getTbFactibilidadPptoCollection() {
    return tbFactibilidadPptoCollection;
  }

  public void setTbFactibilidadPptoCollection(
      Collection<TbFactibilidadPpto> tbFactibilidadPptoCollection) {
    this.tbFactibilidadPptoCollection = tbFactibilidadPptoCollection;
  }

  @XmlTransient
  public Collection<TbOficioRpta> getTbOficioRptaCollection() {
    return tbOficioRptaCollection;
  }

  public void setTbOficioRptaCollection(Collection<TbOficioRpta> tbOficioRptaCollection) {
    this.tbOficioRptaCollection = tbOficioRptaCollection;
  }

  public TbSolicitudServicio getTbSolicitudServicio() {
    return tbSolicitudServicio;
  }

  public void setTbSolicitudServicio(TbSolicitudServicio tbSolicitudServicio) {
    this.tbSolicitudServicio = tbSolicitudServicio;
  }

  @XmlTransient
  public Collection<TbFactibilidadUu> getTbFactibilidadUuCollection() {
    return tbFactibilidadUuCollection;
  }

  public void setTbFactibilidadUuCollection(
      Collection<TbFactibilidadUu> tbFactibilidadUuCollection) {
    this.tbFactibilidadUuCollection = tbFactibilidadUuCollection;
  }

  public void setIdOrigenConexionAguaT(String idOrigenConexionAguaT) {
    this.idOrigenConexionAguaT = idOrigenConexionAguaT;
  }

  public void setIdOrigenConexionDesaT(String idOrigenConexionDesaT) {
    this.idOrigenConexionDesaT = idOrigenConexionDesaT;
  }

  public void setIdTipoDesaT(String idTipoDesaT) {
    this.idTipoDesaT = idTipoDesaT;
  }

  public String getIdOrigenConexionAguaT() {
    return idOrigenConexionAguaT;
  }

  public String getIdOrigenConexionDesaT() {
    return idOrigenConexionDesaT;
  }

  public String getIdTipoDesaT() {
    return idTipoDesaT;
  }

  public String getDniUsuario() {
    return dniUsuario;
  }

  public void setDniUsuario(String dniUsuario) {
    this.dniUsuario = dniUsuario;
  }

  public String getNombresUsuario() {
    return nombresUsuario;
  }

  public void setNombresUsuario(String nombresUsuario) {
    this.nombresUsuario = nombresUsuario;
  }

  public boolean getFlagAnulada() {
    return flagAnulada;
  }

  public void setFlagAnulada(boolean flagAnulada) {
    this.flagAnulada = flagAnulada;
  }

  public TbFactibilidadAnulacionAutorizada getTbFactibilidadAnulacionAutorizada() {
    return tbFactibilidadAnulacionAutorizada;
  }

  public void setTbFactibilidadAnulacionAutorizada(
      TbFactibilidadAnulacionAutorizada tbFactibilidadAnulacionAutorizada) {
    this.tbFactibilidadAnulacionAutorizada = tbFactibilidadAnulacionAutorizada;
  }

  public Boolean getFlagDatosGis() {
    return flagDatosGis;
  }

  public void setFlagDatosGis(Boolean flagDatosGis) {
    this.flagDatosGis = flagDatosGis;
  }

  @Override
  public int hashCode() {
    int hash = 0;
    hash += (numFactibilidad != null ? numFactibilidad.hashCode() : 0);
    return hash;
  }

  public Boolean getFlagServidumbre() {
    return flagServidumbre;
  }

  public void setFlagServidumbre(Boolean flagServidumbre) {
    this.flagServidumbre = flagServidumbre;
  }

  public Boolean getFlagAmpliacionInfraestructura() {
    return flagAmpliacionInfraestructura;
  }

  public void setFlagAmpliacionInfraestructura(Boolean flagAmpliacionInfraestructura) {
    this.flagAmpliacionInfraestructura = flagAmpliacionInfraestructura;
  }

  public Boolean getFlagRevisionProyecto() {
    return flagRevisionProyecto;
  }

  public void setFlagRevisionProyecto(Boolean flagRevisionProyecto) {
    this.flagRevisionProyecto = flagRevisionProyecto;
  }

  public Boolean getFlagSupervisionObra() {
    return flagSupervisionObra;
  }

  public void setFlagSupervisionObra(Boolean flagSupervisionObra) {
    this.flagSupervisionObra = flagSupervisionObra;
  }

  public Double getHorasSupervisionObra() {
    return horasSupervisionObra;
  }

  public void setHorasSupervisionObra(Double horasSupervisionObra) {
    this.horasSupervisionObra = horasSupervisionObra;
  }

  public Double getHorasRevisionProyecto() {
    return horasRevisionProyecto;
  }

  public void setHorasRevisionProyecto(Double horasRevisionProyecto) {
    this.horasRevisionProyecto = horasRevisionProyecto;
  }

  public Boolean getFlagAmpliacionAgua() {
    return flagAmpliacionAgua;
  }

  public void setFlagAmpliacionAgua(Boolean flagAmpliacionAgua) {
    this.flagAmpliacionAgua = flagAmpliacionAgua;
  }

  public Double getMontoAmpliacionAgua() {
    return montoAmpliacionAgua;
  }

  public void setMontoAmpliacionAgua(Double montoAmpliacionAgua) {
    this.montoAmpliacionAgua = montoAmpliacionAgua;
  }

  public Boolean getFlagAmpliacionDesague() {
    return flagAmpliacionDesague;
  }

  public void setFlagAmpliacionDesague(Boolean flagAmpliacionDesague) {
    this.flagAmpliacionDesague = flagAmpliacionDesague;
  }

  public Double getMontoAmpliacionDesague() {
    return montoAmpliacionDesague;
  }

  public void setMontoAmpliacionDesague(Double montoAmpliacionDesague) {
    this.montoAmpliacionDesague = montoAmpliacionDesague;
  }

  public TbFactibilidadPredio getTbFactibilidadPredio() {
    return tbFactibilidadPredio;
  }

  public void setTbFactibilidadPredio(TbFactibilidadPredio tbFactibilidadPredio) {
    this.tbFactibilidadPredio = tbFactibilidadPredio;
  }


  @Override
  public boolean equals(Object object) {
    // TODO: Warning - this method won't work in the case the id fields are not set
    if (!(object instanceof TbFactibilidad)) {
      return false;
    }
    TbFactibilidad other = (TbFactibilidad) object;
    if ((this.numFactibilidad == null && other.numFactibilidad != null)
        || (this.numFactibilidad != null && !this.numFactibilidad.equals(other.numFactibilidad))) {
      return false;
    }
    return true;
  }

  @Override
  public String toString() {
    return "TbFactibilidad{" + "numFactibilidad=" + numFactibilidad;// + ", tipoFactibilidad=" +
                                                                    // tipoFactibilidad + ",
                                                                    // idCoaguaDiametroT=" +
                                                                    // idCoaguaDiametroT + ",
                                                                    // coaguaLongitud=" +
                                                                    // coaguaLongitud + ",
                                                                    // coaguaLongitudSolicitante=" +
                                                                    // coaguaLongitudSolicitante +
                                                                    // ", coaguaProfundidad=" +
                                                                    // coaguaProfundidad + ",
                                                                    // idCoaguaTipoTerrenoT=" +
                                                                    // idCoaguaTipoTerrenoT + ",
                                                                    // idCodesaDiametroT=" +
                                                                    // idCodesaDiametroT + ",
                                                                    // codesaLongitud=" +
                                                                    // codesaLongitud + ",
                                                                    // codesaLongitudSolicitante=" +
                                                                    // codesaLongitudSolicitante +
                                                                    // ", codesaProfundidad=" +
                                                                    // codesaProfundidad + ",
                                                                    // idCodesaTipoTerrenoT=" +
                                                                    // idCodesaTipoTerrenoT + ",
                                                                    // coaguaPresionAgua=" +
                                                                    // coaguaPresionAgua + ",
                                                                    // coaguaResultadoFactibilidad="
                                                                    // + coaguaResultadoFactibilidad
                                                                    // + ",
                                                                    // codesaResultadoFactibilidad="
                                                                    // + codesaResultadoFactibilidad
                                                                    // + ",
                                                                    // razonFactibilidadNegativaAgua="
                                                                    // +
                                                                    // razonFactibilidadNegativaAgua
                                                                    // + ",
                                                                    // razonFactibilidadNegativaDesague="
                                                                    // +
                                                                    // razonFactibilidadNegativaDesague
                                                                    // + ", obsFactibilidad=" +
                                                                    // obsFactibilidad + ",
                                                                    // idCoaguaEstadoT=" +
                                                                    // idCoaguaEstadoT + ",
                                                                    // idCodesaEstadoT=" +
                                                                    // idCodesaEstadoT + ",
                                                                    // continuidadServicio=" +
                                                                    // continuidadServicio + ",
                                                                    // fechaProceso=" + fechaProceso
                                                                    // + ",
                                                                    // idTipoServicioFactibleT=" +
                                                                    // idTipoServicioFactibleT + ",
                                                                    // idOrigenConexionAguaT=" +
                                                                    // idOrigenConexionAguaT + ",
                                                                    // idOrigenConexionDesaT=" +
                                                                    // idOrigenConexionDesaT + ",
                                                                    // idTipoDesaT=" + idTipoDesaT +
                                                                    // ", idDiametroRedConaguaT=" +
                                                                    // idDiametroRedConaguaT + ",
                                                                    // idDiametroRedCondesaT=" +
                                                                    // idDiametroRedCondesaT + ",
                                                                    // dniUsuario=" + dniUsuario +
                                                                    // ", nombresUsuario=" +
                                                                    // nombresUsuario + ",
                                                                    // flagAnulada=" + flagAnulada +
                                                                    // '}';
  }

}
