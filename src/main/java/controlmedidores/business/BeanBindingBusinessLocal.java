package controlmedidores.business;

import comercial.entity.TbMedidor;
import comercial.entity.TbMovimientoMedidor;
import comercial.entity.TbPlanMantenimiento;
import comercial.entity.TbSuministro;
import java.util.List;
import java.util.Map;
import pojo.entity.TableBeanBinding_ArchivoSiciHistoricoClienteMedidor;
import pojo.entity.TableBeanBinding_BuscarMedidor;
import pojo.entity.TableBeanBinding_CabPlanMantenimiento;
import pojo.entity.TableBeanBinding_DetalleClienteMedidor;
import pojo.entity.TableBeanBinding_DetalleMedidorCliente;
import pojo.entity.TableBeanBinding_DetalleMedidorZonaSICI;
import pojo.entity.TableBeanBinding_LugarContrastacion;
import pojo.entity.TableBeanBinding_MantenimientoMedidor;
import pojo.entity.TableBeanBinding_MovimientoMedidor;
import pojo.entity.TableBeanBinding_PlanMantenimiento;
import pojo.entity.TableBeanBinding_PlanMantenimientoMedidor;
import pojo.entity.TableBeanBinding_Precinto;
import pojo.entity.TableBeanBinding_PruebaCMedidor;
import pojo.entity.TableBeanBinding_TablaTipo;
import pojo.entity.me_TableBeanBinding_PruebasContrastacionXReclamo;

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

