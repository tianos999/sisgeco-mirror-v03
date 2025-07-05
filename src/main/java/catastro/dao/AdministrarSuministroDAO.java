/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package catastro.dao;

import catastro.recurso.RespuestaRegistrarSuministro;
import comercial.dao.entity.TbClienteFacadeLocal;
import comercial.dao.entity.TbConexionAguaFacadeLocal;
import comercial.dao.entity.TbConexionDesagueFacadeLocal;
import comercial.dao.entity.TbContratoSuministroFacadeLocal;
import comercial.dao.entity.TbDocumentosEscaneadosFacadeLocal;
import comercial.dao.entity.TbPeriodoFacadeLocal;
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
import comercial.entity.TbDistritoPK;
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
import java.io.Serializable;
import java.math.BigDecimal;
import java.sql.CallableStatement;
import java.sql.Connection;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import javax.sql.DataSource;
import net.sf.json.JSONObject;
import org.hibernate.Criteria;
import org.hibernate.FetchMode;
import org.hibernate.Query;
import org.hibernate.SQLQuery;
import org.hibernate.Session;
import org.hibernate.Transaction;
import org.hibernate.criterion.Expression;
import org.hibernate.criterion.Restrictions;
import org.hibernate.jdbc.Work;
import org.hibernate.transform.Transformers;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.datasource.DataSourceTransactionManager;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetails;
import pojo.Suministro;
import pojo.TablaTemporal;
import pojo.TableBeanBinding_BuscarPredioPorNumInscripcion;
import pojo.TableBeanBinding_Cliente;
import pojo.TableBeanBinding_ClienteDireccion;
import pojo.TableBeanBinding_ConexionAgua;
import pojo.TableBeanBinding_ConexionDesague;
import pojo.TableBeanBinding_SecuenciaReparto;
import pojo.TableBeanBinding_SuministroDireccion;
import pojo.TableBeanBinding_SuministroTitular;
import pojo.ca_Suministros_Secuenciar_x_Grupo;
import pojo.ca_TableBeanBinding_Suministros_Hijos;
import pojo.ca_TableBeanBinding_Suministros_x_CodCastastral;
import pojo.ca_TableBeanBinding_UnidadUso_Suministro;
import pojo.ca_TableBinding_SuministroPorPredio;
import pojo.mac_TableBeanBinding_ComportamientoComercial_Inicial;
import pojo.mac_TableBeanBinding_Cuenta_Corriente_Inicial;
import pojo.med_TableBeanBinding_HistoricoConsumoPeriodo;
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
public class AdministrarSuministroDAO implements AdministrarSuministroDAOLocal {

    @Autowired
    private ServicioUsuario servicioUsuario;
    private TbConexionAguaFacadeLocal tbConexionAguaFacadeLocal;
    private TbConexionDesagueFacadeLocal tbConexionDesagueFacadeLocal;
    private TbSuministroFacadeLocal tbSuministroFacadeLocal;
    private TbSuministroUsuarioFacadeLocal tbSuministroUsuarioFacadeLocal;
    private TbUnidusoFacadeLocal tbUnidusoFacadeLocal;
    private TbDocumentosEscaneadosFacadeLocal tbDocumentosEscaneadosFacadeLocal;
    private TbClienteFacadeLocal tbClienteFacadeLocal;
    private TbUnidadUsoClienteFacadeLocal tbUnidadUsoClienteFacadeLocal;
    private TbRutaRepartoFacadeLocal tbRutaRepartoFacadeLocal;
    private TbSecuenciaRepartoFacadeLocal tbSecuenciaRepartoFacadeLocal;
    private TbContratoSuministroFacadeLocal tbContratoSuministroFacadeLocal;
    private DataSource dsComercial;
    private DataSourceTransactionManager traComercial;
    private static Logger verlog = LoggerFactory.getLogger(AdministrarSuministroDAO.class);
    @Autowired
    private TbPeriodoFacadeLocal tbPeriodoFacadeLocal;

    //*****************************************************************************************
    public void setTbRutaRepartoFacadeLocal(TbRutaRepartoFacadeLocal tbRutaRepartoFacadeLocal) {
        this.tbRutaRepartoFacadeLocal = tbRutaRepartoFacadeLocal;
    }

    public void setDsComercial(DataSource dsComercial) {
        this.dsComercial = dsComercial;
    }

