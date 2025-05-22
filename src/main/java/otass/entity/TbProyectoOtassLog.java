/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package otass.entity;

import java.io.Serializable;
import java.util.Date;
import javax.persistence.Basic;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.NamedQueries;
import javax.persistence.NamedQuery;
import javax.persistence.Table;
import javax.persistence.Temporal;
import javax.persistence.TemporalType;
import javax.xml.bind.annotation.XmlRootElement;

/**
 *
 * @author denyl
 */
@Entity
@Table(name = "tb_proyecto_otass_log")
@XmlRootElement
@NamedQueries({
    @NamedQuery(name = "TbProyectoOtassLog.findAll", query = "SELECT t FROM TbProyectoOtassLog t"),
    @NamedQuery(name = "TbProyectoOtassLog.findByIdLog", query = "SELECT t FROM TbProyectoOtassLog t WHERE t.idLog = :idLog"),
    @NamedQuery(name = "TbProyectoOtassLog.findByIdTipoLogT", query = "SELECT t FROM TbProyectoOtassLog t WHERE t.idTipoLogT = :idTipoLogT"),
    @NamedQuery(name = "TbProyectoOtassLog.findByDesTipoLogT", query = "SELECT t FROM TbProyectoOtassLog t WHERE t.desTipoLogT = :desTipoLogT"), 
    @NamedQuery(name = "TbProyectoOtassLog.findByValorAnterior", query = "SELECT t FROM TbProyectoOtassLog t WHERE t.valorAnterior = :valorAnterior"),
    @NamedQuery(name = "TbProyectoOtassLog.findByIdUsuario", query = "SELECT t FROM TbProyectoOtassLog t WHERE t.idUsuario = :idUsuario"),
    @NamedQuery(name = "TbProyectoOtassLog.findByNombreCompleto", query = "SELECT t FROM TbProyectoOtassLog t WHERE t.nombreCompleto = :nombreCompleto"),
    @NamedQuery(name = "TbProyectoOtassLog.findByFechaRegistro", query = "SELECT t FROM TbProyectoOtassLog t WHERE t.fechaRegistro = :fechaRegistro")})
public class TbProyectoOtassLog implements Serializable {

    private static final long serialVersionUID = 1L;
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Basic(optional = false)
    @Column(name = "id_log")
    private Long idLog;
    @Basic(optional = false)
    @Column(name = "id_tipo_log_t")
    private Integer idTipoLogT;
    @Basic(optional = false)
    @Column(name = "des_tipo_log_t")
    private String desTipoLogT;    
    @Column(name = "nombre_opcion")
    private String nombreOpcion;
    @Column(name = "nombre_tabla")
    private String nombreTabla;
    @Column(name = "id_tabla")
    private Long idTtabla;    
    @Column(name = "nombre_funcion")
    private String nombreFuncion;
    @Column(name = "valor_anterior")
    private String valorAnterior;
    @Column(name = "valor_actual")
    private String valorActual;    
    @Column(name = "url")
    private String url;    
    @Column(name = "observacion")
    private String observacion;    
    @Column(name = "id_usuario")
    private String idUsuario;
    @Column(name = "nombre_completo")
    private String nombreCompleto;
    @Basic(optional = false)
    @Column(name = "fecha_registro")
    @Temporal(TemporalType.TIMESTAMP)
    private Date fechaRegistro;

    public TbProyectoOtassLog() {
    }

    public TbProyectoOtassLog(Long idLog) {
        this.idLog = idLog;
    }

    public TbProyectoOtassLog(Long idLog, int idTipoLogT, String desTipoLogT, Date fechaRegistro) {
        this.idLog = idLog;
        this.idTipoLogT = idTipoLogT;
        this.desTipoLogT = desTipoLogT;
        this.fechaRegistro = fechaRegistro;
    }

    public Long getIdLog() {
        return idLog;
    }

    public void setIdLog(Long idLog) {
        this.idLog = idLog;
    }

    public int getIdTipoLogT() {
        return idTipoLogT;
    }

    public void setIdTipoLogT(int idTipoLogT) {
        this.idTipoLogT = idTipoLogT;
    }

    public String getDesTipoLogT() {
        return desTipoLogT;
    }

    public void setDesTipoLogT(String desTipoLogT) {
        this.desTipoLogT = desTipoLogT;
    }

    public String getNombreOpcion() {
        return nombreOpcion;
    }

    public void setNombreOpcion(String nombreOpcion) {
        this.nombreOpcion = nombreOpcion;
    }
    
    public String getValorAnterior() {
        return valorAnterior;
    }

    public void setValorAnterior(String valorAnterior) {
        this.valorAnterior = valorAnterior;
    }
        
    public String getValorActual() {
        return valorActual;
    }

    public void setValorActual(String valorActual) {
        this.valorActual = valorActual;
    }

    public String getUrl() {
        return url;
    }

    public void setUrl(String url) {
        this.url = url;
    }
    
    public String getObservacion() {
        return observacion;
    }

    public void setObservacion(String observacion) {
        this.observacion = observacion;
    }
    
    public String getNombreTabla() {
        return nombreTabla;
    }

    public void setNombreTabla(String nombreTabla) {
        this.nombreTabla = nombreTabla;
    }

    public Long getIdTtabla() {
        return idTtabla;
    }

    public void setIdTtabla(Long idTtabla) {
        this.idTtabla = idTtabla;
    }
    
    public String getIdUsuario() {
        return idUsuario;
    }

    public String getNombreFuncion() {
        return nombreFuncion;
    }

    public void setNombreFuncion(String nombreFuncion) {
        this.nombreFuncion = nombreFuncion;
    }
    
    public void setIdUsuario(String idUsuario) {
        this.idUsuario = idUsuario;
    }

    public String getNombreCompleto() {
        return nombreCompleto;
    }

    public void setNombreCompleto(String nombreCompleto) {
        this.nombreCompleto = nombreCompleto;
    }

    public Date getFechaRegistro() {
        return fechaRegistro;
    }

    public void setFechaRegistro(Date fechaRegistro) {
        this.fechaRegistro = fechaRegistro;
    }

    @Override
    public int hashCode() {
        int hash = 0;
        hash += (idLog != null ? idLog.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof TbProyectoOtassLog)) {
            return false;
        }
        TbProyectoOtassLog other = (TbProyectoOtassLog) object;
        if ((this.idLog == null && other.idLog != null) || (this.idLog != null && !this.idLog.equals(other.idLog))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "entidades.TbProyectoOtassLog[ idLog=" + idLog + " ]";
    }
    
}
