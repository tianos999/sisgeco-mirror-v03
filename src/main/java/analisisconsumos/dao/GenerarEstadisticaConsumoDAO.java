/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package analisisconsumos.dao;

import java.sql.CallableStatement;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

import javax.sql.DataSource;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.jdbc.datasource.DataSourceTransactionManager;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetails;

import helper.Comando;
import helper.PropiedadesSistema;

/**
 *
 * @author Vanessa Velarde Silva
 */
public class GenerarEstadisticaConsumoDAO implements GenerarEstadisticaConsumoDAOLocal {

    @Override
    public void procesarDatosConsumoAnio(String anio) {
        Connection cn = null;
        Statement sent = null;
        ResultSet res = null;
        try {
            String url = "jdbc:odbc:con_mc";
            String username = "";
            String password = "";

            Class.forName("sun.jdbc.odbc.JdbcOdbcDriver");
            cn = DriverManager.getConnection(url, username, password);

            sent = cn.createStatement();
            sent.execute("update tb_param set valor = '" + anio + "' where cod = '01'");

            res = sent.executeQuery("select valor from tb_param where cod = '03'");
            res.next();
            String path = res.getString(1).trim();
            Runtime.getRuntime().exec("rundll32 url.dll,FileProtocolHandler " + path + Comando.TRASPONER);
        } catch (SQLException ex) {
            verlog.warn(ex.toString(), ex);
            //
        } catch (Exception ex) {
            //
        } finally {
            try {
                res.close();
                sent.close();
                cn.close();
            } catch (SQLException ex) {
                verlog.warn(ex.toString(), ex);
            }
        }
    }

    @Override
    public void procesarDatosCaidaConsumoPeriodo(int region, int zona, int categoria,
            String periodo_ini, String periodo_fin) throws Exception {
        CallableStatement cs = null;
        Connection cnRes = null;
        String query = "{call sp_ac_generaanalisisestadisticoregionzonacategoriarevisar_(?,?,?,?,?,?,?,?)}";
        try {
            cnRes = dsComercial.getConnection();
            cs = cnRes.prepareCall(query);
            cs.setInt(1, region);
            cs.setInt(2, zona);
            cs.setInt(3, categoria);
            cs.setString(4, periodo_ini);
            cs.setString(5, periodo_fin);
            cs.setString(6, SecurityContextHolder.getContext().getAuthentication() != null ? ((UserDetails) SecurityContextHolder.getContext().getAuthentication().getPrincipal()).getUsername() : "TestPrueba");
            cs.setString(7, PropiedadesSistema.getIp());
            cs.setString(8, PropiedadesSistema.getHost());
            cs.execute();
            cs.close();
        } catch (SQLException ex) {
            verlog.warn(ex.toString(), ex);
        } finally {
            if (cnRes != null && !cnRes.isClosed()) {
                cnRes.close();
            }
        }
    }

    @Override
    public void procesarDatosCaidaConsumoPeriodo(int region, int zona, int categoria,
            String periodo) throws Exception {
        CallableStatement cs = null;
        Connection cnRes = null;
        String query = "{call sp_ac_generaanalisisestadisticoregionzonacategoriarevisar1_(?,?,?,?,?,?,?)}";

        try {

            cnRes = dsComercial.getConnection();
            cs = cnRes.prepareCall(query);
            cs.setInt(1, region);
            cs.setInt(2, zona);
            cs.setInt(3, categoria);
            cs.setString(4, periodo);
            cs.setString(5, SecurityContextHolder.getContext().getAuthentication() != null ? ((UserDetails) SecurityContextHolder.getContext().getAuthentication().getPrincipal()).getUsername() : "TestPrueba");
            cs.setString(6, PropiedadesSistema.getIp());
            cs.setString(7, PropiedadesSistema.getHost());
            cs.execute();
            cs.close();
        } catch (Exception ex) {
            verlog.warn(ex.toString(), ex);
            throw new Exception("El proceso no se pudo concretar... " + ex.getClass().getName());
        } finally {
            if (cnRes != null && !cnRes.isClosed()) {
                cnRes.close();
            }
        }
    }

    @Override
    public int verificarDatosCaidaConsumoPeriodo(int region, int zona, int categoria,
            String periodo) throws Exception {
        CallableStatement cs = null;
        Connection cnRes = null;
        int num = 0;
        //String query = "{call sp_ac_verificarexisteanalisisestadistico(?,?,?,?,?)}";
        String query = "{call sp_ac_verificarexisteanalisisestadistico(?,?,?,?,?)}";

        try {
            cnRes = dsComercial.getConnection();
            cs = cnRes.prepareCall(query);
            cs.setInt(1, region);
            cs.setInt(2, zona);
            cs.setInt(3, categoria);
            cs.setString(4, periodo);
            cs.registerOutParameter(5, java.sql.Types.INTEGER);
            cs.execute();
            num = cs.getInt(5);
            cs.close();
        } catch (SQLException ex) {
            verlog.warn(ex.toString(), ex);
        } finally {
            if (cnRes != null && !cnRes.isClosed()) {
                cnRes.close();
            }
        }

        return num;
    }
    DataSource dsComercial;
    DataSourceTransactionManager traComercial;
    private static Logger verlog = LoggerFactory.getLogger(GenerarEstadisticaConsumoDAO.class);

    public DataSource getDsComercial() {
        return dsComercial;
    }

    public void setDsComercial(DataSource dsComercial) {
        this.dsComercial = dsComercial;
    }

    public DataSourceTransactionManager getTraComercial() {
        return traComercial;
    }

    public void setTraComercial(DataSourceTransactionManager traComercial) {
        this.traComercial = traComercial;
        dsComercial = traComercial.getDataSource();
    }
}
