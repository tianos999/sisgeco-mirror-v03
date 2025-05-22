/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */

package servicio;

import catastro.delegate.DelegateCatastro;

/**
 *
 * @author jacostap
 */
public class ServiciosGenerales {
    private DelegateCatastro myDelegateCatastro;

    public DelegateCatastro getMyDelegateCatastro() {
        return myDelegateCatastro;
    }

    public void setMyDelegateCatastro(DelegateCatastro myDelegateCatastro) {
        this.myDelegateCatastro = myDelegateCatastro;
    }
    public void servicioActualizarSecuenciasDependientes() throws Exception {
        myDelegateCatastro.servicioActualizarSecuenciasDependientes();
    }
}
