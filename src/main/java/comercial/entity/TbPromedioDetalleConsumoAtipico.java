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
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import javax.xml.bind.annotation.XmlRootElement;

/**
 *
 * @author LuisGabriel
 */
@Entity
@Table(name = "tb_promedio_detalle_consumo_atipico")
@XmlRootElement
@NamedQueries({
    @NamedQuery(name = "TbPromedioDetalleConsumoAtipico.findAll", query = "SELECT t FROM TbPromedioDetalleConsumoAtipico t"),
    @NamedQuery(name = "TbPromedioDetalleConsumoAtipico.findByIdCorrPromedioDetalleConsumoAtipico", query = "SELECT t FROM TbPromedioDetalleConsumoAtipico t WHERE t.idCorrPromedioDetalleConsumoAtipico = :idCorrPromedioDetalleConsumoAtipico"),
    @NamedQuery(name = "TbPromedioDetalleConsumoAtipico.findByIdCorrConsumoAtipicoPeriodo", query = "SELECT t FROM TbPromedioDetalleConsumoAtipico t WHERE t.idCorrConsumoAtipicoPeriodo = :idCorrConsumoAtipicoPeriodo"),
    @NamedQuery(name = "TbPromedioDetalleConsumoAtipico.findByIdTipoPromedioGuardadoT", query = "SELECT t FROM TbPromedioDetalleConsumoAtipico t WHERE t.idTipoPromedioGuardadoT = :idTipoPromedioGuardadoT"),
    @NamedQuery(name = "TbPromedioDetalleConsumoAtipico.findByIdPeriodoAnio", query = "SELECT t FROM TbPromedioDetalleConsumoAtipico t WHERE t.idPeriodoAnio = :idPeriodoAnio"),
    @NamedQuery(name = "TbPromedioDetalleConsumoAtipico.findByIdPeriodoMes", query = "SELECT t FROM TbPromedioDetalleConsumoAtipico t WHERE t.idPeriodoMes = :idPeriodoMes"),
    @NamedQuery(name = "TbPromedioDetalleConsumoAtipico.findByConsumo", query = "SELECT t FROM TbPromedioDetalleConsumoAtipico t WHERE t.consumo = :consumo"),
    @NamedQuery(name = "TbPromedioDetalleConsumoAtipico.findByOrdenConsumoDiferenciaLecturaValida", query = "SELECT t FROM TbPromedioDetalleConsumoAtipico t WHERE t.ordenConsumoDiferenciaLecturaValida = :ordenConsumoDiferenciaLecturaValida"),
    @NamedQuery(name = "TbPromedioDetalleConsumoAtipico.findByFechaRegistro", query = "SELECT t FROM TbPromedioDetalleConsumoAtipico t WHERE t.fechaRegistro = :fechaRegistro")})
public class TbPromedioDetalleConsumoAtipico implements Serializable {

    private static final long serialVersionUID = 1L;
    @Id
    @Basic(optional = false)
    @Column(name = "id_corr_promedio_detalle_consumo_atipico")
    @GeneratedValue(strategy = GenerationType.SEQUENCE,generator="myGeneradorTbPromedioDetalleConsumoAtipico")
    @SequenceGenerator(name="myGeneradorTbPromedioDetalleConsumoAtipico", sequenceName="tb_promedio_detalle_consumo_a_id_corr_promedio_detalle_cons_seq",allocationSize=1)
    private Long idCorrPromedioDetalleConsumoAtipico;
    @Column(name = "id_corr_consumo_atipico_periodo")
    private Long idCorrConsumoAtipicoPeriodo;
    @Column(name = "id_tipo_promedio_guardado_t")
    private String idTipoPromedioGuardadoT;
    @Column(name = "id_periodo_anio")
    private int idPeriodoAnio;
    @Column(name = "id_periodo_mes")
    private int idPeriodoMes;
    @Column(name = "consumo")
    private Integer consumo;
    @Column(name = "orden_consumo_diferencia_lectura_valida")
    private Integer ordenConsumoDiferenciaLecturaValida;
    @Column(name = "id_origen_consumo_t")
    private String idOrigenConsumoT;
    @Column(name = "flag_reclamado")
    private Boolean flagReclamado;
    @Column(name = "id_corr_reclamo")
    private Long idCorrReclamo;
    @Column(name = "flag_refacturado_nota")
    private Boolean flagRefacturadoNota;
    @Column(name = "flag_refacturado_prefacturacion")
    private Boolean flagRefacturadoPrefacturacion;
    @Column(name = "fecha_registro")
    @Temporal(TemporalType.TIMESTAMP)
    private Date fechaRegistro;
    @Column(name = "id_usuario_registro")
    private String idUsuarioRegistro;

    public TbPromedioDetalleConsumoAtipico() {
    }

