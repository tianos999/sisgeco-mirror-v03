/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package catastro.dao;

import comercial.entity.TbFactibilidad;
import comercial.entity.TbFactibilidadUu;
import comercial.entity.TbMaterialConexion;
import comercial.entity.TbOficioRpta;
import comercial.entity.TbOficioRptaDetalleServicios;
import comercial.entity.TbSolicitudDatosComplementarios;
import comercial.entity.TbSolicitudDatosComplementariosPK;
import comercial.entity.TbSolicitudServicioTipoUso;
import java.util.List;
import org.hibernate.HibernateException;
import org.hibernate.Session;
import pojo.FactibilidadNuevoServicio;
import pojo.ObjetoRegistrarFactibilidad;
import pojo.entity.ca_TableBeanBinding_BuscarSolicitud_Fact;
import pojo.entity.ca_TableBeanBinding_materiales_Fact;
import to.TO_FactibilidadUnidUso;

/**
 *
 * @author Kelly
 */
public interface AdministrarFactibilidadDAOLocal {

    public boolean registrarFactibilidad(Session s, ObjetoRegistrarFactibilidad objetoRegistrarFactibilidad) throws Exception;

    public List<TbMaterialConexion> buscarTodosMateriales(Session s) throws Exception;

    public ca_TableBeanBinding_BuscarSolicitud_Fact buscarSolicitud_Fact(Session s, long num_solicitud) throws Exception;

    public TbFactibilidad buscarFactibilidad(Session s, long numFactibilidad) throws RuntimeException;

    public List<ca_TableBeanBinding_materiales_Fact> buscarMaterialesFactibilidad(Session s, long numSolicitud) throws Exception;

    public Boolean registrarPresupuestoFactibilidadAndOficioRespuesta(Session s, TbOficioRpta tbOficioRpta, List<TbOficioRptaDetalleServicios> listaOficioRptaDetalleServicios) throws Exception;

    public TbFactibilidad buscarFactibilidadxSolicitud(Session s, long numSolicitud) throws RuntimeException;

    public TbFactibilidad buscarFactibilidadPorNumSolicitud(Session s, long numSolicitud) throws Exception;

    public List<TbFactibilidadUu> buscarFactibilidadUu(Session s, long num_factibilidad) throws Exception;

    public List<TbOficioRptaDetalleServicios> buscarOficioDetalle(Session s, Long num_oficio, int anio);

    public TbOficioRpta buscarActualOficioRpta(Session s, long num_solicitud);

    public TbOficioRpta buscarActualOficioRptaNumContrato(Session s, int num_contrato) throws Exception;

    public TbOficioRpta buscarActualOficioRptaByNumSoliAndNumFactibi(Session s, long numSolicitud, long numFactibilidad) throws Exception;

    public TbSolicitudDatosComplementarios buscarTbSolicitudDatosComplementarios(Session s, TbSolicitudDatosComplementariosPK tbSolicitudDatosComplementariosPK) throws Exception;

    public List<TbSolicitudDatosComplementarios> buscarTbSolicitudDatosComplementarios(Session s, Long numSolicitud) throws Exception;

//    public TbSolicitudServicioTipoUso buscarTbSolicitudServicioTipoUso(Session s, TbSolicitudServicioTipoUsoPK tbSolicitudServicioTipoUsoPK) throws Exception;

    public List<TbSolicitudServicioTipoUso> buscarTbSolicitudServicioTipoUso(Session s, Long numSolicitud) throws Exception;
    
    public FactibilidadNuevoServicio buscarInfoDocumentosInvolucradosFactibilidad(Session s, Long numFactibilidad) throws HibernateException;
    
    public TbFactibilidad buscarFactibilidadPorNumFactibilidad(Session s, Long numFactibilidad) throws HibernateException ;

    public Long buscarNumFactibilidadPorNumSolicitud(Session s, Long numSolicitud) throws HibernateException;

    public List<TO_FactibilidadUnidUso> buscarTO_FactibilidadUus(Session s, long num_factibilidad) throws Exception;
}
