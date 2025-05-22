/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package to;

import java.io.Serializable;
import java.util.List;

/**
 *
 * @author jacosta
 */
public class TO_UserSistema implements Serializable{
        
    private String idUsuario;
    private String nombre;
    private String apellidos;
    private String apellidoPaterno;
    private String apellidoMaterno;
    private String estado;
    private String zonal;
    private String tipoTrabajador;
    private String nombreCompletoUsuario;
    private int idProvinciaAcceso;
    private int idDistritoAcceso;
    private List<String> rolesUsuario;
    public TO_UserSistema() {
    }

    public String getApellidos() {
        return apellidos;
    }

    public void setApellidos(String apellidos) {
        this.apellidos = apellidos;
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

    public String getEstado() {
        return estado;
    }

    public void setEstado(String estado) {
        this.estado = estado;
    }

    public String getIdUsuario() {
        return idUsuario;
    }

    public void setIdUsuario(String idUsuario) {
        this.idUsuario = idUsuario;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getTipoTrabajador() {
        return tipoTrabajador;
    }

    public void setTipoTrabajador(String tipoTrabajador) {
        this.tipoTrabajador = tipoTrabajador;
    }

    public String getZonal() {
        return zonal;
    }

    public void setZonal(String zonal) {
        this.zonal = zonal;
    }

    public String getNombreCompletoUsuario() {
        return nombreCompletoUsuario;
    }

    public void setNombreCompletoUsuario(String nombreCompletoUsuario) {
        this.nombreCompletoUsuario = nombreCompletoUsuario;
    }

    public List<String> getRolesUsuario() {
        return rolesUsuario;
    }

    public void setRolesUsuario(List<String> rolesUsuario) {
        this.rolesUsuario = rolesUsuario;
    }

    public int getIdProvinciaAcceso() {
        return idProvinciaAcceso;
    }

    public void setIdProvinciaAcceso(int idProvinciaAcceso) {
        this.idProvinciaAcceso = idProvinciaAcceso;
    }

    public int getIdDistritoAcceso() {
        return idDistritoAcceso;
    }

    public void setIdDistritoAcceso(int idDistritoAcceso) {
        this.idDistritoAcceso = idDistritoAcceso;
    }
    
}
