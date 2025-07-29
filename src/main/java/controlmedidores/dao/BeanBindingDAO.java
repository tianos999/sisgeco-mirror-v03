/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package controlmedidores.dao;

import comercial.entity.TbMedidor;
import comercial.entity.TbMovimientoMedidor;
import comercial.entity.TbPlanMantenimiento;
import comercial.entity.TbSuministro;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import org.hibernate.query.Query;
import org.springframework.stereotype.Repository;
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

@Repository
public class BeanBindingDAO  implements BeanBindingDAOLocal {
    
    
    @Override
    public List<TableBeanBinding_BuscarMedidor> buscarListaBuscarMedidor(Session session, String cade) throws RuntimeException {
        List<TableBeanBinding_BuscarMedidor> lista = null;
        Query consulta = session.getNamedQuery("TableBeanBinding_BuscarMedidor.spBuscarMedidor")
    		.setParameter(0, cade.trim());
        
        lista = consulta.list();
        return lista;
    }

    @Override
    public List<TableBeanBinding_MantenimientoMedidor> buscarListaMantenimientoMedidor(Session session, TbMedidor tbMedidor, TbMovimientoMedidor tbMovimientoMedidor) throws RuntimeException {
        List<TableBeanBinding_MantenimientoMedidor> lista = null;
        String idMedidor = "";
        int num_movimiento = 3;
        if (tbMedidor != null) {
            idMedidor = tbMedidor.getIdMedidor();
        }
        if (tbMovimientoMedidor != null) {
            num_movimiento = tbMovimientoMedidor.getNumMovimiento();
        }
        Query consulta = session.getNamedQuery("TableBeanBinding_MantenimientoMedidor.getManteMedidor")
    		.setParameter(0, idMedidor.trim())
    		.setParameter(1, num_movimiento);
        
        lista = consulta.list();
        return lista;
    }

    @Override
    public List<TableBeanBinding_MantenimientoMedidor> buscarListaMantenimientoMedidor23(Session session, String idMedidor, TbMovimientoMedidor tbMovimientoMedidor) throws RuntimeException {
        List<TableBeanBinding_MantenimientoMedidor> lista = null;
        int num_movimiento = 0;
        if (tbMovimientoMedidor != null) {
            num_movimiento = tbMovimientoMedidor.getNumMovimiento();
        }
        Query consulta = session.getNamedQuery("TableBeanBinding_MantenimientoMedidor.getManteMedidor")
    		.setParameter(0, idMedidor.trim())
    		.setParameter(1, num_movimiento);
        
        lista = consulta.list();
        return lista;
    }

    @Override
    public List<TableBeanBinding_ArchivoSiciHistoricoClienteMedidor> buscarListaDatosArchivoSICIHistoricoClienteMedidor(Session session, Long numInscripcion, String idMedidor) throws RuntimeException {
        List<TableBeanBinding_ArchivoSiciHistoricoClienteMedidor> lista = null;
        Query consulta = session.getNamedQuery("TableBeanBinding_ArchivoSiciHistoricoClienteMedidor.getArchiSiciClienteMedidor")
    		.setParameter(0, numInscripcion.intValue())
    		.setParameter(1, idMedidor.trim());
        
        lista = consulta.list();
        return lista;
    }

    @Override
    public List<TableBeanBinding_DetalleMedidorZonaSICI> buscarListaDatosArchivoSICIHistoricoClienteMedidor(Session session, int region,
            int zona, String fecha) throws RuntimeException {
        List<TableBeanBinding_DetalleMedidorZonaSICI> lista = null;
        Query consulta = session.getNamedQuery("TableBeanBinding_DetalleMedidorZonaSICI.getActualizacionSici1")
    		.setParameter(0, region)
    		.setParameter(1, zona)
    		.setParameter(2, fecha.trim());
        
        lista = consulta.list();
        return lista;
    }

    @Override
    public List<TableBeanBinding_DetalleMedidorZonaSICI> buscarListaDatosArchivoSICIHistoricoClienteMedidorPorFechaInstalacion(Session session,
            int region, int zona, String fechaIni, String fechaFin) throws RuntimeException {
        List<TableBeanBinding_DetalleMedidorZonaSICI> lista = null;
        Query consulta = session.getNamedQuery("TableBeanBinding_DetalleMedidorZonaSICI.getActualizacionSici3")
    		.setParameter(0, region)
    		.setParameter(1, zona)
    		.setParameter(2, fechaIni.trim())
    		.setParameter(3, fechaFin.trim());
        
        lista = consulta.list();
        return lista;
    }

    @Override
    public List<TableBeanBinding_CabPlanMantenimiento> buscarListaPlanMantenimiento(Session session, String idTipoPlan, int anio, int mes) throws RuntimeException {
        List<TableBeanBinding_CabPlanMantenimiento> lista = null;
        Query consulta = session.getNamedQuery("TableBeanBinding_CabPlanMantenimiento.getPlanMantenimi1")
    		.setParameter(0, idTipoPlan.trim())
    		.setParameter(1, anio)
    		.setParameter(2, mes);
        
        lista = consulta.list();
        return lista;
    }
    
