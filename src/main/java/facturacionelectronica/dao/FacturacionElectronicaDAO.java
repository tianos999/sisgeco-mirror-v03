package facturacionelectronica.dao;

import comercial.dao.entity.facturacionelectronica.TbComprobantePagoFacadeLocal;
import comercial.entity.TbComprobantePago;
import comercial.helper.Parametro;
import helper.Funciones;

import java.math.BigDecimal;
import java.util.Date;
import java.util.List;
import org.hibernate.HibernateException;
import org.hibernate.Session;
import org.hibernate.query.Query;
import org.hibernate.type.StandardBasicTypes;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;
import to.TO_ComprobantePago;
import to.TO_Servicio;

/**
 *
 * @author jacostap
 */

@Repository
public class FacturacionElectronicaDAO {

	@Autowired
    private TbComprobantePagoFacadeLocal tbComprobantePagoFacadeLocal;

    public FacturacionElectronicaDAO() {
    }

    public String getSiguienteCodComprobantePago(Session s, String serie) throws HibernateException {
        Object result;
        Long reccolCodigo = 1L;
        synchronized (this) {
            try {
            	
            	String hql = """
        			SELECT MAX(reccolCodigo) 
        			FROM TbComprobantePago 
        			WHERE reccolSerie = :reccolSerie
        			order by reccolCodigo desc
    			""";
            	
            	Query<TbComprobantePago> filtro = s.createQuery(hql, TbComprobantePago.class);
                filtro.setParameter("reccolSerie", serie);
                
                // TO DO JAFETH
                //filtro.setProjection(Projections.property("reccolCodigo"));
                filtro.setMaxResults(1);
                result = filtro.uniqueResult();
                reccolCodigo = Long.parseLong(result != null ? result.toString() : "0") + 1L;
                
            } catch (HibernateException ex) {
                throw ex;
            } finally {
                return Funciones.completarNumeroConCeros(8, reccolCodigo);
            }
        }
    }

    public void registrarComprobantePago(TbComprobantePago tbComprobantePago, Session s) throws Exception {
        tbComprobantePagoFacadeLocal.create(s, tbComprobantePago);
    }

    public void actualizarComprobanteAfectadoPorNota(TbComprobantePago tbComprobantePago, Session s) throws Exception {
        String hql = """
        	UPDATE 
        	TbComprobantePago set flagAfectadoNota = true, 
        	idCorrComprobanteNota = :idNota, 
        	idEstadoReciboT = :idEstado 
        	WHERE idCorrComprobante = :idCom""";
        
        short idEstado = tbComprobantePago.getIdTipoComprobanteT().equalsIgnoreCase(Parametro.idTipoComprobanteFE_NOTA_CREDITO.getVal()) 
        	? Parametro.idEstadoReciboFE_EN_NOTA_CREDITO.getShort() : Parametro.idEstadoReciboFE_EN_NOTA_DEBITO.getShort();
        
        Query query = s.createQuery(hql);
        query.setParameter("idCom", tbComprobantePago.getTbComprobantePago().getIdCorrComprobante());
        query.setParameter("idNota", tbComprobantePago.getIdCorrComprobante());
        query.setParameter("idEstado", idEstado);
        query.executeUpdate();
    }

