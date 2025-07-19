package servicio;

import cas.delegate.DelegateCAS;
import catastro.delegate.DelegateCatastro;
import comercial.entity.TbCartera;
import comercial.entity.TbCategoria;
import comercial.entity.TbCiclo;
import comercial.entity.TbCicloMedicion;
import comercial.entity.TbDistrito;
import comercial.entity.TbEncuestador;
import comercial.entity.TbGrupo;
import comercial.entity.TbLocalidad;
import comercial.entity.TbMarca;
import comercial.entity.TbMaterialConexion;
import comercial.entity.TbModeloMarca;
import comercial.entity.TbModelosCartasUsuario;
import comercial.entity.TbNotificador;
import comercial.entity.TbObjetoTipo;
import comercial.entity.TbObjetoTipoPK;
import comercial.entity.TbProvincia;
import comercial.entity.TbReclamoMedioProbatorio;
import comercial.entity.TbSectorComercial;
import comercial.entity.TbSupervisorEncuesta;
import comercial.entity.TbTablaTipo;
import comercial.entity.TbTipoObservacion;
import comercial.entity.TbUnidadVerificacionMetrologica;
import comercial.entity.TbUsuarioEcoeficiencia;
import comercial.entity.TbValeGuiaRemision;
import comercial.entity.TbVia;
import comercial.entity.TbZona;
import comercial.entity.TbZonal;
import comercial.helper.Parametro;
import controlmedidores.delegate.GestionDelegate;
import ecoeficiencia.delegate.DelegateEcoeficiencia;
import helper.Utiles_Convert_Entidad_TO;
import helperWeb.NombreTabla;
import java.text.Collator;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Map.Entry;
import java.util.Set;
import mac.delegate.DelegateMAC;
import net.sf.json.JSONSerializer;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import pojo.ConvenioEncargatura;
import pojo.DesagueIndustrial;
import to.TO_ObjetoTipo;

@Service("myServicioListas")
public class ServicioListas {

    private GestionDelegate gd;
    private DelegateCatastro dc;
    private DelegateMAC dm;
    private DelegateCAS dCas;
    private DelegateEcoeficiencia de;
    private final List<TbMarca> listaMarca = new ArrayList(1);
    private final List<TbProvincia> listadoProvincias = new ArrayList(1);
    private final List<TbDistrito> listadoDistritos = new ArrayList(1);
    private final List<TbModeloMarca> listaModelos = new ArrayList(1);
    private final List<TbZona> listaZona = new ArrayList(1);
    private final List<TbVia> listaVia = new ArrayList(1);
    private final List<TbSectorComercial> listaSector = new ArrayList(1);
    private final List<TbGrupo> listaGrupo = new ArrayList(1);
    private final List<TbTablaTipo> listaTablasTipo = new ArrayList(1);
    private final List<TbMaterialConexion> listaMaterialConexion = new ArrayList(1);
    private final List<TbCiclo> listaCiclo = new ArrayList(1);
    private final List<TbCicloMedicion> listaCicloMedicion = new ArrayList(1);
    private final List<TbCategoria> listaCategoria = new ArrayList(1);
    private final List<TbCartera> listaCartera = new ArrayList(1);
    private final List<TbModelosCartasUsuario> listaModelosCartasUsuario = new ArrayList(1);
    private final List<ConvenioEncargatura> listaConvenioEncargatura = new ArrayList(1);
    private final List<DesagueIndustrial> listaDesagueIndustrial = new ArrayList(1);
    private final List<TbZonal> listaZonal = new ArrayList(1);
    private final List<TbValeGuiaRemision> listaValeGuiaRemision = new ArrayList(1);
    private final List<TbTipoObservacion> listaImpedimentosPermanentes = new ArrayList(1);
    private final List<TbTipoObservacion> listaImpedimentosTemporales = new ArrayList(1);
    private final List<TbLocalidad> listaLocalidad = new ArrayList(1);
    private final List<TbReclamoMedioProbatorio> listaReclamoMedioProbatorio = new ArrayList(1);
    private final List<TbNotificador> listaNotificador = new ArrayList(1);
    private final List<TbEncuestador> listaEncuestador = new ArrayList(1);
    private final List<TbSupervisorEncuesta> listaSupervisorEncuesta = new ArrayList(1);
    private final List<TbUnidadVerificacionMetrologica> listaUVM = new ArrayList(1);
    private final List<TbUsuarioEcoeficiencia> listaUsuariosEcoeficiencia = new ArrayList(1);
    private ListaOT listaClaseUnidadUso;
    private ListaOT listaCondicion;
    private ListaOT listaTipoMedidor;
    private ListaOT listaLugar;
    private ListaOT listaSubTipoMedidor;
    private ListaOT listaClase;
    private ListaOT listaProcedencia;
    private ListaOT listaCapacidad;
    private ListaOT listaDiametro;
    private ListaOT listaNormaCaudalContrastacion;
    private ListaOT listaTransmision;
    private ListaOT listaExtremos;
    private ListaOT listaEsfera;
    private ListaOT listaColor;
    private ListaOT listaSentido;
    private ListaOT listaTipoMaterialMedidor;
    private ListaOT listaTipoLectura;
    private ListaOT listaTipMovi;
    private ListaOT listaMotivo;
    private ListaOT listaMotivoHM;
    private ListaOT listaMotivoEnvioMedidorToLaboratorioHM;
    private ListaOT listaResultado;
    private ListaOT listaMapre;
    private ListaOT listaMacro;
    private ListaOT listaTipoAnalisis;
    private ListaOT listaTipoMantenimiento;
    private ListaOT listaMotivoDescarte;
    private ListaOT listaTipoZonas;
    private ListaOT listaEstadoPredio;
    private ListaOT listaSituacionAgua;
    private ListaOT listaTipoVia;
    private ListaOT listaTipoSuministro;
    private ListaOT listaTipoServicio;
    private ListaOT listaTipoDocumento;
    private ListaOT listaTipoDocumentoAdquiriente;
    private ListaOT listaTipoNegocio;
    private ListaOT listaTipoComprobante;
    private ListaOT listaTipoComprobanteServiciosPublicos;
    private ListaOT listaTipoOperacion;
    private ListaOT listaTipoPropiedad;
    private ListaOT listaSituacionPredio;
    private ListaOT listaTipoHuertoJardin;
    private ListaOT listaPosicionMedidor;
    private ListaOT listaTipoLocalizacion;
    private ListaOT listaRespuestaBasica;
    private ListaOT listaSituacionCajaAgua;
    private ListaOT listaEstadoCajaAgua;
    private ListaOT listaTipoMaterialConstruccion;
    private ListaOT listaTipoResponsable;
    private ListaOT listaMaterialConagua;
    private ListaOT listaMarcoTapa;
    private ListaOT listaEstadoCajaDesague;
    private ListaOT listaTipoMaterialPista;
    private ListaOT listaTipoCaja;
    private ListaOT listaTipoAbasteAgua;
    private ListaOT listaDiametroCodesa;
    private ListaOT listaMaterialDesague;
    private ListaOT listaTipoZonaPresionContinuidad;
    private ListaOT listaDiametroConagua;
    private ListaOT listaTipoConstruccion;
    private ListaOT listaTipoPiscina;
    private ListaOT listaTipoReservorio;
    private ListaOT listaTipoColectorDesague;
    private ListaOT listaTipoOrigen;
    private ListaOT listaCaracteConexAgua;
    private ListaOT listaCaracteConexDesague;
    private ListaOT listaTipoAbasteDesague;
    private ListaOT listaMaterialCajaDesague;
    private ListaOT listaMaterialCajaAgua;
    private ListaOT listaUbicacionCajaAgua;
    private ListaOT listaUbicacionCajaDesague;
    private ListaOT listaEntidadesEjecutoras;
    private ListaOT listaOrigenConexionFisica;
    private ListaOT listaDiametrosRedConagua;
    private ListaOT listaDiametrosRedCondesa;
    private ListaOT listaTipoDesecho;
    private ListaOT listaAmbito;
    private ListaOT listaColorRecibo;
    private ListaOT listaTipoConsumo;
    private ListaOT listaMantOperacion;
    private ListaOT listaDocumentosAdjuntos;
    private ListaOT listaOperador;
    private ListaOT listaTipoAreaSolicitud;
    private ListaOT listaClasificacionAccion;
    private ListaOT listaCategoriaAccion;
    private ListaOT listaGrupoAccion;
    private ListaOT listaAreaComercialCAS;
    private ListaOT listaTipoServiceCAS;
    private ListaOT listaTipoMaterialConexion;
    private ListaOT listaTipoTerreno;
    private ListaOT listaTipoEstadoConexionFact;
    private ListaOT listaTipoSolicitante;
    private ListaOT listaEstadoPago;
    private ListaOT listaEstadoAtencion;
    private ListaOT listaTipoCliente;
    private ListaOT listaIGV;
    private ListaOT listaTipoComprobanteRegistral;
    private ListaOT listaTipoComplementoServicio;
    private ListaOT listaTipoHistTipoMov;
    private ListaOT listaAnio;
    private ListaOT listaMes;
    private ListaOT listaDiaSemana;
    private ListaOT listaTipoMedicionMedidor;
    private ListaOT listaTipoRecibo;
    private ListaOT listaUnidadMedida;
    private ListaOT listaLugarContrastacion;
    private ListaOT listaTipoContrastacion;
    private ListaOT listaDuracionContrato;
    private ListaOT listaFormaPago;
    private ListaOT listaTipoConvenio;
    private ListaOT listaTipoSolicitanteConvenio;
    private ListaOT listaTipoSolicitanteReclamo;
    private ListaOT listaClaseReclamo;
    private ListaOT listaTipoReclamo;
    private ListaOT listaClaseProblema;
    private ListaOT listaTipoProblema;
    private ListaOT listaTipoDias;
    private ListaOT listaSubTipoFacturacion;
    private ListaOT listaTipoModalidadProblemaReclamo;
    private ListaOT listaTipoPrioridadProblema;
    private ListaOT listaTipoCartera;
    private ListaOT listaTipoFiliacion;
    private ListaOT listaTipoCalidadSolicitante;
    private ListaOT listaTipoEstadoInspeccionDesagueIndustrial;
    private ListaOT listaConceptoVentaAgua;
    private ListaOT listaMotivoVentaAgua;
    private ListaOT listaTipoPagoVentaAgua;
    private ListaOT listaTipoMedioDespacho;
    private ListaOT listaProcesoJudicial;
    private ListaOT listaTipoFugaCajaMedidor;
    private ListaOT listaEstadoSuministroInspeccion;
    private ListaOT listaTipoAbastecimientoInspeccion;
    private ListaOT listaTipoPersonaPresente;
    private ListaOT listaTipoEstadoInstalacion;
    private ListaOT listaInstalacionInterna;
    private ListaOT listaDocumentosAdjuntosFactibilidad;
    private ListaOT listaTipoVolumenPromedio;
    private ListaOT listaTipoUso;
    private ListaOT listaMotivoTraslado;
    private ListaOT listaTipoEdificacion;
    private ListaOT listaManzanaMunicipal;
    private ListaOT listaEstadoConservacion;
    private ListaOT listaOrigenCosumoFacturacion;
    private ListaOT listaTipoFrecuenciaServicio;
    private ListaOT listaTipoContinuidadServicio;
    private ListaOT listaEstadoReciboColaterales;
    private ListaOT listaEntidadesFinancieras;
    private ListaOT listaMotivoRecupero;
    private ListaOT listaTipoFuente;
    private ListaOT listaTipoAnalisisSisCal;
    private ListaOT listaEstadoCargoSuministro;
    private ListaOT listaEstadoVouchers;
    private ListaOT listaTipoNotificaciones;
    private ListaOT listaTipoConocimientoProblema;
    private ListaOT listaTipoSalaSunass;
    private ListaOT listaTipoEntregaNotificacion;
    private ListaOT listaClaseCategoria;
    private ListaOT listaModoConvenio;
    //nuevo vma
    private ListaOT listaConexionEspecial;//apu
    private ListaOT listaSituacionPredioMac;
    private ListaOT listaServicioSolPred;
    private ListaOT listaEstadoSituacional; 
    private ListaOT listaTipoAccionUND; 
    //	
    private ListaOT listaTipoMotivoImpresionDuplicado;
    private ListaOT listaTipoSolicitudFactibilidad;
    private ListaOT listaMotivoConsumo;
    private ListaOT listaFaseFacturacion;
    private ListaOT listaDocumentoNotificar;
    private ListaOT listaLLavesPasoMedidor;
    private ListaOT listaSeguridadMedidor;
    private ListaOT listaPrescintoSeguridadMedidor;
    private ListaOT listaMaterialesMarcoTapa;
    private ListaOT listaEstadoMarcoTapa;
    private ListaOT listaExistenFugas;
    private ListaOT listaNivelPresion;
    private ListaOT listaMaterialTapaDesague;
    private ListaOT listaEstadoTapaDesague;
    private ListaOT listaGrupoRecaudador;
    private ListaOT listaOperacionFinanciera;
    private ListaOT listaTipoRecaudadorElectronico;
    private ListaOT listaTipoCritica;
    private ListaOT listaTipoTomaMuestra;
    private ListaOT listaTipoMotivoExclusion;
    private ListaOT listaTipoObservacionFichaCatastral;
    private ListaOT listaTipoConclusionConsumoAtipico;
    private ListaOT listaTipoInformeConsumoAtipico;
    private ListaOT listaTipoPrioridadIncidencia;
    private ListaOT listaTipoIncidencia;
    private ListaOT listaTipoUVM;
    private ListaOT listaTipoCertificadoAprobacion;
    private ListaOT listaTipoServicioSunass;
    private ListaOT listaTipoInspeccionConsumoAtipico;
    private ListaOT listaTipoFabricanteMedidor;
    private ListaOT listaTipoAlcanceMedidor;
    private ListaOT listaTipoSensibilidadMedidor;
    private ListaOT listaTipoMotivoCargaTrabajo;
    private ListaOT listaEstadoAfiliacionVisanet;
    private ListaOT listaTipoComprobantePagarWEB;
    private ListaOT listaTipoEstadoAfiliacion;
    private ListaOT listaTipoDocumentosAdjuntos;
    private ListaOT listaTipoEstadoArticuloSunass;
    private ListaOT listaObjetoTipo;
    private ListaOT listaEstadoUsuariosPotencialesUND;
    private ListaOT listaTipoConductoAlcantarillado;
    private ListaOT listaEstadoPuntoMuestraVma;
    private ListaOT listaTipoPersonal;
    private ListaOT listaTipoLog;
    private ListaOT listaTipoDocumentoSustento;
    private ListaOT listaTipoDocumentoOrigen;
    private ListaOT listaEstadoVisita;
    private ListaOT listaTipoBienServicio;
    private ListaOT listaTipoUnidadMedidaMetaFisica;
    private ListaOT listaTipoSaldo;
    private ListaOT listaTipoActividadNoDomestica;
    private ListaOT listaTipoAsuntoNotificacionRespuestaSunass;
    private ListaOT listaAccionSugeridaRealizar;
    private ListaOT listaRespuestaSuministroTieneAgua;
    private ListaOT listaTipoSolicitanteReciboDigital;
    private ListaOT listaTipoDocumentoReciboDigital;
    private ListaOT listaTipoTrabajo;
    private ListaOT listaTipoVehiculo;
    private ListaOT listaTipoVerificacionMedidor;
    private ListaOT listaTipoSolicitanteVerificacionMedidor;
    private Map<String, ListaOT> listasOT;
    private static Logger verlog = LoggerFactory.getLogger(ServicioListas.class);
    private Comparator<TbObjetoTipo> comparadorIntIdOT;
    private Comparator<TbObjetoTipo> comparadorStringIdOT;
    private Comparator<TbObjetoTipo> comparadorStringDescOT;

