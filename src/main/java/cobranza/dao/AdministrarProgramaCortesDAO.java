/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package cobranza.dao;

import comercial.dao.entity.TbProgramaCortesFacadeLocal;
import comercial.dao.entity.TbProgramaLevantamientoFacadeLocal;
import comercial.entity.TbProgramaCorte;
import comercial.entity.TbProgramaLevantamiento;
import comercial.helper.Sesion;
import helper.Fecha;
import java.math.BigDecimal;
import java.sql.CallableStatement;
import java.sql.Connection;
import java.util.List;
import javax.sql.DataSource;
import org.hibernate.Query;
import org.hibernate.Session;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.jdbc.datasource.DataSourceTransactionManager;
import pojo.ProgramaCorteDetalle;
import pojo.TableBeanBinding_PrevioProgramaCortes;
/**
 *
 * @author jacosta
 */
public class AdministrarProgramaCortesDAO implements AdministrarProgramaCortesDAOLocal{
    
    @Override
    public String generarProgramaCortesByStoredProcedure(Session s, int anio, int mes, int id_provincia, int id_distrito, int id_ciclo,int id_sector,int num_zona,String dniUsuario, String cadenaIdZonas, String cadenaIdCategorias, Long canCortes, Boolean flagPorRangoDeuda, Double rangoInferior, Double rangoSuperior, Integer opcionNumMeses, Integer numMeses) throws Exception {
        String msg = "";
        Connection cn = null;
        CallableStatement cs = null;
//        Calendar fechaLimite = Calendar.getInstance();
    
        try {
            BigDecimal rgInferior = (rangoInferior==null)?BigDecimal.ZERO:new BigDecimal(rangoInferior.toString());
            BigDecimal rgSuperior = (rangoSuperior==null)?BigDecimal.ZERO:new BigDecimal(rangoSuperior.toString());
            cn = this.dsComercial.getConnection();
            cs = cn.prepareCall("{ call sp_cob_generar_programa_cortes_prioridad_fix(?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?) }");
            cs.setInt(1, anio);
            cs.setInt(2, mes);
            cs.setInt(3, id_provincia);
            cs.setInt(4, id_distrito);
            cs.setInt(5, id_ciclo);
            cs.setInt(6, id_sector); 
//            cs.setInt(7, num_zona);
            cs.setString(7, dniUsuario);
            cs.setTimestamp(8, new  java.sql.Timestamp(new Fecha().getTime()));
            cs.setString(9,cadenaIdZonas);
            cs.setString(10,cadenaIdCategorias);
            cs.setLong(11,canCortes);
            cs.setBoolean(12, flagPorRangoDeuda);
            cs.setBigDecimal(13, rgInferior);
            cs.setBigDecimal(14, rgSuperior);
            cs.setInt(15, opcionNumMeses);
            cs.setInt(16, numMeses);
            cs.registerOutParameter(17, java.sql.Types.VARCHAR);
            cs.execute();
            msg = cs.getString(17);
            cs.close();
        } catch (Exception ex) {
            verlog.warn("generarProgramaCortesByStoredProcedure ---", ex);
            
            throw ex;
        } finally {
            if(cn!=null && !cn.isClosed()){
                cn.close();
            }
        }
        return msg;
    }
    @Override
    public String generarProgramaCortesSimpleByStoredProcedureNeo(Session s, int anio, int mes, int id_provincia, int id_distrito, int id_ciclo,String dniUsuario, String cadenaSuministros, String idTipoServiceT) throws Exception {
        String msg = "";
        Connection cn = null;
        CallableStatement cs;
//        Calendar fechaLimite = Calendar.getInstance();
    
        try {
            cn = this.dsComercial.getConnection();
            cs = cn.prepareCall("{ call sp_cob_generar_programa_cortes_prioridad_fix(?,?,?,?,?,?,?,?,?,?) }");
            cs.setInt(1, anio);
            cs.setInt(2, mes);
            cs.setInt(3, id_provincia);
            cs.setInt(4, id_distrito);
            cs.setInt(5, id_ciclo);
            cs.setString(6, dniUsuario);
            cs.setTimestamp(7, new  java.sql.Timestamp(new Fecha().getTime()));
            cs.setString(8,cadenaSuministros);
            cs.setString(9,idTipoServiceT);
            cs.registerOutParameter(10, java.sql.Types.VARCHAR);
            cs.execute();
            msg = cs.getString(10);
            cs.close();
        } catch (Exception ex) {
            verlog.warn("generarProgramaCortesByStoredProcedure ---", ex);
            
            throw ex;
        } finally {
            if(cn!=null && !cn.isClosed()){
                cn.close();
            }
        }
        return msg;
    }
    
