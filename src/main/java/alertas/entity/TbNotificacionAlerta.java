/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package alertas.entity;

/**
 *
 * @author martin
 */
public class TbNotificacionAlerta {
    private String dni_usu_origen;
    private String dni_usu_destino;
    private String mensaje_usuario;
    private Integer nivel_alerta;

    public String getDni_usu_destino() {
        return dni_usu_destino;
    }

    public void setDni_usu_destino(String dni_usu_destino) {
        this.dni_usu_destino = dni_usu_destino;
    }

    public String getDni_usu_origen() {
        return dni_usu_origen;
    }

    public void setDni_usu_origen(String dni_usu_origen) {
        this.dni_usu_origen = dni_usu_origen;
    }

    public String getMensaje_usuario() {
        return mensaje_usuario;
    }

    public void setMensaje_usuario(String mensaje_usuario) {
        this.mensaje_usuario = mensaje_usuario;
    }

    public Integer getNivel_alerta() {
        return nivel_alerta;
    }

    public void setNivel_alerta(Integer nivel_alerta) {
        this.nivel_alerta = nivel_alerta;
    }

    public TbNotificacionAlerta() {
    }

    public TbNotificacionAlerta(String dni_usu_origen, String dni_usu_destino, String mensaje_usuario, Integer nivel_alerta) {
        this.dni_usu_origen = dni_usu_origen;
        this.dni_usu_destino = dni_usu_destino;
        this.mensaje_usuario = mensaje_usuario;
        this.nivel_alerta = nivel_alerta;
    }

    public TbNotificacionAlerta(String dni_usu_origen, String dni_usu_destino, String mensaje_usuario) {
        this.dni_usu_origen = dni_usu_origen;
        this.dni_usu_destino = dni_usu_destino;
        this.mensaje_usuario = mensaje_usuario;
    }
}