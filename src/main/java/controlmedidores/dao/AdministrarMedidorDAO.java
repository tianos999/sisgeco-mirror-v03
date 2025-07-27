/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package controlmedidores.dao;

import comercial.dao.entity.TbClienteMedidorHistoricoFacadeLocal;
import comercial.dao.entity.TbDetalleClienteMedidorFacadeLocal;
import comercial.dao.entity.TbDetalleMantenimientoFacadeLocal;
import comercial.dao.entity.TbDetallePlanMantenimientoFacadeLocal;
import comercial.dao.entity.TbLugarContrastacionFacadeLocal;
import comercial.dao.entity.TbMantenimientoFacadeLocal;
import comercial.dao.entity.TbMedidorFacadeLocal;
import comercial.dao.entity.TbMedidoresInoperativosFacadeLocal;
import comercial.dao.entity.TbMovimientoMedidorFacadeLocal;
import comercial.dao.entity.TbPrecintoFacadeLocal;
import comercial.dao.entity.TbPruebaContrastacionFacadeLocal;
import comercial.entity.TbClienteMedidorHistorico;
import comercial.entity.TbDetalleClienteMedidorHistorico;
import comercial.entity.TbDetalleMantenimiento;
import comercial.entity.TbLugarContrastacion;
import comercial.entity.TbMantenimiento;
import comercial.entity.TbMedidor;
import comercial.entity.TbMedidorEnvioLaboratorio;
import comercial.entity.TbMedidoresInoperativos;
import comercial.entity.TbMovimientoMedidor;
import comercial.entity.TbPrecinto;
import comercial.entity.TbPruebaContrastacion;
import comercial.entity.TbVerificacionInicial;
import helper.PropiedadesSistema;
import java.sql.CallableStatement;
import java.sql.Connection;
import java.sql.SQLException;
import java.util.Calendar;
import java.util.Date;
import java.util.List;
import javax.sql.DataSource;
import org.hibernate.Session;
import org.hibernate.transform.Transformers;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.datasource.DataSourceTransactionManager;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Repository;
import pojo.BeanGestionMedidores;
import seguridad.servicios.ServicioUsuario;
import to.TO_VerificacionMedidor;

/**
 *
 * 
 */
@Repository
public class AdministrarMedidorDAO implements AdministrarMedidorDAOLocal {
    @Autowired
    private ServicioUsuario servicioUsuario;
    private static Logger verlog = LoggerFactory.getLogger(AdministrarMedidorDAO.class);

    @Override
    public void registrarMedidor(Session session, TbMedidor tbMedidor) throws Exception {
        tbMedidorFacadeLocal.create(session, tbMedidor);
    }

    @Override
    public void actualizarMedidor(Session session, TbMedidor tbMedidor) throws Exception {
        tbMedidorFacadeLocal.edit(session, tbMedidor);
    }

    @Override
    public void eliminarMedidor(Session session, TbMedidor tbMedidor) throws Exception {
        tbMedidorFacadeLocal.remove(session, tbMedidor);
    }

    @Override
    public int buscarNumMedidor(Session session) throws Exception {
        return tbMedidorFacadeLocal.count(session);
    }

    @Override
    public TbMedidor buscarMedidor(Session session, String idMedidor) throws RuntimeException {
        return tbMedidorFacadeLocal.find(session, idMedidor);
    }
    
    @Override
    public boolean esMedidorRobado(Session s, String codMedidor) throws Exception{
        return tbMedidorFacadeLocal.esMedidorRobado(s, codMedidor);
    }

    //Movimiento del Medidor
    @Override
    public void registrarMovimientoMedidor(Session session, TbMovimientoMedidor tbMovimientoMedidor) throws Exception {
        tbMovimientoMedidorFacadeLocal.create(session, tbMovimientoMedidor);

    }

    @Override
    public void actualizarMovimientoMedidor(Session session, TbMovimientoMedidor tbMovimientoMedidor) throws Exception {
        tbMovimientoMedidorFacadeLocal.edit(session, tbMovimientoMedidor);
    }

    @Override
    public void eliminarMovimientoMedidor(Session session, TbMovimientoMedidor tbMovimientoMedidor) throws Exception {
        tbMovimientoMedidorFacadeLocal.remove(session, tbMovimientoMedidor);
    }

    @Override
    public String eliminarMovimientoMedidor_sp(Session session, TbMovimientoMedidor tbMovimientoMedidor) throws Exception {
        String ban = "";
        Connection cn = null;
        CallableStatement cs = null;
        try {
            cn = this.dsComercial.getConnection();
            cs = cn.prepareCall("{ call sp_cmed_eliminarmovimientomedidor( ?,?,?,?,?) }");
            cs.setInt(1, tbMovimientoMedidor.getNumMovimiento());
            cs.setString(2, SecurityContextHolder.getContext().getAuthentication() != null ? ((UserDetails) SecurityContextHolder.getContext().getAuthentication().getPrincipal()).getUsername() : "TestPrueba");
            cs.setString(3, PropiedadesSistema.getIp());
            cs.setString(4, PropiedadesSistema.getHost());
            cs.registerOutParameter(5, java.sql.Types.VARCHAR);
            cs.execute();
            ban = cs.getString(5);
            cs.close();
        } catch (SQLException ex) {
            throw new Exception(ex);
        } finally {
            if (cn != null && !cn.isClosed()) {
                cn.close();
            }
        }
        return ban;
    }

    @Override
    public int buscarNumMovimientoMedidor(Session session) throws Exception {
        return tbMovimientoMedidorFacadeLocal.count(session);
    }

    @Override
    public TbMovimientoMedidor buscarMovimientoMedidor(Session session, Integer id) throws Exception {
        TbMovimientoMedidor tbMovimientoMedidor = null;
        try {
        	
        	String hql = """
    			FROM TbMovimientoMedidor 
    			WHERE numMovimiento = :numMovimiento""";
        	
            tbMovimientoMedidor = (TbMovimientoMedidor) session.createNamedQuery(hql, TbMovimientoMedidor.class)
        		.setParameter("numMovimiento", id)
        		.uniqueResult();
        } catch (Exception r) {
            throw r;
        }
        return tbMovimientoMedidor;
    }

    @Override
    public List<TbMantenimiento> buscarMantenimientosDesdeMovimientos(Session session, Integer numMovimiento) throws Exception {
        List<TbMantenimiento> listMantenimiento = null;

    	String hql = """
			FROM TbMantenimiento 
			WHERE tbMovimientoMedidor.numMovimiento = :numMovimiento
		""";
        
        listMantenimiento = session.createNamedQuery(hql, TbMantenimiento.class)
    		.setParameter("tbMovimientoMedidor.numMovimiento", numMovimiento)
    		.list();

        return listMantenimiento;
    }

