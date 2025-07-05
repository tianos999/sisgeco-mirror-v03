/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package comercial.entity;

import java.io.Serializable;
import jakarta.persistence.Basic;
import jakarta.persistence.Column;
import jakarta.persistence.EmbeddedId;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.NamedQueries;
import jakarta.persistence.NamedQuery;
import jakarta.persistence.Table;
import javax.xml.bind.annotation.XmlRootElement;

/**
 *
 * @author cesar
 */
@Entity
@Table(name = "tb_secuencia_reparto")
@XmlRootElement
@NamedQueries({
    @NamedQuery(name = "TbSecuenciaReparto.findAll", query = "SELECT t FROM TbSecuenciaReparto t"),
    @NamedQuery(name = "TbSecuenciaReparto.findByIdCorrRutaReparto", query = "SELECT t FROM TbSecuenciaReparto t WHERE t.tbSecuenciaRepartoPK.idCorrRutaReparto = :idCorrRutaReparto"),
    @NamedQuery(name = "TbSecuenciaReparto.findByNumInscripcion", query = "SELECT t FROM TbSecuenciaReparto t WHERE t.tbSecuenciaRepartoPK.numInscripcion = :numInscripcion"),
    @NamedQuery(name = "TbSecuenciaReparto.findByNumSecuenciaReparto", query = "SELECT t FROM TbSecuenciaReparto t WHERE t.numSecuenciaReparto = :numSecuenciaReparto"),
    @NamedQuery(name = "TbSecuenciaReparto.findByObservacion", query = "SELECT t FROM TbSecuenciaReparto t WHERE t.observacion = :observacion"),
    @NamedQuery(name = "TbSecuenciaReparto.findByHabilitada", query = "SELECT t FROM TbSecuenciaReparto t WHERE t.habilitada = :habilitada")})
public class TbSecuenciaReparto implements Serializable {
    private static final long serialVersionUID = 1L;
    @EmbeddedId
    protected TbSecuenciaRepartoPK tbSecuenciaRepartoPK;
    @Basic(optional = false)
    @Column(name = "num_secuencia_reparto")
    private int numSecuenciaReparto;
    @Column(name = "observacion")
    private String observacion;
    @Basic(optional = false)
    @Column(name = "habilitada")
    private boolean habilitada;
    @JoinColumn(name = "num_inscripcion", referencedColumnName = "num_inscripcion", insertable = false, updatable = false)
    @ManyToOne(fetch= FetchType.LAZY,optional = false)
    private TbSuministro tbSuministro;
    @JoinColumn(name = "id_corr_ruta_reparto", referencedColumnName = "id_corr_ruta_reparto", insertable = false, updatable = false)
    @ManyToOne(optional = false)
    private TbRutaReparto tbRutaReparto;

    public TbSecuenciaReparto() {
    }

    public TbSecuenciaReparto(TbSecuenciaRepartoPK tbSecuenciaRepartoPK) {
        this.tbSecuenciaRepartoPK = tbSecuenciaRepartoPK;
    }

    public TbSecuenciaReparto(TbSecuenciaRepartoPK tbSecuenciaRepartoPK, int numSecuenciaReparto) {
        this.tbSecuenciaRepartoPK = tbSecuenciaRepartoPK;
        this.numSecuenciaReparto = numSecuenciaReparto;
    }

    public TbSecuenciaReparto(int idCorrRutaReparto, long numInscripcion) {
        this.tbSecuenciaRepartoPK = new TbSecuenciaRepartoPK(idCorrRutaReparto, numInscripcion);
    }

    public TbSecuenciaRepartoPK getTbSecuenciaRepartoPK() {
        return tbSecuenciaRepartoPK;
    }

    public void setTbSecuenciaRepartoPK(TbSecuenciaRepartoPK tbSecuenciaRepartoPK) {
        this.tbSecuenciaRepartoPK = tbSecuenciaRepartoPK;
    }

    public int getNumSecuenciaReparto() {
        return numSecuenciaReparto;
    }

    public void setNumSecuenciaReparto(int numSecuenciaReparto) {
        this.numSecuenciaReparto = numSecuenciaReparto;
    }

    public String getObservacion() {
        return observacion;
    }

    public void setObservacion(String observacion) {
        this.observacion = observacion;
    }

    public TbSuministro getTbSuministro() {
        return tbSuministro;
    }

    public void setTbSuministro(TbSuministro tbSuministro) {
        this.tbSuministro = tbSuministro;
    }

    public TbRutaReparto getTbRutaReparto() {
        return tbRutaReparto;
    }

    public void setTbRutaReparto(TbRutaReparto tbRutaReparto) {
        this.tbRutaReparto = tbRutaReparto;
    }
    public boolean getHabilitada() {
        return habilitada;
    }

    public void setHabilitada(boolean habilitada) {
        this.habilitada = habilitada;
    }
    @Override
    public int hashCode() {
        int hash = 0;
        hash += (tbSecuenciaRepartoPK != null ? tbSecuenciaRepartoPK.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof TbSecuenciaReparto)) {
            return false;
        }
        TbSecuenciaReparto other = (TbSecuenciaReparto) object;
        if ((this.tbSecuenciaRepartoPK == null && other.tbSecuenciaRepartoPK != null) || (this.tbSecuenciaRepartoPK != null && !this.tbSecuenciaRepartoPK.equals(other.tbSecuenciaRepartoPK))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "newpackage.TbSecuenciaReparto[ tbSecuenciaRepartoPK=" + tbSecuenciaRepartoPK + " ]";
    }
    
}
