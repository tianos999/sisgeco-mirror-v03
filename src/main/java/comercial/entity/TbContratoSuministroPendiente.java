/*
 * To change this template, choose Tools | Templates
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
import jakarta.persistence.JoinColumns;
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
 * @author jacosta
 */
@Entity
@Table(name = "tb_contrato_suministro_pendiente")
@XmlRootElement
@NamedQueries({
    @NamedQuery(name = "TbContratoSuministroPendiente.findAll", query = "SELECT t FROM TbContratoSuministroPendiente t"),
    @NamedQuery(name = "TbContratoSuministroPendiente.findByIdCorrNumContratoPendiente", query = "SELECT t FROM TbContratoSuministroPendiente t WHERE t.idCorrNumContratoPendiente = :idCorrNumContratoPendiente"),
    @NamedQuery(name = "TbContratoSuministroPendiente.findByFechaInicio", query = "SELECT t FROM TbContratoSuministroPendiente t WHERE t.fechaInicio = :fechaInicio"),
    @NamedQuery(name = "TbContratoSuministroPendiente.findByFechaFin", query = "SELECT t FROM TbContratoSuministroPendiente t WHERE t.fechaFin = :fechaFin"),
    @NamedQuery(name = "TbContratoSuministroPendiente.findByNumSolicitud", query = "SELECT t FROM TbContratoSuministroPendiente t WHERE t.numSolicitud = :numSolicitud"),
    @NamedQuery(name = "TbContratoSuministroPendiente.findByIdTipoServicioT", query = "SELECT t FROM TbContratoSuministroPendiente t WHERE t.idTipoServicioT = :idTipoServicioT"),
    @NamedQuery(name = "TbContratoSuministroPendiente.findByIdDiametroConexionT", query = "SELECT t FROM TbContratoSuministroPendiente t WHERE t.idDiametroConexionT = :idDiametroConexionT"),
    @NamedQuery(name = "TbContratoSuministroPendiente.findByIdTipoDuracionContratoT", query = "SELECT t FROM TbContratoSuministroPendiente t WHERE t.idTipoDuracionContratoT = :idTipoDuracionContratoT"),
    @NamedQuery(name = "TbContratoSuministroPendiente.findByNumMeses", query = "SELECT t FROM TbContratoSuministroPendiente t WHERE t.numMeses = :numMeses"),
    @NamedQuery(name = "TbContratoSuministroPendiente.findByFlagPtoAgua", query = "SELECT t FROM TbContratoSuministroPendiente t WHERE t.flagPtoAgua = :flagPtoAgua"),
    @NamedQuery(name = "TbContratoSuministroPendiente.findByCantUnidadUso", query = "SELECT t FROM TbContratoSuministroPendiente t WHERE t.cantUnidadUso = :cantUnidadUso"),
    @NamedQuery(name = "TbContratoSuministroPendiente.findByUnidadesUso", query = "SELECT t FROM TbContratoSuministroPendiente t WHERE t.unidadesUso = :unidadesUso"),
    @NamedQuery(name = "TbContratoSuministroPendiente.findByIdFormaPagoT", query = "SELECT t FROM TbContratoSuministroPendiente t WHERE t.idFormaPagoT = :idFormaPagoT"),
    @NamedQuery(name = "TbContratoSuministroPendiente.findByMonto", query = "SELECT t FROM TbContratoSuministroPendiente t WHERE t.monto = :monto"),
    @NamedQuery(name = "TbContratoSuministroPendiente.findByPlazo", query = "SELECT t FROM TbContratoSuministroPendiente t WHERE t.plazo = :plazo"),
    @NamedQuery(name = "TbContratoSuministroPendiente.findByCuotaMensual", query = "SELECT t FROM TbContratoSuministroPendiente t WHERE t.cuotaMensual = :cuotaMensual"),
    @NamedQuery(name = "TbContratoSuministroPendiente.findByNumCuotas", query = "SELECT t FROM TbContratoSuministroPendiente t WHERE t.numCuotas = :numCuotas"),
    @NamedQuery(name = "TbContratoSuministroPendiente.findByInteres", query = "SELECT t FROM TbContratoSuministroPendiente t WHERE t.interes = :interes"),
    @NamedQuery(name = "TbContratoSuministroPendiente.findByFondoGarantia", query = "SELECT t FROM TbContratoSuministroPendiente t WHERE t.fondoGarantia = :fondoGarantia"),
    @NamedQuery(name = "TbContratoSuministroPendiente.findByPenalidad", query = "SELECT t FROM TbContratoSuministroPendiente t WHERE t.penalidad = :penalidad"),
    @NamedQuery(name = "TbContratoSuministroPendiente.findByIdCategoria", query = "SELECT t FROM TbContratoSuministroPendiente t WHERE t.idCategoria = :idCategoria"),
    @NamedQuery(name = "TbContratoSuministroPendiente.findByIdDiametroDesagueT", query = "SELECT t FROM TbContratoSuministroPendiente t WHERE t.idDiametroDesagueT = :idDiametroDesagueT"),
    @NamedQuery(name = "TbContratoSuministroPendiente.findByNumInscripcion", query = "SELECT t FROM TbContratoSuministroPendiente t WHERE t.numInscripcion= :numInscripcion")})
