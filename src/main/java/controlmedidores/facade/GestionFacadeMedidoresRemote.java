/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package controlmedidores.facade;

import catastro.recurso.ObjetoListaAfectados;
import comercial.entity.TbDistrito;
import comercial.entity.TbDistritoPK;
import comercial.entity.TbLocalidad;
import comercial.entity.TbMantenimiento;
import comercial.entity.TbMedidor;
import comercial.entity.TbMedidorEnvioLaboratorio;
import comercial.entity.TbMedidoresInoperativos;
import comercial.entity.TbModeloMarca;
import comercial.entity.TbObjetoTipo;
import comercial.entity.TbProvincia;
import comercial.entity.TbPruebaContrastacion;
import comercial.entity.TbSectorAgua;
import comercial.entity.TbSectorDesague;
import comercial.entity.TbUnidadVerificacionMetrologica;
import exceptions.ExceptionComercial;
import java.io.IOException;
import java.util.List;
import java.util.Map;
import pojo.BeanGestionMedidores;
import pojo.BeanGestionMedidoresDetalle;
import pojo.DatosEnvioMedidorLaboratorio;
import pojo.TableBeanBinding_DetalleMedidorCliente;
import pojo.TableBeanBinding_DetalleMedidorZonaSICI;
import pojo.me_TableBeanBinding_PruebasContrastacionXReclamo;
import to.TO_Cliente_Nombre_Direccion;
import to.TO_ObjetoTipo;
import to.TO_VerificacionMedidor;

public interface GestionFacadeMedidoresRemote {

    public java.util.List<comercial.entity.TbModeloMarca> buscarModeloMarcaAll() throws Exception;

    public java.util.List<comercial.entity.TbTablaTipo> buscarListaTablaTipo() throws Exception;

    public java.util.List<pojo.TableBeanBinding_TablaTipo> buscarListaObjetosTablasTipo(java.lang.String id_tabla) throws Exception;

    public void eliminarObjetoTablaTipo(comercial.entity.TbObjetoTipoPK tbObjetoTipoPK) throws Exception;

    public void registrarTablaTipo(comercial.entity.TbTablaTipo tbTablaTipo) throws Exception;

    public void actualizarTablaTipo(comercial.entity.TbTablaTipo tbTablaTipo) throws Exception;

    public void eliminarTablaTipo(comercial.entity.TbTablaTipo tbTablaTipo) throws Exception;

    public java.util.List<comercial.entity.TbMarca> buscarListaTbMarca() throws Exception;

    public void registrarTbMarca(comercial.entity.TbMarca tbMarca) throws Exception;

    public void actualizarTbMarca(comercial.entity.TbMarca tbMarca) throws Exception;

    public void eliminarTbMarca(comercial.entity.TbMarca tbMarca) throws Exception;

    public java.util.List<comercial.entity.TbObjetoTipo> buscarObjetoTipo(java.lang.String idTabla) throws Exception;
    
    public java.util.List<comercial.entity.TbObjetoTipo> buscarObjetoTipoSC(java.lang.String idTabla) throws Exception;

    public java.util.List<comercial.entity.TbModeloMarca> buscarListaTbModeloMarca(comercial.entity.TbMarca tbMarca) throws Exception;

    public void registrarMedidor(comercial.entity.TbMedidor tbMedidor) throws Exception;

    public void actualizarMedidor(comercial.entity.TbMedidor tbMedidor) throws Exception;

    public void eliminarMedidor(comercial.entity.TbMedidor tbMedidor) throws Exception;

    public int buscarNumMedidor() throws Exception;

    public comercial.entity.TbMedidor buscarMedidor(java.lang.String idMedidor) throws Exception;
    
    public boolean esMedidorRobado(String codMedidor) throws Exception;

    public java.util.List<pojo.TableBeanBinding_MovimientoMedidor> buscarListaMovimientosMedidor(comercial.entity.TbMedidor tbMedidor) throws Exception;

    public void registrarMovimientoMedidor(comercial.entity.TbMovimientoMedidor tbMovimientoMedidor) throws Exception;

    public void actualizarMovimientoMedidor(comercial.entity.TbMovimientoMedidor tbMovimientoMedidor) throws Exception;

