package cobranza.bussiness;

import comercial.dao.entity.TbBancoEmpresaFacadeLocal;
import comercial.dao.entity.TbChequeFacadeLocal;
import comercial.entity.TbBancoEmpresa;
import comercial.entity.TbBancoEmpresaCuentaCorriente;
import comercial.entity.TbCheque;
import comercial.helper.Parametro;
import comercial.helper.Sesion;
import exceptions.ExceptionComercial;
import helper.Fecha;
import helper.Funciones;
import helper.Ses;
import java.math.BigDecimal;
import java.math.BigInteger;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import org.hibernate.Session;
import org.hibernate.Transaction;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import pojo.entity.TableBeanBinding_HistoricoCortesReaperturasSuministro;
import pojo.entity.me_TableBeanBinding_Previo_Suministros_Reapertura;
import recaudacion.dao.AdministrarPagosLocal;
import seguridad.servicios.ServicioUsuario;
import sisgeco.seguridad.entity.TbUsuario;
import to.DatosRegistroChequeTransferencia;
import to.TO_ChequeTransferencia;
import to.TO_GestionCobranza;
import to.TO_GestionCobranzaDetalle;
import to.TO_GestionCobranzaSeguimiento;
import to.TO_GestionCobranzaTotales;

@Service
public class BeanBindingCobranzaBusiness implements BeanBindingCobranzaBusinessLocal {

  private final ServicioUsuario servicioUsuario;
  private final AdministrarPagosLocal administrarPagosLocal;
  private final TbBancoEmpresaFacadeLocal tbBancoEmpresaFacadeLocal;
  private final TbChequeFacadeLocal tbChequeFacadeLocal;

  @Autowired
  public BeanBindingCobranzaBusiness(ServicioUsuario servicioUsuario,
      AdministrarPagosLocal administrarPagosLocal,
      TbBancoEmpresaFacadeLocal tbBancoEmpresaFacadeLocal,
      TbChequeFacadeLocal tbChequeFacadeLocal) {
    this.servicioUsuario = servicioUsuario;
    this.administrarPagosLocal = administrarPagosLocal;
    this.tbBancoEmpresaFacadeLocal = tbBancoEmpresaFacadeLocal;
    this.tbChequeFacadeLocal = tbChequeFacadeLocal;
  }

  @Override
  public List<TableBeanBinding_HistoricoCortesReaperturasSuministro> getListaHistoricoCortesReaperturasByNumSuministro(
      Long numInscripcion) throws Exception {
    List<TableBeanBinding_HistoricoCortesReaperturasSuministro> lista = null;
    Session s = null;
    try {
      s = Sesion.getSesionComercial();
      lista = s.createNamedQuery(
              "TableBeanBinding_HistoricoCortesReaperturasSuministro.sp_cas_getHistoricoCortesReaperturas", TableBeanBinding_HistoricoCortesReaperturasSuministro.class)
          .setParameter("numInscripcion", numInscripcion).list();
    } finally {
      Sesion.cerrarSession(s);
    }

    return lista;
  }

