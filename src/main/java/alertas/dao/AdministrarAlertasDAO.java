package alertas.dao;

import alertas.dao.entity.DAOTbNotificacionAlerta;
import alertas.entity.TbNotificacionSistema;
import alertas.entity.TbNotificacionAlerta;
import alertas.to.TO_Mensaje_Usuario;
import alertas.to.TO_NotidicacionAlerta_Usuario;
import alertas.to.TO_NotificacionBusqueda;
import java.sql.SQLException;
import java.util.List;
import javax.sql.DataSource;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.jdbc.datasource.DataSourceTransactionManager;
import org.springframework.stereotype.Repository;

import sisgeco.seguridad.ws.unicasesion.SisgecoWsLector;

/**
 *
 * @author martin
 */
@Repository
public class AdministrarAlertasDAO {

    @Autowired
    @Qualifier("traAlertas")
    private DataSourceTransactionManager dsComercialAlertas;

    @Autowired
    @Qualifier("alertasDs")
    private DataSource dataSourceAlertas;

    @Autowired
    private SisgecoWsLector sisgecoWsLector;

    public DataSourceTransactionManager getDsComercialAlertas() {
        return dsComercialAlertas;
    }
      
    public void setDsComercialAlertas(DataSourceTransactionManager dsComercialAlertas) {
        this.dsComercialAlertas = dsComercialAlertas;
        this.dataSourceAlertas = dsComercialAlertas.getDataSource();
    }

    public void guardarMensajeUsuario(String dni_usu_orig, String dni_usu_destino, String mensaje) throws SQLException {
        DAOTbNotificacionAlerta.insertar(dataSourceAlertas, new TbNotificacionAlerta(dni_usu_orig, dni_usu_destino, mensaje));
        Thread t = new Thread(new Runnable() {

            @Override
            public void run() {
                sisgecoWsLector.notificarMensajesUsuariosEvento();
            }
        });
        t.start();
    }

    public List<TO_Mensaje_Usuario> cargarMensajesUsuario(String dni_usu) throws SQLException {
        return DAOTbNotificacionAlerta.cargarMensajesUsuario(dataSourceAlertas, dni_usu);
    }

    public void guardarNotificacion(String dni_usu_orig, String dni_usu_destino, String mensaje) throws SQLException {
        DAOTbNotificacionAlerta.insertarNotificacion(dataSourceAlertas, new TbNotificacionAlerta(dni_usu_orig, dni_usu_destino, mensaje));
        Thread t = new Thread(new Runnable() {

            @Override
            public void run() {
               sisgecoWsLector.notificarMensajesUsuariosEvento();
            }
        });
        t.start();
    }

    public void actualizarNotificacion(TbNotificacionSistema tbNotificacionSistema) throws SQLException {
        DAOTbNotificacionAlerta.actualizarNotificacion(dataSourceAlertas, tbNotificacionSistema);
    }

    public List<TO_NotificacionBusqueda> buscarNotificacionesIlikeMensaje(String mensaje) throws SQLException {
        return DAOTbNotificacionAlerta.buscarNotificacionesIlikeMensaje(dataSourceAlertas, mensaje);
    }

    public void guardarLoteNotificacion(String dni_usu_orig, String mensaje, List<String> dnis_usu_destino) throws RuntimeException {
        try {
            for (String dni_usu_destino : dnis_usu_destino) {
                DAOTbNotificacionAlerta.insertarNotificacion(dataSourceAlertas, new TbNotificacionAlerta(dni_usu_orig, dni_usu_destino, mensaje));
            }
        } catch (SQLException ex) {
            throw new RuntimeException(ex.getMessage());
        }
    }

    public boolean marcarMensajeLeido(int id_mensaje) throws SQLException {
        return DAOTbNotificacionAlerta.marcarMensajeLeido(dataSourceAlertas, id_mensaje);
    }

    public List<TO_NotidicacionAlerta_Usuario> cargarNotificacionesUsuario(String dniUsuario) throws SQLException {
        return DAOTbNotificacionAlerta.cargarNotificacionesUsuario(dataSourceAlertas, dniUsuario);
    }

    public boolean marcarNotificacionLeida(int idMensaje) throws SQLException {
        return DAOTbNotificacionAlerta.marcarNotificacionLeida(dataSourceAlertas, idMensaje);
    }
}
