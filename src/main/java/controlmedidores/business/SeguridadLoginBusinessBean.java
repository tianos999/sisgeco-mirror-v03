/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */

package controlmedidores.business;


import java.sql.CallableStatement;
import java.sql.Connection;
import java.sql.SQLException;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.jdbc.datasource.DriverManagerDataSource;
import org.springframework.stereotype.Service;

@Service
public class SeguridadLoginBusinessBean implements SeguridadLoginBusinessLocal {
    
    // Add business logic below. (Right-click in editor and choose
    // "Insert Code > Add Business Method" or "Web Service > Add Operation")   
    
    private static Logger verlog = LoggerFactory.getLogger(SeguridadLoginBusinessBean.class);
    
    @Override
    public String loguear(String idSistema, String idSubsistema, String login, String password ) throws SQLException{
        byte ind = 0;
        String ban = "";
        Connection cn = null;
        CallableStatement cs = null;
        try {
            cn=this.dsSeguridad.getConnection();            
            cs = cn.prepareCall("{ call sp_verificarUsuarioComercial( ?, ?, ?, ?, ?, ? ) }");
            cs.setString(1, idSistema);
            cs.setString(2, idSubsistema);
            cs.setString(3, login);
            cs.setString(4, password);
            cs.registerOutParameter(5 , java.sql.Types.BIT);
            cs.registerOutParameter(6 , java.sql.Types.VARCHAR);
            cs.execute();
            ind = cs.getByte( 5 );
            ban = cs.getString( 6 );
            cs.close();
        } catch (SQLException ex) {
            ind = -1;
            ban = "";            
            verlog.warn(ex.toString(),ex);
            throw ex;
        } catch (Exception e){            
            verlog.warn(e.toString(),e);
        } finally{
            if(cn!=null && !cn.isClosed()){
                cn.close();
            }
        }
        return ind + ":"+ ban;
    }
    @Override
    public String actualizaEstado(String login,boolean estado) throws Exception{
        Connection cn = null;
        CallableStatement cs = null;
        String ban = "";
        try {
            cn = this.dsSeguridad.getConnection();
            cs = cn.prepareCall("{ call actualizarEstado( ?, ?, ?) }");
            cs.setString(1, login);
            cs.setBoolean(2, estado);
            cs.registerOutParameter(3 , java.sql.Types.VARCHAR);
            cs.execute();
            ban = cs.getString( 3 );
            cs.close();
        } catch (SQLException ex) {
            ban = ex.getMessage();
        } finally{
           if(cn!=null && !cn.isClosed()){
                cn.close();
            }
        }
        return ban;
    }

    public DriverManagerDataSource getDsSeguridad() {
        return dsSeguridad;
    }

    public void setDsSeguridad(DriverManagerDataSource dsSeguridad) {
        this.dsSeguridad = dsSeguridad;
    }

    private DriverManagerDataSource dsSeguridad;
}
