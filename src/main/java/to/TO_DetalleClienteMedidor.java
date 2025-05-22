/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package to;

import java.util.Date;

/**
 *
 * @author Vanessa
 */
public class TO_DetalleClienteMedidor {

    private Integer numDetalle;
    private int idProvincia;
    private int idDistrito;
    private Date fechaInstalacion;
    private Integer lecturaInicial;
    private String idUbicacionMedidorT;
    private String idMotivoT;
    private String idTipoMovT;
    private Date fechaProceso;
    private boolean flagDefinitivo;
    private String usuario;
    private Integer rutaLectura;
    private boolean flagPunteroGirando;
    private boolean flagPrecintoSeguridad;
    private boolean flagVisorImposibilidadLectura;
    private String idTipoCajaT;
    private String idEstadoCajaT;
    private String observaciones;

    public TO_DetalleClienteMedidor() {
    }

    public TO_DetalleClienteMedidor(Integer numDetalle, int idProvincia, int idDistrito, Date fechaInstalacion, Integer lecturaInicial, String idUbicacionMedidorT, String idMotivoT, String idTipoMovT, Date fechaProceso, boolean flagDefinitivo, String usuario, Integer rutaLectura, boolean flagPunteroGirando, boolean flagPrecintoSeguridad, boolean flagVisorImposibilidadLectura, String idTipoCajaT, String idEstadoCajaT, String observaciones) {
        this.numDetalle = numDetalle;
        this.idProvincia = idProvincia;
        this.idDistrito = idDistrito;
        this.fechaInstalacion = fechaInstalacion;
        this.lecturaInicial = lecturaInicial;
        this.idUbicacionMedidorT = idUbicacionMedidorT;
        this.idMotivoT = idMotivoT;
        this.idTipoMovT = idTipoMovT;
        this.fechaProceso = fechaProceso;
        this.flagDefinitivo = flagDefinitivo;
        this.usuario = usuario;
        this.rutaLectura = rutaLectura;
        this.flagPunteroGirando = flagPunteroGirando;
        this.flagPrecintoSeguridad = flagPrecintoSeguridad;
        this.flagVisorImposibilidadLectura = flagVisorImposibilidadLectura;
        this.idTipoCajaT = idTipoCajaT;
        this.idEstadoCajaT = idEstadoCajaT;
        this.observaciones = observaciones;
    }

    public Date getFechaInstalacion() {
        return fechaInstalacion;
    }

    public void setFechaInstalacion(Date fechaInstalacion) {
        this.fechaInstalacion = fechaInstalacion;
    }

    public Date getFechaProceso() {
        return fechaProceso;
    }

    public void setFechaProceso(Date fechaProceso) {
        this.fechaProceso = fechaProceso;
    }

    public boolean isFlagDefinitivo() {
        return flagDefinitivo;
    }

    public void setFlagDefinitivo(boolean flagDefinitivo) {
        this.flagDefinitivo = flagDefinitivo;
    }

    public boolean isFlagPrecintoSeguridad() {
        return flagPrecintoSeguridad;
    }

    public void setFlagPrecintoSeguridad(boolean flagPrecintoSeguridad) {
        this.flagPrecintoSeguridad = flagPrecintoSeguridad;
    }

    public boolean isFlagPunteroGirando() {
        return flagPunteroGirando;
    }

    public void setFlagPunteroGirando(boolean flagPunteroGirando) {
        this.flagPunteroGirando = flagPunteroGirando;
    }

    public boolean isFlagVisorImposibilidadLectura() {
        return flagVisorImposibilidadLectura;
    }

    public void setFlagVisorImposibilidadLectura(boolean flagVisorImposibilidadLectura) {
        this.flagVisorImposibilidadLectura = flagVisorImposibilidadLectura;
    }

    public int getIdDistrito() {
        return idDistrito;
    }

    public void setIdDistrito(int idDistrito) {
        this.idDistrito = idDistrito;
    }

    public String getIdEstadoCajaT() {
        return idEstadoCajaT;
    }

    public void setIdEstadoCajaT(String idEstadoCajaT) {
        this.idEstadoCajaT = idEstadoCajaT;
    }

    public String getIdMotivoT() {
        return idMotivoT;
    }

    public void setIdMotivoT(String idMotivoT) {
        this.idMotivoT = idMotivoT;
    }

    public int getIdProvincia() {
        return idProvincia;
    }

    public void setIdProvincia(int idProvincia) {
        this.idProvincia = idProvincia;
    }

    public String getIdTipoCajaT() {
        return idTipoCajaT;
    }

    public void setIdTipoCajaT(String idTipoCajaT) {
        this.idTipoCajaT = idTipoCajaT;
    }

    public String getIdTipoMovT() {
        return idTipoMovT;
    }

    public void setIdTipoMovT(String idTipoMovT) {
        this.idTipoMovT = idTipoMovT;
    }

    public String getIdUbicacionMedidorT() {
        return idUbicacionMedidorT;
    }

    public void setIdUbicacionMedidorT(String idUbicacionMedidorT) {
        this.idUbicacionMedidorT = idUbicacionMedidorT;
    }

    public Integer getLecturaInicial() {
        return lecturaInicial;
    }

    public void setLecturaInicial(Integer lecturaInicial) {
        this.lecturaInicial = lecturaInicial;
    }

    public Integer getNumDetalle() {
        return numDetalle;
    }

    public void setNumDetalle(Integer numDetalle) {
        this.numDetalle = numDetalle;
    }

    public String getObservaciones() {
        return observaciones;
    }

    public void setObservaciones(String observaciones) {
        this.observaciones = observaciones;
    }

    public Integer getRutaLectura() {
        return rutaLectura;
    }

    public void setRutaLectura(Integer rutaLectura) {
        this.rutaLectura = rutaLectura;
    }

    public String getUsuario() {
        return usuario;
    }

    public void setUsuario(String usuario) {
        this.usuario = usuario;
    }
}
