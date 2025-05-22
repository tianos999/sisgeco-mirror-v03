/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package facturacion.bussiness;

import comercial.entity.TbClientePK;
import comercial.entity.TbConceptos;
import comercial.entity.TbConvenio;
import comercial.entity.TbNota;
import comercial.entity.TbNotaCobranza;
import comercial.entity.TbNotaDetalleCargos;
import comercial.entity.TbReciboColateral;
import comercial.entity.TbReciboFacturacion;
import comercial.entity.TbReciboFacturacionCargos;
import comercial.entity.TbServicio;
import comercial.entity.TbSolicitudDatosComplementarios;
import comercial.entity.TbSolicitudDatosComplementariosPK;
import comercial.entity.TbSolicitudServicio;
import comercial.entity.TbSolicitudServiciosSolicitados;
import comercial.entity.TbSolicitudServiciosSolicitadosPK;
import comercial.entity.TbSuministro;
import comercial.helper.Parametro;
import comercial.helper.Sesion;
import exceptions.ExceptionComercial;
import facturacion.dao.AdministrarReciboDAOLocal;
import helper.Fecha;
import helper.Funciones;
import helperWeb.Utiles_Fecha_Cliente;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Collection;
import java.util.Date;
import java.util.List;
import mac.dao.ConsultaMACDAOLocal;
import org.hibernate.Session;
import org.hibernate.criterion.Restrictions;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import pojo.DetalleServConc;
import pojo.NotaCobranza;
import pojo.ReciboFacCol;
import recaudacion.dao.AdministrarPagosLocal;
import seguridad.servicios.ServicioUsuario;
import servicio.ServicioParametros;

/**
 *
 * @author pablojesus
 */
public class AdministrarNotaBusiness implements AdministrarNotaBusinessLocal {

    @Autowired
    private ServicioUsuario servicioUsuario;
    @Autowired
    private AdministrarReciboDAOLocal administrarReciboDAOLocal;
    @Autowired
    private AdministrarPagosLocal administrarPagosLocal;
    @Autowired
    private ConsultaMACDAOLocal consultaMACDAOLocal;
    @Autowired
    private ServicioParametros servicioParametros;
    private static Logger verlog = LoggerFactory.getLogger(AdministrarNotaBusiness.class);

    private ReciboFacCol getReciboFacCol_ReciboFacturacion_Nota(Session s, TbReciboFacturacion tbReciboFacturacion) {
        ReciboFacCol reciboFacCol = new ReciboFacCol();
        TbClientePK tbClientePK = new TbClientePK(tbReciboFacturacion.getIdTipoDocumentoT(), tbReciboFacturacion.getIdCliente());
        TbSuministro tbSuministro = tbReciboFacturacion.getTbSuministro();

        reciboFacCol.setCodigo(tbReciboFacturacion.getReccolCodigo());
        reciboFacCol.setSerie(tbReciboFacturacion.getReccolSerie());
        reciboFacCol.setVerificacion(tbReciboFacturacion.getReccolVerificacion());
        reciboFacCol.setId(tbReciboFacturacion.getIdCorrRecfac());

        String nombreTitularSuministro = tbSuministro.getNombreTitularSuministro();
        String direccionTitularSuministro = tbSuministro.getDireccionTitularSuministro();

        reciboFacCol.setMonto(tbReciboFacturacion.getMontoPendiente().doubleValue());
        reciboFacCol.setTotal(tbReciboFacturacion.getTotalPendiente().doubleValue());
        reciboFacCol.setIgv(tbReciboFacturacion.getIgvUtilizado());
        reciboFacCol.setTipoRecibo(Parametro.IdTipoReciboT_FACTURACION.getDescripcion());
        reciboFacCol.setRedondeo(tbReciboFacturacion.getRedondeo().doubleValue());
        
        reciboFacCol.setNumInscripcion(tbSuministro.getNumInscripcion());
        reciboFacCol.setClienteDireccion(direccionTitularSuministro);
        reciboFacCol.setNombreCliente(nombreTitularSuministro);
        reciboFacCol.setIdCliente(tbClientePK.getIdCliente());
        reciboFacCol.setIdTipoDocumentoT(tbClientePK.getIdTipoDocumentoT());
        reciboFacCol.setPeriodo(Utiles_Fecha_Cliente.getNombreMes(String.format("%02d", tbReciboFacturacion.getMesFacturacion())) + " " + tbReciboFacturacion.getAnioFacturacion());
        reciboFacCol.setFechaCancelado(tbReciboFacturacion.getFechaCancelado() != null ? Fecha.cambiarFormatoInmediato(tbReciboFacturacion.getFechaCancelado(), Fecha.DATE_FORMAT_DATETIME_12HOURS) : null);

        List<TbReciboFacturacionCargos> listaDetalleReciboFacturacion = (List<TbReciboFacturacionCargos>) tbReciboFacturacion.getTbReciboFacturacionCargosCollection();
        List<DetalleServConc> detalle = new ArrayList<DetalleServConc>();

        for (TbReciboFacturacionCargos rfc : listaDetalleReciboFacturacion) {
            TbConceptos concepto = rfc.getTbConceptos();
            DetalleServConc d = new DetalleServConc();            
            d.setIdConcepto(concepto.getIdConcepto().intValue());
            d.setDescripcionConcepto(rfc.getConceptoCargo());
            d.setNumServicio(concepto.getIdConcepto().intValue());
            d.setDescripcionServicio(rfc.getConceptoCargo());
            d.setIdCorrRecFac(rfc.getIdCorrReciboFacturacionCargos());
            d.setImponible(rfc.getImponible());
            d.setMonto(rfc.getMontoCargado().doubleValue());
            d.setNumCuota(rfc.getNumCuota());
            d.setTotalCuotas(rfc.getTotalCuotas());
            d.setCantidad(1);
            detalle.add(d);
        }
        reciboFacCol.setDetalleServConcs(detalle);

        return reciboFacCol;
    }


    @Override
    public ReciboFacCol buscarReciboFacturacionDetalle_Nota(String serie, String codigo, String verificacion, Long numSolicitud) throws ExceptionComercial, RuntimeException {
        ReciboFacCol reciboFacCol = null;
        Session s = null;
        try {
            s = Sesion.getSesionComercial();
            TbReciboFacturacion tbReciboFacturacion = administrarReciboDAOLocal.buscarReciboFacturacion(s, serie, codigo, verificacion);
            evaluarReciboFacturacionNota(tbReciboFacturacion);
            reciboFacCol = getReciboFacCol_ReciboFacturacion_Nota(s, tbReciboFacturacion);
            reciboFacCol.setMensaje("RECIBO FACTURACION " + (serie + "-" + codigo + "-" + verificacion)+ " ENCONTRADO. ESTADO DE RECIBO: " + Parametro.getEstadoPagoRF(tbReciboFacturacion.getIdEstadoReciboT()).getDescripcion());
        } catch (RuntimeException ex) {
            reciboFacCol = null;
            throw ex;
        } finally {
            Sesion.cerrarSession(s);
        }
        return reciboFacCol;
    }

    @Override
    public ReciboFacCol buscarReciboFacturacionDetalle_Negociacion(long idCorrRecFac) throws ExceptionComercial, RuntimeException {
        ReciboFacCol reciboFacCol = null;
        Session s = null;
        try {
            s = Sesion.getSesionComercial();
            TbReciboFacturacion tbReciboFacturacion = administrarReciboDAOLocal.buscarReciboFacturacion(s, idCorrRecFac);
            evaluarReciboFacturacionNegociacion(tbReciboFacturacion);
            reciboFacCol = getReciboFacCol_ReciboFacturacion_Nota(s, tbReciboFacturacion);
            reciboFacCol.setMensaje("RECIBO FACTURACION ENCONTRADO");
        } catch (RuntimeException ex) {
            reciboFacCol = null;
            throw ex;
        } finally {
            Sesion.cerrarSession(s);
        }
        return reciboFacCol;
    }

