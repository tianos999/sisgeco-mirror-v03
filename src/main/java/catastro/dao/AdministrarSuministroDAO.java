package catastro.dao;

import static helper.HibernateUtil.persistOrMerge;

import catastro.recurso.RespuestaRegistrarSuministro;
import comercial.dao.entity.TbClienteFacadeLocal;
import comercial.dao.entity.TbConexionAguaFacadeLocal;
import comercial.dao.entity.TbConexionDesagueFacadeLocal;
import comercial.dao.entity.TbContratoSuministroFacadeLocal;
import comercial.dao.entity.TbDocumentosEscaneadosFacadeLocal;
import comercial.dao.entity.TbRutaRepartoFacadeLocal;
import comercial.dao.entity.TbSecuenciaRepartoFacadeLocal;
import comercial.dao.entity.TbSuministroFacadeLocal;
import comercial.dao.entity.TbSuministroUsuarioFacadeLocal;
import comercial.dao.entity.TbUnidadUsoClienteFacadeLocal;
import comercial.dao.entity.TbUnidusoFacadeLocal;
import comercial.entity.TbAmbitoTarifarioCategoria;
import comercial.entity.TbAmbitoTarifarioCategoriaVolumenesAsignados;
import comercial.entity.TbCategoria;
import comercial.entity.TbCliente;
import comercial.entity.TbClienteDireccion;
import comercial.entity.TbClientePK;
import comercial.entity.TbComportamientoComercial;
import comercial.entity.TbComprobantePago;
import comercial.entity.TbConexionAgua;
import comercial.entity.TbConexionDesague;
import comercial.entity.TbContratoSuministro;
import comercial.entity.TbContratoSuministroPendiente;
import comercial.entity.TbConvenio;
import comercial.entity.TbCuentaCorriente;
import comercial.entity.TbCuentaCorrienteDetalle;
import comercial.entity.TbDistritoAmbitoTarifario;
import comercial.entity.TbDocumentosEscaneados;
import comercial.entity.TbFichaCatastral;
import comercial.entity.TbFichaCatastralCliente;
import comercial.entity.TbFichaCatastralConexionAgua;
import comercial.entity.TbFichaCatastralConexionDesague;
import comercial.entity.TbFichaCatastralCroquis;
import comercial.entity.TbFichaCatastralMedidor;
import comercial.entity.TbFichaCatastralPredio;
import comercial.entity.TbFichaCatastralPredioDireccion;
import comercial.entity.TbFichaCatastralSuministro;
import comercial.entity.TbFichaCatastralUnidadUso;
import comercial.entity.TbGrupo;
import comercial.entity.TbHistoricoCodigoCatastral;
import comercial.entity.TbManzana;
import comercial.entity.TbNota;
import comercial.entity.TbOficioRpta;
import comercial.entity.TbPredio;
import comercial.entity.TbPredioDireccion;
import comercial.entity.TbPredioTitular;
import comercial.entity.TbReciboColateral;
import comercial.entity.TbReciboFacturacion;
import comercial.entity.TbRutaReparto;
import comercial.entity.TbSectorComercial;
import comercial.entity.TbSecuenciaLectura;
import comercial.entity.TbSecuenciaReparto;
import comercial.entity.TbSecuenciaRepartoPK;
import comercial.entity.TbSeguimientoSolicitudServicio;
import comercial.entity.TbSolicitudDatosComplementarios;
import comercial.entity.TbSolicitudDatosComplementariosPK;
import comercial.entity.TbSolicitudServicio;
import comercial.entity.TbSolicitudServiciosSolicitados;
import comercial.entity.TbSolicitudServiciosSolicitadosPK;
import comercial.entity.TbSuministro;
import comercial.entity.TbSuministroSubsidiado;
import comercial.entity.TbSuministroTitular;
import comercial.entity.TbUnidadUso;
import comercial.entity.TbUnidadUsoCliente;
import comercial.entity.TbUnidadUsoNombreComercial;
import comercial.helper.Parametro;
import comercial.helper.Sesion;
import exceptions.ExceptionAdministrarSuministro;
import exceptions.ExceptionComercial;
import helper.Fecha;
import helper.Funciones;
import helper.PropiedadesSistema;
import helper.Ses;
import jakarta.persistence.NoResultException;
import java.math.BigDecimal;
import java.math.BigInteger;
import java.sql.CallableStatement;
import java.sql.Connection;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import javax.sql.DataSource;

import jakarta.transaction.Transactional;
import net.sf.json.JSONObject;
import org.hibernate.Session;
import org.hibernate.Transaction;
import org.hibernate.query.MutationQuery;
import org.hibernate.query.NativeQuery;
import org.hibernate.query.Query;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.jdbc.datasource.DataSourceTransactionManager;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Repository;
import pojo.Suministro;
import pojo.entity.TablaTemporal;
import pojo.entity.TableBeanBinding_BuscarPredioPorNumInscripcion;
import pojo.entity.TableBeanBinding_Cliente;
import pojo.entity.TableBeanBinding_ClienteDireccion;
import pojo.entity.TableBeanBinding_ConexionAgua;
import pojo.entity.TableBeanBinding_ConexionDesague;
import pojo.entity.TableBeanBinding_SecuenciaReparto;
import pojo.entity.TableBeanBinding_SuministroDireccion;
import pojo.entity.TableBeanBinding_SuministroTitular;
import pojo.entity.ca_Suministros_Secuenciar_x_Grupo;
import pojo.entity.ca_TableBeanBinding_Suministros_Hijos;
import pojo.entity.ca_TableBeanBinding_Suministros_x_CodCastastral;
import pojo.entity.ca_TableBeanBinding_UnidadUso_Suministro;
import pojo.entity.ca_TableBinding_SuministroPorPredio;
import pojo.entity.mac_TableBeanBinding_ComportamientoComercial_Inicial;
import pojo.entity.mac_TableBeanBinding_Cuenta_Corriente_Inicial;
import pojo.entity.med_TableBeanBinding_HistoricoConsumoPeriodo;
import seguridad.servicios.ServicioUsuario;
import to.TO_SecuenciarSuministro_x_Grupo;
import to.TO_SuministroGrupo;
import to.TO_TableBeanBinding_Cliente_UnidadUso;
import to.TO_TableBeanBinding_SumiUsuario;
import to.TO_TableBeanBinding_UnidadUso;

/**
 *
 * @author Propietario
 */
@Repository
public class AdministrarSuministroDAO implements AdministrarSuministroDAOLocal {

  private static Logger verlog = LoggerFactory.getLogger(AdministrarSuministroDAO.class);

  @Autowired
  private ServicioUsuario servicioUsuario;
  @Autowired
  private TbConexionAguaFacadeLocal tbConexionAguaFacadeLocal;
  @Autowired
  private TbConexionDesagueFacadeLocal tbConexionDesagueFacadeLocal;
  @Autowired
  private TbSuministroFacadeLocal tbSuministroFacadeLocal;
  @Autowired
  private TbSuministroUsuarioFacadeLocal tbSuministroUsuarioFacadeLocal;
  @Autowired
  private TbUnidusoFacadeLocal tbUnidusoFacadeLocal;
  @Autowired
  private TbDocumentosEscaneadosFacadeLocal tbDocumentosEscaneadosFacadeLocal;
  @Autowired
  private TbClienteFacadeLocal tbClienteFacadeLocal;
  @Autowired
  private TbUnidadUsoClienteFacadeLocal tbUnidadUsoClienteFacadeLocal;
  @Autowired
  private TbRutaRepartoFacadeLocal tbRutaRepartoFacadeLocal;
  @Autowired
  private TbSecuenciaRepartoFacadeLocal tbSecuenciaRepartoFacadeLocal;
  @Autowired
  private TbContratoSuministroFacadeLocal tbContratoSuministroFacadeLocal;
  @Autowired
  @Qualifier("comercialDs")
  private DataSource dsComercial;

  private DataSourceTransactionManager traComercial;

  public void setTbRutaRepartoFacadeLocal(TbRutaRepartoFacadeLocal tbRutaRepartoFacadeLocal) {
    this.tbRutaRepartoFacadeLocal = tbRutaRepartoFacadeLocal;
  }

  public void setDsComercial(DataSource dsComercial) {
    this.dsComercial = dsComercial;
  }

  public void setTbSecuenciaRepartoFacadeLocal(
      TbSecuenciaRepartoFacadeLocal tbSecuenciaRepartoFacadeLocal) {
    this.tbSecuenciaRepartoFacadeLocal = tbSecuenciaRepartoFacadeLocal;
  }

  public void setTraComercial(DataSourceTransactionManager traComercial) {
    this.traComercial = traComercial;
    dsComercial = traComercial.getDataSource();
  }

  public DataSource getDsComercial() {
    return dsComercial;
  }

  public TbRutaRepartoFacadeLocal getTbRutaRepartoFacadeLocal() {
    return tbRutaRepartoFacadeLocal;
  }

  public TbSecuenciaRepartoFacadeLocal getTbSecuenciaRepartoFacadeLocal() {
    return tbSecuenciaRepartoFacadeLocal;
  }

  public DataSourceTransactionManager getTraComercial() {
    return traComercial;
  }

  @Override
  public String guardarSuministro(Session s, TbSuministro tbSuministro,
      TbConexionAgua tbConexionAgua, TbConexionDesague tbConexionDesague,
      List<TO_TableBeanBinding_UnidadUso> listaTOUnidadUso, TbSuministroTitular tbSuministroUsuario,
      TbSolicitudServicio tbSolicitudServicio, TbPredio tbPredio) throws Exception {
    JSONObject objRespuesta = new JSONObject();
    Transaction tx = null;

    try {
      tx = Ses.beginTransaction(s);

      if (tbSuministroUsuario != null) {

        String sql = """
            select count(*)
            from tb_cliente as o
            where o.id_tipo_documento_t= :idTipoDocumentoT
            and o.id_cliente= :idCliente""";

        Query<Integer> qx = s.createNativeQuery(sql, Integer.class)
            .setParameter("idTipoDocumentoT", tbSuministroUsuario.getTbCliente().getTbClientePK().getIdTipoDocumentoT())
            .setParameter("idCliente", tbSuministroUsuario.getTbCliente().getTbClientePK().getIdCliente());

        int num_clien = qx.uniqueResult();
        
        if (num_clien < 1) {
          s.persist(tbSuministroUsuario.getTbCliente().getTbClienteDireccion());
          TbCliente tbCliente = tbSuministroUsuario.getTbCliente();
          Long idCorrCliente =
              s.createNativeQuery("SELECT nextval('tb_cliente_id_corr_cliente_seq')", Long.class)
                  .uniqueResult();
          tbCliente.setFechaRegistro(new Fecha().getDate());
          tbCliente.setIdUsuarioRegistro(servicioUsuario.getUsuario().getIdUsuario());
          tbCliente.setNombreUsuarioRegistro(servicioUsuario.getUsuario().getNombreCalculado());
          tbCliente.setIdCorrCliente(idCorrCliente);
          s.persist(tbCliente);
        }
        s.flush();
      }
      
      if (tbSuministro.getTbClienteRucEstablecimiento() != null) {
        s.persist(tbSuministro.getTbClienteRucEstablecimiento());
        s.flush();
      }
      
      tbSuministro.setVolumenPromUlt(-1);
      tbSuministro.setIdTipoVolumenPromedioT(Parametro.idTipoVolumen_AUTOMATICO.getVal());
      tbSuministro.setVolumenPendiente(0);
      tbSuministro.setSaldoPendiente((double) 0);
      tbSuministro.setFlagVentaAguaCredito(Boolean.FALSE);
      // agregamos datos de usuario que registra suministro
      tbSuministro.setIdUsuarioRegistro(servicioUsuario.getUsuario().getIdUsuario());
      tbSuministro.setNombreUsuarioRegistro(servicioUsuario.getUsuario().getNombreCalculado());
      s.persist(tbSuministro);
      s.flush();

      if (tbPredio != null) {
        s.merge(tbPredio);
        s.flush();
      }

      if (tbConexionAgua != null) {
        tbConexionAgua.setNumInscripcion(tbSuministro.getNumInscripcion());
        tbConexionAgua.setTbSuministro(tbSuministro);
        s.persist(tbConexionAgua);
        s.flush();
      }

      if (tbConexionDesague != null) {
        tbConexionDesague.setNumInscripcion(tbSuministro.getNumInscripcion());
        tbConexionDesague.setTbSuministro(tbSuministro);
        s.persist(tbConexionDesague);
        s.flush();
      }

      if (tbSuministroUsuario != null) {
        tbSuministroUsuario.setIdTipoResponsableT(tbSuministroUsuario.getIdTipoResponsableT());
        tbSuministroUsuario.setHabilitado(tbSuministroUsuario.getHabilitado());
        tbSuministroUsuario.setFechaAlta(tbSuministroUsuario.getFechaAlta());
        tbSuministroUsuario.setTbSuministro(tbSuministro);
        tbSuministroUsuario.setIdUsuarioRegistroAlta(servicioUsuario.getDniUsuario());
        s.persist(tbSuministroUsuario);
        s.flush();
      }

      boolean isConsumoMedido = false;
      if (listaTOUnidadUso != null) {
        if (!listaTOUnidadUso.isEmpty()) {
          for (TO_TableBeanBinding_UnidadUso toTemp : listaTOUnidadUso) {
            TbUnidadUso tbUnidadUso = toTemp.getTbUnidadUso();
            tbUnidadUso.setIdProvincia(tbSuministro.getIdProvincia());
            tbUnidadUso.setIdDistrito(tbSuministro.getIdDistrito());
            tbUnidadUso.setTbSuministro(tbSuministro);
            tbUnidadUso.setNumHabitantes(tbUnidadUso.getNumHabitantes());
            tbUnidadUso.setProrrateo(tbUnidadUso.getProrrateo());
            tbUnidadUso.setIdCiiuT(tbUnidadUso.getIdCiiuT());

            if (tbUnidadUso.getIdTipoConsumoT().equals("1")) {
              isConsumoMedido = true;
            }
            tbUnidadUso.setIdTipoConsumoT(tbUnidadUso.getIdTipoConsumoT());
            tbUnidadUso.setVigente(tbUnidadUso.getVigente());
            s.persist(tbUnidadUso);

            TbUnidadUsoCliente toClienteUU = toTemp.getTbUnidadUsoCliente();
            toClienteUU.setTbUnidadUso(tbUnidadUso);

            String sql = """
                select count(*)
                from tb_cliente as o
                where o.id_tipo_documento_t = :idTipoDocumento
                and o.id_cliente = :idCliente""";

            Query<Integer> qx = s.createNativeQuery(sql, Integer.class)
                .setParameter("idTipoDocumento",
                    toClienteUU.getTbCliente().getTbClientePK().getIdTipoDocumentoT())
                .setParameter("idCliente",
                    toClienteUU.getTbCliente().getTbClientePK().getIdCliente());

            int num_clien = qx.uniqueResult();
            if (num_clien < 1) {
              s.persist(toClienteUU.getTbCliente().getTbClienteDireccion());
              s.persist(toClienteUU.getTbCliente());
            }
            s.persist(toClienteUU);
            s.flush();
            s.clear();
          }

        }
      }
      // Despues de guardar las unidades de uso, actualizamos la categoria principal de suministro
      actualizarIdCorrCategoriaSuministro(s, tbSuministro.getNumInscripcion());

      String numSolicitud = "";

      if (tbSolicitudServicio != null) {
        s.persist(tbSolicitudServicio);
        numSolicitud = String.valueOf(tbSolicitudServicio.getNumSolicitud());
        s.flush();
        TbCliente tbCliente = tbSuministroUsuario.getTbCliente();
        TbClienteDireccion tbClienteDireccion = tbCliente.getTbClienteDireccion();
        TbSolicitudDatosComplementarios sdc = new TbSolicitudDatosComplementarios();
        sdc.setTbSolicitudDatosComplementariosPK(
            new TbSolicitudDatosComplementariosPK(tbSolicitudServicio.getNumSolicitud(), "1"));
        sdc.setCodigoCliente(tbCliente.getTbClientePK().getIdCliente());
        sdc.setIdTipoDocumentoT(tbCliente.getTbClientePK().getIdTipoDocumentoT());
        sdc.setNombre(tbCliente.getNombreCliente());
        sdc.setApellidoPaterno(tbCliente.getApellidoPaterno());
        sdc.setApellidoMaterno(tbCliente.getApellidoMaterno());
        sdc.setTelefono(tbCliente.getTelefonoCliente());
        sdc.setCelular(tbCliente.getCelularCliente());
        sdc.setDireccion(tbClienteDireccion.getDireccion());
        sdc.setIdProvincia(tbSolicitudServicio.getIdProvincia());
        sdc.setIdDistrito(tbSolicitudServicio.getIdDistrito());
        sdc.setNumZona(tbClienteDireccion.getNumZona());
        sdc.setNumVia(tbClienteDireccion.getNumVia());
        s.persist(sdc);
        s.flush();

        TbSolicitudServiciosSolicitados tbSolicitudServiciosSolicitados =
            new TbSolicitudServiciosSolicitados();// 11: SERVICIO INSTALACION DE MEDIDOR
        tbSolicitudServiciosSolicitados.setTbSolicitudServiciosSolicitadosPK(
            new TbSolicitudServiciosSolicitadosPK(tbSolicitudServicio.getNumSolicitud(),
                Parametro.SERVICIO_InstalacionMedidor.getInt()));
        tbSolicitudServiciosSolicitados.setPrecio(BigDecimal.ZERO);
        tbSolicitudServiciosSolicitados.setCantidad(1);
        s.persist(tbSolicitudServiciosSolicitados);
        s.flush();

        TbSeguimientoSolicitudServicio tbSeguimientoSolicitudServicio =
            new TbSeguimientoSolicitudServicio();
        tbSeguimientoSolicitudServicio.setFechaSeguimiento(new Fecha().getDate());
        tbSeguimientoSolicitudServicio.setFechaTareaRealizada(new Fecha().getDate());
        tbSeguimientoSolicitudServicio.setIdAreaActualT(tbSolicitudServicio.getIdAreaInicialT());
        tbSeguimientoSolicitudServicio.setIdAreaSiguienteT(Parametro.IdArea_MEDICION.getVal());
        tbSeguimientoSolicitudServicio.setIdUsuario(tbSolicitudServicio.getIdUsuario());

        if (isConsumoMedido) {
          tbSeguimientoSolicitudServicio.setTareaAreaActual(
              "REGISTRO DE SUMINISTRO CON TIPO DE CONSUMO MEDIDO EN UNIDAD DE USO");
        } else {
          tbSeguimientoSolicitudServicio.setTareaAreaActual("REGISTRO DE SUMINISTRO CON PMO");
        }

        tbSeguimientoSolicitudServicio.setTareaAreaSiguiente("INSTALACION DE MEDIDOR");
        tbSeguimientoSolicitudServicio.setTbSolicitudServicio(tbSolicitudServicio);
        s.persist(tbSeguimientoSolicitudServicio);
        s.flush();
        tbSolicitudServicio
            .setNumSeguimientoUlt(tbSeguimientoSolicitudServicio.getNumSeguimiento());
        s.merge(tbSolicitudServicio);
        s.flush();
      }
      int idProvincia = tbSuministro.getIdProvincia();
      int idDistrito = tbSuministro.getIdDistrito();

      TbHistoricoCodigoCatastral tbHistoricoCodigoCatastral;
      tbHistoricoCodigoCatastral = new TbHistoricoCodigoCatastral();
      tbHistoricoCodigoCatastral.setTbPredio(tbSuministro.getTbPredio());
      tbHistoricoCodigoCatastral.setIdProvincia(idProvincia);
      tbHistoricoCodigoCatastral.setIdDistrito(idDistrito);
      tbHistoricoCodigoCatastral
          .setIdSectorComercial(tbHistoricoCodigoCatastral.getIdSectorComercial());
      tbHistoricoCodigoCatastral.setIdManzana(tbHistoricoCodigoCatastral.getIdManzana());
      tbHistoricoCodigoCatastral.setLote(tbHistoricoCodigoCatastral.getLote());
      tbHistoricoCodigoCatastral.setSublote(tbHistoricoCodigoCatastral.getSublote());
      tbHistoricoCodigoCatastral.setCodCatastralAnterior("Nuevo ");
      String generarCodigoCatastral = Funciones.generarCodigoCatastral(
          tbSuministro.getIdProvincia(), tbSuministro.getIdDistrito(), tbSuministro.getIdSector(),
          tbSuministro.getIdManzana(), tbSuministro.getLote(), tbSuministro.getSublote());
      tbHistoricoCodigoCatastral.setCodCatastralNuevo(generarCodigoCatastral);
      s.persist(tbHistoricoCodigoCatastral);
      s.flush();

      // --------------------COMPORTAMIENTO y CUENTA CORRIENTE-----------------------------
      TbCuentaCorriente cuentaCorriente = new TbCuentaCorriente();
      cuentaCorriente.setNumInscripcion(tbSuministro.getNumInscripcion());
      cuentaCorriente.setMontoNegociable(BigDecimal.ZERO);
      cuentaCorriente.setTbSuministro(tbSuministro);
      s.persist(cuentaCorriente);
      s.flush();

      registrarComportamientoComercial_CuentaCorriente_Inicial(s, tbSuministro.getNumInscripcion());

      s.flush();
      s.clear();
      tx.commit();

      objRespuesta.put("mensaje", "Se guard&oacute; suministro correctamente");
      objRespuesta.put("exito", true);
      objRespuesta.put("numInscripcion", tbSuministro.getNumInscripcion());
      objRespuesta.put("numSolicitud", numSolicitud);

    } catch (Exception e) {
      verlog.warn("AdministrarSuministroDAO-------->" + e.getMessage(), e);
      objRespuesta.put("mensaje", "Error al guardar Suministro:\t" + e.getMessage());
      objRespuesta.put("exito", false);
      objRespuesta.put("numInscripcion", "");
      objRespuesta.put("numSolicitud", "");
      if (tx != null) {
        tx.rollback();
      }
      throw e;
    }
    return objRespuesta.toString();
  }

