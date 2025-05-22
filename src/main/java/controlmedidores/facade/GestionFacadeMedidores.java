/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package controlmedidores.facade;

import alertas.dao.AdministrarAlertasDAO;
import comercial.entity.TbCategoria;
import comercial.entity.TbDetalleClienteMedidorHistorico;
import comercial.entity.TbDetalleMantenimiento;
import comercial.entity.TbDistrito;
import comercial.entity.TbDistritoPK;
import comercial.entity.TbGrupo;
import comercial.entity.TbLocalidad;
import comercial.entity.TbLugarContrastacion;
import comercial.entity.TbMantenimiento;
import comercial.entity.TbMarca;
import comercial.entity.TbMedidor;
import comercial.entity.TbMedidorEnvioLaboratorio;
import comercial.entity.TbMedidoresInoperativos;
import comercial.entity.TbModeloMarca;
import comercial.entity.TbMovimientoMedidor;
import comercial.entity.TbObjetoTipo;
import comercial.entity.TbObjetoTipoPK;
import comercial.entity.TbParametros;
import comercial.entity.TbPlanMantenimiento;
import comercial.entity.TbPrecinto;
import comercial.entity.TbProvincia;
import comercial.entity.TbPruebaContrastacion;
import comercial.entity.TbSectorAgua;
import comercial.entity.TbSectorComercial;
import comercial.entity.TbSectorDesague;
import comercial.entity.TbSuministro;
import comercial.entity.TbTablaTipo;
import comercial.entity.TbUnidadVerificacionMetrologica;
import comercial.entity.TbVia;
import comercial.entity.TbZona;
import comercial.entity.TbZonal;
import comercial.helper.Parametro;
import controlmedidores.business.AdministrarMedidorBusinessLocal;
import controlmedidores.business.BeanBindingBusinessLocal;
import controlmedidores.business.ConsultaTipoBusinessLocal;
import controlmedidores.business.GenerarArchivosBusinessLocal;
import controlmedidores.business.GenerarEstadisticaConsumoBusinessLocal;
import controlmedidores.business.MantenimientoParametrosBusinessLocal;
import controlmedidores.business.MantenimientoTablasTipoBusinessLocal;
import controlmedidores.business.ModeloMarcaBusinessLocal;
import controlmedidores.business.PlanMantenimientoBusinessLocal;
import controlmedidores.business.ReporteBusinessLocal;
import exceptions.ExceptionComercial;
import helper.Utiles_Convert_Entidad_TO;
import java.io.IOException;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import net.sf.jasperreports.engine.JRException;
import net.sf.jasperreports.engine.JasperPrint;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import pojo.BeanGestionMedidores;
import pojo.BeanGestionMedidoresDetalle;
import pojo.DatosEnvioMedidorLaboratorio;
import pojo.LugaresContrastacionBean;
import pojo.TableBeanBinding_BuscarMedidor;
import pojo.TableBeanBinding_CabPlanMantenimiento;
import pojo.TableBeanBinding_DetalleClienteMedidor;
import pojo.TableBeanBinding_DetalleMedidorCliente;
import pojo.TableBeanBinding_DetalleMedidorZonaSICI;
import pojo.TableBeanBinding_LugarContrastacion;
import pojo.TableBeanBinding_MantenimientoMedidor;
import pojo.TableBeanBinding_MovimientoMedidor;
import pojo.TableBeanBinding_PlanMantenimiento;
import pojo.TableBeanBinding_PlanMantenimientoMedidor;
import pojo.TableBeanBinding_Precinto;
import pojo.TableBeanBinding_PruebaCMedidor;
import pojo.TableBeanBinding_TablaTipo;
import pojo.me_TableBeanBinding_PruebasContrastacionXReclamo;
import seguridad.servicios.ServicioUsuario;
import servicio.ServicioListas;
import to.TO_Cliente_Nombre_Direccion;
import to.TO_Informacion_Suministro;
import to.TO_ObjetoTipo;
import to.TO_VerificacionMedidor;

/**
 *
 * 
 */
public class GestionFacadeMedidores implements GestionFacadeMedidoresRemote {

    // Add business logic below. (Right-click in editor and choose
    // "Insert Code > Add Business Method")
    private static Logger verlog = LoggerFactory.getLogger(GestionFacadeMedidores.class);

    @Override
    public List<TbModeloMarca> buscarModeloMarcaAll() throws Exception {
        return modeloMarcaBusinessLocal.buscarModeloMarcaAll();
    }

    @Override
    public List<TableBeanBinding_MantenimientoMedidor> buscarListaMantenimientoMedidor(TbMedidor tbMedidor, TbMovimientoMedidor tbMovimientoMedidor) throws Exception {
        return beanBindingBusinessLocal.buscarListaMantenimientoMedidor(tbMedidor, tbMovimientoMedidor);
    }

    @Override
    public List<TableBeanBinding_CabPlanMantenimiento> buscarListaPlanMantenimiento(String id_tipo_plan,
            int anio, int mes) throws Exception {
        return beanBindingBusinessLocal.buscarListaPlanMantenimiento(id_tipo_plan, anio, mes);
    }
    
    @Override
    public TableBeanBinding_CabPlanMantenimiento buscarPlanMantenimientoSinEjecutarPorMedidor(String idMedidor) throws Exception {
        return beanBindingBusinessLocal.buscarPlanMantenimientoSinEjecutarPorMedidor(idMedidor);
    }

    //Detalle Cliente Medidor
    @Override
    public String registrarTbDetalleClienteMedidor(TbDetalleClienteMedidorHistorico tbDetalleClienteMedidor) throws Exception {
        return administrarMedidorBusinessLocal.registrarTbDetalleClienteMedidorBusiness(tbDetalleClienteMedidor);
    }

    @Override
    public void actualizarTbDetalleClienteMedidor(TbDetalleClienteMedidorHistorico tbDetalleClienteMedidor) throws Exception {
        administrarMedidorBusinessLocal.actualizarTbDetalleClienteMedidorBusiness(tbDetalleClienteMedidor);
    }

