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
import jakarta.persistence.Table;
import jakarta.persistence.Temporal;
import jakarta.persistence.TemporalType;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import javax.xml.bind.annotation.XmlRootElement;

/**
 *
 * @author Luis Gabriel
 */
@Entity
@Table(name = "tb_programa_levantamiento_detalle")
@XmlRootElement
@NamedQueries({
    @NamedQuery(name = "TbProgramaLevantamientoDetalle.findAll", query = "SELECT t FROM TbProgramaLevantamientoDetalle t"),
    @NamedQuery(name = "TbProgramaLevantamientoDetalle.findByNumDetalleProg", query = "SELECT t FROM TbProgramaLevantamientoDetalle t WHERE t.numDetalleProg = :numDetalleProg"),
    @NamedQuery(name = "TbProgramaLevantamientoDetalle.findByFechaEjecucion", query = "SELECT t FROM TbProgramaLevantamientoDetalle t WHERE t.fechaEjecucion = :fechaEjecucion"),
    @NamedQuery(name = "TbProgramaLevantamientoDetalle.findByIdTipoObservacionT", query = "SELECT t FROM TbProgramaLevantamientoDetalle t WHERE t.idTipoObservacionT = :idTipoObservacionT"),
    @NamedQuery(name = "TbProgramaLevantamientoDetalle.findByIdTipoImpedimentoT", query = "SELECT t FROM TbProgramaLevantamientoDetalle t WHERE t.idTipoImpedimentoT = :idTipoImpedimentoT"),
    @NamedQuery(name = "TbProgramaLevantamientoDetalle.findByMesesDesdeCorteDratico", query = "SELECT t FROM TbProgramaLevantamientoDetalle t WHERE t.mesesDesdeCorteDratico = :mesesDesdeCorteDratico"),
    @NamedQuery(name = "TbProgramaLevantamientoDetalle.findByFlagRegularizar", query = "SELECT t FROM TbProgramaLevantamientoDetalle t WHERE t.flagRegularizar = :flagRegularizar"),
    @NamedQuery(name = "TbProgramaLevantamientoDetalle.findByIdCorrCargosSuministro", query = "SELECT t FROM TbProgramaLevantamientoDetalle t WHERE t.idCorrCargosSuministro = :idCorrCargosSuministro")})
public class TbProgramaLevantamientoDetalle implements Serializable {

    private static final long serialVersionUID = 1L;
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Basic(optional = false)
    @Column(name = "num_detalle_prog")
    private Long numDetalleProg;
    @Column(name = "fecha_ejecucion")
    @Temporal(TemporalType.DATE)
    private Date fechaEjecucion;
    @Size(max = 5)
    @Column(name = "id_tipo_observacion_t")
    private String idTipoObservacionT;
    @Size(max = 5)
    @Column(name = "id_tipo_impedimento_t")
    private String idTipoImpedimentoT;
    @Basic(optional = false)
    @NotNull
    @Column(name = "meses_desde_corte_dratico")
    private int mesesDesdeCorteDratico;
    @Basic(optional = false)
    @NotNull
    @Column(name = "flag_regularizar")
    private boolean flagRegularizar;
    @Column(name = "id_corr_cargos_suministro")
    private Long idCorrCargosSuministro;
    @JoinColumn(name = "num_programa", referencedColumnName = "num_programa")
    @ManyToOne(optional = false)
    private TbProgramaLevantamiento tbProgramaLevantamiento;
    @JoinColumn(name = "num_inscripcion", referencedColumnName = "num_inscripcion")
    @ManyToOne(optional = false)
    private TbSuministro tbSuministro;

    public TbProgramaLevantamientoDetalle() {
    }

    public TbProgramaLevantamientoDetalle(Long numDetalleProg) {
        this.numDetalleProg = numDetalleProg;
    }

    public TbProgramaLevantamientoDetalle(Long numDetalleProg, int mesesDesdeCorteDratico, boolean flagRegularizar) {
        this.numDetalleProg = numDetalleProg;
        this.mesesDesdeCorteDratico = mesesDesdeCorteDratico;
        this.flagRegularizar = flagRegularizar;
    }

    public Long getNumDetalleProg() {
        return numDetalleProg;
    }

    public void setNumDetalleProg(Long numDetalleProg) {
        this.numDetalleProg = numDetalleProg;
    }

    public Date getFechaEjecucion() {
        return fechaEjecucion;
    }

    public void setFechaEjecucion(Date fechaEjecucion) {
        this.fechaEjecucion = fechaEjecucion;
    }

    public String getIdTipoObservacionT() {
        return idTipoObservacionT;
    }

    public void setIdTipoObservacionT(String idTipoObservacionT) {
        this.idTipoObservacionT = idTipoObservacionT;
    }

    public String getIdTipoImpedimentoT() {
        return idTipoImpedimentoT;
    }

    public void setIdTipoImpedimentoT(String idTipoImpedimentoT) {
        this.idTipoImpedimentoT = idTipoImpedimentoT;
    }

    public int getMesesDesdeCorteDratico() {
        return mesesDesdeCorteDratico;
    }

    public void setMesesDesdeCorteDratico(int mesesDesdeCorteDratico) {
        this.mesesDesdeCorteDratico = mesesDesdeCorteDratico;
    }

    public boolean getFlagRegularizar() {
        return flagRegularizar;
    }

    public void setFlagRegularizar(boolean flagRegularizar) {
        this.flagRegularizar = flagRegularizar;
    }

    public Long getIdCorrCargosSuministro() {
        return idCorrCargosSuministro;
    }

    public void setIdCorrCargosSuministro(Long idCorrCargosSuministro) {
        this.idCorrCargosSuministro = idCorrCargosSuministro;
    }

    public TbProgramaLevantamiento getTbProgramaLevantamiento() {
        return tbProgramaLevantamiento;
    }

    public void setTbProgramaLevantamiento(TbProgramaLevantamiento tbProgramaLevantamiento) {
        this.tbProgramaLevantamiento = tbProgramaLevantamiento;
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
        hash += (numDetalleProg != null ? numDetalleProg.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof TbProgramaLevantamientoDetalle)) {
            return false;
        }
        TbProgramaLevantamientoDetalle other = (TbProgramaLevantamientoDetalle) object;
        if ((this.numDetalleProg == null && other.numDetalleProg != null) || (this.numDetalleProg != null && !this.numDetalleProg.equals(other.numDetalleProg))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "comercial.entity.TbProgramaLevantamientoDetalle[ numDetalleProg=" + numDetalleProg + " ]";
    }
    
}
