/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package to;

import java.math.BigDecimal;
import java.util.List;

/**
 *
 * @author pablojesus
 */
public class TO_DataConvenio {

    private long numInscripcion;
    private String nombreCliente;
    private TO_ObjetoTipo tipoDocumento;
    private TO_ObjetoTipo tipoConvenio;
    private String numeroDocumento;
    private String direccionPredio;
    private long numConvenio;
    private String fechaFinanciamiento;
    private String descFuenteFinanciamiento;
    private String idFuenteFinanciamiento;
    private int numeroCuotas;
    private BigDecimal total;
    private BigDecimal saldoPendiente;
    private List<TO_Cuota> listaCuotas;
    private String cod_catastral;
    private String estadoSuministro;
    private String tipoSuministro;
    private String tipoServicio;
    private TO_ObjetoTipo estadoConvenio;
    private Double interes;
    private List<TO_ObjetoTipo> listCategorias;
    private List<TO_RecibosConvenio> listaRecibosConvenio;
    
    public TO_DataConvenio() {
    }
    
    public Double getInteres(){
        return interes;
    }
    
    public void setInteres(Double interes){
        this.interes = interes;
    }

    public String getDescFuenteFinanciamiento() {
        return descFuenteFinanciamiento;
    }

    public String getCod_catastral() {
        return cod_catastral;
    }

    public void setCod_catastral(String cod_catastral) {
        this.cod_catastral = cod_catastral;
    }

    public void setDescFuenteFinanciamiento(String descFuenteFinanciamiento) {
        this.descFuenteFinanciamiento = descFuenteFinanciamiento;
    }

    public String getFechaFinanciamiento() {
        return fechaFinanciamiento;
    }

    public void setFechaFinanciamiento(String fechaFinanciamiento) {
        this.fechaFinanciamiento = fechaFinanciamiento;
    }

    public String getIdFuenteFinanciamiento() {
        return idFuenteFinanciamiento;
    }

    public void setIdFuenteFinanciamiento(String idFuenteFinanciamiento) {
        this.idFuenteFinanciamiento = idFuenteFinanciamiento;
    }

    public TO_ObjetoTipo getTipoDocumento() {
        return tipoDocumento;
    }

    public void setTipoDocumento(TO_ObjetoTipo tipoDocumento) {
        this.tipoDocumento = tipoDocumento;
    }

    public List<TO_Cuota> getListaCuotas() {
        return listaCuotas;
    }

    public void setListaCuotas(List<TO_Cuota> listaCuotas) {
        this.listaCuotas = listaCuotas;
    }

    public String getNombreCliente() {
        return nombreCliente;
    }

    public void setNombreCliente(String nombreCliente) {
        this.nombreCliente = nombreCliente;
    }

    public long getNumConvenio() {
        return numConvenio;
    }

    public void setNumConvenio(long numConvenio) {
        this.numConvenio = numConvenio;
    }

    public long getNumInscripcion() {
        return numInscripcion;
    }

    public void setNumInscripcion(long numInscripcion) {
        this.numInscripcion = numInscripcion;
    }

    public int getNumeroCuotas() {
        return numeroCuotas;
    }

    public void setNumeroCuotas(int numeroCuotas) {
        this.numeroCuotas = numeroCuotas;
    }

    public String getNumeroDocumento() {
        return numeroDocumento;
    }

    public void setNumeroDocumento(String numeroDocumento) {
        this.numeroDocumento = numeroDocumento;
    }

    public BigDecimal getSaldoPendiente() {
        return saldoPendiente;
    }

    public void setSaldoPendiente(BigDecimal saldoPendiente) {
        this.saldoPendiente = saldoPendiente;
    }

    public BigDecimal getTotal() {
        return total;
    }

    public void setTotal(BigDecimal total) {
        this.total = total;
    }

    public String getDireccionPredio() {
        return direccionPredio;
    }

    public void setDireccionPredio(String direccionPredio) {
        this.direccionPredio = direccionPredio;
    }

    public String getEstadoSuministro() {
        return estadoSuministro;
    }

    public void setEstadoSuministro(String estadoSuministro) {
        this.estadoSuministro = estadoSuministro;
    }

    public String getTipoServicio() {
        return tipoServicio;
    }

    public void setTipoServicio(String tipoServicio) {
        this.tipoServicio = tipoServicio;
    }

    public String getTipoSuministro() {
        return tipoSuministro;
    }

    public void setTipoSuministro(String tipoSuministro) {
        this.tipoSuministro = tipoSuministro;
    }

    public TO_ObjetoTipo getEstadoConvenio() {
        return estadoConvenio;
    }

    public void setEstadoConvenio(TO_ObjetoTipo estadoConvenio) {
        this.estadoConvenio = estadoConvenio;
    }

    public TO_ObjetoTipo getTipoConvenio() {
        return tipoConvenio;
    }

    public void setTipoConvenio(TO_ObjetoTipo tipoConvenio) {
        this.tipoConvenio = tipoConvenio;
    }

    public List<TO_ObjetoTipo> getListCategorias() {
        return listCategorias;
    }

    public void setListCategorias(List<TO_ObjetoTipo> listCategorias) {
        this.listCategorias = listCategorias;
    }

    public List<TO_RecibosConvenio> getListaRecibosConvenio() {
        return listaRecibosConvenio;
    }

    public void setListaRecibosConvenio(List<TO_RecibosConvenio> listaRecibosConvenio) {
        this.listaRecibosConvenio = listaRecibosConvenio;
    }
}
