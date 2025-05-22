/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package helper;

import catastro.dao.AdministrarSuministroDAOLocal;
import catastro.delegate.DelegateCatastro;
import comercial.entity.TbAfiliadoPagoProgramadoVisanet;
import comercial.entity.TbBanco;
import comercial.entity.TbBancoEmpresa;
import comercial.entity.TbBancoEmpresaCuentaCorriente;
import comercial.entity.TbCargosSuministro;
import comercial.entity.TbCars;
import comercial.entity.TbCategoria;
import comercial.entity.TbCheque;
import comercial.entity.TbChoferCisterna;
import comercial.entity.TbChoferCisternaPK;
import comercial.entity.TbCiiu;
import comercial.entity.TbCisternaPlacas;
import comercial.entity.TbCliente;
import comercial.entity.TbComprobantePago;
import comercial.entity.TbConceptos;
import comercial.entity.TbConexionAgua;
import comercial.entity.TbConexionDesague;
import comercial.entity.TbConvenio;
import comercial.entity.TbConvenioEncargatura;
import comercial.entity.TbConvenioRecibos;
import comercial.entity.TbCronogramaFacturacion;
import comercial.entity.TbDepositosComerciales;
import comercial.entity.TbDepositosComercialesVouchersBancarios;
import comercial.entity.TbDesagueIndustrial;
import comercial.entity.TbDetalleClienteMedidorHistorico;
import comercial.entity.TbDistrito;
import comercial.entity.TbEncuestador;
import comercial.entity.TbLocalidad;
import comercial.entity.TbLocalidadParametros;
import comercial.entity.TbMarca;
import comercial.entity.TbMaterialConexion;
import comercial.entity.TbMedidor;
import comercial.entity.TbMetasZonales;
import comercial.entity.TbModelosCartasUsuario;
import comercial.entity.TbMovimientoMedidor;
import comercial.entity.TbNota;
import comercial.entity.TbNotaCobranza;
import comercial.entity.TbNotaDetalleCargos;
import comercial.entity.TbNotificador;
import comercial.entity.TbObjetoTipo;
import comercial.entity.TbOficinaRecaudacion;
import comercial.entity.TbPeriodo;
import comercial.entity.TbPozo;
import comercial.entity.TbPredio;
import comercial.entity.TbPredioComplementario;
import comercial.entity.TbPredioDireccion;
import comercial.entity.TbProblemaResponsable;
import comercial.entity.TbProvincia;
import comercial.entity.TbProyectoConexiones;
import comercial.entity.TbRecaudador;
import comercial.entity.TbReciboColateral;
import comercial.entity.TbReciboFacturacion;
import comercial.entity.TbReciboFacturacionCargos;
import comercial.entity.TbReclamoMedioProbatorio;
import comercial.entity.TbResponsableReclamosProblemas;
import comercial.entity.TbRutaLectura;
import comercial.entity.TbRutaReparto;
import comercial.entity.TbSectorAgua;
import comercial.entity.TbSectorCalidadAgua;
import comercial.entity.TbSectorDesague;
import comercial.entity.TbServicio;
import comercial.entity.TbSolicitudDocumentosAdjuntos;
import comercial.entity.TbSolicitudServicio;
import comercial.entity.TbSuministro;
import comercial.entity.TbSuministroTitular;
import comercial.entity.TbSupervisor;
import comercial.entity.TbSupervisorEncuesta;
import comercial.entity.TbTablaTipo;
import comercial.entity.TbTipoObservacion;
import comercial.entity.TbTipoPagoRecibo;
import comercial.entity.TbTipoReclamoProblema;
import comercial.entity.TbUnidadUso;
import comercial.entity.TbUnidadUsoCliente;
import comercial.entity.TbUnidadVerificacionMetrologica;
import comercial.entity.TbUsuarioEcoeficiencia;
import comercial.entity.TbVia;
import comercial.entity.TbZona;
import comercial.entity.TbZonal;
import comercial.helper.Parametro;
import static comercial.helper.Parametro.IdTipoOrigenNotaCobranza_REGULARIZACION_POR_SALDO_PENDIENTE;
import controlmedidores.delegate.GestionDelegate;
import exceptions.ParseExcelException;
import helperWeb.HelperCadenas;
import helperWeb.NombreTabla;
import java.math.BigDecimal;
import java.math.BigInteger;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map.Entry;
import net.sf.json.JSONSerializer;
import net.sf.json.JsonConfig;
import net.sf.json.processors.DefaultValueProcessor;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import pojo.ConvenioEncargatura;
import pojo.CronogramaFacturacion;
import pojo.DesagueIndustrial;
import pojo.LecturaSuministroError;
import pojo.LevantaLecturaRechazo;
import pojo.MontosSuministro;
import pojo.OficinaRecaudacion;
import pojo.Recaudador;
import pojo.RecibosFacturacionCobradosPorEntidadesFinancierasObservados;
import pojo.RecibosFacturacionCobradosPorEntidadesFinancierasRechazados;
import pojo.Supervisor;
import pojo.TableBeanBinding_DetalleClienteMedidor;
import pojo.TableBeanBinding_HistoricoCortesReaperturasSuministro;
import pojo.TableBeanBinding_HistoricoLecturasCriticas;
import pojo.TableBeanBinding_MovimientoMedidor;
import pojo.TableBeanBinding_PlanMantenimientoMedidor;
import pojo.TableBeanBinding_Precinto;
import pojo.TableBeanBinding_PruebaCMedidor;
import pojo.ca_TableBeanBinding_Suministros_Hijos;
import pojo.mac_TableBeanBinding_Consulta_Cuenta_Corriente_Cabecera;
import reportes.beans.DatosAdjuntosSolicitud;
import service.entity.TbService;
import servicio.ServicioDescObjetoTipo;
import servicio.ServicioListas;
import sisgeco.seguridad.entity.TbUsuario;
import sisgeco.seguridad.pojo.UsuarioPojo;
import to.TO_AdministrarHistoricoMedidor;
import to.TO_AdministrarMedidor;
import to.TO_AdministrarSuministro;
import to.TO_Banco;
import to.TO_BancoEmpresa;
import to.TO_BancoEmpresaCtaCte;
import to.TO_BuscMedi_AdminHistMed;
import to.TO_Cargo;
import to.TO_Cars;
import to.TO_CartaUsuarioParametros;
import to.TO_Concepto;
import to.TO_ConexionAgua;
import to.TO_ConexionDesague;
import to.TO_Convenio;
import to.TO_CriticasLecturasMasivo;
import to.TO_FicheroCritica;
import to.TO_HistoricoCortesReaperturasSuministro;
import to.TO_HistoricoLecturasCriticasSuministro;
import to.TO_HistoricoMedidor;
import to.TO_LecturaMalFormato;
import to.TO_LecturaSuministroError;
import to.TO_LevantaLecturaRechazo;
import to.TO_ListaTablasMantenimiento;
import to.TO_Localidad;
import to.TO_LocalidadParametros;
import to.TO_MetasZonales;
import to.TO_MovimientoMedidor;
import to.TO_ObjetoTipo;
import to.TO_Periodo;
import to.TO_Pozo;
import to.TO_Predio;
import to.TO_PredioComplementario;
import to.TO_PredioDireccion;
import to.TO_Provincia;
import to.TO_ProyectoConexiones;
import to.TO_ReciboFacturacion;
import to.TO_ReciboFacturacionCobradoPorEntidadFinancieraObservado;
import to.TO_ResultadoArchivoCobradoEntidadFinanciera;
import to.TO_SectorAgua;
import to.TO_SectorDesague;
import to.TO_SectorServicio;
import to.TO_Servicio;
import to.TO_SuministroHeader;
import to.TO_SuministroParaRedactarCarta;
import to.TO_TableBeanBinding_Cliente_UnidadUso;
import to.TO_TableBeanBinding_MovimientoMedidor;
import to.TO_TableBeanBinding_PlanMantenimientoMedidor;
import to.TO_TableBeanBinding_Precinto;
import to.TO_TableBeanBinding_PruebaCMedidor;
import to.TO_TableBeanBinding_SumiUsuario;
import to.TO_TableBeanBinding_UnidadUso;
import to.TO_TipoPagoRecibo;
import to.TO_TipoReclamoProblema;
import to.TO_Usuario;
import to.TO_Zonal;
import to.TableBeanBindingFileExcelCriticas;
import java.util.Calendar;
import javax.mail.Multipart;
import org.springframework.web.multipart.MultipartFile;
import otass.entity.TbProyectoOtass;
import otass.entity.TbProyectoOtassActividad;
import otass.entity.TbProyectoOtassPersonal;
import otass.entity.TbProyectoOtassZonal;
import otass.pojo.Ota_TableBeanBinding_Personal;
import to.TO_AfiliadoPagoProgramadoVisanet;
import to.TO_ChoferCisterna;
import to.TO_CisternaPlacas;
import to.TO_ComprobanteElectronico;
import to.TO_ProblemaResponsable;
import to.TO_Recaudador;
import to.TO_UsuarioPotencialVMA;
import to.TO_Voucher;

/**
 *
 * @author Martin
 */
public class Utiles_Convert_Entidad_TO {

    private GestionDelegate delegateControlMedidores;
    private static DelegateCatastro delegateCatastro;
    private static ServicioDescObjetoTipo servicioDescObjetoTipo;
    private static Logger verlog = LoggerFactory.getLogger(Utiles_Convert_Entidad_TO.class);
    private static ServicioListas servicioListas;
    private static AdministrarSuministroDAOLocal administrarSuministroDAOLocal;

    public Utiles_Convert_Entidad_TO() {
    }

    public GestionDelegate getDelegateControlMedidores() {
        return delegateControlMedidores;
    }

    public void setDelegateControlMedidores(GestionDelegate delegateControlMedidores) {
        this.delegateControlMedidores = delegateControlMedidores;
    }

    public DelegateCatastro getDelegateCatastro() {
        return delegateCatastro;
    }

    public void setDelegateCatastro(DelegateCatastro delegateCatastro) {
        Utiles_Convert_Entidad_TO.delegateCatastro = delegateCatastro;
    }

    public ServicioDescObjetoTipo getServicioDescObjetoTipo() {
        return servicioDescObjetoTipo;
    }

    public void setServicioDescObjetoTipo(ServicioDescObjetoTipo servicioDescObjetoTipo) {
        Utiles_Convert_Entidad_TO.servicioDescObjetoTipo = servicioDescObjetoTipo;
    }

    public void setServicioListas(ServicioListas servicioListas) {
        Utiles_Convert_Entidad_TO.servicioListas = servicioListas;
    }

    public ServicioListas getServicioListas() {
        return servicioListas;
    }

    public void setAdministrarSuministroDAOLocal(AdministrarSuministroDAOLocal administrarSuministroDAOLocal) {
        Utiles_Convert_Entidad_TO.administrarSuministroDAOLocal = administrarSuministroDAOLocal;
    }

    public AdministrarSuministroDAOLocal getAdministrarSuministroDAOLocal() {
        return administrarSuministroDAOLocal;
    }

    public static List<TO_ObjetoTipo> convierteListaPozosATO(List<TbPozo> listaTbPozos) {
        List<TO_ObjetoTipo> lista = null;
        if (listaTbPozos != null) {
            lista = new ArrayList<TO_ObjetoTipo>(listaTbPozos.size());
            for (TbPozo tbPozo : listaTbPozos) {
                lista.add(new TO_ObjetoTipo(String.valueOf(tbPozo.getIdCorrPozo()), tbPozo.getDescripcion()));
            }
            OrdenaListas.ordenarTO_ObjetoTipoPorId(lista, true);
        }
        return lista;
    }

    public static List<TO_Servicio> convierteListaServicioATO(List<TbServicio> listaTbServicio) {
        List<TO_Servicio> lista = null;
        if (listaTbServicio != null) {
            lista = new ArrayList<TO_Servicio>(listaTbServicio.size());
            for (TbServicio tbServicio : listaTbServicio) {
                TO_Servicio toServicio = new TO_Servicio();
                toServicio.setArea(tbServicio.getIdAreaReponsableT());
                toServicio.setPrecio(tbServicio.getPrecio());
                toServicio.setDescripcion(tbServicio.getDescripcion());
                toServicio.setId(tbServicio.getNumServicio());
                lista.add(toServicio);
            }
//            OrdenaListas.ordenarTO_ObjetoTipoPorId(lista, true);
        }
        return lista;
    }

    public static List<TO_ObjetoTipo> convierteListaPozosATO(ArrayList listaTbPozos) {
        List<TO_ObjetoTipo> lista = new ArrayList<TO_ObjetoTipo>(1);
        if (listaTbPozos != null) {
//            lista = new ArrayList<TO_ObjetoTipo>(listaTbPozos.size());
            for (TbPozo tbPozo : (List<TbPozo>) listaTbPozos) {
                lista.add(new TO_ObjetoTipo(String.valueOf(tbPozo.getIdCorrPozo()), tbPozo.getDescripcion()));
            }
            OrdenaListas.ordenarTO_ObjetoTipoPorId(lista, true);
        }
        return lista;
    }

    public static List<TO_ObjetoTipo> convierteListaPozosTOATO(ArrayList listaTOPozos) {
        List<TO_ObjetoTipo> lista = new ArrayList<TO_ObjetoTipo>(1);
        if (listaTOPozos != null) {
//            lista = new ArrayList<TO_ObjetoTipo>(listaTbPozos.size());
            for (TO_Pozo toPozo : (List<TO_Pozo>) listaTOPozos) {
                lista.add(new TO_ObjetoTipo(String.valueOf(toPozo.getIdCorrPozo()), toPozo.getDescripcion()));
            }
            OrdenaListas.ordenarTO_ObjetoTipoPorId(lista, true);
        }
        return lista;
    }

    public static List<TO_ObjetoTipo> convierteListaRutaLecturaATO(List<TbRutaLectura> listaRutas) {
        List<TO_ObjetoTipo> listaLecturas = new ArrayList<TO_ObjetoTipo>(1);
        OrdenaListas.ordenarTbRutaLectura(listaRutas, true);
        for (TbRutaLectura tbRutaLectura : listaRutas) {
            if (!tbRutaLectura.getFlagHabilitado()) {
                continue;
            }
            TO_ObjetoTipo rl = new TO_ObjetoTipo("" + tbRutaLectura.getIdRutaLectura(), tbRutaLectura.getDescripcion(), "" + tbRutaLectura.getNumCorrRutaLectura());
            listaLecturas.add(rl);
        }
        return listaLecturas;
    }

    public static List<TO_ObjetoTipo> convierteListaRutaRepartoATO(List<TbRutaReparto> listaRutas) {
        List<TO_ObjetoTipo> listaLecturas = new ArrayList<TO_ObjetoTipo>(1);
        OrdenaListas.ordenarTbRutaReparto(listaRutas, true);
        for (TbRutaReparto tbRutaReparto : listaRutas) {
            if (!tbRutaReparto.getFlagHabilitado()) {
                continue;
            }
            TO_ObjetoTipo rl = new TO_ObjetoTipo("" + tbRutaReparto.getNumRutaReparto(), tbRutaReparto.getDescripcionRuta(), "" + tbRutaReparto.getIdCorrRutaReparto());
            listaLecturas.add(rl);
        }
        return listaLecturas;
    }

    public static Recaudador convierteRecaudadorATO(TbRecaudador tbRecaudador) {
        Recaudador recaudador = null;
        if (tbRecaudador != null) {
            TbCars tbCars = tbRecaudador.getTbCars();
            recaudador = new Recaudador();
            TbOficinaRecaudacion tbOficinaRecaudacion = tbRecaudador.getTbOficinaRecaudacion();
            recaudador.setNombres(tbRecaudador.getNombres());
            recaudador.setDni(tbRecaudador.getTbRecaudadorPK().getDniRecaudador());
            recaudador.setHabilitado(tbRecaudador.isFlagHabilitado());
            recaudador.setCars(tbRecaudador.getFlagCars());
            recaudador.setIdCorrCars(tbCars != null ? tbCars.getIdCorrCars() : null);
            recaudador.setAdministradorCars(tbRecaudador.getFlagAdministradorCars());
            recaudador.setIdGrupoRecaudador(tbRecaudador.getIdGrupoRecaudadorT());
            recaudador.setFlagRecaudadorElectronico(tbRecaudador.getFlagRecaudadorElectronico());
            recaudador.setIdTipoRecaudadorElectronico(tbRecaudador.getIdTipoRecaudadorElectronico());
            OficinaRecaudacion or = convierteOficinaRecaudacionATO(tbOficinaRecaudacion);
            recaudador.setOficinaRecaudacion(or);
        }
        return recaudador;
    }

    public static List<TO_Cars> convierteListaTbCarsATO(List<TbCars> listaCars) {
        List<TO_Cars> listaTO = new ArrayList<TO_Cars>();
        for (TbCars cars : listaCars) {
            listaTO.add(new TO_Cars(cars.getIdCorrCars(), cars.getNombre(),
                    cars.getFlagHabilitado() ? "SI" : "NO",
                    cars.getTbOficinaRecaudacion().getDescripcion()));
        }
        return listaTO;
    }

    public static TO_Cars convierteTbCarsATO(TbCars tbCars) {
        return new TO_Cars(tbCars.getIdCorrCars(), tbCars.getNombre(),
                tbCars.getFlagHabilitado(),
                tbCars.getTbOficinaRecaudacion().getIdCorrOficinaRecaudacion());
    }

    public static List<TO_ObjetoTipo> convierteRecaudadorATO(List<Recaudador> listaRecaudadores) {
        List<TO_ObjetoTipo> listaOT = null;
        if (listaRecaudadores != null) {
            listaOT = new ArrayList<TO_ObjetoTipo>(listaRecaudadores.size());
            for (Recaudador recaudador : listaRecaudadores) {
                TO_ObjetoTipo ot = new TO_ObjetoTipo(recaudador.getDni(), recaudador.getNombres());
                listaOT.add(ot);
            }
        }
        return listaOT;
    }

    public static ConvenioEncargatura convierteTbConvenioEncargaturaATO(TbConvenioEncargatura tbConvenioEncargatura) {
        ConvenioEncargatura convenioEncargatura = new ConvenioEncargatura();
        TbConceptos tbConceptos = tbConvenioEncargatura.getTbConceptos();
        convenioEncargatura.setDescConcepto(tbConceptos.getDescripcion());
        convenioEncargatura.setDescripcion(tbConvenioEncargatura.getDescripcion());
        convenioEncargatura.setIdConcepto(tbConceptos.getIdConcepto());
        convenioEncargatura.setIdCorrConvenioEncargatura(tbConvenioEncargatura.getIdCorrConvenioEncargatura());
        convenioEncargatura.setNumeroProyectoEps(tbConvenioEncargatura.getNumeroProyectoEps());
        return convenioEncargatura;
    }

    public static CronogramaFacturacion convierteTbCronogramaFacturacionATO(TbCronogramaFacturacion tbCronogramaFacturacion) {
        if (tbCronogramaFacturacion == null) {
            return null;
        }
        CronogramaFacturacion cf = new CronogramaFacturacion();
        cf.setAnio(tbCronogramaFacturacion.getTbCronogramaFacturacionPK().getAnio());
        cf.setMes(tbCronogramaFacturacion.getTbCronogramaFacturacionPK().getMes());
        cf.setIdProvincia(tbCronogramaFacturacion.getTbCronogramaFacturacionPK().getIdProvincia());
        cf.setIdDistrito(tbCronogramaFacturacion.getTbCronogramaFacturacionPK().getIdDistrito());
        cf.setCiclo(tbCronogramaFacturacion.getTbCronogramaFacturacionPK().getCiclo());
        cf.setFechaInicioTomaLecturas(tbCronogramaFacturacion.getFechaInicioTomaLecturas());
        cf.setFechaFinTomaLecturas(tbCronogramaFacturacion.getFechaFinTomaLecturas());
        cf.setFechaFacturacion(tbCronogramaFacturacion.getFechaFacturacion());
        cf.setFechaInicioCortes(tbCronogramaFacturacion.getFechaInicioCortes());
        cf.setFechaFinCortes(tbCronogramaFacturacion.getFechaFinCortes());
        cf.setFechaInicioCiclo(tbCronogramaFacturacion.getFechaInicioCiclo());
        cf.setFechaFinCiclo(tbCronogramaFacturacion.getFechaFinCiclo());
        cf.setFechaAcuerdo(tbCronogramaFacturacion.getFechaAcuerdo());
        cf.setFlagPendiente(tbCronogramaFacturacion.isFlagPendiente());
        cf.setFechaVencimientoRecibos(tbCronogramaFacturacion.getFechaVencimientoRecibos());
        cf.setFechaVencimientoRecibosConvenio(tbCronogramaFacturacion.getFechaVencimientoRecibosConvenio());
        cf.setFechaInicioEmisionRecibos(tbCronogramaFacturacion.getFechaInicioEmisionRecibos());
        cf.setFechaFinEmisionRecibos(tbCronogramaFacturacion.getFechaFinEmisionRecibos());
        return cf;
    }

    public static DesagueIndustrial convierteTbDesagueIndustrialATO(TbDesagueIndustrial tbDesagueIndustrial) {
        DesagueIndustrial desagueIndustrial = new DesagueIndustrial();
        desagueIndustrial.setAbreviatura(tbDesagueIndustrial.getAbreviatura());
        desagueIndustrial.setAsignacion_porcentual(tbDesagueIndustrial.getAsignacionPorcentual().doubleValue());
        desagueIndustrial.setDescripcion(tbDesagueIndustrial.getDescripcion());
        desagueIndustrial.setId_corr_desague_industrial(tbDesagueIndustrial.getIdCorrDesagueIndustrial());
        desagueIndustrial.setVma(tbDesagueIndustrial.getVma().doubleValue());
        return desagueIndustrial;
    }

    public static Supervisor convierteSupervisorATO(TbSupervisor tbSupervisor) {
        Supervisor supervisor = null;
        if (tbSupervisor != null) {
            supervisor = new Supervisor();

            TbOficinaRecaudacion tbOficinaRecaudacion = tbSupervisor.getTbOficinaRecaudacion();
            supervisor.setNombres(tbSupervisor.getNombres());
            supervisor.setDniSupervisor(tbSupervisor.getDniSupervisor());
            supervisor.setFlagHabilitado(tbSupervisor.getFlagHabilitado());
            supervisor.setFlagAdmin(tbSupervisor.isFlagAdmin());
            OficinaRecaudacion or = convierteOficinaRecaudacionATO(tbOficinaRecaudacion);
            supervisor.setOficinaRecaudacion(or);
        }
        return supervisor;
    }

