/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package recaudacion.dao;

import comercial.entity.TbComprobantePago;
import comercial.entity.TbControlCalidadPuntos;
import comercial.entity.TbNota;
import comercial.entity.TbNotaCobranza;
import comercial.entity.TbReciboColateral;
import comercial.entity.TbReciboFacturacion;
import comercial.entity.TbSuministroAutorizacionPagoEspecial;
import comercial.helper.Parametro;
import java.util.Calendar;
import java.util.Date;
import java.util.List;
import javax.sql.DataSource;
import org.hibernate.Query;
import org.hibernate.Session;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.datasource.DataSourceTransactionManager;
import pojo.RecaudacionDeposito;
import pojo.TableBeanBinding_Cobranza_Actual;
import pojo.TableBeanBinding_SuministroMensajesReciboFacturacion;
import comercial.entity.TbParametros;
import facturacion.dao.AdministrarTablasDAOLocal;
import helpers.Fecha;
import java.text.ParseException;
import org.hibernate.SQLQuery;
import org.hibernate.transform.Transformers;
import pojo.RegistroConsumoBean;
/**
 *
 * @author jacosta
 */
public class BeanBindingRecaudacionDAO implements BeanBindingRecaudacionDAOLocal {
    
    private DataSource dsComercial;
    private DataSourceTransactionManager traComercial;
    private static Logger verlog = LoggerFactory.getLogger(BeanBindingRecaudacionDAO.class);
    @Autowired
    private AdministrarTablasDAOLocal administrarTablasDAOLocal;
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
    //*****************************************************************************************    
    @Override
    public List<TableBeanBinding_SuministroMensajesReciboFacturacion> buscarMensajesReciboFacturacionByCodCatasral(Session sesion, int id_provincia, int id_distrito, int id_sector, int id_manzana, int lote, int sublote, boolean islimitado, int idPeriodoAnio, int idPeriodMes, int idCiclo) throws Exception {
        List<TableBeanBinding_SuministroMensajesReciboFacturacion> lista = null;
        try {
            Query query = sesion.getNamedQuery("TableBeanBinding_SuministroMensajesReciboFacturacion.getReciboCodCatastral").setInteger(0, id_provincia).setInteger(1, id_distrito).setInteger(2, id_sector).setInteger(3, id_manzana).setInteger(4, lote).setInteger(5, sublote).setBoolean(6, islimitado).setInteger(7, idPeriodoAnio).setInteger(8, idPeriodMes).setInteger(9, idCiclo);
            lista = query.list();
        } catch (Exception e) {
            throw e;
        }
        return lista;
    }

    @Override
    public TableBeanBinding_SuministroMensajesReciboFacturacion buscarMensajesReciboFacturacionByNumInscripcion(Session sesion, Long numInscripcion, int idPeriodoAnio, int idPeriodMes) throws Exception {
        TableBeanBinding_SuministroMensajesReciboFacturacion tbbsmrf = null;
        try {
            Query query = sesion.getNamedQuery("TableBeanBinding_SuministroMensajesReciboFacturacion.getReciboNumInscripcion").setLong(0, numInscripcion).setInteger(1, idPeriodoAnio).setInteger(2, idPeriodMes);
            tbbsmrf = (TableBeanBinding_SuministroMensajesReciboFacturacion) query.uniqueResult();
        } catch (Exception e) {
            throw e;
        }
        return tbbsmrf;
    }