    @Override
    public void eliminarTbDetalleClienteMedidor(TbDetalleClienteMedidorHistorico tbDetalleClienteMedidor) throws Exception {
        administrarMedidorBusinessLocal.eliminarTbDetalleClienteMedidorBusiness(tbDetalleClienteMedidor);

    }

    @Override
    public int buscarNumTbDetalleClienteMedidor() throws Exception {
        return administrarMedidorBusinessLocal.buscarNumTbDetalleClienteMedidor();
    }

    @Override
    public TbDetalleClienteMedidorHistorico buscarTbDetalleClienteMedidor(Object id) throws Exception {
        return administrarMedidorBusinessLocal.buscarTbDetalleClienteMedidor(id);
    }

    @Override
    public List<TableBeanBinding_DetalleClienteMedidor> buscarListaDetalleClienteMedidor(TbSuministro tbCliente) throws Exception {
        return beanBindingBusinessLocal.buscarListaDetalleClienteMedidor(tbCliente);
    }
    @Override
    public List<TableBeanBinding_DetalleMedidorCliente> buscarListaDetalleMedidorCliente(String idMedidor) throws Exception{
        return beanBindingBusinessLocal.buscarListaDetalleMedidorCliente(idMedidor);
    }
    @Override
    public String buscarIdTabla(String descCampo) throws Exception {
        return consultaTipoBusinessLocal.buscarIdTabla(descCampo);
    }

    @Override
    public List<TbMarca> buscarListaTbMarca() throws Exception {
        return mantenimientoTablasTipoBusinessLocal.buscarListaTbMarca();
    }

    @Override
    public List<TbTablaTipo> buscarListaTablaTipo() throws Exception {
        return mantenimientoTablasTipoBusinessLocal.buscarListaTablaTipo();
    }

    @Override
    public List<TableBeanBinding_TablaTipo> buscarListaObjetosTablasTipo(String id_tabla) throws Exception {
        return beanBindingBusinessLocal.buscarListaObjetosTablasTipo(id_tabla);
    }

    @Override
    public void eliminarObjetoTablaTipo(TbObjetoTipoPK tbObjetoTipoPK) throws Exception {
        mantenimientoTablasTipoBusinessLocal.eliminarObjetoTablaTipo(tbObjetoTipoPK);
    }

    @Override
    public TbObjetoTipo buscarObjetoTablaTipo(Object id) throws Exception {
        return mantenimientoTablasTipoBusinessLocal.buscarObjetoTablaTipo(id);
    }

    @Override
    public void registrarTablaTipo(TbTablaTipo tbTablaTipo) throws Exception {
        mantenimientoTablasTipoBusinessLocal.registrarTablaTipo(tbTablaTipo);
    }

    @Override
    public void actualizarTablaTipo(TbTablaTipo tbTablaTipo) throws Exception {
        mantenimientoTablasTipoBusinessLocal.actualizarTablaTipo(tbTablaTipo);
    }

    @Override
    public void eliminarTablaTipo(TbTablaTipo tbTablaTipo) throws Exception {
        mantenimientoTablasTipoBusinessLocal.eliminarTablaTipo(tbTablaTipo);
    }

    @Override
    public void registrarTbMarca(TbMarca tbMarca) throws Exception {
        mantenimientoTablasTipoBusinessLocal.registrarTbMarca(tbMarca);
    }

    @Override
    public void actualizarTbMarca(TbMarca tbMarca) throws Exception {
        mantenimientoTablasTipoBusinessLocal.actualizarTbMarca(tbMarca);
    }

    @Override
    public void eliminarTbMarca(TbMarca tbMarca) throws Exception {
        mantenimientoTablasTipoBusinessLocal.eliminarTbMarca(tbMarca);
    }

    @Override
    public List<TbObjetoTipo> buscarObjetoTipo(String idTabla) throws Exception {
        return consultaTipoBusinessLocal.buscarObjetoTipo(idTabla);
    }
    
    @Override
    public List<TbObjetoTipo> buscarObjetoTipoSC(String idTabla) throws Exception {
        return consultaTipoBusinessLocal.buscarObjetoTipoSC(idTabla);
    }

    @Override
    public TbObjetoTipo buscarObjetoTipo(String idTabla, String idObjeto) throws Exception {
        return consultaTipoBusinessLocal.buscarObjetoTipo(idTabla, idObjeto);
    }

    @Override
    public List<TbObjetoTipo> buscarAllObjetoTipo() throws Exception {
        return this.consultaTipoBusinessLocal.buscarAllObjetoTipo();
    }

    @Override
    public List<TbModeloMarca> buscarListaTbModeloMarca(TbMarca tbMarca) throws Exception {
        return consultaTipoBusinessLocal.buscarListaTbModeloMarca(tbMarca);
    }

    @Override
    public void registrarMedidor(TbMedidor tbMedidor) throws Exception {
        administrarMedidorBusinessLocal.registrarMedidor(tbMedidor);
    }

    @Override
    public void actualizarMedidor(TbMedidor tbMedidor) throws Exception {
        administrarMedidorBusinessLocal.actualizarMedidor(tbMedidor);
    }

    @Override
    public void eliminarMedidor(TbMedidor tbMedidor) throws Exception {
        administrarMedidorBusinessLocal.eliminarMedidor(tbMedidor);
    }

    @Override
    public int buscarNumMedidor() throws Exception {
        return administrarMedidorBusinessLocal.buscarNumMedidor();
    }

    @Override
    public TbMedidor buscarMedidor(String idMedidor) throws Exception {
        return administrarMedidorBusinessLocal.buscarMedidor(idMedidor);
    }
    
    @Override
    public boolean esMedidorRobado(String codMedidor) throws Exception {
        return administrarMedidorBusinessLocal.esMedidorRobado(codMedidor);
    }

    @Override
    public List<TableBeanBinding_MovimientoMedidor> buscarListaMovimientosMedidor(TbMedidor tbMedidor) throws Exception {
        return beanBindingBusinessLocal.buscarListaMovimientosMedidor(tbMedidor);
    }

