/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package to;

import java.util.Date;

/**
 *
 * @author USUARIO
 */
public class TO_ReclamosResoluciones {

    private Long idCorrReclamoResolucion;
    private int anio;
    private String fechaProceso;
    private String visto;
    private String consideracion;
    private String analisis;
    private String resolucion;

    public TO_ReclamosResoluciones() {
    }

    public Long getIdCorrReclamoResolucion() {
        return idCorrReclamoResolucion;
    }

    public void setIdCorrReclamoResolucion(Long idCorrReclamoResolucion) {
        this.idCorrReclamoResolucion = idCorrReclamoResolucion;
    }

    public int getAnio() {
        return anio;
    }

    public void setAnio(int anio) {
        this.anio = anio;
    }
    
    public String getFechaProceso() {
        return fechaProceso;
    }

//    public Date getFechaProceso() {
//        return fechaProceso;
//    }
//
//    public void setFechaProceso(Date fechaProceso) {
//        this.fechaProceso = fechaProceso;
//    }
    public void setFechaProceso(String fechaProceso) {    
        this.fechaProceso = fechaProceso;
    }

    public String getVisto() {
        return visto;
    }

    public void setVisto(String visto) {
        this.visto = visto;
    }

    public String getConsideracion() {
        return consideracion;
    }

    public void setConsideracion(String consideracion) {
        this.consideracion = consideracion;
    }

    public String getAnalisis() {
        return analisis;
    }

    public void setAnalisis(String analisis) {
        this.analisis = analisis;
    }

    public String getResolucion() {
        return resolucion;
    }

    public void setResolucion(String resolucion) {
        this.resolucion = resolucion;
    }
}
