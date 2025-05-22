/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package pojo;

import java.io.Serializable;
import java.util.Date;

/**
 *
 * @author jacosta
 */
public class PojoReclamo implements Serializable{
    
    private String idCorrTipoReclamoProblema;
    private String idTipoReclamoT;
    private Long numInscripcion ;
    private Boolean flagSolicitaContrastacion;
    private Boolean flagEntregaCartilla;
    private String fundamentoReclamo;
    private String idDocumentoIdentidadTitular ;
    private String idTipoSolicitanteReclamo;
    private Date fechaReclamo;
    private int idProvinciaReclamo;
    private int idDistritoReclamo;    
    private String idUsuarioRegistroReclamo;
    private String nombreUsuarioRegistroReclamo;
    private String breveDescripcionReclamo;
    private String idEstadoReclamoT;
    private Date fechaNegociacion;//date incluye hora
    //private Date horaNegociacion;
    private Date fechaInspeccion;//date incluye hora
    //private Date horaInspeccion;
    private boolean requiereInspeccion;
    private int numSeguimientoUlt;
    private Date fechaSeguimientoUlt;
    private Long idCorrProblema;
    private Long idCorrReclamo;
    private String idTipoFrecuenciaServicio;
    private String idTipoContinuidadServicio;
    private Long idCorrReclamoProblema;
    private Boolean flagImprimirFormatosAdicionales;
    private Boolean flagPredioFactibleDeuda;
    private Boolean flagMedioProbatorio;
    private int idProvinciaSuministro;
    private int idDistritoSuministro;
    private Integer idTipoPlataformaT;
    private Boolean flagVieneDeSolicitudReclamo;
    private Long numSolicitud;
    private String observacionAdicional;
    private Boolean flagAceptaNotificadoEmail;
    private Integer idModalidadProblemaReclamoT;
    private String mesesReclamados;
    private Date fechaHoraInicioAtencion;
    
    public PojoReclamo() {
    }

    public String getIdCorrTipoReclamoProblema() {
        return idCorrTipoReclamoProblema;
    }

    public void setIdCorrTipoReclamoProblema(String idCorrTipoReclamoProblema) {
        this.idCorrTipoReclamoProblema = idCorrTipoReclamoProblema;
    }    

    public String getIdTipoReclamoT() {
        return idTipoReclamoT;
    }

    public void setIdTipoReclamoT(String idTipoReclamoT) {
        this.idTipoReclamoT = idTipoReclamoT;
    }
    
    public String getIdTipoSolicitanteReclamo() {
        return idTipoSolicitanteReclamo;
    }

    public void setIdTipoSolicitanteReclamo(String idTipoSolicitanteReclamo) {
        this.idTipoSolicitanteReclamo = idTipoSolicitanteReclamo;
    }

    public Boolean getFlagSolicitaContrastacion() {
        return flagSolicitaContrastacion;
    }

    public void setFlagSolicitaContrastacion(Boolean flagSolicitaContrastacion) {
        this.flagSolicitaContrastacion = flagSolicitaContrastacion;
    }

    public Boolean getFlagEntregaCartilla() {
        return flagEntregaCartilla;
    }

    public void setFlagEntregaCartilla(Boolean flagEntregaCartilla) {
        this.flagEntregaCartilla = flagEntregaCartilla;
    }

    public String getFundamentoReclamo() {
        return fundamentoReclamo;
    }

    public void setFundamentoReclamo(String fundamentoReclamo) {
        this.fundamentoReclamo = fundamentoReclamo;
    }

    public String getIdDocumentoIdentidadTitular() {
        return idDocumentoIdentidadTitular;
    }

    public void setIdDocumentoIdentidadTitular(String idDocumentoIdentidadTitular) {
        this.idDocumentoIdentidadTitular = idDocumentoIdentidadTitular;
    }
    
    public Long getNumInscripcion() {
        return numInscripcion;
    }

    public void setNumInscripcion(Long numInscripcion) {
        this.numInscripcion = numInscripcion;
    }

    public String getBreveDescripcionReclamo() {
        return breveDescripcionReclamo;
    }

    public void setBreveDescripcionReclamo(String breveDescripcionReclamo) {
        this.breveDescripcionReclamo = breveDescripcionReclamo;
    }

    public Date getFechaReclamo() {
        return fechaReclamo;
    }

    public void setFechaReclamo(Date fechaReclamo) {
        this.fechaReclamo = fechaReclamo;
    }

    public int getIdDistritoReclamo() {
        return idDistritoReclamo;
    }

    public void setIdDistritoReclamo(int idDistritoReclamo) {
        this.idDistritoReclamo = idDistritoReclamo;
    }

    public String getIdEstadoReclamoT() {
        return idEstadoReclamoT;
    }

    public void setIdEstadoReclamoT(String idEstadoReclamoT) {
        this.idEstadoReclamoT = idEstadoReclamoT;
    }

    public int getIdProvinciaReclamo() {
        return idProvinciaReclamo;
    }

    public void setIdProvinciaReclamo(int idProvinciaReclamo) {
        this.idProvinciaReclamo = idProvinciaReclamo;
    }

    public String getIdUsuarioRegistroReclamo() {
        return idUsuarioRegistroReclamo;
    }

    public void setIdUsuarioRegistroReclamo(String idUsuarioRegistroReclamo) {
        this.idUsuarioRegistroReclamo = idUsuarioRegistroReclamo;
    }

    public String getNombreUsuarioRegistroReclamo() {
        return nombreUsuarioRegistroReclamo;
    }

    public void setNombreUsuarioRegistroReclamo(String nombreUsuarioRegistroReclamo) {
        this.nombreUsuarioRegistroReclamo = nombreUsuarioRegistroReclamo;
    }

