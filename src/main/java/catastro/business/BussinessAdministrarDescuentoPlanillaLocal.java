/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package catastro.business;

import comercial.entity.TbDescuentoPlanilla;
import exceptions.ExceptionAdministrarDescuentoPlanilla;
import java.util.List;

/**
 *
 * @author cesar
 */
public interface BussinessAdministrarDescuentoPlanillaLocal {

    public boolean activarDesactivarDescuentoPlanilla(Long numInscripcion,String dniTrabajador, String nombreTrabajador, boolean activado) throws ExceptionAdministrarDescuentoPlanilla;
    
    public TbDescuentoPlanilla buscarDescuentoPlanilla(Long numInscripcion) throws ExceptionAdministrarDescuentoPlanilla;
    
    public List<TbDescuentoPlanilla> buscarDescuentoPlanillaPorDniTrabajador(String dniTrabajador) throws ExceptionAdministrarDescuentoPlanilla;
    
    public List<TbDescuentoPlanilla> buscarDescuentoPlanillaPorNombreTrabajador(String nombreTrabajador) throws ExceptionAdministrarDescuentoPlanilla;
}