    public void eliminarMovimientoMedidor(comercial.entity.TbMovimientoMedidor tbMovimientoMedidor) throws Exception;

    public int buscarNumMovimientoMedidor() throws Exception;

    public comercial.entity.TbMovimientoMedidor buscarMovimientoMedidor(Integer id) throws Exception;

    public List<TbMantenimiento> buscarMantenimientosDesdeMovimientos(Integer numMovimiento) throws Exception;

    public List<TbPruebaContrastacion> buscarPruebasContrastacionDesdeMovimientos(Integer numMovimiento) throws Exception;

    public java.lang.String buscarIdTabla(java.lang.String descCampo) throws Exception;

    public comercial.entity.TbSuministro buscarClienteActualMedidor(comercial.entity.TbMedidor tbMedidor) throws Exception;

    public java.util.List<pojo.TableBeanBinding_PruebaCMedidor> buscarListaPruebasContMedidor(comercial.entity.TbMovimientoMedidor tbMovimientoMedidor) throws Exception;

    public void registrarTbPruebaContrastacion(comercial.entity.TbPruebaContrastacion tbPruebaContrastacion,boolean medidorParaDescartar) throws Exception;

    public void actualizarTbPruebaContrastacion(comercial.entity.TbPruebaContrastacion tbPruebaContrastacion) throws Exception;

    public void eliminarTbPruebaContrastacion(comercial.entity.TbPruebaContrastacion tbPruebaContrastacion) throws Exception;

    public int buscarNumTbPruebaContrastacion() throws Exception;

    public comercial.entity.TbPruebaContrastacion buscarTbPruebaContrastacion(int id) throws Exception;

    public java.util.List<pojo.TableBeanBinding_PruebaCMedidor> buscarListaPruebasContMedidor(comercial.entity.TbMedidor TbMedidor) throws Exception;

    public comercial.entity.TbSuministro buscarSuministro(String idCliente) throws ExceptionComercial, Exception;

    public void actualizarSecuenciaLecturaHabilitada(long numInscripcion, boolean habilitada) throws ExceptionComercial, Exception;

    public java.util.List<pojo.TableBeanBinding_DetalleClienteMedidor> buscarListaDetalleClienteMedidor(comercial.entity.TbSuministro tbCliente) throws Exception;

    public String registrarTbDetalleClienteMedidor(comercial.entity.TbDetalleClienteMedidorHistorico tbDetalleClienteMedidor) throws Exception;

    public void actualizarTbDetalleClienteMedidor(comercial.entity.TbDetalleClienteMedidorHistorico tbDetalleClienteMedidor) throws Exception;

    public void eliminarTbDetalleClienteMedidor(comercial.entity.TbDetalleClienteMedidorHistorico tbDetalleClienteMedidor) throws Exception;

    public int buscarNumTbDetalleClienteMedidor() throws Exception;

    public comercial.entity.TbDetalleClienteMedidorHistorico buscarTbDetalleClienteMedidor(java.lang.Object id) throws Exception;

    public comercial.entity.TbObjetoTipo buscarObjetoTablaTipo(java.lang.Object id) throws Exception;

    public comercial.entity.TbMovimientoMedidor buscarUltimoMovimientoMedidor(comercial.entity.TbMedidor tbMedidor) throws Exception;

    public net.sf.jasperreports.engine.JasperPrint generarReporte(java.lang.String reporte, java.util.Map parametros) throws net.sf.jasperreports.engine.JRException, IOException, Exception;

    public net.sf.jasperreports.engine.JasperPrint generarReporteSinConexion(java.lang.String reporte, java.util.Map parametros, java.util.List<ObjetoListaAfectados> lista) throws net.sf.jasperreports.engine.JRException, IOException;

    public java.util.List<pojo.TableBeanBinding_PlanMantenimiento> buscarListaDetallePlanMantenimiento(comercial.entity.TbPlanMantenimiento tbPlanMantenimiento) throws Exception;

    public java.util.List<pojo.TableBeanBinding_PlanMantenimiento> buscarListaDetallePlanMantenimiento(comercial.entity.TbPlanMantenimiento tbPlanMantenimiento, int pagActual, int pagTamanno) throws Exception;

