/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package mac.dao;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.List;
import java.util.Map;
import org.hibernate.Session;
import org.hibernate.Transaction;
import org.hibernate.persister.collection.mutation.RowMutationOperations.Restrictions;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;

import cas.dao.ConsultaCASDAOLocal;
import comercial.dao.entity.TbMedidorFacadeLocal;
import comercial.dao.entity.TbPeriodoFacadeLocal;
import comercial.entity.TbAccion;
import comercial.entity.TbAccionCliente;
import comercial.entity.TbCartera;
import comercial.entity.TbCarteraDetalle;
import comercial.entity.TbComportamientoComercial;
import comercial.entity.TbConceptos;
import comercial.entity.TbConvenio;
import comercial.entity.TbConvenioCuotas;
import comercial.entity.TbConvenioDeclaracionJurada01;
import comercial.entity.TbConvenioDeclaracionJurada02;
import comercial.entity.TbConvenioDeudaParametrosAutorizados;
import comercial.entity.TbConvenioRecibos;
import comercial.entity.TbConvenioRecibosCargos;
import comercial.entity.TbConvenioSolicitante;
import comercial.entity.TbConveniosSuministro;
import comercial.entity.TbCuentaCorrienteDetalle;
import comercial.entity.TbNota;
import comercial.entity.TbNotaCobranza;
import comercial.entity.TbNotaDetalleCargos;
import comercial.entity.TbPeriodo;
import comercial.entity.TbReciboColateral;
import comercial.entity.TbReciboFacturacion;
import comercial.entity.TbSolicitudServicio;
import comercial.entity.TbSolicitudServiciosSolicitados;
import comercial.entity.TbSuministro;
import comercial.entity.TbTipoClasificacionAccionArea;
import comercial.helper.Parametro;
import contabilidad.dao.AdministrarAsientosContabilidadDAO;
import exceptions.ExceptionComercial;
import helper.Fecha;
import seguridad.servicios.ServicioUsuario;
import sisgeco.seguridad.entity.TbUsuario;

/**
 *
 * @author pablojesus
 */
public class ConvenioDao implements ConvenioDaoLocal {

    private static Logger verlog = LoggerFactory.getLogger(ConvenioDao.class);
    @Autowired
    private AdministrarAsientosContabilidadDAO administrarAsientosContabilidadDAO;
    @Autowired
    private TbMedidorFacadeLocal tbMedidorFacadeLocal;
    @Autowired
    private ConsultaCASDAOLocal consultaCASDAOLocal;
    @Autowired
    private TbPeriodoFacadeLocal tbPeriodoFacadeLocal;
    @Autowired
    private ServicioUsuario servicioUsuario;

    @Override
    public List<TbConveniosSuministro> buscarConveniosPendientes(Session s, long numInscripcion) throws RuntimeException {
        
        List<TbConveniosSuministro> list = s.createQuery(
        	    "FROM TbConveniosSuministro t WHERE t.numInscripcion = :numInscripcion", TbConveniosSuministro.class)
        	    .setParameter("numInscripcion", numInscripcion)
        	    .getResultList();
        
        
        List<TbConveniosSuministro> listFiltro = null;
        if (list != null) {
            listFiltro = new ArrayList<TbConveniosSuministro>(1);
            for (TbConveniosSuministro tbConveniosSuministro : list) {
                TbConvenio tbConvenio = tbConveniosSuministro.getTbConvenio();
                if (!Parametro.IdEstadoConvenio_ACTIVO.compare(tbConvenio.getIdEstadoConvenioT())) {
                    continue;
                }
                listFiltro.add(tbConveniosSuministro);
            }
        }
        return listFiltro;
    }

    @Override
    public List<TbReciboFacturacion> buscarRecibosFacturacionPorEstado(Session s, long numInscripcion, Parametro... estadoRecibo) {
        StringBuilder jpql = new StringBuilder("FROM TbReciboFacturacion r WHERE r.tbSuministro.numInscripcion = :numInscripcion");
        if (estadoRecibo != null && estadoRecibo.length > 0) {
            jpql.append(" AND r.idEstadoReciboT IN :estados");
        }
        var query = s.createQuery(jpql.toString(), TbReciboFacturacion.class)
            .setParameter("numInscripcion", numInscripcion);
        if (estadoRecibo != null && estadoRecibo.length > 0) {
            List<Short> estados = new ArrayList<>();
            for (Parametro estado : estadoRecibo) {
                estados.add(Short.valueOf(estado.getVal()));
            }
            query.setParameter("estados", estados);
        }
        return query.getResultList();
    }

    @Override
    public List<TbReciboColateral> buscarRecibosColateralPorEstado(Session s, long numInscripcion, Parametro... estadoRecibo) {
        String jpql = "FROM TbReciboColateral r WHERE r.numInscripcion = :numInscripcion";
        
        // Si hay estados, agregar cláusula IN
        if (estadoRecibo != null && estadoRecibo.length > 0) {
            jpql += " AND r.idEstadoReciboT IN :estados";
        }

        var query = s.createQuery(jpql, TbReciboColateral.class)
                     .setParameter("numInscripcion", numInscripcion);

        if (estadoRecibo != null && estadoRecibo.length > 0) {
            List<Long> estados = new ArrayList<>();
            for (Parametro estado : estadoRecibo) {
                estados.add(Long.valueOf(estado.getVal()));
            }
            query.setParameter("estados", estados);
        }

        return query.getResultList();
    }

    @Override
    public List<TbNota> buscarNotasPorEstado(Session s, long numInscripcion, Parametro... estadoNota) {
        String jpql = "FROM TbNota n WHERE n.numInscripcion = :numInscripcion";
        if (estadoNota != null && estadoNota.length > 0) {
            jpql += " AND n.idEstadoNotaT IN :estados";
        }
        var query = s.createQuery(jpql, TbNota.class)
                     .setParameter("numInscripcion", numInscripcion);
        if (estadoNota != null && estadoNota.length > 0) {
            List<Short> estados = new ArrayList<>();
            for (Parametro estado : estadoNota) {
                estados.add(Short.valueOf(estado.getVal()));
            }
            query.setParameter("estados", estados);
        }
        return query.getResultList();
    }

