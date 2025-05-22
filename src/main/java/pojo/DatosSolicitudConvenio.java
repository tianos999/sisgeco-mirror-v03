/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package pojo;

import java.io.Serializable;
import java.math.BigDecimal;
import java.util.List;

/**
 *
 * @author Pk
 */
public class DatosSolicitudConvenio implements Serializable{
    //pojo atributos que no tienes datoscomplementarios  se necesitan  para guardar "public"."tb_solicitud_servicio_convenio" 
    private long numInscripcion;
    //NUEVOS CAMPOS PARA TITULAR
    private String idTipoDocumentoTitularT;
    private String idTitular;    
    private String nombreTitular;
    private String apellidoPaternoTitular;
    private String apellidoMaternoTitular;        
    
    private String nombreCompletoTitular;    
    private String digitoVerificador;        
    private int idCorrCategoria;
    
    private String idTipoFiliacionT;
    private String filiciacionOtro;   
    private BigDecimal tam;
    private BigDecimal tasa;
    private Long idCorrConvenioAnterior;
    private BigDecimal montoConvenioAnterior;
    private int numRecibos;
    private BigDecimal montoTotalRecibos;
    private BigDecimal minCuotaInicial;
    private int maxNumeroCuotas;
    private BigDecimal montoCuotaInicial;
    private int numCuotas;
    private BigDecimal montoCuota;
    private BigDecimal montoCuotaFija;    
    private BigDecimal montoSaldo;
    private int numDocumentosAdjuntos;
    private String Observacion;
    private boolean flagAceptaNotificadoEmail;
//    private boolean flagSolicitaFacilidadesPago;
    private List<DatosDocumentosAdjuntos> listaDocumentosAdjuntos;    
    private List<Long> listaRecibos;    

    public long getNumInscripcion() {
        return numInscripcion;
    }

    public void setNumInscripcion(long numInscripcion) {
        this.numInscripcion = numInscripcion;
    }   

    public String getIdTipoDocumentoTitularT() {
        return idTipoDocumentoTitularT;
    }

    public void setIdTipoDocumentoTitularT(String idTipoDocumentoTitularT) {
        this.idTipoDocumentoTitularT = idTipoDocumentoTitularT;
    }

    public String getIdTitular() {
        return idTitular;
    }

    public void setIdTitular(String idTitular) {
        this.idTitular = idTitular;
    }

    public String getNombreTitular() {
        return nombreTitular;
    }

    public void setNombreTitular(String nombreTitular) {
        this.nombreTitular = nombreTitular;
    }

    public String getApellidoPaternoTitular() {
        return apellidoPaternoTitular;
    }

    public void setApellidoPaternoTitular(String apellidoPaternoTitular) {
        this.apellidoPaternoTitular = apellidoPaternoTitular;
    }

    public String getApellidoMaternoTitular() {
        return apellidoMaternoTitular;
    }

    public void setApellidoMaternoTitular(String apellidoMaternoTitular) {
        this.apellidoMaternoTitular = apellidoMaternoTitular;
    }
    
    public String getNombreCompletoTitular() {
        return nombreCompletoTitular;
    }

    public void setNombreCompletoTitular(String nombreCompletoTitular) {
        this.nombreCompletoTitular = nombreCompletoTitular;
    }

    public String getDigitoVerificador() {
        return digitoVerificador;
    }

    public void setDigitoVerificador(String digitoVerificador) {
        this.digitoVerificador = digitoVerificador;
    }

    public int getIdCorrCategoria() {
        return idCorrCategoria;
    }

    public void setIdCorrCategoria(int idCorrCategoria) {
        this.idCorrCategoria = idCorrCategoria;
    }   
    
    public String getIdTipoFiliacionT() {
        return idTipoFiliacionT;
    }

    public void setIdTipoFiliacionT(String idTipoFiliacionT) {
        this.idTipoFiliacionT = idTipoFiliacionT;
    }

    public String getFiliciacionOtro() {
        return filiciacionOtro;
    }

    public void setFiliciacionOtro(String filiciacionOtro) {
        this.filiciacionOtro = filiciacionOtro;
    }

    public BigDecimal getTam() {
        return tam;
    }

    public void setTam(BigDecimal tam) {
        this.tam = tam;
    }
    
