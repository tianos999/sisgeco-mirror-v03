/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package sisgeco.seguridad.dao;

import java.util.List;

import org.hibernate.Session;

import pojo.Usuario;
import sisgeco.seguridad.entity.TbDetalleUsuarioRol;
import sisgeco.seguridad.entity.TbMotivoBloqueo;
import sisgeco.seguridad.entity.TbRoles;
import sisgeco.seguridad.entity.TbRolesPredeterminados;
import sisgeco.seguridad.entity.TbRolesPredeterminadosRoles;
import sisgeco.seguridad.entity.TbSistema;
import sisgeco.seguridad.entity.TbSolicitudesCambioContrasena;
import sisgeco.seguridad.entity.TbUsuario;
import sisgeco.seguridad.pojo.ObjetoRolPredeterminado;

/**
 *
 * @author cristina
 */
public interface DaoSeguridadLocal {

    public TbSistema buscarTbSistema(Session s, int codigo);

    public boolean registrarTbSistema(Session s, TbSistema tbSistema) throws Exception;

    public List<TbSistema> obtenerListaStmas(Session s) throws Exception;

    public void actualizarTbSistema(Session s, TbSistema tbSistema) throws Exception;

    public List<TbRoles> obtenerListaRoles(Session s);

    public List<TbRoles> obtenerListaRolesStma(Session s, Integer idSistema);

    public void registrarRol(Session s, TbRoles tbRoles) throws Exception;

    public TbRoles buscarCodRol(Session s, Long codRolPadre);

    public void actualizarTbRol(Session s, TbRoles tbRoles)throws Exception;

    public List<TbUsuario> obtenerListaUsuarios(Session s);

    public boolean registraUsuario(Session s, TbUsuario tbUsuario) throws Exception;

    public TbUsuario buscarTbUsuario(Session s, String idUsuario) throws Exception;

    public boolean actualizaUsuario(Session s, TbUsuario tbUsuario) throws Exception;

    public List<TbRolesPredeterminados> obtenerListaRolesPredeterminados(Session s) throws Exception;

    public TbRolesPredeterminados registrarRolPredeterminado(Session s, TbRolesPredeterminados tbRolPredeterminado) throws Exception;

    public void actualizaRolPredeterminado(Session s, ObjetoRolPredeterminado objetoRolPredeterminado) throws Exception;

    public TbRolesPredeterminados buscarTbRolPredeterminado(Session s, int idRolPredeterminado);

    public List<TbRolesPredeterminadosRoles> buscarTbRolPredeterminadoRoles(Session s, int idRolPredeterminado) throws Exception;

    public void eliminaRolesRolPredeterminado(Session s, Integer numRolPredeterminado);

    public List<TbDetalleUsuarioRol> buscarTbDetalleUsuarioRol(Session s, String idUsuario) throws Exception;

    public void registrarDetalleUsuarioRol(Session s, TbDetalleUsuarioRol tbDetalleUsuarioRol)throws Exception;

    public TbMotivoBloqueo buscarTbMotivoBloqueo(Session s, Long nroMotivoBloqueo) throws Exception;

    public void registrarTbMotivoBloqueo(Session s, TbMotivoBloqueo tbMotivo) throws Exception;

    public void actualizarTbMotivoBloqueo(Session s, TbMotivoBloqueo tbMotivo) throws Exception;

    public List<TbMotivoBloqueo> buscarListaTbMotivosBloqueo(Session s)throws Exception;

    public List<TbSistema> buscarTbSistemas(Session s) throws Exception;

    public void eliminarDetalleUsuarioRol(Session s, TbDetalleUsuarioRol rolesAnt)throws Exception;
    
    public void registrarCambioContrasenia(Session s, TbSolicitudesCambioContrasena tbSolicitudesCambioContrasena) throws Exception;
    
    public List<Usuario> getListaUsuarioNotificar(Session s, String idTipoNotificacionT, int idProvincia, int idDistrito) throws Exception;

    public List<Usuario> obtenerListaUsuariosByProvinciaDistrito(Session s, Integer idProvincia, Integer idDistrito);
    
}