    @Override
    public ReciboFacCol buscarReciboColateralDetalle_Nota(String serie, String codigo, String verificacion, Long numSolicitud) throws ExceptionComercial, RuntimeException {
        ReciboFacCol reciboFacCol = null;
        Session s = null;
        try {
            s = Sesion.getSesionComercial();
            TbReciboColateral tbReciboColateral = administrarPagosLocal.buscarReciboColateral(s, serie, codigo, verificacion);            
            evaluarReciboColateralNota(tbReciboColateral, esSolicitudDevolucion(s, numSolicitud));
            reciboFacCol = getReciboFacCol_ReciboColateral_Nota(s, tbReciboColateral);
            reciboFacCol.setMensaje("RECIBO COLATERAL ENCONTRADO");
        } catch (RuntimeException ex) {
            reciboFacCol = null;
            throw ex;
        } finally {
            Sesion.cerrarSession(s);
        }
        return reciboFacCol;
    }
    public Boolean esSolicitudDevolucion(Session s, Long numSolicitud){      
        TbSolicitudServicio tbSolicitudServicio = (TbSolicitudServicio) s.get(TbSolicitudServicio.class, numSolicitud);
        System.out.println("tbSolicitudServicio.getTbSolicitudServiciosSolicitadosCollection(): " + tbSolicitudServicio.getTbSolicitudServiciosSolicitadosCollection().size());
        List<TbSolicitudServiciosSolicitados> lista = (List<TbSolicitudServiciosSolicitados>) tbSolicitudServicio.getTbSolicitudServiciosSolicitadosCollection();
        Boolean esSolicitudDevolucion = lista.get(0).getTbServicio().getNumServicio() == Parametro.SERVICIO_DevolucionDePagoCheque.getInt() || lista.get(0).getTbServicio().getNumServicio() == Parametro.SERVICIO_DevolucionDePagoCompensacion.getInt();
        return esSolicitudDevolucion;
    }
    private ReciboFacCol getReciboFacCol_ReciboColateral_Nota(Session s, TbReciboColateral tbReciboColateral) {
        ReciboFacCol recibo = new ReciboFacCol();
        TbSolicitudServicio tbSolicitudServicio = tbReciboColateral.getTbSolicitudServicio();
        recibo.setCodigo(tbReciboColateral.getReccolCodigo());
        recibo.setSerie(tbReciboColateral.getReccolSerie());
        recibo.setVerificacion(tbReciboColateral.getReccolVerificacion());
        recibo.setId(tbReciboColateral.getIdCorrReccol());
        recibo.setNumSolicitud(tbSolicitudServicio.getNumSolicitud());
        recibo.setMonto(tbReciboColateral.getMontoPendiente().doubleValue());
        recibo.setTotal(tbReciboColateral.getTotalPendiente().doubleValue());
        recibo.setIgv(tbReciboColateral.getIgvUtilizado());
        recibo.setTipoRecibo(Parametro.IdTipoReciboT_COLATERAL.getDescripcion());
        recibo.setRedondeo(tbReciboColateral.getRedondeo().doubleValue());
        recibo.setNumInscripcion(tbReciboColateral.getNumInscripcion());

        Collection<TbSolicitudDatosComplementarios> tbSolicitudDatosComplementariosCollection = tbSolicitudServicio.getTbSolicitudDatosComplementariosCollection();
        for (TbSolicitudDatosComplementarios datosComplementarios : tbSolicitudDatosComplementariosCollection) {
            if (Parametro.IdTipoComplementoSolicitudT_SOLICITANTE.compare(datosComplementarios.getTbSolicitudDatosComplementariosPK().getIdTipoComplementoSolicitudT())) {
                recibo.setIdTipoDocumentoT(datosComplementarios.getIdTipoDocumentoT());
                recibo.setIdCliente(datosComplementarios.getCodigoCliente());
                recibo.setClienteDireccion(datosComplementarios.getDireccion());
                recibo.setNombreCliente(Funciones.getNombreCompleto(datosComplementarios.getNombre(), datosComplementarios.getApellidoPaterno(), datosComplementarios.getApellidoMaterno()));
                break;
            }
        }
        List<DetalleServConc> detalleReciboColateral = getDetalleReciboColateral_Nota(s, tbReciboColateral);
        recibo.setDetalleServConcs(detalleReciboColateral);
        return recibo;
    }

    private List<DetalleServConc> getDetalleReciboColateral_Nota(Session s, TbReciboColateral tbReciboColateral) {
        TbSolicitudServicio tbSolicitudServicio = tbReciboColateral.getTbSolicitudServicio();

        List<DetalleServConc> detalleServConcs = consultaMACDAOLocal.buscarDetalleServSol(s, tbSolicitudServicio.getNumSolicitud());
        int idConcepto;
        for (DetalleServConc detalleServConc : detalleServConcs) {
            idConcepto = detalleServConc.getIdConcepto();
            detalleServConc.setIdConcepto(detalleServConc.getNumServicio());
            detalleServConc.setNumServicio(idConcepto);
        }

        DetalleServConc detalleIGV = new DetalleServConc();
        detalleIGV.setDescripcionServicio(Parametro.IdConcepto_IGV.getDescripcion() + " " + tbReciboColateral.getIgvUtilizado());
        detalleIGV.setIdConcepto(Parametro.IdConcepto_IGV.getInt());
        detalleIGV.setNumServicio(Parametro.IdConcepto_IGV.getInt());
        detalleIGV.setDescripcionServicio(Parametro.IdConcepto_IGV.getDescripcion());
        detalleIGV.setDescripcionConcepto(Parametro.IdConcepto_IGV.getDescripcion());
        detalleIGV.setIdCorrRecFac(Long.valueOf(0));
        detalleIGV.setImponible(false);
        detalleIGV.setCantidad(1);
        detalleIGV.setMonto(tbReciboColateral.getIgvCalculado().doubleValue());

        DetalleServConc detalleRedondeo = new DetalleServConc();
        detalleRedondeo.setDescripcionServicio(Parametro.IdConcepto_REDONDEO.getDescripcion());
        detalleRedondeo.setIdConcepto(Parametro.IdConcepto_REDONDEO.getInt());
        detalleRedondeo.setNumServicio(Parametro.IdConcepto_REDONDEO.getInt());
        detalleRedondeo.setDescripcionServicio(Parametro.IdConcepto_REDONDEO.getDescripcion());
        detalleRedondeo.setDescripcionConcepto(Parametro.IdConcepto_REDONDEO.getDescripcion());
        detalleRedondeo.setIdCorrRecFac(Long.valueOf(0));
        detalleRedondeo.setImponible(false);
        detalleRedondeo.setMonto(tbReciboColateral.getRedondeo().doubleValue());
        detalleRedondeo.setCantidad(1);

        detalleServConcs.add(detalleIGV);
        detalleServConcs.add(detalleRedondeo);
        return detalleServConcs;
    }

