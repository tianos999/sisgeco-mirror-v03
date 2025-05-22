/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package to;

import java.io.Serializable;
import java.math.BigInteger;
import java.util.Date;

/**
 *
 * @author pk
 */
public class TO_TbReclamoInspeccionExterna implements Serializable {

    private Long idCorrReclamoInspeccionExterna;
    private Long idReclamo;
    private long numInscripcion;
    private Date fecha;
    private Date horaInicio;
    private Date horaFin;
    private String sFecha;
    private String sHoraInicio;
    private String sHoraFin;
    private String idMedidor;
    private String idDiametroT;
    private Integer medidorLectura;
    private Boolean flagFunciona;
    private Boolean flagFugaEnCaja;
    private String idTipoFugaCajaMedidorT;
    private String idUbicacionCajaAguaT;
    private String idEstadoSuministroInspeccionT;
    private String idTipoAbastecimientoInspeccionT;
    private Integer numeroHorasServicio;
    private String observacionesSuministro;
    private String personaPresenteNombres;
    private String personaPresenteDni;
    private Boolean personaPresenteFlagEsReclamante;
    private String idPersonaPresenteTipoT;
    private String personaPresenteObservaciones;
    private Boolean flagFugaVisible;
    private Boolean flagFugaNoVisible;
    private Boolean flagPresionNormal;
    private Boolean flagConexionClandestina;
    private Integer numeroPisos;
    private BigInteger idCorrTbReclamoInspeccionPersona;
    private String observacionesMedidor;
    private Long idCorrRecursoReconsideracion;
    private Boolean flagInspeccionExternaRealizada;
    private Integer numActa;
    private Date fechaHoraInicioAtencion;    

    public TO_TbReclamoInspeccionExterna() {
    }

    public TO_TbReclamoInspeccionExterna(Long idCorrReclamoInspeccionExterna) {
        this.idCorrReclamoInspeccionExterna = idCorrReclamoInspeccionExterna;
    }

    public TO_TbReclamoInspeccionExterna(Long idCorrReclamoInspeccionExterna, long numInscripcion) {
        this.idCorrReclamoInspeccionExterna = idCorrReclamoInspeccionExterna;
        this.numInscripcion = numInscripcion;
    }

    public Long getIdCorrReclamoInspeccionExterna() {
        return idCorrReclamoInspeccionExterna;
    }

    public void setIdCorrReclamoInspeccionExterna(Long idCorrReclamoInspeccionExterna) {
        this.idCorrReclamoInspeccionExterna = idCorrReclamoInspeccionExterna;
    }

    public Long getIdReclamo() {
        return idReclamo;
    }

    public void setIdReclamo(Long idReclamo) {
        this.idReclamo = idReclamo;
    }

    public long getNumInscripcion() {
        return numInscripcion;
    }

    public void setNumInscripcion(long numInscripcion) {
        this.numInscripcion = numInscripcion;
    }

    public Date getFecha() {
        return fecha;
    }

    public void setFecha(Date fecha) {
        this.fecha = fecha;
    }

    public Date getHoraInicio() {
        return horaInicio;
    }

    public void setHoraInicio(Date horaInicio) {
        this.horaInicio = horaInicio;
    }

    public Date getHoraFin() {
        return horaFin;
    }

    public void setHoraFin(Date horaFin) {
        this.horaFin = horaFin;
    }

    public String getsFecha() {
        return sFecha;
    }

    public void setsFecha(String sFecha) {
        this.sFecha = sFecha;
    }

    public String getsHoraFin() {
        return sHoraFin;
    }

    public void setsHoraFin(String sHoraFin) {
        this.sHoraFin = sHoraFin;
    }

    public String getsHoraInicio() {
        return sHoraInicio;
    }

    public void setsHoraInicio(String sHoraInicio) {
        this.sHoraInicio = sHoraInicio;
    }   

    public String getIdMedidor() {
        return idMedidor;
    }

    public void setIdMedidor(String idMedidor) {
        this.idMedidor = idMedidor;
    }

    public String getIdDiametroT() {
        return idDiametroT;
    }

    public void setIdDiametroT(String idDiametroT) {
        this.idDiametroT = idDiametroT;
    }

    public Integer getMedidorLectura() {
        return medidorLectura;
    }

    public void setMedidorLectura(Integer medidorLectura) {
        this.medidorLectura = medidorLectura;
    }

    public Boolean getFlagFunciona() {
        return flagFunciona;
    }

