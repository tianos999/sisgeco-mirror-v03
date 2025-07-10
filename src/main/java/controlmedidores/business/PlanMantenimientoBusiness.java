/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package controlmedidores.business;

import comercial.entity.TbDetallePlanMantenimiento;
import comercial.entity.TbPlanMantenimiento;
import comercial.helper.Sesion;
import controlmedidores.dao.PlanMantenimientoDAOLocal;
import java.util.List;
import org.hibernate.Session;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class PlanMantenimientoBusiness implements PlanMantenimientoBusinessLocal {

    @Autowired
    private PlanMantenimientoDAOLocal planMantenimientoDAOLocal;

    @Override
    public String generarPlanMantenimientoActual(Integer[] listProvincias , Integer[] listDistritos, Integer cod_sector, Integer cod_cate,Integer cod_urba, Integer cod_calle, Integer meses, Integer anio,String id_marca,Integer id_diametro,Integer  volumen, Integer id_grupo , Integer cantidad) throws RuntimeException {
        String ban = null;
        Session session = null;
        try {
            session = Sesion.getSesionComercial();
            ban = planMantenimientoDAOLocal.generarPlanMantenimientoActual(session, listProvincias, listDistritos, cod_sector, cod_cate, cod_urba, cod_calle, meses, anio, id_marca, id_diametro, volumen, id_grupo, cantidad);
        } finally {
            Sesion.cerrarSession(session);
        }
        return ban;
    }

    @Override
    public int obtenerNumMedidorPlanMantenimientoActual(Integer[] listProvincias, Integer[] listDistritos, Integer cod_sector, Integer cod_cate, Integer cod_urba, Integer cod_calle, Integer meses, Integer anio, String id_marca, Integer id_diametro, Integer volumen, Integer id_grupo, Integer cantidad) throws RuntimeException {
        int ban = 0,banAnt=0;
        Session session = null;
        try {
            session = Sesion.getSesionComercial();
            for(int i=0;i<listProvincias.length;i++){                
                banAnt = planMantenimientoDAOLocal.obtenerNumMedidorPlanMantenimientoActual(session, listProvincias[i], listDistritos[i], cod_sector, cod_cate, cod_urba, cod_calle, meses, anio, id_marca, id_diametro, volumen, id_grupo, cantidad);
                ban+=banAnt;
                if(ban>=cantidad)return cantidad;
            }
        } finally {
            Sesion.cerrarSession(session);
        }
        return ban;
    }

    @Override
    public int obtenerNumMedidorPlanMantenimientoCorrectivoActual(Integer[] listProvincias, Integer[] listDistritos,
            Integer cod_cate,Integer num_anios, Boolean reclamo) throws Exception {
        int ban = 0;
        Session session = null;
        try {
            session = Sesion.getSesionComercial();            
            for(int i=0;i<listProvincias.length;i++){                
                ban += planMantenimientoDAOLocal.obtenerNumMedidorPlanMantenimientoCorrectivoActual(session, listProvincias[i], listDistritos[i], cod_cate, num_anios, reclamo);
            }
        } finally {
            Sesion.cerrarSession(session);
        }
        return ban;
    }

    @Override
    public String generarPlanMantenimientoCorrectivoActual(Integer[] listProvincias, Integer[] listDistritos,Integer cod_cate,Integer num_anios, Boolean reclamo,Integer cantidad) throws Exception {
        String ban = "";
        Session session = null;
        try {
            session = Sesion.getSesionComercial();
            ban = planMantenimientoDAOLocal.generarPlanMantenimientoCorrectivoActual(session, listProvincias, listDistritos, cod_cate, num_anios, reclamo,cantidad);
        } finally {
            Sesion.cerrarSession(session);
        }
        return ban;
    }

    @Override
    public String eliminarPlanMantenimiento(TbPlanMantenimiento tbPlanMantenimiento) throws Exception {
        String ban = "";
        Session session = null;
        try {
            session = Sesion.getSesionComercial();
            ban = planMantenimientoDAOLocal.eliminarPlanMantenimiento(session, tbPlanMantenimiento);
        } finally {
            Sesion.cerrarSession(session);
        }
        return ban;
    }

    @Override
    public List<TbDetallePlanMantenimiento> buscarDetallePlanMantenimiento(TbPlanMantenimiento tbPlanMantenimiento) throws Exception {
        List<TbDetallePlanMantenimiento> lista = null;
        Session session = null;
        try {
            session = Sesion.getSesionComercial();
            lista = planMantenimientoDAOLocal.buscarDetallePlanMantenimiento(session, tbPlanMantenimiento);
        } finally {
            Sesion.cerrarSession(session);
        }
        return lista;
    }
}
