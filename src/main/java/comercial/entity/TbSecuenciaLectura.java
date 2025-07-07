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
 * @author jacosta
 */
@Entity
@Table(name = "tb_secuencia_lectura")
@XmlRootElement
@NamedQueries({
    @NamedQuery(name = "TbSecuenciaLectura.findAll", query = "SELECT t FROM TbSecuenciaLectura t"),
    @NamedQuery(name = "TbSecuenciaLectura.findByNumCorrRutaLectura", query = "SELECT t FROM TbSecuenciaLectura t WHERE t.tbSecuenciaLecturaPK.numCorrRutaLectura = :numCorrRutaLectura"),
    @NamedQuery(name = "TbSecuenciaLectura.findByNumInscripcion", query = "SELECT t FROM TbSecuenciaLectura t WHERE t.tbSecuenciaLecturaPK.numInscripcion = :numInscripcion"),
    @NamedQuery(name = "TbSecuenciaLectura.findByNumSecuenciaLectura", query = "SELECT t FROM TbSecuenciaLectura t WHERE t.numSecuenciaLectura = :numSecuenciaLectura"),
    @NamedQuery(name = "TbSecuenciaLectura.findByObservacion", query = "SELECT t FROM TbSecuenciaLectura t WHERE t.observacion = :observacion")})
public class TbSecuenciaLectura implements Serializable {
    private static final long serialVersionUID = 1L;
    @EmbeddedId
    protected TbSecuenciaLecturaPK tbSecuenciaLecturaPK;
    @Basic(optional = false)
    @Column(name = "num_secuencia_lectura")
    private int numSecuenciaLectura;
    @Column(name = "observacion")
    private String observacion;
    @JoinColumn(name = "num_inscripcion", referencedColumnName = "num_inscripcion", insertable = false, updatable = false)
    @ManyToOne(fetch= FetchType.LAZY,optional = false)
    private TbSuministro tbSuministro;
    @JoinColumn(name = "num_corr_ruta_lectura", referencedColumnName = "num_corr_ruta_lectura", insertable = false, updatable = false)
    @ManyToOne(optional = false)
    private TbRutaLectura tbRutaLectura;
     @Column(name = "habilitada")
    private boolean habilitada;
    

    public TbSecuenciaLectura() {
    }

    public TbSecuenciaLectura(TbSecuenciaLecturaPK tbSecuenciaLecturaPK) {
        this.tbSecuenciaLecturaPK = tbSecuenciaLecturaPK;
    }

    public TbSecuenciaLectura(TbSecuenciaLecturaPK tbSecuenciaLecturaPK, int numSecuenciaLectura) {
        this.tbSecuenciaLecturaPK = tbSecuenciaLecturaPK;
        this.numSecuenciaLectura = numSecuenciaLectura;
    }

    public TbSecuenciaLectura(int numCorrRutaLectura, long numInscripcion) {
        this.tbSecuenciaLecturaPK = new TbSecuenciaLecturaPK(numCorrRutaLectura, numInscripcion);
    }

    public TbSecuenciaLecturaPK getTbSecuenciaLecturaPK() {
        return tbSecuenciaLecturaPK;
    }

    public void setTbSecuenciaLecturaPK(TbSecuenciaLecturaPK tbSecuenciaLecturaPK) {
        this.tbSecuenciaLecturaPK = tbSecuenciaLecturaPK;
    }

    public int getNumSecuenciaLectura() {
        return numSecuenciaLectura;
    }

    public void setNumSecuenciaLectura(int numSecuenciaLectura) {
        this.numSecuenciaLectura = numSecuenciaLectura;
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

    public TbRutaLectura getTbRutaLectura() {
        return tbRutaLectura;
    }

    public void setTbRutaLectura(TbRutaLectura tbRutaLectura) {
        this.tbRutaLectura = tbRutaLectura;
    }

    public boolean isHabilitada() {
        return habilitada;
    }

    public void setHabilitada(boolean habilitada) {
        this.habilitada = habilitada;
    }
    

    @Override
    public int hashCode() {
        int hash = 0;
        hash += (tbSecuenciaLecturaPK != null ? tbSecuenciaLecturaPK.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof TbSecuenciaLectura)) {
            return false;
        }
        TbSecuenciaLectura other = (TbSecuenciaLectura) object;
        if ((this.tbSecuenciaLecturaPK == null && other.tbSecuenciaLecturaPK != null) || (this.tbSecuenciaLecturaPK != null && !this.tbSecuenciaLecturaPK.equals(other.tbSecuenciaLecturaPK))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "comercial.entity.TbSecuenciaLectura[ tbSecuenciaLecturaPK=" + tbSecuenciaLecturaPK + " ]";
    }
    
}
