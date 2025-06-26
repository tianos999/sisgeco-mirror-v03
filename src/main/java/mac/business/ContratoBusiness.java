/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package mac.business;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.List;

import org.hibernate.Session;
import org.hibernate.Transaction;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;

import catastro.dao.AdministrarFactibilidadDAOLocal;
import catastro.dao.AdministrarSuministroDAOLocal;
import comercial.dao.entity.TbSuministroFacadeLocal;
import comercial.entity.TbComportamientoComercial;
import comercial.entity.TbComprobantePago;
import comercial.entity.TbConceptos;
import comercial.entity.TbContratoSuministro;
import comercial.entity.TbContratoSuministroPendiente;
import comercial.entity.TbConvenio;
import comercial.entity.TbConvenioCuotas;
import comercial.entity.TbConvenioRecibos;
import comercial.entity.TbConvenioRecibosCargos;
import comercial.entity.TbConveniosSuministro;
import comercial.entity.TbCuentaCorriente;
import comercial.entity.TbCuentaCorrienteDetalle;
import comercial.entity.TbFactibilidad;
import comercial.entity.TbFactibilidadUu;
import comercial.entity.TbNota;
import comercial.entity.TbNotaDetalleCargos;
import comercial.entity.TbOficioRpta;
import comercial.entity.TbReciboColateral;
import comercial.entity.TbSeguimientoSolicitudServicio;
import comercial.entity.TbSolicitudDatosComplementarios;
import comercial.entity.TbSolicitudServicio;
import comercial.entity.TbSolicitudServiciosSolicitados;
import comercial.entity.TbSuministro;
import comercial.helper.Parametro;
import comercial.helper.Sesion;
import contabilidad.dao.AdministrarAsientosContabilidadDAO;
import exceptions.ExcepcionSolicitudByContrato;
import exceptions.ExceptionAdministrarContrato;
import exceptions.ExceptionAdministrarSolicitudes;
import exceptions.ExceptionComercial;
import facturacion.dao.AdministrarReciboDAOLocal;
import facturacionelectronica.dao.FacturacionElectronicaDAO;
import helper.Fecha;
import helper.Funciones;
import helperWeb.NombreTabla;
import jakarta.ejb.Stateless;
import mac.dao.AdministrarContratoDAOLocal;
import mac.dao.AdministrarSolicitudesDAOLocal;
import mac.dao.ConsultaMACDAOLocal;
import pojo.ConvenioCuota;
import pojo.ca_TableBeanBinding_BuscarSolicitud_Fact;
import seguridad.servicios.ServicioUsuario;
import servicio.ServicioDescObjetoTipo;
import servicio.ServicioParametros;
import sisgeco.seguridad.entity.TbUsuario;
import to.TO_ContratoSuministroPendiente;
import to.TO_ObjetoTipo;
import to.TO_TableBeanBinding_ContratoRegSuministro;

/**
 *
 * @author luico
 */
@Stateless
public class ContratoBusiness implements ContratoBusinessLocal {

    // Add business logic below. (Right-click in editor and choose
    // "Insert Code > Add Business Method")
    @Autowired
    private AdministrarAsientosContabilidadDAO administrarAsientosContabilidadDAO;
    @Autowired
    private AdministrarSuministroDAOLocal administrarSuministroDAOLocal;
    @Autowired
    private TbSuministroFacadeLocal tbSuministroFacadeLocal;
    @Autowired
    private FacturacionElectronicaDAO facturacionElectronicaDAO;
    private static Logger verlog = LoggerFactory.getLogger(ContratoBusiness.class);

    @Override
    public void registrarContratoNuevoSuministro(TbContratoSuministroPendiente tbContratoSuministroPendiente, TbOficioRpta tbOficioRpta) throws Exception {
        Session s = null;
        try {
            s = Sesion.getSesionComercial();
            administrarContratoDAOLocal.registrarContrato(s, tbContratoSuministroPendiente, tbOficioRpta);
        } catch (Exception e) {
            throw e;
        } finally {
            Sesion.cerrarSession(s);
        }
    }

    @Override
    public List<TbContratoSuministro> buscarByNumSolicitud(Long numSolicitud) throws Exception {
        List<TbContratoSuministro> lista = null;
        Session s = null;
        try {
            s = Sesion.getSesionComercial();
            lista = this.administrarContratoDAOLocal.buscarByNumSolicitud(s, numSolicitud);
        } catch (Exception e) {
        } finally {
            Sesion.cerrarSession(s);
        }
        return lista;
    }

    @Override
    public Long buscarInscripcionContrato(Long numSolicitud) throws Exception {
        Session s = null;
        Long num_inscripcion = null;
        try {
            s = Sesion.getSesionComercial();
            num_inscripcion = administrarContratoDAOLocal.buscarInscripcionContrato(s, numSolicitud);
        } catch (Exception e) {
            throw e;
        } finally {
            Sesion.cerrarSession(s);
        }
        return num_inscripcion;

    }

    @Override
    public TbContratoSuministro buscarContrato(Integer numContrato) throws Exception {
        Session s = null;
        TbContratoSuministro tbContratoSuministro = null;
        try {
            s = Sesion.getSesionComercial();
            tbContratoSuministro = administrarContratoDAOLocal.buscarContrato(s, numContrato);
            if (tbContratoSuministro != null) {
                if (tbContratoSuministro.getNumSolicitud() != null) {
                    TbSolicitudServicio tbSolicitudServicio = administrarSolicitudesDAOLocal.buscarSolicitudServicio(s, tbContratoSuministro.getNumSolicitud());
                    servicioUsuario.verificarUsuarioProvDist(tbSolicitudServicio.getIdProvincia(), tbSolicitudServicio.getIdDistrito());
                }else verlog.debug("CONTRATO A VERIFICAR USUARIO PROVINCIA DISTRITO NO TIENE NUMERO DE SOLICITUD EN LA tbContratoSuministro.");
            }

        } catch (Exception e) {
            throw e;
        } finally {
            Sesion.cerrarSession(s);
        }
        return tbContratoSuministro;
    }

    @Override
    public TbContratoSuministro buscarContratoPorIdConvenio(Long idCorrConvenio) throws Exception {
        Session s = null;
        TbContratoSuministro tbContratoSuministro = null;
        try {
            s = Sesion.getSesionComercial();
            tbContratoSuministro = administrarContratoDAOLocal.buscarContratoPorIdConvenio(s, idCorrConvenio);
        } catch (Exception e) {
            throw e;
        } finally {
            Sesion.cerrarSession(s);
        }
        return tbContratoSuministro;
    }

