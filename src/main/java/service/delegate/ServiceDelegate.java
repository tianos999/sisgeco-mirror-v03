/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package service.delegate;

import exceptions.ExceptionComercial;
import java.util.List;
import java.util.Map;
import java.util.Set;

import org.springframework.stereotype.Service;

import pojo.me_TableBeanBinding_DataClie;
import service.entity.TbContratoService;
import service.entity.TbService;
import service.facade.AdministrarServiceFacadeLocal;

/**
 *
 * @author jacostap
 */
@Service
public class ServiceDelegate {
    private AdministrarServiceFacadeLocal administrarServiceFacadeLocal;

    public void setAdministrarServiceFacadeLocal(AdministrarServiceFacadeLocal administrarServiceFacadeLocal) {
        this.administrarServiceFacadeLocal = administrarServiceFacadeLocal;
    }
    
    public void registrarTbContratoService( TbContratoService tbContratoService) throws Exception{
        administrarServiceFacadeLocal.registrarTbContratoService(tbContratoService);
    }    
    
    public void actualizarTbContratoService( TbContratoService tbContratoService) throws Exception{
        administrarServiceFacadeLocal.actualizarTbContratoService(tbContratoService);
    }
    
    public void registrarTbService( TbService tbService) throws Exception{
        administrarServiceFacadeLocal.registrarTbService(tbService);
    }
    
    public void actualizarTbService( TbService tbService) throws Exception{
        administrarServiceFacadeLocal.actualizarTbService(tbService);
    }
    
    public List<TbService> obtenerListaServiceHabilitada() throws Exception{
        return administrarServiceFacadeLocal.obtenerListaServiceHabilitada();
    }
    
    public Set<Map.Entry<Long, Integer>> generarFacturacionCortada( Long idService, String numContratoService, String fechaContratoService) throws ExceptionComercial,Exception{
        return administrarServiceFacadeLocal.generarFacturacionCortada(idService, numContratoService, fechaContratoService);
    }
    
    public List<me_TableBeanBinding_DataClie> emitirFacturacionCortada(Long idContratoService) throws ExceptionComercial, Exception{
        return administrarServiceFacadeLocal.emitirFacturacionCortada(idContratoService);
    }
    
    public List<me_TableBeanBinding_DataClie> emitirDataClieProvinciaDistritoCiclo(int id_provincia, int id_distrito, int id_ciclo) throws ExceptionComercial, Exception{
        return administrarServiceFacadeLocal.emitirDataClieProvinciaDistritoCiclo(id_provincia, id_distrito, id_ciclo);
    }
}
