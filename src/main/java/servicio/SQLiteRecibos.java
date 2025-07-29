/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package servicio;

import java.io.File;
import java.math.BigDecimal;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.text.ParseException;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import pojo.Tb_Global;
import pojo.entity.fac_TableBeanBinding_Baja_Caritas_Suministro;
import pojo.fac_TableBeanBinding_Baja_Caritas_SuministroPK;
import pojo.entity.fac_TableBeanBinding_Baja_Desague_Industrial_Facturado;
import pojo.entity.fac_TableBeanBinding_Baja_QR_Visa_Suministro;
import pojo.fac_TableBeanBinding_Baja_QR_Visa_SuministroPK;
import pojo.entity.fac_TableBeanBinding_Baja_Recibo_Facturacion;
import pojo.entity.fac_TableBeanBinding_Baja_Recibo_Facturacion_Cargos;
import pojo.entity.fac_TableBeanBinding_Baja_Recibos_Datos1;
import pojo.entity.fac_TableBeanBinding_Baja_Recibos_Datos2;
import pojo.entity.fac_TableBeanBinding_Baja_Recibos_Datos3;
import pojo.entity.fac_TableBeanBinding_Baja_Recibos_Datos4;
import pojo.entity.fac_TableBeanBinding_Baja_Recibos_Grupos;
import pojo.entity.fac_TableBeanBinding_Baja_Recibos_RutasReparto;
import pojo.entity.fac_TableBeanBinding_Baja_Recibos_SectoresComerciales;

/**
 *
 * @author test
 */
public class SQLiteRecibos {