    @Override
    public List<TbPruebaContrastacion> buscarPruebasContrastacionDesdeMovimientos(Session session, Integer numMovimiento) throws Exception {
        List<TbPruebaContrastacion> listaPruebaContrastacions = null;
        try {
        	
        	String hql = """
				FROM TbPruebaContrastacion 
				WHERE tbMovimientoMedidor.numMovimiento = :tbMovimientoMedidor.numMovimiento
			""";
        	
            listaPruebaContrastacions = session.createNamedQuery(hql, TbPruebaContrastacion.class)
        		.setParameter("tbMovimientoMedidor.numMovimiento", numMovimiento)
        		.list();
            
        } catch (Exception r) {
            throw r;
        }
        return listaPruebaContrastacions;
    }

    @Override
    public void registrarPrecinto(Session session, TbPrecinto precinto) throws Exception {
        tbPrecintoFacadeLocal.create(session, precinto);
    }

    @Override
    public void actualizarPrecinto(Session session, TbPrecinto precinto) throws Exception {
        tbPrecintoFacadeLocal.edit(session, precinto);
    }

    @Override
    public void eliminarPrecinto(Session session, TbPrecinto precinto) throws Exception {
        tbPrecintoFacadeLocal.remove(session, precinto);
    }

    @Override
    public TbPrecinto buscarPrecintoMedidor(Session session, Object id) throws Exception {
        return tbPrecintoFacadeLocal.find(session, id);
    }
    //Lugar de Prueba de Contrastacion

    @Override
    public void registrarLugarContrastacion(Session session, TbLugarContrastacion tbLugarContrastacion) throws Exception {
        tbLugarContrastacionFacadeLocal.create(session, tbLugarContrastacion);
    }

    @Override
    public void actualizarLugarContrastacion(Session session, TbLugarContrastacion tbLugarContrastacion) throws Exception {
        tbLugarContrastacionFacadeLocal.edit(session, tbLugarContrastacion);
    }

    @Override
    public void eliminarLugarContrastacion(Session session, TbLugarContrastacion tbLugarContrastacion) throws Exception {
        tbLugarContrastacionFacadeLocal.remove(session, tbLugarContrastacion);
    }

    @Override
    public TbLugarContrastacion buscarLugarContrastacion(Session session, Object id) throws Exception {
        return tbLugarContrastacionFacadeLocal.find(session, id);
    }
    //Prueba de Contrastacion del Medidor

    @Override
    public void registrarTbPruebaContrastacion(Session session, TbPruebaContrastacion tbPruebaContrastacion) throws Exception {
        tbPruebaContrastacionFacadeLocal.create(session, tbPruebaContrastacion);
    }

    @Override
    public String actualizarUltimaFechaContrastacion(Session session, TbPruebaContrastacion tbPruebaContrastacion) throws Exception {
        
    	session.doReturningWork(connection -> {
    	    try {
    	    	
    	        Connection cn = null;
    	        CallableStatement cs = null;
    	    	
                cs = cn.prepareCall("{ call sp_cmed_insertar_prueba_contrastacion( ?,?,?,?,?) }");
                cs.setString(1, tbPruebaContrastacion.getIdMedidor());
                cs.setString(2, SecurityContextHolder.getContext().getAuthentication() != null ? ((UserDetails) SecurityContextHolder.getContext().getAuthentication().getPrincipal()).getUsername() : "TestPrueba");
                cs.setString(3, PropiedadesSistema.getIp());
                cs.setString(4, PropiedadesSistema.getHost());
                cs.registerOutParameter(5, java.sql.Types.VARCHAR);
                cs.execute();
                return cs.getString(5);
    	        //cs.close(); // TODO JAFETH
    	    } catch (SQLException e) {
    	        verlog.warn("EXCEPTION", e);
    	        throw new RuntimeException(e);
    	    }
    	});

    	return null;
    }

    @Override
    public String actualizarUltimoMovimiento(Session session, TbMovimientoMedidor tbMovimientoMedidor) throws Exception {
        session.doReturningWork(connection -> {
	        try {
	        	
	            Connection cn = null;
	            CallableStatement cs = null;
	        	
	            cs = cn.prepareCall("{ call sp_cmed_insertar_movimiento( ?,?,?,?,?) }");
	            cs.setString(1, tbMovimientoMedidor.getTbMedidor().getIdMedidor());
	            cs.setString(2, SecurityContextHolder.getContext().getAuthentication() != null ? ((UserDetails) SecurityContextHolder.getContext().getAuthentication().getPrincipal()).getUsername() : "TestPrueba");
	            cs.setString(3, PropiedadesSistema.getIp());
	            cs.setString(4, PropiedadesSistema.getHost());
	            cs.registerOutParameter(5, java.sql.Types.VARCHAR);
	            cs.execute();
	            return cs.getString(5);
	            //cs.close(); // TODO JAFETH
	        } catch (SQLException e) {
	            verlog.warn("EXCEPTION", e);
	            throw new RuntimeException(e);
	        }
        });
        
        return null;
    }

    @Override
    public void actualizarTbPruebaContrastacion(Session session, TbPruebaContrastacion tbPruebaContrastacion) throws Exception {
        tbPruebaContrastacionFacadeLocal.edit(session, tbPruebaContrastacion);
    }

    @Override
    public void eliminarTbPruebaContrastacion(Session session, TbPruebaContrastacion tbPruebaContrastacion) throws Exception {
        tbPruebaContrastacionFacadeLocal.remove(session, tbPruebaContrastacion);
    }

    @Override
    public int buscarNumTbPruebaContrastacion(Session session) throws Exception {
        return tbPruebaContrastacionFacadeLocal.count(session);
    }

    @Override
    public TbPruebaContrastacion buscarTbPruebaContrastacion(Session session, int id) throws Exception {
        return tbPruebaContrastacionFacadeLocal.buscaTbPruebaContrastacion_E(session, id);
    }
    //Detalle Cliente Medidor

    @Override
    public void registrarTbDetalleClienteMedidor(Session session, TbDetalleClienteMedidorHistorico tbDetalleClienteMedidor) throws Exception {
        tbDetalleClienteMedidorFacadeLocal.create(session, tbDetalleClienteMedidor);
    }

