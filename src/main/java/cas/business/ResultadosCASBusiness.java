package cas.business;

import cas.dao.ResultadosCASDAOLocal;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

/**
 *
 * @author jacosta
 */
@Service
public class ResultadosCASBusiness implements ResultadosCASBusinessLocal {
  
  @Autowired
  private ResultadosCASDAOLocal resultadosCASDAOLocal;

  public ResultadosCASDAOLocal getResultadosCASDAOLocal() {
    return resultadosCASDAOLocal;
  }

  public void setResultadosCASDAOLocal(ResultadosCASDAOLocal resultadosCASDAOLocal) {
    this.resultadosCASDAOLocal = resultadosCASDAOLocal;
  }

}