    @Override
    public TbCarteraDetalle buscarTbCarteraDetalle(Session s, long idCategoria, int nroRecibos) throws Exception {
        TbCarteraDetalle tbCarteraDetalle = (TbCarteraDetalle) s.createCriteria(TbCarteraDetalle.class).add(Expression.eq("tbCategoria.idCorrCategoria", idCategoria)).add(Expression.le("nroRecibosDeuda", nroRecibos)).setMaxResults(1).uniqueResult();
//        if (query != null) {
//            list = query.list();
//            BigDecimal cuotaInicialMinima = BigDecimal.ZERO;
//            int numeroCuotaMaximo = 0;
//            for (TbCarteraDetalle detalle : list) {
//                if (detalle.getNroRecibosDeuda() > nroRecibos) {
//                    break;
//                }
//                cuotaInicialMinima = detalle.getCuotaInicialMinima();
//                numeroCuotaMaximo = detalle.getNumeroCuotasMaximo();
//                if (detalle.getNroRecibosDeuda() == nroRecibos) {
//                    break;
//                }
//            }
//            tbCarteraDetalle = new TbCarteraDetalle();
//            tbCarteraDetalle.setCuotaInicialMinima(cuotaInicialMinima);
//            tbCarteraDetalle.setNumeroCuotasMaximo(numeroCuotaMaximo);
//        }
        return tbCarteraDetalle;
    }

    @Override
    public TbCarteraDetalle buscarTbCarteraDetalle(Session s, Long idCorrCarteraDetalle) throws Exception {
        List<TbCarteraDetalle> list = new ArrayList<TbCarteraDetalle>();
        TbCarteraDetalle tbCarteraDetalle = null;
        try {
            Query query = s.createQuery("FROM TbCarteraDetalle as o WHERE o.idCorrCarteraDetalle=?").setLong(0, idCorrCarteraDetalle);
            if (query.uniqueResult() != null) {
                tbCarteraDetalle = (TbCarteraDetalle) query.uniqueResult();
            }
        } catch (Exception e) {
            verlog.warn("ConvenioDao-->buscarTbCarteraDetalle-------->" + e.getMessage());
            throw e;
        }
        return tbCarteraDetalle;
    }

