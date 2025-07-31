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
 * @author test
 */
@Entity
@Table(name = "tb_localidad_parametros")
@XmlRootElement
@NamedQueries({
    @NamedQuery(name = "TbLocalidadParametros.findAll", query = "SELECT t FROM TbLocalidadParametros t"),
    @NamedQuery(name = "TbLocalidadParametros.findByIdCorrLocalidadParametro", query = "SELECT t FROM TbLocalidadParametros t WHERE t.idCorrLocalidadParametro = :idCorrLocalidadParametro"),
    @NamedQuery(name = "TbLocalidadParametros.findByHorarioNegociacion01Inicio", query = "SELECT t FROM TbLocalidadParametros t WHERE t.horarioNegociacion01Inicio = :horarioNegociacion01Inicio"),
    @NamedQuery(name = "TbLocalidadParametros.findByHorarioNegociacion01Fin", query = "SELECT t FROM TbLocalidadParametros t WHERE t.horarioNegociacion01Fin = :horarioNegociacion01Fin"),
    @NamedQuery(name = "TbLocalidadParametros.findByHorarioNegociacion02Inicio", query = "SELECT t FROM TbLocalidadParametros t WHERE t.horarioNegociacion02Inicio = :horarioNegociacion02Inicio"),
    @NamedQuery(name = "TbLocalidadParametros.findByHorarioNegociacion02Fin", query = "SELECT t FROM TbLocalidadParametros t WHERE t.horarioNegociacion02Fin = :horarioNegociacion02Fin"),
    @NamedQuery(name = "TbLocalidadParametros.findByHorarioInspeccion01Inicio", query = "SELECT t FROM TbLocalidadParametros t WHERE t.horarioInspeccion01Inicio = :horarioInspeccion01Inicio"),
    @NamedQuery(name = "TbLocalidadParametros.findByHorarioInspeccion01Fin", query = "SELECT t FROM TbLocalidadParametros t WHERE t.horarioInspeccion01Fin = :horarioInspeccion01Fin"),
    @NamedQuery(name = "TbLocalidadParametros.findByHorarioInspeccion02Inicio", query = "SELECT t FROM TbLocalidadParametros t WHERE t.horarioInspeccion02Inicio = :horarioInspeccion02Inicio"),
    @NamedQuery(name = "TbLocalidadParametros.findByHorarioInspeccion02Fin", query = "SELECT t FROM TbLocalidadParametros t WHERE t.horarioInspeccion02Fin = :horarioInspeccion02Fin"),
    @NamedQuery(name = "TbLocalidadParametros.findByIntervaloNegociaciones", query = "SELECT t FROM TbLocalidadParametros t WHERE t.intervaloNegociaciones = :intervaloNegociaciones"),
    @NamedQuery(name = "TbLocalidadParametros.findByIntervaloInspecciones", query = "SELECT t FROM TbLocalidadParametros t WHERE t.intervaloInspecciones = :intervaloInspecciones"),
    @NamedQuery(name = "TbLocalidadParametros.findByIdCorrLocalidad", query = "SELECT t FROM TbLocalidadParametros t WHERE t.tbLocalidad.idCorrLocalidad = :idCorrLocalidad")})
