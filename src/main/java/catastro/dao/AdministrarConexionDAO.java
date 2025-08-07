/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package catastro.dao;

import comercial.dao.entity.TbConexionAguaFacadeLocal;
import comercial.dao.entity.TbConexionDesagueFacadeLocal;
import comercial.entity.TbComportamientoComercial;
import comercial.entity.TbConexionAgua;
import comercial.entity.TbConexionDesague;
import comercial.entity.TbDesagueIndustrialInspeccion;
import comercial.helper.Parametro;
import comercial.helper.Sesion;
import helper.Fecha;
import helper.PropiedadesSistema;
import java.util.List;
import org.hibernate.HibernateException;
import org.hibernate.Session;
import org.hibernate.Transaction;
import org.hibernate.query.MutationQuery;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Repository;
import pojo.entity.TablaTemporal;
import seguridad.servicios.ServicioUsuario;
import sisgeco.seguridad.entity.TbUsuario;

/**
 *
 * @author pablojesus
 */
@Repository
public class AdministrarConexionDAO implements AdministrarConexionDAOLocal {

    public TbConexionAguaFacadeLocal getTbConexionAguaFacadeLocal() {
        return tbConexionAguaFacadeLocal;
    }

    public void setTbConexionAguaFacadeLocal(TbConexionAguaFacadeLocal tbConexionAguaFacadeLocal) {
        this.tbConexionAguaFacadeLocal = tbConexionAguaFacadeLocal;
    }

    public TbConexionDesagueFacadeLocal getTbConexionDesagueFacadeLocal() {
        return tbConexionDesagueFacadeLocal;
    }

    public void setTbConexionDesagueFacadeLocal(TbConexionDesagueFacadeLocal tbConexionDesagueFacadeLocal) {
        this.tbConexionDesagueFacadeLocal = tbConexionDesagueFacadeLocal;
    }

    @Override
    public void actualizarConexionAgua(Session s, TbConexionAgua tbConexionAgua) throws Exception {
        tbConexionAguaFacadeLocal.edit(s, tbConexionAgua);
    }

    @Override
    public void actualizarConexionDesague(Session s, TbConexionDesague tbConexionDesague) throws Exception {
        tbConexionDesagueFacadeLocal.edit(s, tbConexionDesague);
    }

    @Override
    public void eliminarConexionAgua(Session s, TbConexionAgua tbConexionAgua) throws Exception {
        tbConexionAguaFacadeLocal.remove(s, tbConexionAgua);
    }

    @Override
    public void eliminarConexionDesague(Session s, TbConexionDesague tbConexionDesague) throws Exception {
        tbConexionDesagueFacadeLocal.remove(s, tbConexionDesague);
    }

    @Override
    public TbConexionAgua buscarConexionAgua(Session s, Long numInscripcion) throws Exception {
        return this.tbConexionAguaFacadeLocal.find(s, numInscripcion);
    }

    @Override
    public TbConexionDesague buscarConexionDesague(Session s, Long numInscripcion) throws Exception {

        return this.tbConexionDesagueFacadeLocal.find(s, numInscripcion);
    }

    @Override
    public List<TbDesagueIndustrialInspeccion> obtenerTbDesagueIndustrialXNumInscripcion(Session s, Long numInscripcion) throws HibernateException {
        List<TbDesagueIndustrialInspeccion> lista = null;
        try {
            
        	String hql = """
    			from TbDesagueIndustrialInspeccion as o 
    			where o.numInscripcion= :numInscripcion 
    			order by o.idCorrDesagueIndustrialInspeccion desc"
			""";
        	
        	lista = s.createQuery(hql, TbDesagueIndustrialInspeccion.class)
				.setParameter("numInscripcion", numInscripcion)
				.list();
        } catch (HibernateException e) {
            verlog.warn("obtenerTbDesagueIndInsp-------->" + e.getMessage());
            throw e;
        }
        return lista;
    }

    @Override
    public void crearConexionAgua(TbConexionAgua tbConexionAgua) throws HibernateException {
        Session sesion = Sesion.getSesionComercial();
        transaccion = sesion.beginTransaction();
        transaccion.begin();
//        TablaTemporal tablaTemporal = (TablaTemporal) sesion.createNamedQuery("TablaTemporal.CreaTablaTemp").setString(0, SecurityContextHolder.getContext().getAuthentication() != null ? ((UserDetails) SecurityContextHolder.getContext().getAuthentication().getPrincipal()).getUsername() : "TestPrueba").setString(1, PropiedadesSistema.getIp()).setString(2, PropiedadesSistema.getHost()).uniqueResult();
        try {
            if (tbConexionAgua.getFlagIndependizacion()) {
                MutationQuery mutation = sesion.createMutationQuery(
                    "UPDATE TbSuministro SET idTipoServicioT = " + Parametro.IdTipoServicioT_AGUA_Y_DESAGUE.getVal() +
                        " WHERE numInscripcion = :numInscrip"
                );
                mutation.setParameter("numInscrip", tbConexionAgua.getNumInscripcion());
                mutation.executeUpdate();
                sesion.merge(tbConexionAgua);
                sesion.flush();
            } else {
                sesion.persist(tbConexionAgua);
                sesion.flush();
                var fila = sesion.createMutationQuery(
                      "UPDATE TbSuministro SET idTipoServicioT = " + Parametro.IdTipoServicioT_AGUA_Y_DESAGUE.getVal() +
                          " WHERE numInscripcion = :numInscrip"
                  )
                  .setParameter("numInscrip", tbConexionAgua.getNumInscripcion())
                  .executeUpdate();
                sesion.flush();
            }
            TbComportamientoComercial comportamientoComercial = new TbComportamientoComercial();
            comportamientoComercial.setDescripcion("NUEVA CONEXIÓN DE AGUA. REGISTRADA POR USUARIO " + servicioUsuario.getDniUsuario() + " - " + servicioUsuario.getUsuarioLogueado());
            comportamientoComercial.setFechaProceso(tbConexionAgua.getFechaRegistro());
            comportamientoComercial.setIdTipoAnexo(Parametro.IdAnexo_NUEVA_CONEXION_AGUA.getVal());
            comportamientoComercial.setNumAnexo("");
            comportamientoComercial.setTbSuministro(tbConexionAgua.getTbSuministro());
            sesion.persist(comportamientoComercial);
            sesion.flush();
            transaccion.commit();
        } catch (HibernateException e) {
            verlog.warn("AdministrarSuministroDAO-------->" + e.getMessage());
            if (transaccion != null) {
                transaccion.rollback();
            }
            throw e;
        } finally {
            Sesion.cerrarSession(sesion);
        }
    }

