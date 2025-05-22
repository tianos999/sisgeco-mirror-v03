/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package reclamos.business;

import alertas.dao.AdministrarAlertasDAO;
import cas.dao.ConsultaCASDAOLocal;
import cas.dao.RegistrarAccionesDAOLocal;
import catastro.business.BussinessSuministro;
import catastro.dao.AdministrarSuministroDAOLocal;
import comercial.dao.entity.TbDistritoFacadeLocal;
import comercial.dao.entity.TbLocalidadFacadeLocal;
import comercial.dao.entity.TbLocalidadParametrosFacadeLocal;
import comercial.dao.entity.TbProblemaFacadeLocal;
import comercial.dao.entity.TbQuejaFacadeLocal;
import comercial.entity.TbQueja;
import comercial.entity.TbQuejaPruebas;
import comercial.dao.entity.TbReciboFacturacionFacadeLocal;
import comercial.dao.entity.TbReclamoFacadeLocal;
import comercial.dao.entity.TbRecursoApelacionFacadeLocal;
import comercial.dao.entity.TbRecursoReconsideracionFacadeLocal;
import comercial.dao.entity.TbSolicitudAplicacionFacadeLocal;
import comercial.dao.entity.TbTipoReclamoProblemaFacadeLocal;
import comercial.entity.TbAccion;
import comercial.entity.TbAccionCliente;
import comercial.entity.TbCategoria;
import comercial.entity.TbCliente;
import comercial.entity.TbClienteOficinaVirtual;
import comercial.entity.TbComportamientoComercial;
import comercial.entity.TbDiasNegociacion;
import comercial.entity.TbDistrito;
import comercial.entity.TbDistritoPK;
import comercial.entity.TbInformeTecnicoOperacional;
import comercial.entity.TbInformeTecnicoOperacionalEdicionAutorizada;
import comercial.entity.TbLocalidad;
import comercial.entity.TbLocalidadParametros;
import comercial.entity.TbModelosCartasUsuario;
import comercial.entity.TbNegociacion;
import comercial.entity.TbObjetoTipo;
import comercial.entity.TbParametros;
import comercial.entity.TbPeriodo;
import comercial.entity.TbPredioDireccion;
import comercial.entity.TbProblema;
import comercial.entity.TbQuejaMesesReclamados;
import comercial.entity.TbQuejaResolucionSunass;
import comercial.entity.TbQuejaResolucionSunassArticulos;
import comercial.entity.TbQuejaResolucionSunassMesesRefacturar;
import comercial.entity.TbQuejaResolucionSunassMesesRefacturarConceptos;
import comercial.entity.TbQuejaSolicitante;
import comercial.entity.TbReciboFacturacion;
import comercial.entity.TbReciboFacturacionCargos;
import comercial.entity.TbReclamo;
import comercial.entity.TbReclamoDetalleRecibos;
import comercial.entity.TbReclamoInspeccionExterna;
import comercial.entity.TbReclamoInspeccionInterna;
import comercial.entity.TbReclamoInspeccionInternaInstalaciones;
import comercial.entity.TbReclamoInspeccionPersona;
import comercial.entity.TbReclamoMedidorPc;
import comercial.entity.TbReclamoMesesReclamados;
import comercial.entity.TbReclamoPruebas;
import comercial.entity.TbReclamoSolicitante;
import comercial.entity.TbReclamosResoluciones;
import comercial.entity.TbRecursoApelacion;
import comercial.entity.TbReclamoActaExtrajudicial;
import comercial.entity.TbReclamoEliminacionAutorizada;
import comercial.entity.TbReclamoEliminado;
import comercial.entity.TbReclamoReversionFinalizacion;
import comercial.entity.TbReclamoReversionFinalizacionAutorizada;
import comercial.entity.TbRecursoApelacionResolucionSunass;
import comercial.entity.TbRecursoReconsideracion;
import comercial.entity.TbRecursoReconsideracionPruebas;
import comercial.entity.TbSeguimientoQuejas;
import comercial.entity.TbSeguimientoReclamos;
import comercial.entity.TbSolicitudAplicacion;
import comercial.entity.TbSolicitudAplicacionMesesRefacturar;
import comercial.entity.TbSolicitudAplicacionMesesRefacturarConceptos;
import comercial.entity.TbSuministro;
import comercial.entity.TbSuministroTitular;
import comercial.entity.TbTipoClasificacionAccionArea;
import comercial.entity.TbTipoReclamoProblema;
import comercial.entity.TbTipoReclamoProblemaMedioProbatorio;
import comercial.entity.TbZonalCartas;
import comercial.helper.Constantes;
import comercial.helper.Parametro;
import static comercial.helper.Parametro.idModeloCartaUsuario_CAMBIO_CATEGORIA;
import static comercial.helper.Parametro.idModeloCartaUsuario_INGRESO_RECLAMO;
import static comercial.helper.Parametro.idModeloCartaUsuario_MANIPULACION_MEDIDOR;
import static comercial.helper.Parametro.idModeloCartaUsuario_MANIPULACION_MEDIDOR_2DA_VEZ;
import static comercial.helper.Parametro.idModeloCartaUsuario_OBSERVACION_ESTADO_CONEXIONES;
import static comercial.helper.Parametro.idModeloCartaUsuario_REPROGRAMACION_AUDIENCIA_PARTES;
import static comercial.helper.Parametro.idModeloCartaUsuario_REPROGRAMACION_INSPECCIONES;
import static comercial.helper.Parametro.idModeloCartaUsuario_RESULTADO_INSPECCION_INOPINADA;
import static comercial.helper.Parametro.idModeloCartaUsuario_SUSTRACCION_MEDIDOR;
import static comercial.helper.Parametro.idModeloCartaUsuario_SUSTRACCION_MEDIDOR_2DA_VEZ;
import static comercial.helper.Parametro.idModeloCartaUsuario_VANDALIZACION_MEDIDOR;
import static comercial.helper.Parametro.idModeloCartaUsuario_VANDALIZACION_MEDIDOR_2DA_VEZ;
import comercial.helper.Sesion;
import exceptions.ExceptionComercial;
import exceptions.ExceptionReclamos;
import facturacion.dao.AdministrarTablasDAOLocal;
import helper.Fecha;
import helper.Funciones;
import helper.OrdenaListas;
import helper.Plantillas;
import helper.TextoProcesoReclamo;
import helper.Utiles_Convert_Entidad_TO;
import java.math.BigDecimal;
import java.math.BigInteger;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Collection;
import java.util.Collections;
import java.util.Comparator;
import java.util.Date;
import java.util.GregorianCalendar;
import java.util.List;
import java.util.logging.Level;
import mac.business.BussinessSolicitudes;
import mac.dao.ConsultaMACDAOLocal;
import medicion.dao.AdministrarPadronLecturasDAOLocal;
import net.sf.json.JSONArray;
import net.sf.json.JSONObject;
import net.sf.json.JSONSerializer;
import org.antlr.stringtemplate.StringTemplate;
import org.hibernate.Query;
import org.hibernate.Session;
import org.hibernate.Transaction;
import org.hibernate.criterion.Restrictions;
import org.hibernate.transform.Transformers;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import pojo.DataQuejaProblemaReclamo;
import pojo.DataSolicitudImpugnacion;
import pojo.DataSuministroReclamo;
import pojo.DatosQuejaSolicitante;
import pojo.DatoSolicitanteReclamo;
import pojo.DatosDerivarReclamo;
import pojo.DatosDocumentosAdjuntos;
import pojo.DatosQuejaSunass;
import pojo.DetalleServConc;
import pojo.MontosSuministro;
import pojo.ObjetoRegistrarQueja;
import pojo.ObjetoRegistrarReclamo;
import pojo.PojoQueja;
import pojo.PojoReclamo;
import pojo.Problema;
import pojo.QuejaResolucionSunass;
import pojo.QuejaResolucionSunassArticulos;
import pojo.ReclamoAtencion;
import pojo.ReclamoParaActaExtrajudicial;
import pojo.ReclamoParaApelacion;
import pojo.ReclamoParaReconsideracion;
import pojo.TableBeanBinding_BuscarPredioPorNumInscripcion;
import pojo.TableBeanBinding_Reclamo;
//import pojo.TableBeanBinding_Reclamo;
import pojo.TableBeanBinding_Recurso_Apelacion;
import pojo.ca_TableBeanBinding_BuscarDatosDerivarQueja;
import pojo.ca_TableBeanBinding_BuscarDatosQuejaSunass;
import pojo.ca_TableBeanBinding_BuscarInformeTecnicoOperacional_ope;
import pojo.ca_TableBeanBinding_BuscarProblemaReclamo;
import pojo.ca_TableBeanBinding_ReclamosPendientes;
import pojo.mac_TableBeanBinding_Consulta_Cuenta_Corriente_Cabecera;
import recaudacion.business.BusinessBeanBindingRecaudacionLocal;
import reclamos.dao.ReclamoDaoLocal;
import seguridad.servicios.ServicioUsuario;
import servicio.Listas;
import servicio.ServicioListas;
import servicio.ServicioParametros;
import sisgeco.seguridad.delegate.SeguridadDelegate;
import sisgeco.seguridad.entity.TbUsuario;
import to.TO_CartaUsuarioParametros;
import to.TO_Cliente;
import to.TO_InspeccionInternaExterna;
import to.TO_ObjetoTipo;
import to.TO_OficioRemisionParametros;
import to.TO_ReciboFacturacion;
import to.TO_ReciboFacturacionParaSolicitudAplicacion;
import to.TO_RecorridoQueja;
import to.TO_RecorridoReclamo;
import to.TO_SeguimientoQueja;
import to.TO_SeguimientoReclamo;
import to.TO_SuministroHeader;
import to.TO_TbReclamoInspeccionExterna;
import to.TO_TbReclamoInspeccionInterna;
import to.TO_TbReclamoInspeccionInternaInstalaciones;
import to.TO_TbSolicitudAplicacion;

/**
 *
 * @author pablojesus
 */
public class ReclamosBusiness implements ReclamosBusinessLocal {

    @Autowired
    private TbReclamoFacadeLocal tbReclamoFacadeLocal;
    @Autowired
    private TbProblemaFacadeLocal tbProblemaFacadeLocal;
    @Autowired
    private TbTipoReclamoProblemaFacadeLocal tbTipoReclamoProblemaFacadeLocal;
    @Autowired
    private TbRecursoReconsideracionFacadeLocal tbRecursoReconsideracionFacadeLocal;
    @Autowired
    private TbRecursoApelacionFacadeLocal tbRecursoApelacionFacadeLocal;
    @Autowired
    private ServicioListas servicioListas;
    @Autowired
    private ServicioUsuario servicioUsuario;
    @Autowired
    private ReclamoDaoLocal reclamoDaoLocal;
    @Autowired
    private ServicioParametros servicioParametros;
    @Autowired
    private TbLocalidadParametrosFacadeLocal tbLocalidadParametrosFacadeLocal;
    @Autowired
    private BussinessSolicitudes bussinessSolicitudes;
    @Autowired
    private BussinessSuministro bussinessSuministro;
    @Autowired
    private TbSolicitudAplicacionFacadeLocal tbSolicitudAplicacionFacadeLocal;
    @Autowired
    private AdministrarSuministroDAOLocal administrarSuministroDAOLocal;
    @Autowired
    private BusinessBeanBindingRecaudacionLocal businessBeanBindingRecaudacionLocal;
    @Autowired
    private TbLocalidadFacadeLocal tbLocalidadFacadeLocal;
    @Autowired
    private ReconsideracionBusinessLocal reconsideracionBusinessLocal;
    @Autowired
    private SeguridadDelegate seguridadDelegate;
    @Autowired
    private AdministrarAlertasDAO administrarAlertasDAO;
    @Autowired
    private ConsultaMACDAOLocal consultaMACDAOLocal;
    @Autowired
    private TbDistritoFacadeLocal tbDistritoFacadeLocal;
    @Autowired
    private AdministrarPadronLecturasDAOLocal administrarPadronLecturasDAOLocal;
    @Autowired
    private ConsultaCASDAOLocal consultaCASDAOLocal;
    @Autowired
    private RegistrarAccionesDAOLocal registrarAccionesDAOLocal;
    @Autowired
    private AdministrarTablasDAOLocal administrarTablasDAOLocal;
    @Autowired
    private TbReciboFacturacionFacadeLocal tbReciboFacturacionFacadeLocal;
    @Autowired
    private TbQuejaFacadeLocal tbQuejaFacadeLocal;
//    @Autowired
//    private ReclamosBusinessLocal reclamosBusinessLocal;
    private static Logger verlog = LoggerFactory.getLogger(ReclamosBusiness.class);

    @Override
    public DataSolicitudImpugnacion buscarDataSolicitudImpugnacion(long numReclamo) throws ExceptionComercial, Exception {
        Session s = null;
        DataSolicitudImpugnacion dataSolicitudImpugnacion = null;
        try {
            s = Sesion.getSesionComercial();
            TbReclamo tbReclamo = tbReclamoFacadeLocal.find(s, numReclamo);
            verificarTbReclamoParaSolicitudImpugnacion(tbReclamo);
            tbReclamoFacadeLocal.verificarNotificacionResolucion(s, tbReclamo);
            dataSolicitudImpugnacion = generarReclamoParaSolicitudImpugnacion(tbReclamo);
        } catch (Exception e) {
            throw e;
        } finally {
            Sesion.cerrarSession(s);
        }
        return dataSolicitudImpugnacion;
    }

    private void verificarTbReclamoParaSolicitudImpugnacion(TbReclamo tbReclamo) {
        if (tbReclamo == null) {
            throw new ExceptionComercial("RECLAMO NO EXISTE");
        }
        if (Boolean.TRUE.equals(tbReclamo.getFlagReclamoFinalizado())) {
            throw new ExceptionComercial(tbReclamo.getObservacionFin());
        }
        TbNegociacion tbNegociacionReclamo = tbReclamo.getTbNegociacion();
        TbReclamosResoluciones tbReclamosResolucionesReclamo = tbNegociacionReclamo != null ? tbNegociacionReclamo.getTbReclamosResoluciones() : null;
        TbRecursoReconsideracion tbRecursoReconsideracion = tbReclamo.getTbRecursoReconsideracion();
        TbNegociacion tbNegociacionReconsideracion = tbRecursoReconsideracion != null ? tbRecursoReconsideracion.getTbNegociacion() : null;
        TbReclamosResoluciones tbReclamosResolucionesReconsideracion = tbNegociacionReconsideracion != null ? tbNegociacionReconsideracion.getTbReclamosResoluciones() : null;
        TbRecursoApelacion tbRecursoApelacion = tbReclamo.getTbRecursoApelacion();
        TbNegociacion tbNegociacionReconsideracionUltima = tbNegociacionReconsideracion != null ? tbNegociacionReconsideracion : tbNegociacionReclamo;
        TbSuministro tbSuministro = tbReclamo.getTbSuministro();

        if (tbRecursoApelacion != null && !tbRecursoApelacion.getIdEstadoApelacionT().equals(Parametro.IdEstadoApelacion_ANULADO.getVal())) {
            throw new ExceptionComercial("RECLAMO N° " + tbReclamo.getIdCorrReclamo() + " YA CUENTA CON UN RECURSO DE APELACION N° " + tbRecursoApelacion.getIdCorrRecursoApelacion());
        }
        if (tbNegociacionReconsideracionUltima == null) {
            throw new ExceptionComercial("RECLAMO N° " + tbReclamo.getIdCorrReclamo() + " NO CUENTA CON UNA NEGOCIACION");
        }
        if (tbNegociacionReconsideracionUltima.getTbReclamosResoluciones() == null && tbRecursoApelacion == null) {
            throw new ExceptionComercial("RECLAMO N° " + tbReclamo.getIdCorrReclamo() + " NO TIENE RESOLUCIÓN PARA IMPUGNAR");
        }

        String mensajeResolucionImpugnar = "";
        if (tbReclamosResolucionesReconsideracion != null) //PUEDE REGISTRAR SOLO APELACION
        {
            mensajeResolucionImpugnar = "PUEDE IMPUGNAR RESOLUCIÓN N° " + tbReclamosResolucionesReconsideracion.getIdCorrReclamoResolucion() + "DE NEGOCIACIÓN DE RECONSIDERACIÓN N° " + tbRecursoReconsideracion.getIdCorrRecursoReconsideracion() + (tbSuministro != null ? " DE SUMINISTRO N° " + tbSuministro.getNumInscripcion() : "");
        } else if (tbReclamosResolucionesReclamo != null) //PUEDE REGISTRAR RECONSIDERACION O APELACION
        {
            mensajeResolucionImpugnar = "PUEDE IMPUGNAR RESOLUCIÓN N° " + tbReclamosResolucionesReclamo.getIdCorrReclamoResolucion() + " DE NEGOCIACIÓN DE RECLAMO N° " + tbReclamo.getIdCorrReclamo() + (tbSuministro != null ? " DE SUMINISTRO N° " + tbSuministro.getNumInscripcion() : "");
        }
        tbReclamo.setMensajeResolucionUltima(mensajeResolucionImpugnar);
    }

    private DataSolicitudImpugnacion generarReclamoParaSolicitudImpugnacion(TbReclamo tbReclamo) throws Exception {
        DataSolicitudImpugnacion dataSolicitudImpugnacion = new DataSolicitudImpugnacion();
        String[] valoresResolucionUltimo = valoresResolucionUltimo(tbReclamo);
        TbSuministro tbSuministro = tbReclamo.getTbSuministro();
        TbReclamoSolicitante tbReclamoSolicitante = tbReclamo.getTbReclamoSolicitante();
        TbTipoReclamoProblema tbTipoReclamoProblema = tbReclamo.getTbTipoReclamoProblema();
        String nombres = tbReclamoSolicitante.getNombres();
        String apMaterno = tbReclamoSolicitante.getApMaterno();
        String apPaterno = tbReclamoSolicitante.getApPaterno();
        String nombreCompleto = Funciones.getNombreCompleto(nombres, apPaterno, apMaterno);
        String idEstadoReclamoT = tbReclamo.getIdEstadoReclamoT();
        Parametro estadoReclamo = Parametro.getEstadoReclamo(idEstadoReclamoT);
        TbNegociacion tbNegociacion = tbReclamo.getTbNegociacion();
        dataSolicitudImpugnacion.setDescEstadoReclamo(estadoReclamo.getDescripcion());
        dataSolicitudImpugnacion.setIdEstadoReclamo(estadoReclamo.getVal());
        dataSolicitudImpugnacion.setDescTipoReclamoProblema(tbTipoReclamoProblema.getDescripcion());
        dataSolicitudImpugnacion.setIdTipoReclamoProblema(tbTipoReclamoProblema.getIdCorrTipoReclamoProblema());
        dataSolicitudImpugnacion.setIdTipoReclamoT(tbSuministro == null ? null : tbTipoReclamoProblema.getIdTipoReclamoT());
        dataSolicitudImpugnacion.setIdTipoProblemaT(tbSuministro == null ? tbTipoReclamoProblema.getIdTipoProblemaT() : null); //CUANDO SEA RECLAMO POR PROBLEMA
        dataSolicitudImpugnacion.setFundamentoReclamo(tbReclamo.getFundamentoReclamo());
        dataSolicitudImpugnacion.setNombreSolicitante(nombreCompleto);
        dataSolicitudImpugnacion.setIdTipoDocSolicitante(tbReclamoSolicitante.getIdTipoDocumentoT());
        dataSolicitudImpugnacion.setNumDocSolicitante(tbReclamoSolicitante.getIdCliente());
        dataSolicitudImpugnacion.setNumInscripcion(tbReclamo.getTbSuministro() == null ? null : tbReclamo.getTbSuministro().getNumInscripcion());
        dataSolicitudImpugnacion.setIdCorrReclamo(tbReclamo.getIdCorrReclamo());
        dataSolicitudImpugnacion.setIdCorrRecursoReconsideracion("".equals(valoresResolucionUltimo[1]) ? null : Long.valueOf(valoresResolucionUltimo[1]));
        dataSolicitudImpugnacion.setDniNegociador(tbNegociacion.getTbNegociador().getDniNegociador());
        List<TO_ReciboFacturacion> listaRecibosDeReclamo = reconsideracionBusinessLocal.obtenerListaRecibosDeReclamo(tbReclamo);
        dataSolicitudImpugnacion.setListaReciboDeReclamo(listaRecibosDeReclamo);
        dataSolicitudImpugnacion.setMaximoTamanoArchivoSubirMB(Integer.parseInt(servicioParametros.getParametro("MAXIMO_TAMANO_ARCHIVO_SUBIR_MB")));
        TbSuministroTitular tbSuministroTitular = obtenerTitularSuministro(tbSuministro);
        dataSolicitudImpugnacion.setIdCorrCategoria(tbSuministro == null ? null : tbSuministro.getIdCorrCategoria());
        dataSolicitudImpugnacion.setDescCategoria(tbSuministro == null ? null : tbSuministro.getDescCategoria());
        dataSolicitudImpugnacion.setIdTipoDocTitular(tbSuministroTitular != null ? tbSuministroTitular.getTbCliente().getTbClientePK().getIdTipoDocumentoT() : "");

        String idTipoDocumentoNegociacionUltima = valoresResolucionUltimo[0];
        Long idCorrNegociacionUltima = Long.valueOf(valoresResolucionUltimo[2]);
        Long idCorrReclamoResolucionUltima = Long.valueOf(valoresResolucionUltimo[3]);
        String fechaResolucionUltimaAux = valoresResolucionUltimo[4];
        System.out.println("fechaResolucionUltimaAux: " + fechaResolucionUltimaAux);
        Date fechaResolucionUltima = new Fecha(fechaResolucionUltimaAux, Fecha.DATE_FORMAT_BD_2).getDate();
        /*
        System.out.println("idTipoDocumentoNegociadoUltimo: " + idTipoDocumentoNegociacionUltima);
        System.out.println("idCorrNegociacionUltima: " + idCorrNegociacionUltima);
        System.out.println("numResolucionInpugnacionUltima: " + idCorrReclamoResolucionUltima);
        System.out.println("fechaResolucionUltima: " + fechaResolucionUltima);
         */
        dataSolicitudImpugnacion.setIdTipoDocumentoNegociacionUltima(idTipoDocumentoNegociacionUltima);
        dataSolicitudImpugnacion.setIdCorrNegociacionUltima(idCorrNegociacionUltima);
        dataSolicitudImpugnacion.setIdCorrReclamoResolucionUltima(idCorrReclamoResolucionUltima);
        //dataSolicitudImpugnacion.setFechaResolucionUltima(fechaResolucionUltima);
        dataSolicitudImpugnacion.setFechaResolucionUltima(fechaResolucionUltimaAux);
        dataSolicitudImpugnacion.setMensajeResolucionUltima(tbReclamo.getMensajeResolucionUltima());
        // SE CONSIDERA SOLO SOLICITUDES DE RECONSIDERACION PARA RECLAMOS CON SUMINISTRO
        TO_Cliente toc = new TO_Cliente(tbSuministroTitular.getTbCliente());
        // toc.setNombreTitularSuministro(tbSuministro.getNombreTitularSuministro()); SE LLENARA EN EL CONSTRUCTOR DE TO_Cliente(
        dataSolicitudImpugnacion.setCliente(toc);

        return dataSolicitudImpugnacion;
    }

    private String[] valoresResolucionUltimo(TbReclamo tbReclamo) {
        // 0: tipo documento(1 reclamo, 2 reconsideracion) 1:# Reconsideracion 2: # negociacion 3: # resolucion 4: fecha resolucion        
        String[] valores = new String[5];
        TbNegociacion tbNegociacionReclamo = tbReclamo.getTbNegociacion();
        TbReclamosResoluciones tbReclamosResolucionesReclamo = tbNegociacionReclamo != null ? tbNegociacionReclamo.getTbReclamosResoluciones() : null;
        TbRecursoReconsideracion tbRecursoReconsideracion = tbReclamo.getTbRecursoReconsideracion();
        TbNegociacion tbNegociacionReconsideracion = tbRecursoReconsideracion != null ? tbRecursoReconsideracion.getTbNegociacion() : null;
        TbReclamosResoluciones tbReclamosResolucionesReconsideracion = tbNegociacionReconsideracion != null ? tbNegociacionReconsideracion.getTbReclamosResoluciones() : null;

        valores[0] = tbReclamosResolucionesReconsideracion != null ? "2" : tbReclamosResolucionesReclamo != null ? "1" : "";
        valores[1] = tbRecursoReconsideracion != null ? tbRecursoReconsideracion.getIdCorrRecursoReconsideracion().toString() : "";
        valores[2] = tbNegociacionReconsideracion != null ? tbNegociacionReconsideracion.getIdCorrNegociacion().toString() : tbNegociacionReclamo != null ? tbNegociacionReclamo.getIdCorrNegociacion().toString() : "";
        valores[3] = tbReclamosResolucionesReconsideracion != null ? tbReclamosResolucionesReconsideracion.getIdCorrReclamoResolucion().toString() : tbReclamosResolucionesReclamo != null ? tbReclamosResolucionesReclamo.getIdCorrReclamoResolucion().toString() : "";
        valores[4] = tbReclamosResolucionesReconsideracion != null ? tbReclamosResolucionesReconsideracion.getFechaProceso().toString() : tbReclamosResolucionesReclamo != null ? tbReclamosResolucionesReclamo.getFechaProceso().toString() : "";

        return valores;
    }

    private TbSuministroTitular obtenerTitularSuministro(TbSuministro tbSuministro) {
        if (tbSuministro != null) {
            List<TbSuministroTitular> listaTitular = new ArrayList<TbSuministroTitular>(tbSuministro.getTbSuministroTitularCollection());
            TbSuministroTitular tbSuministroTitular = null;
            for (TbSuministroTitular tbSuministroTitularAux : listaTitular) {
                if (Boolean.TRUE.equals(tbSuministroTitularAux.getHabilitado()) && tbSuministroTitularAux.getIdTipoResponsableT().equals(Parametro.IdTipoResponsableT_PROPIETARIO.getVal())) {
                    tbSuministroTitular = tbSuministroTitularAux;
                }
            }
            return tbSuministroTitular;
        } else {
            return null;
        }
    }

    @Override
    public ReclamoParaApelacion buscarDatosReclamoParaApelacion(long numReclamo, int idTipoPlataformaT, String idTipoDocumento, String numDocumento) throws ExceptionComercial, Exception {
        Session s = null;
        ReclamoParaApelacion reclamoParaApelacion = null;
        try {
            s = Sesion.getSesionComercial();
            TbReclamo tbReclamo = tbReclamoFacadeLocal.find(s, numReclamo);
            verificarTbReclamoParaRegistrarRecursoApelacion(tbReclamo, numReclamo);
            tbReclamoFacadeLocal.verificarNotificacionResolucion(s, tbReclamo);
            reclamoParaApelacion = generarReclamoParaApelacion(s, tbReclamo, idTipoPlataformaT, idTipoDocumento, numDocumento);
        } catch (RuntimeException e) {
            throw e;
        } finally {
            Sesion.cerrarSession(s);
        }
        return reclamoParaApelacion;
    }

    private void verificarTbReclamoParaRegistrarRecursoApelacion(TbReclamo tbReclamo, long numReclamo) {
        if (tbReclamo == null) {
            throw new ExceptionComercial("EL RECLAMO N° " + numReclamo + " NO EXISTE");
        }
        if (Boolean.TRUE.equals(tbReclamo.getFlagReclamoFinalizado())) {
            throw new ExceptionComercial("EL RECLAMO N° " + numReclamo + " YA FINALIZADO. " + tbReclamo.getObservacionFin());
        }
        servicioUsuario.verificarUsuarioProvDist(tbReclamo.getIdProvinciaSuministro(), tbReclamo.getIdDistritoSuministro());
        TbRecursoApelacion tbRecursoApelacion = tbReclamo.getTbRecursoApelacion();
        if (tbRecursoApelacion != null && !tbRecursoApelacion.getIdEstadoApelacionT().equals(Parametro.IdEstadoApelacion_ANULADO.getVal())) {
            throw new ExceptionComercial("EL RECLAMO N° " + numReclamo + " YA TIENE RECURSO DE APELACION N° " + tbRecursoApelacion.getIdCorrRecursoApelacion());
        }
        String idEstadoReclamoT = tbReclamo.getIdEstadoReclamoT();
        if (!Parametro.IdEstadoReclamo_NEGOCIACION_RECLAMO_REALIZADA.compare(idEstadoReclamoT) && !Parametro.IdEstadoReclamo_NEGOCIACION_RECONSIDERACION_REALIZADA.compare(idEstadoReclamoT)) {
            throw new ExceptionComercial("EL RECLAMO N° " + tbReclamo.getIdCorrReclamo() + " SE ENCUENTRA EN ESTADO: " + Parametro.getEstadoReclamo(idEstadoReclamoT).getDescripcion());
        }
        TbNegociacion tbNegociacion = tbReclamo.getTbNegociacion();
        if (tbNegociacion == null) {
            throw new ExceptionComercial("EL RECLAMO N° " + tbReclamo.getIdCorrReclamo() + " NO CUENTA CON UNA NEGOCIACIÓN.");
        }
        TbReclamosResoluciones tbReclamosResoluciones = tbNegociacion.getTbReclamosResoluciones();
        if (tbReclamosResoluciones == null) {
            throw new ExceptionComercial("EL RECLAMO N° " + tbReclamo.getIdCorrReclamo() + " NO CUENTA CON RESOLUCIÓN DE NEGOCIACIÓN.");
        }
        TbRecursoReconsideracion tbRecursoReconsideracion = tbReclamo.getTbRecursoReconsideracion();
        if (tbRecursoReconsideracion != null) {
            tbNegociacion = tbRecursoReconsideracion.getTbNegociacion();
            if (tbNegociacion == null) {
                throw new ExceptionComercial("EL RECLAMO N° " + tbReclamo.getIdCorrReclamo() + " TIENE RECURSO DE RECONSIDERACIÓN N° " + tbRecursoReconsideracion.getIdCorrRecursoReconsideracion() + " SIN NEGOCIACIÓN.");
            }
            tbReclamosResoluciones = tbNegociacion.getTbReclamosResoluciones();
            if (tbReclamosResoluciones == null) {
                throw new ExceptionComercial("EL RECLAMO N° " + tbReclamo.getIdCorrReclamo() + " TIENE RECURSO DE RECONSIDERACIÓN N° " + tbRecursoReconsideracion.getIdCorrRecursoReconsideracion() + " SIN RESOLUCIÓN DE NEGOCIACIÓN.");
            }
        }
    }

    private ReclamoParaApelacion generarReclamoParaApelacion(Session s, TbReclamo tbReclamo, Integer idTipoPlataformaT, String idTipoDocumento, String numDocumento) throws Exception {
        ReclamoParaApelacion reclamoParaApelacion = null;
        if (tbReclamo != null) {
            reclamoParaApelacion = new ReclamoParaApelacion();
            TbReclamoSolicitante tbReclamoSolicitante = tbReclamo.getTbReclamoSolicitante();
            TbTipoReclamoProblema tbTipoReclamoProblema = tbReclamo.getTbTipoReclamoProblema();
            TbRecursoApelacion tbRecursoApelacion = tbReclamo.getTbRecursoApelacion();
            List<String> listaPruebasReclamo = new ArrayList<String>(0);
            List<String> listaPruebasReconsideracion = new ArrayList<String>(0);
            String nombres = tbReclamoSolicitante.getNombres();
            String apMaterno = tbReclamoSolicitante.getApMaterno();
            String apPaterno = tbReclamoSolicitante.getApPaterno();
            Fecha fechaReclamo = new Fecha(tbReclamo.getFechaReclamo());
            Date hora = tbReclamo.getHoraReclamo();
            String stringfechaReclamo = fechaReclamo.getFecha();
            String horaReclamo = hora.toString();
            String nombreCompleto = Funciones.getNombreCompleto(nombres, apPaterno, apMaterno);
            String idEstadoReclamoT = tbReclamo.getIdEstadoReclamoT();
            Parametro estadoReclamo = Parametro.getEstadoReclamo(idEstadoReclamoT);

            TbRecursoReconsideracion tbRecursoReconsideracion = tbReclamo.getTbRecursoReconsideracion();
            TbNegociacion tbNegociacion = tbRecursoReconsideracion != null && tbRecursoReconsideracion.getTbNegociacion() != null ? tbRecursoReconsideracion.getTbNegociacion() : tbReclamo.getTbNegociacion();
            TbReclamosResoluciones tbReclamosResoluciones = tbNegociacion.getTbReclamosResoluciones();
            Fecha fechaResolucion = new Fecha(tbReclamosResoluciones.getFechaProceso());
            int diasNotificacionResolucionReclamo = Parametro.NumDiasMaximoParaNotificarResolucion.getInt();//10
            String fechaNotificacionResolucion = Funciones.obtenerFechaVencimientoSoloDíasHabiles(fechaResolucion, diasNotificacionResolucionReclamo);
            Fecha fechaActual = new Fecha();
            int diasMaxNotificarResolucionRecursoReconsideracion = Parametro.numDiasMaximoParaAtenderApelacion.getInt(); // 5 días para elevar a Lima, 30 días que tiene Sunass para resolver y 10 días para notificar
            String fechaMaxNotificacionResolucionRecursoApelacion = Funciones.obtenerFechaVencimientoSoloDíasHabiles(fechaActual, diasMaxNotificarResolucionRecursoReconsideracion);

            reclamoParaApelacion.setFechaNotifica(fechaNotificacionResolucion);
            reclamoParaApelacion.setFechaMaxNotificaResol(fechaMaxNotificacionResolucionRecursoApelacion);
            reclamoParaApelacion.setFechaReclamo(stringfechaReclamo);
            reclamoParaApelacion.setHoraReclamo(horaReclamo);
            reclamoParaApelacion.setDescEstadoReclamo(estadoReclamo.getDescripcion());
            reclamoParaApelacion.setIdEstadoReclamo(estadoReclamo.getVal());
            reclamoParaApelacion.setDescTipoReclamoProblema(tbTipoReclamoProblema.getDescripcion());
            reclamoParaApelacion.setIdTipoReclamoProblema(tbTipoReclamoProblema.getIdCorrTipoReclamoProblema());
            reclamoParaApelacion.setIdTipoReclamoT(tbReclamo.getTbSuministro() == null ? null : tbTipoReclamoProblema.getIdTipoReclamoT());
            reclamoParaApelacion.setIdTipoProblemaT((tbReclamo.getTbSuministro() == null || tbReclamo.getTbProblema() != null) ? tbTipoReclamoProblema.getIdTipoProblemaT() : null);
            reclamoParaApelacion.setFundamentoReclamo(tbReclamo.getFundamentoReclamo());
            reclamoParaApelacion.setNombreSolicitante(nombreCompleto);
            reclamoParaApelacion.setApellidoPaternoSolicitante(apPaterno);
            reclamoParaApelacion.setApellidoMaternoSolicitante(apMaterno);
            reclamoParaApelacion.setNombresSolicitante(nombres);
            reclamoParaApelacion.setIdTipoDocSolicitante(tbReclamoSolicitante.getIdTipoDocumentoT());
            reclamoParaApelacion.setDescTipoDocSolicitante(Parametro.getTipoDocumento(tbReclamoSolicitante.getIdTipoDocumentoT()).getDescripcion());
            reclamoParaApelacion.setNumDocSolicitante(tbReclamoSolicitante.getIdCliente());
            reclamoParaApelacion.setNumInscripcion(tbReclamo.getTbSuministro() == null ? null : tbReclamo.getTbSuministro().getNumInscripcion());
            reclamoParaApelacion.setNumReclamo(tbReclamo.getIdCorrReclamo());
            reclamoParaApelacion.setFechaHoraInicioAtencion(Fecha.cambiarFormatoInmediato(Calendar.getInstance().getTime(), Fecha.DATE_FORMAT_NOW_MSEC));
            //TbReclamosResoluciones tbReclamosResolucionesTmp = null;
            //Solo hay una resolucion por negociacion
            //Collection<TbReclamosResoluciones> tbReclamosResoluciones = tbReclamo.getTbNegociacion().getTbReclamosResolucionesCollection();
            TbReclamosResoluciones tbReclamosResolucionesTmp = tbReclamo.getTbNegociacion().getTbReclamosResoluciones();
            //for (TbReclamosResoluciones tbReclamosResoluciones1 : tbReclamosResoluciones) tbReclamosResolucionesTmp = tbReclamosResoluciones1;             
            reclamoParaApelacion.setNumResolucionInpugnacion(tbReclamosResolucionesTmp.getIdCorrReclamoResolucion());
            Calendar fechaInicial = new GregorianCalendar();
            fechaInicial.setTime(tbReclamosResoluciones.getFechaProceso());
            Calendar fechaFinal = Calendar.getInstance();
            reclamoParaApelacion.setNumDiasTranscToApelacion(0);//SEGUN SR. CAVERO, NO DEBE VERIFICARSE PARA APELACION LA TEMPORALIDAD
            //reclamoParaApelacion.setNumDiasTranscToApelacion(Fecha.numeroDeDiasHabilesEntreFechas(fechaInicial, fechaFinal));
            Collection<TbReclamoPruebas> tbReclamoPruebasCollection = tbReclamo.getTbReclamoPruebasCollection();
            for (TbReclamoPruebas tbReclamoPruebas : tbReclamoPruebasCollection) {
                listaPruebasReclamo.add(tbReclamoPruebas.getDescripcionPrueba());
            }
            Collections.sort(listaPruebasReclamo);
            /* SI EL RECLAMO TIENE MUCHUAS RECONSIDERACIONES
             Collection<TbRecursoReconsideracion> tbRecursoReconsideracionCollection = tbReclamo.getTbRecursoReconsideracionCollection();
             for (TbRecursoReconsideracion tbRecursoReconsideracion : tbRecursoReconsideracionCollection) {
             Collection<TbRecursoReconsideracionPruebas> tbRecursoReconsideracionPruebasCollection = tbRecursoReconsideracion.getTbRecursoReconsideracionPruebasCollection();
             for (TbRecursoReconsideracionPruebas tbRecursoReconsideracionPruebas : tbRecursoReconsideracionPruebasCollection) {
             if (tbRecursoReconsideracionPruebas.getFlagNueva()) {
             listaPruebasReconsideracion.add(tbRecursoReconsideracionPruebas.getDescripcionPrueba());
             }
             }
             }*/
            //UN RECLAMO TIENE UNA SOLA RECONSIDERACION
            ///TbRecursoReconsideracion tbRecursoReconsideracion = tbReclamo.getTbRecursoReconsideracion();
            if (tbRecursoReconsideracion != null) {
                Collection<TbRecursoReconsideracionPruebas> tbRecursoReconsideracionPruebasCollection = tbRecursoReconsideracion.getTbRecursoReconsideracionPruebasCollection();
                for (TbRecursoReconsideracionPruebas tbRecursoReconsideracionPruebas : tbRecursoReconsideracionPruebasCollection) {
                    if (tbRecursoReconsideracionPruebas.getFlagNueva()) {
                        listaPruebasReconsideracion.add(tbRecursoReconsideracionPruebas.getDescripcionPrueba());
                    }
                }
                Collections.sort(listaPruebasReconsideracion);
                //Obtenemos el resolucion apelada de reconsideracion si lo tuviera
                if (tbRecursoReconsideracion.getTbNegociacion() != null) {
                    tbNegociacion = tbRecursoReconsideracion.getTbNegociacion();
                    if (tbNegociacion.getTbReclamosResoluciones() != null) {
                        reclamoParaApelacion.setNumResolucionInpugnacion(tbNegociacion.getTbReclamosResoluciones().getIdCorrReclamoResolucion());
                    }
                }
                reclamoParaApelacion.setNumRecursoReconsideracion(tbRecursoReconsideracion.getIdCorrRecursoReconsideracion());
            }
            List<TO_ReciboFacturacion> listaRecibosDeReclamo = reconsideracionBusinessLocal.obtenerListaRecibosDeReclamo(tbReclamo);
            reclamoParaApelacion.setListaPruebasReclamo(listaPruebasReclamo);
            reclamoParaApelacion.setListaPruebasReconsideracion(listaPruebasReconsideracion);
            reclamoParaApelacion.setListaReciboDeReclamo(listaRecibosDeReclamo);

            int numDiasExtemporaneo = reclamoParaApelacion.getNumDiasTranscToApelacion() - (Parametro.NumDiasMaximoParaNotificarResolucion.getInt() + Parametro.NumDiasMaximoParaPresentarRecursoApelacion.getInt());
            reclamoParaApelacion.setEsExtemporaneo((numDiasExtemporaneo > 0));
            reclamoParaApelacion.setNumDiasExtemporaneo(numDiasExtemporaneo);
            reclamoParaApelacion.setNumNegociacion(tbNegociacion.getIdCorrNegociacion());

            //Obtener parametros para oficio de remision 
            String inicialZonal = Funciones.obtenerInicialZonalPorProvincia(Integer.parseInt(servicioUsuario.getUsuarioLogueadoProvincia()));
            TO_OficioRemisionParametros toOficioRemisionParametros = new TO_OficioRemisionParametros();
            toOficioRemisionParametros.setNombrePdteTrass(servicioParametros.getNombrePdteTrass());
            toOficioRemisionParametros.setProfesionPdteTrass(servicioParametros.getProfesionPdteTrass());
            toOficioRemisionParametros.setEsEncargadoPdteTrass(servicioParametros.getEsEncargadoPdteTrass());
            toOficioRemisionParametros.setDireccionSunass(servicioParametros.getDireccionSunass());
            toOficioRemisionParametros.setCabeceraOficio("OFICIO N&deg; &ensp;&ensp;&ensp;-" + new Fecha(fechaFinal.getTime()).getAnio() + "-EPS GRAU SA-JZ" + inicialZonal);//fecha final fecha actual
            toOficioRemisionParametros.setAsuntoOficio("RECURSO DE APELACI&Oacute;N POR EL USUARIO " + reclamoParaApelacion.getNombreSolicitante() + " - C&Oacute;DIGO N&deg; " + reclamoParaApelacion.getNumInscripcion());
            toOficioRemisionParametros.setReferenciaOficio("RECURSO DE FECHA " + new Fecha(fechaFinal.getTime()).getFechaDescrita());//fecha final fecha actual
            toOficioRemisionParametros.setCuerpoOficio(Plantillas.obtenerPlantillaOficioRemision(reclamoParaApelacion.getNombreSolicitante(), tbReclamosResoluciones.getIdCorrReclamoResolucion(), tbReclamosResoluciones.getAnio(), inicialZonal, new Fecha(tbReclamo.getFechaReclamo()).getFecha(), tbTipoReclamoProblema.getDescripcion(), tbNegociacion.getIdCorrNegociacion()));
            reclamoParaApelacion.setToOficioRemisionParametros(toOficioRemisionParametros);
            reclamoParaApelacion.setNumApelacion(tbRecursoApelacion == null ? null : tbRecursoApelacion.getIdCorrRecursoApelacion());
            
            // SE CARGAN LOS DATOS DEL CLIENTE DE OFICINA VIRTUAL
            if (Parametro.idTipoPlataformaT_PAGINA_WEB.getInt() == idTipoPlataformaT) {            
                Long numInscripcion = tbReclamo.getTbSuministro().getNumInscripcion();
                TbClienteOficinaVirtual tbClienteOficinaVirtual = verificarClienteSuministroDeOficinaVirtualValido(s, idTipoDocumento, numDocumento, numInscripcion);
                TO_Cliente cliente = new TO_Cliente(tbClienteOficinaVirtual);
                reclamoParaApelacion.setCliente(cliente);
            }
            
        }
        return reclamoParaApelacion;
    }

