/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package sisgeco.seguridad.facade;

import java.util.ArrayList;
import java.util.List;

import org.springframework.security.core.GrantedAuthority;
import org.springframework.stereotype.Service;

import comercial.entity.TbNotificacionSisgeco;
import pojo.Usuario;
import seguridad.pojo.se_TableBeanBinding_UsuariosPorSistema;
import sisgeco.seguridad.bussiness.BussinessSeguridadLocal;
import sisgeco.seguridad.entity.TbMotivoBloqueo;
import sisgeco.seguridad.entity.TbRoles;
import sisgeco.seguridad.entity.TbRolesPredeterminados;
import sisgeco.seguridad.entity.TbSistema;
import sisgeco.seguridad.entity.TbSolicitudesCambioContrasena;
import sisgeco.seguridad.entity.TbUsuario;
import sisgeco.seguridad.entity.TbUsuarioZonal;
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
public class FacadeSeguridad implements FacadeSeguridadLocal {

    @Override
    public TbSistema buscarTbSistema(int codigo) throws Exception {
        return bussinessStmasLocal.buscarTbSistema(codigo);
    }

    @Override
    public boolean registrarTbSistema(TbSistema tbSistema) throws Exception {
        return bussinessStmasLocal.registrarTbSistema(tbSistema);
    }

    @Override
    public boolean actualizarTbSistema(TbSistema tbSistema) throws Exception {
        return bussinessStmasLocal.actualizarTbSistema(tbSistema);
    }

    @Override
    public List<TbSistema> obtenerListaStmas() throws Exception {
        return bussinessStmasLocal.obtenerListaStmas();
    }

    @Override
    public List<TbRoles> obtenerListaRoles() throws Exception {
        return bussinessStmasLocal.obtenerListaRoles();
    }

    @Override
    public List<TbRoles> obtenerListaRolesStma(Integer idSistema) {
        return bussinessStmasLocal.obtenerListaRolesStma(idSistema);
    }

    @Override
    public void registrarRol(TbRoles tbRoles) throws Exception {
        bussinessStmasLocal.registrarRol(tbRoles);
    }

    @Override
    public boolean buscarCodRol(Long codRolPadre) {
        return bussinessStmasLocal.buscarCodRol(codRolPadre);
    }

    @Override
    public TbRoles obtenerRol(Long rolPadre) {
        return bussinessStmasLocal.obtenerRol(rolPadre);
    }

    @Override
    public boolean registraUsuario(TbUsuario tbUsuario) throws Exception {
        return bussinessStmasLocal.registraUsuario(tbUsuario);
    }

    @Override
    public TbUsuario buscarTbUsuario(String idUsuario) throws Exception {
        return bussinessStmasLocal.buscarTbUsuario(idUsuario);
    }

    @Override
    public List<UsuarioPojo> obtenerListaUsuarios() {
        return bussinessStmasLocal.obtenerListaUsuarios();
    }

    @Override
    public List<TbUsuario> obtenerTodosUsuarios() {
        return bussinessStmasLocal.obtenerTodosUsuarios();
    }

    @Override
    public UsuarioPojo buscarUsuario(String idUsuario) throws Exception {
        return bussinessStmasLocal.buscarUsuario(idUsuario);
    }

    @Override
    public boolean actualizaUsuario(TbUsuario tbUsuario) throws Exception {
        return bussinessStmasLocal.actualizaUsuario(tbUsuario);
    }
    public BussinessSeguridadLocal bussinessStmasLocal;

    public BussinessSeguridadLocal getBussinessStmasLocal() {
        return bussinessStmasLocal;
    }

    public void setBussinessStmasLocal(BussinessSeguridadLocal bussinessStmasLocal) {
        this.bussinessStmasLocal = bussinessStmasLocal;
    }

    @Override
    public List<TbRolesPredeterminados> obtenerListaRolesPredeterminados() throws Exception {
        return bussinessStmasLocal.obtenerListaRolesPredeterminados();
    }

    @Override
    public TbRolesPredeterminados registrarRolPredeterminado(TbRolesPredeterminados tbRolPredeterminado) throws Exception {
        return bussinessStmasLocal.registrarRolPredeterminado(tbRolPredeterminado);
    }

    @Override
    public TbRolesPredeterminados buscartbRolPredeterminado(int idRolPredeterminado) throws Exception {

        return bussinessStmasLocal.buscarTbRolPredeterminado(idRolPredeterminado);

    }

    @Override
    public void actualizaRolPredeterminado(ObjetoRolPredeterminado objetoRolPredeterminado) throws Exception {
        bussinessStmasLocal.actualizaRolPredeterminado(objetoRolPredeterminado);
    }

    @Override
    public ObjetoRolPredeterminadoTO buscarObjetoRolPredeterminadoTO(int idRolPredeterminado) throws Exception {
        return bussinessStmasLocal.buscarObjetoRolPredeterminadoTO(idRolPredeterminado);
    }

    @Override
    public ArrayList<Rol> buscarRoles() {
        return bussinessStmasLocal.buscarRoles();
    }

    @Override
    public Rol buscarRol(Long numRol) {
        return bussinessStmasLocal.buscarRol(numRol);
    }

    @Override
    public void actualizarTbRol(TbRoles tbRoles) throws Exception {
        bussinessStmasLocal.actualizarTbRol(tbRoles);
    }

    @Override
    public void asignarRoles(String idUsuario, Integer numRolPredeterminado) throws Exception {
        bussinessStmasLocal.asignarRoles(idUsuario, numRolPredeterminado);
    }

    @Override
    public TbMotivoBloqueo buscarTbMotivoBloqueo(Long nroMotivoBloqueo) throws Exception {
        return bussinessStmasLocal.buscarTbMotivoBloqueo(nroMotivoBloqueo);
    }