    public ServicioListas() {
        listasOT = new HashMap<String, ListaOT>();
        comparadorIntIdOT = new Comparator<TbObjetoTipo>() {
            @Override
            public int compare(TbObjetoTipo c1, TbObjetoTipo c2) {
                String id1 = c1.getTbObjetoTipoPK().getIdObjetoTipo().trim();
                String id2 = c2.getTbObjetoTipoPK().getIdObjetoTipo().trim();
                return Integer.valueOf(id1).compareTo(Integer.valueOf(id2));
            }
        };
        comparadorStringIdOT = new Comparator<TbObjetoTipo>() {
            @Override
            public int compare(TbObjetoTipo c1, TbObjetoTipo c2) {
                return Collator.getInstance().compare(c1.getTbObjetoTipoPK().getIdObjetoTipo().trim(), c2.getTbObjetoTipoPK().getIdObjetoTipo().trim());
            }
        };

        comparadorStringDescOT = new Comparator<TbObjetoTipo>() {
            @Override
            public int compare(TbObjetoTipo c1, TbObjetoTipo c2) {
                return Collator.getInstance().compare(c1.getDescripcion().trim(), c2.getDescripcion().trim());
            }
        };

        listaCategoriaAccion = registrarListaOT(NombreTabla.tipo_categoria_accion, null);
        listaAreaComercialCAS = registrarListaOT(NombreTabla.tipo_area_comercial_cas, null);
        listaTipoServiceCAS = registrarListaOT(NombreTabla.tipo_service_cas, null);
        listaGrupoAccion = registrarListaOT(NombreTabla.tipo_grupo_accion, null);
        listaEstadoPredio = registrarListaOT(NombreTabla.estado_predio, null);
        listaSituacionAgua = registrarListaOT(NombreTabla.situacion_conagua, null);
        listaTipoVia = registrarListaOT(NombreTabla.tipo_via, comparadorIntIdOT);
        listaTipoSuministro = registrarListaOT(NombreTabla.tipo_suministro, null);
        listaTipoMotivoCargaTrabajo = registrarListaOT(NombreTabla.tipo_motivo_carga_trabajo, null);
        listaTipoMaterialConexion = registrarListaOT(NombreTabla.tipo_material, comparadorIntIdOT);
        listaTipoTerreno = registrarListaOT(NombreTabla.tipo_terreno, comparadorIntIdOT);
        listaTipoEstadoConexionFact = registrarListaOT(NombreTabla.tipo_estado_fact, comparadorIntIdOT);
        listaOperador = registrarListaOT(NombreTabla.operador, comparadorIntIdOT);
        listaCondicion = registrarListaOT(NombreTabla.condicion, comparadorIntIdOT);
        listaTipoMedidor = registrarListaOT(NombreTabla.tipoMedidor, comparadorIntIdOT);
        listaLugar = registrarListaOT(NombreTabla.lugar_fab, comparadorIntIdOT);
        listaSubTipoMedidor = registrarListaOT(NombreTabla.subTipo, comparadorIntIdOT);
        listaClase = registrarListaOT(NombreTabla.clase, comparadorIntIdOT);
        listaProcedencia = registrarListaOT(NombreTabla.procedencia, comparadorIntIdOT);
        listaDiametro = registrarListaOT(NombreTabla.diametro_nominal, comparadorIntIdOT);
        listaLLavesPasoMedidor = registrarListaOT(NombreTabla.llavesDePaso, comparadorIntIdOT);
        listaSeguridadMedidor = registrarListaOT(NombreTabla.seguridadMedidor, comparadorIntIdOT);
        listaPrescintoSeguridadMedidor = registrarListaOT(NombreTabla.prescintoSeguridadMedidor, comparadorIntIdOT);
        listaNormaCaudalContrastacion = registrarListaOT(NombreTabla.norma_caudal_contrastacion, comparadorIntIdOT);
        listaTransmision = registrarListaOT(NombreTabla.tipoTransmision, comparadorIntIdOT);
        listaExtremos = registrarListaOT(NombreTabla.extremosG, comparadorIntIdOT);

        listaEsfera = registrarListaOT(NombreTabla.tipoEsfera, comparadorIntIdOT);
        listaColor = registrarListaOT(NombreTabla.color, comparadorIntIdOT);
        listaSentido = registrarListaOT(NombreTabla.sentidoFlujo, comparadorIntIdOT);
        listaTipoMaterialMedidor = registrarListaOT(NombreTabla.material, comparadorIntIdOT);
        listaTipoLectura = registrarListaOT(NombreTabla.tipoLectura, comparadorIntIdOT);
        listaTipMovi = registrarListaOT(NombreTabla.mov_tipo, comparadorIntIdOT);
        listaMotivo = registrarListaOT(NombreTabla.mov_motivo, comparadorIntIdOT);
        listaMotivoHM = registrarListaOT(NombreTabla.hist_motivo, comparadorIntIdOT);
        listaMotivoEnvioMedidorToLaboratorioHM = registrarListaOT(NombreTabla.motivo_envio_med_labo, comparadorIntIdOT);
        listaResultado = registrarListaOT(NombreTabla.cont_resultado, comparadorIntIdOT);
        listaMapre = registrarListaOT(NombreTabla.cont_mapre, comparadorIntIdOT);
        listaMacro = registrarListaOT(NombreTabla.cont_macro, comparadorIntIdOT);
        listaTipoMantenimiento = registrarListaOT(NombreTabla.mantto_tipo, comparadorIntIdOT);
        listaTipoAnalisis = registrarListaOT(NombreTabla.tipo_analisis, comparadorIntIdOT);
        listaMotivoDescarte = registrarListaOT(NombreTabla.descartado_motivo, comparadorIntIdOT);
        listaTipoAreaSolicitud = registrarListaOT(NombreTabla.tipo_area_solicitud, comparadorIntIdOT);
        listaTipoServicio = registrarListaOT(NombreTabla.tipo_servicio, comparadorIntIdOT);
        listaTipoDocumento = registrarListaOT(NombreTabla.tipo_documento, comparadorIntIdOT);
        listaTipoDocumentoAdquiriente = registrarListaOT(NombreTabla.tipo_documento_adquiriente, comparadorIntIdOT);
        listaTipoNegocio = registrarListaOT(NombreTabla.tipo_negocio, comparadorIntIdOT);
        listaTipoComprobante = registrarListaOT(NombreTabla.tipo_comprobante, comparadorIntIdOT);
        listaTipoComprobanteServiciosPublicos = registrarListaOT(NombreTabla.tipo_comprobante_servicios_publicos, comparadorIntIdOT);
        listaTipoOperacion = registrarListaOT(NombreTabla.tipo_operacion, comparadorIntIdOT);
        listaTipoPropiedad = registrarListaOT(NombreTabla.tipo_propiedad, comparadorIntIdOT);
        listaSituacionPredio = registrarListaOT(NombreTabla.situacion_predio, comparadorIntIdOT);
        listaTipoHuertoJardin = registrarListaOT(NombreTabla.tipo_huerto_jardin, comparadorIntIdOT);
        listaPosicionMedidor = registrarListaOT(NombreTabla.posicion_medidor, comparadorIntIdOT);
        listaTipoLocalizacion = registrarListaOT(NombreTabla.localizacion_interno_externo, comparadorIntIdOT);
        listaRespuestaBasica = registrarListaOT(NombreTabla.respuesta_basica_si_no, comparadorIntIdOT);
        listaSituacionCajaAgua = registrarListaOT(NombreTabla.situacion_caja_agua, comparadorIntIdOT);
        listaEstadoCajaAgua = registrarListaOT(NombreTabla.estado_caja_agua, comparadorIntIdOT);
        listaTipoMaterialPista = registrarListaOT(NombreTabla.material_pista, comparadorIntIdOT);
        listaTipoMaterialConstruccion = registrarListaOT(NombreTabla.tipo_material_construccion, comparadorIntIdOT);
        listaTipoResponsable = registrarListaOT(NombreTabla.tipo_responsable, comparadorIntIdOT);
        //nuevo vma
        listaConexionEspecial = registrarListaOT(NombreTabla.conexion_especial, comparadorIntIdOT);//papu
        listaSituacionPredioMac = registrarListaOT(NombreTabla.situacion_predio_mac, comparadorIntIdOT);
        listaServicioSolPred = registrarListaOT(NombreTabla.servicio_sol_predio, comparadorIntIdOT);
        listaEstadoSituacional = registrarListaOT(NombreTabla.estado_situacional, comparadorIntIdOT);//papu
        listaTipoAccionUND = registrarListaOT(NombreTabla.idTipoAccionVMA, comparadorIntIdOT);//papu
        listaMaterialConagua = registrarListaOT(NombreTabla.material_conagua, comparadorIntIdOT);
        listaMarcoTapa = registrarListaOT(NombreTabla.marco_tapa, comparadorIntIdOT);
        listaEstadoCajaDesague = registrarListaOT(NombreTabla.estado_caja_desague, comparadorIntIdOT);
        listaTipoCaja = registrarListaOT(NombreTabla.tipo_caja, comparadorIntIdOT);
        listaTipoAbasteAgua = registrarListaOT(NombreTabla.tipo_abastecimiento_agua, comparadorIntIdOT);
        listaDiametroCodesa = registrarListaOT(NombreTabla.diametro_codesa, comparadorIntIdOT);
        listaMaterialDesague = registrarListaOT(NombreTabla.material_desague, comparadorIntIdOT);
        listaDiametroConagua = registrarListaOT(NombreTabla.diametro_conagua, comparadorIntIdOT);
        listaTipoConstruccion = registrarListaOT(NombreTabla.tipo_construccion, comparadorIntIdOT);
        listaTipoPiscina = registrarListaOT(NombreTabla.tipo_piscina, comparadorIntIdOT);
        listaTipoReservorio = registrarListaOT(NombreTabla.tipo_reservorio, comparadorIntIdOT);
        listaTipoColectorDesague = registrarListaOT(NombreTabla.tipo_colector_desague, comparadorIntIdOT);
        listaTipoOrigen = registrarListaOT(NombreTabla.tipo_origen, comparadorIntIdOT);
        listaCaracteConexAgua = registrarListaOT(NombreTabla.caracteristica_conexion_agua, comparadorIntIdOT);
        listaCaracteConexDesague = registrarListaOT(NombreTabla.caracteristica_conexion_desague, comparadorIntIdOT);
        listaTipoAbasteDesague = registrarListaOT(NombreTabla.tipo_abastecimiento_desague, comparadorIntIdOT);
        listaMaterialCajaDesague = registrarListaOT(NombreTabla.material_caja_desa, comparadorIntIdOT);
        listaMaterialCajaAgua = registrarListaOT(NombreTabla.material_caja_agua, comparadorIntIdOT);
        listaUbicacionCajaAgua = registrarListaOT(NombreTabla.ubicacion_caja_conagua, comparadorIntIdOT);
        listaUbicacionCajaDesague = registrarListaOT(NombreTabla.ubicacion_caja_condesa, comparadorIntIdOT);
        listaEntidadesEjecutoras = registrarListaOT(NombreTabla.entidad_ejecutora, comparadorIntIdOT);
        listaOrigenConexionFisica = registrarListaOT(NombreTabla.origen_conexion_fisica, comparadorIntIdOT);
        listaMaterialesMarcoTapa = registrarListaOT(NombreTabla.materiales_marco_tapa, comparadorIntIdOT);
        listaEstadoMarcoTapa = registrarListaOT(NombreTabla.estado_marco_tapa, comparadorIntIdOT);
        listaExistenFugas = registrarListaOT(NombreTabla.existen_fugas, comparadorIntIdOT);
        listaNivelPresion = registrarListaOT(NombreTabla.nivel_presion, comparadorIntIdOT);
        listaMaterialTapaDesague = registrarListaOT(NombreTabla.material_tapa_desague, comparadorIntIdOT);
        listaEstadoTapaDesague = registrarListaOT(NombreTabla.estado_tapa_desague, comparadorIntIdOT);

        listaDiametrosRedConagua = registrarListaOT(NombreTabla.diametro_red_conagua, comparadorIntIdOT);
        listaDiametrosRedCondesa = registrarListaOT(NombreTabla.diametro_red_condesa, comparadorIntIdOT);
        listaTipoDesecho = registrarListaOT(NombreTabla.tipo_desecho, comparadorIntIdOT);
        listaAmbito = registrarListaOT(NombreTabla.ambito_facturacion, comparadorIntIdOT);
        listaColorRecibo = registrarListaOT(NombreTabla.tipo_color_recibo, comparadorIntIdOT);
        listaTipoConsumo = registrarListaOT(NombreTabla.tipo_consumo_facturacion, comparadorIntIdOT);
        listaMantOperacion = registrarListaOT(NombreTabla.tipo_operacion_mant, comparadorIntIdOT);
        
        listaDocumentosAdjuntos = registrarListaOT(NombreTabla.tipo_documento_adjunto, comparadorIntIdOT);
        listaEstadoPago = registrarListaOT(NombreTabla.estado_pago, comparadorIntIdOT);
        listaEstadoAtencion = registrarListaOT(NombreTabla.estado_atencion, comparadorIntIdOT);
        listaTipoSolicitante = registrarListaOT(NombreTabla.tipo_solicitante, comparadorIntIdOT);
        listaTipoCliente = registrarListaOT(NombreTabla.tipo_cliente, comparadorIntIdOT);
        listaTipoComplementoServicio = registrarListaOT(NombreTabla.tipo_complemento_servicio, comparadorIntIdOT);
        listaTipoComprobanteRegistral = registrarListaOT(NombreTabla.tipo_comprobante_registral, comparadorIntIdOT);
        listaClaseUnidadUso = registrarListaOT(NombreTabla.tipo_clase_unidad_uso, comparadorIntIdOT);
        listaAnio = registrarListaOT(NombreTabla.tipo_anio, comparadorIntIdOT);
        listaDiaSemana = registrarListaOT(NombreTabla.tipo_dia_semana, comparadorIntIdOT);
        listaTipoMedicionMedidor = registrarListaOT(NombreTabla.tipo_medicion_medidor, comparadorIntIdOT);
        listaTipoRecibo = registrarListaOT(NombreTabla.tipo_recibo, comparadorIntIdOT);
        listaMes = registrarListaOT(NombreTabla.tipo_mes, comparadorIntIdOT);
        listaDuracionContrato = registrarListaOT(NombreTabla.duracion_contrato, comparadorIntIdOT);
        listaFormaPago = registrarListaOT(NombreTabla.forma_pago, comparadorIntIdOT);
        listaTipoConvenio = registrarListaOT(NombreTabla.tipoConvenio, comparadorIntIdOT);
        listaTipoSolicitanteConvenio = registrarListaOT(NombreTabla.tipoSolicitanteConvenio, comparadorIntIdOT);
        listaTipoSolicitanteReclamo = registrarListaOT(NombreTabla.tipoSolicitanteReclamo, comparadorIntIdOT);
        listaTipoFiliacion = registrarListaOT(NombreTabla.tipo_filiacion, comparadorIntIdOT);
        listaTipoCalidadSolicitante = registrarListaOT(NombreTabla.tipo_calidad, comparadorIntIdOT);
        listaTipoEstadoInspeccionDesagueIndustrial = registrarListaOT(NombreTabla.tipo_inspeccion_desague_industrial, comparadorIntIdOT);
        listaConceptoVentaAgua = registrarListaOT(NombreTabla.tipo_concepto_venta_agua, comparadorIntIdOT);
        listaMotivoVentaAgua = registrarListaOT(NombreTabla.motivo_venta_agua, comparadorIntIdOT);
        listaTipoPagoVentaAgua = registrarListaOT(NombreTabla.tipo_pago_venta_agua, comparadorIntIdOT);
        listaTipoMedioDespacho = registrarListaOT(NombreTabla.tipo_medio_despacho, comparadorIntIdOT);

        listaClaseReclamo = registrarListaOT(NombreTabla.claseReclamo, comparadorIntIdOT);
        listaTipoReclamo = registrarListaOT(NombreTabla.tipoReclamo, comparadorIntIdOT);
        listaClaseProblema = registrarListaOT(NombreTabla.claseProblema, comparadorIntIdOT);
        listaTipoProblema = registrarListaOT(NombreTabla.tipoProblema, comparadorIntIdOT);
        listaTipoDias = registrarListaOT(NombreTabla.tipoDias, comparadorIntIdOT);
        listaSubTipoFacturacion = registrarListaOT(NombreTabla.subTipoFactutacin, comparadorIntIdOT);
        listaTipoModalidadProblemaReclamo = registrarListaOT(NombreTabla.tipo_modalidad_problema_reclamo, comparadorIntIdOT);
        listaTipoPrioridadProblema = registrarListaOT(NombreTabla.tipo_prioridad_atencion_problema, comparadorIntIdOT);
        listaTipoCartera = registrarListaOT(NombreTabla.tipo_cartera, comparadorIntIdOT);

        listaTipoFugaCajaMedidor = registrarListaOT(NombreTabla.tipoFugaCajaMedidor, comparadorIntIdOT);
        listaEstadoSuministroInspeccion = registrarListaOT(NombreTabla.estadoSuministroInspeccion, comparadorIntIdOT);
        listaTipoAbastecimientoInspeccion = registrarListaOT(NombreTabla.tipoAbastecimientoInspeccion, comparadorIntIdOT);
        listaTipoPersonaPresente = registrarListaOT(NombreTabla.personaPresenteTipo, comparadorIntIdOT);
        listaTipoEstadoInstalacion = registrarListaOT(NombreTabla.tipoEstadoInstalacion, comparadorIntIdOT);
        listaInstalacionInterna = registrarListaOT(NombreTabla.tipoInstalacion, comparadorIntIdOT);
        listaDocumentosAdjuntosFactibilidad = registrarListaOT(NombreTabla.documentoAdjuntoFactibilidad, comparadorIntIdOT);
        listaTipoVolumenPromedio = registrarListaOT(NombreTabla.tipo_volumen_promedio, comparadorIntIdOT);
        listaTipoUso = registrarListaOT(NombreTabla.tipo_uso, comparadorIntIdOT);
        listaMotivoTraslado = registrarListaOT(NombreTabla.motivo_traslado_agua, comparadorIntIdOT);
        listaTipoEdificacion = registrarListaOT(NombreTabla.tipo_edificacion, comparadorIntIdOT);
        listaManzanaMunicipal = registrarListaOT(NombreTabla.manzana_municipal, comparadorIntIdOT);
        listaTipoFrecuenciaServicio = registrarListaOT(NombreTabla.tipo_frecuencia_servicio, comparadorIntIdOT);
        listaTipoContinuidadServicio = registrarListaOT(NombreTabla.tipo_continuidad_servicio, comparadorIntIdOT);
        listaEstadoReciboColaterales = registrarListaOT(NombreTabla.estado_recibo_colaterales, comparadorIntIdOT);
        listaEntidadesFinancieras = registrarListaOT(NombreTabla.entidades_financieras, comparadorIntIdOT);
        listaMotivoRecupero = registrarListaOT(NombreTabla.motivo_recupero, comparadorIntIdOT);
        listaTipoFuente = registrarListaOT(NombreTabla.tipo_fuente_siccal, comparadorIntIdOT);
        listaTipoAnalisisSisCal = registrarListaOT(NombreTabla.tipo_analisis_siccal, comparadorIntIdOT);
        listaEstadoCargoSuministro = registrarListaOT(NombreTabla.estadoCargoSuministro, comparadorIntIdOT);
        listaEstadoVouchers = registrarListaOT(NombreTabla.estadoVouchers, comparadorIntIdOT);
        listaTipoNotificaciones = registrarListaOT(NombreTabla.tipoNotificacion, comparadorIntIdOT);
        listaTipoConocimientoProblema = registrarListaOT(NombreTabla.tipoConocimientoProblema, comparadorIntIdOT);
        listaTipoSalaSunass = registrarListaOT(NombreTabla.tipoSalaSunass, comparadorIntIdOT);
        listaTipoEntregaNotificacion = registrarListaOT(NombreTabla.tipoEntregaNotificacion, comparadorIntIdOT);
        listaClaseCategoria = registrarListaOT(NombreTabla.claseCategoria, comparadorIntIdOT);
        listaModoConvenio = registrarListaOT(NombreTabla.modoConvenio, comparadorIntIdOT);
        listaTipoMotivoImpresionDuplicado = registrarListaOT(NombreTabla.tipoMotivoImpresion, comparadorIntIdOT);
        listaTipoSolicitudFactibilidad = registrarListaOT(NombreTabla.tipoSolicitudFactibilidad, comparadorIntIdOT);
        listaMotivoConsumo = registrarListaOT(NombreTabla.motivoConsumo, comparadorIntIdOT);
        listaFaseFacturacion = registrarListaOT(NombreTabla.faseFacturacion, comparadorIntIdOT);
        listaDocumentoNotificar = registrarListaOT(NombreTabla.documentoNotificar, comparadorIntIdOT);
        listaGrupoRecaudador = registrarListaOT(NombreTabla.grupoRecaudador, comparadorIntIdOT);
        listaOperacionFinanciera = registrarListaOT(NombreTabla.operacionFinanciera, comparadorIntIdOT);
        listaTipoRecaudadorElectronico = registrarListaOT(NombreTabla.tipoRecaudadorElectronico, comparadorIntIdOT);
        listaTipoCritica = registrarListaOT(NombreTabla.tipoCritica, comparadorIntIdOT);
        listaTipoTomaMuestra = registrarListaOT(NombreTabla.tipo_toma_muestra, comparadorIntIdOT);
        listaTipoMotivoExclusion = registrarListaOT(NombreTabla.tipo_motivo_exclusion, comparadorIntIdOT);
        listaTipoObservacionFichaCatastral = registrarListaOT(NombreTabla.tipoObservacionFichaCatastral, comparadorIntIdOT);
        listaTipoConclusionConsumoAtipico = registrarListaOT(NombreTabla.tipoConclusionConsumoAtipico, comparadorIntIdOT);
        listaTipoInformeConsumoAtipico = registrarListaOT(NombreTabla.tipoInformeConsumoAtipico, comparadorIntIdOT);
        listaTipoPrioridadIncidencia = registrarListaOT(NombreTabla.tipo_prioridad_atencion_incidencia, comparadorIntIdOT);
        listaTipoIncidencia = registrarListaOT(NombreTabla.tipoIncidencia, comparadorIntIdOT);
        listaTipoUVM = registrarListaOT(NombreTabla.tipoUVM, comparadorIntIdOT);
        listaTipoCertificadoAprobacion = registrarListaOT(NombreTabla.tipoCertificadoAprobacion, comparadorIntIdOT);
        listaTipoServicioSunass = registrarListaOT(NombreTabla.tipoServicioSUNASS, comparadorIntIdOT);
        listaTipoInspeccionConsumoAtipico = registrarListaOT(NombreTabla.tipoInspeccionConsumoAtipico, comparadorIntIdOT);
        listaTipoFabricanteMedidor = registrarListaOT(NombreTabla.tipoFabricanteMedidor, comparadorIntIdOT);
        listaTipoAlcanceMedidor = registrarListaOT(NombreTabla.tipoAlcanceMedidor, comparadorIntIdOT);
        listaTipoSensibilidadMedidor = registrarListaOT(NombreTabla.tipoSensibilidadMedidor, comparadorIntIdOT);
        listaEstadoAfiliacionVisanet = registrarListaOT(NombreTabla.estado_afiliacion_visanet, comparadorIntIdOT);
        listaTipoComprobantePagarWEB = registrarListaOT(NombreTabla.tipoComprobantePagarWEB, comparadorIntIdOT);
        listaTipoEstadoAfiliacion = registrarListaOT(NombreTabla.tipoEstadoAfiliacion, comparadorIntIdOT);
        listaTipoDocumentosAdjuntos = registrarListaOT(NombreTabla.tipoDocumentosAdjuntos, comparadorIntIdOT);
        listaTipoEstadoArticuloSunass = registrarListaOT(NombreTabla.tipoEstadoArticuloSunass, comparadorIntIdOT);
        listaObjetoTipo = registrarListaOT();
        listaTipoZonaPresionContinuidad = registrarListaOT(NombreTabla.tipo_zona_presion_continuidad, comparadorIntIdOT);
        listaEstadoUsuariosPotencialesUND = registrarListaOT(NombreTabla.idEstadoUsuaPotencial, comparadorIntIdOT);
        listaEstadoPuntoMuestraVma = registrarListaOT(NombreTabla.idEstadoPuntoMuestraVMA, comparadorIntIdOT);
        listaTipoConductoAlcantarillado = registrarListaOT(NombreTabla.tipoConductoAlcantarillado, comparadorIntIdOT);
        listaTipoPersonal = registrarListaOT(NombreTabla.tipoPersonal, comparadorIntIdOT);
        listaTipoLog = registrarListaOT(NombreTabla.tipoLog, comparadorIntIdOT);
        listaTipoDocumentoSustento = registrarListaOT(NombreTabla.tipoDocumentoSustento, comparadorIntIdOT);
        listaTipoDocumentoOrigen = registrarListaOT(NombreTabla.tipoDocumentoOrigen, comparadorIntIdOT);
        listaEstadoVisita = registrarListaOT(NombreTabla.estadoVisita, comparadorIntIdOT);
        listaTipoBienServicio = registrarListaOT(NombreTabla.tipoBienServicio, comparadorIntIdOT);
        listaTipoUnidadMedidaMetaFisica = registrarListaOT(NombreTabla.tipoUnidadMedidaMetaFisica, comparadorIntIdOT);
        listaTipoSaldo = registrarListaOT(NombreTabla.tipoSaldo, comparadorIntIdOT);
        listaTipoActividadNoDomestica = registrarListaOT(NombreTabla.tipoActividadNoDomestica, comparadorIntIdOT);
        listaTipoAsuntoNotificacionRespuestaSunass = registrarListaOT(NombreTabla.tipoAsuntoNotificacionRespuestaSunass, comparadorIntIdOT);
        listaAccionSugeridaRealizar = registrarListaOT(NombreTabla.tipoAccionSugeridaRealizar, comparadorIntIdOT);
        listaRespuestaSuministroTieneAgua = registrarListaOT(NombreTabla.tipoRespuestaSuministroTieneAgua, comparadorIntIdOT);
        listaTipoSolicitanteReciboDigital = registrarListaOT(NombreTabla.tipoSolicitanteReciboDigital, comparadorIntIdOT);
        listaTipoDocumentoReciboDigital = registrarListaOT(NombreTabla.tipoDocumentoReciboDigital, comparadorIntIdOT);
        listaTipoVerificacionMedidor = registrarListaOT(NombreTabla.tipoVerificacionMedidor, comparadorIntIdOT);
        listaTipoSolicitanteVerificacionMedidor = registrarListaOT(NombreTabla.tipoSolicitanteVerificacionMedidor, comparadorIntIdOT);
        listaTipoHistTipoMov = registrarListaOT(NombreTabla.hist_tipo_mov, comparadorStringIdOT);
        listaCapacidad = registrarListaOT(NombreTabla.capacidad, comparadorStringIdOT);
        listaTipoZonas = registrarListaOT(NombreTabla.tipo_zona, comparadorIntIdOT);
        listaClasificacionAccion = registrarListaOT(NombreTabla.tipo_clasificacion_accion, comparadorStringIdOT);
        listaUnidadMedida = registrarListaOT(NombreTabla.unidad_medida, comparadorStringIdOT);
        listaLugarContrastacion = registrarListaOT(NombreTabla.lugar_contrastacion, comparadorStringIdOT);
        listaTipoContrastacion = registrarListaOT(NombreTabla.tipo_contrastacion, comparadorStringIdOT);
        listaProcesoJudicial = registrarListaOT(NombreTabla.proceso_judicial, comparadorStringIdOT);
        listaEstadoConservacion = registrarListaOT(NombreTabla.estado_conservacion, comparadorIntIdOT);
        listaOrigenCosumoFacturacion = registrarListaOT(NombreTabla.tipo_origen_consumo_facturacion, comparadorIntIdOT);
        listaTipoTrabajo = registrarListaOT(NombreTabla.tipoTrabajo, comparadorIntIdOT);
        listaTipoVehiculo = registrarListaOT(NombreTabla.tipoVehiculo, comparadorIntIdOT);
    }

