/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package mac.business;

import java.math.BigDecimal;
import java.math.BigInteger;
import java.math.RoundingMode;
import java.text.ParseException;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Collection;
import java.util.Collections;
import java.util.Comparator;
import java.util.Date;
import java.util.GregorianCalendar;
import java.util.List;

import org.hibernate.HibernateException;
import org.hibernate.Session;
import org.hibernate.Transaction;
import org.hibernate.query.Query;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetails;

import catastro.business.BussinessSuministroLocal;
import catastro.dao.AdministrarSuministroDAOLocal;
import comercial.dao.entity.TbCategoriaFacadeLocal;
import comercial.dao.entity.TbCompraValesFacadeLocal;
import comercial.dao.entity.TbDistritoAmbitoTarifarioFacadeLocal;
import comercial.dao.entity.TbPeriodoFacadeLocal;
import comercial.dao.entity.TbPozoFacadeLocal;
import comercial.dao.entity.TbValeDestinoFacadeLocal;
import comercial.dao.entity.TbValeFacadeLocal;
import comercial.dao.entity.TbValeGuiaRemisionFacadeLocal;
import comercial.entity.TbAmbitoTarifario;
import comercial.entity.TbAmbitoTarifarioCategoria;
import comercial.entity.TbAmbitoTarifarioTarifa;
import comercial.entity.TbCargosSuministro;
import comercial.entity.TbCategoria;
import comercial.entity.TbCliente;
import comercial.entity.TbClienteDireccion;
import comercial.entity.TbCompraVales;
import comercial.entity.TbConceptos;
import comercial.entity.TbDistrito;
import comercial.entity.TbDistritoAmbitoTarifario;
import comercial.entity.TbDistritoPK;
import comercial.entity.TbPeriodo;
import comercial.entity.TbPozo;
import comercial.entity.TbReciboColateral;
import comercial.entity.TbSeguimientoSolicitudServicio;
import comercial.entity.TbServicio;
import comercial.entity.TbSolicitudDatosComplementarios;
import comercial.entity.TbSolicitudServicio;
import comercial.entity.TbSolicitudServiciosSolicitados;
import comercial.entity.TbSolicitudServiciosSolicitadosPK;
import comercial.entity.TbSuministro;
import comercial.entity.TbUnidadUso;
import comercial.entity.TbVale;
import comercial.entity.TbValeDestino;
import comercial.entity.TbValeGuiaRemision;
import comercial.entity.TbVia;
import comercial.entity.TbZona;
import comercial.helper.Parametro;
import comercial.helper.Sesion;
import exceptions.ExceptionAdministrarSolicitudes;
import exceptions.ExceptionComercial;
import helper.Fecha;
import helper.Funciones;
import helper.ImporteDetalle;
import helper.ImporteIGVMontoTotal;
import helper.Utiles_Convert_Entidad_TO;
import mac.dao.AdministrarSolicitudesDAOLocal;
import mac.dao.ValeMACDAOLocal;
import mac.recurso.InfoSolicitudEmisionVales;
import mac.recurso.InfoSuministroVentaAgua;
import mac.recurso.InfoValeDespacho;
import mac.recurso.ObjetoRegistrarEmisionVales;
import mac.recurso.ObjetoRegistrarSolicitudServicio;
import mac.recurso.ObjetoRegistrarSolicitudVentaAgua;
import pojo.RecuperoMasivoVentaAgua;
import pojo.RecuperoVentaAgua;
import pojo.TableBeanBinding_ClienteDireccion;
import pojo.TableBeanBinding_RecuperosPendientes;
import seguridad.servicios.ServicioUsuario;
import servicio.ServicioFiltroListas;
import servicio.ServicioListas;
import servicio.ServicioParametros;
import sisgeco.seguridad.entity.TbUsuario;
import sisgeco.seguridad.entity.TbUsuarioZonal;
import to.TO_ChoferCisterna;
import to.TO_CisternaPlacas;
import to.TO_Cliente;
import to.TO_DatosDespachoAgua;
import to.TO_Direccion;
import to.TO_ObjetoTipo;
import to.TO_ValeGuiaRemision;

/**
 *
 * @author pjatoche
 */
public class VentaAguaBusiness implements VentaAguaBusinessLocal {

    @Autowired
    private ServicioParametros servicioParametros;
    @Autowired
    private ServicioUsuario servicioUsuario;
    @Autowired
    private ServicioListas servicioListas;
    @Autowired
    private BussinessSuministroLocal bussinessSuministroLocal;
    @Autowired
    private AdministrarSuministroDAOLocal administrarSuministroDaoLocal;
    @Autowired
    private TbDistritoAmbitoTarifarioFacadeLocal tbDistritoAmbitoTarifarioFacadeLocal;
    @Autowired
    private TbCategoriaFacadeLocal tbCategoriaFacadeLocal;
    @Autowired
    private TbCompraValesFacadeLocal tbCompraValesFacadeLocal;
    @Autowired
    private TbPozoFacadeLocal tbPozoFacadeLocal;
    @Autowired
    private TbValeFacadeLocal tbValeFacadeLocal;
    @Autowired
    private TbValeDestinoFacadeLocal tbValeDestinoFacadeLocal;
    @Autowired
    private TbValeGuiaRemisionFacadeLocal tbValeGuiaRemisionFacadeLocal;
    @Autowired
    private ServicioFiltroListas servicioFiltroListas;
    @Autowired
    private BussinessSolicitudes bussinessSolicitudes;
    @Autowired
    private AdministrarSolicitudesDAOLocal administrarSolicitudesDAOLocal;
    @Autowired
    private TbPeriodoFacadeLocal tbPeriodoFacadeLocal;
    @Autowired
    private ValeMACDAOLocal valeMACDAOLocal;
    private static Logger verlog = LoggerFactory.getLogger(VentaAguaBusiness.class);

    @Override
    public List<RecuperoVentaAgua> buscarDataCompraVentaAguaRecuperoXSuministro(long numSuministro) throws Exception {
        List<RecuperoVentaAgua> listaRecuperoVentaAguas = null;
        Session s = null;
        try {
            s = Sesion.getSesionComercial();
            TbSuministro tbSuministro = administrarSuministroDaoLocal.buscarSuministro(s, numSuministro);
            List<TbCompraVales> listaTbCompraVales = null;
            if (tbSuministro == null) throw new ExceptionComercial("SUMINISTRO " + numSuministro + " NO EXISTE");
            listaTbCompraVales = tbCompraValesFacadeLocal.buscarPorNumInscripcionSinRecuperar(s, numSuministro);
            if (listaTbCompraVales.isEmpty()) throw new ExceptionComercial("NO SE PUDO ENCONTRAR VENTAS POR RECUPERAR ASOCIADAS AL SUMINISTRO " + numSuministro);
            listaRecuperoVentaAguas = convertirTbCompraVales_RecuperoVentaAguas(s, listaTbCompraVales);
        } finally {
            Sesion.cerrarSession(s);
        }
        return listaRecuperoVentaAguas;
    }

    @Override
    public List<RecuperoVentaAgua> buscarDataCompraVentaAguaRecupero(int tipoDoc, long numDocumento) {
        List<RecuperoVentaAgua> listaRecuperoVentaAguas = null;
        Session s = null;
        try {
            s = Sesion.getSesionComercial();
            List<TbCompraVales> listaTbCompraVales = null;
            TbCompraVales tbCompraVales = null;
            TbSolicitudServicio tbSolicitudServicio = null;
            switch (tipoDoc) {
                case 0: //por codigo de compra
                    tbCompraVales = tbCompraValesFacadeLocal.find(s, numDocumento);
                    if (tbCompraVales == null) throw new ExceptionComercial("NO SE PUDO ENCONTRAR UNA VENTA CON CODIGO " + numDocumento);
                    tbSolicitudServicio = tbCompraVales.getTbSolicitudServicio();
                    if(Parametro.IdEstadoAtencionSolicitudT_ANULADO.compare(tbSolicitudServicio.getIdEstadoAtencionT())) throw new ExceptionComercial("SOLICITUD DE SERVICIO N° " + tbSolicitudServicio.getNumSolicitud() + " SE ENCUENTRA ANULADA");
                    if (!tbCompraVales.getFlagRecupero()) throw new ExceptionComercial("VENTA " + tbCompraVales.getIdCorrCompraVales() + " NO NECESITA SER RECUPERADA");
                    if (tbCompraVales.isFlagRecuperoRecuperado()) throw new ExceptionComercial("VENTA " + tbCompraVales.getIdCorrCompraVales() + " YA HA SIDO RECUPERADA");
                    break;
                case 1: //por numero de solicitud
                    tbSolicitudServicio = administrarSolicitudesDAOLocal.buscarSolicitudServicio(s, numDocumento);
                    if (tbSolicitudServicio == null) throw new ExceptionComercial("SOLICITUD DE SERVICIO " + numDocumento + " NO EXISTE");
                    if(Parametro.IdEstadoAtencionSolicitudT_ANULADO.compare(tbSolicitudServicio.getIdEstadoAtencionT())) throw new ExceptionComercial("SOLICITUD DE SERVICIO N° " + tbSolicitudServicio.getNumSolicitud() + " SE ENCUENTRA ANULADA");
                    tbCompraVales = tbCompraValesFacadeLocal.buscarPorSolicitud(s, numDocumento);
                    if (tbCompraVales == null) throw new ExceptionComercial("NO SE PUDO ENCONTRAR UNA VENTA ASOCIADA A LA SOLICITUD " + numDocumento);
                    if (!tbCompraVales.getFlagRecupero()) throw new ExceptionComercial("VENTA " + tbCompraVales.getIdCorrCompraVales() + " ASOCIADA A LA SOLICITUD " + numDocumento + " NO NECESITA SER RECUPERADA");                    
                    if (tbCompraVales.isFlagRecuperoRecuperado()) throw new ExceptionComercial("VENTA " + tbCompraVales.getIdCorrCompraVales() + " ASOCIADA A LA SOLICITUD " + numDocumento + " YA HA SIDO RECUPERADA");
                    break;
                case 2:
                    TbSuministro tbSuministro = administrarSuministroDaoLocal.buscarSuministro(s, numDocumento);
                    if (tbSuministro == null) throw new ExceptionComercial("SUMINISTRO " + numDocumento + " NO EXISTE");
                    listaTbCompraVales = tbCompraValesFacadeLocal.buscarPorNumInscripcionSinRecuperar(s, numDocumento);
                    if (listaTbCompraVales.isEmpty()) throw new ExceptionComercial("NO SE PUDO ENCONTRAR VENTAS POR RECUPERAR ASOCIADAS AL SUMINISTRO " + numDocumento);
                    break;
                default: {
                    throw new ExceptionComercial("TIPO DOC NO DEFINIDO");
                }
            }
            if (tbCompraVales != null) {

                listaTbCompraVales = new ArrayList<TbCompraVales>(1);
                listaTbCompraVales.add(tbCompraVales);
            }

            listaRecuperoVentaAguas = convertirTbCompraVales_RecuperoVentaAguas(s, listaTbCompraVales);

        } finally {
            Sesion.cerrarSession(s);
        }
        return listaRecuperoVentaAguas;
    }

    @Override
    public void ejecutarRecupero(long codigoVenta) {
        Session s = null;
        try {
            s = Sesion.getSesionComercial();
            TbCompraVales tbCompraVales = null;
            tbCompraVales = tbCompraValesFacadeLocal.find(s, codigoVenta);
            if (tbCompraVales == null) {
                throw new ExceptionComercial("NO SE PUDO ENCONTRAR UNA VENTA CON CODIGO " + codigoVenta);
            }
            if (!tbCompraVales.getFlagRecupero()) {
                throw new ExceptionComercial("VENTA " + tbCompraVales.getIdCorrCompraVales() + " NO NECESITA SER RECUPERADA");
            }
            if (tbCompraVales.isFlagRecuperoRecuperado()) {
                throw new ExceptionComercial("VENTA " + tbCompraVales.getIdCorrCompraVales() + " YA HA SIDO RECUPERADA");
            }

            TbCargosSuministro tbCargosSuministro = getTbCargosSuministroDesdeVentaAgua(s, tbCompraVales);
            tbCompraVales.setFlagRecuperoRecuperado(true);

            Transaction tx = null;
            try {
                tx = s.beginTransaction();
                tx.begin();
                s.save(tbCargosSuministro);
                s.flush();
                s.update(tbCompraVales);
                s.flush();
                tx.commit();
            } catch (HibernateException re) {
                if (tx != null) {
                    tx.rollback();
                }
                throw re;
            }
        } finally {
            Sesion.cerrarSession(s);
        }
    }

    private BigDecimal getPrecioM3_TbCompraVales(TbCompraVales tbCompraVales) {
        BigDecimal precio = null;
        TbSolicitudServicio tbSolicitudServicio = tbCompraVales.getTbSolicitudServicio();
        List<TbSolicitudServiciosSolicitados> listaServiciosSolicitados = new ArrayList<TbSolicitudServiciosSolicitados>(tbSolicitudServicio.getTbSolicitudServiciosSolicitadosCollection());
        TbSolicitudServiciosSolicitados sss = listaServiciosSolicitados.get(0);
        precio = sss.getPrecio();
        return precio;
    }

    private TbCargosSuministro getTbCargosSuministroDesdeVentaAgua(Session s, TbCompraVales tbCompraVales) {

        BigDecimal precio = getPrecioM3_TbCompraVales(tbCompraVales);
        BigDecimal metrosCubicosComprados = tbCompraVales.getMetrosCubicosComprados();
        TbPeriodo tbPeriodo = tbPeriodoFacadeLocal.buscarPeriodoActual(s);
        String dniUsuario = servicioUsuario.getDniUsuario();
        long numInscripcion = tbCompraVales.getNumInscripcion().longValue();
        TbCargosSuministro tbCargosSuministro = new TbCargosSuministro();
        tbCargosSuministro.setFechaRegistro(Calendar.getInstance().getTime());
        tbCargosSuministro.setIdPeriodoAnio(tbPeriodo.getTbPeriodoPK().getIdPeriodoAnio());
        tbCargosSuministro.setIdPeriodoMes(tbPeriodo.getTbPeriodoPK().getIdPeriodoMes());
        tbCargosSuministro.setIdUsuarioRegistro(dniUsuario);
        tbCargosSuministro.setMonto(precio.multiply(metrosCubicosComprados));
        Parametro concepto = Parametro.IdConcepto_RECUPERO_CONSUMO_AGUA_POTABLE;
        tbCargosSuministro.setTbConceptos(new TbConceptos((long) concepto.getInt()));
        tbCargosSuministro.setTbSuministro(new TbSuministro(numInscripcion));
        tbCargosSuministro.setTbCompraVales(tbCompraVales);
        tbCargosSuministro.setIdEstadoCargoT(Parametro.IdEstadoCargoSuministro_POR_FACTURAR.getVal());

        return tbCargosSuministro;
    }

