/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package comercial.entity;

import java.io.Serializable;
import java.util.Date;
import java.util.List;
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
import jakarta.persistence.Temporal;
import jakarta.persistence.TemporalType;
import javax.xml.bind.annotation.XmlRootElement;
import javax.xml.bind.annotation.XmlTransient;
import org.codehaus.jackson.annotate.JsonIgnore;

/**
 *
 * @author LuisGabriel
 */
@Entity
@Table(name = "tb_informe_consumo_atipico")
@XmlRootElement
@NamedQueries({
    @NamedQuery(name = "TbInformeConsumoAtipico.findAll", query = "SELECT t FROM TbInformeConsumoAtipico t"),
    @NamedQuery(name = "TbInformeConsumoAtipico.findByIdCorrInformeConsumoAtipico", query = "SELECT t FROM TbInformeConsumoAtipico t WHERE t.idCorrInformeConsumoAtipico = :idCorrInformeConsumoAtipico"),
    @NamedQuery(name = "TbInformeConsumoAtipico.findByIdTipoInformeAtipicoT", query = "SELECT t FROM TbInformeConsumoAtipico t WHERE t.idTipoInformeAtipicoT = :idTipoInformeAtipicoT"),
    @NamedQuery(name = "TbInformeConsumoAtipico.findByIdAreaResponsableT", query = "SELECT t FROM TbInformeConsumoAtipico t WHERE t.idAreaResponsableT = :idAreaResponsableT"),
    @NamedQuery(name = "TbInformeConsumoAtipico.findByUnidadesDomestica1", query = "SELECT t FROM TbInformeConsumoAtipico t WHERE t.unidadesDomestica1 = :unidadesDomestica1"),
    @NamedQuery(name = "TbInformeConsumoAtipico.findByUnidadesDomestica2", query = "SELECT t FROM TbInformeConsumoAtipico t WHERE t.unidadesDomestica2 = :unidadesDomestica2"),
    @NamedQuery(name = "TbInformeConsumoAtipico.findByUnidadesComerciales", query = "SELECT t FROM TbInformeConsumoAtipico t WHERE t.unidadesComerciales = :unidadesComerciales"),
    @NamedQuery(name = "TbInformeConsumoAtipico.findByUnidadesIndustrial", query = "SELECT t FROM TbInformeConsumoAtipico t WHERE t.unidadesIndustrial = :unidadesIndustrial"),
    @NamedQuery(name = "TbInformeConsumoAtipico.findByUnidadesEstatal", query = "SELECT t FROM TbInformeConsumoAtipico t WHERE t.unidadesEstatal = :unidadesEstatal"),
    @NamedQuery(name = "TbInformeConsumoAtipico.findByUnidadesSocial", query = "SELECT t FROM TbInformeConsumoAtipico t WHERE t.unidadesSocial = :unidadesSocial"),
    @NamedQuery(name = "TbInformeConsumoAtipico.findByIdUsuarioRegistro", query = "SELECT t FROM TbInformeConsumoAtipico t WHERE t.idUsuarioRegistro = :idUsuarioRegistro"),
    @NamedQuery(name = "TbInformeConsumoAtipico.findByFechaRegistro", query = "SELECT t FROM TbInformeConsumoAtipico t WHERE t.fechaRegistro = :fechaRegistro")})
public class TbInformeConsumoAtipico implements Serializable {