    @Override
    public String registrarTbDetalleClienteMedidor_sp(Session session, TbDetalleClienteMedidorHistorico tbDetalleClienteMedidor) throws Exception {
    	
        session.doReturningWork(connection -> {
	        try {
	        	
	            Connection cn = null;
	            CallableStatement cs = null;
	        	
	            cs = cn.prepareCall("{ call sp_cmed_insertar_historico_cliente_medidor_1( ?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?) }");
	            cs.setString(1, tbDetalleClienteMedidor.getIdMedidor());
	            cs.setLong(2, tbDetalleClienteMedidor.getNumInscripcion());
	            cs.setString(3, tbDetalleClienteMedidor.getFechaInstalacion().toString());
	            cs.setDouble(4, tbDetalleClienteMedidor.getLecturaInicial());
	            cs.setString(5, tbDetalleClienteMedidor.getIdMotivoT());
	            cs.setInt(6, tbDetalleClienteMedidor.getIdDistrito());
	            cs.setInt(7, tbDetalleClienteMedidor.getIdProvincia());
	            cs.setString(8, tbDetalleClienteMedidor.getIdUbicacionMedidorT());
	            cs.setString(9, tbDetalleClienteMedidor.getIdTipoMovT());
	            cs.setBoolean(10, tbDetalleClienteMedidor.getFlagDefinitivo());
	            cs.setString(11, tbDetalleClienteMedidor.getUsuario());
	            cs.setInt(12, tbDetalleClienteMedidor.getRutaLectura());
	            cs.setBoolean(13, tbDetalleClienteMedidor.getFlagPunteroGirando());
	            cs.setBoolean(14, tbDetalleClienteMedidor.getFlagPrecintoSeguridad());
	            cs.setBoolean(15, tbDetalleClienteMedidor.getFlagVisorImposibilidadLectura());
	            cs.setString(16, tbDetalleClienteMedidor.getIdTipoCajaT());
	            cs.setString(17, tbDetalleClienteMedidor.getIdEstadoCajaMedidorT());
	            cs.setString(18, tbDetalleClienteMedidor.getObservaciones());
	            cs.setString(19, SecurityContextHolder.getContext().getAuthentication() != null ? ((UserDetails) SecurityContextHolder.getContext().getAuthentication().getPrincipal()).getUsername() : "TestPrueba");
	            cs.setString(20, PropiedadesSistema.getIp());
	            cs.setString(21, PropiedadesSistema.getHost());
	            cs.registerOutParameter(22, java.sql.Types.VARCHAR);
	            cs.execute();
	            return cs.getString(22);
	            
	            //cs.close(); // TODO JAFETH
	        } catch (SQLException e) {
	            verlog.warn("EXCEPTION", e);
	            throw new RuntimeException(e);
	        }
        });
        
        return null;
    }

    @Override
    public String actualizarTbDetalleClienteMedidor_sp(Session session, TbDetalleClienteMedidorHistorico tbDetalleClienteMedidor) throws Exception {
        String ban = "";
        Connection cn = null;
        CallableStatement cs = null;
        if (tbDetalleClienteMedidor != null) {
            try {

                java.sql.Date fsql = null;
                try {
                    fsql = new java.sql.Date(tbDetalleClienteMedidor.getFechaInstalacion().getTime());
                } catch (NumberFormatException numberFormatException) {
                } catch (Exception ed) {
                }
                cn = this.dsComercial.getConnection();
                cs = cn.prepareCall("{ call sp_cmed_actualizar_historico_cliente_medidor( ?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?) }");
                cs.setInt(1, tbDetalleClienteMedidor.getNumDetalle());
                cs.setString(2, tbDetalleClienteMedidor.getIdMedidor());
                cs.setLong(3, tbDetalleClienteMedidor.getNumInscripcion());
                cs.setString(4, fsql.toString());
                cs.setInt(5, tbDetalleClienteMedidor.getLecturaInicial());
                cs.setString(6, tbDetalleClienteMedidor.getIdMotivoT());
                cs.setInt(7, tbDetalleClienteMedidor.getIdDistrito());
                cs.setInt(8, tbDetalleClienteMedidor.getIdProvincia());
                cs.setString(9, tbDetalleClienteMedidor.getIdUbicacionMedidorT());
                cs.setString(10, tbDetalleClienteMedidor.getIdTipoMovT());
                cs.setBoolean(11, tbDetalleClienteMedidor.getFlagDefinitivo());
                cs.setString(12, tbDetalleClienteMedidor.getUsuario());
                cs.setInt(13, tbDetalleClienteMedidor.getRutaLectura());
                cs.setString(14, SecurityContextHolder.getContext().getAuthentication() != null ? ((UserDetails) SecurityContextHolder.getContext().getAuthentication().getPrincipal()).getUsername() : "TestPrueba");
                cs.setString(15, PropiedadesSistema.getIp());
                cs.setString(16, PropiedadesSistema.getHost());
                cs.registerOutParameter(17, java.sql.Types.VARCHAR);
                cs.execute();
                ban = cs.getString(17);
                cs.close();
            } catch (SQLException ex) {
                try {
                    throw new Exception(ex);
                } catch (Exception ex1) {
                    verlog.warn(ex.toString(), ex1);
                }
            } finally {
                if (cn != null && !cn.isClosed()) {
                    cn.close();
                }
            }
        }
        return ban;
    }

    @Override
    public String actualizarDatosClienteMedidor(Session session, TbDetalleClienteMedidorHistorico tbDetalleClienteMedidor) throws Exception {
        
    	session.doReturningWork(connection -> {
    	    try {
    	    	
    	        Connection cn = null;
    	        CallableStatement cs = null;
    	    	
                if (tbDetalleClienteMedidor == null) {
                	return null;
                }
    	        
                cs = cn.prepareCall("{ call sp_cmed_insertar_historico_cliente_medidor( ?,?,?,?,?,?) }");
                cs.setString(1, tbDetalleClienteMedidor.getIdMedidor());

                cs.setInt(2, tbDetalleClienteMedidor.getIdProvincia());

                cs.setString(3, SecurityContextHolder.getContext().getAuthentication() != null ? ((UserDetails) SecurityContextHolder.getContext().getAuthentication().getPrincipal()).getUsername() : "TestPrueba");
                cs.setString(4, PropiedadesSistema.getIp());
                cs.setString(5, PropiedadesSistema.getHost());
                cs.registerOutParameter(6, java.sql.Types.VARCHAR);
                cs.execute();
                return cs.getString(6);
    	        
    	        //cs.close(); // TODO JAFETH
    	    } catch (SQLException e) {
    	        verlog.warn("EXCEPTION", e);
    	        throw new RuntimeException(e);
    	    }
    	});

    	return null;
    	
    	
    }

    @Override
    public void actualizarTbDetalleClienteMedidor(Session session, TbDetalleClienteMedidorHistorico tbDetalleClienteMedidor) throws Exception {
        tbDetalleClienteMedidorFacadeLocal.edit(session, tbDetalleClienteMedidor);
    }

