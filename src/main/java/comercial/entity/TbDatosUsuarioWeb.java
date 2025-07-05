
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
import jakarta.persistence.NamedQueries;
import jakarta.persistence.NamedQuery;
import jakarta.persistence.Table;
import javax.xml.bind.annotation.XmlRootElement;

/**
 *
 * @author papu
 */
@Entity
@Table(name = "tb_datos_usuario_web")
@XmlRootElement
@NamedQueries({
    @NamedQuery(name = "TbDatosUsuarioWeb.findAll", query = "SELECT t FROM TbDatosUsuarioWeb t")})
public class TbDatosUsuarioWeb implements Serializable {

    private static final long serialVersionUID = 1L;
    @Id
    @Basic(optional = false)
    @Column(name = "num_inscripcion")
    private Long numInscripcion;
    @Column(name = "dni")
    private String dni;
    @Column(name = "nombres")
    private String nombres;
    @Column(name = "condicion")
    private Integer condicion;
    @Column(name = "condicion_descripcion")
    private String condicionDescripcion;
    @Column(name = "telefono")
    private String telefono;
    @Column(name = "celular")
    private String celular;
    @Column(name = "email")
    private String email;
    @Column(name="fecha_registro")
    private Date fechaRegistro;

    public TbDatosUsuarioWeb() {
    }

    public TbDatosUsuarioWeb(Long numInscripcion) {
        this.numInscripcion = numInscripcion;
    }

    public Long getNumInscripcion() {
        return numInscripcion;
    }

    public void setNumInscripcion(Long numInscripcion) {
        this.numInscripcion = numInscripcion;
    }

    public String getDni() {
        return dni;
    }

    public void setDni(String dni) {
        this.dni = dni;
    }

    public String getNombres() {
        return nombres;
    }

    public void setNombres(String nombres) {
        this.nombres = nombres;
    }

    public Integer getCondicion() {
        return condicion;
    }

    public void setCondicion(Integer condicion) {
        this.condicion = condicion;
    }

    public String getCondicionDescripcion() {
        return condicionDescripcion;
    }

    public void setCondicionDescripcion(String condicionDescripcion) {
        this.condicionDescripcion = condicionDescripcion;
    }

    public String getTelefono() {
        return telefono;
    }

    public void setTelefono(String telefono) {
        this.telefono = telefono;
    }

    public String getCelular() {
        return celular;
    }

    public void setCelular(String celular) {
        this.celular = celular;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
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
        hash += (numInscripcion != null ? numInscripcion.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof TbDatosUsuarioWeb)) {
            return false;
        }
        TbDatosUsuarioWeb other = (TbDatosUsuarioWeb) object;
        if ((this.numInscripcion == null && other.numInscripcion != null) || (this.numInscripcion != null && !this.numInscripcion.equals(other.numInscripcion))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "TbDatosUsuarioWeb{" + "numInscripcion=" + numInscripcion + ", dni=" + dni + ", nombres=" + nombres + ", condicion=" + condicion + ", condicionDescripcion=" + condicionDescripcion + ", telefono=" + telefono + ", celular=" + celular + ", email=" + email + '}';
    }
    
    
}
