/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package service.business;

import comercial.helper.Sesion;
import exceptions.ExceptionComercial;
import helper.Fecha;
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
import org.springframework.stereotype.Repository;
import org.springframework.stereotype.Service;

import pojo.me_TableBeanBinding_DataClie;
import service.entity.TbContratoService;
import service.entity.TbService;

@Service
public class AdministrarServiceBusiness implements AdministrarServiceBusinessLocal{
    @Override
    public void registrarTbContratoService( TbContratoService tbContratoService) throws Exception{
        Session sesion = null;
        Transaction tx = null;
        try{
            sesion = Sesion.getSesionComercialService();
            tx = sesion.beginTransaction();
            tx.begin();
            sesion.save(tbContratoService);
            tx.commit();
        }catch (Exception e){
            if (tx != null) {
                tx.rollback();
            }
            throw e;
        }finally{
            Sesion.cerrarSession(sesion);
        }
    }
    
    @Override
    public void actualizarTbContratoService( TbContratoService tbContratoService) throws Exception{
        Session sesion = null;
        Transaction tx = null;
        try{
            sesion = Sesion.getSesionComercialService();
            tx = sesion.beginTransaction();
            tx.begin();
            sesion.update(tbContratoService);
            tx.commit();
        }catch (Exception e){
            if (tx != null) {
                tx.rollback();
            }
            throw e;
        }finally{
            Sesion.cerrarSession(sesion);
        }
    }
    
    @Override
    public void registrarTbService( TbService tbService) throws Exception{
        Session sesion = null;
        Transaction tx = null;
        try{
            sesion = Sesion.getSesionComercialService();
            tx = sesion.beginTransaction();
            tx.begin();
            sesion.save(tbService);
            tx.commit();
        }catch (Exception e){
            if (tx != null) {
                tx.rollback();
            }
            throw e;
        }finally{
            Sesion.cerrarSession(sesion);
        }
    }
    
    @Override
    public void actualizarTbService( TbService tbService) throws Exception{
        Session sesion = null;
        Transaction tx = null;
        try{
            sesion = Sesion.getSesionComercialService();
            tx = sesion.beginTransaction();
            tx.begin();
            sesion.update(tbService);
            tx.commit();
        }catch (Exception e){
            if (tx != null) {
                tx.rollback();
            }
            throw e;
        }finally{
            Sesion.cerrarSession(sesion);
        }
    }
    @Override
    public List<TbService> obtenerListaServiceHabilitada() throws Exception{
        List<TbService> listaService = null;
        Session sesion = null;
        try{
            sesion = Sesion.getSesionComercialService();
            listaService = sesion.getNamedQuery("TbService.findByFlagHabilitado").setParameter("flagHabilitado", Boolean.TRUE).list();
        }finally{
            Sesion.cerrarSession(sesion);
        }
        return listaService;
    }
    @Override
    public Set<Entry<Long, Integer>> generarFacturacionCortada( Long idService, String numContratoService, String fechaContratoService) throws ExceptionComercial,Exception{
        Session sesion = null;
        Transaction tx = null;
        TbService tbService = null;
        TbContratoService tbContratoService = null;
        Integer numSuministrosAgregados = null;
        HashMap<Long, Integer> mapa = new HashMap<Long, Integer>();
        Set<Entry<Long, Integer>> entrySet = null;
        try{
            sesion = Sesion.getSesionComercialService();            
            tbService = (TbService)sesion.getNamedQuery("TbService.findByIdCorrTbService")
                    .setParameter("idCorrTbService", idService).uniqueResult();
            if(tbService == null){
                throw new ExceptionComercial("SERVICE NO ENCONTRADA");
            }
            Date fechaContrato = new Fecha(fechaContratoService).getDate();
            Date fechaActual = Calendar.getInstance().getTime();
            verificarContratoService(tbService, numContratoService, fechaContrato);
            
            tx = sesion.beginTransaction();
            tx.begin();
            tbContratoService = new TbContratoService();
            tbContratoService.setNumContrato(numContratoService);
            tbContratoService.setFechaContrato(fechaContrato);
            tbContratoService.setFechaRegistro(fechaActual);
            tbContratoService.setTbService(tbService);
            sesion.save(tbContratoService);
            sesion.flush();
            numSuministrosAgregados = (Integer)sesion.createNativeQuery("select * from cob_genera_facturacion_cortada ("+tbContratoService.getIdCorrContratoService()+")").uniqueResult();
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
            Sesion.cerrarSession(sesion);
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
                .setParameter(0, idContratoService);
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
                    .setParameter(0, id_provincia)
                    .setParameter(1, id_distrito)
                    .setParameter(2, id_ciclo);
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
