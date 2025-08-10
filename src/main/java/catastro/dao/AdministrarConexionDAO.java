package catastro.dao;

import comercial.dao.entity.TbConexionAguaFacadeLocal;
import comercial.dao.entity.TbConexionDesagueFacadeLocal;
import comercial.entity.TbComportamientoComercial;
import comercial.entity.TbConexionAgua;
import comercial.entity.TbConexionDesague;
import comercial.entity.TbDesagueIndustrialInspeccion;
import comercial.helper.Parametro;
import comercial.helper.Sesion;
import helper.Ses;
import java.util.List;
import org.hibernate.HibernateException;
import org.hibernate.Session;
import org.hibernate.Transaction;
import org.hibernate.query.MutationQuery;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;
import seguridad.servicios.ServicioUsuario;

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
    			order by o.idCorrDesagueIndustrialInspeccion desc""";
        	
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
        Session s = Sesion.getSesionComercial();
        transaccion = Ses.beginTransaction(s);
        
        try {
            if (tbConexionAgua.getFlagIndependizacion()) {
                MutationQuery mutation = s.createMutationQuery(
                    "UPDATE TbSuministro SET idTipoServicioT = " + Parametro.IdTipoServicioT_AGUA_Y_DESAGUE.getVal() +
                        " WHERE numInscripcion = :numInscrip"
                );
                mutation.setParameter("numInscrip", tbConexionAgua.getNumInscripcion());
                mutation.executeUpdate();
                s.merge(tbConexionAgua);
                s.flush();
            } else {
                s.persist(tbConexionAgua);
                s.flush();
                var fila = s.createMutationQuery(
                      "UPDATE TbSuministro SET idTipoServicioT = " + Parametro.IdTipoServicioT_AGUA_Y_DESAGUE.getVal() +
                          " WHERE numInscripcion = :numInscrip"
                  )
                  .setParameter("numInscrip", tbConexionAgua.getNumInscripcion())
                  .executeUpdate();
                s.flush();
            }
            TbComportamientoComercial comportamientoComercial = new TbComportamientoComercial();
            comportamientoComercial.setDescripcion("NUEVA CONEXIÓN DE AGUA. REGISTRADA POR USUARIO " + servicioUsuario.getDniUsuario() + " - " + servicioUsuario.getUsuarioLogueado());
            comportamientoComercial.setFechaProceso(tbConexionAgua.getFechaRegistro());
            comportamientoComercial.setIdTipoAnexo(Parametro.IdAnexo_NUEVA_CONEXION_AGUA.getVal());
            comportamientoComercial.setNumAnexo("");
            comportamientoComercial.setTbSuministro(tbConexionAgua.getTbSuministro());
            s.persist(comportamientoComercial);
            s.flush();
            transaccion.commit();
        } catch (HibernateException e) {
            verlog.warn("AdministrarSuministroDAO-------->" + e.getMessage());
            if (transaccion != null) {
                transaccion.rollback();
            }
            throw e;
        } finally {
            Sesion.cerrarSession(s);
        }
    }

    @Override
    public void crearConexionDesague(TbConexionDesague tbConexionDesague) throws HibernateException {
        Session s = Sesion.getSesionComercial();
        transaccion = Ses.beginTransaction(s);
        
        try {
            System.out.println("valor e independizacion ////////////////////// " + tbConexionDesague.getFlagIndependizacion());
            TbConexionDesague tbConexionDesagueAux = (TbConexionDesague) s.get(TbConexionDesague.class, tbConexionDesague.getNumInscripcion());
            
            if (tbConexionDesagueAux != null && tbConexionDesague.getFlagIndependizacion()) {
                MutationQuery mutationQuery = s.createMutationQuery(
                    "UPDATE TbSuministro SET idTipoServicioT = " + Parametro.IdTipoServicioT_AGUA_Y_DESAGUE.getVal() +
                        " WHERE numInscripcion = :numInscrip"
                );
                mutationQuery.setParameter("numInscrip", tbConexionDesague.getNumInscripcion());
                mutationQuery.executeUpdate();
                //para el desague
                s.merge(tbConexionDesague);
                s.flush();
            } else {
                s.persist(tbConexionDesague);
                s.flush();
                MutationQuery mutationQuery = s.createMutationQuery("UPDATE TbSuministro SET idTipoServicioT = " + Parametro.IdTipoServicioT_AGUA_Y_DESAGUE.getVal() + " WHERE numInscripcion =:numInscrip");
                mutationQuery.setParameter("numInscrip", tbConexionDesague.getNumInscripcion());
                mutationQuery.executeUpdate();
                s.flush();
            }
            TbComportamientoComercial comportamientoComercial = new TbComportamientoComercial();
            comportamientoComercial.setDescripcion("NUEVA CONEXIÓN DE DESAGÚE. REGISTRADA POR USUARIO " + servicioUsuario.getDniUsuario() + " - " + servicioUsuario.getUsuarioLogueado());
            comportamientoComercial.setFechaProceso(tbConexionDesague.getFechaRegistro());
            comportamientoComercial.setIdTipoAnexo(Parametro.IdAnexo_NUEVA_CONEXION_DESAGUE.getVal());
            comportamientoComercial.setNumAnexo("");
            comportamientoComercial.setTbSuministro(tbConexionDesague.getTbSuministro());
            s.persist(comportamientoComercial);
            s.flush();
            transaccion.commit();
        } catch (HibernateException e) {
            verlog.warn("AdministrarSuministroDAO-------->" + e.getMessage());
            if (transaccion != null) {
                transaccion.rollback();
            }
            throw e;
        } finally {
            Sesion.cerrarSession(s);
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
