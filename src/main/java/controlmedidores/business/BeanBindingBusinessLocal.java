/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package controlmedidores.business;

import comercial.entity.TbMedidor;
import comercial.entity.TbMovimientoMedidor;
import comercial.entity.TbPlanMantenimiento;
import comercial.entity.TbSuministro;
import java.util.List;
import java.util.Map;
import pojo.TableBeanBinding_ArchivoSiciHistoricoClienteMedidor;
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

/**
 *
 * 
 */
public interface BeanBindingBusinessLocal {

    public List<TableBeanBinding_BuscarMedidor> buscarListaBuscarMedidor(String cade) throws Exception;

    public List<TableBeanBinding_MantenimientoMedidor> buscarListaMantenimientoMedidor(TbMedidor tbMedidor, TbMovimientoMedidor tbMovimientoMedidor) throws Exception;

    public List<TableBeanBinding_MantenimientoMedidor> buscarListaMantenimientoMedidor23(String idMedidor, TbMovimientoMedidor tbMovimientoMedidor) throws Exception;

    public List<TableBeanBinding_ArchivoSiciHistoricoClienteMedidor> buscarListaDatosArchivoSICIHistoricoClienteMedidor(Long numInscrip, String idMedidor) throws Exception;

    public List<TableBeanBinding_DetalleMedidorZonaSICI> buscarListaDatosArchivoSICIHistoricoClienteMedidor(int idProvincia, int idDistrito, String fecha) throws Exception;

    public List<TableBeanBinding_DetalleMedidorZonaSICI> buscarListaDatosArchivoSICIHistoricoClienteMedidorPorFechaInstalacion(int idProvincia, int idDistrito, String fechaIni, String fechaFin) throws Exception;

    public List<TableBeanBinding_CabPlanMantenimiento> buscarListaPlanMantenimiento(String idTipoPlan, int anio, int mes) throws Exception;
    
    public TableBeanBinding_CabPlanMantenimiento buscarPlanMantenimientoSinEjecutarPorMedidor( String idMedidor) throws Exception;

    public List<TableBeanBinding_CabPlanMantenimiento> buscarListaPlanMantenimientoProvinciaDistrito(String idTipoPlan, int anio, int mes, int idProvincia, int idDistrito) throws Exception;

    public List<TableBeanBinding_DetalleClienteMedidor> buscarListaDetalleClienteMedidor(TbSuministro tbCliente) throws Exception;

    public List<TableBeanBinding_TablaTipo> buscarListaObjetosTablasTipo(String idTablaTipo) throws Exception;

    public List<TableBeanBinding_MovimientoMedidor> buscarListaMovimientosMedidor(TbMedidor tbMedidor) throws Exception;

    public List<TableBeanBinding_LugarContrastacion> buscarListaLugarContrastacion(String idLugarContrastacion) throws Exception;

    public List<TableBeanBinding_Precinto> buscarListaPrecintoMedidor(TbMedidor tbMedidor) throws Exception;

    public List<TableBeanBinding_PruebaCMedidor> buscarListaPruebasContMedidor(TbMovimientoMedidor tbMovimientoMedidor) throws Exception;

    public List<TableBeanBinding_PruebaCMedidor> buscarListaPruebasContMedidor(TbMedidor TbMedidor) throws Exception;

    public List<TableBeanBinding_PlanMantenimiento> buscarListaDetallePlanMantenimiento(TbPlanMantenimiento tbPlanMantenimiento) throws Exception;

    public List<TableBeanBinding_PlanMantenimientoMedidor> buscarListaPlanMantenimientoMedidor(TbMedidor tbMedidor) throws Exception;

    public List<TableBeanBinding_PlanMantenimiento> buscarListaDetallePlanMantenimiento(TbPlanMantenimiento tbPlanMantenimiento, int pagActual, int pagTamanno) throws Exception;

    public List<TableBeanBinding_CabPlanMantenimiento> buscarListaPlanMantenimeintoP() throws Exception;

    public List<TableBeanBinding_CabPlanMantenimiento> buscarListaPlanMantenimeintoC() throws Exception;
    
    public List<TableBeanBinding_DetalleMedidorCliente> buscarListaDetalleMedidorCliente(String idMedidor) throws Exception;
    
    public List<me_TableBeanBinding_PruebasContrastacionXReclamo> buscarPruebasDeContrastacionPorReclamo(Map parametros) throws Exception;
    
}

