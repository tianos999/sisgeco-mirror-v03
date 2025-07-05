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
import jakarta.persistence.Table;
import javax.xml.bind.annotation.XmlRootElement;

/**
 *
 * @author EYLER CRUZ
 */
@Entity
@Table(name = "tb_queja_resolucion_sunass_articulos")
@XmlRootElement
@NamedQueries({
    @NamedQuery(name = "TbQuejaResolucionSunassArticulos.findAll", query = "SELECT t FROM TbQuejaResolucionSunassArticulos t"),
    @NamedQuery(name = "TbQuejaResolucionSunassArticulos.findByIdCorrQuejaResolucionSunassArticulos", query = "SELECT t FROM TbQuejaResolucionSunassArticulos t WHERE t.idCorrQuejaResolucionSunassArticulos = :idCorrQuejaResolucionSunassArticulos"),
    @NamedQuery(name = "TbQuejaResolucionSunassArticulos.findByArtNumero", query = "SELECT t FROM TbQuejaResolucionSunassArticulos t WHERE t.artNumero = :artNumero"),
    @NamedQuery(name = "TbQuejaResolucionSunassArticulos.findByArtDescripcion", query = "SELECT t FROM TbQuejaResolucionSunassArticulos t WHERE t.artDescripcion = :artDescripcion"),
    @NamedQuery(name = "TbQuejaResolucionSunassArticulos.findByIdTipoEstadoArticuloSunassT", query = "SELECT t FROM TbQuejaResolucionSunassArticulos t WHERE t.idTipoEstadoArticuloSunassT = :idTipoEstadoArticuloSunassT")})
public class TbQuejaResolucionSunassArticulos implements Serializable {

    private static final long serialVersionUID = 1L;
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Basic(optional = false)
    @Column(name = "id_corr_queja_resolucion_sunass_articulos")
    private Long idCorrQuejaResolucionSunassArticulos;
    @Basic(optional = false)
    @Column(name = "art_numero")
    private String artNumero;
    @Basic(optional = false)
    @Column(name = "art_descripcion")
    private String artDescripcion;
    @Basic(optional = false)
    @Column(name = "id_tipo_estado_articulo_sunass_t")
    private String idTipoEstadoArticuloSunassT;    
    @JoinColumn(name = "id_corr_tb_queja_resolucion_sunass", referencedColumnName = "id_corr_tb_queja_resolucion_sunass")
    @ManyToOne(optional = false)
    private TbQuejaResolucionSunass tbQuejaResolucionSunass;

    public TbQuejaResolucionSunassArticulos() {
    }

    public TbQuejaResolucionSunassArticulos(Long idCorrQuejaResolucionSunassArticulos) {
        this.idCorrQuejaResolucionSunassArticulos = idCorrQuejaResolucionSunassArticulos;
    }

    public TbQuejaResolucionSunassArticulos(Long idCorrQuejaResolucionSunassArticulos, String artNumero, String artDescripcion, String idTipoEstadoArticuloSunassT) {
        this.idCorrQuejaResolucionSunassArticulos = idCorrQuejaResolucionSunassArticulos;
        this.artNumero = artNumero;
        this.artDescripcion = artDescripcion;
        this.idTipoEstadoArticuloSunassT = idTipoEstadoArticuloSunassT;
    }

    public Long getIdCorrQuejaResolucionSunassArticulos() {
        return idCorrQuejaResolucionSunassArticulos;
    }

    public void setIdCorrQuejaResolucionSunassArticulos(Long idCorrQuejaResolucionSunassArticulos) {
        this.idCorrQuejaResolucionSunassArticulos = idCorrQuejaResolucionSunassArticulos;
    }

    public String getArtNumero() {
        return artNumero;
    }

    public void setArtNumero(String artNumero) {
        this.artNumero = artNumero;
    }

    public String getArtDescripcion() {
        return artDescripcion;
    }

    public void setArtDescripcion(String artDescripcion) {
        this.artDescripcion = artDescripcion;
    }

    public String getIdTipoEstadoArticuloSunassT() {
        return idTipoEstadoArticuloSunassT;
    }

    public void setIdTipoEstadoArticuloSunassT(String idTipoEstadoArticuloSunassT) {
        this.idTipoEstadoArticuloSunassT = idTipoEstadoArticuloSunassT;
    }

    public TbQuejaResolucionSunass getTbQuejaResolucionSunass() {
        return tbQuejaResolucionSunass;
    }

    public void setTbQuejaResolucionSunass(TbQuejaResolucionSunass tbQuejaResolucionSunass) {
        this.tbQuejaResolucionSunass = tbQuejaResolucionSunass;
    }

    @Override
    public int hashCode() {
        int hash = 0;
        hash += (idCorrQuejaResolucionSunassArticulos != null ? idCorrQuejaResolucionSunassArticulos.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof TbQuejaResolucionSunassArticulos)) {
            return false;
        }
        TbQuejaResolucionSunassArticulos other = (TbQuejaResolucionSunassArticulos) object;
        if ((this.idCorrQuejaResolucionSunassArticulos == null && other.idCorrQuejaResolucionSunassArticulos != null) || (this.idCorrQuejaResolucionSunassArticulos != null && !this.idCorrQuejaResolucionSunassArticulos.equals(other.idCorrQuejaResolucionSunassArticulos))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "entidades.TbQuejaResolucionSunassArticulos[ idCorrQuejaResolucionSunassArticulos=" + idCorrQuejaResolucionSunassArticulos + " ]";
    }
    
}
