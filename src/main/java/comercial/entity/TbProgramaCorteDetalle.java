/*
 * To change this template, choose Tools | Templates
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
 * @author jacosta
 */
@Entity
@Table(name = "tb_programa_corte_detalle")
@XmlRootElement
@NamedQueries({
    @NamedQuery(name = "TbProgramaCorteDetalle.findAll", query = "SELECT t FROM TbProgramaCorteDetalle t"),
    @NamedQuery(name = "TbProgramaCorteDetalle.findByNumDetalleProg", query = "SELECT t FROM TbProgramaCorteDetalle t WHERE t.numDetalleProg = :numDetalleProg"),
    @NamedQuery(name = "TbProgramaCorteDetalle.findByFechaEjecucion", query = "SELECT t FROM TbProgramaCorteDetalle t WHERE t.fechaEjecucion = :fechaEjecucion"),
    @NamedQuery(name = "TbProgramaCorteDetalle.findByIdTipoObservacionT", query = "SELECT t FROM TbProgramaCorteDetalle t WHERE t.idTipoObservacionT = :idTipoObservacionT"),
    @NamedQuery(name = "TbProgramaCorteDetalle.findByIdTipoImpedimentoT", query = "SELECT t FROM TbProgramaCorteDetalle t WHERE t.idTipoImpedimentoT = :idTipoImpedimentoT"),
    @NamedQuery(name = "TbProgramaCorteDetalle.findByMesesDeuda", query = "SELECT t FROM TbProgramaCorteDetalle t WHERE t.mesesDeuda = :mesesDeuda")})
public class TbProgramaCorteDetalle implements Serializable {
    private static final long serialVersionUID = 1L;
    @Id
    @Basic(optional = false)
    @Column(name = "num_detalle_prog")
    @GeneratedValue(strategy = GenerationType.SEQUENCE,generator="myGeneradorTbProgramaCorteDetalle")
    @SequenceGenerator(name="myGeneradorTbProgramaCorteDetalle", sequenceName="se_corr_prog_corte_detalle",allocationSize=1)
    private Long numDetalleProg;
    @Column(name = "fecha_ejecucion")
    @Temporal(TemporalType.DATE)
    private Date fechaEjecucion;
    @Column(name = "id_tipo_observacion_t")
    private String idTipoObservacionT;
    @Column(name = "id_tipo_impedimento_t")
    private String idTipoImpedimentoT;
    @Basic(optional = false)
    @Column(name = "meses_deuda")
    private int mesesDeuda;
    @Basic(optional = false)
    @Column(name = "flag_regularizar")
    private boolean flagRegularizar;
    @Column(name = "id_corr_cargos_suministro")
    private Long idCorrCargosSuministro;
    @Column(name = "cod_tipo_accion")
    private Integer codTipoAccion;
    @JoinColumn(name = "num_inscripcion", referencedColumnName = "num_inscripcion")
    @ManyToOne(optional = false)
    private TbSuministro tbSuministro;
    @JoinColumn(name = "num_programa", referencedColumnName = "num_programa")
    @ManyToOne(optional = false)
    private TbProgramaCorte tbProgramaCorte;
    @JoinColumn(name = "id_corr_categoria", referencedColumnName = "id_corr_categoria")
    @ManyToOne
    private TbCategoria tbCategoria;

    public TbProgramaCorteDetalle() {
    }

    public TbProgramaCorteDetalle(Long numDetalleProg) {
        this.numDetalleProg = numDetalleProg;
    }

    public TbProgramaCorteDetalle(Long numDetalleProg, int mesesDeuda) {
        this.numDetalleProg = numDetalleProg;
        this.mesesDeuda = mesesDeuda;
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

    public int getMesesDeuda() {
        return mesesDeuda;
    }

    public void setMesesDeuda(int mesesDeuda) {
        this.mesesDeuda = mesesDeuda;
    }
    
    public boolean getFlagRegularizar() {
        return flagRegularizar;
    }

    public void setFlagRegularizar(boolean flagRegularizar) {
        this.flagRegularizar = flagRegularizar;
    }
    
    public TbSuministro getTbSuministro() {
        return tbSuministro;
    }

    public void setTbSuministro(TbSuministro tbSuministro) {
        this.tbSuministro = tbSuministro;
    }

    public TbProgramaCorte getTbProgramaCorte() {
        return tbProgramaCorte;
    }

    public void setTbProgramaCorte(TbProgramaCorte tbProgramaCorte) {
        this.tbProgramaCorte = tbProgramaCorte;
    }

    public TbCategoria getTbCategoria() {
        return tbCategoria;
    }

    public void setTbCategoria(TbCategoria tbCategoria) {
        this.tbCategoria = tbCategoria;
    }        

    public Long getIdCorrCargosSuministro() {
        return idCorrCargosSuministro;
    }

    public void setIdCorrCargosSuministro(Long idCorrCargosSuministro) {
        this.idCorrCargosSuministro = idCorrCargosSuministro;
    }

    public Integer getCodTipoAccion() {
        return codTipoAccion;
    }

    public void setCodTipoAccion(Integer codTipoAccion) {
        this.codTipoAccion = codTipoAccion;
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
        if (!(object instanceof TbProgramaCorteDetalle)) {
            return false;
        }
        TbProgramaCorteDetalle other = (TbProgramaCorteDetalle) object;
        if ((this.numDetalleProg == null && other.numDetalleProg != null) || (this.numDetalleProg != null && !this.numDetalleProg.equals(other.numDetalleProg))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "entidades.TbProgramaCorteDetalle[ numDetalleProg=" + numDetalleProg + " ]";
    }
    
}
