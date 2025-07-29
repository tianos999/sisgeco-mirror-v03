/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package controlmedidores.business;

import comercial.entity.TbMedidor;
import comercial.entity.TbMovimientoMedidor;
import comercial.entity.TbPlanMantenimiento;
import comercial.entity.TbSuministro;
import comercial.helper.Sesion;
import controlmedidores.dao.BeanBindingDAOLocal;
import java.util.List;
import java.util.Map;
import org.hibernate.Session;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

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

@Service
public class BeanBindingBusiness implements BeanBindingBusinessLocal {

  @Autowired
  private BeanBindingDAOLocal beanBindingDAOLocal;
  private static Logger verlog = LoggerFactory.getLogger(BeanBindingBusiness.class);

    @Override
    public List<TableBeanBinding_BuscarMedidor> buscarListaBuscarMedidor(String cade) throws Exception {
        Session session = null;
        List<TableBeanBinding_BuscarMedidor> lista = null;
        try {
            session = Sesion.getSesionComercial();
            lista = beanBindingDAOLocal.buscarListaBuscarMedidor(session, cade);
        } finally {
            Sesion.cerrarSession(session);
        }
            return lista;
    }

    @Override
    public List<TableBeanBinding_MantenimientoMedidor> buscarListaMantenimientoMedidor(TbMedidor tbMedidor, TbMovimientoMedidor tbMovimientoMedidor) throws Exception {
        Session session = null;
        List<TableBeanBinding_MantenimientoMedidor> lista = null;
        try {
            session = Sesion.getSesionComercial();
            lista = beanBindingDAOLocal.buscarListaMantenimientoMedidor(session, tbMedidor, tbMovimientoMedidor);
        } finally {
            Sesion.cerrarSession(session);
        }
            return lista;
    }

    @Override
    public List<TableBeanBinding_MantenimientoMedidor> buscarListaMantenimientoMedidor23(String idMedidor, TbMovimientoMedidor tbMovimientoMedidor) throws Exception {
        Session session = null;
        List<TableBeanBinding_MantenimientoMedidor> lista = null;
        try {
            session = Sesion.getSesionComercial();
            lista = beanBindingDAOLocal.buscarListaMantenimientoMedidor23(session, idMedidor, tbMovimientoMedidor);
        } finally {
            Sesion.cerrarSession(session);
        }
            return lista;
    }

    @Override
    public List<TableBeanBinding_ArchivoSiciHistoricoClienteMedidor> buscarListaDatosArchivoSICIHistoricoClienteMedidor(Long numInscripcion, String idMedidor) throws Exception {
        Session session = null;
        List<TableBeanBinding_ArchivoSiciHistoricoClienteMedidor> lista = null;
        try {
            session = Sesion.getSesionComercial();
            lista = beanBindingDAOLocal.buscarListaDatosArchivoSICIHistoricoClienteMedidor(session, numInscripcion, idMedidor);
        } finally {
            Sesion.cerrarSession(session);
        }
            return lista;
    }

    @Override
    public List<TableBeanBinding_DetalleMedidorZonaSICI> buscarListaDatosArchivoSICIHistoricoClienteMedidor(int idProvincia, int idDistrito, String fecha) throws Exception {
        Session session = null;
        List<TableBeanBinding_DetalleMedidorZonaSICI> lista = null;
        try {
            session = Sesion.getSesionComercial();
            lista = beanBindingDAOLocal.buscarListaDatosArchivoSICIHistoricoClienteMedidor(session, idProvincia, idDistrito, fecha);
        } finally {
            Sesion.cerrarSession(session);
        }
            return lista;
    }

    @Override
    public List<TableBeanBinding_DetalleMedidorZonaSICI> buscarListaDatosArchivoSICIHistoricoClienteMedidorPorFechaInstalacion(int idProvincia, int idDistrito, String fechaIni, String fechaFin) throws Exception {
        Session session = null;
        List<TableBeanBinding_DetalleMedidorZonaSICI> lista = null;
        try {
            session = Sesion.getSesionComercial();
            lista = beanBindingDAOLocal.buscarListaDatosArchivoSICIHistoricoClienteMedidorPorFechaInstalacion(session, idProvincia, idDistrito, fechaIni, fechaFin);
        } finally {
            Sesion.cerrarSession(session);
        }
            return lista;
    }