    //Movimiento del Medidor
    @Override
    public void registrarMovimientoMedidor(TbMovimientoMedidor tbMovimientoMedidor) throws Exception {
        administrarMedidorBusinessLocal.registrarMovimientoMedidor(tbMovimientoMedidor);
    }

    @Override
    public void actualizarMovimientoMedidor(TbMovimientoMedidor tbMovimientoMedidor) throws Exception {
        administrarMedidorBusinessLocal.actualizarMovimientoMedidor(tbMovimientoMedidor);
    }

    @Override
    public void eliminarMovimientoMedidor(TbMovimientoMedidor tbMovimientoMedidor) throws Exception {
        administrarMedidorBusinessLocal.eliminarMovimientoMedidor(tbMovimientoMedidor);
    }

    @Override
    public String actualizarUltimoMovimiento(TbMovimientoMedidor tbMovimientoMedidor) throws Exception {
        return administrarMedidorBusinessLocal.actualizarUltimoMovimiento(tbMovimientoMedidor);
    }

    @Override
    public int buscarNumMovimientoMedidor() throws Exception {
        return administrarMedidorBusinessLocal.buscarNumMovimientoMedidor();
    }

    @Override
    public TbMovimientoMedidor buscarMovimientoMedidor(Integer id) throws Exception {

        return administrarMedidorBusinessLocal.buscarMovimientoMedidor(id);
    }

    @Override
    public List<TbMantenimiento> buscarMantenimientosDesdeMovimientos(Integer numMovimiento) throws Exception {

        return administrarMedidorBusinessLocal.buscarMantenimientosDesdeMovimientos(numMovimiento);
    }

    @Override
    public List<TbPruebaContrastacion> buscarPruebasContrastacionDesdeMovimientos(Integer numMovimiento) throws Exception {
        return administrarMedidorBusinessLocal.buscarPruebasContrastacionDesdeMovimientos(numMovimiento);
    }

    @Override
    public void registrarPrecinto(TbPrecinto precinto) throws Exception {
        TbPrecinto tbPrecinto = administrarMedidorBusinessLocal.buscarPrecintoMedidor(precinto.getIdPrecinto());
        if (tbPrecinto == null) {
            administrarMedidorBusinessLocal.registrarPrecinto(precinto);
        } else {
            //Exception exception = new Exception("El Precinto ya se encuentra registrado");
            throw new ExceptionComercial("El Precinto ya se encuentra registrado");
        }
    }

    @Override
    public void actualizarPrecinto(TbPrecinto precinto) throws Exception {
        administrarMedidorBusinessLocal.actualizarPrecinto(precinto);
    }

    @Override
    public void eliminarPrecinto(TbPrecinto precinto) throws Exception {
        administrarMedidorBusinessLocal.eliminarPrecinto(precinto);
    }

    @Override
    public TbPrecinto buscarPrecintoMedidor(Object id) throws Exception {
        return administrarMedidorBusinessLocal.buscarPrecintoMedidor(id);
    }

    @Override
    public TbSuministro buscarClienteActualMedidor(TbMedidor tbMedidor) throws Exception {
        return consultaTipoBusinessLocal.buscarClienteActualMedidor(tbMedidor);
    }

    //Reporte
    @Override
    public JasperPrint generarReporte(String reporte, Map parametros) throws SQLException, JRException, IOException {
        return reporteBusinessLocal.generarReporte(reporte, parametros);
    }

    @Override
    public JasperPrint generarReporteSinConexion(String reporte, Map parametros, List lista) throws JRException, IOException {
        return reporteBusinessLocal.generarReporteSinConexion(reporte, parametros, lista);
    }

    @Override
    public List<TableBeanBinding_PruebaCMedidor> buscarListaPruebasContMedidor(TbMovimientoMedidor tbMovimientoMedidor) throws Exception {
        return beanBindingBusinessLocal.buscarListaPruebasContMedidor(tbMovimientoMedidor);
    }

    @Override
    public List<TableBeanBinding_PruebaCMedidor> buscarListaPruebasContMedidor(TbMedidor TbMedidor) throws Exception {
        return beanBindingBusinessLocal.buscarListaPruebasContMedidor(TbMedidor);
    }

    //Mantenimiento
    @Override
    public void registrarMantenimiento(TbMantenimiento tbMantenimiento) throws Exception {
        administrarMedidorBusinessLocal.registrarMantenimiento(tbMantenimiento);
    }

    @Override
    public void actualizarMantenimiento(TbMantenimiento tbMantenimiento) throws Exception {
        administrarMedidorBusinessLocal.actualizarMantenimiento(tbMantenimiento);
    }

    @Override
    public void eliminarMantenimiento(TbMantenimiento tbMantenimiento) throws Exception {
        administrarMedidorBusinessLocal.eliminarMantenimiento(tbMantenimiento);
    }

    @Override
    public TbMantenimiento buscarMantenimiento(Object id) throws Exception {
        return administrarMedidorBusinessLocal.buscarMantenimiento(id);
    }
    //Detalle Mantenimiento

    @Override
    public void registrarDetalleMantenimiento(TbDetalleMantenimiento tbDetalleMantenimiento) throws Exception {
        administrarMedidorBusinessLocal.registrarDetalleMantenimiento(tbDetalleMantenimiento);
    }

    @Override
    public void actualizarDetalleMantenimiento(TbDetalleMantenimiento tbDetalleMantenimiento) throws Exception {
        administrarMedidorBusinessLocal.actualizarDetalleMantenimiento(tbDetalleMantenimiento);
    }

    @Override
    public void eliminarDetalleMantenimiento(TbDetalleMantenimiento tbDetalleMantenimiento) throws Exception {
        administrarMedidorBusinessLocal.eliminarDetalleMantenimiento(tbDetalleMantenimiento);
    }

    @Override
    public TbDetalleMantenimiento buscarDetalleMantenimiento(Object id) throws Exception {
        return administrarMedidorBusinessLocal.buscarDetalleMantenimiento(id);
    }
    //Prueba de Contrastacion del Medidor

