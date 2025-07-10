/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */

package controlmedidores.facade;

import org.springframework.stereotype.Service;

import controlmedidores.business.SeguridadLoginBusinessLocal;

@Service
public class AdminUsuariosGestionFacadeBean implements AdminUsuariosGestionFacadeRemote {
    
    // Add business logic below. (Right-click in editor and choose
    // "Insert Code > Add Business Method" or "Web Service > Add Operation")

    @Override
    public String loguear(  String idSistema, String idSubsistema, String login, String password )throws Exception{
        try{
            return seguridadLoginBusinessLocal.loguear(idSistema, idSubsistema, login, password);
        } catch( Exception e ){
            throw e;
        }
    }
    
    @Override
    public String actualizaEstado(String login,boolean estado) throws Exception{
        return seguridadLoginBusinessLocal.actualizaEstado(login, estado);
    }

    public SeguridadLoginBusinessLocal getSeguridadLoginLocal() {
        return this.seguridadLoginBusinessLocal;
    }

    public void setSeguridadLoginLocal(SeguridadLoginBusinessLocal seguridadLoginLocal) {
        this.seguridadLoginBusinessLocal = seguridadLoginLocal;
    }
    
   SeguridadLoginBusinessLocal seguridadLoginBusinessLocal;
}
