/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package comercial.entity;

import java.io.Serializable;
import java.math.BigDecimal;
import java.util.Collection;
import java.util.Date;
import jakarta.persistence.Basic;
import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.JoinColumns;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.NamedQueries;
import jakarta.persistence.NamedQuery;
import jakarta.persistence.OneToMany;
import jakarta.persistence.SequenceGenerator;
import jakarta.persistence.Table;
import jakarta.persistence.Temporal;
import jakarta.persistence.TemporalType;
import jakarta.persistence.Transient;
import javax.xml.bind.annotation.XmlRootElement;
import javax.xml.bind.annotation.XmlTransient;

/**
 *
 * @author jacosta
 */
@Entity
@Table(name = "tb_zona")
@XmlRootElement
@NamedQueries({
    @NamedQuery(name = "TbZona.findAll", query = "SELECT t FROM TbZona t"),
    @NamedQuery(name = "TbZona.findByNumZona", query = "SELECT t FROM TbZona t WHERE t.numZona = :numZona"),
    @NamedQuery(name = "TbZona.findByIdZona", query = "SELECT t FROM TbZona t WHERE t.idZona = :idZona"),
    @NamedQuery(name = "TbZona.findByIdTipoZonaT", query = "SELECT t FROM TbZona t WHERE t.idTipoZonaT = :idTipoZonaT"),
    @NamedQuery(name = "TbZona.findByDescripcionZona", query = "SELECT t FROM TbZona t WHERE t.descripcionZona = :descripcionZona"),
    @NamedQuery(name = "TbZona.findByHorarioAtencion", query = "SELECT t FROM TbZona t WHERE t.horarioAtencion = :horarioAtencion")})
public class TbZona implements Serializable {
    private static final long serialVersionUID = 1L;
    @Id
    @Basic(optional = false)
    @Column(name = "num_zona")
    @GeneratedValue(strategy = GenerationType.SEQUENCE,generator="myGeneradorTbZona")
    @SequenceGenerator(name="myGeneradorTbZona", sequenceName="se_zona",allocationSize=1)
    private Integer numZona;
    @Basic(optional = false)
    @Column(name = "id_zona")
    private int idZona;
    @Basic(optional = false)
    @Column(name = "id_tipo_zona_t")
    private String idTipoZonaT;
    @Basic(optional = false)
    @Column(name = "descripcion_zona")
    private String descripcionZona;
    @Basic(optional = false)
    @Column(name = "horario_atencion")
    private String horarioAtencion;
    @Column(name = "gid_sector_comercial")
    private Long gidSectorComercial;
    @Column(name = "num_sector_agua")
    private Integer numSectorAgua;
    @Column(name = "id_usuario_registro")
    private String idUsuarioRegistro;
    @Column(name = "fecha_registro")
    @Temporal(TemporalType.TIMESTAMP)
    private Date fechaRegistro;
    @Column(name = "id_usuario_actualiza")
    private String idUsuarioActualiza;
    @Column(name = "fecha_actualiza")
    @Temporal(TemporalType.TIMESTAMP)
    private Date fechaActualiza;
    @Column(name = "id_corr_centro_poblado")
    private Long idCorrCentroPoblado;
    @Column(name = "horas_abastecimiento_x_dia")
    private BigDecimal horasAbastecimientoXDia;
    @Column(name = "dias_abastecimiento_x_semana")
    private BigDecimal diasAbastecimientoXSemana;
    @Column(name = "presion_promedio_mca")
    private BigDecimal presionPromedioMca;
    @Column(name = "horario_atencion_2")
    private String horarioAtencion2;
    
    @OneToMany(cascade = CascadeType.ALL, mappedBy = "tbZona",fetch= FetchType.LAZY)
    private Collection<TbPredioDireccion> tbPredioDireccionCollection;
    @JoinColumns({
        @JoinColumn(name = "id_provincia", referencedColumnName = "id_provincia"),
        @JoinColumn(name = "id_distrito", referencedColumnName = "id_distrito")})
    @ManyToOne(optional = false)
    private TbDistrito tbDistrito;
    @Transient
    private String abreviaturaTipoZona;
    
    public TbZona() {
    }

    public TbZona(Integer numZona) {
        this.numZona = numZona;
    }

    public TbZona(Integer numZona, int idZona, String idTipoZonaT, String descripcionZona) {
        this.numZona = numZona;
        this.idZona = idZona;
        this.idTipoZonaT = idTipoZonaT;
        this.descripcionZona = descripcionZona;
    }

    public Integer getNumZona() {
        return numZona;
    }