    @Override
    public TO_CartaUsuarioParametros obtenerParametrosCartaUsuario(Long numInscripcion, Long idModeloCartaUsuario) throws Exception {
        TO_CartaUsuarioParametros tO_CartaUsuarioParametros = null;
        TbSuministro tbSuministro = null;
        Session s = null;
        Calendar fechaFinal = Calendar.getInstance();
        String inicialZonal = null;
        TbModelosCartasUsuario tbModelosCartasUsuario = null;
        try {
            s = Sesion.getSesionComercial();
            inicialZonal = Funciones.obtenerInicialZonalPorProvincia(Integer.parseInt(servicioUsuario.getUsuarioLogueadoProvincia()));
            tbSuministro = (TbSuministro) s.getNamedQuery("TbSuministro.findByNumInscripcion").setLong("numInscripcion", numInscripcion).uniqueResult();
            if (tbSuministro != null) {
                tbModelosCartasUsuario = (TbModelosCartasUsuario) s.getNamedQuery("TbModelosCartasUsuario.findByIdModeloCartaUsuario").setLong("idModeloCartaUsuario", idModeloCartaUsuario).uniqueResult();
                validaModeloCartasUsuario(tbModelosCartasUsuario);
                tO_CartaUsuarioParametros = new TO_CartaUsuarioParametros();
                tO_CartaUsuarioParametros.setNombreTitularSuministro(tbSuministro.getNombreTitularSuministro());
                tO_CartaUsuarioParametros.setDireccionSuministro(tbSuministro.getDireccionPredio());
                tO_CartaUsuarioParametros.setCabeceraCarta("CARTA N&deg; &ensp;&ensp;-" + new Fecha(fechaFinal.getTime()).getAnio() + "-EPS GRAU SA-JZ"
                        + inicialZonal);
                tO_CartaUsuarioParametros.setAsuntoCarta(tbModelosCartasUsuario.getDescripcionAsunto());
                asignarCuerpoCartaSegunAsunto(s, tbModelosCartasUsuario, tO_CartaUsuarioParametros, tbSuministro);
            }
        } finally {
            Sesion.cerrarSession(s);
        }
        return tO_CartaUsuarioParametros;
    }

    private void asignarCuerpoCartaSegunAsunto(Session s, TbModelosCartasUsuario tbModelosCartasUsuario, TO_CartaUsuarioParametros tO_CartaUsuarioParametros, TbSuministro tbSuministro) {
        Parametro tipoModeloCartaUsuario = null;
        StringTemplate cuerpoCarta = null;
        String codMedidor = null;
        if (tbModelosCartasUsuario != null) {
            cuerpoCarta = new StringTemplate(tbModelosCartasUsuario.getCuerpoCarta());
            tipoModeloCartaUsuario = Parametro.getTipoModeloCartaUsuario(tbModelosCartasUsuario.getIdModeloCartaUsuario().toString());
            switch (tipoModeloCartaUsuario) {
                case idModeloCartaUsuario_CAMBIO_CATEGORIA:
                    cuerpoCarta.setAttribute("numInscripcion", tbSuministro.getNumInscripcion());
                    tO_CartaUsuarioParametros.setReferenciaCarta("SUMINISTRO N° " + tbSuministro.getNumInscripcion());
                    break;
                case idModeloCartaUsuario_MANIPULACION_MEDIDOR:
                case idModeloCartaUsuario_VANDALIZACION_MEDIDOR:
                case idModeloCartaUsuario_SUSTRACCION_MEDIDOR:
                case idModeloCartaUsuario_MANIPULACION_MEDIDOR_2DA_VEZ:
                case idModeloCartaUsuario_VANDALIZACION_MEDIDOR_2DA_VEZ:
                case idModeloCartaUsuario_SUSTRACCION_MEDIDOR_2DA_VEZ:
                    codMedidor = (String) s.createSQLQuery("select * from sp_cmed_buscarultimomedidorasignado_num_inscripcion(?)").setLong(0, tbSuministro.getNumInscripcion()).uniqueResult();
                    if (codMedidor == null || codMedidor.isEmpty()) {
                        throw new ExceptionComercial("SUMINISTRO NO CUENTA CON MEDIDOR");
                    }
                    cuerpoCarta.setAttribute("codMedidor", codMedidor);
                    tO_CartaUsuarioParametros.setReferenciaCarta("MEDIDOR N° " + codMedidor);
                    break;
                case idModeloCartaUsuario_APERSONARSE_REINGRESO_RECLAMO:
                case idModeloCartaUsuario_INGRESO_RECLAMO:
                case idModeloCartaUsuario_REPROGRAMACION_AUDIENCIA_PARTES:
                case idModeloCartaUsuario_REPROGRAMACION_INSPECCIONES:
                case idModeloCartaUsuario_RESULTADO_INSPECCION_INOPINADA:
                case idModeloCartaUsuario_OBSERVACION_ESTADO_CONEXIONES:
                case idModeloCartaUsuario_OBSERVACION_USO_SERVICIOS:
                    cuerpoCarta.setAttribute("direccionSuministro", tbSuministro.getDireccionPredio());
                    tO_CartaUsuarioParametros.setReferenciaCarta("SUMINISTRO N° " + tbSuministro.getNumInscripcion());
                    break;
            }
            tO_CartaUsuarioParametros.setCuerpoCarta(cuerpoCarta.toString());
        }

    }

    private void validaModeloCartasUsuario(TbModelosCartasUsuario tbModelosCartasUsuario) throws ExceptionComercial {
        if (tbModelosCartasUsuario == null) {
            throw new ExceptionComercial("MODELO DE CARTA DE USUARIO NO ENCONTRADO");
        }
    }

    @Override
    public List<TbTipoReclamoProblema> getListaTipoReclamoComercialRelativoFacturacion() throws Exception {
        List<TbTipoReclamoProblema> lista = null;
        Session s = null;
        try {
            s = Sesion.getSesionComercial();
            lista = tbTipoReclamoProblemaFacadeLocal.getListaTipoReclamoComercialRelativoFacturacion(s);
        } catch (Exception e) {
            throw e;
        } finally {
            Sesion.cerrarSession(s);
        }
        return lista;
    }

    @Override
    public List<TbTipoReclamoProblema> getListaTipoReclamoRelativoVMA() throws Exception {
        List<TbTipoReclamoProblema> lista = null;
        Session s = null;
        try {
            s = Sesion.getSesionComercial();
            lista = tbTipoReclamoProblemaFacadeLocal.getListaTipoReclamoRelativoVMA(s);
        } catch (Exception e) {
            throw e;
        } finally {
            Sesion.cerrarSession(s);
        }
        return lista;
    }

    @Override
    public List<TbTipoReclamoProblema> getListaTipoReclamoComercialParticularNoRelativoFacturacion() throws Exception {
        List<TbTipoReclamoProblema> lista = null;
        Session s = null;
        try {
            s = Sesion.getSesionComercial();
            lista = tbTipoReclamoProblemaFacadeLocal.getListaTipoReclamoComercialParticularNoRelativoFacturacion(s);
        } catch (Exception e) {
            throw e;
        } finally {
            Sesion.cerrarSession(s);
        }
        return lista;
    }

//    @Override
//    public List<TbTipoReclamoProblema> getListaTipoReclamoOperacional() throws Exception {
//        List<TbTipoReclamoProblema> lista = null;
//        Session s = null;
//        try {
//            s = Sesion.getSesionComercial();
//            lista = tbTipoReclamoProblemaFacadeLocal.getListaTipoReclamoOperacional(s);
//        } catch (Exception e) {
//            throw e;
//        } finally {
//            if (s != null && s.isOpen()) {
//                s.close();
//            }
//        }
//        return lista;
//    }
    @Override
    public List<TbTipoReclamoProblema> getListaTipoReclamoProblemaOperacionalGeneral() throws Exception {
        Session s = null;
        List<TbTipoReclamoProblema> lista = null;
        try {
            s = Sesion.getSesionComercial();
            lista = tbTipoReclamoProblemaFacadeLocal.getListaTipoReclamoProblemaOperacionalGeneral(s);
        } catch (RuntimeException r) {
            verlog.warn(r.getMessage(), r);
            lista = null;
            throw r;
        } finally {
            Sesion.cerrarSession(s);
        }
        return lista;
    }

//       public List<TbTipoReclamoProblema> getListaTipoReclamoProblemaParticularComercial(Session s) throws Exception;
//    
//    public List<TbTipoReclamoProblema> getListaTipoReclamoProblemaParticularOperacional(Session s) throws Exception;
    @Override
    public List<TbTipoReclamoProblema> getListaTipoReclamoProblemaParticularOperacional() throws Exception {
        Session s = null;
        List<TbTipoReclamoProblema> lista = null;
        try {
            s = Sesion.getSesionComercial();
            lista = tbTipoReclamoProblemaFacadeLocal.getListaTipoReclamoProblemaParticularOperacional(s);
        } catch (RuntimeException r) {
            verlog.warn(r.getMessage(), r);
            lista = null;
            throw r;
        } finally {
            Sesion.cerrarSession(s);
        }
        return lista;
    }

    @Override
    public List<TbTipoReclamoProblema> getListaTipoReclamoProblemaParticularComercialNRF() throws Exception {
        Session s = null;
        List<TbTipoReclamoProblema> lista = null;
        try {
            s = Sesion.getSesionComercial();
            lista = tbTipoReclamoProblemaFacadeLocal.getListaTipoReclamoProblemaParticularComercialNRF(s);
        } catch (RuntimeException r) {
            verlog.warn(r.getMessage(), r);
            lista = null;
            throw r;
        } finally {
            Sesion.cerrarSession(s);
        }
        return lista;
    }

    @Override
    public List<TbTipoReclamoProblema> getListaTipoReclamoProblemaGeneralComercialNRF() throws Exception {
        Session s = null;
        List<TbTipoReclamoProblema> lista = null;
        try {
            s = Sesion.getSesionComercial();
            lista = tbTipoReclamoProblemaFacadeLocal.getListaTipoReclamoProblemaGeneralComercialNRF(s);
        } catch (RuntimeException r) {
            verlog.warn(r.getMessage(), r);
            lista = null;
            throw r;
        } finally {
            Sesion.cerrarSession(s);
        }
        return lista;
    }

    @Override
    public List<TbTipoReclamoProblema> getListaProblema() throws Exception {
        Session s = null;
        List<TbTipoReclamoProblema> lista = null;
        try {
            s = Sesion.getSesionComercial();
            lista = tbTipoReclamoProblemaFacadeLocal.getListaProblema(s);
        } catch (RuntimeException r) {
            verlog.warn(r.getMessage(), r);
            lista = null;
            throw r;
        } finally {
            Sesion.cerrarSession(s);
        }
        return lista;
    }

    @Override
    public List<TbTipoReclamoProblema> getListaProblemasGenerales() throws Exception {
        Session s = null;
        List<TbTipoReclamoProblema> lista = null;
        try {
            s = Sesion.getSesionComercial();
            lista = tbTipoReclamoProblemaFacadeLocal.getListaProblemasGenerales(s);
        } catch (RuntimeException r) {
            verlog.warn(r.getMessage(), r);
            lista = null;
            throw r;
        } finally {
            Sesion.cerrarSession(s);
        }
        return lista;
    }

    @Override
    public List<TbTipoReclamoProblema> getListaProblemasParticulares() throws Exception {
        Session s = null;
        List<TbTipoReclamoProblema> lista = null;
        try {
            s = Sesion.getSesionComercial();
            lista = tbTipoReclamoProblemaFacadeLocal.getListaProblemasParticulares(s);
        } catch (RuntimeException r) {
            verlog.warn(r.getMessage(), r);
            lista = null;
            throw r;
        } finally {
            Sesion.cerrarSession(s);
        }
        return lista;
    }

    @Override
    public TbTipoReclamoProblema buscarTipoReclamoProblema(Long id) throws Exception {
        Session s = null;
        TbTipoReclamoProblema problema;
        try {
            s = Sesion.getSesionComercial();
            problema = (TbTipoReclamoProblema) s.get(TbTipoReclamoProblema.class, id);
        } catch (Exception e) {
            throw e;
        } finally {
            Sesion.cerrarSession(s);
        }
        return problema;
    }

    @Override
    public void guardarTipoReclamoProblema(TbTipoReclamoProblema reclamoProblema) throws Exception {
        Session s = null;
        try {
            s = Sesion.getSesionComercial();
            s.save(reclamoProblema);
            s.flush();
        } catch (Exception e) {
            throw e;
        } finally {
            Sesion.cerrarSession(s);
        }

    }

    @Override
    public void eliminarTipoReclamoProblema(TbTipoReclamoProblema reclamoProblema) throws Exception {
        Session s = null;
        try {
            s = Sesion.getSesionComercial();
            s.delete(reclamoProblema);
            s.flush();
        } catch (Exception e) {
            throw e;
        } finally {
            Sesion.cerrarSession(s);
        }

    }

    @Override
    public void actualizarTipoReclamoProblema(TbTipoReclamoProblema reclamoProblema) throws Exception {
        Session s = null;
        try {
            s = Sesion.getSesionComercial();
            s.update(reclamoProblema);
            s.flush();
        } catch (Exception e) {
            throw e;
        } finally {
            Sesion.cerrarSession(s);
        }

    }

    @Override
    public List<TbTipoReclamoProblema> buscarTodos_TipoReclamoProblema() throws Exception {
        List<TbTipoReclamoProblema> lista;
        Session s = null;
        try {
            s = Sesion.getSesionComercial();
            lista = s.createQuery("from TbTipoReclamoProblema as o ").list();
        } finally {
            Sesion.cerrarSession(s);
        }
        return lista;
    }

    @Override
    public TbReclamo registrarReclamo(ObjetoRegistrarReclamo orr) throws Exception {
        Session s = null;
        TbReclamo tbReclamo = null;
        try {
            s = Sesion.getSesionComercial();
            tbReclamo = asignarTbReclamo(s, orr.getPojoReclamo());
            TbReclamoSolicitante tbReclamoSolicitante = obtenerTbReclamoSolicitante(tbReclamo, orr.getDatoSolicitanteReclamo());
            List<TbReclamoDetalleRecibos> listaTbReclamoDetalleRecibos = obtenerListaTbReclamoDetalleRecibos(s, orr.getListaRecibosFacturacion(), tbReclamo);
            TbReclamoMedidorPc tbReclamoMedidorPc = asignarTbReclamoMedidorPc(s, tbReclamo, orr.getPojoReclamo());
            List<TbReclamoPruebas> listaReclamoPruebases = obtenerListaTbReclamoPruebas(tbReclamo, orr.getRelacionPruebasEntregadas());
            List<TbReclamoMesesReclamados> listaMesesReclamados = asignarTbReclamoMesesReclamados(tbReclamo, orr.getListaRecibosFacturacion());
            reclamoDaoLocal.registrarReclamo(s, tbReclamo, tbReclamoSolicitante, listaTbReclamoDetalleRecibos, tbReclamoMedidorPc, listaReclamoPruebases, listaMesesReclamados, orr.getTbReclamoInspeccionExterna(), orr.getTbReclamoInspeccionPersona(), orr.getTbReclamoInspeccionInterna());

        } finally {
            Sesion.cerrarSession(s);
        }
        return tbReclamo;
    }

    /* En ReclamoDao
     public void notificarReclamoToMedicionAndLaboratorio(TbReclamo tbReclamo) throws Exception {
     List<se_TableBeanBinding_UsuariosPorSistema> lista = seguridadDelegate.listaUsuariosPorSistemaAndNumRol(Parametro.IdArea_MEDICION.getInt(), Parametro.RolUsuario_PERFIL_CM_REGPRUCON.getInt());
     int idProvinciaReclamo = tbReclamo.getIdProvincia();
     int idDistritoReclamo = tbReclamo.getIdDistrito();
     int idProvinciaUsuario, idDistritoUsuario;
     for (se_TableBeanBinding_UsuariosPorSistema usuario : lista) {
     idProvinciaUsuario = usuario.getProvincia();
     idDistritoUsuario = usuario.getDistrito();
     if (idProvinciaUsuario == 0 || (idProvinciaUsuario == idProvinciaReclamo && (idDistritoUsuario == 0 || idDistritoUsuario == idDistritoReclamo))) {
     String msj = "SOLICITUD DE CONTRASTACION DE MEDIDOR CON RECLAMO NUM: " + tbReclamo.getIdCorrReclamo() + ". PARA IMPRIMIR FORMATO 7 IR A LA OPCION DEL MENU DUPLICADOS.";
     administrarAlertasDAO.guardarNotificacion("99999999", usuario.getId_usuario(), msj); //USUARIO SISGECO
     }
     }
     }
     */
    @Override
    public TbReclamo buscarTbReclamo(Long id) throws Exception {
        Session s = null;
        TbReclamo reclamo;
        try {
            s = Sesion.getSesionComercial();
            reclamo = (TbReclamo) s.get(TbReclamo.class, id);
        } catch (Exception e) {
            throw e;
        } finally {
            Sesion.cerrarSession(s);
        }
        return reclamo;
    }

    @Override
    public PojoReclamo buscarPojoReclamo(Long id) throws Exception {
        Session s = null;
        PojoReclamo reclamo;
        try {
            s = Sesion.getSesionComercial();
            TbReclamo tbReclamo = (TbReclamo) s.get(TbReclamo.class, id);
            if (tbReclamo == null) {
                throw new ExceptionComercial("RECLAMO NUM. " + id + " NO EXISTE");
            }
            reclamo = new PojoReclamo();
            TbTipoReclamoProblema tbTipoReclamoProblema = tbReclamo.getTbTipoReclamoProblema();
            List<TbTipoReclamoProblemaMedioProbatorio> listaTbTipoReclamoProblemaMedioProbatorio = new ArrayList<TbTipoReclamoProblemaMedioProbatorio>(tbTipoReclamoProblema.getTbTipoReclamoProblemaMedioProbatorioCollection());
            reclamo.setIdCorrReclamo(tbReclamo.getIdCorrReclamo());
            reclamo.setIdTipoReclamoT(tbTipoReclamoProblema.getIdTipoReclamoT());
            reclamo.setFechaInspeccion(tbReclamo.getFechaInspeccion());
            reclamo.setFechaNegociacion(tbReclamo.getFechaNegociacion());
            reclamo.setIdDistritoReclamo(tbReclamo.getIdDistrito());
            reclamo.setIdProvinciaReclamo(tbReclamo.getIdProvincia());
            reclamo.setFlagSolicitaContrastacion(tbReclamo.getFlagUsuarioSolicitaContrastacion());
            reclamo.setRequiereInspeccion(tbReclamo.getFechaInspeccion() != null);//ya no se verifica por cad tipo sino por reclamo pero por fecha por la columna nueva flag_solicita_inspeccion
            reclamo.setIdEstadoReclamoT(tbReclamo.getIdEstadoReclamoT());
            reclamo.setFlagEntregaCartilla(tbReclamo.getFlagEpsEntregaCartilla());
            reclamo.setFundamentoReclamo(tbReclamo.getFundamentoReclamo());
            reclamo.setNumSeguimientoUlt(tbReclamo.getNumSeguimientoUlt());
            reclamo.setIdCorrReclamoProblema(tbReclamo.getTbTipoReclamoProblema().getIdCorrTipoReclamoProblema());
            reclamo.setFlagImprimirFormatosAdicionales(tbReclamo.getFlagImprimirFormatosAdicionales());
            reclamo.setFlagMedioProbatorio(listaTbTipoReclamoProblemaMedioProbatorio != null && !listaTbTipoReclamoProblemaMedioProbatorio.isEmpty());
            reclamo.setFlagAceptaNotificadoEmail(tbReclamo.getFlagAceptaNotificadoEmail());
        } catch (Exception e) {
            throw e;
        } finally {
            Sesion.cerrarSession(s);
        }
        return reclamo;
    }

    private TbReclamo asignarTbReclamo(Session s, PojoReclamo pojoReclamo) throws Exception {
        TbReclamo tbReclamo = new TbReclamo();
        tbReclamo.setFechaReclamo(pojoReclamo.getFechaReclamo());
        tbReclamo.setHoraReclamo(new Fecha(pojoReclamo.getFechaReclamo(), Fecha.DATE_FORMAT_HOUR).getDate());

        TbSuministro tbSuministro = (pojoReclamo.getNumInscripcion() == null) ? null : (TbSuministro) s.getNamedQuery("TbSuministro.findByNumInscripcion").setLong("numInscripcion", pojoReclamo.getNumInscripcion()).uniqueResult();
        //tbReclamo.setIdProvincia((pojoReclamo.getIdProvinciaReclamo() == 0 && pojoReclamo.getIdDistritoReclamo() == 0) ? tbSuministro.getIdProvincia() : pojoReclamo.getIdProvinciaReclamo());
        tbReclamo.setIdProvincia(pojoReclamo.getIdProvinciaReclamo());
        //tbReclamo.setIdDistrito((pojoReclamo.getIdProvinciaReclamo() == 1 && pojoReclamo.getIdDistritoReclamo() == 0) ? 1 : ((pojoReclamo.getIdProvinciaReclamo() == 0 && pojoReclamo.getIdDistritoReclamo() == 0) ? tbSuministro.getIdDistrito() : pojoReclamo.getIdDistritoReclamo()));
        tbReclamo.setIdDistrito(pojoReclamo.getIdDistritoReclamo());
        tbReclamo.setIdUsuario(pojoReclamo.getIdUsuarioRegistroReclamo());
        tbReclamo.setNombreUsuario(pojoReclamo.getNombreUsuarioRegistroReclamo());
        tbReclamo.setTbSuministro(tbSuministro);
        tbReclamo.setFlagEpsEntregaCartilla(pojoReclamo.getFlagEntregaCartilla());
        tbReclamo.setFlagUsuarioSolicitaContrastacion(pojoReclamo.getFlagSolicitaContrastacion());
        tbReclamo.setFundamentoReclamo(pojoReclamo.getFundamentoReclamo());
        tbReclamo.setBreveDescripcion(pojoReclamo.getBreveDescripcionReclamo());
        tbReclamo.setIdCliente(pojoReclamo.getIdDocumentoIdentidadTitular());
        tbReclamo.setIdEstadoReclamoT(pojoReclamo.getIdEstadoReclamoT());
        tbReclamo.setNumSeguimientoUlt(pojoReclamo.getNumSeguimientoUlt());
        tbReclamo.setFechaSeguimientoUlt(pojoReclamo.getFechaSeguimientoUlt());
        tbReclamo.setIdTipoFrecuenciaServicioT(pojoReclamo.getIdTipoFrecuenciaServicio());
        tbReclamo.setIdTipoContinuidadServicioT(pojoReclamo.getIdTipoContinuidadServicio());
        tbReclamo.setFlagTieneActaExtrajudicial(Boolean.FALSE);
        tbReclamo.setFlagReclamoFinalizado(Boolean.FALSE);
        tbReclamo.setIdProvinciaSuministro(pojoReclamo.getIdProvinciaSuministro()); // SI NO HAY SUMINISTRO SE TOMA EL DEL DOMICILIAO PROCESAR
        tbReclamo.setIdDistritoSuministro(pojoReclamo.getIdDistritoSuministro());
        tbReclamo.setFlagSolicitaInspeccion(pojoReclamo.getRequiereInspeccion());
        TbTipoReclamoProblema tbTipoReclamoProblema = (TbTipoReclamoProblema) s.getNamedQuery("TbTipoReclamoProblema.findByIdCorrTipoReclamoProblema").setLong("idCorrTipoReclamoProblema", Long.parseLong(pojoReclamo.getIdCorrTipoReclamoProblema())).uniqueResult();
        tbReclamo.setTbTipoReclamoProblema(tbTipoReclamoProblema);
        tbReclamo.setFlagImprimirFormatosAdicionales(pojoReclamo.getFlagImprimirFormatosAdicionales());
        tbReclamo.setFlagPredioFactibleDeuda(pojoReclamo.getFlagPredioFactibleDeuda());
        tbReclamo.setIdTipoPlataformaT(pojoReclamo.getIdTipoPlataformaT());
        tbReclamo.setIdModalidadProblemaReclamoT(pojoReclamo.getIdModalidadProblemaReclamoT());
        tbReclamo.setFlagVieneDeSolicitudReclamo(pojoReclamo.getFlagVieneDeSolicitudReclamo());
        tbReclamo.setNumSolicitud(pojoReclamo.getNumSolicitud());
        tbReclamo.setObservacionAdicional(pojoReclamo.getObservacionAdicional());
        tbReclamo.setFlagAceptaNotificadoEmail(pojoReclamo.getFlagAceptaNotificadoEmail());
        tbReclamo.setFechaHoraInicioAtencion(pojoReclamo.getFechaHoraInicioAtencion());
        obtenerFechaHoraNegociacionInspeccion(s, tbReclamo, null, tbReclamo.getFlagSolicitaInspeccion());

        System.out.println("pojoReclamo.getRequiereInspeccion(): " + pojoReclamo.getRequiereInspeccion());
        BigInteger numeroNotificacionAudiencia = reclamoDaoLocal.obtenerCorrelativoNotificacionAudiencia(s);
        tbReclamo.setNumeroNotificacionAudiencia(numeroNotificacionAudiencia);
        if (tbReclamo.getFlagSolicitaInspeccion()) {//por cada reclamo se verificará si requiere inspeccion por esos tipos que son opcionales            
            BigInteger numeroNotificacionInspeccion = reclamoDaoLocal.obtenerCorrelativoNotificacionInspeccion(s);
            tbReclamo.setNumeroNotificacionInspeccion(numeroNotificacionInspeccion);
        }
        if (pojoReclamo.getIdCorrProblema() != null) {
            TbProblema tbProblema = (TbProblema) s.getNamedQuery("TbProblema.findByIdCorrTbProblemas").setLong("idCorrTbProblemas", pojoReclamo.getIdCorrProblema()).uniqueResult();
            tbReclamo.setTbProblema(tbProblema);
            tbReclamo.setIdCorrReclamo(tbProblema.getIdCorrTbProblemas()); // EL N° DE SOLICITUD DEL RECLAMO TIENE QUE SER IGUAL AL N° DE SOLICITUD DEL PROBLEMA 
        }
        return tbReclamo;
    }

    @Override
    public Boolean[] existeDiasNegociacionInspeccion(Boolean requiereInspeccion, Long numInscripcion) throws Exception {
        Session s = null;
        Boolean diasNegociacionInspeccion[] = {false, false};
        try {
            s = Sesion.getSesionComercial();
            Fecha fechaActual = new Fecha();
            TbSuministro tbSuministro = (TbSuministro) s.getNamedQuery("TbSuministro.findByNumInscripcion").setLong("numInscripcion", numInscripcion).uniqueResult();
            if (tbSuministro == null) {
                throw new ExceptionComercial("SUMINISTRO NO ENCONTRADO");
            }
            TbDistrito tbDistrito = (TbDistrito) s.getNamedQuery("TbDistrito.findByIdProvinciaIdDistrito").setInteger("idProvincia", tbSuministro.getIdProvincia()).setInteger("idDistrito", tbSuministro.getIdDistrito()).uniqueResult();
            System.out.println("IdCorrLocalidad:" + tbDistrito.getIdCorrLocalidad());

            //if (tbDistrito.getTbDistritoPK().getIdDistrito()==0) throw new ExceptionComercial("ALCANCE DE USUARIO ES " + tbDistrito.getDescripcionDistrito() + ". DEBE TENER UN DISTRITO ESPECIFICADO PARA REGISTRAR EL RECLAMO.");           
            List<TbDiasNegociacion> listaDiasNegociacion = s.getNamedQuery("TbDiasNegociacion.findByIdCorrLocalidadAndProximosFechaActual").setLong("idCorrLocalidad", tbDistrito.getIdCorrLocalidad()).setDate("fechaActual", fechaActual.getDate()).list();
            TbLocalidadParametros localidadParametros = (TbLocalidadParametros) s.getNamedQuery("TbLocalidadParametros.findByIdCorrLocalidad").setLong("idCorrLocalidad", tbDistrito.getIdCorrLocalidad()).uniqueResult();
            TbLocalidad tbLocalidad = tbLocalidadFacadeLocal.find(s, tbDistrito.getIdCorrLocalidad());
            if (localidadParametros == null) {
                throw new ExceptionComercial("NO EXISTE LOCALIDAD PARAMETROS PARA LA LOCALIDAD " + tbLocalidad.getDescripcionLocalidad() + ". AGREGE EN MANT. LOCALIDAD PARAMETROS");
            }

//            boolean flagNegociacionInspeccion = false;
            int cantidadDiasNegociacion = 0;
            int cantidadDiasInspeccion = 0;
            boolean yaTieneFechaInspeccion = false;
            TbDiasNegociacion diaNegociacionActualizar = null;
            TbDiasNegociacion diaInspeccionActualizar = null;
            TbParametros parametro = administrarTablasDAOLocal.obtenerParametro(s, "DIA_MIN_PROGRAMAR_NEGOCIACION");
            if (listaDiasNegociacion != null && !listaDiasNegociacion.isEmpty()) {
                for (TbDiasNegociacion diasNegociacion : listaDiasNegociacion) {
                    System.out.println("======== DiasNegociacion GENERAL: " + diasNegociacion.getDia());

//                    if (flagNegociacionInspeccion) {
                    cantidadDiasNegociacion++;
                    cantidadDiasInspeccion++;

                    System.out.println("cantidadDiasNegociacion : " + cantidadDiasNegociacion);

                    if (cantidadDiasNegociacion >= Integer.valueOf(parametro.getValor()) && cantidadDiasNegociacion <= Parametro.idDiaMaximoNegociacionReclamo.getInt()) {
                        System.out.println("  => obtenerDiaHoraNegociacionValido");
                        diaNegociacionActualizar = obtenerDiaHoraNegociacionValido(diasNegociacion, localidadParametros);
                        if (diaNegociacionActualizar != null) {
                            System.out.println(" *** diaNegociacionActualizar : " + diaNegociacionActualizar.getDia() + " " + diaNegociacionActualizar.getUltimaHoraNegociacionUtilizada());
                            break;
                        }

                    } else if (cantidadDiasNegociacion > Parametro.idDiaMaximoNegociacionReclamo.getInt()) {
                        diaInspeccionActualizar = null;
                        diaNegociacionActualizar = null;
                        break;
                    }

                    System.out.println("cantidadDiasInspeccion : " + cantidadDiasInspeccion);

                    if (requiereInspeccion) {
                        if (!yaTieneFechaInspeccion) {
                            if (cantidadDiasInspeccion >= Parametro.idDiaInspeccionReclamo.getInt()) {
                                System.out.println("  => obtenerDiaHoraInspeccionValido");
                                TbDiasNegociacion diasNegociacionAux = diasNegociacion;
                                diaInspeccionActualizar = obtenerDiaHoraInspeccionValido(diasNegociacionAux, localidadParametros);
                                if (diaInspeccionActualizar != null) {
                                    System.out.println(" *** diaInspeccionActualizar : " + diaInspeccionActualizar.getDia() + " " + diaInspeccionActualizar.getUltimaHoraInspeccionUtilizada());
                                    yaTieneFechaInspeccion = true;
                                }

                            }
                        }
                    }

//                    }
//                    if (diasNegociacion != null) {
//                        String fechaReclamo = new Fecha().getFecha();
//                        String fechaDiaNegociacion = new Fecha(diasNegociacion.getDia(), Fecha.DATE_FORMAT_DEFAULT).getFecha();
//                        if (fechaReclamo.equals(fechaDiaNegociacion)) flagNegociacionInspeccion = true;
//
//                    }
                }
            } else {
                throw new ExceptionComercial("NO EXISTEN DÍAS DE NEGOCIACIÓN PRÓXIMOS AL " + fechaActual.getFecha() + " PARA LA LOCALIDAD " + tbLocalidad.getDescripcionLocalidad());
            }

            if (diaNegociacionActualizar != null) {
                diasNegociacionInspeccion[0] = true;
            }
            if (diaInspeccionActualizar != null) {
                diasNegociacionInspeccion[1] = true;
            }
            verlog.debug("diasNegociacionInspeccion[0]: " + diasNegociacionInspeccion[0] + ". diasNegociacionInspeccion[1]: " + diasNegociacionInspeccion[1]);
        } catch (Exception e) {
            throw e;
        } finally {
            Sesion.cerrarSession(s);
        }
        return diasNegociacionInspeccion;

    }