    public TO_ComprobantePago buscarDatosComprobantePagoElect(String serie, String numero, Boolean incluirServicios, String[] idsTipoDocumento, Session s) {

    	// TODO JAFETH
    	/*
        DetachedCriteria totalComprobanteSQ = DetachedCriteria.forClass(TbComprobantePago.class, "compn");
        totalComprobanteSQ.add(Restrictions.eqProperty("compn.tbComprobantePago.idCorrComprobante", "comp.idCorrComprobante"));
        totalComprobanteSQ.setProjection(Projections.sum("compn.totalPendiente"));

        TO_ComprobantePago TO_comprobantePago = null;
        Criteria filtro = s.createCriteria(TbComprobantePago.class, "comp");
        filtro.add(Restrictions.eq("reccolSerie", serie));
        filtro.add(Restrictions.eq("reccolCodigo", numero));
        filtro.add(Restrictions.or(Subqueries.propertyGt("comp.totalPendiente", totalComprobanteSQ), Restrictions.eq("flagAfectadoNota", Boolean.FALSE)));

        if (idsTipoDocumento != null && idsTipoDocumento.length > 0) {
            filtro.add(Restrictions.in("idTipoComprobanteT", idsTipoDocumento));
        }

        filtro.setProjection(Projections.projectionList()
                .add(Projections.property("idCorrComprobante"), "id")
                .add(Projections.property("reccolSerie"), "serie")
                .add(Projections.property("reccolCodigo"), "numero")
                .add(Projections.property("idCliente"), "idCliente")
                .add(Projections.property("idTipoComprobanteT"), "idTipoComprobante")
                .add(Projections.property("nombreCompletoCliente"), "nombreCliente")
                .add(Projections.property("idEstadoReciboT"), "idEstado")
                .add(Projections.property("numInscripcion"), "numInscripcion"));

        filtro.setResultTransformer(new AliasToBeanResultTransformer(TO_ComprobantePago.class));
        filtro.setMaxResults(1);
        TO_comprobantePago = (TO_ComprobantePago) filtro.uniqueResult();
        if (TO_comprobantePago != null && incluirServicios) {
            TO_comprobantePago.setServicios(this.obtenerServiciosDeComprobantePago(TO_comprobantePago.getId(), s));
        }
        return TO_comprobantePago;
        */
        
        return null;
    }

    private List<TO_Servicio> obtenerServiciosDeComprobantePago(Long idComprobante, Session s) {
        
    	// TODO JAFETH
    	/*
    	DetachedCriteria tbComprobantePagoDetalleCriteria = DetachedCriteria.forClass(TbComprobantePagoDetalle.class);
        tbComprobantePagoDetalleCriteria.add(Restrictions.eq("tbComprobantePago.id", idComprobante));
        tbComprobantePagoDetalleCriteria.setProjection(Projections.property("numServicio"));

        Criteria filtro = s.createCriteria(TbServicio.class);
        filtro.add(Subqueries.propertyIn("numServicio", tbComprobantePagoDetalleCriteria));
        filtro.createAlias("tbConceptos", "con");

        filtro.setProjection(Projections.projectionList()
                .add(Projections.property("numServicio"), "id")
                .add(Projections.property("descripcion"), "descripcion")
                .add(Projections.property("con.imponible"), "imponible"));

        filtro.setResultTransformer(new AliasToBeanResultTransformer(TO_Servicio.class));

        return filtro.list();
        */
        
        return null;
    }

    public List<TO_ComprobantePago> buscarComprobantesPagoElect(String serie, String numero, String numDocum, String cliente, String[] idsTipoDocumento, Session s) {
        
    	// TODO JAFETH
    	/*
    	DetachedCriteria totalComprobanteSQ = DetachedCriteria.forClass(TbComprobantePago.class, "compn");
        totalComprobanteSQ.add(Restrictions.eqProperty("compn.idCorrComprobanteAfectado", "comp.idCorrComprobante"));
        totalComprobanteSQ.setProjection(Projections.sum("compn.totalPendiente"));

        Criteria filtro = s.createCriteria(TbComprobantePago.class, "comp");
        filtro.add(Restrictions.ilike("reccolSerie", serie, MatchMode.ANYWHERE));
        filtro.add(Restrictions.ilike("reccolCodigo", numero, MatchMode.ANYWHERE));
        filtro.add(Restrictions.ilike("idCliente", numDocum, MatchMode.ANYWHERE));
        filtro.add(Restrictions.ilike("nombreCompletoCliente", cliente, MatchMode.ANYWHERE));
        filtro.add(Restrictions.or(Subqueries.propertyGt("comp.totalPendiente", totalComprobanteSQ), Restrictions.eq("flagAfectadoNota", Boolean.FALSE)));

        if (idsTipoDocumento != null && idsTipoDocumento.length > 0) {
            filtro.add(Restrictions.in("idTipoComprobanteT", idsTipoDocumento));
        }
        filtro.setProjection(Projections.projectionList()
                .add(Projections.property("idCorrComprobante"), "id")
                .add(Projections.property("reccolSerie"), "serie")
                .add(Projections.property("reccolCodigo"), "numero")
                .add(Projections.property("idCliente"), "idCliente")
                .add(Projections.property("nombreCompletoCliente"), "nombreCliente")
                .add(Projections.property("direccionCompleta"), "direccion"));

        filtro.setResultTransformer(new AliasToBeanResultTransformer(TO_ComprobantePago.class));
        return filtro.list();
        */
        
        return null;
    }

