/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package comercial.dao.entity;

import comercial.entity.TbCierreCajero;
import comercial.entity.TbCierreCajeroAutorizado;
import comercial.entity.TbRecaudacionDiaria;
import java.util.Date;
import java.util.List;
import org.hibernate.Session;

/**
 *
 * @author pablojesus
 */
public interface TbCierreCajeroFacadeLocal {
    
    public void create(Session s, TbCierreCajero tbCierreCajero) throws RuntimeException;

    public void registrarCierreCajeroDiario(Session s, TbCierreCajero tbCierreCajero, List<TbRecaudacionDiaria> lista, TbCierreCajeroAutorizado tbCierreCajeroAutorizado) throws RuntimeException;

    public void edit(Session s, TbCierreCajero tbCierreCajero) throws RuntimeException;

    public void remove(Session s, TbCierreCajero tbCierreCajero) throws RuntimeException;

    public TbCierreCajero find(Session s, Object id) throws RuntimeException;

    public TbCierreCajero buscarPorRecaudadorFecha(Session s, String dniRecaudador, Date dia) throws RuntimeException;

    public List<TbCierreCajero> buscarPorFecha(Session s, Date dia) throws RuntimeException;

    public List<TbCierreCajero> findAll(Session s) throws RuntimeException;

    public int count(Session s) throws Exception;

    public List<TbCierreCajero> buscarPorOficinaFecha(Session s, long idCorrOficinaRecaudacion, Date dia);
}