    private ListaOT registrarListaOT(NombreTabla idTabla, Comparator<TbObjetoTipo> comparator) {
        ListaOT lista = new ListaOT(idTabla.getId(), comparator);
        listasOT.put(lista.getIdTabla(), lista);
        return lista;
    }

    private ListaOT registrarListaOT() {
        ListaOT lista = new ListaOT();
        return lista;
    }

    public synchronized void cargarListaOT(String idTabla) throws RuntimeException {
        ListaOT lista = listasOT.get(idTabla);
        if (lista != null) {
            try {
                lista.cargarLista();
            } catch (Exception ex) {
                throw new RuntimeException("NO SE HA PODIDO ACTUALIZAR LISTA TIPO " + idTabla);
            }
        } else {
            throw new RuntimeException("NO SE ENCONTRO LISTA TIPO " + idTabla);
        }
    }

    public List<TbObjetoTipo> obtenerListaOT(String idTabla) throws RuntimeException {
        ListaOT lista = listasOT.get(idTabla);
        List<TbObjetoTipo> listaOT = null;
        if (lista != null) {
            try {
                lista.cargarLista();//SE CARGA DE NUEVO PORQUE CUANDO SE AGREGA UN OBJETO TIPO POR BD NO SE ACTUALIZA CON F4, SOLO CUANDO ADD POR SISGECO
                listaOT = lista.getLista();
                return listaOT;
            } catch (Exception ex) {
                throw new RuntimeException("NO SE HA PODIDO ACTUALIZAR LISTA TIPO " + idTabla);
            }
        } else {
            throw new RuntimeException("NO SE ENCONTRO LISTA TIPO" + idTabla);
        }
    }

