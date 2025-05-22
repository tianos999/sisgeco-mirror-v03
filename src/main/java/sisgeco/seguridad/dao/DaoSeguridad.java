/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package sisgeco.seguridad.dao;

import java.util.List;
import org.hibernate.Query;
import org.hibernate.Session;
import org.hibernate.Transaction;
import org.hibernate.criterion.Order;
import org.hibernate.transform.Transformers;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import pojo.Usuario;
import sisgeco.seguridad.dao.entity.TbMotivoBloqueoFacadeLocal;
import sisgeco.seguridad.dao.entity.TbRolesFacadeLocal;
import sisgeco.seguridad.dao.entity.TbRolesPredeterminadosFacadeLocal;
import sisgeco.seguridad.dao.entity.TbSistemaFacadeLocal;
import sisgeco.seguridad.dao.entity.TbSolicitudesCambioContrasenaFacadeLocal;
import sisgeco.seguridad.dao.entity.TbUsuarioFacadeLocal;
import sisgeco.seguridad.entity.TbDetalleUsuarioRol;
import sisgeco.seguridad.entity.TbMotivoBloqueo;
import sisgeco.seguridad.entity.TbRoles;
import sisgeco.seguridad.entity.TbRolesPredeterminados;
import sisgeco.seguridad.entity.TbRolesPredeterminadosRoles;
import sisgeco.seguridad.entity.TbSistema;
import sisgeco.seguridad.entity.TbSolicitudesCambioContrasena;
import sisgeco.seguridad.entity.TbUsuario;
import sisgeco.seguridad.helper.Funciones;
import sisgeco.seguridad.pojo.ObjetoRolPredeterminado;

/**
 *
 * @author cristina
 */
public class DaoSeguridad implements DaoSeguridadLocal {

    TbSistemaFacadeLocal tbSistemaFacadeLocal;
    TbRolesFacadeLocal TbRolesFacadeLocal;
    TbUsuarioFacadeLocal tbUsuarioFacadeLocal;
    TbRolesPredeterminadosFacadeLocal tbRolesPredeterminadosFacadeLocal;
    TbMotivoBloqueoFacadeLocal tbMotivoBloqueoFacadeLocal;
    TbSolicitudesCambioContrasenaFacadeLocal tbSolicitudesCambioContrasenaFacadeLocal;

    public void setTbSolicitudesCambioContrasenaFacadeLocal(TbSolicitudesCambioContrasenaFacadeLocal tbSolicitudesCambioContrasenaFacadeLocal) {
        this.tbSolicitudesCambioContrasenaFacadeLocal = tbSolicitudesCambioContrasenaFacadeLocal;
    }

    public TbSolicitudesCambioContrasenaFacadeLocal getTbSolicitudesCambioContrasenaFacadeLocal() {
        return tbSolicitudesCambioContrasenaFacadeLocal;
    }

    public TbMotivoBloqueoFacadeLocal getTbMotivoBloqueoFacadeLocal() {
        return tbMotivoBloqueoFacadeLocal;
    }

    public void setTbMotivoBloqueoFacadeLocal(TbMotivoBloqueoFacadeLocal tbMotivoBloqueoFacadeLocal) {
        this.tbMotivoBloqueoFacadeLocal = tbMotivoBloqueoFacadeLocal;
    }

    public TbUsuarioFacadeLocal getTbUsuarioFacadeLocal() {
        return tbUsuarioFacadeLocal;
    }

    public void setTbUsuarioFacadeLocal(TbUsuarioFacadeLocal tbUsuarioFacadeLocal) {
        this.tbUsuarioFacadeLocal = tbUsuarioFacadeLocal;
    }

    public TbRolesFacadeLocal getTbRolesFacadeLocal() {
        return TbRolesFacadeLocal;
    }

    public void setTbRolesFacadeLocal(TbRolesFacadeLocal TbRolesFacadeLocal) {
        this.TbRolesFacadeLocal = TbRolesFacadeLocal;
    }

    public TbSistemaFacadeLocal getTbSistemaFacadeLocal() {
        return tbSistemaFacadeLocal;
    }

    public void setTbSistemaFacadeLocal(TbSistemaFacadeLocal tbSistemaFacadeLocal) {
        this.tbSistemaFacadeLocal = tbSistemaFacadeLocal;
    }

    public TbRolesPredeterminadosFacadeLocal getTbRolesPredeterminadosFacadeLocal() {
        return tbRolesPredeterminadosFacadeLocal;
    }

    public void setTbRolesPredeterminadosFacadeLocal(TbRolesPredeterminadosFacadeLocal tbRolesPredeterminadosFacadeLocal) {
        this.tbRolesPredeterminadosFacadeLocal = tbRolesPredeterminadosFacadeLocal;

    }
    private static Logger verlog = LoggerFactory.getLogger(DaoSeguridad.class);