  @Override
  public TO_ChequeTransferencia buscarChequeTransferenciaTO(Parametro idTipoChTrT, Long idBanco,
      String numCheque, String numOperacion, Date fechaOperacion, String idTipoRegimen)
      throws Exception {
    TO_ChequeTransferencia tO_ChequeTransferencia = null;
    TbCheque tbCheque = null;
    Session s = null;
    try {
      s = Sesion.getSesionComercial();
      switch (idTipoChTrT) {
        case idTipoChequeTransferenciaT_CHEQUE:
          tbCheque = s.createNamedQuery(
                  "TbCheque.findByIdBancoNumChequeTipoChequeTransferencia", TbCheque.class).setParameter("idBanco", idBanco)
              .setParameter("numCheque", numCheque).uniqueResult();
          break;
        case idTipoChequeTransferenciaT_TRANSFERENCIA:
          if (idTipoRegimen == null) {
            tbCheque = s.createNamedQuery("TbCheque.findTransfByNumOper", TbCheque.class)
                .setParameter("idBanco", idBanco).setParameter("numOperacion", numOperacion)
                .setParameter("fechaOperacion", fechaOperacion).uniqueResult();
          } else {//tiene idTipoRegimen
            tbCheque = s.createNamedQuery("TbCheque.findTransfByNumOperIdTipoRegimenT", TbCheque.class)
                .setParameter("idBanco", idBanco).setParameter("numOperacion", numOperacion)
                .setParameter("fechaOperacion", fechaOperacion)
                .setParameter("idTipoRegimenT", idTipoRegimen).uniqueResult();
          }
          break;
      }
      if (tbCheque != null) {
        tO_ChequeTransferencia = new TO_ChequeTransferencia();
        tO_ChequeTransferencia.setIdCorrCheque(tbCheque.getIdCorrCheque());
        tO_ChequeTransferencia.setIdCorrBancoEmpresa(
            tbCheque.getTbBancoEmpresa().getIdCorrBancoEmpresa());
        tO_ChequeTransferencia.setCodigoCheque(tbCheque.getCodigoCheque());
        tO_ChequeTransferencia.setCodigoGenerado(tbCheque.getCodigoGenerado());
        tO_ChequeTransferencia.setMonto(tbCheque.getMonto());
        tO_ChequeTransferencia.setIdTipoChequeTransferencia(tbCheque.getIdTipoChtT());
        tO_ChequeTransferencia.setDniUsuarioRegistro(tbCheque.getIdUsuarioRegistro());
        tO_ChequeTransferencia.setFechaEmision(new Fecha(tbCheque.getFechaCheque()).getFecha());
        tO_ChequeTransferencia.setFechaRegistro(new Fecha(tbCheque.getFechaRegistro()).getFecha());
        tO_ChequeTransferencia.setNumCuentaBancoCtaCte(tbCheque.getNumeroCuentaCorriente());
        tO_ChequeTransferencia.setIdEstadoChequeT(tbCheque.getIdEstadoChequeT());
        tO_ChequeTransferencia.setDescEstadoChequeT(
            Parametro.getEstadoCheque(tbCheque.getIdEstadoChequeT()).getDescripcion());
      }
    } finally {
      Sesion.cerrarSession(s);
    }
    return tO_ChequeTransferencia;
  }

  @Override
  public TO_ChequeTransferencia buscarChequeTransferenciaCodigoGeneradoTO(String codigoGenerado)
      throws Exception {
    TO_ChequeTransferencia tO_ChequeTransferencia = null;
    TbCheque tbCheque;
    Session s = null;
    try {
      s = Sesion.getSesionComercial();
      tbCheque = s.createNamedQuery("TbCheque.findByCodigoGenerado", TbCheque.class)
          .setParameter("codigoGenerado", codigoGenerado).uniqueResult();
      if (tbCheque != null) {
        TbUsuario usuario = servicioUsuario.getUsuario(tbCheque.getIdUsuarioRegistro());
        TbBancoEmpresa banco = tbCheque.getTbBancoEmpresa();
        BigDecimal montoRecaudado = administrarPagosLocal.getMontoRecaudadoDeCheque(s, tbCheque);
        tO_ChequeTransferencia = new TO_ChequeTransferencia();
        tO_ChequeTransferencia.setIdCorrCheque(tbCheque.getIdCorrCheque());
        tO_ChequeTransferencia.setIdCorrBancoEmpresa(banco.getIdCorrBancoEmpresa());
        tO_ChequeTransferencia.setDescBanco(banco.getDescripcion());
        tO_ChequeTransferencia.setCodigoCheque(tbCheque.getCodigoCheque());
        tO_ChequeTransferencia.setCodigoGenerado(tbCheque.getCodigoGenerado());
        tO_ChequeTransferencia.setMonto(tbCheque.getMonto());
        tO_ChequeTransferencia.setIdTipoChequeTransferencia(tbCheque.getIdTipoChtT());
        tO_ChequeTransferencia.setDescTipoChtT(
            Parametro.getTipoChequeTransferencia(tbCheque.getIdTipoChtT()).getDescripcion());
        tO_ChequeTransferencia.setDniUsuarioRegistro(tbCheque.getIdUsuarioRegistro());
        tO_ChequeTransferencia.setFechaEmision(new Fecha(tbCheque.getFechaCheque()).getFecha());
        tO_ChequeTransferencia.setFechaRegistro(new Fecha(tbCheque.getFechaRegistro()).getFecha());
        tO_ChequeTransferencia.setNumCuentaBancoCtaCte(tbCheque.getNumeroCuentaCorriente());
        tO_ChequeTransferencia.setDatosUsuarioRegistro(
            Funciones.getNombreCompletoApellidosNombre(usuario.getNombres(),
                usuario.getApellidoPaterno(), usuario.getApellidoMaterno()));
        tO_ChequeTransferencia.setMontoUtilizado(montoRecaudado);
        tO_ChequeTransferencia.setMontoDisponible(tbCheque.getMonto().subtract(montoRecaudado));
        tO_ChequeTransferencia.setNumOperacion(tbCheque.getNumOperacion());
        tO_ChequeTransferencia.setIdEstadoChequeT(tbCheque.getIdEstadoChequeT());
        tO_ChequeTransferencia.setDescEstadoChequeT(
            Parametro.getEstadoCheque(tbCheque.getIdEstadoChequeT()).getDescripcion());
      }
    } finally {
      Sesion.cerrarSession(s);
    }
    return tO_ChequeTransferencia;
  }