    public static String convierteMedidorToAdministrarMedidorTO(
            TbSuministro suministro,
            TbMedidor medidor,
            List<TableBeanBinding_MovimientoMedidor> listMovimientos,
            List<TableBeanBinding_PruebaCMedidor> listaPruebas,
            List<TableBeanBinding_PlanMantenimientoMedidor> listaMantenimiento,
            List<TableBeanBinding_Precinto> listaPrecintos,
            List<TbProvincia> listaProvincias,
            List<TbDistrito> listaDistritos, boolean esMedidorRobado) {
        TO_AdministrarMedidor medidorTO = new TO_AdministrarMedidor();
        medidorTO.setIdDiametroT(medidor.getIdDiametroT());
        medidorTO.setIdLugarFabricacionT(medidor.getIdLugarFabricacionT());
        medidorTO.setIdCondicionIngresoT(medidor.getIdCondicionIngresoT());
        medidorTO.setIdProcedenciaT(medidor.getIdProcedenciaT());
        medidorTO.setIdDiametroT(medidor.getIdDiametroT());
        medidorTO.setIdTipoTransmisionT(medidor.getIdTipoTransmisionT());
        medidorTO.setIdTipoEsferaT(medidor.getIdTipoEsferaT());
        medidorTO.setIdSentidoFlujoT(medidor.getIdSentidoFlujoT());
        medidorTO.setIdTipoLecturaT(medidor.getIdTipoLecturaT());
        medidorTO.setIdTipoMedidorT(medidor.getIdTipoMedidorT());
        medidorTO.setIdSubtipoMedidorT(medidor.getIdSubtipoMedidorT());
        medidorTO.setIdClaseMedidorT(medidor.getIdClaseMedidorT());
        medidorTO.setIdCapacidadMedidorT(medidor.getIdCapacidadMedidorT());
        medidorTO.setIdColorMedidorT(medidor.getIdColorMedidorT());
        medidorTO.setIdMaterialMedidorT(medidor.getIdMaterialMedidorT());
        medidorTO.setAnio(medidor.getAnio());
        medidorTO.setNumPrecinto(medidor.getNumPrecinto());
        medidorTO.setIdTipoMedicionMedi(medidor.getIdTipoMedicionMedidorT());
        medidorTO.setIdMarca(medidor.getTbModeloMarca().getTbModeloMarcaPK().getIdMarca());
        medidorTO.setIdModelo(medidor.getTbModeloMarca().getTbModeloMarcaPK().getIdModelo());
        medidorTO.setFecRegistro(medidor.getFecRegistro() != null ? new Fecha(medidor.getFecRegistro()).getFecha() : "");
        medidorTO.setIdEstadoConservacionT(medidor.getIdEstadoConservacionT());
        medidorTO.setIdTipoUvmT(medidor.getIdTipoUvmT());
        medidorTO.setIdTipoCertificadoAprobacionT(medidor.getIdTipoCertificadoAprobacionT());
        medidorTO.setIdFabricanteMedidorT(medidor.getIdFabricanteMedidorT());
        medidorTO.setIdAlcanceMedidorT(medidor.getIdAlcanceMedidorT());
        medidorTO.setPmaMedidor(medidor.getPmaMedidor());
        medidorTO.setTmaMedidor(medidor.getTmaMedidor());
        medidorTO.setIdSensibilidadMedidorT(medidor.getIdSensibilidadMedidorT());
        medidorTO.setIdTipoVerificacionMedidor(medidor.getIdTipoVerificacion());
        medidorTO.setIdTipoSolicitanteVerificacionMedidor(medidor.getIdTipoSolicitanteVerificacion());
        medidorTO.setNroCertificadoVerificacion(medidor.getNroCertificadoVerificacion());
        if(medidor.getFechaVerificacion() != null) {
            Fecha fechaVerificacion = new Fecha(medidor.getFechaVerificacion());
            medidorTO.setFechaVerificacion(fechaVerificacion.getFecha());
        }
        medidorTO.setErrorRelativoQPermanente(medidor.getErrorRelativoQPermanente());
        medidorTO.setErrorRelativoQTransicion(medidor.getErrorRelativoQTransicion());
        medidorTO.setErrorRelativoQMinimo(medidor.getErrorRelativoQMinimo());
        medidorTO.setIdResultadoT(medidor.getIdResultadoT());
        //Convertir Movimientos en TO----------------------
        List<TO_TableBeanBinding_MovimientoMedidor> totemp = new ArrayList(1);
        for (TableBeanBinding_MovimientoMedidor tempmov : listMovimientos) {
            totemp.add(new TO_TableBeanBinding_MovimientoMedidor(tempmov.getNumMovimiento(), tempmov.getIdTipoMovimiento(), tempmov.getFecha(), tempmov.getIdMotivo(), tempmov.getProyecto(), tempmov.getDescartado(), tempmov.getDescTipoMovimiento()));
        }
        medidorTO.setListaMovimientos(totemp);
        //--------------------------------------------------
        //Convertir Pruebas en TO---------------------------
        List<TO_TableBeanBinding_PruebaCMedidor> totemppr = new ArrayList(1);
        for (TableBeanBinding_PruebaCMedidor temppr : listaPruebas) {
            totemppr.add(new TO_TableBeanBinding_PruebaCMedidor(
                    temppr.getNumPrueba(), temppr.getIdTipoPruebaT(),
                    temppr.getIdResultadoT(), temppr.getIdOperador(),
                    temppr.getFlagManipulado(), temppr.getFecha(), temppr.getFlagSegundaPrueba()));
        }
        medidorTO.setListaPruebas(totemppr);
        //--------------------------------------------------
        //Convertir Pruebas en TO---------------------------
        if (listaMantenimiento != null) {
            List<TO_TableBeanBinding_PlanMantenimientoMedidor> totempm = new ArrayList(1);
            for (TableBeanBinding_PlanMantenimientoMedidor temppm : listaMantenimiento) {
                totempm.add(new TO_TableBeanBinding_PlanMantenimientoMedidor(
                        temppm.getNumPlanMantenimiento(),
                        temppm.getIdTipoPlanT(),
                        temppm.getTipoPlanT(),
                        temppm.getFecha(), temppm.getCantidad(), temppm.getNumInscrip(),
                        temppm.getNombre(), temppm.isEjecutado()));
            }
            medidorTO.setListaMantenimiento(totempm);
        }
        //----------------------------------------------------
        //Convertir Precintos en TO---------------------------
        if (listaPrecintos != null) {
            List<TO_TableBeanBinding_Precinto> tempp = new ArrayList(1);
            for (TableBeanBinding_Precinto totempp : listaPrecintos) {
                tempp.add(new TO_TableBeanBinding_Precinto(totempp.getIdPrecinto(),
                        totempp.getFecha(), totempp.getMotivoCambio()));
            }
            medidorTO.setListaPrecintos(tempp);
        }
        //----------------------------------------------------
        //Agrega los Datos del Cliente
        medidorTO.setIdEstadoMedidorT(
                medidor.getIdEstadoMedidorT() == null ? ""
                : medidor.getIdEstadoMedidorT().trim().equalsIgnoreCase("01") ? "01-MEDIDOR OPERATIVO"
                : medidor.getIdEstadoMedidorT().trim().equalsIgnoreCase("02") ? "02-MEDIDOR DESCARTADO"
                : "");

        medidorTO.setUltimoCliente(
                suministro != null
                        ? (suministro.getNumInscripcion() + " -  " + suministro.getNombreTitularSuministro())
                        : "NO HAY CLIENTE ASOCIADO AL MEDIDOR");
        medidorTO.setDireccion(
                suministro != null
                        ? HelperCadenas.convierteComillasQuotHtml(suministro.getDireccionTitularSuministro()) : "NO HAY DIRECCION ASOCIADA");

        if (suministro != null) {
            for (TbProvincia provincia : listaProvincias) {
                if (provincia.getIdProvincia() == suministro.getIdProvincia()) {
                    medidorTO.setProvincia(provincia.getDescripcionProvincia());
                    break;
                }
            }
            for (TbDistrito distrito : listaDistritos) {
                if ((distrito.getTbDistritoPK().getIdProvincia() == suministro.getIdProvincia()) && (distrito.getTbDistritoPK().getIdDistrito() == suministro.getIdDistrito())) {
                    medidorTO.setDistrito(distrito.getDescripcionDistrito());
                    break;
                }
            }
        } else {
            medidorTO.setProvincia("");
            medidorTO.setDistrito("");
        }
        medidorTO.setEsMedidorRobado(esMedidorRobado);
        //----------------------------------------------------
        return JSONSerializer.toJSON(medidorTO).toString();
    }

    public static TO_MovimientoMedidor convierteMovimientoATO(TbMovimientoMedidor tbmm) {
        TO_MovimientoMedidor rpta = new TO_MovimientoMedidor();
        rpta.setIdMotivoT(tbmm.getIdMotivoT());
        rpta.setDocReferencia(tbmm.getDocReferencia());
        rpta.setFecha(new Fecha(tbmm.getFecha()).getFecha());
        rpta.setNumMovimiento(tbmm.getNumMovimiento());
        rpta.setProyecto(tbmm.getProyecto());
        rpta.setIdTipoMovimientoT(tbmm.getIdTipoMovimientoT());
        return rpta;
    }

    public static TO_HistoricoMedidor convierteHistoricoMedidorATO(TbCliente cliente, TbSuministro tb, List<TableBeanBinding_DetalleClienteMedidor> listaHistorico) {
        TO_HistoricoMedidor thm = new TO_HistoricoMedidor();
        thm.setNombre(cliente.getTbClientePK().getIdCliente() + " - " + tb.getNombreTitularSuministro());
        thm.setDireccion(HelperCadenas.convierteComillasQuotHtml(tb.getDireccionPredio()));
        thm.setCodCatastral(tb.getTbPredio().getTbManzana().getTbManzanaPK().getIdProvincia()
                + "." + tb.getTbPredio().getTbManzana().getTbManzanaPK().getIdDistrito()
                + "." + tb.getTbPredio().getTbManzana().getTbManzanaPK().getIdSectorComercial()
                + "." + tb.getTbPredio().getTbManzana().getTbManzanaPK().getIdManzana()
                + "." + tb.getTbPredio().getLote()
                + "." + tb.getTbPredio().getSublote());
        thm.setListaHistorico(listaHistorico);
        thm.setSumiActivo(tb.getHabilitado());
        return thm;
    }

    public TO_AdministrarHistoricoMedidor convierteAdministrarHistoricoMedidor(
            TbDetalleClienteMedidorHistorico tdcm, List<TbObjetoTipo> capacidad, List<TbObjetoTipo> diametro, List<TbObjetoTipo> condicion) throws Exception {

        TO_AdministrarHistoricoMedidor tahm = new TO_AdministrarHistoricoMedidor();
        TbMedidor tbm = delegateControlMedidores.buscarMedidor(tdcm.getIdMedidor());

        try {
            tahm.setEsNuevo(false);//porke resulta de una consulta
            tahm.setIdMedidor(tbm.getIdMedidor().trim());
            tahm.setFechaFabMedidor(tbm.getAnio().trim());
            tahm.setModelo(HelperCadenas.convierteComillasQuotHtml(tbm.getTbModeloMarca().getDescripcion().trim()));
            tahm.setMarca(HelperCadenas.convierteComillasQuotHtml(tbm.getTbModeloMarca().getTbMarca().getDescripcion().trim()));
            tahm.setTipoMovimiento(tdcm.getIdTipoMovT().trim());
            tahm.setTipoCaja(tdcm.getIdTipoCajaT());
            tahm.setEstadoCaja(tdcm.getIdEstadoCajaMedidorT());
            tahm.setObser(tdcm.getObservaciones());
            tahm.setRuta("" + tdcm.getRutaLectura());
            tahm.setLectura(tdcm.getLecturaInicial() != null ? tdcm.getLecturaInicial().toString() : "");
            tahm.setMotivo(tdcm.getIdMotivoT() == null ? "0" : tdcm.getIdMotivoT().trim());
            tahm.setUbicacion(tdcm.getIdUbicacionMedidorT() == null ? "-1" : tdcm.getIdUbicacionMedidorT());
            tahm.setRetirado(tdcm.getFlagDefinitivo() ? "true" : "false");
            tahm.setPuntero(tdcm.getFlagPunteroGirando() ? "true" : "false");
            tahm.setPrecinto(tdcm.getFlagPrecintoSeguridad() ? "true" : "false");
            tahm.setVisor(tdcm.getFlagVisorImposibilidadLectura() ? "true" : "false");
            for (int i = 0; i < capacidad.size(); i++) {
                if ((capacidad.get(i).getTbObjetoTipoPK().getIdObjetoTipo().equals(tbm.getIdCapacidadMedidorT()))) {
                    tahm.setCapacidad(HelperCadenas.convierteComillasQuotHtml(capacidad.get(i).getDescripcion()));
                }
            }
            for (int i = 0; i < diametro.size(); i++) {
                if ((diametro.get(i).getTbObjetoTipoPK().getIdObjetoTipo().equals(tbm.getIdDiametroT()))) {
                    tahm.setDiametro(HelperCadenas.convierteComillasQuotHtml(diametro.get(i).getDescripcion()));
                }
            }
            for (int i = 0; i < condicion.size(); i++) {
                if ((condicion.get(i).getTbObjetoTipoPK().getIdObjetoTipo().equals(tbm.getIdCondicionIngresoT()))) {
                    tahm.setCondicion("" + condicion.get(i).getDescripcion());
                }
            }
            tahm.setFechaRegistro(new helper.Fecha(tdcm.getFechaInstalacion()).getFecha());
        } catch (Exception e) {
        }
        return tahm;
    }

    public static List<DatosAdjuntosSolicitud> convierteListTbSolicitudDocumentosAdjuntos(Collection<TbSolicitudDocumentosAdjuntos> lista) {
        List<DatosAdjuntosSolicitud> listaDA = null;
        if (lista != null) {
            listaDA = new ArrayList<DatosAdjuntosSolicitud>(lista.size());
            TbSolicitudServicio tss = null;
            for (TbSolicitudDocumentosAdjuntos tda : lista) {
                if (tss == null) {
                    tss = tda.getTbSolicitudServicio();
                }
                DatosAdjuntosSolicitud da = new DatosAdjuntosSolicitud();
                Date fecha = tda.getFecha();
                if (fecha != null) {
                    da.setFecha(new Fecha(fecha).getFecha());
                }
                da.setDescripcionDato(null);
                da.setIdDato(tda.getIdSolicitudTipoDocumentoT());
                da.setLugar(tda.getLugar());
                da.setNumero(tda.getNumeroDocumento());
                da.setNumSolicitud(BigInteger.valueOf(tss.getNumSolicitud()));
                da.setFlagRecibido(tda.isFlagRecibido());
                listaDA.add(da);
            }
        }
        return listaDA;
    }

    public static List<TO_ListaTablasMantenimiento> convierteListaTablasMantenimientoATO(List<TbTablaTipo> lista) {
        List<TO_ListaTablasMantenimiento> tol = new ArrayList(1);
        TbTablaTipo aa = new TbTablaTipo();
        for (TbTablaTipo tbTablaTipo : lista) {
            tol.add(new TO_ListaTablasMantenimiento(
                    tbTablaTipo.getIdTablaTipo(),
                    tbTablaTipo.getDescripcion(),
                    tbTablaTipo.getDescCampo(),
                    tbTablaTipo.getSistema()));
        }
        return tol;
    }

    public List<TO_BuscMedi_AdminHistMed> convierteBuscarTbMedidor_AdminHisATO(List<TbMedidor> lista) throws Exception {
        List<TO_BuscMedi_AdminHistMed> tol = new ArrayList(1);
        TbTablaTipo aa = new TbTablaTipo();
        for (TbMedidor tbMedidor : lista) {
            tol.add(new TO_BuscMedi_AdminHistMed(
                    tbMedidor.getIdMedidor(),
                    tbMedidor.getAnio(),
                    tbMedidor.getIdCapacidadMedidorT(),
                    tbMedidor.getTbModeloMarca().getTbModeloMarcaPK().getIdModelo(),
                    tbMedidor.getTbModeloMarca().getTbModeloMarcaPK().getIdMarca(),
                    tbMedidor.getIdCondicionIngresoT(),
                    tbMedidor.getIdDiametroT(),
                    tbMedidor.getIdEstadoMedidorT(),
                    delegateControlMedidores.buscarSuministroAsignado(tbMedidor.getIdMedidor())));
        }
        return tol;
    }

    public static List<TO_Provincia> convierteProvinciasATO(ArrayList lista) {
        List<TO_Provincia> tol = new ArrayList(1);
        for (TbProvincia tbProvincia : (List<TbProvincia>) lista) {
            tol.add(new TO_Provincia(tbProvincia.getIdProvincia(), tbProvincia.getDescripcionProvincia()));
        }
        return tol;
    }

    public static List<TO_ObjetoTipo> convierteObjetoTipoATO(ArrayList lista) {
        return convierteObjetoTipo(lista);
    }

    public static List<TO_ObjetoTipo> convierteObjetoTipoATO(List<TbObjetoTipo> lista) {
        return convierteObjetoTipo(lista);
    }

    public static List<TO_ObjetoTipo> convierteCiiuToObjetoTipoATO(List<TbCiiu> lista) {
        List<TO_ObjetoTipo> tol = new ArrayList(1);
        for (TbCiiu tbCiiu : lista) {
            if (tbCiiu.getFlagMostrarLista()) {
                TO_ObjetoTipo tO_ObjetoTipo = new TO_ObjetoTipo(tbCiiu.getIdConjunta(), tbCiiu.getDescripcion());
                tO_ObjetoTipo.setTipo("NO");
                tol.add(tO_ObjetoTipo);
            }
        }
        return tol;
    }

    public static TO_ObjetoTipo obtenerTO_ObjetoTipoCiiu(List<TO_ObjetoTipo> lista, String idConjuntaCiiuBuscar) {
        TO_ObjetoTipo to_objetoTipociiuEncontrado = null;
        for (TO_ObjetoTipo temp : lista) {
            if (temp.getId().equals(idConjuntaCiiuBuscar)) {
                to_objetoTipociiuEncontrado = temp;
                break;
            }
        }
        return to_objetoTipociiuEncontrado;
    }

    public static List<TO_ObjetoTipo> convierteObjetoTipo(List<TbObjetoTipo> lista) {
        List<TO_ObjetoTipo> tol = new ArrayList(1);
        for (TbObjetoTipo tbObjetoTipo : lista) {
            TO_ObjetoTipo tO_ObjetoTipo = new TO_ObjetoTipo(tbObjetoTipo.getTbObjetoTipoPK().getIdObjetoTipo(), tbObjetoTipo.getDescripcion());
            tO_ObjetoTipo.setTipo(tbObjetoTipo.getAbreviatura() != null ? HelperCadenas.convierteComillasQuotHtml(tbObjetoTipo.getAbreviatura()) : "NO");
            tol.add(tO_ObjetoTipo);
        }
        return tol;
    }

    public static List<TO_ObjetoTipo> convierteTiposUvmATO(ArrayList lista) {
        List<TO_ObjetoTipo> tol = new ArrayList(1);
        for (TbUnidadVerificacionMetrologica tbUnidadVerificacionMetrologica : (List<TbUnidadVerificacionMetrologica>) lista) {
            tol.add(new TO_ObjetoTipo(tbUnidadVerificacionMetrologica.getIdCorrUvm().toString(), tbUnidadVerificacionMetrologica.getUvm() + " - " + tbUnidadVerificacionMetrologica.getDescripcionUvm()));
        }
        return tol;
    }

    public static OficinaRecaudacion convierteOficinaRecaudacionATO(TbOficinaRecaudacion tbOficinaRecaudacion) {
        OficinaRecaudacion oficinaRecaudacion = null;
        if (tbOficinaRecaudacion != null) {
            int idDistrito = tbOficinaRecaudacion.getIdDistrito();
            int idProvincia = tbOficinaRecaudacion.getIdProvincia();
            TbDistrito tbDistrito = servicioListas.buscarDistrito(idProvincia, idDistrito);
            oficinaRecaudacion = new OficinaRecaudacion();
            oficinaRecaudacion.setDescDistrito(tbDistrito.getDescripcionDistrito());
            oficinaRecaudacion.setDescProvincia(tbDistrito.getTbProvincia().getDescripcionProvincia());
            oficinaRecaudacion.setDescirpcion(tbOficinaRecaudacion.getDescripcion());
            oficinaRecaudacion.setIdDistrito(tbOficinaRecaudacion.getIdDistrito());
            oficinaRecaudacion.setIdProvincia(tbOficinaRecaudacion.getIdProvincia());
            oficinaRecaudacion.setIdOficinaRecaudacion(tbOficinaRecaudacion.getIdCorrOficinaRecaudacion());
            oficinaRecaudacion.setHabilitado(tbOficinaRecaudacion.getFlagHabilitado());
        }
        return oficinaRecaudacion;
    }

    public static List<TO_ObjetoTipo> convierteListTbOficinaRecaudacionAListObjetoTipo(List<TbOficinaRecaudacion> lista) {
        return convierteListTbOficinaRecaudacion(lista);
    }

    public static List<TO_ObjetoTipo> convierteListTbOficinaRecaudacionAListObjetoTipo(ArrayList lista) {
        return convierteListTbOficinaRecaudacion(lista);
    }

    public static List<TO_ObjetoTipo> convierteListTbOficinaRecaudacion(List<TbOficinaRecaudacion> lista) {
        List<TO_ObjetoTipo> tol = new ArrayList(1);
        for (TbOficinaRecaudacion tbOficinaRecaudacion : lista) {
            TO_ObjetoTipo tO_ObjetoTipo = new TO_ObjetoTipo(tbOficinaRecaudacion.getIdCorrOficinaRecaudacion().toString(), tbOficinaRecaudacion.getDescripcion());
            tol.add(tO_ObjetoTipo);
        }
        return tol;
    }

    public static List<TO_ObjetoTipo> convierteListTbCarsATO(List<TbCars> lista) {
        List<TO_ObjetoTipo> lCars = new ArrayList<TO_ObjetoTipo>();
        for (TbCars car : lista) {
            lCars.add(new TO_ObjetoTipo(car.getIdCorrCars().toString(), car.getNombre()));
        }
        return lCars;
    }

//    public static List<TO_ObjetoTipo> convierteCategoriaATO(List<TbCategoria> lista) {
//        return convierteCategoria(lista);
//    }
//    public static List<TO_ObjetoTipo> convierteCategoriaATO(ArrayList lista) {
//        return convierteCategoria(lista);
//    }
    public static List<TO_ObjetoTipo> convierteCategoriaATO(List<TbCategoria> lista) {
        List<TO_ObjetoTipo> tol = new ArrayList(1);
        for (TbCategoria temp : lista) {
            TO_ObjetoTipo tot = new TO_ObjetoTipo(temp.getIdCorrCategoria().toString(), temp.getDescripcionCategoria(), temp.getAbreviatura());
            tol.add(tot);
        }
        return tol;
    }

    public static TO_ObjetoTipo convierteCategoriaATO(TbCategoria tbCategoria) {
        TO_ObjetoTipo tot = new TO_ObjetoTipo(tbCategoria.getIdCorrCategoria().toString(), tbCategoria.getDescripcionCategoria(), tbCategoria.getAbreviatura());
        return tot;
    }

    // Para listas vacias debe haber metodo con parametro ArrayList. En ServicioListas todas son ArrayList
    public static List<TO_ObjetoTipo> convierteTbNotificadorATO(ArrayList lista) {
        return convierteTbNotificadorAListaObjetoTipo(lista);
    }

    public static List<TO_ObjetoTipo> convierteTbNotificadorATO(List<TbNotificador> lista) {
        return convierteTbNotificadorAListaObjetoTipo(lista);
    }

    public static List<TO_ObjetoTipo> convierteTbEncuestadorATO(List<TbEncuestador> lista) {
        return convierteTbEncuestadorAListaObjetoTipo(lista);
    }

    public static List<TO_ObjetoTipo> convierteTbSupervisorEncuestaATO(List<TbSupervisorEncuesta> lista) {
        return convierteTbSupervisorEncuestaAListaObjetoTipo(lista);
    }

    public static List<TO_ObjetoTipo> convierteTbNotificadorAListaObjetoTipo(List<TbNotificador> lista) {
        List<TO_ObjetoTipo> tol = new ArrayList(1);
        for (TbNotificador temp : lista) {
            TO_ObjetoTipo tot = new TO_ObjetoTipo(temp.getTbNotificadorPK().getIdNotificador(), temp.getNombreNotificador(), null, String.valueOf(temp.getIdProvincia()));
            tol.add(tot);
        }
        return tol;
    }

    public static List<TO_ObjetoTipo> convierteTbEncuestadorAListaObjetoTipo(List<TbEncuestador> lista) {
        List<TO_ObjetoTipo> tol = new ArrayList(1);
        for (TbEncuestador temp : lista) {
            TO_ObjetoTipo tot = new TO_ObjetoTipo(temp.getTbEncuestadorPK().getIdEncuestador(), temp.getNombreEncuestador(), null, String.valueOf(temp.getIdProvincia()));
            tol.add(tot);
        }
        return tol;
    }

    public static List<TO_ObjetoTipo> convierteTbSupervisorEncuestaAListaObjetoTipo(List<TbSupervisorEncuesta> lista) {
        List<TO_ObjetoTipo> tol = new ArrayList(1);
        for (TbSupervisorEncuesta temp : lista) {
            TO_ObjetoTipo tot = new TO_ObjetoTipo(temp.getTbSupervisorEncuestaPK().getIdSupervisorEncuesta(), temp.getNombreSupervisorEncuesta(), null, String.valueOf(temp.getIdProvincia()));
            tol.add(tot);
        }
        return tol;
    }

    public static List<TO_ObjetoTipo> convierteConvenioEncargadoATO(ArrayList lista) {
        List<TO_ObjetoTipo> tol = new ArrayList(1);
        for (ConvenioEncargatura temp : (List<ConvenioEncargatura>) lista) {
            TO_ObjetoTipo tot = new TO_ObjetoTipo(temp.getIdCorrConvenioEncargatura().toString(), temp.getDescripcion());
            tol.add(tot);
        }
        return tol;
    }

    public static List<TO_ObjetoTipo> convierteDesagueIndustrialATO(ArrayList lista) {
        List<TO_ObjetoTipo> tol = new ArrayList(1);
        for (DesagueIndustrial temp : (List<DesagueIndustrial>) lista) {
            TO_ObjetoTipo tot = new TO_ObjetoTipo(temp.getId_corr_desague_industrial().toString(), temp.getDescripcion());
            tol.add(tot);
        }
        return tol;
    }

    public static List<TO_ObjetoTipo> convierteMarcaATO(ArrayList lista) {
        List<TO_ObjetoTipo> tol = new ArrayList(1);
        for (TbMarca temp : (List<TbMarca>) lista) {
            TO_ObjetoTipo tot = new TO_ObjetoTipo(temp.getIdMarca(), temp.getDescripcion());
            tol.add(tot);
        }
        return tol;
    }

    public static List<TO_ObjetoTipo> convierteMaterialConexionATO(ArrayList lista) {
        List<TO_ObjetoTipo> tol = new ArrayList(1);
        for (TbMaterialConexion temp : (List<TbMaterialConexion>) lista) {
            TO_ObjetoTipo tot = new TO_ObjetoTipo("" + temp.getIdMaterialConexion(), temp.getDescripcionMaterialConexion(), temp.getUnimedMaterialConexion());
            tol.add(tot);
        }
        return tol;
    }

