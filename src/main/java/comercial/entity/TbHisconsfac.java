/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package comercial.entity;

import java.io.Serializable;
import java.util.Date;
import jakarta.persistence.Basic;
import jakarta.persistence.Column;
import jakarta.persistence.EmbeddedId;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.NamedQueries;
import jakarta.persistence.NamedQuery;
import jakarta.persistence.Table;
import jakarta.persistence.Temporal;
import jakarta.persistence.TemporalType;
import javax.xml.bind.annotation.XmlRootElement;

/**
 *
 * @author jacosta
 */
@Entity
@Table(name = "tb_hisconsfac")
@XmlRootElement
@NamedQueries({
    @NamedQuery(name = "TbHisconsfac.findAll", query = "SELECT t FROM TbHisconsfac t"),
    @NamedQuery(name = "TbHisconsfac.findByNumInscripcion", query = "SELECT t FROM TbHisconsfac t WHERE t.tbHisconsfacPK.numInscripcion = :numInscripcion"),
    @NamedQuery(name = "TbHisconsfac.findByAno", query = "SELECT t FROM TbHisconsfac t WHERE t.tbHisconsfacPK.ano = :ano"),
    @NamedQuery(name = "TbHisconsfac.findByMes", query = "SELECT t FROM TbHisconsfac t WHERE t.tbHisconsfacPK.mes = :mes"),
    @NamedQuery(name = "TbHisconsfac.findByIdProvincia", query = "SELECT t FROM TbHisconsfac t WHERE t.idProvincia = :idProvincia"),
    @NamedQuery(name = "TbHisconsfac.findByIdDistrito", query = "SELECT t FROM TbHisconsfac t WHERE t.idDistrito = :idDistrito"),
    @NamedQuery(name = "TbHisconsfac.findByMzn", query = "SELECT t FROM TbHisconsfac t WHERE t.mzn = :mzn"),
    @NamedQuery(name = "TbHisconsfac.findByIdSector", query = "SELECT t FROM TbHisconsfac t WHERE t.idSector = :idSector"),
    @NamedQuery(name = "TbHisconsfac.findByLote", query = "SELECT t FROM TbHisconsfac t WHERE t.lote = :lote"),
    @NamedQuery(name = "TbHisconsfac.findBySublote", query = "SELECT t FROM TbHisconsfac t WHERE t.sublote = :sublote"),
    @NamedQuery(name = "TbHisconsfac.findByIdAmbito", query = "SELECT t FROM TbHisconsfac t WHERE t.idAmbito = :idAmbito"),
    @NamedQuery(name = "TbHisconsfac.findByIdCategoria", query = "SELECT t FROM TbHisconsfac t WHERE t.idCategoria = :idCategoria"),
    @NamedQuery(name = "TbHisconsfac.findByIdSubcategoria", query = "SELECT t FROM TbHisconsfac t WHERE t.idSubcategoria = :idSubcategoria"),
    @NamedQuery(name = "TbHisconsfac.findByFsubcate", query = "SELECT t FROM TbHisconsfac t WHERE t.fsubcate = :fsubcate"),
    @NamedQuery(name = "TbHisconsfac.findByIdMedidor", query = "SELECT t FROM TbHisconsfac t WHERE t.idMedidor = :idMedidor"),
    @NamedQuery(name = "TbHisconsfac.findByFecha", query = "SELECT t FROM TbHisconsfac t WHERE t.fecha = :fecha"),
    @NamedQuery(name = "TbHisconsfac.findByConsumo", query = "SELECT t FROM TbHisconsfac t WHERE t.consumo = :consumo"),
    @NamedQuery(name = "TbHisconsfac.findByCodlec", query = "SELECT t FROM TbHisconsfac t WHERE t.codlec = :codlec"),
    @NamedQuery(name = "TbHisconsfac.findByVolrefa", query = "SELECT t FROM TbHisconsfac t WHERE t.volrefa = :volrefa")})
public class TbHisconsfac implements Serializable {
    private static final long serialVersionUID = 1L;
    @EmbeddedId
    protected TbHisconsfacPK tbHisconsfacPK;
    @Basic(optional = false)
    @Column(name = "id_provincia")
    private int idProvincia;
    @Basic(optional = false)
    @Column(name = "id_distrito")
    private int idDistrito;
    @Basic(optional = false)
    @Column(name = "mzn")
    private int mzn;
    @Basic(optional = false)
    @Column(name = "id_sector")
    private int idSector;
    @Basic(optional = false)
    @Column(name = "lote")
    private int lote;
    @Basic(optional = false)
    @Column(name = "sublote")
    private int sublote;
    @Basic(optional = false)
    @Column(name = "id_ambito")
    private int idAmbito;
    @Basic(optional = false)
    @Column(name = "id_categoria")
    private int idCategoria;
    @Basic(optional = false)
    @Column(name = "id_subcategoria")
    private int idSubcategoria;
    @Basic(optional = false)
    @Column(name = "fsubcate")
    private int fsubcate;
    @Column(name = "id_medidor")
    private String idMedidor;
    @Basic(optional = false)
    @Column(name = "fecha")
    @Temporal(TemporalType.TIMESTAMP)
    private Date fecha;
    @Basic(optional = false)
    @Column(name = "consumo")
    private double consumo;
    @Column(name = "codlec")
    private String codlec;
    // @Max(value=?)  @Min(value=?)//if you know range of your decimal fields consider using these annotations to enforce field validation
    @Column(name = "volrefa")
    private Double volrefa;
    @JoinColumn(name = "num_inscripcion", referencedColumnName = "num_inscripcion", insertable = false, updatable = false)
    @ManyToOne(fetch= FetchType.LAZY,optional = false)
    private TbSuministro tbSuministro;