    private List<RecuperoVentaAgua> convertirTbCompraVales_RecuperoVentaAguas(Session s, List<TbCompraVales> listaTbCompraVales) {
        List<RecuperoVentaAgua> lista = new ArrayList<RecuperoVentaAgua>(listaTbCompraVales.size());

        for (TbCompraVales tbCompraVales : listaTbCompraVales) {
            BigDecimal precio = getPrecioM3_TbCompraVales(tbCompraVales);
            TbSolicitudServicio tbSolicitudServicio = tbCompraVales.getTbSolicitudServicio();
            BigDecimal metrosCubicosComprados = tbCompraVales.getMetrosCubicosComprados();
            TbCategoria tbCategoria = tbCompraVales.getTbCategoria();
            TO_ObjetoTipo categoriaT = Utiles_Convert_Entidad_TO.convierteCategoriaATO(tbCategoria);
            String idTipoPagoT = tbCompraVales.getIdTipoPagoT();
            Parametro tipoPagoT = Parametro.getTipoPagoVentaAgua(idTipoPagoT);
            String idMotivoVentaAguaT = tbCompraVales.getIdMotivoVentaAguaT();
            Parametro motivoVentaAgua = Parametro.getMotivoVentaAgua(idMotivoVentaAguaT);
            String idConceptoAbastecimientoT = tbCompraVales.getIdConceptoAbastecimientoT();
            Parametro conceptoVentaAgua = Parametro.getConceptoVentaAgua(idConceptoAbastecimientoT);
            BigInteger numInscripcion = tbCompraVales.getNumInscripcion();
            String medidor = administrarSuministroDaoLocal.buscarMedidorAsignado(s, numInscripcion.longValue());
            Boolean usuarioConMedidor = null;

            String decision = "";
            decision = "SE AGREGARA UN CARGO EN SU PROXIMA FACTURACION";

            /*por me dijo martin
             */
//            if (conceptoVentaAgua.equals(Parametro.IdConceptoVentaAgua_EMITIDA_AREA_COMERCIAL) && Parametro.IdTipoPagoVentaAgua_CREDITO.equals(tipoPagoT)) {
//                decision = "SE AGREGARA UN CARGO EN SU PROXIMA FACTURACION";
//            }
//            if (conceptoVentaAgua.equals(Parametro.IdConceptoVentaAgua_A_USUARIOS_POR_DEFICIENCIA_O_DESABASTECIDOS) && Parametro.IdTipoPagoVentaAgua_SIN_PAGO.equals(tipoPagoT)) {
//                usuarioConMedidor = Boolean.TRUE;
//                if (medidor == null || medidor.trim().isEmpty()) {
//                    usuarioConMedidor = Boolean.FALSE;
//                }
//                //-Usuarios con medidor, se les agregará la cantidad de metros cubicos otorgados en la facturacion siguiente
//                //- Usuarios sin medidor, se les asignará una cantidad de volumen a los usuarios.
//                if (usuarioConMedidor == true) {
//                    decision = "SE LES AGREGARA LA CANTIDAD DE METROS CUBICOS OTORGADOS EN LA SIGUIENTE FACTURACION";
//                } else {
//                    decision = "SE LES ASIGNARA UNA CANTIDAD DE VOLUMEN A LOS USUARIOS";
//                }
//            }
            RecuperoVentaAgua recuperoVentaAgua = new RecuperoVentaAgua();
            recuperoVentaAgua.setCantidad(metrosCubicosComprados.intValue());
            recuperoVentaAgua.setCategoriaT(categoriaT);
            recuperoVentaAgua.setCodigoVenta(tbCompraVales.getIdCorrCompraVales());
            recuperoVentaAgua.setConceptoT(conceptoVentaAgua.toTO_ObjetoTipo());
            recuperoVentaAgua.setDecision(decision);
            recuperoVentaAgua.setDocCliente(tbCompraVales.getIdCliente());
            recuperoVentaAgua.setMonto(precio.multiply(metrosCubicosComprados));
            recuperoVentaAgua.setMotivoT(motivoVentaAgua.toTO_ObjetoTipo());
            recuperoVentaAgua.setNombreCliente(tbCompraVales.getNombreCliente());
            recuperoVentaAgua.setNumSolicitud(tbSolicitudServicio.getNumSolicitud());
            recuperoVentaAgua.setFechaSolicitud(new Fecha(tbSolicitudServicio.getFecha()).getFecha());
            recuperoVentaAgua.setNumInscripcion(numInscripcion.longValue());
            recuperoVentaAgua.setPagoT(tipoPagoT.toTO_ObjetoTipo());
            recuperoVentaAgua.setPrecioM3(precio);
            recuperoVentaAgua.setUsuarioConMedidor(usuarioConMedidor);
            lista.add(recuperoVentaAgua);
        }
        return lista;
    }

    @Override
    public void registrarSolicitudServicioVentaAgua(ObjetoRegistrarSolicitudVentaAgua orsva) throws Exception {

        Session s = null;
        try {
            s = Sesion.getSesionComercial();
            TbReciboColateral tbReciboColateralSolServ = null;
            ObjetoRegistrarSolicitudServicio orss = getObjetoRegistrarSolicitudServicioVentaAgua(s, orsva);
            if (Parametro.IdEstadoPagoSolicitudT_SIN_PAGO.getInt() != orss.getTbSolicitudServicio().getIdEstadoPagoT()) {
                tbReciboColateralSolServ = bussinessSolicitudes.getTbReciboColateralSolServ(orss);
            }
            TbCompraVales tbCompraVales = generarTbCompraVales(orsva, orss, tbReciboColateralSolServ);

            boolean inserto = administrarSolicitudesDAOLocal.registrarSolicitudServicio(s, orss, tbReciboColateralSolServ, tbCompraVales);
            orsva.setTbSolicitudServicioGenerada(orss.getTbSolicitudServicio());
            orsva.setTbReciboColateralGenerada(tbReciboColateralSolServ);
            if (inserto) {
                TbSolicitudServicio tbSolicitudServicio = orss.getTbSolicitudServicio();
                Date date = tbSolicitudServicio.getFecha();
                TbSeguimientoSolicitudServicio tbSeguimientoSolicitudServicio = new TbSeguimientoSolicitudServicio();
                tbSeguimientoSolicitudServicio.setFechaSeguimiento(date);
                tbSeguimientoSolicitudServicio.setFechaTareaRealizada(date);
                tbSeguimientoSolicitudServicio.setIdAreaActualT(tbSolicitudServicio.getIdAreaInicialT());
                if (Parametro.IdEstadoPagoSolicitudT_SIN_PAGO.getInt() != orss.getTbSolicitudServicio().getIdEstadoPagoT()) {
                    tbSeguimientoSolicitudServicio.setIdAreaSiguienteT(Parametro.IdArea_RECAUDACION.getVal());
                } else {
                    tbSeguimientoSolicitudServicio.setIdAreaSiguienteT(orss.getAreaDerivar());
                }
                s.flush();
                tbSeguimientoSolicitudServicio.setIdUsuario(tbSolicitudServicio.getIdUsuario());
                tbSeguimientoSolicitudServicio.setTareaAreaActual(Parametro.SERVICIO_VENTA_AGUA_TANCADA.getDescripcion());
                tbSeguimientoSolicitudServicio.setTareaAreaSiguiente(Parametro.SERVICIO_VENTA_AGUA_TANCADA.getDescripcion());
                tbSeguimientoSolicitudServicio.setTbSolicitudServicio(tbSolicitudServicio);
                administrarSolicitudesDAOLocal.derivarSolicitud(s, tbSeguimientoSolicitudServicio);
            }
        } finally {
            Sesion.cerrarSession(s);
        }
    }

    @Override
    public InfoSuministroVentaAgua buscarInfoSuministroVentaAgua(long numInscripcion, int idObjetoVenta) {
        InfoSuministroVentaAgua isva = null;
        Session s = null;
        try {
            s = Sesion.getSesionComercial();
            isva = getInfoSuministroVentaAgua(s, numInscripcion, idObjetoVenta);
        } finally {
            Sesion.cerrarSession(s);
        }
        return isva;
    }

