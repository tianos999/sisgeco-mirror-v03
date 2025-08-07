/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package controlmedidores.dao;

import comercial.dao.entity.TbDetallePlanMantenimientoFacadeLocal;
import comercial.dao.entity.TbPlanMantenimientoFacadeLocal;
import comercial.entity.TbDetallePlanMantenimiento;
import comercial.entity.TbDetallePlanMantenimientoPK;
import comercial.entity.TbMedidor;
import comercial.entity.TbPlanMantenimiento;
import comercial.helper.Parametro;
import helper.Fecha;
import net.sf.jasperreports.engine.JRException;
import net.sf.jasperreports.engine.JRParameter;
import net.sf.jasperreports.engine.JasperFillManager;
import net.sf.jasperreports.engine.JasperPrint;
import net.sf.jasperreports.engine.JasperReport;
import net.sf.jasperreports.engine.util.JRLoader;

import java.io.IOException;
import java.io.InputStream;
import java.sql.CallableStatement;
import java.sql.Connection;
import java.sql.SQLException;
import java.util.Calendar;
import java.util.Date;
import java.util.List;
import java.util.Locale;

import javax.sql.DataSource;
import org.hibernate.query.Query;
import org.hibernate.Session;
import org.hibernate.Transaction;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.core.io.Resource;
import org.springframework.jdbc.datasource.DataSourceTransactionManager;
import org.springframework.stereotype.Repository;

import pojo.entity.TableBeanBinding_Detalle_PlanMantenimientoPreventivo;

@Repository
public class PlanMantenimientoDAO implements PlanMantenimientoDAOLocal {

    private DataSource dsComercial;
    private DataSourceTransactionManager traComercial;
    private TbPlanMantenimientoFacadeLocal tbPlanMantenimientoFacadeLocal;
    private TbDetallePlanMantenimientoFacadeLocal tbDetallePlanMantenimientoFacadeLocal;
    private static Logger verlog = LoggerFactory.getLogger(PlanMantenimientoDAO.class);

    @Override
    public String generarPlanMantenimientoActual(Session session, Integer[] listProvincias, Integer[] listDistritos, Integer cod_sector, Integer cod_cate, Integer cod_urba, Integer cod_calle, Integer meses, Integer anio, String id_marca, Integer id_diametro, Integer volumen, Integer id_grupo, Integer cantidad) throws RuntimeException {
        Transaction tx=null;
        List<TableBeanBinding_Detalle_PlanMantenimientoPreventivo> lista = null;
        Integer cantTemp=cantidad,cantSuma=0;
        
        try {
            tx = session.beginTransaction();
            tx.begin();
            Date now = Calendar.getInstance().getTime();
            TbPlanMantenimiento plan = new TbPlanMantenimiento();
            for(int i=0;i<listProvincias.length;i++){
                if(cantidad>cantSuma){
                    Query q = session.createNamedQuery("TableBeanBinding_Detalle_PlanMantenimientoPreventivo.getDetalle", TableBeanBinding_Detalle_PlanMantenimientoPreventivo.class)
                		.setParameter("param01", 1)
                		.setParameter("listProvincias", listProvincias[i])
                		.setParameter("listDistritos", listDistritos[i])
                		.setParameter("cod_sector", cod_sector)
                		.setParameter("cod_cate", cod_cate)
                		.setParameter("cod_urba", cod_urba)
                		.setParameter("cod_calle", cod_calle)
                		.setParameter("meses", meses)
                		.setParameter("anio", anio)
                		.setParameter("id_marca", id_marca)
                		.setParameter("id_diametro", id_diametro)
                		.setParameter("volumen", volumen)
                		.setParameter("id_grupo", id_grupo)
                		.setParameter("cantTemp", cantTemp);
                    
                    if (q.list() != null) {
                        lista = q.list();
                        if (cantSuma==0) {
                            plan.setCantidad(cantidad);
                            plan.setFecGeneracion(now);
                            plan.setIdTipoPlanT(Parametro.IdTipoPlanMantenimiento_PREVENTIVO.getVal());
                            session.save(plan);
                        }
                        for (TableBeanBinding_Detalle_PlanMantenimientoPreventivo detalle : lista) {
                            TbDetallePlanMantenimiento obj = new TbDetallePlanMantenimiento();
                            obj.setCriteri("");
                            obj.setEjecutado(false);
                            obj.setIdDistrito(detalle.getId_distrito());
                            obj.setIdProvincia(detalle.getId_provincia());
                            obj.setNumInscripcion(detalle.getNum_inscripcion());
                            obj.setObservacion(new Fecha(now).getFecha());
                            obj.setTbMedidor(new TbMedidor(detalle.getId_medidor()));
                            obj.setTbPlanMantenimiento(plan);                    
                            obj.setTbDetallePlanMantenimientoPK(new TbDetallePlanMantenimientoPK(plan.getNumPlanMantenimiento(), detalle.getId_medidor()));
                            session.save(obj);
                        }
                        cantSuma+=lista.size();
                        cantTemp=cantidad-cantSuma;
                    }
                }                
            }
            session.flush();
            tx.commit();
        } catch (RuntimeException e) {
            verlog.warn(e.getMessage(), e);
            if (tx != null) {
                tx.rollback();
            }
            throw e;
        }
        
        return "" + cantSuma;
    }

