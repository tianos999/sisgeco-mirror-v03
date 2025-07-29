/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package servicio;

import helper.Fecha;
import java.io.File;
import java.math.BigDecimal;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.text.ParseException;
import java.util.ArrayList;
import java.util.List;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import pojo.RecibosFacturacionCobradosPorBancos;
import pojo.entity.fac_TableBeanBinding_Baja_Recibo_Facturacion_Para_Bancos;

/**
 *
 * @author jacosta
 */
public class SQLiteRecibosParaBancos {
    public boolean preparar(String rutaArchivo) {
        new File(rutaArchivo).delete();
        try {
            Class.forName("org.sqlite.JDBC");
            conexionBD = DriverManager.getConnection("jdbc:sqlite:" + rutaArchivo);
            Statement st = conexionBD.createStatement();
            st.executeUpdate(tb_recibo_facturacion);
            st.executeUpdate(tb_recibos_facturacion_indice_ni);
            st.close();
            return true;
        } catch (ClassNotFoundException ex) {
            verlog.warn("ClassNotFoundException-->preparar", ex);
        } catch (SQLException ex) {
            verlog.warn("SQLException-->preparar", ex);
        } finally {
            verlog.debug("BD preparada Correctamente");
        }
        return false;
    }
    public boolean prepararParaConsultar(String rutaArchivo) {       
        try {
            Class.forName("org.sqlite.JDBC");
            conexionBD = DriverManager.getConnection("jdbc:sqlite:" + rutaArchivo);            
            return true;
        } catch (ClassNotFoundException ex) {
            verlog.warn("ClassNotFoundException-->preparar", ex);
        } catch (SQLException ex) {
            verlog.warn("SQLException-->preparar", ex);
        } finally {
            verlog.debug("BD preparada Correctamente para consultar");
        }
        return false;
    }
    public boolean guardarReciboFacturacion(List<fac_TableBeanBinding_Baja_Recibo_Facturacion_Para_Bancos> listaReciboFacturacionFlag) throws SQLException, ParseException {
        String sqltemp = "INSERT INTO tb_recibo_facturacion(id_corr_recfac,reccol_serie,reccol_codigo,reccol_verificacion,"+
                "total_pendiente,dni,ruc,nombre_completo_cliente,anio_facturacion,mes_facturacion,id_provincia,id_distrito,"+
                "id_ciclo,num_inscripcion,cod_catastral) values (?,?,?,?,?,?,?,?,?,?,?,?,?,?,?)";
        int control = 0;

        conexionBD.setAutoCommit(false);
        PreparedStatement pst = conexionBD.prepareStatement(sqltemp);
        int pos = 0;
        for (fac_TableBeanBinding_Baja_Recibo_Facturacion_Para_Bancos aux : listaReciboFacturacionFlag) {
            pos = 0;
            pst.setObject(++pos, aux.getIdCorrRecfac());
            pst.setObject(++pos, aux.getReccolSerie());
            pst.setObject(++pos, aux.getReccolCodigo());
            pst.setObject(++pos, aux.getReccolVerificacion());
            pst.setObject(++pos, aux.getTotalPendiente());
            pst.setObject(++pos, (aux.getIdTipoDocumentoT().equals("1") ? aux.getIdCliente() : ""));
            pst.setObject(++pos, (aux.getIdTipoDocumentoT().equals("2") ? aux.getIdCliente() : ""));
            pst.setObject(++pos, aux.getNombreCompletoCliente());
            pst.setObject(++pos, aux.getAnioFacturacion());
            pst.setObject(++pos, aux.getMesFacturacion());
            pst.setObject(++pos, aux.getIdProvincia());
            pst.setObject(++pos, aux.getIdDistrito());
            pst.setObject(++pos, aux.getIdCiclo());
            pst.setObject(++pos, aux.getNumInscripcion());
            pst.setObject(++pos, aux.getCodigoCatastral());
            pst.executeUpdate();
            if (control == COMMITON) {
                conexionBD.commit();
                control = -1;
            }
            control++;
        }
        conexionBD.commit();
        conexionBD.setAutoCommit(true);
        pst.close();
        verlog.debug("Tarea Bajar Recibos Completada");
        return true;
    }
    public List<RecibosFacturacionCobradosPorBancos> obtenerReciboFacturacionCobradosPorBanco() throws SQLException, ParseException {
        List<RecibosFacturacionCobradosPorBancos> lista = new ArrayList<RecibosFacturacionCobradosPorBancos>(1);
        String sqltemp = "SELECT id_corr_recfac,reccol_serie,reccol_codigo,reccol_verificacion,total_pendiente,dni,"+
                "ruc,nombre_completo_cliente,num_inscripcion,cod_catastral,fecha_pago FROM  tb_recibo_facturacion";
        
        PreparedStatement pst = conexionBD.prepareStatement(sqltemp);
        ResultSet rset = pst.executeQuery();
        while(rset.next()){
            RecibosFacturacionCobradosPorBancos temp = new RecibosFacturacionCobradosPorBancos();
            temp.setIdCorrRecfac(Long.parseLong(String.valueOf(rset.getInt(1))));
            temp.setReccolSerie(rset.getString(2));
            temp.setReccolCodigo(rset.getString(3));
            temp.setReccolVerificacion(rset.getString(4));
            temp.setTotalPendiente(new BigDecimal(rset.getString(5)));
            temp.setDni(rset.getString(6));
            temp.setRuc(rset.getString(7));
            temp.setNombreCompletoCliente(rset.getString(8));
            temp.setNumInscripcion(Long.parseLong(String.valueOf(rset.getInt(9))));
            temp.setCodigoCatastral(rset.getString(10));
            temp.setFechaPago(new Fecha(rset.getString(11), Fecha.DATE_FORMAT_NOW).getDate());
            lista.add(temp);
        }
        rset.close();
        pst.close();
        return lista;
    }
    public boolean desconectar() {
        try {
            conexionBD.close();
            return true;
        } catch (SQLException ex) {
            try {
                conexionBD.close();
                return true;
            } catch (SQLException ex1) {
                return false;
            }
        }
    }
    
    
    private Connection conexionBD = null;
    private final int COMMITON = 1000;
    private static Logger verlog = LoggerFactory.getLogger(SQLiteRecibosParaBancos.class);
    private final String tb_recibo_facturacion = "CREATE TABLE tb_recibo_facturacion("
            + "id_corr_recfac integer PRIMARY KEY ,"
            + "reccol_serie text ,"
            + "reccol_codigo text ,"
            + "reccol_verificacion text ,"
            + "total_pendiente text ,"
            + "dni text ,"
            + "ruc text ,"
            + "nombre_completo_cliente text ,"
            + "anio_facturacion integer ,"
            + "mes_facturacion integer ,"
            + "id_provincia integer ,"
            + "id_distrito integer ,"
            + "id_ciclo integer,"
            + "num_inscripcion integer,"
            + "cod_catastral text,"
            +"fecha_pago text)";
    private final String tb_recibos_facturacion_indice_ni = "CREATE INDEX in_rfc_ni on tb_recibo_facturacion(num_inscripcion);";
}
