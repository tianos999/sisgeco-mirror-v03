/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package to;

import java.io.Serializable;
import java.util.List;
import otass.entity.TbProyectoOtassActividad;

public class TO_UsuarioLogueadoOtass implements Serializable{
        
    private String idUsuario;
    private String nombre;
    private String apellidoPaterno;
    private String apellidoMaterno;
    private String nombreCompletoUsuario;
    private Integer idTipoPersonalT;    
    private String desTipoPersonalT;    
    private Long idProyectoOtass;
    private Long idProyectoOtassZonal;
    private Integer idProvinciaProyectoOtassZonal;
    private String desProvinciaProyectoOtassZonal;
    private Integer idDistritoProyectoOtassZonal;
    private String desDistritoProyectoOtassZonal;    
    private String nombreProyectoOtass;    
    private String imagenInicial;    
    private Integer numEdicionesPermitidas;    
    private List<TbProyectoOtassActividad> listaTbProyectoOtassActividad;
    private List<TO_ObjetoTipo> listaActividades;
    private List<TO_ObjetoTipo> listaEstadoVisita;
    private List<TO_ObjetoTipo> listaAccionSugeridaRealizar;
    private List<TO_ObjetoTipo> listaRespuestaSuministroTieneAgua;
    private List<TO_ObjetoTipo> listaTipoDocumento;
    
    
    public TO_UsuarioLogueadoOtass() {
    }

    public String getIdUsuario() {
        return idUsuario;
    }

    public void setIdUsuario(String idUsuario) {
        this.idUsuario = idUsuario;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getApellidoPaterno() {
        return apellidoPaterno;
    }

    public void setApellidoPaterno(String apellidoPaterno) {
        this.apellidoPaterno = apellidoPaterno;
    }

    public String getApellidoMaterno() {
        return apellidoMaterno;
    }

    public void setApellidoMaterno(String apellidoMaterno) {
        this.apellidoMaterno = apellidoMaterno;
    }

    public String getNombreCompletoUsuario() {
        return nombreCompletoUsuario;
    }

    public void setNombreCompletoUsuario(String nombreCompletoUsuario) {
        this.nombreCompletoUsuario = nombreCompletoUsuario;
    }

    public Integer getIdTipoPersonalT() {
        return idTipoPersonalT;
    }

    public void setIdTipoPersonalT(Integer idTipoPersonalT) {
        this.idTipoPersonalT = idTipoPersonalT;
    }

    public String getDesTipoPersonalT() {
        return desTipoPersonalT;
    }

    public void setDesTipoPersonalT(String desTipoPersonalT) {
        this.desTipoPersonalT = desTipoPersonalT;
    }

    public Long getIdProyectoOtass() {
        return idProyectoOtass;
    }

    public void setIdProyectoOtass(Long idProyectoOtass) {
        this.idProyectoOtass = idProyectoOtass;
    }

    public Long getIdProyectoOtassZonal() {
        return idProyectoOtassZonal;
    }

    public void setIdProyectoOtassZonal(Long idProyectoOtassZonal) {
        this.idProyectoOtassZonal = idProyectoOtassZonal;
    }
    
    public Integer getIdProvinciaProyectoOtassZonal() {
        return idProvinciaProyectoOtassZonal;
    }

    public void setIdProvinciaProyectoOtassZonal(Integer idProvinciaProyectoOtassZonal) {
        this.idProvinciaProyectoOtassZonal = idProvinciaProyectoOtassZonal;
    }

    public Integer getIdDistritoProyectoOtassZonal() {
        return idDistritoProyectoOtassZonal;
    }

    public void setIdDistritoProyectoOtassZonal(Integer idDistritoProyectoOtassZonal) {
        this.idDistritoProyectoOtassZonal = idDistritoProyectoOtassZonal;
    }

    public String getNombreProyectoOtass() {
        return nombreProyectoOtass;
    }

    public void setNombreProyectoOtass(String nombreProyectoOtass) {
        this.nombreProyectoOtass = nombreProyectoOtass;
    }

    public String getImagenInicial() {
        return imagenInicial;
    }

    public void setImagenInicial(String imagenInicial) {
        this.imagenInicial = imagenInicial;
    }

    public Integer getNumEdicionesPermitidas() {
            return numEdicionesPermitidas;
    }

    public void setNumEdicionesPermitidas(Integer numEdicionesPermitidas) {
        this.numEdicionesPermitidas = numEdicionesPermitidas;
    }
    
    public String getDesProvinciaProyectoOtassZonal() {
        return desProvinciaProyectoOtassZonal;
    }

    public void setDesProvinciaProyectoOtassZonal(String desProvinciaProyectoOtassZonal) {
        this.desProvinciaProyectoOtassZonal = desProvinciaProyectoOtassZonal;
    }

    public String getDesDistritoProyectoOtassZonal() {
        return desDistritoProyectoOtassZonal;
    }

    public void setDesDistritoProyectoOtassZonal(String desDistritoProyectoOtassZonal) {
        this.desDistritoProyectoOtassZonal = desDistritoProyectoOtassZonal;
    }

    public List<TbProyectoOtassActividad> getListaTbProyectoOtassActividad() {
        return listaTbProyectoOtassActividad;
    }

    public void setListaTbProyectoOtassActividad(List<TbProyectoOtassActividad> listaTbProyectoOtassActividad) {
        this.listaTbProyectoOtassActividad = listaTbProyectoOtassActividad;
    }

    public List<TO_ObjetoTipo> getListaActividades() {
        return listaActividades;
    }

    public void setListaActividades(List<TO_ObjetoTipo> listaActividades) {
        this.listaActividades = listaActividades;
    }

    public List<TO_ObjetoTipo> getListaEstadoVisita() {
        return listaEstadoVisita;
    }

    public void setListaEstadoVisita(List<TO_ObjetoTipo> listaEstadoVisita) {
        this.listaEstadoVisita = listaEstadoVisita;
    }

    public List<TO_ObjetoTipo> getListaAccionSugeridaRealizar() {
        return listaAccionSugeridaRealizar;
    }

    public void setListaAccionSugeridaRealizar(List<TO_ObjetoTipo> listaAccionSugeridaRealizar) {
        this.listaAccionSugeridaRealizar = listaAccionSugeridaRealizar;
    }

    public List<TO_ObjetoTipo> getListaRespuestaSuministroTieneAgua() {
        return listaRespuestaSuministroTieneAgua;
    }

    public void setListaRespuestaSuministroTieneAgua(List<TO_ObjetoTipo> listaRespuestaSuministroTieneAgua) {
        this.listaRespuestaSuministroTieneAgua = listaRespuestaSuministroTieneAgua;
    }

    public List<TO_ObjetoTipo> getListaTipoDocumento() {
        return listaTipoDocumento;
    }

    public void setListaTipoDocumento(List<TO_ObjetoTipo> listaTipoDocumento) {
        this.listaTipoDocumento = listaTipoDocumento;
    }
}