    @Override
    public TO_TableBeanBinding_ContratoRegSuministro buscarSolicitudContrato(long numSolicitud, int tipo_busqueda) throws ExceptionAdministrarContrato, Exception {
        TO_TableBeanBinding_ContratoRegSuministro to_TableBeanBinding_ContratoRegSuministro = null;
        Session s = null;
        BigDecimal monto = BigDecimal.ZERO;
        Integer idFormaPagoT = 0;
        try {
            s = Sesion.getSesionComercial();
            TbSolicitudServicio tbSolServ = administrarSolicitudesDAOLocal.buscarSolicitudServicio_OficioRpta(s, numSolicitud);
            if (tbSolServ == null) {
                throw new ExcepcionSolicitudByContrato("NO EXISTE SOLICITUD DE SERVICIO NUM. " + numSolicitud);
            }

            Long numSolInicial = administrarSolicitudesDAOLocal.buscarNumSolInicial_Sol(s, numSolicitud);
            if (numSolInicial == null) {
                throw new ExcepcionSolicitudByContrato("LA SOLICITUD DE SERVICIO N° " + numSolicitud + " NO HA SIDO GENERADA DE UN OFICIO DE RESPUESTA");
            }

            TbFactibilidad tbFactibilidad = administrarFactibilidadDAOLocal.buscarFactibilidadPorNumSolicitud(s, numSolInicial);
            if (tbFactibilidad == null) {
                throw new ExcepcionSolicitudByContrato("CONTRATO NO CUENTA CON FACTIBILIDAD DE SERVICIOS");
            } else {
                if (!tbFactibilidad.getCoaguaResultadoFactibilidad() && !tbFactibilidad.getCodesaResultadoFactibilidad()) {
                    throw new ExcepcionSolicitudByContrato("FACTIBILIDAD DE SERVICIOS NO HA APROBADO NINGUNO DE LOS SERVICIOS");
                }
            }

            TbReciboColateral buscarReciboColateral = consultaMACDAOLocal.buscarReciboColateral(s, numSolicitud);
            if (buscarReciboColateral != null) {
                if (buscarReciboColateral.getIdEstadoReciboT() == 3) {
                    throw new ExcepcionSolicitudByContrato("RECIBO COLATERAL HA SIDO ANULADO. ");
                }

                if (buscarReciboColateral.getIdEstadoReciboT() == 1) {//Pendiente
                    idFormaPagoT = 2;
                } else {
                    idFormaPagoT = 1;
                }
            }
            
            TbComprobantePago comprobanteElectronico = facturacionElectronicaDAO.buscarComprobantePagoNumSolicitud(s, numSolicitud);
            if (comprobanteElectronico != null) {
                if (comprobanteElectronico.getIdEstadoReciboT() == 3 || comprobanteElectronico.getIdEstadoReciboT() == 13) {
                    throw new ExcepcionSolicitudByContrato("COMPROBANTE ELECTRÓNICO HA SIDO ANULADO. ");
                } else if (comprobanteElectronico.getIdEstadoReciboT() != 2) {
                    throw new ExcepcionSolicitudByContrato("COMPROBANTE ELECTRÓNICO " + comprobanteElectronico.getReccolSerie() + "-" + comprobanteElectronico.getReccolCodigo() + "-" + comprobanteElectronico.getReccolVerificacion() + " NO HA SIDO PAGADO. ");
                } else {
                    idFormaPagoT = 1;
                }
            }

            if (tipo_busqueda == 1) {
                TbContratoSuministroPendiente tbContratoSuministroPendiente = s.createQuery("from TbContratoSuministroPendiente as o where o.numSolicitud=? ", TbContratoSuministroPendiente.class)
                		.setParameter(1, numSolicitud)
                		.getSingleResult();
                if (tbContratoSuministroPendiente != null) {
                    throw new ExcepcionSolicitudByContrato("ESTA SOLICITUD CUENTA CON UN CONTRATO PENDIENTE DE FIRMAR");
                }
            }

            ca_TableBeanBinding_BuscarSolicitud_Fact tbSolicitudServicio = administrarFactibilidadDAOLocal.buscarSolicitud_Fact(s, numSolInicial);
            if (tbSolicitudServicio == null) {
                throw new ExcepcionSolicitudByContrato("NO SE ENCUENTRA SOLICITUD DE SERVICIO INICIAL DE LA SOLICITUD");
            }

            String tipoServFact = tbFactibilidad.getIdTipoServicioFactibleT();
            if (tipoServFact.equals(Parametro.IdTipoServicioT_SIN_SERVICIO.toString())) {
                throw new ExcepcionSolicitudByContrato("NO SE PUEDE GENERAR CONTRATO PORQUE NINGUN SERVICIO ES FACTIBLE");
            }

            TbSeguimientoSolicitudServicio ultimo = administrarSolicitudesDAOLocal.buscarUltimoSeguimientoSolicitudServicio(s, numSolicitud);
            if (ultimo == null) {
                throw new ExceptionAdministrarSolicitudes("SOLICITUD " + numSolicitud + " NO CUENTA CON SEGUIMIENTO");
            }
            boolean estaEnMac = Parametro.IdArea_COMERCIALIZACION.compare(ultimo.getIdAreaSiguienteT());
            boolean estaEnRec = Parametro.IdArea_RECAUDACION.compare(ultimo.getIdAreaSiguienteT());
            if (!estaEnMac && !estaEnRec) {
                throw new ExcepcionSolicitudByContrato("SOLICITUD SERVICIO NUM. " + numSolicitud + ", DEBE SER DERIVADA A COMERCIALIZACION O RECAUDACION");
            }

//            for (TbOficioRptaDetalleServicios detalleServicios : administrarFactibilidadDAOLocal.buscarOficioDetalle(s, tbSolServ.getTbOficioRpta().getTbOficioRptaPK().getOficioNumero(), tbSolServ.getTbOficioRpta().getTbOficioRptaPK().getOficioAnio())) {
//                monto = monto.add(detalleServicios.getMontoIncIgv());
//            }
            monto = monto.add(tbSolServ.getTotal());
            String descEstablecimiento = "";
            if (tbSolServ.getTbSolicitudClienteRucEstablecimiento() != null) {
                descEstablecimiento = tbSolServ.getTbSolicitudClienteRucEstablecimiento().getRazonSocial();
            }
            monto = Funciones.redondeaMonto(monto);

            to_TableBeanBinding_ContratoRegSuministro = new TO_TableBeanBinding_ContratoRegSuministro();
            to_TableBeanBinding_ContratoRegSuministro.setIdDistrito(tbSolicitudServicio.getDistrito());
            to_TableBeanBinding_ContratoRegSuministro.setIdProvincia(tbSolicitudServicio.getProvincia());
            to_TableBeanBinding_ContratoRegSuministro.setNumFactibilidad(tbFactibilidad.getNumFactibilidad());
            List<TbFactibilidadUu> listaUnidUsoFactibilidad =
            	    s.createNamedQuery("TbFactibilidadUu.findBynumFactibilidad", TbFactibilidadUu.class)
            	     .setParameter("numFactibilidad", tbFactibilidad.getNumFactibilidad())
            	     .list();
            
            
            to_TableBeanBinding_ContratoRegSuministro.setListCategorias(convertirListaUnidUsoFactibilidadaTO(listaUnidUsoFactibilidad));
            to_TableBeanBinding_ContratoRegSuministro.setMonto(monto.doubleValue());
            to_TableBeanBinding_ContratoRegSuministro.setCuotaInicial(Double.parseDouble(Parametro.IdCuotaInicialConvenioNuevaConexion.getVal()));
            Double montoInicial = Double.parseDouble(Parametro.IdCuotaInicialConvenioNuevaConexion.getVal()) * monto.doubleValue();
            to_TableBeanBinding_ContratoRegSuministro.setMontoInicial(Funciones.redondeaMonto(BigDecimal.valueOf(montoInicial)).doubleValue());
            to_TableBeanBinding_ContratoRegSuministro.setMontoPlazo(Funciones.redondeaMonto(BigDecimal.valueOf(monto.doubleValue() - montoInicial)).doubleValue());
            to_TableBeanBinding_ContratoRegSuministro.setMaxNroCuotas(Parametro.IdMaxCuotasConvenioNuevaConexion.getInt());
            to_TableBeanBinding_ContratoRegSuministro.setNumSolicitud(numSolInicial);
            to_TableBeanBinding_ContratoRegSuministro.setNumSolicitudActual(numSolicitud);
            to_TableBeanBinding_ContratoRegSuministro.setIdServFactibles(Integer.parseInt(tipoServFact));
            to_TableBeanBinding_ContratoRegSuministro.setDescServFactibles(servicioDescObjetoTipo.getDescObjeto(NombreTabla.tipo_servicio, tipoServFact));
            to_TableBeanBinding_ContratoRegSuministro.setServSolicitados(tbSolicitudServicio.getServicios());
            to_TableBeanBinding_ContratoRegSuministro.setNombreCliente(tbSolicitudServicio.getNombre());
            to_TableBeanBinding_ContratoRegSuministro.setIdCliente(tbSolicitudServicio.getCodigo());
            to_TableBeanBinding_ContratoRegSuministro.setDireccionCliente(tbSolicitudServicio.getDireccion());
            to_TableBeanBinding_ContratoRegSuministro.setDescripcionEstablecimiento(descEstablecimiento);
            to_TableBeanBinding_ContratoRegSuministro.setIdFormaPagoT(idFormaPagoT);//es 0 cuando el no existe recibo colateral

        } catch (ExceptionAdministrarContrato ed) {
            throw ed;
        } catch (Exception e) {
            throw e;
        } finally {
            Sesion.cerrarSession(s);
        }
        return to_TableBeanBinding_ContratoRegSuministro;
    }