    public void setGd(GestionDelegate gd) {
        this.gd = gd;
    }

    public GestionDelegate getGd() {
        return gd;
    }

    public DelegateCatastro getDc() {
        return dc;
    }

    public void setDc(DelegateCatastro dc) {
        this.dc = dc;
    }

    public DelegateMAC getDm() {
        return dm;
    }

    public void setDm(DelegateMAC dm) {
        this.dm = dm;
    }

    public void setdCas(DelegateCAS dCas) {
        this.dCas = dCas;
    }

    public DelegateEcoeficiencia getDe() {
        return de;
    }

    public void setDe(DelegateEcoeficiencia de) {
        this.de = de;
    }

    public void cargaListasGlobales() throws Exception {
        cargaListaMarca();
        cargaListaTablasTipo();
        cargaListadoProvincias();
        cargaListadoDistritos();
        cargaListaModelos();
        cargaListaCategoria();
        cargaListaZona();
        cargaListaVia();
        cargaListaGrupo();
        cargaListaSectComercial();
        cargaListaCiclo();
        cargaListaCicloMedicion();
        cargaListaMaterialConexion();
        cargaListaCartera();
        cargaListaModelosCartasUsuario();
        cargaListaConvenioEncargatura();
        cargaListaDesagueIndustrial();
        cargaListaZonal();
        cargaListaImpedimentosPermanentes();
        cargaListaImpedimentosTemporales();
        cargaListaLocalidad();
        cargaListaReclamoMedioProbatorio();
        cargaListaNotificador();
        cargaListaEncuestador();
        cargaListaTiposUVM();
        //cargaListaValeGuiaRemision();
        Set<Entry<String, ListaOT>> entrySet = listasOT.entrySet();
        for (Entry<String, ListaOT> entry : entrySet) {
            //System.out.println("CARGANDO " + entry.getKey());
            ListaOT lista = entry.getValue();
            lista.cargarLista();
        }
    }

    public void cargaListaGrupo() throws Exception {
        synchronized (this.listaGrupo) {
            this.listaGrupo.clear();
            this.listaGrupo.addAll(gd.buscarGruposAll());
            java.util.Collections.sort(this.listaGrupo, new Comparator<TbGrupo>() {
                @Override
                public int compare(TbGrupo z1, TbGrupo z2) {
                    return z1.getNumGrupo() - z2.getNumGrupo();
                }
            });
        }
    }

    public void cargaListaCategoria() throws Exception {
        synchronized (this.listaCategoria) {
            this.listaCategoria.clear();
            this.listaCategoria.addAll(gd.buscarCategoria());
            java.util.Collections.sort(this.listaCategoria, new Comparator<TbCategoria>() {
                @Override
                public int compare(TbCategoria z1, TbCategoria z2) {
                    return (int) (z1.getIdCorrCategoria() - z2.getIdCorrCategoria());
                }
            });
        }
    }

    public void cargaListaConvenioEncargatura() throws Exception {
        synchronized (this.listaConvenioEncargatura) {
            this.listaConvenioEncargatura.clear();
            this.listaConvenioEncargatura.addAll(dm.buscarListaTbConvenioEncargadura());
            java.util.Collections.sort(this.listaConvenioEncargatura, new Comparator<ConvenioEncargatura>() {
                @Override
                public int compare(ConvenioEncargatura z1, ConvenioEncargatura z2) {
                    return (int) (z1.getIdCorrConvenioEncargatura() - z2.getIdCorrConvenioEncargatura());
                }
            });
        }
    }

    public void cargaListaDesagueIndustrial() throws Exception {
        synchronized (this.listaDesagueIndustrial) {
            this.listaDesagueIndustrial.clear();
            this.listaDesagueIndustrial.addAll(dm.buscarListaTbDesagueIndustrial());
            java.util.Collections.sort(this.listaDesagueIndustrial, new Comparator<DesagueIndustrial>() {
                @Override
                public int compare(DesagueIndustrial z1, DesagueIndustrial z2) {
                    return (int) (z1.getId_corr_desague_industrial() - z2.getId_corr_desague_industrial());
                }
            });
        }
    }

    public void cargaListaZonal() throws Exception {
        synchronized (this.listaZonal) {
            this.listaZonal.clear();
            this.listaZonal.addAll(gd.buscarZonalesAll());
        }
    }

    public void cargaListaZonalSessionConsulta() throws Exception {
        synchronized (this.listaZonal) {
            this.listaZonal.clear();
            this.listaZonal.addAll(gd.buscarZonalesAllSessionConsulta());
        }
    }
    
    public void cargaListaLocalidad() throws Exception {
        synchronized (this.listaLocalidad) {
            this.listaLocalidad.clear();
            this.listaLocalidad.addAll(gd.buscarLocalidadesAll());
        }
    }

    public void cargaListaSectComercial() throws Exception {
        synchronized (this.listaSector) {
            this.listaSector.clear();
            this.listaSector.addAll(gd.buscarSectoresAll());
            java.util.Collections.sort(this.listaSector, new Comparator() {
                @Override
                public int compare(Object o1, Object o2) {
                    TbSectorComercial z1 = (TbSectorComercial) o1;
                    TbSectorComercial z2 = (TbSectorComercial) o2;
                    return z1.getTbSectorComercialPK().getIdSectorComercial() - z2.getTbSectorComercialPK().getIdSectorComercial();
                }
            });
        }
    }

    public void cargaListaZona() throws Exception {
        synchronized (this.listaZona) {
            this.listaZona.clear();
            this.listaZona.addAll(gd.buscarZonasAll());
            java.util.Collections.sort(this.listaZona, new Comparator<TbZona>() {
                @Override
                public int compare(TbZona o1, TbZona o2) {
                    return o1.getNumZona() - o2.getNumZona();
                }
            });
        }
    }

    public void cargaListaVia() throws Exception {
        synchronized (this.listaVia) {
            this.listaVia.clear();
            this.listaVia.addAll(gd.buscarViasAll());
            java.util.Collections.sort(listaVia, new Comparator<TbVia>() {
                @Override
                public int compare(TbVia o1, TbVia o2) {
                    return o1.getNumVia() - o2.getNumVia();
                }
            });
        }
    }

    public void cargaListaMarca() throws Exception {
        synchronized (this.listaMarca) {
            this.listaMarca.clear();
            this.listaMarca.addAll(gd.buscarListaTbMarca());
            java.util.Collections.sort(this.listaMarca, new Comparator() {
                @Override
                public int compare(Object o1, Object o2) {
                    TbMarca marc = (TbMarca) o1;
                    TbMarca marc2 = (TbMarca) o2;
                    return Collator.getInstance().compare(marc.getIdMarca(), marc2.getIdMarca());
                }
            });
        }
    }

    public void cargaListaCiclo() throws Exception {
        synchronized (this.listaCiclo) {
            this.listaCiclo.clear();
            this.listaCiclo.addAll(dc.listarCiclos());
        }
    }

