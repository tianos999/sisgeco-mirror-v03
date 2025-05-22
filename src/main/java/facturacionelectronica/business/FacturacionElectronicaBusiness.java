/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package facturacionelectronica.business;

import comercial.dao.entity.TbServicioFacadeLocal;
import comercial.entity.TbAsientosInterface;
import comercial.entity.TbComportamientoComercial;
import comercial.entity.TbComprobantePago;
import comercial.entity.TbComprobantePagoDetalle;
import comercial.entity.TbConceptos;
import comercial.entity.TbCuentaCorriente;
import comercial.entity.TbCuentaCorrienteDetalle;
import comercial.entity.TbCuotaPagoCredito;
import comercial.entity.TbRespuestaOseSunat;
import comercial.entity.TbRespuestaOseSunatPK;
import comercial.entity.TbSeguimientoSolicitudServicio;
import comercial.entity.TbServicio;
import comercial.entity.TbSolicitudServicio;
import comercial.entity.TbSuministro;
import comercial.entity.TbUbigeo;
import comercial.helper.Parametro;
import comercial.helper.Sesion;
import contabilidad.dao.AdministrarAsientosContabilidadDAO;
import exceptions.ExceptionComercial;
import exceptions.ExceptionFactElectronica;
import facturacionelectronica.dao.FacturacionElectronicaDAO;
import helper.Fecha;
import helper.Funciones;
import java.io.File;
import java.math.BigDecimal;
import java.text.ParseException;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.hibernate.Query;
import org.hibernate.Session;
import org.hibernate.Transaction;
import org.hibernate.criterion.Expression;
import org.springframework.beans.factory.annotation.Autowired;
import pojo.CuotaPagoCredito;
import pojo.DatosComprobantePagoElectronico;
import pojo.ServicioSolicitado;
import seguridad.servicios.ServicioUsuario;
import servicio.ServicioParametros;
import to.TO_ComprobantePago;
import to.TO_RespuestaOseSunat;

/**
 *
 * @author jacostap
 */
public class FacturacionElectronicaBusiness {

    @Autowired
    private FacturacionElectronicaDAO facturacionElectronicaDAO;

    @Autowired
    private ServicioUsuario servicioUsuario;

    @Autowired
    private ServicioParametros servicioParametros;

    @Autowired
    private TbServicioFacadeLocal tbServicioFacade;

    private AdministrarAsientosContabilidadDAO administrarAsientosContabilidadDAO;

    private String directorioSunat;

    private final String EXTENSION_CABECERA_BOLETA_FACTURA = ".CAB";
    private final String EXTENSION_CABECERA_NOTA = ".NOT";
    private final String EXTENSION_ANULADOS = ".CBA";
    private final String EXTENSION_DETALLE = ".DET";
    private final String EXTENSION_TRIBUTOS = ".TRI";
    private final String EXTENSION_LEYENDA = ".LEY";

    public FacturacionElectronicaBusiness() {

    }

    public AdministrarAsientosContabilidadDAO getAdministrarAsientosContabilidadDAO() {
        return administrarAsientosContabilidadDAO;
    }

    public void setAdministrarAsientosContabilidadDAO(AdministrarAsientosContabilidadDAO administrarAsientosContabilidadDAO) {
        this.administrarAsientosContabilidadDAO = administrarAsientosContabilidadDAO;
    }

    public String getDirectorioSunat() {
        return directorioSunat;
    }

    public void setDirectorioSunat(String directorioSunat) {
        this.directorioSunat = directorioSunat;
    }

    public String registrarComprobantePagoElect(DatosComprobantePagoElectronico datosComprobante) throws Exception {
        Session s = null;
        TbComprobantePago tbComprobantePago;
        String dataCompCreado = null;
        Transaction tx = null;
        boolean esTotalNotaValido;
        try {
            s = Sesion.getSesionComercial();
            tx = s.beginTransaction();
            tx.begin();
            tbComprobantePago = obtenerComprobantePago(datosComprobante, s);
            if (tbComprobantePago.esNota()) {
                System.out.println("A");
                if (tbComprobantePago.getTbComprobantePago() != null) {
                    System.out.println("tbComprobantePago.getIdCorrComprobanteAfectado(: " + tbComprobantePago.getTbComprobantePago().getIdCorrComprobante());
                }
                //System.out.println("tbComprobantePago.getIdCorrComprobanteAfectado(: " + tbComprobantePago.getIdCorrComprobanteAfectado());
                System.out.println("tbComprobantePago.getIdCorrComprobante(): " + tbComprobantePago.getIdCorrComprobante());
                esTotalNotaValido = esTotalNotaValido(tbComprobantePago, s);
                System.out.println("esTotalNotaValido(tbComprobantePago, s): " + esTotalNotaValido);
                if (tbComprobantePago.getTbComprobantePago() != null && esTotalNotaValido) {
                    //if (tbComprobantePago.getIdCorrComprobanteAfectado()!= null && tbComprobantePago.getIdCorrComprobante() != null && esTotalNotaValido(tbComprobantePago, s)) {
                    s.save(tbComprobantePago);
                    agregandoCuotaPagoCreditoParaNC(tbComprobantePago, s);
                    facturacionElectronicaDAO.actualizarComprobanteAfectadoPorNota(tbComprobantePago, s);
                } else if (tbComprobantePago.getTbComprobantePago() == null || tbComprobantePago.getIdCorrComprobante() == null) {
                    //} else if (tbComprobantePago.getIdCorrComprobanteAfectado() == null || tbComprobantePago.getIdCorrComprobante() == null) {
                    s.save(tbComprobantePago);
                } else {
                    throw new ExceptionFactElectronica("EL TOTAL DEL COMPROBANTE ES MENOR AL TOTAL EN NOTA");
                }
            } else {
               s.save(tbComprobantePago);
            }
            List<TbComprobantePagoDetalle> listaComprobantePagoDetalle = (List<TbComprobantePagoDetalle>) tbComprobantePago.getTbComprobantePagoDetalleCollection();
            registrarAsientoContableComprobantePago(s, tbComprobantePago, listaComprobantePagoDetalle);
            registrarEmisionComprobantePago_CuentaCorriente(s, tbComprobantePago);
            registroComportamientoComercialRegistrarComprobantePago(s, tbComprobantePago);
            registrarSeguimientoSolicitudFacturaElectronica(s, tbComprobantePago);
            s.flush();
            tx.commit();
            dataCompCreado = tbComprobantePago.getIdCorrComprobante() + "," + tbComprobantePago.getReccolSerie() + "," + tbComprobantePago.getReccolCodigo();
        } catch (Exception e) {
            if (tx != null) {
                tx.rollback();
            }
            throw e;
        } finally {
            Sesion.cerrarSession(s);
        }

        return dataCompCreado;
    }

    private Boolean esTotalNotaValido(TbComprobantePago tbComprobantePago, Session s) throws ExceptionFactElectronica {
        Boolean resp = Boolean.TRUE;
        BigDecimal totalComprobante;
        if (tbComprobantePago.getTbComprobantePago() != null) {
            BigDecimal totalNota = facturacionElectronicaDAO.obtenerTotalEnNota(tbComprobantePago.getTbComprobantePago().getIdCorrComprobante(), s);
            //BigDecimal totalNota = facturacionElectronicaDAO.obtenerTotalEnNota(tbComprobantePago.getIdCorrComprobanteAfectado(), s);
        //    System.out.println("totalNota: " + totalNota);
            if (totalNota != null) {
                totalNota = totalNota.add(tbComprobantePago.getTotalPendiente());
                System.out.println("tbComprobantePago.getTotalPendiente(): " + tbComprobantePago.getTotalPendiente());
                totalComprobante = facturacionElectronicaDAO.obtenerTotalComprobante(tbComprobantePago.getTbComprobantePago().getIdCorrComprobante(), s);
                //totalComprobante = facturacionElectronicaDAO.obtenerTotalComprobante(tbComprobantePago.getIdCorrComprobanteAfectado(), s);
                System.out.println("totalComprobante: " + totalComprobante);
                if (totalNota.compareTo(totalComprobante) == 1) {
                    throw new ExceptionFactElectronica("IMPORTE TOTAL DE NOTAS: S/. " + totalNota + ", ES MAYOR AL IMPORTE DE LA FACTURA ELECTRÓNICA: S/. " + totalComprobante + ". YA NO PUEDE GENERARLE MÁS NOTAS DE CRÉDITO");
                }
            }
        }
        return resp;
    }

