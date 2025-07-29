/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package to;

import java.io.Serializable;
import java.math.BigDecimal;
import java.util.List;
import pojo.entity.me_TableBeanBinding_DataLecturaAnteriorParaCriticar;

/**
 *
 * @author kelly
 */
public class TO_SuministroHeader implements Serializable {

    private Long numInscripcion;
    private String idTipoServicio;
    private String descTipoServicio;
    private String descTipoSuministro;
    private String idTipoSuministro;
    private String nombreCliente;
    private String direccionPredio;
    private int provincia;
    private int distrito;
    private String codCatastral;
    private boolean habilitado;
    private String servicioFaltante;
    private String descTipoServFact;
    private String descTipoServExist;
    private long numSolicitud;
    private long numFactibilidad;
    private Integer tipoFactibilidad;
    private String descripcionEstablecimiento;
    private String descTipoDocumentoT;
    private String idTipoDocumentoT;
    private String numeroDocumento;
    private String dni_cliente;
    private String idTipoUsoT;
    private String descTipoUsoT;
    private String idTipoEdificacionT;
    private String descTipoEdificacionT;
    private String descGrupo;
    private Integer idNumContrato;
    private Boolean flagVentaAguaCredito;
    private Integer volumenMinimoVAC;
    private Integer volumenMaximoVAC;
    private String observacionesVentaAguaCredito;
    private TO_SuministroCorte toSuministroCorte;
    private Boolean esConexionMasiva;
    private String idOrigenConexionAguaT;
    private String idOrigenConexionDesagueT;
    private Boolean flagTipoDesechoIndustrial;
    private String cadenaCategoriasAbreviatVigente;
    private String ciclo;
    private String numMedidor;
    private String idEstadoPredioT;
    private String desEstadoPredioT;    
    private String idSituacionConeAguaT;
    private String situacionConeAgua;
    private String idSituacionConeDesagueT;        
    private String situacionConeDesague;        
    private String idConexionEspecialT;
    private BigDecimal saldo;
    private Boolean flagTieneDeuda;
    private String fechaConexionAgua;    
    private String fechaConexionDesague;
    private Long tiempoMesesConexionAgua;
    private Long tiempoMesesConexionDesague;
    private TO_Direccion toDireccionPredio;
    private Long numPredio;
    private Boolean flagCompartePredio;
    private int volumenPromedioSuministro;
    private List<Long> otrosSuministrosConPredio;//Asigna a otro suministro con el comparte el mismo predio
    private me_TableBeanBinding_DataLecturaAnteriorParaCriticar meAnteriorParaCriticar;
    private Boolean independizacion;
    private Integer idCorrCategoria; // Si tuviera más de una categoria seria la prooritaria
    private String descCategoria;
    private String descProvincia;
    private String descDistrito;
    
    public Integer getTipoFactibilidad() {
        return tipoFactibilidad;
    }

    public void setTipoFactibilidad(Integer tipoFactibilidad) {
        this.tipoFactibilidad = tipoFactibilidad;
    }

    public String getDni_cliente() {
        return dni_cliente;
    }

    public void setDni_cliente(String dni_cliente) {
        this.dni_cliente = dni_cliente;
    }

    public long getNumFactibilidad() {
        return numFactibilidad;
    }

    public void setNumFactibilidad(long numFactibilidad) {
        this.numFactibilidad = numFactibilidad;
    }

    public long getNumSolicitud() {
        return numSolicitud;
    }

    public void setNumSolicitud(long numSolicitud) {
        this.numSolicitud = numSolicitud;
    }

    public String getDescTipoServExist() {
        return descTipoServExist;
    }

    public void setDescTipoServExist(String descTipoServExist) {
        this.descTipoServExist = descTipoServExist;
    }

    public String getDescTipoServFact() {
        return descTipoServFact;
    }

    public void setDescTipoServFact(String descTipoServFact) {
        this.descTipoServFact = descTipoServFact;
    }

    public boolean isHabilitado() {
        return habilitado;
    }

    public void setHabilitado(boolean habilitado) {
        this.habilitado = habilitado;
    }

    public String getDescTipoServicio() {
        return descTipoServicio;
    }

    public void setDescTipoServicio(String descTipoServicio) {
        this.descTipoServicio = descTipoServicio;
    }