    @Override
    public void registrarTbPruebaContrastacion(TbPruebaContrastacion tbPruebaContrastacion,boolean medidorParaDescartar) throws Exception {
        administrarMedidorBusinessLocal.registrarTbPruebaContrastacionBusiness(tbPruebaContrastacion, medidorParaDescartar);
    }

    @Override
    public void actualizarTbPruebaContrastacion(TbPruebaContrastacion tbPruebaContrastacion) throws Exception {
        administrarMedidorBusinessLocal.actualizarTbPruebaContrastacionBusiness(tbPruebaContrastacion);
    }

    @Override
    public void eliminarTbPruebaContrastacion(TbPruebaContrastacion tbPruebaContrastacion) throws Exception {
        administrarMedidorBusinessLocal.eliminarTbPruebaContrastacionBusiness(tbPruebaContrastacion);
    }
    //Lugar de Contrastación

    @Override
    public void registrarLugarContrastacion(TbLugarContrastacion tbLugarContrastacion) throws Exception {
        administrarMedidorBusinessLocal.registrarLugarContrastacion(tbLugarContrastacion);
    }

    @Override
    public void actualizarLugarContrastacion(TbLugarContrastacion tbLugarContrastacion) throws Exception {
        administrarMedidorBusinessLocal.actualizarLugarContrastacion(tbLugarContrastacion);
    }

    @Override
    public void eliminarLugarContrastacion(TbLugarContrastacion tbLugarContrastacion) throws Exception {
        administrarMedidorBusinessLocal.eliminarLugarContrastacion(tbLugarContrastacion);
    }

    @Override
    public TbLugarContrastacion buscarLugarContrastacion(Object id) throws Exception {
        return administrarMedidorBusinessLocal.buscarLugarContrastacion(id);
    }

    @Override
    public int buscarNumTbPruebaContrastacion() throws Exception {
        return administrarMedidorBusinessLocal.buscarNumTbPruebaContrastacion();
    }

    @Override
    public TbPruebaContrastacion buscarTbPruebaContrastacion(int id) throws Exception {
        return administrarMedidorBusinessLocal.buscarTbPruebaContrastacion(id);
    }

    @Override
    public TbSuministro buscarSuministro(String idCliente) throws ExceptionComercial, Exception {
        return consultaTipoBusinessLocal.buscarSuministro(idCliente);
    }

    @Override
    public void actualizarSecuenciaLecturaHabilitada(long numInscripcion, boolean habilitada) throws ExceptionComercial, Exception {
        consultaTipoBusinessLocal.actualizarSecuenciaLecturaHabilitada(numInscripcion, habilitada);
    }

    @Override
    public TbPlanMantenimiento buscarTbPlanMantenimiento(Object id) throws Exception {
        return consultaTipoBusinessLocal.buscarTbPlanMantenimiento(id);
    }

    @Override
    public TbMovimientoMedidor buscarUltimoMovimientoMedidor(TbMedidor tbMedidor) throws Exception {
        return consultaTipoBusinessLocal.buscarUltimoMovimientoMedidor(tbMedidor);
    }

    @Override
    public List<TableBeanBinding_PlanMantenimientoMedidor> buscarListaPlanMantenimientoMedidor(TbMedidor tbMedidor) throws Exception {
        return beanBindingBusinessLocal.buscarListaPlanMantenimientoMedidor(tbMedidor);
    }

    @Override
    public List<TableBeanBinding_Precinto> buscarListaPrecintoMedidor(TbMedidor tbMedidor) throws Exception {
        return beanBindingBusinessLocal.buscarListaPrecintoMedidor(tbMedidor);
    }

    @Override
    public List<TableBeanBinding_LugarContrastacion> buscarListaLugarContrastacion(String id_lugar_contrastacion) throws Exception {
        return beanBindingBusinessLocal.buscarListaLugarContrastacion(id_lugar_contrastacion);
    }

    @Override
    public List<TableBeanBinding_PlanMantenimiento> buscarListaDetallePlanMantenimiento(TbPlanMantenimiento tbPlanMantenimiento) throws Exception {
        return beanBindingBusinessLocal.buscarListaDetallePlanMantenimiento(tbPlanMantenimiento);
    }

    @Override
    public List<TableBeanBinding_PlanMantenimiento> buscarListaDetallePlanMantenimiento(TbPlanMantenimiento tbPlanMantenimiento, int pagActual, int pagTamanno) throws Exception {
        return beanBindingBusinessLocal.buscarListaDetallePlanMantenimiento(tbPlanMantenimiento, pagActual, pagTamanno);
    }

    @Override
    public List<TableBeanBinding_CabPlanMantenimiento> buscarListaPlanMantenimeintoP() throws Exception {
        return beanBindingBusinessLocal.buscarListaPlanMantenimeintoP();
    }

    @Override
    public List<TableBeanBinding_CabPlanMantenimiento> buscarListaPlanMantenimeintoC() throws Exception {
        return beanBindingBusinessLocal.buscarListaPlanMantenimeintoC();
    }

    @Override
    public String eliminarPlanMantenimiento(TbPlanMantenimiento tbPlanMantenimiento) throws Exception {
        try {
            return planMantenimientoBusinessLocal.eliminarPlanMantenimiento(tbPlanMantenimiento);
        } catch (Exception ex) {
            verlog.warn(ex.toString(), ex);
            throw ex;
        }
    }

    @Override
    public String generarPlanMantenimientoActual(Integer[] listProvincias, Integer[] listDistritos, Integer cod_sector, Integer cod_cate, Integer cod_urba, Integer cod_calle, Integer meses, Integer anio, String id_marca, Integer id_diametro, Integer volumen, Integer id_grupo, Integer cantidad) throws RuntimeException {
        return planMantenimientoBusinessLocal.generarPlanMantenimientoActual(listProvincias, listDistritos, cod_sector, cod_cate, cod_urba, cod_calle, meses, anio, id_marca, id_diametro, volumen, id_grupo, cantidad);
    }

