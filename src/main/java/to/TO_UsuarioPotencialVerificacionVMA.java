/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package to;

import java.io.Serializable;
import java.util.Date;
import java.util.List;

/**
 *
 * @author EYLER CRUZ
 */
public class TO_UsuarioPotencialVerificacionVMA implements Serializable {

    private Long idCorrUsuarioPotencialVMA;
    private Long numInscripcion;
    private String titular;
    private String direccion;
    private Integer idCategoria;
    private String descCategoria;
    private String nombreComercial;
    private Integer idEstadoUsuarioVma;
    private String descEstadoUsuarioVma;
    private String codCiiu;
    private String descCiiu;
    List<TO_Desague_Industrial_Inspeccion> listaTODesagueIndustrialInspeccion;
    TO_Desague_Industrial_Inspeccion ultimaInspeccionDesagueIndustrialTO;
    private Boolean excedeAnexo1;
    private Boolean excedeAnexo2;
    private Date fechaNotificado;

    public TO_UsuarioPotencialVerificacionVMA() {
    }

    public Long getIdCorrUsuarioPotencialVMA() {
        return idCorrUsuarioPotencialVMA;
    }

    public void setIdCorrUsuarioPotencialVMA(Long idCorrUsuarioPotencialVMA) {
        this.idCorrUsuarioPotencialVMA = idCorrUsuarioPotencialVMA;
    }

    public Long getNumInscripcion() {
        return numInscripcion;
    }

    public void setNumInscripcion(Long numInscripcion) {
        this.numInscripcion = numInscripcion;
    }

    public String getTitular() {
        return titular;
    }

    public void setTitular(String titular) {
        this.titular = titular;
    }

    public String getDireccion() {
        return direccion;
    }

    public void setDireccion(String direccion) {
        this.direccion = direccion;
    }

    public Integer getIdCategoria() {
        return idCategoria;
    }

    public void setIdCategoria(Integer idCategoria) {
        this.idCategoria = idCategoria;
    }

    public String getDescCategoria() {
        return descCategoria;
    }

    public void setDescCategoria(String descCategoria) {
        this.descCategoria = descCategoria;
    }

    public String getNombreComercial() {
        return nombreComercial;
    }

    public void setNombreComercial(String nombreComercial) {
        this.nombreComercial = nombreComercial;
    }

    public Integer getIdEstadoUsuarioVma() {
        return idEstadoUsuarioVma;
    }

    public void setIdEstadoUsuarioVma(Integer idEstadoUsuarioVma) {
        this.idEstadoUsuarioVma = idEstadoUsuarioVma;
    }

    public String getDescEstadoUsuarioVma() {
        return descEstadoUsuarioVma;
    }

    public void setDescEstadoUsuarioVma(String descEstadoUsuarioVma) {
        this.descEstadoUsuarioVma = descEstadoUsuarioVma;
    }

    public String getCodCiiu() {
        return codCiiu;
    }

    public void setCodCiiu(String codCiiu) {
        this.codCiiu = codCiiu;
    }

    public String getDescCiiu() {
        return descCiiu;
    }

    public void setDescCiiu(String descCiiu) {
        this.descCiiu = descCiiu;
    }

    public Boolean getExcedeAnexo1() {
        return excedeAnexo1;
    }

    public void setExcedeAnexo1(Boolean excedeAnexo1) {
        this.excedeAnexo1 = excedeAnexo1;
    }

    public Boolean getExcedeAnexo2() {
        return excedeAnexo2;
    }

    public void setExcedeAnexo2(Boolean excedeAnexo2) {
        this.excedeAnexo2 = excedeAnexo2;
    }
    
    

    public List<TO_Desague_Industrial_Inspeccion> getListaTODesagueIndustrialInspeccion() {
        return listaTODesagueIndustrialInspeccion;
    }

    public void setListaTODesagueIndustrialInspeccion(List<TO_Desague_Industrial_Inspeccion> listaTODesagueIndustrialInspeccion) {
        this.listaTODesagueIndustrialInspeccion = listaTODesagueIndustrialInspeccion;
    }

    public TO_Desague_Industrial_Inspeccion getUltimaInspeccionDesagueIndustrialTO() {
        return ultimaInspeccionDesagueIndustrialTO;
    }

    public void setUltimaInspeccionDesagueIndustrialTO(TO_Desague_Industrial_Inspeccion ultimaInspeccionDesagueIndustrialTO) {
        this.ultimaInspeccionDesagueIndustrialTO = ultimaInspeccionDesagueIndustrialTO;
    }

    public Date getFechaNotificado() {
        return fechaNotificado;
    }

    public void setFechaNotificado(Date fechaNotificado) {
        this.fechaNotificado = fechaNotificado;
    }

}