    @Override
    public List<TableBeanBinding_CabPlanMantenimiento> buscarListaPlanMantenimiento(String idTipoPlan, int anio, int mes) throws Exception {
        Session session = null;
        List<TableBeanBinding_CabPlanMantenimiento> lista = null;
        try {
            session = Sesion.getSesionComercial();
            lista = beanBindingDAOLocal.buscarListaPlanMantenimiento(session, idTipoPlan, anio, mes);
        } finally {
            Sesion.cerrarSession(session);
        }
            return lista;            
    }
    
    @Override
    public TableBeanBinding_CabPlanMantenimiento buscarPlanMantenimientoSinEjecutarPorMedidor(String idMedidor) throws Exception {
        Session session = null;
        TableBeanBinding_CabPlanMantenimiento plan = null;
        try {
            session = Sesion.getSesionComercial();
            plan = beanBindingDAOLocal.buscarPlanMantenimientoSinEjecutarPorMedidor(session, idMedidor);
        } finally {
            Sesion.cerrarSession(session);
        }
            return plan;
    }

    @Override
    public List<TableBeanBinding_CabPlanMantenimiento> buscarListaPlanMantenimientoProvinciaDistrito(String idTipoPlan, int anio, int mes, int idProvincia, int idDistrito) throws Exception {
        Session session = null;
        List<TableBeanBinding_CabPlanMantenimiento> lista = null;
        if (idTipoPlan.trim().equals("01")) {
            idTipoPlan = "P";
        } else {
            idTipoPlan = "C";
        }
        try {
            session = Sesion.getSesionComercial();
            lista = beanBindingDAOLocal.buscarListaPlanMantenimientoProvinciaDistrito(session, idTipoPlan, anio, mes, idProvincia, idDistrito);
        } finally {
            Sesion.cerrarSession(session);
        }
            return lista;
    }

    @Override
    public List<TableBeanBinding_DetalleClienteMedidor> buscarListaDetalleClienteMedidor(TbSuministro tbSuministro) throws Exception {
        Session session = null;
        List<TableBeanBinding_DetalleClienteMedidor> lista = null;
        try {
            session = Sesion.getSesionComercial();
            lista = beanBindingDAOLocal.buscarListaDetalleClienteMedidor(session, tbSuministro);
        } finally {
            Sesion.cerrarSession(session);
        }
            return lista;
    }
  @Override
    public List<TableBeanBinding_DetalleMedidorCliente> buscarListaDetalleMedidorCliente(String idMedidor) throws Exception {
        Session session = null;
        List<TableBeanBinding_DetalleMedidorCliente> lista = null;
        try {
            session = Sesion.getSesionComercial();
            lista = beanBindingDAOLocal.buscarListaDetalleMedidorCliente(session, idMedidor);
        } finally {
            Sesion.cerrarSession(session);
        }
            return lista;
    }
    @Override
    public List<TableBeanBinding_TablaTipo> buscarListaObjetosTablasTipo(String idTablaTipo) throws Exception {
        Session session = null;
        List<TableBeanBinding_TablaTipo> lista = null;
        try {
            session = Sesion.getSesionComercial();
            lista = beanBindingDAOLocal.buscarListaObjetosTablasTipo(session, idTablaTipo);                 
        } catch(RuntimeException ex){
            verlog.warn(ex.getMessage(), ex);
        }finally {
            Sesion.cerrarSession(session);
        }
            return lista;
    }

    @Override
    public List<TableBeanBinding_MovimientoMedidor> buscarListaMovimientosMedidor(TbMedidor tbMedidor) throws Exception {
        Session session = null;
        List<TableBeanBinding_MovimientoMedidor> lista = null;
        try {
            session = Sesion.getSesionComercial();
            lista = beanBindingDAOLocal.buscarListaMovimientosMedidor(session, tbMedidor);
        } finally {
            Sesion.cerrarSession(session);
        }
            return lista;
    }

    @Override
    public List<TableBeanBinding_LugarContrastacion> buscarListaLugarContrastacion(String idLugarContrastacion) throws Exception {
        Session session = null;
        List<TableBeanBinding_LugarContrastacion> lista = null;
        try {
            session = Sesion.getSesionComercial();
            lista = beanBindingDAOLocal.buscarListaLugarContrastacion(session, idLugarContrastacion);
        } finally {
            Sesion.cerrarSession(session);
        }
            return lista;
    }

