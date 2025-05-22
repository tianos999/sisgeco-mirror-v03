/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package mac.dao;

import comercial.dao.entity.TbProgramaMantenimientoObrasActividadesFacadeLocal;
import comercial.dao.entity.TbProgramaMantenimientoObrasFacadeLocal;
import comercial.entity.TbProgramaMantenimientoObras;
import comercial.entity.TbProgramaMantenimientoObrasActividades;
import comercial.helper.Sesion;
import helper.Fecha;
import java.util.ArrayList;
import java.util.List;
import net.sf.json.JSONArray;
import net.sf.json.JSONObject;
import org.apache.tomcat.util.log.SystemLogHandler;
import org.hibernate.Criteria;
import org.hibernate.HibernateException;
import org.hibernate.Session;
import org.hibernate.criterion.Order;
import org.hibernate.criterion.Restrictions;
import org.springframework.beans.factory.annotation.Autowired;
import to.TO_Respuesta;

/**
 *
 * @author Luis Gabriel
 */
public class AdministrarProgramaMantenimientoyObrasDAO {

    @Autowired
    private TbProgramaMantenimientoObrasFacadeLocal tbProgramaMantenimientoObrasFacadeLocal;
    @Autowired
    private TbProgramaMantenimientoObrasActividadesFacadeLocal tbProgramaMantenimientoObrasActividadesFacadeLocal;

    //para TbProgramaMantenimientoObras
    public void crearProgramaMantenimientoObras(TbProgramaMantenimientoObras tbProgramaMantenimientoObras) throws Exception {
        Session sesion = null;
        try {
            sesion = Sesion.getSesionComercial();
            this.tbProgramaMantenimientoObrasFacadeLocal.create(sesion, tbProgramaMantenimientoObras);
        } catch (Exception e) {
            throw e;
        } finally {
            Sesion.cerrarSession(sesion);
        }

    }

    public void actualizarProgramaMantenimientoObras(TbProgramaMantenimientoObras tbProgramaMantenimientoObras) throws Exception {
        Session sesion = null;
        try {
            sesion = Sesion.getSesionComercial();
            this.tbProgramaMantenimientoObrasFacadeLocal.edit(sesion, tbProgramaMantenimientoObras);
        } catch (Exception e) {
            throw e;
        } finally {
            Sesion.cerrarSession(sesion);
        }

    }

    public void eliminarProgramaMantenimientoObras(Session s, TbProgramaMantenimientoObras tbProgramaMantenimientoObras) throws Exception {
        Session sesion = null;
        try {
            sesion = Sesion.getSesionComercial();
            this.tbProgramaMantenimientoObrasFacadeLocal.remove(sesion, tbProgramaMantenimientoObras);
        } catch (Exception e) {
            throw e;
        } finally {
            Sesion.cerrarSession(sesion);
        }
    }

    public TbProgramaMantenimientoObras buscarProgramaMantenimientoObrasByIdCorrPrograma(Long idCorrPrograma) throws Exception {

        Session sesion = null;
        try {
            sesion = Sesion.getSesionComercial();
            return tbProgramaMantenimientoObrasFacadeLocal.find(sesion, idCorrPrograma);
        } catch (Exception e) {
            throw e;
        } finally {
            Sesion.cerrarSession(sesion);
        }
    }
//deja de usarse por la funcion siguiente

    public TO_Respuesta obtenerProgramasDeMantenimientoyObrasByProvinciaDistrito(String idProvincia, String idDistrito) {
        Session sesion = null;
        List<TbProgramaMantenimientoObras> lista = new ArrayList<TbProgramaMantenimientoObras>();
        TO_Respuesta respuesta = new TO_Respuesta();
        JSONArray listadoPrograma = new JSONArray();
        try {
            sesion = Sesion.getSesionComercial();
            List<TbProgramaMantenimientoObras> listaProgramas;
            listaProgramas = sesion.createCriteria(TbProgramaMantenimientoObras.class)
                    .add(Restrictions.eq("idProvincia", idProvincia))
                    .add(Restrictions.eq("idDistrito", idDistrito))
                    .addOrder(Order.asc("idCorrProgramaMantenimientoObras")).list();
            if (!listaProgramas.isEmpty()) {
                for (TbProgramaMantenimientoObras pc : listaProgramas) {
                    JSONObject jsono = new JSONObject();
//                    System.out.println("ssssssidCorrPrograma=" + pc.getIdCorrProgramaMantenimientoObras());
                    jsono.put("idCorrPrograma", pc.getIdCorrProgramaMantenimientoObras());
                    jsono.put("nombrePrograma", pc.getNombrePrograma());
                    jsono.put("localizacion", pc.getDireccion());

                    switch (Integer.parseInt(pc.getIdEstadoProgramaMantenimientoObrasT())) {
                        case 1:
                            jsono.put("descEstado", "EN PROCESO");
                            break;
                        case 2:
                            jsono.put("descEstado", "CONCLUIDO");
                            break;
                    }
                    listadoPrograma.add(jsono);
                }
                respuesta.setId(1);
                respuesta.setData(listadoPrograma.toString());
                respuesta.setMensaje("SE ENCONTRO ELEMENTOS");
            } else {
//                System.out.println("Esta vacio");
                respuesta.setId(2);
                respuesta.setData("");
                respuesta.setMensaje("NO SE ENCONTRO ELEMENTOS");
            }

        } catch (HibernateException e) {
            throw e;
        } finally {
            Sesion.cerrarSession(sesion);
        }
        return respuesta;
    }

