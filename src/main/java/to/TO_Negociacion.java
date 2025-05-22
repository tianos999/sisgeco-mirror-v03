/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package to;

import java.math.BigInteger;
import java.util.Date;
import java.util.List;
import pojo.NegociacionEdicionAutorizada;

/**
 *
 * @author USUARIO
 */
public class TO_Negociacion {

    private Long idCorrNegociacion;
    private Long idCorrReclamo;
    private String fechaNegociacion;
    private String horaInicioNegociacion;
    private String horaFinNegociacion;
    private Long numInscripcion;
    private String dniNegociador;
    private String nombresNegociador;
    private boolean flagClientePresente;
    private boolean flagClienteDesacuerdo;
    private boolean flagNegociacionAFavorEps;    
    private String propuestaEps;
    private String propuestaReclamante;
    private String puntosAcuerdo;
    private String puntosDesacuerdo;
    private boolean flagSubsisteReclamo;            
    private String observaciones;
    private boolean flagFundado;
    private Long idCorrRecursoReconsideracion;
    private Boolean flagImprocedente;        
    private boolean flagClienteDesacuerdoParcial;
    private Boolean flagTieneResolucion; // antes existeResolucion
    private Boolean flagLiberarRecibos; // antes liberarRecibos
    private Boolean flagClienteImpugna;
    private Long idCorrNegociacionEdicionAutorizada;    
    private List<NegociacionEdicionAutorizada> listaNegociacionEdicionAutorizada;

    
    public TO_Negociacion() {
    }
    
    public TO_Negociacion(Long idCorrNegociacion) {
        this.idCorrNegociacion = idCorrNegociacion;
    }

    public Long getIdCorrNegociacion() {
        return idCorrNegociacion;
    }

    public void setIdCorrNegociacion(Long idCorrNegociacion) {
        this.idCorrNegociacion = idCorrNegociacion;
    }
    
    public String getFechaNegociacion() {
        return fechaNegociacion;
    }

    public void setFechaNegociacion(String fechaNegociacion) {
        this.fechaNegociacion = fechaNegociacion;
    }

    public String getHoraInicioNegociacion() {
        return horaInicioNegociacion;
    }

    public void setHoraInicioNegociacion(String horaInicioNegociacion) {
        this.horaInicioNegociacion = horaInicioNegociacion;
    }

    public String getHoraFinNegociacion() {
        return horaFinNegociacion;
    }

//    public Date getFechaNegociacion() {
//        return fechaNegociacion;
//    }
//
//    public void setFechaNegociacion(Date fechaNegociacion) {
//        this.fechaNegociacion = fechaNegociacion;
//    }
    public void setHoraFinNegociacion(String horaFinNegociacion) {    
        this.horaFinNegociacion = horaFinNegociacion;
    }

    public boolean getFlagClienteDesacuerdo() {
        return flagClienteDesacuerdo;
    }

    public void setFlagClienteDesacuerdo(boolean flagClienteDesacuerdo) {
        this.flagClienteDesacuerdo = flagClienteDesacuerdo;
    }

    public boolean getFlagClienteDesacuerdoParcial() {
        return flagClienteDesacuerdoParcial;
    }

    public void setFlagClienteDesacuerdoParcial(boolean flagClienteDesacuerdoParcial) {
        this.flagClienteDesacuerdoParcial = flagClienteDesacuerdoParcial;
    }

    public boolean getFlagClientePresente() {
        return flagClientePresente;
    }

    public void setFlagClientePresente(boolean flagClientePresente) {
        this.flagClientePresente = flagClientePresente;
    }

    public boolean getFlagFundado() {
        return flagFundado;
    }

    public void setFlagFundado(boolean flagFundado) {
        this.flagFundado = flagFundado;
    }

    public Boolean getFlagImprocedente() {
        return flagImprocedente;
    }

    public void setFlagImprocedente(Boolean flagImprocedente) {
        this.flagImprocedente = flagImprocedente;
    }

    public boolean isFlagNegociacionAFavorEps() {
        return flagNegociacionAFavorEps;
    }

    public void setFlagNegociacionAFavorEps(boolean flagNegociacionAFavorEps) {
        this.flagNegociacionAFavorEps = flagNegociacionAFavorEps;
    }

    public boolean getFlagSubsisteReclamo() {
        return flagSubsisteReclamo;
    }

