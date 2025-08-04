/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package catastro.dao;

import java.util.List;
import org.hibernate.Session;
import org.springframework.stereotype.Repository;
import pojo.entity.ca_TableBeanBinding_Documento_Esc;

/**
 *
 * @author kelly
 */
@Repository
public class AdministrarDocumentosDAO implements AdministrarDocumentosDAOLocal {

    @Override
    public List<ca_TableBeanBinding_Documento_Esc> buscarDocumentoEsc(Session session, Long num_solicitud, Long num_inscripcion) throws RuntimeException {
        List<ca_TableBeanBinding_Documento_Esc> lista = null;
        try {
          lista = session.createNamedQuery(
			"ca_TableBeanBinding_Documento_Esc.getDocumentoEsc", ca_TableBeanBinding_Documento_Esc.class)
			.setParameter("num_inscripcion", num_inscripcion)
			.setParameter("num_solicitud", num_solicitud)
			.getResultList();
        } catch (Exception ignored) {
        }
        return lista;
    }
}
