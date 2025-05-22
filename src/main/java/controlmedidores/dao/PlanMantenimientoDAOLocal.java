/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package controlmedidores.dao;

import comercial.entity.TbDetallePlanMantenimiento;
import comercial.entity.TbPlanMantenimiento;
import java.util.List;
import org.hibernate.Session;

public interface PlanMantenimientoDAOLocal {

    public String eliminarPlanMantenimiento(Session session, TbPlanMantenimiento tbPlanMantenimiento) throws Exception;

    public int obtenerNumMedidorPlanMantenimientoCorrectivoActual(Session session, Integer idProvincia, Integer idDistrito, Integer cod_cate,Integer num_anios, Boolean reclamo) throws Exception;

    public String generarPlanMantenimientoCorrectivoActual(Session session, Integer[] listProvincias, Integer[] listDistritos,Integer cod_cate,Integer num_anios, Boolean reclamo,Integer cantidad) throws Exception;

    public String generarPlanMantenimientoActual(Session session, Integer[] listProvincias, Integer[] listDistritos, Integer cod_sector, Integer cod_cate, Integer cod_urba, Integer cod_calle, Integer meses, Integer anio, String id_marca, Integer id_diametro, Integer volumen, Integer id_grupo, Integer cantidad) throws RuntimeException;

    public int obtenerNumMedidorPlanMantenimientoActual(Session session, Integer idProvincia, Integer idDistrito, Integer cod_sector, Integer cod_cate, Integer cod_urba, Integer cod_calle, Integer meses, Integer anio, String id_marca, Integer id_diametro, Integer volumen, Integer id_grupo, Integer cantidad) throws RuntimeException;

    public List<TbDetallePlanMantenimiento> buscarDetallePlanMantenimiento(Session session, TbPlanMantenimiento tbPlanMantenimiento) throws RuntimeException;
}
