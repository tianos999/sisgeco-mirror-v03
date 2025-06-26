/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package mac.dao;

import java.util.List;

import javax.sql.DataSource;

import org.hibernate.Session;
import org.hibernate.Transaction;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.jdbc.datasource.DataSourceTransactionManager;

import comercial.dao.entity.TbServicioFacadeLocal;
import comercial.entity.TbServicio;

public class AdministrarTablasDAO implements AdministrarTablasDAOLocal {

    private Session sesion;
    private Transaction transaccion;
    private DataSourceTransactionManager traComercial;
    private DataSource dsComercial;
    private TbServicioFacadeLocal tbServicioFacadeLocal;
    private static Logger verlog = LoggerFactory.getLogger(AdministrarTablasDAO.class);
    
    @Override
    public void registrarServicio(Session s, TbServicio tbServicio) throws Exception {
        tbServicioFacadeLocal.create(s, tbServicio);
    }

    @Override
    public void actualizarServicio(Session s, TbServicio tbServicio) throws Exception {
        tbServicioFacadeLocal.edit(s, tbServicio);
    }

    @Override
    public TbServicio buscarServicio(Session s, int num_servicio) {
        return tbServicioFacadeLocal.find(s, num_servicio);
    }

    @Override
    public void eliminarServicio(Session s, TbServicio tbServicio) throws Exception {
        tbServicioFacadeLocal.remove(s, tbServicio);
    }

    @Override
    public List<TbServicio> buscarTodosServicios(Session s) {
        return tbServicioFacadeLocal.findAll(s);
    }

    //**************************************************************************
    public void setSesion(Session sesion) {
        this.sesion = sesion;
    }

    public Session getSesion() {
        return sesion;
    }

    public TbServicioFacadeLocal getTbServicioFacadeLocal() {
        return tbServicioFacadeLocal;
    }

    public void setTbServicioFacadeLocal(TbServicioFacadeLocal tbServicioFacadeLocal) {
        this.tbServicioFacadeLocal = tbServicioFacadeLocal;
    }

    public DataSource getDsComercial() {
        return dsComercial;
    }

    public void setDsComercial(DataSource dsComercial) {
        this.dsComercial = dsComercial;
    }

    public DataSourceTransactionManager getTraComercial() {
        return traComercial;
    }

    public void setTraComercial(DataSourceTransactionManager traComercial) {
        this.traComercial = traComercial;
        dsComercial = traComercial.getDataSource();
    }

}
