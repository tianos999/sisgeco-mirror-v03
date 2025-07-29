/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package catastro.business;

import exceptions.ExceptionComercial;
import java.util.List;
import pojo.entity.ca_TableBeanBinding_Documento_Esc;

/**
 *
 * @author kelly
 */
public interface BusinessDocumentosLocal {
    
    public List<ca_TableBeanBinding_Documento_Esc> getDocumentoEsc(Long num_solicitud, Long num_inscripcion) throws ExceptionComercial, Exception ;
}