    @Override
    public List<TableBeanBinding_Precinto> buscarListaPrecintoMedidor(TbMedidor tbMedidor) throws Exception {
        Session session = null;
        List<TableBeanBinding_Precinto> lista = null;
        try {
            session = Sesion.getSesionComercial();
            lista = beanBindingDAOLocal.buscarListaPrecintoMedidor(session, tbMedidor);
        } finally {
            Sesion.cerrarSession(session);
        }
            return lista;
    }

    @Override
    public List<TableBeanBinding_PruebaCMedidor> buscarListaPruebasContMedidor(TbMovimientoMedidor tbMovimientoMedidor) throws Exception {
        Session session = null;
        List<TableBeanBinding_PruebaCMedidor> lista = null;
        try {
            session = Sesion.getSesionComercial();
            lista = beanBindingDAOLocal.buscarListaPruebasContMedidor(session, tbMovimientoMedidor);
        } finally {
            Sesion.cerrarSession(session);
        }
            return lista;
    }

    @Override
    public List<TableBeanBinding_PruebaCMedidor> buscarListaPruebasContMedidor(TbMedidor TbMedidor) throws Exception {
        Session session = null;
        List<TableBeanBinding_PruebaCMedidor> lista = null;
        try {
            session = Sesion.getSesionComercial();
            lista = beanBindingDAOLocal.buscarListaPruebasContMedidor(session, TbMedidor);
        } finally {
            Sesion.cerrarSession(session);
        }
            return lista;
    }

    @Override
    public List<TableBeanBinding_PlanMantenimiento> buscarListaDetallePlanMantenimiento(TbPlanMantenimiento tbPlanMantenimiento) throws Exception {
        Session session = null;
        List<TableBeanBinding_PlanMantenimiento> lista = null;
        try {
            session = Sesion.getSesionComercial();
            lista = beanBindingDAOLocal.buscarListaDetallePlanMantenimiento(session, tbPlanMantenimiento);
        } finally {
            Sesion.cerrarSession(session);
        }
            return lista;
    }

    @Override
    public List<TableBeanBinding_PlanMantenimiento> buscarListaDetallePlanMantenimiento(TbPlanMantenimiento tbPlanMantenimiento, int pagActual, int pagTamanno) throws Exception {
        Session session = null;
        List<TableBeanBinding_PlanMantenimiento> lista = null;
        try {
            session = Sesion.getSesionComercial();
            lista = beanBindingDAOLocal.buscarListaDetallePlanMantenimiento(session, tbPlanMantenimiento, pagActual, pagTamanno);
        } finally {
            Sesion.cerrarSession(session);
        }
            return lista;
    }

    @Override
    public List<TableBeanBinding_PlanMantenimientoMedidor> buscarListaPlanMantenimientoMedidor(TbMedidor tbMedidor) throws Exception {
        Session session = null;
        List<TableBeanBinding_PlanMantenimientoMedidor> lista = null;
        try {
            session = Sesion.getSesionComercial();
            lista = beanBindingDAOLocal.buscarListaPlanMantenimientoMedidor(session, tbMedidor);
        } finally {
            Sesion.cerrarSession(session);
        }
            return lista;
    }

    @Override
    public List<TableBeanBinding_CabPlanMantenimiento> buscarListaPlanMantenimeintoP() throws Exception {
        Session session = null;
        List<TableBeanBinding_CabPlanMantenimiento> lista = null;
        try {
            session = Sesion.getSesionComercial();
            lista = beanBindingDAOLocal.buscarListaPlanMantenimeintoP(session);
        } finally {
            Sesion.cerrarSession(session);
        }
            return lista;
    }

    @Override
    public List<TableBeanBinding_CabPlanMantenimiento> buscarListaPlanMantenimeintoC() throws Exception {
        Session session = null;
        List<TableBeanBinding_CabPlanMantenimiento> lista = null;
        try {
            session = Sesion.getSesionComercial();
            lista = beanBindingDAOLocal.buscarListaPlanMantenimeintoC(session);
        } finally {
            Sesion.cerrarSession(session);
        }
            return lista;
    }
    
    @Override
    public List<me_TableBeanBinding_PruebasContrastacionXReclamo> buscarPruebasDeContrastacionPorReclamo(Map parametros) throws Exception{
        
        Session session = null;
        List<me_TableBeanBinding_PruebasContrastacionXReclamo> lista = null;
        try {
            session = Sesion.getSesionComercial();
            lista = beanBindingDAOLocal.buscarPruebasDeContrastacionPorReclamo(session, parametros);
        } finally {
            Sesion.cerrarSession(session);
        }
            return lista;
    }
}