    @Override
    public synchronized void obtenerFechaHoraNegociacionInspeccion(Session s, TbReclamo tbReclamo, TbRecursoReconsideracion tbRecursoReconsideracion, boolean requiereInspeccion) throws Exception {

        int idProvincia = (tbReclamo != null) ? tbReclamo.getIdProvinciaSuministro() : tbRecursoReconsideracion.getIdProvincia();
        int idDistrito = (tbReclamo != null) ? tbReclamo.getIdDistritoSuministro() : tbRecursoReconsideracion.getIdDistrito();
        String fechaReclamoRecursoReconsideracion = (tbReclamo != null) ? Fecha.cambiarFormatoInmediato(tbReclamo.getFechaReclamo(), Fecha.DATE_FORMAT_DEFAULT) : Fecha.cambiarFormatoInmediato(tbRecursoReconsideracion.getFechaRecursoReconsideracion(), Fecha.DATE_FORMAT_DEFAULT);

        TbDistrito tbDistrito = (TbDistrito) s.getNamedQuery("TbDistrito.findByIdProvinciaIdDistrito").setInteger("idProvincia", idProvincia).setInteger("idDistrito", idDistrito).uniqueResult();
        List<TbDiasNegociacion> listaDiasNegociacion = s.getNamedQuery("TbDiasNegociacion.findByIdCorrLocalidad").setLong("idCorrLocalidad", tbDistrito.getIdCorrLocalidad()).list();
        TbLocalidadParametros localidadParametros = (TbLocalidadParametros) s.getNamedQuery("TbLocalidadParametros.findByIdCorrLocalidad").setLong("idCorrLocalidad", tbDistrito.getIdCorrLocalidad()).uniqueResult();

        int cantidadDiasNegociacion = 0;
        int cantidadDiasInspeccion = 0;
        boolean flagNegociacionInspeccion = false;
        boolean yaTieneFechaInspeccion = false;
        TbDiasNegociacion diaNegociacionActualizar = null;
        TbDiasNegociacion diaInspeccionActualizar = null;
        TbParametros parametro = administrarTablasDAOLocal.obtenerParametro(s, "DIA_MIN_PROGRAMAR_NEGOCIACION");
        for (TbDiasNegociacion diasNegociacion : listaDiasNegociacion) {
            if (flagNegociacionInspeccion) {
                cantidadDiasNegociacion++;
                cantidadDiasInspeccion++;
                // Días máximo de negociación = 10                               
                if (cantidadDiasNegociacion >= Integer.valueOf(parametro.getValor()) && cantidadDiasNegociacion <= Parametro.idDiaMaximoNegociacionReclamo.getInt()) {
                    diaNegociacionActualizar = obtenerDiaHoraNegociacionValido(diasNegociacion, localidadParametros);
                    if (diaNegociacionActualizar != null) {
                        break;
                    }

                } else if (cantidadDiasNegociacion > Parametro.idDiaMaximoNegociacionReclamo.getInt()) {
                    diaInspeccionActualizar = null;
                    diaNegociacionActualizar = null;
                    break;
                }
                if (requiereInspeccion) {
                    if (!yaTieneFechaInspeccion) {
                        if (cantidadDiasInspeccion >= Parametro.idDiaInspeccionReclamo.getInt()) {
                            TbDiasNegociacion diasNegociacionAux = diasNegociacion;
                            diaInspeccionActualizar = obtenerDiaHoraInspeccionValido(diasNegociacionAux, localidadParametros);
                            if (diaInspeccionActualizar != null) {
                                yaTieneFechaInspeccion = true;
                            }
                        }
                    }
                }
            }
            if (diasNegociacion != null) {
                //String fechaReclamo = new Fecha(tbReclamo.getFechaReclamo(), Fecha.DATE_FORMAT_DEFAULT).getFecha();
                String fechaDiaNegociacion = new Fecha(diasNegociacion.getDia(), Fecha.DATE_FORMAT_DEFAULT).getFecha();
                if (fechaReclamoRecursoReconsideracion.equals(fechaDiaNegociacion)) {
                    flagNegociacionInspeccion = true;
                }
            }
        }

        if (diaNegociacionActualizar != null) {
            System.out.println("diaNegociacionActualizar : " + diaNegociacionActualizar.getDia());
            System.out.println("horaNegociacionActualizar : " + diaNegociacionActualizar.getUltimaHoraNegociacionUtilizada());
            s.update(diaNegociacionActualizar);
            s.flush();
            if (tbReclamo != null) {
                tbReclamo.setFechaNegociacion(diaNegociacionActualizar.getDia());
                tbReclamo.setHoraNegociacion(new Fecha(diaNegociacionActualizar.getUltimaHoraNegociacionUtilizada(), Fecha.DATE_FORMAT_HOUR).getDate());
            } else {
                tbRecursoReconsideracion.setFechaNegociacion(diaNegociacionActualizar.getDia());
                tbRecursoReconsideracion.setHoraNegociacion(new Fecha(diaNegociacionActualizar.getUltimaHoraNegociacionUtilizada(), Fecha.DATE_FORMAT_HOUR).getDate());
            }
        }
        if (requiereInspeccion && diaInspeccionActualizar != null) {
            System.out.println("diaInspeccionActualizar : " + diaInspeccionActualizar.getDia());
            System.out.println("horaInspeccionActualizar : " + diaInspeccionActualizar.getUltimaHoraInspeccionUtilizada());
            s.update(diaInspeccionActualizar);
            s.flush();
            if (tbReclamo != null) {
                tbReclamo.setFechaInspeccion(diaInspeccionActualizar.getDia());
                tbReclamo.setHoraInspeccion(new Fecha(diaInspeccionActualizar.getUltimaHoraInspeccionUtilizada(), Fecha.DATE_FORMAT_HOUR).getDate());
            } else {
                tbRecursoReconsideracion.setFechaInspeccion(diaInspeccionActualizar.getDia());
                tbRecursoReconsideracion.setHoraInspeccion(new Fecha(diaInspeccionActualizar.getUltimaHoraInspeccionUtilizada(), Fecha.DATE_FORMAT_HOUR).getDate());
            }
        }
    }

    private TbDiasNegociacion obtenerDiaHoraNegociacionValido(TbDiasNegociacion diasNegociacion, TbLocalidadParametros localidadParametros) throws ExceptionComercial {
        System.out.println("obtenerDiaHoraNegociacionValido : " + diasNegociacion.getDia());

        TbDiasNegociacion tbDiasNegociacion = null;
        if (diasNegociacion.getNumeroNegociadores() > 0) {
            if (diasNegociacion.getUltimaHoraNegociacionUtilizada() == null) {
                if (diasNegociacion.getUltimaHoraNegociacionCantidad() == null) {
                    tbDiasNegociacion = diasNegociacion;
                    tbDiasNegociacion.setUltimaHoraNegociacionUtilizada(localidadParametros.getHorarioNegociacion01Inicio());
                    tbDiasNegociacion.setUltimaHoraNegociacionCantidad(1);

                }
            } else {
                if (diasNegociacion.getUltimaHoraNegociacionUtilizada().compareTo(localidadParametros.getHorarioNegociacion01Fin()) < 0) {
                    tbDiasNegociacion = obtenerUltimaCantidadHoraNegociacion(diasNegociacion, localidadParametros);
                } else {
                    if (diasNegociacion.getUltimaHoraNegociacionUtilizada().compareTo(localidadParametros.getHorarioNegociacion02Fin()) < 0) {
                        tbDiasNegociacion = obtenerUltimaCantidadHoraNegociacion(diasNegociacion, localidadParametros);
                    }
                }
            }
        } else {
            throw new ExceptionComercial("NO HAY NEGOCIADORES PARA LA LOCALIDAD " + localidadParametros.getTbLocalidad().getDescripcionLocalidad() + " EL DÍA: " + new Fecha(diasNegociacion.getDia()).getFecha() + ". AGREGE NEGOCIADORES EN MANT. DIAS NEGOCIACION");
        }
        return tbDiasNegociacion;
    }

    private TbDiasNegociacion obtenerUltimaCantidadHoraNegociacion(TbDiasNegociacion diasNegociacion, TbLocalidadParametros localidadParametros) {
        TbDiasNegociacion tbDiasNegociacion = null;
        if (diasNegociacion.getUltimaHoraNegociacionCantidad() < diasNegociacion.getNumeroNegociadores()) {
            tbDiasNegociacion = diasNegociacion;
            tbDiasNegociacion.setUltimaHoraNegociacionCantidad(diasNegociacion.getUltimaHoraNegociacionCantidad() + 1);
            tbDiasNegociacion.setUltimaHoraNegociacionUtilizada(diasNegociacion.getUltimaHoraNegociacionUtilizada());

        } else {
            Calendar miCalendario = Calendar.getInstance();
            miCalendario.setTime(diasNegociacion.getUltimaHoraNegociacionUtilizada());
            miCalendario.add(Calendar.MINUTE, localidadParametros.getIntervaloNegociaciones());
            diasNegociacion.setUltimaHoraNegociacionUtilizada(miCalendario.getTime());

            if (diasNegociacion.getUltimaHoraNegociacionUtilizada().compareTo(localidadParametros.getHorarioNegociacion01Fin()) < 0) {
                tbDiasNegociacion = diasNegociacion;
                tbDiasNegociacion.setUltimaHoraNegociacionCantidad(1);
            } else if ((diasNegociacion.getUltimaHoraNegociacionUtilizada().compareTo(localidadParametros.getHorarioNegociacion01Fin()) >= 0) && (diasNegociacion.getUltimaHoraNegociacionUtilizada().compareTo(localidadParametros.getHorarioNegociacion02Inicio()) < 0)) {
                tbDiasNegociacion = diasNegociacion;
                tbDiasNegociacion.setUltimaHoraNegociacionCantidad(1);
                tbDiasNegociacion.setUltimaHoraNegociacionUtilizada(localidadParametros.getHorarioNegociacion02Inicio());
            } else if (diasNegociacion.getUltimaHoraNegociacionUtilizada().compareTo(localidadParametros.getHorarioNegociacion02Fin()) < 0) {
                tbDiasNegociacion = diasNegociacion;
                tbDiasNegociacion.setUltimaHoraNegociacionCantidad(1);
            }
            if (tbDiasNegociacion == null) {
                miCalendario.add(Calendar.MINUTE, -localidadParametros.getIntervaloNegociaciones());
                diasNegociacion.setUltimaHoraNegociacionUtilizada(miCalendario.getTime());
            }
        }

        return tbDiasNegociacion;
    }

    private TbDiasNegociacion obtenerDiaHoraInspeccionValido(TbDiasNegociacion diasInspeccion, TbLocalidadParametros localidadParametros) throws ExceptionComercial, Exception {
        System.out.println("obtenerDiaHoraInspeccionValido : " + diasInspeccion.getDia());

        TbDiasNegociacion tbDiasInspeccion = null;
        if (diasInspeccion.getNumeroInspectores() > 0) {
            if (localidadParametros != null) {
                if (diasInspeccion.getUltimaHoraInspeccionUtilizada() == null) {
                    if (diasInspeccion.getUltimaHoraInspeccionCantidad() == null) {
                        tbDiasInspeccion = diasInspeccion;
                        tbDiasInspeccion.setUltimaHoraInspeccionUtilizada(localidadParametros.getHorarioInspeccion01Inicio());
                        tbDiasInspeccion.setUltimaHoraInspeccionCantidad(1);

                    }
                } else {
                    if (diasInspeccion.getUltimaHoraInspeccionUtilizada().compareTo(localidadParametros.getHorarioInspeccion01Fin()) < 0) {
                        tbDiasInspeccion = obtenerUltimaCantidadHoraInspeccion(diasInspeccion, localidadParametros);
                    } else {
                        if (diasInspeccion.getUltimaHoraInspeccionUtilizada().compareTo(localidadParametros.getHorarioInspeccion02Fin()) < 0) {
                            tbDiasInspeccion = obtenerUltimaCantidadHoraInspeccion(diasInspeccion, localidadParametros);
                        }
                    }
                }
            } else {
                throw new ExceptionComercial("NO EXISTE LOCALIDAD PARAMETRO PARA " + servicioUsuario.getUsuarioLogueadoDescripcionProvincia() + " - " + servicioUsuario.getUsuarioLogueadoDescripcionDistrito());
            }
        } else {
            throw new ExceptionComercial("NO HAY INSPECTORES PARA EL DÍA: " + new Fecha(diasInspeccion.getDia()).getFecha() + ". AGREGE INSPECCTORES EN MANT. DIAS NEGOCIACION");
        }
        return tbDiasInspeccion;
    }

    private TbDiasNegociacion obtenerUltimaCantidadHoraInspeccion(TbDiasNegociacion diasInspeccion, TbLocalidadParametros localidadParametros) {
        TbDiasNegociacion tbDiasInspeccion = null;
        if (diasInspeccion.getUltimaHoraInspeccionCantidad() < diasInspeccion.getNumeroInspectores()) {
            tbDiasInspeccion = diasInspeccion;
            tbDiasInspeccion.setUltimaHoraInspeccionCantidad(diasInspeccion.getUltimaHoraInspeccionCantidad() + 1);
            tbDiasInspeccion.setUltimaHoraInspeccionUtilizada(diasInspeccion.getUltimaHoraInspeccionUtilizada());
        } else {
            Calendar miCalendario = Calendar.getInstance();
            miCalendario.setTime(diasInspeccion.getUltimaHoraInspeccionUtilizada());
            miCalendario.add(Calendar.MINUTE, localidadParametros.getIntervaloInspecciones());
            diasInspeccion.setUltimaHoraInspeccionUtilizada(miCalendario.getTime());
            if (diasInspeccion.getUltimaHoraInspeccionUtilizada().compareTo(localidadParametros.getHorarioInspeccion01Fin()) < 0) {
                diasInspeccion.setUltimaHoraInspeccionCantidad(1);
                tbDiasInspeccion = diasInspeccion;
            } else if ((diasInspeccion.getUltimaHoraInspeccionUtilizada().compareTo(localidadParametros.getHorarioInspeccion01Fin()) >= 0) && (diasInspeccion.getUltimaHoraInspeccionUtilizada().compareTo(localidadParametros.getHorarioInspeccion02Inicio()) < 0)) {
                diasInspeccion.setUltimaHoraInspeccionCantidad(1);
                diasInspeccion.setUltimaHoraInspeccionUtilizada(localidadParametros.getHorarioInspeccion02Inicio());
                tbDiasInspeccion = diasInspeccion;
            } else if (diasInspeccion.getUltimaHoraInspeccionUtilizada().compareTo(localidadParametros.getHorarioInspeccion02Fin()) < 0) {
                diasInspeccion.setUltimaHoraInspeccionCantidad(1);
                tbDiasInspeccion = diasInspeccion;
            }
            if (tbDiasInspeccion == null) {
                miCalendario.add(Calendar.MINUTE, -localidadParametros.getIntervaloInspecciones());
                diasInspeccion.setUltimaHoraInspeccionUtilizada(miCalendario.getTime());
            }
        }

        return tbDiasInspeccion;
    }

    private List<TbReclamoDetalleRecibos> obtenerListaTbReclamoDetalleRecibos(Session s, List<TO_ReciboFacturacion> listaTO, TbReclamo tbReclamo) {
        List<TbReclamoDetalleRecibos> listaReclamoDetalleRecibos = null;
        if (listaTO.size() > 0) {
            listaReclamoDetalleRecibos = new ArrayList<TbReclamoDetalleRecibos>(1);
            for (TO_ReciboFacturacion torf : listaTO) {
                System.out.println("torf.getIdCorrRecFac()): " + torf.getIdCorrRecFac());
                TbReciboFacturacion tbReciboFacturacion = (TbReciboFacturacion) s.getNamedQuery("TbReciboFacturacion.findByIdCorrRecfac").setLong("idCorrRecfac", torf.getIdCorrRecFac()).uniqueResult();
                TbReclamoDetalleRecibos tbReclamoDetalleRecibos = new TbReclamoDetalleRecibos();
                tbReclamoDetalleRecibos.setTbReclamo(tbReclamo);
                tbReclamoDetalleRecibos.setTbReciboFacturacion(tbReciboFacturacion);
                //tbReclamoDetalleRecibos.setIdEstadoDocumentoPagoT(Integer.parseInt(torf.getIdEstadoReciboT()));
                tbReclamoDetalleRecibos.setIdEstadoDocumentoPagoT(Integer.valueOf(tbReciboFacturacion.getIdEstadoReciboT()));
                listaReclamoDetalleRecibos.add(tbReclamoDetalleRecibos);
            }
        }
        return listaReclamoDetalleRecibos;
    }

    private TbReclamoMedidorPc asignarTbReclamoMedidorPc(Session s, TbReclamo tbReclamo, PojoReclamo pojoReclamo) throws ExceptionComercial {
        TbReclamoMedidorPc tbReclamoMedidorPc = null;
        if (pojoReclamo.getFlagSolicitaContrastacion()) {
            String id_medidor = obtenerVerificarMedidorParaContrastacion(s, pojoReclamo.getNumInscripcion());
            tbReclamoMedidorPc = new TbReclamoMedidorPc();
            tbReclamoMedidorPc.setIdMedidor(id_medidor);
            tbReclamoMedidorPc.setTbReclamo(tbReclamo);
        }
        return tbReclamoMedidorPc;
    }

    @Override
    public String obtenerVerificarMedidorParaContrastacion(Session s, long numInscripcion) {
        String id_medidor = s.createSQLQuery("select * from sp_cmed_buscar_medidor_asignado(?)").setLong(0, numInscripcion).uniqueResult().toString();
        if (id_medidor == null || id_medidor.length() == 0) {
            throw new ExceptionComercial("EL SUMINISTRO NO TIENE ASIGNADO MEDIDOR PARA PRUEBA DE CONTRASTACIÓN - TIPOLOGIA SELECCIONADA INCORRECTA");
        }
        return id_medidor;
    }

    private List<TbReclamoMesesReclamados> asignarTbReclamoMesesReclamados(TbReclamo tbReclamo, List<TO_ReciboFacturacion> listaTO) {
        List<TbReclamoMesesReclamados> listaTbReclamoMesesReclamados = null;
        if (listaTO.size() > 0) {
            listaTbReclamoMesesReclamados = new ArrayList<TbReclamoMesesReclamados>(1);
            for (TO_ReciboFacturacion torf : listaTO) {
                TbReclamoMesesReclamados tbReclamoMesesReclamados = new TbReclamoMesesReclamados();
                tbReclamoMesesReclamados.setAnioReclamo(torf.getAnioFacturacion());
                tbReclamoMesesReclamados.setMesReclamo(torf.getMesFacturacion());
                tbReclamoMesesReclamados.setMonto(torf.getMontoTotal());
                tbReclamoMesesReclamados.setIdTipoDocumentoPago(Parametro.IdTipoDocumentoPago_RF.getInt());
                tbReclamoMesesReclamados.setNumeroDocumento(torf.getIdCorrRecFac());
                tbReclamoMesesReclamados.setTbReclamo(tbReclamo);
                listaTbReclamoMesesReclamados.add(tbReclamoMesesReclamados);
            }
        }
        return listaTbReclamoMesesReclamados;
    }

    private List<TbReclamoPruebas> obtenerListaTbReclamoPruebas(TbReclamo tbReclamo, List<String> relacionPruebasEntregadas) {
        List<TbReclamoPruebas> listaTbReclamoPruebases = null;
        if (relacionPruebasEntregadas.size() > 0) {
            listaTbReclamoPruebases = new ArrayList<TbReclamoPruebas>(1);
            for (String prueba : relacionPruebasEntregadas) {
                TbReclamoPruebas tbReclamoPruebas = new TbReclamoPruebas();
                tbReclamoPruebas.setDescripcionPrueba(prueba);
                tbReclamoPruebas.setTbReclamo(tbReclamo);
                listaTbReclamoPruebases.add(tbReclamoPruebas);
            }
        }
        return listaTbReclamoPruebases;
    }

    private TbReclamoSolicitante obtenerTbReclamoSolicitante(TbReclamo tbReclamo, DatoSolicitanteReclamo datoSolicitanteReclamo) {
        TbReclamoSolicitante tbReclamoSolicitante = new TbReclamoSolicitante();
        tbReclamoSolicitante.setIdTipoSolicitanteReclamoT(datoSolicitanteReclamo.getIdTipoSolicitanteReclamoT());
        tbReclamoSolicitante.setIdCliente(datoSolicitanteReclamo.getIdCliente());
        tbReclamoSolicitante.setIdTipoDocumentoT(datoSolicitanteReclamo.getIdTipoDocumentoT());
        tbReclamoSolicitante.setNombres(datoSolicitanteReclamo.getNombreCliente());
        tbReclamoSolicitante.setRazonSocial(datoSolicitanteReclamo.getRazon_social());
        tbReclamoSolicitante.setApMaterno(datoSolicitanteReclamo.getApellidoMaterno());
        tbReclamoSolicitante.setApPaterno(datoSolicitanteReclamo.getApellidoPaterno());
        tbReclamoSolicitante.setEmail(datoSolicitanteReclamo.getEmailCliente());
        tbReclamoSolicitante.setTelefono(datoSolicitanteReclamo.getTelefonoCliente());
        //SI ES RECLAMO SIN SUMINISTRO LOS DATOS DE DIRECCION DE SUMINISTRO SERA IGUAL QUE EL DE DOMICILIO PROCESAL
        if (datoSolicitanteReclamo.getNumInscripcion() == null) {
            tbReclamoSolicitante.setProvincia(datoSolicitanteReclamo.getId_provincia_procesal());
            tbReclamoSolicitante.setDistrito(datoSolicitanteReclamo.getId_distrito_procesal());
            tbReclamoSolicitante.setZona(datoSolicitanteReclamo.getZona_procesal());
            tbReclamoSolicitante.setVia(datoSolicitanteReclamo.getVia_procesal());
            tbReclamoSolicitante.setManzana(datoSolicitanteReclamo.getManzana_procesal());
            tbReclamoSolicitante.setLote(datoSolicitanteReclamo.getLote_procesal());
            tbReclamoSolicitante.setNumero((datoSolicitanteReclamo.getNumero_procesal() != null && datoSolicitanteReclamo.getNumero_procesal().length() > 0) ? datoSolicitanteReclamo.getNumero_procesal() : null);
        } else {
            tbReclamoSolicitante.setProvincia(datoSolicitanteReclamo.getId_provincia());
            tbReclamoSolicitante.setDistrito(datoSolicitanteReclamo.getId_distrito());
            tbReclamoSolicitante.setZona(datoSolicitanteReclamo.getZona());
            tbReclamoSolicitante.setVia(datoSolicitanteReclamo.getVia());
            tbReclamoSolicitante.setManzana(datoSolicitanteReclamo.getManzana());
            tbReclamoSolicitante.setLote(datoSolicitanteReclamo.getLote());
            tbReclamoSolicitante.setNumero((datoSolicitanteReclamo.getNumero() != null && datoSolicitanteReclamo.getNumero().length() > 0) ? datoSolicitanteReclamo.getNumero() : null);
        }
        tbReclamoSolicitante.setDireccionPredio(datoSolicitanteReclamo.getDireccionPredio());

        tbReclamoSolicitante.setProvinciaProcesal(datoSolicitanteReclamo.getId_provincia_procesal());
        tbReclamoSolicitante.setDistritoProcesal(datoSolicitanteReclamo.getId_distrito_procesal());
        tbReclamoSolicitante.setZonaProcesal(datoSolicitanteReclamo.getZona_procesal());
        tbReclamoSolicitante.setViaProcesal(datoSolicitanteReclamo.getVia_procesal());
        tbReclamoSolicitante.setManzanaProcesal(datoSolicitanteReclamo.getManzana_procesal());
        tbReclamoSolicitante.setLoteProcesal(datoSolicitanteReclamo.getLote_procesal());
        tbReclamoSolicitante.setNumeroProcesal((datoSolicitanteReclamo.getNumero_procesal() != null && datoSolicitanteReclamo.getNumero_procesal().length() > 0) ? datoSolicitanteReclamo.getNumero_procesal() : null);
        tbReclamoSolicitante.setDireccionProcesal(datoSolicitanteReclamo.getDireccion_procesal());
        tbReclamoSolicitante.setCorreoElectronicoProcesal(datoSolicitanteReclamo.getEmail_procesal());
        tbReclamoSolicitante.setTelefonoCelularProcesal(datoSolicitanteReclamo.getCelular_procesal());

        tbReclamoSolicitante.setTitularSuministro(datoSolicitanteReclamo.getTitularSuministro());
        tbReclamoSolicitante.setTbReclamo(tbReclamo);
        return tbReclamoSolicitante;
    }

    @Override
    public void registrarTbReclamoInspeccionExterna(TbReclamoInspeccionExterna tbReclamoInspeccionExterna) throws Exception {
        Session s = null;
        try {
            s = Sesion.getSesionComercial();
            s.save(tbReclamoInspeccionExterna);
            s.flush();
        } catch (Exception e) {
            throw e;
        } finally {
            Sesion.cerrarSession(s);
        }
    }

    @Override
    public void registrarTbReclamoInspeccionInterna(TbReclamoInspeccionInterna tbReclamoInspeccionInterna) throws Exception {
        Session s = null;
        try {
            s = Sesion.getSesionComercial();
            s.save(tbReclamoInspeccionInterna);
            s.flush();
        } catch (Exception e) {
            throw e;
        } finally {
            Sesion.cerrarSession(s);
        }
    }

    @Override
    public void registrarTbReclamoInspeccionPersona(TbReclamoInspeccionPersona tbReclamoInspeccionPersona) throws Exception {
        Session s = null;
        try {
            s = Sesion.getSesionComercial();
            s.save(tbReclamoInspeccionPersona);
            s.flush();
        } catch (Exception e) {
            throw e;
        } finally {
            Sesion.cerrarSession(s);
        }
    }

    @Override
    public List<TbLocalidadParametros> getListaLocalidadParametros() throws Exception {
        List<TbLocalidadParametros> lista = null;
        Session s = null;
        try {
            s = Sesion.getSesionComercial();
            lista = tbLocalidadParametrosFacadeLocal.findAll(s);
        } catch (Exception e) {
            throw e;
        } finally {
            Sesion.cerrarSession(s);
        }
        return lista;
    }

    @Override
    public List<TbLocalidad> getListaTbLocalidad() throws Exception {
        List<TbLocalidad> lista = null;
        Session s = null;
        try {
            s = Sesion.getSesionComercial();
            lista = tbLocalidadFacadeLocal.findAll(s);
            OrdenaListas.ordenarTbLocalidad(lista, true);
        } catch (Exception e) {
            throw e;
        } finally {
            Sesion.cerrarSession(s);
        }
        return lista;
    }

    @Override
    public TbTipoReclamoProblema getTbTipoReclamoProblema(Long idCorrTipoReclamoProblema) throws Exception {
        TbTipoReclamoProblema tbTipoReclamoProblema = null;
        Session s = null;
        try {
            s = Sesion.getSesionComercial();
            tbTipoReclamoProblema = tbTipoReclamoProblemaFacadeLocal.getTbTipoReclamoProblema(s, idCorrTipoReclamoProblema);
        } catch (Exception e) {
            throw e;
        } finally {
            Sesion.cerrarSession(s);
        }
        return tbTipoReclamoProblema;

    }

    private List<TO_RecorridoReclamo> getRecorridoReclamo(Session s, TbReclamo tbReclamo) {
        List<TO_RecorridoReclamo> listaRecorrido = null;
        List<TbSeguimientoReclamos> listaTbSeguimientoReclamos = new ArrayList<TbSeguimientoReclamos>(tbReclamo.getTbSeguimientoReclamosCollection());
        OrdenaListas.ordenarTbSeguimientoReclamos(listaTbSeguimientoReclamos, true);
        if (listaTbSeguimientoReclamos != null) {
            listaRecorrido = new ArrayList<TO_RecorridoReclamo>(listaTbSeguimientoReclamos.size());
            List<TbObjetoTipo> objetoTipos = servicioListas.getListaTipoAreaSolicitud();
            for (TbSeguimientoReclamos tbSeguimientoReclamos : listaTbSeguimientoReclamos) {
                String idUsuario = tbSeguimientoReclamos.getIdUsuario();
                TbUsuario tbUsuario = servicioUsuario.getUsuario(idUsuario);
                //verlog.info("IdUsuario: " + idUsuario + " - TbUsuario: " + tbUsuario);
                String desUsuario = tbUsuario.getNombreCalculado();
                if (tbUsuario == null) {
                    if (idUsuario.equals(Parametro.idUsuarioSistema_USUARIO_SISTEMA_1.getVal()) || idUsuario.equals(Parametro.idUsuarioSistema_USUARIO_SISTEMA_2.getVal())) {
                        desUsuario = Parametro.idUsuarioSistema_USUARIO_SISTEMA_1.getDescripcion();
                    } else {
                        desUsuario = tbUsuario.getNombreCalculado();
                    }
                }

                TO_RecorridoReclamo recorrido = new TO_RecorridoReclamo();
                recorrido.setIdCorrSeguimientoReclamos(tbSeguimientoReclamos.getIdCorrSeguimientoReclamos().toString());
                recorrido.setFechaTareaRealizada(new Fecha(tbSeguimientoReclamos.getFechaTareaRealizada()).getFecha());
                recorrido.setIdAreaActualT(tbSeguimientoReclamos.getIdAreaActualT());
                recorrido.setTareaAreaActual(tbSeguimientoReclamos.getTareaAreaActual());
                recorrido.setIdAreaSiguienteT(tbSeguimientoReclamos.getIdAreaSiguienteT());
                recorrido.setTareaAreaSiguiente(tbSeguimientoReclamos.getTareaAreaSiguiente());
                recorrido.setFechaSeguimiento(new Fecha(tbSeguimientoReclamos.getFechaSeguimiento()).getFecha());
                recorrido.setIdUsuario(idUsuario);
                recorrido.setDesUsuario(desUsuario);
                recorrido.setIdAreaActualTDesc(Listas.obtenerOT(objetoTipos, recorrido.getIdAreaActualT()).getDescripcion());
                recorrido.setIdAreaSiguienteTDesc(Listas.obtenerOT(objetoTipos, recorrido.getIdAreaSiguienteT()).getDescripcion());
                listaRecorrido.add(recorrido);
            }
        }
        return listaRecorrido;
    }

    @Override
    public TO_SeguimientoReclamo buscarSeguimientoReclamo(long numReclamo) {
        Session s = null;
        TO_SeguimientoReclamo seguimientoReclamo = null;
        try {
            s = Sesion.getSesionComercial();
            TbReclamo tbReclamo = tbReclamoFacadeLocal.find(s, numReclamo);
            if (tbReclamo == null) {
                throw new ExceptionComercial("RECLAMO " + numReclamo + " NO EXISTE");
            }
            TbSuministro tbSuministro = tbReclamo.getTbSuministro();
            TbReclamoSolicitante tbReclamoSolicitante = tbReclamo.getTbReclamoSolicitante();
            List<TO_RecorridoReclamo> listaRecorridoReclamos = getRecorridoReclamo(s, tbReclamo);
            String nombreCompleto = Funciones.getNombreCompleto(tbReclamoSolicitante.getNombres(), tbReclamoSolicitante.getApPaterno(), tbReclamoSolicitante.getApMaterno());
            seguimientoReclamo = new TO_SeguimientoReclamo();
            seguimientoReclamo.setIdCliente(tbReclamoSolicitante.getIdCliente());
            seguimientoReclamo.setCliente(nombreCompleto);
            seguimientoReclamo.setDireccion(tbSuministro == null ? tbReclamoSolicitante.getDireccionPredio() : tbSuministro.getDireccionPredio()); //Cuando haya reclamos sin suministro
            seguimientoReclamo.setLista(listaRecorridoReclamos);
            seguimientoReclamo.setFecha(new Fecha(tbReclamo.getFechaReclamo()).getFecha());
            seguimientoReclamo.setTipoDocReclamo(Parametro.IdTipoDocumentoReclamo_RECLAMO.toTO_ObjetoTipo());
            seguimientoReclamo.setNumDocReclamo(numReclamo);
            Calendar fecInicio = new GregorianCalendar();
            fecInicio.setTime(tbReclamo.getFechaReclamo());
            Calendar fecFin = Calendar.getInstance();
            if (tbReclamo.getFechaTerminado() != null) {
                fecFin.setTime(tbReclamo.getFechaTerminado());
            }

            seguimientoReclamo.setNumDiasTransc(Fecha.numeroDeDiasHabilesEntreFechas(fecInicio, fecFin));
            Parametro par = Parametro.getEstadoReclamo(tbReclamo.getIdEstadoReclamoT());
            seguimientoReclamo.setDesEstadoReclamo(par.getDescripcion());
            seguimientoReclamo.setNumInscripcion(tbSuministro == null ? null : tbSuministro.getNumInscripcion());
        } finally {
            Sesion.cerrarSession(s);
        }
        return seguimientoReclamo;
    }

    @Override
    public Problema buscarProblema(Long numProblema) {
        Session s = null;
        Problema problema = null;
        try {
            s = Sesion.getSesionComercial();
            TbProblema tbProblema = (TbProblema) s.getNamedQuery("TbProblema.findByIdCorrTbProblemas").setLong("idCorrTbProblemas", numProblema).uniqueResult();//tbProblemaFacadeLocal.find(s, numProblema);
            if (tbProblema == null) {
                throw new ExceptionComercial("PROBLEMA " + numProblema + " NO EXISTE");
            }
            problema = new Problema();
            TbTipoReclamoProblema tbTipoReclamoProblema = tbProblema.getTbTipoReclamoProblema();
            List<TbTipoReclamoProblemaMedioProbatorio> listaTbTipoReclamoProblemaMedioProbatorio = new ArrayList<TbTipoReclamoProblemaMedioProbatorio>(tbTipoReclamoProblema.getTbTipoReclamoProblemaMedioProbatorioCollection());
            problema.setIdCorrTbProblemas(tbProblema.getIdCorrTbProblemas());
            problema.setIdCorrTipoReclamoProblema(tbProblema.getTbTipoReclamoProblema().getIdCorrTipoReclamoProblema());
            problema.setIdTipoReclamoT(tbProblema.getTbTipoReclamoProblema().getIdTipoReclamoT());
            problema.setIdTipoProblemaT(tbProblema.getTbTipoReclamoProblema().getIdTipoProblemaT());
            problema.setFecha(new Fecha(tbProblema.getFecha()).getFecha());
            problema.setFechaSeguimientoUlt(new Fecha(tbProblema.getFechaSeguimientoUlt()).getFecha());
            problema.setIdProvincia(tbProblema.getIdProvincia());
            problema.setIdDistrito(tbProblema.getIdDistrito());
            problema.setFlagPendiente(tbProblema.getFlagPendiente());
            problema.setDescripcionCorrTipoReclamoProblema(tbProblema.getTbTipoReclamoProblema().getDescripcion());
            problema.setDescripcionProblema(tbProblema.getDescripcionProblema());
            problema.setDescripcionTipoReclamoT(tbProblema.getTbTipoReclamoProblema().getDescripcion());
            problema.setDniSolicitante(tbProblema.getTbProblemaSolicitante().getDocumentoIdentidad());
            problema.setApellidoPaterno(tbProblema.getTbProblemaSolicitante().getApPaterno());
            problema.setApellidoMaterno(tbProblema.getTbProblemaSolicitante().getApMaterno());
            problema.setNombresSolicitante(tbProblema.getTbProblemaSolicitante().getNombres());
            problema.setDniUsuarioRecepcion(tbProblema.getDniUsuarioRecepcion());
            problema.setEmailSolicitante(tbProblema.getTbProblemaSolicitante().getEmail());//faltan algunos campos de settear
            problema.setFlagMedioProbatorio(listaTbTipoReclamoProblemaMedioProbatorio != null && !listaTbTipoReclamoProblemaMedioProbatorio.isEmpty());
        } finally {
            Sesion.cerrarSession(s);
        }
        return problema;
    }

    private void verificarAreaReclamo(Session s, int idArea, TbReclamo tbReclamo) {
        //int idAreaActualReclamo = reclamoDaoLocal.buscarIdAreaActualReclamo(s, tbReclamo.getIdCorrReclamo());        
        TbSeguimientoReclamos tbSeguimientoReclamosUltimo = tbReclamoFacadeLocal.buscarUltimoSeguimientoReclamo(s, tbReclamo.getIdCorrReclamo());
        int idAreaActualReclamo = Integer.valueOf(tbSeguimientoReclamosUltimo.getIdAreaSiguienteT());
        if (idArea != idAreaActualReclamo) {
            if (Boolean.TRUE.equals(tbReclamo.getFlagReclamoFinalizado()) && Parametro.IdArea_CLIENTE.getVal().equals((tbReclamoFacadeLocal.buscarUltimoSeguimientoReclamo(s, tbReclamo.getIdCorrReclamo())).getIdAreaSiguienteT())) {
                throw new ExceptionReclamos("El reclamo num. " + tbReclamo.getIdCorrReclamo() + " ya finalizó su proceso.");
            } else if (Boolean.TRUE.equals(tbReclamo.getFlagReclamoFinalizado())) {
                throw new ExceptionReclamos("El reclamo num. " + tbReclamo.getIdCorrReclamo() + " ya finalizó su proceso. Sólo falta derivar a usuario.");
            } else {
                throw new ExceptionReclamos("El reclamo num. " + tbReclamo.getIdCorrReclamo() + " no puede atenderse en esta área. Se encuentra en " + Parametro.getArea(String.valueOf(idAreaActualReclamo)).getDescripcion() + ".");
            }
        }
    }

    private void verificarEstadoReclamoParaDerivar(TbReclamo tbReclamo) {
        if (Parametro.IdEstadoReclamo_EN_ATENCION.compare(tbReclamo.getIdEstadoReclamoT())
                || Parametro.IdEstadoReclamo_RECEPCIONADO.compare(tbReclamo.getIdEstadoReclamoT())
                || Parametro.IdEstadoReclamo_NEGOCIACION_RECLAMO_REALIZADA.compare(tbReclamo.getIdEstadoReclamoT())
                || Parametro.IdEstadoReclamo_NEGOCIACION_RECONSIDERACION_REALIZADA.compare(tbReclamo.getIdEstadoReclamoT())
                || Parametro.IdEstadoReclamo_ATENDIDO.compare(tbReclamo.getIdEstadoReclamoT())
                || Parametro.IdEstadoReclamo_ANULADO.compare(tbReclamo.getIdEstadoReclamoT())
                || Parametro.IdEstadoReclamo_APELACION.compare(tbReclamo.getIdEstadoReclamoT())) {
        } else {
            throw new ExceptionReclamos("CASO NO DEFINIDO. ESTADO DEL RECLAMO: " + Parametro.getEstadoReclamo(tbReclamo.getIdEstadoReclamoT()).getDescripcion());
        }
    }

