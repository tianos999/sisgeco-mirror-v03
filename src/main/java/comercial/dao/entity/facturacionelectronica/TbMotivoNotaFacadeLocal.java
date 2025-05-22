/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package comercial.dao.entity.facturacionelectronica;

import comercial.entity.TbMotivoNota;
import java.util.List;
import org.hibernate.Session;
import to.TO_MotivoNota;

/**
 *
 * @author Angel
 */
public interface TbMotivoNotaFacadeLocal {

    void create(Session s, TbMotivoNota tbMotivoNota) throws Exception;

    void edit(Session s, TbMotivoNota tbMotivoNota) throws Exception;

    void remove(Session s, TbMotivoNota tbMotivoNota) throws Exception;

    TbMotivoNota find(Session s, Object id);

    List<TbMotivoNota> findAll(Session s);

    List<TbMotivoNota> findRange(int[] range);

    int count(Session s);

    List<TO_MotivoNota> findAllTOByTipoNota(Session s, String tipoNota);
}
