/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package facturacion.dao;

import comercial.dao.entity.TbPeriodoFacadeLocal;
import comercial.dao.entity.TbReciboFacturacionFacadeLocal;
import comercial.entity.TbComportamientoComercial;
import comercial.entity.TbConceptos;
import comercial.entity.TbCuentaCorriente;
import comercial.entity.TbCuentaCorrienteDetalle;
import comercial.entity.TbHistoricoConsumos;
import comercial.entity.TbHistoricoLecturas;
import comercial.entity.TbNota;
import comercial.entity.TbNotaDetalleCargos;
import comercial.entity.TbPeriodo;
import comercial.entity.TbPeriodoEstadoDistrito;
import comercial.entity.TbReciboColateral;
import comercial.entity.TbReciboFacturacion;
import comercial.entity.TbReciboFacturacionCargos;
import comercial.entity.TbSeguimientoSolicitudServicio;
import comercial.entity.TbSolicitudServicio;
import comercial.entity.TbSuministro;
import comercial.entity.TbUnidadUso;
import comercial.helper.Parametro;
import contabilidad.dao.AdministrarAsientosContabilidadDAO;
import exceptions.ExceptionAdministrarNota;
import exceptions.ExceptionComercial;
import helper.Fecha;
import java.math.BigDecimal;
import java.sql.CallableStatement;
import java.sql.Connection;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Collection;
import java.util.Date;
import java.util.List;
import javax.sql.DataSource;
import mac.dao.AdministrarSolicitudesDAOLocal;
import org.hibernate.FetchMode;
import org.hibernate.HibernateException;
import org.hibernate.Session;
import org.hibernate.Transaction;
import org.hibernate.jdbc.Work;
import org.hibernate.query.Query;
import org.hibernate.transform.Transformers;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.datasource.DataSourceTransactionManager;
import org.springframework.stereotype.Repository;

import pojo.fa_TableBeanBinding_Importes_PreFacturacion;
import pojo.fa_TableBeanBinding_Recibo_Facturacion_Flag;
import pojo.fac_TableBeanBinding_Baja_Caritas_Suministro;
import pojo.fac_TableBeanBinding_Baja_Desague_Industrial_Facturado;
import pojo.fac_TableBeanBinding_Baja_QR_Visa_Suministro;
import pojo.fac_TableBeanBinding_Baja_Recibo_ContadorCargos;
import pojo.fac_TableBeanBinding_Baja_Recibo_Facturacion;
import pojo.fac_TableBeanBinding_Baja_Recibo_Facturacion_Cargos;
import pojo.fac_TableBeanBinding_Baja_Recibos_Datos1;
import pojo.fac_TableBeanBinding_Baja_Recibos_Datos2;
import pojo.fac_TableBeanBinding_Baja_Recibos_Datos3;
import pojo.fac_TableBeanBinding_Baja_Recibos_Datos4;
import pojo.fac_TableBeanBinding_Baja_Recibos_Grupos;
import pojo.fac_TableBeanBinding_Baja_Recibos_RutasReparto;
import pojo.fac_TableBeanBinding_Baja_Recibos_SectoresComerciales;
import pojo.me_TableBeanBinding_Suministros_para_Consumos;
import seguridad.servicios.ServicioUsuario;
import servicio.ServicioParametros;
import to.TO_RecibosSaldoAFavor;

/**
 *
 * @author jacosta
 */

@Repository("administrarReciboDAO")
public class AdministrarReciboDAO implements AdministrarReciboDAOLocal {
	
	private static Logger verlog = LoggerFactory.getLogger(AdministrarReciboDAO.class);
	
    private DataSource dsComercial;
    private DataSourceTransactionManager traComercial;
    private TbPeriodoFacadeLocal periodoFacadeLocal;
	
    @Autowired
    private TbReciboFacturacionFacadeLocal tbReciboFacturacionFacadeLocal;
    @Autowired
    private AdministrarAsientosContabilidadDAO administrarAsientosContabilidadDAO;
    @Autowired
    ServicioUsuario servicioUsuario;
    @Autowired
    private ServicioParametros servicioParametros;
    @Autowired
    private AdministrarSolicitudesDAOLocal administrarSolicitudesDAOLocal;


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
    
    public TbPeriodoFacadeLocal getPeriodoFacadeLocal() {
        return periodoFacadeLocal;
    }

    public void setPeriodoFacadeLocal(TbPeriodoFacadeLocal periodoFacadeLocal) {
        this.periodoFacadeLocal = periodoFacadeLocal;
    }
    
    @Override
    public void actualizarReciboFacturacion(Session s, TbReciboFacturacion tbReciboFacturacion) throws Exception {
        tbReciboFacturacionFacadeLocal.edit(s, tbReciboFacturacion);
    }

    @Override
    public String getCodigoVerificacionNota() {
        return "01";
    }

    @Override
    public String actualizarMensajesReciboFacturacionMasivoCodCatastral(int idProvincia, int idDistrito, int idSector, int idManzana, int lote, int sublote, String msjBasico, String msjAviso, String msjEspecial, String msjDirigido, int idPeriodoAnio, int idPeriodoMes, int idCiclo) throws Exception {
        String msg = null;
        Connection cn = null;
        CallableStatement cs = null;
        try {
            cn = this.dsComercial.getConnection();
            cs = cn.prepareCall("{ call sp_fac_actualiza_mensajes_recibo_facturacion_codcatastral(?,?,?,?,?,?,?,?,?,?,?,?,?,?) }");
            cs.setInt(1, idProvincia);
            cs.setInt(2, idDistrito);
            cs.setInt(3, idSector);
            cs.setInt(4, idManzana);
            cs.setInt(5, lote);
            cs.setInt(6, sublote);
            cs.setString(7, msjBasico);
            cs.setString(8, msjAviso);
            cs.setString(9, msjEspecial);
            cs.setString(10, msjDirigido);
            cs.setInt(11, idPeriodoAnio);
            cs.setInt(12, idPeriodoMes);
            cs.setInt(13, idCiclo);
            cs.registerOutParameter(14, java.sql.Types.VARCHAR);
            cs.execute();
            msg = cs.getString(14);
            cs.close();
        } catch (Exception ex) {
            throw ex;
        } finally {
            if (cn != null && !cn.isClosed()) {
                cn.close();
            }
        }
        return msg;
    }

    @Override
    public String actualizarMensajesReciboFacturacionMasivoRangoCodCatastral(int idProvincia_o, int idDistrito_o, int idSector_o, int idManzana_o, int lote_o, int sublote_o, int lote_f, int sublote_f, String msjBasico, String msjAviso, String msjEspecial, String msjDirigido, int idPeriodoAnio, int idPeriodoMes, int idCiclo) throws Exception {
        String msg = null;
        Connection cn = null;
        CallableStatement cs = null;
        try {
            cn = this.dsComercial.getConnection();
            cs = cn.prepareCall("{ call sp_fac_actualiza_mensajes_recibo_facturacion_rangocodcatastral(?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?) }");
            cs.setInt(1, idProvincia_o);
            cs.setInt(2, idDistrito_o);
            cs.setInt(3, idSector_o);
            cs.setInt(4, idManzana_o);
            cs.setInt(5, lote_o);
            cs.setInt(6, sublote_o);
            cs.setInt(7, lote_f);
            cs.setInt(8, sublote_f);
            cs.setString(9, msjBasico);
            cs.setString(10, msjAviso);
            cs.setString(11, msjEspecial);
            cs.setString(12, msjDirigido);
            cs.setInt(13, idPeriodoAnio);
            cs.setInt(14, idPeriodoMes);
            cs.setInt(15, idCiclo);
            cs.registerOutParameter(16, java.sql.Types.VARCHAR);
            cs.execute();
            msg = cs.getString(16);
            cs.close();
        } catch (Exception ex) {
            throw ex;
        } finally {
            if (cn != null && !cn.isClosed()) {
                cn.close();
            }
        }
        return msg;
    }

    @Override
    public String actualizarMensajesReciboFacturacionMasivoZona(int idProvincia, int idDistrito, String msjBasico, String msjAviso, String msjEspecial, String msjDirigido, int idPeriodoAnio, int idPeriodoMes, int numZona, int idCiclo) throws Exception {
        String msg = null;
        Connection cn = null;
        CallableStatement cs = null;
        try {
            cn = this.dsComercial.getConnection();
            cs = cn.prepareCall("{ call sp_fac_actualiza_mensajes_recibo_facturacion_zona(?,?,?,?,?,?,?,?,?,?,?) }");
            cs.setInt(1, idProvincia);
            cs.setInt(2, idDistrito);
            cs.setString(3, msjBasico);
            cs.setString(4, msjAviso);
            cs.setString(5, msjEspecial);
            cs.setString(6, msjDirigido);
            cs.setInt(7, idPeriodoAnio);
            cs.setInt(8, idPeriodoMes);
            cs.setInt(9, numZona);
            cs.setInt(10, idCiclo);
            cs.registerOutParameter(11, java.sql.Types.VARCHAR);
            cs.execute();
            msg = cs.getString(11);
            cs.close();
        } catch (Exception ex) {
            throw ex;
        } finally {
            if (cn != null && !cn.isClosed()) {
                cn.close();
            }
        }
        return msg;
    }

    @Override
    public TbReciboFacturacion buscarReciboFacturacion(Session s, String serie, String codigo, String verificacion) throws RuntimeException {
        TbReciboFacturacion tbReciboFacturacion = null;
        try {
        	
        	String hql = """
    			FROM TbReciboFacturacion r 
    			WHERE r.reccolSerie = :reccolSerie 
    			AND r.reccolCodigo = :reccolCodigo 
    			AND r.reccolVerificacion = :reccolVerificacion""";
        	
        	tbReciboFacturacion = (TbReciboFacturacion) s.createQuery(hql, TbReciboFacturacion.class)
    			.setParameter("reccolSerie", serie)
    			.setParameter("reccolCodigo", codigo)
    			.setParameter("reccolVerificacion", verificacion)
    			.setMaxResults(1)
    			.uniqueResult();
            
        } catch (RuntimeException e) {
            throw e;
        }
        return tbReciboFacturacion;
    }

    @Override
    public TbReciboFacturacion buscarReciboFacturacion(Session s, long idRecFac) throws RuntimeException {
        TbReciboFacturacion tbReciboFacturacion = null;
        try {
        	
        	String hql = "FROM TbReciboFacturacion r WHERE r.idCorrRecfac = :idCorrRecfac";
        	
        	tbReciboFacturacion = (TbReciboFacturacion) s.createQuery(hql, TbReciboFacturacion.class)
    			.setParameter("idCorrRecfac", idRecFac)
    			.uniqueResult();
        } catch (RuntimeException e) {
            throw e;
        }
        return tbReciboFacturacion;
    }

    @Override
    public TbReciboFacturacion buscarReciboFacturacionConDetalle(Session s, String serie, String codigo, String verificacion) throws RuntimeException {
        TbReciboFacturacion tbReciboFacturacion = null;
        try {
            
        	String hql = """
        		FROM TbReciboFacturacion r 
				WHERE r.reccolSerie = :reccolSerie 
				INNER JOIN FETCH r.tbReciboFacturacionCargosCollection 
				WHERE r.reccolSerie = :reccolSerie
				AND r.reccolCodigo = :reccolCodigo 
				AND r.reccolVerificacion = :reccolVerificacion""";
        	
        	tbReciboFacturacion = (TbReciboFacturacion) s.createQuery(hql, TbReciboFacturacion.class)
        		.setParameter("reccolSerie", serie)
        		.setParameter("reccolCodigo", codigo)
        		.setParameter("reccolVerificacion", verificacion)
        		.setMaxResults(1)
        		.uniqueResult();
        
        } catch (RuntimeException e) {
            throw e;
        }
        return tbReciboFacturacion;
    }

    @Override
    public String getSiguienteCodNota(Session s, TbNota tbNotaGenerar) throws HibernateException {
        String siguiente = "1";
        try {
            Query query = s.createQuery("FROM TbNota o WHERE o.notaSerie = ? ORDER BY o.notaCodigo DESC")
        		.setParameter(0, tbNotaGenerar.getNotaSerie())
        		.setMaxResults(1);
            
            if (query.uniqueResult() != null) {                
                TbNota tbNota = (TbNota) query.uniqueResult();
                if (tbNota != null) {
                    long reccolCodigo = Long.parseLong(tbNota.getNotaCodigo());
                    System.out.println("reccolCodigo: " + reccolCodigo);
                    reccolCodigo = reccolCodigo + 1;
                    siguiente = "" + reccolCodigo;
                }
            }
        } catch (HibernateException ex) {
            System.out.println("EXCEPTION_getSiguienteCodNota: " + ex.getMessage());
            throw ex;
        } finally {
            System.out.println("siguiente : " + siguiente);
            String siguienteReccolCodigo = "00000000" + siguiente;            
            siguiente = siguienteReccolCodigo.substring(siguienteReccolCodigo.length() - 8);
            return siguiente;
        }
    }
    
    @Override
    public String getSiguienteCodNotaDevolucion(Session s) throws HibernateException {
        String siguiente = "1";
        try {            
            Query query = s.createQuery("FROM TbNota n WHERE n.notaSerie = ? ORDER BY n.notaCodigo DESC")
            		.setParameter(0, servicioParametros.getSerie_nota_devolucion())
            		.setMaxResults(1);
            
            if (query.uniqueResult() != null) {                
                TbNota tbNota = (TbNota) query.uniqueResult();
                if (tbNota != null) {                    
                    long reccolCodigo = Long.parseLong(tbNota.getNotaCodigo());
                    System.out.println("reccolCodigo: " + reccolCodigo);
                    reccolCodigo = reccolCodigo + 1;
                    siguiente = "" + reccolCodigo;                    
                }
            }
        } catch (HibernateException ex) {
            System.out.println("EXCEPTION_getSiguienteCodNotaDevolucion: " + ex.getMessage());
            throw ex;
        } finally {
            String siguienteReccolCodigo = "00000000" + siguiente;
            System.out.println("siguienteReccolCodigo: " + siguienteReccolCodigo);
            siguiente = siguienteReccolCodigo.substring(siguienteReccolCodigo.length() - 8);
            return siguiente;
        }
    }
    
    @Override
    public String getSiguienteCodNotaPago(Session s) throws HibernateException {
        String siguiente = "1";
        try {
            Query query = s.createNativeQuery("select nextval('nota_pago_correlativo') as correlativo")
        		.setMaxResults(1);
            
            Object rptaSQL = query.uniqueResult();
            if (rptaSQL != null) {
                Long tbNota = Long.parseLong(rptaSQL.toString());
                if (tbNota != null) {
                    siguiente = String.valueOf(tbNota);
                }
            }
        } catch (HibernateException ex) {
            ex.printStackTrace();
            throw ex;
        } finally {
            String siguienteReccolCodigo = "00000000" + siguiente;
            siguiente = siguienteReccolCodigo.substring(siguienteReccolCodigo.length() - 8);
            return siguiente;
        }
    }
        
    private void registrarNotaEnCtaCte(Session s, TbNota tbNota, Date now) {        
        Long numInscripcion = tbNota.getNumInscripcion();
        if (numInscripcion == null) return; // SI NO TIENE SUMINISTRO NO GENERA COMPORTAMIENTO COMERCIAL 

        TbCuentaCorrienteDetalle corrienteDetalle_actual = (TbCuentaCorrienteDetalle) s.createSelectionQuery("from TbCuentaCorrienteDetalle as o where o.tbCuentaCorriente.numInscripcion=? order by o.idCorrTbCuentaCorrienteDetalle desc limit 1")
    		.setParameter(0, numInscripcion)
    		.setMaxResults(1)
    		.uniqueResult();
        
        BigDecimal montoSaldoCtaCte = BigDecimal.ZERO;
        if (corrienteDetalle_actual != null) montoSaldoCtaCte = corrienteDetalle_actual.getMontoSaldo();

        TbCuentaCorrienteDetalle corrienteDetalle_nota = new TbCuentaCorrienteDetalle();
        corrienteDetalle_nota.setFecha(now);
        corrienteDetalle_nota.setHora(now);
        Parametro tipoNota = Parametro.getTipoNota(tbNota.getIdTipoNota());
        BigDecimal montoAbono = tbNota.getTotalNota().abs();
        String tipoRecibo = tbNota.getTbReciboColateral() != null ? Parametro.IdTipoReciboT_COLATERAL.getVal() : Parametro.IdTipoReciboT_FACTURACION.getVal();
        switch (tipoNota) {
            case IdTipoNotaT_CREDITO:
                corrienteDetalle_nota.setIdCorrConceptoCuentaCorriente(Parametro.IdTipoReciboT_COLATERAL.compare(tipoRecibo) ? Parametro.IdConceptoCTACTE_REBAJA_COLATERAL.getInt() : Parametro.IdConceptoCTACTE_REBAJA_FACTURA.getInt());
                corrienteDetalle_nota.setMontoCargo(BigDecimal.ZERO);
                corrienteDetalle_nota.setMontoAbono(montoAbono);
                corrienteDetalle_nota.setMontoSaldo(montoSaldoCtaCte.subtract(montoAbono));
                break;
            case IdTipoNotaT_DEBITO:
                corrienteDetalle_nota.setIdCorrConceptoCuentaCorriente(Parametro.IdTipoReciboT_COLATERAL.compare(tipoRecibo) ? Parametro.IdConceptoCTACTE_INCREMENTO_COLATERAL.getInt() : Parametro.IdConceptoCTACTE_INCREMENTO_FACTURA.getInt());
                corrienteDetalle_nota.setMontoCargo(montoAbono);
                corrienteDetalle_nota.setMontoAbono(BigDecimal.ZERO);
                corrienteDetalle_nota.setMontoSaldo(montoSaldoCtaCte.add(montoAbono));
                break;
            case IdTipoNotaT_DEVOLUCION_CHEQUE:
                corrienteDetalle_nota.setIdCorrConceptoCuentaCorriente(Parametro.IdConceptoCTACTE_NOTA_DEVOLUCION_CHEQUE.getInt());
                corrienteDetalle_nota.setMontoCargo(montoAbono);
                corrienteDetalle_nota.setMontoAbono(BigDecimal.ZERO);
                corrienteDetalle_nota.setMontoSaldo(montoSaldoCtaCte.add(montoAbono));
                break;
            case IdTipoNotaT_DEVOLUCION_COMPENSACON:
                corrienteDetalle_nota.setIdCorrConceptoCuentaCorriente(Parametro.IdConceptoCTACTE_NOTA_DEVOLUCION_COMPENSACION.getInt());
                corrienteDetalle_nota.setMontoCargo(montoAbono);
                corrienteDetalle_nota.setMontoAbono(BigDecimal.ZERO);
                corrienteDetalle_nota.setMontoSaldo(montoSaldoCtaCte.add(montoAbono));
                break;
            default:
                throw new ExceptionAdministrarNota("METODO NO IMPLEMENTADO PARA NOTA DE TIPO " + tipoNota.getDescripcion());
        }

        corrienteDetalle_nota.setNumCuota(null);
        corrienteDetalle_nota.setTbConvenio(null);
        corrienteDetalle_nota.setTbCuentaCorriente(new TbCuentaCorriente(numInscripcion));
        corrienteDetalle_nota.setTbNota(tbNota);
        corrienteDetalle_nota.setTbReciboColateral(null);
        corrienteDetalle_nota.setTbReciboFacturacion(null);

        s.persist(corrienteDetalle_nota);
        verlog.debug("salio");
    }

