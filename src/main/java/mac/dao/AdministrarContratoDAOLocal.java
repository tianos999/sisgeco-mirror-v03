/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package mac.dao;

import comercial.entity.TbContratoSuministro;
import comercial.entity.TbConveniosSuministro;
import comercial.entity.TbOficioRpta;
import java.util.List;
import org.hibernate.Session;

public interface AdministrarContratoDAOLocal {

  boolean registrarContrato(Session s,
      comercial.entity.TbContratoSuministroPendiente contrato,
      TbOficioRpta tbOficioRpta) throws Exception;

  List<TbContratoSuministro> buscarByNumSolicitud(Session s, Long numSolicitud)
      throws Exception;

  Long buscarInscripcionContrato(Session s, Long numSolicitud) throws Exception;

  TbContratoSuministro buscarContrato(Session s, Integer numContrato)
      throws RuntimeException;

  TbContratoSuministro buscarContratoPorIdConvenio(Session s, Long idCorrConvenio)
      throws Exception;

  TbContratoSuministro buscarContratoPorNumInscrip(Session s, Long numSuministro)
      throws Exception;

  boolean actualizarContrato(Session s, TbContratoSuministro tbContratoSuministro)
      throws Exception;

  List<TbConveniosSuministro> buscarConvenioFactibilidad_NumInscripcion(Session s,
      Long numSuministro)
      throws RuntimeException;
}
