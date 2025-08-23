package gisteco.business;

import pojo.DatosPerdidaOperacionalDespachoCisternaHidrojetNoMonetario;
import pojo.DatosPerdidaOperacionalPurgas;

/**
 *
 * @author papu
 */
public interface BusinessGistecoLocal {

    public String registrarCalculoPurga(DatosPerdidaOperacionalPurgas pdp) throws Exception;

    public String registrarDespachoCisternaHidrojetNoMonetario(DatosPerdidaOperacionalDespachoCisternaHidrojetNoMonetario pdodcnm) throws Exception;;

}
