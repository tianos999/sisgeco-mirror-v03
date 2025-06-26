/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package mac.dao;

import java.util.List;

import org.hibernate.Session;

import comercial.entity.TbServicio;


public interface AdministrarTablasDAOLocal {

    public void registrarServicio(Session s,TbServicio tbServicio) throws Exception;

    public void actualizarServicio(Session s,TbServicio tbServicio) throws Exception;

    public TbServicio buscarServicio(Session s,int num_servicio);

    public void eliminarServicio(Session s,TbServicio tbServicio) throws Exception;

    public List<TbServicio> buscarTodosServicios(Session s);
    


}
