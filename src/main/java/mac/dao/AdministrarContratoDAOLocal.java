/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package mac.dao;

import java.util.List;

import org.hibernate.Session;

import comercial.entity.TbContratoSuministro;
import comercial.entity.TbConveniosSuministro;
import comercial.entity.TbOficioRpta;
import jakarta.ejb.Local;

/**
 *
 * @author luico
 */
@Local
public interface AdministrarContratoDAOLocal {

    public boolean registrarContrato(Session s, comercial.entity.TbContratoSuministroPendiente contrato, TbOficioRpta tbOficioRpta) throws Exception;

    public List<TbContratoSuministro> buscarByNumSolicitud(Session s, Long numSolicitud) throws Exception;
    
    public Long buscarInscripcionContrato(Session s,Long  numSolicitud)  throws Exception;

    public TbContratoSuministro buscarContrato(Session s, Integer numContrato) throws RuntimeException;
    
    public TbContratoSuministro buscarContratoPorIdConvenio(Session s, Long idCorrConvenio) throws Exception;

    public TbContratoSuministro buscarContratoPorNumInscrip(Session s, Long numSuministro) throws Exception;

    public boolean actualizarContrato(Session s, TbContratoSuministro tbContratoSuministro) throws Exception;

    public comercial.dao.entity.TbContratoSuministroFacadeLocal getTbContratoSuministroFacadeLocal();

    public void setTbContratoSuministroFacadeLocal(comercial.dao.entity.TbContratoSuministroFacadeLocal tbContratoSuministroFacadeLocal);

    public List<TbConveniosSuministro> buscarConvenioFactibilidad_NumInscripcion(Session s, Long numSuministro) throws RuntimeException;
}
