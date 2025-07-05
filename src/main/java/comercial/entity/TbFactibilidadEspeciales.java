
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
 * @author test
 */
@Entity
@Table(name = "tb_factibilidad_especiales")
@XmlRootElement
@NamedQueries({
    @NamedQuery(name = "TbFactibilidadEspeciales.findAll", query = "SELECT t FROM TbFactibilidadEspeciales t"),
    @NamedQuery(name = "TbFactibilidadEspeciales.findByNumFactibilidad", query = "SELECT t FROM TbFactibilidadEspeciales t WHERE t.numFactibilidad = :numFactibilidad"),
    @NamedQuery(name = "TbFactibilidadEspeciales.findByFlagDomestico", query = "SELECT t FROM TbFactibilidadEspeciales t WHERE t.flagDomestico = :flagDomestico"),
    @NamedQuery(name = "TbFactibilidadEspeciales.findByFlagNoDomestico", query = "SELECT t FROM TbFactibilidadEspeciales t WHERE t.flagNoDomestico = :flagNoDomestico"),
    @NamedQuery(name = "TbFactibilidadEspeciales.findByFlagEdificacionPropiedadHorizontal", query = "SELECT t FROM TbFactibilidadEspeciales t WHERE t.flagEdificacionPropiedadHorizontal = :flagEdificacionPropiedadHorizontal"),
    @NamedQuery(name = "TbFactibilidadEspeciales.findByFlagIndependizacion", query = "SELECT t FROM TbFactibilidadEspeciales t WHERE t.flagIndependizacion = :flagIndependizacion"),
    @NamedQuery(name = "TbFactibilidadEspeciales.findByFlagSubdivisionPropiedad", query = "SELECT t FROM TbFactibilidadEspeciales t WHERE t.flagSubdivisionPropiedad = :flagSubdivisionPropiedad"),
    @NamedQuery(name = "TbFactibilidadEspeciales.findByFlagAcumulacionPredios", query = "SELECT t FROM TbFactibilidadEspeciales t WHERE t.flagAcumulacionPredios = :flagAcumulacionPredios"),
    @NamedQuery(name = "TbFactibilidadEspeciales.findByFlagSolicitaMultipleConexiones", query = "SELECT t FROM TbFactibilidadEspeciales t WHERE t.flagSolicitaMultipleConexiones = :flagSolicitaMultipleConexiones"),
    @NamedQuery(name = "TbFactibilidadEspeciales.findByFlagAmpliacionDiametro", query = "SELECT t FROM TbFactibilidadEspeciales t WHERE t.flagAmpliacionDiametro = :flagAmpliacionDiametro"),
    @NamedQuery(name = "TbFactibilidadEspeciales.findByFlagReubicacionConexion", query = "SELECT t FROM TbFactibilidadEspeciales t WHERE t.flagReubicacionConexion = :flagReubicacionConexion"),
    @NamedQuery(name = "TbFactibilidadEspeciales.findByFlagNuevasHabilitacionesUrbanas", query = "SELECT t FROM TbFactibilidadEspeciales t WHERE t.flagNuevasHabilitacionesUrbanas = :flagNuevasHabilitacionesUrbanas"),
    @NamedQuery(name = "TbFactibilidadEspeciales.findByFlagPiletasPublicas", query = "SELECT t FROM TbFactibilidadEspeciales t WHERE t.flagPiletasPublicas = :flagPiletasPublicas"),
    @NamedQuery(name = "TbFactibilidadEspeciales.findByFlagServicioTemporal", query = "SELECT t FROM TbFactibilidadEspeciales t WHERE t.flagServicioTemporal = :flagServicioTemporal")})

public class TbFactibilidadEspeciales implements Serializable {
    private static final long serialVersionUID = 1L;
    @Id
    @Basic(optional = false)
    @Column(name = "num_factibilidad", nullable = false)
    private Long numFactibilidad;
    @Column(name = "flag_domestico")//Ahora flagConjuntoHabitacional.
    private Boolean flagDomestico;
    @Column(name = "flag_no_domestico")//Ahora flagPotencialUsuarioNoDomestico
    private Boolean flagNoDomestico;
    @Column(name = "flag_edificacion_propiedad_horizontal")//ahora flagEdificioMultifamiliar
    private Boolean flagEdificacionPropiedadHorizontal;
    @Column(name = "flag_independizacion")
    private Boolean flagIndependizacion;
    @Column(name = "flag_subdivision_propiedad")
    private Boolean flagSubdivisionPropiedad;
    @Column(name = "flag_acumulacion_predios")
    private Boolean flagAcumulacionPredios;
    @Column(name = "flag_solicita_multiple_conexiones")//ahora flagConexionesAdicionalesALasExistentes
    private Boolean flagSolicitaMultipleConexiones;
    @Column(name = "flag_ampliacion_diametro")
    private Boolean flagAmpliacionDiametro;
    @Column(name = "flag_reubicacion_conexion")
    private Boolean flagReubicacionConexion;
    @Column(name = "flag_nuevas_habilitaciones_urbanas")//ahora flagHabilitacionUrbana
    private Boolean flagNuevasHabilitacionesUrbanas;
    @Column(name = "flag_piletas_publicas")
    private Boolean flagPiletasPublicas;
    @Column(name = "flag_servicio_temporal")
    private Boolean flagServicioTemporal;
    @JoinColumn(name = "num_factibilidad", referencedColumnName = "num_factibilidad", nullable = false, insertable = false, updatable = false)
    @OneToOne(optional = false)
    private TbFactibilidad tbFactibilidad;

