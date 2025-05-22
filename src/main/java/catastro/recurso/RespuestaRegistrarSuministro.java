/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package catastro.recurso;

/**
 *
 * @author pablojesus
 */
public class RespuestaRegistrarSuministro {

    private long numInscripcion;
    private Long numSolicitud;
    private String mensaje;

    public RespuestaRegistrarSuministro() {
    }

    public String getMensaje() {
        return mensaje;
    }

    public void setMensaje(String mensaje) {
        this.mensaje = mensaje;
    }

    public long getNumInscripcion() {
        return numInscripcion;
    }

    public void setNumInscripcion(long numInscripcion) {
        this.numInscripcion = numInscripcion;
    }

    public Long getNumSolicitud() {
        return numSolicitud;
    }

    public void setNumSolicitud(Long numSolicitud) {
        this.numSolicitud = numSolicitud;
    }
}
