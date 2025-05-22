/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package alertas.to;

import java.io.Serializable;

/**
 *
 * @author pablojesus
 */
public class TO_NotidicacionAlerta_Usuario implements Serializable {

    private Long id;
    private String mensaje;

    public TO_NotidicacionAlerta_Usuario(Long id, String mensaje) {
        this.id = id;
        this.mensaje = mensaje;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Long getId() {
        return id;
    }

    public void setMensaje(String mensaje) {
        this.mensaje = mensaje;
    }

    public String getMensaje() {
        return mensaje;
    }
}