    public TO_ComprobantePago buscarDatosComprobantePagoElect(String serie, String numero, Boolean incluirServicios, String[] idsTipoDocumento) throws RuntimeException {
        Session s = null;
        TO_ComprobantePago tocp = null;
        try {
            s = Sesion.getSesionComercial();
            tocp = facturacionElectronicaDAO.buscarDatosComprobantePagoElect(serie, numero, incluirServicios, idsTipoDocumento, s);
            if (tocp == null) {
                throw new ExceptionFactElectronica("DOCUMENTO NO ENCONTRADO");
            }
        } finally {
            Sesion.cerrarSession(s);
        }
        return tocp;
    }

    public List<TO_ComprobantePago> buscarComprobantesPagoElect(String serie, String numero, String numDocum, String cliente, String[] idsTipoDocumenro) throws RuntimeException {
        Session s = null;
        List<TO_ComprobantePago> lista = null;
        try {
            s = Sesion.getSesionComercial();
            lista = facturacionElectronicaDAO.buscarComprobantesPagoElect(serie, numero, numDocum, cliente, idsTipoDocumenro, s);
            if (lista.isEmpty()) {
                throw new ExceptionFactElectronica("NO SE ENCONTRARON DOCUMENTOS");
            }
        } finally {
            Sesion.cerrarSession(s);
        }
        return lista;
    }

    public List<TO_ComprobantePago> obtenerComprobantesRangoFechas(Date fechaInicio, Date fechaFin) {
        Session s = null;
        List<TO_ComprobantePago> lista = null;
        try {
            s = Sesion.getSesionComercial();
            lista = facturacionElectronicaDAO.obtenerComprobantesRangoFechas(fechaInicio, fechaFin, s);
            if (lista.isEmpty()) {
                throw new ExceptionFactElectronica("NO SE ENCONTRARON DOCUMENTOS");
            }
        } finally {
            Sesion.cerrarSession(s);
        }
        return lista;
    }

    public String generarArchivosParaSunat(List<TO_ComprobantePago> comprobantes) throws Exception {
        Session s = null;
        String rutaSunat;
        try {
            s = Sesion.getSesionComercial();
            rutaSunat = directorioSunat + Fecha.getFechaHoraBanco(new Date()) + "/";
            if ((new File(rutaSunat)).mkdir()) {
                generarArchivosSunat(comprobantes, rutaSunat, s);
                facturacionElectronicaDAO.marcarCompArchGenerado(obtenerIdsComprobantes(comprobantes), s);
            } else {
                throw new ExceptionFactElectronica("ERROR AL CREAR DIRECTORIO DE SUNAT");
            }
        } finally {
            Sesion.cerrarSession(s);
        }
        return rutaSunat;
    }

    public TO_ComprobantePago obtenerTOComprobantePago(Long idComprobantePago) throws Exception {
        TbComprobantePago tbComprobantePago = null;
        TO_ComprobantePago tO_ComprobantePago = null;
        Session s = null;
        try {
            s = Sesion.getSesionComercial();
            tbComprobantePago = this.facturacionElectronicaDAO.buscarComprobantePago(s, idComprobantePago);
            if (tbComprobantePago != null) {
                tO_ComprobantePago = new TO_ComprobantePago();
                tO_ComprobantePago.setId(tbComprobantePago.getIdCorrComprobante());
                tO_ComprobantePago.setIdTipoComprobante(tbComprobantePago.getIdTipoComprobanteT());
                tO_ComprobantePago.setSerie(tbComprobantePago.getReccolSerie());
                tO_ComprobantePago.setNumero(tbComprobantePago.getReccolCodigo());
            }
        } finally {
            Sesion.cerrarSession(s);
        }
        return tO_ComprobantePago;
    }

    public String generarArchivosRecibosServicioPublicoParaSunat(Integer idTipoEnvio, String idTipoComprobanteEnviar, String fechaInicio, String fechaFin, String fechaEmision, Integer periodoAnio, Integer periodoMes) throws Exception {
        Session s = null;
        String rutaSunat;
        Fecha objetoFechaParaFormateo;
        String fechaFormateadaParaNombreDirectorio;
        String fechaFormateadaParaNombreArchivo;
        try {
            s = Sesion.getSesionComercial();
            fechaFormateadaParaNombreDirectorio = Fecha.getFechaHoraBanco(new Date());
            if (fechaInicio != null && !idTipoComprobanteEnviar.equalsIgnoreCase("1")) {
                objetoFechaParaFormateo = new Fecha(fechaInicio, Fecha.DATE_FORMAT_SIMPLE);
            } else if (fechaEmision != null && idTipoComprobanteEnviar.equalsIgnoreCase("1")) {
                objetoFechaParaFormateo = new Fecha(fechaEmision, Fecha.DATE_FORMAT_SIMPLE);
            } else {
                objetoFechaParaFormateo = new Fecha();
            }

            fechaFormateadaParaNombreArchivo = Fecha.getFechaBanco(objetoFechaParaFormateo.getDate());
            rutaSunat = directorioSunat + "RECIBOS" + fechaFormateadaParaNombreDirectorio + "/";
            if ((new File(rutaSunat)).mkdir()) {
                List<String> estructuraEnvio = null;
                if (idTipoEnvio == 1) {
                    estructuraEnvio = this.facturacionElectronicaDAO.obtenerEstructuraEnvioServiciosPublicos(s, idTipoComprobanteEnviar, fechaInicio, fechaFin, fechaEmision, periodoAnio, periodoMes);
                    if (estructuraEnvio == null) {
                        throw new ExceptionFactElectronica("NO HAY RECIBOS PARA GENERAR ARCHIVO");
                    }
                    Funciones.escribirArchivo(estructuraEnvio, rutaSunat, obtenerNombreArchivoReciboServicioPublico(idTipoEnvio, 1, fechaFormateadaParaNombreArchivo), Boolean.FALSE);
                } else {
                    estructuraEnvio = this.facturacionElectronicaDAO.obtenerEstructuraEnvioBajaServiciosPublicos(s, idTipoComprobanteEnviar, fechaInicio, fechaFin, fechaEmision, periodoAnio, periodoMes);
                    if (estructuraEnvio == null) {
                        throw new ExceptionFactElectronica("NO HAY RECIBOS PARA GENERAR ARCHIVO");
                    }
                    Funciones.escribirArchivo(estructuraEnvio, rutaSunat, obtenerNombreArchivoReciboServicioPublico(idTipoEnvio, 1, fechaFormateadaParaNombreArchivo), Boolean.FALSE);
                }
                String mensajeConfirmacion = facturacionElectronicaDAO.marcarFlagArchivoGeneradoRecibosServiciosPublicos(s, idTipoComprobanteEnviar, fechaInicio, fechaFin, fechaEmision, periodoAnio, periodoMes);
                System.out.println("*********mensajeConfirmacion: " + mensajeConfirmacion);
            } else {
                throw new ExceptionFactElectronica("ERROR AL CREAR DIRECTORIO DE SUNAT");
            }
        } finally {
            Sesion.cerrarSession(s);
        }
        return rutaSunat;
    }

