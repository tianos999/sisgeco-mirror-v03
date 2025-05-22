/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package comercial.dao.entity;

import comercial.entity.TbCarteraDetalle;
import java.util.List;
import org.hibernate.Session;

/**
 *
 * @author pjatoche
 */
public interface TbCarteraDetalleFacadeLocal {

    public void create(Session s, TbCarteraDetalle tbCarteraDetalle) throws Exception;

    public void edit(Session s, TbCarteraDetalle tbCarteraDetalle) throws Exception;

    public void remove(Session s, TbCarteraDetalle tbCarteraDetalle) throws Exception;

    public TbCarteraDetalle find(Session s, Object id);

    public List<TbCarteraDetalle> findAll(Session s);

    public List<TbCarteraDetalle> findRange(int[] range);

    public int count(Session s);

    public TbCarteraDetalle buscar(Session s, long idCorrCartera, long idCorrCategoria, int nroRecibos) throws RuntimeException;

    public int buscarCantidadMinimaRecibos(Session s, long idCorrCartera, long idCorrCategoria);
}
