/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package facturacion.bussiness;

import comercial.entity.TbAvanceCicloConsumoImporte;
import exceptions.ExceptionAdministrarPadronLecturas;
import java.math.BigDecimal;
import java.util.List;
import to.TO_GestionMedicionConsumosTotales;

/**
 *
 * @author kelly
 */
public interface AdministrarConsumosAguaBusinessLocal {
    
    public List<TbAvanceCicloConsumoImporte> consultarAvanceConsumoAgua() throws Exception;
    
//    public List<TO_GestionMedicionConsumosTotales> gestionMedicionConsumosTotales(Integer idProvincia, Integer idDistrito, Integer idSector, Integer idCiclo, Integer idFaseFacturacionT, String periodos, String idSituacionConaguaT, Integer idCategoria, BigDecimal variacion) throws Exception;    
}