  private void registrarTbCliente_ParaRS(Session sesion, TbCliente tbCliente) {
    TbClientePK tbClientePK = tbCliente.getTbClientePK();
    TbClienteDireccion tbClienteDireccion = tbCliente.getTbClienteDireccion();

    String sql = """
        select  count(*)
        from tb_cliente as o
        where o.id_tipo_documento_t = :idTipoDocumento
        and o.id_cliente = :idCliente""";

    Query<Integer> qx = sesion.createNativeQuery(sql, Integer.class)
        .setParameter("idTipoDocumento", tbClientePK.getIdTipoDocumentoT())
        .setParameter("idCliente", tbClientePK.getIdCliente());

    int num_clien = Integer.parseInt(qx.uniqueResult().toString());

    if (num_clien < 1) {
      Long idCorrCliente =
          sesion.createNativeQuery("SELECT nextval('tb_cliente_id_corr_cliente_seq')", Long.class)
              .uniqueResult();
      if (tbClienteDireccion != null) {
        sesion.persist(tbClienteDireccion);
      }
      tbCliente.setIdCorrCliente(idCorrCliente);
      sesion.persist(tbCliente);
    }
  }

  // Esta funcion no es usada 09-08-2016
  @Override
  public RespuestaRegistrarSuministro registrarSuministro(Session s, TbSuministro tbSuministro,
      TbConexionAgua tbConexionAgua, TbConexionDesague tbConexionDesague,
      List<TbUnidadUso> listaTbUnidadUsos, List<TbUnidadUsoCliente> listaTbUnidadUsoClientes,
      TbSuministroTitular tbSuministroTitular, TbSolicitudServicio tbSolicitudServicio,
      TbPredio tbPredio) throws RuntimeException {
    RespuestaRegistrarSuministro registrarSuministro = null;
    Transaction tx = null;

    try {
      tx = Ses.beginTransaction(s);

      TbCliente tbCliente = tbSuministroTitular.getTbCliente();
      registrarTbCliente_ParaRS(s, tbCliente);

      if (tbSuministro.getTbClienteRucEstablecimiento() != null) {
        s.persist(tbSuministro.getTbClienteRucEstablecimiento());
        s.flush();
      }

      // agregamos datos de usuario que registra suministro
      tbSuministro.setIdUsuarioRegistro(servicioUsuario.getUsuario().getIdUsuario());
      tbSuministro.setNombreUsuarioRegistro(servicioUsuario.getUsuario().getNombreCalculado());
      s.persist(tbSuministro);
      s.flush();

      if (tbConexionAgua != null) {
        tbConexionAgua.setNumInscripcion(tbSuministro.getNumInscripcion());
        tbConexionAgua.setTbSuministro(tbSuministro);
        s.persist(tbConexionAgua);
        s.flush();
      }

      if (tbConexionDesague != null) {
        tbConexionDesague.setNumInscripcion(tbSuministro.getNumInscripcion());
        tbConexionDesague.setTbSuministro(tbSuministro);
        s.persist(tbConexionDesague);
        s.flush();
      }

      if (tbSuministroTitular != null) {
        s.persist(tbSuministroTitular);
        s.flush();
      }

      boolean isConsumoMedido = false;

      if (listaTbUnidadUsos != null) {
        for (int i = 0; i < listaTbUnidadUsos.size(); i++) {
          TbUnidadUso tbUnidadUso = listaTbUnidadUsos.get(i);
          tbUnidadUso.setTbSuministro(tbSuministro);
          if (Parametro.IdTipoConsumo_MEDIDO.compare(tbUnidadUso.getIdTipoConsumoT())) {
            isConsumoMedido = true;
          }
          s.persist(tbUnidadUso);
          TbUnidadUsoCliente tbUnidadUsoCliente = listaTbUnidadUsoClientes.get(i);
          tbUnidadUsoCliente.setTbUnidadUso(tbUnidadUso);
          TbCliente tbClienteUU = tbUnidadUsoCliente.getTbCliente();
          registrarTbCliente_ParaRS(s, tbClienteUU);
          s.persist(tbUnidadUsoCliente);
          s.flush();
        }
      }

      Long numSolicitud = null;
      if (tbSolicitudServicio != null) {
        s.persist(tbSolicitudServicio);
        numSolicitud = tbSolicitudServicio.getNumSolicitud();
        s.flush();

        TbCliente tbClienteST = tbSuministroTitular.getTbCliente();
        TbSolicitudDatosComplementarios sdc =
            obtenerTbSolicitudDatosComplementarios_DeSolicitudDeSuministro(tbSolicitudServicio,
                tbClienteST);
        s.persist(sdc);
        s.flush();

        TbSolicitudServiciosSolicitados tbSolicitudServiciosSolicitados =
            new TbSolicitudServiciosSolicitados();// 11: SERVICIO INSTALACION DE MEDIDOR
        tbSolicitudServiciosSolicitados.setTbSolicitudServiciosSolicitadosPK(
            new TbSolicitudServiciosSolicitadosPK(tbSolicitudServicio.getNumSolicitud(),
                Parametro.SERVICIO_InstalacionMedidor.getInt()));
        tbSolicitudServiciosSolicitados.setPrecio(BigDecimal.ZERO);
        s.persist(tbSolicitudServiciosSolicitados);
        s.flush();

        TbSeguimientoSolicitudServicio tbSeguimientoSolicitudServicio =
            obtenerTbSeguimientoSolicitudServicio_ParaDerivar(tbSolicitudServicio, isConsumoMedido);
        s.persist(tbSeguimientoSolicitudServicio);
        s.flush();

        tbSolicitudServicio
            .setNumSeguimientoUlt(tbSeguimientoSolicitudServicio.getNumSeguimiento());
        tbSolicitudServicio
            .setIdEstadoAtencionT(Parametro.IdEstadoAtencionSolicitudT_ATENDIDO.getVal());
        s.merge(tbSolicitudServicio);
        s.flush();
      }

      if (tbPredio != null) {
        s.merge(tbPredio);
        s.flush();
        TbHistoricoCodigoCatastral tbHistoricoCodigoCatastral =
            obtenerTbHistoricoCodigoCatastral(tbPredio);
        s.persist(tbHistoricoCodigoCatastral);
        s.flush();
      }

      s.flush();
      s.clear();
      tx.commit();
      registrarSuministro = new RespuestaRegistrarSuministro();
      registrarSuministro.setMensaje("Se guard&oacute; suministro correctamente");
      registrarSuministro.setNumInscripcion(tbSuministro.getNumInscripcion());
      registrarSuministro.setNumSolicitud(numSolicitud);
    } catch (RuntimeException e) {
      verlog.warn("AdministrarSuministroDAO-------->" + e.getMessage(), e);
      if (tx != null) {
        tx.rollback();
      }
      throw e;
    }
    return registrarSuministro;
  }

  private TbHistoricoCodigoCatastral obtenerTbHistoricoCodigoCatastral(TbPredio tbPredio) {
    TbManzana tbManzana = tbPredio.getTbManzana();
    TbSectorComercial tbSectorComercial = tbManzana.getTbSectorComercial();
    int idProvincia = tbManzana.getTbManzanaPK().getIdProvincia();
    int idDistrito = tbManzana.getTbManzanaPK().getIdDistrito();
    int idSectorComercial = tbSectorComercial.getTbSectorComercialPK().getIdSectorComercial();
    int idManzana = tbManzana.getTbManzanaPK().getIdManzana();
    int lote = tbPredio.getLote();
    int sublote = tbPredio.getSublote();
    TbHistoricoCodigoCatastral tbHistoricoCodigoCatastral = new TbHistoricoCodigoCatastral();
    tbHistoricoCodigoCatastral.setTbPredio(tbPredio);
    tbHistoricoCodigoCatastral.setIdProvincia(idProvincia);
    tbHistoricoCodigoCatastral.setIdDistrito(idDistrito);
    tbHistoricoCodigoCatastral.setIdSectorComercial(idSectorComercial);
    tbHistoricoCodigoCatastral.setIdManzana(idManzana);
    tbHistoricoCodigoCatastral.setLote(lote);
    tbHistoricoCodigoCatastral.setSublote(sublote);
    tbHistoricoCodigoCatastral.setCodCatastralAnterior("Nuevo ");
    String codigoCatastral = Funciones.generarCodigoCatastral(idProvincia, idDistrito,
        idSectorComercial, idManzana, lote, sublote);
    tbHistoricoCodigoCatastral.setCodCatastralNuevo(codigoCatastral);
    return tbHistoricoCodigoCatastral;
  }

  private TbSeguimientoSolicitudServicio obtenerTbSeguimientoSolicitudServicio_ParaDerivar(
      TbSolicitudServicio tbSolicitudServicio, boolean isConsumoMedido) {
    TbSeguimientoSolicitudServicio tbSeguimientoSolicitudServicio =
        new TbSeguimientoSolicitudServicio();
    tbSeguimientoSolicitudServicio.setFechaSeguimiento(new Fecha().getDate());
    tbSeguimientoSolicitudServicio.setFechaTareaRealizada(new Fecha().getDate());
    tbSeguimientoSolicitudServicio.setIdAreaActualT(tbSolicitudServicio.getIdAreaInicialT());
    tbSeguimientoSolicitudServicio.setIdAreaSiguienteT(Parametro.IdArea_MEDICION.getVal());
    tbSeguimientoSolicitudServicio.setIdUsuario(tbSolicitudServicio.getIdUsuario());
    if (isConsumoMedido) {
      tbSeguimientoSolicitudServicio
          .setTareaAreaActual("REGISTRO DE SUMINISTRO CON TIPO DE CONSUMO MEDIDO EN UNIDAD DE USO");
    } else {
      tbSeguimientoSolicitudServicio.setTareaAreaActual("REGISTRO DE SUMINISTRO CON PMO");
    }
    tbSeguimientoSolicitudServicio.setTareaAreaSiguiente("INSTALACION DE MEDIDOR");
    tbSeguimientoSolicitudServicio.setTbSolicitudServicio(tbSolicitudServicio);
    return tbSeguimientoSolicitudServicio;
  }

