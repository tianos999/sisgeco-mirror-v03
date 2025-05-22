/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package ecoeficiencia.business;

import comercial.entity.TbFichaEcoeficienciaPeriodo;
import java.util.List;
import to.TO_DetalleFichaEcoeficiencia;
import to.TO_FichaEcoeficiencia;

/**
 *
 * @author jacos
 */
public interface BusinessEcoeficienciaLocal {

    public String registrarFichaEcoeficiencia(int anio, int mes, String idUsuarioEcoeficiencia, String dniResponsable, String nombreResponsable, List<TO_DetalleFichaEcoeficiencia> listaTO_DetalleFichaEcoeficiencia) throws Exception;

    public String actualizarFichaEcoeficiencia(int anio, int mes, String idUsuarioEcoeficiencia, String dniResponsable, String nombreResponsable, List<TO_DetalleFichaEcoeficiencia> listaTO_DetalleFichaEcoeficiencia) throws Exception;

    public TO_FichaEcoeficiencia buscarFichaEcoeficienciaParaRegistroOEdicion(int anio, int mes, String idUsuarioEcoeficiencia, boolean isEdicionFicha) throws Exception;

    public TO_FichaEcoeficiencia buscarFichaEcoeficienciaTO(Long idCorrFichaEcoeficiencia) throws Exception;

    public TO_FichaEcoeficiencia buscarAutorizacionFichaEcoeficencia(Long idCorrFichaEcoeficiencia) throws Exception;
    
    public void autorizarEdicionFichaEcoeficiencia(Integer idCorrFichaEcoefiencia, String observacionAutorizacion) throws Exception;

    public List<TbFichaEcoeficienciaPeriodo> obtenerPeriodosEcoeficiencia() throws Exception;

    public String registrarCierrePeriodoEcoeficiencia(Integer idCorrPeriodoEcoefiencia) throws Exception;

    public Boolean verificarEdicionFichaEcoeficiencia(Integer anio, Integer mes, String idUsuarioEcoeficiencia) throws Exception;

}
