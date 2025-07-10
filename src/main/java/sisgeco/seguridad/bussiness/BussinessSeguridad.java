/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package sisgeco.seguridad.bussiness;

import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.HashSet;
import java.util.List;

import org.hibernate.Session;
import org.hibernate.Transaction;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.stereotype.Repository;
import org.springframework.stereotype.Service;

import comercial.entity.TbNotificacionSisgeco;
import comercial.helper.Sesion;
import helper.Funciones;
import pojo.Usuario;
import seguridad.pojo.se_TableBeanBinding_UsuariosPorSistema;
import sisgeco.seguridad.dao.DaoSeguridadLocal;
import sisgeco.seguridad.entity.TbDetalleUsuarioRol;
import sisgeco.seguridad.entity.TbHistorialIngresosSalidas;
import sisgeco.seguridad.entity.TbHistorialLogueosErroneos;
import sisgeco.seguridad.entity.TbMotivoBloqueo;
import sisgeco.seguridad.entity.TbRoles;
import sisgeco.seguridad.entity.TbRolesPredeterminados;
import sisgeco.seguridad.entity.TbRolesPredeterminadosRoles;
import sisgeco.seguridad.entity.TbSistema;
import sisgeco.seguridad.entity.TbSolicitudesCambioContrasena;
import sisgeco.seguridad.entity.TbUsuario;
import sisgeco.seguridad.entity.TbUsuarioZonal;
import sisgeco.seguridad.enumeracion.TipoUsuario;
import sisgeco.seguridad.exceptions.ExceptionSeguridad;
import sisgeco.seguridad.helper.Utiles_Convert_Entidad_TO;
import sisgeco.seguridad.pojo.ObjetoRolPredeterminado;
import sisgeco.seguridad.pojo.ObjetoRolPredeterminadoTO;
import sisgeco.seguridad.pojo.Rol;
import sisgeco.seguridad.pojo.RolPredeterminado_TO;
import sisgeco.seguridad.pojo.RolPredeterminadosRoles_TO;
import sisgeco.seguridad.pojo.UsuarioPojo;
import sisgeco.seguridad.pojo.UsuarioRol;
import to.TO_UserSistema;

@Service
public class BussinessSeguridad implements BussinessSeguridadLocal {

    @Override
    public TbSistema buscarTbSistema(Integer codigo) throws Exception {
        Session s = null;
        TbSistema tbSistema = null;
        try {
            s = Sesion.getSesionSisgecoSeguridad();
            tbSistema = daoStmasLocal.buscarTbSistema(s, codigo);

        } catch (Exception e) {
            verlog.warn("Error en BUSSINESS SEGURIDAD" + e.getMessage(), e);
            throw e;
        } finally {
            Sesion.cerrarSession(s);
        }
        return tbSistema;

    }

    @Override
    public boolean registrarTbSistema(TbSistema tbSistema) throws Exception {
        Session s = null;
        boolean flag = false;
        try {
            s = Sesion.getSesionSisgecoSeguridad();
            if (verificaStma(tbSistema)) {
                flag = daoStmasLocal.registrarTbSistema(s, tbSistema);
            }
        } finally {
            Sesion.cerrarSession(s);
        }
        return flag;
    }

    @Override
    public boolean actualizarTbSistema(TbSistema tbSistema) throws Exception {
        boolean flag;
        flag = false;
        Session s = null;
        try {
            s = Sesion.getSesionSisgecoSeguridad();
            if (verificaStma(tbSistema)) {
                daoStmasLocal.actualizarTbSistema(s, tbSistema);
                flag = true;
            }
        } catch (Exception e) {
            throw e;
        } finally {
            Sesion.cerrarSession(s);
        }
        return flag;
    }

    public boolean verificaStma(TbSistema tbSistema) throws Exception {
        boolean flag = false;
        Integer codStma;
        if (!tbSistema.getNumSistema().equals(tbSistema.getNumSistemaPadre())) {
            TbSistema tb = buscarTbSistema(tbSistema.getNumSistemaPadre());
            if (tb != null) {
                codStma = tb.getNumSistemaPadre();
            } else {
                codStma = -1;
            }
            if (tbSistema.getNumSistema() != codStma) {
                flag = true;
            } else {
                throw new ExceptionSeguridad("NO PUEDE EXISTIR RECIPROCIDAD ENTRE SISTEMAS");
            }
        } else {
            throw new ExceptionSeguridad("SISTEMA NO PUEDE SER SUBSISTEMA DE SI MISMO");
        }
        return flag;
    }

    @Override
    public List<TbSistema> obtenerListaStmas() throws Exception {
        List<TbSistema> miTbSistema = null;
        Session s = null;
        try {
            s = Sesion.getSesionSisgecoSeguridad();
            miTbSistema = daoStmasLocal.obtenerListaStmas(s);
        } catch (Exception e) {
        } finally {
            Sesion.cerrarSession(s);
        }
        return miTbSistema;
    }

    @Override
    public List<TbRoles> obtenerListaRoles() throws Exception {
        List<TbRoles> myListaRoles = null;
        Session s = null;
        try {
            s = Sesion.getSesionSisgecoSeguridad();
            myListaRoles = daoStmasLocal.obtenerListaRoles(s);
        } finally {
            Sesion.cerrarSession(s);
        }
        return myListaRoles;
    }

