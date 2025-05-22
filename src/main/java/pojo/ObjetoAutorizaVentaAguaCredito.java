/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package pojo;

/**
 *
 * @author root
 */
public class ObjetoAutorizaVentaAguaCredito {

    private long numInscripcion;
    private boolean autorizado;
    private Integer volumenMinimo;
    private Integer volumenMaximo;
    private String idUsuarioAutorizacion;
    private String observaciones;

    public ObjetoAutorizaVentaAguaCredito() {
    }

    public boolean isAutorizado() {
        return autorizado;
    }

    public void setAutorizado(boolean autorizado) {
        this.autorizado = autorizado;
    }

    public String getIdUsuarioAutorizacion() {
        return idUsuarioAutorizacion;
    }

    public void setIdUsuarioAutorizacion(String idUsuarioAutorizacion) {
        this.idUsuarioAutorizacion = idUsuarioAutorizacion;
    }

    public long getNumInscripcion() {
        return numInscripcion;
    }

    public void setNumInscripcion(long numInscripcion) {
        this.numInscripcion = numInscripcion;
    }

    public Integer getVolumenMaximo() {
        return volumenMaximo;
    }

    public void setVolumenMaximo(Integer volumenMaximo) {
        this.volumenMaximo = volumenMaximo;
    }

    public Integer getVolumenMinimo() {
        return volumenMinimo;
    }

    public void setVolumenMinimo(Integer volumenMinimo) {
        this.volumenMinimo = volumenMinimo;
    }

    public void setObservaciones(String observaciones) {
        this.observaciones = observaciones;
    }

    public String getObservaciones() {
        return observaciones;
    }
}