    private List<TO_ObjetoTipo> convertirListaUnidUsoFactibilidadaTO(List<TbFactibilidadUu> listaUnidUsoFactibilidad) {
        List<TO_ObjetoTipo> lista = new ArrayList<TO_ObjetoTipo>(1);
        for (TbFactibilidadUu temp : listaUnidUsoFactibilidad) {
            TO_ObjetoTipo toot = new TO_ObjetoTipo();
            toot.setId(String.valueOf(temp.getIdCategoriaTarifariaT()));
            lista.add(toot);
        }
        return lista;
    }

    @Override
    public boolean registrarContratoNuevoSuministro(TbContratoSuministroPendiente tbContratoSuministro) throws Exception {
        long numSolicitud = tbContratoSuministro.getNumSolicitud();
        Session s = null;
        boolean ban = false;
        try {
            s = Sesion.getSesionComercial();
            List<TbContratoSuministro> listaContratoSumi = this.administrarContratoDAOLocal.buscarByNumSolicitud(s, numSolicitud);
            if (listaContratoSumi != null && listaContratoSumi.size() > 0) {
                throw new ExcepcionSolicitudByContrato("LA SOLICITUD NUM. " + numSolicitud + " YA CUENTA CON UN CONTRATO GENERADO");
            }
            Long numSolInicial = administrarSolicitudesDAOLocal.buscarNumSolInicial_Sol(s, numSolicitud);
            if (numSolInicial == null) {
                throw new ExcepcionSolicitudByContrato("LA SOLICITUD DE SERVICIO NO HA SIDO GENERADA DE UN OFICIO DE RESPUESTA");
            }
            TbFactibilidad factibilidad = administrarFactibilidadDAOLocal.buscarFactibilidadPorNumSolicitud(s, numSolInicial);
            if (factibilidad == null) {
                throw new ExcepcionSolicitudByContrato("LA SOLICITUD DE SERVICIO INICIAL NO TIENE FACTIBILIDAD");
            }
            long numFactibilidad = factibilidad.getNumFactibilidad();
            List<TbFactibilidadUu> lista = administrarFactibilidadDAOLocal.buscarFactibilidadUu(s, numFactibilidad);

            TbOficioRpta tbOficioRpta = administrarFactibilidadDAOLocal.buscarActualOficioRpta(s, numSolInicial);
            if (tbOficioRpta == null) {
                throw new ExcepcionSolicitudByContrato("NO SE ENCUENTRA OFICIO DE RESPUESTA DE LA SOLICITUD");
            }
            tbContratoSuministro.setIdTipoServicioT(factibilidad.getIdTipoServicioFactibleT());
            tbContratoSuministro.setCantUnidadUso(lista.size());
            tbContratoSuministro.setFechaInicio(new Fecha().getDate());
            tbContratoSuministro.setIdDiametroConexionT(factibilidad.getCoaguaResultadoFactibilidad() ? factibilidad.getIdCoaguaDiametroT() : null);
            tbContratoSuministro.setIdDiametroDesagueT(factibilidad.getCodesaResultadoFactibilidad() ? factibilidad.getIdCodesaDiametroT() : null);
            Long numInscripcionGenerado = 
            		s.createNativeQuery("SELECT nextval('se_suministro')", Long.class)
            		.getSingleResult();
            
            
            tbContratoSuministro.setNumInscripcion(numInscripcionGenerado);
            ban = administrarContratoDAOLocal.registrarContrato(s, tbContratoSuministro, tbOficioRpta);
        } catch (Exception e) {
            throw e;
        } finally {
            Sesion.cerrarSession(s);
        }
        return ban;
    }

    @Override
    public TbContratoSuministro buscarContratoPorNumInscrip(Long numSuministro) throws Exception {
        Session s = null;
        TbContratoSuministro tbContratoSuministro = null;
        try {
            s = Sesion.getSesionComercial();
            tbContratoSuministro = this.administrarContratoDAOLocal.buscarContratoPorNumInscrip(s, numSuministro);
        } catch (Exception e) {
            throw e;
        } finally {
            Sesion.cerrarSession(s);
        }
        return tbContratoSuministro;

    }