    @Override
    public TableBeanBinding_CabPlanMantenimiento buscarPlanMantenimientoSinEjecutarPorMedidor(Session session, String idMedidor) throws RuntimeException {
        TableBeanBinding_CabPlanMantenimiento plan = null;
        Query consulta = session.getNamedQuery("TableBeanBinding_CabPlanMantenimiento.getPlanMantenimSinEjecutarXMedidor")
    		.setParameter(0, idMedidor.trim());
        
        plan = (TableBeanBinding_CabPlanMantenimiento)consulta.uniqueResult();
        return plan;
    }

    @Override
    public List<TableBeanBinding_CabPlanMantenimiento> buscarListaPlanMantenimientoProvinciaDistrito(Session session, String idTipoPlan, int anio, int mes, int idProvincia, int idDistrito) throws RuntimeException {
        List<TableBeanBinding_CabPlanMantenimiento> lista = null;
        Query consulta = session.getNamedQuery("TableBeanBinding_CabPlanMantenimiento.getPlanMantenimi2")
    		.setParameter(0, idTipoPlan.trim())
    		.setParameter(1, anio)
    		.setParameter(2, mes)
    		.setParameter(3, idProvincia)
    		.setParameter(4, idDistrito);
        
        lista = consulta.list();
        return lista;
    }

    @Override
    public List<TableBeanBinding_DetalleClienteMedidor> buscarListaDetalleClienteMedidor(Session session, TbSuministro tbSuministro) throws RuntimeException {
        List<TableBeanBinding_DetalleClienteMedidor> lista = null;
        long cad = 1;
        if (tbSuministro != null) {
            cad = tbSuministro.getNumInscripcion();
        }
        try {
            Query consulta = session.getNamedQuery("TableBeanBinding_DetalleClienteMedidor.getHistoClieMedidor")
        		.setParameter(0, cad);
            lista = consulta.list();
        } catch (RuntimeException e) {
            throw e;
        }
        return lista;
    }

    @Override
    public List<TableBeanBinding_TablaTipo> buscarListaObjetosTablasTipo(Session session, String id_tabla) throws RuntimeException {
        List<TableBeanBinding_TablaTipo> lista = null;
        Query consulta = session.getNamedQuery("TableBeanBinding_TablaTipo.buscarListaObjeto")
    		.setParameter(0, id_tabla.trim());
        
        lista = consulta.list();
        Collections.sort(lista);
        return lista;
    }

    @Override
    public List<TableBeanBinding_MovimientoMedidor> buscarListaMovimientosMedidor(Session session, TbMedidor tbMedidor) throws RuntimeException {
        List<TableBeanBinding_MovimientoMedidor> lista = null;
        String idMedidor = "";
        if (tbMedidor != null) {
            idMedidor = tbMedidor.getIdMedidor();
        }
        Query consulta = session.getNamedQuery("TableBeanBinding_MovimientoMedidor.getMovimiento")
    		.setParameter(0, idMedidor.trim());
        
        lista = consulta.list();
        return lista;
    }

    @Override
    public List<TableBeanBinding_LugarContrastacion> buscarListaLugarContrastacion(Session session, String id_lugar_Contrastacion) throws RuntimeException {
        List<TableBeanBinding_LugarContrastacion> lista = null;
        List listTemp;
        Query consulta = session.getNamedQuery("TableBeanBinding_LugarContrastacion.getLugarContra")
    		.setParameter(0, id_lugar_Contrastacion.trim());
        
        lista = consulta.list();
        return lista;
    }

    @Override
    public List<TableBeanBinding_Precinto> buscarListaPrecintoMedidor(Session session, TbMedidor tbMedidor) throws RuntimeException {
        List<TableBeanBinding_Precinto> lista = null;
        String idMedidor = "";
        if (tbMedidor != null) {
            idMedidor = tbMedidor.getIdMedidor();
        }
        String queryString = "exec sp_cmed_getprecintomedidor '" + idMedidor + "'";
        Query consulta = session.getNamedQuery("TableBeanBinding_Precinto.getPrecintosMedidor").setParameter(0, idMedidor.trim());
        lista = consulta.list();
        return lista;
    }

    @Override
    public List<TableBeanBinding_PruebaCMedidor> buscarListaPruebasContMedidor(Session session, TbMovimientoMedidor tbMovimientoMedidor) throws RuntimeException {
        List<TableBeanBinding_PruebaCMedidor> lista = null;
        int num_mov = -1;
        if (tbMovimientoMedidor != null) {
            num_mov = tbMovimientoMedidor.getNumMovimiento();
        }
        Query consulta = session.getNamedQuery("TableBeanBinding_PruebaCMedidor.getPrueContras2").setParameter(0, num_mov);
        lista = consulta.list();
        return lista;
    }

