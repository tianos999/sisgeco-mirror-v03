/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package ecoeficiencia.delegate;

import comercial.entity.TbFichaEcoeficienciaPeriodo;
import comercial.entity.TbUsuarioEcoeficiencia;
import ecoeficiencia.facade.FacadeEcoeficienciaLocal;
import java.io.IOException;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import mac.facade.FacadeAdministrarTablasLocal;
import net.sf.jasperreports.engine.JRException;
import net.sf.jasperreports.engine.JasperPrint;
import to.TO_DetalleFichaEcoeficiencia;
import to.TO_FichaEcoeficiencia;

/**
 *
 * @author jacos
 */
@Service
public class DelegateEcoeficiencia {
	
	@Autowired
    private FacadeEcoeficienciaLocal facadeEcoeficienciaLocal;
	@Autowired
    private FacadeAdministrarTablasLocal facadeAdministrarTablasLocal;

    public FacadeEcoeficienciaLocal getFacadeEcoeficienciaLocal() {
        return facadeEcoeficienciaLocal;
    }

    public void setFacadeEcoeficienciaLocal(FacadeEcoeficienciaLocal facadeEcoeficienciaLocal) {
        this.facadeEcoeficienciaLocal = facadeEcoeficienciaLocal;
    }

    public FacadeAdministrarTablasLocal getFacadeAdministrarTablasLocal() {
        return facadeAdministrarTablasLocal;
    }

    public void setFacadeAdministrarTablasLocal(FacadeAdministrarTablasLocal facadeAdministrarTablasLocal) {
        this.facadeAdministrarTablasLocal = facadeAdministrarTablasLocal;
    }

    public List<TbUsuarioEcoeficiencia> getListaTbUsuarioEcoeficiencia() throws Exception {
        return facadeAdministrarTablasLocal.getListaTbUsuarioEcoeficiencia();
    }

    public String registrarFichaEcoeficiencia(int anio, int mes, String idUsuarioEcoeficiencia, String dniResponsable, String nombreResponsable, List<TO_DetalleFichaEcoeficiencia> listaTO_DetalleFichaEcoeficiencia) throws Exception {
        return this.facadeEcoeficienciaLocal.registrarFichaEcoeficiencia(anio, mes, idUsuarioEcoeficiencia, dniResponsable, nombreResponsable, listaTO_DetalleFichaEcoeficiencia);
    }
    
    public String actualizarFichaEcoeficiencia(int anio, int mes, String idUsuarioEcoeficiencia, String dniResponsable, String nombreResponsable, List<TO_DetalleFichaEcoeficiencia> listaTO_DetalleFichaEcoeficiencia) throws Exception {
        return this.facadeEcoeficienciaLocal.actualizarFichaEcoeficiencia(anio, mes, idUsuarioEcoeficiencia, dniResponsable, nombreResponsable, listaTO_DetalleFichaEcoeficiencia);
    }
    
    public TO_FichaEcoeficiencia buscarAutorizacionFichaEcoeficencia(Long idCorrFichaEcoefiencia) throws Exception {
        return this.facadeEcoeficienciaLocal.buscarAutorizacionFichaEcoeficencia(idCorrFichaEcoefiencia );
    }

    public void autorizarEdicionFichaEcoeficiencia(Integer idCorrFichaEcoefiencia, String observacionAutorizacion) throws Exception {
        this.facadeEcoeficienciaLocal.autorizarEdicionFichaEcoeficiencia(idCorrFichaEcoefiencia, observacionAutorizacion);
    }

    public String registrarCierrePeriodoEcoeficiencia(Integer idCorrPeriodoEcoefiencia) throws Exception {
        return this.facadeEcoeficienciaLocal.registrarCierrePeriodoEcoeficiencia(idCorrPeriodoEcoefiencia);
    }

    public Boolean verificarEdicionFichaEcoeficiencia(Integer anio, Integer mes, String idUsuarioEcoeficiencia) throws Exception {
        return this.facadeEcoeficienciaLocal.verificarEdicionFichaEcoeficiencia(anio,mes,idUsuarioEcoeficiencia);
    }

    //Para generar Reportes
    public JasperPrint generarReporte(String reporte, Map parametros) throws Exception, JRException, IOException {
        JasperPrint jp = null;
        jp = facadeEcoeficienciaLocal.generarReporte(reporte, parametros);
        return jp;
    }

    public TO_FichaEcoeficiencia buscarFichaEcoeficienciaParaRegistroOEdicion(int anio, int mes, String idUsuarioEcoeficiencia, boolean isEdicionFicha) throws Exception {
        return this.facadeEcoeficienciaLocal.buscarFichaEcoeficienciaParaRegistroOEdicion(anio, mes, idUsuarioEcoeficiencia, isEdicionFicha);
    }

    public TO_FichaEcoeficiencia buscarFichaEcoeficienciaTO(Long idCorrFichaEcoeficiencia) throws Exception {
        return this.facadeEcoeficienciaLocal.buscarFichaEcoeficienciaTO(idCorrFichaEcoeficiencia);
    }

    public List<TbFichaEcoeficienciaPeriodo> obtenerPeriodosEcoeficiencia() throws Exception {
        return this.facadeEcoeficienciaLocal.obtenerPeriodosEcoeficiencia();
    }
}
