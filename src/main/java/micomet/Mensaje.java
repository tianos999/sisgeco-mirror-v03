/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package micomet;

/**
 *
 * @author martin
 */
public class Mensaje {
    private int idProvincia;
    private int idDistrito;
    private String mensaje;

    public Mensaje(int idProvincia, int idDistrito, String mensaje) {
        this.idProvincia = idProvincia;
        this.idDistrito = idDistrito;
        this.mensaje = mensaje;
    }

    public int getIdDistrito() {
        return idDistrito;
    }

    public int getIdProvincia() {
        return idProvincia;
    }

    public String getMensaje() {
        return mensaje;
    }

    public void setMensaje(String mensaje) {
        this.mensaje = mensaje;
    }  
}