    public java.util.List<pojo.TableBeanBinding_PlanMantenimientoMedidor> buscarListaPlanMantenimientoMedidor(comercial.entity.TbMedidor tbMedidor) throws Exception;

    public java.util.List<pojo.TableBeanBinding_CabPlanMantenimiento> buscarListaPlanMantenimeintoP() throws Exception;

    public java.util.List<pojo.TableBeanBinding_CabPlanMantenimiento> buscarListaPlanMantenimeintoC() throws Exception;

    public comercial.entity.TbPlanMantenimiento buscarTbPlanMantenimiento(java.lang.Object id) throws Exception;

    public java.lang.String eliminarPlanMantenimiento(comercial.entity.TbPlanMantenimiento tbPlanMantenimiento) throws Exception;

    public java.lang.String actualizarUltimoMovimiento(comercial.entity.TbMovimientoMedidor tbMovimientoMedidor) throws Exception;

    public java.util.List<comercial.entity.TbDistrito> buscarDistritos(int regcod) throws Exception;

    public java.util.List<comercial.entity.TbDistrito> buscarDistritosAll() throws Exception;
    
    public java.util.List<comercial.entity.TbDistrito> buscarDistritosAllSC();

    public java.util.List<comercial.entity.TbProvincia> buscarProvincias() throws Exception;

    public java.util.List<comercial.entity.TbZona> buscarZonas(int provcod, int distcod) throws Exception;

    public java.util.List<comercial.entity.TbVia> buscarVias(int provcod, int distcod) throws Exception;

    public java.util.List<comercial.entity.TbCategoria> buscarCategorias() throws Exception;

    public java.util.List<comercial.entity.TbSectorComercial> buscarSectores(int regcod, int zoncod) throws Exception;

    public java.util.List<comercial.entity.TbGrupo> buscarGrupos(int regcod) throws Exception;
    
    public java.util.List<comercial.entity.TbZonal> buscarZonalesAll() throws Exception;    
    
    public java.util.List<comercial.entity.TbZonal> buscarZonalesAllSessionConsulta() throws Exception;    

    public java.util.List<pojo.TableBeanBinding_Precinto> buscarListaPrecintoMedidor(comercial.entity.TbMedidor tbMedidor) throws Exception;

    public comercial.entity.TbPrecinto buscarPrecintoMedidor(java.lang.Object id) throws Exception;

    public void registrarPrecinto(comercial.entity.TbPrecinto precinto) throws Exception;

    public void actualizarPrecinto(comercial.entity.TbPrecinto precinto) throws Exception;

    public void eliminarPrecinto(comercial.entity.TbPrecinto precinto) throws Exception;

    public int obtenerNumMedidorPlanMantenimientoCorrectivoActual(Integer[] listProvincias, Integer[] listDistritos,Integer cod_cate,Integer num_anios, Boolean reclamo) throws Exception;

    public java.lang.String generarPlanMantenimientoCorrectivoActual(Integer[] listProvincias, Integer[] listDistritos,Integer cod_cate,Integer num_anios, Boolean reclamo,Integer cantidad) throws Exception;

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

    public java.util.List<pojo.TableBeanBinding_LugarContrastacion> buscarListaLugarContrastacion(java.lang.String id_lugar_contrastacion) throws Exception;

    public java.util.List<pojo.LugaresContrastacionBean> buscarLugaresContrastacion() throws Exception;

    //public java.util.List<pojo.TableBeanBinding_DetalleMedidorRegionZona> buscarListaDetalleMedidorRegionZona(java.lang.String idRegion, java.lang.String idZona, int pagActual, int pagTamanno)throws Exception;
    public comercial.entity.TbMarca buscarTbMarca(java.lang.Object id) throws Exception;