    @Override
    public int obtenerNumMedidorPlanMantenimientoActual(Integer[] listProvincias, Integer[] listDistritos, Integer cod_sector, Integer cod_cate, Integer cod_urba, Integer cod_calle, Integer meses, Integer anio, String id_marca, Integer id_diametro, Integer volumen, Integer id_grupo, Integer cantidad) throws RuntimeException {
        return planMantenimientoBusinessLocal.obtenerNumMedidorPlanMantenimientoActual(listProvincias, listDistritos, cod_sector, cod_cate, cod_urba, cod_calle, meses, anio, id_marca, id_diametro, volumen, id_grupo, cantidad);
    }

    @Override
    public int obtenerNumMedidorPlanMantenimientoCorrectivoActual(Integer[] listProvincias, Integer[] listDistritos,Integer cod_cate,Integer num_anios, Boolean reclamo) throws Exception {
        return planMantenimientoBusinessLocal.obtenerNumMedidorPlanMantenimientoCorrectivoActual(listProvincias, listDistritos, cod_cate, num_anios, reclamo);
    }

    @Override
    public String generarPlanMantenimientoCorrectivoActual(Integer[] listProvincias, Integer[] listDistritos,Integer cod_cate,Integer num_anios, Boolean reclamo,Integer cantidad) throws Exception {
        return planMantenimientoBusinessLocal.generarPlanMantenimientoCorrectivoActual(listProvincias, listDistritos, cod_cate, num_anios, reclamo,cantidad);
    }

    @Override
    public List<TbDistrito> buscarDistritos(int regcod) throws Exception {
        return generarEstadisticaConsumoBusinessLocal.buscarDistritos(regcod);
    }

    @Override
    public List<TbDistrito> buscarDistritosAll() throws Exception {
        return generarEstadisticaConsumoBusinessLocal.buscarDistritosAll();
    }
    
    @Override
    public List<TbDistrito> buscarDistritosAllSC() {
        return generarEstadisticaConsumoBusinessLocal.buscarDistritosAllSC();
    }

    @Override
    public List<TbProvincia> buscarProvincias() throws Exception {
        return generarEstadisticaConsumoBusinessLocal.buscarProvincias();
    }

    @Override
    public TbProvincia buscarProvincia(int regcod) throws Exception {
        return generarEstadisticaConsumoBusinessLocal.buscarProvincia(regcod);
    }

    @Override
    public List<TbZona> buscarZonas(int provcod, int distcod) throws Exception {
        return generarEstadisticaConsumoBusinessLocal.buscarZonas(provcod, distcod);
    }

    @Override
    public List<TbVia> buscarVias(int provcod, int distcod) throws Exception {
        return generarEstadisticaConsumoBusinessLocal.buscarVias(provcod, distcod);
    }

    @Override
    public List<TbCategoria> buscarCategorias() throws Exception {
        return generarEstadisticaConsumoBusinessLocal.buscarCategorias();
    }

    @Override
    public List<LugaresContrastacionBean> buscarLugaresContrastacion() throws Exception {
        return generarEstadisticaConsumoBusinessLocal.buscarLugaresContrastacion();
    }

    @Override
    public List<TbSectorComercial> buscarSectores(int regcod, int zoncod) throws Exception {
        return generarEstadisticaConsumoBusinessLocal.buscarSectores(regcod, zoncod);
    }

    @Override
    public List<TbGrupo> buscarGrupos(int regcod) throws Exception {
        return generarEstadisticaConsumoBusinessLocal.buscarGrupos(regcod);
    }
    
    @Override
    public List<TbZonal> buscarZonalesAll() throws Exception {
        return generarEstadisticaConsumoBusinessLocal.buscarZonalesAll();
    }
    
    @Override
    public List<TbZonal> buscarZonalesAllSessionConsulta() throws Exception {
        return generarEstadisticaConsumoBusinessLocal.buscarZonalesAllSessionConsulta();
    }

    @Override
    public TbMarca buscarTbMarca(Object id) throws Exception {
        return mantenimientoTablasTipoBusinessLocal.buscarTbMarca(id);
    }

    @Override
    public void eliminarMedidorInoperativo(String idMedidor) throws Exception {
        administrarMedidorBusinessLocal.eliminarMedidorInoperativo(idMedidor);
    }
    
    @Override
    public void declararMedidorOperativo(String idMedidor) throws Exception {
        administrarMedidorBusinessLocal.declararMedidorOperativo(idMedidor);
    }

    @Override
    public List<TbDistrito> buscarDistritos_sp(int regcod) throws Exception {
        return consultaTipoBusinessLocal.buscarDistritos_sp(regcod);
    }

    @Override
    public List<TableBeanBinding_CabPlanMantenimiento> buscarListaPlanMantenimientoRegionZona(String id_tipo_plan,
            int anio, int mes, int id_region, int id_zona) throws Exception {

        return beanBindingBusinessLocal.buscarListaPlanMantenimientoProvinciaDistrito(id_tipo_plan, anio, mes, id_region, id_zona);
    }

    @Override
    public List<TableBeanBinding_DetalleMedidorZonaSICI> buscarListaDatosArchivoSICIHistoricoClienteMedidor(int region,
            int zona, String fecha) throws Exception {
        return beanBindingBusinessLocal.buscarListaDatosArchivoSICIHistoricoClienteMedidor(region, zona, fecha);
    }

    @Override
    public List<TableBeanBinding_DetalleMedidorZonaSICI> buscarListaDatosArchivoSICIHistoricoClienteMedidor(int region,
            int zona, String fechaIni, String fechaFin) throws Exception {
        return reporteBusinessLocal.getListaDatosArchivoSICIHistoricoClienteMedidor(region, zona, fechaIni, fechaFin);
    }

