/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package comercial.entity;

import java.io.Serializable;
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
import javax.xml.bind.annotation.XmlRootElement;

/**
 *
 * @author jacostap
 */
@Entity
@Table(name = "tb_muestreo_detalle")
@XmlRootElement
@NamedQueries({
    @NamedQuery(name = "TbMuestreoDetalle.findAll", query = "SELECT t FROM TbMuestreoDetalle t"),
    @NamedQuery(name = "TbMuestreoDetalle.findByIdCorrTbMuestreoMuestra", query = "SELECT t FROM TbMuestreoDetalle t WHERE t.idCorrTbMuestreoMuestra = :idCorrTbMuestreoMuestra"),
    @NamedQuery(name = "TbMuestreoDetalle.findByNumInscripcion", query = "SELECT t FROM TbMuestreoDetalle t WHERE t.numInscripcion = :numInscripcion"),
    @NamedQuery(name = "TbMuestreoDetalle.findByIdMuestreoResultadoMuestraT", query = "SELECT t FROM TbMuestreoDetalle t WHERE t.idMuestreoResultadoMuestraT = :idMuestreoResultadoMuestraT")})
public class TbMuestreoDetalle implements Serializable {
    private static final long serialVersionUID = 1L;
    @Id
    @Basic(optional = false)
    @Column(name = "id_corr_tb_muestreo_muestra")
    @GeneratedValue(strategy = GenerationType.SEQUENCE,generator="myGeneradorTbMuestreoDetalle")
    @SequenceGenerator(name="myGeneradorTbMuestreoDetalle", sequenceName="tb_muestreo_detalle_id_corr_tb_muestreo_muestra_seq",allocationSize=1)
    private Long idCorrTbMuestreoMuestra;
    @Basic(optional = false)
    @Column(name = "num_inscripcion")
    private long numInscripcion;
    @Basic(optional = false)
    @Column(name = "id_muestreo_resultado_muestra_t")
    private String idMuestreoResultadoMuestraT;
    @Column(name = "id_medidor")
    private String idMedidor;
    @JoinColumn(name = "id_muestreo", referencedColumnName = "id_muestreo")    
    @ManyToOne(optional = false)
    private TbMuestreo tbMuestreo;

    public TbMuestreoDetalle() {
    }

    public TbMuestreoDetalle(Long idCorrTbMuestreoMuestra) {
        this.idCorrTbMuestreoMuestra = idCorrTbMuestreoMuestra;
    }

    public TbMuestreoDetalle(Long idCorrTbMuestreoMuestra, long numInscripcion, String idMuestreoResultadoMuestraT) {
        this.idCorrTbMuestreoMuestra = idCorrTbMuestreoMuestra;
        this.numInscripcion = numInscripcion;
        this.idMuestreoResultadoMuestraT = idMuestreoResultadoMuestraT;
    }

    public Long getIdCorrTbMuestreoMuestra() {
        return idCorrTbMuestreoMuestra;
    }

    public void setIdCorrTbMuestreoMuestra(Long idCorrTbMuestreoMuestra) {
        this.idCorrTbMuestreoMuestra = idCorrTbMuestreoMuestra;
    }

    public long getNumInscripcion() {
        return numInscripcion;
    }

    public void setNumInscripcion(long numInscripcion) {
        this.numInscripcion = numInscripcion;
    }

    public String getIdMuestreoResultadoMuestraT() {
        return idMuestreoResultadoMuestraT;
    }

    public void setIdMuestreoResultadoMuestraT(String idMuestreoResultadoMuestraT) {
        this.idMuestreoResultadoMuestraT = idMuestreoResultadoMuestraT;
    }
    
    public String getIdMedidor() {
        return idMedidor;
    }

    public void setIdMedidor(String idMedidor) {
        this.idMedidor = idMedidor;
    }
    
    public TbMuestreo getTbMuestreo() {
        return tbMuestreo;
    }

    public void setTbMuestreo(TbMuestreo tbMuestreo) {
        this.tbMuestreo = tbMuestreo;
    }

    @Override
    public int hashCode() {
        int hash = 0;
        hash += (idCorrTbMuestreoMuestra != null ? idCorrTbMuestreoMuestra.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof TbMuestreoDetalle)) {
            return false;
        }
        TbMuestreoDetalle other = (TbMuestreoDetalle) object;
        if ((this.idCorrTbMuestreoMuestra == null && other.idCorrTbMuestreoMuestra != null) || (this.idCorrTbMuestreoMuestra != null && !this.idCorrTbMuestreoMuestra.equals(other.idCorrTbMuestreoMuestra))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "entidades.TbMuestreoDetalle[ idCorrTbMuestreoMuestra=" + idCorrTbMuestreoMuestra + " ]";
    }
    
}
