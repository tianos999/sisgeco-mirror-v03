/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package comercial.entity;

import java.io.Serializable;
import java.util.Date;
import java.util.List;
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
import jakarta.persistence.OneToMany;
import jakarta.persistence.SequenceGenerator;
import jakarta.persistence.Table;
import jakarta.persistence.Temporal;
import jakarta.persistence.TemporalType;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import javax.xml.bind.annotation.XmlRootElement;

/**
 *
 * @author LuisGabriel
 */
@Entity
@Table(name = "tb_informe_consumo_atipico_mes")
@XmlRootElement
@NamedQueries({
    @NamedQuery(name = "TbInformeConsumoAtipicoMes.findAll", query = "SELECT t FROM TbInformeConsumoAtipicoMes t"),
    @NamedQuery(name = "TbInformeConsumoAtipicoMes.findByIdCorrInformeConsumoAtipicoMeses", query = "SELECT t FROM TbInformeConsumoAtipicoMes t WHERE t.idCorrInformeConsumoAtipicoMes = :idCorrInformeConsumoAtipicoMes"),
    @NamedQuery(name = "TbInformeConsumoAtipicoMes.findByIdPeriodoMes", query = "SELECT t FROM TbInformeConsumoAtipicoMes t WHERE t.idPeriodoMes = :idPeriodoMes"),
    @NamedQuery(name = "TbInformeConsumoAtipicoMes.findByIdPeriodoAnio", query = "SELECT t FROM TbInformeConsumoAtipicoMes t WHERE t.idPeriodoAnio = :idPeriodoAnio"),
    @NamedQuery(name = "TbInformeConsumoAtipicoMes.findByFechaLecturaAnterior", query = "SELECT t FROM TbInformeConsumoAtipicoMes t WHERE t.fechaLecturaAnterior = :fechaLecturaAnterior"),
    @NamedQuery(name = "TbInformeConsumoAtipicoMes.findByLecturaAnterior", query = "SELECT t FROM TbInformeConsumoAtipicoMes t WHERE t.lecturaAnterior = :lecturaAnterior"),
    @NamedQuery(name = "TbInformeConsumoAtipicoMes.findByFechaLecturaActual", query = "SELECT t FROM TbInformeConsumoAtipicoMes t WHERE t.fechaLecturaActual = :fechaLecturaActual"),
    @NamedQuery(name = "TbInformeConsumoAtipicoMes.findByLecturaActual", query = "SELECT t FROM TbInformeConsumoAtipicoMes t WHERE t.lecturaActual = :lecturaActual"),
    @NamedQuery(name = "TbInformeConsumoAtipicoMes.findByDiferenciaLecturas", query = "SELECT t FROM TbInformeConsumoAtipicoMes t WHERE t.diferenciaLecturas = :diferenciaLecturas"),
    @NamedQuery(name = "TbInformeConsumoAtipicoMes.findByPromedioValido", query = "SELECT t FROM TbInformeConsumoAtipicoMes t WHERE t.promedioValido = :promedioValido"),
    @NamedQuery(name = "TbInformeConsumoAtipicoMes.findBySumaConsumoAsignado", query = "SELECT t FROM TbInformeConsumoAtipicoMes t WHERE t.sumaConsumoAsignado = :sumaConsumoAsignado"),
    @NamedQuery(name = "TbInformeConsumoAtipicoMes.findByObservaciones", query = "SELECT t FROM TbInformeConsumoAtipicoMes t WHERE t.observaciones = :observaciones"),
    @NamedQuery(name = "TbInformeConsumoAtipicoMes.findByFechaDeterminacionConsumoAtipico", query = "SELECT t FROM TbInformeConsumoAtipicoMes t WHERE t.fechaDeterminacionConsumoAtipico = :fechaDeterminacionConsumoAtipico"),
    @NamedQuery(name = "TbInformeConsumoAtipicoMes.findByFechaVerificacionConsumoAtipico", query = "SELECT t FROM TbInformeConsumoAtipicoMes t WHERE t.fechaVerificacionConsumoAtipico = :fechaVerificacionConsumoAtipico"),
    @NamedQuery(name = "TbInformeConsumoAtipicoMes.findByIdConclusionConsumoAtipicoT", query = "SELECT t FROM TbInformeConsumoAtipicoMes t WHERE t.idConclusionConsumoAtipicoT = :idConclusionConsumoAtipicoT")})
public class TbInformeConsumoAtipicoMes implements Serializable {

