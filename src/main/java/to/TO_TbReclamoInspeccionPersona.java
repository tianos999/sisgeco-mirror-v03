/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package to;

import java.io.Serializable;
import java.util.Date;

/**
 *
 * @author pjatoche
 */
public class TO_TbReclamoInspeccionPersona implements Serializable {

    private Long idCorrTbReclamoInspeccionPersona;
    private Date fecha;
    private Date horaInicio;
    private Date horaFin;
    private String personaPresenteNombres;
    private String personaPresenteDni;
    private Boolean personaPresenteFlagEsReclamante;
    private String idPersonaPresenteTipoT;
    private String personaPresenteObservaciones;
    private String idTipoInspeccion;

    public TO_TbReclamoInspeccionPersona() {
    }

    public TO_TbReclamoInspeccionPersona(Long idCorrTbReclamoInspeccionPersona) {
        this.idCorrTbReclamoInspeccionPersona = idCorrTbReclamoInspeccionPersona;
    }

    public Long getIdCorrTbReclamoInspeccionPersona() {
        return idCorrTbReclamoInspeccionPersona;
    }

    public void setIdCorrTbReclamoInspeccionPersona(Long idCorrTbReclamoInspeccionPersona) {
        this.idCorrTbReclamoInspeccionPersona = idCorrTbReclamoInspeccionPersona;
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

    public String getIdTipoInspeccion() {
        return idTipoInspeccion;
    }

    public void setIdTipoInspeccion(String idTipoInspeccion) {
        this.idTipoInspeccion = idTipoInspeccion;
    }

    @Override
    public int hashCode() {
        int hash = 0;
        hash += (idCorrTbReclamoInspeccionPersona != null ? idCorrTbReclamoInspeccionPersona.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof TO_TbReclamoInspeccionPersona)) {
            return false;
        }
        TO_TbReclamoInspeccionPersona other = (TO_TbReclamoInspeccionPersona) object;
        if ((this.idCorrTbReclamoInspeccionPersona == null && other.idCorrTbReclamoInspeccionPersona != null) || (this.idCorrTbReclamoInspeccionPersona != null && !this.idCorrTbReclamoInspeccionPersona.equals(other.idCorrTbReclamoInspeccionPersona))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "comercial.entity.TbReclamoInspeccionPersona[ idCorrTbReclamoInspeccionPersona=" + idCorrTbReclamoInspeccionPersona + " ]";
    }
}