    @Override
    public void registrarNota_ReciboFacturacion(Session s, TbReciboFacturacion tbReciboFacturacion, TbNota tbNota, Collection<TbNotaDetalleCargos> tbNotaDetalleCargosCollection) throws Exception, CloneNotSupportedException {
        Transaction transaccion = null;
        try {
            Date now = Calendar.getInstance().getTime();
            String siguienteCodNota = getSiguienteCodNota(s, tbNota);
            tbNota.setNotaCodigo(siguienteCodNota);
            transaccion = s.beginTransaction();
            transaccion.begin();
            if (tbNota.getTotalPagoUsuario().compareTo(BigDecimal.ZERO) == 0) {                
                Parametro estadoPagoReciboPago = Parametro.getEstadoPagoRF(tbReciboFacturacion.getIdEstadoReciboT());               
                if(estadoPagoReciboPago.equals(Parametro.IdEstadoPagoRF_PENDIENTE)){
                   tbReciboFacturacion.setIdEstadoReciboT((short) Parametro.IdEstadoPagoRF_PAGO_CREDITO.getInt());
                   tbReciboFacturacion.setFechaCancelado(now);
                }                    
                tbNota.setIdEstadoNotaT((short) Parametro.IdEstadoPagoN_CANCELADO.getInt());
                tbNota.setFechaCancelado(now);
            }            
            s.persist(tbNota);
            s.flush();
            s.merge(tbReciboFacturacion);
            s.flush();            
            
            Parametro idTipoNotaT = Parametro.getTipoNota(tbNota.getIdTipoNota());
            Parametro momentoNota = idTipoNotaT.equals(Parametro.IdTipoNotaT_CREDITO) ? Parametro.idMomento_NC_ASIENTOS_CONTABLES : (idTipoNotaT.equals(Parametro.IdTipoNotaT_DEBITO) ? Parametro.idMomento_ND_ASIENTOS_CONTABLES : null);
            for (TbNotaDetalleCargos tbNotaDetalleCargos : tbNotaDetalleCargosCollection) {                                
                //SI ES CONCEPTO 6 E IMPONIBLE LO CAMBIAMOS A 134 IMPONIBLE(6 ES NO IMPONIBLE ACTUALMENTE 10.01.2018)
                if (tbNotaDetalleCargos.getImponible() && tbNotaDetalleCargos.getTbConceptos().getIdConcepto() == Parametro.IdConcepto_INTERES_MORATORIO.getLong()) tbNotaDetalleCargos.setTbConceptos(new TbConceptos(Parametro.IdConcepto_INTERES_MORATORIO_AFECTO.getLong()));                
                verificarConceptoTieneAsientoContableEnMomento(s, momentoNota, tbNotaDetalleCargos.getTbConceptos());
                tbNotaDetalleCargos.setTbNota(tbNota);
                s.persist(tbNotaDetalleCargos);
                s.flush();                
            }            
            
            registrarAsientoContableNota(s, tbNota);
            registrarNotaEnCtaCte(s, tbNota, now);                       
            registrarComportamientoComercialEmitirNota(s, tbNota, Parametro.IdAnexo_EMITIR_NOTA_REGULARIZACION_IMPORTE, now);            
            //NOTA DE DEVOLUCION
            if(tbNota.getIdFormaDevolucionT() != null){
                System.out.println("DEVOLUCION RECIBO FACTURACION");
                TbNota tbNotaDevolucion = (TbNota) tbNota.clone();
                //Long idCorrTbNota = Long.parseLong(s.createSQLQuery("SELECT nextval('se_corr_nota_detalle')").uniqueResult().toString());
                //tbNotaDevolucion.setIdCorrTbNota(idCorrTbNota);                
                tbNotaDevolucion.setNotaSerie(servicioParametros.getSerie_nota_devolucion());
                tbNotaDevolucion.setNotaCodigo(getSiguienteCodNotaDevolucion(s));
                tbNotaDevolucion.setIdTipoNota(Parametro.idFormaDevolucionPago_CHEQUE.getInteger().equals(tbNota.getIdFormaDevolucionT()) ? Parametro.IdTipoNotaT_DEVOLUCION_CHEQUE.getShort() : (Parametro.idFormaDevolucionPago_COMPENSACION.getInteger().equals(tbNota.getIdFormaDevolucionT()) ? Parametro.IdTipoNotaT_DEVOLUCION_COMPENSACON.getShort(): null));
                tbNotaDevolucion.setTbNotaDetalleCargosCollection(null);                
                //s.persist(tbNotaDevolucion);
                s.persist(tbNotaDevolucion);
                s.flush();                
                List<TbNotaDetalleCargos> tbNotaDetalleCargosNotaDevolucion = new ArrayList<TbNotaDetalleCargos>();
                //Parametro idTipoNotaTDevolucion = Parametro.getTipoNota(tbNota.getIdTipoNota());
                Parametro idTipoNotaTDevolucion = Parametro.getTipoNota(Parametro.idFormaDevolucionPago_CHEQUE.getInteger().equals(tbNota.getIdFormaDevolucionT()) ? Parametro.IdTipoNotaT_DEVOLUCION_CHEQUE.getShort() : (Parametro.idFormaDevolucionPago_COMPENSACION.getInteger().equals(tbNota.getIdFormaDevolucionT()) ? Parametro.IdTipoNotaT_DEVOLUCION_COMPENSACON.getShort(): null));
                Parametro momentoNotaDevolucion = idTipoNotaTDevolucion.equals(Parametro.IdTipoNotaT_DEVOLUCION_CHEQUE) ? Parametro.idMomento_NOTA_DEVOLUCION_CHEQUE : (idTipoNotaT.equals(Parametro.IdTipoNotaT_DEVOLUCION_COMPENSACON) ? Parametro.idMomento_NOTA_DEVOLUCION_COMPENSACION : null);
                for (TbNotaDetalleCargos tbNotaDetalleCargos : tbNotaDetalleCargosCollection) {                                        
                    System.out.println("VERIFICA CONCEPTO RF 1");
                    verificarConceptoTieneAsientoContableEnMomento(s, momentoNotaDevolucion, tbNotaDetalleCargos.getTbConceptos());
                    TbNotaDetalleCargos tbNotaDevolucionDetalleCargos = (TbNotaDetalleCargos) tbNotaDetalleCargos.clone();                    
                    tbNotaDevolucionDetalleCargos.setTbNota(tbNotaDevolucion);
                    tbNotaDetalleCargosNotaDevolucion.add(tbNotaDetalleCargos);
                    s.persist(tbNotaDevolucionDetalleCargos);
                    s.flush();
                }                
                tbNotaDevolucion.setTbNotaDetalleCargosCollection(tbNotaDetalleCargosNotaDevolucion);
                TbConceptos tbConceptos = (TbConceptos) s.get(
            		TbConceptos.class, Long.valueOf(s.createNativeQuery("select * from f_get_num_concepto_por_solicitud(?);")
        				.setParameter(0, tbNota.getNumSolicitud())
        				.uniqueResult()
        				.toString()));
                
                System.out.println("VERIFICA CONCEPTO RF 2");
                verificarConceptoTieneAsientoContableEnMomento(s, momentoNotaDevolucion, tbConceptos);
                tbNota.setIdCorrTbNotaDevolucion(tbNotaDevolucion.getIdCorrTbNota());
                tbNotaDevolucion.setIdConceptoDevolucion(tbConceptos.getIdConcepto());
                registrarAsientoContableNota(s, tbNotaDevolucion);
                registrarNotaEnCtaCte(s, tbNotaDevolucion, now);                
                derivarSolicitudDevolucionPagoATesoreria(s, tbNotaDevolucion, now);
                registrarComportamientoComercialEmitirNota(s, tbNotaDevolucion, Parametro.idFormaDevolucionPago_CHEQUE.getInteger().equals(tbNota.getIdFormaDevolucionT()) ? Parametro.IdAnexo_EMITIR_NOTA_DEVOLUCION_CHEQUE : (Parametro.idFormaDevolucionPago_COMPENSACION.getInteger().equals(tbNota.getIdFormaDevolucionT()) ? Parametro.IdAnexo_EMITIR_NOTA_DEVOLUCION_COMPENSACION: null), now);
                //if(true) throw new ExceptionComercial("FINALIZACION FORZADA RF");
            }            
            transaccion.commit();
            s.clear();
        } catch (Exception ex) {
            if (transaccion != null) transaccion.rollback();            
            throw ex;
        }
    }

    @Override
    public void registrarNota_ReciboColateral(Session s, TbReciboColateral tbReciboColateral, TbNota tbNota, Collection<TbNotaDetalleCargos> tbNotaDetalleCargosCollection) throws Exception {
        Transaction transaccion = null;
        try {
            Date now = Calendar.getInstance().getTime();
            String siguienteCodNota = getSiguienteCodNota(s, tbNota);            
            tbNota.setNotaCodigo(siguienteCodNota);
            transaccion = s.beginTransaction();
            transaccion.begin();
            if (tbNota.getTotalPagoUsuario().compareTo(BigDecimal.ZERO) == 0) {                
                tbReciboColateral.setIdEstadoReciboT((short) Parametro.IdEstadoPagoRC_PAGO_CREDITO.getInt());
                tbReciboColateral.setFechaCancelado(now);
                tbNota.setIdEstadoNotaT((short) Parametro.IdEstadoPagoN_CANCELADO.getInt());
                tbNota.setFechaCancelado(now);
            }
            s.persist(tbNota);
            s.flush();
            s.merge(tbReciboColateral);
            s.flush();
            Parametro idTipoNotaT = Parametro.getTipoNota(tbNota.getIdTipoNota());
            Parametro momentoNota = idTipoNotaT.equals(Parametro.IdTipoNotaT_CREDITO) ? Parametro.idMomento_NC_ASIENTOS_CONTABLES : (idTipoNotaT.equals(Parametro.IdTipoNotaT_DEBITO) ? Parametro.idMomento_ND_ASIENTOS_CONTABLES : null);
            for (TbNotaDetalleCargos tbNotaDetalleCargos : tbNotaDetalleCargosCollection) {
                verificarConceptoTieneAsientoContableEnMomento(s, momentoNota, tbNotaDetalleCargos.getTbConceptos());
                tbNotaDetalleCargos.setTbNota(tbNota);
                s.persist(tbNotaDetalleCargos);
                s.flush();
            }                                   
            registrarAsientoContableNota(s, tbNota);
            if (tbReciboColateral.getNumInscripcion() != null) {
                registrarNotaEnCtaCte(s, tbNota, now);
                registrarComportamientoComercialEmitirNota(s, tbNota, Parametro.IdAnexo_EMITIR_NOTA_REGULARIZACION_IMPORTE, now);
            }
            //NOTA DE DEVOLUCION
            if(tbNota.getIdFormaDevolucionT() != null){
                System.out.println("DEVOLUCION RECIBO COLATERAL");
                TbNota tbNotaDevolucion = (TbNota) tbNota.clone();                
                tbNotaDevolucion.setNotaSerie(servicioParametros.getSerie_nota_devolucion());
                tbNotaDevolucion.setNotaCodigo(getSiguienteCodNotaDevolucion(s));
                tbNotaDevolucion.setIdTipoNota(Parametro.idFormaDevolucionPago_CHEQUE.getInteger().equals(tbNota.getIdFormaDevolucionT()) ? Parametro.IdTipoNotaT_DEVOLUCION_CHEQUE.getShort() : (Parametro.idFormaDevolucionPago_COMPENSACION.getInteger().equals(tbNota.getIdFormaDevolucionT()) ? Parametro.IdTipoNotaT_DEVOLUCION_COMPENSACON.getShort(): null));
                tbNotaDevolucion.setTbNotaDetalleCargosCollection(null);                
                s.persist(tbNotaDevolucion);
                s.flush();
                List<TbNotaDetalleCargos> tbNotaDetalleCargosNotaDevolucion = new ArrayList<TbNotaDetalleCargos>();
                Parametro idTipoNotaTDevolucion = Parametro.getTipoNota(Parametro.idFormaDevolucionPago_CHEQUE.getInteger().equals(tbNota.getIdFormaDevolucionT()) ? Parametro.IdTipoNotaT_DEVOLUCION_CHEQUE.getShort() : (Parametro.idFormaDevolucionPago_COMPENSACION.getInteger().equals(tbNota.getIdFormaDevolucionT()) ? Parametro.IdTipoNotaT_DEVOLUCION_COMPENSACON.getShort(): null));
                Parametro momentoNotaDevolucion = idTipoNotaTDevolucion.equals(Parametro.IdTipoNotaT_DEVOLUCION_CHEQUE) ? Parametro.idMomento_NOTA_DEVOLUCION_CHEQUE : (idTipoNotaTDevolucion.equals(Parametro.IdTipoNotaT_DEVOLUCION_COMPENSACON) ? Parametro.idMomento_NOTA_DEVOLUCION_COMPENSACION : null);
                for (TbNotaDetalleCargos tbNotaDetalleCargos : tbNotaDetalleCargosCollection) {                                        
                    System.out.println("VERIFICA CONCEPTO RC 1");
                    verificarConceptoTieneAsientoContableEnMomento(s, momentoNotaDevolucion, tbNotaDetalleCargos.getTbConceptos());
                    TbNotaDetalleCargos tbNotaDevolucionDetalleCargos = (TbNotaDetalleCargos) tbNotaDetalleCargos.clone();
                    tbNotaDevolucionDetalleCargos.setTbNota(tbNotaDevolucion);
                    tbNotaDetalleCargosNotaDevolucion.add(tbNotaDetalleCargos);                    
                    s.persist(tbNotaDevolucionDetalleCargos);
                    s.flush();
                }
                System.out.println("VERIFICA CONCEPTO RC 2");
                tbNotaDevolucion.setTbNotaDetalleCargosCollection(tbNotaDetalleCargosNotaDevolucion);                
                TbConceptos tbConceptos = (TbConceptos) s.get(TbConceptos.class, Long.valueOf(
            		s.createNativeQuery("select * from f_get_num_concepto_por_solicitud(?);")
            		.setParameter(0, tbNota.getNumSolicitud())
            		.uniqueResult()
            		.toString()));                
                verificarConceptoTieneAsientoContableEnMomento(s, momentoNotaDevolucion, tbConceptos);
                tbNota.setIdCorrTbNotaDevolucion(tbNotaDevolucion.getIdCorrTbNota());
                tbNotaDevolucion.setIdConceptoDevolucion(tbConceptos.getIdConcepto());
                registrarNotaEnCtaCte(s, tbNotaDevolucion, now);
                registrarAsientoContableNota(s, tbNotaDevolucion);
                derivarSolicitudDevolucionPagoATesoreria(s, tbNotaDevolucion, now);
                registrarComportamientoComercialEmitirNota(s, tbNotaDevolucion, Parametro.idFormaDevolucionPago_CHEQUE.getInteger().equals(tbNota.getIdFormaDevolucionT()) ? Parametro.IdAnexo_EMITIR_NOTA_DEVOLUCION_CHEQUE : (Parametro.idFormaDevolucionPago_COMPENSACION.getInteger().equals(tbNota.getIdFormaDevolucionT()) ? Parametro.IdAnexo_EMITIR_NOTA_DEVOLUCION_COMPENSACION: null), now);                
            }
            transaccion.commit();
            s.clear();
        } catch (Exception ex) {
            if (transaccion != null) transaccion.rollback();            
            throw ex;
        }
    }
    
    public void verificarConceptoTieneAsientoContableEnMomento(Session s, Parametro momento, TbConceptos tbConceptos){
        System.out.println("momento: " + momento.getInt() + " - " + momento.getDescripcion());
        System.out.println("TbConceptos: " + tbConceptos.getIdConcepto().toString());
        Boolean conceptoTieneAsiento = (Boolean) s.createNativeQuery("select * from sp_fa_verificar_conceptos_tiene_asiento_interface_by_momento(?,?);")
    		.setParameter(0, momento.getInt())
    		.setParameter(1, Integer.parseInt(tbConceptos.getIdConcepto().toString()))
    		.uniqueResult();
        
        if (Boolean.FALSE.equals(conceptoTieneAsiento)) throw new ExceptionComercial("CONCEPTO " + tbConceptos.getDescripcion() + " (" + tbConceptos.getIdConcepto() + ")" + " NO TIENE ASIENTO CONTABLE EN EL MOMENTO DE " + momento.getDescripcion() + " (" + momento.getVal() + ")");
    }

