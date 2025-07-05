/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package comercial.entity;

import java.io.Serializable;
import java.util.Collection;
import jakarta.persistence.Basic;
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

/**
 *
 * @author luico
 */
@Entity
@Table(name = "tb_tipo_reclamo_problema")
@XmlRootElement
@NamedQueries({
    @NamedQuery(name = "TbTipoReclamoProblema.findAll", query = "SELECT t FROM TbTipoReclamoProblema t"),
    @NamedQuery(name = "TbTipoReclamoProblema.findByIdCorrTipoReclamoProblema", query = "SELECT t FROM TbTipoReclamoProblema t WHERE t.idCorrTipoReclamoProblema = :idCorrTipoReclamoProblema"),
    @NamedQuery(name = "TbTipoReclamoProblema.findByIdClaseReclamoT", query = "SELECT t FROM TbTipoReclamoProblema t WHERE t.idClaseReclamoT = :idClaseReclamoT"),
    @NamedQuery(name = "TbTipoReclamoProblema.findByIdTipoReclamoT", query = "SELECT t FROM TbTipoReclamoProblema t WHERE t.idTipoReclamoT = :idTipoReclamoT"),
    @NamedQuery(name = "TbTipoReclamoProblema.findByFlagEsProblema", query = "SELECT t FROM TbTipoReclamoProblema t WHERE t.flagEsProblema = :flagEsProblema"),
    @NamedQuery(name = "TbTipoReclamoProblema.findByAbreviaturaSunass", query = "SELECT t FROM TbTipoReclamoProblema t WHERE t.abreviaturaSunass = :abreviaturaSunass"),
    @NamedQuery(name = "TbTipoReclamoProblema.findByDescripcion", query = "SELECT t FROM TbTipoReclamoProblema t WHERE t.descripcion = :descripcion"),
    @NamedQuery(name = "TbTipoReclamoProblema.findByPlazoAtencionComoProblema", query = "SELECT t FROM TbTipoReclamoProblema t WHERE t.plazoAtencionComoProblema = :plazoAtencionComoProblema"),
    @NamedQuery(name = "TbTipoReclamoProblema.findByIdTipoDiasT1", query = "SELECT t FROM TbTipoReclamoProblema t WHERE t.idTipoDiasT1 = :idTipoDiasT1"),
    @NamedQuery(name = "TbTipoReclamoProblema.findByPlazoAtencionComoReclamo", query = "SELECT t FROM TbTipoReclamoProblema t WHERE t.plazoAtencionComoReclamo = :plazoAtencionComoReclamo"),
    @NamedQuery(name = "TbTipoReclamoProblema.findByIdTipoDiasT2", query = "SELECT t FROM TbTipoReclamoProblema t WHERE t.idTipoDiasT2 = :idTipoDiasT2"),
    @NamedQuery(name = "TbTipoReclamoProblema.findByIdSubtipoFacturacionT", query = "SELECT t FROM TbTipoReclamoProblema t WHERE t.idSubtipoFacturacionT = :idSubtipoFacturacionT"),
    @NamedQuery(name = "TbTipoReclamoProblema.findByIdClaseProblemaT", query = "SELECT t FROM TbTipoReclamoProblema t WHERE t.idClaseProblemaT = :idClaseProblemaT"),
    @NamedQuery(name = "TbTipoReclamoProblema.findByIdTipoProblemaT", query = "SELECT t FROM TbTipoReclamoProblema t WHERE t.idTipoProblemaT = :idTipoProblemaT"),
    @NamedQuery(name = "TbTipoReclamoProblema.findByFlagEsReclamo", query = "SELECT t FROM TbTipoReclamoProblema t WHERE t.flagEsReclamo = :flagEsReclamo") 
})
public class TbTipoReclamoProblema implements Serializable {

