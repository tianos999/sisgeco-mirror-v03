/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package comercial.dao.entity.calidad;

import comercial.entity.TbControlCalidadProgramacionAnual;
import java.util.List;
import org.hibernate.Session;

/**
 *
 * @author cmop
 */
public interface TbControlCalidadProgramacionAnualFacadeLocal {

    void create(Session s, TbControlCalidadProgramacionAnual tbAccion) throws Exception;

    void edit(Session s, TbControlCalidadProgramacionAnual tbAccion) throws Exception;

    void remove(Session s, TbControlCalidadProgramacionAnual tbAccion) throws Exception;

    TbControlCalidadProgramacionAnual find(Session s, Object id);

    List<TbControlCalidadProgramacionAnual> findAll(Session s);

    List<TbControlCalidadProgramacionAnual> findRange(int[] range);

    int count(Session s);
}
