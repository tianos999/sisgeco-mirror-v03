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
@Table(name = "tb_consumo_atipico_inspeccion_externa")
@XmlRootElement
@NamedQueries({
    @NamedQuery(name = "TbConsumoAtipicoInspeccionExterna.findAll", query = "SELECT t FROM TbConsumoAtipicoInspeccionExterna t"),
    @NamedQuery(name = "TbConsumoAtipicoInspeccionExterna.findByIdCorrConsumoAtipicoInspeccionExterna", query = "SELECT t FROM TbConsumoAtipicoInspeccionExterna t WHERE t.idCorrConsumoAtipicoInspeccionExterna = :idCorrConsumoAtipicoInspeccionExterna"),
    @NamedQuery(name = "TbConsumoAtipicoInspeccionExterna.findByIdTipoInspeccionConsumoAtipicoT", query = "SELECT t FROM TbConsumoAtipicoInspeccionExterna t WHERE t.idTipoInspeccionConsumoAtipicoT = :idTipoInspeccionConsumoAtipicoT"),
    @NamedQuery(name = "TbConsumoAtipicoInspeccionExterna.findByFecha", query = "SELECT t FROM TbConsumoAtipicoInspeccionExterna t WHERE t.fecha = :fecha"),
    @NamedQuery(name = "TbConsumoAtipicoInspeccionExterna.findByHoraInicio", query = "SELECT t FROM TbConsumoAtipicoInspeccionExterna t WHERE t.horaInicio = :horaInicio"),
    @NamedQuery(name = "TbConsumoAtipicoInspeccionExterna.findByHoraFin", query = "SELECT t FROM TbConsumoAtipicoInspeccionExterna t WHERE t.horaFin = :horaFin"),
    @NamedQuery(name = "TbConsumoAtipicoInspeccionExterna.findByNumActa", query = "SELECT t FROM TbConsumoAtipicoInspeccionExterna t WHERE t.numActa = :numActa"),
    @NamedQuery(name = "TbConsumoAtipicoInspeccionExterna.findByFlagFugasVisibles", query = "SELECT t FROM TbConsumoAtipicoInspeccionExterna t WHERE t.flagFugasVisibles = :flagFugasVisibles"),
    @NamedQuery(name = "TbConsumoAtipicoInspeccionExterna.findByFlagFugasNoVisibles", query = "SELECT t FROM TbConsumoAtipicoInspeccionExterna t WHERE t.flagFugasNoVisibles = :flagFugasNoVisibles"),
    @NamedQuery(name = "TbConsumoAtipicoInspeccionExterna.findByFlagFugasReparadas", query = "SELECT t FROM TbConsumoAtipicoInspeccionExterna t WHERE t.flagFugasReparadas = :flagFugasReparadas"),
    @NamedQuery(name = "TbConsumoAtipicoInspeccionExterna.findByFlagInspeccionRealizada", query = "SELECT t FROM TbConsumoAtipicoInspeccionExterna t WHERE t.flagInspeccionRealizada = :flagInspeccionRealizada"),
    @NamedQuery(name = "TbConsumoAtipicoInspeccionExterna.findByObservaciones", query = "SELECT t FROM TbConsumoAtipicoInspeccionExterna t WHERE t.observaciones = :observaciones")})
public class TbConsumoAtipicoInspeccionExterna implements Serializable {