    private static final long serialVersionUID = 1L;
    @Id
    @Basic(optional = false)
    @NotNull
    @Column(name = "id_corr_tipo_reclamo_problema")
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "myGeneradorTbTipoReclamoProblema")
    @SequenceGenerator(name = "myGeneradorTbTipoReclamoProblema", sequenceName = "se_corr_tipo_reclamo", allocationSize = 1)
    private Long idCorrTipoReclamoProblema;
    @Column(name = "id_clase_reclamo_t")
    private String idClaseReclamoT;
    @Column(name = "id_tipo_reclamo_t")
    private String idTipoReclamoT;
    @Basic(optional = false)
    @NotNull
    @Column(name = "flag_es_problema")
    private boolean flagEsProblema;
    @Basic(optional = false)
    @NotNull
    @Column(name = "flag_es_reclamo")
    private boolean flagEsReclamo;
    @Column(name = "flag_requiere_inspeccion")
    private Boolean flagRequiereInspeccion;
    @Basic(optional = false)
    @NotNull
    @Column(name = "flag_requiere_num_inscripcion")
    private boolean flagRequiereNumInscripcion;
    @Basic(optional = false)
    @NotNull
    @Size(min = 1, max = 7)
    @Column(name = "abreviatura_sunass")
    private String abreviaturaSunass;
    @Basic(optional = false)
    @NotNull
    @Size(min = 1, max = 500)
    @Column(name = "descripcion")
    private String descripcion;
    @Column(name = "plazo_atencion_como_problema")
    private Integer plazoAtencionComoProblema;
    @Size(max = 5)
    @Column(name = "id_tipo_dias_t1")
    private String idTipoDiasT1;
    @Size(max = 5)
    @Column(name = "id_area_siguiente_t")
    private String idAreaSiguienteT;
    @Column(name = "plazo_atencion_como_reclamo")
    private Integer plazoAtencionComoReclamo;
    @Size(min = 1, max = 5)
    @Column(name = "id_tipo_dias_t2")
    private String idTipoDiasT2;
    @Size(max = 5)
    @Column(name = "id_subtipo_facturacion_t")
    private String idSubtipoFacturacionT;
    @Column(name = "id_clase_problema_t")
    private String idClaseProblemaT;
    @Column(name = "id_tipo_problema_t")
    private String idTipoProblemaT;
    @Column(name = "flag_habilitado")
    private Boolean flagHabilitado;
    @OneToMany(mappedBy = "tbTipoReclamoProblema") //se quita cascade = CascadeType.ALL para que se pueda eliminar regisitro de tb_tipo_reclamo_problema_medio_probatorio
    private Collection<TbTipoReclamoProblemaMedioProbatorio> tbTipoReclamoProblemaMedioProbatorioCollection;
    
    public TbTipoReclamoProblema() {
    }

    public TbTipoReclamoProblema(Long idCorrTipoReclamoProblema) {
        this.idCorrTipoReclamoProblema = idCorrTipoReclamoProblema;
    }

    public TbTipoReclamoProblema(Long idCorrTipoReclamoProblema, String idClaseReclamoT, String idTipoReclamoT, boolean flagEsProblema, String abreviaturaSunass, String descripcion, int plazoAtencionComoReclamo, String idTipoDiasT2) {
        this.idCorrTipoReclamoProblema = idCorrTipoReclamoProblema;
        this.idClaseReclamoT = idClaseReclamoT;
        this.idTipoReclamoT = idTipoReclamoT;
        this.flagEsProblema = flagEsProblema;
        this.abreviaturaSunass = abreviaturaSunass;
        this.descripcion = descripcion;
        this.plazoAtencionComoReclamo = plazoAtencionComoReclamo;
        this.idTipoDiasT2 = idTipoDiasT2;
    }

    public Long getIdCorrTipoReclamoProblema() {
        return idCorrTipoReclamoProblema;
    }

    public void setIdCorrTipoReclamoProblema(Long idCorrTipoReclamoProblema) {
        this.idCorrTipoReclamoProblema = idCorrTipoReclamoProblema;
    }

    public String getIdClaseReclamoT() {
        return idClaseReclamoT;
    }

    public void setIdClaseReclamoT(String idClaseReclamoT) {
        this.idClaseReclamoT = idClaseReclamoT;
    }

    public String getIdTipoReclamoT() {
        return idTipoReclamoT;
    }

    public void setIdTipoReclamoT(String idTipoReclamoT) {
        this.idTipoReclamoT = idTipoReclamoT;
    }

    public boolean getFlagEsProblema() {
        return flagEsProblema;
    }

    public void setFlagEsProblema(boolean flagEsProblema) {
        this.flagEsProblema = flagEsProblema;
    }

    public String getAbreviaturaSunass() {
        return abreviaturaSunass;
    }

    public void setAbreviaturaSunass(String abreviaturaSunass) {
        this.abreviaturaSunass = abreviaturaSunass;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }

    public Integer getPlazoAtencionComoProblema() {
        return plazoAtencionComoProblema;
    }

    public void setPlazoAtencionComoProblema(Integer plazoAtencionComoProblema) {
        this.plazoAtencionComoProblema = plazoAtencionComoProblema;
    }

    public String getIdTipoDiasT1() {
        return idTipoDiasT1;
    }

    public void setIdTipoDiasT1(String idTipoDiasT1) {
        this.idTipoDiasT1 = idTipoDiasT1;
    }

    public void setIdAreaSiguienteT(String idAreaSiguienteT) {
        this.idAreaSiguienteT = idAreaSiguienteT;
    }

    public String getIdAreaSiguienteT() {
        return idAreaSiguienteT;
    }

    public Integer getPlazoAtencionComoReclamo() {
        return plazoAtencionComoReclamo;
    }

    public void setPlazoAtencionComoReclamo(Integer plazoAtencionComoReclamo) {
        this.plazoAtencionComoReclamo = plazoAtencionComoReclamo;
    }

    public String getIdTipoDiasT2() {
        return idTipoDiasT2;
    }

    public void setIdTipoDiasT2(String idTipoDiasT2) {
        this.idTipoDiasT2 = idTipoDiasT2;
    }

    public String getIdSubtipoFacturacionT() {
        return idSubtipoFacturacionT;
    }

    public void setIdSubtipoFacturacionT(String idSubtipoFacturacionT) {
        this.idSubtipoFacturacionT = idSubtipoFacturacionT;
    }

    public Boolean isFlagRequiereInspeccion() {
        return flagRequiereInspeccion;
    }

    public void setFlagRequiereInspeccion(Boolean flagRequiereInspeccion) {
        this.flagRequiereInspeccion = flagRequiereInspeccion;
    }

    public boolean isFlagRequiereNumInscripcion() {
        return flagRequiereNumInscripcion;
    }

    public void setFlagRequiereNumInscripcion(boolean flagRequiereNumInscripcion) {
        this.flagRequiereNumInscripcion = flagRequiereNumInscripcion;
    }

    public boolean getFlagEsReclamo() {
        return flagEsReclamo;
    }

    public void setFlagEsReclamo(boolean flagEsReclamo) {
        this.flagEsReclamo = flagEsReclamo;
    }

    public String getIdClaseProblemaT() {
        return idClaseProblemaT;
    }

    public void setIdClaseProblemaT(String idClaseProblemaT) {
        this.idClaseProblemaT = idClaseProblemaT;
    }

    public String getIdTipoProblemaT() {
        return idTipoProblemaT;
    }

    public void setIdTipoProblemaT(String idTipoProblemaT) {
        this.idTipoProblemaT = idTipoProblemaT;
    }

    public Boolean getFlagHabilitado() {
        return flagHabilitado;
    }

    public void setFlagHabilitado(Boolean flagHabilitado) {
        this.flagHabilitado = flagHabilitado;
    }
    
    public Collection<TbTipoReclamoProblemaMedioProbatorio> getTbTipoReclamoProblemaMedioProbatorioCollection() {
        return tbTipoReclamoProblemaMedioProbatorioCollection;
    }

    public void setTbTipoReclamoProblemaMedioProbatorioCollection(Collection<TbTipoReclamoProblemaMedioProbatorio> tbTipoReclamoProblemaMedioProbatorioCollection) {
        this.tbTipoReclamoProblemaMedioProbatorioCollection = tbTipoReclamoProblemaMedioProbatorioCollection;
    }
    
    @Override
    public int hashCode() {
        int hash = 0;
        hash += (idCorrTipoReclamoProblema != null ? idCorrTipoReclamoProblema.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof TbTipoReclamoProblema)) {
            return false;
        }
        TbTipoReclamoProblema other = (TbTipoReclamoProblema) object;
        if ((this.idCorrTipoReclamoProblema == null && other.idCorrTipoReclamoProblema != null) || (this.idCorrTipoReclamoProblema != null && !this.idCorrTipoReclamoProblema.equals(other.idCorrTipoReclamoProblema))) {
            return false;
        }
        return true;
    }
 
    @Override
    public String toString() {
        return "TbTipoReclamoProblema{" + "idCorrTipoReclamoProblema=" + idCorrTipoReclamoProblema + ", idClaseReclamoT=" + idClaseReclamoT + ", idTipoReclamoT=" + idTipoReclamoT + ", flagEsProblema=" + flagEsProblema + ", flagEsReclamo=" + flagEsReclamo + ", flagRequiereInspeccion=" + flagRequiereInspeccion + ", flagRequiereNumInscripcion=" + flagRequiereNumInscripcion + ", abreviaturaSunass=" + abreviaturaSunass + ", descripcion=" + descripcion + ", plazoAtencionComoProblema=" + plazoAtencionComoProblema + ", idTipoDiasT1=" + idTipoDiasT1 + ", idAreaSiguienteT=" + idAreaSiguienteT + ", plazoAtencionComoReclamo=" + plazoAtencionComoReclamo + ", idTipoDiasT2=" + idTipoDiasT2 + ", idSubtipoFacturacionT=" + idSubtipoFacturacionT + '}';
    }
    
}
