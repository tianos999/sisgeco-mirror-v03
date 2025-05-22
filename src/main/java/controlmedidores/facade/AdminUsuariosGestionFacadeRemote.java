/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */

package controlmedidores.facade;

public interface AdminUsuariosGestionFacadeRemote {
    
    public java.lang.String loguear(java.lang.String idSistema, java.lang.String idSubsistema, java.lang.String login, java.lang.String password) throws java.lang.Exception;
    
    public java.lang.String actualizaEstado(java.lang.String login, boolean estado) throws Exception;    
}