    public TbHisconsfac() {
    }

    public TbHisconsfac(TbHisconsfacPK tbHisconsfacPK) {
        this.tbHisconsfacPK = tbHisconsfacPK;
    }

    public TbHisconsfac(TbHisconsfacPK tbHisconsfacPK, int idProvincia, int idDistrito, int mzn, int idSector, int lote, int sublote, int idAmbito, int idCategoria, int idSubcategoria, int fsubcate, Date fecha, double consumo) {
        this.tbHisconsfacPK = tbHisconsfacPK;
        this.idProvincia = idProvincia;
        this.idDistrito = idDistrito;
        this.mzn = mzn;
        this.idSector = idSector;
        this.lote = lote;
        this.sublote = sublote;
        this.idAmbito = idAmbito;
        this.idCategoria = idCategoria;
        this.idSubcategoria = idSubcategoria;
        this.fsubcate = fsubcate;
        this.fecha = fecha;
        this.consumo = consumo;
    }

    public TbHisconsfac(long numInscripcion, int ano, int mes) {
        this.tbHisconsfacPK = new TbHisconsfacPK(numInscripcion, ano, mes);
    }

    public TbHisconsfacPK getTbHisconsfacPK() {
        return tbHisconsfacPK;
    }

    public void setTbHisconsfacPK(TbHisconsfacPK tbHisconsfacPK) {
        this.tbHisconsfacPK = tbHisconsfacPK;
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

    public int getMzn() {
        return mzn;
    }

    public void setMzn(int mzn) {
        this.mzn = mzn;
    }

    public int getIdSector() {
        return idSector;
    }

    public void setIdSector(int idSector) {
        this.idSector = idSector;
    }

    public int getLote() {
        return lote;
    }

    public void setLote(int lote) {
        this.lote = lote;
    }

    public int getSublote() {
        return sublote;
    }

    public void setSublote(int sublote) {
        this.sublote = sublote;
    }

    public int getIdAmbito() {
        return idAmbito;
    }

    public void setIdAmbito(int idAmbito) {
        this.idAmbito = idAmbito;
    }

    public int getIdCategoria() {
        return idCategoria;
    }

    public void setIdCategoria(int idCategoria) {
        this.idCategoria = idCategoria;
    }

    public int getIdSubcategoria() {
        return idSubcategoria;
    }

    public void setIdSubcategoria(int idSubcategoria) {
        this.idSubcategoria = idSubcategoria;
    }

    public int getFsubcate() {
        return fsubcate;
    }

    public void setFsubcate(int fsubcate) {
        this.fsubcate = fsubcate;
    }

    public String getIdMedidor() {
        return idMedidor;
    }

    public void setIdMedidor(String idMedidor) {
        this.idMedidor = idMedidor;
    }

    public Date getFecha() {
        return fecha;
    }

    public void setFecha(Date fecha) {
        this.fecha = fecha;
    }

    public double getConsumo() {
        return consumo;
    }

    public void setConsumo(double consumo) {
        this.consumo = consumo;
    }

    public String getCodlec() {
        return codlec;
    }

    public void setCodlec(String codlec) {
        this.codlec = codlec;
    }

    public Double getVolrefa() {
        return volrefa;
    }

    public void setVolrefa(Double volrefa) {
        this.volrefa = volrefa;
    }

    public TbSuministro getTbSuministro() {
        return tbSuministro;
    }

    public void setTbSuministro(TbSuministro tbSuministro) {
        this.tbSuministro = tbSuministro;
    }

    @Override
    public int hashCode() {
        int hash = 0;
        hash += (tbHisconsfacPK != null ? tbHisconsfacPK.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof TbHisconsfac)) {
            return false;
        }
        TbHisconsfac other = (TbHisconsfac) object;
        if ((this.tbHisconsfacPK == null && other.tbHisconsfacPK != null) || (this.tbHisconsfacPK != null && !this.tbHisconsfacPK.equals(other.tbHisconsfacPK))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "comercial.entity.TbHisconsfac[ tbHisconsfacPK=" + tbHisconsfacPK + " ]";
    }
    
}
