/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package pojo;

import java.math.BigDecimal;
import java.util.List;
import to.TO_Cliente;
import to.TO_ObjetoTipo;
import to.TO_ParametroCarteraDetalle;
import to.TO_ReciboFacturacion;
import to.TO_Servicio;
import to.TO_SuministroHeader;

/**
 *
 * @author pablojesus
 */
public class RespuestaData {

    private TO_SuministroHeader suministroHeader;    
    private TO_Cliente cliente;
    private String mensaje;
    private List<TO_ObjetoTipo> listCategorias;
    private Boolean flagAutorizaCuotaInicial;
    private Boolean flagAutorizaNumeroCuotas;
    private Boolean flagPermiteUnRecibo;    
    private BigDecimal totalDeuda;//Incluído el monto del convenio activo
    private BigDecimal totalDeudaSinMontoNoNegociable;//Incluído el monto del convenio activo
    private BigDecimal saldoSuministro;
    private BigDecimal diferenciaSaldoDeuda;
    private int maximoCuotasPermitidas; //Para el caso de convenios por DU    
    private int totalRecibos; //Incluídos los convenios anteriores.    
    private Long numSolicitud;    
    private String emailEPS;
    private int maximoTamanoArchivoSubirMB;
    private String documentosAdjuntosParaEmail;    
    private TO_ParametroCarteraDetalle parametroCarteraDetalle;
    private List<TO_Servicio> listaServiciosCortes;    
    private List<TableBeanBinding_ConveniosSuministro> listaConveniosActivos;
    private List<TO_ReciboFacturacion> listaReciboFacturacion;    
    private List<DatosDocumentosAdjuntos> listaDocumentosAdjuntos;
    private Long idCorrFraccionamientoAgregarRecibos;
    private int cuotasMaximasAGenerar;
    private int numCuotasPendientesFraccionamiento;
    private  BigDecimal montoInteresMoratorioCalculadoSuministro;
    private  BigDecimal montoInteresMoratorioIncluidoSuministro;
    private boolean flagEsInstitucionEducativa;
    
    public RespuestaData() {
    }

    public TO_SuministroHeader getSuministroHeader() {
        return suministroHeader;
    }

    public void setSuministroHeader(TO_SuministroHeader suministroHeader) {
        this.suministroHeader = suministroHeader;
    }

    public void setListaReciboFacturacion(List<TO_ReciboFacturacion> listaReciboFacturacion) {
        this.listaReciboFacturacion = listaReciboFacturacion;
    }

    public List<TO_ReciboFacturacion> getListaReciboFacturacion() {
        return listaReciboFacturacion;
    }

    public TO_Cliente getCliente() {
        return cliente;
    }

    public void setCliente(TO_Cliente cliente) {
        this.cliente = cliente;
    }

    public String getMensaje() {
        return mensaje;
    }

    public void setMensaje(String mensaje) {
        this.mensaje = mensaje;
    }

    public List<TO_ObjetoTipo> getListCategorias() {
        return listCategorias;
    }

    public void setListCategorias(List<TO_ObjetoTipo> listCategorias) {
        this.listCategorias = listCategorias;
    }

    public Boolean getFlagAutorizaCuotaInicial() {
        return flagAutorizaCuotaInicial;
    }

    public void setFlagAutorizaCuotaInicial(Boolean flagAutorizaCuotaInicial) {
        this.flagAutorizaCuotaInicial = flagAutorizaCuotaInicial;
    }

    public Boolean getFlagAutorizaNumeroCuotas() {
        return flagAutorizaNumeroCuotas;
    }

    public void setFlagAutorizaNumeroCuotas(Boolean flagAutorizaNumeroCuotas) {
        this.flagAutorizaNumeroCuotas = flagAutorizaNumeroCuotas;
    }

    public Boolean getFlagPermiteUnRecibo() {
        return flagPermiteUnRecibo;
    }

    public void setFlagPermiteUnRecibo(Boolean flagPermiteUnRecibo) {
        this.flagPermiteUnRecibo = flagPermiteUnRecibo;
    }

    public List<TO_Servicio> getListaServiciosCortes() {
        return listaServiciosCortes;
    }

    public void setListaServiciosCortes(List<TO_Servicio> listaServiciosCortes) {
        this.listaServiciosCortes = listaServiciosCortes;
    }

    public List<TableBeanBinding_ConveniosSuministro> getListaConveniosActivos() {
        return listaConveniosActivos;
    }

    public void setListaConveniosActivos(List<TableBeanBinding_ConveniosSuministro> listaConveniosActivos) {
        this.listaConveniosActivos = listaConveniosActivos;
    }
    
    public BigDecimal getTotalDeuda() {
        return totalDeuda;
    }

    public void setTotalDeuda(BigDecimal totalDeuda) {
        this.totalDeuda = totalDeuda;
    }

    public BigDecimal getTotalDeudaSinMontoNoNegociable() {
        return totalDeudaSinMontoNoNegociable;
    }

