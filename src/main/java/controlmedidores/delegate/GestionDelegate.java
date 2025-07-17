/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package controlmedidores.delegate;

import analisisconsumos.facade.GestionAnalisisConsumoFacadeRemote;
import comercial.entity.TbCategoria;
import comercial.entity.TbDetalleClienteMedidorHistorico;
import comercial.entity.TbDetalleMantenimiento;
import comercial.entity.TbDistrito;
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
import comercial.entity.TbPeriodo;
import comercial.entity.TbPlanMantenimiento;
import comercial.entity.TbPrecinto;
import comercial.entity.TbProvincia;
import comercial.entity.TbPruebaContrastacion;
import comercial.entity.TbSectorAgua;
import comercial.entity.TbSectorCalidadAgua;
import comercial.entity.TbSectorComercial;
import comercial.entity.TbSectorDesague;
import comercial.entity.TbSuministro;
import comercial.entity.TbTablaTipo;
import comercial.entity.TbUnidadVerificacionMetrologica;
import comercial.entity.TbVerificacionInicial;
import comercial.entity.TbVia;
import comercial.entity.TbZona;
import comercial.entity.TbZonal;
import controlmedidores.facade.GestionFacadeMedidoresRemote;
import exceptions.ExceptionComercial;
import helper.Fecha;
import helper.SeudoTO;
import helperWeb.HelperCadenas;
import java.io.File;
import java.io.IOException;
import java.io.Serializable;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import javax.naming.NamingException;
import jakarta.servlet.ServletException;
import net.sf.jasperreports.engine.JRException;
import net.sf.jasperreports.engine.JasperPrint;
import net.sf.json.JSONArray;
import net.sf.json.JSONObject;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import org.springframework.stereotype.Service;

import pojo.BeanGestionMedidores;
import pojo.BeanGestionMedidoresDetalle;
import pojo.DatosEnvioMedidorLaboratorio;
import pojo.LugaresContrastacionBean;
import pojo.RegistroConsumoBean;
import pojo.TableBeanBinding_BuscarMedidor;
import pojo.TableBeanBinding_CabPlanMantenimiento;
import pojo.TableBeanBinding_DetalleClienteMedidor;
import pojo.TableBeanBinding_DetalleMedidorCliente;
import pojo.TableBeanBinding_DetalleMedidorZonaSICI;
import pojo.TableBeanBinding_EstadisticosConsumos;
import pojo.TableBeanBinding_HistoricoConsumoDiario;
import pojo.TableBeanBinding_MantenimientoMedidor;
import pojo.TableBeanBinding_MovimientoMedidor;
import pojo.TableBeanBinding_PeriodosProcesados;
import pojo.TableBeanBinding_PlanMantenimiento;
import pojo.TableBeanBinding_PlanMantenimientoMedidor;
import pojo.TableBeanBinding_Precinto;
import pojo.TableBeanBinding_PruebaCMedidor;
import pojo.TableBeanBinding_TablaTipo;
import pojo.TotfacBean;
import pojo.me_TableBeanBinding_PruebasContrastacionXReclamo;
import to.TO_Cliente_Nombre_Direccion;
import to.TO_ObjetoTipo;
import to.TO_VerificacionMedidor;

/**
 *
 *
 */
@Service
public class GestionDelegate implements Serializable {

    private static Logger verlog = LoggerFactory.getLogger(GestionDelegate.class);
    
    @Autowired
    private GestionFacadeMedidoresRemote gestionFacadeRemote;
    @Autowired
    private GestionAnalisisConsumoFacadeRemote gestionAnalisisConsumoFacadeRemote;

    public List<TbModeloMarca> buscarModeloMarcaAll() throws Exception {
        return gestionFacadeRemote.buscarModeloMarcaAll();

    }

    public void conectarControlMedidores() throws NamingException, ServletException {
        try {
            if (gestionFacadeRemote == null) {
            } else {
            }
        } catch (Exception e) {
            throw new ServletException(e);
        }
    }

    /******************REGISTRO BUSINESS***************************/
    public List<TbMarca> buscarListaTbMarca() throws Exception {
        return gestionFacadeRemote.buscarListaTbMarca();
    }

    public List<TbTablaTipo> buscarListaTablaTipo() throws Exception {
        return gestionFacadeRemote.buscarListaTablaTipo();
    }
    
    public List<TableBeanBinding_TablaTipo> buscarListaObjetosTablasTipo(String id_tabla) throws Exception {
        return gestionFacadeRemote.buscarListaObjetosTablasTipo(id_tabla);
    }

    public List<TableBeanBinding_MovimientoMedidor> buscarListaMovimientosMedidor(TbMedidor tbMedidor) throws Exception {
        return gestionFacadeRemote.buscarListaMovimientosMedidor(tbMedidor);
    }

    public void eliminarObjetoTablaTipo(TbObjetoTipoPK tbObjetoTipoPK) throws Exception {
        gestionFacadeRemote.eliminarObjetoTablaTipo(tbObjetoTipoPK);
    }

    public void registrarTablaTipo(TbTablaTipo tbTablaTipo) throws Exception {
        gestionFacadeRemote.registrarTablaTipo(tbTablaTipo);
    }

    public void actualizarTablaTipo(TbTablaTipo tbTablaTipo) throws Exception {
        gestionFacadeRemote.actualizarTablaTipo(tbTablaTipo);
    }

    public void eliminarTablaTipo(TbTablaTipo tbTablaTipo) throws Exception {
        gestionFacadeRemote.eliminarTablaTipo(tbTablaTipo);
    }

    public void registrarTbMarca(TbMarca tbMarca) throws Exception {
        gestionFacadeRemote.registrarTbMarca(tbMarca);
    }

    public void actualizarTbMarca(TbMarca tbMarca) throws Exception {
        gestionFacadeRemote.actualizarTbMarca(tbMarca);
    }

    public void eliminarTbMarca(TbMarca tbMarca) throws Exception {
        gestionFacadeRemote.eliminarTbMarca(tbMarca);
    }

    public TbMarca buscarTbMarca(Object id) throws Exception {
        return gestionFacadeRemote.buscarTbMarca(id);
    }

