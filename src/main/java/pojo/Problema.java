/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package pojo;

import java.io.Serializable;

/**
 *
 * @author test
 */
public class Problema implements Serializable {

    private long idCorrTbProblemas;
    private long idCorrTipoReclamoProblema;
    private String descripcionCorrTipoReclamoProblema;
    private String idModalidadProblemaReclamoT;
    private String descripcionModalidadProblemaReclamo;
    private String descripcionProblema;
    private Long numInscripcion;
    private String fecha;
    private String hora;
    private int idProvincia;
    private String descripcionProvincia;
    private int idDistrito;
    private String descripcionDistrito;
    private String idTipoDiasTProblema;
    private String descTipoDiasTProblema;
    private String idTipoDiasTReclamo;
    private String descTipoDiasTReclamo;
    private Integer plazoAtencionComoReclamo;
    private Integer plazoAtencionComoProblema;
    private String dniSolicitante;
    private String nombresSolicitante;
    private String apellidoMaterno;
    private String apellidoPaterno;
    private String razonSocial;
    private String direccionSolicitante;
    private boolean flagPendiente;
    private boolean flagRequiereInspeccion;
    private String idTipoReclamoT;
    private String descripcionTipoReclamoT;
    private String idSubtipoFacturacion;
    private String telefonoSolicitante;
    private String emailSolicitante;
    //private String dniTitular
    private String dniUsuarioRecepcion;
    private int numSeguimientoUlt;
    private String fechaSeguimientoUlt;
    private String idTipoProblemaT;
    private String descripcionTipoProblemaT;
    private Boolean FlagMedioProbatorio;
    private String idTipoDocumentoT;
    private String idTipoSolicitanteProblemaT;
    //private TbTipoReclamoProblema tbTipoReclamoProblema;
    //private Collection<TbSeguimientoProblema> tbSeguimientoProblemaCollection;
    //private TbProblemaSolicitante tbProblemaSolicitante;

    public Problema() {
    }

    public String getEmailSolicitante() {
        return emailSolicitante;
    }

    public void setEmailSolicitante(String emailSolicitante) {
        this.emailSolicitante = emailSolicitante;
    }

    public String getTelefonoSolicitante() {
        return telefonoSolicitante;
    }

    public void setTelefonoSolicitante(String telefonoSolicitante) {
        this.telefonoSolicitante = telefonoSolicitante;
    }

    public String getRazonSocial() {
        return razonSocial;
    }

    public void setRazonSocial(String razonSocial) {
        this.razonSocial = razonSocial;
    }

    public String getIdSubtipoFacturacion() {
        return idSubtipoFacturacion;
    }

    public void setIdSubtipoFacturacion(String idSubtipoFacturacion) {
        this.idSubtipoFacturacion = idSubtipoFacturacion;
    }

    public String getDescripcionCorrTipoReclamoProblema() {
        return descripcionCorrTipoReclamoProblema;
    }

    public void setDescripcionCorrTipoReclamoProblema(String descripcionCorrTipoReclamoProblema) {
        this.descripcionCorrTipoReclamoProblema = descripcionCorrTipoReclamoProblema;
    }

    public String getDescripcionTipoReclamoT() {
        return descripcionTipoReclamoT;
    }

    public void setDescripcionTipoReclamoT(String descripcionTipoReclamoT) {
        this.descripcionTipoReclamoT = descripcionTipoReclamoT;
    }

    public String getIdTipoReclamoT() {
        return idTipoReclamoT;
    }

    public void setIdTipoReclamoT(String idTipoReclamoT) {
        this.idTipoReclamoT = idTipoReclamoT;
    }

    public String getDescripcionProblema() {
        return descripcionProblema;
    }

    public long getIdCorrTipoReclamoProblema() {
        return idCorrTipoReclamoProblema;
    }

    public String getDescripcionModalidadProblemaReclamo() {
        return descripcionModalidadProblemaReclamo;
    }

    public void setDescripcionModalidadProblemaReclamo(String descripcionModalidadProblemaReclamo) {
        this.descripcionModalidadProblemaReclamo = descripcionModalidadProblemaReclamo;
    }