    private String obtenerNombreArchivoReciboServicioPublico(Integer idTipoEnvio, Integer numeroArchivo, String fechaFormateadaParaNombreArchivo) {
        return servicioParametros.getRuc_empresa() + "-" + (idTipoEnvio == 1 ? "SP" : "AC") + "-" + fechaFormateadaParaNombreArchivo + "-" + numeroArchivo + ".txt";
    }

    private List<Long> obtenerIdsComprobantes(List<TO_ComprobantePago> comprobantes) {
        List<Long> ids = new ArrayList<Long>();
        for (TO_ComprobantePago comp : comprobantes) {
            ids.add(comp.getId());
        }
        return ids;
    }

    private void generarArchivosSunat(List<TO_ComprobantePago> comprobantes, String rutaSunat, Session s) throws Exception {
        for (TO_ComprobantePago comp : comprobantes) {
            if (!comp.esAnulado()) {
                generarComprobante(comp, rutaSunat, s);
            } else {
                generarDocumentoAnulado(comp, rutaSunat, s);
            }
        }
    }

    private void generarComprobante(TO_ComprobantePago comp, String rutaSunat, Session s) throws Exception {
        String extension;
        String linea;
        if (comp.esFactura() || comp.esBoleta()) {
            extension = EXTENSION_CABECERA_BOLETA_FACTURA;
            linea = facturacionElectronicaDAO.obtenerCabeceraComprobantePago(s, comp.getId());
        } else {
            extension = EXTENSION_CABECERA_NOTA;
            linea = facturacionElectronicaDAO.obtenerCabeceraComprobantePagoNota(s, comp.getId());
        }
        Funciones.escribirArchivo(linea, rutaSunat, obtenerNombreArchivo(comp, extension), Boolean.FALSE);
        generarDetalle(comp, rutaSunat, s);
        generarLeyenda(comp, rutaSunat, s);
        generarTributos(comp, rutaSunat, s);
    }

    private void generarDocumentoAnulado(TO_ComprobantePago comp, String ruta, Session s) throws Exception {
        Funciones.escribirArchivo(facturacionElectronicaDAO.obtenerComunicacionBajaComprobantePago(s, comp.getId()), ruta, obtenerNombreArchivoAnulado(), Boolean.FALSE);
    }

    private void generarDetalle(TO_ComprobantePago comp, String ruta, Session s) throws Exception {
        Funciones.escribirArchivo(facturacionElectronicaDAO.obtenerDetalleComprobantePago(s, comp.getId()), ruta, obtenerNombreArchivo(comp, EXTENSION_DETALLE), Boolean.FALSE);
    }

    private void generarTributos(TO_ComprobantePago comp, String ruta, Session s) throws Exception {
        Funciones.escribirArchivo(facturacionElectronicaDAO.obtenerTributoComprobantePago(s, comp.getId()), ruta, obtenerNombreArchivo(comp, EXTENSION_TRIBUTOS), Boolean.FALSE);
    }

    private void generarLeyenda(TO_ComprobantePago comp, String ruta, Session s) throws Exception {
        Funciones.escribirArchivo(facturacionElectronicaDAO.obtenerLeyendaComprobantePago(s, comp.getId()), ruta, obtenerNombreArchivo(comp, EXTENSION_LEYENDA), Boolean.FALSE);
    }

    private String obtenerNombreArchivo(TO_ComprobantePago comp, String extension) {
        return servicioParametros.getRuc_empresa() + "-" + comp.getIdTipoComprobante() + "-" + comp.getSerie() + "-" + comp.getNumero() + extension;
    }

    private String obtenerNombreArchivoAnulado() {
        return servicioParametros.getRuc_empresa() + "-" + Fecha.getFechaBanco(new Date()) + "-" + "001" + EXTENSION_ANULADOS;
    }

    private String obtenerSerieComprobante(DatosComprobantePagoElectronico datosComprobante, TbComprobantePago tbComprobantePago) {
        String serie;
        if (tbComprobantePago.esNotaCredito()) {
            serie = datosComprobante.esDocumAfectadoBoleta() ? servicioParametros.getSerie_nota_credito_electronica_boleta_venta() : servicioParametros.getSerie_nota_credito_electronica_factura();
        } else if (tbComprobantePago.esNotaDebito()) {
            serie = datosComprobante.esDocumAfectadoBoleta() ? servicioParametros.getSerie_nota_debito_electronica_boleta_venta() : servicioParametros.getSerie_nota_debito_electronica_factura();
        } else if (tbComprobantePago.esBoleta()) {
            serie = servicioParametros.getSerie_boleta_venta_electronica();
        } else {
            serie = servicioParametros.getSerie_factura_electronica();
        }
        return serie;
    }

