/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package catastro.facade;

import catastro.business.BussinessFactibilidadLocal;
import comercial.entity.TbFactibilidad;
import comercial.entity.TbFactibilidadUu;
import comercial.entity.TbMaterialConexion;
import comercial.entity.TbOficioRpta;
import comercial.entity.TbOficioRptaDetalleServicios;
import comercial.entity.TbSolicitudDatosComplementarios;
import comercial.entity.TbSolicitudDatosComplementariosPK;
import exceptions.ExceptionAdministrarFactibilidad;
import exceptions.ExceptionComercial;
import java.util.List;
import pojo.ObjetoRegistrarFactibilidad;
import to.TO_FactibilidadPredio;
import to.TO_SuministroHeader;
import to.TO_TableBeanBinding_FactibilidadOficioRpta;

/**
 *
 * @author kelly
 */
public class FacadeFactibilidad implements FacadeFactibilidadLocal {

    private BussinessFactibilidadLocal bussinessFactibilidadLocal;

    public BussinessFactibilidadLocal getBussinessFactibilidadLocal() {
        return bussinessFactibilidadLocal;
    }

    public void setBussinessFactibilidadLocal(BussinessFactibilidadLocal bussinessFactibilidadLocal) {
        this.bussinessFactibilidadLocal = bussinessFactibilidadLocal;
    }

    @Override
    public boolean registrarFactibilidad(long numSolicitud, boolean chkNoSolicitado,ObjetoRegistrarFactibilidad objetoRegistrarFactibilidad) throws NullPointerException, IllegalArgumentException, Exception {
        return bussinessFactibilidadLocal.registrarFactibilidad(numSolicitud, chkNoSolicitado, objetoRegistrarFactibilidad);
    }

    @Override
    public List<TbMaterialConexion> getTodosMateriales() throws Exception {
        return bussinessFactibilidadLocal.getTodosMateriales();
    }

    @Override
    public TO_SuministroHeader buscarSolicitud_Fact(long num_solicitud,String idAreaConsulta) throws ExceptionAdministrarFactibilidad, Exception {
        return bussinessFactibilidadLocal.buscarSolicitud_Fact(num_solicitud,idAreaConsulta);
    }

    @Override
    public TbFactibilidad buscarFactibilidad(long numFactibilidad) throws Exception {
        return bussinessFactibilidadLocal.buscarFactibilidad(numFactibilidad);
    }

    @Override
    public TbFactibilidad buscarFactibilidadxNumSolicitud(long numSolicitud) throws Exception {
        return bussinessFactibilidadLocal.buscarFactibilidadxNumSolicitud(numSolicitud);
    }

    @Override
    public TO_TableBeanBinding_FactibilidadOficioRpta buscarFactibilidadOficioRpta(long numFactibilidad) throws ExceptionAdministrarFactibilidad, Exception {
        return bussinessFactibilidadLocal.buscarFactibilidadOficioRpta(numFactibilidad);
    }

    @Override
    public Boolean registrarPresupuestoFactibilidadAndOficioRespuesta(TbOficioRpta tbOficioRpta, List<TbOficioRptaDetalleServicios> listaOficioRptaDetalleServicios) throws Exception {
        return bussinessFactibilidadLocal.registrarPresupuestoFactibilidadAndOficioRespuesta(tbOficioRpta, listaOficioRptaDetalleServicios);
    }

    @Override
    public List<TbFactibilidadUu> getFactibilidadUu(long num_factibilidad) throws Exception {
        return bussinessFactibilidadLocal.getFactibilidadUu(num_factibilidad);
    }

    @Override
    public List<TbOficioRptaDetalleServicios> getOficioDetalle(Long num_oficio, int anio) {
        return bussinessFactibilidadLocal.getOficioDetalle(num_oficio, anio);
    }

    @Override
    public TbOficioRpta buscarActualOficioRpta(long num_solicitud) {

        return bussinessFactibilidadLocal.buscarActualOficioRpta(num_solicitud);
    }

    @Override
    public TbOficioRpta buscarActualOficioRptaNumContrato(int num_contrato) throws Exception{
        return bussinessFactibilidadLocal.buscarActualOficioRptaNumContrato(num_contrato);
    }

    @Override
    public TbOficioRpta buscarActualOficioRptaByNumSoliAndNumFactibi(long numSolicitud, long numFactibilidad) throws Exception {
        return bussinessFactibilidadLocal.buscarActualOficioRptaByNumSoliAndNumFactibi(numSolicitud, numFactibilidad);
    }

    @Override
    public Boolean verificarCaducidadFactibilidad(long num_solicitud) throws Exception {
        return bussinessFactibilidadLocal.verificarCaducidadFactibilidad(num_solicitud);
    }

    @Override
    public List<TbSolicitudDatosComplementarios> buscarTbSolicitudDatosComplementarios(Long numSolicitud) throws Exception {
        return this.bussinessFactibilidadLocal.buscarTbSolicitudDatosComplementarios(numSolicitud);
    }

    @Override
    public TbSolicitudDatosComplementarios buscarTbSolicitudDatosComplementarios(TbSolicitudDatosComplementariosPK tbSolicitudDatosComplementariosPK) throws Exception {
        return this.bussinessFactibilidadLocal.buscarTbSolicitudDatosComplementarios(tbSolicitudDatosComplementariosPK);
    }

    @Override
    public TO_SuministroHeader obtenerInfoDocumentosInvolucradosFactibilidad(Long numFactibilidad) throws ExceptionAdministrarFactibilidad, RuntimeException {
        return this.bussinessFactibilidadLocal.obtenerInfoDocumentosInvolucradosFactibilidad(numFactibilidad);
    }
    
    @Override
    public TbFactibilidad buscarFactibilidadPorNumFactibilidad(Long numFactibilidad) throws ExceptionAdministrarFactibilidad, RuntimeException {
        return this.bussinessFactibilidadLocal.buscarFactibilidadPorNumFactibilidad(numFactibilidad);
    }

    @Override
    public TO_FactibilidadPredio buscarTOPredioFactibilidad(long numFactibilidad, int idProvincia, int idDistrito, int numSector, int manzana, int lote, int subLote) throws ExceptionComercial, RuntimeException {
        return this.bussinessFactibilidadLocal.buscarTOPredioFactibilidad(numFactibilidad, idProvincia, idDistrito, numSector, manzana, lote, subLote);
    }

    @Override
    public void asignarFactibilidadAPredio(long numFactibilidad, long numPredio) throws ExceptionComercial, RuntimeException {
        bussinessFactibilidadLocal.asignarFactibilidadAPredio(numFactibilidad, numPredio);
    }
}
