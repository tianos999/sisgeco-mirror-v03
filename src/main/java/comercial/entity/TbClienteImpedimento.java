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
import jakarta.persistence.JoinColumn;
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
@Table(name = "tb_cliente_impedimento")
@XmlRootElement
@NamedQueries({
    @NamedQuery(name = "TbClienteImpedimento.findAll", query = "SELECT t FROM TbClienteImpedimento t"),
    @NamedQuery(name = "TbClienteImpedimento.findByIdCorrClienteImpedimento", query = "SELECT t FROM TbClienteImpedimento t WHERE t.idCorrClienteImpedimento = :idCorrClienteImpedimento"),
    @NamedQuery(name = "TbClienteImpedimento.findByIdPeriodoAnio", query = "SELECT t FROM TbClienteImpedimento t WHERE t.idPeriodoAnio = :idPeriodoAnio"),
    @NamedQuery(name = "TbClienteImpedimento.findByIdPeriodoMes", query = "SELECT t FROM TbClienteImpedimento t WHERE t.idPeriodoMes = :idPeriodoMes"),
    @NamedQuery(name = "TbClienteImpedimento.findByFechaImpedimento", query = "SELECT t FROM TbClienteImpedimento t WHERE t.fechaImpedimento = :fechaImpedimento"),
    @NamedQuery(name = "TbClienteImpedimento.findBySubsanado", query = "SELECT t FROM TbClienteImpedimento t WHERE t.subsanado = :subsanado"),
    @NamedQuery(name = "TbClienteImpedimento.findByFechaSubsanacion", query = "SELECT t FROM TbClienteImpedimento t WHERE t.fechaSubsanacion = :fechaSubsanacion"),
    @NamedQuery(name = "TbClienteImpedimento.findByObservacionSubsanacion", query = "SELECT t FROM TbClienteImpedimento t WHERE t.observacionSubsanacion = :observacionSubsanacion"),
    @NamedQuery(name = "TbClienteImpedimento.findByNumInscripcion", query = "SELECT t FROM TbClienteImpedimento t WHERE t.tbSuministro.numInscripcion = :numInscripcion"),
    @NamedQuery(name = "TbClienteImpedimento.findUltimoImpedimentoNumInscripcion", query = "SELECT t FROM TbClienteImpedimento t WHERE t.tbSuministro.numInscripcion = :numInscripcion order by t.idCorrClienteImpedimento desc")})
public class TbClienteImpedimento implements Serializable {
    private static final long serialVersionUID = 1L;
    @Id
    @Basic(optional = false)
    @Column(name = "id_corr_cliente_impedimento")
    @GeneratedValue(strategy = GenerationType.SEQUENCE,generator="myGeneradorTbClienteImpedimento")
    @SequenceGenerator(name="myGeneradorTbClienteImpedimento", sequenceName="tb_cliente_impedimento_id_corr_cliente_impedimento_seq",allocationSize=1)
    private Long idCorrClienteImpedimento;
    @Basic(optional = false)
    @Column(name = "id_periodo_anio")
    private Integer idPeriodoAnio;
    @Basic(optional = false)
    @Column(name = "id_periodo_mes")
    private Integer idPeriodoMes;
    @Basic(optional = false)
    @Column(name = "fecha_impedimento")
    @Temporal(TemporalType.TIMESTAMP)
    private Date fechaImpedimento;
    @Basic(optional = false)
    @Column(name = "subsanado")
    private boolean subsanado;
    @Column(name = "fecha_subsanacion")
    @Temporal(TemporalType.TIMESTAMP)
    private Date fechaSubsanacion;
    @Column(name = "observacion_subsanacion")
    private String observacionSubsanacion;
    @Basic(optional = false)
    @Column(name = "fecha_actualizacion_impedimento")
    @Temporal(TemporalType.TIMESTAMP)
    private Date fechaActualizacionImpedimento;
    @Column(name = "dni_usuario_subsanacion")
    private String dniUsuarioSubsanacion;
    @JoinColumn(name = "cod_tipo_observacion", referencedColumnName = "cod_tipo_observacion")
    @ManyToOne(optional = false)
    private TbTipoObservacion tbTipoObservacion;
    @JoinColumn(name = "num_inscripcion", referencedColumnName = "num_inscripcion")
    @ManyToOne(optional = false)
    private TbSuministro tbSuministro;