    private TbComprobantePago obtenerComprobantePago(DatosComprobantePagoElectronico datosComprobante, Session s) throws Exception {
        TbComprobantePago tbComprobantePago = new TbComprobantePago();
        BigDecimal montoBrutoComprobante;
        tbComprobantePago.setIdCliente(datosComprobante.getIdCliente());
        tbComprobantePago.setAnioFacturacion(Calendar.getInstance().get(Calendar.YEAR));
        tbComprobantePago.setDireccionCompleta(datosComprobante.getDireccionCliente());
        tbComprobantePago.setFechaEmision(Calendar.getInstance().getTime());
        tbComprobantePago.setIdTipoDocumentoT(datosComprobante.getIdTipoDocumentoCliente());

        tbComprobantePago.setReccolVerificacion("01");
        tbComprobantePago.setIdEstadoReciboT(Parametro.idEstadoReciboFE_PENDIENTE.getShort());
        tbComprobantePago.setIdDistritoGeneracion(datosComprobante.getIdDistritoGenera());
        tbComprobantePago.setIdProvinciaGeneracion(datosComprobante.getIdProvinciaGenera());
        tbComprobantePago.setIdTipoComprobanteT(datosComprobante.getIdTipoComprobante());
        tbComprobantePago.setReccolSerie(obtenerSerieComprobante(datosComprobante, tbComprobantePago));
        tbComprobantePago.setReccolCodigo(facturacionElectronicaDAO.getSiguienteCodComprobantePago(s, tbComprobantePago.getReccolSerie()));
        tbComprobantePago.setIdUsuarioGeneracion(servicioUsuario.getDniUsuario());
        tbComprobantePago.setIgvCalculado(datosComprobante.getIgv());
        tbComprobantePago.setIgvUtilizado(datosComprobante.getIgvUtilizado());
        System.out.println("datosComprobante.getIdComprobanteAfectado(): " + datosComprobante.getIdComprobanteAfectado());
        tbComprobantePago.setTbComprobantePago(datosComprobante.getIdComprobanteAfectado() == null ? null : (TbComprobantePago) s.get(TbComprobantePago.class, datosComprobante.getIdComprobanteAfectado()));
        //tbComprobantePago.setIdCorrComprobanteAfectado(datosComprobante.getIdComprobanteAfectado());
        if (datosComprobante.getNumSolicitud() != null) {
            TbSolicitudServicio tbSolicitudServicio = (TbSolicitudServicio) s.getNamedQuery("TbSolicitudServicio.findByNumSolicitud")
                    .setLong("numSolicitud", datosComprobante.getNumSolicitud())
                    .uniqueResult();
            if (tbSolicitudServicio == null) {
                throw new ExceptionFactElectronica("SOLICITUD DE SERVICIO N° " + datosComprobante.getNumSolicitud() + " NO ENCONTRADA.");
            }
            Parametro param = Parametro.getEstadoAtencionSolicitud(tbSolicitudServicio.getIdEstadoAtencionT());
            if (param == null) {
                throw new ExceptionFactElectronica("ESTADO DE ATENCIÓN DE SOLICITUD DE SERVICIO N° " + datosComprobante.getNumSolicitud() + " NO ENCONTRADO.");
            }
            switch (param) {
                case IdEstadoAtencionSolicitudT_RECEPCIONADO:
                case IdEstadoAtencionSolicitudT_ESPERA_DOCUMENTOS:
                    break;
                default:
                    throw new ExceptionFactElectronica("NO SE PUEDE ASIGNAR SOLICITUD DE SERVICIO N° " + datosComprobante.getNumSolicitud() + " A FACTURA ELECTRÓNICA. ESTADO ACTUAL DE SOLICITUD DE SERVICO ES : " + param.getDescripcion());
            }
            TbComprobantePago tbComprobantePagoConSolicitudServicio = (TbComprobantePago) s.getNamedQuery("TbComprobantePago.findByNumSolicitud")
                    .setLong("numSolicitud", datosComprobante.getNumSolicitud())
                    .uniqueResult();
            if (tbComprobantePagoConSolicitudServicio != null) {
                String numeroFactura = tbComprobantePagoConSolicitudServicio.getReccolSerie() + "-" + tbComprobantePagoConSolicitudServicio.getReccolCodigo();
                throw new ExceptionFactElectronica("SOLICITUD DE SERVICIO N° " + datosComprobante.getNumSolicitud() + " YA ESTÁ ASIGNADA A LA FACTURA ELECTRÓNICA N° " + numeroFactura);
            }
            tbComprobantePago.setNumSolicitud(tbSolicitudServicio.getNumSolicitud());
            tbComprobantePago.setIdAreaSiguienteT(tbSolicitudServicio.getIdAreaSiguienteT());
        }
        if (tbComprobantePago.esNota()) {
            tbComprobantePago.setIdMotivoT(datosComprobante.getIdMotivoNota());
            tbComprobantePago.setDescripcionMotivoNota(datosComprobante.getDescripcionMotivo());
            if (tbComprobantePago.getTbComprobantePago() != null) {
                tbComprobantePago.setIdTipoOperacionT(tbComprobantePago.getTbComprobantePago().getIdTipoOperacionT());
            } else {
                tbComprobantePago.setIdTipoOperacionT(Parametro.IdTipoOperacionComprobanteElectronico_VENTA_INTERNA.getVal());
            }

        } else {
            tbComprobantePago.setIdTipoOperacionT(datosComprobante.getIdTipoOperacion());
        }
        tbComprobantePago.setMesFacturacion(Calendar.getInstance().get(Calendar.MONTH) + 1);
        tbComprobantePago.setNombreCompletoCliente(datosComprobante.getNombreCompletoCliente());
        tbComprobantePago.setTotalPendiente(datosComprobante.getTotal());
        tbComprobantePago.setNumInscripcion(datosComprobante.getNumInscripcion());
        if(datosComprobante.getNumInscripcion() != null) {
            TbSuministro tbSuministro = (TbSuministro)s.getNamedQuery("TbSuministro.findByNumInscripcion")
                    .setLong("numInscripcion", datosComprobante.getNumInscripcion())
                    .uniqueResult();
            if(tbSuministro == null){
                throw new ExceptionFactElectronica("SUMINISTRO NO ENCONTRADO");
            }
            tbComprobantePago.setIdProvinciaGeneracion(tbSuministro.getIdProvincia());
            tbComprobantePago.setIdDistritoGeneracion(tbSuministro.getIdDistrito());
        }
        tbComprobantePago.setTbUbigeo(new TbUbigeo(datosComprobante.getIdUbigeo()));
        tbComprobantePago.setFlagSujetoDetraccion(datosComprobante.getEsSujetoDetraccion());
        tbComprobantePago.setFlagEsPagoCredito(datosComprobante.getEsPagoCredito());

        tbComprobantePago.setTbComprobantePagoDetalleCollection(obtenerDetalleComprobante(datosComprobante, tbComprobantePago, s));
        if (datosComprobante.getEsPagoCredito()) {
            tbComprobantePago.setFechaVencimiento(Fecha.getDate(datosComprobante.getFechaVencimiento()));
            tbComprobantePago.setTbCuotaPagoCreditoCollection(obtenerCuotasComprobante(datosComprobante, tbComprobantePago));
        } else {
            tbComprobantePago.setFechaVencimiento(new Date());
        }
        montoBrutoComprobante = tbComprobantePago.getMontoPendiente().add(tbComprobantePago.getMontoPendienteNoImponible()).add(tbComprobantePago.getIgvCalculado());
        tbComprobantePago.setRedondeo(tbComprobantePago.getTotalPendiente().subtract(montoBrutoComprobante));
        System.out.println("tbComprobantePago: " + tbComprobantePago.toString());
        return tbComprobantePago;
    }

    private List<TbComprobantePagoDetalle> obtenerDetalleComprobante(DatosComprobantePagoElectronico datosComprobante, TbComprobantePago tbComprobantePago, Session s) {
        List<TbComprobantePagoDetalle> detalle = new ArrayList<TbComprobantePagoDetalle>(1);
        TbComprobantePagoDetalle tbComprobantePagoDetalle;
        TbConceptos tbConcepto;
        BigDecimal montoUni, cantidad;
        Map<Character, BigDecimal> montosPen = new HashMap<Character, BigDecimal>();
        montosPen.put('I', BigDecimal.ZERO); // Monto imponible
        montosPen.put('N', BigDecimal.ZERO); // Monto no imponible
        Character keyMontoPen;
        BigDecimal igv = new BigDecimal(datosComprobante.getIgvUtilizado());
        for (ServicioSolicitado servicio : datosComprobante.getListaServicios()) {
            TbServicio tbServicio = (TbServicio) s.getNamedQuery("TbServicio.findByNumServicio").setInteger("numServicio", servicio.getNumServicio()).uniqueResult();
            if (tbServicio == null) {
                throw new ExceptionFactElectronica("SERVICIO N° " + servicio.getNumServicio() + " NO ENCONTRADO.");
            }
            tbComprobantePagoDetalle = new TbComprobantePagoDetalle();
            tbConcepto = tbServicioFacade.obtenerConceptoDeServicio(s, servicio.getNumServicio());
            cantidad = new BigDecimal(servicio.getCantidad());
            montoUni = servicio.getCosto();
            keyMontoPen = tbConcepto.getImponible() ? 'I' : 'N';

            tbComprobantePagoDetalle.setCantidad(cantidad);
            tbComprobantePagoDetalle.setConceptoCargo(tbServicio.getDescripcion() + ", " + servicio.getObservacion());
            tbComprobantePagoDetalle.setIdConcepto(tbConcepto.getIdConcepto());
            tbComprobantePagoDetalle.setImponible(tbConcepto.getImponible());

            tbComprobantePagoDetalle.setIgvUtilizadoConcepto(datosComprobante.getIgvUtilizado());
            tbComprobantePagoDetalle.setMontoUnitario(montoUni);
            tbComprobantePagoDetalle.setMontoTotal(cantidad.multiply(montoUni));

            montosPen.put(keyMontoPen, montosPen.get(keyMontoPen).add(tbComprobantePagoDetalle.getMontoTotal()));

            tbComprobantePagoDetalle.setIgvCalculadoConcepto(tbConcepto.getImponible() ? cantidad.multiply(montoUni).multiply(igv) : BigDecimal.ZERO);
            tbComprobantePagoDetalle.setTbComprobantePago(tbComprobantePago);
            tbComprobantePagoDetalle.setNumServicio(servicio.getNumServicio());
            if (tbConcepto.getImponible()) {
                tbComprobantePagoDetalle.setIdTipoAfectacionIgv(Parametro.idTipoAfectacionIGV_FE_GRAVADO_OPERACION_ONEROSA.getVal());
            } else {
                tbComprobantePagoDetalle.setIdTipoAfectacionIgv(Parametro.idTipoAfectacionIGV_FE_INAFECTO_OPERACION_ONEROSA.getVal());
            }
            detalle.add(tbComprobantePagoDetalle);
        }

        tbComprobantePago.setMontoPendiente(montosPen.get('I'));
        tbComprobantePago.setMontoPendienteNoImponible(montosPen.get('N'));

        return detalle;
    }

