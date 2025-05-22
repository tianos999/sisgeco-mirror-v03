/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package pojo;

import comercial.helper.Parametro;
import java.math.BigDecimal;
import java.util.List;

/**
 *
 * @author pablojesus
 */
public class ObjetoRegistrarConvenio {

    private Parametro idTipoConvenioT;
    private Parametro idTipoSolicitanteConvenioT;
    private long numInscripcion;
    private DatoSolicitanteDeclaraciones solicitante;
    private ConvenioCuota convenioCuota;
    private List<Long> listIdsRecFac;
    private List<Long> listIdsRecNota;
    private List<Long> listIdsRecCol;
    private List<Long> listIdsRecNotaCobranza;
    private List<Long> listConvenios;
    private Long idCorrTbNotaGenerada;
    private Long numFraccionamientoAAgregarRecibosNotas;
    private Integer nuevoNumCuotasFraccionamiento;
    private  BigDecimal montoInteresMoratorioCalculadoSuministro;
    private  BigDecimal montoInteresMoratorioIncluidoSuministro;
    public ObjetoRegistrarConvenio() {
    }

    public Parametro getIdTipoConvenioT() {
        return idTipoConvenioT;
    }

    public void setIdTipoConvenioT(Parametro idTipoConvenioT) {
        this.idTipoConvenioT = idTipoConvenioT;
    }

    public Parametro getIdTipoSolicitanteConvenioT() {
        return idTipoSolicitanteConvenioT;
    }

    public void setIdTipoSolicitanteConvenioT(Parametro idTipoSolicitanteConvenioT) {
        this.idTipoSolicitanteConvenioT = idTipoSolicitanteConvenioT;
    }

    public long getNumInscripcion() {
        return numInscripcion;
    }

    public void setNumInscripcion(long numInscripcion) {
        this.numInscripcion = numInscripcion;
    }

    public DatoSolicitanteDeclaraciones getSolicitante() {
        return solicitante;
    }

    public void setSolicitante(DatoSolicitanteDeclaraciones solicitante) {
        this.solicitante = solicitante;
    }

    public ConvenioCuota getConvenioCuota() {
        return convenioCuota;
    }

    public void setConvenioCuota(ConvenioCuota convenioCuota) {
        this.convenioCuota = convenioCuota;
    }

    public List<Long> getListIdsRecFac() {
        return listIdsRecFac;
    }

    public void setListIdsRecFac(List<Long> listIdsRecFac) {
        this.listIdsRecFac = listIdsRecFac;
    }

    public List<Long> getListIdsRecNota() {
        return listIdsRecNota;
    }

    public void setListIdsRecNota(List<Long> listIdsRecNota) {
        this.listIdsRecNota = listIdsRecNota;
    }

    public List<Long> getListIdsRecCol() {
        return listIdsRecCol;
    }

    public void setListIdsRecCol(List<Long> listIdsRecCol) {
        this.listIdsRecCol = listIdsRecCol;
    }

    public List<Long> getListIdsRecNotaCobranza() {
        return listIdsRecNotaCobranza;
    }

    public void setListIdsRecNotaCobranza(List<Long> listIdsRecNotaCobranza) {
        this.listIdsRecNotaCobranza = listIdsRecNotaCobranza;
    }
    
    public Long getIdCorrTbNotaGenerada() {
        return idCorrTbNotaGenerada;
    }

    public void setIdCorrTbNotaGenerada(Long idCorrTbNotaGenerada) {
        this.idCorrTbNotaGenerada = idCorrTbNotaGenerada;
    }

    public List<Long> getListConvenios() {
        return listConvenios;
    }

    public void setListConvenios(List<Long> listConvenios) {
        this.listConvenios = listConvenios;
    }

    public Long getNumFraccionamientoAAgregarRecibosNotas() {
        return numFraccionamientoAAgregarRecibosNotas;
    }

    public void setNumFraccionamientoAAgregarRecibosNotas(Long numFraccionamientoAAgregarRecibosNotas) {
        this.numFraccionamientoAAgregarRecibosNotas = numFraccionamientoAAgregarRecibosNotas;
    }

    public Integer getNuevoNumCuotasFraccionamiento() {
        return nuevoNumCuotasFraccionamiento;
    }

    public void setNuevoNumCuotasFraccionamiento(Integer nuevoNumCuotasFraccionamiento) {
        this.nuevoNumCuotasFraccionamiento = nuevoNumCuotasFraccionamiento;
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
}