    @Override
    public void actualizarContratoFirmado(TO_ContratoSuministroPendiente tO_ContratoSuministroPendiente) throws Exception {
        Session s = null;
        Transaction transaccion = null;

        try {
            TbSolicitudServicio tbSolicitudServicio;
            Date now = Calendar.getInstance().getTime();
            s = Sesion.getSesionComercial();
            TbUsuario usuario = servicioUsuario.getUsuario();
            transaccion = s.beginTransaction();
            TbSuministro tbSuministro = administrarSuministroDAOLocal.buscarSuministro(s, tO_ContratoSuministroPendiente.getNumInscripcion());
            String idServicioContratado;
            String idTipoServicioT = tO_ContratoSuministroPendiente.getIdTipoServicioT();
            if (tbSuministro != null) {
                idServicioContratado = Parametro.IdTipoServicioT_AGUA_Y_DESAGUE.getVal();
                TbContratoSuministro contratoActual = tbSuministro.getTbContratoSuministro();
                contratoActual.setNumInscripcionOld(tbSuministro.getNumInscripcion());
                contratoActual.setNumInscripcion(-1L);
                tO_ContratoSuministroPendiente.setIdDiametroConexionT(Parametro.IdTipoServicioT_AGUA.compare(tbSuministro.getIdTipoServicioT()) ? contratoActual.getIdDiametroConexionT() : tO_ContratoSuministroPendiente.getIdTipoServicioT());
                tO_ContratoSuministroPendiente.setIdDiametroDesagueT(Parametro.IdTipoServicioT_DESAGUE.compare(tbSuministro.getIdTipoServicioT()) ? contratoActual.getIdDiametroDesagueT() : tO_ContratoSuministroPendiente.getIdDiametroDesagueT());
                s.merge(contratoActual);
            } else {
                idServicioContratado = tO_ContratoSuministroPendiente.getIdTipoServicioT();
            }
            TbContratoSuministroPendiente tbContratoSuministroPendiente = new TbContratoSuministroPendiente(tO_ContratoSuministroPendiente.getIdCorrNumContratoPendiente());
            tbContratoSuministroPendiente.setNumInscripcion(tO_ContratoSuministroPendiente.getNumInscripcion());
            TbContratoSuministro contrato_firmado = new TbContratoSuministro(tO_ContratoSuministroPendiente.getIdCorrNumContratoPendiente());

            contrato_firmado.setIdCorrNumContrato(tO_ContratoSuministroPendiente.getIdCorrNumContratoPendiente());
            contrato_firmado.setCantUnidadUso(tO_ContratoSuministroPendiente.getCantUnidadUso());
            contrato_firmado.setCuotaMensual(tO_ContratoSuministroPendiente.getCuotaMensual());
            contrato_firmado.setFechaFin(tO_ContratoSuministroPendiente.getFechaFin());
            contrato_firmado.setFechaInicio(now);
            contrato_firmado.setFlagPtoAgua(tO_ContratoSuministroPendiente.getFlagPtoAgua());
            contrato_firmado.setFondoGarantia(tO_ContratoSuministroPendiente.getFondoGarantia());
            contrato_firmado.setIdCategoria(tO_ContratoSuministroPendiente.getIdCategoria());
            contrato_firmado.setIdDiametroConexionT(tO_ContratoSuministroPendiente.getIdDiametroConexionT());
            contrato_firmado.setIdDiametroDesagueT(tO_ContratoSuministroPendiente.getIdDiametroDesagueT());
            contrato_firmado.setIdFormaPagoT(tO_ContratoSuministroPendiente.getIdFormaPagoT());
            contrato_firmado.setIdTipoDuracionContratoT(tO_ContratoSuministroPendiente.getIdTipoDuracionContratoT());
            contrato_firmado.setIdTipoServicioT(idServicioContratado);
            contrato_firmado.setInteres(tO_ContratoSuministroPendiente.getInteres());
            contrato_firmado.setMonto(tO_ContratoSuministroPendiente.getMonto());
            contrato_firmado.setNumCuotas(tO_ContratoSuministroPendiente.getNumCuotas());
            contrato_firmado.setNumMeses(tO_ContratoSuministroPendiente.getNumMeses());
            contrato_firmado.setNumSolicitud(tO_ContratoSuministroPendiente.getNumSolicitud());
            contrato_firmado.setPenalidad(tO_ContratoSuministroPendiente.getPenalidad());
            contrato_firmado.setUnidadesUso(tO_ContratoSuministroPendiente.getUnidadesUso());
            contrato_firmado.setPlazo(tO_ContratoSuministroPendiente.getPlazo());
            contrato_firmado.setNumInscripcion(tO_ContratoSuministroPendiente.getNumInscripcion());
            transaccion.begin();
            s.persist(contrato_firmado);
            s.remove(tbContratoSuministroPendiente);
            if (tbSuministro != null) {
                tbSuministro.setTbContratoSuministro(contrato_firmado);
                s.merge(tbSuministro);
            }
            TbOficioRpta oficioRpta = 
            		s.createQuery(
            		"from TbOficioRpta  as o where o.idCorrNumContratoPendiente=? and o.flagAnulado = false ", TbOficioRpta.class)
            		.setParameter(1, contrato_firmado.getIdCorrNumContrato()).getSingleResult();
            
            
            
            oficioRpta.setTbContratoSuministro(contrato_firmado);
            oficioRpta.setIdCorrNumContratoPendiente(null);
            s.merge(oficioRpta);
            
            TbReciboColateral tbReciboColateral = consultaMACDAOLocal.buscarReciboColateral(s, tO_ContratoSuministroPendiente.getNumSolicitud());
            
            if (contrato_firmado.getIdFormaPagoT().equals(Parametro.IdFormaPagoT_CREDITO.getVal())) {
                TbConvenio tbConvenio = new TbConvenio();
                tbConvenio.setFechaCelebracion(now);
                tbConvenio.setIdEstadoConvenioT(Parametro.IdEstadoConvenio_ACTIVO.getVal());
                tbConvenio.setHoraCelebracion(now);
                TbSolicitudServicio solicitudServicio = administrarSolicitudesDAOLocal.buscarSolicitudServicio(s, (tO_ContratoSuministroPendiente.getNumSolicitud() != null ? tO_ContratoSuministroPendiente.getNumSolicitud() : 0));
                tbConvenio.setIdProvincia((solicitudServicio != null ? solicitudServicio.getIdProvincia() : null));
                tbConvenio.setIdDistrito((solicitudServicio != null ? solicitudServicio.getIdDistrito() : null));
                tbConvenio.setNumInscripcion((tO_ContratoSuministroPendiente.getNumInscripcion() != null) ? tO_ContratoSuministroPendiente.getNumInscripcion() : null);
                tbConvenio.setIdUsuarioRegistro(usuario.getIdUsuario());
                tbConvenio.setNombreUsuarioRegistro(usuario.getNombreCalculado());
                tbConvenio.setIdUsuarioAnulado(null);
                tbConvenio.setNombreUsuarioAnulado(null);
                tbConvenio.setIdTipoSolicitanteConvenioT(Parametro.IdTipoSolicitanteConvenio_TITULAR.getVal());                
                if (Parametro.IdTipoServicioT_AGUA.compare(idTipoServicioT)) {
                    tbConvenio.setIdTipoConvenioT(Parametro.IdTipoConvenio_POR_CONEXION_AGUA.getVal());
                } else if (Parametro.IdTipoServicioT_DESAGUE.compare(idTipoServicioT)) {
                    tbConvenio.setIdTipoConvenioT(Parametro.IdTipoConvenio_POR_CONEXION_DESAGUE.getVal());
                } else if (Parametro.IdTipoServicioT_AGUA_Y_DESAGUE.compare(idTipoServicioT)) {
                    tbConvenio.setIdTipoConvenioT(Parametro.IdTipoConvenio_POR_CONEXION_AGUA_DESAGUE.getVal());
                }

                s.persist(tbConvenio);
                s.flush();
                int totalCuotas = tO_ContratoSuministroPendiente.getNumCuotas();
                BigDecimal montoPlazo = new BigDecimal(tO_ContratoSuministroPendiente.getPlazo().toString());
                BigDecimal cuotaMensual = new BigDecimal(tO_ContratoSuministroPendiente.getCuotaMensual().toString());
                BigDecimal cuotaInicial = new BigDecimal(tO_ContratoSuministroPendiente.getCuotaInicial().toString());
                BigDecimal tasaInteresContrato = new BigDecimal(tO_ContratoSuministroPendiente.getInteres().toString());
                long idCorrConvenios = tbConvenio.getIdCorrConvenios();
                ConvenioCuota convenioCuota = new ConvenioCuota(idCorrConvenios, cuotaInicial, cuotaMensual, montoPlazo, totalCuotas, tasaInteresContrato);

                List<TbConvenioCuotas> listaTbConvenioCuotases = convenioBusinessLocal.generarListaConvenioCuotas(convenioCuota, null , null, false);

                for (TbConvenioCuotas tbConvenioCuotas : listaTbConvenioCuotases) {
                    s.persist(tbConvenioCuotas);
                    s.flush();
                    totalCuotas++;
                }

                TbConveniosSuministro tbConveniosSuministro = new TbConveniosSuministro();
                tbConveniosSuministro.setNumInscripcion(contrato_firmado.getNumInscripcion());
                tbConveniosSuministro.setTbConvenio(tbConvenio);
                tbConveniosSuministro.setIdTipoSolicitanteConvenioT(Parametro.IdTipoSolicitanteConvenio_TITULAR.getVal());
                s.persist(tbConveniosSuministro);
                s.flush();
                TbNota tbNota = new TbNota();
                tbNota.setNotaCodigo(administrarReciboDAOLocal.getSiguienteCodNotaPago(s));
                tbNota.setNotaSerie(servicioParametros.getSerie_nota_pago());
                tbNota.setNotaVerificacion(administrarReciboDAOLocal.getCodigoVerificacionNota());
                tbNota.setIdEstadoNotaT((short) Parametro.IdEstadoPagoN_PENDIENTE.getInt());
                tbNota.setFechaEmision(now);
                tbNota.setFechaVencimiento(now);
                tbNota.setMontoPendiente(tO_ContratoSuministroPendiente.getCuotaInicial());
                tbNota.setIgvUtilizado(servicioParametros.getIgv().toString());
                tbNota.setIgvCalculado(BigDecimal.ZERO);
                tbNota.setTotalNota(tO_ContratoSuministroPendiente.getCuotaInicial());
                tbNota.setTotalPagoUsuario(tO_ContratoSuministroPendiente.getCuotaInicial());
                tbNota.setRedondeo(BigDecimal.ZERO);
                tbNota.setIdUsuarioGeneracion(usuario.getIdUsuario());
                tbNota.setIdAreaSiguienteT(Parametro.IdArea_CATASTRO_COMERCIAL.getVal());
                tbSolicitudServicio = administrarSolicitudesDAOLocal.buscarSolicitudServicio(s, tO_ContratoSuministroPendiente.getNumSolicitud());
                List<TbSolicitudDatosComplementarios> listaDatosComplementariosSolicitud = (List<TbSolicitudDatosComplementarios>) tbSolicitudServicio.getTbSolicitudDatosComplementariosCollection();
                int id_provincia = 0;
                int id_distrito = 0;
                String direccionCompleta = null;
                for (TbSolicitudDatosComplementarios temp : listaDatosComplementariosSolicitud) {
                    if (temp.getTbSolicitudDatosComplementariosPK().getIdTipoComplementoSolicitudT().equals(Parametro.IdTipoComplementoSolicitudT_SOLICITANTE.getVal())) {
                        tbNota.setIdCliente(temp.getCodigoCliente());
                        tbNota.setIdTipoDocumentoT(temp.getIdTipoDocumentoT());
                        String nombreCliente;
                        if (temp.getIdTipoDocumentoT().equals(Parametro.IdTipoDocumentoT_RUC.getVal())) {
                            nombreCliente = temp.getNombre();
                        } else {
                            nombreCliente = temp.getApellidoPaterno() + " " + temp.getApellidoMaterno() + ", " + temp.getNombre();
                        }
                        tbNota.setNombreCompletoCliente(nombreCliente);
                    }

                    if (temp.getTbSolicitudDatosComplementariosPK().getIdTipoComplementoSolicitudT().equals(Parametro.IdTipoComplementoSolicitudT_PREDIO.getVal())) {
                        id_provincia = temp.getIdProvincia();
                        id_distrito = temp.getIdDistrito();
                        direccionCompleta = temp.getDireccion();
                    }
                }
                tbNota.setNumSolicitud(tO_ContratoSuministroPendiente.getNumSolicitud());
                tbNota.setNumInscripcion(tO_ContratoSuministroPendiente.getNumInscripcion());
                tbNota.setIdTipoNota((short) Parametro.IdTipoNotaT_PAGO.getInt());
                tbNota.setDireccionCompleta(direccionCompleta);

                tbNota.setIdDistrito(id_distrito);
                tbNota.setIdProvincia(id_provincia);

                tbNota.setMensajeAviso("");
                tbNota.setMensajeBasico("");
                tbNota.setMensajeDirigido("");
                tbNota.setMensajeEspecial("");
                tbNota.setFlagResponsabilidadPago(Boolean.FALSE);
                s.persist(tbNota);
                s.flush();
                List<TbNotaDetalleCargos> listaDetalleCargos = new ArrayList<TbNotaDetalleCargos>(1);
                TbNotaDetalleCargos tbNotaDetalleCargos = new TbNotaDetalleCargos();
                tbNotaDetalleCargos.setTbNota(tbNota);
                tbNotaDetalleCargos.setMontoCargado(tO_ContratoSuministroPendiente.getCuotaInicial());
                int cuotaInicialConvenio = 0;
                tbNotaDetalleCargos.setNumCuota(cuotaInicialConvenio);
                tbNotaDetalleCargos.setTotalCuotas(totalCuotas);
                tbNotaDetalleCargos.setImponible(false);
                TbConceptos tbConceptos =
                	    s.createNamedQuery("TbConceptos.findByIdConcepto", TbConceptos.class)
                	    .setParameter("idConcepto", Parametro.IdConcepto_CuotaConvenio.getInt())
                	     .getSingleResult();
                
                tbNotaDetalleCargos.setConceptoCargo("CONVENIO N° " + tbConvenio.getIdCorrConvenios() + " CUOTA INICIAL");
                tbNotaDetalleCargos.setTbConceptos(tbConceptos);
                tbNotaDetalleCargos.setTbConvenio(tbConvenio);
                s.persist(tbNotaDetalleCargos);
                //COMO SÓLO HAY UN CARGO... LE AGREGO EL CARGO POR REDONDEO
                TbNotaDetalleCargos tbNotaDetalleCargosRedondeo = getNotaDetalleCargosRedondeo(s, tbNota);
                s.persist(tbNotaDetalleCargosRedondeo);
                s.flush();
                listaDetalleCargos.add(tbNotaDetalleCargos);
                listaDetalleCargos.add(tbNotaDetalleCargosRedondeo);
                //registrando asiento contable Nota de Pago
                registrarAsientoContableNota(s, tbNota, listaDetalleCargos);
                
                tbReciboColateral.setIdEstadoReciboT(Long.parseLong(Parametro.IdEstadoPagoRC_PENDIENTE_CONVENIO.getVal()));
                tbReciboColateral.setFechaCancelado(now);
                tbReciboColateral.setIdUsuarioPago(usuario.getIdUsuario());
                tbReciboColateral.setFlagEnConvenio(true);
                
                TbConvenioRecibos tbConvenioRecibos = new TbConvenioRecibos();
                tbConvenioRecibos.setFlagPendiente(true);
                tbConvenioRecibos.setTbConvenio(tbConvenio);
                tbConvenioRecibos.setTbReciboColateral(tbReciboColateral);
                tbConvenioRecibos.setMontoPendienteActual(tbReciboColateral.getTotalPendiente());
                tbConvenioRecibos.setMontoPendienteOriginal(tbReciboColateral.getTotalPendiente());
                s.persist(tbConvenioRecibos);
                /*LOS CARGOS DEL COLETERAL PARA EL CONVENIO SE CAMBIO PARA OBTENER DE LOS SERVICIOS SOLICITADOS
                 YA QUE DICHOS MONTOS SE COBRAN EN EL COLATERAL Y NO TENER DIFERENCIA DE DECIMALES*/
                List<TbSolicitudServiciosSolicitados> listCargos = new ArrayList<TbSolicitudServiciosSolicitados>(tbSolicitudServicio.getTbSolicitudServiciosSolicitadosCollection());
                for (TbSolicitudServiciosSolicitados sss : listCargos) {
                    if (sss.getPrecio().compareTo(BigDecimal.ZERO) == 1) {
                        TbConceptos conceptoCargo = sss.getTbServicio().getTbConceptos();
                        TbConvenioRecibosCargos tbConvenioRecibosCargos = new TbConvenioRecibosCargos();
                        tbConvenioRecibosCargos.setTbConvenioRecibos(tbConvenioRecibos);
                        tbConvenioRecibosCargos.setIdConcepto(conceptoCargo.getIdConcepto());
                        tbConvenioRecibosCargos.setFlagPendiente(true);
                        tbConvenioRecibosCargos.setMontoPendienteActual(sss.getPrecio());
                        tbConvenioRecibosCargos.setMontoPendienteOriginal(sss.getPrecio());
                        tbConvenioRecibosCargos.setConceptoCargo(sss.getTbServicio().getDescripcion());
                        tbConvenioRecibosCargos.setNumServicio(Long.valueOf(sss.getTbServicio().getNumServicio()));
                        s.persist(tbConvenioRecibosCargos);
                    }
                }
                TbConvenioRecibosCargos cargoIGV = new TbConvenioRecibosCargos();
                cargoIGV.setTbConvenioRecibos(tbConvenioRecibos);
                cargoIGV.setIdConcepto(Parametro.IdConcepto_IGV.getInt());
                cargoIGV.setFlagPendiente(true);
                cargoIGV.setMontoPendienteActual(tbReciboColateral.getIgvCalculado());
                cargoIGV.setMontoPendienteOriginal(tbReciboColateral.getIgvCalculado());
                cargoIGV.setConceptoCargo(Parametro.IdConcepto_IGV.getDescripcion());
                cargoIGV.setTbConvenioRecibos(tbConvenioRecibos);
                s.persist(cargoIGV);                

                if (!tbReciboColateral.getRedondeo().equals(BigDecimal.ZERO)) {
//                    TbConvenioRecibosCargos cargoRedondeo = new TbConvenioRecibosCargos(tbConvenioRecibos.getIdCorrConvenioDocumentos(), Parametro.IdConcepto_REDONDEO.getInt());
                    TbConvenioRecibosCargos cargoRedondeo = new TbConvenioRecibosCargos();
                    cargoRedondeo.setTbConvenioRecibos(tbConvenioRecibos);
                    cargoRedondeo.setIdConcepto(Parametro.IdConcepto_REDONDEO.getInt());
                    cargoRedondeo.setFlagPendiente(true);
                    cargoRedondeo.setMontoPendienteActual(tbReciboColateral.getRedondeo());
                    cargoRedondeo.setMontoPendienteOriginal(tbReciboColateral.getRedondeo());
                    cargoRedondeo.setConceptoCargo(Parametro.IdConcepto_REDONDEO.getDescripcion());
                    cargoRedondeo.setTbConvenioRecibos(tbConvenioRecibos);
                    s.persist(cargoRedondeo);
                }

                s.flush();
                contrato_firmado.setIdCorrConvenios(tbConvenio.getIdCorrConvenios());
                s.merge(contrato_firmado);
                s.flush();
                
                /*AGREGAR MOVIMIENTO DE GENERACIÓN DE CONVENIO Y MOVIMIENTO EN COMPORTAMIENTO COMERCIAL SI EL SUMINISTRO YA EXISTE*/
                if (tbSuministro != null) {
                    registrarMovCtaCteGeneracConvConexion(s, tbConvenio, tbSuministro.getNumInscripcion(), now, tbReciboColateral.getTotalPendiente());
                    registrarComportamientoComercialGeneracConvConexion(s, tbSuministro, tbConvenio, usuario);
                }
                
                // derivar solicitud
                if (contrato_firmado.getIdFormaPagoT().equals(Parametro.IdFormaPagoT_CREDITO.getVal())) {
                    TbSeguimientoSolicitudServicio ultimoSeguimiento = administrarSolicitudesDAOLocal.buscarUltimoSeguimientoSolicitudServicio(s, tbSolicitudServicio.getNumSolicitud());
                    String areaActual = ultimoSeguimiento.getIdAreaSiguienteT();
                    if (!Parametro.IdArea_COMERCIALIZACION.compare(areaActual)) {
                        TbSeguimientoSolicitudServicio segRecMac = new TbSeguimientoSolicitudServicio();
                        segRecMac.setTbSolicitudServicio(tbSolicitudServicio);
                        segRecMac.setFechaSeguimiento(now);
                        segRecMac.setFechaTareaRealizada(now);
                        segRecMac.setIdUsuario(usuario.getIdUsuario());
                        segRecMac.setIdAreaActualT(areaActual);
                        segRecMac.setIdAreaSiguienteT(Parametro.IdArea_COMERCIALIZACION.getVal());
                        segRecMac.setTareaAreaActual("COLATERAL FINANCIADO");
                        segRecMac.setTareaAreaSiguiente("GENERAR CONVENIO");
                        administrarSolicitudesDAOLocal.derivarSolicitudSinTx(s, segRecMac);
                        s.flush();
                    }
                    TbSeguimientoSolicitudServicio segMacRec = new TbSeguimientoSolicitudServicio();
                    segMacRec.setTbSolicitudServicio(tbSolicitudServicio);
                    segMacRec.setFechaSeguimiento(now);
                    segMacRec.setFechaTareaRealizada(now);
                    segMacRec.setIdUsuario(usuario.getIdUsuario());
                    segMacRec.setIdAreaActualT(Parametro.IdArea_COMERCIALIZACION.getVal());
                    segMacRec.setIdAreaSiguienteT(Parametro.IdArea_RECAUDACION.getVal());
                    segMacRec.setTareaAreaActual("SE HA GENERADO CONVENIO NUMERO " + contrato_firmado.getIdCorrConvenios());
                    segMacRec.setTareaAreaSiguiente("CANCELAR NOTA " + tbNota.getNotaSerie() + "-" + tbNota.getNotaCodigo() + "-" + tbNota.getNotaVerificacion());
                    administrarSolicitudesDAOLocal.derivarSolicitudSinTx(s, segMacRec);
                    s.flush();
                }

            }
            if (tbReciboColateral != null) {
                tbReciboColateral.setNumInscripcion(contrato_firmado.getNumInscripcion());
                s.merge(tbReciboColateral);
                s.flush();
            } 
            transaccion.commit();
            // traer solicitud de otra area a mac y devolver a recaudacion

        } catch (Exception e) {
            if (transaccion != null) {
                transaccion.rollback();
            }
            verlog.warn(e.toString(), e);
            throw e;
        } finally {
            Sesion.cerrarSession(s);
        }
    }
    