    private static final long serialVersionUID = 1L;
    @Id
    @Basic(optional = false)
    @Column(name = "id_corr_consumo_atipico_inspeccion_externa")
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "myGeneradorTbConsumoAtipicoInspeccionExterna")
    @SequenceGenerator(name = "myGeneradorTbConsumoAtipicoInspeccionExterna", sequenceName = "tb_consumo_atipico_inspeccion_id_corr_consumo_atipico_insp_seq1", allocationSize = 1)
    private Long idCorrConsumoAtipicoInspeccionExterna;
    @Column(name = "id_tipo_inspeccion_consumo_atipico_t")
    private String idTipoInspeccionConsumoAtipicoT;
    @Column(name = "fecha")
    @Temporal(TemporalType.DATE)
    private Date fecha;
    @Column(name = "hora_inicio")
    @Temporal(TemporalType.TIME)
    private Date horaInicio;
    @Column(name = "hora_fin")
    @Temporal(TemporalType.TIME)
    private Date horaFin;
    @Column(name = "num_acta")
    private Integer numActa;
    @Column(name = "flag_fugas_visibles")
    private Boolean flagFugasVisibles;
    @Column(name = "flag_fugas_no_visibles")
    private Boolean flagFugasNoVisibles;
    @Column(name = "flag_fugas_reparadas")
    private Boolean flagFugasReparadas;
    @Column(name = "flag_inspeccion_realizada")
    private Boolean flagInspeccionRealizada;
    @Column(name = "flag_causa_titular")
    private Boolean flagCausaTitular;
    @Column(name = "flag_causa_eps")
    private Boolean flagCausaEps;
    @Column(name = "flag_fuga_caja")
    private Boolean flagFugaCaja;
    @Column(name = "flag_fuga_caja_antes_medidor")
    private Boolean flagFugaCajaAntesMedidor;
    @Column(name = "flag_fuga_caja_despues_medidor")
    private Boolean flagFugaCajaDespuesMedidor;
    @Column(name = "observaciones")
    private String observaciones;
    @Column(name = "id_usuario_registro")
    private String idUsuarioRegistro;
    @Column(name = "fecha_registro")
    @Temporal(TemporalType.TIMESTAMP)
    private Date fechaRegistro;

    public TbConsumoAtipicoInspeccionExterna() {
    }

    public TbConsumoAtipicoInspeccionExterna(Long idCorrConsumoAtipicoInspeccionExterna) {
        this.idCorrConsumoAtipicoInspeccionExterna = idCorrConsumoAtipicoInspeccionExterna;
    }

    public Long getIdCorrConsumoAtipicoInspeccionExterna() {
        return idCorrConsumoAtipicoInspeccionExterna;
    }

    public void setIdCorrConsumoAtipicoInspeccionExterna(Long idCorrConsumoAtipicoInspeccionExterna) {
        this.idCorrConsumoAtipicoInspeccionExterna = idCorrConsumoAtipicoInspeccionExterna;
    }

    public String getIdTipoInspeccionConsumoAtipicoT() {
        return idTipoInspeccionConsumoAtipicoT;
    }

    public void setIdTipoInspeccionConsumoAtipicoT(String idTipoInspeccionConsumoAtipicoT) {
        this.idTipoInspeccionConsumoAtipicoT = idTipoInspeccionConsumoAtipicoT;
    }

    public Date getFecha() {
        return fecha;
    }

    public void setFecha(Date fecha) {
        this.fecha = fecha;
    }

    public Date getHoraInicio() {
        return horaInicio;
    }

    public void setHoraInicio(Date horaInicio) {
        this.horaInicio = horaInicio;
    }

    public Date getHoraFin() {
        return horaFin;
    }

    public void setHoraFin(Date horaFin) {
        this.horaFin = horaFin;
    }

    public Integer getNumActa() {
        return numActa;
    }

    public void setNumActa(Integer numActa) {
        this.numActa = numActa;
    }

    public Boolean getFlagFugasVisibles() {
        return flagFugasVisibles;
    }

    public void setFlagFugasVisibles(Boolean flagFugasVisibles) {
        this.flagFugasVisibles = flagFugasVisibles;
    }

    public Boolean getFlagFugasNoVisibles() {
        return flagFugasNoVisibles;
    }

    public void setFlagFugasNoVisibles(Boolean flagFugasNoVisibles) {
        this.flagFugasNoVisibles = flagFugasNoVisibles;
    }

    public Boolean getFlagFugasReparadas() {
        return flagFugasReparadas;
    }

    public void setFlagFugasReparadas(Boolean flagFugasReparadas) {
        this.flagFugasReparadas = flagFugasReparadas;
    }

    public Boolean getFlagInspeccionRealizada() {
        return flagInspeccionRealizada;
    }

    public void setFlagInspeccionRealizada(Boolean flagInspeccionRealizada) {
        this.flagInspeccionRealizada = flagInspeccionRealizada;
    }

    public Boolean getFlagCausaTitular() {
        return flagCausaTitular;
    }

    public void setFlagCausaTitular(Boolean flagCausaTitular) {
        this.flagCausaTitular = flagCausaTitular;
    }

    public Boolean getFlagCausaEps() {
        return flagCausaEps;
    }

    public void setFlagCausaEps(Boolean flagCausaEps) {
        this.flagCausaEps = flagCausaEps;
    }

    public String getObservaciones() {
        return observaciones;
    }

    public void setObservaciones(String observaciones) {
        this.observaciones = observaciones;
    }

    public Boolean getFlagFugaCaja() {
        return flagFugaCaja;
    }

    public void setFlagFugaCaja(Boolean flagFugaCaja) {
        this.flagFugaCaja = flagFugaCaja;
    }

    public Boolean getFlagFugaCajaAntesMedidor() {
        return flagFugaCajaAntesMedidor;
    }

    public void setFlagFugaCajaAntesMedidor(Boolean flagFugaCajaAntesMedidor) {
        this.flagFugaCajaAntesMedidor = flagFugaCajaAntesMedidor;
    }

    public Boolean getFlagFugaCajaDespuesMedidor() {
        return flagFugaCajaDespuesMedidor;
    }

    public void setFlagFugaCajaDespuesMedidor(Boolean flagFugaCajaDespuesMedidor) {
        this.flagFugaCajaDespuesMedidor = flagFugaCajaDespuesMedidor;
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
        hash += (idCorrConsumoAtipicoInspeccionExterna != null ? idCorrConsumoAtipicoInspeccionExterna.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof TbConsumoAtipicoInspeccionExterna)) {
            return false;
        }
        TbConsumoAtipicoInspeccionExterna other = (TbConsumoAtipicoInspeccionExterna) object;
        if ((this.idCorrConsumoAtipicoInspeccionExterna == null && other.idCorrConsumoAtipicoInspeccionExterna != null) || (this.idCorrConsumoAtipicoInspeccionExterna != null && !this.idCorrConsumoAtipicoInspeccionExterna.equals(other.idCorrConsumoAtipicoInspeccionExterna))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "comercial.entity.TbConsumoAtipicoInspeccionExterna[ idCorrConsumoAtipicoInspeccionExterna=" + idCorrConsumoAtipicoInspeccionExterna + " ]";
    }

}