    @Override
    public void eliminarTbDetalleClienteMedidor(Session session, TbDetalleClienteMedidorHistorico tbDetalleClienteMedidor) throws Exception {
        tbDetalleClienteMedidorFacadeLocal.remove(session, tbDetalleClienteMedidor);
    }

    @Override
    public int buscarNumTbDetalleClienteMedidor(Session session) throws Exception {
        return tbDetalleClienteMedidorFacadeLocal.count(session);
    }

    @Override
    public String llenarTablaMedidorCategoria(Session session, TbDetalleClienteMedidorHistorico tbDetalleClienteMedidor) throws Exception {
        String ban = "";
        Connection cn = null;
        CallableStatement cs = null;
        if (tbDetalleClienteMedidor != null) {
            try {
                cn = this.dsComercial.getConnection();
                cs = cn.prepareCall("{ call sp_LlenaTablaMedidorCategoria( ?,?,?,?,?,?) }");
                cs.setString(1, tbDetalleClienteMedidor.getIdMedidor());
                cs.setInt(2, tbDetalleClienteMedidor.getIdProvincia());
                cs.setString(3, SecurityContextHolder.getContext().getAuthentication() != null ? ((UserDetails) SecurityContextHolder.getContext().getAuthentication().getPrincipal()).getUsername() : "TestPrueba");
                cs.setString(4, PropiedadesSistema.getIp());
                cs.setString(5, PropiedadesSistema.getHost());
                cs.registerOutParameter(6, java.sql.Types.VARCHAR);
                cs.execute();
                ban = cs.getString(6);
                cs.close();
            } catch (SQLException ex) {
                throw new Exception(ex);
            } finally {
                if (cn != null && !cn.isClosed()) {
                    cn.close();
                }
            }
        }
        return ban;
    }

    @Override
    public TbDetalleClienteMedidorHistorico buscarTbDetalleClienteMedidor(Session session, Object id) throws Exception {
        return tbDetalleClienteMedidorFacadeLocal.find(session, id);
    }
    //Mantenimiento

    @Override
    public void registrarMantenimiento(Session session, TbMantenimiento tbMantenimiento) throws Exception {
        tbMantenimientoFacadeLocal.create(session, tbMantenimiento);
    }

    @Override
    public void actualizarMantenimiento(Session session, TbMantenimiento tbMantenimiento) throws Exception {
        tbMantenimientoFacadeLocal.edit(session, tbMantenimiento);
    }

    @Override
    public void eliminarMantenimiento(Session session, TbMantenimiento tbMantenimiento) throws Exception {
        tbMantenimientoFacadeLocal.remove(session, tbMantenimiento);
    }

    @Override
    public TbMantenimiento buscarMantenimiento(Session session, Object id) throws Exception {
        return tbMantenimientoFacadeLocal.find(session, id);
    }

    //Detalle Mantenimiento
    @Override
    public void registrarDetalleMantenimiento(Session session, TbDetalleMantenimiento tbDetalleMantenimiento) throws Exception {
        tbDetalleMantenimientoFacadeLocal.create(session, tbDetalleMantenimiento);
    }

    @Override
    public void actualizarDetalleMantenimiento(Session session, TbDetalleMantenimiento tbDetalleMantenimiento) throws Exception {
        tbDetalleMantenimientoFacadeLocal.edit(session, tbDetalleMantenimiento);
    }

    @Override
    public void eliminarDetalleMantenimiento(Session session, TbDetalleMantenimiento tbDetalleMantenimiento) throws Exception {
        tbDetalleMantenimientoFacadeLocal.remove(session, tbDetalleMantenimiento);
    }

    @Override
    public void eliminarTbClienteMedidorHistorico(Session session, TbClienteMedidorHistorico tbClienteMedidorHistorico) throws Exception {
        tbClienteMedidorHistoricoFacadeLocal.remove(session, tbClienteMedidorHistorico);
    }

    @Override
    public TbDetalleMantenimiento buscarDetalleMantenimiento(Session session, Object id) throws Exception {
        return tbDetalleMantenimientoFacadeLocal.find(session, id);
    }

    @Override
    public void registrarMedidorInoperativo(Session session, TbMedidoresInoperativos tbMedidoresInoperativos) throws Exception {
        tbMedidoresInoperativosFacadeLocal.create(session, tbMedidoresInoperativos);

    }

    @Override
    public void actualizarMedidorInoperativo(Session session, TbMedidoresInoperativos tbMedidoresInoperativos) throws Exception {
        tbMedidoresInoperativosFacadeLocal.edit(session, tbMedidoresInoperativos);
    }

    @Override
    public void eliminarMedidorInoperativo(Session session, TbMedidoresInoperativos tbMedidoresInoperativos) throws Exception {
        tbMedidoresInoperativosFacadeLocal.remove(session, tbMedidoresInoperativos);
    }

    @Override
    public TbMedidoresInoperativos buscarMedidorInoperativo(Session session, String idMedidor) throws RuntimeException {
        TbMedidoresInoperativos tbMedidoresIno = null;
        
        String hql = """
			FROM TbMedidoresInoperativos
			WHERE tbMedidor.idMedidor = :tbMedidor.idMedidor
		""";
        
        tbMedidoresIno = (TbMedidoresInoperativos) session.createNamedQuery(hql, TbMedidoresInoperativos.class)
    		.setParameter("tbMedidor.idMedidor", idMedidor)
    		.uniqueResult();
        
        return tbMedidoresIno;
    }

    @Override
    public int is_Medidor_en_PlanPreventivo_SinEjecutar(Session session, String cod_medidor) throws Exception {
        return tbMedidorFacadeLocal.is_Medidor_en_PlanPreventivo_SinEjecutar(session, cod_medidor);
    }

    @Override
    public Long buscarSuministroAsignado(Session session, String id_medidor) throws Exception {
        return tbMedidorFacadeLocal.buscarSuministroAsignado(session, id_medidor);
    }

    @Override
    public void actualizarEjecucion_DetallePlan(Session s, int num_plan, String cod_medidor, int num_movimiento) throws Exception {
        tbDetallePlanMantenimientoFacadeLocal.actualizarEjecucion_DetallePlan(s, num_plan, cod_medidor, num_movimiento);
    }
    
    @Override
    public TbMedidorEnvioLaboratorio obtenerTbMedidorEnvioLaboratorioByCodMedidor(Session s, String id_medidor)throws Exception{
        TbMedidorEnvioLaboratorio tbMedidorEnvioLaboratorio = null;
        tbMedidorEnvioLaboratorio = (TbMedidorEnvioLaboratorio)s.getNamedQuery("TbMedidorEnvioLaboratorio.findUltEnvioByTbMedidor")
			.setParameter("idMedidor", id_medidor)
			.setMaxResults(1)
			.uniqueResult();
        
        return tbMedidorEnvioLaboratorio;
    }
    
