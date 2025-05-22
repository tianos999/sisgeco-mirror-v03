/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package to;

import java.io.Serializable;

/**
 *
 * @author EPS GRAU
 */
public class TO_InspeccionUnd implements Serializable {

    private Long idCorrUsuarioPotenciaUnd;
    private Long idCorrUsuarioPotencialInspeccionado;
    private String nombreComercial;
    private String ciiu;
    private String fechaInspeccion;
    private String fechaRegistro;

    public TO_InspeccionUnd() {
    }

    public Long getIdCorrUsuarioPotenciaUnd() {
        return idCorrUsuarioPotenciaUnd;
    }

    public void setIdCorrUsuarioPotenciaUnd(Long idCorrUsuarioPotenciaUnd) {
        this.idCorrUsuarioPotenciaUnd = idCorrUsuarioPotenciaUnd;
    }
    
    public Long getIdCorrUsuarioPotencialInspeccionado() {
        return idCorrUsuarioPotencialInspeccionado;
    }

    public void setIdCorrUsuarioPotencialInspeccionado(Long idCorrUsuarioPotencialInspeccionado) {
        this.idCorrUsuarioPotencialInspeccionado = idCorrUsuarioPotencialInspeccionado;
    }

    public String getNombreComercial() {
        return nombreComercial;
    }

    public void setNombreComercial(String nombreComercial) {
        this.nombreComercial = nombreComercial;
    }

    public String getCiiu() {
        return ciiu;
    }

    public void setCiiu(String ciiu) {
        this.ciiu = ciiu;
    }

    public String getFechaInspeccion() {
        return fechaInspeccion;
    }

    public void setFechaInspeccion(String fechaInspeccion) {
        this.fechaInspeccion = fechaInspeccion;
    }

    public String getFechaRegistro() {
        return fechaRegistro;
    }

    public void setFechaRegistro(String fechaRegistro) {
        this.fechaRegistro = fechaRegistro;
    }

    

}