    @Override
    public void registrarRol(TbRoles tbRoles) throws Exception {
        Session s = null;
        try {
            Long codRolPadre = null;
            s = Sesion.getSesionSisgecoSeguridad();
            TbRoles tbRolPadre = daoStmasLocal.buscarCodRol(s, tbRoles.getRolPadre());
            codRolPadre = (tbRolPadre == null) ? -1L : tbRolPadre.getNumRol();
            tbRoles.setRolPadre(codRolPadre);
            if (!tbRoles.getIdSpringSecurity().toUpperCase().startsWith("PERFIL_")) {
                tbRoles.setIdSpringSecurity("PERFIL_" + tbRoles.getIdSpringSecurity().toUpperCase().trim());
            }
            daoStmasLocal.registrarRol(s, tbRoles);
        } catch (Exception e) {
            verlog.warn("error bussiness registrarRol" + e.getMessage(), e);
        } finally {
            Sesion.cerrarSession(s);
        }
    }

    @Override
    public List<TbRoles> obtenerListaRolesStma(Integer idSistema) {
        Session s = null;
        List<TbRoles> listaRoles = null;
        try {
            s = Sesion.getSesionSisgecoSeguridad();
            listaRoles = daoStmasLocal.obtenerListaRolesStma(s, idSistema);
        } finally {
            Sesion.cerrarSession(s);
        }
        return listaRoles;
    }

    @Override
    public List<UsuarioPojo> obtenerListaUsuarios() {
        Session s = null;
        List<TbUsuario> lisTbUsuarios;
        List<UsuarioPojo> listUsuarios = null;
        try {
            s = Sesion.getSesionSisgecoSeguridad();
            lisTbUsuarios = daoStmasLocal.obtenerListaUsuarios(s);
            if (lisTbUsuarios != null) {
                listUsuarios = new ArrayList<UsuarioPojo>(lisTbUsuarios.size());
                for (TbUsuario tbUsuario : lisTbUsuarios) {                    
                    UsuarioPojo usuario = Utiles_Convert_Entidad_TO.convertirTbUsuario(tbUsuario);
                    listUsuarios.add(usuario);
                }
            }
        } finally {
            Sesion.cerrarSession(s);
        }
        return listUsuarios;
    }

    @Override
    public List<TbUsuario> obtenerTodosUsuarios() {
        Session s = null;
        List<TbUsuario> lisTbUsuarios;
        try {
            s = Sesion.getSesionSisgecoSeguridad();
            lisTbUsuarios = daoStmasLocal.obtenerListaUsuarios(s);
        } finally {
            Sesion.cerrarSession(s);
        }
        return lisTbUsuarios;
    }
    
    @Override
    public TbUsuario buscarTbUsuario(String idUsuario) throws Exception {
        Session s = null;
        TbUsuario tbUsuario = null;
        try {
            s = Sesion.getSesionSisgecoSeguridad();
            tbUsuario = daoStmasLocal.buscarTbUsuario(s, idUsuario);
        } finally {
            Sesion.cerrarSession(s);
        }
        return tbUsuario;
    }

    @Override
    public boolean buscarCodRol(Long codRolPadre) {
        Session s = null;
        TbRoles tbRoles;
        boolean flag;
        flag = false;
        try {
            s = Sesion.getSesionSisgecoSeguridad();
            tbRoles = daoStmasLocal.buscarCodRol(s, codRolPadre);
            if (tbRoles != null) {
                flag = true;
            }
        } finally {
            Sesion.cerrarSession(s);
        }
        return flag;
    }

    @Override
    public TbRoles obtenerRol(Long rolPadre) {
        Session s = null;
        TbRoles myTbRol = null;
        try {
            s = Sesion.getSesionSisgecoSeguridad();
            myTbRol = daoStmasLocal.buscarCodRol(s, rolPadre);
        } finally {
            Sesion.cerrarSession(s);
        }
        return myTbRol;

    }

    @Override
    public boolean registraUsuario(TbUsuario tbUsuario) throws Exception {
        Session s = null;
        boolean flag = false;
        try {
            s = Sesion.getSesionSisgecoSeguridad();
            flag = daoStmasLocal.registraUsuario(s, tbUsuario);
        }catch(Exception e) {
            verlog.warn("registraUsuario(TbUsuario tbUsuario)",e);
        }
        finally {
            Sesion.cerrarSession(s);
        }
        return flag;
    }

    @Override
    public UsuarioPojo buscarUsuario(String idUsuario) throws Exception {
        Session s = null;
        TbUsuario tbUsuario;
        UsuarioPojo usuario = null;
        try {
            s = Sesion.getSesionSisgecoSeguridad();
            tbUsuario = daoStmasLocal.buscarTbUsuario(s, idUsuario);
            usuario = Utiles_Convert_Entidad_TO.convertirTbUsuario(tbUsuario);            
        } finally {
            Sesion.cerrarSession(s);
        }
        return usuario;
    }

    @Override
    public boolean actualizaUsuario(TbUsuario tbUsuario) throws Exception {
        Session s = null;
        boolean flag = false;
        try {
            s = Sesion.getSesionSisgecoSeguridad();
            flag = daoStmasLocal.actualizaUsuario(s, tbUsuario);
        } finally {
            Sesion.cerrarSession(s);
        }
        return flag;
    }

    @Override
    public List<TbRolesPredeterminados> obtenerListaRolesPredeterminados() throws Exception {
        Session s = null;
        List<TbRolesPredeterminados> lista = null;
        try {
            s = Sesion.getSesionSisgecoSeguridad();
            lista = daoStmasLocal.obtenerListaRolesPredeterminados(s);
        } finally {
            Sesion.cerrarSession(s);
        }
        return lista;
    }