    private void registrarMovCtaCteGeneracConvConexion(Session s, TbConvenio tbConvenio, Long numInscripcion, Date now, BigDecimal montoColateral) throws Exception{
        BigDecimal saldoSuministro = tbSuministroFacadeLocal.getSaldoSuministroCtaCte(s, numInscripcion);
        TbCuentaCorrienteDetalle corrienteDetalle = new TbCuentaCorrienteDetalle();
        corrienteDetalle.setFecha(now);
        corrienteDetalle.setHora(now);
        corrienteDetalle.setIdCorrConceptoCuentaCorriente(Parametro.IdConceptoCTACTE_GENERACION_CONVENIO_PAGO.getInt());
        corrienteDetalle.setMontoAbono(montoColateral);
        corrienteDetalle.setMontoCargo(montoColateral);
        corrienteDetalle.setMontoSaldo(saldoSuministro);
        corrienteDetalle.setTbConvenio(tbConvenio);
        corrienteDetalle.setTbCuentaCorriente(new TbCuentaCorriente(numInscripcion));
        s.persist(corrienteDetalle);
    }
    
    private void registrarComportamientoComercialGeneracConvConexion(Session s, TbSuministro tbSuministro, TbConvenio tbConvenio, TbUsuario usuario) {
        TbComportamientoComercial comportamientoComercial = new TbComportamientoComercial();
        comportamientoComercial.setDescripcion("CELEBRACIÓN DE CONVENIO " + Parametro.getTipoConvenio(tbConvenio.getIdTipoConvenioT()).getDescripcion() + ". REGISTRADO POR USUARIO " + usuario.getIdUsuario()+ " - " + usuario.getNombreCalculado());
        comportamientoComercial.setFechaProceso(tbConvenio.getFechaCelebracion());
        comportamientoComercial.setIdTipoAnexo(Parametro.IdAnexo_CONVENIO.getVal());
        comportamientoComercial.setNumAnexo("" + tbConvenio.getIdCorrConvenios());
        comportamientoComercial.setTbSuministro(tbSuministro);
        s.persist(comportamientoComercial);
    }

