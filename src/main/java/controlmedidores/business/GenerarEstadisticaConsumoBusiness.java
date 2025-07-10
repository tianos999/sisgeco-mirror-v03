/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package controlmedidores.business;

import comercial.entity.TbCategoria;
import comercial.entity.TbDistrito;
import comercial.entity.TbDistritoPK;
import comercial.entity.TbGrupo;
import comercial.entity.TbLocalidad;
import comercial.entity.TbProvincia;
import comercial.entity.TbSectorComercial;
import comercial.entity.TbUnidadVerificacionMetrologica;
import comercial.entity.TbVia;
import comercial.entity.TbZona;
import comercial.entity.TbZonal;
import comercial.helper.Sesion;
import controlmedidores.dao.GenerarEstadisticaConsumoDAO;
import java.util.ArrayList;
import java.util.List;
import org.hibernate.Session;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import pojo.LugaresContrastacionBean;

@Service
public class GenerarEstadisticaConsumoBusiness implements GenerarEstadisticaConsumoBusinessLocal {

    @Autowired
    private GenerarEstadisticaConsumoDAO gecdao;

    @Override
    public List<TbDistrito> buscarDistritos(int provcod) throws Exception {
        Session session = null;
        List<TbDistrito> lista = null;
        try {
            session = Sesion.getSesionComercial();
            lista = gecdao.buscarDistritos(session, provcod);
        } finally {
            Sesion.cerrarSession(session);
        }
        return lista;
    }

    @Override
    public List<TbDistrito> buscarDistritosAll() throws Exception {
        Session session = null;
        List<TbDistrito> lista = null;
        try {
            session = Sesion.getSesionComercial();
            lista = gecdao.buscarDistritosAll(session);
        } finally {
            Sesion.cerrarSession(session);
        }
        return lista;
    }
    
    @Override    
    public List<TbDistrito> buscarDistritosAllSC() {
        Session session = null;
        List<TbDistrito> lista = null;
        try {
            session = Sesion.getSesionConsultasComercial();
            lista = gecdao.buscarDistritosAll(session);
        } finally {
            Sesion.cerrarSession(session);
        }
        return lista;
    }

    @Override
    public List<TbProvincia> buscarProvincias() throws Exception {
        Session session = null;
        List<TbProvincia> lista = null;
        try {
            session = Sesion.getSesionComercial();
            lista = gecdao.buscarProvincias(session);
        } finally {
            Sesion.cerrarSession(session);
        }
        return lista;
    }

    @Override
    public TbProvincia buscarProvincia(int provcod) throws Exception {
        Session session = null;
        TbProvincia tbProvincia = null;
        try {
            session = Sesion.getSesionComercial();
            tbProvincia = gecdao.buscarProvincia(session, provcod);
        } finally {
            Sesion.cerrarSession(session);
        }
        return tbProvincia;
    }

    @Override
    public List<TbZona> buscarZonasAll() throws Exception {
        Session session = null;
        List<TbZona> lista = null;
        try {
            session = Sesion.getSesionComercial();
            lista = gecdao.buscarZonasAll(session);
        } finally {
            Sesion.cerrarSession(session);
        }
        return lista;
    }

    @Override
    public List<TbVia> buscarViasAll() throws Exception {
        Session session = null;
        List<TbVia> lista = null;
        try {
            session = Sesion.getSesionComercial();
            lista = gecdao.buscarViasAll(session);;
        } finally {
            Sesion.cerrarSession(session);
        }
        return lista;
    }

    @Override
    public List<TbLocalidad> buscarLocalidadesAll() throws Exception {
        Session session = null;
        List<TbLocalidad> lista = null;
        try {
            session = Sesion.getSesionComercial();
            lista = gecdao.buscarLocalidadesAll(session);
        } finally {
            Sesion.cerrarSession(session);
        }
        return lista;
    }

    @Override
    public TbLocalidad buscarLocalidad(Long corrLocalidad) throws Exception {
        Session session = null;
        TbLocalidad lista = null;
        try {
            session = Sesion.getSesionComercial();
            lista = gecdao.buscarLocalidad(session, corrLocalidad);
        } finally {
            Sesion.cerrarSession(session);
        }
        return lista;
    }