    @Override
    public void registrarConvenio(Session s, TbConvenio tbConvenio,
            TbConvenioSolicitante tbConvenioSolicitante,
            List<TbConvenioCuotas> listConvenioCuotases,
            TbNota tbNota, TbNotaDetalleCargos tbNotaDetalleCargosInicial,
            List<TbReciboFacturacion> listaTbReciboFacturacion,
            List<TbNota> listaTbNota,
            List<TbReciboColateral> listaTbReciboColateral,
            Map<Object, List<TbConvenioRecibosCargos>> mapListaConvenioRecibosCargosFacturacion,
            TbConvenioDeclaracionJurada01 tbConvenioDeclaracionJurada01,
            TbConvenioDeclaracionJurada02 tbConvenioDeclaracionJurada02,
            TbCuentaCorrienteDetalle corrienteDetalle,
            TbConvenioDeudaParametrosAutorizados tcdpa, List<TbNotaCobranza> listaTbNotaCobranza) throws Exception {
        Transaction transaccion = null;
        try {
            List<TbConvenioRecibos> listaTbConvenioRecibos = (List<TbConvenioRecibos>) tbConvenio.getTbConvenioRecibosCollection();
            TbConveniosSuministro tbConveniosSuministro = tbConvenio.getTbConveniosSuministro();

            transaccion = s.beginTransaction();
            transaccion.begin();
            // convenio, conveniosuminstro, conveniosolicitante
//            ,
            s.save(tbConvenio);
            tbConveniosSuministro.setTbConvenio(tbConvenio);
            s.save(tbConveniosSuministro);
            s.flush();

            tbConvenioSolicitante.setIdCorrConvenioSuministro(tbConveniosSuministro.getIdCorrConvenioSuministro());
            tbConvenioSolicitante.setTbConveniosSuministro(tbConveniosSuministro);
            s.save(tbConvenioSolicitante);
            s.flush();

            tbConveniosSuministro.setTbConvenioSolicitante(tbConvenioSolicitante);
            tbConvenio.setTbConveniosSuministro(tbConveniosSuministro);
            tbConvenioSolicitante.setTbConveniosSuministro(tbConveniosSuministro);
            s.update(tbConveniosSuministro);
            s.update(tbConvenio);
            s.update(tbConvenioSolicitante);
            s.flush();

            //cuotas
            for (TbConvenioCuotas tbConvenioCuotas : listConvenioCuotases) {
                tbConvenioCuotas.getTbConvenioCuotasPK().setIdCorrConvenios(tbConvenio.getIdCorrConvenios());
                tbConvenioCuotas.setTbConvenio(tbConvenio);
                s.save(tbConvenioCuotas);
            }

            //nota, detalle            
            s.save(tbNota);
            s.flush();

//            corrienteDetalle.setTbNota(tbNota);
            s.save(corrienteDetalle);
            s.flush();

            tbNotaDetalleCargosInicial.setTbConvenio(tbConvenio);
            tbNotaDetalleCargosInicial.setConceptoCargo("CONVENIO N° " + tbConvenio.getIdCorrConvenios() + " CUOTA INICIAL");
            tbNotaDetalleCargosInicial.setTbNota(tbNota);
            s.save(tbNotaDetalleCargosInicial);
            //COMO SÓLO HAY UN CARGO... LE AGREGO EL CARGO POR REDONDEO
            TbNotaDetalleCargos tbNotaDetalleCargosRedondeo = getNotaDetalleCargosRedondeo(s, tbNota);
            s.save(tbNotaDetalleCargosRedondeo);
            s.flush();

            //convenio recibos, detalle
            for (TbConvenioRecibos tbConvenioRecibos : listaTbConvenioRecibos) {
                tbConvenioRecibos.setTbConvenio(tbConvenio);
                s.save(tbConvenioRecibos);
                s.flush();
                TbReciboFacturacion tbReciboFacturacion = tbConvenioRecibos.getTbReciboFacturacion();
                TbNota tbNotaConvenio = tbConvenioRecibos.getTbNota();
                TbReciboColateral tbReciboColateral = tbConvenioRecibos.getTbReciboColateral();
                TbNotaCobranza tbNotaCobranza = tbConvenioRecibos.getTbNotaCobranza();
                List<TbConvenioRecibosCargos> tbConvenioRecibosCargoses = null;
                if (tbReciboFacturacion != null) {
                    tbConvenioRecibosCargoses = mapListaConvenioRecibosCargosFacturacion.get(tbReciboFacturacion);
                } else if (tbNotaConvenio != null) {
                    tbConvenioRecibosCargoses = mapListaConvenioRecibosCargosFacturacion.get(tbNotaConvenio);
                } else if (tbReciboColateral != null) {
                    tbConvenioRecibosCargoses = mapListaConvenioRecibosCargosFacturacion.get(tbReciboColateral);
                } else if (tbNotaCobranza != null) {
                    tbConvenioRecibosCargoses = mapListaConvenioRecibosCargosFacturacion.get(tbNotaCobranza);
                }
                for (TbConvenioRecibosCargos tbConvenioRecibosCargos : tbConvenioRecibosCargoses) {
                    tbConvenioRecibosCargos.setTbConvenioRecibos(tbConvenioRecibos);
//                    tbConvenioRecibosCargos.getTbConvenioRecibosCargosPK().setIdCorrConvenioDocumentos(tbConvenioRecibos.getIdCorrConvenioDocumentos());
//                    verlog.debug();
                    s.save(tbConvenioRecibosCargos);

                    s.flush();
                }
            }

            //recibo facturacion o nota
            for (TbReciboFacturacion tbReciboFacturacion : listaTbReciboFacturacion) {
//                TbNota tbNota1 = tbReciboFacturacion.getTbNota();
//                if (tbNota1 != null) {
//                    s.update(tbNota1);
//                } else {
                s.update(tbReciboFacturacion);
//                }
                s.flush();
            }
            /*notas*/
            for (TbNota nota : listaTbNota) {
                s.update(nota);
                s.flush();
            }
            //recibos colaterales
            for (TbReciboColateral tbReciboColateral : listaTbReciboColateral) {
                /*TbSolicitudServicio tbSolicitudServicio = tbReciboColateral.getTbSolicitudServicio();  EL REGISTRO DE LAS ACCIONES DE REAPERTURA SE HARÁ AL MOMENTO DEL PAGO DE CUOTA INICIAL
                 if(tbSolicitudServicio != null){
                 registrarAccionReapertura_SS(s, tbSolicitudServicio);
                 }*/
                s.update(tbReciboColateral);
                s.flush();
            }

            if (tbConvenioDeclaracionJurada01 != null) {
                s.persist(tbConvenioDeclaracionJurada01);
                s.flush();
            }
            if (tbConvenioDeclaracionJurada02 != null) {
                s.persist(tbConvenioDeclaracionJurada02);
                s.flush();
            }
            //Notas de cobranza
            for (TbNotaCobranza tbNotaCobranza : listaTbNotaCobranza) {
                s.update(tbNotaCobranza);
                s.flush();
            }
            // GENERANDO ASIENTO CONTABLE DE LA NOTA GENERADA.
            List<TbNotaDetalleCargos> listaDetalleCargosNota = new ArrayList(1);
            listaDetalleCargosNota.add(tbNotaDetalleCargosInicial);
            listaDetalleCargosNota.add(tbNotaDetalleCargosRedondeo);
            registrarAsientoContableNota(s, tbNota, listaDetalleCargosNota);
            // REGISTRANDO COMPORTAMIENTO COMERCIAL
            TbComportamientoComercial comportamientoComercial = new TbComportamientoComercial();
            comportamientoComercial.setDescripcion("CELEBRACIÓN DE CONVENIO " + Parametro.IdTipoConvenio_POR_DEUDA.getDescripcion() + ". REGISTRADO POR USUARIO " + servicioUsuario.getDniUsuario() + " - " + servicioUsuario.getUsuarioLogueado());
            comportamientoComercial.setFechaProceso(tbConvenio.getFechaCelebracion());
            comportamientoComercial.setIdTipoAnexo(Parametro.IdAnexo_CONVENIO.getVal());
            comportamientoComercial.setNumAnexo("" + tbConvenio.getIdCorrConvenios());
            TbSuministro tbSuministro = (TbSuministro) s.getNamedQuery("TbSuministro.findByNumInscripcion").setLong("numInscripcion", tbConveniosSuministro.getNumInscripcion()).uniqueResult();
            comportamientoComercial.setTbSuministro(tbSuministro);
            s.save(comportamientoComercial);

            //ACTUALIZAR EN TbConvenioDeudaParametrosAutorizados QUE YA SE CELEBRO EL CONVENIO
            if (tcdpa != null) {
                tcdpa.setFlagConvenioGenerado(Boolean.TRUE);
                s.update(tcdpa);
            }
            transaccion.commit();
            s.clear();
        } catch (Exception ex) {
            if (transaccion != null) {
                transaccion.rollback();
            }
            throw ex;
        }
    }