    private void registrarAsientoContableNotaOld(Session s, TbNota tb_nota) throws Exception {
        int tipoNota = 0; 
        int idMomentoNota = 0;
        boolean isNotaCredito = false;
        boolean isNotaDebito = false;
        boolean isNotaPago = false;
        Integer idProvinciaCancelado = null;
        Integer idDistritoCancelado = null;
        Integer anioOrigen = null;
        Integer mesOrigen = null;
        Collection<TbNotaDetalleCargos> listaDetalleCargosNota = tb_nota.getTbNotaDetalleCargosCollection();
        String docuSerieOri = null;
        String docuNumeroOri = null;
        String docuVerificacionOri = null;
        String tipoReciboOrigen = null;
        String tipoCarteraContable = null;
        if (tb_nota.getTbReciboFacturacion() != null) {
            docuSerieOri = tb_nota.getTbReciboFacturacion().getReccolSerie();
            docuNumeroOri = tb_nota.getTbReciboFacturacion().getReccolCodigo();
            docuVerificacionOri = tb_nota.getTbReciboFacturacion().getReccolVerificacion();
            tipoReciboOrigen = Parametro.IdTipoReciboT_FACTURACION.getVal();
            anioOrigen = tb_nota.getTbReciboFacturacion().getAnioFacturacion();
            mesOrigen = tb_nota.getTbReciboFacturacion().getMesFacturacion();
            String idTipoCarteraContable = tb_nota.getTbReciboFacturacion().getIdTipoCarteraContableT();
            Parametro param = Parametro.getTipoCarteraContable(idTipoCarteraContable);
            if(param != null){
                tipoCarteraContable = param.getDescripcion();
            }
        }
        if (tb_nota.getTbReciboColateral() != null) {
            docuSerieOri = tb_nota.getTbReciboColateral().getReccolSerie();
            docuNumeroOri = tb_nota.getTbReciboColateral().getReccolCodigo();
            docuVerificacionOri = tb_nota.getTbReciboColateral().getReccolVerificacion();
            tipoReciboOrigen = Parametro.IdTipoReciboT_COLATERAL.getVal();
            anioOrigen = new Fecha(tb_nota.getTbReciboColateral().getFechaEmision()).getAnio();
            mesOrigen = new Fecha(tb_nota.getTbReciboColateral().getFechaEmision()).getMes() + 1;
        }
        Parametro parametroTipoNota = Parametro.getTipoNota(tb_nota.getIdTipoNota());
        switch (parametroTipoNota) {
            case IdTipoNotaT_PAGO:
                tipoNota = Parametro.idTipoDocumentoSustentoNP_ASIENTOS_CONTABLES.getInt();
                idMomentoNota = Parametro.idMomento_FACTURACION_ASIENTOS_CONTABLES.getInt();
                isNotaPago = true;
                break;
        }        
        Long numAsientoContableGenerado = administrarAsientosContabilidadDAO.insertarNumeroAsientoContable(s);
        if (isNotaPago) {
            for (TbNotaDetalleCargos tbNotaDetalleCargos : listaDetalleCargosNota) {
                administrarAsientosContabilidadDAO.guardarAsientoContable(s, tbNotaDetalleCargos.getTbConceptos().getIdConcepto(), 1, tipoNota, new Fecha(tb_nota.getFechaEmision()).getAnio(), new Fecha(tb_nota.getFechaEmision()).getMes() + 1, tb_nota.getNotaSerie(), tb_nota.getNotaCodigo(), tb_nota.getNotaVerificacion(), idMomentoNota, tbNotaDetalleCargos.getMontoCargado().abs(), tb_nota.getIdProvincia(), tb_nota.getIdDistrito(), tb_nota.getNumInscripcion(), docuSerieOri, docuNumeroOri, docuVerificacionOri, tipoReciboOrigen, numAsientoContableGenerado, idProvinciaCancelado, idDistritoCancelado, null, null, null, null, tipoCarteraContable);
        }            
        } else {
            for (TbNotaDetalleCargos tbNotaDetalleCargos : listaDetalleCargosNota) {
                TbConceptos tbConceptos = tbNotaDetalleCargos.getTbConceptos();
                BigDecimal monto;
                Boolean insertarAsientoContableConcepto = Boolean.FALSE;
                monto = tbNotaDetalleCargos.getMontoNota();
                if (Parametro.getTipoNota(tb_nota.getIdTipoNota()) == Parametro.IdTipoNotaT_DEBITO) {
                    tipoNota = Parametro.idTipoDocumentoSustentoND_ASIENTOS_CONTABLES.getInt();
                    idMomentoNota = Parametro.idMomento_ND_ASIENTOS_CONTABLES.getInt();
                    insertarAsientoContableConcepto = Boolean.TRUE;
                } else if (Parametro.getTipoNota(tb_nota.getIdTipoNota()) == Parametro.IdTipoNotaT_CREDITO) {
                    tipoNota = Parametro.idTipoDocumentoSustentoNC_ASIENTOS_CONTABLES.getInt();
                    idMomentoNota = Parametro.idMomento_NC_ASIENTOS_CONTABLES.getInt();
                    insertarAsientoContableConcepto = Boolean.TRUE;
                }
                if (insertarAsientoContableConcepto) {
                    administrarAsientosContabilidadDAO.guardarAsientoContable(s, tbConceptos.getIdConcepto(), 1, tipoNota, new Fecha(tb_nota.getFechaEmision()).getAnio(), new Fecha(tb_nota.getFechaEmision()).getMes() + 1, tb_nota.getNotaSerie(), tb_nota.getNotaCodigo(), tb_nota.getNotaVerificacion(), idMomentoNota, monto.abs(), tb_nota.getIdProvincia(), tb_nota.getIdDistrito(), tb_nota.getNumInscripcion(), docuSerieOri, docuNumeroOri, docuVerificacionOri, tipoReciboOrigen, numAsientoContableGenerado, idProvinciaCancelado, idDistritoCancelado, anioOrigen, mesOrigen, null, null, tipoCarteraContable);
            }
        }
    }
    }
    
    private void registrarAsientoContableNota(Session s, TbNota tbNota) throws Exception {
        System.out.println("tbNota : " + tbNota.getIdCorrTbNota() + " / " + tbNota.getNotaSerie() + "-" + tbNota.getNotaCodigo()); 
        int idTipoDocumentoSustento = 0;
        int idMomentoAsientoContable = 0;
        Integer anioOrigen = null;
        Integer mesOrigen = null;
        Collection<TbNotaDetalleCargos> listaDetalleCargosNota = tbNota.getTbNotaDetalleCargosCollection();        
        String docuSerieOri = null;
        String docuNumeroOri = null;
        String docuVerificacionOri = null;
        String tipoReciboOrigen = null;
        String tipoCarteraContable = null;
        if (tbNota.getTbReciboFacturacion() != null) {
            docuSerieOri = tbNota.getTbReciboFacturacion().getReccolSerie();
            docuNumeroOri = tbNota.getTbReciboFacturacion().getReccolCodigo();
            docuVerificacionOri = tbNota.getTbReciboFacturacion().getReccolVerificacion();
            tipoReciboOrigen = Parametro.IdTipoReciboT_FACTURACION.getVal();
            anioOrigen = tbNota.getTbReciboFacturacion().getAnioFacturacion();
            mesOrigen = tbNota.getTbReciboFacturacion().getMesFacturacion();
            String idTipoCarteraContable = tbNota.getTbReciboFacturacion().getIdTipoCarteraContableT();
            Parametro param = Parametro.getTipoCarteraContable(idTipoCarteraContable);
            if(param != null){
                tipoCarteraContable = param.getDescripcion();
            }
        }
        if (tbNota.getTbReciboColateral() != null) {
            docuSerieOri = tbNota.getTbReciboColateral().getReccolSerie();
            docuNumeroOri = tbNota.getTbReciboColateral().getReccolCodigo();
            docuVerificacionOri = tbNota.getTbReciboColateral().getReccolVerificacion();
            tipoReciboOrigen = Parametro.IdTipoReciboT_COLATERAL.getVal();
            anioOrigen = new Fecha(tbNota.getTbReciboColateral().getFechaEmision()).getAnio();
            mesOrigen = new Fecha(tbNota.getTbReciboColateral().getFechaEmision()).getMes() + 1;
        }
        Long numAsientoContableGenerado = administrarAsientosContabilidadDAO.insertarNumeroAsientoContable(s);
        Parametro parametroTipoNota = Parametro.getTipoNota(tbNota.getIdTipoNota());        
        System.out.println("parametroTipoNota: " + parametroTipoNota.getDescripcion());
        switch (parametroTipoNota) {
            case IdTipoNotaT_PAGO:
                idTipoDocumentoSustento = Parametro.idTipoDocumentoSustentoNP_ASIENTOS_CONTABLES.getInt();
                idMomentoAsientoContable = Parametro.idMomento_FACTURACION_ASIENTOS_CONTABLES.getInt();                
                break;
            case IdTipoNotaT_DEBITO:
                idTipoDocumentoSustento = Parametro.idTipoDocumentoSustentoND_ASIENTOS_CONTABLES.getInt();
                idMomentoAsientoContable = Parametro.idMomento_ND_ASIENTOS_CONTABLES.getInt();                
                break;
            case IdTipoNotaT_CREDITO:
                idTipoDocumentoSustento = Parametro.idTipoDocumentoSustentoNC_ASIENTOS_CONTABLES.getInt();
                idMomentoAsientoContable = Parametro.idMomento_NC_ASIENTOS_CONTABLES.getInt();                
                break;
            case IdTipoNotaT_DEVOLUCION_CHEQUE:
                idTipoDocumentoSustento = Parametro.idTipoDocumentoSustentoNDCHEQUE_ASIENTOS_CONTABLES.getInt();
                idMomentoAsientoContable = Parametro.idMomento_NOTA_DEVOLUCION_CHEQUE.getInt();                
                break;
            case IdTipoNotaT_DEVOLUCION_COMPENSACON:
                idTipoDocumentoSustento = Parametro.idTipoDocumentoSustentoNDCOMPENSACION_ASIENTOS_CONTABLES.getInt();
                idMomentoAsientoContable = Parametro.idMomento_NOTA_DEVOLUCION_COMPENSACION.getInt();                
                break;
            default:
                throw new ExceptionAdministrarNota("ID TIPO DE NOTA " + tbNota.getIdTipoNota() + "NO DEFINIDA");
        }        
        for (TbNotaDetalleCargos tbNotaDetalleCargos : listaDetalleCargosNota)
            //(Session s, long idConcepto, double cantidadConcepto, int tipoDocumento, int anio, int mes, String serie_documento, String numero_documento, String verificacion_documento, int idMomentoAsientoContable, BigDecimal precioServicio, int idProvincia, int idDistrito, Long num_inscripcion, String serie_documentoOri, String numero_documentoOri, String verificacion_documentoOri, String tipoReciboOrigen, Long numAsientoContableGenerado, Integer idProvinciaCancelado, Integer idDistritoCancelado, Integer anioOrigen,Integer mesOrigen, Integer idMomentoAsientoContableUtilizar, String cuentaContableUsar)
            administrarAsientosContabilidadDAO.guardarAsientoContable(s, tbNotaDetalleCargos.getTbConceptos().getIdConcepto(), 1, idTipoDocumentoSustento, new Fecha(tbNota.getFechaEmision()).getAnio(), new Fecha(tbNota.getFechaEmision()).getMes() + 1, tbNota.getNotaSerie(), tbNota.getNotaCodigo(), tbNota.getNotaVerificacion(), idMomentoAsientoContable, Parametro.IdTipoNotaT_PAGO.equals(parametroTipoNota) ? tbNotaDetalleCargos.getMontoCargado().abs() : tbNotaDetalleCargos.getMontoNota().abs(), tbNota.getIdProvincia(), tbNota.getIdDistrito(), tbNota.getNumInscripcion(), docuSerieOri, docuNumeroOri, docuVerificacionOri, tipoReciboOrigen, numAsientoContableGenerado, null, null, anioOrigen, mesOrigen, null, null, tipoCarteraContable);        
        //SE GENERARA EL ASIENTO PARA CUANDO LA NOTA SEA POR DEVOLUCION                
        if(parametroTipoNota.equals(Parametro.IdTipoNotaT_DEVOLUCION_CHEQUE) || parametroTipoNota.equals(Parametro.IdTipoNotaT_DEVOLUCION_COMPENSACON)){
            System.out.println("ASIENTOS PARA DEVOLUCION");
            System.out.println("tbNota.getIdConceptoDevolucion(): " + tbNota.getIdConceptoDevolucion());
            administrarAsientosContabilidadDAO.guardarAsientoContable(s, tbNota.getIdConceptoDevolucion(), 1, idTipoDocumentoSustento, new Fecha(tbNota.getFechaEmision()).getAnio(), new Fecha(tbNota.getFechaEmision()).getMes() + 1, tbNota.getNotaSerie(), tbNota.getNotaCodigo(), tbNota.getNotaVerificacion(), idMomentoAsientoContable, tbNota.getTotalNota(), tbNota.getIdProvincia(), tbNota.getIdDistrito(), tbNota.getNumInscripcion(), docuSerieOri, docuNumeroOri, docuVerificacionOri, tipoReciboOrigen, numAsientoContableGenerado, null, null, anioOrigen, mesOrigen, null, null, tipoCarteraContable);
        }
        
    }

    @Override
    public String generarPreFacturacion(DataSource ds, int anio, int mes, int id_provincia, int id_distrito, int id_ciclo) throws Exception {
        Connection cn = null;
        CallableStatement cs = null;
        String salida = "";
        try {
            cn = ds.getConnection();
            cs = cn.prepareCall("{ call sp_fa_generar_temporal_importes_a_facturar(?,?,?,?,?,?,?,?) }");
            cs.setInt(1, id_provincia);
            cs.setInt(2, id_distrito);
            cs.setInt(3, id_ciclo);
            cs.setInt(4, anio);
            cs.setInt(5, mes);
            cs.setBoolean(6, false);
            cs.setBoolean(7, false);
            cs.registerOutParameter(8, java.sql.Types.VARCHAR);
            cs.execute();
            salida = cs.getString(8);
        } catch (Exception ex) {
            throw new Exception(ex);
        } finally {
            if (cs != null && !cs.isClosed()) {
                cs.close();
            }
            if (cn != null && !cn.isClosed()) {
                cn.close();
            }
        }
        String resultado[] = salida.split(":");
        if (resultado[0].equalsIgnoreCase("EXITO")) {
            salida = resultado[1];
        } else {
            throw new Exception(resultado[1]);
        }

        return salida;
    }

    @Override
    public String generarFacturacion(DataSource ds, int anio, int mes, int id_provincia, int id_distrito, int id_ciclo, boolean dismimuirDuracionVolPromedioAsignadoSuministros, String usuario_responsable) throws Exception {
        Connection cn = null;
        CallableStatement cs = null;
        String salida = "";
        String cadenaGeneraVolumen = "";
        String cadenaConfirmacionSaldos = "";
        int anioGeneraSaldos = 0;
        int mesGeneraSaldos = 0;
        Fecha fecha = new Fecha();
        try {
            cn = ds.getConnection();
            // GENERANDO SALDOS
            if (mes == Parametro.idMes_ENERO.getInt()) {
                anioGeneraSaldos = anio - 1;
                mesGeneraSaldos = Parametro.idMes_DICIEMBRE.getInt();
            } else {
                anioGeneraSaldos = anio;
                mesGeneraSaldos = mes - 1;
            }
            /**
             * SE COMENTA PORQUE LA FACTURACION A VECES NO SE HACE EL 1ERO DE
             * CADA MES System.out.println("*********************call
             * estadisticos.sp_genera_saldos"); cs = cn.prepareCall("{ call
             * estadisticos.sp_genera_saldos(?,?,?,?,?,?,?) }"); cs.setInt(1,
             * id_provincia); cs.setInt(2, id_distrito); cs.setInt(3,
             * anioGeneraSaldos); cs.setInt(4, mesGeneraSaldos); cs.setInt(5,
             * fecha.getDiaMes()); cs.setInt(6, id_ciclo);
             * cs.registerOutParameter(7, java.sql.Types.VARCHAR); cs.execute();
             * cadenaConfirmacionSaldos = cs.getString(7); if
             * (!cadenaConfirmacionSaldos.split(":")[0].equals(Parametro.IdGeneracionSaldoCorrectamente.getVal()))
             * { throw new Exception("PROBLEMA AL GENERAR SALDOS: " +
             * cadenaConfirmacionSaldos); }
             */
            if (dismimuirDuracionVolPromedioAsignadoSuministros) {
                verlog.info("*********************call sp_med_actualizar_duracion_vol_promedio_asignado_suministros");
                cs = cn.prepareCall("{ call sp_med_actualizar_duracion_vol_promedio_asignado_suministros(?,?,?,?,?,?) }");
                cs.setInt(1, id_provincia);
                cs.setInt(2, id_distrito);
                cs.setInt(3, id_ciclo);
                cs.setInt(4, anio);
                cs.setInt(5, mes);
                cs.registerOutParameter(6, java.sql.Types.VARCHAR);
                cs.execute();
                cadenaGeneraVolumen = cs.getString(6);
                if (!cadenaGeneraVolumen.equalsIgnoreCase("EXITO")) {
                    throw new Exception("ACTUALIZACION DE DURACION  DE VOLUMEN PROMEDIO ASIGNADO A SUMINISTROS: " + cadenaGeneraVolumen);
                }
            }
            verlog.info("*********************call sp_fa_generar_recibos");
            cs = cn.prepareCall("{ call sp_fa_generar_recibos(?,?,?,?,?,?,?,?,?) }");
            cs.setInt(1, id_provincia);
            cs.setInt(2, id_distrito);
            cs.setInt(3, id_ciclo);
            cs.setInt(4, anio);
            cs.setInt(5, mes);
            cs.setBoolean(6, false);
            cs.setString(7, usuario_responsable);
            cs.setBoolean(8, false);
            cs.registerOutParameter(9, java.sql.Types.VARCHAR);
            cs.execute();
            salida = cs.getString(9);
        } catch (Exception ex) {
            throw new Exception(ex);
        } finally {
            if (cs != null && !cs.isClosed()) {
                cs.close();
            }
            if (cn != null && !cn.isClosed()) {
                cn.close();
            }
        }
        String resultado[] = salida.split(":");
        if (resultado[0].equalsIgnoreCase("EXITO")) {
            salida = resultado[1];
        } else {
            throw new Exception(resultado[1]);
        }

        return salida;
    }