  private TbSolicitudDatosComplementarios obtenerTbSolicitudDatosComplementarios_DeSolicitudDeSuministro(
      TbSolicitudServicio tbSolicitudServicio, TbCliente tbClienteST) {
    TbSolicitudDatosComplementarios sdc = new TbSolicitudDatosComplementarios();
    TbClientePK tbClientePK = tbClienteST.getTbClientePK();
    TbClienteDireccion tbClienteDireccion = tbClienteST.getTbClienteDireccion();
    sdc.setTbSolicitudDatosComplementariosPK(
        new TbSolicitudDatosComplementariosPK(tbSolicitudServicio.getNumSolicitud(),
            Parametro.IdTipoComplementoSolicitudT_SOLICITANTE.getVal()));
    sdc.setCodigoCliente(tbClientePK.getIdCliente());
    sdc.setIdTipoDocumentoT(tbClientePK.getIdTipoDocumentoT());
    sdc.setNombre(tbClienteST.getNombreCliente());
    sdc.setApellidoPaterno(tbClienteST.getApellidoPaterno());
    sdc.setApellidoMaterno(tbClienteST.getApellidoMaterno());
    sdc.setTelefono(tbClienteST.getTelefonoCliente());
    sdc.setCelular(tbClienteST.getCelularCliente());
    sdc.setDireccion(tbClienteDireccion.getDireccion());
    return sdc;
  }

  @Override
  public String actualizarSuministro(Session s, TbSuministro tbSuministro) throws Exception {
    String mensaje;
    try {
      tbSuministroFacadeLocal.edit(s, tbSuministro);
      mensaje = "Se Actualizó Suministro Correctamente";
    } catch (Exception e) {
      verlog.warn("AdministrarSuministroDAO-------->" + e.getMessage());
      mensaje = "Error al guardar Suministro:\t" + e.getMessage();
      throw e;
    }
    return mensaje;
  }

  @Override
  public boolean actualizaSuministro(Session s, TbSuministro tbSuministro) throws Exception {
    boolean actualizado;
    try {
      tbSuministroFacadeLocal.edit(s, tbSuministro);
      actualizado = true;
    } catch (Exception e) {
      verlog.warn("AdministrarSuministroDAO-------->" + e.getMessage());
      actualizado = false;
      throw e;
    }
    return actualizado;
  }

  @Override
  public String ActualizarAllSuministro(Session s, TbSuministro tbSumini,
      TbConexionAgua tbConexionAgua, TbConexionDesague tbConexionDesague,
      List<TO_TableBeanBinding_UnidadUso> lista_tbUnidadUso,
      TbSuministroTitular lista_tbSuministroUsuario, String cod_catastral_antig) throws Exception {
    String mensaje;
    Transaction tx = null;
    try {
      tx = Ses.beginTransaction(s);

      if (tbConexionAgua != null) {
        tbConexionAgua.setNumInscripcion(tbSumini.getNumInscripcion());
        tbConexionAgua.setTbSuministro(tbSumini);
        persistOrMerge(s, tbConexionAgua);
      }
      if (tbConexionDesague != null) {
        tbConexionDesague.setNumInscripcion(tbSumini.getNumInscripcion());
        tbConexionDesague.setTbSuministro(tbSumini);
        persistOrMerge(s, tbConexionDesague);
      }

      tbSumini.setTbConexionAgua(tbConexionAgua);
      tbSumini.setTbConexionDesague(tbConexionDesague);
      s.merge(tbSumini);
      s.flush();

      String cod_catastral_nuevo = Funciones.generarCodigoCatastral(tbSumini.getIdProvincia(),
          tbSumini.getIdDistrito(), tbSumini.getIdSector(), tbSumini.getIdManzana(),
          tbSumini.getLote(), tbSumini.getSublote());

      if (!cod_catastral_antig.equals(cod_catastral_nuevo)) {
        TbHistoricoCodigoCatastral tbHistoricoCodigoCatastral;
        tbHistoricoCodigoCatastral = new TbHistoricoCodigoCatastral();
        tbHistoricoCodigoCatastral.setIdProvincia(tbSumini.getIdProvincia());
        tbHistoricoCodigoCatastral.setIdDistrito(tbSumini.getIdDistrito());
        tbHistoricoCodigoCatastral.setCodCatastralNuevo(cod_catastral_nuevo);
        tbHistoricoCodigoCatastral.setCodCatastralAnterior(cod_catastral_antig);
        s.persist(tbHistoricoCodigoCatastral);
      }

      s.flush();
      tx.commit();

      mensaje = "Se actualiz&oacute; suministro correctamente";

    } catch (Exception e) {
      verlog.warn("AdministrarSuministroDAO-------->" + e.getMessage());
      mensaje = "Error al Actualizar Suministro:\t" + e.getMessage();
      if (tx != null) {
        tx.rollback();
      }

      throw e;
    }
    return mensaje;

  }

  @Override
  public List<ca_TableBeanBinding_Suministros_Hijos> buscarSuministrosHijos(Session sesion,
      long num_inscrip_padre) throws RuntimeException {
    List<ca_TableBeanBinding_Suministros_Hijos> lista =
        new ArrayList<ca_TableBeanBinding_Suministros_Hijos>();
    Query<ca_TableBeanBinding_Suministros_Hijos> consulta =
        sesion.createNamedQuery("ca_TableBeanBinding_Suministros_Hijos.getSuministros_Hijos")
            .setParameter("num_inscrip_padre", num_inscrip_padre);

    if (consulta.list() != null) {
      lista = consulta.list();
    }
    return lista;

  }

  @Override
  public void guardarOrUpdateSuministroUsuario(Session sesion,
      TbSuministroTitular tbSuministroUsuario, TbSuministro tbSuministro, boolean actuSuministro)
      throws Exception {

  }

  @Override
  public TbCliente buscarCliente_UnidadUso(Session sesion, Long numUnidad) throws Exception {
    TbCliente cliente = null;
    try {

      String sql = """
          select cast(id_tipo_documento_t || '-' || id_Cliente || '-' as varchar)
          from tb_unidad_uso_cliente as uuc
          where uuc.num_unidad_uso = :numUnidad
          and habilitado = true""";

      Query<String> consulta =
          sesion.createNativeQuery(sql, String.class).setParameter("numUnidad", numUnidad);

      if (consulta.uniqueResult() != null) {
        String id_cliente = consulta.uniqueResult().toString();
        String id_tipo_doc = id_cliente.split("-")[0];
        String id_cli = id_cliente.split("-")[1];
        TbClientePK pk = new TbClientePK(id_tipo_doc, id_cli);
        cliente = sesion.get(TbCliente.class, pk);
      }
    } catch (Exception e) {
      verlog.warn("AdministrarSuministroDAO-------->" + e.getMessage());
      throw e;
    }
    return cliente;
  }

  @Override
  public void actualizarUnidadUso(Session s, TbUnidadUso tbUnidadUso) throws Exception {
    this.tbUnidusoFacadeLocal.edit(s, tbUnidadUso);
  }

  @Override
  public void eliminarUnidadUso(Session s, TbUnidadUso tbUnidadUso) throws Exception {
    this.tbUnidusoFacadeLocal.remove(s, tbUnidadUso);
  }

  @Override
  public void registrarUnidadUso(Session s, TbUnidadUso tbUnidadUso) throws Exception {
    this.tbUnidusoFacadeLocal.create(s, tbUnidadUso);
  }

  @Override
  public void actualizarSuministroUsuario(Session s, TbSuministroTitular tbSuministroUsuario)
      throws Exception {
    this.tbSuministroUsuarioFacadeLocal.edit(s, tbSuministroUsuario);
  }

  @Override
  public TbSuministro buscarSuministro_E(Session sesion, Long numInscripcion)
      throws RuntimeException {

    String hql = """
        FROM TbSuministro s
        WHERE s.numInscripcion = :numInscripcion""";

    return sesion.createQuery(hql, TbSuministro.class)
        .setParameter("numInscripcion", numInscripcion).uniqueResult();
  }

  @Override
  public TbSuministro buscarSuministro_L(Session sesion, Long numInscripcion)
      throws RuntimeException {
    try {

      String hql = """
          SELECT s
          FROM TbSuministro s
          JOIN FETCH s.tbPredio
          LEFT JOIN FETCH s.tbSuministroTitularCollection
          WHERE s.numInscripcion = :numInscripcion""";

      return sesion.createQuery(hql, TbSuministro.class)
          .setParameter("numInscripcion", numInscripcion).uniqueResult();

    } catch (RuntimeException e) {
      verlog.warn("AdministrarSuministroDAO-------->" + e.getMessage());
      throw e;
    }
  }

  @Override
  public TbSuministro buscarSuministro(Session sesion, Long numInscripcion)
      throws RuntimeException {
    try {

      String hql = """
          FROM TbSuministro s
          WHERE s.numInscripcion = :numInscripcion""";

      return sesion.createQuery(hql, TbSuministro.class)
          .setParameter("numInscripcion", numInscripcion).uniqueResult();

    } catch (RuntimeException e) {
      verlog.warn("AdministrarSuministroDAO-------->" + e.getMessage());
      throw e;
    }
  }

  @Override
  public TbSuministroTitular buscarSuministroUsuario(Session s, Integer numAuto) throws Exception {
    return this.tbSuministroUsuarioFacadeLocal.find(s, numAuto);
  }

  @Override
  public TbUnidadUso buscarUnidadUso(Session sesion, Long numUnidad) throws RuntimeException {
    try {
      return sesion.createQuery("""
              FROM TbUnidadUso u
              WHERE u.id = :id
          """, TbUnidadUso.class).setParameter("id", numUnidad).uniqueResult();
    } catch (RuntimeException e) {
      verlog.warn("AdministrarSuministroDAO-------->" + e.getMessage());
      throw e;
    }
  }

  @Override
  public TbUnidadUsoCliente buscarClienteUnidadUso(Session sesion, Long numUnidad)
      throws RuntimeException {
    try {
      return sesion.createQuery("""
              FROM TbUnidadUsoCliente c
              WHERE c.tbUnidadUso.numUnidadUso = :numUnidad
              AND c.habilitado = true
          """, TbUnidadUsoCliente.class).setParameter("numUnidad", numUnidad).uniqueResult();
    } catch (RuntimeException e) {
      verlog.warn("AdministrarSuministroDAO-------->" + e.getMessage());
      throw e;
    }
  }

  @Override
  public TbUnidadUsoNombreComercial buscarUnidadUsoNombreComercial(Session sesion, Long numUnidad) {
    try {
      return sesion.createQuery("""
              FROM TbUnidadUsoNombreComercial u
              WHERE u.tbUnidadUso.numUnidadUso = :numUnidad
              AND u.habilitado = true
          """, TbUnidadUsoNombreComercial.class).setParameter("numUnidad", numUnidad)
          .uniqueResult();
    } catch (RuntimeException e) {
      verlog.warn("AdministrarSuministroDAO-------->" + e.getMessage());
      throw e;
    }
  }

  @Override
  public List<TbUnidadUso> buscarUnidadUsoPorSuministro(Session s, Long numInscripcion)
      throws RuntimeException {
    try {
      return s.createQuery("""
              FROM TbUnidadUso u
              WHERE u.tbSuministro.numInscripcion = :numInscripcion
          """, TbUnidadUso.class).setParameter("numInscripcion", numInscripcion).list();

    } catch (RuntimeException e) {
      verlog.warn("AdministrarSuministroDAO-------->" + e.getMessage());
      throw e;
    }
  }

  @Override
  public List<TbUnidadUso> buscarUnidadUsobyNumInscri(Session s, Long numInscripcion)
      throws Exception {
    return this.tbUnidusoFacadeLocal.findUnidUsobyNumInscri(s, numInscripcion);
  }

  @Override
  public List<TbSuministroTitular> findSumiTitularByNumInscripcion(Session s, Long numInscripcion)
      throws RuntimeException {
	  return this.tbSuministroUsuarioFacadeLocal.findSumiTitularByNumInscripcion(s, numInscripcion);
  }

  @Override
  public TbUnidadUso findUnidUsobyNumInscriAndNumUnidad(Session s, Long numInscrip, Long numUnidad)
      throws Exception {
    return this.tbUnidusoFacadeLocal.findUnidUsobyNumInscriAndNumUnidad(s, numInscrip, numUnidad);
  }

  @Override
  public void guardarOrUpdate(Session sesion, TbUnidadUso tbUniduso, TbSuministro sumi)
      throws Exception {

  }

  @Override
  public void guardarOrUpdateUnidadUsoSuministro(Session sesion, List<TbUnidadUso> listaTbUniduso,
      TbSuministro tbSuministro,
      List<TO_TableBeanBinding_Cliente_UnidadUso> listaTOClienteUnidadUso,
      boolean noChangeProrrateo, boolean noChangeCliente) throws Exception {
  }

  @Override
  public void darAltaUnidadUso(Session s, TbUnidadUso tbUniduso, TbSuministro sumi)
      throws Exception {
    Transaction tx = null;
    try {
      tx = Ses.beginTransaction(s);

      String username = SecurityContextHolder.getContext().getAuthentication() != null
          ? ((UserDetails) SecurityContextHolder.getContext().getAuthentication().getPrincipal())
              .getUsername()
          : "TestPrueba";

      TablaTemporal tablaTemporal =
          s.createNamedQuery("TablaTemporal.CreaTablaTemp", TablaTemporal.class)
              .setParameter("username", username).setParameter("ip", PropiedadesSistema.getIp())
              .setParameter("host", PropiedadesSistema.getHost()).uniqueResult();

      persistOrMerge(s, tbUniduso);
      s.merge(sumi);
      s.flush();
      tx.commit();
    } catch (Exception e) {
      verlog.warn("AdministrarSuministroDAO-------->" + e.getMessage());
      if (tx != null) {
        tx.rollback();
      }
      throw e;
    }

  }

  @Override
  public void guardarDocumentoEscaneadoSuministro(Session s,
      TbDocumentosEscaneados tbDocumentosEscaneados) throws Exception {
    tbDocumentosEscaneadosFacadeLocal.create(s, tbDocumentosEscaneados);
  }

  @Override
  public List<TbUnidadUsoCliente> getListaClientesByUnidadUso(Session s, long numUnidadUso,
      long numInscripcion) throws Exception {
    return this.tbUnidadUsoClienteFacadeLocal.getListaClientesByUnidadUso(s, numUnidadUso,
        numInscripcion);
  }

  @Override
  public Boolean ingresarClienteUnidadUso(Session s, TbUnidadUsoCliente tbUnidadUsoCliente)
      throws Exception {
    Boolean band = null;
    this.tbUnidadUsoClienteFacadeLocal.create(s, tbUnidadUsoCliente);
    band = true;
    return band;
  }

  @Override
  public Boolean actualizarClienteUnidadUso(Session s, TbUnidadUsoCliente tbUnidadUsoCliente)
      throws Exception {
    Boolean band = null;
    this.tbUnidadUsoClienteFacadeLocal.edit(s, tbUnidadUsoCliente);
    band = true;
    return band;
  }

  @Override
  public TbUnidadUsoCliente buscarClienteUnidadUso(Session s, Integer numAuto) throws Exception {
    return this.tbUnidadUsoClienteFacadeLocal.find(s, numAuto);
  }