    private void registrarAsientoContableNota(Session s, TbNota tb_nota, List<TbNotaDetalleCargos> listaDetalleCargosNota) throws Exception {
        int tipoNota = 0;
        int idMomentoNota = 0;
        String docuSerieOri = null;
        String docuNumeroOri = null;
        String docuVerificacionOri = null;
        String tipoReciboOrigen = null;
        boolean isNotaCredito = false;
        boolean isNotaDebito = false;
        boolean isNotaPago = false;
        Integer idProvinciaCancelado = null;
        Integer idDistritoCancelado = null;
        if (tb_nota.getTbReciboFacturacion() != null) {
            docuSerieOri = tb_nota.getTbReciboFacturacion().getReccolSerie();
            docuNumeroOri = tb_nota.getTbReciboFacturacion().getReccolCodigo();
            docuVerificacionOri = tb_nota.getTbReciboFacturacion().getReccolVerificacion();
            tipoReciboOrigen = Parametro.IdTipoReciboT_FACTURACION.getVal();
        }
        if (tb_nota.getTbReciboColateral() != null) {
            docuSerieOri = tb_nota.getTbReciboColateral().getReccolSerie();
            docuNumeroOri = tb_nota.getTbReciboColateral().getReccolCodigo();
            docuVerificacionOri = tb_nota.getTbReciboColateral().getReccolVerificacion();
            tipoReciboOrigen = Parametro.IdTipoReciboT_COLATERAL.getVal();
        }
        Parametro parametroTipoNota = Parametro.getTipoNota(tb_nota.getIdTipoNota());
        switch (parametroTipoNota) {
            case IdTipoNotaT_PAGO:
                tipoNota = Parametro.idTipoDocumentoSustentoNP_ASIENTOS_CONTABLES.getInt();
                idMomentoNota = Parametro.idMomento_FACTURACION_ASIENTOS_CONTABLES.getInt();
                isNotaPago = true;
                break;
        }
        Long numAsientoContableGenerado = administrarAsientosContabilidadDAO.insertarNumeroAsientoContable(s);
        if (isNotaPago) {
            for (TbNotaDetalleCargos tbNotaDetalleCargos : listaDetalleCargosNota) {
                TbConceptos tbConceptos = tbNotaDetalleCargos.getTbConceptos();
                BigDecimal monto = null;
                monto = tbNotaDetalleCargos.getMontoCargado();
                administrarAsientosContabilidadDAO.guardarAsientoContable(s, tbConceptos.getIdConcepto(), 1, tipoNota, new Fecha(tb_nota.getFechaEmision()).getAnio(), new Fecha(tb_nota.getFechaEmision()).getMes() + 1, tb_nota.getNotaSerie(), tb_nota.getNotaCodigo(), tb_nota.getNotaVerificacion(), idMomentoNota, monto.abs(), tb_nota.getIdProvincia(), tb_nota.getIdDistrito(), tb_nota.getNumInscripcion(), docuSerieOri, docuNumeroOri, docuVerificacionOri, tipoReciboOrigen, numAsientoContableGenerado, idProvinciaCancelado, idDistritoCancelado, null, null, null, null, null);
            }
        } else {
            for (TbNotaDetalleCargos tbNotaDetalleCargos : listaDetalleCargosNota) {
                TbConceptos tbConceptos = tbNotaDetalleCargos.getTbConceptos();
                BigDecimal monto = null;
                Boolean insertarAsientoContableConcepto = Boolean.FALSE;
                monto = tbNotaDetalleCargos.getMontoCargado().subtract(tbNotaDetalleCargos.getMontoOriginal());
                if (monto.compareTo(BigDecimal.ZERO) > 0) {//EL CONCEPTO ES NOTA DE DÉBITO
                    tipoNota = Parametro.idTipoDocumentoSustentoND_ASIENTOS_CONTABLES.getInt();
                    idMomentoNota = Parametro.idMomento_ND_ASIENTOS_CONTABLES.getInt();
                    insertarAsientoContableConcepto = Boolean.TRUE;
                } else if (monto.compareTo(BigDecimal.ZERO) < 0) {//EL CONCEPTO ES NOTA DE CRÉDITO
                    tipoNota = Parametro.idTipoDocumentoSustentoNC_ASIENTOS_CONTABLES.getInt();
                    idMomentoNota = Parametro.idMomento_NC_ASIENTOS_CONTABLES.getInt();
                    insertarAsientoContableConcepto = Boolean.TRUE;
                }
                if (insertarAsientoContableConcepto) {
                    administrarAsientosContabilidadDAO.guardarAsientoContable(s, tbConceptos.getIdConcepto(), 1, tipoNota, new Fecha(tb_nota.getFechaEmision()).getAnio(), new Fecha(tb_nota.getFechaEmision()).getMes() + 1, tb_nota.getNotaSerie(), tb_nota.getNotaCodigo(), tb_nota.getNotaVerificacion(), idMomentoNota, monto.abs(), tb_nota.getIdProvincia(), tb_nota.getIdDistrito(), tb_nota.getNumInscripcion(), docuSerieOri, docuNumeroOri, docuVerificacionOri, tipoReciboOrigen, numAsientoContableGenerado, idProvinciaCancelado, idDistritoCancelado, null, null, null, null, null);
                }
            }
        }
//        for (TbNotaDetalleCargos tbNotaDetalleCargos : listaDetalleCargosNota) {
//            TbConceptos tbConceptos = tbNotaDetalleCargos.getTbConceptos();
//            BigDecimal monto = null;
//            if (isNotaCredito) {
//                monto = tbNotaDetalleCargos.getMontoOriginal().subtract(tbNotaDetalleCargos.getMontoCargado());
//            } else if (isNotaDebito) {
//                monto = tbNotaDetalleCargos.getMontoCargado().subtract(tbNotaDetalleCargos.getMontoOriginal());
//            } else if (isNotaPago) {
//                monto = tbNotaDetalleCargos.getMontoCargado();
//            }
//            administrarAsientosContabilidadDAO.guardarAsientoContable(s, tbConceptos.getIdConcepto(), 1, tipoNota, new Fecha(tb_nota.getFechaEmision()).getAnio(), new Fecha(tb_nota.getFechaEmision()).getMes() + 1, tb_nota.getNotaSerie(), tb_nota.getNotaCodigo(), tb_nota.getNotaVerificacion(), idMomentoNota, monto.abs(), tb_nota.getIdProvincia(), tb_nota.getIdDistrito(),tb_nota.getNumInscripcion(),docuSerieOri,docuNumeroOri,docuVerificacionOri,tipoReciboOrigen,numAsientoContableGenerado);
//        }
    }

