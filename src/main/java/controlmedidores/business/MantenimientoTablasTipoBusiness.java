/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package controlmedidores.business;

import catastro.dao.AdministrarTablasDAOLocal;
import comercial.entity.TbMarca;
import comercial.entity.TbModeloMarca;
import comercial.entity.TbObjetoTipo;
import comercial.entity.TbObjetoTipoPK;
import comercial.entity.TbSectorAgua;
import comercial.entity.TbSectorDesague;
import comercial.entity.TbTablaTipo;
import comercial.helper.Sesion;
import controlmedidores.dao.MantenimientoTablasTipoDAOLocal;
import exceptions.ExceptionComercial;
import java.util.ArrayList;
import java.util.List;
import org.hibernate.Session;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import servicio.ServicioListas;

@Service
public class MantenimientoTablasTipoBusiness implements MantenimientoTablasTipoBusinessLocal {

    @Autowired
    private MantenimientoTablasTipoDAOLocal mantenimientoTablasTipoDAOLocal;
    @Autowired
    private AdministrarTablasDAOLocal administrarTablasDAOLocal;
    @Autowired
    private ServicioListas servicioListas;

    @Override
    public List<TbTablaTipo> buscarListaTablaTipo() throws Exception {
        Session session = null;
        List<TbTablaTipo> lista = null;
        try {
            session = Sesion.getSesionComercial();
            lista = mantenimientoTablasTipoDAOLocal.buscarListaTablaTipo(session);
        } finally {
            Sesion.cerrarSession(session);
        }
            return lista;
    }

    @Override
    public void eliminarObjetoTablaTipo(TbObjetoTipoPK tbObjetoTipoPK) throws Exception {
        Session session = null;
        try {
            session = Sesion.getSesionComercial();
            TbObjetoTipo tbObjetoTipo = mantenimientoTablasTipoDAOLocal.buscarObjeto(session, tbObjetoTipoPK.getIdTablaTipo(), tbObjetoTipoPK.getIdObjetoTipo());
            if (tbObjetoTipo != null) {
                mantenimientoTablasTipoDAOLocal.eliminarObjetoTablaTipo(session, tbObjetoTipo);                
            } else {
                throw new ExceptionComercial("NO EXISTE UN DETALLE CON EL ID " + tbObjetoTipoPK.getIdObjetoTipo());
            }
        } finally {
            Sesion.cerrarSession(session);
            servicioListas.cargarListaOT(tbObjetoTipoPK.getIdTablaTipo()); // SE LLAMA DESPUES QUE SE CIERRA LA SESION PORQUE EN EL CONTEXT EL jdbc/SistemaComercial SÓLO TIENE UNA SESION ACTIVA.
        }
    }

    @Override
    public void registrarTablaTipo(TbTablaTipo tbTablaTipo) throws Exception {
        Session session = null;
        try {
            session = Sesion.getSesionComercial();
            mantenimientoTablasTipoDAOLocal.registrarTablaTipo(session, tbTablaTipo);
        } finally {
            Sesion.cerrarSession(session);
        }
    }

    @Override
    public void actualizarTablaTipo(TbTablaTipo tbTablaTipo) throws Exception {
        Session session = null;
        try {
            session = Sesion.getSesionComercial();
            mantenimientoTablasTipoDAOLocal.actualizarTablaTipo(session, tbTablaTipo);
        } finally {
            Sesion.cerrarSession(session);
        }
    }

    @Override
    public void eliminarTablaTipo(TbTablaTipo tbTablaTipo) throws Exception {
        Session session = null;
        try {
            session = Sesion.getSesionComercial();
            mantenimientoTablasTipoDAOLocal.eliminarTablaTipo(session, tbTablaTipo);
        } finally {
            Sesion.cerrarSession(session);
        }
    }

    @Override
    public List<TbMarca> buscarListaTbMarca() throws Exception {
        Session session = null;
        List<TbMarca> lista = null;
        try {
            session = Sesion.getSesionComercial();
            lista = mantenimientoTablasTipoDAOLocal.buscarListaTbMarca(session);
        } finally {
            Sesion.cerrarSession(session);
        }
        return lista;
    }

