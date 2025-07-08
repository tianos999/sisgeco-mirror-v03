/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package sisgeco.seguridad.delegate;

import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.stereotype.Service;

import comercial.entity.TbNotificacionSisgeco;
import helper.Funciones;
import pojo.Usuario;
import seguridad.pojo.PojoSeguridadMensaje;
import seguridad.pojo.se_TableBeanBinding_UsuariosPorSistema;
import seguridad.servicios.ServicioUsuario;
import sisgeco.seguridad.entity.TbMotivoBloqueo;
import sisgeco.seguridad.entity.TbRoles;
import sisgeco.seguridad.entity.TbRolesPredeterminados;
import sisgeco.seguridad.entity.TbSistema;
import sisgeco.seguridad.entity.TbSolicitudesCambioContrasena;
import sisgeco.seguridad.entity.TbUsuario;
import sisgeco.seguridad.entity.TbUsuarioZonal;
import sisgeco.seguridad.facade.FacadeSeguridadLocal;
import sisgeco.seguridad.pojo.ObjetoRolPredeterminado;
import sisgeco.seguridad.pojo.ObjetoRolPredeterminadoTO;
import sisgeco.seguridad.pojo.Rol;
import sisgeco.seguridad.pojo.UsuarioPojo;
import sisgeco.seguridad.pojo.UsuarioRol;
import to.TO_UserSistema;

/**
 *
 * @author cristina
 */
@Service
public class SeguridadDelegate {
	
	@Autowired
    ServicioUsuario servicioUsuario;

    public TbSistema buscarTbSistema(Integer codigo) throws Exception {

        return facadeStmasLocal.buscarTbSistema(codigo);
    }

    public boolean registrarTbSistema(TbSistema tbSistema) throws Exception {

        return facadeStmasLocal.registrarTbSistema(tbSistema);
    }

    public boolean actualizarTbSistema(TbSistema tbSistema) throws Exception {

        return facadeStmasLocal.actualizarTbSistema(tbSistema);
    }

    public List<TbSistema> obtenerListaStmas() throws Exception {
        return facadeStmasLocal.obtenerListaStmas();
    }

    public List<TbSistema> buscarTbSistemas() throws Exception {
        return facadeStmasLocal.buscarTbSistemas();
    }

    public List<TbRolesPredeterminados> obtenerListaRolesPredeterminados() throws Exception {
        return facadeStmasLocal.obtenerListaRolesPredeterminados();
    }

    public List<TbRoles> obtenerListaRoles() throws Exception {
        return facadeStmasLocal.obtenerListaRoles();
    }

    public List<TbRoles> obtenerListaRolesStma(Integer idSistema) {
        return facadeStmasLocal.obtenerListaRolesStma(idSistema);
    }

    public void registrarRol(TbRoles tbRoles) throws Exception {
        facadeStmasLocal.registrarRol(tbRoles);
    }

    public boolean buscarCodRol(Long codRolPadre) {
        return facadeStmasLocal.buscarCodRol(codRolPadre);
    }

    public TbRoles obtenerRol(Long rolPadre) {
        return facadeStmasLocal.obtenerRol(rolPadre);
    }

    public List<UsuarioPojo> obtenerListaUsuarios() {
        return facadeStmasLocal.obtenerListaUsuarios();
    }

    public List<TbUsuario> retonarTodosUsuarios() {
        return facadeStmasLocal.obtenerTodosUsuarios();
    }

    public boolean registraUsuario(TbUsuario tbUsuario) throws Exception {
        return facadeStmasLocal.registraUsuario(tbUsuario);
    }

    public TbUsuario buscarTbUsuario(String idUsuario) throws Exception {
        return facadeStmasLocal.buscarTbUsuario(idUsuario);
    }

    public TbUsuario buscarUsuarioPorCodigo(String idUsuario) throws Exception {
        return facadeStmasLocal.buscarTbUsuario(idUsuario);
    }

    public UsuarioPojo buscarUsuario(String idUsuario) throws Exception {
        return facadeStmasLocal.buscarUsuario(idUsuario);
    }