    @Override
    public List<TbConveniosSuministro> buscarConvenioFactibilidad_NumInscripcion(Long numSuministro) throws Exception {
        Session s = null;
        List<TbConveniosSuministro> tbConveniosSuministro = null;
        try {
            s = Sesion.getSesionComercial();
            tbConveniosSuministro = this.administrarContratoDAOLocal.buscarConvenioFactibilidad_NumInscripcion(s, numSuministro);
        } finally {
            Sesion.cerrarSession(s);
        }
        return tbConveniosSuministro;
    }

    @Override
    public boolean suministroTieneConvenioActual(Long numInscripcion, String idTipoConvenioT) throws ExceptionComercial, Exception {
        boolean flag = false;
        Session s = null;
        List<TbConveniosSuministro> tbConveniosSuministro;
        try {
            s = Sesion.getSesionComercial();
            tbConveniosSuministro = this.administrarContratoDAOLocal.buscarConvenioFactibilidad_NumInscripcion(s, numInscripcion);
            if (tbConveniosSuministro != null && !tbConveniosSuministro.isEmpty()) {
                for (TbConveniosSuministro cs : tbConveniosSuministro) {
                    TbConvenio tbConvenio = cs.getTbConvenio();
                    if (tbConvenio.getIdTipoConvenioT().compareTo(idTipoConvenioT) == 0) {
                        flag = true;
                        throw new ExceptionComercial("EL SUMINISTRO: " + numInscripcion + " YA CUENTA CON CONVENIO N° " + tbConvenio.getIdCorrConvenios() + ". DEBE DE PAGAR RECIBO COLATERAL CORRESPONDIENTE");
                    }
                }
            }
        } catch (ExceptionComercial e) {
            throw e;
        } catch (Exception e) {
            throw e;
        } finally {
            Sesion.cerrarSession(s);
        }
        return flag;
    }