    @Override
    public List<TableBeanBinding_DetalleMedidorZonaSICI> buscarListaDatosArchivoSICIHistoricoClienteMedidorPorFechaInstalacion(int region,
            int zona, String fechaIni, String fechaFin) throws Exception {
        return beanBindingBusinessLocal.buscarListaDatosArchivoSICIHistoricoClienteMedidorPorFechaInstalacion(region, zona, fechaIni, fechaFin);
    }

    @Override
    public List<TableBeanBinding_BuscarMedidor> buscarListaBuscarMedidor(String cade) throws Exception {
        return beanBindingBusinessLocal.buscarListaBuscarMedidor(cade);
    }

    @Override
    public TbObjetoTipo buscarObjeto(String idTabla, String idObjeto) throws Exception {
        return this.mantenimientoTablasTipoBusinessLocal.buscarObjeto(idTabla, idObjeto);
    }

    @Override
    public List<TbSectorComercial> buscarSectoresAll() throws Exception {
        List<TbSectorComercial> lista = generarEstadisticaConsumoBusinessLocal.buscarSectoresAll();
        return lista;
    }

    @Override
    public List<TbGrupo> buscarGruposAll() throws Exception {
        List<TbGrupo> lista = generarEstadisticaConsumoBusinessLocal.buscarGruposAll();
        return lista;
    }

    @Override
    public List<TbZona> buscarZonasAll() throws Exception {
        List<TbZona> lista = generarEstadisticaConsumoBusinessLocal.buscarZonasAll();
        return lista;
    }

    @Override
    public List<TbLocalidad> buscarLocalidadesAll() throws Exception {
        List<TbLocalidad> lista = generarEstadisticaConsumoBusinessLocal.buscarLocalidadesAll();
        return lista;
    }

    @Override
    public TbLocalidad buscarLocalidad(Long corrLocalidad) throws Exception {
        return generarEstadisticaConsumoBusinessLocal.buscarLocalidad(corrLocalidad);
    }

    @Override
    public List<TbVia> buscarViasAll() throws Exception {
        List<TbVia> lista = generarEstadisticaConsumoBusinessLocal.buscarViasAll();
        return lista;
    }

    @Override
    public List<TableBeanBinding_MantenimientoMedidor> buscarListaMantenimientoMedidor23(String idMedidor, TbMovimientoMedidor tbMovimientoMedidor) throws Exception {
        return this.beanBindingBusinessLocal.buscarListaMantenimientoMedidor23(idMedidor, tbMovimientoMedidor);
    }

    @Override
    public void registrarTbModeloMarca(TbModeloMarca tbModeloMarca) throws Exception {
        mantenimientoTablasTipoBusinessLocal.registrarTbModeloMarca(tbModeloMarca);
    }

    @Override
    public void actualizarTbModeloMarca(TbModeloMarca tbModeloMarca) throws Exception {
        mantenimientoTablasTipoBusinessLocal.actualizarTbModeloMarca(tbModeloMarca);
    }

    @Override
    public void eliminarTbModeloMarca(TbModeloMarca tbModeloMarca) throws Exception {
        mantenimientoTablasTipoBusinessLocal.eliminarTbModeloMarca(tbModeloMarca);
    }

    @Override
    public TbModeloMarca buscarTbModeloMarca(String idMarca, String idModelo) throws Exception {
        return mantenimientoTablasTipoBusinessLocal.buscarTbModeloMarca(idMarca, idModelo);
    }

    @Override
    public List<TbSectorAgua> buscarTodosSectorAgua_ProvDis(int id_provincia, int id_distrito) throws Exception{
        List<TbSectorAgua> lista = new ArrayList<TbSectorAgua>();
        lista = mantenimientoTablasTipoBusinessLocal.buscarTodosSectorAgua_ProvDis(id_provincia, id_distrito);
        return lista;
    }

    @Override
    public List<TbSectorDesague> buscarTodosSectorDesague_ProvDis(int id_provincia, int id_distrito) throws Exception{
        List<TbSectorDesague> lista;
        lista = mantenimientoTablasTipoBusinessLocal.buscarTodosSectorDesague_ProvDis(id_provincia, id_distrito);
        return lista;
    }

    @Override
    public List<TbMedidoresInoperativos> buscarMedidoresInoperativos(String idMedidor) throws Exception {
        return this.consultaTipoBusinessLocal.buscarMedidoresInoperativos(idMedidor);
    }

    @Override
    public Long buscarSuministroAsignado(String id_medidor) throws Exception {
        return administrarMedidorBusinessLocal.buscarSuministroAsignado(id_medidor);
    }

    @Override
    public int is_Medidor_en_PlanPreventivo_SinEjecutar(String cod_medidor) throws Exception {
        return administrarMedidorBusinessLocal.is_Medidor_en_PlanPreventivo_SinEjecutar(cod_medidor);
    }

    @Override
    public TbParametros buscarParametro(String idParametro) throws Exception {
        return consultaTipoBusinessLocal.buscarParametro(idParametro);
    }

