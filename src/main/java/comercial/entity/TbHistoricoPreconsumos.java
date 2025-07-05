/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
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
import javax.xml.bind.annotation.XmlRootElement;

/**
 *
 * @author jacostap
 */
@Entity
@Table(name = "tb_historico_preconsumos")
@XmlRootElement
@NamedQueries({
    @NamedQuery(name = "TbHistoricoPreconsumos.findAll", query = "SELECT t FROM TbHistoricoPreconsumos t"),
    @NamedQuery(name = "TbHistoricoPreconsumos.findByNumHistoricoPreconsumo", query = "SELECT t FROM TbHistoricoPreconsumos t WHERE t.numHistoricoPreconsumo = :numHistoricoPreconsumo"),
    @NamedQuery(name = "TbHistoricoPreconsumos.findByUnidadUsoSubcategoria", query = "SELECT t FROM TbHistoricoPreconsumos t WHERE t.unidadUsoSubcategoria = :unidadUsoSubcategoria"),
    @NamedQuery(name = "TbHistoricoPreconsumos.findByIdOrigenConsumoT", query = "SELECT t FROM TbHistoricoPreconsumos t WHERE t.idOrigenConsumoT = :idOrigenConsumoT"),
    @NamedQuery(name = "TbHistoricoPreconsumos.findByConsumoAguaReal", query = "SELECT t FROM TbHistoricoPreconsumos t WHERE t.consumoAguaReal = :consumoAguaReal"),
    @NamedQuery(name = "TbHistoricoPreconsumos.findByConsumoAguaFacturable", query = "SELECT t FROM TbHistoricoPreconsumos t WHERE t.consumoAguaFacturable = :consumoAguaFacturable"),
    @NamedQuery(name = "TbHistoricoPreconsumos.findByConsumoAguaDiferencial", query = "SELECT t FROM TbHistoricoPreconsumos t WHERE t.consumoAguaDiferencial = :consumoAguaDiferencial"),
    @NamedQuery(name = "TbHistoricoPreconsumos.findByConsumoDesague", query = "SELECT t FROM TbHistoricoPreconsumos t WHERE t.consumoDesague = :consumoDesague"),
    @NamedQuery(name = "TbHistoricoPreconsumos.findByIdServicioContratadoT", query = "SELECT t FROM TbHistoricoPreconsumos t WHERE t.idServicioContratadoT = :idServicioContratadoT"),
    @NamedQuery(name = "TbHistoricoPreconsumos.findByConsumoAguaPorAreaComunFlag", query = "SELECT t FROM TbHistoricoPreconsumos t WHERE t.consumoAguaPorAreaComunFlag = :consumoAguaPorAreaComunFlag"),
    @NamedQuery(name = "TbHistoricoPreconsumos.findByIdServicioConsumoGeneradoT", query = "SELECT t FROM TbHistoricoPreconsumos t WHERE t.idServicioConsumoGeneradoT = :idServicioConsumoGeneradoT"),
    @NamedQuery(name = "TbHistoricoPreconsumos.findByFlagAnulado", query = "SELECT t FROM TbHistoricoPreconsumos t WHERE t.flagAnulado = :flagAnulado"),
    @NamedQuery(name = "TbHistoricoPreconsumos.findByNumHistoricoLecturaAnterior", query = "SELECT t FROM TbHistoricoPreconsumos t WHERE t.numHistoricoLecturaAnterior = :numHistoricoLecturaAnterior"),
    @NamedQuery(name = "TbHistoricoPreconsumos.findByLecturaActual", query = "SELECT t FROM TbHistoricoPreconsumos t WHERE t.lecturaActual = :lecturaActual"),
    @NamedQuery(name = "TbHistoricoPreconsumos.findByLecturaAnterior", query = "SELECT t FROM TbHistoricoPreconsumos t WHERE t.lecturaAnterior = :lecturaAnterior"),
    @NamedQuery(name = "TbHistoricoPreconsumos.findByIdPuntoQuiebre", query = "SELECT t FROM TbHistoricoPreconsumos t WHERE t.idPuntoQuiebre = :idPuntoQuiebre"),
    @NamedQuery(name = "TbHistoricoPreconsumos.findByIdTipoVolumenPromedioT", query = "SELECT t FROM TbHistoricoPreconsumos t WHERE t.idTipoVolumenPromedioT = :idTipoVolumenPromedioT"),
    @NamedQuery(name = "TbHistoricoPreconsumos.findByConsumoAguaPorAreaComun", query = "SELECT t FROM TbHistoricoPreconsumos t WHERE t.consumoAguaPorAreaComun = :consumoAguaPorAreaComun")})