    @Override
    public List<TableBeanBinding_PrevioProgramaCortes> obtenerPrevioProgramaCortesSimple(Session s, int anio, int mes, int id_provincia, int id_distrito, int id_ciclo,int id_sector, String cadenaIdZonas, String cadenaIdCategorias, Boolean flagPorRangoDeuda, Double rangoInferior, Double rangoSuperior, Integer opcionNumMeses, Integer numMeses, int cantidadCortes, boolean soloSuministrosConConvenio) throws Exception{
        List<TableBeanBinding_PrevioProgramaCortes> lista = null;
        try {
            BigDecimal rgInferior = (rangoInferior==null)?BigDecimal.ZERO:new BigDecimal(rangoInferior.toString());
            BigDecimal rgSuperior = (rangoSuperior==null)?BigDecimal.ZERO:new BigDecimal(rangoSuperior.toString());
            lista = s.getNamedQuery("TableBeanBinding_PrevioProgramaCortes.consultarPrevioProgramaCortesSimple")
                    .setInteger(0, anio)
                    .setInteger(1, mes)
                    .setInteger(2, id_provincia)
                    .setInteger(3, id_distrito)
                    .setInteger(4, id_ciclo)
                    .setInteger(5, id_sector)
                    .setString(6,cadenaIdZonas)
                    .setString(7,cadenaIdCategorias)
                    .setDate(8, new Fecha().getDate())
                    .setBoolean(9, flagPorRangoDeuda)
                    .setBigDecimal(10, rgInferior)
                    .setBigDecimal(11, rgSuperior)
                    .setInteger(12, opcionNumMeses)
                    .setInteger(13, numMeses)
                    .setInteger(14, cantidadCortes)
                    .setBoolean(15, soloSuministrosConConvenio)
                    .list();
        } finally {
            Sesion.cerrarSession(s);
        }
        return lista;
    }
    
    @Override
    public TbProgramaCorte buscarProgramaCortes(Session s,long numPrograma) throws Exception{
        TbProgramaCorte tbProgramaCorte= null;
        tbProgramaCorte = tbProgramaCortesFacadeLocal.find(s, numPrograma);
        return tbProgramaCorte;
    }
    
    @Override
    public TbProgramaLevantamiento buscarProgramaLevantamientos(Session s, long numPrograma) throws Exception {
        TbProgramaLevantamiento tbProgramaLevantamientos = null;
        tbProgramaLevantamientos = tbProgramaLevantamientoFacadeLocal.find(s, numPrograma);
        return tbProgramaLevantamientos;
    }
    
    @Override
    public List<ProgramaCorteDetalle> buscarProgramaCorteDetalleVigenteXSuministro(Session s,long numSuministro) throws Exception{
        List<ProgramaCorteDetalle> lista= null;
        Query query = s.getNamedQuery("ProgramaCorteDetalle.spBuscarDetalleProgramaCorte")
                .setLong(0, numSuministro);
        lista = query.list();
        return lista;
    }
    
