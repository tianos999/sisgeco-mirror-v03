/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package catastro.dao;

import comercial.entity.TbConexionAgua;
import comercial.entity.TbConexionDesague;
import comercial.entity.TbDesagueIndustrialInspeccion;
import java.util.List;
import org.hibernate.HibernateException;
import org.hibernate.Session;

/**
 *
 * @author pablojesus
 */
public interface AdministrarConexionDAOLocal {

    public void actualizarConexionAgua(Session s, TbConexionAgua tbConexionAgua) throws Exception;

    public void actualizarConexionDesague(Session s, TbConexionDesague tbConexionDesague) throws Exception;

    public void eliminarConexionAgua(Session s, TbConexionAgua tbConexionAgua) throws Exception;

    public void eliminarConexionDesague(Session s, TbConexionDesague tbConexionDesague) throws Exception;

    public TbConexionAgua buscarConexionAgua(Session s, Long numInscripcion) throws Exception;

    public TbConexionDesague buscarConexionDesague(Session s, Long numInscripcion) throws Exception;

    public void crearConexionAgua(TbConexionAgua tbConexionAgua) throws HibernateException;

    public void crearConexionDesague(TbConexionDesague tbConexionDesague) throws HibernateException;
    
    public List<TbDesagueIndustrialInspeccion> obtenerTbDesagueIndustrialXNumInscripcion(Session s,Long numInscripcion) throws HibernateException;
    
    public TbDesagueIndustrialInspeccion obtenerUltimoTbDesagueIndustrialInspeccionDeSuministro(Session s, Long numInscripcion) throws Exception;
}