public class TbContratoSuministroPendiente implements Serializable, Cloneable {

    private static final long serialVersionUID = 1L;
    @Id
    @Basic(optional = false)
    @Column(name = "id_corr_num_contrato_pendiente")
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "myGeneradorTbContratoSuministro2")
    @SequenceGenerator(name = "myGeneradorTbContratoSuministro2", sequenceName = "se_contrato_suministro", allocationSize = 1)
    private Integer idCorrNumContratoPendiente;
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
    @Basic(optional = false)
    @Column(name = "num_inscripcion")
    private Long numInscripcion;
    @Basic(optional = false)
    @Column(name = "flag_modifica_cuotas")
    private boolean flagModificaCuotas;
    @Column(name = "num_inscripcion_old")
    private Long numInscripcionOld;
    @Column(name = "observacion")
    private String observacion;
    @JoinColumns({
        @JoinColumn(name = "oficio_numero", referencedColumnName = "oficio_numero"),
        @JoinColumn(name = "oficio_anio", referencedColumnName = "oficio_anio")})
    @ManyToOne(fetch = FetchType.LAZY)
    private TbOficioRpta tbOficioRpta;
    @Column(name = "oficio_num_local")
    private Long oficioNumLocal;
    @Basic(optional = false)
    @Column(name = "flag_modifica_inicial")
    private boolean flagModificaInicial;

    public TbContratoSuministroPendiente() {
    }
    
    public TbContratoSuministroPendiente(Integer idCorrNumContratoPendiente) {
        this.idCorrNumContratoPendiente = idCorrNumContratoPendiente;
    }

    public Integer getIdCorrNumContratoPendiente() {
        return idCorrNumContratoPendiente;
    }

    public void setIdCorrNumContratoPendiente(Integer idCorrNumContratoPendiente) {
        this.idCorrNumContratoPendiente = idCorrNumContratoPendiente;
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

    @Override
    public int hashCode() {
        int hash = 0;
        hash += (idCorrNumContratoPendiente != null ? idCorrNumContratoPendiente.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof TbContratoSuministroPendiente)) {
            return false;
        }
        TbContratoSuministroPendiente other = (TbContratoSuministroPendiente) object;
        if ((this.idCorrNumContratoPendiente == null && other.idCorrNumContratoPendiente != null) || (this.idCorrNumContratoPendiente != null && !this.idCorrNumContratoPendiente.equals(other.idCorrNumContratoPendiente))) {
            return false;
        }
        return true;
    }

    public boolean isFlagModificaCuotas() {
        return flagModificaCuotas;
    }

    public void setFlagModificaCuotas(boolean flagModificaCuotas) {
        this.flagModificaCuotas = flagModificaCuotas;
    }

    public boolean isFlagModificaInicial() {
        return flagModificaInicial;
    }

    public void setFlagModificaInicial(boolean flagModificaInicial) {
        this.flagModificaInicial = flagModificaInicial;
    }

    public TbOficioRpta getTbOficioRpta() {
        return tbOficioRpta;
    }

    public void setTbOficioRpta(TbOficioRpta tbOficioRpta) {
        this.tbOficioRpta = tbOficioRpta;
    }

    public Long getOficioNumLocal() {
        return oficioNumLocal;
    }

    public void setOficioNumLocal(Long oficioNumLocal) {
        this.oficioNumLocal = oficioNumLocal;
    }

    public Long getNumInscripcionOld() {
        return numInscripcionOld;
    }

    public void setNumInscripcionOld(Long numInscripcionOld) {
        this.numInscripcionOld = numInscripcionOld;
    }

    public String getObservacion() {
        return observacion;
    }

    public void setObservacion(String observacion) {
        this.observacion = observacion;
    }

    @Override
    public String toString() {
        return "TbContratoSuministroPendiente{" + "idCorrNumContratoPendiente=" + idCorrNumContratoPendiente + ", fechaInicio=" + fechaInicio + ", fechaFin=" + fechaFin + ", numSolicitud=" + numSolicitud + ", idTipoServicioT=" + idTipoServicioT + ", idDiametroConexionT=" + idDiametroConexionT + ", idTipoDuracionContratoT=" + idTipoDuracionContratoT + ", numMeses=" + numMeses + ", flagPtoAgua=" + flagPtoAgua + ", cantUnidadUso=" + cantUnidadUso + ", unidadesUso=" + unidadesUso + ", idFormaPagoT=" + idFormaPagoT + ", monto=" + monto + ", plazo=" + plazo + ", cuotaMensual=" + cuotaMensual + ", numCuotas=" + numCuotas + ", interes=" + interes + ", fondoGarantia=" + fondoGarantia + ", penalidad=" + penalidad + ", idCategoria=" + idCategoria + ", idDiametroDesagueT=" + idDiametroDesagueT + ", numInscripcion=" + numInscripcion + ", flagModificaCuotas=" + flagModificaCuotas + ", numInscripcionOld=" + numInscripcionOld + ", observacion=" + observacion + ", tbOficioRpta=" + tbOficioRpta + ", oficioNumLocal=" + oficioNumLocal + ", flagModificaInicial=" + flagModificaInicial + '}';
    }

    @Override
    public Object clone() throws CloneNotSupportedException {
        return super.clone(); //To change body of generated methods, choose Tools | Templates.
    }
    
}
