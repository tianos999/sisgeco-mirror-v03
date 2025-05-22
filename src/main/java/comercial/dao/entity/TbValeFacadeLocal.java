/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package comercial.dao.entity;

import comercial.entity.TbVale;
import java.util.List;
import org.hibernate.HibernateException;
import org.hibernate.Session;

/**
 *
 * @author pjatoche
 */
public interface TbValeFacadeLocal {
    
    public void create(Session s, TbVale tbVale) throws RuntimeException;
    
    public void edit(Session s, TbVale tbVale) throws RuntimeException;
    
    public void remove(Session s, TbVale tbVale) throws RuntimeException;
    
    public TbVale find(Session s, Object id);
    
    public List<TbVale> findAll(Session s);
    
    public List<TbVale> findRange(int[] range);
    
    public int count(Session s);
    
    public List<TbVale> obtenerValesADespachar(Session s,Long idCorrPozo,String dniDespachador)throws HibernateException;
    
    public Boolean todosValesAguaDespachados(Session s, Long idCorrCompraVale)throws HibernateException;
    
    public Long obtenerNumeroSolicitudDesdeVale(Session s, Long idCorrVale)throws HibernateException;
}
