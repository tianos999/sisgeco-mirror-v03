/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package facturacion.facade;

import comercial.entity.TbAvanceCicloConsumoImporte;
import java.util.List;

/**
 *
 * @author kelly
 */
public interface AdministrarConsumosAguaFacadeLocal {
    
    public List<TbAvanceCicloConsumoImporte> consultarAvanceConsumoAgua() throws Exception;
}
