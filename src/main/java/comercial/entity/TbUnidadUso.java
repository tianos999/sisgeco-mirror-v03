/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package comercial.entity;

import java.io.Serializable;
import java.util.Collection;
import jakarta.persistence.Basic;
import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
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
import javax.xml.bind.annotation.XmlRootElement;
import javax.xml.bind.annotation.XmlTransient;
import org.hibernate.annotations.LazyCollection;
import org.hibernate.annotations.LazyCollectionOption;

/**
 *
 * @author jacosta
 */
@Entity
@Table(name = "tb_unidad_uso")
@XmlRootElement
@NamedQueries({
    @NamedQuery(name = "TbUnidadUso.findAll", query = "SELECT t FROM TbUnidadUso t"),
    @NamedQuery(name = "TbUnidadUso.findByNumUnidadUso", query = "SELECT t FROM TbUnidadUso t WHERE t.numUnidadUso = :numUnidadUso"),
    @NamedQuery(name = "TbUnidadUso.findByIdProvincia", query = "SELECT t FROM TbUnidadUso t WHERE t.idProvincia = :idProvincia"),
    @NamedQuery(name = "TbUnidadUso.findByIdDistrito", query = "SELECT t FROM TbUnidadUso t WHERE t.idDistrito = :idDistrito"),
    @NamedQuery(name = "TbUnidadUso.findByNumHabitantes", query = "SELECT t FROM TbUnidadUso t WHERE t.numHabitantes = :numHabitantes"),
    @NamedQuery(name = "TbUnidadUso.findByProrrateo", query = "SELECT t FROM TbUnidadUso t WHERE t.prorrateo = :prorrateo"),
    @NamedQuery(name = "TbUnidadUso.findByIdCiiuT", query = "SELECT t FROM TbUnidadUso t WHERE t.idCiiuT = :idCiiuT"),
    @NamedQuery(name = "TbUnidadUso.findByIdTipoConsumoT", query = "SELECT t FROM TbUnidadUso t WHERE t.idTipoConsumoT = :idTipoConsumoT"),
    @NamedQuery(name = "TbUnidadUso.findByVigente", query = "SELECT t FROM TbUnidadUso t WHERE t.vigente = :vigente"),
    @NamedQuery(name = "TbUnidadUso.findByFlagTemporal", query = "SELECT t FROM TbUnidadUso t WHERE t.flagTemporal = :flagTemporal"),
    @NamedQuery(name = "TbUnidadUso.findByDuracion", query = "SELECT t FROM TbUnidadUso t WHERE t.duracion = :duracion")})
public class TbUnidadUso implements Serializable {

    private static final long serialVersionUID = 1L;
    @Id
    @Basic(optional = false)
    @Column(name = "num_unidad_uso")
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "myGeneradorTbUnidadUso")
    @SequenceGenerator(name = "myGeneradorTbUnidadUso", sequenceName = "se_corr_unidades_uso", allocationSize = 1)
    private Long numUnidadUso;
    @Basic(optional = false)
    @Column(name = "id_provincia")
    private int idProvincia;
    @Basic(optional = false)
    @Column(name = "id_distrito")
    private int idDistrito;
    @Basic(optional = false)
    @Column(name = "num_habitantes")
    private int numHabitantes;
    @Basic(optional = false)
    @Column(name = "prorrateo")
    private double prorrateo;
    @Column(name = "id_ciiu_t")
    private String idCiiuT;
    @Basic(optional = false)
    @Column(name = "id_tipo_consumo_t")
    private String idTipoConsumoT;
    @Basic(optional = false)
    @Column(name = "vigente")
    private boolean vigente;
    @Column(name = "flag_Temporal")
    private boolean flagTemporal;
    @Column(name = "duracion")
    private int duracion;
    @JoinColumn(name = "num_inscripcion", referencedColumnName = "num_inscripcion")
    //@IndexColumn(name="num_inscripcion",base=1,columnDefinition="num_inscripcion")
    //@LazyCollection(LazyCollectionOption.EXTRA)
    //@Fetch(FetchMode.SUBSELECT)
    // @ManyToOne(fetch= FetchType.LAZY,optional = false)
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    private TbSuministro tbSuministro;
//    @JoinColumn(name = "id_subcategoria", referencedColumnName = "id_subcategoria")
//    @ManyToOne(optional = false)
//    private TbSubcategoria tbSubcategoria;
    @OneToMany(mappedBy = "tbUnidadUso")
    @LazyCollection(LazyCollectionOption.EXTRA)
    private Collection<TbHistoricoFacturacionesXConsumo> tbHistoricoFacturacionesXConsumoCollection;
