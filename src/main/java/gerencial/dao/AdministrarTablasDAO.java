/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package gerencial.dao;

import comercial.dao.entity.TbZonalJefeFacade;
import comercial.entity.TbMetasZonales;
import comercial.entity.TbZonal;
import comercial.entity.TbZonalCoordinadorComercial;
import comercial.entity.TbZonalJefe;
import comercial.helper.Sesion;
import java.util.List;
import org.hibernate.Session;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Repository;

/**
 *
 * @author test
 */

@Repository("administrarTablasDAOGerencial")
public class AdministrarTablasDAO implements AdministrarTablasDAOLocal {

	private static Logger verlog = LoggerFactory.getLogger(AdministrarTablasDAO.class);
	
	TbZonalJefeFacade TbZonalJefeFacade;

    @Override
    public TbZonalJefe registrarTbZonalJefe(Session s, TbZonalJefe tbZonalJefe) throws Exception {
        try {
            //Si se usa saveOrUpdate no se usa el TbZonalJefeFacade(tiene metodo por separado, para agregar y editar)
            s.saveOrUpdate(tbZonalJefe);
            s.flush();
        } catch (Exception e) {
            verlog.debug("AdministrarTablasDAO-->registrarTbZonalJefe",e);
            throw e;
        } finally {
            Sesion.cerrarSession(s);
        }
        return tbZonalJefe;
    }
    
    @Override
    public TbZonalCoordinadorComercial registrarTbZonalCoordinadorComercial(Session s,TbZonalCoordinadorComercial tbZonalCoordinadorComercial) throws Exception {
        try {
            //Si se usa saveOrUpdate no se usa el TbZonalJefeFacade(tiene metodo por separado, para agregar y editar)
            s.saveOrUpdate(tbZonalCoordinadorComercial);
            s.flush();
        } catch (Exception e) {
            verlog.debug("AdministrarTablasDAO-->registrarTbZonalCoordinadorComercial",e);
            throw e;
        } finally {
            Sesion.cerrarSession(s);
        }
        return tbZonalCoordinadorComercial;
    }
    
    @Override
    public void eliminarTbZonalJefe(Session s, TbZonalJefe tbZonalJefe) throws Exception {
        try {
            s.remove(tbZonalJefe);
            s.flush();
        } catch (Exception e) {
            verlog.debug("AdministrarTablasDAO-->eliminarTbZonalJefe",e);
            throw e;
        } finally {
            Sesion.cerrarSession(s);
        }
    }
    @Override
    public TbZonalJefe buscarTbZonalJefe(Session s,Long id) throws Exception{
        TbZonalJefe tbZonalJefe;
        try {
            tbZonalJefe=(TbZonalJefe) s.get(TbZonalJefe.class,id);
            s.flush();
        } catch (Exception e) {
            verlog.debug("AdministrarTablasDAO-->buscarTbZonalJefe",e);
            throw e;
        } finally {
            Sesion.cerrarSession(s);
        }
        return tbZonalJefe;
    }
    
    @Override
    public TbZonalCoordinadorComercial buscarTbZonalCoordinadorComercial(Session s,Long id) throws Exception{
        TbZonalCoordinadorComercial tbZonalCoordinadorComercial;
        try {
            tbZonalCoordinadorComercial=(TbZonalCoordinadorComercial) s.get(TbZonalCoordinadorComercial.class,id);
            s.flush();
        } catch (Exception e) {
            verlog.debug("AdministrarTablasDAO-->buscarTbZonalCoordinadorComercial",e);
            throw e;
        } finally {
            Sesion.cerrarSession(s);
        }
        return tbZonalCoordinadorComercial;
    }
    
    @Override
    public TbZonal registrarTbZonal(Session s, TbZonal tbZonal)throws Exception{
        try {
            s.saveOrUpdate(tbZonal);
            s.flush();
        } catch (Exception e) {
            verlog.debug("AdministrarTablasDAO-->registrarTbZonalJefe",e);
            throw e;
        } finally {
            Sesion.cerrarSession(s);
        }
        return tbZonal;
    }
    
    @Override
    public void eliminarTbZonal(Session s, TbZonal tbZonal)throws Exception{
        try {
            s.remove(tbZonal);
            s.flush();
        } catch (Exception e) {
            verlog.debug("AdministrarTablasDAO-->eliminarTbZonal",e);
            throw e;
        } finally {
            Sesion.cerrarSession(s);
        }
    }
    
    @Override
     public void eliminarTbZonalCoordinadorComercial(Session s,TbZonalCoordinadorComercial tbZonalCoordinadorComercial)throws Exception {
        try {
            s.remove(tbZonalCoordinadorComercial);
            s.flush();
        } catch (Exception e) {
            verlog.debug("AdministrarTablasDAO-->eliminarTbZonalCoordinadorComercial",e);
            throw e;
        } finally {
            Sesion.cerrarSession(s);
        }
    }
    
    @Override
    public TbZonal buscarTbZonal(Session s,Long id) throws Exception {
        TbZonal tbZonal;
        try {
            tbZonal=(TbZonal) s.get(TbZonal.class,id);
            s.flush();
        } catch (Exception e) {
            verlog.debug("AdministrarTablasDAO-->buscarTbZonalJefe",e);
            throw e;
        } finally {
            Sesion.cerrarSession(s);
        }
        return tbZonal;
    }
    
    @Override
    public List<TbMetasZonales> buscarMetasZonalesPorPeriodo(Session s, Integer mes, Integer anio) throws Exception {
        List<TbMetasZonales> listaMetas;
        try {
        	
        	String hql = """
        		FROM TbMetasZonales 
        		WHERE periodoMes = :periodoMes 
        		AND periodoAnio = :periodoAnio""";
        	
            listaMetas = s.createQuery(hql, TbMetasZonales.class)
        		.setParameter("periodoMes", mes)
                .setParameter("periodoAnio", anio)
            	.list();
        } catch (Exception e) {
            verlog.debug("AdministrarTablasDAO-->buscarTbZonalJefe",e);
            throw e;
        }
        return listaMetas;
    }
}