  @Override
  public synchronized String registrarChequeTransferencia(Parametro idTipoChTrT,
      DatosRegistroChequeTransferencia datosRegistroChequeTransferencia) throws Exception {
    Session s = null;
    String codigoGenerado = "";
    TbCheque tbCheque;
    TbBancoEmpresa tbBancoEmpresa;
    Transaction tx = null;
    try {
      s = Sesion.getSesionComercial();
      if (datosRegistroChequeTransferencia != null) {
        tx = Ses.beginTransaction(s);
        
        tbBancoEmpresa = tbBancoEmpresaFacadeLocal.find(s,
            datosRegistroChequeTransferencia.getIdBanco());
        if (tbBancoEmpresa == null) {
          throw new ExceptionComercial(
              "BANCO CON C&Oacute;DIGO " + datosRegistroChequeTransferencia.getIdBanco()
                  + " NO ENCONTRADO");
        }
        tbCheque = new TbCheque();
        Long idCorrCheque = s.createQuery("SELECT nextval('se_corr_cheque')", Long.class).uniqueResult();
        tbCheque.setIdCorrCheque(idCorrCheque);
        switch (idTipoChTrT) {
          case idTipoChequeTransferenciaT_CHEQUE:
            codigoGenerado = "CH" + idCorrCheque;
            tbCheque.setCodigoCheque(datosRegistroChequeTransferencia.getNumCheque());
            break;
          case idTipoChequeTransferenciaT_TRANSFERENCIA:
            codigoGenerado = "TR" + idCorrCheque;
            tbCheque.setCodigoCheque("ES TRANSFERENCIA");
            tbCheque.setNumeroCuentaCorriente(
                datosRegistroChequeTransferencia.getNumCuentaBancoCtaCte());
            tbCheque.setNumOperacion(datosRegistroChequeTransferencia.getNumOperacion());
            tbCheque.setNroDocumento(datosRegistroChequeTransferencia.getNumDocumento());
            tbCheque.setIdTipoRegimenT(
                !"".equals(datosRegistroChequeTransferencia.getIdTipoRegimenT())
                    ? datosRegistroChequeTransferencia.getIdTipoRegimenT() : null);
            tbCheque.setNroExpediente(
                !"".equals(datosRegistroChequeTransferencia.getNumExpediente())
                    ? datosRegistroChequeTransferencia.getNumExpediente() : null);
            tbCheque.setFlagRetencionJudicial(datosRegistroChequeTransferencia.getFlagJudicial());
            if (datosRegistroChequeTransferencia.getCuentaContable() == null) {//NO ES RETENCION
              TbBancoEmpresaCuentaCorriente tbBancoEmpresaCuentaCorriente = s.createNamedQuery(
                      "TbBancoEmpresaCuentaCorriente.findByIdCorrBancoEmpresaCuentaCorriente", TbBancoEmpresaCuentaCorriente.class)
                  .setParameter("idCorrBancoEmpresaCuentaCorriente",
                      datosRegistroChequeTransferencia.getIdCorrBancoEmpresaCTACTE())
                  .uniqueResult();
              if (tbBancoEmpresaCuentaCorriente == null) {
                throw new ExceptionComercial(
                    "NO SE ENCONTRÓ CUENTA CONTABLE PARA EL NÚMERO DE CUENTA CORRIENTE BANCARIA SELECCIONADA");
              }
              tbCheque.setCuentaContable(tbBancoEmpresaCuentaCorriente.getCuentaContableBancos());
            } else {
              tbCheque.setCuentaContable(datosRegistroChequeTransferencia.getCuentaContable());
            }
            break;
        }
        tbCheque.setCodigoGenerado(codigoGenerado);
        tbCheque.setIdTipoChtT(datosRegistroChequeTransferencia.getIdTipoChequeTransferencia());
        tbCheque.setIdUsuarioRegistro(this.servicioUsuario.getDniUsuario());
        tbCheque.setMonto(datosRegistroChequeTransferencia.getMontoChequeTransferencia());
        tbCheque.setFechaRegistro(new Fecha().getDate());
        tbCheque.setFechaCheque(
            new Fecha(datosRegistroChequeTransferencia.getFechaEmision()).getDate());
        tbCheque.setTbBancoEmpresa(tbBancoEmpresa);
        tbCheque.setObservaciones(datosRegistroChequeTransferencia.getObservaciones());
        tbCheque.setIdEstadoChequeT(Parametro.IdEstadoCheque_ACTIVO.getShort());
        s.persist(tbCheque);
        s.flush();
        tx.commit();
      }
    } catch (ExceptionComercial e) {
      if (tx != null) {
        tx.rollback();
      }
      throw e;
    } finally {
      Sesion.cerrarSession(s);
    }
    return codigoGenerado;
  }