    public TbClienteImpedimento() {
    }

    public TbClienteImpedimento(Long idCorrClienteImpedimento) {
        this.idCorrClienteImpedimento = idCorrClienteImpedimento;
    }

    public Long getIdCorrClienteImpedimento() {
        return idCorrClienteImpedimento;
    }

    public void setIdCorrClienteImpedimento(Long idCorrClienteImpedimento) {
        this.idCorrClienteImpedimento = idCorrClienteImpedimento;
    }

    public Integer getIdPeriodoAnio() {
        return idPeriodoAnio;
    }

    public void setIdPeriodoAnio(Integer idPeriodoAnio) {
        this.idPeriodoAnio = idPeriodoAnio;
    }

    public Integer getIdPeriodoMes() {
        return idPeriodoMes;
    }

    public void setIdPeriodoMes(Integer idPeriodoMes) {
        this.idPeriodoMes = idPeriodoMes;
    }

    public Date getFechaImpedimento() {
        return fechaImpedimento;
    }

    public void setFechaImpedimento(Date fechaImpedimento) {
        this.fechaImpedimento = fechaImpedimento;
    }

    public boolean getSubsanado() {
        return subsanado;
    }

    public void setSubsanado(boolean subsanado) {
        this.subsanado = subsanado;
    }

    public Date getFechaSubsanacion() {
        return fechaSubsanacion;
    }

    public void setFechaSubsanacion(Date fechaSubsanacion) {
        this.fechaSubsanacion = fechaSubsanacion;
    }

    public String getObservacionSubsanacion() {
        return observacionSubsanacion;
    }

    public void setObservacionSubsanacion(String observacionSubsanacion) {
        this.observacionSubsanacion = observacionSubsanacion;
    }
    
    public Date getFechaActualizacionImpedimento() {
        return fechaActualizacionImpedimento;
    }

    public void setFechaActualizacionImpedimento(Date fechaActualizacionImpedimento) {
        this.fechaActualizacionImpedimento = fechaActualizacionImpedimento;
    }
    
    public String getDniUsuarioSubsanacion() {
        return dniUsuarioSubsanacion;
    }

    public void setDniUsuarioSubsanacion(String dniUsuarioSubsanacion) {
        this.dniUsuarioSubsanacion = dniUsuarioSubsanacion;
    }
    
    public TbTipoObservacion getTbTipoObservacion() {
        return tbTipoObservacion;
    }

    public void setTbTipoObservacion(TbTipoObservacion tbTipoObservacion) {
        this.tbTipoObservacion = tbTipoObservacion;
    }

    public TbSuministro getTbSuministro() {
        return tbSuministro;
    }

    public void setTbSuministro(TbSuministro tbSuministro) {
        this.tbSuministro = tbSuministro;
    }

    @Override
    public int hashCode() {
        int hash = 0;
        hash += (idCorrClienteImpedimento != null ? idCorrClienteImpedimento.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof TbClienteImpedimento)) {
            return false;
        }
        TbClienteImpedimento other = (TbClienteImpedimento) object;
        if ((this.idCorrClienteImpedimento == null && other.idCorrClienteImpedimento != null) || (this.idCorrClienteImpedimento != null && !this.idCorrClienteImpedimento.equals(other.idCorrClienteImpedimento))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "entidades.TbClienteImpedimento[ idCorrClienteImpedimento=" + idCorrClienteImpedimento + " ]";
    }
    
}