    public List<TbObjetoTipo> buscarObjetoTipo(String idTabla) throws Exception {
        List<TbObjetoTipo> objetoTipo = gestionFacadeRemote.buscarObjetoTipo(idTabla);
        for (TbObjetoTipo tot : objetoTipo) {
            tot.setDescripcion(HelperCadenas.convierteComillasQuotHtml(tot.getDescripcion()));
        }
        return objetoTipo;
    }
    
    public List<TbObjetoTipo> buscarObjetoTipoSC(String idTabla) throws Exception {
        List<TbObjetoTipo> objetoTipo = gestionFacadeRemote.buscarObjetoTipoSC(idTabla);
        for (TbObjetoTipo tot : objetoTipo) {
            tot.setDescripcion(HelperCadenas.convierteComillasQuotHtml(tot.getDescripcion()));
        }
        return objetoTipo;
    }

    public TbObjetoTipo buscarObjetoTipo(String idTabla, String idObjeto) throws Exception {
        TbObjetoTipo buscarObjeto = gestionFacadeRemote.buscarObjeto(idTabla, idObjeto);
        buscarObjeto.setDescripcion(HelperCadenas.convierteComillasQuotHtml(buscarObjeto.getDescripcion()));
        return buscarObjeto;
    }

    public List<TbObjetoTipo> buscarAllObjetoTipo() throws Exception {
        return this.gestionFacadeRemote.buscarAllObjetoTipo();
    }

    public List<TbModeloMarca> buscarListaTbModeloMarca(TbMarca tbMarca) throws Exception {
        return gestionFacadeRemote.buscarListaTbModeloMarca(tbMarca);
    }

    public void registrarMedidor(TbMedidor tbMedidor) throws Exception {
        gestionFacadeRemote.registrarMedidor(tbMedidor);
    }

    public void actualizarMedidor(TbMedidor tbMedidor) throws Exception {
        gestionFacadeRemote.actualizarMedidor(tbMedidor);
    }

    public void eliminarMedidor(TbMedidor tbMedidor) throws Exception {
        gestionFacadeRemote.eliminarMedidor(tbMedidor);
    }

    public int buscarNumMedidor() throws Exception {
        return gestionFacadeRemote.buscarNumMedidor();
    }

    public TbMedidor buscarMedidor(String idMedidor) throws Exception {
        return gestionFacadeRemote.buscarMedidor(idMedidor);
    }
    
    public boolean esMedidorRobado(String codMedidor) throws Exception {
        return gestionFacadeRemote.esMedidorRobado(codMedidor);
    }
    
    //Movimiento del Medidor
    public void registrarMovimientoMedidor(TbMovimientoMedidor tbMovimientoMedidor) throws Exception {
        gestionFacadeRemote.registrarMovimientoMedidor(tbMovimientoMedidor);
    }

    public void actualizarMovimientoMedidor(TbMovimientoMedidor tbMovimientoMedidor) throws Exception {
        gestionFacadeRemote.actualizarMovimientoMedidor(tbMovimientoMedidor);
    }

    public void eliminarMovimientoMedidor(TbMovimientoMedidor tbMovimientoMedidor) throws Exception {
        gestionFacadeRemote.eliminarMovimientoMedidor(tbMovimientoMedidor);
    }

    public int buscarNumMovimientoMedidor() throws Exception {
        return gestionFacadeRemote.buscarNumMovimientoMedidor();
    }

    public TbMovimientoMedidor buscarMovimientoMedidor(Integer id) throws Exception {
        return gestionFacadeRemote.buscarMovimientoMedidor(id);
    }

    public List<TbMantenimiento> buscarMantenimientosDesdeMovimientos(Integer numMovimiento) throws Exception {
        return gestionFacadeRemote.buscarMantenimientosDesdeMovimientos(numMovimiento);
    }

    public List<TbPruebaContrastacion> buscarPruebasContrastacionDesdeMovimientos(Integer numMovimiento) throws Exception {
        return gestionFacadeRemote.buscarPruebasContrastacionDesdeMovimientos(numMovimiento);
    }

    public String buscarIdTabla(String descCampo) throws Exception {
        return gestionFacadeRemote.buscarIdTabla(descCampo);
    }

    public TbSuministro buscarClienteActualMedidor(TbMedidor tbMedidor) throws Exception {
        return gestionFacadeRemote.buscarClienteActualMedidor(tbMedidor);
    }

    public List<TableBeanBinding_PruebaCMedidor> buscarListaPruebasContMedidor(TbMovimientoMedidor tbMovimientoMedidor) throws Exception {
        return gestionFacadeRemote.buscarListaPruebasContMedidor(tbMovimientoMedidor);
    }

    public List<TableBeanBinding_PruebaCMedidor> buscarListaPruebasContMedidor(TbMedidor TbMedidor) throws Exception {
        return gestionFacadeRemote.buscarListaPruebasContMedidor(TbMedidor);
    }

//    public void registraMovimiento_Pruebas( List<TbPruebaContrastacion> pruebas,
//            TbMovimientoMedidor tbMovimientoMedidor)throws Exception{
//        gestionFacadeRemote.registraMovimiento_Pruebas(pruebas, tbMovimientoMedidor );
//    }
    //Prueba de Contrastacion del Medidor
    public void registrarTbPruebaContrastacion(TbPruebaContrastacion tbPruebaContrastacion,boolean medidorParaDescartar) throws Exception {
        gestionFacadeRemote.registrarTbPruebaContrastacion(tbPruebaContrastacion, medidorParaDescartar);
    }

    public void actualizarTbPruebaContrastacion(TbPruebaContrastacion tbPruebaContrastacion) throws Exception {
        gestionFacadeRemote.actualizarTbPruebaContrastacion(tbPruebaContrastacion);
    }

    public void eliminarTbPruebaContrastacion(TbPruebaContrastacion tbPruebaContrastacion) throws Exception {
        gestionFacadeRemote.eliminarTbPruebaContrastacion(tbPruebaContrastacion);
    }

    public int buscarNumTbPruebaContrastacion() throws Exception {
        return gestionFacadeRemote.buscarNumTbPruebaContrastacion();
    }

    public TbPruebaContrastacion buscarTbPruebaContrastacion(int id) throws Exception {
        return gestionFacadeRemote.buscarTbPruebaContrastacion(id);
    }

    public TbSuministro buscarSuministro(String idCliente) throws ExceptionComercial, Exception {
        return gestionFacadeRemote.buscarSuministro(idCliente);
    }