    private List<TbCuotaPagoCredito> obtenerCuotasComprobante(DatosComprobantePagoElectronico datosComprobante, TbComprobantePago tbComprobantePago) throws ParseException {
        List<TbCuotaPagoCredito> cuotas = new ArrayList<TbCuotaPagoCredito>(1);
        TbCuotaPagoCredito tbCuotaPagoCredito;

        for (CuotaPagoCredito cuota : datosComprobante.getListaCuotas()) {
            tbCuotaPagoCredito = new TbCuotaPagoCredito();
            tbCuotaPagoCredito.setFechaCuota(Fecha.getDate(cuota.getFechaCuota()));
            tbCuotaPagoCredito.setMontoCuota(cuota.getMontoCuota());
            tbCuotaPagoCredito.setNumCuota(cuota.getNumCouta());
            tbCuotaPagoCredito.setTbComprobantePago(tbComprobantePago);
            cuotas.add(tbCuotaPagoCredito);
        }
        return cuotas;
    }

    private void registrarAsientoContableComprobantePago(Session s, TbComprobantePago tbComprobantePago, List<TbComprobantePagoDetalle> listaComprobantePagoDetalle) throws Exception {
        String docuSerieOri = null;
        String docuNumeroOri = null;
        String docuVerificacionOri = null;
        String tipoReciboOrigen = null;
        Integer idProvinciaCancelado = null;
        Integer idDistritoCancelado = null;
        Integer idTipoDocumentoSustento = null;
        Integer idMomentoAsientoContable = null;
        Boolean esNota = Boolean.FALSE;
        String tipoComprobanteOriginal = null;
        Integer anioOrigen = null;
        Integer mesOrigen = null;
        Long numAsientoContableGenerado = administrarAsientosContabilidadDAO.insertarNumeroAsientoContable(s);
        if (tbComprobantePago.esFactura()) {
            idTipoDocumentoSustento = Parametro.idTipoDocumentoSustentoFELEC_ASIENTOS_CONTABLES.getInt();
            idMomentoAsientoContable = Parametro.idMomento_FACT_ELECTRONICA_ASIENTOS_CONTABLES.getInt();
        } else if (tbComprobantePago.esNotaCredito()) {
            idTipoDocumentoSustento = Parametro.idTipoDocumentoSustentoNCELEC_ASIENTOS_CONTABLES.getInt();
            idMomentoAsientoContable = Parametro.idMomento_NC_ELECTRONICA_ASIENTOS_CONTABLES.getInt();
            esNota = Boolean.TRUE;
        } else if (tbComprobantePago.esNotaDebito()) {
            idTipoDocumentoSustento = Parametro.idTipoDocumentoSustentoNDELEC_ASIENTOS_CONTABLES.getInt();
            idMomentoAsientoContable = Parametro.idMomento_ND_ELECTRONICA_ASIENTOS_CONTABLES.getInt();
            esNota = Boolean.TRUE;
        } else if (tbComprobantePago.esBoleta()) {
            idTipoDocumentoSustento = Parametro.idTipoDocumentoSustentoBVELEC_ASIENTOS_CONTABLES.getInt();
            idMomentoAsientoContable = Parametro.idMomento_BV_ELECTRONICA_ASIENTOS_CONTABLES.getInt();
        }
        if (esNota) {
            if (tbComprobantePago.getTbComprobantePago() != null) {
                Long idCorrComprobanteAfectado = tbComprobantePago.getTbComprobantePago().getIdCorrComprobante();
                //Long idCorrComprobanteAfectado = tbComprobantePago.getIdCorrComprobanteAfectado();
                if (idCorrComprobanteAfectado != null) {
                    //Long idCorr = tbComprobantePago.getTbComprobantePago().getIdCorrComprobante();                
                    //TbComprobantePago tbComprobantePagoOriginal = (TbComprobantePago) s.getNamedQuery("TbComprobantePago.findByIdCorrComprobante").setLong("idCorrComprobante", tbComprobantePago.getIdCorrComprobanteAfectado()).uniqueResult();
                    TbComprobantePago tbComprobantePagoOriginal = (TbComprobantePago) s.getNamedQuery("TbComprobantePago.findByIdCorrComprobante").setLong("idCorrComprobante", idCorrComprobanteAfectado).uniqueResult();
                    if (tbComprobantePagoOriginal == null) {
                        throw new ExceptionFactElectronica("NOTA HA GENERAR NO TIENE COMPROBANTE AFECTADO");
                    }
                    docuSerieOri = tbComprobantePagoOriginal.getReccolSerie();
                    docuNumeroOri = tbComprobantePagoOriginal.getReccolCodigo();
                    docuVerificacionOri = tbComprobantePagoOriginal.getReccolVerificacion();
                    anioOrigen = tbComprobantePagoOriginal.getAnioFacturacion();
                    mesOrigen = tbComprobantePagoOriginal.getMesFacturacion();
                    tipoComprobanteOriginal = tbComprobantePagoOriginal.getIdTipoComprobanteT();
                    if (tipoComprobanteOriginal.equals(Parametro.idTipoComprobanteFE_FACTURA.getVal())) {
                        tipoReciboOrigen = Parametro.IdTipoReciboT_FACTURA_ELECTRONICA.getVal();
                    }
                    if (tipoComprobanteOriginal.equals(Parametro.idTipoComprobanteFE_BOLETA_VENTA.getVal())) {
                        tipoReciboOrigen = Parametro.IdTipoReciboT_BV_ELECTRONICA.getVal();
                    }
                }
            }
        }
        boolean esConceptoConCuentaContableDieciSeis = Boolean.FALSE;
        for (TbComprobantePagoDetalle tbComprobantePagoDetalle : listaComprobantePagoDetalle) {
            TbConceptos tbConcepto = (TbConceptos) s.getNamedQuery("TbConceptos.findByIdConcepto").setLong("idConcepto", tbComprobantePagoDetalle.getIdConcepto()).uniqueResult();
            if (tbConcepto == null) {
                throw new ExceptionFactElectronica("CONCEPTO N° " + tbComprobantePagoDetalle.getIdConcepto() + " NO ENCONTRADO");
            }
            esConceptoConCuentaContableDieciSeis = esConceptoConCuentaContableDieciSeis(s, tbConcepto.getIdConcepto(), idMomentoAsientoContable);
            administrarAsientosContabilidadDAO.guardarAsientoContable(s, tbConcepto.getIdConcepto(), tbComprobantePagoDetalle.getCantidad().doubleValue(), idTipoDocumentoSustento, new Fecha(tbComprobantePago.getFechaEmision()).getAnio(), new Fecha(tbComprobantePago.getFechaEmision()).getMes() + 1, tbComprobantePago.getReccolSerie(), tbComprobantePago.getReccolCodigo(), tbComprobantePago.getReccolVerificacion(), idMomentoAsientoContable, tbComprobantePagoDetalle.getMontoUnitario(), tbComprobantePago.getIdProvinciaGeneracion(), tbComprobantePago.getIdDistritoGeneracion(), tbComprobantePago.getNumInscripcion(), docuSerieOri, docuNumeroOri, docuVerificacionOri, tipoReciboOrigen, numAsientoContableGenerado, idProvinciaCancelado, idDistritoCancelado, anioOrigen, mesOrigen, null, null, null);
        }
        if (esConceptoConCuentaContableDieciSeis) {
            // Insertando igv
            administrarAsientosContabilidadDAO.guardarAsientoContable(s, Parametro.IdConcepto_IGV.getInt(), 1, idTipoDocumentoSustento, new Fecha(tbComprobantePago.getFechaEmision()).getAnio(), new Fecha(tbComprobantePago.getFechaEmision()).getMes() + 1, tbComprobantePago.getReccolSerie(), tbComprobantePago.getReccolCodigo(), tbComprobantePago.getReccolVerificacion(), idMomentoAsientoContable, tbComprobantePago.getIgvCalculado(), tbComprobantePago.getIdProvinciaGeneracion(), tbComprobantePago.getIdDistritoGeneracion(), tbComprobantePago.getNumInscripcion(), docuSerieOri, docuNumeroOri, docuVerificacionOri, tipoReciboOrigen, numAsientoContableGenerado, idProvinciaCancelado, idDistritoCancelado, anioOrigen, mesOrigen, null, Parametro.numCuentaContableMomentoEmision_IGV_CTA_DIECISEIS.getDescripcion(), null);
            // Insertando redondeo
            administrarAsientosContabilidadDAO.guardarAsientoContable(s, Parametro.IdConcepto_REDONDEO.getInt(), 1, idTipoDocumentoSustento, new Fecha(tbComprobantePago.getFechaEmision()).getAnio(), new Fecha(tbComprobantePago.getFechaEmision()).getMes() + 1, tbComprobantePago.getReccolSerie(), tbComprobantePago.getReccolCodigo(), tbComprobantePago.getReccolVerificacion(), idMomentoAsientoContable, tbComprobantePago.getRedondeo().abs(), tbComprobantePago.getIdProvinciaGeneracion(), tbComprobantePago.getIdDistritoGeneracion(), tbComprobantePago.getNumInscripcion(), docuSerieOri, docuNumeroOri, docuVerificacionOri, tipoReciboOrigen, numAsientoContableGenerado, idProvinciaCancelado, idDistritoCancelado, anioOrigen, mesOrigen, null, Parametro.numCuentaContableMomentoEmision_REDONDEO_CTA_DIECISEIS.getDescripcion(), null);
        } else {
            // Insertando igv
            administrarAsientosContabilidadDAO.guardarAsientoContable(s, Parametro.IdConcepto_IGV.getInt(), 1, idTipoDocumentoSustento, new Fecha(tbComprobantePago.getFechaEmision()).getAnio(), new Fecha(tbComprobantePago.getFechaEmision()).getMes() + 1, tbComprobantePago.getReccolSerie(), tbComprobantePago.getReccolCodigo(), tbComprobantePago.getReccolVerificacion(), idMomentoAsientoContable, tbComprobantePago.getIgvCalculado(), tbComprobantePago.getIdProvinciaGeneracion(), tbComprobantePago.getIdDistritoGeneracion(), tbComprobantePago.getNumInscripcion(), docuSerieOri, docuNumeroOri, docuVerificacionOri, tipoReciboOrigen, numAsientoContableGenerado, idProvinciaCancelado, idDistritoCancelado, anioOrigen, mesOrigen, null, Parametro.numCuentaContableMomentoEmision_IGV_CTA_DOCE.getDescripcion(), null);
            // Insertando redondeo
            administrarAsientosContabilidadDAO.guardarAsientoContable(s, Parametro.IdConcepto_REDONDEO.getInt(), 1, idTipoDocumentoSustento, new Fecha(tbComprobantePago.getFechaEmision()).getAnio(), new Fecha(tbComprobantePago.getFechaEmision()).getMes() + 1, tbComprobantePago.getReccolSerie(), tbComprobantePago.getReccolCodigo(), tbComprobantePago.getReccolVerificacion(), idMomentoAsientoContable, tbComprobantePago.getRedondeo().abs(), tbComprobantePago.getIdProvinciaGeneracion(), tbComprobantePago.getIdDistritoGeneracion(), tbComprobantePago.getNumInscripcion(), docuSerieOri, docuNumeroOri, docuVerificacionOri, tipoReciboOrigen, numAsientoContableGenerado, idProvinciaCancelado, idDistritoCancelado, anioOrigen, mesOrigen, null, Parametro.numCuentaContableMomentoEmision_REDONDEO_CTA_DOCE.getDescripcion(), null);
        }
    }