    @Override
    public void registrarConvenioRefinanciar(Session s, TbConvenio tbConvenio, TbConvenioSolicitante tbConvenioSolicitante, List<TbConvenioCuotas> listConvenioCuotases,
            TbNota tbNota, TbNotaDetalleCargos tbNotaDetalleCargosInicial, List<TbReciboFacturacion> listaTbReciboFacturacion, List<TbNota> listaTbNota,
            List<TbReciboColateral> listaTbReciboColateral, Map<Object, List<TbConvenioRecibosCargos>> mapListaConvenioRecibosCargosFacturacion,
            TbConvenioDeclaracionJurada01 tbConvenioDeclaracionJurada01, TbConvenioDeclaracionJurada02 tbConvenioDeclaracionJurada02, TbCuentaCorrienteDetalle corrienteDetalle,
            TbConvenioDeudaParametrosAutorizados tcdpa, List<TbNotaCobranza> listaTbNotaCobranza, TbSuministro tbSuministro, TbUsuario usuario) throws Exception {
        try {
            List<TbConvenioRecibos> listaTbConvenioRecibos = (List<TbConvenioRecibos>) tbConvenio.getTbConvenioRecibosCollection();
            TbConveniosSuministro tbConveniosSuministro = tbConvenio.getTbConveniosSuministro();
            s.save(tbConvenio);
            tbConveniosSuministro.setTbConvenio(tbConvenio);
            s.save(tbConveniosSuministro);
            s.flush();

            tbConvenioSolicitante.setIdCorrConvenioSuministro(tbConveniosSuministro.getIdCorrConvenioSuministro());
            tbConvenioSolicitante.setTbConveniosSuministro(tbConveniosSuministro);
            s.save(tbConvenioSolicitante);
            s.flush();

            tbConveniosSuministro.setTbConvenioSolicitante(tbConvenioSolicitante);
            tbConvenio.setTbConveniosSuministro(tbConveniosSuministro);
            tbConvenioSolicitante.setTbConveniosSuministro(tbConveniosSuministro);
            s.update(tbConveniosSuministro);
            s.update(tbConvenio);
            s.update(tbConvenioSolicitante);
            s.flush();

            //cuotas
            for (TbConvenioCuotas tbConvenioCuotas : listConvenioCuotases) {
                tbConvenioCuotas.getTbConvenioCuotasPK().setIdCorrConvenios(tbConvenio.getIdCorrConvenios());
                tbConvenioCuotas.setTbConvenio(tbConvenio);
                s.save(tbConvenioCuotas);
            }

            //nota, detalle            
            s.save(tbNota);
            s.flush();
//            corrienteDetalle.setTbNota(tbNota);
            s.save(corrienteDetalle);
            s.flush();

            tbNotaDetalleCargosInicial.setTbConvenio(tbConvenio);
            tbNotaDetalleCargosInicial.setConceptoCargo("CONVENIO N° " + tbConvenio.getIdCorrConvenios() + " CUOTA INICIAL");
            tbNotaDetalleCargosInicial.setTbNota(tbNota);
            s.save(tbNotaDetalleCargosInicial);
            //COMO SÓLO HAY UN CARGO... LE AGREGO EL CARGO POR REDONDEO
            TbNotaDetalleCargos tbNotaDetalleCargosRedondeo = getNotaDetalleCargosRedondeo(s, tbNota);
            s.save(tbNotaDetalleCargosRedondeo);
            s.flush();

            //convenio recibos, detalle
            for (TbConvenioRecibos tbConvenioRecibos : listaTbConvenioRecibos) {
                tbConvenioRecibos.setTbConvenio(tbConvenio);
                s.save(tbConvenioRecibos);
                s.flush();
                TbReciboFacturacion tbReciboFacturacion = tbConvenioRecibos.getTbReciboFacturacion();
                TbNota tbNotaConvenio = tbConvenioRecibos.getTbNota();
                TbReciboColateral tbReciboColateral = tbConvenioRecibos.getTbReciboColateral();
                TbNotaCobranza tbNotaCobranza = tbConvenioRecibos.getTbNotaCobranza();
                List<TbConvenioRecibosCargos> tbConvenioRecibosCargoses = null;
                if (tbReciboFacturacion != null) {
                    tbConvenioRecibosCargoses = mapListaConvenioRecibosCargosFacturacion.get(tbReciboFacturacion);
                } else if (tbNotaConvenio != null) {
                    tbConvenioRecibosCargoses = mapListaConvenioRecibosCargosFacturacion.get(tbNotaConvenio);
                } else if (tbReciboColateral != null) {
                    tbConvenioRecibosCargoses = mapListaConvenioRecibosCargosFacturacion.get(tbReciboColateral);
                } else if (tbNotaCobranza != null) {
                    tbConvenioRecibosCargoses = mapListaConvenioRecibosCargosFacturacion.get(tbNotaCobranza);
                }
                for (TbConvenioRecibosCargos tbConvenioRecibosCargos : tbConvenioRecibosCargoses) {
                    tbConvenioRecibosCargos.setTbConvenioRecibos(tbConvenioRecibos);
                    s.save(tbConvenioRecibosCargos);
                    s.flush();
                }
            }

            //recibo facturacion o nota
            for (TbReciboFacturacion tbReciboFacturacion : listaTbReciboFacturacion) {
                s.update(tbReciboFacturacion);
                s.flush();
            }
            /*notas*/
            for (TbNota nota : listaTbNota) {
                s.update(nota);
                s.flush();
            }
            //recibos colaterales
            for (TbReciboColateral tbReciboColateral : listaTbReciboColateral) {
                s.update(tbReciboColateral);
                s.flush();
            }
            //Notas de cobranza
            for (TbNotaCobranza tbNotaCobranza : listaTbNotaCobranza) {
                s.update(tbNotaCobranza);
                s.flush();
            }

            if (tbConvenioDeclaracionJurada01 != null) {
                s.persist(tbConvenioDeclaracionJurada01);
                s.flush();
            }
            if (tbConvenioDeclaracionJurada02 != null) {
                s.persist(tbConvenioDeclaracionJurada02);
                s.flush();
            }

            // GENERANDO ASIENTO CONTABLE DE LA NOTA GENERADA.
            List<TbNotaDetalleCargos> listaDetalleCargosNota = new ArrayList(1);
            listaDetalleCargosNota.add(tbNotaDetalleCargosInicial);
            listaDetalleCargosNota.add(tbNotaDetalleCargosRedondeo);
            registrarAsientoContableNota(s, tbNota, listaDetalleCargosNota);
            // REGISTRANDO COMPORTAMIENTO COMERCIAL
            registrarComportamientoComercialRefinConv(s, tbSuministro, tbConvenio, usuario);
            //ACTUALIZAR EN TbConvenioDeudaParametrosAutorizados QUE YA SE CELEBRO EL CONVENIO
            if (tcdpa != null) {
                tcdpa.setFlagConvenioGenerado(Boolean.TRUE);
                s.update(tcdpa);
            }
        } catch (Exception ex) {
            throw ex;
        }
    }