    private void verificarEstadoReclamoParaFinalizacion(TbReclamo tbReclamo) {
        if (Parametro.IdEstadoReclamo_ATENDIDO.compare(tbReclamo.getIdEstadoReclamoT())) {
            throw new ExceptionReclamos("RECLAMO NÚM. " + tbReclamo.getIdCorrReclamo() + " YA HA TERMINADO EL PROCESO");
        } else if (Parametro.IdEstadoReclamo_ANULADO.compare(tbReclamo.getIdEstadoReclamoT())) {
            throw new ExceptionReclamos("RECLAMO NÚM. " + tbReclamo.getIdCorrReclamo() + " SE ENCUENTRA ANULADO");
        }
    }

    private ReclamoAtencion obtenerReclamoAtencion(TbReclamo tbReclamo) {
        ReclamoAtencion reclamoAtencion;
        TbSuministro tbSuministro = tbReclamo.getTbSuministro();
        String nombreCliente = tbReclamo.getTbReclamoSolicitante().getApPaterno() + " " + tbReclamo.getTbReclamoSolicitante().getApMaterno() + ", " + tbReclamo.getTbReclamoSolicitante().getNombres();
        String codCatastral = "";
        String direccion = "";
        String desReclamo = tbReclamo.getBreveDescripcion();
        if (tbSuministro != null) {
            codCatastral = Funciones.generarCodigoCatastral(tbSuministro.getIdProvincia(), tbSuministro.getIdDistrito(), tbSuministro.getIdSector(), tbSuministro.getIdManzana(), tbSuministro.getLote(), tbSuministro.getSublote());
            direccion = tbSuministro.getDireccionPredio();
        }
        reclamoAtencion = new ReclamoAtencion();
        reclamoAtencion.setNumReclamo(tbReclamo.getIdCorrReclamo());
        reclamoAtencion.setCodCatastral(codCatastral);
        reclamoAtencion.setNombreCliente(nombreCliente);
        reclamoAtencion.setDireccion(direccion);
        reclamoAtencion.setDesReclamo(desReclamo);
        return reclamoAtencion;
    }

//    private void finalizarReclamo(Session s, TbReclamo tbReclamo, String observacion) {
//        String dniUsuario = servicioUsuario.getDniUsuario();
//        Date fechaFin = Calendar.getInstance().getTime();
//        tbReclamo.setUsuarioFin(dniUsuario);
//        tbReclamo.setFechaFin(fechaFin);
//        tbReclamo.setObservacionFin(observacion);
//    }
    @Override
    public ReclamoAtencion buscarDatosReclamoParaDerivar(int idArea, long numReclamo) throws RuntimeException {
        ReclamoAtencion rs = null;
        TbReclamo tbReclamo = null;
        Session s = null;
        try {
            s = Sesion.getSesionComercial();
            tbReclamo = tbReclamoFacadeLocal.find(s, numReclamo);
            if (tbReclamo == null) {
                throw new ExceptionReclamos("NO EXISTE RECLAMO " + numReclamo);
            }
            verificarAreaReclamo(s, idArea, tbReclamo);
            verificarEstadoReclamoParaDerivar(tbReclamo);
            rs = obtenerReclamoAtencion(tbReclamo);
        } finally {
            Sesion.cerrarSession(s);
        }
        return rs;
    }

    @Override
    public ReclamoAtencion buscarDatosReclamoFinalizacion(long numReclamo) throws RuntimeException {
        ReclamoAtencion rs = null;
        TbReclamo tbReclamo = null;
        Session s = null;
        try {
            s = Sesion.getSesionComercial();
            tbReclamo = tbReclamoFacadeLocal.find(s, numReclamo);
            if (tbReclamo == null) {
                throw new ExceptionReclamos("NO EXISTE RECLAMO " + numReclamo);
            }
            verificarAreaReclamo(s, Parametro.IdArea_COMERCIALIZACION.getInt(), tbReclamo);
            verificarEstadoReclamoParaFinalizacion(tbReclamo);
            rs = obtenerReclamoAtencion(tbReclamo);
        } finally {
            Sesion.cerrarSession(s);
        }
        return rs;
    }

    @Override
    public TbSeguimientoReclamos buscarUltimoSeguimientoReclamo(long numReclamo) {
        Session s = null;
        TbSeguimientoReclamos tbSeguimientoReclamos = null;
        try {
            s = Sesion.getSesionComercial();
            tbSeguimientoReclamos = tbReclamoFacadeLocal.buscarUltimoSeguimientoReclamo(s, numReclamo);
        } finally {
            Sesion.cerrarSession(s);
        }
        return tbSeguimientoReclamos;
    }

    @Override
    public DataSuministroReclamo buscarDataSuministroReclamo(long numInscripcion, Integer idTipoSolicitante, int idTipoPlataformaT, String idTipoDocumento, String numDocumento) throws Exception {
        Session s = null;
        DataSuministroReclamo dsr = null;
        try {
            s = Sesion.getSesionComercial();

            TbSuministro tbSuministro = null;
            TableBeanBinding_BuscarPredioPorNumInscripcion infoPredioSuministro = null;
            List<TO_ReciboFacturacion> listaReciboFacturacion = null;
            TO_SuministroHeader tosh = null;
            TbSuministroTitular tbSuministroTitular = null;
            TO_Cliente toc = null;            
            List<TbCategoria> listaCategorias = null;
            List<TO_ObjetoTipo> listCategorias = null;                        
            TbClienteOficinaVirtual tbClienteOficinaVirtual = null;            
                    
            tbSuministro = administrarSuministroDAOLocal.buscarSuministro(s, numInscripcion);
            evaluarSuministroParaReclamo(tbSuministro);

            // VALIDACION PARA RECLAMOS POR WEB
            if (Parametro.idTipoPlataformaT_PAGINA_WEB.getInt() == idTipoPlataformaT) {
                String provinciaDeshabilitada = servicioParametros.getParametro("PROVINCIA_DESHABILITADA_RECLAMOS_OV");
                String[] arrayProvinciaDeshabilitada = provinciaDeshabilitada.split(",");
                if (arrayProvinciaDeshabilitada.length > 0) {
                    for (int i = 0; i < arrayProvinciaDeshabilitada.length; i++) {
                        if (arrayProvinciaDeshabilitada[i].equals(String.valueOf(tbSuministro.getIdProvincia()))) {
                            throw new ExceptionComercial("PROBLEMA EN LA CONEXIÓN. POR FAVOR INTÉNTELO MÁS TARDE. DISCULPE LA MOLESTA.");
                        }
                    }                    
                }
                tbClienteOficinaVirtual = verificarClienteSuministroDeOficinaVirtualValido(s, idTipoDocumento, numDocumento, numInscripcion);
                verificarSuministroTieneReclamoPendienteRegistradoOficinaVirtual(s, numInscripcion);
            }

            List<mac_TableBeanBinding_Consulta_Cuenta_Corriente_Cabecera> cuentaCorrienteCabecera = consultaMACDAOLocal.buscarConsultaCuentaCorrienteDatos(s, numInscripcion);
            MontosSuministro montosSuministro = consultaMACDAOLocal.obtenerMontosSuministroCtaCte(s, numInscripcion);

            infoPredioSuministro = administrarSuministroDAOLocal.buscarPredioPorNumInscripcion(s, numInscripcion);
            tbSuministroTitular = administrarSuministroDAOLocal.buscarTbSuministroTitularDeSuministro(s, numInscripcion);            
            toc = (Parametro.idTipoPlataformaT_SISGECO.getInt() == idTipoPlataformaT) ? new TO_Cliente(tbSuministroTitular.getTbCliente()) : ((Parametro.idTipoPlataformaT_PAGINA_WEB.getInt() == idTipoPlataformaT) ? new TO_Cliente(tbClienteOficinaVirtual, tbSuministroTitular.getTbCliente().getTbClientePK().getIdCliente(), tbSuministro.getNombreTitularSuministro(), infoPredioSuministro) : null);           
            if (Parametro.idTipoPlataformaT_SISGECO.getInt() == idTipoPlataformaT) evaluarDatosSuministroReclamo(toc, idTipoSolicitante);            

            tosh = Utiles_Convert_Entidad_TO.convierteSuministroHeaderATO(tbSuministro, tbSuministroTitular, cuentaCorrienteCabecera.get(0), montosSuministro);            
            listaCategorias = bussinessSuministro.obtenerCategoriasDelSuministro(tbSuministro);
            listCategorias = Utiles_Convert_Entidad_TO.convierteCategoriaATO(listaCategorias);
            listaReciboFacturacion = businessBeanBindingRecaudacionLocal.buscarRecibos_del_SuministrosSinReclamo(s, numInscripcion, idTipoPlataformaT);

            // VALIDACION PARA RECLAMOS POR WEB
            if (Parametro.idTipoPlataformaT_PAGINA_WEB.getInt() == idTipoPlataformaT) if (listaReciboFacturacion.isEmpty()) throw new ExceptionComercial("NO TIENE RECIBOS DISPONIBLES PARA SOLICITAR RECLAMO");
            
            String tamMaxMb = servicioParametros.getParametro("MAXIMO_TAMANO_ARCHIVO_SUBIR_MB");

            dsr = new DataSuministroReclamo();
            dsr.setCliente(toc);
            dsr.setSuministroHeader(tosh);
            dsr.setListaCategorias(listCategorias);
            dsr.setListaReciboFacturacion(listaReciboFacturacion);
            dsr.setPredioSuministro(infoPredioSuministro);
            dsr.setMaximoTamanoArchivoSubirMB(Integer.parseInt(tamMaxMb));
            dsr.setFechaHoraInicioAtencion(Fecha.cambiarFormatoInmediato(Calendar.getInstance().getTime(), Fecha.DATE_FORMAT_NOW_MSEC));
        } finally {
            Sesion.cerrarSession(s);
        }
        return dsr;
    }

    private void evaluarDatosSuministroReclamo(TO_Cliente toc, int idTipoSolicitante) {
        boolean esPersonaNatural = true;
        esPersonaNatural = Parametro.IdTipoDocumentoT_DNI.compare(toc.getTbClientePK().getIdTipoDocumentoT());
        if (idTipoSolicitante == Parametro.IdTipoSolicitanteReclamo_TITULAR_CONEXION.getInt() && !esPersonaNatural) {
            throw new ExceptionComercial("EL TITULAR DEL SUMINISTRO NO ES PERSONA NATURAL CON DNI. SELECCIONE OTRO TIPO DE SOLICITANTE");
        }
    }

    private void evaluarSuministroParaReclamo(TbSuministro tbSuministro) {
        if (tbSuministro == null) {
            throw new ExceptionComercial("SUMINISTRO NO EXISTE");
        }
        if (tbSuministro.getTbPredio().getIdEstadoPredioT().equals(Parametro.IdEstadoPredioT_POTENCIAL.getVal())) {
            throw new ExceptionComercial("SUMINISTRO TIENE PREDIO EN ESTADO POTENCIAL VERIFCAR CON ÁREA DE COBRANZA (INCONSISTENCIA).");
        }
        servicioUsuario.verificarUsuarioProvDist(tbSuministro.getIdProvincia(), tbSuministro.getIdDistrito());
    }

    private TbSeguimientoReclamos obtenerTbSeguimientoReclamosDesdeDatosDerivarReclamo(DatosDerivarReclamo ddr) throws ParseException {
        TbSeguimientoReclamos tbSeguimientoReclamos = new TbSeguimientoReclamos();
        tbSeguimientoReclamos.setFechaSeguimiento(Calendar.getInstance().getTime());
        tbSeguimientoReclamos.setFechaTareaRealizada(Fecha.getDate(ddr.getFechaTareaRealizada()));
        tbSeguimientoReclamos.setIdAreaActualT(ddr.getIdAreaActual());
        tbSeguimientoReclamos.setTareaAreaActual(ddr.getTareaRealizada());
        tbSeguimientoReclamos.setTareaAreaSiguiente(ddr.getTareaAreaSiguiente());
        tbSeguimientoReclamos.setIdAreaSiguienteT(ddr.getIdAreaSiguiente());
        tbSeguimientoReclamos.setIdUsuario(ddr.getIdusuario());
        return tbSeguimientoReclamos;
    }

    @Override
    public TbSeguimientoReclamos derivarReclamo(DatosDerivarReclamo ddr) {
        Session s = null;
        TbSeguimientoReclamos tbSeguimientoReclamos = null;
        try {
            s = Sesion.getSesionComercial();
            TbReclamo tbReclamo = tbReclamoFacadeLocal.find(s, ddr.getNumReclamo());
            if (tbReclamo == null) {
                throw new ExceptionReclamos("NO EXISTE RECLAMO " + ddr.getNumReclamo());
            }
            tbSeguimientoReclamos = obtenerTbSeguimientoReclamosDesdeDatosDerivarReclamo(ddr);
            //cada accion debe tener su estado, aqui se modificaba por eso se comento.
            //tbReclamo.setIdEstadoReclamoT(Parametro.IdEstadoReclamo_EN_ATENCION.getVal());
            tbSeguimientoReclamos.setTbReclamo(tbReclamo);
            //HAY DEFINIR EN QUE PARTE SE TERMINA UN RECLAMO. POR ERROR PUEDEN FINALIZARLO AQUÍ
            if (Parametro.IdArea_CLIENTE.compare(tbSeguimientoReclamos.getIdAreaSiguienteT())) {
                tbSeguimientoReclamos.getTbReclamo().setIdEstadoReclamoT(Parametro.IdEstadoReclamo_ATENDIDO.getVal());
            }
            reclamoDaoLocal.derivarReclamo(s, tbSeguimientoReclamos);
        } catch (ParseException ex) {
            verlog.warn("ERROR EN PARSEO DE FECHA");
        } finally {
            Sesion.cerrarSession(s);
        }
        return tbSeguimientoReclamos;
    }

    @Override
    public TO_InspeccionInternaExterna buscarInspeccionInternaExterna(Integer TipoBusqueda, Long numDocumento) throws Exception {
        TO_InspeccionInternaExterna toiie = null;
        Session s = null;
        try {
            s = Sesion.getSesionComercial();

            switch (TipoBusqueda) {
                case 1:
                    verificarReclamoParaInsp(s, numDocumento);
                    break;
                case 2:
                    verificaRecursoReconsideracionParaIns(s, numDocumento);
                    break;
            }

            TbReclamoInspeccionInterna tbReclamoInspeccionInterna = reclamoDaoLocal.buscarTbReclamoInspeccionInterna(s, TipoBusqueda, numDocumento);
            TbReclamoInspeccionPersona tbReclamoInspeccionPersonaInterna = null;
            List<TbReclamoInspeccionInternaInstalaciones> instalacioneses = new ArrayList<TbReclamoInspeccionInternaInstalaciones>();
            if (tbReclamoInspeccionInterna != null) {
                tbReclamoInspeccionPersonaInterna = reclamoDaoLocal.buscarTbReclamoInspeccionPersona(s, tbReclamoInspeccionInterna.getIdCorrTbReclamoInspeccionPersona().longValue());
                instalacioneses = reclamoDaoLocal.buscarInspeccionInternaInstalaciones(s, tbReclamoInspeccionInterna.getIdCorrReclamoInspeccionInterna());
            }
            TbReclamoInspeccionExterna tbReclamoInspeccionExterna = reclamoDaoLocal.buscarTbReclamoInspeccionExterna(s, TipoBusqueda, numDocumento);
            if (tbReclamoInspeccionInterna != null && tbReclamoInspeccionExterna != null) {
                TO_TbReclamoInspeccionInterna totrii = new TO_TbReclamoInspeccionInterna();
                totrii.setNumInscripcion(tbReclamoInspeccionInterna.getNumInscripcion());
                totrii.setNombres(tbReclamoInspeccionInterna.getNombres());
                totrii.setApPaterno(tbReclamoInspeccionInterna.getApPaterno());
                totrii.setApMaterno(tbReclamoInspeccionInterna.getApMaterno());
                totrii.setIdCliente(tbReclamoInspeccionInterna.getIdCliente());
                totrii.setRazonSocial(tbReclamoInspeccionInterna.getRazonSocial());
                totrii.setVia(tbReclamoInspeccionInterna.getVia());
                totrii.setZona(tbReclamoInspeccionInterna.getZona());
                totrii.setNumero(tbReclamoInspeccionInterna.getNumero());
                totrii.setManzana(tbReclamoInspeccionInterna.getManzana());
                totrii.setLote(tbReclamoInspeccionInterna.getLote());
                totrii.setIdProvincia(tbReclamoInspeccionInterna.getIdProvincia());
                totrii.setIdDistrito(tbReclamoInspeccionInterna.getIdDistrito());
                TbDistrito tbDistrito = servicioListas.buscarDistrito(tbReclamoInspeccionInterna.getIdProvincia(), tbReclamoInspeccionInterna.getIdDistrito());
                totrii.setNombreProvincia(tbDistrito.getTbProvincia().getDescripcionProvincia());
                totrii.setNombreDistrito(tbDistrito.getDescripcionDistrito());

                if (tbReclamoInspeccionInterna.getFecha() != null) {
                    totrii.setsFecha(new Fecha(tbReclamoInspeccionInterna.getFecha()).getFecha());
                    totrii.setNIdProvincia(tbReclamoInspeccionInterna.getNIdProvincia());
                    totrii.setNIdDistrito(tbReclamoInspeccionInterna.getNIdDistrito());
                    totrii.setNZona(tbReclamoInspeccionInterna.getNZona());
                    totrii.setNVia(tbReclamoInspeccionInterna.getNVia());
                    totrii.setNManzana(tbReclamoInspeccionInterna.getNManzana());
                    totrii.setNLote(tbReclamoInspeccionInterna.getNLote());
                    totrii.setNNumero(tbReclamoInspeccionInterna.getNNumero());
                } else {
                    TbSuministro tbSuministro = (TbSuministro) s.getNamedQuery("TbSuministro.findByNumInscripcion").setLong("numInscripcion", tbReclamoInspeccionInterna.getNumInscripcion()).uniqueResult();
                    TbPredioDireccion tbPredioDireccion = tbSuministro.getTbPredio().getTbPredioDireccion();
                    totrii.setNIdProvincia(tbReclamoInspeccionInterna.getIdProvincia());
                    totrii.setNIdDistrito(tbReclamoInspeccionInterna.getIdDistrito());
                    totrii.setNZona("" + tbPredioDireccion.getTbZona().getNumZona());
                    totrii.setNVia("" + tbPredioDireccion.getTbVia().getNumVia());
                    totrii.setNManzana(tbPredioDireccion.getManzana());
                    totrii.setNLote(tbPredioDireccion.getLote());
                    totrii.setNNumero(tbPredioDireccion.getNumero());
                }

                if (tbReclamoInspeccionExterna.getHoraInicio() != null) {
                    totrii.setsHoraInicio(new Fecha(tbReclamoInspeccionInterna.getHoraInicio(), Fecha.HORA_FORMAT_LOCALE).getFecha());
                }
                if (tbReclamoInspeccionExterna.getHoraFin() != null) {
                    totrii.setsHoraFin(new Fecha(tbReclamoInspeccionInterna.getHoraFin(), Fecha.HORA_FORMAT_LOCALE).getFecha());
                }

                totrii.setIdMedidor(tbReclamoInspeccionInterna.getIdMedidor());
                totrii.setDiametroMedidor(tbReclamoInspeccionInterna.getDiametroMedidor());
                totrii.setMedidorUltimaLectura(tbReclamoInspeccionInterna.getMedidorUltimaLectura());
                totrii.setNroSocial(tbReclamoInspeccionInterna.getNroSocial());
                totrii.setNroDomestica(tbReclamoInspeccionInterna.getNroDomestica());
                totrii.setNroComercial(tbReclamoInspeccionInterna.getNroComercial());
                totrii.setNroIndustrial(tbReclamoInspeccionInterna.getNroIndustrial());
                totrii.setNroEstatal(tbReclamoInspeccionInterna.getNroEstatal());

                totrii.setNroSocialOcupada(tbReclamoInspeccionInterna.getNroSocialOcupada());
                totrii.setNroSocialDesocupada(tbReclamoInspeccionInterna.getNroSocialDesocupada());
                totrii.setNroDomesticaOcupada(tbReclamoInspeccionInterna.getNroDomesticaOcupada());
                totrii.setNroDomesticaDesocupada(tbReclamoInspeccionInterna.getNroDomesticaDesocupada());
                totrii.setNroComercialOcupada(tbReclamoInspeccionInterna.getNroComercialOcupada());
                totrii.setNroComercialDesocupada(tbReclamoInspeccionInterna.getNroComercialDesocupada());
                totrii.setNroIndustrialOcupada(tbReclamoInspeccionInterna.getNroIndustrialOcupada());
                totrii.setNroIndustrialDesocupada(tbReclamoInspeccionInterna.getNroIndustrialDesocupada());
                totrii.setNroEstatalOcupada(tbReclamoInspeccionInterna.getNroEstatalOcupada());
                totrii.setNroEstatalDesocupada(tbReclamoInspeccionInterna.getNroEstatalDesocupada());
                totrii.setIdEstadoAbastecimientoInspeccionT(tbReclamoInspeccionInterna.getIdEstadoAbastecimientoInspeccionT());
                if (tbReclamoInspeccionPersonaInterna != null) {
                    totrii.setPersonaPresenteNombres(tbReclamoInspeccionPersonaInterna.getPersonaPresenteNombres());
                    totrii.setPersonaPresenteDni(tbReclamoInspeccionPersonaInterna.getPersonaPresenteDni());
                    totrii.setIdPersonaPresenteTipoT(tbReclamoInspeccionPersonaInterna.getIdPersonaPresenteTipoT());
                    totrii.setPersonaPresenteFlagEsReclamante(tbReclamoInspeccionPersonaInterna.getPersonaPresenteFlagEsReclamante());
                    totrii.setPersonaPresenteObservaciones(tbReclamoInspeccionPersonaInterna.getPersonaPresenteObservaciones());
                }
                if (!instalacioneses.isEmpty()) {
                    List<TO_TbReclamoInspeccionInternaInstalaciones> instalaciones = new ArrayList<TO_TbReclamoInspeccionInternaInstalaciones>();
                    for (TbReclamoInspeccionInternaInstalaciones instalacion : instalacioneses) {
                        TO_TbReclamoInspeccionInternaInstalaciones totriii = new TO_TbReclamoInspeccionInternaInstalaciones();
                        totriii.setCantidad(instalacion.getCantidad());
                        totriii.setIdTipoInstalacionT(instalacion.getIdTipoInstalacionT());
                        totriii.setIdTipoEstadoInstalacionT(instalacion.getIdTipoEstadoInstalacionT());
                        instalaciones.add(totriii);
                    }
                    totrii.setInstalaciones(instalaciones);
                }
                totrii.setObservacionInstalaciones(tbReclamoInspeccionInterna.getObservacionInstalaciones());
                totrii.setFlagFugasNovisibles(tbReclamoInspeccionInterna.getFlagFugasNovisibles());
                totrii.setFlagFugasVisibles(tbReclamoInspeccionInterna.getFlagFugasVisibles());
                totrii.setFlagInspeccionInternaRealizada(tbReclamoInspeccionInterna.getFlagInspeccionRealizada());
                totrii.setNumActa(tbReclamoInspeccionInterna.getNumActa());

                TO_TbReclamoInspeccionExterna totrie = new TO_TbReclamoInspeccionExterna();
                totrie.setNumInscripcion(tbReclamoInspeccionExterna.getNumInscripcion());
                if (tbReclamoInspeccionExterna.getFecha() != null) {
                    totrie.setsFecha(new Fecha(tbReclamoInspeccionExterna.getFecha()).getFecha());
                }
                if (tbReclamoInspeccionExterna.getHoraInicio() != null) {
                    totrie.setsHoraInicio(new Fecha(tbReclamoInspeccionExterna.getHoraInicio(), Fecha.HORA_FORMAT_LOCALE).getFecha());
                }
                if (tbReclamoInspeccionExterna.getHoraFin() != null) {
                    totrie.setsHoraFin(new Fecha(tbReclamoInspeccionExterna.getHoraFin(), Fecha.HORA_FORMAT_LOCALE).getFecha());
                }

                totrie.setIdMedidor(tbReclamoInspeccionExterna.getIdMedidor());
                totrie.setIdDiametroT(tbReclamoInspeccionExterna.getIdDiametroT());
                // En controlador con JSONSerializer.toJSON(inspeccionInternaExterna).toString() el null se pierde. -1 para identificarlo en al vistas
                totrie.setMedidorLectura(tbReclamoInspeccionExterna.getMedidorLectura() == null ? -1 : tbReclamoInspeccionExterna.getMedidorLectura());
                totrie.setFlagFunciona(tbReclamoInspeccionExterna.getFlagFunciona());
                totrie.setFlagFugaEnCaja(tbReclamoInspeccionExterna.getFlagFugaEnCaja());
                totrie.setIdTipoFugaCajaMedidorT(tbReclamoInspeccionExterna.getIdTipoFugaCajaMedidorT());
                totrie.setIdUbicacionCajaAguaT(tbReclamoInspeccionExterna.getIdUbicacionCajaAguaT());
                totrie.setObservacionesMedidor(tbReclamoInspeccionExterna.getObservacionesMedidor());
                totrie.setIdEstadoSuministroInspeccionT(tbReclamoInspeccionExterna.getIdEstadoSuministroInspeccionT());
                totrie.setIdTipoAbastecimientoInspeccionT(tbReclamoInspeccionExterna.getIdTipoAbastecimientoInspeccionT());
                totrie.setNumeroHorasServicio(tbReclamoInspeccionExterna.getNumeroHorasServicio() == null ? -1 : tbReclamoInspeccionExterna.getNumeroHorasServicio());
                totrie.setObservacionesSuministro(tbReclamoInspeccionExterna.getObservacionesSuministro());
                totrie.setPersonaPresenteNombres(tbReclamoInspeccionExterna.getPersonaPresenteNombres());
                totrie.setPersonaPresenteDni(tbReclamoInspeccionExterna.getPersonaPresenteDni());
                totrie.setIdPersonaPresenteTipoT(tbReclamoInspeccionExterna.getIdPersonaPresenteTipoT());
                totrie.setPersonaPresenteFlagEsReclamante(tbReclamoInspeccionExterna.getPersonaPresenteFlagEsReclamante());
                totrie.setPersonaPresenteObservaciones(tbReclamoInspeccionExterna.getPersonaPresenteObservaciones());
                totrie.setFlagFugaNoVisible(tbReclamoInspeccionExterna.getFlagFugaNoVisible());
                totrie.setFlagFugaVisible(tbReclamoInspeccionExterna.getFlagFugaVisible());
                totrie.setFlagConexionClandestina(tbReclamoInspeccionExterna.getFlagConexionClandestina());
                totrie.setFlagPresionNormal(tbReclamoInspeccionExterna.getFlagPresionNormal());
                totrie.setNumeroPisos(tbReclamoInspeccionExterna.getNumeroPisos() == null ? -1 : tbReclamoInspeccionExterna.getNumeroPisos());
                totrie.setFlagInspeccionExternaRealizada(tbReclamoInspeccionExterna.getFlagInspeccionRealizada());
                totrie.setNumActa(tbReclamoInspeccionExterna.getNumActa());
                toiie = new TO_InspeccionInternaExterna(totrii, totrie);
                toiie.setFechaHoraInicioAtencion(Fecha.cambiarFormatoInmediato(Calendar.getInstance().getTime(), Fecha.DATE_FORMAT_NOW_MSEC));
            }

        } catch (Exception ex) {
            verlog.warn(ex.getMessage(), ex);
            throw ex;
        } finally {
            Sesion.cerrarSession(s);
        }
        return toiie;
    }

    @Override
    public boolean guardarInspeccionInternaExterna(Integer tipoBusqueda, TO_TbReclamoInspeccionInterna totrii, TO_TbReclamoInspeccionExterna totrie) throws Exception, ExceptionComercial {
        Session s = null;
        boolean guardar = false;
        try {
            s = Sesion.getSesionComercial();
            Long numDocumento = 0l;
            switch (tipoBusqueda) {
                case 1:
                    numDocumento = totrii.getIdReclamo();
                    break;
                case 2:
                    numDocumento = totrii.getIdCorrRecursoReconsideracion();
                    break;
            }

            TbReclamoInspeccionInterna tbReclamoInspeccionInterna = reclamoDaoLocal.buscarTbReclamoInspeccionInterna(s, tipoBusqueda, numDocumento);
            tbReclamoInspeccionInterna.setFecha(totrii.getFecha());
            tbReclamoInspeccionInterna.setHoraInicio(totrii.getHoraInicio());
            tbReclamoInspeccionInterna.setHoraFin(totrii.getHoraFin());
            tbReclamoInspeccionInterna.setIdMedidor(totrii.getIdMedidor());
            tbReclamoInspeccionInterna.setDiametroMedidor(totrii.getDiametroMedidor());
            tbReclamoInspeccionInterna.setMedidorUltimaLectura(totrii.getMedidorUltimaLectura());
            tbReclamoInspeccionInterna.setNroSocial(totrii.getNroSocial());
            tbReclamoInspeccionInterna.setNroDomestica(totrii.getNroDomestica());
            tbReclamoInspeccionInterna.setNroComercial(totrii.getNroComercial());
            tbReclamoInspeccionInterna.setNroIndustrial(totrii.getNroIndustrial());
            tbReclamoInspeccionInterna.setNroEstatal(totrii.getNroEstatal());
            tbReclamoInspeccionInterna.setNIdProvincia(totrii.getNIdProvincia());
            tbReclamoInspeccionInterna.setNIdDistrito(totrii.getNIdDistrito());
            tbReclamoInspeccionInterna.setNZona(totrii.getNZona());
            tbReclamoInspeccionInterna.setNVia(totrii.getNVia());
            tbReclamoInspeccionInterna.setNManzana(totrii.getNManzana());
            tbReclamoInspeccionInterna.setNLote(totrii.getNLote());
            tbReclamoInspeccionInterna.setNNumero(totrii.getNNumero());
            tbReclamoInspeccionInterna.setNroSocialOcupada(totrii.getNroSocialOcupada());
            tbReclamoInspeccionInterna.setNroSocialDesocupada(totrii.getNroSocialDesocupada());
            tbReclamoInspeccionInterna.setNroDomesticaOcupada(totrii.getNroDomesticaOcupada());
            tbReclamoInspeccionInterna.setNroDomesticaDesocupada(totrii.getNroDomesticaDesocupada());
            tbReclamoInspeccionInterna.setNroComercialOcupada(totrii.getNroComercialOcupada());
            tbReclamoInspeccionInterna.setNroComercialDesocupada(totrii.getNroComercialDesocupada());
            tbReclamoInspeccionInterna.setNroIndustrialOcupada(totrii.getNroIndustrialOcupada());
            tbReclamoInspeccionInterna.setNroIndustrialDesocupada(totrii.getNroIndustrialDesocupada());
            tbReclamoInspeccionInterna.setNroEstatalOcupada(totrii.getNroEstatalOcupada());
            tbReclamoInspeccionInterna.setNroEstatalDesocupada(totrii.getNroEstatalDesocupada());
            tbReclamoInspeccionInterna.setIdEstadoAbastecimientoInspeccionT(totrii.getIdEstadoAbastecimientoInspeccionT());
            tbReclamoInspeccionInterna.setObservacionInstalaciones(totrii.getObservacionInstalaciones());
            tbReclamoInspeccionInterna.setFlagFugasNovisibles(totrii.getFlagFugasNovisibles());
            tbReclamoInspeccionInterna.setFlagFugasVisibles(totrii.getFlagFugasVisibles());
            tbReclamoInspeccionInterna.setFlagInspeccionRealizada(totrii.getFlagInspeccionInternaRealizada());
            tbReclamoInspeccionInterna.setNumActa(totrii.getNumActa());
            TbReclamoInspeccionPersona tbReclamoInspeccionPersonaInterna = null;
            if (tbReclamoInspeccionInterna != null) {
                tbReclamoInspeccionPersonaInterna = reclamoDaoLocal.buscarTbReclamoInspeccionPersona(s, tbReclamoInspeccionInterna.getIdCorrTbReclamoInspeccionPersona().longValue());
                tbReclamoInspeccionPersonaInterna.setPersonaPresenteNombres(totrii.getPersonaPresenteNombres());
                tbReclamoInspeccionPersonaInterna.setIdPersonaPresenteTipoT(totrii.getIdPersonaPresenteTipoT());
                tbReclamoInspeccionPersonaInterna.setPersonaPresenteDni(totrii.getPersonaPresenteDni());
                tbReclamoInspeccionPersonaInterna.setPersonaPresenteFlagEsReclamante(totrii.getPersonaPresenteFlagEsReclamante());
                tbReclamoInspeccionPersonaInterna.setPersonaPresenteObservaciones(totrii.getPersonaPresenteObservaciones());
                tbReclamoInspeccionPersonaInterna.setTbReclamoInspeccionInterna(tbReclamoInspeccionInterna);
            }
            List<TbReclamoInspeccionInternaInstalaciones> instalaciones = new ArrayList<TbReclamoInspeccionInternaInstalaciones>();
            List<TO_TbReclamoInspeccionInternaInstalaciones> to_instalaciones = totrii.getInstalaciones();
            for (TO_TbReclamoInspeccionInternaInstalaciones to_instalacion : to_instalaciones) {
                TbReclamoInspeccionInternaInstalaciones instalacion = new TbReclamoInspeccionInternaInstalaciones();
                instalacion.setTbReclamoInspeccionInterna(tbReclamoInspeccionInterna);
                instalacion.setIdTipoEstadoInstalacionT(to_instalacion.getIdTipoEstadoInstalacionT());
                instalacion.setIdTipoInstalacionT(to_instalacion.getIdTipoInstalacionT());
                instalacion.setCantidad(to_instalacion.getCantidad());
                instalaciones.add(instalacion);
            }

            TbReclamoInspeccionExterna tbReclamoInspeccionExterna = reclamoDaoLocal.buscarTbReclamoInspeccionExterna(s, tipoBusqueda, numDocumento);
            tbReclamoInspeccionExterna.setFecha(totrie.getFecha());
            tbReclamoInspeccionExterna.setHoraInicio(totrie.getHoraInicio());
            tbReclamoInspeccionExterna.setHoraFin(totrie.getHoraFin());
            tbReclamoInspeccionExterna.setIdMedidor(totrie.getIdMedidor());
            tbReclamoInspeccionExterna.setIdDiametroT(totrie.getIdDiametroT());
            tbReclamoInspeccionExterna.setMedidorLectura(totrie.getMedidorLectura());
            tbReclamoInspeccionExterna.setFlagFunciona(totrie.getFlagFunciona());
            tbReclamoInspeccionExterna.setFlagFugaEnCaja(totrie.getFlagFugaEnCaja());
            tbReclamoInspeccionExterna.setIdTipoFugaCajaMedidorT(totrie.getIdTipoFugaCajaMedidorT());
            tbReclamoInspeccionExterna.setIdUbicacionCajaAguaT(totrie.getIdUbicacionCajaAguaT());
            tbReclamoInspeccionExterna.setObservacionesMedidor(totrie.getObservacionesMedidor());
            tbReclamoInspeccionExterna.setIdEstadoSuministroInspeccionT(totrie.getIdEstadoSuministroInspeccionT());
            tbReclamoInspeccionExterna.setIdTipoAbastecimientoInspeccionT(totrie.getIdTipoAbastecimientoInspeccionT());
            tbReclamoInspeccionExterna.setNumeroHorasServicio(totrie.getNumeroHorasServicio());
            tbReclamoInspeccionExterna.setObservacionesSuministro(totrie.getObservacionesSuministro());
            tbReclamoInspeccionExterna.setPersonaPresenteNombres(totrie.getPersonaPresenteNombres());
            tbReclamoInspeccionExterna.setIdPersonaPresenteTipoT(totrie.getIdPersonaPresenteTipoT());
            tbReclamoInspeccionExterna.setPersonaPresenteDni(totrie.getPersonaPresenteDni());
            tbReclamoInspeccionExterna.setPersonaPresenteFlagEsReclamante(totrie.getPersonaPresenteFlagEsReclamante());
            tbReclamoInspeccionExterna.setPersonaPresenteObservaciones(totrie.getPersonaPresenteObservaciones());
            tbReclamoInspeccionExterna.setFlagFugaNoVisible(totrie.getFlagFugaNoVisible());
            tbReclamoInspeccionExterna.setFlagFugaVisible(totrie.getFlagFugaVisible());
            tbReclamoInspeccionExterna.setFlagConexionClandestina(totrie.getFlagConexionClandestina());
            tbReclamoInspeccionExterna.setFlagPresionNormal(totrie.getFlagPresionNormal());
            tbReclamoInspeccionExterna.setNumeroPisos(totrie.getNumeroPisos());
            tbReclamoInspeccionExterna.setFlagInspeccionRealizada(totrie.getFlagInspeccionExternaRealizada());
            tbReclamoInspeccionExterna.setNumActa(totrie.getNumActa());
            tbReclamoInspeccionExterna.setFechaHoraInicioAtencion(totrie.getFechaHoraInicioAtencion());

            reclamoDaoLocal.guardarInspeccionInternaExterna(s, tbReclamoInspeccionInterna, tbReclamoInspeccionPersonaInterna, tbReclamoInspeccionExterna, instalaciones);

            guardar = true;

        } catch (Exception e) {
            throw e;
        } finally {
            Sesion.cerrarSession(s);
        }
        return guardar;
    }