    @Override
    public List<TableBeanBinding_SuministroMensajesReciboFacturacion> buscarMensajesReciboFacturacionByRangoCodCatasral(Session sesion, int id_provincia_o, int id_distrito_o, int id_sector_o, int id_manzana_o, int lote_o, int sublote_o, int lote_f, int sublote_f, boolean islimitado, int idPeriodoAnio, int idPeriodMes, int idCiclo) throws Exception {
        List<TableBeanBinding_SuministroMensajesReciboFacturacion> lista = null;
        try {
            Query query = sesion.getNamedQuery("TableBeanBinding_SuministroMensajesReciboFacturacion.getReciboRangoCodCatastral").setInteger(0, id_provincia_o).setInteger(1, id_distrito_o).setInteger(2, id_sector_o).setInteger(3, id_manzana_o).setInteger(4, lote_o).setInteger(5, sublote_o).setInteger(6, lote_f).setInteger(7, sublote_f).setBoolean(8, islimitado).setInteger(9, idPeriodoAnio).setInteger(10, idPeriodMes).setInteger(11, idCiclo);
            lista = query.list();
        } catch (Exception e) {
            throw e;
        }
        return lista;
    }

    @Override
    public List<TableBeanBinding_SuministroMensajesReciboFacturacion> buscarMensajesReciboZona(Session sesion, int id_provincia, int id_distrito, int numZona, int idPeriodoAnio, int idPeriodMes, int idCiclo, boolean islimitado) throws Exception {
        List<TableBeanBinding_SuministroMensajesReciboFacturacion> lista = null;
        try {
            Query query = sesion.getNamedQuery("TableBeanBinding_SuministroMensajesReciboFacturacion.getReciboZona").setInteger(0, id_provincia).setInteger(1, id_distrito).setInteger(2, numZona).setInteger(3, idPeriodoAnio).setInteger(4, idPeriodMes).setInteger(5, idCiclo).setBoolean(6, islimitado);
            lista = query.list();
        } catch (Exception e) {
            throw e;
        }
        return lista;
    }

    @Override
    public List<TbReciboFacturacion> buscarRecibos_del_Suministros(Session sesion, Long num_inscripcion) throws Exception {
        List<TbReciboFacturacion> lista = null;
        try {
            Query query = sesion.createQuery("from TbReciboFacturacion as o where o.tbSuministro.numInscripcion=? order by o.anioFacturacion, o.mesFacturacion").setLong(0, num_inscripcion);
            lista = query.list();
        } catch (Exception e) {
            throw e;
        }
        return lista;
    }

