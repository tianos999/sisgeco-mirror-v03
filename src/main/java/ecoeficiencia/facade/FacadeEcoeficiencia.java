/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package ecoeficiencia.facade;

import comercial.entity.TbFichaEcoeficienciaPeriodo;
import controlmedidores.business.ReporteBusinessLocal;
import ecoeficiencia.business.BusinessEcoeficienciaLocal;
import java.io.IOException;
import java.util.List;
import java.util.Map;

import org.springframework.stereotype.Service;

import net.sf.jasperreports.engine.JRException;
import net.sf.jasperreports.engine.JasperPrint;
import to.TO_DetalleFichaEcoeficiencia;
import to.TO_FichaEcoeficiencia;

/**
 *
 * @author jacos
 */

@Service
public class FacadeEcoeficiencia implements FacadeEcoeficienciaLocal {

    private BusinessEcoeficienciaLocal businessEcoeficienciaLocal;
    
    ReporteBusinessLocal reporteBusinessLocal;

    public BusinessEcoeficienciaLocal getBusinessEcoeficienciaLocal() {
        return businessEcoeficienciaLocal;
    }

    public void setBusinessEcoeficienciaLocal(BusinessEcoeficienciaLocal businessEcoeficienciaLocal) {
        this.businessEcoeficienciaLocal = businessEcoeficienciaLocal;
    }

    public ReporteBusinessLocal getReporteBusinessLocal() {
        return reporteBusinessLocal;
    }

    public void setReporteBusinessLocal(ReporteBusinessLocal reporteBusinessLocal) {
        this.reporteBusinessLocal = reporteBusinessLocal;
    }

    @Override
    public String registrarFichaEcoeficiencia(int anio, int mes, String idUsuarioEcoeficiencia, String dniResponsable, String nombreResponsable, List<TO_DetalleFichaEcoeficiencia> listaTO_DetalleFichaEcoeficiencia) throws Exception {
        return this.businessEcoeficienciaLocal.registrarFichaEcoeficiencia(anio, mes, idUsuarioEcoeficiencia, dniResponsable, nombreResponsable, listaTO_DetalleFichaEcoeficiencia);
    }

    @Override
    public String actualizarFichaEcoeficiencia(int anio, int mes, String idUsuarioEcoeficiencia, String dniResponsable, String nombreResponsable, List<TO_DetalleFichaEcoeficiencia> listaTO_DetalleFichaEcoeficiencia) throws Exception {
        return this.businessEcoeficienciaLocal.actualizarFichaEcoeficiencia(anio, mes, idUsuarioEcoeficiencia, dniResponsable, nombreResponsable, listaTO_DetalleFichaEcoeficiencia);
    }

    @Override
    public JasperPrint generarReporte(String reporte, Map parametros) throws JRException, IOException, Exception {
        return reporteBusinessLocal.generarReporte(reporte, parametros);
    }

    @Override
    public TO_FichaEcoeficiencia buscarFichaEcoeficienciaParaRegistroOEdicion(int anio, int mes, String idUsuarioEcoeficiencia, boolean isEdicionFicha) throws Exception {
        return this.businessEcoeficienciaLocal.buscarFichaEcoeficienciaParaRegistroOEdicion(anio, mes, idUsuarioEcoeficiencia, isEdicionFicha);
    }

    @Override
    public TO_FichaEcoeficiencia buscarFichaEcoeficienciaTO(Long idCorrFichaEcoeficiencia) throws Exception {
        return this.businessEcoeficienciaLocal.buscarFichaEcoeficienciaTO(idCorrFichaEcoeficiencia);
    }

    @Override
    public TO_FichaEcoeficiencia buscarAutorizacionFichaEcoeficencia(Long idCorrFichaEcoeficiencia) throws Exception {
        return this.businessEcoeficienciaLocal.buscarAutorizacionFichaEcoeficencia(idCorrFichaEcoeficiencia);
    }

    @Override
    public void autorizarEdicionFichaEcoeficiencia(Integer idCorrFichaEcoefiencia, String observacionAutorizacion) throws Exception {
        this.businessEcoeficienciaLocal.autorizarEdicionFichaEcoeficiencia(idCorrFichaEcoefiencia, observacionAutorizacion);
    }

    @Override
    public List<TbFichaEcoeficienciaPeriodo> obtenerPeriodosEcoeficiencia() throws Exception {
        return this.businessEcoeficienciaLocal.obtenerPeriodosEcoeficiencia();
    }

    @Override
    public String registrarCierrePeriodoEcoeficiencia(Integer idCorrPeriodoEcoefiencia) throws Exception {
        return this.businessEcoeficienciaLocal.registrarCierrePeriodoEcoeficiencia(idCorrPeriodoEcoefiencia);
    }

    @Override
    public Boolean verificarEdicionFichaEcoeficiencia(Integer anio, Integer mes, String idUsuarioEcoeficiencia) throws Exception {
        return this.businessEcoeficienciaLocal.verificarEdicionFichaEcoeficiencia(anio, mes, idUsuarioEcoeficiencia);
    }

}
