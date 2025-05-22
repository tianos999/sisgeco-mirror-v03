/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package catastro.dao;

import comercial.dao.entity.TbComportamientoComercialFacadeLocal;
import comercial.dao.entity.TbDescuentoPlanillaFacadeLocal;
import comercial.entity.TbComportamientoComercial;
import comercial.entity.TbDescuentoPlanilla;
import exceptions.ExceptionAdministrarDescuentoPlanilla;
import java.util.List;
import org.hibernate.Query;
import org.hibernate.Session;

/**
 *
 * @author cesar
 */
public class AdministrarDescuentoPlanillaDAO implements AdministrarDescuentoPlanillaDAOLocal {

    @Override
    public boolean guardarComportamientoComercial(Session s, TbComportamientoComercial tbComportamientoComercial) throws ExceptionAdministrarDescuentoPlanilla {
        boolean guardar = false;
        try {
            tbComportamientoComercialFacadeLocal.create(s, tbComportamientoComercial);
            guardar = true;
        } catch (ExceptionAdministrarDescuentoPlanilla ex) {
            throw ex;
        }
        return guardar;
    }

    @Override
    public boolean actualizarComportamientoComercial(Session s, TbComportamientoComercial tbComportamientoComercial) throws ExceptionAdministrarDescuentoPlanilla {
        boolean actualizar = false;
        try {
            tbComportamientoComercialFacadeLocal.edit(s, tbComportamientoComercial);
            actualizar = true;
        } catch (ExceptionAdministrarDescuentoPlanilla ex) {
            throw ex;
        }
        return actualizar;
    }

    @Override
    public boolean eliminarComportamientoComercial(Session s, TbComportamientoComercial tbComportamientoComercial) throws ExceptionAdministrarDescuentoPlanilla {
        boolean eliminar = false;
        try {
            tbComportamientoComercialFacadeLocal.remove(s, tbComportamientoComercial);
            eliminar = true;
        } catch (ExceptionAdministrarDescuentoPlanilla ex) {
            throw ex;
        }
        return eliminar;
    }

    @Override
    public TbComportamientoComercial buscarComportamientoComercial(Session s, TbComportamientoComercial tbComportamientoComercial) throws ExceptionAdministrarDescuentoPlanilla {
        TbComportamientoComercial comportamientoComercial = null;
        try {
            Query query = s.createQuery("FROM TbComportamientoComercial as t WHERE t.tbSuministro.numInscripcion=? AND t.numAnexo like ?").setLong(0, tbComportamientoComercial.getTbSuministro().getNumInscripcion()).setString(1, tbComportamientoComercial.getNumAnexo());
            if (query.uniqueResult() != null) {
                comportamientoComercial = (TbComportamientoComercial) query.uniqueResult();
            }
        } catch (ExceptionAdministrarDescuentoPlanilla ex) {
            throw ex;
        }
        return comportamientoComercial;
    }

    @Override
    public boolean guardarDescuentoPlanilla(Session s, TbDescuentoPlanilla tbDescuentoPlanilla) throws ExceptionAdministrarDescuentoPlanilla {
        boolean guardar = false;
        try {
            tbDescuentoPlanillaFacadeLocal.create(s, tbDescuentoPlanilla);
            guardar = true;
        } catch (ExceptionAdministrarDescuentoPlanilla ex) {
            throw ex;
        }
        return guardar;
    }

    @Override
    public boolean eliminarDescuentoPlanilla(Session s, TbDescuentoPlanilla tbDescuentoPlanilla) throws ExceptionAdministrarDescuentoPlanilla {
        boolean eliminar = false;
        try {
            Query query = s.createQuery("DELETE TbDescuentoPlanilla as o WHERE o.numInscripcion=?").setLong(0, tbDescuentoPlanilla.getNumInscripcion());
            query.executeUpdate();
            eliminar = true;
        } catch (ExceptionAdministrarDescuentoPlanilla ex) {
            throw ex;
        }
        return eliminar;
    }

    @Override
    public TbDescuentoPlanilla buscarDescuentoPlanilla(Session s, Long numInscripcion) throws ExceptionAdministrarDescuentoPlanilla {
        TbDescuentoPlanilla tbDescuentoPlanilla = null;
        try {
            tbDescuentoPlanilla = tbDescuentoPlanillaFacadeLocal.find(s, numInscripcion);
        } catch (ExceptionAdministrarDescuentoPlanilla ex) {
            throw ex;
        }
        return tbDescuentoPlanilla;
    }

    @Override
    public  List<TbDescuentoPlanilla> buscarDescuentoPlanillaPorDniTrabajador(Session s, String dniTrabajador) throws ExceptionAdministrarDescuentoPlanilla {
        List<TbDescuentoPlanilla> listaTbDescuentoPlanilla = null;
        try {
            Query query = s.getNamedQuery("TbDescuentoPlanilla.findByDniTrabajador").setString("dniTrabajador", dniTrabajador);
            if (query.list() != null) {
                listaTbDescuentoPlanilla =  query.list();
            }
        } catch (ExceptionAdministrarDescuentoPlanilla ex) {
            throw ex;
        }
        return listaTbDescuentoPlanilla;
    }

    @Override
    public  List<TbDescuentoPlanilla> buscarDescuentoPlanillaPorNombreTrabajador(Session s, String nombreTrabajador) throws ExceptionAdministrarDescuentoPlanilla {
        List<TbDescuentoPlanilla> listaTbDescuentoPlanilla = null;
        try {
            Query query = s.createQuery("FROM TbDescuentoPlanilla as t WHERE t.nombres like ?").setString(0, "%"+nombreTrabajador+"%");
            if (query.list() != null) {
                listaTbDescuentoPlanilla =  query.list();
            }
        } catch (ExceptionAdministrarDescuentoPlanilla ex) {
            throw ex;
        }
        return listaTbDescuentoPlanilla;
    }

    public TbComportamientoComercialFacadeLocal getTbComportamientoComercialFacadeLocal() {
        return tbComportamientoComercialFacadeLocal;
    }

    public void setTbComportamientoComercialFacadeLocal(TbComportamientoComercialFacadeLocal tbComportamientoComercialFacadeLocal) {
        this.tbComportamientoComercialFacadeLocal = tbComportamientoComercialFacadeLocal;
    }

    public TbDescuentoPlanillaFacadeLocal getTbDescuentoPlanillaFacadeLocal() {
        return tbDescuentoPlanillaFacadeLocal;
    }

    public void setTbDescuentoPlanillaFacadeLocal(TbDescuentoPlanillaFacadeLocal tbDescuentoPlanillaFacadeLocal) {
        this.tbDescuentoPlanillaFacadeLocal = tbDescuentoPlanillaFacadeLocal;
    }
    private TbComportamientoComercialFacadeLocal tbComportamientoComercialFacadeLocal;
    private TbDescuentoPlanillaFacadeLocal tbDescuentoPlanillaFacadeLocal;
}
