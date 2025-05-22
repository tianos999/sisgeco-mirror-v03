/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */

package gerencial.delegate;

import comercial.entity.TbPeriodo;
import comercial.entity.TbZonal;
import comercial.entity.TbZonalCoordinadorComercial;
import comercial.entity.TbZonalJefe;
import gerencial.facade.FacadeAdministrarTablasLocal;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import pojo.TableBeanBinding_Cobranza_Actual;
import pojo.TableBeanBinding_IngresosDiariosPorZonal;
import recaudacion.facade.FacadeBeanBindingRecaudacionLocal;
import to.TO_ConsumosExtras;
import to.TO_IngresosDiariosMetasPorZonales;
import to.TO_MetasZonales;

/**
 *
 * @author pk
 */
public class DelegateGerencial {

    private FacadeAdministrarTablasLocal facadeAdministrarTablasLocal;
    @Autowired
    private FacadeBeanBindingRecaudacionLocal facadeBeanBindingRecaudacionLocal;

    public FacadeAdministrarTablasLocal getFacadeAdministrarTablasLocal() {
        return facadeAdministrarTablasLocal;
    }
    
    public void setFacadeAdministrarTablasLocal(FacadeAdministrarTablasLocal facadeAdministrarTablasLocal) {
        this.facadeAdministrarTablasLocal = facadeAdministrarTablasLocal;
    }       
    
    /**********************************************************************************************************/
    
    public TbZonalJefe registrarTbZonalJefe(TbZonalJefe tbZonalJefe)throws Exception{
        return facadeAdministrarTablasLocal.registrarTbZonalJefe(tbZonalJefe);
    }    
    
    public TbZonalCoordinadorComercial registrarTbZonalCoordinadorComercial(TbZonalCoordinadorComercial tbZonalCoordinadorComercial)throws Exception{
        return facadeAdministrarTablasLocal.registrarTbZonalCoordinadorComercial(tbZonalCoordinadorComercial);
    }    
    
    public void eliminarTbZonalJefe(TbZonalJefe tbZonalJefe)throws Exception{
        facadeAdministrarTablasLocal.eliminarTbZonalJefe(tbZonalJefe);
    }
    
    public void eliminarTbZonalCoordinadorComercial(TbZonalCoordinadorComercial tbZonalCoordinadorComercial)throws Exception{
        facadeAdministrarTablasLocal.eliminarTbZonalCoordinadorComercial(tbZonalCoordinadorComercial);
    }    
    
    public TbZonalJefe buscarTbZonalJefe(Long idCorrTbZonalJefe)throws Exception{
        return facadeAdministrarTablasLocal.buscarTbZonalJefe(idCorrTbZonalJefe);
    }
    
    public TbZonalCoordinadorComercial buscarTbZonalCoordinadorComercial(Long idCorrTbZonalCoordinadorComercial)throws Exception{
        return facadeAdministrarTablasLocal.buscarTbZonalCoordinadorComercial(idCorrTbZonalCoordinadorComercial);
    }
    
    public TbZonal registrarTbZonal(TbZonal tbZonal)throws Exception{
        return facadeAdministrarTablasLocal.registrarTbZonal(tbZonal);
    }
    
    public void eliminarTbZonal(TbZonal tbZonal)throws Exception{
        facadeAdministrarTablasLocal.eliminarTbZonal(tbZonal);
    }
    
    public TbZonal buscarTbZonal(Long idCorrTbZonal)throws Exception{
        return facadeAdministrarTablasLocal.buscarTbZonal(idCorrTbZonal);
    }
    
    public List<TableBeanBinding_Cobranza_Actual> consultarCobranzaActual() throws Exception {
        return facadeBeanBindingRecaudacionLocal.consultarCobranzaActual();
    }
    
    public void registrarTbPeriodo(TbPeriodo tbPeriodo)throws Exception{
        facadeAdministrarTablasLocal.registrarTbPeriodo(tbPeriodo);
    }
    
    public List<TO_MetasZonales> buscarMetasZonales(Integer mes, Integer anio)throws Exception{
        return facadeAdministrarTablasLocal.buscarMetasZonales(mes, anio);
    }
    
    public void registrarMetasZonales(Integer mes, Integer anio, List<TO_MetasZonales> listaMetas)throws Exception{
        facadeAdministrarTablasLocal.registrarMetasZonales(mes, anio, listaMetas);
    }
    
    public void actualizarMetasZonales(Integer mes, Integer anio, List<TO_MetasZonales> listaMetas)throws Exception{
        facadeAdministrarTablasLocal.actualizarMetasZonales(mes, anio, listaMetas);
    }
    
    public List<TO_ConsumosExtras> buscarConsumosExtras(Integer mes, Integer anio, Integer idProvincia, String idMotivoConsumo) throws Exception {
        return facadeAdministrarTablasLocal.buscarConsumosExtras(mes, anio, idProvincia, idMotivoConsumo);
    }
    
    public void registrarConsumosExtras(Integer mes, Integer anio, Integer idProvincia, String idMotivoConsumo, List<TO_ConsumosExtras> listaConsumos) throws Exception{
        facadeAdministrarTablasLocal.registrarConsumosExtras(mes, anio, idProvincia, idMotivoConsumo, listaConsumos);
    }
    
    public TO_IngresosDiariosMetasPorZonales obtenerTO_IngresosDiariosMetasPorZonales(int anio, int mes) throws Exception{
        return this.facadeAdministrarTablasLocal.obtenerTO_IngresosDiariosMetasPorZonales(anio, mes);
    }
    
    public List<TableBeanBinding_IngresosDiariosPorZonal> obternerIngresosDiariosPorZonalDiaAnterior() throws Exception {
        return this.facadeAdministrarTablasLocal.obternerIngresosDiariosPorZonalDiaAnterior();
    }
}
