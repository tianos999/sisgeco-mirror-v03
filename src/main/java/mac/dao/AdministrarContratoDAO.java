/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package mac.dao;

import comercial.dao.entity.TbContratoSuministroFacadeLocal;
import comercial.dao.entity.TbConveniosSuministroFacadeLocal;
import comercial.entity.TbContratoSuministro;
import comercial.entity.TbContratoSuministroPendiente;
import comercial.entity.TbConveniosSuministro;
import comercial.entity.TbOficioRpta;
import java.util.List;
import org.hibernate.Session;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Lazy;
import org.springframework.stereotype.Repository;

@Repository
public class AdministrarContratoDAO implements AdministrarContratoDAOLocal {

  private TbContratoSuministroFacadeLocal tbContratoSuministroFacadeLocal;
  private TbConveniosSuministroFacadeLocal tbConveniosSuministroFacadeLocal;

  @Autowired
  public void setTbContratoSuministroFacadeLocal(
     @Lazy TbContratoSuministroFacadeLocal tbContratoSuministroFacadeLocal) {
    this.tbContratoSuministroFacadeLocal = tbContratoSuministroFacadeLocal;
  }

  @Autowired
  public void setTbConveniosSuministroFacadeLocal(
     @Lazy TbConveniosSuministroFacadeLocal tbConveniosSuministroFacadeLocal) {
    this.tbConveniosSuministroFacadeLocal = tbConveniosSuministroFacadeLocal;
  }

  @Override
  public boolean registrarContrato(Session s,
      TbContratoSuministroPendiente tbContratoSuministroPendiente,
      TbOficioRpta tbOficioRpta) throws Exception {
    return tbContratoSuministroFacadeLocal.registrarContrato(s, tbContratoSuministroPendiente,
        tbOficioRpta);
  }

  @Override
  public List<TbContratoSuministro> buscarByNumSolicitud(Session s, Long numSolicitud)
      throws Exception {
    return this.tbContratoSuministroFacadeLocal.buscarByNumSolicitud(s, numSolicitud);
  }

  @Override
  public Long buscarInscripcionContrato(Session s, Long numSolicitud) throws Exception {
    return this.tbContratoSuministroFacadeLocal.buscarInscripcionContrato(s, numSolicitud);
  }

  @Override
  public TbContratoSuministro buscarContrato(Session s, Integer numContrato)
      throws RuntimeException {
    return this.tbContratoSuministroFacadeLocal.find(s, numContrato);

  }

  @Override
  public TbContratoSuministro buscarContratoPorIdConvenio(Session s, Long idCorrConvenio)
      throws Exception {
    TbContratoSuministro contrato = (TbContratoSuministro) s
        .createNamedQuery("TbContratoSuministro.findByIdCorrConvenios", TbContratoSuministro.class)
        .setParameter("idCorrConvenios", idCorrConvenio).uniqueResultOptional().orElse(null);
    return contrato;
  }

  @Override
  public TbContratoSuministro buscarContratoPorNumInscrip(Session s, Long numSuministro)
      throws Exception {
    return this.tbContratoSuministroFacadeLocal.buscarContratoPorNumInscrip(s, numSuministro);
  }

  @Override
  public boolean actualizarContrato(Session s, TbContratoSuministro tbContratoSuministro)
      throws Exception {
    boolean exito = true;
    try {
      this.tbContratoSuministroFacadeLocal.edit(s, tbContratoSuministro);
    } catch (Exception e) {
      exito = false;
    }
    return exito;

  }

  @Override
  public List<TbConveniosSuministro> buscarConvenioFactibilidad_NumInscripcion(Session s,
      Long numSuministro)
      throws RuntimeException {
    return this.tbConveniosSuministroFacadeLocal.buscarConvenioFactibilidad_NumInscripcion(s,
        numSuministro);
  }
}