    private void registrarComportamientoComercialRefinConv(Session s, TbSuministro tbSuministro, TbConvenio tbConvenio, TbUsuario usuario) {
        TbComportamientoComercial comportamientoComercial = new TbComportamientoComercial();
        comportamientoComercial.setDescripcion("CELEBRACIÓN DE CONVENIO " + Parametro.IdTipoConvenio_POR_DEUDA.getDescripcion() + ". REGISTRADO POR USUARIO " + usuario.getIdUsuario()+ " - " + usuario.getNombreCalculado());
        comportamientoComercial.setFechaProceso(tbConvenio.getFechaCelebracion());
        comportamientoComercial.setIdTipoAnexo(Parametro.IdAnexo_CONVENIO.getVal());
        comportamientoComercial.setNumAnexo("" + tbConvenio.getIdCorrConvenios());
        comportamientoComercial.setTbSuministro(tbSuministro);
        s.save(comportamientoComercial);
    }

    private void registrarAccionReapertura_SS(Session s, TbSolicitudServicio tbSolicitudServicio) throws Exception {
        List<TbSolicitudServiciosSolicitados> tbSolicitudServiciosSolicitadoses = (List<TbSolicitudServiciosSolicitados>) tbSolicitudServicio.getTbSolicitudServiciosSolicitadosCollection();
        for (TbSolicitudServiciosSolicitados tbSolicitudServiciosSolicitados : tbSolicitudServiciosSolicitadoses) {
            Integer tipoAccionReapertura = null;
            if (tbSolicitudServiciosSolicitados.getTbSolicitudServiciosSolicitadosPK().getNumServicio() == Parametro.SERVICIO_ReaperturaConexionDomiciliariaAguaPotable.getInt()) {
                tipoAccionReapertura = Parametro.IdTipoAccion_ReaperturaSimpleActivos.getInt();
            }
            if (tbSolicitudServiciosSolicitados.getTbSolicitudServiciosSolicitadosPK().getNumServicio() == Parametro.SERVICIO_ReaperturaReposicionMedioMetroTuberiaAguaPotable.getInt()) {
                tipoAccionReapertura = Parametro.IdTipoAccion_ReaperturaMedioMetroTuberia.getInt();
            }
            if (tipoAccionReapertura != null) {
                registrarAccion_SS(s, tbSolicitudServicio, tipoAccionReapertura);
            }
        }
    }

    private void registrarAccion_SS(Session s, TbSolicitudServicio tbSolicitudServicio, Integer tipoAccionReapertura) throws Exception {
        TbSuministro tbSuministro = tbSolicitudServicio.getTbSuministro();
        if (tbSuministro != null) {
            TbPeriodo tbPeriodo = this.tbPeriodoFacadeLocal.buscarPeriodoActual(s);
            TbTipoClasificacionAccionArea tbTipoClasificacionAccionArea = this.consultaCASDAOLocal.getTipoAccionBySistemaIndividuales(s, Parametro.IdAreaCas_Cobranza.getInt(), tipoAccionReapertura);
            TbAccion tbAccion = new TbAccion();
            tbAccion.setFechaRegistro(Calendar.getInstance().getTime());
            tbAccion.setIdProvincia(tbSuministro.getIdProvincia());
            tbAccion.setIdDistrito(tbSuministro.getIdDistrito());
            tbAccion.setIdCiclo(tbSuministro.getTbCiclo().getTbCicloPK().getIdCiclo());
            tbAccion.setIdUsuario(this.servicioUsuario.getDniUsuario());
            tbAccion.setObservacion("REAPERTURA POR SOLICITUD");
            tbAccion.setIdPeriodoAnio(tbPeriodo.getTbPeriodoPK().getIdPeriodoAnio());
            tbAccion.setIdPeriodoMes(tbPeriodo.getTbPeriodoPK().getIdPeriodoMes());
            tbAccion.setTbTipoClasificacionAccionArea(tbTipoClasificacionAccionArea);
            tbAccion.setFlagAnulada(Boolean.FALSE);
            tbAccion.setCantidad(1);
            tbAccion.setFlagPorOcurrencia(Boolean.FALSE);
            tbAccion.setIdTipoServiceT(Parametro.IdTipoServiceT_CONTRATISTA.getVal());
            s.persist(tbAccion);
            s.flush();

            TbAccionCliente tbAccionCliente = new TbAccionCliente();
            tbAccionCliente.setTbSuministro(tbSuministro);
            tbAccionCliente.setDireccion(tbSuministro.getDireccionPredio());
            tbAccionCliente.setNombreCliente(tbSuministro.getNombreTitularSuministro());
            tbAccionCliente.setIdMedidor(tbMedidorFacadeLocal.buscarMedidorAsignadoSuministro(s, tbSuministro.getNumInscripcion()));
            tbAccionCliente.setNumSolicitud(tbSolicitudServicio.getNumSolicitud());
            tbAccionCliente.setIdAccion(tbAccion.getIdAccion());
            tbAccionCliente.setTbAccion(tbAccion);
            s.persist(tbAccionCliente);
            s.flush();
        }

    }