    @Override
    public void registrarTbMarca(TbMarca tbMarca) throws Exception {
        Session session = null;
        try {
            session = Sesion.getSesionComercial();
            mantenimientoTablasTipoDAOLocal.registrarTbMarca(session, tbMarca);
        } finally {
            Sesion.cerrarSession(session);
        }
    }

    @Override
    public void actualizarTbMarca(TbMarca tbMarca) throws Exception {
        Session session = null;
        try {
            session = Sesion.getSesionComercial();
            mantenimientoTablasTipoDAOLocal.actualizarTbMarca(session, tbMarca);
        } finally {
            Sesion.cerrarSession(session);
        }
    }

    @Override
    public void eliminarTbMarca(TbMarca tbMarca) throws Exception {
        Session session = null;
        try {
            session = Sesion.getSesionComercial();
            mantenimientoTablasTipoDAOLocal.eliminarTbMarca(session, tbMarca);
        } finally {
            Sesion.cerrarSession(session);
        }
    }

    @Override
    public TbObjetoTipo buscarObjetoTablaTipo(Object id) throws Exception {
        Session session = null;
        TbObjetoTipo tbObjetoTipo = null;
        try {
            session = Sesion.getSesionComercial();
            tbObjetoTipo = mantenimientoTablasTipoDAOLocal.buscarObjetoTablaTipo(session, id);
        } finally {
            Sesion.cerrarSession(session);
        }
        return tbObjetoTipo;
    }

    @Override
    public TbMarca buscarTbMarca(Object id) throws Exception {
        Session session = null;
        TbMarca tbMarca = null;
        try {
            session = Sesion.getSesionComercial();
            tbMarca = mantenimientoTablasTipoDAOLocal.buscarTbMarca(session, id);
        } finally {
            Sesion.cerrarSession(session);
        }
        return tbMarca;
    }

    @Override
    public TbObjetoTipo buscarObjeto(String idTabla, String idObjeto) throws Exception {
        Session session = null;
        TbObjetoTipo tbObjetoTipo = null;
        try {
            session = Sesion.getSesionComercial();
            tbObjetoTipo = mantenimientoTablasTipoDAOLocal.buscarObjeto(session, idTabla, idObjeto);
        } finally {
            Sesion.cerrarSession(session);
        }
        return tbObjetoTipo;
    }

    @Override
    public void registrarTbModeloMarca(TbModeloMarca tbModeloMarca) throws Exception {
        Session session = null;
        try {
            session = Sesion.getSesionComercial();
            mantenimientoTablasTipoDAOLocal.registrarTbModeloMarca(session, tbModeloMarca);
        } finally {
            Sesion.cerrarSession(session);
        }
    }

    @Override
    public void actualizarTbModeloMarca(TbModeloMarca tbModeloMarca) throws Exception {
        Session session = null;
        try {
            session = Sesion.getSesionComercial();
            mantenimientoTablasTipoDAOLocal.actualizarTbModeloMarca(session, tbModeloMarca);
        } finally {
            Sesion.cerrarSession(session);
        }
    }

    @Override
    public void eliminarTbModeloMarca(TbModeloMarca tbModeloMarca) throws Exception {
        Session session = null;
        try {
            session = Sesion.getSesionComercial();
            mantenimientoTablasTipoDAOLocal.eliminarTbModeloMarca(session, tbModeloMarca);
        } finally {
            Sesion.cerrarSession(session);
        }
    }

    @Override
    public TbModeloMarca buscarTbModeloMarca(String idMarca, String idModelo) throws Exception {
        Session session = null;
        TbModeloMarca tbModeloMarca = null;
        try {
            session = Sesion.getSesionComercial();
            tbModeloMarca = mantenimientoTablasTipoDAOLocal.buscarTbModeloMarca(session, idMarca, idModelo);
        } finally {
            Sesion.cerrarSession(session);
        }
        return tbModeloMarca;
    }