    public List<TO_ComprobantePago> obtenerComprobantesRangoFechas(Date fechaInicio, Date fechaFin, Session s) {
    	
    	
    	// TODO JAFETH
    	/*
        Criteria filtro = s.createCriteria(TbComprobantePago.class);
        filtro.add(Restrictions.ge("fechaEmision", Fecha.obtenerInicioDia(fechaInicio)));
        filtro.add(Restrictions.le("fechaEmision", Fecha.sumarDiasToFecha(fechaFin, 1)));
        filtro.add(Restrictions.eq("flagValidadoSunat", Boolean.FALSE));
        filtro.add(Restrictions.eq("flagArchivoGenerado", Boolean.FALSE));

        filtro.setProjection(Projections.projectionList()
                .add(Projections.property("idCorrComprobante"), "id")
                .add(Projections.property("reccolSerie"), "serie")
                .add(Projections.property("reccolCodigo"), "numero")
                .add(Projections.property("idCliente"), "idCliente")
                .add(Projections.property("idTipoComprobanteT"), "idTipoComprobante")
                .add(Projections.property("idEstadoReciboT"), "idEstado")
                .add(Projections.property("nombreCompletoCliente"), "nombreCliente"));

        filtro.setResultTransformer(new AliasToBeanResultTransformer(TO_ComprobantePago.class));
        return filtro.list();
        */
    	
    	return null;
    }

    public BigDecimal obtenerTotalEnNota(Long idCorrComprobante, Session s) {
    	
    	// TODO JAFETH
    	/*
        Criteria filtro = s.createCriteria(TbComprobantePago.class);
        filtro.add(Restrictions.eq("tbComprobantePago.idCorrComprobante", idCorrComprobante));
        filtro.setProjection(Projections.sum("totalPendiente"));

        return (BigDecimal) filtro.uniqueResult();
    	 */

    	return null;
    }

    public BigDecimal obtenerTotalComprobante(Long idCorrComprobante, Session s) {
    	
    	// TODO JAFETH
    	/*
    	Criteria filtro = s.createCriteria(TbComprobantePago.class);
        filtro.add(Restrictions.eq("idCorrComprobante", idCorrComprobante));
        filtro.setProjection(Projections.property("totalPendiente"));

        filtro.setMaxResults(1);
        return (BigDecimal) filtro.uniqueResult();
        */
        
        return null;
    }

    public String obtenerCabeceraComprobantePago(Session s, Long idCorrComprobante) throws Exception {
        String cabecera;
        try {
        	
        	String hql = """
    			select * 
    			from facturacion_electronica.sp_obtener_cabecera_comprobante_pago_un_registro(:idCorrComprobante);
    			""";
        	
            cabecera = s.createQuery(hql, String.class)
                .setParameter("idCorrComprobante", idCorrComprobante)
                .uniqueResult();
        } catch (Exception e) {
            throw e;
        }
        return cabecera;
    }

