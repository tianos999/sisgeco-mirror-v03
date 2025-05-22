/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package comercial.dao.entity;

import comercial.entity.TbContratoSuministro;
import comercial.entity.TbContratoSuministroPendiente;
import comercial.entity.TbOficioRpta;
import java.util.List;
import org.hibernate.Session;

public interface TbContratoSuministroFacadeLocal {

    public void create(Session s, TbContratoSuministro tbContratoSuministro) throws Exception;

    public void edit(Session s, TbContratoSuministro tbContratoSuministro) throws Exception;

    public void remove(Session s, TbContratoSuministro tbContratoSuministro) throws Exception;

    public TbContratoSuministro find(Session s, Object id) throws RuntimeException;

    public List<TbContratoSuministro> findAll(Session s);

    public List<TbContratoSuministro> findRange(int[] range);

    public int count(Session s);

    public boolean registrarContrato(Session s, TbContratoSuministroPendiente tbContratoSuministroPendiente, TbOficioRpta tbOficioRpta) throws Exception;

    public List<TbContratoSuministro> buscarByNumSolicitud(Session s, Long numSolicitud) throws Exception;

    public Long buscarInscripcionContrato(Session s, Long numSolicitud) throws Exception;
    
    public TbContratoSuministro buscarContratoPorNumInscrip(Session s, Long numSuministro) throws Exception;
    
  
}
