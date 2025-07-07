/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package comercial.entity;

import java.io.Serializable;
import java.util.Date;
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
import jakarta.persistence.SequenceGenerator;
import jakarta.persistence.Table;
import jakarta.persistence.Temporal;
import jakarta.persistence.TemporalType;
import javax.xml.bind.annotation.XmlRootElement;

/**
 *
 * @author cesar
 */
@Entity
@Table(name = "tb_dias_negociacion")
@XmlRootElement
@NamedQueries({
    @NamedQuery(name = "TbDiasNegociacion.findAll", query = "SELECT t FROM TbDiasNegociacion t"),
    @NamedQuery(name = "TbDiasNegociacion.findByIdCorrDiaNegociaciones", query = "SELECT t FROM TbDiasNegociacion t WHERE t.idCorrDiaNegociaciones = :idCorrDiaNegociaciones"),
    @NamedQuery(name = "TbDiasNegociacion.findByDia", query = "SELECT t FROM TbDiasNegociacion t WHERE t.dia = :dia"),
    @NamedQuery(name = "TbDiasNegociacion.findByFlagHabilitado", query = "SELECT t FROM TbDiasNegociacion t WHERE t.flagHabilitado = :flagHabilitado"),
    @NamedQuery(name = "TbDiasNegociacion.findByNumeroNegociadores", query = "SELECT t FROM TbDiasNegociacion t WHERE t.numeroNegociadores = :numeroNegociadores"),
    @NamedQuery(name = "TbDiasNegociacion.findByNumeroInspectores", query = "SELECT t FROM TbDiasNegociacion t WHERE t.numeroInspectores = :numeroInspectores"),
    @NamedQuery(name = "TbDiasNegociacion.findByNumeroNegociacionesXHora", query = "SELECT t FROM TbDiasNegociacion t WHERE t.numeroNegociacionesXHora = :numeroNegociacionesXHora"),
    @NamedQuery(name = "TbDiasNegociacion.findByNumeroInspeccionXHora", query = "SELECT t FROM TbDiasNegociacion t WHERE t.numeroInspeccionXHora = :numeroInspeccionXHora"),
    @NamedQuery(name = "TbDiasNegociacion.findByFlagExisteCupoNegociacion", query = "SELECT t FROM TbDiasNegociacion t WHERE t.flagExisteCupoNegociacion = :flagExisteCupoNegociacion"),
    @NamedQuery(name = "TbDiasNegociacion.findByFlagExisteCupoInspeccion", query = "SELECT t FROM TbDiasNegociacion t WHERE t.flagExisteCupoInspeccion = :flagExisteCupoInspeccion"),
    @NamedQuery(name = "TbDiasNegociacion.findByUltimaHoraNegociacionUtilizada", query = "SELECT t FROM TbDiasNegociacion t WHERE t.ultimaHoraNegociacionUtilizada = :ultimaHoraNegociacionUtilizada"),
    @NamedQuery(name = "TbDiasNegociacion.findByUltimaHoraNegociacionCantidad", query = "SELECT t FROM TbDiasNegociacion t WHERE t.ultimaHoraNegociacionCantidad = :ultimaHoraNegociacionCantidad"),
    @NamedQuery(name = "TbDiasNegociacion.findByUltimaHoraInspeccionUtilizada", query = "SELECT t FROM TbDiasNegociacion t WHERE t.ultimaHoraInspeccionUtilizada = :ultimaHoraInspeccionUtilizada"),
    @NamedQuery(name = "TbDiasNegociacion.findByUltimaHoraInspeccionCantidad", query = "SELECT t FROM TbDiasNegociacion t WHERE t.ultimaHoraInspeccionCantidad = :ultimaHoraInspeccionCantidad"),
    @NamedQuery(name = "TbDiasNegociacion.findByIdCorrLocalidad", query = "SELECT t FROM TbDiasNegociacion t WHERE t.tbLocalidad.idCorrLocalidad = :idCorrLocalidad and t.flagHabilitado=true order by t.dia"),
    @NamedQuery(name = "TbDiasNegociacion.findByIdCorrLocalidadAndProximosFechaActual", query = "SELECT t FROM TbDiasNegociacion t WHERE t.tbLocalidad.idCorrLocalidad = :idCorrLocalidad and t.flagHabilitado=true and t.dia > :fechaActual order by t.dia")})