    public boolean actualizaUsuario(TbUsuario tbUsuario) throws Exception {
        return facadeStmasLocal.actualizaUsuario(tbUsuario);
    }

    public TbRolesPredeterminados registrarRolPredeterminado(TbRolesPredeterminados tbRolPredeterminado) throws Exception {
        return facadeStmasLocal.registrarRolPredeterminado(tbRolPredeterminado);
    }

    public ObjetoRolPredeterminadoTO buscarObjetoRolPredeterminadoTO(int idRolPredeterminado) throws Exception {
        return facadeStmasLocal.buscarObjetoRolPredeterminadoTO(idRolPredeterminado);
    }

    public TbRolesPredeterminados buscartbRolPredeterminado(int idRolPredeterminado) throws Exception {
        return facadeStmasLocal.buscartbRolPredeterminado(idRolPredeterminado);
    }

    public void actualizaRolPredeterminado(ObjetoRolPredeterminado objetoRolPredeterminado) throws Exception {
        facadeStmasLocal.actualizaRolPredeterminado(objetoRolPredeterminado);
    }

    public ArrayList<Rol> buscarRoles() {
        return facadeStmasLocal.buscarRoles();
    }

    public List<TbMotivoBloqueo> buscarListaTbMotivosBloqueo() throws Exception {
        return facadeStmasLocal.buscarListaTbMotivosBloqueo();
    }

    public Rol buscarRol(Long numRol) {
        return facadeStmasLocal.buscarRol(numRol);
    }

    public void actualizarTbRol(TbRoles tbRoles) throws Exception {
        facadeStmasLocal.actualizarTbRol(tbRoles);
    }

    public void asignarRoles(String idUsuario, Integer numRolPredeterminado) throws Exception {
        facadeStmasLocal.asignarRoles(idUsuario, numRolPredeterminado);
    }

    public TbMotivoBloqueo buscarTbMotivoBloqueo(Long nroMotivoBloqueo) throws Exception {
        return facadeStmasLocal.buscarTbMotivoBloqueo(nroMotivoBloqueo);
    }

    public void registrarTbMotivoBloqueo(TbMotivoBloqueo tbMotivo) throws Exception {
        facadeStmasLocal.registrarTbMotivoBloqueo(tbMotivo);
    }

    public void actualizarTbMotivoBloqueo(TbMotivoBloqueo tbMotivo) throws Exception {
        facadeStmasLocal.actualizarTbMotivoBloqueo(tbMotivo);
    }

    public void asignarRoles(String idUsuario, ArrayList<TbRoles> listaTbRoles, String idUsuarioGrantAccess) throws Exception {
        facadeStmasLocal.asignarRoles(idUsuario, listaTbRoles,idUsuarioGrantAccess);
    }
    FacadeSeguridadLocal facadeStmasLocal;

    public FacadeSeguridadLocal getFacadeStmasLocal() {
        return facadeStmasLocal;
    }

    public void setFacadeStmasLocal(FacadeSeguridadLocal facadeStmasLocal) {
        this.facadeStmasLocal = facadeStmasLocal;
    }

    public ArrayList<UsuarioRol> buscarTbDetalleUsuarioRol(String idUsuario) throws Exception {
        return facadeStmasLocal.buscarTbDetalleUsuarioRol(idUsuario);
    }

    public List<? extends GrantedAuthority> buscarTbDetalleUsuarioRoles(String idUsuario) throws Exception {
        return facadeStmasLocal.buscarTbDetalleUsuarioRoles(idUsuario);
    }

