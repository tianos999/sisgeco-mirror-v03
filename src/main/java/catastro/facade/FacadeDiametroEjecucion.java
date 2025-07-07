/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package catastro.facade;

import catastro.business.BussinessDiametroEjecucionLocal;
import comercial.entity.TbDiametroEjecutor;
import java.util.List;
import jakarta.ejb.Stateless;
import pojo.ca_TableBeanBinding_DiametroEjecucion;

/**
 *
 * @author luico
 */
@Stateless
public class FacadeDiametroEjecucion implements FacadeDiametroEjecucionLocal {

    @Override
    public void insertarDiametroEjecucion(TbDiametroEjecutor diametroEjecutor) throws Exception{
        bussinessDiametroEjecucionLocal.insertarDiametroEjecucion(diametroEjecutor);
    }
    @Override
    public void actualizarDiametroEjecucion(TbDiametroEjecutor diametroEjecutor) throws Exception{
        bussinessDiametroEjecucionLocal.actualizarDiametroEjecucion(diametroEjecutor);
    }
    @Override
    public void darBajaDiametroEjecucion(TbDiametroEjecutor diametroEjecutor) throws Exception{
        bussinessDiametroEjecucionLocal.actualizarDiametroEjecucion(diametroEjecutor);
    }
    @Override
    public List<TbDiametroEjecutor> getListaDiametroEjecutor(){
        return bussinessDiametroEjecucionLocal.getListaDiametroEjecutor();
    }
    @Override
    public List<TbDiametroEjecutor> getListaDiametroEjecutor_ProvDist(int id_provincia,int id_distrito)throws Exception{
        return bussinessDiametroEjecucionLocal.getListaDiametroEjecutor_ProvDist(id_provincia, id_distrito);
    }
    
    @Override
    public TbDiametroEjecutor buscarDiametroEjecutor(long idDiametroEjecutor){
        return bussinessDiametroEjecucionLocal.buscarDiametroEjecutor(idDiametroEjecutor);
    }
    @Override
    public List<ca_TableBeanBinding_DiametroEjecucion> getListaTodosDiametroEjecutor(int id_provincia,int id_distrito,long id_diamEjec)throws Exception{
        return bussinessDiametroEjecucionLocal.getListaTodosDiametroEjecutor(id_provincia, id_distrito, id_diamEjec);
    }
    @Override
    public List<ca_TableBeanBinding_DiametroEjecucion> getListaTodosDiametroEjecutor()throws Exception{
        return bussinessDiametroEjecucionLocal.getListaTodosDiametroEjecutor(-1,-1, -1);
    }
    
    
    //----------------------------------------------------------------------------------------------------------------------------------------------
    BussinessDiametroEjecucionLocal bussinessDiametroEjecucionLocal;

    public BussinessDiametroEjecucionLocal getBussinessDiametroEjecucionLocal() {
        return bussinessDiametroEjecucionLocal;
    }

    public void setBussinessDiametroEjecucionLocal(BussinessDiametroEjecucionLocal bussinessDiametroEjecucionLocal) {
        this.bussinessDiametroEjecucionLocal = bussinessDiametroEjecucionLocal;
    }
    
    
    
}