    public List<String> obtenerDetalleComprobantePago(Session s, Long idCorrComprobante) throws Exception {
        List<String> listaDetalle;
        try {
        	
        	String hql = """
    			select * 
    			from facturacion_electronica.sp_obtener_detalle_comprobante_pago_un_registro(:idCorrComprobante);
    			""";
        	
            listaDetalle = s.createQuery(hql, String.class)
                .setParameter("idCorrComprobante", idCorrComprobante)
                .list();
        } catch (Exception e) {
            throw e;
        }
        return listaDetalle;
    }

    public List<String> obtenerTributoComprobantePago(Session s, Long idCorrComprobante) throws Exception {
        List<String> listaDetalle;
        try {
        	
        	String hql = """
    			select * 
    			from facturacion_electronica.sp_obtener_tributo_comprobante_pago_un_registro(:idCorrComprobante);
    			""";
        	
            listaDetalle = s.createQuery(hql, String.class)
                .setParameter("idCorrComprobante", idCorrComprobante)
                .list();
        } catch (Exception e) {
            throw e;
        }
        return listaDetalle;
    }

    public List<String> obtenerLeyendaComprobantePago(Session s, Long idCorrComprobante) throws Exception {
        List<String> listaDetalle;
        try {
        	
        	String hql = """
    			select * 
    			from facturacion_electronica.sp_obtener_leyenda_comprobante_pago_un_registro(:idCorrComprobante);
    			""";
        	
            listaDetalle = s.createQuery(hql, String.class)
                .setParameter("idCorrComprobante", idCorrComprobante)
                .list();
        } catch (Exception e) {
            throw e;
        }
        return listaDetalle;
    }

    public String obtenerCabeceraComprobantePagoNota(Session s, Long idCorrComprobante) throws Exception {
        String cabeceraNota;
        try {
        	
        	String hql = """
    			select * 
    			from facturacion_electronica.sp_obtener_cabecera_comprobante_pago_nota_un_registro(:idCorrComprobante);
    			""";
        	
            cabeceraNota = s.createQuery(hql, String.class)
                .setParameter("idCorrComprobante", idCorrComprobante)
                .uniqueResult();
        } catch (Exception e) {
            throw e;
        }
        return cabeceraNota;
    }

    public String obtenerComunicacionBajaComprobantePago(Session s, Long idCorrComprobante) throws Exception {
        String comunicacionBaja;
        try {
        	
        	String hql = """
    			select * 
    			from facturacion_electronica.sp_obtener_baja_comprobante_pago_un_registro(:idCorrComprobante);
    			""";
        	
            comunicacionBaja = s.createQuery(hql, String.class)
                .setParameter("idCorrComprobante", idCorrComprobante)
                .uniqueResult();
        } catch (Exception e) {
            throw e;
        }
        return comunicacionBaja;
    }

    public void marcarCompArchGenerado(List<Long> ids, Session s) {
        if (!ids.isEmpty()) {
            String hql = "UPDATE TbComprobantePago set flagArchivoGenerado = TRUE WHERE idCorrComprobante in (:ids)";
            Query query = s.createQuery(hql);
            query.setParameterList("ids", ids);
            query.executeUpdate();
        }
    }

    public TbComprobantePago buscarComprobantePago(Session s, Long idComprobantePago) throws Exception {
        return this.tbComprobantePagoFacadeLocal.find(s, idComprobantePago);
    }

    public String obtenerComprobantePago_Envio_OSE_SUNAT(Session s, Long idCorrComprobante) throws Exception {
        String contenidoParaOSE;
        try {
        	
        	String hql = """
    			select * 
    			from facturacion_electronica.sp_obtener_comprobante_pago_envio_nubefact(:idCorrComprobante);
    			""";
        	
            contenidoParaOSE = s.createQuery(hql, String.class)
	            .setParameter("idCorrComprobante", idCorrComprobante)
	            .uniqueResult();
        } catch (Exception e) {
            throw e;
        }
        return contenidoParaOSE;
    }

