/*
 * To change this template, choose Tools | Templates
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
import jakarta.persistence.FetchType;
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
import jakarta.persistence.Temporal;
import jakarta.persistence.TemporalType;
import javax.xml.bind.annotation.XmlRootElement;
import javax.xml.bind.annotation.XmlTransient;

/**
 *
 * @author jacosta
 */
@Entity
@Table(name = "tb_programa_corte")
@XmlRootElement
@NamedQueries({
    @NamedQuery(name = "TbProgramaCorte.findAll", query = "SELECT t FROM TbProgramaCorte t"),
    @NamedQuery(name = "TbProgramaCorte.findByNumPrograma", query = "SELECT t FROM TbProgramaCorte t WHERE t.numPrograma = :numPrograma"),
    @NamedQuery(name = "TbProgramaCorte.findByFechaGeneracion", query = "SELECT t FROM TbProgramaCorte t WHERE t.fechaGeneracion = :fechaGeneracion"),
    @NamedQuery(name = "TbProgramaCorte.findByIdPeriodoAnio", query = "SELECT t FROM TbProgramaCorte t WHERE t.idPeriodoAnio = :idPeriodoAnio"),
    @NamedQuery(name = "TbProgramaCorte.findByIdPeriodoMes", query = "SELECT t FROM TbProgramaCorte t WHERE t.idPeriodoMes = :idPeriodoMes"),
    @NamedQuery(name = "TbProgramaCorte.findByIdProvincia", query = "SELECT t FROM TbProgramaCorte t WHERE t.idProvincia = :idProvincia"),
    @NamedQuery(name = "TbProgramaCorte.findByIdDistrito", query = "SELECT t FROM TbProgramaCorte t WHERE t.idDistrito = :idDistrito"),
    @NamedQuery(name = "TbProgramaCorte.findByIdCiclo", query = "SELECT t FROM TbProgramaCorte t WHERE t.idCiclo = :idCiclo"),
    @NamedQuery(name = "TbProgramaCorte.findByCantSuministros", query = "SELECT t FROM TbProgramaCorte t WHERE t.cantSuministros = :cantSuministros"),
    @NamedQuery(name = "TbProgramaCorte.findByCorteDrastico", query = "SELECT t FROM TbProgramaCorte t WHERE t.corteDrastico = :corteDrastico"),
    @NamedQuery(name = "TbProgramaCorte.findByIdTipoServicioCortar", query = "SELECT t FROM TbProgramaCorte t WHERE t.idTipoServicioCortar = :idTipoServicioCortar")})
public class TbProgramaCorte implements Serializable {
    private static final long serialVersionUID = 1L;
    @Id
    @Basic(optional = false)
    @Column(name = "num_programa")
    @GeneratedValue(strategy = GenerationType.SEQUENCE,generator="myGeneradorTbProgramaCorte")
    @SequenceGenerator(name="myGeneradorTbProgramaCorte", sequenceName="se_corr_prog_corte",allocationSize=1)
    private Long numPrograma;
    @Basic(optional = false)
    @Column(name = "fecha_generacion")
    @Temporal(TemporalType.DATE)
    private Date fechaGeneracion;
    @Basic(optional = false)
    @Column(name = "id_periodo_anio")
    private int idPeriodoAnio;
    @Basic(optional = false)
    @Column(name = "id_periodo_mes")
    private int idPeriodoMes;
    @Basic(optional = false)
    @Column(name = "id_provincia")
    private int idProvincia;
    @Basic(optional = false)
    @Column(name = "id_distrito")
    private int idDistrito;
    @Basic(optional = false)
    @Column(name = "id_ciclo")
    private int idCiclo;
    @Column(name = "cant_suministros")
    private Integer cantSuministros;
    @Basic(optional = false)
    @Column(name = "corte_drastico")
    private boolean corteDrastico;
    @Column(name = "id_tipo_servicio_cortar")
    private String idTipoServicioCortar;
    @Column(name = "id_usuario_registro")
    private String idUsuarioRegistro;
    @OneToMany(cascade = CascadeType.ALL, mappedBy = "tbProgramaCorte")
    private Collection<TbProgramaCorteDetalle> tbProgramaCorteDetalleCollection;
    @OneToMany(mappedBy = "tbProgramaCorte", fetch = FetchType.LAZY)
    private Collection<TbCorteServicioPeticion> tbCorteServicioPeticionCollection;

    public TbProgramaCorte() {
    }

    public TbProgramaCorte(Long numPrograma) {
        this.numPrograma = numPrograma;
    }

    public TbProgramaCorte(Long numPrograma, Date fechaGeneracion, int idPeriodoAnio, int idPeriodoMes, int idProvincia, int idDistrito, int idCiclo, boolean corteDrastico, String idTipoServicioCortar) {
        this.numPrograma = numPrograma;
        this.fechaGeneracion = fechaGeneracion;
        this.idPeriodoAnio = idPeriodoAnio;
        this.idPeriodoMes = idPeriodoMes;
        this.idProvincia = idProvincia;
        this.idDistrito = idDistrito;
        this.idCiclo = idCiclo;
        this.corteDrastico = corteDrastico;
        this.idTipoServicioCortar = idTipoServicioCortar;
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
    
    public boolean getCorteDrastico() {
        return corteDrastico;
    }

    public void setCorteDrastico(boolean corteDrastico) {
        this.corteDrastico = corteDrastico;
    }
    
    public String getIdTipoServicioCortar() {
        return idTipoServicioCortar;
    }

    public void setIdTipoServicioCortar(String idTipoServicioCortar) {
        this.idTipoServicioCortar = idTipoServicioCortar;
    }

    public String getIdUsuarioRegistro() {
        return idUsuarioRegistro;
    }

    public void setIdUsuarioRegistro(String idUsuarioRegistro) {
        this.idUsuarioRegistro = idUsuarioRegistro;
    }
    
    @XmlTransient
    public Collection<TbProgramaCorteDetalle> getTbProgramaCorteDetalleCollection() {
        return tbProgramaCorteDetalleCollection;
    }

    public void setTbProgramaCorteDetalleCollection(Collection<TbProgramaCorteDetalle> tbProgramaCorteDetalleCollection) {
        this.tbProgramaCorteDetalleCollection = tbProgramaCorteDetalleCollection;
    }
    
    @XmlTransient
    public Collection<TbCorteServicioPeticion> getTbCorteServicioPeticionCollection() {
        return tbCorteServicioPeticionCollection;
    }

    public void setTbCorteServicioPeticionCollection(Collection<TbCorteServicioPeticion> tbCorteServicioPeticionCollection) {
        this.tbCorteServicioPeticionCollection = tbCorteServicioPeticionCollection;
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
        if (!(object instanceof TbProgramaCorte)) {
            return false;
        }
        TbProgramaCorte other = (TbProgramaCorte) object;
        if ((this.numPrograma == null && other.numPrograma != null) || (this.numPrograma != null && !this.numPrograma.equals(other.numPrograma))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "entidades.TbProgramaCorte[ numPrograma=" + numPrograma + " ]";
    }
    
}
