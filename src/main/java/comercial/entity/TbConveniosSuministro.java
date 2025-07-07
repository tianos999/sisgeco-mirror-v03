/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package comercial.entity;

import java.io.Serializable;
import jakarta.persistence.Basic;
import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.NamedQueries;
import jakarta.persistence.NamedQuery;
import jakarta.persistence.OneToOne;
import jakarta.persistence.SequenceGenerator;
import jakarta.persistence.Table;
import javax.xml.bind.annotation.XmlRootElement;

/**
 *
 * @author jacosta
 */
@Entity
@Table(name = "tb_convenios_suministro")
@XmlRootElement
@NamedQueries({
    @NamedQuery(name = "TbConveniosSuministro.findAll", query = "SELECT t FROM TbConveniosSuministro t"),
    @NamedQuery(name = "TbConveniosSuministro.findByIdCorrConvenioSuministro", query = "SELECT t FROM TbConveniosSuministro t WHERE t.idCorrConvenioSuministro = :idCorrConvenioSuministro"),
    @NamedQuery(name = "TbConveniosSuministro.findByNumInscripcion", query = "SELECT t FROM TbConveniosSuministro t WHERE t.numInscripcion = :numInscripcion"),
    @NamedQuery(name = "TbConveniosSuministro.findByIdTipoSolicitanteConvenioT", query = "SELECT t FROM TbConveniosSuministro t WHERE t.idTipoSolicitanteConvenioT = :idTipoSolicitanteConvenioT")})
public class TbConveniosSuministro implements Serializable {
    private static final long serialVersionUID = 1L;
    @Id
    @Basic(optional = false)
    @Column(name = "id_corr_convenio_suministro")
    @GeneratedValue(strategy = GenerationType.SEQUENCE,generator="myGeneradorTbConveniosSuministro")
    @SequenceGenerator(name="myGeneradorTbConveniosSuministro", sequenceName="se_corr_convenio_suministro",allocationSize=1)
    private Long idCorrConvenioSuministro;
    @Basic(optional = false)
    @Column(name = "num_inscripcion")
    private long numInscripcion;
    @Basic(optional = false)
    @Column(name = "id_tipo_solicitante_convenio_t")
    private String idTipoSolicitanteConvenioT;
    @JoinColumn(name = "id_corr_convenios", referencedColumnName = "id_corr_convenios")
    @OneToOne(optional = false)
    private TbConvenio tbConvenio;
    @OneToOne(cascade = CascadeType.ALL, mappedBy = "tbConveniosSuministro")
    private TbConvenioSolicitante tbConvenioSolicitante;

    public TbConveniosSuministro() {
    }

    public TbConveniosSuministro(Long idCorrConvenioSuministro) {
        this.idCorrConvenioSuministro = idCorrConvenioSuministro;
    }

    public TbConveniosSuministro(Long idCorrConvenioSuministro, long numInscripcion, String idTipoSolicitanteConvenioT) {
        this.idCorrConvenioSuministro = idCorrConvenioSuministro;
        this.numInscripcion = numInscripcion;
        this.idTipoSolicitanteConvenioT = idTipoSolicitanteConvenioT;
    }

    public Long getIdCorrConvenioSuministro() {
        return idCorrConvenioSuministro;
    }

    public void setIdCorrConvenioSuministro(Long idCorrConvenioSuministro) {
        this.idCorrConvenioSuministro = idCorrConvenioSuministro;
    }

    public long getNumInscripcion() {
        return numInscripcion;
    }

    public void setNumInscripcion(long numInscripcion) {
        this.numInscripcion = numInscripcion;
    }

    public String getIdTipoSolicitanteConvenioT() {
        return idTipoSolicitanteConvenioT;
    }

    public void setIdTipoSolicitanteConvenioT(String idTipoSolicitanteConvenioT) {
        this.idTipoSolicitanteConvenioT = idTipoSolicitanteConvenioT;
    }

    public TbConvenio getTbConvenio() {
        return tbConvenio;
    }

    public void setTbConvenio(TbConvenio tbConvenio) {
        this.tbConvenio = tbConvenio;
    }

    public TbConvenioSolicitante getTbConvenioSolicitante() {
        return tbConvenioSolicitante;
    }

    public void setTbConvenioSolicitante(TbConvenioSolicitante tbConvenioSolicitante) {
        this.tbConvenioSolicitante = tbConvenioSolicitante;
    }

    @Override
    public int hashCode() {
        int hash = 0;
        hash += (idCorrConvenioSuministro != null ? idCorrConvenioSuministro.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof TbConveniosSuministro)) {
            return false;
        }
        TbConveniosSuministro other = (TbConveniosSuministro) object;
        if ((this.idCorrConvenioSuministro == null && other.idCorrConvenioSuministro != null) || (this.idCorrConvenioSuministro != null && !this.idCorrConvenioSuministro.equals(other.idCorrConvenioSuministro))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "entidades.TbConveniosSuministro[ idCorrConvenioSuministro=" + idCorrConvenioSuministro + " ]";
    }
    
}