    public void cargaListaCicloMedicion() throws Exception {
        synchronized (this.listaCicloMedicion) {
            this.listaCicloMedicion.clear();
            this.listaCicloMedicion.addAll(dc.listarCiclosMedicion());
        }
    }

    public void cargaListaTablasTipo() throws Exception {
        synchronized (this.listaTablasTipo) {
            this.listaTablasTipo.clear();
            this.listaTablasTipo.addAll(gd.buscarListaTablaTipo());
        }
    }

    public void cargaListadoProvincias() throws Exception {
        synchronized (this.listadoProvincias) {
            this.listadoProvincias.clear();
            this.listadoProvincias.addAll(gd.buscarProvincias());
            Collections.sort(listadoProvincias, new Comparator<TbProvincia>() {
                @Override
                public int compare(TbProvincia o1, TbProvincia o2) {
                    return o1.getIdProvincia() - o2.getIdProvincia();
                }
            });
        }
    }

    public void cargaListadoDistritos() throws Exception {
        synchronized (this.listadoDistritos) {
            this.listadoDistritos.clear();
            this.listadoDistritos.addAll(gd.buscarDistritosAll());
            Collections.sort(listadoDistritos, new Comparator<TbDistrito>() {
                @Override
                public int compare(TbDistrito o1, TbDistrito o2) {
                    return (o1.getTbDistritoPK().getIdProvincia() * 100 + o1.getTbDistritoPK().getIdDistrito()) - (o2.getTbDistritoPK().getIdProvincia() * 100 + o2.getTbDistritoPK().getIdDistrito());
                }
            });
        }
    }

    public void cargaListadoDistritosSC() {
        synchronized (this.listadoDistritos) {
            this.listadoDistritos.clear();
            this.listadoDistritos.addAll(gd.buscarDistritosAllSC());
            Collections.sort(listadoDistritos, new Comparator<TbDistrito>() {
                @Override
                public int compare(TbDistrito o1, TbDistrito o2) {
                    return (o1.getTbDistritoPK().getIdProvincia() * 100 + o1.getTbDistritoPK().getIdDistrito()) - (o2.getTbDistritoPK().getIdProvincia() * 100 + o2.getTbDistritoPK().getIdDistrito());
                }
            });
        }
    }

    public void cargaListaTiposUVM() throws Exception {
        synchronized (this.listaUVM) {
            this.listaUVM.clear();
            this.listaUVM.addAll(gd.buscarTiposUVM());
            Collections.sort(listaUVM, new Comparator<TbUnidadVerificacionMetrologica>() {
                @Override
                public int compare(TbUnidadVerificacionMetrologica o1, TbUnidadVerificacionMetrologica o2) {
                    return o1.getIdCorrUvm() - o2.getIdCorrUvm();
                }
            });
        }
    }

    public void cargaListaModelos() throws Exception {
        synchronized (this.listaModelos) {
            this.listaModelos.clear();
            this.listaModelos.addAll(gd.buscarModeloMarcaAll());
        }
    }

    public void cargaListaImpedimentosPermanentes() throws Exception {
        synchronized (this.listaImpedimentosPermanentes) {
            this.listaImpedimentosPermanentes.clear();
            this.listaImpedimentosPermanentes.addAll(dCas.getListaImpedimentosPermanentes());
        }
    }

    public void cargaListaImpedimentosTemporales() throws Exception {
        synchronized (this.listaImpedimentosTemporales) {
            this.listaImpedimentosTemporales.clear();
            this.listaImpedimentosTemporales.addAll(dCas.getListaImpedimentosTemporales());
        }
    }

    public void cargaListaMaterialConexion() throws Exception {
        this.listaMaterialConexion.addAll(dc.getTodosMateriales());

    }

    public void cargaListaCartera() throws Exception {
        synchronized (this.listaCartera) {
            this.listaCartera.clear();
            this.listaCartera.addAll(dm.getListaTbCartera());
        }
    }

    public void cargaListaModelosCartasUsuario() throws Exception {
        synchronized (this.listaModelosCartasUsuario) {
            this.listaModelosCartasUsuario.clear();
            this.listaModelosCartasUsuario.addAll(dm.getListaTbModelosCartasUsuario());
        }
    }

    public void cargaListaReclamoMedioProbatorio() throws Exception {
        synchronized (this.listaReclamoMedioProbatorio) {
            this.listaReclamoMedioProbatorio.clear();
            this.listaReclamoMedioProbatorio.addAll(dm.getListaTbReclamoMedioProbatorio());
        }
    }

    public void cargaListaNotificador() throws Exception {
        synchronized (this.listaNotificador) {
            this.listaNotificador.clear();
            this.listaNotificador.addAll(dm.getListaTbNotificador());
        }
    }

    public void cargaListaEncuestador() throws Exception {
        synchronized (this.listaEncuestador) {
            this.listaEncuestador.clear();
            this.listaEncuestador.addAll(dm.getListaTbEncuestador());
        }
    }

    public void cargaListaSupervisorEncuesta() throws Exception {
        synchronized (this.listaSupervisorEncuesta) {
            this.listaSupervisorEncuesta.clear();
            this.listaSupervisorEncuesta.addAll(dm.getListaTbSupervisorEncuesta());
        }
    }

    public void cargaListaUsuariosEcoeficiencia() throws Exception {
        synchronized (this.listaUsuariosEcoeficiencia) {
            this.listaUsuariosEcoeficiencia.clear();
            System.out.println(de == null);
            this.listaUsuariosEcoeficiencia.addAll(de.getListaTbUsuarioEcoeficiencia());
        }
    }

    //<editor-fold defaultstate="collapsed" desc="busqueda ot area prov dist">
    public TbObjetoTipo buscarOTArea(String idArea) {
        TbObjetoTipo area = new TbObjetoTipo();
        List<TbObjetoTipo> lista = listaTipoAreaSolicitud.getLista();
        for (TbObjetoTipo tbObjetoTipo : lista) {
            if (tbObjetoTipo.getTbObjetoTipoPK().getIdObjetoTipo().trim().equals(idArea)) {
                area = tbObjetoTipo;
                break;
            }
        }
        return area;
    }

    public TbDistrito buscarDistrito(int idProvincia, int idDistrito) {
        TbDistrito tbDistrito = new TbDistrito(idProvincia, idDistrito);
        int binarySearch = Collections.binarySearch(listadoDistritos, tbDistrito, new Comparator<TbDistrito>() {
            @Override
            public int compare(TbDistrito o1, TbDistrito o2) {
                return (o1.getTbDistritoPK().getIdProvincia() * 100 + o1.getTbDistritoPK().getIdDistrito()) - (o2.getTbDistritoPK().getIdProvincia() * 100 + o2.getTbDistritoPK().getIdDistrito());
            }
        });
        if (binarySearch >= 0) {
            tbDistrito = listadoDistritos.get(binarySearch);
        } else {
            tbDistrito = null;
        }
        return tbDistrito;
    }

    public TbProvincia buscarProvincia(int idProvincia) {
        TbProvincia tbProvincia = new TbProvincia(idProvincia);
        int binarySearch = Collections.binarySearch(listadoProvincias, tbProvincia, new Comparator<TbProvincia>() {
            @Override
            public int compare(TbProvincia o1, TbProvincia o2) {
                return o1.getIdProvincia() - o2.getIdProvincia();
            }
        });
        if (binarySearch >= 0) {
            tbProvincia = listadoProvincias.get(binarySearch);
        } else {
            tbProvincia = null;
        }
        return tbProvincia;
    }
    //</editor-fold>

    public TbObjetoTipo getSistemaOT(String idSistema) {
        TbObjetoTipo tbObjetoTipo = null;
        Parametro sistema = Parametro.getArea(idSistema);
        if (sistema != null) {
            tbObjetoTipo = sistema.toTbObjetoTipo();
        }
        return tbObjetoTipo;
    }

    //<editor-fold defaultstate="collapsed" desc="get lista no objetos">
    public List<TbCategoria> getListaCategoria() {
        return listaCategoria;
    }

    public List<TbCiclo> getListaCiclo() {
        return listaCiclo;
    }

    public List<TbCicloMedicion> getListaCicloMedicion() {
        return listaCicloMedicion;
    }

    public List<TbMarca> getListaMarca() {
        synchronized (this) {
            return listaMarca;
        }
    }

    public List<ConvenioEncargatura> getListaConvenioEncargatura() {
        synchronized (this) {
            return listaConvenioEncargatura;
        }
    }

    public List<DesagueIndustrial> getListaDesagueIndustrial() {
        synchronized (this) {
            return listaDesagueIndustrial;
        }
    }

    public List<TbTablaTipo> getListaTablasTipo() {
        return listaTablasTipo;
    }

    public List<TbTablaTipo> getListaTablasTipo(String idSistema) {
        List<TbTablaTipo> listaFiltradaTablasTipo = new ArrayList<TbTablaTipo>();
        try {
            if (idSistema != null) {
                int sistema = Integer.parseInt(idSistema);
                for (TbTablaTipo temp : listaTablasTipo) {
                    if (temp != null && temp.getIdSistema() != null) {
                        if (temp.getIdSistema().intValue() == sistema) {
                            listaFiltradaTablasTipo.add(temp);
                        }
                    }
                }
            }
        } catch (Exception ex) {
            verlog.warn("getListaTablasTipo --->", ex);

        }
        return listaFiltradaTablasTipo;
    }

    public List<TbGrupo> getListaGrupo() {
        return listaGrupo;
    }

    public List<TbSectorComercial> getListaSector() {
        return listaSector;
    }

    public List<TbDistrito> getListadoDistritos() {
//        cargaListadoDistritosSC();
        return listadoDistritos;
    }

    public List<TbProvincia> getListadoProvincias() {
        return listadoProvincias;
    }

    public List<TbModeloMarca> getListaModelos() {
        return listaModelos;
    }

    public List<TbZonal> getListaZonales() throws Exception {
        cargaListaZonal();
        return listaZonal;
    }

    public List<TbZonal> getListaZonalesSessionConsulta() throws Exception {
        cargaListaZonalSessionConsulta();
        return listaZonal;
    }

    public List<TbLocalidad> getListadoLocalidad() {
        return listaLocalidad;
    }

    public List<TbTipoObservacion> getListaImpedimentosPermanentes() {
        return listaImpedimentosPermanentes;
    }

    public List<TbTipoObservacion> getListaImpedimentosTemporales() {
        return listaImpedimentosTemporales;
    }

    public List<TbReclamoMedioProbatorio> getListaReclamoMedioProbatorio() throws Exception {
        cargaListaReclamoMedioProbatorio();
        return listaReclamoMedioProbatorio;
    }

    public List<TbNotificador> getListaNotificador() throws Exception {
        cargaListaNotificador();
        return listaNotificador;
    }

    public List<TbEncuestador> getListaEncuestador() throws Exception {
        cargaListaEncuestador();
        return listaEncuestador;
    }

    public List<TbUsuarioEcoeficiencia> getListaUsuariosEcoeficiencia() throws Exception {
        cargaListaUsuariosEcoeficiencia();
        return listaUsuariosEcoeficiencia;
    }

    public List<TbSupervisorEncuesta> getListaSupervisorEncuesta() throws Exception {
        cargaListaSupervisorEncuesta();
        return listaSupervisorEncuesta;
    }

    public List<TbModeloMarca> getListaModelos(String tbMarca) {
        List<TbModeloMarca> rpta = new ArrayList(1);
        List<TbModeloMarca> filtrados = new ArrayList(1);
        rpta.addAll(listaModelos);
        for (TbModeloMarca temp : rpta) {
            if (!temp.getTbMarca().getIdMarca().equals(tbMarca)) {
                filtrados.add(temp);
            }
        }
        rpta.removeAll(filtrados);
        java.util.Collections.sort(rpta, new Comparator() {
            @Override
            public int compare(Object o1, Object o2) {
                TbModeloMarca model = (TbModeloMarca) o1;
                TbModeloMarca model2 = (TbModeloMarca) o2;
                return Collator.getInstance().compare(model.getTbModeloMarcaPK().getIdModelo(), model2.getTbModeloMarcaPK().getIdModelo());
            }
        });
        return rpta;
    }

    public List<TbSectorComercial> getListSector() {
        return listaSector;
    }

    public List<TbVia> getListaVia() {
        return listaVia;
    }

    public List<TbZona> getListaZona() {
        return listaZona;
    }

    public List<TbMaterialConexion> getListaMaterialConexion() {
        return listaMaterialConexion;
    }

    public List<TbCartera> getListaCartera() {
        return listaCartera;
    }

    public List<TbModelosCartasUsuario> getListaModelosCartasUsuario() throws Exception {
        cargaListaModelosCartasUsuario();
        return listaModelosCartasUsuario;
    }

    public List<TbUnidadVerificacionMetrologica> getListadoTiposUVM() throws Exception {
        cargaListaTiposUVM();
        return listaUVM;
    }