    public void registrarCambioContrasenia(Session s, TbSolicitudesCambioContrasena tbSolicitudesCambioContrasena) throws Exception {
        this.tbSolicitudesCambioContrasenaFacadeLocal.create(s, tbSolicitudesCambioContrasena);
    }
    
    @Override
    public TbSistema buscarTbSistema(Session s, int codigo) {

        TbSistema tbSistema;
        tbSistema = (TbSistema) s.getNamedQuery("TbSistema.findByNumSistema").setInteger("numSistema", codigo).uniqueResult();

        return tbSistema;
    }

    @Override
    public boolean registrarTbSistema(Session s, TbSistema tbSistema) throws Exception {

        Transaction tx;
        tx = s.beginTransaction();
        boolean graba;
        graba = false;

        try {
            tx.begin();
            s.save(tbSistema);
            s.flush();
            graba = true;
            tx.commit();
        } catch (Exception e) {
            if (tx != null) {
                tx.rollback();
            }
            throw e;
        }
        return graba;
    }

    @Override
    public List<TbSistema> obtenerListaStmas(Session s) throws Exception {
        List<TbSistema> tbSistema;
//return s.createCriteria(TbServicio.class).add(Expression.eq("flagSolicitudSimple", true)).addOrder(Order.asc("numServicio")).list();
//        tbSistema = s.getNamedQuery("TbSistema.findAll").list();
        tbSistema = s.createCriteria(TbSistema.class).addOrder(Order.asc("numSistema")).list();
        
        return tbSistema;
    }

    @Override
    public List<TbRoles> obtenerListaRoles(Session s) {

        List<TbRoles> tbRoles = null;
        try {
            tbRoles = s.getNamedQuery("TbRoles.findAll").list();
        } catch (Exception e) {
            verlog.warn("Error DAOSEGURIDAD obtenerListaRoles" + e.getMessage(), e);
        }
        return tbRoles;
    }

    @Override
    public List<TbUsuario> obtenerListaUsuarios(Session s) {
        List<TbUsuario> tbUsuario;
        tbUsuario = s.getNamedQuery("TbUsuario.findAll").list();
        return tbUsuario;
    }
    
    @Override
    public List<TbRoles> obtenerListaRolesStma(Session s, Integer idSistema) {
        List<TbRoles> tbRoles = null;
        try {
            Query query = s.createQuery("FROM TbRoles t WHERE t.numSistema.numSistema =? or t.rolPadre=-1").setInteger(0, idSistema);

            if (query.list() != null) {
                tbRoles = query.list();
            }

        } catch (Exception e) {
            verlog.warn(e.getMessage(), e);
        }

        return tbRoles;
    }

    @Override
    public void actualizarTbSistema(Session s, TbSistema tb) throws Exception {
        try {
            this.tbSistemaFacadeLocal.edit(s, tb);
        } catch (Exception e) {
            verlog.warn(e.getMessage(), e);
            throw e;
        }
    }

    @Override
    public void registrarRol(Session s, TbRoles tbRoles) throws Exception {
        Transaction tx;
        tx = s.beginTransaction();

        try {
            tx.begin();
            s.save(tbRoles);
            s.flush();
            tx.commit();

        } catch (Exception e) {
            if (tx != null) {
                tx.rollback();
            }
        }

    }

    @Override
    public TbRoles buscarCodRol(Session s, Long codRolPadre) {

        TbRoles tbRoles = null;
        try {
            tbRoles = (TbRoles) s.getNamedQuery("TbRoles.findByNumRol").setLong("numRol", codRolPadre).uniqueResult();
        } catch (Exception e) {
            verlog.warn("Error en DAOSEGURIDA buscarCodRol" + e.getMessage(), e);
        }
        return tbRoles;
    }

    @Override
    public void actualizarTbRol(Session s, TbRoles tbRoles) throws Exception {
        try {
            this.TbRolesFacadeLocal.edit(s, tbRoles);
        } catch (Exception e) {
            verlog.warn("buscarCodRol" + e.getMessage(), e);
            throw e;
        }
    }

    @Override
    public TbRolesPredeterminados registrarRolPredeterminado(Session s, TbRolesPredeterminados tbRolPredeterminado) throws Exception {

        Transaction tx;
        tx = s.beginTransaction();
        try {
            tx.begin();
            s.save(tbRolPredeterminado);
            s.flush();
            tx.commit();
        } catch (Exception e) {
            if (tx != null) {
                tx.rollback();
            }
            throw e;
        }

        return tbRolPredeterminado;
    }