    @Override
    public List<TableBeanBinding_PruebaCMedidor> buscarListaPruebasContMedidor(Session session, TbMedidor TbMedidor) throws RuntimeException {
        List<TableBeanBinding_PruebaCMedidor> lista = null;
        String id_medidor = "-1";
        if (TbMedidor != null) {
            id_medidor = "" + TbMedidor.getIdMedidor();
        }
        Query consulta = session.getNamedQuery("TableBeanBinding_PruebaCMedidor.getPrueContras").setParameter(0, id_medidor.trim());
        lista = consulta.list();
        return lista;
    }

    @Override
    public List<TableBeanBinding_PlanMantenimiento> buscarListaDetallePlanMantenimiento(Session session, TbPlanMantenimiento tbPlanMantenimiento) throws RuntimeException {
        List<TableBeanBinding_PlanMantenimiento> lista = null;
        int num = -1;
        if (tbPlanMantenimiento != null) {
            num = tbPlanMantenimiento.getNumPlanMantenimiento().intValue();
        }
        Query consulta = session.getNamedQuery("TableBeanBinding_PlanMantenimiento.getDetalleMante").setParameter(0, num);
        lista = consulta.list();
        return lista;
    }

    @Override
    public List<TableBeanBinding_PlanMantenimiento> buscarListaDetallePlanMantenimiento(Session session, TbPlanMantenimiento tbPlanMantenimiento, int pagActual, int pagTamanno) throws RuntimeException {
        List<TableBeanBinding_PlanMantenimiento> lista = null;
        int num = -1;
        if (tbPlanMantenimiento != null) {
            num = tbPlanMantenimiento.getNumPlanMantenimiento().intValue();
        }
        Query consulta = session.getNamedQuery("TableBeanBinding_PlanMantenimiento.getDetalleMantePagi")
    		.setParameter(0, num)
    		.setParameter(1, pagTamanno)
    		.setParameter(2, (pagActual * pagTamanno));
        lista = consulta.list();
        return lista;
    }

    @Override
    public List<TableBeanBinding_PlanMantenimientoMedidor> buscarListaPlanMantenimientoMedidor(Session session, TbMedidor tbMedidor) throws RuntimeException {
        List<TableBeanBinding_PlanMantenimientoMedidor> lista = null;
        String num = "";
        if (tbMedidor != null) {
            num = tbMedidor.getIdMedidor();
        }
        Query consulta = session.getNamedQuery("TableBeanBinding_PlanMantenimientoMedidor.getPlanMante")
    		.setParameter(0, num.trim());
        lista = consulta.list();
        return lista;
    }

    @Override
    public List<TableBeanBinding_CabPlanMantenimiento> buscarListaPlanMantenimeintoP(Session session) throws RuntimeException {
        List<TableBeanBinding_CabPlanMantenimiento> lista = null;
        Query consulta = session.getNamedQuery("TableBeanBinding_CabPlanMantenimiento.getPlanMantenimi3");
        lista = consulta.list();
        return lista;
    }

    @Override
    public List<TableBeanBinding_CabPlanMantenimiento> buscarListaPlanMantenimeintoC(Session session) throws RuntimeException {
        List<TableBeanBinding_CabPlanMantenimiento> lista = null;
        Query consulta = session.getNamedQuery("TableBeanBinding_CabPlanMantenimiento.getPlanMantenimi4");
        lista = consulta.list();
        return lista;
    }
    
    @Override
    public List<TableBeanBinding_DetalleMedidorCliente> buscarListaDetalleMedidorCliente(Session session, String idMedidor) throws Exception {
        List<TableBeanBinding_DetalleMedidorCliente> lista = null;
        Query consulta = session.getNamedQuery("TableBeanBinding_DetalleMedidorCliente.getHistoMedidorCliente")
    		.setParameter(0, idMedidor);
        lista = consulta.list();
        return lista;
    }
    @Override
    public List<me_TableBeanBinding_PruebasContrastacionXReclamo> buscarPruebasDeContrastacionPorReclamo(Session session, Map parametros) throws Exception {
        List<me_TableBeanBinding_PruebasContrastacionXReclamo> lista = null;
        Query consulta = session.getNamedQuery("me_TableBeanBinding_PruebasContrastacionXReclamo.getPruebaContrastacionXReclamo")
    		.setParameter(0, (Integer)parametros.get("ANIO"))
    		.setParameter(1, (Integer)parametros.get("MES"))
    		.setParameter(2, (Integer)parametros.get("ANIO_FINAL"))
    		.setParameter(3, (Integer)parametros.get("MES_FINAL"));
        
        lista = consulta.list();
        return lista;
    }
}