    /**
     *
     * @param s Session de Hibernate
     * @param tbReciboFacturacion Datos del Recibo de Facturación que origina la
     * nota
     * @param tbNota Recibe la instancia de Nota que se creará en la BD
     * @param cargosNota Recibe la lista de los cargos que llegan desde la vista
     * @throws ExceptionComercial
     * @throws RuntimeException
     */
    private void crearCargosNotaReciboFacturacion(Session s, TbReciboFacturacion tbReciboFacturacion, TbNota tbNota, List<DetalleServConc> cargosNota) throws ExceptionComercial, RuntimeException {        
        List<TbNotaDetalleCargos> tbNotaDetalleCargos = new ArrayList<TbNotaDetalleCargos>();        
        BigDecimal montoImponibleNota = BigDecimal.ZERO;
        BigDecimal montoIgvNota = BigDecimal.ZERO;
        BigDecimal montoNoImponibleNota = BigDecimal.ZERO;
        BigDecimal montoRedondeoNota = BigDecimal.ZERO;
        BigDecimal montoTotalNota = BigDecimal.ZERO;
        BigDecimal montoTotalReciboFacturacion = tbReciboFacturacion.getTotalPendiente();
        boolean cargoModificado = false;
        boolean esMontoTotalConRedondeoAnterior = Funciones.esMontoTotalConRedondeoAnterior(montoTotalReciboFacturacion);
//        System.out.println("TIPO NOTA: " + tbNota.getIdTipoNota());
        Parametro idTipoNotaT = Parametro.getTipoNota(tbNota.getIdTipoNota());
        //Parametro momentoNota = idTipoNotaT.equals(Parametro.IdTipoNotaT_DEBITO) ? Parametro.idMomento_ND_ASIENTOS_CONTABLES: (idTipoNotaT.equals(Parametro.IdTipoNotaT_CREDITO) ? Parametro.idMomento_NC_ASIENTOS_CONTABLES : null);
        Parametro idEstadoPagoReciboT = idTipoNotaT.equals(Parametro.IdTipoNotaT_DEBITO) ? Parametro.IdEstadoPagoRF_EN_NOTA_DEBITO: (idTipoNotaT.equals(Parametro.IdTipoNotaT_CREDITO) ? Parametro.IdEstadoPagoRF_EN_NOTA_CREDITO : null);
        for (DetalleServConc cargoNota : cargosNota) {            
//            System.out.println("==CargoNota: " + cargoNota.toString());
            /*En esta primera verificacion el IGV y el REDONDEO se dejan pasar porque son necesarios como cargos*/
            if (cargoNota.getIdConcepto() != Parametro.IdConcepto_TOTAL.getInt() && cargoNota.getIdConcepto() != Parametro.IdConcepto_DIFERENCIA.getInt()) {
                TbReciboFacturacionCargos cargoRecibo = (TbReciboFacturacionCargos) s.get(TbReciboFacturacionCargos.class, cargoNota.getIdCorrRecFac());
                cargoModificado = (cargoRecibo.getMontoCargado().subtract(BigDecimal.valueOf(cargoNota.getMonto())).compareTo(BigDecimal.ZERO) != 0);
                cargoModificado = cargoModificado || (cargoNota.getIdConcepto() == Parametro.IdConcepto_REDONDEO.getInt()); //El redondeo es obligatorio
                if (cargoRecibo != null && cargoModificado) {
                    TbNotaDetalleCargos cargo = new TbNotaDetalleCargos();
                    cargo.setMontoOriginal(cargoRecibo.getMontoCargado());
                    cargo.setMontoCargado(BigDecimal.valueOf(cargoNota.getMonto()));
                    cargo.setMontoNota(cargo.getMontoOriginal().subtract(cargo.getMontoCargado()));                    
                    cargo.setImponible(cargoRecibo.getImponible());
                    cargo.setConceptoCargo(cargoRecibo.getConceptoCargo());
                    cargo.setTbConceptos(cargoRecibo.getTbConceptos());
                    if (cargoRecibo.getIdCorrConvenios() != null) {
                        cargo.setTbConvenio(new TbConvenio(cargoRecibo.getIdCorrConvenios()));
                        cargo.setNumCuota(cargoRecibo.getNumCuota());
                        cargo.setTotalCuotas(cargoRecibo.getTotalCuotas());
                    }
                    cargo.setTbNota(tbNota);
                    /*Aca se filtra el IGV y el REDONDEO para que no afecten el total de la Nota*/
                    if (cargoNota.getIdConcepto() != Parametro.IdConcepto_IGV.getInt() && cargoNota.getIdConcepto() != Parametro.IdConcepto_REDONDEO.getInt())
                        if (cargo.getImponible()) montoImponibleNota = montoImponibleNota.add(cargo.getMontoNota().abs());
                        else montoNoImponibleNota = montoNoImponibleNota.add(cargo.getMontoNota().abs());                                                                
                    cargo.setMontoNota(cargo.getMontoNota().abs());
                    tbNotaDetalleCargos.add(cargo);
                }
            }
        }
        montoIgvNota = montoImponibleNota.multiply(new BigDecimal(tbReciboFacturacion.getIgvUtilizado())).setScale(2, RoundingMode.HALF_UP);
        montoTotalNota = montoImponibleNota.add(montoNoImponibleNota).add(montoIgvNota).setScale(2, RoundingMode.HALF_UP);
        if(esMontoTotalConRedondeoAnterior) montoRedondeoNota = Funciones.redondeaMontoCircularAnterior(montoTotalNota).subtract(montoTotalNota).setScale(2, RoundingMode.HALF_UP);
        else montoRedondeoNota = Funciones.redondeaMonto(montoTotalNota).subtract(montoTotalNota).setScale(2, RoundingMode.HALF_UP);        
        montoTotalNota = montoTotalNota.add(montoRedondeoNota).setScale(2, RoundingMode.HALF_UP);

        for (TbNotaDetalleCargos buscaTotales : tbNotaDetalleCargos)
            if (buscaTotales.getTbConceptos().getIdConcepto() == Parametro.IdConcepto_REDONDEO.getInt()) buscaTotales.setMontoNota(montoRedondeoNota);
            else if (buscaTotales.getTbConceptos().getIdConcepto() == Parametro.IdConcepto_IGV.getInt()) buscaTotales.setMontoNota(montoIgvNota);                  
        
//        System.out.println("Imponible / No Imponible / IGV / montoNota / Redondeo: " + montoImponibleNota + " / " +  montoNoImponibleNota + " / " + montoIgvNota  + " / " + montoTotalNota + " / " + montoRedondeoNota);         
        //if (idTipoNotaT == null && idEstadoPagoReciboT == null) throw new ExceptionComercial("NO SE PUEDE GENERAR NOTA, NO HAY CAMBIOS EN MONTOS");        
        tbReciboFacturacion.setFlagAfectadoNota(Boolean.TRUE);
        tbReciboFacturacion.setIdEstadoReciboT(tbReciboFacturacion.getIdEstadoReciboT() == Parametro.IdEstadoPagoRF_CANCELADO.getShort() || tbReciboFacturacion.getIdEstadoReciboT() == Parametro.IdEstadoPagoRF_PENDIENTE_CONVENIO.getShort() ? tbReciboFacturacion.getIdEstadoReciboT() : idEstadoPagoReciboT.getShort());
        tbReciboFacturacion.setTbNota(tbNota);
        
        tbNota.setTbNotaDetalleCargosCollection(tbNotaDetalleCargos);
        tbNota.setTbReciboFacturacion(tbReciboFacturacion);
        tbNota.setIgvCalculado(montoIgvNota);
        tbNota.setIgvUtilizado(tbReciboFacturacion.getIgvUtilizado());
        tbNota.setTotalNota(montoTotalNota);
        tbNota.setMontoPendiente(montoImponibleNota);
        tbNota.setTotalPagoUsuario(montoTotalNota);
        tbNota.setRedondeo(montoRedondeoNota);
    }

    private void asignarDetalleNota_ReciboFacturacion(TbReciboFacturacion tbReciboFacturacion, TbNota tbNota, List<DetalleServConc> listaDetalleServConcsd) throws ExceptionComercial, RuntimeException {
        List<DetalleCargo> listaCargosRecibo = new ArrayList<DetalleCargo>();
        Collection<TbReciboFacturacionCargos> tbReciboFacturacionCargosCollection = tbReciboFacturacion.getTbReciboFacturacionCargosCollection();
        List<TbNotaDetalleCargos> listaCargosNota = new ArrayList<TbNotaDetalleCargos>();

        Double igv = 0.0;
        BigDecimal redondeoNotaActual = BigDecimal.ZERO;
        Double redondeo = null;
        Double totalNota = null;
        Double diferencia = null;
        double montoImponible = 0;
        double totalPagoUsuario = 0;
        int i = 0;
        for (DetalleServConc detalle : listaDetalleServConcsd) {
//            System.out.println("detalle.getIdConcepto()::detalle.getIdCorrRecFac()********" + detalle.getIdConcepto() + "::" + detalle.getIdCorrRecFac());
            if (Parametro.IdConcepto_IGV.compare("" + detalle.getIdConcepto())) {
                igv = detalle.getMonto();
            } else if (Parametro.IdConcepto_REDONDEO.compare("" + detalle.getIdConcepto())) {
                redondeo = detalle.getMonto();
            } else if (Parametro.IdConcepto_TOTAL.compare("" + detalle.getIdConcepto())) {
                totalPagoUsuario = detalle.getMonto();
            } else if (Parametro.IdConcepto_DIFERENCIA.compare("" + detalle.getIdConcepto())) {
                diferencia = detalle.getMonto();
            }
        }
        Parametro idTipoNotaT = null;
        Parametro idEstadoPagoReciboT = null;
        totalNota = totalPagoUsuario - tbReciboFacturacion.getTotalPendiente().doubleValue();
        verlog.debug("totalPagoUsuario: " + totalPagoUsuario);
        verlog.debug("totalNota: " + totalNota);
        verlog.debug("diferencia: " + diferencia);
        if (totalNota > 0) {
            idTipoNotaT = Parametro.IdTipoNotaT_DEBITO;
            idEstadoPagoReciboT = Parametro.IdEstadoPagoRF_EN_NOTA_DEBITO;
        } else if (totalNota == 0) {
            throw new ExceptionComercial("NO SE PUEDE GENERAR NOTA, NO HAY CAMBIOS EN MONTOS");
        } else {
            idTipoNotaT = Parametro.IdTipoNotaT_CREDITO;
            idEstadoPagoReciboT = Parametro.IdEstadoPagoRF_EN_NOTA_CREDITO;
        }
        totalNota = Math.abs(totalNota);

        bd:
        for (TbReciboFacturacionCargos tbReciboFacturacionCargos : tbReciboFacturacionCargosCollection) {
            Long id = tbReciboFacturacionCargos.getIdCorrReciboFacturacionCargos();
//            if (tbReciboFacturacionCargos.getImponible() == true) {
            cliente:
            for (DetalleServConc detalle : listaDetalleServConcsd) {
                if (id.longValue() == detalle.getIdCorrRecFac().longValue()) { // EL idCorrRecFac de TOTAL Y DIFERENCIA ES CERO POR ESO NO SON CONSIDERADOS COMO CARGOS DE LA NOTA
                    DetalleCargo detalleCargo = new DetalleCargo();
                    detalleCargo.setMontoCargado(BigDecimal.valueOf(detalle.getMonto()));
                    detalleCargo.setMontoOriginal(tbReciboFacturacionCargos.getMontoCargado());
                    detalleCargo.setMontoNota(detalleCargo.getMontoCargado().subtract(detalleCargo.getMontoOriginal()));
                    detalleCargo.setDescripcionConcepto(tbReciboFacturacionCargos.getConceptoCargo());
                    detalleCargo.setIdCorrRecibo(tbReciboFacturacionCargos.getIdCorrReciboFacturacionCargos());
                    detalleCargo.setImponible(tbReciboFacturacionCargos.getImponible());
                    detalleCargo.setTbConceptos(tbReciboFacturacionCargos.getTbConceptos());
                    detalleCargo.setNumCuota(tbReciboFacturacionCargos.getNumCuota());
                    detalleCargo.setTotalCuotas(tbReciboFacturacionCargos.getTotalCuotas());
                    detalleCargo.setIdCorrConvenios(tbReciboFacturacionCargos.getIdCorrConvenios());
                    listaCargosRecibo.add(detalleCargo);
                    continue bd;
                }
            }
//            }
        }

        for (DetalleCargo detalleCargo : listaCargosRecibo) {
            TbNotaDetalleCargos tbNotaDetalleCargos = new TbNotaDetalleCargos();
            if (detalleCargo.getTbConceptos().getIdConcepto() == Parametro.IdConcepto_REDONDEO.getInt()) {
                tbNotaDetalleCargos.setMontoCargado(detalleCargo.getMontoCargado().negate());
                redondeoNotaActual = tbNotaDetalleCargos.getMontoCargado();
            } else {
                tbNotaDetalleCargos.setMontoCargado(detalleCargo.getMontoCargado());
            }
            tbNotaDetalleCargos.setMontoOriginal(detalleCargo.getMontoOriginal());
            tbNotaDetalleCargos.setMontoNota(detalleCargo.getMontoNota());
            tbNotaDetalleCargos.setImponible(detalleCargo.isImponible());
            tbNotaDetalleCargos.setConceptoCargo(detalleCargo.getDescripcionConcepto());
            tbNotaDetalleCargos.setTbConceptos(detalleCargo.getTbConceptos());
            if (detalleCargo.getIdCorrConvenios() != null) {
                tbNotaDetalleCargos.setTbConvenio(new TbConvenio(detalleCargo.getIdCorrConvenios()));
                tbNotaDetalleCargos.setNumCuota(detalleCargo.getNumCuota());
                tbNotaDetalleCargos.setTotalCuotas(detalleCargo.getTotalCuotas());
            }
            tbNotaDetalleCargos.setTbNota(tbNota);
            listaCargosNota.add(tbNotaDetalleCargos);
            if (detalleCargo.isImponible()) {
                montoImponible += detalleCargo.getMontoCargado().doubleValue();
            }
        }

        tbReciboFacturacion.setFlagAfectadoNota(Boolean.TRUE);
        tbReciboFacturacion.setIdEstadoReciboT((short) idEstadoPagoReciboT.getInt());
        tbReciboFacturacion.setTbNota(tbNota);

        tbNota.setIdTipoNota((short) idTipoNotaT.getInt());
        tbNota.setTbNotaDetalleCargosCollection(listaCargosNota);
        tbNota.setTbReciboFacturacion(tbReciboFacturacion);
        tbNota.setIgvCalculado(BigDecimal.valueOf(igv));
        tbNota.setIgvUtilizado(tbReciboFacturacion.getIgvUtilizado());
        tbNota.setTotalNota(BigDecimal.valueOf(totalNota));//
        tbNota.setMontoPendiente(BigDecimal.valueOf(montoImponible));
        tbNota.setTotalPagoUsuario(BigDecimal.valueOf(totalPagoUsuario));//Se me Pidio ke solo cambie el orden en ke se guarde esos 2 campos : total_nota,totalPagoUsuario
        // BigDecimal redondeoNotaActual = tbNota.getTotalPagoUsuario().subtract(tbNota.getMontoPendiente().add(tbNota.getIgvCalculado()));
        tbNota.setRedondeo(redondeoNotaActual);
    }

