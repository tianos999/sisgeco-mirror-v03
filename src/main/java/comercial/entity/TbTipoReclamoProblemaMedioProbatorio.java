/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package comercial.entity;

import java.io.Serializable;
import jakarta.persistence.Column;
import jakarta.persistence.EmbeddedId;
import jakarta.persistence.Entity;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.NamedQueries;
import jakarta.persistence.NamedQuery;
import jakarta.persistence.Table;
import javax.xml.bind.annotation.XmlRootElement;

/**
 *
 * @author Roberto Carlos
 */
@Entity
@Table(name = "tb_tipo_reclamo_problema_medio_probatorio")
@XmlRootElement
@NamedQueries({
    @NamedQuery(name = "TbTipoReclamoProblemaMedioProbatorio.findAll", query = "SELECT t FROM TbTipoReclamoProblemaMedioProbatorio t"),
    @NamedQuery(name = "TbTipoReclamoProblemaMedioProbatorio.findByIdCorrTipoReclamoProblema", query = "SELECT t FROM TbTipoReclamoProblemaMedioProbatorio t WHERE t.tbTipoReclamoProblemaMedioProbatorioPK.idCorrTipoReclamoProblema = :idCorrTipoReclamoProblema"),
    @NamedQuery(name = "TbTipoReclamoProblemaMedioProbatorio.findByIdMedioProbatorio", query = "SELECT t FROM TbTipoReclamoProblemaMedioProbatorio t WHERE t.tbTipoReclamoProblemaMedioProbatorioPK.idMedioProbatorio = :idMedioProbatorio")})
//    @NamedQuery(name = "TbTipoReclamoProblemaMedioProbatorio.findByObservacion", query = "SELECT t FROM TbTipoReclamoProblemaMedioProbatorio t WHERE t.observacion = :observacion")})
public class TbTipoReclamoProblemaMedioProbatorio implements Serializable {

    private static final long serialVersionUID = 1L;
    @EmbeddedId
    protected TbTipoReclamoProblemaMedioProbatorioPK tbTipoReclamoProblemaMedioProbatorioPK;
//    @Column(name = "observacion")
//    private String observacion;
    @JoinColumn(name = "id_corr_tipo_reclamo_problema", referencedColumnName = "id_corr_tipo_reclamo_problema", insertable = false, updatable = false)
    @ManyToOne(optional = false)
    private TbTipoReclamoProblema tbTipoReclamoProblema;
    @JoinColumn(name = "id_medio_probatorio", referencedColumnName = "id_medio_probatorio", insertable = false, updatable = false)
    @ManyToOne(optional = false)
    private TbReclamoMedioProbatorio tbReclamoMedioProbatorio;

    public TbTipoReclamoProblemaMedioProbatorio() {
    }

    public TbTipoReclamoProblemaMedioProbatorio(TbTipoReclamoProblemaMedioProbatorioPK tbTipoReclamoProblemaMedioProbatorioPK) {
        this.tbTipoReclamoProblemaMedioProbatorioPK = tbTipoReclamoProblemaMedioProbatorioPK;
    }

    public TbTipoReclamoProblemaMedioProbatorio(long idCorrTipoReclamoProblema, int idMedioProbatorio) {
        this.tbTipoReclamoProblemaMedioProbatorioPK = new TbTipoReclamoProblemaMedioProbatorioPK(idCorrTipoReclamoProblema, idMedioProbatorio);
    }

    public TbTipoReclamoProblemaMedioProbatorioPK getTbTipoReclamoProblemaMedioProbatorioPK() {
        return tbTipoReclamoProblemaMedioProbatorioPK;
    }

    public void setTbTipoReclamoProblemaMedioProbatorioPK(TbTipoReclamoProblemaMedioProbatorioPK tbTipoReclamoProblemaMedioProbatorioPK) {
        this.tbTipoReclamoProblemaMedioProbatorioPK = tbTipoReclamoProblemaMedioProbatorioPK;
    }

//    public String getObservacion() {
//        return observacion;
//    }
//
//    public void setObservacion(String observacion) {
//        this.observacion = observacion;
//    }

    public TbTipoReclamoProblema getTbTipoReclamoProblema() {
        return tbTipoReclamoProblema;
    }

    public void setTbTipoReclamoProblema(TbTipoReclamoProblema tbTipoReclamoProblema) {
        this.tbTipoReclamoProblema = tbTipoReclamoProblema;
    }

    public TbReclamoMedioProbatorio getTbReclamoMedioProbatorio() {
        return tbReclamoMedioProbatorio;
    }

    public void setTbReclamoMedioProbatorio(TbReclamoMedioProbatorio tbReclamoMedioProbatorio) {
        this.tbReclamoMedioProbatorio = tbReclamoMedioProbatorio;
    }

    @Override
    public int hashCode() {
        int hash = 0;
        hash += (tbTipoReclamoProblemaMedioProbatorioPK != null ? tbTipoReclamoProblemaMedioProbatorioPK.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof TbTipoReclamoProblemaMedioProbatorio)) {
            return false;
        }
        TbTipoReclamoProblemaMedioProbatorio other = (TbTipoReclamoProblemaMedioProbatorio) object;
        if ((this.tbTipoReclamoProblemaMedioProbatorioPK == null && other.tbTipoReclamoProblemaMedioProbatorioPK != null) || (this.tbTipoReclamoProblemaMedioProbatorioPK != null && !this.tbTipoReclamoProblemaMedioProbatorioPK.equals(other.tbTipoReclamoProblemaMedioProbatorioPK))) {
            return false;
        }
        return true;
    }   

    @Override
    public String toString() {
        return "TbTipoReclamoProblemaMedioProbatorio{" + "tbTipoReclamoProblemaMedioProbatorioPK=" + tbTipoReclamoProblemaMedioProbatorioPK + ", tbTipoReclamoProblema=" + tbTipoReclamoProblema + ", tbReclamoMedioProbatorio=" + tbReclamoMedioProbatorio + '}';
    }
}