  @Override
  public List<TO_ChequeTransferencia> buscarChequesTransferencias(Integer opcion,
      String codGenerado, String idTipoChtT, Long idCorrBanco, Date fecRegistro,
      String dniRecaudador) throws Exception {
    Session s = null;
    List<TO_ChequeTransferencia> lista = null;
    TO_ChequeTransferencia toCheque;
    try {
      s = Sesion.getSesionComercial();
      switch (opcion) {
        case 1:
          lista = new ArrayList<TO_ChequeTransferencia>();
          toCheque = buscarChequeTransferenciaCodigoGeneradoTO(codGenerado);
          if (toCheque != null) {
            lista.add(toCheque);
          }
          break;
        case 2:
          lista = tbChequeFacadeLocal.buscarChequesTransferencias(s, idTipoChtT, idCorrBanco,
              fecRegistro, dniRecaudador);
          break;
      }
    } catch (ExceptionComercial e) {
      throw e;
    } finally {
      Sesion.cerrarSession(s);
    }
    return lista;
  }

  @Override
  public List<TO_GestionCobranzaTotales> gestionCobranzaTotales(
      Integer idProvincia,
      Integer idDistrito,
      Integer idSector,
      Integer idCiclo,
      Integer numZona,
      String idSituacionConagua,
      String idClaseCategoria,
      String idModoConvenio,
      BigDecimal deudaMinima,
      boolean recibosVencidos
  ) throws Exception {
      Session s = null;
      List<TO_GestionCobranzaTotales> lista = new ArrayList<>();

      try {
          s = Sesion.getSesionComercial();

          String sql = """
              SELECT * FROM sp_cob_gestion_cobranza_totales(
              :idProvincia, :idDistrito, :idSector,
              :idCiclo, :numZona, :idSituacionConagua, :idClaseCategoria,
              :idModoConvenio, :deudaMinima, :dniUsuario, :recibosVencidos)""";

          List<Object[]> resultados = s.createNativeQuery(sql, Object[].class)
              .setParameter("idProvincia", idProvincia)
              .setParameter("idDistrito", idDistrito)
              .setParameter("idSector", idSector)
              .setParameter("idCiclo", idCiclo)
              .setParameter("numZona", numZona)
              .setParameter("idSituacionConagua", idSituacionConagua)
              .setParameter("idClaseCategoria", idClaseCategoria)
              .setParameter("idModoConvenio", idModoConvenio)
              .setParameter("deudaMinima", deudaMinima)
              .setParameter("dniUsuario", servicioUsuario.getDniUsuario())
              .setParameter("recibosVencidos", recibosVencidos)
              .getResultList();

          for (Object[] row : resultados) {
              TO_GestionCobranzaTotales item = new TO_GestionCobranzaTotales();
              int i = 0;
              item.setIdProvincia((Integer) row[i++]);
              item.setIdDistrito((Integer) row[i++]);
              item.setDescripcionProvincia((String) row[i++]);
              item.setDescripcionDistrito((String) row[i++]);
              item.setIdSector((Integer) row[i++]);
              item.setIdCategoria((Integer) row[i++]);
              item.setDescripcionCategoria((String) row[i++]);

              item.setUnMS(BigInteger.valueOf(((Number) row[i++]).longValue()));
              item.setUnMD(new BigDecimal(((Number) row[i++]).toString()));
              item.setDosMS(BigInteger.valueOf(((Number) row[i++]).longValue()));
              item.setDosMD(new BigDecimal(((Number) row[i++]).toString()));
              item.setTresMS(BigInteger.valueOf(((Number) row[i++]).longValue()));
              item.setTresMD(new BigDecimal(((Number) row[i++]).toString()));
              item.setCuatroASeisMS(BigInteger.valueOf(((Number) row[i++]).longValue()));
              item.setCuatroASeisMD(new BigDecimal(((Number) row[i++]).toString()));
              item.setMasDeSeisMS(BigInteger.valueOf(((Number) row[i++]).longValue()));
              item.setMasDeSeisMD(new BigDecimal(((Number) row[i++]).toString()));
              item.setJudicialS(BigInteger.valueOf(((Number) row[i++]).longValue()));
              item.setJudicialD(new BigDecimal(((Number) row[i++]).toString()));
              item.setTotalS(BigInteger.valueOf(((Number) row[i++]).longValue()));
              item.setTotalD(new BigDecimal(((Number) row[i++]).toString()));
              item.setTotalUnMS(BigInteger.valueOf(((Number) row[i++]).longValue()));
              item.setTotalUnMD(new BigDecimal(((Number) row[i++]).toString()));
              item.setTotalDosMS(BigInteger.valueOf(((Number) row[i++]).longValue()));
              item.setTotalDosMD(new BigDecimal(((Number) row[i++]).toString()));
              item.setTotalTresMS(BigInteger.valueOf(((Number) row[i++]).longValue()));
              item.setTotalTresMD(new BigDecimal(((Number) row[i++]).toString()));
              item.setTotalCuatroASeisMS(BigInteger.valueOf(((Number) row[i++]).longValue()));
              item.setTotalCuatroASeisMD(new BigDecimal(((Number) row[i++]).toString()));
              item.setTotalMasDeSeisMS(BigInteger.valueOf(((Number) row[i++]).longValue()));
              item.setTotalMasDeSeisMD(new BigDecimal(((Number) row[i++]).toString()));
              item.setTotalJudicialS(BigInteger.valueOf(((Number) row[i++]).longValue()));
              item.setTotalJudicialD(new BigDecimal(((Number) row[i++]).toString()));
              item.setTotalizadoS(BigInteger.valueOf(((Number) row[i++]).longValue()));
              item.setTotalizadoD(new BigDecimal(((Number) row[i++]).toString()));

              lista.add(item);
          }

          if (lista.isEmpty()) {
              throw new ExceptionComercial("SIN RESULTADOS");
          }

      } catch (Exception e) {
          e.printStackTrace();
          throw e; // Opcional: relanzar si quieres que el controlador maneje la excepción
      } finally {
          Sesion.cerrarSession(s);
      }

      return lista;
  }



