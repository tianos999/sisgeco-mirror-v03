/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */

package catastro.facade;

import catastro.business.BusinessActualizarSecuenciasLocal;



/**
 *
 * @author jacostap
 */
public class FacadeActualizarSecuencias implements FacadeActualizarSecuenciasLocal{
    private BusinessActualizarSecuenciasLocal businessActualizarSecuenciasLocal;

    public BusinessActualizarSecuenciasLocal getBusinessActualizarSecuenciasLocal() {
        return businessActualizarSecuenciasLocal;
    }

    public void setBusinessActualizarSecuenciasLocal(BusinessActualizarSecuenciasLocal businessActualizarSecuenciasLocal) {
        this.businessActualizarSecuenciasLocal = businessActualizarSecuenciasLocal;
    }
    
    @Override
    public void servicioActualizarSecuenciasDependientes() throws Exception{
        businessActualizarSecuenciasLocal.servicioActualizarSecuenciasDependientes();
    }
}