    public void actualizarSecuenciaLecturaHabilitada(long numInscripcion, boolean habilitada) throws ExceptionComercial, Exception {
        gestionFacadeRemote.actualizarSecuenciaLecturaHabilitada(numInscripcion, habilitada);
    }

    public TbPlanMantenimiento buscarTbPlanMantenimiento(Object id) throws Exception {
        return gestionFacadeRemote.buscarTbPlanMantenimiento(id);
    }

    public List<TableBeanBinding_DetalleClienteMedidor> buscarListaDetalleClienteMedidor(TbSuministro tbCliente) throws Exception {
        return gestionFacadeRemote.buscarListaDetalleClienteMedidor(tbCliente);
    }
    
    public List<TableBeanBinding_DetalleMedidorCliente> buscarListaDetalleMedidorCliente(String idMedidor) throws Exception{
        return gestionFacadeRemote.buscarListaDetalleMedidorCliente(idMedidor);
    }
    //Detalle Cliente Medidor
    public String registrarTbDetalleClienteMedidor(TbDetalleClienteMedidorHistorico tbDetalleClienteMedidor) throws Exception {
        return gestionFacadeRemote.registrarTbDetalleClienteMedidor(tbDetalleClienteMedidor);
    }

    public void actualizarTbDetalleClienteMedidor(TbDetalleClienteMedidorHistorico tbDetalleClienteMedidor) throws Exception {
        gestionFacadeRemote.actualizarTbDetalleClienteMedidor(tbDetalleClienteMedidor);
    }

    public void eliminarTbDetalleClienteMedidor(TbDetalleClienteMedidorHistorico tbDetalleClienteMedidor) throws Exception {
        gestionFacadeRemote.eliminarTbDetalleClienteMedidor(tbDetalleClienteMedidor);
    }

    public int buscarNumTbDetalleClienteMedidor() throws Exception {
        return gestionFacadeRemote.buscarNumTbDetalleClienteMedidor();
    }

    public TbDetalleClienteMedidorHistorico buscarTbDetalleClienteMedidor(Object id) throws Exception {
        return gestionFacadeRemote.buscarTbDetalleClienteMedidor(id);
    }

    public TbObjetoTipo buscarObjetoTablaTipo(Object id) throws Exception {
        return gestionFacadeRemote.buscarObjetoTablaTipo(id);
    }

    public TbMovimientoMedidor buscarUltimoMovimientoMedidor(TbMedidor tbMedidor) throws Exception {
        return gestionFacadeRemote.buscarUltimoMovimientoMedidor(tbMedidor);
    }

    //Para generar Reportes
    public JasperPrint generarReporte(String reporte, Map parametros) throws Exception, JRException, IOException {
        JasperPrint jp = null;
        jp = gestionFacadeRemote.generarReporte(reporte, parametros);
        return jp;
    }

    public JasperPrint generarReporteSinConexion(String reporte, Map parametros, List lista) throws JRException, IOException {
        JasperPrint jp = null;
        jp = gestionFacadeRemote.generarReporteSinConexion(reporte, parametros, lista);
        return jp;
    }

    public List<TableBeanBinding_PlanMantenimientoMedidor> buscarListaPlanMantenimientoMedidor(TbMedidor tbMedidor) throws Exception {
        return gestionFacadeRemote.buscarListaPlanMantenimientoMedidor(tbMedidor);
    }
    
    public List<TableBeanBinding_PlanMantenimientoMedidor> buscarPlanMantenimientoSinEjecutarPorMedidor(TbMedidor tbMedidor) throws Exception {
        return gestionFacadeRemote.buscarListaPlanMantenimientoMedidor(tbMedidor);
    }

    public List<TableBeanBinding_PlanMantenimiento> buscarListaDetallePlanMantenimiento(TbPlanMantenimiento tbPlanMantenimiento) throws Exception {
        return gestionFacadeRemote.buscarListaDetallePlanMantenimiento(tbPlanMantenimiento);
    }

    public List<TableBeanBinding_PlanMantenimiento> buscarListaDetallePlanMantenimiento(TbPlanMantenimiento tbPlanMantenimiento, int pagActual, int pagTamanno) throws Exception {
        return gestionFacadeRemote.buscarListaDetallePlanMantenimiento(tbPlanMantenimiento, pagActual, pagTamanno);
    }

    public List<TableBeanBinding_CabPlanMantenimiento> buscarListaPlanMantenimeintoP() throws Exception {
        return gestionFacadeRemote.buscarListaPlanMantenimeintoP();
    }

    public List<TableBeanBinding_CabPlanMantenimiento> buscarListaPlanMantenimeintoC() throws Exception {
        return gestionFacadeRemote.buscarListaPlanMantenimeintoC();
    }

    public List<TableBeanBinding_CabPlanMantenimiento> buscarListaPlanMantenimiento(String id_tipo_plan,
            int anio, int mes) throws Exception {
        return gestionFacadeRemote.buscarListaPlanMantenimiento(id_tipo_plan, anio, mes);
    }
    
    public TableBeanBinding_CabPlanMantenimiento buscarPlanMantenimientoSinEjecutarPorMedidor(String idMedidor) throws Exception {
        return gestionFacadeRemote.buscarPlanMantenimientoSinEjecutarPorMedidor(idMedidor);
    }

    public String eliminarPlanMantenimiento(TbPlanMantenimiento tbPlanMantenimiento) throws Exception {
        return gestionFacadeRemote.eliminarPlanMantenimiento(tbPlanMantenimiento);
    }

    public String actualizarUltimoMovimiento(TbMovimientoMedidor tbMovimientoMedidor) throws Exception {
        return gestionFacadeRemote.actualizarUltimoMovimiento(tbMovimientoMedidor);
    }

    public List<TbDistrito> buscarDistritos(int regcod) throws Exception {
        return gestionFacadeRemote.buscarDistritos(regcod);
    }

    public List<TbDistrito> buscarDistritosAll() throws Exception {
        return gestionFacadeRemote.buscarDistritosAll();
    }
    
    public List<TbDistrito> buscarDistritosAllSC() {
        return gestionFacadeRemote.buscarDistritosAllSC();
    }

    public List<TbProvincia> buscarProvincias() throws Exception {
        return gestionFacadeRemote.buscarProvincias();
    }
    
