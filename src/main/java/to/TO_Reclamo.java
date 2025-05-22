/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package to;

import java.util.Date;

/**
 *
 * @author Roberto Carlos
 */
public class TO_Reclamo {
    
    private Long idCorrReclamo;    
    private String fechaReclamo;    
    private String horaReclamo;    
    private int idProvincia;    
    private int idDistrito;    
    private String idUsuario;    
    private String nombreUsuario;    
    private boolean flagUsuarioSolicitaContrastacion;    
    private String breveDescripcion;    
    private String fundamentoReclamo;    
    private boolean flagEpsEntregaCartilla;    
    private String idCliente;    
    private String idEstadoReclamoT;     
    private String desEstadoReclamoT;
    private String fechaNegociacion;    
    private String horaNegociacion;    
    private String fechaInspeccion;    
    private String horaInspeccion;    
    private Long numeroNotificacionInspeccion;    
    private Long numeroNotificacionAudiencia;        
    private String fechaTerminado; //CAMPO NO USADO    
    private int numSeguimientoUlt;    
    private String fechaSeguimientoUlt;    
    private String idTipoFrecuenciaServicioT;    
    private String idTipoContinuidadServicioT;    
    private Date fechaFin;    
    private String observacionFin;    
    private String usuarioFin;    
    private Boolean flagTieneActaExtrajudicial;    
    private Boolean flagReclamoFinalizado;        
    private Integer idProvinciaSuministro;       
    private Integer idDistritoSuministro;    
    private Boolean flagFinalizadoAutomatico;    
    private Integer idTipoFinalizacionReclamoT;    
    private Boolean flagSolicitaInspeccion;    
    private Boolean flagImprimirFormatosAdicionales;    
    private Long numInscripcionGenerado;    
    private Boolean flagPredioFactibleDeuda;    
    private Long idCorrRecursoApelacion;            
    private Long idCorrNegociacion;        
    private Long idCorrTipoReclamoProblema;    
    private String desCorrTipoReclamoProblema;
    private Long numInscripcion;    
    private Long idCorrTbProblemas;//---    
    private Long idCorrRecursoReconsidera1cion;    
    private String idTipoDocumentoClienteReclamo;
    private String desTipoDocumentoClienteReclamo;
    private String idClienteReclamo;
    private String nombreClienteReclamo;          
    private Long tbReclamoActaExtrajudicial;//---

    public Long getIdCorrReclamo() {
        return idCorrReclamo;
    }

    public void setIdCorrReclamo(Long idCorrReclamo) {
        this.idCorrReclamo = idCorrReclamo;
    }

    public String getFechaReclamo() {
        return fechaReclamo;
    }

    public void setFechaReclamo(String fechaReclamo) {
        this.fechaReclamo = fechaReclamo;
    }

    public String getHoraReclamo() {
        return horaReclamo;
    }

    public void setHoraReclamo(String horaReclamo) {
        this.horaReclamo = horaReclamo;
    }

    public int getIdProvincia() {
        return idProvincia;
    }

    public void setIdProvincia(int idProvincia) {
        this.idProvincia = idProvincia;
    }

    public int getIdDistrito() {
        return idDistrito;
    }

    public void setIdDistrito(int idDistrito) {
        this.idDistrito = idDistrito;
    }

    public String getIdUsuario() {
        return idUsuario;
    }

    public void setIdUsuario(String idUsuario) {
        this.idUsuario = idUsuario;
    }

    public String getNombreUsuario() {
        return nombreUsuario;
    }

    public void setNombreUsuario(String nombreUsuario) {
        this.nombreUsuario = nombreUsuario;
    }

    public boolean isFlagUsuarioSolicitaContrastacion() {
        return flagUsuarioSolicitaContrastacion;
    }

    public void setFlagUsuarioSolicitaContrastacion(boolean flagUsuarioSolicitaContrastacion) {
        this.flagUsuarioSolicitaContrastacion = flagUsuarioSolicitaContrastacion;
    }

    public String getBreveDescripcion() {
        return breveDescripcion;
    }

    public void setBreveDescripcion(String breveDescripcion) {
        this.breveDescripcion = breveDescripcion;
    }

    public String getFundamentoReclamo() {
        return fundamentoReclamo;
    }

    public void setFundamentoReclamo(String fundamentoReclamo) {
        this.fundamentoReclamo = fundamentoReclamo;
    }

    public boolean isFlagEpsEntregaCartilla() {
        return flagEpsEntregaCartilla;
    }

    public void setFlagEpsEntregaCartilla(boolean flagEpsEntregaCartilla) {
        this.flagEpsEntregaCartilla = flagEpsEntregaCartilla;
    }

    public String getIdCliente() {
        return idCliente;
    }

    public void setIdCliente(String idCliente) {
        this.idCliente = idCliente;
    }

