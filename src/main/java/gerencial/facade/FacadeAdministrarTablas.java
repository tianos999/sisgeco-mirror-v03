/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */

package gerencial.facade;

import comercial.entity.TbPeriodo;
import comercial.entity.TbZonal;
import comercial.entity.TbZonalCoordinadorComercial;
import comercial.entity.TbZonalJefe;
import gerencial.business.BusinessAdministrarTablasLocal;
import java.util.List;
import pojo.TableBeanBinding_IngresosDiariosPorZonal;
import to.TO_ConsumosExtras;
import to.TO_IngresosDiariosMetasPorZonales;
import to.TO_MetasZonales;

/**
 *
 * @author pk
 */
public class FacadeAdministrarTablas implements FacadeAdministrarTablasLocal{
    
    BusinessAdministrarTablasLocal businessAdministrarTablasLocal;

    public BusinessAdministrarTablasLocal getBusinessAdministrarTablasLocal() {
        return businessAdministrarTablasLocal;
    }

    public void setBusinessAdministrarTablasLocal(BusinessAdministrarTablasLocal businessAdministrarTablasLocal) {
        this.businessAdministrarTablasLocal = businessAdministrarTablasLocal;
    }
    /**********************************************************************************************************/
    
    @Override
    public TbZonalJefe registrarTbZonalJefe(TbZonalJefe tbZonalJefe) throws Exception {
        return businessAdministrarTablasLocal.registrarTbZonalJefe(tbZonalJefe);
    }
    
    @Override
    public TbZonalCoordinadorComercial registrarTbZonalCoordinadorComercial(TbZonalCoordinadorComercial tbZonalCoordinadorComercial) throws Exception {
        return businessAdministrarTablasLocal.registrarTbZonalCoordinadorComercial(tbZonalCoordinadorComercial);
    }
    
    @Override
    public void eliminarTbZonalJefe(TbZonalJefe tbZonalJefe)throws Exception{
        businessAdministrarTablasLocal.eliminarTbZonalJefe(tbZonalJefe);
    }
    
    @Override
    public void eliminarTbZonalCoordinadorComercial(TbZonalCoordinadorComercial tbZonalCoordinadorComercial)throws Exception{
        businessAdministrarTablasLocal.eliminarTbZonalCoordinadorComercial(tbZonalCoordinadorComercial);
    }
    
    @Override
    public TbZonalJefe buscarTbZonalJefe(Long idCorrTbZonalJefe) throws Exception {
        return businessAdministrarTablasLocal.buscarTbZonalJefe(idCorrTbZonalJefe);
    }
    
    @Override
    public TbZonalCoordinadorComercial buscarTbZonalCoordinadorComercial(Long idCorrTbZonalCoordinadorComercial)throws Exception{
        return businessAdministrarTablasLocal.buscarTbZonalCoordinadorComercial(idCorrTbZonalCoordinadorComercial);
    }
    
    @Override
    public TbZonal registrarTbZonal(TbZonal tbZonal)throws Exception{
        return businessAdministrarTablasLocal.registrarTbZonal(tbZonal);
    }
    
    @Override
    public void eliminarTbZonal(TbZonal tbZonal)throws Exception{
        businessAdministrarTablasLocal.eliminarTbZonal(tbZonal);
    }
    
    @Override
    public TbZonal buscarTbZonal(Long idCorrTbZonal) throws Exception {
        return businessAdministrarTablasLocal.buscarTbZonal(idCorrTbZonal);
    }
    
    @Override
    public void registrarTbPeriodo(TbPeriodo tbPeriodo)throws Exception{
        businessAdministrarTablasLocal.registrarTbPeriodo(tbPeriodo);
    }
    
    @Override
    public List<TO_MetasZonales> buscarMetasZonales(Integer mes, Integer anio)throws Exception{
        return businessAdministrarTablasLocal.buscarMetasZonales(mes, anio);
    }
    
    @Override
    public void registrarMetasZonales(Integer mes, Integer anio, List<TO_MetasZonales> listaMetas)throws Exception{
        businessAdministrarTablasLocal.registrarMetasZonales(mes, anio, listaMetas);
    }
    
    @Override
    public void actualizarMetasZonales(Integer mes, Integer anio, List<TO_MetasZonales> listaMetas)throws Exception{
        businessAdministrarTablasLocal.actualizarMetasZonales(mes, anio, listaMetas);
    }
    
    @Override
    public List<TO_ConsumosExtras> buscarConsumosExtras(Integer mes, Integer anio, Integer idProvincia, String idMotivoConsumo) throws Exception {
        return businessAdministrarTablasLocal.buscarConsumosExtras(mes, anio, idProvincia, idMotivoConsumo);
    }
    
    @Override
    public void registrarConsumosExtras(Integer mes, Integer anio, Integer idProvincia, String idMotivoConsumo, List<TO_ConsumosExtras> listaConsumos) throws Exception{
        businessAdministrarTablasLocal.registrarConsumosExtras( mes,  anio,  idProvincia, idMotivoConsumo,  listaConsumos);
    }
    
    @Override
    public TO_IngresosDiariosMetasPorZonales obtenerTO_IngresosDiariosMetasPorZonales(int anio, int mes) throws Exception{
        return this.businessAdministrarTablasLocal.obtenerTO_IngresosDiariosMetasPorZonales(anio, mes);
    }
    
    @Override
    public List<TableBeanBinding_IngresosDiariosPorZonal> obternerIngresosDiariosPorZonalDiaAnterior() throws Exception {
        return this.businessAdministrarTablasLocal.obternerIngresosDiariosPorZonalDiaAnterior();
    }
}