    private ObjetoRegistrarSolicitudServicio getObjetoRegistrarSolicitudServicioVentaAgua(Session s, ObjetoRegistrarSolicitudVentaAgua orsva) {
        Parametro tipoVentaAgua = Parametro.getConceptoVentaAgua(String.valueOf(orsva.getIdConceptoVentaT()));
        String username = ((UserDetails) SecurityContextHolder.getContext().getAuthentication().getPrincipal()).getUsername();
        Date date = new Fecha().getDate();
        boolean cliente = orsva.isCliente();
        TbSuministro tbSuministro = null;
        ImporteDetalle importeDetalle = new ImporteDetalle();
        Integer idProvinciaSolicitante = orsva.getTbSolicitudServicioGenerada().getIdProvincia();
        Integer idDistritoSolicitante = orsva.getTbSolicitudServicioGenerada().getIdDistrito();
        Parametro tipoPagoVentaAgua = Parametro.getTipoPagoVentaAgua(orsva.getIdTipoPagoT());
        if (cliente) {
            Long numInscripcion = orsva.getNumInscripcion();
            tbSuministro = administrarSuministroDaoLocal.buscarSuministro_L(s, numInscripcion);
            bussinessSuministroLocal.verificarSuministro(tbSuministro);
        }
        int idEstadoPagoT_Solicitud = 0;
        if(orsva.getTbSolicitudServicioGenerada()==null)throw new ExceptionAdministrarSolicitudes("ERROR EN EL ENVI&Oacute; DE DATOS PARA REGISTRAR SOLICITUD");
        TbSolicitudServicio tbSolicitudServicio = orsva.getTbSolicitudServicioGenerada();
        int cantidad = orsva.getCantidad();
        if (cantidad < servicioParametros.getMinimoVolumenM3VentaAgua()) {
            throw new ExceptionAdministrarSolicitudes("EL VOLUMEN MINIMO DE VENTA ES " + servicioParametros.getMinimoVolumenM3VentaAgua() + "m<sup>3</sup>");
        }

        if (tipoPagoVentaAgua.equals(Parametro.IdTipoPagoVentaAgua_CREDITO)) {
            if (cliente) {
                if (tbSuministro.getFlagVentaAguaCredito()) {
                    boolean enRango = (cantidad >= tbSuministro.getVolumenMinimoVentaAguaCredito() && cantidad <= tbSuministro.getVolumenMaximoVentaAguaCredito());
                    if (!(enRango)) {
                        String mensaje = String.format("EL VOLUMEN DEBE ESTAR COMPRENDIDO EN EL RANGO AUTORIZADO [%d, %d] m<sup>3</sup>", tbSuministro.getVolumenMinimoVentaAguaCredito(), tbSuministro.getVolumenMaximoVentaAguaCredito());
                        throw new ExceptionAdministrarSolicitudes(mensaje);
                    }
                } else {
                    throw new ExceptionAdministrarSolicitudes("SUMINISTRO NO CUENTA CON AUTORIZACIÓN PARA VENTA DE AGUA AL CRÉDITO");
                }
            } else {
                throw new ExceptionAdministrarSolicitudes("LA VENTA DE AGUA AL CRÉDITO ES POSIBLE SÓLO CON CLIENTES");
            }
        }

        switch (tipoVentaAgua) {
            case IdConceptoVentaAgua_EMITIDA_AREA_COMERCIAL: {
                if (cliente) {
                    CategoriaTarifaVenta ctv = getTarifaMayorDeRangoAgua(s, tbSuministro);
                    orsva.setIdMotivoVentaT(Parametro.IdMotivoVentaAgua_GENERAL.getVal());
                    orsva.setPrecio(ctv.getTbAmbitoTarifarioTarifa().getTarifa());
                    orsva.setIdCategoria(ctv.getTbCategoria().getIdCorrCategoria());
                    switch (tipoPagoVentaAgua) {
                        case IdTipoPagoVentaAgua_CREDITO: {
                            idEstadoPagoT_Solicitud = Parametro.IdEstadoPagoSolicitudT_SIN_PAGO.getInt();
                            orsva.setRecupero(Boolean.TRUE);
                            break;
                        }
                        case IdTipoPagoVentaAgua_CONTADO: {
                            orsva.setRecupero(Boolean.FALSE);
                            idEstadoPagoT_Solicitud = Parametro.IdEstadoPagoSolicitudT_EMITIDA.getInt();
                            break;
                        }
                        default: {
                            throw new ExceptionAdministrarSolicitudes("PARA " + tipoVentaAgua.getDescripcion() + " A UN CLIENTE EL TIPO DE PAGO PUEDE SER AL CREDITO O AL CONTADO");
                        }
                    }
                } else {
                    idEstadoPagoT_Solicitud = Parametro.IdEstadoPagoSolicitudT_EMITIDA.getInt();
                    orsva.setIdTipoPagoT(Parametro.IdTipoPagoVentaAgua_CONTADO.getVal());
                    orsva.setRecupero(Boolean.FALSE);
                    Parametro motivoVentaAgua = Parametro.getMotivoVentaAgua(orsva.getIdMotivoVentaT());
                    switch (motivoVentaAgua) {
                        case IdMotivoVentaAgua_POBLACIONES_DOMESTICAS_A_TRAVES_DE_CONVENIOS: {
                            Long idCategoria = orsva.getIdCategoria();
                            if (idCategoria != null) {
                                Parametro categoria = Parametro.getCategoria(String.valueOf(idCategoria));
                                switch (categoria) {
                                    case IdCategoria_DOMESTICA_I:
                                    case IdCategoria_DOMESTICA_II: {
                                        TbCategoria tbCategoria = tbCategoriaFacadeLocal.find(s, idCategoria);
                                        Collection<TbAmbitoTarifarioCategoria> tbAmbitoTarifarioCategoriaCollection = getTbAmbitoTarifarioCategoriaCollection(s, idProvinciaSolicitante, idDistritoSolicitante);
                                        CategoriaTarifaVenta categoriaTarifaVenta = getCategoriaTarifaVenta(s, tbCategoria, tbAmbitoTarifarioCategoriaCollection);
                                        orsva.setPrecio(categoriaTarifaVenta.getTbAmbitoTarifarioTarifa().getTarifa());
                                        orsva.setIdCategoria(idCategoria);
                                        break;
                                    }
                                    default: {
                                        throw new ExceptionAdministrarSolicitudes("PARA " + tipoVentaAgua.getDescripcion() + " A UN NO CLIENTE DEBE ESCOGER UNA CATEGORIA (DOMESTICA I O DOMESTICA II)");
                                    }
                                }
                            } else {
                                throw new ExceptionAdministrarSolicitudes("PARA " + tipoVentaAgua.getDescripcion() + " A UN NO CLIENTE DEBE ESCOGER UNA CATEGORIA");
                            }
                            break;
                        }
                        case IdMotivoVentaAgua_POBLACION_RURAL_A_TRAVÉS_DE_CONVENIOS: {
//                            throw new ExceptionAdministrarSolicitudes("PARA " + tipoVentaAgua.getDescripcion() + " A UN NO CLIENTE LOGICA DE MOTIVO NO IMPLEMENTADA");
                            // NO SE MODIFICA NADA DEL PRECIO DE CLIENTE
                            orsva.setIdCategoria(null);
                            break;
                        }
                        case IdMotivoVentaAgua_VENTA: {
                            Parametro categoria = Parametro.IdCategoria_INDUSTRIAL;
                            TbCategoria tbCategoria = tbCategoriaFacadeLocal.find(s, Long.valueOf(categoria.getInt()));
                            Collection<TbAmbitoTarifarioCategoria> tbAmbitoTarifarioCategoriaCollection = getTbAmbitoTarifarioCategoriaCollection(s, idProvinciaSolicitante, idDistritoSolicitante);
                            CategoriaTarifaVenta categoriaTarifaVenta = getCategoriaTarifaVenta(s, tbCategoria, tbAmbitoTarifarioCategoriaCollection);
                            if (categoriaTarifaVenta.getTbAmbitoTarifarioTarifa() == null) {
                                throw new ExceptionAdministrarSolicitudes("RANGO MÁXIMO DE ÁMBITO TARIFARIO TARIFA NO ENCONTRADO");
                            }
                            orsva.setPrecio(categoriaTarifaVenta.getTbAmbitoTarifarioTarifa().getTarifa());
                            orsva.setIdCategoria(Long.parseLong(categoria.getVal()));
                            break;
                        }
                        default: {
                            throw new ExceptionAdministrarSolicitudes("PARA " + tipoVentaAgua.getDescripcion() + " A UN NO CLIENTE DEBE ESCOGER UN MOTIVO VALIDO");
                        }
                    }
                }
                importeDetalle.setCantidad(orsva.getCantidad());
                importeDetalle.setImponible(true);
                importeDetalle.setPrecioUnitario(orsva.getPrecio());
                orsva.setIdCompraAguaT(Parametro.IdTipoCompraAgua_MONETARIA.getVal());
                orsva.setIdTipoPagoT(orsva.getIdTipoPagoT());
                break;
            }
            case IdConceptoVentaAgua_A_ZONAS_SECTORES_DESABASTECIDOS:
                importeDetalle.setCantidad(orsva.getCantidad());
                importeDetalle.setImponible(true);
                importeDetalle.setPrecioUnitario(BigDecimal.ZERO);
                idEstadoPagoT_Solicitud = Parametro.IdEstadoPagoSolicitudT_SIN_PAGO.getInt();
                orsva.setIdMotivoVentaT(Parametro.IdMotivoVentaAgua_GENERAL.getVal());
                orsva.setIdTipoPagoT(Parametro.IdTipoPagoVentaAgua_SIN_PAGO.getVal());
                orsva.setIdCompraAguaT(Parametro.IdTipoCompraAgua_NO_MONETARIA.getVal());
                orsva.setRecupero(Boolean.FALSE);
                break;
            case IdConceptoVentaAgua_A_USUARIOS_POR_DEFICIENCIA_O_DESABASTECIDOS:
                if (orsva.isCliente()) {
                    CategoriaTarifaVenta ctv = getTarifaMayorDeRangoAgua(s, tbSuministro);
                    orsva.setPrecio(ctv.getTbAmbitoTarifarioTarifa().getTarifa());
                    orsva.setIdCategoria(ctv.getTbCategoria().getIdCorrCategoria());
                } else {
                    throw new ExceptionAdministrarSolicitudes("PARA " + tipoVentaAgua.getDescripcion() + " EL SOLICITANTE DEBE SER CLIENTE");
                }
                importeDetalle.setCantidad(orsva.getCantidad());
                importeDetalle.setImponible(true);
                importeDetalle.setPrecioUnitario(orsva.getPrecio());
                idEstadoPagoT_Solicitud = Parametro.IdEstadoPagoSolicitudT_SIN_PAGO.getInt();
                orsva.setIdMotivoVentaT(Parametro.IdMotivoVentaAgua_GENERAL.getVal());
                orsva.setIdTipoPagoT(Parametro.IdTipoPagoVentaAgua_SIN_PAGO.getVal());
                orsva.setIdCompraAguaT(Parametro.IdTipoCompraAgua_NO_MONETARIA.getVal());
                orsva.setRecupero(Boolean.TRUE);
                break;
            case IdConceptoVentaAgua_PARA_RRIEGO_TERRENOS_DESATOROS:
                if (orsva.isCliente()) {
                    throw new ExceptionAdministrarSolicitudes("PARA " + tipoVentaAgua.getDescripcion() + " EL SOLICITANTE DEBE SER NO CLIENTE");
                }
                Parametro motivoVentaAgua = Parametro.getMotivoVentaAgua(orsva.getIdMotivoVentaT());
                /*switch (motivoVentaAgua) {
                    case IdMotivoVentaAgua_TERRENOS_U_OBRAS_EPS:
                    case IdMotivoVentaAgua_HIDROJET: {
                        break;
                    }
                    default: {
                        throw new ExceptionAdministrarSolicitudes("PARA " + tipoVentaAgua.getDescripcion() + " EL MOTIVO PUEDE SER A TERRENOS, OBRAS O HIDROJET");
                    }
                }*/
                importeDetalle.setCantidad(orsva.getCantidad());
                importeDetalle.setImponible(true);
                importeDetalle.setPrecioUnitario(BigDecimal.ZERO);
                idEstadoPagoT_Solicitud = Parametro.IdEstadoPagoSolicitudT_SIN_PAGO.getInt();
                orsva.setIdTipoPagoT(Parametro.IdTipoPagoVentaAgua_SIN_PAGO.getVal());
                orsva.setIdCompraAguaT(Parametro.IdTipoCompraAgua_NO_MONETARIA.getVal());
                orsva.setRecupero(Boolean.FALSE);
                break;
            default:
                break;
        }
        if (orsva.getIdCategoria() != null) {
            tbSolicitudServicio.setIdCategoria(orsva.getIdCategoria().intValue());
        }
        tbSolicitudServicio.setIdTipoSolicitanteT(Parametro.IdTipoSolicitanteT_TITULAR.getVal());
        tbSolicitudServicio.setIdEstadoPagoT(idEstadoPagoT_Solicitud);
        BigDecimal igv = BigDecimal.valueOf(servicioParametros.getIgv());
        ImporteIGVMontoTotal iigvmt = ImporteIGVMontoTotal.calcularMontos(importeDetalle, igv);

        tbSolicitudServicio.setImporte(iigvmt.getMontoBruto());
        tbSolicitudServicio.setIgv(iigvmt.getMontoIGV());
        tbSolicitudServicio.setTotal(iigvmt.getMontoTotalPago());
        tbSolicitudServicio.setRedondeo(iigvmt.getRedondeo());
        tbSolicitudServicio.setObservacion(orsva.getObservacion());
        tbSolicitudServicio.setFechaSeguimientoUlt(date);
        tbSolicitudServicio.setIdAreaInicialT(Parametro.IdArea_COMERCIALIZACION.getVal());
        tbSolicitudServicio.setIdAreaSiguienteT(Parametro.IdArea_RECAUDACION.getVal());
//        if (tbSolicitudServicio.getIdEstadoPagoT() == Parametro.IdEstadoPagoSolicitudT_EMITIDA.getInt()) {
            tbSolicitudServicio.setIdEstadoAtencionT(Parametro.IdEstadoAtencionSolicitudT_RECEPCIONADO.getVal());
//        } else {
//            tbSolicitudServicio.setIdEstadoAtencionT(Parametro.IdEstadoAtencionSolicitudT_EN_ATENCION.getVal());
//        }
        tbSolicitudServicio.setNumSeguimientoUlt(0);
        tbSolicitudServicio.setFecha(date);
        tbSolicitudServicio.setIdUsuario(username);
        tbSolicitudServicio.setTbSuministro(tbSuministro);

        List<TbSolicitudDatosComplementarios> listaTbSolicitudDatosComplementarioses = new ArrayList<TbSolicitudDatosComplementarios>();
        listaTbSolicitudDatosComplementarioses.add(orsva.getTbSolicitudDatosComplementariosSolicititante());
        listaTbSolicitudDatosComplementarioses.add(orsva.getTbSolicitudDatosComplementariosPredio());

        int numServicio = Parametro.SERVICIO_VENTA_AGUA_TANCADA.getInt();

        TbServicio tbServicio = this.administrarSolicitudesDAOLocal.buscarServicio(s, numServicio);
        List<TbSolicitudServiciosSolicitados> listaTbSolicitudServiciosSolicitadoses = new ArrayList<TbSolicitudServiciosSolicitados>();
        TbSolicitudServiciosSolicitados tbSolicitudServiciosSolicitados = new TbSolicitudServiciosSolicitados();
        tbSolicitudServiciosSolicitados.setCantidad(orsva.getCantidad());
        tbSolicitudServiciosSolicitados.setPrecio(orsva.getPrecio());
        tbSolicitudServiciosSolicitados.setTbServicio(tbServicio);
        TbSolicitudServiciosSolicitadosPK tbSolicitudServiciosSolicitadosPK = new TbSolicitudServiciosSolicitadosPK();
        tbSolicitudServiciosSolicitadosPK.setNumServicio(tbServicio.getNumServicio());
        tbSolicitudServiciosSolicitados.setTbSolicitudServiciosSolicitadosPK(tbSolicitudServiciosSolicitadosPK);
        listaTbSolicitudServiciosSolicitadoses.add(tbSolicitudServiciosSolicitados);

        ObjetoRegistrarSolicitudServicio orss = new ObjetoRegistrarSolicitudServicio();
        TbSolicitudDatosComplementarios tbSolicitudDatosComplementariosSolicititante = orsva.getTbSolicitudDatosComplementariosSolicititante();
        if (tbSuministro != null) {

            if (Parametro.IdTipoDocumentoT_RUC.compare(tbSolicitudDatosComplementariosSolicititante.getIdTipoDocumentoT())) {
                orss.setEstablecimiento(tbSuministro.getNombreTitularSuministro());
            }
        } else {
            if (Parametro.IdTipoDocumentoT_RUC.compare(tbSolicitudDatosComplementariosSolicititante.getIdTipoDocumentoT())) {
                orss.setEstablecimiento(tbSolicitudDatosComplementariosSolicititante.getNombre());
            }
        }
        orss.setAreaDerivar(Parametro.IdArea_COMERCIALIZACION.getVal());

        orss.setFecha_vencimiento(date);
        orss.setOficioNumero(null);
        orss.setTbSolicitudServicio(tbSolicitudServicio);
        orss.setTbSolicitudDatosComplementarioses(listaTbSolicitudDatosComplementarioses);
        orss.setTbSolicitudServiciosSolicitadoses(listaTbSolicitudServiciosSolicitadoses);

        return orss;
    }

