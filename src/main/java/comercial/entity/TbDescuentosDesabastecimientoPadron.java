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
import javax.xml.bind.annotation.XmlRootElement;
import javax.xml.bind.annotation.XmlTransient;

/**
 *
 * @author denyl
 */
@Entity
@Table(name = "tb_descuentos_desabastecimiento_padron")
@XmlRootElement
@NamedQueries({
    @NamedQuery(name = "TbDescuentosDesabastecimientoPadron.findAll", query = "SELECT t FROM TbDescuentosDesabastecimientoPadron t"),
    @NamedQuery(name = "TbDescuentosDesabastecimientoPadron.findByIdPadron", query = "SELECT t FROM TbDescuentosDesabastecimientoPadron t WHERE t.idPadron = :idPadron"),
    @NamedQuery(name = "TbDescuentosDesabastecimientoPadron.findByIdPeriodoMes", query = "SELECT t FROM TbDescuentosDesabastecimientoPadron t WHERE t.idPeriodoMes = :idPeriodoMes"),
    @NamedQuery(name = "TbDescuentosDesabastecimientoPadron.findByIdPeriodoAnio", query = "SELECT t FROM TbDescuentosDesabastecimientoPadron t WHERE t.idPeriodoAnio = :idPeriodoAnio"),
    @NamedQuery(name = "TbDescuentosDesabastecimientoPadron.findByIdProvincia", query = "SELECT t FROM TbDescuentosDesabastecimientoPadron t WHERE t.idProvincia = :idProvincia"),
    @NamedQuery(name = "TbDescuentosDesabastecimientoPadron.findByIdDistrito", query = "SELECT t FROM TbDescuentosDesabastecimientoPadron t WHERE t.idDistrito = :idDistrito"),
    @NamedQuery(name = "TbDescuentosDesabastecimientoPadron.findByIdCiclo", query = "SELECT t FROM TbDescuentosDesabastecimientoPadron t WHERE t.idCiclo = :idCiclo"),
    @NamedQuery(name = "TbDescuentosDesabastecimientoPadron.findByTotalSuministros", query = "SELECT t FROM TbDescuentosDesabastecimientoPadron t WHERE t.totalSuministros = :totalSuministros"),
    @NamedQuery(name = "TbDescuentosDesabastecimientoPadron.findByFechaRegistro", query = "SELECT t FROM TbDescuentosDesabastecimientoPadron t WHERE t.fechaRegistro = :fechaRegistro"),
    @NamedQuery(name = "TbDescuentosDesabastecimientoPadron.findByIdUsuarioRegistro", query = "SELECT t FROM TbDescuentosDesabastecimientoPadron t WHERE t.idUsuarioRegistro = :idUsuarioRegistro"), 
    @NamedQuery(name = "TbDescuentosDesabastecimientoPadron.findByMesAnioProvinciaEstadoNoAnulado", query = "SELECT t FROM TbDescuentosDesabastecimientoPadron t WHERE t.idPeriodoMes = :idPeriodoMes and t.idPeriodoAnio = :idPeriodoAnio and t.idProvincia = :idProvincia and t.idEstadoPadronDesabastecimientoT in (:idEstadoPadronDesabastecimientoT_CARGADO)"),
    @NamedQuery(name = "TbDescuentosDesabastecimientoPadron.findByMesAnioProvinciaEstado", query = "SELECT t FROM TbDescuentosDesabastecimientoPadron t WHERE t.idPeriodoMes = :idPeriodoMes and t.idPeriodoAnio = :idPeriodoAnio and t.idProvincia = :idProvincia and t.idEstadoPadronDesabastecimientoT = :idEstadoPadronDesabastecimientoT_CARGADO")
})

public class TbDescuentosDesabastecimientoPadron implements Serializable {

    private static final long serialVersionUID = 1L;
    @Id
    @Basic(optional = false)
    @Column(name = "id_padron")
    @GeneratedValue(strategy= GenerationType.SEQUENCE, generator="myGeneradorTbDescuentosDesabastecimientoPadron")
    @SequenceGenerator(name="myGeneradorTbDescuentosDesabastecimientoPadron", sequenceName="se_tb_descuentos_desabastecimiento_padron", allocationSize=1)
    private Long idPadron;
    @Column(name = "id_periodo_mes")
    private Integer idPeriodoMes;
    @Column(name = "id_periodo_anio")
    private Integer idPeriodoAnio;
    @Column(name = "id_provincia")
    private Integer idProvincia;
    @Column(name = "id_distrito")
    private Integer idDistrito;
    @Column(name = "id_ciclo")
    private Integer idCiclo;
    @Column(name = "id_estado_padron_desabastecimiento_t")
    private Integer idEstadoPadronDesabastecimientoT;
    @Column(name = "total_suministros")
    private Integer totalSuministros;
    @Basic(optional = false)
    @Column(name = "fecha_registro")
    @Temporal(TemporalType.TIMESTAMP)
    private Date fechaRegistro;
    @Basic(optional = false)
    @Column(name = "id_usuario_registro")
    private String idUsuarioRegistro;
    @Column(name = "fecha_anulacion")
    @Temporal(TemporalType.TIMESTAMP)
    private Date fechaAnulacion;
    @Column(name = "id_usuario_anulacion")
    private String idUsuarioAnulacion;
    