    public String getDescTipoSuministro() {
        return descTipoSuministro;
    }

    public void setDescTipoSuministro(String descTipoSuministro) {
        this.descTipoSuministro = descTipoSuministro;
    }

    public String getDireccionPredio() {
        return direccionPredio;
    }

    public void setDireccionPredio(String direccionPredio) {
        this.direccionPredio = direccionPredio;
    }

    public int getDistrito() {
        return distrito;
    }

    public void setDistrito(int distrito) {
        this.distrito = distrito;
    }

    public String getIdTipoServicio() {
        return idTipoServicio;
    }

    public void setIdTipoServicio(String idTipoServicio) {
        this.idTipoServicio = idTipoServicio;
    }

    public String getIdTipoSuministro() {
        return idTipoSuministro;
    }

    public void setIdTipoSuministro(String idTipoSuministro) {
        this.idTipoSuministro = idTipoSuministro;
    }

    public String getNombreCliente() {
        return nombreCliente;
    }

    public void setNombreCliente(String nombreCliente) {
        this.nombreCliente = nombreCliente;
    }

    public Long getNumInscripcion() {
        return numInscripcion;
    }

    public void setNumInscripcion(Long numInscripcion) {
        this.numInscripcion = numInscripcion;
    }

    public int getProvincia() {
        return provincia;
    }

    public void setProvincia(int provincia) {
        this.provincia = provincia;
    }

    public String getCodCatastral() {
        return codCatastral;
    }

    public void setCodCatastral(String codCatastral) {
        this.codCatastral = codCatastral;
    }

    public String getServicioFaltante() {
        return servicioFaltante;
    }

    public void setServicioFaltante(String servicioFaltante) {
        this.servicioFaltante = servicioFaltante;
    }

    public String getDescripcionEstablecimiento() {
        return descripcionEstablecimiento;
    }

    public void setDescripcionEstablecimiento(String descripcionEstablecimiento) {
        this.descripcionEstablecimiento = descripcionEstablecimiento;
    }

    public String getDescTipoDocumentoT() {
        return descTipoDocumentoT;
    }

    public void setDescTipoDocumentoT(String descTipoDocumentoT) {
        this.descTipoDocumentoT = descTipoDocumentoT;
    }

    public String getIdTipoDocumentoT() {
        return idTipoDocumentoT;
    }

    public void setIdTipoDocumentoT(String idTipoDocumentoT) {
        this.idTipoDocumentoT = idTipoDocumentoT;
    }

    public String getNumeroDocumento() {
        return numeroDocumento;
    }

    public void setNumeroDocumento(String numeroDocumento) {
        this.numeroDocumento = numeroDocumento;
    }

    public String getIdTipoEdificacionT() {
        return idTipoEdificacionT;
    }

    public void setIdTipoEdificacionT(String idTipoEdificacionT) {
        this.idTipoEdificacionT = idTipoEdificacionT;
    }

    public String getIdTipoUsoT() {
        return idTipoUsoT;
    }

    public void setIdTipoUsoT(String idTipoUsoT) {
        this.idTipoUsoT = idTipoUsoT;
    }

    public String getDescGrupo() {
        return descGrupo;
    }

    public void setDescGrupo(String descGrupo) {
        this.descGrupo = descGrupo;
    }

    public String getDescTipoEdificacionT() {
        return descTipoEdificacionT;
    }

    public void setDescTipoEdificacionT(String descTipoEdificacionT) {
        this.descTipoEdificacionT = descTipoEdificacionT;
    }

    public String getDescTipoUsoT() {
        return descTipoUsoT;
    }

    public void setDescTipoUsoT(String descTipoUsoT) {
        this.descTipoUsoT = descTipoUsoT;
    }

    public Integer getIdNumContrato() {
        return idNumContrato;
    }

    public void setIdNumContrato(Integer idNumContrato) {
        this.idNumContrato = idNumContrato;
    }

    public Boolean getFlagVentaAguaCredito() {
        return flagVentaAguaCredito;
    }

    public void setFlagVentaAguaCredito(Boolean flagVentaAguaCredito) {
        this.flagVentaAguaCredito = flagVentaAguaCredito;
    }