    public Date getFechaInspeccion() {
        return fechaInspeccion;
    }

    public void setFechaInspeccion(Date fechaInspeccion) {
        this.fechaInspeccion = fechaInspeccion;
    }

    public Date getFechaNegociacion() {
        return fechaNegociacion;
    }

    public void setFechaNegociacion(Date fechaNegociacion) {
        this.fechaNegociacion = fechaNegociacion;
    }

    public boolean getRequiereInspeccion() {
        return requiereInspeccion;
    }

    public void setRequiereInspeccion(boolean requiereInspeccion) {
        this.requiereInspeccion = requiereInspeccion;
    }

    public Date getFechaSeguimientoUlt() {
        return fechaSeguimientoUlt;
    }

    public void setFechaSeguimientoUlt(Date fechaSeguimientoUlt) {
        this.fechaSeguimientoUlt = fechaSeguimientoUlt;
    }

    public int getNumSeguimientoUlt() {
        return numSeguimientoUlt;
    }

    public void setNumSeguimientoUlt(int numSeguimientoUlt) {
        this.numSeguimientoUlt = numSeguimientoUlt;
    }       

    public Long getIdCorrProblema() {
        return idCorrProblema;
    }

    public void setIdCorrProblema(Long idCorrProblema) {
        this.idCorrProblema = idCorrProblema;
    }

    public Long getIdCorrReclamo() {
        return idCorrReclamo;
    }

    public void setIdCorrReclamo(Long idCorrReclamo) {
        this.idCorrReclamo = idCorrReclamo;
    }

    public String getIdTipoFrecuenciaServicio() {
        return idTipoFrecuenciaServicio;
    }

    public void setIdTipoFrecuenciaServicio(String idTipoFrecuenciaServicio) {
        this.idTipoFrecuenciaServicio = idTipoFrecuenciaServicio;
    }

    public String getIdTipoContinuidadServicio() {
        return idTipoContinuidadServicio;
    }

    public void setIdTipoContinuidadServicio(String idTipoContinuidadServicio) {
        this.idTipoContinuidadServicio = idTipoContinuidadServicio;
    }

    public Long getIdCorrReclamoProblema() {
        return idCorrReclamoProblema;
    }

    public void setIdCorrReclamoProblema(Long idCorrReclamoProblema) {
        this.idCorrReclamoProblema = idCorrReclamoProblema;
    }

    public Boolean getFlagImprimirFormatosAdicionales() {
        return flagImprimirFormatosAdicionales;
    }

    public void setFlagImprimirFormatosAdicionales(Boolean flagImprimirFormatosAdicionales) {
        this.flagImprimirFormatosAdicionales = flagImprimirFormatosAdicionales;
    }

    public Boolean getFlagPredioFactibleDeuda() {
        return flagPredioFactibleDeuda;
    }

    public void setFlagPredioFactibleDeuda(Boolean flagPredioFactibleDeuda) {
        this.flagPredioFactibleDeuda = flagPredioFactibleDeuda;
    }

    public Boolean getFlagMedioProbatorio() {
        return flagMedioProbatorio;
    }

    public void setFlagMedioProbatorio(Boolean flagMediosProbatorios) {
        this.flagMedioProbatorio = flagMediosProbatorios;
    }

    public int getIdProvinciaSuministro() {
        return idProvinciaSuministro;
    }

    public void setIdProvinciaSuministro(int idProvinciaSuministro) {
        this.idProvinciaSuministro = idProvinciaSuministro;
    }

    public int getIdDistritoSuministro() {
        return idDistritoSuministro;
    }

    public void setIdDistritoSuministro(int idDistritoSuministro) {
        this.idDistritoSuministro = idDistritoSuministro;
    }

    public Integer getIdTipoPlataformaT() {
        return idTipoPlataformaT;
    }

    public void setIdTipoPlataformaT(Integer idTipoPlataformaT) {
        this.idTipoPlataformaT = idTipoPlataformaT;
    }

    public Integer getIdModalidadProblemaReclamoT() {
        return idModalidadProblemaReclamoT;
    }

    public void setIdModalidadProblemaReclamoT(Integer idModalidadProblemaReclamoT) {
        this.idModalidadProblemaReclamoT = idModalidadProblemaReclamoT;
    }

    public Boolean getFlagVieneDeSolicitudReclamo() {
        return flagVieneDeSolicitudReclamo;
    }

    public void setFlagVieneDeSolicitudReclamo(Boolean flagVieneDeSolicitudReclamo) {
        this.flagVieneDeSolicitudReclamo = flagVieneDeSolicitudReclamo;
    }    

    public Long getNumSolicitud() {
        return numSolicitud;
    }

    public void setNumSolicitud(Long numSolicitud) {
        this.numSolicitud = numSolicitud;
    }    

    public String getObservacionAdicional() {
        return observacionAdicional;
    }

    public void setObservacionAdicional(String observacionAdicional) {
        this.observacionAdicional = observacionAdicional;
    }

    public Boolean getFlagAceptaNotificadoEmail() {
        return flagAceptaNotificadoEmail;
    }

    public void setFlagAceptaNotificadoEmail(Boolean flagAceptaNotificadoEmail) {
        this.flagAceptaNotificadoEmail = flagAceptaNotificadoEmail;
    }

    public String getMesesReclamados() {
        return mesesReclamados;
    }

    public void setMesesReclamados(String mesesReclamados) {
        this.mesesReclamados = mesesReclamados;
    }

    public Date getFechaHoraInicioAtencion() {
        return fechaHoraInicioAtencion;
    }

    public void setFechaHoraInicioAtencion(Date fechaHoraInicioAtencion) {
        this.fechaHoraInicioAtencion = fechaHoraInicioAtencion;
    }    
}    
