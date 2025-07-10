/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package gisteco.facade;

import org.springframework.stereotype.Service;

import controlmedidores.business.ReporteBusinessLocal;
import gisteco.business.BusinessGistecoLocal;
import pojo.DatosPerdidaOperacionalDespachoCisternaHidrojetNoMonetario;
import pojo.DatosPerdidaOperacionalPurgas;

/**
 *
 * @author papu
 */
@Service
public class FacadeGisteco implements FacadeGistecoLocal {

    private BusinessGistecoLocal businessGistecoLocal;
    ReporteBusinessLocal reporteBusinessLocal;

    public BusinessGistecoLocal getBusinessGistecoLocal() {
        return businessGistecoLocal;
    }

    public void setBusinessGistecoLocal(BusinessGistecoLocal businessGistecoLocal) {
        this.businessGistecoLocal = businessGistecoLocal;
    }

    public ReporteBusinessLocal getReporteBusinessLocal() {
        return reporteBusinessLocal;
    }

    public void setReporteBusinessLocal(ReporteBusinessLocal reporteBusinessLocal) {
        this.reporteBusinessLocal = reporteBusinessLocal;
    }
    
    @Override
    public String registrarCalculoPurga(DatosPerdidaOperacionalPurgas pdp) throws Exception {
        return this.businessGistecoLocal.registrarCalculoPurga(pdp); 
    }

    @Override
    public String registrarDespachoCisternaHidrojetNoMonetario(DatosPerdidaOperacionalDespachoCisternaHidrojetNoMonetario pdodcnm) throws Exception {
         return this.businessGistecoLocal.registrarDespachoCisternaHidrojetNoMonetario(pdodcnm); 
    }

}