    public List<String> obtenerEstructuraEnvioServiciosPublicos(Session s, String idTipoComprobanteEnviar, String fechaInicio, String fechaFin, String fechaEmision, Integer periodoAnio, Integer periodoMes) throws Exception {
        List<String> estructuraEnvio;
        try {
        	
        	String hql = """
    			select * 
    			from facturacion_electronica.sp_estructura_envio_comproba_electro_servi_publicos(
    			:idTipoComprobanteEnviar,:fechaInicio,:fechaFin,
    			:periodoAnio,:periodoMes,:fechaEmision);""";
        	
            estructuraEnvio = s.createQuery(hql, String.class)
	            .setParameter("idTipoComprobanteEnviar", idTipoComprobanteEnviar)
	            .setParameter("fechaInicio", fechaInicio)
	            .setParameter("fechaFin", fechaFin)
	            .setParameter("periodoAnio", periodoAnio, StandardBasicTypes.INTEGER)
	            .setParameter("periodoMes", periodoMes, StandardBasicTypes.INTEGER)
	            .setParameter("fechaEmision", fechaEmision)
	            .list();
        } catch (Exception e) {
            throw e;
        }
        return estructuraEnvio;
    }

    public List<String> obtenerEstructuraEnvioBajaServiciosPublicos(Session s, String idTipoComprobanteEnviar, String fechaInicio, String fechaFin, String fechaEmision, Integer periodoAnio, Integer periodoMes) throws Exception {
        List<String> estructuraEnvioBaja;
        try {
        	
        	String hql = """
    			select * 
    			from facturacion_electronica.sp_estructura_baja_comproba_electro_servi_publicos(
    			:idTipoComprobanteEnviar,:fechaInicio,:fechaFin,
    			:periodoAnio,:periodoMes,:fechaEmision);""";
        	
            estructuraEnvioBaja = s.createQuery(hql, String.class)
	            .setParameter("idTipoComprobanteEnviar", idTipoComprobanteEnviar)
	            .setParameter("fechaInicio", fechaInicio)
	            .setParameter("fechaFin", fechaFin)
	            .setParameter("periodoAnio", periodoAnio, StandardBasicTypes.INTEGER)
	            .setParameter("periodoMes", periodoMes, StandardBasicTypes.INTEGER)
	            .setParameter("fechaEmision", fechaEmision)
	            .list();
        } catch (Exception e) {
            throw e;
        }
        
        return estructuraEnvioBaja;
    }
    
    public String marcarFlagArchivoGeneradoRecibosServiciosPublicos(Session s, String idTipoComprobanteEnviar, String fechaInicio, String fechaFin, String fechaEmision, Integer periodoAnio, Integer periodoMes) throws Exception {
        String mensajeConfirmacion;
        try {
        	
        	String hql = """
    			select * 
    			from facturacion_electronica.sp_actu_flag_archivo_generado_reci_servi_publicos(
    			:idTipoComprobanteEnviar,:fechaInicio,:fechaFin,
    			:periodoAnio,:periodoMes,:fechaEmision);""";
        	
        	mensajeConfirmacion = s.createQuery(hql, String.class)
	            .setParameter("idTipoComprobanteEnviar", idTipoComprobanteEnviar)
	            .setParameter("fechaInicio", fechaInicio)
	            .setParameter("fechaFin", fechaFin)
	            .setParameter("periodoAnio", periodoAnio, StandardBasicTypes.INTEGER)
	            .setParameter("periodoMes", periodoMes, StandardBasicTypes.INTEGER)
	            .setParameter("fechaEmision", fechaEmision).uniqueResult();
        } catch (Exception e) {
            throw e;
        }
        return mensajeConfirmacion;
    }
    
    public TbComprobantePago buscarComprobantePagoNumSolicitud(Session s, Long numSolicitud) throws Exception {
        TbComprobantePago tbComprobantePago;
        try {
            tbComprobantePago = (TbComprobantePago) s.createNamedQuery("TbComprobantePago.findByNumSolicitud")
                .setParameter("numSolicitud", numSolicitud)
                .uniqueResult();
        } catch (Exception e) {
            throw e;
        }
        return tbComprobantePago;
    }
}