    public TbFactibilidadEspeciales() {
    }

    public TbFactibilidadEspeciales(Long numFactibilidad) {
        this.numFactibilidad = numFactibilidad;
    }

    public Long getNumFactibilidad() {
        return numFactibilidad;
    }

    public void setNumFactibilidad(Long numFactibilidad) {
        this.numFactibilidad = numFactibilidad;
    }

    public Boolean getFlagDomestico() {
        return flagDomestico;
    }

    public void setFlagDomestico(Boolean flagDomestico) {
        this.flagDomestico = flagDomestico;
    }

    public Boolean getFlagNoDomestico() {
        return flagNoDomestico;
    }

    public void setFlagNoDomestico(Boolean flagNoDomestico) {
        this.flagNoDomestico = flagNoDomestico;
    }

    public Boolean getFlagEdificacionPropiedadHorizontal() {
        return flagEdificacionPropiedadHorizontal;
    }

    public void setFlagEdificacionPropiedadHorizontal(Boolean flagEdificacionPropiedadHorizontal) {
        this.flagEdificacionPropiedadHorizontal = flagEdificacionPropiedadHorizontal;
    }

    public Boolean getFlagIndependizacion() {
        return flagIndependizacion;
    }

    public void setFlagIndependizacion(Boolean flagIndependizacion) {
        this.flagIndependizacion = flagIndependizacion;
    }

    public Boolean getFlagSubdivisionPropiedad() {
        return flagSubdivisionPropiedad;
    }

    public void setFlagSubdivisionPropiedad(Boolean flagSubdivisionPropiedad) {
        this.flagSubdivisionPropiedad = flagSubdivisionPropiedad;
    }

    public Boolean getFlagAcumulacionPredios() {
        return flagAcumulacionPredios;
    }

    public void setFlagAcumulacionPredios(Boolean flagAcumulacionPredios) {
        this.flagAcumulacionPredios = flagAcumulacionPredios;
    }

    public Boolean getFlagSolicitaMultipleConexiones() {
        return flagSolicitaMultipleConexiones;
    }

    public void setFlagSolicitaMultipleConexiones(Boolean flagSolicitaMultipleConexiones) {
        this.flagSolicitaMultipleConexiones = flagSolicitaMultipleConexiones;
    }

    public Boolean getFlagAmpliacionDiametro() {
        return flagAmpliacionDiametro;
    }

    public void setFlagAmpliacionDiametro(Boolean flagAmpliacionDiametro) {
        this.flagAmpliacionDiametro = flagAmpliacionDiametro;
    }

    public TbFactibilidad getTbFactibilidad() {
        return tbFactibilidad;
    }

    public void setTbFactibilidad(TbFactibilidad tbFactibilidad) {
        this.tbFactibilidad = tbFactibilidad;
    }

    public Boolean getFlagNuevasHabilitacionesUrbanas() {
        return flagNuevasHabilitacionesUrbanas;
    }

    public void setFlagNuevasHabilitacionesUrbanas(Boolean flagNuevasHabilitacionesUrbanas) {
        this.flagNuevasHabilitacionesUrbanas = flagNuevasHabilitacionesUrbanas;
    }

    public Boolean getFlagReubicacionConexion() {
        return flagReubicacionConexion;
    }

    public void setFlagReubicacionConexion(Boolean flagReubicacionConexion) {
        this.flagReubicacionConexion = flagReubicacionConexion;
    }

    public Boolean getFlagPiletasPublicas() {
        return flagPiletasPublicas;
    }

    public void setFlagPiletasPublicas(Boolean flagPiletasPublicas) {
        this.flagPiletasPublicas = flagPiletasPublicas;
    }

    public Boolean getFlagServicioTemporal() {
        return flagServicioTemporal;
    }

    public void setFlagServicioTemporal(Boolean flagServicioTemporal) {
        this.flagServicioTemporal = flagServicioTemporal;
    }
    
    
    @Override
    public int hashCode() {
        int hash = 0;
        hash += (numFactibilidad != null ? numFactibilidad.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof TbFactibilidadEspeciales)) {
            return false;
        }
        TbFactibilidadEspeciales other = (TbFactibilidadEspeciales) object;
        if ((this.numFactibilidad == null && other.numFactibilidad != null) || (this.numFactibilidad != null && !this.numFactibilidad.equals(other.numFactibilidad))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "etidades.TbFactibilidadEspeciales[ numFactibilidad=" + numFactibilidad + " ]";
    }
    
}
