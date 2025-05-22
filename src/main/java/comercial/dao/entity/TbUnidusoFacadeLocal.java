/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package comercial.dao.entity;

import comercial.entity.TbUnidadUso;
import java.util.List;
import org.hibernate.Session;

public interface TbUnidusoFacadeLocal {

    void create(Session s, TbUnidadUso tbUniduso) throws Exception;

    void edit(Session s, TbUnidadUso tbUniduso) throws Exception;

    void remove(Session s, TbUnidadUso tbUniduso) throws Exception;

    TbUnidadUso find(Session s, Object id) throws Exception;

    List<TbUnidadUso> findAll(Session s) throws Exception;

    int count(Session s) throws Exception;

    public List<TbUnidadUso> findUnidUsobyNumInscri(Session s,Long numInscrip) throws Exception;

    public TbUnidadUso findUnidUsobyNumInscriAndNumUnidad(Session s,Long numInscrip, Long numUnidad) throws Exception;

    public void guardarOrUpdate(Session s,TbUnidadUso tbUniduso) throws Exception;
    
    public List<TbUnidadUso> buscarUnidadUsoPorNumInscripcion_DC(Session s, long num_inscripcion) throws RuntimeException;
}
