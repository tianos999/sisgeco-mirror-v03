/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package catastro.business;

import catastro.dao.AdministrarDiametroEjecucionDAOLocal;
import comercial.entity.TbDiametroEjecutor;
import comercial.helper.Sesion;
import exceptions.ExceptionAdministrarPredio;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.List;
import jakarta.ejb.Stateless;
import org.hibernate.Session;
import pojo.ca_TableBeanBinding_DiametroEjecucion;

/**
 *
 * @author luico
 */
@Stateless
public class BussinessDiametroEjecucion implements BussinessDiametroEjecucionLocal {

    @Override
    public void insertarDiametroEjecucion(TbDiametroEjecutor diametroEjecutor) throws Exception {
        Session s = null;
        try {
            s = Sesion.getSesionComercial();
            administrarDiametroEjecucionDAOLocal.insertarDiametroEjecucion(s, diametroEjecutor);
        } finally {
            Sesion.cerrarSession(s);
        }
    }

    @Override
    public void actualizarDiametroEjecucion(TbDiametroEjecutor diametroEjecutor) throws Exception {
        Session s = null;
        try {
            s = Sesion.getSesionComercial();
            administrarDiametroEjecucionDAOLocal.actualizarDiametroEjecucion(s, diametroEjecutor);
        } finally {
            Sesion.cerrarSession(s);
        }
    }

    @Override
    public void darBajaDiametroEjecucion(TbDiametroEjecutor diametroEjecutor) {
        diametroEjecutor.setEstado(false);
        diametroEjecutor.setFechaCese(Calendar.getInstance().getTime());
        Session s = null;
        try {
            s = Sesion.getSesionComercial();
            administrarDiametroEjecucionDAOLocal.actualizarDiametroEjecucion(s, diametroEjecutor);
        } catch (Exception ex) {
            throw new ExceptionAdministrarPredio(ex.getMessage());
        } finally {
            Sesion.cerrarSession(s);
        }
    }

    @Override
    public List<TbDiametroEjecutor> getListaDiametroEjecutor() {
        List<TbDiametroEjecutor> lista = new ArrayList<TbDiametroEjecutor>();
        Session s = null;
        try {
            s = Sesion.getSesionComercial();
            lista = administrarDiametroEjecucionDAOLocal.buscarListaDiametroEjecutor(s);
        } catch (Exception ex) {
            throw new ExceptionAdministrarPredio(ex.getMessage());
        } finally {
            Sesion.cerrarSession(s);
        }
        return lista;
    }

    @Override
    public List<TbDiametroEjecutor> getListaDiametroEjecutor_ProvDist(int id_provincia, int id_distrito) throws Exception {
        List<TbDiametroEjecutor> lista = new ArrayList<TbDiametroEjecutor>();
        Session s = null;
        try {
            s = Sesion.getSesionComercial();
            lista = administrarDiametroEjecucionDAOLocal.buscarListaDiametroEjecutor_ProvDist(s, id_provincia, id_distrito);
        } catch (Exception ex) {
            throw new ExceptionAdministrarPredio(ex.getMessage());
        } finally {
            Sesion.cerrarSession(s);
        }
        return lista;
    }

    @Override
    public TbDiametroEjecutor buscarDiametroEjecutor(long idDiametroEjecutor) {
        TbDiametroEjecutor lista = null;
        Session s = null;
        try {
            s = Sesion.getSesionComercial();
            lista = administrarDiametroEjecucionDAOLocal.buscarDiametroEjecutor(s, idDiametroEjecutor);
        } catch (Exception ex) {
            throw new ExceptionAdministrarPredio(ex.getMessage());
        } finally {
            Sesion.cerrarSession(s);
        }
        return lista;
    }

    @Override
    public List<ca_TableBeanBinding_DiametroEjecucion> getListaTodosDiametroEjecutor(int id_provincia, int id_distrito, long id_diamEjec) throws Exception {
        List<ca_TableBeanBinding_DiametroEjecucion> lista = new ArrayList<ca_TableBeanBinding_DiametroEjecucion>();
        Session s = null;
        try {
            s = Sesion.getSesionComercial();
            lista = administrarDiametroEjecucionDAOLocal.buscarListaTodosDiametroEjecutor(s, id_provincia, id_distrito, id_diamEjec);
        } catch (Exception ex) {
            throw new ExceptionAdministrarPredio(ex.getMessage());
        } finally {
            Sesion.cerrarSession(s);
        }
        return lista;
    }
    //--------------------------------------------------------------------------------------------------------------------------------------
    AdministrarDiametroEjecucionDAOLocal administrarDiametroEjecucionDAOLocal;

    public AdministrarDiametroEjecucionDAOLocal getAdministrarDiametroEjecucionDAOLocal() {
        return administrarDiametroEjecucionDAOLocal;
    }

    public void setAdministrarDiametroEjecucionDAOLocal(AdministrarDiametroEjecucionDAOLocal administrarDiametroEjecucionDAOLocal) {
        this.administrarDiametroEjecucionDAOLocal = administrarDiametroEjecucionDAOLocal;
    }
}