    private TbNota crearTbNotaFacturacion(Session session, TbReciboFacturacion tbReciboFacturacion, Long numSolicitud, BigDecimal montoOriginal, BigDecimal montoNuevo) {
        TbNota tbNota = new TbNota();        
        Date now = Calendar.getInstance().getTime();
        TbSuministro tbSuministro = tbReciboFacturacion.getTbSuministro();
        String serieReciboFacturacion = tbReciboFacturacion.getReccolSerie();
        boolean isReciboServiciosPublicoElectronico = Boolean.FALSE;
        isReciboServiciosPublicoElectronico = isReciboServiciosPublicoElectronico(serieReciboFacturacion);
        TbSolicitudServicio tbSolicitudServicio = (TbSolicitudServicio) session.get(TbSolicitudServicio.class, numSolicitud);
        List<TbSolicitudServiciosSolicitados> listaTbSolicitudServiciosSolicitados = (tbSolicitudServicio == null ? null : (List<TbSolicitudServiciosSolicitados>) tbSolicitudServicio.getTbSolicitudServiciosSolicitadosCollection());                                
        Integer idFormaDevolucionT = listaTbSolicitudServiciosSolicitados == null ? null : (listaTbSolicitudServiciosSolicitados.get(0).getTbServicio().getNumServicio().equals(Parametro.SERVICIO_DevolucionDePagoCheque.getInteger()) ?  Parametro.idFormaDevolucionPago_CHEQUE.getInteger():(listaTbSolicitudServiciosSolicitados.get(0).getTbServicio().getNumServicio().equals(Parametro.SERVICIO_DevolucionDePagoCompensacion.getInteger()) ? Parametro.idFormaDevolucionPago_COMPENSACION.getInteger(): null));        
        System.out.println("idFormaDevolucionT: " + idFormaDevolucionT);
        Short estadoNota = idFormaDevolucionT != null ? Parametro.IdEstadoPagoRC_EXTORNO.getShort(): Parametro.IdEstadoPagoRC_PENDIENTE.getShort();
        Short tipoNota = (montoOriginal.subtract(montoNuevo)).compareTo(BigDecimal.ZERO) == 1 ? Parametro.IdTipoNotaT_CREDITO.getShort(): Parametro.IdTipoNotaT_DEBITO.getShort();
                
        tbNota.setFechaCancelado(null);
        tbNota.setFechaRegistroPago(null);
        tbNota.setFechaEmision(now);
        tbNota.setFechaVencimiento(now);
        tbNota.setIdCliente(tbReciboFacturacion.getIdCliente());
        tbNota.setIdDistrito(tbReciboFacturacion.getIdDistrito());
        tbNota.setIdDistritoCancelado(null);
        tbNota.setIdProvincia(tbReciboFacturacion.getIdProvincia());
        tbNota.setIdProvinciaCancelado(null);
        tbNota.setIdTipoDocumentoT(tbReciboFacturacion.getIdTipoDocumentoT());
        tbNota.setIdUsuarioGeneracion(servicioUsuario.getDniUsuario());
        tbNota.setMensajeAviso("");
        tbNota.setMensajeEspecial("");
        tbNota.setMensajeDirigido("");
        tbNota.setMensajeBasico("");
        tbNota.setNombreCompletoCliente(tbReciboFacturacion.getNombreCompletoCliente());
        if(isReciboServiciosPublicoElectronico) tbNota.setNotaSerie(servicioParametros.getSerie_nota_electronica());
        else tbNota.setNotaSerie(servicioParametros.getSerie_nota());        
        tbNota.setNotaVerificacion("01");
        tbNota.setNumInscripcion(tbSuministro.getNumInscripcion());
        tbNota.setTbReciboFacturacion(tbReciboFacturacion);
        tbNota.setNumSolicitud(numSolicitud);
        tbNota.setIdEstadoNotaT(estadoNota);        
        tbNota.setDireccionCompleta(tbReciboFacturacion.getDireccionCompleta());
        tbNota.setIdTipoNota(tipoNota);
        tbNota.setIdFormaDevolucionT(idFormaDevolucionT);
        tbNota.setFlagResponsabilidadPago(Boolean.FALSE);
        return tbNota;
    }