    @Override
    public void actualizaRolPredeterminado(Session s, ObjetoRolPredeterminado objetoRolPredeterminado) throws Exception {
        List<TbRolesPredeterminadosRoles> rolesRolPre = objetoRolPredeterminado.getTbRolPredeterminadoRoles();

        for (int i = 0; i < rolesRolPre.size(); i++) {
            s.save(rolesRolPre.get(i));
        }
        s.update(objetoRolPredeterminado.getTbRolPredeterminado());
//        this.tbRolesPredeterminadosFacadeLocal.edit(s, objetoRolPredeterminado.getTbRolPredeterminado());
    }

    @Override
    public boolean registraUsuario(Session s, TbUsuario tbUsuario) throws Exception {
        Transaction tx;
        boolean graba;
        Query query;
        String idUsuario;
        Integer corr = 0;
        tx = s.beginTransaction();
        graba = false;
        try {
            query = s.createSQLQuery("select nextval('secuencia_entidades')");
            if (query != null) {
                corr = Integer.parseInt(query.uniqueResult().toString());
            }
            if (tbUsuario.getIdTipoUsuario() == 3) {
                idUsuario = "" + corr;
                idUsuario = "E" + Funciones.lpad(idUsuario, '0', 7);
                tbUsuario.setIdUsuario(idUsuario);
            }
            tx.begin();
            s.save(tbUsuario);
            s.flush();
            tx.commit();
            graba = true;
        } catch (Exception e) {
            verlog.warn("registraUsuario(Session s, TbUsuario tbUsuario)",e);
            if (tx != null) {
                tx.rollback();
            }
        }
        return graba;
    }

    @Override
    public TbUsuario buscarTbUsuario(Session s, String idUsuario) throws Exception {
        TbUsuario tbUsu = null;
        try {
            tbUsu = (TbUsuario) s.getNamedQuery("TbUsuario.findByIdUsuario").setString("idUsuario", idUsuario).uniqueResult();
        } catch (Exception e) {
            verlog.warn("Error e" + e.getMessage());
            throw e;
        }

        return tbUsu;
    }

    @Override
    public boolean actualizaUsuario(Session s, TbUsuario tbUsuario) throws Exception {
        boolean flag = false;
        try {
            this.tbUsuarioFacadeLocal.edit(s, tbUsuario);
            flag = true;
        } catch (Exception e) {
            verlog.warn("Error dao actualiza Usuario" + e.getMessage(), e);
            throw e;
        }
        return flag;
    }

    @Override
    public List<TbRolesPredeterminados> obtenerListaRolesPredeterminados(Session s) throws Exception {

        List<TbRolesPredeterminados> tbRolesPre;
        try {

            tbRolesPre = s.getNamedQuery("TbRolesPredeterminados.findAll").list();
        } catch (Exception e) {
            verlog.warn("Error dao obtenerListaRolesPredeterminados" + e.getMessage(), e);
            throw e;
        }
        return tbRolesPre;
    }

    @Override
    public List<TbRolesPredeterminadosRoles> buscarTbRolPredeterminadoRoles(Session s, int idRolPredeterminado) throws Exception {

        List<TbRolesPredeterminadosRoles> lstRolPredeterminadoRoles = null;
        try {

            lstRolPredeterminadoRoles = s.getNamedQuery("TbRolesPredeterminadosRoles.findByNumRolPredeterminado").setInteger("numRolPredeterminado", idRolPredeterminado).list();

        } catch (Exception e) {
            verlog.warn("Error DAOSEGURIDAD buscarTbRolPredeterminadoRoles" + e.getMessage(), e);
            throw e;

        }
        return lstRolPredeterminadoRoles;
    }

    @Override
    public List<TbDetalleUsuarioRol> buscarTbDetalleUsuarioRol(Session s, String idUsuario) throws Exception {
        List<TbDetalleUsuarioRol> lista;
        try {
            lista = s.getNamedQuery("TbDetalleUsuarioRol.findByIdUsuario").setString("idUsuario", idUsuario).list();
        } catch (Exception e) {
            verlog.warn("Error DAOSEGURIDAD buscarTbDetalleUsuarioRol" + e.getMessage(), e);
            throw e;
        }
        return lista;
    }

    @Override
    public TbMotivoBloqueo buscarTbMotivoBloqueo(Session s, Long nroMotivoBloqueo) throws Exception {
        TbMotivoBloqueo tbmb;
        tbmb = (TbMotivoBloqueo) s.getNamedQuery("TbMotivoBloqueo.findByNumMotivoBloqueo").setLong("numMotivoBloqueo", nroMotivoBloqueo).uniqueResult();

        return tbmb;
    }

