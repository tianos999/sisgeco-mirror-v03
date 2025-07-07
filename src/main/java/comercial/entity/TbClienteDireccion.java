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
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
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
@Table(name = "tb_cliente_direccion")
@XmlRootElement
@NamedQueries({
    @NamedQuery(name = "TbClienteDireccion.findAll", query = "SELECT t FROM TbClienteDireccion t"),
    @NamedQuery(name = "TbClienteDireccion.findByIdDireccionCliente", query = "SELECT t FROM TbClienteDireccion t WHERE t.idDireccionCliente = :idDireccionCliente"),
    @NamedQuery(name = "TbClienteDireccion.findByIdProvincia", query = "SELECT t FROM TbClienteDireccion t WHERE t.idProvincia = :idProvincia"),
    @NamedQuery(name = "TbClienteDireccion.findByIdDistrito", query = "SELECT t FROM TbClienteDireccion t WHERE t.idDistrito = :idDistrito"),
    @NamedQuery(name = "TbClienteDireccion.findByNumZona", query = "SELECT t FROM TbClienteDireccion t WHERE t.numZona = :numZona"),
    @NamedQuery(name = "TbClienteDireccion.findByNumVia", query = "SELECT t FROM TbClienteDireccion t WHERE t.numVia = :numVia"),
    @NamedQuery(name = "TbClienteDireccion.findByNroMunicipal", query = "SELECT t FROM TbClienteDireccion t WHERE t.nroMunicipal = :nroMunicipal"),
    @NamedQuery(name = "TbClienteDireccion.findByManzana", query = "SELECT t FROM TbClienteDireccion t WHERE t.manzana = :manzana"),
    @NamedQuery(name = "TbClienteDireccion.findByLote", query = "SELECT t FROM TbClienteDireccion t WHERE t.lote = :lote"),
    @NamedQuery(name = "TbClienteDireccion.findByDireccion", query = "SELECT t FROM TbClienteDireccion t WHERE t.direccion = :direccion"),
    @NamedQuery(name = "TbClienteDireccion.findByReferencia", query = "SELECT t FROM TbClienteDireccion t WHERE t.referencia = :referencia"),
    @NamedQuery(name = "TbClienteDireccion.findByNroDepartamento", query = "SELECT t FROM TbClienteDireccion t WHERE t.nroDepartamento = :nroDepartamento")})
public class TbClienteDireccion implements Serializable {

    private static final long serialVersionUID = 1L;
    @Id
    @Basic(optional = false)
    @Column(name = "id_direccion_cliente")
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "myGeneradorTbClienteDireccion")
    @SequenceGenerator(name = "myGeneradorTbClienteDireccion", sequenceName = "se_corr_direccion_cliente", allocationSize = 1)
    private Long idDireccionCliente;
    @Column(name = "id_provincia")
    private Integer idProvincia;
    @Column(name = "id_distrito")
    private Integer idDistrito;
    @Column(name = "num_zona")
    private Integer numZona;
    @Column(name = "num_via")
    private Integer numVia;
    @Column(name = "nro_municipal")
    private String nroMunicipal;
    @Column(name = "manzana")
    private String manzana;
    @Column(name = "lote")
    private String lote;
    @Column(name = "direccion")
    private String direccion;
    @Column(name = "referencia")
    private String referencia;
    @Column(name = "nro_departamento")
    private String nroDepartamento;
    @LazyCollection(LazyCollectionOption.FALSE)
    @OneToMany(cascade = CascadeType.ALL, mappedBy = "tbClienteDireccion")
    private Collection<TbCliente> tbClienteCollection;

    public TbClienteDireccion() {
    }

    public TbClienteDireccion(Long idDireccionCliente) {
        this.idDireccionCliente = idDireccionCliente;
    }

    public Long getIdDireccionCliente() {
        return idDireccionCliente;
    }

    public void setIdDireccionCliente(Long idDireccionCliente) {
        this.idDireccionCliente = idDireccionCliente;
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

    public String getNroMunicipal() {
        return nroMunicipal;
    }

    public void setNroMunicipal(String nroMunicipal) {
        this.nroMunicipal = nroMunicipal;
    }

    public String getManzana() {
        return manzana;
    }

    public void setManzana(String manzana) {
        this.manzana =manzana;
    }

    public String getLote() {
        return lote;
    }

    public void setLote(String lote) {
        this.lote = lote;
    }

    public String getDireccion() {
        return direccion;
    }

    public void setDireccion(String direccion) {
        this.direccion = direccion;
    }

    public String getReferencia() {
        return referencia;
    }

    public void setReferencia(String referencia) {
        this.referencia = referencia;
    }

    public String getNroDepartamento() {
        return nroDepartamento;
    }

    public void setNroDepartamento(String nroDepartamento) {
        this.nroDepartamento = nroDepartamento;
    }

    @XmlTransient
    public Collection<TbCliente> getTbClienteCollection() {
        return tbClienteCollection;
    }

    public void setTbClienteCollection(Collection<TbCliente> tbClienteCollection) {
        this.tbClienteCollection = tbClienteCollection;
    }

    @Override
    public int hashCode() {
        int hash = 0;
        hash += (idDireccionCliente != null ? idDireccionCliente.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof TbClienteDireccion)) {
            return false;
        }
        TbClienteDireccion other = (TbClienteDireccion) object;
        if ((this.idDireccionCliente == null && other.idDireccionCliente != null) || (this.idDireccionCliente != null && !this.idDireccionCliente.equals(other.idDireccionCliente))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "comercial.entity.TbClienteDireccion[ idDireccionCliente=" + idDireccionCliente + " ]";
    }
    
    
}