    private TbNota crearTbNotaColateral(Session s, TbReciboColateral tbReciboColateral, Long numSolicitud, BigDecimal montoOriginal, BigDecimal montoNuevo) {
        TbNota tbNota = new TbNota();
        Date ahora = Calendar.getInstance().getTime();
        String nombreCompletoCliente = null;
        String idTipoDocumentoT = null;
        String idDocumento = null;
        String direccionCompleta = null;
        TbSolicitudServicio tbSolicitudServicioColateral = tbReciboColateral.getTbSolicitudServicio();
        String serieReciboColateral = tbReciboColateral.getReccolSerie();
        boolean isReciboServiciosPublicoElectronico = Boolean.FALSE;
        isReciboServiciosPublicoElectronico = isReciboServiciosPublicoElectronico(serieReciboColateral);
        Collection<TbSolicitudDatosComplementarios> tbSolicitudDatosComplementariosCollection = tbSolicitudServicioColateral.getTbSolicitudDatosComplementariosCollection();
        TbSolicitudServicio tbSolicitudServicioSolicitado = (TbSolicitudServicio) s.get(TbSolicitudServicio.class, numSolicitud);
        List<TbSolicitudServiciosSolicitados> listaTbSolicitudServiciosSolicitados = (tbSolicitudServicioSolicitado == null ? null : (List<TbSolicitudServiciosSolicitados>) tbSolicitudServicioSolicitado.getTbSolicitudServiciosSolicitadosCollection());                        
        Integer idFormaDevolucionT = listaTbSolicitudServiciosSolicitados == null ? null : (listaTbSolicitudServiciosSolicitados.get(0).getTbServicio().getNumServicio().equals(Parametro.SERVICIO_DevolucionDePagoCheque.getInteger()) ?  Parametro.idFormaDevolucionPago_CHEQUE.getInteger():(listaTbSolicitudServiciosSolicitados.get(0).getTbServicio().getNumServicio().equals(Parametro.SERVICIO_DevolucionDePagoCompensacion.getInteger()) ? Parametro.idFormaDevolucionPago_COMPENSACION.getInteger(): null));        
//        System.out.println("idFormaDevolucionT: " + idFormaDevolucionT);
        Short estadoNota = idFormaDevolucionT != null ? Parametro.IdEstadoPagoRC_EXTORNO.getShort(): (short) Parametro.IdEstadoPagoRC_PENDIENTE.getShort();
        Short tipoNota = (montoOriginal.subtract(montoNuevo)).compareTo(BigDecimal.ZERO) == 1 ? Parametro.IdTipoNotaT_CREDITO.getShort(): Parametro.IdTipoNotaT_DEBITO.getShort();
        
        for (TbSolicitudDatosComplementarios tsdc_temp : tbSolicitudDatosComplementariosCollection) {
            TbSolicitudDatosComplementariosPK pk = tsdc_temp.getTbSolicitudDatosComplementariosPK();
            if (Parametro.IdTipoComplementoSolicitudT_PREDIO.compare(pk.getIdTipoComplementoSolicitudT()))
                direccionCompleta = tsdc_temp.getDireccion();            
            if (Parametro.IdTipoComplementoSolicitudT_SOLICITANTE.compare(pk.getIdTipoComplementoSolicitudT())) {
                String nombre = tsdc_temp.getNombre();
                String apellidoPaterno = tsdc_temp.getApellidoPaterno();
                String apellidoMaterno = tsdc_temp.getApellidoMaterno();
                nombreCompletoCliente = Funciones.getNombreCompleto(nombre, apellidoPaterno, apellidoMaterno);
                idTipoDocumentoT = tsdc_temp.getIdTipoDocumentoT();
                idDocumento = tsdc_temp.getCodigoCliente();
            }
        }
        tbNota.setFechaEmision(ahora);
        tbNota.setFechaCancelado(null);
        tbNota.setFechaRegistroPago(null);
        tbNota.setFechaVencimiento(ahora);

        tbNota.setIdTipoDocumentoT(idTipoDocumentoT);
        tbNota.setIdCliente(idDocumento);
        tbNota.setIdDistrito(tbReciboColateral.getIdDistrito());
        tbNota.setIdDistritoCancelado(null);
        tbNota.setIdProvincia(tbReciboColateral.getIdProvincia());
        tbNota.setIdProvinciaCancelado(null);

        tbNota.setIdUsuarioGeneracion(servicioUsuario.getDniUsuario());
        tbNota.setMensajeAviso("");
        tbNota.setMensajeEspecial("");
        tbNota.setMensajeDirigido("");
        tbNota.setMensajeBasico("");
        tbNota.setNombreCompletoCliente(nombreCompletoCliente);
        if(isReciboServiciosPublicoElectronico){
            tbNota.setNotaSerie(servicioParametros.getSerie_nota_electronica());
        }else{
            tbNota.setNotaSerie(servicioParametros.getSerie_nota());
        }
        tbNota.setNotaVerificacion("01");
        tbNota.setTbReciboColateral(tbReciboColateral);
        tbNota.setNumSolicitud(numSolicitud);
        tbNota.setIdEstadoNotaT(estadoNota);
        tbNota.setDireccionCompleta(direccionCompleta);
        tbNota.setIdAreaSiguienteT(tbReciboColateral.getIdAreaSiguienteT());
        if (tbReciboColateral.getNumInscripcion() != null) {
            TbSuministro suministro = (TbSuministro) s.createCriteria(TbSuministro.class).add(Restrictions.eq("numInscripcion", tbReciboColateral.getNumInscripcion())).uniqueResult();
            tbNota.setNumInscripcion(suministro.getNumInscripcion());
            tbNota.setIdProvincia(suministro.getIdProvincia());
            tbNota.setIdDistrito(suministro.getIdDistrito());
        } else  tbNota.setNumInscripcion(Long.valueOf(0));
        tbNota.setIdTipoNota(tipoNota);
        tbNota.setIdFormaDevolucionT(idFormaDevolucionT);
        return tbNota;
    }
    private boolean isReciboServiciosPublicoElectronico(String serieRecibo){
        boolean isReciboServiciosPublicoElectronico = Boolean.FALSE;
        if(serieRecibo.indexOf("S")== 0){
            isReciboServiciosPublicoElectronico = Boolean.TRUE;
        }
        return isReciboServiciosPublicoElectronico;
    }
    private void evaluarReciboFacturacionNota(TbReciboFacturacion tbReciboFacturacion) throws ExceptionComercial {
        if (tbReciboFacturacion == null) throw new ExceptionComercial("RECIBO DE FACTURACI&Oacute;N NO ENCONTRADO");       
        if (tbReciboFacturacion.getFlagJudicial()) throw new ExceptionComercial("RECIBO DE FACTURACIÓN SE ENCUENTRA EN JUICIO");        
        if (tbReciboFacturacion.getFlagSaneado()) throw new ExceptionComercial("RECIBO DE FACTURACIÓN SE ENCUENTRA SANEADO");                
        if (tbReciboFacturacion.getTbNota() != null) throw new ExceptionComercial("RECIBO DE FACTURACIÓN YA TIENE NOTA GENERADA");
        short idEstadoReciboT = tbReciboFacturacion.getIdEstadoReciboT();
        Parametro estadoPagoReciboFacturacion = Parametro.getEstadoPagoRF(idEstadoReciboT);
        if (!estadoPagoReciboFacturacion.equals(Parametro.IdEstadoPagoRF_PENDIENTE) && !estadoPagoReciboFacturacion.equals(Parametro.IdEstadoPagoRF_CANCELADO)) throw new ExceptionComercial("NO PERMITIDO LA REFACTURACIÓN DE RECIBOS DE PENSIONES EN ESTADO \"" + estadoPagoReciboFacturacion.getDescripcion() + "\". ");        
    }

    private void evaluarReciboFacturacionNegociacion(TbReciboFacturacion tbReciboFacturacion) throws ExceptionComercial {
        if (tbReciboFacturacion == null) throw new ExceptionComercial("RECIBO DE FACTURACI&Oacute;N NO ENCONTRADO");        
    }

    private void evaluarReciboColateralNota(TbReciboColateral tbReciboColateral, Boolean esSolicitudDevolucion) throws ExceptionComercial {
        if (tbReciboColateral == null) throw new ExceptionComercial("RECIBO COLATERAL NO ENCONTRADO");
        if ((esSolicitudDevolucion == null || !esSolicitudDevolucion) && tbReciboColateral.getNumInscripcion() == null) throw new ExceptionComercial("EL RECIBO COLATERAL NO PERTENECE A NING&Uacute;N SUMINISTRO");
        if (tbReciboColateral.getTbNota() != null) throw new ExceptionComercial("RECIBO COLATERAL YA TIENE NOTA GENERADA");        
        short idEstadoReciboT = (short) tbReciboColateral.getIdEstadoReciboT();
        Parametro estadoPagoRC = Parametro.getEstadoPagoRC(idEstadoReciboT);
        if (!estadoPagoRC.equals(Parametro.IdEstadoPagoRC_PENDIENTE) && !estadoPagoRC.equals(Parametro.IdEstadoPagoRC_CANCELADO)) throw new ExceptionComercial("NO PERMITIDO LA REFACTURACIÓN DE RECIBOS COLATERALES EN ESTADO \"" + estadoPagoRC.getDescripcion() + "\". ");                        
        TbSolicitudServicio tbSolicitudServicio = tbReciboColateral.getTbSolicitudServicio();
        if (tbSolicitudServicio == null) throw new ExceptionComercial("NO EXISTE SOLICITUD DE SERVICIO DE RECIBO COLATERAL");        
    }

    @Override
    public TbNota emitirNotaFacturacion(String serieRecibo, String codigoRecibo, String verificacionRecibo, List<DetalleServConc> listaDetalleServConcs, Long numSolicitud, BigDecimal montoOriginal, BigDecimal montoNuevo) throws ExceptionComercial, Exception {
        Session sesion = null;
        TbReciboFacturacion tbReciboFacturacion;        
        TbNota tbNota = null;
        try {
            sesion = Sesion.getSesionComercial();
            tbReciboFacturacion = administrarReciboDAOLocal.buscarReciboFacturacion(sesion, serieRecibo, codigoRecibo, verificacionRecibo);
            evaluarReciboFacturacionNota(tbReciboFacturacion);
            tbNota = crearTbNotaFacturacion(sesion, tbReciboFacturacion, numSolicitud, montoOriginal, montoNuevo);            
            crearCargosNotaReciboFacturacion(sesion, tbReciboFacturacion, tbNota, listaDetalleServConcs);
            Collection<TbNotaDetalleCargos> tbNotaDetalleCargosCollection = tbNota.getTbNotaDetalleCargosCollection();
            administrarReciboDAOLocal.registrarNota_ReciboFacturacion(sesion, tbReciboFacturacion, tbNota, tbNotaDetalleCargosCollection);                        
        } finally {
            Sesion.cerrarSession(sesion);
        }
        return tbNota;
    }

