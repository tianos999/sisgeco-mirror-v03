/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package catastro.business;

import comercial.entity.TbFactibilidad;
import comercial.entity.TbFactibilidadUu;
import comercial.entity.TbMaterialConexion;
import comercial.entity.TbOficioRpta;
import comercial.entity.TbOficioRptaDetalleServicios;
import comercial.entity.TbSolicitudDatosComplementarios;
import comercial.entity.TbSolicitudDatosComplementariosPK;
import comercial.entity.TbSolicitudServicioTipoUso;
import comercial.helper.Parametro;
import exceptions.ExceptionAdministrarFactibilidad;
import exceptions.ExceptionComercial;
import java.util.List;
import org.hibernate.Session;
import pojo.ObjetoRegistrarFactibilidad;
import pojo.entity.ca_TableBeanBinding_materiales_Fact;
import to.TO_FactibilidadPredio;
import to.TO_FactibilidadUnidUso;
import to.TO_SuministroHeader;
import to.TO_TableBeanBinding_FactibilidadOficioRpta;

/**
 *
 * @author kelly
 */
public interface BussinessFactibilidadLocal {

    public boolean registrarFactibilidad(long numSolicitud, boolean chkNoSolicitado, ObjetoRegistrarFactibilidad objetoRegistrarFactibilidad) throws NullPointerException, IllegalArgumentException, Exception;

    public List<TbMaterialConexion> getTodosMateriales() throws Exception;

    public TO_SuministroHeader buscarSolicitud_Fact(long num_solicitud, String idAreaConsulta) throws ExceptionAdministrarFactibilidad, Exception;

    public TbFactibilidad buscarFactibilidad(long numFactibilidad) throws Exception;

    public TbFactibilidad buscarFactibilidadxNumSolicitud(long numSolicitud) throws Exception;

    public TO_TableBeanBinding_FactibilidadOficioRpta buscarFactibilidadOficioRpta(long numFactibilidad) throws ExceptionAdministrarFactibilidad, Exception;

    public List<ca_TableBeanBinding_materiales_Fact> getMaterialesFactibilidad(long numSolicitud) throws Exception;

    public Boolean registrarPresupuestoFactibilidadAndOficioRespuesta(TbOficioRpta tbOficioRpta, List<TbOficioRptaDetalleServicios> listaOficioRptaDetalleServicios) throws Exception;

    public TbFactibilidad buscarFactibilidadPorNumSolicitud(long numSolicitud) throws Exception;

    public List<TbFactibilidadUu> getFactibilidadUu(long num_factibilidad) throws Exception;

    public List<TbOficioRptaDetalleServicios> getOficioDetalle(Long num_oficio, int anio);

    public TbOficioRpta buscarActualOficioRpta(long num_solicitud);

    public TbOficioRpta buscarActualOficioRptaNumContrato(int num_contrato) throws Exception;

    public TbOficioRpta buscarActualOficioRptaByNumSoliAndNumFactibi(long numSolicitud, long numFactibilidad) throws Exception;

    public Boolean verificarCaducidadFactibilidad(long num_solicitud) throws Exception;

    public List<TbSolicitudDatosComplementarios> buscarTbSolicitudDatosComplementarios(Long numSolicitud) throws Exception;

    public TbSolicitudDatosComplementarios buscarTbSolicitudDatosComplementarios(TbSolicitudDatosComplementariosPK tbSolicitudDatosComplementariosPK) throws Exception;

    public List<TbSolicitudServicioTipoUso> buscarTbSolicitudServicioTipoUso(Long numSolicitud) throws Exception;

//    public TbSolicitudServicioTipoUso buscarTbSolicitudServicioTipoUso(TbSolicitudServicioTipoUsoPK tbSolicitudServicioTipoUsoPK) throws Exception;

    public Long buscarNumFactibilidadPorNumSolicitud(Long numSolicitud) throws Exception;

    public List<TO_FactibilidadUnidUso> getTO_FactibilidadUus(long num_factibilidad) throws Exception;

    public TO_SuministroHeader obtenerInfoDocumentosInvolucradosFactibilidad(Long numFactibilidad) throws ExceptionAdministrarFactibilidad, RuntimeException;
    
    public TbFactibilidad buscarFactibilidadPorNumFactibilidad(Long numFactibilidad) throws ExceptionAdministrarFactibilidad, RuntimeException;

    public TO_FactibilidadPredio buscarTOPredioFactibilidad(long numFactibilidad, int idProvincia, int idDistrito, int numSector, int manzana, int lote, int subLote) throws ExceptionComercial, RuntimeException;

    public void asignarFactibilidadAPredio(long numFactibilidad, long numPredio) throws ExceptionComercial, RuntimeException;
    
    public Parametro parametroServicioSolicitadoFactibilidad(Session s, Long numSolicitud, Integer tipoServicio, Integer tipoPH) throws Exception;
    
}