    public static String convierteSuministroToAdministrarSuministroTO(TbSuministro suministro, List<TbUnidadUso> listUnidadUso, List<TbSuministroTitular> listaSumiUsuario, TbConexionAgua tbConexionAgua, TbConexionDesague tbConexionDesague, ServicioDescObjetoTipo sdot) {
        TO_AdministrarSuministro suministroTO = new TO_AdministrarSuministro();
        suministroTO.setNumInscripcion(suministro.getNumInscripcion());
        suministroTO.setProvincia(suministro.getIdProvincia());
        suministroTO.setDistrito(suministro.getIdDistrito());
        suministroTO.setIdOrigen(suministro.getIdOrigenT());
        suministroTO.setIdTipoSumi(suministro.getIdTipoSuministroT());
        suministroTO.setIdTipoServ(suministro.getIdTipoServicioT());
        suministroTO.setDirReparto(suministro.getDireccionRepartoRecibo());
        suministroTO.setNumInscripcionPadre(suministro.getNumInscripcionPadre().longValue());
        suministroTO.setIdSector(suministro.getIdSector());
        suministroTO.setIdMzn(suministro.getIdManzana());
        suministroTO.setLote(suministro.getLote());
        suministroTO.setSubLote(suministro.getSublote());
        suministroTO.setNumUnidadesUso(suministro.getNumUnidades());
        suministroTO.setDirPredio(suministro.getDireccionPredio());
        suministroTO.setFechaRegistro(new Fecha(suministro.getFechaRegistro()).getFecha());
        suministroTO.setHabilitado(suministro.getHabilitado());
        suministroTO.setNumConexSecun(suministro.getNumConexionesSecundarias());
        suministroTO.setDireClientUlt(suministro.getDireccionTitularSuministro());
        suministroTO.setNombClientUlt(suministro.getNombreTitularSuministro());
        suministroTO.setIdPredio(suministro.getTbPredio().getNumPredio());
        suministroTO.setNumContrato(suministro.getTbContratoSuministro() != null ? suministro.getTbContratoSuministro().getIdCorrNumContrato() : null);
        suministroTO.setCodCatastral(suministro.getIdProvincia() + "-" + suministro.getIdDistrito() + "-" + suministro.getIdSector() + "-" + suministro.getIdManzana() + "-" + suministro.getLote() + "-" + suministro.getSublote());
        //Convertir UnidadesUso en TO----------------------
        List<TO_TableBeanBinding_UnidadUso> totemp = new ArrayList(1);
        for (TbUnidadUso tempUni : listUnidadUso) {
            TO_TableBeanBinding_UnidadUso toUnidadUso;
            String idCiiu = tempUni.getIdCiiuT() != null ? tempUni.getIdCiiuT() : "";
            String idTipoConsumo = tempUni.getIdTipoConsumoT() != null ? tempUni.getIdTipoConsumoT() : "";
//            int idAmbito = tempUni.getTbSubcategoria().getTbCategoria().getTbCategoriaPK().getIdAmbitoT();
//            toUnidadUso = new TO_TableBeanBinding_UnidadUso(tempUni.getNumUnidadUso(), tempUni.getTbSuministro().getNumInscripcion(), idAmbito, tempUni.getTbSubcategoria().getTbCategoria().getTbCategoriaPK().getIdCategoriaT(), tempUni.getTbSubcategoria().getIdSubcategoria(), tempUni.getAforo(), tempUni.getProrrateo(), idTipoConsumo, idCiiu, tempUni.getIdProvincia(), tempUni.getIdDistrito(), tempUni.getTbSubcategoria() != null ? tempUni.getTbSubcategoria().getTbCategoria().getDescripcionCategoria() : "", tempUni.getTbSubcategoria() != null ? tempUni.getTbSubcategoria().getDescripcionSubcategoria() : "", tempUni.getVigente(), tempUni.getTbSuministro() != null ? tempUni.getTbSuministro().getNombreTitularSuministro() : "");//tempUni.getVigente()!=null?tempUni.getVigente():false
//            toUnidadUso.setDescCIIU(sdot.getDescObjeto(NombreTabla.ciiu_facturacion, idCiiu));
//            toUnidadUso.setDescAmbito(sdot.getDescObjeto(NombreTabla.ambito_facturacion, String.valueOf(idAmbito)));
//            toUnidadUso.setDescTipoConsumo(sdot.getDescObjeto(NombreTabla.tipo_consumo_facturacion, idTipoConsumo));
//            totemp.add(toUnidadUso);
        }
        suministroTO.setListaUnidadUsos(totemp);
        //--------------------------------------------------
        //Convertir SuministroUsuario en TO---------------------------
        List<TO_TableBeanBinding_SumiUsuario> totempsumUsu = new ArrayList(1);
        for (TbSuministroTitular temppr : listaSumiUsuario) {
            TO_TableBeanBinding_SumiUsuario toSumiUsuario;
            String idTipoResponsable = temppr.getIdTipoResponsableT() != null ? temppr.getIdTipoResponsableT() : "";
            String idTipoDocumento = temppr.getTbCliente() != null ? temppr.getTbCliente().getTbClientePK().getIdTipoDocumentoT() : "";
            toSumiUsuario = new TO_TableBeanBinding_SumiUsuario(temppr.getIdCorrDetalleSuministroUsuario(), temppr.getIdProvincia(), temppr.getIdDistrito(), idTipoResponsable, temppr.getHabilitado(), temppr.getFechaAlta() != null ? new Fecha(temppr.getFechaAlta()).getFecha() : "", temppr.getFechaBaja() != null ? new Fecha(temppr.getFechaBaja()).getFecha() : "", temppr.getTbSuministro().getNumInscripcion(), temppr.getTbCliente() != null ? temppr.getTbCliente().getTbClientePK().getIdCliente() : "", temppr.getTbCliente() != null ? temppr.getTbCliente().getNombreCliente() : "", temppr.getTbCliente() != null ? temppr.getTbCliente().getTbClienteDireccion().getDireccion() : "", temppr.getTbCliente() != null ? temppr.getTbCliente().getEmailCliente() : "", temppr.getTbCliente() != null ? temppr.getTbCliente().getTelefonoCliente() : "", idTipoDocumento, temppr.getTbCliente() != null ? temppr.getTbCliente().getTbClientePK().getIdCliente() : "");
            toSumiUsuario.setDescTipoDocumento(sdot.getDescObjeto(NombreTabla.tipo_documento, idTipoDocumento));
            toSumiUsuario.setDescTipoResponsable(sdot.getDescObjeto(NombreTabla.tipo_responsable, idTipoResponsable));
            totempsumUsu.add(toSumiUsuario);
        }
        suministroTO.setListaSumiUsu(totempsumUsu);
        //--------------------------------------------------
        //Convertir TbConexionAgua en TO---------------------------
        TO_ConexionAgua totempm;
        if (tbConexionAgua != null) {
            totempm = new TO_ConexionAgua(tbConexionAgua.getNumInscripcion(), tbConexionAgua.getFechaConagua() != null ? new Fecha(tbConexionAgua.getFechaConagua()).getFecha() : "", tbConexionAgua.getIdSituacionConaguaT(), tbConexionAgua.getIdCaracteristicaAguaT(), tbConexionAgua.getIdMaterialConaguaT(), tbConexionAgua.getIdDiametroRedAguaT(), tbConexionAgua.getLongitudConagua(), tbConexionAgua.getIdMaterialCajaAguaT(), tbConexionAgua.getIdUbicacionCajaAguaT(), tbConexionAgua.getIdDiametroConaguaT(), tbConexionAgua.getIdTipoAbastecimientoAguaT(), tbConexionAgua.getIdEntidadEjecutoraT(), tbConexionAgua.getTbSectorAgua() != null ? tbConexionAgua.getTbSectorAgua().getTbSectorAguaPK().getNumSectorAgua() : -1);
        } else {
            totempm = new TO_ConexionAgua();
        }
        suministroTO.setTo_ConexAgua(totempm);
        //----------------------------------------------------
        //Convertir TbConexionDesague en TO---------------------------
        TO_ConexionDesague tempp;
        if (tbConexionDesague != null) {
            tempp = new TO_ConexionDesague(tbConexionDesague.getNumInscripcion(), tbConexionDesague.getIdSituacionCodesaT(), tbConexionDesague.getFechaCodesa() != null ? new Fecha(tbConexionDesague.getFechaCodesa()).getFecha() : "", tbConexionDesague.getIdCaracteristicaDesagueT(), tbConexionDesague.getIdDiametroRedColectoraT(), tbConexionDesague.getLongitudCodesa(), tbConexionDesague.getIdMaterialCajaDesagueT(), tbConexionDesague.getIdUbicacionCajaDesagueT(), tbConexionDesague.getIdMaterialDesagueT(), tbConexionDesague.getIdTipoDesagueT(), tbConexionDesague.getIdDiametroCodesaT(), tbConexionDesague.getIdTipoDesechoT(), tbConexionDesague.getIdEntidadEjecutoraT(), tbConexionDesague.getTbSectorDesague() != null ? tbConexionDesague.getTbSectorDesague().getTbSectorDesaguePK().getNumSectorDesague() : -1);
        } else {
            tempp = new TO_ConexionDesague();
        }
        suministroTO.setTo_ConexDesague(tempp);

        TbPredio predio = suministro.getTbPredio();
        TbPredioDireccion tbDireccion = predio.getTbPredioDireccion();
        TO_PredioDireccion toDireccion = null;
        if (tbDireccion != null) {
            toDireccion = new TO_PredioDireccion();
            toDireccion.setIdProvincia(tbDireccion.getIdProvincia());
            toDireccion.setIdDistrito(tbDireccion.getIdDistrito());

            TbVia via = tbDireccion.getTbVia();
            TbZona zona = tbDireccion.getTbZona();

            toDireccion.setNumVia(via.getNumVia());
            toDireccion.setDescVia(via.getDescripcionVia());
            toDireccion.setTipoVia(via.getIdTipoViaT());

            toDireccion.setNumZona(zona.getNumZona());
            toDireccion.setDescZona(zona.getDescripcionZona());
            toDireccion.setTipoZona(zona.getIdTipoZonaT());

            toDireccion.setManzana(tbDireccion.getManzana());
            toDireccion.setLote(tbDireccion.getLote());
            toDireccion.setPiso(tbDireccion.getPiso());
        }
        // suministro.get.
        List<TO_Predio> lisPredio = new ArrayList(1);
        TO_Predio toPredio = new TO_Predio(predio.getNumPredio(), predio.getTbManzana() != null ? predio.getTbManzana().getTbSectorComercial().getTbSectorComercialPK().getIdSectorComercial() : null, predio.getTbManzana() != null ? predio.getTbManzana().getTbManzanaPK().getIdManzana() : null, predio.getLote(), predio.getSublote(), predio.getTbManzana() != null ? predio.getTbManzana().getTbManzanaPK().getIdProvincia() : null, predio.getTbManzana() != null ? predio.getTbManzana().getTbManzanaPK().getIdDistrito() : null, predio.getDireccionPredioConjunta(), predio.getIdEstadoPredioT(), predio.getTbPredioDireccion() != null ? predio.getTbPredioDireccion().getTbVia().getNumVia() : -1, predio.getTbPredioDireccion() != null ? predio.getTbPredioDireccion().getTbZona().getNumZona() : -1);
        toPredio.setTo_PredioDireccion(toDireccion);

        lisPredio.add(toPredio);
        suministroTO.setListaPredios(lisPredio);
        return JSONSerializer.toJSON(suministroTO).toString();
    }

    public static TO_TableBeanBinding_UnidadUso convierteUnidadUsoATO(TbUnidadUso uniUso, ServicioDescObjetoTipo sdot) {
        TO_TableBeanBinding_UnidadUso tol = null;
//        TbUnidadUso tempUni = uniUso;
//        String idCiiu = tempUni.getIdCiiuT() != null ? tempUni.getIdCiiuT() : "";
//        String idTipoConsumo = tempUni.getIdTipoConsumoT() != null ? tempUni.getIdTipoConsumoT() : "";
//        int idAmbito = tempUni.getTbSubcategoria().getTbCategoria().getTbCategoriaPK().getIdAmbitoT();
//        tol = new TO_TableBeanBinding_UnidadUso(tempUni.getNumUnidadUso(), tempUni.getTbSuministro().getNumInscripcion(), idAmbito, tempUni.getTbSubcategoria().getTbCategoria().getTbCategoriaPK().getIdCategoriaT(), tempUni.getTbSubcategoria().getIdSubcategoria(), tempUni.getAforo(), tempUni.getProrrateo(), idTipoConsumo, idCiiu, tempUni.getIdProvincia(), tempUni.getIdDistrito(), tempUni.getTbSubcategoria() != null ? tempUni.getTbSubcategoria().getTbCategoria().getDescripcionCategoria() : "", tempUni.getTbSubcategoria() != null ? tempUni.getTbSubcategoria().getDescripcionSubcategoria() : "",/* tempUni.getVigente() != null ? */ tempUni.getVigente() /*: false*/, tempUni.getTbSuministro() != null ? tempUni.getTbSuministro().getNombreTitularSuministro() : "");
//        tol.setDescCIIU(sdot.getDescObjeto(NombreTabla.ciiu_facturacion, idCiiu));
//        tol.setDescAmbito(sdot.getDescObjeto(NombreTabla.ambito_facturacion, String.valueOf(idAmbito)));
//        tol.setDescTipoConsumo(sdot.getDescObjeto(NombreTabla.tipo_consumo_facturacion, idTipoConsumo));
        return tol;
    }

    public static TO_AdministrarSuministro convierteSuministroUnidadUsoATO(TbSuministro tb, List<TO_TableBeanBinding_UnidadUso> listaUnidadUso) {
        TO_AdministrarSuministro thm = new TO_AdministrarSuministro();
        thm.setNombClientUlt(tb.getNombreTitularSuministro());
        thm.setDireClientUlt(HelperCadenas.convierteComillasQuotHtml(tb.getDireccionTitularSuministro()));
        thm.setCodCatastral(tb.getTbPredio().getTbManzana().getTbManzanaPK().getIdProvincia()
                + "-" + tb.getTbPredio().getTbManzana().getTbManzanaPK().getIdDistrito()
                + "-" + tb.getTbPredio().getTbManzana().getTbManzanaPK().getIdSectorComercial()
                + "-" + tb.getTbPredio().getTbManzana().getTbManzanaPK().getIdManzana()
                + "-" + tb.getTbPredio().getLote()
                + "-" + tb.getTbPredio().getSublote());
        thm.setProvincia(tb.getIdProvincia());
        thm.setDistrito(tb.getIdDistrito());
        thm.setListaUnidadUsos(listaUnidadUso);

        return thm;
    }

    public static String conviertePredioATO(TbPredio predio) {
        String respuesta = "";
        TO_Predio tol = null;
        try {
            TO_PredioComplementario to_PredioComplementario;
            TO_PredioDireccion to_Direccion;
            int numZona = -1;
            int numVia = -1;
            if (predio.getTbPredioDireccion() != null) {
                if (predio.getTbPredioDireccion().getTbVia() != null) {
                    numVia = predio.getTbPredioDireccion().getTbVia().getNumVia();
                }
                if (predio.getTbPredioDireccion().getTbZona() != null) {
                    numZona = predio.getTbPredioDireccion().getTbZona().getNumZona();
                }
            }
            tol = new TO_Predio(predio.getNumPredio(), predio.getTbManzana() != null ? predio.getTbManzana().getTbSectorComercial().getTbSectorComercialPK().getIdSectorComercial() : null, predio.getTbManzana() != null ? predio.getTbManzana().getTbManzanaPK().getIdManzana() : null, predio.getLote(), predio.getSublote(), predio.getTbManzana() != null ? predio.getTbManzana().getTbManzanaPK().getIdProvincia() : null, predio.getTbManzana() != null ? predio.getTbManzana().getTbManzanaPK().getIdDistrito() : null, HelperCadenas.convierteComillasQuotHtml(predio.getDireccionPredioConjunta()), predio.getIdEstadoPredioT(), numVia, numZona);
            tol.setIdTipoConstruccion(predio.getIdTipoConstruccionT());
            tol.setFlagConexionAgua(predio.getFlagConexionAgua());
            tol.setFlagConexionDesague(predio.getFlagConexionDesague());
            tol.setIdOrigenCoaguaFisicaT(predio.getIdOrigenCoaguaFisicaT());
            tol.setIdOrigenCodesaFisicaT(predio.getIdOrigenCodesaFisicaT());
            tol.setIdCorrProyectoCoagua(predio.getTbProyectoConexionesAgua() != null ? predio.getTbProyectoConexionesAgua().getIdCorrProyectoConexiones() : null);
            tol.setIdCorrProyectoCodesa(predio.getTbProyectoConexionesDesague() != null ? predio.getTbProyectoConexionesDesague().getIdCorrProyectoConexiones() : null);
            tol.setNumSuministroElectrico(predio.getNumSuministroElectrico());
            tol.setNumFactibilidad(predio.getTbFactibilidad() != null ? predio.getTbFactibilidad().getNumFactibilidad().toString() : "");
            String sumin = delegateCatastro.buscarSuministro_Predio_AP_Cat(predio.getNumPredio());
            if (sumin.length() > 0) {
                tol.setSuministro(sumin);
            } else {
                tol.setSuministro("SUMINISTRO NO ASIGNADO");
            }

            if (predio.getTbPredioDireccion() != null) {
                TbPredioDireccion tbDireccion = predio.getTbPredioDireccion();
                to_Direccion = new TO_PredioDireccion(tbDireccion.getNumPredio(), tbDireccion.getIdProvincia(), tbDireccion.getIdDistrito(), tbDireccion.getTbZona() != null ? tbDireccion.getTbZona().getNumZona() : -1, tbDireccion.getTbVia() != null ? tbDireccion.getTbVia().getNumVia() : -1, tbDireccion.getTbZona() != null ? tbDireccion.getTbZona().getIdZona() : -1, tbDireccion.getTbVia() != null ? tbDireccion.getTbVia().getIdVia() : -1, tbDireccion.getNumero(), tbDireccion.getLote(), tbDireccion.getPiso(), HelperCadenas.convierteComillasQuotHtml(tbDireccion.getManzana()), HelperCadenas.convierteComillasQuotHtml(tbDireccion.getReferencia() != null ? tbDireccion.getReferencia() : ""));
                to_Direccion.setNumDepartamento(tbDireccion.getNroDepartamento() != null ? tbDireccion.getNroDepartamento() : "");
                tol.setTo_PredioDireccion(to_Direccion);
            }
            if (predio.getTbPredioComplementario() != null) {
                TbPredioComplementario tbPredioComplementario = predio.getTbPredioComplementario();
                to_PredioComplementario = new TO_PredioComplementario(tbPredioComplementario.getNumPredio(), tbPredioComplementario.getTbPredio().getTbPredioDireccion().getIdProvincia(), tbPredioComplementario.getTbPredio().getTbPredioDireccion().getIdDistrito(), tbPredioComplementario.getIdTipoPropiedadT(), tbPredioComplementario.getIdTipoMaterialConstruccionT(), tbPredioComplementario.getIdTipoPiscinaT(), tbPredioComplementario.getIdTipoReservorioT(), tbPredioComplementario.getFrentera(), tbPredioComplementario.getAreaLote(), tbPredioComplementario.getAreaConstruida(), tbPredioComplementario.getIdTipoMaterialConstruccionT(), tbPredioComplementario.getIdTipoColectorDesT(), tbPredioComplementario.getNumPisos(), tbPredioComplementario.getPoseeJardin(), tbPredioComplementario.getFlagHabitado());
                to_PredioComplementario.setNumHabitantes(tbPredioComplementario.getNumHabitantes());
                to_PredioComplementario.setIdTipoHuertoJardinT(tbPredioComplementario.getIdTipoHuertoJardinT());
                to_PredioComplementario.setIdSituacionPredioT(tbPredioComplementario.getIdSituacionPredioT());
                to_PredioComplementario.setFlagTienePista(tbPredioComplementario.getFlagTienePista());
                to_PredioComplementario.setIdTipoMaterialPistaT(tbPredioComplementario.getIdTipoMaterialPistaT());
                to_PredioComplementario.setFlagTieneVereda(tbPredioComplementario.getFlagTieneVereda());
                to_PredioComplementario.setIdNivelPresionT(tbPredioComplementario.getIdNivelPresionT());
                to_PredioComplementario.setFlagConexionAguaInterior(tbPredioComplementario.getFlagConexionAguaInterior());
                to_PredioComplementario.setFlagConexionDesagueInterior(tbPredioComplementario.getFlagConexionDesagueInterior());
                to_PredioComplementario.setFlagCasaSirveNegocio(tbPredioComplementario.getFlagCasaSirveNegocio());
                to_PredioComplementario.setFlagAreaNegocioPuntoAgua(tbPredioComplementario.getFlagAreaNegocioPuntoAgua());
                tol.setTo_PredioComplementario(to_PredioComplementario);
            }
        } catch (Exception e) {
            verlog.warn(e.getMessage(), e);
        } finally {
            //System.out.println("XXX XXX " + JSONSerializer.toJSON(tol).toString());
            JsonConfig x = new JsonConfig();
            x.registerDefaultValueProcessor(Integer.class, new DefaultValueProcessor() {

                @Override
                public Object getDefaultValue(Class type) {
                    return "";
                }
            });
            respuesta = JSONSerializer.toJSON(tol, x).toString();
            return respuesta;
        }
    }

    public static TO_AdministrarSuministro convierteSuministroSumiUsuarioATO(TbSuministro tbSuministro, List<TO_TableBeanBinding_SumiUsuario> listaSumiUso, ServicioListas servicioListas) throws Exception {
        TO_AdministrarSuministro thm = new TO_AdministrarSuministro();
        thm.setNombClientUlt(tbSuministro.getNombreTitularSuministro());

        thm.setCodCatastral(tbSuministro.getIdProvincia()
                + "." + tbSuministro.getIdDistrito()
                + "." + tbSuministro.getIdSector()
                + "." + tbSuministro.getIdManzana()
                + "." + tbSuministro.getLote()
                + "." + tbSuministro.getSublote());
        thm.setProvincia(tbSuministro.getIdProvincia());
        thm.setDistrito(tbSuministro.getIdDistrito());
        thm.setNumInscripcion(tbSuministro.getNumInscripcion());
        thm.setNombDistrito(servicioListas.buscarDistrito(tbSuministro.getIdProvincia(), tbSuministro.getIdDistrito()).getDescripcionDistrito());
        thm.setNombProvincia(servicioListas.buscarProvincia(tbSuministro.getIdProvincia()).getDescripcionProvincia());
        thm.setDirPredio(HelperCadenas.convierteComillasQuotHtml(tbSuministro.getDireccionPredio()) + ", " + thm.getNombDistrito() + "-" + thm.getNombProvincia());
        thm.setHabilitado(tbSuministro.getHabilitado());
        thm.setIdTipoSumi(tbSuministro.getIdTipoSuministroT().trim());
        thm.setListaSumiUsu(listaSumiUso);
        return thm;
    }

    public static TO_TableBeanBinding_SumiUsuario convierteSuministroUsuarioATO(TbSuministroTitular tbSuministroUsuario, ServicioDescObjetoTipo sdot) {
        TO_TableBeanBinding_SumiUsuario tol;
        TbSuministroTitular temppr = tbSuministroUsuario;
        String idTipoResponsable = temppr.getIdTipoResponsableT() != null ? temppr.getIdTipoResponsableT() : "";
        String idTipoDocumento = temppr.getTbCliente() != null ? temppr.getTbCliente().getTbClientePK().getIdTipoDocumentoT() : "";
        tol = new TO_TableBeanBinding_SumiUsuario(temppr.getIdCorrDetalleSuministroUsuario(), temppr.getIdProvincia(), temppr.getIdDistrito(), idTipoResponsable, temppr.getHabilitado(), temppr.getFechaAlta() != null ? new Fecha(temppr.getFechaAlta()).getFecha() : "", temppr.getFechaBaja() != null ? new Fecha(temppr.getFechaBaja()).getFecha() : "", temppr.getTbSuministro().getNumInscripcion(), temppr.getTbCliente() != null ? temppr.getTbCliente().getTbClientePK().getIdCliente() : "", temppr.getTbCliente() != null ? temppr.getTbCliente().getNombreCliente() : "", temppr.getTbCliente() != null ? temppr.getTbCliente().getTbClienteDireccion().getDireccion() : "", temppr.getTbCliente() != null ? temppr.getTbCliente().getEmailCliente() : "", temppr.getTbCliente() != null ? temppr.getTbCliente().getTelefonoCliente() : "", idTipoDocumento, temppr.getTbCliente() != null ? temppr.getTbCliente().getTbClientePK().getIdCliente() : "");
        tol.setDescTipoDocumento(sdot.getDescObjeto(NombreTabla.tipo_documento, idTipoDocumento));
        tol.setDescTipoResponsable(sdot.getDescObjeto(NombreTabla.tipo_responsable, idTipoResponsable));
        if (temppr.getTbSuministro() != null) {
            TbPredio tbPredio = temppr.getTbSuministro().getTbPredio();
            if (tbPredio != null) {
                TbPredioDireccion tbDireccion = tbPredio.getTbPredioDireccion();
                if (tbDireccion != null) {
                    tol.setIdZona(tbDireccion.getIdZona());
                    tol.setIdVia(tbDireccion.getIdVia());
                    tol.setManzana(tbDireccion.getManzana());
                }
                tol.setIdLote(tbPredio.getLote());
                tol.setIdSubLote(tbPredio.getSublote());
                tol.setIdPredio(tbPredio.getNumPredio());
            }
        }
        return tol;
    }

