/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package alertas.dao.entity;

import alertas.entity.TbNotificacionSistema;
import alertas.entity.TbNotificacionAlerta;
import alertas.to.TO_Mensaje_Usuario;
import alertas.to.TO_NotidicacionAlerta_Usuario;
import alertas.to.TO_NotificacionBusqueda;
import java.sql.CallableStatement;
import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.sql.DataSource;
import org.springframework.stereotype.Repository;

@Repository
public class DAOTbNotificacionAlerta {

    public static void insertar(DataSource dataSource, TbNotificacionAlerta alerta) throws SQLException {
        Connection cn = null;
        try {
            cn = dataSource.getConnection();
            CallableStatement pc = cn.prepareCall("{call alertas.insertar_mensaje_usuario(?,?,?)}");
            pc.setString(1, alerta.getDni_usu_origen());
            pc.setString(2, alerta.getDni_usu_destino());
            pc.setString(3, alerta.getMensaje_usuario());
            pc.execute();
        } catch (SQLException ex) {
            throw ex;
        } finally {
            cerrarConexion(cn);
        }
    }

    public static void insertarNotificacion(DataSource dataSource, TbNotificacionAlerta alerta) throws SQLException {
        Connection cn = null;
        try {
            cn = dataSource.getConnection();
            CallableStatement pc = cn.prepareCall("{call alertas.insertar_notificacion_usuario(?,?,?)}");
            pc.setString(1, alerta.getDni_usu_origen());
            pc.setString(2, alerta.getDni_usu_destino());
            pc.setString(3, alerta.getMensaje_usuario());
            pc.execute();
        } catch (SQLException ex) {
            throw ex;
        } finally {
            cerrarConexion(cn);
        }
    }

    public static void actualizarNotificacion(DataSource dataSource, TbNotificacionSistema tbNotificacionSistema) throws SQLException {
        Connection cn = null;
        try {
            cn = dataSource.getConnection();
            CallableStatement pc = cn.prepareCall("{call alertas.actualizar_notificacion(?,?)}");
            pc.setLong(1, tbNotificacionSistema.getId());
            pc.setString(2, tbNotificacionSistema.getNotificacionMensaje());
            pc.execute();
        } catch (SQLException ex) {
            throw ex;
        } finally {
            cerrarConexion(cn);
        }
    }

    public static List<TO_Mensaje_Usuario> cargarMensajesUsuario(DataSource dataSource, String dni_usu) throws SQLException {
        List<TO_Mensaje_Usuario> rpta = new ArrayList(1);
        Connection cn = null;
        try {
            cn = dataSource.getConnection();
            CallableStatement pc = cn.prepareCall("{call alertas.cargar_mensajes_usuario(?)}");
            pc.setString(1, dni_usu);
            ResultSet rs = pc.executeQuery();
            while (rs.next()) {
                rpta.add(new TO_Mensaje_Usuario(rs.getLong(1), rs.getString(2), rs.getString(3), rs.getString(4),
                        rs.getInt(5), rs.getBoolean(6), rs.getString(7), rs.getString(8), rs.getString(9)
                ));
            }
            return rpta;
        } catch (SQLException ex) {
            throw ex;
        } finally {
            cerrarConexion(cn);
        }
    }

    public static List<TO_NotificacionBusqueda> buscarNotificacionesIlikeMensaje(DataSource dataSource, String mensaje) throws SQLException {
        List<TO_NotificacionBusqueda> lista = new ArrayList<TO_NotificacionBusqueda>(1);
        Connection cn = null;
        try {
            cn = dataSource.getConnection();
            CallableStatement pc = cn.prepareCall("{call alertas.buscarNotificacionesIlikeMensaje(?)}");
            pc.setString(1, mensaje);
            ResultSet rs = pc.executeQuery();
            while (rs.next()) {
                lista.add(new TO_NotificacionBusqueda(rs.getLong(1), rs.getString(2), rs.getString(3)));
            }
            return lista;
        } catch (SQLException e) {
            throw e;
        } finally {
            cerrarConexion(cn);
        }
    }

    public static List<TO_NotidicacionAlerta_Usuario> cargarNotificacionesUsuario(DataSource dataSource, String dni_usu) throws SQLException {
        List<TO_NotidicacionAlerta_Usuario> rpta = new ArrayList(1);
        Connection cn = null;
        try {
            cn = dataSource.getConnection();
            CallableStatement pc = cn.prepareCall("{call alertas.cargar_notificaciones_usuario(?)}");
            pc.setString(1, dni_usu);
            ResultSet rs = pc.executeQuery();
            while (rs.next()) {
                rpta.add(new TO_NotidicacionAlerta_Usuario(rs.getLong(1), rs.getString(2)));
            }
            return rpta;
        } catch (SQLException ex) {
            throw ex;
        } finally {
            cerrarConexion(cn);
        }
    }

    public static boolean marcarMensajeLeido(DataSource dataSource, int id_mensaje) throws SQLException {
        Connection cn = null;
        try {
            cn = dataSource.getConnection();
            CallableStatement pc = cn.prepareCall("{call alertas.marcar_mensaje_leido(?)}");
            pc.setInt(1, id_mensaje);
            return pc.execute();
        } catch (SQLException ex) {
            throw ex;
        } finally {
            cerrarConexion(cn);
        }
    }

    public static boolean marcarNotificacionLeida(DataSource dataSource, int idMensaje) throws SQLException {
        return marcarMensajeLeido(dataSource, idMensaje);
    }

    private static void cerrarConexion(Connection cn) {
        if (cn != null) {
            try {
                cn.close();
            } catch (Exception e) {
                e.printStackTrace(System.err);
            }
        }
    }
}