    private void verificarReclamoParaInsp(Session s, Long numReclamo) {
        TbReclamo tbReclamo = tbReclamoFacadeLocal.find(s, numReclamo);
        if (tbReclamo == null) {
            throw new ExceptionComercial("RECLAMO N&deg; " + numReclamo + " NO EXISTE");
        }
        servicioUsuario.verificarUsuarioProvDist(tbReclamo.getIdProvinciaSuministro(), tbReclamo.getIdDistritoSuministro());

        String idEstadoReclamoT = tbReclamo.getIdEstadoReclamoT();
        if (Parametro.IdEstadoReclamo_ATENDIDO.compare(idEstadoReclamoT)) {
            throw new ExceptionComercial("EL RECLAMO N&deg; " + tbReclamo.getIdCorrReclamo() + " SE  ENCUENTRA ATENDIDO");
        }

        TbNegociacion tbNegociacion = tbReclamo.getTbNegociacion();
        if (tbNegociacion != null) {
            throw new ExceptionComercial("EL RECLAMO N&deg; " + tbReclamo.getIdCorrReclamo() + " CUENTA CON UNA NEGOCIACION");
        }
        //Solo hay una resolucion por negociacion
        //Collection<TbReclamosResoluciones> tbReclamosResolucionesCollection = tbNegociacion.getTbReclamosResolucionesCollection();
//        TbReclamosResoluciones tbReclamosResoluciones = tbNegociacion.getTbReclamosResoluciones();
//        if (tbReclamosResoluciones != null) {
//            throw new ExceptionComercial("EL RECLAMO CON N&deg; " + tbReclamo.getIdCorrReclamo() + " CUENTA CON UNA RESOLUCIÓN");
//        }

        //Collection<TbRecursoApelacion> tbRecursoApelacionCollection = tbReclamo.getTbRecursoApelacionCollection();
        TbRecursoApelacion tbRecursoApelacion = tbReclamo.getTbRecursoApelacion();
        if (tbRecursoApelacion != null) {
            throw new ExceptionComercial("EL RECLAMO N&deg; " + tbReclamo.getIdCorrReclamo() + " CUENTA CON UN RECURSO DE APELACION");
        }
        //List<TbRecursoReconsideracion> reconsideracions = (List<TbRecursoReconsideracion>) tbReclamo.getTbRecursoReconsideracionCollection();
        TbRecursoReconsideracion tbRecursoReconsideracion = tbReclamo.getTbRecursoReconsideracion();
        if (tbRecursoReconsideracion != null) {
            throw new ExceptionComercial("EL RECLAMO N&deg; " + tbReclamo.getIdCorrReclamo() + " CUENTA CON UN RECURSO DE RECONSIDERACION");
        }

        if (tbReclamo.getTbReclamoInspeccionInternaCollection().isEmpty() && tbReclamo.getTbReclamoInspeccionInternaCollection().isEmpty()) {
            throw new ExceptionComercial("EL RECLAMO N&deg; " + tbReclamo.getIdCorrReclamo() + " SEGUN SU TIPOLOGÍA NO GENERA INSPECCIONES. PUEDE NEGOCIAR DIRECTAMENTE.");
        }
    }

    private void verificaRecursoReconsideracionParaIns(Session s, Long numRecursoReconsideracion) {
        TbRecursoReconsideracion tbRecursoReconsideracion = tbRecursoReconsideracionFacadeLocal.find(s, numRecursoReconsideracion);
        if (tbRecursoReconsideracion == null) {
            throw new ExceptionComercial("RECURSO DE RECONSIDERACI&Oacute;N N&deg; " + numRecursoReconsideracion + " NO EXISTE");
        }
        servicioUsuario.verificarUsuarioProvDist(tbRecursoReconsideracion.getIdProvincia(), tbRecursoReconsideracion.getIdDistrito());
    }

    @Override
    public List<ca_TableBeanBinding_ReclamosPendientes> obtenerReclamosPendientes(long numDoc, Parametro tipoDocumentoReclamo, String idArea, int idProvincia, int idDistrito, String fechaInicial, String fechaFinal, Integer estadoProblema) throws ParseException {
        Session s = null;
        List<ca_TableBeanBinding_ReclamosPendientes> listaPendienteses = null;
        try {
            s = Sesion.getSesionComercial();
//            int idProvincia = Integer.parseInt(servicioUsuario.getUsuarioLogueadoProvincia());
//            int idDistrito = Integer.parseInt(servicioUsuario.getUsuarioLogueadoDistrito());
            listaPendienteses = reclamoDaoLocal.obtenerReclamosPendientes(s, numDoc, tipoDocumentoReclamo, idArea, idProvincia, idDistrito, fechaInicial, fechaFinal, estadoProblema);
            for (ca_TableBeanBinding_ReclamosPendientes tbbrp : listaPendienteses) {
                String idAreaAnterior = tbbrp.getIdAreaAnterior();
                Parametro area = Parametro.getArea(idAreaAnterior);
                if (area != null) {
                    tbbrp.setDescAreaAnterior(area.getDescripcion());
                }
                String idAreaActual = tbbrp.getIdAreaActual();
                Parametro areaActual = Parametro.getArea(idAreaActual);
                if (areaActual != null) {
                    tbbrp.setDescAreaActual(areaActual.getDescripcion());
                }
                Calendar fecInicial = new GregorianCalendar();
                fecInicial.setTime(tbbrp.getFechaRegistro());
                Calendar fecFinal = Calendar.getInstance();
                int tiempoAtencionCola = Fecha.numeroDeDiasHabilesEntreFechas(fecInicial, fecFinal);
                tbbrp.setTiempoAtencionCola(tiempoAtencionCola);
                int ta = tbbrp.getTiempoAtencion();
                int taco = tbbrp.getTiempoAtencionCola();
                int tacr = Parametro.Tiempo_Atencion_Reclamo_Critico.getInt();
                int estadoTiempoAtencion = (taco > ta) ? 3 : (ta - taco <= tacr) ? 2 : 1;//1:normal, 2:por acabar, 3:acabado
                tbbrp.setIdEstadoTiempoAtencion(estadoTiempoAtencion);
                tbbrp.setMensajeDias(obtenerMensajeParaDocumento(s, tbbrp.getIdCorrDocumento(), tipoDocumentoReclamo, tiempoAtencionCola, ta, tbbrp.getFechaRegistro()));
            }
//            for (ca_TableBeanBinding_ReclamosPendientes tableBeanBinding_SolicitudesPendientes : listaPendienteses) {
//                TbObjetoTipo obtenerOT = Listas.obtenerOT(ltd, tableBeanBinding_SolicitudesPendientes.getIdAreaActualT());
//                if (obtenerOT != null) {
//                    tableBeanBinding_SolicitudesPendientes.setIdAreaActualTDesc(obtenerOT.getDescripcion());
//                }
//                TbObjetoTipo obtenerOT2 = Listas.obtenerOT(ltd, tableBeanBinding_SolicitudesPendientes.getIdAreaSiguienteT());
//                if (obtenerOT2 != null) {
//                    tableBeanBinding_SolicitudesPendientes.setIdAreaSiguienteTDesc(obtenerOT.getDescripcion());
//                }
//                //verlog.debug("(new Fecha()).getDate(): "+(new Fecha()).getDate()+ "\n Date: "+ Calendar.getInstance().getTime() + "\n Tiempo restante: "+ tiempoAtencionRestante);                                 
//                Fecha may = new Fecha(Calendar.getInstance().getTime());
//                Fecha men = new Fecha(Fecha.cambiarFormato(tableBeanBinding_SolicitudesPendientes.getFechaRegistro(), Fecha.DATE_FORMAT_BASIC_1, Fecha.DATE_FORMAT_BASIC_2));
//                int tiempoAtencionCola = (int) (new Fecha()).getDiff(may, men, Fecha.CHAR_DAY);
//                tableBeanBinding_SolicitudesPendientes.setTiempoAtencionCola(tiempoAtencionCola);
//                tableBeanBinding_SolicitudesPendientes.setTiempoAtencionCritico(Parametro.Tiempo_Atencion_Solicitud_Critico.getInt());
//                int ta = tableBeanBinding_SolicitudesPendientes.getTiempoAtencion();
//                int taco = tableBeanBinding_SolicitudesPendientes.getTiempoAtencionCola();
//                int tacr = tableBeanBinding_SolicitudesPendientes.getTiempoAtencionCritico();
//                int estadoTiempoAtencion = (taco > ta) ? 3 : (ta - taco <= tacr) ? 2 : 1;//1:normal, 2:por acabar, 3:acabado
//                tableBeanBinding_SolicitudesPendientes.setEstadoTiempoAtencion(estadoTiempoAtencion);
//            }

        } finally {
            Sesion.cerrarSession(s);
        }
        return listaPendienteses;
    }

    @Override
    public ReclamoParaApelacion buscarDatosRecursoApelacion(Long numRecursoApelacion) throws ExceptionComercial, Exception {
        Session s = null;
        ReclamoParaApelacion reclamoParaApelacion = null;
        try {
            s = Sesion.getSesionComercial();
            TbRecursoApelacion tbRecursoApelacion = tbRecursoApelacionFacadeLocal.find(s, numRecursoApelacion);
            verificaTbRecursoApelacion(s, tbRecursoApelacion);
            TbReclamo tbReclamo = tbReclamoFacadeLocal.find(s, tbRecursoApelacion.getTbReclamo().getIdCorrReclamo());
            reclamoParaApelacion = generarReclamoParaApelacion(null, tbReclamo, null, null, null);

        } catch (RuntimeException e) {
            throw e;
        } finally {
            Sesion.cerrarSession(s);
        }
        return reclamoParaApelacion;
    }

    private void verificaTbRecursoApelacion(Session s, TbRecursoApelacion tbRecursoApelacion) {
        if (tbRecursoApelacion == null) {
            throw new ExceptionComercial("RECURSO DE APELACI&Oacute;N NO EXISTE");
        }
        TbSolicitudAplicacion tbSolicitudAplicacion = reclamoDaoLocal.buscarSolicitudAplicacionPorNumRecursoApelacion(s, tbRecursoApelacion.getIdCorrRecursoApelacion());
        if (tbSolicitudAplicacion != null) {
            throw new ExceptionComercial("RESOLUCIÓN SUNASS PERTENECE A APELACIÓN N° " + tbRecursoApelacion.getIdCorrRecursoApelacion() + " Y YA TIENE SOLICITUD DE APLICACIÓN N° " + tbSolicitudAplicacion.getIdCorrTbSolicitudAplicacion());
        }
        TbReclamo tbReclamo = tbRecursoApelacion.getTbReclamo();
        if (Boolean.TRUE.equals(tbReclamo.getFlagReclamoFinalizado())) {
            throw new ExceptionComercial(tbReclamo.getObservacionFin());
        }
    }

    @Override
    public Long guardarTbSolicitudAplicacion(TO_TbSolicitudAplicacion totsa) throws Exception, ExceptionComercial {
        Long idCorrTbSolicitudAplicacion = null;
        Session s = null;
        try {
            s = Sesion.getSesionComercial();
            TbRecursoApelacionResolucionSunass tbRecursoApelacionResolucionSunass = (TbRecursoApelacionResolucionSunass) s.getNamedQuery("TbRecursoApelacionResolucionSunass.findByRsAnioNumero").setString("rsAnio", totsa.getAnioResolucionSunass()).setString("rsNumero", totsa.getNumResolucionSunass()).uniqueResult();
            if (tbRecursoApelacionResolucionSunass == null) {
                throw new ExceptionComercial("RESOLUCION DE SUNASS NO ENCONTRADA.");
            }
            TbRecursoApelacion tbRecursoApelacion = tbRecursoApelacionResolucionSunass.getTbRecursoApelacion(); //tbRecursoApelacionFacadeLocal.find(s, totsa.getNumRecursoAplicacion());
            tbRecursoApelacion.setIdEstadoApelacionT(Parametro.IdEstadoApelacion_SOLICITUD_APLICACION.getVal());
            TbSolicitudAplicacion tbSolicitudAplicacion = new TbSolicitudAplicacion();
            tbSolicitudAplicacion.setFechaSolicitud(new Fecha().getDate());
            tbSolicitudAplicacion.setHoraSolicitud(new Fecha().getDate());
            tbSolicitudAplicacion.setContenido(totsa.getContenido());
            tbSolicitudAplicacion.setPromedioCantidad(totsa.getPromedioCantidad());
            tbSolicitudAplicacion.setPromedioDuracion(totsa.getPromedioDuracion());
            tbSolicitudAplicacion.setPromedioFlagEstablecer(totsa.getPromedioFlagEstablecer());
            tbSolicitudAplicacion.setIdUsuario(servicioUsuario.getDniUsuario());
            tbSolicitudAplicacion.setNombreUsuario(servicioUsuario.getUsuarioLogueado());
            tbSolicitudAplicacion.setFechaHoraInicioAtencion(totsa.getFechaHoraInicioAtencion());
            tbSolicitudAplicacion.setTbRecursoApelacion(tbRecursoApelacion);
            List<TO_ReciboFacturacionParaSolicitudAplicacion> lista = totsa.getListaRecibosFacturacionParaSolicitudAplicacion();
            List<TbSolicitudAplicacionMesesRefacturar> listaTbSolicitudAplicacionMesesRefacturar = getListaTbSolicitudAplicacionMesesRefacturar(s, lista);
            idCorrTbSolicitudAplicacion = reclamoDaoLocal.guardarSolicitudAplicacion(s, tbRecursoApelacion, tbSolicitudAplicacion, listaTbSolicitudAplicacionMesesRefacturar);
        } catch (Exception ex) {
            throw ex;
        } finally {
            Sesion.cerrarSession(s);
        }
        return idCorrTbSolicitudAplicacion;
    }

    public String obtenerMensajeParaDocumento(Session s, long numDoc, Parametro tipoDocumentoReclamo, int tiempoAtencionCola, int tiempoAtencion, Date fechaRegistro) {
        String mensaje = "";
        Calendar fecInicial = new GregorianCalendar();
        Calendar fecFinal = Calendar.getInstance();
        int numDias = 0;
        switch (tipoDocumentoReclamo) {
            case IdTipoDocumentoReclamo_RECLAMO:
                TbReclamo tbReclamo = tbReclamoFacadeLocal.find(s, numDoc);
                if (tbReclamo != null) {
                    TbNegociacion tbNegociacion = tbReclamo.getTbNegociacion();
                    if (tbNegociacion != null) {
                        TbReclamosResoluciones tbReclamosResoluciones = tbNegociacion.getTbReclamosResoluciones();
                        if (tbReclamosResoluciones != null) {
                            fecInicial.setTime(tbReclamosResoluciones.getFechaProceso());
                            numDias = Fecha.numeroDeDiasHabilesEntreFechas(fecInicial, fecFinal);
                            mensaje = numDias > Parametro.NumDiasMaximoParaNotificarResolucion.getInt() ? "RECLAMO EN SILENCIO ADMINISTRATIVO POSITIVO"
                                    : "TIENE " + (Parametro.NumDiasMaximoParaNotificarResolucion.getInt() - numDias) + " DIAS PARA NOTIFICAR";
                            break;
                        }
                    }
                    mensaje = tiempoAtencionCola > Parametro.numDiasMaximoParaAtenderReclamo.getInt() ? "RECLAMO EN SILENCIO ADMINISTRATIVO POSITIVO"
                            : "LE FALTAN " + (Parametro.numDiasMaximoParaAtenderReclamo.getInt() - tiempoAtencionCola) + " DIAS PARA ATENDER";
                }
                break;
            case IdTipoDocumentoReclamo_APELACION:
                fecInicial.setTime(fechaRegistro);
                numDias = Fecha.numeroDeDiasHabilesEntreFechas(fecInicial, fecFinal);
                mensaje = numDias > Parametro.numDiasMaximoParaAtenderApelacion.getInt() ? "FUERA DEL PLAZO DE ATENCION" : "DENTRO DEL PLAZO DE ATENCION";
                break;
            case IdTipoDocumentoReclamo_RECONSIDERACION:
                fecInicial.setTime(fechaRegistro);
                numDias = Fecha.numeroDeDiasHabilesEntreFechas(fecInicial, fecFinal);
                mensaje = numDias > Parametro.numDiasMaximoParaAtenderReconsideracion.getInt() ? "RECONSIDERACION EN SILENCIO ADMINISTRATIVO POSITIVO"
                        : "LE FALTAN " + (Parametro.numDiasMaximoParaAtenderReconsideracion.getInt() - numDias) + " DIAS PARA ATENDER";
                break;
            case IdTipoDocumentoReclamo_PROBLEMA:
                mensaje = tiempoAtencionCola > tiempoAtencion ? "PROBLEMA CON OPCION A RECLAMO" : "PROBLEMA ESTA DENTRO DEL PLAZO DE ATENCION";
                break;
        }
        return mensaje;
    }

    @Override
    public ReclamoParaApelacion buscarDatosRecursoApelacionDesdeResolucionSUNASS(String numResolucionSunass, String anio) throws ExceptionComercial, Exception {
        Session s = null;
        ReclamoParaApelacion reclamoParaApelacion = null;
        TbRecursoApelacionResolucionSunass tbRecursoApelacionResolucionSunass;
        try {
            s = Sesion.getSesionComercial();
            tbRecursoApelacionResolucionSunass = (TbRecursoApelacionResolucionSunass) s.getNamedQuery("TbRecursoApelacionResolucionSunass.findByRsAnioNumero").setString("rsAnio", anio).setString("rsNumero", numResolucionSunass).uniqueResult();
            if (tbRecursoApelacionResolucionSunass == null) {
                throw new ExceptionComercial("RESOLUCION DE SUNASS NO ENCONTRADA.");
            }
            TbRecursoApelacion tbRecursoApelacion = tbRecursoApelacionResolucionSunass.getTbRecursoApelacion();
            verificaTbRecursoApelacion(s, tbRecursoApelacion);
            TbReclamo tbReclamo = tbReclamoFacadeLocal.find(s, tbRecursoApelacion.getTbReclamo().getIdCorrReclamo());
            reclamoParaApelacion = generarReclamoParaApelacion(null, tbReclamo, 1, null, null);
        } catch (RuntimeException e) {
            throw e;
        } finally {
            Sesion.cerrarSession(s);
        }
        return reclamoParaApelacion;
    }

    public TableBeanBinding_Recurso_Apelacion buscarTableBeanBindingRecursoApelacion(long numApelacion) throws Exception {
        Session s = null;
        TableBeanBinding_Recurso_Apelacion tableBeanBindingRecursoApelacion = null;
        try {
            s = Sesion.getSesionComercial();
            tableBeanBindingRecursoApelacion = reclamoDaoLocal.buscarTableBeanBindingRecursoApelacion(s, numApelacion);
        } finally {
            Sesion.cerrarSession(s);
        }
        return tableBeanBindingRecursoApelacion;
    }

    @Override
    public Long registrarActaExtrajudicial(TbReclamoActaExtrajudicial tbReclamoActaExtrajudicial) throws Exception {
        Session s = null;
        Long numRecursoApelacionActaExtrajudicial = null;
        try {
            s = Sesion.getSesionComercial();
            numRecursoApelacionActaExtrajudicial = reclamoDaoLocal.registrarActaExtrajudicial(s, tbReclamoActaExtrajudicial, tbReclamoFacadeLocal);
        } catch (Exception e) {
            verlog.warn(e.getMessage(), e);
            throw e;
        } finally {
            Sesion.cerrarSession(s);
        }
        return numRecursoApelacionActaExtrajudicial;
    }

    @Override
    public TO_CartaUsuarioParametros registraCartaUsuario(TbZonalCartas tbZonalCartas) throws Exception {
        TO_CartaUsuarioParametros tO_CartaUsuarioParametros = null;
        Session s = null;
        Date now = Calendar.getInstance().getTime();
        String inicialZonal = null;
        TbDistrito tbDistrito = null;
        Long numCartaMunicipalidadRoturaPavimento = null;
        try {
            s = Sesion.getSesionComercial();
            /* cuando no habia pantalla de inicio para llenar id_provincia e id_distrito
            inicialZonal = Funciones.obtenerInicialZonalPorProvincia(Integer.parseInt(servicioUsuario.getUsuarioLogueadoProvincia()));
            tbDistrito = tbDistritoFacadeLocal.find(s, new TbDistritoPK(Integer.valueOf(servicioUsuario.getUsuarioLogueadoProvincia()), Integer.valueOf(servicioUsuario.getUsuarioLogueadoDistrito())));
             */
            inicialZonal = Funciones.obtenerInicialZonalPorProvincia(tbZonalCartas.getIdProvincia());
            tbDistrito = tbDistritoFacadeLocal.find(s, new TbDistritoPK(tbZonalCartas.getIdProvincia(), tbZonalCartas.getIdDistrito()));
            if (tbDistrito.getIdCorrZonal() == null) {
                throw new ExceptionComercial("PARA GENERAR CARTA A USUARIO DEBE TENER ASIGNADO UN DISTRITO EN ESPECIFICO");
            }
            int anioActual = new Fecha(now).getAnio();
            numCartaMunicipalidadRoturaPavimento = consultaMACDAOLocal.obtenerCorrelativoDocumento(s, Parametro.opcCorrNumCarta_ZONAL.getVal(),
                    tbDistrito.getIdCorrZonal(), anioActual);

            tbZonalCartas.setCartaNumero(numCartaMunicipalidadRoturaPavimento);
            tbZonalCartas.setIdCorrZonal(tbDistrito.getIdCorrZonal());
            tbZonalCartas.setFechaRegistro(now);
            //tbZonalCartas.setIdUsuario(this.servicioUsuario.getDniUsuario());
            tbZonalCartas.setCartaAnio(anioActual);
            s.persist(tbZonalCartas);
            s.flush();
            generarAccionCartaUsuario(tbZonalCartas, s);
            tO_CartaUsuarioParametros = new TO_CartaUsuarioParametros();
            tO_CartaUsuarioParametros.setIdCorrCartaUsuario(tbZonalCartas.getIdCorrZonalCartas());
            tO_CartaUsuarioParametros.setCabeceraCarta("CARTA N&deg; &ensp;&ensp;" + tbZonalCartas.getCartaNumero() + "-" + tbZonalCartas.getCartaAnio() + "-EPS GRAU SA-JZ"
                    + inicialZonal);
        } finally {
            Sesion.cerrarSession(s);
        }
        return tO_CartaUsuarioParametros;
    }

    @Override
    public TbZonalCartas buscarTbZonalCartas(Long numCarta) throws Exception {
        TbZonalCartas tbZonalCartas = null;
        Session s = null;
        try {
            s = Sesion.getSesionComercial();
            tbZonalCartas = (TbZonalCartas) s.getNamedQuery("TbZonalCartas.findByIdCorrZonalCartas").setLong("idCorrZonalCartas", numCarta).uniqueResult();
        } finally {
            Sesion.cerrarSession(s);
        }
        return tbZonalCartas;
    }

    private void generarAccionCartaUsuario(TbZonalCartas tbZonalCartas, Session s) throws Exception {
        if (tbZonalCartas == null) {
            throw new ExceptionComercial("CARTA NO ENCONTRADA");
        }
        TbAccion tbAccion = null;
        TbPeriodo tbPeriodo = null;
        TbSuministro tbSuministro = (TbSuministro) s.getNamedQuery("TbSuministro.findByNumInscripcion").setLong("numInscripcion", tbZonalCartas.getNumInscripcion()).uniqueResult();
        if (tbSuministro == null) {
            throw new ExceptionComercial("SUMINISTRO NO ENCONTRADO");
        }
        tbAccion = new TbAccion();
        tbAccion.setFechaRegistro(tbZonalCartas.getFechaRegistro());
        tbAccion.setIdProvincia(tbSuministro.getIdProvincia());
        tbAccion.setIdDistrito(tbSuministro.getIdDistrito());
        tbAccion.setIdCiclo(tbSuministro.getTbCiclo().getTbCicloPK().getIdCiclo());
        tbAccion.setIdUsuario(this.servicioUsuario.getDniUsuario());
        tbPeriodo = administrarPadronLecturasDAOLocal.buscarPeriodoActual(s);
        tbAccion.setIdPeriodoAnio(tbPeriodo.getTbPeriodoPK().getIdPeriodoAnio());
        tbAccion.setIdPeriodoMes(tbPeriodo.getTbPeriodoPK().getIdPeriodoMes());
        tbAccion.setFlagPorOcurrencia(Boolean.FALSE);

        TbAccionCliente tbAccionCliente = new TbAccionCliente();
        tbAccionCliente.setTbSuministro(tbSuministro);
        tbAccionCliente.setDireccion(tbSuministro.getDireccionPredio());
        tbAccionCliente.setNombreCliente(tbSuministro.getDireccionTitularSuministro());
        tbAccionCliente.setTbAccion(tbAccion);
        int codSistema = Parametro.IdAreaCas_Comercializacion.getInt();
        int codTipoAccion = Parametro.IdTipoAccion_DistribucionComunicacionUsuarioContinua.getInt();
        TbTipoClasificacionAccionArea tbTipoClasificacionAccionArea = this.consultaCASDAOLocal.getTipoAccionBySistemaIndividuales(s, codSistema, codTipoAccion);
        Boolean inserto = registrarAccionesDAOLocal.registraAccionIndividual(s, tbAccion, tbAccionCliente, tbTipoClasificacionAccionArea);
    }

    @Override
    public ReclamoParaActaExtrajudicial buscarDatosReclamoParaRegistrarActaExtrajudicial(long numReclamo) throws ExceptionComercial, Exception {
        Session s = null;
        ReclamoParaActaExtrajudicial reclamoParaActaExtrajudicial = null;
        try {
            s = Sesion.getSesionComercial();
            TbReclamo tbReclamo = tbReclamoFacadeLocal.find(s, numReclamo);
            verificarTbReclamoParaRegistrarActaExtrajudicial(tbReclamo);
            tbReclamoFacadeLocal.verificarNotificacionResolucion(s, tbReclamo);
            tbReclamoFacadeLocal.verificarTieneQueja(tbReclamo);
            reclamoParaActaExtrajudicial = generarReclamoParaRegistrarActaExtrajudicial(tbReclamo);
        } catch (ExceptionComercial e) {
            verlog.warn("buscarDatosReclamoParaRegistrarActaExtrajudicial: " + e.toString(), e);
            throw e;
        } finally {
            Sesion.cerrarSession(s);
        }
        return reclamoParaActaExtrajudicial;
    }

    private void verificarTbReclamoParaRegistrarActaExtrajudicial(TbReclamo tbReclamo) {
        if (tbReclamo == null) {
            throw new ExceptionComercial("RECLAMO NO EXISTE");
        }
        if (Boolean.TRUE.equals(tbReclamo.getFlagReclamoFinalizado())) {
            throw new ExceptionComercial(tbReclamo.getObservacionFin());
        }
        servicioUsuario.verificarUsuarioProvDist(tbReclamo.getIdProvinciaSuministro(), tbReclamo.getIdDistritoSuministro());

        if (tbReclamo.getTbNegociacion() != null) {
            //PARA SOLUCIONAR LOS CASOS DE RECLAMOS QUE TENGA NEGOCIACION FUNDADA CON APELACIÓN CON RESOLUCION SUNASS QUE INFIQUE REBAJA PERO NO SE PUEDE HACER CON SOL DE APLICACION
            TbNegociacion tbNegociacion = tbReclamo.getTbNegociacion();
            TbRecursoApelacion tbRecursoApelacion = tbReclamo.getTbRecursoApelacion();
            TbRecursoApelacionResolucionSunass tbRecursoApelacionResolucionSunass = (tbRecursoApelacion == null) ? null : tbRecursoApelacion.getTbRecursoApelacionResolucionSunass();
            // AHORA DEBE PERMITIRSE QUE SE FINALICEN ASÍ TENGAN LOS RECLAMOS NEGOCIACON FUNDADA
            // if (tbNegociacion.getFlagFundado() == Boolean.TRUE && tbRecursoApelacionResolucionSunass == null) {
            //throw new ExceptionComercial("EL RECLAMO ES FUNDADO SEGUN NEGOCIACIÓN N° " + tbNegociacion.getIdCorrNegociacion() + ". VERIFIQUE SI HAY RECIBOS POR REFACTURAR. ");
            // }
        }

        TbRecursoReconsideracion tbRecursoReconsideracion = tbReclamo.getTbRecursoReconsideracion();
        if (tbRecursoReconsideracion != null) {
            if (tbRecursoReconsideracion.getTbNegociacion() != null) {
                TbNegociacion tbNegociacion = tbRecursoReconsideracion.getTbNegociacion();
                TbRecursoApelacion tbRecursoApelacion = tbReclamo.getTbRecursoApelacion();
                TbRecursoApelacionResolucionSunass tbRecursoApelacionResolucionSunass = (tbRecursoApelacion == null) ? null : tbRecursoApelacion.getTbRecursoApelacionResolucionSunass();
                //if (tbNegociacion.getFlagFundado() == Boolean.TRUE && tbRecursoApelacionResolucionSunass == null) {
                //    throw new ExceptionComercial("EL RECLAMO TIENE RECONSIDERACIÓN N° " + tbRecursoReconsideracion.getIdCorrRecursoReconsideracion() + " FUNDADA SEGÚN NEGOCIACIÓN N° " + tbNegociacion.getIdCorrNegociacion() + ". VERIFIQUE SI HAY RECIBOS POR REFACTURAR. ");
                //}
            }
        }

        String idEstadoReclamoT = tbReclamo.getIdEstadoReclamoT();
        if (Parametro.IdEstadoReclamo_ANULADO.compare(idEstadoReclamoT) || Parametro.IdEstadoReclamo_RECEPCIONADO.compare(idEstadoReclamoT)) {
            Parametro param = Parametro.getEstadoReclamo(idEstadoReclamoT);
            switch (Integer.parseInt(idEstadoReclamoT)) {
                case 0://recepcionado
                    throw new ExceptionComercial("EL RECLAMO " + tbReclamo.getIdCorrReclamo() + " SE ENCUENTRA " + param.getDescripcion() + ". DEBE DERIVARSE AL ÁREA RESPECTIVA.");
                //case 2://atendido
                //    throw new ExceptionComercial(tbReclamo.getObservacionFin());
                case 3://anulado
                    throw new ExceptionComercial(tbReclamo.getObservacionFin());
            }
        }
        //POR SI ESTADO NO ES CORRECTO
        TbReclamoActaExtrajudicial tbReclamoActaExtrajudicial = tbReclamo.getTbReclamoActaExtrajudicial();
        if (tbReclamoActaExtrajudicial != null) {
            throw new ExceptionComercial(tbReclamo.getObservacionFin());
        }

        TbRecursoApelacion tbRecursoApelacion = tbReclamo.getTbRecursoApelacion();
        if (tbRecursoApelacion != null) {//!tbRecursoApelacionCollection.isEmpty()) {
            /* VALIDACIÓN QUITADA A PEDIDO DE SR CAVERO 31/07/2015
             Fecha fechaRecursoApelacion = new Fecha(tbRecursoApelacion.getFechaRecursoApelacion());
             int numDiasTranscurridos = Fecha.numeroDeDiasHabilesEntreFechas(fechaRecursoApelacion.getCalendar(), Calendar.getInstance());
             if (numDiasTranscurridos > Parametro.Tiempo_Registro_Acta_Extrajudicial.getInt()) {
             throw new ExceptionComercial("SE VENCIÓ EL TIEMPO MÁXIMO DE 5 DIAAS PARA REGISTRAR ACTA EXTRAJUDICIAL. RECURSO DE APELACION REGISTRADO: " + Fecha.cambiarFormatoInmediato(tbRecursoApelacion.getFechaRecursoApelacion(), "dd/MM/yyyy hh:mm a"));
             }*/
            if (tbRecursoApelacion.getIdEstadoApelacionT().equals(Parametro.IdEstadoApelacion_REMITIDO_A_SUNASS.getVal())) {
                //Para que puedan dar por finalizado los reclamos con acta de conciliacion de SUNASS
                throw new ExceptionComercial("RECLAMO N° " + tbReclamo.getIdCorrReclamo() + " TIENE APELACION N° " + tbRecursoApelacion.getIdCorrRecursoApelacion() + " QUE YA FUE REMITIDA A SUNASS.");
            }
        }
    }

    private ReclamoParaActaExtrajudicial generarReclamoParaRegistrarActaExtrajudicial(TbReclamo tbReclamo) throws Exception {

        ReclamoParaActaExtrajudicial reclamoParaActaExtrajudicial = new ReclamoParaActaExtrajudicial();
        TbReclamoSolicitante tbReclamoSolicitante = tbReclamo.getTbReclamoSolicitante();
        TbTipoReclamoProblema tbTipoReclamoProblema = tbReclamo.getTbTipoReclamoProblema();
        List<String> listaPruebasReclamo = new ArrayList<String>(0);
        List<String> listaPruebasReconsideracion = new ArrayList<String>(0);
        String nombres = tbReclamoSolicitante.getNombres();
        String apMaterno = tbReclamoSolicitante.getApMaterno();
        String apPaterno = tbReclamoSolicitante.getApPaterno();
        Date fecha = tbReclamo.getFechaReclamo();
        Date hora = tbReclamo.getHoraReclamo();
//        verlog.debug("fecha: " + fecha.toString() + " - hora" + hora);
        String fechaHora = Fecha.cambiarFormatoInmediato(fecha, "dd/MM/yyyy") + " " + Fecha.cambiarFormatoInmediato(hora, "hh:mm a");
        String nombreSolicitante = Funciones.getNombreCompleto(nombres, apPaterno, apMaterno);
        String idEstadoReclamoT = tbReclamo.getIdEstadoReclamoT();
        Parametro estadoReclamo = Parametro.getEstadoReclamo(idEstadoReclamoT);
        String fechaNotificacionResolucion = "";
        String fechaMaxNotificacionResolucionRecursoApelacion = "";
        Long idCorrNegociacion = null;
        Long idCorrRecursoReconsideracion = null;
        Long idCorrRecursoApelacion = null;
        Long idCorrReclamoResolucion = null;
        Integer numDiasTranscToApelacion = null;
        Integer numDiasExtemporaneo = null;

        TbNegociacion tbNegociacion = tbReclamo.getTbNegociacion();
        if (tbNegociacion != null) {
            idCorrNegociacion = tbNegociacion.getIdCorrNegociacion();
            TbReclamosResoluciones tbReclamosResoluciones = tbNegociacion.getTbReclamosResoluciones();
            if (tbReclamosResoluciones != null) {
                idCorrReclamoResolucion = tbReclamosResoluciones.getIdCorrReclamoResolucion();
                Calendar fechaInicial = new GregorianCalendar();
                fechaInicial.setTime(tbReclamosResoluciones.getFechaProceso());
                Calendar fechaFinal = Calendar.getInstance();
                numDiasTranscToApelacion = Fecha.numeroDeDiasHabilesEntreFechas(fechaInicial, fechaFinal);
                numDiasExtemporaneo = numDiasTranscToApelacion - (Parametro.NumDiasMaximoParaNotificarResolucion.getInt() + Parametro.NumDiasMaximoParaPresentarRecursoApelacion.getInt());
                Fecha fechaResolucion = new Fecha(tbReclamosResoluciones.getFechaProceso());
                int diasNotificacionResolucionReclamo = Parametro.NumDiasMaximoParaNotificarResolucion.getInt();
                fechaNotificacionResolucion = Funciones.obtenerFechaVencimientoSoloDíasHabiles(fechaResolucion, diasNotificacionResolucionReclamo);
            }
            TbRecursoReconsideracion tbRecursoReconsideracion = tbReclamo.getTbRecursoReconsideracion();
            if (tbRecursoReconsideracion != null) {
                idCorrRecursoReconsideracion = tbRecursoReconsideracion.getIdCorrRecursoReconsideracion();
            }
            TbRecursoApelacion tbApelacion = tbReclamo.getTbRecursoApelacion();
            if (tbApelacion != null) {
                idCorrRecursoApelacion = tbApelacion.getIdCorrRecursoApelacion();
                Fecha fechaActual = new Fecha();
                int diasMaxNotificarResolucionRecursoReconsideracion = Parametro.numDiasMaximoParaAtenderApelacion.getInt(); // 5 días para elevar a Lima, 30 días que tiene Sunass para resolver y 10 días para notificar
                fechaMaxNotificacionResolucionRecursoApelacion = Funciones.obtenerFechaVencimientoSoloDíasHabiles(fechaActual, diasMaxNotificarResolucionRecursoReconsideracion);
            }
        }

        Collection<TbReclamoPruebas> tbReclamoPruebasCollection = tbReclamo.getTbReclamoPruebasCollection();
        for (TbReclamoPruebas tbReclamoPruebas : tbReclamoPruebasCollection) {
            listaPruebasReclamo.add(tbReclamoPruebas.getDescripcionPrueba());
        }
        Collections.sort(listaPruebasReclamo);
        //UN RECLAMO TIENE UNA SOLA RECONSIDERACION
        TbRecursoReconsideracion tbRecursoReconsideracion = tbReclamo.getTbRecursoReconsideracion();
        if (tbRecursoReconsideracion != null) {
            Collection<TbRecursoReconsideracionPruebas> tbRecursoReconsideracionPruebasCollection = tbRecursoReconsideracion.getTbRecursoReconsideracionPruebasCollection();
            for (TbRecursoReconsideracionPruebas tbRecursoReconsideracionPruebas : tbRecursoReconsideracionPruebasCollection) {
                if (tbRecursoReconsideracionPruebas.getFlagNueva()) {
                    listaPruebasReconsideracion.add(tbRecursoReconsideracionPruebas.getDescripcionPrueba());
                }
            }
            Collections.sort(listaPruebasReconsideracion);
        }
        List<TO_ReciboFacturacion> listaRecibosDeReclamo = reconsideracionBusinessLocal.obtenerListaRecibosDeReclamo(tbReclamo);

        reclamoParaActaExtrajudicial.setNumReclamo(tbReclamo.getIdCorrReclamo());
        reclamoParaActaExtrajudicial.setNumNegociacion(idCorrNegociacion);
        reclamoParaActaExtrajudicial.setNumReconsideracion(idCorrRecursoReconsideracion);
        reclamoParaActaExtrajudicial.setNumApelacion(idCorrRecursoApelacion);
        reclamoParaActaExtrajudicial.setFundamentoReclamo(tbReclamo.getFundamentoReclamo());
        reclamoParaActaExtrajudicial.setFechaHora(fechaHora);
        reclamoParaActaExtrajudicial.setIdEstadoReclamo(estadoReclamo.getVal());
        reclamoParaActaExtrajudicial.setDescEstadoReclamo(estadoReclamo.getDescripcion());

        reclamoParaActaExtrajudicial.setNumInscripcion(tbReclamo.getTbSuministro() == null ? null : tbReclamo.getTbSuministro().getNumInscripcion());
        reclamoParaActaExtrajudicial.setNumDocSolicitante(tbReclamoSolicitante.getIdCliente());
        reclamoParaActaExtrajudicial.setIdTipoDocSolicitante(tbReclamoSolicitante.getIdTipoDocumentoT());
        reclamoParaActaExtrajudicial.setDescTipoDocSolicitante(Parametro.getTipoDocumento(tbReclamoSolicitante.getIdTipoDocumentoT()).getDescripcion());
        reclamoParaActaExtrajudicial.setIdTipoSolicitanteReclamoT(tbReclamoSolicitante.getIdTipoSolicitanteReclamoT());
        reclamoParaActaExtrajudicial.setDescTipoSolicitanteReclamoT(Parametro.getTipoSolicitanteReclamo(tbReclamoSolicitante.getIdTipoSolicitanteReclamoT()).getDescripcion());
        reclamoParaActaExtrajudicial.setNombreSolicitante(nombreSolicitante);
        reclamoParaActaExtrajudicial.setFechaNotificacion(fechaNotificacionResolucion);
        reclamoParaActaExtrajudicial.setFechaMaxNotificaResol(fechaMaxNotificacionResolucionRecursoApelacion);
        reclamoParaActaExtrajudicial.setIdTipoReclamoProblema(tbTipoReclamoProblema.getIdCorrTipoReclamoProblema());
        reclamoParaActaExtrajudicial.setDescTipoReclamoProblema(tbTipoReclamoProblema.getDescripcion());
        reclamoParaActaExtrajudicial.setIdTipoReclamoT(tbTipoReclamoProblema.getIdTipoReclamoT());
        reclamoParaActaExtrajudicial.setDescTipoReclamoT(tbTipoReclamoProblema.getDescripcion());
        reclamoParaActaExtrajudicial.setNumResolucionInpugnacion(idCorrReclamoResolucion);
        reclamoParaActaExtrajudicial.setNumDiasTranscToApelacion(numDiasTranscToApelacion);
        reclamoParaActaExtrajudicial.setListaPruebasReclamo(listaPruebasReclamo);
        reclamoParaActaExtrajudicial.setListaPruebasReconsideracion(listaPruebasReconsideracion);
        reclamoParaActaExtrajudicial.setListaReciboDeReclamo(listaRecibosDeReclamo);
        reclamoParaActaExtrajudicial.setEsExtemporaneo((numDiasExtemporaneo != null ? (numDiasExtemporaneo > 0) : null));//Para registrar apelacion
        reclamoParaActaExtrajudicial.setNumDiasExtemporaneo(numDiasExtemporaneo);
        reclamoParaActaExtrajudicial.setArticuloPrimero(TextoProcesoReclamo.articuloPrimeroActaExtrajudicial());
        reclamoParaActaExtrajudicial.setArticuloSegundo(TextoProcesoReclamo.articuloSegundoActaExtrajudicial(tbReclamo.getIdCorrReclamo(), fechaHora, tbReclamo.getBreveDescripcion()));
        reclamoParaActaExtrajudicial.setIdProvincia(tbReclamo.getIdProvinciaSuministro());
        reclamoParaActaExtrajudicial.setIdDistrito(tbReclamo.getIdDistritoSuministro());
        reclamoParaActaExtrajudicial.setCartaDesestimiento(TextoProcesoReclamo.cartaDesestimiento(servicioUsuario.getDescripcionLocalidad(tbReclamo.getIdProvinciaSuministro(), tbReclamo.getIdDistritoSuministro()), tbReclamo));

        return reclamoParaActaExtrajudicial;
    }