    public static List<TO_TableBeanBinding_SumiUsuario> convierteListaSuministroUsuarioATO(List<TbSuministroTitular> tbSuministroUsuario, ServicioDescObjetoTipo sdot) {
        List<TO_TableBeanBinding_SumiUsuario> tol = new ArrayList(1);
        for (TbSuministroTitular temppr : tbSuministroUsuario) {
            TO_TableBeanBinding_SumiUsuario toSumiUsuario;
            String idTipoResponsable = temppr.getIdTipoResponsableT() != null ? temppr.getIdTipoResponsableT() : "";
            String idTipoDocumento = temppr.getTbCliente() != null ? temppr.getTbCliente().getTbClientePK().getIdTipoDocumentoT() : "";
            toSumiUsuario = new TO_TableBeanBinding_SumiUsuario(temppr.getIdCorrDetalleSuministroUsuario(), temppr.getIdProvincia(), temppr.getIdDistrito(), idTipoResponsable, temppr.getHabilitado(), temppr.getFechaAlta() != null ? new Fecha(temppr.getFechaAlta()).getFecha() : "", temppr.getFechaBaja() != null ? new Fecha(temppr.getFechaBaja()).getFecha() : "", temppr.getTbSuministro().getNumInscripcion(), temppr.getTbCliente() != null ? temppr.getTbCliente().getTbClientePK().getIdCliente() : "", temppr.getTbCliente() != null ? temppr.getTbCliente().getNombreCliente() : "", temppr.getTbCliente() != null ? temppr.getTbCliente().getTbClienteDireccion().getDireccion() : "", temppr.getTbCliente() != null ? temppr.getTbCliente().getEmailCliente() : "", temppr.getTbCliente() != null ? temppr.getTbCliente().getTelefonoCliente() : "", idTipoDocumento, temppr.getTbCliente() != null ? temppr.getTbCliente().getTbClientePK().getIdCliente() : "");
            toSumiUsuario.setDescTipoDocumento(sdot.getDescObjeto(NombreTabla.tipo_documento, idTipoDocumento));
            toSumiUsuario.setDescTipoResponsable(sdot.getDescObjeto(NombreTabla.tipo_responsable, idTipoResponsable));
            tol.add(toSumiUsuario);
        }
        return tol;
    }

    public static List<TO_TableBeanBinding_UnidadUso> convierteListaUnidadesUsoATO(List<TbUnidadUso> tbUnidadUso, ServicioDescObjetoTipo sdot) {
        List<TO_TableBeanBinding_UnidadUso> tol = new ArrayList(1);
        for (TbUnidadUso tempUni : tbUnidadUso) {
//            TO_TableBeanBinding_UnidadUso toUnidadUso;
//            String idCiiu = tempUni.getIdCiiuT() != null ? tempUni.getIdCiiuT() : "";
//            String idTipoConsumo = tempUni.getIdTipoConsumoT() != null ? tempUni.getIdTipoConsumoT() : "";
//            int idAmbito = tempUni.getTbSubcategoria().getTbCategoria().getTbCategoriaPK().getIdAmbitoT();
//            toUnidadUso = new TO_TableBeanBinding_UnidadUso(tempUni.getNumUnidadUso(), tempUni.getTbSuministro().getNumInscripcion(), idAmbito, tempUni.getTbSubcategoria().getTbCategoria().getTbCategoriaPK().getIdCategoriaT(), tempUni.getTbSubcategoria().getIdSubcategoria(), tempUni.getAforo(), tempUni.getProrrateo(), idTipoConsumo, idCiiu, tempUni.getIdProvincia(), tempUni.getIdDistrito(), tempUni.getTbSubcategoria() != null ? tempUni.getTbSubcategoria().getTbCategoria().getDescripcionCategoria() : "", tempUni.getTbSubcategoria() != null ? tempUni.getTbSubcategoria().getDescripcionSubcategoria() : "", tempUni.getVigente(), tempUni.getTbSuministro() != null ? tempUni.getTbSuministro().getNombreTitularSuministro() : "");//tempUni.getVigente()!=null?tempUni.getVigente():false,   mmm Todo lo comentado era tod lo anterior antes de ser migrado a remodelado
//            toUnidadUso.setDescCIIU(sdot.getDescObjeto(NombreTabla.ciiu_facturacion, idCiiu));
//            toUnidadUso.setDescAmbito(sdot.getDescObjeto(NombreTabla.ambito_facturacion, String.valueOf(idAmbito)));
//            toUnidadUso.setDescTipoConsumo(sdot.getDescObjeto(NombreTabla.tipo_consumo_facturacion, idTipoConsumo));
//            tol.add(toUnidadUso);
        }
        return tol;
    }

    public static List<TO_TableBeanBinding_Cliente_UnidadUso> convierteListaClienteUnidadUsoATO(List<TbUnidadUsoCliente> tbUnidadUsoCliente, ServicioDescObjetoTipo sdot) {
        List<TO_TableBeanBinding_Cliente_UnidadUso> tol = new ArrayList(1);
        try {
            for (TbUnidadUsoCliente temppr : tbUnidadUsoCliente) {
//                TO_TableBeanBinding_Cliente_UnidadUso toClienteUnidadUso;
//                String idAmbito = temppr.getTbUnidadUso() != null ? String.valueOf(temppr.getTbUnidadUso().getTbSubcategoria().getTbCategoria().getTbCategoriaPK().getIdAmbitoT()) : "";
//                String idTipoDocumento = temppr.getTbCliente() != null ? temppr.getTbCliente().getTbClientePK().getIdTipoDocumentoT() : "";
//                toClienteUnidadUso = new TO_TableBeanBinding_Cliente_UnidadUso();
//                toClienteUnidadUso.setNumAuto(temppr.getIdCorrUnidadUsoUsuario());
//                toClienteUnidadUso.setNumUnidadUso(temppr.getTbUnidadUso().getNumUnidadUso());
//                toClienteUnidadUso.setNumInscripcion(temppr.getTbUnidadUso().getTbSuministro().getNumInscripcion());
//                toClienteUnidadUso.setIdCategoria(temppr.getTbUnidadUso().getTbSubcategoria().getTbCategoria().getTbCategoriaPK().getIdCategoriaT());
//                toClienteUnidadUso.setIdSubCategoria(temppr.getTbUnidadUso().getTbSubcategoria().getIdSubcategoria());
//                toClienteUnidadUso.setIdCliente(temppr.getTbCliente().getTbClientePK().getIdCliente());
//                toClienteUnidadUso.setIdAmbito(Integer.parseInt(idAmbito));
//                toClienteUnidadUso.setIdTipoDocumento(idTipoDocumento);
//                toClienteUnidadUso.setFechaAlta(new Fecha(temppr.getFechaAlta()).getFecha());
//                toClienteUnidadUso.setFechaBaja(temppr.getFechaBaja() != null ? new Fecha(temppr.getFechaBaja()).getFecha() : "");
//                toClienteUnidadUso.setHabilitado(temppr.getHabilitado());
//                toClienteUnidadUso.setNombreUsuario(temppr.getTbCliente().getNombreCliente());
//                toClienteUnidadUso.setDireUsuario(HelperCadenas.convierteComillasQuotHtml(temppr.getTbCliente().getTbClienteDireccion().getDireccion()));
//                toClienteUnidadUso.setDescCategoria(temppr.getTbUnidadUso().getTbSubcategoria().getTbCategoria().getDescripcionCategoria());
//                toClienteUnidadUso.setDescSubCate(temppr.getTbUnidadUso().getTbSubcategoria().getDescripcionSubcategoria());
//                toClienteUnidadUso.setDescTipoDocumento(sdot.getDescObjeto(NombreTabla.tipo_documento, idTipoDocumento));
//                toClienteUnidadUso.setDescAmbito(sdot.getDescObjeto(NombreTabla.ambito_facturacion, idAmbito));
//                tol.add(toClienteUnidadUso);
            }

        } catch (Exception e) {
        }
        return tol;
    }

    public static TO_AdministrarSuministro convierteSuministroSumiSonsATO(TbSuministro tbSuministro, List<ca_TableBeanBinding_Suministros_Hijos> listaSumiSon) {
        TO_AdministrarSuministro thm = new TO_AdministrarSuministro();
        thm.setNombClientUlt(tbSuministro.getNombreTitularSuministro());
        thm.setDireClientUlt(HelperCadenas.convierteComillasQuotHtml(tbSuministro.getDireccionTitularSuministro()));
        thm.setDirPredio(HelperCadenas.convierteComillasQuotHtml(tbSuministro.getDireccionPredio()));
        thm.setCodCatastral(tbSuministro.getTbPredio().getTbManzana().getTbManzanaPK().getIdProvincia()
                + "-" + tbSuministro.getTbPredio().getTbManzana().getTbManzanaPK().getIdDistrito()
                + "-" + tbSuministro.getTbPredio().getTbManzana().getTbManzanaPK().getIdSectorComercial()
                + "-" + tbSuministro.getTbPredio().getTbManzana().getTbManzanaPK().getIdManzana()
                + "-" + tbSuministro.getTbPredio().getLote()
                + "-" + tbSuministro.getTbPredio().getSublote());
        thm.setProvincia(tbSuministro.getIdProvincia());
        thm.setDistrito(tbSuministro.getIdDistrito());
        thm.setNumInscripcion(tbSuministro.getNumInscripcion());
        if (tbSuministro.getNumInscripcionPadre() != null) {
            thm.setNumInscripcionPadre(tbSuministro.getNumInscripcionPadre());
        }
        //thm.setNombDistrito(tbSuministro.getTbGrupo() != null ? tbSuministro.getTbGrupo().getTbDistrito().getDescripcionDistrito() : "");
        thm.setNombDistrito(tbSuministro.getTbCiclo() != null ? tbSuministro.getTbCiclo().getTbDistrito().getDescripcionDistrito() : "");
        thm.setNombProvincia(tbSuministro.getTbCiclo() != null ? tbSuministro.getTbCiclo().getTbDistrito().getTbProvincia().getDescripcionProvincia() : "");
        //thm.setNombProvincia(tbSuministro.getTbGrupo() != null ? tbSuministro.getTbGrupo().getTbDistrito().getTbProvincia().getDescripcionProvincia() : "");
        thm.setHabilitado(tbSuministro.getHabilitado());
        thm.setIdTipoSumi(tbSuministro.getIdTipoSuministroT().trim());
        thm.setListaSumiSon(listaSumiSon);
        String tipoServicio = Parametro.getTipoServicio(tbSuministro.getIdTipoServicioT()).getDescripcion();
        thm.setIdTipoServ(tipoServicio);
        return thm;
    }

    public static TO_SuministroHeader convierteSuministroHeaderATO(Object... objetos) {
        TbSuministro tbSuministro = (TbSuministro) objetos[0];
        TbSuministroTitular tbSuministroTitular = objetos.length > 1 ? (TbSuministroTitular) objetos[1] : null;
        mac_TableBeanBinding_Consulta_Cuenta_Corriente_Cabecera cuentaCorrienteCabecera = objetos.length > 2 ? (mac_TableBeanBinding_Consulta_Cuenta_Corriente_Cabecera) objetos[2] : null;
        MontosSuministro montosSuministro = objetos.length > 3 ? (MontosSuministro) objetos[3] : null;

        int idProvincia = tbSuministro.getIdProvincia();
        int idDistrito = tbSuministro.getIdDistrito();
        TbDistrito tbDistrito = servicioListas.buscarDistrito(idProvincia, idDistrito);
        TbProvincia tbProvincia = tbDistrito.getTbProvincia();
        String descTipoServicio = Parametro.getTipoServicio(tbSuministro.getIdTipoServicioT()).getDescripcion();
        String descTipoSuministro = Parametro.getTipoSuministro(tbSuministro.getIdTipoSuministroT()).getDescripcion();

        int idSector = tbSuministro.getIdSector();
        int idManzana = tbSuministro.getIdManzana();
        int lote = tbSuministro.getLote();
        int sublote = tbSuministro.getSublote();
        String generarCodigoCatastral = Funciones.generarCodigoCatastral(idProvincia, idDistrito, idSector, idManzana, lote, sublote);

        TO_SuministroHeader tsh = new TO_SuministroHeader();
        tsh.setNumInscripcion(tbSuministro.getNumInscripcion());
        tsh.setNombreCliente(tbSuministro.getNombreTitularSuministro());
        tsh.setDireccionPredio(tbSuministro.getDireccionPredio() + ", " + tbProvincia.getDescripcionProvincia() + "-" + tbDistrito.getDescripcionDistrito());
        tsh.setIdTipoServicio(tbSuministro.getIdTipoServicioT());
        tsh.setDescTipoServicio(descTipoServicio);
        tsh.setIdTipoSuministro(tbSuministro.getIdTipoSuministroT());
        tsh.setDescTipoSuministro(descTipoSuministro);
        tsh.setHabilitado(tbSuministro.getHabilitado());
        tsh.setProvincia(idProvincia);
        tsh.setDescProvincia(tbProvincia.getDescripcionProvincia());
        tsh.setDistrito(idDistrito); 
        tsh.setDescDistrito(tbDistrito.getDescripcionDistrito());
        tsh.setCodCatastral(generarCodigoCatastral);
        tsh.setFlagVentaAguaCredito(tbSuministro.getFlagVentaAguaCredito());
        tsh.setFlagTipoDesechoIndustrial((tbSuministro.getTbConexionDesague() != null) ? Parametro.idTipoDesechoT_INDUSTRIAL.getVal().equals(tbSuministro.getTbConexionDesague().getIdTipoDesechoT()) : null);
        tsh.setIdCorrCategoria(tbSuministro.getIdCorrCategoria());
        tsh.setDescCategoria(tbSuministro.getDescCategoria());
        if (tbSuministroTitular != null) {
            TbCliente tbCliente = tbSuministroTitular.getTbCliente();
            tsh.setIdTipoDocumentoT(tbCliente.getTbClientePK().getIdTipoDocumentoT());
            tsh.setDescTipoDocumentoT(Parametro.getTipoDocumento(tbCliente.getTbClientePK().getIdTipoDocumentoT()).getDescripcion());
            tsh.setNumeroDocumento(tbCliente.getTbClientePK().getIdCliente());
        }
        if (cuentaCorrienteCabecera != null) {
            tsh.setCiclo(cuentaCorrienteCabecera.getCiclo());
            tsh.setNumMedidor(cuentaCorrienteCabecera.getNum_medidor());
            tsh.setCadenaCategoriasAbreviatVigente(cuentaCorrienteCabecera.getCategorias());
            tsh.setDescTipoSuministro(cuentaCorrienteCabecera.getTipo_suministro());
            tsh.setIdEstadoPredioT(cuentaCorrienteCabecera.getIdEstadoPredioT());
            tsh.setDesEstadoPredioT(cuentaCorrienteCabecera.getEstadoPredio());
            tsh.setIdSituacionConeAguaT(cuentaCorrienteCabecera.getIdSituacionConeAguaT());
            tsh.setSituacionConeAgua(cuentaCorrienteCabecera.getSituacionConeAgua() != null ? cuentaCorrienteCabecera.getSituacionConeAgua() : "NO PRESENTA");
            tsh.setIdSituacionConeDesagueT(cuentaCorrienteCabecera.getIdSituacionConeDesagueT());
            tsh.setSituacionConeDesague(cuentaCorrienteCabecera.getSituacionConeDesague() != null ? cuentaCorrienteCabecera.getSituacionConeDesague() : "NO PRESENTA");
            tsh.setFechaConexionAgua(cuentaCorrienteCabecera.getFechaConexionAgua() != null ? Fecha.cambiarFormatoInmediato(cuentaCorrienteCabecera.getFechaConexionAgua(), Fecha.DATE_FORMAT_DEFAULT) : null);
            tsh.setFechaConexionDesague(cuentaCorrienteCabecera.getFechaConexionDesague() != null ? Fecha.cambiarFormatoInmediato(cuentaCorrienteCabecera.getFechaConexionDesague(), Fecha.DATE_FORMAT_DEFAULT) : null);
            tsh.setTiempoMesesConexionAgua(cuentaCorrienteCabecera.getFechaConexionAgua() != null ? Fecha.getDiff(Calendar.getInstance().getTime(), cuentaCorrienteCabecera.getFechaConexionAgua(), Fecha.CHAR_MONTH) : null);
            tsh.setTiempoMesesConexionDesague(cuentaCorrienteCabecera.getFechaConexionDesague() != null ? Fecha.getDiff(Calendar.getInstance().getTime(), cuentaCorrienteCabecera.getFechaConexionDesague(), Fecha.CHAR_MONTH) : null);

            tsh.setIdCorrCategoria(cuentaCorrienteCabecera.getIdCorrCategoria());
            tsh.setDescCategoria(cuentaCorrienteCabecera.getDescCategoria());
        }
        if (montosSuministro != null) {
            tsh.setSaldo(montosSuministro.getTotal());
            tsh.setFlagTieneDeuda(montosSuministro.getTotal().compareTo(BigDecimal.ZERO) > 0);
        }

        return tsh;
    }

    public static List<TO_SectorServicio> convierteListaSectorAguaATO_SectorServicio(List<TbSectorAgua> lista) {
        List<TO_SectorServicio> listaTO = new ArrayList<TO_SectorServicio>(1);
        try {
            for (TbSectorAgua tbSectorAgua : lista) {
                TO_SectorServicio toss = convierteSectorAguaATO_SectorServicio(tbSectorAgua);
                listaTO.add(toss);
            }
        } finally {
            return listaTO;
        }
    }

    public static List<TO_SectorServicio> convierteListaSectorCalidadAguaATO_SectorServicio(List<TbSectorCalidadAgua> lista) {
        List<TO_SectorServicio> listaTO = new ArrayList<TO_SectorServicio>(1);
        try {
            for (TbSectorCalidadAgua tbSectorCalidadAgua : lista) {
                TO_SectorServicio toss = convierteSectorCalidadAguaATO_SectorServicio(tbSectorCalidadAgua);
                listaTO.add(toss);
            }
        } finally {
            return listaTO;
        }
    }

    public static TO_SectorServicio convierteSectorCalidadAguaATO_SectorServicio(TbSectorCalidadAgua tbSectorCalidadAgua) throws RuntimeException {
        TO_SectorServicio temp = null;
        try {
            temp = new TO_SectorServicio();
            temp.setNumSector(tbSectorCalidadAgua.getIdCorrSectorCalidadAgua());
            temp.setIdProvincia(tbSectorCalidadAgua.getTbDistrito().getTbDistritoPK().getIdProvincia());
            temp.setIdDistrito(tbSectorCalidadAgua.getTbDistrito().getTbDistritoPK().getIdDistrito());
            temp.setDescripcionSector(tbSectorCalidadAgua.getDescripcion());
            temp.setDescripcionProvincia(tbSectorCalidadAgua.getTbDistrito().getTbProvincia().getDescripcionProvincia());
            temp.setDescripcionDistrito(tbSectorCalidadAgua.getTbDistrito().getDescripcionDistrito());
            temp.setHabilitado(tbSectorCalidadAgua.getHabilitado());
            temp.setHabilitadoSunass(tbSectorCalidadAgua.getHabilitadoSunass());
            temp.setNumeroSunass(tbSectorCalidadAgua.getNumSectorCalidadAguaSunass());
        } finally {
            return temp;
        }
    }

    public static TO_SectorServicio convierteSectorAguaATO_SectorServicio(TbSectorAgua tbSectorAgua) throws RuntimeException {
        TO_SectorServicio temp = null;
        try {
            temp = new TO_SectorServicio();
            temp.setNumSector(tbSectorAgua.getTbSectorAguaPK().getNumSectorAgua());
            temp.setIdProvincia(tbSectorAgua.getTbSectorAguaPK().getIdProvincia());
            temp.setIdDistrito(tbSectorAgua.getTbSectorAguaPK().getIdDistrito());
            temp.setDescripcionSector(tbSectorAgua.getDescripcion());
            temp.setDescripcionProvincia(tbSectorAgua.getTbDistrito().getTbProvincia().getDescripcionProvincia());
            temp.setDescripcionDistrito(tbSectorAgua.getTbDistrito().getDescripcionDistrito());
            temp.setHabilitado(tbSectorAgua.isHabilitado());
        } finally {
            return temp;
        }
    }

    public static List<TO_SectorServicio> convierteListaSectorDesagueATO_SectorServicio(List<TbSectorDesague> lista) {
        List<TO_SectorServicio> listaTO = new ArrayList<TO_SectorServicio>(1);
        try {
            for (TbSectorDesague tbSectorDesague : lista) {
                TO_SectorServicio toss = convierteSectorDesagueATO_SectorServicio(tbSectorDesague);
                listaTO.add(toss);
            }
        } finally {
            return listaTO;
        }
    }

    public static TO_SectorServicio convierteSectorDesagueATO_SectorServicio(TbSectorDesague tbSectorDesague) throws RuntimeException {
        TO_SectorServicio temp = null;
        try {
            temp = new TO_SectorServicio();
            temp.setNumSector(tbSectorDesague.getTbSectorDesaguePK().getNumSectorDesague());
            temp.setIdProvincia(tbSectorDesague.getTbSectorDesaguePK().getIdProvincia());
            temp.setIdDistrito(tbSectorDesague.getTbSectorDesaguePK().getIdDistrito());
            temp.setDescripcionSector(tbSectorDesague.getDescripcion());
            temp.setDescripcionProvincia(tbSectorDesague.getTbDistrito().getTbProvincia().getDescripcionProvincia());
            temp.setDescripcionDistrito(tbSectorDesague.getTbDistrito().getDescripcionDistrito());
            temp.setHabilitado(tbSectorDesague.isHabilitado());
        } finally {
            return temp;
        }
    }

    public static List<TO_SectorAgua> convierteListaTbSectorAguaATO_SectorAgua(List<TbSectorAgua> lista) {
        List<TO_SectorAgua> listaTO = new ArrayList<TO_SectorAgua>(1);
        try {
            for (TbSectorAgua tbSectorAgua : lista) {
                TO_SectorAgua tosa = convierteTbSectorAguaATO_SectorAgua(tbSectorAgua);
                listaTO.add(tosa);
            }
        } finally {
            return listaTO;
        }
    }

    public static TO_SectorAgua convierteTbSectorAguaATO_SectorAgua(TbSectorAgua tbSectorAgua) throws RuntimeException {
        TO_SectorAgua temp = null;
        try {
            temp = new TO_SectorAgua();
            temp.setNumSectorAgua(tbSectorAgua.getTbSectorAguaPK().getNumSectorAgua());
            temp.setIdProvincia(tbSectorAgua.getTbSectorAguaPK().getIdProvincia());
            temp.setIdDistrito(tbSectorAgua.getTbSectorAguaPK().getIdDistrito());
            temp.setDescripcion(tbSectorAgua.getDescripcion());
            temp.setHabilitado(tbSectorAgua.isHabilitado());
        } finally {
            return temp;
        }
    }

    public static List<TO_SectorDesague> convierteListaTbSectorDesagueATO_SectorDesague(List<TbSectorDesague> lista) {
        List<TO_SectorDesague> listaTO = new ArrayList<TO_SectorDesague>(1);
        try {
            for (TbSectorDesague tbSectorDesague : lista) {
                TO_SectorDesague tosd = convierteTbSectorDesagueATO_SectorDesague(tbSectorDesague);
                listaTO.add(tosd);
            }
        } finally {
            return listaTO;
        }
    }

    public static TO_SectorDesague convierteTbSectorDesagueATO_SectorDesague(TbSectorDesague tbSectorDesague) throws RuntimeException {
        TO_SectorDesague temp = null;
        try {
            temp = new TO_SectorDesague();
            temp.setNumSectorDesague(tbSectorDesague.getTbSectorDesaguePK().getNumSectorDesague());
            temp.setIdProvincia(tbSectorDesague.getTbSectorDesaguePK().getIdProvincia());
            temp.setIdDistrito(tbSectorDesague.getTbSectorDesaguePK().getIdDistrito());
            temp.setDescripcion(tbSectorDesague.getDescripcion());
            temp.setHabilitado(tbSectorDesague.isHabilitado());
        } finally {
            return temp;
        }
    }

    public static List<TO_Concepto> convierteConceptosATO(List<TbConceptos> lista) {
        List<TO_Concepto> tol = new ArrayList(1);
        for (TbConceptos tbConcepto : lista) {
            tol.add(new TO_Concepto(tbConcepto.getIdConcepto(), tbConcepto.getDescripcion()));
        }
        return tol;
    }

    public static List<TO_TipoPagoRecibo> convierteTipoPagoReciboATO(ArrayList lista) {
        List<TO_TipoPagoRecibo> tol = new ArrayList(1);
        for (TbTipoPagoRecibo tbTipoPagoRecibo : (List<TbTipoPagoRecibo>) lista) {
            tol.add(new TO_TipoPagoRecibo(tbTipoPagoRecibo.getIdCorrTipoPagoRecibo(), tbTipoPagoRecibo.getDescripcion()));
        }
        return tol;
    }

    public static List<TO_Banco> convierteBancoATO(List<TbBanco> lista) {
        List<TO_Banco> tol = new ArrayList<TO_Banco>(1);
        try {
            if (lista != null && !lista.isEmpty()) {
                for (TbBanco tbBanco : lista) {
                    tol.add(new TO_Banco(tbBanco.getIdBanco(), tbBanco.getDescripcion()));
                }
                verlog.debug(lista.toString());
            }
        } catch (Exception e) {
            verlog.warn("=Exception convierteBancoATO==========", e);
        }
        return tol;
    }

