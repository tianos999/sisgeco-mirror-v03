/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package catastro.dao;

import comercial.entity.TbComportamientoComercial;
import comercial.entity.TbDescuentoPlanilla;
import exceptions.ExceptionAdministrarDescuentoPlanilla;
import java.util.List;
import org.hibernate.Session;

/**
 *
 * @author cesar
 */
public interface AdministrarDescuentoPlanillaDAOLocal {

    public boolean guardarComportamientoComercial(Session s, TbComportamientoComercial tbComportamientoComercial) throws ExceptionAdministrarDescuentoPlanilla;

    public boolean actualizarComportamientoComercial(Session s, TbComportamientoComercial tbComportamientoComercial) throws ExceptionAdministrarDescuentoPlanilla;

    public TbComportamientoComercial buscarComportamientoComercial(Session s, TbComportamientoComercial tbComportamientoComercial) throws ExceptionAdministrarDescuentoPlanilla;
    
    public boolean eliminarComportamientoComercial(Session s, TbComportamientoComercial tbComportamientoComercial) throws ExceptionAdministrarDescuentoPlanilla;

    public boolean guardarDescuentoPlanilla(Session s, TbDescuentoPlanilla tbDescuentoPlanilla) throws ExceptionAdministrarDescuentoPlanilla;

    public boolean eliminarDescuentoPlanilla(Session s, TbDescuentoPlanilla tbDescuentoPlanilla) throws ExceptionAdministrarDescuentoPlanilla;

    public TbDescuentoPlanilla buscarDescuentoPlanilla(Session s, Long numInscripcion) throws ExceptionAdministrarDescuentoPlanilla;
    
    public  List<TbDescuentoPlanilla> buscarDescuentoPlanillaPorDniTrabajador(Session s, String dniTrabajador) throws ExceptionAdministrarDescuentoPlanilla;
    
    public  List<TbDescuentoPlanilla> buscarDescuentoPlanillaPorNombreTrabajador(Session s, String nombreTrabajador) throws ExceptionAdministrarDescuentoPlanilla;
}