    @Override
    public List<TbCarteraDetalle> buscarTbCarteraDetalleXIdCartera(Session s, Long idCartera) throws Exception {
        List<TbCarteraDetalle> list = null;
        try {
            Query query = s.createQuery("FROM TbCarteraDetalle as o WHERE o.tbCartera.idCorrCartera=? order by o.tbCategoria.idCorrCategoria, o.nroRecibosDeuda").setLong(0, idCartera);
            if (query != null) {
                list = query.list();
            }
        } catch (Exception e) {
            verlog.warn("ConvenioDao-->buscarTbCarteraDetalleXIdCartera-------->" + e.getMessage());
            throw e;
        }
        return list;
    }

    @Override
    public TbCartera buscarTbCarteraXIdCartera(Session s, Long idCartera) throws Exception {
        TbCartera tbCartera = null;
        try {

            Query query = s.createQuery("SELECT t FROM TbCartera t WHERE t.idCorrCartera = ?").setLong(0, idCartera);
            if (query != null) {
                tbCartera = (TbCartera) query.uniqueResult();
            }
        } catch (Exception e) {
            verlog.warn("ConvenioDao-->buscarTbCarteraXIdCartera-------->" + e.getMessage());
            throw e;
        }
        return tbCartera;
    }

    @Override
    public List<TbNotaCobranza> buscarNotasCobranzaPorEstado(Session s, long numInscripcion, Parametro... estadoRecibo) {
        List<TbNotaCobranza> list;
        Criteria criteria = s.createCriteria(TbNotaCobranza.class);
        criteria.add(Restrictions.eq("numInscripcion", numInscripcion));
        if (estadoRecibo.length > 0) {
            Disjunction disjunction = Restrictions.disjunction();
            for (Parametro estado : estadoRecibo) {
                disjunction.add(Restrictions.eq("idEstadoReciboT", Short.valueOf(estado.getVal())));
            }
            criteria.add(disjunction);
        }
        list = criteria.list();
        return list;
    }