    private boolean esConceptoConCuentaContableDieciSeis(Session s, long idConcepto, int idMomentoAsientoContable) {
        boolean esConceptoConCuentaContableDieciSeis = Boolean.FALSE;
        String dieciSeis = "16";
        List<TbAsientosInterface> listaAsientosInterface = s.createCriteria(TbAsientosInterface.class
        )
                .add(Expression.eq("tbConceptos.idConcepto", idConcepto)).list();
        if (listaAsientosInterface != null && listaAsientosInterface.size() > 0) {
            for (TbAsientosInterface temp : listaAsientosInterface) {
                if (idMomentoAsientoContable == temp.getTbAsientosInterfacePK().getIdMomento()) {
                    String cuentaContable = "";
                    if (idMomentoAsientoContable == Parametro.idMomento_COBRANZA_ASIENTOS_CONTABLES.getInt() || idMomentoAsientoContable == Parametro.idMomento_NC_ELECTRONICA_ASIENTOS_CONTABLES.getInt()) {
                        cuentaContable = temp.getNroCuentaHaber();
                    } else {
                        cuentaContable = temp.getNroCuentaDebe();
                    }
                    String substringCuentaContable = cuentaContable.substring(0, 2);
                    if (substringCuentaContable.compareTo(dieciSeis) == 0) {
                        esConceptoConCuentaContableDieciSeis = Boolean.TRUE;
                    }
                }
            }
        }
        return esConceptoConCuentaContableDieciSeis;
    }