    @Override        
    public List<TbReciboFacturacion> buscarRecibos_del_SuministrosSinReclamo(Session sesion, long num_inscripcion, int idTipoPlataformaT) throws ParseException{
        List<TbReciboFacturacion> lista = null;
        TbParametros parametro = administrarTablasDAOLocal.obtenerParametro(sesion, "FECHA_MINIMA_EMISION_RECIBO_PARA_RECLAMO");        
        String ultimos12RecibosParaReclamosOficinaVirtual = (Parametro.idTipoPlataformaT_PAGINA_WEB.getInt() == idTipoPlataformaT) ? "limit 12" : "";
        //Version anterior funcional
        /*String sql = "from TbReciboFacturacion rf "
                + "where rf.tbSuministro.numInscripcion=? "//+ "and ((idEstadoReciboT in (?) and (extract(month from age(?, rf.fechaCancelado))+(extract(year from age(?,rf.fechaCancelado))*12)) between 0 and 11) "                
                + "and idEstadoReciboT in(?,?,?,?) and (idEstadoReciboReclamoT is null or idEstadoReciboReclamoT=0 or idEstadoReciboReclamoT=4) "                
                + "and flagJudicial = false and flagResponsabilidadPago = false "
                + "and fechaEmision >=? " 
                + "order by rf.anioFacturacion desc, rf.mesFacturacion desc";
        Query query = sesion.createQuery(sql).setLong(0, num_inscripcion).setShort(1, (short) Parametro.IdEstadoPagoRF_PENDIENTE.getInt()).setShort(2, (short) Parametro.IdEstadoPagoRF_CANCELADO.getInt()).setShort(3, (short) Parametro.IdEstadoPagoRF_EN_NOTA_CREDITO.getInt()).setShort(4, (short) Parametro.IdEstadoPagoRF_EN_NOTA_DEBITO.getInt()).setDate(5, new Fecha(parametro.getValor()).getDate());        
        lista = query.list*/
        
        //Version nueva (usa sqlQuery pero a TbReciboFacturacion debe agregarse columna fija (no transient) para que se setee la columna flagTieneCuotaFraccionamiento)
          
        SQLQuery sqlQuery = sesion.createSQLQuery("select " 
                + "id_corr_recfac, reccol_serie, reccol_codigo, reccol_verificacion, id_estado_recibo_t, fecha_emision, fecha_vencimiento, fecha_cancelado, monto_pendiente, monto_pendiente_no_imponible, igv_calculado, igv_utilizado, total_pendiente, redondeo, mensaje_basico, mensaje_aviso, mensaje_especial, mensaje_dirigido, id_tipo_documento_t, id_cliente, nombre_completo_cliente, num_meses_atrasados, id_provincia_cancelado, id_distrito_cancelado, flag_afectado_nota, flag_en_convenio, id_corr_tb_nota, anio_facturacion, mes_facturacion, id_usuario_facturacion, id_usuario_pago, volumen_agua, volumen_desague, recibo_anterior, saldo_recibos_anteriores, id_provincia, id_distrito, id_corr_tipo_pago_recibo, direccion_completa, fecha_registro_pago, id_ciclo, num_inscripcion, flag_judicial, flag_saneado, flag_cancelado_anticipo, id_estado_recibo_reclamo_t, monto_recibo_sin_cuota, id_origen_consumo_t, id_medidor, lectura_actual, lectura_anterior, id_tipo_lectura_actual, id_tipo_lectura_anterior, fecha_lectura, fecha_lectura_anterior, id_situacion_conagua_t, id_situacion_codesa_t, flag_responsabilidad_pago, flag_archivo_generado, id_tipo_cartera_contable_t, id_periodo_anio_cambio_cartera_contable, id_periodo_mes_cambio_cartera_contable, id_corr_recfac_ant, flag_en_queja, f_recibo_tiene_cuota_fraccionamieto(id_corr_recfac) flagTieneCuotaFraccionamiento "       
                + "from tb_recibo_facturacion rf " 
                + "where rf.num_inscripcion= " + num_inscripcion + " "               
                + "and id_estado_recibo_t in(1,2,5,6) and (id_estado_recibo_reclamo_t is null or id_estado_recibo_reclamo_t=0 or id_estado_recibo_reclamo_t=4) "
                + "and flag_judicial = false and flag_responsabilidad_pago = false "
                + "and fecha_emision >= '" + parametro.getValor() + "' "
                + "order by rf.anio_facturacion desc, rf.mes_facturacion desc " + ultimos12RecibosParaReclamosOficinaVirtual + ";")
                .addEntity(TbReciboFacturacion.class);
        lista = sqlQuery.list();    
        
//        System.out.println("========== RECIBOS 2 =====");
//        for (TbReciboFacturacion tbReciboFacturacion : lista) {
//            System.out.println("IdCorrRecfac: " + tbReciboFacturacion.getIdCorrRecfac() + " / recibo: " + tbReciboFacturacion.getReccolCodigo() + " / flagTieneCuotaFraccionamiento: " + tbReciboFacturacion.getFlagTieneCuotaFraccionamiento());
//        }
        
        /*
        Query sqlQuery = sesion.createSQLQuery("select *, f_recibo_tiene_cuota_fraccionamieto(id_corr_recfac) \"flagTieneCuotaFraccionamiento\" from tb_recibo_facturacion rf " 
                + "where rf.num_inscripcion= " + num_inscripcion + " "               
                + "and id_estado_recibo_t in(1,2,5,6) and (id_estado_recibo_reclamo_t is null or id_estado_recibo_reclamo_t=0 or id_estado_recibo_reclamo_t=4) "
                + "and flag_judicial = false and flag_responsabilidad_pago = false "
                + "and fecha_emision >= '" + parametro.getValor() + "' "
                + "order by rf.anio_facturacion desc, rf.mes_facturacion desc ;")                  
                .setResultTransformer(Transformers.aliasToBean(TbReciboFacturacion.class));
        */
        return lista;
    }
    