    @Override
    public List<TableBeanBinding_PrevioProgramaCortes> obtenerPrevioProgramaCortesDrastico(Session s, int anio, int mes, int id_provincia, int id_distrito, int id_ciclo,int id_sector, String cadenaIdZonas, String cadenaIdCategorias, Boolean flagPorRangoDeuda, Double rangoInferior, Double rangoSuperior, Integer opcionNumMeses, Integer numMeses, int cantidadCortes) throws Exception{
        List<TableBeanBinding_PrevioProgramaCortes> lista = null;
        try {
            BigDecimal rgInferior = (rangoInferior==null)?BigDecimal.ZERO:new BigDecimal(rangoInferior.toString());
            BigDecimal rgSuperior = (rangoSuperior==null)?BigDecimal.ZERO:new BigDecimal(rangoSuperior.toString());
            lista = s.getNamedQuery("TableBeanBinding_PrevioProgramaCortes.consultarPrevioProgramaCortesDrastico")
                    .setInteger(0, anio)
                    .setInteger(1, mes)
                    .setInteger(2, id_provincia)
                    .setInteger(3, id_distrito)
                    .setInteger(4, id_ciclo)
                    .setInteger(5, id_sector)
                    .setString(6,cadenaIdZonas)
                    .setString(7,cadenaIdCategorias)
                    .setDate(8, new Fecha().getDate())
                    .setBoolean(9, flagPorRangoDeuda)
                    .setBigDecimal(10, rgInferior)
                    .setBigDecimal(11, rgSuperior)
                    .setInteger(12, opcionNumMeses)
                    .setInteger(13, numMeses)
                    .setInteger(14, cantidadCortes).list();
        } finally {
            Sesion.cerrarSession(s);
        }
        return lista;
    }
    
    @Override
    public String generarProgramaCortesDrasticoByStoredProcedureNeo(Session s, int anio, int mes, int id_provincia, int id_distrito, int id_ciclo,String dniUsuario, String cadenaSuministros, String idTipoServiceT) throws Exception {
        String msg = "";
        Connection cn = null;
        CallableStatement cs = null;
//        Calendar fechaLimite = Calendar.getInstance();
    
        try {
            cn = this.dsComercial.getConnection();
            cs = cn.prepareCall("{ call sp_cob_generar_programa_cortes_drastico_prioridad(?,?,?,?,?,?,?,?,?,?) }");
            cs.setInt(1, anio);
            cs.setInt(2, mes);
            cs.setInt(3, id_provincia);
            cs.setInt(4, id_distrito);
            cs.setInt(5, id_ciclo);
            cs.setString(6, dniUsuario);
            cs.setTimestamp(7, new  java.sql.Timestamp(new Fecha().getTime()));
            cs.setString(8,cadenaSuministros);
            cs.setString(9,idTipoServiceT);
            cs.registerOutParameter(10, java.sql.Types.VARCHAR);
            cs.execute();
            msg = cs.getString(10);
            cs.close();
        } catch (Exception ex) {
            verlog.warn("generarProgramaCortesDrasticoByStoredProcedureNeo ---", ex);
            
            throw ex;
        } finally {
            if(cn!=null && !cn.isClosed()){
                cn.close();
            }
        }
        return msg;
    }
    
