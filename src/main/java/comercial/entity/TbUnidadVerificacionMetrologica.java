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
import jakarta.persistence.NamedQueries;
import jakarta.persistence.NamedQuery;
import jakarta.persistence.Table;
import javax.xml.bind.annotation.XmlRootElement;

/**
 *
 * @author EYLER CRUZ
 */
@Entity
@Table(name = "tb_unidad_verificacion_metrologica")
@XmlRootElement
@NamedQueries({
    @NamedQuery(name = "TbUnidadVerificacionMetrologica.findAll", query = "SELECT t FROM TbUnidadVerificacionMetrologica t"),
    @NamedQuery(name = "TbUnidadVerificacionMetrologica.findByIdCorrUvm", query = "SELECT t FROM TbUnidadVerificacionMetrologica t WHERE t.idCorrUvm = :idCorrUvm"),
    @NamedQuery(name = "TbUnidadVerificacionMetrologica.findByUvm", query = "SELECT t FROM TbUnidadVerificacionMetrologica t WHERE t.uvm = :uvm"),
    @NamedQuery(name = "TbUnidadVerificacionMetrologica.findByDescripcionUvm", query = "SELECT t FROM TbUnidadVerificacionMetrologica t WHERE t.descripcionUvm = :descripcionUvm"),
    @NamedQuery(name = "TbUnidadVerificacionMetrologica.findByDescProvincia", query = "SELECT t FROM TbUnidadVerificacionMetrologica t WHERE t.descProvincia = :descProvincia"),
    @NamedQuery(name = "TbUnidadVerificacionMetrologica.findByDescDistrito", query = "SELECT t FROM TbUnidadVerificacionMetrologica t WHERE t.descDistrito = :descDistrito"),
    @NamedQuery(name = "TbUnidadVerificacionMetrologica.findByDireccion", query = "SELECT t FROM TbUnidadVerificacionMetrologica t WHERE t.direccion = :direccion"),
    @NamedQuery(name = "TbUnidadVerificacionMetrologica.findByNroMunicipal", query = "SELECT t FROM TbUnidadVerificacionMetrologica t WHERE t.nroMunicipal = :nroMunicipal"),
    @NamedQuery(name = "TbUnidadVerificacionMetrologica.findByLote", query = "SELECT t FROM TbUnidadVerificacionMetrologica t WHERE t.lote = :lote"),
    @NamedQuery(name = "TbUnidadVerificacionMetrologica.findByManzana", query = "SELECT t FROM TbUnidadVerificacionMetrologica t WHERE t.manzana = :manzana")})
public class TbUnidadVerificacionMetrologica implements Serializable {

    private static final long serialVersionUID = 1L;
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Basic(optional = false)
    @Column(name = "id_corr_uvm")
    private Integer idCorrUvm;
    @Basic(optional = false)
    @Column(name = "uvm")
    private String uvm;
    @Column(name = "descripcion_uvm")
    private String descripcionUvm;
    @Column(name = "desc_provincia")
    private String descProvincia;
    @Column(name = "desc_distrito")
    private String descDistrito;
    @Column(name = "direccion")
    private String direccion;
    @Column(name = "nro_municipal")
    private String nroMunicipal;
    @Column(name = "lote")
    private String lote;
    @Column(name = "manzana")
    private String manzana;

    public TbUnidadVerificacionMetrologica() {
    }

    public TbUnidadVerificacionMetrologica(Integer idCorrUvm) {
        this.idCorrUvm = idCorrUvm;
    }

    public TbUnidadVerificacionMetrologica(Integer idCorrUvm, String uvm) {
        this.idCorrUvm = idCorrUvm;
        this.uvm = uvm;
    }

    public Integer getIdCorrUvm() {
        return idCorrUvm;
    }

    public void setIdCorrUvm(Integer idCorrUvm) {
        this.idCorrUvm = idCorrUvm;
    }

    public String getUvm() {
        return uvm;
    }

    public void setUvm(String uvm) {
        this.uvm = uvm;
    }

    public String getDescripcionUvm() {
        return descripcionUvm;
    }

    public void setDescripcionUvm(String descripcionUvm) {
        this.descripcionUvm = descripcionUvm;
    }

    public String getDescProvincia() {
        return descProvincia;
    }

    public void setDescProvincia(String descProvincia) {
        this.descProvincia = descProvincia;
    }

    public String getDescDistrito() {
        return descDistrito;
    }

    public void setDescDistrito(String descDistrito) {
        this.descDistrito = descDistrito;
    }

    public String getDireccion() {
        return direccion;
    }

    public void setDireccion(String direccion) {
        this.direccion = direccion;
    }

    public String getNroMunicipal() {
        return nroMunicipal;
    }

    public void setNroMunicipal(String nroMunicipal) {
        this.nroMunicipal = nroMunicipal;
    }

    public String getLote() {
        return lote;
    }

    public void setLote(String lote) {
        this.lote = lote;
    }

    public String getManzana() {
        return manzana;
    }

    public void setManzana(String manzana) {
        this.manzana = manzana;
    }

    @Override
    public int hashCode() {
        int hash = 0;
        hash += (idCorrUvm != null ? idCorrUvm.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof TbUnidadVerificacionMetrologica)) {
            return false;
        }
        TbUnidadVerificacionMetrologica other = (TbUnidadVerificacionMetrologica) object;
        if ((this.idCorrUvm == null && other.idCorrUvm != null) || (this.idCorrUvm != null && !this.idCorrUvm.equals(other.idCorrUvm))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "entidades.TbUnidadVerificacionMetrologica[ idCorrUvm=" + idCorrUvm + " ]";
    }
    
}