    @Override
    public String generarFacturacion_Directa(DataSource ds, int anio, int mes, int id_provincia, int id_distrito, int id_ciclo, boolean dismimuirDuracionVolPromedioAsignadoSuministros, String usuario_responsable) throws Exception {
        Connection cn = null;
        CallableStatement cs = null;
        String salida = "";
        String cadenaGeneraVolumen = "";
        String cadenaConfirmacionSaldos = "";
        try {
            cn = ds.getConnection();
            cn = ds.getConnection();
            /**************YA NO SE GENERA SALDOS ANTES DE FACTURAR
            // GENERANDO SALDOS
            cs = cn.prepareCall("{ call estadisticos.sp_genera_saldos(?,?,?,?,?) }");
            cs.setInt(1, id_provincia);
            cs.setInt(2, id_distrito);
            cs.setInt(3, anio);
            cs.setInt(4, mes);
            cs.registerOutParameter(5, java.sql.Types.VARCHAR);
            cs.execute();
            cadenaConfirmacionSaldos = cs.getString(5);
            if (!cadenaConfirmacionSaldos.split(":")[0].equals(Parametro.IdGeneracionSaldoCorrectamente.getVal())) {
                throw new Exception("PROBLEMA AL GENERAR SALDOS: " + cadenaConfirmacionSaldos);
            }
            */
            if (dismimuirDuracionVolPromedioAsignadoSuministros) {
                cs = cn.prepareCall("{ call sp_med_actualizar_duracion_vol_promedio_asignado_suministros(?,?,?,?,?,?) }");
                cs.setInt(1, id_provincia);
                cs.setInt(2, id_distrito);
                cs.setInt(3, id_ciclo);
                cs.setInt(4, anio);
                cs.setInt(5, mes);
                cs.registerOutParameter(6, java.sql.Types.VARCHAR);
                cs.execute();
                cadenaGeneraVolumen = cs.getString(6);
                if (!cadenaGeneraVolumen.equalsIgnoreCase("EXITO")) {
                    throw new Exception("ACTUALIZACION DE DURACION  DE VOLUMEN PROMEDIO ASIGNADO A SUMINISTROS: " + cadenaGeneraVolumen);
                }
            }
            verlog.debug(">>>CREAR TABLA TEMPORAL ");
            cs = cn.prepareCall("{ call sp_fa_generar_temporal_importes_a_facturar(?,?,?,?,?,?,?,?) }");
            cs.setInt(1, id_provincia);
            cs.setInt(2, id_distrito);
            cs.setInt(3, id_ciclo);
            cs.setInt(4, anio);
            cs.setInt(5, mes);
            cs.setBoolean(6, true);
            cs.setBoolean(7, false);
            cs.registerOutParameter(8, java.sql.Types.VARCHAR);
            cs.execute();
            salida = cs.getString(8);
            String resultado[] = salida.split(":");
            if (resultado[0].equalsIgnoreCase("EXITO")) {
                salida = resultado[1];
                verlog.debug(">>>CREAR RECIBOS");
                cs = cn.prepareCall("{ call sp_fa_generar_recibos(?,?,?,?,?,?,?,?,?) }");
                cs.setInt(1, id_provincia);
                cs.setInt(2, id_distrito);
                cs.setInt(3, id_ciclo);
                cs.setInt(4, anio);
                cs.setInt(5, mes);
                cs.setBoolean(6, true);
                cs.setString(7, usuario_responsable);
                cs.setBoolean(8, false);
                cs.registerOutParameter(9, java.sql.Types.VARCHAR);
                cs.execute();
                salida = cs.getString(9);
                String resultado2[] = salida.split(":");
                if (resultado2[0].equalsIgnoreCase("EXITO")) {
                    salida = resultado2[1];
                } else {
                    throw new Exception(resultado2[1]);
                }

            } else {
                throw new Exception(resultado[1]);
            }

        } catch (Exception e) {
            verlog.warn(e.toString(), e);
            throw e;
        } finally {
            if (cn != null && !cn.isClosed()) {
                cs.close();
                cn.close();
            }
        }
        return salida;
    }

    @Override
    public String generarCobroSaldoAFavor(DataSource ds, int anio, int mes, int id_provincia, int id_distrito, int id_ciclo) throws Exception {
        Connection cn = null;
        CallableStatement cs = null;
        String salida = "";
        try {
            cn = ds.getConnection();
            cs = cn.prepareCall("{ call sp_fa_generar_cobro_saldo_a_favor(?,?,?,?,?,?) }");
            cs.setInt(1, id_provincia);
            cs.setInt(2, id_distrito);
            cs.setInt(3, id_ciclo);
            cs.setInt(4, anio);
            cs.setInt(5, mes);
            cs.registerOutParameter(6, java.sql.Types.VARCHAR);
            cs.execute();
            salida = cs.getString(6);
            String resultado[] = salida.split(":");
            if (resultado[0].equalsIgnoreCase("EXITO")) {
                salida = resultado[1];
            } else {
                throw new ExceptionComercial(resultado[1]);
            }

        } catch (Exception ex) {
            ex.printStackTrace();
            verlog.warn(ex.getMessage());
            throw new Exception(ex);
        } finally {
            if (cn != null && !cn.isClosed()) {
                cs.close();
                cn.close();
            }
        }
        return salida;
    }

    @Override
    public List<TO_RecibosSaldoAFavor> buscarRecibosCobroSaldoAFavor(Session s, int anio, int mes, int id_provincia, int id_distrito, int id_ciclo) {
        verlog.debug("Buscando recibos con Saldo Pendiente");
        List<TO_RecibosSaldoAFavor> torsafs = new ArrayList<TO_RecibosSaldoAFavor>(1);
        Query query = s.createNativeQuery("SELECT s.num_inscripcion AS numInscripcion,rf.id_corr_recfac AS corrRecFac,"
                + " s.saldo_pendiente AS saldoPendiente,rf.monto_pendiente AS montoRecibo"
                + " FROM tb_suministro AS s "
                + " INNER JOIN tb_recibo_facturacion AS rf  ON s.num_inscripcion=rf.num_inscripcion"
                + " WHERE s.id_provincia =? AND s.id_distrito=? AND s.id_ciclo= ? "
                + " AND s.saldo_pendiente>0 AND rf.anio_facturacion = ?  AND rf.mes_facturacion = ? AND rf.id_estado_recibo_t='1'");
        query.setParameter(0, id_provincia)
        	.setParameter(1, id_distrito)
        	.setParameter(2, id_ciclo)
        	.setParameter(3, anio)
        	.setParameter(4, mes);
        query.setResultTransformer(Transformers.aliasToBean(TO_RecibosSaldoAFavor.class));
        
        if (query.list() != null) {
            torsafs = query.list();
        }
        return torsafs;
    }

    @Override
    public int buscarCantidadSuministros_a_Facturar(Session s, int anio, int mes, int id_provincia, int id_distrito, int id_ciclo) throws Exception {
        int cantidad = Integer.parseInt(s.createNativeQuery("SELECT count(*) from( select s.num_inscripcion "
                + " FROM  tb_historico_consumos as hc "
                + " inner join tb_suministro as s "
                + " on hc.num_inscripcion=s.num_inscripcion"
                + " and hc.id_periodo_anio=? and hc.id_periodo_mes=? "
                + " and s.id_provincia=? and s.id_distrito=? and s.id_ciclo=?"
                + " group by s.num_inscripcion ) as t")
                .setParameter(0, anio)
                .setParameter(1, mes)
                .setParameter(2, id_provincia)
                .setParameter(3, id_distrito)
                .setParameter(4, id_ciclo)
                .uniqueResult().toString());
        return cantidad;
    }

    @Override
    public void actualizarPeriodoEstadoDistrito(Session s, TbPeriodoEstadoDistrito estadoDistrito) {
        s.merge(estadoDistrito);
        s.flush();
        s.clear();
    }

    @Override
    public String eliminarHistoricoFacturacion(DataSource ds, int anio, int mes, int id_provincia, int id_distrito, int id_ciclo) throws Exception {
        Connection cn = null;
        CallableStatement cs = null;
        String salida = "";
        try {
            cn = ds.getConnection();
            cs = cn.prepareCall("{ call sp_fac_eliminar_pre_facturacion(?,?,?,?,?,?) }");
            cs.setInt(1, id_provincia);
            cs.setInt(2, id_distrito);
            cs.setInt(3, id_ciclo);
            cs.setInt(4, anio);
            cs.setInt(5, mes);
            cs.registerOutParameter(6, java.sql.Types.VARCHAR);
            cs.execute();
            salida = cs.getString(6);
            cs.close();
        } catch (Exception ex) {
            throw new Exception(ex);
        } finally {
            if (cn != null && !cn.isClosed()) {
                cn.close();
            }
        }
        String resultado[] = salida.split(":");
        if (resultado[0].equalsIgnoreCase("EXITO")) {
            salida = resultado[1];
        } else {
            throw new Exception(resultado[1]);
        }

        return salida;

    }

    @Override
    public String[] buscarEstadoComercialDistrito(DataSource ds, int anio, int mes, int id_provincia, int id_distrito, int id_ciclo) throws Exception {
        Connection cn = null;
        CallableStatement cs = null;
        String salida = "";
        try {
            cn = ds.getConnection();
            cs = cn.prepareCall("{ call sp_fac_buscar_estado_comercial_distrito(?,?,?,?,?,?) }");
            cs.setInt(1, id_provincia);
            cs.setInt(2, id_distrito);
            cs.setInt(3, id_ciclo);
            cs.setInt(4, anio);
            cs.setInt(5, mes);
            cs.registerOutParameter(6, java.sql.Types.VARCHAR);
            cs.execute();
            salida = cs.getString(6);
            cs.close();
        } catch (Exception ex) {
            throw new Exception(ex);
        } finally {
            if (cn != null && !cn.isClosed()) {
                cn.close();
            }
        }
        String resultado[] = salida.split(":");
        return resultado;

    }

    @Override
    public String[] buscarEstadoComercialDistritoParaPersonalizarMensajesRecibo(DataSource ds, int anio, int mes, int id_provincia, int id_distrito, int id_ciclo) throws Exception {
        Connection cn = null;
        CallableStatement cs = null;
        String salida = "";
        try {
            cn = ds.getConnection();
            cs = cn.prepareCall("{ call sp_fac_buscar_estado_comercial_distrito_mensajes_recibo(?,?,?,?,?,?) }");
            cs.setInt(1, id_provincia);
            cs.setInt(2, id_distrito);
            cs.setInt(3, id_ciclo);
            cs.setInt(4, anio);
            cs.setInt(5, mes);
            cs.registerOutParameter(6, java.sql.Types.VARCHAR);
            cs.execute();
            salida = cs.getString(6);
            cs.close();
        } catch (Exception ex) {
            throw new Exception(ex);
        } finally {
            if (cn != null && !cn.isClosed()) {
                cn.close();
            }
        }
        String resultado[] = salida.split(":");
        return resultado;

    }

    @Override
    public List<fa_TableBeanBinding_Importes_PreFacturacion> buscarImportesPreFacturacion(Session s, int anio, int mes, Long num_inscripcion) {
        List<fa_TableBeanBinding_Importes_PreFacturacion> lista = null;
        lista = s.createNamedQuery("fa_TableBeanBinding_Importes_PreFacturacion.getImportesPrefacturar")
        		.setParameter(0, anio)
                .setParameter(1, mes)
                .setParameter(2, num_inscripcion)
                .list();
        return lista;
    }

    @Override
    public List<fa_TableBeanBinding_Recibo_Facturacion_Flag> buscarReciboFacturacionFlag(Session s, int anio, int mes, int id_provincia, int id_distrito, int id_ciclo) {
        List<fa_TableBeanBinding_Recibo_Facturacion_Flag> lista = null;
        lista = s.createNamedQuery("fa_TableBeanBinding_Recibo_Facturacion.getReciboFacturacionFlag2")
        		.setParameter(0, anio)
        		.setParameter(1, mes)
        		.setParameter(2, id_provincia)
        		.setParameter(3, id_distrito)
        		.setParameter(4, id_ciclo)
                .list();
        return lista;
    }

    @Override
    public List<TbReciboFacturacionCargos> buscarReciboFacturacionCargos(Session s, Long id_corr_recfac) throws RuntimeException {
        List<TbReciboFacturacionCargos> lista = null;
        try {
        	
        	String hql = "FROM TbReciboFacturacionCargos WHERE tbReciboFacturacion.idCorrRecfac = :idCorrRecfac";
        	
        	lista = s.createQuery(hql, TbReciboFacturacionCargos.class)
    			.setParameter("idCorrRecfac", id_corr_recfac)
    			.list();
        } catch (RuntimeException e) {
            throw e;
        }
        return lista;
    }

    @Override
    public void refacturar_importes(Session session, final Long num_inscripcion, final int anio, final int mes, final int id_provincia, final int id_distrito, final int id_ciclo) throws Exception {
        try {
            session.doWork(new Work() {
                @Override
                public void execute(Connection cn) throws SQLException {
                    CallableStatement cs = cn.prepareCall("{ call sp_fa_refacturar_importes_a_suministro(?,?,?,?,?,?) }");
                    cs.setInt(1, id_provincia);
                    cs.setInt(2, id_distrito);
                    cs.setInt(3, id_ciclo);
                    cs.setInt(4, anio);
                    cs.setInt(5, mes);
                    cs.setLong(6, num_inscripcion);
                    cs.execute();
                    cs.close();
                }
            });
        } catch (Exception ex) {
            throw ex;
        }
    }

    @Override
    public void actualizar_consumos_suministro(DataSource datasource, Long num_inscripcion, int anio, int mes, int consumo_agua, int consumo_desague, BigDecimal consumo_area) throws Exception {
        Connection cn = null;
        CallableStatement cs = null;
        try {
            cn = datasource.getConnection();
            cs = cn.prepareCall("{ call sp_fa_actualizar_consumos_suministro(?,?,?,?,?,?) }");
            cs.setLong(1, num_inscripcion);
            cs.setInt(2, anio);
            cs.setInt(3, mes);
            cs.setInt(4, consumo_agua);
            cs.setInt(5, consumo_desague);
            cs.setBigDecimal(6, consumo_area);
            cs.execute();
            cs.close();
        } catch (Exception ex) {
            throw ex;
        } finally {
            if (cn != null && !cn.isClosed()) {
                cn.close();
            }
        }
    }

    @Override
    public String generar_nota_recibo_refacturado_by_volumen(Session session, final Long num_inscripcion, final int anio, final int mes, final int id_provincia, final int id_distrito, final int id_ciclo, final int consumo_agua, final int consumo_desague, final BigDecimal consumo_area, final String codUsuario, final Long numSolicitud) throws Exception {
        String mensaje = null;System.out.println("numSolicitud = "+numSolicitud);
        final String[] msj = {null};
        try {
            session.doWork(new Work() {
                @Override
                public void execute(Connection cn) throws SQLException {
                    CallableStatement cs = cn.prepareCall("{ call sp_fa_generar_nota_por_refacturacion_recibo(?,?,?,?,?,?,?,?,?,?,?,?) }");
                    cs.setInt(1, id_provincia);
                    cs.setInt(2, id_distrito);
                    cs.setInt(3, id_ciclo);
                    cs.setInt(4, anio);
                    cs.setInt(5, mes);
                    cs.setInt(6, consumo_agua);
                    cs.setInt(7, consumo_desague);
                    cs.setBigDecimal(8, consumo_area);
                    cs.setLong(9, num_inscripcion);
                    cs.setString(10, codUsuario);
                    cs.registerOutParameter(11, java.sql.Types.VARCHAR);
                    cs.setLong(12, numSolicitud);
                    cs.execute();
                    msj[0] = cs.getString(11);
                    cs.close();
                }
            });
            mensaje = msj[0];
            if (mensaje.indexOf("EXITO") > -1) {
                mensaje = mensaje.split("::")[1];
            } else {
                throw new ExceptionComercial(mensaje.split("::")[1]);
            }

        } catch (Exception ex) {
            throw ex;
        }
        return mensaje;
    }

    @Override
    public BigDecimal obtener_monto_nota_recibo_refacturado_by_volumen(DataSource datasource, Long num_inscripcion, int anio, int mes, int id_provincia, int id_distrito, int id_ciclo, int consumo_agua, int consumo_desague, BigDecimal consumo_area, String codUsuario) throws Exception {
        Connection cn = null;
        CallableStatement cs = null;
        String mensaje = null;
        BigDecimal montoNota = null;
        try {
            cn = datasource.getConnection();
            cs = cn.prepareCall("{ call sp_fa_obtener_monto_nota_por_refacturacion_recibo_volumen(?,?,?,?,?,?,?,?,?,?,?) }");
            cs.setInt(1, id_provincia);
            cs.setInt(2, id_distrito);
            cs.setInt(3, id_ciclo);
            cs.setInt(4, anio);
            cs.setInt(5, mes);
            cs.setInt(6, consumo_agua);
            cs.setInt(7, consumo_desague);
            cs.setBigDecimal(8, consumo_area);
            cs.setLong(9, num_inscripcion);
            cs.setString(10, codUsuario);
            cs.registerOutParameter(11, java.sql.Types.VARCHAR);
            cs.execute();
            mensaje = cs.getString(11);
            cs.close();
            if (mensaje.contains("EXITO")) {
                montoNota = new BigDecimal(mensaje.split("::")[1]);
                verlog.debug("========MONTO NOTA RECIBO REFACTURADO POR VOLUMEN " + montoNota);
            } else {
                throw new ExceptionComercial(mensaje.split("::")[1]);
            }
        } catch (Exception ex) {
            throw ex;
        } finally {
            if (cn != null && !cn.isClosed()) {
                cn.close();
            }
        }
        return montoNota;
    }

    @Override
    public List<fac_TableBeanBinding_Baja_Recibo_Facturacion> BajarReciboFacturacion(Session s, int anio, int mes, int id_provincia, int id_distrito, int id_ciclo, int idSector) {
        List<fac_TableBeanBinding_Baja_Recibo_Facturacion> lista = null;
        lista = s.createNamedQuery("fac_TableBeanBinding_Baja_Recibo_Facturacion.bajarRecibos").
                setParameter(0, anio).
                setParameter(1, mes).
                setParameter(2, id_provincia).
                setParameter(3, id_distrito).
                setParameter(4, id_ciclo).
                setParameter(5, idSector).
                list();
        return lista;
    }

    @Override
    public List<fac_TableBeanBinding_Baja_Recibo_Facturacion> BajarReciboFacturacionPeriodoSuministros(Session s, int anio, int mes, String suministros) {
        List<fac_TableBeanBinding_Baja_Recibo_Facturacion> lista = null;
        lista = s.createNamedQuery("fac_TableBeanBinding_Baja_Recibo_Facturacion.bajarRecibosPeriodoSuministro").
                setParameter(0, anio).
                setParameter(1, mes).
                setParameter(2, suministros).
                list();
        return lista;
    }
    