    public void setTotalDeudaSinMontoNoNegociable(BigDecimal totalDeudaSinMontoNoNegociable) {
        this.totalDeudaSinMontoNoNegociable = totalDeudaSinMontoNoNegociable;
    }
    
    public BigDecimal getSaldoSuministro() {
        return saldoSuministro;
    }

    public void setSaldoSuministro(BigDecimal saldoSuministro) {
        this.saldoSuministro = saldoSuministro;
    }    

    public BigDecimal getDiferenciaSaldoDeuda() {
        return diferenciaSaldoDeuda;
    }

    public void setDiferenciaSaldoDeuda(BigDecimal diferenciaSaldoDeuda) {
        this.diferenciaSaldoDeuda = diferenciaSaldoDeuda;
    }

    public int getMaximoCuotasPermitidas() {
        return maximoCuotasPermitidas;
    }

    public void setMaximoCuotasPermitidas(int maximoCuotasPermitidas) {
        this.maximoCuotasPermitidas = maximoCuotasPermitidas;
    }

    public int getTotalRecibos() {
        return totalRecibos;
    }

    public void setTotalRecibos(int totalRecibos) {
        this.totalRecibos = totalRecibos;
    }
        
    public TO_ParametroCarteraDetalle getParametroCarteraDetalle() {
        return parametroCarteraDetalle;
    }

    public void setParametroCarteraDetalle(TO_ParametroCarteraDetalle parametroCarteraDetalle) {
        this.parametroCarteraDetalle = parametroCarteraDetalle;
    }

    public Long getNumSolicitud() {
        return numSolicitud;
    }

    public void setNumSolicitud(Long numSolicitud) {
        this.numSolicitud = numSolicitud;
    }

    public String getEmailEPS() {
        return emailEPS;
    }

    public void setEmailEPS(String emailEPS) {
        this.emailEPS = emailEPS;
    }

    public int getMaximoTamanoArchivoSubirMB() {
        return maximoTamanoArchivoSubirMB;
    }

    public void setMaximoTamanoArchivoSubirMB(int maximoTamanoArchivoSubirMB) {
        this.maximoTamanoArchivoSubirMB = maximoTamanoArchivoSubirMB;
    }

    public String getDocumentosAdjuntosParaEmail() {
        return documentosAdjuntosParaEmail;
    }

    public void setDocumentosAdjuntosParaEmail(String documentosAdjuntosParaEmail) {
        this.documentosAdjuntosParaEmail = documentosAdjuntosParaEmail;
    }
    
    public List<DatosDocumentosAdjuntos> getListaDocumentosAdjuntos() {
        return listaDocumentosAdjuntos;
    }

    public void setListaDocumentosAdjuntos(List<DatosDocumentosAdjuntos> listaDocumentosAdjuntos) {
        this.listaDocumentosAdjuntos = listaDocumentosAdjuntos;
    }

    public Long getIdCorrFraccionamientoAgregarRecibos() {
        return idCorrFraccionamientoAgregarRecibos;
    }

    public void setIdCorrFraccionamientoAgregarRecibos(Long idCorrFraccionamientoAgregarRecibos) {
        this.idCorrFraccionamientoAgregarRecibos = idCorrFraccionamientoAgregarRecibos;
    }

    public int getCuotasMaximasAGenerar() {
        return cuotasMaximasAGenerar;
    }

    public void setCuotasMaximasAGenerar(int cuotasMaximasAGenerar) {
        this.cuotasMaximasAGenerar = cuotasMaximasAGenerar;
    }

    public int getNumCuotasPendientesFraccionamiento() {
        return numCuotasPendientesFraccionamiento;
    }

    public void setNumCuotasPendientesFraccionamiento(int numCuotasPendientesFraccionamiento) {
        this.numCuotasPendientesFraccionamiento = numCuotasPendientesFraccionamiento;
    }

    public BigDecimal getMontoInteresMoratorioCalculadoSuministro() {
        return montoInteresMoratorioCalculadoSuministro;
    }

    public void setMontoInteresMoratorioCalculadoSuministro(BigDecimal montoInteresMoratorioCalculadoSuministro) {
        this.montoInteresMoratorioCalculadoSuministro = montoInteresMoratorioCalculadoSuministro;
    }

    public BigDecimal getMontoInteresMoratorioIncluidoSuministro() {
        return montoInteresMoratorioIncluidoSuministro;
    }

    public void setMontoInteresMoratorioIncluidoSuministro(BigDecimal montoInteresMoratorioIncluidoSuministro) {
        this.montoInteresMoratorioIncluidoSuministro = montoInteresMoratorioIncluidoSuministro;
    }

    public boolean getFlagEsInstitucionEducativa() {
        return flagEsInstitucionEducativa;
    }

    public void setFlagEsInstitucionEducativa(boolean flagEsInstitucionEducativa) {
        this.flagEsInstitucionEducativa = flagEsInstitucionEducativa;
    }
    
    
}