    @OneToMany(cascade = CascadeType.ALL, mappedBy = "tbDescuentosDesabastecimientoPadron")
    private Collection<TbDescuentosDesabastecimientoPadronDetalle> tbDescuentosDesabastecimientoPadronDetalleCollection;

    public TbDescuentosDesabastecimientoPadron() {
    }

    public TbDescuentosDesabastecimientoPadron(Long idPadron) {
        this.idPadron = idPadron;
    }
    
    public TbDescuentosDesabastecimientoPadron(Long idPadron, Date fechaRegistro, String idUsuarioRegistro) {
        this.idPadron = idPadron;
        this.fechaRegistro = fechaRegistro;
        this.idUsuarioRegistro = idUsuarioRegistro;
    }

    public Long getIdPadron() {
        return idPadron;
    }

    public void setIdPadron(Long idPadron) { 
        this.idPadron = idPadron;
    }

    public Integer getIdPeriodoMes() {
        return idPeriodoMes;
    }

    public void setIdPeriodoMes(Integer idPeriodoMes) {
        this.idPeriodoMes = idPeriodoMes;
    }

    public Integer getIdPeriodoAnio() {
        return idPeriodoAnio;
    }

    public void setIdPeriodoAnio(Integer idPeriodoAnio) {
        this.idPeriodoAnio = idPeriodoAnio;
    }

    public Integer getIdProvincia() {
        return idProvincia;
    }

    public void setIdProvincia(Integer idProvincia) {
        this.idProvincia = idProvincia;
    }

    public Integer getIdDistrito() {
        return idDistrito;
    }

    public void setIdDistrito(Integer idDistrito) {
        this.idDistrito = idDistrito;
    }

    public Integer getIdCiclo() {
        return idCiclo;
    }

    public void setIdCiclo(Integer idCiclo) {
        this.idCiclo = idCiclo;
    }

    public Integer getIdEstadoPadronDesabastecimientoT() {
        return idEstadoPadronDesabastecimientoT;
    }

    public void setIdEstadoPadronDesabastecimientoT(Integer idEstadoPadronDesabastecimientoT) {
        this.idEstadoPadronDesabastecimientoT = idEstadoPadronDesabastecimientoT;
    }
    
    public Integer getTotalSuministros() {
        return totalSuministros;
    }

    public void setTotalSuministros(Integer totalSuministros) {
        this.totalSuministros = totalSuministros;
    }

    public Date getFechaRegistro() {
        return fechaRegistro;
    }

    public void setFechaRegistro(Date fechaRegistro) {
        this.fechaRegistro = fechaRegistro;
    }

    public String getIdUsuarioRegistro() {
        return idUsuarioRegistro;
    }

    public void setIdUsuarioRegistro(String idUsuarioRegistro) {
        this.idUsuarioRegistro = idUsuarioRegistro;
    }

    public Date getFechaAnulacion() {
        return fechaAnulacion;
    }

    public void setFechaAnulacion(Date fechaAnulacion) {
        this.fechaAnulacion = fechaAnulacion;
    }

    public String getIdUsuarioAnulacion() {
        return idUsuarioAnulacion;
    }

    public void setIdUsuarioAnulacion(String idUsuarioAnulacion) {
        this.idUsuarioAnulacion = idUsuarioAnulacion;
    }
    
    @XmlTransient
    public Collection<TbDescuentosDesabastecimientoPadronDetalle> getTbDescuentosDesabastecimientoPadronDetalleCollection() {
        return tbDescuentosDesabastecimientoPadronDetalleCollection;
    }

    public void setTbDescuentosDesabastecimientoPadronDetalleCollection(Collection<TbDescuentosDesabastecimientoPadronDetalle> tbDescuentosDesabastecimientoPadronDetalleCollection) {
        this.tbDescuentosDesabastecimientoPadronDetalleCollection = tbDescuentosDesabastecimientoPadronDetalleCollection;
    }

    @Override
    public int hashCode() {
        int hash = 0;
        hash += (idPadron != null ? idPadron.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof TbDescuentosDesabastecimientoPadron)) {
            return false;
        }
        TbDescuentosDesabastecimientoPadron other = (TbDescuentosDesabastecimientoPadron) object;
        if ((this.idPadron == null && other.idPadron != null) || (this.idPadron != null && !this.idPadron.equals(other.idPadron))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "entidades.TbDescuentosDesabastecimientoPadron[ idPadron=" + idPadron + " ]";
    }
    
}