    public String getIdEstadoReclamoT() {
        return idEstadoReclamoT;
    }

    public void setIdEstadoReclamoT(String idEstadoReclamoT) {
        this.idEstadoReclamoT = idEstadoReclamoT;
    }

    public String getDesEstadoReclamoT() {
        return desEstadoReclamoT;
    }

    public void setDesEstadoReclamoT(String desEstadoReclamoT) {
        this.desEstadoReclamoT = desEstadoReclamoT;
    }

    public String getFechaNegociacion() {
        return fechaNegociacion;
    }

    public void setFechaNegociacion(String fechaNegociacion) {
        this.fechaNegociacion = fechaNegociacion;
    }

    public String getHoraNegociacion() {
        return horaNegociacion;
    }

    public void setHoraNegociacion(String horaNegociacion) {
        this.horaNegociacion = horaNegociacion;
    }

    public String getFechaInspeccion() {
        return fechaInspeccion;
    }

    public void setFechaInspeccion(String fechaInspeccion) {
        this.fechaInspeccion = fechaInspeccion;
    }

    public String getHoraInspeccion() {
        return horaInspeccion;
    }

    public void setHoraInspeccion(String horaInspeccion) {
        this.horaInspeccion = horaInspeccion;
    }

    public Long getNumeroNotificacionInspeccion() {
        return numeroNotificacionInspeccion;
    }

    public void setNumeroNotificacionInspeccion(Long numeroNotificacionInspeccion) {
        this.numeroNotificacionInspeccion = numeroNotificacionInspeccion;
    }

    public Long getNumeroNotificacionAudiencia() {
        return numeroNotificacionAudiencia;
    }

    public void setNumeroNotificacionAudiencia(Long numeroNotificacionAudiencia) {
        this.numeroNotificacionAudiencia = numeroNotificacionAudiencia;
    }

    public String getFechaTerminado() {
        return fechaTerminado;
    }

    public void setFechaTerminado(String fechaTerminado) {
        this.fechaTerminado = fechaTerminado;
    }

    public int getNumSeguimientoUlt() {
        return numSeguimientoUlt;
    }

    public void setNumSeguimientoUlt(int numSeguimientoUlt) {
        this.numSeguimientoUlt = numSeguimientoUlt;
    }

    public String getFechaSeguimientoUlt() {
        return fechaSeguimientoUlt;
    }

    public void setFechaSeguimientoUlt(String fechaSeguimientoUlt) {
        this.fechaSeguimientoUlt = fechaSeguimientoUlt;
    }

    public String getIdTipoFrecuenciaServicioT() {
        return idTipoFrecuenciaServicioT;
    }

    public void setIdTipoFrecuenciaServicioT(String idTipoFrecuenciaServicioT) {
        this.idTipoFrecuenciaServicioT = idTipoFrecuenciaServicioT;
    }

    public String getIdTipoContinuidadServicioT() {
        return idTipoContinuidadServicioT;
    }

    public void setIdTipoContinuidadServicioT(String idTipoContinuidadServicioT) {
        this.idTipoContinuidadServicioT = idTipoContinuidadServicioT;
    }

    public Date getFechaFin() {
        return fechaFin;
    }

    public void setFechaFin(Date fechaFin) {
        this.fechaFin = fechaFin;
    }

    public String getObservacionFin() {
        return observacionFin;
    }

    public void setObservacionFin(String observacionFin) {
        this.observacionFin = observacionFin;
    }

    public String getUsuarioFin() {
        return usuarioFin;
    }

    public void setUsuarioFin(String usuarioFin) {
        this.usuarioFin = usuarioFin;
    }

    public Boolean getFlagTieneActaExtrajudicial() {
        return flagTieneActaExtrajudicial;
    }

    public void setFlagTieneActaExtrajudicial(Boolean flagTieneActaExtrajudicial) {
        this.flagTieneActaExtrajudicial = flagTieneActaExtrajudicial;
    }

    public Boolean getFlagReclamoFinalizado() {
        return flagReclamoFinalizado;
    }

    public void setFlagReclamoFinalizado(Boolean flagReclamoFinalizado) {
        this.flagReclamoFinalizado = flagReclamoFinalizado;
    }

    public Integer getIdProvinciaSuministro() {
        return idProvinciaSuministro;
    }

    public void setIdProvinciaSuministro(Integer idProvinciaSuministro) {
        this.idProvinciaSuministro = idProvinciaSuministro;
    }

    public Integer getIdDistritoSuministro() {
        return idDistritoSuministro;
    }

    public void setIdDistritoSuministro(Integer idDistritoSuministro) {
        this.idDistritoSuministro = idDistritoSuministro;
    }

    public Boolean getFlagFinalizadoAutomatico() {
        return flagFinalizadoAutomatico;
    }