    public BigDecimal getTasa() {
        return tasa;
    }

    public void setTasa(BigDecimal tasa) {
        this.tasa = tasa;
    }

    public Long getIdCorrConvenioAnterior() {
        return idCorrConvenioAnterior;
    }

    public void setIdCorrConvenioAnterior(Long idCorrConvenioAnterior) {
        this.idCorrConvenioAnterior = idCorrConvenioAnterior;
    }

    public BigDecimal getMontoConvenioAnterior() {
        return montoConvenioAnterior;
    }

    public void setMontoConvenioAnterior(BigDecimal montoConvenioAnterior) {
        this.montoConvenioAnterior = montoConvenioAnterior;
    }    

    public int getNumRecibos() {
        return numRecibos;
    }

    public void setNumRecibos(int numRecibos) {
        this.numRecibos = numRecibos;
    }

    public BigDecimal getMontoTotalRecibos() {
        return montoTotalRecibos;
    }

    public void setMontoTotalRecibos(BigDecimal montoTotalRecibos) {
        this.montoTotalRecibos = montoTotalRecibos;
    }

    public BigDecimal getMinCuotaInicial() {
        return minCuotaInicial;
    }

    public void setMinCuotaInicial(BigDecimal minCuotaInicial) {
        this.minCuotaInicial = minCuotaInicial;
    }
    
    public int getMaxNumeroCuotas() {
        return maxNumeroCuotas;
    }

    public void setMaxNumeroCuotas(int maxNumeroCuotas) {
        this.maxNumeroCuotas = maxNumeroCuotas;
    }

    public BigDecimal getMontoCuotaInicial() {
        return montoCuotaInicial;
    }

    public void setMontoCuotaInicial(BigDecimal montoCuotaInicial) {
        this.montoCuotaInicial = montoCuotaInicial;
    }

    public int getNumCuotas() {
        return numCuotas;
    }

    public void setNumCuotas(int numCuotas) {
        this.numCuotas = numCuotas;
    }

    public BigDecimal getMontoCuota() {
        return montoCuota;
    }

    public void setMontoCuota(BigDecimal montoCuota) {
        this.montoCuota = montoCuota;
    }

    public BigDecimal getMontoCuotaFija() {
        return montoCuotaFija;
    }

    public void setMontoCuotaFija(BigDecimal montoCuotaFija) {
        this.montoCuotaFija = montoCuotaFija;
    }

    public BigDecimal getMontoSaldo() {
        return montoSaldo;
    }

    public void setMontoSaldo(BigDecimal montoSaldo) {
        this.montoSaldo = montoSaldo;
    }

    public int getNumDocumentosAdjuntos() {
        return numDocumentosAdjuntos;
    }

    public void setNumDocumentosAdjuntos(int numDocumentosAdjuntos) {
        this.numDocumentosAdjuntos = numDocumentosAdjuntos;
    }
    
    public String getObservacion() {
        return Observacion;
    }

    public void setObservacion(String Observacion) {
        this.Observacion = Observacion;
    }

    public boolean getFlagAceptaNotificadoEmail() {
        return flagAceptaNotificadoEmail;
    }

    public void setFlagAceptaNotificadoEmail(boolean flagAceptaNotificadoEmail) {
        this.flagAceptaNotificadoEmail = flagAceptaNotificadoEmail;
    }

//    public boolean getFlagSolicitaFacilidadesPago() {
//        return flagSolicitaFacilidadesPago;
//    }
//
//    public void setFlagSolicitaFacilidadesPago(boolean flagSolicitaFacilidadesPago) {
//        this.flagSolicitaFacilidadesPago = flagSolicitaFacilidadesPago;
//    }
    
    public List<DatosDocumentosAdjuntos> getListaDocumentosAdjuntos() {
        return listaDocumentosAdjuntos;
    }

    public void setListaDocumentosAdjuntos(List<DatosDocumentosAdjuntos> listaDocumentosAdjuntos) {
        this.listaDocumentosAdjuntos = listaDocumentosAdjuntos;
    }

    public List<Long> getListaRecibos() {
        return listaRecibos;
    }

    public void setListaRecibos(List<Long> listaRecibos) {
        this.listaRecibos = listaRecibos;
    }    
}