  @Override
  public List<TO_GestionCobranzaDetalle> gestionCobranzaDetalle(Integer idProvincia,
      Integer idDistrito, Integer idCategoria, Integer idSector, Integer numCaso,
      Boolean flagTotalizado, Boolean flagArchivo, String cadenaSuministro, boolean recibosVencidos)
      throws Exception {
    Session s = null;
    List<TO_GestionCobranzaDetalle> lista = new ArrayList<>();

    try {
      s = Sesion.getSesionComercial();
      
      String sql = """
              select * 
              from sp_cob_gestion_cobranza_detalle(
              :idProvincia,:idDistrito,:idCategoria,
              :idSector,:numCaso,:flagTotalizado,
              :flagArchivo,:cadenaSuministro,:dniUsuario,
              :id_gestion_cobranza,:recibosVencidos)""";

      List<Object[]> resultados = s.createNativeQuery(sql, Object[].class)
          .setParameter("idProvincia", idProvincia == null ? -1 : idProvincia)
          .setParameter("idDistrito", idDistrito == null ? -1 : idDistrito)
          .setParameter("idCategoria", idCategoria == null ? -1 : idCategoria)
          .setParameter("idSector", idSector == null ? -1 : idSector)
          .setParameter("numCaso", numCaso == null ? -1 : numCaso)
          .setParameter("flagTotalizado", flagTotalizado != null && flagTotalizado)
          .setParameter("flagArchivo", flagArchivo)
          .setParameter("cadenaSuministro", cadenaSuministro)
          .setParameter("dniUsuario", servicioUsuario.getDniUsuario())
          .setParameter("id_gestion_cobranza", -1L) // id_gestion_cobranza
          .setParameter("recibosVencidos", recibosVencidos)
          .getResultList();

      for (Object[] row : resultados) {
        TO_GestionCobranzaDetalle item = new TO_GestionCobranzaDetalle();
        int i = 0;
        item.setNumInscripcion((BigInteger) row[i++]);
        item.setIdProvincia((Integer) row[i++]);
        item.setIdDistrito((Integer) row[i++]);
        item.setIdSector((Integer) row[i++]);
        item.setCodCatastral((String) row[i++]);
        item.setIdCategoriaT((Integer) row[i++]);
        item.setIdTipoDocumentoT((String) row[i++]);
        item.setDesTipoDocumentoT((String) row[i++]);
        item.setIdCliente((String) row[i++]);
        item.setNombreCliente((String) row[i++]);
        item.setDireccionPredio((String) row[i++]);
        item.setIdMedidor((String) row[i++]);
        item.setMesesDeuda((Integer) row[i++]);
        item.setMontoDeuda((BigDecimal) row[i++]);
        item.setMontoIncremento((BigDecimal) row[i++]);
        item.setMontoRebaja((BigDecimal) row[i++]);
        item.setSaldo((BigDecimal) row[i++]);
        item.setFlagConvenio((Boolean) row[i++]);
        item.setFlagJudicial((Boolean) row[i++]);
        item.setFlagHabilitado((Boolean) row[i++]);
        item.setUltimoImpedimentoCierre((String) row[i++]);
        item.setV_fecha_ultimo_recibo_facturado(row[i++] != null ? row[i - 1].toString() : null); // String
        item.setV_fecha_vencimiento_ultimo_recibo_facturado((Date) row[i++]);
        item.setV_numero_convenio((String) row[i++]);
        item.setV_fecha_convenio((Date) row[i++]);
        item.setV_tipo_convenio((String) row[i++]);

        lista.add(item);
      }

      if (lista.isEmpty()) {
        throw new ExceptionComercial("SIN RESULTADOS");
      }

    } finally {
      Sesion.cerrarSession(s);
    }

    return lista;
  }

