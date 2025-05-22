/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */

package pojo;

import java.io.Serializable;
import java.util.Date;

/**
 *
 * @author Vanessa Velarde Silva
 */
public class TbResultadoErrores implements Serializable{

    public TbResultadoErrores() {
        
    }

    public TbResultadoErrores(int idAccion, int numInscripcion, Date fechaRegistro, String cod_clasificacion_accion, String cod_tipo_accion, String error, String id_usuario) {
        this.idAccion = idAccion;
        this.numInscripcion = numInscripcion;
        this.fechaRegistro = fechaRegistro;
        this.cod_clasificacion_accion = cod_clasificacion_accion;
        this.cod_tipo_accion = cod_tipo_accion;
        this.error = error;
        this.id_usuario = id_usuario;
    }
    
    public String getCod_clasificacion_accion() {
        return cod_clasificacion_accion;
    }

    public void setCod_clasificacion_accion(String cod_clasificacion_accion) {
        this.cod_clasificacion_accion = cod_clasificacion_accion;
    }

    public String getCod_tipo_accion() {
        return cod_tipo_accion;
    }

    public void setCod_tipo_accion(String cod_tipo_accion) {
        this.cod_tipo_accion = cod_tipo_accion;
    }

    public String getError() {
        return error;
    }

    public void setError(String error) {
        this.error = error;
    }

    public int getIdAccion() {
        return idAccion;
    }

    public void setIdAccion(int idAccion) {
        this.idAccion = idAccion;
    }

    public String getId_usuario() {
        return id_usuario;
    }

    public void setId_usuario(String id_usuario) {
        this.id_usuario = id_usuario;
    }

    public int getNumInscripcion() {
        return numInscripcion;
    }

    public void setNumInscripcion(int numInscripcion) {
        this.numInscripcion = numInscripcion;
    }

    public Date getFechaRegistro() {
        return fechaRegistro;
    }

    public void setFechaRegistro(Date fechaRegistro) {
        this.fechaRegistro = fechaRegistro;
    }
    
    
    private int idAccion;
    private int numInscripcion;
    private Date fechaRegistro;
    private String cod_clasificacion_accion;
    private String cod_tipo_accion;
    private String error;
    private String id_usuario;

}
