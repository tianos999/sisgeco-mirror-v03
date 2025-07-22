package comercial.dao.entity;

import comercial.entity.TbCheque;
import comercial.entity.TbCuentaCorrienteDetalle;
import comercial.entity.TbNotaCobranza;
import comercial.entity.TbRecaudacionDiaria;
import comercial.entity.TbSuministro;
import comercial.entity.TbTipoPagoRecibo;
import comercial.helper.Parametro;
import contabilidad.entity.TbAsientosContables;
import java.math.BigDecimal;
import java.util.Calendar;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import net.sf.json.JSONObject;
import org.hibernate.HibernateException;
import org.hibernate.query.Query;
import org.hibernate.Session;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import pojo.CuentaCorrienteDetalle;
import pojo.NotaCobranza;
import pojo.RecaudacionDiaria;
import servicio.ServicioParametros;

/**
 *
 * @author jacostap
 */
@Repository
public class TbNotaCobranzaFacade extends AbstractFacade<TbNotaCobranza> implements TbNotaCobranzaFacadeLocal {

    private static Logger verlog = LoggerFactory.getLogger(TbNotaCobranzaFacade.class);
    
    @Autowired
    private ServicioParametros servicioParametros;
    
    public TbNotaCobranzaFacade() {
        super(TbNotaCobranza.class);
    }

    @Override
    public Map<String, Object> registrarNotaCobranza(Session s, NotaCobranza notaCobranza, CuentaCorrienteDetalle cuentaCorrienteDetalle) {

        Map<String, Object> hm = new HashMap<String, Object>();

        Date fecha = Calendar.getInstance().getTime();
        //Add TbNotaCobranza
        TbNotaCobranza tbNotaCobranza;
        JSONObject jsonoNC = JSONObject.fromObject(notaCobranza);
        tbNotaCobranza = (TbNotaCobranza) JSONObject.toBean(jsonoNC, TbNotaCobranza.class);
        tbNotaCobranza.setNcobCodigo(getSiguienteCodNotaCobranza(s));
        tbNotaCobranza.setNcobSerie(servicioParametros.getSerie_nota_cobranza()); //Parametro.NumeroSerie_NOTA_COBRANZA.getVal());
        tbNotaCobranza.setNcobVerificacion(Parametro.NumeroVerificacion_NOTA_COBRANZA.getVal());
        tbNotaCobranza.setFechaEmision(fecha);
        tbNotaCobranza.setIdDistritoCancelado(null);
        tbNotaCobranza.setIdProvinciaCancelado(null);
        tbNotaCobranza.setIdCorrTipoPagoRecibo(null);
        tbNotaCobranza.setFechaRegistroPago(null);
        tbNotaCobranza.setIdUsuarioPago(null);
        tbNotaCobranza.setFlagResponsabilidadPago(Boolean.FALSE);
        s.persist(tbNotaCobranza);
        hm.put("tbNotaCobranza", tbNotaCobranza);
        s.flush();
        verlog.debug("tbNotaCobranza6: " + tbNotaCobranza.toString());

        //UPD tbSuministro    
        Long numInscripcion = cuentaCorrienteDetalle.getTbCuentaCorriente().getNumInscripcion();
        TbSuministro tbSuministro = (TbSuministro) s.getNamedQuery("TbSuministro.findByNumInscripcion").setParameter("numInscripcion", numInscripcion).uniqueResult();
        BigDecimal saldoPendiente = new BigDecimal(tbSuministro.getSaldoPendiente()).add(tbNotaCobranza.getTotalPendiente());
        tbSuministro.setSaldoPendiente(new Double(saldoPendiente.toString()));
        s.merge(tbSuministro);

        //ADD cuenta corriente            
        TbCuentaCorrienteDetalle corrienteDetalleActual = (TbCuentaCorrienteDetalle) s.createQuery("from TbCuentaCorrienteDetalle as o where o.tbCuentaCorriente.numInscripcion=? order by o.idCorrTbCuentaCorrienteDetalle desc limit 1").setParameter(0, cuentaCorrienteDetalle.getTbCuentaCorriente().getNumInscripcion()).setMaxResults(1).uniqueResult();
        TbCuentaCorrienteDetalle tccd = new TbCuentaCorrienteDetalle();
        tccd.setFecha(fecha);
        tccd.setHora(fecha);
        tccd.setTbCuentaCorriente(cuentaCorrienteDetalle.getTbCuentaCorriente());
        tccd.setTbNotaCobranza(tbNotaCobranza);
        tccd.setIdCorrConceptoCuentaCorriente(cuentaCorrienteDetalle.getIdCorrConceptoCuentaCorriente());
        tccd.setMontoCargo(cuentaCorrienteDetalle.getMontoCargo());
        tccd.setMontoAbono(cuentaCorrienteDetalle.getMontoAbono());
        //tccd.setMontoSaldo(cuentaCorrienteDetalle.getMontoSaldo());
        tccd.setMontoSaldo(corrienteDetalleActual.getMontoSaldo().subtract(tccd.getMontoAbono()));
        s.persist(tccd);
        verlog.debug("TbCuentaCorrienteDetalle2: " + tccd.toString());
        hm.put("tbCuentaCorrienteDetalle", tccd);
        s.flush();
        //tbPagoDoble.setTbCuentaCorrienteDetalle(tccd);        
        return hm;
    }

