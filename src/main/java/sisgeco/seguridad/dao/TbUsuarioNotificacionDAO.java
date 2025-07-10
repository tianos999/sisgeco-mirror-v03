/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package sisgeco.seguridad.dao;

import java.util.List;

import org.hibernate.Session;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;
import org.springframework.stereotype.Service;

import comercial.helper.Sesion;
import net.sf.json.JSONArray;
import net.sf.json.JSONObject;
import sisgeco.seguridad.dao.entity.TbUsuarioNotificacionFacadeLocal;
import sisgeco.seguridad.entity.TbUsuario;
import sisgeco.seguridad.entity.TbUsuarioNotificacion;
import sisgeco.seguridad.entity.TbUsuarioNotificacionPK;
import sisgeco.seguridad.to.TO_Respuesta;

/**
 *
 * @author Luis Gabriel
 */
@Repository
public class TbUsuarioNotificacionDAO {

    @Autowired
    private TbUsuarioNotificacionFacadeLocal tbUsuarioNotificacionFacadeLocal;

    //para TbUsuarioNotificacion
    public void crearTbUsuarioNotificacion(TbUsuarioNotificacion tbUsuarioNotificacion) throws Exception {
        Session sesion = null;
        try {
            sesion = Sesion.getSesionSisgecoSeguridad();
            this.tbUsuarioNotificacionFacadeLocal.create(sesion, tbUsuarioNotificacion);
        } catch (Exception e) {
            throw e;
        } finally {
            Sesion.cerrarSession(sesion);
        }
    }

    public void actualizarTbUsuarioNotificacion(TbUsuarioNotificacion tbUsuarioNotificacion) throws Exception {
        Session sesion = null;
        try {
            sesion = Sesion.getSesionSisgecoSeguridad();
            this.tbUsuarioNotificacionFacadeLocal.edit(sesion, tbUsuarioNotificacion);
        } catch (Exception e) {
            throw e;
        } finally {
            Sesion.cerrarSession(sesion);
        }
    }

    public void eliminarTbUsuarioNotificacion(TbUsuarioNotificacion tbUsuarioNotificacion) throws Exception {
        Session sesion = null;
        try {
            sesion = Sesion.getSesionSisgecoSeguridad();
            this.tbUsuarioNotificacionFacadeLocal.remove(sesion, tbUsuarioNotificacion);
        } catch (Exception e) {
            throw e;
        } finally {
            Sesion.cerrarSession(sesion);
        }
    }

    public TbUsuarioNotificacion buscartbUsuarioNotificacionByUsuarioTipoNotificacion(String idUsuario, String idTipoNotificacionT) throws Exception {

        Session sesion = null;
        try {
            sesion = Sesion.getSesionSisgecoSeguridad();
            return tbUsuarioNotificacionFacadeLocal.find(sesion, new TbUsuarioNotificacionPK(idUsuario, idTipoNotificacionT));
        } catch (Exception e) {
            throw e;
        } finally {
            Sesion.cerrarSession(sesion);
        }
    }

    public List<TbUsuarioNotificacion> buscarTodasNotificacionByUsuario(TbUsuario tbUsuario) throws Exception {

        Session sesion = null;
        try {
            sesion = Sesion.getSesionSisgecoSeguridad();
            return tbUsuarioNotificacionFacadeLocal.listarTodosTbUsuarioNotificacionByIdUsuario(sesion, tbUsuario);
        } catch (Exception e) {
            throw e;
        } finally {
            Sesion.cerrarSession(sesion);
        }
    }

    public TO_Respuesta buscarTodasNotificacionByUsuarioTO(TbUsuario tbUsuario) throws Exception {

        Session sesion = null;
        TO_Respuesta respuesta = new TO_Respuesta();
        JSONArray listadoNotificaciones = new JSONArray();
        try {
            sesion = Sesion.getSesionSisgecoSeguridad();
            List<TbUsuarioNotificacion> lista = tbUsuarioNotificacionFacadeLocal.listarTodosTbUsuarioNotificacionByIdUsuario(sesion, tbUsuario);
            if (!lista.isEmpty()) {
                for (TbUsuarioNotificacion notificacion : lista) {
                    JSONObject jsono = new JSONObject();
                    jsono.put("idTipoNotificacion", notificacion.getTbUsuarioNotificacionPK().getIdTipoNotificacionT());
                    jsono.put("observacion", notificacion.getObservacion());
                    listadoNotificaciones.add(jsono);
                }
                respuesta.setId(1);
                respuesta.setData(listadoNotificaciones.toString());
                respuesta.setMensaje("SE CARGARON NOTIFICACIONES DE USUARIO " + tbUsuario.getIdUsuario());
            } else {
                respuesta.setId(1);
                respuesta.setData("");
                respuesta.setMensaje("EL USUARIO " + tbUsuario.getIdUsuario() + " NO TIENE NOTIFICACIONES ASIGNADAS");
            }
        } catch (Exception e) {
            throw e;
        } finally {
            Sesion.cerrarSession(sesion);
        }
        return respuesta;
    }

}
