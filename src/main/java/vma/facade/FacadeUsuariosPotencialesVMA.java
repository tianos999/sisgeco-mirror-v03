/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package vma.facade;

import cas.recurso.ObjetoRegistrarAccion;
import comercial.entity.TbDesagueIndustrialInspeccion;
import comercial.entity.TbDesagueIndustrialInspeccionAnexo02;
import comercial.entity.TbUsuarioPotencialInspeccionado;
import java.util.Date;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import pojo.entity.TableBeanBinding_UndCorteReaperturaVMA;
import pojo.entity.TableBeanBinding_UsuariosPotencialesVMA;
import pojo.entity.TableBeanBinding_UsuariosPotencialesVMAInspeccionadosParaRegistroUnd;
import to.TO_Anexos_VMA;
import to.TO_Desague_Industrial_Inspeccion;
import to.TO_HistoricoInspeccionesUnd;
import to.TO_TransferDesagueIndustrial;
import to.TO_UsuarioPotencialVMA;
import to.TO_UsuarioPotencialVerificacionVMA;
import to.TO_Usuario_Potencial_Asignacion_Plazos;
import to.To_UsuarioPotencialCorteReapertura;
import vma.business.BusinessUsuariosPotencialesVMALocal;

/**
 *
 * @author jacos
 */
@Service
public class FacadeUsuariosPotencialesVMA implements FacadeUsuariosPotencialesVMALocal {

    @Autowired
    private BusinessUsuariosPotencialesVMALocal businessUsuariosPotencialesVMALocal;

    public BusinessUsuariosPotencialesVMALocal getBusinessUsuariosPotencialesVMALocal() {
        return businessUsuariosPotencialesVMALocal;
    }

    public void setBusinessUsuariosPotencialesVMALocal(BusinessUsuariosPotencialesVMALocal businessUsuariosPotencialesVMALocal) {
        this.businessUsuariosPotencialesVMALocal = businessUsuariosPotencialesVMALocal;
    }

    @Override
    public List<TableBeanBinding_UsuariosPotencialesVMA> obtenerUsuariosPotencialesVMAParaNotificar(Integer tipoBusqueda, Integer idProvincia, Integer idDistrito, Integer idCategoria, String idCiuu, Long numSuministro, Integer idEstadoUsuarioPotencial) throws Exception {
        return this.businessUsuariosPotencialesVMALocal.obtenerUsuariosPotencialesVMAParaNotificar(tipoBusqueda, idProvincia, idDistrito, idCategoria, idCiuu, numSuministro, idEstadoUsuarioPotencial);
    }

    @Override
    public void notificarUsuarioPotencialVMA(TO_UsuarioPotencialVMA tO_UsuarioPotencialVMA) throws Exception {
        this.businessUsuariosPotencialesVMALocal.notificarUsuarioPotencialVMA(tO_UsuarioPotencialVMA);
    }

    @Override
    public TO_UsuarioPotencialVerificacionVMA verificarUsuarioPotencialVMA(Long idCorrUsuarioPotencial) throws Exception {
        return this.businessUsuariosPotencialesVMALocal.verificarUsuarioPotencialVMA(idCorrUsuarioPotencial);
    }

    @Override
    public Long registrarUsuarioPotencialIspeccionadoVMA(TO_UsuarioPotencialVMA tO_UsuarioPotencialVMA) throws Exception {
        return this.businessUsuariosPotencialesVMALocal.registrarUsuarioPotencialIspeccionadoVMA(tO_UsuarioPotencialVMA);
    }

    @Override
    public List<TableBeanBinding_UsuariosPotencialesVMAInspeccionadosParaRegistroUnd> obtenerUsuariosPotencialesVMAInspeccionadosParaRegistroUnd(Integer tipoBusqueda, Integer idProvincia, Integer idDistrito, String idCiuu, Long numSuministro) throws Exception {
        return this.businessUsuariosPotencialesVMALocal.obtenerUsuariosPotencialesVMAInspeccionadosParaRegistroUnd(tipoBusqueda, idProvincia, idDistrito, idCiuu, numSuministro);
    }

    @Override
    public int registrarUsuarioPotencialVMA(List<TO_UsuarioPotencialVMA> listaTO_UsuarioPotencialVMA) throws Exception {
        return this.businessUsuariosPotencialesVMALocal.registrarUsuarioPotencialVMA(listaTO_UsuarioPotencialVMA);
    }

    @Override
    public TbUsuarioPotencialInspeccionado buscarTbUsuarioPotencialInspeccionado(Long iddCorrUsuarioPotencialInspeccionado) throws Exception {
        return this.businessUsuariosPotencialesVMALocal.buscarTbUsuarioPotencialInspeccionado(iddCorrUsuarioPotencialInspeccionado);
    }

    @Override
    public TO_Anexos_VMA obtenerAnexosDesagueIndustrialVMA() throws Exception {
        return this.businessUsuariosPotencialesVMALocal.obtenerAnexosDesagueIndustrialVMA();
    }