    @Override
    public TbNotaCobranza getTbNotaCobranza(Session s, NotaCobranza notaCobranza) {
        TbNotaCobranza tbNotaCobranza;
        JSONObject jsonoNC = JSONObject.fromObject(notaCobranza);
        tbNotaCobranza = (TbNotaCobranza) JSONObject.toBean(jsonoNC, TbNotaCobranza.class);
        tbNotaCobranza.setNcobCodigo(getSiguienteCodNotaCobranza(s));
        tbNotaCobranza.setNcobSerie(servicioParametros.getSerie_nota_cobranza()); //Parametro.NumeroSerie_NOTA_COBRANZA.getVal());
        tbNotaCobranza.setNcobVerificacion(Parametro.NumeroVerificacion_NOTA_COBRANZA.getVal());
        tbNotaCobranza.setIdDistritoCancelado(null);
        tbNotaCobranza.setIdProvinciaCancelado(null);
        tbNotaCobranza.setIdUsuarioPago(null);
        tbNotaCobranza.setRedondeo(BigDecimal.ZERO);
        tbNotaCobranza.setFlagResponsabilidadPago(Boolean.FALSE);
        tbNotaCobranza.setIdCorrRecfac(notaCobranza.getIdCorrRecFac());
        return tbNotaCobranza;
    }
    /*
     @Override    
     public TbCuentaCorrienteDetalle getTbCuentaCorrienteDetalle(Session s, CuentaCorrienteDetalle cuentaCorrienteDetalle) {
     TbCuentaCorrienteDetalle corrienteDetalleActual = (TbCuentaCorrienteDetalle) s.createQuery("from TbCuentaCorrienteDetalle as o where o.tbCuentaCorriente.numInscripcion=? order by o.idCorrTbCuentaCorrienteDetalle desc limit 1").setParameter(0, cuentaCorrienteDetalle.getTbCuentaCorriente().getNumInscripcion()).setMaxResults(1).uniqueResult();
     TbCuentaCorrienteDetalle tbCuentaCorrienteDetalle;
     try{
     JSONObject jsonoCCD = JSONObject.fromObject(cuentaCorrienteDetalle);
     tbCuentaCorrienteDetalle = (TbCuentaCorrienteDetalle) JSONObject.toBean(jsonoCCD, TbCuentaCorrienteDetalle.class);
     tbCuentaCorrienteDetalle.setMontoSaldo(
     cuentaCorrienteDetalle.getMontoCargo().compareTo(BigDecimal.ZERO)==0
     ?corrienteDetalleActual.getMontoSaldo().subtract(tbCuentaCorrienteDetalle.getMontoAbono())
     :corrienteDetalleActual.getMontoSaldo().add(tbCuentaCorrienteDetalle.getMontoCargo()));
     }catch(JSONException e){
     throw e;
     }        
     return tbCuentaCorrienteDetalle;
     }*/

    @Override
    public TbCuentaCorrienteDetalle getTbCuentaCorrienteDetalle(Session s, CuentaCorrienteDetalle cuentaCorrienteDetalle) {        
        TbCuentaCorrienteDetalle corrienteDetalleActual = (TbCuentaCorrienteDetalle) s.createQuery("from TbCuentaCorrienteDetalle as o where o.tbCuentaCorriente.numInscripcion=? order by o.idCorrTbCuentaCorrienteDetalle desc limit 1").setParameter(0, cuentaCorrienteDetalle.getTbCuentaCorriente().getNumInscripcion()).setMaxResults(1).uniqueResult();
        TbCuentaCorrienteDetalle tbCuentaCorrienteDetalle = new TbCuentaCorrienteDetalle();
        tbCuentaCorrienteDetalle.setFecha(cuentaCorrienteDetalle.getTbNotaCobranza().getFechaEmision());
        tbCuentaCorrienteDetalle.setHora(cuentaCorrienteDetalle.getTbNotaCobranza().getFechaEmision());
        tbCuentaCorrienteDetalle.setTbCuentaCorriente(cuentaCorrienteDetalle.getTbCuentaCorriente());
        tbCuentaCorrienteDetalle.setTbNotaCobranza(cuentaCorrienteDetalle.getTbNotaCobranza());
        tbCuentaCorrienteDetalle.setIdCorrConceptoCuentaCorriente(cuentaCorrienteDetalle.getIdCorrConceptoCuentaCorriente());
        BigDecimal cargo = BigDecimal.ZERO, saldo = BigDecimal.ZERO, abono = BigDecimal.ZERO;
        if (cuentaCorrienteDetalle.getIdCorrConceptoCuentaCorriente() == Parametro.IdConceptoCTACTE_NOTA_COBRANZA_POR_SALDO_PENDIENTE.getInt()) {
            cargo = cuentaCorrienteDetalle.getTbNotaCobranza().getTotalPendiente();
            saldo = corrienteDetalleActual.getMontoSaldo().add(cargo);
        } else {
            abono = cuentaCorrienteDetalle.getTbNotaCobranza().getTotalPendiente();
            saldo = corrienteDetalleActual.getMontoSaldo().subtract(abono);
        }
        tbCuentaCorrienteDetalle.setMontoCargo(cargo);
        tbCuentaCorrienteDetalle.setMontoAbono(abono);
        tbCuentaCorrienteDetalle.setMontoSaldo(saldo);
        tbCuentaCorrienteDetalle.setIdCorrTicket(cuentaCorrienteDetalle.getIdCorrTicket());
        return tbCuentaCorrienteDetalle;
    }