    @Override
    public void crearConexionDesague(TbConexionDesague tbConexionDesague) throws HibernateException {
        Session sesion = Sesion.getSesionComercial();
        transaccion = sesion.beginTransaction();
        transaccion.begin();
//        TablaTemporal tablaTemporal = (TablaTemporal) sesion.createNamedQuery("TablaTemporal.CreaTablaTemp").setString(0, SecurityContextHolder.getContext().getAuthentication() != null ? ((UserDetails) SecurityContextHolder.getContext().getAuthentication().getPrincipal()).getUsername() : "TestPrueba").setString(1, PropiedadesSistema.getIp()).setString(2, PropiedadesSistema.getHost()).uniqueResult();
        try {
            System.out.println("valor e independizacion ////////////////////// " + tbConexionDesague.getFlagIndependizacion());
            TbConexionDesague tbConexionDesagueAux = (TbConexionDesague) sesion.get(TbConexionDesague.class, tbConexionDesague.getNumInscripcion());
            
            if (tbConexionDesagueAux != null && tbConexionDesague.getFlagIndependizacion()) {
                MutationQuery mutationQuery = sesion.createMutationQuery(
                    "UPDATE TbSuministro SET idTipoServicioT = " + Parametro.IdTipoServicioT_AGUA_Y_DESAGUE.getVal() +
                        " WHERE numInscripcion = :numInscrip"
                );
                mutationQuery.setParameter("numInscrip", tbConexionDesague.getNumInscripcion());
                mutationQuery.executeUpdate();
                //para el desague
                sesion.merge(tbConexionDesague);
                sesion.flush();
                System.out.println("lucho.........a");
            } else {

                sesion.persist(tbConexionDesague);
                sesion.flush();
                MutationQuery mutationQuery = sesion.createMutationQuery("UPDATE TbSuministro SET idTipoServicioT = " + Parametro.IdTipoServicioT_AGUA_Y_DESAGUE.getVal() + " WHERE numInscripcion =:numInscrip");
                mutationQuery.setParameter("numInscrip", tbConexionDesague.getNumInscripcion());
                mutationQuery.executeUpdate();
                sesion.flush();
            }
            TbComportamientoComercial comportamientoComercial = new TbComportamientoComercial();
            comportamientoComercial.setDescripcion("NUEVA CONEXIÓN DE DESAGÚE. REGISTRADA POR USUARIO " + servicioUsuario.getDniUsuario() + " - " + servicioUsuario.getUsuarioLogueado());
            comportamientoComercial.setFechaProceso(tbConexionDesague.getFechaRegistro());
            comportamientoComercial.setIdTipoAnexo(Parametro.IdAnexo_NUEVA_CONEXION_DESAGUE.getVal());
            comportamientoComercial.setNumAnexo("");
            comportamientoComercial.setTbSuministro(tbConexionDesague.getTbSuministro());
            sesion.persist(comportamientoComercial);
            sesion.flush();
            transaccion.commit();
        } catch (HibernateException e) {
            verlog.warn("AdministrarSuministroDAO-------->" + e.getMessage());
            if (transaccion != null) {
                transaccion.rollback();
            }
            throw e;
        } finally {
            Sesion.cerrarSession(sesion);
        }
    }
    
    @Override
    public TbDesagueIndustrialInspeccion obtenerUltimoTbDesagueIndustrialInspeccionDeSuministro(Session s, Long numInscripcion) throws Exception {
        TbDesagueIndustrialInspeccion tbDesagueIndustrialInspeccion = null;
        try {
        	
        	String hql = """
    			FROM TbDesagueIndustrialInspeccion as o 
    			WHERE o.numInscripcion = :numInscripcion 
    			ORDER BY o.idCorrDesagueIndustrialInspeccion DESC
			""";
        	
            tbDesagueIndustrialInspeccion = (TbDesagueIndustrialInspeccion)s.createQuery("")
	        .setParameter("numInscripcion", numInscripcion)
	        .setMaxResults(1)
	        .uniqueResult();
        } catch (Exception e) {
            verlog.warn("obtenerUltimoTbDesagueIndustrialInspeccionDeSuministro-------->" + e.getMessage());
            throw e;
        }
        return tbDesagueIndustrialInspeccion;
    }
    
    private TbConexionAguaFacadeLocal tbConexionAguaFacadeLocal;
    private TbConexionDesagueFacadeLocal tbConexionDesagueFacadeLocal;
    @Autowired
    private ServicioUsuario servicioUsuario;
    private Transaction transaccion;
    private static Logger verlog = LoggerFactory.getLogger(AdministrarSuministroDAO.class);
}