    @Override
    public TbRolesPredeterminados registrarRolPredeterminado(TbRolesPredeterminados tbRolPredeterminado) throws Exception {
        Session s = null;
        TbRolesPredeterminados rolesPre;
        try {
            s = Sesion.getSesionSisgecoSeguridad();
            rolesPre = daoStmasLocal.registrarRolPredeterminado(s, tbRolPredeterminado);
        } catch (Exception e) {
            verlog.warn("", e);
            throw new ExceptionSeguridad("NO SE PUDO REGISTRAR ROL");
        } finally {
            Sesion.cerrarSession(s);
        }
        return rolesPre;
    }

    @Override
    public TbRolesPredeterminados buscarTbRolPredeterminado(int idRolPredeterminado) {
        Session s = null;
        TbRolesPredeterminados tbRolesPredeterminados = null;
        try {
            s = Sesion.getSesionSisgecoSeguridad();
            tbRolesPredeterminados = daoStmasLocal.buscarTbRolPredeterminado(s, idRolPredeterminado);
        } finally {
            Sesion.cerrarSession(s);
        }
        return tbRolesPredeterminados;

    }

    public RolPredeterminado_TO buscarRolPredeterminadoTO(Session s, int idRolPredeterminado) {

        RolPredeterminado_TO rolPredeterminado_TO;
        TbRolesPredeterminados tbRolPredeterminado = daoStmasLocal.buscarTbRolPredeterminado(s, idRolPredeterminado);
        rolPredeterminado_TO = sisgeco.seguridad.helper.Utiles_Convert_Entidad_TO.convierteRolPredeterminadoATO(tbRolPredeterminado);

        return rolPredeterminado_TO;
    }

    public ArrayList<RolPredeterminadosRoles_TO> buscarRolPredeterminadoRolesTO(Session s, int idRolPredeterminado) throws Exception {
        ArrayList<RolPredeterminadosRoles_TO> rolPredeterminadosRoles_TO;
        List<TbRolesPredeterminadosRoles> tbRolesPredeterminadosRoles = daoStmasLocal.buscarTbRolPredeterminadoRoles(s, idRolPredeterminado);
        rolPredeterminadosRoles_TO = sisgeco.seguridad.helper.Utiles_Convert_Entidad_TO.convierteRolPredeterminadoRolesATO(tbRolesPredeterminadosRoles);
        return rolPredeterminadosRoles_TO;
    }

    @Override
    public ArrayList<Rol> buscarRoles() {
        Session s = null;
        ArrayList<Rol> roles = new ArrayList<Rol>();
        try {
            s = Sesion.getSesionSisgecoSeguridad();
            List<Rol> tbRoles = s.createNamedQuery("Rol.getSP", Rol.class).getResultList();
            roles.addAll(tbRoles);
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            Sesion.cerrarSession(s);
        }
        return roles;
    }

    @Override
    public void actualizarTbRol(TbRoles tbRoles) throws Exception {
        Session s = null;
        Long codRol;
        try {
            s = Sesion.getSesionSisgecoSeguridad();
            if (tbRoles.getNumRol() != tbRoles.getRolPadre()) {
                TbRoles tbRolPadre = daoStmasLocal.buscarCodRol(s, tbRoles.getRolPadre());
                codRol = (tbRolPadre != null) ? tbRolPadre.getRolPadre() : -1L;
                if (tbRoles.getNumRol() != codRol) {
                    daoStmasLocal.actualizarTbRol(s, tbRoles);
                } else {
                    throw new ExceptionSeguridad("NO PUEDE EXISTIR RECIPROCIDAD ENTRE ROLES");
                }
            } else {
                throw new ExceptionSeguridad("ROL NO PUEDE SER SUBROL DE SI MISMO");
            }

        } finally {
            Sesion.cerrarSession(s);
        }
    }

    @Override
    public void asignarRoles(String idUsuario, Integer numRolPredeterminado) throws Exception {
        Session s = null;
        boolean existe;
        List<TbRolesPredeterminadosRoles> rolesNvos;
        List<TbDetalleUsuarioRol> rolesAnt;

        try {
            s = Sesion.getSesionSisgecoSeguridad();
            rolesAnt = daoStmasLocal.buscarTbDetalleUsuarioRol(s, idUsuario);
            TbUsuario usuario = daoStmasLocal.buscarTbUsuario(s, idUsuario);
            rolesNvos = daoStmasLocal.buscarTbRolPredeterminadoRoles(s, numRolPredeterminado);
            for (TbRolesPredeterminadosRoles roln : rolesNvos) {
                existe = false;
                for (TbDetalleUsuarioRol rolAnt : rolesAnt) {
                    if (rolAnt.getTbRoles().getNumRol().compareTo(roln.getTbRoles().getNumRol()) == 0) {
                        existe = true;
                        break;
                    }
                }
                if (!existe) {
                    TbDetalleUsuarioRol tbDetalleUsuarioRol = new TbDetalleUsuarioRol();
                    tbDetalleUsuarioRol.setIdUsuario(usuario);
                    tbDetalleUsuarioRol.setFechaAsignacion(new Date());
                    tbDetalleUsuarioRol.setTbRoles(roln.getTbRoles());
                    daoStmasLocal.registrarDetalleUsuarioRol(s, tbDetalleUsuarioRol);
                }

            }
        } finally {
            Sesion.cerrarSession(s);
        }

    }