//    @OneToMany(cascade = CascadeType.ALL, mappedBy = "tbUnidadUso")
//    private Collection<TbHistoricoConsumos> tbHistoricoConsumosCollection;
    @OneToMany(cascade = CascadeType.ALL, mappedBy = "tbUnidadUso")
    @LazyCollection(LazyCollectionOption.EXTRA)
    private Collection<TbUnidadUsoCliente> tbUnidadUsoClienteCollection;
    @JoinColumn(name = "id_corr_categoria", referencedColumnName = "id_corr_categoria")
    @ManyToOne(optional = false)
    private TbCategoria tbCategoria;
    @JoinColumn(name = "id_corr_categoria_volumen_asignado", referencedColumnName = "id_corr_categoria_volumen_asignado")
    @ManyToOne
    private TbAmbitoTarifarioCategoriaVolumenesAsignados tbAmbitoTarifarioCategoriaVolumenesAsignados;
    
    public TbUnidadUso() {
    }

    public TbUnidadUso(Long numUnidadUso) {
        this.numUnidadUso = numUnidadUso;
    }

    public TbUnidadUso(Long numUnidadUso, int idProvincia, int idDistrito, int numHabitantes, double prorrateo, String idTipoConsumoT, boolean vigente) {
        this.numUnidadUso = numUnidadUso;
        this.idProvincia = idProvincia;
        this.idDistrito = idDistrito;
        this.numHabitantes = numHabitantes;
        this.prorrateo = prorrateo;
        this.idTipoConsumoT = idTipoConsumoT;
        this.vigente = vigente;
    }

    public TbCategoria getTbCategoria() {
        return tbCategoria;
    }

    public void setTbCategoria(TbCategoria tbCategoria) {
        this.tbCategoria = tbCategoria;
    }

    
    
    public Long getNumUnidadUso() {
        return numUnidadUso;
    }

    public void setNumUnidadUso(Long numUnidadUso) {
        this.numUnidadUso = numUnidadUso;
    }

    public int getIdProvincia() {
        return idProvincia;
    }

    public void setIdProvincia(int idProvincia) {
        this.idProvincia = idProvincia;
    }

    public int getIdDistrito() {
        return idDistrito;
    }

    public void setIdDistrito(int idDistrito) {
        this.idDistrito = idDistrito;
    }

    public int getNumHabitantes() {
        return numHabitantes;
    }

    public void setNumHabitantes(int numHabitantes) {
        this.numHabitantes = numHabitantes;
    }

    public double getProrrateo() {
        return prorrateo;
    }

    public void setProrrateo(double prorrateo) {
        this.prorrateo = prorrateo;
    }

    public String getIdCiiuT() {
        return idCiiuT;
    }

    public void setIdCiiuT(String idCiiuT) {
        this.idCiiuT = idCiiuT;
    }

    public String getIdTipoConsumoT() {
        return idTipoConsumoT;
    }

    public void setIdTipoConsumoT(String idTipoConsumoT) {
        this.idTipoConsumoT = idTipoConsumoT;
    }

    public boolean getVigente() {
        return vigente;
    }

    public void setVigente(boolean vigente) {
        this.vigente = vigente;
    }

    public int getDuracion() {
        return duracion;
    }

    public void setDuracion(int duracion) {
        this.duracion = duracion;
    }

    public boolean getFlagTemporal() {
        return flagTemporal;
    }

    public void setFlagTemporal(boolean flagTemporal) {
        this.flagTemporal = flagTemporal;
    }
    
    public TbSuministro getTbSuministro() {
        return tbSuministro;
    }

    public void setTbSuministro(TbSuministro tbSuministro) {
        this.tbSuministro = tbSuministro;
    }

    public TbAmbitoTarifarioCategoriaVolumenesAsignados getTbAmbitoTarifarioCategoriaVolumenesAsignados() {
        return tbAmbitoTarifarioCategoriaVolumenesAsignados;
    }

    public void setTbAmbitoTarifarioCategoriaVolumenesAsignados(TbAmbitoTarifarioCategoriaVolumenesAsignados tbAmbitoTarifarioCategoriaVolumenesAsignados) {
        this.tbAmbitoTarifarioCategoriaVolumenesAsignados = tbAmbitoTarifarioCategoriaVolumenesAsignados;
    }

//    public TbSubcategoria getTbSubcategoria() {
//        return tbSubcategoria;
//    }
//
//    public void setTbSubcategoria(TbSubcategoria tbSubcategoria) {
//        this.tbSubcategoria = tbSubcategoria;
//    }
    @XmlTransient
    public Collection<TbHistoricoFacturacionesXConsumo> getTbHistoricoFacturacionesXConsumoCollection() {
        return tbHistoricoFacturacionesXConsumoCollection;
    }

    public void setTbHistoricoFacturacionesXConsumoCollection(Collection<TbHistoricoFacturacionesXConsumo> tbHistoricoFacturacionesXConsumoCollection) {
        this.tbHistoricoFacturacionesXConsumoCollection = tbHistoricoFacturacionesXConsumoCollection;
    }

//    @XmlTransient
//    public Collection<TbHistoricoConsumos> getTbHistoricoConsumosCollection() {
//        return tbHistoricoConsumosCollection;
//    }
//
//    public void setTbHistoricoConsumosCollection(Collection<TbHistoricoConsumos> tbHistoricoConsumosCollection) {
//        this.tbHistoricoConsumosCollection = tbHistoricoConsumosCollection;
//    }
    @XmlTransient
    public Collection<TbUnidadUsoCliente> getTbUnidadUsoClienteCollection() {
        return tbUnidadUsoClienteCollection;
    }

    public void setTbUnidadUsoClienteCollection(Collection<TbUnidadUsoCliente> tbUnidadUsoClienteCollection) {
        this.tbUnidadUsoClienteCollection = tbUnidadUsoClienteCollection;
    }

    @Override
    public int hashCode() {
        int hash = 0;
        hash += (numUnidadUso != null ? numUnidadUso.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof TbUnidadUso)) {
            return false;
        }
        TbUnidadUso other = (TbUnidadUso) object;
        if ((this.numUnidadUso == null && other.numUnidadUso != null) || (this.numUnidadUso != null && !this.numUnidadUso.equals(other.numUnidadUso))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "comercial.entity.TbUnidadUso[ numUnidadUso=" + numUnidadUso + " ]";
    }
}