    @Override
    public TbNota emitirNotaColateral(String serie, String codigo, String verificacion, List<DetalleServConc> listaDetalleServConcs, Long numSolicitud, BigDecimal montoOriginal, BigDecimal montoNuevo) throws ExceptionComercial, Exception {
        Session sesion = null;
        TbReciboColateral tbReciboColateral;        
        TbNota tbNota = null;
        try {

            sesion = Sesion.getSesionComercial();
            tbReciboColateral = administrarPagosLocal.buscarReciboColateral(sesion, serie, codigo, verificacion);
            evaluarReciboColateralNota(tbReciboColateral, null);            
            tbNota = crearTbNotaColateral(sesion, tbReciboColateral, numSolicitud, montoOriginal, montoNuevo);            
            crearCargosNotaReciboColateral(sesion, tbReciboColateral, tbNota, listaDetalleServConcs);
            Collection<TbNotaDetalleCargos> tbNotaDetalleCargosCollection = tbNota.getTbNotaDetalleCargosCollection();
            administrarReciboDAOLocal.registrarNota_ReciboColateral(sesion, tbReciboColateral, tbNota, tbNotaDetalleCargosCollection);            
        } finally {
            Sesion.cerrarSession(sesion);
        }
        return tbNota;
    }

    /**
     *
     * @param s Session de Hibernate
     * @param tbReciboColateral Datos del Recibo de Colateral que origina la
     * nota
     * @param tbNota Recibe la instancia de Nota que se creará en la BD
     * @param cargosNota Recibe la lista de los cargos que llegan desde la vista
     * @throws ExceptionComercial
     * @throws RuntimeException
     */
    private void crearCargosNotaReciboColateral(Session s, TbReciboColateral tbReciboColateral, TbNota tbNota, List<DetalleServConc> cargosNota) throws ExceptionComercial, RuntimeException {
        List<TbNotaDetalleCargos> tbNotaDetalleCargos = new ArrayList<TbNotaDetalleCargos>();        
        BigDecimal montoImponibleNota = BigDecimal.ZERO;
        BigDecimal montoIgvNota;
        BigDecimal montoNoImponibleNota = BigDecimal.ZERO;
        BigDecimal montoRedondeoNota;
        BigDecimal montoTotalNota;
        TbSolicitudServicio tbSolicitudServicio = tbReciboColateral.getTbSolicitudServicio();
        TbConceptos tbConcepto;
        Parametro idConceptoT;
        BigDecimal montoOriginal = BigDecimal.ZERO;
        String conceptoCargo;
        List<DetalleServConc> serviciosCol = consultaMACDAOLocal.buscarDetalleServSol(s, tbSolicitudServicio.getNumSolicitud());
        BigDecimal precio;
        BigDecimal montoTotalReciboColateral = tbReciboColateral.getTotalPendiente();
        boolean cargoModificado = false, imponible;
        boolean esMontoTotalConRedondeoAnterior = Funciones.esMontoTotalConRedondeoAnterior(montoTotalReciboColateral);
         
        Parametro idTipoNotaT = Parametro.getTipoNota(tbNota.getIdTipoNota());
        //Parametro momentoNota = idTipoNotaT.equals(Parametro.IdTipoNotaT_DEBITO) ? Parametro.idMomento_ND_ASIENTOS_CONTABLES: (idTipoNotaT.equals(Parametro.IdTipoNotaT_CREDITO) ? Parametro.idMomento_NC_ASIENTOS_CONTABLES : null);
        Parametro idEstadoPagoReciboT = idTipoNotaT.equals(Parametro.IdTipoNotaT_DEBITO) ? Parametro.IdEstadoPagoRF_EN_NOTA_DEBITO: (idTipoNotaT.equals(Parametro.IdTipoNotaT_CREDITO) ? Parametro.IdEstadoPagoRF_EN_NOTA_CREDITO : null);
        
        for (DetalleServConc cargoNota : cargosNota) {
            tbConcepto = null; imponible = false;
            /*En esta primera verificacion el IGV y el REDONDEO se dejan pasar porque son necesarios como cargos*/
            if (cargoNota.getIdConcepto() != Parametro.IdConcepto_TOTAL.getInt() && cargoNota.getIdConcepto() != Parametro.IdConcepto_DIFERENCIA.getInt()) {
//                verlog.info("Concepto "+cargoNota.getIdConcepto());
                DetalleServConc cargoRecibo = buscarServicioColateral(cargoNota.getIdConcepto(), serviciosCol, cargoNota.getNumServicio());
                if (cargoRecibo != null) {
                    precio = new BigDecimal(cargoRecibo.getMonto().toString());
//                    verlog.info("cargoNota.getIdConcepto(): "+cargoNota.getIdConcepto()+", cargoNota.getNumServicio(): "+cargoNota.getNumServicio()+", cargoNota.getMonto(): "+cargoNota.getMonto()+", "+precio);
                    cargoModificado = (precio.subtract(BigDecimal.valueOf(cargoNota.getMonto())).compareTo(BigDecimal.ZERO) != 0);
                    cargoModificado = cargoModificado || (cargoNota.getIdConcepto() == Parametro.IdConcepto_REDONDEO.getInt()); //El redondeo es obligatorio                    
                    montoOriginal = precio;
                    conceptoCargo = cargoRecibo.getDescripcionServicio();
                    imponible = cargoRecibo.isImponible();                    
                } else {
                    idConceptoT = Parametro.getTipoConceptoCabeceraColateral(cargoNota.getIdConcepto().toString());
                    switch (idConceptoT) {
                        case IdConcepto_IGV:
                            cargoModificado = Boolean.TRUE;
                            tbConcepto = (TbConceptos) s.get(TbConceptos.class, (long) idConceptoT.getInt());
                            montoOriginal = tbReciboColateral.getIgvCalculado();
                            imponible = false;
                            break;
                        case IdConcepto_REDONDEO:
                            cargoModificado = Boolean.TRUE;
                            tbConcepto = (TbConceptos) s.get(TbConceptos.class, (long) idConceptoT.getInt());
                            montoOriginal = tbReciboColateral.getRedondeo();
                            imponible = false;
                            break;
                        default:
                            break;
                    }
                    conceptoCargo = idConceptoT.getDescripcion();
                }
                if (cargoModificado) {
                    tbConcepto = tbConcepto != null ? tbConcepto : new TbConceptos(cargoNota.getIdConcepto().longValue(), cargoNota.getDescripcionConcepto());
                    TbNotaDetalleCargos cargo = new TbNotaDetalleCargos();
                    cargo.setMontoOriginal(montoOriginal);
                    cargo.setMontoCargado(BigDecimal.valueOf(cargoNota.getMonto()));
                    cargo.setMontoNota(montoOriginal.subtract(cargo.getMontoCargado()));
                    cargo.setImponible(imponible);
                    cargo.setConceptoCargo(conceptoCargo.length() > 50 ? conceptoCargo.substring(0, 50) : conceptoCargo);
                    cargo.setTbConceptos(tbConcepto);
                    cargo.setTbNota(tbNota);
                    /*Aca se filtra el IGV y el REDONDEO para que no afecten el total de la Nota*/
                    if (cargoNota.getIdConcepto() != Parametro.IdConcepto_IGV.getInt() && cargoNota.getIdConcepto() != Parametro.IdConcepto_REDONDEO.getInt())
                        if (cargo.getImponible()) montoImponibleNota = montoImponibleNota.add(cargo.getMontoNota().abs());
                        else montoNoImponibleNota = montoNoImponibleNota.add(cargo.getMontoNota().abs());
                    cargo.setMontoNota(cargo.getMontoNota().abs());
                    tbNotaDetalleCargos.add(cargo);
                }
            }
        }
        montoIgvNota = Funciones.redondeaDecimales(montoImponibleNota.multiply(new BigDecimal(tbReciboColateral.getIgvUtilizado())), 2);
        montoTotalNota = montoImponibleNota.add(montoNoImponibleNota).add(montoIgvNota);
        if(esMontoTotalConRedondeoAnterior) montoRedondeoNota = Funciones.redondeaMontoCircularAnterior(montoTotalNota).subtract(montoTotalNota).setScale(2, RoundingMode.HALF_UP);
        else montoRedondeoNota = Funciones.redondeaMonto(montoTotalNota).subtract(montoTotalNota).setScale(2, RoundingMode.HALF_UP);                
        montoTotalNota = Funciones.redondeaDecimales(montoTotalNota.add(montoRedondeoNota), 2);
        for (TbNotaDetalleCargos buscaTotales : tbNotaDetalleCargos) 
            if (buscaTotales.getTbConceptos().getIdConcepto() == Parametro.IdConcepto_REDONDEO.getInt()) buscaTotales.setMontoNota(montoRedondeoNota);
            else if (buscaTotales.getTbConceptos().getIdConcepto() == Parametro.IdConcepto_IGV.getInt()) buscaTotales.setMontoNota(montoIgvNota);            
        
//        verlog.info("MontoTotal Imponible: " + montoImponibleNota + " / MontoTotal IGV: " + montoIgvNota +  " / MontoTotal No Imponible: " + montoNoImponibleNota + "/ MontoTotal montoTotalNota: " + montoTotalNota + "/ MontoTotal montoRedondeoNota: " + montoRedondeoNota);                
        tbReciboColateral.setFlagAfectadoNota(Boolean.TRUE);
        tbReciboColateral.setIdEstadoReciboT(Parametro.IdEstadoPagoRC_CANCELADO.getLong() == tbReciboColateral.getIdEstadoReciboT() ? tbReciboColateral.getIdEstadoReciboT() : idEstadoPagoReciboT.getLong());            
        tbNota.setIdTipoNota((short) idTipoNotaT.getInt());
        tbNota.setTbNotaDetalleCargosCollection(tbNotaDetalleCargos);
        tbNota.setTbReciboColateral(tbReciboColateral);
        tbNota.setIgvCalculado(montoIgvNota);
        tbNota.setIgvUtilizado(tbReciboColateral.getIgvUtilizado());
        tbNota.setTotalNota(montoTotalNota);
        tbNota.setMontoPendiente(montoImponibleNota);
        tbNota.setTotalPagoUsuario(montoTotalNota);
        tbNota.setRedondeo(montoRedondeoNota);                    
    }
    
