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
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import javax.xml.bind.annotation.XmlRootElement;

/**
 *
 * @author luico
 */
@Entity
@Table(name = "tb_historico_consumos")
@XmlRootElement
@NamedQueries({
    @NamedQuery(name = "TbHistoricoConsumos.findAll", query = "SELECT t FROM TbHistoricoConsumos t"),
    @NamedQuery(name = "TbHistoricoConsumos.findByNumHistoricoConsumo", query = "SELECT t FROM TbHistoricoConsumos t WHERE t.numHistoricoConsumo = :numHistoricoConsumo"),
    @NamedQuery(name = "TbHistoricoConsumos.findByUnidadUsoSubcategoria", query = "SELECT t FROM TbHistoricoConsumos t WHERE t.unidadUsoSubcategoria = :unidadUsoSubcategoria"),
    @NamedQuery(name = "TbHistoricoConsumos.findByIdOrigenConsumoT", query = "SELECT t FROM TbHistoricoConsumos t WHERE t.idOrigenConsumoT = :idOrigenConsumoT"),
    @NamedQuery(name = "TbHistoricoConsumos.findByConsumoAguaReal", query = "SELECT t FROM TbHistoricoConsumos t WHERE t.consumoAguaReal = :consumoAguaReal"),
    @NamedQuery(name = "TbHistoricoConsumos.findByConsumoAguaPorAreaComun", query = "SELECT t FROM TbHistoricoConsumos t WHERE t.consumoAguaPorAreaComun = :consumoAguaPorAreaComun"),
    @NamedQuery(name = "TbHistoricoConsumos.findByConsumoAguaFacturable", query = "SELECT t FROM TbHistoricoConsumos t WHERE t.consumoAguaFacturable = :consumoAguaFacturable"),
    @NamedQuery(name = "TbHistoricoConsumos.findByConsumoAguaDiferencial", query = "SELECT t FROM TbHistoricoConsumos t WHERE t.consumoAguaDiferencial = :consumoAguaDiferencial"),
    @NamedQuery(name = "TbHistoricoConsumos.findByConsumoDesague", query = "SELECT t FROM TbHistoricoConsumos t WHERE t.consumoDesague = :consumoDesague"),
    @NamedQuery(name = "TbHistoricoConsumos.findByIdServicioContratadoT", query = "SELECT t FROM TbHistoricoConsumos t WHERE t.idServicioContratadoT = :idServicioContratadoT"),
    @NamedQuery(name = "TbHistoricoConsumos.findByConsumoAguaPorAreaComunFlag", query = "SELECT t FROM TbHistoricoConsumos t WHERE t.consumoAguaPorAreaComunFlag = :consumoAguaPorAreaComunFlag"),
    @NamedQuery(name = "TbHistoricoConsumos.findByIdServicioConsumoGeneradoT", query = "SELECT t FROM TbHistoricoConsumos t WHERE t.idServicioConsumoGeneradoT = :idServicioConsumoGeneradoT"),
    @NamedQuery(name = "TbHistoricoConsumos.findBySuministroPeriodo", query = "SELECT t FROM TbHistoricoConsumos t WHERE t.tbSuministro.numInscripcion = :numInscripcion and t.tbPeriodo.tbPeriodoPK.idPeriodoAnio= :idPeriodoAnio and t.tbPeriodo.tbPeriodoPK.idPeriodoMes= :idPeriodoMes"),
    @NamedQuery(name = "TbHistoricoConsumos.findByFlagAnulado", query = "SELECT t FROM TbHistoricoConsumos t WHERE t.flagAnulado = :flagAnulado")})
public class TbHistoricoConsumos implements Serializable {