    public TbPromedioDetalleConsumoAtipico(Long idCorrPromedioDetalleConsumoAtipico) {
        this.idCorrPromedioDetalleConsumoAtipico = idCorrPromedioDetalleConsumoAtipico;
    }

    public TbPromedioDetalleConsumoAtipico(Long idCorrPromedioDetalleConsumoAtipico, int idPeriodoAnio, int idPeriodoMes, int consumo, int ordenConsumoDiferenciaLecturaValida) {
        this.idCorrPromedioDetalleConsumoAtipico = idCorrPromedioDetalleConsumoAtipico;
        this.idPeriodoAnio = idPeriodoAnio;
        this.idPeriodoMes = idPeriodoMes;
        this.consumo = consumo;
        this.ordenConsumoDiferenciaLecturaValida = ordenConsumoDiferenciaLecturaValida;
    }

    public Long getIdCorrPromedioDetalleConsumoAtipico() {
        return idCorrPromedioDetalleConsumoAtipico;
    }

    public void setIdCorrPromedioDetalleConsumoAtipico(Long idCorrPromedioDetalleConsumoAtipico) {
        this.idCorrPromedioDetalleConsumoAtipico = idCorrPromedioDetalleConsumoAtipico;
    }

    public Long getIdCorrConsumoAtipicoPeriodo() {
        return idCorrConsumoAtipicoPeriodo;
    }

    public void setIdCorrConsumoAtipicoPeriodo(Long idCorrConsumoAtipicoPeriodo) {
        this.idCorrConsumoAtipicoPeriodo = idCorrConsumoAtipicoPeriodo;
    }

    public String getIdTipoPromedioGuardadoT() {
        return idTipoPromedioGuardadoT;
    }

    public void setIdTipoPromedioGuardadoT(String idTipoPromedioGuardadoT) {
        this.idTipoPromedioGuardadoT = idTipoPromedioGuardadoT;
    }

    public int getIdPeriodoAnio() {
        return idPeriodoAnio;
    }

    public void setIdPeriodoAnio(int idPeriodoAnio) {
        this.idPeriodoAnio = idPeriodoAnio;
    }

    public int getIdPeriodoMes() {
        return idPeriodoMes;
    }

    public void setIdPeriodoMes(int idPeriodoMes) {
        this.idPeriodoMes = idPeriodoMes;
    }

    public Integer getConsumo() {
        return consumo;
    }

    public void setConsumo(Integer consumo) {
        this.consumo = consumo;
    }

    public Integer getOrdenConsumoDiferenciaLecturaValida() {
        return ordenConsumoDiferenciaLecturaValida;
    }

    public void setOrdenConsumoDiferenciaLecturaValida(Integer ordenConsumoDiferenciaLecturaValida) {
        this.ordenConsumoDiferenciaLecturaValida = ordenConsumoDiferenciaLecturaValida;
    }

    public String getIdOrigenConsumoT() {
        return idOrigenConsumoT;
    }

    public void setIdOrigenConsumoT(String idOrigenConsumoT) {
        this.idOrigenConsumoT = idOrigenConsumoT;
    }

    public Boolean getFlagReclamado() {
        return flagReclamado;
    }

    public void setFlagReclamado(Boolean flagReclamado) {
        this.flagReclamado = flagReclamado;
    }

    public Long getIdCorrReclamo() {
        return idCorrReclamo;
    }

    public void setIdCorrReclamo(Long idCorrReclamo) {
        this.idCorrReclamo = idCorrReclamo;
    }

    public Boolean getFlagRefacturadoNota() {
        return flagRefacturadoNota;
    }

    public void setFlagRefacturadoNota(Boolean flagRefacturadoNota) {
        this.flagRefacturadoNota = flagRefacturadoNota;
    }

    public Boolean getFlagRefacturadoPrefacturacion() {
        return flagRefacturadoPrefacturacion;
    }

    public void setFlagRefacturadoPrefacturacion(Boolean flagRefacturadoPrefacturacion) {
        this.flagRefacturadoPrefacturacion = flagRefacturadoPrefacturacion;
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

    @Override
    public int hashCode() {
        int hash = 0;
        hash += (idCorrPromedioDetalleConsumoAtipico != null ? idCorrPromedioDetalleConsumoAtipico.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof TbPromedioDetalleConsumoAtipico)) {
            return false;
        }
        TbPromedioDetalleConsumoAtipico other = (TbPromedioDetalleConsumoAtipico) object;
        if ((this.idCorrPromedioDetalleConsumoAtipico == null && other.idCorrPromedioDetalleConsumoAtipico != null) || (this.idCorrPromedioDetalleConsumoAtipico != null && !this.idCorrPromedioDetalleConsumoAtipico.equals(other.idCorrPromedioDetalleConsumoAtipico))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "comercial.entity.TbPromedioDetalleConsumoAtipico[ idCorrPromedioDetalleConsumoAtipico=" + idCorrPromedioDetalleConsumoAtipico + " ]";
    }
    
}
