/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package mac.dao;

import java.util.ArrayList;
import java.util.List;

import org.hibernate.HibernateException;
import org.hibernate.Session;
import org.springframework.beans.factory.annotation.Autowired;

import comercial.dao.entity.TbProgramaMantenimientoObrasActividadesFacadeLocal;
import comercial.dao.entity.TbProgramaMantenimientoObrasFacadeLocal;
import comercial.entity.TbProgramaMantenimientoObras;
import comercial.entity.TbProgramaMantenimientoObrasActividades;
import comercial.helper.Sesion;
import helper.Fecha;
import jakarta.persistence.criteria.CriteriaBuilder;
import jakarta.persistence.criteria.CriteriaQuery;
import jakarta.persistence.criteria.Predicate;
import jakarta.persistence.criteria.Root;
import net.sf.json.JSONArray;
import net.sf.json.JSONObject;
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
            
            
            CriteriaBuilder cb = sesion.getCriteriaBuilder();
            CriteriaQuery<TbProgramaMantenimientoObras> cq = cb.createQuery(TbProgramaMantenimientoObras.class);
            Root<TbProgramaMantenimientoObras> root = cq.from(TbProgramaMantenimientoObras.class);

            cq.select(root)
              .where(
                  cb.equal(root.get("idProvincia"), idProvincia),
                  cb.equal(root.get("idDistrito"), idDistrito)
              )
              .orderBy(cb.asc(root.get("idCorrProgramaMantenimientoObras")));

            listaProgramas = sesion.createQuery(cq).getResultList();
            
            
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

    public TO_Respuesta obtenerProgramasDeMantenimientoyObrasByProvinciaDistritoTipoEstado(
            String idProvincia, String idDistrito, String tipoPrograma, String estadoPrograma) {
        Session sesion = null;
        TO_Respuesta respuesta = new TO_Respuesta();
        JSONArray listadoPrograma = new JSONArray();
        try {
            sesion = Sesion.getSesionComercial();
            CriteriaBuilder cb = sesion.getCriteriaBuilder();
            CriteriaQuery<TbProgramaMantenimientoObras> cq = cb.createQuery(TbProgramaMantenimientoObras.class);
            Root<TbProgramaMantenimientoObras> root = cq.from(TbProgramaMantenimientoObras.class);

            List<Predicate> predicates = new ArrayList<>();
            predicates.add(cb.equal(root.get("idProvincia"), idProvincia));
            predicates.add(cb.equal(root.get("idDistrito"), idDistrito));
            if (!"0".equals(tipoPrograma)) {
                predicates.add(cb.equal(root.get("idTipoProgramaT"), tipoPrograma));
            }
            if (!"0".equals(estadoPrograma)) {
                predicates.add(cb.equal(root.get("idEstadoProgramaMantenimientoObrasT"), estadoPrograma));
            }

            cq.select(root)
                .where(cb.and(predicates.toArray(new Predicate[0])))
                .orderBy(cb.asc(root.get("idCorrProgramaMantenimientoObras")));

            List<TbProgramaMantenimientoObras> listaProgramas = sesion.createQuery(cq).getResultList();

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
            
            CriteriaBuilder cb = sesion.getCriteriaBuilder();
            CriteriaQuery<TbProgramaMantenimientoObrasActividades> cq = cb.createQuery(TbProgramaMantenimientoObrasActividades.class);
            Root<TbProgramaMantenimientoObrasActividades> root = cq.from(TbProgramaMantenimientoObrasActividades.class);

            cq.select(root)
              .where(cb.equal(root.get("idCorrProgramaMantenimientoObras"), idCorrPrograma))
              .orderBy(cb.asc(root.get("idCorrProgramaMantenimientoObrasActividades")));

            listaActividadesProgramas = sesion.createQuery(cq).getResultList();
            
            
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
