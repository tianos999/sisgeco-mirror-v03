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
 * @author jacostap
 */
@Entity
@Table(name = "tb_muestreo")
@XmlRootElement
@NamedQueries({
    @NamedQuery(name = "TbMuestreo.findAll", query = "SELECT t FROM TbMuestreo t"),
    @NamedQuery(name = "TbMuestreo.findByIdMuestreo", query = "SELECT t FROM TbMuestreo t WHERE t.idMuestreo = :idMuestreo"),
    @NamedQuery(name = "TbMuestreo.findByFechaGeneracion", query = "SELECT t FROM TbMuestreo t WHERE t.fechaGeneracion = :fechaGeneracion"),
    @NamedQuery(name = "TbMuestreo.findByIdPeriodoAnio", query = "SELECT t FROM TbMuestreo t WHERE t.idPeriodoAnio = :idPeriodoAnio"),
    @NamedQuery(name = "TbMuestreo.findByIdPeriodoMes", query = "SELECT t FROM TbMuestreo t WHERE t.idPeriodoMes = :idPeriodoMes"),
    @NamedQuery(name = "TbMuestreo.findByIdTipoMuestreoT", query = "SELECT t FROM TbMuestreo t WHERE t.idTipoMuestreoT = :idTipoMuestreoT"),
    @NamedQuery(name = "TbMuestreo.findByFlagProcesoCompleto", query = "SELECT t FROM TbMuestreo t WHERE t.flagProcesoCompleto = :flagProcesoCompleto"),
    @NamedQuery(name = "TbMuestreo.findByTamanioMuestra", query = "SELECT t FROM TbMuestreo t WHERE t.tamanioMuestra = :tamanioMuestra"),
    @NamedQuery(name = "TbMuestreo.findByPorcAprobados", query = "SELECT t FROM TbMuestreo t WHERE t.porcAprobados = :porcAprobados"),
    @NamedQuery(name = "TbMuestreo.findByPorcDesaprobados", query = "SELECT t FROM TbMuestreo t WHERE t.porcDesaprobados = :porcDesaprobados"),
    @NamedQuery(name = "TbMuestreo.findByIdPeriodoAnioMesIdTipoMuestreoT", query = "SELECT t FROM TbMuestreo t WHERE t.idPeriodoAnio = :idPeriodoAnio AND t.idPeriodoMes = :idPeriodoMes AND t.idProvincia = :idProvincia AND t.idDistrito = :idDistrito AND t.idCiclo = :idCiclo AND t.idTipoMuestreoT = :idTipoMuestreoT")})
public class TbMuestreo implements Serializable {
    private static final long serialVersionUID = 1L;
    @Id
    @Basic(optional = false)
    @Column(name = "id_muestreo")
    @GeneratedValue(strategy = GenerationType.SEQUENCE,generator="myGeneradorTbMuestreo")
    @SequenceGenerator(name="myGeneradorTbMuestreo", sequenceName="tb_muestreo_id_muestreo_seq",allocationSize=1)
    private Long idMuestreo;
    @Basic(optional = false)
    @Column(name = "fecha_generacion")
    @Temporal(TemporalType.TIMESTAMP)
    private Date fechaGeneracion;
    @Basic(optional = false)
    @Column(name = "id_periodo_anio")
    private int idPeriodoAnio;
    @Basic(optional = false)
    @Column(name = "id_periodo_mes")
    private int idPeriodoMes;
    @Basic(optional = false)
    @Column(name = "id_tipo_muestreo_t")
    private String idTipoMuestreoT;
    @Basic(optional = false)
    @Column(name = "flag_proceso_completo")
    private boolean flagProcesoCompleto;
    @Basic(optional = false)
    @Column(name = "tamanio_muestra")
    private int tamanioMuestra;
    @Basic(optional = false)
    @Column(name = "porc_aprobados")
    private double porcAprobados;
    @Basic(optional = false)
    @Column(name = "porc_desaprobados")
    private double porcDesaprobados;
    @Basic(optional = false)
    @Column(name = "id_provincia")
    private int idProvincia;
    @Basic(optional = false)
    @Column(name = "id_distrito")
    private int idDistrito;
    @Basic(optional = false)
    @Column(name = "id_ciclo")
    private int idCiclo;
    @OneToMany(cascade = CascadeType.ALL, mappedBy = "tbMuestreo")
    private Collection<TbMuestreoDetalle> tbMuestreoDetalleCollection;

    public TbMuestreo() {
    }

    public TbMuestreo(Long idMuestreo) {
        this.idMuestreo = idMuestreo;
    }

    public TbMuestreo(Long idMuestreo, Date fechaGeneracion, int idPeriodoAnio, int idPeriodoMes, String idTipoMuestreoT, boolean flagProcesoCompleto, int tamanioMuestra, double porcAprobados, double porcDesaprobados) {
        this.idMuestreo = idMuestreo;
        this.fechaGeneracion = fechaGeneracion;
        this.idPeriodoAnio = idPeriodoAnio;
        this.idPeriodoMes = idPeriodoMes;
        this.idTipoMuestreoT = idTipoMuestreoT;
        this.flagProcesoCompleto = flagProcesoCompleto;
        this.tamanioMuestra = tamanioMuestra;
        this.porcAprobados = porcAprobados;
        this.porcDesaprobados = porcDesaprobados;
    }

    public Long getIdMuestreo() {
        return idMuestreo;
    }

    public void setIdMuestreo(Long idMuestreo) {
        this.idMuestreo = idMuestreo;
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

    public String getIdTipoMuestreoT() {
        return idTipoMuestreoT;
    }

    public void setIdTipoMuestreoT(String idTipoMuestreoT) {
        this.idTipoMuestreoT = idTipoMuestreoT;
    }

    public boolean getFlagProcesoCompleto() {
        return flagProcesoCompleto;
    }

    public void setFlagProcesoCompleto(boolean flagProcesoCompleto) {
        this.flagProcesoCompleto = flagProcesoCompleto;
    }

    public int getTamanioMuestra() {
        return tamanioMuestra;
    }

    public void setTamanioMuestra(int tamanioMuestra) {
        this.tamanioMuestra = tamanioMuestra;
    }

    public double getPorcAprobados() {
        return porcAprobados;
    }

    public void setPorcAprobados(double porcAprobados) {
        this.porcAprobados = porcAprobados;
    }

    public double getPorcDesaprobados() {
        return porcDesaprobados;
    }

    public void setPorcDesaprobados(double porcDesaprobados) {
        this.porcDesaprobados = porcDesaprobados;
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
    
    @XmlTransient
    public Collection<TbMuestreoDetalle> getTbMuestreoDetalleCollection() {
        return tbMuestreoDetalleCollection;
    }

    public void setTbMuestreoDetalleCollection(Collection<TbMuestreoDetalle> tbMuestreoDetalleCollection) {
        this.tbMuestreoDetalleCollection = tbMuestreoDetalleCollection;
    }

    @Override
    public int hashCode() {
        int hash = 0;
        hash += (idMuestreo != null ? idMuestreo.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof TbMuestreo)) {
            return false;
        }
        TbMuestreo other = (TbMuestreo) object;
        if ((this.idMuestreo == null && other.idMuestreo != null) || (this.idMuestreo != null && !this.idMuestreo.equals(other.idMuestreo))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "entidades.TbMuestreo[ idMuestreo=" + idMuestreo + " ]";
    }
    
}