    @Override
    public TbMotivoBloqueo buscarTbMotivoBloqueo(Long nroMotivoBloqueo) throws Exception {
        TbMotivoBloqueo tbmb;
        Session s = null;
        try {
            s = Sesion.getSesionSisgecoSeguridad();
            tbmb = daoStmasLocal.buscarTbMotivoBloqueo(s, nroMotivoBloqueo);
            System.out.println("encontro a TBMOtivoBloqueo" + tbmb.getDescripcion());
        } catch (Exception e) {
            verlog.warn("Error en BUSSINESS SEGURIDAD buscarTbMotivoBloqueo " + e.getMessage(), e);
            throw e;
        } finally {
            Sesion.cerrarSession(s);
        }
        return tbmb;
    }

    @Override
    public void registrarTbMotivoBloqueo(TbMotivoBloqueo tbMotivo) throws Exception {
        Session s = null;
        try {
            s = Sesion.getSesionSisgecoSeguridad();
            daoStmasLocal.registrarTbMotivoBloqueo(s, tbMotivo);
        } catch (Exception e) {
            verlog.warn("Error en BUSSINESS SEGURIDAD registrarTbMotivoBloqueo" + e.getMessage(), e);
            throw e;
        } finally {
            Sesion.cerrarSession(s);
        }

    }

    @Override
    public void actualizarTbMotivoBloqueo(TbMotivoBloqueo tbMotivo) throws Exception {
        Session s = null;
        try {
            s = Sesion.getSesionSisgecoSeguridad();
            daoStmasLocal.actualizarTbMotivoBloqueo(s, tbMotivo);
        } catch (Exception e) {
            verlog.warn("Error en BUSSINESS SEGURIDAD actualizarTbMotivoBloqueo" + e.getMessage(), e);
            throw e;
        } finally {
            Sesion.cerrarSession(s);
        }

    }

    @Override
    public Rol buscarRol(Long numRol) {
        Session s = null;
        Rol miRol = new Rol();
        TbRoles tbRolPadre;
        Long idRolPadre = null;
        String desRolPadre;
        try {
            s = Sesion.getSesionSisgecoSeguridad();
            TbRoles mitbRol = daoStmasLocal.buscarCodRol(s, numRol);
            if (mitbRol != null) {
                miRol.setNumRol(mitbRol.getNumRol());
                miRol.setDescripcionRol(mitbRol.getDescripcion());
                idRolPadre = mitbRol.getRolPadre();
                miRol.setNumRolPadre(idRolPadre);
                if (idRolPadre < 0) {
                    desRolPadre = "";
                } else {
                    tbRolPadre = daoStmasLocal.buscarCodRol(s, idRolPadre);
                    desRolPadre = tbRolPadre.getDescripcion();
                }
                miRol.setDescripcionRolPadre(desRolPadre);
                miRol.setNumStma(mitbRol.getNumSistema().getNumSistema());
                miRol.setDescripcionSistema(mitbRol.getNumSistema().getNombreSistema());
                miRol.setNombreSpring(mitbRol.getIdSpringSecurity());
            }
        } finally {
            Sesion.cerrarSession(s);
        }
        return miRol;
    }

    @Override
    public ObjetoRolPredeterminadoTO buscarObjetoRolPredeterminadoTO(int idRolPredeterminado) throws Exception {
        ObjetoRolPredeterminadoTO miObjetoRolPredeterminadoTO = new ObjetoRolPredeterminadoTO();
        RolPredeterminado_TO miRolPredeterminado_TO;
        Session s = null;
        try {
            s = Sesion.getSesionSisgecoSeguridad();
            miRolPredeterminado_TO = buscarRolPredeterminadoTO(s, idRolPredeterminado);
            miObjetoRolPredeterminadoTO.setRolPredeterminadoTO(miRolPredeterminado_TO);
            if (miRolPredeterminado_TO != null) {
                ArrayList<RolPredeterminadosRoles_TO> buscarRolPredeterminadoRolesTO = buscarRolPredeterminadoRolesTO(s, idRolPredeterminado);
                for (RolPredeterminadosRoles_TO rolPredeterminadosRoles_TO : buscarRolPredeterminadoRolesTO) {
                    System.out.println(rolPredeterminadosRoles_TO);
                }
                miObjetoRolPredeterminadoTO.setRolPredeterminadoRoles(buscarRolPredeterminadoRolesTO);
            } else {
                miRolPredeterminado_TO = null;
            }
        } finally {
            Sesion.cerrarSession(s);
        }
        return miObjetoRolPredeterminadoTO;
    }

    @Override
    public List<TbMotivoBloqueo> buscarListaTbMotivosBloqueo() throws Exception {
        Session s = null;
        List<TbMotivoBloqueo> tbMotivoBloqueo;
        try {
            s = Sesion.getSesionSisgecoSeguridad();
            tbMotivoBloqueo = daoStmasLocal.buscarListaTbMotivosBloqueo(s);
        } catch (Exception e) {
            throw e;
        } finally {
            Sesion.cerrarSession(s);
        }
        return tbMotivoBloqueo;
    }

    @Override
    public List<TbSistema> buscarTbSistemas() throws Exception {
        Session s = null;
        List<TbSistema> lista;
        try {
            s = Sesion.getSesionSisgecoSeguridad();
            lista = daoStmasLocal.buscarTbSistemas(s);
        } catch (Exception e) {
            throw e;
        } finally {
            Sesion.cerrarSession(s);
        }
        return lista;
    }

