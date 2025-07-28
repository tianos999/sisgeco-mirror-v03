/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package catastro.facade;

import catastro.business.BusinessDocumentosLocal;
import exceptions.ExceptionComercial;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import pojo.entity.ca_TableBeanBinding_Documento_Esc;

@Service
public class FacadeDocumentos implements FacadeDocumentosLocal {

  private final BusinessDocumentosLocal businessDocumentosLocal;

  @Autowired
  public FacadeDocumentos(BusinessDocumentosLocal businessDocumentosLocal) {
    this.businessDocumentosLocal = businessDocumentosLocal;
  }

  @Override
  public List<ca_TableBeanBinding_Documento_Esc> getDocumentoEsc(Long num_solicitud,
      Long num_inscripcion) throws Exception {
    return businessDocumentosLocal.getDocumentoEsc(num_solicitud, num_inscripcion);
  }
}
