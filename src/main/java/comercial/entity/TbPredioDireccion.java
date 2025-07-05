/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package comercial.entity;

import java.io.Serializable;
import jakarta.persistence.Basic;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.NamedQueries;
import jakarta.persistence.NamedQuery;
import jakarta.persistence.OneToOne;
import jakarta.persistence.Table;
import javax.xml.bind.annotation.XmlRootElement;

/**
 *
 * @author jacosta
 */
@Entity
@Table(name = "tb_predio_direccion")
@XmlRootElement
@NamedQueries({
    @NamedQuery(name = "TbPredioDireccion.findAll", query = "SELECT t FROM TbPredioDireccion t"),
    @NamedQuery(name = "TbPredioDireccion.findByNumPredio", query = "SELECT t FROM TbPredioDireccion t WHERE t.numPredio = :numPredio"),
    @NamedQuery(name = "TbPredioDireccion.findByIdProvincia", query = "SELECT t FROM TbPredioDireccion t WHERE t.idProvincia = :idProvincia"),
    @NamedQuery(name = "TbPredioDireccion.findByIdDistrito", query = "SELECT t FROM TbPredioDireccion t WHERE t.idDistrito = :idDistrito"),
    @NamedQuery(name = "TbPredioDireccion.findByIdZona", query = "SELECT t FROM TbPredioDireccion t WHERE t.idZona = :idZona"),
    @NamedQuery(name = "TbPredioDireccion.findByIdVia", query = "SELECT t FROM TbPredioDireccion t WHERE t.idVia = :idVia"),
    @NamedQuery(name = "TbPredioDireccion.findByReferencia", query = "SELECT t FROM TbPredioDireccion t WHERE t.referencia = :referencia"),
    @NamedQuery(name = "TbPredioDireccion.findByNumero", query = "SELECT t FROM TbPredioDireccion t WHERE t.numero = :numero"),
    @NamedQuery(name = "TbPredioDireccion.findByLote", query = "SELECT t FROM TbPredioDireccion t WHERE t.lote = :lote"),
    @NamedQuery(name = "TbPredioDireccion.findByPiso", query = "SELECT t FROM TbPredioDireccion t WHERE t.piso = :piso"),
    @NamedQuery(name = "TbPredioDireccion.findByManzana", query = "SELECT t FROM TbPredioDireccion t WHERE t.manzana = :manzana"),
@NamedQuery(name = "TbPredioDireccion.findByNroDepartament", query = "SELECT t FROM TbPredioDireccion t WHERE t.nroDepartamento = :nroDepartamento")})
public class TbPredioDireccion implements Serializable {
    private static final long serialVersionUID = 1L;
    @Id
    @Basic(optional = false)
    @Column(name = "num_predio")
    private Long numPredio;
    @Basic(optional = false)
    @Column(name = "id_provincia")
    private int idProvincia;
    @Basic(optional = false)
    @Column(name = "id_distrito")
    private int idDistrito;
    @Basic(optional = false)
    @Column(name = "id_zona")
    private int idZona;
    @Basic(optional = false)
    @Column(name = "id_via")
    private int idVia;
    @Column(name = "referencia")
    private String referencia;
    @Column(name = "numero")
    private String numero;
    @Column(name = "lote")
    private String lote;
    @Column(name = "piso")
    private Integer piso;
    @Column(name = "manzana")
    private String manzana;
    @Column(name = "nro_departamento")
    private String nroDepartamento;
    @JoinColumn(name = "num_zona", referencedColumnName = "num_zona")
    @ManyToOne(optional = false)
    private TbZona tbZona;
    @JoinColumn(name = "num_via", referencedColumnName = "num_via")
    @ManyToOne(optional = false)
    private TbVia tbVia;
    @JoinColumn(name = "num_predio", referencedColumnName = "num_predio", insertable = false, updatable = false)
    @OneToOne(optional = false)
    private TbPredio tbPredio;

    public TbPredioDireccion() {
    }

    public TbPredioDireccion(Long numPredio) {
        this.numPredio = numPredio;
    }

    public TbPredioDireccion(Long numPredio, int idProvincia, int idDistrito, int idZona, int idVia) {
        this.numPredio = numPredio;
        this.idProvincia = idProvincia;
        this.idDistrito = idDistrito;
        this.idZona = idZona;
        this.idVia = idVia;
    }

    public String getNroDepartamento() {
        return nroDepartamento;
    }

    public void setNroDepartamento(String nroDepartamento) {
        this.nroDepartamento = nroDepartamento;
    }       

    public Long getNumPredio() {
        return numPredio;
    }

    public void setNumPredio(Long numPredio) {
        this.numPredio = numPredio;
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

    public int getIdZona() {
        return idZona;
    }

    public void setIdZona(int idZona) {
        this.idZona = idZona;
    }

    public int getIdVia() {
        return idVia;
    }

    public void setIdVia(int idVia) {
        this.idVia = idVia;
    }

    public String getReferencia() {
        return referencia;
    }

    public void setReferencia(String referencia) {
        this.referencia = referencia;
    }

    public String getNumero() {
        return numero;
    }

    public void setNumero(String numero) {
        this.numero = numero;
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

    public String getManzana() {
        return manzana;
    }

    public void setManzana(String manzana) {
        this.manzana = manzana;
    }

    public TbZona getTbZona() {
        return tbZona;
    }

    public void setTbZona(TbZona tbZona) {
        this.tbZona = tbZona;
    }

    public TbVia getTbVia() {
        return tbVia;
    }

    public void setTbVia(TbVia tbVia) {
        this.tbVia = tbVia;
    }

    public TbPredio getTbPredio() {
        return tbPredio;
    }

    public void setTbPredio(TbPredio tbPredio) {
        this.tbPredio = tbPredio;
    }

    @Override
    public int hashCode() {
        int hash = 0;
        hash += (numPredio != null ? numPredio.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof TbPredioDireccion)) {
            return false;
        }
        TbPredioDireccion other = (TbPredioDireccion) object;
        if ((this.numPredio == null && other.numPredio != null) || (this.numPredio != null && !this.numPredio.equals(other.numPredio))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "TbPredioDireccion{" + "numPredio=" + numPredio + ", idProvincia=" + idProvincia + ", idDistrito=" + idDistrito + ", idZona=" + idZona + ", idVia=" + idVia + ", referencia=" + referencia + ", numero=" + numero + ", lote=" + lote + ", piso=" + piso + ", manzana=" + manzana + ", nroDepartamento=" + nroDepartamento + ", tbZona=" + tbZona + ", tbVia=" + tbVia + ", tbPredio=" + tbPredio + '}';
    }       
}