  @Override
  public TbCliente buscarPropietario(Session sesion, long num_inscripcion) throws RuntimeException {
    TbCliente cliente = null;
    String tipo_doc;
    String id_cliente;
    try {

      String sql = """
          select
          id_tipo_documento_t || '_' || id_cliente as clientepk
          from tb_suministro_titular
          where num_inscripcion = :num_inscripcion
          and trim(id_tipo_responsable_t) = '1'
          and habilitado = true 
          order by id_corr_detalle_suministro_usuario desc 
          limit 1""";

      String clientePk = sesion.createNativeQuery(sql, String.class)
          .setParameter("num_inscripcion", num_inscripcion).uniqueResult();

      if (clientePk != null) {
        tipo_doc = clientePk.substring(0, clientePk.indexOf("_"));
        id_cliente = clientePk.substring(clientePk.indexOf("_") + 1);

        String hql = """
              FROM TbCliente c
              JOIN FETCH c.tbClienteDireccion
              WHERE c.tbClientePK.idTipoDocumentoT = :tipoDoc
              AND c.tbClientePK.idCliente = :idCliente""";

        cliente = sesion.createQuery(hql, TbCliente.class).setParameter("tipoDoc", tipo_doc)
            .setParameter("idCliente", id_cliente).uniqueResult();
      }
    } catch (RuntimeException e) {
      verlog.warn("AdministrarSuministroDAO-------->" + e.getMessage());
      throw e;
    }

    return cliente;
  }

  @Override
  public boolean existeSuministro(Session sesion, Long numInscripcion) throws Exception {
    Object object = null;
    try {
      Query<Object> query = sesion.createNativeQuery(
          "select num_inscripcion from tb_suministro where num_inscripcion = :numInscripcion",
          Object.class).setParameter("numInscripcion", numInscripcion);

      if (query.uniqueResult() != null) {
        object = query.uniqueResult();
      }
    } catch (Exception he) {
      verlog.warn("AdministrarSuministroDAO-------->" + he.getMessage());
      throw he;
    }
    return object != null;
  }

  @Override
  public boolean verificarSuministroHabilitado(Session sesion, Long numInscripcion)
      throws RuntimeException {
    boolean habilitado = false;

    String sql = """
        select habilitado
        from tb_suministro
        where num_inscripcion = :numInscripcion""";

    Query<Boolean> query =
        sesion.createNativeQuery(sql, Boolean.class).setParameter("numInscripcion", numInscripcion);

    if (query.uniqueResult() != null) {
      if (query.uniqueResult()) {
        habilitado = true;
      }
    }
    return habilitado;
  }

  @Override
  public String findSumiTitularByNumInscripcionIdCliente(Session s, String numInscripcion,
      String idCliente) throws Exception {
    return this.tbSuministroUsuarioFacadeLocal.findSumiTitularByNumInscripcionIdCliente(s,
        numInscripcion, idCliente);
  }

  @Override
  public List<ca_TableBeanBinding_Suministros_x_CodCastastral> buscarSuministrosPorIdCliente(
      Session s, String idCliente) throws Exception {
    return this.tbSuministroUsuarioFacadeLocal.buscarSuministrosPorIdCliente(s, idCliente);
  }

  // TODOS LAS ENTIDADES NECESARIAS PARA REGISTRAR EL PREDIO
  // funcion no es usada
  @Override
  public boolean registrarSuministroHijo(Session s, TbPredio tbPredioHijo,
      TbPredioDireccion tbPredioDireccionHijo, TbPredioTitular tbPredioTitularHijo,
      TbSuministro tbSuministroHijo, List<TbSuministroTitular> tbSuministroTitulars,
      TbConexionAgua tbConexionAguaHijo, TbConexionDesague tbConexionDesagueHijo)
      throws ExceptionAdministrarSuministro {
    // VERIFICA LOS OBJETOS QUE LLEGAN
    if (tbPredioHijo == null) {
      throw new ExceptionAdministrarSuministro("LA ENTIDAD tbPredioHijo ES NULA");
    }
    if (tbPredioDireccionHijo == null) {
      throw new ExceptionAdministrarSuministro("LA ENTIDAD tbPredioDireccionHijo ES NULA");
    }
    if (tbPredioTitularHijo == null) {
      throw new ExceptionAdministrarSuministro("LA ENTIDAD tbPredioTitularHijo ES NULA");
    }
    if (tbSuministroHijo == null) {
      throw new ExceptionAdministrarSuministro("LA ENTIDAD tbSuministroHijo ES NULA");
    }
    if (tbSuministroTitulars == null) {
      throw new ExceptionAdministrarSuministro("LA LISTA DE TITULARES DEL SUMINISTRO ES NULA");
    }
    if (tbSuministroTitulars.isEmpty()) {
      throw new ExceptionAdministrarSuministro("LA LISTA DE TITULARES ESTA VACIA");
    }
    if (tbConexionAguaHijo == null && tbConexionDesagueHijo == null) {
      throw new ExceptionAdministrarSuministro(
          "LAS ENTIDADES tbConexionAguaHijo Y tbConexionDesagueHijo SON NULAS, AL MENOS UNA DEBE EXISTIR");
    }
    Transaction tx = null;
    try {
      tx = Ses.beginTransaction(s);

      s.persist(tbPredioHijo);
      s.flush();
      verlog.debug("INSERTO PREDIO");

      tbPredioDireccionHijo.setNumPredio(tbPredioHijo.getNumPredio());
      tbPredioDireccionHijo.setTbPredio(tbPredioHijo);
      s.persist(tbPredioDireccionHijo);
      s.flush();
      verlog.debug("INSERTO PREDIODIRECCION");

      s.persist(tbPredioTitularHijo);
      s.flush();
      verlog.debug("INSERTO PREDIOTITULAR");

      tbSuministroHijo.setTbPredio(tbPredioHijo);
      // agregamos datos de usuario que registra suministro
      tbSuministroHijo.setIdUsuarioRegistro(servicioUsuario.getUsuario().getIdUsuario());
      tbSuministroHijo.setNombreUsuarioRegistro(servicioUsuario.getUsuario().getNombreCalculado());
      s.persist(tbSuministroHijo);
      s.flush();
      verlog.debug("INSERTO SUMINISTRO");

      for (TbSuministroTitular tbSuministroTitularHijo : tbSuministroTitulars) {
        TbCliente tbClienteTitularHijo = tbSuministroTitularHijo.getTbCliente();
        persistOrMerge(s, tbClienteTitularHijo);
        s.flush();
        verlog.debug("INSERTO O ACTUALIZ&Oacute; CLIENTE");
        tbSuministroTitularHijo.setTbSuministro(tbSuministroHijo);
        tbSuministroTitularHijo.setTbCliente(tbClienteTitularHijo);
        s.persist(tbSuministroTitularHijo);
        s.flush();
        verlog.debug("INSERTO SUMINISTROTITULAR");
      }

      if (tbConexionAguaHijo != null) {
        tbConexionAguaHijo.setNumInscripcion(tbSuministroHijo.getNumInscripcion());
        s.persist(tbConexionAguaHijo);
        s.flush();
        verlog.debug("INSERTO CONEXIONAGUA");
      }

      if (tbConexionDesagueHijo != null) {
        tbConexionDesagueHijo.setNumInscripcion(tbSuministroHijo.getNumInscripcion());
        s.persist(tbConexionAguaHijo);
        s.flush();
        verlog.debug("INSERTO DESAG&Uuml;E");
      }

      tx.commit();
      return true;
    } catch (Exception e) {
      verlog.warn("AdministrarSuministroDAO-------->" + e.getMessage());
      if (tx != null) {
        tx.rollback();
      }
      verlog.warn("ERROR AL GUARDAR SUMINISTRO HIJO", e);
      throw new ExceptionAdministrarSuministro(e.getMessage());
    }
  }

  @Override
  public List<ca_TableBinding_SuministroPorPredio> buscarSuministrosPorNumPredio(Session sesion,
      Long numPredio) throws Exception {
    List<ca_TableBinding_SuministroPorPredio> tbspp = null;
    try {
      Query<ca_TableBinding_SuministroPorPredio> query =
          sesion.createNamedQuery("ca_TableBeanBinding_SuministroPorPredio.getSuministroXPredio")
              .setParameter("numPredio", numPredio);

      tbspp = query.list();
    } catch (Exception e) {
      verlog.warn("AdministrarSuministroDAO-------->" + e.getMessage());
      throw e;
    }
    return tbspp;
  }

  @Override
  public String buscarMedidorAsignado(Session s, Long num_inscripcion) throws RuntimeException {
    return tbSuministroFacadeLocal.buscarMedidorAsignado(s, num_inscripcion);
  }

  @Override
  public boolean buscarSuministroxNumContrato(Session s, int numContrato)
      throws RuntimeException {
    boolean existe = false;
    
    try {

      String sql = """
        select num_inscripcion
        from tb_suministro
        where id_corr_num_contrato = :numContrato
        order by num_inscripcion desc
        limit 1""";

      Query<String> query = s.createNativeQuery(sql, String.class)
          .setParameter("numContrato", numContrato);

      existe = query.list() != null && !query.list().isEmpty();
    } catch (RuntimeException e) {
      verlog.warn("AdministrarSuministroDAO-------->" + e.getMessage());
      throw e;
    }
    
    return existe;
  }

  @Override
  public List<ca_TableBeanBinding_UnidadUso_Suministro> obtenerUnidadUso_Suministro(Session sesion,
      Long num_inscripcion) throws RuntimeException {
    List<ca_TableBeanBinding_UnidadUso_Suministro> lista =
        new ArrayList<ca_TableBeanBinding_UnidadUso_Suministro>();
    try {

      Query<ca_TableBeanBinding_UnidadUso_Suministro> q = sesion
          .createNamedQuery("ca_TableBeanBinding_UnidadUso_Suministro.getUnidadUsoSuministros")
          .setParameter("num_inscripcion", num_inscripcion);
      lista = q.list();

    } catch (RuntimeException e) {
      verlog.warn("AdministrarSuministroDAO-------->" + e.getMessage());
      throw e;
    }
    return lista;
  }

  @Override
  public TbSuministro buscarSuministroTest(Session sesion, Long numInscripcion) throws Exception {
    TbSuministro tbSuministro = null;
    try {

      tbSuministro = sesion.createQuery("""
              FROM TbSuministro t
              WHERE t.numInscripcion = :numInscripcion
          """, TbSuministro.class).setParameter("numInscripcion", numInscripcion).uniqueResult();
    } catch (Exception e) {
      verlog.warn("AdministrarSuministroDAO-------->" + e.getMessage());
      throw e;
    }
    return tbSuministro;
  }

  @Override
  public String obtenerTipoSuministro(Session sesion, Long numInscripcion) throws Exception {
    String id_tipo_suministro_t = null;
    try {

      Query<String> query = sesion.createNativeQuery(
          "SELECT id_tipo_suministro_t FROM tb_suministro WHERE num_inscripcion = :numInscripcion",
          String.class).setParameter("numInscripcion", numInscripcion);
      Object uniqueResult = query.uniqueResult();
      if (uniqueResult != null) {
        id_tipo_suministro_t = uniqueResult.toString();
      }
    } catch (Exception e) {
      verlog.warn("AdministrarSuministroDAO-------->" + e.getMessage());
      throw e;
    }
    return id_tipo_suministro_t;
  }

  @Override
  public Integer buscarContratoPorSuministro(Session sesion, Long numInscripcion) throws Exception {
    Integer numContrato = null;
    try {

      Query<Integer> query = sesion.createNativeQuery(
          "SELECT id_corr_num_contrato FROM tb_suministro WHERE num_inscripcion = :numInscripcion",
          Integer.class).setParameter("numInscripcion", numInscripcion);
      if (query.uniqueResult() != null) {
        Object uniqueResult = query.uniqueResult();
        numContrato = Integer.parseInt(uniqueResult.toString());
      }
    } catch (Exception e) {
      verlog.warn("AdministrarSuministroDAO-------->" + e.getMessage());
      throw e;
    }
    return numContrato;
  }

  @Override
  public Long buscarSuministroACPorNumInscripcionPadre(Session sesion, Long numInscripcion)
      throws Exception {
    Long numInscripcionAC = null;
    try {

      String sql = """
          SELECT num_inscripcion
          FROM tb_suministro
          WHERE id_tipo_suministro_t = '3'
          and num_inscripcion_padre = :numInscripcion
          limit 1""";

      Query query = sesion.createNativeQuery(sql).setParameter("numInscripcion", numInscripcion);

      if (query.uniqueResult() != null) {
        Object uniqueResult = query.uniqueResult();
        numInscripcionAC = Long.parseLong(uniqueResult.toString());
      }
    } catch (Exception e) {
      verlog.warn("AdministrarSuministroDAO-------->" + e.getMessage());
      throw e;
    }
    return numInscripcion;
  }

  @Override
  public List<TbSuministroTitular> findSumiTitularByNumInscripcionByNativeSQL(Session s,
      Long numInscripcion) throws Exception {
    return this.tbSuministroUsuarioFacadeLocal.findSumiTitularByNumInscripcionByNativeSQL(s,
        numInscripcion);
  }

  @Override
  public List<TO_TableBeanBinding_SumiUsuario> findSumiTitularByNumInscripcionByQuerySQL(Session s,
      Long numInscripcion) throws Exception {
    return tbSuministroUsuarioFacadeLocal.findSumiTitularByNumInscripcionByQuerySQL(s,
        numInscripcion);
  }

  @Override
  public TableBeanBinding_BuscarPredioPorNumInscripcion buscarPredioPorNumInscripcion(
      Session sesion, Long numInscripcion) throws RuntimeException {
    TableBeanBinding_BuscarPredioPorNumInscripcion tbbbppni = null;
    try {
      Query consulta = sesion
          .createNamedQuery("TableBeanBinding_BuscarPredioPorNumInscripcion.getdatosfromsuministro")
          .setParameter("numInscripcion", numInscripcion);

      tbbbppni = (TableBeanBinding_BuscarPredioPorNumInscripcion) consulta.uniqueResult();
    } catch (RuntimeException e) {
      verlog.warn("AdministrarSuministroDAO-------->" + e.getMessage());
      throw e;
    }
    return tbbbppni;
  }

  @Override
  public boolean isAsignadoCliente_UnidadUso(Session sesion, Long numUnidad) throws Exception {
    TableBeanBinding_BuscarPredioPorNumInscripcion tbbbppni = null;
    int count = 0;
    try {

      String sql = """
          select count(*)
          from tb_unidad_uso_cliente
          where num_unidad_uso = :numUnidad
          and habilitado = true""";

      Query<Integer> q =
          sesion.createNativeQuery(sql, Integer.class).setParameter("numUnidad", numUnidad);

      if (q.uniqueResult() != null) {
        count = Integer.parseInt(q.uniqueResult().toString());
      }
    } catch (Exception e) {
      verlog.warn("AdministrarSuministroDAO-------->" + e.getMessage());
      throw e;
    }
    return (count > 0);
  }