    @Override
    public void asignarRoles(String idUsuario, ArrayList<TbRoles> listaTbRoles, String idUsuarioGrantAccess) throws Exception {
        Session s = null;
        Transaction tx = null;
        try {
            s = Sesion.getSesionSisgecoSeguridad();
            List<TbDetalleUsuarioRol> rolesAnt;
            ArrayList<TbDetalleUsuarioRol> rolesNvo = new ArrayList<TbDetalleUsuarioRol>();
            TbUsuario usuario = daoStmasLocal.buscarTbUsuario(s, idUsuario);
            for (TbRoles roles : listaTbRoles) {
                TbDetalleUsuarioRol tbdu = new TbDetalleUsuarioRol();
                tbdu.setIdUsuario(usuario);
                tbdu.setTbRoles(roles);
                tbdu.setFechaAsignacion(new Date());
                tbdu.setIdUsuarioGrantAccess(idUsuarioGrantAccess);
                rolesNvo.add(tbdu);
            }
            rolesAnt = daoStmasLocal.buscarTbDetalleUsuarioRol(s, idUsuario);

            tx = s.beginTransaction();
            tx.begin();
            for (TbDetalleUsuarioRol rolAnt : rolesAnt) {
                daoStmasLocal.eliminarDetalleUsuarioRol(s, rolAnt);
            }
            for (TbDetalleUsuarioRol roln : rolesNvo) {
                daoStmasLocal.registrarDetalleUsuarioRol(s, roln);
            }
            tx.commit();
        } catch (Exception e) {
            if (tx != null) {
                try {
                    tx.rollback();
                } catch (Exception ex) {
                    ex.printStackTrace();
                }
            }
            throw e;
        } finally {
            Sesion.cerrarSession(s);
        }
    }

    @Override
    public ArrayList<UsuarioRol> buscarTbDetalleUsuarioRol(String idUsuario) throws Exception {
        Session s = null;
        ArrayList<UsuarioRol> lista;
        List<TbDetalleUsuarioRol> listatbDetalleUsuarioRol;
        try {
            s = Sesion.getSesionSisgecoSeguridad();
            listatbDetalleUsuarioRol = daoStmasLocal.buscarTbDetalleUsuarioRol(s, idUsuario);
            lista = Utiles_Convert_Entidad_TO.convertirTbDetalleUsuarioRolTO(listatbDetalleUsuarioRol);
        } catch (Exception e) {
            throw e;
        } finally {
            Sesion.cerrarSession(s);
        }
        return lista;
    }

    @Override
    public List<? extends GrantedAuthority> buscarTbDetalleUsuarioRoles(String idUsuario) throws Exception {
        Session s = null;
        List<TbDetalleUsuarioRol> listatbDetalleUsuarioRol;
        try {
            s = Sesion.getSesionSisgecoSeguridad();
            listatbDetalleUsuarioRol = daoStmasLocal.buscarTbDetalleUsuarioRol(s, idUsuario);
        } catch (Exception e) {
            throw e;
        } finally {
            Sesion.cerrarSession(s);
        }
        return listatbDetalleUsuarioRol;
    }

//    @Override
//    public ArrayList<ArbolStmas_TO> listaArbolStmas(List<TbSistema> listaStmas, List<TbRoles> listaRoles) throws Exception {
//        ArrayList<ArbolStmas_TO> lista = new ArrayList<ArbolStmas_TO>();
//        int contador = 1;
//
//        Session s;
//        s = getSession();
//        try {
//
//            for (TbSistema tbs : listaStmas) {
//                ArbolStmas_TO elemento = new ArbolStmas_TO();
//                elemento.setId(contador);
//                elemento.setNombre(tbs.getNombreSistema());
//                elemento.setIdTabla(tbs.getNumSistema());
//                elemento.setIdPadre(tbs.getNumSistemaPadre());
//                elemento.setTipo("S");
//
//                lista.add(elemento);
//                contador++;
//            }
//
//            for (TbRoles tbr : listaRoles) {
//                ArbolStmas_TO elemento = new ArbolStmas_TO();
//                elemento.setId(contador);
//                elemento.setNombre(tbr.getDescripcion());
//                elemento.setIdTabla(tbr.getNumRol());
//                elemento.setIdPadre(tbr.getRolPadre());
//                elemento.setTipo("R");
//
//                lista.add(elemento);
//                contador++;
//            }
//            for (int i = 0; i < lista.size(); i++) {
//                lista.get(i).setPadre(buscaPadreArbol(lista, lista.get(i).getIdPadre(), lista.get(i).getTipo()));    
//            }
//        } catch (Exception e) {
//            e.printStackTrace();
//        } finally {
//            if (s != null && s.isOpen()) {
//                s.close();
//            }
//        }
//        return lista;
//    }
//    public int buscaPadreArbol(ArrayList<ArbolStmas_TO> lista, long idPadre, String tipo) {
//        int padre = 0;
//        String tipoP;
//        for (int i = 0; i < lista.size(); i++) {
//            tipoP = lista.get(i).getTipo();
//            
//            if (lista.get(i).getIdPadre() == idPadre && tipoP.equals(tipo)) {
//                System.out.println("padre lista" + lista.get(i).getIdPadre());
//                padre = lista.get(i).getId();
//                break;
//            }
//        }
//        return padre;
//    }
    @Override
    public void actualizaRolPredeterminado(ObjetoRolPredeterminado objetoRolPredeterminado) throws Exception {
        Session s = null;
        Transaction tx = null;
        try {
            s = Sesion.getSesionSisgecoSeguridad();
            tx = s.beginTransaction();
            Integer numRolPredeterminado = objetoRolPredeterminado.getTbRolPredeterminado().getNumRolPredeterminado();
            tx.begin();
            daoStmasLocal.eliminaRolesRolPredeterminado(s, numRolPredeterminado);
            daoStmasLocal.actualizaRolPredeterminado(s, objetoRolPredeterminado);
            tx.commit();
        } catch (Exception e) {
            e.printStackTrace();
            if (tx != null) {
                try {
                    tx.rollback();
                } catch (Exception ex) {
                    ex.printStackTrace();
                }
            }
            throw e;
        } finally {
            Sesion.cerrarSession(s);
        }
    }

