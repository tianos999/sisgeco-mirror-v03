/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package comercial.dao.entity;

import comercial.entity.TbSupervisor;
import java.util.List;
import org.hibernate.Session;

/**
 *
 * @author pablojesus
 */
public interface TbSupervisorFacadeLocal {

    public void create(Session s, TbSupervisor tbSupervisor) throws RuntimeException;

    public void edit(Session s, TbSupervisor tbSupervisor) throws RuntimeException;

    public void remove(Session s, TbSupervisor tbSupervisor) throws RuntimeException;

    public TbSupervisor find(Session s, Object id) throws RuntimeException;

    public TbSupervisor buscar(Session s, String dniUsuario) throws RuntimeException;

    public List<TbSupervisor> findAll(Session s) throws RuntimeException;

    public int count(Session s) throws Exception;

    public List<TbSupervisor> buscarPorOficina(Session s, long idOficina);
}