    //public java.util.List<pojo.TableBeanBinding_DetallePrevioPlanManttoPreventivo> buscarListaPrevioPlanMantenimientoPreventivo(int anio, int meses, java.lang.String id_marca, java.lang.String id_diametro, int id_region, int id_zona, int anio_inst, int cod_sector, int cod_urba, int cod_calle, int cod_subgrupo, int cod_cate, java.lang.String obser, int pagActual, int pagTamanno) throws java.sql.SQLException;
    //public java.util.List<pojo.TableBeanBinding_DetallePrevioPlanManttoCorrectivo> buscarListaPrevioPlanMantenimientoCorrectivo(int id_region, int id_zona, java.lang.String id_prob, boolean reclamo, java.lang.String obser, int cod_sector, int cod_urba, int cod_calle, int cod_subgrupo, int cod_cate, int pagActual, int pagTamanno) throws java.sql.SQLException;
    public java.util.List<pojo.TableBeanBinding_CabPlanMantenimiento> buscarListaPlanMantenimiento(java.lang.String id_tipo_plan, int anio, int mes) throws Exception;
    
    public pojo.TableBeanBinding_CabPlanMantenimiento buscarPlanMantenimientoSinEjecutarPorMedidor(java.lang.String idMedidor) throws Exception;

    public java.util.List<pojo.TableBeanBinding_MantenimientoMedidor> buscarListaMantenimientoMedidor(comercial.entity.TbMedidor tbMedidor, comercial.entity.TbMovimientoMedidor tbMovimientoMedidor) throws Exception;

    public void declararMedidorInoperativo(TbMedidor tbMedidor, TbMedidoresInoperativos tbMedidoresInoperativos) throws Exception;

    public void eliminarMedidorInoperativo(String idMedidor) throws Exception;
    
    public void declararMedidorOperativo(String idMedidor) throws Exception;

    public java.util.List<comercial.entity.TbDistrito> buscarDistritos_sp(int regcod) throws Exception;

    public java.util.List<pojo.TableBeanBinding_CabPlanMantenimiento> buscarListaPlanMantenimientoRegionZona(java.lang.String id_tipo_plan, int anio, int mes, int id_region, int id_zona) throws Exception;

    public String generarPlanMantenimientoActual(Integer[] listProvincias, Integer[] listDistritos, Integer cod_sector, Integer cod_cate, Integer cod_urba, Integer cod_calle, Integer meses, Integer anio, String id_marca, Integer id_diametro, Integer volumen, Integer id_grupo, Integer cantidad) throws RuntimeException;

    public int obtenerNumMedidorPlanMantenimientoActual(Integer[] listProvincia, Integer[] listDistrito, Integer cod_sector, Integer cod_cate, Integer cod_urba, Integer cod_calle, Integer meses, Integer anio, String id_marca, Integer id_diametro, Integer volumen, Integer id_grupo, Integer cantidad) throws RuntimeException;

    public java.util.List<TableBeanBinding_DetalleMedidorZonaSICI> buscarListaDatosArchivoSICIHistoricoClienteMedidor(int region, int zona, java.lang.String fecha) throws Exception;

    public java.util.List<pojo.TableBeanBinding_BuscarMedidor> buscarListaBuscarMedidor(java.lang.String cade) throws Exception;

    public java.util.List<comercial.entity.TbSectorComercial> buscarSectoresAll() throws Exception;

    public java.util.List<comercial.entity.TbGrupo> buscarGruposAll() throws Exception;

    public java.util.List<comercial.entity.TbZona> buscarZonasAll() throws Exception;

    public List<TbLocalidad> buscarLocalidadesAll() throws Exception;

    public java.util.List<comercial.entity.TbVia> buscarViasAll() throws Exception;

    //public comercial.entity.TbParametro buscarParametro(java.lang.String idParametro)throws Exception;
    public java.util.List<pojo.TableBeanBinding_DetalleMedidorZonaSICI> buscarListaDatosArchivoSICIHistoricoClienteMedidor(int region, int zona, java.lang.String fechaIni, java.lang.String fechaFin) throws Exception;

    public TbObjetoTipo buscarObjeto(String idTabla, String idObjeto) throws Exception;

    public TbProvincia buscarProvincia(int regcod) throws Exception;

    public java.util.List<pojo.TableBeanBinding_MantenimientoMedidor> buscarListaMantenimientoMedidor23(String idMedidor, comercial.entity.TbMovimientoMedidor tbMovimientoMedidor) throws Exception;

    public void registrarTbModeloMarca(TbModeloMarca tbModeloMarca) throws Exception;