    public List<TbUnidadVerificacionMetrologica> buscarTiposUVM() throws Exception {
        return gestionFacadeRemote.buscarTiposUVM();
    }

    public TbProvincia buscarProvincia(int regcod) throws Exception {
        return gestionFacadeRemote.buscarProvincia(regcod);
    }

    public List<TbZona> buscarZonas(int provcod, int distcod) throws Exception {
        return gestionFacadeRemote.buscarZonas(provcod, distcod);
    }

    public List<TbVia> buscarVias(int provcod, int distcod) throws Exception {
        return gestionFacadeRemote.buscarVias(provcod, distcod);
    }

    public List<TbCategoria> buscarCategoria() throws Exception {
        return gestionFacadeRemote.buscarCategorias();
    }

    public List<LugaresContrastacionBean> buscarLugaresContrastacion() throws Exception {
        return gestionFacadeRemote.buscarLugaresContrastacion();
    }

    public List<TbSectorComercial> buscarSectores(int regcod, int zoncod) throws Exception {
        return gestionFacadeRemote.buscarSectores(regcod, zoncod);
    }

    public List<TbGrupo> buscarGrupos(int regcod) throws Exception {
        return gestionFacadeRemote.buscarGrupos(regcod);
    }
    
    public List<TbZonal> buscarZonalesAll() throws Exception {
        return gestionFacadeRemote.buscarZonalesAll();
    }
    
    public List<TbZonal> buscarZonalesAllSessionConsulta() throws Exception {
        return gestionFacadeRemote.buscarZonalesAllSessionConsulta();
    }
    
    public String generarPlanMantenimientoActual(Integer[] listProvincias, Integer[] listDistritos, Integer cod_sector, Integer cod_cate, Integer cod_urba, Integer cod_calle, Integer meses, Integer anio, String id_marca, Integer id_diametro, Integer volumen, Integer id_grupo, Integer cantidad) throws RuntimeException {
        return gestionFacadeRemote.generarPlanMantenimientoActual(listProvincias, listDistritos, cod_sector, cod_cate, cod_urba, cod_calle, meses, anio, id_marca, id_diametro, volumen, id_grupo, cantidad);
    }

    public int obtenerNumMedidorPlanMantenimientoActual(Integer[] listProvincias, Integer[] listDistritos, Integer cod_sector, Integer cod_cate, Integer cod_urba, Integer cod_calle, Integer meses, Integer anio, String id_marca, Integer id_diametro, Integer volumen, Integer id_grupo, Integer cantidad) throws RuntimeException {
        return gestionFacadeRemote.obtenerNumMedidorPlanMantenimientoActual(listProvincias, listDistritos, cod_sector, cod_cate, cod_urba, cod_calle, meses, anio, id_marca, id_diametro, volumen, id_grupo, cantidad);
    }

    public String generarPlanMantenimientoCorrectivoActual(Integer[] listProvincias, Integer[] listDistritos,Integer cod_cate,Integer num_anios, Boolean reclamo,Integer cantidad) throws Exception {
        return gestionFacadeRemote.generarPlanMantenimientoCorrectivoActual(listProvincias, listDistritos, cod_cate, num_anios, reclamo,cantidad);
    }

    public int obtenerNumMedidorPlanMantenimientoCorrectivoActual(Integer[] listProvincias, Integer[] listDistritos,Integer cod_cate,Integer num_anios, Boolean reclamo) throws Exception {
        return gestionFacadeRemote.obtenerNumMedidorPlanMantenimientoCorrectivoActual(listProvincias, listDistritos, cod_cate, num_anios, reclamo);
    }
    //Lugar de Contrastación

    public void registrarLugarContrastacion(TbLugarContrastacion tbLugarContrastacion) throws Exception {
        gestionFacadeRemote.registrarLugarContrastacion(tbLugarContrastacion);
    }

    public void actualizarLugarContrastacion(TbLugarContrastacion tbLugarContrastacion) throws Exception {
        gestionFacadeRemote.actualizarLugarContrastacion(tbLugarContrastacion);
    }

    public void eliminarLugarContrastacion(TbLugarContrastacion tbLugarContrastacion) throws Exception {
        gestionFacadeRemote.eliminarLugarContrastacion(tbLugarContrastacion);
    }

    public TbLugarContrastacion buscarLugarContrastacion(Object id) throws Exception {
        return gestionFacadeRemote.buscarLugarContrastacion(id);
    }

    public List<TableBeanBinding_MantenimientoMedidor> buscarListaMantenimientoMedidor(TbMedidor tbMedidor, TbMovimientoMedidor tbMovimientoMedidor) throws Exception {
        return gestionFacadeRemote.buscarListaMantenimientoMedidor(tbMedidor, tbMovimientoMedidor);
    }
    //Mantenimiento

    public void registrarMantenimiento(TbMantenimiento tbMantenimiento) throws Exception {
        gestionFacadeRemote.registrarMantenimiento(tbMantenimiento);
    }

    public void actualizarMantenimiento(TbMantenimiento tbMantenimiento) throws Exception {
        gestionFacadeRemote.actualizarMantenimiento(tbMantenimiento);
    }

    public void eliminarMantenimiento(TbMantenimiento tbMantenimiento) throws Exception {
        gestionFacadeRemote.eliminarMantenimiento(tbMantenimiento);
    }

    public TbMantenimiento buscarMantenimiento(Object id) throws Exception {
        return gestionFacadeRemote.buscarMantenimiento(id);
    }
    //Detalle Mantenimiento

    public void registrarDetalleMantenimiento(TbDetalleMantenimiento tbDetalleMantenimiento) throws Exception {
        gestionFacadeRemote.registrarDetalleMantenimiento(tbDetalleMantenimiento);
    }

    public void actualizarDetalleMantenimiento(TbDetalleMantenimiento tbDetalleMantenimiento) throws Exception {
        gestionFacadeRemote.actualizarDetalleMantenimiento(tbDetalleMantenimiento);
    }

    public void eliminarDetalleMantenimiento(TbDetalleMantenimiento tbDetalleMantenimiento) throws Exception {
        gestionFacadeRemote.eliminarDetalleMantenimiento(tbDetalleMantenimiento);
    }

    public TbDetalleMantenimiento buscarDetalleMantenimiento(Object id) throws Exception {
        return gestionFacadeRemote.buscarDetalleMantenimiento(id);
    }

