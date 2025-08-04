/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package controlmedidores.business;

import comercial.entity.TbClienteMedidorHistorico;
import comercial.entity.TbDetalleClienteMedidorHistorico;
import comercial.entity.TbMantenimiento;
import comercial.entity.TbMedidor;
import comercial.entity.TbMedidorEnvioLaboratorio;
import comercial.entity.TbMedidoresInoperativos;
import comercial.entity.TbPruebaContrastacion;
import java.util.List;
import pojo.BeanGestionMedidores;
import pojo.entity.BeanGestionMedidoresDetalle;
import pojo.DatosEnvioMedidorLaboratorio;
import to.TO_VerificacionMedidor;

public interface AdministrarMedidorBusinessLocal {

    public void registrarMedidor(comercial.entity.TbMedidor tbMedidor) throws Exception;

    public void actualizarMedidor(comercial.entity.TbMedidor tbMedidor) throws Exception;

    public void eliminarMedidor(comercial.entity.TbMedidor tbMedidor) throws Exception;

    public int buscarNumMedidor() throws Exception;

    public comercial.entity.TbMedidor buscarMedidor(java.lang.String id) throws Exception;
    
    public boolean esMedidorRobado(String codMedidor) throws Exception;

    public void registrarMovimientoMedidor(comercial.entity.TbMovimientoMedidor tbMovimientoMedidor) throws Exception;

    public void actualizarMovimientoMedidor(comercial.entity.TbMovimientoMedidor tbMovimientoMedidor) throws Exception;

    public void eliminarMovimientoMedidor(comercial.entity.TbMovimientoMedidor tbMovimientoMedidor) throws Exception;

    public int buscarNumMovimientoMedidor() throws Exception;

    public comercial.entity.TbMovimientoMedidor buscarMovimientoMedidor(Integer id) throws Exception;

    public List<TbMantenimiento> buscarMantenimientosDesdeMovimientos(Integer numMovimiento) throws Exception;

    public List<TbPruebaContrastacion> buscarPruebasContrastacionDesdeMovimientos(Integer numMovimiento) throws Exception;

    public void registrarTbPruebaContrastacion(comercial.entity.TbPruebaContrastacion tbPruebaContrastacion) throws Exception;

    public void actualizarTbPruebaContrastacion(comercial.entity.TbPruebaContrastacion tbPruebaContrastacion) throws Exception;

    public void eliminarTbPruebaContrastacion(comercial.entity.TbPruebaContrastacion tbPruebaContrastacion) throws Exception;

    public int buscarNumTbPruebaContrastacion() throws Exception;

    public comercial.entity.TbPruebaContrastacion buscarTbPruebaContrastacion(int id) throws Exception;

    public void registrarTbDetalleClienteMedidor(comercial.entity.TbDetalleClienteMedidorHistorico tbDetalleClienteMedidor) throws Exception;

    public void actualizarTbDetalleClienteMedidor(comercial.entity.TbDetalleClienteMedidorHistorico tbDetalleClienteMedidor) throws Exception;

    public void eliminarTbDetalleClienteMedidor(comercial.entity.TbDetalleClienteMedidorHistorico tbDetalleClienteMedidor) throws Exception;

    public int buscarNumTbDetalleClienteMedidor() throws Exception;

    public comercial.entity.TbDetalleClienteMedidorHistorico buscarTbDetalleClienteMedidor(java.lang.Object id) throws Exception;

    public java.lang.String actualizarUltimaFechaContrastacion(comercial.entity.TbPruebaContrastacion tbPruebaContrastacion) throws Exception;

    public java.lang.String actualizarDatosClienteMedidor(comercial.entity.TbDetalleClienteMedidorHistorico tbDetalleClienteMedidor) throws Exception;

    public java.lang.String actualizarUltimoMovimiento(comercial.entity.TbMovimientoMedidor tbMovimientoMedidor) throws Exception;

    public java.lang.String llenarTablaMedidorCategoria(comercial.entity.TbDetalleClienteMedidorHistorico tbDetalleClienteMedidor) throws Exception;

    public comercial.entity.TbPrecinto buscarPrecintoMedidor(java.lang.Object id) throws Exception;

    public void registrarPrecinto(comercial.entity.TbPrecinto precinto) throws Exception;

    public void actualizarPrecinto(comercial.entity.TbPrecinto precinto) throws Exception;

    public void eliminarPrecinto(comercial.entity.TbPrecinto precinto) throws Exception;

    public void registrarLugarContrastacion(comercial.entity.TbLugarContrastacion tbLugarContrastacion) throws Exception;

    public void actualizarLugarContrastacion(comercial.entity.TbLugarContrastacion tbLugarContrastacion) throws Exception;

