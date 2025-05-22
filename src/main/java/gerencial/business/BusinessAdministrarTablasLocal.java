/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package gerencial.business;

import comercial.entity.TbPeriodo;
import comercial.entity.TbZonal;
import comercial.entity.TbZonalCoordinadorComercial;
import comercial.entity.TbZonalJefe;
import java.util.List;
import pojo.TableBeanBinding_IngresosDiariosPorZonal;
import to.TO_ConsumosExtras;
import to.TO_IngresosDiariosMetasPorZonales;
import to.TO_MetasZonales;

/**
 *
 * @author test
 */
public interface  BusinessAdministrarTablasLocal {     
    
    public TbZonalJefe registrarTbZonalJefe(TbZonalJefe tbZonalJefe) throws Exception;
    
    public TbZonalCoordinadorComercial registrarTbZonalCoordinadorComercial(TbZonalCoordinadorComercial tbZonalCoordinadorComercial)throws Exception;
    
    public void eliminarTbZonalJefe(TbZonalJefe tbZonalJefe)throws Exception;
    
    public void eliminarTbZonalCoordinadorComercial(TbZonalCoordinadorComercial tbZonalCoordinadorComercial)throws Exception;        
    
    public TbZonalJefe buscarTbZonalJefe(Long idCorrTbZonalJefe) throws Exception;
    
    public TbZonalCoordinadorComercial buscarTbZonalCoordinadorComercial(Long idCorrTbZonalCoordinadorComercial)throws Exception;
    
    public TbZonal registrarTbZonal(TbZonal tbZonal)throws Exception;
    
    public void eliminarTbZonal(TbZonal tbZonal)throws Exception;
    
    public TbZonal buscarTbZonal(Long idCorrTbZonal) throws Exception;
    
    public void registrarTbPeriodo(TbPeriodo tbPeriodo)throws Exception;
    
    public List<TO_MetasZonales> buscarMetasZonales(Integer mes, Integer anio)throws Exception;
    
    public void registrarMetasZonales(Integer mes, Integer anio, List<TO_MetasZonales> listaMetas)throws Exception;
    
    public void actualizarMetasZonales(Integer mes, Integer anio, List<TO_MetasZonales> listaMetas)throws Exception;
    
    public List<TO_ConsumosExtras> buscarConsumosExtras(Integer mes, Integer anio, Integer idProvincia, String idMotivoConsumo)throws Exception;
    
    public void registrarConsumosExtras(Integer mes, Integer anio, Integer idProvincia, String idMotivoConsumo, List<TO_ConsumosExtras> listaConsumos) throws Exception;
    
    public TO_IngresosDiariosMetasPorZonales obtenerTO_IngresosDiariosMetasPorZonales(int anio, int mes) throws Exception;
    
    public List<TableBeanBinding_IngresosDiariosPorZonal> obternerIngresosDiariosPorZonalDiaAnterior() throws Exception;
}