    @Override
    public void registrarTbMotivoBloqueo(TbMotivoBloqueo tbMotivo) throws Exception {
        bussinessStmasLocal.registrarTbMotivoBloqueo(tbMotivo);
    }

    @Override
    public void actualizarTbMotivoBloqueo(TbMotivoBloqueo tbMotivo) throws Exception {
        bussinessStmasLocal.actualizarTbMotivoBloqueo(tbMotivo);
    }

    @Override
    public List<TbMotivoBloqueo> buscarListaTbMotivosBloqueo() throws Exception {

        return bussinessStmasLocal.buscarListaTbMotivosBloqueo();
    }

    @Override
    public List<TbSistema> buscarTbSistemas() throws Exception {
        return bussinessStmasLocal.buscarTbSistemas();
    }

    @Override
    public void asignarRoles(String idUsuario, ArrayList<TbRoles> listaTbRoles, String idUsuarioGrantAccess) throws Exception {
        bussinessStmasLocal.asignarRoles(idUsuario, listaTbRoles, idUsuarioGrantAccess);
    }

    @Override
    public ArrayList<UsuarioRol> buscarTbDetalleUsuarioRol(String idUsuario) throws Exception {
        return bussinessStmasLocal.buscarTbDetalleUsuarioRol(idUsuario);
    }

    @Override
    public List<? extends GrantedAuthority> buscarTbDetalleUsuarioRoles(String idUsuario) throws Exception {
        return bussinessStmasLocal.buscarTbDetalleUsuarioRoles(idUsuario);
    }

    @Override
    public List<se_TableBeanBinding_UsuariosPorSistema> listaUsuariosPorSistema(int sistema) throws Exception {
        return bussinessStmasLocal.listaUsuariosPorSistema(sistema);
    }

    @Override
    public List<se_TableBeanBinding_UsuariosPorSistema> listaUsuariosPorSistemaAndNumRol(int sistema, int numrol) throws Exception {
        return bussinessStmasLocal.listaUsuariosPorSistemaAndNumRol(sistema, numrol);
    }

    @Override
    public TbUsuarioZonal buscarZonalUsuario(String id) throws Exception {
        return bussinessStmasLocal.buscarZonalUsuario(id);
    }

    @Override
    public List<TbUsuario> obtenerUsuariosPorRol(int numRol) throws Exception {
        return bussinessStmasLocal.obtenerUsuariosPorRol(numRol);
    }

    @Override
    public List<TbRoles> obtenerRolesAsignadosUsuarioByIdUsuario(String dni) throws Exception {
        return bussinessStmasLocal.obtenerRolesAsignadosUsuarioByIdUsuario(dni);
    }

    @Override
    public boolean registrarCambioContrasenia(TbSolicitudesCambioContrasena tbSolicitudesCambioContrasena, TbUsuario idUsuario) throws Exception {
        return bussinessStmasLocal.registrarCambioContrasenia(tbSolicitudesCambioContrasena, idUsuario);
    }

    @Override
    public TbUsuario buscarUsuarioPorTokenSolicitudCambioContrasenia(String token) throws Exception {
        return bussinessStmasLocal.buscarUsuarioPorTokenSolicitudCambioContrasenia(token);
    }

    @Override
    public void insertarIngresoSalida(String idUsuario, String ip, String host, String mac, char ingresoSalida) throws Exception {
        bussinessStmasLocal.insertarIngresoSalida(idUsuario, ip, host, mac, ingresoSalida);
    }

    @Override
    public void insertarLogeosErroneos(String idUsuario, String ip, String host, String mac) throws Exception {
        bussinessStmasLocal.insertarLogeosErroneos(idUsuario, ip, host, mac);
    }

    @Override
    public List<Usuario> getListaUsuarioNotificar(String idTipoNotificacionT, int idProvincia, int idDistrito) throws Exception {
        return bussinessStmasLocal.getListaUsuarioNotificar(idTipoNotificacionT, idProvincia, idDistrito);
    }

    @Override
    public List<TbNotificacionSisgeco> obtenerNotificacionesSisgeco() throws Exception {
        return bussinessStmasLocal.obtenerNotificacionesSisgeco();
    }

    @Override
    public Boolean verificarPermisosSistemasbyUsuario(String dni, String sistemas) throws Exception {
        return bussinessStmasLocal.verificarPermisosSistemasbyUsuario(dni, sistemas);
    }

    @Override
    public void guardarNotificacionSisgeco(TbNotificacionSisgeco tbNotificacionSisgeco) throws Exception {
        bussinessStmasLocal.guardarNotificacionSisgeco(tbNotificacionSisgeco);
    }

    @Override
    public List<TbNotificacionSisgeco> obtenerListaNotificacionesSisgeco() throws Exception {
        return bussinessStmasLocal.obtenerListaNotificacionesSisgeco();
    }

    @Override
    public Boolean verificarPermisosByUsuarioRol(String dni, String idSpringSecurity) throws Exception {
        return bussinessStmasLocal.verificarPermisosByUsuarioRol(dni, idSpringSecurity);
    }
    
    @Override
    public List<Usuario> obtenerListaUsuariosByProvinciaDistrito(Integer idProvincia, Integer idDistrito) {
        return bussinessStmasLocal.obtenerListaUsuariosByProvinciaDistrito(idProvincia, idDistrito);
    }
    
    @Override
    public TO_UserSistema logeoUsuario_AplicacionDiferenteSISGECO(String idUsuario , String password) throws Exception{
        return bussinessStmasLocal.logeoUsuario_AplicacionDiferenteSISGECO(idUsuario, password);
    }
}
