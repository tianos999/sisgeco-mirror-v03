/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package service.facade;

import exceptions.ExceptionComercial;
import java.util.List;
import java.util.Map;
import java.util.Set;
import pojo.entity.me_TableBeanBinding_DataClie;
import service.entity.TbContratoService;
import service.entity.TbService;

/**
 *
 * @author jacostap
 */
public interface AdministrarServiceFacadeLocal {
    public void registrarTbContratoService( TbContratoService tbContratoService) throws Exception;
    
    public void actualizarTbContratoService( TbContratoService tbContratoService) throws Exception;
    
    public void registrarTbService( TbService tbService) throws Exception;
    
    public void actualizarTbService( TbService tbService) throws Exception;
    
    public List<TbService> obtenerListaServiceHabilitada() throws Exception;
    
    public Set<Map.Entry<Long, Integer>> generarFacturacionCortada( Long idService, String numContratoService, String fechaContratoService) throws ExceptionComercial,Exception;
    
    public List<me_TableBeanBinding_DataClie> emitirFacturacionCortada(Long idContratoService) throws ExceptionComercial, Exception;
    
    public List<me_TableBeanBinding_DataClie> emitirDataClieProvinciaDistritoCiclo(int id_provincia, int id_distrito, int id_ciclo) throws ExceptionComercial, Exception;
}