    @Override
    public List<TableBeanBinding_PrevioProgramaCortes> obtenerPrevioProgramaCortesDesague(Session s, int anio, int mes, int id_provincia, int id_distrito, int id_ciclo,int id_sector, String cadenaIdZonas, String cadenaIdCategorias, Boolean flagPorRangoDeuda, Double rangoInferior, Double rangoSuperior, Integer opcionNumMeses, Integer numMeses, int cantidadCortes) throws Exception{
        List<TableBeanBinding_PrevioProgramaCortes> lista = null;
        try {
            BigDecimal rgInferior = (rangoInferior==null)?BigDecimal.ZERO:new BigDecimal(rangoInferior.toString());
            BigDecimal rgSuperior = (rangoSuperior==null)?BigDecimal.ZERO:new BigDecimal(rangoSuperior.toString());
            lista = s.getNamedQuery("TableBeanBinding_PrevioProgramaCortes.consultarPrevioProgramaCortesDesague")
                    .setInteger(0, anio)
                    .setInteger(1, mes)
                    .setInteger(2, id_provincia)
                    .setInteger(3, id_distrito)
                    .setInteger(4, id_ciclo)
                    .setInteger(5, id_sector)
                    .setString(6,cadenaIdZonas)
                    .setString(7,cadenaIdCategorias)
                    .setDate(8, new Fecha().getDate())
                    .setBoolean(9, flagPorRangoDeuda)
                    .setBigDecimal(10, rgInferior)
                    .setBigDecimal(11, rgSuperior)
                    .setInteger(12, opcionNumMeses)
                    .setInteger(13, numMeses)
                    .setInteger(14, cantidadCortes).list();
        } finally {
            Sesion.cerrarSession(s);
        }
        return lista;
    }
    
    @Override
    public String generarProgramaCortesDesagueByStoredProcedureNeo(Session s, int anio, int mes, int id_provincia, int id_distrito, int id_ciclo,String dniUsuario, String cadenaSuministros, String idTipoServiceT) throws Exception {
        String msg = "";
        Connection cn = null;
        CallableStatement cs = null;
//        Calendar fechaLimite = Calendar.getInstance();
    
        try {
            cn = this.dsComercial.getConnection();
            cs = cn.prepareCall("{ call sp_cob_generar_programa_cortes_desague_prioridad(?,?,?,?,?,?,?,?,?,?) }");
            cs.setInt(1, anio);
            cs.setInt(2, mes);
            cs.setInt(3, id_provincia);
            cs.setInt(4, id_distrito);
            cs.setInt(5, id_ciclo);
            cs.setString(6, dniUsuario);
            cs.setTimestamp(7, new  java.sql.Timestamp(new Fecha().getTime()));
            cs.setString(8,cadenaSuministros);
            cs.setString(9,idTipoServiceT);
            cs.registerOutParameter(10, java.sql.Types.VARCHAR);
            cs.execute();
            msg = cs.getString(10);
            cs.close();
        } catch (Exception ex) {
            verlog.warn("generarProgramaCortesDesagueByStoredProcedureNeo ---", ex);
            
            throw ex;
        } finally {
            if(cn!=null && !cn.isClosed()){
                cn.close();
            }
        }
        return msg;
    }
    
    @Override
    public List<TableBeanBinding_PrevioProgramaCortes> obtenerPrevioProgramaLevantamientoAgua(Session s, int anio, int mes, int id_provincia, int id_distrito, int id_ciclo,int id_sector, String cadenaIdZonas, String cadenaIdCategorias, Integer opcionCasoLevantamiento, int cantidadLevantamientos) throws Exception{
        List<TableBeanBinding_PrevioProgramaCortes> lista = null;
        try {
            
            lista = s.getNamedQuery("TableBeanBinding_PrevioProgramaCortes.consultarPrevioProgramaLevantamientoAgua")
                    .setInteger(0, anio)
                    .setInteger(1, mes)
                    .setInteger(2, id_provincia)
                    .setInteger(3, id_distrito)
                    .setInteger(4, id_ciclo)
                    .setInteger(5, id_sector)
                    .setString(6,cadenaIdZonas)
                    .setString(7,cadenaIdCategorias)
                    .setDate(8, new Fecha().getDate())
//                    .setBoolean(9, flagPorRangoDeuda)
//                    .setBigDecimal(10, rgInferior)
//                    .setBigDecimal(11, rgSuperior)
                    .setInteger(9, opcionCasoLevantamiento)
//                    .setInteger(13, numMeses)
                    .setInteger(10, cantidadLevantamientos).list();
        } finally {
            Sesion.cerrarSession(s);
        }
        return lista;
    }
    