    public void setNumZona(Integer numZona) {
        this.numZona = numZona;
    }

    public int getIdZona() {
        return idZona;
    }

    public void setIdZona(int idZona) {
        this.idZona = idZona;
    }

    public String getIdTipoZonaT() {
        return idTipoZonaT;
    }

    public void setIdTipoZonaT(String idTipoZonaT) {
        this.idTipoZonaT = idTipoZonaT;
    }

    public String getDescripcionZona() {
        return descripcionZona;
    }

    public void setDescripcionZona(String descripcionZona) {
        this.descripcionZona = descripcionZona;
    }
    
    public String getHorarioAtencion() {
        return horarioAtencion;
    }

    public void setHorarioAtencion(String horarioAtencion) {
        this.horarioAtencion = horarioAtencion;
    }

    public Long getGidSectorComercial() {
        return gidSectorComercial;
    }

    public void setGidSectorComercial(Long gidSectorComercial) {
        this.gidSectorComercial = gidSectorComercial;
    }

    public Integer getNumSectorAgua() {
        return numSectorAgua;
    }

    public void setNumSectorAgua(Integer numSectorAgua) {
        this.numSectorAgua = numSectorAgua;
    }

    public String getIdUsuarioRegistro() {
        return idUsuarioRegistro;
    }

    public void setIdUsuarioRegistro(String idUsuarioRegistro) {
        this.idUsuarioRegistro = idUsuarioRegistro;
    }

    public Date getFechaRegistro() {
        return fechaRegistro;
    }

    public void setFechaRegistro(Date fechaRegistro) {
        this.fechaRegistro = fechaRegistro;
    }

    public String getIdUsuarioActualiza() {
        return idUsuarioActualiza;
    }

    public void setIdUsuarioActualiza(String idUsuarioActualiza) {
        this.idUsuarioActualiza = idUsuarioActualiza;
    }

    public Date getFechaActualiza() {
        return fechaActualiza;
    }

    public void setFechaActualiza(Date fechaActualiza) {
        this.fechaActualiza = fechaActualiza;
    }
    public Long getIdCorrCentroPoblado() {
        return idCorrCentroPoblado;
    }

    public void setIdCorrCentroPoblado(Long idCorrCentroPoblado) {
        this.idCorrCentroPoblado = idCorrCentroPoblado;
    }

    public BigDecimal getHorasAbastecimientoXDia() {
        return horasAbastecimientoXDia;
    }

    public void setHorasAbastecimientoXDia(BigDecimal horasAbastecimientoXDia) {
        this.horasAbastecimientoXDia = horasAbastecimientoXDia;
    }

    public BigDecimal getDiasAbastecimientoXSemana() {
        return diasAbastecimientoXSemana;
    }

    public void setDiasAbastecimientoXSemana(BigDecimal diasAbastecimientoXSemana) {
        this.diasAbastecimientoXSemana = diasAbastecimientoXSemana;
    }
    
    @XmlTransient
    public Collection<TbPredioDireccion> getTbPredioDireccionCollection() {
        return tbPredioDireccionCollection;
    }

    public void setTbPredioDireccionCollection(Collection<TbPredioDireccion> tbPredioDireccionCollection) {
        this.tbPredioDireccionCollection = tbPredioDireccionCollection;
    }

    public TbDistrito getTbDistrito() {
        return tbDistrito;
    }

    public void setTbDistrito(TbDistrito tbDistrito) {
        this.tbDistrito = tbDistrito;
    }

    public String getAbreviaturaTipoZona() {
        return abreviaturaTipoZona;
    }

    public void setAbreviaturaTipoZona(String abreviaturaTipoZona) {
        this.abreviaturaTipoZona = abreviaturaTipoZona;
    }

    public BigDecimal getPresionPromedioMca() {
        return presionPromedioMca;
    }

    public void setPresionPromedioMca(BigDecimal presionPromedioMca) {
        this.presionPromedioMca = presionPromedioMca;
    }

    public String getHorarioAtencion2() {
        return horarioAtencion2;
    }

    public void setHorarioAtencion2(String horarioAtencion2) {
        this.horarioAtencion2 = horarioAtencion2;
    }
    
    @Override
    public int hashCode() {
        int hash = 0;
        hash += (numZona != null ? numZona.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof TbZona)) {
            return false;
        }
        TbZona other = (TbZona) object;
        if ((this.numZona == null && other.numZona != null) || (this.numZona != null && !this.numZona.equals(other.numZona))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "comercial.entity.TbZona[ numZona=" + numZona + " ]";
    }
    
}
