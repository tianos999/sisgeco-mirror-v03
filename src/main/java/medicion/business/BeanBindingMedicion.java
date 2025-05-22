/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package medicion.business;

import comercial.entity.TbCicloMedicion;
import comercial.entity.TbCicloMedicionPK;
import comercial.entity.TbGrupo;
import comercial.entity.TbMedicionCodigos;
import comercial.entity.TbRutaLectura;
import comercial.entity.TbSecuenciaLectura;
import comercial.helper.Parametro;
import comercial.helper.Sesion;
import java.util.ArrayList;
import java.util.List;
import medicion.dao.BeanBindingMedicionDAOLocal;
import org.hibernate.Session;
import pojo.TableBeanBinding_SuministrosSinMedidoresCateNoDomestica;
import pojo.me_TableBeanBinding_CicloMedicionAbiertos;
import pojo.me_TableBeanBinding_notificaciones_consumos_altos;
import to.TO_Grupo;

/**
 *
 * @author pablojesus
 */
public class BeanBindingMedicion implements BeanBindingMedicionLocal {

    @Override 
    public List<TableBeanBinding_SuministrosSinMedidoresCateNoDomestica> getListaSuministroSinMedidorCateNoDomestica(Integer idProvincia, Integer idDistrito,int id_ciclo) throws Exception {
        Session s = null;
        List<TableBeanBinding_SuministrosSinMedidoresCateNoDomestica> lista = null;
        try {
            s = Sesion.getSesionComercial();
            return beanBindingMedicionDAOLocal.getListaSuministroSinMedidorCateNoDomestica(s, idProvincia, idDistrito,id_ciclo);
        } finally {
            Sesion.cerrarSession(s);
        }
    }

    @Override
    public List<TO_Grupo> listarTbGrupoByProvinciaDistrito(int idProvincia, int idDistrito) throws Exception {
        Session s = null;
        List<TO_Grupo> lista = null;
        try {
            s = Sesion.getSesionComercial();
            lista = beanBindingMedicionDAOLocal.listarTbGrupoByProvinciaDistrito(s, idProvincia, idDistrito);
        } finally {
            Sesion.cerrarSession(s);
        }
        return lista;
    }

    @Override
    public List<TbGrupo> listarTbGrupos() throws Exception {
        Session s = null;
        List<TbGrupo> lista = null;
        try {
            s = Sesion.getSesionComercial();
            lista = beanBindingMedicionDAOLocal.listarTbGrupos(s);
        } finally {
            Sesion.cerrarSession(s);
        }
        return lista;
    }

    @Override
    public List<TbRutaLectura> listaRutasLecturas(int idProvincia, int idDistrito) throws Exception {
        Session s = null;
        List<TbRutaLectura> lista = null;
        try {
            s = Sesion.getSesionComercial();
            lista = beanBindingMedicionDAOLocal.listaRutasLecturas(s, idProvincia, idDistrito);
        } finally {
            Sesion.cerrarSession(s);
        }
        return lista;
    }

    @Override
    public TbRutaLectura buscarRutaLectura(int numCorrelRuta) throws RuntimeException {
        Session s = null;
        TbRutaLectura lectura = null;
        try {
            s = Sesion.getSesionComercial();
            lectura = beanBindingMedicionDAOLocal.buscarRutaLectura(s, numCorrelRuta);
        } finally {
            Sesion.cerrarSession(s);
        }
        return lectura;
    }

    @Override
    public Integer cantSecuencia_RutaLectura(int numCorre_RutLect) throws Exception {
        Session s = null;
        Integer i = null;
        try {
            s = Sesion.getSesionComercial();
            i = beanBindingMedicionDAOLocal.cantSecuencia_RutaLectura(s, numCorre_RutLect);
        } finally {
            Sesion.cerrarSession(s);
        }
        return i;
    }

    @Override
    public List<me_TableBeanBinding_CicloMedicionAbiertos> listaCiclosMedicionAbiertos(int idProvincia, int idDistrito) throws Exception {
        Session s = null;
        List<me_TableBeanBinding_CicloMedicionAbiertos> lista = null;
        try {
            s = Sesion.getSesionComercial();
            lista = beanBindingMedicionDAOLocal.listaCiclosMedicionAbiertos(s, idProvincia, idDistrito);
        } finally {
            Sesion.cerrarSession(s);
        }
        return lista;

    }

