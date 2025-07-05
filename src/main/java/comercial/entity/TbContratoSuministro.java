/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package comercial.entity;

import java.io.Serializable;
import java.math.BigDecimal;
import java.util.Collection;
import java.util.Date;
import jakarta.persistence.Basic;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.Id;
import jakarta.persistence.NamedQueries;
import jakarta.persistence.NamedQuery;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;
import jakarta.persistence.Temporal;
import jakarta.persistence.TemporalType;
import javax.xml.bind.annotation.XmlRootElement;
import javax.xml.bind.annotation.XmlTransient;
import org.hibernate.annotations.LazyCollection;
import org.hibernate.annotations.LazyCollectionOption;

/**
 *
 * @author jacosta
 */
@Entity
@Table(name = "tb_contrato_suministro")
@XmlRootElement
@NamedQueries({
    @NamedQuery(name = "TbContratoSuministro.findAll", query = "SELECT t FROM TbContratoSuministro t"),
    @NamedQuery(name = "TbContratoSuministro.findByIdCorrNumContrato", query = "SELECT t FROM TbContratoSuministro t WHERE t.idCorrNumContrato = :idCorrNumContrato"),
    @NamedQuery(name = "TbContratoSuministro.findByFechaInicio", query = "SELECT t FROM TbContratoSuministro t WHERE t.fechaInicio = :fechaInicio"),
    @NamedQuery(name = "TbContratoSuministro.findByFechaFin", query = "SELECT t FROM TbContratoSuministro t WHERE t.fechaFin = :fechaFin"),
    @NamedQuery(name = "TbContratoSuministro.findByNumSolicitud", query = "SELECT t FROM TbContratoSuministro t WHERE t.numSolicitud = :numSolicitud"),
    @NamedQuery(name = "TbContratoSuministro.findByIdTipoServicioT", query = "SELECT t FROM TbContratoSuministro t WHERE t.idTipoServicioT = :idTipoServicioT"),
    @NamedQuery(name = "TbContratoSuministro.findByIdDiametroConexionT", query = "SELECT t FROM TbContratoSuministro t WHERE t.idDiametroConexionT = :idDiametroConexionT"),
    @NamedQuery(name = "TbContratoSuministro.findByIdTipoDuracionContratoT", query = "SELECT t FROM TbContratoSuministro t WHERE t.idTipoDuracionContratoT = :idTipoDuracionContratoT"),
    @NamedQuery(name = "TbContratoSuministro.findByNumMeses", query = "SELECT t FROM TbContratoSuministro t WHERE t.numMeses = :numMeses"),
    @NamedQuery(name = "TbContratoSuministro.findByFlagPtoAgua", query = "SELECT t FROM TbContratoSuministro t WHERE t.flagPtoAgua = :flagPtoAgua"),
    @NamedQuery(name = "TbContratoSuministro.findByCantUnidadUso", query = "SELECT t FROM TbContratoSuministro t WHERE t.cantUnidadUso = :cantUnidadUso"),
    @NamedQuery(name = "TbContratoSuministro.findByUnidadesUso", query = "SELECT t FROM TbContratoSuministro t WHERE t.unidadesUso = :unidadesUso"),
    @NamedQuery(name = "TbContratoSuministro.findByIdFormaPagoT", query = "SELECT t FROM TbContratoSuministro t WHERE t.idFormaPagoT = :idFormaPagoT"),
    @NamedQuery(name = "TbContratoSuministro.findByMonto", query = "SELECT t FROM TbContratoSuministro t WHERE t.monto = :monto"),
    @NamedQuery(name = "TbContratoSuministro.findByPlazo", query = "SELECT t FROM TbContratoSuministro t WHERE t.plazo = :plazo"),
    @NamedQuery(name = "TbContratoSuministro.findByCuotaMensual", query = "SELECT t FROM TbContratoSuministro t WHERE t.cuotaMensual = :cuotaMensual"),
    @NamedQuery(name = "TbContratoSuministro.findByNumCuotas", query = "SELECT t FROM TbContratoSuministro t WHERE t.numCuotas = :numCuotas"),
    @NamedQuery(name = "TbContratoSuministro.findByInteres", query = "SELECT t FROM TbContratoSuministro t WHERE t.interes = :interes"),
    @NamedQuery(name = "TbContratoSuministro.findByFondoGarantia", query = "SELECT t FROM TbContratoSuministro t WHERE t.fondoGarantia = :fondoGarantia"),
    @NamedQuery(name = "TbContratoSuministro.findByPenalidad", query = "SELECT t FROM TbContratoSuministro t WHERE t.penalidad = :penalidad"),
    @NamedQuery(name = "TbContratoSuministro.findByIdCategoria", query = "SELECT t FROM TbContratoSuministro t WHERE t.idCategoria = :idCategoria"),
    @NamedQuery(name = "TbContratoSuministro.findByIdDiametroDesagueT", query = "SELECT t FROM TbContratoSuministro t WHERE t.idDiametroDesagueT = :idDiametroDesagueT"),
    @NamedQuery(name = "TbContratoSuministro.findByNumInscripcion", query = "SELECT t FROM TbContratoSuministro t WHERE t.numInscripcion = :numInscripcion"),
    @NamedQuery(name = "TbContratoSuministro.findByIdCorrConvenios", query = "SELECT t FROM TbContratoSuministro t WHERE t.idCorrConvenios = :idCorrConvenios")})
