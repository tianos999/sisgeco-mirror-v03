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
import org.hibernate.Session;
import org.hibernate.query.MutationQuery;
import org.springframework.stereotype.Repository;

/**
 *
 * @author cesar
 */
@Repository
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
            
        	String hql = """
        		FROM TbComportamientoComercial as t 
        		WHERE t.tbSuministro.numInscripcion = :numInscripcion 
        		AND t.numAnexo like :numAnexo
    			""";
        	
        	comportamientoComercial = s.createQuery("", TbComportamientoComercial.class)
                .setParameter("numInscripcion", tbComportamientoComercial.getTbSuministro().getNumInscripcion())
                .setParameter("numAnexo", tbComportamientoComercial.getNumAnexo())
                .uniqueResult();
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
            MutationQuery mutation = s.createMutationQuery("DELETE TbDescuentoPlanilla as o WHERE o.numInscripcion = :numInscripcion")
        		.setParameter("numInscripcion", tbDescuentoPlanilla.getNumInscripcion());
            mutation.executeUpdate();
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
            listaTbDescuentoPlanilla = s.createNamedQuery("TbDescuentoPlanilla.findByDniTrabajador", TbDescuentoPlanilla.class)
                .setParameter("dniTrabajador", dniTrabajador).getResultList();
        } catch (ExceptionAdministrarDescuentoPlanilla ex) {
            throw ex;
        }
        return listaTbDescuentoPlanilla;
    }

    @Override
    public  List<TbDescuentoPlanilla> buscarDescuentoPlanillaPorNombreTrabajador(Session s, String nombreTrabajador) throws ExceptionAdministrarDescuentoPlanilla {
        List<TbDescuentoPlanilla> listaTbDescuentoPlanilla = null;
        try {
            listaTbDescuentoPlanilla = s.createQuery("FROM TbDescuentoPlanilla as t WHERE t.nombres like :nombreTrabajador",  TbDescuentoPlanilla.class)
                .setParameter("nombreTrabajador", "%"+nombreTrabajador+"%")
                .getResultList();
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
