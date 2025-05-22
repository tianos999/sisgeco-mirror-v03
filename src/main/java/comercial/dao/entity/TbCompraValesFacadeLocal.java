/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package comercial.dao.entity;

import comercial.entity.TbCompraVales;
import java.util.List;
import org.hibernate.Session;

/**
 *
 * @author jacosta
 */
public interface TbCompraValesFacadeLocal {

    public void create(Session s, TbCompraVales tbCompraVales) throws RuntimeException;

    public void edit(Session s, TbCompraVales tbCompraVales) throws RuntimeException;

    public void remove(Session s, TbCompraVales tbCompraVales) throws RuntimeException;

    public TbCompraVales buscarPorSolicitud(Session s, long numSolicitud) throws RuntimeException;

    public List<TbCompraVales> buscarPorNumInscripcionSinRecuperar(Session s, long numInscripcion) throws RuntimeException;

    public TbCompraVales find(Session s, Object id);

    public List<TbCompraVales> findAll(Session s);

    public List<TbCompraVales> findRange(int[] range);

    public int count(Session s);
}
