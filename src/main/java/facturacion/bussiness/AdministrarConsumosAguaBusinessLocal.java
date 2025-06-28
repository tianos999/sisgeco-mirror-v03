/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package facturacion.bussiness;

import comercial.entity.TbAvanceCicloConsumoImporte;
import java.util.List;

/**
 *
 * @author kelly
 */
public interface AdministrarConsumosAguaBusinessLocal {
    
    public List<TbAvanceCicloConsumoImporte> consultarAvanceConsumoAgua() throws Exception;
}
