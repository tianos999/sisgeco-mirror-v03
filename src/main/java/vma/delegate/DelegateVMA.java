/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package vma.delegate;

import cas.recurso.ObjetoRegistrarAccion;
import comercial.entity.TbDesagueIndustrialInspeccion;
import comercial.entity.TbDesagueIndustrialInspeccionAnexo02;
import comercial.entity.TbUsuarioPotencialInspeccionado;
import java.util.Date;
import java.util.List;
import java.util.Map;

import org.springframework.stereotype.Service;

import pojo.TableBeanBinding_UndCorteReaperturaVMA;
import pojo.TableBeanBinding_UsuariosPotencialesVMA;
import pojo.TableBeanBinding_UsuariosPotencialesVMAInspeccionadosParaRegistroUnd;
import to.TO_Anexos_VMA;
import to.TO_Desague_Industrial_Inspeccion;
import to.TO_HistoricoInspeccionesUnd;
import to.TO_TransferDesagueIndustrial;
import to.TO_UsuarioPotencialVMA;
import to.TO_UsuarioPotencialVerificacionVMA;
import to.TO_Usuario_Potencial_Asignacion_Plazos;
import to.To_UsuarioPotencialCorteReapertura;
import vma.facade.FacadeUsuariosPotencialesVMALocal;

/**
 *
 * @author jacos
 */
@Service
public class DelegateVMA {

    private FacadeUsuariosPotencialesVMALocal facadeUsuariosPotencialesVMALocal;

    public FacadeUsuariosPotencialesVMALocal getFacadeUsuariosPotencialesVMALocal() {
        return facadeUsuariosPotencialesVMALocal;
    }

    public void setFacadeUsuariosPotencialesVMALocal(FacadeUsuariosPotencialesVMALocal facadeUsuariosPotencialesVMALocal) {
        this.facadeUsuariosPotencialesVMALocal = facadeUsuariosPotencialesVMALocal;
    }

    public List<TableBeanBinding_UsuariosPotencialesVMA> obtenerUsuariosPotencialesVMAParaNotificar(Integer tipoBusqueda, Integer idProvincia, Integer idDistrito, Integer idCategoria, String idCiuu, Long numSuministro, Integer idEstadoUsuarioPotencial) throws Exception {
        return this.facadeUsuariosPotencialesVMALocal.obtenerUsuariosPotencialesVMAParaNotificar(tipoBusqueda, idProvincia, idDistrito, idCategoria, idCiuu, numSuministro, idEstadoUsuarioPotencial);
    }

    public void notificarUsuarioPotencialVMA(TO_UsuarioPotencialVMA tO_UsuarioPotencialVMA) throws Exception {
        this.facadeUsuariosPotencialesVMALocal.notificarUsuarioPotencialVMA(tO_UsuarioPotencialVMA);
    }

    public TO_UsuarioPotencialVerificacionVMA verificarUsuarioPotencialVMA(Long idCorrUsuarioPotencial) throws Exception {
        return this.facadeUsuariosPotencialesVMALocal.verificarUsuarioPotencialVMA(idCorrUsuarioPotencial);
    }

    public Long registrarUsuarioPotencialIspeccionadoVMA(TO_UsuarioPotencialVMA tO_UsuarioPotencialVMA) throws Exception {
        return this.facadeUsuariosPotencialesVMALocal.registrarUsuarioPotencialIspeccionadoVMA(tO_UsuarioPotencialVMA);
    }

    public List<TableBeanBinding_UsuariosPotencialesVMAInspeccionadosParaRegistroUnd> obtenerUsuariosPotencialesVMAInspeccionadosParaRegistroUnd(Integer tipoBusqueda, Integer idProvincia, Integer idDistrito, String idCiuu, Long numSuministro) throws Exception {
        return this.facadeUsuariosPotencialesVMALocal.obtenerUsuariosPotencialesVMAInspeccionadosParaRegistroUnd(tipoBusqueda, idProvincia, idDistrito, idCiuu, numSuministro);
    }

    public int registrarUsuarioPotencialVMA(List<TO_UsuarioPotencialVMA> listaTO_UsuarioPotencialVMA) throws Exception {
        return this.facadeUsuariosPotencialesVMALocal.registrarUsuarioPotencialVMA(listaTO_UsuarioPotencialVMA);
    }

    public TbUsuarioPotencialInspeccionado buscarTbUsuarioPotencialInspeccionado(Long iddCorrUsuarioPotencialInspeccionado) throws Exception {
        return this.facadeUsuariosPotencialesVMALocal.buscarTbUsuarioPotencialInspeccionado(iddCorrUsuarioPotencialInspeccionado);
    }

    public TO_Anexos_VMA obtenerAnexosDesagueIndustrialVMA() throws Exception {
        return this.facadeUsuariosPotencialesVMALocal.obtenerAnexosDesagueIndustrialVMA();
    }

