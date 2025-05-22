/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package catastro.dao;

import comercial.dao.entity.TbFactibilidadFacadeLocal;
import comercial.entity.TbFactibilidad;
import comercial.entity.TbFactibilidadAguasResiduales;
import comercial.entity.TbFactibilidadCroquis;
import comercial.entity.TbFactibilidadDatosTecnicos;
import comercial.entity.TbFactibilidadEspeciales;
import comercial.entity.TbFactibilidadMat;
import comercial.entity.TbFactibilidadPredio;
import comercial.entity.TbFactibilidadUu;
import comercial.entity.TbMaterialConexion;
import comercial.entity.TbOficioRpta;
import comercial.entity.TbOficioRptaDetalleServicios;
import comercial.entity.TbSolicitudDatosComplementarios;
import comercial.entity.TbSolicitudDatosComplementariosPK;
import comercial.entity.TbSolicitudServicioTipoUso;
import helper.PropiedadesSistema;
import java.util.ArrayList;
import java.util.List;
import org.hibernate.FetchMode;
import org.hibernate.HibernateException;
import org.hibernate.Query;
import org.hibernate.ScrollMode;
import org.hibernate.ScrollableResults;
import org.hibernate.Session;
import org.hibernate.Transaction;
import org.hibernate.criterion.Expression;
import org.hibernate.criterion.Order;
import org.hibernate.criterion.Restrictions;
import org.hibernate.transform.Transformers;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetails;
import pojo.FactibilidadNuevoServicio;
import pojo.ObjetoRegistrarFactibilidad;
import pojo.TablaTemporal;
import pojo.ca_TableBeanBinding_BuscarSolicitud_Fact;
import pojo.ca_TableBeanBinding_materiales_Fact;
import to.TO_FactibilidadUnidUso;

/**
 *
 * @author luico
 */
public class AdministrarFactibilidadDAO implements AdministrarFactibilidadDAOLocal {

    @Override
    public boolean registrarFactibilidad(Session s, ObjetoRegistrarFactibilidad objetoRegistrarFactibilidad) throws Exception {
        Boolean bandera = null;
        TbFactibilidad factibilidad=objetoRegistrarFactibilidad.getTbFactibilidad();
        List<TbFactibilidadMat> factibilidadMats=objetoRegistrarFactibilidad.getListMateriales();
        List<TbFactibilidadUu> factibilidadUus=objetoRegistrarFactibilidad.getListUnidUso();
        TbFactibilidadPredio tbFactibilidadPredio=objetoRegistrarFactibilidad.getTbFactibilidadPredio();
        TbFactibilidadEspeciales tbFactibilidadEspeciales=objetoRegistrarFactibilidad.getTbFactibilidadEspeciales();
        TbFactibilidadAguasResiduales tbFactibilidadAguasResiduales =objetoRegistrarFactibilidad.getTbFactibilidadAguasResiduales();
        TbFactibilidadDatosTecnicos tbFactibilidadDatosTecnicos =objetoRegistrarFactibilidad.getTbFactibilidadDatosTecnicos();
        TbFactibilidadCroquis tbFactibilidadCroquis =objetoRegistrarFactibilidad.getTbFactibilidadCroquis();
        Transaction tx = s.beginTransaction();
        tx.begin();
        try {
            s.save(factibilidad);
            if (!factibilidadMats.isEmpty()) {
                for (TbFactibilidadMat factibilidadMat : factibilidadMats) {
                    s.save(factibilidadMat);
                }
            }
            if (!factibilidadUus.isEmpty()) {
                for (TbFactibilidadUu tbFactibilidadUu : factibilidadUus) {
                    s.save(tbFactibilidadUu);
                }   
            }
            tbFactibilidadPredio.setNumFactibilidad(factibilidad.getNumFactibilidad());
            s.save(tbFactibilidadPredio);
            tbFactibilidadEspeciales.setNumFactibilidad(factibilidad.getNumFactibilidad());
            s.save(tbFactibilidadEspeciales);
            tbFactibilidadAguasResiduales.setNumFactibilidad(factibilidad.getNumFactibilidad());
            s.save(tbFactibilidadAguasResiduales);
            tbFactibilidadDatosTecnicos.setNumFactibilidad(factibilidad.getNumFactibilidad());
            s.save(tbFactibilidadDatosTecnicos);
            tbFactibilidadCroquis.setNumFactibilidad(factibilidad.getNumFactibilidad());
            s.save(tbFactibilidadCroquis);
            s.flush();
            tx.commit();
            bandera = true;
        } catch (Exception e) {
            verlog.warn("AdministrarFactibilidadDAO-------->" + e.getMessage());
            if (tx != null) {
                tx.rollback();
            }
            String message = e.getMessage();
            String contenido = "duplicate";
            if (message.contains(contenido)) {
                throw new RuntimeException("YA EXITE UNA FACTIBILIDAD CON LA SOLICITUD " + factibilidad.getTbSolicitudServicio().getNumSolicitud());
            }
            throw e;
        }
        return bandera;
    }

