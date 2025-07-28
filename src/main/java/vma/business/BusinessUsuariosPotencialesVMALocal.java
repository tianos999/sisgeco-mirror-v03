/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package vma.business;

import cas.recurso.ObjetoRegistrarAccion;
import comercial.entity.TbDesagueIndustrialInspeccion;
import comercial.entity.TbDesagueIndustrialInspeccionAnexo02;
import comercial.entity.TbUsuarioPotencialInspeccionado;
import comercial.entity.TbUsuarioPotencialUnd;
import java.util.Date;
import java.util.List;
import java.util.Map;
import pojo.entity.TableBeanBinding_UndCorteReaperturaVMA;
import pojo.entity.TableBeanBinding_UsuariosPotencialesVMA;
import pojo.entity.TableBeanBinding_UsuariosPotencialesVMAInspeccionadosParaRegistroUnd;
import to.TO_Anexos_VMA;
import to.TO_Desague_Industrial_Inspeccion;
import to.TO_HistoricoInspeccionesUnd;
import to.TO_TransferDesagueIndustrial;
import to.TO_UsuarioPotencialUnd;
import to.TO_UsuarioPotencialVMA;
import to.TO_UsuarioPotencialVerificacionVMA;
import to.TO_Usuario_Potencial_Asignacion_Plazos;
import to.To_UsuarioPotencialCorteReapertura;

/**
 *
 * @author jacos
 */
public interface BusinessUsuariosPotencialesVMALocal {

    public List<TableBeanBinding_UsuariosPotencialesVMA> obtenerUsuariosPotencialesVMAParaNotificar(Integer tipoBusqueda, Integer idProvincia, Integer idDistrito, Integer idCategoria, String idCiuu, Long numSuministro, Integer idEstadoUsuarioPotencial) throws Exception;

    public void notificarUsuarioPotencialVMA(TO_UsuarioPotencialVMA tO_UsuarioPotencialVMA) throws Exception;

    public TO_UsuarioPotencialVerificacionVMA verificarUsuarioPotencialVMA(Long idCorrUsuarioPotencial) throws Exception;

    public Long registrarUsuarioPotencialIspeccionadoVMA(TO_UsuarioPotencialVMA tO_UsuarioPotencialVMA) throws Exception;

    public List<TableBeanBinding_UsuariosPotencialesVMAInspeccionadosParaRegistroUnd> obtenerUsuariosPotencialesVMAInspeccionadosParaRegistroUnd(Integer tipoBusqueda, Integer idProvincia, Integer idDistrito, String idCiuu, Long numSuministro) throws Exception;

    public int registrarUsuarioPotencialVMA(List<TO_UsuarioPotencialVMA> listaTO_UsuarioPotencialVMA) throws Exception;

    public TbUsuarioPotencialInspeccionado buscarTbUsuarioPotencialInspeccionado(Long iddCorrUsuarioPotencialInspeccionado) throws Exception;

    public TO_Anexos_VMA obtenerAnexosDesagueIndustrialVMA() throws Exception;

    public Map<Long, Map> guardarInspeccionDesagueIndustrialNeo(TbDesagueIndustrialInspeccion tbDesagueIndustrialInspeccion, TbDesagueIndustrialInspeccionAnexo02 tbDesagueIndustrialInspeccionAnexo02, Long idCorrUsuarioPotencialUnd, boolean facturarInmediato, boolean excedeAnexo1, boolean excedeAnexo2) throws Exception;

    public List<TO_Desague_Industrial_Inspeccion> buscarInspeccionesDesagueIndustrialxSuministro(Long num_inscripcion) throws Exception;

    public TO_Desague_Industrial_Inspeccion buscarUltimoInspeccionesDesagueIndustrialxSuministro(Long num_inscripcion) throws Exception;

    public TbDesagueIndustrialInspeccion buscarInspeccionesDesagueIndustrial(Long idCorrInspeccionDesagueIndustrial) throws Exception;

    public String actualizarEstadoSubirArchivosInspeccionesDesagueIndustrial(List<TO_TransferDesagueIndustrial> listaTO_TransferDesagueIndustrial) throws Exception;

    public TO_HistoricoInspeccionesUnd buscarInspeccionesUNDxSuministro(Long num_inscripcion) throws Exception;

    public Long registrarAsignacionPlazoUnd(TO_Usuario_Potencial_Asignacion_Plazos ap) throws Exception;

    public Date obtenerFechaDiasHabiles(Date fechaInicio, Integer dias) throws Exception;

    public TO_UsuarioPotencialVerificacionVMA obtenerUndAPControlDocumentacion(Long idCorrUsuarioPotencial) throws Exception;

    public TO_Usuario_Potencial_Asignacion_Plazos buscarAsignacionPlazoUnd(Long numAsignacionPlazo) throws Exception;

    public String ampliarPlazoUnd(Long numAsignacionPlazo, Date fecha_ampliacion, String observacion_autorizacion) throws Exception;

    public Boolean verificarCartaUsuarioUnd(Long suministro, Integer numCarta) throws Exception;

    public boolean registraCierreReaperturaDeServiciosVMA(List<ObjetoRegistrarAccion> listaObjetoRegistrarAccion, Long idCorrUsuarioPotencialUndA) throws Exception;

    public TableBeanBinding_UndCorteReaperturaVMA verificarUsuarierificaroUndCorteReapertura(Long idCorrUsuarioPotencial,String tipoAccion) throws Exception;

}