    public void setTbSecuenciaRepartoFacadeLocal(TbSecuenciaRepartoFacadeLocal tbSecuenciaRepartoFacadeLocal) {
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

    @Override/*Aqui*/
    public String guardarSuministro(Session sesion, TbSuministro tbSuministro, TbConexionAgua tbConexionAgua, TbConexionDesague tbConexionDesague, List<TO_TableBeanBinding_UnidadUso> listaTOUnidadUso, TbSuministroTitular tbSuministroUsuario, TbSolicitudServicio tbSolicitudServicio, TbPredio tbPredio) throws Exception {
        JSONObject objRespuesta = new JSONObject();
        Transaction transaccion = null;
        try {
            transaccion = sesion.beginTransaction();
            transaccion.begin();
            if (tbSuministroUsuario != null) {
                Query qx = sesion.createSQLQuery("select  count(*)  from tb_cliente as o where o.id_tipo_documento_t=? and o.id_cliente=?").setString(0, tbSuministroUsuario.getTbCliente().getTbClientePK().getIdTipoDocumentoT()).setString(1, tbSuministroUsuario.getTbCliente().getTbClientePK().getIdCliente());
                int num_clien = Integer.parseInt(qx.uniqueResult().toString());
                if (num_clien < 1) {
                    sesion.save(tbSuministroUsuario.getTbCliente().getTbClienteDireccion());
                    TbCliente tbCliente = tbSuministroUsuario.getTbCliente();
                    Long idCorrCliente = Long.parseLong(sesion.createSQLQuery("SELECT nextval('tb_cliente_id_corr_cliente_seq')").uniqueResult().toString());
                    tbCliente.setFechaRegistro(new Fecha().getDate());
                    tbCliente.setIdUsuarioRegistro(servicioUsuario.getUsuario().getIdUsuario());
                    tbCliente.setNombreUsuarioRegistro(servicioUsuario.getUsuario().getNombreCalculado());
                    tbCliente.setIdCorrCliente(idCorrCliente);
                    sesion.save(tbCliente);
                }
//                else {
//                    sesion.saveOrUpdate(tbSuministroUsuario.getTbCliente().getTbClienteDireccion());
//                    sesion.update(tbSuministroUsuario.getTbCliente());
//                }
                sesion.flush();
            }
            if (tbSuministro.getTbClienteRucEstablecimiento() != null) {
                sesion.save(tbSuministro.getTbClienteRucEstablecimiento());
                sesion.flush();
            }
            tbSuministro.setVolumenPromUlt(-1);
            tbSuministro.setIdTipoVolumenPromedioT(Parametro.idTipoVolumen_AUTOMATICO.getVal());
            tbSuministro.setVolumenPendiente(0);
            tbSuministro.setSaldoPendiente(Double.valueOf(0));
            tbSuministro.setFlagVentaAguaCredito(Boolean.FALSE);
            //agregamos datos de usuario que registra suministro
            tbSuministro.setIdUsuarioRegistro(servicioUsuario.getUsuario().getIdUsuario());
            tbSuministro.setNombreUsuarioRegistro(servicioUsuario.getUsuario().getNombreCalculado());
            sesion.save(tbSuministro);
            sesion.flush();

            if (tbPredio != null) {
                sesion.update(tbPredio);
                sesion.flush();
            }
            if (tbConexionAgua != null) {
                tbConexionAgua.setNumInscripcion(tbSuministro.getNumInscripcion());
                tbConexionAgua.setTbSuministro(tbSuministro);
                sesion.persist(tbConexionAgua);
                sesion.flush();

            }
            if (tbConexionDesague != null) {
                tbConexionDesague.setNumInscripcion(tbSuministro.getNumInscripcion());
                tbConexionDesague.setTbSuministro(tbSuministro);
                sesion.persist(tbConexionDesague);
                sesion.flush();

            }

            if (tbSuministroUsuario != null) {
                tbSuministroUsuario.setIdTipoResponsableT(tbSuministroUsuario.getIdTipoResponsableT());
                tbSuministroUsuario.setHabilitado(tbSuministroUsuario.getHabilitado());
                tbSuministroUsuario.setFechaAlta(tbSuministroUsuario.getFechaAlta());
                tbSuministroUsuario.setTbSuministro(tbSuministro);
                tbSuministroUsuario.setIdUsuarioRegistroAlta(servicioUsuario.getDniUsuario());
                sesion.persist(tbSuministroUsuario);
                sesion.flush();
            }
            boolean isConsumoMedido = false;
            if (listaTOUnidadUso != null) {
                if (listaTOUnidadUso.size() > 0) {
                    for (int i = 0; i < listaTOUnidadUso.size(); i++) {
                        TO_TableBeanBinding_UnidadUso toTemp = listaTOUnidadUso.get(i);
                        TbUnidadUso tbUnidadUso = toTemp.getTbUnidadUso();
                        tbUnidadUso.setIdProvincia(tbSuministro.getIdProvincia());
                        tbUnidadUso.setIdDistrito(tbSuministro.getIdDistrito());
                        tbUnidadUso.setTbSuministro(tbSuministro);
//                        tbUnidadUso.setTbSubcategoria(tbUnidadUso.getTbSubcategoria());
                        tbUnidadUso.setNumHabitantes(tbUnidadUso.getNumHabitantes());
                        tbUnidadUso.setProrrateo(tbUnidadUso.getProrrateo());
                        tbUnidadUso.setIdCiiuT(tbUnidadUso.getIdCiiuT());
                        if (tbUnidadUso.getIdTipoConsumoT().equals("1")) {
                            isConsumoMedido = true;
                        }
                        tbUnidadUso.setIdTipoConsumoT(tbUnidadUso.getIdTipoConsumoT());
                        tbUnidadUso.setVigente(tbUnidadUso.getVigente());

                        sesion.save(tbUnidadUso);

                        TbUnidadUsoCliente toClienteUU = toTemp.getTbUnidadUsoCliente();
                        toClienteUU.setTbUnidadUso(tbUnidadUso);

                        Query qx = sesion.createSQLQuery("select  count(*)  from tb_cliente as o where o.id_tipo_documento_t=? and o.id_cliente=?").setString(0, toClienteUU.getTbCliente().getTbClientePK().getIdTipoDocumentoT()).setString(1, toClienteUU.getTbCliente().getTbClientePK().getIdCliente());
                        int num_clien = Integer.parseInt(qx.uniqueResult().toString());
                        if (num_clien < 1) {
                            sesion.save(toClienteUU.getTbCliente().getTbClienteDireccion());
                            sesion.save(toClienteUU.getTbCliente());
                        }
                        sesion.save(toClienteUU);

                        sesion.flush();
                        sesion.clear();
                    }

                }
            }
            //Despues de guardar las unidades de uso, actualizamos la categoria principal de suministro
            actualizarIdCorrCategoriaSuministro(sesion, tbSuministro.getNumInscripcion());
            
            String numSolicitud = "";
            if (tbSolicitudServicio != null) {
                sesion.persist(tbSolicitudServicio);
                numSolicitud = String.valueOf(tbSolicitudServicio.getNumSolicitud());
                sesion.flush();
                TbCliente tbCliente = tbSuministroUsuario.getTbCliente();
                TbClienteDireccion tbClienteDireccion = tbCliente.getTbClienteDireccion();
                TbSolicitudDatosComplementarios sdc = new TbSolicitudDatosComplementarios();
                sdc.setTbSolicitudDatosComplementariosPK(new TbSolicitudDatosComplementariosPK(tbSolicitudServicio.getNumSolicitud(), "1"));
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
                sesion.persist(sdc);
                sesion.flush();
                TbSolicitudServiciosSolicitados tbSolicitudServiciosSolicitados = new TbSolicitudServiciosSolicitados();//11: SERVICIO INSTALACION DE MEDIDOR
                tbSolicitudServiciosSolicitados.setTbSolicitudServiciosSolicitadosPK(new TbSolicitudServiciosSolicitadosPK(tbSolicitudServicio.getNumSolicitud(), Parametro.SERVICIO_InstalacionMedidor.getInt()));
                tbSolicitudServiciosSolicitados.setPrecio(BigDecimal.ZERO);
                tbSolicitudServiciosSolicitados.setCantidad(1);
                sesion.persist(tbSolicitudServiciosSolicitados);
                sesion.flush();
                TbSeguimientoSolicitudServicio tbSeguimientoSolicitudServicio = new TbSeguimientoSolicitudServicio();
                tbSeguimientoSolicitudServicio.setFechaSeguimiento(new Fecha().getDate());
                tbSeguimientoSolicitudServicio.setFechaTareaRealizada(new Fecha().getDate());
                tbSeguimientoSolicitudServicio.setIdAreaActualT(tbSolicitudServicio.getIdAreaInicialT());
                tbSeguimientoSolicitudServicio.setIdAreaSiguienteT(Parametro.IdArea_MEDICION.getVal());
                tbSeguimientoSolicitudServicio.setIdUsuario(tbSolicitudServicio.getIdUsuario());
                if (isConsumoMedido) {
                    tbSeguimientoSolicitudServicio.setTareaAreaActual("REGISTRO DE SUMINISTRO CON TIPO DE CONSUMO MEDIDO EN UNIDAD DE USO");
                } else {
                    tbSeguimientoSolicitudServicio.setTareaAreaActual("REGISTRO DE SUMINISTRO CON PMO");
                }
                tbSeguimientoSolicitudServicio.setTareaAreaSiguiente("INSTALACION DE MEDIDOR");
                tbSeguimientoSolicitudServicio.setTbSolicitudServicio(tbSolicitudServicio);
                sesion.persist(tbSeguimientoSolicitudServicio);
                sesion.flush();
                tbSolicitudServicio.setNumSeguimientoUlt(tbSeguimientoSolicitudServicio.getNumSeguimiento());
                sesion.update(tbSolicitudServicio);
                sesion.flush();
            }
            int idProvincia = tbSuministro.getIdProvincia();
            int idDistrito = tbSuministro.getIdDistrito();

            TbHistoricoCodigoCatastral tbHistoricoCodigoCatastral;
            tbHistoricoCodigoCatastral = new TbHistoricoCodigoCatastral();
            tbHistoricoCodigoCatastral.setTbPredio(tbSuministro.getTbPredio());
            tbHistoricoCodigoCatastral.setIdProvincia(idProvincia);
            tbHistoricoCodigoCatastral.setIdDistrito(idDistrito);
            tbHistoricoCodigoCatastral.setIdSectorComercial(tbHistoricoCodigoCatastral.getIdSectorComercial());
            tbHistoricoCodigoCatastral.setIdManzana(tbHistoricoCodigoCatastral.getIdManzana());
            tbHistoricoCodigoCatastral.setLote(tbHistoricoCodigoCatastral.getLote());
            tbHistoricoCodigoCatastral.setSublote(tbHistoricoCodigoCatastral.getSublote());
            tbHistoricoCodigoCatastral.setCodCatastralAnterior("Nuevo ");
            String generarCodigoCatastral = Funciones.generarCodigoCatastral(tbSuministro.getIdProvincia(), tbSuministro.getIdDistrito(), tbSuministro.getIdSector(), tbSuministro.getIdManzana(), tbSuministro.getLote(), tbSuministro.getSublote());
            tbHistoricoCodigoCatastral.setCodCatastralNuevo(generarCodigoCatastral);
            sesion.persist(tbHistoricoCodigoCatastral);

            sesion.flush();

            //--------------------COMPORTAMIENTO y CUENTA CORRIENTE-----------------------------
            TbCuentaCorriente cuentaCorriente = new TbCuentaCorriente();
            cuentaCorriente.setNumInscripcion(tbSuministro.getNumInscripcion());
            cuentaCorriente.setMontoNegociable(BigDecimal.ZERO);
            cuentaCorriente.setTbSuministro(tbSuministro);
            sesion.save(cuentaCorriente);
            sesion.flush();

            registrarComportamientoComercial_CuentaCorriente_Inicial(sesion, tbSuministro.getNumInscripcion());

            sesion.flush();
            sesion.clear();
            transaccion.commit();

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
            if (transaccion != null) {
                transaccion.rollback();
            }
            throw e;
        }
        return objRespuesta.toString();
    }

    private void registrarTbCliente_ParaRS(Session sesion, TbCliente tbCliente) {
        TbClientePK tbClientePK = tbCliente.getTbClientePK();
        TbClienteDireccion tbClienteDireccion = tbCliente.getTbClienteDireccion();
        Query qx = sesion.createSQLQuery("select  count(*)  from tb_cliente as o where o.id_tipo_documento_t=? and o.id_cliente=?").setString(0, tbClientePK.getIdTipoDocumentoT()).setString(1, tbClientePK.getIdCliente());
        int num_clien = Integer.parseInt(qx.uniqueResult().toString());
        if (num_clien < 1) {
            Long idCorrCliente = Long.parseLong(sesion.createSQLQuery("SELECT nextval('tb_cliente_id_corr_cliente_seq')").uniqueResult().toString());
            if (tbClienteDireccion != null) {
                sesion.save(tbClienteDireccion);
            }
            tbCliente.setIdCorrCliente(idCorrCliente);
            sesion.save(tbCliente);
//            sesion.flush();
        }
    }

    //Esta funcion no es usada 09-08-2016
    @Override
    public RespuestaRegistrarSuministro registrarSuministro(Session sesion, TbSuministro tbSuministro, TbConexionAgua tbConexionAgua, TbConexionDesague tbConexionDesague, List<TbUnidadUso> listaTbUnidadUsos, List<TbUnidadUsoCliente> listaTbUnidadUsoClientes, TbSuministroTitular tbSuministroTitular, TbSolicitudServicio tbSolicitudServicio, TbPredio tbPredio) throws RuntimeException {
        RespuestaRegistrarSuministro registrarSuministro = null;
        Transaction transaccion = null;
        try {
            transaccion = sesion.beginTransaction();
            transaccion.begin();

            TbCliente tbCliente = tbSuministroTitular.getTbCliente();
            registrarTbCliente_ParaRS(sesion, tbCliente);

            if (tbSuministro.getTbClienteRucEstablecimiento() != null) {
                sesion.save(tbSuministro.getTbClienteRucEstablecimiento());
                sesion.flush();
            }
            //agregamos datos de usuario que registra suministro
            tbSuministro.setIdUsuarioRegistro(servicioUsuario.getUsuario().getIdUsuario());
            tbSuministro.setNombreUsuarioRegistro(servicioUsuario.getUsuario().getNombreCalculado());
            sesion.save(tbSuministro);
            sesion.flush();

            if (tbConexionAgua != null) {
                tbConexionAgua.setNumInscripcion(tbSuministro.getNumInscripcion());
                tbConexionAgua.setTbSuministro(tbSuministro);
                sesion.persist(tbConexionAgua);
                sesion.flush();
            }

            if (tbConexionDesague != null) {
                tbConexionDesague.setNumInscripcion(tbSuministro.getNumInscripcion());
                tbConexionDesague.setTbSuministro(tbSuministro);
                sesion.persist(tbConexionDesague);
                sesion.flush();
            }

            if (tbSuministroTitular != null) {
                sesion.persist(tbSuministroTitular);
                sesion.flush();
            }

            boolean isConsumoMedido = false;

            if (listaTbUnidadUsos != null) {
                for (int i = 0; i < listaTbUnidadUsos.size(); i++) {
                    TbUnidadUso tbUnidadUso = listaTbUnidadUsos.get(i);
                    tbUnidadUso.setTbSuministro(tbSuministro);
                    if (Parametro.IdTipoConsumo_MEDIDO.compare(tbUnidadUso.getIdTipoConsumoT())) {
                        isConsumoMedido = true;
                    }
                    sesion.save(tbUnidadUso);
                    TbUnidadUsoCliente tbUnidadUsoCliente = listaTbUnidadUsoClientes.get(i);
                    tbUnidadUsoCliente.setTbUnidadUso(tbUnidadUso);
                    TbCliente tbClienteUU = tbUnidadUsoCliente.getTbCliente();
                    registrarTbCliente_ParaRS(sesion, tbClienteUU);
                    sesion.save(tbUnidadUsoCliente);
                    sesion.flush();
                }
            }

            Long numSolicitud = null;
            if (tbSolicitudServicio != null) {
                sesion.persist(tbSolicitudServicio);
                numSolicitud = tbSolicitudServicio.getNumSolicitud();
                sesion.flush();

                TbCliente tbClienteST = tbSuministroTitular.getTbCliente();
                TbSolicitudDatosComplementarios sdc = obtenerTbSolicitudDatosComplementarios_DeSolicitudDeSuministro(tbSolicitudServicio, tbClienteST);
                sesion.persist(sdc);
                sesion.flush();

                TbSolicitudServiciosSolicitados tbSolicitudServiciosSolicitados = new TbSolicitudServiciosSolicitados();//11: SERVICIO INSTALACION DE MEDIDOR
                tbSolicitudServiciosSolicitados.setTbSolicitudServiciosSolicitadosPK(new TbSolicitudServiciosSolicitadosPK(tbSolicitudServicio.getNumSolicitud(), Parametro.SERVICIO_InstalacionMedidor.getInt()));
                tbSolicitudServiciosSolicitados.setPrecio(BigDecimal.ZERO);
                sesion.persist(tbSolicitudServiciosSolicitados);
                sesion.flush();

                TbSeguimientoSolicitudServicio tbSeguimientoSolicitudServicio = obtenerTbSeguimientoSolicitudServicio_ParaDerivar(tbSolicitudServicio, isConsumoMedido);
                sesion.persist(tbSeguimientoSolicitudServicio);
                sesion.flush();

                tbSolicitudServicio.setNumSeguimientoUlt(tbSeguimientoSolicitudServicio.getNumSeguimiento());
                tbSolicitudServicio.setIdEstadoAtencionT(Parametro.IdEstadoAtencionSolicitudT_ATENDIDO.getVal());
                sesion.update(tbSolicitudServicio);
                sesion.flush();
            }

            if (tbPredio != null) {
                sesion.update(tbPredio);
                sesion.flush();
                TbHistoricoCodigoCatastral tbHistoricoCodigoCatastral = obtenerTbHistoricoCodigoCatastral(tbPredio);
                sesion.persist(tbHistoricoCodigoCatastral);
                sesion.flush();
            }

            sesion.flush();
            sesion.clear();
            transaccion.commit();
            registrarSuministro = new RespuestaRegistrarSuministro();
            registrarSuministro.setMensaje("Se guard&oacute; suministro correctamente");
            registrarSuministro.setNumInscripcion(tbSuministro.getNumInscripcion());
            registrarSuministro.setNumSolicitud(numSolicitud);
        } catch (RuntimeException e) {
            verlog.warn("AdministrarSuministroDAO-------->" + e.getMessage(), e);
            if (transaccion != null) {
                transaccion.rollback();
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
        String codigoCatastral = Funciones.generarCodigoCatastral(idProvincia, idDistrito, idSectorComercial, idManzana, lote, sublote);
        tbHistoricoCodigoCatastral.setCodCatastralNuevo(codigoCatastral);
        return tbHistoricoCodigoCatastral;
    }

    private TbSeguimientoSolicitudServicio obtenerTbSeguimientoSolicitudServicio_ParaDerivar(TbSolicitudServicio tbSolicitudServicio, boolean isConsumoMedido) {
        TbSeguimientoSolicitudServicio tbSeguimientoSolicitudServicio = new TbSeguimientoSolicitudServicio();
        tbSeguimientoSolicitudServicio.setFechaSeguimiento(new Fecha().getDate());
        tbSeguimientoSolicitudServicio.setFechaTareaRealizada(new Fecha().getDate());
        tbSeguimientoSolicitudServicio.setIdAreaActualT(tbSolicitudServicio.getIdAreaInicialT());
        tbSeguimientoSolicitudServicio.setIdAreaSiguienteT(Parametro.IdArea_MEDICION.getVal());
        tbSeguimientoSolicitudServicio.setIdUsuario(tbSolicitudServicio.getIdUsuario());
        if (isConsumoMedido) {
            tbSeguimientoSolicitudServicio.setTareaAreaActual("REGISTRO DE SUMINISTRO CON TIPO DE CONSUMO MEDIDO EN UNIDAD DE USO");
        } else {
            tbSeguimientoSolicitudServicio.setTareaAreaActual("REGISTRO DE SUMINISTRO CON PMO");
        }
        tbSeguimientoSolicitudServicio.setTareaAreaSiguiente("INSTALACION DE MEDIDOR");
        tbSeguimientoSolicitudServicio.setTbSolicitudServicio(tbSolicitudServicio);
        return tbSeguimientoSolicitudServicio;
    }

    private TbSolicitudDatosComplementarios obtenerTbSolicitudDatosComplementarios_DeSolicitudDeSuministro(TbSolicitudServicio tbSolicitudServicio, TbCliente tbClienteST) {
        TbSolicitudDatosComplementarios sdc = new TbSolicitudDatosComplementarios();
        TbClientePK tbClientePK = tbClienteST.getTbClientePK();
        TbClienteDireccion tbClienteDireccion = tbClienteST.getTbClienteDireccion();
        sdc.setTbSolicitudDatosComplementariosPK(new TbSolicitudDatosComplementariosPK(tbSolicitudServicio.getNumSolicitud(), Parametro.IdTipoComplementoSolicitudT_SOLICITANTE.getVal()));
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
    public String ActualizarAllSuministro(Session sesion, TbSuministro tbSumini, TbConexionAgua tbConexionAgua, TbConexionDesague tbConexionDesague, List<TO_TableBeanBinding_UnidadUso> lista_tbUnidadUso, TbSuministroTitular lista_tbSuministroUsuario, String cod_catastral_antig) throws Exception {
        String mensaje;
        Transaction transaccion = null;
        try {
            transaccion = sesion.beginTransaction();
            transaccion.begin();
            if (tbConexionAgua != null) {
                tbConexionAgua.setNumInscripcion(tbSumini.getNumInscripcion());
                tbConexionAgua.setTbSuministro(tbSumini);
                sesion.saveOrUpdate(tbConexionAgua);
            }
            if (tbConexionDesague != null) {
                tbConexionDesague.setNumInscripcion(tbSumini.getNumInscripcion());
                tbConexionDesague.setTbSuministro(tbSumini);
                sesion.saveOrUpdate(tbConexionDesague);
            }
////            if (lista_tbSuministroUsuario.size() > 0) {
////                for (int i = 0; i < lista_tbSuministroUsuario.size(); i++) {
////                    TbSuministroTitular temp = lista_tbSuministroUsuario.get(i);
////                    temp.setTbSuministro(tbSumini);
////                    sesion.saveOrUpdate(temp);//ya que tb_suministro_usuario es un tabla historica
////                }
////                
////            }
            /* if(lista_tbUnidadUso.size()>0){
             for(int i=0;i<lista_tbUnidadUso.size();i++){
             TbUnidadUso temp = lista_tbUnidadUso.get(i);
             temp.getTbUnidadUsoPK().setNumInscripcion(tbSumini.getNumInscripcion());
             temp.setTbSuministro(tbSumini);
             sesion.saveOrUpdate(temp);
             }
            
             }*/

            tbSumini.setTbConexionAgua(tbConexionAgua);
            tbSumini.setTbConexionDesague(tbConexionDesague);
//            tbSumini.setTbSuministroTitularCollection(lista_tbSuministroUsuario);
            //  tbSumini.setTbUnidadUsoCollection(lista_tbUnidadUso);
            sesion.update(tbSumini);
            sesion.flush();

            String cod_catastral_nuevo = Funciones.generarCodigoCatastral(tbSumini.getIdProvincia(), tbSumini.getIdDistrito(), tbSumini.getIdSector(), tbSumini.getIdManzana(), tbSumini.getLote(), tbSumini.getSublote());
            if (!cod_catastral_antig.equals(cod_catastral_nuevo)) {
                TbHistoricoCodigoCatastral tbHistoricoCodigoCatastral;
                tbHistoricoCodigoCatastral = new TbHistoricoCodigoCatastral();
                tbHistoricoCodigoCatastral.setIdProvincia(tbSumini.getIdProvincia());
                tbHistoricoCodigoCatastral.setIdDistrito(tbSumini.getIdDistrito());
                //tbHistoricoCodigoCatastral.setTbSuministro(tbSumini);

                tbHistoricoCodigoCatastral.setCodCatastralNuevo(cod_catastral_nuevo);
                tbHistoricoCodigoCatastral.setCodCatastralAnterior(cod_catastral_antig);
                sesion.persist(tbHistoricoCodigoCatastral);

            }

            sesion.flush();

            transaccion.commit();

            mensaje = "Se actualiz&oacute; suministro correctamente";

        } catch (Exception e) {
            verlog.warn("AdministrarSuministroDAO-------->" + e.getMessage());
            mensaje = "Error al Actualizar Suministro:\t" + e.getMessage();
            if (transaccion != null) {
                transaccion.rollback();
            }

            throw e;
        }
        return mensaje;

    }

    @Override
    public List<ca_TableBeanBinding_Suministros_Hijos> buscarSuministrosHijos(Session sesion, long num_inscrip_padre) throws RuntimeException {
        List<ca_TableBeanBinding_Suministros_Hijos> lista = new ArrayList<ca_TableBeanBinding_Suministros_Hijos>();
        Query consulta = sesion.getNamedQuery("ca_TableBeanBinding_Suministros_Hijos.getSuministros_Hijos").setLong(0, num_inscrip_padre);
        if (consulta.list() != null) {
            lista = consulta.list();
        }
        return lista;

    }

    @Override
    public TbCliente buscarCliente_UnidadUso(Session sesion, Long numUnidad) throws Exception {
        TbCliente cliente = null;
        try {

            Query consulta = sesion.createSQLQuery("select cast(id_tipo_documento_t||'-'||id_Cliente||'-' as varchar) from tb_unidad_uso_cliente as uuc where uuc.num_unidad_uso=? and habilitado=true ").setLong(0, numUnidad);
            if (consulta.uniqueResult() != null) {
                String id_cliente = consulta.uniqueResult().toString();
                String id_tipo_doc = id_cliente.split("-")[0];
                String id_cli = id_cliente.split("-")[1];
                TbClientePK pk = new TbClientePK(id_tipo_doc, id_cli);
                cliente = (TbCliente) sesion.get(TbCliente.class, (Serializable) pk);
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
    public void actualizarSuministroUsuario(Session s, TbSuministroTitular tbSuministroUsuario) throws Exception {
        this.tbSuministroUsuarioFacadeLocal.edit(s, tbSuministroUsuario);
    }

    @Override
    public TbSuministro buscarSuministro_E(Session sesion, Long numInscripcion) throws RuntimeException {
        TbSuministro tbSuministro = null;

        tbSuministro = (TbSuministro) sesion.createCriteria(TbSuministro.class).
                setFetchMode("tbPredio", FetchMode.JOIN).
                setFetchMode("tbGrupo", FetchMode.JOIN).
                setFetchMode("tbCiclo", FetchMode.JOIN).
                setFetchMode("tbClienteRucEstablecimiento", FetchMode.JOIN).
                add(Expression.eq("numInscripcion", numInscripcion)).uniqueResult();
        return tbSuministro;

    }

    @Override
    public TbSuministro buscarSuministro_L(Session sesion, Long numInscripcion) throws RuntimeException {
        TbSuministro tbSuministro = null;
        try {//Join TbPredio para usar direccion
            tbSuministro = (TbSuministro) sesion.createCriteria(TbSuministro.class).
                    setFetchMode("tbPredio", FetchMode.JOIN).
                    setFetchMode("tbSuministroTitularCollection", FetchMode.JOIN).
                    add(Expression.eq("numInscripcion", numInscripcion)).uniqueResult();
        } catch (RuntimeException e) {
            verlog.warn("AdministrarSuministroDAO-------->" + e.getMessage());
            tbSuministro = null;
            throw e;
        }
        return tbSuministro;
    }

    @Override
    public TbSuministro buscarSuministro(Session sesion, Long numInscripcion) throws RuntimeException {
        TbSuministro tbSuministro = null;
        try {
            tbSuministro = (TbSuministro) sesion.createCriteria(TbSuministro.class).add(Expression.eq("numInscripcion", numInscripcion)).uniqueResult();
        } catch (RuntimeException e) {
            verlog.warn("AdministrarSuministroDAO-------->" + e.getMessage());
            tbSuministro = null;
            throw e;
        }
        return tbSuministro;
    }

    @Override
    public TbSuministroTitular buscarSuministroUsuario(Session s, Integer numAuto) throws Exception {
        return this.tbSuministroUsuarioFacadeLocal.find(s, numAuto);
    }

    @Override
    public TbUnidadUso buscarUnidadUso(Session sesion, Long numUnidad) throws RuntimeException {
        TbUnidadUso unidadUso = null;
        try {
            unidadUso = (TbUnidadUso) sesion.createCriteria(TbUnidadUso.class).add(Restrictions.idEq(numUnidad)).uniqueResult();
        } catch (RuntimeException e) {
            verlog.warn("AdministrarSuministroDAO-------->" + e.getMessage());
            throw e;
        }
        return unidadUso;
    }

    @Override
    public TbUnidadUsoCliente buscarClienteUnidadUso(Session sesion, Long numUnidad) throws RuntimeException {
        TbUnidadUsoCliente unidadUsoCliente = null;
        try {
            unidadUsoCliente = (TbUnidadUsoCliente) sesion.createCriteria(TbUnidadUsoCliente.class).add(Restrictions.eq("tbUnidadUso.numUnidadUso", numUnidad)).add(Restrictions.eq("habilitado", true)).uniqueResult();
        } catch (RuntimeException e) {
            verlog.warn("AdministrarSuministroDAO-------->" + e.getMessage());
            throw e;
        }
        return unidadUsoCliente;
    }

    @Override
    public TbUnidadUsoNombreComercial buscarUnidadUsoNombreComercial(Session sesion, Long numUnidad) {
        TbUnidadUsoNombreComercial unidadUsoNombreComercial = null;
        try {
            unidadUsoNombreComercial = (TbUnidadUsoNombreComercial) sesion.createCriteria(TbUnidadUsoNombreComercial.class).add(Restrictions.eq("tbUnidadUso.numUnidadUso", numUnidad)).add(Restrictions.eq("habilitado", true)).uniqueResult();
        } catch (RuntimeException e) {
            verlog.warn("AdministrarSuministroDAO-------->" + e.getMessage());
            throw e;
        }
        return unidadUsoNombreComercial;
    }

    @Override
    public List<TbUnidadUso> buscarUnidadUsoPorSuministro(Session s, Long numInscripcion) throws RuntimeException {
        List<TbUnidadUso> lista = null;
        Criteria consulta = s.createCriteria(TbUnidadUso.class).add(Expression.eq("tbSuministro.numInscripcion", numInscripcion));
        if (consulta.list() != null) {
            lista = consulta.list();
        }
        return lista;
    }

    @Override
    public List<TbUnidadUso> buscarUnidadUsobyNumInscri(Session s, Long numInscripcion) throws Exception {
        return this.tbUnidusoFacadeLocal.findUnidUsobyNumInscri(s, numInscripcion);
    }

    @Override
    public List<TbSuministroTitular> findSumiTitularByNumInscripcion(Session s, Long numInscripcion) throws RuntimeException {
        List<TbSuministroTitular> lista = null;

        lista = this.tbSuministroUsuarioFacadeLocal.findSumiTitularByNumInscripcion(s, numInscripcion);

        return lista;

    }

    @Override
    public TbUnidadUso findUnidUsobyNumInscriAndNumUnidad(Session s, Long numInscrip, Long numUnidad) throws Exception {
        return this.tbUnidusoFacadeLocal.findUnidUsobyNumInscriAndNumUnidad(s, numInscrip, numUnidad);
    }

    @Override
    public void guardarOrUpdate(Session sesion, TbUnidadUso tbUniduso, TbSuministro sumi) throws Exception {
        Transaction transaccion = null;
        try {
            transaccion = sesion.beginTransaction();
            transaccion.begin();
            TablaTemporal tablaTemporal = (TablaTemporal) sesion.getNamedQuery("TablaTemporal.CreaTablaTemp").setString(0, SecurityContextHolder.getContext().getAuthentication() != null ? ((UserDetails) SecurityContextHolder.getContext().getAuthentication().getPrincipal()).getUsername() : "TestPrueba").setString(1, PropiedadesSistema.getIp()).setString(2, PropiedadesSistema.getHost()).uniqueResult();
            sesion.saveOrUpdate(tbUniduso);
            sesion.update(sumi);
            sesion.flush();
            transaccion.commit();
        } catch (Exception e) {
            verlog.warn("AdministrarSuministroDAO-------->" + e.getMessage());
            if (transaccion != null) {
                transaccion.rollback();
            }
            throw e;
        }

    }

    @Override
    public void darAltaUnidadUso(Session sesion, TbUnidadUso tbUniduso, TbSuministro sumi) throws Exception {
        Transaction transaccion = null;
        try {
            transaccion = sesion.beginTransaction();
            transaccion.begin();
            TablaTemporal tablaTemporal = (TablaTemporal) sesion.getNamedQuery("TablaTemporal.CreaTablaTemp").setString(0, SecurityContextHolder.getContext().getAuthentication() != null ? ((UserDetails) SecurityContextHolder.getContext().getAuthentication().getPrincipal()).getUsername() : "TestPrueba").setString(1, PropiedadesSistema.getIp()).setString(2, PropiedadesSistema.getHost()).uniqueResult();
            sesion.saveOrUpdate(tbUniduso);
            sesion.update(sumi);
            sesion.flush();
            transaccion.commit();
        } catch (Exception e) {
            verlog.warn("AdministrarSuministroDAO-------->" + e.getMessage());
            if (transaccion != null) {
                transaccion.rollback();
            }
            throw e;
        }

    }

    @Override
    public void guardarOrUpdateSuministroUsuario(Session sesion, TbSuministroTitular tbSuministroUsuario, TbSuministro tbSuministro, boolean actuSuministro) throws Exception {
        Transaction transaccion = null;
        try {
            transaccion = sesion.beginTransaction();
            transaccion.begin();
//            TablaTemporal tablaTemporal = (TablaTemporal) sesion.getNamedQuery("TablaTemporal.CreaTablaTemp").setString(0, SecurityContextHolder.getContext().getAuthentication() != null ? ((UserDetails) SecurityContextHolder.getContext().getAuthentication().getPrincipal()).getUsername() : "TestPrueba").setString(1, PropiedadesSistema.getIp()).setString(2, PropiedadesSistema.getHost()).uniqueResult();
            sesion.saveOrUpdate(tbSuministroUsuario);

            if (actuSuministro) {
                sesion.update(tbSuministro);
            }
            sesion.flush();
            //Actualizamos titular de Predio(para el suministro)
            TbPredioTitular tbPredioTitular = (TbPredioTitular) sesion.createCriteria(TbPredioTitular.class).add(Restrictions.eq("numPredio", tbSuministro.getTbPredio().getNumPredio()))
                    .add(Restrictions.eq("habilitado", Boolean.TRUE))
                    .uniqueResult();
            if (tbPredioTitular != null) {//Existe PredioTitular
                if (tbSuministroUsuario.getHabilitado() && tbSuministroUsuario.getIdTipoResponsableT().equals(Parametro.IdTipoResponsableT_PROPIETARIO.getVal())) {//Se esta habilitando nuevo
                    tbPredioTitular.setIdTipoDocumentoT(tbSuministroUsuario.getTbCliente().getTbClientePK().getIdTipoDocumentoT());
                    tbPredioTitular.setIdCliente(tbSuministroUsuario.getTbCliente().getTbClientePK().getIdCliente());
                    tbPredioTitular.setIdProvincia(tbSuministroUsuario.getIdProvincia());
                    tbPredioTitular.setIdDistrito(tbSuministroUsuario.getIdDistrito());
                    tbPredioTitular.setFechaAlta(new Fecha().getDate());
                    tbPredioTitular.setApellidoPaterno(tbSuministroUsuario.getTbCliente().getApellidoPaterno());
                    tbPredioTitular.setApellidoMaterno(tbSuministroUsuario.getTbCliente().getApellidoMaterno());
                    tbPredioTitular.setNombre(tbSuministroUsuario.getTbCliente().getNombreCliente());
                    tbPredioTitular.setIdUsuarioRegistroAlta(servicioUsuario.getDniUsuario());
                    sesion.update(tbPredioTitular);
                    sesion.flush();
                }
            }
            //Actualizamos Unidad de uso Cliente
            List<TbUnidadUso> unidadesUso = sesion.createCriteria(TbUnidadUso.class).add(Restrictions.eq("tbSuministro", tbSuministro)).add(Restrictions.eq("vigente", Boolean.TRUE)).list();
            for (TbUnidadUso tbUnidadUso : unidadesUso) {
                if (tbSuministroUsuario.getHabilitado() && tbSuministroUsuario.getIdTipoResponsableT().equals(Parametro.IdTipoResponsableT_PROPIETARIO.getVal())) {//Se esta habilitando
                    TbUnidadUsoCliente tbUnidadUsoCliente = (TbUnidadUsoCliente) sesion.createCriteria(TbUnidadUsoCliente.class).add(Restrictions.eq("tbUnidadUso", tbUnidadUso))
                            .add(Restrictions.eq("habilitado", Boolean.TRUE))
                            .uniqueResult();
                    tbUnidadUsoCliente.setFechaAlta(new Fecha().getDate());
                    tbUnidadUsoCliente.setTbCliente(tbSuministroUsuario.getTbCliente());
                    tbUnidadUsoCliente.setIdUsuarioRegistroAlta(servicioUsuario.getDniUsuario());
                    sesion.update(tbUnidadUsoCliente);
                    sesion.flush();
                }
            }
            transaccion.commit();
        } catch (Exception e) {
            verlog.warn("AdministrarSuministroDAO-------->" + e.getMessage());
            if (transaccion != null) {
                transaccion.rollback();
            }
            throw e;
        }

    }

    @Override
    public void guardarOrUpdateUnidadUsoSuministro(Session sesion, List<TbUnidadUso> listaTbUniduso, TbSuministro tbSuministro, List<TO_TableBeanBinding_Cliente_UnidadUso> listaTOClienteUnidadUso, boolean noChangeProrrateo, boolean noChangeCliente) throws Exception {
        Transaction transaccion = null;
        try {
            transaccion = sesion.beginTransaction();
            transaccion.begin();
            int cant_unid = 0;
            TablaTemporal tablaTemporal = (TablaTemporal) sesion.getNamedQuery("TablaTemporal.CreaTablaTemp").setString(0, SecurityContextHolder.getContext().getAuthentication() != null ? ((UserDetails) SecurityContextHolder.getContext().getAuthentication().getPrincipal()).getUsername() : "TestPrueba").setString(1, PropiedadesSistema.getIp()).setString(2, PropiedadesSistema.getHost()).uniqueResult();
            if (noChangeProrrateo) {
                for (TO_TableBeanBinding_Cliente_UnidadUso temp : listaTOClienteUnidadUso) {
                    sesion.update(temp.getTbUnidadUso());
                    if (!noChangeCliente) {
                        TbUnidadUsoCliente tbUnidadUsoCliente = new TbUnidadUsoCliente();
                        tbUnidadUsoCliente.setHabilitado(true);
                        tbUnidadUsoCliente.setFechaAlta(new Fecha().getDate());
                        tbUnidadUsoCliente.setTbCliente(temp.getTbCliente());
                        tbUnidadUsoCliente.setTbUnidadUso(temp.getTbUnidadUso());
                        tbUnidadUsoCliente.setIdUsuarioRegistroAlta(servicioUsuario.getDniUsuario());
                        String sql = "from TbUnidadUsoCliente as o where o.tbUnidadUso.numUnidadUso=? and o.tbUnidadUso.tbSuministro.numInscripcion=?";
//                        List<TbUnidadUsoCliente> listaUnidadUsoCliente = sesion.createQuery(sql).setLong(0, temp.getTbUnidadUso().getNumUnidadUso()).setLong(1, temp.getTbUnidadUso().getTbSuministro().getNumInscripcion()).list();
//                        if (listaUnidadUsoCliente != null) {
//                            for (TbUnidadUsoCliente disabledClienteUnidadUso : listaUnidadUsoCliente) {
//                                if (disabledClienteUnidadUso.getHabilitado()) {
//                                    disabledClienteUnidadUso.setFechaBaja(new Fecha().getDate());
//                                }
//                                disabledClienteUnidadUso.setHabilitado(false);
//                                sesion.update(disabledClienteUnidadUso);
//                            }
//                        }
//                        sesion.save(tbUnidadUsoCliente);
                    }
                }

            } else {
                for (TbUnidadUso t : listaTbUniduso) {
                    if (t.getVigente()) {
                        cant_unid++;
                    }
                    sesion.saveOrUpdate(t);
                }
                tbSuministro.setNumUnidades(cant_unid);
                sesion.update(tbSuministro);
                sesion.flush();
                for (TO_TableBeanBinding_Cliente_UnidadUso temp : listaTOClienteUnidadUso) {
                    if (!noChangeCliente) {
                        TbUnidadUsoCliente tbUnidadUsoCliente = new TbUnidadUsoCliente();
                        tbUnidadUsoCliente.setHabilitado(true);
                        tbUnidadUsoCliente.setFechaAlta(new Fecha().getDate());
                        tbUnidadUsoCliente.setTbCliente(temp.getTbCliente());
                        tbUnidadUsoCliente.setTbUnidadUso(temp.getTbUnidadUso());
                        tbUnidadUsoCliente.setIdUsuarioRegistroAlta(servicioUsuario.getDniUsuario());
                        String sql = "from TbUnidadUsoCliente as o where o.tbUnidadUso.numUnidadUso=? and o.tbUnidadUso.tbSuministro.numInscripcion=?";
//                        List<TbUnidadUsoCliente> listaUnidadUsoCliente = sesion.createQuery(sql).setLong(0, temp.getTbUnidadUso().getNumUnidadUso()).setLong(1, temp.getTbUnidadUso().getTbSuministro().getNumInscripcion()).list();
//                        if (listaUnidadUsoCliente != null) {
//                            for (TbUnidadUsoCliente disabledClienteUnidadUso : listaUnidadUsoCliente) {
//                                if (disabledClienteUnidadUso.getHabilitado()) {
//                                    disabledClienteUnidadUso.setFechaBaja(new Fecha().getDate());
//                                }
//                                disabledClienteUnidadUso.setHabilitado(false);
//                                sesion.update(disabledClienteUnidadUso);
//                            }
//                        }
                        sesion.save(tbUnidadUsoCliente);
                    }
                }

            }

            sesion.flush();
            transaccion.commit();
        } catch (Exception e) {
            verlog.warn("AdministrarSuministroDAO-------->" + e.getMessage());
            if (transaccion != null) {
                transaccion.rollback();
            }
            throw e;
        }
    }

    @Override
    public void guardarDocumentoEscaneadoSuministro(Session s, TbDocumentosEscaneados tbDocumentosEscaneados) throws Exception {
        tbDocumentosEscaneadosFacadeLocal.create(s, tbDocumentosEscaneados);
    }

    @Override
    public List<TbUnidadUsoCliente> getListaClientesByUnidadUso(Session s, long numUnidadUso, long numInscripcion) throws Exception {
        return this.tbUnidadUsoClienteFacadeLocal.getListaClientesByUnidadUso(s, numUnidadUso, numInscripcion);
    }

    @Override
    public Boolean ingresarClienteUnidadUso(Session s, TbUnidadUsoCliente tbUnidadUsoCliente) throws Exception {
        Boolean band = null;
        this.tbUnidadUsoClienteFacadeLocal.create(s, tbUnidadUsoCliente);
        band = true;
        return band;
    }

    @Override
    public Boolean actualizarClienteUnidadUso(Session s, TbUnidadUsoCliente tbUnidadUsoCliente) throws Exception {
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
            String clientePk = (String) (sesion.createSQLQuery("select id_tipo_documento_t||'_'||id_cliente as clientepk from tb_suministro_titular where num_inscripcion=" + num_inscripcion + " and trim(id_tipo_responsable_t)='1' and habilitado=true").uniqueResult());
            if (clientePk != null) {
                tipo_doc = clientePk.substring(0, clientePk.indexOf("_"));
                id_cliente = clientePk.substring(clientePk.indexOf("_") + 1);
                cliente = (TbCliente) sesion.createCriteria(TbCliente.class).setFetchMode("tbClienteDireccion", FetchMode.JOIN).add(Expression.eq("tbClientePK", new TbClientePK(tipo_doc, id_cliente))).uniqueResult();//get(TbCliente.class, (Serializable) (new TbClientePK(tipo_doc, id_cliente)));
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
            Query query = sesion.createSQLQuery("select num_inscripcion from tb_suministro where num_inscripcion = ?").setParameter(0, numInscripcion);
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
    public boolean verificarSuministroHabilitado(Session sesion, Long numInscripcion) throws RuntimeException {
        Object object = null;
        boolean habilitado = false;
        Query query = sesion.createSQLQuery("select habilitado from tb_suministro where num_inscripcion = ?").setParameter(0, numInscripcion);
        if (query.uniqueResult() != null) {
            object = query.uniqueResult().toString();
            if (Boolean.parseBoolean(object.toString())) {
                habilitado = true;
            }
        }
        return habilitado;
    }

    @Override
    public String findSumiTitularByNumInscripcionIdCliente(Session s, String numInscripcion, String idCliente) throws Exception {
        return this.tbSuministroUsuarioFacadeLocal.findSumiTitularByNumInscripcionIdCliente(s, numInscripcion, idCliente);
    }

    @Override
    public List<ca_TableBeanBinding_Suministros_x_CodCastastral> buscarSuministrosPorIdCliente(Session s, String idCliente) throws Exception {
        return this.tbSuministroUsuarioFacadeLocal.buscarSuministrosPorIdCliente(s, idCliente);
    }

    //TODOS LAS ENTIDADES NECESARIAS PARA REGISTRAR EL PREDIO
    //funcion no es usada
    @Override
    public boolean registrarSuministroHijo(Session sesion, TbPredio tbPredioHijo, TbPredioDireccion tbPredioDireccionHijo, TbPredioTitular tbPredioTitularHijo, TbSuministro tbSuministroHijo, List<TbSuministroTitular> tbSuministroTitulars, TbConexionAgua tbConexionAguaHijo, TbConexionDesague tbConexionDesagueHijo) throws ExceptionAdministrarSuministro {
        //VERIFICA LOS OBJETOS QUE LLEGAN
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
            throw new ExceptionAdministrarSuministro("LAS ENTIDADES tbConexionAguaHijo Y tbConexionDesagueHijo SON NULAS, AL MENOS UNA DEBE EXISTIR");
        }
        Transaction transaccion = null;
        try {
            transaccion = sesion.beginTransaction();
            transaccion.begin();

            sesion.persist(tbPredioHijo);
            sesion.flush();
            verlog.debug("INSERTO PREDIO");

            tbPredioDireccionHijo.setNumPredio(tbPredioHijo.getNumPredio());
            tbPredioDireccionHijo.setTbPredio(tbPredioHijo);
            sesion.persist(tbPredioDireccionHijo);
            sesion.flush();
            verlog.debug("INSERTO PREDIODIRECCION");

            sesion.persist(tbPredioTitularHijo);
            sesion.flush();
            verlog.debug("INSERTO PREDIOTITULAR");

            tbSuministroHijo.setTbPredio(tbPredioHijo);
            //agregamos datos de usuario que registra suministro
            tbSuministroHijo.setIdUsuarioRegistro(servicioUsuario.getUsuario().getIdUsuario());
            tbSuministroHijo.setNombreUsuarioRegistro(servicioUsuario.getUsuario().getNombreCalculado());
            sesion.persist(tbSuministroHijo);
            sesion.flush();
            verlog.debug("INSERTO SUMINISTRO");

            for (TbSuministroTitular tbSuministroTitularHijo : tbSuministroTitulars) {
                TbCliente tbClienteTitularHijo = tbSuministroTitularHijo.getTbCliente();
                sesion.saveOrUpdate(tbClienteTitularHijo);
                sesion.flush();
                verlog.debug("INSERTO O ACTUALIZ&Oacute; CLIENTE");
                tbSuministroTitularHijo.setTbSuministro(tbSuministroHijo);
                tbSuministroTitularHijo.setTbCliente(tbClienteTitularHijo);
                sesion.persist(tbSuministroTitularHijo);
                sesion.flush();
                verlog.debug("INSERTO SUMINISTROTITULAR");
            }

            if (tbConexionAguaHijo != null) {
                tbConexionAguaHijo.setNumInscripcion(tbSuministroHijo.getNumInscripcion());
                sesion.persist(tbConexionAguaHijo);
                sesion.flush();
                verlog.debug("INSERTO CONEXIONAGUA");
            }

            if (tbConexionDesagueHijo != null) {
                tbConexionDesagueHijo.setNumInscripcion(tbSuministroHijo.getNumInscripcion());
                sesion.persist(tbConexionAguaHijo);
                sesion.flush();
                verlog.debug("INSERTO DESAG&Uuml;E");
            }

            transaccion.commit();
            return true;
        } catch (Exception e) {
            verlog.warn("AdministrarSuministroDAO-------->" + e.getMessage());
            if (transaccion != null) {
                transaccion.rollback();
            }
            verlog.warn("ERROR AL GUARDAR SUMINISTRO HIJO", e);
            throw new ExceptionAdministrarSuministro(e.getMessage());
        }
    }

    @Override
    public List<ca_TableBinding_SuministroPorPredio> buscarSuministrosPorNumPredio(Session sesion, Long numPredio) throws Exception {
        List<ca_TableBinding_SuministroPorPredio> tbspp = null;
        try {

            Query query = sesion.getNamedQuery("ca_TableBeanBinding_SuministroPorPredio.getSuministroXPredio").setLong(0, numPredio);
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
    public boolean buscarSuministroxNumContrato(Session sesion, int numContrato) throws RuntimeException {
        boolean existe = false;
        try {

            Query query = sesion.createSQLQuery("select num_inscripcion from tb_suministro where id_corr_num_contrato = ?").setParameter(0, numContrato);
            existe = (query.list() != null) ? (!query.list().isEmpty()) : false;
        } catch (RuntimeException e) {
            verlog.warn("AdministrarSuministroDAO-------->" + e.getMessage());
            throw e;
        }
        return existe;

    }

    @Override
    public List<ca_TableBeanBinding_UnidadUso_Suministro> obtenerUnidadUso_Suministro(Session sesion, Long num_inscripcion) throws RuntimeException {
        List<ca_TableBeanBinding_UnidadUso_Suministro> lista = new ArrayList<ca_TableBeanBinding_UnidadUso_Suministro>();
        try {

            Query q = sesion.getNamedQuery("ca_TableBeanBinding_UnidadUso_Suministro.getUnidadUsoSuministros").setLong(0, num_inscripcion);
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

            tbSuministro = (TbSuministro) sesion.createCriteria(TbSuministro.class).setFetchMode("sel", FetchMode.SELECT).add(Restrictions.eq("numInscripcion", numInscripcion)).uniqueResult();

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

            Query query = sesion.createSQLQuery("SELECT id_tipo_suministro_t FROM tb_suministro WHERE num_inscripcion=?").setParameter(0, numInscripcion);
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

            Query query = sesion.createSQLQuery("SELECT id_corr_num_contrato FROM tb_suministro WHERE num_inscripcion=?").setParameter(0, numInscripcion);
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
    public Long buscarSuministroACPorNumInscripcionPadre(Session sesion, Long numInscripcion) throws Exception {
        Long numInscripcionAC = null;
        try {

            Query query = sesion.createSQLQuery("SELECT num_inscripcion FROM tb_suministro WHERE  id_tipo_suministro_t='3' and num_inscripcion_padre=? limit 1").setParameter(0, numInscripcion);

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
    public List<TbSuministroTitular> findSumiTitularByNumInscripcionByNativeSQL(Session s, Long numInscripcion) throws Exception {
        return this.tbSuministroUsuarioFacadeLocal.findSumiTitularByNumInscripcionByNativeSQL(s, numInscripcion);
    }

    @Override
    public List<TO_TableBeanBinding_SumiUsuario> findSumiTitularByNumInscripcionByQuerySQL(Session s, Long numInscripcion) throws Exception {
        return tbSuministroUsuarioFacadeLocal.findSumiTitularByNumInscripcionByQuerySQL(s, numInscripcion);
    }

    @Override
    public TableBeanBinding_BuscarPredioPorNumInscripcion buscarPredioPorNumInscripcion(Session sesion, Long numInscripcion) throws RuntimeException {
        TableBeanBinding_BuscarPredioPorNumInscripcion tbbbppni = null;
        try {

            Query consulta = sesion.getNamedQuery("TableBeanBinding_BuscarPredioPorNumInscripcion.getdatosfromsuministro").setLong(0, numInscripcion);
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
            Query q = sesion.createSQLQuery("  select count(*) from tb_unidad_uso_cliente where num_unidad_uso=? and habilitado=true").setLong(0, numUnidad);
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
    public TbUnidadUso registrarUnidadUso(Session sesion, TbUnidadUso tbUnidadUso, TbClientePK cliente, List<TbUnidadUso> listaUnidProrr, TbUnidadUsoNombreComercial tbUnidadUsoNombreComercial) throws RuntimeException {
//        Transaction tx = null;
        try {
//            tx = sesion.beginTransaction();
//            tx.begin();
            sesion.save(tbUnidadUso);
            TbSuministro tbSuministro = tbUnidadUso.getTbSuministro();
            TbUnidadUsoCliente unidadUsoClienteNuevo = new TbUnidadUsoCliente();
            unidadUsoClienteNuevo.setFechaAlta(new Fecha().getDate());
            unidadUsoClienteNuevo.setHabilitado(true);
            unidadUsoClienteNuevo.setTbUnidadUso(tbUnidadUso);
            unidadUsoClienteNuevo.setTbCliente(new TbCliente(cliente));
            unidadUsoClienteNuevo.setIdUsuarioRegistroAlta(servicioUsuario.getDniUsuario());
            sesion.save(unidadUsoClienteNuevo);

            if (tbUnidadUsoNombreComercial != null) {
                tbUnidadUsoNombreComercial.setFechaAlta(new Fecha().getDate());
                tbUnidadUsoNombreComercial.setTbUnidadUso(tbUnidadUso);
                tbUnidadUsoNombreComercial.setHabilitado(true);
                sesion.save(tbUnidadUsoNombreComercial);
            }

            for (int i = 0; i < listaUnidProrr.size(); i++) {
                TbUnidadUso obj = listaUnidProrr.get(i);
                TbUnidadUso unidadUso1 = (TbUnidadUso) sesion.get(TbUnidadUso.class, obj.getNumUnidadUso());
                unidadUso1.setProrrateo(obj.getProrrateo());
                sesion.update(unidadUso1);
            }

            int cant_unid = listaUnidProrr.size();

            Query createQuery = sesion.createQuery("UPDATE TbSuministro SET numUnidades = " + cant_unid + " WHERE numInscripcion =:numInscrip");
            createQuery.setLong("numInscrip", tbSuministro.getNumInscripcion());
            createQuery.executeUpdate();

            sesion.flush();
            sesion.clear();
//            tx.commit();

        } catch (RuntimeException e) {
            verlog.warn("AdministrarSuministroDAO-------->" + e.getMessage());
//            if (tx != null) {
//                tx.rollback();
//            }
            throw e;
        }
        return tbUnidadUso;

    }

    private void actualizarNombreComercial(Session sesion, TbUnidadUsoNombreComercial tbUnidadUsoNombreComercial, TbUnidadUso tbUnidadUso) {
        Boolean cambioNombreComercial = Boolean.FALSE;
        Boolean darBajaNombreComercialVig = Boolean.FALSE;

        TbUnidadUsoNombreComercial tbUnidadUsoNombreComercialVig = null;

        Query qNC = sesion.createQuery("from TbUnidadUsoNombreComercial as usnc where usnc.tbUnidadUso.numUnidadUso=?").setLong(0, tbUnidadUso.getNumUnidadUso());
        List<TbUnidadUsoNombreComercial> listaNC = qNC.list();
        for (TbUnidadUsoNombreComercial nombreComercial : listaNC) {
            if (nombreComercial.getHabilitado()) {
                tbUnidadUsoNombreComercialVig = nombreComercial;
            }
        }

        if (tbUnidadUsoNombreComercialVig != null && tbUnidadUsoNombreComercial != null) {
            String rucVig = tbUnidadUsoNombreComercialVig.getRuc() != null ? tbUnidadUsoNombreComercialVig.getRuc() : "";
            String idTipoNegocioVig = tbUnidadUsoNombreComercialVig.getIdTipoNegocioT();
            String nombComercialVig = tbUnidadUsoNombreComercialVig.getNombreComercial();

            String rucNuevo = tbUnidadUsoNombreComercial.getRuc() != null ? tbUnidadUsoNombreComercial.getRuc() : "";
            String idTipoNegocioNuevo = tbUnidadUsoNombreComercial.getIdTipoNegocioT();
            String nombComercialNuevo = tbUnidadUsoNombreComercial.getNombreComercial();

            if (!rucVig.equals(rucNuevo) || !idTipoNegocioVig.equals(idTipoNegocioNuevo) || !nombComercialVig.equals(nombComercialNuevo)) {
                cambioNombreComercial = Boolean.TRUE;
                darBajaNombreComercialVig = Boolean.TRUE;
            }
        }

        if ((tbUnidadUsoNombreComercial == null && tbUnidadUsoNombreComercialVig != null) || darBajaNombreComercialVig) {
            tbUnidadUsoNombreComercialVig.setFechaBaja(new Fecha().getDate());
            tbUnidadUsoNombreComercialVig.setHabilitado(false);
            sesion.update(tbUnidadUsoNombreComercialVig);
        }

        if (tbUnidadUsoNombreComercial != null && (cambioNombreComercial || tbUnidadUsoNombreComercialVig == null)) {
            tbUnidadUsoNombreComercial.setFechaAlta(new Fecha().getDate());
            tbUnidadUsoNombreComercial.setTbUnidadUso(tbUnidadUso);
            tbUnidadUsoNombreComercial.setHabilitado(true);
            sesion.save(tbUnidadUsoNombreComercial);
        }
    }

    @Override
    public TbUnidadUso actualizarUnidadUso(Session sesion, TbUnidadUso tbUnidadUso, TbClientePK cliente, List<TbUnidadUso> listaUnidProrr, TbUnidadUsoNombreComercial tbUnidadUsoNombreComercial) throws RuntimeException {
//        Transaction tx = null;
        try {
//            tx = sesion.beginTransaction();
//            tx.begin();
            sesion.update(tbUnidadUso);
            actualizarNombreComercial(sesion, tbUnidadUsoNombreComercial, tbUnidadUso);

            TbUnidadUsoCliente unidadUsoClienteVigente = null;
            Query q = sesion.createQuery("from TbUnidadUsoCliente as o where o.tbUnidadUso.numUnidadUso=?").setLong(0, tbUnidadUso.getNumUnidadUso());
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
                    sesion.update(unidadUsoClienteVigente);
                    TbUnidadUsoCliente unidadUsoClienteNuevo = new TbUnidadUsoCliente();
                    unidadUsoClienteNuevo.setFechaAlta(new Fecha().getDate());
                    unidadUsoClienteNuevo.setHabilitado(true);
                    unidadUsoClienteNuevo.setTbUnidadUso(tbUnidadUso);
                    unidadUsoClienteNuevo.setTbCliente(new TbCliente(cliente));
                    unidadUsoClienteNuevo.setIdUsuarioRegistroAlta(servicioUsuario.getDniUsuario());
                    sesion.save(unidadUsoClienteNuevo);
                }
            }
            for (int i = 0; i < listaUnidProrr.size(); i++) {
                TbUnidadUso obj = listaUnidProrr.get(i);
                TbUnidadUso unidadUso1 = (TbUnidadUso) sesion.get(TbUnidadUso.class, obj.getNumUnidadUso());
                unidadUso1.setProrrateo(obj.getProrrateo());
                unidadUso1.setIdTipoConsumoT(obj.getIdTipoConsumoT());
                sesion.update(unidadUso1);
            }
            sesion.flush();
            sesion.clear();
//            tx.commit();

        } catch (RuntimeException e) {
            verlog.warn("AdministrarSuministroDAO-------->" + e.getMessage());
//            if (tx != null) {
//                tx.rollback();
//            }
            throw e;
        }
        return tbUnidadUso;
    }

    @Override
    public void darBajaUnidadUso(Session session, TbUnidadUso tbUnidadUso, List<TbUnidadUso> tbUnidadUsos) throws RuntimeException {
//        Transaction tx = null;
        try {
//            tx = session.beginTransaction();
//            tx.begin();
            session.update(tbUnidadUso);

            Query qNC = session.createQuery("from TbUnidadUsoNombreComercial as usnc where usnc.tbUnidadUso.numUnidadUso=?").setLong(0, tbUnidadUso.getNumUnidadUso());
            List<TbUnidadUsoNombreComercial> listaNC = qNC.list();
            for (TbUnidadUsoNombreComercial tbUnidadUsoNombreComercial : listaNC) {
                if (tbUnidadUsoNombreComercial.getHabilitado()) {
                    tbUnidadUsoNombreComercial.setFechaBaja(new Fecha().getDate());
                    tbUnidadUsoNombreComercial.setHabilitado(false);
                    session.update(tbUnidadUsoNombreComercial);
                }
            }

            Query q = session.createQuery("from TbUnidadUsoCliente as o where o.tbUnidadUso.numUnidadUso=?").setLong(0, tbUnidadUso.getNumUnidadUso());
            List<TbUnidadUsoCliente> lista = q.list();
            for (TbUnidadUsoCliente tbUnidadUsoCliente : lista) {
                if (tbUnidadUsoCliente.getHabilitado()) {
                    tbUnidadUsoCliente.setFechaBaja(new Fecha().getDate());
                    tbUnidadUsoCliente.setHabilitado(false);
                    session.update(tbUnidadUsoCliente);
                }
            }

            for (int i = 0; i < tbUnidadUsos.size(); i++) {
                TbUnidadUso obj = tbUnidadUsos.get(i);
                TbUnidadUso unidadUso1 = (TbUnidadUso) session.get(TbUnidadUso.class, obj.getNumUnidadUso());
                unidadUso1.setProrrateo(obj.getProrrateo());
                session.update(unidadUso1);
            }

            int cant_unid = tbUnidadUsos.size();

            Query createQuery = session.createQuery("UPDATE TbSuministro SET numUnidades = " + cant_unid + " WHERE numInscripcion =:numInscrip");
            createQuery.setLong("numInscrip", tbUnidadUso.getTbSuministro().getNumInscripcion());
            createQuery.executeUpdate();

            session.flush();
            session.clear();
//            tx.commit();

        } catch (RuntimeException e) {
            verlog.warn("AdministrarSuministroDAO-------->" + e.getMessage());
//            if (tx != null) {
//                tx.rollback();
//            }
            throw e;
        }
    }

    @Override
    public TableBeanBinding_Cliente buscarTableBeanBinding_Cliente(Session sesion, TbClientePK tbClientePK) throws RuntimeException {
        TableBeanBinding_Cliente tbbp = null;
        try {
            Query query = sesion.getNamedQuery("TableBeanBinding_Cliente.getCliente").setString(0, tbClientePK.getIdCliente()).setString(1, tbClientePK.getIdTipoDocumentoT());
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
            String sql = "SELECT * FROM sp_cat_obtener_suministro(?)";
            Query query = sesion.createSQLQuery(sql).setLong(0, numInscripcion).setResultTransformer(Transformers.aliasToBean(Suministro.class));
            suministro = (Suministro) query.uniqueResult();
        } catch (RuntimeException e) {
            verlog.warn("AdministrarSuministroDAO-------->" + e.getMessage());
            throw e;
        }
        return suministro;
    }

    @Override
    public TableBeanBinding_ClienteDireccion buscarTableBeanBinding_ClienteDireccion(Session sesion, Long idDireccionCliente) throws RuntimeException {
        TableBeanBinding_ClienteDireccion tbbp = null;

        Query query = sesion.getNamedQuery("TableBeanBinding_ClienteDireccion.getClienteDireccion").setLong(0, idDireccionCliente);
        tbbp = query.uniqueResult() == null ? null : (TableBeanBinding_ClienteDireccion) query.uniqueResult();
        return tbbp;
    }
    
    @Override
    public TableBeanBinding_SuministroDireccion buscarTableBeanBinding_SuministroDireccion(Session sesion, Long numSuministro) throws RuntimeException {
        TableBeanBinding_SuministroDireccion tbbp = null;

        Query query = sesion.getNamedQuery("TableBeanBinding_SuministroDireccion.getSuministroDireccion").setLong(0, numSuministro);
        tbbp = query.uniqueResult() == null ? null : (TableBeanBinding_SuministroDireccion) query.uniqueResult();
        return tbbp;
    }

    @Override
    public TableBeanBinding_SuministroTitular buscarTableBeanBinding_SuministroTitular(Session sesion, Long numInscripcion) throws Exception {
        TableBeanBinding_SuministroTitular tbbp = null;
        try {
            Query query = sesion.getNamedQuery("TableBeanBinding_SuministroTitular.getSuministroTitular").setLong(0, numInscripcion);
            tbbp = query.uniqueResult() == null ? null : (TableBeanBinding_SuministroTitular) query.uniqueResult();
        } catch (Exception e) {
            verlog.warn("AdministrarSuministroDAO-------->" + e.getMessage());
            throw e;
        }
        return tbbp;
    }

    //-----------------
    @Override
    public TableBeanBinding_ConexionAgua buscarTableBeanBinding_ConexionAgua(Session sesion, Long numInscripcion) throws RuntimeException {
        TableBeanBinding_ConexionAgua tbbp = null;
        try {
            Query query = sesion.getNamedQuery("TableBeanBinding_ConexionAgua.getConagua").setLong(0, numInscripcion);
            tbbp = query.uniqueResult() == null ? null : (TableBeanBinding_ConexionAgua) query.uniqueResult();
        } catch (RuntimeException e) {
            verlog.warn("AdministrarSuministroDAO-------->" + e.getMessage());
            throw e;
        }
        return tbbp;
    }

    @Override
    public TableBeanBinding_ConexionDesague buscarTableBeanBinding_ConexionDesague(Session sesion, Long numInscripcion) throws RuntimeException {
        TableBeanBinding_ConexionDesague tbbp = null;
        try {
            Query query = sesion.getNamedQuery("TableBeanBinding_ConexionDesague.getCondesague").setLong(0, numInscripcion);
            tbbp = query.uniqueResult() == null ? null : (TableBeanBinding_ConexionDesague) query.uniqueResult();
        } catch (RuntimeException e) {
            verlog.warn("AdministrarSuministroDAO-------->" + e.getMessage());
            throw e;
        }
        return tbbp;
    }
    //----------------------------------

    public TbSuministroFacadeLocal getTbSuministroFacadeLocal() {
        return tbSuministroFacadeLocal;
    }

    public void setTbSuministroFacadeLocal(TbSuministroFacadeLocal TbSuministroFacadeLocal) {
        this.tbSuministroFacadeLocal = TbSuministroFacadeLocal;
    }

    public TbSuministroUsuarioFacadeLocal getTbSuministroUsuarioFacadeLocal() {
        return tbSuministroUsuarioFacadeLocal;
    }

    public void setTbSuministroUsuarioFacadeLocal(TbSuministroUsuarioFacadeLocal tbSuministroUsuarioFacadeLocal) {
        this.tbSuministroUsuarioFacadeLocal = tbSuministroUsuarioFacadeLocal;
    }

    public TbUnidusoFacadeLocal getTbUnidusoFacadeLocal() {
        return tbUnidusoFacadeLocal;
    }

    public void setTbUnidusoFacadeLocal(TbUnidusoFacadeLocal tbUnidusoFacadeLocal) {
        this.tbUnidusoFacadeLocal = tbUnidusoFacadeLocal;
    }

    public void setTbDocumentosEscaneadosFacadeLocal(TbDocumentosEscaneadosFacadeLocal tbDocumentosEscaneadosFacadeLocal) {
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

    public void setTbUnidadUsoClienteFacadeLocal(TbUnidadUsoClienteFacadeLocal tbUnidadUsoClienteFacadeLocal) {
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

    public void setTbConexionDesagueFacadeLocal(TbConexionDesagueFacadeLocal tbConexionDesagueFacadeLocal) {
        this.tbConexionDesagueFacadeLocal = tbConexionDesagueFacadeLocal;
    }

    @Override
    public void actualizarConexionAgua(Session s, TbConexionAgua tbConexionAgua) throws Exception {

        this.tbConexionAguaFacadeLocal.edit(s, tbConexionAgua);

    }

    @Override
    public void actualizarConexionDesague(Session s, TbConexionDesague tbConexionDesague) throws Exception {
        tbConexionDesagueFacadeLocal.edit(s, tbConexionDesague);
    }

    @Override
    public void eliminarConexionAgua(Session s, TbConexionAgua tbConexionAgua) throws Exception {
        tbConexionAguaFacadeLocal.remove(s, tbConexionAgua);
    }

    @Override
    public void eliminarConexionDesague(Session s, TbConexionDesague tbConexionDesague) throws Exception {
        tbConexionDesagueFacadeLocal.remove(s, tbConexionDesague);
    }

    @Override
    public TbConexionAgua buscarConexionAgua(Session sesion, Long numInscripcion) throws Exception {
        TbConexionAgua conexionAgua = null;
        conexionAgua = (TbConexionAgua) sesion.createCriteria(TbConexionAgua.class).setFetchMode("tbSectorAgua", FetchMode.JOIN).add(Expression.eq("numInscripcion", numInscripcion)).uniqueResult();
        return conexionAgua;
    }

    @Override
    public TbConexionDesague buscarConexionDesague(Session sesion, Long numInscripcion) throws Exception {
        TbConexionDesague conexionDesague = null;
        conexionDesague = (TbConexionDesague) sesion.createCriteria(TbConexionDesague.class).setFetchMode("tbSectorDesague", FetchMode.JOIN).add(Expression.eq("numInscripcion", numInscripcion)).uniqueResult();
        return conexionDesague;
    }

    @Override
    public String f_getdescobjeto_idTabla(Session sesion, String idObjeto, String idTabla) throws RuntimeException {
        return tbSuministroFacadeLocal.f_getdescobjeto_idTabla(sesion, idObjeto, idTabla);
    }

    @Override
    public void anularSuministro(Session sesion, List<TbSuministro> listTbSuministro, List<TbPredio> listPredios) throws Exception {
//        Transaction transaccion = null;

        try {
//            transaccion = sesion.beginTransaction();
//            transaccion.begin();
//            TablaTemporal tablaTemporal = (TablaTemporal) sesion.getNamedQuery("TablaTemporal.CreaTablaTemp").setString(0, SecurityContextHolder.getContext().getAuthentication() != null ? ((UserDetails) SecurityContextHolder.getContext().getAuthentication().getPrincipal()).getUsername() : "TestPrueba").setString(1, PropiedadesSistema.getIp()).setString(2, PropiedadesSistema.getHost()).uniqueResult();
            if (!listTbSuministro.isEmpty()) {
                for (TbSuministro tbSuministro : listTbSuministro) {
                    sesion.update(tbSuministro);
                    sesion.flush();
                }
//                transaccion.commit();
            }
            if (!listPredios.isEmpty()) {
                for (TbPredio tbPredio : listPredios) {
                    sesion.update(tbPredio);
                    sesion.flush();
                }
            }
        } catch (Exception e) {
            verlog.warn("AdministrarSuministroDAO-------->" + e.getMessage());
//            if (transaccion != null) {
//                transaccion.rollback();
//            }
            throw e;
        }
    }

    @Override
    public List<TO_SuministroGrupo> asignarGruposASuministros(Session sesion, List<TO_SuministroGrupo> suministroGrupos, Boolean grupoParaImpresionRecibos) {
        List<TO_SuministroGrupo> suministroGruposReturn = new ArrayList<TO_SuministroGrupo>();
        String cadenaSQL = "";
        for (TO_SuministroGrupo suministroGrupo : suministroGrupos) {
            try {
                TbSuministro tbSuministro = (TbSuministro) sesion.createCriteria(TbSuministro.class).add(Restrictions.eq("numInscripcion", suministroGrupo.getNumInscripcion())).uniqueResult();
                TbGrupo tbGrupo = (TbGrupo) sesion.createCriteria(TbGrupo.class).add(Restrictions.eq("numGrupo", suministroGrupo.getNumGrupo())).uniqueResult();
                cadenaSQL = "UPDATE tb_suministro SET num_grupo_control= :numGrupo WHERE num_inscripcion = :numInscripcion or num_inscripcion_padre = :numInscripcion";
                if(grupoParaImpresionRecibos) cadenaSQL = "UPDATE tb_suministro SET num_grupo_control= :numGrupo, num_grupo= :numGrupo WHERE num_inscripcion = :numInscripcion or num_inscripcion_padre = :numInscripcion";                
                SQLQuery createSQLQuery = sesion.createSQLQuery(cadenaSQL);
                createSQLQuery.setParameter("numGrupo", suministroGrupo.getNumGrupo()).setParameter("numInscripcion", suministroGrupo.getNumInscripcion());
                int executeUpdate = createSQLQuery.executeUpdate();
                if (tbSuministro.getTbGrupo() == null || !(tbSuministro.getTbGrupo().getNumGrupo().equals(suministroGrupo.getNumGrupo()))) {
                    TbComportamientoComercial tbComportamientoComercial = new TbComportamientoComercial();
                    tbComportamientoComercial.setDescripcion("SE ASIGNÓ GRUPO: " + suministroGrupo.getNumGrupo() + " - " + tbGrupo.getDescripcionGrupo() + " POR USUARIO " + servicioUsuario.getDniUsuario() + " - " + servicioUsuario.getUsuarioLogueado());
                    tbComportamientoComercial.setFechaProceso(new Fecha().getDate());
                    tbComportamientoComercial.setIdTipoAnexo(Parametro.IdAnexo_ASIGNAR_GRUPO_A_SUMINISTRO_MASIVO.getVal());
                    tbComportamientoComercial.setNumAnexo("" + suministroGrupo.getNumGrupo());
                    tbComportamientoComercial.setTbSuministro(new TbSuministro(suministroGrupo.getNumInscripcion()));
                    tbComportamientoComercial.setIdUsuarioRegistro(servicioUsuario.getDniUsuario());
                    sesion.save(tbComportamientoComercial);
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
    public boolean asignarGrupoASuministro(Session sesion, Long numInscripcion, Integer numGrupo, Boolean retirarDeGrupo, String motivo, Boolean grupoParaImpresionRecibos) throws ExceptionAdministrarSuministro, RuntimeException {
        boolean respuesta = false;
        String cadenaSQL = "";
        if (!this.verificarSuministroHabilitado(sesion, numInscripcion)) {
            throw new ExceptionAdministrarSuministro("EL SUMINISTRO SE ENCUENTRA ANULADO");
        }
        Integer numGrupoAnterior = numGrupo;
        TbSuministro tbSuministro = (TbSuministro) sesion.createCriteria(TbSuministro.class).add(Restrictions.eq("numInscripcion", numInscripcion))
                .uniqueResult();
        TbGrupo tbGrupo = (TbGrupo) sesion.createCriteria(TbGrupo.class).add(Restrictions.eq("numGrupo", numGrupoAnterior))
                .uniqueResult();
        numGrupo = (retirarDeGrupo ? null : numGrupo);
        SQLQuery createSQLQuery;
        if (numGrupo != null) {
            cadenaSQL = "UPDATE tb_suministro SET num_grupo_control= :numGrupo WHERE num_inscripcion = :numInscripcion or num_inscripcion_padre = :numInscripcion";
            if(grupoParaImpresionRecibos){
                cadenaSQL = "UPDATE tb_suministro SET num_grupo_control= :numGrupo, num_grupo= :numGrupo WHERE num_inscripcion = :numInscripcion or num_inscripcion_padre = :numInscripcion";
            }
            createSQLQuery = sesion.createSQLQuery(cadenaSQL);
            createSQLQuery.setParameter("numGrupo", numGrupo).setParameter("numInscripcion", numInscripcion);
        } else {
            cadenaSQL = "UPDATE tb_suministro SET num_grupo = null WHERE num_inscripcion = :numInscripcion or num_inscripcion_padre = :numInscripcion";
            if(grupoParaImpresionRecibos){
                cadenaSQL = "UPDATE tb_suministro SET num_grupo_control= null, num_grupo= null WHERE num_inscripcion = :numInscripcion or num_inscripcion_padre = :numInscripcion";
            }
            createSQLQuery = sesion.createSQLQuery(cadenaSQL);
            createSQLQuery.setParameter("numInscripcion", numInscripcion);
        }

        int executeUpdate = createSQLQuery.executeUpdate();
        if (retirarDeGrupo || !(tbGrupo.equals(tbSuministro.getTbGrupo()))) {
            TbComportamientoComercial tbComportamientoComercial = new TbComportamientoComercial();
            tbComportamientoComercial.setDescripcion((retirarDeGrupo ? "SE RETIRÓ DE GRUPO: " + numGrupoAnterior + " - " + tbGrupo.getDescripcionGrupo() + ", CON MOTIVO : " + motivo + " POR USUARIO " + servicioUsuario.getDniUsuario() + " - " + servicioUsuario.getUsuarioLogueado() : "SE ASIGNÓ GRUPO: " + numGrupo + " - " + tbGrupo.getDescripcionGrupo() + " POR USUARIO " + servicioUsuario.getDniUsuario() + " - " + servicioUsuario.getUsuarioLogueado()));
            tbComportamientoComercial.setFechaProceso(new Fecha().getDate());
            tbComportamientoComercial.setIdTipoAnexo((retirarDeGrupo ? Parametro.IdAnexo_RETIRAR_GRUPO_A_SUMINISTRO.getVal() : Parametro.IdAnexo_ASIGNAR_GRUPO_A_SUMINISTRO.getVal()));
            tbComportamientoComercial.setNumAnexo((numGrupo != null ? "" + numGrupo : ""));
            tbComportamientoComercial.setTbSuministro(new TbSuministro(numInscripcion));
            tbComportamientoComercial.setIdUsuarioRegistro(servicioUsuario.getDniUsuario());
            tbComportamientoComercial.setValorAnterior((retirarDeGrupo ? "" + numGrupoAnterior : (tbSuministro.getTbGrupo() != null ? "" + tbSuministro.getTbGrupo().getNumGrupo() : "")));
            sesion.save(tbComportamientoComercial);
        }
        sesion.flush();
        respuesta = true;
        return respuesta;
    }

    @Override
    public boolean actualizarCicloSuministro(Session sesion, long numInscripcion, int idCiclo) throws ExceptionAdministrarSuministro {
        boolean respuesta = false;
        SQLQuery createSQLQuery = null;
        createSQLQuery = sesion.createSQLQuery("UPDATE tb_suministro SET id_ciclo= :idCiclo WHERE num_inscripcion = :numInscripcion");
        createSQLQuery.setParameter("idCiclo", idCiclo).setParameter("numInscripcion", numInscripcion);
        createSQLQuery.executeUpdate();
        respuesta = true;
        return respuesta;
    }

    @Override
    public List<TbSecuenciaLectura> buscarSecuenciasRutaLectura(Session s, int id_Ruta) throws Exception {
        List<TbSecuenciaLectura> lista = null;
        Query q = s.createQuery("from TbSecuenciaLectura as o where o.tbSecuenciaLecturaPK.numCorrRutaLectura=?").setInteger(0, id_Ruta);
        lista = q.list();

        return lista;

    }

    @Override
    public List<ca_Suministros_Secuenciar_x_Grupo> buscarSuministros_x_Grupo(Session s, int num_grupo) throws Exception {
        List<ca_Suministros_Secuenciar_x_Grupo> lista = null;
        Query q = s.getNamedQuery("ca_Suministros_Secuenciar_x_Grupo.getdatosSuministro").setInteger(0, num_grupo);
        lista = q.list();

        return lista;

    }

    @Override
    public List<Long> secuenciarSuministros_x_Grupo(Session s, List<TO_SecuenciarSuministro_x_Grupo> lista) {
        List<Long> lista_errores = new ArrayList<Long>();
        Transaction tx = s.beginTransaction();

        try {
            tx.begin();
            for (TO_SecuenciarSuministro_x_Grupo obj1 : lista) {
                try {
                    List<TbSecuenciaLectura> lista_secuenciaLectura = s.createQuery("from TbSecuenciaLectura as o where o.tbSuministro.numInscripcion=? ").setLong(0, obj1.getNum_inscripcion()).list();
                    for (TbSecuenciaLectura tbSecuenciaLectura : lista_secuenciaLectura) {
                        tbSecuenciaLectura.setHabilitada(false);
                        s.update(tbSecuenciaLectura);
                        s.flush();
                    }

                    TbSecuenciaLectura objG = new TbSecuenciaLectura(obj1.getNum_ruta(), obj1.getNum_inscripcion());
                    objG.setHabilitada(true);
                    objG.setNumSecuenciaLectura(obj1.getSecuencia());
                    objG.setObservacion("Secuencia por Grupo");

                    s.save(objG);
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
    public void registrarComportamientoComercial_CuentaCorriente_Inicial(Session s, Long num_inscripcion) throws RuntimeException {
        List<mac_TableBeanBinding_ComportamientoComercial_Inicial> lista = s.getNamedQuery("mac_TableBeanBinding_ComportamientoComercial_Inicial.getComportamientoComercialInicial").setLong(0, num_inscripcion).list();
        for (mac_TableBeanBinding_ComportamientoComercial_Inicial obj : lista) {
            TbComportamientoComercial comportamientoComercial = new TbComportamientoComercial();
            comportamientoComercial.setDescripcion(obj.getDescrip());
            comportamientoComercial.setFechaProceso(obj.getFec_proceso());
            comportamientoComercial.setIdTipoAnexo(obj.getId_anexo());
            comportamientoComercial.setNumAnexo(obj.getNumero_anexo());
            comportamientoComercial.setTbSuministro(new TbSuministro(obj.getNum_inscrip()));
            s.save(comportamientoComercial);

        }

        List<mac_TableBeanBinding_Cuenta_Corriente_Inicial> lista2 = s.getNamedQuery("mac_TableBeanBinding_Cuenta_Corriente_Inicial.getCuentaCorrienteInicial").setLong(0, num_inscripcion).list();

        /*ABCD - Correcion de crear siempre la cuenta corriente y agregar por lo menos un movimiento*/
        TbCuentaCorriente cuentaCorriente = (TbCuentaCorriente) s.get(TbCuentaCorriente.class, num_inscripcion);
        if (cuentaCorriente == null) {
            cuentaCorriente = new TbCuentaCorriente(num_inscripcion);
            s.save(cuentaCorriente);
            s.flush();
        }

        if (lista2 == null || lista2.isEmpty()) {
            TbCuentaCorrienteDetalle ccdSaldoInicial = new TbCuentaCorrienteDetalle();
            ccdSaldoInicial.setFecha(new Fecha().getDate());
            ccdSaldoInicial.setHora(new Fecha().getDate());
            ccdSaldoInicial.setIdCorrConceptoCuentaCorriente(Parametro.IdConceptoCTACTE_SALDO_INICIAL.getInt());
            ccdSaldoInicial.setMontoAbono(BigDecimal.ZERO);
            ccdSaldoInicial.setMontoCargo(BigDecimal.ZERO);
            ccdSaldoInicial.setMontoSaldo(BigDecimal.ZERO);
            ccdSaldoInicial.setNumCuota(null);
            ccdSaldoInicial.setTbConvenio(null);
            ccdSaldoInicial.setTbCuentaCorriente(cuentaCorriente);
            ccdSaldoInicial.setTbNota(null);
            ccdSaldoInicial.setTbReciboColateral(null);
            ccdSaldoInicial.setTbReciboFacturacion(null);
            s.save(ccdSaldoInicial);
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
                ccd.setTbConvenio(obj2.getCorr_convenios() != null ? new TbConvenio(obj2.getCorr_convenios()) : null);
                ccd.setTbCuentaCorriente(cuentaCorriente);
                ccd.setTbNota(obj2.getCorr_tb_nota() != null ? new TbNota(obj2.getCorr_tb_nota()) : null);
                ccd.setTbReciboColateral(obj2.getCorr_reccol() != null ? new TbReciboColateral(obj2.getCorr_reccol()) : null);
                ccd.setTbReciboFacturacion(obj2.getCorr_recfac() != null ? new TbReciboFacturacion(obj2.getCorr_recfac()) : null);
                ccd.setTbComprobantePago(obj2.getCorr_tb_comprobante()!= null ? new TbComprobantePago(obj2.getCorr_tb_comprobante()) : null);
                s.save(ccd);
            }
        }
        /*Fin ABCD*/
        s.flush();
    }

    @Override
    public List<TbRutaReparto> buscaRutasReparto(Session s, int idProvincia, int idDistrito) throws Exception {
        List<TbRutaReparto> list = new ArrayList<TbRutaReparto>();
        try {
            list = this.tbRutaRepartoFacadeLocal.buscaRutasReparto(s, idProvincia, idDistrito);
            return list;
        } catch (Exception ex) {
            throw ex;
        }
    }

    @Override
    public List<TbRutaReparto> buscarRutasRepartoHabilitado(Session s, int idProvincia, int idDistrito) throws RuntimeException {
        return tbRutaRepartoFacadeLocal.buscarRutasRepartoHabilitado(s, idProvincia, idDistrito);
    }

    @Override
    public List<TbContratoSuministro> buscarByNumSolicitud(Session s, Long numSolicitud) throws Exception {
        return tbContratoSuministroFacadeLocal.buscarByNumSolicitud(s, numSolicitud);
    }

    @Override
    public TbSecuenciaReparto buscaSecuenciaRuta(Session s, long nunInscripcion) throws Exception {
        Criteria criteria = null;
        try {
            criteria = s.createCriteria(TbSecuenciaReparto.class).
                    add(Expression.eq("tbSecuenciaRepartoPK.numInscripcion", nunInscripcion));
            return (TbSecuenciaReparto) criteria.uniqueResult();
        } catch (Exception ex) {
            throw ex;
        }
    }

    @Override
    public boolean guardaSecuenciaReparto(Integer rutaReparto, Long inscripcion, Integer secuencia, String obs, Integer prov, Integer dist) throws Exception {
        boolean ban = false;
        Connection cn = null;
        CallableStatement cs = null;
        try {
            cn = this.dsComercial.getConnection();
            cs = cn.prepareCall("{ call f_secuenciar_reparto(?, ?, ?, ?, ?)}");
            cs.setInt(1, rutaReparto);
            cs.setLong(2, inscripcion);
            cs.setInt(3, secuencia);
            cs.setString(4, obs);
            cs.registerOutParameter(5, java.sql.Types.BOOLEAN);
            cs.execute();
            ban = cs.getBoolean(5);
            cs.close();
        } catch (Exception ex) {
            throw ex;
        } finally {
            if (cn != null && !cn.isClosed()) {
                cn.close();
            }
        }

        return ban;
    }

    @Override
    public TbSecuenciaReparto buscarSecuenciaReparto(Session s, TbSecuenciaRepartoPK repartoPK) throws Exception {
        Criteria criteria = null;
        try {
            criteria = s.createCriteria(TbSecuenciaReparto.class).
                    add(Expression.eq("tbSecuenciaRepartoPK.idCorrRutaReparto", repartoPK.getIdCorrRutaReparto())).
                    add(Expression.eq("tbSecuenciaRepartoPK.numInscripcion", repartoPK.getNumInscripcion()));
            return (TbSecuenciaReparto) criteria.uniqueResult();
        } catch (Exception ex) {
            throw ex;
        }
    }

    @Override
    public TbSecuenciaReparto buscarSecuenciaRepartoPorRutaReparto(Session s, int idCorrRutaReparto) throws Exception {
        Criteria criteria = null;
        //List<TbSecuenciaReparto>lista=null;
        TbSecuenciaReparto tbSecuenciaReparto = null;
        try {
            criteria = s.createCriteria(TbSecuenciaReparto.class).
                    add(Expression.eq("tbSecuenciaRepartoPK.idCorrRutaReparto", idCorrRutaReparto)).
                    add(Expression.eq("habilitada", true));
            tbSecuenciaReparto = (TbSecuenciaReparto) criteria.uniqueResult();
            return tbSecuenciaReparto;
        } catch (Exception ex) {
            throw ex;
        }
    }

    @Override
    public TbRutaReparto buscarRutaReparto(Session s, int idCorrRutaReparto) throws Exception {
        Criteria criteria = null;
        try {
            criteria = s.createCriteria(TbRutaReparto.class).
                    add(Expression.eq("idCorrRutaReparto", idCorrRutaReparto));
            return (TbRutaReparto) criteria.uniqueResult();
        } catch (Exception ex) {
            throw ex;
        }
    }

    @Override
    public List<TableBeanBinding_SecuenciaReparto> buscarTBBSecuenciasRutaReparto(Session s, int numCorrRuta) {
        List<TableBeanBinding_SecuenciaReparto> lista;
        Query consulta = s.getNamedQuery("TableBeanBinding_SecuenciaReparto.getListaSecuenciaReparto").setInteger(0, numCorrRuta);
        lista = consulta.list();
        return lista;
    }

    @Override
    public void realizarCambioTitularSuministro(Session s, TbSolicitudServicio tbSolicitudServicio, TbSuministro tbSuministro, TbCliente tbCliente, TbSuministroTitular tbSuministroTitular, TbSuministroTitular tbSuministroTitularOld, TbContratoSuministro contrato, TbContratoSuministroPendiente tbContratoSuministroPendiente, TbOficioRpta oficio, TbContratoSuministro contratoActual, TbSolicitudServicio tbSolicitudServicioCambioTitular) throws Exception {
        Transaction tx = s.beginTransaction();
        try {
            registrarTbCliente_ParaRS(s, tbCliente);
            if (tbSuministro.getTbClienteRucEstablecimiento() != null) {
                s.save(tbSuministro.getTbClienteRucEstablecimiento());
            }
            s.save(contrato);
            s.save(contratoActual);
            s.update(oficio);
            s.update(tbSolicitudServicio);
            s.update(tbSolicitudServicioCambioTitular);
            s.save(tbSuministroTitular);
            s.update(tbSuministroTitularOld);
            s.update(tbSuministro);
            s.delete(tbContratoSuministroPendiente);
            tx.commit();
        } catch (Exception ex) {
            if (tx != null) {
                tx.rollback();
            }
            throw ex;
        }
    }

    @Override
    public List<med_TableBeanBinding_HistoricoConsumoPeriodo> obtenerHistoricoConsumoPorSuministro(Session s, Long numInscripcion) throws RuntimeException {
        List<med_TableBeanBinding_HistoricoConsumoPeriodo> lista = null;
        try {
            Query consulta = s.getNamedQuery("med_TableBeanBinding_HistoricoConsumoPeriodo.consultarConsumosPorSuministro").setLong(0, numInscripcion);
            lista = consulta.list();
        } catch (RuntimeException e) {
            verlog.warn("AdministrarSuministroDAO-------->" + e.getMessage());
            throw e;
        }
        return lista;
    }

    @Override
    public TbAmbitoTarifarioCategoriaVolumenesAsignados getVoumenAsignadoSuministroPorCategoria(Session s, TbSuministro tbSuministro, TbCategoria tbCategoria) throws RuntimeException {
        TbAmbitoTarifarioCategoriaVolumenesAsignados volAsignado;
        try {
            TbDistritoAmbitoTarifario ambitoDistrito = (TbDistritoAmbitoTarifario) s.createCriteria(TbDistritoAmbitoTarifario.class)
                    .add(Restrictions.eq("tbDistritoAmbitoTarifarioPK", new TbDistritoPK(tbSuministro.getIdProvincia(), tbSuministro.getIdDistrito()))).uniqueResult();
            TbAmbitoTarifarioCategoria ambitoCategoria = (TbAmbitoTarifarioCategoria) s.createCriteria(TbAmbitoTarifarioCategoria.class)
                    .add(Restrictions.eq("tbCategoria", tbCategoria)).add(Restrictions.eq("tbAmbitoTarifario", ambitoDistrito.getIdAmbitoTarifario()))
                    .add(Restrictions.eq("habilitado", true)).uniqueResult();
            volAsignado = (TbAmbitoTarifarioCategoriaVolumenesAsignados) s.createCriteria(TbAmbitoTarifarioCategoriaVolumenesAsignados.class)
                    .add(Restrictions.eq("tbAmbitoTarifarioCategoria", ambitoCategoria)).add(Restrictions.eq("pmo", true))
                    .add(Restrictions.eq("habilitado", true)).uniqueResult();
        } catch (RuntimeException e) {
            throw e;
        }
        return volAsignado;
    }

    @Override
    public TbSuministroTitular buscarTbSuministroTitularDeSuministro(Session s, long numInscripcion) throws RuntimeException {
        return tbSuministroUsuarioFacadeLocal.buscarTbSuministroTitularDeSuministro(s, numInscripcion);
    }

    @Override
    public List<TbUnidadUso> buscarUnidadUsoPorNumInscripcion_DC(Session s, long num_inscripcion) throws RuntimeException {
        return tbUnidusoFacadeLocal.buscarUnidadUsoPorNumInscripcion_DC(s, num_inscripcion);
    }

    @Override
    public Long registrarSuministroReclamo(Session session, final long numInscripcion, final String idUsuario, final int idTipoFinalizacionReclamo, final long numDocumentoReclamo, final String idTipoDocumentoT, final String numDocumentoTitular) throws Exception {
        final Long[] numInscripcionNuevo = {null};
        try {
            session.doWork(new Work() {
                @Override
                public void execute(Connection cn) throws SQLException {
                    CallableStatement cs = cn.prepareCall("{ call f_duplicar_suministro(?,?,?,?,?,?,?) }");
                    cs.setLong(1, numInscripcion);
                    cs.setString(2, idUsuario);
                    cs.setInt(3, idTipoFinalizacionReclamo);
                    cs.setLong(4, numDocumentoReclamo);
                    cs.setString(5, idTipoDocumentoT);
                    cs.setString(6, numDocumentoTitular);
                    cs.registerOutParameter(7, java.sql.Types.BIGINT);
                    cs.execute();
                    numInscripcionNuevo[0] = cs.getLong(7);
                    cs.close();
                }
            });

        } catch (Exception ex) {
            throw ex;
        }
        return numInscripcionNuevo[0];
    }
    
    @Override
    public void actualizarIdCorrCategoriaSuministro(Session session, Long numInscripcion) throws RuntimeException {
        SQLQuery createSQLQuery;
        try {
            createSQLQuery = session.createSQLQuery("UPDATE tb_suministro SET id_corr_categoria = f_categoria_principal_suministro(:numInscripcion),desc_categoria = f_nombrecategoria(f_categoria_principal_suministro(:numInscripcion)) WHERE num_inscripcion = :numInscripcion");
            createSQLQuery.setParameter("numInscripcion", numInscripcion);
            int executeUpdate = createSQLQuery.executeUpdate();
        } catch (RuntimeException ex) {
            verlog.warn("actualizarIdCorrCategoriaSuministro-------->" + ex.getMessage());
            throw ex;
        }
    }
    
    @Override
    public void registrarFichaCatastral(Session s, TbFichaCatastral tbFicha, TbFichaCatastralCliente tbFichaCliente, TbFichaCatastralPredio tbFichaPredio, TbFichaCatastralPredioDireccion tbFichaPredioDireccion, TbFichaCatastralSuministro tbFichaSuministro, List<TbFichaCatastralUnidadUso> listFichaUnidadUso, TbFichaCatastralMedidor tbFichaMedidor, TbFichaCatastralConexionAgua tbFichaConexionAgua, TbFichaCatastralConexionDesague tbFichaConexionDesague, TbFichaCatastralCroquis tbFichaCatastralCroquis) throws Exception, RuntimeException {

        s.save(tbFicha);
        tbFichaCliente.setIdCorrFicha(tbFicha.getIdCorrFicha());
        tbFichaCliente.setTbFichaCatastral(tbFicha);
        s.save(tbFichaCliente);

        tbFichaPredio.setIdCorrFicha(tbFicha.getIdCorrFicha());
        tbFichaPredio.setTbFichaCatastral(tbFicha);
        s.save(tbFichaPredio);

        tbFichaPredioDireccion.setIdCorrFicha(tbFicha.getIdCorrFicha());
        tbFichaPredioDireccion.setTbFichaCatastral(tbFicha);
        s.save(tbFichaPredioDireccion);
        
        if (tbFichaSuministro != null) {
            tbFichaSuministro.setIdCorrFicha(tbFicha.getIdCorrFicha());
            tbFichaSuministro.setTbFichaCatastral(tbFicha);
            s.save(tbFichaSuministro);
        }

        for (TbFichaCatastralUnidadUso tfuu : listFichaUnidadUso) {
            tfuu.setTbFichaCatastral(tbFicha);
            s.save(tfuu);
        }
        if (tbFichaMedidor != null) {
            tbFichaMedidor.setIdCorrFicha(tbFicha.getIdCorrFicha());
            tbFichaMedidor.setTbFichaCatastral(tbFicha);
            s.save(tbFichaMedidor);
        }
        if (tbFichaConexionAgua != null) {
            tbFichaConexionAgua.setIdCorrFicha(tbFicha.getIdCorrFicha());
            tbFichaConexionAgua.setTbFichaCatastral(tbFicha);
            s.save(tbFichaConexionAgua);
        }
        if (tbFichaConexionDesague != null) {
            tbFichaConexionDesague.setIdCorrFicha(tbFicha.getIdCorrFicha());
            tbFichaConexionDesague.setTbFichaCatastral(tbFicha);
            s.save(tbFichaConexionDesague);
        }
        tbFichaCatastralCroquis.setTbFichaCatastral(tbFicha);
        s.save(tbFichaCatastralCroquis);

    }
    
    @Override
    public BigDecimal montoPendienteConvenioEnReciboNoDisponible(Session sesion, Long numInscripcion) throws RuntimeException {
        BigDecimal monto = BigDecimal.ZERO;
        try {
            monto = (BigDecimal) sesion.createSQLQuery("SELECT * FROM f_monto_pendiente_convenio_recibo_no_disponible(?)")
                    .setLong(0, numInscripcion)
                    .uniqueResult();
        } catch (RuntimeException e) {
            verlog.warn("montoPendienteConvenioEnReciboNoDisponible-------->" + e.getMessage());
            throw e;
        }
        return monto;
    }
    
    @Override
    public BigDecimal montoPendienteNoNegociable(Session sesion, Long numInscripcion) throws RuntimeException {
        BigDecimal monto = BigDecimal.ZERO;
        try {
            monto = (BigDecimal) sesion.createSQLQuery("SELECT * FROM f_monto_no_negociable_pendiente(?)")
                    .setLong(0, numInscripcion)
                    .uniqueResult();
        } catch (RuntimeException e) {
            verlog.warn("montoPendienteNoNegociable-------->" + e.getMessage());
            throw e;
        }
        return monto;
    }
    
    @Override
    public void reemplazarTitularSuministro(Session sesion, TbSuministroTitular tbSuministroUsuarioBaja, TbSuministroTitular tbSuministroUsuarioAlta, TbSuministro tbSuministro) throws Exception {
        Transaction transaccion = null;
        try {
            transaccion = sesion.beginTransaction();
            transaccion.begin();
            
            sesion.update(tbSuministro);
            sesion.flush();
            
            tbSuministroUsuarioAlta.setIdUsuarioRegistroAlta(servicioUsuario.getDniUsuario());
            sesion.save(tbSuministroUsuarioAlta);
            sesion.flush();
            
            tbSuministroUsuarioBaja.setIdUsuarioRegistroBaja(servicioUsuario.getDniUsuario());
            sesion.update(tbSuministroUsuarioBaja);
            sesion.flush();
            
            //Actualizamos titular de Predio(para el suministro)
            TbPredioTitular tbPredioTitular = (TbPredioTitular) sesion.createCriteria(TbPredioTitular.class).add(Restrictions.eq("numPredio", tbSuministro.getTbPredio().getNumPredio()))
                    .add(Restrictions.eq("habilitado", Boolean.TRUE))
                    .uniqueResult();
            if (tbPredioTitular != null) {//Existe PredioTitular
                tbPredioTitular.setIdTipoDocumentoT(tbSuministroUsuarioAlta.getTbCliente().getTbClientePK().getIdTipoDocumentoT());
                tbPredioTitular.setIdCliente(tbSuministroUsuarioAlta.getTbCliente().getTbClientePK().getIdCliente());
                tbPredioTitular.setIdProvincia(tbSuministroUsuarioAlta.getIdProvincia());
                tbPredioTitular.setIdDistrito(tbSuministroUsuarioAlta.getIdDistrito());
                tbPredioTitular.setFechaAlta(new Fecha().getDate());
                tbPredioTitular.setApellidoPaterno(tbSuministroUsuarioAlta.getTbCliente().getApellidoPaterno());
                tbPredioTitular.setApellidoMaterno(tbSuministroUsuarioAlta.getTbCliente().getApellidoMaterno());
                tbPredioTitular.setNombre(tbSuministroUsuarioAlta.getTbCliente().getNombreCliente());
                tbPredioTitular.setIdUsuarioRegistroAlta(servicioUsuario.getDniUsuario());
                sesion.update(tbPredioTitular);
                sesion.flush();
            }
            //Actualizamos Unidad de uso Cliente
            List<TbUnidadUso> unidadesUso = sesion.createCriteria(TbUnidadUso.class).add(Restrictions.eq("tbSuministro", tbSuministro)).add(Restrictions.eq("vigente", Boolean.TRUE)).list();
            for (TbUnidadUso tbUnidadUso : unidadesUso) {
                TbUnidadUsoCliente tbUnidadUsoCliente = (TbUnidadUsoCliente) sesion.createCriteria(TbUnidadUsoCliente.class).add(Restrictions.eq("tbUnidadUso", tbUnidadUso))
                        .add(Restrictions.eq("habilitado", Boolean.TRUE))
                        .uniqueResult();
                if (tbUnidadUsoCliente.getTbCliente().getTbClientePK().getIdTipoDocumentoT().equals(tbSuministroUsuarioBaja.getTbCliente().getTbClientePK().getIdTipoDocumentoT())
                        && tbUnidadUsoCliente.getTbCliente().getTbClientePK().getIdCliente().equals(tbSuministroUsuarioBaja.getTbCliente().getTbClientePK().getIdCliente())) {
                    //Damos de baja
                    tbUnidadUsoCliente.setFechaBaja(new Fecha().getDate());
                    tbUnidadUsoCliente.setHabilitado(Boolean.FALSE);
                    tbUnidadUsoCliente.setIdUsuarioRegistroBaja(servicioUsuario.getDniUsuario());
                    sesion.update(tbUnidadUsoCliente);
                    sesion.flush();
                    //Damos de alta
                    TbUnidadUsoCliente tbUnidadUsoClienteNuevo = new TbUnidadUsoCliente();
                    tbUnidadUsoClienteNuevo.setTbUnidadUso(tbUnidadUso);
                    tbUnidadUsoClienteNuevo.setTbCliente(tbSuministroUsuarioAlta.getTbCliente());
                    tbUnidadUsoClienteNuevo.setFechaAlta(new Fecha().getDate());
                    tbUnidadUsoClienteNuevo.setHabilitado(Boolean.TRUE);
                    tbUnidadUsoClienteNuevo.setIdUsuarioRegistroAlta(servicioUsuario.getDniUsuario());
                    sesion.save(tbUnidadUsoClienteNuevo);
                    sesion.flush();
                }

            }
            transaccion.commit();
        } catch (Exception e) {
            verlog.warn("reemplazarTitularSuministro-------->" + e.getMessage());
            if (transaccion != null) {
                transaccion.rollback();
            }
            e.printStackTrace();
            throw e;
        }
    }
    
    @Override
    public List<TbSuministroSubsidiado> suministrosSubsidiados(){
         Session s = null;
        List<TbSuministroSubsidiado> lista = null;
        try {
            s = Sesion.getSesionComercial();
            lista = s.getNamedQuery("TbSuministroSubsidiado.findAll").list();
        } finally {
            Sesion.cerrarSession(s);
        }
        return lista;
    }
    
    @Override
    public BigDecimal montoInteresMoratorioCalculadoSuministro(Session sesion, Long numInscripcion) throws RuntimeException {
        BigDecimal monto = BigDecimal.ZERO;
        try {
            monto = (BigDecimal) sesion.createSQLQuery("SELECT * FROM sp_fa_calculo_interes_moratorio_calculado_suministro(?)")
                    .setLong(0, numInscripcion)
                    .uniqueResult();
        } catch (RuntimeException e) {
            verlog.warn("montoInteresMoratorioCalculadoSuministro-------->" + e.getMessage());
            throw e;
        }
        return monto;
    }
    
    @Override
    public BigDecimal montoInteresMoratorioIncluidoSuministro(Session sesion, Long numInscripcion) throws RuntimeException {
        BigDecimal monto = BigDecimal.ZERO;
        try {
            monto = (BigDecimal) sesion.createSQLQuery("SELECT * FROM sp_fa_calculo_interes_moratorio_incluido_suministro(?)")
                    .setLong(0, numInscripcion)
                    .uniqueResult();
        } catch (RuntimeException e) {
            verlog.warn("montoInteresMoratorioIncluidoSuministro-------->" + e.getMessage());
            throw e;
        }
        return monto;
    }
    
    @Override
    public String obtenerNombreTitularSuministro(Session sesion, long numInscripcion) throws Exception {
        String nombreTitularSuministro = null;
        try {
            List<TbSuministroTitular> listTSuministroTitular = sesion.getNamedQuery("TbSuministroTitular.findTitularSuministroHabilitadoBySuministro")
                    .setLong("numInscripcion", numInscripcion)
                    .setBoolean("habilitado", Boolean.TRUE).list();
            if (listTSuministroTitular == null && listTSuministroTitular.isEmpty()) {
                throw new ExceptionComercial("EL SUMINISTRO NO TIENE TITULAR HABILITADO");
            }
            for(TbSuministroTitular tbSuministroTitular : listTSuministroTitular){
                if(tbSuministroTitular.getIdTipoResponsableT().equals(Parametro.IdTipoResponsableT_PROPIETARIO.getVal())) {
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
    
    /*
    @Override
    public TbSuministroSubsidiado obtenerSuministroSubsidiado(Long idCorrSuministroSubsidiado)throws Exception {
        Session s = null;
       TbSuministroSubsidiado tbSuministroSubsidiado;
        try {
            s = Sesion.getSesionComercial();
            tbSuministroSubsidiado = (TbSuministroSubsidiado)s.createQuery("TbSuministroSubsidiado t WHERE t.idCorrSuministroSubsidiado = :idCorrSuministroSubsidiado")
                                .setLong("idCorrSuministroSubsidiado", idCorrSuministroSubsidiado)
                                .setMaxResults(1)
                                .uniqueResult();
        } catch (Exception e) {
            throw e;
        } finally {
            Sesion.cerrarSession(s);
        }
        return tbSuministroSubsidiado;
    
    }  */
}
