/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package catastro.facade;

import catastro.business.BusinessDocumentosLocal;
import exceptions.ExceptionComercial;
import java.util.List;
import pojo.ca_TableBeanBinding_Documento_Esc;

/**
 *
 * @author kelly
 */
public class FacadeDocumentos  implements  FacadeDocumentosLocal{
    
    BusinessDocumentosLocal businessDocumentosLocal;

    public BusinessDocumentosLocal getBusinessDocumentosLocal() {
        return businessDocumentosLocal;
    }

    public void setBusinessDocumentosLocal(BusinessDocumentosLocal businessDocumentosLocal) {
        this.businessDocumentosLocal = businessDocumentosLocal;
    }
    

    
    @Override
    public List<ca_TableBeanBinding_Documento_Esc> getDocumentoEsc(Long num_solicitud, Long num_inscripcion) throws ExceptionComercial, Exception {
        return businessDocumentosLocal.getDocumentoEsc(num_solicitud, num_inscripcion);
    }
}