    @Override
    public TbRecaudacionDiaria getTbRecaudacionDiaria(Session s, RecaudacionDiaria recaudacionDiaria) {
        Long secuencia = Long.parseLong(s.createNativeQuery("SELECT nextval('se_corr_recaudacion_diaria')").uniqueResult().toString());
        TbRecaudacionDiaria tbRecaudacionDiaria;
        JSONObject jsonoRD = JSONObject.fromObject(recaudacionDiaria);
        tbRecaudacionDiaria = (TbRecaudacionDiaria) JSONObject.toBean(jsonoRD, TbRecaudacionDiaria.class);        
        tbRecaudacionDiaria.setIdCorrRecaudacionDiaria(secuencia);
        tbRecaudacionDiaria.setIdCorrTicket(secuencia);
        tbRecaudacionDiaria.setIdEntidadFinanciera(tbRecaudacionDiaria.getIdEntidadFinanciera()!=0?tbRecaudacionDiaria.getIdEntidadFinanciera():null);        
        tbRecaudacionDiaria.setPlanillaEntidadFinanciera(tbRecaudacionDiaria.getPlanillaEntidadFinanciera().isEmpty()?null:tbRecaudacionDiaria.getPlanillaEntidadFinanciera());
        tbRecaudacionDiaria.setTbTipoPagoRecibo(new TbTipoPagoRecibo(recaudacionDiaria.getIdTipoPagoReciboT()));
        tbRecaudacionDiaria.setNumeroOperacionPos(tbRecaudacionDiaria.getNumeroOperacionPos()!=0?tbRecaudacionDiaria.getNumeroOperacionPos():null);
        tbRecaudacionDiaria.setTbCheque(recaudacionDiaria.getIdCorrCheque()!=null?new TbCheque(recaudacionDiaria.getIdCorrCheque()):null);
        return tbRecaudacionDiaria;
    }

    @Override
    public TbAsientosContables getTbAsientosContables(Session s) {
        return null;
    }

    @Override
    public String getSiguienteCodNotaCobranza(Session s) throws HibernateException {
        String siguiente = "1";
        synchronized (this) {
            try {
                Query query = s.createQuery("FROM TbNotaCobranza o ORDER BY o.ncobCodigo DESC").setMaxResults(1);
                if (query.uniqueResult() != null) {
                    TbNotaCobranza tbNotaCobranza = (TbNotaCobranza) query.uniqueResult();
                    if (tbNotaCobranza != null) {
                        long ncobCodigo = Long.parseLong(tbNotaCobranza.getNcobCodigo());
                        ncobCodigo = ncobCodigo + 1;
                        siguiente = "" + ncobCodigo;
                    }
                }
            } catch (HibernateException ex) {
                throw ex;
            } finally {
                String siguienteNCobCodigo = "00000000" + siguiente;
                siguiente = siguienteNCobCodigo.substring(siguienteNCobCodigo.length() - 8);
            }
            return siguiente;
        }
    }
    
    @Override
    public TbNotaCobranza buscarNotaCobranza(Session s, String serie, String codigo, String verificacion) throws RuntimeException{
    	
    	String hql = """
    			FROM TbNotaCobranza o 
    			WHERE o.ncobSerie = :ncobSerie 
    			AND o.ncobCodigo = :ncobCodigo 
    			AND o.ncobVerificacion = :ncobVerificacion""";
    	
        return (TbNotaCobranza)s.createQuery(hql, TbNotaCobranza.class)
                .setParameter("ncobSerie", serie)
                .setParameter("ncobCodigo", codigo)
                .setParameter("ncobVerificacion", verificacion)
                .uniqueResult();
    }

	@Override
	public List<TbNotaCobranza> findRange(int[] range) {
		// TODO Auto-generated method stub
		return null;
	}
    
}