    @Override
    public List<TbZona> buscarZonas(int provcod, int distcod) throws Exception {
        Session session = null;
        List<TbZona> lista = null;
        try {
            session = Sesion.getSesionComercial();
            lista = gecdao.buscarZonas(session, provcod, distcod);
        } finally {
            Sesion.cerrarSession(session);
        }
        return lista;
    }

    @Override
    public List<TbVia> buscarVias(int regcod, int zoncod) throws Exception {
        Session session = null;
        List<TbVia> lista = null;
        try {
            session = Sesion.getSesionComercial();
            lista = gecdao.buscarVias(session, regcod, zoncod);
        } finally {
            Sesion.cerrarSession(session);
        }
        return lista;
    }

    @Override
    public List<TbCategoria> buscarCategorias() throws Exception {
        Session session = null;
        List<TbCategoria> lista = null;
        try {
            session = Sesion.getSesionComercial();
            lista = gecdao.buscarCategorias(session);
        } finally {
            Sesion.cerrarSession(session);
        }
        return lista;
    }

    @Override
    public List<LugaresContrastacionBean> buscarLugaresContrastacion() throws Exception {
        List lista = null;
        lista = new ArrayList(1);
        lista.add(new LugaresContrastacionBean("PI", "EPS GRAU S.A."));
        lista.add(new LugaresContrastacionBean("LI", "TRIVECA"));
        return lista;
    }

    @Override
    public List<TbSectorComercial> buscarSectores(int provcod, int distcod) throws Exception {
        Session session = null;
        List<TbSectorComercial> lista = null;
        try {
            session = Sesion.getSesionComercial();
            lista = gecdao.buscarSectores(session, provcod, distcod);
        } finally {
            Sesion.cerrarSession(session);
        }
        return lista;
    }

    @Override
    public List<TbGrupo> buscarGrupos(int regcod) throws Exception {
        Session session = null;
        List<TbGrupo> lista = null;
        try {
            session = Sesion.getSesionComercial();
            lista = gecdao.buscarGrupos(session, regcod);
        } finally {
            Sesion.cerrarSession(session);
        }
        return lista;
    }

    @Override
    public List<TbSectorComercial> buscarSectoresAll() throws Exception {
        Session session = null;
        List<TbSectorComercial> lista = null;
        try {
            session = Sesion.getSesionComercial();
            lista = gecdao.buscarSectoresAll(session);
        } finally {
            Sesion.cerrarSession(session);
        }
        return lista;
    }

    @Override
    public List<TbGrupo> buscarGruposAll() throws Exception {
        Session session = null;
        List<TbGrupo> lista = null;
        try {
            session = Sesion.getSesionComercial();
            lista = gecdao.buscarGruposAll(session);
        } finally {
            Sesion.cerrarSession(session);
        }
        return lista;
    }

    @Override
    public TbDistrito buscarDistrito(TbDistritoPK tbDistritoPK) throws RuntimeException {
        TbDistrito tbDistrito = null;
        Session session = null;
        try {
            session = Sesion.getSesionComercial();
            tbDistrito = gecdao.buscarDistrito(session, tbDistritoPK);
        } finally {
            Sesion.cerrarSession(session);
        }
        return tbDistrito;
    }
    
    @Override
    public List<TbZonal> buscarZonalesAll() throws Exception {
        Session session = null;
        List<TbZonal> lista = null;
        try {
            session = Sesion.getSesionComercial();
            lista = gecdao.buscarZonalesAll(session);
        } finally {
            Sesion.cerrarSession(session);
        }
        return lista;
    }
    
    @Override
    public List<TbZonal> buscarZonalesAllSessionConsulta() throws Exception {
        Session session = null;
        List<TbZonal> lista = null;
        try { 
            session = Sesion.getSesionConsultasComercial();
            lista = gecdao.buscarZonalesAll(session);
        } finally {
            Sesion.cerrarSession(session);
        }
        return lista;
    }
    
     @Override
    public List<TbUnidadVerificacionMetrologica> buscarTiposUVM() throws Exception {
        Session session = null;
        List<TbUnidadVerificacionMetrologica> lista = null;
        try {
            session = Sesion.getSesionComercial();
            lista = gecdao.buscarTipoUVM(session);
        } finally {
            Sesion.cerrarSession(session);
        }
        return lista;
    }
}