    @Override
    public String generarProgramaLevantamientoAguaByStoredProcedureNeo(Session s, int anio, int mes, int id_provincia, int id_distrito, int id_ciclo,String dniUsuario, String cadenaSuministros, String idTipoServiceT, String idCasoAplicacionLevantamientoT) throws Exception {
        String msg = "";
        Connection cn = null;
        CallableStatement cs = null;
//        Calendar fechaLimite = Calendar.getInstance();
    
        try {
            cn = this.dsComercial.getConnection();
            cs = cn.prepareCall("{ call sp_cob_generar_programa_levantamientos_agua_prioridad(?,?,?,?,?,?,?,?,?,?,?) }");
            cs.setInt(1, anio);
            cs.setInt(2, mes);
            cs.setInt(3, id_provincia);
            cs.setInt(4, id_distrito);
            cs.setInt(5, id_ciclo);
            cs.setString(6, dniUsuario);
            cs.setTimestamp(7, new  java.sql.Timestamp(new Fecha().getTime()));
            cs.setString(8,cadenaSuministros);
            cs.setString(9,idTipoServiceT);
            cs.setString(10,idCasoAplicacionLevantamientoT);
            cs.registerOutParameter(11, java.sql.Types.VARCHAR);
            cs.execute();
            msg = cs.getString(11);
            cs.close();
        } catch (Exception ex) {
            verlog.warn("generarProgramaLevantamientoAguaByStoredProcedureNeo ---", ex);
            
            throw ex;
        } finally {
            if(cn!=null && !cn.isClosed()){
                cn.close();
            }
        }
        return msg;
    }
    //Programa cortes manual actualizado
    @Override
    public String generarProgramaCortesAguaManualByStoredProcedureNeo(Session s, int anio, int mes, int id_provincia, int id_distrito, int id_ciclo,String dniUsuario, String cadenaSuministros, String idTipoServiceT, int codTipoAccion, String idTipoServicioCortar, String idCasoAplicacionCorteT, String otroCasoCierreSimple) throws Exception {
        String msg = "";
        Connection cn = null;
        CallableStatement cs = null;
//        Calendar fechaLimite = Calendar.getInstance();
    
        try {
            cn = this.dsComercial.getConnection();
            cs = cn.prepareCall("{ call sp_cob_generar_programa_cortes_manual_prioridad(?,?,?,?,?,?,?,?,?,?,?,?,?,?) }");
            cs.setInt(1, anio);
            cs.setInt(2, mes);
            cs.setInt(3, id_provincia);
            cs.setInt(4, id_distrito);
            cs.setInt(5, id_ciclo);
            cs.setString(6, dniUsuario);
            cs.setTimestamp(7, new  java.sql.Timestamp(new Fecha().getTime()));
            cs.setString(8,cadenaSuministros);
            cs.setString(9,idTipoServiceT);
            cs.setInt(10, codTipoAccion);
            cs.setString(11, idTipoServicioCortar);
            cs.setString(12, idCasoAplicacionCorteT);
            cs.setString(13, otroCasoCierreSimple);
            cs.registerOutParameter(14, java.sql.Types.VARCHAR);
            cs.execute();
            msg = cs.getString(14);
            cs.close();
        } catch (Exception ex) {
            verlog.warn("generarProgramaCortesAguaManualByStoredProcedureNeo ---", ex);
            
            throw ex;
        } finally {
            if(cn!=null && !cn.isClosed()){
                cn.close();
            }
        }
        return msg;
    }
    //Programa de Levantamiento
    @Override
    public String generarProgramaLevantamientoManualByStoredProcedureNeo(Session s, int anio, int mes, int id_provincia, int id_distrito, int id_ciclo,String dniUsuario, String cadenaSuministros, String idTipoServiceT, int codTipoAccion, String idTipoServicioLevantar) throws Exception {
        String msg = "";
        Connection cn = null;
        CallableStatement cs = null;
    
        try {
            cn = this.dsComercial.getConnection();
            cs = cn.prepareCall("{ call sp_cob_generar_programa_levantamiento_manual_prioridad(?,?,?,?,?,?,?,?,?,?,?,?) }");
            cs.setInt(1, anio);
            cs.setInt(2, mes);
            cs.setInt(3, id_provincia);
            cs.setInt(4, id_distrito);
            cs.setInt(5, id_ciclo);
            cs.setString(6, dniUsuario);
            cs.setTimestamp(7, new  java.sql.Timestamp(new Fecha().getTime()));
            cs.setString(8,cadenaSuministros);
            cs.setString(9,idTipoServiceT);
            cs.setInt(10, codTipoAccion);
            cs.setString(11, idTipoServicioLevantar);
            cs.registerOutParameter(12, java.sql.Types.VARCHAR);
            cs.execute();
            msg = cs.getString(12);
            cs.close();
        } catch (Exception ex) {
            verlog.warn("generarProgramaLevantamientoManualByStoredProcedureNeo ---", ex);
            
            throw ex;
        } finally {
            if(cn!=null && !cn.isClosed()){
                cn.close();
            }
        }
        return msg;
    }
    