    //</editor-fold>
    //<editor-fold defaultstate="collapsed" desc="get listas tbobjeto">
    public List<TbObjetoTipo> getSituacionConexion() {
        List<TbObjetoTipo> lista = new ArrayList<TbObjetoTipo>(1);
        TbObjetoTipo temTipoAcivo = new TbObjetoTipo(Parametro.IdSituacionConexion_ACTIVA.getVal(), Parametro.IdSituacionConexion_ACTIVA.getVal());
        temTipoAcivo.setDescripcion(Parametro.IdSituacionConexion_ACTIVA.getDescripcion());
        lista.add(temTipoAcivo);
        TbObjetoTipo temTipoCortado = new TbObjetoTipo(Parametro.IdSituacionConexion_CORTADA.getVal(), Parametro.IdSituacionConexion_CORTADA.getVal());
        temTipoCortado.setDescripcion(Parametro.IdSituacionConexion_CORTADA.getDescripcion());
        lista.add(temTipoCortado);
        return lista;
    }

    public List<TbObjetoTipo> getListaFormaPago() {
        return listaFormaPago.getLista();
    }

    public List<TbObjetoTipo> getListaTipoConvenio() {
        return listaTipoConvenio.getLista();
    }

    public List<TbObjetoTipo> getListaTipoSolicitanteConvenio() {
        return listaTipoSolicitanteConvenio.getLista();
    }

    public List<TbObjetoTipo> getListaTipoEstadoAfiliacion() {
        return listaTipoEstadoAfiliacion.getLista();
    }

    public List<TbObjetoTipo> getListaTipoSolicitanteReclamo() {
        return listaTipoSolicitanteReclamo.getLista();
    }

    public List<TbObjetoTipo> getListaTipoFiliacion() {
        return listaTipoFiliacion.getLista();
    }

    public List<TbObjetoTipo> getListaTipoCalidadSolicitante() {
        return listaTipoCalidadSolicitante.getLista();
    }

    public List<TbObjetoTipo> getListaTipoEstadoInspeccionDesagueIndustrial() {
        return listaTipoEstadoInspeccionDesagueIndustrial.getLista();
    }

    public List<TbObjetoTipo> getListaConceptoVentaAgua() {
        return listaConceptoVentaAgua.getLista();
    }

    /*public List<ListaOT> getListaMedidor() {
     return listaMedidor;
     }*/
    public List<TbObjetoTipo> getListaMotivoVentaAgua() {
        return listaMotivoVentaAgua.getLista();
    }

    public List<TbObjetoTipo> getListaTipoPagoVentaAgua() {
        return listaTipoPagoVentaAgua.getLista();
    }

    public List<TbObjetoTipo> getListaTipoMedioDespacho() {
        return listaTipoMedioDespacho.getLista();
    }

    public List<TbObjetoTipo> getListaDuracionContrato() {
        return listaDuracionContrato.getLista();
    }

    public List<TbObjetoTipo> getListaTipoContrastacion() {
        return listaTipoContrastacion.getLista();
    }

    public List<TbObjetoTipo> getListaProcesoJudicial() {
        return listaProcesoJudicial.getLista();
    }

    public List<TbObjetoTipo> getListaLugarContrastacion() {
        return listaLugarContrastacion.getLista();
    }

    public List<TbObjetoTipo> getListaTipoServicioFact() {
        List<TbObjetoTipo> listaTmp = new ArrayList<TbObjetoTipo>(listaTipoServicio.getLista());
        listaTmp.remove(0);
        return listaTmp;
    }

    public List<TbObjetoTipo> getListaUnidadMedida() {
        return listaUnidadMedida.getLista();
    }

    public List<TbObjetoTipo> getListaTipoMaterialConexion() {
        return listaTipoMaterialConexion.getLista();
    }

    public List<TbObjetoTipo> getListaClaseUnidadUso() {
        return listaClaseUnidadUso.getLista();
    }

    public List<TbObjetoTipo> getListaCapacidad() {
        return listaCapacidad.getLista();
    }

    public List<TbObjetoTipo> getListaClase() {
        return listaClase.getLista();
    }

    public List<TbObjetoTipo> getListaColor() {
        return listaColor.getLista();
    }

    public List<TbObjetoTipo> getListaCondicion() {
        return listaCondicion.getLista();
    }

    public List<TbObjetoTipo> getListaDiametro() {
        return listaDiametro.getLista();
    }

    public List<TbObjetoTipo> getListaNormaCaudalContrastacion() {
        return listaNormaCaudalContrastacion.getLista();
    }

    public List<TbObjetoTipo> getListaEsfera() {
        return listaEsfera.getLista();
    }

    public List<TbObjetoTipo> getListaExtremos() {
        return listaExtremos.getLista();
    }

    public List<TbObjetoTipo> getListaLugar() {
        return listaLugar.getLista();
    }

    public List<TbObjetoTipo> getListaMacro() {
        return listaMacro.getLista();
    }

    public List<TbObjetoTipo> getListaMapre() {
        return listaMapre.getLista();
    }

    public List<TbObjetoTipo> getListaTipoMaterialMedidor() {
        return listaTipoMaterialMedidor.getLista();
    }

    public List<TbObjetoTipo> getListaMotivo() {
        return listaMotivo.getLista();
    }

    public List<TbObjetoTipo> getListaMotivoHM() {
        return listaMotivoHM.getLista();
    }

    public List<TbObjetoTipo> getListaMotivoEnvioMedidorToLaboratorioHM() {
        return listaMotivoEnvioMedidorToLaboratorioHM.getLista();
    }

    public List<TbObjetoTipo> getListaProcedencia() {
        return listaProcedencia.getLista();
    }

    public List<TbObjetoTipo> getListaResultado() {
        return listaResultado.getLista();
    }

    public List<TbObjetoTipo> getListaSentido() {
        return listaSentido.getLista();
    }

    public List<TbObjetoTipo> getListaSubTipoMedidor() {
        return listaSubTipoMedidor.getLista();
    }

    public List<TbObjetoTipo> getListaTipMovi() {
        return listaTipMovi.getLista();
    }

    public List<TbObjetoTipo> getListaTipoLectura() {
        return listaTipoLectura.getLista();
    }

    public List<TbObjetoTipo> getListaTipoMedidor() {
        return listaTipoMedidor.getLista();
    }

    public List<TbObjetoTipo> getListaTransmision() {
        return listaTransmision.getLista();
    }

    public List<TbObjetoTipo> getListaTipoMantenimiento() {
        return listaTipoMantenimiento.getLista();
    }

    public List<TbObjetoTipo> getListaTipoAnalisis() {
        return listaTipoAnalisis.getLista();
    }

    public List<TbObjetoTipo> getListaMotivoDescarte() {
        return listaMotivoDescarte.getLista();
    }

    public List<TbObjetoTipo> getListaOperador() {
        return listaOperador.getLista();
    }

    public List<TbObjetoTipo> getListaDiametroCodesa() throws Exception {
        listaDiametroCodesa.cargarListaSC();
        return listaDiametroCodesa.getLista();
    }

    public List<TbObjetoTipo> getListaDiametroConagua() throws Exception {
        listaDiametroConagua.cargarListaSC();
        return listaDiametroConagua.getLista();
    }

    public List<TbObjetoTipo> getListaEstadoPredio() {
        return listaEstadoPredio.getLista();
    }

    public List<TbObjetoTipo> getListaMaterialConagua() {
        return listaMaterialConagua.getLista();
    }

    public List<TbObjetoTipo> getListaMaterialDesague() {
        return listaMaterialDesague.getLista();
    }

    public List<TbObjetoTipo> getListaTipoZonaPresionContinuidad() {
        return listaTipoZonaPresionContinuidad.getLista();
    }

    public List<TbObjetoTipo> getListaSituacionAgua() {
        return listaSituacionAgua.getLista();
    }

    public List<TbObjetoTipo> getListaTipoAbasteAgua() {
        return listaTipoAbasteAgua.getLista();
    }

    public List<TbObjetoTipo> getListaTipoColectorDesague() {
        return listaTipoColectorDesague.getLista();
    }

    public List<TbObjetoTipo> getListaTipoConstruccion() {
        return listaTipoConstruccion.getLista();
    }

    public List<TbObjetoTipo> getListaTipoDocumento() {
        return listaTipoDocumento.getLista();
    }

    public List<TbObjetoTipo> getListaTipoDocumentoAdquiriente() {
        return listaTipoDocumentoAdquiriente.getLista();
    }

    public List<TbObjetoTipo> getListaTipoNegocio() {
        return listaTipoNegocio.getLista();
    }

    public List<TbObjetoTipo> getListaTipoComprobante() {
        return listaTipoComprobante.getLista();
    }

    public List<TbObjetoTipo> getListaTipoComprobanteServiciosPublicos() {
        return listaTipoComprobanteServiciosPublicos.getLista();
    }

    public List<TbObjetoTipo> getListaTipoOperacion() {
        return listaTipoOperacion.getLista();
    }

    public List<TbObjetoTipo> getListaTipoMaterialConstruccion() {
        return listaTipoMaterialConstruccion.getLista();
    }

    public List<TbObjetoTipo> getListaTipoPiscina() {
        return listaTipoPiscina.getLista();
    }

    public List<TbObjetoTipo> getListaTipoReservorio() {
        return listaTipoReservorio.getLista();
    }

    public List<TbObjetoTipo> getListaTipoResponsable() {
        return listaTipoResponsable.getLista();
    }
    //nuevo

    public List<TbObjetoTipo> getListaConexionEspecial() {
        return listaConexionEspecial.getLista();
    }

    public List<TbObjetoTipo> getListaEstadoSituacional() {
        return listaEstadoSituacional.getLista();
    }

    public List<TbObjetoTipo> getListaTipoAccionUND() {
        return listaTipoAccionUND.getLista();
    }
    
    

    public List<TbObjetoTipo> getListaSituacionPredioMac() {
        System.out.println("--------situacion--------" + listaSituacionPredioMac.getLista());
        return listaSituacionPredioMac.getLista();
    }

    public List<TbObjetoTipo> getListaServicioSolPred() {
        return listaServicioSolPred.getLista();
    }

    //   
    public List<TbObjetoTipo> getListaTipoHistTipoMov() {
        return listaTipoHistTipoMov.getLista();
    }

    public List<TbObjetoTipo> getListaTipoServicio() {
        return listaTipoServicio.getLista();
    }

    public List<TbObjetoTipo> getListaTipoSuministro() {
        return listaTipoSuministro.getLista();
    }

    public List<TbObjetoTipo> getListaTipoPropiedad() {
        return listaTipoPropiedad.getLista();
    }

    public List<TbObjetoTipo> getListaSituacionPredio() {
        return listaSituacionPredio.getLista();
    }

    public List<TbObjetoTipo> getListaTipoHuertoJardin() {
        return listaTipoHuertoJardin.getLista();
    }

    public List<TbObjetoTipo> getListaPosicionMedidor() {
        return listaPosicionMedidor.getLista();
    }

    public List<TbObjetoTipo> getListaTipoLocalizacion() {
        return listaTipoLocalizacion.getLista();
    }

    public List<TbObjetoTipo> getListaRespuestaBasica() {
        return listaRespuestaBasica.getLista();
    }

    public List<TbObjetoTipo> getListaSituacionCajaAgua() {
        return listaSituacionCajaAgua.getLista();
    }

    public List<TbObjetoTipo> getListaEstadoCajaAgua() {
        return listaEstadoCajaAgua.getLista();
    }

    public List<TbObjetoTipo> getListaTipoVia() {
        return listaTipoVia.getLista();
    }

    public List<TbObjetoTipo> getListaTipoZonas() {
        return listaTipoZonas.getLista();
    }

    public List<TbObjetoTipo> getListaTipoOrigen() {
        return listaTipoOrigen.getLista();
    }

//    public List<TbObjetoTipo> getListaTipoUbicacionMedidor() {
//        return listaTipoUbicacionMedidor.getLista();
//    }
    public List<TbObjetoTipo> getListaClaseReclamo() {
        return listaClaseReclamo.getLista();
    }

    public List<TbObjetoTipo> getListaTipoReclamo() {
        return listaTipoReclamo.getLista();
    }

    public List<TbObjetoTipo> getListaClaseProblema() {
        return listaClaseProblema.getLista();
    }

    public List<TbObjetoTipo> getListaTipoProblema() {
        return listaTipoProblema.getLista();
    }

    public List<TbObjetoTipo> getListaTipoDias() {
        return listaTipoDias.getLista();
    }

    public List<TbObjetoTipo> getListaSubTipoFacturacion() {
        return listaSubTipoFacturacion.getLista();
    }

    public List<TbObjetoTipo> getListaCaracteConexAgua() {
        return listaCaracteConexAgua.getLista();
    }

    public List<TbObjetoTipo> getListaCaracteConexDesague() {
        return listaCaracteConexDesague.getLista();
    }

    public List<TbObjetoTipo> getListaTipoAbasteDesague() {
        return listaTipoAbasteDesague.getLista();
    }

    public List<TbObjetoTipo> getListaMaterialCajaAgua() {
        return listaMaterialCajaAgua.getLista();
    }

    public List<TbObjetoTipo> getListaMaterialCajaDesague() {
        return listaMaterialCajaDesague.getLista();
    }

    public List<TbObjetoTipo> getListaUbicacionCajaAgua() {
        return listaUbicacionCajaAgua.getLista();
    }