    public void setFlagFinalizadoAutomatico(Boolean flagFinalizadoAutomatico) {
        this.flagFinalizadoAutomatico = flagFinalizadoAutomatico;
    }

    public Integer getIdTipoFinalizacionReclamoT() {
        return idTipoFinalizacionReclamoT;
    }

    public void setIdTipoFinalizacionReclamoT(Integer idTipoFinalizacionReclamoT) {
        this.idTipoFinalizacionReclamoT = idTipoFinalizacionReclamoT;
    }

    public Boolean getFlagSolicitaInspeccion() {
        return flagSolicitaInspeccion;
    }

    public void setFlagSolicitaInspeccion(Boolean flagSolicitaInspeccion) {
        this.flagSolicitaInspeccion = flagSolicitaInspeccion;
    }

    public Boolean getFlagImprimirFormatosAdicionales() {
        return flagImprimirFormatosAdicionales;
    }

    public void setFlagImprimirFormatosAdicionales(Boolean flagImprimirFormatosAdicionales) {
        this.flagImprimirFormatosAdicionales = flagImprimirFormatosAdicionales;
    }

    public Long getNumInscripcionGenerado() {
        return numInscripcionGenerado;
    }

    public void setNumInscripcionGenerado(Long numInscripcionGenerado) {
        this.numInscripcionGenerado = numInscripcionGenerado;
    }

    public Boolean getFlagPredioFactibleDeuda() {
        return flagPredioFactibleDeuda;
    }

    public void setFlagPredioFactibleDeuda(Boolean flagPredioFactibleDeuda) {
        this.flagPredioFactibleDeuda = flagPredioFactibleDeuda;
    }

    public Long getIdCorrRecursoApelacion() {
        return idCorrRecursoApelacion;
    }

    public void setIdCorrRecursoApelacion(Long idCorrRecursoApelacion) {
        this.idCorrRecursoApelacion = idCorrRecursoApelacion;
    }

    public Long getIdCorrNegociacion() {
        return idCorrNegociacion;
    }

    public void setIdCorrNegociacion(Long idCorrNegociacion) {
        this.idCorrNegociacion = idCorrNegociacion;
    }

    public Long getIdCorrTipoReclamoProblema() {
        return idCorrTipoReclamoProblema;
    }

    public void setIdCorrTipoReclamoProblema(Long idCorrTipoReclamoProblema) {
        this.idCorrTipoReclamoProblema = idCorrTipoReclamoProblema;
    }

    public String getDesCorrTipoReclamoProblema() {
        return desCorrTipoReclamoProblema;
    }

    public void setDesCorrTipoReclamoProblema(String desCorrTipoReclamoProblema) {
        this.desCorrTipoReclamoProblema = desCorrTipoReclamoProblema;
    }

    public Long getNumInscripcion() {
        return numInscripcion;
    }

    public void setNumInscripcion(Long numInscripcion) {
        this.numInscripcion = numInscripcion;
    }

    public Long getIdCorrTbProblemas() {
        return idCorrTbProblemas;
    }

    public void setIdCorrTbProblemas(Long idCorrTbProblemas) {
        this.idCorrTbProblemas = idCorrTbProblemas;
    }

    public Long getIdCorrRecursoReconsidera1cion() {
        return idCorrRecursoReconsidera1cion;
    }

    public void setIdCorrRecursoReconsidera1cion(Long idCorrRecursoReconsidera1cion) {
        this.idCorrRecursoReconsidera1cion = idCorrRecursoReconsidera1cion;
    }

    public String getIdTipoDocumentoClienteReclamo() {
        return idTipoDocumentoClienteReclamo;
    }

    public void setIdTipoDocumentoClienteReclamo(String idTipoDocumentoClienteReclamo) {
        this.idTipoDocumentoClienteReclamo = idTipoDocumentoClienteReclamo;
    }

    public String getDesTipoDocumentoClienteReclamo() {
        return desTipoDocumentoClienteReclamo;
    }

    public void setDesTipoDocumentoClienteReclamo(String desTipoDocumentoClienteReclamo) {
        this.desTipoDocumentoClienteReclamo = desTipoDocumentoClienteReclamo;
    }

    public String getIdClienteReclamo() {
        return idClienteReclamo;
    }

    public void setIdClienteReclamo(String idClienteReclamo) {
        this.idClienteReclamo = idClienteReclamo;
    }

    public String getNombreClienteReclamo() {
        return nombreClienteReclamo;
    }

    public void setNombreClienteReclamo(String nombreClienteReclamo) {
        this.nombreClienteReclamo = nombreClienteReclamo;
    }

    public Long getTbReclamoActaExtrajudicial() {
        return tbReclamoActaExtrajudicial;
    }

    public void setTbReclamoActaExtrajudicial(Long tbReclamoActaExtrajudicial) {
        this.tbReclamoActaExtrajudicial = tbReclamoActaExtrajudicial;
    }

        
}
