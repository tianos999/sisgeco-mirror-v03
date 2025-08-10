package service.business;

import comercial.helper.Sesion;
import exceptions.ExceptionComercial;
import helper.Fecha;
import helper.Ses;
import org.springframework.stereotype.Repository;

import java.util.Calendar;
import java.util.Collection;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map.Entry;
import java.util.Set;
import org.hibernate.Transaction;
import org.hibernate.Session;
import org.hibernate.query.Query;

import pojo.entity.me_TableBeanBinding_DataClie;
import service.entity.TbContratoService;
import service.entity.TbService;

@Repository
public class AdministrarServiceBusiness implements AdministrarServiceBusinessLocal {
	
	@Override
	public void registrarTbContratoService( TbContratoService tbContratoService) throws Exception {
	    Session s = null;
	    Transaction tx = null;
	    try{
	        s = Sesion.getSesionComercialService();
	        tx = Ses.beginTransaction(s);
	        s.persist(tbContratoService);
	        tx.commit();
	    }catch (Exception e){
	        if (tx != null) {
	            tx.rollback();
	        }
	        throw e;
	    }finally{
	        Sesion.cerrarSession(s);
	    }
	}
	
	@Override
	public void actualizarTbContratoService( TbContratoService tbContratoService) throws Exception{
	    Session s = null;
	    Transaction tx = null;
	    try{
	        s = Sesion.getSesionComercialService();
	        tx = Ses.beginTransaction(s);
	        s.merge(tbContratoService);
	        tx.commit();
	    }catch (Exception e){
	        if (tx != null) {
	            tx.rollback();
	        }
	        throw e;
	    }finally{
	        Sesion.cerrarSession(s);
	    }
	}
	
	@Override
	public void registrarTbService( TbService tbService) throws Exception{
	    Session s = null;
	    Transaction tx = null;
	    try{
	        s = Sesion.getSesionComercialService();
	        tx = Ses.beginTransaction(s);
	        s.persist(tbService);
	        tx.commit();
	    }catch (Exception e){
	        if (tx != null) {
	            tx.rollback();
	        }
	        throw e;
	    }finally{
	        Sesion.cerrarSession(s);
	    }
	}
	
	@Override
	public void actualizarTbService( TbService tbService) throws Exception{
	    Session s = null;
	    Transaction tx = null;
	    try{
	        s = Sesion.getSesionComercialService();
	        tx = Ses.beginTransaction(s);
	        s.merge(tbService);
	        tx.commit();
	    }catch (Exception e){
	        if (tx != null) {
	            tx.rollback();
	        }
	        throw e;
	    }finally{
	        Sesion.cerrarSession(s);
	    }
	}
	
	@Override
	public List<TbService> obtenerListaServiceHabilitada() throws Exception{
	    List<TbService> listaService = null;
	    Session sesion = null;
	    try{
	        sesion = Sesion.getSesionComercialService();
	        listaService = sesion.createNamedQuery("TbService.findByFlagHabilitado").setParameter("flagHabilitado", Boolean.TRUE).list();
	    }finally{
	        Sesion.cerrarSession(sesion);
	    }
	    return listaService;
	}
	
	@Override
	public Set<Entry<Long, Integer>> generarFacturacionCortada( Long idService, String numContratoService, String fechaContratoService) throws ExceptionComercial,Exception{
	    Session s = null;
	    Transaction tx = null;
	    TbService tbService = null;
	    TbContratoService tbContratoService = null;
	    Integer numSuministrosAgregados = null;
	    HashMap<Long, Integer> mapa = new HashMap<Long, Integer>();
	    Set<Entry<Long, Integer>> entrySet = null;
	    try{
	        s = Sesion.getSesionComercialService();
	        tbService = s.createNamedQuery("TbService.findByIdCorrTbService", TbService.class)
	        .setParameter("idCorrTbService", idService).uniqueResult();
			if(tbService == null){
			    throw new ExceptionComercial("SERVICE NO ENCONTRADA");
			}
			Date fechaContrato = new Fecha(fechaContratoService).getDate();
			Date fechaActual = Calendar.getInstance().getTime();
			verificarContratoService(tbService, numContratoService, fechaContrato);
			
			tx = Ses.beginTransaction(s);
			
			tbContratoService = new TbContratoService();
			tbContratoService.setNumContrato(numContratoService);
			tbContratoService.setFechaContrato(fechaContrato);
			tbContratoService.setFechaRegistro(fechaActual);
			tbContratoService.setTbService(tbService);
			s.persist(tbContratoService);
			s.flush();
			numSuministrosAgregados = s.createNativeQuery("select * from cob_genera_facturacion_cortada ("+tbContratoService.getIdCorrContratoService()+")", Integer.class)
				.uniqueResult();
	        mapa.put(tbContratoService.getIdCorrContratoService(), numSuministrosAgregados);
	        entrySet = mapa.entrySet();
	        tx.commit();
	    } catch (ExceptionComercial e){
	        throw e;
	    } catch (Exception e){
	        if (tx != null) {
	            tx.rollback();
	        }
	        throw e;
	    }finally{
	        Sesion.cerrarSession(s);
	    }
	    return entrySet;
	}
	
	@Override
	public List<me_TableBeanBinding_DataClie> emitirFacturacionCortada(Long idContratoService) throws ExceptionComercial, Exception {
	    Session s = null;
	    List<me_TableBeanBinding_DataClie> lista = null;
	    try {
	        s = Sesion.getSesionComercial();
	        Query<me_TableBeanBinding_DataClie> consulta = s.createNamedQuery("me_TableBeanBinding_DataClie.getDataClieFacturacionCortada", me_TableBeanBinding_DataClie.class )
	            .setParameter("idContratoService", idContratoService);
	        lista = consulta.getResultList();
	
	    } finally {
	        Sesion.cerrarSession(s);
	    }
	    return lista;
	}
	
	@Override
	public List<me_TableBeanBinding_DataClie> emitirDataClieProvinciaDistritoCiclo(int id_provincia, int id_distrito, int id_ciclo) throws ExceptionComercial, Exception {
	    Session s = null;
	    List<me_TableBeanBinding_DataClie> lista = null;
	    try {
	        s = Sesion.getSesionComercial();
	        Query<me_TableBeanBinding_DataClie> consulta = s.createNamedQuery("me_TableBeanBinding_DataClie.getDataClieProvinciaDistritoCiclo", me_TableBeanBinding_DataClie.class)
	                .setParameter("id_provincia", id_provincia)
	                .setParameter("id_distrito", id_distrito)
	                .setParameter("id_ciclo", id_ciclo);
	        lista = consulta.getResultList();
	    } finally {
	        Sesion.cerrarSession(s);
	    }
	    return lista;
	}
	
	private void verificarContratoService(TbService tbService,String numContratoService, Date fechaContratoService) throws ExceptionComercial,Exception{
	    Collection<TbContratoService> tbContratoServiceCollection = tbService.getTbContratoServiceCollection();
	    for (TbContratoService temp : tbContratoServiceCollection){
	        if(temp.getNumContrato().equals(numContratoService) && temp.getFechaContrato().equals(fechaContratoService)){
	            throw new ExceptionComercial("YA SE HA GENERADO FACTURACIÓN CORTADA PARA EL NÚMERO Y FECHA DE CONTRATO DE LA SERVICE");
	        }
	    }
	}
}