    @Override
    public String generarCargaTrabajoOperadorManual(Session s, int anio, int mes, String idTipoMotivoCargaTrabajo, String dniTrabajador, String nombreTrabajador, String idUsuarioGeneracion, String cadenaSuministros) throws Exception {
        String msg = "";
        Connection cn = null;
        CallableStatement cs = null;
    
        try {
            cn = this.dsComercial.getConnection();
            cs = cn.prepareCall("{ call sp_cob_generar_carga_trabajo_operador_manual(?,?,?,?,?,?,?,?) }");
            cs.setInt(1, anio);
            cs.setInt(2, mes);
            cs.setString(3, idTipoMotivoCargaTrabajo);
            cs.setString(4, dniTrabajador);
            cs.setString(5, nombreTrabajador);
            cs.setString(6, idUsuarioGeneracion);
            cs.setString(7,cadenaSuministros);
            cs.registerOutParameter(8, java.sql.Types.VARCHAR);
            cs.execute();
            msg = cs.getString(8);
            cs.close();
        } catch (Exception ex) {
            verlog.warn("generarCargaTrabajoOperadorManual ---", ex);
            
            throw ex;
        } finally {
            if(cn!=null && !cn.isClosed()){
                cn.close();
            }
        }
        return msg;
    }
    //*****************************************************************************************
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

    public TbProgramaCortesFacadeLocal getTbProgramaCortesFacadeLocal() {
        return tbProgramaCortesFacadeLocal;
    }

    public void setTbProgramaCortesFacadeLocal(TbProgramaCortesFacadeLocal tbProgramaCortesFacadeLocal) {
        this.tbProgramaCortesFacadeLocal = tbProgramaCortesFacadeLocal;
    }
    
    public TbProgramaLevantamientoFacadeLocal getTbProgramaLevantamientoFacadeLocal() {
        return tbProgramaLevantamientoFacadeLocal;
    }

    public void setTbProgramaLevantamientoFacadeLocal(TbProgramaLevantamientoFacadeLocal tbProgramaLevantamientoFacadeLocal) {
        this.tbProgramaLevantamientoFacadeLocal = tbProgramaLevantamientoFacadeLocal;
    }
    
    
    private DataSource dsComercial;
    private DataSourceTransactionManager traComercial;
    private static Logger verlog = LoggerFactory.getLogger(AdministrarProgramaCortesDAO.class);
    private TbProgramaCortesFacadeLocal tbProgramaCortesFacadeLocal;
    private TbProgramaLevantamientoFacadeLocal tbProgramaLevantamientoFacadeLocal;
}
