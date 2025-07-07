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
import jakarta.persistence.NamedQueries;
import jakarta.persistence.NamedQuery;
import jakarta.persistence.OneToOne;
import jakarta.persistence.Table;
import javax.xml.bind.annotation.XmlRootElement;

/**
 *
 * @author jacostap
 */
@Entity
@Table(name = "tb_recurso_apelacion_resolucion_sunass_articulos_recibos")
@XmlRootElement
@NamedQueries({
    @NamedQuery(name = "TbRecursoApelacionResolucionSunassArticulosRecibos.findAll", query = "SELECT t FROM TbRecursoApelacionResolucionSunassArticulosRecibos t"),
    @NamedQuery(name = "TbRecursoApelacionResolucionSunassArticulosRecibos.findByIdCorrRecursoApelacionResolucionSunassArticulos", query = "SELECT t FROM TbRecursoApelacionResolucionSunassArticulosRecibos t WHERE t.idCorrRecursoApelacionResolucionSunassArticulos = :idCorrRecursoApelacionResolucionSunassArticulos"),
    @NamedQuery(name = "TbRecursoApelacionResolucionSunassArticulosRecibos.findByReciboMes", query = "SELECT t FROM TbRecursoApelacionResolucionSunassArticulosRecibos t WHERE t.reciboMes = :reciboMes"),
    @NamedQuery(name = "TbRecursoApelacionResolucionSunassArticulosRecibos.findByReciboAnio", query = "SELECT t FROM TbRecursoApelacionResolucionSunassArticulosRecibos t WHERE t.reciboAnio = :reciboAnio")})
public class TbRecursoApelacionResolucionSunassArticulosRecibos implements Serializable {
    private static final long serialVersionUID = 1L;
    @Id
    @Basic(optional = false)
    @Column(name = "id_corr_recurso_apelacion_resolucion_sunass_articulos")
    private Long idCorrRecursoApelacionResolucionSunassArticulos;
    @Basic(optional = false)
    @Column(name = "recibo_mes")
    private int reciboMes;
    @Basic(optional = false)
    @Column(name = "recibo_anio")
    private int reciboAnio;
    @JoinColumn(name = "id_corr_recurso_apelacion_resolucion_sunass_articulos", referencedColumnName = "id_corr_recurso_apelacion_resolucion_sunass_articulos", insertable = false, updatable = false)
    @OneToOne(optional = false)
    private TbRecursoApelacionResolucionSunassArticulos tbRecursoApelacionResolucionSunassArticulos;

    public TbRecursoApelacionResolucionSunassArticulosRecibos() {
    }

    public TbRecursoApelacionResolucionSunassArticulosRecibos(Long idCorrRecursoApelacionResolucionSunassArticulos) {
        this.idCorrRecursoApelacionResolucionSunassArticulos = idCorrRecursoApelacionResolucionSunassArticulos;
    }

    public TbRecursoApelacionResolucionSunassArticulosRecibos(Long idCorrRecursoApelacionResolucionSunassArticulos, int reciboMes, int reciboAnio) {
        this.idCorrRecursoApelacionResolucionSunassArticulos = idCorrRecursoApelacionResolucionSunassArticulos;
        this.reciboMes = reciboMes;
        this.reciboAnio = reciboAnio;
    }

    public Long getIdCorrRecursoApelacionResolucionSunassArticulos() {
        return idCorrRecursoApelacionResolucionSunassArticulos;
    }

    public void setIdCorrRecursoApelacionResolucionSunassArticulos(Long idCorrRecursoApelacionResolucionSunassArticulos) {
        this.idCorrRecursoApelacionResolucionSunassArticulos = idCorrRecursoApelacionResolucionSunassArticulos;
    }

    public int getReciboMes() {
        return reciboMes;
    }

    public void setReciboMes(int reciboMes) {
        this.reciboMes = reciboMes;
    }

    public int getReciboAnio() {
        return reciboAnio;
    }

    public void setReciboAnio(int reciboAnio) {
        this.reciboAnio = reciboAnio;
    }

    public TbRecursoApelacionResolucionSunassArticulos getTbRecursoApelacionResolucionSunassArticulos() {
        return tbRecursoApelacionResolucionSunassArticulos;
    }

    public void setTbRecursoApelacionResolucionSunassArticulos(TbRecursoApelacionResolucionSunassArticulos tbRecursoApelacionResolucionSunassArticulos) {
        this.tbRecursoApelacionResolucionSunassArticulos = tbRecursoApelacionResolucionSunassArticulos;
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
        if (!(object instanceof TbRecursoApelacionResolucionSunassArticulosRecibos)) {
            return false;
        }
        TbRecursoApelacionResolucionSunassArticulosRecibos other = (TbRecursoApelacionResolucionSunassArticulosRecibos) object;
        if ((this.idCorrRecursoApelacionResolucionSunassArticulos == null && other.idCorrRecursoApelacionResolucionSunassArticulos != null) || (this.idCorrRecursoApelacionResolucionSunassArticulos != null && !this.idCorrRecursoApelacionResolucionSunassArticulos.equals(other.idCorrRecursoApelacionResolucionSunassArticulos))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "entidades.TbRecursoApelacionResolucionSunassArticulosRecibos[ idCorrRecursoApelacionResolucionSunassArticulos=" + idCorrRecursoApelacionResolucionSunassArticulos + " ]";
    }
    
}
