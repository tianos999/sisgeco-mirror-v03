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
 * @author jacostap
 */
@Entity
@Table(name = "tb_impedimento_actividad")
@XmlRootElement
@NamedQueries({
    @NamedQuery(name = "TbImpedimentoActividad.findAll", query = "SELECT t FROM TbImpedimentoActividad t"),
    @NamedQuery(name = "TbImpedimentoActividad.findByIdCorrImpedimentoActividad", query = "SELECT t FROM TbImpedimentoActividad t WHERE t.idCorrImpedimentoActividad = :idCorrImpedimentoActividad"),
    @NamedQuery(name = "TbImpedimentoActividad.findByCodTipoAccion", query = "SELECT t FROM TbImpedimentoActividad t WHERE t.codTipoAccion = :codTipoAccion")})
public class TbImpedimentoActividad implements Serializable {
    private static final long serialVersionUID = 1L;
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Basic(optional = false)
    @Column(name = "id_corr_impedimento_actividad")
    private Integer idCorrImpedimentoActividad;
    @Basic(optional = false)
    @Column(name = "cod_tipo_accion")
    private int codTipoAccion;
    @JoinColumn(name = "cod_tipo_observacion", referencedColumnName = "cod_tipo_observacion")
    @ManyToOne(optional = false)
    private TbTipoObservacion tbTipoObservacion;

    public TbImpedimentoActividad() {
    }

    public TbImpedimentoActividad(Integer idCorrImpedimentoActividad) {
        this.idCorrImpedimentoActividad = idCorrImpedimentoActividad;
    }

    public TbImpedimentoActividad(Integer idCorrImpedimentoActividad, int codTipoAccion) {
        this.idCorrImpedimentoActividad = idCorrImpedimentoActividad;
        this.codTipoAccion = codTipoAccion;
    }

    public Integer getIdCorrImpedimentoActividad() {
        return idCorrImpedimentoActividad;
    }

    public void setIdCorrImpedimentoActividad(Integer idCorrImpedimentoActividad) {
        this.idCorrImpedimentoActividad = idCorrImpedimentoActividad;
    }

    public int getCodTipoAccion() {
        return codTipoAccion;
    }

    public void setCodTipoAccion(int codTipoAccion) {
        this.codTipoAccion = codTipoAccion;
    }

    public TbTipoObservacion getTbTipoObservacion() {
        return tbTipoObservacion;
    }

    public void setTbTipoObservacion(TbTipoObservacion tbTipoObservacion) {
        this.tbTipoObservacion = tbTipoObservacion;
    }

    @Override
    public int hashCode() {
        int hash = 0;
        hash += (idCorrImpedimentoActividad != null ? idCorrImpedimentoActividad.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof TbImpedimentoActividad)) {
            return false;
        }
        TbImpedimentoActividad other = (TbImpedimentoActividad) object;
        if ((this.idCorrImpedimentoActividad == null && other.idCorrImpedimentoActividad != null) || (this.idCorrImpedimentoActividad != null && !this.idCorrImpedimentoActividad.equals(other.idCorrImpedimentoActividad))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "entidades.TbImpedimentoActividad[ idCorrImpedimentoActividad=" + idCorrImpedimentoActividad + " ]";
    }
    
}
