package gisteco.facade;

import pojo.DatosPerdidaOperacionalDespachoCisternaHidrojetNoMonetario;
import pojo.DatosPerdidaOperacionalPurgas;

/**
 *
 * @author papu
 */
public interface FacadeGistecoLocal {

    public String registrarCalculoPurga(DatosPerdidaOperacionalPurgas pdp) throws Exception;

    public String registrarDespachoCisternaHidrojetNoMonetario(DatosPerdidaOperacionalDespachoCisternaHidrojetNoMonetario pdodcnm) throws Exception;

}
