/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package comercial.dao.entity;

import comercial.entity.TbMedidor;
import java.util.List;
import org.hibernate.Session;

public interface TbMedidorFacadeLocal {

    public void create(Session s, TbMedidor tbMedidor) throws Exception;

    public void edit(Session s, TbMedidor tbMedidor) throws Exception;

    public void remove(Session s, TbMedidor tbMedidor) throws Exception;

    public TbMedidor find(Session s, Object id) throws RuntimeException;

    public List<TbMedidor> findAll(Session s);

    public int count(Session s);

    public Long buscarSuministroAsignado(Session s,String id_medidor) throws Exception;

    public int is_Medidor_en_PlanPreventivo_SinEjecutar(Session s,String cod_medidor) throws Exception;
    
    public boolean esMedidorRobado(Session s, String codMedidor) throws Exception;
    
    public String buscarMedidorAsignadoSuministro(Session s,Long numSuministro) throws Exception;
}
