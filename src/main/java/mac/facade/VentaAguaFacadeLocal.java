/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package mac.facade;

import java.math.BigDecimal;
import java.util.Date;
import java.util.List;

import comercial.entity.TbCompraVales;
import exceptions.ExceptionComercial;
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
public interface VentaAguaFacadeLocal {

    public void registrarSolicitudServicioVentaAgua(ObjetoRegistrarSolicitudVentaAgua orsva) throws ExceptionComercial, Exception;

    public List<RecuperoVentaAgua> buscarDataCompraVentaAguaRecupero(int tipoDoc, long numDocumento);

    public InfoSuministroVentaAgua buscarInfoSuministroVentaAgua(long numInscripcion, int idObjetoVenta);

    public BigDecimal getPrecioM3EnDistritoCategoria(int idProvincia, int idDistrito, long idCategoria);

    public InfoSolicitudEmisionVales buscarInfoSolicitudVentaAgua(long numSolicitud);

    public void registrarEmisionVales(List<ObjetoRegistrarEmisionVales> listOrev);
    
    public TO_DatosDespachoAgua buscarDatosPozoADespachar(Long idCorrPozo) ;
    
    public TO_DatosDespachoAgua liquidarDespachosDeAgua(Long idCorrPozo);

    public TbCompraVales buscarTbCompraValesPorVale(long idCorrVale);
    
    public String buscarValesAImprimir(Long numSolicitud) throws Exception;

    public InfoValeDespacho buscarInfoValeDespacho(long numCorrVale, String dniUsuarioDespachador);
    
    public String buscarInfoZonal(long id_corr_vale);

    public void despacharValeAgua(long numCorrVale, int volumenInicial, int volumenFinal, String codigoMedidor, Date horaInicial, Date horaFinal, String observaciones, String nombreConductor, String dniConductor, Date fechaDespacho, String dniUsuarioDespachador, Boolean flagRegistroExterno);

    public void ejecutarRecupero(long codigoVenta);
    
    public List<TableBeanBinding_RecuperosPendientes> buscarListaRecuperosPendientes(int idProvincia, int idDistrito);
    
    public List<RecuperoMasivoVentaAgua> buscarListaRecuperosMasivoPendientes(int idProvincia, int idDistrito,int idCiclo) throws Exception;
    
    public List<RecuperoVentaAgua> buscarDataCompraVentaAguaRecuperoXSuministro(long numSuministro) throws Exception;
    
    public void ejecutarRecuperoMasivo(List<Long> listSuministros) throws Exception;
    
    public Long getNGuiaRemision() throws Exception;
    
    public List<TO_ObjetoTipo> pozosHabilitadosByProvinciaDistrito(Integer idProvincia, Integer idDistrito);

}