    public TO_Respuesta obtenerProgramasDeMantenimientoyObrasByProvinciaDistritoTipoEstado(String idProvincia, String idDistrito, String tipoPrograma, String estadoPrograma) {
        Session sesion = null;
        List<TbProgramaMantenimientoObras> lista = new ArrayList<TbProgramaMantenimientoObras>();
        TO_Respuesta respuesta = new TO_Respuesta();
        JSONArray listadoPrograma = new JSONArray();
        try {
            sesion = Sesion.getSesionComercial();
            List<TbProgramaMantenimientoObras> listaProgramas;
            //listaProgramas
            Criteria crit = sesion.createCriteria(TbProgramaMantenimientoObras.class)
                    .add(Restrictions.eq("idProvincia", idProvincia))
                    .add(Restrictions.eq("idDistrito", idDistrito));
//            System.out.println("tipoPrograma" + tipoPrograma);
            if (!tipoPrograma.equals("0")) {
                crit.add(Restrictions.eq("idTipoProgramaT", tipoPrograma));
//                System.out.println("tipoPrograma es diferente de cero");
            }
//            System.out.println("estadoPrograma" + estadoPrograma);
            if (!estadoPrograma.equals("0")) {
                crit.add(Restrictions.eq("idEstadoProgramaMantenimientoObrasT", estadoPrograma));
//                System.out.println("estadoPrograma es diferente de cero");
            }
            crit.addOrder(Order.asc("idCorrProgramaMantenimientoObras"));
            listaProgramas = crit.list();
            if (!listaProgramas.isEmpty()) {
                for (TbProgramaMantenimientoObras pc : listaProgramas) {
                    JSONObject jsono = new JSONObject();
                    jsono.put("idCorrPrograma", pc.getIdCorrProgramaMantenimientoObras());
                    jsono.put("nombrePrograma", pc.getNombrePrograma());
                    jsono.put("localizacion", pc.getDireccion());

                    switch (Integer.parseInt(pc.getIdEstadoProgramaMantenimientoObrasT())) {
                        case 1:
                            jsono.put("descEstado", "EN PROCESO");
                            break;
                        case 2:
                            jsono.put("descEstado", "CONCLUIDO");
                            break;
                    }
                    switch (Integer.parseInt(pc.getIdTipoProgramaT())) {
                        case 1:
                            jsono.put("descTipo", "MANTENIMIENTO");
                            break;
                        case 2:
                            jsono.put("descTipo", "OBRAS");
                            break;
                    }
                    listadoPrograma.add(jsono);
                }
                respuesta.setId(1);
                respuesta.setData(listadoPrograma.toString());
                respuesta.setMensaje("SE ENCONTRO ELEMENTOS");
            } else {
//                System.out.println("Esta vacio");
                respuesta.setId(2);
                respuesta.setData("");
                respuesta.setMensaje("NO SE ENCONTRO ELEMENTOS");
            }

        } catch (HibernateException e) {
            throw e;
        } finally {
            Sesion.cerrarSession(sesion);
        }
        return respuesta;
    }
    //para TbProgramaMantenimientoObrasActividades

    public void crearProgramaMantenimientoObrasActividades(TbProgramaMantenimientoObrasActividades tbProgramaMantenimientoObrasActividades) throws Exception {
        Session sesion = null;
        try {
            sesion = Sesion.getSesionComercial();
            this.tbProgramaMantenimientoObrasActividadesFacadeLocal.create(sesion, tbProgramaMantenimientoObrasActividades);
        } catch (Exception e) {
            throw e;
        } finally {
            Sesion.cerrarSession(sesion);
        }

    }

