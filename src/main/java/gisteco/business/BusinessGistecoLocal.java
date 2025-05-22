/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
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
