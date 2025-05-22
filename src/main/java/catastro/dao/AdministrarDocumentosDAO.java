/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package catastro.dao;

import java.util.List;
import org.hibernate.Query;
import org.hibernate.Session;
import pojo.ca_TableBeanBinding_Documento_Esc;

/**
 *
 * @author kelly
 */
public class AdministrarDocumentosDAO implements AdministrarDocumentosDAOLocal {

    @Override
    public List<ca_TableBeanBinding_Documento_Esc> buscarDocumentoEsc(Session session, Long num_solicitud, Long num_inscripcion) throws RuntimeException {
        List<ca_TableBeanBinding_Documento_Esc> lista = null;
        try {
            Query consulta = session.getNamedQuery("ca_TableBeanBinding_Documento_Esc.getDocumentoEsc").setParameter(1, num_inscripcion).setParameter(0, num_solicitud);
            if (consulta.list() != null) {
                lista = consulta.list();
            }
        } catch (Exception e) {
        }
        return lista;
    }
}