  @Override
  public BigInteger gestionCobranzaDetalleGuardar(String idTipoGestionCobranzaT,
      Integer idProvincia, Integer idDistrito, Integer idSector, Integer idCiclo, Integer numZona,
      String idSituacionConaguaT, String idClaseCategoriaT, String idModoConvenioT,
      BigDecimal deudaMinima, Integer idProvinciaDet, Integer idDistritoDet, Integer idCategoriaDet,
      Integer idSectorDet, Integer numCaso, String desCaso, Boolean flagTotalizado,
      Boolean flagArchivo, String nombreArchivo, String cadenaSuministro, boolean recibosVencidos)
      throws Exception {
    Session s = null;
    BigInteger idGestionCobranza = null;
    try {
      s = Sesion.getSesionComercial();
      
      String sql = """
              select * 
              from sp_cob_gestion_cobranza_detalle_guardar(
              :dniUsuario,:usuarioLogueado,:idTipoGestionCobranza,
              :idProvincia,:idDistrito,:idSector,:idCiclo,
              :numZona,:idSituacionConagua,:idClaseCategoria,
              :idModoConvenio,:deudaMinima,:idProvinciaDet,
              :idDistritoDet,:idCategoriaDet,:idSectorDet,
              :numCaso,:desCaso,:flagTotalizado,:flagArchivo,
              :nombreArchivo,:cadenaSuministro,:recibosVencidos)""";
      
      idGestionCobranza = s.createNativeQuery(sql, BigInteger.class)
          .setParameter("dniUsuario", servicioUsuario.getDniUsuario())
          .setParameter("usuarioLogueado", servicioUsuario.getUsuarioLogueado())
          .setParameter("idTipoGestionCobranza", idTipoGestionCobranzaT)
          .setParameter("idProvincia", idProvincia == null ? -1 : idProvincia)
          .setParameter("idDistrito", idDistrito == null ? -1 : idDistrito)
          .setParameter("idSector", idSector == null ? -1 : idSector)
          .setParameter("idCiclo", idCiclo == null ? -1 : idCiclo)
          .setParameter("numZona", numZona == null ? -1 : numZona)
          .setParameter("idSituacionConagua", idSituacionConaguaT)
          .setParameter("idClaseCategoria", idClaseCategoriaT)
          .setParameter("idModoConvenio", idModoConvenioT)
          .setParameter("deudaMinima", deudaMinima)
          .setParameter("idProvinciaDet", idProvinciaDet == null ? -1 : idProvinciaDet)
          .setParameter("idDistritoDet", idDistritoDet == null ? -1 : idDistritoDet)
          .setParameter("idCategoriaDet", idCategoriaDet == null ? -1 : idCategoriaDet)
          .setParameter("idSectorDet", idSectorDet == null ? -1 : idSectorDet)
          .setParameter("numCaso", numCaso == null ? -1 : numCaso)
          .setParameter("desCaso", desCaso)
          .setParameter("flagTotalizado", flagTotalizado != null && flagTotalizado)
          .setParameter("flagArchivo", flagArchivo)
          .setParameter("nombreArchivo", !nombreArchivo.isEmpty() ? nombreArchivo : null)
          .setParameter("cadenaSuministro", cadenaSuministro) // se envia los suministros de la tabla detalle
          .setParameter("recibosVencidos", recibosVencidos)
          .uniqueResult();

      if (idGestionCobranza == null) {
        throw new ExceptionComercial("SIN RESULTADOS");
      }
    } finally {
      Sesion.cerrarSession(s);
    }
    return idGestionCobranza;
  }

