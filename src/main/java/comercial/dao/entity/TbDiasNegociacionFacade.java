/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package comercial.dao.entity;

import comercial.entity.TbDiasNegociacion;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import org.hibernate.query.Query;
import org.springframework.stereotype.Repository;
import org.hibernate.Session;
import org.hibernate.Transaction;

/**
 *
 * @author cesar
 */
@Repository
public class TbDiasNegociacionFacade extends AbstractFacade<TbDiasNegociacion> implements TbDiasNegociacionFacadeLocal  {

    public TbDiasNegociacionFacade() {
        super(TbDiasNegociacion.class);
    }
    
    
    @Override
    public List<TbDiasNegociacion> mostrarTodosDiasNegociacion(Session s, long corrLocalidad) throws Exception {
        List<TbDiasNegociacion> diasNegociacion = new ArrayList<TbDiasNegociacion>(1);
        try {
            Query query = s.createQuery("FROM TbDiasNegociacion t WHERE t.tbLocalidad.idCorrLocalidad = ?").setParameter(0, corrLocalidad);
            if (query.list() != null) {
                diasNegociacion = query.list();
            }
        } catch (Exception e) {
            verlog.warn("TbDiasNegociacion, ingresarDiaNegociacion-------->" + e.getMessage());
            throw e;
        }
        return diasNegociacion;
    } 
    
    @Override
    public boolean registrarDiaNegociacion(Session s, TbDiasNegociacion tbDiasNegociacion) throws Exception {
        boolean rpta = false;
        Transaction transaction = s.beginTransaction();
        try {
//            this.tbDiasNegociacionFacadeLocal.create(s, tbDiasNegociacion);
            s.persist(tbDiasNegociacion);
            s.flush();
            transaction.commit();
            rpta = true;
        } catch (Exception e) {
            verlog.warn("TbDiasNegociacion, ingresarDiaNegociacion-------->" + e.getMessage());
            if (transaction != null) {
                transaction.rollback();
            }
            throw e;
        }
        return rpta;
    }

    @Override
    public TbDiasNegociacion buscarDiaNegociacion(Session s, long idCorrLocalidad, Date fecha) throws Exception {
        TbDiasNegociacion diasNegociacion = null;
        try {
            Query query = s.createQuery("FROM TbDiasNegociacion t WHERE t.tbLocalidad.idCorrLocalidad = ? and t.dia = ?").setParameter(0, idCorrLocalidad).setParameter(1, fecha);
            if (query.uniqueResult() != null) {
                diasNegociacion = (TbDiasNegociacion) query.uniqueResult();
            }
        } catch (Exception e) {
            verlog.warn("TbDiasNegociacion, ingresarDiaNegociacion-------->" + e.getMessage());
            throw e;
        }
        return diasNegociacion;
    }

    @Override
    public boolean actualizarDiaNegociacion(Session s, TbDiasNegociacion tbDiasNegociacion) throws Exception {
        boolean rpta = false;
        Transaction transaction = s.beginTransaction();
        try {
            s.merge(tbDiasNegociacion);
            s.flush();
            transaction.commit();
//            this.tbDiasNegociacionFacadeLocal.edit(s, tbDiasNegociacion);
            rpta = true;
        } catch (Exception e) {
            verlog.warn("TbDiasNegociacion, ingresarDiaNegociacion-------->" + e.getMessage());
            if (transaction != null) {
                transaction.rollback();
            }
            throw e;
        }
        return rpta;
    }
    
    @Override
    public boolean actualizarDiasNegociacion(Session s, List<TbDiasNegociacion> tbDiasNegociacion, int numInspectores, int numNegociadores) throws Exception {
        boolean rpta = false;
        Transaction transaction = s.beginTransaction();
        try {            
            for (TbDiasNegociacion tbDiasNegociacionAux : tbDiasNegociacion) {                         
                tbDiasNegociacionAux.setNumeroInspectores(numInspectores);
                tbDiasNegociacionAux.setNumeroNegociadores(numNegociadores);
                s.merge(tbDiasNegociacionAux);
                s.flush();                
            }            
            transaction.commit();
            rpta = true;
        } catch (Exception e) {
            verlog.warn("actualizarDiasNegociacion-------->" + e.getMessage());
            if (transaction != null) {
                transaction.rollback();
            }
            throw e;
        }
        return rpta;
    }
    
    @Override
    public List<TbDiasNegociacion> listaDiasNegociacionDisponiblesPorMesDia(Session s, long corrLocalidad, int anio, int mes, int dia) throws Exception {
        List<TbDiasNegociacion> diasNegociacion = new ArrayList<TbDiasNegociacion>(1);        
        try {            
            diasNegociacion = (dia==0)? s.createQuery("FROM TbDiasNegociacion t WHERE t.tbLocalidad.idCorrLocalidad = ? and t.flagHabilitado=true and year(t.dia) = ? and month(t.dia) = ? ").setParameter(0, corrLocalidad).setParameter(1, anio).setParameter(2, mes).list()
                                    :s.createQuery("FROM TbDiasNegociacion t WHERE t.tbLocalidad.idCorrLocalidad = ? and t.flagHabilitado=true and year(t.dia) = ? and month(t.dia) = ? and day(t.dia) = ?").setParameter(0, corrLocalidad).setParameter(1, anio).setParameter(2, mes).setParameter(3, dia).list();            

        } catch (Exception e) {
            verlog.warn("TbDiasNegociacion, ingresarDiaNegociacion-------->" + e.getMessage());
            throw e;
        }
        return diasNegociacion;
    }


	@Override
	public List<TbDiasNegociacion> findRange(int[] range) {
		// TODO Auto-generated method stub
		return null;
	}
}