    @Override
    public List<fac_TableBeanBinding_Baja_Recibo_Facturacion_Cargos> BajarReciboFacturacionCargosPaginado(Session s, int anio, int mes, int id_provincia, int id_distrito, int id_ciclo, int idSector, long offset, int limit) {
        List<fac_TableBeanBinding_Baja_Recibo_Facturacion_Cargos> lista = null;
        lista = s.createNamedQuery("fac_TableBeanBinding_Baja_Recibo_Facturacion_Cargos.bajarCargos").
        		setParameter(0, anio).
                setParameter(1, mes).
                setParameter(2, id_provincia).
                setParameter(3, id_distrito).
                setParameter(4, id_ciclo).
                setParameter(5, idSector).
                setParameter(6, offset).
                setParameter(7, limit).
                list();
        return lista;
    }

    @Override
    public List<fac_TableBeanBinding_Baja_Recibo_Facturacion_Cargos> BajarReciboFacturacionCargosDirecto(Session s, int anio, int mes, int id_provincia, int id_distrito, int id_ciclo, int idSector) {
        List<fac_TableBeanBinding_Baja_Recibo_Facturacion_Cargos> lista = null;
        lista = s.createNamedQuery("fac_TableBeanBinding_Baja_Recibo_Facturacion_Cargos.bajarCargosDirecto").
        		setParameter(0, anio).
                setParameter(1, mes).
                setParameter(2, id_provincia).
                setParameter(3, id_distrito).
                setParameter(4, id_ciclo).
                setParameter(5, idSector).
                list();
        return lista;
    }

    @Override
    public List<fac_TableBeanBinding_Baja_Recibo_Facturacion_Cargos> BajarReciboFacturacionCargosPeriodoSuministrosPaginado(Session s, int anio, int mes, String suministros, long offset, int limit) {
        List<fac_TableBeanBinding_Baja_Recibo_Facturacion_Cargos> lista = null;
        lista = s.createNamedQuery("fac_TableBeanBinding_Baja_Recibo_Facturacion_Cargos.bajarCargosPeriodoSuministro").
        		setParameter(0, anio).
        		setParameter(1, mes).
        		setParameter(2, suministros).
        		setParameter(3, offset).
        		setParameter(4, limit).
                list();
        return lista;
    }

    @Override
    public Long BajarReciboFacturacionCargosCountPaginado(Session s, int anio, int mes, int id_provincia, int id_distrito, int id_ciclo, int idSector) {
        Long cantidadCargos = Long.parseLong(s.createNativeQuery("select *  from a_cmop_cantidad_recibos_cargos_sector(?,?,?,?,?,?)").
        		setParameter(0, anio).
        		setParameter(1, mes).
        		setParameter(2, id_provincia).
        		setParameter(3, id_distrito).
        		setParameter(4, id_ciclo).
        		setParameter(5, idSector).
                uniqueResult()
                .toString());
        return cantidadCargos;
    }

    @Override
    public Long BajarReciboFacturacionCargosPeriodoSuministrosCountPaginado(Session s, int anio, int mes, String suministros) {
        fac_TableBeanBinding_Baja_Recibo_ContadorCargos rpta = (fac_TableBeanBinding_Baja_Recibo_ContadorCargos) s.createNamedQuery("fac_TableBeanBinding_Baja_Recibo_Facturacion_Cargos_Contador.ContarCargosPeriodoSuministro").
        		setParameter(0, anio).
        		setParameter(1, mes).
        		setParameter(2, suministros).uniqueResult();
        return rpta.getContador().longValue();
    }

    @Override
    public List<fac_TableBeanBinding_Baja_Recibos_Datos1> BajarReciboDatos1(Session s, int anio, int mes, int id_provincia, int id_distrito, int id_ciclo, int idSector, long offset, int limit) {
        List<fac_TableBeanBinding_Baja_Recibos_Datos1> lista = null;
        lista = s.createNamedQuery("fac_TableBeanBinding_Baja_Recibos_Datos1.bajarDatos").
                setParameter(0, anio).
                setParameter(1, mes).
                setParameter(2, id_provincia).
                setParameter(3, id_distrito).
                setParameter(4, id_ciclo).
                setParameter(5, idSector).
                setParameter(6, offset).
                setParameter(7, limit).
                list();
        return lista;
    }

    @Override
    public List<fac_TableBeanBinding_Baja_Recibos_Datos1> BajarReciboDatos1Directo(Session s, int anio, int mes, int id_provincia, int id_distrito, int id_ciclo, int idSector) {
        List<fac_TableBeanBinding_Baja_Recibos_Datos1> lista = null;
        lista = s.createNamedQuery("fac_TableBeanBinding_Baja_Recibos_Datos1.bajarDatosDirecto").
                setParameter(0, anio).
                setParameter(1, mes).
                setParameter(2, id_provincia).
                setParameter(3, id_distrito).
                setParameter(4, id_ciclo).
                setParameter(5, idSector).
                list();
        return lista;
    }

    @Override
    public List<fac_TableBeanBinding_Baja_Recibos_Datos1> BajarReciboPeriodoSuministrosDatos1(Session s, int anio, int mes, String suministros, long offset, int limit) {
        List<fac_TableBeanBinding_Baja_Recibos_Datos1> lista = null;
        lista = s.createNamedQuery("fac_TableBeanBinding_Baja_Recibos_Datos1.bajarDatosPeriodoSuministro").
                setParameter(0, anio).
                setParameter(1, mes).
                setParameter(2, suministros).
                setParameter(3, offset).
                setParameter(4, limit).
                list();
        return lista;
    }

    @Override
    public List<pojo.fac_TableBeanBinding_Baja_Recibos_Datos2> BajarReciboDatos2(Session s, int anio, int mes, int id_provincia, int id_distrito, int id_ciclo, int idSector, long offset, int limit) {
        List<fac_TableBeanBinding_Baja_Recibos_Datos2> lista = null;
        lista = s.createNamedQuery("fac_TableBeanBinding_Baja_Recibos_Datos2.bajarDatos").
                setParameter(0, anio).
                setParameter(1, mes).
                setParameter(2, id_provincia).
                setParameter(3, id_distrito).
                setParameter(4, id_ciclo).
                setParameter(5, idSector).
                setParameter(6, offset).
                setParameter(7, limit).
                list();
        return lista;
    }

    @Override
    public List<pojo.fac_TableBeanBinding_Baja_Recibos_Datos2> BajarReciboDatos2Directo(Session s, int anio, int mes, int id_provincia, int id_distrito, int id_ciclo, int idSector) {
        List<fac_TableBeanBinding_Baja_Recibos_Datos2> lista = null;
        lista = s.createNamedQuery("fac_TableBeanBinding_Baja_Recibos_Datos2.bajarDatosDirecto").
                setParameter(0, anio).
                setParameter(1, mes).
                setParameter(2, id_provincia).
                setParameter(3, id_distrito).
                setParameter(4, id_ciclo).
                setParameter(5, idSector).
                list();
        return lista;
    }

    @Override
    public List<pojo.fac_TableBeanBinding_Baja_Recibos_Datos2> BajarReciboPeriodoSuministrosDatos2(Session s, int anio, int mes, String suministros, long offset, int limit) {
        List<fac_TableBeanBinding_Baja_Recibos_Datos2> lista = null;
        lista = s.createNamedQuery("fac_TableBeanBinding_Baja_Recibos_Datos2.bajarDatosPeriodoSuministro").
                setParameter(0, anio).
                setParameter(1, mes).
                setParameter(2, suministros).
                setParameter(3, offset).
                setParameter(4, limit).
                list();
        return lista;
    }

    @Override
    public List<pojo.fac_TableBeanBinding_Baja_Recibos_Datos3> BajarReciboDatos3(Session s, int anio, int mes, int id_provincia, int id_distrito, int id_ciclo, int idSector, long offset, int limit) {
        List<fac_TableBeanBinding_Baja_Recibos_Datos3> lista = null;
        lista = s.createNamedQuery("fac_TableBeanBinding_Baja_Recibos_Datos3.bajarDatos").
                setParameter(0, anio).
                setParameter(1, mes).
                setParameter(2, id_provincia).
                setParameter(3, id_distrito).
                setParameter(4, id_ciclo).
                setParameter(5, idSector).
                setParameter(6, offset).
                setParameter(7, limit).
                list();
        return lista;
    }

    @Override
    public List<pojo.fac_TableBeanBinding_Baja_Recibos_Datos3> BajarReciboDatos3Directo(Session s, int anio, int mes, int id_provincia, int id_distrito, int id_ciclo, int idSector) {
        List<fac_TableBeanBinding_Baja_Recibos_Datos3> lista = null;
        lista = s.createNamedQuery("fac_TableBeanBinding_Baja_Recibos_Datos3.bajarDatosDirecto").
                setParameter(0, anio).
                setParameter(1, mes).
                setParameter(2, id_provincia).
                setParameter(3, id_distrito).
                setParameter(4, id_ciclo).
                setParameter(5, idSector).
                list();
        return lista;
    }

    @Override
    public List<pojo.fac_TableBeanBinding_Baja_Recibos_Datos3> BajarReciboPeriodoSuministrosDatos3(Session s, int anio, int mes, String suministros, long offset, int limit) {
        List<fac_TableBeanBinding_Baja_Recibos_Datos3> lista = null;
        lista = s.createNamedQuery("fac_TableBeanBinding_Baja_Recibos_Datos3.bajarDatosPeriodoSuministro").
                setParameter(0, anio).
                setParameter(1, mes).
                setParameter(2, suministros).
                setParameter(3, offset).
                setParameter(4, limit).
                list();
        return lista;
    }

    @Override
    public List<pojo.fac_TableBeanBinding_Baja_Recibos_Datos4> BajarReciboDatos4(Session s, int anio, int mes, int id_provincia, int id_distrito, int id_ciclo, int idSector, long offset, int limit) {
        List<fac_TableBeanBinding_Baja_Recibos_Datos4> lista = null;
        lista = s.createNamedQuery("fac_TableBeanBinding_Baja_Recibos_Datos4.bajarDatos").
                setParameter(0, anio).
                setParameter(1, mes).
                setParameter(2, id_provincia).
                setParameter(3, id_distrito).
                setParameter(4, id_ciclo).
                setParameter(5, idSector).
                setParameter(6, offset).
                setParameter(7, limit).
                list();
        return lista;
    }

    @Override
    public List<pojo.fac_TableBeanBinding_Baja_Recibos_Datos4> BajarReciboDatos4Directo(Session s, int anio, int mes, int id_provincia, int id_distrito, int id_ciclo, int idSector) {
        List<fac_TableBeanBinding_Baja_Recibos_Datos4> lista = null;
        lista = s.createNamedQuery("fac_TableBeanBinding_Baja_Recibos_Datos4.bajarDatosDirecto").
                setParameter(0, anio).
                setParameter(1, mes).
                setParameter(2, id_provincia).
                setParameter(3, id_distrito).
                setParameter(4, id_ciclo).
                setParameter(5, idSector).
                list();
        return lista;
    }

    @Override
    public List<pojo.fac_TableBeanBinding_Baja_Recibos_Datos4> BajarReciboPeriodoSuministrosDatos4(Session s, int anio, int mes, String suministros, long offset, int limit) {
        List<fac_TableBeanBinding_Baja_Recibos_Datos4> lista = null;
        lista = s.createNamedQuery("fac_TableBeanBinding_Baja_Recibos_Datos4.bajarDatosPeriodoSuministro").
                setParameter(0, anio).
                setParameter(1, mes).
                setParameter(2, suministros).
                setParameter(3, offset).
                setParameter(4, limit).
                list();
        return lista;
    }

    @Override
    public Long BajarReciboDatos1Count(Session s, int anio, int mes, int id_provincia, int id_distrito, int id_ciclo, int idSector) {
        Long cantidad = 0L;
        Object rpta = s.createNativeQuery("select count(*) from a_cmop_baja_recibos_datos1_sector(?,?,?,?,?,?)").
                setParameter(0, anio).
                setParameter(1, mes).
                setParameter(2, id_provincia).
                setParameter(3, id_distrito).
                setParameter(4, id_ciclo).
                setParameter(5, idSector).
                uniqueResult();
        if (rpta != null) {
            cantidad = Long.parseLong(rpta.toString());
        }
        return cantidad;
    }

    @Override
    public Long BajarReciboPeriodoSuministrosDatos1Count(Session s, int anio, int mes, String suministros) {
        Long cantidad = 0L;
        Object rpta = s.createNativeQuery("select count(*) from a_cmop_baja_recibos_periodo_suministros_datos1(?,?,?)").
                setParameter(0, anio).
                setParameter(1, mes).
                setParameter(2, suministros).uniqueResult();
        if (rpta != null) {
            cantidad = Long.parseLong(rpta.toString());
        }
        return cantidad;
    }

    @Override
    public Long BajarReciboDatos2Count(Session s, int anio, int mes, int id_provincia, int id_distrito, int id_ciclo, int idSector) {
        Long cantidad = 0L;
        Object rpta = s.createNativeQuery("select count(*) from a_cmop_baja_recibos_datos2_sector(?,?,?,?,?,?)").
                setParameter(0, anio).
                setParameter(1, mes).
                setParameter(2, id_provincia).
                setParameter(3, id_distrito).
                setParameter(4, id_ciclo).
                setParameter(5, idSector).
                uniqueResult();
        if (rpta != null) {
            cantidad = Long.parseLong(rpta.toString());
        }
        return cantidad;
    }

    @Override
    public Long BajarReciboPeriodoSuministrosDatos2Count(Session s, int anio, int mes, String suministros) {
        Long cantidad = 0L;
        Object rpta = s.createNativeQuery("select count(*) from a_cmop_baja_recibos_periodo_suministros_datos2(?,?,?)").
                setParameter(0, anio).
                setParameter(1, mes).
                setParameter(2, suministros).uniqueResult();
        if (rpta != null) {
            cantidad = Long.parseLong(rpta.toString());
        }
        return cantidad;
    }

    @Override
    public Long BajarReciboDatos3Count(Session s, int anio, int mes, int id_provincia, int id_distrito, int id_ciclo, int idSector) {
        Long cantidadRecibosDatos3 = Long.parseLong(s.createNativeQuery("select *  from a_cmop_cantidad_recibos_datos3_sector(?,?,?,?,?,?)").
                setParameter(0, anio).
                setParameter(1, mes).
                setParameter(2, id_provincia).
                setParameter(3, id_distrito).
                setParameter(4, id_ciclo).
                setParameter(5, idSector).
                uniqueResult()
                .toString());
        return cantidadRecibosDatos3;
    }

    @Override
    public Long BajarReciboPeriodoSuministrosDatos3Count(Session s, int anio, int mes, String suministros) {
        Long cantidad = 0L;
        Object rpta = s.createNativeQuery("select count(*) from a_cmop_baja_recibos_periodo_suministros_datos3(?,?,?)").
                setParameter(0, anio).
                setParameter(1, mes).
                setParameter(2, suministros)
                .uniqueResult();
        
        if (rpta != null) {
            cantidad = Long.parseLong(rpta.toString());
        }
        return cantidad;

    }

    @Override
    public Long BajarReciboDatos4Count(Session s, int anio, int mes, int id_provincia, int id_distrito, int id_ciclo, int idSector) {
        Long cantidad = 0L;
        Object rpta = s.createNativeQuery("select count(*) from a_cmop_baja_recibos_datos4_sector(?,?,?,?,?,?)").
                setParameter(0, anio).
                setParameter(1, mes).
                setParameter(2, id_provincia).
                setParameter(3, id_distrito).
                setParameter(4, id_ciclo).
                setParameter(5, idSector).
                uniqueResult();
        if (rpta != null) {
            cantidad = Long.parseLong(rpta.toString());
        }
        return cantidad;
    }

    @Override
    public Long BajarReciboPeriodoSuministrosDatos4Count(Session s, int anio, int mes, String suministros) {
        Long cantidad = 0L;
        Object rpta = s.createNativeQuery("select count(*) from a_cmop_baja_recibos_periodo_suministros_datos4(?,?,?)").
                setParameter(0, anio).
                setParameter(1, mes).
                setParameter(2, suministros).uniqueResult();
        if (rpta != null) {
            cantidad = Long.parseLong(rpta.toString());
        }
        return cantidad;
    }

    @Override
    public List<pojo.fac_TableBeanBinding_Baja_Recibos_Grupos> BajarReciboGrupos(Session s, int id_provincia, int id_distrito) {
        List<fac_TableBeanBinding_Baja_Recibos_Grupos> lista = null;
        lista = s.createNamedQuery("fac_TableBeanBinding_Baja_Recibos_Grupos.bajarGrupos").
                list();
        return lista;
    }

    @Override
    public List<pojo.fac_TableBeanBinding_Baja_Recibos_Grupos> BajarReciboGrupos(Session s) {
        List<fac_TableBeanBinding_Baja_Recibos_Grupos> lista = null;
        lista = s.createNamedQuery("fac_TableBeanBinding_Baja_Recibos_Grupos.bajarGrupos").
                list();
        return lista;
    }

    @Override
    public List<pojo.fac_TableBeanBinding_Baja_Recibos_SectoresComerciales> BajarReciboSectoresComerciales(Session s, int id_provincia, int id_distrito, int idSector) {
        List<fac_TableBeanBinding_Baja_Recibos_SectoresComerciales> lista = null;
        lista = s.createNamedQuery("fac_TableBeanBinding_Baja_Recibos_SectoresComerciales.bajarSectoresComerciales").
                setParameter(0, id_provincia).
                setParameter(1, id_distrito).
                setParameter(2, idSector).
                list();
        return lista;
    }

    @Override
    public List<pojo.fac_TableBeanBinding_Baja_Recibos_SectoresComerciales> BajarReciboSectoresComerciales(Session s) {
        List<fac_TableBeanBinding_Baja_Recibos_SectoresComerciales> lista = null;
        lista = s.createNamedQuery("fac_TableBeanBinding_Baja_Recibos_SectoresComerciales.bajarSectoresComercialesTodos").list();
        return lista;
    }

