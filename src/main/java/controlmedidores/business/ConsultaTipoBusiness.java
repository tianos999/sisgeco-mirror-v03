/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package controlmedidores.business;

import comercial.entity.TbDetalleClienteMedidorHistorico;
import comercial.entity.TbDistrito;
import comercial.entity.TbMarca;
import comercial.entity.TbMedidor;
import comercial.entity.TbMedidoresInoperativos;
import comercial.entity.TbModeloMarca;
import comercial.entity.TbMovimientoMedidor;
import comercial.entity.TbObjetoTipo;
import comercial.entity.TbParametros;
import comercial.entity.TbPlanMantenimiento;
import comercial.entity.TbSuministro;
import comercial.helper.Sesion;
import controlmedidores.dao.ConsultaTipoDAOLocal;
import exceptions.ExceptionComercial;
import java.util.ArrayList;
import java.util.List;
import org.hibernate.Session;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import to.TO_Cliente_Nombre_Direccion;

@Service
public class ConsultaTipoBusiness implements ConsultaTipoBusinessLocal {

    @Autowired
    private ConsultaTipoDAOLocal consultaTipoDAOLocal;

    @Override
    public List<TbObjetoTipo> buscarAllObjetoTipo() throws Exception {
        Session session = null;
        List<TbObjetoTipo> lista = null;
        try {
            session = Sesion.getSesionComercial();
            lista = consultaTipoDAOLocal.buscarAllObjetoTipo(session);
        } finally {
            Sesion.cerrarSession(session);
        }
        return lista;
    }

    @Override
    public List<TbObjetoTipo> buscarObjetoTipo(String idTabla) throws Exception {
        Session session = null;
        List<TbObjetoTipo> lista = null;
        try {
            session = Sesion.getSesionComercial();
            lista = consultaTipoDAOLocal.buscarObjetoTipo(session, idTabla);
        } finally {
            Sesion.cerrarSession(session);
        }
        return lista;
    }
    
    @Override
    public List<TbObjetoTipo> buscarObjetoTipoSC(String idTabla) throws Exception {
        Session session = null;
        List<TbObjetoTipo> lista = null;
        try {
            session = Sesion.getSesionConsultasComercial();
            lista = consultaTipoDAOLocal.buscarObjetoTipo(session, idTabla);
        } finally {
            Sesion.cerrarSession(session);
        }
        return lista;
    }

    @Override
    public TbObjetoTipo buscarObjetoTipo(String idTabla, String idObjeto) throws Exception {
        Session session = null;
        TbObjetoTipo tbObjetoTipo = null;
        try {
            session = Sesion.getSesionComercial();
            tbObjetoTipo = consultaTipoDAOLocal.buscarObjetoTipo(session, idTabla, idObjeto);
        } finally {
            Sesion.cerrarSession(session);
        }
        return tbObjetoTipo;
    }

    @Override
    public List<TbDistrito> buscarDistritos_sp(int regcod) throws Exception {
        Session session = null;
        List<TbDistrito> lista = null;
        try {
            session = Sesion.getSesionComercial();
            lista = consultaTipoDAOLocal.buscarDistritos_sp(session, regcod);
        } finally {
            Sesion.cerrarSession(session);
        }
        return lista;
    }

    @Override
    public List<TbModeloMarca> buscarListaTbModeloMarca(TbMarca tbMarca) throws Exception {
        Session session = null;
        List<TbModeloMarca> lista = null;
        try {
            session = Sesion.getSesionComercial();
            lista = consultaTipoDAOLocal.buscarListaTbModeloMarca(session, tbMarca);
        } finally {
            Sesion.cerrarSession(session);
        }
        return lista;
    }

    @Override
    public String buscarIdTabla(String descCampo) throws Exception {
        Session session = null;
        String string = null;
        try {
            session = Sesion.getSesionComercial();
            string = consultaTipoDAOLocal.buscarIdTabla(session, descCampo);
        } finally {
            Sesion.cerrarSession(session);
        }
        return string;
    }

    @Override
    public TbSuministro buscarClienteActualMedidor(TbMedidor tbMedidor) throws Exception {
        Session session = null;
        TbSuministro tbSuministro = null;

        try {
            session = Sesion.getSesionComercial();
            tbSuministro = consultaTipoDAOLocal.buscarClienteActualMedidor(session, tbMedidor);
        } finally {
            Sesion.cerrarSession(session);
        }
        return tbSuministro;
    }