    public static List<TO_BancoEmpresa> convierteBancoEmpresaATO(List<TbBancoEmpresa> lista) {
        List<TO_BancoEmpresa> tol = new ArrayList<TO_BancoEmpresa>(1);
        try {
            if (lista != null && !lista.isEmpty()) {
                for (TbBancoEmpresa tbBancoEmpresa : lista) {
                    TO_BancoEmpresa tO_BancoEmpresa = new TO_BancoEmpresa();
                    tO_BancoEmpresa.setId(tbBancoEmpresa.getIdCorrBancoEmpresa());
                    tO_BancoEmpresa.setDescripcion(tbBancoEmpresa.getDescripcion());
                    tO_BancoEmpresa.setMask(tbBancoEmpresa.getMaskNumOperacion());
                    tol.add(tO_BancoEmpresa);
                }
                verlog.debug(lista.toString());
            }
        } catch (Exception e) {
            verlog.warn("=Exception convierteBancoATO==========", e);
        }
        return tol;
    }

    private static BigDecimal getMontoPendienteActual(TbReciboFacturacion tbReciboFacturacion, boolean isRefinanciamientoFraccionamiento) {
        BigDecimal montoPendienteActual = BigDecimal.ZERO;
        short idEstadoReciboT = tbReciboFacturacion.getIdEstadoReciboT();
        Parametro estadoRecibo = Parametro.getEstadoPagoRF(idEstadoReciboT);
        switch (estadoRecibo) {
            case IdEstadoPagoRF_PENDIENTE:
            case IdEstadoPagoRF_PAGO_CREDITO:
            case IdEstadoPagoRF_PAGO_DEBITO:
            case IdEstadoPagoRF_EN_NOTA_CREDITO:
            case IdEstadoPagoRF_EN_NOTA_DEBITO:
//                montoPendienteActual = tbReciboFacturacion.getTotalPendiente();
                montoPendienteActual = isRefinanciamientoFraccionamiento ? getTotalPendienteReciboSinCuotaConvenio(tbReciboFacturacion.getTbReciboFacturacionCargosCollection()) : getTotalPendienteReciboSinCuotaConvenioFraccionamiento(tbReciboFacturacion.getTbReciboFacturacionCargosCollection());
                break;
            case IdEstadoPagoRF_PENDIENTE_CONVENIO:/*Caso imposible de suceder al momento de negociar convenio*/

                montoPendienteActual = tbReciboFacturacion.getTotalPendiente();
                break;
            case IdEstadoPagoRF_CANCELADO:
            case IdEstadoPagoRF_PAGO_TOTAL_CONVENIO:
//            case IdEstadoPagoRF_PAGO_CREDITO:
//            case IdEstadoPagoRF_PAGO_DEBITO:
                montoPendienteActual = BigDecimal.ZERO;
                break;
            case IdEstadoPagoRF_PAGO_PARCIAL_CONVENIO:
                Collection<TbConvenioRecibos> tbConvenioRecibosCollection = tbReciboFacturacion.getTbConvenioRecibosCollection();
                if (tbConvenioRecibosCollection != null && !tbConvenioRecibosCollection.isEmpty()) {
                    List<TbConvenioRecibos> listaConvenioReciboses = new ArrayList<TbConvenioRecibos>(tbConvenioRecibosCollection);
                    OrdenaListas.ordenarTbConvenioRecibos(listaConvenioReciboses, false);
                    TbConvenioRecibos tbConvenioRecibos = listaConvenioReciboses.get(0);
                    montoPendienteActual = tbConvenioRecibos.getMontoPendienteActual();
                }
                break;
            default:
                montoPendienteActual = tbReciboFacturacion.getTotalPendiente();
        }

        return montoPendienteActual;
    }

    private static BigDecimal getMontoPendienteActual(TbReciboColateral tbReciboColateral) {
        BigDecimal montoPendienteActual = BigDecimal.ZERO;
        short idEstadoReciboT = (short) tbReciboColateral.getIdEstadoReciboT();
        Parametro estadoRecibo = Parametro.getEstadoPagoRC(idEstadoReciboT);
        switch (estadoRecibo) {
            case IdEstadoPagoRC_PENDIENTE:
            case IdEstadoPagoRC_PENDIENTE_CONVENIO:
            case IdEstadoPagoRC_EN_NOTA_CREDITO:
            case IdEstadoPagoRC_EN_NOTA_DEBITO:
                montoPendienteActual = tbReciboColateral.getTotalPendiente();
                break;
            case IdEstadoPagoRC_CANCELADO:
            case IdEstadoPagoRC_PAGO_TOTAL_CONVENIO:
            case IdEstadoPagoRC_PAGO_CREDITO:
            case IdEstadoPagoRC_PAGO_DEBITO:
                montoPendienteActual = BigDecimal.ZERO;
                break;
            case IdEstadoPagoRC_PAGO_PARCIAL_CONVENIO:
                Collection<TbConvenioRecibos> tbConvenioRecibosCollection = tbReciboColateral.getTbConvenioRecibosCollection();
                if (tbConvenioRecibosCollection != null && !tbConvenioRecibosCollection.isEmpty()) {
                    List<TbConvenioRecibos> listaConvenioReciboses = new ArrayList<TbConvenioRecibos>(tbConvenioRecibosCollection);
                    OrdenaListas.ordenarTbConvenioRecibos(listaConvenioReciboses, false);
                    TbConvenioRecibos tbConvenioRecibos = listaConvenioReciboses.get(0);
                    montoPendienteActual = tbConvenioRecibos.getMontoPendienteActual();
                }
                break;
            default:
                montoPendienteActual = tbReciboColateral.getTotalPendiente();
        }
        verlog.info("monto_pendiente_actual colateral " + montoPendienteActual);
        return montoPendienteActual;
    }

    private static BigDecimal getTotalPendienteReciboSinCuotaConvenio(Collection<TbReciboFacturacionCargos> listaCargos) {
        BigDecimal montoPendienteOriginal = new BigDecimal(0);
        for (TbReciboFacturacionCargos cargo : listaCargos) {
            if (!cargo.getTbConceptos().getIdConcepto().toString().equals(Parametro.IdConcepto_CuotaConvenio.getVal())) {
                montoPendienteOriginal = montoPendienteOriginal.add(cargo.getMontoCargado());
            }
        }
        return montoPendienteOriginal;
    }

    private static BigDecimal getTotalPendienteReciboSinCuotaConvenioFraccionamiento(Collection<TbReciboFacturacionCargos> listaCargos) {
        BigDecimal montoPendienteOriginal = new BigDecimal(0);
        for (TbReciboFacturacionCargos cargo : listaCargos) {
            if (!cargo.getTbConceptos().getIdConcepto().toString().equals(Parametro.IdConcepto_CuotaConvenio.getVal()) && !cargo.getTbConceptos().getIdConcepto().toString().equals(Parametro.IdConcepto_CuotaFraccionamientoDU.getVal())) {
                montoPendienteOriginal = montoPendienteOriginal.add(cargo.getMontoCargado());
            }
        }
        return montoPendienteOriginal;
    }

    private static BigDecimal getTotalPendienteNotaSinCuotaConvenio(Collection<TbNotaDetalleCargos> listaCargos) {
        BigDecimal montoPendienteOriginal = new BigDecimal(0);
        for (TbNotaDetalleCargos cargo : listaCargos) {
            if (!cargo.getTbConceptos().getIdConcepto().toString().equals(Parametro.IdConcepto_CuotaConvenio.getVal())) {
//                montoPendienteOriginal = montoPendienteOriginal.add(cargo.getMontoCargado());
                montoPendienteOriginal = montoPendienteOriginal.add(cargo.getMontoNota());
            }
        }
        return montoPendienteOriginal;
    }

    private static BigDecimal getTotalPendienteNotaSinCuotaConvenioFraccionamiento(Collection<TbNotaDetalleCargos> listaCargos) {
        BigDecimal montoPendienteOriginal = new BigDecimal(0);
        for (TbNotaDetalleCargos cargo : listaCargos) {
            if (!cargo.getTbConceptos().getIdConcepto().toString().equals(Parametro.IdConcepto_CuotaConvenio.getVal()) && !cargo.getTbConceptos().getIdConcepto().toString().equals(Parametro.IdConcepto_CuotaFraccionamientoDU.getVal())) {
//                montoPendienteOriginal = montoPendienteOriginal.add(cargo.getMontoCargado());
                montoPendienteOriginal = montoPendienteOriginal.add(cargo.getMontoNota());
            }
        }
        return montoPendienteOriginal;
    }

    private static BigDecimal getMontoPendienteActual(TbNota tbNota, boolean isRefinanciamientoFraccionamiento) {
        BigDecimal montoPendienteActual = BigDecimal.ZERO;
        short idEstadoReciboT = tbNota.getIdEstadoNotaT();
        Parametro estadoRecibo = Parametro.getEstadoPagoN(idEstadoReciboT);
        switch (estadoRecibo) {
            case IdEstadoPagoN_PENDIENTE:
//                montoPendienteActual = tbNota.getTotalPagoUsuario();
                montoPendienteActual = isRefinanciamientoFraccionamiento ? getTotalPendienteNotaSinCuotaConvenio(tbNota.getTbNotaDetalleCargosCollection()) : getTotalPendienteNotaSinCuotaConvenioFraccionamiento(tbNota.getTbNotaDetalleCargosCollection());
                break;
            case IdEstadoPagoN_PENDIENTE_CONVENIO:
                montoPendienteActual = tbNota.getTotalPagoUsuario();
                break;
            case IdEstadoPagoN_CANCELADO:
            case IdEstadoPagoN_PAGO_TOTAL_CONVENIO:
                montoPendienteActual = BigDecimal.ZERO;
                break;
            case IdEstadoPagoN_PAGO_PARCIAL_CONVENIO:
                Collection<TbConvenioRecibos> tbConvenioRecibosCollection = tbNota.getTbConvenioRecibosCollection();
                if (tbConvenioRecibosCollection != null && !tbConvenioRecibosCollection.isEmpty()) {
                    List<TbConvenioRecibos> listaConvenioReciboses = new ArrayList<TbConvenioRecibos>(tbConvenioRecibosCollection);
                    OrdenaListas.ordenarTbConvenioRecibos(listaConvenioReciboses, false);
                    TbConvenioRecibos tbConvenioRecibos = listaConvenioReciboses.get(0);
                    montoPendienteActual = tbConvenioRecibos.getMontoPendienteActual();
                }
                break;
            default:
                montoPendienteActual = tbNota.getTotalPagoUsuario();
        }
        return montoPendienteActual;
    }

    private static BigDecimal getMontoPendienteActual(TbNotaCobranza tbNotaCobranza) {
        BigDecimal montoPendienteActual = BigDecimal.ZERO;
        short idEstadoReciboT = tbNotaCobranza.getIdEstadoReciboT();
        Parametro estadoRecibo = Parametro.getEstadoPagoNOTACOBRANZA(idEstadoReciboT);
        switch (estadoRecibo) {
            case IdEstadoNotaCobranza_PENDIENTE:
                montoPendienteActual = tbNotaCobranza.getTotalPendiente();
                break;
            case IdEstadoNotaCobranza_PAGO_PARCIAL_CONVENIO:
                Collection<TbConvenioRecibos> tbConvenioRecibosCollection = tbNotaCobranza.getTbConvenioRecibosCollection();
                if (tbConvenioRecibosCollection != null && !tbConvenioRecibosCollection.isEmpty()) {
                    List<TbConvenioRecibos> listaConvenioReciboses = new ArrayList<TbConvenioRecibos>(tbConvenioRecibosCollection);
                    OrdenaListas.ordenarTbConvenioRecibos(listaConvenioReciboses, false);
                    TbConvenioRecibos tbConvenioRecibos = listaConvenioReciboses.get(0);
                    montoPendienteActual = tbConvenioRecibos.getMontoPendienteActual();
                }
                break;
            default:
                montoPendienteActual = tbNotaCobranza.getTotalPendiente();
        }
        return montoPendienteActual;
    }

    public static TO_ReciboFacturacion convierteTbReciboFacturacionATO(TbReciboColateral tbReciboColateral) {
        TO_ReciboFacturacion rf;
        if (tbReciboColateral == null) {
            return null;
        }
        rf = new TO_ReciboFacturacion();
        /*if (tbReciboColateral.getFlagAfectadoNota()) {
            TbNota tbNotaColateral = (TbNota) tbReciboColateral.getTbNotaCollection();
            short idEstadoNotaT = tbNotaColateral.getIdEstadoNotaT();
            Parametro estadoPagoN = Parametro.getEstadoPagoN(idEstadoNotaT);
            BigDecimal montoPendienteActual = getMontoPendienteActual(tbNotaColateral);
            rf.setIdEstadoReciboT(estadoPagoN.getVal());
            rf.setDescEstadoReciboT(estadoPagoN.getDescripcion());
            rf.setIdCorrRecFac(tbReciboColateral.getIdCorrReccol());
            rf.setIdCorrNota(tbNotaColateral.getIdCorrTbNota());
            rf.setCodigoNota(Funciones.generarCodigoRecibo(tbNotaColateral.getNotaSerie(), tbNotaColateral.getNotaCodigo(), tbNotaColateral.getNotaVerificacion()));
            rf.setCodigoRecibo(Funciones.generarCodigoRecibo(tbReciboColateral.getReccolSerie(), tbReciboColateral.getReccolCodigo(), tbReciboColateral.getReccolVerificacion()));
            rf.setMontoPendienteNota(montoPendienteActual);
            rf.setMontoTotalNota(tbNotaColateral.getTotalPagoUsuario());
            rf.setFechaEmision(new Fecha(tbNotaColateral.getFechaEmision()).getFecha());
            rf.setFechaVencimiento(new Fecha(tbNotaColateral.getFechaVencimiento()).getFecha());
            if (tbNotaColateral.getFechaCancelado() != null) {
                rf.setFechaCancelacion(new Fecha(tbNotaColateral.getFechaCancelado()).getFecha());
            }
            rf.setNumSerieNota(tbNotaColateral.getNotaSerie());
            rf.setNumCodigoNota(tbNotaColateral.getNotaCodigo());
            rf.setNumVerificacionNota(tbNotaColateral.getNotaVerificacion());
            rf.setReciboPreferencia(Parametro.IdTipoDocumentoPago_NOTA.getInt());
            rf.setDescTipoDocumentoSustentoT(Parametro.IdTipoDocumentoSustento_NC.getAbreviatura());
        } else {*/

        short idEstadoReciboT = (short) tbReciboColateral.getIdEstadoReciboT();
        Parametro estadoPagoRC = Parametro.getEstadoPagoRC(idEstadoReciboT);
        BigDecimal montoPendienteActual = getMontoPendienteActual(tbReciboColateral);
        rf.setIdEstadoReciboT(estadoPagoRC.getVal());
        rf.setDescEstadoReciboT(estadoPagoRC.getDescripcion());
        rf.setIdCorrRecFac(tbReciboColateral.getIdCorrReccol());
        rf.setCodigoRecibo(Funciones.generarCodigoRecibo(tbReciboColateral.getReccolSerie(), tbReciboColateral.getReccolCodigo(), tbReciboColateral.getReccolVerificacion()));
        rf.setMontoPendiente(montoPendienteActual);
        rf.setMontoTotal(tbReciboColateral.getTotalPendiente());
        rf.setFechaEmision(new Fecha(tbReciboColateral.getFechaEmision()).getFecha());
        rf.setFechaVencimiento(new Fecha(tbReciboColateral.getFechaVencimiento()).getFecha());
        if (tbReciboColateral.getFechaCancelado() != null) {
            rf.setFechaCancelacion(new Fecha(tbReciboColateral.getFechaCancelado()).getFecha());
        }
        rf.setNumSerie(tbReciboColateral.getReccolSerie());
        rf.setNumCodigo(tbReciboColateral.getReccolCodigo());
        rf.setNumVerificacion(tbReciboColateral.getReccolVerificacion());
        rf.setReciboPreferencia(Parametro.IdTipoDocumentoPago_RC.getInt());
        rf.setDescTipoDocumentoSustentoT(Parametro.IdTipoDocumentoSustento_RC.getAbreviatura());
//        }
        return rf;

    }

    public static TO_ReciboFacturacion convierteTbReciboFacturacionATO(TbReciboFacturacion tbReciboFacturacion, boolean isRefinanciamientoFraccionamiento) {
        TO_ReciboFacturacion rf;
//        System.out.println("FlagTieneCuotaFraccionamiento : " + tbReciboFacturacion.getFlagcuofra());
        if (tbReciboFacturacion == null) {
            return null;
        }
        rf = new TO_ReciboFacturacion();
        rf.setAnioFacturacion(tbReciboFacturacion.getAnioFacturacion());
        rf.setMesFacturacion(tbReciboFacturacion.getMesFacturacion());
        rf.setPeriodoFacturacion(String.format("%02d", rf.getMesFacturacion()) + "/" + rf.getAnioFacturacion());
        rf.setVolumenFacturado(tbReciboFacturacion.getVolumenAgua() > 0 ? tbReciboFacturacion.getVolumenAgua() : tbReciboFacturacion.getVolumenDesague());
        /*if (tbReciboFacturacion.getFlagAfectadoNota()) {
         TbNota tbNota = tbReciboFacturacion.getTbNota();
         short idEstadoNotaT = tbNota.getIdEstadoNotaT();
         Parametro estadoPagoN = Parametro.getEstadoPagoN(idEstadoNotaT);
         BigDecimal montoPendienteActual = getMontoPendienteActual(tbNota);
         rf.setIdEstadoReciboT(estadoPagoN.getVal());
         rf.setDescEstadoReciboT(estadoPagoN.getDescripcion());
         rf.setIdCorrRecFac(tbReciboFacturacion.getIdCorrRecfac());
         rf.setIdCorrNota(tbNota.getIdCorrTbNota());
         rf.setCodigoNota(Funciones.generarCodigoRecibo(tbNota.getNotaSerie(), tbNota.getNotaCodigo(), tbNota.getNotaVerificacion()));
         rf.setCodigoRecibo(Funciones.generarCodigoRecibo(tbReciboFacturacion.getReccolSerie(), tbReciboFacturacion.getReccolCodigo(), tbReciboFacturacion.getReccolVerificacion()));
         rf.setMontoPendienteNota(montoPendienteActual);
         rf.setMontoTotalNota(tbNota.getTotalPagoUsuario());
         rf.setFechaEmision(new Fecha(tbNota.getFechaEmision()).getFecha());
         rf.setFechaVencimiento(new Fecha(tbNota.getFechaVencimiento()).getFecha());
         if (tbNota.getFechaCancelado() != null) {
         rf.setFechaCancelacion(new Fecha(tbNota.getFechaCancelado()).getFecha());
         }
         rf.setNumSerieNota(tbNota.getNotaSerie());
         rf.setNumCodigoNota(tbNota.getNotaCodigo());
         rf.setNumVerificacionNota(tbNota.getNotaVerificacion());
         rf.setReciboPreferencia(Parametro.IdTipoDocumentoPago_NOTA.getInt());
         } else {*/
        BigDecimal montoPendienteActual = getMontoPendienteActual(tbReciboFacturacion, isRefinanciamientoFraccionamiento);
        short idEstadoReciboT = tbReciboFacturacion.getIdEstadoReciboT();
        Parametro estadoPagoRF = Parametro.getEstadoPagoRF(idEstadoReciboT);
        rf.setIdEstadoReciboT(estadoPagoRF.getVal());
        rf.setDescEstadoReciboT(estadoPagoRF.getDescripcion());
        rf.setIdCorrRecFac(tbReciboFacturacion.getIdCorrRecfac());
        rf.setCodigoRecibo(Funciones.generarCodigoRecibo(tbReciboFacturacion.getReccolSerie(), tbReciboFacturacion.getReccolCodigo(), tbReciboFacturacion.getReccolVerificacion()));
        rf.setMontoPendiente(montoPendienteActual);
        rf.setMontoTotal(tbReciboFacturacion.getTotalPendiente());
        rf.setFechaEmision(new Fecha(tbReciboFacturacion.getFechaEmision()).getFecha());
        rf.setFechaVencimiento(new Fecha(tbReciboFacturacion.getFechaVencimiento()).getFecha());
        if (tbReciboFacturacion.getFechaCancelado() != null) {
            rf.setFechaCancelacion(new Fecha(tbReciboFacturacion.getFechaCancelado()).getFecha());
        }
        rf.setNumSerie(tbReciboFacturacion.getReccolSerie());
        rf.setNumCodigo(tbReciboFacturacion.getReccolCodigo());
        rf.setNumVerificacion(tbReciboFacturacion.getReccolVerificacion());
        rf.setReciboPreferencia(Parametro.IdTipoDocumentoPago_RF.getInt());
        rf.setDescTipoDocumentoSustentoT(Parametro.IdTipoDocumentoSustento_RF.getAbreviatura());
        rf.setFlagJudicial(tbReciboFacturacion.getFlagJudicial());
        //rf.setFlagTieneCuotaFraccionamiento(tbReciboFacturacion.getFlagcuofra());
        rf.setFlagTieneCuotaFraccionamiento(tbReciboFacturacion.getFlagTieneCuotaFraccionamiento());
//        }
        return rf;
    }

    public static TO_ReciboFacturacion convierteTbReciboFacturacionATO(TbNotaCobranza tbNotaCobranza) {
        TO_ReciboFacturacion rf;
        if (tbNotaCobranza == null) {
            return null;
        }
        rf = new TO_ReciboFacturacion();

        short idEstadoReciboT = tbNotaCobranza.getIdEstadoReciboT();
        BigDecimal montoPendienteActual = getMontoPendienteActual(tbNotaCobranza);
        Parametro estadoPagoRF = Parametro.getEstadoPagoNOTACOBRANZA(idEstadoReciboT);
        Parametro tipoOrigenNotaCobranza = Parametro.getTipoOrigenNotaCobranza(tbNotaCobranza.getIdTipoOrigenNotaCobranzaT());
        rf.setIdEstadoReciboT(estadoPagoRF.getVal());
        rf.setDescEstadoReciboT(estadoPagoRF.getDescripcion());
        rf.setIdCorrRecFac(tbNotaCobranza.getIdCorrNcob());
        rf.setCodigoRecibo(Funciones.generarCodigoRecibo(tbNotaCobranza.getNcobSerie(), tbNotaCobranza.getNcobCodigo(), tbNotaCobranza.getNcobVerificacion()));
        if (tipoOrigenNotaCobranza != null) {
            switch (tipoOrigenNotaCobranza) {
                case IdTipoOrigenNotaCobranza_REGULARIZACION_POR_SALDO_PENDIENTE:
                case IdTipoOrigenNotaCobranza_REGULARIZACION_DE_REFINANCIAMIENTO:
                case IdTipoOrigenNotaCobranza_ANULACION_PAGO_FAVOR:
                case IdTipoOrigenNotaCobranza_ANTICIPO_FACTURADO:
                    rf.setMontoPendiente(montoPendienteActual);
                    rf.setMontoTotal(tbNotaCobranza.getTotalPendiente());
                    break;
                default:
                    rf.setMontoPendiente(montoPendienteActual.negate());
                    rf.setMontoTotal(tbNotaCobranza.getTotalPendiente().negate());
                    break;
            }
        }

        rf.setFechaEmision(new Fecha(tbNotaCobranza.getFechaEmision()).getFecha());
//            rf.setFechaVencimiento(new Fecha(tbNotaCobranza.getFechaVencimiento()).getFecha());
        if (tbNotaCobranza.getFechaCancelado() != null) {
            rf.setFechaCancelacion(new Fecha(tbNotaCobranza.getFechaCancelado()).getFecha());
        }
        rf.setNumSerie(tbNotaCobranza.getNcobSerie());
        rf.setNumCodigo(tbNotaCobranza.getNcobCodigo());
        rf.setNumVerificacion(tbNotaCobranza.getNcobVerificacion());
        rf.setReciboPreferencia(Parametro.IdTipoDocumentoPago_NOTA_COBRANZA.getInt());
        rf.setDescTipoDocumentoSustentoT(Parametro.IdTipoDocumentoSustento_NCOB.getAbreviatura());
        return rf;
    }