    public Map<Long, Map> guardarInspeccionDesagueIndustrialNeo(TbDesagueIndustrialInspeccion tbDesagueIndustrialInspeccion, TbDesagueIndustrialInspeccionAnexo02 tbDesagueIndustrialInspeccionAnexo02, Long idCorrUsuarioPotencialUnd, boolean facturarInmediato, boolean excedeAnexo1, boolean excedeAnexo2) throws Exception {
        return this.facadeUsuariosPotencialesVMALocal.guardarInspeccionDesagueIndustrialNeo(tbDesagueIndustrialInspeccion, tbDesagueIndustrialInspeccionAnexo02, idCorrUsuarioPotencialUnd, facturarInmediato, excedeAnexo1, excedeAnexo2);
    }

    public List<TO_Desague_Industrial_Inspeccion> buscarInspeccionesDesagueIndustrialxSuministro(Long num_inscripcion) throws Exception {
        return this.facadeUsuariosPotencialesVMALocal.buscarInspeccionesDesagueIndustrialxSuministro(num_inscripcion);
    }

    public TO_Desague_Industrial_Inspeccion buscarUltimoInspeccionesDesagueIndustrialxSuministro(Long num_inscripcion) throws Exception {
        return this.facadeUsuariosPotencialesVMALocal.buscarUltimoInspeccionesDesagueIndustrialxSuministro(num_inscripcion);
    }

    public String actualizarEstadoSubirArchivosInspeccionesDesagueIndustrial(List<TO_TransferDesagueIndustrial> listaTO_TransferDesagueIndustrial) throws Exception {
        return this.facadeUsuariosPotencialesVMALocal.actualizarEstadoSubirArchivosInspeccionesDesagueIndustrial(listaTO_TransferDesagueIndustrial);
    }

    public TbDesagueIndustrialInspeccion buscarInspeccionesDesagueIndustrial(Long idCorrInspeccionDesagueIndustrial) throws Exception {
        return this.facadeUsuariosPotencialesVMALocal.buscarInspeccionesDesagueIndustrial(idCorrInspeccionDesagueIndustrial);
    }

    public TO_HistoricoInspeccionesUnd buscarInspeccionesUNDxSuministro(Long num_inscripcion) throws Exception {
        return this.facadeUsuariosPotencialesVMALocal.buscarInspeccionesUNDxSuministro(num_inscripcion);
    }

    public Long registrarAsignacionPlazoUnd(TO_Usuario_Potencial_Asignacion_Plazos ap) throws Exception {
        return this.facadeUsuariosPotencialesVMALocal.registrarAsignacionPlazoUnd(ap);
    }

    public Date obtenerFechaDiasHabiles(Date fechaInicio, Integer dias) throws Exception {
        return this.facadeUsuariosPotencialesVMALocal.obtenerFechaDiasHabiles(fechaInicio, dias);
    }

    public TO_UsuarioPotencialVerificacionVMA obtenerUndAPControlDocumentacion(Long idCorrUsuarioPotencial) throws Exception {
        return this.facadeUsuariosPotencialesVMALocal.obtenerUndAPControlDocumentacion(idCorrUsuarioPotencial);
    }

    public TO_Usuario_Potencial_Asignacion_Plazos buscarAsignacionPlazoUnd(Long numAsignacionPlazo) throws Exception {
        return this.facadeUsuariosPotencialesVMALocal.buscarAsignacionPlazoUnd(numAsignacionPlazo);
    }

    public String ampliarPlazoUnd(Long numAsignacionPlazo, Date fecha_ampliacion, String observacion_autorizacion) throws Exception {
        return this.facadeUsuariosPotencialesVMALocal.ampliarPlazoUnd(numAsignacionPlazo, fecha_ampliacion, observacion_autorizacion);
    }

    public Boolean verificarCartaUsuarioUnd(Long suministro, Integer numCarta) throws Exception {
        return this.facadeUsuariosPotencialesVMALocal.verificarCartaUsuarioUnd(suministro, numCarta);
    }

    public boolean registraCierreReaperturaDeServiciosVMA(List<ObjetoRegistrarAccion> listaObjetoRegistrarAccion, Long idCorrUsuarioPotencialUnd) throws Exception {
        return this.facadeUsuariosPotencialesVMALocal.registraCierreReaperturaDeServiciosVMA(listaObjetoRegistrarAccion, idCorrUsuarioPotencialUnd);
    }

    public TableBeanBinding_UndCorteReaperturaVMA verificarUsuarierificaroUndCorteReapertura(Long idCorrUsuarioPotencial,String tipoAccion) throws Exception {
        return this.facadeUsuariosPotencialesVMALocal.verificarUsuarierificaroUndCorteReapertura(idCorrUsuarioPotencial,tipoAccion);
    }
}