    @Override
    public List<TO_ObjetoTipo> buscarListaTipoHistTipoMovFiltrada(Long numInscripcion, String idMedidor) throws Exception {
        List<TbObjetoTipo> lista = new ArrayList<TbObjetoTipo>();
        TbDetalleClienteMedidorHistorico ultimo = consultaTipoBusinessLocal.buscarUltimoDetalleClienteMedidor(numInscripcion, idMedidor);
        TbObjetoTipo tbObjetoTipo = null;
        List<TO_ObjetoTipo> convierteObjetoTipoATO = null;
        boolean esMedidorRobado = administrarMedidorBusinessLocal.esMedidorRobado(idMedidor);
        if (ultimo == null) {
            if(esMedidorRobado)throw new ExceptionComercial("EL MEDIDOR "+idMedidor+" HA SIDO REPORTADO COMO ROBADO");
            tbObjetoTipo = Parametro.IdTipoMovimientoT_INSTALACION.toTbObjetoTipo();
            lista.add(tbObjetoTipo);
            convierteObjetoTipoATO = Utiles_Convert_Entidad_TO.convierteObjetoTipoATO(lista);
            return convierteObjetoTipoATO;
        }

        String idTipoMovT = ultimo.getIdTipoMovT();

        if (idTipoMovT.equals(Parametro.IdTipoMovimientoT_INSTALACION.getVal()) || idTipoMovT.equals(Parametro.IdTipoMovimientoT_REINSTALACION.getVal())) {
            tbObjetoTipo = Parametro.IdTipoMovimientoT_RETIRO_DEFINITIVO.toTbObjetoTipo();
            lista.add(tbObjetoTipo);
            if(!esMedidorRobado){
                tbObjetoTipo = Parametro.IdTipoMovimientoT_RETIRO_TEMPORAL.toTbObjetoTipo();
                lista.add(tbObjetoTipo);
            }            
        } else if (idTipoMovT.equals(Parametro.IdTipoMovimientoT_RETIRO_DEFINITIVO.getVal())) {
            if(esMedidorRobado)throw new ExceptionComercial("EL MEDIDOR "+idMedidor+" HA SIDO REPORTADO COMO ROBADO");
            tbObjetoTipo = Parametro.IdTipoMovimientoT_INSTALACION.toTbObjetoTipo();
            lista.add(tbObjetoTipo);
        } else if (idTipoMovT.equals(Parametro.IdTipoMovimientoT_RETIRO_TEMPORAL.getVal())) {            
            if(!esMedidorRobado){
                tbObjetoTipo = Parametro.IdTipoMovimientoT_REINSTALACION.toTbObjetoTipo();
                lista.add(tbObjetoTipo);
            }            
            tbObjetoTipo = Parametro.IdTipoMovimientoT_RETIRO_DEFINITIVO.toTbObjetoTipo();
            lista.add(tbObjetoTipo);
        }
        convierteObjetoTipoATO = Utiles_Convert_Entidad_TO.convierteObjetoTipoATO(lista);
        return convierteObjetoTipoATO;
    }
    
    @Override
    public List<TO_Cliente_Nombre_Direccion> buscarClienteByNombreDireccion(int tipoBusqueda, String nombreCliente, String direccion) throws Exception {
        List<TO_Cliente_Nombre_Direccion> lista = new ArrayList<TO_Cliente_Nombre_Direccion>();
        lista = consultaTipoBusinessLocal.buscarClienteByNombreDireccion(tipoBusqueda, nombreCliente, direccion);
        return lista;
    }

    @Override
    public void registrarActualizarTbObjetoTipo(TbObjetoTipo tbObjetoTipo, boolean esNuevo) throws Exception {
        mantenimientoTablasTipoBusinessLocal.registrarActualizarTbObjetoTipo(tbObjetoTipo, esNuevo);
    }

    @Override
    public TbDistrito buscarDistrito(TbDistritoPK tbDistritoPK) throws RuntimeException {
        return generarEstadisticaConsumoBusinessLocal.buscarDistrito(tbDistritoPK);
    }
    //**************************************************************************

    public ModeloMarcaBusinessLocal getModeloMarcaBusinessLocal() {
        return modeloMarcaBusinessLocal;
    }

    public void setModeloMarcaBusinessLocal(ModeloMarcaBusinessLocal modeloMarcaBusinessLocal) {
        this.modeloMarcaBusinessLocal = modeloMarcaBusinessLocal;
    }

    public AdministrarAlertasDAO getAdministrarAlertasDAO() {
        return administrarAlertasDAO;
    }

    public void setAdministrarAlertasDAO(AdministrarAlertasDAO administrarAlertasDAO) {
        this.administrarAlertasDAO = administrarAlertasDAO;
    }

    public AdministrarMedidorBusinessLocal getAdministrarMedidorBusinessLocal() {
        return administrarMedidorBusinessLocal;
    }

    public void setAdministrarMedidorBusinessLocal(AdministrarMedidorBusinessLocal administrarMedidorBusinessLocal) {
        this.administrarMedidorBusinessLocal = administrarMedidorBusinessLocal;
    }

    public BeanBindingBusinessLocal getBeanBindingBusinessLocal() {
        return beanBindingBusinessLocal;
    }

    public void setBeanBindingBusinessLocal(BeanBindingBusinessLocal beanBindingBusinessLocal) {
        this.beanBindingBusinessLocal = beanBindingBusinessLocal;
    }

    public ConsultaTipoBusinessLocal getConsultaTipoBusinessLocal() {
        return consultaTipoBusinessLocal;
    }

    public void setConsultaTipoBusinessLocal(ConsultaTipoBusinessLocal consultaTipoBusinessLocal) {
        this.consultaTipoBusinessLocal = consultaTipoBusinessLocal;
    }

    public GenerarArchivosBusinessLocal getGenerarArchivosBusinessLocal() {
        return generarArchivosBusinessLocal;
    }

    public void setGenerarArchivosBusinessLocal(GenerarArchivosBusinessLocal generarArchivosBusinessLocal) {
        this.generarArchivosBusinessLocal = generarArchivosBusinessLocal;
    }

    public GenerarEstadisticaConsumoBusinessLocal getGenerarEstadisticaConsumoBusinessLocal() {
        return generarEstadisticaConsumoBusinessLocal;
    }

    public void setGenerarEstadisticaConsumoBusinessLocal(GenerarEstadisticaConsumoBusinessLocal generarEstadisticaConsumoBusinessLocal) {
        this.generarEstadisticaConsumoBusinessLocal = generarEstadisticaConsumoBusinessLocal;
    }

    public MantenimientoParametrosBusinessLocal getMantenimientoParametrosBusinessLocal() {
        return mantenimientoParametrosBusinessLocal;
    }

    public void setMantenimientoParametrosBusinessLocal(MantenimientoParametrosBusinessLocal mantenimientoParametrosBusinessLocal) {
        this.mantenimientoParametrosBusinessLocal = mantenimientoParametrosBusinessLocal;
    }

    public MantenimientoTablasTipoBusinessLocal getMantenimientoTablasTipoBusinessLocal() {
        return mantenimientoTablasTipoBusinessLocal;
    }