    @Override
    public List<TbSectorAgua> buscarTodosSectorAgua() throws Exception {
        Session session = null;
        List<TbSectorAgua> lista = null;
        try {
            session = Sesion.getSesionComercial();
            lista = administrarTablasDAOLocal.buscarTodosSectorAgua(session);
        } finally {
            Sesion.cerrarSession(session);
        }
        return lista;
    }

    @Override
    public List<TbSectorDesague> buscarTodosSectorDesague() throws Exception {
        Session session = null;
        List<TbSectorDesague> lista = null;
        try {
            session = Sesion.getSesionComercial();
            lista = mantenimientoTablasTipoDAOLocal.buscarTodosSectorDesague(session);
        } finally {
            Sesion.cerrarSession(session);
        }
        return lista;
    }

    @Override
    public List<TbSectorAgua> buscarTodosSectorAgua_ProvDis(int id_provincia, int id_distrito) throws Exception {
        Session session = null;
        List<TbSectorAgua> lista = new ArrayList<TbSectorAgua>();
        try {
            session = Sesion.getSesionComercial();
            lista = administrarTablasDAOLocal.buscarTodosSectorAgua(session, id_provincia, id_distrito);
        } finally {
            Sesion.cerrarSession(session);
        }
        return lista;
    }

    @Override
    public List<TbSectorDesague> buscarTodosSectorDesague_ProvDis(int id_provincia, int id_distrito) throws Exception {
        Session session = null;
        List<TbSectorDesague> lista = null;
        try {
            session = Sesion.getSesionComercial();
            lista = mantenimientoTablasTipoDAOLocal.buscarTodosSectorDesague_ProvDis(session, id_provincia, id_distrito);
        } finally {
            Sesion.cerrarSession(session);
        }
        return lista;
    }

    public List<TbSectorAgua> buscarTodosSectorAgua(int id_) throws Exception {
        Session session = null;
        List<TbSectorAgua> lista = null;
        try {
            session = Sesion.getSesionComercial();
            lista = administrarTablasDAOLocal.buscarTodosSectorAgua(session);
        } finally {
            Sesion.cerrarSession(session);
        }
        return lista;
    }

    @Override
    public void registrarActualizarTbObjetoTipo(TbObjetoTipo tbObjetoTipo, boolean esNuevo) throws Exception {
        TbObjetoTipoPK tbObjetoTipoPK = tbObjetoTipo.getTbObjetoTipoPK();
        Session session = Sesion.getSesionComercial();
        try {
            TbObjetoTipo ot = mantenimientoTablasTipoDAOLocal.buscarObjeto(session, tbObjetoTipoPK.getIdTablaTipo(), tbObjetoTipoPK.getIdObjetoTipo());
            if (esNuevo) {
                if (ot == null) {
                    mantenimientoTablasTipoDAOLocal.registrarObjetoTablaTipo(session, tbObjetoTipo);
                } else {
                    throw new ExceptionComercial("YA EXISTE UN DETALLE CON EL ID " + tbObjetoTipoPK.getIdObjetoTipo());
                }
            } else {
                ot.setDescripcion(tbObjetoTipo.getDescripcion());
                ot.setAbreviatura(tbObjetoTipo.getAbreviatura());
                mantenimientoTablasTipoDAOLocal.actualizarObjetoTablaTipo(session, ot);
            }
        } finally {
            Sesion.cerrarSession(session);
            servicioListas.cargarListaOT(tbObjetoTipoPK.getIdTablaTipo()); // SE LLAMA DESPUES QUE SE CIERRA LA SESION PORQUE EN EL CONTEXT EL jdbc/SistemaComercial SÓLO TIENE UNA SESION ACTIVA.
        }
    }
    
    @Override
    public List<TbSectorAgua> buscarSectorAguaBySectorCalidad(int idSectorCalidadAgua) throws RuntimeException {
        Session session = null;
        List<TbSectorAgua> lista = new ArrayList<TbSectorAgua>();
        try {
            session = Sesion.getSesionComercial();
            lista = administrarTablasDAOLocal.buscarSectorAguaBySectorCalidad(session, idSectorCalidadAgua);
        } finally {
            Sesion.cerrarSession(session);
        }
        return lista;
    }
    
}