    public void eliminarLugarContrastacion(comercial.entity.TbLugarContrastacion tbLugarContrastacion) throws Exception;

    public comercial.entity.TbLugarContrastacion buscarLugarContrastacion(java.lang.Object id) throws Exception;

    public void registrarMantenimiento(comercial.entity.TbMantenimiento tbMantenimiento) throws Exception;

    public void actualizarMantenimiento(comercial.entity.TbMantenimiento tbMantenimiento) throws Exception;

    public void eliminarMantenimiento(comercial.entity.TbMantenimiento tbMantenimiento) throws Exception;

    public comercial.entity.TbMantenimiento buscarMantenimiento(java.lang.Object id) throws Exception;

    public void registrarDetalleMantenimiento(comercial.entity.TbDetalleMantenimiento tbDetalleMantenimiento) throws Exception;

    public void actualizarDetalleMantenimiento(comercial.entity.TbDetalleMantenimiento tbDetalleMantenimiento) throws Exception;

    public void eliminarDetalleMantenimiento(comercial.entity.TbDetalleMantenimiento tbDetalleMantenimiento) throws Exception;

    public comercial.entity.TbDetalleMantenimiento buscarDetalleMantenimiento(java.lang.Object id) throws Exception;    

    public void eliminarMedidorInoperativo(String idMedidor) throws Exception;
    
    public void declararMedidorOperativo(String idMedidor) throws Exception;
    
    public java.lang.String eliminarMovimientoMedidor_sp(comercial.entity.TbMovimientoMedidor tbMovimientoMedidor) throws Exception;

    public java.lang.String actualizarTbDetalleClienteMedidor_sp(comercial.entity.TbDetalleClienteMedidorHistorico tbDetalleClienteMedidor) throws Exception;

    public Long buscarSuministroAsignado(String id_medidor) throws Exception;

    public void eliminarTbClienteMedidorHistorico(TbClienteMedidorHistorico tbClienteMedidorHistorico) throws Exception;

    public int is_Medidor_en_PlanPreventivo_SinEjecutar(String cod_medidor) throws Exception;

    public String registrarTbDetalleClienteMedidorBusiness(TbDetalleClienteMedidorHistorico tbDetalleClienteMedidor) throws Exception;

    public void actualizarTbDetalleClienteMedidorBusiness(TbDetalleClienteMedidorHistorico tbDetalleClienteMedidor) throws Exception;

    public void eliminarTbDetalleClienteMedidorBusiness(TbDetalleClienteMedidorHistorico tbDetalleClienteMedidor) throws Exception;

    public void registrarTbPruebaContrastacionBusiness(TbPruebaContrastacion tbPruebaContrastacion,boolean medidorParaDescartar) throws Exception;

    public void actualizarTbPruebaContrastacionBusiness(TbPruebaContrastacion tbPruebaContrastacion) throws Exception;

    public void eliminarTbPruebaContrastacionBusiness(TbPruebaContrastacion tbPruebaContrastacion) throws Exception;

    public void declararMedidorInoperativo(TbMedidor tbMedidor, TbMedidoresInoperativos tbMedidoresInoperativos) throws Exception;

    public TbMedidoresInoperativos buscarMedidorInoperativo(String idMedidor) throws RuntimeException;
    
    public TbMedidorEnvioLaboratorio obtenerTbMedidorEnvioLaboratorioByCodMedidor(String id_medidor) throws Exception;
    
    public boolean medidorTieneEnvioLaboratorioPendiente(String id_medidor) throws Exception;
    
    public TbMedidorEnvioLaboratorio enviarMedidorToLaboratorio(DatosEnvioMedidorLaboratorio datosEnvioMedidorLaboratorio) throws Exception;
    
    public String obtenerMedidorAsignadoSuministro(Long numInscripcion)throws Exception;
    
    public List<BeanGestionMedidores> obtenerResumenGestionMedidores(Integer idProvincia, Integer idDistrito, Integer idSector) throws Exception;
    
    public List<BeanGestionMedidoresDetalle> obtenerDetalleGestionMedidores(Integer idFiltro, Integer idProvincia, Integer idDistrito, Integer idSector, Integer idCategoria) throws Exception;
    
    public TO_VerificacionMedidor buscarVerificacionInicial(String id) throws Exception;
    
    public void guardarVerificacionInicial(TO_VerificacionMedidor toVerificacionMedidor) throws Exception;
    
    public List<TO_VerificacionMedidor> buscarListaVerificacionPosterior(String id) throws Exception;
    
    public Long obtenerSuministroAsignadoMedidor(String idMedidor)throws Exception;
}
