package controlmedidores.dao;

import comercial.entity.TbMedidor;
import comercial.entity.TbMovimientoMedidor;
import comercial.entity.TbPlanMantenimiento;
import comercial.entity.TbSuministro;
import java.util.List;
import java.util.Map;
import org.hibernate.Session;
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

public interface BeanBindingDAOLocal {

    public List<TableBeanBinding_TablaTipo> buscarListaObjetosTablasTipo(Session session, String id_tabla) throws RuntimeException;

    public List<TableBeanBinding_MovimientoMedidor> buscarListaMovimientosMedidor(Session session, TbMedidor tbMedidor) throws RuntimeException;

    public List<TableBeanBinding_PruebaCMedidor> buscarListaPruebasContMedidor(Session session, TbMovimientoMedidor tbMovimientoMedidor) throws RuntimeException;

    public List<TableBeanBinding_PruebaCMedidor> buscarListaPruebasContMedidor(Session session, TbMedidor TbMedidor) throws RuntimeException;

    public List<TableBeanBinding_DetalleClienteMedidor> buscarListaDetalleClienteMedidor(Session session, TbSuministro tbCliente) throws RuntimeException;

    public List<TableBeanBinding_PlanMantenimiento> buscarListaDetallePlanMantenimiento(Session session, TbPlanMantenimiento tbPlanMantenimiento) throws RuntimeException;

    public List<TableBeanBinding_PlanMantenimiento> buscarListaDetallePlanMantenimiento(Session session, TbPlanMantenimiento tbPlanMantenimiento, int pagActual, int pagTamanno) throws RuntimeException;

    public List<TableBeanBinding_PlanMantenimientoMedidor> buscarListaPlanMantenimientoMedidor(Session session, TbMedidor tbMedidor) throws RuntimeException;

    public List<TableBeanBinding_CabPlanMantenimiento> buscarListaPlanMantenimeintoP(Session session) throws RuntimeException;

    public List<TableBeanBinding_CabPlanMantenimiento> buscarListaPlanMantenimeintoC(Session session) throws RuntimeException;

    public List<TableBeanBinding_Precinto> buscarListaPrecintoMedidor(Session session, TbMedidor tbMedidor) throws RuntimeException;

    public List<TableBeanBinding_LugarContrastacion> buscarListaLugarContrastacion(Session session, String id_lugar_Contrastacion) throws RuntimeException;

    public List<TableBeanBinding_CabPlanMantenimiento> buscarListaPlanMantenimiento(Session session, String idTipoPlan, int anio, int mes) throws RuntimeException;
    
    public TableBeanBinding_CabPlanMantenimiento buscarPlanMantenimientoSinEjecutarPorMedidor(Session session, String idMedidor) throws RuntimeException;

    public List<TableBeanBinding_ArchivoSiciHistoricoClienteMedidor> buscarListaDatosArchivoSICIHistoricoClienteMedidor(Session session, Long numInscripcion, String idMedidor) throws RuntimeException;

    public List<TableBeanBinding_MantenimientoMedidor> buscarListaMantenimientoMedidor(Session session, TbMedidor tbMedidor, TbMovimientoMedidor tbMovimientoMedidor) throws RuntimeException;

    public List<TableBeanBinding_CabPlanMantenimiento> buscarListaPlanMantenimientoProvinciaDistrito(Session session, String idTipoPlan, int anio, int mes, int idProvincia, int idDistrito) throws RuntimeException;

    public List<TableBeanBinding_DetalleMedidorZonaSICI> buscarListaDatosArchivoSICIHistoricoClienteMedidor(Session session, int region, int zona, String fecha) throws RuntimeException;

    public List<TableBeanBinding_BuscarMedidor> buscarListaBuscarMedidor(Session session, String cade) throws RuntimeException;

    public List<TableBeanBinding_MantenimientoMedidor> buscarListaMantenimientoMedidor23(Session session, String idMedidor, TbMovimientoMedidor tbMovimientoMedidor) throws RuntimeException;

    public List<TableBeanBinding_DetalleMedidorZonaSICI> buscarListaDatosArchivoSICIHistoricoClienteMedidorPorFechaInstalacion(Session session, int region, int zona, String fechaIni, String fechaFin) throws RuntimeException;
    
    public List<TableBeanBinding_DetalleMedidorCliente> buscarListaDetalleMedidorCliente(Session session, String idMedidor) throws Exception;
    
    public List<me_TableBeanBinding_PruebasContrastacionXReclamo> buscarPruebasDeContrastacionPorReclamo(Session session, Map parametros) throws Exception;
}