    private Connection conexionBD = null;
    private final int COMMITON = 10;
    private final String tb_recibo_facturacion_ = "CREATE TABLE \"tb_recibo_facturacion\" ( \"id_corr_recfac\"  integer, \"reccol_serie\"  text, \"reccol_codigo\"  text, \"reccol_verificacion\"  text, \"fecha_emision\"  text, \"fecha_vencimiento\"  text, \"monto_pendiente\"  text, \"monto_pendiente_no_imponible\"  text, \"igv_calculado\"  text, \"igv_utilizado\"  text, \"total_pendiente\"  text, \"redondeo\"  text, \"mensaje_basico\"  text DEFAULT '', \"mensaje_aviso\"  text DEFAULT '', \"mensaje_especial\"  text DEFAULT '', \"mensaje_dirigido\"  text DEFAULT '', \"id_tipo_documento_t\"  text, \"id_cliente\"  text, \"nombre_completo_cliente\"  text, \"num_meses_atrasados\"  integer DEFAULT 0, \"volumen_agua\"  integer, \"volumen_desague\"  integer, \"recibo_anterior\"  text, \"saldo_recibos_anteriores\"  numeric, \"direccion_completa\"  text, \"num_inscripcion\"  integer, \"flag\"  boolean DEFAULT 1, PRIMARY KEY (\"id_corr_recfac\" ASC) )     ";
    private final String tb_recibo_facturacion = "CREATE TABLE tb_recibo_facturacion("
            + "id_corr_recfac integer PRIMARY KEY ,"
            + "reccol_serie text ,"
            + "reccol_codigo text ,"
            + "reccol_verificacion text ,"
            + "id_estado_recibo_t integer ,"
            + "fecha_emision text ,"
            + "fecha_vencimiento text,"
            + "fecha_cancelado text,"
            + "monto_pendiente text ,"
            + "monto_pendiente_no_imponible text,"
            + "igv_calculado text ,"
            + "igv_utilizado text ,"
            + "total_pendiente text ,"
            + "redondeo text ,"
            + "mensaje_basico text  DEFAULT '',"
            + "mensaje_aviso text  DEFAULT '',"
            + "mensaje_especial text  DEFAULT '',"
            + "mensaje_dirigido text  DEFAULT '',"
            + "id_tipo_documento_t text ,"
            + "id_cliente text ,"
            + "nombre_completo_cliente text ,"
            + "num_meses_atrasados integer DEFAULT 0,"
            + "id_provincia_cancelado integer,"
            + "id_distrito_cancelado integer,"
            + "flag_afectado_nota boolean ,"
            + "flag_en_convenio boolean ,"
            + "id_corr_tb_nota integer,"
            + "anio_facturacion integer ,"
            + "mes_facturacion integer ,"
            + "id_usuario_facturacion text ,"
            + "id_usuario_pago text,"
            + "volumen_agua integer ,"
            + "volumen_desague integer ,"
            + "recibo_anterior text,"
            + "saldo_recibos_anteriores numeric,"
            + "id_provincia integer ,"
            + "id_distrito integer ,"
            + "id_corr_tipo_pago_recibo integer,"
            + "direccion_completa text ,"
            + "fecha_registro_pago text,"
            + "id_ciclo integer,"
            + "flag_judicial boolean DEFAULT 0,"
            + "num_inscripcion integer,"
            + "flag boolean DEFAULT 1,"
            + "monto_observado_reclamo numeric,"
            + "url_estructura_tarifaria text)";
    private final String tb_global = "CREATE TABLE tb_global ( anio  INTEGER NOT NULL, mes  INTEGER NOT NULL, ciclo  INTEGER NOT NULL, desc_provincia  TEXT(20) NOT NULL, desc_distrito  TEXT(20) NOT NULL, id_provincia  INTEGER NOT NULL, id_distrito  INTEGER NOT NULL,total_recibos  INTEGER NOT NULL );";
    private final String tb_recibos_facturacion_indice_ni = "CREATE INDEX in_rfc_ni on tb_recibo_facturacion(num_inscripcion);";
    private final String tb_recibo_facturacion_cargos = "CREATE TABLE tb_recibo_facturacion_cargos(id_corr_recibo_facturacion_cargos integer PRIMARY KEY,id_corr_recfac integer,concepto_cargo text,monto_cargado numeric,imponible boolean,num_cuota integer,total_cuotas integer,id_concepto integer,id_corr_convenios integer);";
    private final String tb_recibo_facturacion_cargos_indice = "CREATE INDEX in_rfc on tb_recibo_facturacion_cargos(id_corr_recfac);";
    private final String tb_grupo = "CREATE TABLE tb_grupo ( num_grupo  INTEGER(32) NOT NULL, descripcion_grupo  TEXT(200) NOT NULL, PRIMARY KEY (num_grupo) );";
    //num_ruta_reparto en este caso se refiere a id_corr_ruta_reparto, corregir en un momento posterior
    private final String tb_ruta_reparto = "CREATE TABLE tb_ruta_reparto (id_sector_comercial  INTEGER(32), num_ruta_reparto  INTEGER(32) NOT NULL, descripcion_ruta  TEXT(20) NOT NULL, PRIMARY KEY (id_sector_comercial, num_ruta_reparto));";
    private final String tb_sector_comercial = "CREATE TABLE tb_sector_comercial ( id_provincia  INTEGER NOT NULL, id_distrito  INTEGER NOT NULL, id_sector_comercial  INTEGER(32) NOT NULL, descripcion_sector  TEXT(100) NOT NULL, PRIMARY KEY (id_provincia, id_distrito, id_sector_comercial));";
    private final String tb_datos1 = "CREATE TABLE datos1 ( id_corr_recfac  INTEGER, num_inscripcion  INTEGER, id_origen_consumo_t  TEXT, consumo_agua  INTEGER, consumo_desague  INTEGER, lectura_anterior  INTEGER, lectura_actual  INTEGER, id_medidor  TEXT, fecha_lectura  TEXT, fecha_lectura_anterior  TEXT, PRIMARY KEY (id_corr_recfac) );";
    private final String tb_datos2 = "CREATE TABLE datos2 ( num_inscripcion  INTEGER, f_getcodigocatastral  TEXT, num_grupo  INTEGER, id_corr_ruta_reparto  INTEGER, num_secuencia_reparto  INTEGER, rutacon  TEXT, PRIMARY KEY (num_inscripcion) );";
    private final String tb_datos2_indice_rs = "CREATE INDEX datos2_indice_rs on datos2 (id_corr_ruta_reparto ASC, num_secuencia_reparto ASC);";
    private final String tb_datos3 = "CREATE TABLE datos3 ( id_periodo_anio  INTEGER, id_periodo_mes  INTEGER, num_inscripcion  INTEGER, historial_consumos  INTEGER, PRIMARY KEY (id_periodo_anio ASC, id_periodo_mes ASC, num_inscripcion ASC));";
    private final String tb_datos3_indice = "CREATE INDEX datos3_indice_ni on datos3 (num_inscripcion ASC);";
    private final String tb_datos4 = "CREATE TABLE datos4 ( num_inscripcion  INTEGER, nuu  TEXT,horario  TEXT,cuu  TEXT,tarifa  TEXT, PRIMARY KEY (num_inscripcion));";
    private final String tb_datos4_indice = "CREATE INDEX datos4_indice_ni on datos4 (num_inscripcion ASC);";
    private final String tb_desague_industrial_facturado = "CREATE TABLE tb_desague_industrial_facturado (id_corr_desague_industrial_facturado integer PRIMARY KEY,"
            + "num_inscripcion integer,"
            + "vma_dqo numeric,"
            + "inspeccion_dqo numeric,"
            + "vma_dbo numeric,"
            + "inspeccion_dbo numeric,"
            + "vma_sst numeric,"
            + "inspeccion_sst numeric,"
            + "vma_ayg numeric,"
            + "inspeccion_ayg numeric,"
            + "factor_ajuste_dqo numeric,"
            + "factor_ajuste_dbo numeric,"
            + "factor_ajuste_sst numeric,"
            + "factor_ajuste_ayg numeric,"
            + "factor_ajuste_calculado_resultante numeric,"
            + "importe_desague_facturado numeric,"
            + "importe_desague_adicional numeric,"
            + "fecha_facturacion text,"
            + "id_corr_recfac integer,"
            + "mes_facturacion integer,"
            + "anio_facturacion integer,"
            + "id_corr_desague_industrial_inspeccion integer);";
    private final String tb_desague_industrial_facturado_indice = "CREATE INDEX desa_industrial_indice_ni on tb_desague_industrial_facturado (num_inscripcion ASC);";
    private final String tb_caritas_suministro = "CREATE TABLE tb_caritas_suministro(num_inscripcion integer,"
            + "id_periodo_anio integer,"
            + "id_periodo_mes integer,"
            + "id_carita_t text,"
            + "PRIMARY KEY(num_inscripcion,id_periodo_anio,id_periodo_mes));";
    private final String tb_caritas_suministro_indice = "CREATE INDEX in_caritas_suministro on tb_caritas_suministro(num_inscripcion);";
    private final String tb_codigo_qr_visanet = "CREATE TABLE tb_codigo_qr_visanet(num_inscripcion integer,"
            + "id_periodo_anio integer,"
            + "id_periodo_mes integer,"
            + "imagen_qr text,"
            + "PRIMARY KEY(num_inscripcion,id_periodo_anio,id_periodo_mes));";
    private final String tb_codigo_qr_visanet_indice = "CREATE INDEX in_codigo_qr_visanet_suministro on tb_codigo_qr_visanet(num_inscripcion);";
    
