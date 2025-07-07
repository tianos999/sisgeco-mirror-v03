/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package comercial.entity;

import java.io.Serializable;
import java.util.Collection;
import java.util.Date;
import jakarta.persistence.Basic;
import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.NamedQueries;
import jakarta.persistence.NamedQuery;
import jakarta.persistence.OneToMany;
import jakarta.persistence.SequenceGenerator;
import jakarta.persistence.Table;
import jakarta.persistence.Temporal;
import jakarta.persistence.TemporalType;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import javax.xml.bind.annotation.XmlRootElement;
import javax.xml.bind.annotation.XmlTransient;
import org.codehaus.jackson.annotate.JsonIgnore;

/**
 *
 * @author Luis Gabriel
 */
@Entity
@Table(name = "tb_programa_levantamiento")
@XmlRootElement
@NamedQueries({
    @NamedQuery(name = "TbProgramaLevantamiento.findAll", query = "SELECT t FROM TbProgramaLevantamiento t"),
    @NamedQuery(name = "TbProgramaLevantamiento.findByNumPrograma", query = "SELECT t FROM TbProgramaLevantamiento t WHERE t.numPrograma = :numPrograma"),
    @NamedQuery(name = "TbProgramaLevantamiento.findByFechaGeneracion", query = "SELECT t FROM TbProgramaLevantamiento t WHERE t.fechaGeneracion = :fechaGeneracion"),
    @NamedQuery(name = "TbProgramaLevantamiento.findByIdPeriodoAnio", query = "SELECT t FROM TbProgramaLevantamiento t WHERE t.idPeriodoAnio = :idPeriodoAnio"),
    @NamedQuery(name = "TbProgramaLevantamiento.findByIdPeriodoMes", query = "SELECT t FROM TbProgramaLevantamiento t WHERE t.idPeriodoMes = :idPeriodoMes"),
    @NamedQuery(name = "TbProgramaLevantamiento.findByIdProvincia", query = "SELECT t FROM TbProgramaLevantamiento t WHERE t.idProvincia = :idProvincia"),
    @NamedQuery(name = "TbProgramaLevantamiento.findByIdDistrito", query = "SELECT t FROM TbProgramaLevantamiento t WHERE t.idDistrito = :idDistrito"),
    @NamedQuery(name = "TbProgramaLevantamiento.findByIdCiclo", query = "SELECT t FROM TbProgramaLevantamiento t WHERE t.idCiclo = :idCiclo"),
    @NamedQuery(name = "TbProgramaLevantamiento.findByCantSuministros", query = "SELECT t FROM TbProgramaLevantamiento t WHERE t.cantSuministros = :cantSuministros"),
    @NamedQuery(name = "TbProgramaLevantamiento.findByIdTipoServicioLevantar", query = "SELECT t FROM TbProgramaLevantamiento t WHERE t.idTipoServicioLevantar = :idTipoServicioLevantar"),
    @NamedQuery(name = "TbProgramaLevantamiento.findByIdUsuarioRegistro", query = "SELECT t FROM TbProgramaLevantamiento t WHERE t.idUsuarioRegistro = :idUsuarioRegistro")})
public class TbProgramaLevantamiento implements Serializable {

    private static final long serialVersionUID = 1L;
    @Id
    @Basic(optional = false)
    @Column(name = "num_programa")
    @GeneratedValue(strategy = GenerationType.SEQUENCE,generator="myGeneradorTbProgramaLevantamiento")
    @SequenceGenerator(name="myGeneradorTbProgramaLevantamiento", sequenceName="tb_programa_levantamiento_num_programa_seq",allocationSize=1)
    private Long numPrograma;
    @Basic(optional = false)
    @NotNull
    @Column(name = "fecha_generacion")
    @Temporal(TemporalType.DATE)
    private Date fechaGeneracion;
    @Basic(optional = false)
    @NotNull
    @Column(name = "id_periodo_anio")
    private int idPeriodoAnio;
    @Basic(optional = false)
    @NotNull
    @Column(name = "id_periodo_mes")
    private int idPeriodoMes;
    @Basic(optional = false)
    @NotNull
    @Column(name = "id_provincia")
    private int idProvincia;
    @Basic(optional = false)
    @NotNull
    @Column(name = "id_distrito")
    private int idDistrito;
    @Basic(optional = false)
    @NotNull
    @Column(name = "id_ciclo")
    private int idCiclo;
    @Column(name = "cant_suministros")
    private Integer cantSuministros;
    @Basic(optional = false)
    @NotNull
    @Size(min = 1, max = 5)
    @Column(name = "id_tipo_servicio_levantar")
    private String idTipoServicioLevantar;
    @Size(max = 8)
    @Column(name = "id_usuario_registro")
    private String idUsuarioRegistro;
    @OneToMany(cascade = CascadeType.ALL, mappedBy = "tbProgramaLevantamiento")
    private Collection<TbProgramaLevantamientoDetalle> tbProgramaLevantamientoDetalleCollection;