    private TbNotaDetalleCargos getNotaDetalleCargosRedondeo(Session s, TbNota tbNota) {
        TbNotaDetalleCargos tbNotaDetalleCargos = new TbNotaDetalleCargos();
        tbNotaDetalleCargos.setMontoCargado(tbNota.getRedondeo());
        tbNotaDetalleCargos.setImponible(Boolean.FALSE);
        TbConceptos tbConceptos =
        	    s.createNamedQuery("TbConceptos.findByIdConcepto", TbConceptos.class)
        	    .setParameter("idConcepto", Parametro.IdConcepto_REDONDEO.getInt())
        	    .getSingleResult();
        
        
        tbNotaDetalleCargos.setConceptoCargo(tbConceptos.getDescripcion());
        tbNotaDetalleCargos.setTbConceptos(tbConceptos);
        tbNotaDetalleCargos.setTbNota(tbNota);
        return tbNotaDetalleCargos;
    }
//******************************************************************************    

    public ConsultaMACDAOLocal getConsultaMACDAOLocal() {
        return consultaMACDAOLocal;
    }

    public void setConsultaMACDAOLocal(ConsultaMACDAOLocal consultaMACDAOLocal) {
        this.consultaMACDAOLocal = consultaMACDAOLocal;
    }

    public AdministrarContratoDAOLocal getAdministrarContratoDAOLocal() {
        return administrarContratoDAOLocal;
    }

    public void setAdministrarContratoDAOLocal(AdministrarContratoDAOLocal administrarContratoDAOLocal) {
        this.administrarContratoDAOLocal = administrarContratoDAOLocal;
    }

    public AdministrarFactibilidadDAOLocal getAdministrarFactibilidadDAOLocal() {
        return administrarFactibilidadDAOLocal;
    }

    public void setAdministrarFactibilidadDAOLocal(AdministrarFactibilidadDAOLocal administrarFactibilidadDAOLocal) {
        this.administrarFactibilidadDAOLocal = administrarFactibilidadDAOLocal;
    }

    public AdministrarSolicitudesDAOLocal getAdministrarSolicitudesDAOLocal() {
        return administrarSolicitudesDAOLocal;
    }

    public void setAdministrarSolicitudesDAOLocal(AdministrarSolicitudesDAOLocal administrarSolicitudesDAOLocal) {
        this.administrarSolicitudesDAOLocal = administrarSolicitudesDAOLocal;
    }

    public ServicioDescObjetoTipo getServicioDescObjetoTipo() {
        return servicioDescObjetoTipo;
    }

    public void setServicioDescObjetoTipo(ServicioDescObjetoTipo servicioDescObjetoTipo) {
        this.servicioDescObjetoTipo = servicioDescObjetoTipo;
    }
    AdministrarContratoDAOLocal administrarContratoDAOLocal;
    AdministrarFactibilidadDAOLocal administrarFactibilidadDAOLocal;
    private AdministrarSolicitudesDAOLocal administrarSolicitudesDAOLocal;
    private ConsultaMACDAOLocal consultaMACDAOLocal;
    private ServicioDescObjetoTipo servicioDescObjetoTipo;
    @Autowired
    private ServicioParametros servicioParametros;
    @Autowired
    private ServicioUsuario servicioUsuario;
    @Autowired
    private ConvenioBusinessLocal convenioBusinessLocal;
    @Autowired
    private AdministrarReciboDAOLocal administrarReciboDAOLocal;
}