    @Override
    public TbMovimientoMedidor buscarUltimoMovimientoMedidor(TbMedidor tbMedidor) throws Exception {
        Session session = null;
        TbMovimientoMedidor tbMovimientoMedidor = null;
        try {
            session = Sesion.getSesionComercial();
            tbMovimientoMedidor = consultaTipoDAOLocal.buscarUltimoMovimientoMedidor(session, tbMedidor);
        } finally {
            Sesion.cerrarSession(session);
        }
        return tbMovimientoMedidor;
    }

    @Override
    public TbSuministro buscarSuministro(String numInscripcion) throws ExceptionComercial, Exception {
        Session session = null;
        TbSuministro tbSuministro = null;
        try {
            session = Sesion.getSesionComercial();
            tbSuministro = consultaTipoDAOLocal.buscarSuministro(session, numInscripcion);
        } finally {
            Sesion.cerrarSession(session);
        }
        return tbSuministro;
    }

    @Override
    public void actualizarSecuenciaLecturaHabilitada(long numInscripcion, boolean habilitada) throws ExceptionComercial, Exception {
        Session session = null;
        try {
            session = Sesion.getSesionComercial();
            consultaTipoDAOLocal.actualizarSecuenciaLecturaHabilitada(session, numInscripcion, habilitada);
        } finally {
            Sesion.cerrarSession(session);
        }
    }

    @Override
    public TbPlanMantenimiento buscarTbPlanMantenimiento(Object id) throws Exception {
        Session session = null;
        TbPlanMantenimiento buscarTbPlanMantenimiento = null;
        try {
            session = Sesion.getSesionComercial();
            buscarTbPlanMantenimiento = consultaTipoDAOLocal.buscarTbPlanMantenimiento(session, id);
        } finally {
            Sesion.cerrarSession(session);
        }
        return buscarTbPlanMantenimiento;
    }

    @Override
    public List<TbMedidoresInoperativos> buscarMedidoresInoperativos(String idMedidor) throws Exception {
        Session session = null;
        List<TbMedidoresInoperativos> lista = null;
        try {
            session = Sesion.getSesionComercial();
            lista = consultaTipoDAOLocal.buscarMedidoresInoperativos(session, idMedidor);
        } finally {
            Sesion.cerrarSession(session);
        }
        return lista;
    }

    @Override
    public List<TO_Cliente_Nombre_Direccion> buscarClienteByNombreDireccion(int tipoBusqueda, String nombreCliente, String direccion) throws Exception {
        
        Session session = null;
        List<TO_Cliente_Nombre_Direccion> lista = new ArrayList<TO_Cliente_Nombre_Direccion>();
        try {
            session = Sesion.getSesionComercial();
            lista = consultaTipoDAOLocal.buscarClienteByNombreDireccion(session,tipoBusqueda, nombreCliente, direccion);
        } finally {
            Sesion.cerrarSession(session);
        }
        return lista;
    }
    
    @Override
    public TbParametros buscarParametro(String idParametro) throws Exception {
        Session session = null;
        TbParametros tbParametros = null;
        try {
            session = Sesion.getSesionComercial();
            tbParametros = consultaTipoDAOLocal.buscarParametro(session, idParametro);
        } finally {
            Sesion.cerrarSession(session);
        }
        return tbParametros;
    }
    
    @Override  
    public TbParametros getParametro(String idParametro) throws Exception {
        Session session = null;
        TbParametros tbParametros = null;
        try {            
            session = Sesion.getSesionConsultasComercial();
            tbParametros = consultaTipoDAOLocal.buscarParametro(session, idParametro);
        } finally {
            Sesion.cerrarSession(session);
        }
        return tbParametros;
    }

    @Override
    public TbDetalleClienteMedidorHistorico buscarUltimoDetalleClienteMedidor(long numInscripcion, String idMedidor) throws Exception {
        Session session = null;
        TbDetalleClienteMedidorHistorico ultimo = null;
        try {
            session = Sesion.getSesionComercial();
            ultimo = consultaTipoDAOLocal.buscarUltimoDetalleClienteMedidor(session, numInscripcion, idMedidor);
        } finally {
            Sesion.cerrarSession(session);
        }
        return ultimo;
    }
}