    public void registrarEmisionComprobantePago_CuentaCorriente(Session s, TbComprobantePago tbComprobantePago) throws RuntimeException {
        Date now = tbComprobantePago.getFechaEmision();
        Long numInscripcion = tbComprobantePago.getNumInscripcion();
        Integer idConceptoCTACTE = null;
        boolean isNotaCredito = Boolean.FALSE;
        if (numInscripcion != null) {
            TbCuentaCorrienteDetalle corrienteDetalle_actual = (TbCuentaCorrienteDetalle) s.createQuery("from TbCuentaCorrienteDetalle as o where o.tbCuentaCorriente.numInscripcion=? order by o.idCorrTbCuentaCorrienteDetalle desc limit 1")
                    .setLong(0, numInscripcion)
                    .setMaxResults(1)
                    .uniqueResult();
            if (corrienteDetalle_actual == null) {
                throw new ExceptionComercial("Tabla TbCuentaCorrienteDetalle NO PRESENTA N° DE INSCRIPCIÓN: " + numInscripcion);
            }
            if (tbComprobantePago.esFactura()) {
                idConceptoCTACTE = Parametro.IdConceptoCTACTE_FACTURA_ELECTRONICA.getInt();
            } else if (tbComprobantePago.esNotaCredito()) {
                idConceptoCTACTE = Parametro.IdConceptoCTACTE_REBAJA_FACTURA_ELECTRONICA.getInt();
                isNotaCredito = Boolean.TRUE;
            } else if (tbComprobantePago.esNotaDebito()) {
                idConceptoCTACTE = Parametro.IdConceptoCTACTE_INCREMENTO_FACTURA_ELECTRONICA.getInt();
            } else if (tbComprobantePago.esBoleta()) {
                idConceptoCTACTE = Parametro.IdConceptoCTACTE_BV_ELECTRONICA.getInt();
            }
            TbCuentaCorrienteDetalle ccd = new TbCuentaCorrienteDetalle();
            ccd.setFecha(now);
            ccd.setHora(now);
            ccd.setTbCuentaCorriente(new TbCuentaCorriente(numInscripcion));
            ccd.setTbComprobantePago(tbComprobantePago);
            ccd.setIdCorrConceptoCuentaCorriente(idConceptoCTACTE);
            if (isNotaCredito) {
                ccd.setMontoCargo(BigDecimal.ZERO);
                ccd.setMontoAbono(tbComprobantePago.getTotalPendiente());
            } else {
                ccd.setMontoCargo(tbComprobantePago.getTotalPendiente());
                ccd.setMontoAbono(BigDecimal.ZERO);
            }
            ccd.setMontoSaldo(corrienteDetalle_actual.getMontoSaldo().add(ccd.getMontoCargo()).subtract(ccd.getMontoAbono()));
            s.save(ccd);
        }
    }

    private void registroComportamientoComercialRegistrarComprobantePago(Session s, TbComprobantePago tbComprobantePago) {
        if (tbComprobantePago != null && tbComprobantePago.getNumInscripcion() != null) {
            TbSuministro tbSuministro = (TbSuministro) s.getNamedQuery("TbSuministro.findByNumInscripcion")
                    .setLong("numInscripcion", tbComprobantePago.getNumInscripcion()).uniqueResult();
            TbComportamientoComercial comportamientoComercial = new TbComportamientoComercial();
            comportamientoComercial.setDescripcion("REGISTRO DE COMPROBANTE ELECTRÓNICO N° " + tbComprobantePago.getReccolSerie() + " - " + tbComprobantePago.getReccolCodigo() + ", POR EL USUARIO: " + servicioUsuario.getDniUsuario() + " - " + servicioUsuario.getUsuarioLogueado());
            comportamientoComercial.setFechaProceso(Calendar.getInstance().getTime());
            comportamientoComercial.setIdTipoAnexo(Parametro.IdAnexo_REGISTRAR_COMPROBANTE_PAGO_ELECTRONICO.getVal());
            comportamientoComercial.setNumAnexo(tbComprobantePago.getIdCorrComprobante().toString());
            comportamientoComercial.setTbSuministro(tbSuministro);
            s.save(comportamientoComercial);
        }
    }

    public String obtenerComprobantePago_Envio_OSE_SUNAT(Long idCorrComprobante) throws Exception {
        Session s = null;
        String contenidoParaOSE;
        try {
            s = Sesion.getSesionComercial();
            contenidoParaOSE = this.facturacionElectronicaDAO.obtenerComprobantePago_Envio_OSE_SUNAT(s, idCorrComprobante);
        } finally {
            Sesion.cerrarSession(s);
        }
        return contenidoParaOSE;
    }

    public boolean registrandoRespuestaOSE_SUNAT(TO_RespuestaOseSunat tO_RespuestaOseSunat) throws Exception {
        TbRespuestaOseSunat tbRespuestaOseSunat;
        TbRespuestaOseSunatPK tbRespuestaOseSunatPK;
        Boolean registroInsertado = Boolean.FALSE;
        Session s = null;
        try {
            if (tO_RespuestaOseSunat != null) {
                s = Sesion.getSesionComercial();
                TbComprobantePago tbComprobantePago = (TbComprobantePago) s.getNamedQuery("TbComprobantePago.findByIdCorrComprobante")
                        .setLong("idCorrComprobante", tO_RespuestaOseSunat.getId_corr_comprobante())
                        .uniqueResult();
                if (tbComprobantePago == null) {
                    throw new Exception("COMPROBANTE ELECTRÓNICO NO ENCONTRADO");
                }
                tbRespuestaOseSunatPK = new TbRespuestaOseSunatPK();
                tbRespuestaOseSunatPK.setTipoDeComprobante(tO_RespuestaOseSunat.getTipo_de_comprobante());
                tbRespuestaOseSunatPK.setSerieDocumento(tO_RespuestaOseSunat.getSerie_documento());
                tbRespuestaOseSunatPK.setNumeroDocumento(tO_RespuestaOseSunat.getNumero_documento());

                tbRespuestaOseSunat = new TbRespuestaOseSunat();
                tbRespuestaOseSunat.setTbRespuestaOseSunatPK(tbRespuestaOseSunatPK);
                tbRespuestaOseSunat.setEnlace(tO_RespuestaOseSunat.getEnlace());
                tbRespuestaOseSunat.setAceptadaPorSunat(tO_RespuestaOseSunat.getAceptada_por_sunat());
                tbRespuestaOseSunat.setSunatDescription(tO_RespuestaOseSunat.getSunat_description());
                tbRespuestaOseSunat.setSunatNote(tO_RespuestaOseSunat.getSunat_note());
                tbRespuestaOseSunat.setSunatResponsecode(tO_RespuestaOseSunat.getSunat_responsecode());
                tbRespuestaOseSunat.setSunatSoapError(tO_RespuestaOseSunat.getSunat_soap_error());
                tbRespuestaOseSunat.setEnlaceDelPdf(tO_RespuestaOseSunat.getEnlace_del_pdf());
                tbRespuestaOseSunat.setEnlaceDelXml(tO_RespuestaOseSunat.getEnlace_del_xml());
                tbRespuestaOseSunat.setEnlaceDelCdr(tO_RespuestaOseSunat.getEnlace_del_cdr());
                tbRespuestaOseSunat.setIdCorrComprobante(tO_RespuestaOseSunat.getId_corr_comprobante());
                s.save(tbRespuestaOseSunat);

                tbComprobantePago.setFlagArchivoGenerado(Boolean.TRUE);
                tbComprobantePago.setFlagValidadoSunat(Boolean.TRUE);
                s.update(tbComprobantePago);
                s.flush();
                registroInsertado = Boolean.TRUE;
            }

        } finally {
            Sesion.cerrarSession(s);
        }
        return registroInsertado;
    }

    public TO_ComprobantePago obtenerTOComprobantePagoNumSolicitud(Long numSolicitud) throws Exception {
        TbComprobantePago tbComprobantePago = null;
        TO_ComprobantePago tO_ComprobantePago = null;
        Session s = null;
        try {
            s = Sesion.getSesionComercial();
            tbComprobantePago = this.facturacionElectronicaDAO.buscarComprobantePagoNumSolicitud(s, numSolicitud);
            if (tbComprobantePago != null) {
                tO_ComprobantePago = new TO_ComprobantePago();
                tO_ComprobantePago.setId(tbComprobantePago.getIdCorrComprobante());
                tO_ComprobantePago.setIdTipoComprobante(tbComprobantePago.getIdTipoComprobanteT());
                tO_ComprobantePago.setSerie(tbComprobantePago.getReccolSerie());
                tO_ComprobantePago.setNumero(tbComprobantePago.getReccolCodigo());
            }
        } finally {
            Sesion.cerrarSession(s);
        }
        return tO_ComprobantePago;
    }

