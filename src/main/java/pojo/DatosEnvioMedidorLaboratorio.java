/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package pojo;

import java.io.Serializable;
import java.util.Date;

/**
 *
 * @author jacostap
 */
public class DatosEnvioMedidorLaboratorio implements Serializable{
    private String idMedidor;
    private String idMotivoEnvio;
    private String fechaCitacion;
    private Date horaCitacion;
    private String usuarioRegistro;
    private Integer lectura;
    
    public DatosEnvioMedidorLaboratorio() {
    }
    
    
    public String getIdMedidor() {
        return idMedidor;
    }

    public void setIdMedidor(String idMedidor) {
        this.idMedidor = idMedidor;
    }

    public String getIdMotivoEnvio() {
        return idMotivoEnvio;
    }

    public void setIdMotivoEnvio(String idMotivoEnvio) {
        this.idMotivoEnvio = idMotivoEnvio;
    }

    public String getFechaCitacion() {
        return fechaCitacion;
    }

    public void setFechaCitacion(String fechaCitacion) {
        this.fechaCitacion = fechaCitacion;
    }

    public Date getHoraCitacion() {
        return horaCitacion;
    }

    public void setHoraCitacion(Date horaCitacion) {
        this.horaCitacion = horaCitacion;
    }

    public String getUsuarioRegistro() {
        return usuarioRegistro;
    }

    public void setUsuarioRegistro(String usuarioRegistro) {
        this.usuarioRegistro = usuarioRegistro;
    }

    public Integer getLectura() {
        return lectura;
    }

    public void setLectura(Integer lectura) {
        this.lectura = lectura;
    }
}
