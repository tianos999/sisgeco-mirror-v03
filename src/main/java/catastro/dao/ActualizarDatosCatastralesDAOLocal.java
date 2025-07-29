/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package catastro.dao;

import comercial.entity.TbSustentoCambio;
import java.util.List;
import org.hibernate.Session;
import pojo.entity.ca_TableBeanBinding_CambioCodCat;
import pojo.entity.ca_TableBeanBinding_Suministros_x_CodCastastral;

/**
 *
 * @author USUARIO
 */
public interface ActualizarDatosCatastralesDAOLocal {
    
    public List<ca_TableBeanBinding_Suministros_x_CodCastastral> buscarSuministros_CodCastTodos(Session s,
            int id_provincia, int id_distrito, int id_sector, int id_manzana, int id_lote, int id_subLote) throws Exception;

    public String actualizar_codCatastral_individual(Session s, long num_inscripcion, int id_provincia, int id_distrito, int id_sector, int id_manzana, int id_lote, int id_subLote, TbSustentoCambio tbSustentoCambio) throws Exception;

    public List<ca_TableBeanBinding_CambioCodCat> getRepCambioCodCatastral(Session s, String nro_documento) throws Exception;
    
    public List<ca_TableBeanBinding_Suministros_x_CodCastastral> buscarSuministros_especifico(Session s, long num_inscripcion) throws Exception;
    
    public List<ca_TableBeanBinding_Suministros_x_CodCastastral> buscarSuministros_CodCast(Session s,
            int id_provincia, int id_distrito, int id_sector, int id_manzana, int id_lote, int id_subLote) throws Exception;
}
