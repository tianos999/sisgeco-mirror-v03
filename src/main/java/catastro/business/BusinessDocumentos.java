/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package catastro.business;

import catastro.dao.AdministrarDocumentosDAOLocal;
import catastro.dao.AdministrarSuministroDAOLocal;
import comercial.helper.Sesion;
import exceptions.ExceptionAdministrarSuministro;
import exceptions.ExceptionComercial;
import java.util.ArrayList;
import java.util.List;
import mac.dao.AdministrarSolicitudesDAOLocal;
import org.hibernate.Session;
import pojo.ca_TableBeanBinding_Documento_Esc;

/**
 *
 * @author kelly
 */
public class BusinessDocumentos implements BusinessDocumentosLocal {

    AdministrarSolicitudesDAOLocal administrarSolicitudesDAOLocal;
    AdministrarSuministroDAOLocal administrarSuministroDAOLocal;
    AdministrarDocumentosDAOLocal administrarDocumentosDAOLocal;

    public AdministrarSolicitudesDAOLocal getAdministrarSolicitudesDAOLocal() {
        return administrarSolicitudesDAOLocal;
    }

    public void setAdministrarSolicitudesDAOLocal(AdministrarSolicitudesDAOLocal administrarSolicitudesDAOLocal) {
        this.administrarSolicitudesDAOLocal = administrarSolicitudesDAOLocal;
    }

    public AdministrarSuministroDAOLocal getAdministrarSuministroDAOLocal() {
        return administrarSuministroDAOLocal;
    }

    public void setAdministrarSuministroDAOLocal(AdministrarSuministroDAOLocal administrarSuministroDAOLocal) {
        this.administrarSuministroDAOLocal = administrarSuministroDAOLocal;
    }

    public AdministrarDocumentosDAOLocal getAdministrarDocumentosDAOLocal() {
        return administrarDocumentosDAOLocal;
    }

    public void setAdministrarDocumentosDAOLocal(AdministrarDocumentosDAOLocal administrarDocumentosDAOLocal) {
        this.administrarDocumentosDAOLocal = administrarDocumentosDAOLocal;
    }

    @Override
    public List<ca_TableBeanBinding_Documento_Esc> getDocumentoEsc(Long num_solicitud, Long num_inscripcion) throws ExceptionComercial, Exception {
        Session s = null;
        List<ca_TableBeanBinding_Documento_Esc> lista = new ArrayList<ca_TableBeanBinding_Documento_Esc>();
        try {
            s = Sesion.getSesionComercial();
            if (num_inscripcion == null) {
                boolean existe = administrarSolicitudesDAOLocal.existeSolicitud(s, num_solicitud);
                if (!existe) {
                    throw new ExceptionAdministrarSuministro("SOLICITUD NO EXISTE");
                }
                num_inscripcion = Long.parseLong("0");
            } else {
                boolean existe = administrarSuministroDAOLocal.existeSuministro(s, num_inscripcion);
                if (!existe) {
                    throw new ExceptionAdministrarSuministro("SUMINISTRO NO EXISTE");
                }
                num_solicitud = Long.parseLong("0");
            }

            lista = administrarDocumentosDAOLocal.buscarDocumentoEsc(s, num_solicitud, num_inscripcion);
        } finally {
            Sesion.cerrarSession(s);
        }
        return lista;
    }
}
