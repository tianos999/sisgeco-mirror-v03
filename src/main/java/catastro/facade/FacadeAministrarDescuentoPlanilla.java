/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package catastro.facade;

import catastro.business.BussinessAdministrarDescuentoPlanillaLocal;
import comercial.entity.TbDescuentoPlanilla;
import exceptions.ExceptionAdministrarDescuentoPlanilla;
import java.util.List;

/**
 *
 * @author cesar
 */
public class FacadeAministrarDescuentoPlanilla implements FacadeAministrarDescuentoPlanillaLocal {

    public BussinessAdministrarDescuentoPlanillaLocal getBussinessAdministrarDescuentoPlanillaLocal() {
        return bussinessAdministrarDescuentoPlanillaLocal;
    }

    public void setBussinessAdministrarDescuentoPlanillaLocal(BussinessAdministrarDescuentoPlanillaLocal bussinessAdministrarDescuentoPlanillaLocal) {
        this.bussinessAdministrarDescuentoPlanillaLocal = bussinessAdministrarDescuentoPlanillaLocal;
    }

    @Override
    public boolean activarDesactivarDescuentoPlanilla(Long numInscripcion,String dniTrabajador, String nombreTrabajador, boolean activado) throws ExceptionAdministrarDescuentoPlanilla{
        return bussinessAdministrarDescuentoPlanillaLocal.activarDesactivarDescuentoPlanilla(numInscripcion, dniTrabajador, nombreTrabajador, activado);
    }
    @Override
    public TbDescuentoPlanilla buscarDescuentoPlanilla(Long numInscripcion) throws ExceptionAdministrarDescuentoPlanilla{
        return bussinessAdministrarDescuentoPlanillaLocal.buscarDescuentoPlanilla(numInscripcion);
    }
    @Override
    public List<TbDescuentoPlanilla> buscarDescuentoPlanillaPorDniTrabajador(String dniTrabajador) throws ExceptionAdministrarDescuentoPlanilla{
        return bussinessAdministrarDescuentoPlanillaLocal.buscarDescuentoPlanillaPorDniTrabajador(dniTrabajador);
    }
    @Override
    public List<TbDescuentoPlanilla> buscarDescuentoPlanillaPorNombreTrabajador(String nombreTrabajador) throws ExceptionAdministrarDescuentoPlanilla{
        return bussinessAdministrarDescuentoPlanillaLocal.buscarDescuentoPlanillaPorNombreTrabajador(nombreTrabajador);
    }
    private BussinessAdministrarDescuentoPlanillaLocal bussinessAdministrarDescuentoPlanillaLocal;
}
