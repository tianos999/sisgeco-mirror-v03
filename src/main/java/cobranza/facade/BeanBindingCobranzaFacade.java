package cobranza.facade;

import cobranza.bussiness.BeanBindingCobranzaBusinessLocal;
import comercial.helper.Parametro;
import java.math.BigDecimal;
import java.math.BigInteger;
import java.util.Date;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import pojo.entity.TableBeanBinding_HistoricoCortesReaperturasSuministro;
import pojo.entity.me_TableBeanBinding_Previo_Suministros_Reapertura;
import to.DatosRegistroChequeTransferencia;
import to.TO_ChequeTransferencia;
import to.TO_GestionCobranza;
import to.TO_GestionCobranzaDetalle;
import to.TO_GestionCobranzaSeguimiento;
import to.TO_GestionCobranzaTotales;

@Service
public class BeanBindingCobranzaFacade implements BeanBindingCobranzaFacadeLocal {

  private final BeanBindingCobranzaBusinessLocal beanBindingCobranzaBusinessLocal;

  @Autowired
  public BeanBindingCobranzaFacade(
      BeanBindingCobranzaBusinessLocal beanBindingCobranzaBusinessLocal) {
    this.beanBindingCobranzaBusinessLocal = beanBindingCobranzaBusinessLocal;
  }


  @Override
  public List<TableBeanBinding_HistoricoCortesReaperturasSuministro> getListaHistoricoCortesReaperturasByNumSuministro(
      Long numInscripcion) throws Exception {
    return this.beanBindingCobranzaBusinessLocal.getListaHistoricoCortesReaperturasByNumSuministro(
        numInscripcion);
  }

  @Override
  public TO_ChequeTransferencia buscarChequeTransferenciaTO(Parametro idTipoChTrT, Long idBanco,
      String numCheque, String numOperacion, Date fechaOperacion, String idTipoRegimen)
      throws Exception {
    return this.beanBindingCobranzaBusinessLocal.buscarChequeTransferenciaTO(idTipoChTrT, idBanco,
        numCheque, numOperacion, fechaOperacion, idTipoRegimen);
  }

  @Override
  public TO_ChequeTransferencia buscarChequeTransferenciaCodigoGeneradoTO(String codigoGenerado)
      throws Exception {
    return this.beanBindingCobranzaBusinessLocal.buscarChequeTransferenciaCodigoGeneradoTO(
        codigoGenerado);
  }

  @Override
  public String registrarChequeTransferencia(Parametro idTipoChTrT,
      DatosRegistroChequeTransferencia datosRegistroChequeTransferencia) throws Exception {
    return this.beanBindingCobranzaBusinessLocal.registrarChequeTransferencia(idTipoChTrT,
        datosRegistroChequeTransferencia);
  }

  @Override
  public List<TO_ChequeTransferencia> buscarChequesTransferencias(Integer opcion,
      String codGenerado, String idTipoChtT, Long idCorrBanco, Date fecRegistro,
      String dniRecaudador) throws Exception {
    return this.beanBindingCobranzaBusinessLocal.buscarChequesTransferencias(opcion, codGenerado,
        idTipoChtT, idCorrBanco, fecRegistro, dniRecaudador);
  }

  @Override
  public List<TO_GestionCobranzaTotales> gestionCobranzaTotales(Integer idProvincia,
      Integer idDistrito, Integer idSector, Integer idCiclo, Integer numZona,
      String idSituacionConaguaT, String idClaseCategoriaT, String idModoConvenioT,
      BigDecimal deudaMinima, boolean recibosVencidos) throws Exception {
    return this.beanBindingCobranzaBusinessLocal.gestionCobranzaTotales(idProvincia, idDistrito,
        idSector, idCiclo, numZona, idSituacionConaguaT, idClaseCategoriaT, idModoConvenioT,
        deudaMinima, recibosVencidos);
  }

  @Override
  public List<TO_GestionCobranzaDetalle> gestionCobranzaDetalle(Integer idProvincia,
      Integer idDistrito, Integer idCategoria, Integer idSector, Integer numCaso,
      Boolean flagTotalizado, Boolean flagArchivo, String cadenaSuministro, boolean recibosVencidos)
      throws Exception {
    return this.beanBindingCobranzaBusinessLocal.gestionCobranzaDetalle(idProvincia, idDistrito,
        idCategoria, idSector, numCaso, flagTotalizado, flagArchivo, cadenaSuministro,
        recibosVencidos);
  }

  @Override
  public BigInteger gestionCobranzaDetalleGuardar(String idTipoGestionCobranzaT,
      Integer idProvincia, Integer idDistrito, Integer idSector, Integer idCiclo, Integer numZona,
      String idSituacionConaguaT, String idClaseCategoriaT, String idModoConvenioT,
      BigDecimal deudaMinima, Integer idProvinciaDet, Integer idDistritoDet, Integer idCategoriaDet,
      Integer idSectorDet, Integer numCaso, String desCaso, Boolean flagTotalizado,
      Boolean flagArchivo, String nombreArchivo, String cadenaSuministro, boolean recibosVencidos)
      throws Exception {
    return beanBindingCobranzaBusinessLocal.gestionCobranzaDetalleGuardar(idTipoGestionCobranzaT,
        idProvincia, idDistrito, idSector, idCiclo, numZona, idSituacionConaguaT, idClaseCategoriaT,
        idModoConvenioT, deudaMinima, idProvinciaDet, idDistritoDet, idCategoriaDet, idSectorDet,
        numCaso, desCaso, flagTotalizado, flagArchivo, nombreArchivo, cadenaSuministro,
        recibosVencidos);
  }

  @Override
  public List<TO_GestionCobranzaSeguimiento> gestionCobranzaSeguimiento(Long idGestionCobranza,
      boolean recibosVencidos) throws Exception {
//    public TO_GestionCobranzaMonitoreo gestionCobranzaSeguimiento(Long idGestionCobranza) throws Exception{
    return beanBindingCobranzaBusinessLocal.gestionCobranzaSeguimiento(idGestionCobranza,
        recibosVencidos);
  }

  @Override
  public List<TO_GestionCobranza> gestionCobranzaBuscar(Integer tipoBusqueda, Integer idProvincia,
      Integer idDistrito, String fechaInicio, String fechaFin, String nombreArchivo)
      throws Exception {
    return beanBindingCobranzaBusinessLocal.gestionCobranzaBuscar(tipoBusqueda, idProvincia,
        idDistrito, fechaInicio, fechaFin, nombreArchivo);
  }

  @Override
  public List<me_TableBeanBinding_Previo_Suministros_Reapertura> getListaSuministrosAlDiaParaReaperturas(
      int idProvincia, int idDistrito, String fechaPago) throws Exception {
    return this.beanBindingCobranzaBusinessLocal.getListaSuministrosAlDiaParaReaperturas(
        idProvincia, idDistrito, fechaPago);
  }
}