    private TbCompraVales generarTbCompraVales(ObjetoRegistrarSolicitudVentaAgua orsva, ObjetoRegistrarSolicitudServicio orss, TbReciboColateral tbReciboColateral) throws Exception{
        TbCompraVales tbCompraVales = new TbCompraVales();
        String dniUsuario = servicioUsuario.getDniUsuario();
        TbSolicitudServicio tbSolicitudServicio = orss.getTbSolicitudServicio();
        TbSolicitudDatosComplementarios solicitante = orsva.getTbSolicitudDatosComplementariosSolicititante();
        tbCompraVales.setCantidadVales(0);
        if (tbReciboColateral != null) {
            tbCompraVales.setColateralImporteTotal(tbReciboColateral.getTotalPendiente());
            tbCompraVales.setColateralNumero(tbReciboColateral.getReccolCodigo());
            tbCompraVales.setColateralSerie(tbReciboColateral.getReccolSerie());
            tbCompraVales.setColateralVerificacion(tbReciboColateral.getReccolVerificacion());
        }
        tbCompraVales.setDniUsuario(dniUsuario);
        tbCompraVales.setFechaCompra(tbSolicitudServicio.getFecha());
        tbCompraVales.setFlagRecupero(orsva.isRecupero());
        tbCompraVales.setFlagValesIguales(orsva.isValesIguales());
        tbCompraVales.setIdCliente(solicitante.getCodigoCliente());
        tbCompraVales.setIdConceptoAbastecimientoT(String.valueOf(orsva.getIdConceptoVentaT()));
        tbCompraVales.setIdDistrito(tbSolicitudServicio.getIdDistrito());
        tbCompraVales.setIdMotivoVentaAguaT(orsva.getIdMotivoVentaT());
        tbCompraVales.setIdProvincia(tbSolicitudServicio.getIdProvincia());
        tbCompraVales.setIdTipoAguaVentaT(String.valueOf(orsva.getIdTipoAgua()));
        tbCompraVales.setIdTipoCliente(orsva.isCliente() ? "1" : "2");
        tbCompraVales.setIdTipoCompraAguaT(orsva.getIdCompraAguaT());
        tbCompraVales.setIdTipoDocumentoT(solicitante.getIdTipoDocumentoT());
        tbCompraVales.setIdTipoPagoT(orsva.getIdTipoPagoT());
        tbCompraVales.setMetrosCubicosComprados(BigDecimal.valueOf(orsva.getCantidad()));
        tbCompraVales.setMetrosCubicosDespachados(BigDecimal.ZERO);
        tbCompraVales.setMetrosCubicosPendientes(tbCompraVales.getMetrosCubicosComprados());
        tbCompraVales.setNombreCliente(Funciones.getNombreCompleto(solicitante.getNombre(), solicitante.getApellidoPaterno(), solicitante.getApellidoMaterno()));
        tbCompraVales.setAutorizadoPor(null);
        tbCompraVales.setNumZona(orsva.getDestinoNumZona());
        tbCompraVales.setNumVia(orsva.getDestinoNumVia());
        tbCompraVales.setReferencia(orsva.getDestinoReferencia());
        
        if (orsva.isCliente()) {
            tbCompraVales.setNumInscripcion(BigInteger.valueOf(orsva.getNumInscripcion()));
        } else {
            TO_CisternaPlacas toCisterna = orsva.getToCisterna();
            Fecha fecCaducidad = new Fecha(toCisterna.getFecCaducidadCert());
            verificarVigenciaCertificadoDesinfeccion(toCisterna.getNumCertificadoDesinfeccion(), fecCaducidad);
            tbCompraVales.setIdTipoMedioDespachoT(toCisterna.getIdTipoMedioDespachoT());
            tbCompraVales.setPlacaCisterna(toCisterna.getNumeroPlaca());
            tbCompraVales.setTarjetaPropiedadVehiculo(toCisterna.getTarjetaPropiedad());
            tbCompraVales.setNumAutorizacionSanitaria(toCisterna.getNumAutorizacionSanitaria());
            tbCompraVales.setNumCertificadoDesinfeccion(toCisterna.getNumCertificadoDesinfeccion());
            tbCompraVales.setFechaEmisionCertificado(new Fecha(toCisterna.getFecEmisionCert()).getDate());
            tbCompraVales.setFechaCaducidadCertificado(fecCaducidad.getDate());
            TO_ChoferCisterna toChofer = orsva.getToChofer();
            tbCompraVales.setIdTipoDocChoferT(toChofer.getIdTipoDocumentoT());
            tbCompraVales.setIdChofer(toChofer.getIdChofer());
            tbCompraVales.setNombresChofer(toChofer.getNombreChofer());
            tbCompraVales.setApellidoPaternoChofer(toChofer.getApellidoPaterno());
            tbCompraVales.setApellidoMaternoChofer(toChofer.getApellidoMaterno());
            tbCompraVales.setDireccionChofer(toChofer.getDireccionChofer());
            tbCompraVales.setNumLicenciaChofer(toChofer.getNumLicencia());
            tbCompraVales.setTelefonoChofer(toChofer.getTelefonoChofer());
            if (Parametro.IdMotivoVentaAgua_POBLACIONES_DOMESTICAS_A_TRAVES_DE_CONVENIOS.compare(orsva.getIdMotivoVentaT()) || Parametro.IdMotivoVentaAgua_POBLACION_RURAL_A_TRAVÉS_DE_CONVENIOS.compare(orsva.getIdMotivoVentaT())) {
                tbCompraVales.setAutorizadoPor(orsva.getAutorizadoPor());
            }
        }
        if (orsva.getIdCategoria() != null) {
            tbCompraVales.setTbCategoria(new TbCategoria(orsva.getIdCategoria()));
        }
        tbCompraVales.setTbSolicitudServicio(tbSolicitudServicio);
        return tbCompraVales;
    }
    
    private void verificarVigenciaCertificadoDesinfeccion(String numCertificado, Fecha fechaCaducidad)throws Exception{
        Calendar fecCaducidad = new GregorianCalendar();
        fecCaducidad.setTime(fechaCaducidad.getDate());
        Calendar now = new GregorianCalendar();
        now.setTime(new Fecha(new Fecha().getFecha()).getDate());
        int numDias = Fecha.numeroDeDiasCalendarioEntreFechas(now, fecCaducidad);
        if(numDias<0){
            throw new ExceptionAdministrarSolicitudes(String.format("EL CERTIFICADO N&deg; %s NO EST&Aacute; VIGENTE, CADUC&Oacute; EL %s",
                    numCertificado, fechaCaducidad.getFecha()));
        }
    }
    
    private InfoSuministroVentaAgua getInfoSuministroVentaAgua(Session s, long numInscripcion, int idObjetoVenta) {
        InfoSuministroVentaAgua isva;
        TbSuministro tbSuministro = this.administrarSuministroDaoLocal.buscarSuministro_L(s, numInscripcion);
        bussinessSuministroLocal.verificarSuministro(tbSuministro);
        TbCliente tbCliente = administrarSuministroDaoLocal.buscarPropietario(s, numInscripcion);
        if (tbCliente == null) {
            throw new ExceptionComercial("NO SE ENCUENTRA PROPIETARIO DEL SUMINISTRO");
        }
        TbClienteDireccion tbClienteDireccion = tbCliente.getTbClienteDireccion();
        if (tbClienteDireccion == null) {
            throw new ExceptionComercial("NO SE ENCUENTRA DIRECCION DEL PROPIETARIO DEL SUMINISTRO");
        }
        TableBeanBinding_ClienteDireccion tbbcd = administrarSuministroDaoLocal.buscarTableBeanBinding_ClienteDireccion(s, tbClienteDireccion.getIdDireccionCliente());
        TO_Cliente toc = new TO_Cliente(tbCliente);
        TO_Direccion tod = new TO_Direccion(tbbcd);
        toc.setTo_ClienteDireccion(tod);
        Parametro tipoVentaAgua = Parametro.getConceptoVentaAgua(String.valueOf(idObjetoVenta));
        BigDecimal precioM3 = BigDecimal.ZERO;
        String descCategoria = null;
        Long idCategoria = null;
        String motivoTarifa = null;
        switch (tipoVentaAgua) {
            case IdConceptoVentaAgua_A_ZONAS_SECTORES_DESABASTECIDOS:
            case IdConceptoVentaAgua_PARA_RRIEGO_TERRENOS_DESATOROS:
                motivoTarifa = "NO MONETARIA (SIN PAGO)";
                break;
            case IdConceptoVentaAgua_EMITIDA_AREA_COMERCIAL:
            case IdConceptoVentaAgua_A_USUARIOS_POR_DEFICIENCIA_O_DESABASTECIDOS:
                CategoriaTarifaVenta ctv = getTarifaMayorDeRangoAgua(s, tbSuministro);
                precioM3 = ctv.getTbAmbitoTarifarioTarifa().getTarifa();
                idCategoria = ctv.tbCategoria.getIdCorrCategoria();
                descCategoria = ctv.tbCategoria.getDescripcionCategoria();
                motivoTarifa = "TARIFA DEL RANGO MAXIMO DE SU CATEGORIA";
                break;
            default:
                throw new ExceptionComercial("OBJETO DE VENTA NO ENCONTRADO");
        }
        isva = new InfoSuministroVentaAgua();
        isva.setCliente(toc);
        isva.setIdObjetoVenta(idObjetoVenta);
        isva.setNumInscripcion(numInscripcion);
        isva.setPrecioM3(precioM3);
        isva.setMotivoTarifa(motivoTarifa);
        isva.setDescCategoria(descCategoria);
        isva.setIdCategoria(idCategoria);
        isva.setFlagVentaAguaCredito(tbSuministro.getFlagVentaAguaCredito());
        isva.setVolMaxVentaAguaCredito(tbSuministro.getVolumenMaximoVentaAguaCredito());
        isva.setVolMinVentaAguaCredito(tbSuministro.getVolumenMinimoVentaAguaCredito());
        return isva;
    }

    private CategoriaTarifaVenta getCategoriaTarifaVenta(Session s, TbCategoria tbCategoria, Collection<TbAmbitoTarifarioCategoria> tbAmbitoTarifarioCategoriaCollection) {        
        CategoriaTarifaVenta ctv = null;
        BigDecimal precioM3 = BigDecimal.ZERO;
        verlog.debug("categoria" + tbCategoria.getIdCorrCategoria() + " - " + tbCategoria.getDescripcionCategoria());
        if (tbAmbitoTarifarioCategoriaCollection != null && !tbAmbitoTarifarioCategoriaCollection.isEmpty()) {
            verlog.debug("tarifas cat " + tbAmbitoTarifarioCategoriaCollection);
            ctv = new CategoriaTarifaVenta();
            for (TbAmbitoTarifarioCategoria tbAmbitoTarifarioCategoria : tbAmbitoTarifarioCategoriaCollection) {
                if (tbAmbitoTarifarioCategoria.getTbCategoria().equals(tbCategoria)) {
                    Collection<TbAmbitoTarifarioTarifa> tbAmbitoTarifarioTarifaCollection = tbAmbitoTarifarioCategoria.getTbAmbitoTarifarioTarifaCollection();
                    if(tbAmbitoTarifarioTarifaCollection.isEmpty())throw new ExceptionComercial("NO EXISTE AMBITO TARIFARIO PARA CATEGORIA " + tbCategoria.getIdCorrCategoria() + " - " + tbCategoria.getDescripcionCategoria());
                    fatt:
                    for (TbAmbitoTarifarioTarifa tbAmbitoTarifarioTarifa : tbAmbitoTarifarioTarifaCollection) {
                        verlog.debug("tarifa postulante " + tbAmbitoTarifarioTarifa);
                        if (Parametro.IdTipoServicioT_AGUA.compare(tbAmbitoTarifarioTarifa.getIdTipoServicioT()) && (tbCategoria.getIdCorrCategoria() == Parametro.IdCategoria_DOMESTICA_I.getLong() ? (tbAmbitoTarifarioTarifa.getRangoMax() == Parametro.RangoPenultimoMaximoTarifaDomestico1TodasLocalidadesExceptoElAlto.getInt() || tbAmbitoTarifarioTarifa.getRangoMax() == Parametro.RangoPenultimoMaximoTarifaDomestico1ElAlto.getInt()) : (tbAmbitoTarifarioTarifa.getRangoMax() == Parametro.RangoMaximoTarifa.getInt()))) {
                            verlog.debug("tarifa con agua y rango mayor" + tbAmbitoTarifarioTarifa);
                            if (tbAmbitoTarifarioTarifa.getTarifa().compareTo(precioM3) > 0) {
                                verlog.debug("precio " + tbAmbitoTarifarioTarifa + " - " + tbAmbitoTarifarioTarifa.getTarifa());
                                precioM3 = tbAmbitoTarifarioTarifa.getTarifa();
                                ctv.setTbAmbitoTarifarioTarifa(tbAmbitoTarifarioTarifa);
                                ctv.setTbCategoria(tbCategoria);
                                break fatt;
                            }
                        }
                    }
                }
            }
        }

        return ctv;
    }

    @Override
    public BigDecimal getPrecioM3EnDistritoCategoria(int idProvincia, int idDistrito, long idCategoria) {
        Session s = null;
        BigDecimal precio = BigDecimal.ZERO;
        try {
            s = Sesion.getSesionComercial();            
            TbCategoria tbCategoria = tbCategoriaFacadeLocal.find(s, idCategoria);
            Collection<TbAmbitoTarifarioCategoria> tbAmbitoTarifarioCategoriaCollection = getTbAmbitoTarifarioCategoriaCollection(s, idProvincia, idDistrito);
            CategoriaTarifaVenta categoriaTarifaVenta = getCategoriaTarifaVenta(s, tbCategoria, tbAmbitoTarifarioCategoriaCollection);
            if (categoriaTarifaVenta == null) {
                throw new ExceptionComercial("NO EXISTE AMBITO TARIFARIO TARIFA MAX PARA CATEGORIA " + tbCategoria.getDescripcionCategoria());
            }
            
            precio = categoriaTarifaVenta.getTbAmbitoTarifarioTarifa().getTarifa();
        } finally {
            Sesion.cerrarSession(s);
        }
        return precio;
    }

    private CategoriaTarifaVenta getTarifaMayorDeRangoAgua(Session s, TbSuministro tbSuministro) {
        CategoriaTarifaVenta categoriaTarifaVenta = null;
        BigDecimal precioM3 = BigDecimal.ZERO;
        int idProvincia = tbSuministro.getIdProvincia();
        int idDistrito = tbSuministro.getIdDistrito();
        Collection<TbAmbitoTarifarioCategoria> tbAmbitoTarifarioCategoriaCollection = getTbAmbitoTarifarioCategoriaCollection(s, idProvincia, idDistrito);
        Collection<TbUnidadUso> tbUnidadUsoCollection = tbSuministro.getTbUnidadUsoCollection();
        verlog.debug("unidades uso  " + tbUnidadUsoCollection);
        for (TbUnidadUso tbUnidadUso : tbUnidadUsoCollection) {
            verlog.debug("unidad uso  " + tbUnidadUso);
            TbCategoria tbCategoria = tbUnidadUso.getTbCategoria();
            CategoriaTarifaVenta ctv = getCategoriaTarifaVenta(s, tbCategoria, tbAmbitoTarifarioCategoriaCollection);
            if (ctv == null) {
                throw new ExceptionComercial("NO EXISTE AMBITO TARIFARIO CATEGORIA " + tbCategoria.getDescripcionCategoria());
            }
            if (ctv.getTbAmbitoTarifarioTarifa() == null) {
                throw new ExceptionComercial("NO EXISTE AMBITO TARIFARIO TARIFA MAX PARA CATEGORIA " + tbCategoria.getDescripcionCategoria());
            }
            BigDecimal tarifa = ctv.getTbAmbitoTarifarioTarifa().getTarifa();
            if (tarifa.compareTo(precioM3) > 0) {
                precioM3 = tarifa;
                categoriaTarifaVenta = ctv;
            }
        }
        return categoriaTarifaVenta;
    }

