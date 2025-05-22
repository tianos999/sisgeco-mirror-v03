/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package to;

import java.util.Date;
import java.util.List;

/**
 *
 * @author cesar
 */
public class TO_TbSolicitudAplicacion {
    private Long numRecursoAplicacion;
    private Boolean promedioFlagEstablecer;
    private Integer promedioCantidad;
    private Integer promedioDuracion;
    private String contenido;
    List<TO_ReciboFacturacionParaSolicitudAplicacion> listaRecibosFacturacionParaSolicitudAplicacion;
    private String numResolucionSunass;
    private String anioResolucionSunass;
    private Date fechaHoraInicioAtencion;
    
    
    public TO_TbSolicitudAplicacion() {
    }

    public String getContenido() {
        return contenido;
    }

    public void setContenido(String contenido) {
        this.contenido = contenido;
    }

    public List<TO_ReciboFacturacionParaSolicitudAplicacion> getListaRecibosFacturacionParaSolicitudAplicacion() {
        return listaRecibosFacturacionParaSolicitudAplicacion;
    }

    public void setListaRecibosFacturacionParaSolicitudAplicacion(List<TO_ReciboFacturacionParaSolicitudAplicacion> listaRecibosFacturacionParaSolicitudAplicacion) {
        this.listaRecibosFacturacionParaSolicitudAplicacion = listaRecibosFacturacionParaSolicitudAplicacion;
    }
    
    public Long getNumRecursoAplicacion() {
        return numRecursoAplicacion;
    }

    public void setNumRecursoAplicacion(Long numRecursoAplicacion) {
        this.numRecursoAplicacion = numRecursoAplicacion;
    }

    public Integer getPromedioCantidad() {
        return promedioCantidad;
    }

    public void setPromedioCantidad(Integer promedioCantidad) {
        this.promedioCantidad = promedioCantidad;
    }

    public Integer getPromedioDuracion() {
        return promedioDuracion;
    }

    public void setPromedioDuracion(Integer promedioDuracion) {
        this.promedioDuracion = promedioDuracion;
    }

    public Boolean getPromedioFlagEstablecer() {
        return promedioFlagEstablecer;
    }

    public void setPromedioFlagEstablecer(Boolean promedioFlagEstablecer) {
        this.promedioFlagEstablecer = promedioFlagEstablecer;
    }

    public String getNumResolucionSunass() {
        return numResolucionSunass;
    }

    public void setNumResolucionSunass(String numResolucionSunass) {
        this.numResolucionSunass = numResolucionSunass;
    }

    public String getAnioResolucionSunass() {
        return anioResolucionSunass;
    }

    public void setAnioResolucionSunass(String anioResolucionSunass) {
        this.anioResolucionSunass = anioResolucionSunass;
    }

    public Date getFechaHoraInicioAtencion() {
        return fechaHoraInicioAtencion;
    }

    public void setFechaHoraInicioAtencion(Date fechaHoraInicioAtencion) {
        this.fechaHoraInicioAtencion = fechaHoraInicioAtencion;
    }
}
