/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package to;

import java.io.Serializable;

/**
 *
 * @author christian
 */
public class TO_OficioRemisionParametros implements Serializable{
    
    private String nombrePdteTrass;
    private String profesionPdteTrass;
    private Boolean esEncargadoPdteTrass;
    private String direccionSunass;
    private String asuntoOficio;
    private String referenciaOficio;
    private String cabeceraOficio;
    private String cuerpoOficio;

    public String getDireccionSunass() {
        return direccionSunass;
    }

    public void setDireccionSunass(String direccionSunass) {
        this.direccionSunass = direccionSunass;
    }

    public Boolean getEsEncargadoPdteTrass() {
        return esEncargadoPdteTrass;
    }

    public void setEsEncargadoPdteTrass(Boolean esEncargadoPdteTrass) {
        this.esEncargadoPdteTrass = esEncargadoPdteTrass;
    }

    public String getNombrePdteTrass() {
        return nombrePdteTrass;
    }

    public void setNombrePdteTrass(String nombrePdteTrass) {
        this.nombrePdteTrass = nombrePdteTrass;
    }

    public String getProfesionPdteTrass() {
        return profesionPdteTrass;
    }

    public void setProfesionPdteTrass(String profesionPdteTrass) {
        this.profesionPdteTrass = profesionPdteTrass;
    }

    public String getAsuntoOficio() {
        return asuntoOficio;
    }

    public void setAsuntoOficio(String asuntoOficio) {
        this.asuntoOficio = asuntoOficio;
    }

    public String getCabeceraOficio() {
        return cabeceraOficio;
    }

    public void setCabeceraOficio(String cabeceraOficio) {
        this.cabeceraOficio = cabeceraOficio;
    }

    public String getReferenciaOficio() {
        return referenciaOficio;
    }

    public void setReferenciaOficio(String referenciaOficio) {
        this.referenciaOficio = referenciaOficio;
    }

    public String getCuerpoOficio() {
        return cuerpoOficio;
    }

    public void setCuerpoOficio(String cuerpoOficio) {
        this.cuerpoOficio = cuerpoOficio;
    }
    
}