    private Collection<TbAmbitoTarifarioCategoria> getTbAmbitoTarifarioCategoriaCollection(Session s, int idProvincia, int idDistrito) {
        Collection<TbAmbitoTarifarioCategoria> tbAmbitoTarifarioCategoriaCollection ;
        TbDistritoPK tbDistritoPK = new TbDistritoPK(idProvincia, idDistrito);
        TbDistrito tbDistrito = servicioListas.buscarDistrito(idProvincia, idDistrito);
        String localidad = tbDistrito.getTbProvincia().getDescripcionProvincia() + " - " + tbDistrito.getDescripcionDistrito();

        TbDistritoAmbitoTarifario tbDistritoAmbitoTarifario = tbDistritoAmbitoTarifarioFacadeLocal.find(s, tbDistritoPK);
        if (tbDistritoAmbitoTarifario == null) {
            throw new ExceptionComercial("NO EXISTE AMBITO TARIFARIO PARA " + localidad);
        }
        verlog.debug("dist " + tbDistritoAmbitoTarifario.getTbDistrito().getDescripcionDistrito());
        TbAmbitoTarifario tbAmbitoTarifario = tbDistritoAmbitoTarifario.getIdAmbitoTarifario();
        if (tbAmbitoTarifario == null) {
            throw new ExceptionComercial("NO EXISTE AMBITO TARIFARIO EN " + localidad);
        }
        verlog.debug("amb tar " + tbAmbitoTarifario.getIdAmbitoTarifario());

        tbAmbitoTarifarioCategoriaCollection = tbAmbitoTarifario.getTbAmbitoTarifarioCategoriaCollection();
        verlog.debug("tbAmbitoTarifarioCategoriaCollection: " + tbAmbitoTarifarioCategoriaCollection);
        if (tbAmbitoTarifarioCategoriaCollection == null || tbAmbitoTarifarioCategoriaCollection.isEmpty()) {
            throw new ExceptionComercial("NO EXISTEN AMBITOS TARIFARIOS DE CATEGORIAS EN " + localidad);
        }

        verlog.debug("amb tar categorias  " + tbAmbitoTarifarioCategoriaCollection);

        return tbAmbitoTarifarioCategoriaCollection;
    }

    private TbCompraVales getTbCompraValesSolicitudVentaAgua(Session s, TbSolicitudServicio tbSolicitudServicio) {
        if (tbSolicitudServicio == null) {
            throw new ExceptionAdministrarSolicitudes("SOLICITUD NO EXISTE");
        }
        Collection<TbSolicitudServiciosSolicitados> tbSolicitudServiciosSolicitadosCollection = tbSolicitudServicio.getTbSolicitudServiciosSolicitadosCollection();
        if (tbSolicitudServiciosSolicitadosCollection == null || tbSolicitudServiciosSolicitadosCollection.isEmpty()) {
            throw new ExceptionAdministrarSolicitudes("SOLICITUD NO TIENE SERVICIOS SOLICITADOS");
        }
        Object[] toArray = tbSolicitudServiciosSolicitadosCollection.toArray();
        TbSolicitudServiciosSolicitados tbSolicitudServiciosSolicitados = (TbSolicitudServiciosSolicitados) toArray[0];
        if (tbSolicitudServiciosSolicitados.getTbServicio().getNumServicio() != Parametro.SERVICIO_VENTA_AGUA_TANCADA.getInt()) {
            throw new ExceptionAdministrarSolicitudes("SERVICIO SOLICITADO " + Parametro.SERVICIO_VENTA_AGUA_TANCADA.getDescripcion() + " NO PRESENTE EN SOLICITUD");
        }

        TbCompraVales tbCompraVales = tbCompraValesFacadeLocal.buscarPorSolicitud(s, tbSolicitudServicio.getNumSolicitud());
        if (tbCompraVales == null) {
            throw new ExceptionAdministrarSolicitudes("NO SE HA REGISTRADO LA COMPRA DEL VALE");
        }

        String idTipoPagoT = tbCompraVales.getIdTipoPagoT();
        Parametro tipoPagoVentaAgua = Parametro.getTipoPagoVentaAgua(idTipoPagoT);
        switch (tipoPagoVentaAgua) {
            case IdTipoPagoVentaAgua_CONTADO: {
                if (Parametro.IdEstadoPagoSolicitudT_SIN_PAGO.compare(String.valueOf(tbSolicitudServicio.getIdEstadoPagoT()))) {
                    throw new ExceptionAdministrarSolicitudes("SOLICITUD DE SERVICIO NO TIENE RECIBO COLATERAL");
                }
                if (!Parametro.IdEstadoPagoSolicitudT_CANCELADA.compare(String.valueOf(tbSolicitudServicio.getIdEstadoPagoT()))) {
                    throw new ExceptionAdministrarSolicitudes("SOLICITUD DE SERVICIO NO HA SIDO CANCELADA");
                }
                break;
            }
            case IdTipoPagoVentaAgua_CREDITO: {
                break;
            }
            case IdTipoPagoVentaAgua_SIN_PAGO: {
                break;
            }
            default: {
                throw new ExceptionAdministrarSolicitudes("TIPO DE PAGO DE LA VENTA DE AGUA NO DEFINIDO");
            }
        }
        return tbCompraVales;
    }

    private List<TO_ObjetoTipo> getListaPozosPorSolicitudVentaAgua(Session s, TbSolicitudServicio tbSolicitudServicio) {
        int idProvincia = tbSolicitudServicio.getIdProvincia();
        int idDistrito = tbSolicitudServicio.getIdDistrito();
        List<TbPozo> listaTbPozos = tbPozoFacadeLocal.buscarPorLocalidadHabilitados(s, idProvincia, idDistrito);
        verlog.debug(listaTbPozos.toString());
        List<TO_ObjetoTipo> listaPozos = Utiles_Convert_Entidad_TO.convierteListaPozosATO(listaTbPozos);
        if (listaPozos == null || listaPozos.isEmpty()) {
            TbDistrito tbDistrito = servicioListas.buscarDistrito(idProvincia, idDistrito);
            String localidad = tbDistrito.getTbProvincia().getDescripcionProvincia() + " - " + tbDistrito.getDescripcionDistrito();
            throw new ExceptionAdministrarSolicitudes("SOLICITUD ENCONTRADA, PERO NO SE HAN REGISTRADO POZOS EN LA LOCALIDAD " + localidad);
        }

        return listaPozos;
    }

    private void verificarTbVale_InfoValeDespacho(Session s, TbVale tbVale, String dniUsuarioDespachador) {
        if (tbVale == null) throw new ExceptionAdministrarSolicitudes("VALE NO ENCONTRADO");        
        int idProvinciaU = -1;
        int idDistritoU = -1;
        
        Long numSolicitud = tbValeFacadeLocal.obtenerNumeroSolicitudDesdeVale(s, tbVale.getIdCorrVale());
        TbSolicitudServicio tbSolicitudServicio = administrarSolicitudesDAOLocal.buscarSolicitudServicio(s, numSolicitud);
        if(tbSolicitudServicio.getIdEstadoAtencionT().equals(Parametro.IdEstadoAtencionSolicitudT_ATENDIDO.getVal())) throw new ExceptionAdministrarSolicitudes("LA SOLICITUD N° " + numSolicitud + " YA ESTÁ ATENDIDA.");
        
        if(dniUsuarioDespachador != null && !dniUsuarioDespachador.isEmpty()){
            TbUsuarioZonal tbUsuarioZonal = servicioUsuario.obtenerTbUsuarioZonal(dniUsuarioDespachador);
            if(tbUsuarioZonal == null) throw new ExceptionAdministrarSolicitudes("ZONAL DE USUARIO NO ENCONTRADA");           
            idProvinciaU = tbUsuarioZonal.getIdProvincia();
            idDistritoU =  tbUsuarioZonal.getIdDistrito();
        }else{
            idProvinciaU = Integer.parseInt(servicioUsuario.getUsuarioLogueadoProvincia());
            idDistritoU = Integer.parseInt(servicioUsuario.getUsuarioLogueadoDistrito());
        }
        
        if (idProvinciaU != 0) {
            if (idProvinciaU == tbVale.getIdProvincia()) {
                if (idDistritoU != 0 && idDistritoU != tbVale.getIdDistrito()) throw new ExceptionAdministrarSolicitudes("EL DESPACHO DE VALES DEBE REALIZARSE EN EL DISTRITO QUE SOLICIT&Oacute; EL SERVICIO");                
            } else throw new ExceptionAdministrarSolicitudes("EL DESPACHO DE VALES DEBE REALIZARSE EN LA PROVINCIA QUE SOLICIT&Oacute; EL SERVICIO");            
        }
        String idEstadoValeT = tbVale.getIdEstadoValeT();
        if (!Parametro.idEstadoVale_EMITIDO.compare(idEstadoValeT)) {
            Parametro estadoValeAgua = Parametro.getEstadoValeAgua(idEstadoValeT);
            if (estadoValeAgua != null) throw new ExceptionAdministrarSolicitudes("VALE TIENE ESTADO " + estadoValeAgua.getDescripcion());            
            throw new ExceptionAdministrarSolicitudes("VALE TIENE ESTADO NULO");
        }
   
    }

    private InfoValeDespacho getInfoValeDespacho_TbVale(TbVale tbVale) {
        InfoValeDespacho infoValeDespacho = new InfoValeDespacho();
        if (Parametro.IdTipoMedioDespachoT_CISTERNA_EPS.compare(tbVale.getIdTipoMedioDespachoT())) {
            infoValeDespacho.setCisternaEPS(tbVale.getPlacaCisterna());
            infoValeDespacho.setCisternaParticular("---");
        } else {
            infoValeDespacho.setCisternaParticular(tbVale.getPlacaCisterna() == null ? "---" : tbVale.getPlacaCisterna());
            infoValeDespacho.setCisternaEPS("---");
        }

        infoValeDespacho.setDescPozo(tbVale.getPozoDescripcion());
        infoValeDespacho.setEnumVale(tbVale.getNumVale() + " de " + tbVale.getTotalVales());
        infoValeDespacho.setIdCorrCompra(tbVale.getTbCompraVales().getIdCorrCompraVales());
        infoValeDespacho.setIdCorrVale(tbVale.getIdCorrVale());
        infoValeDespacho.setIdPozo(tbVale.getTbPozo().getIdCorrPozo());
        infoValeDespacho.setNombreCliente(tbVale.getIdCliente() + " - " + tbVale.getNombreCliente());
        infoValeDespacho.setVolumenDespacho(tbVale.getCantidadMetrosCubicos());
        infoValeDespacho.setCodigoMedidor(tbVale.getCodigoMedidor());
        infoValeDespacho.setVolumenInicial(tbVale.getLecturaInicial());
        infoValeDespacho.setVolumenFinal(tbVale.getLecturaFinal());
        String fechaRegistroVale = new Fecha(tbVale.getFechaGeneracion()).getFecha();
        infoValeDespacho.setFechaRegistroVale(fechaRegistroVale);
        String fechaVencimientoVale = new Fecha(tbVale.getFechaVencimiento()).getFecha();
        infoValeDespacho.setFechaVencimientoVale(fechaVencimientoVale);
        return infoValeDespacho;
    }