    public void declararMedidorInoperativo(TbMedidor tbMedidor, TbMedidoresInoperativos tbMedidoresInoperativos) throws Exception{
        gestionFacadeRemote.declararMedidorInoperativo(tbMedidor, tbMedidoresInoperativos);
    }

    public void eliminarMedidorInoperativo(String idMedidor) throws Exception {
        gestionFacadeRemote.eliminarMedidorInoperativo(idMedidor);
    }
    
    public void declararMedidorOperativo(String idMedidor) throws Exception {
        gestionFacadeRemote.declararMedidorOperativo(idMedidor);
    }

    public List<TbDistrito> buscarDistritos_sp(int regcod) throws Exception {
        return gestionFacadeRemote.buscarDistritos_sp(regcod);
    }

    public List<TableBeanBinding_CabPlanMantenimiento> buscarListaPlanMantenimientoRegionZona(String id_tipo_plan,
            int anio, int mes, int id_region, int id_zona) throws Exception {

        return gestionFacadeRemote.buscarListaPlanMantenimientoRegionZona(id_tipo_plan, anio, mes, id_region, id_zona);
    }

    public List<TableBeanBinding_Precinto> buscarListaPrecintoMedidor(TbMedidor tbMedidor) throws Exception {
        return gestionFacadeRemote.buscarListaPrecintoMedidor(tbMedidor);
    }

    public void registrarPrecinto(TbPrecinto precinto) throws Exception {
        gestionFacadeRemote.registrarPrecinto(precinto);
    }

    public void actualizarPrecinto(TbPrecinto precinto) throws Exception {
        gestionFacadeRemote.actualizarPrecinto(precinto);
    }

    public void eliminarPrecinto(TbPrecinto precinto) throws Exception {
        gestionFacadeRemote.eliminarPrecinto(precinto);
    }

    public TbPrecinto buscarPrecintoMedidor(Object id) throws Exception {
        return gestionFacadeRemote.buscarPrecintoMedidor(id);
    }

    public List<TableBeanBinding_DetalleMedidorZonaSICI> buscarListaDatosArchivoSICIHistoricoClienteMedidor(int region,
            int zona, String fecha) throws Exception {
        return gestionFacadeRemote.buscarListaDatosArchivoSICIHistoricoClienteMedidor(region, zona, fecha);
    }

    public List<TableBeanBinding_DetalleMedidorZonaSICI> buscarListaDatosArchivoSICIHistoricoClienteMedidor(int region,
            int zona, String fechaIni, String fechaFin) throws Exception {
        return gestionFacadeRemote.buscarListaDatosArchivoSICIHistoricoClienteMedidor(region, zona, fechaIni, fechaFin);
    }

    public List<TableBeanBinding_DetalleMedidorZonaSICI> buscarListaDatosArchivoSICIHistoricoClienteMedidorPorFechaInstalacion(int region,
            int zona, String fechaIni, String fechaFin) throws Exception {
        return gestionFacadeRemote.buscarListaDatosArchivoSICIHistoricoClienteMedidorPorFechaInstalacion(region, zona, fechaIni, fechaFin);
    }

    public List<TableBeanBinding_BuscarMedidor> buscarListaBuscarMedidor(String cade) throws Exception {
        return gestionFacadeRemote.buscarListaBuscarMedidor(cade);
    }

    /****************************Analisis de Consumo***************************/
//    public TbParametro getParametro( String idParametro )throws Exception{
//        return gestionFacadeRemote.getParametro(idParametro);
//    }
    public GestionFacadeMedidoresRemote getGestionFacadeRemote() {
        return gestionFacadeRemote;
    }

    public void setGestionFacadeRemote(GestionFacadeMedidoresRemote gestionFacadeRemote) {
        this.gestionFacadeRemote = gestionFacadeRemote;
    }

    public GestionAnalisisConsumoFacadeRemote getGestionAnalisisConsumoFacadeRemote() {
        return gestionAnalisisConsumoFacadeRemote;
    }

    public void setGestionAnalisisConsumoFacadeRemote(GestionAnalisisConsumoFacadeRemote gestionAnalisisConsumoFacadeRemote) {
        this.gestionAnalisisConsumoFacadeRemote = gestionAnalisisConsumoFacadeRemote;
    }

    public TbObjetoTipo buscarObjeto(String idTabla, String idObjeto) throws Exception {
        return this.gestionFacadeRemote.buscarObjeto(idTabla, idObjeto);
    }

    //Metodos de GestionAnalisisConsumoFacadeRemote
    public void procesarDatosConsumoAnio(String anio) {
        gestionAnalisisConsumoFacadeRemote.procesarDatosConsumoAnio(anio);
    }

    public void procesarDatosCaidaConsumoPeriodo(int region, int zona, int categoria, String periodo_ini, String periodo_fin) throws Exception {
        gestionAnalisisConsumoFacadeRemote.procesarDatosCaidaConsumoPeriodo(region, zona, categoria, periodo_ini, periodo_fin);
    }

    public List<TbCategoria> buscarCategorias() throws Exception {
        return gestionFacadeRemote.buscarCategorias();
    }

    public List getDatos(int pag_actual, int pag_tamanio, String fecIni, String fecFin, int region, int zona, int categoria) {
        return gestionAnalisisConsumoFacadeRemote.getDatos(pag_actual, pag_tamanio, fecIni, fecFin, region, zona, categoria);
    }

    public int getNumeroRegistros(String fecIni, String fecFin, int region, int zona, int categoria) {
        return gestionAnalisisConsumoFacadeRemote.getNumeroRegistros(fecIni, fecFin, region, zona, categoria);
    }

    public List<RegistroConsumoBean> getHisConsPor(String per_ini, String per_fin, String nro_inscrip, int region, int zona) {
        return gestionAnalisisConsumoFacadeRemote.getHisConsPor(per_ini, per_fin, nro_inscrip, region, zona);
    }

