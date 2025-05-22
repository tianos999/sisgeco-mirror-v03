/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package controlmedidores.dao;

import comercial.entity.TbClienteMedidorHistorico;
import comercial.entity.TbMantenimiento;
import comercial.entity.TbMedidorEnvioLaboratorio;
import comercial.entity.TbPruebaContrastacion;
import java.util.List;
import org.hibernate.Session;
import pojo.BeanGestionMedidores;
import to.TO_VerificacionMedidor;

public interface AdministrarMedidorDAOLocal {

    public void registrarMedidor(Session session, comercial.entity.TbMedidor tbMedidor) throws Exception;

    public void actualizarMedidor(Session session, comercial.entity.TbMedidor tbMedidor) throws Exception;

    public void eliminarMedidor(Session session, comercial.entity.TbMedidor tbMedidor) throws Exception;

    public int buscarNumMedidor(Session session) throws Exception;

    public comercial.entity.TbMedidor buscarMedidor(Session session, java.lang.String idMedidor) throws RuntimeException;
    
    public boolean esMedidorRobado(Session s, String codMedidor) throws Exception;

    public void registrarMovimientoMedidor(Session session, comercial.entity.TbMovimientoMedidor tbMovimientoMedidor) throws Exception;

    public void actualizarMovimientoMedidor(Session session, comercial.entity.TbMovimientoMedidor tbMovimientoMedidor) throws Exception;

    public void eliminarMovimientoMedidor(Session session, comercial.entity.TbMovimientoMedidor tbMovimientoMedidor) throws Exception;

    public int buscarNumMovimientoMedidor(Session session) throws Exception;

    public comercial.entity.TbMovimientoMedidor buscarMovimientoMedidor(Session session, Integer id) throws Exception;

    public List<TbMantenimiento> buscarMantenimientosDesdeMovimientos(Session session, Integer numMovimiento) throws Exception;

    public List<TbPruebaContrastacion> buscarPruebasContrastacionDesdeMovimientos(Session session, Integer numMovimiento) throws Exception;

    public void registrarTbPruebaContrastacion(Session session, comercial.entity.TbPruebaContrastacion tbPruebaContrastacion) throws Exception;

    public void actualizarTbPruebaContrastacion(Session session, comercial.entity.TbPruebaContrastacion tbPruebaContrastacion) throws Exception;

    public void eliminarTbPruebaContrastacion(Session session, comercial.entity.TbPruebaContrastacion tbPruebaContrastacion) throws Exception;

    public int buscarNumTbPruebaContrastacion(Session session) throws Exception;

    public comercial.entity.TbPruebaContrastacion buscarTbPruebaContrastacion(Session session, int id) throws Exception;

    public void registrarTbDetalleClienteMedidor(Session session, comercial.entity.TbDetalleClienteMedidorHistorico tbDetalleClienteMedidor) throws Exception;

    public void actualizarTbDetalleClienteMedidor(Session session, comercial.entity.TbDetalleClienteMedidorHistorico tbDetalleClienteMedidor) throws Exception;

    public void eliminarTbDetalleClienteMedidor(Session session, comercial.entity.TbDetalleClienteMedidorHistorico tbDetalleClienteMedidor) throws Exception;

    public int buscarNumTbDetalleClienteMedidor(Session session) throws Exception;

    public comercial.entity.TbDetalleClienteMedidorHistorico buscarTbDetalleClienteMedidor(Session session, java.lang.Object id) throws Exception;

    public java.lang.String actualizarUltimaFechaContrastacion(Session session, comercial.entity.TbPruebaContrastacion tbPruebaContrastacion) throws Exception;

    public java.lang.String actualizarDatosClienteMedidor(Session session, comercial.entity.TbDetalleClienteMedidorHistorico tbDetalleClienteMedidor) throws Exception;

    public java.lang.String actualizarUltimoMovimiento(Session session, comercial.entity.TbMovimientoMedidor tbMovimientoMedidor) throws Exception;

    public java.lang.String llenarTablaMedidorCategoria(Session session, comercial.entity.TbDetalleClienteMedidorHistorico tbDetalleClienteMedidor) throws Exception;

    public comercial.entity.TbPrecinto buscarPrecintoMedidor(Session session, java.lang.Object id) throws Exception;

    public void registrarPrecinto(Session session, comercial.entity.TbPrecinto precinto) throws Exception; 

    public void actualizarPrecinto(Session session, comercial.entity.TbPrecinto precinto) throws Exception;

    public void eliminarPrecinto(Session session, comercial.entity.TbPrecinto precinto) throws Exception;