    @Override
    public List<TbTipoReclamoProblema> getListaReclamoProblemaPorTipo(int reclamoProblema, String idTipoReclamoProblema, String idTipoReclamoProblemaAdicional) throws Exception {
        List<TbTipoReclamoProblema> lista = null;//1: RECLAMO, 2: PROBLEMA 3: TODOS LOS RECLAMOS 4: TODOS LOS PROBLEMAS
        Session s = null;
        try {
            s = Sesion.getSesionComercial();
            lista = tbTipoReclamoProblemaFacadeLocal.getListaReclamoProblemaPorTipo(s, reclamoProblema, idTipoReclamoProblema, idTipoReclamoProblemaAdicional);
        } catch (Exception e) {
            throw e;
        } finally {
            Sesion.cerrarSession(s);
        }
        return lista;
    }

    //Para poder usarlo sin parametrazar en el mapa
    @Override
    public List<TbTipoReclamoProblema> getListaReclamoProblemaPorTipo_ReclamoParticularComercialRF() throws Exception {
        return getListaReclamoProblemaPorTipo(Parametro.ReclamoProblema_RECLAMO.getInt(), Parametro.IdTipoReclamo_PARTICULAR_COMERCIAL_RF.getVal(), null);
    }

    public List<TbTipoReclamoProblema> getListaReclamoProblemaPorTipo_ReclamoParticularComercialNRF() throws Exception {
        return getListaReclamoProblemaPorTipo(Parametro.ReclamoProblema_RECLAMO.getInt(), Parametro.IdTipoReclamo_PARTICULAR_COMERCIAL_NRF.getVal(), null);
    }

    public List<TbTipoReclamoProblema> getListaReclamoProblemaPorTipo_ReclamoParticularRelativoVMA() throws Exception {
        return getListaReclamoProblemaPorTipo(Parametro.ReclamoProblema_RECLAMO.getInt(), Parametro.IdTipoReclamo_PARTICULAR_RELATIVO_VMA.getVal(), null);
    }

    @Override
    public List<TbTipoReclamoProblema> getListaReclamoProblemaPorTipo_ReclamoParticularComercialRF_Y_RVMA() throws Exception {
        return getListaReclamoProblemaPorTipo(Parametro.ReclamoProblema_RECLAMO.getInt(), Parametro.IdTipoReclamo_PARTICULAR_COMERCIAL_RF.getVal(), Parametro.IdTipoReclamo_PARTICULAR_RELATIVO_VMA.getVal());
    }

    @Override
    public String buscarRecibosFacturacionByReclamo(Long numReclamo) throws ExceptionComercial, Exception {
        JSONArray listaRecibos = null;
        List<TbReclamoMesesReclamados> listaMeses;
        Session s = null;
        try {
            listaRecibos = new JSONArray();
            s = Sesion.getSesionComercial();
            TbReclamo tbReclamo = (TbReclamo) s.createCriteria(TbReclamo.class).add(Restrictions.eq("idCorrReclamo", numReclamo)).uniqueResult();
            if (tbReclamo == null) {
                throw new ExceptionComercial("RECLAMO N° " + numReclamo + " NO ENCONTRADO");
            }
            listaMeses = new ArrayList(tbReclamo.getTbReclamoMesesReclamadosCollection());
            Long numInscripcion = tbReclamo.getTbSuministro().getNumInscripcion();
            listaMeses = s.createCriteria(TbReclamoMesesReclamados.class).add(Restrictions.eq("tbReclamo", tbReclamo)).list();
            if (listaMeses.isEmpty()) {
                throw new ExceptionComercial("RECLAMO N° " + numReclamo + " NO TIENE RECIBOS DE FACTURACIÓN EN RECLAMO.");
            }
            Collections.sort(listaMeses, new Comparator<TbReclamoMesesReclamados>() {
                @Override
                public int compare(TbReclamoMesesReclamados o1, TbReclamoMesesReclamados o2) {
                    if (o1.getAnioReclamo() == o2.getAnioReclamo()) {
                        return (int) o1.getMesReclamo() - o2.getMesReclamo();
                    } else {
                        return (int) o1.getAnioReclamo() - o2.getAnioReclamo();
                    }
                }
            });

            for (TbReclamoMesesReclamados mes : listaMeses) {
                JSONObject jsono = new JSONObject();
                Parametro mesFacturado = Parametro.getMes(mes.getMesReclamo());
                TbReciboFacturacion tbReciboFacturacion = (TbReciboFacturacion) s.createCriteria(TbReciboFacturacion.class).add(Restrictions.eq("tbSuministro", new TbSuministro(numInscripcion))).add(Restrictions.eq("mesFacturacion", mes.getMesReclamo())).add(Restrictions.eq("anioFacturacion", mes.getAnioReclamo())).uniqueResult();
                if (tbReciboFacturacion == null) {
                    throw new ExceptionComercial("RECIBO DE FACTURACIÓN DE " + mesFacturado.getDescripcion() + " " + mes.getAnioReclamo() + " DE SUMINISTRO " + numInscripcion + " NO EXISTE.");
                }
                jsono.put("idCorrRecfac", tbReciboFacturacion.getIdCorrRecfac());
                jsono.put("suministro", tbReciboFacturacion.getTbSuministro().getNumInscripcion());
                jsono.put("serie", tbReciboFacturacion.getReccolSerie());
                jsono.put("codigo", tbReciboFacturacion.getReccolCodigo());
                jsono.put("verificacion", tbReciboFacturacion.getReccolVerificacion());
                jsono.put("periodo", mesFacturado.getDescripcion() + " " + mes.getAnioReclamo());
                Parametro estadoPagoRF = Parametro.getEstadoPagoRF(tbReciboFacturacion.getIdEstadoReciboT());
                jsono.put("estado", estadoPagoRF.getDescripcion());
                listaRecibos.add(jsono);
            }
        } catch (Exception ex) {
            throw ex;
        } finally {
            Sesion.cerrarSession(s);
        }
        return JSONSerializer.toJSON(listaRecibos).toString();
    }

    @Override
    public TableBeanBinding_Reclamo buscarReclamo(Long numReclamo) throws Exception {
        Session s = null;
        TableBeanBinding_Reclamo tableBeanBinding_Reclamo = null;
        try {
            s = Sesion.getSesionComercial();
            tableBeanBinding_Reclamo = tbReclamoFacadeLocal.buscarReclamo(s, numReclamo);
        } catch (RuntimeException e) {
            throw e;
        } finally {
            Sesion.cerrarSession(s);
        }
        return tableBeanBinding_Reclamo;
    }

    @Override
    public ca_TableBeanBinding_BuscarInformeTecnicoOperacional_ope buscarReclamoIO(Long numReclamo) throws Exception {
        Session s = null;
        ca_TableBeanBinding_BuscarInformeTecnicoOperacional_ope informacionReclamo = null;
        try {
            s = Sesion.getSesionComercial();
            informacionReclamo = tbReclamoFacadeLocal.buscarReclamoIO(s, numReclamo);
        } catch (RuntimeException e) {
            throw e;
        } finally {
            Sesion.cerrarSession(s);
        }
        return informacionReclamo;
    }

    @Override
    public void registrarInformeTecnico(TbInformeTecnicoOperacional informe, Boolean edicion) throws Exception {
        Session s = null;
        try {
            s = Sesion.getSesionComercial();
            if (edicion) {

                TbInformeTecnicoOperacionalEdicionAutorizada tbInformeTecnicoOperacionalAutorizacion = (TbInformeTecnicoOperacionalEdicionAutorizada) s.createQuery("FROM TbInformeTecnicoOperacionalEdicionAutorizada t WHERE t.numReclamo=? order by t.idCorrInformeTecEdicionAutorizada desc")
                        .setLong(0, informe.getNumReclamo())
                        .setMaxResults(1)
                        .uniqueResult();
                informe.setIdCorrInformeTec(tbInformeTecnicoOperacionalAutorizacion.getIdCorrInformeTec());
                informe.setIdCorrInformeTecEdicionAutorizada(tbInformeTecnicoOperacionalAutorizacion);
                s.update(informe);
            } else {
                s.save(informe);
            }
            s.flush();

        } catch (Exception e) {
            throw e;
        } finally {
            Sesion.cerrarSession(s);
        }
    }

    @Override
    public void autorizarEdicionInformeTecnico(TbInformeTecnicoOperacionalEdicionAutorizada tbInformeTecnicoOperacionalAutorizacion, TbInformeTecnicoOperacional tbInformeTecnicoOperacional) throws Exception {
        Session s = null;
        Transaction transaccion = null;
        try {
            s = Sesion.getSesionComercial();
            transaccion = s.beginTransaction();
            transaccion.begin();
            s.save(tbInformeTecnicoOperacionalAutorizacion);
            s.flush();
            tbInformeTecnicoOperacional.setIdCorrInformeTecEdicionAutorizada(tbInformeTecnicoOperacionalAutorizacion);
            s.update(tbInformeTecnicoOperacional);
            s.flush();
            transaccion.commit();
        } catch (Exception e) {
            if (transaccion != null) {
                transaccion.rollback();
            }
            verlog.info("autorizarEdicionInformeTecnico : " + e.getMessage(), e);
            throw e;
        } finally {
            Sesion.cerrarSession(s);
        }
        //return objetoNegociacion;
    }

    //SE FINALIZA POR PLAZO VENCIDO    
    @Override
    public void finalizarProcesoReclamo(Long numReclamo, Integer diasTrancurridosDesdeUltimaNotificacionResolucion) throws Exception {
        Session s = null;
        Transaction transaccion = null;
        try {
            s = Sesion.getSesionComercial();
            transaccion = s.beginTransaction();
            transaccion.begin();
            TbReclamo tbReclamo = (TbReclamo) s.get(TbReclamo.class, numReclamo);
            tbReclamoFacadeLocal.finalizarProcesoReclamo(s, tbReclamo, Parametro.IdTipoFinalizacionReclamoT_PLAZO_IMPUGNACION_RESOLUCION_VENCIDO, null, null, numReclamo.toString(), false, diasTrancurridosDesdeUltimaNotificacionResolucion, Boolean.FALSE);
            transaccion.commit();
        } catch (Exception e) {
            if (transaccion != null) {
                transaccion.rollback();
            }
            throw e;
        } finally {
            Sesion.cerrarSession(s);
        }
    }

    //SE FINALIZA POR PLAZO VENCIDO AUTOMATICO AL DEPLOYAR APP
    @Override
    public String finalizarProcesoReclamoAutomatico() throws Exception {
        Session s = null;
        Transaction transaccion = null;
        String resultado = null;
        try {
            s = Sesion.getSesionComercial();
            transaccion = s.beginTransaction();
            transaccion.begin();
            resultado = tbReclamoFacadeLocal.finalizarProcesoReclamoAutomatico(s);
            transaccion.commit();
        } catch (Exception e) {
            if (transaccion != null) {
                transaccion.rollback();
            }
            throw e;
        } finally {
            Sesion.cerrarSession(s);
        }
        return resultado;
    }

    @Override
    public List<TO_ReciboFacturacion> buscarRecibosFacturacionConsumoAtribuible(Long numReclamo, int tipoDocumento) throws Exception {
        Session s = null;
        List<TbReciboFacturacion> listaReciboFacturacion = null;
        List<TO_ReciboFacturacion> listaToReciboFacturacion = null;
        String tablaCabecera = "";
        String tablaMeses = "";
        String pkTabla = "";
        try {
            switch (tipoDocumento) {
                case 1:
                    tablaCabecera = "tb_reclamo";
                    tablaMeses = "tb_reclamo_meses_reclamados";
                    pkTabla = "id_corr_reclamo";
                    break;
                case 2:
                    tablaCabecera = "tb_recurso_reconsideracion";
                    tablaMeses = "tb_recurso_reconsideracion_meses_reclamados";
                    pkTabla = "id_corr_recurso_reconsideracion";
                    break;
                case 3:
                    tablaCabecera = "tb_solicitud_aplicacion";
                    tablaMeses = "tb_solicitud_aplicacion_meses_refacturar";
                    pkTabla = "id_corr_tb_solicitud_aplicacion";
                    break;
                case 4:
                    tablaCabecera = "tb_queja";
                    tablaMeses = "tb_queja_meses_reclamados";
                    pkTabla = "id_corr_queja";
                    break;
            }
            s = Sesion.getSesionComercial();
            //listaReciboFacturacion = s.createCriteria(TbReciboFacturacion.class).add(Restrictions.allEq(condiciones)).list();
            listaReciboFacturacion = s.createSQLQuery("SELECT DISTINCT rf.* FROM tb_recibo_facturacion rf"
                    + " INNER JOIN " + tablaCabecera + "  r ON rf.num_inscripcion = r.num_inscripcion"
                    + " LEFT JOIN " + tablaMeses + " rmr ON r." + pkTabla + " = rmr." + pkTabla
                    + " WHERE r." + pkTabla + " = ? AND (rf.id_estado_recibo_t IN (?,?,?) OR (rf.id_corr_recfac = rmr.numero_documento AND rf.fecha_cancelado ISNULL))"
                    + " AND rf.flag_judicial = FALSE and rf.flag_responsabilidad_pago = FALSE AND rf.flag_saneado = FALSE"
                    + " order by rf.anio_facturacion desc, rf.mes_facturacion desc;")
                    .addEntity(TbReciboFacturacion.class)
                    .setLong(0, numReclamo)
                    .setShort(1, (short) Parametro.IdEstadoPagoRF_PENDIENTE.getInt())
                    .setShort(2, (short) Parametro.IdEstadoPagoRF_EN_NOTA_DEBITO.getInt())
                    .setShort(3, (short) Parametro.IdEstadoPagoRF_EN_NOTA_CREDITO.getInt())
                    .list();
            listaToReciboFacturacion = obtenerListaTORecibosFacturacion(listaReciboFacturacion);
        } catch (Exception e) {
            verlog.info("buscarRecibosFacturacionConsumoAtribuible : " + e.getMessage(), e);
            throw e;
        } finally {
            Sesion.cerrarSession(s);
        }
        return listaToReciboFacturacion;
    }

    private List<TO_ReciboFacturacion> obtenerListaTORecibosFacturacion(List<TbReciboFacturacion> listaRF) {
        List<TO_ReciboFacturacion> lista = null;
        if (listaRF != null) {
            lista = new ArrayList<TO_ReciboFacturacion>(listaRF.size());
            for (TbReciboFacturacion tbReciboFacturacion : listaRF) {
                TO_ReciboFacturacion torf = null;
                torf = Utiles_Convert_Entidad_TO.convierteTbReciboFacturacionATO(tbReciboFacturacion, false);
                lista.add(torf);
            }
        }
        return lista;
    }

    private List<TbSolicitudAplicacionMesesRefacturar> getListaTbSolicitudAplicacionMesesRefacturar(Session s, List<TO_ReciboFacturacionParaSolicitudAplicacion> listaToReciboFacturacionParaSolicitudAplicacion) {
        List<TbSolicitudAplicacionMesesRefacturar> listaTbSolicitudAplicacionMesesRefacturar = new ArrayList<TbSolicitudAplicacionMesesRefacturar>(listaToReciboFacturacionParaSolicitudAplicacion.size());

        for (TO_ReciboFacturacionParaSolicitudAplicacion temp : listaToReciboFacturacionParaSolicitudAplicacion) {
            TbSolicitudAplicacionMesesRefacturar tbSolicitudAplicacionMesesRefacturar = new TbSolicitudAplicacionMesesRefacturar();
            tbSolicitudAplicacionMesesRefacturar.setNumeroDocumento(temp.getIdCorrRecFac());
            tbSolicitudAplicacionMesesRefacturar.setIdTipoDocumentoPago(Parametro.IdTipoDocumentoPago_RF.getInt());
            tbSolicitudAplicacionMesesRefacturar.setMonto(temp.getNuevoMonto());
            tbSolicitudAplicacionMesesRefacturar.setVolumen(temp.getNuevoVolumen());
            tbSolicitudAplicacionMesesRefacturar.setMontoNota(temp.getMontoNota());
            tbSolicitudAplicacionMesesRefacturar.setIdTipoNotaGeneradaT(temp.getIdTipoNotaGeneradaT().shortValue());
            TbReciboFacturacion tbReciboFacturacion = tbReciboFacturacionFacadeLocal.find(s, temp.getIdCorrRecFac());
            if (tbReciboFacturacion == null) {
                throw new RuntimeException("RECIBO FACTURACION ID " + temp.getIdCorrRecFac() + " NO ENCONTRADO");
            }
            tbSolicitudAplicacionMesesRefacturar.setAnioReclamo(tbReciboFacturacion.getAnioFacturacion());
            tbSolicitudAplicacionMesesRefacturar.setMesReclamo(tbReciboFacturacion.getMesFacturacion());
            List<DetalleServConc> listaDetalleConceptos = temp.getListaDetalleConceptos();
            if (listaDetalleConceptos != null) {
                List<TbSolicitudAplicacionMesesRefacturarConceptos> listaConceptos = new ArrayList<TbSolicitudAplicacionMesesRefacturarConceptos>(listaDetalleConceptos.size());
                for (DetalleServConc detalleServConc : listaDetalleConceptos) {
                    TbSolicitudAplicacionMesesRefacturarConceptos conceptos = new TbSolicitudAplicacionMesesRefacturarConceptos();
                    conceptos.setNuevoMontoCargado(BigDecimal.valueOf(detalleServConc.getMonto()));
                    conceptos.setTbReciboFacturacionCargos(new TbReciboFacturacionCargos(detalleServConc.getIdCorrRecFac()));
                    conceptos.setTbSolicitudAplicacionMesesRefacturar(tbSolicitudAplicacionMesesRefacturar);
                    listaConceptos.add(conceptos);
                }
                tbSolicitudAplicacionMesesRefacturar.setTbSolicitudAplicacionMesesRefacturarConceptosCollection(listaConceptos);
            }
            listaTbSolicitudAplicacionMesesRefacturar.add(tbSolicitudAplicacionMesesRefacturar);
        }
        return listaTbSolicitudAplicacionMesesRefacturar;
    }

    @Override
    public ca_TableBeanBinding_BuscarProblemaReclamo buscarProblemaReclamo(String tipoReclamoProblema, Integer idCorrReclamoProblema, Integer opcion) throws ExceptionComercial, Exception {
        Session s = null;
        DataQuejaProblemaReclamo dataQuejaProblemaReclamo = new DataQuejaProblemaReclamo();
        ca_TableBeanBinding_BuscarProblemaReclamo informacionProblemaReclamo = null;
        TableBeanBinding_BuscarPredioPorNumInscripcion predioPorNumInscripcion;
        try {
            s = Sesion.getSesionComercial();
            informacionProblemaReclamo = (ca_TableBeanBinding_BuscarProblemaReclamo) s.getNamedQuery("ca_TableBeanBinding_BuscarProblemaReclamo.getdatosProblemaReclamo").setString(0, tipoReclamoProblema).setLong(1, idCorrReclamoProblema).uniqueResult();
            if (informacionProblemaReclamo == null) {
                throw new ExceptionReclamos((tipoReclamoProblema.equals("R") ? "EL RECLAMO N° " : "EL PROBLEMA N° ") + idCorrReclamoProblema + " NO EXISTE");
            } else if (informacionProblemaReclamo.getFlagFinalizado()) {
                throw new ExceptionReclamos("EL " + (tipoReclamoProblema.equals("R") ? "RECLAMO N° " : "PROBLEMA N° ") + idCorrReclamoProblema + " YA FINALIZÓ SU PROCESO");
            } else if (informacionProblemaReclamo.getIdCorrQueja() != null) {
                throw new ExceptionReclamos("EL " + (tipoReclamoProblema.equals("R") ? "RECLAMO N° " : "PROBLEMA N° ") + idCorrReclamoProblema + " YA HA SIDO ASOCIADO A LA QUEJA N° " + informacionProblemaReclamo.getIdCorrQueja());
            } else if (informacionProblemaReclamo.getIdCorrEnvioResolucionSunass() != null) {
                throw new ExceptionReclamos("EL " + (tipoReclamoProblema.equals("R") ? "RECLAMO N° " : "PROBLEMA N° ") + idCorrReclamoProblema + " YA HA SIDO ENVIADO A SUNNAS POR " + informacionProblemaReclamo.getUsuarioRegistroResolucionSunass() + " CON FECHA " + informacionProblemaReclamo.getFechaRegistroResolucionSunass());
            } else if (informacionProblemaReclamo.getIdCorrQueja() != null && !informacionProblemaReclamo.getEstadoQueja().equals("5")) {
                throw new ExceptionReclamos("LA QUEJA N° " + informacionProblemaReclamo.getIdCorrQueja() + " DEL " + (tipoReclamoProblema.equals("R") ? " RECLAMO N°" : " PROBLEMA N° ") + idCorrReclamoProblema + " AUN NO HA SIDO ENVIADO A SUNASS");
            }
//            dataQuejaProblemaReclamo.setDataProblemaReclamo(informacionProblemaReclamo);
//            if(informacionProblemaReclamo.getNumInscripcion()!=null){
//               predioPorNumInscripcion = administrarSuministroDAOLocal.buscarPredioPorNumInscripcion(s, informacionProblemaReclamo.getNumInscripcion());
//               dataQuejaProblemaReclamo.setPredioSuministro(predioPorNumInscripcion);
//            }
        } catch (RuntimeException e) {
            throw e;
        } finally {
            Sesion.cerrarSession(s);
        }
        return informacionProblemaReclamo;
    }

    public void verificarReclamoProblemaParaRegisrarQueja(Session s, String tipoReclamoProblema, ca_TableBeanBinding_BuscarProblemaReclamo informacionProblemaReclamo) throws ParseException {
        if (tipoReclamoProblema.equals("P")) {
            Long idCorrProblema = informacionProblemaReclamo.getIdCorrProblemaReclamo();
            TbProblema tbProblema = (TbProblema) s.get(TbProblema.class, idCorrProblema);
            if (Boolean.FALSE.equals(tbProblema.getFlagPendiente())) {
                throw new ExceptionReclamos("PROBLEMA N° " + idCorrProblema + " YA FUE ATENDIDO");
            }
        }
        if (tipoReclamoProblema.equals("R")) {
            Long idCorrReclamo = informacionProblemaReclamo.getIdCorrProblemaReclamo();
            TbReclamo tbReclamo = (TbReclamo) s.get(TbReclamo.class, idCorrReclamo);
            if (Boolean.TRUE.equals(tbReclamo.getFlagReclamoFinalizado())) {
                throw new ExceptionReclamos(tbReclamo.getObservacionFin());
            }
        }
        if (informacionProblemaReclamo.getIdCorrQueja() != null) {
            throw new ExceptionReclamos("EXISTE QUEJA N° " + informacionProblemaReclamo.getIdCorrQueja() + " PARA " + (tipoReclamoProblema.equals("P") ? " EL PROBLEMA, " : " EL RECLAMO, ") + " REGISTRADA POR " + informacionProblemaReclamo.getUsuarioRegistroQueja() + " CON FECHA " + Fecha.cambiarFormato(informacionProblemaReclamo.getFechaRegistroQueja(), Fecha.DATE_FORMAT_BD_2, Fecha.DATE_FORMAT_NOW_2));
        }
    }

    @Override
    public TbQueja registrarQueja(ObjetoRegistrarQueja org) throws Exception {
        Session s = null;
        TbQueja tbQueja = null;
        Transaction transaccion = null;
        try {
            s = Sesion.getSesionComercial();
            transaccion = s.beginTransaction();
            transaccion.begin();
            tbQueja = asignarTbQueja(s, org.getPojoQueja());
            TbQuejaSolicitante tbQuejaSolicitante = obtenerTbQuejaSolicitante(tbQueja, org.getDatoSolicitanteQueja());
            //List<TbQuejaPruebas> listaQuejaPruebas = obtenerListaTbQuejaPruebas(tbQueja, org.getRelacionPruebasEntregadas());
            List<TbQuejaPruebas> listaQuejaPruebas = obtenerListaTbQuejaPruebas(tbQueja, org.getListaDocumentosAdjuntos());
            Boolean seRegistro = reclamoDaoLocal.registrarQueja(s, tbQueja, tbQuejaSolicitante, listaQuejaPruebas);
            if (seRegistro && org.getPojoQueja().getIdTipoDocumentoQuejaT().trim().equals(Parametro.IdTipoDocumentoQuejaT_RECLAMO.getVal()) /*&& org.getPojoQueja().getIdEstadoProblemaReclamo().trim().equals(Parametro.IdEstadoReclamo_ATENDIDO.getVal())*/) {
                TbReclamo tbReclamo = tbReclamoFacadeLocal.find(s, org.getPojoQueja().getIdCorrProblemaReclamo());
                List<TO_ReciboFacturacion> listaRecibosDeReclamo = reconsideracionBusinessLocal.obtenerListaRecibosDeReclamo(tbReclamo);
                List<TbReclamoDetalleRecibos> listaTbReclamoDetalleRecibos = obtenerListaTbReclamoDetalleRecibos(s, listaRecibosDeReclamo, tbReclamo);
                if (listaTbReclamoDetalleRecibos != null) {
                    for (TbReclamoDetalleRecibos temp : listaTbReclamoDetalleRecibos) {
                        TbReciboFacturacion tbReciboFacturacion = temp.getTbReciboFacturacion();
//                        tbReciboFacturacion.setIdEstadoReciboT((short) Parametro.IdEstadoPagoRF_QUEJA.getInt());
//                        tbReciboFacturacion.setIdEstadoReciboReclamoT(Parametro.IdEstadoReciboReclamoT_EN_QUEJA_DE_RECLAMO.getInt());
                        tbReciboFacturacion.setFlagEnQueja(Boolean.TRUE);
                        s.update(tbReciboFacturacion);
                        s.flush();
                    }
                }
            }
            if (seRegistro && org.getPojoQueja().getIdTipoDocumentoQuejaT().trim().equals(Parametro.IdTipoDocumentoQuejaT_RECLAMO.getVal())) {
                TbReclamo tbReclamo = tbReclamoFacadeLocal.find(s, org.getPojoQueja().getIdCorrProblemaReclamo());
                List<TO_ReciboFacturacion> listaRecibosDeReclamo = reconsideracionBusinessLocal.obtenerListaRecibosDeReclamo(tbReclamo);
                List<TbQuejaMesesReclamados> listaMeses = obtenerMesesReclamadosParaQueja(s, listaRecibosDeReclamo, tbQueja);
                if (listaMeses != null && !listaMeses.isEmpty()) {
                    for (TbQuejaMesesReclamados temp : listaMeses) {
                        Long idCorrQuejaMesesReclamados = Funciones.getSiguienteCorrelativoTabla(s, "TbQuejaMesesReclamados", "idCorrQuejaMesesReclamados");
                        temp.setIdCorrQuejaMesesReclamados(idCorrQuejaMesesReclamados);
                        s.save(temp);
                        s.flush();
                    }
                }
//                if (listaMeses.isEmpty()) verlog.debug("no tiene meses reclamados");
//                else for (TbQuejaMesesReclamados temp : listaMeses) s.save(temp);                    
            }
            transaccion.commit();
        } catch (Exception e) {
            if (transaccion != null) {
                transaccion.rollback();
            }
            throw e;
        } finally {
            Sesion.cerrarSession(s);
        }
        return tbQueja;
    }

    private List<TbQuejaMesesReclamados> obtenerMesesReclamadosParaQueja(Session s, List<TO_ReciboFacturacion> listaTO, TbQueja tbQueja) {
        List<TbQuejaMesesReclamados> listaTbQuejaReclamoMesesReclamados = null;
        if (listaTO.size() > 0) {
            listaTbQuejaReclamoMesesReclamados = new ArrayList<TbQuejaMesesReclamados>(1);
            for (TO_ReciboFacturacion torf : listaTO) {
                TbQuejaMesesReclamados tbQuejaMesesReclamados = new TbQuejaMesesReclamados();
                TbReciboFacturacion tbReciboFacturacion = (TbReciboFacturacion) s.getNamedQuery("TbReciboFacturacion.findByIdCorrRecfac").setLong("idCorrRecfac", torf.getIdCorrRecFac()).uniqueResult();
                tbQuejaMesesReclamados.setAnio(torf.getAnioFacturacion());
                tbQuejaMesesReclamados.setMes(torf.getMesFacturacion());
                tbQuejaMesesReclamados.setMonto(torf.getMontoTotal());
                tbQuejaMesesReclamados.setIdTipoDocumentoPago(Parametro.IdTipoDocumentoPago_RF.getInt());
//                tbQuejaMesesReclamados.setNumeroDocumento(torf.getIdCorrRecFac());
                tbQuejaMesesReclamados.setTbReciboFacturacion(tbReciboFacturacion);
                tbQuejaMesesReclamados.setTbQueja(tbQueja);
                listaTbQuejaReclamoMesesReclamados.add(tbQuejaMesesReclamados);
            }
        }
        return listaTbQuejaReclamoMesesReclamados;
    }

    private TbQueja asignarTbQueja(Session s, PojoQueja pojoQueja) throws Exception {
        TbQueja tbQueja = new TbQueja();
        tbQueja.setIdCorrProblemaReclamo(pojoQueja.getIdCorrProblemaReclamo());
        TbTipoReclamoProblema tbTipoReclamoProblema = (TbTipoReclamoProblema) s.getNamedQuery("TbTipoReclamoProblema.findByIdCorrTipoReclamoProblema").setLong("idCorrTipoReclamoProblema", Long.parseLong(pojoQueja.getIdCorrTipoReclamoProblema())).uniqueResult();
        tbQueja.setTbTipoReclamoProblema(tbTipoReclamoProblema);
        tbQueja.setIdProvincia(pojoQueja.getIdProvinciaQueja());
        tbQueja.setIdDistrito(pojoQueja.getIdDistritoQueja());
        TbSuministro tbSuministro = (pojoQueja.getNumInscripcion() == null) ? null : (TbSuministro) s.getNamedQuery("TbSuministro.findByNumInscripcion").setLong("numInscripcion", pojoQueja.getNumInscripcion()).uniqueResult();
        tbQueja.setTbSuministro(tbSuministro);
        tbQueja.setIdTipoDocumentoQuejaT(pojoQueja.getIdTipoDocumentoQuejaT());
        tbQueja.setFundamentoProblemaReclamo(pojoQueja.getFundamentoProblemaReclamo());
        tbQueja.setFundamento(pojoQueja.getFundamento());
        tbQueja.setFechaRegistro(new Date());
        tbQueja.setIdEstadoQuejaT(pojoQueja.getIdEstadoQuejaT());
        tbQueja.setNumSeguimientoUlt(pojoQueja.getNumSeguimientoUlt());
        tbQueja.setFechaSeguimientoUlt(pojoQueja.getFechaSeguimientoUlt());
        tbQueja.setIdUsuarioRegistro(this.servicioUsuario.getDniUsuarioPlataforma());
        tbQueja.setFlagAceptaNotificadoEmail(pojoQueja.getFlagAceptaNotificadoEmail());
        tbQueja.setIdTipoPlataformaT(pojoQueja.getIdTipoPlataformaT());
        String nombre = this.servicioUsuario.getUsuarioLogueadoPlataforma();
        tbQueja.setNombreUsuarioRegistro(nombre);

        return tbQueja;
    }

    private List<TbQuejaPruebas> obtenerListaTbQuejaPruebas(TbQueja tbQueja, List<DatosDocumentosAdjuntos> listaDocumentosAdjuntos) throws Exception {
        //private List<TbQuejaPruebas> obtenerListaTbQuejaPruebas(TbQueja tbQueja, List<String> relacionPruebasEntregadas) throws Exception{
        List<TbQuejaPruebas> listaTbQuejaPruebases = null;
        /*if (relacionPruebasEntregadas.size() > 0) {
            listaTbQuejaPruebases = new ArrayList<TbQuejaPruebas>(1);
            for (String descripcion : relacionPruebasEntregadas) {
                TbQuejaPruebas tbQuejaPruebas = new TbQuejaPruebas();                
                tbQuejaPruebas.setDescripcion(descripcion);
                tbQuejaPruebas.setTbQueja(tbQueja);
                listaTbQuejaPruebases.add(tbQuejaPruebas);
            }
        }*/

        if (listaDocumentosAdjuntos.size() > 0) {
            listaTbQuejaPruebases = new ArrayList<TbQuejaPruebas>(1);
            for (DatosDocumentosAdjuntos datosDocumentosAdjuntos : listaDocumentosAdjuntos) {
                TbQuejaPruebas tbQuejaPruebas = new TbQuejaPruebas();
                tbQuejaPruebas.setIdTipoDocumentoAdjuntoT(datosDocumentosAdjuntos.getIdTipoDocumentoAdjuntoT());
                tbQuejaPruebas.setDesTipoDocumentoAdjuntoT(ServicioListas.descripcionIdObjetoTipo(servicioListas.getListaTipoDocumentosAdjuntos(), datosDocumentosAdjuntos.getIdTipoDocumentoAdjuntoT()));
                tbQuejaPruebas.setUrl(datosDocumentosAdjuntos.getUrl());
                tbQuejaPruebas.setNombreArchivo(datosDocumentosAdjuntos.getNombreArchivo());
                tbQuejaPruebas.setContentType(datosDocumentosAdjuntos.getContentType());
                tbQuejaPruebas.setExtension(datosDocumentosAdjuntos.getExtension());
                tbQuejaPruebas.setDescripcion(datosDocumentosAdjuntos.getDescripcion());
                tbQuejaPruebas.setTbQueja(tbQueja);
                listaTbQuejaPruebases.add(tbQuejaPruebas);
            }
        }

        return listaTbQuejaPruebases;
    }

    private TbQuejaSolicitante obtenerTbQuejaSolicitante(TbQueja tbQueja, DatosQuejaSolicitante datoSolicitanteQueja) {
        TbQuejaSolicitante tbQuejaSolicitante = new TbQuejaSolicitante();
        tbQuejaSolicitante.setIdTipoDocumentoT(datoSolicitanteQueja.getIdTipoDocumentoSolicitanteT());
        tbQuejaSolicitante.setIdSolicitante(datoSolicitanteQueja.getIdSolicitante());
        tbQuejaSolicitante.setNombres(datoSolicitanteQueja.getNombreSolicitante());
        tbQuejaSolicitante.setApPaterno(datoSolicitanteQueja.getApellidoPaternoSolicitante());
        tbQuejaSolicitante.setApMaterno(datoSolicitanteQueja.getApellidoMaternoSolicitante());
        tbQuejaSolicitante.setNombreCompleto(datoSolicitanteQueja.getApellidoPaternoSolicitante() + " " + datoSolicitanteQueja.getApellidoMaternoSolicitante() + " " + datoSolicitanteQueja.getNombreSolicitante());
        tbQuejaSolicitante.setEmail(datoSolicitanteQueja.getEmailSolicitante());
        tbQuejaSolicitante.setTelefonoCelular(datoSolicitanteQueja.getTelefonoCelularSolicitante());
        tbQuejaSolicitante.setIdProvincia(datoSolicitanteQueja.getId_provincia());
        tbQuejaSolicitante.setIdDistrito(datoSolicitanteQueja.getId_distrito());
        tbQuejaSolicitante.setNumVia(datoSolicitanteQueja.getNum_via());
        tbQuejaSolicitante.setNumZona(datoSolicitanteQueja.getNum_zona());
        tbQuejaSolicitante.setManzana(datoSolicitanteQueja.getManzana());
        tbQuejaSolicitante.setLote(datoSolicitanteQueja.getLote());
        tbQuejaSolicitante.setNumero(datoSolicitanteQueja.getNumero());
        tbQuejaSolicitante.setDireccionCompleta(datoSolicitanteQueja.getDireccion_solicitante());
        tbQuejaSolicitante.setTbQueja(tbQueja);
        return tbQuejaSolicitante;
    }