    /**********************ConsumoDiario*****************************/
//    public void insertarHistConsumoDiario(TbHistoricoConsumoDiario tbHistoricoConsumoDiario,TbDurPeriodo tbPeriodo) throws Exception {
//        consumoDiarioLocal.insertarHistConsumoDiario(tbHistoricoConsumoDiario,tbPeriodo);
//    }
//
//    public void actualizarTbHistoricoConsumoDiario(TbHistoricoConsumoDiario tbHistoricoConsumoDiario) {
//        consumoDiarioLocal.actualizarTbHistoricoConsumoDiario(tbHistoricoConsumoDiario);
//    }
    public TbPeriodo buscarPeriodo(String periodo) throws Exception {
        return gestionAnalisisConsumoFacadeRemote.buscarPeriodo(periodo);
    }

//    public Double obtenerConsumoMensual(TbHistoricoConsumoDiario tbHistoricoConsumoDiario, TbDurPeriodo tbperiodo)   {
//        return consumoDiarioLocal.obtenerConsumoMensual(tbHistoricoConsumoDiario,tbperiodo);
//    }
    public List<TableBeanBinding_HistoricoConsumoDiario> getListaHistoricoLecturasDiarias(String numInscrip, String periodo) {
        return gestionAnalisisConsumoFacadeRemote.getListaHistoricoLecturasDiarias(numInscrip, periodo);
    }

    public List getDatosCD(int pag_actual, int pag_tamanio, String periodo, int region, int zona, int categoria) {
        return gestionAnalisisConsumoFacadeRemote.getDatosCD(pag_actual, pag_tamanio, periodo, region, zona, categoria);
    }

//    public TbHistoricoConsumoDiario buscaTbHistoricoConsumoDiario( Object id ) {
//        return consultarLocal.buscaTbHistoricoConsumoDiario(id);
//    }
    public String getIdMedidorCliente(String num_inscrip) {
        return gestionAnalisisConsumoFacadeRemote.getIdMedidorCliente(num_inscrip);
    }

    public List<TableBeanBinding_PeriodosProcesados> getTableBeanBinding_PeriodosProcesados(String periodo) {
        return gestionAnalisisConsumoFacadeRemote.getTableBeanBinding_PeriodosProcesados(periodo);
    }

    public void procesarDatosCaidaConsumoPeriodo(int region, int zona, int categoria,
            String periodo) throws Exception {
        gestionAnalisisConsumoFacadeRemote.procesarDatosCaidaConsumoPeriodo(region, zona, categoria, periodo);
    }

    public int verificarDatosCaidaConsumoPeriodo(int region, int zona, int categoria,
            String periodo) throws Exception {
        return gestionAnalisisConsumoFacadeRemote.verificarDatosCaidaConsumoPeriodo(region, zona, categoria, periodo);
    }

    public List<TbObjetoTipo> getTipoAnalisis() throws Exception {
        return gestionAnalisisConsumoFacadeRemote.getTipoAnalisis();
    }

    public List<TableBeanBinding_EstadisticosConsumos> getEstadisticosDetalle(int pag_actual, int pag_tamanio, int provincia, int distrito,
            int sector, int zona, int via, int subgrupo, int categoria, double volumen, String fec_instalacion,
            String periodo, String prob_sub) {
        return gestionAnalisisConsumoFacadeRemote.getEstadisticosDetalle(pag_actual, pag_tamanio, provincia, distrito, sector, zona, via, subgrupo, categoria, volumen, fec_instalacion, periodo, prob_sub);
    }

    public List<TableBeanBinding_EstadisticosConsumos> getEstadisticosDetalle(int pag_actual, int pag_tamanio, String parametro_orden, String orden, int provincia, int distrito,
            int sector, int zona, int via, int subgrupo, int categoria, double volumen, String fec_instalacion,
            String periodo, String prob_sub) {
        return gestionAnalisisConsumoFacadeRemote.getEstadisticosDetalle(pag_actual, pag_tamanio, parametro_orden, orden, provincia, distrito, sector, zona, via, subgrupo, categoria, volumen, fec_instalacion, periodo, prob_sub);
    }

    public int getEstadisticosCantidad(int region, int zona,
            int sector, int urba, int calle, int subgrupo, int categoria, double volumen, String fec_instalacion,
            String periodo, String prob_sub) throws Exception {
        return gestionAnalisisConsumoFacadeRemote.getEstadisticosCantidad(region, zona, sector, urba, calle, subgrupo, categoria, volumen, fec_instalacion, periodo, prob_sub);
    }

    public List<TableBeanBinding_EstadisticosConsumos> getEstadisticosDetalleUsuario(
            java.lang.String periodo, java.lang.String nroinscrip, int provincia) {
        return gestionAnalisisConsumoFacadeRemote.getEstadisticosDetalleUsuario(periodo, nroinscrip, provincia);
    }

    public File getEstadisticosDetalleExportar(int region, int zona,
            int sector, int urba, int calle, int subgrupo, int categoria, double volumen,
            String fec_instalacion, String periodo, String prob_sub, String ruta) throws Exception {
        return gestionAnalisisConsumoFacadeRemote.getEstadisticosDetalleExportar(region, zona, sector, urba, calle, subgrupo, categoria, volumen, fec_instalacion, periodo, prob_sub, ruta);
    }

    public List getEstadisticosDetalleExportarList(int region, int zona,
            int sector, int urba, int calle, int subgrupo, int categoria, double volumen,
            String fec_instalacion, String periodo, String prob_sub, String ruta) throws Exception {
        return gestionAnalisisConsumoFacadeRemote.getEstadisticosDetalleExportarList(region, zona, sector, urba, calle, subgrupo, categoria, volumen, fec_instalacion, periodo, prob_sub, ruta);
    }

    public String copiaArchivoTotfac(File origen, File destino) throws Exception {
        return gestionAnalisisConsumoFacadeRemote.copiaArchivoTotfac(origen, destino);
    }

    public String ejecutarIntegracionTotfac(String desctinoLocalCopia, String nomjob) throws SQLException {
        return gestionAnalisisConsumoFacadeRemote.ejecutarIntegracionTotfac(desctinoLocalCopia, nomjob);
    }

    public int getTotfacCantidad() throws SQLException, Exception {
        return gestionAnalisisConsumoFacadeRemote.getTotfacCantidad();
    }

    public List<TotfacBean> getTotfacDetalle(int pag_actual, int pag_tamanio) {
        return gestionAnalisisConsumoFacadeRemote.getTotfacDetalle(pag_actual, pag_tamanio);
    }

