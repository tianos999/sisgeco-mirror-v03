/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package controlmedidores.business;

import org.springframework.stereotype.Service;

import controlmedidores.dao.SeguridadLoginDAOLocal;

/**
 *
 * @author cesar
 */
@Service
public class SeguridadLoginBusiness implements SeguridadLoginBusinessLocal {

    @Override
    public String loguear(String idSistema, String idSubsistema, String login, String password) throws Exception {
        String logueo = "";
        logueo = seguridadLoginDAOLocal.loguear(idSistema, idSubsistema, login, password);
        return logueo;
    }

    @Override
    public String actualizaEstado(String login, boolean estado) throws Exception{
        String actualizaEstado = "";
        actualizaEstado = seguridadLoginDAOLocal.actualizaEstado(login, estado);
        return actualizaEstado;

    }
    private SeguridadLoginDAOLocal seguridadLoginDAOLocal;
}