  @Override
  public TbUnidadUso registrarUnidadUso(Session sesion, TbUnidadUso tbUnidadUso,
      TbClientePK cliente, List<TbUnidadUso> listaUnidProrr,
      TbUnidadUsoNombreComercial tbUnidadUsoNombreComercial) throws RuntimeException {

    try {
      sesion.persist(tbUnidadUso);
      TbSuministro tbSuministro = tbUnidadUso.getTbSuministro();
      TbUnidadUsoCliente unidadUsoClienteNuevo = new TbUnidadUsoCliente();
      unidadUsoClienteNuevo.setFechaAlta(new Fecha().getDate());
      unidadUsoClienteNuevo.setHabilitado(true);
      unidadUsoClienteNuevo.setTbUnidadUso(tbUnidadUso);
      unidadUsoClienteNuevo.setTbCliente(new TbCliente(cliente));
      unidadUsoClienteNuevo.setIdUsuarioRegistroAlta(servicioUsuario.getDniUsuario());
      sesion.persist(unidadUsoClienteNuevo);

      if (tbUnidadUsoNombreComercial != null) {
        tbUnidadUsoNombreComercial.setFechaAlta(new Fecha().getDate());
        tbUnidadUsoNombreComercial.setTbUnidadUso(tbUnidadUso);
        tbUnidadUsoNombreComercial.setHabilitado(true);
        sesion.persist(tbUnidadUsoNombreComercial);
      }

      for (int i = 0; i < listaUnidProrr.size(); i++) {
        TbUnidadUso obj = listaUnidProrr.get(i);
        TbUnidadUso unidadUso1 = sesion.get(TbUnidadUso.class, obj.getNumUnidadUso());
        unidadUso1.setProrrateo(obj.getProrrateo());
        sesion.merge(unidadUso1);
      }

      int cant_unid = listaUnidProrr.size();

      Query<Object> query = sesion.createQuery("""
              UPDATE TbSuministro
              SET numUnidades = :cantUnid
              WHERE numInscripcion = :numInscrip
          """, Object.class);

      query.setParameter("cantUnid", cant_unid);
      query.setParameter("numInscrip", tbSuministro.getNumInscripcion());
      query.executeUpdate();

      sesion.flush();
      sesion.clear();
    } catch (RuntimeException e) {
      verlog.warn("AdministrarSuministroDAO-------->" + e.getMessage());
      // if (tx != null) {
      // tx.rollback();
      // }
      throw e;
    }
    return tbUnidadUso;

  }

  private void actualizarNombreComercial(Session sesion,
      TbUnidadUsoNombreComercial tbUnidadUsoNombreComercial, TbUnidadUso tbUnidadUso) {
    Boolean cambioNombreComercial = Boolean.FALSE;
    Boolean darBajaNombreComercialVig = Boolean.FALSE;

    TbUnidadUsoNombreComercial tbUnidadUsoNombreComercialVig = null;

    Query qNC = sesion.createQuery(
        "from TbUnidadUsoNombreComercial as usnc where usnc.tbUnidadUso.numUnidadUso = :numUnidadUso")
        .setParameter("numUnidadUso", tbUnidadUso.getNumUnidadUso());

    List<TbUnidadUsoNombreComercial> listaNC = qNC.list();
    for (TbUnidadUsoNombreComercial nombreComercial : listaNC) {
      if (nombreComercial.getHabilitado()) {
        tbUnidadUsoNombreComercialVig = nombreComercial;
      }
    }

    if (tbUnidadUsoNombreComercialVig != null && tbUnidadUsoNombreComercial != null) {
      String rucVig =
          tbUnidadUsoNombreComercialVig.getRuc() != null ? tbUnidadUsoNombreComercialVig.getRuc()
              : "";
      String idTipoNegocioVig = tbUnidadUsoNombreComercialVig.getIdTipoNegocioT();
      String nombComercialVig = tbUnidadUsoNombreComercialVig.getNombreComercial();

      String rucNuevo =
          tbUnidadUsoNombreComercial.getRuc() != null ? tbUnidadUsoNombreComercial.getRuc() : "";
      String idTipoNegocioNuevo = tbUnidadUsoNombreComercial.getIdTipoNegocioT();
      String nombComercialNuevo = tbUnidadUsoNombreComercial.getNombreComercial();

      if (!rucVig.equals(rucNuevo) || !idTipoNegocioVig.equals(idTipoNegocioNuevo)
          || !nombComercialVig.equals(nombComercialNuevo)) {
        cambioNombreComercial = Boolean.TRUE;
        darBajaNombreComercialVig = Boolean.TRUE;
      }
    }

    if ((tbUnidadUsoNombreComercial == null && tbUnidadUsoNombreComercialVig != null)
        || darBajaNombreComercialVig) {
      tbUnidadUsoNombreComercialVig.setFechaBaja(new Fecha().getDate());
      tbUnidadUsoNombreComercialVig.setHabilitado(false);
      sesion.merge(tbUnidadUsoNombreComercialVig);
    }

    if (tbUnidadUsoNombreComercial != null
        && (cambioNombreComercial || tbUnidadUsoNombreComercialVig == null)) {
      tbUnidadUsoNombreComercial.setFechaAlta(new Fecha().getDate());
      tbUnidadUsoNombreComercial.setTbUnidadUso(tbUnidadUso);
      tbUnidadUsoNombreComercial.setHabilitado(true);
      sesion.persist(tbUnidadUsoNombreComercial);
    }
  }

  @Override
  public TbUnidadUso actualizarUnidadUso(Session sesion, TbUnidadUso tbUnidadUso,
      TbClientePK cliente, List<TbUnidadUso> listaUnidProrr,
      TbUnidadUsoNombreComercial tbUnidadUsoNombreComercial) throws RuntimeException {

    try {
      sesion.merge(tbUnidadUso);
      actualizarNombreComercial(sesion, tbUnidadUsoNombreComercial, tbUnidadUso);

      TbUnidadUsoCliente unidadUsoClienteVigente = null;
      Query<TbUnidadUsoCliente> q =
          sesion
              .createQuery(
                  "from TbUnidadUsoCliente as o where o.tbUnidadUso.numUnidadUso = :numUnidadUso",
                  TbUnidadUsoCliente.class)
              .setParameter("numUnidadUso", tbUnidadUso.getNumUnidadUso());

      List<TbUnidadUsoCliente> lista = q.list();
      for (TbUnidadUsoCliente tbUnidadUsoCliente : lista) {
        if (tbUnidadUsoCliente.getHabilitado()) {
          unidadUsoClienteVigente = tbUnidadUsoCliente;
        }
      }
      if (unidadUsoClienteVigente != null) {
        TbClientePK tbClientePK = unidadUsoClienteVigente.getTbCliente().getTbClientePK();
        String tipo_docVigente = tbClientePK.getIdTipoDocumentoT();
        String clienteVigente = tbClientePK.getIdCliente();
        String tipo_docNuevo = cliente.getIdTipoDocumentoT();
        String clienteNuevo = cliente.getIdCliente();
        if (!(clienteVigente.equals(clienteNuevo) && tipo_docVigente.equals(tipo_docNuevo))) {
          unidadUsoClienteVigente.setFechaBaja(new Fecha().getDate());
          unidadUsoClienteVigente.setHabilitado(false);
          sesion.merge(unidadUsoClienteVigente);
          TbUnidadUsoCliente unidadUsoClienteNuevo = new TbUnidadUsoCliente();
          unidadUsoClienteNuevo.setFechaAlta(new Fecha().getDate());
          unidadUsoClienteNuevo.setHabilitado(true);
          unidadUsoClienteNuevo.setTbUnidadUso(tbUnidadUso);
          unidadUsoClienteNuevo.setTbCliente(new TbCliente(cliente));
          unidadUsoClienteNuevo.setIdUsuarioRegistroAlta(servicioUsuario.getDniUsuario());
          sesion.persist(unidadUsoClienteNuevo);
        }
      }
      for (int i = 0; i < listaUnidProrr.size(); i++) {
        TbUnidadUso obj = listaUnidProrr.get(i);
        TbUnidadUso unidadUso1 = (TbUnidadUso) sesion.get(TbUnidadUso.class, obj.getNumUnidadUso());
        unidadUso1.setProrrateo(obj.getProrrateo());
        unidadUso1.setIdTipoConsumoT(obj.getIdTipoConsumoT());
        sesion.merge(unidadUso1);
      }
      sesion.flush();
      sesion.clear();
    } catch (RuntimeException e) {
      verlog.warn("AdministrarSuministroDAO-------->" + e.getMessage());
      throw e;
    }
    return tbUnidadUso;
  }

  @Override
  public void darBajaUnidadUso(Session session, TbUnidadUso tbUnidadUso,
      List<TbUnidadUso> tbUnidadUsos) throws RuntimeException {

    try {
      session.merge(tbUnidadUso);

      String hql01 = """
          from TbUnidadUsoNombreComercial as usnc
          where usnc.tbUnidadUso.numUnidadUso = :numUnidadUso""";

      Query<TbUnidadUsoNombreComercial> qNC =
          session.createQuery(hql01, TbUnidadUsoNombreComercial.class).setParameter("numUnidadUso",
              tbUnidadUso.getNumUnidadUso());
      List<TbUnidadUsoNombreComercial> listaNC = qNC.list();

      for (TbUnidadUsoNombreComercial tbUnidadUsoNombreComercial : listaNC) {
        if (tbUnidadUsoNombreComercial.getHabilitado()) {
          tbUnidadUsoNombreComercial.setFechaBaja(new Fecha().getDate());
          tbUnidadUsoNombreComercial.setHabilitado(false);
          session.merge(tbUnidadUsoNombreComercial);
        }
      }

      String hql02 = """
          from TbUnidadUsoCliente as o
          where o.tbUnidadUso.numUnidadUso = :numUnidadUso""";

      Query<TbUnidadUsoCliente> q = session.createQuery(hql02, TbUnidadUsoCliente.class)
          .setParameter("numUnidadUso", tbUnidadUso.getNumUnidadUso());

      List<TbUnidadUsoCliente> lista = q.list();
      for (TbUnidadUsoCliente tbUnidadUsoCliente : lista) {
        if (tbUnidadUsoCliente.getHabilitado()) {
          tbUnidadUsoCliente.setFechaBaja(new Fecha().getDate());
          tbUnidadUsoCliente.setHabilitado(false);
          session.merge(tbUnidadUsoCliente);
        }
      }

      for (int i = 0; i < tbUnidadUsos.size(); i++) {
        TbUnidadUso obj = tbUnidadUsos.get(i);
        TbUnidadUso unidadUso1 =
            (TbUnidadUso) session.get(TbUnidadUso.class, obj.getNumUnidadUso());
        unidadUso1.setProrrateo(obj.getProrrateo());
        session.merge(unidadUso1);
      }

      int cant_unid = tbUnidadUsos.size();

      String hql03 = """
          UPDATE TbSuministro
          SET numUnidades = :cantUnid
          WHERE numInscripcion = :numInscrip""";

      Query<Object> query = session.createQuery(hql03, Object.class);

      query.setParameter("cantUnid", cant_unid);
      query.setParameter("numInscrip", tbUnidadUso.getTbSuministro().getNumInscripcion());
      query.executeUpdate();

      session.flush();
      session.clear();
    } catch (RuntimeException e) {
      verlog.warn("AdministrarSuministroDAO-------->" + e.getMessage());
      throw e;
    }
  }

  @Override
  public TableBeanBinding_Cliente buscarTableBeanBinding_Cliente(Session sesion,
      TbClientePK tbClientePK) throws RuntimeException {
    TableBeanBinding_Cliente tbbp = null;
    try {
      Query<TableBeanBinding_Cliente> query = sesion
          .createNamedQuery("TableBeanBinding_Cliente.getCliente", TableBeanBinding_Cliente.class)
          .setParameter("idCliente", tbClientePK.getIdCliente())
          .setParameter("idTipoDocumento", tbClientePK.getIdTipoDocumentoT());

      tbbp = query.uniqueResult() == null ? null : (TableBeanBinding_Cliente) query.uniqueResult();
    } catch (RuntimeException e) {
      verlog.warn("AdministrarSuministroDAO-------->" + e.getMessage());
      throw e;
    }
    return tbbp;
  }

  @Override
  public Suministro buscarSuministroL(Session sesion, Long numInscripcion) throws RuntimeException {
    Suministro suministro = null;
    
    try {

      String sql = """
        SELECT * FROM sp_cat_obtener_suministro(:numInscripcion)""";

      Object[] row = sesion.createNativeQuery(sql, Object[].class)
          .setParameter("numInscripcion", numInscripcion)
          .getSingleResult();
      
      if (row == null) {
        return suministro;
      }
      
      suministro = new Suministro();
      int i = 0;

      suministro.setNumInscripcion(BigInteger.valueOf((Long) row[i++]));
      suministro.setDireccionPredio((String) row[i++]);
      suministro.setDireccionRepartoRecibo((String) row[i++]);
      suministro.setDireccionTitularSuministro((String) row[i++]);
      suministro.setFechaCorte((Date) row[i++]);
      suministro.setFechaRegistro((Date) row[i++]);
      suministro.setFlagEspecial((Boolean) row[i++]);
      suministro.setFlagFacturacion((Boolean) row[i++]);
      suministro.setFlagReclamo((Boolean) row[i++]);
      suministro.setHabilitado((Boolean) row[i++]);
      suministro.setIdDistrito((Integer) row[i++]);
      suministro.setIdManzana((Integer) row[i++]);
      suministro.setIdOrigenT((String) row[i++]);
      suministro.setIdProvincia((Integer) row[i++]);
      suministro.setIdSector((Integer) row[i++]);
      suministro.setIdTipoFacturacionT((String) row[i++]);
      suministro.setIdTipoServicioT((String) row[i++]);
      suministro.setIdTipoSuministroT((String) row[i++]);
      suministro.setLote((Integer) row[i++]);
      suministro.setNombreTitularSuministro((String) row[i++]);
      suministro.setNroMesAnterior((Integer) row[i++]);
      suministro.setNroMesesActual((Integer) row[i++]);
      suministro.setNumConexionesSecundarias((Integer) row[i++]);
      suministro.setNumInscripcionPadre(row[i] != null ? BigInteger.valueOf((Long) row[i]) : null);
      i++;
      suministro.setNumUnidades((Integer) row[i++]);
      suministro.setNumVia((Integer) row[i++]);
      suministro.setNumZona((Integer) row[i++]);
      suministro.setProgramaCorte((Integer) row[i++]);
      suministro.setSaldoAnterior((Double) row[i++]);
      suministro.setSaldoCreditos((Double) row[i++]);
      suministro.setSaldoFacturadoPendiente((Double) row[i++]);
      suministro.setSublote((Integer) row[i++]);
      suministro.setVolumenPromUlt((Double) row[i++]);
      suministro.setNumGrupo((Integer) row[i++]);
    } catch (NoResultException e) {
      throw new ExceptionComercial("NO SE ENCONTRARON RESULTADOS PARA EL NRO SUMINISTRO: " + numInscripcion);
    } catch (RuntimeException e) {
      verlog.warn("AdministrarSuministroDAO, buscarSuministroL-------->{}", e.getMessage());
      throw e;
    }
    
    return suministro;
  }

  @Override
  public TableBeanBinding_ClienteDireccion buscarTableBeanBinding_ClienteDireccion(Session sesion,
      Long idDireccionCliente) throws RuntimeException {
    TableBeanBinding_ClienteDireccion tbbp = null;

    Query<TableBeanBinding_ClienteDireccion> query =
        sesion.createNamedQuery("TableBeanBinding_ClienteDireccion.getClienteDireccion", TableBeanBinding_ClienteDireccion.class)
            .setParameter("idDireccionCliente", idDireccionCliente);
    tbbp = query.uniqueResult() == null ? null
        : (TableBeanBinding_ClienteDireccion) query.uniqueResult();
    return tbbp;
  }

  @Override
  public TableBeanBinding_SuministroDireccion buscarTableBeanBinding_SuministroDireccion(
      Session sesion, Long numSuministro) throws RuntimeException {
    TableBeanBinding_SuministroDireccion tbbp = null;

    Query<TableBeanBinding_SuministroDireccion> query =
        sesion.createNamedQuery("TableBeanBinding_SuministroDireccion.getSuministroDireccion", TableBeanBinding_SuministroDireccion.class)
            .setParameter("numSuministro", numSuministro);

    tbbp = query.uniqueResult() == null ? null
        : (TableBeanBinding_SuministroDireccion) query.uniqueResult();
    return tbbp;
  }

  @Override
  public TableBeanBinding_SuministroTitular buscarTableBeanBinding_SuministroTitular(Session sesion,
      Long numInscripcion) throws Exception {
    TableBeanBinding_SuministroTitular tbbp = null;
    try {
      Query<TableBeanBinding_SuministroTitular> query =
          sesion.createNamedQuery("TableBeanBinding_SuministroTitular.getSuministroTitular", TableBeanBinding_SuministroTitular.class)
              .setParameter("numInscripcion", numInscripcion);

      tbbp = query.uniqueResult() == null ? null
          : (TableBeanBinding_SuministroTitular) query.uniqueResult();
    } catch (Exception e) {
      verlog.warn("AdministrarSuministroDAO-------->" + e.getMessage());
      throw e;
    }
    return tbbp;
  }