    private static final long serialVersionUID = 1L;
    @Id
    @Basic(optional = false)
    @NotNull
    @Column(name = "num_historico_consumo")
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "myGeneradorTbHistConsumo")
    @SequenceGenerator(name = "myGeneradorTbHistConsumo", sequenceName = "se_corr_historico_consumo", allocationSize = 1)
    private Long numHistoricoConsumo;
    @Basic(optional = false)
    @NotNull
    @Size(min = 1, max = 15)
    @Column(name = "unidad_uso_subcategoria")
    private String unidadUsoSubcategoria;
    @Basic(optional = false)
    @NotNull
    @Size(min = 1, max = 5)
    @Column(name = "id_origen_consumo_t")
    private String idOrigenConsumoT;
    @Basic(optional = false)
    @NotNull
    @Column(name = "consumo_agua_real")
    private int consumoAguaReal;
    @Column(name = "id_punto_quiebre")
    private Integer idPuntoQuiebre;
    @Basic(optional = false)
    @NotNull
    @Column(name = "consumo_agua_por_area_comun")
    private BigDecimal consumoAguaPorAreaComun;
    @Basic(optional = false)
    @NotNull
    @Column(name = "consumo_agua_facturable")
    private int consumoAguaFacturable;
    @Basic(optional = false)
    @NotNull
    @Column(name = "consumo_agua_diferencial")
    private int consumoAguaDiferencial;
    @Basic(optional = false)
    @NotNull
    @Column(name = "consumo_desague")
    private int consumoDesague;
    @Basic(optional = false)
    @NotNull
    @Size(min = 1, max = 5)
    @Column(name = "id_servicio_contratado_t")
    private String idServicioContratadoT;
    @Basic(optional = false)
    @NotNull
    @Column(name = "consumo_agua_por_area_comun_flag")
    private boolean consumoAguaPorAreaComunFlag;
    @Basic(optional = false)
    @NotNull
    @Size(min = 1, max = 5)
    @Column(name = "id_servicio_consumo_generado_t")
    private String idServicioConsumoGeneradoT;
    @Basic(optional = false)
    @NotNull
    @Column(name = "flag_anulado")
    private boolean flagAnulado;
    @Basic(optional = false)
    @NotNull
    @Column(name = "flag_reclamo")
    private boolean flagReclamo;
    @Column(name = "fecha_generacion")
    @Temporal(TemporalType.DATE)
    private Date fechaGeneracion;
    @JoinColumn(name = "num_unidad_uso", referencedColumnName = "num_unidad_uso")
    @ManyToOne(optional = false)
    private TbUnidadUso tbUnidadUso;
    @JoinColumn(name = "num_inscripcion", referencedColumnName = "num_inscripcion")
    @ManyToOne(optional = false)
    private TbSuministro tbSuministro;
    @JoinColumns({
        @JoinColumn(name = "id_periodo_anio", referencedColumnName = "id_periodo_anio"),
        @JoinColumn(name = "id_periodo_mes", referencedColumnName = "id_periodo_mes")})
    @ManyToOne(optional = false)
    private TbPeriodo tbPeriodo;
    @Column(name = "num_historico_lectura_anterior")
    private Long numHistoricoLecturaAnterior;
    @Column(name = "lectura_actual")
    private Long lecturaActual;
    @Column(name = "lectura_anterior")
    private Long lecturaAnterior;
    @Column(name = "id_tipo_volumen_promedio_t")
    private String idTipoVolumenPromedioT;
    @Basic(optional = false)
    @Column(name = "flag_aplico_regimen_gradualidad")
    private boolean flagAplicoRegimenGradualidad;
    @Column(name = "prorrateo_uu")
    private BigDecimal prorrateoUu;
    @JoinColumn(name = "num_historico_lectura", referencedColumnName = "num_historico_lectura")
    @ManyToOne
    private TbHistoricoLecturas tbHistoricoLecturas;

    //@OneToOne(cascade = CascadeType.ALL, mappedBy = "tbHistoricoConsumos")
    //private TbConsumoFacturacion tbConsumoFacturacion;
    public TbHistoricoConsumos() {
    }

    public TbHistoricoConsumos(Long numHistoricoConsumo) {
        this.numHistoricoConsumo = numHistoricoConsumo;
    }

    public Integer getIdPuntoQuiebre() {
        return idPuntoQuiebre;
    }

    public void setIdPuntoQuiebre(Integer idPuntoQuiebre) {
        this.idPuntoQuiebre = idPuntoQuiebre;
    }

    public TbHistoricoConsumos(Long numHistoricoConsumo, String unidadUsoSubcategoria, String idOrigenConsumoT, int consumoAguaReal, BigDecimal consumoAguaPorAreaComun, int consumoAguaFacturable, int consumoAguaDiferencial, int consumoDesague, String idServicioContratadoT, boolean consumoAguaPorAreaComunFlag, String idServicioConsumoGeneradoT, boolean flagAnulado) {
        this.numHistoricoConsumo = numHistoricoConsumo;
        this.unidadUsoSubcategoria = unidadUsoSubcategoria;
        this.idOrigenConsumoT = idOrigenConsumoT;
        this.consumoAguaReal = consumoAguaReal;
        this.consumoAguaPorAreaComun = consumoAguaPorAreaComun;
        this.consumoAguaFacturable = consumoAguaFacturable;
        this.consumoAguaDiferencial = consumoAguaDiferencial;
        this.consumoDesague = consumoDesague;
        this.idServicioContratadoT = idServicioContratadoT;
        this.consumoAguaPorAreaComunFlag = consumoAguaPorAreaComunFlag;
        this.idServicioConsumoGeneradoT = idServicioConsumoGeneradoT;
        this.flagAnulado = flagAnulado;
    }

    public Long getLecturaActual() {
        return lecturaActual;
    }

    public void setLecturaActual(Long lecturaActual) {
        this.lecturaActual = lecturaActual;
    }

    public Long getLecturaAnterior() {
        return lecturaAnterior;
    }

    public void setLecturaAnterior(Long lecturaAnterior) {
        this.lecturaAnterior = lecturaAnterior;
    }

    public Long getNumHistoricoLecturaAnterior() {
        return numHistoricoLecturaAnterior;
    }

    public void setNumHistoricoLecturaAnterior(Long numHistoricoLecturaAnterior) {
        this.numHistoricoLecturaAnterior = numHistoricoLecturaAnterior;
    }

    public Long getNumHistoricoConsumo() {
        return numHistoricoConsumo;
    }

    public void setNumHistoricoConsumo(Long numHistoricoConsumo) {
        this.numHistoricoConsumo = numHistoricoConsumo;
    }

    public String getUnidadUsoSubcategoria() {
        return unidadUsoSubcategoria;
    }

    public void setUnidadUsoSubcategoria(String unidadUsoSubcategoria) {
        this.unidadUsoSubcategoria = unidadUsoSubcategoria;
    }

    public String getIdOrigenConsumoT() {
        return idOrigenConsumoT;
    }

    public void setIdOrigenConsumoT(String idOrigenConsumoT) {
        this.idOrigenConsumoT = idOrigenConsumoT;
    }

    public int getConsumoAguaReal() {
        return consumoAguaReal;
    }

    public void setConsumoAguaReal(int consumoAguaReal) {
        this.consumoAguaReal = consumoAguaReal;
    }

    public BigDecimal getConsumoAguaPorAreaComun() {
        return consumoAguaPorAreaComun;
    }

    public void setConsumoAguaPorAreaComun(BigDecimal consumoAguaPorAreaComun) {
        this.consumoAguaPorAreaComun = consumoAguaPorAreaComun;
    }

    public int getConsumoAguaFacturable() {
        return consumoAguaFacturable;
    }

    public void setConsumoAguaFacturable(int consumoAguaFacturable) {
        this.consumoAguaFacturable = consumoAguaFacturable;
    }

    public int getConsumoAguaDiferencial() {
        return consumoAguaDiferencial;
    }

    public void setConsumoAguaDiferencial(int consumoAguaDiferencial) {
        this.consumoAguaDiferencial = consumoAguaDiferencial;
    }

    public int getConsumoDesague() {
        return consumoDesague;
    }

    public void setConsumoDesague(int consumoDesague) {
        this.consumoDesague = consumoDesague;
    }

    public String getIdServicioContratadoT() {
        return idServicioContratadoT;
    }

    public void setIdServicioContratadoT(String idServicioContratadoT) {
        this.idServicioContratadoT = idServicioContratadoT;
    }

    public boolean getConsumoAguaPorAreaComunFlag() {
        return consumoAguaPorAreaComunFlag;
    }

    public void setConsumoAguaPorAreaComunFlag(boolean consumoAguaPorAreaComunFlag) {
        this.consumoAguaPorAreaComunFlag = consumoAguaPorAreaComunFlag;
    }

    public String getIdServicioConsumoGeneradoT() {
        return idServicioConsumoGeneradoT;
    }

    public void setIdServicioConsumoGeneradoT(String idServicioConsumoGeneradoT) {
        this.idServicioConsumoGeneradoT = idServicioConsumoGeneradoT;
    }

    public boolean getFlagAnulado() {
        return flagAnulado;
    }

    public void setFlagAnulado(boolean flagAnulado) {
        this.flagAnulado = flagAnulado;
    }

    public boolean getFlagReclamo() {
        return flagReclamo;
    }
    public void setFlagReclamo(boolean flagReclamo){
        this.flagReclamo = flagReclamo;
    }
    
    public String getIdTipoVolumenPromedioT() {
        return idTipoVolumenPromedioT;
    }

    public void setIdTipoVolumenPromedioT(String idTipoVolumenPromedioT) {
        this.idTipoVolumenPromedioT = idTipoVolumenPromedioT;
    }
    
    public Date getFechaGeneracion() {
        return fechaGeneracion;
    }

    public void setFechaGeneracion(Date fechaGeneracion) {
        this.fechaGeneracion = fechaGeneracion;
    }
    
    public boolean getFlagAplicoRegimenGradualidad() {
        return flagAplicoRegimenGradualidad;
    }

    public void setFlagAplicoRegimenGradualidad(boolean flagAplicoRegimenGradualidad) {
        this.flagAplicoRegimenGradualidad = flagAplicoRegimenGradualidad;
    }
    
    public BigDecimal getProrrateoUu() {
        return prorrateoUu;
    }

    public void setProrrateoUu(BigDecimal prorrateoUu) {
        this.prorrateoUu = prorrateoUu;
    }
    
    public TbUnidadUso getTbUnidadUso() {
        return tbUnidadUso;
    }

    public void setTbUnidadUso(TbUnidadUso tbUnidadUso) {
        this.tbUnidadUso = tbUnidadUso;
    }

    public TbSuministro getTbSuministro() {
        return tbSuministro;
    }

    public void setTbSuministro(TbSuministro tbSuministro) {
        this.tbSuministro = tbSuministro;
    }

    public TbPeriodo getTbPeriodo() {
        return tbPeriodo;
    }

    public void setTbPeriodo(TbPeriodo tbPeriodo) {
        this.tbPeriodo = tbPeriodo;
    }

    public TbHistoricoLecturas getTbHistoricoLecturas() {
        return tbHistoricoLecturas;
    }

    public void setTbHistoricoLecturas(TbHistoricoLecturas tbHistoricoLecturas) {
        this.tbHistoricoLecturas = tbHistoricoLecturas;
    }

    /*   public TbConsumoFacturacion getTbConsumoFacturacion() {
    return tbConsumoFacturacion;
    }
    
    public void setTbConsumoFacturacion(TbConsumoFacturacion tbConsumoFacturacion) {
    this.tbConsumoFacturacion = tbConsumoFacturacion;
    }*/
    @Override
    public int hashCode() {
        int hash = 0;
        hash += (numHistoricoConsumo != null ? numHistoricoConsumo.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof TbHistoricoConsumos)) {
            return false;
        }
        TbHistoricoConsumos other = (TbHistoricoConsumos) object;
        if ((this.numHistoricoConsumo == null && other.numHistoricoConsumo != null) || (this.numHistoricoConsumo != null && !this.numHistoricoConsumo.equals(other.numHistoricoConsumo))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "entity.TbHistoricoConsumos[ numHistoricoConsumo=" + numHistoricoConsumo + " ]";
    }
}