    @Override
    public List<pojo.fac_TableBeanBinding_Baja_Recibos_RutasReparto> BajarReciboRutasReparto(Session s, int id_provincia, int id_distrito, int idSector) {
        List<fac_TableBeanBinding_Baja_Recibos_RutasReparto> lista = null;
        lista = s.createNamedQuery("fac_TableBeanBinding_Baja_Recibos_RutasReparto.bajarRutasReparto").
                setParameter(0, id_provincia).
                setParameter(1, id_distrito).
                setParameter(2, idSector).
                list();
        return lista;
    }

    @Override
    public List<pojo.fac_TableBeanBinding_Baja_Recibos_RutasReparto> BajarReciboRutasReparto(Session s) {
        List<fac_TableBeanBinding_Baja_Recibos_RutasReparto> lista = null;
        lista = s.createNamedQuery("fac_TableBeanBinding_Baja_Recibos_RutasReparto.bajarRutasRepartoTodas").list();
        return lista;
    }

    @Override
    public String generar_nota_recibo_refacturado_by_monto(Session session, final int tipoTablaConsultar, final int id_tipo_documento_pago, final Long id_corr_recibo, final String codUsuario, final Long idCorrMesesRefacturar) throws Exception {
        String mensaje = null;
        System.out.println("id_tipo_documento_pago="+id_tipo_documento_pago+" id_corr_recibo="+id_corr_recibo+" tipoTablaConsultar="+tipoTablaConsultar+" idCorrMesesRefacturar="+idCorrMesesRefacturar);
        final String[] msj = {null};
        try {
            session.doWork(new Work() {
                @Override
                public void execute(Connection cn) throws SQLException {
                    CallableStatement cs = cn.prepareCall("{ call sp_fa_generar_nota_por_refacturacion_recibo_monto(?,?,?,?,?,?) }");
                    cs.setInt(1, id_tipo_documento_pago);
                    cs.setLong(2, id_corr_recibo);
                    cs.setString(3, codUsuario);
                    cs.setInt(4, tipoTablaConsultar);
                    cs.setLong(5, idCorrMesesRefacturar);
                    cs.registerOutParameter(6, java.sql.Types.VARCHAR);
                    cs.execute();
                    msj[0] = cs.getString(6);
                    cs.close();
                }
            });
            mensaje = msj[0];
            if (mensaje.indexOf("EXITO") > -1) {
                mensaje = mensaje.split("::")[1];
            } else {
                throw new ExceptionComercial(mensaje.split("::")[1]);
            }
        } catch (Exception ex) {
            throw ex;
        }
        return mensaje;
    }

    @Override
    public String atenderReclamoConsumoAtribuibleUsuarioAnterior(Session session, final long numInscripcion, final String idUsuario, final int tipoDocumentoReclamo, final long numDocumentoReclamo, final String numRecibos) throws Exception {
        String mensaje = null;
        final String[] msj = {null};
        try {
            session.doWork(new Work() {
                @Override
                public void execute(Connection cn) throws SQLException {
                    CallableStatement cs = cn.prepareCall("{ call f_atender_reclamo_consumo_atribuible_usuario_anterior(?,?,?,?,?,?) }");
                    cs.setLong(1, numInscripcion);
                    cs.setString(2, idUsuario);
                    cs.setInt(3, tipoDocumentoReclamo);
                    cs.setLong(4, numDocumentoReclamo);
                    cs.setString(5, numRecibos);
                    cs.registerOutParameter(6, java.sql.Types.VARCHAR);
                    cs.execute();
                    msj[0] = cs.getString(6);
                    cs.close();
                }
            });
            mensaje = msj[0];
            if (mensaje.indexOf("EXITO") > -1) {
                mensaje = mensaje.split("::")[1];
            } else {
                throw new ExceptionComercial(mensaje.split("::")[1]);
            }
        } catch (Exception ex) {
            throw ex;
        }
        return mensaje;
    }

    @Override
    public boolean verificarFacturacionGenerada(Session s, int idProvincia, int idDistrito, int idCiclo, int idPeriodoAnio, int idPeriodoMes) throws Exception {
        boolean facturacionGenerada;
        facturacionGenerada = (Boolean) s.createNativeQuery("select count(*)>0 as generofacturacion from tb_recibo_facturacion as a inner join tb_suministro as s on a.num_inscripcion=s.num_inscripcion "
                + " where a.anio_facturacion  =? and  a.mes_facturacion=? and s.id_provincia=? and s.id_distrito=? and s.id_ciclo= ?")
                .setParameter(0, idPeriodoAnio)
                .setParameter(1, idPeriodoMes)
                .setParameter(2, idProvincia)
                .setParameter(3, idDistrito)
                .setParameter(4, idCiclo)
                .uniqueResult();
        return facturacionGenerada;
    }

    @Override
    public boolean verificarFacturacionGeneradaSuministro(Session s, int idPeriodoAnio, int idPeriodoMes, Long numSuministro) throws Exception {
        boolean facturacionGenerada;
        facturacionGenerada = (Boolean) s.createNativeQuery("select count(*)>0 as generofacturacion from tb_recibo_facturacion as a"
                + " where a.anio_facturacion  =? and  a.mes_facturacion=? and a.num_inscripcion= ?")
                .setParameter(0, idPeriodoAnio)
                .setParameter(1, idPeriodoMes)
                .setParameter(2, numSuministro)
                .uniqueResult();
        return facturacionGenerada;
    }

    @Override
    public List<fac_TableBeanBinding_Baja_Desague_Industrial_Facturado> bajarDesagueIndustrialFacturado(Session s, int anio, int mes, int id_provincia, int id_distrito, int id_ciclo, int idSector) {
        List<fac_TableBeanBinding_Baja_Desague_Industrial_Facturado> lista = null;
        lista = s.createNamedQuery("fac_TableBeanBinding_Baja_Desague_Industrial_Facturado.bajarDesagueIndustrialFacturado").
                setParameter(0, anio).
                setParameter(1, mes).
                setParameter(2, id_provincia).
                setParameter(3, id_distrito).
                setParameter(4, id_ciclo).
                setParameter(5, idSector).
                list();
        return lista;
    }

    @Override
    public List<fac_TableBeanBinding_Baja_Desague_Industrial_Facturado> bajarDesagueIndustrialFacturadoPeriodoSuministros(Session s, int anio, int mes, String suministros) {
        List<fac_TableBeanBinding_Baja_Desague_Industrial_Facturado> lista = null;
        lista = s.createNamedQuery("fac_TableBeanBinding_Baja_Desague_Industrial_Facturado.bajarDesagueIndustrialFacturadoPeriodoSuministro").
                setParameter(0, anio).
                setParameter(1, mes).
                setParameter(2, suministros).
                list();
        return lista;
    }

    @Override
    public void registrarComportamientoComercialEmitirNota(Session s, TbNota tbNota, Parametro parametro, Date now) { 
        TbComportamientoComercial comportamientoComercial = new TbComportamientoComercial();
        TbReciboColateral colateral = tbNota.getTbReciboColateral();
        TbReciboFacturacion facturacion = tbNota.getTbReciboFacturacion();
        String tipoRecibo = (colateral != null ? Parametro.IdTipoReciboT_COLATERAL.getDescripcion() : Parametro.IdTipoReciboT_FACTURACION.getDescripcion()) + " ";
        String codRecibo = colateral != null ? colateral.getReccolSerie() + "-" + colateral.getReccolCodigo() + "-" + colateral.getReccolVerificacion() : facturacion.getReccolSerie() + "-" + facturacion.getReccolCodigo() + "-" + facturacion.getReccolVerificacion();
        String periodo = colateral != null ? "" : " (" + String.format("%02d", facturacion.getMesFacturacion()) + "/" + String.valueOf(facturacion.getAnioFacturacion()).substring(2)+ ")";
        String esCancelado = (facturacion!=null)? (Parametro.getEstadoPagoRF(facturacion.getIdEstadoReciboT()).equals(Parametro.IdEstadoPagoRF_CANCELADO)?"CANCELADO ":""):"";
        comportamientoComercial.setDescripcion(parametro.getDescripcion() + " DE RECIBO " + tipoRecibo + esCancelado + codRecibo + periodo + " POR USUARIO " + tbNota.getIdUsuarioGeneracion() + " - " + servicioUsuario.getUsuario(tbNota.getIdUsuarioGeneracion()).getNombreCalculado());
        comportamientoComercial.setFechaProceso(now);
        comportamientoComercial.setIdTipoAnexo(parametro.getVal());
        comportamientoComercial.setIdUsuarioRegistro(servicioUsuario.getDniUsuario());
        comportamientoComercial.setNumAnexo(tbNota.getNotaSerie() + "-" + tbNota.getNotaCodigo() + "-" + tbNota.getNotaVerificacion());
        comportamientoComercial.setTbSuministro(new TbSuministro(tbNota.getNumInscripcion()));
        s.persist(comportamientoComercial);
        s.flush();
    }

    @Override
    public List<fac_TableBeanBinding_Baja_Caritas_Suministro> BajarReciboCaritasSuministro(Session s, int anio, int mes, int id_provincia, int id_distrito, int id_ciclo, int idSector, long offset, int limit) {
        List<fac_TableBeanBinding_Baja_Caritas_Suministro> lista = null;
        lista = s.createNamedQuery("fac_TableBeanBinding_Baja_Caritas_Suministro.bajarCaritasSuministroSector").
                setParameter(0, anio).
                setParameter(1, mes).
                setParameter(2, id_provincia).
                setParameter(3, id_distrito).
                setParameter(4, id_ciclo).
                setParameter(5, idSector).
                setParameter(6, offset).
                setParameter(7, limit).
                list();
        return lista;
    }

    @Override
    public List<fac_TableBeanBinding_Baja_Caritas_Suministro> BajarReciboCaritasSuministroDirecto(Session s, int anio, int mes, int id_provincia, int id_distrito, int id_ciclo, int idSector) {
        List<fac_TableBeanBinding_Baja_Caritas_Suministro> lista = null;
        lista = s.createNamedQuery("fac_TableBeanBinding_Baja_Caritas_Suministro.bajarCaritasSuministroDirecto").
                setParameter(0, anio).
                setParameter(1, mes).
                setParameter(2, id_provincia).
                setParameter(3, id_distrito).
                setParameter(4, id_ciclo).
                setParameter(5, idSector).
                list();
        return lista;
    }

    @Override
    public List<fac_TableBeanBinding_Baja_Caritas_Suministro> BajarReciboCaritasSuministroIndividual(Session s, int anio, int mes, String suministros) {
        List<fac_TableBeanBinding_Baja_Caritas_Suministro> lista;
        lista = s.createNamedQuery("fac_TableBeanBinding_Baja_Caritas_Suministro.bajarCaritasSuministroIndividual").
                setParameter(0, anio).
                setParameter(1, mes).
                setParameter(2, suministros).
                list();
        return lista;
    }
    