    public DetalleServConc buscarServicioColateral(int idConcepto, List<DetalleServConc> serviciosCol, int numServicio){
        for (DetalleServConc serv:serviciosCol){
            if (serv.getIdConcepto() == idConcepto && serv.getNumServicio()== numServicio) return serv;
        }
        return null;
    }

    private void asignarDetalleNota_ReciboColateral(TbNota tbNota, TbReciboColateral tbReciboColateral, List<DetalleServConc> listaDetalleServConcs) throws ExceptionComercial {
        Double igv = null;
        Double totalNota = null;
        Double diferencia = null;
        double montoImponible = 0;
        double totalPagoUsuario = 0;
        BigDecimal redondeoBigDecimal = BigDecimal.ZERO;
        Parametro idTipoNotaT;
        Parametro idEstadoPagoReciboT;

        for (DetalleServConc detalle : listaDetalleServConcs) {
            if (Parametro.IdConcepto_IGV.compare("" + detalle.getIdConcepto())) {
                igv = detalle.getMonto();
            } else if (Parametro.IdConcepto_REDONDEO.compare("" + detalle.getIdConcepto())) {
                redondeoBigDecimal = new BigDecimal(detalle.getMonto());
                if (redondeoBigDecimal.compareTo(BigDecimal.ZERO) != 0) {
                    redondeoBigDecimal = redondeoBigDecimal.negate();
                }
            } else if (Parametro.IdConcepto_TOTAL.compare("" + detalle.getIdConcepto())) {
                totalPagoUsuario = detalle.getMonto();
                listaDetalleServConcs.remove(detalle);
            } else if (Parametro.IdConcepto_DIFERENCIA.compare("" + detalle.getIdConcepto())) {
                diferencia = detalle.getMonto();
                listaDetalleServConcs.remove(detalle);
            }
        }
        totalNota = totalPagoUsuario - tbReciboColateral.getTotalPendiente().doubleValue();
        verlog.debug("totalPagoUsuario: " + totalPagoUsuario);
        verlog.debug("totalNota: " + totalNota);
        verlog.debug("diferencia: " + diferencia);
        if (totalNota > 0) {
            idTipoNotaT = Parametro.IdTipoNotaT_DEBITO;
            idEstadoPagoReciboT = Parametro.IdEstadoPagoRF_EN_NOTA_DEBITO;
        } else if (totalNota == 0) {
            throw new ExceptionComercial("NO SE PUEDE GENERAR NOTA, NO HAY CAMBIOS EN MONTOS");
        } else {
            idTipoNotaT = Parametro.IdTipoNotaT_CREDITO;
            idEstadoPagoReciboT = Parametro.IdEstadoPagoRF_EN_NOTA_CREDITO;
        }
        totalNota = Math.abs(totalNota);
        List<TbNotaDetalleCargos> listaCargosNota = getNotaDetalleCargos_ReciboColateral(tbNota, tbReciboColateral, listaDetalleServConcs);
        for (TbNotaDetalleCargos tbNotaDetalleCargos : listaCargosNota) {
            if (tbNotaDetalleCargos.getImponible()) {
                montoImponible += tbNotaDetalleCargos.getMontoCargado().doubleValue();
            }
        }
        tbReciboColateral.setFlagAfectadoNota(true);
        tbReciboColateral.setIdEstadoReciboT(idEstadoPagoReciboT.getInt());

        tbNota.setIdTipoNota((short) idTipoNotaT.getInt());
        tbNota.setTbNotaDetalleCargosCollection(listaCargosNota);
        tbNota.setTbReciboColateral(tbReciboColateral);
        tbNota.setIgvCalculado(BigDecimal.valueOf(igv));
        tbNota.setIgvUtilizado(tbReciboColateral.getIgvUtilizado());
        tbNota.setTotalNota(BigDecimal.valueOf(totalNota));
        tbNota.setTotalPagoUsuario(BigDecimal.valueOf(totalPagoUsuario));
        tbNota.setRedondeo(redondeoBigDecimal);
        tbNota.setMontoPendiente(BigDecimal.valueOf(montoImponible));
    }

    private List<TbNotaDetalleCargos> getNotaDetalleCargos_ReciboColateral(TbNota tbNota, TbReciboColateral tbReciboColateral, List<DetalleServConc> listaDetalleServConcs) {
        Double igv = null;
        Double redondeo = null;
        for (DetalleServConc detalle : listaDetalleServConcs) {
            if (Parametro.IdConcepto_IGV.compare("" + detalle.getIdConcepto())) {
                igv = detalle.getMonto();
            } else if (Parametro.IdConcepto_REDONDEO.compare("" + detalle.getIdConcepto())) {
                redondeo = detalle.getMonto();
            }
        }

        TbSolicitudServicio tbSolicitudServicio = tbReciboColateral.getTbSolicitudServicio();
        Collection<TbSolicitudServiciosSolicitados> tbSolicitudServiciosSolicitadosCollection = tbSolicitudServicio.getTbSolicitudServiciosSolicitadosCollection();
        List<DetalleCargo> listaCargosRecibo = new ArrayList<DetalleCargo>();
        bd:
        for (TbSolicitudServiciosSolicitados tbSolicitudServiciosSolicitados : tbSolicitudServiciosSolicitadosCollection) {
            TbServicio tbServicio = tbSolicitudServiciosSolicitados.getTbServicio();
            verlog.debug("srv " + tbServicio);
            cliente:
            for (DetalleServConc detalle : listaDetalleServConcs) {
                verlog.debug("\t" + detalle.getNumServicio());
                if (tbServicio.getNumServicio().intValue() == detalle.getNumServicio().intValue()) {
                    TbConceptos tbConceptos = tbServicio.getTbConceptos();
                    verlog.debug("\t\t" + detalle.getNumServicio() + "=" + tbServicio.getNumServicio());
                    DetalleCargo tmp = new DetalleCargo();
                    BigDecimal montoOriginal = (tbSolicitudServiciosSolicitados.getPrecio().multiply(BigDecimal.valueOf(tbSolicitudServiciosSolicitados.getCantidad()))).setScale(2, RoundingMode.HALF_EVEN);
                    tmp.setMontoCargado(BigDecimal.valueOf(detalle.getMonto()));
                    tmp.setMontoOriginal(montoOriginal);
                    tmp.setDescripcionConcepto(tbConceptos.getDescripcion());
                    tmp.setTbConceptos(tbConceptos);
                    tmp.setIdCorrRecibo(tbReciboColateral.getIdCorrReccol());
                    tmp.setImponible(true);
                    listaCargosRecibo.add(tmp);
                    listaDetalleServConcs.remove(detalle);
                    continue bd;
                }
            }
        }

        Parametro p_redondeo = Parametro.IdConcepto_REDONDEO;
        agregarAListaCargoRecibo_ConceptoRED_IGV_(listaCargosRecibo, tbReciboColateral, p_redondeo, redondeo, tbReciboColateral.getRedondeo());
        Parametro p_igv = Parametro.IdConcepto_IGV;
        agregarAListaCargoRecibo_ConceptoRED_IGV_(listaCargosRecibo, tbReciboColateral, p_igv, igv, tbReciboColateral.getIgvCalculado());

        List<TbNotaDetalleCargos> listaCargosNota = new ArrayList<TbNotaDetalleCargos>();
        for (DetalleCargo dc : listaCargosRecibo) {
            verlog.debug(dc.getDescripcionConcepto());
            verlog.debug("original " + dc.getMontoOriginal());
            verlog.debug("nuevo " + dc.getMontoCargado().toString());

            TbNotaDetalleCargos tbNotaDetalleCargos = new TbNotaDetalleCargos();
            if (dc.getTbConceptos().getIdConcepto() == Parametro.IdConcepto_REDONDEO.getInt()) {
                tbNotaDetalleCargos.setMontoCargado(dc.getMontoCargado().negate());
            } else {
                tbNotaDetalleCargos.setMontoCargado(dc.getMontoCargado());
            }
            tbNotaDetalleCargos.setMontoOriginal(dc.getMontoOriginal());
            tbNotaDetalleCargos.setImponible(dc.isImponible());
            tbNotaDetalleCargos.setConceptoCargo(dc.getDescripcionConcepto());
            tbNotaDetalleCargos.setTbConceptos(dc.getTbConceptos());
            tbNotaDetalleCargos.setTbNota(tbNota);
            listaCargosNota.add(tbNotaDetalleCargos);
        }

        return listaCargosNota;
    }