    @Override
    public TO_SeguimientoQueja buscarSeguimientoQueja(long numQueja) {
        Session s = null;
        TO_SeguimientoQueja seguimientoQueja = null;
        try {
            s = Sesion.getSesionComercial();
            TbQueja tbQueja = (TbQueja) s.createQuery("FROM TbQueja t WHERE t.idCorrQueja=? order by t.idCorrQueja desc").setLong(0, numQueja).setMaxResults(1).uniqueResult();
            if (tbQueja == null) {
                throw new ExceptionReclamos("QUEJA N° " + numQueja + " NO EXISTE");
            }
            TbQuejaSolicitante tbQuejaSolicitante = tbQueja.getTbQuejaSolicitante();
            List<TO_RecorridoQueja> listaRecorridoQuejas = getRecorridoQueja(s, tbQueja);
            String nombreCompleto = Funciones.getNombreCompleto(tbQuejaSolicitante.getNombres(), tbQuejaSolicitante.getApPaterno(), tbQuejaSolicitante.getApMaterno());
            seguimientoQueja = new TO_SeguimientoQueja();
            seguimientoQueja.setIdCliente(tbQuejaSolicitante.getIdSolicitante());
            seguimientoQueja.setCliente(nombreCompleto);
            seguimientoQueja.setDireccion(tbQuejaSolicitante.getDireccionCompleta()); //Cuando haya reclamos sin suministro
            seguimientoQueja.setLista(listaRecorridoQuejas);
            seguimientoQueja.setFecha(new Fecha(tbQueja.getFechaRegistro()).getFecha());
            seguimientoQueja.setTipoDocQueja(Parametro.IdTipoDocumentoReclamo_RECLAMO.toTO_ObjetoTipo());
            seguimientoQueja.setNumDocQueja(numQueja);
            Calendar fecInicio = new GregorianCalendar();
            fecInicio.setTime(tbQueja.getFechaRegistro());
            Calendar fecFin = Calendar.getInstance();
            seguimientoQueja.setNumDiasTransc(Fecha.numeroDeDiasHabilesEntreFechas(fecInicio, fecFin));
            Parametro par = Parametro.getEstadoQueja(tbQueja.getIdEstadoQuejaT());
            seguimientoQueja.setDesEstadoQueja(par.getDescripcion());
            if (!(null == tbQueja.getTbSuministro())) {
                seguimientoQueja.setNumInscripcion(tbQueja.getTbSuministro().getNumInscripcion());
            }
        } finally {
            Sesion.cerrarSession(s);
        }
        return seguimientoQueja;
    }

    private List<TO_RecorridoQueja> getRecorridoQueja(Session s, TbQueja tbQueja) {
        List<TO_RecorridoQueja> listaRecorrido = null;
        List<TbSeguimientoQuejas> listaTbSeguimientoQuejas = new ArrayList<TbSeguimientoQuejas>(tbQueja.getTbSeguimientoQuejasCollection());
        OrdenaListas.ordenarTbSeguimientoQuejas(listaTbSeguimientoQuejas, true);
        if (listaTbSeguimientoQuejas != null) {
            listaRecorrido = new ArrayList<TO_RecorridoQueja>(listaTbSeguimientoQuejas.size());
            List<TbObjetoTipo> objetoTipos = servicioListas.getListaTipoAreaSolicitud();
            for (TbSeguimientoQuejas tbSeguimientoQuejas : listaTbSeguimientoQuejas) {
                String idUsuario = tbSeguimientoQuejas.getIdUsuario();
                TbUsuario tbUsuario = servicioUsuario.getUsuario(idUsuario);
                String desUsuario = "";
                if (tbUsuario == null) {
                    if (idUsuario.equals(Parametro.idUsuarioSistema_USUARIO_SISTEMA_1.getVal()) || idUsuario.equals(Parametro.idUsuarioSistema_USUARIO_SISTEMA_2.getVal())) {
                        desUsuario = Parametro.idUsuarioSistema_USUARIO_SISTEMA_1.getDescripcion();
                    }
                } else {
                    desUsuario = tbUsuario.getNombreCalculado();
                }

                TO_RecorridoQueja recorrido = new TO_RecorridoQueja();
                recorrido.setIdCorrSeguimientoReclamos(tbSeguimientoQuejas.getIdCorrSeguimientoQuejas().toString());
                recorrido.setFechaTareaRealizada(new Fecha(tbSeguimientoQuejas.getFechaTareaRealizada()).getFecha());
                recorrido.setIdAreaActualT(tbSeguimientoQuejas.getIdAreaActualT());
                recorrido.setTareaAreaActual(tbSeguimientoQuejas.getTareaAreaActual());
                recorrido.setIdAreaSiguienteT(tbSeguimientoQuejas.getIdAreaSiguienteT());
                recorrido.setTareaAreaSiguiente(tbSeguimientoQuejas.getTareaAreaSiguiente());
                recorrido.setFechaSeguimiento(new Fecha(tbSeguimientoQuejas.getFechaSeguimiento()).getFecha());
                recorrido.setIdUsuario(idUsuario);
                recorrido.setDesUsuario(desUsuario);
                recorrido.setIdAreaActualTDesc(Listas.obtenerOT(objetoTipos, recorrido.getIdAreaActualT()).getDescripcion());
                recorrido.setIdAreaSiguienteTDesc(Listas.obtenerOT(objetoTipos, recorrido.getIdAreaSiguienteT()).getDescripcion());
                listaRecorrido.add(recorrido);
            }
        }
        return listaRecorrido;
    }

    @Override
    public TbQueja buscarQueja(Long numQueja) {
        Session s = null;
        TbQueja tbQueja = null;
        try {
            s = Sesion.getSesionComercial();
            tbQueja = (TbQueja) s.createQuery("FROM TbQueja t WHERE t.idCorrQueja=? order by t.idCorrQueja desc").setLong(0, numQueja).setMaxResults(1).uniqueResult();
            if (tbQueja == null) {
                throw new ExceptionReclamos("QUEJA N° " + numQueja + " NO EXISTE");
            }
        } catch (RuntimeException e) {
            throw e;
        } finally {
            Sesion.cerrarSession(s);
        }
        return tbQueja;
    }

    @Override
    public ca_TableBeanBinding_BuscarDatosQuejaSunass buscarDatosQuejaParaDerivarASunass(Long numQueja) {
        ca_TableBeanBinding_BuscarDatosQuejaSunass datosQueja = new ca_TableBeanBinding_BuscarDatosQuejaSunass();
        Session s = null;
        SimpleDateFormat formatter = new SimpleDateFormat("dd/MM/yyyy");
        try {
            s = Sesion.getSesionComercial();
            datosQueja = (ca_TableBeanBinding_BuscarDatosQuejaSunass) s.getNamedQuery("ca_TableBeanBinding_BuscarDatosQuejaSunass.getdatosQuejaSunass")
                    .setLong(0, numQueja)
                    .setMaxResults(1)
                    .uniqueResult();
            if (datosQueja == null) {
                throw new ExceptionReclamos("QUEJA N° " + numQueja + " NO EXISTE");
            } else if (datosQueja.getIdEstadoQueja().trim().equals("2")) {
                throw new ExceptionReclamos("LA QUEJA N° " + datosQueja.getNumQueja() + " YA FINALIZÓ SU PROCESO");
            } else if (datosQueja.getIdEstadoQueja().trim().equals("4")) {
                String fecha = Fecha.cambiarFormatoInmediato(datosQueja.getFechaEnvioQuejaSunass(), "dd/MM/yyyy");
                throw new ExceptionReclamos("LA QUEJA N° " + datosQueja.getNumQueja() + " YA HA SIDO ENVIADA A SUNASS POR USUARIO " + datosQueja.getNombreUsuarioEnvioQuejaSunnas() + " CON FECHA " + fecha);
            } else if (datosQueja.getIdEstadoQueja().trim().equals("5")) {
                throw new ExceptionReclamos("LA QUEJA N° " + datosQueja.getNumQueja() + " YA CUENTA CON RESOLUCIÓN SUNASS N° " + datosQueja.getNumeroResolucionSunnas());
            }
        } catch (RuntimeException e) {
            throw e;
        } finally {
            Sesion.cerrarSession(s);
        }
        return datosQueja;
    }

    @Override
    public ca_TableBeanBinding_BuscarDatosDerivarQueja buscarDatosQuejaParaDerivar(Long numQueja) {
        ca_TableBeanBinding_BuscarDatosDerivarQueja datosQueja = new ca_TableBeanBinding_BuscarDatosDerivarQueja();
        Session s = null;
        try {
            s = Sesion.getSesionComercial();
            datosQueja = (ca_TableBeanBinding_BuscarDatosDerivarQueja) s.getNamedQuery("ca_TableBeanBinding_BuscarDatosDerivarQueja.getDatosDerivarQueja")
                    .setLong(0, numQueja)
                    .setMaxResults(1)
                    .uniqueResult();
            if (datosQueja == null) {
                throw new ExceptionReclamos("QUEJA N° " + numQueja + " NO EXISTE");
            } else if (datosQueja.getIdEstadoQueja().trim().equals("2")) {
                throw new ExceptionReclamos("LA QUEJA N° " + datosQueja.getNumQueja() + " YA FINALIZÓ SU PROCESO");
            }
        } catch (RuntimeException e) {
            throw e;
        } finally {
            Sesion.cerrarSession(s);
        }
        return datosQueja;
    }

    @Override
    public TbSeguimientoQuejas enviarQuejaASunass(DatosDerivarReclamo ddr) {
        Session s = null;
        TbSeguimientoQuejas tbSeguimientoQuejas = null;
        Transaction tx = null;
        TbQueja tbQueja = null;
        try {
            s = Sesion.getSesionComercial();
            tx = s.beginTransaction();
            tx.begin();
            tbQueja = (TbQueja) s.createQuery("FROM TbQueja t WHERE t.idCorrQueja=? order by t.idCorrQueja desc")
                    .setLong(0, ddr.getNumApelacion())//numero de queja se reutiizo clase
                    .setMaxResults(1).uniqueResult();
            if (tbQueja == null) {
                throw new ExceptionReclamos("QUEJA N° " + ddr.getNumApelacion() + " NO EXISTE");
            } else if (tbQueja.getIdEstadoQuejaT().trim().equals("2")) {
                throw new ExceptionReclamos("LA QUEJA N° " + ddr.getNumApelacion() + " YA FINALIZÓ SU PROCESO");
            }
            tbSeguimientoQuejas = new TbSeguimientoQuejas();
            tbSeguimientoQuejas.setFechaSeguimiento(Calendar.getInstance().getTime());
            tbSeguimientoQuejas.setFechaTareaRealizada(Calendar.getInstance().getTime());
            tbSeguimientoQuejas.setIdAreaActualT(ddr.getIdAreaActual());
            tbSeguimientoQuejas.setTareaAreaActual("ENVIO DE QUEJA N° " + tbQueja.getIdCorrQueja() + " DE " + ((tbQueja.getIdTipoDocumentoQuejaT().trim()).equals("1") ? "PROBLEMA" : "RECLAMO") + " N° " + tbQueja.getIdCorrProblemaReclamo() + " A SUNASS");
            tbSeguimientoQuejas.setTareaAreaSiguiente(ddr.getTareaAreaSiguiente());
            tbSeguimientoQuejas.setIdAreaSiguienteT(ddr.getIdAreaSiguiente());
            tbSeguimientoQuejas.setIdUsuario(ddr.getIdusuario());
            tbQueja.setIdEstadoQuejaT(Parametro.IdEstadoQueja_REMITIDO_A_SUNASS.getVal());
            tbSeguimientoQuejas.setTbQueja(tbQueja);
            s.save(tbSeguimientoQuejas);
            tbQueja.setNumSeguimientoUlt(tbSeguimientoQuejas.getIdCorrSeguimientoQuejas().intValue());
            tbQueja.setFechaSeguimientoUlt(tbSeguimientoQuejas.getFechaSeguimiento());
            tbQueja.setIdUsuarioEnvioQuejaSunass(servicioUsuario.getDniUsuario());
            tbQueja.setNombreUsuarioEnvioQuejaSunnas(servicioUsuario.getUsuarioLogueado());
            tbQueja.setFechaEnvioQuejaSunass(new Fecha(ddr.getFechaTareaRealizada(), Fecha.DATE_FORMAT_DEFAULT).getDate());

            s.update(tbQueja);
            if (tbQueja.getTbSuministro() != null) {
                registrarComportamientoComercialQuejaEnvioSunass(s, tbQueja);
            }
            tx.commit();
        } catch (Exception ex) {
            try {
                verlog.warn("enviarQuejaASunass Business -", ex);
                if (tx != null) {
                    tx.rollback();
                }
                throw ex;
            } catch (Exception ex1) {
                verlog.warn("enviarQuejaASunass Business -", ex);
            }
        } finally {
            if (s != null && s.isOpen()) {
                Sesion.cerrarSession(s);
            }
        }
        return tbSeguimientoQuejas;
    }

    private void registrarComportamientoComercialQuejaEnvioSunass(Session s, TbQueja tbQueja) {
        // REGISTRANDO COMPORTAMIENTO COMERCIAL
        TbComportamientoComercial comportamientoComercial = new TbComportamientoComercial();
        comportamientoComercial.setDescripcion("REGISTRO DE ENVÍO DE QUEJA N° " + tbQueja.getIdCorrQueja() + " A SUNASS POR USUARIO " + servicioUsuario.getDniUsuario() + " - " + servicioUsuario.getUsuarioLogueado());
        comportamientoComercial.setFechaProceso(new Date());
        comportamientoComercial.setIdTipoAnexo(Parametro.IdAnexo_ENVIO_QUEJA_SUNASS.getVal());
        comportamientoComercial.setNumAnexo("" + tbQueja.getIdCorrQueja());
        comportamientoComercial.setTbSuministro(tbQueja.getTbSuministro());
        s.save(comportamientoComercial);
    }

    @Override
    public TbSeguimientoQuejas derivarQuejaOtraArea(DatosDerivarReclamo ddr) {
        Session s = null;
        TbSeguimientoQuejas tbSeguimientoQuejas = null;
        Transaction tx = null;
        TbQueja tbQueja = null;
        try {
            s = Sesion.getSesionComercial();
            tx = s.beginTransaction();
            tx.begin();
            //numero de queja se reutiizo clase
            tbQueja = (TbQueja) s.createQuery("FROM TbQueja t WHERE t.idCorrQueja=? order by t.idCorrQueja desc").setLong(0, ddr.getNumReclamo()).setMaxResults(1).uniqueResult();
            if (tbQueja == null) {
                throw new ExceptionReclamos("QUEJA N° " + ddr.getNumApelacion() + " NO EXISTE");
            } else if (tbQueja.getIdEstadoQuejaT().equals("2")) {
                throw new ExceptionReclamos("LA QUEJA N° " + ddr.getNumApelacion() + " YA FINALIZÓ SU PROCESO");
            }
            tbSeguimientoQuejas = new TbSeguimientoQuejas();
            tbSeguimientoQuejas.setFechaSeguimiento(Calendar.getInstance().getTime());
            tbSeguimientoQuejas.setFechaTareaRealizada(Calendar.getInstance().getTime());
            tbSeguimientoQuejas.setIdAreaActualT(ddr.getIdAreaActual());
            tbSeguimientoQuejas.setTareaAreaActual(ddr.getTareaRealizada());
            tbSeguimientoQuejas.setTareaAreaSiguiente(ddr.getTareaAreaSiguiente());
            tbSeguimientoQuejas.setIdAreaSiguienteT(ddr.getIdAreaSiguiente());
            tbSeguimientoQuejas.setIdUsuario(ddr.getIdusuario());
            tbSeguimientoQuejas.setTbQueja(tbQueja);
            s.save(tbSeguimientoQuejas);
            tbQueja.setNumSeguimientoUlt(tbSeguimientoQuejas.getIdCorrSeguimientoQuejas().intValue());
            tbQueja.setFechaSeguimientoUlt(tbSeguimientoQuejas.getFechaSeguimiento());
            s.update(tbQueja);
            tx.commit();
        } catch (Exception ex) {
            try {
                if (tx != null) {
                    tx.rollback();
                }
                throw ex;
            } catch (Exception ex1) {
                verlog.warn("derivarQuejaOtraArea Business -", ex);
            }
        } finally {
            if (s != null && s.isOpen()) {
                Sesion.cerrarSession(s);
            }
        }
        return tbSeguimientoQuejas;
    }

    @Override
    public DatosQuejaSunass buscarDatosRegistroResolucionSunass(String tipoReclamoProblema, Integer idCorrReclamoProblema) throws ExceptionComercial, Exception {
        Session s = null;
        ca_TableBeanBinding_BuscarProblemaReclamo informacionProblemaReclamo = null;
        DatosQuejaSunass datosQuejaSunass = new DatosQuejaSunass();
        SimpleDateFormat formatter = new SimpleDateFormat("dd/MM/yyyy");
        try {
            s = Sesion.getSesionComercial();
            informacionProblemaReclamo = (ca_TableBeanBinding_BuscarProblemaReclamo) s.getNamedQuery("ca_TableBeanBinding_BuscarProblemaReclamo.getdatosProblemaReclamo").setString(0, tipoReclamoProblema).setLong(1, idCorrReclamoProblema).uniqueResult();
            if (informacionProblemaReclamo == null) {
                throw new ExceptionReclamos((tipoReclamoProblema.equals("R") ? "EL RECLAMO N° " : "EL PROBLEMA N° ") + idCorrReclamoProblema + " NO EXISTE");
            }
            if (informacionProblemaReclamo.getIdCorrQueja() == null) {
                throw new ExceptionReclamos((tipoReclamoProblema.equals("R") ? "EL RECLAMO N° " : "EL PROBLEMA N° ") + idCorrReclamoProblema + " NO TIENE ASIGNADA NINGUNA QUEJA");
            }
            if (Parametro.IdEstadoQueja_ATENDIDO.getVal().equals(informacionProblemaReclamo.getEstadoQueja().trim())) {
                throw new ExceptionReclamos((tipoReclamoProblema.equals("R") ? "EL RECLAMO N° " : "EL PROBLEMA N° ") + idCorrReclamoProblema + " CON QUEJA N° " + informacionProblemaReclamo.getIdCorrQueja() + " YA FUE ATENDIDA");
            }
            if (Parametro.IdEstadoQueja_RESUELTO_POR_SUNASS.getVal().equals(informacionProblemaReclamo.getEstadoQueja().trim())) {
                throw new ExceptionReclamos((tipoReclamoProblema.equals("R") ? "EL RECLAMO N° " : "EL PROBLEMA N° ") + idCorrReclamoProblema + " CON QUEJA N° " + informacionProblemaReclamo.getIdCorrQueja() + " YA PRESENTA RESOLUCIÓN SUNASS N° " + informacionProblemaReclamo.getNumeroResolucionSunnas());
            }
            if (!Parametro.IdEstadoQueja_REMITIDO_A_SUNASS.getVal().equals(informacionProblemaReclamo.getEstadoQueja().trim())) {
                throw new ExceptionComercial((tipoReclamoProblema.equals("R") ? "EL RECLAMO N° " : "EL PROBLEMA N° ") + idCorrReclamoProblema + " TIENE QUEJA N° " + informacionProblemaReclamo.getIdCorrQueja() + " PERO NO HA SIDO REGISTRADO EL ENVIO A SUNASS.");
            }
            datosQuejaSunass.setIdCorrQueja(informacionProblemaReclamo.getIdCorrQueja());
            datosQuejaSunass.setFechaQueja(informacionProblemaReclamo.getFechaRegistroQueja());
            datosQuejaSunass.setSuministro(informacionProblemaReclamo.getNumInscripcion());
            datosQuejaSunass.setIdCorrProblemaReclamo(informacionProblemaReclamo.getIdCorrProblemaReclamo());
            datosQuejaSunass.setFechaProblemaReclamo(informacionProblemaReclamo.getFechaProblemaReclamo());
            datosQuejaSunass.setSolicitante(informacionProblemaReclamo.getNombreCliente() + " " + informacionProblemaReclamo.getApellidoPaterno() + " " + informacionProblemaReclamo.getApellidoMaterno());
            datosQuejaSunass.setDniSolicitante(informacionProblemaReclamo.getNumDocumento());
            datosQuejaSunass.setEmail(informacionProblemaReclamo.getEmailCliente());
            //obtenieno recibos
            if (tipoReclamoProblema.equals("R")) {
                TbReclamo reclamo = tbReclamoFacadeLocal.find(s, informacionProblemaReclamo.getIdCorrProblemaReclamo());
                List<TO_ReciboFacturacion> listaRecibosDeReclamo = reconsideracionBusinessLocal.obtenerListaRecibosDeReclamo(reclamo);
                datosQuejaSunass.setListaReciboDeReclamo(listaRecibosDeReclamo);
            }
        } catch (RuntimeException e) {
            throw e;
        } finally {
            Sesion.cerrarSession(s);
        }
        return datosQuejaSunass;
    }

    @Override
    public Long registrarQuejaResolucionSunass(QuejaResolucionSunass r) throws ExceptionComercial, Exception {
        Session s = null;
        TbQuejaResolucionSunass tbQuejaResolucionSunass = null;
        Long idCorrTbQuejaResolucionSunassTmp = null;
        Transaction transaccion = null;
        try {
            s = Sesion.getSesionComercial();
            transaccion = s.beginTransaction();
            transaccion.begin();
            String anio = r.getAnio();
            String numero = r.getNumero();
            tbQuejaResolucionSunass = (TbQuejaResolucionSunass) s.getNamedQuery("TbQuejaResolucionSunass.findByRsAnioNumero").setString("rsAnio", anio).setString("rsNumero", numero).uniqueResult();
            Boolean poseeArticuloFundado = Boolean.FALSE;
            if (tbQuejaResolucionSunass != null) {
                throw new ExceptionReclamos("RESOLUCION DE SUNASS " + numero + "-" + anio + " YA FUE REGISTRADA A PARTIR DE LA QUEJA " + tbQuejaResolucionSunass.getTbQueja().getIdCorrQueja());
            }
            tbQuejaResolucionSunass = new TbQuejaResolucionSunass();
            TbQueja tbQueja = (TbQueja) s.createCriteria(TbQueja.class).add(Restrictions.eq("idCorrQueja", r.getIdCorrQueja())).uniqueResult();
            tbQuejaResolucionSunass.setRsNumero(numero);
            tbQuejaResolucionSunass.setRsAnio(anio);
            Fecha miFecha = new Fecha(r.getFechaEmision());
            Date fechaEmision = miFecha.getDate();
            tbQuejaResolucionSunass.setRsFechaEmision(fechaEmision);
            tbQuejaResolucionSunass.setIdUsuario(servicioUsuario.getDniUsuario());
            tbQuejaResolucionSunass.setNombreUsuario(servicioUsuario.getUsuarioLogueado());
            tbQuejaResolucionSunass.setTbQueja(tbQueja);
            tbQuejaResolucionSunass.setObservacion(r.getObservacion());
            tbQuejaResolucionSunass.setFechaRegistro(Calendar.getInstance().getTime());
            tbQuejaResolucionSunass.setFechaRecepcion((new Fecha(r.getFechaRecepcion()).getDate()));
            tbQuejaResolucionSunass.setIdTipoSalaT(r.getIdTipoSalaT());
            tbQuejaResolucionSunass.setVisto(r.getVisto());
            tbQuejaResolucionSunass.setMateriaControvertida(r.getMateriaControvertida());
            tbQuejaResolucionSunass.setAnalisis(r.getAnalisis());
            tbQuejaResolucionSunass.setResolucionSunass(r.getResolucionSunass());
            s.save(tbQuejaResolucionSunass);
            s.flush();
            idCorrTbQuejaResolucionSunassTmp = tbQuejaResolucionSunass.getIdCorrTbQuejaResolucionSunass();
            //ADD QuejaResolucionSunassArticulos           
            if (idCorrTbQuejaResolucionSunassTmp != null) {
                JSONArray arrayArticulos = r.getResolucionSunassArticulos();
                for (int i = 0; i < arrayArticulos.size(); i++) {
                    JSONObject objArticulo = arrayArticulos.getJSONObject(i);
                    QuejaResolucionSunassArticulos objQRSA = new QuejaResolucionSunassArticulos();
                    String idEstadoArticuloSunass = objArticulo.getString("estado");
                    objQRSA.setArt_numero(objArticulo.getString("articulo"));
                    objQRSA.setArt_descripcion(objArticulo.getString("descripcion"));
                    objQRSA.setId_tipo_estado_articulo_sunass(objArticulo.getString("estado"));
                    objQRSA.setId_corr_queja_resolucion_sunass(idCorrTbQuejaResolucionSunassTmp);
                    registrarQuejaResolucionSunassArticulos(objQRSA, s);
                    if (Parametro.idEstadoArticuloResolucionSunass_FUNDADO.getVal().equals(idEstadoArticuloSunass)) {
                        poseeArticuloFundado = Boolean.TRUE;
                    }
                }
            } else {
                throw new ExceptionReclamos("NO SE PUDO REGISTRAR LA RESOLUCI\u00D3N SUNASS ");
            }
            if (Parametro.IdTipoDocumentoQuejaT_RECLAMO.getVal().equals(tbQueja.getIdTipoDocumentoQuejaT().trim())) {
                List<TO_ReciboFacturacionParaSolicitudAplicacion> lista = r.getListaRecibosFacturacionParaQueja();
                List<TbQuejaResolucionSunassMesesRefacturar> listaTbSolicitudAplicacionMesesRefacturar = getListaTbQuejaResolucionSunassMesesRefacturar(s, lista);
                for (TbQuejaResolucionSunassMesesRefacturar tbQuejaResolucionSunassMesesRefacturar : listaTbSolicitudAplicacionMesesRefacturar) {
                    tbQuejaResolucionSunassMesesRefacturar.setTbQueja(tbQueja);
                    s.save(tbQuejaResolucionSunassMesesRefacturar);
                    Collection<TbQuejaResolucionSunassMesesRefacturarConceptos> tbQuejaResolucionSunassMesesRefacturarConceptosCollection = tbQuejaResolucionSunassMesesRefacturar.getTbQuejaResolucionSunassMesesRefacturarConceptosCollection();
                    if (tbQuejaResolucionSunassMesesRefacturarConceptosCollection != null) {
                        for (TbQuejaResolucionSunassMesesRefacturarConceptos tbQuejaResolucionSunassMesesRefacturarConceptos : tbQuejaResolucionSunassMesesRefacturarConceptosCollection) {
                            s.save(tbQuejaResolucionSunassMesesRefacturarConceptos);
                        }
                    }
                }
                s.flush();
            }
            tbQueja.setIdEstadoQuejaT(Parametro.IdEstadoQueja_RESUELTO_POR_SUNASS.getVal());
            tbQueja.setTbQuejaResolucionSunass(tbQuejaResolucionSunass);
            s.update(tbQueja);
            s.flush();
            if (Parametro.IdTipoDocumentoQuejaT_RECLAMO.getVal().equals(tbQueja.getIdTipoDocumentoQuejaT().trim())) {
                derivarReclamoQuejaRegistroResolucionSunnas(s, tbQueja, r.getIdTipoSalaT(), poseeArticuloFundado);
            } else if (Parametro.IdTipoDocumentoQuejaT_PROBLEMA.getVal().equals(tbQueja.getIdTipoDocumentoQuejaT().trim())) {
                derivarProblemaQuejaRegistroResolucionSunnas(s, tbQueja, r.getIdTipoSalaT(), poseeArticuloFundado);
            }
            registrarComportamientoComercialResolucionSunassQueja(s, tbQuejaResolucionSunass);
            if (!poseeArticuloFundado && tbQueja.getIdTipoDocumentoQuejaT().equals(Parametro.IdTipoDocumentoQuejaT_RECLAMO.getVal())) {
                TbReclamo tbReclamo = (TbReclamo) s.get(TbReclamo.class, tbQueja.getIdCorrProblemaReclamo());
                String numDocumentoFinalizacion = String.format("%1$04d", Integer.valueOf(tbQuejaResolucionSunass.getRsNumero())) + '-' + tbQuejaResolucionSunass.getRsAnio();
                if (!Boolean.TRUE.equals(tbReclamo.getFlagReclamoFinalizado())) {
                    tbReclamoFacadeLocal.finalizarProcesoReclamo(s, tbReclamo, Parametro.IdTipoFinalizacionReclamoT_RESOLUCION_SUNASS_NO_FUNDADO_POR_QUEJA, null, "", numDocumentoFinalizacion, Boolean.FALSE, null, Boolean.FALSE);
                }
                tbQuejaFacadeLocal.finalizarProcesoQueja(s, tbQueja, Parametro.IdTipoFinalizacionQuejaT_RESOLUCION_SUNASS_NO_FUNDADO, "", numDocumentoFinalizacion, null, Boolean.FALSE);
            }
            transaccion.commit();
        } catch (RuntimeException ex) {
            verlog.error("registrarQuejaResolucionSunass", ex);
            if (transaccion != null) {
                transaccion.rollback();
            }
            throw ex;
        } finally {
            Sesion.cerrarSession(s);
        }
        return idCorrTbQuejaResolucionSunassTmp;
    }

    public boolean registrarQuejaResolucionSunassArticulos(QuejaResolucionSunassArticulos r, Session s) {
        //Session s = null;
        boolean b = false;
        TbQuejaResolucionSunassArticulos tbQuejaResolucionSunassArticulos = null;
        try {
            tbQuejaResolucionSunassArticulos = new TbQuejaResolucionSunassArticulos();
            tbQuejaResolucionSunassArticulos.setArtDescripcion(r.getArt_descripcion());
            tbQuejaResolucionSunassArticulos.setArtNumero(r.getArt_numero());
            tbQuejaResolucionSunassArticulos.setIdTipoEstadoArticuloSunassT(r.getId_tipo_estado_articulo_sunass());
            tbQuejaResolucionSunassArticulos.setTbQuejaResolucionSunass(new TbQuejaResolucionSunass(r.getId_corr_queja_resolucion_sunass()));
            //s = Sesion.getSesionComercial();
            s.save(tbQuejaResolucionSunassArticulos);
            s.flush();
            b = true;
        } catch (Exception ex) {
            verlog.warn("tbQuejaResolucionSunassArticulos", ex);
        } finally {
            //Sesion.cerrarSession(s);
        }
        return b;
    }

    private List<TbQuejaResolucionSunassMesesRefacturar> getListaTbQuejaResolucionSunassMesesRefacturar(Session s, List<TO_ReciboFacturacionParaSolicitudAplicacion> listaToReciboFacturacionParaQuejaResolucionSunass) {
        List<TbQuejaResolucionSunassMesesRefacturar> listaTbQuejaMesesRefacturar = new ArrayList<TbQuejaResolucionSunassMesesRefacturar>(listaToReciboFacturacionParaQuejaResolucionSunass.size());

        for (TO_ReciboFacturacionParaSolicitudAplicacion temp : listaToReciboFacturacionParaQuejaResolucionSunass) {
            TbQuejaResolucionSunassMesesRefacturar tbQuejaResolucionSunassMesesRefacturar = new TbQuejaResolucionSunassMesesRefacturar();
            tbQuejaResolucionSunassMesesRefacturar.setNumeroDocumento(temp.getIdCorrRecFac());
            tbQuejaResolucionSunassMesesRefacturar.setIdTipoDocumentoPago(Parametro.IdTipoDocumentoPago_RF.getInt());
            tbQuejaResolucionSunassMesesRefacturar.setMonto(temp.getNuevoMonto());
            tbQuejaResolucionSunassMesesRefacturar.setVolumen(temp.getNuevoVolumen());
            tbQuejaResolucionSunassMesesRefacturar.setMontoNota(temp.getMontoNota());
            tbQuejaResolucionSunassMesesRefacturar.setIdTipoNotaGeneradaT(temp.getIdTipoNotaGeneradaT().shortValue());
            TbReciboFacturacion tbReciboFacturacion = tbReciboFacturacionFacadeLocal.find(s, temp.getIdCorrRecFac());
            if (tbReciboFacturacion == null) {
                throw new RuntimeException("RECIBO FACTURACION ID " + temp.getIdCorrRecFac() + " NO ENCONTRADO");
            }
            tbQuejaResolucionSunassMesesRefacturar.setAnio(tbReciboFacturacion.getAnioFacturacion());
            tbQuejaResolucionSunassMesesRefacturar.setMes(tbReciboFacturacion.getMesFacturacion());
            List<DetalleServConc> listaDetalleConceptos = temp.getListaDetalleConceptos();
            if (listaDetalleConceptos != null) {
                List<TbQuejaResolucionSunassMesesRefacturarConceptos> listaConceptos = new ArrayList<TbQuejaResolucionSunassMesesRefacturarConceptos>(listaDetalleConceptos.size());
                for (DetalleServConc detalleServConc : listaDetalleConceptos) {
                    TbQuejaResolucionSunassMesesRefacturarConceptos conceptos = new TbQuejaResolucionSunassMesesRefacturarConceptos();
                    conceptos.setNuevoMontoCargado(BigDecimal.valueOf(detalleServConc.getMonto()));
                    conceptos.setTbReciboFacturacionCargos(new TbReciboFacturacionCargos(detalleServConc.getIdCorrRecFac()));
                    conceptos.setTbQuejaResolucionSunassMesesRefacturar(tbQuejaResolucionSunassMesesRefacturar);
                    listaConceptos.add(conceptos);
                }
                tbQuejaResolucionSunassMesesRefacturar.setTbQuejaResolucionSunassMesesRefacturarConceptosCollection(listaConceptos);
            }
            listaTbQuejaMesesRefacturar.add(tbQuejaResolucionSunassMesesRefacturar);
        }
        return listaTbQuejaMesesRefacturar;
    }

    private void derivarReclamoQuejaRegistroResolucionSunnas(Session s, TbQueja tbQueja, String idTipoSalaT, Boolean poseeArticuloFundado) {
        Date fecha = Calendar.getInstance().getTime();
        TbQuejaResolucionSunass tbQuejaResolucionSunass = tbQueja.getTbQuejaResolucionSunass();
        TbSeguimientoQuejas tbSeguimientoQuejas = new TbSeguimientoQuejas();
        TbSeguimientoQuejas tbSeguimientoQuejasUltimo = tbQuejaFacadeLocal.buscarUltimoSeguimientoQueja(s, tbQueja.getIdCorrQueja());
        String numResSunass = String.format("%1$04d", Integer.valueOf(tbQuejaResolucionSunass.getRsNumero())) + '-' + tbQuejaResolucionSunass.getRsAnio();
        String tareaSiguiente = poseeArticuloFundado ? "LA RESOLUCIÓN SUNASS POSEE ARTÍCULO(S) FUNDADO(S). EJECUTAR LO DICTAMINADO POR SUNASS." : "ARCHIVAR QUEJA.";
        String tipoSala = " SALA " + Parametro.getTipoSala(idTipoSalaT).getDescripcion();
        tbSeguimientoQuejas.setTbQueja(tbQueja);
        tbSeguimientoQuejas.setFechaTareaRealizada(fecha);
        tbSeguimientoQuejas.setIdAreaActualT(tbSeguimientoQuejasUltimo.getIdAreaSiguienteT());
        tbSeguimientoQuejas.setTareaAreaActual("SE REGISTRÓ RESOLUCIÓN SUNASS N° " + numResSunass + tipoSala + " A PARTIR DE LA QUEJA N° " + tbQueja.getIdCorrQueja());
        tbSeguimientoQuejas.setIdAreaSiguienteT(Parametro.IdArea_COMERCIALIZACION.getVal());
        tbSeguimientoQuejas.setTareaAreaSiguiente(tareaSiguiente + ". (DERIVACIÓN AUTOMÁTICA)");
        tbSeguimientoQuejas.setFechaSeguimiento(fecha);
        tbSeguimientoQuejas.setIdUsuario(Parametro.idUsuarioSistema_USUARIO_SISTEMA_1.getVal());
        s.save(tbSeguimientoQuejas);
        s.flush();
        tbQueja.setNumSeguimientoUlt(tbSeguimientoQuejas.getIdCorrSeguimientoQuejas().intValue());
        tbQueja.setFechaSeguimientoUlt(fecha);
        s.update(tbQueja);
        s.flush();
        if (poseeArticuloFundado) { //derivacion automatica si es fundado 
            TbSeguimientoQuejas tbSeguimientoQueja = new TbSeguimientoQuejas();
            TbSeguimientoQuejas tbSeguimientoQuejaUltimo = tbQuejaFacadeLocal.buscarUltimoSeguimientoQueja(s, tbQueja.getIdCorrQueja());
            tbSeguimientoQueja.setTbQueja(tbQueja);
            tbSeguimientoQueja.setFechaTareaRealizada(fecha);
            tbSeguimientoQueja.setIdAreaActualT(tbSeguimientoQuejaUltimo.getIdAreaSiguienteT());
            tbSeguimientoQueja.setTareaAreaActual("SE DERIVA A FACTURACIÓN PARA REFACTURACIÓN");
            tbSeguimientoQueja.setIdAreaSiguienteT(Parametro.IdArea_FACTURACION.getVal());
            tbSeguimientoQueja.setTareaAreaSiguiente("REFACTURAR");
            tbSeguimientoQueja.setFechaSeguimiento(fecha);
            tbSeguimientoQueja.setIdUsuario(Parametro.idUsuarioSistema_USUARIO_SISTEMA_1.getVal());
            s.save(tbSeguimientoQueja);
            s.flush();
            tbQueja.setNumSeguimientoUlt(tbSeguimientoQueja.getIdCorrSeguimientoQuejas().intValue());
            tbQueja.setFechaSeguimientoUlt(fecha);
            s.update(tbQueja);
            s.flush();
        }

    }

