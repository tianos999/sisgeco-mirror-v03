/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package service.entity;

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
import jakarta.xml.bind.annotation.XmlRootElement;

/**
 *
 * @author jacostap
 */
@Entity
@Table(name = "service.tb_contrato_service_data")
@XmlRootElement
@NamedQueries({
    @NamedQuery(name = "TbContratoServiceData.findAll", query = "SELECT t FROM TbContratoServiceData t"),
    @NamedQuery(name = "TbContratoServiceData.findByIdCorrContratoServiceData", query = "SELECT t FROM TbContratoServiceData t WHERE t.idCorrContratoServiceData = :idCorrContratoServiceData"),
    @NamedQuery(name = "TbContratoServiceData.findByNumInscripcion", query = "SELECT t FROM TbContratoServiceData t WHERE t.numInscripcion = :numInscripcion")})
public class TbContratoServiceData implements Serializable {
    private static final long serialVersionUID = 1L;
    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE,generator="myGeneradorTbContratoServiceData")
    @SequenceGenerator(name="myGeneradorTbContratoServiceData", sequenceName="service.tb_contrato_service_data_id_corr_contrato_service_data_seq",allocationSize=1)
    @Basic(optional = false)
    @Column(name = "id_corr_contrato_service_data")
    private Long idCorrContratoServiceData;
    @Basic(optional = false)
    @Column(name = "num_inscripcion")
    private long numInscripcion;
    @JoinColumn(name = "id_corr_contrato_service", referencedColumnName = "id_corr_contrato_service")
    @ManyToOne(optional = false)
    private TbContratoService tbContratoService;

    public TbContratoServiceData() {
    }

    public TbContratoServiceData(Long idCorrContratoServiceData) {
        this.idCorrContratoServiceData = idCorrContratoServiceData;
    }

    public TbContratoServiceData(Long idCorrContratoServiceData, long numInscripcion) {
        this.idCorrContratoServiceData = idCorrContratoServiceData;
        this.numInscripcion = numInscripcion;
    }

    public Long getIdCorrContratoServiceData() {
        return idCorrContratoServiceData;
    }

    public void setIdCorrContratoServiceData(Long idCorrContratoServiceData) {
        this.idCorrContratoServiceData = idCorrContratoServiceData;
    }

    public long getNumInscripcion() {
        return numInscripcion;
    }

    public void setNumInscripcion(long numInscripcion) {
        this.numInscripcion = numInscripcion;
    }

    public TbContratoService getTbContratoService() {
        return tbContratoService;
    }

    public void setTbContratoService(TbContratoService tbContratoService) {
        this.tbContratoService = tbContratoService;
    }

    @Override
    public int hashCode() {
        int hash = 0;
        hash += (idCorrContratoServiceData != null ? idCorrContratoServiceData.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof TbContratoServiceData)) {
            return false;
        }
        TbContratoServiceData other = (TbContratoServiceData) object;
        if ((this.idCorrContratoServiceData == null && other.idCorrContratoServiceData != null) || (this.idCorrContratoServiceData != null && !this.idCorrContratoServiceData.equals(other.idCorrContratoServiceData))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "entidades.TbContratoServiceData[ idCorrContratoServiceData=" + idCorrContratoServiceData + " ]";
    }
    
}
