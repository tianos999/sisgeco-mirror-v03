/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package comercial.entity;

import java.io.Serializable;
import java.util.Date;
import javax.persistence.Basic;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.NamedQueries;
import javax.persistence.NamedQuery;
import javax.persistence.Table;
import javax.persistence.Temporal;
import javax.persistence.TemporalType;
import javax.xml.bind.annotation.XmlRootElement;

/**
 *
 * @author jacosta
 */
@Entity
@Table(name = "tb_suministro_impedimento")
@XmlRootElement
@NamedQueries({
    @NamedQuery(name = "TbSuministroImpedimento.findAll", query = "SELECT t FROM TbSuministroImpedimento t"),
    @NamedQuery(name = "TbSuministroImpedimento.findByNumHistorico", query = "SELECT t FROM TbSuministroImpedimento t WHERE t.numHistorico = :numHistorico"),
    @NamedQuery(name = "TbSuministroImpedimento.findByCodObservacion", query = "SELECT t FROM TbSuministroImpedimento t WHERE t.codObservacion = :codObservacion"),
    @NamedQuery(name = "TbSuministroImpedimento.findByFechaImpedimento", query = "SELECT t FROM TbSuministroImpedimento t WHERE t.fechaImpedimento = :fechaImpedimento"),
    @NamedQuery(name = "TbSuministroImpedimento.findByMotivo", query = "SELECT t FROM TbSuministroImpedimento t WHERE t.motivo = :motivo"),
    @NamedQuery(name = "TbSuministroImpedimento.findByFechaSubsanacion", query = "SELECT t FROM TbSuministroImpedimento t WHERE t.fechaSubsanacion = :fechaSubsanacion"),
    @NamedQuery(name = "TbSuministroImpedimento.findBySubsanado", query = "SELECT t FROM TbSuministroImpedimento t WHERE t.subsanado = :subsanado")})
public class TbSuministroImpedimento implements Serializable {
    private static final long serialVersionUID = 1L;
    @Id
    @Basic(optional = false)
    @Column(name = "num_historico")
    private Integer numHistorico;
    @Basic(optional = false)
    @Column(name = "cod_observacion")
    private String codObservacion;
    @Column(name = "fecha_impedimento")
    @Temporal(TemporalType.DATE)
    private Date fechaImpedimento;
    @Column(name = "motivo")
    private String motivo;
    @Column(name = "fecha_subsanacion")
    @Temporal(TemporalType.DATE)
    private Date fechaSubsanacion;
    @Basic(optional = false)
    @Column(name = "subsanado")
    private boolean subsanado;
    @JoinColumn(name = "num_inscripcion", referencedColumnName = "num_inscripcion")
    @ManyToOne(optional = false)
    private TbSuministro tbSuministro;

    public TbSuministroImpedimento() {
    }

    public TbSuministroImpedimento(Integer numHistorico) {
        this.numHistorico = numHistorico;
    }

    public TbSuministroImpedimento(Integer numHistorico, String codObservacion, boolean subsanado) {
        this.numHistorico = numHistorico;
        this.codObservacion = codObservacion;
        this.subsanado = subsanado;
    }

    public Integer getNumHistorico() {
        return numHistorico;
    }

    public void setNumHistorico(Integer numHistorico) {
        this.numHistorico = numHistorico;
    }

    public String getCodObservacion() {
        return codObservacion;
    }

    public void setCodObservacion(String codObservacion) {
        this.codObservacion = codObservacion;
    }

    public Date getFechaImpedimento() {
        return fechaImpedimento;
    }

    public void setFechaImpedimento(Date fechaImpedimento) {
        this.fechaImpedimento = fechaImpedimento;
    }

    public String getMotivo() {
        return motivo;
    }

    public void setMotivo(String motivo) {
        this.motivo = motivo;
    }

    public Date getFechaSubsanacion() {
        return fechaSubsanacion;
    }

    public void setFechaSubsanacion(Date fechaSubsanacion) {
        this.fechaSubsanacion = fechaSubsanacion;
    }

    public boolean getSubsanado() {
        return subsanado;
    }

    public void setSubsanado(boolean subsanado) {
        this.subsanado = subsanado;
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
        hash += (numHistorico != null ? numHistorico.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof TbSuministroImpedimento)) {
            return false;
        }
        TbSuministroImpedimento other = (TbSuministroImpedimento) object;
        if ((this.numHistorico == null && other.numHistorico != null) || (this.numHistorico != null && !this.numHistorico.equals(other.numHistorico))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "comercial.entity.TbSuministroImpedimento[ numHistorico=" + numHistorico + " ]";
    }
    
}