    @Override
    public List<TbMaterialConexion> buscarTodosMateriales(Session s) throws Exception {
        List<TbMaterialConexion> lista = null;
        try {

            Query query = s.createQuery("FROM TbMaterialConexion");
            if (query.list() != null) {
                lista = query.list();
            }
        } catch (Exception e) {
            verlog.warn("AdministrarFactibilidadDAO-------->" + e.getMessage());
            throw e;
        }
        return lista;
    }

    @Override
    public ca_TableBeanBinding_BuscarSolicitud_Fact buscarSolicitud_Fact(Session s, long num_solicitud) throws Exception {
        List<ca_TableBeanBinding_BuscarSolicitud_Fact> lista = null;
        try {

            Query consulta = s.getNamedQuery("ca_TableBeanBinding_BuscarSolicitud_Fact.getdatosSolic_Fact").setLong(0, num_solicitud);
            if (consulta.list() != null) {
                lista = consulta.list();
            }
        } catch (Exception e) {
            verlog.warn("AdministrarFactibilidadDAO-------->" + e.getMessage());
            throw e;
        }
        if (lista.size() > 0) {
            return lista.get(0);
        } else {
            return null;
        }
    }

    @Override
    public TbFactibilidad buscarFactibilidad(Session s, long numFactibilidad) throws RuntimeException {

        TbFactibilidad factibilidad = null;
        try {
//            factibilidad = (TbFactibilidad) s.createCriteria(TbFactibilidad.class).setFetchMode("tbSolicitudServicio", FetchMode.JOIN).add(Expression.eq("numFactibilidad", numFactibilidad)).uniqueResult();
            factibilidad = (TbFactibilidad) s.createCriteria(TbFactibilidad.class).setFetchMode("tbSolicitudServicio", FetchMode.JOIN).add(Restrictions.eq("numFactibilidad", numFactibilidad)).uniqueResult();
        } catch (RuntimeException e) {
            verlog.warn("AdministrarFactibilidadDAO-------->" + e.getMessage());
            throw e;
        }
        return factibilidad;
    }

    @Override
    public TbFactibilidad buscarFactibilidadxSolicitud(Session s, long numSolicitud) throws RuntimeException {
        return factibilidadFacadeLocal.buscarFactiblidad(s, numSolicitud);
    }

    @Override
    public Long buscarNumFactibilidadPorNumSolicitud(Session s, Long numSolicitud) throws HibernateException {
        Long numFactibilidad = null;

        try {
            Query query = s.createSQLQuery("SELECT num_factibilidad FROM tb_factibilidad WHERE num_solicitud = ? and flag_anulada = false order by num_factibilidad desc limit 1").setParameter(0, numSolicitud);
            if (query.uniqueResult() != null) {
                numFactibilidad = Long.parseLong(query.uniqueResult().toString());
            }

        } catch (HibernateException e) {
            verlog.warn("AdministrarFactibilidadDAO-------->" + e.getMessage());
            throw e;
        }

        return numFactibilidad;
    }

    @Override
    public List<ca_TableBeanBinding_materiales_Fact> buscarMaterialesFactibilidad(Session s, long numSolicitud) throws Exception {
        List<ca_TableBeanBinding_materiales_Fact> lista = null;
        try {
            Query consulta = s.getNamedQuery("ca_TableBeanBinding_materiales_Fact.getdatosMateriales_Fact").setLong(0, numSolicitud);
            if (consulta.list() != null) {
                lista = consulta.list();
            }
        } catch (Exception e) {
            verlog.warn("AdministrarFactibilidadDAO-------->" + e.getMessage());
            throw e;
        }
        if (lista.size() > 0) {
            return lista;
        } else {
            return null;
        }
    }