    /*
     Metodo que loguea al usuario en la BD
     */
    public int loguearUsuario(String usuario, String jsessionid) throws SQLException {
        boolean a = false;
        TbUsuario usuarioSession = null;
        if (usuario == null) {
            usuarioSession = servicioUsuario.getUsuario();
        } else {
            try {
                usuarioSession = facadeStmasLocal.buscarTbUsuario(usuario);
            } catch (Exception ex) {
                verlog.warn("loguearUsuario(No se encontro usuario en BD)", ex);
            }
        }
        verlog.debug("usuarioSession = " + usuarioSession);
        if (usuarioSession != null) {
            usuarioSession.setFlagSesionIniciada(true);
            usuarioSession.setJsessionid(jsessionid);
            try {
                a = servicioUsuario.getMiGestionDelegateSeguridad().actualizaUsuario(usuarioSession);
                verlog.debug("loguearUsuario(Usuario logueado exitosamente)");
            } catch (Exception ex) {
                verlog.warn("loguearUsuario", ex);
            }
        }
        return a == true ? 1 : 0;
    }
    /*
     Metodo que desloguea al usuario en la BD
     */
    public void loguearUsuario(String usuario, String ipUsuario, String hostUsuario, String macUsuario) throws SQLException {
        TbUsuario usuarioSession = null;
        char ingresoSalida = 0;
        if (usuario == null) {
            usuarioSession = servicioUsuario.getUsuario();
        } else {
            try {
                usuarioSession = buscarTbUsuario(usuario);
            } catch (Exception ex) {
                verlog.info("====>LoguearUsuario(No se encontro usuario en BD)", ex);
            }
        }
        if (usuarioSession != null) {
            try {
                ingresoSalida = '1'; // 1: INGRESO
                this.facadeStmasLocal.insertarIngresoSalida(usuarioSession.getIdUsuario(),
                        ipUsuario != null ? ipUsuario : "",
                        hostUsuario != null ? hostUsuario : "",
                        macUsuario != null ? macUsuario : "",
                        ingresoSalida);

            } catch (Exception ex) {
                verlog.warn("====>LloguearUsuario", ex);
            }
        }
    }
    
    public void desloguearUsuario(String usuario, String ipUsuario, String hostUsuario, String macUsuario) throws SQLException {
        TbUsuario usuarioSession = null;
        char ingresoSalida = 0;
        if (usuario == null) {
            usuarioSession = servicioUsuario.getUsuario();
        } else {
            try {
                usuarioSession = buscarTbUsuario(usuario);
            } catch (Exception ex) {
                verlog.warn("desloguearUsuario(No se encontro usuario en BD)", ex);
            }
        }
        if (usuarioSession != null /*&& usuarioSession.getFlagSesionIniciada()*/) {
            usuarioSession.setFlagSesionIniciada(false);
            usuarioSession.setJsessionid("");
            try {
                actualizaUsuario(usuarioSession);
                ingresoSalida = '2'; // 2: SALIDA
                this.facadeStmasLocal.insertarIngresoSalida(usuarioSession.getIdUsuario(),
                        ipUsuario != null ? ipUsuario : "",
                        hostUsuario != null ? hostUsuario : "",
                        macUsuario != null ? macUsuario : "",
                        ingresoSalida);

            } catch (Exception ex) {
                verlog.warn("desloguearUsuario", ex);
            }
        }
    }
    /*
     Desloguea a todos los usuarios de la BD
     */

    public void desloguearTodosUsuarios() {
        TbUsuario usuarioSession = null;
        List<TbUsuario> usuarios = retonarTodosUsuarios();
        for (TbUsuario tu : usuarios) {
            tu.setFlagSesionIniciada(false);
            tu.setJsessionid("");
            try {
                actualizaUsuario(tu);
            } catch (Exception ex) {
                verlog.warn("desloguearTodosUsuarios", ex);
            }
        }
        verlog.debug("Todos los Usuario Deslogueados");
    }

    public PojoSeguridadMensaje verificarUsuario(String id, String password) throws Exception {
        PojoSeguridadMensaje rpta = new PojoSeguridadMensaje();
        rpta.setBan(0);
        TbUsuario usuario = buscarTbUsuario(id);
        if (usuario.getContrasena().trim().equals(Funciones.convierteToMD5(password).trim())) {
            if (usuario.getFlagSesionIniciada()) {
                rpta.setMensaje("Usuario ya ha Iniciado Sesión");
            } else if (usuario.getFlagHabilitado()) {
                rpta.setBan(1);
                rpta.setMensaje("Login Exitoso");
            } else {
                rpta.setMensaje("Usuario Deshabilitado");
            }
        } else {
            rpta.setMensaje("Usuario o Contrasena Incorrecta");
        }
        return rpta;
    }