    @Override
    public void registrarTbMotivoBloqueo(Session s, TbMotivoBloqueo tbMotivo) throws Exception {
        Transaction tx;
        tx = s.beginTransaction();

        try {
            tx.begin();
            s.save(tbMotivo);
            s.flush();
            tx.commit();

        } catch (Exception e) {
            if (tx != null) {
                tx.rollback();
            }
        }
    }

    @Override
    public void actualizarTbMotivoBloqueo(Session s, TbMotivoBloqueo tbMotivo) throws Exception {

        try {
            this.tbMotivoBloqueoFacadeLocal.edit(s, tbMotivo);
        } catch (Exception e) {
            verlog.warn("ERROR DAO SEGURIDAD actualizarTbMotivoBloqueo" + e.getMessage(), e);
            throw e;
        }

    }

    @Override
    public void registrarDetalleUsuarioRol(Session s, TbDetalleUsuarioRol tbDetalleUsuarioRol) throws Exception {

        try {
            s.save(tbDetalleUsuarioRol);
        } catch (Exception e) {
            throw e;
        }
    }

    @Override
    public void eliminaRolesRolPredeterminado(Session s, Integer numRolPredeterminado) {
        Query createQuery = s.createQuery("DELETE FROM TbRolesPredeterminadosRoles t WHERE t.tbRolesPredeterminadosRolesPK.numRolPredeterminado = :numRolPredeterminado");
        createQuery.setInteger("numRolPredeterminado", numRolPredeterminado);
        createQuery.executeUpdate();
    }

    @Override
    public TbRolesPredeterminados buscarTbRolPredeterminado(Session s,
            int idRolPredeterminado) {
        TbRolesPredeterminados tbRolesPredeterminados = new TbRolesPredeterminados();

        tbRolesPredeterminados = (TbRolesPredeterminados) s.getNamedQuery("TbRolesPredeterminados.findByNumRolPredeterminado").setInteger("numRolPredeterminado", idRolPredeterminado).uniqueResult();

        return tbRolesPredeterminados;
    }

    @Override
    public List<TbMotivoBloqueo> buscarListaTbMotivosBloqueo(Session s) throws Exception {
        List<TbMotivoBloqueo> lista;
        try {
            lista = s.getNamedQuery("TbMotivoBloqueo.findAll").list();
            System.out.println("motivosBloqueo" + lista);
        } catch (Exception e) {
            verlog.warn("Error DAOSEGURIDAD buscarTbDetalleUsuarioRol" + e.getMessage(), e);
            throw e;
        }
        return lista;
    }

    @Override
    public List<TbSistema> buscarTbSistemas(Session s) throws Exception {
        List<TbSistema> lista;
        try {
            lista = s.getNamedQuery("TbSistema.findAll").list();
            System.out.println("Sistemas" + lista);
        } catch (Exception e) {
            verlog.warn("Error DAOSEGURIDAD buscarTbSistemas" + e.getMessage(), e);
            throw e;
        }
        return lista;
    }

    @Override
    public void eliminarDetalleUsuarioRol(Session s, TbDetalleUsuarioRol rolesAnt) throws Exception {

        Query createQuery = s.createQuery("DELETE FROM TbDetalleUsuarioRol t WHERE t.numDetalleUsuarioRol = :numDetalleUsuarioRol");
        createQuery.setLong("numDetalleUsuarioRol", rolesAnt.getNumDetalleUsuarioRol());
        createQuery.executeUpdate();
    }

    @Override
    public List<Usuario> getListaUsuarioNotificar(Session s, String idTipoNotificacionT, int idProvincia, int idDistrito) {
        List<Usuario> listaUsuario;       
        listaUsuario = s.createSQLQuery("select * from f_getlista_usuario_notificar(?,?,?)")
                .setString(0, idTipoNotificacionT)
                .setInteger(1, idProvincia)
                .setInteger(2, idDistrito)
                .setResultTransformer(Transformers.aliasToBean(Usuario.class)).list();
        return listaUsuario;
    }
    
    @Override
    public List<Usuario> obtenerListaUsuariosByProvinciaDistrito(Session s, Integer idProvincia, Integer idDistrito) {
        List<Usuario> listaUsuarios = null;
        try {
            listaUsuarios = s.createSQLQuery("select * from f_get_lista_usuario_provincia_distrito(?,?)")
                    .setInteger(0, idProvincia)
                    .setInteger(1, idDistrito)
                    .setResultTransformer(Transformers.aliasToBean(Usuario.class)).list();
        } catch (Exception e) {
            verlog.warn(e.getMessage(), e);
        }
        return listaUsuarios;
    }
    
    }