    public boolean preparar(String rutaArchivo) {
        new File(rutaArchivo).delete();
        try {
            Class.forName("org.sqlite.JDBC");
            conexionBD = DriverManager.getConnection("jdbc:sqlite:" + rutaArchivo);
            Statement st = conexionBD.createStatement();
            st.executeUpdate(tb_global);
            st.executeUpdate(tb_recibo_facturacion);
            st.executeUpdate(tb_recibos_facturacion_indice_ni);
            st.executeUpdate(tb_recibo_facturacion_cargos);
            st.executeUpdate(tb_recibo_facturacion_cargos_indice);
            st.executeUpdate(tb_grupo);
            st.executeUpdate(tb_ruta_reparto);
            st.executeUpdate(tb_sector_comercial);
            st.executeUpdate(tb_datos1);
            st.executeUpdate(tb_datos2);
            st.executeUpdate(tb_datos2_indice_rs);
            st.executeUpdate(tb_datos3);
            st.executeUpdate(tb_datos3_indice);
            st.executeUpdate(tb_datos4);
            st.executeUpdate(tb_datos4_indice);
            st.executeUpdate(tb_desague_industrial_facturado);
            st.executeUpdate(tb_desague_industrial_facturado_indice);
            st.executeUpdate(tb_caritas_suministro);
            st.executeUpdate(tb_caritas_suministro_indice);
            st.executeUpdate(tb_codigo_qr_visanet);
            st.executeUpdate(tb_codigo_qr_visanet_indice);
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

    public boolean guardarGlobal(Tb_Global datos_globales) throws SQLException {
        String sqltemp = "INSERT INTO tb_global values(?,?,?,?,?,?,?,?)";
        PreparedStatement pst = conexionBD.prepareStatement(sqltemp);
        pst.setObject(1, datos_globales.getAnio());
        pst.setObject(2, datos_globales.getMes());
        pst.setObject(3, datos_globales.getCiclo());
        pst.setObject(4, datos_globales.getDesc_provincia());
        pst.setObject(5, datos_globales.getDesc_distrito());
        pst.setObject(6, datos_globales.getId_provincia());
        pst.setObject(7, datos_globales.getId_distrito());
        pst.setObject(8, datos_globales.getTotal_recibos());
        pst.executeUpdate();
        //conexionBD.commit();
        verlog.debug("Tarea Bajar Recibos Global Completada");
        return true;
    }

    public boolean guardarReciboFacturacion(List<fac_TableBeanBinding_Baja_Recibo_Facturacion> listaReciboFacturacionFlag) throws SQLException, ParseException {
        String sqltemp = "INSERT INTO tb_recibo_facturacion values (?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?)";
        int control = 0;

        conexionBD.setAutoCommit(false);
        PreparedStatement pst = conexionBD.prepareStatement(sqltemp);
        int pos = 0;
        for (fac_TableBeanBinding_Baja_Recibo_Facturacion aux : listaReciboFacturacionFlag) {
            pos = 0;
            pst.setObject(++pos, aux.getIdCorrRecfac());
            pst.setObject(++pos, aux.getReccolSerie());
            pst.setObject(++pos, aux.getReccolCodigo());
            pst.setObject(++pos, aux.getReccolVerificacion());
            pst.setObject(++pos, aux.getIdEstadoReciboT());
            pst.setObject(++pos, (aux.getFechaEmision() == null ? "" : aux.getFechaEmision()));
            pst.setObject(++pos, (aux.getFechaVencimiento() == null ? "" : aux.getFechaVencimiento()));
            pst.setObject(++pos, (aux.getFechaCancelado() == null ? "" : aux.getFechaCancelado()));
            pst.setObject(++pos, aux.getMontoPendiente());
            pst.setObject(++pos, aux.getMontoPendienteNoImponible());
            pst.setObject(++pos, aux.getIgvCalculado());
            pst.setObject(++pos, aux.getIgvUtilizado());
            pst.setObject(++pos, aux.getTotalPendiente());
            pst.setObject(++pos, aux.getRedondeo());
            pst.setObject(++pos, aux.getMensajeBasico());
            pst.setObject(++pos, aux.getMensajeAviso());
            pst.setObject(++pos, aux.getMensajeEspecial());
            pst.setObject(++pos, aux.getMensajeDirigido());
            pst.setObject(++pos, aux.getIdTipoDocumentoT());
            pst.setObject(++pos, aux.getIdCliente());
            pst.setObject(++pos, aux.getNombreCompletoCliente());
            pst.setObject(++pos, aux.getNumMesesAtrasados());
            pst.setObject(++pos, aux.getIdProvinciaCancelado());
            pst.setObject(++pos, aux.getIdDistritoCancelado());
            pst.setObject(++pos, (aux.getFlagAfectadoNota() ? 1 : 0));
            pst.setObject(++pos, (aux.getFlagEnConvenio() ? 1 : 0));
            pst.setObject(++pos, aux.getIdCorrTbNota());
            pst.setObject(++pos, aux.getAnioFacturacion());
            pst.setObject(++pos, aux.getMesFacturacion());
            pst.setObject(++pos, aux.getIdUsuarioFacturacion());
            pst.setObject(++pos, aux.getIdUsuarioPago());
            pst.setObject(++pos, aux.getVolumenAgua());
            pst.setObject(++pos, aux.getVolumenDesague());
            pst.setObject(++pos, aux.getReciboAnterior());
            pst.setObject(++pos, aux.getSaldoRecibosAnteriores());
            pst.setObject(++pos, aux.getIdProvincia());
            pst.setObject(++pos, aux.getIdDistrito());
            pst.setObject(++pos, aux.getIdCorrTipoPagoRecibo());
            pst.setObject(++pos, aux.getDireccionCompleta());
            pst.setObject(++pos, (aux.getFechaRegistroPago() == null ? "" : aux.getFechaRegistroPago()));
            pst.setObject(++pos, aux.getIdCiclo());
            pst.setObject(++pos, aux.getFlagJudicial());
            pst.setObject(++pos, aux.getNumInscripcion());
            pst.setObject(++pos, (aux.getSaldoRecibosAnteriores().compareTo(BigDecimal.ZERO) <= 0) ? 1 : 0);            
            pst.setObject(++pos, aux.getMontoObservadoReclamo());
            pst.setObject(++pos, aux.getUrlEstructuraTarifaria());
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

    public boolean guardarReciboFacturacionCargos(List<fac_TableBeanBinding_Baja_Recibo_Facturacion_Cargos> listaReciboFacturacionCargos) throws SQLException {
        String sqltemp = "INSERT INTO tb_recibo_facturacion_cargos values(?,?,?,?,?,?,?,?,?)";
        int control = 0;
        conexionBD.setAutoCommit(false);
        PreparedStatement pst = conexionBD.prepareStatement(sqltemp);
        for (fac_TableBeanBinding_Baja_Recibo_Facturacion_Cargos aux : listaReciboFacturacionCargos) {
            pst.setObject(1, aux.getIdCorrReciboFacturacionCargos());
            pst.setObject(2, aux.getIdCorrRecfac());
            pst.setObject(3, aux.getConceptoCargo());
            pst.setObject(4, aux.getMontoCargado());
            pst.setObject(5, (aux.getImponible() ? 1 : 0));
            pst.setObject(6, aux.getNumCuota());
            pst.setObject(7, aux.getTotalCuotas());
            pst.setObject(8, aux.getIdConcepto());
            pst.setObject(9, aux.getIdCorrConvenios());
            try {
                pst.executeUpdate();
            } catch (Exception e) {
                System.out.println("aux.getIdCorrReciboFacturacionCargos()=" + aux.getIdCorrReciboFacturacionCargos());
            }
            if (control == COMMITON) {
                conexionBD.commit();
                control = -1;
            }
            control++;
        }
        conexionBD.commit();
        conexionBD.setAutoCommit(true);
        //verlog.debug("Tarea Bajar Recibos Cargos Completada");
        return true;
    }

    public boolean guardarReciboFacturacionDatos1(List<fac_TableBeanBinding_Baja_Recibos_Datos1> datos1) throws SQLException {
        String sqltemp = "INSERT INTO datos1 values(?,?,?,?,?,?,?,?,?,?)";
        int control = 0;
        conexionBD.setAutoCommit(false);
        PreparedStatement pst = conexionBD.prepareStatement(sqltemp);
        for (fac_TableBeanBinding_Baja_Recibos_Datos1 aux : datos1) {
            pst.setObject(1, aux.getIdCorrRecfac());
            pst.setObject(2, aux.getNumInscripcion());
            pst.setObject(3, aux.getIdOrigenConsumoT());
            pst.setObject(4, aux.getConsumoAgua());
            pst.setObject(5, aux.getConsumoDesague());
            pst.setObject(6, aux.getLecturaAnterior());
            pst.setObject(7, aux.getLecturaActual());
            pst.setObject(8, aux.getIdMedidor());
            pst.setObject(9, aux.getFechaLectura());
            pst.setObject(10, aux.getFechaLecturaAnterior());
            pst.executeUpdate();
            if (control == COMMITON) {
                conexionBD.commit();
                control = -1;
            }
            control++;
        }
        conexionBD.commit();
        conexionBD.setAutoCommit(true);
        //verlog.debug("Tarea Bajar Recibos Datos1 Completada");
        return true;
    }

    public boolean guardarReciboFacturacionDatos2(List<fac_TableBeanBinding_Baja_Recibos_Datos2> datos2) throws SQLException {
        String sqltemp = "INSERT INTO datos2 values(?,?,?,?,?,?)";
        int control = 0;
        conexionBD.setAutoCommit(false);
        PreparedStatement pst = conexionBD.prepareStatement(sqltemp);
        for (fac_TableBeanBinding_Baja_Recibos_Datos2 aux : datos2) {
            pst.setObject(1, aux.getNumInscripcion());
            pst.setObject(2, aux.getFGetcodigocatastral());
            pst.setObject(3, aux.getNumGrupo());
            pst.setObject(4, aux.getIdCorrRutaReparto());
            pst.setObject(5, aux.getNumSecuenciaReparto());
            pst.setObject(6, aux.getRutacon());
            pst.executeUpdate();
            if (control == COMMITON) {
                conexionBD.commit();
                control = -1;
            }
            control++;
        }
        conexionBD.commit();
        conexionBD.setAutoCommit(true);
        //verlog.debug("Tarea Bajar Recibos Datos2 Completada");
        return true;
    }

    public boolean guardarReciboFacturacionDatos3(List<fac_TableBeanBinding_Baja_Recibos_Datos3> datos3) throws SQLException {
        String sqltemp = "INSERT INTO datos3 values(?,?,?,?)";
        int control = 0;
        conexionBD.setAutoCommit(false);
        PreparedStatement pst = conexionBD.prepareStatement(sqltemp);
        for (fac_TableBeanBinding_Baja_Recibos_Datos3 aux : datos3) {
            pst.setObject(1, aux.getId().getIdPeriodoAnio());
            pst.setObject(2, aux.getId().getIdPeriodoMes());
            pst.setObject(3, aux.getId().getNumInscripcion());
            pst.setObject(4, aux.getTotal());
            pst.executeUpdate();
            if (control == COMMITON) {
                conexionBD.commit();
                control = -1;
            }
            control++;
        }
        conexionBD.commit();
        conexionBD.setAutoCommit(true);
        //verlog.debug("Tarea Bajar Recibos Datos3 Completada");
        return true;
    }

    public boolean guardarReciboFacturacionDatos4(List<fac_TableBeanBinding_Baja_Recibos_Datos4> datos4) throws SQLException {
        String sqltemp = "INSERT INTO datos4 values(?,?,?,?,?)";
        int control = 0;
        conexionBD.setAutoCommit(false);
        PreparedStatement pst = conexionBD.prepareStatement(sqltemp);
        for (fac_TableBeanBinding_Baja_Recibos_Datos4 aux : datos4) {
            pst.setObject(1, aux.getNumInscripcion());
            pst.setObject(2, aux.getNuu());
            pst.setObject(3, aux.getHorario());
            pst.setObject(4, aux.getCuu());
            pst.setObject(5, aux.getTarifa());
            pst.executeUpdate();
            if (control == COMMITON) {
                conexionBD.commit();
                control = -1;
            }
            control++;
        }
        conexionBD.commit();
        conexionBD.setAutoCommit(true);
        //verlog.debug("Tarea Bajar Recibos Datos2 Completada");
        return true;
    }

    public boolean guardarReciboFacturacionSectoresComerciales(List<fac_TableBeanBinding_Baja_Recibos_SectoresComerciales> sc) throws SQLException {
        String sqltemp = "INSERT INTO tb_sector_comercial values(?,?,?,?)";
        int control = 0;
        conexionBD.setAutoCommit(false);
        PreparedStatement pst = conexionBD.prepareStatement(sqltemp);
        for (fac_TableBeanBinding_Baja_Recibos_SectoresComerciales aux : sc) {
            pst.setObject(1, aux.getId().getIdProvincia());
            pst.setObject(2, aux.getId().getIdDistrito());
            pst.setObject(3, aux.getId().getIdSectorComercial());
            pst.setObject(4, aux.getDescripcionSector());
            pst.executeUpdate();
            if (control == COMMITON) {
                conexionBD.commit();
                control = -1;
            }
            control++;
        }
        conexionBD.commit();
        conexionBD.setAutoCommit(true);
        //verlog.debug("Tarea Bajar Recibos Sectores Comerciales Completada");
        return true;
    }

    public boolean guardarReciboFacturacionRutasReparto(List<fac_TableBeanBinding_Baja_Recibos_RutasReparto> rr) throws SQLException {
        String sqltemp = "INSERT INTO tb_ruta_reparto values(?,?,?)";
        int control = 0;
        conexionBD.setAutoCommit(false);
        PreparedStatement pst = conexionBD.prepareStatement(sqltemp);
        for (fac_TableBeanBinding_Baja_Recibos_RutasReparto aux : rr) {
            pst.setObject(1, aux.getId().getIdSectorComercial());
            pst.setObject(2, aux.getId().getNumRutaReparto());
            pst.setObject(3, aux.getDescripcionRuta());
            pst.executeUpdate();
            if (control == COMMITON) {
                conexionBD.commit();
                control = -1;
            }
            control++;
        }
        conexionBD.commit();
        conexionBD.setAutoCommit(true);
        //verlog.debug("Tarea Bajar Recibos Rutas Reparto Completada");
        return true;
    }

    public boolean guardarReciboFacturacionGrupos(List<fac_TableBeanBinding_Baja_Recibos_Grupos> g) throws SQLException {
        String sqltemp = "INSERT INTO tb_grupo values(?,?)";
        int control = 0;
        conexionBD.setAutoCommit(false);
        PreparedStatement pst = conexionBD.prepareStatement(sqltemp);
        for (fac_TableBeanBinding_Baja_Recibos_Grupos aux : g) {
            pst.setObject(1, aux.getNumGrupo());
            pst.setObject(2, aux.getDescripcionGrupo());
            pst.executeUpdate();
            if (control == COMMITON) {
                conexionBD.commit();
                control = -1;
            }
            control++;
        }
        conexionBD.commit();
        conexionBD.setAutoCommit(true);
        //verlog.debug("Tarea Bajar Recibos Grupos Completada");
        return true;
    }

    public boolean guardarDesagueIndustrialFacturado(List<fac_TableBeanBinding_Baja_Desague_Industrial_Facturado> listaDesagueIndustrialFacturadoFlag) throws SQLException, ParseException {
        String sqltemp = "INSERT INTO tb_desague_industrial_facturado values (?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?)";
        int control = 0;

        conexionBD.setAutoCommit(false);
        PreparedStatement pst = conexionBD.prepareStatement(sqltemp);
        int pos = 0;
        for (fac_TableBeanBinding_Baja_Desague_Industrial_Facturado aux : listaDesagueIndustrialFacturadoFlag) {
            pos = 0;
            pst.setObject(++pos, aux.getIdCorrDesagueIndustrialFacturado());
            pst.setObject(++pos, aux.getNumInscripcion());
            pst.setObject(++pos, aux.getVmaDqo());
            pst.setObject(++pos, aux.getInspeccionDqo());
            pst.setObject(++pos, aux.getVmaDbo());
            pst.setObject(++pos, aux.getInspeccionDbo());
            pst.setObject(++pos, aux.getVmaSst());
            pst.setObject(++pos, aux.getInspeccionSst());
            pst.setObject(++pos, aux.getVmaAyg());
            pst.setObject(++pos, aux.getInspeccionAyg());
            pst.setObject(++pos, aux.getFactorAjusteDqo());
            pst.setObject(++pos, aux.getFactorAjusteDbo());
            pst.setObject(++pos, aux.getFactorAjusteSst());
            pst.setObject(++pos, aux.getFactorAjusteAyg());
            pst.setObject(++pos, aux.getFactorAjusteCalculadoResultante());
            pst.setObject(++pos, aux.getImporteDesagueFacturado());
            pst.setObject(++pos, aux.getImporteDesagueAdicional());
            pst.setObject(++pos, (aux.getFechaFacturacion() == null ? "" : aux.getFechaFacturacion()));
            pst.setObject(++pos, aux.getIdCorrRecfac());
            pst.setObject(++pos, aux.getMesFacturacion());
            pst.setObject(++pos, aux.getAnioFacturacion());
            pst.setObject(++pos, aux.getIdCorrDesagueIndustrialInspeccion());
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
    public boolean generarRuteador() throws Exception {
        String cadena01 = "DROP TABLE IF EXISTS tb_ruteador;";
        String cadena01a = "CREATE TABLE tb_ruteador(sector int,sectord text,ruta int,rutad text,secuencia int,num_inscripcion int,flag int);";
        String cadena02 = "select trf.num_inscripcion,d2.rutacon,trf.flag from tb_recibo_facturacion trf inner join datos2 d2 ON trf.num_inscripcion = d2.num_inscripcion;";
        String cadena03 = "select id_sector_comercial,descripcion_sector from tb_sector_comercial";
        //String cadena04 = "vacuum;";
        conexionBD.setAutoCommit(false);
        PreparedStatement ps1 = conexionBD.prepareStatement(cadena01);
        ps1.execute();
        ps1.close();
        ps1 = conexionBD.prepareStatement(cadena01a);
        ps1.execute();
        ps1.close();
//        ps1 = conexionBD.prepareStatement(cadena04);
//        ps1.execute();
//        ps1.close();
        /*Colocar sectores comerciales en memoria*/
        Map<Integer, String> sectores = new HashMap<Integer, String>();
        PreparedStatement ps3 = conexionBD.prepareStatement(cadena03);
        ResultSet rs = ps3.executeQuery();
        while (rs.next()) {
            sectores.put(rs.getInt("id_sector_comercial"), rs.getString("descripcion_sector"));
        }
        rs.close();
        ps3.close();
        /*Fin colocar sectores comerciales en memoria*/
        PreparedStatement ps2 = conexionBD.prepareStatement(cadena02);
        ResultSet rs2 = ps2.executeQuery();
        String insertar = "insert into tb_ruteador values(?,?,?,?,?,?,?)";
        ps1 = conexionBD.prepareStatement(insertar);
        String rutaCompleta[];
        while (rs2.next()) {
            rutaCompleta = rs2.getString("rutacon").split("-");
            ps1.setInt(1, Integer.parseInt(rutaCompleta[2]));
            ps1.setString(2, sectores.get(Integer.parseInt(rutaCompleta[2])));
            ps1.setInt(3, Integer.parseInt(rutaCompleta[3]));
            ps1.setString(4, "RUTA " + rutaCompleta[3]);
            ps1.setInt(5, Integer.parseInt(rutaCompleta[4]));
            ps1.setInt(6, rs2.getInt("num_inscripcion"));
            ps1.setInt(7, rs2.getInt("flag"));
            ps1.executeUpdate();
        }
        conexionBD.commit();
        conexionBD.setAutoCommit(true);
        rs2.close();
        ps1.close();
        return true;
    }
    
    public boolean guardarCaritasSuministro(List<fac_TableBeanBinding_Baja_Caritas_Suministro> listaCaritasSuministro) throws SQLException, ParseException {
        String sqltemp = "INSERT INTO tb_caritas_suministro values (?,?,?,?)";
        int control = 0;

        conexionBD.setAutoCommit(false);
        PreparedStatement pst = conexionBD.prepareStatement(sqltemp);
        int pos = 0;
        for (fac_TableBeanBinding_Baja_Caritas_Suministro aux : listaCaritasSuministro) {
            pos = 0;
            fac_TableBeanBinding_Baja_Caritas_SuministroPK caritasSuministroPK = aux.getCaritasSuministroPK();
            pst.setObject(++pos, caritasSuministroPK.getNumInscripcion());
            pst.setObject(++pos, caritasSuministroPK.getIdPeriodoAnio());
            pst.setObject(++pos, caritasSuministroPK.getIdPeriodoMes());
            pst.setObject(++pos, aux.getIdCarita());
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
        verlog.debug("Tarea guardarCaritasSuministro Completada");
        return true;
    }
    
    public boolean guardarCodigoQRVisauministro(List<fac_TableBeanBinding_Baja_QR_Visa_Suministro> listaQRVisaSuministro) throws SQLException, ParseException {
        String sqltemp = "INSERT INTO tb_codigo_qr_visanet values (?,?,?,?)";
        int control = 0;

        conexionBD.setAutoCommit(false);
        PreparedStatement pst = conexionBD.prepareStatement(sqltemp);
        int pos = 0;
        for (fac_TableBeanBinding_Baja_QR_Visa_Suministro aux : listaQRVisaSuministro) {
            pos = 0;
            fac_TableBeanBinding_Baja_QR_Visa_SuministroPK qrVisaSuministroPK = aux.getQrVisaSuministroPK();
            pst.setObject(++pos, qrVisaSuministroPK.getNumInscripcion());
            pst.setObject(++pos, qrVisaSuministroPK.getIdPeriodoAnio());
            pst.setObject(++pos, qrVisaSuministroPK.getIdPeriodoMes());
            pst.setObject(++pos, aux.getImagenQRVIsa());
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
        verlog.debug("Tarea guardarCodigoQRVisauministro Completada");
        return true;
    }
    
    private static Logger verlog = LoggerFactory.getLogger(SQLiteRecibos.class);
}