    @Override
    public List<se_TableBeanBinding_UsuariosPorSistema> listaUsuariosPorSistema(int sistema) throws Exception {
        Session s = null;
        List<se_TableBeanBinding_UsuariosPorSistema> list = null;
        try {
            s = Sesion.getSesionSisgecoSeguridad();
            list = s.createNamedQuery("se_TableBeanBinding_UsuariosPorSistema.getSP", se_TableBeanBinding_UsuariosPorSistema.class)
            		.setParameter(1, sistema)
            		.getResultList();
        } finally {
            Sesion.cerrarSession(s);
        }

        return list;
    }
    
    @Override
    public List<se_TableBeanBinding_UsuariosPorSistema> listaUsuariosPorSistemaAndNumRol(int sistema,int numrol) throws Exception{
        Session s = null;
        List<se_TableBeanBinding_UsuariosPorSistema> list = null;
        try {
            s = Sesion.getSesionSisgecoSeguridad();
            list = s.createNamedQuery("se_TableBeanBinding_UsuariosPorSistema.getPorNumSistemaAndNumRol", se_TableBeanBinding_UsuariosPorSistema.class)
            		.setParameter(1, sistema)
            		.setParameter(2, numrol)
            		.list();
        } finally {
            Sesion.cerrarSession(s);
        }

        return list;
    }

    @Override
    public TbUsuarioZonal buscarZonalUsuario(String id) throws Exception {
        Session s = null;
        TbUsuarioZonal rpta = null;
        try {
            s = Sesion.getSesionSisgecoSeguridad();
            rpta = s.createNamedQuery("TbUsuarioZonal.findByIdUsuario", TbUsuarioZonal.class)
            		.setParameter("idUsuario", id)
            		.uniqueResultOptional().orElse(null);
        } finally {
            Sesion.cerrarSession(s);
        }
        return rpta;
    }
    public DaoSeguridadLocal daoStmasLocal;

    public DaoSeguridadLocal getDaoStmasLocal() {
        return daoStmasLocal;
    }

    public void setDaoStmasLocal(DaoSeguridadLocal midaoStmasLocal) {
        this.daoStmasLocal = midaoStmasLocal;
    }

    @Override
    public List<TbUsuario> obtenerUsuariosPorRol(int numRol) throws Exception {
        Session s = null;
        ArrayList<TbUsuario> listaUsuario = null;
        try {
            s = Sesion.getSesionSisgecoSeguridad();
            List<TbDetalleUsuarioRol> listaDetalle = s.createQuery("from TbDetalleUsuarioRol as o where o.tbRoles.numRol =? ", TbDetalleUsuarioRol.class)
            		.setParameter(1, numRol)
            		.getResultList();
            HashSet<TbUsuario> hsUsuario = new HashSet<TbUsuario>(listaDetalle.size());
            for (TbDetalleUsuarioRol tbDetalleUsuarioRol : listaDetalle) {
                TbUsuario tbUsuario = tbDetalleUsuarioRol.getIdUsuario();
                hsUsuario.add(tbUsuario);
            }
            listaUsuario = new ArrayList<TbUsuario>(hsUsuario);
        } finally {
            Sesion.cerrarSession(s);
        }
        return listaUsuario;
    }

    @Override
    public List<TbRoles> obtenerRolesAsignadosUsuarioByIdUsuario(String dni) throws Exception {
        List<TbRoles> listaRolesAsignadosUsuario = new ArrayList<TbRoles>(1);
        Session s = null;
        try {
            s = Sesion.getSesionSisgecoSeguridad();
            List<TbDetalleUsuarioRol> listaDetalle = s.createNamedQuery("TbDetalleUsuarioRol.findByIdUsuario", TbDetalleUsuarioRol.class)
            		.setParameter("idUsuario", dni)
            		.getResultList();
            for (TbDetalleUsuarioRol temp : listaDetalle) {
                listaRolesAsignadosUsuario.add(temp.getTbRoles());
            }

        } finally {
            Sesion.cerrarSession(s);
        }
        return listaRolesAsignadosUsuario;
    }
    private static Logger verlog = LoggerFactory.getLogger(BussinessSeguridad.class);

    @Override
    public boolean registrarCambioContrasenia(TbSolicitudesCambioContrasena tbSolicitudesCambioContrasena, TbUsuario idUsuario) throws Exception {
        Session s = null;
        Transaction tx = null;
        boolean rpta = false;
        try {
            s = Sesion.getSesionSisgecoSeguridad();
            tx = s.beginTransaction();
            s.persist(tbSolicitudesCambioContrasena);
//            s.update(idUsuario);
            tx.commit();
            rpta = true;
        } catch (Exception e) {
            e.printStackTrace();
            if (tx != null) {
                try {
                    tx.rollback();
                } catch (Exception ex) {
                    ex.printStackTrace();
                }
            }
            throw e;
        } finally {
            Sesion.cerrarSession(s);
        }
        return rpta;
    }

