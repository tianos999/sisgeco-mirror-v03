/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package gisteco.delegate;

import gisteco.facade.FacadeGistecoLocal;
import pojo.DatosPerdidaOperacionalDespachoCisternaHidrojetNoMonetario;
import pojo.DatosPerdidaOperacionalPurgas;


/**
 *
 * @author papu
 */
public class DelegateGisteco {

    private FacadeGistecoLocal facadeGistecoLocal;
   // private FacadeAdministrarTablasLocal facadeAdministrarTablasLocal;

    public FacadeGistecoLocal getFacadeGistecoLocal() {
        return facadeGistecoLocal;
    }

    public void setFacadeGistecoLocal(FacadeGistecoLocal facadeGistecoLocal) {
        this.facadeGistecoLocal = facadeGistecoLocal;
    }
    

    public String registrarCalculoPurga(DatosPerdidaOperacionalPurgas pdp) throws Exception{
        return this.facadeGistecoLocal.registrarCalculoPurga(pdp);
    }
     
    public String registrarDespachoCisternaHidrojetNoMonetario(DatosPerdidaOperacionalDespachoCisternaHidrojetNoMonetario pdodcnm) throws Exception{
        return this.facadeGistecoLocal.registrarDespachoCisternaHidrojetNoMonetario(pdodcnm);
    }

}