    @Override
    public String obtenerMedidorAsignadoSuministro(Session s, Long numInscripcion)throws Exception{
        Object objectMedidorAsignado = null;
        String numMedidorAsignado = null;
        objectMedidorAsignado = s.createNamedQuery("select * from sp_cmed_buscarmedidorasignado_num_inscripcion(:numInscripcion)")
    		.setParameter("numInscripcion", numInscripcion)
    		.uniqueResult();
        
        if(objectMedidorAsignado!=null) numMedidorAsignado = objectMedidorAsignado.toString();
        return numMedidorAsignado;
    }
    
    @Override
    public List<BeanGestionMedidores> obtenerResumenGestionMedidores(Session s, Integer idProvincia, Integer idDistrito, Integer idSector) throws Exception {
        return s.createNamedQuery("select * from sp_cmed_gestion_medidores(:idProv,:idDist,:idSect)")
    		.setParameter("idProv", idProvincia)
    		.setParameter("idDist", idDistrito)
    		.setParameter("idSect", idSector)
            .setResultTransformer(Transformers.aliasToBean(BeanGestionMedidores.class))
            .list();
    }
    
    @Override
    public TbClienteMedidorHistorico obtenerUltimoDetalleClienteMedidor(Session s, Long numInscripcion) throws Exception {
        
    	String hql = """
			FROM TbClienteMedidorHistorico 
			where tbSuministro.numInscripcion = :numInscripcion 
			order by numDetalle desc
			""";
    	
    	return (TbClienteMedidorHistorico)s.createQuery(hql)
    		.setParameter("numInscripcion", numInscripcion)
    		.setMaxResults(1)
    		.uniqueResult();
    }
    //*****************************************************************************************
    public TbDetalleClienteMedidorFacadeLocal buscarTbDetalleClienteMedidorFacadeLocal() throws Exception {
        return tbDetalleClienteMedidorFacadeLocal;
    }

    public void setTbDetalleClienteMedidorFacadeLocal(TbDetalleClienteMedidorFacadeLocal tbDetalleClienteMedidorFacadeLocal) throws Exception {
        this.tbDetalleClienteMedidorFacadeLocal = tbDetalleClienteMedidorFacadeLocal;
    }

    public TbDetalleMantenimientoFacadeLocal buscarTbDetalleMantenimientoFacadeLocal() throws Exception {
        return tbDetalleMantenimientoFacadeLocal;
    }

    public void setTbDetalleMantenimientoFacadeLocal(TbDetalleMantenimientoFacadeLocal tbDetalleMantenimientoFacadeLocal) throws Exception {
        this.tbDetalleMantenimientoFacadeLocal = tbDetalleMantenimientoFacadeLocal;
    }

    public TbLugarContrastacionFacadeLocal buscarTbLugarContrastacionFacadeLocal() throws Exception {
        return tbLugarContrastacionFacadeLocal;
    }

    public void setTbLugarContrastacionFacadeLocal(TbLugarContrastacionFacadeLocal tbLugarContrastacionFacadeLocal) throws Exception {
        this.tbLugarContrastacionFacadeLocal = tbLugarContrastacionFacadeLocal;
    }

    public TbMantenimientoFacadeLocal buscarTbMantenimientoFacadeLocal() throws Exception {
        return tbMantenimientoFacadeLocal;
    }

    public void setTbMantenimientoFacadeLocal(TbMantenimientoFacadeLocal tbMantenimientoFacadeLocal) throws Exception {
        this.tbMantenimientoFacadeLocal = tbMantenimientoFacadeLocal;
    }

    public TbMedidorFacadeLocal buscarTbMedidorFacadeLocal() throws Exception {
        return tbMedidorFacadeLocal;
    }

    public void setTbMedidorFacadeLocal(TbMedidorFacadeLocal tbMedidorFacadeLocal) throws Exception {
        this.tbMedidorFacadeLocal = tbMedidorFacadeLocal;
    }

    public TbMedidoresInoperativosFacadeLocal buscarTbMedidoresInoperativosFacadeLocal() throws Exception {
        return tbMedidoresInoperativosFacadeLocal;
    }

    public void setTbMedidoresInoperativosFacadeLocal(TbMedidoresInoperativosFacadeLocal tbMedidoresInoperativosFacadeLocal) throws Exception {
        this.tbMedidoresInoperativosFacadeLocal = tbMedidoresInoperativosFacadeLocal;
    }

    public TbMovimientoMedidorFacadeLocal buscarTbMovimientoMedidorFacadeLocal() throws Exception {
        return tbMovimientoMedidorFacadeLocal;
    }

    public void setTbMovimientoMedidorFacadeLocal(TbMovimientoMedidorFacadeLocal tbMovimientoMedidorFacadeLocal) throws Exception {
        this.tbMovimientoMedidorFacadeLocal = tbMovimientoMedidorFacadeLocal;
    }

    public TbPrecintoFacadeLocal buscarTbPrecintoFacadeLocal() throws Exception {
        return tbPrecintoFacadeLocal;
    }

    public void setTbPrecintoFacadeLocal(TbPrecintoFacadeLocal tbPrecintoFacadeLocal) throws Exception {
        this.tbPrecintoFacadeLocal = tbPrecintoFacadeLocal;
    }

    public TbPruebaContrastacionFacadeLocal buscarTbPruebaContrastacionFacadeLocal() throws Exception {
        return tbPruebaContrastacionFacadeLocal;
    }

    public void setTbPruebaContrastacionFacadeLocal(TbPruebaContrastacionFacadeLocal tbPruebaContrastacionFacadeLocal) throws Exception {
        this.tbPruebaContrastacionFacadeLocal = tbPruebaContrastacionFacadeLocal;
    }

    public TbClienteMedidorHistoricoFacadeLocal buscarTbClienteMedidorHistoricoFacadeLocal() {
        return tbClienteMedidorHistoricoFacadeLocal;
    }

    public void setTbClienteMedidorHistoricoFacadeLocal(TbClienteMedidorHistoricoFacadeLocal tbClienteMedidorHistoricoFacadeLocal) {
        this.tbClienteMedidorHistoricoFacadeLocal = tbClienteMedidorHistoricoFacadeLocal;
    }

    public TbDetallePlanMantenimientoFacadeLocal getTbDetallePlanMantenimientoFacadeLocal() {
        return tbDetallePlanMantenimientoFacadeLocal;
    }