    private static final long serialVersionUID = 1L;
    @Id
    @Basic(optional = false)
    @Column(name = "id_corr_informe_consumo_atipico_mes")
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "myGeneradorTbInformeConsumoAtipicoMes")
    @SequenceGenerator(name = "myGeneradorTbInformeConsumoAtipicoMes", sequenceName = "tb_informe_consumo_atipico_me_id_corr_informe_consumo_atipi_seq", allocationSize = 1)
    private Long idCorrInformeConsumoAtipicoMes;
    @Basic(optional = false)
    @NotNull
    @Column(name = "id_periodo_mes")
    private int idPeriodoMes;
    @Basic(optional = false)
    @NotNull
    @Column(name = "id_periodo_anio")
    private int idPeriodoAnio;
    @Column(name = "fecha_lectura_anterior")
    @Temporal(TemporalType.DATE)
    private Date fechaLecturaAnterior;
    @Column(name = "lectura_anterior")
    private Integer lecturaAnterior;
    @Column(name = "fecha_lectura_actual")
    @Temporal(TemporalType.DATE)
    private Date fechaLecturaActual;
    @Column(name = "lectura_actual")
    private Integer lecturaActual;
    @Column(name = "diferencia_lecturas")
    private Integer diferenciaLecturas;
    @Column(name = "promedio_valido")
    private Integer promedioValido;
    @Column(name = "suma_consumo_asignado")
    private Integer sumaConsumoAsignado;
    @Size(max = 2147483647)
    @Column(name = "observaciones")
    private String observaciones;
    @Column(name = "fecha_determinacion_consumo_atipico")
    @Temporal(TemporalType.DATE)
    private Date fechaDeterminacionConsumoAtipico;
    @Column(name = "fecha_verificacion_consumo_atipico")
    @Temporal(TemporalType.DATE)
    private Date fechaVerificacionConsumoAtipico;
    @Size(max = 5)
    @Column(name = "id_conclusion_consumo_atipico_t")
    private String idConclusionConsumoAtipicoT;
    @JoinColumn(name = "id_corr_informe_consumo_atipico", referencedColumnName = "id_corr_informe_consumo_atipico")
    @ManyToOne(optional = false)
    private TbInformeConsumoAtipico idCorrInformeConsumoAtipico;
    @OneToMany(cascade = CascadeType.ALL, mappedBy = "idCorrInformeConsumoAtipicoMes")
    private List<TbInformeConsumoAtipicoHistoricoConsumos> tbInformeConsumoAtipicoHistoricoConsumos;
    @Column(name = "flag_atipica")
    private Boolean flagAtipica;
    
    public TbInformeConsumoAtipicoMes() {
    }

    public TbInformeConsumoAtipicoMes(Long idCorrInformeConsumoAtipicoMes) {
        this.idCorrInformeConsumoAtipicoMes = idCorrInformeConsumoAtipicoMes;
    }

    public TbInformeConsumoAtipicoMes(Long idCorrInformeConsumoAtipicoMes, int idPeriodoMes, int idPeriodoAnio) {
        this.idCorrInformeConsumoAtipicoMes = idCorrInformeConsumoAtipicoMes;
        this.idPeriodoMes = idPeriodoMes;
        this.idPeriodoAnio = idPeriodoAnio;
    }

    public Long getIdCorrInformeConsumoAtipicoMes() {
        return idCorrInformeConsumoAtipicoMes;
    }

    public void setIdCorrInformeConsumoAtipicoMes(Long idCorrInformeConsumoAtipicoMes) {
        this.idCorrInformeConsumoAtipicoMes = idCorrInformeConsumoAtipicoMes;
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

    public Date getFechaLecturaAnterior() {
        return fechaLecturaAnterior;
    }

    public void setFechaLecturaAnterior(Date fechaLecturaAnterior) {
        this.fechaLecturaAnterior = fechaLecturaAnterior;
    }

    public Integer getLecturaAnterior() {
        return lecturaAnterior;
    }

    public void setLecturaAnterior(Integer lecturaAnterior) {
        this.lecturaAnterior = lecturaAnterior;
    }

    public Date getFechaLecturaActual() {
        return fechaLecturaActual;
    }

    public void setFechaLecturaActual(Date fechaLecturaActual) {
        this.fechaLecturaActual = fechaLecturaActual;
    }

    public Integer getLecturaActual() {
        return lecturaActual;
    }

    public void setLecturaActual(Integer lecturaActual) {
        this.lecturaActual = lecturaActual;
    }

    public Integer getDiferenciaLecturas() {
        return diferenciaLecturas;
    }

    public void setDiferenciaLecturas(Integer diferenciaLecturas) {
        this.diferenciaLecturas = diferenciaLecturas;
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

    public TbInformeConsumoAtipico getIdCorrInformeConsumoAtipico() {
        return idCorrInformeConsumoAtipico;
    }

    public void setIdCorrInformeConsumoAtipico(TbInformeConsumoAtipico idCorrInformeConsumoAtipico) {
        this.idCorrInformeConsumoAtipico = idCorrInformeConsumoAtipico;
    }

    public List<TbInformeConsumoAtipicoHistoricoConsumos> getTbInformeConsumoAtipicoHistoricoConsumos() {
        return tbInformeConsumoAtipicoHistoricoConsumos;
    }

    public void setTbInformeConsumoAtipicoHistoricoConsumos(List<TbInformeConsumoAtipicoHistoricoConsumos> tbInformeConsumoAtipicoHistoricoConsumos) {
        this.tbInformeConsumoAtipicoHistoricoConsumos = tbInformeConsumoAtipicoHistoricoConsumos;
    }

    public Boolean getFlagAtipica() {
        return flagAtipica;
    }

    public void setFlagAtipica(Boolean flagAtipica) {
        this.flagAtipica = flagAtipica;
    }

    @Override
    public int hashCode() {
        int hash = 0;
        hash += (idCorrInformeConsumoAtipicoMes != null ? idCorrInformeConsumoAtipicoMes.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof TbInformeConsumoAtipicoMes)) {
            return false;
        }
        TbInformeConsumoAtipicoMes other = (TbInformeConsumoAtipicoMes) object;
        if ((this.idCorrInformeConsumoAtipicoMes == null && other.idCorrInformeConsumoAtipicoMes != null) || (this.idCorrInformeConsumoAtipicoMes != null && !this.idCorrInformeConsumoAtipicoMes.equals(other.idCorrInformeConsumoAtipicoMes))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "comercial.entity.TbInformeConsumoAtipicoMes[ idCorrInformeConsumoAtipicoMes=" + idCorrInformeConsumoAtipicoMes + " ]";
    }

}