    @Override
    public TbUsuario buscarUsuarioPorTokenSolicitudCambioContrasenia(String token) throws Exception {
        Session s = null;
        Transaction tx = null;
        TbUsuario rpta = null;
        TbSolicitudesCambioContrasena rpta1 = null;
        try {
            s = Sesion.getSesionSisgecoSeguridad();
            rpta1 = s.createQuery("from TbSolicitudesCambioContrasena as o where o.token =? ", TbSolicitudesCambioContrasena.class)
            		.setParameter(1, token)
            		.uniqueResultOptional().orElse(null);
            if (rpta1 != null) {
                Object o1 = s.get(TbUsuario.class, rpta1.getIdUsuario());
                if (o1 != null) {
                    rpta = (TbUsuario) o1;
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
            if (tx != null) {
                try {
                    tx.rollback();
                } catch (Exception ex) {
                    ex.printStackTrace();
                }
            }
            throw e;
        } finally {
            Sesion.cerrarSession(s);
        }
        return rpta;
    }
    @Override
    public void insertarIngresoSalida(String idUsuario, String ip, String host, String mac, char ingresoSalida) throws Exception{
        Session s = null;
        TbHistorialIngresosSalidas tbHistorialIngresosSalidas = null;
        Date hoy = null;
        try {
            s = Sesion.getSesionSisgecoSeguridad();
            hoy = Calendar.getInstance().getTime();
            tbHistorialIngresosSalidas = new TbHistorialIngresosSalidas();
            tbHistorialIngresosSalidas.setIdUsuario(idUsuario);
            tbHistorialIngresosSalidas.setTipoMovimiento(ingresoSalida);
            tbHistorialIngresosSalidas.setDireccionIp(ip);
            tbHistorialIngresosSalidas.setDireccionMac(mac);
            tbHistorialIngresosSalidas.setNombreHost(host);
            tbHistorialIngresosSalidas.setMomentoMovimiento(hoy);
            s.persist(tbHistorialIngresosSalidas);
            s.flush();
        } catch (Exception e) {
            throw e;
        }finally{
            Sesion.cerrarSession(s);
        }
    }
    @Override
    public void insertarLogeosErroneos(String idUsuario, String ip, String host, String mac) throws Exception{
        Session s = null;
        TbHistorialLogueosErroneos tbHistorialLogueosErroneos = null;
        TbUsuario tbUsuario = null;
        Date hoy = null;
        try {
            s = Sesion.getSesionSisgecoSeguridad();
            hoy = Calendar.getInstance().getTime();
            tbUsuario = s.createNamedQuery("TbUsuario.findByIdUsuario", TbUsuario.class)
            		.setParameter("idUsuario", idUsuario)
            		.uniqueResultOptional().orElse(null);
            if(idUsuario != null){
                tbHistorialLogueosErroneos = new TbHistorialLogueosErroneos();
                tbHistorialLogueosErroneos.setIdUsuario(idUsuario);
                tbHistorialLogueosErroneos.setDireccionIp(ip);
                tbHistorialLogueosErroneos.setDireccionMac(mac);
                tbHistorialLogueosErroneos.setNombreHost(host);
                tbHistorialLogueosErroneos.setMomentoLogueo(hoy);
                s.persist(tbHistorialLogueosErroneos);
                s.flush();
            }
            
        } catch (Exception e) {
            throw e;
        }finally{
            Sesion.cerrarSession(s);
        }
    }
    
    @Override
    public List<Usuario> getListaUsuarioNotificar(String idTipoNotificacionT, int idProvincia, int idDistrito) throws Exception {
        Session s = null;
        List<Usuario> listaUsuario = null;
        try {
            s = Sesion.getSesionSisgecoSeguridad();
            listaUsuario = daoStmasLocal.getListaUsuarioNotificar(s, idTipoNotificacionT, idProvincia, idDistrito);
        } finally {
            Sesion.cerrarSession(s);
}
        return listaUsuario;
    }
    
    @Override
    public List<TbNotificacionSisgeco> obtenerNotificacionesSisgeco() throws Exception {
        List<TbNotificacionSisgeco> lista = null;
        Session s = null;
        try {

            String hql = "select distinct n from TbNotificacionSisgeco n ";
            lista = s.createQuery(hql, TbNotificacionSisgeco.class).getResultList();
        } finally {
            Sesion.cerrarSession(s);
        }
        return lista;
    }

    @Override
    public Boolean verificarPermisosSistemasbyUsuario(String dni,String sistemas) throws Exception {
        Boolean tienePermiso = Boolean.FALSE;
        Session s = null;
        try {
            s = Sesion.getSesionSisgecoSeguridad();
            tienePermiso = s.createQuery("SELECT * FROM f_verificar_permisos_usuario_sistemas(?,?);", Boolean.class)
                    .setParameter(1, dni)
                    .setParameter(2, sistemas)
                    .uniqueResultOptional().orElse(Boolean.FALSE);
        } finally {
            Sesion.cerrarSession(s);
        }
        return tienePermiso;
    }
    
    @Override
    public void guardarNotificacionSisgeco(TbNotificacionSisgeco tbNotificacionSisgeco) throws Exception {
        Session s = null;
        try {
            s = Sesion.getSesionComercial();
            s.merge(tbNotificacionSisgeco);
            s.flush();
        } finally {
            Sesion.cerrarSession(s);
        }
    }
    
    @Override
    public List<TbNotificacionSisgeco> obtenerListaNotificacionesSisgeco() throws Exception {
        List<TbNotificacionSisgeco> lista = null;
        Session s = null;
        try {
            String hql = "select distinct n from TbNotificacionSisgeco n " +
                "order by c.fechaFin desc";
            lista = s.createQuery(hql, TbNotificacionSisgeco.class).getResultList();
        } finally {
            Sesion.cerrarSession(s);
        }
        return lista;
    }
    
    @Override
    public Boolean verificarPermisosByUsuarioRol(String dni,String idSpringSecurity) throws Exception {
        Boolean tienePermiso = Boolean.FALSE;
        Session s = null;
        try {
            s = Sesion.getSesionSisgecoSeguridad();
            tienePermiso = s.createQuery("SELECT * FROM f_verificar_permisos_usuario_rol(?,?);", Boolean.class)
                    .setParameter(1, dni)
                    .setParameter(2, idSpringSecurity)
                    .uniqueResultOptional().orElse(null);
        } finally {
            Sesion.cerrarSession(s);
        }
        return tienePermiso;
    }
    
    @Override
    public List<Usuario> obtenerListaUsuariosByProvinciaDistrito(Integer idProvincia, Integer idDistrito) {
        Session s = null;
        List<Usuario> lisTbUsuarios;
        try {
            s = Sesion.getSesionComercial();
            lisTbUsuarios = daoStmasLocal.obtenerListaUsuariosByProvinciaDistrito(s, idProvincia, idDistrito);
        } finally {
            Sesion.cerrarSession(s);
        }
        return lisTbUsuarios;
    }
    
    @Override
    public TO_UserSistema logeoUsuario_AplicacionDiferenteSISGECO(String idUsuario , String password) throws Exception {
        Session s = null;
        TbUsuario tbUsuario = null;
        TO_UserSistema tO_UserSistema = null;
        List<TbDetalleUsuarioRol> listaDetalleUsuarioRol = null;
        TbUsuarioZonal tbUsuarioZonal;
        List<String> listaSpringRoles = null;
        try {
            s = Sesion.getSesionSisgecoSeguridad();
            tbUsuario = daoStmasLocal.buscarTbUsuario(s, idUsuario);
            if (tbUsuario != null) {
                if (tbUsuario.getContrasena().trim().equals(Funciones.convierteToMD5(password).trim())) {
                    if (tbUsuario.getFlagSesionIniciada()) {
                        throw new Exception("USUARIO YA HA INICIADO SESIÓN");
                    } else if (tbUsuario.getFlagHabilitado()) {
                        tO_UserSistema = convierteTbUsuarioA_TO(tbUsuario);
                        if(tO_UserSistema != null){
                            listaDetalleUsuarioRol = s.createNamedQuery("TbDetalleUsuarioRol.findByIdUsuario", TbDetalleUsuarioRol.class)
                                    .setParameter("idUsuario", idUsuario)
                                    .getResultList();
                            
                            listaSpringRoles = rolesUsuario(listaDetalleUsuarioRol);
                            tO_UserSistema.setRolesUsuario(listaSpringRoles);
                            tbUsuarioZonal = s.createNamedQuery("TbUsuarioZonal.findByIdUsuario", TbUsuarioZonal.class)
                                    .setParameter("idUsuario", idUsuario)
                                    .uniqueResult();
                            if(tbUsuarioZonal == null){
                                throw new Exception("ALCANCE DE PROVINCIA Y DISTRITO DE USUARIO NO ENCONTRADO");
                            }
                            tO_UserSistema.setIdProvinciaAcceso(tbUsuarioZonal.getIdProvincia());
                            tO_UserSistema.setIdDistritoAcceso(tbUsuarioZonal.getIdDistrito());
                        }
                    } else {
                        throw new Exception("USUARIO DESHABILITADO");
                    }
                } else {
                    throw new Exception("USUARIO O CONTRASEÑA INCORRECTA");
                }
            }else{
                throw new Exception("USUARIO NO ENCONTRADO");
            }
        } finally {
            Sesion.cerrarSession(s);
        }
        return tO_UserSistema;
    }
    
    private TO_UserSistema convierteTbUsuarioA_TO(TbUsuario tbUsuario){
        TO_UserSistema tO_UserSistema = null;
        if(tbUsuario != null){
            tO_UserSistema = new TO_UserSistema();
            tO_UserSistema.setIdUsuario(tbUsuario.getIdUsuario());
            tO_UserSistema.setNombreCompletoUsuario(tbUsuario.getNombreCalculado());
            TipoUsuario tipoUsuario = TipoUsuario.getTipoUsuario(String.valueOf(tbUsuario.getIdTipoUsuario()));
            if(tipoUsuario != null){
                tO_UserSistema.setTipoTrabajador(tipoUsuario.getDescripcion());
            }
        }
        return tO_UserSistema;
    }
    private List<String> rolesUsuario(List<TbDetalleUsuarioRol> listaDetalleUsuarioRol){
        List<String> listaSpringRoles = null;
        if(listaDetalleUsuarioRol != null && !listaDetalleUsuarioRol.isEmpty()){
            listaSpringRoles = new ArrayList<String>(1);
            for(TbDetalleUsuarioRol tbDetalleUsuarioRol : listaDetalleUsuarioRol){
                String idSprinRol = tbDetalleUsuarioRol.getTbRoles().getIdSpringSecurity();
                listaSpringRoles.add(idSprinRol);
            }
        }
        return listaSpringRoles;
    }
}