  // -----------------
  @Override
  public TableBeanBinding_ConexionAgua buscarTableBeanBinding_ConexionAgua(Session sesion,
      Long numInscripcion) throws RuntimeException {
    TableBeanBinding_ConexionAgua tbbp = null;
    try {
      Query<TableBeanBinding_ConexionAgua> query =
          sesion.createNamedQuery("TableBeanBinding_ConexionAgua.getConagua", TableBeanBinding_ConexionAgua.class)
              .setParameter("numInscripcion", numInscripcion);

      tbbp = query.uniqueResult() == null ? null :  query.uniqueResult();
    } catch (RuntimeException e) {
      verlog.warn("AdministrarSuministroDAO-------->" + e.getMessage());
      throw e;
    }
    return tbbp;
  }

  @Override
  public TableBeanBinding_ConexionDesague buscarTableBeanBinding_ConexionDesague(Session sesion,
      Long numInscripcion) throws RuntimeException {
    TableBeanBinding_ConexionDesague tbbp = null;
    try {
      Query<TableBeanBinding_ConexionDesague> query =
          sesion.createNamedQuery("TableBeanBinding_ConexionDesague.getCondesague", TableBeanBinding_ConexionDesague.class)
              .setParameter("numInscripcion", numInscripcion);
      tbbp = query.uniqueResult();
    } catch (RuntimeException e) {
      verlog.warn("AdministrarSuministroDAO-------->" + e.getMessage());
      throw e;
    }
    return tbbp;
  }

  public TbSuministroFacadeLocal getTbSuministroFacadeLocal() {
    return tbSuministroFacadeLocal;
  }

  public void setTbSuministroFacadeLocal(TbSuministroFacadeLocal TbSuministroFacadeLocal) {
    this.tbSuministroFacadeLocal = TbSuministroFacadeLocal;
  }

  public TbSuministroUsuarioFacadeLocal getTbSuministroUsuarioFacadeLocal() {
    return tbSuministroUsuarioFacadeLocal;
  }

  public void setTbSuministroUsuarioFacadeLocal(
      TbSuministroUsuarioFacadeLocal tbSuministroUsuarioFacadeLocal) {
    this.tbSuministroUsuarioFacadeLocal = tbSuministroUsuarioFacadeLocal;
  }

  public TbUnidusoFacadeLocal getTbUnidusoFacadeLocal() {
    return tbUnidusoFacadeLocal;
  }

  public void setTbUnidusoFacadeLocal(TbUnidusoFacadeLocal tbUnidusoFacadeLocal) {
    this.tbUnidusoFacadeLocal = tbUnidusoFacadeLocal;
  }

  public void setTbDocumentosEscaneadosFacadeLocal(
      TbDocumentosEscaneadosFacadeLocal tbDocumentosEscaneadosFacadeLocal) {
    this.tbDocumentosEscaneadosFacadeLocal = tbDocumentosEscaneadosFacadeLocal;
  }

  public TbDocumentosEscaneadosFacadeLocal getTbDocumentosEscaneadosFacadeLocal() {
    return tbDocumentosEscaneadosFacadeLocal;
  }

  public TbClienteFacadeLocal getTbClienteFacadeLocal() {
    return tbClienteFacadeLocal;
  }

  public void setTbClienteFacadeLocal(TbClienteFacadeLocal tbClienteFacadeLocal) {
    this.tbClienteFacadeLocal = tbClienteFacadeLocal;
  }

  public TbUnidadUsoClienteFacadeLocal getTbUnidadUsoClienteFacadeLocal() {
    return tbUnidadUsoClienteFacadeLocal;
  }

  public void setTbUnidadUsoClienteFacadeLocal(
      TbUnidadUsoClienteFacadeLocal tbUnidadUsoClienteFacadeLocal) {
    this.tbUnidadUsoClienteFacadeLocal = tbUnidadUsoClienteFacadeLocal;
  }

  /**
   * ***Conexiones de Agua y Desague**
   */
  public TbConexionAguaFacadeLocal getTbConexionAguaFacadeLocal() {
    return tbConexionAguaFacadeLocal;
  }

  public void setTbConexionAguaFacadeLocal(TbConexionAguaFacadeLocal tbConexionAguaFacadeLocal) {
    this.tbConexionAguaFacadeLocal = tbConexionAguaFacadeLocal;
  }

  public TbConexionDesagueFacadeLocal getTbConexionDesagueFacadeLocal() {
    return tbConexionDesagueFacadeLocal;
  }

  public void setTbConexionDesagueFacadeLocal(
      TbConexionDesagueFacadeLocal tbConexionDesagueFacadeLocal) {
    this.tbConexionDesagueFacadeLocal = tbConexionDesagueFacadeLocal;
  }

  @Override
  public void actualizarConexionAgua(Session s, TbConexionAgua tbConexionAgua) throws Exception {

    this.tbConexionAguaFacadeLocal.edit(s, tbConexionAgua);

  }

  @Override
  public void actualizarConexionDesague(Session s, TbConexionDesague tbConexionDesague)
      throws Exception {
    tbConexionDesagueFacadeLocal.edit(s, tbConexionDesague);
  }

  @Override
  public void eliminarConexionAgua(Session s, TbConexionAgua tbConexionAgua) throws Exception {
    tbConexionAguaFacadeLocal.remove(s, tbConexionAgua);
  }

  @Override
  public void eliminarConexionDesague(Session s, TbConexionDesague tbConexionDesague)
      throws Exception {
    tbConexionDesagueFacadeLocal.remove(s, tbConexionDesague);
  }

  @Override
  public TbConexionAgua buscarConexionAgua(Session sesion, Long numInscripcion) throws Exception {
	  
	  String sql = """
		SELECT c
		FROM TbConexionAgua c
		WHERE c.numInscripcion = :numInscripcion""";
	  
    return sesion.createQuery(sql, TbConexionAgua.class)
    	.setParameter("numInscripcion", numInscripcion)
    	.uniqueResult();
  }

  @Override
  public TbConexionDesague buscarConexionDesague(Session sesion, Long numInscripcion)
      throws Exception {

      String sql = """
        SELECT c
        FROM TbConexionDesague c
        LEFT JOIN FETCH c.tbSectorDesague
        WHERE c.numInscripcion = :numInscripcion
    """;
	  
    return sesion.createQuery(sql, TbConexionDesague.class)
		.setParameter("numInscripcion", numInscripcion)
		.uniqueResult();
  }

  @Override
  public String f_getdescobjeto_idTabla(Session sesion, String idObjeto, String idTabla)
      throws RuntimeException {
    return tbSuministroFacadeLocal.f_getdescobjeto_idTabla(sesion, idObjeto, idTabla);
  }

  @Override
  public void anularSuministro(Session sesion, List<TbSuministro> listTbSuministro,
      List<TbPredio> listPredios) throws Exception {

    try {

      if (!listTbSuministro.isEmpty()) {
        for (TbSuministro tbSuministro : listTbSuministro) {
          sesion.merge(tbSuministro);
          sesion.flush();
        }
      }
      if (!listPredios.isEmpty()) {
        for (TbPredio tbPredio : listPredios) {
          sesion.merge(tbPredio);
          sesion.flush();
        }
      }
    } catch (Exception e) {
      verlog.warn("AdministrarSuministroDAO-------->" + e.getMessage());
      throw e;
    }
  }

  @Override
  public List<TO_SuministroGrupo> asignarGruposASuministros(Session sesion,
      List<TO_SuministroGrupo> suministroGrupos, Boolean grupoParaImpresionRecibos) {
    List<TO_SuministroGrupo> suministroGruposReturn = new ArrayList<TO_SuministroGrupo>();
    String cadenaSQL = "";
    for (TO_SuministroGrupo suministroGrupo : suministroGrupos) {
      try {
        TbSuministro tbSuministro = sesion.createQuery("FROM TbSuministro WHERE numInscripcion = :numInscripcion", TbSuministro.class)
    		.setParameter("numInscripcion", suministroGrupo.getNumInscripcion())
    		.uniqueResult();
        
        TbGrupo tbGrupo =
            sesion.createQuery("FROM TbGrupo WHERE numGrupo = :numGrupo", TbGrupo.class)
                .setParameter("numGrupo", suministroGrupo.getNumGrupo()).uniqueResult();
        cadenaSQL =
            "UPDATE tb_suministro SET num_grupo_control= :numGrupo WHERE num_inscripcion = :numInscripcion or num_inscripcion_padre = :numInscripcion";
        
        if (grupoParaImpresionRecibos) {
          cadenaSQL =
              "UPDATE tb_suministro SET num_grupo_control= :numGrupo, num_grupo= :numGrupo WHERE num_inscripcion = :numInscripcion or num_inscripcion_padre = :numInscripcion";
          int updatedRows = sesion.createNativeQuery(cadenaSQL, Integer.class)
              .setParameter("numGrupo", suministroGrupo.getNumGrupo())
              .setParameter("numInscripcion", suministroGrupo.getNumInscripcion()).executeUpdate();
        }
        
        if (tbSuministro.getTbGrupo() == null
            || !(tbSuministro.getTbGrupo().getNumGrupo().equals(suministroGrupo.getNumGrupo()))) {
          TbComportamientoComercial tbComportamientoComercial = new TbComportamientoComercial();
          tbComportamientoComercial
              .setDescripcion("SE ASIGNÓ GRUPO: " + suministroGrupo.getNumGrupo() + " - "
                  + tbGrupo.getDescripcionGrupo() + " POR USUARIO "
                  + servicioUsuario.getDniUsuario() + " - " + servicioUsuario.getUsuarioLogueado());
          tbComportamientoComercial.setFechaProceso(new Fecha().getDate());
          tbComportamientoComercial
              .setIdTipoAnexo(Parametro.IdAnexo_ASIGNAR_GRUPO_A_SUMINISTRO_MASIVO.getVal());
          tbComportamientoComercial.setNumAnexo("" + suministroGrupo.getNumGrupo());
          tbComportamientoComercial
              .setTbSuministro(new TbSuministro(suministroGrupo.getNumInscripcion()));
          tbComportamientoComercial.setIdUsuarioRegistro(servicioUsuario.getDniUsuario());
          sesion.persist(tbComportamientoComercial);
          sesion.flush();
        }
      } catch (Exception ex) {
        TO_SuministroGrupo tO_SuministroGrupo = new TO_SuministroGrupo();
        tO_SuministroGrupo.setNumGrupo(suministroGrupo.getNumGrupo());
        tO_SuministroGrupo.setNumInscripcion(suministroGrupo.getNumInscripcion());
        suministroGruposReturn.add(tO_SuministroGrupo);
      }
    }
    
    return suministroGruposReturn;
  }

  @Override
  public boolean asignarGrupoASuministro(Session s, Long numInscripcion, Integer numGrupo,
      Boolean retirarDeGrupo, String motivo, Boolean grupoParaImpresionRecibos)
      throws ExceptionAdministrarSuministro, RuntimeException {
    boolean respuesta = false;
    
    if (!this.verificarSuministroHabilitado(s, numInscripcion)) {
      throw new ExceptionAdministrarSuministro("EL SUMINISTRO SE ENCUENTRA ANULADO");
    }
    
    Transaction tx = Ses.beginTransaction(s);
    MutationQuery mutationQuery = null;
    Integer numGrupoAnterior = numGrupo;
    String descripcion = null;
    String hql01 = null;
    String hql02 = null;
    String hqlTbGrupo = "FROM TbGrupo WHERE numGrupo = :numGrupo";
    String hqlSuministro = "FROM TbSuministro WHERE numInscripcion = :numInscripcion";
    
    TbSuministro tbSuministro = s.createQuery(hqlSuministro, TbSuministro.class)
        .setParameter("numInscripcion", numInscripcion).uniqueResult();
    
    TbGrupo tbGrupo = s.createQuery(hqlTbGrupo, TbGrupo.class)
        .setParameter("numGrupo", numGrupoAnterior).uniqueResult();
    
    numGrupo = (retirarDeGrupo ? null : numGrupo);

    if (numGrupo != null) {
      
      hql01 = """
          UPDATE TbSuministro
          SET numGrupoControl = :numGrupo
          WHERE numInscripcion = :numInscripcion
          OR numInscripcionPadre = :numInscripcion""";
      
      if (grupoParaImpresionRecibos) {
        hql01 = """
            UPDATE TbSuministro
            SET numGrupoControl = :numGrupo, tbGrupo = :numGrupo
            WHERE numInscripcion = :numInscripcion
            OR numInscripcionPadre = :numInscripcion""";
      }
      
      mutationQuery = s.createMutationQuery(hql01)
          .setParameter("numGrupo", numGrupo)
          .setParameter("numInscripcion", numInscripcion);

    } else {
      
      hql02 = """
          UPDATE TbSuministro
          SET tbGrupo = null
          WHERE numInscripcion = :numInscripcion
          OR numInscripcionPadre = :numInscripcion""";
      
      if (grupoParaImpresionRecibos) {
        hql02 = """
            UPDATE TbSuministro SET numGrupoControl = null, tbGrupo = null
            WHERE numInscripcion = :numInscripcion
            OR numInscripcionPadre = :numInscripcion""";
      }
      
      mutationQuery = s.createMutationQuery(hql02)
          .setParameter("numInscripcion", numInscripcion);
    }

    int updateCount = mutationQuery.executeUpdate();
    
    // Registrar comportamiento comercial si corresponde
    if (retirarDeGrupo || (tbGrupo != null && !tbGrupo.equals(tbSuministro.getTbGrupo()))) {
      TbComportamientoComercial tbComportamientoComercial = new TbComportamientoComercial();
      
      if (retirarDeGrupo) {
        descripcion = "SE RETIRÓ DE GRUPO: " + numGrupoAnterior + " - "
            + tbGrupo.getDescripcionGrupo() + ", CON MOTIVO : " + motivo + " POR USUARIO "
            + servicioUsuario.getDniUsuario() + " - " + servicioUsuario.getUsuarioLogueado();
      } else {
        descripcion =
            "SE ASIGNÓ GRUPO: " + numGrupo + " - " + tbGrupo.getDescripcionGrupo() + " POR USUARIO "
                + servicioUsuario.getDniUsuario() + " - " + servicioUsuario.getUsuarioLogueado();
      }

      tbComportamientoComercial.setDescripcion(descripcion);
      tbComportamientoComercial.setFechaProceso(new Fecha().getDate());
      tbComportamientoComercial
          .setIdTipoAnexo(retirarDeGrupo ? Parametro.IdAnexo_RETIRAR_GRUPO_A_SUMINISTRO.getVal()
              : Parametro.IdAnexo_ASIGNAR_GRUPO_A_SUMINISTRO.getVal());
      tbComportamientoComercial.setNumAnexo(numGrupo != null ? String.valueOf(numGrupo) : "");
      tbComportamientoComercial.setTbSuministro(new TbSuministro(numInscripcion));
      tbComportamientoComercial.setIdUsuarioRegistro(servicioUsuario.getDniUsuario());
      tbComportamientoComercial.setValorAnterior(retirarDeGrupo ? String.valueOf(numGrupoAnterior)
          : (tbSuministro.getTbGrupo() != null
              ? String.valueOf(tbSuministro.getTbGrupo().getNumGrupo())
              : ""));

      s.persist(tbComportamientoComercial);
    }
    
    s.flush();
    tx.commit();
    
    respuesta = true;
    return respuesta;
  }