    public boolean registrandoRespuestaOSE_SUNATConSession(Session s, TO_RespuestaOseSunat tO_RespuestaOseSunat) throws Exception {
        TbRespuestaOseSunat tbRespuestaOseSunat;
        TbRespuestaOseSunatPK tbRespuestaOseSunatPK;
        Boolean registroInsertado = Boolean.FALSE;
        try {
            if (tO_RespuestaOseSunat != null) {
                TbComprobantePago tbComprobantePago = (TbComprobantePago) s.getNamedQuery("TbComprobantePago.findByIdCorrComprobante")
                        .setLong("idCorrComprobante", tO_RespuestaOseSunat.getId_corr_comprobante())
                        .uniqueResult();
                if (tbComprobantePago == null) {
                    throw new Exception("COMPROBANTE ELECTRÓNICO NO ENCONTRADO");
                }
                tbRespuestaOseSunatPK = new TbRespuestaOseSunatPK();
                tbRespuestaOseSunatPK.setTipoDeComprobante(tO_RespuestaOseSunat.getTipo_de_comprobante());
                tbRespuestaOseSunatPK.setSerieDocumento(tO_RespuestaOseSunat.getSerie_documento());
                tbRespuestaOseSunatPK.setNumeroDocumento(tO_RespuestaOseSunat.getNumero_documento());

                tbRespuestaOseSunat = new TbRespuestaOseSunat();
                tbRespuestaOseSunat.setTbRespuestaOseSunatPK(tbRespuestaOseSunatPK);
                tbRespuestaOseSunat.setEnlace(tO_RespuestaOseSunat.getEnlace());
                tbRespuestaOseSunat.setAceptadaPorSunat(tO_RespuestaOseSunat.getAceptada_por_sunat());
                tbRespuestaOseSunat.setSunatDescription(tO_RespuestaOseSunat.getSunat_description());
                tbRespuestaOseSunat.setSunatNote(tO_RespuestaOseSunat.getSunat_note());
                tbRespuestaOseSunat.setSunatResponsecode(tO_RespuestaOseSunat.getSunat_responsecode());
                tbRespuestaOseSunat.setSunatSoapError(tO_RespuestaOseSunat.getSunat_soap_error());
                tbRespuestaOseSunat.setEnlaceDelPdf(tO_RespuestaOseSunat.getEnlace_del_pdf());
                tbRespuestaOseSunat.setEnlaceDelXml(tO_RespuestaOseSunat.getEnlace_del_xml());
                tbRespuestaOseSunat.setEnlaceDelCdr(tO_RespuestaOseSunat.getEnlace_del_cdr());
                tbRespuestaOseSunat.setIdCorrComprobante(tO_RespuestaOseSunat.getId_corr_comprobante());
                s.save(tbRespuestaOseSunat);

                tbComprobantePago.setFlagArchivoGenerado(Boolean.TRUE);
                tbComprobantePago.setFlagValidadoSunat(Boolean.TRUE);
                s.update(tbComprobantePago);
                s.flush();
                registroInsertado = Boolean.TRUE;
            }

        } catch (Exception e) {
            throw e;
        }
        return registroInsertado;
    }

    private void registrarSeguimientoSolicitudFacturaElectronica(Session s, TbComprobantePago tbComprobante) {
        if (tbComprobante.getNumSolicitud() != null) {
            TbSolicitudServicio tbSolicitudServicio = (TbSolicitudServicio) s.getNamedQuery("TbSolicitudServicio.findByNumSolicitud")
                    .setLong("numSolicitud", tbComprobante.getNumSolicitud())
                    .uniqueResult();
            if (tbSolicitudServicio == null) {
                throw new ExceptionFactElectronica("SOLICITUD DE SERVICIO N° " + tbComprobante.getNumSolicitud() + " NO ENCONTRADA.");
            }
            String numeroFactura = tbComprobante.getReccolSerie() + "-" + tbComprobante.getReccolCodigo();
            TbSeguimientoSolicitudServicio tbSeguimientoSolicitud, tbSeguimientoSolicitudUltimo;
            Query q = s.createQuery("from TbSeguimientoSolicitudServicio as o where o.tbSolicitudServicio.numSolicitud=?  order by o.numSeguimiento desc").setLong(0, tbSolicitudServicio.getNumSolicitud());
            tbSeguimientoSolicitudUltimo = (TbSeguimientoSolicitudServicio) q.list().get(0);
            tbSeguimientoSolicitud = new TbSeguimientoSolicitudServicio();
            tbSeguimientoSolicitud.setFechaSeguimiento(tbComprobante.getFechaEmision());
            tbSeguimientoSolicitud.setFechaTareaRealizada(tbComprobante.getFechaEmision());
            tbSeguimientoSolicitud.setIdAreaActualT(tbSeguimientoSolicitudUltimo.getIdAreaSiguienteT());
            tbSeguimientoSolicitud.setTareaAreaActual("SE GENERÓ FACTURA ELECTRÓNICA N° " + numeroFactura);
            tbSeguimientoSolicitud.setTareaAreaSiguiente("REGISTRAR PAGO DE COMPROBANTE ELECTRÓNICO");
            tbSeguimientoSolicitud.setIdAreaSiguienteT(Parametro.IdArea_RECAUDACION.getVal());
            tbSeguimientoSolicitud.setIdUsuario(tbComprobante.getIdUsuarioGeneracion());
            tbSeguimientoSolicitud.setTbSolicitudServicio(tbSolicitudServicio);
            s.save(tbSeguimientoSolicitud);
            tbSolicitudServicio.setNumSeguimientoUlt(tbSeguimientoSolicitud.getNumSeguimiento());
            tbSolicitudServicio.setFechaSeguimientoUlt(tbSeguimientoSolicitud.getFechaSeguimiento());
            s.update(tbSolicitudServicio);
            s.flush();
        }
    }
    
    private void agregandoCuotaPagoCreditoParaNC(TbComprobantePago tbComprobantePago, Session s) {
        Parametro param = Parametro.getMotivoNotaCreditoElectronica(tbComprobantePago.getIdMotivoT());
        if(param != null) {
            switch (param) {
                case idMotivoNotaCredito_AJUSTES_MONTOS_FECHAS_DE_PAGO:
                    TbComprobantePago tbComprobantePagoAfectado= tbComprobantePago.getTbComprobantePago();
                    if(tbComprobantePagoAfectado != null && tbComprobantePagoAfectado.isFlagEsPagoCredito()) {
                        tbComprobantePago.setFlagEsPagoCredito(Boolean.TRUE);
                        s.update(tbComprobantePago);
                        TbCuotaPagoCredito tbCuotaPagoCredito = (TbCuotaPagoCredito)s.getNamedQuery("TbCuotaPagoCredito.findByIdCorrComprobante")
                                .setLong("idCorrComprobante", tbComprobantePagoAfectado.getIdCorrComprobante())
                                .uniqueResult();
                        if(tbCuotaPagoCredito != null) {
                            TbCuotaPagoCredito tbCuotaPagoCreditoParaNC = new TbCuotaPagoCredito();
                            tbCuotaPagoCreditoParaNC.setNumCuota(tbCuotaPagoCredito.getNumCuota());
                            tbCuotaPagoCreditoParaNC.setFechaCuota(tbComprobantePago.getFechaVencimiento());
                            tbCuotaPagoCreditoParaNC.setMontoCuota(tbCuotaPagoCredito.getMontoCuota());
                            tbCuotaPagoCreditoParaNC.setTbComprobantePago(tbComprobantePago);
                            s.save(tbCuotaPagoCreditoParaNC);
                        }
                    }
                    break;
            }
        }
    }
}