    public Integer getVolumenMaximoVAC() {
        return volumenMaximoVAC;
    }

    public void setVolumenMaximoVAC(Integer volumenMaximoVAC) {
        this.volumenMaximoVAC = volumenMaximoVAC;
    }

    public Integer getVolumenMinimoVAC() {
        return volumenMinimoVAC;
    }

    public void setVolumenMinimoVAC(Integer volumenMinimoVAC) {
        this.volumenMinimoVAC = volumenMinimoVAC;
    }

    public void setObservacionesVentaAguaCredito(String observacionesVentaAguaCredito) {
        this.observacionesVentaAguaCredito = observacionesVentaAguaCredito;
    }

    public String getObservacionesVentaAguaCredito() {
        return observacionesVentaAguaCredito;
    }

    public void setToSuministroCorte(TO_SuministroCorte toSuministroCorte) {
        this.toSuministroCorte = toSuministroCorte;
    }

    public TO_SuministroCorte getToSuministroCorte() {
        return toSuministroCorte;
    }

    public Boolean getEsConexionMasiva() {
        return esConexionMasiva;
    }

    public void setEsConexionMasiva(Boolean esConexionMasiva) {
        this.esConexionMasiva = esConexionMasiva;
    }

    public String getIdOrigenConexionAguaT() {
        return idOrigenConexionAguaT;
    }

    public void setIdOrigenConexionAguaT(String idOrigenConexionAguaT) {
        this.idOrigenConexionAguaT = idOrigenConexionAguaT;
    }

    public String getIdOrigenConexionDesagueT() {
        return idOrigenConexionDesagueT;
    }

    public void setIdOrigenConexionDesagueT(String idOrigenConexionDesagueT) {
        this.idOrigenConexionDesagueT = idOrigenConexionDesagueT;
    }

    public Boolean getFlagTipoDesechoIndustrial() {
        return flagTipoDesechoIndustrial;
    }

    public void setFlagTipoDesechoIndustrial(Boolean flagTipoDesechoIndustrial) {
        this.flagTipoDesechoIndustrial = flagTipoDesechoIndustrial;
    }

    public String getCadenaCategoriasAbreviatVigente() {
        return cadenaCategoriasAbreviatVigente;
    }

    public void setCadenaCategoriasAbreviatVigente(String cadenaCategoriasAbreviatVigente) {
        this.cadenaCategoriasAbreviatVigente = cadenaCategoriasAbreviatVigente;
    }

    public String getCiclo() {
        return ciclo;
    }

    public void setCiclo(String ciclo) {
        this.ciclo = ciclo;
    }

    public String getNumMedidor() {
        return numMedidor;
    }

    public void setNumMedidor(String numMedidor) {
        this.numMedidor = numMedidor;
    }

    public String getIdEstadoPredioT() {
        return idEstadoPredioT;
    }

    public void setIdEstadoPredioT(String idEstadoPredioT) {
        this.idEstadoPredioT = idEstadoPredioT;
    }

    public String getDesEstadoPredioT() {
        return desEstadoPredioT;
    }

    public void setDesEstadoPredioT(String desEstadoPredioT) {
        this.desEstadoPredioT = desEstadoPredioT;
    }        

    public String getIdSituacionConeAguaT() {
        return idSituacionConeAguaT;
    }

    public void setIdSituacionConeAguaT(String idSituacionConeAguaT) {
        this.idSituacionConeAguaT = idSituacionConeAguaT;
    }

    public String getIdSituacionConeDesagueT() {
        return idSituacionConeDesagueT;
    }

    public void setIdSituacionConeDesagueT(String idSituacionConeDesagueT) {
        this.idSituacionConeDesagueT = idSituacionConeDesagueT;
    }
    
    public String getSituacionConeAgua() {
        return situacionConeAgua;
    }

    public void setSituacionConeAgua(String situacionConeAgua) {
        this.situacionConeAgua = situacionConeAgua;
    }
    public String getSituacionConeDesague() {
        return situacionConeDesague;
    }

    public void setSituacionConeDesague(String situacionConeDesague) {
        this.situacionConeDesague = situacionConeDesague;
    }
    
    public BigDecimal getSaldo() {
        return saldo;
    }