  @Override
  public boolean actualizarCicloSuministro(Session s, long numInscripcion, int idCiclo)
      throws ExceptionAdministrarSuministro {

    boolean respuesta = false;
    Transaction tx = Ses.beginTransaction(s);

    try {
      String hql = """
          UPDATE TbSuministro
          SET tbCiclo.tbCicloPK.idCiclo = :idCiclo
          WHERE numInscripcion = :numInscripcion""";

      MutationQuery query = s.createMutationQuery(hql).setParameter("idCiclo", idCiclo)
          .setParameter("numInscripcion", numInscripcion);

      int filasAfectadas = query.executeUpdate();
      respuesta = (filasAfectadas > 0);

      tx.commit();

    } catch (Exception e) {

      if (tx != null) {
        tx.rollback();
      }

      throw new ExceptionAdministrarSuministro("Error al actualizar el ciclo del suministro");
    }

    return respuesta;
  }

  @Override
  public List<TbSecuenciaLectura> buscarSecuenciasRutaLectura(Session s, int id_Ruta)
      throws Exception {
    return s.createQuery(
        "from TbSecuenciaLectura as o where o.tbSecuenciaLecturaPK.numCorrRutaLectura = :id_Ruta",
        TbSecuenciaLectura.class).setParameter("id_Ruta", id_Ruta).getResultList();
  }

  @Override
  public List<ca_Suministros_Secuenciar_x_Grupo> buscarSuministros_x_Grupo(Session s, int num_grupo)
      throws Exception {
    List<ca_Suministros_Secuenciar_x_Grupo> lista;
    Query<ca_Suministros_Secuenciar_x_Grupo> q =
        s.createNamedQuery("ca_Suministros_Secuenciar_x_Grupo.getdatosSuministro",
            ca_Suministros_Secuenciar_x_Grupo.class);
    q.setParameter(1, num_grupo);
    lista = q.getResultList();
    return lista;
  }

  @Override
  public List<Long> secuenciarSuministros_x_Grupo(Session s,
      List<TO_SecuenciarSuministro_x_Grupo> lista) {
    List<Long> lista_errores = new ArrayList<Long>();
    Transaction tx = Ses.beginTransaction(s);

    try {
      for (TO_SecuenciarSuministro_x_Grupo obj1 : lista) {
        try {
          List<TbSecuenciaLectura> lista_secuenciaLectura = s.createQuery(
              "from TbSecuenciaLectura as o where o.tbSuministro.numInscripcion = :numInscripcion",
              TbSecuenciaLectura.class).setParameter("numInscripcion", obj1.getNum_inscripcion())
              .list();

          for (TbSecuenciaLectura tbSecuenciaLectura : lista_secuenciaLectura) {
            tbSecuenciaLectura.setHabilitada(false);
            s.merge(tbSecuenciaLectura);
            s.flush();
          }

          TbSecuenciaLectura objG =
              new TbSecuenciaLectura(obj1.getNum_ruta(), obj1.getNum_inscripcion());
          objG.setHabilitada(true);
          objG.setNumSecuenciaLectura(obj1.getSecuencia());
          objG.setObservacion("Secuencia por Grupo");

          s.persist(objG);
          s.flush();
        } catch (Exception e) {
          lista_errores.add(obj1.getNum_inscripcion());
        }
      }
      tx.commit();
    } catch (Exception ex) {
      if (tx != null) {
        tx.rollback();
      }
    }
    return lista_errores;
  }

  @Override
  public void registrarComportamientoComercial_CuentaCorriente_Inicial(Session s,
      Long num_inscripcion) throws RuntimeException {
    List<mac_TableBeanBinding_ComportamientoComercial_Inicial> lista = s.createNamedQuery(
        "mac_TableBeanBinding_ComportamientoComercial_Inicial.getComportamientoComercialInicial",
        mac_TableBeanBinding_ComportamientoComercial_Inicial.class)
        .setParameter("num_inscripcion", num_inscripcion).list();
    for (mac_TableBeanBinding_ComportamientoComercial_Inicial obj : lista) {
      TbComportamientoComercial comportamientoComercial = new TbComportamientoComercial();
      comportamientoComercial.setDescripcion(obj.getDescrip());
      comportamientoComercial.setFechaProceso(obj.getFec_proceso());
      comportamientoComercial.setIdTipoAnexo(obj.getId_anexo());
      comportamientoComercial.setNumAnexo(obj.getNumero_anexo());
      comportamientoComercial.setTbSuministro(new TbSuministro(obj.getNum_inscrip()));
      s.persist(comportamientoComercial);

    }

    List<mac_TableBeanBinding_Cuenta_Corriente_Inicial> lista2 = s
        .createNamedQuery("mac_TableBeanBinding_Cuenta_Corriente_Inicial.getCuentaCorrienteInicial",
            mac_TableBeanBinding_Cuenta_Corriente_Inicial.class)
        .setParameter("num_inscripcion", num_inscripcion).list();

    /* ABCD - Correcion de crear siempre la cuenta corriente y agregar por lo menos un movimiento */
    TbCuentaCorriente cuentaCorriente =
        (TbCuentaCorriente) s.get(TbCuentaCorriente.class, num_inscripcion);
    if (cuentaCorriente == null) {
      cuentaCorriente = new TbCuentaCorriente(num_inscripcion);
      s.persist(cuentaCorriente);
      s.flush();
    }

    if (lista2 == null || lista2.isEmpty()) {
      TbCuentaCorrienteDetalle ccdSaldoInicial = new TbCuentaCorrienteDetalle();
      ccdSaldoInicial.setFecha(new Fecha().getDate());
      ccdSaldoInicial.setHora(new Fecha().getDate());
      ccdSaldoInicial
          .setIdCorrConceptoCuentaCorriente(Parametro.IdConceptoCTACTE_SALDO_INICIAL.getInt());
      ccdSaldoInicial.setMontoAbono(BigDecimal.ZERO);
      ccdSaldoInicial.setMontoCargo(BigDecimal.ZERO);
      ccdSaldoInicial.setMontoSaldo(BigDecimal.ZERO);
      ccdSaldoInicial.setNumCuota(null);
      ccdSaldoInicial.setTbConvenio(null);
      ccdSaldoInicial.setTbCuentaCorriente(cuentaCorriente);
      ccdSaldoInicial.setTbNota(null);
      ccdSaldoInicial.setTbReciboColateral(null);
      ccdSaldoInicial.setTbReciboFacturacion(null);
      s.persist(ccdSaldoInicial);
    } else {
      for (mac_TableBeanBinding_Cuenta_Corriente_Inicial obj2 : lista2) {
        TbCuentaCorrienteDetalle ccd = new TbCuentaCorrienteDetalle();
        ccd.setFecha(obj2.getFec_proceso());
        ccd.setHora(obj2.getHora_proceso());
        ccd.setIdCorrConceptoCuentaCorriente(obj2.getId_concepto_corriente());
        ccd.setMontoAbono(new BigDecimal(obj2.getAbono()));
        ccd.setMontoCargo(new BigDecimal(obj2.getCargo()));
        ccd.setMontoSaldo(new BigDecimal(obj2.getSaldo()));
        ccd.setNumCuota(obj2.getCuota());
        ccd.setTbConvenio(
            obj2.getCorr_convenios() != null ? new TbConvenio(obj2.getCorr_convenios()) : null);
        ccd.setTbCuentaCorriente(cuentaCorriente);
        ccd.setTbNota(obj2.getCorr_tb_nota() != null ? new TbNota(obj2.getCorr_tb_nota()) : null);
        ccd.setTbReciboColateral(
            obj2.getCorr_reccol() != null ? new TbReciboColateral(obj2.getCorr_reccol()) : null);
        ccd.setTbReciboFacturacion(
            obj2.getCorr_recfac() != null ? new TbReciboFacturacion(obj2.getCorr_recfac()) : null);
        ccd.setTbComprobantePago(obj2.getCorr_tb_comprobante() != null
            ? new TbComprobantePago(obj2.getCorr_tb_comprobante())
            : null);
        s.persist(ccd);
      }
    }
    /* Fin ABCD */
    s.flush();
  }

  @Override
  public List<TbRutaReparto> buscaRutasReparto(Session s, int idProvincia, int idDistrito)
      throws Exception {
    List<TbRutaReparto> list = new ArrayList<TbRutaReparto>();
    try {
      list = this.tbRutaRepartoFacadeLocal.buscaRutasReparto(s, idProvincia, idDistrito);
      return list;
    } catch (Exception ex) {
      throw ex;
    }
  }

  @Override
  public List<TbRutaReparto> buscarRutasRepartoHabilitado(Session s, int idProvincia,
      int idDistrito) throws RuntimeException {
    return tbRutaRepartoFacadeLocal.buscarRutasRepartoHabilitado(s, idProvincia, idDistrito);
  }

  @Override
  public List<TbContratoSuministro> buscarByNumSolicitud(Session s, Long numSolicitud)
      throws Exception {
    return tbContratoSuministroFacadeLocal.buscarByNumSolicitud(s, numSolicitud);
  }

  @Override
  public TbSecuenciaReparto buscaSecuenciaRuta(Session s, long nunInscripcion) throws Exception {
    try {
      String hql = """
          FROM TbSecuenciaReparto t
          WHERE t.tbSecuenciaRepartoPK.numInscripcion = :numInscripcion""";

      Query<TbSecuenciaReparto> query = s.createQuery(hql, TbSecuenciaReparto.class);
      query.setParameter("numInscripcion", nunInscripcion);
      return query.uniqueResult();
    } catch (Exception ex) {
      throw ex;
    }
  }

    @Override
    public boolean guardaSecuenciaReparto(Integer rutaReparto, Long inscripcion, Integer secuencia,
                                          String obs, Integer prov, Integer dist) throws Exception {
        boolean ban = false;

        Session s = null;
        Transaction tx = null;
        CallableStatement cs = null;

        try {
            s = Sesion.getSesionComercial();
            tx = Ses.beginTransaction(s);

            Connection cn = s.doReturningWork(conn -> conn);

            cs = cn.prepareCall("{ call f_secuenciar_reparto(?, ?, ?, ?, ?) }");
            cs.setInt(1, rutaReparto);
            cs.setLong(2, inscripcion);
            cs.setInt(3, secuencia);
            cs.setString(4, obs);
            cs.registerOutParameter(5, java.sql.Types.BOOLEAN);

            cs.execute();
            ban = cs.getBoolean(5);

            s.flush();
            tx.commit();
        } catch (Exception ex) {
            if (tx != null) tx.rollback();
            throw ex;
        } finally {
            if (cs != null) cs.close();
            Sesion.cerrarSession(s);
        }
        return ban;
    }


    @Override
  public TbSecuenciaReparto buscarSecuenciaReparto(Session s, TbSecuenciaRepartoPK repartoPK)
      throws Exception {

    String hql = """
        FROM TbSecuenciaReparto t
        WHERE t.tbSecuenciaRepartoPK.idCorrRutaReparto = :idCorrRutaReparto
        AND t.tbSecuenciaRepartoPK.numInscripcion = :numInscripcion""";

    return s.createQuery(hql, TbSecuenciaReparto.class)
        .setParameter("idCorrRutaReparto", repartoPK.getIdCorrRutaReparto())
        .setParameter("numInscripcion", repartoPK.getNumInscripcion()).uniqueResult();
  }

  @Override
  public TbSecuenciaReparto buscarSecuenciaRepartoPorRutaReparto(Session s, int idCorrRutaReparto) {
    String hql = """
        FROM TbSecuenciaReparto t
        WHERE t.tbSecuenciaRepartoPK.idCorrRutaReparto = :idCorrRutaReparto
        AND t.habilitada = true""";

    return s.createQuery(hql, TbSecuenciaReparto.class)
        .setParameter("idCorrRutaReparto", idCorrRutaReparto).uniqueResult();
  }

  @Override
  public TbRutaReparto buscarRutaReparto(Session s, int idCorrRutaReparto) throws Exception {
    String hql = "FROM TbRutaReparto r WHERE r.idCorrRutaReparto = :idCorrRutaReparto";
    return s.createQuery(hql, TbRutaReparto.class)
        .setParameter("idCorrRutaReparto", idCorrRutaReparto).uniqueResult();
  }

  @Override
  public List<TableBeanBinding_SecuenciaReparto> buscarTBBSecuenciasRutaReparto(Session s,
      int numCorrRuta) {
    return s
        .createNamedQuery("TableBeanBinding_SecuenciaReparto.getListaSecuenciaReparto",
            TableBeanBinding_SecuenciaReparto.class)
        .setParameter("numCorrRuta", numCorrRuta).getResultList();
  }

  @Override
  public void realizarCambioTitularSuministro(Session s, TbSolicitudServicio tbSolicitudServicio,
      TbSuministro tbSuministro, TbCliente tbCliente, TbSuministroTitular tbSuministroTitular,
      TbSuministroTitular tbSuministroTitularOld, TbContratoSuministro contrato,
      TbContratoSuministroPendiente tbContratoSuministroPendiente, TbOficioRpta oficio,
      TbContratoSuministro contratoActual, TbSolicitudServicio tbSolicitudServicioCambioTitular)
      throws Exception {
    Transaction tx = s.beginTransaction();
    try {
      registrarTbCliente_ParaRS(s, tbCliente);
      if (tbSuministro.getTbClienteRucEstablecimiento() != null) {
        s.persist(tbSuministro.getTbClienteRucEstablecimiento());
      }
      s.persist(contrato);
      s.persist(contratoActual);
      s.merge(oficio);
      s.merge(tbSolicitudServicio);
      s.merge(tbSolicitudServicioCambioTitular);
      s.persist(tbSuministroTitular);
      s.merge(tbSuministroTitularOld);
      s.merge(tbSuministro);
      s.remove(tbContratoSuministroPendiente);
      tx.commit();
    } catch (Exception ex) {
      if (tx != null) {
        tx.rollback();
      }
      throw ex;
    }
  }

  @Override
  public List<med_TableBeanBinding_HistoricoConsumoPeriodo> obtenerHistoricoConsumoPorSuministro(
      Session s, Long numInscripcion) throws RuntimeException {
    return s
        .createNamedQuery(
            "med_TableBeanBinding_HistoricoConsumoPeriodo.consultarConsumosPorSuministro",
            med_TableBeanBinding_HistoricoConsumoPeriodo.class)
        .setParameter("numInscripcion", numInscripcion).getResultList();
  }

  @Override
  public TbAmbitoTarifarioCategoriaVolumenesAsignados getVoumenAsignadoSuministroPorCategoria(
      Session s, TbSuministro tbSuministro, TbCategoria tbCategoria) throws RuntimeException {

    // 1. Obtener el ambito distrito
    String hql1 = """
        FROM TbDistritoAmbitoTarifario d
        WHERE d.tbDistritoAmbitoTarifarioPK.idProvincia = :provincia
        AND d.tbDistritoAmbitoTarifarioPK.idDistrito = :distrito""";

    TbDistritoAmbitoTarifario ambitoDistrito = s.createQuery(hql1, TbDistritoAmbitoTarifario.class)
        .setParameter("provincia", tbSuministro.getIdProvincia())
        .setParameter("distrito", tbSuministro.getIdDistrito()).uniqueResult();

    // 2. Obtener la relación de categoría y ámbito
    String hql2 = """
        FROM TbAmbitoTarifarioCategoria a
        WHERE a.tbCategoria = :categoria
        AND a.tbAmbitoTarifario = :ambito
        AND a.habilitado = true""";

    TbAmbitoTarifarioCategoria ambitoCategoria =
        s.createQuery(hql2, TbAmbitoTarifarioCategoria.class).setParameter("categoria", tbCategoria)
            .setParameter("ambito", ambitoDistrito.getIdAmbitoTarifario()).uniqueResult();

    // 3. Obtener el volumen asignado
    String hql3 = """
        FROM TbAmbitoTarifarioCategoriaVolumenesAsignados v
        WHERE v.tbAmbitoTarifarioCategoria = :ambitoCategoria
        AND v.pmo = true AND v.habilitado = true""";

    return s.createQuery(hql3, TbAmbitoTarifarioCategoriaVolumenesAsignados.class)
        .setParameter("ambitoCategoria", ambitoCategoria).uniqueResult();
  }

