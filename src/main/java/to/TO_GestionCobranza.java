/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package to;

import java.math.BigDecimal;
import java.math.BigInteger;


/**
 *
 * @author Roberto Carlos
 */
public class TO_GestionCobranza {
    
    BigInteger idGestionCobranza;
    String fechaRegistro;
    String desProvinciaDetalle;
    String desDistritoDetalle;
    String desCategoriaDetalle;
    Integer idSectorDetalle;    
    String idUsuarioGeneracion;
    String nombreUsuarioGeneracion;
    Integer totalSuministro;
    BigDecimal totalDeuda; 
    Boolean flagArchivo;    
    String nombreArchivo;

    public TO_GestionCobranza() {
    }

    public BigInteger getIdGestionCobranza() {
        return idGestionCobranza;
    }

    public void setIdGestionCobranza(BigInteger idGestionCobranza) {
        this.idGestionCobranza = idGestionCobranza;
    }
    
    public String getFechaRegistro() {
        return fechaRegistro;
    }

    public void setFechaRegistro(String fechaRegistro) {
        this.fechaRegistro = fechaRegistro;
    }

    public String getIdUsuarioGeneracion() {
        return idUsuarioGeneracion;
    }

    public void setIdUsuarioGeneracion(String idUsuarioGeneracion) {
        this.idUsuarioGeneracion = idUsuarioGeneracion;
    }

    public String getNombreUsuarioGeneracion() {
        return nombreUsuarioGeneracion;
    }

    public void setNombreUsuarioGeneracion(String nombreUsuarioGeneracion) {
        this.nombreUsuarioGeneracion = nombreUsuarioGeneracion;
    }

    public Integer getTotalSuministro() {
        return totalSuministro;
    }

    public void setTotalSuministro(Integer totalSuministro) {
        this.totalSuministro = totalSuministro;
    }

    public BigDecimal getTotalDeuda() {
        return totalDeuda;
    }

    public void setTotalDeuda(BigDecimal totalDeuda) {
        this.totalDeuda = totalDeuda;
    }
    
    public String getDesProvinciaDetalle() {
        return desProvinciaDetalle;
    }

    public void setDesProvinciaDetalle(String desProvinciaDetalle) {
        this.desProvinciaDetalle = desProvinciaDetalle;
    }

    public String getDesDistritoDetalle() {
        return desDistritoDetalle;
    }

    public void setDesDistritoDetalle(String desDistritoDetalle) {
        this.desDistritoDetalle = desDistritoDetalle;
    }

    public String getDesCategoriaDetalle() {
        return desCategoriaDetalle;
    }

    public void setDesCategoriaDetalle(String desCategoriaDetalle) {
        this.desCategoriaDetalle = desCategoriaDetalle;
    }

    public Integer getIdSectorDetalle() {
        return idSectorDetalle;
    }

    public void setIdSectorDetalle(Integer idSectorDetalle) {
        this.idSectorDetalle = idSectorDetalle;
    }

    public Boolean getFlagArchivo() {
        return flagArchivo;
    }

    public void setFlagArchivo(Boolean flagArchivo) {
        this.flagArchivo = flagArchivo;
    }

    public String getNombreArchivo() {
        return nombreArchivo;
    }

    public void setNombreArchivo(String nombreArchivo) {
        this.nombreArchivo = nombreArchivo;
    }    
}