    @Override
    public List<me_TableBeanBinding_notificaciones_consumos_altos> listaNotificaciones_Consumos_Altos(String fecha, int idProvincia, int idDistrito, int idCiclo, int idSector, int idManzana) throws Exception {
        Session s = null;
        List<me_TableBeanBinding_notificaciones_consumos_altos> lista = null;
        try {
            s = Sesion.getSesionComercial();
            lista = beanBindingMedicionDAOLocal.listaNotificaciones_Consumos_Altos(s, fecha, idProvincia, idDistrito, idCiclo, idSector, idManzana);

        } finally {
            Sesion.cerrarSession(s);
        }
        return lista;
    }

    //-----------------------------------------------------------------------------------------------------------------------------------------------------------------
    public void setBeanBindingMedicionDAOLocal(BeanBindingMedicionDAOLocal beanBindingMedicionDAOLocal) {
        this.beanBindingMedicionDAOLocal = beanBindingMedicionDAOLocal;
    }

    public BeanBindingMedicionDAOLocal getBeanBindingMedicionDAOLocal() {
        return beanBindingMedicionDAOLocal;
    }
    private BeanBindingMedicionDAOLocal beanBindingMedicionDAOLocal;

    @Override
    public TbCicloMedicion buscarCicloMedicion(TbCicloMedicionPK tbCicloMedicionPK) throws RuntimeException {
        Session s = null;
        TbCicloMedicion cicloMedicion = null;
        try {
            s = Sesion.getSesionComercial();
            cicloMedicion = beanBindingMedicionDAOLocal.buscarCicloMedicion(s, tbCicloMedicionPK);;
        } finally {
            Sesion.cerrarSession(s);
        }
        return cicloMedicion;
    }

    @Override
    public TbSecuenciaLectura buscar_TbSecuenciaLectura(long num_inscripcion) throws Exception {
        Session s = null;
        TbSecuenciaLectura secuenciaLectura = null;
        try {
            s = Sesion.getSesionComercial();
            secuenciaLectura = beanBindingMedicionDAOLocal.buscar_TbSecuenciaLectura(s, num_inscripcion);
        } finally {
            Sesion.cerrarSession(s);
        }
        return secuenciaLectura;
    }
    @Override
    public List<TbMedicionCodigos> buscarImpedimentosLecturaMedicion() throws RuntimeException {
        Session session = null;
        List<TbMedicionCodigos> lista;
        List<TbMedicionCodigos> listaImpedimentos = new ArrayList<TbMedicionCodigos>(1);
        try {
            session = Sesion.getSesionReporte();
            lista = session.getNamedQuery("TbMedicionCodigos.findAll").list();
            for (TbMedicionCodigos tbMedicionCodigos : lista) {
                if (tbMedicionCodigos.getImpedimento() || tbMedicionCodigos.getId()==Parametro.idTipoLectura_MEDIDOR_INVERTIDO.getInt()){
                    if(tbMedicionCodigos.getFlagHabilitado()){
                        listaImpedimentos.add(tbMedicionCodigos);
                    }
                }
            }
        } finally {
            Sesion.cerrarSession(session);
        }
        return listaImpedimentos;
    }
    
    @Override
    public List<TbMedicionCodigos> buscarObservacionesLecturaMedicion() throws RuntimeException {
        Session session = null;
        List<TbMedicionCodigos> lista;
        List<TbMedicionCodigos> listaObservaciones = new ArrayList<TbMedicionCodigos>(1);
        try {
            session = Sesion.getSesionReporte();
            lista = session.getNamedQuery("TbMedicionCodigos.findAll").list();
            for (TbMedicionCodigos tbMedicionCodigos : lista) {
                if (tbMedicionCodigos.getObservacion()){
                    if(tbMedicionCodigos.getFlagHabilitado()){
                        listaObservaciones.add(tbMedicionCodigos);
                    }
                }
            }
        } finally {
            Sesion.cerrarSession(session);
        }
        return listaObservaciones;
    }
    
    @Override
    public List<TbMedicionCodigos> buscarTiposLecturaMedicion() throws RuntimeException {
        Session session = null;
        List<TbMedicionCodigos> lista;
        List<TbMedicionCodigos> listaLecturaNormal = new ArrayList<TbMedicionCodigos>(1);
        try {
            session = Sesion.getSesionReporte();
            lista = session.getNamedQuery("TbMedicionCodigos.findAll").list();
            for (TbMedicionCodigos tbMedicionCodigos : lista) {
                if (tbMedicionCodigos.getNormal()){
                    if(tbMedicionCodigos.getFlagHabilitado()){
                        listaLecturaNormal.add(tbMedicionCodigos);
                    }
                }
            }
        } finally {
            Sesion.cerrarSession(session);
        }
        return listaLecturaNormal;
    }
}
