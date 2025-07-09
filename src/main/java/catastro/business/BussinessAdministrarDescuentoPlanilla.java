/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package catastro.business;

import catastro.dao.AdministrarDescuentoPlanillaDAOLocal;
import catastro.dao.AdministrarSuministroDAOLocal;
import comercial.entity.TbComportamientoComercial;
import comercial.entity.TbDescuentoPlanilla;
import comercial.entity.TbSuministro;
import comercial.helper.Parametro;
import comercial.helper.Sesion;
import exceptions.ExceptionAdministrarDescuentoPlanilla;
import helper.Fecha;
import helper.Funciones;
import java.util.List;
import org.hibernate.Session;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import seguridad.servicios.ServicioUsuario;

/**
 *
 * @author cesar
 */
@Service
public class BussinessAdministrarDescuentoPlanilla implements BussinessAdministrarDescuentoPlanillaLocal {

    @Autowired
    private ServicioUsuario servicioUsuario;
    @Override
    public boolean activarDesactivarDescuentoPlanilla(Long numInscripcion, String dniTrabajador, String nombreTrabajador, boolean activado) throws ExceptionAdministrarDescuentoPlanilla {
        Session s = null;
        boolean activado_desactivado = false;
        try {
            s = Sesion.getSesionComercial();
            TbDescuentoPlanilla descuentoPlanilla = null;
            TbComportamientoComercial tbComportamientoComercial = new TbComportamientoComercial();
            TbSuministro tbSuministro = administrarSuministroDAOLocal.buscarSuministro_L(s, numInscripcion);
            tbComportamientoComercial.setTbSuministro(tbSuministro);
            tbComportamientoComercial.setFechaProceso(new Fecha().getDate());
            tbComportamientoComercial.setIdTipoAnexo(Parametro.IdTipoAnexo_DocumentoIdentidad.getVal());
            tbComportamientoComercial.setNumAnexo(dniTrabajador);
            if (activado) {
                descuentoPlanilla = new TbDescuentoPlanilla();
                descuentoPlanilla.setTbSuministro(tbSuministro);
                descuentoPlanilla.setNumInscripcion(numInscripcion);
                String codigoCatastral = Funciones.generarCodigoCatastral(tbSuministro.getIdProvincia(), tbSuministro.getIdDistrito(), tbSuministro.getIdSector(), tbSuministro.getIdManzana(), tbSuministro.getLote(), tbSuministro.getSublote());
                descuentoPlanilla.setCodigoCatastral(codigoCatastral);
                descuentoPlanilla.setNombres(nombreTrabajador);
                descuentoPlanilla.setDniTrabajador(dniTrabajador);
                administrarDescuentoPlanillaDAOLocal.guardarDescuentoPlanilla(s, descuentoPlanilla);
                tbComportamientoComercial.setDescripcion(Parametro.IdDescuentoPlanilla_ACTIVO.getDescripcion() + " " + dniTrabajador + " - " + nombreTrabajador + " POR USUARIO " + servicioUsuario.getDniUsuario() + " - " + servicioUsuario.getUsuarioLogueado());
            } else {
                descuentoPlanilla = administrarDescuentoPlanillaDAOLocal.buscarDescuentoPlanilla(s, tbSuministro.getNumInscripcion());
                administrarDescuentoPlanillaDAOLocal.eliminarDescuentoPlanilla(s, descuentoPlanilla);
            }
            TbComportamientoComercial buscarComportamientoComercial = administrarDescuentoPlanillaDAOLocal.buscarComportamientoComercial(s, tbComportamientoComercial);
            if (buscarComportamientoComercial == null) {
                activado_desactivado = administrarDescuentoPlanillaDAOLocal.guardarComportamientoComercial(s, tbComportamientoComercial);
            } else {
                if (activado) {
                    buscarComportamientoComercial.setDescripcion(Parametro.IdDescuentoPlanilla_ACTIVO.getDescripcion() + " " + dniTrabajador + " - " + nombreTrabajador + " POR USUARIO " + servicioUsuario.getDniUsuario() + " - " + servicioUsuario.getUsuarioLogueado());
                } else {
                    buscarComportamientoComercial.setDescripcion(Parametro.IdDescuentoPlanilla_DESACTIVO.getDescripcion() + " " + dniTrabajador + " - " + nombreTrabajador + " POR USUARIO " + servicioUsuario.getDniUsuario() + " - " + servicioUsuario.getUsuarioLogueado());
                }
                activado_desactivado = administrarDescuentoPlanillaDAOLocal.actualizarComportamientoComercial(s, buscarComportamientoComercial);
            }
        } finally {
            Sesion.cerrarSession(s);
        }
        return activado_desactivado;
    }

    @Override
    public TbDescuentoPlanilla buscarDescuentoPlanilla(Long numInscripcion) throws ExceptionAdministrarDescuentoPlanilla {
        TbDescuentoPlanilla tbDescuentoPlanilla = null;
        Session s = null;
        try {
            s = Sesion.getSesionComercial();
            tbDescuentoPlanilla = administrarDescuentoPlanillaDAOLocal.buscarDescuentoPlanilla(s, numInscripcion);
        } finally {
            Sesion.cerrarSession(s);
        }
        return tbDescuentoPlanilla;
    }

    @Override
    public List<TbDescuentoPlanilla> buscarDescuentoPlanillaPorDniTrabajador(String dniTrabajador) throws ExceptionAdministrarDescuentoPlanilla {
        List<TbDescuentoPlanilla> tbDescuentoPlanilla = null;
        Session s = null;
        try {
            s = Sesion.getSesionComercial();
            tbDescuentoPlanilla = administrarDescuentoPlanillaDAOLocal.buscarDescuentoPlanillaPorDniTrabajador(s, dniTrabajador);
        } finally {
            Sesion.cerrarSession(s);
        }
        return tbDescuentoPlanilla;
    }
    
    @Override
    public List<TbDescuentoPlanilla> buscarDescuentoPlanillaPorNombreTrabajador(String nombreTrabajador) throws ExceptionAdministrarDescuentoPlanilla {
        List<TbDescuentoPlanilla> tbDescuentoPlanilla = null;
        Session s = null;
        try {
            s = Sesion.getSesionComercial();
            tbDescuentoPlanilla = administrarDescuentoPlanillaDAOLocal.buscarDescuentoPlanillaPorNombreTrabajador(s, nombreTrabajador);
        } finally {
            Sesion.cerrarSession(s);
        }
        return tbDescuentoPlanilla;
    }

    public AdministrarDescuentoPlanillaDAOLocal getAdministrarDescuentoPlanillaDAOLocal() {
        return administrarDescuentoPlanillaDAOLocal;
    }

    public void setAdministrarDescuentoPlanillaDAOLocal(AdministrarDescuentoPlanillaDAOLocal administrarDescuentoPlanillaDAOLocal) {
        this.administrarDescuentoPlanillaDAOLocal = administrarDescuentoPlanillaDAOLocal;
    }

    public AdministrarSuministroDAOLocal getAdministrarSuministroDAOLocal() {
        return administrarSuministroDAOLocal;
    }

    public void setAdministrarSuministroDAOLocal(AdministrarSuministroDAOLocal administrarSuministroDAOLocal) {
        this.administrarSuministroDAOLocal = administrarSuministroDAOLocal;
    }
    private AdministrarDescuentoPlanillaDAOLocal administrarDescuentoPlanillaDAOLocal;
    private AdministrarSuministroDAOLocal administrarSuministroDAOLocal;
}