    public void setFlagSubsisteReclamo(boolean flagSubsisteReclamo) {
        this.flagSubsisteReclamo = flagSubsisteReclamo;
    }

//    public Date getHoraFinNegociacion() {
//        return horaFinNegociacion;
//    }
//
//    public void setHoraFinNegociacion(Date horaFinNegociacion) {
//        this.horaFinNegociacion = horaFinNegociacion;
//    }
//
//    public Date getHoraInicioNegociacion() {
//        return horaInicioNegociacion;
//    }
//
//    public void setHoraInicioNegociacion(Date horaInicioNegociacion) {
//        this.horaInicioNegociacion = horaInicioNegociacion;
//    }        
//
//    public void setHoraFinNegociacion(Date horaFinNegociacion) {
//        this.horaFinNegociacion = horaFinNegociacion;
//    }
//
//    public Date getHoraInicioNegociacion() {
//        return horaInicioNegociacion;
//    }
//
//    public void setHoraInicioNegociacion(Date horaInicioNegociacion) {
//        this.horaInicioNegociacion = horaInicioNegociacion;
//    }

    public Long getNumInscripcion() {
        return numInscripcion;
    }

    public void setNumInscripcion(Long numInscripcion) {
        this.numInscripcion = numInscripcion;
    }

    public String getObservaciones() {
        return observaciones;
    }

    public void setObservaciones(String observaciones) {
        this.observaciones = observaciones;
    }

    public String getPropuestaEps() {
        return propuestaEps;
    }

    public void setPropuestaEps(String propuestaEps) {
        this.propuestaEps = propuestaEps;
    }

    public String getPropuestaReclamante() {
        return propuestaReclamante;
    }

    public void setPropuestaReclamante(String propuestaReclamante) {
        this.propuestaReclamante = propuestaReclamante;
    }

    public String getPuntosAcuerdo() {
        return puntosAcuerdo;
    }

    public void setPuntosAcuerdo(String puntosAcuerdo) {
        this.puntosAcuerdo = puntosAcuerdo;
    }

    public String getPuntosDesacuerdo() {
        return puntosDesacuerdo;
    }

    public void setPuntosDesacuerdo(String puntosDesacuerdo) {
        this.puntosDesacuerdo = puntosDesacuerdo;
    }
    /*
    public boolean isExisteResolucion() {
        return existeResolucion;
    }

    public void setExisteResolucion(boolean existeResolucion) {
        this.existeResolucion = existeResolucion;
    }

    public Boolean isLiberarRecibos() {
        return liberarRecibos;
    }

    public void setLiberarRecibos(Boolean liberarRecibos) {
        this.liberarRecibos = liberarRecibos;
    } 
    */

    public Boolean getFlagTieneResolucion() {
        return flagTieneResolucion;
    }

    public void setFlagTieneResolucion(Boolean flagTieneResolucion) {
        this.flagTieneResolucion = flagTieneResolucion;
    }

    public Boolean getFlagLiberarRecibos() {
        return flagLiberarRecibos;
    }

    public void setFlagLiberarRecibos(Boolean flagLiberarRecibos) {
        this.flagLiberarRecibos = flagLiberarRecibos;
    }

    public Long getIdCorrReclamo() {
        return idCorrReclamo;
    }

    public void setIdCorrReclamo(Long idCorrReclamo) {
        this.idCorrReclamo = idCorrReclamo;
    }

    public String getDniNegociador() {
        return dniNegociador;
    }

    public void setDniNegociador(String dniNegociador) {
        this.dniNegociador = dniNegociador;
    }

    public String getNombresNegociador() {
        return nombresNegociador;
    }

    public void setNombresNegociador(String nombresNegociador) {
        this.nombresNegociador = nombresNegociador;
    }

    public Long getIdCorrRecursoReconsideracion() {
        return idCorrRecursoReconsideracion;
    }

    public void setIdCorrRecursoReconsideracion(Long idCorrRecursoReconsideracion) {
        this.idCorrRecursoReconsideracion = idCorrRecursoReconsideracion;
    }

    public Boolean getFlagClienteImpugna() {
        return flagClienteImpugna;
    }

    public void setFlagClienteImpugna(Boolean flagClienteImpugna) {
        this.flagClienteImpugna = flagClienteImpugna;
    }

    public Long getIdCorrNegociacionEdicionAutorizada() {
        return idCorrNegociacionEdicionAutorizada;
    }

    public void setIdCorrNegociacionEdicionAutorizada(Long idCorrNegociacionEdicionAutorizada) {
        this.idCorrNegociacionEdicionAutorizada = idCorrNegociacionEdicionAutorizada;
    }
    
    public List<NegociacionEdicionAutorizada> getListaNegociacionEdicionAutorizada() {
        return listaNegociacionEdicionAutorizada;
    }

    public void setListNegociacionEdicionAutorizada(List<NegociacionEdicionAutorizada> listaNegociacionEdicionAutorizada) {
        this.listaNegociacionEdicionAutorizada = listaNegociacionEdicionAutorizada;
    }
    
}
