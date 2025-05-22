/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package pojo;

/**
 *
 * @author pablojesus
 */
public class ProblemaDatos {

    private long idProblema;
    private String idCorrOrdenTrabajo;
    private String modalidadReclamo;
    private Long idTipoReclamoProblema;
    private String tipoReclamoProblema;
    private String numInscripcion;
    private String fecha;
    private String descripcionProblema;
    private int plazoAtencion;
    private boolean pendiente;
    private String direccionSolicitante;
    private String nombreSolicitante;
    private String dniSolicitante;
    private String fechaSolucionado;
    private String horaSolucionado;
    private String dniOperador;
    private String nombreOperador;
    private String observacion;
    private String mensajeBusquedaProblema;
    private int codigoAccionAtenderProblema; // 1: se procede a registrar la conformidad (para antiguos) 2: se procede a notificar por correo
    private String idEstadoProblemaT;
    private boolean flagHabilitaForm;
    private String observacionSolicitante;
    private String numOrdenServicio;
    private String causaIncumplimentoPlazo;
    private String justificacionIncumplimentoPlazo;

    public ProblemaDatos() {
    }

    public String getDescripcionProblema() {
        return descripcionProblema;
    }

    public void setDescripcionProblema(String descripcionProblema) {
        this.descripcionProblema = descripcionProblema;
    }

    public String getDireccionSolicitante() {
        return direccionSolicitante;
    }

    public void setDireccionSolicitante(String direccionSolicitante) {
        this.direccionSolicitante = direccionSolicitante;
    }

    public String getDniSolicitante() {
        return dniSolicitante;
    }

    public void setDniSolicitante(String dniSolicitante) {
        this.dniSolicitante = dniSolicitante;
    }

    public String getFecha() {
        return fecha;
    }

    public void setFecha(String fecha) {
        this.fecha = fecha;
    }

    public String getModalidadReclamo() {
        return modalidadReclamo;
    }

    public void setModalidadReclamo(String modalidadReclamo) {
        this.modalidadReclamo = modalidadReclamo;
    }

    public String getNombreSolicitante() {
        return nombreSolicitante;
    }

    public void setNombreSolicitante(String nombreSolicitante) {
        this.nombreSolicitante = nombreSolicitante;
    }

    public String getNumInscripcion() {
        return numInscripcion;
    }

    public void setNumInscripcion(String numInscripcion) {
        this.numInscripcion = numInscripcion;
    }

    public boolean isPendiente() {
        return pendiente;
    }

    public void setPendiente(boolean pendiente) {
        this.pendiente = pendiente;
    }

    public int getPlazoAtencion() {
        return plazoAtencion;
    }

    public void setPlazoAtencion(int plazoAtencion) {
        this.plazoAtencion = plazoAtencion;
    }

    public String getFechaSolucionado() {
        return fechaSolucionado;
    }

    public void setFechaSolucionado(String fechaSolucionado) {
        this.fechaSolucionado = fechaSolucionado;
    }

    public String getHoraSolucionado() {
        return horaSolucionado;
    }

    public void setHoraSolucionado(String horaSolucionado) {
        this.horaSolucionado = horaSolucionado;
    }

    public String getDniOperador() {
        return dniOperador;
    }

    public void setDniOperador(String dniOperador) {
        this.dniOperador = dniOperador;
    }

    public String getNombreOperador() {
        return nombreOperador;
    }

    public void setNombreOperador(String nombreOperador) {
        this.nombreOperador = nombreOperador;
    }

    public String getObservacion() {
        return observacion;
    }

    public void setObservacion(String observacion) {
        this.observacion = observacion;
    }

    public Long getIdTipoReclamoProblema() {
        return idTipoReclamoProblema;
    }

    public void setIdTipoReclamoProblema(Long idTipoReclamoProblema) {
        this.idTipoReclamoProblema = idTipoReclamoProblema;
    }
    
    public String getTipoReclamoProblema() {
        return tipoReclamoProblema;
    }

    public void setTipoReclamoProblema(String tipoReclamoProblema) {
        this.tipoReclamoProblema = tipoReclamoProblema;
    }

    public long getIdProblema() {
        return idProblema;
    }

    public void setIdProblema(long idProblema) {
        this.idProblema = idProblema;
    }

    public String getIdCorrOrdenTrabajo() {
        return idCorrOrdenTrabajo;
    }

    public void setIdCorrOrdenTrabajo(String idCorrOrdenTrabajo) {
        this.idCorrOrdenTrabajo = idCorrOrdenTrabajo;
    }

    public String getMensajeBusquedaProblema() {
        return mensajeBusquedaProblema;
    }

    public void setMensajeBusquedaProblema(String mensajeBusquedaProblema) {
        this.mensajeBusquedaProblema = mensajeBusquedaProblema;
    }

    public int getCodigoAccionAtenderProblema() {
        return codigoAccionAtenderProblema;
    }

    public void setCodigoAccionAtenderProblema(int codigoAccionAtenderProblema) {
        this.codigoAccionAtenderProblema = codigoAccionAtenderProblema;
    }

    public String getIdEstadoProblemaT() {
        return idEstadoProblemaT;
    }

    public void setIdEstadoProblemaT(String idEstadoProblemaT) {
        this.idEstadoProblemaT = idEstadoProblemaT;
    }

    public boolean isFlagHabilitaForm() {
        return flagHabilitaForm;
    }

    public void setFlagHabilitaForm(boolean flagHabilitaForm) {
        this.flagHabilitaForm = flagHabilitaForm;
    }

    public String getObservacionSolicitante() {
        return observacionSolicitante;
    }

    public void setObservacionSolicitante(String observacionSolicitante) {
        this.observacionSolicitante = observacionSolicitante;
    } 

    public String getNumOrdenServicio() {
        return numOrdenServicio;
    }

    public void setNumOrdenServicio(String numOrdenServicio) {
        this.numOrdenServicio = numOrdenServicio;
    }

    public String getCausaIncumplimentoPlazo() {
        return causaIncumplimentoPlazo;
    }

    public void setCausaIncumplimentoPlazo(String causaIncumplimentoPlazo) {
        this.causaIncumplimentoPlazo = causaIncumplimentoPlazo;
    }

    public String getJustificacionIncumplimentoPlazo() {
        return justificacionIncumplimentoPlazo;
    }

    public void setJustificacionIncumplimentoPlazo(String justificacionIncumplimentoPlazo) {
        this.justificacionIncumplimentoPlazo = justificacionIncumplimentoPlazo;
    }    
}
