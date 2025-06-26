/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package mac.business;

import java.util.List;

import comercial.entity.TbContratoSuministro;
import comercial.entity.TbContratoSuministroPendiente;
import comercial.entity.TbConveniosSuministro;
import comercial.entity.TbOficioRpta;
import exceptions.ExceptionAdministrarContrato;
import exceptions.ExceptionComercial;
import jakarta.ejb.Local;
import to.TO_ContratoSuministroPendiente;
import to.TO_TableBeanBinding_ContratoRegSuministro;

/**
 *
 * @author luico
 */
@Local
public interface ContratoBusinessLocal {

    public void registrarContratoNuevoSuministro(comercial.entity.TbContratoSuministroPendiente tbContratoSuministroPendiente, TbOficioRpta tbOficioRpta) throws Exception;

    public List<TbContratoSuministro> buscarByNumSolicitud(Long numSolicitud) throws Exception;

    public Long buscarInscripcionContrato(Long numSolicitud)  throws Exception;
    
    public comercial.entity.TbContratoSuministro buscarContrato(java.lang.Integer numContrato) throws java.lang.Exception;
    
    public TbContratoSuministro buscarContratoPorIdConvenio(Long idCorrConvenio) throws Exception ;

    public TO_TableBeanBinding_ContratoRegSuministro buscarSolicitudContrato(long numSolicitud, int tipo_busqueda) throws ExceptionAdministrarContrato, Exception;

    public boolean registrarContratoNuevoSuministro(TbContratoSuministroPendiente tbContratoSuministro) throws Exception;

    public TbContratoSuministro buscarContratoPorNumInscrip(Long numSuministro) throws Exception;

    public void actualizarContratoFirmado(TO_ContratoSuministroPendiente tO_ContratoSuministroPendiente) throws Exception;
    
    public List<TbConveniosSuministro> buscarConvenioFactibilidad_NumInscripcion(Long numSuministro)throws Exception;
    
    public boolean suministroTieneConvenioActual(Long numInscripcion, String idTipoConvenioT)throws ExceptionComercial,Exception;
}
