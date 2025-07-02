/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package service.entity;

import java.io.Serializable;
import java.util.Collection;
import java.util.Date;
import jakarta.persistence.Basic;
import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.NamedQueries;
import jakarta.persistence.NamedQuery;
import jakarta.persistence.OneToMany;
import jakarta.persistence.SequenceGenerator;
import jakarta.persistence.Table;
import jakarta.persistence.Temporal;
import jakarta.persistence.TemporalType;
import jakarta.xml.bind.annotation.XmlRootElement;
import jakarta.xml.bind.annotation.XmlTransient;

/**
 *
 * @author jacostap
 */
@Entity
@Table(name = "service.tb_contrato_service")
@XmlRootElement
@NamedQueries({
    @NamedQuery(name = "TbContratoService.findAll", query = "SELECT t FROM TbContratoService t"),
    @NamedQuery(name = "TbContratoService.findByIdCorrContratoService", query = "SELECT t FROM TbContratoService t WHERE t.idCorrContratoService = :idCorrContratoService"),
    @NamedQuery(name = "TbContratoService.findByNumContrato", query = "SELECT t FROM TbContratoService t WHERE t.numContrato = :numContrato"),
    @NamedQuery(name = "TbContratoService.findByFechaContrato", query = "SELECT t FROM TbContratoService t WHERE t.fechaContrato = :fechaContrato"),
    @NamedQuery(name = "TbContratoService.findByFechaRegistro", query = "SELECT t FROM TbContratoService t WHERE t.fechaRegistro = :fechaRegistro")})
public class TbContratoService implements Serializable {
    private static final long serialVersionUID = 1L;
    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE,generator="myGeneradorTbContratoService")
    @SequenceGenerator(name="myGeneradorTbContratoService", sequenceName="service.tb_contrato_service_id_corr_contrato_service_seq",allocationSize=1)
    @Basic(optional = false)
    @Column(name = "id_corr_contrato_service")
    private Long idCorrContratoService;
    @Basic(optional = false)
    @Column(name = "num_contrato")
    private String numContrato;
    @Basic(optional = false)
    @Column(name = "fecha_contrato")
    @Temporal(TemporalType.DATE)
    private Date fechaContrato;
    @Basic(optional = false)
    @Column(name = "fecha_registro")
    @Temporal(TemporalType.TIMESTAMP)
    private Date fechaRegistro;
    @JoinColumn(name = "id_corr_tb_service", referencedColumnName = "id_corr_tb_service")
    @ManyToOne(optional = false)
    private TbService tbService;
    @OneToMany(cascade = CascadeType.ALL, mappedBy = "tbContratoService")
    private Collection<TbContratoServiceData> tbContratoServiceDataCollection;

    public TbContratoService() {
    }

    public TbContratoService(Long idCorrContratoService) {
        this.idCorrContratoService = idCorrContratoService;
    }

    public TbContratoService(Long idCorrContratoService, String numContrato, Date fechaContrato, Date fechaRegistro) {
        this.idCorrContratoService = idCorrContratoService;
        this.numContrato = numContrato;
        this.fechaContrato = fechaContrato;
        this.fechaRegistro = fechaRegistro;
    }

    public Long getIdCorrContratoService() {
        return idCorrContratoService;
    }

    public void setIdCorrContratoService(Long idCorrContratoService) {
        this.idCorrContratoService = idCorrContratoService;
    }

    public String getNumContrato() {
        return numContrato;
    }

    public void setNumContrato(String numContrato) {
        this.numContrato = numContrato;
    }

    public Date getFechaContrato() {
        return fechaContrato;
    }

    public void setFechaContrato(Date fechaContrato) {
        this.fechaContrato = fechaContrato;
    }

    public Date getFechaRegistro() {
        return fechaRegistro;
    }

    public void setFechaRegistro(Date fechaRegistro) {
        this.fechaRegistro = fechaRegistro;
    }

    public TbService getTbService() {
        return tbService;
    }

    public void setTbService(TbService tbService) {
        this.tbService = tbService;
    }

    @XmlTransient
    public Collection<TbContratoServiceData> getTbContratoServiceDataCollection() {
        return tbContratoServiceDataCollection;
    }

    public void setTbContratoServiceDataCollection(Collection<TbContratoServiceData> tbContratoServiceDataCollection) {
        this.tbContratoServiceDataCollection = tbContratoServiceDataCollection;
    }

    @Override
    public int hashCode() {
        int hash = 0;
        hash += (idCorrContratoService != null ? idCorrContratoService.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof TbContratoService)) {
            return false;
        }
        TbContratoService other = (TbContratoService) object;
        if ((this.idCorrContratoService == null && other.idCorrContratoService != null) || (this.idCorrContratoService != null && !this.idCorrContratoService.equals(other.idCorrContratoService))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "entidades.TbContratoService[ idCorrContratoService=" + idCorrContratoService + " ]";
    }
    
}