    public void setTbDetallePlanMantenimientoFacadeLocal(TbDetallePlanMantenimientoFacadeLocal tbDetallePlanMantenimientoFacadeLocal) {
        this.tbDetallePlanMantenimientoFacadeLocal = tbDetallePlanMantenimientoFacadeLocal;
    }
    TbMedidoresInoperativosFacadeLocal tbMedidoresInoperativosFacadeLocal;
    TbMedidorFacadeLocal tbMedidorFacadeLocal;
    TbMovimientoMedidorFacadeLocal tbMovimientoMedidorFacadeLocal;
    TbLugarContrastacionFacadeLocal tbLugarContrastacionFacadeLocal;
    TbPruebaContrastacionFacadeLocal tbPruebaContrastacionFacadeLocal;
    TbPrecintoFacadeLocal tbPrecintoFacadeLocal;
    TbMantenimientoFacadeLocal tbMantenimientoFacadeLocal;
    TbDetalleMantenimientoFacadeLocal tbDetalleMantenimientoFacadeLocal;
    TbDetalleClienteMedidorFacadeLocal tbDetalleClienteMedidorFacadeLocal;
    TbClienteMedidorHistoricoFacadeLocal tbClienteMedidorHistoricoFacadeLocal;
    TbDetallePlanMantenimientoFacadeLocal tbDetallePlanMantenimientoFacadeLocal;
    //@PersistenceUnit(unitName="ControlMedidores-pu")    
    //@Resource(nam"jdbc/ControlMedidores")
    DataSource dsComercial;
    DataSourceTransactionManager traComercial;

    public DataSource buscarDsComercial() {
        return dsComercial;
    }

    public void setDsComercial(DataSource dsComercial) {
        this.dsComercial = dsComercial;
    }

    public DataSourceTransactionManager buscarTraComercial() {
        return traComercial;
    }

    public void setTraComercial(DataSourceTransactionManager traComercial) {
        this.traComercial = traComercial;
        dsComercial = traComercial.getDataSource();
    }
    
    @Override
    public TO_VerificacionMedidor buscarVerificacionInicial(Session session, String idMedidor) throws RuntimeException {
        TO_VerificacionMedidor toVerificacionMedidor = null;
        
        String hql = """
			FROM TbVerificacionInicial 
			WHERE idMedidor = :idMedidor
		""";
        
        TbVerificacionInicial tbVerificacionMedidor = (TbVerificacionInicial) session.createNamedQuery(hql, TbVerificacionInicial.class)
    		.setParameter("idMedidor", idMedidor)
            .uniqueResult();
        
        if (tbVerificacionMedidor != null) {
            System.out.println("|||||||||||||||||||ssssssss||||||||||||||||");
            toVerificacionMedidor = new TO_VerificacionMedidor();
            toVerificacionMedidor.setIdCorrVerificacionInicial(tbVerificacionMedidor.getIdCorrVerificacionInicial());
            toVerificacionMedidor.setIdMedidor(tbVerificacionMedidor.getIdMedidor());
            toVerificacionMedidor.setCodigoRegistro(tbVerificacionMedidor.getCodigoRegistro());
            toVerificacionMedidor.setIdTipoCertificadoAprobacionT(tbVerificacionMedidor.getIdTipoCertificadoAprobacionT());
            toVerificacionMedidor.setNumCertificado(tbVerificacionMedidor.getNumCertificado());
            toVerificacionMedidor.setRazonSocial(tbVerificacionMedidor.getRazonSocial());
            System.out.println("tbVerificacionMedidor.getFechaEmision() = " + tbVerificacionMedidor.getFechaEmision());
            toVerificacionMedidor.setFechaEmision(tbVerificacionMedidor.getFechaEmision());
            toVerificacionMedidor.setDireccion(tbVerificacionMedidor.getDireccion());
            toVerificacionMedidor.setNumExpediente(tbVerificacionMedidor.getNumExpediente());
            toVerificacionMedidor.setLugarInspeccion(tbVerificacionMedidor.getLugarInspeccion());
            toVerificacionMedidor.setNmpResultado(tbVerificacionMedidor.getNmpResultado());
//            toVerificacionMedidor.setFechaEnsayoPresionEstatica(tbVerificacionMedidor.getFechaEnsayoPresionEstatica());
            toVerificacionMedidor.setPresionEnsayoPresionEstatica(tbVerificacionMedidor.getPresionEnsayoPresionEstatica());
            toVerificacionMedidor.setTiempoEnsayoPresionEstatica(tbVerificacionMedidor.getTiempoEnsayoPresionEstatica());
            toVerificacionMedidor.setResultadoEnsayoPresionEstatica(tbVerificacionMedidor.getResultadoEnsayoPresionEstatica());
            toVerificacionMedidor.setRequisitoEnsayoPresionEstatica(tbVerificacionMedidor.getRequisitoEnsayoPresionEstatica());
            toVerificacionMedidor.setConclusionEnsayoPresionEstatica(tbVerificacionMedidor.getConclusionEnsayoPresionEstatica());
//            toVerificacionMedidor.setFechaEnsayoErroresIndicacion(tbVerificacionMedidor.getFechaEnsayoErroresIndicacion());
            toVerificacionMedidor.setCaudalEnsayo1ErroresIndicacion(tbVerificacionMedidor.getCaudalEnsayo1ErroresIndicacion());
            toVerificacionMedidor.setPresionEntrada1ErroresIndicacion(tbVerificacionMedidor.getPresionEntrada1ErroresIndicacion());
            toVerificacionMedidor.setPresionSalida1ErroresIndicacion(tbVerificacionMedidor.getPresionSalida1ErroresIndicacion());
            toVerificacionMedidor.setTemperaturaAgua1ErroresIndicacion(tbVerificacionMedidor.getTemperaturaAgua1ErroresIndicacion());
            toVerificacionMedidor.setVolumenPrueba1ErroresIndicacion(tbVerificacionMedidor.getVolumenPrueba1ErroresIndicacion());
            toVerificacionMedidor.setError1ErroresIndicacion(tbVerificacionMedidor.getError1ErroresIndicacion());
            toVerificacionMedidor.setRequisito1ErroresIndicacion(tbVerificacionMedidor.getRequisito1ErroresIndicacion());
            toVerificacionMedidor.setConclusion1ErroresIndicacion(tbVerificacionMedidor.getConclusion1ErroresIndicacion());
            toVerificacionMedidor.setCaudalEnsayo2ErroresIndicacion(tbVerificacionMedidor.getCaudalEnsayo2ErroresIndicacion());
            toVerificacionMedidor.setPresionEntrada2ErroresIndicacion(tbVerificacionMedidor.getPresionEntrada2ErroresIndicacion());
            toVerificacionMedidor.setPresionSalida2ErroresIndicacion(tbVerificacionMedidor.getPresionSalida2ErroresIndicacion());
            toVerificacionMedidor.setTemperaturaAgua2ErroresIndicacion(tbVerificacionMedidor.getTemperaturaAgua2ErroresIndicacion());
            toVerificacionMedidor.setVolumenPrueba2ErroresIndicacion(tbVerificacionMedidor.getVolumenPrueba2ErroresIndicacion());
            toVerificacionMedidor.setError2ErroresIndicacion(tbVerificacionMedidor.getError2ErroresIndicacion());
            toVerificacionMedidor.setRequisito2ErroresIndicacion(tbVerificacionMedidor.getRequisito2ErroresIndicacion());
            toVerificacionMedidor.setConclusion2ErroresIndicacion(tbVerificacionMedidor.getConclusion2ErroresIndicacion());
            toVerificacionMedidor.setCaudalEnsayo3ErroresIndicacion(tbVerificacionMedidor.getCaudalEnsayo3ErroresIndicacion());
            toVerificacionMedidor.setPresionEntrada3ErroresIndicacion(tbVerificacionMedidor.getPresionEntrada3ErroresIndicacion());
            toVerificacionMedidor.setPresionSalida3ErroresIndicacion(tbVerificacionMedidor.getPresionSalida3ErroresIndicacion());
            toVerificacionMedidor.setTemperaturaAgua3ErroresIndicacion(tbVerificacionMedidor.getTemperaturaAgua3ErroresIndicacion());
            toVerificacionMedidor.setVolumenPrueba3ErroresIndicacion(tbVerificacionMedidor.getVolumenPrueba3ErroresIndicacion());
            toVerificacionMedidor.setError3ErroresIndicacion(tbVerificacionMedidor.getError3ErroresIndicacion());
            toVerificacionMedidor.setRequisito3ErroresIndicacion(tbVerificacionMedidor.getRequisito3ErroresIndicacion());
            toVerificacionMedidor.setConclusion3ErroresIndicacion(tbVerificacionMedidor.getConclusion3ErroresIndicacion());
            toVerificacionMedidor.setConclusionErroresIndicacion(tbVerificacionMedidor.getConclusionErroresIndicacion());
            toVerificacionMedidor.setIdentificacionEquipos1Trazabilidad(tbVerificacionMedidor.getIdentificacionEquipos1Trazabilidad());
            toVerificacionMedidor.setDocumentosCalibracion1Trazabilidad(tbVerificacionMedidor.getDocumentosCalibracion1Trazabilidad());
//            toVerificacionMedidor.setFechaCalibracion1Trazabilidad(tbVerificacionMedidor.getFechaCalibracion1Trazabilidad());
            toVerificacionMedidor.setIdentificacionEquipos2Trazabilidad(tbVerificacionMedidor.getIdentificacionEquipos2Trazabilidad());
            toVerificacionMedidor.setDocumentosCalibracion2Trazabilidad(tbVerificacionMedidor.getDocumentosCalibracion2Trazabilidad());
//            toVerificacionMedidor.setFechaCalibracion2Trazabilidad(tbVerificacionMedidor.getFechaCalibracion2Trazabilidad());
            toVerificacionMedidor.setObservaciones(tbVerificacionMedidor.getObservaciones());
        }
        return toVerificacionMedidor;
    }
    