public class TbContratoSuministro implements Serializable {
    private static final long serialVersionUID = 1L;
    @Id
    @Basic(optional = false)
    @Column(name = "id_corr_num_contrato")
    /*@GeneratedValue(strategy = GenerationType.SEQUENCE,generator="myGeneradorTbContratoSuministro")
    @SequenceGenerator(name="myGeneradorTbContratoSuministro", sequenceName="se_contrato_suministro",allocationSize=1)
     por ke primero se llenara la tabla contrato_suminsitro_pendiente de dond se jalara el ID
     */
    private Integer idCorrNumContrato;
    @Column(name = "fecha_inicio")
    @Temporal(TemporalType.TIMESTAMP)
    private Date fechaInicio;
    @Column(name = "fecha_fin")
    @Temporal(TemporalType.TIMESTAMP)
    private Date fechaFin;
    @Column(name = "num_solicitud")
    private Long numSolicitud;
    @Column(name = "id_tipo_servicio_t")
    private String idTipoServicioT;
    @Column(name = "id_diametro_conexion_t")
    private String idDiametroConexionT;
    @Column(name = "id_tipo_duracion_contrato_t")
    private String idTipoDuracionContratoT;
    @Column(name = "num_meses")
    private Integer numMeses;
    @Column(name = "flag_pto_agua")
    private Boolean flagPtoAgua;
    @Column(name = "cant_unidad_uso")
    private Integer cantUnidadUso;
    @Column(name = "unidades_uso")
    private String unidadesUso;
    @Column(name = "id_forma_pago_t")
    private String idFormaPagoT;
    // @Max(value=?)  @Min(value=?)//if you know range of your decimal fields consider using these annotations to enforce field validation
    @Column(name = "monto")
    private BigDecimal monto;
    @Column(name = "plazo")
    private BigDecimal plazo;
    @Column(name = "cuota_mensual")
    private BigDecimal cuotaMensual;
    @Column(name = "num_cuotas")
    private Integer numCuotas;
    @Column(name = "interes")
    private BigDecimal interes;
    @Column(name = "fondo_garantia")
    private BigDecimal fondoGarantia;
    @Column(name = "penalidad")
    private BigDecimal penalidad;
    @Column(name = "id_categoria")
    private Integer idCategoria;
    @Column(name = "id_diametro_desague_t")
    private String idDiametroDesagueT;
    @Column(name = "num_predio")
    private Long numpredio;
    @Basic(optional = false)
    @Column(name = "num_inscripcion")
    private Long numInscripcion;
    @Column(name = "id_corr_convenios")
    private Long idCorrConvenios;
    @Column(name = "num_inscripcion_old")
    private Long numInscripcionOld;
    @OneToMany(mappedBy = "tbContratoSuministro", fetch= FetchType.LAZY)
    private Collection<TbSuministro> tbSuministroCollection;
    @OneToMany(mappedBy = "tbContratoSuministro", fetch= FetchType.LAZY)
    @LazyCollection(LazyCollectionOption.TRUE)
    private Collection<TbOficioRpta> tbOficioRptaCollection;

    public TbContratoSuministro() {
    }

    public TbContratoSuministro(Integer idCorrNumContrato) {
        this.idCorrNumContrato = idCorrNumContrato;
    }

    public Integer getIdCorrNumContrato() {
        return idCorrNumContrato;
    }

    public void setIdCorrNumContrato(Integer idCorrNumContrato) {
        this.idCorrNumContrato = idCorrNumContrato;
    }

    public Date getFechaInicio() {
        return fechaInicio;
    }

    public void setFechaInicio(Date fechaInicio) {
        this.fechaInicio = fechaInicio;
    }

    public Date getFechaFin() {
        return fechaFin;
    }

    public void setFechaFin(Date fechaFin) {
        this.fechaFin = fechaFin;
    }

    public Long getNumSolicitud() {
        return numSolicitud;
    }

    public void setNumSolicitud(Long numSolicitud) {
        this.numSolicitud = numSolicitud;
    }

    public String getIdTipoServicioT() {
        return idTipoServicioT;
    }

    public void setIdTipoServicioT(String idTipoServicioT) {
        this.idTipoServicioT = idTipoServicioT;
    }

    public String getIdDiametroConexionT() {
        return idDiametroConexionT;
    }

