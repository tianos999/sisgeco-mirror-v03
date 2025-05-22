/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package to;

import java.math.BigDecimal;
import java.math.BigInteger;


/**
 *
 * @author Roberto Carlos
 */
public class TO_GestionCobranzaSeguimiento {
    
    BigInteger numInscripcion;
    //String codCatastral;
    //String idTipoDocumentoT;
    //String desTipoDocumentoT;
    //String idCliente;
    String idCliente;
    String nombreCliente;
    String direccionPredio;
    //String idMedidor;
    Integer mesesDeudaInicial;    
    BigDecimal saldoInicial;
    BigDecimal totalSaldoInicial;
    Integer mesesDeudaActual;    
    BigDecimal saldoActual;
    BigDecimal totalSaldoActual;
    BigDecimal deudaCancelada;
    BigDecimal totalDeudaCancelada;
    BigDecimal eficienciaIndividual;
    BigDecimal eficienciaTotal;
    String desProvincia;
    String desDistrito;
    String desCategoria;
    Integer idSector;
    String zona;
    BigDecimal deudaMinima;
//    BigDecimal totalSuministos;
//    BigDecimal totalDeuda;
    String fechaRegistro;
    String desCaso;    
    Boolean flagArchivo;
    String nombreArchivo;

    public BigInteger getNumInscripcion() {
        return numInscripcion;
    }

    public void setNumInscripcion(BigInteger numInscripcion) {
        this.numInscripcion = numInscripcion;
    }

    public String getIdCliente() {
        return idCliente;
    }

    public void setIdCliente(String idCliente) {
        this.idCliente = idCliente;
    }
    
    public String getNombreCliente() {
        return nombreCliente;
    }

    public void setNombreCliente(String nombreCliente) {
        this.nombreCliente = nombreCliente;
    }

    public String getDireccionPredio() {
        return direccionPredio;
    }

    public void setDireccionPredio(String direccionPredio) {
        this.direccionPredio = direccionPredio;
    }

    public Integer getMesesDeudaInicial() {
        return mesesDeudaInicial;
    }

    public void setMesesDeudaInicial(Integer mesesDeudaInicial) {
        this.mesesDeudaInicial = mesesDeudaInicial;
    }

    public BigDecimal getSaldoInicial() {
        return saldoInicial;
    }

    public void setSaldoInicial(BigDecimal saldoInicial) {
        this.saldoInicial = saldoInicial;
    }

    public BigDecimal getTotalSaldoInicial() {
        return totalSaldoInicial;
    }

    public void setTotalSaldoInicial(BigDecimal totalSaldoInicial) {
        this.totalSaldoInicial = totalSaldoInicial;
    }

    public Integer getMesesDeudaActual() {
        return mesesDeudaActual;
    }

    public void setMesesDeudaActual(Integer mesesDeudaActual) {
        this.mesesDeudaActual = mesesDeudaActual;
    }

    public BigDecimal getSaldoActual() {
        return saldoActual;
    }

    public void setSaldoActual(BigDecimal saldoActual) {
        this.saldoActual = saldoActual;
    }

    public BigDecimal getTotalSaldoActual() {
        return totalSaldoActual;
    }

    public void setTotalSaldoActual(BigDecimal totalSaldoActual) {
        this.totalSaldoActual = totalSaldoActual;
    }

    public BigDecimal getDeudaCancelada() {
        return deudaCancelada;
    }

    public void setDeudaCancelada(BigDecimal deudaCancelada) {
        this.deudaCancelada = deudaCancelada;
    }

    public BigDecimal getTotalDeudaCancelada() {
        return totalDeudaCancelada;
    }

    public void setTotalDeudaCancelada(BigDecimal totalDeudaCancelada) {
        this.totalDeudaCancelada = totalDeudaCancelada;
    }

    public BigDecimal getEficienciaIndividual() {
        return eficienciaIndividual;
    }

    public void setEficienciaIndividual(BigDecimal eficienciaIndividual) {
        this.eficienciaIndividual = eficienciaIndividual;
    }

    public BigDecimal getEficienciaTotal() {
        return eficienciaTotal;
    }

    public void setEficienciaTotal(BigDecimal eficienciaTotal) {
        this.eficienciaTotal = eficienciaTotal;
    }  

    public String getDesProvincia() {
        return desProvincia;
    }

    public void setDesProvincia(String desProvincia) {
        this.desProvincia = desProvincia;
    }

    public String getDesDistrito() {
        return desDistrito;
    }

    public void setDesDistrito(String desDistrito) {
        this.desDistrito = desDistrito;
    }

    public String getDesCategoria() {
        return desCategoria;
    }

    public void setDesCategoria(String desCategoria) {
        this.desCategoria = desCategoria;
    }

    public Integer getIdSector() {
        return idSector;
    }

    public void setIdSector(Integer idSector) {
        this.idSector = idSector;
    }
    
    public BigDecimal getDeudaMinima() {
        return deudaMinima;
    }

    public void setDeudaMinima(BigDecimal deudaMinima) {
        this.deudaMinima = deudaMinima;
    }

    public String getZona() {
        return zona;
    }

    public void setZona(String zona) {
        this.zona = zona;
    }
    
    public String getFechaRegistro() {
        return fechaRegistro;
    }

    public void setFechaRegistro(String fechaRegistro) {
        this.fechaRegistro = fechaRegistro;
    }

    public String getDesCaso() {
        return desCaso;
    }

    public void setDesCaso(String desCaso) {
        this.desCaso = desCaso;
    }

    public Boolean getFlagArchivo() {
        return flagArchivo;
    }

    public void setFlagArchivo(Boolean flagArchivo) {
        this.flagArchivo = flagArchivo;
    }

    public String getNombreArchivo() {
        return nombreArchivo;
    }

    public void setNombreArchivo(String nombreArchivo) {
        this.nombreArchivo = nombreArchivo;
    }
    
}
