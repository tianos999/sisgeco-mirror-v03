/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package facturacion.dao;

import comercial.entity.TbAvanceCicloConsumoImporte;
import java.util.List;
import org.hibernate.Session;

/**
 *
 * @author kelly
 */
public interface AdministrarConsumosAguaDAOLocal {

    public TbAvanceCicloConsumoImporte consultarAvanceConsumoAgua(Session s,int provincia, int distrito, int ciclo, int anio, int mes) throws Exception;
    
    public List<TbAvanceCicloConsumoImporte> consultarAvanceConsumoAguaTodosDistritos(Session s,int anio, int mes,int provincia) throws Exception;
}