    public static TO_ReciboFacturacion convierteTbReciboFacturacionATO(TbNota tbNota, boolean isRefinanciamientoFraccionamiento) {
        TO_ReciboFacturacion rf;
        int anio, mes, volAgua = 0, volDesa = 0;
        if (tbNota == null) {
            return null;
        }
        TbReciboFacturacion tbReciboFacturacion = tbNota.getTbReciboFacturacion();
        TbReciboColateral recCol = tbNota.getTbReciboColateral();
        if (tbReciboFacturacion != null) {
            anio = tbReciboFacturacion.getAnioFacturacion();
            mes = tbReciboFacturacion.getMesFacturacion();
            volAgua = tbReciboFacturacion.getVolumenAgua();
            volDesa = tbReciboFacturacion.getVolumenDesague();
        } else if (recCol != null) {
            Fecha fecCol = new Fecha(recCol.getFechaEmision());
            anio = fecCol.getAnio();
            mes = fecCol.getMes() + 1;
        } else {
            return null;
        }
        rf = new TO_ReciboFacturacion();
        rf.setAnioFacturacion(anio);
        rf.setMesFacturacion(mes);
        rf.setPeriodoFacturacion(String.format("%02d", rf.getMesFacturacion()) + "/" + rf.getAnioFacturacion());
        rf.setVolumenFacturado(volAgua > 0 ? volAgua : volDesa);
        short idEstadoNotaT = tbNota.getIdEstadoNotaT();
        Parametro estadoPagoN = Parametro.getEstadoPagoN(idEstadoNotaT);
        BigDecimal montoPendienteActual = getMontoPendienteActual(tbNota, isRefinanciamientoFraccionamiento);
        rf.setIdEstadoReciboT(estadoPagoN.getVal());
        rf.setDescEstadoReciboT(estadoPagoN.getDescripcion());
        rf.setIdCorrRecFac(tbNota.getIdCorrTbNota());
        rf.setCodigoRecibo(Funciones.generarCodigoRecibo(tbNota.getNotaSerie(), tbNota.getNotaCodigo(), tbNota.getNotaVerificacion()));
        if (Parametro.IdTipoNotaT_CREDITO.compare(String.valueOf(tbNota.getIdTipoNota()))) {
            rf.setMontoPendiente(montoPendienteActual.negate());
            rf.setMontoTotal(montoPendienteActual.negate());
            rf.setDescTipoDocumentoSustentoT(Parametro.IdTipoDocumentoSustento_NC.getAbreviatura());
        } else {
            rf.setMontoPendiente(montoPendienteActual);
            rf.setMontoTotal(montoPendienteActual);
            rf.setDescTipoDocumentoSustentoT(Parametro.IdTipoDocumentoSustento_ND.getAbreviatura());
        }
        rf.setFechaEmision(new Fecha(tbNota.getFechaEmision()).getFecha());
        rf.setFechaVencimiento(new Fecha(tbNota.getFechaVencimiento()).getFecha());
        rf.setNumSerieNota(tbNota.getNotaSerie());
        rf.setNumCodigoNota(tbNota.getNotaCodigo());
        rf.setNumVerificacionNota(tbNota.getNotaVerificacion());
        rf.setReciboPreferencia(Parametro.IdTipoDocumentoPago_NOTA.getInt());
        return rf;
    }

    public static List<TO_TipoReclamoProblema> convierteTipoReclamoProblemaATO(ArrayList lista) {
        return convierteTipoReclamoProblema(lista);
    }

    public static List<TO_TipoReclamoProblema> convierteTipoReclamoProblemaATO(List<TbTipoReclamoProblema> lista) {
        return convierteTipoReclamoProblema(lista);
    }

    public static List<TO_TipoReclamoProblema> convierteTipoReclamoProblema(List<TbTipoReclamoProblema> lista) {
        List<TO_TipoReclamoProblema> tol = new ArrayList<TO_TipoReclamoProblema>(1);
        try {
            if (lista != null) {
                for (TbTipoReclamoProblema tbTipoReclamoProblema : lista) {
                    TO_TipoReclamoProblema totrp = new TO_TipoReclamoProblema(tbTipoReclamoProblema.getIdCorrTipoReclamoProblema(), tbTipoReclamoProblema.getAbreviaturaSunass() + " " + tbTipoReclamoProblema.getDescripcion(), tbTipoReclamoProblema.getDescripcion());
                    totrp.setOtroCampo(tbTipoReclamoProblema.getIdSubtipoFacturacionT());
                    totrp.setFlagRequiereInspeccion(tbTipoReclamoProblema.isFlagRequiereInspeccion());
                    totrp.setFlagRequiereInspeccionOpcional(tbTipoReclamoProblema.isFlagRequiereInspeccion() == null ? Boolean.TRUE : Boolean.FALSE);
//                    totrp.setFlagHabilitado(tbTipoReclamoProblema.getFlagHabilitado());
                    totrp.setFlagRequiereNumInscripcion(tbTipoReclamoProblema.isFlagRequiereNumInscripcion());
                    totrp.setPlazoAtencionComoProblema(tbTipoReclamoProblema.getPlazoAtencionComoProblema() == null ? -1 : tbTipoReclamoProblema.getPlazoAtencionComoProblema());
                    totrp.setPlazoAtencionComoReclamo(tbTipoReclamoProblema.getPlazoAtencionComoReclamo() == null ? -1 : tbTipoReclamoProblema.getPlazoAtencionComoReclamo());
                    totrp.setIdTipoDiasTProblema(tbTipoReclamoProblema.getIdTipoDiasT1() == null || tbTipoReclamoProblema.getIdTipoDiasT1().isEmpty() ? "-1" : tbTipoReclamoProblema.getIdTipoDiasT1());
                    totrp.setDescTipoDiasTProblema(tbTipoReclamoProblema.getIdTipoDiasT1() == null || tbTipoReclamoProblema.getIdTipoDiasT1().isEmpty() ? "TIPO PLAZO NO DEFINIDO" : Parametro.getTipoDias(tbTipoReclamoProblema.getIdTipoDiasT1()).getDescripcion());
                    totrp.setIdTipoDiasTReclamo(tbTipoReclamoProblema.getIdTipoDiasT2() == null || tbTipoReclamoProblema.getIdTipoDiasT2().isEmpty() ? "-1" : tbTipoReclamoProblema.getIdTipoDiasT2());
                    totrp.setDescTipoDiasTReclamo(tbTipoReclamoProblema.getIdTipoDiasT2() == null || tbTipoReclamoProblema.getIdTipoDiasT2().isEmpty() ? "TIPO PLAZO NO DEFINIDO" : Parametro.getTipoDias(tbTipoReclamoProblema.getIdTipoDiasT2()).getDescripcion());
                    totrp.setIdTipoReclamoT(tbTipoReclamoProblema.getIdTipoReclamoT());
                    //totrp.setIdTipoProblemaT(tbTipoReclamoProblema.getIdTipoProblemaT());
                    //totrp.setDescTipoProblemaT(ServicioListas.descripcionIdObjetoTipo(servicioListas.getListaObjetoTipo(Parametro.idTablaTipo_TIPO_PROBLEMA.getVal()), tbTipoReclamoProblema.getIdTipoProblemaT()));                                        
                    tol.add(totrp);
                }
            }
        } catch (Exception e) {
            verlog.warn("=Exception convierteTipoReclamoProblema==========", e);
        }
        return tol;
    }

    public static TO_TipoReclamoProblema convierteTipoReclamoProblema(TbTipoReclamoProblema tbTipoReclamoProblema) {
        TO_TipoReclamoProblema to = null;
        try {
            to = new TO_TipoReclamoProblema(tbTipoReclamoProblema.getIdCorrTipoReclamoProblema(), tbTipoReclamoProblema.getAbreviaturaSunass() + " " + tbTipoReclamoProblema.getDescripcion(), tbTipoReclamoProblema.getDescripcion());
            to.setOtroCampo(tbTipoReclamoProblema.getIdSubtipoFacturacionT());
            to.setFlagRequiereInspeccion(tbTipoReclamoProblema.isFlagRequiereInspeccion());
            to.setFlagRequiereInspeccionOpcional(tbTipoReclamoProblema.isFlagRequiereInspeccion() == null ? Boolean.TRUE : Boolean.FALSE);
            to.setFlagRequiereNumInscripcion(tbTipoReclamoProblema.isFlagRequiereNumInscripcion());
            to.setPlazoAtencionComoProblema(tbTipoReclamoProblema.getPlazoAtencionComoProblema() == null ? -1 : tbTipoReclamoProblema.getPlazoAtencionComoProblema());
            to.setPlazoAtencionComoReclamo(tbTipoReclamoProblema.getPlazoAtencionComoReclamo() == null ? -1 : tbTipoReclamoProblema.getPlazoAtencionComoReclamo());
            to.setIdTipoDiasTProblema(tbTipoReclamoProblema.getIdTipoDiasT1() == null || tbTipoReclamoProblema.getIdTipoDiasT1().isEmpty() ? "-1" : tbTipoReclamoProblema.getIdTipoDiasT1());
            to.setDescTipoDiasTProblema(tbTipoReclamoProblema.getIdTipoDiasT1() == null || tbTipoReclamoProblema.getIdTipoDiasT1().isEmpty() ? "TIPO PLAZO NO DEFINIDO" : Parametro.getTipoDias(tbTipoReclamoProblema.getIdTipoDiasT1()).getDescripcion());
            to.setIdTipoDiasTReclamo(tbTipoReclamoProblema.getIdTipoDiasT2() == null || tbTipoReclamoProblema.getIdTipoDiasT2().isEmpty() ? "-1" : tbTipoReclamoProblema.getIdTipoDiasT2());
            to.setDescTipoDiasTReclamo(tbTipoReclamoProblema.getIdTipoDiasT2() == null || tbTipoReclamoProblema.getIdTipoDiasT2().isEmpty() ? "TIPO PLAZO NO DEFINIDO" : Parametro.getTipoDias(tbTipoReclamoProblema.getIdTipoDiasT2()).getDescripcion());
            to.setAbreviaturaSunass(tbTipoReclamoProblema.getAbreviaturaSunass());
            to.setIdClaseReclamoT(tbTipoReclamoProblema.getIdClaseReclamoT());
            //to.setDescClaseReclamoT(tbTipoReclamoProblema.getIdClaseReclamoT());
            to.setIdClaseProblemaT(tbTipoReclamoProblema.getIdClaseProblemaT());
            //to.setDescClaseProblemaT(tbTipoReclamoProblema.getIdClaseReclamoT());
            to.setFlagEsReclamo(tbTipoReclamoProblema.getFlagEsReclamo());
            to.setFlagEsProblema(tbTipoReclamoProblema.getFlagEsProblema());
            to.setIdSubtipoFacturacionT(tbTipoReclamoProblema.getIdSubtipoFacturacionT());
            to.setIdTipoReclamoT(tbTipoReclamoProblema.getIdTipoReclamoT());
            to.setIdTipoProblemaT(tbTipoReclamoProblema.getIdTipoProblemaT());
            to.setIdAreaSiguienteT(tbTipoReclamoProblema.getIdAreaSiguienteT());
            to.setReclamoProblema((tbTipoReclamoProblema.getFlagEsReclamo() == true) ? "RECLAMO" : "PROBLEMA");
            to.setFlagHabilitado(tbTipoReclamoProblema.getFlagHabilitado());
        } catch (Exception e) {
            verlog.warn("=Exception convierteTipoReclamoProblema==========", e);
        }
        return to;
    }

    public static List<TO_LocalidadParametros> convierteLocalidadParametrosATO(List<TbLocalidadParametros> lista) {
        List<TO_LocalidadParametros> tol = new ArrayList<TO_LocalidadParametros>(1);

        try {
            if (lista != null) {
                for (TbLocalidadParametros tbLocalidadParametros : lista) {
                    //verlog.debug(tbLocalidadParametros.toString());
                    TO_LocalidadParametros tolp = new TO_LocalidadParametros(tbLocalidadParametros.getIdCorrLocalidadParametro(),
                            tbLocalidadParametros.getHorarioNegociacion01Inicio(), tbLocalidadParametros.getHorarioNegociacion01Fin(),
                            tbLocalidadParametros.getHorarioNegociacion02Inicio(), tbLocalidadParametros.getHorarioNegociacion02Fin(),
                            tbLocalidadParametros.getHorarioInspeccion01Inicio(), tbLocalidadParametros.getHorarioInspeccion01Fin(),
                            tbLocalidadParametros.getHorarioInspeccion02Inicio(), tbLocalidadParametros.getHorarioInspeccion01Fin(),
                            tbLocalidadParametros.getIntervaloNegociaciones(), tbLocalidadParametros.getIntervaloInspecciones(),
                            tbLocalidadParametros.getTbLocalidad());
                    tol.add(tolp);
                }
            }
        } catch (Exception e) {
            verlog.warn("=Exception convierteLocalidadParametrosATO==========", e);
        }
        return tol;
    }

    public static List<TO_Localidad> convierteLocalidadATO(List<TbLocalidad> lista) {
        List<TO_Localidad> to = new ArrayList<TO_Localidad>(1);

        try {
            if (lista != null) {
                for (TbLocalidad tbLocalidad : lista) {
                    verlog.debug(tbLocalidad.toString());
                    TO_Localidad tol = new TO_Localidad(tbLocalidad.getIdCorrLocalidad(), tbLocalidad.getDescripcionLocalidad());
                    to.add(tol);
                }
            }
        } catch (Exception e) {
            verlog.warn("=Exception convierteLocalidadATO==========", e);
        }
        return to;
    }

    public static List<TO_Usuario> convierteUsuarioATO(List<TbUsuario> lista) {
        List<TO_Usuario> to = new ArrayList<TO_Usuario>(1);
        try {
            if (lista != null) {
                for (TbUsuario tbUsuario : lista) {
                    TO_Usuario tol = new TO_Usuario(tbUsuario.getIdUsuario(), tbUsuario.getNombreCalculado());
                    to.add(tol);
                }
            }
        } catch (Exception e) {
            verlog.warn("=Exception convierteUsuarioATO==========", e);
        }
        return to;
    }

    //Se agrego cuando el parametro lista es vacio o nulo
    public static List<TO_Usuario> convierteUsuarioATO(ArrayList lista) {
        List<TO_Usuario> to = new ArrayList<TO_Usuario>(1);
        try {
            if (lista != null) {
                for (TbUsuario tbUsuario : (List<TbUsuario>) lista) {
                    TO_Usuario tol = new TO_Usuario(tbUsuario.getIdUsuario(), tbUsuario.getNombreCalculado());
                    to.add(tol);
                }
            }
        } catch (Exception e) {
            verlog.warn("=Exception convierteUsuarioATO==========", e);
        }
        return to;
    }

    public static List<TO_ObjetoTipo> convierteListaUsuariosATO(List<UsuarioPojo> listaUsuarioPojos) {
        List<TO_ObjetoTipo> lista = null;
        if (listaUsuarioPojos != null) {
            lista = new ArrayList<TO_ObjetoTipo>(listaUsuarioPojos.size());
            for (UsuarioPojo usuario : listaUsuarioPojos) {
                if (usuario.isHabilitado()) {
                    lista.add(new TO_ObjetoTipo(usuario.getIdUsuario(), usuario.getApellidoPaterno() + " " + usuario.getApellidoMaterno() + " " + usuario.getNombres()));
                }
            }
            OrdenaListas.ordenarTO_ObjetoTipoPorDesc(lista, true);
        }
        return lista;
    }

    public static TO_LevantaLecturaRechazo convierteLevantaLecturaRechazoATO(LevantaLecturaRechazo levantaLecturaRechazo) {
        TO_LevantaLecturaRechazo rpta = new TO_LevantaLecturaRechazo();
        if (levantaLecturaRechazo != null) {
            List<TO_LecturaMalFormato> lecturasMalFormato = null;
            List<TO_LecturaSuministroError> lecturasRechazadas = null;
            List<String> mapaMensajes = null;
            HashMap<String, String> mapNombreColumnas = null;
            if (levantaLecturaRechazo.getParseExcelExceptions() != null) {
                lecturasMalFormato = convierteLecturasMalFormatoATO(levantaLecturaRechazo.getParseExcelExceptions());
            }
            if (levantaLecturaRechazo.getLecturas() != null) {
                lecturasRechazadas = convierteLecturaSuministroErrorATO(levantaLecturaRechazo.getLecturas());
            }
            if (levantaLecturaRechazo.getMapaMensajes() != null) {
                mapaMensajes = convierteMapaMensajesATO(levantaLecturaRechazo.getMapaMensajes());
            }
            if (levantaLecturaRechazo.getMapNombreColumnas() != null) {
                mapNombreColumnas = convierteHashMapATO(levantaLecturaRechazo.getMapNombreColumnas());
            }
            rpta.setLecturasMalFormato(lecturasMalFormato);
            rpta.setLecturasRechazadas(lecturasRechazadas);
            rpta.setMapaMensajes(mapaMensajes);
            rpta.setMapNombreColumnas(mapNombreColumnas);
        }
        return rpta;
    }

    public static TO_FicheroCritica convierteFicheroCriticaATO(SubirFicheroCriticas subirFicheroCriticas) {
        TO_FicheroCritica rpta = new TO_FicheroCritica();
        if (rpta != null) {
            List<TO_LecturaMalFormato> lecturasMalFormato = null;
            List<Long> listaRepetidos = null;
            TO_CriticasLecturasMasivo criticasLecturasMasivo = null;
            HashMap<String, String> mapaMensajesParse = null;
            if (subirFicheroCriticas.getListaParse() != null) {
                lecturasMalFormato = convierteLecturasMalFormatoATO(subirFicheroCriticas.getListaParse());
            }
            if (subirFicheroCriticas.getListaRepetidos() != null) {
                listaRepetidos = convierteListaRepetidosATO(subirFicheroCriticas.getListaRepetidos());
            }
            if (subirFicheroCriticas.getCriticasLecturasMasivo() != null) {
                criticasLecturasMasivo = convierteCriticaslecturasMasivoATO(subirFicheroCriticas.getCriticasLecturasMasivo());
            }
            if (subirFicheroCriticas.getMapaMensajesParse() != null) {
                mapaMensajesParse = convierteHashMapATO(subirFicheroCriticas.getMapaMensajesParse());
            }
            rpta.setLecturasMalFormato(lecturasMalFormato);
            rpta.setListaRepetidos(listaRepetidos);
            rpta.setCriticasLecturasMasivo(criticasLecturasMasivo);
            rpta.setMapaMensajesParse(mapaMensajesParse);
        }
        return rpta;
    }

    public static List<TO_LecturaMalFormato> convierteLecturasMalFormatoATO(List<ParseExcelException> lecturaMalFormato) {
        List<TO_LecturaMalFormato> rpta = new ArrayList<TO_LecturaMalFormato>(1);
        for (ParseExcelException lmf : lecturaMalFormato) {
            TO_LecturaMalFormato lmf_aux = new TO_LecturaMalFormato();
            lmf_aux.setFila(lmf.getFila());
            lmf_aux.setColumna(lmf.getColumna());
            lmf_aux.setContenido(lmf.getContenido());
            lmf_aux.setTipo(lmf.getTipo().toString());
            rpta.add(lmf_aux);
        }
        return rpta;
    }

    public static List<String> convierteMapaMensajesATO(ArrayList<String> mensajes) {
        List<String> rpta = new ArrayList<String>(1);
        for (String msj : mensajes) {
            rpta.add(msj);
        }
        return rpta;
    }

    public static HashMap<String, String> convierteHashMapATO(HashMap<String, String> map) {
        HashMap<String, String> rpta = new HashMap<String, String>();
        for (Entry<String, String> mnc : map.entrySet()) {
            rpta.put(mnc.getKey(), mnc.getValue());
        }
        return rpta;
    }

    public static List<Long> convierteListaRepetidosATO(List<TableBeanBindingFileExcelCriticas> listaRepetidos) {
        List<Long> rpta = new ArrayList<Long>(1);
        for (TableBeanBindingFileExcelCriticas repetido : listaRepetidos) {
            rpta.add(repetido.getNumInscripcion());
        }
        return rpta;
    }

    public static TO_CriticasLecturasMasivo convierteCriticaslecturasMasivoATO(TO_CriticasLecturasMasivo criticasLecturasMasivo) {
        TO_CriticasLecturasMasivo rpta = new TO_CriticasLecturasMasivo();
        rpta = criticasLecturasMasivo;
        return rpta;
    }

    public static List<TO_LecturaSuministroError> convierteLecturaSuministroErrorATO(ArrayList<LecturaSuministroError> lecturaSuministroError) {
        List<TO_LecturaSuministroError> rpta = new ArrayList<TO_LecturaSuministroError>(1);
        for (LecturaSuministroError lse : lecturaSuministroError) {
            TO_LecturaSuministroError lse_aux = new TO_LecturaSuministroError();
            lse_aux.setId(lse.getId());
            lse_aux.setNumInscripcion(lse.getNumInscripcion());
            lse_aux.setError(lse.getError());
            rpta.add(lse_aux);
        }
        return rpta;
    }

    public static List<TO_ReciboFacturacionCobradoPorEntidadFinancieraObservado> convierteListaRecibosObservadosATO(RecibosFacturacionCobradosPorEntidadesFinancierasObservados recibosFacturacionCobradosPorEntidadesFinancierasObservados) {
        List<TO_ReciboFacturacionCobradoPorEntidadFinancieraObservado> lista = null;
        if (recibosFacturacionCobradosPorEntidadesFinancierasObservados != null) {
            List<RecibosFacturacionCobradosPorEntidadesFinancierasRechazados> listaRecibosRechazados = recibosFacturacionCobradosPorEntidadesFinancierasObservados.getListaRecibosObservados();
            lista = new ArrayList<TO_ReciboFacturacionCobradoPorEntidadFinancieraObservado>(listaRecibosRechazados.size());
            for (RecibosFacturacionCobradosPorEntidadesFinancierasRechazados recibo : listaRecibosRechazados) {
                TO_ReciboFacturacionCobradoPorEntidadFinancieraObservado toRecibo = new TO_ReciboFacturacionCobradoPorEntidadFinancieraObservado();
                toRecibo.setNumInscripcion(recibo.getNumInscripcion());
                toRecibo.setFechaPago(recibo.getFechaPago() != null ? new Fecha(recibo.getFechaPago()).getFecha() : null);
                toRecibo.setFechaVencimiento(recibo.getFechaVencimiento() != null ? new Fecha(recibo.getFechaVencimiento()).getFecha() : null);
                toRecibo.setMotivoObservacion(recibo.getMotivoObservacion());
                lista.add(toRecibo);
            }
        }
        return lista;
    }

    public static TO_ResultadoArchivoCobradoEntidadFinanciera convierteResultadoArchivoEntidadFinancieraATO(TO_ResultadoArchivoCobradoEntidadFinanciera resultado) {
        TO_ResultadoArchivoCobradoEntidadFinanciera toResultadoArchivoCobradoEntidadFinanciera = null;
        if (resultado != null) {
            toResultadoArchivoCobradoEntidadFinanciera = new TO_ResultadoArchivoCobradoEntidadFinanciera();
            toResultadoArchivoCobradoEntidadFinanciera.setListRecibosPorPagar(resultado.getListRecibosPorPagar());
            toResultadoArchivoCobradoEntidadFinanciera.setListRecibosPagosDobles(resultado.getListRecibosPagosDobles());
            toResultadoArchivoCobradoEntidadFinanciera.setListRecibosYaProcesados(resultado.getListRecibosYaProcesados());
            toResultadoArchivoCobradoEntidadFinanciera.setListRecibosNoEncontrados(resultado.getListRecibosNoEncontrados());
        }
        return toResultadoArchivoCobradoEntidadFinanciera;
    }

    public static ArrayList<TO_Cargo> convierteCargosATO(List<TbCargosSuministro> listaTbCargos) {
        ArrayList<TO_Cargo> respuesta = new ArrayList<TO_Cargo>();

        if (listaTbCargos != null) {
            for (TbCargosSuministro listaCargosSuministro : listaTbCargos) {
                TO_Cargo to = new TO_Cargo();
                to.setIdCargo(listaCargosSuministro.getIdCorrCargosSuministro());
                to.setIdConcepto(listaCargosSuministro.getTbConceptos().getIdConcepto());
                to.setConcepto(listaCargosSuministro.getTbConceptos().getDescripcion());
                to.setMonto(listaCargosSuministro.getMonto());
                to.setFechaRegistro(new Fecha(listaCargosSuministro.getFechaRegistro()).getFecha());

                respuesta.add(to);
            }
        }
        return respuesta;
    }

    public static List<TO_Zonal> convierteZonalATO(List<TbZonal> lista) {
        //verlog.debug("convierteZonalATO: ");
        List<TO_Zonal> to = new ArrayList<TO_Zonal>(1);
        try {
            if (lista != null) {
                for (TbZonal tbZonal : lista) {
                    verlog.debug("convierteZonalATO: " + tbZonal.toString());
                    TO_Zonal tol = new TO_Zonal(tbZonal.getIdCorrZonal(), tbZonal.getDescripcionZonal());
                    to.add(tol);
                }
            }
        } catch (Exception e) {
            verlog.warn("=Exception convierteZonalATO==========", e);
        }
        return to;
    }

    public static TO_Convenio convierteConvenioATO(TbConvenio tbConvenio) {
        TO_Convenio dataConvenio = null;
        try {
            if (tbConvenio != null) {
                String fechaCelebracion = tbConvenio.getFechaCelebracion() == null ? "" : new Fecha(tbConvenio.getFechaCelebracion()).getFecha();
                String fechaTermino = tbConvenio.getFechaTermino() == null ? "" : new Fecha(tbConvenio.getFechaTermino()).getFecha();
                Long idCorrConvenios = tbConvenio.getIdCorrConvenios();
                String idEstadoConvenioT = tbConvenio.getIdEstadoConvenioT();
                String idTipoConvenioT = tbConvenio.getIdTipoConvenioT();
                Parametro tipoConvenio = Parametro.getTipoConvenio(idTipoConvenioT);
                Parametro estadoConvenio = Parametro.getEstadoConvenio(idEstadoConvenioT);

                dataConvenio = new TO_Convenio();
                dataConvenio.setIdCorrConvenios(idCorrConvenios);
                dataConvenio.setFechaCelebracion(fechaCelebracion);
                dataConvenio.setFechaTermino(fechaTermino);
                dataConvenio.setIdEstadoConvenioT(idEstadoConvenioT);
                dataConvenio.setIdTipoConvenioT(idTipoConvenioT);
                dataConvenio.setTipoConvenioT(tipoConvenio.getDescripcion());
                dataConvenio.setEstadoConvenioT(estadoConvenio.getDescripcion());
            }

        } catch (Exception e) {
            verlog.warn("=Exception convierteListaConvenioATO==========", e);
        }
        return dataConvenio;
    }

    public static List<TO_ObjetoTipo> convierteListaServiceATO(ArrayList lista) {
        return convierteServiceObjetoTipo(lista);
    }