    @Override
    public int obtenerNumMedidorPlanMantenimientoActual(Session session, Integer idProvincia, Integer idDistrito, Integer cod_sector, Integer cod_cate, Integer cod_urba, Integer cod_calle, Integer meses, Integer anio, String id_marca, Integer id_diametro, Integer volumen, Integer id_grupo, Integer cantidad) throws RuntimeException {
        int ban = 0;
        
        String sql = """
            select count(*) 
            from sp_cmed_previo_plan_mantenimiento(
                :param01,
                :idProvincia,
                :idDistrito,
                :cod_sector,
                :cod_cate,
                :cod_urba,
                .cod_calle,
                :meses,
                :anio,
                :id_marca,
                :id_diametro,
                :volumen,
                :id_grupo,
                :cantidad)""";
        
        Query q = session.createNamedQuery(sql)
    		.setParameter("param01", 1)
    		.setParameter("idProvincia", idProvincia)
    		.setParameter("idDistrito", idDistrito)
    		.setParameter("cod_sector", cod_sector)
    		.setParameter("cod_cate", cod_cate)
    		.setParameter("cod_urba", cod_urba)
    		.setParameter("cod_calle", cod_calle)
    		.setParameter("meses", meses)
    		.setParameter("anio", anio)
    		.setParameter("id_marca", id_marca)
    		.setParameter("id_diametro", id_diametro)
    		.setParameter("volumen", volumen)
    		.setParameter("id_grupo", id_grupo)
    		.setParameter("cantidad", cantidad);
        
        if (q.uniqueResult() != null) {
            ban = Integer.parseInt(q.uniqueResult().toString());
        }
        return ban;
    }

    @Override
    public int obtenerNumMedidorPlanMantenimientoCorrectivoActual(Session session, Integer idProvincia, Integer idDistrito,
            Integer cod_cate,Integer num_anios, Boolean reclamo) throws Exception {
        int ban = 0;
        
        String sql = """
        select count(*) from sp_cmed_previo_plan_mantenimiento_correctivo(
            :idProvincia,
            :idDistrito,
            :cod_cate,
            :num_anios,
            :reclamo)""";
        
        Query<Integer> q = session.createNamedQuery(sql, Integer.class)
    		.setParameter("idProvincia", idProvincia)
    		.setParameter("idDistrito", idDistrito)
    		.setParameter("cod_cate", cod_cate)
    		.setParameter("num_anios", num_anios)
    		.setParameter("reclamo", reclamo);
        
        if (q.uniqueResult() != null) {
            ban = q.uniqueResult();
        }
        return ban;
    }