    public void setFlagFunciona(Boolean flagFunciona) {
        this.flagFunciona = flagFunciona;
    }

    public Boolean getFlagFugaEnCaja() {
        return flagFugaEnCaja;
    }

    public void setFlagFugaEnCaja(Boolean flagFugaEnCaja) {
        this.flagFugaEnCaja = flagFugaEnCaja;
    }

    public String getIdTipoFugaCajaMedidorT() {
        return idTipoFugaCajaMedidorT;
    }

    public void setIdTipoFugaCajaMedidorT(String idTipoFugaCajaMedidorT) {
        this.idTipoFugaCajaMedidorT = idTipoFugaCajaMedidorT;
    }

    public String getIdUbicacionCajaAguaT() {
        return idUbicacionCajaAguaT;
    }

    public void setIdUbicacionCajaAguaT(String idUbicacionCajaAguaT) {
        this.idUbicacionCajaAguaT = idUbicacionCajaAguaT;
    }

    public String getIdEstadoSuministroInspeccionT() {
        return idEstadoSuministroInspeccionT;
    }

    public void setIdEstadoSuministroInspeccionT(String idEstadoSuministroInspeccionT) {
        this.idEstadoSuministroInspeccionT = idEstadoSuministroInspeccionT;
    }

    public String getIdTipoAbastecimientoInspeccionT() {
        return idTipoAbastecimientoInspeccionT;
    }

    public void setIdTipoAbastecimientoInspeccionT(String idTipoAbastecimientoInspeccionT) {
        this.idTipoAbastecimientoInspeccionT = idTipoAbastecimientoInspeccionT;
    }

    public Integer getNumeroHorasServicio() {
        return numeroHorasServicio;
    }

    public void setNumeroHorasServicio(Integer numeroHorasServicio) {
        this.numeroHorasServicio = numeroHorasServicio;
    }

    public String getObservacionesSuministro() {
        return observacionesSuministro;
    }

    public void setObservacionesSuministro(String observacionesSuministro) {
        this.observacionesSuministro = observacionesSuministro;
    }

    public String getPersonaPresenteNombres() {
        return personaPresenteNombres;
    }

    public void setPersonaPresenteNombres(String personaPresenteNombres) {
        this.personaPresenteNombres = personaPresenteNombres;
    }

    public String getPersonaPresenteDni() {
        return personaPresenteDni;
    }

    public void setPersonaPresenteDni(String personaPresenteDni) {
        this.personaPresenteDni = personaPresenteDni;
    }

    public Boolean getPersonaPresenteFlagEsReclamante() {
        return personaPresenteFlagEsReclamante;
    }

    public void setPersonaPresenteFlagEsReclamante(Boolean personaPresenteFlagEsReclamante) {
        this.personaPresenteFlagEsReclamante = personaPresenteFlagEsReclamante;
    }

    public String getIdPersonaPresenteTipoT() {
        return idPersonaPresenteTipoT;
    }

    public void setIdPersonaPresenteTipoT(String idPersonaPresenteTipoT) {
        this.idPersonaPresenteTipoT = idPersonaPresenteTipoT;
    }

    public String getPersonaPresenteObservaciones() {
        return personaPresenteObservaciones;
    }

    public void setPersonaPresenteObservaciones(String personaPresenteObservaciones) {
        this.personaPresenteObservaciones = personaPresenteObservaciones;
    }

    public Boolean getFlagFugaVisible() {
        return flagFugaVisible;
    }

    public void setFlagFugaVisible(Boolean flagFugaVisible) {
        this.flagFugaVisible = flagFugaVisible;
    }

    public Boolean getFlagFugaNoVisible() {
        return flagFugaNoVisible;
    }

    public void setFlagFugaNoVisible(Boolean flagFugaNoVisible) {
        this.flagFugaNoVisible = flagFugaNoVisible;
    }

    public Boolean getFlagPresionNormal() {
        return flagPresionNormal;
    }

    public void setFlagPresionNormal(Boolean flagPresionNormal) {
        this.flagPresionNormal = flagPresionNormal;
    }

    public Boolean getFlagConexionClandestina() {
        return flagConexionClandestina;
    }

    public void setFlagConexionClandestina(Boolean flagConexionClandestina) {
        this.flagConexionClandestina = flagConexionClandestina;
    }

    public Integer getNumeroPisos() {
        return numeroPisos;
    }

    public void setNumeroPisos(Integer numeroPisos) {
        this.numeroPisos = numeroPisos;
    }