    public void setIdCorrTipoReclamoProblema(long idCorrTipoReclamoProblema) {
        this.idCorrTipoReclamoProblema = idCorrTipoReclamoProblema;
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

    public String getDniUsuarioRecepcion() {
        return dniUsuarioRecepcion;
    }

    public void setDniUsuarioRecepcion(String dniUsuarioRecepcion) {
        this.dniUsuarioRecepcion = dniUsuarioRecepcion;
    }

    public String getFecha() {
        return fecha;
    }

    public void setFecha(String fecha) {
        this.fecha = fecha;
    }

    public String getFechaSeguimientoUlt() {
        return fechaSeguimientoUlt;
    }

    public void setFechaSeguimientoUlt(String fechaSeguimientoUlt) {
        this.fechaSeguimientoUlt = fechaSeguimientoUlt;
    }

    public boolean isFlagPendiente() {
        return flagPendiente;
    }

    public void setFlagPendiente(boolean flagPendiente) {
        this.flagPendiente = flagPendiente;
    }

    public String getHora() {
        return hora;
    }

    public void setHora(String hora) {
        this.hora = hora;
    }

    public long getIdCorrTbProblemas() {
        return idCorrTbProblemas;
    }

    public void setIdCorrTbProblemas(long idCorrTbProblemas) {
        this.idCorrTbProblemas = idCorrTbProblemas;
    }

    public int getIdDistrito() {
        return idDistrito;
    }

    public void setIdDistrito(int idDistrito) {
        this.idDistrito = idDistrito;
    }

    public String getDescripcionDistrito() {
        return descripcionDistrito;
    }

    public void setDescripcionDistrito(String descripcionDistrito) {
        this.descripcionDistrito = descripcionDistrito;
    }
    
    public String getIdModalidadProblemaReclamoT() {
        return idModalidadProblemaReclamoT;
    }

    public void setIdModalidadProblemaReclamoT(String idModalidadProblemaReclamoT) {
        this.idModalidadProblemaReclamoT = idModalidadProblemaReclamoT;
    }

    public int getIdProvincia() {
        return idProvincia;
    }

    public void setIdProvincia(int idProvincia) {
        this.idProvincia = idProvincia;
    }

    public String getDescripcionProvincia() {
        return descripcionProvincia;
    }

    public void setDescripcionProvincia(String descripcionProvincia) {
        this.descripcionProvincia = descripcionProvincia;
    }
    
    public String getApellidoMaterno() {
        return apellidoMaterno;
    }

    public void setApellidoMaterno(String apellidoMaterno) {
        this.apellidoMaterno = apellidoMaterno;
    }

    public String getApellidoPaterno() {
        return apellidoPaterno;
    }

    public void setApellidoPaterno(String apellidoPaterno) {
        this.apellidoPaterno = apellidoPaterno;
    }

    public String getNombresSolicitante() {
        return nombresSolicitante;
    }

    public void setNombresSolicitante(String nombresSolicitante) {
        this.nombresSolicitante = nombresSolicitante;
    }

    public Long getNumInscripcion() {
        return numInscripcion;
    }

    public void setNumInscripcion(Long numInscripcion) {
        this.numInscripcion = numInscripcion;
    }

    public int getNumSeguimientoUlt() {
        return numSeguimientoUlt;
    }

    public void setNumSeguimientoUlt(int numSeguimientoUlt) {
        this.numSeguimientoUlt = numSeguimientoUlt;
    }    
    
    public Integer getPlazoAtencionComoProblema() {
        return plazoAtencionComoProblema;
    }

    public void setPlazoAtencionComoProblema(Integer plazoAtencionComoProblema) {
        this.plazoAtencionComoProblema = plazoAtencionComoProblema;
    }

    public boolean isFlagRequiereInspeccion() {
        return flagRequiereInspeccion;
    }

    public void setFlagRequiereInspeccion(boolean flagRequiereInspeccion) {
        this.flagRequiereInspeccion = flagRequiereInspeccion;
    }

    public String getIdTipoDiasTProblema() {
        return idTipoDiasTProblema;
    }

    public void setIdTipoDiasTProblema(String idTipoDiasTProblema) {
        this.idTipoDiasTProblema = idTipoDiasTProblema;
    }

    public String getDescTipoDiasTProblema() {
        return descTipoDiasTProblema;
    }

    public void setDescTipoDiasTProblema(String descTipoDiasTProblema) {
        this.descTipoDiasTProblema = descTipoDiasTProblema;
    }

    public String getIdTipoDiasTReclamo() {
        return idTipoDiasTReclamo;
    }

    public void setIdTipoDiasTReclamo(String idTipoDiasTReclamo) {
        this.idTipoDiasTReclamo = idTipoDiasTReclamo;
    }

    public String getDescTipoDiasTReclamo() {
        return descTipoDiasTReclamo;
    }

    public void setDescTipoDiasTReclamo(String descTipoDiasTReclamo) {
        this.descTipoDiasTReclamo = descTipoDiasTReclamo;
    }

    public Integer getPlazoAtencionComoReclamo() {
        return plazoAtencionComoReclamo;
    }

    public void setPlazoAtencionComoReclamo(Integer plazoAtencionComoReclamo) {
        this.plazoAtencionComoReclamo = plazoAtencionComoReclamo;
    }

    public String getIdTipoProblemaT() {
        return idTipoProblemaT;
    }

    public void setIdTipoProblemaT(String idTipoProblemaT) {
        this.idTipoProblemaT = idTipoProblemaT;
    }

    public String getDescripcionTipoProblemaT() {
        return descripcionTipoProblemaT;
    }

    public void setDescripcionTipoProblemaT(String descripcionTipoProblemaT) {
        this.descripcionTipoProblemaT = descripcionTipoProblemaT;
    }

    public Boolean getFlagMedioProbatorio() {
        return FlagMedioProbatorio;
    }

    public void setFlagMedioProbatorio(Boolean FlagMedioProbatorio) {
        this.FlagMedioProbatorio = FlagMedioProbatorio;
    }

    public String getIdTipoDocumentoT() {
        return idTipoDocumentoT;
    }

    public void setIdTipoDocumentoT(String idTipoDocumentoT) {
        this.idTipoDocumentoT = idTipoDocumentoT;
    }

    public String getIdTipoSolicitanteProblemaT() {
        return idTipoSolicitanteProblemaT;
    }

    public void setIdTipoSolicitanteProblemaT(String idTipoSolicitanteProblemaT) {
        this.idTipoSolicitanteProblemaT = idTipoSolicitanteProblemaT;
    }    
}