    public void setIdDiametroConexionT(String idDiametroConexionT) {
        this.idDiametroConexionT = idDiametroConexionT;
    }

    public String getIdTipoDuracionContratoT() {
        return idTipoDuracionContratoT;
    }

    public void setIdTipoDuracionContratoT(String idTipoDuracionContratoT) {
        this.idTipoDuracionContratoT = idTipoDuracionContratoT;
    }

    public Integer getNumMeses() {
        return numMeses;
    }

    public void setNumMeses(Integer numMeses) {
        this.numMeses = numMeses;
    }

    public Boolean getFlagPtoAgua() {
        return flagPtoAgua;
    }

    public void setFlagPtoAgua(Boolean flagPtoAgua) {
        this.flagPtoAgua = flagPtoAgua;
    }

    public Integer getCantUnidadUso() {
        return cantUnidadUso;
    }

    public void setCantUnidadUso(Integer cantUnidadUso) {
        this.cantUnidadUso = cantUnidadUso;
    }

    public String getUnidadesUso() {
        return unidadesUso;
    }

    public void setUnidadesUso(String unidadesUso) {
        this.unidadesUso = unidadesUso;
    }

    public String getIdFormaPagoT() {
        return idFormaPagoT;
    }

    public void setIdFormaPagoT(String idFormaPagoT) {
        this.idFormaPagoT = idFormaPagoT;
    }

    public BigDecimal getMonto() {
        return monto;
    }

    public void setMonto(BigDecimal monto) {
        this.monto = monto;
    }

    public BigDecimal getPlazo() {
        return plazo;
    }

    public void setPlazo(BigDecimal plazo) {
        this.plazo = plazo;
    }

    public BigDecimal getCuotaMensual() {
        return cuotaMensual;
    }

    public void setCuotaMensual(BigDecimal cuotaMensual) {
        this.cuotaMensual = cuotaMensual;
    }

    public Integer getNumCuotas() {
        return numCuotas;
    }

    public void setNumCuotas(Integer numCuotas) {
        this.numCuotas = numCuotas;
    }

    public BigDecimal getInteres() {
        return interes;
    }

    public void setInteres(BigDecimal interes) {
        this.interes = interes;
    }

    public BigDecimal getFondoGarantia() {
        return fondoGarantia;
    }

    public void setFondoGarantia(BigDecimal fondoGarantia) {
        this.fondoGarantia = fondoGarantia;
    }

    public BigDecimal getPenalidad() {
        return penalidad;
    }

    public void setPenalidad(BigDecimal penalidad) {
        this.penalidad = penalidad;
    }

    public Integer getIdCategoria() {
        return idCategoria;
    }

    public void setIdCategoria(Integer idCategoria) {
        this.idCategoria = idCategoria;
    }

    public String getIdDiametroDesagueT() {
        return idDiametroDesagueT;
    }

    public void setIdDiametroDesagueT(String idDiametroDesagueT) {
        this.idDiametroDesagueT = idDiametroDesagueT;
    }

    public Long getNumInscripcion() {
        return numInscripcion;
    }

    public void setNumInscripcion(Long numInscripcion) {
        this.numInscripcion = numInscripcion;
    }
    
    @XmlTransient
    public Collection<TbSuministro> getTbSuministroCollection() {
        return tbSuministroCollection;
    }

    public void setTbSuministroCollection(Collection<TbSuministro> tbSuministroCollection) {
        this.tbSuministroCollection = tbSuministroCollection;
    }

    @XmlTransient
    public Collection<TbOficioRpta> getTbOficioRptaCollection() {
        return tbOficioRptaCollection;
    }

    public void setTbOficioRptaCollection(Collection<TbOficioRpta> tbOficioRptaCollection) {
        this.tbOficioRptaCollection = tbOficioRptaCollection;
    }

    public Long getNumpredio() {
        return numpredio;
    }

    public void setNumpredio(Long numpredio) {
        this.numpredio = numpredio;
    }

    public Long getIdCorrConvenios() {
        return idCorrConvenios;
    }

    public void setIdCorrConvenios(Long idCorrConvenios) {
        this.idCorrConvenios = idCorrConvenios;
    }

    public Long getNumInscripcionOld() {
        return numInscripcionOld;
    }

    public void setNumInscripcionOld(Long numInscripcionOld) {
        this.numInscripcionOld = numInscripcionOld;
    }    

    @Override
    public int hashCode() {
        int hash = 0;
        hash += (idCorrNumContrato != null ? idCorrNumContrato.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof TbContratoSuministro)) {
            return false;
        }
        TbContratoSuministro other = (TbContratoSuministro) object;
        if ((this.idCorrNumContrato == null && other.idCorrNumContrato != null) || (this.idCorrNumContrato != null && !this.idCorrNumContrato.equals(other.idCorrNumContrato))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "comercial.entity.TbContratoSuministro[ idCorrNumContrato=" + idCorrNumContrato + " ]";
    }
    
}