public class TbDiasNegociacion implements Serializable {

    private static final long serialVersionUID = 1L;
    @Id
    @Basic(optional = false)
    @Column(name = "id_corr_dia_negociaciones")
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "myGeneradorTbDiasNegociacion")
    @SequenceGenerator(name = "myGeneradorTbDiasNegociacion", sequenceName = "tb_dias_negociacion_id_corr_dia_negociaciones_seq", allocationSize = 1)
    private Long idCorrDiaNegociaciones;
    @Basic(optional = false)
    @Column(name = "dia")
    @Temporal(TemporalType.DATE)
    private Date dia;
    @Basic(optional = false)
    @Column(name = "flag_habilitado")
    private boolean flagHabilitado;
    @Basic(optional = false)
    @Column(name = "numero_negociadores")
    private int numeroNegociadores;
    @Basic(optional = false)
    @Column(name = "numero_inspectores")
    private int numeroInspectores;
    @Column(name = "numero_negociaciones_x_hora")
    private int numeroNegociacionesXHora;
    @Column(name = "numero_inspeccion_x_hora")
    private int numeroInspeccionXHora;
    @Basic(optional = false)
    @Column(name = "flag_existe_cupo_negociacion")
    private boolean flagExisteCupoNegociacion;
    @Basic(optional = false)
    @Column(name = "flag_existe_cupo_inspeccion")
    private boolean flagExisteCupoInspeccion;
    @Column(name = "ultima_hora_negociacion_utilizada")
    @Temporal(TemporalType.TIME)
    private Date ultimaHoraNegociacionUtilizada;
    @Column(name = "ultima_hora_negociacion_cantidad")
    private Integer ultimaHoraNegociacionCantidad;
    @Column(name = "ultima_hora_inspeccion_utilizada")
    @Temporal(TemporalType.TIME)
    private Date ultimaHoraInspeccionUtilizada;
    @Column(name = "ultima_hora_inspeccion_cantidad")
    private Integer ultimaHoraInspeccionCantidad;
    @JoinColumn(name = "id_corr_localidad", referencedColumnName = "id_corr_localidad")
    @ManyToOne(optional = false)
    private TbLocalidad tbLocalidad;

    public TbDiasNegociacion() {
    }

    public TbDiasNegociacion(Long idCorrDiaNegociaciones) {
        this.idCorrDiaNegociaciones = idCorrDiaNegociaciones;
    }

    public TbDiasNegociacion(Long idCorrDiaNegociaciones, Date dia, boolean flagHabilitado, int numeroNegociadores, int numeroInspectores, boolean flagExisteCupoNegociacion, boolean flagExisteCupoInspeccion) {
        this.idCorrDiaNegociaciones = idCorrDiaNegociaciones;
        this.dia = dia;
        this.flagHabilitado = flagHabilitado;
        this.numeroNegociadores = numeroNegociadores;
        this.numeroInspectores = numeroInspectores;
        this.flagExisteCupoNegociacion = flagExisteCupoNegociacion;
        this.flagExisteCupoInspeccion = flagExisteCupoInspeccion;
    }

    public Long getIdCorrDiaNegociaciones() {
        return idCorrDiaNegociaciones;
    }

    public void setIdCorrDiaNegociaciones(Long idCorrDiaNegociaciones) {
        this.idCorrDiaNegociaciones = idCorrDiaNegociaciones;
    }

    public int getNumeroInspeccionXHora() {
        return numeroInspeccionXHora;
    }

    public boolean isFlagExisteCupoNegociacion() {
        return flagExisteCupoNegociacion;
    }

    public boolean isFlagHabilitado() {
        return flagHabilitado;
    }
    
    public void setFlagExisteCupoInspeccion(boolean flagExisteCupoInspeccion) {
        this.flagExisteCupoInspeccion = flagExisteCupoInspeccion;
    }

    public int getNumeroNegociacionesXHora() {
        return numeroNegociacionesXHora;
    }

    public boolean isFlagExisteCupoInspeccion() {
        return flagExisteCupoInspeccion;
    }

    
    public void setFlagExisteCupoNegociacion(boolean flagExisteCupoNegociacion) {
        this.flagExisteCupoNegociacion = flagExisteCupoNegociacion;
    }

    public Integer getUltimaHoraInspeccionCantidad() {
        return ultimaHoraInspeccionCantidad;
    }

    

    public void setNumeroInspeccionXHora(int numeroInspeccionXHora) {
        this.numeroInspeccionXHora = numeroInspeccionXHora;
    }

    public Date getUltimaHoraInspeccionUtilizada() {
        return ultimaHoraInspeccionUtilizada;
    }

    public void setNumeroNegociacionesXHora(int numeroNegociacionesXHora) {
        this.numeroNegociacionesXHora = numeroNegociacionesXHora;
    }

    public Integer getUltimaHoraNegociacionCantidad() {
        return ultimaHoraNegociacionCantidad;
    }

    public void setUltimaHoraInspeccionCantidad(Integer ultimaHoraInspeccionCantidad) {
        this.ultimaHoraInspeccionCantidad = ultimaHoraInspeccionCantidad;
    }

    public Date getUltimaHoraNegociacionUtilizada() {
        return ultimaHoraNegociacionUtilizada;
    }

    public void setUltimaHoraInspeccionUtilizada(Date ultimaHoraInspeccionUtilizada) {
        this.ultimaHoraInspeccionUtilizada = ultimaHoraInspeccionUtilizada;
    }

    public void setUltimaHoraNegociacionCantidad(Integer ultimaHoraNegociacionCantidad) {
        this.ultimaHoraNegociacionCantidad = ultimaHoraNegociacionCantidad;
    }    

    public void setUltimaHoraNegociacionUtilizada(Date ultimaHoraNegociacionUtilizada) {
        this.ultimaHoraNegociacionUtilizada = ultimaHoraNegociacionUtilizada;
    } 
    public Date getDia() {
        return dia;
    }

    public void setDia(Date dia) {
        this.dia = dia;
    }

    public boolean getFlagHabilitado() {
        return flagHabilitado;
    }

    public void setFlagHabilitado(boolean flagHabilitado) {
        this.flagHabilitado = flagHabilitado;
    }

    public int getNumeroNegociadores() {
        return numeroNegociadores;
    }

    public void setNumeroNegociadores(int numeroNegociadores) {
        this.numeroNegociadores = numeroNegociadores;
    }

    public int getNumeroInspectores() {
        return numeroInspectores;
    }

    public void setNumeroInspectores(int numeroInspectores) {
        this.numeroInspectores = numeroInspectores;
    }

    public TbLocalidad getTbLocalidad() {
        return tbLocalidad;
    }

    public void setTbLocalidad(TbLocalidad tbLocalidad) {
        this.tbLocalidad = tbLocalidad;
    }

    @Override
    public int hashCode() {
        int hash = 0;
        hash += (idCorrDiaNegociaciones != null ? idCorrDiaNegociaciones.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof TbDiasNegociacion)) {
            return false;
        }
        TbDiasNegociacion other = (TbDiasNegociacion) object;
        if ((this.idCorrDiaNegociaciones == null && other.idCorrDiaNegociaciones != null) || (this.idCorrDiaNegociaciones != null && !this.idCorrDiaNegociaciones.equals(other.idCorrDiaNegociaciones))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "TbDiasNegociacion{" + "idCorrDiaNegociaciones=" + idCorrDiaNegociaciones + ", dia=" + dia + ", flagHabilitado=" + flagHabilitado + ", numeroNegociadores=" + numeroNegociadores + ", numeroInspectores=" + numeroInspectores + ", numeroNegociacionesXHora=" + numeroNegociacionesXHora + ", numeroInspeccionXHora=" + numeroInspeccionXHora + ", flagExisteCupoNegociacion=" + flagExisteCupoNegociacion + ", flagExisteCupoInspeccion=" + flagExisteCupoInspeccion + ", ultimaHoraNegociacionUtilizada=" + ultimaHoraNegociacionUtilizada + ", ultimaHoraNegociacionCantidad=" + ultimaHoraNegociacionCantidad + ", ultimaHoraInspeccionUtilizada=" + ultimaHoraInspeccionUtilizada + ", ultimaHoraInspeccionCantidad=" + ultimaHoraInspeccionCantidad + ", tbLocalidad=" + tbLocalidad + '}';
    }
    
}
