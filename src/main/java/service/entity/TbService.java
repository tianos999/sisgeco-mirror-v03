/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package service.entity;

import java.io.Serializable;
import java.util.Collection;
import jakarta.persistence.Basic;
import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.NamedQueries;
import jakarta.persistence.NamedQuery;
import jakarta.persistence.OneToMany;
import jakarta.persistence.SequenceGenerator;
import jakarta.persistence.Table;
import jakarta.xml.bind.annotation.XmlRootElement;
import jakarta.xml.bind.annotation.XmlTransient;

/**
 *
 * @author jacostap
 */
@Entity
@Table(name = "service.tb_service")
@XmlRootElement
@NamedQueries({
    @NamedQuery(name = "TbService.findAll", query = "SELECT t FROM TbService t"),
    @NamedQuery(name = "TbService.findByIdCorrTbService", query = "SELECT t FROM TbService t WHERE t.idCorrTbService = :idCorrTbService"),
    @NamedQuery(name = "TbService.findByDescripcion", query = "SELECT t FROM TbService t WHERE t.descripcion = :descripcion"),
    @NamedQuery(name = "TbService.findByFlagHabilitado", query = "SELECT t FROM TbService t WHERE t.flagHabilitado = :flagHabilitado")})
public class TbService implements Serializable {
    private static final long serialVersionUID = 1L;
    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE,generator="myGeneradorTbService")
    @SequenceGenerator(name="myGeneradorTbService", sequenceName="service.tb_service_id_corr_tb_service_seq",allocationSize=1)
    @Basic(optional = false)
    @Column(name = "id_corr_tb_service")
    private Long idCorrTbService;
    @Basic(optional = false)
    @Column(name = "descripcion")
    private String descripcion;
    @Basic(optional = false)
    @Column(name = "flag_habilitado")
    private boolean flagHabilitado;
    @OneToMany(cascade = CascadeType.ALL, mappedBy = "tbService")
    private Collection<TbContratoService> tbContratoServiceCollection;

    public TbService() {
    }

    public TbService(Long idCorrTbService) {
        this.idCorrTbService = idCorrTbService;
    }

    public TbService(Long idCorrTbService, String descripcion, boolean flagHabilitado) {
        this.idCorrTbService = idCorrTbService;
        this.descripcion = descripcion;
        this.flagHabilitado = flagHabilitado;
    }

    public Long getIdCorrTbService() {
        return idCorrTbService;
    }

    public void setIdCorrTbService(Long idCorrTbService) {
        this.idCorrTbService = idCorrTbService;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }

    public boolean getFlagHabilitado() {
        return flagHabilitado;
    }

    public void setFlagHabilitado(boolean flagHabilitado) {
        this.flagHabilitado = flagHabilitado;
    }

    @XmlTransient
    public Collection<TbContratoService> getTbContratoServiceCollection() {
        return tbContratoServiceCollection;
    }

    public void setTbContratoServiceCollection(Collection<TbContratoService> tbContratoServiceCollection) {
        this.tbContratoServiceCollection = tbContratoServiceCollection;
    }

    @Override
    public int hashCode() {
        int hash = 0;
        hash += (idCorrTbService != null ? idCorrTbService.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof TbService)) {
            return false;
        }
        TbService other = (TbService) object;
        if ((this.idCorrTbService == null && other.idCorrTbService != null) || (this.idCorrTbService != null && !this.idCorrTbService.equals(other.idCorrTbService))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "entidades.TbService[ idCorrTbService=" + idCorrTbService + " ]";
    }
    
}