    public List<TbObjetoTipo> getListaUbicacionCajaDesague() {
        return listaUbicacionCajaDesague.getLista();
    }

    public List<TbObjetoTipo> getListaEntidadesEjecutoras() {
        return listaEntidadesEjecutoras.getLista();
    }

    public List<TbObjetoTipo> getListaOrigenConexionFisica() {
        return listaOrigenConexionFisica.getLista();
    }

    public List<TbObjetoTipo> getListaDiametrosRedConagua() {
        return listaDiametrosRedConagua.getLista();
    }

    public List<TbObjetoTipo> getListaDiametrosRedCondesa() {
        return listaDiametrosRedCondesa.getLista();
    }

    public List<TbObjetoTipo> getListaTipoDesecho() {
        return listaTipoDesecho.getLista();
    }

    public List<TbObjetoTipo> getListaAmbito() {
        return listaAmbito.getLista();
    }

    public List<TbObjetoTipo> getListaColorRecibo() {
        return listaColorRecibo.getLista();
    }

    public List<TbObjetoTipo> getListaTipoConsumo() {
        return listaTipoConsumo.getLista();
    }

    public List<TbObjetoTipo> getListaTipoAreaSolicitud() {
        return listaTipoAreaSolicitud.getLista();
    }

    public List<TbObjetoTipo> getListaMantOperacion() {
        return listaMantOperacion.getLista();
    }

//    public List<TbObjetoTipo> getListaEstadoCaja() {
//        return listaEstadoCaja.getLista();
//    }
    public List<TbObjetoTipo> getListaDocumentosAdjuntos() {
        return listaDocumentosAdjuntos.getLista();
    }

    public List<TbObjetoTipo> getListaCategoriaAccion() {
        return listaCategoriaAccion.getLista();
    }

    public List<TbObjetoTipo> getListaClasificacionAccion() {
        return listaClasificacionAccion.getLista();
    }

    public List<TbObjetoTipo> getListaAreaComercialCAS() {
        return listaAreaComercialCAS.getLista();
    }

    public List<TbObjetoTipo> getListaTipoServiceCAS() {
        return listaTipoServiceCAS.getLista();
    }

    public List<TbObjetoTipo> getListaMotivoCargaTrabajo() {
        return listaTipoMotivoCargaTrabajo.getLista();
    }

    public List<TbObjetoTipo> getListaGrupoAccion() {
        return listaGrupoAccion.getLista();
    }

    public List<TbObjetoTipo> getListaEstadoAtencion() {
        return listaEstadoAtencion.getLista();
    }

    public List<TbObjetoTipo> getListaEstadoPago() {
        return listaEstadoPago.getLista();
    }

    public List<TbObjetoTipo> getListaTipoSolicitante() {
        return listaTipoSolicitante.getLista();
    }

    public List<TbObjetoTipo> getListaTipoCliente() {
        return listaTipoCliente.getLista();
    }

    public List<TbObjetoTipo> getListaIGV() {
        return listaIGV.getLista();
    }

    public List<TbObjetoTipo> getListaTipoEstadoConexionFact() {
        return listaTipoEstadoConexionFact.getLista();
    }

    public List<TbObjetoTipo> getListaTipoTerreno() {
        return listaTipoTerreno.getLista();
    }

    public List<TbObjetoTipo> getListaTipoComprobanteRegistral() {
        return listaTipoComprobanteRegistral.getLista();
    }

    public List<TbObjetoTipo> getListaMarcoTapa() {
        return listaMarcoTapa.getLista();
    }

    public List<TbObjetoTipo> getListaEstadoCajaDesague() {
        return listaEstadoCajaDesague.getLista();
    }

    public List<TbObjetoTipo> getListaTipoMaterialPista() {
        return listaTipoMaterialPista.getLista();
    }

    public List<TbObjetoTipo> getListaTipoCaja() {
        return listaTipoCaja.getLista();
    }

    public List<TbObjetoTipo> getListaTipoTomaMuestra() {
        return listaTipoTomaMuestra.getLista();
    }

    public List<TbObjetoTipo> getListaTipoMotivoExclusion() {
        return listaTipoMotivoExclusion.getLista();
    }

    public List<TbObjetoTipo> getListaAnio() {
        return listaAnio.getLista();
    }

    public List<TbObjetoTipo> getListaDiasSemana() {
        return listaDiaSemana.getLista();
    }

    public List<TbObjetoTipo> getListaMes() {
        return listaMes.getLista();
    }

    public List<TbObjetoTipo> getListaTipoComplementoServicio() {
        return listaTipoComplementoServicio.getLista();
    }

    public List<TbObjetoTipo> getListaTipoMedicionMedidor() {
        return listaTipoMedicionMedidor.getLista();
    }

    public List<TbObjetoTipo> getListaTipoRecibo() {
        return listaTipoRecibo.getLista();
    }

    public List<TbObjetoTipo> getListaTipoModalidadProblemaReclamo() {
        return listaTipoModalidadProblemaReclamo.getLista();
    }

    public List<TbObjetoTipo> getListaTipoCartera() {
        return listaTipoCartera.getLista();
    }

    public List<TbObjetoTipo> getListaTipoFugaCajaMedidor() {
        return listaTipoFugaCajaMedidor.getLista();
    }

    public List<TbObjetoTipo> getListaEstadoSuministroInspeccion() {
        return listaEstadoSuministroInspeccion.getLista();
    }

    public List<TbObjetoTipo> getListaTipoAbastecimientoInspeccion() {
        return listaTipoAbastecimientoInspeccion.getLista();
    }

    public List<TbObjetoTipo> getListaPersonaPresenteTipo() {
        return listaTipoPersonaPresente.getLista();
    }

    public List<TbObjetoTipo> getListaTipoEstadoInstalacion() {
        return listaTipoEstadoInstalacion.getLista();
    }

    public List<TbObjetoTipo> getTipoInstalacion() {
        return listaInstalacionInterna.getLista();
    }

    public List<TbObjetoTipo> getListaDocumentosAdjuntosFactibilidad() throws Exception {
        listaDocumentosAdjuntosFactibilidad.cargarListaSC();
        return listaDocumentosAdjuntosFactibilidad.getLista();
    }

    public List<TbObjetoTipo> getListaTipoPrioridadProblema() {
        return listaTipoPrioridadProblema.getLista();
    }

    public List<TbObjetoTipo> getListaTipoVolumenPromedio() {
        return listaTipoVolumenPromedio.getLista();
    }

    public List<TbObjetoTipo> getListaTipoFrecuenciaServicio() {
        return listaTipoFrecuenciaServicio.getLista();
    }

    public List<TbObjetoTipo> getListaTipoContinuidadServicio() {
        return listaTipoContinuidadServicio.getLista();
    }

    public List<TbObjetoTipo> getListaTipoUso() {
        return listaTipoUso.getLista();
    }

    public List<TbObjetoTipo> getListaMotivoTraslado() {
        return listaMotivoTraslado.getLista();
    }

    public List<TbObjetoTipo> getListaTipoEdificacion() {
        return listaTipoEdificacion.getLista();
    }

    public List<TbObjetoTipo> getListaManzanaMunicipal() {
        return listaManzanaMunicipal.getLista();
    }

    public List<TbObjetoTipo> getListaEstadoConservacion() {
        return listaEstadoConservacion.getLista();
    }

    public List<TbObjetoTipo> getListaOrigenConsumoFacturacion() {
        return listaOrigenCosumoFacturacion.getLista();
    }

    public List<TbObjetoTipo> getListaEntidadesFinancieras() {
        return listaEntidadesFinancieras.getLista();
    }

    public List<TbObjetoTipo> getListaMotivoRecupero() {
        return listaMotivoRecupero.getLista();
    }

    public List<TbObjetoTipo> getListaTipoFuente() {
        return listaTipoFuente.getLista();
    }

    public List<TbObjetoTipo> getListaTipoAnalisisSisCal() {
        return listaTipoAnalisisSisCal.getLista();
    }

    public List<TbObjetoTipo> getListaEstadoReciboColaterales() {
        return listaEstadoReciboColaterales.getLista();
    }

    public List<TbObjetoTipo> getListaEstadoCargoSuministro() {
        return listaEstadoCargoSuministro.getLista();
    }

    public List<TbObjetoTipo> getListaEstadoVouchers() {
        return listaEstadoVouchers.getLista();
    }

    public List<TbObjetoTipo> getListaTipoNotificaciones() {
        return listaTipoNotificaciones.getLista();
    }

    public List<TbObjetoTipo> getListaTipoConocimientoProblema() {
        return listaTipoConocimientoProblema.getLista();
    }

    public List<TbObjetoTipo> getListaTipoSalaSunass() {
        return listaTipoSalaSunass.getLista();
    }

    public List<TbObjetoTipo> getListaTipoEntregaNotificacion() throws Exception {
        listaTipoEntregaNotificacion.cargarListaSC();//CARGAMOS PARA TENER SIEMPRE ACTUALIZADA LA LISTA. CON SC PARA EVITAR CLOSED       
        return listaTipoEntregaNotificacion.getLista();
    }

    public List<TbObjetoTipo> getListaClaseCategoria() {
        return listaClaseCategoria.getLista();
    }

    public List<TbObjetoTipo> getListaModoConvenio() {
        return listaModoConvenio.getLista();
    }

    public List<TbObjetoTipo> getListaTipoMotivoImpresionDuplicado() {
        return listaTipoMotivoImpresionDuplicado.getLista();
    }

    public List<TbObjetoTipo> getListaTipoSolicitudFactibilidad() {
        return listaTipoSolicitudFactibilidad.getLista();
    }

    public List<TbObjetoTipo> getListaOperacionFinanciera() {
        return listaOperacionFinanciera.getLista();
    }

    public List<TbObjetoTipo> getListaMotivoConsumo() {
        return listaMotivoConsumo.getLista();
    }

    public List<TbObjetoTipo> getListaFaseFacturacion() {
        return listaFaseFacturacion.getLista();
    }

    public List<TbObjetoTipo> getListaDocumentoNotificar() {
        return listaDocumentoNotificar.getLista();
    }

    public List<TbObjetoTipo> getListaLLavesPasoMedidor() {
        return listaLLavesPasoMedidor.getLista();
    }

    public List<TbObjetoTipo> getListaSeguridadMedidor() {
        return listaSeguridadMedidor.getLista();
    }

    public List<TbObjetoTipo> getListaPrescintoSeguridadMedidor() {
        return listaPrescintoSeguridadMedidor.getLista();
    }

    public List<TbObjetoTipo> getListaMaterialesMarcoTapa() {
        return listaMaterialesMarcoTapa.getLista();
    }

    public List<TbObjetoTipo> getListaEstadoMarcoTapa() {
        return listaEstadoMarcoTapa.getLista();
    }

    public List<TbObjetoTipo> getListaExistenFugas() {
        return listaExistenFugas.getLista();
    }

    public List<TbObjetoTipo> getListaNivelPresion() {
        return listaNivelPresion.getLista();
    }

    public List<TbObjetoTipo> getListaMaterialTapaDesague() {
        return listaMaterialTapaDesague.getLista();
    }

    public List<TbObjetoTipo> getListaEstadoTapaDesague() {
        return listaEstadoTapaDesague.getLista();
    }

    public List<TbObjetoTipo> getListaGrupoRecaudador() {
        return listaGrupoRecaudador.getLista();
    }

    public List<TbObjetoTipo> getListaTipoRecaudadorElectronico() {
        return listaTipoRecaudadorElectronico.getLista();
    }

    public List<TbObjetoTipo> getListaTipoCritica() {
        return listaTipoCritica.getLista();
    }

    public List<TbObjetoTipo> getListaTipoObservacionFichaCatastral() {
        return listaTipoObservacionFichaCatastral.getLista();
    }

    public List<TbObjetoTipo> getListaTipoPrioridadIncidencia() {
        return listaTipoPrioridadIncidencia.getLista();
    }

    public List<TbObjetoTipo> getListaTipoIncidencia() {
        return listaTipoIncidencia.getLista();
    }

    public List<TbObjetoTipo> getListaTipoConclusionConsumoAtipico() {
        return listaTipoConclusionConsumoAtipico.getLista();
    }

    public List<TbObjetoTipo> getListaTipoInformeConsumoAtipico() {
        return listaTipoInformeConsumoAtipico.getLista();
    }

    public List<TbObjetoTipo> getListaTipoUVM() {
        return listaTipoUVM.getLista();
    }

    public List<TbObjetoTipo> getListaTipoCertificadoAprobacion() {
        return listaTipoCertificadoAprobacion.getLista();
    }

    public List<TbObjetoTipo> getListaTipoServicioSunass() {
        return listaTipoServicioSunass.getLista();
    }

    public List<TbObjetoTipo> getListaTipoFabricanteMedidor() {
        return listaTipoFabricanteMedidor.getLista();
    }

    public List<TbObjetoTipo> getListaTipoAlcanceMedidor() {
        return listaTipoAlcanceMedidor.getLista();
    }

    public List<TbObjetoTipo> getListaTipoSensibilidadMedidor() {
        return listaTipoSensibilidadMedidor.getLista();
    }

    public List<TbObjetoTipo> getListaTipoInspeccionConsumoAtipico() {
        return listaTipoInspeccionConsumoAtipico.getLista();
    }