    private static final long serialVersionUID = 1L;
    @Id
    @Basic(optional = false)
    @Column(name = "id_corr_informe_consumo_atipico")
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "myGeneradorTbInformeConsumoAtipico")
    @SequenceGenerator(name = "myGeneradorTbInformeConsumoAtipico", sequenceName = "tb_informe_consumo_atipico_id_corr_informe_consumo_atipico_seq", allocationSize = 1)
    private Long idCorrInformeConsumoAtipico;
    @Basic(optional = false)
    @Column(name = "id_tipo_informe_atipico_t")
    private String idTipoInformeAtipicoT;
    @Basic(optional = false)
    @Column(name = "id_area_responsable_t")
    private String idAreaResponsableT;
    @Basic(optional = false)
    @Column(name = "num_inscripcion")
    private Long numInscripcion;
    @Column(name = "unidades_domestica1")
    private Integer unidadesDomestica1;
    @Column(name = "unidades_domestica2")
    private Integer unidadesDomestica2;
    @Column(name = "unidades_comerciales")
    private Integer unidadesComerciales;
    @Column(name = "unidades_industrial")
    private Integer unidadesIndustrial;
    @Column(name = "unidades_estatal")
    private Integer unidadesEstatal;
    @Column(name = "unidades_social")
    private Integer unidadesSocial;
    @Basic(optional = false)
    @Column(name = "id_usuario_registro")
    private String idUsuarioRegistro;
    @Basic(optional = false)
    @Column(name = "fecha_registro")
    @Temporal(TemporalType.TIMESTAMP)
    private Date fechaRegistro;
    @OneToMany(cascade = CascadeType.ALL, mappedBy = "idCorrInformeConsumoAtipico")
    private List<TbInformeConsumoAtipicoMes> tbInformeConsumoAtipicoMesesList;

    public TbInformeConsumoAtipico() {
    }

    public TbInformeConsumoAtipico(Long idCorrInformeConsumoAtipico) {
        this.idCorrInformeConsumoAtipico = idCorrInformeConsumoAtipico;
    }

    public TbInformeConsumoAtipico(Long idCorrInformeConsumoAtipico, String idTipoInformeAtipicoT, String idAreaResponsableT, String idUsuarioRegistro, Date fechaRegistro) {
        this.idCorrInformeConsumoAtipico = idCorrInformeConsumoAtipico;
        this.idTipoInformeAtipicoT = idTipoInformeAtipicoT;
        this.idAreaResponsableT = idAreaResponsableT;
        this.idUsuarioRegistro = idUsuarioRegistro;
        this.fechaRegistro = fechaRegistro;
    }

    public Long getIdCorrInformeConsumoAtipico() {
        return idCorrInformeConsumoAtipico;
    }

    public void setIdCorrInformeConsumoAtipico(Long idCorrInformeConsumoAtipico) {
        this.idCorrInformeConsumoAtipico = idCorrInformeConsumoAtipico;
    }

    public String getIdTipoInformeAtipicoT() {
        return idTipoInformeAtipicoT;
    }

    public void setIdTipoInformeAtipicoT(String idTipoInformeAtipicoT) {
        this.idTipoInformeAtipicoT = idTipoInformeAtipicoT;
    }

    public String getIdAreaResponsableT() {
        return idAreaResponsableT;
    }

    public void setIdAreaResponsableT(String idAreaResponsableT) {
        this.idAreaResponsableT = idAreaResponsableT;
    }

    public Long getNumInscripcion() {
        return numInscripcion;
    }

    public void setNumInscripcion(Long numInscripcion) {
        this.numInscripcion = numInscripcion;
    }

    public Integer getUnidadesDomestica1() {
        return unidadesDomestica1;
    }

    public void setUnidadesDomestica1(Integer unidadesDomestica1) {
        this.unidadesDomestica1 = unidadesDomestica1;
    }

    public Integer getUnidadesDomestica2() {
        return unidadesDomestica2;
    }

    public void setUnidadesDomestica2(Integer unidadesDomestica2) {
        this.unidadesDomestica2 = unidadesDomestica2;
    }

    public Integer getUnidadesComerciales() {
        return unidadesComerciales;
    }

    public void setUnidadesComerciales(Integer unidadesComerciales) {
        this.unidadesComerciales = unidadesComerciales;
    }

    public Integer getUnidadesIndustrial() {
        return unidadesIndustrial;
    }

    public void setUnidadesIndustrial(Integer unidadesIndustrial) {
        this.unidadesIndustrial = unidadesIndustrial;
    }

    public Integer getUnidadesEstatal() {
        return unidadesEstatal;
    }

    public void setUnidadesEstatal(Integer unidadesEstatal) {
        this.unidadesEstatal = unidadesEstatal;
    }

    public Integer getUnidadesSocial() {
        return unidadesSocial;
    }

    public void setUnidadesSocial(Integer unidadesSocial) {
        this.unidadesSocial = unidadesSocial;
    }

    public String getIdUsuarioRegistro() {
        return idUsuarioRegistro;
    }

    public void setIdUsuarioRegistro(String idUsuarioRegistro) {
        this.idUsuarioRegistro = idUsuarioRegistro;
    }

    public Date getFechaRegistro() {
        return fechaRegistro;
    }

    public void setFechaRegistro(Date fechaRegistro) {
        this.fechaRegistro = fechaRegistro;
    }

    @XmlTransient
    @JsonIgnore
    public List<TbInformeConsumoAtipicoMes> getTbInformeConsumoAtipicoMesList() {
        return tbInformeConsumoAtipicoMesesList;
    }

    public void setTbInformeConsumoAtipicoMesList(List<TbInformeConsumoAtipicoMes> tbInformeConsumoAtipicoMesesList) {
        this.tbInformeConsumoAtipicoMesesList = tbInformeConsumoAtipicoMesesList;
    }

    @Override
    public int hashCode() {
        int hash = 0;
        hash += (idCorrInformeConsumoAtipico != null ? idCorrInformeConsumoAtipico.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof TbInformeConsumoAtipico)) {
            return false;
        }
        TbInformeConsumoAtipico other = (TbInformeConsumoAtipico) object;
        if ((this.idCorrInformeConsumoAtipico == null && other.idCorrInformeConsumoAtipico != null) || (this.idCorrInformeConsumoAtipico != null && !this.idCorrInformeConsumoAtipico.equals(other.idCorrInformeConsumoAtipico))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "comercial.entity.TbInformeConsumoAtipico[ idCorrInformeConsumoAtipico=" + idCorrInformeConsumoAtipico + " ]";
    }
    
}