  @Override
  public List<TO_GestionCobranzaSeguimiento> gestionCobranzaSeguimiento(Long idGestionCobranza,
      boolean recibosVencidos) {
    Session s = null;
    List<TO_GestionCobranzaSeguimiento> lista = new ArrayList<>();

    try {
      s = Sesion.getSesionComercial();
      
      String sql = """
        select * 
        from sp_cob_gestion_cobranza_seguimiento(
        :idGestionCobranza, :recibosVencidos)""";
      
      List<Object[]> resultados = s.createNativeQuery(sql, Object[].class)
          .setParameter("idGestionCobranza", idGestionCobranza)
          .setParameter("recibosVencidos", recibosVencidos)
          .getResultList();

      for (Object[] row : resultados) {
        TO_GestionCobranzaSeguimiento item = new TO_GestionCobranzaSeguimiento();
        int i = 0;
        item.setNumInscripcion((BigInteger) row[i++]);
        item.setIdCliente((String) row[i++]);
        item.setNombreCliente((String) row[i++]);
        item.setDireccionPredio((String) row[i++]);
        item.setMesesDeudaInicial((Integer) row[i++]);
        item.setSaldoInicial((BigDecimal) row[i++]);
        item.setTotalSaldoInicial((BigDecimal) row[i++]);
        item.setMesesDeudaActual((Integer) row[i++]);
        item.setSaldoActual((BigDecimal) row[i++]);
        item.setTotalSaldoActual((BigDecimal) row[i++]);
        item.setDeudaCancelada((BigDecimal) row[i++]);
        item.setTotalDeudaCancelada((BigDecimal) row[i++]);
        item.setEficienciaIndividual((BigDecimal) row[i++]);
        item.setEficienciaTotal((BigDecimal) row[i++]);
        item.setDesProvincia((String) row[i++]);
        item.setDesDistrito((String) row[i++]);
        item.setDesCategoria((String) row[i++]);
        item.setIdSector((Integer) row[i++]);
        item.setZona((String) row[i++]);
        item.setDeudaMinima((BigDecimal) row[i++]);
        item.setFechaRegistro((String) row[i++]);
        item.setDesCaso((String) row[i++]);
        item.setFlagArchivo((Boolean) row[i++]);
        item.setNombreArchivo((String) row[i++]);

        lista.add(item);
      }

      if (lista.isEmpty()) {
        throw new ExceptionComercial("SIN RESULTADOS");
      }

    } finally {
      Sesion.cerrarSession(s);
    }

    return lista;
  }

