/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package comercial.entity;

import java.io.Serializable;
import java.util.Date;
import jakarta.persistence.Column;
import jakarta.persistence.EmbeddedId;
import jakarta.persistence.Entity;
import jakarta.persistence.NamedQueries;
import jakarta.persistence.NamedQuery;
import jakarta.persistence.Table;
import jakarta.persistence.Temporal;
import jakarta.persistence.TemporalType;
import jakarta.validation.constraints.Size;
import javax.xml.bind.annotation.XmlRootElement;

/**
 *
 * @author pj04 <developer>
 */
@Entity
@Table(name = "tb_chofer_cisterna")
@XmlRootElement
@NamedQueries({
    @NamedQuery(name = "TbChoferCisterna.findAll", query = "SELECT t FROM TbChoferCisterna t"),
    @NamedQuery(name = "TbChoferCisterna.findByIdTipoDocumentoT", query = "SELECT t FROM TbChoferCisterna t WHERE t.tbChoferCisternaPK.idTipoDocumentoT = :idTipoDocumentoT"),
    @NamedQuery(name = "TbChoferCisterna.findByIdChofer", query = "SELECT t FROM TbChoferCisterna t WHERE t.tbChoferCisternaPK.idChofer = :idChofer"),
    @NamedQuery(name = "TbChoferCisterna.findByApellidoPaterno", query = "SELECT t FROM TbChoferCisterna t WHERE t.apellidoPaterno = :apellidoPaterno"),
    @NamedQuery(name = "TbChoferCisterna.findByApellidoMaterno", query = "SELECT t FROM TbChoferCisterna t WHERE t.apellidoMaterno = :apellidoMaterno"),
    @NamedQuery(name = "TbChoferCisterna.findByNombreChofer", query = "SELECT t FROM TbChoferCisterna t WHERE t.nombreChofer = :nombreChofer"),
    @NamedQuery(name = "TbChoferCisterna.findByTelefonoChofer", query = "SELECT t FROM TbChoferCisterna t WHERE t.telefonoChofer = :telefonoChofer"),
    @NamedQuery(name = "TbChoferCisterna.findByNumLicencia", query = "SELECT t FROM TbChoferCisterna t WHERE t.numLicencia = :numLicencia")})
public class TbChoferCisterna implements Serializable {
    private static final long serialVersionUID = 1L;
    @EmbeddedId
    protected TbChoferCisternaPK tbChoferCisternaPK;
    @Size(max = 30)
    @Column(name = "apellido_paterno")
    private String apellidoPaterno;
    @Size(max = 30)
    @Column(name = "apellido_materno")
    private String apellidoMaterno;
    @Size(max = 80)
    @Column(name = "nombre_chofer")
    private String nombreChofer;
    @Size(max = 15)
    @Column(name = "telefono_chofer")
    private String telefonoChofer;
    @Size(max = 10)
    @Column(name = "num_licencia")
    private String numLicencia;
    @Size(max = 100)
    @Column(name = "direccion_chofer")
    private String direccionChofer;
    @Column(name = "id_usuario_registro")
    private String idUsuarioRegistro;
    @Column(name = "fecha_registro")
    @Temporal(TemporalType.TIMESTAMP)
    private Date fechaRegistro;
    @Column(name = "id_usuario_actualizacion")
    private String idUsuarioActualizacion;
    @Column(name = "fecha_actualizacion")
    @Temporal(TemporalType.TIMESTAMP)
    private Date fechaActualizacion;

    public TbChoferCisterna() {
    }

    public TbChoferCisterna(TbChoferCisternaPK tbChoferCisternaPK) {
        this.tbChoferCisternaPK = tbChoferCisternaPK;
    }

    public TbChoferCisterna(String idTipoDocumentoT, String idChofer) {
        this.tbChoferCisternaPK = new TbChoferCisternaPK(idTipoDocumentoT, idChofer);
    }

    public TbChoferCisternaPK getTbChoferCisternaPK() {
        return tbChoferCisternaPK;
    }

    public void setTbChoferCisternaPK(TbChoferCisternaPK tbChoferCisternaPK) {
        this.tbChoferCisternaPK = tbChoferCisternaPK;
    }

    public String getApellidoPaterno() {
        return apellidoPaterno;
    }

    public void setApellidoPaterno(String apellidoPaterno) {
        this.apellidoPaterno = apellidoPaterno;
    }

    public String getApellidoMaterno() {
        return apellidoMaterno;
    }

    public void setApellidoMaterno(String apellidoMaterno) {
        this.apellidoMaterno = apellidoMaterno;
    }

    public String getNombreChofer() {
        return nombreChofer;
    }

    public void setNombreChofer(String nombreChofer) {
        this.nombreChofer = nombreChofer;
    }

    public String getTelefonoChofer() {
        return telefonoChofer;
    }

    public void setTelefonoChofer(String telefonoChofer) {
        this.telefonoChofer = telefonoChofer;
    }

    public String getNumLicencia() {
        return numLicencia;
    }

    public void setNumLicencia(String numLicencia) {
        this.numLicencia = numLicencia;
    }

    public String getDireccionChofer() {
        return direccionChofer;
    }

    public void setDireccionChofer(String direccionChofer) {
        this.direccionChofer = direccionChofer;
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

    public String getIdUsuarioActualizacion() {
        return idUsuarioActualizacion;
    }

    public void setIdUsuarioActualizacion(String idUsuarioActualizacion) {
        this.idUsuarioActualizacion = idUsuarioActualizacion;
    }

    public Date getFechaActualizacion() {
        return fechaActualizacion;
    }

    public void setFechaActualizacion(Date fechaActualizacion) {
        this.fechaActualizacion = fechaActualizacion;
    }

    @Override
    public int hashCode() {
        int hash = 0;
        hash += (tbChoferCisternaPK != null ? tbChoferCisternaPK.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof TbChoferCisterna)) {
            return false;
        }
        TbChoferCisterna other = (TbChoferCisterna) object;
        if ((this.tbChoferCisternaPK == null && other.tbChoferCisternaPK != null) || (this.tbChoferCisternaPK != null && !this.tbChoferCisternaPK.equals(other.tbChoferCisternaPK))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "comercial.entity.TbChoferCisterna[ tbChoferCisternaPK=" + tbChoferCisternaPK + " ]";
    }
    
}