    @Override
    public List<TbFactibilidadUu> buscarFactibilidadUu(Session s, long num_factibilidad) throws Exception {
        List<TbFactibilidadUu> lista = null;
        try {
            Query consulta = s.createQuery("from TbFactibilidadUu as o where o.tbFactibilidad.numFactibilidad=? ").setLong(0, num_factibilidad);
            if (consulta.list() != null) {
                lista = consulta.list();
            }
        } catch (Exception e) {
            verlog.warn("AdministrarFactibilidadDAO-------->" + e.getMessage());
            throw e;
        }
        if (lista.size() > 0) {
            return lista;
        } else {
            return null;
        }
    }

    @Override
    public List<TO_FactibilidadUnidUso> buscarTO_FactibilidadUus(Session s, long num_factibilidad) throws Exception {
        List<TO_FactibilidadUnidUso> lista = null;
        ScrollableResults scroll = null;
        try {
            Query query = s.createSQLQuery("SELECT id_categoria_tarifaria_t, id_ciiu_t, flag_temporal, duracion FROM tb_factibilidad_uu WHERE num_factibilidad=? ").setLong(0, num_factibilidad);
            scroll = query.scroll(ScrollMode.FORWARD_ONLY);
            if (scroll != null) {
                lista = new ArrayList<TO_FactibilidadUnidUso>(0);
                lista.clear();
                while (scroll.next()) {
                    TO_FactibilidadUnidUso tO_FactibilidadUnidUso = new TO_FactibilidadUnidUso();
                    tO_FactibilidadUnidUso.setIdCategoria(Short.parseShort(scroll.get()[0].toString()));
                    tO_FactibilidadUnidUso.setIdCiiu(scroll.get()[1] == null ? null : scroll.get()[1].toString());
                    tO_FactibilidadUnidUso.setFlagTemporal(Boolean.parseBoolean(scroll.get()[2].toString()));
                    tO_FactibilidadUnidUso.setDuracion(Integer.parseInt(scroll.get()[3].toString()));
                    lista.add(tO_FactibilidadUnidUso);
                }
            }
        } catch (Exception e) {
            verlog.warn("AdministrarFactibilidadDAO-------->" + e.getMessage());
            throw e;
        }
        return lista;
    }

    @Override
    public Boolean registrarPresupuestoFactibilidadAndOficioRespuesta(Session s, TbOficioRpta tbOficioRpta, List<TbOficioRptaDetalleServicios> listaOficioRptaDetalleServicios) throws Exception {
        Boolean bandera = null;
        Transaction transaccion = null;
        try {
            transaccion = s.beginTransaction();
            transaccion.begin();

            TablaTemporal tablaTemporal = (TablaTemporal) s.getNamedQuery("TablaTemporal.CreaTablaTemp").setString(0, SecurityContextHolder.getContext().getAuthentication() != null ? ((UserDetails) SecurityContextHolder.getContext().getAuthentication().getPrincipal()).getUsername() : "TestPrueba").setString(1, PropiedadesSistema.getIp()).setString(2, PropiedadesSistema.getHost()).uniqueResult();


            s.persist(tbOficioRpta);
            s.flush();
            for (TbOficioRptaDetalleServicios temp : listaOficioRptaDetalleServicios) {
                temp.setTbOficioRpta(tbOficioRpta);
                s.persist(temp);
            }
            s.flush();
            transaccion.commit();
            bandera = true;

        } catch (Exception e) {
            verlog.warn("AdministrarFactibilidadDAO-------->" + e.getMessage());
            if (transaccion != null) {
                transaccion.rollback();
            }
            throw e;
        }
        return bandera;
    }

    @Override
    public TbFactibilidad buscarFactibilidadPorNumSolicitud(Session s, long numSolicitud) throws Exception {
        TbFactibilidad tbFactibilidad = null;
        try {
            tbFactibilidad = (TbFactibilidad) s.createCriteria(TbFactibilidad.class).add(Restrictions.eq("flagAnulada", false)).setFetchMode("tbSolicitudServicio", FetchMode.JOIN).add(Expression.eq("tbSolicitudServicio.numSolicitud", numSolicitud)).uniqueResult();
        } catch (Exception e) {
            verlog.warn("AdministrarFactibilidadDAO-------->" + e.getMessage());
        }
        return tbFactibilidad;
    }