    private void derivarProblemaQuejaRegistroResolucionSunnas(Session s, TbQueja tbQueja, String idTipoSalaT, Boolean poseeArticuloFundado) {
        Date fecha = Calendar.getInstance().getTime();
        TbQuejaResolucionSunass tbQuejaResolucionSunass = tbQueja.getTbQuejaResolucionSunass();
        TbSeguimientoQuejas tbSeguimientoQuejas = new TbSeguimientoQuejas();
        TbSeguimientoQuejas tbSeguimientoQuejasUltimo = tbQuejaFacadeLocal.buscarUltimoSeguimientoQueja(s, tbQueja.getIdCorrQueja());
        String numResSunass = String.format("%1$04d", Integer.valueOf(tbQuejaResolucionSunass.getRsNumero())) + '-' + tbQuejaResolucionSunass.getRsAnio();
        String tareaSiguiente = poseeArticuloFundado ? "LA RESOLUCIÓN SUNASS POSEE ARTÍCULO(S) FUNDADO(S). EJECUTAR LO DICTAMINADO POR SUNASS." : "ARCHIVAR QUEJA.";
        String tipoSala = " SALA " + Parametro.getTipoSala(idTipoSalaT).getDescripcion();
        tbSeguimientoQuejas.setFechaSeguimiento(fecha);
        tbSeguimientoQuejas.setFechaTareaRealizada(fecha);
        tbSeguimientoQuejas.setIdAreaActualT(tbSeguimientoQuejasUltimo.getIdAreaSiguienteT());
        tbSeguimientoQuejas.setTareaAreaActual("SE REGISTRÓ RESOLUCIÓN SUNASS N° " + numResSunass + tipoSala + " A PARTIR DE LA QUEJA N° " + tbQueja.getIdCorrQueja());
        tbSeguimientoQuejas.setTareaAreaSiguiente(tareaSiguiente + ". (DERIVACIÓN AUTOMÁTICA)");
        tbSeguimientoQuejas.setIdAreaSiguienteT(Parametro.IdArea_COMERCIALIZACION.getVal());
        tbSeguimientoQuejas.setIdUsuario(Parametro.idUsuarioSistema_USUARIO_SISTEMA_1.getVal());
        tbSeguimientoQuejas.setTbQueja(tbQueja);
        s.save(tbSeguimientoQuejas);
        tbQueja.setNumSeguimientoUlt(tbSeguimientoQuejas.getIdCorrSeguimientoQuejas().intValue());
        tbQueja.setFechaSeguimientoUlt(tbSeguimientoQuejas.getFechaSeguimiento());
        //tbQueja.setTbQuejaResolucionSunass(tbQuejaResolucionSunass);
        s.update(tbQueja);
        s.flush();
    }

    private void registrarComportamientoComercialResolucionSunassQueja(Session s, TbQuejaResolucionSunass tbQuejaResolucionSunass) {
        // REGISTRANDO COMPORTAMIENTO COMERCIAL
        if (tbQuejaResolucionSunass.getTbQueja().getTbSuministro() != null) {
            TbComportamientoComercial comportamientoComercial = new TbComportamientoComercial();
            TbQueja tbQueja = tbQuejaResolucionSunass.getTbQueja();
            String tipoSala = " SALA " + Parametro.getTipoSala(tbQuejaResolucionSunass.getIdTipoSalaT()).getDescripcion();
            comportamientoComercial.setDescripcion("REGISTRO DE RESOLUCIÓN SUNASS " + tipoSala + " DE QUEJA N° " + tbQueja.getIdCorrQueja() + " DE " + (tbQueja.getIdTipoDocumentoQuejaT().equals(Parametro.IdTipoDocumentoQuejaT_PROBLEMA) ? "PROBLEMA" : "RECLAMO") + " N° " + tbQueja.getIdCorrProblemaReclamo() + " POR USUARIO " + servicioUsuario.getDniUsuario() + " - " + servicioUsuario.getUsuarioLogueado());
            comportamientoComercial.setFechaProceso(new Date());
            comportamientoComercial.setIdTipoAnexo(Parametro.IdEstadoQueja_RESUELTO_POR_SUNASS.getVal());
            comportamientoComercial.setNumAnexo("" + String.format("%1$04d", Integer.valueOf(tbQuejaResolucionSunass.getRsNumero())) + '-' + tbQuejaResolucionSunass.getRsAnio());
            comportamientoComercial.setTbSuministro(tbQuejaResolucionSunass.getTbQueja().getTbSuministro());
            s.save(comportamientoComercial);
        }
    }

    @Override
    public List<BigInteger> obtenerReclamosParaImprimirFormato2Masivo(Integer idProvincia, Integer idDistrito, String fechaInicio, String fechaFin) throws Exception, ExceptionComercial {
        Session s = null;
        List<BigInteger> lista = null;
        try {
            s = Sesion.getSesionComercial();
            System.out.println("idProvincia " + idProvincia);
            System.out.println("idDistrito " + idDistrito);
            String wherePovincia = idProvincia == 0 ? "true" : "id_provincia_suministro = " + idProvincia;
            String whereDistrito = idDistrito == 0 ? "true" : "id_distrito_suministro = " + idDistrito;
            String sql = "select id_corr_reclamo from tb_reclamo where " + wherePovincia + " and " + whereDistrito + " and fecha_reclamo between '" + fechaInicio + "' and '" + fechaFin + "'";
            Query q = s.createSQLQuery(sql);
            lista = q.list();
        } catch (RuntimeException ex) {
            verlog.error("obtenerReclamosParaImprimirFormato2Masivo", ex);
            throw ex;
        } finally {
            Sesion.cerrarSession(s);
        }
        return lista;
    }

    @Override
    public PojoReclamo buscarReclamoEliminar(Long numReclamo) throws Exception {
        Session s = null;
        TbReclamo tbReclamo = null;
        TbReclamoEliminacionAutorizada tbReclamoEliminacionAutorizada = null;
        PojoReclamo reclamo;
        Date fechaSistema = new Fecha().getDate();
        try {
            s = Sesion.getSesionComercial();
            tbReclamo = (TbReclamo) s.get(TbReclamo.class, numReclamo);
            if (tbReclamo == null) {
                throw new ExceptionComercial("RECLAMO NUM. " + numReclamo + " NO EXISTE");
            }
            //oteniendo fecha actual
            SimpleDateFormat date = new SimpleDateFormat("yyyy-MM-dd");
            String fechaActual = date.format(new Date());

//            if (!(tbReclamo.getFechaReclamo().toString().equals(fechaActual))) {
//                throw new ExceptionComercial("EL RECLAMO NO SE PUEDE ELIMINAR PORQUE NO FUE GENERADO HOY");
//            }
            if (tbReclamo.getIdEstadoReclamoT().equals(Parametro.IdEstadoReclamo_ATENDIDO.getVal())) {
                throw new ExceptionComercial("EL RECLAMO NO SE PUEDE ELIMINAR PORQUE YA SE ENCUENTRA ATENDIDO");
            } //validando si tiene inspeccion interna
            
            /*
            Collection<TbReclamoInspeccionInterna> collectiontbReclamoInspeccionInterna = tbReclamo.getTbReclamoInspeccionInternaCollection();
            if (collectiontbReclamoInspeccionInterna != null) {
                for (TbReclamoInspeccionInterna reclamoInspeccionInterna : collectiontbReclamoInspeccionInterna) {
                    if (reclamoInspeccionInterna.getFecha() != null) {
                        throw new ExceptionComercial("EL RECLAMO N° " + numReclamo + " NO SE PUEDE ELIMINAR YA QUE PRESENTA INSPECCION INTERNA");
                    }
                }
            }
            //validando si tiene inspeccion externa
            Collection<TbReclamoInspeccionExterna> collectiontbReclamoInspeccionExterna = tbReclamo.getTbReclamoInspeccionExternaCollection();
            if (collectiontbReclamoInspeccionExterna != null) {
                for (TbReclamoInspeccionExterna reclamoInspeccionExterna : collectiontbReclamoInspeccionExterna) {
                    if (reclamoInspeccionExterna.getFecha() != null) {
                        throw new ExceptionComercial("EL RECLAMO N° " + numReclamo + " NO SE PUEDE ELIMINAR YA QUE PRESENTA INSPECCION EXTERNA");
                    }
                }
            }*/
            
            if (tbReclamo.getTbNegociacion() != null) {
                throw new ExceptionComercial("EL RECLAMO NO SE PUEDE ELIMINAR PORQUE YA TIENE NEGOCIACIÓN REALIZADA EL DIA " + tbReclamo.getTbNegociacion().getFechaNegociacion());
            }
            tbReclamoEliminacionAutorizada = (TbReclamoEliminacionAutorizada) s.getNamedQuery("TbReclamoEliminacionAutorizada.findByAutorizacion").setBoolean("flagAutorizacionUsada", Boolean.FALSE).setLong("idCorrReclamo", numReclamo).uniqueResult(); //
            if (tbReclamoEliminacionAutorizada != null) {
                String fechaAutorizacion = date.format(tbReclamoEliminacionAutorizada.getFechaRegistro());
                if (fechaAutorizacion.equals(fechaActual)) {
                    throw new ExceptionComercial("EL RECLAMO N° " + numReclamo + " YA TIENE UNA AUTORIZACIÓN PENDIENTE REGISTRADA EL " + tbReclamoEliminacionAutorizada.getFechaRegistro());
                }
            }
            //LENANDO DATOS
            reclamo = new PojoReclamo();
            TbTipoReclamoProblema tbTipoReclamoProblema = tbReclamo.getTbTipoReclamoProblema();
            List<TbTipoReclamoProblemaMedioProbatorio> listaTbTipoReclamoProblemaMedioProbatorio = new ArrayList<TbTipoReclamoProblemaMedioProbatorio>(tbTipoReclamoProblema.getTbTipoReclamoProblemaMedioProbatorioCollection());
            reclamo.setIdCorrReclamo(tbReclamo.getIdCorrReclamo());
            reclamo.setFechaReclamo(new Fecha(tbReclamo.getFechaReclamo(), Fecha.DATE_FORMAT_BD_2).getDate());
            Parametro estadoReclamo = Parametro.getEstadoReclamo(tbReclamo.getIdEstadoReclamoT());
            reclamo.setIdEstadoReclamoT(estadoReclamo.getDescripcion());
            reclamo.setNumInscripcion(tbReclamo.getTbSuministro().getNumInscripcion());
            reclamo.setIdTipoSolicitanteReclamo(tbReclamo.getTbSuministro().getNombreTitularSuministro());
            reclamo.setIdTipoReclamoT(tbTipoReclamoProblema.getIdTipoReclamoT() + "-" + tbTipoReclamoProblema.getDescripcion());
        } catch (RuntimeException e) {
            throw e;
        } finally {
            Sesion.cerrarSession(s);
        }
        return reclamo;
    }

    @Override
    public void autorizarEliminarReclamo(TbReclamoEliminacionAutorizada tbReclamoEliminacionAutorizada) throws Exception {
        Session s = null;
        try {
            s = Sesion.getSesionComercial();
            s.save(tbReclamoEliminacionAutorizada);
            s.flush();
        } catch (Exception e) {
            throw e;
        } finally {
            Sesion.cerrarSession(s);
        }

    }

    @Override
    public PojoReclamo buscarAutorizacionReclamoEliminar(Long numReclamo) throws Exception {
        Session s = null;
        TbReclamo tbReclamo = null;
        TbReclamoEliminacionAutorizada tbReclamoEliminacionAutorizada = null;
        TableBeanBinding_Reclamo tableBeanBinding_Reclamo = null;
        PojoReclamo reclamo;
        Date fechaSistema = new Fecha().getDate();
        try {
            s = Sesion.getSesionComercial();
            tableBeanBinding_Reclamo = tbReclamoFacadeLocal.buscarReclamo(s, numReclamo);

            tbReclamo = (TbReclamo) s.get(TbReclamo.class, numReclamo);
            if (tbReclamo == null || tableBeanBinding_Reclamo == null) {
                throw new ExceptionComercial("RECLAMO NUM. " + numReclamo + " NO EXISTE");
            }
            //oteniendo fecha actual
            SimpleDateFormat date = new SimpleDateFormat("yyyy-MM-dd");
            String fechaActual = date.format(new Date());
//            if (!(tbReclamo.getFechaReclamo().toString().equals(fechaActual))) {
//                throw new ExceptionComercial("EL RECLAMO NO SE PUEDE ELIMINAR PORQUE NO FUE GENERADO HOY");
//            }
            if (tbReclamo.getIdEstadoReclamoT().equals(Parametro.IdEstadoReclamo_ATENDIDO.getVal())) {
                throw new ExceptionComercial("EL RECLAMO NO SE PUEDE ELIMINAR PORQUE YA SE ENCUENTRA ATENDIDO");
            }
            if (tbReclamo.getTbNegociacion() != null) {
                throw new ExceptionComercial("EL RECLAMO NO SE PUEDE ELIMINAR PORQUE YA TIENE NEGOCIACIÓN REALIZADA EL DIA " + tbReclamo.getTbNegociacion().getFechaNegociacion());
            }
            //validando si tiene autorizacion 
            tbReclamoEliminacionAutorizada = (TbReclamoEliminacionAutorizada) s.getNamedQuery("TbReclamoEliminacionAutorizada.findByAutorizacion").setBoolean("flagAutorizacionUsada", Boolean.FALSE).setLong("idCorrReclamo", numReclamo).uniqueResult(); //
            if (tbReclamoEliminacionAutorizada == null) {
                throw new ExceptionComercial("NO EXISTE AUTORIZACIÓN PENDIENTE PARA LA ELIMINACIÓN DEL RECLAMO");
            }
            //LENANDO DATOS
            reclamo = new PojoReclamo();
            TbTipoReclamoProblema tbTipoReclamoProblema = tbReclamo.getTbTipoReclamoProblema();
            List<TbTipoReclamoProblemaMedioProbatorio> listaTbTipoReclamoProblemaMedioProbatorio = new ArrayList<TbTipoReclamoProblemaMedioProbatorio>(tbTipoReclamoProblema.getTbTipoReclamoProblemaMedioProbatorioCollection());
            reclamo.setIdCorrReclamo(tbReclamo.getIdCorrReclamo());
            reclamo.setFechaReclamo(new Fecha(tbReclamo.getFechaReclamo(), Fecha.DATE_FORMAT_BD_2).getDate());
            Parametro estadoReclamo = Parametro.getEstadoReclamo(tbReclamo.getIdEstadoReclamoT());
            reclamo.setIdEstadoReclamoT(estadoReclamo.getDescripcion());
            reclamo.setNumInscripcion(tbReclamo.getTbSuministro().getNumInscripcion());
            reclamo.setIdTipoSolicitanteReclamo(tbReclamo.getTbSuministro().getNombreTitularSuministro());
            reclamo.setIdTipoReclamoT(tbTipoReclamoProblema.getIdTipoReclamoT() + "-" + tbTipoReclamoProblema.getDescripcion());
            reclamo.setFundamentoReclamo(tbReclamo.getFundamentoReclamo());
        } catch (RuntimeException e) {
            throw e;
        } finally {
            Sesion.cerrarSession(s);
        }
        return reclamo;
    }

    @Override
    public String eliminarReclamo(TbReclamoEliminado tbReclamoEliminado) throws Exception {
        Session s = null;
        TbReclamo tbReclamo = null;
        TableBeanBinding_Reclamo tableBeanBinding_Reclamo = null;
        String mensaje = "";
        TbReclamoEliminacionAutorizada tbReclamoEliminacionAutorizada = null;
        try {
            s = Sesion.getSesionComercial();
            tbReclamo = (TbReclamo) s.get(TbReclamo.class, tbReclamoEliminado.getIdCorrReclamo());
            tableBeanBinding_Reclamo = tbReclamoFacadeLocal.buscarReclamo(s, tbReclamoEliminado.getIdCorrReclamo());
            if (tbReclamo == null || tableBeanBinding_Reclamo == null) {
                throw new ExceptionComercial("RECLAMO NUM. " + tbReclamoEliminado.getIdCorrReclamo() + " NO EXISTE");
            }
            if (tbReclamo.getTbNegociacion() != null) {
                throw new ExceptionComercial("EL RECLAMO NO SE PUEDE ELIMINAR PORQUE YA TIENE NEGOCIACIÓN REALIZADA EL DIA " + tbReclamo.getTbNegociacion().getFechaNegociacion());
            }
            tbReclamoEliminacionAutorizada = (TbReclamoEliminacionAutorizada) s.getNamedQuery("TbReclamoEliminacionAutorizada.findByAutorizacion").setBoolean("flagAutorizacionUsada", Boolean.FALSE).setLong("idCorrReclamo", tbReclamoEliminado.getIdCorrReclamo()).uniqueResult(); //
            if (tbReclamoEliminacionAutorizada == null) {
                throw new ExceptionComercial("NO EXISTE AUTORIZACIÓN PENDIENTE PARA LA ELIMINACIÓN DEL RECLAMO");
            }
            TbSeguimientoReclamos tbSeguimientoReclamosUltimo = tbReclamoFacadeLocal.buscarUltimoSeguimientoReclamo(s, tbReclamo.getIdCorrReclamo());
            int idAreaActualReclamo = Integer.valueOf(tbSeguimientoReclamosUltimo.getIdAreaSiguienteT());
            
            mensaje = (String) s.createSQLQuery("select * from f_eliminar_reclamo(?,?,?)").setLong(0, tbReclamoEliminado.getIdCorrReclamo()).setString(1, tbReclamoEliminado.getDniUsuarioEliminacion()).setString(2, tbReclamoEliminado.getMotivoEliminacion()).uniqueResult();
            if(!mensaje.contains("EXITO")) throw new ExceptionComercial("OCURRIO UN ERROR: "+ mensaje);            
            
            tbReclamoEliminado.setFechaReclamo(tbReclamo.getFechaReclamo());
            tbReclamoEliminado.setIdEstadoReclamoT(tbReclamo.getIdEstadoReclamoT());
            tbReclamoEliminado.setIdCorrTipoReclamoProblema(tbReclamo.getTbTipoReclamoProblema().getIdCorrTipoReclamoProblema());
            tbReclamoEliminado.setFundamentoReclamo(tbReclamo.getFundamentoReclamo());
            tbReclamoEliminado.setCantidadRecibosReclamados(tableBeanBinding_Reclamo.getCantidad_recibos_reclamados());
            tbReclamoEliminado.setMesesReclamados(tableBeanBinding_Reclamo.getMeses_recibos());
            tbReclamoEliminado.setMontoRecibosReclamados(tableBeanBinding_Reclamo.getMonto_recibos_reclamados());
            tbReclamoEliminado.setNumInscripcion(tbReclamo.getTbSuministro().getNumInscripcion());
            tbReclamoEliminado.setIdTipoDocumentoT(tbReclamo.getTbReclamoSolicitante().getIdTipoDocumentoT());
            tbReclamoEliminado.setIdCliente(tbReclamo.getTbReclamoSolicitante().getIdCliente());
            tbReclamoEliminado.setIdAreaActualT(idAreaActualReclamo + "");
            tbReclamoEliminado.setNombreSolicitante(tbReclamo.getTbReclamoSolicitante().getApPaterno() + " " + tbReclamo.getTbReclamoSolicitante().getApMaterno() + " " + tbReclamo.getTbReclamoSolicitante().getNombres());
            s.save(tbReclamoEliminado);
            s.flush();
            tbReclamoEliminacionAutorizada.setfechaEliminacion(new Date());
            tbReclamoEliminacionAutorizada.setFlagAutorizacionUsada(Boolean.TRUE);
            s.update(tbReclamoEliminacionAutorizada);
            s.flush();                        
                
                
        } catch (Exception e) {
            throw e;
        } finally {
            Sesion.cerrarSession(s);
        }
        return mensaje;
    }

    @Override
    public List<BigInteger> obtenerNegociacionDeReclamosParaImprimirFormato2MasivoActaYResolucion(Integer idProvincia, Integer idDistrito, String fechaInicio, String fechaFin) throws Exception, ExceptionComercial {
        Session s = null;
        List<BigInteger> lista = null;
        try {
            s = Sesion.getSesionComercial();            
            String wherePovincia = idProvincia == 0 ? "true" : "id_provincia_suministro = " + idProvincia;
            String whereDistrito = idDistrito == 0 ? "true" : "id_distrito_suministro = " + idDistrito;
            String sql = "select id_corr_negociacion from tb_negociacion where id_corr_reclamo in ( select id_corr_reclamo from tb_reclamo where " + wherePovincia + " and " + whereDistrito + " and fecha_reclamo between '" + fechaInicio + "' and '" + fechaFin + "')";
            Query q = s.createSQLQuery(sql);
            lista = q.list();
        } catch (RuntimeException ex) {
            verlog.error("obtenerNegociacionDeReclamosParaImprimirFormato2MasivoActaYResolucion", ex);
            throw ex;
        } finally {
            Sesion.cerrarSession(s);
        }
        return lista;
    }
    
    @Override
    public TbClienteOficinaVirtual verificarClienteSuministroDeOficinaVirtualValido(Session s, String idTipoDocumento, String numDocumento, Long numInscripcion){
        // VERIFICAMOS SI CLIENTE TIENE CUENTA EN LA OFICINA VIRTUAL
        TbClienteOficinaVirtual tbClienteOficinaVirtualAux1 = (TbClienteOficinaVirtual) s.getNamedQuery("TbClienteOficinaVirtual.findByNumDocumentoClienteConfirmado").setString("idTipoDocumentoT", idTipoDocumento).setString("idCliente", numDocumento).setBoolean("flagConfirmado", true).setMaxResults(1).uniqueResult();
        if(tbClienteOficinaVirtualAux1 == null) throw new ExceptionComercial("EL NÚMERO DE DOCUMENTO DE CLIENTE NO TIENE UNA CUENTA EN LA OFICINA VIRTUAL");                
        // VERIFICAMOS SI SUMINISTRO TIENE CLIENTE REGISTRADO EN LA OFICINA VIRTUAL        
        TbClienteOficinaVirtual tbClienteOficinaVirtualAux2 = (TbClienteOficinaVirtual) s.getNamedQuery("TbClienteOficinaVirtual.findByNumInscripcionConfirmado").setLong("numInscripcion", numInscripcion).setBoolean("flagConfirmado", true).setMaxResults(1).uniqueResult();
        if(tbClienteOficinaVirtualAux2 == null) throw new ExceptionComercial("SU SUMINISTRO NO TIENE UN CLIENTE CON UNA CUENTA EN LA OFICINA VIRTUAL");
        // VERIFICAMOS AMBOS CASOS
        TbClienteOficinaVirtual tbClienteOficinaVirtual = (TbClienteOficinaVirtual) s.getNamedQuery("TbClienteOficinaVirtual.findByNumDocumentoClienteNumInscripcionConfirmado").setString("idTipoDocumentoT", idTipoDocumento).setString("idCliente", numDocumento).setLong("numInscripcion", numInscripcion).setBoolean("flagConfirmado", true).setMaxResults(1).uniqueResult();
        if(tbClienteOficinaVirtual == null) throw new ExceptionComercial("EL NÚMERO DE DOCUMENTO NO TIENE UNA CUENTA EN LA OFICINA VIRTUAL ASOCIADA A UN SUMINISTRO");                
            
        return tbClienteOficinaVirtual;
    }
                 
    public void verificarSuministroTieneReclamoPendienteRegistradoOficinaVirtual(Session s, Long numInscripcion){        
        System.out.println("verificarSuministroTieneReclamoPendienteRegistradoOficinaVirtual");
        Query qx = s.createSQLQuery("select count(*) from tb_reclamo where num_inscripcion = ? and id_tipo_plataforma_t = ? and flag_reclamo_finalizado = ?").setLong(0, numInscripcion).setInteger(1, Parametro.idTipoPlataformaT_PAGINA_WEB.getInteger()).setBoolean(2, Boolean.FALSE);
        int numReclamosActivosIngresadoOV = Integer.parseInt(qx.uniqueResult().toString());
        if (numReclamosActivosIngresadoOV > 0) throw new ExceptionComercial("YA HA INGRESADO UN RECLAMO POR OFICINA VIRTUAL, DEBE ESPERAR A QUE ESE RECLAMO SEA ATENDIDO PARA PODER REGISTRAR OTRO O PUEDE ACERCARSE A NUESTRAS OFICINAS PARA SOLICITAR UN NUEVO RECLAMO.");
    }
    
    @Override
    public PojoReclamo buscarReclamoParaAutorizarRevertirFinalizacion(Long numReclamo) throws Exception {
        Session s = null;
        TbReclamo tbReclamo = null;
        TbReclamoReversionFinalizacionAutorizada tbReclamoReversionFinalizacionAutorizada = null;
        PojoReclamo reclamo;
        Date fechaSistema = new Fecha().getDate();
        try {
            s = Sesion.getSesionComercial();
            tbReclamo = (TbReclamo) s.get(TbReclamo.class, numReclamo);
            if (tbReclamo == null) {
                throw new ExceptionComercial("RECLAMO NO ENCONTRADO");
            }
            if(!tbReclamo.getFlagReclamoFinalizado()) {
                throw new ExceptionComercial("RECLAMO NO ESTÁ FINALIZADO");
            }
            if(!tbReclamo.getIdTipoFinalizacionReclamoT().equals(Parametro.IdTipoFinalizacionReclamoT_PLAZO_IMPUGNACION_RESOLUCION_VENCIDO.getInt())) {
                Parametro param = Parametro.getTipoFinalizacionReclamo(tbReclamo.getIdTipoFinalizacionReclamoT().toString());
                if(param == null) {
                    throw new ExceptionComercial("TIPO DE FINALIZACIÓN DE RECLAMO NO ENCONTRADO");
                }
                throw new ExceptionComercial("RECLAMO N° " + numReclamo + " FINALIZADO POR TIPO DE FINALIZACIÓN " + param.getDescripcion());
            }
            
            tbReclamoReversionFinalizacionAutorizada = (TbReclamoReversionFinalizacionAutorizada) s.getNamedQuery("TbReclamoReversionFinalizacionAutorizada.findByAutorizacion")
                    .setBoolean("flagAutorizacionUsada", Boolean.FALSE)
                    .setLong("idCorrReclamo", numReclamo)
                    .uniqueResult();
            if (tbReclamoReversionFinalizacionAutorizada != null) {
                    throw new ExceptionComercial("EL RECLAMO N° " + numReclamo + " YA TIENE UNA AUTORIZACIÓN PENDIENTE REGISTRADA EL " + tbReclamoReversionFinalizacionAutorizada.getFechaRegistro());
                }
            
            reclamo = new PojoReclamo();
            TbTipoReclamoProblema tbTipoReclamoProblema = tbReclamo.getTbTipoReclamoProblema();
            reclamo.setIdCorrReclamo(tbReclamo.getIdCorrReclamo());
            reclamo.setFechaReclamo(new Fecha(tbReclamo.getFechaReclamo(), Fecha.DATE_FORMAT_BD_2).getDate());
            Parametro estadoReclamo = Parametro.getEstadoReclamo(tbReclamo.getIdEstadoReclamoT());
            reclamo.setIdEstadoReclamoT(estadoReclamo.getDescripcion());
            reclamo.setNumInscripcion(tbReclamo.getTbSuministro().getNumInscripcion());
            reclamo.setIdTipoSolicitanteReclamo(tbReclamo.getTbSuministro().getNombreTitularSuministro());
            reclamo.setIdTipoReclamoT(tbTipoReclamoProblema.getIdTipoReclamoT() + "-" + tbTipoReclamoProblema.getDescripcion());
        } catch (Exception e) {
            throw e;
        } finally {
            Sesion.cerrarSession(s);
        }
        return reclamo;
    }
    
    @Override
    public void autorizarReversionFinalizacionReclamo(Long numReclamo, String motivo) throws Exception {
        Session s = null;
        try {
            s = Sesion.getSesionComercial();
            TbReclamo tbReclamo = (TbReclamo) s.get(TbReclamo.class, numReclamo);
            if (tbReclamo == null) {
                throw new ExceptionComercial("RECLAMO NO ENCONTRADO");
            }
            if(!tbReclamo.getFlagReclamoFinalizado()) {
                throw new ExceptionComercial("RECLAMO NO ESTÁ FINALIZADO");
            }
            if(!tbReclamo.getIdTipoFinalizacionReclamoT().equals(Parametro.IdTipoFinalizacionReclamoT_PLAZO_IMPUGNACION_RESOLUCION_VENCIDO.getInt())) {
                Parametro param = Parametro.getTipoFinalizacionReclamo(tbReclamo.getIdTipoFinalizacionReclamoT().toString());
                if(param == null) {
                    throw new ExceptionComercial("TIPO DE FINALIZACIÓN DE RECLAMO NO ENCONTRADO");
                }
                throw new ExceptionComercial("RECLAMO N° " + numReclamo + " FINALIZADO POR TIPO DE FINALIZACIÓN " + param.getDescripcion());
            }
            TbReclamoReversionFinalizacionAutorizada tbReclamoReversionFinalizacionAutorizada = new TbReclamoReversionFinalizacionAutorizada();
            Date fechaRegistro = new Fecha().getDate();
            tbReclamoReversionFinalizacionAutorizada.setTbReclamo(new TbReclamo(numReclamo));
            tbReclamoReversionFinalizacionAutorizada.setMotivoReversionFinalizacion(motivo);
            tbReclamoReversionFinalizacionAutorizada.setFechaRegistro(fechaRegistro);
            tbReclamoReversionFinalizacionAutorizada.setDniUsuarioAutorizacion(this.servicioUsuario.getDniUsuario());
            tbReclamoReversionFinalizacionAutorizada.setNombreUsuarioAutorizacion(this.servicioUsuario.getNombreCompleto());
            tbReclamoReversionFinalizacionAutorizada.setFlagAutorizacionUsada(Boolean.FALSE);
            s.save(tbReclamoReversionFinalizacionAutorizada);
            s.flush();
        } catch (Exception e) {
            throw e;
        } finally {
            Sesion.cerrarSession(s);
        }

    }
     
    @Override
    public TableBeanBinding_Reclamo buscarReclamoParaRevertirFinalizacion(Long numReclamo) throws Exception {
        Session s = null;
        TableBeanBinding_Reclamo tableBeanBinding_Reclamo = null;
        try {
            s = Sesion.getSesionComercial();
            TbReclamoReversionFinalizacionAutorizada tbReclamoReversionFinalizacionAutorizada = (TbReclamoReversionFinalizacionAutorizada) s.getNamedQuery("TbReclamoReversionFinalizacionAutorizada.findByAutorizacion")
                    .setBoolean("flagAutorizacionUsada", Boolean.FALSE)
                    .setLong("idCorrReclamo", numReclamo)
                    .uniqueResult();
            if (tbReclamoReversionFinalizacionAutorizada == null) {
                throw new ExceptionComercial("NO EXISTE AUTORIZACIÓN PENDIENTE PARA LA REVERSIÓN DE LA FINALIZACIÓN DEL RECLAMO");
            }
            tableBeanBinding_Reclamo = tbReclamoFacadeLocal.buscarReclamo(s, numReclamo);
            if(tableBeanBinding_Reclamo == null) {
                throw new ExceptionComercial("RECLAMO NO ENCONTRADO");
            }
            if(!tableBeanBinding_Reclamo.getFlag_reclamo_finalizado()) {
                throw new ExceptionComercial("RECLAMO NO ESTÁ FINALIZADO");
            }
            if(!tableBeanBinding_Reclamo.getId_tipo_finalizacion_reclamo_t().equals(Parametro.IdTipoFinalizacionReclamoT_PLAZO_IMPUGNACION_RESOLUCION_VENCIDO.getInt())) {
                throw new ExceptionComercial("RECLAMO N° " + numReclamo + " FINALIZADO POR TIPO DE FINALIZACIÓN " + tableBeanBinding_Reclamo.getDescripcion_tipo_finalizacion_reclamo_t());
            }
        } catch (Exception e) {
            throw e;
        } finally {
            Sesion.cerrarSession(s);
        }
        return tableBeanBinding_Reclamo;
    }
    
    @Override
    public String revertirFinalizacionProcesoReclamo(Long numReclamo) throws Exception {
        String mensajeReversionFinalizacionProcesoReclamo = "";
        TbReclamo tbReclamo = null;
        Session s = null;
        try {
            s = Sesion.getSesionComercial();
            tbReclamo = (TbReclamo) s.get(TbReclamo.class, numReclamo);
            if (tbReclamo == null) {
                throw new ExceptionComercial("RECLAMO NO ENCONTRADO");
            }
            if(!tbReclamo.getFlagReclamoFinalizado()) {
                throw new ExceptionComercial("RECLAMO NO ESTÁ FINALIZADO");
            }
            if(!tbReclamo.getIdTipoFinalizacionReclamoT().equals(Parametro.IdTipoFinalizacionReclamoT_PLAZO_IMPUGNACION_RESOLUCION_VENCIDO.getInt())) {
                Parametro param = Parametro.getTipoFinalizacionReclamo(tbReclamo.getIdTipoFinalizacionReclamoT().toString());
                if(param == null) {
                    throw new ExceptionComercial("TIPO DE FINALIZACIÓN DE RECLAMO NO ENCONTRADO");
                }
                throw new ExceptionComercial("RECLAMO N° " + numReclamo + " FINALIZADO POR TIPO DE FINALIZACIÓN " + param.getDescripcion());
            }
            TbReclamoReversionFinalizacionAutorizada tbReclamoReversionFinalizacionAutorizada = (TbReclamoReversionFinalizacionAutorizada) s.getNamedQuery("TbReclamoReversionFinalizacionAutorizada.findByAutorizacion")
                    .setBoolean("flagAutorizacionUsada", Boolean.FALSE)
                    .setLong("idCorrReclamo", numReclamo).uniqueResult(); //
            if (tbReclamoReversionFinalizacionAutorizada == null) {
                throw new ExceptionComercial("NO EXISTE AUTORIZACIÓN PENDIENTE PARA LA REVERSIÓN DE LA FINALIZACIÓN DEL RECLAMO");
            }
            TbSeguimientoReclamos tbSeguimientoReclamosUltimo = tbReclamoFacadeLocal.buscarUltimoSeguimientoReclamo(s, tbReclamo.getIdCorrReclamo());
            int idAreaActualReclamo = Integer.valueOf(tbSeguimientoReclamosUltimo.getIdAreaSiguienteT());
            
           mensajeReversionFinalizacionProcesoReclamo = s.createSQLQuery("SELECT * FROM f_revertir_finalizacion_reclamo(?)")
                    .setLong(0, numReclamo)
                    .uniqueResult()
                    .toString();
            if(mensajeReversionFinalizacionProcesoReclamo != null) {
                if(!mensajeReversionFinalizacionProcesoReclamo.contains(Constantes.EXITO)) {
                    throw new ExceptionComercial(mensajeReversionFinalizacionProcesoReclamo);
                }
            }
            
            Date fechaRegistro = new Fecha().getDate();
            TbReclamoReversionFinalizacion tbReclamoReversionFinalizacion = new TbReclamoReversionFinalizacion();
            tbReclamoReversionFinalizacion.setTbReclamo(tbReclamo);
            tbReclamoReversionFinalizacion.setMotivoReversionFinalizacion(tbReclamoReversionFinalizacionAutorizada.getMotivoReversionFinalizacion());
            tbReclamoReversionFinalizacion.setDniUsuarioReversionFinalizacion(this.servicioUsuario.getDniUsuario());
            tbReclamoReversionFinalizacion.setFechaRegistro(fechaRegistro);
            tbReclamoReversionFinalizacion.setFechaReclamo(tbReclamo.getFechaReclamo());
            tbReclamoReversionFinalizacion.setIdEstadoReclamoT(tbReclamo.getIdEstadoReclamoT());
            tbReclamoReversionFinalizacion.setIdCorrTipoReclamoProblema(tbReclamo.getTbTipoReclamoProblema().getIdCorrTipoReclamoProblema());
            tbReclamoReversionFinalizacion.setFundamentoReclamo(tbReclamo.getFundamentoReclamo());
            tbReclamoReversionFinalizacion.setNumInscripcion(tbReclamo.getTbSuministro().getNumInscripcion());
            tbReclamoReversionFinalizacion.setIdTipoDocumentoT(tbReclamo.getTbReclamoSolicitante().getIdTipoDocumentoT());
            tbReclamoReversionFinalizacion.setIdCliente(tbReclamo.getTbReclamoSolicitante().getIdCliente());
            tbReclamoReversionFinalizacion.setIdAreaActualT(idAreaActualReclamo + "");
            tbReclamoReversionFinalizacion.setNombreSolicitante(tbReclamo.getTbReclamoSolicitante().getApPaterno() + " " + tbReclamo.getTbReclamoSolicitante().getApMaterno() + " " + tbReclamo.getTbReclamoSolicitante().getNombres());
            s.save(tbReclamoReversionFinalizacion);
            s.flush();
            
            tbReclamoReversionFinalizacionAutorizada.setFechaReversionFinalizacion(new Date());
            tbReclamoReversionFinalizacionAutorizada.setFlagAutorizacionUsada(Boolean.TRUE);
            s.update(tbReclamoReversionFinalizacionAutorizada);
            this.registrarComportamientoComercialRevertirFinalizacionProcesoReclamo(s, tbReclamoReversionFinalizacion);
            s.flush();
        } catch (ExceptionComercial ex) {
            throw ex;
        } catch (Exception e) {
            throw e;
        } finally {
            Sesion.cerrarSession(s);
        }
        return mensajeReversionFinalizacionProcesoReclamo;
    }
    
    private void registrarComportamientoComercialRevertirFinalizacionProcesoReclamo(Session s, TbReclamoReversionFinalizacion tbReclamoReversionFinalizacion) {
        // REGISTRANDO COMPORTAMIENTO COMERCIAL
        if (tbReclamoReversionFinalizacion.getTbReclamo().getTbSuministro() != null) {
            TbComportamientoComercial comportamientoComercial = new TbComportamientoComercial();
            comportamientoComercial.setDescripcion("REVERSIÓN DE FINALIZACIÓN DE RECLAMO N° " + tbReclamoReversionFinalizacion.getTbReclamo().getIdCorrReclamo() +" POR USUARIO " + servicioUsuario.getDniUsuario() + " - " + servicioUsuario.getUsuarioLogueado());
            comportamientoComercial.setFechaProceso(tbReclamoReversionFinalizacion.getFechaRegistro());
            comportamientoComercial.setIdTipoAnexo(Parametro.IdAnexo_REVERSION_FINALIZACION_RECLAMO.getVal());
            comportamientoComercial.setNumAnexo("" + tbReclamoReversionFinalizacion.getTbReclamo().getIdCorrReclamo());
            comportamientoComercial.setTbSuministro(tbReclamoReversionFinalizacion.getTbReclamo().getTbSuministro());
            s.save(comportamientoComercial);
        }
    }
}
