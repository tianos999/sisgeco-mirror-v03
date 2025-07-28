/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package catastro.dao;

import java.util.List;
import org.hibernate.Session;
import pojo.entity.ca_TableBeanBinding_Documento_Esc;

/**
 *
 * @author kelly
 */
public interface AdministrarDocumentosDAOLocal {

    public List<ca_TableBeanBinding_Documento_Esc> buscarDocumentoEsc(Session session, Long num_solicitud, Long num_inscripcion) throws RuntimeException;
}