    @Override
    public void despacharValeAgua(long numCorrVale, int volumenInicial, int volumenFinal, String codigoMedidor, Date horaInicial, Date horaFinal, String observaciones, String nombreConductor, String dniConductor, Date fechaDespacho, String dniUsuarioDespachador, Boolean flagRegistroExterno) {
        Session s = null;
        Transaction tx = null;
        try {
            s = Sesion.getSesionComercial();
            tx = s.getTransaction();
            tx.begin();
            TbVale tbVale = tbValeFacadeLocal.find(s, numCorrVale);
            verificarTbVale_InfoValeDespacho(s, tbVale, dniUsuarioDespachador);
            //Verificamos fecha de vencimiento
            if (fechaDespacho.after(tbVale.getFechaVencimiento()))throw new ExceptionAdministrarSolicitudes("EL VALE NO PUEDE TENER FECHA DE DESPACHO POSTERIOR A SU FECHA DE VENCIMIENTO " + new Fecha(tbVale.getFechaVencimiento()).getFecha());            
            Date fechaActual = Calendar.getInstance().getTime();
            if (dniUsuarioDespachador != null && !dniUsuarioDespachador.isEmpty()) {
                TbUsuario tbUsuario = servicioUsuario.getUsuario(dniUsuarioDespachador);
                if (tbUsuario == null) throw new ExceptionAdministrarSolicitudes("USUARIO NO ENCONTRADO");                
                tbVale.setDespachadorDni(tbUsuario.getIdUsuario());
                tbVale.setDespachadorNombres(tbUsuario.getNombres() + tbUsuario.getNombreEntidad());
                tbVale.setDespachadorApPaterno(tbUsuario.getApellidoPaterno());
                tbVale.setDespachadorApMaterno(tbUsuario.getApellidoMaterno());
            } else {
                tbVale.setDespachadorDni(servicioUsuario.getDniUsuario());
                tbVale.setDespachadorNombres(servicioUsuario.getUsuario().getNombres() + servicioUsuario.getUsuario().getNombreEntidad());
                tbVale.setDespachadorApPaterno(servicioUsuario.getUsuario().getApellidoPaterno());
                tbVale.setDespachadorApMaterno(servicioUsuario.getUsuario().getApellidoMaterno());
            }
            tbVale.setDespachoFecha(fechaDespacho);
            tbVale.setFechaRegistroDespachoSistema(fechaActual);
            tbVale.setIdEstadoValeT(Parametro.idEstadoVale_CANJEADO.getVal());
            tbVale.setLecturaInicial(volumenInicial);
            tbVale.setLecturaFinal(volumenFinal);
            tbVale.setCodigoMedidor(codigoMedidor);
            tbVale.setDespachoHoraInicio(horaInicial);
            tbVale.setDespachoHoraFinal(horaFinal);
            tbVale.setObservaciones(observaciones);
            tbVale.setNombreApellidoConductor(nombreConductor);
            tbVale.setDniConductor(dniConductor);
//            tbValeFacadeLocal.edit(s, tbVale); // Con eso hay excepcion: Hibernate transaction not successfully started
            s.update(tbVale); //Para que funcione el roolback            

            if(tbValeFacadeLocal.todosValesAguaDespachados(s, tbVale.getTbCompraVales().getIdCorrCompraVales())){                
                //TODA LA DERIVACION Y COMPORTAMIENTO COMERCIAL SE AGRUPO EN 2 METODOS
                /*Long numSolicitud = tbValeFacadeLocal.obtenerNumeroSolicitudDesdeVale(s, tbVale.getIdCorrVale());
                TbSolicitudServicio tbSolicitudServicio = administrarSolicitudesDAOLocal.buscarSolicitudServicio(s, numSolicitud);
                TbSeguimientoSolicitudServicio tbSeguimientoSolicitudServicioUltimo = administrarSolicitudesDAOLocal.buscarUltimoSeguimientoSolicitudServicio(s, numSolicitud);
                String tareaActual = "SE DESPACHARON TODOS LOS VALES DE AGUA DE LA SOLICITUD N ° " + numSolicitud;
                if(!Parametro.IdAreaCas_Comercializacion.getVal().equals(tbSeguimientoSolicitudServicioUltimo.getIdAreaSiguienteT())){
                    TbSeguimientoSolicitudServicio tbSeguimientoSolicitudServicio = new TbSeguimientoSolicitudServicio();
                    tbSeguimientoSolicitudServicio.setTbSolicitudServicio(tbSolicitudServicio);
                    tbSeguimientoSolicitudServicio.setFechaTareaRealizada(fechaSistema);
                    tbSeguimientoSolicitudServicio.setIdAreaActualT(tbSeguimientoSolicitudServicioUltimo.getIdAreaSiguienteT());
                    tbSeguimientoSolicitudServicio.setTareaAreaActual(tareaActual);
                    tbSeguimientoSolicitudServicio.setIdAreaSiguienteT(Parametro.IdArea_COMERCIALIZACION.getVal());
                    tbSeguimientoSolicitudServicio.setTareaAreaSiguiente("INFORMAR A CLIENTE. (DERIVACION AUTOMÁTICA)");
                    tbSeguimientoSolicitudServicio.setFechaSeguimiento(fechaSistema);                        
                    tbSeguimientoSolicitudServicio.setIdUsuario(servicioUsuario.getDniUsuario());
                    s.save(tbSeguimientoSolicitudServicio);
//                    s.flush();
                    tbSeguimientoSolicitudServicioUltimo = tbSeguimientoSolicitudServicio;
                }

                TbSeguimientoSolicitudServicio tbSeguimientoSolicitudServicio = new TbSeguimientoSolicitudServicio();
                tbSeguimientoSolicitudServicio.setTbSolicitudServicio(tbSolicitudServicio);
                tbSeguimientoSolicitudServicio.setFechaTareaRealizada(fechaSistema);
                tbSeguimientoSolicitudServicio.setIdAreaActualT(tbSeguimientoSolicitudServicioUltimo.getIdAreaSiguienteT());
                tbSeguimientoSolicitudServicio.setTareaAreaActual("INFORMAR A CLIENTE. " + tareaActual);
                tbSeguimientoSolicitudServicio.setIdAreaSiguienteT(Parametro.IdArea_CLIENTE.getVal());
                tbSeguimientoSolicitudServicio.setTareaAreaSiguiente("ARCHIVAR SOLICITUD. (DERIVACIÓN AUTOMÁTICA)");
                tbSeguimientoSolicitudServicio.setFechaSeguimiento(fechaSistema);                        
                tbSeguimientoSolicitudServicio.setIdUsuario(servicioUsuario.getDniUsuario());        
                s.save(tbSeguimientoSolicitudServicio);                                
                //ACTUALIZA ESTADO DE SOLICITUDfechaSistema
                tbSolicitudServicio.setIdEstadoAtencionT(Parametro.IdEstadoAtencionSolicitudT_ATENDIDO.getVal());
                tbSolicitudServicio.setNumSeguimientoUlt(tbSeguimientoSolicitudServicio.getNumSeguimiento());
                tbSolicitudServicio.setFechaSeguimientoUlt(fechaSistema);
                s.update(tbSolicitudServicio);
                */                                
                // COMPORTAMIENTO COMERCIAL                
                /*if (tbSolicitudServicio.getTbSuministro() != null) {
                    TbComportamientoComercial comportamientoComercial = new TbComportamientoComercial();
                    comportamientoComercial.setDescripcion(tareaActual + ", POR USUARIO " + servicioUsuario.getDniUsuario() + " - " + servicioUsuario.getUsuarioLogueado());
                    comportamientoComercial.setFechaProceso(fechaSistema);
                    comportamientoComercial.setIdTipoAnexo(Parametro.IdAnexo_DESPACHO_TODOS_VALES_AGUA.getVal());
                    comportamientoComercial.setNumAnexo(String.valueOf(numSolicitud));
                    comportamientoComercial.setTbSuministro(tbSolicitudServicio.getTbSuministro());
                    comportamientoComercial.setIdUsuarioRegistro(servicioUsuario.getDniUsuario());
                    s.save(comportamientoComercial);
                }*/
                
                Long numSolicitud = tbValeFacadeLocal.obtenerNumeroSolicitudDesdeVale(s, tbVale.getIdCorrVale());
                TbSolicitudServicio tbSolicitudServicio = administrarSolicitudesDAOLocal.buscarSolicitudServicio(s, numSolicitud);
                String tareaActual = "SE DESPACHARON TODOS LOS VALES DE AGUA DE LA SOLICITUD N ° " + numSolicitud;
                administrarSolicitudesDAOLocal.derivarSolicitud(s, numSolicitud, fechaActual, tareaActual, Parametro.IdArea_CLIENTE.getVal(), null, flagRegistroExterno ? Parametro.idUsuarioSistema_USUARIO_APP_TF.getVal(): servicioUsuario.getDniUsuario());
                administrarSolicitudesDAOLocal.registrarComportamientoComercial(s, tbSolicitudServicio.getTbSuministro(), tareaActual, fechaActual, Parametro.IdAnexo_DESPACHO_TODOS_VALES_AGUA.getVal(), numSolicitud, flagRegistroExterno ? Parametro.idUsuarioSistema_USUARIO_APP_TF.getVal(): servicioUsuario.getDniUsuario());
            }
            tx.commit();
        } catch (RuntimeException ex) {            
            if (tx != null) tx.rollback();
            //verlog.warn("despacharValeAgua", ex);
            throw ex;
        }
        finally {
            Sesion.cerrarSession(s);
        }
    }   

    @Override
    public InfoValeDespacho buscarInfoValeDespacho(long numCorrVale, String dniUsuarioDespachador) {
        InfoValeDespacho infoValeDespacho = null;
        Session s = null;
        try {
            s = Sesion.getSesionComercial();
            TbVale tbVale = tbValeFacadeLocal.find(s, numCorrVale);
            verificarTbVale_InfoValeDespacho(s, tbVale, dniUsuarioDespachador);
            infoValeDespacho = getInfoValeDespacho_TbVale(tbVale);
        } finally {
            Sesion.cerrarSession(s);
        }
        return infoValeDespacho;
    }

    @Override
    public String buscarInfoZonal(long id_corr_vale) {
        String zonal = "";
        Session s = null;
        try {
            s = Sesion.getSesionComercial();
            zonal = valeMACDAOLocal.getZonal(s, id_corr_vale);
        } finally {
            Sesion.cerrarSession(s);
        }
        return zonal;
    }

    @Override
    public InfoSolicitudEmisionVales buscarInfoSolicitudVentaAgua(long numSolicitud) {
        InfoSolicitudEmisionVales isva = null;
        Collection<TbSolicitudDatosComplementarios> listTbSolicitudDatosComplementarios;
        String direccionCliente = "", tipoDocCliente = "";
        Session s = null;
        try {
            s = Sesion.getSesionComercial();
            TbSolicitudServicio tbSolicitudServicio = administrarSolicitudesDAOLocal.buscarSolicitudServicio(s, numSolicitud);
            if (tbSolicitudServicio == null) throw new ExceptionAdministrarSolicitudes("SOLICITUD DE SERVICIO NO ENCONTRADA");
            if (Parametro.IdEstadoAtencionSolicitudT_ANULADO.compare(tbSolicitudServicio.getIdEstadoAtencionT())) {
                throw new ExceptionAdministrarSolicitudes("SOLICITUD DE SERVICIO SE ENCUENTRA ANULADA");
            }
            listTbSolicitudDatosComplementarios = tbSolicitudServicio.getTbSolicitudDatosComplementariosCollection();

            for (TbSolicitudDatosComplementarios sdc : listTbSolicitudDatosComplementarios) {
                if (sdc.getTbSolicitudDatosComplementariosPK().getIdTipoComplementoSolicitudT().equals(Parametro.IdTipoComplementoSolicitudT_SOLICITANTE.getVal())) {
                    direccionCliente = sdc.getDireccion();
                    tipoDocCliente = Parametro.getTipoDocumento(sdc.getIdTipoDocumentoT()).getDescripcion();
                }
            }
            int idProvinciaU = Integer.parseInt(servicioUsuario.getUsuarioLogueadoProvincia());
            int idDistritoU = Integer.parseInt(servicioUsuario.getUsuarioLogueadoDistrito());
            if (idProvinciaU != 0) {
                if (idProvinciaU == tbSolicitudServicio.getIdProvincia()) {
                    if (idDistritoU != 0 && idDistritoU != tbSolicitudServicio.getIdDistrito()) {
                        throw new ExceptionAdministrarSolicitudes("LA EMISI&Oacute;N DE VALES DEBE REALIZARSE EN EL DISTRITO QUE SOLICIT&Oacute; EL SERVICIO");
                    }
                } else {
                    throw new ExceptionAdministrarSolicitudes("LA EMISI&Oacute;N DE VALES DEBE REALIZARSE EN LA PROVINCIA QUE SOLICIT&Oacute; EL SERVICIO");
                }
            }
            TbCompraVales tbCompraVales = getTbCompraValesSolicitudVentaAgua(s, tbSolicitudServicio);
            String idTipoPagoT = tbCompraVales.getIdTipoPagoT();
            Parametro tipoPagoVentaAgua = Parametro.getTipoPagoVentaAgua(idTipoPagoT);
            BigDecimal importeTotalCompraAgua = null;

            switch (tipoPagoVentaAgua) {
                case IdTipoPagoVentaAgua_CONTADO: {
                    importeTotalCompraAgua = tbCompraVales.getColateralImporteTotal();
                    break;
                }
                case IdTipoPagoVentaAgua_CREDITO: {
                    importeTotalCompraAgua = tbSolicitudServicio.getTotal();
                    break;
                }
                case IdTipoPagoVentaAgua_SIN_PAGO: {
                    importeTotalCompraAgua = BigDecimal.ZERO;
                    break;
                }
            }

            List<TO_ObjetoTipo> listaPozos = getListaPozosPorSolicitudVentaAgua(s, tbSolicitudServicio);
            TbCategoria tbCategoria = tbCompraVales.getTbCategoria();
            String idConceptoAbastecimientoT = tbCompraVales.getIdConceptoAbastecimientoT();
            String idMotivoVentaAguaT = tbCompraVales.getIdMotivoVentaAguaT();
            Parametro conceptoVentaAgua = Parametro.getConceptoVentaAgua(idConceptoAbastecimientoT);
            Parametro motivoVentaAgua = Parametro.getMotivoVentaAgua(idMotivoVentaAguaT);

            isva = new InfoSolicitudEmisionVales();
            isva.setNumSolicitud(numSolicitud);
            BigDecimal metrosCubicosComprados = tbCompraVales.getMetrosCubicosComprados().setScale(2, RoundingMode.HALF_EVEN);
            BigDecimal metrosCubicosPendientes = tbCompraVales.getMetrosCubicosPendientes().setScale(2, RoundingMode.HALF_EVEN);
            if (metrosCubicosPendientes.setScale(0, RoundingMode.HALF_EVEN).intValue() == 0) {
                isva.setExisteSaldo(false);
                metrosCubicosComprados = metrosCubicosComprados.setScale(0, RoundingMode.HALF_EVEN);
                metrosCubicosPendientes = metrosCubicosPendientes.setScale(0, RoundingMode.HALF_EVEN);
            } else {
                isva.setExisteSaldo(true);
            }
            isva.setCantidadCompra(metrosCubicosComprados);
            isva.setCantidadPendiente(metrosCubicosPendientes);
            if (tbCategoria != null) {
                isva.setIdCategoria(String.valueOf(tbCategoria.getIdCorrCategoria()));
                isva.setDescCategoria(tbCategoria.getAbreviatura());
            }
            String idTipoCompraAguaT = tbCompraVales.getIdTipoCompraAguaT();
            if (!tbCompraVales.getFlagRecupero() && Parametro.IdTipoCompraAgua_NO_MONETARIA.compare(idTipoCompraAguaT)) {
                List<TbZona> listaZona = servicioListas.getListaZona();
                List<TbVia> listaVia = servicioListas.getListaVia();
                int idProvincia = tbCompraVales.getIdProvincia();
                int idDistrito = tbCompraVales.getIdDistrito();
                String zonas = servicioFiltroListas.getZonas(listaZona, idProvincia, idDistrito);
                String vias = servicioFiltroListas.getVias(listaVia, idProvincia, idDistrito);
                isva.setNecesitaDestino(Boolean.TRUE);
                isva.setListaVias(vias);
                isva.setListaZonas(zonas);
            } else {
                isva.setNecesitaDestino(Boolean.FALSE);
                isva.setListaVias(null);
                isva.setListaZonas(null);
            }

            isva.setNumCompraVale(tbCompraVales.getIdCorrCompraVales());
            isva.setDescConceptoVenta(conceptoVentaAgua.getDescripcion());
            isva.setIdConceptoVenta(conceptoVentaAgua.getVal());
            isva.setDescMotivoVenta(motivoVentaAgua.getDescripcion());
            isva.setIdMotivoVenta(motivoVentaAgua.getVal());
            isva.setDescTipoPago(tipoPagoVentaAgua.getDescripcion());
            isva.setIdTipoPago(tipoPagoVentaAgua.getVal());
            isva.setFechaSolicitud(new Fecha(tbSolicitudServicio.getFecha()).getFecha());
            isva.setNombreCompleto(tbCompraVales.getNombreCliente());
            isva.setNumDocumentoSolicitante(tbCompraVales.getIdCliente());
            isva.setDescTipDocSolicitante(tipoDocCliente);
            if (tbCompraVales.getNumInscripcion() != null) {
                isva.setNumInscripcion(tbCompraVales.getNumInscripcion().longValue());
            }
            isva.setTotal(importeTotalCompraAgua);
            isva.setListaPozos(listaPozos);
            isva.setFecVencimientoVale(new Fecha(Fecha.obtenerfechaAPartirDeNumeroDeDias(servicioParametros.getDiasAddVencimientoVale())).getFecha());
            isva.setNumDiasVencimientoVale(servicioParametros.getDiasAddVencimientoVale());
            isva.setDireccion(direccionCliente);
            isva.setIdTipoMedioDespachoT(tbCompraVales.getIdTipoMedioDespachoT());
            isva.setPlacaCisterna(tbCompraVales.getPlacaCisterna());
            isva.setNumZona(tbCompraVales.getNumZona());
            isva.setNumVia(tbCompraVales.getNumVia());
            isva.setReferencia(tbCompraVales.getReferencia());
            setGuiaRemisionEnValesVtaAgua(isva, tbCompraVales);
        } finally {
            Sesion.cerrarSession(s);
        }
        return isva;
    }
    
