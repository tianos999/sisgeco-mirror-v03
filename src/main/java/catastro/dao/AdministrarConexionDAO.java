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
import org.hibernate.Query;
import org.hibernate.Session;
import org.hibernate.Transaction;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetails;
import pojo.TablaTemporal;
import seguridad.servicios.ServicioUsuario;
import sisgeco.seguridad.entity.TbUsuario;

/**
 *
 * @author pablojesus
 */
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
            lista = s.createQuery("from TbDesagueIndustrialInspeccion as o where o.numInscripcion=? order by o.idCorrDesagueIndustrialInspeccion desc ")
                    .setLong(0, numInscripcion)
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
//        TablaTemporal tablaTemporal = (TablaTemporal) sesion.getNamedQuery("TablaTemporal.CreaTablaTemp").setString(0, SecurityContextHolder.getContext().getAuthentication() != null ? ((UserDetails) SecurityContextHolder.getContext().getAuthentication().getPrincipal()).getUsername() : "TestPrueba").setString(1, PropiedadesSistema.getIp()).setString(2, PropiedadesSistema.getHost()).uniqueResult();
        try {
            if (tbConexionAgua.getFlagIndependizacion()) {
                Query createQuery = sesion.createQuery("UPDATE TbSuministro SET idTipoServicioT = " + Parametro.IdTipoServicioT_AGUA_Y_DESAGUE.getVal() + " WHERE numInscripcion =:numInscrip");
                createQuery.setLong("numInscrip", tbConexionAgua.getNumInscripcion());
                createQuery.executeUpdate();
                sesion.update(tbConexionAgua);
                sesion.flush();
            } else {
                sesion.persist(tbConexionAgua);
                sesion.flush();
                Query createQuery = sesion.createQuery("UPDATE TbSuministro SET idTipoServicioT = " + Parametro.IdTipoServicioT_AGUA_Y_DESAGUE.getVal() + " WHERE numInscripcion =:numInscrip");
                createQuery.setLong("numInscrip", tbConexionAgua.getNumInscripcion());
                createQuery.executeUpdate();
                sesion.flush();
            }
            TbComportamientoComercial comportamientoComercial = new TbComportamientoComercial();
            comportamientoComercial.setDescripcion("NUEVA CONEXIÓN DE AGUA. REGISTRADA POR USUARIO " + servicioUsuario.getDniUsuario() + " - " + servicioUsuario.getUsuarioLogueado());
            comportamientoComercial.setFechaProceso(tbConexionAgua.getFechaRegistro());
            comportamientoComercial.setIdTipoAnexo(Parametro.IdAnexo_NUEVA_CONEXION_AGUA.getVal());
            comportamientoComercial.setNumAnexo("");
            comportamientoComercial.setTbSuministro(tbConexionAgua.getTbSuministro());
            sesion.save(comportamientoComercial);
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
//        TablaTemporal tablaTemporal = (TablaTemporal) sesion.getNamedQuery("TablaTemporal.CreaTablaTemp").setString(0, SecurityContextHolder.getContext().getAuthentication() != null ? ((UserDetails) SecurityContextHolder.getContext().getAuthentication().getPrincipal()).getUsername() : "TestPrueba").setString(1, PropiedadesSistema.getIp()).setString(2, PropiedadesSistema.getHost()).uniqueResult();
        try {
            System.out.println("valor e independizacion ////////////////////// " + tbConexionDesague.getFlagIndependizacion());
            TbConexionDesague tbConexionDesagueAux = (TbConexionDesague) sesion.get(TbConexionDesague.class, tbConexionDesague.getNumInscripcion());
            
            if (tbConexionDesagueAux != null && tbConexionDesague.getFlagIndependizacion()) {
                Query createQuery = sesion.createQuery("UPDATE TbSuministro SET idTipoServicioT = " + Parametro.IdTipoServicioT_AGUA_Y_DESAGUE.getVal() + " WHERE numInscripcion =:numInscrip");
                createQuery.setLong("numInscrip", tbConexionDesague.getNumInscripcion());
                createQuery.executeUpdate();
                //para el desague
                sesion.update(tbConexionDesague);
                sesion.flush();
                System.out.println("lucho.........a");
            } else {

                sesion.persist(tbConexionDesague);
                sesion.flush();
                Query createQuery = sesion.createQuery("UPDATE TbSuministro SET idTipoServicioT = " + Parametro.IdTipoServicioT_AGUA_Y_DESAGUE.getVal() + " WHERE numInscripcion =:numInscrip");
                createQuery.setLong("numInscrip", tbConexionDesague.getNumInscripcion());
                createQuery.executeUpdate();
                sesion.flush();
            }
            TbComportamientoComercial comportamientoComercial = new TbComportamientoComercial();
            comportamientoComercial.setDescripcion("NUEVA CONEXIÓN DE DESAGÜE. REGISTRADA POR USUARIO " + servicioUsuario.getDniUsuario() + " - " + servicioUsuario.getUsuarioLogueado());
            comportamientoComercial.setFechaProceso(tbConexionDesague.getFechaRegistro());
            comportamientoComercial.setIdTipoAnexo(Parametro.IdAnexo_NUEVA_CONEXION_DESAGUE.getVal());
            comportamientoComercial.setNumAnexo("");
            comportamientoComercial.setTbSuministro(tbConexionDesague.getTbSuministro());
            sesion.save(comportamientoComercial);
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
            tbDesagueIndustrialInspeccion = (TbDesagueIndustrialInspeccion)s.createQuery("FROM TbDesagueIndustrialInspeccion as o WHERE o.numInscripcion=? ORDER BY o.idCorrDesagueIndustrialInspeccion DESC")
                    .setLong(0, numInscripcion)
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
