/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package sisgeco.seguridad.pojo;

import java.io.Serializable;

import sisgeco.seguridad.to.TO_ObjetoTipo;

/**
 *
 * @author cristina
 */
public class UsuarioPojo implements Serializable {
    
    private TO_ObjetoTipo tipoUsuario;
    private String idUsuario;
    private String nombres;
    private String apellidoPaterno;
    private String apellidoMaterno;
    private String entidad;
    private String teleFijo;
    private String teleCelular;
    private String email; 
    private String fechaCreacion;
    private String contrasena;
    private String idSupervisor;
    private String ipHostPermitido;
    private String nombreHostPermitido;
    private String idTipoService;
    private boolean habilitado;
    private String fechaBaja;

    public UsuarioPojo() {
    }

    public String getApellidoMaterno() {
        return apellidoMaterno;
    }

    public void setApellidoMaterno(String apellidoMaterno) {
        this.apellidoMaterno = apellidoMaterno;
    }

    public String getApellidoPaterno() {
        return apellidoPaterno;
    }

    public void setApellidoPaterno(String apellidoPaterno) {
        this.apellidoPaterno = apellidoPaterno;
    }

    public String getEntidad() {
        return entidad;
    }

    public void setEntidad(String entidad) {
        this.entidad = entidad;
    }

    public boolean isHabilitado() {
        return habilitado;
    }

    public void setHabilitado(boolean habilitado) {
        this.habilitado = habilitado;
    }

    public String getIdUsuario() {
        return idUsuario;
    }

    public void setIdUsuario(String idUsuario) {
        this.idUsuario = idUsuario;
    }

    public String getNombres() {
        return nombres;
    }

    public void setNombres(String nombres) {
        this.nombres = nombres;
    }

    public TO_ObjetoTipo getTipoUsuario() {
        return tipoUsuario;
    }

    public void setTipoUsuario(TO_ObjetoTipo tipoUsuario) {
        this.tipoUsuario = tipoUsuario;
    }

    public String getFechaCreacion() {
        return fechaCreacion;
    }

    public void setFechaCreacion(String fechaCreacion) {
        this.fechaCreacion = fechaCreacion;
    }

    public String getTeleCelular() {
        return teleCelular;
    }

    public void setTeleCelular(String teleCelular) {
        this.teleCelular = teleCelular;
    }

    public String getTeleFijo() {
        return teleFijo;
    }

    public void setTeleFijo(String teleFijo) {
        this.teleFijo = teleFijo;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }  

    public String getContrasena() {
        return contrasena;
    }

    public void setContrasena(String contrasena) {
        this.contrasena = contrasena;
    }

    public String getIdSupervisor() {
        return idSupervisor;
    }

    public void setIdSupervisor(String idSupervisor) {
        this.idSupervisor = idSupervisor;
    }

    public String getIpHostPermitido() {
        return ipHostPermitido;
    }

    public void setIpHostPermitido(String ipHostPermitido) {
        this.ipHostPermitido = ipHostPermitido;
    }

    public String getNombreHostPermitido() {
        return nombreHostPermitido;
    }

    public void setNombreHostPermitido(String nombreHostPermitido) {
        this.nombreHostPermitido = nombreHostPermitido;
    }        

    public String getIdTipoService() {
        return idTipoService;
    }

    public void setIdTipoService(String idTipoService) {
        this.idTipoService = idTipoService;
    }

    public String getFechaBaja() {
        return fechaBaja;
    }

    public void setFechaBaja(String fechaBaja) {
        this.fechaBaja = fechaBaja;
    }
    
    @Override
    public String toString() {
        return "UsuarioPojo{" + "tipoUsuario=" + tipoUsuario.toString() + ", idUsuario=" + idUsuario + ", nombres=" + nombres + ", apellidoPaterno=" + apellidoPaterno + ", apellidoMaterno=" + apellidoMaterno + ", entidad=" + entidad + ", teleFijo=" + teleFijo + ", teleCelular=" + teleCelular + ", email=" + email + ", fechaCreacion=" + fechaCreacion + ", contrasena=" + contrasena + ", habilitado=" + habilitado + ", idSupervisor=" + idSupervisor + '}';
    }
    
}
