/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package sisgeco.seguridad.to;

import java.io.Serializable;
/**
 *
 * @author pablojesus
 */
public class TO_Respuesta implements Serializable{

    public static final int EXITO = 1;
    public static final int FRACASO = 2;
    public static final int ERROR_EXCEPCION = 3;
    /*
     */
    private int id;
    private String data;
    private String mensaje;

    public TO_Respuesta() {
    }

    public TO_Respuesta(int id, String data, String mensaje) {
        this.id = id;
        this.data = data;
        this.mensaje = mensaje;
    }

    public String getData() {
        return data;
    }

    public void setData(String data) {
        this.data = data;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getMensaje() {
        return mensaje;
    }

    public void setMensaje(String mensaje) {
        this.mensaje = mensaje;
    }

  
}
