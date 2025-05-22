/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package comercial.dao.entity;

import comercial.entity.TbConveniosSuministro;
import exceptions.ExceptionComercial;
import java.util.List;
import org.hibernate.Session;

/**
 *
 * @author jacosta
 */
public interface TbConveniosSuministroFacadeLocal {

    public void create(Session s, TbConveniosSuministro tbConveniosSuministro) throws Exception;

    public void edit(Session s, TbConveniosSuministro tbConveniosSuministro) throws Exception;

    public void remove(Session s, TbConveniosSuministro tbConveniosSuministro) throws Exception;

    public TbConveniosSuministro find(Session s, Object id) throws RuntimeException;

    public List<TbConveniosSuministro> findAll(Session s);

    public List<TbConveniosSuministro> findRange(int[] range);

    public int count(Session s);

    public List<TbConveniosSuministro> buscarConvenioFactibilidad_NumInscripcion(Session s, Long numSuministro) throws RuntimeException;

    public List<TbConveniosSuministro> buscarConvenio_NumInscripcion(Session s, long numIncripcion) throws RuntimeException;

    public TbConveniosSuministro buscarConvenio_NumInscripcionActivo(Session s, long numIncripcion) throws ExceptionComercial, RuntimeException;
}
