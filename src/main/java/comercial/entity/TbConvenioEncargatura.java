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

/**
 *
 * @author pablojesus
 */
@Entity
@Table(name = "tb_convenio_encargatura")
@NamedQueries({
    @NamedQuery(name = "TbConvenioEncargatura.findAll", query = "SELECT t FROM TbConvenioEncargatura t"),
    @NamedQuery(name = "TbConvenioEncargatura.findByIdCorrConvenioEncargatura", query = "SELECT t FROM TbConvenioEncargatura t WHERE t.idCorrConvenioEncargatura = :idCorrConvenioEncargatura"),
    @NamedQuery(name = "TbConvenioEncargatura.findByDescripcion", query = "SELECT t FROM TbConvenioEncargatura t WHERE t.descripcion = :descripcion"),
    @NamedQuery(name = "TbConvenioEncargatura.findByNumeroProyectoEps", query = "SELECT t FROM TbConvenioEncargatura t WHERE t.numeroProyectoEps = :numeroProyectoEps")})
public class TbConvenioEncargatura implements Serializable {

    private static final long serialVersionUID = 1L;
    @Id
    @Basic(optional = false)
    @Column(name = "id_corr_convenio_encargatura")
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "myGeneradorTbConvenioEncargatura")
    @SequenceGenerator(name = "myGeneradorTbConvenioEncargatura", sequenceName = "se_corr_convenio_encargatura", allocationSize = 1)
    private Long idCorrConvenioEncargatura;
    @Basic(optional = false)
    @Column(name = "descripcion")
    private String descripcion;
    @Basic(optional = false)
    @Column(name = "numero_proyecto_eps")
    private int numeroProyectoEps;
    @JoinColumn(name = "id_concepto", referencedColumnName = "id_concepto")
    @ManyToOne(optional = false)
    private TbConceptos tbConceptos;

    public TbConvenioEncargatura() {
    }

    public TbConvenioEncargatura(Long idCorrConvenioEncargatura) {
        this.idCorrConvenioEncargatura = idCorrConvenioEncargatura;
    }

    public TbConvenioEncargatura(Long idCorrConvenioEncargatura, String descripcion, int numeroProyectoEps) {
        this.idCorrConvenioEncargatura = idCorrConvenioEncargatura;
        this.descripcion = descripcion;
        this.numeroProyectoEps = numeroProyectoEps;
    }

    public Long getIdCorrConvenioEncargatura() {
        return idCorrConvenioEncargatura;
    }

    public void setIdCorrConvenioEncargatura(Long idCorrConvenioEncargatura) {
        this.idCorrConvenioEncargatura = idCorrConvenioEncargatura;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }

    public int getNumeroProyectoEps() {
        return numeroProyectoEps;
    }

    public void setNumeroProyectoEps(int numeroProyectoEps) {
        this.numeroProyectoEps = numeroProyectoEps;
    }

    public TbConceptos getTbConceptos() {
        return tbConceptos;
    }

    public void setTbConceptos(TbConceptos tbConceptos) {
        this.tbConceptos = tbConceptos;
    }

    @Override
    public int hashCode() {
        int hash = 0;
        hash += (idCorrConvenioEncargatura != null ? idCorrConvenioEncargatura.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof TbConvenioEncargatura)) {
            return false;
        }
        TbConvenioEncargatura other = (TbConvenioEncargatura) object;
        if ((this.idCorrConvenioEncargatura == null && other.idCorrConvenioEncargatura != null) || (this.idCorrConvenioEncargatura != null && !this.idCorrConvenioEncargatura.equals(other.idCorrConvenioEncargatura))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "comercial.entity.TbConvenioEncargatura[ idCorrConvenioEncargatura=" + idCorrConvenioEncargatura + " ]";
    }
}