public class TbHistoricoPreconsumos implements Serializable {

    private static final long serialVersionUID = 1L;
    @Id    
    @Basic(optional = false)
    @Column(name = "num_historico_preconsumo")
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "myGeneradorTbHistoricoPreconsumos")
    @SequenceGenerator(name = "myGeneradorTbHistoricoPreconsumos", sequenceName = "tb_historico_preconsumos_num_historico_preconsumo_seq", allocationSize = 1)
    private Long numHistoricoPreconsumo;
    @Basic(optional = false)
    @Column(name = "unidad_uso_subcategoria")
    private String unidadUsoSubcategoria;
    @Basic(optional = false)
    @Column(name = "id_origen_consumo_t")
    private String idOrigenConsumoT;
    @Basic(optional = false)
    @Column(name = "consumo_agua_real")
    private int consumoAguaReal;
    @Basic(optional = false)
    @Column(name = "consumo_agua_facturable")
    private int consumoAguaFacturable;
    @Basic(optional = false)
    @Column(name = "consumo_agua_diferencial")
    private int consumoAguaDiferencial;
    @Basic(optional = false)
    @Column(name = "consumo_desague")
    private int consumoDesague;
    @Basic(optional = false)
    @Column(name = "id_servicio_contratado_t")
    private String idServicioContratadoT;
    @Basic(optional = false)
    @Column(name = "consumo_agua_por_area_comun_flag")
    private boolean consumoAguaPorAreaComunFlag;
    @Basic(optional = false)
    @Column(name = "id_servicio_consumo_generado_t")
    private String idServicioConsumoGeneradoT;
    @Basic(optional = false)
    @Column(name = "flag_anulado")
    private boolean flagAnulado;
    @Column(name = "num_historico_lectura_anterior")
    private Long numHistoricoLecturaAnterior;
    @Column(name = "lectura_actual")
    private Long lecturaActual;
    @Column(name = "lectura_anterior")
    private Long lecturaAnterior;
    @Column(name = "id_punto_quiebre")
    private Integer idPuntoQuiebre;
    @Column(name = "id_tipo_volumen_promedio_t")
    private String idTipoVolumenPromedioT;
    // @Max(value=?)  @Min(value=?)//if you know range of your decimal fields consider using these annotations to enforce field validation
    @Basic(optional = false)
    @Column(name = "consumo_agua_por_area_comun")
    private BigDecimal consumoAguaPorAreaComun;
    @Column(name = "dni_usuario")
    private String dniUsuario;
    @Column(name = "fecha_generacion")
    @Temporal(TemporalType.DATE)
    private Date fechaGeneracion;
    @Column(name = "dias_lectura")
    private Integer diasLectura;
    @Basic(optional = false)
    @Column(name = "suministro_con_medicion")
    private boolean suministroConMedicion;
    @Basic(optional = false)
    @Column(name = "flag_aplico_regimen_gradualidad")
    private boolean flagAplicoRegimenGradualidad;
    @Column(name = "prorrateo_uu")
    private BigDecimal prorrateoUu;
    @JoinColumn(name = "num_historico_lectura", referencedColumnName = "num_historico_lectura")
    @ManyToOne
    private TbHistoricoLecturas tbHistoricoLecturas;
    @JoinColumns({
        @JoinColumn(name = "id_periodo_anio", referencedColumnName = "id_periodo_anio"),
        @JoinColumn(name = "id_periodo_mes", referencedColumnName = "id_periodo_mes")})
    @ManyToOne(optional = false)
    private TbPeriodo tbPeriodo;
    @JoinColumn(name = "num_inscripcion", referencedColumnName = "num_inscripcion")
    @ManyToOne(optional = false)
    private TbSuministro tbSuministro;
    @JoinColumn(name = "num_unidad_uso", referencedColumnName = "num_unidad_uso")
    @ManyToOne(optional = false)
    private TbUnidadUso tbUnidadUso;

    public TbHistoricoPreconsumos() {
    }

    public TbHistoricoPreconsumos(Long numHistoricoPreconsumo) {
        this.numHistoricoPreconsumo = numHistoricoPreconsumo;
    }

    public TbHistoricoPreconsumos(Long numHistoricoPreconsumo, String unidadUsoSubcategoria, String idOrigenConsumoT, int consumoAguaReal, int consumoAguaFacturable, int consumoAguaDiferencial, int consumoDesague, String idServicioContratadoT, boolean consumoAguaPorAreaComunFlag, String idServicioConsumoGeneradoT, boolean flagAnulado, BigDecimal consumoAguaPorAreaComun) {
        this.numHistoricoPreconsumo = numHistoricoPreconsumo;
        this.unidadUsoSubcategoria = unidadUsoSubcategoria;
        this.idOrigenConsumoT = idOrigenConsumoT;
        this.consumoAguaReal = consumoAguaReal;
        this.consumoAguaFacturable = consumoAguaFacturable;
        this.consumoAguaDiferencial = consumoAguaDiferencial;
        this.consumoDesague = consumoDesague;
        this.idServicioContratadoT = idServicioContratadoT;
        this.consumoAguaPorAreaComunFlag = consumoAguaPorAreaComunFlag;
        this.idServicioConsumoGeneradoT = idServicioConsumoGeneradoT;
        this.flagAnulado = flagAnulado;
        this.consumoAguaPorAreaComun = consumoAguaPorAreaComun;
    }

    public Long getNumHistoricoPreconsumo() {
        return numHistoricoPreconsumo;
    }

    public void setNumHistoricoPreconsumo(Long numHistoricoPreconsumo) {
        this.numHistoricoPreconsumo = numHistoricoPreconsumo;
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

    public Long getNumHistoricoLecturaAnterior() {
        return numHistoricoLecturaAnterior;
    }

    public void setNumHistoricoLecturaAnterior(Long numHistoricoLecturaAnterior) {
        this.numHistoricoLecturaAnterior = numHistoricoLecturaAnterior;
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

    public Integer getIdPuntoQuiebre() {
        return idPuntoQuiebre;
    }

    public void setIdPuntoQuiebre(Integer idPuntoQuiebre) {
        this.idPuntoQuiebre = idPuntoQuiebre;
    }

    public String getIdTipoVolumenPromedioT() {
        return idTipoVolumenPromedioT;
    }

    public void setIdTipoVolumenPromedioT(String idTipoVolumenPromedioT) {
        this.idTipoVolumenPromedioT = idTipoVolumenPromedioT;
    }

    public BigDecimal getConsumoAguaPorAreaComun() {
        return consumoAguaPorAreaComun;
    }

    public void setConsumoAguaPorAreaComun(BigDecimal consumoAguaPorAreaComun) {
        this.consumoAguaPorAreaComun = consumoAguaPorAreaComun;
    }
    
    public String getDniUsuario() {
        return dniUsuario;
    }

    public void setDniUsuario(String dniUsuario) {
        this.dniUsuario = dniUsuario;
    }
    
    public Date getFechaGeneracion() {
        return fechaGeneracion;
    }

    public void setFechaGeneracion(Date fechaGeneracion) {
        this.fechaGeneracion = fechaGeneracion;
    }
    
    public Integer getDiasLectura() {
        return diasLectura;
    }

    public void setDiasLectura(Integer diasLectura) {
        this.diasLectura = diasLectura;
    }
    
    public boolean getSuministroConMedicion() {
        return suministroConMedicion;
    }

    public void setSuministroConMedicion(boolean suministroConMedicion) {
        this.suministroConMedicion = suministroConMedicion;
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
    
    public TbHistoricoLecturas getTbHistoricoLecturas() {
        return tbHistoricoLecturas;
    }

    public void setTbHistoricoLecturas(TbHistoricoLecturas tbHistoricoLecturas) {
        this.tbHistoricoLecturas = tbHistoricoLecturas;
    }

    public TbPeriodo getTbPeriodo() {
        return tbPeriodo;
    }

    public void setTbPeriodo(TbPeriodo tbPeriodo) {
        this.tbPeriodo = tbPeriodo;
    }

    public TbSuministro getTbSuministro() {
        return tbSuministro;
    }

    public void setTbSuministro(TbSuministro tbSuministro) {
        this.tbSuministro = tbSuministro;
    }

    public TbUnidadUso getTbUnidadUso() {
        return tbUnidadUso;
    }

    public void setTbUnidadUso(TbUnidadUso tbUnidadUso) {
        this.tbUnidadUso = tbUnidadUso;
    }

    @Override
    public int hashCode() {
        int hash = 0;
        hash += (numHistoricoPreconsumo != null ? numHistoricoPreconsumo.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof TbHistoricoPreconsumos)) {
            return false;
        }
        TbHistoricoPreconsumos other = (TbHistoricoPreconsumos) object;
        if ((this.numHistoricoPreconsumo == null && other.numHistoricoPreconsumo != null) || (this.numHistoricoPreconsumo != null && !this.numHistoricoPreconsumo.equals(other.numHistoricoPreconsumo))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "entidades.TbHistoricoPreconsumos[ numHistoricoPreconsumo=" + numHistoricoPreconsumo + " ]";
    }
    
}