    public void setSaldo(BigDecimal saldo) {
        this.saldo = saldo;
    }

    public Boolean getFlagTieneDeuda() {
        return flagTieneDeuda;
    }

    public void setFlagTieneDeuda(Boolean flagTieneDeuda) {
        this.flagTieneDeuda = flagTieneDeuda;
    }

    public String getFechaConexionAgua() {
        return fechaConexionAgua;
    }

    public void setFechaConexionAgua(String fechaConexionAgua) {
        this.fechaConexionAgua = fechaConexionAgua;
    }

    public String getFechaConexionDesague() {
        return fechaConexionDesague;
    }

    public void setFechaConexionDesague(String fechaConexionDesague) {
        this.fechaConexionDesague = fechaConexionDesague;
    }
    
    public Long getTiempoMesesConexionAgua() {
        return tiempoMesesConexionAgua;
    }

    public void setTiempoMesesConexionAgua(Long tiempoMesesConexionAgua) {
        this.tiempoMesesConexionAgua = tiempoMesesConexionAgua;
    }

    public Long getTiempoMesesConexionDesague() {
        return tiempoMesesConexionDesague;
    }

    public void setTiempoMesesConexionDesague(Long tiempoMesesConexionDesague) {
        this.tiempoMesesConexionDesague = tiempoMesesConexionDesague;
    }

    public TO_Direccion getToDireccionPredio() {
        return toDireccionPredio;
    }

    public void setToDireccionPredio(TO_Direccion toDireccionPredio) {
        this.toDireccionPredio = toDireccionPredio;
    }

    public Long getNumPredio() {
        return numPredio;
    }

    public void setNumPredio(Long numPredio) {
        this.numPredio = numPredio;
    }

    public Boolean getFlagCompartePredio() {
        return flagCompartePredio;
    }

    public void setFlagCompartePredio(Boolean flagCompartePredio) {
        this.flagCompartePredio = flagCompartePredio;
    }

    public List<Long> getOtrosSuministrosConPredio() {
        return otrosSuministrosConPredio;
    }

    public void setOtrosSuministrosConPredio(List<Long> otrosSuministrosConPredio) {
        this.otrosSuministrosConPredio = otrosSuministrosConPredio;
    }

    public String getIdConexionEspecialT() {
        return idConexionEspecialT;
    }

    public void setIdConexionEspecialT(String idConexionEspecialT) {
        this.idConexionEspecialT = idConexionEspecialT;
    }

    public me_TableBeanBinding_DataLecturaAnteriorParaCriticar getMeAnteriorParaCriticar() {
        return meAnteriorParaCriticar;
    }

    public void setMeAnteriorParaCriticar(me_TableBeanBinding_DataLecturaAnteriorParaCriticar meAnteriorParaCriticar) {
        this.meAnteriorParaCriticar = meAnteriorParaCriticar;
    }

    public int getVolumenPromedioSuministro() {
        return volumenPromedioSuministro;
    }

    public void setVolumenPromedioSuministro(int volumenPromedioSuministro) {
        this.volumenPromedioSuministro = volumenPromedioSuministro;
    }

    public Boolean getIndependizacion() {
        return independizacion;
    }

    public void setIndependizacion(Boolean independizacion) {
        this.independizacion = independizacion;
    }
    
    public Integer getIdCorrCategoria() {
        return idCorrCategoria;
    }

    public void setIdCorrCategoria(Integer idCorrCategoria) {
        this.idCorrCategoria = idCorrCategoria;
    }

    public String getDescCategoria() {
        return descCategoria;
    }

    public void setDescCategoria(String descCategoria) {
        this.descCategoria = descCategoria;
    }

    public String getDescProvincia() {
        return descProvincia;
    }

    public void setDescProvincia(String descProvincia) {
        this.descProvincia = descProvincia;
    }

    public String getDescDistrito() {
        return descDistrito;
    }

    public void setDescDistrito(String descDistrito) {
        this.descDistrito = descDistrito;
    }
    
    @Override
    public String toString() {
        return "TO_SuministroHeader{" + "numPredio=" + numPredio + ", flagCompartePredio=" + flagCompartePredio + ", otrosSuministrosConPredio=" + otrosSuministrosConPredio + '}';
    }
       
}
