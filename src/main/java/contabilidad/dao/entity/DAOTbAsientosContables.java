/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package contabilidad.dao.entity;

import contabilidad.entity.TbAsientosContables;
import helper.Fecha;
import java.sql.CallableStatement;
import java.sql.Connection;
import java.sql.SQLException;
import java.sql.Types;
import javax.sql.DataSource;
import org.hibernate.Session;
import org.hibernate.jdbc.Work;
import org.springframework.stereotype.Repository;

/**
 *
 * @author jacosta
 */
@Repository
public class DAOTbAsientosContables {
    public static void insertarAsientoContable(Session session,final TbAsientosContables asientoContable) throws Exception{
        try {
            session.doWork(new Work() {
                @Override
                public void execute(Connection cn) throws SQLException {
                    CallableStatement pc = cn.prepareCall("{call contabilidad.insertar_asiento_contable(?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?)}");
                    pc.setInt(1, asientoContable.getAnio());
                    pc.setInt(2, asientoContable.getMes());
                    pc.setString(3, asientoContable.getHora_asiento());
                    pc.setString(4, asientoContable.getNumero_cuenta());
                    pc.setLong(5, asientoContable.getId_concepto());
                    pc.setInt(6, asientoContable.getId_tipo_movimiento());
                    pc.setBigDecimal(7, asientoContable.getMonto());
                    pc.setInt(8, asientoContable.getId_tipo_documento_sustento());
                    pc.setString(9, asientoContable.getDocumento_serie());
                    pc.setString(10, asientoContable.getDocumento_numero());
                    pc.setString(11, asientoContable.getDocumento_verificacion());
                    pc.setInt(12, asientoContable.getId_momento());
                    pc.setInt(13, asientoContable.getIdProvincia());
                    pc.setInt(14, asientoContable.getIdDistrito());
                    if(asientoContable.getNumInscripcion()!= null) pc.setLong(15, asientoContable.getNumInscripcion());
                    else pc.setNull(15, Types.INTEGER);                    
                    pc.setString(16, asientoContable.getDocumentoSerieOri());
                    pc.setString(17, asientoContable.getDocumentoNumeroOri());
                    pc.setString(18, asientoContable.getDocumentoVerificacionOri());
                    pc.setString(19, asientoContable.getIdTipoReciboOrigen());
                    pc.setLong(20, asientoContable.getNumAsientoContableGenerado());
                    if(asientoContable.getIdProvinciaCancelado() != null) pc.setInt(21, asientoContable.getIdProvinciaCancelado());
                    else pc.setNull(21, Types.INTEGER);                    
                    if(asientoContable.getIdDistritoCancelado() != null) pc.setInt(22, asientoContable.getIdDistritoCancelado());
                    else pc.setNull(22, Types.INTEGER);                    
                    if(asientoContable.getAnioOrigen()!= null) pc.setInt(23, asientoContable.getAnioOrigen());
                    else pc.setNull(23, Types.INTEGER);                    
                    if(asientoContable.getMesOrigen() != null) pc.setInt(24, asientoContable.getMesOrigen());
                    else pc.setNull(24, Types.INTEGER);
                    pc.setBoolean(25, asientoContable.getFlagReclasificacion());
                    pc.setString(26, asientoContable.getTipoCarteraContable());
                    pc.execute();
                    pc.close();
                }
            });
            
        } catch (Exception ex) {
            throw ex;
        }
    }
    public static String insertarAsientoContableRecibosFacturacionGenerados(Session session,final int v_anio_facturacion,final int v_mes_facturacion,final int v_id_provincia,final int v_id_distrito,final int v_id_ciclo) throws Exception{
        final String[] msj =  {null};
        try {
            session.doWork(new Work() {
                @Override
                public void execute(Connection cn) throws SQLException {
                    CallableStatement pc = cn.prepareCall("{call sp_fa_genera_asientos_contables_recibo_facturacion(?,?,?,?,?,?)}");
                    pc.setInt(1, v_anio_facturacion);
                    pc.setInt(2, v_mes_facturacion);
                    pc.setInt(3, v_id_provincia);
                    pc.setInt(4, v_id_distrito);
                    pc.setInt(5, v_id_ciclo);
                    pc.registerOutParameter(6, java.sql.Types.VARCHAR);
                    pc.execute();
                    msj[0] = pc.getString(6);
                    pc.close();
                }
            });
            
        } catch (Exception ex) {
            throw ex;
        }
        
        return msj[0];
    }
    public static Long insertarNumeroAsientoContable(Session session) throws Exception{
        final Long[] ban = {null};
        try {
            session.doWork(new Work() {
                @Override
                public void execute(Connection cn) throws SQLException {
                    CallableStatement pc = cn.prepareCall("{call contabilidad.insertar_asientos_contables_rv(?,?)}");
                    pc.setDate(1, new  java.sql.Date(new Fecha().getTime()));
                    pc.registerOutParameter(2, java.sql.Types.BIGINT);
                    pc.execute();
                    ban[0]  = pc.getLong(2);
                    pc.close();
                }
            });
            
        } catch (Exception ex) {
            throw ex;
        }
        return ban[0];
    }
    public static Long actualizarAsientoContableRecaudacionTicket(Session session,final Long ticket,final Long asiento) throws Exception{
        final Long[] ban = {null};
        try {
            session.doWork(new Work() {
                @Override
                public void execute(Connection cn) throws SQLException {
                    CallableStatement pc = cn.prepareCall("{call contabilidad.sp_rec_actualizar_ticket_asiento(?,?)}");
                pc.setLong(1, ticket);
                pc.setLong(2, asiento);
                pc.execute();
                pc.close();
                }
            });
            
        } catch (Exception ex) {
            throw ex;
        }
        return ban[0];
    }
}
