/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package comercial.dao.entity;

import comercial.entity.TbDiasNegociacion;
import java.util.Date;
import java.util.List;
import org.hibernate.Session;

/**
 *
 * @author cesar
 */
public interface TbDiasNegociacionFacadeLocal {

    void create(Session s, TbDiasNegociacion tbDiasNegociacion) throws Exception;

    void edit(Session s, TbDiasNegociacion tbDiasNegociacion) throws Exception;

    void remove(Session s, TbDiasNegociacion tbDiasNegociacion) throws Exception;

    TbDiasNegociacion find(Session s, Object id);

    List<TbDiasNegociacion> findAll(Session s);

    List<TbDiasNegociacion> findRange(int[] range);

    int count(Session s);

    public List<TbDiasNegociacion> mostrarTodosDiasNegociacion(Session s, long corrLocalidad) throws Exception;

    public boolean actualizarDiaNegociacion(Session s, TbDiasNegociacion tbDiasNegociacion) throws Exception;        

    public TbDiasNegociacion buscarDiaNegociacion(Session s, long idCorrLocalidad, Date fecha) throws Exception;

    public boolean registrarDiaNegociacion(Session s, TbDiasNegociacion tbDiasNegociacion) throws Exception;
    
    public List<TbDiasNegociacion> listaDiasNegociacionDisponiblesPorMesDia(Session s, long corrLocalidad, int anio, int mes, int dia) throws Exception;
    
    public boolean actualizarDiasNegociacion(Session s, List<TbDiasNegociacion> tbDiasNegociacion, int numInspectores, int numNegociadores) throws Exception;
}