    private class DetalleCargo {

        private BigDecimal montoCargado;
        private BigDecimal montoOriginal;
        private BigDecimal montoNota;
        private String descripcionConcepto;
        private TbConceptos tbConceptos;
        private Long idCorrRecibo;
        private Integer numCuota;
        private Integer totalCuotas;
        private Long idCorrConvenios;
        private boolean imponible;

        public String getDescripcionConcepto() {
            return descripcionConcepto;
        }

        public void setDescripcionConcepto(String descripcionConcepto) {
            this.descripcionConcepto = descripcionConcepto;
        }

        public Long getIdCorrRecibo() {
            return idCorrRecibo;
        }

        public void setIdCorrRecibo(Long idCorrRecibo) {
            this.idCorrRecibo = idCorrRecibo;
        }

        public boolean isImponible() {
            return imponible;
        }

        public void setImponible(boolean imponible) {
            this.imponible = imponible;
        }

        public BigDecimal getMontoCargado() {
            return montoCargado;
        }

        public void setMontoCargado(BigDecimal montoCargado) {
            this.montoCargado = montoCargado;
        }

        public BigDecimal getMontoOriginal() {
            return montoOriginal;
        }

        public void setMontoOriginal(BigDecimal montoOriginal) {
            this.montoOriginal = montoOriginal;
        }

        public TbConceptos getTbConceptos() {
            return tbConceptos;
        }

        public void setTbConceptos(TbConceptos tbConceptos) {
            this.tbConceptos = tbConceptos;
        }

        public Integer getNumCuota() {
            return numCuota;
        }

        public void setNumCuota(Integer numCuota) {
            this.numCuota = numCuota;
        }

        public Long getIdCorrConvenios() {
            return idCorrConvenios;
        }

        public void setIdCorrConvenios(Long idCorrConvenios) {
            this.idCorrConvenios = idCorrConvenios;
        }

        public Integer getTotalCuotas() {
            return totalCuotas;
        }

        public void setTotalCuotas(Integer totalCuotas) {
            this.totalCuotas = totalCuotas;
        }

        public void setMontoNota(BigDecimal montoNota) {
            this.montoNota = montoNota;
        }

        public BigDecimal getMontoNota() {
            return montoNota;
        }
    }

    private void agregarAListaCargoRecibo_ConceptoRED_IGV_(List<DetalleCargo> listaCargosRecibo, TbReciboColateral tbReciboColateral, Parametro p_concepto, Double nuevoMonto, BigDecimal montoOriginal) throws ExceptionComercial {
        if (nuevoMonto != null) {
            TbConceptos concepto = new TbConceptos(Long.valueOf(p_concepto.getInt()).longValue());
            DetalleCargo dc = new DetalleCargo();
            dc.setMontoCargado(BigDecimal.valueOf(nuevoMonto.doubleValue()));
            dc.setDescripcionConcepto(p_concepto.getDescripcion());
            dc.setTbConceptos(concepto);
            dc.setIdCorrRecibo(tbReciboColateral.getIdCorrReccol());
            dc.setImponible(false);
            dc.setMontoOriginal(montoOriginal);
            listaCargosRecibo.add(dc);
        } else {
            throw new ExceptionComercial("NO SE HA ENVIADO " + p_concepto.getDescripcion());
        }
    }
    
    @Override
    public NotaCobranza buscarNotaCobranzaParaDevolucion(String serie, String codigo, String verificacion, Long numSolicitud) throws ExceptionComercial, RuntimeException {
        NotaCobranza notaCobranza = null;
        Session s = null;
        try {
            s = Sesion.getSesionComercial();
            TbNotaCobranza tbNotaCobranza = administrarPagosLocal.buscarNotaCobranza(s, serie, codigo, verificacion);            
            evaluarNotaCobranzaParaDevolucion(s, tbNotaCobranza, numSolicitud);
            notaCobranza = getNotaCobranza(s, tbNotaCobranza);
            notaCobranza.setMensaje("NOTA DE COBRANZA ENCONTRADA");
        } catch (RuntimeException ex) {
            notaCobranza = null;
            throw ex;
        } finally {
            Sesion.cerrarSession(s);
        }
        return notaCobranza;
    }

    private void evaluarNotaCobranzaParaDevolucion(Session s, TbNotaCobranza tbNotaCobranza, Long numSolicitud) throws ExceptionComercial {
        if (tbNotaCobranza == null) throw new ExceptionComercial("NOTA DE COBRANZA NO ENCONTRADA");
        if (tbNotaCobranza.getNumInscripcion() == null) throw new ExceptionComercial("LA NOTA DE COBRANZA NO PERTENECE A NING&Uacute;N SUMINISTRO");
        TbSolicitudServicio tbSolicitudServicio = (TbSolicitudServicio) s.get(TbSolicitudServicio.class, numSolicitud);
        if (!tbNotaCobranza.getNumInscripcion().equals(tbSolicitudServicio.getTbSuministro().getNumInscripcion())) throw new ExceptionComercial("LA NOTA DE COBRANZA TIENE UN NUMERO DE SUMINISTRO ("+ tbNotaCobranza.getNumInscripcion() +") DIFERENTE AL DE LA SOLICITUD (" + tbSolicitudServicio.getTbSuministro().getNumInscripcion() + ")");
        short idEstadoNotaCobranza = (short) tbNotaCobranza.getIdEstadoReciboT();
        if (idEstadoNotaCobranza == Parametro.IdEstadoNotaCobranza_EXTORNO.getShort()) throw new ExceptionComercial("YA SE GENERÓ DEVOLUCIÓN PARA LA NOTA DE COBRANZA CONSULTADA");        
        Parametro estadoNotaCobranza = Parametro.getEstadoPagoNOTACOBRANZA(idEstadoNotaCobranza);        
        if (!estadoNotaCobranza.equals(Parametro.IdEstadoNotaCobranza_PENDIENTE)) throw new ExceptionComercial("NO PERMITIDO LA DEVOLUCION PARA NOTAS DE COBRANZA EN ESTADO \"" + estadoNotaCobranza.getDescripcion() + "\", ");
        Parametro tipoOrigenNotaCobranza = Parametro.getTipoOrigenNotaCobranza(tbNotaCobranza.getIdTipoOrigenNotaCobranzaT());        
        if (!tipoOrigenNotaCobranza.equals(Parametro.IdTipoOrigenNotaCobranza_PAGO_ANTICIPO)) throw new ExceptionComercial("LA NOTA DE COBRANZA ES DE TIPO \"" + tipoOrigenNotaCobranza.getDescripcion() + "\", DEBE SER DE TIPO \"PAGO ANTICIPADO\"");
    } 
    
    private NotaCobranza getNotaCobranza(Session s, TbNotaCobranza tbNotaCobranza) {
        NotaCobranza notaCobranza = new NotaCobranza();        
        notaCobranza.setNcobCodigo(tbNotaCobranza.getNcobCodigo());
        notaCobranza.setNcobSerie(tbNotaCobranza.getNcobSerie());
        notaCobranza.setNcobVerificacion(tbNotaCobranza.getNcobVerificacion());
        notaCobranza.setIdCorrNcob(tbNotaCobranza.getIdCorrNcob());        
        notaCobranza.setFechaEmisionNC(Fecha.cambiarFormatoInmediato(tbNotaCobranza.getFechaEmision(), Fecha.DATE_FORMAT_DEFAULT));        
        notaCobranza.setTotalPendiente(tbNotaCobranza.getTotalPendiente());        
        notaCobranza.setRedondeo(tbNotaCobranza.getRedondeo());                
        notaCobranza.setNumInscripcion(tbNotaCobranza.getNumInscripcion());       
        notaCobranza.setIdTipoDocumentoT(tbNotaCobranza.getIdTipoDocumentoT());
        notaCobranza.setIdCliente(tbNotaCobranza.getIdCliente());
        notaCobranza.setDireccionCompleta(tbNotaCobranza.getDireccionCompleta());
        notaCobranza.setNombreCompletoCliente(tbNotaCobranza.getNombreCompletoCliente());
        return notaCobranza;
    }
}