    public TbUsuarioZonal buscarZonalUsuario(String id) throws Exception {
        return facadeStmasLocal.buscarZonalUsuario(id);
    }

    public List<se_TableBeanBinding_UsuariosPorSistema> listaUsuariosPorSistema(int sistema) throws Exception {
        return facadeStmasLocal.listaUsuariosPorSistema(sistema);
    }

    public List<se_TableBeanBinding_UsuariosPorSistema> listaUsuariosPorSistemaAndNumRol(int sistema, int numrol) throws Exception {
        return facadeStmasLocal.listaUsuariosPorSistemaAndNumRol(sistema, numrol);
    }

    public List<TbUsuario> obtenerUsuariosPorRol(int numRol) throws Exception {
        return facadeStmasLocal.obtenerUsuariosPorRol(numRol);
    }

    public List<TbRoles> obtenerRolesAsignadosUsuarioByIdUsuario(String dni) throws Exception {
        return facadeStmasLocal.obtenerRolesAsignadosUsuarioByIdUsuario(dni);
    }
    private static Logger verlog = LoggerFactory.getLogger(SeguridadDelegate.class);

    public boolean registrarCambioContrasenia(TbSolicitudesCambioContrasena tbSolicitudesCambioContrasena, TbUsuario idUsuario) throws Exception {
        return facadeStmasLocal.registrarCambioContrasenia(tbSolicitudesCambioContrasena, idUsuario);
    }

    public TbUsuario buscarUsuarioPorTokenSolicitudCambioContrasenia(String token) throws Exception {
        return facadeStmasLocal.buscarUsuarioPorTokenSolicitudCambioContrasenia(token);
    }

    public void insertarIngresoSalida(String idUsuario, String ip, String host, String mac, char ingresoSalida) throws Exception {
        facadeStmasLocal.insertarIngresoSalida(idUsuario, ip, host, mac, ingresoSalida);
    }

    public void insertarLogeosErroneos(String idUsuario, String ip, String host, String mac) throws Exception {
        facadeStmasLocal.insertarLogeosErroneos(idUsuario, ip, host, mac);
    }
    
    public List<Usuario> getListaUsuarioNotificar(String idTipoNotificacionT, int idProvincia, int idDistrito) throws Exception {
        return facadeStmasLocal.getListaUsuarioNotificar(idTipoNotificacionT, idProvincia, idDistrito);
    }

    public List<TbNotificacionSisgeco> obtenerNotificacionesSisgeco() throws Exception {
        return facadeStmasLocal.obtenerNotificacionesSisgeco();
    }
    
    public Boolean verificarPermisosSistemasbyUsuario(String dni, String sistemas) throws Exception {
        return facadeStmasLocal.verificarPermisosSistemasbyUsuario(dni, sistemas);
    }
   
    public void guardarNotificacionSisgeco(TbNotificacionSisgeco tbNotificacionSisgeco) throws Exception {
        facadeStmasLocal.guardarNotificacionSisgeco(tbNotificacionSisgeco);
    }
    
    public List<TbNotificacionSisgeco> obtenerListaNotificacionesSisgeco() throws Exception {
        return facadeStmasLocal.obtenerListaNotificacionesSisgeco();
    }
    
    public Boolean verificarPermisosByUsuarioRol(String dni, String idSpringSecurity) throws Exception {
        return facadeStmasLocal.verificarPermisosByUsuarioRol(dni, idSpringSecurity);
    }
   
    public List<Usuario> obtenerListaUsuariosByProvinciaDistrito(Integer idProvincia, Integer idDistrito) {
        return facadeStmasLocal.obtenerListaUsuariosByProvinciaDistrito(idProvincia, idDistrito);
    }
    
    public TO_UserSistema logeoUsuario_AplicacionDiferenteSISGECO(String idUsuario , String password) throws Exception{
        return facadeStmasLocal.logeoUsuario_AplicacionDiferenteSISGECO(idUsuario, password);
    }
}