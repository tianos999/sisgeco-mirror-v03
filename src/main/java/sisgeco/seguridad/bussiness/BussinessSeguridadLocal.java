/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package sisgeco.seguridad.bussiness;

import java.util.ArrayList;
import java.util.List;

import org.springframework.security.core.GrantedAuthority;

import comercial.entity.TbNotificacionSisgeco;
import pojo.Usuario;
import seguridad.pojo.se_TableBeanBinding_UsuariosPorSistema;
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
public interface BussinessSeguridadLocal {

    public List<TbRoles> obtenerListaRoles() throws Exception;

    public TbSistema buscarTbSistema(Integer codigo) throws Exception;

    public boolean registrarTbSistema(TbSistema tbSistema) throws Exception;

    public List<TbSistema> obtenerListaStmas() throws Exception;

    public boolean actualizarTbSistema(TbSistema tbSistema) throws Exception;

    public List<TbRoles> obtenerListaRolesStma(Integer idSistema);

    public void registrarRol(TbRoles tbRoles) throws Exception;

    public boolean buscarCodRol(Long codRolPadre);

    public TbRoles obtenerRol(Long rolPadre);

    public List<UsuarioPojo> obtenerListaUsuarios();

    public List<TbUsuario> obtenerTodosUsuarios();
    
    public boolean registraUsuario(TbUsuario tbUsuario) throws Exception;

    public TbUsuario buscarTbUsuario(String idUsuario) throws Exception;

    public boolean actualizaUsuario(TbUsuario tbUsuario) throws Exception;

    public UsuarioPojo buscarUsuario(String idUsuario) throws Exception;

    public List<TbRolesPredeterminados> obtenerListaRolesPredeterminados() throws Exception;

    public TbRolesPredeterminados registrarRolPredeterminado(TbRolesPredeterminados tbRolPredeterminado) throws Exception;

    public TbRolesPredeterminados buscarTbRolPredeterminado(int idRolPredeterminado) throws Exception;

    public void actualizaRolPredeterminado(ObjetoRolPredeterminado objetoRolPredeterminado) throws Exception;

    public ObjetoRolPredeterminadoTO buscarObjetoRolPredeterminadoTO(int idRolPredeterminado) throws Exception;

    public ArrayList<Rol> buscarRoles();

    public Rol buscarRol(Long numRol);

    public void actualizarTbRol(TbRoles tbRoles) throws Exception;

    public void asignarRoles(String idUsuario, Integer numRolPredeterminado) throws Exception;

    public TbMotivoBloqueo buscarTbMotivoBloqueo(Long nroMotivoBloqueo) throws Exception;

    public void registrarTbMotivoBloqueo(TbMotivoBloqueo tbMotivo) throws Exception;

    public void actualizarTbMotivoBloqueo(TbMotivoBloqueo tbMotivo) throws Exception;

    public List<TbMotivoBloqueo> buscarListaTbMotivosBloqueo() throws Exception;

    public List<TbSistema> buscarTbSistemas() throws Exception;

    public void asignarRoles(String idUsuario, ArrayList<TbRoles> listaTbRoles, String idUsuarioGrantAccess) throws Exception;

    public ArrayList<UsuarioRol> buscarTbDetalleUsuarioRol(String idUsuario) throws Exception;

    public List<? extends GrantedAuthority> buscarTbDetalleUsuarioRoles(String idUsuario) throws Exception;

    public List<se_TableBeanBinding_UsuariosPorSistema> listaUsuariosPorSistema(int sistema) throws Exception;
    
    public List<se_TableBeanBinding_UsuariosPorSistema> listaUsuariosPorSistemaAndNumRol(int sistema,int numrol) throws Exception;

    public TbUsuarioZonal buscarZonalUsuario(String id) throws Exception;

    public List<TbUsuario> obtenerUsuariosPorRol(int numRol) throws Exception;

    public List<TbRoles> obtenerRolesAsignadosUsuarioByIdUsuario(String dni) throws Exception;

    public boolean registrarCambioContrasenia(TbSolicitudesCambioContrasena tbSolicitudesCambioContrasena, TbUsuario idUsuario) throws Exception;

    public TbUsuario buscarUsuarioPorTokenSolicitudCambioContrasenia(String token) throws Exception;
    
    public void insertarIngresoSalida(String idUsuario, String ip, String host, String mac, char ingresoSalida) throws Exception;
    
    public void insertarLogeosErroneos(String idUsuario, String ip, String host, String mac) throws Exception;
    
    public List<Usuario> getListaUsuarioNotificar(String idTipoNotificacionT, int idProvincia, int idDistrito) throws Exception;
    
    public List<TbNotificacionSisgeco> obtenerNotificacionesSisgeco() throws Exception;
    
    public Boolean verificarPermisosSistemasbyUsuario(String dni,String sistemas)throws Exception;
    
    public void guardarNotificacionSisgeco(TbNotificacionSisgeco tbNotificacionSisgeco) throws Exception;
    
    public List<TbNotificacionSisgeco> obtenerListaNotificacionesSisgeco()throws Exception;
    
    public Boolean verificarPermisosByUsuarioRol(String dni,String idSpringSecurity)throws Exception;
    
    public List<Usuario> obtenerListaUsuariosByProvinciaDistrito(Integer idProvincia, Integer idDistrito);
    
    public TO_UserSistema logeoUsuario_AplicacionDiferenteSISGECO(String idUsuario , String password) throws Exception;
}