    public void registrarLugarContrastacion(Session session, comercial.entity.TbLugarContrastacion tbLugarContrastacion) throws Exception;

    public void actualizarLugarContrastacion(Session session, comercial.entity.TbLugarContrastacion tbLugarContrastacion) throws Exception;

    public void eliminarLugarContrastacion(Session session, comercial.entity.TbLugarContrastacion tbLugarContrastacion) throws Exception;

    public comercial.entity.TbLugarContrastacion buscarLugarContrastacion(Session session, java.lang.Object id) throws Exception;

    public void registrarMantenimiento(Session session, comercial.entity.TbMantenimiento tbMantenimiento) throws Exception;

    public void actualizarMantenimiento(Session session, comercial.entity.TbMantenimiento tbMantenimiento) throws Exception;

    public void eliminarMantenimiento(Session session, comercial.entity.TbMantenimiento tbMantenimiento) throws Exception;

    public comercial.entity.TbMantenimiento buscarMantenimiento(Session session, java.lang.Object id) throws Exception;

    public void registrarDetalleMantenimiento(Session session, comercial.entity.TbDetalleMantenimiento tbDetalleMantenimiento) throws Exception;

    public void actualizarDetalleMantenimiento(Session session, comercial.entity.TbDetalleMantenimiento tbDetalleMantenimiento) throws Exception;

    public void eliminarDetalleMantenimiento(Session session, comercial.entity.TbDetalleMantenimiento tbDetalleMantenimiento) throws Exception;

    public comercial.entity.TbDetalleMantenimiento buscarDetalleMantenimiento(Session session, java.lang.Object id) throws Exception;

    public void registrarMedidorInoperativo(Session session, comercial.entity.TbMedidoresInoperativos tbMedidoresInoperativos) throws Exception;

    public void actualizarMedidorInoperativo(Session session, comercial.entity.TbMedidoresInoperativos tbMedidoresInoperativos) throws Exception;

    public void eliminarMedidorInoperativo(Session session, comercial.entity.TbMedidoresInoperativos tbMedidoresInoperativos) throws Exception;

    public comercial.entity.TbMedidoresInoperativos buscarMedidorInoperativo(Session session, java.lang.String idMedidor) throws RuntimeException;

    public java.lang.String registrarTbDetalleClienteMedidor_sp(Session session, comercial.entity.TbDetalleClienteMedidorHistorico tbDetalleClienteMedidor) throws Exception;

    public java.lang.String eliminarMovimientoMedidor_sp(Session session, comercial.entity.TbMovimientoMedidor tbMovimientoMedidor) throws Exception;

    public java.lang.String actualizarTbDetalleClienteMedidor_sp(Session session, comercial.entity.TbDetalleClienteMedidorHistorico tbDetalleClienteMedidor) throws Exception;

    public Long buscarSuministroAsignado(Session session, String id_medidor) throws Exception;

    public void eliminarTbClienteMedidorHistorico(Session session, TbClienteMedidorHistorico tbClienteMedidorHistorico) throws Exception;

    public int is_Medidor_en_PlanPreventivo_SinEjecutar(Session session, String cod_medidor) throws Exception;    
    
    public void actualizarEjecucion_DetallePlan(Session s, int num_plan, String cod_medidor, int num_movimiento) throws Exception ;
    
    public TbMedidorEnvioLaboratorio obtenerTbMedidorEnvioLaboratorioByCodMedidor(Session s, String id_medidor)throws Exception;
    
    public String obtenerMedidorAsignadoSuministro(Session s, Long numInscripcion)throws Exception;
    
    public List<BeanGestionMedidores> obtenerResumenGestionMedidores(Session s, Integer idProvincia, Integer idDistrito, Integer idSector) throws Exception;
    
    public TbClienteMedidorHistorico obtenerUltimoDetalleClienteMedidor(Session s, Long numInscripcion) throws Exception;
    
    public TO_VerificacionMedidor buscarVerificacionInicial(Session session, String idMedidor) throws RuntimeException;
    
    public void guardarVerificacionInicial(Session session, TO_VerificacionMedidor toVerificacionMedidor) throws RuntimeException;
    
    public List<TO_VerificacionMedidor> buscarListaVerificacionPosterior(Session session, String idMedidor) throws RuntimeException;
    
    public Long obtenerSuministroAsignadoMedidor(Session s, String idMedidor)throws Exception;
    
    public String pasarMedidorANuevoSuministro(Session s, Long numSuministroAnterior, String idMedidorPasar, Long numSuministroNeo, String dniOperadorSistema)throws Exception;
}
