/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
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
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.NamedQueries;
import jakarta.persistence.NamedQuery;
import jakarta.persistence.OneToMany;
import jakarta.persistence.SequenceGenerator;
import jakarta.persistence.Table;

/**
 *
 * @author cmop
 */
@Entity
@Table(name = "control_calidad.tb_control_calidad_programa_puntos")
@NamedQueries({
    @NamedQuery(name = "TbControlCalidadProgramaPuntos.findAll", query = "SELECT t FROM TbControlCalidadProgramaPuntos t"),
    @NamedQuery(name = "TbControlCalidadProgramaPuntos.findByNumeroProgramaDetalle", query = "SELECT t FROM TbControlCalidadProgramaPuntos t WHERE t.numeroProgramaDetalle = :numeroProgramaDetalle")})
public class TbControlCalidadProgramaPuntos implements Serializable {

    private static final long serialVersionUID = 1L;
    @Id
    @SequenceGenerator(name = "myGeneradorTbControlCalidadProgramaPuntos", sequenceName = "control_calidad.tb_control_calidad_programa_puntos_numero_programa_detalle_seq", allocationSize = 1)
    @GeneratedValue(generator = "myGeneradorTbControlCalidadProgramaPuntos", strategy = GenerationType.SEQUENCE)
    @Basic(optional = false)
    @Column(name = "numero_programa_detalle")
    private Long numeroProgramaDetalle;
    @JoinColumn(name = "numero_programa", referencedColumnName = "numero_programa")
    @ManyToOne(optional = false)
    private TbControlCalidadPrograma numeroPrograma;
    @JoinColumn(name = "id_codigo_punto", referencedColumnName = "id_codigo_punto")
    @ManyToOne(optional = false)
    private TbControlCalidadPuntos idCodigoPunto;
    @OneToMany(cascade = CascadeType.ALL, mappedBy = "numeroProgramaDetalle")
    private Collection<TbControlCalidadProgramaPuntosPrueba> tbControlCalidadProgramaPuntosPruebaCollection;

    public TbControlCalidadProgramaPuntos() {
    }

    public TbControlCalidadProgramaPuntos(Long numeroProgramaDetalle) {
        this.numeroProgramaDetalle = numeroProgramaDetalle;
    }

    public Long getNumeroProgramaDetalle() {
        return numeroProgramaDetalle;
    }

    public void setNumeroProgramaDetalle(Long numeroProgramaDetalle) {
        this.numeroProgramaDetalle = numeroProgramaDetalle;
    }

    public TbControlCalidadPrograma getNumeroPrograma() {
        return numeroPrograma;
    }

    public void setNumeroPrograma(TbControlCalidadPrograma numeroPrograma) {
        this.numeroPrograma = numeroPrograma;
    }

    public TbControlCalidadPuntos getIdCodigoPunto() {
        return idCodigoPunto;
    }

    public void setIdCodigoPunto(TbControlCalidadPuntos idCodigoPunto) {
        this.idCodigoPunto = idCodigoPunto;
    }

    public Collection<TbControlCalidadProgramaPuntosPrueba> getTbControlCalidadProgramaPuntosPruebaCollection() {
        return tbControlCalidadProgramaPuntosPruebaCollection;
    }

    public void setTbControlCalidadProgramaPuntosPruebaCollection(Collection<TbControlCalidadProgramaPuntosPrueba> tbControlCalidadProgramaPuntosPruebaCollection) {
        this.tbControlCalidadProgramaPuntosPruebaCollection = tbControlCalidadProgramaPuntosPruebaCollection;
    }

    @Override
    public int hashCode() {
        int hash = 0;
        hash += (numeroProgramaDetalle != null ? numeroProgramaDetalle.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof TbControlCalidadProgramaPuntos)) {
            return false;
        }
        TbControlCalidadProgramaPuntos other = (TbControlCalidadProgramaPuntos) object;
        if ((this.numeroProgramaDetalle == null && other.numeroProgramaDetalle != null) || (this.numeroProgramaDetalle != null && !this.numeroProgramaDetalle.equals(other.numeroProgramaDetalle))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "entidadessisgeco.TbControlCalidadProgramaPuntos[ numeroProgramaDetalle=" + numeroProgramaDetalle + " ]";
    }

}