    @Override
    public void guardarVerificacionInicial(Session session, TO_VerificacionMedidor toVerificacionMedidor) throws RuntimeException {
        TbVerificacionInicial tbVerificacionInicial;
        if (toVerificacionMedidor != null) {
            tbVerificacionInicial = new TbVerificacionInicial();
            tbVerificacionInicial.setIdCorrVerificacionInicial(toVerificacionMedidor.getIdCorrVerificacionInicial());
            tbVerificacionInicial.setIdMedidor(toVerificacionMedidor.getIdMedidor());
            tbVerificacionInicial.setCodigoRegistro(toVerificacionMedidor.getCodigoRegistro());
            tbVerificacionInicial.setIdTipoCertificadoAprobacionT(toVerificacionMedidor.getIdTipoCertificadoAprobacionT());
            tbVerificacionInicial.setNumCertificado(toVerificacionMedidor.getNumCertificado());
            tbVerificacionInicial.setRazonSocial(toVerificacionMedidor.getRazonSocial());
            tbVerificacionInicial.setFechaEmision(toVerificacionMedidor.getFechaEmision());
            tbVerificacionInicial.setDireccion(toVerificacionMedidor.getDireccion());
            tbVerificacionInicial.setNumExpediente(toVerificacionMedidor.getNumExpediente());
            tbVerificacionInicial.setLugarInspeccion(toVerificacionMedidor.getLugarInspeccion());
            tbVerificacionInicial.setNmpResultado(toVerificacionMedidor.getNmpResultado());
            tbVerificacionInicial.setFechaEnsayoPresionEstatica(toVerificacionMedidor.getFechaEnsayoPresionEstatica());
            tbVerificacionInicial.setPresionEnsayoPresionEstatica(toVerificacionMedidor.getPresionEnsayoPresionEstatica());
            tbVerificacionInicial.setTiempoEnsayoPresionEstatica(toVerificacionMedidor.getTiempoEnsayoPresionEstatica());
            tbVerificacionInicial.setResultadoEnsayoPresionEstatica(toVerificacionMedidor.getResultadoEnsayoPresionEstatica());
            tbVerificacionInicial.setRequisitoEnsayoPresionEstatica(toVerificacionMedidor.getRequisitoEnsayoPresionEstatica());
            tbVerificacionInicial.setConclusionEnsayoPresionEstatica(toVerificacionMedidor.getConclusionEnsayoPresionEstatica());
            tbVerificacionInicial.setFechaEnsayoErroresIndicacion(toVerificacionMedidor.getFechaEnsayoErroresIndicacion());
            tbVerificacionInicial.setCaudalEnsayo1ErroresIndicacion(toVerificacionMedidor.getCaudalEnsayo1ErroresIndicacion());
            tbVerificacionInicial.setPresionEntrada1ErroresIndicacion(toVerificacionMedidor.getPresionEntrada1ErroresIndicacion());
            tbVerificacionInicial.setPresionSalida1ErroresIndicacion(toVerificacionMedidor.getPresionSalida1ErroresIndicacion());
            tbVerificacionInicial.setTemperaturaAgua1ErroresIndicacion(toVerificacionMedidor.getTemperaturaAgua1ErroresIndicacion());
            tbVerificacionInicial.setVolumenPrueba1ErroresIndicacion(toVerificacionMedidor.getVolumenPrueba1ErroresIndicacion());
            tbVerificacionInicial.setError1ErroresIndicacion(toVerificacionMedidor.getError1ErroresIndicacion());
            tbVerificacionInicial.setRequisito1ErroresIndicacion(toVerificacionMedidor.getRequisito1ErroresIndicacion());
            tbVerificacionInicial.setConclusion1ErroresIndicacion(toVerificacionMedidor.getConclusion1ErroresIndicacion());
            tbVerificacionInicial.setCaudalEnsayo2ErroresIndicacion(toVerificacionMedidor.getCaudalEnsayo2ErroresIndicacion());
            tbVerificacionInicial.setPresionEntrada2ErroresIndicacion(toVerificacionMedidor.getPresionEntrada2ErroresIndicacion());
            tbVerificacionInicial.setPresionSalida2ErroresIndicacion(toVerificacionMedidor.getPresionSalida2ErroresIndicacion());
            tbVerificacionInicial.setTemperaturaAgua2ErroresIndicacion(toVerificacionMedidor.getTemperaturaAgua2ErroresIndicacion());
            tbVerificacionInicial.setVolumenPrueba2ErroresIndicacion(toVerificacionMedidor.getVolumenPrueba2ErroresIndicacion());
            tbVerificacionInicial.setError2ErroresIndicacion(toVerificacionMedidor.getError2ErroresIndicacion());
            tbVerificacionInicial.setRequisito2ErroresIndicacion(toVerificacionMedidor.getRequisito2ErroresIndicacion());
            tbVerificacionInicial.setConclusion2ErroresIndicacion(toVerificacionMedidor.getConclusion2ErroresIndicacion());
            tbVerificacionInicial.setCaudalEnsayo3ErroresIndicacion(toVerificacionMedidor.getCaudalEnsayo3ErroresIndicacion());
            tbVerificacionInicial.setPresionEntrada3ErroresIndicacion(toVerificacionMedidor.getPresionEntrada3ErroresIndicacion());
            tbVerificacionInicial.setPresionSalida3ErroresIndicacion(toVerificacionMedidor.getPresionSalida3ErroresIndicacion());
            tbVerificacionInicial.setTemperaturaAgua3ErroresIndicacion(toVerificacionMedidor.getTemperaturaAgua3ErroresIndicacion());
            tbVerificacionInicial.setVolumenPrueba3ErroresIndicacion(toVerificacionMedidor.getVolumenPrueba3ErroresIndicacion());
            tbVerificacionInicial.setError3ErroresIndicacion(toVerificacionMedidor.getError3ErroresIndicacion());
            tbVerificacionInicial.setRequisito3ErroresIndicacion(toVerificacionMedidor.getRequisito3ErroresIndicacion());
            tbVerificacionInicial.setConclusion3ErroresIndicacion(toVerificacionMedidor.getConclusion3ErroresIndicacion());
            tbVerificacionInicial.setConclusionErroresIndicacion(toVerificacionMedidor.getConclusionErroresIndicacion());
            tbVerificacionInicial.setIdentificacionEquipos1Trazabilidad(toVerificacionMedidor.getIdentificacionEquipos1Trazabilidad());
            tbVerificacionInicial.setDocumentosCalibracion1Trazabilidad(toVerificacionMedidor.getDocumentosCalibracion1Trazabilidad());
            tbVerificacionInicial.setFechaCalibracion1Trazabilidad(toVerificacionMedidor.getFechaCalibracion1Trazabilidad());
            tbVerificacionInicial.setIdentificacionEquipos2Trazabilidad(toVerificacionMedidor.getIdentificacionEquipos2Trazabilidad());
            tbVerificacionInicial.setDocumentosCalibracion2Trazabilidad(toVerificacionMedidor.getDocumentosCalibracion2Trazabilidad());
            tbVerificacionInicial.setFechaCalibracion2Trazabilidad(toVerificacionMedidor.getFechaCalibracion2Trazabilidad());
            tbVerificacionInicial.setObservaciones(toVerificacionMedidor.getObservaciones());
            tbVerificacionInicial.setIdUsuarioRegistro(servicioUsuario.getDniUsuario());
            Date hoyDate = Calendar.getInstance().getTime();
            tbVerificacionInicial.setFechaRegistro(hoyDate);
            System.out.println(">>>>> Se procedera a guardar");
            session.saveOrUpdate(tbVerificacionInicial);
            session.flush();
            System.out.println(">>>>> Se guardo");
        }
    }
    
