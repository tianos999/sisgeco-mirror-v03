/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package comercial.dao.entity;

import comercial.entity.TbCierreCajero;
import comercial.entity.TbCierreDiarioOficinaRecaudacion;
import comercial.entity.TbCierreOficinaAutorizado;
import java.util.Date;
import java.util.List;
import org.hibernate.Session;

/**
 *
 * @author pablojesus
 */
public interface TbCierreDiarioOficinaRecaudacionFacadeLocal {

    public void create(Session s, TbCierreDiarioOficinaRecaudacion tbCierreDiarioOficinaRecaudacion) throws RuntimeException;

    public void edit(Session s, TbCierreDiarioOficinaRecaudacion tbCierreDiarioOficinaRecaudacion) throws RuntimeException;

    public void remove(Session s, TbCierreDiarioOficinaRecaudacion tbCierreDiarioOficinaRecaudacion) throws RuntimeException;

    public TbCierreDiarioOficinaRecaudacion find(Session s, Object id) throws RuntimeException;

    public List<TbCierreDiarioOficinaRecaudacion> buscarPorOficinaFecha(Session s, long idCorrOficinaRecaudacion, Date dia) throws RuntimeException;
    
    public TbCierreDiarioOficinaRecaudacion buscarTbCierrePorOficinaFecha(Session s, long idCorrOficinaRecaudacion, Date dia) throws RuntimeException;

    public List<TbCierreDiarioOficinaRecaudacion> findAll(Session s) throws RuntimeException;

    public int count(Session s) throws Exception;
    
    public boolean existeCierreDespuesDeFecha(Session s, long idCorrOficinaRecaudacion, Date dia) throws RuntimeException;

    public void registrarCierreOficinaDiario(Session s, TbCierreDiarioOficinaRecaudacion tbCierreDiarioOficinaRecaudacion, List<TbCierreCajero> listaTbCierresCajero, TbCierreOficinaAutorizado tbCierreOficinaAutorizado);
    
    public TbCierreDiarioOficinaRecaudacion buscarUltimoCierreOficina(Session s, long idCorrOficina) throws Exception;
}
