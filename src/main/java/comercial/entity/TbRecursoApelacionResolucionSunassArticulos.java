/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package comercial.entity;

import java.io.Serializable;
import javax.persistence.Basic;
import javax.persistence.CascadeType;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.NamedQueries;
import javax.persistence.NamedQuery;
import javax.persistence.OneToOne;
import javax.persistence.SequenceGenerator;
import javax.persistence.Table;
import javax.xml.bind.annotation.XmlRootElement;

/**
 *
 * @author jacostap
 */
@Entity
@Table(name = "tb_recurso_apelacion_resolucion_sunass_articulos")
@XmlRootElement
@NamedQueries({
    @NamedQuery(name = "TbRecursoApelacionResolucionSunassArticulos.findAll", query = "SELECT t FROM TbRecursoApelacionResolucionSunassArticulos t"),
    @NamedQuery(name = "TbRecursoApelacionResolucionSunassArticulos.findByIdCorrRecursoApelacionResolucionSunassArticulos", query = "SELECT t FROM TbRecursoApelacionResolucionSunassArticulos t WHERE t.idCorrRecursoApelacionResolucionSunassArticulos = :idCorrRecursoApelacionResolucionSunassArticulos"),
    @NamedQuery(name = "TbRecursoApelacionResolucionSunassArticulos.findByArtNumero", query = "SELECT t FROM TbRecursoApelacionResolucionSunassArticulos t WHERE t.artNumero = :artNumero"),
    @NamedQuery(name = "TbRecursoApelacionResolucionSunassArticulos.findByArtDescripcion", query = "SELECT t FROM TbRecursoApelacionResolucionSunassArticulos t WHERE t.artDescripcion = :artDescripcion"),
    @NamedQuery(name = "TbRecursoApelacionResolucionSunassArticulos.findByIdTipoEstadoArticuloSunass", query = "SELECT t FROM TbRecursoApelacionResolucionSunassArticulos t WHERE t.idTipoEstadoArticuloSunassT = :idTipoEstadoArticuloSunassT")})
public class TbRecursoApelacionResolucionSunassArticulos implements Serializable {
    private static final long serialVersionUID = 1L;
    @Id
    @Basic(optional = false)
    @Column(name = "id_corr_recurso_apelacion_resolucion_sunass_articulos")
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "myGeneradorTbRecursoApelacionResolucionSunassArticulos")
    @SequenceGenerator(name = "myGeneradorTbRecursoApelacionResolucionSunassArticulos", sequenceName = "tb_recurso_apelacion_resoluci_id_corr_recurso_apelacion_res_seq", allocationSize = 1)
    private Long idCorrRecursoApelacionResolucionSunassArticulos;
    @Basic(optional = false)
    @Column(name = "art_numero")
    private String artNumero;
    @Basic(optional = false)
    @Column(name = "art_descripcion")
    private String artDescripcion;
    @Basic(optional = false)
    @Column(name = "id_tipo_estado_articulo_sunass_t")
    private String idTipoEstadoArticuloSunassT;
    @Basic(optional = false)
    @Column(name = "des_tipo_estado_articulo_sunass_t")
    private String desTipoEstadoArticuloSunassT;        
    @JoinColumn(name = "id_corr_tb_recurso_apelacion_resolucion_sunass", referencedColumnName = "id_corr_tb_recurso_apelacion_resolucion_sunass")
    @ManyToOne(optional = false)
    private TbRecursoApelacionResolucionSunass tbRecursoApelacionResolucionSunass;
    @OneToOne(cascade = CascadeType.ALL, mappedBy = "tbRecursoApelacionResolucionSunassArticulos")
    private TbRecursoApelacionResolucionSunassArticulosRecibos tbRecursoApelacionResolucionSunassArticulosRecibos;

    public TbRecursoApelacionResolucionSunassArticulos() {
    }

    public TbRecursoApelacionResolucionSunassArticulos(Long idCorrRecursoApelacionResolucionSunassArticulos) {
        this.idCorrRecursoApelacionResolucionSunassArticulos = idCorrRecursoApelacionResolucionSunassArticulos;
    }

    public TbRecursoApelacionResolucionSunassArticulos(Long idCorrRecursoApelacionResolucionSunassArticulos, String artNumero, String artDescripcion, String idTipoEstadoArticuloSunassT) {
        this.idCorrRecursoApelacionResolucionSunassArticulos = idCorrRecursoApelacionResolucionSunassArticulos;
        this.artNumero = artNumero;
        this.artDescripcion = artDescripcion;
        this.idTipoEstadoArticuloSunassT = idTipoEstadoArticuloSunassT;
    }

    public Long getIdCorrRecursoApelacionResolucionSunassArticulos() {
        return idCorrRecursoApelacionResolucionSunassArticulos;
    }

    public void setIdCorrRecursoApelacionResolucionSunassArticulos(Long idCorrRecursoApelacionResolucionSunassArticulos) {
        this.idCorrRecursoApelacionResolucionSunassArticulos = idCorrRecursoApelacionResolucionSunassArticulos;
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

    public String getDesTipoEstadoArticuloSunassT() {
        return desTipoEstadoArticuloSunassT;
    }

    public void setDesTipoEstadoArticuloSunassT(String desTipoEstadoArticuloSunassT) {
        this.desTipoEstadoArticuloSunassT = desTipoEstadoArticuloSunassT;
    }
    
    public TbRecursoApelacionResolucionSunassArticulosRecibos getTbRecursoApelacionResolucionSunassArticulosRecibos() {
        return tbRecursoApelacionResolucionSunassArticulosRecibos;
    }

    public void setTbRecursoApelacionResolucionSunassArticulosRecibos(TbRecursoApelacionResolucionSunassArticulosRecibos tbRecursoApelacionResolucionSunassArticulosRecibos) {
        this.tbRecursoApelacionResolucionSunassArticulosRecibos = tbRecursoApelacionResolucionSunassArticulosRecibos;
    }

    public TbRecursoApelacionResolucionSunass getTbRecursoApelacionResolucionSunass() {
        return tbRecursoApelacionResolucionSunass;
    }

    public void setTbRecursoApelacionResolucionSunass(TbRecursoApelacionResolucionSunass tbRecursoApelacionResolucionSunass) {
        this.tbRecursoApelacionResolucionSunass = tbRecursoApelacionResolucionSunass;
    }

    @Override
    public int hashCode() {
        int hash = 0;
        hash += (idCorrRecursoApelacionResolucionSunassArticulos != null ? idCorrRecursoApelacionResolucionSunassArticulos.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof TbRecursoApelacionResolucionSunassArticulos)) {
            return false;
        }
        TbRecursoApelacionResolucionSunassArticulos other = (TbRecursoApelacionResolucionSunassArticulos) object;
        if ((this.idCorrRecursoApelacionResolucionSunassArticulos == null && other.idCorrRecursoApelacionResolucionSunassArticulos != null) || (this.idCorrRecursoApelacionResolucionSunassArticulos != null && !this.idCorrRecursoApelacionResolucionSunassArticulos.equals(other.idCorrRecursoApelacionResolucionSunassArticulos))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "entidades.TbRecursoApelacionResolucionSunassArticulos[ idCorrRecursoApelacionResolucionSunassArticulos=" + idCorrRecursoApelacionResolucionSunassArticulos + " ]";
    }
    
}