    @Override
    public List<TbOficioRptaDetalleServicios> buscarOficioDetalle(Session s, Long num_oficio, int anio) {
        List<TbOficioRptaDetalleServicios> lista = null;
        try {
            lista = s.createCriteria(TbOficioRptaDetalleServicios.class).setFetchMode("tbOficioRpta", FetchMode.JOIN).setFetchMode("tbServicio", FetchMode.JOIN).add(Expression.eq("tbOficioRpta.tbOficioRptaPK.oficioNumero", num_oficio)).add(Expression.eq("tbOficioRpta.tbOficioRptaPK.oficioAnio", anio)).list();//s.createQuery("from TbOficioRptaDetalleServicios as o  where o.tbOficioRpta.tbOficioRptaPK.oficioNumero=? and o.tbOficioRpta.tbOficioRptaPK.oficioAnio=?").setLong(0, num_oficio).setInteger(1, anio);
            
        } catch (Exception e) {
            verlog.warn("AdministrarFactibilidadDAO-------->" + e.getMessage());
        }
        return lista;
    }

    @Override
    public TbOficioRpta buscarActualOficioRpta(Session s, long num_solicitud) {
        List<TbOficioRpta> lista = null;
        TbOficioRpta obj = null;
        try {
            Query consulta = s.createQuery("from TbOficioRpta as o  where o.tbSolicitudServicio.numSolicitud=? and o.flagAnulado = false order by o.tbOficioRptaPK.oficioNumero desc ").setLong(0, num_solicitud);
            if (consulta.list() != null) {
                lista = consulta.list();
                if (lista.size() > 0) {
                    obj = lista.get(0);
                }
            }


        } catch (Exception e) {
//            verlog.warn("AdministrarFactibilidadDAO-------->" + e.getMessage());
        }
        return obj;
    }

    @Override
    public TbOficioRpta buscarActualOficioRptaNumContrato(Session s, int num_contrato) throws Exception{
        List<TbOficioRpta> lista = null;
        TbOficioRpta tbOficioRpta = null;
        tbOficioRpta = (TbOficioRpta) s.createCriteria(TbOficioRpta.class).add(Restrictions.eq("flagAnulado", false)).
                    setFetchMode("tbFactibilidad", FetchMode.JOIN).
                    setFetchMode("tbContratoSuministro", FetchMode.JOIN).
                    add(Expression.eq("tbContratoSuministro.idCorrNumContrato", num_contrato)).uniqueResult();
        return tbOficioRpta;
    }

    @Override
    public TbOficioRpta buscarActualOficioRptaByNumSoliAndNumFactibi(Session s, long numSolicitud, long numFactibilidad) throws Exception {
        List<TbOficioRpta> lista = null;
        TbOficioRpta obj = null;
        try {
            Query consulta = s.createQuery("from TbOficioRpta as o  where o.tbSolicitudServicio.numSolicitud=? and o.tbFactibilidad.numFactibilidad=? and o.flagAnulado = false and o.tbFactibilidad.flagAnulada = false order by o.tbOficioRptaPK.oficioNumero desc ").setLong(0, numSolicitud).setLong(1, numFactibilidad);
            if (consulta.list() != null) {
                lista = consulta.list();
                if (lista.size() > 0) {
                    obj = lista.get(0);
                }
            }
        } catch (Exception e) {
//            verlog.warn("AdministrarFactibilidadDAO-------->" + e.getMessage());
            throw e;
        }
        return obj;
    }

    @Override
    public TbSolicitudDatosComplementarios buscarTbSolicitudDatosComplementarios(Session s, TbSolicitudDatosComplementariosPK tbSolicitudDatosComplementariosPK) throws Exception {
        TbSolicitudDatosComplementarios tbSolicitudDatosComplementarios = null;
        try {
            tbSolicitudDatosComplementarios = (TbSolicitudDatosComplementarios) s.createQuery("FROM TbSolicitudDatosComplementarios as o where o.tbSolicitudDatosComplementariosPK.numSolicitud=? and o.tbSolicitudDatosComplementariosPK.idTipoComplementoSolicitudT=?").setLong(0, tbSolicitudDatosComplementariosPK.getNumSolicitud()).setString(1, tbSolicitudDatosComplementariosPK.getIdTipoComplementoSolicitudT()).uniqueResult();
        } catch (Exception e) {
//            verlog.warn("AdministrarFactibilidadDAO-------->" + e.getMessage());
            throw e;
        }
        return tbSolicitudDatosComplementarios;
    }