    private void setGuiaRemisionEnValesVtaAgua(InfoSolicitudEmisionVales isva, TbCompraVales tbCompraVales){
        TO_ValeGuiaRemision guia = new TO_ValeGuiaRemision();
        guia.setLicenciaConducirTransporte(tbCompraVales.getNumLicenciaChofer());
        guia.setMarcaPlacaTransporte(tbCompraVales.getPlacaCisterna());
        guia.setRucTransportista(tbCompraVales.getIdChofer());
        guia.setDenominacionTransportista(Funciones.getNombreCompleto(tbCompraVales.getNombresChofer(), tbCompraVales.getApellidoPaternoChofer(), tbCompraVales.getApellidoMaternoChofer()));
        isva.setToGuiaRemision(guia);
    }

    @Override
    public TbCompraVales buscarTbCompraValesPorVale(long idCorrVale) {
        Session s = null;
        TbCompraVales tbCompraVales = null;
        try {
            s = Sesion.getSesionComercial();
            TbVale tbVale = tbValeFacadeLocal.find(s, idCorrVale);
            if (tbVale != null) tbCompraVales = tbVale.getTbCompraVales();
        } finally {
            Sesion.cerrarSession(s);
        }
        return tbCompraVales;
    }
    
    @Override
    public String buscarValesAImprimir(Long numSolicitud) throws Exception{
        Session s = null;
        String idsVales = "";
        try {
            s = Sesion.getSesionComercial();
            TbSolicitudServicio tbSolicitudServicio = administrarSolicitudesDAOLocal.buscarSolicitudServicio(s, numSolicitud);
            if (tbSolicitudServicio == null) {
                throw new ExceptionComercial(String.format("LA SOLICITUD DE SERVICIO %s NO EXISTE", numSolicitud));
            }
            TbCompraVales tbCompraVales = tbCompraValesFacadeLocal.buscarPorSolicitud(s, numSolicitud);
            if (tbCompraVales == null) {
                throw new ExceptionComercial(String.format("NO SE PUDO ENCONTRAR UNA VENTA DE AGUA ASOCIADA A LA SOLICITUD %s", numSolicitud));
            }
            List<TbVale> lista = new ArrayList<TbVale>(tbCompraVales.getTbValeCollection());
            Collections.sort(lista, new Comparator<TbVale>(){
                @Override
                public int compare(TbVale t, TbVale t1) {
                    return t.getIdCorrVale().compareTo(t1.getIdCorrVale());
                }                
            });
            if(!lista.isEmpty()){
                for(TbVale vale:lista){
                    idsVales += vale.getIdCorrVale() + ",";
                }
                idsVales = idsVales.substring(0, idsVales.lastIndexOf(","));
            }else{
                throw new ExceptionComercial(String.format("NO EXISTEN VALES EMITIDOS DE LA SOLICITUD DE VENTA DE AGUA N&deg; %s", numSolicitud));
            }
        } finally {
            Sesion.cerrarSession(s);
        }
        return idsVales;
    }

    @Override
    public void registrarEmisionVales(List<ObjetoRegistrarEmisionVales> listorev) {
        Session s = null;
        Transaction tx = null;
        try {
            s = Sesion.getSesionComercial();
            tx = s.getTransaction();
            tx.begin();
            if (listorev == null || listorev.isEmpty()) throw new ExceptionAdministrarSolicitudes("NO HAY VALES AGREGADOS PARA EMITIR");
            ObjetoRegistrarEmisionVales orev = listorev.get(0);

            TbCompraVales tbCompraVales = tbCompraValesFacadeLocal.find(s, orev.getNumCompraVale());
            BigDecimal importeTotalCompraAgua = null;
            if (tbCompraVales == null) {
                throw new ExceptionAdministrarSolicitudes("COMPRA VALE " + orev.getNumCompraVale() + " NO EXISTE");
            } else {
                String idTipoPagoT = tbCompraVales.getIdTipoPagoT();
                Parametro tipoPagoVentaAgua = Parametro.getTipoPagoVentaAgua(idTipoPagoT);

                switch (tipoPagoVentaAgua) {
                    case IdTipoPagoVentaAgua_CONTADO: {
                        importeTotalCompraAgua = tbCompraVales.getColateralImporteTotal();
                        break;
                    }
                    case IdTipoPagoVentaAgua_CREDITO: {
                        TbSolicitudServicio tbSolicitudServicio = tbCompraVales.getTbSolicitudServicio();
                        importeTotalCompraAgua = tbSolicitudServicio.getTotal();
                        break;
                    }
                    case IdTipoPagoVentaAgua_SIN_PAGO: {
                        importeTotalCompraAgua = BigDecimal.ZERO;
                        break;
                    }
                    default:
                        throw new ExceptionAdministrarSolicitudes("TIPO DE PAGO DE LA VENTA DE AGUA GRAU NO DEFINIDO");
                }
            }

            TbUsuario usuario = servicioUsuario.getUsuario();
            int cantidadValesActual = tbCompraVales.getCantidadVales();
            BigDecimal metrosCubicosPendientes = tbCompraVales.getMetrosCubicosPendientes();
            BigDecimal metrosCubicosDespachados = tbCompraVales.getMetrosCubicosDespachados();
            BigDecimal dif = null;
            BigDecimal cantidadVales = null;
            BigDecimal cantidadTotalM3 = BigDecimal.ZERO;
//            BigDecimal importeTotalVale = null;
            BigDecimal importeXMetroCubico = (importeTotalCompraAgua.divide(tbCompraVales.getMetrosCubicosComprados(), 2, RoundingMode.HALF_EVEN));
//            boolean valesIguales = orev.isValesIguales();
            /*if(valesIguales){
             cantidadVales = BigDecimal.valueOf(orev.getCantidadVales());
             cantidadM3 = BigDecimal.valueOf(orev.getCantidadM3());                
             //                dif = metrosCubicosPendientes.add(BigDecimal.valueOf(0.25)).subtract(cantidadM3.multiply(cantidadVales));
             dif = metrosCubicosPendientes.subtract(cantidadM3.multiply(cantidadVales));
             cantidadM3 = metrosCubicosPendientes.divide(cantidadVales, 2, RoundingMode.HALF_EVEN);
             orev.setCantM3(cantidadM3);
             importeTotalVale = (cantidadM3.multiply(importeXMetroCubico));
             orev.setImporteTotalVale(importeTotalVale);
             metrosCubicosDespachados = metrosCubicosDespachados.add(cantidadM3.multiply(cantidadVales));
             metrosCubicosPendientes = metrosCubicosPendientes.subtract(cantidadM3.multiply(cantidadVales));
             listorev.set(0, orev);
             }else{
             cantidadVales=BigDecimal.valueOf(listorev.size());
             for(ObjetoRegistrarEmisionVales obj:listorev){
             obj.setCantM3(BigDecimal.valueOf(obj.getCantidadM3()));
             cantidadM3=cantidadM3.add(obj.getCantM3());   
             obj.setImporteTotalVale(obj.getCantM3().multiply(importeXMetroCubico));
             }
             dif=metrosCubicosPendientes.subtract(cantidadM3);
             metrosCubicosDespachados = metrosCubicosDespachados.add(cantidadM3);
             metrosCubicosPendientes = metrosCubicosPendientes.subtract(cantidadM3);
             //                dif=metrosCubicosPendientes.add(BigDecimal.valueOf(0.25)).subtract(cantidadM3);
            
             }*/
            cantidadVales = BigDecimal.valueOf(listorev.size());
            for (ObjetoRegistrarEmisionVales obj : listorev) {
                cantidadTotalM3 = cantidadTotalM3.add(obj.getCantidadM3());
//                obj.setImporteTotalVale(obj.getim.getCantM3().multiply(importeXMetroCubico));
            }
            dif = metrosCubicosPendientes.subtract(cantidadTotalM3);
            metrosCubicosDespachados = metrosCubicosDespachados.add(cantidadTotalM3);
            metrosCubicosPendientes = metrosCubicosPendientes.subtract(cantidadTotalM3);
//                dif=metrosCubicosPendientes.add(BigDecimal.valueOf(0.25)).subtract(cantidadM3);
            if (dif.intValue() < 0) {
                throw new ExceptionAdministrarSolicitudes("SALDO INSUFICIENTE PARA CUBRIR LA OPERACION");
            }
            boolean necesitaDestino = false;
            if (!tbCompraVales.getFlagRecupero() && Parametro.IdTipoCompraAgua_NO_MONETARIA.compare(tbCompraVales.getIdTipoCompraAguaT())) {
                if (orev.getNumViaDestino() == null && orev.getNumZonaDestino() == null && orev.getReferenciaDestino() == null) {
                    throw new ExceptionAdministrarSolicitudes("SE DEBE ESPECIFICAR AL MENOS UN DATO DEL DESTINO DEL AGUA");
                }
                necesitaDestino = Boolean.TRUE;
            }
            Date date = Calendar.getInstance().getTime();
            Date fecVencimientoVale;
            StringBuilder idCorrValesGenerados = new StringBuilder();
            int i = 0;
            for (ObjetoRegistrarEmisionVales objREV : listorev) {
                TbVale tbVale = new TbVale();
                tbVale.setCantidadMetrosCubicos(objREV.getCantidadM3());
                tbVale.setDniUsuario(usuario.getIdUsuario());
                tbVale.setFechaGeneracion(date);
                // parametro + dia actual     (se parametrizo)
                fecVencimientoVale = Fecha.obtenerfechaAPartirDeNumeroDeDias(objREV.getNumDiasFechaVencimiento());
                tbVale.setFechaVencimiento(fecVencimientoVale);
                tbVale.setIdCliente(tbCompraVales.getIdCliente());
                TbPozo tbPozo = s.createNamedQuery("TbPozo.findByIdCorrPozo", TbPozo.class)
                		.setParameter("idCorrPozo", objREV.getIdPozo())
                		.uniqueResultOptional()
                		.orElse(null);

                
                
                
                tbVale.setTbPozo(tbPozo);
                tbVale.setIdDistrito(tbCompraVales.getIdDistrito());
                tbVale.setIdEstadoValeT(Parametro.idEstadoVale_EMITIDO.getVal());
                tbVale.setIdProvincia(tbCompraVales.getIdProvincia());
                tbVale.setIdTipoDespachoAguaT(tbCompraVales.getIdMotivoVentaAguaT());
                tbVale.setIdTipoDocumentoT(tbCompraVales.getIdTipoDocumentoT());
                tbVale.setIdTipoMedioDespachoT(objREV.getIdMedioDespacho());
                tbVale.setImporteTotalVale(objREV.getImporteTotalVale());
                tbVale.setImporteXMetroCubico(importeXMetroCubico);
                tbVale.setNombreCliente(tbCompraVales.getNombreCliente());
                tbVale.setNombreUsuario(usuario.getNombreCalculado());
                if (objREV.getNumInscripcion() != null) {
                    tbVale.setNumInscripcion(BigInteger.valueOf(objREV.getNumInscripcion()));
                }
                tbVale.setNumVale(cantidadValesActual + (i + 1));
                tbVale.setPlacaCisterna(objREV.getPlacaCisterna());
                tbVale.setPozoDescripcion(objREV.getDescPozo());
                tbVale.setTbCompraVales(tbCompraVales);
                tbVale.setTotalVales(cantidadValesActual + cantidadVales.intValue());
//                tbValeFacadeLocal.create(s, tbVale);
                s.persist(tbVale);

                //Guardar guia de remision - por cada vale se registra una guia de remision
                TO_ValeGuiaRemision tvgr = objREV.getToValeGuiaRemision();
                TbValeGuiaRemision tbValeGuiaRemision = new TbValeGuiaRemision();
                tbValeGuiaRemision.setIdMotivoTrasladoAguaT(tvgr.getIdMotivoTrasladoAguaT());
                tbValeGuiaRemision.setFechaTramite(new Fecha(tvgr.getFechaTramite()).getDate());
                tbValeGuiaRemision.setDestinatario(tvgr.getDestinatario());
                tbValeGuiaRemision.setRuc(tvgr.getRuc());
                tbValeGuiaRemision.setDocIdentidad(tvgr.getDocIdentidad());
                tbValeGuiaRemision.setPuntoPartida(tvgr.getPuntoPartida());
                tbValeGuiaRemision.setPuntoLlegada(tvgr.getPuntoLlegada());
                tbValeGuiaRemision.setFlagOtroMotivoTrasladoAgua(tvgr.isFlagOtroMotivoTrasladoAgua());
                tbValeGuiaRemision.setOtroMotivoTrasladoAgua(tvgr.getOtroMotivoTrasladoAgua());
                tbValeGuiaRemision.setCantidadBien(tvgr.getCantidadBien());
                tbValeGuiaRemision.setRucTransportista(tvgr.getRucTransportista());
                tbValeGuiaRemision.setDenominacionTransportista(tvgr.getDenominacionTransportista());
                tbValeGuiaRemision.setMarcaPlacaTransporte(tvgr.getMarcaPlacaTransporte());
                tbValeGuiaRemision.setLicenciaConducirTransporte(tvgr.getLicenciaConducirTransporte());
                tbValeGuiaRemision.setTbVale(new TbVale(tbVale.getIdCorrVale()));
                s.persist(tbValeGuiaRemision);

                //retorna los id de los vales para la impresion del vale
                if (i == 0) {
                    idCorrValesGenerados.append(tbVale.getIdCorrVale());
                } else {
                    idCorrValesGenerados.append(",").append(tbVale.getIdCorrVale());
                }

                if (necesitaDestino == true) {
                    int nDatos = 0;
                    TbValeDestino tbValeDestino = new TbValeDestino();
                    tbValeDestino.setIdCorrVale(tbVale.getIdCorrVale());
                    tbValeDestino.setTbVale(tbVale);                    
                    if (objREV.getNumZonaDestino() != null){
                        tbValeDestino.setTbZona(new TbZona(objREV.getNumZonaDestino()));
                        tbValeDestino.setIdTipoDestinoValeT(Parametro.IdTipoDestinoVale_ZONA.getVal());
                        nDatos++;
                    }
                    if (objREV.getNumViaDestino() != null) {
                        tbValeDestino.setTbVia(new TbVia(objREV.getNumViaDestino()));
                        tbValeDestino.setIdTipoDestinoValeT(Parametro.IdTipoDestinoVale_VIA.getVal());
                        nDatos++;
                    }
                    if(objREV.getReferenciaDestino()!=null && ! objREV.getReferenciaDestino().isEmpty()){
                        tbValeDestino.setReferencia(objREV.getReferenciaDestino());
                        tbValeDestino.setIdTipoDestinoValeT(Parametro.IdTipoDestinoVale_REFERENCIA.getVal());
                        nDatos++;
                    }
                    if(nDatos > 1)tbValeDestino.setIdTipoDestinoValeT(Parametro.IdTipoDestinoVale_MIXTO.getVal());
                    s.persist(tbValeDestino);
                }
                i++;
            }

            listorev.get(0).setIdCorrValesGenerados(idCorrValesGenerados.toString());
            tbCompraVales.setCantidadVales(cantidadValesActual + cantidadVales.intValue());
            tbCompraVales.setMetrosCubicosDespachados(metrosCubicosDespachados);
            tbCompraVales.setMetrosCubicosPendientes(metrosCubicosPendientes);
            s.merge(tbCompraVales);
            tx.commit();
        } catch (HibernateException ex) {
            if (tx != null) {
                tx.rollback();
            }
            verlog.warn("registrarEmisionVales", ex);
        } catch (ParseException ex) {
            if (tx != null) {
                tx.rollback();
            }
            verlog.warn("registrarEmisionVales", ex);
        } finally {
            Sesion.cerrarSession(s);
        }
    }