    @Override
    public List<TableBeanBinding_Cobranza_Actual> consultarCobranzaActual(Session sesion) throws Exception {
        List<TableBeanBinding_Cobranza_Actual> lista = null;
        try {
            Date fechaHora = Calendar.getInstance().getTime();
            Query query = sesion.getNamedQuery("TableBeanBinding_Cobranza_Actual.consultar_cobranza_actual").setTimestamp(0, fechaHora);
            lista = query.list();
            for (TableBeanBinding_Cobranza_Actual aux : lista) {
                verlog.debug("recaudacion: " + aux.toString());
            }
        } catch (Exception e) {
            throw e;
        }
        return lista;
    }

    @Override
    public List<TbReciboFacturacion> buscarRecibos_del_SuministroPendiente(Session sesion, Long num_inscripcion) throws Exception {
        List<TbReciboFacturacion> listaE1 = null;
        List<TbReciboFacturacion> listaE2;
        try {
            String hqlRecibosPendientes1
                    = " FROM TbReciboFacturacion as o where o.tbSuministro.numInscripcion=? "
                    + " and o.idEstadoReciboT in (:idestados) "
                    + " and o.flagAfectadoNota = false"
                    + " and o.flagEnConvenio = false"
                    + " and o.flagJudicial = false"
                    + " and o.flagSaneado = false"
                    + " and o.flagCanceladoAnticipo = false"
                    + " and o.flagResponsabilidadPago = false"
                    + " and o.tbNota = null"
                    + " order by o.fechaEmision";
            Query query1 = sesion.createQuery(hqlRecibosPendientes1)
                    .setLong(0, num_inscripcion)
//                    .setInteger("idestados", Parametro.IdEstadoPagoRF_PENDIENTE.getInt());
                    .setParameterList("idestados", new Object[]{
                        (short)Parametro.IdEstadoPagoRF_PENDIENTE.getInt()}
                    );
            String hqlRecibosPendientes2
                    = " FROM TbReciboFacturacion as o where o.tbSuministro.numInscripcion=? "
                    + " and o.idEstadoReciboT in (:idestadosR) "
                    + " and o.flagEnConvenio = false"
                    + " and o.flagJudicial = false"
                    + " and o.flagSaneado = false"
                    + " and o.flagCanceladoAnticipo = false"
                    + " and o.flagResponsabilidadPago = false"
                    + " and o.tbNota != null"
//                    + " and o.tbNota.idEstadoNotaT in (:idestadosN) "
                    + " order by o.fechaEmision";
            Query query2 = sesion.createQuery(hqlRecibosPendientes2)
                    .setLong(0, num_inscripcion)
//                    .setInteger("idestados", Parametro.IdEstadoPagoRF_PENDIENTE.getInt());
                    .setParameterList("idestadosR", new Object[]{
                        (short)Parametro.IdEstadoPagoRF_EN_NOTA_CREDITO.getInt(),
                        (short)Parametro.IdEstadoPagoRF_EN_NOTA_DEBITO.getInt()}
                    );
//                    .setParameterList("idestadosN", new Object[]{
//                        (short)Parametro.IdEstadoPagoN_PENDIENTE.getInt()}
//                    );
            listaE1 = query1.list();
            listaE2 = query2.list();
            if (listaE1 != null) {
                listaE1.addAll(listaE2);
            } else {
                listaE1 = listaE2;
            }
        } catch (Exception e) {
            throw e;
        }
        return listaE1;
    }
    