    @Override
    public String generacionFacturacionSuministro(Session s, final int anio, final int mes, final long num_inscripcion, final String usuario_responsable) throws Exception {
        Transaction tx = s.beginTransaction();
        TbPeriodo periodo = periodoFacadeLocal.buscarPeriodo(s, anio, mes, false);
        int consumo_redondeado = 0;
        final String[] cadenaGeneraVolumen = {null};
        Double num;
        Double exceso;
        Date fechaGeneracionConsumos = Calendar.getInstance().getTime();
        String mensajeGeneracion = "";
        //---------------------------Proc Negocio-----------------------------
        // 1.Dif Lect,2 Prom Cons,3.Cons Asignad,4.Consu Minimo,
        //--------------------------------------------------------
        try {
            tx.begin();
            verlog.debug("CARGANDO DATOS PREVIOS DE CONSUMOS");
            Query q = s.createNamedQuery("me_TableBeanBinding_Suministros_para_Consumos.getDataSuministroConMedicion")
                    .setParameter(0, num_inscripcion)
                    .setParameter(1, anio)
                    .setParameter(2, mes);
            List<me_TableBeanBinding_Suministros_para_Consumos> lista = q.list();
            int bloques = 0;
            verlog.debug("GENERANDO VOLÚMENES PROMEDIO AUTOMÁTICO");
            s.doWork(new Work() {
                @Override
                public void execute(Connection cn) throws SQLException {
                    CallableStatement cs = cn.prepareCall("{ call sp_med_actualizar_vol_promedio_suministro_especifico(?,?,?,?) }");
                    cs.setInt(1, anio);
                    cs.setInt(2, mes);
                    cs.setLong(3, num_inscripcion);
                    cs.registerOutParameter(4, java.sql.Types.VARCHAR);
                    cs.execute();
                    cadenaGeneraVolumen[0] = cs.getString(4);
                    cs.close();
                }
            });
            
            if (!cadenaGeneraVolumen[0].equalsIgnoreCase("EXITO")) {
                throw new Exception("ACTUALIZACION DE DURACION  DE VOLUMEN PROMEDIO ASIGNADO A SUMINISTROS: " + cadenaGeneraVolumen);
            }
            int cantidadUnidadesUsoAux = 1;
            int consumoRestante = 0;
            Long numInscripcionAnte = 0L;
            Long numInscripcionAEvaluar = 0L;
            BigDecimal miBigDecimal;
            verlog.info("EMPEZO LA GENERACION DE CONSUMOS");
            for (me_TableBeanBinding_Suministros_para_Consumos lectura : lista) {
                TbSuministro suministro = (TbSuministro) s.get(TbSuministro.class, lectura.getNum_inscrip());
                verlog.debug("suministro.getNumInscripcion(): "+suministro.getNumInscripcion());
                numInscripcionAEvaluar = suministro.getNumInscripcion();
                Integer cantidadUnidadesUsoDelsuministro = lectura.getCantidadUnidadesUsoSuministro();
                TbHistoricoConsumos tbConsumo = new TbHistoricoConsumos();
                switch (lectura.getId_origen_lect()) {
                    case 10: {
                        if(lectura.getLect_anterior()== null){ // NO TIENE LECTURA ANTERIOR........
                            tbConsumo.setIdOrigenConsumoT(Parametro.IdOrigenConsumo_Promedio.getVal());
                            tbConsumo.setConsumoAguaReal(lectura.getPromedio_con().setScale(0, BigDecimal.ROUND_HALF_UP).intValue());
                            tbConsumo.setIdPuntoQuiebre(28);
                        }else{
                            int dif_lecturas = lectura.getLect_actual() - lectura.getLect_anterior();
                            System.out.println("dif_lecturas: "+dif_lecturas);
                            if (dif_lecturas >= 0) {
                                if (lectura.getId_tipo_lectura() == Parametro.idTipoLectura_MEDICION_NORMAL.getInt() || lectura.getId_tipo_lectura() == Parametro.idTipoLectura_MEDICION_INICIAL.getInt()) {// ke tenga medicion normal o medicion inicial
                                    if (lectura.getId_servicio_generado() >= Parametro.IdTipoServicioT_AGUA_Y_DESAGUE.getInt() && lectura.getId_servicio_generado() <= Parametro.IdTipoServicioT_AGUA.getInt()) { // TIENE SERVICIO DE AGUA Y DESAGUE O SOLO AGUA
                                        if(lectura.getDias() == null){
                                            tbConsumo.setIdOrigenConsumoT(Parametro.IdOrigenConsumo_Promedio.getVal());
                                            tbConsumo.setConsumoAguaReal(lectura.getPromedio_con().setScale(0, BigDecimal.ROUND_HALF_UP).intValue());
                                            tbConsumo.setIdPuntoQuiebre(27);
                                        } else if (lectura.getDias() >= Parametro.idDiaLecturaMedidor_MINIMO.getInt() && lectura.getDias() <= Parametro.idDiaLecturaMedidor_MAXIMO.getInt()) {//Si Cumple los Nro de Dias establecidos por Norma 
                                            if (lectura.getId_medidor_act().equals(lectura.getId_medidor_ant())) {
                                                if (lectura.getNum_unid_uso() != null) {//tipos diferentes de multifamiliar
                                                    if (lectura.getSubcategoria() == Parametro.IdCategoria_DOMESTICA_I.getInt() || lectura.getSubcategoria() == Parametro.IdCategoria_DOMESTICA_II.getInt() || lectura.getSubcategoria() == Parametro.IdCategoria_SOCIAL.getInt()) {//Dom I,Dom II,Social
                                                        if (!lectura.getSuministroEsClaseResidencial()) {//SI LA CLASE DEL SUMINISTRO ES NO RESIDENCIAL A PESAR QUE LA CATEGORIA DE LA UNIDAD DE USO LO SEA NO SE APLICA GRADUALIDAD
                                                            tbConsumo.setIdOrigenConsumoT(Parametro.IdOrigenConsumo_DifLecturas.getVal());
                                                            tbConsumo.setConsumoAguaReal(dif_lecturas);
                                                            tbConsumo.setIdPuntoQuiebre(36);
                                                        } else if (!lectura.getFlag_gradualidad()) {
                                                            //Si  no cumple con Gradualidad
                                                            tbConsumo.setIdOrigenConsumoT(Parametro.IdOrigenConsumo_DifLecturas.getVal());
                                                            tbConsumo.setConsumoAguaReal(dif_lecturas);
                                                            tbConsumo.setIdPuntoQuiebre(1);
                                                        } else {//Aplica el Mes de Gradualidad 
                                                            switch (lectura.getMeses_instalacion()) {
                                                                case 0:
                                                                    if (dif_lecturas > lectura.getVol_asig()) {//cumple con la norma
                                                                        tbConsumo.setIdOrigenConsumoT(Parametro.IdOrigenConsumo_Asignado.getVal());
                                                                        tbConsumo.setConsumoAguaReal(lectura.getVol_asig());
                                                                        tbConsumo.setIdPuntoQuiebre(2);
                                                                    } else {
                                                                        tbConsumo.setIdOrigenConsumoT(Parametro.IdOrigenConsumo_DifLecturas.getVal());
                                                                        tbConsumo.setConsumoAguaReal(dif_lecturas);
                                                                        tbConsumo.setIdPuntoQuiebre(3);
                                                                    }
                                                                    tbConsumo.setFlagAplicoRegimenGradualidad(Boolean.TRUE);
                                                                    break;
                                                                case 1:
                                                                    if (dif_lecturas > lectura.getVol_asig()) {//cumple con la norma
                                                                        tbConsumo.setIdOrigenConsumoT(Parametro.IdOrigenConsumo_Asignado.getVal());
                                                                        tbConsumo.setConsumoAguaReal(lectura.getVol_asig());
                                                                        tbConsumo.setIdPuntoQuiebre(33);
                                                                    } else {
                                                                        tbConsumo.setIdOrigenConsumoT(Parametro.IdOrigenConsumo_DifLecturas.getVal());
                                                                        tbConsumo.setConsumoAguaReal(dif_lecturas);
                                                                        tbConsumo.setIdPuntoQuiebre(34);
                                                                    }
                                                                    tbConsumo.setFlagAplicoRegimenGradualidad(Boolean.TRUE);
                                                                    /*
                                                                    int consumoAsignadoYMedio = lectura.getVol_asig() + Math.round((float)lectura.getVol_asig()/2);
                                                                    if (dif_lecturas > consumoAsignadoYMedio) {//cumple con la norma
                                                                        tbConsumo.setIdOrigenConsumoT(Parametro.IdOrigenConsumo_Asignado.getVal());
                                                                        tbConsumo.setConsumoAguaReal(consumoAsignadoYMedio);
                                                                        tbConsumo.setIdPuntoQuiebre(33);
                                                                    } else {
                                                                        tbConsumo.setIdOrigenConsumoT(Parametro.IdOrigenConsumo_Gradualidad.getVal());
                                                                        tbConsumo.setConsumoAguaReal(dif_lecturas);
                                                                        tbConsumo.setIdPuntoQuiebre(34);
                                                                    }
                                                                    */
                                                                    break;
                                                                default:
                                                                    tbConsumo.setIdOrigenConsumoT(Parametro.IdOrigenConsumo_DifLecturas.getVal());
                                                                    tbConsumo.setConsumoAguaReal(dif_lecturas);
                                                                    tbConsumo.setIdPuntoQuiebre(4);
                                                                    break;
                                                            }
                                                        }
                                                    } else {//Categorias No Residenciales
                                                        tbConsumo.setIdOrigenConsumoT(Parametro.IdOrigenConsumo_DifLecturas.getVal());
                                                        tbConsumo.setConsumoAguaReal(dif_lecturas);
                                                        tbConsumo.setIdPuntoQuiebre(5);
                                                    }
                                                } else {
                                                    tbConsumo.setIdOrigenConsumoT(Parametro.IdOrigenConsumo_DifLecturas.getVal());
                                                    tbConsumo.setConsumoAguaReal(dif_lecturas);
                                                    tbConsumo.setIdPuntoQuiebre(6);

                                                }
                                                // VER SI LECTURA ANTERIOR TIENE IMPEDIMENTO
                                                if (lectura.getId_impedimento_mes_anterior() > -1) {
                                                    tbConsumo.setIdOrigenConsumoT(Parametro.IdOrigenConsumo_Promedio.getVal());
                                                    tbConsumo.setConsumoAguaReal(lectura.getPromedio_con().setScale(0, BigDecimal.ROUND_HALF_UP).intValue());
                                                    tbConsumo.setIdPuntoQuiebre(26);
                                                }

                                            } else { // MEDIDOR ACTUAL ES DIFERENTE AL ANTERIOR
                                                /* 
                                                 * En caso se diera el retiro y la instalacion de nuevo medidor de una mes a otro. y se hayan registrado por toma de lecturas cada una 
                                                 * de las lecturas de cada medidor y marcadas como lecturas finales.====>Se impondra como consumo el consumo promedio 
                                                 */
                                                //tbConsumo.setIdOrigenConsumoT(Parametro.IdOrigenConsumo_Promedio.getVal());
                                                //tbConsumo.setConsumoAguaReal(lectura.getPromedio_con().intValue());
                                                //agrege esto por ke en un caso de prueba , la instalacion inicial cumplia 
                                                Integer decision = Integer.parseInt(s.createNativeQuery("select f_med_gen_consumos_decision_por_dias_no_validos(?,?,?,?);")
                                                        .setParameter(0, lectura.getNum_inscrip())
                                                        .setParameter(1, lectura.getDias())
                                                        .setParameter(2, lectura.getId_medidor_act())
                                                        .setParameter(3, lectura.getId_medidor_ant())
                                                        .uniqueResult().toString());
                                                switch (decision) {
                                                    case 1: {
                                                        tbConsumo.setIdOrigenConsumoT(Parametro.IdOrigenConsumo_DifLecturas.getVal());
                                                        tbConsumo.setConsumoAguaReal(dif_lecturas);
                                                        tbConsumo.setIdPuntoQuiebre(7);
                                                    }
                                                    break;
                                                    case 2: {
                                                        tbConsumo.setIdOrigenConsumoT(Parametro.IdOrigenConsumo_Asignado.getVal());
                                                        tbConsumo.setConsumoAguaReal(lectura.getVol_asig());
                                                        tbConsumo.setIdPuntoQuiebre(8);
                                                    }
                                                    break;
                                                    case 3: {
                                                        tbConsumo.setIdOrigenConsumoT(Parametro.IdOrigenConsumo_Promedio.getVal());
                                                        tbConsumo.setConsumoAguaReal(lectura.getPromedio_con().setScale(0, BigDecimal.ROUND_HALF_UP).intValue());
                                                        tbConsumo.setIdPuntoQuiebre(9);
                                                    }
                                                    break;
                                                }
                                            }

                                            //abajo
                                        } else { // NO ESTA EN EL RANGO DE DIAS VALIDOS DE LECTURA
                                            /*
                                             * 1:si es usuario nuevo con medidor nuevo;el consumo es lo medido
                                             * 2:si ya es usuario y recien se le pone medidor y nunka a tenido medidor o ya tiene con mas de 12 meses con consumo igual a promedio , el consumo es igual al asignado ,
                                             * 3:Si  en caso no hayan pasado los 12 meses sin medidor (con Retiro Definitivo)el consumo es igual a promedio
                                             */

                                            if (lectura.getId_impedimento_mes_anterior() > -1) { // TIENE IMPEDIMENTO
                                                tbConsumo.setIdOrigenConsumoT(Parametro.IdOrigenConsumo_Promedio.getVal());
                                                tbConsumo.setConsumoAguaReal(lectura.getPromedio_con().setScale(0, BigDecimal.ROUND_HALF_UP).intValue());
                                                tbConsumo.setIdPuntoQuiebre(29);
                                            }else{
                                                Object o = s.createNativeQuery("select f_med_gen_consumos_decision_por_dias_no_validos(?,?,?,?);")
                                                    .setParameter(0, lectura.getNum_inscrip())
                                                    .setParameter(1, lectura.getDias())
                                                    .setParameter(2, lectura.getId_medidor_act())
                                                    .setParameter(3, lectura.getId_medidor_ant())
                                                    .uniqueResult();
                                                Integer decision = Integer.parseInt(o.toString());
                                                
                                                switch (decision) {
                                                    case 1: {
                                                        if (!lectura.getSuministroEsClaseResidencial()) {//SI LA CLASE DEL SUMINISTRO ES NO RESIDENCIAL A PESAR QUE LA CATEGORIA DE LA UNIDAD DE USO LO SEA NO SE APLICA GRADUALIDAD
                                                            tbConsumo.setIdOrigenConsumoT(Parametro.IdOrigenConsumo_DifLecturas.getVal());
                                                            tbConsumo.setConsumoAguaReal(dif_lecturas);
                                                            tbConsumo.setIdPuntoQuiebre(37);
                                                        } else if (!lectura.getFlag_gradualidad()) {
                                                            //Si  no cumple con Gradualidad
                                                            tbConsumo.setIdOrigenConsumoT(Parametro.IdOrigenConsumo_DifLecturas.getVal());
                                                            tbConsumo.setConsumoAguaReal(dif_lecturas);
                                                            tbConsumo.setIdPuntoQuiebre(10);
                                                        } else {//Aplica el Mes de Gradualidad
                                                            switch (lectura.getMeses_instalacion()) {
                                                                case 0:
                                                                    tbConsumo.setIdOrigenConsumoT(Parametro.IdOrigenConsumo_Asignado.getVal());
                                                                    tbConsumo.setConsumoAguaReal(lectura.getVol_asig());
                                                                    tbConsumo.setIdPuntoQuiebre(30);
                                                                    tbConsumo.setFlagAplicoRegimenGradualidad(Boolean.TRUE);
                                                                    break;
                                                                case 1:
                                                                    tbConsumo.setIdOrigenConsumoT(Parametro.IdOrigenConsumo_Asignado.getVal());
                                                                    tbConsumo.setConsumoAguaReal(lectura.getVol_asig());
                                                                    tbConsumo.setIdPuntoQuiebre(35);
                                                                    tbConsumo.setFlagAplicoRegimenGradualidad(Boolean.TRUE);
                                                                    /*
                                                                    int consumoAsignadoYMedio = lectura.getVol_asig() + Math.round((float)lectura.getVol_asig()/2);
                                                                    if (dif_lecturas > consumoAsignadoYMedio) {//cumple con la norma
                                                                        tbConsumo.setIdOrigenConsumoT(Parametro.IdOrigenConsumo_Asignado.getVal());
                                                                        tbConsumo.setConsumoAguaReal(consumoAsignadoYMedio);
                                                                        tbConsumo.setIdPuntoQuiebre(35);
                                                                    } else {
                                                                        tbConsumo.setIdOrigenConsumoT(Parametro.IdOrigenConsumo_Gradualidad.getVal());
                                                                        tbConsumo.setConsumoAguaReal(dif_lecturas);
                                                                        tbConsumo.setIdPuntoQuiebre(36);
                                                                    }
                                                                    */
                                                                    break;
                                                                default:
                                                                    tbConsumo.setIdOrigenConsumoT(Parametro.IdOrigenConsumo_DifLecturas.getVal());
                                                                    tbConsumo.setConsumoAguaReal(dif_lecturas);
                                                                    tbConsumo.setIdPuntoQuiebre(32);
                                                                    break;
                                                            }
                                                        }
                                                    }
                                                    break;
                                                    case 2: {
                                                        tbConsumo.setIdOrigenConsumoT(Parametro.IdOrigenConsumo_Asignado.getVal());
                                                        tbConsumo.setConsumoAguaReal(lectura.getVol_asig());
                                                        tbConsumo.setIdPuntoQuiebre(11);
                                                    }
                                                    break;
                                                    case 3: {
                                                        tbConsumo.setIdOrigenConsumoT(Parametro.IdOrigenConsumo_Promedio.getVal());
                                                        tbConsumo.setConsumoAguaReal(lectura.getPromedio_con().setScale(0, BigDecimal.ROUND_HALF_UP).intValue());
                                                        tbConsumo.setIdPuntoQuiebre(12);
                                                    }
                                                    break;
                                                }
                                            }
                                            
                                        }// FIN DE NO ESTA EN EL RANGO DE DIAS VALIDOS DE LECTURA
                                    }// FIN TIENE SERVICIO DE AGUA Y DESAGUE O SOLO AGUA
                                    if (lectura.getId_servicio_generado() == Parametro.IdTipoServicioT_DESAGUE.getInt()) {
                                        tbConsumo.setConsumoAguaFacturable(0);
                                        tbConsumo.setConsumoAguaDiferencial(0);
                                        tbConsumo.setConsumoAguaPorAreaComun(BigDecimal.ZERO);
                                        tbConsumo.setConsumoAguaReal(0);
                                        tbConsumo.setConsumoDesague(lectura.getConsumo_solo_desague());
                                        tbConsumo.setIdOrigenConsumoT(Parametro.IdOrigenConsumo_Asignado.getVal());
                                        tbConsumo.setIdPuntoQuiebre(13);

                                    }
                                    /* if (lectura.getId_servicio_generado() == 2) {
                                    tbConsumo.setConsumoDesague(0);
                                    }*/
                                    if (lectura.getNum_inspeccion() != null) {//SI lectura fue enviada a inspeccion.
                                        if (lectura.getFlag_insp_ejecutada()) {
                                            if (lectura.getFlag_exite_fugas()) {
                                                tbConsumo.setIdOrigenConsumoT(Parametro.IdOrigenConsumo_DifLecturas.getVal());
                                                tbConsumo.setConsumoAguaReal(lectura.getLect_actual() - lectura.getLect_anterior());
                                                tbConsumo.setIdPuntoQuiebre(14);
                                            } else {
                                                tbConsumo.setIdOrigenConsumoT(Parametro.IdOrigenConsumo_Promedio.getVal());
                                                tbConsumo.setConsumoAguaReal(lectura.getPromedio_con().setScale(0, BigDecimal.ROUND_HALF_UP).intValue());
                                                tbConsumo.setIdPuntoQuiebre(15);
                                            }

                                        } else {
                                            if (lectura.getFlag_eps_culpable()) {
                                                tbConsumo.setIdOrigenConsumoT(Parametro.IdOrigenConsumo_Promedio.getVal());
                                                tbConsumo.setConsumoAguaReal(lectura.getPromedio_con().setScale(0, BigDecimal.ROUND_HALF_UP).intValue());
                                                tbConsumo.setIdPuntoQuiebre(16);
                                            } else {
                                                tbConsumo.setIdOrigenConsumoT(Parametro.IdOrigenConsumo_DifLecturas.getVal());
                                                tbConsumo.setConsumoAguaReal(lectura.getLect_actual() - lectura.getLect_anterior());
                                                tbConsumo.setIdPuntoQuiebre(17);
                                            }
                                        }

                                    }

                                } else { // NO ES MEDICION INICIAL O NORMAL
                                    Integer nro_meses_con_impedimento = Integer.parseInt(
                                		s.createNativeQuery("select f_med_gen_consumos_nro_meses_con_impedimento(?,?,?)")
                                		.setParameter(0, lectura.getNum_inscrip())
                                		.setParameter(1, anio)
                                		.setParameter(2, mes)
                                		.uniqueResult()
                                		.toString());
                                    if (nro_meses_con_impedimento > 12) {
                                        tbConsumo.setIdOrigenConsumoT(Parametro.IdOrigenConsumo_Promedio.getVal());
                                        tbConsumo.setConsumoAguaReal(lectura.getPromedio_con().setScale(0, BigDecimal.ROUND_HALF_UP).intValue());// ya no se divide entre 2:  setScale(0, BigDecimal.ROUND_HALF_UP).intValue()/ 2); el volumen promedio ya viene dividido entre 2 si fuera el caso.
                                        tbConsumo.setIdPuntoQuiebre(18);
                                    } else {
                                        tbConsumo.setIdOrigenConsumoT(Parametro.IdOrigenConsumo_Promedio.getVal());
                                        tbConsumo.setConsumoAguaReal(lectura.getPromedio_con().setScale(0, BigDecimal.ROUND_HALF_UP).intValue());
                                        tbConsumo.setIdPuntoQuiebre(19);
                                    }

                                    if (lectura.getId_impedimento_mes_anterior() > -1) {//Supuestamente deberia mandarme una notificacion a la Service
                                        verlog.debug("***ALERTA***:para Nro_Inscripcion" + lectura.getNum_inscrip());
                                        tbConsumo.setIdPuntoQuiebre(20);
                                    }

                                }
                            } else { // DIFERENCIA DE LECTURAS < 0
                                tbConsumo.setIdOrigenConsumoT(Parametro.IdOrigenConsumo_Promedio.getVal());
                                tbConsumo.setConsumoAguaReal(lectura.getPromedio_con().setScale(0, BigDecimal.ROUND_HALF_UP).intValue());
                                tbConsumo.setIdPuntoQuiebre(21);
                            }
                        }
                        
                    }
                    break;
                    case 20: {
                    }
                    break;
                    case 30: {
                    }
                    break;
                    case 40: {
                    }
                    break;
                    case 50: {
                    }
                    break;
                    case 60: {
                    }
                    break;

                }

//--------- 
                if(tbConsumo.getConsumoAguaReal() > -1){
                    System.out.println("Suministro: "+lectura.getNum_inscrip()+"****tbConsumo.getIdOrigenConsumoT()-tbConsumo.getIdPuntoQuiebre(): "+tbConsumo.getIdOrigenConsumoT()+"-"+tbConsumo.getIdPuntoQuiebre());
                    if(tbConsumo.getIdOrigenConsumoT().equals(Parametro.IdOrigenConsumo_Promedio.getVal())){
                        tbConsumo.setIdTipoVolumenPromedioT(suministro.getIdTipoVolumenPromedioT());
                    }
                }else if(tbConsumo.getIdOrigenConsumoT().equals(Parametro.IdOrigenConsumo_Promedio.getVal())){//-1 se daria ke el consumo es el promedio;pero no tiene promedio
                    if (lectura.getId_tipo_suministro() != Parametro.IdTipoSuministroT_MULTIFAMILIAR_PRINCIPAL.getInt() && lectura.getId_tipo_suministro() != Parametro.IdTipoSuministroT_MULTIFAMILIAR_AREA_COMUN.getInt()) {//SUMINISTROS UNIFAMILIARES O MULTIFAMILIAR SECUNDARIO
                        tbConsumo.setConsumoAguaReal(lectura.getVol_asig());
                        tbConsumo.setIdOrigenConsumoT(Parametro.IdOrigenConsumo_Asignado.getVal());
                        tbConsumo.setIdPuntoQuiebre(tbConsumo.getIdPuntoQuiebre() * 10);
                    }
                    
                }
                
                if (lectura.getId_tipo_suministro() != Parametro.IdTipoSuministroT_MULTIFAMILIAR_PRINCIPAL.getInt() && lectura.getId_tipo_suministro() != Parametro.IdTipoSuministroT_MULTIFAMILIAR_AREA_COMUN.getInt()) {//SUMINISTROS UNIFAMILIARES O MULTIFAMILIAR SECUNDARIO

                    if (suministro.getVolumenPendiente() > 0) {
                        tbConsumo.setConsumoAguaReal(tbConsumo.getConsumoAguaReal() - suministro.getVolumenPendiente());
                    }

                    if(tbConsumo.getIdOrigenConsumoT().equals(Parametro.IdOrigenConsumo_Asignado.getVal())){ // NO SE CONSIDERA PRORRATEO DE LA UNIDAD DE USO, TIENE QUE SER EL 100%
                        double prorrateoTotal = 100.0;
                        if(lectura.getId_tipo_suministro() == Parametro.IdTipoSuministroT_UNIFAMILIAR.getInt()){
                            prorrateoTotal = lectura.getProrrateo();
                        }
                        num = ((double)tbConsumo.getConsumoAguaReal()*prorrateoTotal)/ 100;
                        miBigDecimal = new BigDecimal(num);
                        consumo_redondeado = miBigDecimal.setScale(0, BigDecimal.ROUND_HALF_UP).intValue();
//                        exceso = (((double)tbConsumo.getConsumoAguaReal()*prorrateoTotal) * 100 / 100) % 100;
                        if(!numInscripcionAnte.equals(numInscripcionAEvaluar)){
                            cantidadUnidadesUsoAux = 1;
                        }
                    }else{
                        num = tbConsumo.getConsumoAguaReal() * lectura.getProrrateo() / 100;
                        miBigDecimal = new BigDecimal(num);
                        consumo_redondeado = miBigDecimal.setScale(0, BigDecimal.ROUND_HALF_UP).intValue();
                        if(!numInscripcionAnte.equals(numInscripcionAEvaluar)){//SON DIFERENTES SUMINISTRO ANTERIOR CON SUMINISTRO A EVALUAR
                            consumoRestante = tbConsumo.getConsumoAguaReal();
                            cantidadUnidadesUsoAux = 1;
                        }else{
                            if(consumoRestante >= 0){
                                if(cantidadUnidadesUsoAux == cantidadUnidadesUsoDelsuministro){//ULTIMA UNIDAD DE USO DEL SUMINISTRO A EVALUAR
                                    consumo_redondeado = consumoRestante;
                                }else{
                                    if(consumoRestante < consumo_redondeado){
                                        consumo_redondeado = consumoRestante;
                                    }
                                }
                            }
                        }
//                        exceso = (tbConsumo.getConsumoAguaReal() * lectura.getProrrateo() * 100 / 100) % 100;
                    }
                    
//                    if (exceso >= 50) {
//                        consumo_redondeado = consumo_redondeado + 1;
//                    }

                    if (suministro.getVolumenPendiente() > 0) {
                        if (num < 0) {
                            suministro.setVolumenPendiente(-tbConsumo.getConsumoAguaReal());
                            tbConsumo.setConsumoAguaReal(consumo_redondeado);
                            tbConsumo.setConsumoAguaFacturable(0);
                            tbConsumo.setConsumoAguaDiferencial(-tbConsumo.getConsumoAguaReal());
                            tbConsumo.setConsumoDesague(0);



                        } else {
                            suministro.setVolumenPendiente(0);
                            tbConsumo.setConsumoAguaReal(consumo_redondeado);
                            tbConsumo.setConsumoAguaFacturable(tbConsumo.getConsumoAguaReal());
                            tbConsumo.setConsumoAguaDiferencial(tbConsumo.getConsumoAguaFacturable() - tbConsumo.getConsumoAguaReal());
                            if (lectura.getId_servicio_generado() == Parametro.IdTipoServicioT_AGUA_Y_DESAGUE.getInt()) {
                                tbConsumo.setConsumoDesague(tbConsumo.getConsumoAguaReal());
                            }
                        }
                        s.merge(suministro);
                        tbConsumo.setIdOrigenConsumoT(Parametro.IdOrigenConsumo_Dif_Lect_Dev.getVal());
                        tbConsumo.setIdPuntoQuiebre(23);

                    } else {

                        tbConsumo.setConsumoAguaReal(consumo_redondeado);
                        tbConsumo.setConsumoAguaFacturable(tbConsumo.getConsumoAguaReal());
                        tbConsumo.setConsumoAguaDiferencial(tbConsumo.getConsumoAguaFacturable() - tbConsumo.getConsumoAguaReal());
                        if (lectura.getId_servicio_generado() == Parametro.IdTipoServicioT_AGUA_Y_DESAGUE.getInt()) {
                            tbConsumo.setConsumoDesague(tbConsumo.getConsumoAguaReal());
                        }
                    }

                    tbConsumo.setConsumoAguaPorAreaComun(BigDecimal.ZERO);
                    tbConsumo.setConsumoAguaPorAreaComunFlag(Boolean.FALSE);
                    tbConsumo.setLecturaActual(lectura.getLect_actual().longValue());
                    tbConsumo.setLecturaAnterior(lectura.getLect_anterior().longValue());
                    tbConsumo.setNumHistoricoLecturaAnterior(lectura.getNum_hist_lect_ant());



                    tbConsumo.setFlagAnulado(Boolean.FALSE);

                    tbConsumo.setIdServicioConsumoGeneradoT("" + lectura.getId_servicio_generado());
                    tbConsumo.setIdServicioContratadoT("" + lectura.getId_servicio_contratado());
                    if (lectura.getNum_hist_lect() > -1) {
                        tbConsumo.setTbHistoricoLecturas(new TbHistoricoLecturas(lectura.getNum_hist_lect()));
                    }
                    tbConsumo.setTbPeriodo(periodo);
                    tbConsumo.setTbSuministro(new TbSuministro(lectura.getNum_inscrip()));
                    tbConsumo.setTbUnidadUso(new TbUnidadUso(lectura.getNum_unid_uso()));
                    tbConsumo.setUnidadUsoSubcategoria("" + lectura.getSubcategoria());
                    BigDecimal prorrateoBigDecimal = new BigDecimal(String.valueOf(lectura.getProrrateo()));
                    tbConsumo.setProrrateoUu(prorrateoBigDecimal.setScale(2, BigDecimal.ROUND_HALF_UP));
                    if (tbConsumo.getIdOrigenConsumoT() == null) {
                        tbConsumo.setIdOrigenConsumoT(Parametro.IdOrigenConsumo_SIN_CONSUMO.getVal()); // "-1");
                    }
                    tbConsumo.setFechaGeneracion(fechaGeneracionConsumos);
                    s.persist(tbConsumo);

                }
                bloques++;
                //VARIABLES DE AYUDA PARA CONSUMO RESTANTE, GUARDAR SUMINISTRO EVALUADO Y CANTIDAD UNIDADES DE USO AUX
                consumoRestante = consumoRestante - consumo_redondeado;
                numInscripcionAnte = numInscripcionAEvaluar;
                cantidadUnidadesUsoAux ++;
            }//********************************FIN FOR**************************
            if(bloques>0){
                s.flush();
                s.clear();
                tx.commit();
                tx.begin();
            }
            final String[] msj =  {null};
            s.doWork(new Work() {
                @Override
                public void execute(Connection cn) throws SQLException {
                    verlog.info("antes *********call sp_med_gene_consu_suministro_sin_medicion");
                    CallableStatement cs = cn.prepareCall("{ call sp_med_gene_consu_suministro_sin_medicion(?,?,?)}");
                    cs.setInt(1, anio);
                    cs.setInt(2, mes);
                    cs.setLong(3, num_inscripcion);
                    cs.execute();
                    cs.close();
                    
                    verlog.info("antes *********call sp_fa_generar_telefacturacion_suministro_especifico");
                    cs = cn.prepareCall("{ call sp_fa_generar_telefacturacion_suministro_especifico(?,?,?,?,?)}");
                    cs.setInt(1, anio);
                    cs.setInt(2, mes);
                    cs.setLong(3, num_inscripcion);
                    cs.setString(4, usuario_responsable);
                    cs.registerOutParameter(5, java.sql.Types.VARCHAR);
                    cs.execute();
                    msj[0] = cs.getString(5);
                    cs.close();
                }
            });
            
            s.flush();
            s.clear();
            tx.commit();
            mensajeGeneracion = msj[0];
            verlog.info("FIN generacionFacturacionSuministro");
            
        } catch (Exception e) {
            verlog.warn("EXCEPCTION", e);
            if (tx != null) {
                tx.rollback();
            }
            s.close();
            throw e;
        }
        return mensajeGeneracion;
    }
    
