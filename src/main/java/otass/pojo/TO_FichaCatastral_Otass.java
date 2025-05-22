/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package otass.pojo;

import java.io.Serializable;
import java.math.BigDecimal;
import java.util.Date;
import to.TO_FichaCatastralCliente;
import to.TO_FichaCatastralPredio;
import to.TO_FichaCatastralSuministro;
import to.TO_Medidor;

/**
 *
 * @author PK
 */
public class TO_FichaCatastral_Otass implements Serializable {
            
    // DATOS REGISTRO
    private Long idCorrFicha;    
    private String longitud;
    private String latitud;
    private String idPersona;
    private String nombreCompleto;
    private Long idProyectoOtass;
    private Long idProyectoOtassZonal;
    private Integer idActividad;
    private Integer idEstadoVisitaT;            
    private Date fechaRegistro;
    private String idTipoDocumentoResponsablePredioT;
    private String numDocumentoResponsablePredio;
    private String nombreCompletoResponsablePredio;
    private String numCelularResponsablePredio;
    private String emailResponsablePredio;
    private Boolean flagUsoQr;
    private String observacion;
    private short numVisita;
    

    
    // IDENTIFICACION 
    private Long numeroFicha;
    private Integer idProvincia;
    private Integer idDistrito;
    private Integer idSector;
    private Integer idManzana;
    private Integer lote;
    private Integer sublote;        
    private Integer idProvinciaNuevo;
    private Integer idDistritoNuevo;
    private Integer idSectorNuevo;
    private Integer idManzanaNuevo;
    private Integer loteNuevo;
    private Integer subloteNuevo;
    private Long numInscripcion;
    private String idTipoObservacionSuministroT;
    private Long numInscripcionNuevo;    
    
    /* DATOS NO NECESARIOS
    private Integer idSectorAgua;
    private Integer idSectorDesague;
    private Integer numRutaLectura;
    private Integer numSecuenciaLectura;
    private Integer numRutaReparto;
    private Integer numSecuenciaReparto;
    private Integer idCiclo;
    */    
    
    // DATOS COMPLEMENTARIOS
    private String idTipoDocumentoEntrevistadoT;
    private String numDocumentoEntrevistado;    
    private String nombresEntrevistado;
    private String apellidoPaternoEntrevistado;
    private String apellidoMaternoEntrevistado;
    private String idTipoResponsableEntrevistadoT;        
    private String observaciones;
    private String croquis;        
    
    private TO_FichaCatastralSuministro toSuministro;
    private TO_FichaCatastralPredio toPredio;
    private TO_FichaCatastralCliente toCliente;
    private TO_Medidor toMedidor;    

    public Long getIdCorrFicha() {
        return idCorrFicha;
    }

    public void setIdCorrFicha(Long idCorrFicha) {
        this.idCorrFicha = idCorrFicha;
    }

    public String getLongitud() {
        return longitud;
    }

    public void setLongitud(String longitud) {
        this.longitud = longitud;
    }

    public String getLatitud() {
        return latitud;
    }

    public void setLatitud(String latitud) {
        this.latitud = latitud;
    }

    public String getIdPersona() {
        return idPersona;
    }

    public void setIdPersona(String idPersona) {
        this.idPersona = idPersona;
    }

    public String getNombreCompleto() {
        return nombreCompleto;
    }

