/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package mac.facade;

import java.math.BigDecimal;
import java.util.Date;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;

import comercial.entity.TbCompraVales;
import exceptions.ExceptionComercial;
import mac.business.VentaAguaBusinessLocal;
import mac.recurso.InfoSolicitudEmisionVales;
import mac.recurso.InfoSuministroVentaAgua;
import mac.recurso.InfoValeDespacho;
import mac.recurso.ObjetoRegistrarEmisionVales;
import mac.recurso.ObjetoRegistrarSolicitudVentaAgua;
import pojo.RecuperoMasivoVentaAgua;
import pojo.RecuperoVentaAgua;
import pojo.TableBeanBinding_RecuperosPendientes;
import to.TO_DatosDespachoAgua;
import to.TO_ObjetoTipo;

/**
 *
 * @author pjatoche
 */
public class VentaAguaFacade implements VentaAguaFacadeLocal {

    @Autowired
    private VentaAguaBusinessLocal ventaAguaBusinessLocal;

    @Override
    public void registrarSolicitudServicioVentaAgua(ObjetoRegistrarSolicitudVentaAgua orsva) throws ExceptionComercial, Exception {
        ventaAguaBusinessLocal.registrarSolicitudServicioVentaAgua(orsva);
    }

    @Override
    public List<RecuperoVentaAgua> buscarDataCompraVentaAguaRecupero(int tipoDoc, long numDocumento) {
        return ventaAguaBusinessLocal.buscarDataCompraVentaAguaRecupero(tipoDoc, numDocumento);
    }

    @Override
    public InfoSuministroVentaAgua buscarInfoSuministroVentaAgua(long numInscripcion, int idObjetoVenta) {
        return ventaAguaBusinessLocal.buscarInfoSuministroVentaAgua(numInscripcion, idObjetoVenta);
    }

    @Override
    public BigDecimal getPrecioM3EnDistritoCategoria(int idProvincia, int idDistrito, long idCategoria) {
        return ventaAguaBusinessLocal.getPrecioM3EnDistritoCategoria(idProvincia, idDistrito, idCategoria);
    }

    @Override
    public InfoSolicitudEmisionVales buscarInfoSolicitudVentaAgua(long numSolicitud) {
        return ventaAguaBusinessLocal.buscarInfoSolicitudVentaAgua(numSolicitud);
    }

    @Override
    public void registrarEmisionVales(List<ObjetoRegistrarEmisionVales> listOrev) {
        ventaAguaBusinessLocal.registrarEmisionVales(listOrev);
    }
    
    @Override
    public TO_DatosDespachoAgua buscarDatosPozoADespachar(Long idCorrPozo) {
        return ventaAguaBusinessLocal.buscarDatosPozoADespachar(idCorrPozo);
    }
    
    @Override
    public TO_DatosDespachoAgua liquidarDespachosDeAgua(Long idCorrPozo) {
        return ventaAguaBusinessLocal.liquidarDespachosDeAgua(idCorrPozo);
    }

    @Override
    public TbCompraVales buscarTbCompraValesPorVale(long idCorrVale) {
        return ventaAguaBusinessLocal.buscarTbCompraValesPorVale(idCorrVale);
    }
    
    @Override
    public String buscarValesAImprimir(Long numSolicitud) throws Exception {
        return ventaAguaBusinessLocal.buscarValesAImprimir(numSolicitud);
    }

    @Override
    public InfoValeDespacho buscarInfoValeDespacho(long numCorrVale, String dniUsuarioDespachador) {
        return ventaAguaBusinessLocal.buscarInfoValeDespacho(numCorrVale, dniUsuarioDespachador);
    }

    @Override
    public String buscarInfoZonal(long id_corr_vale) {
        return ventaAguaBusinessLocal.buscarInfoZonal(id_corr_vale);
    }

    @Override
    public void despacharValeAgua(long numCorrVale, int volumenInicial, int volumenFinal, String codigoMedidor, Date horaFinal, Date horaInicial, String observaciones, String nombreConductor,String dniConductor, Date fechaDespacho, String dniUsuarioDespachador, Boolean flagRegistroExterno) {
        ventaAguaBusinessLocal.despacharValeAgua(numCorrVale, volumenInicial, volumenFinal, codigoMedidor, horaInicial, horaFinal, observaciones, nombreConductor, dniConductor, fechaDespacho, dniUsuarioDespachador, flagRegistroExterno);
    }
    
    @Override
    public void ejecutarRecupero(long numCorrVale) {
        ventaAguaBusinessLocal.ejecutarRecupero(numCorrVale);
    }

    @Override
    public List<TableBeanBinding_RecuperosPendientes> buscarListaRecuperosPendientes(int idProvincia, int idDistrito) {
        return ventaAguaBusinessLocal.buscarListaRecuperosPendientes(idProvincia, idDistrito);
    }
    @Override
    public List<RecuperoMasivoVentaAgua> buscarListaRecuperosMasivoPendientes(int idProvincia, int idDistrito,int idCiclo) throws Exception{
        return ventaAguaBusinessLocal.buscarListaRecuperosMasivoPendientes(idProvincia, idDistrito, idCiclo);
    }
    @Override
    public List<RecuperoVentaAgua> buscarDataCompraVentaAguaRecuperoXSuministro(long numSuministro) throws Exception{
        return ventaAguaBusinessLocal.buscarDataCompraVentaAguaRecuperoXSuministro(numSuministro);
    }
    @Override
    public void ejecutarRecuperoMasivo(List<Long> listSuministros) throws Exception{
        ventaAguaBusinessLocal.ejecutarRecuperoMasivo(listSuministros);
    }
    
    @Override
    public Long getNGuiaRemision() throws Exception{
        return ventaAguaBusinessLocal.getNGuiaRemision();
    }
    
    @Override
    public List<TO_ObjetoTipo> pozosHabilitadosByProvinciaDistrito(Integer idProvincia, Integer idDistrito) {
        return ventaAguaBusinessLocal.pozosHabilitadosByProvinciaDistrito(idProvincia, idDistrito);
    }
}