    @Override
    public String generarPlanMantenimientoCorrectivoActual(Session session, Integer[] listProvincias, Integer[] listDistritos,Integer cod_cate,Integer num_anios, Boolean reclamo,Integer cantidad) throws Exception {
        Transaction tx=null;
        List<TableBeanBinding_Detalle_PlanMantenimientoPreventivo> lista = null;
        int cantSuma=0;
        try{
            tx = session.beginTransaction();
            tx.begin();
            Date now = Calendar.getInstance().getTime();
            TbPlanMantenimiento plan = new TbPlanMantenimiento();
            if(cantidad>0){
                for(int i=0;i<listProvincias.length;i++){
                	
                    Query<TableBeanBinding_Detalle_PlanMantenimientoPreventivo> q = session.createNamedQuery("TableBeanBinding_Detalle_PlanMantenimientoCorrectivo.getDetalle", TableBeanBinding_Detalle_PlanMantenimientoPreventivo.class)
                		.setParameter("listProvincias", listProvincias[i])
                		.setParameter("listDistritos", listDistritos[i])
                		.setParameter("cod_cate", cod_cate)
                		.setParameter("num_anios", num_anios)
                		.setParameter("reclamo", reclamo);
                    
                    if (q.list() != null) {
                        lista = q.list();
                        if (cantSuma==0) {
                            plan.setCantidad(cantidad);
                            plan.setFecGeneracion(now);
                            plan.setIdTipoPlanT(Parametro.IdTipoPlanMantenimiento_CORRECTIVO.getVal());
                            session.save(plan);
                        }
                        
                        for (TableBeanBinding_Detalle_PlanMantenimientoPreventivo detalle : lista) {
                            TbDetallePlanMantenimiento obj = new TbDetallePlanMantenimiento();
                            obj.setCriteri("");
                            obj.setEjecutado(false);
                            obj.setIdDistrito(detalle.getId_distrito());
                            obj.setIdProvincia(detalle.getId_provincia());
                            obj.setNumInscripcion(detalle.getNum_inscripcion());
                            obj.setObservacion(new Fecha(now).getFecha());
                            obj.setTbMedidor(new TbMedidor(detalle.getId_medidor()));
                            obj.setTbPlanMantenimiento(plan);                    
                            obj.setTbDetallePlanMantenimientoPK(new TbDetallePlanMantenimientoPK(plan.getNumPlanMantenimiento(), detalle.getId_medidor()));
                            session.save(obj);
                        }
                        cantSuma+=lista.size();
                    }
                }
            }
            session.flush();
            tx.commit();
        }catch(RuntimeException e){
            verlog.warn(e.getMessage(), e);
            if (tx != null) {
                tx.rollback();
            }
            throw e;
        }
        return ""+cantSuma;
    }

    @Override
    public String eliminarPlanMantenimiento(Session session, TbPlanMantenimiento tbPlanMantenimiento) throws Exception {
    	
        session.doReturningWork(connection -> {
	        try {
	        	
	            Connection cn = null;
	            CallableStatement cs = null;
	        	
	            cs = cn.prepareCall("{ call sp_cmed_eliminarplanmantenimiento( ?, ?) }");
	            cs.setInt(1, tbPlanMantenimiento.getNumPlanMantenimiento());
	            cs.registerOutParameter(2, java.sql.Types.CHAR);
	            cs.execute();
	            return cs.getString(2);
	            //cs.close(); // TODO JAFETH
	        } catch (SQLException e) {
	            verlog.warn("EXCEPTION", e);
	            throw new RuntimeException(e);
	        }
        });
        
        return null;
    }

    @Override
    public List<TbDetallePlanMantenimiento> buscarDetallePlanMantenimiento(Session session, TbPlanMantenimiento tbPlanMantenimiento) throws RuntimeException {
        List<TbDetallePlanMantenimiento> lista = null;
        String sql = "select * from tb_detalle_plan_mantenimiento where tb_detalle_plan_mantenimiento.num_plan_mantenimiento = :numPlanMantenimiento";
        Query consulta = session.createNamedQuery(sql)
    		.setParameter("numPlanMantenimiento", tbPlanMantenimiento.getNumPlanMantenimiento());
        
        lista = consulta.list();
        return lista;
    }

    public TbDetallePlanMantenimientoFacadeLocal getTbDetallePlanMantenimientoFacadeLocal() {
        return tbDetallePlanMantenimientoFacadeLocal;
    }

    public void setTbDetallePlanMantenimientoFacadeLocal(TbDetallePlanMantenimientoFacadeLocal tbDetallePlanMantenimientoFacadeLocal) {
        this.tbDetallePlanMantenimientoFacadeLocal = tbDetallePlanMantenimientoFacadeLocal;
    }

    public TbPlanMantenimientoFacadeLocal getTbPlanMantenimientoFacadeLocal() {
        return tbPlanMantenimientoFacadeLocal;
    }

    public void setTbPlanMantenimientoFacadeLocal(TbPlanMantenimientoFacadeLocal tbPlanMantenimientoFacadeLocal) {
        this.tbPlanMantenimientoFacadeLocal = tbPlanMantenimientoFacadeLocal;
    }

    public DataSource getDsComercial() {
        return dsComercial;
    }

    public void setDsComercial(DataSource dsComercial) {
        this.dsComercial = dsComercial;
    }

    public DataSourceTransactionManager getTraComercial() {
        return traComercial;
    }

    public void setTraComercial(DataSourceTransactionManager traComercial) {
        this.traComercial = traComercial;
        dsComercial = traComercial.getDataSource();
    }
}
