/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package service.facade;

import exceptions.ExceptionComercial;
import java.util.List;
import java.util.Map;
import java.util.Set;
import pojo.me_TableBeanBinding_DataClie;
import service.business.AdministrarServiceBusinessLocal;
import service.entity.TbContratoService;
import service.entity.TbService;

/**
 *
 * @author jacostap
 */
public class AdministrarServiceFacade implements AdministrarServiceFacadeLocal{
    private AdministrarServiceBusinessLocal administrarServiceBusinessLocal;

    public void setAdministrarServiceBusinessLocal(AdministrarServiceBusinessLocal administrarServiceBusinessLocal) {
        this.administrarServiceBusinessLocal = administrarServiceBusinessLocal;
    }
    
    @Override
    public void registrarTbContratoService( TbContratoService tbContratoService) throws Exception{
        administrarServiceBusinessLocal.registrarTbContratoService(tbContratoService);
    }
    
    @Override
    public void actualizarTbContratoService( TbContratoService tbContratoService) throws Exception{
        administrarServiceBusinessLocal.actualizarTbContratoService(tbContratoService);
    }
    
    @Override
    public void registrarTbService( TbService tbService) throws Exception{
        administrarServiceBusinessLocal.registrarTbService(tbService);
    }
    
    @Override
    public void actualizarTbService( TbService tbService) throws Exception{
        administrarServiceBusinessLocal.actualizarTbService(tbService);
    }
    
    @Override
    public List<TbService> obtenerListaServiceHabilitada() throws Exception{
        return administrarServiceBusinessLocal.obtenerListaServiceHabilitada();
    }
    
    @Override
    public Set<Map.Entry<Long, Integer>> generarFacturacionCortada( Long idService, String numContratoService, String fechaContratoService) throws ExceptionComercial,Exception{
        return administrarServiceBusinessLocal.generarFacturacionCortada(idService, numContratoService, fechaContratoService);
    }
    @Override
    public List<me_TableBeanBinding_DataClie> emitirFacturacionCortada(Long idContratoService) throws ExceptionComercial, Exception{
        return administrarServiceBusinessLocal.emitirFacturacionCortada(idContratoService);
    }
    
    @Override
    public List<me_TableBeanBinding_DataClie> emitirDataClieProvinciaDistritoCiclo(int id_provincia, int id_distrito, int id_ciclo) throws ExceptionComercial, Exception{
        return administrarServiceBusinessLocal.emitirDataClieProvinciaDistritoCiclo(id_provincia, id_distrito, id_ciclo);
    }
}
