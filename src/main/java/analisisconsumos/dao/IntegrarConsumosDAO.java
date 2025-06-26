/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */

package analisisconsumos.dao;

import java.sql.CallableStatement;
import java.sql.Connection;
import java.sql.SQLException;

import javax.sql.DataSource;

import org.springframework.jdbc.datasource.DataSourceTransactionManager;

/**
 *
 * @author vanessa
 */

public class IntegrarConsumosDAO implements IntegrarConsumosDAOLocal {
    
    @Override
    public String  ejecutaIntegracionTotfac( ) throws SQLException{
        String ban = "";
        Connection cn = null;
        CallableStatement cs = null;
        try {
            cn = this.dsComercial.getConnection();
            cs = cn.prepareCall("{ call spEjecutarIntegracionTotfac(?) }");
            cs.registerOutParameter(1, java.sql.Types.VARCHAR );
            cs.execute();
            ban = cs.getString( 1 );
            cs.close();
        } catch (SQLException ex) {
            ban = ex.getMessage();            
        }finally{
            if(cn!=null && !cn.isClosed()){
                cn.close();
            }
        }
        //
        return ban;
    }

    @Override
    public String procesarTotfac( String log_user ) throws Exception{
        String ban = "";
        Connection cn = null;
        CallableStatement cs = null;
        try {
            cn = this.dsComercial.getConnection();
            cs = cn.prepareCall("{ call spEjecutarLlenadoTotfac( ? ) }");
            cs.registerOutParameter(1, java.sql.Types.VARCHAR);
            cs.execute();
            ban = cs.getString(1);
            cs.close();
        } catch (SQLException ex) {
            ban = ex.getMessage();
            throw ex;
        }finally{
            if(cn!=null && !cn.isClosed()){
                cn.close();
            }
        }
        return ban;
    }

   DataSource dsComercial;
    DataSourceTransactionManager traComercial;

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
        dsComercial=traComercial.getDataSource();
    }
}
