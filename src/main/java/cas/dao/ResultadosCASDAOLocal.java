/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package cas.dao;

import comercial.entity.TbResultados;
import java.util.List;
import org.hibernate.Session;
import pojo.TbResultadoS;

/**
 *
 * @author jacosta
 */
public interface ResultadosCASDAOLocal {
    
    public void registrarResultadoAccionesMasivo(Session s, List<TbResultadoS> resultados, String id_usuario ) throws Exception;
    
    public void registrarResultadoAccionesIndividual(Session s,TbResultados resultado, String usuario) throws Exception;
    
}