    @Override
    public List<fac_TableBeanBinding_Baja_Recibo_Facturacion> BajarReciboFacturacionEspecialPeriodoSuministros(Session s, int anio, int mes, String suministros) {
        List<fac_TableBeanBinding_Baja_Recibo_Facturacion> lista = null;
        lista = s.createNamedQuery("fac_TableBeanBinding_Baja_Recibo_Facturacion.bajarRecibosEspecialPeriodoSuministro").
                setParameter(0, anio).
                setParameter(1, mes).
                setParameter(2, suministros).
                list();
        return lista;
    }
    
    @Override
    public List<fac_TableBeanBinding_Baja_Recibo_Facturacion_Cargos> BajarReciboFacturacionEspecialCargosPeriodoSuministrosPaginado(Session s, int anio, int mes, String suministros, long offset, int limit) {
        List<fac_TableBeanBinding_Baja_Recibo_Facturacion_Cargos> lista = null;
        lista = s.createNamedQuery("fac_TableBeanBinding_Baja_Recibo_Facturacion_Cargos.bajarCargosPeriodoSuministroEspecial").
                setParameter(0, anio).
                setParameter(1, mes).
                setParameter(2, suministros).
                setParameter(3, offset).
                setParameter(4, limit).
                list();
        return lista;
    }
    
    @Override
    public List<fac_TableBeanBinding_Baja_Recibos_Datos1> BajarReciboEspecialPeriodoSuministrosDatos1(Session s, int anio, int mes, String suministros, long offset, int limit) {
        List<fac_TableBeanBinding_Baja_Recibos_Datos1> lista = null;
        lista = s.createNamedQuery("fac_TableBeanBinding_Baja_Recibos_Datos1.bajarDatosPeriodoSuministroEspecial").
                setParameter(0, anio).
                setParameter(1, mes).
                setParameter(2, suministros).
                setParameter(3, offset).
                setParameter(4, limit).
                list();
        return lista;
    }
    
    @Override
    public List<pojo.fac_TableBeanBinding_Baja_Recibos_Datos2> BajarReciboEspecialPeriodoSuministrosDatos2(Session s, int anio, int mes, String suministros, long offset, int limit) {
        List<fac_TableBeanBinding_Baja_Recibos_Datos2> lista = null;
        lista = s.createNamedQuery("fac_TableBeanBinding_Baja_Recibos_Datos2.bajarDatosPeriodoSuministroEspecial").
                setParameter(0, anio).
                setParameter(1, mes).
                setParameter(2, suministros).
                setParameter(3, offset).
                setParameter(4, limit).
                list();
        return lista;
    }
    
    @Override
    public List<pojo.fac_TableBeanBinding_Baja_Recibos_Datos3> BajarReciboEspecialPeriodoSuministrosDatos3(Session s, int anio, int mes, String suministros, long offset, int limit) {
        List<fac_TableBeanBinding_Baja_Recibos_Datos3> lista = null;
        lista = s.createNamedQuery("fac_TableBeanBinding_Baja_Recibos_Datos3.bajarDatosPeriodoSuministroEspecial").
                setParameter(0, anio).
                setParameter(1, mes).
                setParameter(2, suministros).
                setParameter(3, offset).
                setParameter(4, limit).
                list();
        return lista;
    }
    
    @Override
    public List<pojo.fac_TableBeanBinding_Baja_Recibos_Datos4> BajarReciboEspecialPeriodoSuministrosDatos4(Session s, int anio, int mes, String suministros, long offset, int limit) {
        List<fac_TableBeanBinding_Baja_Recibos_Datos4> lista = null;
        lista = s.createNamedQuery("fac_TableBeanBinding_Baja_Recibos_Datos4.bajarDatosPeriodoSuministroEspecial").
                setParameter(0, anio).
                setParameter(1, mes).
                setParameter(2, suministros).
                setParameter(3, offset).
                setParameter(4, limit).
                list();
        return lista;
    }
    
    @Override
    public List<fac_TableBeanBinding_Baja_QR_Visa_Suministro> BajarReciboQRVisaSuministro(Session s, int anio, int mes, int id_provincia, int id_distrito, int id_ciclo, int idSector, long offset, int limit) {
        List<fac_TableBeanBinding_Baja_QR_Visa_Suministro> lista;
        lista = s.createNamedQuery("fac_TableBeanBinding_Baja_QR_Visa_Suministro.bajarQRVisaSuministroSector").
                setParameter(0, anio).
                setParameter(1, mes).
                setParameter(2, id_provincia).
                setParameter(3, id_distrito).
                setParameter(4, id_ciclo).
                setParameter(5, idSector).
                setParameter(6, offset).
                setParameter(7, limit).
                list();
        return lista;
    }
    
    @Override
    public List<fac_TableBeanBinding_Baja_QR_Visa_Suministro> BajarReciboQRVisaSuministroDirecto(Session s, int anio, int mes, int id_provincia, int id_distrito, int id_ciclo, int idSector) {
        List<fac_TableBeanBinding_Baja_QR_Visa_Suministro> lista;
        lista = s.createNamedQuery("fac_TableBeanBinding_Baja_QR_Visa_Suministro.bajarQRVisaSuministroDirecto").
                setParameter(0, anio).
                setParameter(1, mes).
                setParameter(2, id_provincia).
                setParameter(3, id_distrito).
                setParameter(4, id_ciclo).
                setParameter(5, idSector).
                list();
        return lista;
    }
    
    @Override
    public List<fac_TableBeanBinding_Baja_QR_Visa_Suministro> BajarReciboQRVisaSuministroIndividual(Session s, int anio, int mes, String suministros) {
        List<fac_TableBeanBinding_Baja_QR_Visa_Suministro> lista;
        lista = s.createNamedQuery("fac_TableBeanBinding_Baja_QR_Visa_Suministro.bajarQRVisaSuministroIndividual").
                setParameter(0, anio).
                setParameter(1, mes).
                setParameter(2, suministros).
                list();
        return lista;
    }
    
    public void derivarSolicitudDevolucionPagoATesoreria(Session s, TbNota tbNotaDevolucion, Date now) {
        TbSolicitudServicio tbSolicitudServicio = (TbSolicitudServicio) s.get(TbSolicitudServicio.class, tbNotaDevolucion.getNumSolicitud());
        TbSeguimientoSolicitudServicio tbSeguimientoSolicitudServicioUltimo = administrarSolicitudesDAOLocal.buscarUltimoSeguimientoSolicitudServicio(s, tbSolicitudServicio.getNumSolicitud());
        TbSeguimientoSolicitudServicio tbSeguimientoSolicitudServicio = new TbSeguimientoSolicitudServicio();
        tbSeguimientoSolicitudServicio.setTbSolicitudServicio(tbSolicitudServicio);
        tbSeguimientoSolicitudServicio.setFechaTareaRealizada(now);
        tbSeguimientoSolicitudServicio.setIdAreaActualT(tbSeguimientoSolicitudServicioUltimo.getIdAreaSiguienteT());
        tbSeguimientoSolicitudServicio.setTareaAreaActual("SE EMITIÓ UNA NOTA DE " + Parametro.getTipoNota(tbNotaDevolucion.getIdTipoNota()).getDescripcion() + " POR EL MONTO DE " + tbNotaDevolucion.getTotalNota());
        tbSeguimientoSolicitudServicio.setIdAreaSiguienteT(Parametro.IdArea_TESORERIA.getVal());
        tbSeguimientoSolicitudServicio.setTareaAreaSiguiente("SEGUIR CON EL PROCESO. (DERIVACIÓN AUTOMÁTICA)");
        tbSeguimientoSolicitudServicio.setFechaSeguimiento(now);
        tbSeguimientoSolicitudServicio.setIdUsuario(Parametro.idUsuarioSistema_USUARIO_SISTEMA_1.getVal());
        s.persist(tbSeguimientoSolicitudServicio);
        s.flush();
        tbSolicitudServicio.setNumSeguimientoUlt(tbSeguimientoSolicitudServicio.getNumSeguimiento());
        tbSolicitudServicio.setFechaSeguimientoUlt(now);
        s.merge(tbSolicitudServicio);
        s.flush();
    }
    
    @Override
    public String generarSimulacionFacturacion(DataSource ds, int anio, int mes, int id_provincia, int id_distrito) throws Exception {
        Connection cn = null;
        CallableStatement cs = null;
        String salida = "";
        try {
            cn = ds.getConnection();
            cs = cn.prepareCall("{ call sp_fa_generar_simulacion_facturacion(?,?,?,?,?) }");
            cs.setInt(1, id_provincia);
            cs.setInt(2, id_distrito);
            cs.setInt(3, anio);
            cs.setInt(4, mes);
            cs.registerOutParameter(5, java.sql.Types.VARCHAR);
            cs.execute();
            salida = cs.getString(5);
        } catch (Exception ex) {
            throw new Exception(ex);
        } finally {
            if (cs != null && !cs.isClosed()) {
                cs.close();
            }
            if (cn != null && !cn.isClosed()) {
                cn.close();
            }
        }
        String resultado[] = salida.split(":");
        if (resultado[0].equalsIgnoreCase("EXITO")) {
            salida = resultado[1];
        } else {
            throw new Exception(resultado[1]);
        }

        return salida;
    }
    
    @Override
    public String generarNotaCreditoPorNotaDebitoProrrateo(Session session, final Long num_inscripcion, final int anio, final int mes, final int id_provincia, final int id_distrito, final int id_ciclo, final int consumo_agua, final int consumo_desague, final BigDecimal consumo_area, final String codUsuario, final Long numSolicitud) throws Exception {
        String mensaje = null;
        final String[] msj = {null};
        try {
            session.doWork(new Work() {
                @Override
                public void execute(Connection cn) throws SQLException {
                    CallableStatement cs = cn.prepareCall("{ call sp_fa_generar_nota_credito_por_nota_debito_prorrateo_du(?,?,?,?,?,?,?,?,?,?,?,?) }");
                    cs.setInt(1, id_provincia);
                    cs.setInt(2, id_distrito);
                    cs.setInt(3, id_ciclo);
                    cs.setInt(4, anio);
                    cs.setInt(5, mes);
                    cs.setInt(6, consumo_agua);
                    cs.setInt(7, consumo_desague);
                    cs.setBigDecimal(8, consumo_area);
                    cs.setLong(9, num_inscripcion);
                    cs.setString(10, codUsuario);
                    cs.setLong(11, numSolicitud);
                    cs.registerOutParameter(12, java.sql.Types.VARCHAR);
                    cs.execute();
                    msj[0] = cs.getString(12);
                    cs.close();
                }
            });
            mensaje = msj[0];
            if (mensaje.indexOf("EXITO") > -1) {
                mensaje = mensaje.split("::")[1];
            } else {
                throw new ExceptionComercial(mensaje.split("::")[1]);
            }

        } catch (Exception ex) {
            throw ex;
        }
        return mensaje;
    }
}