    public void setNombreCompleto(String nombreCompleto) {
        this.nombreCompleto = nombreCompleto;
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

    public Integer getIdActividad() {
        return idActividad;
    }

    public void setIdActividad(Integer idActividad) {
        this.idActividad = idActividad;
    }

    public Integer getIdEstadoVisitaT() {
        return idEstadoVisitaT;
    }

    public void setIdEstadoVisitaT(Integer idEstadoVisitaT) {
        this.idEstadoVisitaT = idEstadoVisitaT;
    }

    public Date getFechaRegistro() {
        return fechaRegistro;
    }

    public void setFechaRegistro(Date fechaRegistro) {
        this.fechaRegistro = fechaRegistro;
    }
    
    public Long getNumeroFicha() {
        return numeroFicha;
    }

    public void setNumeroFicha(Long numeroFicha) {
        this.numeroFicha = numeroFicha;
    }

    public Integer getIdProvincia() {
        return idProvincia;
    }

    public void setIdProvincia(Integer idProvincia) {
        this.idProvincia = idProvincia;
    }

    public Integer getIdDistrito() {
        return idDistrito;
    }

    public void setIdDistrito(Integer idDistrito) {
        this.idDistrito = idDistrito;
    }

    public Integer getIdSector() {
        return idSector;
    }

    public void setIdSector(Integer idSector) {
        this.idSector = idSector;
    }

    public Integer getIdManzana() {
        return idManzana;
    }

    public void setIdManzana(Integer idManzana) {
        this.idManzana = idManzana;
    }

    public Integer getLote() {
        return lote;
    }

    public void setLote(Integer lote) {
        this.lote = lote;
    }

    public Integer getSublote() {
        return sublote;
    }

    public void setSublote(Integer sublote) {
        this.sublote = sublote;
    }

    public Integer getIdProvinciaNuevo() {
        return idProvinciaNuevo;
    }

    public void setIdProvinciaNuevo(Integer idProvinciaNuevo) {
        this.idProvinciaNuevo = idProvinciaNuevo;
    }

    public Integer getIdDistritoNuevo() {
        return idDistritoNuevo;
    }

    public void setIdDistritoNuevo(Integer idDistritoNuevo) {
        this.idDistritoNuevo = idDistritoNuevo;
    }

    public Integer getIdSectorNuevo() {
        return idSectorNuevo;
    }

    public void setIdSectorNuevo(Integer idSectorNuevo) {
        this.idSectorNuevo = idSectorNuevo;
    }

    public Integer getIdManzanaNuevo() {
        return idManzanaNuevo;
    }

    public void setIdManzanaNuevo(Integer idManzanaNuevo) {
        this.idManzanaNuevo = idManzanaNuevo;
    }

    public Integer getLoteNuevo() {
        return loteNuevo;
    }

    public void setLoteNuevo(Integer loteNuevo) {
        this.loteNuevo = loteNuevo;
    }

    public Integer getSubloteNuevo() {
        return subloteNuevo;
    }

    public void setSubloteNuevo(Integer subloteNuevo) {
        this.subloteNuevo = subloteNuevo;
    }

    public Long getNumInscripcion() {
        return numInscripcion;
    }

    public void setNumInscripcion(Long numInscripcion) {
        this.numInscripcion = numInscripcion;
    }

    public String getIdTipoObservacionSuministroT() {
        return idTipoObservacionSuministroT;
    }

    public void setIdTipoObservacionSuministroT(String idTipoObservacionSuministroT) {
        this.idTipoObservacionSuministroT = idTipoObservacionSuministroT;
    }

    public Long getNumInscripcionNuevo() {
        return numInscripcionNuevo;
    }

    public void setNumInscripcionNuevo(Long numInscripcionNuevo) {
        this.numInscripcionNuevo = numInscripcionNuevo;
    }

    public String getIdTipoDocumentoEntrevistadoT() {
        return idTipoDocumentoEntrevistadoT;
    }

    public void setIdTipoDocumentoEntrevistadoT(String idTipoDocumentoEntrevistadoT) {
        this.idTipoDocumentoEntrevistadoT = idTipoDocumentoEntrevistadoT;
    }

    public String getNumDocumentoEntrevistado() {
        return numDocumentoEntrevistado;
    }

    public void setNumDocumentoEntrevistado(String numDocumentoEntrevistado) {
        this.numDocumentoEntrevistado = numDocumentoEntrevistado;
    }

    public String getNombresEntrevistado() {
        return nombresEntrevistado;
    }

    public void setNombresEntrevistado(String nombresEntrevistado) {
        this.nombresEntrevistado = nombresEntrevistado;
    }

    public String getApellidoPaternoEntrevistado() {
        return apellidoPaternoEntrevistado;
    }

    public void setApellidoPaternoEntrevistado(String apellidoPaternoEntrevistado) {
        this.apellidoPaternoEntrevistado = apellidoPaternoEntrevistado;
    }

    public String getApellidoMaternoEntrevistado() {
        return apellidoMaternoEntrevistado;
    }

    public void setApellidoMaternoEntrevistado(String apellidoMaternoEntrevistado) {
        this.apellidoMaternoEntrevistado = apellidoMaternoEntrevistado;
    }

    public String getIdTipoResponsableEntrevistadoT() {
        return idTipoResponsableEntrevistadoT;
    }

    public void setIdTipoResponsableEntrevistadoT(String idTipoResponsableEntrevistadoT) {
        this.idTipoResponsableEntrevistadoT = idTipoResponsableEntrevistadoT;
    }

    public TO_FichaCatastralSuministro getToSuministro() {
        return toSuministro;
    }

    public void setToSuministro(TO_FichaCatastralSuministro toSuministro) {
        this.toSuministro = toSuministro;
    }

    public TO_FichaCatastralPredio getToPredio() {
        return toPredio;
    }

    public void setToPredio(TO_FichaCatastralPredio toPredio) {
        this.toPredio = toPredio;
    }

    public TO_FichaCatastralCliente getToCliente() {
        return toCliente;
    }

    public void setToCliente(TO_FichaCatastralCliente toCliente) {
        this.toCliente = toCliente;
    }

    public TO_Medidor getToMedidor() {
        return toMedidor;
    }

    public void setToMedidor(TO_Medidor toMedidor) {
        this.toMedidor = toMedidor;
    }

    public String getObservaciones() {
        return observaciones;
    }

    public void setObservaciones(String observaciones) {
        this.observaciones = observaciones;
    }

    public String getCroquis() {
        return croquis;
    }

    public void setCroquis(String croquis) {
        this.croquis = croquis;
    }

   
}
