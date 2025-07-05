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
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.NamedQueries;
import jakarta.persistence.NamedQuery;
import jakarta.persistence.OneToOne;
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
@Table(name = "tb_reclamos_resoluciones_extemporaneas")
@XmlRootElement
@NamedQueries({
    @NamedQuery(name = "TbReclamosResolucionesExtemporaneas.findAll", query = "SELECT t FROM TbReclamosResolucionesExtemporaneas t"),
    @NamedQuery(name = "TbReclamosResolucionesExtemporaneas.findByIdCorrTbReclamosResolucionesExtemporaneas", query = "SELECT t FROM TbReclamosResolucionesExtemporaneas t WHERE t.idCorrTbReclamosResolucionesExtemporaneas = :idCorrTbReclamosResolucionesExtemporaneas"),
    @NamedQuery(name = "TbReclamosResolucionesExtemporaneas.findByAnio", query = "SELECT t FROM TbReclamosResolucionesExtemporaneas t WHERE t.anio = :anio"),
    @NamedQuery(name = "TbReclamosResolucionesExtemporaneas.findByFechaProceso", query = "SELECT t FROM TbReclamosResolucionesExtemporaneas t WHERE t.fechaProceso = :fechaProceso"),
    @NamedQuery(name = "TbReclamosResolucionesExtemporaneas.findByResolucion", query = "SELECT t FROM TbReclamosResolucionesExtemporaneas t WHERE t.resolucion = :resolucion"),
    @NamedQuery(name = "TbReclamosResolucionesExtemporaneas.findByIdUsuario", query = "SELECT t FROM TbReclamosResolucionesExtemporaneas t WHERE t.idUsuario = :idUsuario"),
    @NamedQuery(name = "TbReclamosResolucionesExtemporaneas.findByNombreUsuario", query = "SELECT t FROM TbReclamosResolucionesExtemporaneas t WHERE t.nombreUsuario = :nombreUsuario")})
public class TbReclamosResolucionesExtemporaneas implements Serializable {

    private static final long serialVersionUID = 1L;
    @Id
    @Basic(optional = false)
    @Column(name = "id_corr_tb_reclamos_resoluciones_extemporaneas", nullable = false)
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "myGeneradorTbReclamosResolucionesExtemporaneas")
    @SequenceGenerator(name = "myGeneradorTbReclamosResolucionesExtemporaneas", sequenceName = "tb_reclamos_resoluciones_tb_reclamo_resolucion_seq", allocationSize = 1)
    private Long idCorrTbReclamosResolucionesExtemporaneas;
    @Basic(optional = false)
    @Column(name = "anio", nullable = false)
    private int anio;
    @Basic(optional = false)
    @Column(name = "fecha_proceso", nullable = false)
    @Temporal(TemporalType.TIMESTAMP)
    private Date fechaProceso;
    @Column(name = "resolucion", length = 4096)
    private String resolucion;
    @Column(name = "id_usuario")
    private String idUsuario;    
    @Column(name = "nombre_usuario")
    private String nombreUsuario;
    @JoinColumn(name = "id_corr_recurso_reconsideracion", referencedColumnName = "id_corr_recurso_reconsideracion")
    @OneToOne(fetch = FetchType.EAGER)
    private TbRecursoReconsideracion tbRecursoReconsideracion;
    @JoinColumn(name="id_corr_recurso_apelacion", referencedColumnName = "id_corr_recurso_apelacion")
    @OneToOne(fetch = FetchType.EAGER)
    private TbRecursoApelacion tbRecursoApelacion;
    
    
    public TbReclamosResolucionesExtemporaneas() {
    }

    public TbReclamosResolucionesExtemporaneas(Long idCorrTbReclamosResolucionesExtemporaneas) {
        this.idCorrTbReclamosResolucionesExtemporaneas = idCorrTbReclamosResolucionesExtemporaneas;
    }

    public TbReclamosResolucionesExtemporaneas(Long idCorrTbReclamosResolucionesExtemporaneas, int anio, Date fechaProceso) {
        this.idCorrTbReclamosResolucionesExtemporaneas = idCorrTbReclamosResolucionesExtemporaneas;
        this.anio = anio;
        this.fechaProceso = fechaProceso;
    }

    public Long getIdCorrTbReclamosResolucionesExtemporaneas() {
        return idCorrTbReclamosResolucionesExtemporaneas;
    }

    public void setIdCorrTbReclamosResolucionesExtemporaneas(Long idCorrTbReclamosResolucionesExtemporaneas) {
        this.idCorrTbReclamosResolucionesExtemporaneas = idCorrTbReclamosResolucionesExtemporaneas;
    }

    public int getAnio() {
        return anio;
    }

    public void setAnio(int anio) {
        this.anio = anio;
    }

    public Date getFechaProceso() {
        return fechaProceso;
    }

    public void setFechaProceso(Date fechaProceso) {
        this.fechaProceso = fechaProceso;
    }

    public String getResolucion() {
        return resolucion;
    }

    public void setResolucion(String resolucion) {
        this.resolucion = resolucion;
    }

    public String getIdUsuario() {
        return idUsuario;
    }

    public void setIdUsuario(String idUsuario) {
        this.idUsuario = idUsuario;
    }

    public String getNombreUsuario() {
        return nombreUsuario;
    }

    public void setNombreUsuario(String nombreUsuario) {
        this.nombreUsuario = nombreUsuario;
    }
    
    public TbRecursoReconsideracion getTbRecursoReconsideracion() {
        return tbRecursoReconsideracion;
    }

    public void setTbRecursoReconsideracion(TbRecursoReconsideracion tbRecursoReconsideracion) {
        this.tbRecursoReconsideracion = tbRecursoReconsideracion;
    }

    public TbRecursoApelacion getTbRecursoApelacion() {
        return tbRecursoApelacion;
    }

    public void setTbRecursoApelacion(TbRecursoApelacion tbRecursoApelacion) {
        this.tbRecursoApelacion = tbRecursoApelacion;
    }
            
    @Override
    public int hashCode() {
        int hash = 0;
        hash += (idCorrTbReclamosResolucionesExtemporaneas != null ? idCorrTbReclamosResolucionesExtemporaneas.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof TbReclamosResolucionesExtemporaneas)) {
            return false;
        }
        TbReclamosResolucionesExtemporaneas other = (TbReclamosResolucionesExtemporaneas) object;
        if ((this.idCorrTbReclamosResolucionesExtemporaneas == null && other.idCorrTbReclamosResolucionesExtemporaneas != null) || (this.idCorrTbReclamosResolucionesExtemporaneas != null && !this.idCorrTbReclamosResolucionesExtemporaneas.equals(other.idCorrTbReclamosResolucionesExtemporaneas))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "TbReclamosResolucionesExtemporaneas{" + "idCorrTbReclamosResolucionesExtemporaneas=" + idCorrTbReclamosResolucionesExtemporaneas + ", anio=" + anio + ", fechaProceso=" + fechaProceso + ", resolucion=" + resolucion + ", idUsuario=" + idUsuario + ", nombreUsuario=" + nombreUsuario + '}';
    }    
}
