/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package cas.dao;

import java.sql.CallableStatement;
import java.sql.Connection;
import javax.sql.DataSource;
import org.springframework.jdbc.datasource.DataSourceTransactionManager;

/**
 *
 * @author jacosta
 */
public class ConversacionCASSQLServer2005 implements ConversacionCASSQLServer2005Local{
    private DataSource dsCas;
    private DataSourceTransactionManager dsTransactionCas;

    public DataSource getDsCas() {
        return dsCas;
    }

    public void setDsCas(DataSource dsCas) {
        this.dsCas = dsCas;
    }

    public DataSourceTransactionManager getDsTransactionCas() {
        return dsTransactionCas;
    }

    public void setDsTransactionCas(DataSourceTransactionManager dsTransactionCas) {
        this.dsTransactionCas = dsTransactionCas;
        this.dsCas = dsTransactionCas.getDataSource();
    }
    //**************************************************************************
    @Override
    public boolean registrarAccionCasSqlServer2005(String codArea,String fecGeneracion,String log_user,String observacion,int codTipoAccion, String codClasiAccion,long numInscrip,Long numSolicitud,String codMedidor) throws Exception{
        boolean flag = false;
        Connection cn = null;
        CallableStatement cs = null;
        String msj = "";
        try {
            cn = this.dsCas.getConnection();
            cs = cn.prepareCall("{ call sp_registrar_accion_from_sisgeco(?,?,?,?,?,?,?,?,?,?) }");
            cs.setString(1, codArea);
            cs.setString(2, fecGeneracion);
            cs.setString(3, log_user);
            cs.setString(4, observacion);
            cs.setInt(5, codTipoAccion);
            cs.setString(6, codClasiAccion);
            cs.setInt(7, (int)numInscrip);
            cs.setString(8, numSolicitud!=null?String.valueOf(numSolicitud):null);
            cs.setString(9, codMedidor);
            cs.registerOutParameter(10, java.sql.Types.VARCHAR);
            cs.execute();
            msj = cs.getString(10);
            cs.close();
            if(msj.trim().equals("EXITO")){
                flag = true;
            }
        } catch (Exception e) {
            throw e;
        }finally{
            if(cn!=null && !cn.isClosed()){
                cn.close();
            }
        }
        return flag;
    }
}