    public List<TbObjetoTipo> getListaEstadoAfiliacionVisanet() {
        return listaEstadoAfiliacionVisanet.getLista();
    }

    public List<TbObjetoTipo> getListaTipoComprobantePagarWEB() {
        return listaTipoComprobantePagarWEB.getLista();
    }

    public List<TbObjetoTipo> getListaTipoDocumentosAdjuntos() throws Exception { //CArgada para WS        
        listaTipoDocumentosAdjuntos.cargarListaSC();//CARGAMOS PARA TENER SIEMPRE ACTUALIZADA LA LISTA. CON SC PARA EVITAR CLOSED        
        return listaTipoDocumentosAdjuntos.getLista();
    }

    public List<TbObjetoTipo> getListaTipoEstadoArticuloSunass() throws Exception {
        listaTipoEstadoArticuloSunass.cargarListaSC();//CARGAMOS PARA TENER SIEMPRE ACTUALIZADA LA LISTA. CON SC PARA EVITAR CLOSED        
        return listaTipoEstadoArticuloSunass.getLista();
    }

    public List<TbObjetoTipo> getListaObjetoTipo(String idTablaTipo) throws Exception {
        listaObjetoTipo.cargarListaObjetoTipoPorIdTablaTipoSC(idTablaTipo);
        return listaObjetoTipo.getLista();
    }

    public List<TbObjetoTipo> getListaEstadoUsuariosPotencialesUND() {
        return listaEstadoUsuariosPotencialesUND.getLista();
    }

    public List<TbObjetoTipo> getListaEstadoPuntoMuestraVma() {
        return listaEstadoPuntoMuestraVma.getLista();
    }

    public List<TbObjetoTipo> getListaTipoConductoAlcantarillado() {
        return listaTipoConductoAlcantarillado.getLista();
    }

    public List<TbObjetoTipo> getListaTipoTrabajo() {
        return listaTipoTrabajo.getLista();
    }

    public List<TbObjetoTipo> getListaTipoVehiculo() {
        return listaTipoVehiculo.getLista();
    }
    
    public List<TbObjetoTipo> getListaTipoVerificacionMedidor() {
        return listaTipoVerificacionMedidor.getLista();
    }
    
    public List<TbObjetoTipo> getListaTipoSolicitanteVerificacionMedidor() {
        return listaTipoSolicitanteVerificacionMedidor.getLista();
    }
    
    public void destruirListas() {
        listaMarca.clear();
        listaTablasTipo.clear();
        listadoProvincias.clear();
        listadoDistritos.clear();
        listaModelos.clear();
        listaZona.clear();
        listaVia.clear();
        listaSector.clear();
        listaGrupo.clear();
        listaCiclo.clear();
        listaCicloMedicion.clear();
        listaCategoria.clear();
        listaConvenioEncargatura.clear();
        listaDesagueIndustrial.clear();
        listaZonal.clear();
        listaImpedimentosPermanentes.clear();
        listaImpedimentosTemporales.clear();
        listaLocalidad.clear();
        listaReclamoMedioProbatorio.clear();
        listaNotificador.clear();
        listaEncuestador.clear();
        listaSupervisorEncuesta.clear();

        Set<Entry<String, ListaOT>> entrySet = listasOT.entrySet();
        for (Entry<String, ListaOT> entry : entrySet) {
            ListaOT lista = entry.getValue();
            lista.destruirLista();
        }
    }

    public static TbObjetoTipo obtenerTbObjetoTipo(List<TbObjetoTipo> lista, Object idObjetoTipo) {
        TbObjetoTipo tbObjetoTipo = null;

        if (!lista.isEmpty() && idObjetoTipo != null) {
            TbObjetoTipo buscar = new TbObjetoTipo(new TbObjetoTipoPK(lista.get(0).getTbObjetoTipoPK().getIdTablaTipo(), idObjetoTipo.toString()));
            boolean numeros = true;
            try {
                Integer.parseInt(idObjetoTipo.toString());
            } catch (NumberFormatException nfe) {
                numeros = false;
            }
            Comparator<TbObjetoTipo> comparator = null;
            if (numeros) {
                comparator = new Comparator<TbObjetoTipo>() {
                    @Override
                    public int compare(TbObjetoTipo o1, TbObjetoTipo o2) {
                        return Integer.parseInt(o1.getTbObjetoTipoPK().getIdObjetoTipo()) - Integer.parseInt(o2.getTbObjetoTipoPK().getIdObjetoTipo());
                    }
                };
            } else {
                comparator = new Comparator<TbObjetoTipo>() {
                    @Override
                    public int compare(TbObjetoTipo o1, TbObjetoTipo o2) {
                        return o1.getTbObjetoTipoPK().getIdObjetoTipo().compareTo(o2.getTbObjetoTipoPK().getIdObjetoTipo());
                    }
                };
            }
            int binarySearch = Collections.binarySearch(lista, buscar, comparator);
            if (binarySearch < 0) {
                tbObjetoTipo = null;
            } else {
                tbObjetoTipo = lista.get(binarySearch);
            }
        }
        return tbObjetoTipo;
    }

    public static String descripcionIdObjetoTipo(List<TbObjetoTipo> lista, Object idObjetoTipo) {
        String descripcionObjetoTipo = null;

        if (!lista.isEmpty() && idObjetoTipo != null) {
            TbObjetoTipo buscar = new TbObjetoTipo(new TbObjetoTipoPK(lista.get(0).getTbObjetoTipoPK().getIdTablaTipo(), idObjetoTipo.toString()));
            boolean numeros = true;
            try {
                Integer.parseInt(idObjetoTipo.toString());
            } catch (NumberFormatException nfe) {
                numeros = false;
            }
            Comparator<TbObjetoTipo> comparator = null;
            if (numeros) {
                comparator = new Comparator<TbObjetoTipo>() {
                    @Override
                    public int compare(TbObjetoTipo o1, TbObjetoTipo o2) {
                        return Integer.parseInt(o1.getTbObjetoTipoPK().getIdObjetoTipo()) - Integer.parseInt(o2.getTbObjetoTipoPK().getIdObjetoTipo());
                    }
                };
            } else {
                comparator = new Comparator<TbObjetoTipo>() {
                    @Override
                    public int compare(TbObjetoTipo o1, TbObjetoTipo o2) {
                        return o1.getTbObjetoTipoPK().getIdObjetoTipo().compareTo(o2.getTbObjetoTipoPK().getIdObjetoTipo());
                    }
                };
            }
            int binarySearch = Collections.binarySearch(lista, buscar, comparator);
            if (binarySearch < 0) {
                descripcionObjetoTipo = null;
            } else {
                descripcionObjetoTipo = lista.get(binarySearch).getDescripcion();
            }
        }
        return descripcionObjetoTipo;
    }

    //============== LOG ==================
    public List<TbObjetoTipo> getListaTipoPersonal() throws Exception {
        listaTipoPersonal.cargarListaSC();//CARGAMOS PARA TENER SIEMPRE ACTUALIZADA LA LISTA. CON SC PARA EVITAR CLOSED        
        return listaTipoPersonal.getLista();
    }

    public List<TbObjetoTipo> getListaTipoLog() throws Exception {
        listaTipoLog.cargarListaSC();
        return listaTipoLog.getLista();
    }

    public List<TbObjetoTipo> getListaTipoDocumentoSustento() throws Exception {
        listaTipoDocumentoSustento.cargarListaSC();
        return listaTipoDocumentoSustento.getLista();
    }

    public List<TbObjetoTipo> getListaTipoDocumentoOrigen() throws Exception {
        listaTipoDocumentoOrigen.cargarListaSC();
        return listaTipoDocumentoOrigen.getLista();
    }

    public List<TbObjetoTipo> getListaEstadoVisita() throws Exception {
        listaEstadoVisita.cargarListaSC();
        return listaEstadoVisita.getLista();
    }

    public List<TbObjetoTipo> getListaTipoBienServicio() throws Exception {
        listaTipoBienServicio.cargarListaSC();
        return listaTipoBienServicio.getLista();
    }

    public List<TbObjetoTipo> getListaTipoUnidadMedidaMetaFisica() throws Exception {
        listaTipoUnidadMedidaMetaFisica.cargarListaSC();
        return listaTipoUnidadMedidaMetaFisica.getLista();
    }

    public List<TbObjetoTipo> getListaTipoSaldo() throws Exception {
        listaTipoSaldo.cargarListaSC();
        return listaTipoSaldo.getLista();

    }

    public List<TbObjetoTipo> getListaTipoActividadNoDomestica() throws Exception {
        listaTipoActividadNoDomestica.cargarListaSC();
        return listaTipoActividadNoDomestica.getLista();

    }

    public List<TbObjetoTipo> getListaTipoAsuntooNotificacionRespuestaSunass() throws Exception {
        listaTipoAsuntoNotificacionRespuestaSunass.cargarListaSC();
        return listaTipoAsuntoNotificacionRespuestaSunass.getLista();
    }

    public List<TbObjetoTipo> getlistaAccionSugeridaRealizar() throws Exception {
        listaAccionSugeridaRealizar.cargarListaSC();
        return listaAccionSugeridaRealizar.getLista();
    }

    public List<TbObjetoTipo> getlistaRespuestaSuministroTieneAgua() throws Exception {
        listaRespuestaSuministroTieneAgua.cargarListaSC();
        return listaRespuestaSuministroTieneAgua.getLista();
    }

    public List<TbObjetoTipo> getListaTipoSolicitanteReciboDigital() {
        return listaTipoSolicitanteReciboDigital.getLista();
    }

    public List<TbObjetoTipo> getListaTipoDocumentoReciboDigital() {
        return listaTipoDocumentoReciboDigital.getLista();
    }
    
    public String getListaCategoriaJson() {
    	String out = "";
    	
    	List<TbCategoria> categoriaLst = this.getListaCategoria();
    	
    	if (categoriaLst == null || categoriaLst.isEmpty()) {
    		return out;
    	}
    	
    	List<TO_ObjetoTipo> categoriaATO = Utiles_Convert_Entidad_TO.convierteCategoriaATO(categoriaLst);
    	
    	if (categoriaATO != null && !categoriaATO.isEmpty()) {
    		out = JSONSerializer.toJSON(categoriaATO).toString();
    	}
    	
    	return out;
    }
    
    public String getListaMotivoRecuperoJson() {
    	String out = "";
    	
    	List<TbObjetoTipo> motivoLst = this.getListaMotivoRecupero();
    	
    	if (motivoLst == null || motivoLst.isEmpty()) {
    		return out;
    	}
    	
    	List<TO_ObjetoTipo> motivoATO = Utiles_Convert_Entidad_TO.convierteObjetoTipoATO(motivoLst);
    	
    	if (motivoATO != null && !motivoATO.isEmpty()) {
    		out = JSONSerializer.toJSON(motivoATO).toString();
    	}
    	
    	return out;
    }
    
    public String getListaTipoDocumentoJson() {
    	String out = "";
    	
    	List<TbObjetoTipo> documentoLst = this.getListaTipoDocumento();
    	
    	if (documentoLst == null || documentoLst.isEmpty()) {
    		return out;
    	}
    	
    	List<TO_ObjetoTipo> documentoATO = Utiles_Convert_Entidad_TO.convierteObjetoTipoATO(documentoLst);
    	
    	if (documentoATO != null && !documentoATO.isEmpty()) {
    		out = JSONSerializer.toJSON(documentoATO).toString();
    	}
    	
    	return out;
    }
    
    public String toJSON(Object objeto) {
    	String out = "";
    	
    	if (objeto != null) {
    		out = JSONSerializer.toJSON(objeto).toString();
    	}
    	
    	return out;
    }

    private class ListaOT {

        private String idTabla;
        private final List<TbObjetoTipo> lista = new ArrayList(1);
        private Comparator<TbObjetoTipo> comparador = null;

        private ListaOT() {
        }

        private ListaOT(String idTabla, Comparator<TbObjetoTipo> comparador) {
            this.idTabla = idTabla;
            this.comparador = comparador;
        }

        public ListaOT(String idTabla) {
            this.idTabla = idTabla;
        }

        private void cargarLista() throws Exception {
            lista.clear();
            lista.addAll(gd.buscarObjetoTipo(idTabla));
            if (comparador != null) {
                Collections.sort(lista, comparador);
            }
        }

        private void cargarListaSC() throws Exception {
            lista.clear();
            lista.addAll(gd.buscarObjetoTipoSC(idTabla));
            System.out.println("idTabla: " + idTabla);
            if (comparador != null) {
                Collections.sort(lista, comparador);
            }
        }

        private void cargarListaObjetoTipoPorIdTablaTipoSC(String idTablaTipo) throws Exception {
            lista.clear();
            lista.addAll(gd.buscarObjetoTipoSC(idTablaTipo));
            if (comparador != null) {
                Collections.sort(lista, comparador);
            }
        }

        private void destruirLista() {
            lista.clear();
        }

        public void setComparador(Comparator<TbObjetoTipo> comparador) {
            this.comparador = comparador;
        }

        public String getIdTabla() {
            return idTabla;
        }

        public List<TbObjetoTipo> getLista() {
            return lista;
        }
    }
}