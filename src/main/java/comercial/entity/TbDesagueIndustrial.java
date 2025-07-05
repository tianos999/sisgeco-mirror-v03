/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package comercial.entity;

import java.io.Serializable;
import java.math.BigDecimal;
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
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import javax.xml.bind.annotation.XmlRootElement;
import javax.xml.bind.annotation.XmlTransient;

/**
 *
 * @author luico
 */
@Entity
@Table(name = "tb_desague_industrial")
@XmlRootElement
@NamedQueries({
    @NamedQuery(name = "TbDesagueIndustrial.findAll", query = "SELECT t FROM TbDesagueIndustrial t"),
    @NamedQuery(name = "TbDesagueIndustrial.findByIdCorrDesagueIndustrial", query = "SELECT t FROM TbDesagueIndustrial t WHERE t.idCorrDesagueIndustrial = :idCorrDesagueIndustrial"),
    @NamedQuery(name = "TbDesagueIndustrial.findByAbreviatura", query = "SELECT t FROM TbDesagueIndustrial t WHERE t.abreviatura = :abreviatura"),
    @NamedQuery(name = "TbDesagueIndustrial.findByDescripcion", query = "SELECT t FROM TbDesagueIndustrial t WHERE t.descripcion = :descripcion"),
    @NamedQuery(name = "TbDesagueIndustrial.findByVma", query = "SELECT t FROM TbDesagueIndustrial t WHERE t.vma = :vma"),
    @NamedQuery(name = "TbDesagueIndustrial.findByAsignacionPorcentual", query = "SELECT t FROM TbDesagueIndustrial t WHERE t.asignacionPorcentual = :asignacionPorcentual")})
public class TbDesagueIndustrial implements Serializable {
    private static final long serialVersionUID = 1L;
    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "myGeneradorTbDesagueIndustrial")
    @SequenceGenerator(name = "myGeneradorTbDesagueIndustrial", sequenceName = "tb_desague_industrial_id_corr_desague_industrial_seq", allocationSize = 1)
    @Basic(optional = false)
    @NotNull
    @Column(name = "id_corr_desague_industrial")
    private Long idCorrDesagueIndustrial;
    @Basic(optional = false)
    @NotNull
    @Size(min = 1, max = 5)
    @Column(name = "abreviatura")
    private String abreviatura;
    @Basic(optional = false)
    @NotNull
    @Size(min = 1, max = 100)
    @Column(name = "descripcion")
    private String descripcion;
    // @Max(value=?)  @Min(value=?)//if you know range of your decimal fields consider using these annotations to enforce field validation
    @Basic(optional = false)
    @NotNull
    @Column(name = "vma")
    private BigDecimal vma;
    @Basic(optional = false)
    @NotNull
    @Column(name = "asignacion_porcentual")
    private BigDecimal asignacionPorcentual;
    @Basic(optional = false)
    @Column(name = "flag_promueve_corte")
    private boolean flagPromueveCorte;
    @Column(name = "id_tipo_anexo_t")
    private String idTipoAnexoT;
    @Column(name = "name_column")
    private String nameColumn;
    @OneToMany(cascade = CascadeType.ALL, mappedBy = "tbDesagueIndustrial")
    private Collection<TbDesagueIndustrialRangos> tbDesagueIndustrialRangosCollection;

    public TbDesagueIndustrial() {
    }

    public TbDesagueIndustrial(Long idCorrDesagueIndustrial) {
        this.idCorrDesagueIndustrial = idCorrDesagueIndustrial;
    }

    public TbDesagueIndustrial(Long idCorrDesagueIndustrial, String abreviatura, String descripcion, BigDecimal vma, BigDecimal asignacionPorcentual, boolean flagPromueveCorte) {
        this.idCorrDesagueIndustrial = idCorrDesagueIndustrial;
        this.abreviatura = abreviatura;
        this.descripcion = descripcion;
        this.vma = vma;
        this.asignacionPorcentual = asignacionPorcentual;
        this.flagPromueveCorte = flagPromueveCorte;
    }

    public Long getIdCorrDesagueIndustrial() {
        return idCorrDesagueIndustrial;
    }

    public void setIdCorrDesagueIndustrial(Long idCorrDesagueIndustrial) {
        this.idCorrDesagueIndustrial = idCorrDesagueIndustrial;
    }

    public String getAbreviatura() {
        return abreviatura;
    }

    public void setAbreviatura(String abreviatura) {
        this.abreviatura = abreviatura;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }

    public BigDecimal getVma() {
        return vma;
    }

    public void setVma(BigDecimal vma) {
        this.vma = vma;
    }

    public BigDecimal getAsignacionPorcentual() {
        return asignacionPorcentual;
    }

    public void setAsignacionPorcentual(BigDecimal asignacionPorcentual) {
        this.asignacionPorcentual = asignacionPorcentual;
    }
    
    public boolean getFlagPromueveCorte() {
        return flagPromueveCorte;
    }

    public void setFlagPromueveCorte(boolean flagPromueveCorte) {
        this.flagPromueveCorte = flagPromueveCorte;
    }

    public String getIdTipoAnexoT() {
        return idTipoAnexoT;
    }

    public void setIdTipoAnexoT(String idTipoAnexoT) {
        this.idTipoAnexoT = idTipoAnexoT;
    }
    
    public String getNameColumn() {
        return nameColumn;
    }

    public void setNameColumn(String nameColumn) {
        this.nameColumn = nameColumn;
    }
    
    @XmlTransient
    public Collection<TbDesagueIndustrialRangos> getTbDesagueIndustrialRangosCollection() {
        return tbDesagueIndustrialRangosCollection;
    }

    public void setTbDesagueIndustrialRangosCollection(Collection<TbDesagueIndustrialRangos> tbDesagueIndustrialRangosCollection) {
        this.tbDesagueIndustrialRangosCollection = tbDesagueIndustrialRangosCollection;
    }

    @Override
    public int hashCode() {
        int hash = 0;
        hash += (idCorrDesagueIndustrial != null ? idCorrDesagueIndustrial.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof TbDesagueIndustrial)) {
            return false;
        }
        TbDesagueIndustrial other = (TbDesagueIndustrial) object;
        if ((this.idCorrDesagueIndustrial == null && other.idCorrDesagueIndustrial != null) || (this.idCorrDesagueIndustrial != null && !this.idCorrDesagueIndustrial.equals(other.idCorrDesagueIndustrial))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "AX.TbDesagueIndustrial[ idCorrDesagueIndustrial=" + idCorrDesagueIndustrial + " ]";
    }
    
}
