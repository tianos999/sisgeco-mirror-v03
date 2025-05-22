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
import java.sql.CallableStatement;
import java.sql.Connection;
import java.sql.SQLException;
import java.util.Calendar;
import java.util.Date;
import java.util.List;
import javax.sql.DataSource;
import org.hibernate.Query;
import org.hibernate.Session;
import org.hibernate.Transaction;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.jdbc.datasource.DataSourceTransactionManager;
import pojo.TableBeanBinding_Detalle_PlanMantenimientoPreventivo;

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
                    Query q = session.getNamedQuery("TableBeanBinding_Detalle_PlanMantenimientoPreventivo.getDetalle").setInteger(0, 1).setInteger(1, listProvincias[i]).setInteger(2, listDistritos[i]).setInteger(3, cod_sector).setInteger(4, cod_cate).setInteger(5, cod_urba).setInteger(6, cod_calle).setInteger(7, meses).setInteger(8, anio).setString(9, id_marca).setInteger(10, id_diametro).setInteger(11, volumen).setInteger(12, id_grupo).setInteger(13, cantTemp);
                    if (q.list() != null) {
                        lista = q.list();
                        if(cantSuma==0){                            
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
        Query q = session.createSQLQuery("select count(*) from sp_cmed_previo_plan_mantenimiento(?,?,?,?,?,?,?,?,?,?,?,?,?,?)").setInteger(0, 1).setInteger(1, idProvincia).setInteger(2, idDistrito).setInteger(3, cod_sector).setInteger(4, cod_cate).setInteger(5, cod_urba).setInteger(6, cod_calle).setInteger(7, meses).setInteger(8, anio).setString(9, id_marca).setInteger(10, id_diametro).setInteger(11, volumen).setInteger(12, id_grupo).setInteger(13, cantidad);
        if (q.uniqueResult() != null) {
            ban = Integer.parseInt(q.uniqueResult().toString());
        }
        return ban;
    }

    @Override
    public int obtenerNumMedidorPlanMantenimientoCorrectivoActual(Session session, Integer idProvincia, Integer idDistrito,
            Integer cod_cate,Integer num_anios, Boolean reclamo) throws Exception {
        int ban = 0;
        Query q = session.createSQLQuery("select count(*) from sp_cmed_previo_plan_mantenimiento_correctivo(?,?,?,?,?)").setInteger(0, idProvincia).setInteger(1, idDistrito).setInteger(2, cod_cate).setInteger(3, num_anios).setBoolean(4, reclamo);
        if (q.uniqueResult() != null) {
            ban = Integer.parseInt(q.uniqueResult().toString());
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
                    Query q = session.getNamedQuery("TableBeanBinding_Detalle_PlanMantenimientoCorrectivo.getDetalle").setInteger(0, listProvincias[i]).setInteger(1, listDistritos[i]).setInteger(2, cod_cate).setInteger(3, num_anios).setBoolean(4, reclamo);
                    if (q.list() != null) {
                        lista = q.list();
                        if(cantSuma==0){                            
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
        /*try {
            cn = session.connection();
            cs = cn.prepareCall("{ call sp_cmed_generarplanmantenimientocorrectivo( ?,?,?,?,?,?,?,?,?,?,?,?,?,?) }");
            cs.setBoolean(1, reclamo);
            cs.setString(2, id_prob);
            cs.setInt(3, idProvincia);
            cs.setInt(4, idDistrito);
            cs.setString(5, obser);
            cs.setInt(6, cod_sector);
            cs.setInt(7, cod_urba);
            cs.setInt(8, cod_calle);
            cs.setInt(9, cod_subgrupo);
            cs.setInt(10, cod_cate);
            cs.setString(11, SecurityContextHolder.getContext().getAuthentication() != null ? ((UserDetails) SecurityContextHolder.getContext().getAuthentication().getPrincipal()).getUsername() : "TestPrueba");
            cs.setString(12, PropiedadesSistema.getIp());
            cs.setString(13, PropiedadesSistema.getHost());
            cs.registerOutParameter(14, java.sql.Types.VARCHAR);
            cs.execute();
            ban = cs.getString(14);
            cs.close();
        } catch (SQLException ex) {
            throw new SQLException(ex);
        } finally {
            if (cn != null && !cn.isClosed()) {
                cn.close();
            }
        }*/
    }

    @Override
    public String eliminarPlanMantenimiento(Session session, TbPlanMantenimiento tbPlanMantenimiento) throws Exception {
        String ban = "";
        Connection cn = null;
        CallableStatement cs = null;
        try {
            cn = session.connection();
            cs = cn.prepareCall("{ call sp_cmed_eliminarplanmantenimiento( ?, ?) }");
            cs.setInt(1, tbPlanMantenimiento.getNumPlanMantenimiento());
            cs.registerOutParameter(2, java.sql.Types.CHAR);
            cs.execute();
            ban = cs.getString(2);
            cs.close();
        } catch (SQLException ex) {
            throw new SQLException(ex);
        } finally {
            if (cn != null && !cn.isClosed()) {
                cn.close();
            }
        }
        return ban;
    }

    @Override
    public List<TbDetallePlanMantenimiento> buscarDetallePlanMantenimiento(Session session, TbPlanMantenimiento tbPlanMantenimiento) throws RuntimeException {
        List<TbDetallePlanMantenimiento> lista = null;
        String sql = "select * from tb_detalle_plan_mantenimiento where tb_detalle_plan_mantenimiento.num_plan_mantenimiento=? ";
        Query consulta = session.createSQLQuery(sql).setInteger(0, tbPlanMantenimiento.getNumPlanMantenimiento());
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