    @Override
    public List<TO_VerificacionMedidor> buscarListaVerificacionPosterior(Session session, String idMedidor) throws RuntimeException {
        List<TO_VerificacionMedidor> listaVerificacionPosterior = null;
//        List<TbVerificacionInicial> listaTbVerificacionMedidor = (TbVerificacionInicial) session.createCriteria(TbVerificacionInicial.class).add(Restrictions.eq("idMedidor", idMedidor))
//                .list();
        return listaVerificacionPosterior;
    }
    
    @Override
    public Long obtenerSuministroAsignadoMedidor(Session s, String idMedidor)throws Exception{
        Object objectSuministroAsignado = null;
        Long numSuministroAsignado = null;
        objectSuministroAsignado = s.createNamedQuery("select * from sp_cmed_buscarsuministroasignado_medidor(:idMedidor)")
            .setParameter("idMedidor", idMedidor)
            .uniqueResult();
        
        if(objectSuministroAsignado!=null) {
            numSuministroAsignado = Long.parseLong(objectSuministroAsignado.toString());
        }
        return numSuministroAsignado;
    }
    
    @Override
    public String pasarMedidorANuevoSuministro(Session s, Long numSuministroAnterior, String idMedidorPasar, Long numSuministroNeo, String dniOperadorSistema)throws Exception {
        Object objectMedidorAsignado = null;
        String mensajeAsignacionMedidor = null;
        
        String sql = """
			select * 
			from f_pasar_medidor_detalle_cliente_a_neo_suministro(
			:numSuministroAnterior,
			:idMedidorPasar,
			:numSuministroNeo,
			:dniOperadorSistema
			)
		""";
        
        objectMedidorAsignado = s.createNamedQuery(sql)
            .setParameter("numSuministroAnterior", numSuministroAnterior)
            .setParameter("idMedidorPasar", idMedidorPasar)
            .setParameter("numSuministroNeo", numSuministroNeo)
            .setParameter("dniOperadorSistema", dniOperadorSistema)
            .uniqueResult();
        
        if(objectMedidorAsignado!=null) mensajeAsignacionMedidor = objectMedidorAsignado.toString();
        return mensajeAsignacionMedidor;
    }
}