    public BigInteger getIdCorrTbReclamoInspeccionPersona() {
        return idCorrTbReclamoInspeccionPersona;
    }

    public void setIdCorrTbReclamoInspeccionPersona(BigInteger idCorrTbReclamoInspeccionPersona) {
        this.idCorrTbReclamoInspeccionPersona = idCorrTbReclamoInspeccionPersona;
    }

    public String getObservacionesMedidor() {
        return observacionesMedidor;
    }

    public void setObservacionesMedidor(String observacionesMedidor) {
        this.observacionesMedidor = observacionesMedidor;
    }

    public Long getIdCorrRecursoReconsideracion() {
        return idCorrRecursoReconsideracion;
    }

    public void setIdCorrRecursoReconsideracion(Long idCorrRecursoReconsideracion) {
        this.idCorrRecursoReconsideracion = idCorrRecursoReconsideracion;
    }

    public Boolean getFlagInspeccionExternaRealizada() {
        return flagInspeccionExternaRealizada;
    }

    public void setFlagInspeccionExternaRealizada(Boolean flagInspeccionExternaRealizada) {
        this.flagInspeccionExternaRealizada = flagInspeccionExternaRealizada;
    }

    public Integer getNumActa() {
        return numActa;
    }

    public void setNumActa(Integer numActa) {
        this.numActa = numActa;
    }

    public Date getFechaHoraInicioAtencion() {
        return fechaHoraInicioAtencion;
    }

    public void setFechaHoraInicioAtencion(Date fechaHoraInicioAtencion) {
        this.fechaHoraInicioAtencion = fechaHoraInicioAtencion;
    }
    
    @Override
    public int hashCode() {
        int hash = 0;
        hash += (idCorrReclamoInspeccionExterna != null ? idCorrReclamoInspeccionExterna.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof TO_TbReclamoInspeccionExterna)) {
            return false;
        }
        TO_TbReclamoInspeccionExterna other = (TO_TbReclamoInspeccionExterna) object;
        if ((this.idCorrReclamoInspeccionExterna == null && other.idCorrReclamoInspeccionExterna != null) || (this.idCorrReclamoInspeccionExterna != null && !this.idCorrReclamoInspeccionExterna.equals(other.idCorrReclamoInspeccionExterna))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "TO_TbReclamoInspeccionExterna{" + "idCorrReclamoInspeccionExterna=" + idCorrReclamoInspeccionExterna + ", idReclamo=" + idReclamo + ", numInscripcion=" + numInscripcion + ", fecha=" + fecha + ", horaInicio=" + horaInicio + ", horaFin=" + horaFin + ", sFecha=" + sFecha + ", sHoraInicio=" + sHoraInicio + ", sHoraFin=" + sHoraFin + ", idMedidor=" + idMedidor + ", idDiametroT=" + idDiametroT + ", medidorLectura=" + medidorLectura + ", flagFunciona=" + flagFunciona + ", flagFugaEnCaja=" + flagFugaEnCaja + ", idTipoFugaCajaMedidorT=" + idTipoFugaCajaMedidorT + ", idUbicacionCajaAguaT=" + idUbicacionCajaAguaT + ", idEstadoSuministroInspeccionT=" + idEstadoSuministroInspeccionT + ", idTipoAbastecimientoInspeccionT=" + idTipoAbastecimientoInspeccionT + ", numeroHorasServicio=" + numeroHorasServicio + ", observacionesSuministro=" + observacionesSuministro + ", personaPresenteNombres=" + personaPresenteNombres + ", personaPresenteDni=" + personaPresenteDni + ", personaPresenteFlagEsReclamante=" + personaPresenteFlagEsReclamante + ", idPersonaPresenteTipoT=" + idPersonaPresenteTipoT + ", personaPresenteObservaciones=" + personaPresenteObservaciones + ", flagFugaVisible=" + flagFugaVisible + ", flagFugaNoVisible=" + flagFugaNoVisible + ", flagPresionNormal=" + flagPresionNormal + ", flagConexionClandestina=" + flagConexionClandestina + ", numeroPisos=" + numeroPisos + ", idCorrTbReclamoInspeccionPersona=" + idCorrTbReclamoInspeccionPersona + ", observacionesMedidor=" + observacionesMedidor + ", idCorrRecursoReconsideracion=" + idCorrRecursoReconsideracion + ", flagInspeccionExternaRealizada=" + flagInspeccionExternaRealizada + '}';
    }
    
}