    public String procesarTotfac(String log_user) throws Exception {
        return gestionAnalisisConsumoFacadeRemote.procesarTotfac(log_user);
    }

    public void eliminarObjetoTablaTipo(String idObjto, String idTabla) throws Exception {
        TbObjetoTipo pk = new TbObjetoTipo(idObjto, idTabla);
        gestionFacadeRemote.eliminarObjetoTablaTipo(pk.getTbObjetoTipoPK());
    }

    public TbObjetoTipo getNuevoObjetoTipo(String idTabla) {
        TbObjetoTipoPK pk = new TbObjetoTipoPK();
        pk.setIdTablaTipo(idTabla);
        TbObjetoTipo obj = new TbObjetoTipo(pk);
        return obj;
    }

    public int getCantidadEstadisticosDetalleUsuario(java.lang.String periodo, java.lang.String nroinscrip, int provincia) {
        return gestionAnalisisConsumoFacadeRemote.getCantidadEstadisticosDetalleUsuario(periodo, nroinscrip, provincia);
    }

    public int getCantidadEstadisticosDetalle(int provincia, int distrito, int sector, int urba, int calle, int subgrupo, int categoria, double volumen, String fec_instalacion,
            String periodo, String prob_sub) {
        return gestionAnalisisConsumoFacadeRemote.getCantidadEstadisticosDetalle(provincia, distrito, sector, urba, calle, subgrupo, categoria, volumen, fec_instalacion, periodo, prob_sub);
    }

    public List<TbSectorComercial> buscarSectoresAll() throws Exception {
        List<TbSectorComercial> lista = gestionFacadeRemote.buscarSectoresAll();
        return lista;
    }

    public List<TbGrupo> buscarGruposAll() throws Exception {
        List<TbGrupo> lista = gestionFacadeRemote.buscarGruposAll();
        return lista;
    }

    public List<TbZona> buscarZonasAll() throws Exception {
        List<TbZona> lista = gestionFacadeRemote.buscarZonasAll();
        return lista;
    }

    public List<TbLocalidad> buscarLocalidadesAll() throws Exception {
        List<TbLocalidad> lista = gestionFacadeRemote.buscarLocalidadesAll();
        return lista;
    }
    public TbLocalidad buscarLocalidad(Long corrLocalidad) throws Exception{
        return gestionFacadeRemote.buscarLocalidad(corrLocalidad);
    }

    public List<TbVia> buscarViasAll() throws Exception {
        List<TbVia> lista = gestionFacadeRemote.buscarViasAll();
        return lista;
    }

    public List<TbVia> buscarOperadorAll() throws Exception {
        List<TbVia> lista = gestionFacadeRemote.buscarViasAll();
        return lista;
    }

    public String getPruebaContrast_STO(Integer numPrue) throws Exception {
        JSONObject obj = new JSONObject();
        TbPruebaContrastacion tbPruebaContrastacion = gestionFacadeRemote.buscarTbPruebaContrastacion(numPrue);
        obj = SeudoTO.pruebaContrSTO(tbPruebaContrastacion);

        return obj.toString();
    }

    public String getPrecinto_STO(String idPreci) throws Exception {
        JSONObject obj = new JSONObject();

        TbPrecinto tbPrecinto = gestionFacadeRemote.buscarPrecintoMedidor(idPreci);
        try {
            obj.element("nro_precinto", tbPrecinto.getIdPrecinto());
            obj.element("fech_insta", tbPrecinto.getFecInstalacion() == null ? " " : new Fecha(tbPrecinto.getFecInstalacion()).getFecha());
            obj.element("motivo", tbPrecinto.getMotivoCambio());

        } catch (Exception e) {
            verlog.warn(e.toString(), e);
        }

        return obj.toString();
    }

    public String getListaMarca_STO() {
        JSONArray list = null;
        try {
            list = SeudoTO.getListaMarcas(gestionFacadeRemote.buscarListaTbMarca());
        } catch (Exception e) {
            verlog.warn(e.toString(), e);
        }
        return list.toString();
    }

    public List<TbMarca> getListaMarca_JSTO() {
        List<TbMarca> list = null;
        try {
            list = gestionFacadeRemote.buscarListaTbMarca();
            for (TbMarca temp : list) {
                temp.setDescripcion(HelperCadenas.convierteComillasQuotHtml(temp.getDescripcion()));
            }
        } catch (Exception e) {
            verlog.warn(e.toString(), e);
        }
        return list;
    }

    public String getListaMarca_STO(TbMarca tbMarca) {
        JSONArray list = null;
        try {
            list = SeudoTO.getListaModelos(gestionFacadeRemote.buscarListaTbModeloMarca(tbMarca));
        } catch (Exception e) {
            verlog.warn(e.toString(), e);
        }
        return list.toString();
    }

    public List<TableBeanBinding_MantenimientoMedidor> getListaMantenimientoMedidor23(String idMedidor, TbMovimientoMedidor tbMovimientoMedidor) throws Exception {

        return this.gestionFacadeRemote.buscarListaMantenimientoMedidor23(idMedidor, tbMovimientoMedidor);
    }

    public String getMantenimiento_STO(String numMante) throws Exception {
        JSONObject obj = new JSONObject();

        TbMantenimiento tbMantenimiento = gestionFacadeRemote.buscarMantenimiento(Integer.parseInt(numMante));;
        try {
            obj.element("nro_mantenimiento", tbMantenimiento.getIdMantenimiento());
            obj.element("nro_movimiento", tbMantenimiento.getTbMovimientoMedidor().getNumMovimiento());
            obj.element("nro_medidor", tbMantenimiento.getIdMedidor().trim());
            obj.element("fech_mante", tbMantenimiento.getFecMantenimiento() == null ? " " : new Fecha(tbMantenimiento.getFecMantenimiento()).getFecha());
            obj.element("motivo", tbMantenimiento.getIdMotivo().trim());
            obj.element("observa", tbMantenimiento.getObservacion().trim());
            obj.element("ope_mant", tbMantenimiento.getIdOperacionT());
        } catch (Exception e) {
        }

        return obj.toString();
    }

    public Long buscarSuministroAsignado(String id_medidor) throws Exception {
        return gestionFacadeRemote.buscarSuministroAsignado(id_medidor);
    }

    public void registrarTbModeloMarca(TbModeloMarca tbModeloMarca) throws Exception {
        gestionFacadeRemote.registrarTbModeloMarca(tbModeloMarca);
    }