    @Override
    public List<TbReciboColateral> buscarColaterales_del_SuministroPendiente(Session sesion, Long num_inscripcion) throws Exception {
        List<TbReciboColateral> lista = null;
        //DESCOMENTAR LO DE ABAJO SI SE QUIERE APLICAR SALDO A FAVOR A RECIBOS COLATERALES
        
        try {
            String hqlRecibosColaterales
                    = " FROM TbReciboColateral as o where o.numInscripcion=? "
                    + " and o.idEstadoReciboT in (:idestados) "
                    + " and o.flagAfectadoNota = false"
                    + " and o.flagEnConvenio = false"                    
                    + " and o.flagCanceladoAnticipo = false"                    
                    + " order by o.fechaEmision";                                               
            Query query1 = sesion.createQuery(hqlRecibosColaterales).setLong(0, num_inscripcion).setParameterList("idestados", new Object[]{Parametro.IdEstadoPagoRF_PENDIENTE.getLong()});
            lista = query1.list();
        } catch (Exception e) {
            throw e;
        }
        return lista;
    }

    @Override
    public List<TbNota> buscarNotas_del_SuministroPendiente(Session sesion, Long num_inscripcion) throws Exception {
        List<TbNota> lista = null;
        try {
            String hqlRecibosPendientes
                    = " FROM TbNota as o where o.numInscripcion=? "
                    + " and o.idEstadoNotaT = ? "
                    + " and o.flagEnConvenio = false"
                    + " and o.flagJudicial = false"
                    + " and o.flagSaneado = false"
                    + " and o.flagCanceladoAnticipo = false"
                    + " and o.flagResponsabilidadPago = false"
                    + " order by o.fechaEmision";
            Query query = sesion.createQuery(hqlRecibosPendientes)
                    .setLong(0, num_inscripcion)
                    .setInteger(1, Parametro.IdEstadoPagoRF_PENDIENTE.getInt());
            lista = query.list();
        } catch (Exception e) {
            throw e;
        }
        return lista;
    }

    @Override
    public List<TbNotaCobranza> buscarNotasCobranza_del_SuministroPendiente(Session sesion, Long num_inscripcion) throws Exception {
        List<TbNotaCobranza> lista = null;
        try {
            String hqlRecibosPendientes
                    = " FROM TbNotaCobranza as o where o.numInscripcion=? "
                    + " and o.idEstadoReciboT = ? "
                    + " and o.flagEnConvenio = false"
                    + " and o.flagJudicial = false"
                    + " and o.flagSaneado = false"
                    + " and o.flagResponsabilidadPago = false"
                    + " order by o.fechaEmision";
            Query query = sesion.createQuery(hqlRecibosPendientes)
                    .setLong(0, num_inscripcion)
                    .setInteger(1, Parametro.IdEstadoNotaCobranza_PENDIENTE.getInt());
            lista = query.list();
        } catch (Exception e) {
            throw e;
        }
        return lista;
    }
    
    @Override
    public List<TbComprobantePago> buscarRecibosElectronicos_del_SuministroPendiente(Session sesion, Long num_inscripcion) throws Exception {
        List<TbComprobantePago> lista = null;
        try {
            String hqlRecibosPendientes
                    = " FROM TbComprobantePago as o where o.numInscripcion=? "
                    + " and o.idEstadoReciboT = ? "                    
                    + " order by o.fechaEmision";
            Query query = sesion.createQuery(hqlRecibosPendientes)
                    .setLong(0, num_inscripcion)
                    .setInteger(1, Parametro.idEstadoReciboFE_PENDIENTE.getInt());
            lista = query.list();
        } catch (Exception e) {
            throw e;
        }
        return lista;
    }

    @Override
    public long obtenerCantidadRecibosPendientes(Session sesion, Long num_inscripcion) throws Exception {
        long cantidad;
        cantidad = buscarRecibos_del_SuministroPendiente(sesion, num_inscripcion).size();
        return cantidad;
    }
    
