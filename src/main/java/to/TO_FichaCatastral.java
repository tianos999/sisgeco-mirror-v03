/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package to;

import java.io.Serializable;
import java.math.BigDecimal;

/**
 *
 * @author root
 */
public class TO_FichaCatastral implements Serializable {
    
    private Long idCorrFicha;    
    private BigDecimal latitud;
    private BigDecimal longitud;
    private String fechaEncuesta;
    private String descEstado;
    private String encuestador;
    private String supervisor;
    private String operador;
    private String fechaRegistro;
    // IDENTIFICACION    
    private Long numeroFicha;
    private Integer idProvincia;
    private Integer idDistrito;
    private Integer idSector;
    private Integer idManzana;
    private Integer lote;
    private Integer sublote;    
    private String idEncuestador;
    private String idSupervisor;    
    private Integer idProvinciaNuevo;
    private Integer idDistritoNuevo;
    private Integer idSectorNuevo;
    private Integer idManzanaNuevo;
    private Integer loteNuevo;
    private Integer subloteNuevo;
    private Long numInscripcion;
    private String idTipoObservacionT;            
    private Long numInscripcionNuevo;
    private String fechaSupervision;
    
    private Integer idSectorAgua;
    private Integer idSectorDesague;
    private Integer numRutaLectura;
    private Integer numSecuenciaLectura;
    private Integer numRutaReparto;    
    private Integer idCiclo;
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

    public Long getNumInscripcion() {
        return numInscripcion;
    }

    public void setNumInscripcion(Long numInscripcion) {
        this.numInscripcion = numInscripcion;
    }

    public String getDescEstado() {
        return descEstado;
    }

    public void setDescEstado(String descEstado) {
        this.descEstado = descEstado;
    }

    public String getEncuestador() {
        return encuestador;
    }

    public void setEncuestador(String encuestador) {
        this.encuestador = encuestador;
    }

    public String getSupervisor() {
        return supervisor;
    }

    public void setSupervisor(String supervisor) {
        this.supervisor = supervisor;
    }

    public String getOperador() {
        return operador;
    }

    public void setOperador(String operador) {
        this.operador = operador;
    }

    public String getFechaRegistro() {
        return fechaRegistro;
    }

    public void setFechaRegistro(String fechaRegistro) {
        this.fechaRegistro = fechaRegistro;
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

    public String getFechaEncuesta() {
        return fechaEncuesta;
    }

    public void setFechaEncuesta(String fechaEncuesta) {
        this.fechaEncuesta = fechaEncuesta;
    }

    public String getIdEncuestador() {
        return idEncuestador;
    }

    public void setIdEncuestador(String idEncuestador) {
        this.idEncuestador = idEncuestador;
    }

    public String getIdSupervisor() {
        return idSupervisor;
    }

    public void setIdSupervisor(String idSupervisor) {
        this.idSupervisor = idSupervisor;
    }

    public String getObservaciones() {
        return observaciones;
    }

    public void setObservaciones(String observaciones) {
        this.observaciones = observaciones;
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

    public String getCroquis() {
        return croquis;
    }

    public void setCroquis(String croquis) {
        this.croquis = croquis;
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

    public String getFechaSupervision() {
        return fechaSupervision;
    }

    public void setFechaSupervision(String fechaSupervision) {
        this.fechaSupervision = fechaSupervision;
    }

    public Integer getIdSectorAgua() {
        return idSectorAgua;
    }

    public void setIdSectorAgua(Integer idSectorAgua) {
        this.idSectorAgua = idSectorAgua;
    }

    public Integer getIdSectorDesague() {
        return idSectorDesague;
    }

    public void setIdSectorDesague(Integer idSectorDesague) {
        this.idSectorDesague = idSectorDesague;
    }

    public Integer getNumRutaLectura() {
        return numRutaLectura;
    }

    public void setNumRutaLectura(Integer numRutaLectura) {
        this.numRutaLectura = numRutaLectura;
    }

    public Integer getNumSecuenciaLectura() {
        return numSecuenciaLectura;
    }

    public void setNumSecuenciaLectura(Integer numSecuenciaLectura) {
        this.numSecuenciaLectura = numSecuenciaLectura;
    }

    public Integer getNumRutaReparto() {
        return numRutaReparto;
    }

    public void setNumRutaReparto(Integer numRutaReparto) {
        this.numRutaReparto = numRutaReparto;
    }

    public Integer getIdCiclo() {
        return idCiclo;
    }

    public void setIdCiclo(Integer idCiclo) {
        this.idCiclo = idCiclo;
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

    public String getIdTipoResponsableEntrevistadoT() {
        return idTipoResponsableEntrevistadoT;
    }

    public void setIdTipoResponsableEntrevistadoT(String idTipoResponsableEntrevistadoT) {
        this.idTipoResponsableEntrevistadoT = idTipoResponsableEntrevistadoT;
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

    public String getIdTipoObservacionT() {
        return idTipoObservacionT;
    }

    public void setIdTipoObservacionT(String idTipoObservacionT) {
        this.idTipoObservacionT = idTipoObservacionT;
    }

    public Long getNumInscripcionNuevo() {
        return numInscripcionNuevo;
    }

    public void setNumInscripcionNuevo(Long numInscripcionNuevo) {
        this.numInscripcionNuevo = numInscripcionNuevo;
    }

    public Long getNumeroFicha() {
        return numeroFicha;
    }

    public void setNumeroFicha(Long numeroFicha) {
        this.numeroFicha = numeroFicha;
    }

    public BigDecimal getLatitud() {
        return latitud;
    }

    public void setLatitud(BigDecimal latitud) {
        this.latitud = latitud;
    }

    public BigDecimal getLongitud() {
        return longitud;
    }

    public void setLongitud(BigDecimal longitud) {
        this.longitud = longitud;
    }
        
}