    public TbProgramaLevantamiento() {
    }

    public TbProgramaLevantamiento(Long numPrograma) {
        this.numPrograma = numPrograma;
    }

    public TbProgramaLevantamiento(Long numPrograma, Date fechaGeneracion, int idPeriodoAnio, int idPeriodoMes, int idProvincia, int idDistrito, int idCiclo, String idTipoServicioLevantar) {
        this.numPrograma = numPrograma;
        this.fechaGeneracion = fechaGeneracion;
        this.idPeriodoAnio = idPeriodoAnio;
        this.idPeriodoMes = idPeriodoMes;
        this.idProvincia = idProvincia;
        this.idDistrito = idDistrito;
        this.idCiclo = idCiclo;
        this.idTipoServicioLevantar = idTipoServicioLevantar;
    }

    public Long getNumPrograma() {
        return numPrograma;
    }

    public void setNumPrograma(Long numPrograma) {
        this.numPrograma = numPrograma;
    }

    public Date getFechaGeneracion() {
        return fechaGeneracion;
    }

    public void setFechaGeneracion(Date fechaGeneracion) {
        this.fechaGeneracion = fechaGeneracion;
    }

    public int getIdPeriodoAnio() {
        return idPeriodoAnio;
    }

    public void setIdPeriodoAnio(int idPeriodoAnio) {
        this.idPeriodoAnio = idPeriodoAnio;
    }

    public int getIdPeriodoMes() {
        return idPeriodoMes;
    }

    public void setIdPeriodoMes(int idPeriodoMes) {
        this.idPeriodoMes = idPeriodoMes;
    }

    public int getIdProvincia() {
        return idProvincia;
    }

    public void setIdProvincia(int idProvincia) {
        this.idProvincia = idProvincia;
    }

    public int getIdDistrito() {
        return idDistrito;
    }

    public void setIdDistrito(int idDistrito) {
        this.idDistrito = idDistrito;
    }

    public int getIdCiclo() {
        return idCiclo;
    }

    public void setIdCiclo(int idCiclo) {
        this.idCiclo = idCiclo;
    }

    public Integer getCantSuministros() {
        return cantSuministros;
    }

    public void setCantSuministros(Integer cantSuministros) {
        this.cantSuministros = cantSuministros;
    }

    public String getIdTipoServicioLevantar() {
        return idTipoServicioLevantar;
    }

    public void setIdTipoServicioLevantar(String idTipoServicioLevantar) {
        this.idTipoServicioLevantar = idTipoServicioLevantar;
    }

    public String getIdUsuarioRegistro() {
        return idUsuarioRegistro;
    }

    public void setIdUsuarioRegistro(String idUsuarioRegistro) {
        this.idUsuarioRegistro = idUsuarioRegistro;
    }

    @XmlTransient
    @JsonIgnore
    public Collection<TbProgramaLevantamientoDetalle> getTbProgramaLevantamientoDetalleCollection() {
        return tbProgramaLevantamientoDetalleCollection;
    }

    public void setTbProgramaLevantamientoDetalleCollection(Collection<TbProgramaLevantamientoDetalle> tbProgramaLevantamientoDetalleCollection) {
        this.tbProgramaLevantamientoDetalleCollection = tbProgramaLevantamientoDetalleCollection;
    }

    @Override
    public int hashCode() {
        int hash = 0;
        hash += (numPrograma != null ? numPrograma.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof TbProgramaLevantamiento)) {
            return false;
        }
        TbProgramaLevantamiento other = (TbProgramaLevantamiento) object;
        if ((this.numPrograma == null && other.numPrograma != null) || (this.numPrograma != null && !this.numPrograma.equals(other.numPrograma))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "comercial.entity.TbProgramaLevantamiento[ numPrograma=" + numPrograma + " ]";
    }
    
}