    public static List<TO_ObjetoTipo> convierteListaServiceATO(List<TbService> lista) {
        return convierteServiceObjetoTipo(lista);
    }

    public static List<TO_ObjetoTipo> convierteServiceObjetoTipo(List<TbService> lista) {
        List<TO_ObjetoTipo> tol = new ArrayList(1);
        for (TbService tbService : lista) {
            TO_ObjetoTipo tO_ObjetoTipo = new TO_ObjetoTipo(tbService.getIdCorrTbService().toString(), tbService.getDescripcion());
            tol.add(tO_ObjetoTipo);
        }
        return tol;
    }

    public static List<TO_ObjetoTipo> convierteListaImpedimentosATO(ArrayList lista) {
        return convierteListaImpedimentosObjetoTipo(lista);
    }

    public static List<TO_ObjetoTipo> convierteListaImpedimentosATO(List<TbTipoObservacion> lista) {
        return convierteListaImpedimentosObjetoTipo(lista);
    }

    public static List<TO_ObjetoTipo> convierteListaImpedimentosObjetoTipo(List<TbTipoObservacion> lista) {
        List<TO_ObjetoTipo> tol = new ArrayList(1);
        for (TbTipoObservacion tbTipoObservacion : lista) {
            TO_ObjetoTipo tO_ObjetoTipo = new TO_ObjetoTipo(tbTipoObservacion.getCodTipoObservacion(), tbTipoObservacion.getDescripcion());
            tol.add(tO_ObjetoTipo);
        }
        return tol;
    }

    public static TO_HistoricoCortesReaperturasSuministro convierteHistoricoCortesReaperturasSuministroATO(TbCliente cliente, TbSuministro tb, List<TableBeanBinding_HistoricoCortesReaperturasSuministro> listaHistorico) {
        TO_HistoricoCortesReaperturasSuministro thm = new TO_HistoricoCortesReaperturasSuministro();
        thm.setNombre(cliente.getTbClientePK().getIdCliente() + " - " + tb.getNombreTitularSuministro());
        thm.setDireccion(HelperCadenas.convierteComillasQuotHtml(tb.getDireccionTitularSuministro()));
        thm.setCodCatastral(tb.getTbPredio().getTbManzana().getTbManzanaPK().getIdProvincia()
                + "." + tb.getTbPredio().getTbManzana().getTbManzanaPK().getIdDistrito()
                + "." + tb.getTbPredio().getTbManzana().getTbManzanaPK().getIdSectorComercial()
                + "." + tb.getTbPredio().getTbManzana().getTbManzanaPK().getIdManzana()
                + "." + tb.getTbPredio().getLote()
                + "." + tb.getTbPredio().getSublote());
        thm.setListaHistorico(listaHistorico);
        thm.setSumiActivo(tb.getHabilitado());
        return thm;
    }

    public static TO_HistoricoLecturasCriticasSuministro convierteHistoricoLecturasCriticasSuministroATO(TbCliente cliente, TbSuministro tb, List<TableBeanBinding_HistoricoLecturasCriticas> listaHistorico) {
        TO_HistoricoLecturasCriticasSuministro thm = new TO_HistoricoLecturasCriticasSuministro();
        thm.setNombre(cliente.getTbClientePK().getIdCliente() + " - " + tb.getNombreTitularSuministro());
        thm.setDireccion(HelperCadenas.convierteComillasQuotHtml(tb.getDireccionTitularSuministro()));
        thm.setCodCatastral(tb.getTbPredio().getTbManzana().getTbManzanaPK().getIdProvincia()
                + "." + tb.getTbPredio().getTbManzana().getTbManzanaPK().getIdDistrito()
                + "." + tb.getTbPredio().getTbManzana().getTbManzanaPK().getIdSectorComercial()
                + "." + tb.getTbPredio().getTbManzana().getTbManzanaPK().getIdManzana()
                + "." + tb.getTbPredio().getLote()
                + "." + tb.getTbPredio().getSublote());
        thm.setListaHistorico(listaHistorico);
        thm.setSumiActivo(tb.getHabilitado());
        return thm;
    }

    public static TO_SuministroParaRedactarCarta convierteSuministroParaRedactarCartaATO(TbCliente cliente, TbSuministro tb, TO_CartaUsuarioParametros tO_CartaUsuarioParametros) {
        TO_SuministroParaRedactarCarta thm = new TO_SuministroParaRedactarCarta();
        thm.setNombre(cliente.getTbClientePK().getIdCliente() + " - " + tb.getNombreTitularSuministro());
        thm.setDireccion(HelperCadenas.convierteComillasQuotHtml(tb.getDireccionTitularSuministro()));
        thm.setCodCatastral(tb.getTbPredio().getTbManzana().getTbManzanaPK().getIdProvincia()
                + "." + tb.getTbPredio().getTbManzana().getTbManzanaPK().getIdDistrito()
                + "." + tb.getTbPredio().getTbManzana().getTbManzanaPK().getIdSectorComercial()
                + "." + tb.getTbPredio().getTbManzana().getTbManzanaPK().getIdManzana()
                + "." + tb.getTbPredio().getLote()
                + "." + tb.getTbPredio().getSublote());
        thm.settO_CartaUsuarioParametros(tO_CartaUsuarioParametros);
        thm.setSumiActivo(tb.getHabilitado());
        return thm;
    }

    public static List<TO_ObjetoTipo> convierteListaModelosCartasUsuarioATO(ArrayList lista) {
        return convierteListaModelosCartasUsuarioObjetoTipo(lista);
    }

    public static List<TO_ObjetoTipo> convierteListaModelosCartasUsuarioATO(List<TbModelosCartasUsuario> lista) {
        return convierteListaModelosCartasUsuarioObjetoTipo(lista);
    }

    public static List<TO_ObjetoTipo> convierteListaModelosCartasUsuarioObjetoTipo(List<TbModelosCartasUsuario> lista) {
        List<TO_ObjetoTipo> tol = new ArrayList(1);
        for (TbModelosCartasUsuario tbModelosCartasUsuario : lista) {
            TO_ObjetoTipo tO_ObjetoTipo = new TO_ObjetoTipo(tbModelosCartasUsuario.getIdModeloCartaUsuario().toString(), tbModelosCartasUsuario.getDescripcionAsunto());
            tol.add(tO_ObjetoTipo);
        }
        return tol;
    }

    public static List<TO_Periodo> convierteListaPeriodosATO(List<TbPeriodo> listaPeriodo) {
        List<TO_Periodo> lista = new ArrayList<TO_Periodo>(1);
        if (listaPeriodo != null) {
            for (TbPeriodo temp : listaPeriodo) {
                TO_Periodo to = new TO_Periodo();
                to.setIdPeriodoAnio(temp.getTbPeriodoPK().getIdPeriodoAnio());
                to.setIdPeriodoMes(temp.getTbPeriodoPK().getIdPeriodoMes());
                String periodo = String.format("%02d", to.getIdPeriodoMes()) + "/" + to.getIdPeriodoAnio();
                to.setPeriodo(periodo);
                to.setTasaInteres(temp.getTasaInteres());
                to.setFlagCerrado(temp.getFlagCerrado());
                lista.add(to);
            }
        }
        return lista;
    }

    public static List<TO_ObjetoTipo> listaTipoMomentosAsientosContablesATO() {
        List<Parametro> listaMomentosParametros = Parametro.getListaTipoMomentosAsientosContables();
        List<TO_ObjetoTipo> tol = new ArrayList(1);
        for (Parametro parametro : listaMomentosParametros) {
            TO_ObjetoTipo tO_ObjetoTipo = new TO_ObjetoTipo(parametro.getVal(), parametro.getDescripcion());
            tO_ObjetoTipo.setTipo(parametro.getAbreviatura() != null ? HelperCadenas.convierteComillasQuotHtml(parametro.getAbreviatura()) : "NO");
            tol.add(tO_ObjetoTipo);
        }
        return tol;
    }

    public static List<TO_ObjetoTipo> listaTipoDocumentoPagoATO() {
        List<Parametro> listaMomentosParametros = Parametro.getListaTipoDocumentoPago();
        List<TO_ObjetoTipo> tol = new ArrayList(1);
        for (Parametro parametro : listaMomentosParametros) {
            TO_ObjetoTipo tO_ObjetoTipo = new TO_ObjetoTipo(parametro.getVal(), parametro.getDescripcion());
            tO_ObjetoTipo.setTipo(parametro.getAbreviatura() != null ? HelperCadenas.convierteComillasQuotHtml(parametro.getAbreviatura()) : "NO");
            tol.add(tO_ObjetoTipo);
        }
        return tol;
    }

    public static List<TO_ObjetoTipo> listaTipoMovimientoAsientoContableATO() {
        List<Parametro> listaMomentosParametros = Parametro.getListaTipoMovimientoAsientoContable();
        List<TO_ObjetoTipo> tol = new ArrayList(1);
        for (Parametro parametro : listaMomentosParametros) {
            TO_ObjetoTipo tO_ObjetoTipo = new TO_ObjetoTipo(parametro.getVal(), parametro.getDescripcion());
            tO_ObjetoTipo.setTipo(parametro.getAbreviatura() != null ? HelperCadenas.convierteComillasQuotHtml(parametro.getAbreviatura()) : "NO");
            tol.add(tO_ObjetoTipo);
        }
        return tol;
    }

    public static List<TO_ObjetoTipo> listaTipoDocumentoSustentoATO() {
        List<Parametro> listaMomentosParametros = Parametro.getListaTipoDocumentoSustentoAsientosContables();
        List<TO_ObjetoTipo> tol = new ArrayList(1);
        for (Parametro parametro : listaMomentosParametros) {
            TO_ObjetoTipo tO_ObjetoTipo = new TO_ObjetoTipo(parametro.getVal(), parametro.getDescripcion());
            tO_ObjetoTipo.setTipo(parametro.getAbreviatura() != null ? HelperCadenas.convierteComillasQuotHtml(parametro.getAbreviatura()) : "NO");
            tol.add(tO_ObjetoTipo);
        }
        return tol;
    }

    public static List<TO_ObjetoTipo> listaTipoTipoBusquedaEmpresarialATO() {
        List<Parametro> listaMomentosParametros = Parametro.getListaTipoBusquedaEmpresarial();
        List<TO_ObjetoTipo> tol = new ArrayList(1);
        for (Parametro parametro : listaMomentosParametros) {
            TO_ObjetoTipo tO_ObjetoTipo = new TO_ObjetoTipo(parametro.getVal(), parametro.getDescripcion());
            tO_ObjetoTipo.setTipo(parametro.getAbreviatura() != null ? HelperCadenas.convierteComillasQuotHtml(parametro.getAbreviatura()) : "NO");
            tol.add(tO_ObjetoTipo);
        }
        return tol;
    }

    public static List<TO_ObjetoTipo> listaTipoTipoNotaCreditoDebitoATO() {
        List<Parametro> listaMomentosParametros = Parametro.getListaTipoNotaCreditoDebito();
        List<TO_ObjetoTipo> tol = new ArrayList(1);
        for (Parametro parametro : listaMomentosParametros) {
            TO_ObjetoTipo tO_ObjetoTipo = new TO_ObjetoTipo(parametro.getVal(), parametro.getDescripcion());
            tO_ObjetoTipo.setTipo(parametro.getAbreviatura() != null ? HelperCadenas.convierteComillasQuotHtml(parametro.getAbreviatura()) : "NO");
            tol.add(tO_ObjetoTipo);
        }
        return tol;
    }

    public static List<TO_ObjetoTipo> listaTipoClaseActividadServATO() {
        List<Parametro> listaMomentosParametros = Parametro.getListaTipoClaseActividadServ();
        List<TO_ObjetoTipo> tol = new ArrayList(1);
        for (Parametro parametro : listaMomentosParametros) {
            TO_ObjetoTipo tO_ObjetoTipo = new TO_ObjetoTipo(parametro.getVal(), parametro.getDescripcion());
            tO_ObjetoTipo.setTipo(parametro.getAbreviatura() != null ? HelperCadenas.convierteComillasQuotHtml(parametro.getAbreviatura()) : "NO");
            tol.add(tO_ObjetoTipo);
        }
        return tol;
    }

    public static TO_ProyectoConexiones convierteTbProyectoConexionesATO(TbProyectoConexiones tbProyectoConexiones) {
        TO_ProyectoConexiones toProyectoConexiones = null;
        if (tbProyectoConexiones != null) {
            toProyectoConexiones = new TO_ProyectoConexiones();
            toProyectoConexiones.setIdCorrProyectoConexiones(tbProyectoConexiones.getIdCorrProyectoConexiones());
            toProyectoConexiones.setNombreProyecto(tbProyectoConexiones.getNombreProyecto());
            toProyectoConexiones.setFechaInicio(new Fecha(tbProyectoConexiones.getFechaInicio()).getFecha());
            toProyectoConexiones.setFechaFin(new Fecha(tbProyectoConexiones.getFechaFin()).getFecha());
            toProyectoConexiones.setIdProvincia(tbProyectoConexiones.getIdProvincia());
            toProyectoConexiones.setIdDistrito(tbProyectoConexiones.getIdDistrito());
            toProyectoConexiones.setIdOrigenConexionFisicaT(String.valueOf(tbProyectoConexiones.getIdOrigenConexionFisicaT()));
            toProyectoConexiones.setIdTipoServicioT(tbProyectoConexiones.getIdTipoServicioT());
            toProyectoConexiones.setDescServicio(Parametro.getTipoServicio(tbProyectoConexiones.getIdTipoServicioT()).getDescripcion());
            toProyectoConexiones.setCostoConexionAgua(tbProyectoConexiones.getCostoConexionAgua());
            toProyectoConexiones.setCostoConexionDesague(tbProyectoConexiones.getCostoConexionDesague());
        }
        return toProyectoConexiones;
    }

    public static List<TO_ObjetoTipo> listaTipoOrigenNotaCobranzaATO() {
        List<Parametro> listaMomentosParametros = Parametro.getListaTipoOrigenNotaCobranza();
        List<TO_ObjetoTipo> tol = new ArrayList(1);
        for (Parametro parametro : listaMomentosParametros) {
            TO_ObjetoTipo tO_ObjetoTipo = new TO_ObjetoTipo(parametro.getVal(), parametro.getDescripcion());
            tO_ObjetoTipo.setTipo(parametro.getAbreviatura() != null ? HelperCadenas.convierteComillasQuotHtml(parametro.getAbreviatura()) : "NO");
            tol.add(tO_ObjetoTipo);
        }
        return tol;
    }

    public static List<TO_ObjetoTipo> listaTipoEstadoDepositoComercialATO() {
        List<Parametro> listaMomentosParametros = Parametro.getListaTipoEstadoDepositoComercial();
        List<TO_ObjetoTipo> tol = new ArrayList(1);
        for (Parametro parametro : listaMomentosParametros) {
            TO_ObjetoTipo tO_ObjetoTipo = new TO_ObjetoTipo(parametro.getVal(), parametro.getDescripcion());
            tO_ObjetoTipo.setTipo(parametro.getAbreviatura() != null ? HelperCadenas.convierteComillasQuotHtml(parametro.getAbreviatura()) : "NO");
            tol.add(tO_ObjetoTipo);
        }
        return tol;
    }

    public static List<TO_ObjetoTipo> listaTipoDenominacionMonedaATO() {
        List<Parametro> listaMomentosParametros = Parametro.getListaTipoDenominacionMoneda();
        List<TO_ObjetoTipo> tol = new ArrayList(1);
        for (Parametro parametro : listaMomentosParametros) {
            TO_ObjetoTipo tO_ObjetoTipo = new TO_ObjetoTipo(parametro.getVal(), parametro.getDescripcion());
            tO_ObjetoTipo.setTipo(parametro.getAbreviatura() != null ? HelperCadenas.convierteComillasQuotHtml(parametro.getAbreviatura()) : "NO");
            tol.add(tO_ObjetoTipo);
        }
        return tol;
    }

    public static List<TO_ObjetoTipo> listaTipoChequeTransferenciaATO() {
        List<Parametro> listaMomentosParametros = Parametro.getListaTipoChequeTransferencia();
        List<TO_ObjetoTipo> tol = new ArrayList(1);
        for (Parametro parametro : listaMomentosParametros) {
            TO_ObjetoTipo tO_ObjetoTipo = new TO_ObjetoTipo(parametro.getVal(), parametro.getDescripcion());
            tO_ObjetoTipo.setTipo(parametro.getAbreviatura() != null ? HelperCadenas.convierteComillasQuotHtml(parametro.getAbreviatura()) : "NO");
            tol.add(tO_ObjetoTipo);
        }
        return tol;
    }

    public static List<TO_BancoEmpresaCtaCte> convierteBancoEmpresaCtaCteATO(List<TbBancoEmpresaCuentaCorriente> lista) {
        List<TO_BancoEmpresaCtaCte> tol = new ArrayList<TO_BancoEmpresaCtaCte>(1);
        try {
            if (lista != null && lista.size() > 0) {
                for (TbBancoEmpresaCuentaCorriente tbBancoEmpresaCuentaCorriente : lista) {
                    TO_BancoEmpresaCtaCte tO_BancoEmpresaCtaCte = new TO_BancoEmpresaCtaCte();
                    tO_BancoEmpresaCtaCte.setIdBancoEmpresaCtaCte(tbBancoEmpresaCuentaCorriente.getIdCorrBancoEmpresaCuentaCorriente());
                    tO_BancoEmpresaCtaCte.setIdBancoEmpresa(tbBancoEmpresaCuentaCorriente.getTbBancoEmpresa().getIdCorrBancoEmpresa());
                    tO_BancoEmpresaCtaCte.setNumeroCtaCte(tbBancoEmpresaCuentaCorriente.getNumeroCuentaCorriente());
                    tO_BancoEmpresaCtaCte.setNumeroCtaContable(tbBancoEmpresaCuentaCorriente.getCuentaContableBancos());
                    tol.add(tO_BancoEmpresaCtaCte);
                }
            }
        } catch (Exception e) {
            verlog.warn("=Exception convierteBancoEmpresaCtaCteATO==========", e);
        }
        return tol;
    }

    public static List<TO_ObjetoTipo> listaTipoBusquedaTipoDocumentoATO() {
        List<Parametro> listaMomentosParametros = Parametro.getListaTipoBusquedaTipoDocumento();
        List<TO_ObjetoTipo> tol = new ArrayList(1);
        for (Parametro parametro : listaMomentosParametros) {
            TO_ObjetoTipo tO_ObjetoTipo = new TO_ObjetoTipo(parametro.getVal(), parametro.getDescripcion());
            tO_ObjetoTipo.setTipo(parametro.getAbreviatura() != null ? HelperCadenas.convierteComillasQuotHtml(parametro.getAbreviatura()) : "NO");
            tol.add(tO_ObjetoTipo);
        }
        return tol;
    }

    public static List<TO_MetasZonales> convierteListMetasZonalATO(List<TbMetasZonales> lista) {
        List<TO_MetasZonales> listaTO = new ArrayList(1);
        for (TbMetasZonales meta : lista) {
            TO_MetasZonales toMeta = new TO_MetasZonales();
            toMeta.setIdCorrZonal(meta.getTbZonal().getIdCorrZonal());
            toMeta.setMetaCobranzaPMO(meta.getMetaCobranzaPmo());
            toMeta.setMetaCobranzaPlanOperativo(meta.getMetaCobranzaPlanOperativo());
            listaTO.add(toMeta);
        }
        return listaTO;
    }

    public static List<TO_ObjetoTipo> listaTipoAccionCorteATO() {
        List<Parametro> listaMomentosParametros = Parametro.getListaTipoAccionCorte();
        List<TO_ObjetoTipo> tol = new ArrayList(1);
        for (Parametro parametro : listaMomentosParametros) {
            TO_ObjetoTipo tO_ObjetoTipo = new TO_ObjetoTipo(parametro.getVal(), parametro.getDescripcion());
            tO_ObjetoTipo.setTipo(parametro.getAbreviatura() != null ? HelperCadenas.convierteComillasQuotHtml(parametro.getAbreviatura()) : "NO");
            tol.add(tO_ObjetoTipo);
        }
        return tol;
    }

    public static List<TO_ObjetoTipo> listaCasoAplicacionCorteATO() {
        List<Parametro> listaMomentosParametros = Parametro.getListaCasoAplicacionCierreSimple();
        List<TO_ObjetoTipo> tol = new ArrayList(1);
        for (Parametro parametro : listaMomentosParametros) {
            TO_ObjetoTipo tO_ObjetoTipo = new TO_ObjetoTipo(parametro.getVal(), parametro.getDescripcion());
            tO_ObjetoTipo.setTipo(parametro.getAbreviatura() != null ? HelperCadenas.convierteComillasQuotHtml(parametro.getAbreviatura()) : "NO");
            tol.add(tO_ObjetoTipo);
        }
        return tol;
    }

    public static List<TO_ObjetoTipo> listaTipoAccionLevantamiento() {
        List<Parametro> listaMomentosParametros = Parametro.getListaTipoAccionLevantamiento();
        List<TO_ObjetoTipo> tol = new ArrayList(1);
        for (Parametro parametro : listaMomentosParametros) {
            TO_ObjetoTipo tO_ObjetoTipo = new TO_ObjetoTipo(parametro.getVal(), parametro.getDescripcion());
            tO_ObjetoTipo.setTipo(parametro.getAbreviatura() != null ? HelperCadenas.convierteComillasQuotHtml(parametro.getAbreviatura()) : "NO");
            tol.add(tO_ObjetoTipo);
        }
        return tol;
    }

    public static List<TO_ObjetoTipo> listaFrecuenciaDias_CalidadATO() {
        List<Parametro> listaMomentosParametros = Parametro.getListaFrecuenciaDias_CalidadATO();
        List<TO_ObjetoTipo> tol = new ArrayList(1);
        for (Parametro parametro : listaMomentosParametros) {
            TO_ObjetoTipo tO_ObjetoTipo = new TO_ObjetoTipo(parametro.getVal(), parametro.getDescripcion());
            tO_ObjetoTipo.setTipo(parametro.getAbreviatura() != null ? HelperCadenas.convierteComillasQuotHtml(parametro.getAbreviatura()) : "NO");
            tol.add(tO_ObjetoTipo);
        }
        return tol;
    }

    public static List<TO_Voucher> convierteListaVouchersATO(List<TbDepositosComercialesVouchersBancarios> listaVouchers) {
        List<TO_Voucher> listaTO = new ArrayList<TO_Voucher>();
        TbDepositosComerciales deposito;
        TO_Voucher toVoucher;
        TbCars cars;
        TbCheque cheque;
        TbBancoEmpresa banco;
        for (TbDepositosComercialesVouchersBancarios voucher : listaVouchers) {
            toVoucher = new TO_Voucher();
            deposito = voucher.getTbDepositosComerciales();
            cars = deposito.getTbCars();
            cheque = voucher.getTbCheque();
            banco = voucher.getTbBancoEmpresa();
            toVoucher.setIdCorrVoucher(voucher.getIdCorrDepositosComercialesVouchersBancarios());
            toVoucher.setNumOperacion(voucher.getNumeroOperacion());
            toVoucher.setIdCorrBanco(banco.getIdCorrBancoEmpresa());
            toVoucher.setDescBanco(banco.getDescripcion());
            toVoucher.setMontoDeposito(voucher.getImporteDeposito());
            toVoucher.setIdEstadoVoucherT(voucher.getIdEstadoVoucherT());
            toVoucher.setDescEstadoVoucherT(Parametro.getEstadoVoucher(voucher.getIdEstadoVoucherT()).getDescripcion());
            toVoucher.setDescOficinaCars(cars != null ? cars.getNombre() : deposito.getTbOficinaRecaudacion().getDescripcion());
            toVoucher.setIdCorrCheque(cheque != null ? cheque.getIdCorrCheque() : 0L);
            toVoucher.setCodigoCheque(cheque != null ? cheque.getCodigoGenerado() : "---");
            toVoucher.setNumCtaCte(voucher.getNumeroCuentaCorrienteDeposito());
            toVoucher.setIdCorrTicket(deposito.getIdCorrDepositosComerciales());
            toVoucher.setFechaDeposito(new Fecha(voucher.getFechaDeposito()).getFecha());
            toVoucher.setHoraDeposito(new Fecha(voucher.getHoraDeposito()).getHoraFormateada());
            toVoucher.setDiferencialDeposito(voucher.getDiferencialDeposito());
            toVoucher.setMontoTicket(voucher.getImporteDeposito().add(voucher.getDiferencialDeposito()));
            toVoucher.setObservaciones(voucher.getObservaciones());
            listaTO.add(toVoucher);
        }
        return listaTO;
    }

    public static List<TO_ObjetoTipo> listaOperacionesCatastro_ReporteATO() {
        List<Parametro> listaMomentosParametros = Parametro.getListaOperacionesCatastro_ReporteATO();
        List<TO_ObjetoTipo> tol = new ArrayList(1);
        for (Parametro parametro : listaMomentosParametros) {
            TO_ObjetoTipo tO_ObjetoTipo = new TO_ObjetoTipo(parametro.getVal(), parametro.getDescripcion());
            tO_ObjetoTipo.setTipo(parametro.getAbreviatura() != null ? HelperCadenas.convierteComillasQuotHtml(parametro.getAbreviatura()) : "NO");
            tol.add(tO_ObjetoTipo);
        }
        return tol;
    }