    private void registrarAsientoContableNota(Session s, TbNota tb_nota, List<TbNotaDetalleCargos> listaDetalleCargosNota) throws Exception {
        int tipoNota = 0;
        int idMomentoNota = 0;
        String docuSerieOri = null;
        String docuNumeroOri = null;
        String docuVerificacionOri = null;
        String tipoReciboOrigen = null;        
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
            for (TbNotaDetalleCargos tbNotaDetalleCargos : listaDetalleCargosNota)                
                administrarAsientosContabilidadDAO.guardarAsientoContable(s, tbNotaDetalleCargos.getTbConceptos().getIdConcepto(), 1, tipoNota, new Fecha(tb_nota.getFechaEmision()).getAnio(), new Fecha(tb_nota.getFechaEmision()).getMes() + 1, tb_nota.getNotaSerie(), tb_nota.getNotaCodigo(), tb_nota.getNotaVerificacion(), idMomentoNota, tbNotaDetalleCargos.getMontoCargado().abs(), tb_nota.getIdProvincia(), tb_nota.getIdDistrito(), tb_nota.getNumInscripcion(), docuSerieOri, docuNumeroOri, docuVerificacionOri, tipoReciboOrigen, numAsientoContableGenerado, idProvinciaCancelado, idDistritoCancelado, null, null, null, null, null);            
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
                if (insertarAsientoContableConcepto) administrarAsientosContabilidadDAO.guardarAsientoContable(s, tbConceptos.getIdConcepto(), 1, tipoNota, new Fecha(tb_nota.getFechaEmision()).getAnio(), new Fecha(tb_nota.getFechaEmision()).getMes() + 1, tb_nota.getNotaSerie(), tb_nota.getNotaCodigo(), tb_nota.getNotaVerificacion(), idMomentoNota, monto.abs(), tb_nota.getIdProvincia(), tb_nota.getIdDistrito(), tb_nota.getNumInscripcion(), docuSerieOri, docuNumeroOri, docuVerificacionOri, tipoReciboOrigen, numAsientoContableGenerado, idProvinciaCancelado, idDistritoCancelado, null, null, null, null, null);                
            }
        }
    }

    private TbNotaDetalleCargos getNotaDetalleCargosRedondeo(Session s, TbNota tbNota) {
        TbNotaDetalleCargos tbNotaDetalleCargos = new TbNotaDetalleCargos();
        tbNotaDetalleCargos.setMontoCargado(tbNota.getRedondeo());
        tbNotaDetalleCargos.setImponible(Boolean.FALSE);
        TbConceptos tbConceptos = (TbConceptos) s.getNamedQuery("TbConceptos.findByIdConcepto").setLong("idConcepto", Parametro.IdConcepto_REDONDEO.getInt()).uniqueResult();
        tbNotaDetalleCargos.setConceptoCargo(tbConceptos.getDescripcion());
        tbNotaDetalleCargos.setTbConceptos(tbConceptos);
        tbNotaDetalleCargos.setTbNota(tbNota);
        return tbNotaDetalleCargos;
    }
    
    @Override
    public void registrarConvenioPorDecretoUrgencia(Session s, TbConvenio tbConvenio, TbConvenioSolicitante tbConvenioSolicitante, List<TbConvenioCuotas> listConvenioCuotases,
            List<TbReciboFacturacion> listaTbReciboFacturacion, List<TbNota> listaTbNota, Map<Object, List<TbConvenioRecibosCargos>> mapListaConvenioRecibosCargosFacturacion, TbConvenioDeclaracionJurada01 tbConvenioDeclaracionJurada01, TbCuentaCorrienteDetalle corrienteDetalle, TbSuministro tbSuministro) throws Exception {
        try {
            List<TbConvenioRecibos> listaTbConvenioRecibos = (List<TbConvenioRecibos>) tbConvenio.getTbConvenioRecibosCollection();
            TbConveniosSuministro tbConveniosSuministro = tbConvenio.getTbConveniosSuministro();
            s.save(tbConvenio);
            tbConveniosSuministro.setTbConvenio(tbConvenio);
            s.save(tbConveniosSuministro);
            s.flush();

            tbConvenioSolicitante.setIdCorrConvenioSuministro(tbConveniosSuministro.getIdCorrConvenioSuministro());
            tbConvenioSolicitante.setTbConveniosSuministro(tbConveniosSuministro);
            s.save(tbConvenioSolicitante);
            s.flush();

            tbConveniosSuministro.setTbConvenioSolicitante(tbConvenioSolicitante);
            tbConvenio.setTbConveniosSuministro(tbConveniosSuministro);
            tbConvenioSolicitante.setTbConveniosSuministro(tbConveniosSuministro);
            s.update(tbConveniosSuministro);
            s.update(tbConvenio);
            s.update(tbConvenioSolicitante);
            s.flush();

            //cuotas
            for (TbConvenioCuotas tbConvenioCuotas : listConvenioCuotases) {
                tbConvenioCuotas.getTbConvenioCuotasPK().setIdCorrConvenios(tbConvenio.getIdCorrConvenios());
                tbConvenioCuotas.setTbConvenio(tbConvenio);
                s.save(tbConvenioCuotas);
            }
            
            s.save(corrienteDetalle);
            s.flush();
            //convenio recibos, detalle
            for (TbConvenioRecibos tbConvenioRecibos : listaTbConvenioRecibos) {
                tbConvenioRecibos.setTbConvenio(tbConvenio);
                s.save(tbConvenioRecibos);
                s.flush();
                TbReciboFacturacion tbReciboFacturacion = tbConvenioRecibos.getTbReciboFacturacion();
                TbNota tbNota = tbConvenioRecibos.getTbNota();
                TbReciboColateral tbReciboColateral = tbConvenioRecibos.getTbReciboColateral();
                TbNotaCobranza tbNotaCobranza = tbConvenioRecibos.getTbNotaCobranza();
                List<TbConvenioRecibosCargos> tbConvenioRecibosCargoses = null;
                if (tbReciboFacturacion != null) {
                    tbConvenioRecibosCargoses = mapListaConvenioRecibosCargosFacturacion.get(tbReciboFacturacion);
                } else if (tbNota != null) {
                    tbConvenioRecibosCargoses = mapListaConvenioRecibosCargosFacturacion.get(tbNota);
                } else if (tbReciboColateral != null) {
                    tbConvenioRecibosCargoses = mapListaConvenioRecibosCargosFacturacion.get(tbReciboColateral);
                } else if (tbNotaCobranza != null) {
                    tbConvenioRecibosCargoses = mapListaConvenioRecibosCargosFacturacion.get(tbNotaCobranza);
                }
                for (TbConvenioRecibosCargos tbConvenioRecibosCargos : tbConvenioRecibosCargoses) {
                    tbConvenioRecibosCargos.setTbConvenioRecibos(tbConvenioRecibos);
                    if(tbConvenioRecibosCargos.getIdConvenio() != null){
                        Long idConvenioQueCuotaVaEntrarFraccionamiento = tbConvenioRecibosCargos.getIdConvenio();
                        Integer numCuotaQueVaEntrarFraccionamiento = tbConvenioRecibosCargos.getNumCuota();
                        TbConvenioCuotas tbConvenioCuotaQueVaEntroFraccionamiento = (TbConvenioCuotas)s.getNamedQuery("TbConvenioCuotas.findByConvenioCuotaPorIdNumCuota")
                                .setLong("idCorrConvenios", idConvenioQueCuotaVaEntrarFraccionamiento)
                                .setInteger("numCuota", numCuotaQueVaEntrarFraccionamiento)
                                .uniqueResult();
                        if(tbConvenioCuotaQueVaEntroFraccionamiento == null){
                            throw new ExceptionComercial("NO SE ENCONTRÓ CUOTA N° "+numCuotaQueVaEntrarFraccionamiento+" DEL CONVENIO N° "+idConvenioQueCuotaVaEntrarFraccionamiento+".");
                        }
                        tbConvenioCuotaQueVaEntroFraccionamiento.setIdEstadoCuotaT(Parametro.IdEstadoCuotaConvenioT_EN_FRACCIONAMIENTO.getVal());
                        s.update(tbConvenioCuotaQueVaEntroFraccionamiento);
                    }
                    s.save(tbConvenioRecibosCargos);
                    
                    s.flush();
                }
            }

            //recibo facturacion
            for (TbReciboFacturacion tbReciboFacturacion : listaTbReciboFacturacion) {
                s.update(tbReciboFacturacion);
                s.flush();
            }
            /*notas*/
            for (TbNota nota : listaTbNota) {
                s.update(nota);
                s.flush();
            }
            if (tbConvenioDeclaracionJurada01 != null) {
                s.persist(tbConvenioDeclaracionJurada01);
                s.flush();
            }
            
            //registrarAsientoContableNota(s, tbNota, listaDetalleCargosNota);
            // REGISTRANDO COMPORTAMIENTO COMERCIAL
            registrarComportamientoComercialConvenioPorDecretoUrgencia(s, tbSuministro, tbConvenio);
        } catch (Exception ex) {
            throw ex;
        }
    }
    
    private void registrarComportamientoComercialConvenioPorDecretoUrgencia(Session s, TbSuministro tbSuministro, TbConvenio tbConvenio) {
        TbComportamientoComercial comportamientoComercial = new TbComportamientoComercial();
        comportamientoComercial.setDescripcion("CELEBRACIÓN DE CONVENIO " + Parametro.IdTipoConvenio_POR_DECRETO_URGENCIA_036_2020.getDescripcion() + ". REGISTRADO VÍA PÁGINA WEB INSTITUCIONAL" );
        comportamientoComercial.setFechaProceso(tbConvenio.getFechaCelebracion());
        comportamientoComercial.setIdTipoAnexo(Parametro.IdAnexo_CONVENIO.getVal());
        comportamientoComercial.setNumAnexo("" + tbConvenio.getIdCorrConvenios());
        comportamientoComercial.setTbSuministro(tbSuministro);
        s.save(comportamientoComercial);
    }
    
    @Override
    public void agregandoReciboNotasAFraccionamientoPorDU(Session s, TbConvenio tbConvenio,List<TbConvenioCuotas> listConvenioCuotases,
            List<TbReciboFacturacion> listaTbReciboFacturacion, List<TbNota> listaTbNota, List<TbConvenioRecibos> listaTbConvenioRecibos, Map<Object, List<TbConvenioRecibosCargos>> mapListaConvenioRecibosCargosFacturacion, TbCuentaCorrienteDetalle corrienteDetalle, TbSuministro tbSuministro) throws Exception {
        try {
            s.update(tbConvenio);
            s.flush();
            //cuotas
            for (TbConvenioCuotas tbConvenioCuotas : listConvenioCuotases) {
                tbConvenioCuotas.getTbConvenioCuotasPK().setIdCorrConvenios(tbConvenio.getIdCorrConvenios());
                tbConvenioCuotas.setTbConvenio(tbConvenio);
                s.saveOrUpdate(tbConvenioCuotas);
            }
            s.save(corrienteDetalle);
            s.flush();
            //convenio recibos, detalle
            for (TbConvenioRecibos tbConvenioRecibos : listaTbConvenioRecibos) {
                tbConvenioRecibos.setTbConvenio(tbConvenio);
                s.save(tbConvenioRecibos);
                s.flush();
                TbReciboFacturacion tbReciboFacturacion = tbConvenioRecibos.getTbReciboFacturacion();
                TbNota tbNota = tbConvenioRecibos.getTbNota();
                List<TbConvenioRecibosCargos> tbConvenioRecibosCargoses = null;
                if (tbReciboFacturacion != null) {
                    tbConvenioRecibosCargoses = mapListaConvenioRecibosCargosFacturacion.get(tbReciboFacturacion);
                } else if (tbNota != null) {
                    tbConvenioRecibosCargoses = mapListaConvenioRecibosCargosFacturacion.get(tbNota);
                }
                for (TbConvenioRecibosCargos tbConvenioRecibosCargos : tbConvenioRecibosCargoses) {
                    tbConvenioRecibosCargos.setTbConvenioRecibos(tbConvenioRecibos);
                    if(tbConvenioRecibosCargos.getIdConvenio() != null){
                        Long idConvenioQueCuotaVaEntrarFraccionamiento = tbConvenioRecibosCargos.getIdConvenio();
                        Integer numCuotaQueVaEntrarFraccionamiento = tbConvenioRecibosCargos.getNumCuota();
                        TbConvenioCuotas tbConvenioCuotaQueVaEntroFraccionamiento = (TbConvenioCuotas)s.getNamedQuery("TbConvenioCuotas.findByConvenioCuotaPorIdNumCuota")
                                .setLong("idCorrConvenios", idConvenioQueCuotaVaEntrarFraccionamiento)
                                .setInteger("numCuota", numCuotaQueVaEntrarFraccionamiento)
                                .uniqueResult();
                        if(tbConvenioCuotaQueVaEntroFraccionamiento == null){
                            throw new ExceptionComercial("NO SE ENCONTRÓ CUOTA N° "+numCuotaQueVaEntrarFraccionamiento+" DEL CONVENIO N° "+idConvenioQueCuotaVaEntrarFraccionamiento+".");
                        }
                        tbConvenioCuotaQueVaEntroFraccionamiento.setIdEstadoCuotaT(Parametro.IdEstadoCuotaConvenioT_EN_FRACCIONAMIENTO.getVal());
                        s.update(tbConvenioCuotaQueVaEntroFraccionamiento);
                    }
                    s.save(tbConvenioRecibosCargos);
                    
                    s.flush();
                }
            }
            //recibo facturacion
            for (TbReciboFacturacion tbReciboFacturacion : listaTbReciboFacturacion) {
                s.update(tbReciboFacturacion);
                s.flush();
            }
            /*notas*/
            for (TbNota nota : listaTbNota) {
                s.update(nota);
                s.flush();
            }
            // REGISTRANDO COMPORTAMIENTO COMERCIAL
            registrarComportamientoComercialAgregandoReciboNotasAFraccionamientoPorDU(s, tbSuministro, tbConvenio);
        } catch (Exception ex) {
            throw ex;
        }
    }
    
     private void registrarComportamientoComercialAgregandoReciboNotasAFraccionamientoPorDU(Session s, TbSuministro tbSuministro, TbConvenio tbConvenio) {
        TbComportamientoComercial comportamientoComercial = new TbComportamientoComercial();
        comportamientoComercial.setDescripcion("SE AGREGARON RECIBOS Y/O NOTAS A FRACCIONAMIENTO " + Parametro.IdTipoConvenio_POR_DECRETO_URGENCIA_036_2020.getDescripcion() + " N° " +tbConvenio.getIdCorrConvenios());
        comportamientoComercial.setFechaProceso(Calendar.getInstance().getTime());
        comportamientoComercial.setIdTipoAnexo(Parametro.IdAnexo_CONVENIO.getVal());
        comportamientoComercial.setNumAnexo("" + tbConvenio.getIdCorrConvenios());
        comportamientoComercial.setTbSuministro(tbSuministro);
        s.save(comportamientoComercial);
    }
}