    @Override
    public String obtenerCategoriasAbreviatVigenteSuministro(Session sesion, Long num_inscripcion) throws Exception {
        String cadenaCategoriasAbreviatVigente;
        cadenaCategoriasAbreviatVigente = sesion.createSQLQuery("select * from f_concatena_categorias_abrev_vigentes(?)")
                .setLong(0, num_inscripcion).uniqueResult().toString();
        return cadenaCategoriasAbreviatVigente;
    }
    
    @Override
    public List<RecaudacionDeposito> obtenerDepositosPendientesRecaudador(Session s, String dniRecaudador) throws Exception {        
        return s.getNamedQuery("RecaudacionDeposito.getDepositosPendientesRecaudador").setString("p_dni_recaudador", dniRecaudador)
                .list();
    }
    
    @Override
    public TbSuministroAutorizacionPagoEspecial getTbSuministroAutorizacionPagoEspecial(Session sesion, Long num_inscripcion) throws Exception {
        TbSuministroAutorizacionPagoEspecial tbSuministroAutorizacionPagoEspecial = null;
        try {
            
            tbSuministroAutorizacionPagoEspecial = (TbSuministroAutorizacionPagoEspecial) sesion.getNamedQuery("TbSuministroAutorizacionPagoEspecial.findBySuministro").setLong("numInscripcion", num_inscripcion).setMaxResults(1).uniqueResult();
//            if(tbSuministroAutorizacionPagoEspecial == null)
//                    flagPagarCualquierRecibo = false;
//            else{
//                    if(Boolean.TRUE == tbSuministroAutorizacionPagoEspecial.getFlagAutorizacionUsada()) flagPagarCualquierRecibo = false;
//                    else flagPagarCualquierRecibo = true;                   
//            }
                        
        } catch (Exception e) {
            throw e;
        }
        return tbSuministroAutorizacionPagoEspecial;
    }
    
    @Override
    public Boolean ultimoCorteSuministroEsCorteDrastico(Session sesion, Long num_inscripcion) throws Exception {
        Boolean ultimoCorteSuministroEsCorteDrastico;
        ultimoCorteSuministroEsCorteDrastico = (Boolean)sesion.createSQLQuery("select * from f_ultimo_corte_suministro_es_corte_drastico(?)")
                .setLong(0, num_inscripcion)
                .uniqueResult();
        return ultimoCorteSuministroEsCorteDrastico;
    }
    
    @Override
    public List<TbReciboFacturacion> buscarRecibos_del_Suministros_con_nota(Session sesion, Long num_inscripcion) throws Exception {
        List<TbReciboFacturacion> lista = null;
        try {
            String hqlRecibosConNota
                    = " FROM TbReciboFacturacion as o where o.tbSuministro.numInscripcion=? "
                    + " and o.idEstadoReciboT not in (:idestadosRecibo) "
                    + " and o.tbNota != null"
                    + " and (o.idEstadoReciboReclamoT=null or o.idEstadoReciboReclamoT in (:idestadosReciboReclamo)) "
                    + " order by o.fechaEmision desc";
            Query query1 = sesion.createQuery(hqlRecibosConNota)
                    .setLong(0, num_inscripcion)
                    .setParameterList("idestadosRecibo", new Object[]{
                        (short)Parametro.IdEstadoPagoRF_PAGO_PARCIAL_CONVENIO.getInt(),
                        (short)Parametro.IdEstadoPagoRF_PENDIENTE_CONVENIO.getInt(),
                        (short)Parametro.IdEstadoPagoRF_RECLAMO.getInt()
                        }
                    ).setParameterList("idestadosReciboReclamo", new Object[]{
                        Parametro.IdEstadoReciboReclamoT_NO_ESTUVO_EN_RECLAMO.getInt(),
                        Parametro.IdEstadoReciboReclamoT_EN_RECLAMO_ANULADO.getInt(),
                        Parametro.IdEstadoReciboReclamoT_REINGRESO_RECLAMO.getInt()
                        }
                    );
            
            lista = query1.list();
        } catch (Exception e) {
            throw e;
        }
        return lista;
        
    }
}