    public void actualizarTbModeloMarca(TbModeloMarca tbModeloMarca) throws Exception {
        gestionFacadeRemote.actualizarTbModeloMarca(tbModeloMarca);
    }

    public void eliminarTbModeloMarca(TbModeloMarca tbModeloMarca) throws Exception {
        gestionFacadeRemote.eliminarTbModeloMarca(tbModeloMarca);
    }

    public TbModeloMarca buscarTbModeloMarca(String idMarca, String idModelo) throws Exception {
        return gestionFacadeRemote.buscarTbModeloMarca(idMarca, idModelo);
    }

    public List<TbSectorAgua> buscarTodosSectorAgua_ProvDis(int id_provincia, int id_distrito) throws Exception{
        List<TbSectorAgua> lista = new ArrayList<TbSectorAgua>();
        lista = gestionFacadeRemote.buscarTodosSectorAgua_ProvDis(id_provincia, id_distrito);
        return lista;
    }
    
    public List<TO_Cliente_Nombre_Direccion> buscarClienteByNombreDireccion(int tipoBusqueda, String nombreCliente, String direccion) throws Exception{
        List<TO_Cliente_Nombre_Direccion> lista = new ArrayList<TO_Cliente_Nombre_Direccion>();
        lista = gestionFacadeRemote.buscarClienteByNombreDireccion(tipoBusqueda, nombreCliente, direccion);
        return lista;
    }

    public List<TbSectorDesague> buscarTodosSectorDesague_ProvDis(int id_provincia, int id_distrito) throws Exception{
        List<TbSectorDesague> lista;
        lista = gestionFacadeRemote.buscarTodosSectorDesague_ProvDis(id_provincia, id_distrito);
        return lista;

    }

    public comercial.entity.TbParametros buscarParametro(java.lang.String idParametro) throws Exception {
        return gestionFacadeRemote.buscarParametro(idParametro);
    }

    public List<TbMedidoresInoperativos> buscarMedidoresInoperativos(String idMedidor) throws Exception {
        return gestionFacadeRemote.buscarMedidoresInoperativos(idMedidor);
    }

    public int is_Medidor_en_PlanPreventivo_SinEjecutar(String cod_medidor) throws Exception {
        return gestionFacadeRemote.is_Medidor_en_PlanPreventivo_SinEjecutar(cod_medidor);
    }

    public List<TO_ObjetoTipo> buscarListaTipoHistTipoMovFiltrada(Long numInscripcion, String idMedidor) throws Exception {
        return gestionFacadeRemote.buscarListaTipoHistTipoMovFiltrada(numInscripcion, idMedidor);
    }

    public void registrarActualizarTbObjetoTipo(TbObjetoTipo tbObjetoTipo, boolean esNuevo) throws ExceptionComercial, Exception {
        gestionFacadeRemote.registrarActualizarTbObjetoTipo(tbObjetoTipo, esNuevo);
    }

    public TbMedidoresInoperativos buscarMedidorInoperativo(String idMedidor) {
        return gestionFacadeRemote.buscarMedidorInoperativo(idMedidor);
    }
    
    public TbMedidorEnvioLaboratorio obtenerTbMedidorEnvioLaboratorioByCodMedidor(String id_medidor) throws Exception{
        return gestionFacadeRemote.obtenerTbMedidorEnvioLaboratorioByCodMedidor(id_medidor);
    }
    
    public boolean medidorTieneEnvioLaboratorioPendiente(String id_medidor) throws Exception{
        return gestionFacadeRemote.medidorTieneEnvioLaboratorioPendiente(id_medidor);
    }
    
    public TbMedidorEnvioLaboratorio enviarMedidorToLaboratorio(DatosEnvioMedidorLaboratorio datosEnvioMedidorLaboratorio) throws Exception{
        return gestionFacadeRemote.enviarMedidorToLaboratorio(datosEnvioMedidorLaboratorio);
    }
    
    public List<me_TableBeanBinding_PruebasContrastacionXReclamo> buscarPruebasDeContrastacionPorReclamo(Map parametros) throws Exception {
        return gestionFacadeRemote.buscarPruebasDeContrastacionPorReclamo(parametros);
    }
    
    public String obtenerMedidorAsignadoSuministro(Long numInscripcion)throws Exception{
        return gestionFacadeRemote.obtenerMedidorAsignadoSuministro(numInscripcion);
    }
    
    public List<BeanGestionMedidores> obtenerResumenGestionMedidores(Integer idProvincia, Integer idDistrito, Integer idSector) throws Exception {
        return gestionFacadeRemote.obtenerResumenGestionMedidores(idProvincia, idDistrito, idSector);
    }
    
    public List<BeanGestionMedidoresDetalle> obtenerDetalleGestionMedidores(Integer idFiltro, Integer idProvincia, Integer idDistrito, Integer idSector, Integer idCategoria) throws Exception {
        return gestionFacadeRemote.obtenerDetalleGestionMedidores(idFiltro, idProvincia, idDistrito, idSector, idCategoria);
    }
    
    public List<TbSectorAgua> buscarSectorAguaBySectorCalidad(int idSectorCalidadAgua) throws Exception {
        return gestionFacadeRemote.buscarSectorAguaBySectorCalidad(idSectorCalidadAgua);
    }
    public TbPeriodo buscarPeriodoActual() throws Exception {
        return gestionAnalisisConsumoFacadeRemote.buscarPeriodoActual();
    }
   
    public TO_VerificacionMedidor buscarVerificacionInicial(String idMedidor) throws Exception {
        return gestionFacadeRemote.buscarVerificacionInicial(idMedidor);
    }
    
    public void guardarVerificacionInicial(TO_VerificacionMedidor toVerificacionMedidor) throws Exception {
        gestionFacadeRemote.guardarVerificacionInicial(toVerificacionMedidor);
    }
    
    public List<TO_VerificacionMedidor> buscarListaVerificacionPosterior(String idMedidor) throws Exception {
        return gestionFacadeRemote.buscarListaVerificacionPosterior(idMedidor);
    }
    
    public Long obtenerSuministroAsignadoMedidor(String idMedidor)throws Exception{
        return gestionFacadeRemote.obtenerSuministroAsignadoMedidor(idMedidor);
    }
}
