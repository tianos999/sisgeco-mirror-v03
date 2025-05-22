/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package comercial.dao.entity;

import comercial.entity.TbCronogramaFacturacion;
import comercial.entity.TbCronogramaFacturacionPK;
import java.util.List;
import org.hibernate.Session;

public interface TbCronogramaFacturacionFacadeLocal {

    public void create(Session s,TbCronogramaFacturacion tbCronogramaFacturacion) throws RuntimeException;

    public void edit(Session s,TbCronogramaFacturacion tbCronogramaFacturacion) throws RuntimeException;

    public void remove(Session s,TbCronogramaFacturacion tbCronogramaFacturacion) throws RuntimeException;

    public TbCronogramaFacturacion find(Session s,Object id);
    
    public TbCronogramaFacturacion buscarInmediatoAnterior(Session s, TbCronogramaFacturacionPK tbCronogramaFacturacionPK);

    public List<TbCronogramaFacturacion> findAll(Session s);

    public List<TbCronogramaFacturacion> findRange(int[] range);

    public int count(Session s);
}
