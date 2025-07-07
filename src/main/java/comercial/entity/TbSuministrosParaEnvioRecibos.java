/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package comercial.entity;

import java.io.Serializable;
import java.util.Date;
import jakarta.persistence.Basic;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.NamedQueries;
import jakarta.persistence.NamedQuery;
import jakarta.persistence.OneToOne;
import jakarta.persistence.Table;
import jakarta.persistence.Temporal;
import jakarta.persistence.TemporalType;
import javax.xml.bind.annotation.XmlRootElement;

/**
 *
 * @author jacostap
 */
@Entity
@Table(name = "tb_suministros_para_envio_recibos")
@XmlRootElement
@NamedQueries({
    @NamedQuery(name = "TbSuministrosParaEnvioRecibos.findAll", query = "SELECT t FROM TbSuministrosParaEnvioRecibos t"),
    @NamedQuery(name = "TbSuministrosParaEnvioRecibos.findByNumInscripcion", query = "SELECT t FROM TbSuministrosParaEnvioRecibos t WHERE t.numInscripcion = :numInscripcion"),
    @NamedQuery(name = "TbSuministrosParaEnvioRecibos.findByTitularCorreoElectronico", query = "SELECT t FROM TbSuministrosParaEnvioRecibos t WHERE t.titularCorreoElectronico = :titularCorreoElectronico"),
    @NamedQuery(name = "TbSuministrosParaEnvioRecibos.findByCorreoElectronico", query = "SELECT t FROM TbSuministrosParaEnvioRecibos t WHERE t.correoElectronico = :correoElectronico"),
    @NamedQuery(name = "TbSuministrosParaEnvioRecibos.findByTelefonoTitularCorreoElectronico", query = "SELECT t FROM TbSuministrosParaEnvioRecibos t WHERE t.telefonoTitularCorreoElectronico = :telefonoTitularCorreoElectronico"),
    @NamedQuery(name = "TbSuministrosParaEnvioRecibos.findByFechaRegistro", query = "SELECT t FROM TbSuministrosParaEnvioRecibos t WHERE t.fechaRegistro = :fechaRegistro")})
public class TbSuministrosParaEnvioRecibos implements Serializable {

    private static final long serialVersionUID = 1L;
    @Id
    @Basic(optional = false)
    @Column(name = "num_inscripcion")
    private Long numInscripcion;
    @Basic(optional = false)
    @Column(name = "titular_correo_electronico")
    private String titularCorreoElectronico;
    @Basic(optional = false)
    @Column(name = "correo_electronico")
    private String correoElectronico;
    @Basic(optional = false)
    @Column(name = "telefono_titular_correo_electronico")
    private String telefonoTitularCorreoElectronico;
    @Basic(optional = false)
    @Column(name = "fecha_registro")
    @Temporal(TemporalType.DATE)
    private Date fechaRegistro;
    @Basic(optional = false)
    @Column(name = "es_trabajador_de_eps")
    private boolean esTrabajadorDeEps;
    @JoinColumn(name = "num_inscripcion", referencedColumnName = "num_inscripcion", insertable = false, updatable = false)
    @OneToOne(optional = false)
    private TbSuministro tbSuministro;

    public TbSuministrosParaEnvioRecibos() {
    }

    public TbSuministrosParaEnvioRecibos(Long numInscripcion) {
        this.numInscripcion = numInscripcion;
    }

    public TbSuministrosParaEnvioRecibos(Long numInscripcion, String titularCorreoElectronico, String correoElectronico, String telefonoTitularCorreoElectronico, Date fechaRegistro) {
        this.numInscripcion = numInscripcion;
        this.titularCorreoElectronico = titularCorreoElectronico;
        this.correoElectronico = correoElectronico;
        this.telefonoTitularCorreoElectronico = telefonoTitularCorreoElectronico;
        this.fechaRegistro = fechaRegistro;
    }

    public Long getNumInscripcion() {
        return numInscripcion;
    }

    public void setNumInscripcion(Long numInscripcion) {
        this.numInscripcion = numInscripcion;
    }

    public String getTitularCorreoElectronico() {
        return titularCorreoElectronico;
    }

    public void setTitularCorreoElectronico(String titularCorreoElectronico) {
        this.titularCorreoElectronico = titularCorreoElectronico;
    }

    public String getCorreoElectronico() {
        return correoElectronico;
    }

    public void setCorreoElectronico(String correoElectronico) {
        this.correoElectronico = correoElectronico;
    }

    public String getTelefonoTitularCorreoElectronico() {
        return telefonoTitularCorreoElectronico;
    }

    public void setTelefonoTitularCorreoElectronico(String telefonoTitularCorreoElectronico) {
        this.telefonoTitularCorreoElectronico = telefonoTitularCorreoElectronico;
    }

    public Date getFechaRegistro() {
        return fechaRegistro;
    }

    public void setFechaRegistro(Date fechaRegistro) {
        this.fechaRegistro = fechaRegistro;
    }
    
    public boolean getEsTrabajadorDeEps() {
        return esTrabajadorDeEps;
    }

    public void setEsTrabajadorDeEps(boolean esTrabajadorDeEps) {
        this.esTrabajadorDeEps = esTrabajadorDeEps;
    }
    
    public TbSuministro getTbSuministro() {
        return tbSuministro;
    }

    public void setTbSuministro(TbSuministro tbSuministro) {
        this.tbSuministro = tbSuministro;
    }

    @Override
    public int hashCode() {
        int hash = 0;
        hash += (numInscripcion != null ? numInscripcion.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof TbSuministrosParaEnvioRecibos)) {
            return false;
        }
        TbSuministrosParaEnvioRecibos other = (TbSuministrosParaEnvioRecibos) object;
        if ((this.numInscripcion == null && other.numInscripcion != null) || (this.numInscripcion != null && !this.numInscripcion.equals(other.numInscripcion))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "entidades.TbSuministrosParaEnvioRecibos[ numInscripcion=" + numInscripcion + " ]";
    }
    
}