    public void actualizarTbModeloMarca(TbModeloMarca tbModeloMarca) throws Exception;

    public void eliminarTbModeloMarca(TbModeloMarca tbModeloMarca) throws Exception;

    public TbModeloMarca buscarTbModeloMarca(String idMarca, String idModelo) throws Exception;

    public List<TbSectorAgua> buscarTodosSectorAgua_ProvDis(int id_provincia, int id_distrito) throws Exception;

    public List<TbSectorDesague> buscarTodosSectorDesague_ProvDis(int id_provincia, int id_distrito) throws Exception;

    public TbLocalidad buscarLocalidad(Long corrLocalidad) throws Exception;

    public List<TableBeanBinding_DetalleMedidorZonaSICI> buscarListaDatosArchivoSICIHistoricoClienteMedidorPorFechaInstalacion(
            int region, int zona, String fechaIni, String fechaFin) throws Exception;

    public TbObjetoTipo buscarObjetoTipo(String idTabla, String idObjeto) throws Exception;

    public List<TbObjetoTipo> buscarAllObjetoTipo() throws Exception;

    public comercial.entity.TbParametros buscarParametro(java.lang.String idParametro) throws Exception;

    public Long buscarSuministroAsignado(String id_medidor) throws Exception;

    public List<TbMedidoresInoperativos> buscarMedidoresInoperativos(String idMedidor) throws Exception;

    public int is_Medidor_en_PlanPreventivo_SinEjecutar(String cod_medidor) throws Exception;

    public List<TO_ObjetoTipo> buscarListaTipoHistTipoMovFiltrada(Long numInscripcion, String idMedidor) throws Exception;
    
    public List<TO_Cliente_Nombre_Direccion> buscarClienteByNombreDireccion(int tipoBusqueda, String nombreCliente, String direccion) throws Exception;

    public void registrarActualizarTbObjetoTipo(TbObjetoTipo tbObjetoTipo, boolean esNuevo) throws Exception;

    public TbDistrito buscarDistrito(TbDistritoPK tbDistritoPK) throws RuntimeException;

    public TbMedidoresInoperativos buscarMedidorInoperativo(String idMedidor) throws RuntimeException;
    
    public List<TableBeanBinding_DetalleMedidorCliente> buscarListaDetalleMedidorCliente(String idMedidor) throws Exception;
    
    public TbMedidorEnvioLaboratorio obtenerTbMedidorEnvioLaboratorioByCodMedidor(String id_medidor) throws Exception;
    
    public boolean medidorTieneEnvioLaboratorioPendiente(String id_medidor) throws Exception;
    
    public TbMedidorEnvioLaboratorio enviarMedidorToLaboratorio(DatosEnvioMedidorLaboratorio datosEnvioMedidorLaboratorio) throws Exception;
    
    public List<me_TableBeanBinding_PruebasContrastacionXReclamo> buscarPruebasDeContrastacionPorReclamo(Map parametros) throws Exception;
    
    public String obtenerMedidorAsignadoSuministro(Long numInscripcion)throws Exception;
    
    public List<BeanGestionMedidores> obtenerResumenGestionMedidores(Integer idProvincia, Integer idDistrito, Integer idSector) throws Exception;
    
    public List<BeanGestionMedidoresDetalle> obtenerDetalleGestionMedidores(Integer idFiltro, Integer idProvincia, Integer idDistrito, Integer idSector, Integer idCategoria) throws Exception ;
    
    public List<TbSectorAgua> buscarSectorAguaBySectorCalidad(int idSectorCalidadAgua) throws RuntimeException;
    
    public TO_VerificacionMedidor buscarVerificacionInicial(String idMedidor) throws Exception;
    
    public void guardarVerificacionInicial(TO_VerificacionMedidor toVerificacionMedidor) throws Exception;
    
    public List<TO_VerificacionMedidor> buscarListaVerificacionPosterior(String idMedidor) throws Exception;
    
    public Long obtenerSuministroAsignadoMedidor(String idMedidor)throws Exception;
    
    public java.util.List<comercial.entity.TbUnidadVerificacionMetrologica> buscarTiposUVM() throws Exception;
    
}