    @Override
    public TO_DatosDespachoAgua buscarDatosPozoADespachar(Long idCorrPozo) {
        Session s = null;
        TO_DatosDespachoAgua toDespachoAgua = null;
        try {
            s = Sesion.getSesionComercial();
            TbPozo tbPozo = tbPozoFacadeLocal.find(s, idCorrPozo);
            if (tbPozo == null) {
                throw new ExceptionComercial("NO EXISTE POZO DE AGUA");
            }
            int idProvinciaU = Integer.parseInt(servicioUsuario.getUsuarioLogueadoProvincia());
            int idDistritoU = Integer.parseInt(servicioUsuario.getUsuarioLogueadoDistrito());
            if (idProvinciaU != 0) {
                if (idProvinciaU == tbPozo.getIdProvincia()) {
                    if (idDistritoU != 0 && idDistritoU != tbPozo.getIdDistrito()) {
                        throw new ExceptionComercial("LA LIQUIDACI&Oacute;N DEL DESPACHO DE AGUA DEBE REALIZARSE EN EL DISTRITO QUE PERTENECE EL POZO");
                    }
                } else {
                    throw new ExceptionComercial("LA LIQUIDACI&Oacute;N DEL DESPACHO DE AGUA DEBE REALIZARSE EN LA PROVINCIA QUE PERTENECE EL POZO");
                }
            }
            List<TbVale> listVales = tbValeFacadeLocal.obtenerValesADespachar(s, idCorrPozo, servicioUsuario.getDniUsuario());
            if (listVales == null || listVales.isEmpty()) {
                throw new ExceptionComercial("NO TIENE DESPACHOS DE AGUA POR LIQUIDAR EN EL POZO " + tbPozo.getDescripcion());
            }
            TbUsuario tbUsuario = servicioUsuario.getUsuario();
            toDespachoAgua = new TO_DatosDespachoAgua();
            toDespachoAgua.setIdCorrPozo(tbPozo.getIdCorrPozo());
            toDespachoAgua.setDescPozo(tbPozo.getDescripcion());
            toDespachoAgua.setDniDespachador(servicioUsuario.getDniUsuario());
            toDespachoAgua.setNombreDespachador(tbUsuario.getApellidoPaterno() + " " + tbUsuario.getApellidoMaterno() + " " + tbUsuario.getNombres());
            toDespachoAgua.setLecturaInicial(listVales.get(0).getLecturaInicial());
            toDespachoAgua.setLecturaFinal(listVales.get(listVales.size() - 1).getLecturaFinal());
            toDespachoAgua.setNumDespachos(listVales.size());
        } finally {
            Sesion.cerrarSession(s);
        }
        return toDespachoAgua;
    }

    @Override
    public TO_DatosDespachoAgua liquidarDespachosDeAgua(Long idCorrPozo) {
        Session s = null;
        Transaction tx = null;
        TO_DatosDespachoAgua toDespachoAgua = null;
        try {
            s = Sesion.getSesionComercial();
            tx = s.beginTransaction();
            tx.begin();
            TbPozo tbPozo = tbPozoFacadeLocal.find(s, idCorrPozo);
            if (tbPozo == null) {
                throw new ExceptionComercial("NO EXISTE POZO DE AGUA");
            }
            int idProvinciaU = Integer.parseInt(servicioUsuario.getUsuarioLogueadoProvincia());
            int idDistritoU = Integer.parseInt(servicioUsuario.getUsuarioLogueadoDistrito());
            if (idProvinciaU != 0) {
                if (idProvinciaU == tbPozo.getIdProvincia()) {
                    if (idDistritoU != 0 && idDistritoU != tbPozo.getIdDistrito()) {
                        throw new ExceptionComercial("LA LIQUIDACI&Oacute;N DEL DESPACHO DE AGUA DEBE REALIZARSE EN EL DISTRITO QUE PERTENECE EL POZO");
                    }
                } else {
                    throw new ExceptionComercial("LA LIQUIDACI&Oacute;N DEL DESPACHO DE AGUA DEBE REALIZARSE EN LA PROVINCIA QUE PERTENECE EL POZO");
                }
            }
            List<TbVale> listVales = tbValeFacadeLocal.obtenerValesADespachar(s, idCorrPozo, servicioUsuario.getDniUsuario());
            if (listVales == null || listVales.isEmpty()) {
                throw new ExceptionComercial("NO TIENE DESPACHOS DE AGUA POR LIQUIDAR EN EL POZO " + tbPozo.getDescripcion());
            }
            //liquidando vales
            for (TbVale objVale : listVales) {
                objVale.setFlagLiquidado(Boolean.TRUE);
                s.update(objVale);
            }
            TbUsuario tbUsuario = servicioUsuario.getUsuario();
            toDespachoAgua = new TO_DatosDespachoAgua();
            toDespachoAgua.setIdCorrPozo(tbPozo.getIdCorrPozo());
            toDespachoAgua.setDescPozo(tbPozo.getDescripcion());
            toDespachoAgua.setDniDespachador(servicioUsuario.getDniUsuario());
            toDespachoAgua.setNombreDespachador(tbUsuario.getApellidoPaterno() + " " + tbUsuario.getApellidoMaterno() + " " + tbUsuario.getNombres());
            toDespachoAgua.setLecturaInicial(listVales.get(0).getLecturaInicial());
            toDespachoAgua.setLecturaFinal(listVales.get(listVales.size() - 1).getLecturaFinal());
            toDespachoAgua.setNumDespachos(listVales.size());
            tx.commit();
        } catch (HibernateException re) {
            if (tx != null) {
                tx.rollback();
            }
            verlog.warn("liquidarDespachosDeAgua", re);
        } finally {
            Sesion.cerrarSession(s);
        }
        return toDespachoAgua;
    }

    @Override
    public List<TableBeanBinding_RecuperosPendientes> buscarListaRecuperosPendientes(int idProvincia, int idDistrito) {
        Session s = null;
        List<TableBeanBinding_RecuperosPendientes> lista = null;
        try {
            s = Sesion.getSesionComercial();
            verlog.debug("buscarListaRecuperosPendientes PROVINCIA " + idProvincia);
            verlog.debug("buscarListaRecuperosPendientes DISTRITO " + idDistrito);

            Query<TableBeanBinding_RecuperosPendientes> q = null;
            q = s.createNamedQuery("TableBeanBinding_RecuperosPendientes.getRecuperosPendientes", TableBeanBinding_RecuperosPendientes.class);
            q.setParameter(1, idProvincia);
            q.setParameter(2, idDistrito);
            lista = q.list();
        } finally {
            Sesion.cerrarSession(s);
        }

        return lista;
    }

    @Override
    public List<RecuperoMasivoVentaAgua> buscarListaRecuperosMasivoPendientes(int idProvincia, int idDistrito, int idCiclo) throws Exception {
        Session s = null;
        List<RecuperoMasivoVentaAgua> lista = null;
        try {
            s = Sesion.getSesionComercial();
            Query<RecuperoMasivoVentaAgua> q = null;
            q = s.createNamedQuery("RecuperoMasivoVentaAgua.getRecuperosPendientesMasivo", RecuperoMasivoVentaAgua.class);
            q.setParameter(1, idProvincia);
            q.setParameter(2, idDistrito);
            q.setParameter(3, idCiclo);
            
            lista = q.list();
        } finally {
            Sesion.cerrarSession(s);
        }

        return lista;
    }

    @Override
    public Long getNGuiaRemision() throws Exception {
        Session s = null;

        long nreg = 0;
        try {
            s = Sesion.getSesionComercial();
            Query<Long> query = s.createNativeQuery("select * from f_getNGuiaRemision()", Long.class);
            
            nreg = query.uniqueResultOptional()
                		.orElse(-1L) + 1;
            
        } finally {
            Sesion.cerrarSession(s);
        }
        return nreg;
    }

    public void ejecutarRecuperoMasivo(List<Long> listSuministros) throws Exception {
        Session s = null;
        Transaction tx = null;
        try {
            s = Sesion.getSesionComercial();
            tx = s.beginTransaction();
            tx.begin();
            for (long suministro : listSuministros) {
                List<TbCompraVales> listaTbCompraVales = null;
                listaTbCompraVales = tbCompraValesFacadeLocal.buscarPorNumInscripcionSinRecuperar(s, suministro);
                for (TbCompraVales tbCompraVales : listaTbCompraVales) {
                    if (tbCompraVales == null) throw new ExceptionComercial("NO SE PUDO ENCONTRAR UNA VENTA CON CODIGO " + tbCompraVales.getIdCorrCompraVales());
                    if (!tbCompraVales.getFlagRecupero()) throw new ExceptionComercial("VENTA " + tbCompraVales.getIdCorrCompraVales() + " NO NECESITA SER RECUPERADA");
                    if (tbCompraVales.isFlagRecuperoRecuperado()) throw new ExceptionComercial("VENTA " + tbCompraVales.getIdCorrCompraVales() + " YA HA SIDO RECUPERADA");
                    TbCargosSuministro tbCargosSuministro = getTbCargosSuministroDesdeVentaAgua(s, tbCompraVales);
                    tbCompraVales.setFlagRecuperoRecuperado(true);
                    s.persist(tbCargosSuministro);
                    s.flush();
                    s.merge(tbCompraVales);
                }
            }
            tx.commit();
        } catch (HibernateException re) {
            if (tx != null) {
                tx.rollback();
            }
            throw re;
        } finally {
            Sesion.cerrarSession(s);
        }
    }

    private class CategoriaTarifaVenta {

        private TbAmbitoTarifarioTarifa tbAmbitoTarifarioTarifa;
        private TbCategoria tbCategoria;

        public CategoriaTarifaVenta() {
        }

        public CategoriaTarifaVenta(TbAmbitoTarifarioTarifa tbAmbitoTarifarioTarifa, TbCategoria tbCategoria) {
            this.tbAmbitoTarifarioTarifa = tbAmbitoTarifarioTarifa;
            this.tbCategoria = tbCategoria;
        }

        public TbAmbitoTarifarioTarifa getTbAmbitoTarifarioTarifa() {
            return tbAmbitoTarifarioTarifa;
        }

        public TbCategoria getTbCategoria() {
            return tbCategoria;
        }

        public void setTbAmbitoTarifarioTarifa(TbAmbitoTarifarioTarifa tbAmbitoTarifarioTarifa) {
            this.tbAmbitoTarifarioTarifa = tbAmbitoTarifarioTarifa;
        }

        public void setTbCategoria(TbCategoria tbCategoria) {
            this.tbCategoria = tbCategoria;
        }
    }
    
    @Override
    public List<TO_ObjetoTipo> pozosHabilitadosByProvinciaDistrito(Integer idProvincia, Integer idDistrito) {
        List<TO_ObjetoTipo> listaPozos = null;
        Session s = null;
        try {
            s = Sesion.getSesionComercial();
            List<TbPozo> listaTbPozos = tbPozoFacadeLocal.buscarPorLocalidadHabilitados(s, idProvincia, idDistrito);
            verlog.debug(listaTbPozos.toString());
            listaPozos = Utiles_Convert_Entidad_TO.convierteListaPozosATO(listaTbPozos);
            if (listaPozos == null || listaPozos.isEmpty()) {
                TbDistrito tbDistrito = servicioListas.buscarDistrito(idProvincia, idDistrito);
                throw new ExceptionAdministrarSolicitudes("NO SE ENCONTRARON POZOS HABILITADOS EN " + tbDistrito.getTbProvincia().getDescripcionProvincia() + " - " + tbDistrito.getDescripcionDistrito());
            }
        } finally {
            Sesion.cerrarSession(s);
        }
        return listaPozos;
    }
}