    public void setMantenimientoTablasTipoBusinessLocal(MantenimientoTablasTipoBusinessLocal mantenimientoTablasTipoBusinessLocal) {
        this.mantenimientoTablasTipoBusinessLocal = mantenimientoTablasTipoBusinessLocal;
    }

    public PlanMantenimientoBusinessLocal getPlanMantenimientoBusinessLocal() {
        return planMantenimientoBusinessLocal;
    }

    public void setPlanMantenimientoBusinessLocal(PlanMantenimientoBusinessLocal planMantenimientoBusinessLocal) {
        this.planMantenimientoBusinessLocal = planMantenimientoBusinessLocal;
    }

    public ReporteBusinessLocal getReporteBusinessLocal() {
        return reporteBusinessLocal;
    }

    public void setReporteBusinessLocal(ReporteBusinessLocal reporteBusinessLocal) {
        this.reporteBusinessLocal = reporteBusinessLocal;
    }
    PlanMantenimientoBusinessLocal planMantenimientoBusinessLocal;
    AdministrarMedidorBusinessLocal administrarMedidorBusinessLocal;
    BeanBindingBusinessLocal beanBindingBusinessLocal;
    MantenimientoParametrosBusinessLocal mantenimientoParametrosBusinessLocal;
    MantenimientoTablasTipoBusinessLocal mantenimientoTablasTipoBusinessLocal;
    ConsultaTipoBusinessLocal consultaTipoBusinessLocal;
    ReporteBusinessLocal reporteBusinessLocal;
    GenerarEstadisticaConsumoBusinessLocal generarEstadisticaConsumoBusinessLocal;
    GenerarArchivosBusinessLocal generarArchivosBusinessLocal;
    ModeloMarcaBusinessLocal modeloMarcaBusinessLocal;
    AdministrarAlertasDAO administrarAlertasDAO;
    @Autowired
    private ServicioUsuario servicioUsuario;
    @Autowired
    private ServicioListas servicioListas;

    @Override
    public void declararMedidorInoperativo(TbMedidor tbMedidor, TbMedidoresInoperativos tbMedidoresInoperativos) throws Exception{
        administrarMedidorBusinessLocal.declararMedidorInoperativo(tbMedidor, tbMedidoresInoperativos);
    }

    @Override
    public TbMedidoresInoperativos buscarMedidorInoperativo(String idMedidor) throws RuntimeException {
        return administrarMedidorBusinessLocal.buscarMedidorInoperativo(idMedidor);
    }
    
    @Override
    public TbMedidorEnvioLaboratorio obtenerTbMedidorEnvioLaboratorioByCodMedidor(String id_medidor) throws Exception{
        return administrarMedidorBusinessLocal.obtenerTbMedidorEnvioLaboratorioByCodMedidor(id_medidor);
    }
    @Override
    public boolean medidorTieneEnvioLaboratorioPendiente(String id_medidor) throws Exception{
        return administrarMedidorBusinessLocal.medidorTieneEnvioLaboratorioPendiente(id_medidor);
    }
    @Override
    public TbMedidorEnvioLaboratorio enviarMedidorToLaboratorio(DatosEnvioMedidorLaboratorio datosEnvioMedidorLaboratorio) throws Exception{
        return administrarMedidorBusinessLocal.enviarMedidorToLaboratorio(datosEnvioMedidorLaboratorio);
    }
    
    @Override
    public List<me_TableBeanBinding_PruebasContrastacionXReclamo> buscarPruebasDeContrastacionPorReclamo(Map parametros) throws Exception{
        return beanBindingBusinessLocal.buscarPruebasDeContrastacionPorReclamo(parametros);
    }
    
    @Override
    public String obtenerMedidorAsignadoSuministro(Long numInscripcion)throws Exception{
        return administrarMedidorBusinessLocal.obtenerMedidorAsignadoSuministro(numInscripcion);
    }
    
    @Override
    public List<BeanGestionMedidores> obtenerResumenGestionMedidores(Integer idProvincia, Integer idDistrito, Integer idSector) throws Exception{
        return administrarMedidorBusinessLocal.obtenerResumenGestionMedidores(idProvincia, idDistrito, idSector);
    }
    
    @Override
    public List<BeanGestionMedidoresDetalle> obtenerDetalleGestionMedidores(Integer idFiltro, Integer idProvincia, Integer idDistrito, Integer idSector, Integer idCategoria) throws Exception {
        return administrarMedidorBusinessLocal.obtenerDetalleGestionMedidores(idFiltro, idProvincia, idDistrito, idSector, idCategoria);
    }
    
    @Override
    public List<TbSectorAgua> buscarSectorAguaBySectorCalidad(int idSectorCalidadAgua) throws RuntimeException {
        List<TbSectorAgua> lista = new ArrayList<TbSectorAgua>();
        lista = mantenimientoTablasTipoBusinessLocal.buscarSectorAguaBySectorCalidad(idSectorCalidadAgua);
        return lista;
    }
    
    @Override
    public TO_VerificacionMedidor buscarVerificacionInicial(String idMedidor) throws Exception {
        return administrarMedidorBusinessLocal.buscarVerificacionInicial(idMedidor);
    }
    
    @Override
    public void guardarVerificacionInicial(TO_VerificacionMedidor toVerificacionMedidor) throws Exception {
        administrarMedidorBusinessLocal.guardarVerificacionInicial(toVerificacionMedidor);
    }
    
    @Override
    public List<TO_VerificacionMedidor> buscarListaVerificacionPosterior(String idMedidor) throws Exception {
        return administrarMedidorBusinessLocal.buscarListaVerificacionPosterior(idMedidor);
    }
    
    @Override
    public Long obtenerSuministroAsignadoMedidor(String idMedidor)throws Exception{
        return administrarMedidorBusinessLocal.obtenerSuministroAsignadoMedidor(idMedidor);
    }
    
    @Override
    public List<TbUnidadVerificacionMetrologica> buscarTiposUVM() throws Exception {
        return generarEstadisticaConsumoBusinessLocal.buscarTiposUVM();
    }
}
