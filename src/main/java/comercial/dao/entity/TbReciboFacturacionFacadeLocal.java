/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package comercial.dao.entity;

import comercial.entity.TbReciboFacturacion;
import exceptions.ExceptionRecaudacion;
import java.util.List;
import org.hibernate.Session;

/**
 *
 * @author jacosta
 */
public interface TbReciboFacturacionFacadeLocal {

    void create(Session s, TbReciboFacturacion tbReciboFacturacion) throws Exception;

    void edit(Session s, TbReciboFacturacion tbReciboFacturacion) throws Exception;

    void remove(Session s, TbReciboFacturacion tbReciboFacturacion) throws Exception;

        TbReciboFacturacion find(Session s, Object id);

    List<TbReciboFacturacion> findAll(Session s);

    List<TbReciboFacturacion> findRange(int[] range);

    int count(Session s);

    public TbReciboFacturacion buscarReciboFacturacion(Session s, String serie, String codigo, String verfi) throws ExceptionRecaudacion;
    
    //public TbReciboFacturacion buscarReciboFacturacionXIdCorrRecFac(Session s, long idCorrRecfac) throws ExceptionRecaudacion;
    
    public TbReciboFacturacion buscarReciboXFlag(Session s, String serie, String codigo, String verfi, int flag) throws ExceptionRecaudacion;
    
    public int numRecibosFacturacionPendientesDeSuministro(Session s, Long numInscripcion) throws RuntimeException;
}
