/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package controlmedidores.business;

import comercial.entity.TbDetallePlanMantenimiento;
import comercial.entity.TbPlanMantenimiento;
import java.util.List;

public interface PlanMantenimientoBusinessLocal {

    public String eliminarPlanMantenimiento(TbPlanMantenimiento tbPlanMantenimiento) throws Exception;

    public int obtenerNumMedidorPlanMantenimientoCorrectivoActual(Integer[] listProvincias, Integer[] listDistritos,Integer cod_cate,Integer num_anios, Boolean reclamo) throws Exception;

    public String generarPlanMantenimientoCorrectivoActual(Integer[] listProvincias, Integer[] listDistritos,Integer cod_cate,Integer num_anios, Boolean reclamo,Integer cantidad) throws Exception;

    public String generarPlanMantenimientoActual(Integer[] listProvincias, Integer[] listDistritos, Integer cod_sector, Integer cod_cate, Integer cod_urba, Integer cod_calle, Integer meses, Integer anio, String id_marca, Integer id_diametro, Integer volumen, Integer id_grupo, Integer cantidad) throws RuntimeException;

    public int obtenerNumMedidorPlanMantenimientoActual(Integer[] listProvincias, Integer[] listDistritos, Integer cod_sector, Integer cod_cate, Integer cod_urba, Integer cod_calle, Integer meses, Integer anio, String id_marca, Integer id_diametro, Integer volumen, Integer id_grupo, Integer cantidad) throws RuntimeException;

    public List<TbDetallePlanMantenimiento> buscarDetallePlanMantenimiento(TbPlanMantenimiento tbPlanMantenimiento) throws Exception;
}