    public static List<TO_ObjetoTipo> listaTipoServicio_ReporteATO() {
        List<Parametro> listaParametros = Parametro.getListaTipoServicio_ReporteATO();
        List<TO_ObjetoTipo> tol = new ArrayList(1);
        for (Parametro parametro : listaParametros) {
            TO_ObjetoTipo tO_ObjetoTipo = new TO_ObjetoTipo(parametro.getVal(), parametro.getDescripcion());
            tO_ObjetoTipo.setTipo(parametro.getAbreviatura() != null ? HelperCadenas.convierteComillasQuotHtml(parametro.getAbreviatura()) : "NO");
            tol.add(tO_ObjetoTipo);
        }
        return tol;
    }

    public static List<TO_ObjetoTipo> listaEstadosSituacionalesPrograma() {
        List<Parametro> listaMomentosParametros = Parametro.getListaEstadosSituacionalesPrograma();
        List<TO_ObjetoTipo> tol = new ArrayList(1);
        for (Parametro parametro : listaMomentosParametros) {
            TO_ObjetoTipo tO_ObjetoTipo = new TO_ObjetoTipo(parametro.getVal(), parametro.getDescripcion());
            tO_ObjetoTipo.setTipo(parametro.getAbreviatura() != null ? HelperCadenas.convierteComillasQuotHtml(parametro.getAbreviatura()) : "NO");
            tol.add(tO_ObjetoTipo);
        }
        return tol;
    }

    public static List<TO_ObjetoTipo> listaTipoPrograma() {
        List<Parametro> listaMomentosParametros = Parametro.getListaTipoPrograma();
        List<TO_ObjetoTipo> tol = new ArrayList(1);
        for (Parametro parametro : listaMomentosParametros) {
            TO_ObjetoTipo tO_ObjetoTipo = new TO_ObjetoTipo(parametro.getVal(), parametro.getDescripcion());
            tO_ObjetoTipo.setTipo(parametro.getAbreviatura() != null ? HelperCadenas.convierteComillasQuotHtml(parametro.getAbreviatura()) : "NO");
            tol.add(tO_ObjetoTipo);
        }
        return tol;
    }

    public static List<TO_ObjetoTipo> listaTrimestres() {
        List<Parametro> listaMomentosParametros = Parametro.getListaTrimestre();
        List<TO_ObjetoTipo> tol = new ArrayList(1);
        for (Parametro parametro : listaMomentosParametros) {
            TO_ObjetoTipo tO_ObjetoTipo = new TO_ObjetoTipo(parametro.getVal(), parametro.getDescripcion());
            tO_ObjetoTipo.setTipo(parametro.getAbreviatura() != null ? HelperCadenas.convierteComillasQuotHtml(parametro.getAbreviatura()) : "NO");
            tol.add(tO_ObjetoTipo);
        }
        return tol;
    }

    public static List<TO_ObjetoTipo> listaSemestres() {
        List<Parametro> listaMomentosParametros = Parametro.getListaSemestre();
        List<TO_ObjetoTipo> tol = new ArrayList(1);
        for (Parametro parametro : listaMomentosParametros) {
            TO_ObjetoTipo tO_ObjetoTipo = new TO_ObjetoTipo(parametro.getVal(), parametro.getDescripcion());
            tO_ObjetoTipo.setTipo(parametro.getAbreviatura() != null ? HelperCadenas.convierteComillasQuotHtml(parametro.getAbreviatura()) : "NO");
            tol.add(tO_ObjetoTipo);
        }
        return tol;
    }

    public static TO_CisternaPlacas convierteTbCisternaPlacasATO(TbCisternaPlacas tbCisternaPlacas) {
        TO_CisternaPlacas toCisternaPlacas = null;
        Date fechaEmision, fechaCaducidad;
        if (tbCisternaPlacas != null) {
            toCisternaPlacas = new TO_CisternaPlacas();
            fechaEmision = tbCisternaPlacas.getFechaEmisionCertificado();
            fechaCaducidad = tbCisternaPlacas.getFechaCaducidadCertificado();
            toCisternaPlacas.setIdCorrCisterna(tbCisternaPlacas.getIdCorrCisternaPlaca());
            toCisternaPlacas.setIdTipoMedioDespachoT(tbCisternaPlacas.getIdTipoMedioDespachoT());
            toCisternaPlacas.setDescTipoMedioDespachoT(Parametro.getTipoMedioDespacho(tbCisternaPlacas.getIdTipoMedioDespachoT()).getDescripcion());
            toCisternaPlacas.setNumeroPlaca(tbCisternaPlacas.getNumeroPlaca());
            toCisternaPlacas.setTarjetaPropiedad(tbCisternaPlacas.getTarjetaPropiedad());
            toCisternaPlacas.setNumCertificadoDesinfeccion(tbCisternaPlacas.getNumCertificadoDesinfeccion());
            toCisternaPlacas.setFecEmisionCert(fechaEmision != null ? new Fecha(fechaEmision).getFecha() : "");
            toCisternaPlacas.setFecCaducidadCert(fechaCaducidad != null ? new Fecha(fechaCaducidad).getFecha() : "");
            toCisternaPlacas.setNumAutorizacionSanitaria(tbCisternaPlacas.getNumAutorizacionSanitaria());
        }
        return toCisternaPlacas;
    }

    public static TO_ChoferCisterna convierteTbChoferCisternaATO(TbChoferCisterna tbChoferCisterna) {
        TO_ChoferCisterna toChofer = null;
        TbChoferCisternaPK choferPk;
        if (tbChoferCisterna != null) {
            toChofer = new TO_ChoferCisterna();
            choferPk = tbChoferCisterna.getTbChoferCisternaPK();
            toChofer.setIdTipoDocumentoT(choferPk.getIdTipoDocumentoT());
            toChofer.setDescTipoDocumentoT(Parametro.getTipoDocumento(choferPk.getIdTipoDocumentoT()).getDescripcion());
            toChofer.setIdChofer(choferPk.getIdChofer());
            toChofer.setNombreChofer(tbChoferCisterna.getNombreChofer());
            toChofer.setApellidoPaterno(tbChoferCisterna.getApellidoPaterno());
            toChofer.setApellidoMaterno(tbChoferCisterna.getApellidoMaterno());
            toChofer.setNumLicencia(tbChoferCisterna.getNumLicencia());
            toChofer.setTelefonoChofer(tbChoferCisterna.getTelefonoChofer());
            toChofer.setDireccionChofer(tbChoferCisterna.getDireccionChofer());
        }
        return toChofer;
    }

    public static List<TO_ObjetoTipo> convierteListTbCisternasATO(List<TbCisternaPlacas> lista) {
        List<TO_ObjetoTipo> lCisternas = new ArrayList<TO_ObjetoTipo>();
        for (TbCisternaPlacas cisterna : lista) {
            lCisternas.add(new TO_ObjetoTipo(cisterna.getIdCorrCisternaPlaca().toString(), cisterna.getNumeroPlaca()));
        }
        return lCisternas;
    }

    public static List<TO_ObjetoTipo> convierteListTbTipoReclamoProblemaATO(List<TbTipoReclamoProblema> lista) {
        List<TO_ObjetoTipo> lProblemas = new ArrayList<TO_ObjetoTipo>();
        for (TbTipoReclamoProblema problema : lista) {
            lProblemas.add(new TO_ObjetoTipo(problema.getIdCorrTipoReclamoProblema().toString(), problema.getDescripcion()));
        }
        return lProblemas;
    }

    public static List<TO_ObjetoTipo> convierteListaReclamoMedioProbatorioATO(ArrayList lista) {
        return convierteListaReclamoMedioProbatorio(lista);
    }

    public static List<TO_ObjetoTipo> convierteListaReclamoMedioProbatorio(List<TbReclamoMedioProbatorio> lista) {
        List<TO_ObjetoTipo> tol = new ArrayList(1);
        for (TbReclamoMedioProbatorio tbReclamoMedioProbatorio : lista) {

            TO_ObjetoTipo tO_ObjetoTipo = new TO_ObjetoTipo(tbReclamoMedioProbatorio.getIdMedioProbatorio().toString(), tbReclamoMedioProbatorio.getDescripcionMedioProbatorio());
            tO_ObjetoTipo.setOtroCampo(tbReclamoMedioProbatorio.getResponsableEmision());
            tol.add(tO_ObjetoTipo);
        }
        return tol;
    }

    public static TO_ComprobanteElectronico convierteTbComprobantePagoATO(TbComprobantePago tbComprobantePago) {
        TO_ComprobanteElectronico toComprobante = null;
        if (tbComprobantePago != null) {
            toComprobante = new TO_ComprobanteElectronico();
            toComprobante.setIdCorrComprobante(tbComprobantePago.getIdCorrComprobante());
            toComprobante.setNroComprobante(Funciones.generarCodigoRecibo(tbComprobantePago.getReccolSerie(), tbComprobantePago.getReccolCodigo(), tbComprobantePago.getReccolVerificacion()));
            toComprobante.setIdTipoComprobanteT(tbComprobantePago.getIdTipoComprobanteT());
            toComprobante.setDescTipoComprobanteT(Parametro.getTipoComprobanteFacturacionElectronica(tbComprobantePago.getIdTipoComprobanteT()).getAbreviatura());
            toComprobante.setFechaEmision(new Fecha(tbComprobantePago.getFechaEmision()).getFecha());
            toComprobante.setTotalPendiente(tbComprobantePago.getTotalPendiente());
        }
        return toComprobante;
    }

    public static List<TO_ObjetoTipo> listaAccionesGenerales_ATO() {
        List<Parametro> listaAccionesGenerales = Parametro.getListaAccionesGenerales();
        List<TO_ObjetoTipo> tol = new ArrayList(1);
        for (Parametro parametro : listaAccionesGenerales) {
            TO_ObjetoTipo tO_ObjetoTipo = new TO_ObjetoTipo(parametro.getVal(), parametro.getDescripcion());
            tO_ObjetoTipo.setTipo(parametro.getAbreviatura() != null ? HelperCadenas.convierteComillasQuotHtml(parametro.getAbreviatura()) : "NO");
            tol.add(tO_ObjetoTipo);
        }
        return tol;
    }

    public static List<TO_ObjetoTipo> listaDocumentosMAC_ReporteATO() {
        List<Parametro> listaMomentosParametros = Parametro.getListaDocumentosMac_ReporteATO();
        List<TO_ObjetoTipo> tol = new ArrayList(1);
        for (Parametro parametro : listaMomentosParametros) {
            TO_ObjetoTipo tO_ObjetoTipo = new TO_ObjetoTipo(parametro.getVal(), parametro.getDescripcion());
            tO_ObjetoTipo.setTipo(parametro.getAbreviatura() != null ? HelperCadenas.convierteComillasQuotHtml(parametro.getAbreviatura()) : "NO");
            tol.add(tO_ObjetoTipo);
        }
        return tol;
    }

    public static TO_AfiliadoPagoProgramadoVisanet convierteTbAfiliadoPagoProgramadoVisanetATO(TbAfiliadoPagoProgramadoVisanet tbAfiliadoPagoProgramadoVisanet) {
        TO_AfiliadoPagoProgramadoVisanet toAfiliado = null;
        if (tbAfiliadoPagoProgramadoVisanet != null) {
            toAfiliado = new TO_AfiliadoPagoProgramadoVisanet();
            toAfiliado.setIdCorrAfiliadoPagoProgramadoVisanet(tbAfiliadoPagoProgramadoVisanet.getIdCorrAfiliadoPagoProgramadoVisanet());
            toAfiliado.setIdEstadoAfiliacionT(tbAfiliadoPagoProgramadoVisanet.getIdEstadoAfiliacionT());
            toAfiliado.setToken(tbAfiliadoPagoProgramadoVisanet.getToken());
            toAfiliado.setNumeroTarjeta(tbAfiliadoPagoProgramadoVisanet.getNumeroTarjeta());
            toAfiliado.setMesVencimiento(tbAfiliadoPagoProgramadoVisanet.getMesVencimiento());
            toAfiliado.setAnioVencimiento(tbAfiliadoPagoProgramadoVisanet.getAnioVencimiento());
            toAfiliado.setNumInscripcion(tbAfiliadoPagoProgramadoVisanet.getNumInscripcion());
            toAfiliado.setEmisor(tbAfiliadoPagoProgramadoVisanet.getEmisor());
            toAfiliado.setNombreTarjeta(tbAfiliadoPagoProgramadoVisanet.getNombreTarjeta());
            toAfiliado.setIdTipoTarjetaT(tbAfiliadoPagoProgramadoVisanet.getIdTipoTarjetaT());
            toAfiliado.setIdTipoDocumentoTarjetahabienteT(tbAfiliadoPagoProgramadoVisanet.getIdTipoDocumentoTarjetahabienteT());
            toAfiliado.setIdDocumentoTarjetahabiente(tbAfiliadoPagoProgramadoVisanet.getIdDocumentoTarjetahabiente());
            toAfiliado.setNombreTarjetahabiente(tbAfiliadoPagoProgramadoVisanet.getNombreTarjetahabiente());
            toAfiliado.setApellidoPaternoTarjetahabiente(tbAfiliadoPagoProgramadoVisanet.getApellidoPaternoTarjetahabiente());
            toAfiliado.setApellidoMaternoTarjetahabiente(tbAfiliadoPagoProgramadoVisanet.getApellidoMaternoTarjetahabiente());
            toAfiliado.setCelularTarjetahabiente(tbAfiliadoPagoProgramadoVisanet.getCelularTarjetahabiente());
            toAfiliado.setCorreoTarjetahabiente(tbAfiliadoPagoProgramadoVisanet.getCorreoTarjetahabiente());
            toAfiliado.setDiaPago(tbAfiliadoPagoProgramadoVisanet.getDiaPago());
            toAfiliado.setMontoMaximo(tbAfiliadoPagoProgramadoVisanet.getMontoMaximo());
            toAfiliado.setFechaAlta(tbAfiliadoPagoProgramadoVisanet.getFechaAlta());
            toAfiliado.setFechaInicioAfiliacion(tbAfiliadoPagoProgramadoVisanet.getFechaInicioAfiliacion());
            toAfiliado.setFechaBaja(tbAfiliadoPagoProgramadoVisanet.getFechaBaja());
            toAfiliado.setIdUsuarioBaja(tbAfiliadoPagoProgramadoVisanet.getIdUsuarioBaja());
        }
        return toAfiliado;
    }

    public static TO_ProblemaResponsable convierteTbProblemaResponsableATO(TbProblemaResponsable responsable) {
        TO_ProblemaResponsable toResponsable = null;
        if (responsable != null) {
            toResponsable = new TO_ProblemaResponsable();
            toResponsable.setIdCorrProblemaResponsable(responsable.getIdCorrProblemaResponsable());
            toResponsable.setIdProvincia(responsable.getIdProvincia());
            toResponsable.setIdDistrito(responsable.getIdDistrito());
            toResponsable.setNombreResponsable(responsable.getNombreResponsable());
        }
        return toResponsable;
    }

    public static List<TO_ObjetoTipo> listaTipoDocumentosATO() {
        List<Parametro> listaTipoDocumento = Parametro.getListaTipoDocumento();
        List<TO_ObjetoTipo> tol = new ArrayList(1);
        for (Parametro parametro : listaTipoDocumento) {
            TO_ObjetoTipo tO_ObjetoTipo = new TO_ObjetoTipo(parametro.getVal(), parametro.getDescripcion());
            tO_ObjetoTipo.setTipo(parametro.getAbreviatura() != null ? HelperCadenas.convierteComillasQuotHtml(parametro.getAbreviatura()) : "NO");
            tol.add(tO_ObjetoTipo);
        }
        return tol;
    }

    public static List<TO_ObjetoTipo> convierteListaRecaudadoresTOATO(ArrayList listaTORecaudadores) {
        List<TO_ObjetoTipo> lista = new ArrayList<TO_ObjetoTipo>(1);
        if (listaTORecaudadores != null) {
            for (TO_Recaudador toRecaudador : (List<TO_Recaudador>) listaTORecaudadores) {
                lista.add(new TO_ObjetoTipo(String.valueOf(toRecaudador.getDniRecaudador()), toRecaudador.getNombres()));
            }
            OrdenaListas.ordenarTO_ObjetoTipoPorId(lista, true);
        }
        return lista;
    }

    public static TO_UsuarioPotencialVMA generateTO_UsuarioPotencialVMA(Long idCorrUsuarioPotencialVMA, Long numInscripcion, String fechaNotificacion, String cartaNPU_VMA, String notificador) {
        TO_UsuarioPotencialVMA tO_UsuarioPotencialVMA = new TO_UsuarioPotencialVMA();
        tO_UsuarioPotencialVMA.setIdCorrUsuarioPotencialVMA(idCorrUsuarioPotencialVMA);
        tO_UsuarioPotencialVMA.setNumInscripcion(numInscripcion);
        tO_UsuarioPotencialVMA.setFechaNotificacion(fechaNotificacion);
        tO_UsuarioPotencialVMA.setCartaNPU_VMA(cartaNPU_VMA);
        tO_UsuarioPotencialVMA.setNotificador(notificador);
        return tO_UsuarioPotencialVMA;
    }

    public static TO_UsuarioPotencialVMA generateTO_UsuarioPotencialParaInspeccionVMA(Long idCorrUsuarioPotencialUnd, Long numInscripcion, String fechaInspeccion, Date horaInspeccion, String inspeccionadoPor, String recepcionadoPor, String nombreComercial, String rucCliente, String email, String codCiiu, String descCiiu, String ccPunto1, String ccPunto2, String ccPunto3, String ccPunto4, String idEstadoPuntoMuestra, String cbrDescarga, String ptarDescarga, String observacion, Boolean flagSinNotificar, MultipartFile archivo) {
        TO_UsuarioPotencialVMA tO_UsuarioPotencialVMA = new TO_UsuarioPotencialVMA();
        tO_UsuarioPotencialVMA.setIdCorrUsuarioPotencialVMA(idCorrUsuarioPotencialUnd);
        tO_UsuarioPotencialVMA.setNumInscripcion(numInscripcion);
        tO_UsuarioPotencialVMA.setFechaInspeccion(fechaInspeccion);
        tO_UsuarioPotencialVMA.setHoraInspeccion(horaInspeccion);
        tO_UsuarioPotencialVMA.setInspector(inspeccionadoPor.toUpperCase());
        tO_UsuarioPotencialVMA.setRecepcionadoPor(recepcionadoPor.toUpperCase());

        tO_UsuarioPotencialVMA.setNombreComercial(nombreComercial.toUpperCase());
        tO_UsuarioPotencialVMA.setRucCliente(rucCliente);
        if(email==null ){
              tO_UsuarioPotencialVMA.setEmail(null);
        }else{
           tO_UsuarioPotencialVMA.setEmail(email.isEmpty()?null:email.toUpperCase());
        }
        tO_UsuarioPotencialVMA.setCodCiiu(codCiiu);
        tO_UsuarioPotencialVMA.setDescripcionCiiu(descCiiu);
        tO_UsuarioPotencialVMA.setCcPunto1(ccPunto1);
        tO_UsuarioPotencialVMA.setCcPunto2(ccPunto2);
        tO_UsuarioPotencialVMA.setCcPunto3(ccPunto3);
        tO_UsuarioPotencialVMA.setCcPunto4(ccPunto4);
        tO_UsuarioPotencialVMA.setIdEstadoPuntoMuestra(idEstadoPuntoMuestra);
        tO_UsuarioPotencialVMA.setCbrDescarga(cbrDescarga);
        tO_UsuarioPotencialVMA.setPtarDescarga(ptarDescarga);
        tO_UsuarioPotencialVMA.setObservacion(observacion);
        tO_UsuarioPotencialVMA.setFlagSinNotificar(flagSinNotificar);
        tO_UsuarioPotencialVMA.setMultiPartFileAdjunto(archivo);
        return tO_UsuarioPotencialVMA;
    }
    
    // ==================================================
    // ====================== OTASS ======================
    // ===================================================
    
    public static List<TO_ObjetoTipo> convierteTbProyectoOtassATO(ArrayList lista) {
        return convierteTbProyectoOtassATOFinal(lista);
    }

    public static List<TO_ObjetoTipo> convierteTbProyectoOtassATO(List<TbProyectoOtass> lista) {
        return convierteTbProyectoOtassATOFinal(lista);
    }

    public static List<TO_ObjetoTipo> convierteTbProyectoOtassATOFinal(List<TbProyectoOtass> lista) {
        List<TO_ObjetoTipo> to = new ArrayList<TO_ObjetoTipo>(1);
        if (lista != null && lista.size() > 0) {
            for (TbProyectoOtass tbProyectoOtass : lista) {
                verlog.debug(tbProyectoOtass.toString());
                TO_ObjetoTipo tol = new TO_ObjetoTipo(tbProyectoOtass.getIdProyectoOtass().toString(), tbProyectoOtass.getNombreProyectoOtass().toString());
                to.add(tol);
            }
        }
        return to;
    }

    public static List<TO_ObjetoTipo> convierteTbProyectoOtassZonalATO(ArrayList lista) {
        return convierteTbProyectoOtassZonalATOFinal(lista);
    }

    public static List<TO_ObjetoTipo> convierteTbProyectoOtassZonalATO(List<TbProyectoOtassZonal> lista) {
        return convierteTbProyectoOtassZonalATOFinal(lista);
    }

    public static List<TO_ObjetoTipo> convierteTbProyectoOtassZonalATOFinal(List<TbProyectoOtassZonal> lista) {
        List<TO_ObjetoTipo> to = new ArrayList<TO_ObjetoTipo>(1);
        if (lista != null) {
            for (TbProyectoOtassZonal tbProyectoOtassZonal : lista) {
                verlog.debug(tbProyectoOtassZonal.toString());
                String id = tbProyectoOtassZonal.getIdProyectoOtassZonal().toString();
                String descripcion = tbProyectoOtassZonal.getDesProvincia() + " " + tbProyectoOtassZonal.getDesDistrito() + " " + tbProyectoOtassZonal.getTbProyectoOtass().getNombreProyectoOtass();
                TO_ObjetoTipo tol = new TO_ObjetoTipo(id, descripcion);
                to.add(tol);
            }
        }
        return to;
    }

    public static List<TO_ObjetoTipo> convierteTbProyectoOtassActividadesATO(List<TbProyectoOtassActividad> lista) {
        List<TO_ObjetoTipo> to = new ArrayList<TO_ObjetoTipo>(1);
        if (lista != null && lista.size() > 0) {
            for (TbProyectoOtassActividad tbProyectoOtassActividad : lista) {
                verlog.debug(tbProyectoOtassActividad.toString());
                TO_ObjetoTipo tol = new TO_ObjetoTipo(tbProyectoOtassActividad.getIdActividad().toString(), tbProyectoOtassActividad.getDescripcion().toString(), null, tbProyectoOtassActividad.getDescripcion().toString());
                to.add(tol);
            }
        }
        return to;
    }

    public static List<TO_ObjetoTipo> convierteTbProyectoOtassPersonalATO(ArrayList lista) {
        return convierteTbProyectoOtassPersonalATOFinal(lista);
    }

    public static List<TO_ObjetoTipo> convierteTbProyectoOtassPersonalATO(List<TbProyectoOtassPersonal> lista) {
        return convierteTbProyectoOtassPersonalATOFinal(lista);
    }

    public static List<TO_ObjetoTipo> convierteTbProyectoOtassPersonalATOFinal(List<TbProyectoOtassPersonal> lista) {
        List<TO_ObjetoTipo> to = new ArrayList<TO_ObjetoTipo>(1);
        if (lista != null) {
            for (TbProyectoOtassPersonal tbProyectoOtassPersonal : lista) {
                verlog.debug(tbProyectoOtassPersonal.toString());
                String id = tbProyectoOtassPersonal.getIdPersona().toString();
                String descripcion = tbProyectoOtassPersonal.getNombreCompleto();
                TO_ObjetoTipo tol = new TO_ObjetoTipo(id, descripcion);
                to.add(tol);
            }
        }
        return to;
    }
    
    public static List<TO_ObjetoTipo> convierteProyectoOtassPersonalHabilitadoATO(ArrayList lista) {
        List<TO_ObjetoTipo> to = new ArrayList<TO_ObjetoTipo>(1);
        if (lista != null) {
            for (Ota_TableBeanBinding_Personal ota_TableBeanBinding_Personal : (List<Ota_TableBeanBinding_Personal>) lista) {
                verlog.debug(ota_TableBeanBinding_Personal.toString());
                String id = ota_TableBeanBinding_Personal.getId();
                String descripcion = ota_TableBeanBinding_Personal.getNombreCompleto();
                TO_ObjetoTipo tol = new TO_ObjetoTipo(id, descripcion);
                to.add(tol);
            }
        }
        return to;
    }
    
    // ===================================================
    
    
    public static List<TO_ObjetoTipo> convierteUsuariosEcoeficienciaATO(ArrayList lista) {
        List<TO_ObjetoTipo> tol = new ArrayList<TO_ObjetoTipo>(1);
        System.out.println(lista == null);
        if (lista != null) {
            for (TbUsuarioEcoeficiencia temp : (List<TbUsuarioEcoeficiencia>) lista) {
                TO_ObjetoTipo tot = new TO_ObjetoTipo(temp.getIdUsuarioEcoeficiencia().toString(), temp.getDescripcion(), temp.getDniResponsable(), temp.getNombreResponsable());
                tol.add(tot);
            }
        }

        return tol;
    }
}