    @Override
    public Map<Long, Map> guardarInspeccionDesagueIndustrialNeo(TbDesagueIndustrialInspeccion tbDesagueIndustrialInspeccion, TbDesagueIndustrialInspeccionAnexo02 tbDesagueIndustrialInspeccionAnexo02, Long idCorrUsuarioPotencialUnd, boolean facturarInmediato, boolean excedeAnexo1, boolean excedeAnexo2) throws Exception {
        return this.businessUsuariosPotencialesVMALocal.guardarInspeccionDesagueIndustrialNeo(tbDesagueIndustrialInspeccion, tbDesagueIndustrialInspeccionAnexo02, idCorrUsuarioPotencialUnd, facturarInmediato, excedeAnexo1, excedeAnexo2);
    }

    @Override
    public List<TO_Desague_Industrial_Inspeccion> buscarInspeccionesDesagueIndustrialxSuministro(Long num_inscripcion) throws Exception {
        return this.businessUsuariosPotencialesVMALocal.buscarInspeccionesDesagueIndustrialxSuministro(num_inscripcion);
    }

    @Override
    public TO_Desague_Industrial_Inspeccion buscarUltimoInspeccionesDesagueIndustrialxSuministro(Long num_inscripcion) throws Exception {
        return this.businessUsuariosPotencialesVMALocal.buscarUltimoInspeccionesDesagueIndustrialxSuministro(num_inscripcion);
    }

    @Override
    public String actualizarEstadoSubirArchivosInspeccionesDesagueIndustrial(List<TO_TransferDesagueIndustrial> listaTO_TransferDesagueIndustrial) throws Exception {
        return this.businessUsuariosPotencialesVMALocal.actualizarEstadoSubirArchivosInspeccionesDesagueIndustrial(listaTO_TransferDesagueIndustrial);
    }

    @Override
    public TbDesagueIndustrialInspeccion buscarInspeccionesDesagueIndustrial(Long idCorrInspeccionDesagueIndustrial) throws Exception {
        return this.businessUsuariosPotencialesVMALocal.buscarInspeccionesDesagueIndustrial(idCorrInspeccionDesagueIndustrial);
    }

    @Override
    public TO_HistoricoInspeccionesUnd buscarInspeccionesUNDxSuministro(Long num_inscripcion) throws Exception {
        return this.businessUsuariosPotencialesVMALocal.buscarInspeccionesUNDxSuministro(num_inscripcion);
    }

    @Override
    public Long registrarAsignacionPlazoUnd(TO_Usuario_Potencial_Asignacion_Plazos ap) throws Exception {
        return this.businessUsuariosPotencialesVMALocal.registrarAsignacionPlazoUnd(ap);
    }

    @Override
    public Date obtenerFechaDiasHabiles(Date fechaInicio, Integer dias) throws Exception {
        return this.businessUsuariosPotencialesVMALocal.obtenerFechaDiasHabiles(fechaInicio, dias);
    }

    @Override
    public TO_UsuarioPotencialVerificacionVMA obtenerUndAPControlDocumentacion(Long idCorrUsuarioPotencial) throws Exception {
        return this.businessUsuariosPotencialesVMALocal.obtenerUndAPControlDocumentacion(idCorrUsuarioPotencial);
    }

    @Override
    public TO_Usuario_Potencial_Asignacion_Plazos buscarAsignacionPlazoUnd(Long numAsignacionPlazo) throws Exception {
        return this.businessUsuariosPotencialesVMALocal.buscarAsignacionPlazoUnd(numAsignacionPlazo);
    }

    @Override
    public String ampliarPlazoUnd(Long numAsignacionPlazo, Date fecha_ampliacion, String observacion_autorizacion) throws Exception {
        return this.businessUsuariosPotencialesVMALocal.ampliarPlazoUnd(numAsignacionPlazo, fecha_ampliacion, observacion_autorizacion);
    }

    @Override
    public Boolean verificarCartaUsuarioUnd(Long suministro, Integer numCarta) throws Exception {
        return this.businessUsuariosPotencialesVMALocal.verificarCartaUsuarioUnd(suministro, numCarta);
    }

    @Override
    public boolean registraCierreReaperturaDeServiciosVMA(List<ObjetoRegistrarAccion> listaObjetoRegistrarAccion, Long idCorrUsuarioPotencialUnd) throws Exception {
        return this.businessUsuariosPotencialesVMALocal.registraCierreReaperturaDeServiciosVMA(listaObjetoRegistrarAccion, idCorrUsuarioPotencialUnd);
    }
    
    @Override
    public TableBeanBinding_UndCorteReaperturaVMA verificarUsuarierificaroUndCorteReapertura(Long idCorrUsuarioPotencial,String tipoAccion) throws Exception {
        return this.businessUsuariosPotencialesVMALocal.verificarUsuarierificaroUndCorteReapertura(idCorrUsuarioPotencial,tipoAccion);
    }
}
