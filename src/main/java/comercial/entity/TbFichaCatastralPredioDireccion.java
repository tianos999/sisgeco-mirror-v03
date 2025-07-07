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
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.NamedQueries;
import jakarta.persistence.NamedQuery;
import jakarta.persistence.OneToOne;
import jakarta.persistence.Table;
import javax.xml.bind.annotation.XmlRootElement;

/**
 *
 * @author root
 */
@Entity
@Table(name = "tb_ficha_catastral_predio_direccion")
@XmlRootElement
@NamedQueries({
    @NamedQuery(name = "TbFichaCatastralPredioDireccion.findAll", query = "SELECT t FROM TbFichaCatastralPredioDireccion t"),
    @NamedQuery(name = "TbFichaCatastralPredioDireccion.findByIdCorrFicha", query = "SELECT t FROM TbFichaCatastralPredioDireccion t WHERE t.idCorrFicha = :idCorrFicha"),
    @NamedQuery(name = "TbFichaCatastralPredioDireccion.findByIdProvincia", query = "SELECT t FROM TbFichaCatastralPredioDireccion t WHERE t.idProvincia = :idProvincia"),
    @NamedQuery(name = "TbFichaCatastralPredioDireccion.findByIdDistrito", query = "SELECT t FROM TbFichaCatastralPredioDireccion t WHERE t.idDistrito = :idDistrito"),
    @NamedQuery(name = "TbFichaCatastralPredioDireccion.findByNumZona", query = "SELECT t FROM TbFichaCatastralPredioDireccion t WHERE t.numZona = :numZona"),
    @NamedQuery(name = "TbFichaCatastralPredioDireccion.findByNumVia", query = "SELECT t FROM TbFichaCatastralPredioDireccion t WHERE t.numVia = :numVia"),
    @NamedQuery(name = "TbFichaCatastralPredioDireccion.findByManzana", query = "SELECT t FROM TbFichaCatastralPredioDireccion t WHERE t.manzana = :manzana"),
    @NamedQuery(name = "TbFichaCatastralPredioDireccion.findByLote", query = "SELECT t FROM TbFichaCatastralPredioDireccion t WHERE t.lote = :lote"),
    @NamedQuery(name = "TbFichaCatastralPredioDireccion.findByNumero", query = "SELECT t FROM TbFichaCatastralPredioDireccion t WHERE t.numero = :numero"),
    @NamedQuery(name = "TbFichaCatastralPredioDireccion.findByPiso", query = "SELECT t FROM TbFichaCatastralPredioDireccion t WHERE t.piso = :piso"),
    @NamedQuery(name = "TbFichaCatastralPredioDireccion.findByReferencia", query = "SELECT t FROM TbFichaCatastralPredioDireccion t WHERE t.referencia = :referencia"),
    @NamedQuery(name = "TbFichaCatastralPredioDireccion.findByDireccionConjunta", query = "SELECT t FROM TbFichaCatastralPredioDireccion t WHERE t.direccionConjunta = :direccionConjunta")})
public class TbFichaCatastralPredioDireccion implements Serializable {

    private static final long serialVersionUID = 1L;
    @Id
    @Basic(optional = false)
    @Column(name = "id_corr_ficha")
    private Long idCorrFicha;
    @Basic(optional = false)
    @Column(name = "id_provincia")
    private Integer idProvincia;
    @Basic(optional = false)
    @Column(name = "id_distrito")
    private Integer idDistrito;
    @Basic(optional = false)
    @Column(name = "num_zona")
    private Integer numZona;
    @Basic(optional = false)
    @Column(name = "num_via")
    private Integer numVia;
    @Column(name = "manzana")
    private String manzana;
    @Column(name = "lote")
    private String lote;
    @Column(name = "numero_municipal")
    private String numeroMunicipal;
    @Column(name = "block")
    private String block;
    @Column(name = "piso")
    private Integer piso;
    @Column(name = "numero")
    private String numero;
    @Column(name = "referencia")
    private String referencia;
    @Basic(optional = false)
    @Column(name = "direccion_conjunta")
    private String direccionConjunta;
    @JoinColumn(name = "id_corr_ficha", referencedColumnName = "id_corr_ficha", insertable = false, updatable = false)
    @OneToOne(optional = false)
    private TbFichaCatastral tbFichaCatastral;