    @Override
    public List<TbSolicitudDatosComplementarios> buscarTbSolicitudDatosComplementarios(Session s, Long numSolicitud) throws Exception {
        List<TbSolicitudDatosComplementarios> lista = null;
        try {
            Query consulta = s.createQuery("FROM TbSolicitudDatosComplementarios as o where o.tbSolicitudDatosComplementariosPK.numSolicitud=?").setLong(0, numSolicitud);
            if (consulta.list() != null) {
                lista = consulta.list();
            }
        } catch (Exception e) {
//            verlog.warn("AdministrarFactibilidadDAO-------->" + e.getMessage());
            throw e;
        }
        return lista;
    }

    
//    @Override
//    public TbSolicitudServicioTipoUso buscarTbSolicitudServicioTipoUso(Session s, TbSolicitudServicioTipoUsoPK tbSolicitudServicioTipoUsoPK) throws Exception {
//        TbSolicitudServicioTipoUso tbSolicitudServicioTipoUso = null;
//        try {
//            tbSolicitudServicioTipoUso = (TbSolicitudServicioTipoUso) s.createQuery("FROM TbSolicitudServicioTipoUso as o where o.tbSolicitudServicioTipoUsoPK.numSolicitud=?").setLong(0, tbSolicitudServicioTipoUsoPK.getNumSolicitud()).uniqueResult();
//        } catch (Exception e) {
////            verlog.warn("AdministrarFactibilidadDAO-------->" + e.getMessage());
//            throw e;
//        }
//        return tbSolicitudServicioTipoUso;
//    }

    @Override
    public List<TbSolicitudServicioTipoUso> buscarTbSolicitudServicioTipoUso(Session s, Long numSolicitud) throws Exception {
        List<TbSolicitudServicioTipoUso> lista = null;
        try {
            Query consulta = s.createQuery("FROM TbSolicitudDatosComplementarios as o where o.tbSolicitudDatosComplementariosPK.numSolicitud=?").setLong(0, numSolicitud);
            if (consulta.list() != null) {
                lista = consulta.list();
            }
        } catch (Exception e) {
//            verlog.warn("AdministrarFactibilidadDAO-------->" + e.getMessage());
            throw e;
        }
        return lista;
    }
    
    @Override
    public FactibilidadNuevoServicio buscarInfoDocumentosInvolucradosFactibilidad(Session s, Long numFactibilidad) throws HibernateException {
        FactibilidadNuevoServicio fns = null;
        try {
            fns = (FactibilidadNuevoServicio) s.createSQLQuery("select * from sp_cat_getinfodocumentosinvolucradosdefactibilidad(?)").setLong(0, numFactibilidad).setResultTransformer(Transformers.aliasToBean(FactibilidadNuevoServicio.class)).uniqueResult();
        } catch (HibernateException e) {
//            verlog.warn("AdministrarFactibilidadDAO-------->" + e.getMessage());
            throw e;
        }
        return fns;
    }
    
    @Override
    public TbFactibilidad buscarFactibilidadPorNumFactibilidad(Session s, Long numFactibilidad) throws HibernateException {
        TbFactibilidad fact = null;
        try {
            fact = (TbFactibilidad)s.getNamedQuery("TbFactibilidad.findByNumFactibilidad").setLong("numFactibilidad", numFactibilidad).uniqueResult();
        } catch (HibernateException e) {
//            verlog.warn("AdministrarFactibilidadDAO-------->" + e.getMessage());
            throw e;
        }
        return fact;
    }
    //-----------------------------------------------------------------------------
    TbFactibilidadFacadeLocal factibilidadFacadeLocal;

    public TbFactibilidadFacadeLocal getFactibilidadFacadeLocal() {
        return factibilidadFacadeLocal;
    }

    public void setFactibilidadFacadeLocal(TbFactibilidadFacadeLocal factibilidadFacadeLocal) {
        this.factibilidadFacadeLocal = factibilidadFacadeLocal;
    }
  private static Logger verlog = LoggerFactory.getLogger(AdministrarFactibilidadDAO.class);
}