public class TbLocalidadParametros implements Serializable {
    private static final long serialVersionUID = 1L;
    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator="myGeneratorTbLocalidadParametros")
    @SequenceGenerator(name="myGeneratorTbLocalidadParametros",sequenceName="tb_localidad_parametros_id_corr_localidad_parametro_seq", allocationSize = 1)
    @Basic(optional = false)
    @Column(name = "id_corr_localidad_parametro" )
    private Long idCorrLocalidadParametro;
    @Basic(optional = false)
    @Column(name = "horario_negociacion_01_inicio" )
    @Temporal(TemporalType.TIME)
    private Date horarioNegociacion01Inicio;
    @Basic(optional = false)
    @Column(name = "horario_negociacion_01_fin" )
    @Temporal(TemporalType.TIME)
    private Date horarioNegociacion01Fin;
    @Basic(optional = false)
    @Column(name = "horario_negociacion_02_inicio" )
    @Temporal(TemporalType.TIME)
    private Date horarioNegociacion02Inicio;
    @Basic(optional = false)
    @Column(name = "horario_negociacion_02_fin" )
    @Temporal(TemporalType.TIME)
    private Date horarioNegociacion02Fin;
    @Basic(optional = false)
    @Column(name = "horario_inspeccion_01_inicio" )
    @Temporal(TemporalType.TIME)
    private Date horarioInspeccion01Inicio;
    @Basic(optional = false)
    @Column(name = "horario_inspeccion_01_fin" )
    @Temporal(TemporalType.TIME)
    private Date horarioInspeccion01Fin;
    @Basic(optional = false)
    @Column(name = "horario_inspeccion_02_inicio" )
    @Temporal(TemporalType.TIME)
    private Date horarioInspeccion02Inicio;
    @Basic(optional = false)
    @Column(name = "horario_inspeccion_02_fin" )
    @Temporal(TemporalType.TIME)
    private Date horarioInspeccion02Fin;
    @Basic(optional = false)
    @Column(name = "intervalo_negociaciones" )
    private int intervaloNegociaciones;
    @Basic(optional = false)
    @Column(name = "intervalo_inspecciones" )
    private int intervaloInspecciones;
    @JoinColumn(name = "id_corr_localidad", referencedColumnName = "id_corr_localidad" )
    @ManyToOne(optional = false)
    private TbLocalidad tbLocalidad;

    public TbLocalidadParametros() {
    }

    public TbLocalidadParametros(Long idCorrLocalidadParametro) {
        this.idCorrLocalidadParametro = idCorrLocalidadParametro;
    }

    public TbLocalidadParametros(Long idCorrLocalidadParametro, Date horarioNegociacion01Inicio, Date horarioNegociacion01Fin, Date horarioNegociacion02Inicio, Date horarioNegociacion02Fin, Date horarioInspeccion01Inicio, Date horarioInspeccion01Fin, Date horarioInspeccion02Inicio, Date horarioInspeccion02Fin, int intervaloNegociaciones, int intervaloInspecciones) {
        this.idCorrLocalidadParametro = idCorrLocalidadParametro;
        this.horarioNegociacion01Inicio = horarioNegociacion01Inicio;
        this.horarioNegociacion01Fin = horarioNegociacion01Fin;
        this.horarioNegociacion02Inicio = horarioNegociacion02Inicio;
        this.horarioNegociacion02Fin = horarioNegociacion02Fin;
        this.horarioInspeccion01Inicio = horarioInspeccion01Inicio;
        this.horarioInspeccion01Fin = horarioInspeccion01Fin;
        this.horarioInspeccion02Inicio = horarioInspeccion02Inicio;
        this.horarioInspeccion02Fin = horarioInspeccion02Fin;
        this.intervaloNegociaciones = intervaloNegociaciones;
        this.intervaloInspecciones = intervaloInspecciones;
    }

    public Long getIdCorrLocalidadParametro() {
        return idCorrLocalidadParametro;
    }

    public void setIdCorrLocalidadParametro(Long idCorrLocalidadParametro) {
        this.idCorrLocalidadParametro = idCorrLocalidadParametro;
    }

    public Date getHorarioNegociacion01Inicio() {
        return horarioNegociacion01Inicio;
    }

    public void setHorarioNegociacion01Inicio(Date horarioNegociacion01Inicio) {
        this.horarioNegociacion01Inicio = horarioNegociacion01Inicio;
    }

    public Date getHorarioNegociacion01Fin() {
        return horarioNegociacion01Fin;
    }

    public void setHorarioNegociacion01Fin(Date horarioNegociacion01Fin) {
        this.horarioNegociacion01Fin = horarioNegociacion01Fin;
    }

    public Date getHorarioNegociacion02Inicio() {
        return horarioNegociacion02Inicio;
    }

    public void setHorarioNegociacion02Inicio(Date horarioNegociacion02Inicio) {
        this.horarioNegociacion02Inicio = horarioNegociacion02Inicio;
    }

    public Date getHorarioNegociacion02Fin() {
        return horarioNegociacion02Fin;
    }

    public void setHorarioNegociacion02Fin(Date horarioNegociacion02Fin) {
        this.horarioNegociacion02Fin = horarioNegociacion02Fin;
    }

    public Date getHorarioInspeccion01Inicio() {
        return horarioInspeccion01Inicio;
    }

    public void setHorarioInspeccion01Inicio(Date horarioInspeccion01Inicio) {
        this.horarioInspeccion01Inicio = horarioInspeccion01Inicio;
    }

    public Date getHorarioInspeccion01Fin() {
        return horarioInspeccion01Fin;
    }

    public void setHorarioInspeccion01Fin(Date horarioInspeccion01Fin) {
        this.horarioInspeccion01Fin = horarioInspeccion01Fin;
    }

    public Date getHorarioInspeccion02Inicio() {
        return horarioInspeccion02Inicio;
    }

    public void setHorarioInspeccion02Inicio(Date horarioInspeccion02Inicio) {
        this.horarioInspeccion02Inicio = horarioInspeccion02Inicio;
    }

    public Date getHorarioInspeccion02Fin() {
        return horarioInspeccion02Fin;
    }

    public void setHorarioInspeccion02Fin(Date horarioInspeccion02Fin) {
        this.horarioInspeccion02Fin = horarioInspeccion02Fin;
    }

    public int getIntervaloNegociaciones() {
        return intervaloNegociaciones;
    }

    public void setIntervaloNegociaciones(int intervaloNegociaciones) {
        this.intervaloNegociaciones = intervaloNegociaciones;
    }

    public int getIntervaloInspecciones() {
        return intervaloInspecciones;
    }

    public void setIntervaloInspecciones(int intervaloInspecciones) {
        this.intervaloInspecciones = intervaloInspecciones;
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
        hash += (idCorrLocalidadParametro != null ? idCorrLocalidadParametro.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof TbLocalidadParametros)) {
            return false;
        }
        TbLocalidadParametros other = (TbLocalidadParametros) object;
        if ((this.idCorrLocalidadParametro == null && other.idCorrLocalidadParametro != null) || (this.idCorrLocalidadParametro != null && !this.idCorrLocalidadParametro.equals(other.idCorrLocalidadParametro))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "entidades.TbLocalidadParametros[ idCorrLocalidadParametro=" + idCorrLocalidadParametro + " ]";
    }
    
}
