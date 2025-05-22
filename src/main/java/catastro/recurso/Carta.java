/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package catastro.recurso;

/**
 *
 * @author luico
 */
public class Carta {
    
    int num_solicitud;
    long num_inscripcion;
    String cod_catastral;
    String nombre;
    String direccion;
    String asunto;
    String msj1;
    String msj2;

    public Carta(int num_solicitud, int num_inscripcion, String cod_catastral, String nombre, String direccion, String asunto, String msj1, String msj2) {
        this.num_solicitud = num_solicitud;
        this.num_inscripcion = num_inscripcion;
        this.cod_catastral = cod_catastral;
        this.nombre = nombre;
        this.direccion = direccion;
        this.asunto = asunto;
        this.msj1 = msj1;
        this.msj2 = msj2;
    }

    public Carta() {
    }

    public String getAsunto() {
        return asunto;
    }

    public void setAsunto(String asunto) {
        this.asunto = asunto;
    }

    public String getCod_catastral() {
        return cod_catastral;
    }

    public void setCod_catastral(String cod_catastral) {
        this.cod_catastral = cod_catastral;
    }

    public String getDireccion() {
        return direccion;
    }

    public void setDireccion(String direccion) {
        this.direccion = direccion;
    }

    public String getMsj1() {
        return msj1;
    }

    public void setMsj1(String msj1) {
        this.msj1 = msj1;
    }

    public String getMsj2() {
        return msj2;
    }

    public void setMsj2(String msj2) {
        this.msj2 = msj2;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public long getNum_inscripcion() {
        return num_inscripcion;
    }

    public void setNum_inscripcion(int num_inscripcion) {
        this.num_inscripcion = num_inscripcion;
    }

    public int getNum_solicitud() {
        return num_solicitud;
    }

    public void setNum_solicitud(int num_solicitud) {
        this.num_solicitud = num_solicitud;
    }
    
    
    
    
}
