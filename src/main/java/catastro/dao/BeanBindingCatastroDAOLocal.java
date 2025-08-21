package catastro.dao;

import comercial.entity.TbCliente;
import org.hibernate.Session;

/**
 *
 * @author Propietario
 */
public interface BeanBindingCatastroDAOLocal {

  public TbCliente getTbClienteTitularSuministro(Session s, Long numInscripcion) throws Exception;

}
