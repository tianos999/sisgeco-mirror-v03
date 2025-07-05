/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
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
@Table(name = "tb_recupero_directo_hecho")
@XmlRootElement
@NamedQueries({
    @NamedQuery(name = "TbRecuperoDirectoHecho.findAll", query = "SELECT t FROM TbRecuperoDirectoHecho t"),
    @NamedQuery(name = "TbRecuperoDirectoHecho.findByIdCorrRecuperoDirectoHecho", query = "SELECT t FROM TbRecuperoDirectoHecho t WHERE t.idCorrRecuperoDirectoHecho = :idCorrRecuperoDirectoHecho"),
    @NamedQuery(name = "TbRecuperoDirectoHecho.findByIdRecuperoDirectoHechoObservadoT", query = "SELECT t FROM TbRecuperoDirectoHecho t WHERE t.idRecuperoDirectoHechoObservadoT = :idRecuperoDirectoHechoObservadoT")})
public class TbRecuperoDirectoHecho implements Serializable {
    private static final long serialVersionUID = 1L;
    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE,generator="myGeneradorTbRecuperoDirectoHecho")
    @SequenceGenerator(name="myGeneradorTbRecuperoDirectoHecho", sequenceName="tb_recupero_directo_hecho_id_corr_recupero_directo_hecho_seq",allocationSize=1)
    @Basic(optional = false)
    @Column(name = "id_corr_recupero_directo_hecho")
    private Long idCorrRecuperoDirectoHecho;
    @Basic(optional = false)
    @Column(name = "id_recupero_directo_hecho_observado_t")
    private String idRecuperoDirectoHechoObservadoT;
    @JoinColumn(name = "id_corr_recupero_directo", referencedColumnName = "id_corr_recupero_directo")
    @ManyToOne(optional = false)
    private TbRecuperoDirecto tbRecuperoDirecto;

    public TbRecuperoDirectoHecho() {
    }

    public TbRecuperoDirectoHecho(Long idCorrRecuperoDirectoHecho) {
        this.idCorrRecuperoDirectoHecho = idCorrRecuperoDirectoHecho;
    }

    public TbRecuperoDirectoHecho(Long idCorrRecuperoDirectoHecho, String idRecuperoDirectoHechoObservadoT) {
        this.idCorrRecuperoDirectoHecho = idCorrRecuperoDirectoHecho;
        this.idRecuperoDirectoHechoObservadoT = idRecuperoDirectoHechoObservadoT;
    }

    public Long getIdCorrRecuperoDirectoHecho() {
        return idCorrRecuperoDirectoHecho;
    }

    public void setIdCorrRecuperoDirectoHecho(Long idCorrRecuperoDirectoHecho) {
        this.idCorrRecuperoDirectoHecho = idCorrRecuperoDirectoHecho;
    }

    public String getIdRecuperoDirectoHechoObservadoT() {
        return idRecuperoDirectoHechoObservadoT;
    }

    public void setIdRecuperoDirectoHechoObservadoT(String idRecuperoDirectoHechoObservadoT) {
        this.idRecuperoDirectoHechoObservadoT = idRecuperoDirectoHechoObservadoT;
    }

    public TbRecuperoDirecto getTbRecuperoDirecto() {
        return tbRecuperoDirecto;
    }

    public void setTbRecuperoDirecto(TbRecuperoDirecto tbRecuperoDirecto) {
        this.tbRecuperoDirecto = tbRecuperoDirecto;
    }

    @Override
    public int hashCode() {
        int hash = 0;
        hash += (idCorrRecuperoDirectoHecho != null ? idCorrRecuperoDirectoHecho.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof TbRecuperoDirectoHecho)) {
            return false;
        }
        TbRecuperoDirectoHecho other = (TbRecuperoDirectoHecho) object;
        if ((this.idCorrRecuperoDirectoHecho == null && other.idCorrRecuperoDirectoHecho != null) || (this.idCorrRecuperoDirectoHecho != null && !this.idCorrRecuperoDirectoHecho.equals(other.idCorrRecuperoDirectoHecho))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "entidades.TbRecuperoDirectoHecho[ idCorrRecuperoDirectoHecho=" + idCorrRecuperoDirectoHecho + " ]";
    }
    
}
