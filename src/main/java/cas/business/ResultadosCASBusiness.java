/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package cas.business;

import cas.dao.ResultadosCASDAOLocal;
import org.springframework.stereotype.Service;

/**
 *
 * @author jacosta
 */
@Service
public class ResultadosCASBusiness implements  ResultadosCASBusinessLocal{
    
    public ResultadosCASDAOLocal getResultadosCASDAOLocal() {
        return resultadosCASDAOLocal;
    }

    public void setResultadosCASDAOLocal(ResultadosCASDAOLocal resultadosCASDAOLocal) {
        this.resultadosCASDAOLocal = resultadosCASDAOLocal;
    }
    
    private ResultadosCASDAOLocal resultadosCASDAOLocal;
}
