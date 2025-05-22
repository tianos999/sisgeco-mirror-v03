/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package alertas.entity;

/**
 *
 * @author christian
 */
public class TbNotificacionSistema {
    private Long id;
    private String notificacionMensaje;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getNotificacionMensaje() {
        return notificacionMensaje;
    }

    public void setNotificacionMensaje(String notificacionMensaje) {
        this.notificacionMensaje = notificacionMensaje;
    }

    public TbNotificacionSistema(Long id, String notificacionMensaje) {
        this.id = id;
        this.notificacionMensaje = notificacionMensaje;
    }
}