    public void actualizarTbProgramaMantenimientoObrasActividades(TbProgramaMantenimientoObrasActividades tbProgramaMantenimientoObrasActividades) throws Exception {
        Session sesion = null;
        try {
            sesion = Sesion.getSesionComercial();
            this.tbProgramaMantenimientoObrasActividadesFacadeLocal.edit(sesion, tbProgramaMantenimientoObrasActividades);
        } catch (Exception e) {
            throw e;
        } finally {
            Sesion.cerrarSession(sesion);
        }

    }

    public void eliminarProgramaMantenimientoObrasActividades(Session s, TbProgramaMantenimientoObrasActividades tbProgramaMantenimientoObrasActividades) throws Exception {
        Session sesion = null;
        try {
            sesion = Sesion.getSesionComercial();
            this.tbProgramaMantenimientoObrasActividadesFacadeLocal.remove(sesion, tbProgramaMantenimientoObrasActividades);
        } catch (Exception e) {
            throw e;
        } finally {
            Sesion.cerrarSession(sesion);
        }
    }

    public TbProgramaMantenimientoObrasActividades buscarProgramaMantenimientoObrasActividadesByIdCodigoPunto(Long idCorrProgramaMantenimientoObrasActividades) throws Exception {

        Session sesion = null;
        try {
            sesion = Sesion.getSesionComercial();
            return tbProgramaMantenimientoObrasActividadesFacadeLocal.find(sesion, idCorrProgramaMantenimientoObrasActividades);
        } catch (Exception e) {
            throw e;
        } finally {
            Sesion.cerrarSession(sesion);
        }
    }

    public TO_Respuesta obtenerActividadesProgramaDeMantenimientoyObrasByIdCorrPrograma(TbProgramaMantenimientoObras idCorrPrograma) {
        Session sesion = null;
        List<TbProgramaMantenimientoObrasActividades> lista = new ArrayList<TbProgramaMantenimientoObrasActividades>();
        TO_Respuesta respuesta = new TO_Respuesta();
        JSONArray listadoActividadesPrograma = new JSONArray();
        try {
            sesion = Sesion.getSesionComercial();
            List<TbProgramaMantenimientoObrasActividades> listaActividadesProgramas;
            listaActividadesProgramas = sesion.createCriteria(TbProgramaMantenimientoObrasActividades.class)
                    .add(Restrictions.eq("idCorrProgramaMantenimientoObras", idCorrPrograma))
                    .addOrder(Order.asc("idCorrProgramaMantenimientoObrasActividades")).list();
            if (!listaActividadesProgramas.isEmpty()) {
                for (TbProgramaMantenimientoObrasActividades pa : listaActividadesProgramas) {
                    JSONObject jsono = new JSONObject();
//                    System.out.println("id=" + pa.getIdCorrProgramaMantenimientoObrasActividades());
                    jsono.put("id", pa.getIdCorrProgramaMantenimientoObrasActividades());
                    jsono.put("fecha", new Fecha(pa.getFechaInicio(), Fecha.DATE_FORMAT_DEFAULT).getFecha());
                    jsono.put("descripcion", pa.getDescripcion());
                    jsono.put("fecha_prevista_fin",(pa.getFechaPrevistaFin()!=null?(new Fecha(pa.getFechaPrevistaFin(), Fecha.DATE_FORMAT_DEFAULT).getFecha()):(""))); 
                    if (pa.getFechaFin() != null) {
                        jsono.put("fecha_fin", new Fecha(pa.getFechaFin(), Fecha.DATE_FORMAT_DEFAULT).getFecha());
                    } else {
                        jsono.put("fecha_fin", pa.getFechaFin());
                    }
                    jsono.put("observaciones", pa.getObservacion());

                    listadoActividadesPrograma.add(jsono);
                }
                respuesta.setId(1);
                respuesta.setData(listadoActividadesPrograma.toString());
                respuesta.setMensaje("SE ENCONTRO ELEMENTOS");
            } else {
//                System.out.println("Esta vacio");
                respuesta.setId(2);
                respuesta.setData("");
                respuesta.setMensaje("NO SE ENCONTRO ELEMENTOS");
            }

        } catch (HibernateException e) {
            throw e;
        } finally {
            Sesion.cerrarSession(sesion);
        }
        return respuesta;
    }
}