  @Override
  public TbSuministroTitular buscarTbSuministroTitularDeSuministro(Session s, long numInscripcion)
      throws RuntimeException {
    return tbSuministroUsuarioFacadeLocal.buscarTbSuministroTitularDeSuministro(s, numInscripcion);
  }

  @Override
  public List<TbUnidadUso> buscarUnidadUsoPorNumInscripcion_DC(Session s, long num_inscripcion)
      throws RuntimeException {
    return tbUnidusoFacadeLocal.buscarUnidadUsoPorNumInscripcion_DC(s, num_inscripcion);
  }

  @Override
  public Long registrarSuministroReclamo(Session session, final long numInscripcion,
      final String idUsuario, final int idTipoFinalizacionReclamo, final long numDocumentoReclamo,
      final String idTipoDocumentoT, final String numDocumentoTitular) throws Exception {
    final Long[] numInscripcionNuevo = {null};
    session.doWork(cn -> {
      try (CallableStatement cs = cn.prepareCall("{ call f_duplicar_suministro(?,?,?,?,?,?,?) }")) {
        cs.setLong(1, numInscripcion);
        cs.setString(2, idUsuario);
        cs.setInt(3, idTipoFinalizacionReclamo);
        cs.setLong(4, numDocumentoReclamo);
        cs.setString(5, idTipoDocumentoT);
        cs.setString(6, numDocumentoTitular);
        cs.registerOutParameter(7, java.sql.Types.BIGINT);
        cs.execute();
        numInscripcionNuevo[0] = cs.getLong(7);
      }
    });
    return numInscripcionNuevo[0];
  }

  @Override
  public void actualizarIdCorrCategoriaSuministro(Session session, Long numInscripcion)
      throws RuntimeException {
    try {
      String sql = """
          update tb_suministro
          set id_corr_categoria = f_categoria_principal_suministro(:numInscripcion),
              desc_categoria = f_nombrecategoria(f_categoria_principal_suministro(:numInscripcion))
          where num_inscripcion = :numInscripcion""";

      NativeQuery<?> query = session.createNativeQuery(sql, Object.class);
      query.setParameter("numInscripcion", numInscripcion);
      query.executeUpdate();
    } catch (RuntimeException ex) {
      verlog.warn("actualizarIdCorrCategoriaSuministro --------> {}", ex.getMessage(), ex);
      throw ex;
    }
  }

  @Override
  public void registrarFichaCatastral(Session s, TbFichaCatastral tbFicha,
      TbFichaCatastralCliente tbFichaCliente, TbFichaCatastralPredio tbFichaPredio,
      TbFichaCatastralPredioDireccion tbFichaPredioDireccion,
      TbFichaCatastralSuministro tbFichaSuministro,
      List<TbFichaCatastralUnidadUso> listFichaUnidadUso, TbFichaCatastralMedidor tbFichaMedidor,
      TbFichaCatastralConexionAgua tbFichaConexionAgua,
      TbFichaCatastralConexionDesague tbFichaConexionDesague,
      TbFichaCatastralCroquis tbFichaCatastralCroquis) throws Exception, RuntimeException {

    s.persist(tbFicha);
    tbFichaCliente.setIdCorrFicha(tbFicha.getIdCorrFicha());
    tbFichaCliente.setTbFichaCatastral(tbFicha);
    s.persist(tbFichaCliente);

    tbFichaPredio.setIdCorrFicha(tbFicha.getIdCorrFicha());
    tbFichaPredio.setTbFichaCatastral(tbFicha);
    s.persist(tbFichaPredio);

    tbFichaPredioDireccion.setIdCorrFicha(tbFicha.getIdCorrFicha());
    tbFichaPredioDireccion.setTbFichaCatastral(tbFicha);
    s.persist(tbFichaPredioDireccion);

    if (tbFichaSuministro != null) {
      tbFichaSuministro.setIdCorrFicha(tbFicha.getIdCorrFicha());
      tbFichaSuministro.setTbFichaCatastral(tbFicha);
      s.persist(tbFichaSuministro);
    }

    for (TbFichaCatastralUnidadUso tfuu : listFichaUnidadUso) {
      tfuu.setTbFichaCatastral(tbFicha);
      s.persist(tfuu);
    }
    if (tbFichaMedidor != null) {
      tbFichaMedidor.setIdCorrFicha(tbFicha.getIdCorrFicha());
      tbFichaMedidor.setTbFichaCatastral(tbFicha);
      s.persist(tbFichaMedidor);
    }
    if (tbFichaConexionAgua != null) {
      tbFichaConexionAgua.setIdCorrFicha(tbFicha.getIdCorrFicha());
      tbFichaConexionAgua.setTbFichaCatastral(tbFicha);
      s.persist(tbFichaConexionAgua);
    }
    if (tbFichaConexionDesague != null) {
      tbFichaConexionDesague.setIdCorrFicha(tbFicha.getIdCorrFicha());
      tbFichaConexionDesague.setTbFichaCatastral(tbFicha);
      s.persist(tbFichaConexionDesague);
    }
    tbFichaCatastralCroquis.setTbFichaCatastral(tbFicha);
    s.persist(tbFichaCatastralCroquis);

  }

  @Override
  public BigDecimal montoPendienteConvenioEnReciboNoDisponible(Session sesion, Long numInscripcion)
      throws RuntimeException {
    BigDecimal monto;
    try {
      monto = sesion.createNativeQuery(
          "SELECT * FROM f_monto_pendiente_convenio_recibo_no_disponible(:numInscripcion)",
          BigDecimal.class).setParameter("numInscripcion", numInscripcion).uniqueResult();
    } catch (RuntimeException e) {
      verlog.warn("montoPendienteConvenioEnReciboNoDisponible-------->{}", e.getMessage());
      throw e;
    }
    return monto;
  }

  @Override
  public BigDecimal montoPendienteNoNegociable(Session sesion, Long numInscripcion)
      throws RuntimeException {
    try {
      String sql = "SELECT f_monto_no_negociable_pendiente(:numInscripcion)";
      return sesion.createNativeQuery(sql, BigDecimal.class)
          .setParameter("numInscripcion", numInscripcion).getSingleResult();
    } catch (RuntimeException e) {
      verlog.warn("montoPendienteNoNegociable--------> {}", e.getMessage(), e);
      throw e;
    }
  }

  @Override
  public void reemplazarTitularSuministro(Session s, TbSuministroTitular tbSuministroUsuarioBaja,
      TbSuministroTitular tbSuministroUsuarioAlta, TbSuministro tbSuministro) throws Exception {
    Transaction tx = null;
    
    try {
      tx = Ses.beginTransaction(s);
      
      // al usar metodo 'MERGE' toma bastaste tiempo, se cambio a query Nativo
      //s.merge(tbSuministro);
      //s.flush();
      
      String sql01 = """
      UPDATE TbSuministro 
      SET direccionTitularSuministro = :direccionTitularSuministro ,
      nombreTitularSuministro = :nombreTitularSuministro 
      WHERE numInscripcion = :numInscripcion""";
      
      MutationQuery mutation01 = s.createMutationQuery(sql01)
        .setParameter("numInscripcion", tbSuministro.getNumInscripcion())
        .setParameter("nombreTitularSuministro", tbSuministro.getNombreTitularSuministro())
        .setParameter("direccionTitularSuministro", tbSuministro.getDireccionTitularSuministro());
      
      int updatedCount01 = mutation01.executeUpdate();
      
      tbSuministroUsuarioAlta.setIdUsuarioRegistroAlta(servicioUsuario.getDniUsuario());
      s.persist(tbSuministroUsuarioAlta);
      s.flush();
      
      // al usar metodo 'MERGE' toma bastaste tiempo, se cambio a query Nativo
      //tbSuministroUsuarioBaja.setIdUsuarioRegistroBaja(servicioUsuario.getDniUsuario());
      //s.merge(tbSuministroUsuarioBaja);
      //s.flush();
      
      String sql02 = """
      UPDATE TbSuministroTitular 
      SET idUsuarioRegistroBaja = :idUsuarioRegistroBaja 
      WHERE idCorrDetalleSuministroUsuario = :idCorrDetalleSuministroUsuario""";
      
      MutationQuery mutation02 = s.createMutationQuery(sql02)
        .setParameter("idCorrDetalleSuministroUsuario", tbSuministroUsuarioBaja.getIdCorrDetalleSuministroUsuario())
        .setParameter("idUsuarioRegistroBaja", servicioUsuario.getDniUsuario());
      
      int updatedCount02 = mutation02.executeUpdate();

      // Actualizamos titular de Predio(para el suministro)
      String hql = """
          FROM TbPredioTitular
          WHERE numPredio = :numPredio
          AND habilitado = true""";

      TbPredioTitular tbPredioTitular = s.createQuery(hql, TbPredioTitular.class)
          .setParameter("numPredio", tbSuministro.getTbPredio().getNumPredio())
          .uniqueResult();
      
      if (tbPredioTitular != null) {// Existe PredioTitular
        tbPredioTitular.setIdTipoDocumentoT(
            tbSuministroUsuarioAlta.getTbCliente().getTbClientePK().getIdTipoDocumentoT());
        tbPredioTitular
            .setIdCliente(tbSuministroUsuarioAlta.getTbCliente().getTbClientePK().getIdCliente());
        tbPredioTitular.setIdProvincia(tbSuministroUsuarioAlta.getIdProvincia());
        tbPredioTitular.setIdDistrito(tbSuministroUsuarioAlta.getIdDistrito());
        tbPredioTitular.setFechaAlta(new Fecha().getDate());
        tbPredioTitular
            .setApellidoPaterno(tbSuministroUsuarioAlta.getTbCliente().getApellidoPaterno());
        tbPredioTitular
            .setApellidoMaterno(tbSuministroUsuarioAlta.getTbCliente().getApellidoMaterno());
        tbPredioTitular.setNombre(tbSuministroUsuarioAlta.getTbCliente().getNombreCliente());
        tbPredioTitular.setIdUsuarioRegistroAlta(servicioUsuario.getDniUsuario());
        s.merge(tbPredioTitular);
        s.flush();
      }
      
      // Actualizamos Unidad de uso Cliente
      String hqlUnidadesUso = """
          FROM TbUnidadUso
          WHERE tbSuministro = :suministro
          AND vigente = true""";

      List<TbUnidadUso> unidadesUso = s.createQuery(hqlUnidadesUso, TbUnidadUso.class)
          .setParameter("suministro", tbSuministro).getResultList();

      for (TbUnidadUso tbUnidadUso : unidadesUso) {

        String hqlTbUnidadUsoCliente = """
            FROM TbUnidadUsoCliente
            WHERE tbUnidadUso = :unidadUso
            AND habilitado = true""";

        TbUnidadUsoCliente tbUnidadUsoCliente =
            s.createQuery(hqlTbUnidadUsoCliente, TbUnidadUsoCliente.class)
                .setParameter("unidadUso", tbUnidadUso)
                .uniqueResult();
        
        if (tbUnidadUsoCliente.getTbCliente().getTbClientePK().getIdTipoDocumentoT()
            .equals(tbSuministroUsuarioBaja.getTbCliente().getTbClientePK().getIdTipoDocumentoT())
            && tbUnidadUsoCliente.getTbCliente().getTbClientePK().getIdCliente()
                .equals(tbSuministroUsuarioBaja.getTbCliente().getTbClientePK().getIdCliente())) {

          // Damos de baja
          tbUnidadUsoCliente.setFechaBaja(new Fecha().getDate());
          tbUnidadUsoCliente.setHabilitado(Boolean.FALSE);
          tbUnidadUsoCliente.setIdUsuarioRegistroBaja(servicioUsuario.getDniUsuario());
          s.merge(tbUnidadUsoCliente);
          s.flush();

          // Damos de alta
          TbUnidadUsoCliente tbUnidadUsoClienteNuevo = new TbUnidadUsoCliente();
          tbUnidadUsoClienteNuevo.setTbUnidadUso(tbUnidadUso);
          tbUnidadUsoClienteNuevo.setTbCliente(tbSuministroUsuarioAlta.getTbCliente());
          tbUnidadUsoClienteNuevo.setFechaAlta(new Fecha().getDate());
          tbUnidadUsoClienteNuevo.setHabilitado(Boolean.TRUE);
          tbUnidadUsoClienteNuevo.setIdUsuarioRegistroAlta(servicioUsuario.getDniUsuario());
          s.persist(tbUnidadUsoClienteNuevo);
          s.flush();
        }
      }
      
      tx.commit();
    } catch (Exception e) {
      verlog.warn("reemplazarTitularSuministro-------->" + e.getMessage());
      if (tx != null) {
        tx.rollback();
      }
      throw new ExceptionComercial("OCURRIO UN ERROR AL GUARDAR EL FORMULARIO");
    }
  }

  @Override
  public List<TbSuministroSubsidiado> suministrosSubsidiados() {
    Session s = null;
    List<TbSuministroSubsidiado> lista = null;
    try {
      s = Sesion.getSesionComercial();
      lista = s.createNamedQuery("TbSuministroSubsidiado.findAll", TbSuministroSubsidiado.class).list();
    } finally {
      Sesion.cerrarSession(s);
    }
    return lista;
  }

  @Override
  public BigDecimal montoInteresMoratorioCalculadoSuministro(Session sesion, Long numInscripcion)
      throws RuntimeException {
    BigDecimal monto = BigDecimal.ZERO;
    try {
      monto = (BigDecimal) sesion
          .createNativeQuery(
              "SELECT * FROM sp_fa_calculo_interes_moratorio_calculado_suministro(:numInscripcion)")
          .setParameter("numInscripcion", numInscripcion).uniqueResult();
    } catch (RuntimeException e) {
      verlog.warn("montoInteresMoratorioCalculadoSuministro-------->" + e.getMessage());
      throw e;
    }
    return monto;
  }

  @Override
  public BigDecimal montoInteresMoratorioIncluidoSuministro(Session sesion, Long numInscripcion)
      throws RuntimeException {
    BigDecimal monto = BigDecimal.ZERO;
    try {
      monto = sesion.createNativeQuery(
              "SELECT * FROM sp_fa_calculo_interes_moratorio_incluido_suministro(:numInscripcion)", BigDecimal.class)
          .setParameter("numInscripcion", numInscripcion)
          .uniqueResult();
    } catch (RuntimeException e) {
      verlog.warn("montoInteresMoratorioIncluidoSuministro-------->" + e.getMessage());
      throw e;
    }
    return monto;
  }

  @Override
  public String obtenerNombreTitularSuministro(Session sesion, long numInscripcion)
      throws Exception {
    String nombreTitularSuministro = null;
    try {
      List<TbSuministroTitular> listTSuministroTitular = sesion
          .createNamedQuery("TbSuministroTitular.findTitularSuministroHabilitadoBySuministro",
              TbSuministroTitular.class)
          .setParameter("numInscripcion", numInscripcion).setParameter("habilitado", Boolean.TRUE)
          .list();
      
      if (listTSuministroTitular == null && listTSuministroTitular.isEmpty()) {
        throw new ExceptionComercial("EL SUMINISTRO NO TIENE TITULAR HABILITADO");
      }
      for (TbSuministroTitular tbSuministroTitular : listTSuministroTitular) {
        if (tbSuministroTitular.getIdTipoResponsableT()
            .equals(Parametro.IdTipoResponsableT_PROPIETARIO.getVal())) {
          nombreTitularSuministro = tbSuministroTitular.getTbCliente().getNombreCompleto();
          break;
        }
      }
    } catch (Exception e) {
      verlog.warn("obtenerNombreTitularSuministro-------->" + e.getMessage());
      throw e;
    }
    return nombreTitularSuministro;
  }
}
