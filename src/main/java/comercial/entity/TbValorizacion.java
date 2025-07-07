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
import jakarta.persistence.Table;
import javax.xml.bind.annotation.XmlRootElement;

/**
 *
 * @author jacosta
 */
@Entity
@Table(name = "tb_valorizacion")
@XmlRootElement
@NamedQueries({
    @NamedQuery(name = "TbValorizacion.findAll", query = "SELECT t FROM TbValorizacion t"),
    @NamedQuery(name = "TbValorizacion.findByIdValorizacion", query = "SELECT t FROM TbValorizacion t WHERE t.idValorizacion = :idValorizacion"),
    @NamedQuery(name = "TbValorizacion.findByAnio", query = "SELECT t FROM TbValorizacion t WHERE t.anio = :anio"),
    @NamedQuery(name = "TbValorizacion.findByMes", query = "SELECT t FROM TbValorizacion t WHERE t.mes = :mes"),
    @NamedQuery(name = "TbValorizacion.findByIdCatAccionT", query = "SELECT t FROM TbValorizacion t WHERE t.idCatAccionT = :idCatAccionT"),
    @NamedQuery(name = "TbValorizacion.findByImporte", query = "SELECT t FROM TbValorizacion t WHERE t.importe = :importe"),
    @NamedQuery(name = "TbValorizacion.findByMontoPenalidad", query = "SELECT t FROM TbValorizacion t WHERE t.montoPenalidad = :montoPenalidad"),
    @NamedQuery(name = "TbValorizacion.findByIdGrupoAccionT", query = "SELECT t FROM TbValorizacion t WHERE t.idGrupoAccionT = :idGrupoAccionT")})
public class TbValorizacion implements Serializable {
    private static final long serialVersionUID = 1L;
    @Id
    @Basic(optional = false)
    @Column(name = "id_valorizacion")
    private Integer idValorizacion;
    @Column(name = "anio")
    private String anio;
    @Column(name = "mes")
    private String mes;
    @Column(name = "id_cat_accion_t")
    private String idCatAccionT;
    // @Max(value=?)  @Min(value=?)//if you know range of your decimal fields consider using these annotations to enforce field validation
    @Column(name = "importe")
    private Double importe;
    @Column(name = "monto_penalidad")
    private Double montoPenalidad;
    @Column(name = "id_grupo_accion_t")
    private String idGrupoAccionT;
    @JoinColumn(name = "id_accion", referencedColumnName = "id_accion")
    @ManyToOne(optional = false)
    private TbAccion tbAccion;

    public TbValorizacion() {
    }

    public TbValorizacion(Integer idValorizacion) {
        this.idValorizacion = idValorizacion;
    }

    public Integer getIdValorizacion() {
        return idValorizacion;
    }

    public void setIdValorizacion(Integer idValorizacion) {
        this.idValorizacion = idValorizacion;
    }

    public String getAnio() {
        return anio;
    }

    public void setAnio(String anio) {
        this.anio = anio;
    }

    public String getMes() {
        return mes;
    }

    public void setMes(String mes) {
        this.mes = mes;
    }

    public String getIdCatAccionT() {
        return idCatAccionT;
    }

    public void setIdCatAccionT(String idCatAccionT) {
        this.idCatAccionT = idCatAccionT;
    }

    public Double getImporte() {
        return importe;
    }

    public void setImporte(Double importe) {
        this.importe = importe;
    }

    public Double getMontoPenalidad() {
        return montoPenalidad;
    }

    public void setMontoPenalidad(Double montoPenalidad) {
        this.montoPenalidad = montoPenalidad;
    }

    public String getIdGrupoAccionT() {
        return idGrupoAccionT;
    }

    public void setIdGrupoAccionT(String idGrupoAccionT) {
        this.idGrupoAccionT = idGrupoAccionT;
    }

    public TbAccion getTbAccion() {
        return tbAccion;
    }

    public void setTbAccion(TbAccion tbAccion) {
        this.tbAccion = tbAccion;
    }

    @Override
    public int hashCode() {
        int hash = 0;
        hash += (idValorizacion != null ? idValorizacion.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof TbValorizacion)) {
            return false;
        }
        TbValorizacion other = (TbValorizacion) object;
        if ((this.idValorizacion == null && other.idValorizacion != null) || (this.idValorizacion != null && !this.idValorizacion.equals(other.idValorizacion))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "entidades.TbValorizacion[ idValorizacion=" + idValorizacion + " ]";
    }
    
}