  @Override
  public List<TO_GestionCobranza> gestionCobranzaBuscar(Integer tipoBusqueda, Integer idProvincia,
      Integer idDistrito, String fechaInicio, String fechaFin, String nombreArchivo)
      throws Exception {
    Session s = null;
    List<TO_GestionCobranza> lista = new ArrayList<>();

    try {
      s = Sesion.getSesionComercial();
      
      String sql = """
        select * 
        from sp_cob_gestion_cobranza_buscar(
        :tipoBusqueda,:idProvincia,:idDistrito,
        :fechaInicio,:fechaFin,:nombreArchivo)""";
      
      List<Object[]> resultados = s.createNativeQuery(sql, Object[].class)
          .setParameter("tipoBusqueda", tipoBusqueda)
          .setParameter("idProvincia", idProvincia == null ? -1 : idProvincia)
          .setParameter("idDistrito", idDistrito == null ? -1 : idDistrito)
          .setParameter("fechaInicio", fechaInicio)
          .setParameter("fechaFin", fechaFin)
          .setParameter("nombreArchivo", nombreArchivo)
          .getResultList();

      for (Object[] row : resultados) {
        TO_GestionCobranza item = new TO_GestionCobranza();
        int i = 0;
        item.setIdGestionCobranza((BigInteger) row[i++]);
        item.setFechaRegistro((String) row[i++]);
        item.setIdUsuarioGeneracion((String) row[i++]);
        item.setNombreUsuarioGeneracion((String) row[i++]);
        item.setTotalSuministro((Integer) row[i++]);
        item.setTotalDeuda((BigDecimal) row[i++]);
        item.setDesProvinciaDetalle((String) row[i++]);
        item.setDesDistritoDetalle((String) row[i++]);
        item.setDesCategoriaDetalle((String) row[i++]);
        item.setIdSectorDetalle((Integer) row[i++]);
        item.setFlagArchivo((Boolean) row[i++]);
        item.setNombreArchivo((String) row[i++]);
        lista.add(item);
      }

      if (lista.isEmpty()) {
        throw new ExceptionComercial("SIN RESULTADOS");
      }

    } finally {
      Sesion.cerrarSession(s);
    }

    return lista;
  }

  @Override
  public List<me_TableBeanBinding_Previo_Suministros_Reapertura> getListaSuministrosAlDiaParaReaperturas(
      int idProvincia, int idDistrito, String fechaPago) throws Exception {
    List<me_TableBeanBinding_Previo_Suministros_Reapertura> lista = null;
    Session s = null;
    try {
      s = Sesion.getSesionComercial();
      lista = s.createNamedQuery(
              "me_TableBeanBinding_Previo_Suministros_Reapertura.getPrevioSuministrosAlDiaParaReaperturas", me_TableBeanBinding_Previo_Suministros_Reapertura.class)
          .setParameter("idProvincia", idProvincia)
          .setParameter("idDistrito", idDistrito)
          .setParameter("fechaPago", fechaPago)
          .list();
    } finally {
      Sesion.cerrarSession(s);
    }

    return lista;
  }
}