    public TbFichaCatastralPredioDireccion() {
    }

    public TbFichaCatastralPredioDireccion(Long idCorrFicha) {
        this.idCorrFicha = idCorrFicha;
    }

    public TbFichaCatastralPredioDireccion(Long idCorrFicha, Integer idProvincia, Integer idDistrito, Integer numZona, Integer numVia, String direccionConjunta) {
        this.idCorrFicha = idCorrFicha;
        this.idProvincia = idProvincia;
        this.idDistrito = idDistrito;
        this.numZona = numZona;
        this.numVia = numVia;
        this.direccionConjunta = direccionConjunta;
    }

    public Long getIdCorrFicha() {
        return idCorrFicha;
    }

    public void setIdCorrFicha(Long idCorrFicha) {
        this.idCorrFicha = idCorrFicha;
    }

    public Integer getIdProvincia() {
        return idProvincia;
    }

    public void setIdProvincia(Integer idProvincia) {
        this.idProvincia = idProvincia;
    }

    public Integer getIdDistrito() {
        return idDistrito;
    }

    public void setIdDistrito(Integer idDistrito) {
        this.idDistrito = idDistrito;
    }

    public Integer getNumZona() {
        return numZona;
    }

    public void setNumZona(Integer numZona) {
        this.numZona = numZona;
    }

    public Integer getNumVia() {
        return numVia;
    }

    public void setNumVia(Integer numVia) {
        this.numVia = numVia;
    }

    public String getManzana() {
        return manzana;
    }

    public void setManzana(String manzana) {
        this.manzana = manzana;
    }

    public String getLote() {
        return lote;
    }

    public void setLote(String lote) {
        this.lote = lote;
    }

    public Integer getPiso() {
        return piso;
    }

    public void setPiso(Integer piso) {
        this.piso = piso;
    }

    public String getReferencia() {
        return referencia;
    }

    public void setReferencia(String referencia) {
        this.referencia = referencia;
    }

    public String getDireccionConjunta() {
        return direccionConjunta;
    }

    public void setDireccionConjunta(String direccionConjunta) {
        this.direccionConjunta = direccionConjunta;
    }

    public String getNumeroMunicipal() {
        return numeroMunicipal;
    }

    public void setNumeroMunicipal(String numeroMunicipal) {
        this.numeroMunicipal = numeroMunicipal;
    }

    public String getBlock() {
        return block;
    }

    public void setBlock(String block) {
        this.block = block;
    }

    public String getNumero() {
        return numero;
    }

    public void setNumero(String numero) {
        this.numero = numero;
    }

    public TbFichaCatastral getTbFichaCatastral() {
        return tbFichaCatastral;
    }

    public void setTbFichaCatastral(TbFichaCatastral tbFichaCatastral) {
        this.tbFichaCatastral = tbFichaCatastral;
    }

    @Override
    public int hashCode() {
        int hash = 0;
        hash += (idCorrFicha != null ? idCorrFicha.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof TbFichaCatastralPredioDireccion)) {
            return false;
        }
        TbFichaCatastralPredioDireccion other = (TbFichaCatastralPredioDireccion) object;
        if ((this.idCorrFicha == null && other.idCorrFicha != null) || (this.idCorrFicha != null && !this.idCorrFicha.equals(other.idCorrFicha))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "TbFichaCatastralPredioDireccion{" + "idCorrFicha=" + idCorrFicha + ", idProvincia=" + idProvincia + ", idDistrito=" + idDistrito + ", numZona=" + numZona + ", numVia=" + numVia + ", manzana=" + manzana + ", lote=" + lote + ", numeroMunicipal=" + numeroMunicipal + ", block=" + block + ", piso=" + piso + ", numero=" + numero + ", referencia=" + referencia + ", direccionConjunta=" + direccionConjunta + ", tbFichaCatastral=" + tbFichaCatastral + '}';
    }

   

}
