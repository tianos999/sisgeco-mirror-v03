/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package alertas.to;

import java.io.Serializable;

/**
 *
 * @author christian
 */
public class TO_NotificacionBusqueda implements Serializable{
    private Long id;
    private String id_usuario_origen;
    private String id_usuario_destino;

    public TO_NotificacionBusqueda() {
    }

    public TO_NotificacionBusqueda(Long id, String id_usuario_origen, String id_usuario_destino) {
        this.id = id;
        this.id_usuario_origen = id_usuario_origen;
        this.id_usuario_destino = id_usuario_destino;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getId_usuario_destino() {
        return id_usuario_destino;
    }

    public void setId_usuario_destino(String id_usuario_destino) {
        this.id_usuario_destino = id_usuario_destino;
    }

    public String getId_usuario_origen() {
        return id_usuario_origen;
    }

    public void setId_usuario_origen(String id_usuario_origen) {
        this.id_usuario_origen = id_usuario_origen;
    }
    
    
}
