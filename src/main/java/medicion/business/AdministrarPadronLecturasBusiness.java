package medicion.business;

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
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;

import org.hibernate.HibernateException;
import org.hibernate.Session;
import org.hibernate.Transaction;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import alertas.dao.AdministrarAlertasDAO;
import catastro.dao.AdministrarPredioDAOLocal;
import catastro.dao.AdministrarSuministroDAOLocal;
import comercial.entity.TbAccion;
import comercial.entity.TbAccionCliente;
import comercial.entity.TbCicloMedicion;
import comercial.entity.TbCicloMedicionPK;
import comercial.entity.TbComportamientoComercial;
import comercial.entity.TbConsumoAtipicoDecision;
import comercial.entity.TbConsumoAtipicoInspeccionExterna;
import comercial.entity.TbConsumoAtipicoInspeccionInterna;
import comercial.entity.TbConsumosAtipicosPeriodo;
import comercial.entity.TbConvenio;
import comercial.entity.TbConvenioCuotas;
import comercial.entity.TbConvenioCuotasPK;
import comercial.entity.TbConvenioEncargatura;
import comercial.entity.TbConveniosSuministro;
import comercial.entity.TbCronogramaFacturacion;
import comercial.entity.TbCronogramaFacturacionPK;
import comercial.entity.TbDetalleClienteMedidorHistorico;
import comercial.entity.TbDistrito;
import comercial.entity.TbEvidenciaAcciones;
import comercial.entity.TbFileExcelPadronLecturas;
import comercial.entity.TbHistoricoLecturas;
import comercial.entity.TbHistoricoPromedioSuministro;
import comercial.entity.TbHistoricoPromedioSuministroDetalle;
import comercial.entity.TbIdentificacionConsumoAtipico;
import comercial.entity.TbIdentificacionConsumoAtipicoHistoricoConsumos;
import comercial.entity.TbMedicionCodigos;
import comercial.entity.TbNotificacionInspeccion;
import comercial.entity.TbParametrosCriticasDefault;
import comercial.entity.TbParametrosCriticasDefaultPK;
import comercial.entity.TbPeriodo;
import comercial.entity.TbPeriodoPK;
import comercial.entity.TbPresionContinuidad;
import comercial.entity.TbPromedioDetalleConsumoAtipico;
import comercial.entity.TbProvincia;
import comercial.entity.TbReciboFacturacion;
import comercial.entity.TbResultados;
import comercial.entity.TbRutaAvanceMedicion;
import comercial.entity.TbRutaAvanceMedicionPK;
import comercial.entity.TbRutaLectura;
import comercial.entity.TbRutaReparto;
import comercial.entity.TbSecuenciaLectura;
import comercial.entity.TbSecuenciaLecturaPK;
import comercial.entity.TbSuministro;
import comercial.entity.TbSuministroTitular;
import comercial.entity.TbTipoClasificacionAccionArea;
import comercial.entity.TbTipoObservacion;
import comercial.helper.Parametro;
import comercial.helper.Sesion;
import exceptions.ExceptionAdministrarPadronLecturas;
import exceptions.ExceptionAdministrarPadronLecturas.ErrorAvanceMedicion;
import exceptions.ExceptionAdministrarPadronLecturas.ErrorCorregirLectura;
import exceptions.ExceptionAdministrarPadronLecturas.ErrorLevantaCritica;
import exceptions.ExceptionComercial;
import exceptions.ExceptionPeriodo;
import facturacion.dao.ProgramaFacturacionDAOLocal;
import helper.Fecha;
import helper.Utiles_Convert_Entidad_TO;
import medicion.dao.AdministrarPadronLecturasDAOLocal;
import net.sf.json.JSONArray;
import net.sf.json.JSONObject;
import pojo.DataHistoricoConsumoAtipico;
import pojo.DataInformeConsumoAtipico;
import pojo.DataInspeccionConsumoAtipico;
import pojo.DataInspeccionExternaConsumoAtipico;
import pojo.DataInspeccionInternaConsumoAtipico;
import pojo.DataSuministrosZonaCmr;
import pojo.DatosSuministroAsignarVolumen;
import pojo.LecturaSuministroError;
import pojo.LevantaLecturaRechazo;
import pojo.Suministro;
import pojo.TableBeanBindingFileExcelCuotasConvenioEncargo;
import pojo.entity.TableBeanBinding_HistoricoLecturasCriticas;
import pojo.entity.TableBeanBinding_Padron_Detalle_Asignado_Suministros_Toma_Lectura;
import pojo.entity.TableBeanBinding_Padron_Detalle_Suministros_Toma_Lectura;
import pojo.entity.TableBeanBinding_Padron_Suministros_Toma_Lectura;
import pojo.me_TableBeanBindingFileExcelAvanceLecturas;
import pojo.entity.me_TableBeanBinding_ConsultarConsumos;
import pojo.entity.me_TableBeanBinding_EmitirCriticasPadronLecturas;
import pojo.entity.me_TableBeanBinding_EmitirPadronLecturas;
import pojo.entity.me_TableBeanBinding_EmitirRutasPadronLecturas;
import pojo.entity.me_TableBeanBinding_PadronLecturas;
import pojo.entity.me_TableBeanBinding_PrevioRutasPadronLecturas;
import pojo.entity.me_TableBeanBinding_Rutas_Lectura;
import pojo.entity.me_TableBeanBinding_Rutas_para_Criticar;
import pojo.entity.me_TableBeanBinding_SuministrosConsumos_Ruta;
import pojo.entity.me_TableBeanBinding_SuministrosSinSecuenciaLect;
import pojo.entity.me_TableBeanBinding_SuministrosSinSecuenciaReparto;
import seguridad.pojo.se_TableBeanBinding_UsuariosPorSistema;
import seguridad.servicios.ServicioUsuario;
import servicio.ServicioListas;
import sisgeco.seguridad.delegate.SeguridadDelegate;
import to.TO_CategoriasACriticar;
import to.TO_CriticasLecturasMasivo;
import to.TO_CuotasConvenioEncargo;
import to.TO_HistoricoLecturas;
import to.TO_LecturaCriticadaLevantar;
import to.TO_LecturaSuministro;
import to.TO_ObjetoTipo;
import to.TO_Respuesta;
import to.TO_SuministroHeader;
import to.TableBeanBindingFileExcelCriticas;

/**
 *
 * @author JACOSTA
 */
@Service
public class AdministrarPadronLecturasBusiness implements AdministrarPadronLecturasBusinessLocal {
    
    private static Logger verlog = LoggerFactory.getLogger(AdministrarPadronLecturasBusiness.class);
    
    @Autowired
    private AdministrarPadronLecturasDAOLocal administrarPadronLecturasDAOLocal;
    @Autowired
    private AdministrarSuministroDAOLocal administrarSuministroDAOLocal;
    @Autowired
    private AdministrarAlertasDAO administrarAlertasDAO;
    @Autowired
    private AdministrarPredioDAOLocal administrarPredioDAOLocal;
    @Autowired
    private ProgramaFacturacionDAOLocal programaFacturacionDAOLocal;
    @Autowired
    private ServicioUsuario servicioUsuario;
    @Autowired
    private ServicioListas servicioListas;
    @Autowired
    private SeguridadDelegate seguridadDelegate;
    
    private String miUrl;

    public String getMiUrl() {
        return miUrl;
    }

    public void setMiUrl(String miUrl) {
        this.miUrl = miUrl;
    }

    @Override
    public boolean registrarLecturaIndividual(TbHistoricoLecturas tbHistoricoLecturasT) throws Exception {
        boolean b = false;
        Session s = null;
        try {
            s = Sesion.getSesionComercial();
            b = this.administrarPadronLecturasDAOLocal.registrarLecturaIndividual(s, tbHistoricoLecturasT);

        } finally {
            Sesion.cerrarSession(s);
        }
        return b;
    }

    @Override
    public List<me_TableBeanBinding_PadronLecturas> generarPrevioPadronLecturas(int id_provincia, int id_distrito,
            int id_ciclo, int id_ruta) throws HibernateException {
        Session s = null;
        List<me_TableBeanBinding_PadronLecturas> lista = null;
        try {
            s = Sesion.getSesionComercial();
            lista = administrarPadronLecturasDAOLocal.generarPrevioPadronLecturas(s, id_provincia, id_distrito,
                    id_ciclo, id_ruta);
        } finally {
            Sesion.cerrarSession(s);
        }

        return lista;
    }

    @Override
    public String generarPadronLecturas(int id_provincia, int id_distrito, int id_ciclo) throws HibernateException {
        Session s = null;
        String cad = "";

        try {
            s = Sesion.getSesionComercial();
            cad = administrarPadronLecturasDAOLocal.generarPadronLecturas(s, id_provincia, id_distrito, id_ciclo);

        } finally {
            Sesion.cerrarSession(s);
        }
        return cad;
    }

    @Override
    public List<me_TableBeanBinding_PrevioRutasPadronLecturas> generarPrevioRutasPadronLecturas(int id_provincia,
            int id_distrito, int id_ciclo, int id_sector) throws HibernateException {
        Session s = null;
        List<me_TableBeanBinding_PrevioRutasPadronLecturas> lista = null;
        try {
            s = Sesion.getSesionComercial();
            lista = administrarPadronLecturasDAOLocal.generarPrevioRutasPadronLecturas(s, id_provincia, id_distrito,
                    id_ciclo, id_sector);

        } finally {
            Sesion.cerrarSession(s);
        }
        return lista;
    }

    @Override
    public List<me_TableBeanBinding_EmitirRutasPadronLecturas> obtenerRutas_EmisionPadronLecturas(int periodoAnio,
            int periodoMes, int id_provincia, int id_distrito, int id_ciclo) throws HibernateException {
        Session s = null;
        List<me_TableBeanBinding_EmitirRutasPadronLecturas> lista = null;
        try {
            s = Sesion.getSesionComercial();
            lista = administrarPadronLecturasDAOLocal.obtenerRutas_EmisionPadronLecturas(s, periodoAnio, periodoMes,
                    id_provincia, id_distrito, id_ciclo);
        } finally {
            Sesion.cerrarSession(s);
        }

        return lista;
    }

    @Override
    public List<me_TableBeanBinding_SuministrosSinSecuenciaLect> buscarSuministros_SinSecuenciaLectura(int id_provincia,
            int id_distrito, int id_ciclo) throws HibernateException {
        Session s = null;
        List<me_TableBeanBinding_SuministrosSinSecuenciaLect> lista = null;
        try {
            s = Sesion.getSesionComercial();
            lista = administrarPadronLecturasDAOLocal.buscarSuministros_SinSecuenciaLectura(s, id_provincia,
                    id_distrito, id_ciclo);
        } finally {
            Sesion.cerrarSession(s);
        }
        return lista;
    }

    @Override
    public List<me_TableBeanBinding_Rutas_para_Criticar> buscarRutas_para_Criticar(int anio_per, int mes_per,
            int id_provincia, int id_distrito, int id_ciclo, int id_sector) throws HibernateException {
        Session s = null;
        List<me_TableBeanBinding_Rutas_para_Criticar> lista = null;
        try {
            s = Sesion.getSesionComercial();
            lista = administrarPadronLecturasDAOLocal.buscarRutas_para_Criticar(s, anio_per, mes_per, id_provincia,
                    id_distrito, id_ciclo, id_sector);
        } finally {
            Sesion.cerrarSession(s);
        }
        return lista;
    }

    @Override
    public List<me_TableBeanBinding_Rutas_para_Criticar> consultarRutasAvanceMedicionCriticas(int anio_per, int mes_per,
            int id_provincia, int id_distrito, int id_ciclo, int id_sector) throws HibernateException {
        Session s = null;
        List<me_TableBeanBinding_Rutas_para_Criticar> lista = null;
        try {
            s = Sesion.getSesionComercial();
            lista = administrarPadronLecturasDAOLocal.consultarRutasAvanceMedicionCriticas(s, anio_per, mes_per,
                    id_provincia, id_distrito, id_ciclo, id_sector);
        } finally {
            Sesion.cerrarSession(s);
        }
        return lista;
    }

    @Override
    public TbPeriodo obtenerPeriodoActual() {
        Session s = null;
        TbPeriodo periodo = null;
        try {
            s = Sesion.getSesionComercial();
            periodo = administrarPadronLecturasDAOLocal.buscarPeriodoActual(s);
        } catch (Exception e) {// habia mucho que modificar si mando la excepcion
            verlog.warn(e.toString(), e);
        } finally {
            Sesion.cerrarSession(s);
        }
        return periodo;
    }

    @Override
    public boolean darByCriticadoIndividual(TbHistoricoLecturas tbHistoricoLecturas) throws Exception {
        Session s = null;
        boolean b = false;
        try {
            s = Sesion.getSesionComercial();
            b = this.administrarPadronLecturasDAOLocal.darByCriticadoIndividual(s, tbHistoricoLecturas);
        } finally {
            Sesion.cerrarSession(s);
        }
        return b;
    }

    public void generarCriticaIndividual(int anio, int mes, long numInscripcion) {
        Session s = null;
        try {
            s = Sesion.getSesionComercial();

            TbSuministro tbSuministro = s
                    .createQuery("FROM TbSuministro t WHERE t.numInscripcion = :numInscripcion", TbSuministro.class)
                    .setParameter("numInscripcion", numInscripcion).uniqueResult();

            if (tbSuministro != null) {
                tbSuministro.getTbCiclo();
                tbSuministro.getIdProvincia();
                tbSuministro.getIdDistrito();
                tbSuministro.getIdSector();
            }

        } finally {
            Sesion.cerrarSession(s);
        }
    }

    @Override
    public List<TbHistoricoLecturas> generarCritica_Ruta(int anio, int mes, int idProvincia, int idDistrito,
            int idSector, int idCiclo, List<Integer> lista_Rutas,
            List<TO_CategoriasACriticar> lista_categorias_criticar, List<String> lista_Observaciones,
            Boolean consumo_cero, Boolean consumo_negativo, Boolean considerarImpedimentos, Integer diferenciaConsumo)
            throws Exception {
        Session s = null;
        List<TbHistoricoLecturas> listaTbHistoricoLecturaCriticados = new ArrayList<TbHistoricoLecturas>(1);
        try {
            s = Sesion.getSesionComercial();
            for (Integer ruta : lista_Rutas) {
                List<TbHistoricoLecturas> listaTbHistoricoLecturas = administrarPadronLecturasDAOLocal
                        .generarCritica_Ruta(s, anio, mes, idProvincia, idDistrito, idSector, idCiclo, ruta,
                                lista_categorias_criticar, lista_Observaciones, consumo_cero, consumo_negativo,
                                considerarImpedimentos, diferenciaConsumo);
                listaTbHistoricoLecturaCriticados.addAll(listaTbHistoricoLecturas);
                emitirNotificacionesCriticas(s, listaTbHistoricoLecturas);
            }
        } finally {
            Sesion.cerrarSession(s);
        }

        return listaTbHistoricoLecturaCriticados;
    }

    private void emitirNotificacionesCriticas(Session s, List<TbHistoricoLecturas> listaTbHistoricoLectura)
            throws Exception {
        Date now = Calendar.getInstance().getTime();
        for (TbHistoricoLecturas tbHistoricoLecturas : listaTbHistoricoLectura) {
            if (tbHistoricoLecturas.getIdLecturaTipoCriticaT()
                    .equals(Parametro.IdTipoLecturaCriticaT_ATIPICA.getVal())) {
                TbNotificacionInspeccion notificacionInspeccion = null;
                notificacionInspeccion = s
                        .createNamedQuery("TbNotificacionInspeccion.findByNumHistoricoLectura",
                                TbNotificacionInspeccion.class)
                        .setParameter("numHistoricoLectura", tbHistoricoLecturas.getNumHistoricoLectura())
                        .uniqueResultOptional().orElse(null);

                if (notificacionInspeccion == null) {
                    notificacionInspeccion = new TbNotificacionInspeccion();
                    notificacionInspeccion.setFechaEmision(now);
                    Calendar c1 = Calendar.getInstance();
                    c1.add(Calendar.DATE, 2);
                    c1.add(Calendar.HOUR, 9);
                    c1.add(Calendar.MINUTE, 30);
                    c1.add(Calendar.AM_PM, 1);
                    notificacionInspeccion.setFechaInspeccion(c1.getTime());
                    notificacionInspeccion.setHoraInspeccion(c1.getTime());
                    notificacionInspeccion.setPeriodoMes("" + c1.get(Calendar.MONTH));
                    notificacionInspeccion.setTbSuministro(
                            new TbSuministro(tbHistoricoLecturas.getTbSuministro().getNumInscripcion()));
                    notificacionInspeccion.setNumHistoricoLectura(tbHistoricoLecturas.getNumHistoricoLectura());
                    notificacionInspeccion.setFlagInspeccionEjecutada(Boolean.FALSE);
                    administrarPadronLecturasDAOLocal.guardarTbNotificacionInspeccion(s, notificacionInspeccion);
                }

            }
        }
    }

    private void emitirNotificacionCritica() {
    }

    /*
     * //System.out.println(">>>>>>>>>>>>>>>miUrl: " + miUrl); URL u = new
     * URL(miUrl); HttpURLConnection hurlc = (HttpURLConnection) u.openConnection();
     * hurlc.setRequestProperty("User-Agent", "Mozilla/4.0");
     * hurlc.setRequestMethod("POST");
     * 
     * hurlc.setDoOutput(true); hurlc.connect();
     * 
     * String peticion = "idProvincia=" + String.valueOf(idProvincia) +
     * "&idDistrito=" + String.valueOf(idDistrito) + "&objetoJSon=" +
     * URLEncoder.encode(json.toString()); DataOutputStream dos = new
     * DataOutputStream(hurlc.getOutputStream()); dos.writeBytes(peticion);
     * dos.flush(); dos.close(); hurlc.getContent(); hurlc.disconnect();
     */
    @Override
    public boolean darByCriticadoMasivo(List<TbHistoricoLecturas> listaTbHistoricoLecturasT) throws Exception {
        Session s = null;
        boolean b = false;
        try {
            s = Sesion.getSesionComercial();
            this.administrarPadronLecturasDAOLocal.darByCriticadoMasivo(s, listaTbHistoricoLecturasT);
        } finally {
            Sesion.cerrarSession(s);
        }
        return b;
    }

    @Override
    public List<TbMedicionCodigos> buscarCodigosLectura() throws RuntimeException {
        Session s = null;
        List<TbMedicionCodigos> listaCodigosLectura = null;
        boolean b = false;
        try {
            s = Sesion.getSesionComercial();
            listaCodigosLectura = this.administrarPadronLecturasDAOLocal.buscarCodigosLectura(s);
        } finally {
            Sesion.cerrarSession(s);
        }
        return listaCodigosLectura;
    }

    @Override
    public LevantaLecturaRechazo obtenerAvanceLecturaRechazados(
            List<me_TableBeanBindingFileExcelAvanceLecturas> avanceLecturas) throws ExceptionAdministrarPadronLecturas {
        LevantaLecturaRechazo lecturaRechazo = new LevantaLecturaRechazo();
        Session s = null;
        ArrayList<LecturaSuministroError> lecturasRechazadas = new ArrayList<LecturaSuministroError>();
        try {
            s = Sesion.getSesionComercial();
            List<TbMedicionCodigos> listaCodigosLectura = administrarPadronLecturasDAOLocal.buscarCodigosLectura(s);
            verlog.debug("buscar:" + listaCodigosLectura);
            for (me_TableBeanBindingFileExcelAvanceLecturas lectura : avanceLecturas) {
                try {
                    evaluarLectura(lectura, listaCodigosLectura);
                } catch (ExceptionAdministrarPadronLecturas eapl) {
                    LecturaSuministroError lecturaSuministroError = new LecturaSuministroError(
                            lectura.getIdHistoricoLecturas(), lectura.getNumInscripcion(),
                            eapl.getErrorAvanceMedicion().ordinal());
                    lecturasRechazadas.add(lecturaSuministroError);
                    verlog.debug(lectura.getNumInscripcion() + " - " + eapl.getMessage());
                }
            }
            lecturaRechazo.setLecturas(lecturasRechazadas);
            if (!lecturasRechazadas.isEmpty()) {
                ErrorAvanceMedicion[] values = ExceptionAdministrarPadronLecturas.ErrorAvanceMedicion.values();
                ArrayList<String> mensajes = new ArrayList<String>();
                for (ErrorAvanceMedicion error : values) {
                    mensajes.add(error.toString());
                }
                lecturaRechazo.setMapaMensajes(mensajes);
            }
        } finally {
            Sesion.cerrarSession(s);
        }
        return lecturaRechazo;
    }

    @Override
    public void cargarAvanceLecturaPorPadron(List<me_TableBeanBindingFileExcelAvanceLecturas> lecturas,
            TbFileExcelPadronLecturas tbFileExcelPadronLecturas) throws Exception {
        Session s = null;
        try {
            s = Sesion.getSesionComercial();
            List<TbHistoricoLecturas> historicos = new ArrayList<TbHistoricoLecturas>(1);
            int cantidad_leidos = 0;
            int num_corr_ruta_lectura = -1;
            /*
             * int id_provincia = 0; int id_distrito = 0; int id_ciclo = 0; int anio = 0;
             * int mes = 0; int num_ruta=0;
             */
            TbPeriodo periodo = null;
            TbRutaAvanceMedicion avanceMedicion = null;
            TbRutaAvanceMedicion avanceMedicionAnterior = null;
            Date fechaSubidaLectura = null;
            boolean actualizarRutaAvanceMedicion = Boolean.FALSE; // LA 1ERA VEZ NO DEBE ACTUALIZAR
            for (me_TableBeanBindingFileExcelAvanceLecturas lectura : lecturas) {
                TbHistoricoLecturas historicoLecturas = administrarPadronLecturasDAOLocal.buscarHistoricoLecturas(s,
                        lectura.getIdHistoricoLecturas());
                if (historicoLecturas == null)
                    throw new RuntimeException(
                            "NO SE ENCONTRÓ REGISTRO EN HISTÓRICO DE LECTURAS. ARCHIVO PADRÓN DE LECTURAS NO ES EL ORIGINAL");
                historicoLecturas = convertir_me_TableBeanBindingFileExcelAvanceLecturas_A_TbHistoricoLecturas(lectura,
                        historicoLecturas);
                historicoLecturas.setLecturaFlagFinal(Boolean.TRUE);
                fechaSubidaLectura = Calendar.getInstance().getTime();
                historicoLecturas.setFechaSubidaLectura(fechaSubidaLectura);
                historicos.add(historicoLecturas);
                periodo = historicoLecturas.getTbPeriodo();
                avanceMedicion = administrarPadronLecturasDAOLocal.buscarRutaAvanceMedicionByNumInscripcion(s,
                        historicoLecturas.getTbSuministro().getNumInscripcion());
                if (avanceMedicion == null)
                    throw new RuntimeException("NO SE ENCONTRÓ RUTA DE LECTURA DEL SUMINISTRO:"
                            + historicoLecturas.getTbSuministro().getNumInscripcion() + " EN RUTA DE AVANCE MEDICIÓN");
                if (num_corr_ruta_lectura != avanceMedicion.getTbRutaAvanceMedicionPK().getNumCorrRutaLectura()) {
                    if (actualizarRutaAvanceMedicion) {
                        avanceMedicionAnterior.setNroSuministrosLeidos(
                                avanceMedicionAnterior.getNroSuministrosLeidos() + cantidad_leidos);
                        administrarPadronLecturasDAOLocal.actualizarRutaAvanceMedicion(s, avanceMedicionAnterior);
                    }
                    cantidad_leidos = 0;
                    actualizarRutaAvanceMedicion = Boolean.TRUE;
                }
                cantidad_leidos++;
                avanceMedicionAnterior = avanceMedicion;
                num_corr_ruta_lectura = avanceMedicion.getTbRutaAvanceMedicionPK().getNumCorrRutaLectura();
            }

            administrarPadronLecturasDAOLocal.actualizarAvanceRutasPorPadron(s, historicos, tbFileExcelPadronLecturas);
            // ACTUALIZANDO EL ÚLTIMO LOTE DE RUTA AVANCE DE MEDICIÓN
            avanceMedicion.setNroSuministrosLeidos(avanceMedicion.getNroSuministrosLeidos() + cantidad_leidos);
            administrarPadronLecturasDAOLocal.actualizarRutaAvanceMedicion(s, avanceMedicion);
            // ELIMINANDO PADRON DE LECTURAS DE TABLA TbFileExcelPadronLecturas
            administrarPadronLecturasDAOLocal.eliminarTemporalesPadronLecturas(s,
                    avanceMedicion.getTbRutaAvanceMedicionPK().getIdProvinciaCiclo(),
                    avanceMedicion.getTbRutaAvanceMedicionPK().getIdDistritoCiclo(),
                    avanceMedicion.getTbRutaAvanceMedicionPK().getIdCiclo(), avanceMedicion.getIdSector(),
                    periodo.getTbPeriodoPK().getIdPeriodoAnio(), periodo.getTbPeriodoPK().getIdPeriodoMes());
        } catch (Exception e) {
            verlog.warn(e.getMessage());
            e.printStackTrace();
            throw e;
        } finally {
            Sesion.cerrarSession(s);
        }
    }

    private TbHistoricoLecturas convertir_me_TableBeanBindingFileExcelAvanceLecturas_A_TbHistoricoLecturas(
            me_TableBeanBindingFileExcelAvanceLecturas lectura, TbHistoricoLecturas tbHistoricoLecturas) {
        try {
            tbHistoricoLecturas.setFechaLectura(new Fecha(lectura.getFechaLectura()).getDate());
        } catch (ParseException ex) {
            tbHistoricoLecturas.setFechaLectura(Calendar.getInstance().getTime());
        }
        if (lectura.getLectura() != null) {
            tbHistoricoLecturas.setLecturaDiametroMayor(lectura.getLectura());
        }
        if (lectura.getLecturaParalela() != null) {
            tbHistoricoLecturas.setLecturaDiametroMenor(lectura.getLecturaParalela());
        }
        if (lectura.getCodLectura() != null && lectura.getCodLectura().length() > 0) {
            if (!lectura.isImpedimento()) {
                tbHistoricoLecturas.setIdTipoLecturaT(lectura.getCodLectura().trim());
                tbHistoricoLecturas.setIdTipoImpedimentoT(Parametro.idTipoImpedimento_SIN_IMPEDIMENTO.getVal()); // "-1");
            } else {
                tbHistoricoLecturas.setIdTipoLecturaT(Parametro.idTipoLectura_SIN_LECTURA.getVal()); // "-1");
                tbHistoricoLecturas.setIdTipoImpedimentoT(lectura.getCodLectura().trim());
                tbHistoricoLecturas.setLecturaDiametroMayor(0);
                tbHistoricoLecturas.setLecturaDiametroMenor(0);
            }

        }
        if (lectura.getCodObservacion() != null && lectura.getCodObservacion().length() > 0) {
            tbHistoricoLecturas.setIdTipoObservacionT(lectura.getCodObservacion().trim());
        }
        tbHistoricoLecturas.setEstadoLectura(Parametro.idEstadoLecturaT_LEIDA.getInt());
        return tbHistoricoLecturas;
    }

    private void evaluarLectura(me_TableBeanBindingFileExcelAvanceLecturas lectura,
            List<TbMedicionCodigos> listaCodigosLectura) throws ExceptionAdministrarPadronLecturas {

        String codLectura = lectura.getCodLectura();
        String codObservacion = lectura.getCodObservacion();
        codObservacion = codObservacion == null || codObservacion.isEmpty() ? null : codObservacion;
        if (lectura.getFechaLectura() == null) {
            throw new ExceptionAdministrarPadronLecturas(ErrorAvanceMedicion.FALTA_FECHA_LECTURA);
        } else {
            String fechaLec = lectura.getFechaLectura();
            Date fechaLectura = null;
            try {
                fechaLectura = Fecha.getDate(fechaLec);
            } catch (ParseException ex) {
                throw new ExceptionAdministrarPadronLecturas(ErrorAvanceMedicion.ERROR_CONVERTIR_FECHA);
            }

            Date hoy = Calendar.getInstance().getTime();
            if (fechaLectura.after(hoy)) {
                throw new ExceptionAdministrarPadronLecturas(ErrorAvanceMedicion.FECHA_POSTERIOR_ACTUAL);
            }
            if (new Fecha(fechaLectura).getAnio() != new Fecha(hoy).getAnio()) {
                throw new ExceptionAdministrarPadronLecturas(ErrorAvanceMedicion.ANIO_DIFERENTE_ACTUAL);
            }
        }

        if (codLectura == null && codObservacion == null) {
            throw new ExceptionAdministrarPadronLecturas(ErrorAvanceMedicion.COD_LECTURA_OBSERVACION);
        }

        if (codLectura != null) {
            TbMedicionCodigos codigoLectura = buscarTipoLecturaImpedimentoObservacion(listaCodigosLectura, codLectura);
            if (codigoLectura == null) {
                throw new ExceptionAdministrarPadronLecturas(ErrorAvanceMedicion.COD_LECTURA_NO_EXISTE);
            }
            if (!codigoLectura.getFlagHabilitado()) {
                if (codigoLectura.getNormal()) {
                    throw new ExceptionAdministrarPadronLecturas(ErrorAvanceMedicion.CODIGO_LECTURA_DESHABILITADO);
                }
                if (codigoLectura.getImpedimento()) {
                    throw new ExceptionAdministrarPadronLecturas(
                            ErrorAvanceMedicion.CODIGO_IMPEDIMENTO_LECTURA_DESHABILITADO);
                }
                if (codigoLectura.getObservacion()) {
                    throw new ExceptionAdministrarPadronLecturas(
                            ErrorAvanceMedicion.CODIGO_OBSERVACION_LECTURA_DESHABILITADO);
                }
            }
            if (codigoLectura.getImpedimento()) {
                if (lectura.getLectura() != null || lectura.getLecturaParalela() != null) {
                    throw new ExceptionAdministrarPadronLecturas(ErrorAvanceMedicion.COD_LECTURA_NO_LECTURA);
                }
                if (lectura.getCodObservacion() != null) {
                    TbMedicionCodigos codigoObservacion = buscarTipoLecturaImpedimentoObservacion(listaCodigosLectura,
                            codObservacion);
                    if (codigoObservacion == null) {
                        throw new ExceptionAdministrarPadronLecturas(ErrorAvanceMedicion.COD_OBSERVACION_NO_EXISTE);
                    }
                    if (!codigoObservacion.getObservacion()) {
                        throw new ExceptionAdministrarPadronLecturas(
                                ErrorAvanceMedicion.COD_OBSERVACION_DEBE_SER_OBSERVACION);
                    }
                    if (!codigoObservacion.getFlagHabilitado()) {
                        if (codigoObservacion.getObservacion()) {
                            throw new ExceptionAdministrarPadronLecturas(
                                    ErrorAvanceMedicion.CODIGO_OBSERVACION_LECTURA_DESHABILITADO);
                        }
                    }
                }
            } else if (codigoLectura.getNormal()) {
                // lectura obligatoria para lectura norma, inicial, y medidor invertido
                if (codLectura.equalsIgnoreCase(Parametro.idTipoLectura_MEDICION_NORMAL.getVal())
                        || codLectura.equalsIgnoreCase(Parametro.idTipoLectura_MEDICION_INICIAL.getVal())
                        || codLectura.equalsIgnoreCase(Parametro.idTipoLectura_MEDIDOR_INVERTIDO.getVal())) {
                    if (lectura.getLectura() == null) {
                        throw new ExceptionAdministrarPadronLecturas(ErrorAvanceMedicion.COD_LECTURA_FALTA_LECTURA);
                    }
                }
                if (codObservacion != null) {
                    TbMedicionCodigos codigoObservacion = buscarTipoLecturaImpedimentoObservacion(listaCodigosLectura,
                            codObservacion);
                    if (codigoObservacion == null) {
                        throw new ExceptionAdministrarPadronLecturas(ErrorAvanceMedicion.COD_OBSERVACION_NO_EXISTE);
                    }
                    if (!codigoObservacion.getObservacion()) {
                        throw new ExceptionAdministrarPadronLecturas(
                                ErrorAvanceMedicion.COD_OBSERVACION_DEBE_SER_OBSERVACION);
                    }
                    if (!codigoObservacion.getFlagHabilitado()) {
                        if (codigoObservacion.getObservacion()) {
                            throw new ExceptionAdministrarPadronLecturas(
                                    ErrorAvanceMedicion.CODIGO_OBSERVACION_LECTURA_DESHABILITADO);
                        }
                    }
                }
            } else if (codigoLectura.getObservacion()) {
                throw new ExceptionAdministrarPadronLecturas(ErrorAvanceMedicion.COD_LECTURA_NO_DEBE_SER_OBSERVACION);
            }
        } else {
            throw new ExceptionAdministrarPadronLecturas(ErrorAvanceMedicion.COD_LECTURA_NO_VACIO);
        }
    }

    private TbMedicionCodigos buscarTipoLecturaImpedimentoObservacion(List<TbMedicionCodigos> listaCodigosLectura,
            String codigo) {
        TbMedicionCodigos tbMedicionCodigos = new TbMedicionCodigos(Integer.valueOf(codigo));
        int indexOf = listaCodigosLectura.indexOf(tbMedicionCodigos);
        if (indexOf < 0) {
            return null;
        }
        return listaCodigosLectura.get(indexOf);
    }

    @Override
    public boolean generacionConsumos(int id_provincia, int id_distrito, int id_ciclo, int anio, int mes,
            String usuario_responsable) throws Exception {
        Session s = null;

        boolean exito = false;
        try {
            System.out.println("**************************OBTENIENDO SESION PARA GENERAR CONSUMOS********************");
            s = Sesion.getSesionProcesosComerciales();
            exito = administrarPadronLecturasDAOLocal.generacionConsumos(s, id_provincia, id_distrito, id_ciclo, anio,
                    mes, -1, usuario_responsable);
            if (exito) {
                exito = administrarPadronLecturasDAOLocal.cerrarRutasAvanceMedicion(s, anio, mes, id_provincia,
                        id_distrito, id_ciclo);

            }
        } finally {
            Sesion.cerrarSession(s);
        }

        return exito;
    }

    @Override
    public boolean verificarAmbitoDistrito(Integer id_provincia, Integer id_distrito) throws Exception {
        Session s = null;
        boolean exito = false;
        try {
            s = Sesion.getSesionProcesosComerciales();

            Integer cant_ambito_tarifario_categoria = s.createNativeQuery("select count(*) from tb_distrito as d "
                    + "    inner join tb_distrito_ambito_tarifario as dat "
                    + " on d.id_provincia=dat.id_provincia and d.id_distrito=dat.id_distrito "
                    + "inner join tb_ambito_tarifario as tat " + "on dat.id_ambito_tarifario=tat.id_ambito_tarifario "
                    + "inner join tb_ambito_tarifario_categoria as atc "
                    + "on dat.id_ambito_tarifario=atc.id_ambito_tarifario " + "where d.id_provincia=" + id_provincia
                    + " and d.id_distrito=" + id_distrito, Integer.class).uniqueResultOptional().orElse(0);

            if (cant_ambito_tarifario_categoria > 0) {
                exito = true;
            } else {
                throw new ExceptionComercial("NO SE HA ESTABLECIDO EL AMBITO TARIFARIO CATEGORIA PARA ESTE DISTRITO");
            }
            Integer cant_ambito_categoria_volumenes_asignado = s.createNativeQuery(
                    "select count(*) from tb_distrito as d " + "inner join tb_distrito_ambito_tarifario as dat"
                            + "     on d.id_provincia=dat.id_provincia and d.id_distrito=dat.id_distrito "
                            + " inner join tb_ambito_tarifario as tat"
                            + "     on dat.id_ambito_tarifario=tat.id_ambito_tarifario"
                            + " inner join tb_ambito_tarifario_categoria as atc "
                            + "     on dat.id_ambito_tarifario=atc.id_ambito_tarifario "
                            + " inner join tb_ambito_tarifario_categoria_volumenes_asignados as atcva"
                            + "     on atc.id_ambito_tarifario_categoria=atcva.id_ambito_tarifario_categoria"
                            + " where d.id_provincia=" + id_provincia + " and d.id_distrito=" + id_distrito,
                    Integer.class).uniqueResultOptional().orElse(0);

            if (cant_ambito_categoria_volumenes_asignado > 0) {
                exito = true;
            } else {
                throw new ExceptionComercial(
                        "NO SE HA ESTABLECIDO VOLUMENES ASGINADOS EN EL AMBITO TARIFARIO CATEGORIA PARA ESTE DISTRITO");
            }

        } finally {
            Sesion.cerrarSession(s);
        }

        return exito;
    }

    @Override
    public boolean verficarUnicoPeriodoAbierto(Integer id_provincia, Integer id_distrito) throws Exception {
        Session s = null;

        boolean exito = false;
        try {
            s = Sesion.getSesionProcesosComerciales();
            Integer cant_periodos_abiertos = s
                    .createNativeQuery("select count(*) from tb_periodo where flag_cerrado =false ", Integer.class)
                    .uniqueResultOptional().orElse(0);

            if (cant_periodos_abiertos == 0) {
                throw new ExceptionComercial("NO SE HA ESTABLECIDO NINGUN PERIODO ABIERTO");
            } else {
                if (cant_periodos_abiertos == 1) {
                    exito = true;
                } else {
                    if (cant_periodos_abiertos > 1) {
                        throw new ExceptionComercial(
                                "EXISTE MAS DE UN PERIODO ABIERTO, SOLO SE PERMITE TENER UN PERIODO ABIERTO");
                    }
                }
            }

        } finally {
            Sesion.cerrarSession(s);
        }

        return exito;

    }

    @Override
    public boolean generacionConsumos_x_Ruta(int id_provincia, int id_distrito, int id_ciclo, int anio, int mes,
            int id_ruta, String usuario_responsable) throws Exception {
        Session s = null;
        boolean exito = false;
        try {
            s = Sesion.getSesionComercial();
            exito = administrarPadronLecturasDAOLocal.generacionConsumos(s, id_provincia, id_distrito, id_ciclo, anio,
                    mes, id_ruta, usuario_responsable);
            if (exito) {
                exito = administrarPadronLecturasDAOLocal.cerrarRutasAvanceMedicion(s, anio, mes, id_provincia,
                        id_distrito, id_ciclo);
            }
        } finally {
            Sesion.cerrarSession(s);
        }
        return exito;
    }

    @Override
    public boolean aptoForLevantarLecturaByNumInscripcionPeriodo(Long numInscripcion, TbPeriodoPK tbPeriodoPK)
            throws Exception {
        Session s = null;
        boolean b = false;
        try {
            s = Sesion.getSesionComercial();
            administrarPadronLecturasDAOLocal.aptoForLevantarLecturaByNumInscripcionPeriodo(s, numInscripcion,
                    tbPeriodoPK);
        } finally {
            Sesion.cerrarSession(s);
        }
        return b;
    }

    @Override
    public TbRutaAvanceMedicion buscarRutaAvanceMedicionByRutaLectura(Integer numRuta) throws Exception {
        Session s = null;
        TbRutaAvanceMedicion avanceMedicion = null;
        try {
            s = Sesion.getSesionComercial();
            avanceMedicion = administrarPadronLecturasDAOLocal.buscarRutaAvanceMedicionByRutaLectura(s, numRuta);
        } finally {
            Sesion.cerrarSession(s);
        }
        return avanceMedicion;
    }

    @Override
    public void updateRutaAvanceMedicion(TbRutaAvanceMedicion tbRutaAvanceMedicion) throws Exception {
        Session s = null;
        try {
            s = Sesion.getSesionComercial();
            administrarPadronLecturasDAOLocal.updateRutaAvanceMedicion(s, tbRutaAvanceMedicion);
        } finally {
            Sesion.cerrarSession(s);
        }
    }

    @Override
    public String generarPadronLecturasByStoredProcedure(int anio, int mes, int id_provincia, int id_distrito,
            int id_ciclo) throws Exception {
        Session s = null;
        String mensaje = "";
        try {
            s = Sesion.getSesionComercial();
            mensaje = administrarPadronLecturasDAOLocal.generarPadronLecturasByStoredProcedure(s, anio, mes,
                    id_provincia, id_distrito, id_ciclo);

            if (mensaje.indexOf("EXITO") != -1) {
                List<se_TableBeanBinding_UsuariosPorSistema> lista = seguridadDelegate
                        .listaUsuariosPorSistema(Parametro.IdArea_MEDICION.getInt());
                for (se_TableBeanBinding_UsuariosPorSistema usuarioMed : lista) {
                    int idProvinciaUsuario = usuarioMed.getProvincia();
                    int idDistritoUsuario = usuarioMed.getDistrito();
                    if (idProvinciaUsuario == 0 || (idProvinciaUsuario == id_provincia
                            && (idDistritoUsuario == 0 || idDistritoUsuario == id_distrito))) {
                        TbDistrito tbDistrito = servicioListas.buscarDistrito(id_provincia, id_distrito);
                        TbProvincia tbProvincia = tbDistrito.getTbProvincia();
                        String msj = "PADRON LECTURAS GENERADO:" + tbProvincia.getDescripcionProvincia() + "-"
                                + tbDistrito.getDescripcionDistrito() + ", CICLO " + id_ciclo;
                        administrarAlertasDAO.guardarNotificacion("99999999", usuarioMed.getId_usuario(), msj); // USUARIO
                                                                                                                // SISGECO
                    }
                }
            }
        } finally {
            Sesion.cerrarSession(s);

        }
        return mensaje;
    }

    @Override
    public List<me_TableBeanBinding_SuministrosConsumos_Ruta> obtenerConsumosSuministros_Ruta(int id_provincia,
            int id_distrito, int id_sector, int id_ciclo, int periodoAnio, int periodoMes, int num_ruta)
            throws Exception {
        Session s = null;
        List<me_TableBeanBinding_SuministrosConsumos_Ruta> lista = null;
        try {
            s = Sesion.getSesionComercial();
            lista = administrarPadronLecturasDAOLocal.obtenerConsumosSuministros_Ruta(s, id_provincia, id_distrito,
                    id_sector, id_ciclo, periodoAnio, periodoMes, num_ruta);
        } finally {
            Sesion.cerrarSession(s);
        }
        return lista;
    }

    @Override
    public boolean guardarTbFileExcelPadronLecturas(TbFileExcelPadronLecturas tbFileExcelPadronLecturas)
            throws Exception {
        Session s = null;
        boolean flag = false;
        try {
            s = Sesion.getSesionComercial();
            flag = this.administrarPadronLecturasDAOLocal.guardarTbFileExcelPadronLecturas(s,
                    tbFileExcelPadronLecturas);
        } finally {
            Sesion.cerrarSession(s);
        }
        return flag;
    }

    @Override
    public boolean registrarTbFileExcelPadronLecturas(TbFileExcelPadronLecturas tbFileExcelPadronLecturas)
            throws Exception {
        Session s = null;
        boolean flag = false;
        try {
            s = Sesion.getSesionComercial();
            flag = this.administrarPadronLecturasDAOLocal.registrarTbFileExcelPadronLecturas(s,
                    tbFileExcelPadronLecturas);
        } finally {
            Sesion.cerrarSession(s);
        }
        return flag;
    }
    // ----------------------------------------------------------------------------------

    public AdministrarPredioDAOLocal getAdministrarPredioDAOLocal() {
        return administrarPredioDAOLocal;
    }

    public void setAdministrarPredioDAOLocal(AdministrarPredioDAOLocal administrarPredioDAOLocal) {
        this.administrarPredioDAOLocal = administrarPredioDAOLocal;
    }

    public AdministrarAlertasDAO getAdministrarAlertasDAO() {
        return administrarAlertasDAO;
    }

    public void setAdministrarAlertasDAO(AdministrarAlertasDAO administrarAlertasDAO) {
        this.administrarAlertasDAO = administrarAlertasDAO;
    }

    public AdministrarPadronLecturasDAOLocal getAdministrarPadronLecturasDAOLocal() {
        return administrarPadronLecturasDAOLocal;
    }

    public void setAdministrarSuministroDAOLocal(AdministrarSuministroDAOLocal administrarSuministroDAOLocal) {
        this.administrarSuministroDAOLocal = administrarSuministroDAOLocal;
    }

    public AdministrarSuministroDAOLocal getAdministrarSuministroDAOLocal() {
        return administrarSuministroDAOLocal;
    }

    public void setAdministrarPadronLecturasDAOLocal(
            AdministrarPadronLecturasDAOLocal administrarPadronLecturasDAOLocal) {
        this.administrarPadronLecturasDAOLocal = administrarPadronLecturasDAOLocal;
    }

    public ProgramaFacturacionDAOLocal getProgramaFacturacionDAOLocal() {
        return programaFacturacionDAOLocal;
    }

    public void setProgramaFacturacionDAOLocal(ProgramaFacturacionDAOLocal programaFacturacionDAOLocal) {
        this.programaFacturacionDAOLocal = programaFacturacionDAOLocal;
    }

    // --------Secuenciar Suministros
    @Override
    public boolean guardaSecuenciaLectura(int numCorrRuta, long inscripcion, int secuencia, String obs)
            throws Exception {
        boolean exito = administrarPadronLecturasDAOLocal.guardaSecuenciaLectura(numCorrRuta, inscripcion, secuencia,
                obs);
        if (exito) {
            Session s = null;
            try {
                s = Sesion.getSesionComercial();
                TbRutaLectura tbRutaLectura = s
                        .createQuery("FROM TbRutaLectura t WHERE t.numCorrRutaLectura = :numCorrRuta",
                                TbRutaLectura.class)
                        .setParameter("numCorrRuta", numCorrRuta).uniqueResult();

                TbComportamientoComercial comportamientoComercial = new TbComportamientoComercial();
                comportamientoComercial.setDescripcion("ASIGNACIÓN RUTA LECTURA: " + tbRutaLectura.getIdRutaLectura()
                        + ", CON SECUENCIA: " + secuencia + " POR USUARIO " + servicioUsuario.getDniUsuario() + " - "
                        + servicioUsuario.getUsuarioLogueado());
                comportamientoComercial.setFechaProceso(Calendar.getInstance().getTime());
                comportamientoComercial.setIdTipoAnexo(Parametro.IdAnexo_SUMINISTRO_RUTA_LECTURA.getVal());
                comportamientoComercial.setNumAnexo(tbRutaLectura.getIdRutaLectura() + " - " + secuencia);
                comportamientoComercial.setTbSuministro(new TbSuministro(inscripcion));
                s.persist(comportamientoComercial);
                s.flush();
            } finally {
                Sesion.cerrarSession(s);
            }
        }
        return exito;
    }

    @Override
    public TbSecuenciaLectura buscaSecuenciaLectura(TbSecuenciaLecturaPK tbSecuenciaLecturaPK) throws Exception {
        Session s = null;
        TbSecuenciaLectura secuenciaLectura = null;
        try {
            s = Sesion.getSesionComercial();
            secuenciaLectura = administrarPadronLecturasDAOLocal.buscaSecuenciaLectura(s, tbSecuenciaLecturaPK);
        } finally {
            Sesion.cerrarSession(s);
        }
        return secuenciaLectura;
    }

    @Override
    public boolean editaSecuenciaLectura(TbSecuenciaLectura tbSecuenciaLectura) throws Exception {
        Session s = null;
        boolean b = false;
        try {
            s = Sesion.getSesionComercial();
            b = administrarPadronLecturasDAOLocal.editaSecuenciaLectura(s, tbSecuenciaLectura);
        } finally {
            Sesion.cerrarSession(s);
        }
        return b;
    }

    // Ruta de Lecturas
    @Override
    public List<TbRutaLectura> buscaRutaLectura(Integer prov, Integer dist) throws Exception {
        Session s = null;
        List<TbRutaLectura> lista = null;
        try {
            s = Sesion.getSesionComercial();
            lista = this.administrarPadronLecturasDAOLocal.buscaRutaLectura(s, prov, dist);
        } finally {
            Sesion.cerrarSession(s);
        }
        return lista;
    }

    @Override
    public void registrarRutaLectura(TbRutaLectura rutaLectura) throws Exception {
        Session s = null;
        List<TbRutaLectura> listaRutas = null;
        try {
            s = Sesion.getSesionComercial();
            listaRutas = s.createNamedQuery("TbRutaLectura.findByProvinciaDistritoSectorComercial", TbRutaLectura.class)
                    .setParameter("idProvincia", rutaLectura.getTbDistrito().getTbDistritoPK().getIdProvincia())
                    .setParameter("idDistrito", rutaLectura.getTbDistrito().getTbDistritoPK().getIdDistrito())
                    .setParameter("idSectorComercial", rutaLectura.getIdSectorComercial()).getResultList();

            if (listaRutas != null && !listaRutas.isEmpty()) {
                for (TbRutaLectura temp : listaRutas) {
                    if (temp.getIdRutaLectura() == rutaLectura.getIdRutaLectura()) {
                        throw new ExceptionComercial("EL ID DE RUTA: " + rutaLectura.getIdRutaLectura()
                                + " YA LO TIENE ASIGNADO OTRA RUTA DEL MISMO SECTOR COMERCIAL. DEBE ASIGNARLE OTRO ID.");
                    }
                }
            }
            this.administrarPadronLecturasDAOLocal.registrarRutaLectura(s, rutaLectura);
        } finally {
            Sesion.cerrarSession(s);
        }
    }

    @Override
    public void actualizarRutaLectura(TbRutaLectura rutaLectura) throws Exception {
        Session s = null;
        Session sesionConsulta = null;
        List<TbRutaLectura> listaRutas = null;
        try {
            s = Sesion.getSesionComercial();
            sesionConsulta = Sesion.getSesionConsultasComercial();
            listaRutas = sesionConsulta
                    .createNamedQuery("TbRutaLectura.findByProvinciaDistritoSectorComercial", TbRutaLectura.class)
                    .setParameter("idProvincia", rutaLectura.getTbDistrito().getTbDistritoPK().getIdProvincia())
                    .setParameter("idDistrito", rutaLectura.getTbDistrito().getTbDistritoPK().getIdDistrito())
                    .setParameter("idSectorComercial", rutaLectura.getIdSectorComercial()).getResultList();

            if (listaRutas != null && !listaRutas.isEmpty()) {
                for (TbRutaLectura temp : listaRutas) {
                    if (!(temp.getNumCorrRutaLectura().equals(rutaLectura.getNumCorrRutaLectura()))
                            && (temp.getIdRutaLectura() == rutaLectura.getIdRutaLectura())) {
                        throw new ExceptionComercial("EL ID DE RUTA: " + rutaLectura.getIdRutaLectura()
                                + " YA LO TIENE ASIGNADO OTRA RUTA DEL MISMO SECTOR COMERCIAL. DEBE ASIGNARLE OTRO ID.");
                    }
                }
            }
            this.administrarPadronLecturasDAOLocal.actualizarRutaLectura(s, rutaLectura);
        } finally {
            Sesion.cerrarSession(sesionConsulta);
            Sesion.cerrarSession(s);
        }
    }

    @Override
    public List<TbRutaLectura> obtenerRutasLectura(Integer idProvincia, Integer idDistrito, Integer idSectorComercial)
            throws Exception {
        Session s = null;
        List<TbRutaLectura> lista = null;
        try {
            s = Sesion.getSesionComercial();
            lista = this.administrarPadronLecturasDAOLocal.obtenerRutasLectura(s, idProvincia, idDistrito,
                    idSectorComercial);
        } finally {
            Sesion.cerrarSession(s);
        }
        return lista;
    }

    @Override
    public List<TbRutaReparto> obtenerRutasReparto(Integer idProvincia, Integer idDistrito, Integer idSectorComercial)
            throws Exception {
        Session s = null;
        List<TbRutaReparto> lista = null;
        try {
            s = Sesion.getSesionComercial();
            lista = this.administrarPadronLecturasDAOLocal.obtenerRutasReparto(s, idProvincia, idDistrito,
                    idSectorComercial);
        } finally {
            Sesion.cerrarSession(s);
        }
        return lista;
    }

    @Override
    public List<TO_ObjetoTipo> obtenerRutasRepartoTO(Integer idProvincia, Integer idDistrito,
            Integer idSectorComercial) {
        Session s = null;
        List<TO_ObjetoTipo> lista = null;
        try {
            s = Sesion.getSesionComercial();
            List<TbRutaReparto> listaRutas = this.administrarPadronLecturasDAOLocal.obtenerRutasReparto(s, idProvincia,
                    idDistrito, idSectorComercial);
            if (listaRutas != null) {
                lista = Utiles_Convert_Entidad_TO.convierteListaRutaRepartoATO(listaRutas);
            } else {
                lista = new ArrayList<TO_ObjetoTipo>(0);
            }
        } finally {
            Sesion.cerrarSession(s);
        }
        return lista;
    }

    @Override
    public List<TO_ObjetoTipo> obtenerRutasLecturaTO(Integer idProvincia, Integer idDistrito,
            Integer idSectorComercial) {
        Session s = null;
        List<TO_ObjetoTipo> lista = null;
        try {
            s = Sesion.getSesionComercial();
            List<TbRutaLectura> listaRutas = this.administrarPadronLecturasDAOLocal.obtenerRutasLectura(s, idProvincia,
                    idDistrito, idSectorComercial);
            if (listaRutas != null) {
                lista = Utiles_Convert_Entidad_TO.convierteListaRutaLecturaATO(listaRutas);
            } else {
                lista = new ArrayList<TO_ObjetoTipo>(0);
            }
        } finally {
            Sesion.cerrarSession(s);
        }
        return lista;
    }

    @Override
    public Long getCantidadSuministrosConMedidor(int id_provincia, int id_distrito, int id_ciclo) throws Exception {
        Session s = null;
        Long l = null;
        try {
            s = Sesion.getSesionComercial();
            l = administrarPadronLecturasDAOLocal.getCantidadSuministrosConMedidor(s, id_provincia, id_distrito,
                    id_ciclo);
        } finally {
            Sesion.cerrarSession(s);
        }
        return l;
    }

    private void verificarEstablecerObservacionEnCritica(TbHistoricoLecturas tbHistoricoLecturas,
            TableBeanBindingFileExcelCriticas lectura, List<TbMedicionCodigos> listTbMedicionCodigos) {
        if (lectura.getCodObservacion() != null && !lectura.getCodObservacion().isEmpty() && (Integer
                .parseInt(lectura.getCodObservacion()) != Parametro.idTipoImpedimento_SIN_IMPEDIMENTO.getInt())) {
            TbMedicionCodigos codigoMedicion = buscarTipoLecturaImpedimentoObservacion(listTbMedicionCodigos,
                    lectura.getCodObservacion());
            if (codigoMedicion == null) {
                throw new ExceptionAdministrarPadronLecturas(
                        ExceptionAdministrarPadronLecturas.ErrorLevantaCritica.NO_OBSERVACION);
            } else {
                if (!codigoMedicion.getFlagHabilitado()) {
                    if (codigoMedicion.getImpedimento()) {
                        throw new ExceptionAdministrarPadronLecturas(
                                ErrorLevantaCritica.CODIGO_IMPEDIMENTO_LECTURA_DESHABILITADO);
                    }
                    if (codigoMedicion.getObservacion()) {
                        throw new ExceptionAdministrarPadronLecturas(
                                ErrorLevantaCritica.CODIGO_OBSERVACION_LECTURA_DESHABILITADO);
                    }
                }
                if (codigoMedicion.getObservacion()) {
                    tbHistoricoLecturas.setIdTipoObservacionT("" + lectura.getCodObservacion());
                }
                if (codigoMedicion.getImpedimento()) { // TIENE IMPEDIMENTO
                    tbHistoricoLecturas.setIdTipoImpedimentoT("" + lectura.getCodObservacion());
                    tbHistoricoLecturas.setIdTipoLecturaT(Parametro.idTipoLectura_SIN_LECTURA.getVal());
                } else {
                    tbHistoricoLecturas.setIdTipoImpedimentoT(Parametro.idTipoImpedimento_SIN_IMPEDIMENTO.getVal());
                    tbHistoricoLecturas.setIdTipoLecturaT(Parametro.idTipoLectura_MEDICION_NORMAL.getVal());
                }
            }
        } else {
            tbHistoricoLecturas.setIdTipoImpedimentoT(Parametro.idTipoImpedimento_SIN_IMPEDIMENTO.getVal());
            tbHistoricoLecturas.setIdTipoObservacionT(Parametro.idTipoObservacion_SIN_OBSERVACION.getVal());
            tbHistoricoLecturas.setIdTipoLecturaT(Parametro.idTipoLectura_MEDICION_NORMAL.getVal());
        }
    }

    private void verificarEstablecerFechaEnCritica(TbHistoricoLecturas tbHistoricoLecturas,
            TableBeanBindingFileExcelCriticas lectura) {
        if (tbHistoricoLecturas.getFechaLectura().after(Calendar.getInstance().getTime())) {
            throw new ExceptionAdministrarPadronLecturas(
                    ExceptionAdministrarPadronLecturas.ErrorLevantaCritica.FECHA_SUPERIOR);
        }
        try {
            String fechaLectura = lectura.getFechaLectura();
            Date date = Fecha.getDate(fechaLectura);
            tbHistoricoLecturas.setFechaSupervisionCritica(date);
        } catch (ParseException ex) {
            tbHistoricoLecturas.setFechaLectura(null);
        }
    }

    private void verificarHistoricoLecturaCriticada(TbHistoricoLecturas tbHistoricoLecturas) {
        if (tbHistoricoLecturas == null) {
            throw new ExceptionAdministrarPadronLecturas(
                    ExceptionAdministrarPadronLecturas.ErrorLevantaCritica.NO_EXISTE_HISTORICO);
        }
        // LA LECTURA CRITICADA SIEMPRE QUEDA CRITICADA, PERO IGUAL SE VALIDA
        if (!tbHistoricoLecturas.getLecturaFlagCriticada()) {
            throw new ExceptionAdministrarPadronLecturas(ErrorLevantaCritica.LECTURA_NO_CRITICADA);
        }
        if (tbHistoricoLecturas.getLecturaFlagFinal()) {
            throw new ExceptionAdministrarPadronLecturas(
                    ExceptionAdministrarPadronLecturas.ErrorLevantaCritica.LECTURA_FINAL);
        }
    }

    private TbHistoricoLecturas buscarHistoricoLecturaAnt(Session s, TbHistoricoLecturas tbHistoricoLecturas,
            Long num_inscripcion) {
        TbHistoricoLecturas lectura_ant = null;
        lectura_ant = s.createNativeQuery(
                "from TbHistoricoLecturas as o where o.tbSuministro.numInscripcion=:num_inscripcion and o.numHistoricoLectura<:tbHistoricoLecturas "
                        + "and o.idOrigenLectura in(10,20) and o.lecturaFlagFinal=true and o.lecturaFacturable=true order by o.numHistoricoLectura desc",
                TbHistoricoLecturas.class)
                .setParameter("num_inscripcion", num_inscripcion)
                .setParameter("tbHistoricoLecturas", tbHistoricoLecturas.getNumHistoricoLectura())
                .setMaxResults(1)
                .uniqueResultOptional()
                .orElse(null);

        return lectura_ant;
    }

    private void evaluarLecturasCriticasMasivo(Session session, List<TableBeanBindingFileExcelCriticas> lecturas,
            List<TO_LecturaCriticadaLevantar> listaTOLecturaCriticadaLevantar, Map<Long, Integer> lecturasRechazadas,
            Map<Long, Integer> lecturasObviadas, TbPeriodo tbPeriodo, List<TbMedicionCodigos> listTbMedicionCodigos) {
        for (TableBeanBindingFileExcelCriticas lectura : lecturas) {
            TbHistoricoLecturas tbHistoricoLecturasCriticado = null;
            TbHistoricoLecturas tbHistoricoLecturasLevantarCritica = new TbHistoricoLecturas();
            TbHistoricoLecturas tbHistoricoLecturas_Ant = null;
            TO_LecturaCriticadaLevantar tO_LecturaCriticadaLevantar = null;
            try {
                tbHistoricoLecturasCriticado = obtenerTbHistoricoLecturasSuministroPeriodoParaLevantarCriticasMasivo(
                        session, lectura.getNumHisto());
                // verificar si no existe historico de lectura...
                verificarHistoricoLecturaCriticada(tbHistoricoLecturasCriticado);
                verificarLevantaronCritica(session, lectura.getNumInscripcion(), tbPeriodo.getTbPeriodoPK());
                creandoHistoricoLecturasAPartirLecturaCriticada(tbHistoricoLecturasCriticado,
                        tbHistoricoLecturasLevantarCritica);
                verificarEstablecerObservacionEnCritica(tbHistoricoLecturasLevantarCritica, lectura,
                        listTbMedicionCodigos);
                verificarEstablecerFechaEnCritica(tbHistoricoLecturasLevantarCritica, lectura);
                tbHistoricoLecturas_Ant = buscarHistoricoLecturaAnt(session, tbHistoricoLecturasCriticado,
                        lectura.getNumInscripcion());
                if (tbHistoricoLecturasLevantarCritica.getIdTipoImpedimentoT() == null
                        || Integer.parseInt(tbHistoricoLecturasLevantarCritica
                                .getIdTipoImpedimentoT()) == Parametro.idTipoImpedimento_SIN_IMPEDIMENTO.getInt()) {
                    if (lectura.getLecturaNeo() == null) {
                        throw new ExceptionAdministrarPadronLecturas(ErrorLevantaCritica.COD_LECTURA_FALTA_LECTURA);
                    }
                    if (tbHistoricoLecturas_Ant != null && Integer
                            .valueOf(lectura.getLecturaNeo()) < tbHistoricoLecturas_Ant.getLecturaDiametroMayor()) {
                        throw new ExceptionAdministrarPadronLecturas(ErrorLevantaCritica.DIFERENCIA_NEGATIVA);
                    }
                    tbHistoricoLecturasLevantarCritica
                            .setLecturaSupervisionCritica(Integer.parseInt(lectura.getLecturaNeo()));
                }
                tbHistoricoLecturasLevantarCritica.setEstadoLectura(Parametro.idEstadoLecturaT_LEIDA.getInt());
                tbHistoricoLecturasLevantarCritica
                        .setIdTipoLevantamientoCriticaT(Parametro.idTipoLevantamientoCritica_MASIVO.getVal());
                tO_LecturaCriticadaLevantar = new TO_LecturaCriticadaLevantar();
                tO_LecturaCriticadaLevantar.setTbHistoricoLecturasLevantarCritica(tbHistoricoLecturasLevantarCritica);
                tO_LecturaCriticadaLevantar.setTbHistoricoLecturasCriticado(tbHistoricoLecturasCriticado);
                listaTOLecturaCriticadaLevantar.add(tO_LecturaCriticadaLevantar);
            } catch (ExceptionAdministrarPadronLecturas eapl) {
                if (eapl.getErrorLevantaCritica() == ErrorLevantaCritica.CRITICA_LEVANTADA
                        || eapl.getErrorLevantaCritica() == ErrorLevantaCritica.LECTURA_FINAL) {
                    lecturasObviadas.put(lectura.getNumInscripcion(), eapl.getErrorLevantaCritica().ordinal());
                } else {
                    lecturasRechazadas.put(lectura.getNumInscripcion(), eapl.getErrorLevantaCritica().ordinal());
                }
            }
        }
    }

    private void cargarObjetosCriticasLecturasMasivo(Session session, final TbPeriodo tbPeriodo,
            HashSet<TbMedicionCodigos> listaCodigosLectura) {
        try {
            List<TbMedicionCodigos> listTbMedicionCodigos = this.administrarPadronLecturasDAOLocal
                    .buscarCodigosLectura(session);
            listaCodigosLectura = new HashSet<TbMedicionCodigos>(listTbMedicionCodigos);
            verlog.debug(listaCodigosLectura.toString());
        } catch (Exception e) {
            verlog.warn(e.getMessage());
        }
    }

    private void verificarLecturasRechazadasEnCriticasMasivo(TO_CriticasLecturasMasivo respuesta,
            Map<Long, Integer> lecturasRechazadas, Map<Long, Integer> lecturasObviadas) {
        respuesta.setLecturasRechazadas(lecturasRechazadas);
        respuesta.setLecturasObviadas(lecturasObviadas);
        if (!lecturasRechazadas.isEmpty() || !lecturasObviadas.isEmpty()) {
            ErrorLevantaCritica[] values = ExceptionAdministrarPadronLecturas.ErrorLevantaCritica.values();
            ArrayList<String> mensajes = new ArrayList<String>();
            for (ErrorLevantaCritica error : values) {
                mensajes.add(error.toString());
            }
            respuesta.setMapaMensajes(mensajes);
//            if (lecturasObviadas.isEmpty()) {
//                throw new ExceptionAdministrarPadronLecturas("EXISTEN CRITICAS QUE NO PUEDEN SER LEVANTADAS");
//            }
        }
    }

    private void levantarCriticaLecturaMasivo(Session session,
            List<TO_LecturaCriticadaLevantar> listaTOLecturaCriticadaLevantar, Map<Long, Integer> lecturasRechazadas) {
        for (TO_LecturaCriticadaLevantar tO_LecturaCriticadaLevantar : listaTOLecturaCriticadaLevantar) {
            TbHistoricoLecturas tbHistoricoLecturasCriticado = tO_LecturaCriticadaLevantar
                    .getTbHistoricoLecturasCriticado();
            TbHistoricoLecturas tbHistoricoLecturasLevantarCritica = tO_LecturaCriticadaLevantar
                    .getTbHistoricoLecturasLevantarCritica();
            try {
                levantarCriticaLecturaNeo(session, tbHistoricoLecturasLevantarCritica, tbHistoricoLecturasCriticado,
                        null);
//                levantarCriticaLectura(session, tbHistoricoLecturas);
            } catch (ExceptionAdministrarPadronLecturas eapl) {
                lecturasRechazadas.put(tbHistoricoLecturasLevantarCritica.getTbSuministro().getNumInscripcion(),
                        eapl.getErrorLevantaCritica().ordinal());
            } catch (HibernateException he) {
                throw he;
            }
        }
    }

    @Override
    public TO_CriticasLecturasMasivo procesarCriticasLecturasMasivo(List<TableBeanBindingFileExcelCriticas> lecturas) {
        TO_CriticasLecturasMasivo respuesta = new TO_CriticasLecturasMasivo();
        List<TO_LecturaCriticadaLevantar> listaTOLecturaCriticadaLevantar = new ArrayList<TO_LecturaCriticadaLevantar>(
                1);
        Map<Long, Integer> lecturasRechazadas = new HashMap<Long, Integer>();
        Map<Long, Integer> lecturasObviadas = new HashMap<Long, Integer>();
        TbPeriodo tbPeriodo = new TbPeriodo();
        HashSet<TbMedicionCodigos> listaCodigosLectura = new HashSet<TbMedicionCodigos>(1);
        List<TbMedicionCodigos> listTbMedicionCodigos = null;
        Session session = null;
        try {
            session = Sesion.getSesionComercial();
            verlog.debug("procesar evaluar registros de excel ok " + lecturas);
            verlog.debug("antes de cargar objetos");
            tbPeriodo = ((TbHistoricoLecturas) session.get(TbHistoricoLecturas.class,
                    lecturas.get(0).getNumHisto().longValue())).getTbPeriodo();
            listTbMedicionCodigos = this.administrarPadronLecturasDAOLocal.buscarCodigosLectura(session);
            cargarObjetosCriticasLecturasMasivo(session, tbPeriodo, listaCodigosLectura);
            verlog.debug("antes de evaluar reglas de negocio en lista de criticas");
            evaluarLecturasCriticasMasivo(session, lecturas, listaTOLecturaCriticadaLevantar, lecturasRechazadas,
                    lecturasObviadas, tbPeriodo, listTbMedicionCodigos);
            verlog.debug("antes de verificar lecturas rechazadas en criticas");
            verificarLecturasRechazadasEnCriticasMasivo(respuesta, lecturasRechazadas, lecturasObviadas);
            session.close();
            session = Sesion.getSesionComercial();
            verlog.debug("antes de levantar las criticas masivo");
            verlog.debug("lecturas obviadas <numInscripcion, numError>" + lecturasObviadas);
            verlog.debug("lecturas a registrar" + listaTOLecturaCriticadaLevantar);
            levantarCriticaLecturaMasivo(session, listaTOLecturaCriticadaLevantar, lecturasRechazadas);
            verlog.debug("lecturas rechazadas" + lecturasRechazadas);
            if (lecturasRechazadas.isEmpty()) {
                respuesta.setId(TO_Respuesta.EXITO);
                respuesta.setMensaje("CRITICAS PROCESADAS SATISFACTORIAMENTE");
            }
        } catch (ExceptionAdministrarPadronLecturas re) {
            respuesta.setId(TO_Respuesta.FRACASO);
            respuesta.setMensaje(re.getMessage());
            verlog.warn(re.getMessage(), re);
        } catch (Exception ex) {
            respuesta.setId(TO_Respuesta.ERROR_EXCEPCION);
            respuesta.setMensaje(ex.getMessage());
            verlog.warn(ex.getMessage(), ex);
        } finally {
            Sesion.cerrarSession(session);
        }
        return respuesta;
    }

    @Override
    public TO_CuotasConvenioEncargo procesarCuotasConvenioEncargo(
            List<TableBeanBindingFileExcelCuotasConvenioEncargo> cuotasConvenio) {
        TO_CuotasConvenioEncargo to_CuotasConvenioEncargo = new TO_CuotasConvenioEncargo();
        JSONArray array = new JSONArray();
        JSONArray array2 = new JSONArray();
        Session s = null;
        try {
            s = Sesion.getSesionComercial();

            for (TableBeanBindingFileExcelCuotasConvenioEncargo obj : cuotasConvenio) {
                TbSuministro suministro = (TbSuministro) s.get(TbSuministro.class, obj.getNumInscripcion());
                if (suministro != null) {
                    if (suministro.getHabilitado()) {
                        Integer cant_suministro_proyecto = s
                                .createNativeQuery(" select count(*) from tb_convenios_suministro as cs "
                                        + "     inner join tb_convenio as c "
                                        + "     on cs.id_corr_convenios=c.id_corr_convenios "
                                        + " inner join tb_convenio_encargatura as ce "
                                        + "     on c.id_corr_convenio_encargatura=ce.id_corr_convenio_encargatura"
                                        + " where num_inscripcion=" + obj.getNumInscripcion()
                                        + " and ce.id_corr_convenio_encargatura=" + obj.getIdProyecto(), Integer.class)
                                .uniqueResultOptional().orElse(null);

                        if (cant_suministro_proyecto == 0) {
                            TbConvenioEncargatura convenioEncargatura = (TbConvenioEncargatura) s
                                    .get(TbConvenioEncargatura.class, obj.getIdProyecto());
                            TbConvenio convenio = new TbConvenio();
                            convenio.setFechaCelebracion(Calendar.getInstance().getTime());
                            Calendar c = new GregorianCalendar(obj.getAnioInicio(), obj.getMesInicio(), 1);
                            c.add(Calendar.MONTH, obj.getNum_coutas());
                            convenio.setFechaTermino(c.getTime());
                            convenio.setIdTipoConvenioT(Parametro.IdTipoConvenio_POR_ENCARGATURA.getVal());
                            convenio.setIdEstadoConvenioT(Parametro.IdEstadoConvenio_ACTIVO.getVal());
                            convenio.setIdCorrConvenioEncargatura(convenioEncargatura.getIdCorrConvenioEncargatura());
                            s.persist(convenio);
                            TbConveniosSuministro conveniosSuministro = new TbConveniosSuministro();
                            conveniosSuministro.setIdTipoSolicitanteConvenioT(
                                    Parametro.IdTipoSolicitanteConvenio_TITULAR.getVal()); // "1");
                            conveniosSuministro.setNumInscripcion(obj.getNumInscripcion());
                            conveniosSuministro.setTbConvenio(new TbConvenio(convenio.getIdCorrConvenios()));
                            s.persist(conveniosSuministro);

                            int mes = obj.getMesInicio();
                            int anio = obj.getMesInicio();

                            for (int i = 0; i < obj.getNum_coutas(); i++) {
                                TbConvenioCuotas cuotas = new TbConvenioCuotas();
                                cuotas.setAnio(anio);
                                cuotas.setMes(mes++);
                                cuotas.setFlagCuotaInicial(false);
                                cuotas.setMonto(new BigDecimal(obj.getMonto()));
                                cuotas.setIdEstadoCuotaT("0");
                                cuotas.setComisionEncargatura(new BigDecimal(obj.getComision()));
                                cuotas.setIdConcepto(convenioEncargatura.getTbConceptos().getIdConcepto());
                                cuotas.setTbConvenioCuotasPK(
                                        new TbConvenioCuotasPK(convenio.getIdCorrConvenios(), i + 1));
                                if (mes == 13) {
                                    mes = 1;
                                    anio++;
                                }

                                s.persist(cuotas);
                            }
                            s.flush();
                        } else {
                            JSONObject o = new JSONObject();
                            o.put("id", obj.getNumInscripcion());
                            o.put("ms", "SUMINISTRO YA SE ENCUENTRA AFILIADO A ESTE CONVENIO");
                            array.add(o);
                        }
                    } else {
                        JSONObject o = new JSONObject();
                        o.put("id", obj.getNumInscripcion());
                        o.put("ms", "EL SUMINISTRO SE ENCUENTRA ANULADO");
                        array.add(o);
                    }
                } else {
                    JSONObject o = new JSONObject();
                    o.put("id", obj.getNumInscripcion());
                    o.put("ms", "EL SUMINISTRO NO EXISTE");
                    array.add(o);
                }
            }
            to_CuotasConvenioEncargo.setLecturasRechazadas(array);
            to_CuotasConvenioEncargo.setId(TO_Respuesta.EXITO);
            to_CuotasConvenioEncargo.setMensaje("COUTAS DE CONVENIOS PROCESADOS CORRECTAMENTE");

        } catch (Exception e) {
            verlog.warn(e.getMessage(), e);
        } finally {
            Sesion.cerrarSession(s);
        }

        return to_CuotasConvenioEncargo;
    }

    @Override
    public void levantarCriticaLecturaIndividual(long numHistoricoLectura, int nuevaLectura, Date fechaNuevaLectura,
            Integer idImpedimento, Integer idObservacion)
            throws ExceptionPeriodo, ExceptionAdministrarPadronLecturas, Exception {
        Session session = null;
        try {
            session = Sesion.getSesionComercial();
            TbHistoricoLecturas tbHistoricoLecturasLevantarCritica = new TbHistoricoLecturas();
            TbHistoricoLecturas tbHistoricoLecturasCriticado = administrarPadronLecturasDAOLocal
                    .buscarHistoricoLecturas(session, numHistoricoLectura);
            if (tbHistoricoLecturasCriticado == null) {
                throw new ExceptionAdministrarPadronLecturas(ErrorLevantaCritica.NO_EXISTE_HISTORICO);
            }
//            if (nuevaLectura < tbHistoricoLecturasTmp.getLecturaDiametroMayor() && idImpedimento == null) {
//                throw new ExceptionAdministrarPadronLecturas(ErrorLevantaCritica.DIFERENCIA_NEGATIVA);
//            }

//            Long numInscripcion = tbHistoricoLecturasTmp.getTbSuministro().getNumInscripcion();
//            TbPeriodoPK tbPeriodoPK = tbHistoricoLecturasTmp.getTbPeriodo().getTbPeriodoPK();
//            TbHistoricoLecturas tbHistoricoLecturas = buscarLecturaSuministroPeriodoParaLevantar(session, numInscripcion, tbPeriodoPK);
            if (fechaNuevaLectura.after(Calendar.getInstance().getTime())) {
                throw new ExceptionAdministrarPadronLecturas(ErrorLevantaCritica.FECHA_SUPERIOR);
            }

            session.clear();
            creandoHistoricoLecturasAPartirLecturaCriticada(tbHistoricoLecturasCriticado,
                    tbHistoricoLecturasLevantarCritica);
//            tbHistoricoLecturasTmp.setLecturaDiametroMayor(nuevaLectura);
            tbHistoricoLecturasLevantarCritica.setFechaSupervisionCritica(fechaNuevaLectura);
            tbHistoricoLecturasLevantarCritica.setLecturaSupervisionCritica(nuevaLectura);
            tbHistoricoLecturasLevantarCritica.setIdUsuarioCorreccionLectura(this.servicioUsuario.getDniUsuario());
            tbHistoricoLecturasLevantarCritica
                    .setIdTipoLevantamientoCriticaT(Parametro.idTipoLevantamientoCritica_INDIVIDUAL.getVal());
            if (idImpedimento != null && idImpedimento != Parametro.idTipoImpedimento_SIN_IMPEDIMENTO.getInt()) {
                if (idImpedimento == Parametro.idTipoLectura_MEDIDOR_INVERTIDO.getInt()) {
                    tbHistoricoLecturasLevantarCritica
                            .setIdTipoLecturaT(Parametro.idTipoLectura_MEDIDOR_INVERTIDO.getVal());
                    tbHistoricoLecturasLevantarCritica
                            .setIdTipoImpedimentoT(Parametro.idTipoImpedimento_SIN_IMPEDIMENTO.getVal());
                } else {
                    tbHistoricoLecturasLevantarCritica.setIdTipoImpedimentoT(idImpedimento.toString());
                    tbHistoricoLecturasLevantarCritica.setIdTipoLecturaT(Parametro.idTipoLectura_SIN_LECTURA.getVal());
                }
            } else if (idImpedimento == null) {
                tbHistoricoLecturasLevantarCritica
                        .setIdTipoImpedimentoT(Parametro.idTipoImpedimento_SIN_IMPEDIMENTO.getVal());
                tbHistoricoLecturasLevantarCritica.setIdTipoLecturaT(Parametro.idTipoLectura_MEDICION_NORMAL.getVal());
            }

            if (idObservacion != null) {
                tbHistoricoLecturasLevantarCritica.setIdTipoObservacionT(idObservacion.toString());
            } else {
                tbHistoricoLecturasLevantarCritica
                        .setIdTipoObservacionT(Parametro.idTipoObservacion_SIN_OBSERVACION.getVal());
            }
            levantarCriticaLecturaNeo(session, tbHistoricoLecturasLevantarCritica, tbHistoricoLecturasCriticado, null);
        } finally {
            Sesion.cerrarSession(session);
        }
    }

    private void creandoHistoricoLecturasAPartirLecturaCriticada(TbHistoricoLecturas tbHistoricoLecturasCriticado,
            TbHistoricoLecturas tbHistoricoLecturasLevantarCritica) {
        if (tbHistoricoLecturasCriticado != null) {
            if (tbHistoricoLecturasLevantarCritica != null) {
                tbHistoricoLecturasLevantarCritica.setFechaLectura(tbHistoricoLecturasCriticado.getFechaLectura());
                tbHistoricoLecturasLevantarCritica.setEstadoLectura(tbHistoricoLecturasCriticado.getEstadoLectura());
                tbHistoricoLecturasLevantarCritica
                        .setFlagAplicaGradualidad(tbHistoricoLecturasCriticado.getFlagAplicaGradualidad());
                tbHistoricoLecturasLevantarCritica
                        .setIdLecturaTipoCriticaT(tbHistoricoLecturasCriticado.getIdLecturaTipoCriticaT());
                tbHistoricoLecturasLevantarCritica.setIdMedidor(tbHistoricoLecturasCriticado.getIdMedidor());
                tbHistoricoLecturasLevantarCritica
                        .setIdOrigenLectura(tbHistoricoLecturasCriticado.getIdOrigenLectura());
                tbHistoricoLecturasLevantarCritica
                        .setIdTipoImpedimentoT(tbHistoricoLecturasCriticado.getIdTipoImpedimentoT());
                tbHistoricoLecturasLevantarCritica.setIdTipoLecturaT(tbHistoricoLecturasCriticado.getIdTipoLecturaT());
                tbHistoricoLecturasLevantarCritica
                        .setIdTipoObservacionT(tbHistoricoLecturasCriticado.getIdTipoObservacionT());
                tbHistoricoLecturasLevantarCritica
                        .setLecturaDiametroMayor(tbHistoricoLecturasCriticado.getLecturaDiametroMayor());
                tbHistoricoLecturasLevantarCritica
                        .setLecturaDiametroMenor(tbHistoricoLecturasCriticado.getLecturaDiametroMenor());
                tbHistoricoLecturasLevantarCritica
                        .setLecturaFacturable(tbHistoricoLecturasCriticado.getLecturaFacturable());
                tbHistoricoLecturasLevantarCritica
                        .setLecturaFlagCriticada(tbHistoricoLecturasCriticado.getLecturaFlagCriticada());
                tbHistoricoLecturasLevantarCritica
                        .setLecturaFlagFinal(tbHistoricoLecturasCriticado.getLecturaFlagFinal());
                tbHistoricoLecturasLevantarCritica.setTbPeriodo(tbHistoricoLecturasCriticado.getTbPeriodo());
                tbHistoricoLecturasLevantarCritica.setTbSuministro(tbHistoricoLecturasCriticado.getTbSuministro());
            }
        }
    }

    private synchronized boolean levantarCriticaLecturaNeo(Session session,
            TbHistoricoLecturas tbHistoricoLecturasLevantarCritica, TbHistoricoLecturas tbHistoricoLecturasCriticado,
            List<String> listaUrls) throws ExceptionAdministrarPadronLecturas, HibernateException {
//        TbSuministro tbSuministro = tbHistoricoLecturas.getTbSuministro();
        TbRutaAvanceMedicion tbRutaAvanceMedicion = null;
        boolean b = false;
        Long numInscripcion = tbHistoricoLecturasLevantarCritica.getTbSuministro().getNumInscripcion();
        String sql = "";
        Object resultado = null;
        tbHistoricoLecturasCriticado.setLecturaFacturable(Boolean.FALSE);
        session.merge(tbHistoricoLecturasCriticado);
        session.flush();
        int periodo_anio = tbHistoricoLecturasLevantarCritica.getTbPeriodo().getTbPeriodoPK().getIdPeriodoAnio();
        int periodo_mes = tbHistoricoLecturasLevantarCritica.getTbPeriodo().getTbPeriodoPK().getIdPeriodoMes();
        int periodo_anio_ant = -1;
        int periodo_mes_ant = -1;
        if (periodo_mes == 1) {
            periodo_anio_ant = periodo_anio - 1;
            periodo_mes_ant = 12;
        } else {
            periodo_anio_ant = periodo_anio;
            periodo_mes_ant = periodo_mes - 1;
        }
        sql = "select num_historico_lectura from tb_historico_lecturas where num_inscripcion  =" + numInscripcion
                + " and  id_periodo_anio=" + periodo_anio_ant + " and  id_periodo_mes=" + periodo_mes_ant
                + "  and id_origen_lectura=10 and lectura_flag_final and lectura_facturable order by num_historico_lectura desc limit 1";
        resultado = session.createNativeQuery(sql, Object.class).uniqueResultOptional().orElse(null);

        if (resultado != null) {
            String codLectura = tbHistoricoLecturasLevantarCritica.getIdTipoLecturaT();
            String codigoImpedimentoLecturaNueva = tbHistoricoLecturasLevantarCritica.getIdTipoImpedimentoT();
            if (codLectura.compareTo(Parametro.idTipoLectura_MEDIDOR_INVERTIDO.getVal()) == 0) {
                tbHistoricoLecturasLevantarCritica
                        .setLecturaDiametroMayor(tbHistoricoLecturasLevantarCritica.getLecturaSupervisionCritica());
            } else if (codigoImpedimentoLecturaNueva == null || codigoImpedimentoLecturaNueva
                    .compareTo(Parametro.idTipoImpedimento_SIN_IMPEDIMENTO.getVal()) == 0) {
                Long num_historico_lectura_ant = Long.parseLong(resultado.toString());
                TbHistoricoLecturas historicoLecturas_Anterior = (TbHistoricoLecturas) session
                        .get(TbHistoricoLecturas.class, num_historico_lectura_ant);
                int lecturaAnterior = historicoLecturas_Anterior.getLecturaDiametroMayor();
                int lecturaCriticada = tbHistoricoLecturasCriticado.getLecturaDiametroMayor();
                int lecturaNueva = tbHistoricoLecturasLevantarCritica.getLecturaSupervisionCritica();
                Parametro ParametroTipoCritica = Parametro
                        .getTipoLecturaCritica(tbHistoricoLecturasCriticado.getIdLecturaTipoCriticaT());
                Boolean isLecturaAtipica = Boolean.FALSE;
                Calendar fechaLecturaAnterior = new GregorianCalendar();
                Calendar fechaNuevaLectura = new GregorianCalendar();
                fechaLecturaAnterior.setTime(historicoLecturas_Anterior.getFechaLectura());
                fechaNuevaLectura.setTime(tbHistoricoLecturasLevantarCritica.getFechaSupervisionCritica());
                if (ParametroTipoCritica != null) {
                    switch (ParametroTipoCritica) {
                    case IdTipoLecturaCriticaT_ATIPICA:
                    case IdTipoLecturaCriticaT_SEGUNDA_ATIPICA:
                        isLecturaAtipica = Boolean.TRUE;
                        break;
                    }

                }
                int numDias = Fecha.numeroDeDiasCalendarioEntreFechas(fechaLecturaAnterior, fechaNuevaLectura);
                if (numDias < 0) {
                    throw new ExceptionAdministrarPadronLecturas(
                            "FECHA DE NUEVA LECTURA NO PUEDE SER MENOR A FECHA DE LECTURA ANTERIOR");
                } else if (numDias == 0) {
                    throw new ExceptionAdministrarPadronLecturas(
                            "FECHA DE NUEVA LECTURA NO PUEDE SER IGUAL A FECHA DE LECTURA ANTERIOR");
                }
                int lecturaEstimada = -1;
                int consumoestimado = -1;
                double numDiasLecturaNormal = 30.0;
                int RangoMaximoDiasTomaLecturas = Parametro.idDiaLecturaMedidor_MAXIMO.getInt();
                int RangoMinimoDiasTomaLecturas = Parametro.idDiaLecturaMedidor_MINIMO.getInt();
                boolean lecturaEstaRangoDiasValidos = Boolean.FALSE;
                if (numDias >= RangoMinimoDiasTomaLecturas && numDias <= RangoMaximoDiasTomaLecturas) {
//                    tbHistoricoLecturasLevantarCritica.setFechaLectura(tbHistoricoLecturasLevantarCritica.getFechaSupervisionCritica());
                    lecturaEstaRangoDiasValidos = Boolean.TRUE;
                }
                if (lecturaNueva < lecturaCriticada) {
                    if (lecturaNueva >= lecturaAnterior) {
                        consumoestimado = (int) Math
                                .rint(((lecturaNueva - lecturaAnterior) / (double) numDias) * numDiasLecturaNormal);
                        lecturaEstimada = lecturaAnterior + consumoestimado;
                        tbHistoricoLecturasLevantarCritica.setLecturaDiametroMayor(lecturaEstimada);
                    } else {
                        tbHistoricoLecturasLevantarCritica.setLecturaDiametroMayor(
                                tbHistoricoLecturasLevantarCritica.getLecturaSupervisionCritica());
                    }
                } else if (lecturaNueva > lecturaCriticada) {
                    if (isLecturaAtipica) {
                        tbHistoricoLecturasLevantarCritica.setLecturaDiametroMayor(lecturaCriticada);
                    } else {
                        if ((lecturaNueva >= lecturaAnterior) && (lecturaAnterior > lecturaCriticada)) {
                            if (!lecturaEstaRangoDiasValidos) {
                                consumoestimado = (int) Math.rint(
                                        ((lecturaNueva - lecturaAnterior) / (double) numDias) * numDiasLecturaNormal);
                                lecturaEstimada = lecturaAnterior + consumoestimado;
                                tbHistoricoLecturasLevantarCritica.setLecturaDiametroMayor(lecturaEstimada);
                            } else {
                                tbHistoricoLecturasLevantarCritica.setLecturaDiametroMayor(
                                        tbHistoricoLecturasLevantarCritica.getLecturaSupervisionCritica());
                            }
                        } else {
                            tbHistoricoLecturasLevantarCritica.setLecturaDiametroMayor(
                                    tbHistoricoLecturasLevantarCritica.getLecturaSupervisionCritica());
                        }
                    }
                }
            } else {// TIENE IMPEDIMENTO
                tbHistoricoLecturasLevantarCritica.setLecturaDiametroMayor(0);
                tbHistoricoLecturasLevantarCritica.setLecturaDiametroMenor(0);
            }
        } else { // NO HAY LECTURA ANTERIOR POR PADRÓN DE LECTURAS
            if (tbHistoricoLecturasLevantarCritica.getLecturaSupervisionCritica() != null) {
                tbHistoricoLecturasLevantarCritica
                        .setLecturaDiametroMayor(tbHistoricoLecturasLevantarCritica.getLecturaSupervisionCritica());
            }
        }

        tbRutaAvanceMedicion = administrarPadronLecturasDAOLocal.buscarRutaAvanceMedicionByNumInscripcion(session,
                numInscripcion);

        if (tbRutaAvanceMedicion == null) {
            throw new ExceptionAdministrarPadronLecturas(
                    ExceptionAdministrarPadronLecturas.ErrorLevantaCritica.NO_RUTA_MED_SUM);
        }
        if (tbRutaAvanceMedicion.getNroSuministrosCriticados() > 0) {
            tbRutaAvanceMedicion.setNroSuministrosCriticados(tbRutaAvanceMedicion.getNroSuministrosCriticados() - 1);
        }
        if (tbHistoricoLecturasLevantarCritica.getIdLecturaTipoCriticaT() != null && tbHistoricoLecturasLevantarCritica
                .getIdLecturaTipoCriticaT().equals(Parametro.IdTipoLecturaCriticaT_ATIPICA.getVal())) { // "1")) {
            if (tbRutaAvanceMedicion.getNroSuministrosAtipicas() > 0) {
                tbRutaAvanceMedicion.setNroSuministrosAtipicas(tbRutaAvanceMedicion.getNroSuministrosAtipicas() - 1);
            }
        }
        if (tbRutaAvanceMedicion.getNroSuministrosAprobados() < tbRutaAvanceMedicion.getNroSuministrosRegistrados()) {
            tbRutaAvanceMedicion.setNroSuministrosAprobados(tbRutaAvanceMedicion.getNroSuministrosAprobados() + 1);
        }
        tbHistoricoLecturasLevantarCritica.setLecturaFlagFinal(Boolean.TRUE);
        tbHistoricoLecturasLevantarCritica.setLecturaFlagCriticada(Boolean.FALSE);
        tbHistoricoLecturasLevantarCritica.setLecturaFacturable(Boolean.TRUE);
        b = administrarPadronLecturasDAOLocal.levantarLecturaIndividual(session, tbHistoricoLecturasLevantarCritica,
                tbRutaAvanceMedicion, listaUrls);
        return b;
    }

    private synchronized boolean corregirLecturaSincronizado(Session session, TbHistoricoLecturas tbHistoricoLecturas)
            throws ExceptionAdministrarPadronLecturas, HibernateException {
        boolean b = false;
        Long numInscripcion = tbHistoricoLecturas.getTbSuministro().getNumInscripcion();
        String sql = "";
        Object resultado = null;
        int periodo_anio = tbHistoricoLecturas.getTbPeriodo().getTbPeriodoPK().getIdPeriodoAnio();
        int periodo_mes = tbHistoricoLecturas.getTbPeriodo().getTbPeriodoPK().getIdPeriodoMes();
        int periodo_anio_ant = -1;
        int periodo_mes_ant = -1;
        if (periodo_mes == 1) {
            periodo_anio_ant = periodo_anio - 1;
            periodo_mes_ant = 12;
        } else {
            periodo_anio_ant = periodo_anio;
            periodo_mes_ant = periodo_mes - 1;
        }
        sql = "select num_historico_lectura from tb_historico_lecturas where num_inscripcion  =" + numInscripcion
                + " and  id_periodo_anio=" + periodo_anio_ant + " and  id_periodo_mes=" + periodo_mes_ant
                + "  and id_origen_lectura=10 and lectura_flag_final and lectura_facturable order by num_historico_lectura desc limit 1";
        resultado = session.createNativeQuery(sql, Object.class).uniqueResultOptional().orElse(null);

        if (resultado != null) {
            String codLectura = tbHistoricoLecturas.getIdTipoLecturaT();
            String codigoImpedimentoLecturaNueva = tbHistoricoLecturas.getIdTipoImpedimentoT();
            if (codLectura.compareTo(Parametro.idTipoLectura_MEDIDOR_INVERTIDO.getVal()) == 0) {
                tbHistoricoLecturas.setLecturaDiametroMayor(tbHistoricoLecturas.getLecturaSupervisionCritica());
            } else if (codigoImpedimentoLecturaNueva == null || codigoImpedimentoLecturaNueva
                    .compareTo(Parametro.idTipoImpedimento_SIN_IMPEDIMENTO.getVal()) == 0) {
                Long num_historico_lectura_criticada_ant = Long.parseLong(resultado.toString());
                TbHistoricoLecturas historicoLecturas_Anterior = (TbHistoricoLecturas) session
                        .get(TbHistoricoLecturas.class, num_historico_lectura_criticada_ant);
                int lecturaAnterior = historicoLecturas_Anterior.getLecturaDiametroMayor();
                int lecturaAModificar = tbHistoricoLecturas.getLecturaDiametroMayor();
                int lecturaNueva = tbHistoricoLecturas.getLecturaSupervisionCritica();
                Calendar fechaLecturaAnterior = new GregorianCalendar();
                Calendar fechaNuevaLectura = new GregorianCalendar();
                fechaLecturaAnterior.setTime(historicoLecturas_Anterior.getFechaLectura());
                fechaNuevaLectura.setTime(tbHistoricoLecturas.getFechaSupervisionCritica());
                int numDias = Fecha.numeroDeDiasCalendarioEntreFechas(fechaLecturaAnterior, fechaNuevaLectura);
                if (numDias < 0) {
                    throw new ExceptionAdministrarPadronLecturas(
                            "FECHA DE NUEVA LECTURA NO PUEDE SER MENOR A FECHA DE LECTURA ANTERIOR");
                } else if (numDias == 0) {
                    throw new ExceptionAdministrarPadronLecturas(
                            "FECHA DE NUEVA LECTURA NO PUEDE SER IGUAL A FECHA DE LECTURA ANTERIOR");
                }
                int lecturaEstimada = -1;
                int consumoestimado = -1;
                double numDiasLecturaNormal = 30.0;
                int RangoMaximoDiasTomaLecturas = Parametro.idDiaLecturaMedidor_MAXIMO.getInt();
                int RangoMinimoDiasTomaLecturas = Parametro.idDiaLecturaMedidor_MINIMO.getInt();
                boolean lecturaEstaRangoDiasValidos = Boolean.FALSE;
                if (numDias >= RangoMinimoDiasTomaLecturas && numDias <= RangoMaximoDiasTomaLecturas) {
                    tbHistoricoLecturas.setFechaLectura(tbHistoricoLecturas.getFechaSupervisionCritica());
                    lecturaEstaRangoDiasValidos = Boolean.TRUE;
                }
                if (lecturaNueva < lecturaAModificar) {
                    if (lecturaNueva >= lecturaAnterior) {
                        if (!lecturaEstaRangoDiasValidos) {
                            consumoestimado = (int) Math
                                    .rint(((lecturaNueva - lecturaAnterior) / (double) numDias) * numDiasLecturaNormal);
                            lecturaEstimada = lecturaAnterior + consumoestimado;
                            tbHistoricoLecturas.setLecturaDiametroMayor(lecturaEstimada);
                        } else {
                            tbHistoricoLecturas
                                    .setLecturaDiametroMayor(tbHistoricoLecturas.getLecturaSupervisionCritica());
                        }
                    } else {
                        tbHistoricoLecturas.setLecturaDiametroMayor(tbHistoricoLecturas.getLecturaSupervisionCritica());
                    }
                } else if (lecturaNueva > lecturaAModificar) {
                    if ((lecturaNueva >= lecturaAnterior) && (lecturaAnterior > lecturaAModificar)) {
                        if (!lecturaEstaRangoDiasValidos) {
                            consumoestimado = (int) Math
                                    .rint(((lecturaNueva - lecturaAnterior) / (double) numDias) * numDiasLecturaNormal);
                            lecturaEstimada = lecturaAnterior + consumoestimado;
                            tbHistoricoLecturas.setLecturaDiametroMayor(lecturaEstimada);
                        } else {
                            tbHistoricoLecturas
                                    .setLecturaDiametroMayor(tbHistoricoLecturas.getLecturaSupervisionCritica());
                        }
                    } else {
                        tbHistoricoLecturas.setLecturaDiametroMayor(tbHistoricoLecturas.getLecturaSupervisionCritica());
                    }
                }
            } else {// TIENE IMPEDIMENTO
                tbHistoricoLecturas.setLecturaDiametroMayor(0);
                tbHistoricoLecturas.setLecturaDiametroMenor(0);
            }
        } else { // NO HAY LECTURA ANTERIOR POR PADRÓN DE LECTURAS
            if (tbHistoricoLecturas.getLecturaSupervisionCritica() != null) {
                tbHistoricoLecturas.setLecturaDiametroMayor(tbHistoricoLecturas.getLecturaSupervisionCritica());
            }
        }

        tbHistoricoLecturas.setLecturaFlagFinal(Boolean.TRUE);
        tbHistoricoLecturas.setLecturaFlagCriticada(Boolean.FALSE);
        tbHistoricoLecturas.setLecturaFacturable(Boolean.TRUE);
        b = administrarPadronLecturasDAOLocal.corregirLecturaIndividual(session, tbHistoricoLecturas);
        return b;
    }

    @Override
    public TO_HistoricoLecturas buscarLecturaSuministroPeriodoParaCorregirTO(Long numInscripcion,
            TbPeriodoPK tbPeriodoPK) throws ExceptionPeriodo, ExceptionAdministrarPadronLecturas, Exception {
        TbHistoricoLecturas tbHistoricoLecturas = null;
        TO_HistoricoLecturas historicoLecturas = null;
        tbHistoricoLecturas = obtenerTbHistoricoLecturasSuministroPeriodoParaCorregir(numInscripcion, tbPeriodoPK);

        if (tbHistoricoLecturas != null) {
            historicoLecturas = parseTbHistoricoLecturasATo(tbHistoricoLecturas, numInscripcion, tbPeriodoPK);
        }
        return historicoLecturas;
    }

    @Override
    public TO_HistoricoLecturas buscarLecturaSuministroPeriodoParaLevantarTO(Long numInscripcion,
            TbPeriodoPK tbPeriodoPK) throws ExceptionPeriodo, ExceptionAdministrarPadronLecturas, Exception {
        TbHistoricoLecturas tbHistoricoLecturas = null;
        TO_HistoricoLecturas historicoLecturas = null;
        tbHistoricoLecturas = obtenerTbHistoricoLecturasSuministroPeriodoParaLevantar(numInscripcion, tbPeriodoPK);

        if (tbHistoricoLecturas != null) {
            historicoLecturas = parseTbHistoricoLecturasATo(tbHistoricoLecturas, numInscripcion, tbPeriodoPK);
        }
        return historicoLecturas;
    }

    private TbHistoricoLecturas obtenerTbHistoricoLecturasSuministroPeriodoParaLevantarCriticasMasivo(Session session,
            Long numHistoricoLectura) throws ExceptionAdministrarPadronLecturas {
        TbHistoricoLecturas tbHistoricoLecturas = null;
        // tbHistoricoLecturas = buscarLecturaSuministroPeriodoParaLevantar(session,
        // numInscripcion, tbPeriodoPK);
        tbHistoricoLecturas = (TbHistoricoLecturas) session.get(TbHistoricoLecturas.class, numHistoricoLectura);
        return tbHistoricoLecturas;
    }

    private TbHistoricoLecturas obtenerTbHistoricoLecturasSuministroPeriodoParaLevantar(Long numInscripcion,
            TbPeriodoPK tbPeriodoPK) throws ExceptionAdministrarPadronLecturas, Exception {
        TbHistoricoLecturas tbHistoricoLecturas = null;
        Session session = null;
        try {
            session = Sesion.getSesionComercial();
            tbHistoricoLecturas = buscarLecturaSuministroPeriodoParaLevantar(session, numInscripcion, tbPeriodoPK);
        } finally {
            Sesion.cerrarSession(session);
        }

        return tbHistoricoLecturas;
    }

    private TbHistoricoLecturas obtenerTbHistoricoLecturasSuministroPeriodoParaCorregir(Long numInscripcion,
            TbPeriodoPK tbPeriodoPK) throws ExceptionAdministrarPadronLecturas, Exception {
        TbHistoricoLecturas tbHistoricoLecturas = null;
        Session session = null;
        try {
            session = Sesion.getSesionComercial();
            tbHistoricoLecturas = buscarLecturaSuministroPeriodoParaCorregir(session, numInscripcion, tbPeriodoPK);
        } finally {
            Sesion.cerrarSession(session);
        }

        return tbHistoricoLecturas;
    }

    private TbHistoricoLecturas buscarLecturaSuministroPeriodoParaCorregir(Session session, Long numInscripcion,
            TbPeriodoPK tbPeriodoPK) throws ExceptionAdministrarPadronLecturas {
        List<TbHistoricoLecturas> list = null;
        TbHistoricoLecturas tbHistoricoLecturas = null;
        Suministro suministro = administrarSuministroDAOLocal.buscarSuministroL(session, numInscripcion);
        if (suministro == null) {
            throw new ExceptionAdministrarPadronLecturas(
                    ExceptionAdministrarPadronLecturas.ErrorLevantaCritica.SUMINISTRO_NO_ENCONTRADO);
        }
        list = administrarPadronLecturasDAOLocal.buscarLecturaSuministroPeriodo(session, numInscripcion, tbPeriodoPK);
        if (list.isEmpty()) {
            throw new ExceptionAdministrarPadronLecturas("NO EXISTEN LECTURAS ASOCIADAS AL SUMINISTRO " + numInscripcion
                    + " EN EL PERIODO " + tbPeriodoPK.getIdPeriodoMes() + "-" + tbPeriodoPK.getIdPeriodoAnio());
        }

        tbHistoricoLecturas = list.get(0);

        if (tbHistoricoLecturas == null) {
            throw new NullPointerException("REGISTRO DE LECTURA NO ENCONTRADO");
        }

        if (tbHistoricoLecturas.getEstadoLectura() == Parametro.idEstadoLecturaT_PENDIENTE.getInt()) {
            throw new ExceptionAdministrarPadronLecturas(
                    ExceptionAdministrarPadronLecturas.ErrorCorregirLectura.ESTADO_LECTURA_PENDIENTE);
        }

        if (tbHistoricoLecturas.getLecturaFlagCriticada()) {
            throw new ExceptionAdministrarPadronLecturas(ErrorCorregirLectura.LECTURA_CRITICADA);
        }

        return tbHistoricoLecturas;
    }

    private void verificarLevantaronCritica(Session session, Long numInscripcion, TbPeriodoPK tbPeriodoPK)
            throws ExceptionAdministrarPadronLecturas {
        List<TbHistoricoLecturas> list = null;
        TbHistoricoLecturas tbHistoricoLecturasTempo = null;
        list = administrarPadronLecturasDAOLocal.buscarLecturaSuministroPeriodo(session, numInscripcion, tbPeriodoPK);
        if (list.isEmpty()) {
            throw new ExceptionAdministrarPadronLecturas("NO EXISTEN LECTURAS ASOCIADAS AL SUMINISTRO " + numInscripcion
                    + " EN EL PERIODO " + tbPeriodoPK.getIdPeriodoMes() + "-" + tbPeriodoPK.getIdPeriodoAnio());
        }

        tbHistoricoLecturasTempo = list.get(0);
        if (tbHistoricoLecturasTempo == null) {
            throw new NullPointerException("REGISTRO DE LECTURA NO ENCONTRADO");
        }
        if (list.size() == 1) {
            if (tbHistoricoLecturasTempo.getLecturaFlagFinal()) {
                throw new ExceptionAdministrarPadronLecturas(
                        ExceptionAdministrarPadronLecturas.ErrorLevantaCritica.LECTURA_FINAL);
            }
        } else if (list.size() > 1) {
            if (tbHistoricoLecturasTempo.getLecturaFlagFinal()) {
                throw new ExceptionAdministrarPadronLecturas(
                        ExceptionAdministrarPadronLecturas.ErrorLevantaCritica.CRITICA_LEVANTADA);
            }
        }
        if (!tbHistoricoLecturasTempo.getLecturaFlagCriticada()) {
            throw new ExceptionAdministrarPadronLecturas(ErrorLevantaCritica.LECTURA_NO_CRITICADA);
        }
    }

    private TbHistoricoLecturas buscarLecturaSuministroPeriodoParaLevantar(Session session, Long numInscripcion,
            TbPeriodoPK tbPeriodoPK) throws ExceptionAdministrarPadronLecturas {
        List<TbHistoricoLecturas> list = null;
        TbHistoricoLecturas tbHistoricoLecturas = null;
        Suministro suministro = administrarSuministroDAOLocal.buscarSuministroL(session, numInscripcion);
        if (suministro == null) {
            throw new ExceptionAdministrarPadronLecturas(
                    ExceptionAdministrarPadronLecturas.ErrorLevantaCritica.SUMINISTRO_NO_ENCONTRADO);
        }
        list = administrarPadronLecturasDAOLocal.buscarLecturaSuministroPeriodo(session, numInscripcion, tbPeriodoPK);
        if (list.isEmpty()) {
            throw new ExceptionAdministrarPadronLecturas("NO EXISTEN LECTURAS ASOCIADAS AL SUMINISTRO " + numInscripcion
                    + " EN EL PERIODO " + tbPeriodoPK.getIdPeriodoMes() + "-" + tbPeriodoPK.getIdPeriodoAnio());
        }

        tbHistoricoLecturas = list.get(0);
        verlog.debug(">>>>>XXXX>>>>" + tbHistoricoLecturas.getNumHistoricoLectura());
        if (tbHistoricoLecturas == null) {
            throw new NullPointerException("REGISTRO DE LECTURA NO ENCONTRADO");
        }
        if (list.size() == 1) {
            if (tbHistoricoLecturas.getLecturaFlagFinal()) {
                throw new ExceptionAdministrarPadronLecturas(
                        ExceptionAdministrarPadronLecturas.ErrorLevantaCritica.LECTURA_FINAL);
            }
        } else if (list.size() > 1) {
            if (tbHistoricoLecturas.getLecturaFlagFinal()) {
                throw new ExceptionAdministrarPadronLecturas(
                        ExceptionAdministrarPadronLecturas.ErrorLevantaCritica.CRITICA_LEVANTADA);
            }
        }
//        else {
//            //NO PODRIA SER POR QUE A LO MUCHO DEBE EXISTIR UN SOLO LEVANTAMIENTO CRITICA... O SI ?
//        }
        if (!tbHistoricoLecturas.getLecturaFlagCriticada()) {
            throw new ExceptionAdministrarPadronLecturas(ErrorLevantaCritica.LECTURA_NO_CRITICADA);
        }

        return tbHistoricoLecturas;
    }

    private TO_HistoricoLecturas parseTbHistoricoLecturasATo(TbHistoricoLecturas tbHistoricoLecturas,
            Long numInscripcion, TbPeriodoPK tbPeriodoPK) {
        TO_HistoricoLecturas historicoLecturas = new TO_HistoricoLecturas();
        Date fechaLectura = tbHistoricoLecturas.getFechaLectura();
        String periodo = tbPeriodoPK.getIdPeriodoMes() + "-" + tbPeriodoPK.getIdPeriodoAnio();

        historicoLecturas.setFechaLectura(fechaLectura == null ? "" : fechaLectura.toString());
        historicoLecturas.setFlagAplicaGradualidad(tbHistoricoLecturas.getFlagAplicaGradualidad());
        historicoLecturas.setIdMedidor(tbHistoricoLecturas.getIdMedidor());
        historicoLecturas.setLectura(tbHistoricoLecturas.getLecturaDiametroMayor());
        historicoLecturas.setLecturaFlagCriticada(tbHistoricoLecturas.getLecturaFlagCriticada());
        historicoLecturas.setLecturaFlagFinal(tbHistoricoLecturas.getLecturaFlagFinal());
        historicoLecturas.setLecturaLevantamientoCritica(tbHistoricoLecturas.getLecturaLevantamientoCritica());
        historicoLecturas.setNumHistoricoLectura(tbHistoricoLecturas.getNumHistoricoLectura());
        historicoLecturas.setNumInscripcion(numInscripcion);
        historicoLecturas.setPeriodo(periodo);
        Parametro tipoLecturaCritica = Parametro.getTipoLecturaCritica(tbHistoricoLecturas.getIdLecturaTipoCriticaT());
        historicoLecturas.setLecturaTipoCriticaT(tbHistoricoLecturas.getIdLecturaTipoCriticaT()
                + (tipoLecturaCritica == null ? "" : " - " + tipoLecturaCritica.getDescripcion()));
        Parametro tipoObservacionLectura = Parametro
                .getTipoObservacionLecturaCritica(tbHistoricoLecturas.getIdTipoObservacionT());

        historicoLecturas.setTipoObservacion(tbHistoricoLecturas.getIdTipoObservacionT()
                + (tipoObservacionLectura == null ? "" : " - " + tipoObservacionLectura.getDescripcion()));

        return historicoLecturas;
    }

    @Override
    public List<TbRutaLectura> buscaRutasLecturaRutaIniRutaFinal(Integer idProvincia, Integer idDistrito,
            Integer idCorrRutaIni, Integer idCorrRutaFin) throws Exception {
        Session s = null;
        List<TbRutaLectura> lista = null;
        try {
            s = Sesion.getSesionComercial();
            lista = administrarPadronLecturasDAOLocal.buscaRutasLecturaRutaIniRutaFinal(s, idProvincia, idDistrito,
                    idCorrRutaIni, idCorrRutaFin);
        } finally {
            Sesion.cerrarSession(s);
        }
        return lista;
    }

    @Override
    public void cerrarRuta(TbRutaAvanceMedicion tbRutaAvanceMedicion) throws Exception {
        Session s = null;
        try {
            s = Sesion.getSesionComercial();
            administrarPadronLecturasDAOLocal.cerrarRuta(s, tbRutaAvanceMedicion);
        } finally {
            Sesion.cerrarSession(s);
        }
    }

    @Override
    public TbRutaAvanceMedicion buscarTbRutaAvanceMedicion(Session s, TbRutaAvanceMedicionPK tbRutaAvanceMedicionPK)
            throws Exception {

        TbRutaAvanceMedicion avanceMedicion = null;
        avanceMedicion = administrarPadronLecturasDAOLocal.buscarTbRutaAvanceMedicion(s, tbRutaAvanceMedicionPK);
        return avanceMedicion;
    }

    @Override
    public List<TbRutaAvanceMedicion> buscarTbRutasAvanceMedicion(TbRutaAvanceMedicionPK tbRutaAvanceMedicionPK)
            throws Exception {
        List<TbRutaAvanceMedicion> lista = null;
        Session s = null;
        try {
            s = Sesion.getSesionComercial();
            lista = administrarPadronLecturasDAOLocal.buscarTbRutasAvanceMedicion(s, tbRutaAvanceMedicionPK);

        } finally {
            Sesion.cerrarSession(s);
        }
        return lista;
    }

    @Override
    public List<TbRutaAvanceMedicion> buscarTbRutasAvanceMedicion(int idProvincia, int idDistrito, int idCiclo,
            TbPeriodoPK tbPeriodoPK) throws Exception {
        Session s = null;
        TbRutaAvanceMedicionPK tbRutaAvanceMedicionPK = null;
        List<TbRutaAvanceMedicion> lista = null;
        try {
            s = Sesion.getSesionComercial();
            tbRutaAvanceMedicionPK = new TbRutaAvanceMedicionPK();
            tbRutaAvanceMedicionPK.setIdCiclo(idCiclo);
            tbRutaAvanceMedicionPK.setIdDistritoCiclo(idDistrito);
            tbRutaAvanceMedicionPK.setIdPeriodoAnio(tbPeriodoPK.getIdPeriodoAnio());
            tbRutaAvanceMedicionPK.setIdPeriodoMes(tbPeriodoPK.getIdPeriodoMes());
            tbRutaAvanceMedicionPK.setIdProvinciaCiclo(idProvincia);
            lista = administrarPadronLecturasDAOLocal.buscarTbRutasAvanceMedicion(s, tbRutaAvanceMedicionPK);
        } finally {
            Sesion.cerrarSession(s);
        }
        return lista;
    }

    @Override
    public void cerrarCicloAvanceMedicion(TbCicloMedicionPK tbCicloMedicionPK) throws Exception {
        Session s = null;
        try {
            s = Sesion.getSesionComercial();
            administrarPadronLecturasDAOLocal.cerrarCicloAvanceMedicion(s, tbCicloMedicionPK);
        } finally {
            Sesion.cerrarSession(s);
        }
    }

    @Override
    public TbCicloMedicion buscarTbCicloMedicion(int periodoAnio, int periodoMes, int idProvincia, int idDistrito,
            int idCiclo) throws Exception {
        TbCicloMedicion tbCicloMedicion = null;
        Session s = null;
        try {
            s = Sesion.getSesionComercial();
            tbCicloMedicion = administrarPadronLecturasDAOLocal.buscarTbCicloMedicion(s, periodoAnio, periodoMes,
                    idProvincia, idDistrito, idCiclo);
        } finally {
            Sesion.cerrarSession(s);
        }
        return tbCicloMedicion;
    }

    @Override
    public void actualizarTbCicloMedicion(TbCicloMedicion cicloMedicion) throws Exception {
        Session s = null;
        try {
            s = Sesion.getSesionComercial();
            s.merge(cicloMedicion);
            s.flush();
        } finally {
            Sesion.cerrarSession(s);
        }

    }

    @Override
    public boolean hayCicloMedicionActual(int periodoAnio, int periodoMes, int idProvincia, int idDistrito, int idCiclo)
            throws Exception {
        boolean flag = false;
        Session s = null;
        try {
            s = Sesion.getSesionComercial();
            TbCicloMedicion tbCicloMedicion = administrarPadronLecturasDAOLocal.buscarTbCicloMedicion(s, periodoAnio,
                    periodoMes, idProvincia, idDistrito, idCiclo);
            if (tbCicloMedicion != null) {
                flag = true;
            }
        } finally {
            Sesion.cerrarSession(s);
        }
        return flag;
    }

    @Override
    public TbPeriodo buscarPeriodo(TbPeriodoPK periodoPK) throws Exception {
        boolean flag = false;
        Session s = null;
        TbPeriodo periodo = null;
        try {
            s = Sesion.getSesionComercial();
            periodo = (TbPeriodo) s.get(TbPeriodo.class, periodoPK);

        } finally {
            Sesion.cerrarSession(s);
        }
        return periodo;
    }

    @Override
    public int buscarCantidadPadronLecturas(int idProvincia, int idDistrito, int periodoAnio, int periodoMes,
            int idSector, int numRuta, int id_ciclo) throws Exception {

        Session s = null;
        int a = 0;
        try {
            s = Sesion.getSesionComercial();
            a = administrarPadronLecturasDAOLocal.buscarCantidadPadronLecturas(s, idProvincia, idDistrito, periodoAnio,
                    periodoMes, idSector, numRuta, id_ciclo);
        } finally {
            Sesion.cerrarSession(s);
        }

        return a;
    }

    @Override
    public List<me_TableBeanBinding_EmitirPadronLecturas> emitirPadronLecturas(int id_provincia, int id_distrito,
            int anio, int mes, int id_sector, int id_ruta, int id_ciclo) throws Exception {
        List<me_TableBeanBinding_EmitirPadronLecturas> lista = null;
        Session s = null;
        try {
            s = Sesion.getSesionComercial();
            lista = administrarPadronLecturasDAOLocal.emitirPadronLecturas(s, id_provincia, id_distrito, anio, mes,
                    id_sector, id_ruta, id_ciclo);
        } finally {
            Sesion.cerrarSession(s);
        }
        return lista;
    }

    private JSONObject convierteToJSONObject(String nombreMetodo, String codArea, String fechaGeneracion,
            String log_user, String observ, String codTipoAccion, String codClasiAccion, String numInscrip,
            String numSoli, String CodMedidor) {
        JSONObject jsono = new JSONObject();
        jsono.put("nombreMetodo", nombreMetodo);
        JSONObject jsonParametros = new JSONObject();
        jsonParametros.put("codArea", codArea);
        jsonParametros.put("fecGeneracion", fechaGeneracion);
        jsonParametros.put("log_user", log_user);
        jsonParametros.put("observacion", observ);
        jsonParametros.put("codTipoAccion", codTipoAccion);
        jsonParametros.put("codClasiAccion", codClasiAccion);
        jsonParametros.put("numInscrip", numInscrip);
        jsonParametros.put("numSolicitud", numSoli);
        jsonParametros.put("codMedidor", CodMedidor);
        jsono.put("parametros", jsonParametros);
        return jsono;
    }

    @Override
    public List<me_TableBeanBinding_ConsultarConsumos> buscarConsumosPeriodo(int anio, int mes, int idProvincia,
            int idDistrito, int idSector, int idCiclo) throws Exception {
        Session s = null;
        List<me_TableBeanBinding_ConsultarConsumos> lista = null;
        try {
            s = Sesion.getSesionComercial();
            lista = administrarPadronLecturasDAOLocal.buscarConsumosPeriodo(s, anio, mes, idProvincia, idDistrito,
                    idSector, idCiclo);
        } finally {
            Sesion.cerrarSession(s);
        }
        return lista;
    }

    @Override
    public TbNotificacionInspeccion buscarTbNotificacion(Long num_notificacion) throws Exception {
        Session s = null;
        TbNotificacionInspeccion notificacionInspeccion;
        try {
            s = Sesion.getSesionComercial();
            notificacionInspeccion = administrarPadronLecturasDAOLocal.buscarTbNotificacion(s, num_notificacion);
        } finally {
            Sesion.cerrarSession(s);
        }
        return notificacionInspeccion;

    }

    @Override
    public TbFileExcelPadronLecturas buscarTbFileExcelPadronLecturas(Long idArchivo) throws RuntimeException {
        TbFileExcelPadronLecturas tbFileExcelPadronLecturas = null;
        Session s = null;
        try {
            s = Sesion.getSesionComercial();
            tbFileExcelPadronLecturas = administrarPadronLecturasDAOLocal.buscarTbFileExcelPadronLecturas(s, idArchivo);
        } finally {
            Sesion.cerrarSession(s);
        }
        return tbFileExcelPadronLecturas;
    }

    @Override
    public TbHistoricoLecturas buscarHistoricoLecturas(Long idHistorico) throws Exception {
        TbHistoricoLecturas tbHistoricoLecturas = null;
        Session s = null;
        try {
            s = Sesion.getSesionComercial();
            tbHistoricoLecturas = this.administrarPadronLecturasDAOLocal.buscarHistoricoLecturas(s, idHistorico);
        } finally {
            Sesion.cerrarSession(s);
        }
        return tbHistoricoLecturas;
    }

    @Override
    public void actualizarTbNotificacionInspeccion(TbNotificacionInspeccion notificacionInspeccion) throws Exception {
        Session s = null;
        try {
            s = Sesion.getSesionComercial();
            administrarPadronLecturasDAOLocal.actualizarTbNotificacionInspeccion(s, notificacionInspeccion);
        } finally {
            Sesion.cerrarSession(s);
        }

    }

    @Override
    public List<me_TableBeanBinding_EmitirCriticasPadronLecturas> emitirCriticasPadronLecturas(int anio, int mes,
            int id_provincia, int id_distrito, int id_ruta, int id_ciclo, int id_sector, int idTipoListaCriticas)
            throws HibernateException {
        List<me_TableBeanBinding_EmitirCriticasPadronLecturas> lista = null;
        Session s = null;
        try {
            s = Sesion.getSesionComercial();
            lista = administrarPadronLecturasDAOLocal.emitirCriticasPadronLecturas(s, anio, mes, id_provincia,
                    id_distrito, id_ruta, id_ciclo, id_sector, idTipoListaCriticas);
        } finally {
            Sesion.cerrarSession(s);
        }
        return lista;
    }

    @Override
    public Integer obtenerCantidadSuministros_SinSecuenciaLectura(int id_provincia, int id_distrito, int id_ciclo)
            throws HibernateException {
        Integer numSuministrosSinSecuenciaLectura = null;
        Session s = null;
        try {
            s = Sesion.getSesionComercial();
            numSuministrosSinSecuenciaLectura = administrarPadronLecturasDAOLocal
                    .obtenerCantidadSuministros_SinSecuenciaLectura(s, id_provincia, id_distrito, id_ciclo);
        } finally {
            Sesion.cerrarSession(s);
        }
        return numSuministrosSinSecuenciaLectura;
    }

    @Override
    public Integer obtenerCantidadSuministros_SinSecuenciaReparto(int id_provincia, int id_distrito, int id_ciclo)
            throws HibernateException {
        Integer numSuministrosSinSecuenciaReparto = null;
        Session s = null;
        try {
            s = Sesion.getSesionComercial();
            numSuministrosSinSecuenciaReparto = administrarPadronLecturasDAOLocal
                    .obtenerCantidadSuministros_SinSecuenciaReparto(s, id_provincia, id_distrito, id_ciclo);
        } finally {
            Sesion.cerrarSession(s);
        }
        return numSuministrosSinSecuenciaReparto;
    }

    @Override
    public List<me_TableBeanBinding_SuministrosSinSecuenciaReparto> buscarSuministros_SinSecuenciaReparto(
            int id_provincia, int id_distrito, int id_ciclo) throws HibernateException {
        List<me_TableBeanBinding_SuministrosSinSecuenciaReparto> lista = null;
        Session s = null;
        try {
            s = Sesion.getSesionComercial();
            lista = administrarPadronLecturasDAOLocal.buscarSuministros_SinSecuenciaReparto(s, id_provincia,
                    id_distrito, id_ciclo);
        } finally {
            Sesion.cerrarSession(s);
        }
        return lista;
    }

    @Override
    public boolean actualizarParametrosCriticasDefault(TbParametrosCriticasDefault tpcd) throws Exception {
        Session s = null;
        boolean actualizado = false;
        try {
            s = Sesion.getSesionComercial();
            actualizado = administrarPadronLecturasDAOLocal.actualizarParametrosCriticasDefault(s, tpcd);
        } finally {
            Sesion.cerrarSession(s);
        }
        return actualizado;

    }

    @Override
    public boolean eliminarParametrosCriticasDefault(TbParametrosCriticasDefault tpcd) throws Exception {
        Session s = null;
        boolean actualizado = false;
        try {
            s = Sesion.getSesionComercial();
            actualizado = administrarPadronLecturasDAOLocal.eliminarParametrosCriticasDefault(s, tpcd);
        } finally {
            Sesion.cerrarSession(s);
        }
        return actualizado;

    }

    @Override
    public TbParametrosCriticasDefault buscarParametrosCriticasDefault(TbParametrosCriticasDefaultPK tpcd)
            throws Exception {
        Session s = null;
        TbParametrosCriticasDefault tbParametrosCriticasDefault = null;
        try {
            s = Sesion.getSesionComercial();
            tbParametrosCriticasDefault = administrarPadronLecturasDAOLocal.buscarParametrosCriticasDefault(s, tpcd);
        } finally {
            Sesion.cerrarSession(s);
        }
        return tbParametrosCriticasDefault;

    }

    @Override
    public boolean guardarParametrosCriticasDefault(TbParametrosCriticasDefault tpcd) throws Exception {
        Session s = null;
        boolean guardado = false;
        try {
            s = Sesion.getSesionComercial();
            guardado = administrarPadronLecturasDAOLocal.guardarParametrosCriticasDefault(s, tpcd);
        } finally {
            Sesion.cerrarSession(s);
        }
        return guardado;
    }

    @Override
    public List<TbRutaLectura> obtenerRutasLecturaProvinciaDistrito(Integer idProvincia, Integer idDistrito)
            throws Exception {
        Session s = null;
        List<TbRutaLectura> lista = null;
        try {
            s = Sesion.getSesionComercial();
            lista = s.createNamedQuery("TbRutaLectura.findByProvinciaDistrito", TbRutaLectura.class)
                    .setParameter("idProvincia", idProvincia).setParameter("idDistrito", idDistrito).getResultList();

        } finally {
            Sesion.cerrarSession(s);
        }
        return lista;
    }

    @Override
    public DatosSuministroAsignarVolumen buscarSuministroParaAsignarVolumen(Long numInscripcion)
            throws ExceptionComercial, Exception {
        DatosSuministroAsignarVolumen datosSuministroAsignarVolumen = null;
        Session s = null;
        try {
            s = Sesion.getSesionComercial();
            TbSuministro tbSuministro = this.administrarSuministroDAOLocal.buscarSuministro_L(s, numInscripcion);
            verificarSuministro(tbSuministro);
            servicioUsuario.verificarUsuarioProvDist(tbSuministro.getIdProvincia(), tbSuministro.getIdDistrito());
            verificarServicioSuministro(tbSuministro);
            // SE COMENTO VERIFICACIÓN SUMINISTRO TIENE MEDIDOR SEGÚN CORREO DEL SR. JUAN
            // MORALES RIVAS
            // verificarSuministroTieneMedidor(s, numInscripcion);
            TO_SuministroHeader suministroHeader = Utiles_Convert_Entidad_TO.convierteSuministroHeaderATO(tbSuministro);
            TbSuministroTitular titular = administrarSuministroDAOLocal.buscarTbSuministroTitularDeSuministro(s,
                    numInscripcion);
            suministroHeader.setDni_cliente(titular.getTbCliente().getTbClientePK().getIdCliente());
            datosSuministroAsignarVolumen = new DatosSuministroAsignarVolumen();
            datosSuministroAsignarVolumen.setSuministroHeader(suministroHeader);
            Double ultimoVolumenPromedio = tbSuministro.getVolumenPromUlt();
            datosSuministroAsignarVolumen.setVolumenPromedioUlt(ultimoVolumenPromedio.intValue());
            datosSuministroAsignarVolumen.setIdTipoVolumenPromedio(tbSuministro.getIdTipoVolumenPromedioT());
            datosSuministroAsignarVolumen
                    .setVolumenPromedioAsignadoDuracion(tbSuministro.getVolumenPromedioAsignadoDuracion());
        } catch (ExceptionComercial ed) {
            throw ed;
        } catch (Exception e) {
            throw e;
        } finally {
            Sesion.cerrarSession(s);
        }
        return datosSuministroAsignarVolumen;
    }

    @Override
    public DatosSuministroAsignarVolumen buscarSuministroParaAsignarVolumenDesagueSuministroFuentePropia(
            Long numInscripcion) throws ExceptionComercial, Exception {
        DatosSuministroAsignarVolumen datosSuministroAsignarVolumen = null;
        Session s = null;
        try {
            s = Sesion.getSesionComercial();
            TbSuministro tbSuministro = this.administrarSuministroDAOLocal.buscarSuministro_L(s, numInscripcion);
            verificarSuministro(tbSuministro);
            servicioUsuario.verificarUsuarioProvDist(tbSuministro.getIdProvincia(), tbSuministro.getIdDistrito());
            verificarServicioSuministroFuentePropia(tbSuministro);
            TO_SuministroHeader suministroHeader = Utiles_Convert_Entidad_TO.convierteSuministroHeaderATO(tbSuministro);
            TbSuministroTitular titular = administrarSuministroDAOLocal.buscarTbSuministroTitularDeSuministro(s,
                    numInscripcion);
            suministroHeader.setDni_cliente(titular.getTbCliente().getTbClientePK().getIdCliente());
            datosSuministroAsignarVolumen = new DatosSuministroAsignarVolumen();
            datosSuministroAsignarVolumen.setSuministroHeader(suministroHeader);
            Double ultimoVolumenPromedio = tbSuministro.getVolumenPromUlt();
            datosSuministroAsignarVolumen.setVolumenPromedioUlt(ultimoVolumenPromedio.intValue());
            datosSuministroAsignarVolumen.setIdTipoVolumenPromedio(tbSuministro.getIdTipoVolumenPromedioT());
            datosSuministroAsignarVolumen
                    .setVolumenPromedioAsignadoDuracion(tbSuministro.getVolumenPromedioAsignadoDuracion());
        } catch (ExceptionComercial ed) {
            throw ed;
        } catch (Exception e) {
            throw e;
        } finally {
            Sesion.cerrarSession(s);
        }
        return datosSuministroAsignarVolumen;
    }

    public void verificarSuministro(TbSuministro tbSuministro) throws ExceptionComercial {
        if (tbSuministro == null) {
            throw new ExceptionComercial("SUMINISTRO NO EXISTE");
        }
        if (!tbSuministro.getHabilitado()) {
            throw new ExceptionComercial(
                    "EL SUMINISTRO : " + tbSuministro.getNumInscripcion() + " SE ENCUENTRA ANULADO");
        }
    }

    private void verificarServicioSuministro(TbSuministro tbSuministro) throws ExceptionComercial {
        if (tbSuministro.getIdTipoServicioT().equals(Parametro.IdTipoServicioT_DESAGUE.getVal())) {
            throw new ExceptionComercial("SUMINISTRO SOLO CUENTA CON SERVICIO DE DESAGÚE. NO PUEDE ASIGNAR VOLUMEN");
        }
        if (tbSuministro.getIdTipoServicioT().equals(Parametro.IdTipoServicioT_SIN_SERVICIO.getVal())) {
            throw new ExceptionComercial("SUMINISTRO SIN SERVICIOS. NO PUEDE ASIGNAR VOLUMEN");
        }
    }

    private void verificarServicioSuministroFuentePropia(TbSuministro tbSuministro) throws ExceptionComercial {
        if (tbSuministro.getIdTipoServicioT().equals(Parametro.IdTipoServicioT_AGUA_Y_DESAGUE.getVal())) {
            throw new ExceptionComercial("SUMINISTRO CUENTA CON SERVICIO DE AGUA. NO PUEDE ASIGNAR VOLUMEN");
        }
        if (tbSuministro.getIdTipoServicioT().equals(Parametro.IdTipoServicioT_AGUA.getVal())) {
            throw new ExceptionComercial("SUMINISTRO NO CUENTA CON SERVICIO DE DESAGÚE. NO PUEDE ASIGNAR VOLUMEN");
        }
        if (tbSuministro.getIdTipoServicioT().equals(Parametro.IdTipoServicioT_SIN_SERVICIO.getVal())) {
            throw new ExceptionComercial("SUMINISTRO SIN SERVICIOS. NO PUEDE ASIGNAR VOLUMEN");
        }
    }

    private void verificarSuministroTieneMedidor(Session s, Long num_inscripcion) throws ExceptionComercial, Exception {
        List<TbDetalleClienteMedidorHistorico> lista = null;
        try {
            lista = s
                    .createNamedQuery("TbDetalleClienteMedidorHistorico.findByNumInscripcion",
                            TbDetalleClienteMedidorHistorico.class)
                    .setParameter("numInscripcion", num_inscripcion).getResultList();

            if (lista != null && !lista.isEmpty()) {
                TbDetalleClienteMedidorHistorico tbDetalleClienteMedidorHistorico = lista.get(0);// Obtengo el ultimo
                                                                                                    // movimiento. Lista
                                                                                                    // esta ordenada
                                                                                                    // descendentemente.
                if (tbDetalleClienteMedidorHistorico.getIdTipoMovT()
                        .equals(Parametro.IdTipoMovimientoT_INSTALACION.getVal())) {
                    throw new ExceptionComercial(
                            "SUMINISTRO TIENE INSTALADO MEDIDOR " + tbDetalleClienteMedidorHistorico.getIdMedidor()
                                    + ". NO PUEDE ASIGNARLE VOLUMEN PROMEDIO");
                }
                if (tbDetalleClienteMedidorHistorico.getIdTipoMovT()
                        .equals(Parametro.IdTipoMovimientoT_REINSTALACION.getVal())) {
                    throw new ExceptionComercial(
                            "SUMINISTRO SE LE HA REINSTALADO MEDIDOR " + tbDetalleClienteMedidorHistorico.getIdMedidor()
                                    + ". NO PUEDE ASIGNARLE VOLUMEN PROMEDIO");
                }
            }
        } catch (Exception e) {
            throw e;
        }
    }

    @Override
    public boolean asignarVolumenSuministro(Long numInscripcion, Integer volumenAsignar, String idTipoVolumen,
            Integer duracionAsignacion, String motivoPromedioAsignado) throws Exception {
        boolean flag = false;
        Session s = null;
        TbSuministro tbSuministro = null;
        try {
            s = Sesion.getSesionComercial();
            tbSuministro = s.createNamedQuery("TbSuministro.findByNumInscripcion", TbSuministro.class)
                    .setParameter("numInscripcion", numInscripcion).uniqueResultOptional().orElse(null);

            tbSuministro.setVolumenPromUlt(volumenAsignar);
            tbSuministro.setUltimoPromedioHistoricoValido(volumenAsignar);
            tbSuministro.setIdTipoVolumenPromedioT(idTipoVolumen);
            tbSuministro.setVolumenPromedioAsignadoDuracion(duracionAsignacion);
            s.merge(tbSuministro);
            registrarComportamientoComercialVolumenPromedioAsignado(s, volumenAsignar, idTipoVolumen,
                    duracionAsignacion, tbSuministro, motivoPromedioAsignado);
            s.flush();
            flag = true;
        } catch (Exception e) {
            throw e;
        } finally {
            Sesion.cerrarSession(s);
        }
        return flag;
    }

    @Override
    public boolean asignarVolumenSuministroFuentePropia(Long numInscripcion, Integer volumenAsignar,
            String idTipoVolumen, Integer duracionAsignacion, String motivoPromedioAsignado) throws Exception {
        boolean flag = false;
        Session s = null;
        TbSuministro tbSuministro = null;
        try {
            s = Sesion.getSesionComercial();
            tbSuministro = s.createNamedQuery("TbSuministro.findByNumInscripcion", TbSuministro.class)
                    .setParameter("numInscripcion", numInscripcion).uniqueResultOptional().orElse(null);

            tbSuministro.setVolumenPromUlt(volumenAsignar);
            tbSuministro.setUltimoPromedioHistoricoValido(volumenAsignar);
            tbSuministro.setIdTipoVolumenPromedioT(idTipoVolumen);
            tbSuministro.setVolumenPromedioAsignadoDuracion(duracionAsignacion);
            s.merge(tbSuministro);
            registrarComportamientoComercialVolumenPromedioAsignado(s, volumenAsignar, idTipoVolumen,
                    duracionAsignacion, tbSuministro, motivoPromedioAsignado);
            s.flush();
            flag = true;
        } catch (Exception e) {
            throw e;
        } finally {
            Sesion.cerrarSession(s);
        }
        return flag;
    }

    @Override
    public String generarVolumenPromedioSuministro(long num_inscripcion, int anio, int mes) throws Exception {
        String mensaje = null;
        Session s = null;
        try {
            s = Sesion.getSesionComercial();
            mensaje = this.administrarPadronLecturasDAOLocal.generarVolumenPromedioSuministro(s, num_inscripcion, anio,
                    mes);
        } catch (Exception e) {
            throw e;
        } finally {
            Sesion.cerrarSession(s);
        }
        return mensaje;
    }

    @Override
    public List<TableBeanBinding_HistoricoLecturasCriticas> getHistoricoLecturasCriticas(Long numInscripcion,
            int idPeriodoAnio, int idPeriodoMes) throws Exception {
        Session s = null;
        List<TableBeanBinding_HistoricoLecturasCriticas> lista = null;
        try {
            s = Sesion.getSesionComercial();
            lista = s
                    .createNamedQuery("TableBeanBinding_HistoricoLecturasCriticas.sp_me_getseguimientocriticaslecturas",
                            TableBeanBinding_HistoricoLecturasCriticas.class)
                    .setParameter("numInscripcion", numInscripcion)
                    .setParameter("idPeriodoAnio", idPeriodoAnio)
                    .setParameter("idPeriodoMes", idPeriodoMes)
                    .list();

            if (lista == null || lista.isEmpty()) {
                throw new ExceptionComercial("SUMINISTRO NO TIENE LECTURAS Y/O CRÍTICAS EN EL PERIODO SELECCIONADO");
            }
        } finally {
            Sesion.cerrarSession(s);
        }
        return lista;
    }

    @Override
    public void corregirLecturaOrigenPadron(long numHistoricoLectura, int nuevaLectura, Date fechaNuevaLectura,
            Integer idImpedimento, Integer idObservacion)
            throws ExceptionPeriodo, ExceptionAdministrarPadronLecturas, Exception {
        Session session = null;
        try {
            session = Sesion.getSesionComercial();
            TbHistoricoLecturas tbHistoricoLecturasTmp = administrarPadronLecturasDAOLocal
                    .buscarHistoricoLecturas(session, numHistoricoLectura);
            if (tbHistoricoLecturasTmp == null) {
                throw new ExceptionAdministrarPadronLecturas(ErrorCorregirLectura.NO_EXISTE_HISTORICO);
            }

            if (fechaNuevaLectura.after(Calendar.getInstance().getTime())) {
                throw new ExceptionAdministrarPadronLecturas(ErrorCorregirLectura.FECHA_SUPERIOR);
            }

            session.clear();

            tbHistoricoLecturasTmp.setFechaSupervisionCritica(fechaNuevaLectura);
            tbHistoricoLecturasTmp.setLecturaSupervisionCritica(nuevaLectura);
            tbHistoricoLecturasTmp.setIdUsuarioCorreccionLectura(this.servicioUsuario.getDniUsuario());
            if (idImpedimento != null && idImpedimento != Parametro.idTipoImpedimento_SIN_IMPEDIMENTO.getInt()) {
                if (idImpedimento == Parametro.idTipoLectura_MEDIDOR_INVERTIDO.getInt()) {
                    tbHistoricoLecturasTmp.setIdTipoLecturaT(Parametro.idTipoLectura_MEDIDOR_INVERTIDO.getVal());
                    tbHistoricoLecturasTmp.setIdTipoImpedimentoT(Parametro.idTipoImpedimento_SIN_IMPEDIMENTO.getVal());
                } else {
                    tbHistoricoLecturasTmp.setIdTipoImpedimentoT(idImpedimento.toString());
                    tbHistoricoLecturasTmp.setIdTipoLecturaT(Parametro.idTipoLectura_SIN_LECTURA.getVal());
                }
            } else if (idImpedimento == null) {
                tbHistoricoLecturasTmp.setIdTipoImpedimentoT(Parametro.idTipoImpedimento_SIN_IMPEDIMENTO.getVal());
                tbHistoricoLecturasTmp.setIdTipoLecturaT(Parametro.idTipoLectura_MEDICION_NORMAL.getVal());
            }

            if (idObservacion != null) {
                tbHistoricoLecturasTmp.setIdTipoObservacionT(idObservacion.toString());
            } else {
                tbHistoricoLecturasTmp.setIdTipoObservacionT(Parametro.idTipoObservacion_SIN_OBSERVACION.getVal());
            }
            corregirLecturaSincronizado(session, tbHistoricoLecturasTmp);
        } finally {
            Sesion.cerrarSession(session);
        }
    }

    @Override
    public boolean verificarPreConsumosGenerados(int anio, int mes, int id_provincia, int id_distrito, int id_ciclo)
            throws Exception {
        Session s = null;
        boolean preConsumosGenerados = Boolean.FALSE;
        try {
            s = Sesion.getSesionComercial();
            preConsumosGenerados = s
                    .createNativeQuery("select * from sp_me_segeneropreconsumos(:anio,:mes,:id_provincia,:id_distrito,:id_ciclo);", Boolean.class)
                    .setParameter("anio", anio)
                    .setParameter("mes", mes)
                    .setParameter("id_provincia", id_provincia)
                    .setParameter("id_distrito", id_distrito)
                    .setParameter("id_ciclo", id_ciclo)
                    .uniqueResultOptional()
                    .orElse(null);

        } finally {
            Sesion.cerrarSession(s);
        }
        return preConsumosGenerados;
    }

    @Override
    public boolean generacionPreConsumosUsuariosConMedicion(int id_provincia, int id_distrito, int id_ciclo, int anio,
            int mes, String usuario_responsable) throws Exception {
        Session s = null;

        boolean exito = false;
        try {
            System.out.println(
                    "**************************OBTENIENDO SESION PARA GENERAR PRECONSUMOS********************");
            s = Sesion.getSesionProcesosComerciales();
            exito = administrarPadronLecturasDAOLocal.generacionPreConsumosUsuariosConMedicion(s, id_provincia,
                    id_distrito, id_ciclo, anio, mes, -1, usuario_responsable);
        } finally {
            Sesion.cerrarSession(s);
        }

        return exito;
    }

    @Override
    public List<TbRutaAvanceMedicion> buscarTbRutasAvanceMedicionNoCerradas(int idProvincia, int idDistrito,
            int idCiclo, TbPeriodoPK tbPeriodoPK) throws Exception {
        Session s = null;
        TbRutaAvanceMedicionPK tbRutaAvanceMedicionPK = null;
        List<TbRutaAvanceMedicion> lista = null;
        List<TbRutaAvanceMedicion> listaRutasNoCerradas = null;
        try {
            s = Sesion.getSesionComercial();
            tbRutaAvanceMedicionPK = new TbRutaAvanceMedicionPK();
            tbRutaAvanceMedicionPK.setIdCiclo(idCiclo);
            tbRutaAvanceMedicionPK.setIdDistritoCiclo(idDistrito);
            tbRutaAvanceMedicionPK.setIdPeriodoAnio(tbPeriodoPK.getIdPeriodoAnio());
            tbRutaAvanceMedicionPK.setIdPeriodoMes(tbPeriodoPK.getIdPeriodoMes());
            tbRutaAvanceMedicionPK.setIdProvinciaCiclo(idProvincia);
            listaRutasNoCerradas = new ArrayList<TbRutaAvanceMedicion>(1);
            lista = administrarPadronLecturasDAOLocal.buscarTbRutasAvanceMedicion(s, tbRutaAvanceMedicionPK);
            if (lista != null && !lista.isEmpty()) {
                for (TbRutaAvanceMedicion rutaAvanceMedicion : lista) {
                    if (!rutaAvanceMedicion.getFlagCerrada()) {
                        listaRutasNoCerradas.add(rutaAvanceMedicion);
                    }
                }
            }
        } finally {
            Sesion.cerrarSession(s);
        }
        return listaRutasNoCerradas;
    }

    @Override
    public TbRutaAvanceMedicion buscarRutaAvanceMedicionByNumInscripcion(Long numInscripcion) throws Exception {
        Session s = null;
        TbRutaAvanceMedicion avanceMedicion = null;
        try {
            s = Sesion.getSesionComercial();
            avanceMedicion = administrarPadronLecturasDAOLocal.buscarRutaAvanceMedicionByNumInscripcion(s,
                    numInscripcion);
        } finally {
            Sesion.cerrarSession(s);
        }
        return avanceMedicion;
    }

    private void registrarComportamientoComercialVolumenPromedioAsignado(Session s, Integer volumenAsignar,
            String idTipoVolumen, Integer duracionAsignacion, TbSuministro tbSuministro,
            String motivoPromedioAsignado) {
        // REGISTRANDO COMPORTAMIENTO COMERCIAL
        TbComportamientoComercial comportamientoComercial = new TbComportamientoComercial();
        String cadena = "";
        Parametro param = Parametro.getTipoVolumen(idTipoVolumen);
        switch (param) {
        case idTipoVolumen_ASIGNADO:
//                cadena ="("+volumenAsignar+" M3, POR "+duracionAsignacion+" MESES)"; 
            break;
        }
        comportamientoComercial.setDescripcion("SE PUSO VOLUMEN A " + param.getDescripcion() + cadena + " POR USUARIO "
                + servicioUsuario.getDniUsuario() + " - " + servicioUsuario.getUsuarioLogueado() + ". MOTIVO: "
                + motivoPromedioAsignado);
        comportamientoComercial.setFechaProceso(Calendar.getInstance().getTime());
        comportamientoComercial.setIdTipoAnexo(Parametro.IdAnexo_VOLUMEN_PROMEDIO_ASIGNADO.getVal());
        comportamientoComercial.setNumAnexo(servicioUsuario.getDniUsuario());
        comportamientoComercial.setTbSuministro(tbSuministro);
        s.persist(comportamientoComercial);
    }

    @Override
    public List<String> generarArchivoTextoPadronLecturas(int anio, int mes, int idProvincia, int idDistrito,
            int idCiclo) throws Exception {
        List<String> lista;
        Session s = null;
        try {
            s = Sesion.getSesionComercial();
            lista = s
                    .createNativeQuery(
                            "select * from sp_me_getemisionpadronlecturas_terminales_rf_un_registro(:anio,:mes,:idProvincia,:idDistrito,:idCiclo);",
                            String.class)
                    .setParameter("anio", anio)
                    .setParameter("mes", mes)
                    .setParameter("idProvincia", idProvincia)
                    .setParameter("idDistrito", idDistrito)
                    .setParameter("idCiclo", idCiclo)
                    .getResultList();
        } finally {
            Sesion.cerrarSession(s);
        }
        return lista;
    }

    @Override
    public boolean tieneLecturaPorPadronSuministroPeriodo(Long numInscripcion, TbPeriodoPK tbPeriodoPK)
            throws ExceptionAdministrarPadronLecturas, Exception {
        Boolean tieneLecturaPorPadronSuministroPeriodo = Boolean.FALSE;
        TbHistoricoLecturas tbHistoricoLecturas = null;
        tbHistoricoLecturas = obtenerTbHistoricoLecturasOrigenPadronLecturas(numInscripcion, tbPeriodoPK);
        if (tbHistoricoLecturas != null) {
            tieneLecturaPorPadronSuministroPeriodo = Boolean.TRUE;
        }
        return tieneLecturaPorPadronSuministroPeriodo;
    }

    @Override
    public TbPeriodoPK obtenerUltimoPeriodoMedicionSuministro(Long numSuministro) throws ExceptionComercial {
        TbPeriodoPK tbPeriodoPK = null;
        Session s = null;
        TbSuministro tbSuministro = null;
        TbCicloMedicion tbCicloMedicion = null;
        try {
            s = Sesion.getSesionComercial();
            tbSuministro = s.createNamedQuery("TbSuministro.findByNumInscripcion", TbSuministro.class)
                    .setParameter("numInscripcion", numSuministro).uniqueResultOptional().orElse(null);

            if (tbSuministro == null) {
                throw new ExceptionComercial("SUMINISTRO NO ENCONTRADO");
            }

            tbCicloMedicion = s.createQuery(
                    "SELECT c FROM TbCicloMedicion c " + "WHERE c.tbCicloMedicionPK.idProvinciaCiclo = :idProvincia "
                            + "AND c.tbCicloMedicionPK.idDistritoCiclo = :idDistrito "
                            + "AND c.tbCicloMedicionPK.idCiclo = :idCiclo "
                            + "ORDER BY c.tbCicloMedicionPK.idPeriodoAnio DESC, c.tbCicloMedicionPK.idPeriodoMes DESC",
                    TbCicloMedicion.class).setParameter("idProvincia", tbSuministro.getIdProvincia())
                    .setParameter("idDistrito", tbSuministro.getIdDistrito())
                    .setParameter("idCiclo", tbSuministro.getTbCiclo().getTbCicloPK().getIdCiclo()).setMaxResults(1)
                    .uniqueResultOptional().orElse(null);

            if (tbCicloMedicion == null) {
                throw new ExceptionComercial("NO SE ENCONTRÓ CICLO DE MEDICIÓN AL SUMINISTRO Nro " + numSuministro);
            }

            tbPeriodoPK = new TbPeriodoPK(tbCicloMedicion.getTbCicloMedicionPK().getIdPeriodoAnio(),
                    tbCicloMedicion.getTbCicloMedicionPK().getIdPeriodoMes());
        } finally {
            Sesion.cerrarSession(s);
        }
        return tbPeriodoPK;
    }

    @Override
    public void ingresarLecturaSuministro(Long numInscripcion, String idMedidor, int lectura, Date fechaLectura,
            Integer idImpedimento, Integer idObservacion, TbPeriodoPK tbPeriodoPK)
            throws ExceptionAdministrarPadronLecturas, Exception {
        Session session = null;
        try {
            TbHistoricoLecturas tbHistoricoLecturasTmp = new TbHistoricoLecturas();
            TbSuministro tbSuministro = null;
            TbPeriodo tbPeriodo = null;
            Date fechaActual = Calendar.getInstance().getTime();
            session = Sesion.getSesionComercial();
            if (fechaLectura.after(fechaActual)) {
                throw new ExceptionAdministrarPadronLecturas(ErrorCorregirLectura.FECHA_SUPERIOR);
            }
            tbSuministro = (TbSuministro) session.get(TbSuministro.class, numInscripcion);
            if (tbSuministro == null) {
                throw new ExceptionAdministrarPadronLecturas("SUMINISTRO NO ENCONTRADO");
            }
            tbHistoricoLecturasTmp.setTbSuministro(tbSuministro);
            tbPeriodo = (TbPeriodo) session.get(TbPeriodo.class, tbPeriodoPK);
            if (tbPeriodo == null) {
                throw new ExceptionAdministrarPadronLecturas("PERIODO NO ENCONTRADO");
            }
            tbHistoricoLecturasTmp.setTbPeriodo(tbPeriodo);
            tbHistoricoLecturasTmp.setIdMedidor(idMedidor);
            tbHistoricoLecturasTmp.setIdOrigenLectura(Parametro.IdOrigenLectura_PADRONLECTURAS.getInt());
            tbHistoricoLecturasTmp.setFechaLectura(fechaLectura);
            tbHistoricoLecturasTmp.setLecturaDiametroMayor(lectura);
            tbHistoricoLecturasTmp.setLecturaDiametroMenor(0);
            tbHistoricoLecturasTmp.setEstadoLectura(Parametro.idEstadoLecturaT_EVALUADA.getInt());
            tbHistoricoLecturasTmp.setIdUsuarioCorreccionLectura(this.servicioUsuario.getDniUsuario());
            if (idImpedimento != null && idImpedimento != Parametro.idTipoImpedimento_SIN_IMPEDIMENTO.getInt()) {
                if (idImpedimento == Parametro.idTipoLectura_MEDIDOR_INVERTIDO.getInt()) {
                    tbHistoricoLecturasTmp.setIdTipoLecturaT(Parametro.idTipoLectura_MEDIDOR_INVERTIDO.getVal());
                    tbHistoricoLecturasTmp.setIdTipoImpedimentoT(Parametro.idTipoImpedimento_SIN_IMPEDIMENTO.getVal());
                } else {
                    tbHistoricoLecturasTmp.setIdTipoImpedimentoT(idImpedimento.toString());
                    tbHistoricoLecturasTmp.setIdTipoLecturaT(Parametro.idTipoLectura_SIN_LECTURA.getVal());
                    tbHistoricoLecturasTmp.setLecturaDiametroMayor(0);
                }
            } else if (idImpedimento == null) {
                tbHistoricoLecturasTmp.setIdTipoImpedimentoT(Parametro.idTipoImpedimento_SIN_IMPEDIMENTO.getVal());
                tbHistoricoLecturasTmp.setIdTipoLecturaT(Parametro.idTipoLectura_MEDICION_NORMAL.getVal());
            }

            if (idObservacion != null) {
                tbHistoricoLecturasTmp.setIdTipoObservacionT(idObservacion.toString());
            } else {
                tbHistoricoLecturasTmp.setIdTipoObservacionT(Parametro.idTipoObservacion_SIN_OBSERVACION.getVal());
            }
            tbHistoricoLecturasTmp.setLecturaFlagFinal(Boolean.TRUE);
            tbHistoricoLecturasTmp.setLecturaFacturable(Boolean.TRUE);
            tbHistoricoLecturasTmp.setFechaSubidaLectura(fechaActual);
            session.save(tbHistoricoLecturasTmp);
            session.flush();
        } finally {
            Sesion.cerrarSession(session);
        }
    }

    @Override
    public List<me_TableBeanBinding_Rutas_Lectura> consultarRutasLecturaAvanceMedicion(int anio, int mes,
            int id_provincia, int id_distrito, int id_ciclo, int id_sector, boolean rutasCerradas)
            throws HibernateException {
        Session s = null;
        List<me_TableBeanBinding_Rutas_Lectura> lista = null;
        try {
            s = Sesion.getSesionComercial();
            lista = administrarPadronLecturasDAOLocal.consultarRutasLecturaAvanceMedicion(s, anio, mes, id_provincia,
                    id_distrito, id_ciclo, id_sector, rutasCerradas);
        } finally {
            Sesion.cerrarSession(s);
        }
        return lista;
    }

    @Override
    public void ingresarLecturaSuministroWS(TO_LecturaSuministro tO_LecturaSuministro)
            throws ExceptionComercial, Exception {
        Session session = null;
        Transaction tx = null;
        try {
            TbHistoricoLecturas tbHistoricoLecturasTmp;
            TbSuministro tbSuministro = null;
            Date fechaActual = Calendar.getInstance().getTime();
            Date fechaLectura = tO_LecturaSuministro.getFechaLectura();
            List<String> listaUrls = null;
            session = Sesion.getSesionComercial();
            if (fechaLectura.after(fechaActual)) {
                throw new ExceptionComercial("FECHA DE LECTURA NO PUEDE SER POSTERIOR A LA ACTUAL");
            }
            tbSuministro = (TbSuministro) session.get(TbSuministro.class, tO_LecturaSuministro.getNumInscripcion());
            if (tbSuministro == null) {
                throw new ExceptionComercial("SUMINISTRO NO ENCONTRADO");
            }
            tbHistoricoLecturasTmp = administrarPadronLecturasDAOLocal.buscarHistoricoLecturas(session,
                    tO_LecturaSuministro.getNumHistoricoLectura());
            if (tbHistoricoLecturasTmp == null) {
                throw new ExceptionComercial("NO SE ENCONTRÓ REGISTRO EN HISTÓRICO DE LECTURAS.");
            }
            if (tbHistoricoLecturasTmp.getLecturaFlagFinal()) {
                throw new ExceptionComercial("LECTURA DEL SUMINISTRO ES FINAL.");
            }
            int idAnioPeriodoPadronLecturas = tbHistoricoLecturasTmp.getTbPeriodo().getTbPeriodoPK().getIdPeriodoAnio();
            int idMesPeriodoPadronLecturas = tbHistoricoLecturasTmp.getTbPeriodo().getTbPeriodoPK().getIdPeriodoMes();
            int idProvinciaPadronLecturas = tbSuministro.getIdProvincia();
            int idDistritoPadronLecturas = tbSuministro.getIdDistrito();
            int idCicloPadronLecturas = tbSuministro.getTbCiclo().getTbCicloPK().getIdCiclo();
            TbCronogramaFacturacion cronogramaFacturacion = programaFacturacionDAOLocal.obtenerCronograma(session,
                    new TbCronogramaFacturacionPK(idAnioPeriodoPadronLecturas, idMesPeriodoPadronLecturas,
                            idProvinciaPadronLecturas, idDistritoPadronLecturas, idCicloPadronLecturas));
            if (cronogramaFacturacion != null) {
                Fecha ahora = new Fecha(fechaActual);
                int diaInicioTomaLecturas = new Fecha(cronogramaFacturacion.getFechaInicioTomaLecturas()).getAnio()
                        * 365 + new Fecha(cronogramaFacturacion.getFechaInicioTomaLecturas()).getDiaAnio();
                int diaFinTomaLecturas = new Fecha(cronogramaFacturacion.getFechaFinTomaLecturas()).getAnio() * 365
                        + new Fecha(cronogramaFacturacion.getFechaFinTomaLecturas()).getDiaAnio();
                int dia_actual = ahora.getAnio() * 365 + ahora.getDiaAnio();
                if (dia_actual >= diaInicioTomaLecturas && dia_actual <= diaFinTomaLecturas) {

                } else {
                    if (dia_actual < diaInicioTomaLecturas) {
                        throw new ExceptionComercial(
                                "NO PUEDE CARGAR LECTURA. DEBE CARGARSE DESDE FECHA DE INICIO DE TOMA DE LECTURAS: "
                                        + new Fecha(cronogramaFacturacion.getFechaInicioTomaLecturas()).getFecha());
                    } else if (dia_actual > diaFinTomaLecturas) {
                        throw new ExceptionComercial(
                                "NO PUEDE CARGAR LECTURA. DEBE CARGARSE ANTES DE FECHA DE FIN DE TOMA DE LECTURAS: "
                                        + new Fecha(cronogramaFacturacion.getFechaFinTomaLecturas()).getFecha());
                    }
                }
            } else {
                throw new ExceptionComercial("EL CRONOGRAMA PARA ESTE CICLO NO HA SIDO ESTABLECIDO");
            }
            tbHistoricoLecturasTmp.setIdOrigenLectura(Parametro.IdOrigenLectura_PADRONLECTURAS.getInt());
            tbHistoricoLecturasTmp.setFechaLectura(fechaLectura);
            tbHistoricoLecturasTmp.setLecturaDiametroMayor(tO_LecturaSuministro.getLecturaDiametroMayor());
            tbHistoricoLecturasTmp.setLecturaDiametroMenor(tO_LecturaSuministro.getLecturaDiametroMenor());
            tbHistoricoLecturasTmp.setEstadoLectura(Parametro.idEstadoLecturaT_EVALUADA.getInt());
            tbHistoricoLecturasTmp.setIdUsuarioCorreccionLectura(tO_LecturaSuministro.getDniUsuario());
            Integer idImpedimento = tO_LecturaSuministro.getIdImpedimento();
            if (idImpedimento != null && idImpedimento != Parametro.idTipoImpedimento_SIN_IMPEDIMENTO.getInt()) {
                if (idImpedimento == Parametro.idTipoLectura_MEDIDOR_INVERTIDO.getInt()) {
                    tbHistoricoLecturasTmp.setIdTipoLecturaT(Parametro.idTipoLectura_MEDIDOR_INVERTIDO.getVal());
                    tbHistoricoLecturasTmp.setIdTipoImpedimentoT(Parametro.idTipoImpedimento_SIN_IMPEDIMENTO.getVal());
                } else {
                    tbHistoricoLecturasTmp.setIdTipoImpedimentoT(idImpedimento.toString());
                    tbHistoricoLecturasTmp.setIdTipoLecturaT(Parametro.idTipoLectura_SIN_LECTURA.getVal());
                }
            } else if (idImpedimento == null) {
                tbHistoricoLecturasTmp.setIdTipoImpedimentoT(Parametro.idTipoImpedimento_SIN_IMPEDIMENTO.getVal());
                tbHistoricoLecturasTmp.setIdTipoLecturaT(Parametro.idTipoLectura_MEDICION_NORMAL.getVal());
            }
            Integer idObservacion = tO_LecturaSuministro.getIdObservacion();
            if (idObservacion != null) {
                tbHistoricoLecturasTmp.setIdTipoObservacionT(idObservacion.toString());
            } else {
                tbHistoricoLecturasTmp.setIdTipoObservacionT(Parametro.idTipoObservacion_SIN_OBSERVACION.getVal());
            }
            String tipoCritica = tO_LecturaSuministro.getIdTipoCritica();
            if (tipoCritica != null) {
                Parametro parametroTipoCritica = Parametro.getTipoLecturaCritica(tipoCritica);
                if (parametroTipoCritica == null) {
                    throw new ExceptionComercial("TIPO DE CRÍTICA NO ENCONTRADO");
                }
                if (!tipoCritica.equals(Parametro.IdTipoLecturaCriticaT_APROBADA.getVal())) {
                    tbHistoricoLecturasTmp
                            .setIdTipoLevantamientoCriticaT(Parametro.idTipoLevantamientoCritica_INDIVIDUAL.getVal());
                    tbHistoricoLecturasTmp.setLecturaCriticada(tO_LecturaSuministro.getLecturaCriticada());
                }
                tbHistoricoLecturasTmp.setIdLecturaTipoCriticaT(tipoCritica);
            }
            tbHistoricoLecturasTmp.setLecturaFlagFinal(Boolean.TRUE);
            tbHistoricoLecturasTmp.setLecturaFacturable(Boolean.TRUE);
            tbHistoricoLecturasTmp.setFechaSubidaLectura(fechaActual);
            tbHistoricoLecturasTmp.setLatitudMedidorPredio(tO_LecturaSuministro.getLatitud());
            tbHistoricoLecturasTmp.setLongitudMedidorPredio(tO_LecturaSuministro.getLongitud());
            tbHistoricoLecturasTmp.setIdUsuarioCorreccionLectura(tO_LecturaSuministro.getDniUsuario());
            tx = session.beginTransaction();
            tx.begin();
            session.update(tbHistoricoLecturasTmp);
            listaUrls = tO_LecturaSuministro.getListaUrls();
            if (listaUrls != null && !listaUrls.isEmpty()) {
                Long numHistoricoLectura = tbHistoricoLecturasTmp.getNumHistoricoLectura();
                for (String url : listaUrls) {
                    TbEvidenciaAcciones tbEvidenciaAcciones = new TbEvidenciaAcciones();
                    tbEvidenciaAcciones.setUrlEvidencia(url);
                    tbEvidenciaAcciones.setNumHistoricoLectura(numHistoricoLectura);
                    tbEvidenciaAcciones.setEsLevantamientoCritica(Boolean.FALSE);
                    session.persist(tbEvidenciaAcciones);
                }
            }
            TbRutaAvanceMedicion tbRutaAvanceMedicion = administrarPadronLecturasDAOLocal
                    .buscarRutaAvanceMedicionByNumInscripcion(session, tbSuministro.getNumInscripcion());
            if (tbRutaAvanceMedicion == null) {
                throw new RuntimeException("NO SE ENCONTRÓ RUTA DE LECTURA DEL SUMINISTRO:"
                        + tbSuministro.getNumInscripcion() + " EN RUTA DE AVANCE MEDICIÓN");
            }
            int nroSuministrosLeidos = tbRutaAvanceMedicion.getNroSuministrosLeidos();
            tbRutaAvanceMedicion.setNroSuministrosLeidos(nroSuministrosLeidos + 1);
            session.update(tbRutaAvanceMedicion);
            ingresandoResultadoAccion(session, tbHistoricoLecturasTmp);
            tx.commit();
        } catch (Exception e) {
            if (tx != null) {
                tx.rollback();
            }
            throw e;
        } finally {
            Sesion.cerrarSession(session);
        }
    }

    private TbHistoricoLecturas obtenerTbHistoricoLecturasOrigenPadronLecturas(Long numInscripcion,
            TbPeriodoPK tbPeriodoPK) throws ExceptionAdministrarPadronLecturas, Exception {
        TbHistoricoLecturas tbHistoricoLecturas = null;
        Session session = null;
        try {
            session = Sesion.getSesionComercial();
            tbHistoricoLecturas = buscarLecturaSuministroOrigenPadronLecturas(session, numInscripcion, tbPeriodoPK);
        } finally {
            Sesion.cerrarSession(session);
        }

        return tbHistoricoLecturas;
    }

    private TbHistoricoLecturas buscarLecturaSuministroOrigenPadronLecturas(Session session, Long numInscripcion,
            TbPeriodoPK tbPeriodoPK) throws ExceptionAdministrarPadronLecturas {
        List<TbHistoricoLecturas> list = null;
        TbHistoricoLecturas tbHistoricoLecturas = null;
        Suministro suministro = administrarSuministroDAOLocal.buscarSuministroL(session, numInscripcion);
        if (suministro == null) {
            throw new ExceptionAdministrarPadronLecturas(
                    ExceptionAdministrarPadronLecturas.ErrorLevantaCritica.SUMINISTRO_NO_ENCONTRADO);
        }
        list = administrarPadronLecturasDAOLocal.buscarLecturaSuministroPeriodo(session, numInscripcion, tbPeriodoPK);
        if (list != null && !list.isEmpty()) {
            tbHistoricoLecturas = list.get(0);
        }
        return tbHistoricoLecturas;
    }

    private void ingresandoResultadoAccion(Session s, TbHistoricoLecturas tbHistoricoLecturas) {
        TbAccion tbAccion = new TbAccion();
        tbAccion.setFechaRegistro(tbHistoricoLecturas.getFechaLectura());
        tbAccion.setIdProvincia(tbHistoricoLecturas.getTbSuministro().getIdProvincia());
        tbAccion.setIdDistrito(tbHistoricoLecturas.getTbSuministro().getIdDistrito());
        tbAccion.setIdCiclo(tbHistoricoLecturas.getTbSuministro().getTbCiclo().getTbCicloPK().getIdCiclo());
        tbAccion.setIdPeriodoAnio(tbHistoricoLecturas.getTbPeriodo().getTbPeriodoPK().getIdPeriodoAnio());
        tbAccion.setIdPeriodoMes(tbHistoricoLecturas.getTbPeriodo().getTbPeriodoPK().getIdPeriodoMes());
        tbAccion.setIdUsuario(tbHistoricoLecturas.getIdUsuarioCorreccionLectura());
        tbAccion.setFechaEnvio(tbHistoricoLecturas.getFechaLectura());
        tbAccion.setCantidad(1);
        tbAccion.setFlagPorOcurrencia(Boolean.FALSE);
        tbAccion.setIdTipoServiceT(Parametro.IdTipoServiceT_CONTRATISTA.getVal());

        TbAccionCliente tbAccionCliente = new TbAccionCliente();
        tbAccionCliente.setTbSuministro(tbHistoricoLecturas.getTbSuministro());
        tbAccionCliente.setDireccion(tbHistoricoLecturas.getTbSuministro().getDireccionPredio());
        tbAccionCliente.setNombreCliente(tbHistoricoLecturas.getTbSuministro().getNombreTitularSuministro());
        tbAccionCliente.setIdMedidor(tbHistoricoLecturas.getIdMedidor());
        tbAccionCliente.setTbAccion(tbAccion);

        TbTipoClasificacionAccionArea tbTipoClasificacionAccionArea = s.createNativeQuery(
                "from TbTipoClasificacionAccionArea as o where o.tbTipoClasificacionAccionAreaPK.idAreaT =:IdAreaCas_Medicion "
                + "and o.tbTipoClasificacionAccionAreaPK.codTipoAccion =:IdTipoAccion_LecturaMedidor "
                + "and o.tbTipoClasificacionAccionAreaPK.idClasificacionAccionT ='GR'",
                TbTipoClasificacionAccionArea.class)
                .setParameter("IdAreaCas_Medicion", Parametro.IdAreaCas_Medicion.getInt())
                .setParameter("IdTipoAccion_LecturaMedidor", Parametro.IdTipoAccion_LecturaMedidor.getInt())
                .uniqueResultOptional()
                .orElse(null);

        tbAccion.setTbTipoClasificacionAccionArea(tbTipoClasificacionAccionArea);

        s.persist(tbAccion);
        tbAccionCliente.setIdAccion(tbAccion.getIdAccion());
        tbAccionCliente.setTbAccion(tbAccion);
        s.persist(tbAccionCliente);

        TbResultados tbResultados = new TbResultados();
        tbResultados.setFechaRegistro(tbHistoricoLecturas.getFechaLectura());
        tbResultados.setFechaEjecucion(tbHistoricoLecturas.getFechaLectura());
        tbResultados.setIdUsuario(tbHistoricoLecturas.getIdUsuarioCorreccionLectura());
        tbResultados.setFlagEjecutada(Boolean.TRUE);
        // Tiene observacion
        TbMedicionCodigos tbMedicionCodigos = null;
        if (tbHistoricoLecturas.getIdTipoObservacionT() != null && !tbHistoricoLecturas.getIdTipoObservacionT()
                .equals(Parametro.idTipoObservacion_SIN_OBSERVACION.getVal())) { // "-1")) {
            tbMedicionCodigos = s.createNamedQuery("TbMedicionCodigos.findById", TbMedicionCodigos.class)
                    .setParameter("id", Integer.parseInt(tbHistoricoLecturas.getIdTipoObservacionT()))
                    .uniqueResultOptional().orElse(null);

            if (tbMedicionCodigos != null && tbMedicionCodigos.getCodigoCas() != null) {
                TbTipoObservacion tbTipoObservacion = s
                        .createNamedQuery("TbTipoObservacion.findByCodTipoObservacion", TbTipoObservacion.class)
                        .setParameter("codTipoObservacion", tbMedicionCodigos.getCodigoCas()).uniqueResultOptional()
                        .orElse(null);

                tbResultados.setTbTipoObservacion(tbTipoObservacion);
            }
        }
        tbMedicionCodigos = null;
        // Tiene Impedimento
        if (tbHistoricoLecturas.getIdTipoImpedimentoT() != null && !tbHistoricoLecturas.getIdTipoImpedimentoT()
                .equals(Parametro.idTipoImpedimento_SIN_IMPEDIMENTO.getVal())) { // "-1")) {
            tbMedicionCodigos = s.createNamedQuery("TbMedicionCodigos.findById", TbMedicionCodigos.class)
                    .setParameter("id", Integer.parseInt(tbHistoricoLecturas.getIdTipoImpedimentoT()))
                    .uniqueResultOptional().orElse(null);

            if (tbMedicionCodigos != null && tbMedicionCodigos.getCodigoCas() != null) {
                TbTipoObservacion tbTipoObservacion = s
                        .createNamedQuery("TbTipoObservacion.findByCodTipoObservacion", TbTipoObservacion.class)
                        .setParameter("codTipoObservacion", tbMedicionCodigos.getCodigoCas()).uniqueResultOptional()
                        .orElse(null);

                tbResultados.setTbTipoObservacion(tbTipoObservacion);
                tbResultados.setFlagEjecutada(Boolean.FALSE);
            }
        }
        tbResultados.setIdAccion(tbAccion.getIdAccion());
        tbResultados.setTbAccion(tbAccion);
        s.persist(tbResultados);
    }

    @Override
    public DataInformeConsumoAtipico buscarDataInformeConsumoAtipicoOficioIdentificacion(String idTipoInformeT,
            String idAreaResponsableT, long numInscripcion, int mes, int anio) throws ExceptionComercial, Exception {
        Session s = null;
        DataInformeConsumoAtipico dataInformeConsumoAtipico;
        TbConsumosAtipicosPeriodo tbConsumosAtipicosPeriodo;
        TbIdentificacionConsumoAtipico tbIdentificacionConsumoAtipico;
        try {
            s = Sesion.getSesionComercial();
            // BUSCAMOS SI SE REGISTRO IDENTIFICACION E INVESTIGACION
            tbIdentificacionConsumoAtipico = s
                    .createQuery(
                            "FROM TbIdentificacionConsumoAtipico t " + "WHERE t.numInscripcion = :numInscripcion "
                                    + "AND t.idPeriodoAnio = :anio " + "AND t.idPeriodoMes = :mes "
                                    + "AND t.idTipoInformeAtipicoT = :idTipoInformeT "
                                    + "AND t.idAreaResponsableT = :idAreaResponsableT",
                            TbIdentificacionConsumoAtipico.class)
                    .setParameter("numInscripcion", numInscripcion).setParameter("anio", anio).setParameter("mes", mes)
                    .setParameter("idTipoInformeT", idTipoInformeT)
                    .setParameter("idAreaResponsableT", idAreaResponsableT).uniqueResultOptional().orElse(null);

            if (tbIdentificacionConsumoAtipico != null) {
                throw new ExceptionComercial(
                        "YA SE REGISTRÓ IDENTIFICACIÓN E INVESTIGACIÓN DE CONSUMO ATÍPICO DE SUMINISTRO Nro "
                                + numInscripcion + " EN EL PERIODO " + mes + " " + anio);
            }

            // BUSCAMOS LECTURA CRITICADA ATIPICA
            tbConsumosAtipicosPeriodo = s
                    .createQuery(
                            "FROM TbConsumosAtipicosPeriodo t " + "WHERE t.numInscripcion = :numInscripcion "
                                    + "AND t.idPeriodoAnio = :anio " + "AND t.idPeriodoMes = :mes",
                            TbConsumosAtipicosPeriodo.class)
                    .setParameter("numInscripcion", numInscripcion).setParameter("anio", anio).setParameter("mes", mes)
                    .uniqueResultOptional().orElse(null);

            if (tbConsumosAtipicosPeriodo == null
                    || (Boolean.FALSE.equals(tbConsumosAtipicosPeriodo.getFlagAtipica())
                            && tbConsumosAtipicosPeriodo.getLecturaAnterior() == null)
                    || (Boolean.FALSE.equals(tbConsumosAtipicosPeriodo.getFlagAtipica())
                            && tbConsumosAtipicosPeriodo.getLecturaPrimera() != null && tbConsumosAtipicosPeriodo
                                    .getLecturaPrimera().equals(tbConsumosAtipicosPeriodo.getLecturaFinal()))) {
                throw new ExceptionComercial("NO SE DETECTÓ LECTURA ATÍPICA DEL SUMINISTRO Nro " + numInscripcion
                        + " EN EL PERIODO " + mes + " " + anio);
            }

            // BUSCAMOS DATOS DE CONSUMO ATÍPICO
            dataInformeConsumoAtipico = administrarPadronLecturasDAOLocal.buscarDataParaInformeConsumoAtipicoOficio(s,
                    numInscripcion, mes, anio);

            // Buscamos que no haya tenido un mes procedimiento valido (esto sigue siendo
            // funcion SQL nativa)
            Boolean flagExisteMesProcesoValido = s
                    .createNativeQuery("select * from f_existe_mes_proceso_valido_consumo_atipico(:numInscripcion,:mes,:anio);",
                            Boolean.class)
                    .setParameter("numInscripcion", numInscripcion)
                    .setParameter("mes", mes)
                    .setParameter("anio", anio)
                    .uniqueResultOptional()
                    .orElse(null);
            dataInformeConsumoAtipico.setFlagTuvoMesProcedimientoValido(flagExisteMesProcesoValido);

            if (Boolean.TRUE.equals(flagExisteMesProcesoValido)) {
              
                String mesesProcesoValido = s
                        .createNativeQuery("select * from f_meses_proceso_valido_consumo_atipico(:numInscripcion,:mes,:anio);", String.class)
                        .setParameter("numInscripcion", numInscripcion)
                        .setParameter("mes", mes)
                        .setParameter("anio", anio)
                        .uniqueResultOptional()
                        .orElse(null);
                
                dataInformeConsumoAtipico.setMesProcedimientoValido(mesesProcesoValido);
            }
        } finally {
            Sesion.cerrarSession(s);
        }
        return dataInformeConsumoAtipico;
    }

    @Override
    public void guardarIdentificacionInvestConsumoAtipico(DataInformeConsumoAtipico dataInformeConsumoAtipico)
            throws ExceptionComercial, Exception {
        Session s = null;
        TbConsumosAtipicosPeriodo tbConsumosAtipicosPeriodo;
        TbIdentificacionConsumoAtipico tbIdentificacionConsumoAtipico;
        TbIdentificacionConsumoAtipico tbIdentificacionConsumoAtipicoOld;
        List<TbIdentificacionConsumoAtipicoHistoricoConsumos> listaTbIdentificacionConsumoAtipicoHistoricoConsumos;
        try {
            s = Sesion.getSesionComercial();

            // Migrado: Buscar TbConsumosAtipicosPeriodo por JPQL
            tbConsumosAtipicosPeriodo = s.createQuery(
                    "FROM TbConsumosAtipicosPeriodo t WHERE t.numInscripcion = :numInscripcion AND t.idPeriodoAnio = :idPeriodoAnio AND t.idPeriodoMes = :idPeriodoMes",
                    TbConsumosAtipicosPeriodo.class)
                    .setParameter("numInscripcion", dataInformeConsumoAtipico.getNumInscripcion().longValue())
                    .setParameter("idPeriodoAnio", dataInformeConsumoAtipico.getIdPeriodoAnio())
                    .setParameter("idPeriodoMes", dataInformeConsumoAtipico.getIdPeriodoMes()).uniqueResultOptional()
                    .orElse(null);

            if (tbConsumosAtipicosPeriodo == null) {
                throw new ExceptionComercial("NO SE ENCONTRÓ CONSUMO ATÍPICO DE SUMINISTRO Nro "
                        + dataInformeConsumoAtipico.getNumInscripcion() + " EN EL PERIODO "
                        + dataInformeConsumoAtipico.getIdPeriodoMes() + " "
                        + dataInformeConsumoAtipico.getIdPeriodoAnio());
            }

            Date now = Calendar.getInstance().getTime();
            tbIdentificacionConsumoAtipico = new TbIdentificacionConsumoAtipico();

            // Migrado: Buscar TbIdentificacionConsumoAtipico por JPQL
            tbIdentificacionConsumoAtipicoOld = s.createQuery(
                    "FROM TbIdentificacionConsumoAtipico t WHERE t.numInscripcion = :numInscripcion AND t.idPeriodoAnio = :idPeriodoAnio AND t.idPeriodoMes = :idPeriodoMes AND t.idTipoInformeAtipicoT = :idTipoInformeAtipicoT AND t.idAreaResponsableT = :idAreaResponsableT",
                    TbIdentificacionConsumoAtipico.class)
                    .setParameter("numInscripcion", dataInformeConsumoAtipico.getNumInscripcion().longValue())
                    .setParameter("idPeriodoAnio", dataInformeConsumoAtipico.getIdPeriodoAnio())
                    .setParameter("idPeriodoMes", dataInformeConsumoAtipico.getIdPeriodoMes())
                    .setParameter("idTipoInformeAtipicoT", dataInformeConsumoAtipico.getIdTipoInformeAtipicoT())
                    .setParameter("idAreaResponsableT", dataInformeConsumoAtipico.getIdAreaResponsableT())
                    .uniqueResultOptional().orElse(null);

            if (tbIdentificacionConsumoAtipicoOld != null) {
                throw new ExceptionComercial(
                        "YA SE REGISTRÓ IDENTIFICACIÓN E INVESTIGACIÓN DE CONSUMO ATÍPICO DE SUMINISTRO Nro "
                                + dataInformeConsumoAtipico.getNumInscripcion() + " EN EL PERIODO "
                                + dataInformeConsumoAtipico.getIdPeriodoMes() + " "
                                + dataInformeConsumoAtipico.getIdPeriodoAnio());
            }

            // Migrado: Buscar TbHistoricoPromedioSuministro por JPQL si corresponde
            if (tbConsumosAtipicosPeriodo.getFlagMesesGuardados() != null
                    && !tbConsumosAtipicosPeriodo.getFlagMesesGuardados()) {
                TbHistoricoPromedioSuministro tbHistoricoPromedioSuministro = s.createQuery(
                        "FROM TbHistoricoPromedioSuministro t WHERE t.numInscripcion = :numInscripcion AND t.idPeriodoAnio = :idPeriodoAnio AND t.idPeriodoMes = :idPeriodoMes",
                        TbHistoricoPromedioSuministro.class)
                        .setParameter("numInscripcion", dataInformeConsumoAtipico.getNumInscripcion().longValue())
                        .setParameter("idPeriodoAnio", dataInformeConsumoAtipico.getIdPeriodoAnio())
                        .setParameter("idPeriodoMes", dataInformeConsumoAtipico.getIdPeriodoMes()).setMaxResults(1)
                        .uniqueResultOptional().orElse(null);
                if (tbHistoricoPromedioSuministro != null) {
                    TbPromedioDetalleConsumoAtipico tbPromedioDetalleConsumoAtipico = null;
                    Collection<TbHistoricoPromedioSuministroDetalle> listaDetalle = tbHistoricoPromedioSuministro
                            .getTbHistoricoPromedioSuministroDetalleCollection();
                    for (TbHistoricoPromedioSuministroDetalle detalle : listaDetalle) {
                        tbPromedioDetalleConsumoAtipico = new TbPromedioDetalleConsumoAtipico();
                        tbPromedioDetalleConsumoAtipico.setIdCorrConsumoAtipicoPeriodo(
                                tbConsumosAtipicosPeriodo.getIdCorrConsumosAtipicosPeriodo());
                        tbPromedioDetalleConsumoAtipico.setIdTipoPromedioGuardadoT("2");
                        tbPromedioDetalleConsumoAtipico.setIdPeriodoAnio(detalle.getIdPeriodoAnio());
                        tbPromedioDetalleConsumoAtipico.setIdPeriodoMes(detalle.getIdPeriodoMes());
                        tbPromedioDetalleConsumoAtipico.setConsumo(detalle.getConsumo());
                        tbPromedioDetalleConsumoAtipico.setOrdenConsumoDiferenciaLecturaValida(
                                detalle.getOrdenConsumoDiferenciaLecturaValida());
                        tbPromedioDetalleConsumoAtipico.setIdUsuarioRegistro(servicioUsuario.getDniUsuario());
                        tbPromedioDetalleConsumoAtipico.setFechaRegistro(now);
                        s.persist(tbPromedioDetalleConsumoAtipico);
                    }
                }
            }

            // Resto de logica de persistencia igual que en tu código original...
            tbIdentificacionConsumoAtipico
                    .setIdTipoInformeAtipicoT(dataInformeConsumoAtipico.getIdTipoInformeAtipicoT());
            tbIdentificacionConsumoAtipico.setIdAreaResponsableT(dataInformeConsumoAtipico.getIdAreaResponsableT());
            tbIdentificacionConsumoAtipico.setNumInscripcion(dataInformeConsumoAtipico.getNumInscripcion().longValue());
            tbIdentificacionConsumoAtipico.setUnidadesDomestica1(dataInformeConsumoAtipico.getUnidadesDomestica1());
            tbIdentificacionConsumoAtipico.setUnidadesDomestica2(dataInformeConsumoAtipico.getUnidadesDomestica2());
            tbIdentificacionConsumoAtipico.setUnidadesComerciales(dataInformeConsumoAtipico.getUnidadesComerciales());
            tbIdentificacionConsumoAtipico.setUnidadesIndustrial(dataInformeConsumoAtipico.getUnidadesIndustrial());
            tbIdentificacionConsumoAtipico.setUnidadesEstatal(dataInformeConsumoAtipico.getUnidadesEstatal());
            tbIdentificacionConsumoAtipico.setUnidadesSocial(dataInformeConsumoAtipico.getUnidadesSocial());
            tbIdentificacionConsumoAtipico.setIdUsuarioRegistro(servicioUsuario.getDniUsuario());
            tbIdentificacionConsumoAtipico.setFechaRegistro(now);
            tbIdentificacionConsumoAtipico.setIdPeriodoMes(dataInformeConsumoAtipico.getIdPeriodoMes());
            tbIdentificacionConsumoAtipico.setIdPeriodoAnio(dataInformeConsumoAtipico.getIdPeriodoAnio());
            tbIdentificacionConsumoAtipico.setPromedioValido(dataInformeConsumoAtipico.getPromedioValido());
            tbIdentificacionConsumoAtipico.setSumaConsumoAsignado(dataInformeConsumoAtipico.getSumaConsumoAsignado());
            tbIdentificacionConsumoAtipico.setObservaciones(dataInformeConsumoAtipico.getObservaciones());
            tbIdentificacionConsumoAtipico.setFechaDeterminacionConsumoAtipico(
                    new Fecha(dataInformeConsumoAtipico.getFechaDeterminacionConsumoAtipico()).getDate());
            tbIdentificacionConsumoAtipico.setFechaVerificacionConsumoAtipico(
                    new Fecha(dataInformeConsumoAtipico.getFechaVerificacionConsumoAtipico()).getDate());
            tbIdentificacionConsumoAtipico
                    .setIdConclusionConsumoAtipicoT(dataInformeConsumoAtipico.getIdConclusionConsumoAtipicoT());
            tbIdentificacionConsumoAtipico.setFechaVerificacionConsumoAtipicoMostrada(
                    new Fecha(dataInformeConsumoAtipico.getFechaVerificacionConsumoAtipicoMostrada()).getDate());
            tbIdentificacionConsumoAtipico
                    .setLecturaFinalLevantadaModificada(dataInformeConsumoAtipico.getLecturaFinalLevantadaModificada());
            tbIdentificacionConsumoAtipico
                    .setLecturaInicialCriticada(dataInformeConsumoAtipico.getLecturaInicialCriticada());
            tbIdentificacionConsumoAtipico
                    .setLecturaFinalLevantada(dataInformeConsumoAtipico.getLecturaFinalLevantada());
            tbIdentificacionConsumoAtipico
                    .setFlagConsumoAtipicoInicial(dataInformeConsumoAtipico.getFlagAtipicaInicial());
            tbIdentificacionConsumoAtipico.setFlagConsumoAtipicoFinal(dataInformeConsumoAtipico.getFlagAtipica());
            tbIdentificacionConsumoAtipico.setMesesTomados(dataInformeConsumoAtipico.getMesesParaPromedio());
            tbIdentificacionConsumoAtipico
                    .setFlagTuvoMesProcedimientoValido(dataInformeConsumoAtipico.getFlagTuvoMesProcedimientoValido());
            tbIdentificacionConsumoAtipico
                    .setMesProcedimientoValido(dataInformeConsumoAtipico.getMesProcedimientoValido());

            List<DataHistoricoConsumoAtipico> listaHistorico = dataInformeConsumoAtipico
                    .getListaDataHistoricoConsumoAtipico();
            listaTbIdentificacionConsumoAtipicoHistoricoConsumos = new ArrayList<>();
            for (DataHistoricoConsumoAtipico mesHistorico : listaHistorico) {
                TbIdentificacionConsumoAtipicoHistoricoConsumos tbIdentificacionConsumoAtipicoHistoricoConsumos = new TbIdentificacionConsumoAtipicoHistoricoConsumos();
                tbIdentificacionConsumoAtipicoHistoricoConsumos
                        .setIdTipoPeriodoHistoricoT(mesHistorico.getIdTipoPeriodoHistoricoT());
                tbIdentificacionConsumoAtipicoHistoricoConsumos.setIdPeriodoMes(mesHistorico.getIdPeriodoMes());
                tbIdentificacionConsumoAtipicoHistoricoConsumos.setIdPeriodoAnio(mesHistorico.getIdPeriodoAnio());
                tbIdentificacionConsumoAtipicoHistoricoConsumos.setIdOrigenConsumoT(mesHistorico.getIdOrigenConsumoT());
                tbIdentificacionConsumoAtipicoHistoricoConsumos.setVolumenFacturado(mesHistorico.getVolumenFacturado());
                tbIdentificacionConsumoAtipicoHistoricoConsumos.setFlagReclamado(mesHistorico.getFlagReclamado());
                tbIdentificacionConsumoAtipicoHistoricoConsumos
                        .setFlagRefacturadoNota(mesHistorico.getFlagRefacturadoNota());
                tbIdentificacionConsumoAtipicoHistoricoConsumos
                        .setFlagRefacturadoPrefacturacion(mesHistorico.getFlagRefacturadoPrefacturacion());
                tbIdentificacionConsumoAtipicoHistoricoConsumos
                        .setIdCorrReclamo((BigInteger.ZERO.equals(mesHistorico.getIdCorrReclamo()) ? null
                                : mesHistorico.getIdCorrReclamo().longValue()));
                tbIdentificacionConsumoAtipicoHistoricoConsumos
                        .setIdCorrIdentificacionConsumoAtipico(tbIdentificacionConsumoAtipico);
                listaTbIdentificacionConsumoAtipicoHistoricoConsumos
                        .add(tbIdentificacionConsumoAtipicoHistoricoConsumos);
            }
            tbIdentificacionConsumoAtipico.setTbIdentificacionConsumoAtipicoHistoricoConsumosList(
                    listaTbIdentificacionConsumoAtipicoHistoricoConsumos);

            s.persist(tbIdentificacionConsumoAtipico);
            s.flush();
            tbConsumosAtipicosPeriodo
                    .setIdCorrIdentificacion(tbIdentificacionConsumoAtipico.getIdCorrIdentificacionConsumoAtipico());

            tbConsumosAtipicosPeriodo.setFlagAtipica(tbIdentificacionConsumoAtipico.getFlagConsumoAtipicoFinal());
            tbConsumosAtipicosPeriodo
                    .setFlagCambioConsumoAtipico(!tbIdentificacionConsumoAtipico.getFlagConsumoAtipicoFinal()
                            .equals(tbIdentificacionConsumoAtipico.getFlagConsumoAtipicoInicial()));
            s.merge(tbConsumosAtipicosPeriodo);
            dataInformeConsumoAtipico.setIdCorrIdentificacionConsumoAtipico(
                    BigInteger.valueOf(tbIdentificacionConsumoAtipico.getIdCorrIdentificacionConsumoAtipico()));
            s.flush();
        } finally {
            Sesion.cerrarSession(s);
        }
    }

    @Override
    public DataInformeConsumoAtipico buscarDataConsumoAtipicoNotificar(String idTipoInformeT, String idAreaResponsableT,
            Long numInscripcion, Integer mes, Integer anio, Parametro idTipoDocumentoNotificarT)
            throws ExceptionComercial, Exception {
        Session s = null;
        DataInformeConsumoAtipico dataInformeConsumoAtipico;
        TbConsumosAtipicosPeriodo tbConsumosAtipicosPeriodo;
        try {
            s = Sesion.getSesionComercial();
            // BUSCAMOS LECTURA CRITICADA ATIPICA usando JPQL
            tbConsumosAtipicosPeriodo = s.createQuery(
                    "FROM TbConsumosAtipicosPeriodo t WHERE t.numInscripcion = :numInscripcion AND t.idPeriodoAnio = :anio AND t.idPeriodoMes = :mes AND t.flagAtipica = :flagAtipica",
                    TbConsumosAtipicosPeriodo.class).setParameter("numInscripcion", numInscripcion)
                    .setParameter("anio", anio).setParameter("mes", mes).setParameter("flagAtipica", Boolean.TRUE)
                    .uniqueResultOptional().orElse(null);

            if (tbConsumosAtipicosPeriodo == null) {
                throw new ExceptionComercial("NO SE ENCONTRÓ LECTURA ATÍPICA DEL SUMINISTRO Nro " + numInscripcion
                        + " EN EL PERIODO " + mes + " " + anio);
            }

            // BUSCAMOS DATOS DE CONSUMO ATÍPICO
            dataInformeConsumoAtipico = administrarPadronLecturasDAOLocal.buscarDataParaInformeConsumoAtipicoOficio(s,
                    numInscripcion, mes, anio);
        } finally {
            Sesion.cerrarSession(s);
        }
        return dataInformeConsumoAtipico;
    }

    @Override
    public DataInformeConsumoAtipico buscarDataConsumoAtipicoInspeccion(String idTipoInformeT,
            String idAreaResponsableT, Long numInscripcion, Integer mes, Integer anio)
            throws ExceptionComercial, Exception {
        Session s = null;
        DataInformeConsumoAtipico dataInformeConsumoAtipico;
        TbConsumosAtipicosPeriodo tbConsumosAtipicosPeriodo;
        try {
            s = Sesion.getSesionComercial();
            // BUSCAMOS LECTURA CRITICADA ATIPICA usando JPQL
            tbConsumosAtipicosPeriodo = s.createQuery(
                    "FROM TbConsumosAtipicosPeriodo t WHERE t.numInscripcion = :numInscripcion AND t.idPeriodoAnio = :anio AND t.idPeriodoMes = :mes AND t.flagAtipica = :flagAtipica",
                    TbConsumosAtipicosPeriodo.class).setParameter("numInscripcion", numInscripcion)
                    .setParameter("anio", anio).setParameter("mes", mes).setParameter("flagAtipica", Boolean.TRUE)
                    .uniqueResultOptional().orElse(null);

            if (tbConsumosAtipicosPeriodo == null) {
                throw new ExceptionComercial("NO SE ENCONTRÓ LECTURA ATÍPICA DEL SUMINISTRO Nro " + numInscripcion
                        + " EN EL PERIODO " + mes + " " + anio);
            }

            // BUSCAMOS DATOS DE CONSUMO ATÍPICO
            dataInformeConsumoAtipico = administrarPadronLecturasDAOLocal.buscarDataDeInformeConsumoAtipicoOficio(s,
                    numInscripcion, mes, anio);
        } finally {
            Sesion.cerrarSession(s);
        }
        return dataInformeConsumoAtipico;
    }

    @Override
    public void guardarInspeccionesConsumoAtipico(DataInspeccionConsumoAtipico dataInspeccionConsumoAtipico)
            throws ExceptionComercial, Exception {
        Session s = null;
        TbConsumoAtipicoInspeccionInterna tbConsumoAtipicoInspeccionInterna;
        TbConsumoAtipicoInspeccionExterna tbConsumoAtipicoInspeccionExterna;
        DataInspeccionInternaConsumoAtipico inspeccionInterna;
        DataInspeccionExternaConsumoAtipico inspeccionExterna;
        TbConsumosAtipicosPeriodo tbConsumosAtipicosPeriodo;
        try {
            s = Sesion.getSesionComercial();
            Date now = Calendar.getInstance().getTime();
            // Migrado a JPQL
            tbConsumosAtipicosPeriodo = s.createQuery(
                    "FROM TbConsumosAtipicosPeriodo t WHERE t.numInscripcion = :numInscripcion AND t.idPeriodoAnio = :idPeriodoAnio AND t.idPeriodoMes = :idPeriodoMes AND t.flagAtipica = :flagAtipica",
                    TbConsumosAtipicosPeriodo.class)
                    .setParameter("numInscripcion", dataInspeccionConsumoAtipico.getNumInscripcion())
                    .setParameter("idPeriodoAnio", dataInspeccionConsumoAtipico.getIdPeriodoAnio())
                    .setParameter("idPeriodoMes", dataInspeccionConsumoAtipico.getIdPeriodoMes())
                    .setParameter("flagAtipica", Boolean.TRUE).uniqueResultOptional().orElse(null);
            if (tbConsumosAtipicosPeriodo == null) {
                throw new ExceptionComercial("NO SE DETECTÓ LECTURA ATÍPICA DEL SUMINISTRO Nro "
                        + dataInspeccionConsumoAtipico.getNumInscripcion() + " EN EL PERIODO "
                        + dataInspeccionConsumoAtipico.getIdPeriodoMes() + " "
                        + dataInspeccionConsumoAtipico.getIdPeriodoAnio());
            }
            inspeccionInterna = dataInspeccionConsumoAtipico.getDataInspeccionInternaConsumoAtipico();
            tbConsumoAtipicoInspeccionInterna = new TbConsumoAtipicoInspeccionInterna();

            tbConsumoAtipicoInspeccionInterna
                    .setIdTipoInspeccionConsumoAtipicoT(inspeccionInterna.getIdTipoInspeccionConsumoAtipicoT());
            tbConsumoAtipicoInspeccionInterna.setFecha(
                    inspeccionInterna.getFlagInspeccionRealizada() ? new Fecha(inspeccionInterna.getFecha()).getDate()
                            : null);
            tbConsumoAtipicoInspeccionInterna.setHoraInicio(inspeccionInterna.getHoraInicio() != null
                    ? Fecha.getTimeFromHourString(inspeccionInterna.getHoraInicio())
                    : null);
            tbConsumoAtipicoInspeccionInterna.setHoraFin(
                    inspeccionInterna.getHoraFin() != null ? Fecha.getTimeFromHourString(inspeccionInterna.getHoraFin())
                            : null);
            tbConsumoAtipicoInspeccionInterna.setNumActa(inspeccionInterna.getNumActa());
            tbConsumoAtipicoInspeccionInterna.setBuenoInodoro(inspeccionInterna.getBuenoInodoro());
            tbConsumoAtipicoInspeccionInterna.setBuenoLavatorio(inspeccionInterna.getBuenoLavatorio());
            tbConsumoAtipicoInspeccionInterna.setBuenoDucha(inspeccionInterna.getBuenoDucha());
            tbConsumoAtipicoInspeccionInterna.setBuenoUrinario(inspeccionInterna.getBuenoUrinario());
            tbConsumoAtipicoInspeccionInterna.setBuenoBidet(inspeccionInterna.getBuenoBidet());
            tbConsumoAtipicoInspeccionInterna.setBuenoGrifo(inspeccionInterna.getBuenoGrifo());
            tbConsumoAtipicoInspeccionInterna.setBuenoCisterna(inspeccionInterna.getBuenoCisterna());
            tbConsumoAtipicoInspeccionInterna.setBuenoTanque(inspeccionInterna.getBuenoTanque());
            tbConsumoAtipicoInspeccionInterna.setBuenoPiscina(inspeccionInterna.getBuenoPiscina());
            tbConsumoAtipicoInspeccionInterna.setConFugaInodoro(inspeccionInterna.getConFugaInodoro());
            tbConsumoAtipicoInspeccionInterna.setConFugaLavatorio(inspeccionInterna.getConFugaLavatorio());
            tbConsumoAtipicoInspeccionInterna.setConFugaDucha(inspeccionInterna.getConFugaDucha());
            tbConsumoAtipicoInspeccionInterna.setConFugaUrinario(inspeccionInterna.getConFugaUrinario());
            tbConsumoAtipicoInspeccionInterna.setConFugaBidet(inspeccionInterna.getConFugaBidet());
            tbConsumoAtipicoInspeccionInterna.setConFugaGrifo(inspeccionInterna.getConFugaGrifo());
            tbConsumoAtipicoInspeccionInterna.setConFugaCisterna(inspeccionInterna.getConFugaCisterna());
            tbConsumoAtipicoInspeccionInterna.setConFugaTanque(inspeccionInterna.getConFugaTanque());
            tbConsumoAtipicoInspeccionInterna.setConFugaPiscina(inspeccionInterna.getConFugaPiscina());
            tbConsumoAtipicoInspeccionInterna.setReparadoInodoro(inspeccionInterna.getReparadoInodoro());
            tbConsumoAtipicoInspeccionInterna.setReparadoLavatorio(inspeccionInterna.getReparadoLavatorio());
            tbConsumoAtipicoInspeccionInterna.setReparadoDucha(inspeccionInterna.getReparadoDucha());
            tbConsumoAtipicoInspeccionInterna.setReparadoUrinario(inspeccionInterna.getReparadoUrinario());
            tbConsumoAtipicoInspeccionInterna.setReparadoBidet(inspeccionInterna.getReparadoBidet());
            tbConsumoAtipicoInspeccionInterna.setReparadoGrifo(inspeccionInterna.getReparadoGrifo());
            tbConsumoAtipicoInspeccionInterna.setReparadoCisterna(inspeccionInterna.getReparadoCisterna());
            tbConsumoAtipicoInspeccionInterna.setReparadoTanque(inspeccionInterna.getReparadoTanque());
            tbConsumoAtipicoInspeccionInterna.setReparadoPiscina(inspeccionInterna.getReparadoPiscina());
            tbConsumoAtipicoInspeccionInterna.setClausuradoInodoro(inspeccionInterna.getClausuradoInodoro());
            tbConsumoAtipicoInspeccionInterna.setClausuradoLavatorio(inspeccionInterna.getClausuradoLavatorio());
            tbConsumoAtipicoInspeccionInterna.setClausuradoDucha(inspeccionInterna.getClausuradoDucha());
            tbConsumoAtipicoInspeccionInterna.setClausuradoUrinario(inspeccionInterna.getClausuradoUrinario());
            tbConsumoAtipicoInspeccionInterna.setClausuradoBidet(inspeccionInterna.getClausuradoBidet());
            tbConsumoAtipicoInspeccionInterna.setClausuradoGrifo(inspeccionInterna.getClausuradoGrifo());
            tbConsumoAtipicoInspeccionInterna.setClausuradoCisterna(inspeccionInterna.getClausuradoCisterna());
            tbConsumoAtipicoInspeccionInterna.setClausuradoTanque(inspeccionInterna.getClausuradoTanque());
            tbConsumoAtipicoInspeccionInterna.setClausuradoPiscina(inspeccionInterna.getClausuradoPiscina());
            if (Parametro.idTipoInspeccionConsumoAtipico_INSPECCION_INTERNA_EXTERNA.equals(Parametro
                    .getTipoInspeccionConsumoAtipico(inspeccionInterna.getIdTipoInspeccionConsumoAtipicoT()))) {
                tbConsumoAtipicoInspeccionInterna.setFlagFugasVisibles(
                        inspeccionInterna.getFlagInspeccionRealizada() ? inspeccionInterna.getFlagFugasVisibles()
                                : null);
                tbConsumoAtipicoInspeccionInterna.setFlagFugasNoVisibles(
                        inspeccionInterna.getFlagInspeccionRealizada() ? inspeccionInterna.getFlagFugasNoVisibles()
                                : null);
            } else {
                tbConsumoAtipicoInspeccionInterna.setFlagFugasReparadas(
                        inspeccionInterna.getFlagInspeccionRealizada() ? inspeccionInterna.getFlagFugasReparadas()
                                : null);
            }
            tbConsumoAtipicoInspeccionInterna
                    .setFlagInspeccionRealizada(inspeccionInterna.getFlagInspeccionRealizada());
            tbConsumoAtipicoInspeccionInterna.setFlagCausaTitular(
                    inspeccionInterna.getFlagInspeccionRealizada() ? null : inspeccionInterna.getFlagCausaTitular());
            tbConsumoAtipicoInspeccionInterna.setFlagCausaEps(
                    inspeccionInterna.getFlagInspeccionRealizada() ? null : inspeccionInterna.getFlagCausaEps());
            tbConsumoAtipicoInspeccionInterna.setObservaciones(inspeccionInterna.getObservaciones());
            tbConsumoAtipicoInspeccionInterna.setIdUsuarioRegistro(servicioUsuario.getDniUsuario());
            tbConsumoAtipicoInspeccionInterna.setFechaRegistro(now);
            s.persist(tbConsumoAtipicoInspeccionInterna);
            s.flush();

            inspeccionExterna = dataInspeccionConsumoAtipico.getDataInspeccionExternaConsumoAtipico();
            tbConsumoAtipicoInspeccionExterna = new TbConsumoAtipicoInspeccionExterna();
            tbConsumoAtipicoInspeccionExterna
                    .setIdTipoInspeccionConsumoAtipicoT(inspeccionExterna.getIdTipoInspeccionConsumoAtipicoT());
            tbConsumoAtipicoInspeccionExterna.setFecha(
                    inspeccionExterna.getFlagInspeccionRealizada() ? new Fecha(inspeccionExterna.getFecha()).getDate()
                            : null);
            tbConsumoAtipicoInspeccionExterna.setHoraInicio(inspeccionExterna.getHoraInicio() != null
                    ? Fecha.getTimeFromHourString(inspeccionExterna.getHoraInicio())
                    : null);
            tbConsumoAtipicoInspeccionExterna.setHoraFin(
                    inspeccionExterna.getHoraFin() != null ? Fecha.getTimeFromHourString(inspeccionExterna.getHoraFin())
                            : null);
            tbConsumoAtipicoInspeccionExterna.setNumActa(inspeccionExterna.getNumActa());
            tbConsumoAtipicoInspeccionExterna
                    .setFlagInspeccionRealizada(inspeccionExterna.getFlagInspeccionRealizada());
            if (Parametro.idTipoInspeccionConsumoAtipico_INSPECCION_INTERNA_EXTERNA.equals(Parametro
                    .getTipoInspeccionConsumoAtipico(inspeccionInterna.getIdTipoInspeccionConsumoAtipicoT()))) {
                tbConsumoAtipicoInspeccionExterna.setFlagFugaCaja(inspeccionExterna.getFlagFugaCaja());
                if (inspeccionExterna.getFlagFugaCaja()) {
                    tbConsumoAtipicoInspeccionExterna
                            .setFlagFugaCajaAntesMedidor(inspeccionExterna.getFlagFugaCajaAntesMedidor());
                    tbConsumoAtipicoInspeccionExterna
                            .setFlagFugaCajaDespuesMedidor(inspeccionExterna.getFlagFugaCajaDespuesMedidor());
                }
            }
            tbConsumoAtipicoInspeccionExterna.setFlagCausaTitular(
                    inspeccionExterna.getFlagInspeccionRealizada() ? null : inspeccionExterna.getFlagCausaTitular());
            tbConsumoAtipicoInspeccionExterna.setFlagCausaEps(
                    inspeccionExterna.getFlagInspeccionRealizada() ? null : inspeccionExterna.getFlagCausaEps());
            tbConsumoAtipicoInspeccionExterna.setObservaciones(inspeccionExterna.getObservaciones());
            tbConsumoAtipicoInspeccionExterna.setIdUsuarioRegistro(servicioUsuario.getDniUsuario());
            tbConsumoAtipicoInspeccionExterna.setFechaRegistro(now);
            s.persist(tbConsumoAtipicoInspeccionExterna);
            s.flush();

            if (Parametro.idTipoInspeccionConsumoAtipico_INSPECCION_INTERNA_EXTERNA.equals(Parametro
                    .getTipoInspeccionConsumoAtipico(inspeccionInterna.getIdTipoInspeccionConsumoAtipicoT()))) {
                tbConsumosAtipicosPeriodo.setIdCorrInspeccionInterna(
                        tbConsumoAtipicoInspeccionInterna.getIdCorrConsumoAtipicoInspeccionInterna());
                tbConsumosAtipicosPeriodo.setIdCorrInspeccionExterna(
                        tbConsumoAtipicoInspeccionExterna.getIdCorrConsumoAtipicoInspeccionExterna());
            } else {
                tbConsumosAtipicosPeriodo.setIdCorrInspeccionInternaReparacion(
                        tbConsumoAtipicoInspeccionInterna.getIdCorrConsumoAtipicoInspeccionInterna());
                tbConsumosAtipicosPeriodo.setIdCorrInspeccionExternaReparacion(
                        tbConsumoAtipicoInspeccionExterna.getIdCorrConsumoAtipicoInspeccionExterna());
            }
            s.merge(tbConsumosAtipicosPeriodo);
            s.flush();
        } finally {
            Sesion.cerrarSession(s);
        }
    }

    @Override
    public DataInformeConsumoAtipico buscarDataConsumoAtipicoDecision(String idTipoInformeT, String idAreaResponsableT,
            Long numInscripcion, Integer mes, Integer anio) throws ExceptionComercial, Exception {
        Session s = null;
        DataInformeConsumoAtipico dataInformeConsumoAtipico;
        TbConsumosAtipicosPeriodo tbConsumosAtipicosPeriodo;
        String mensaje = "";
        try {
            s = Sesion.getSesionComercial();
            // BUSCAMOS LECTURA CRITICADA ATIPICA usando JPQL
            tbConsumosAtipicosPeriodo = s.createQuery(
                    "FROM TbConsumosAtipicosPeriodo t WHERE t.numInscripcion = :numInscripcion AND t.idPeriodoAnio = :anio AND t.idPeriodoMes = :mes AND t.flagAtipica = :flagAtipica",
                    TbConsumosAtipicosPeriodo.class).setParameter("numInscripcion", numInscripcion)
                    .setParameter("anio", anio).setParameter("mes", mes).setParameter("flagAtipica", Boolean.TRUE)
                    .uniqueResultOptional().orElse(null);

            if (tbConsumosAtipicosPeriodo == null) {
                throw new ExceptionComercial("NO SE ENCONTRÓ LECTURA ATÍPICA DEL SUMINISTRO Nro " + numInscripcion
                        + " EN EL PERIODO " + mes + " " + anio);
            }
            if (tbConsumosAtipicosPeriodo.getIdCorrDecision() != null) {
                throw new ExceptionComercial("YA SE REGISTRÓ DECISIÓN DE CONSUMO ATÍPICO DE SUMINISTRO Nro "
                        + numInscripcion + " EN EL PERIODO " + mes + " " + anio);
            }
            // Buscar Promedio Valido
            Integer promedioValido = s
                    .createNativeQuery("select * from f_obtener_promedio_valido(:numInscripcion,:mes,:anio);", Integer.class)
                    .setParameter("numInscripcion", numInscripcion)
                    .setParameter("mes", mes)
                    .setParameter("anio", anio)
                    .uniqueResultOptional()
                    .orElse(null);
            // BUSCAMOS DATOS DE CONSUMO ATÍPICO
            dataInformeConsumoAtipico = administrarPadronLecturasDAOLocal.buscarDataDeInformeConsumoAtipicoOficio(s,
                    numInscripcion, mes, anio);
            dataInformeConsumoAtipico.setPromedioValido(promedioValido);

            // Evaluamos decision
            boolean continuar = true;
            if (dataInformeConsumoAtipico.getIdCorrIdentificacion() == null) {
                throw new ExceptionComercial("NO HA REGISTRADO IDENTIFICACIÓN DE CONSUMO ATÍPICO DE SUMINISTRO Nro "
                        + numInscripcion + " EN EL PERIODO " + mes + " " + anio);
            } else if (dataInformeConsumoAtipico.getFlagTuvoMesProcedimientoValido() != null
                    && dataInformeConsumoAtipico.getFlagTuvoMesProcedimientoValido()) {
                mensaje = ", SE DETECTÓ PROCEDIMIENTO VÁLIDO DE CONSUMO ATÍPICO EN EL(LOS) MES(ES): "
                        + (dataInformeConsumoAtipico.getMesProcedimientoValido()) + ". "
                        + (dataInformeConsumoAtipico.getDiferenciaLecturas() == null
                                ? "NO SE ENCONTRÓ DIFERENCIA LECTURAS"
                                : "");
                dataInformeConsumoAtipico
                        .setIdModalidadFacturacionDecision(Parametro.IdOrigenConsumo_DifLecturas.getVal());
                dataInformeConsumoAtipico
                        .setVolumenFacturadoDecision(dataInformeConsumoAtipico.getDiferenciaLecturas());
                dataInformeConsumoAtipico.setIdTipoDecisionCalculada("10");// TDCRDCA_Med
                continuar = false;
            } else if (dataInformeConsumoAtipico.getIdCorrIdentificacion() == null) {
                throw new ExceptionComercial(
                        "NO HA REGISTRADO IDENTIFICACIÓN E INVESTIGACIÓN DE CONSUMO ATÍPICO DE SUMINISTRO Nro "
                                + numInscripcion + " EN EL PERIODO " + mes + " " + anio);
            } else if (dataInformeConsumoAtipico.getIdCorrInspeccionInterna() == null) {
                throw new ExceptionComercial(
                        "NO HA REGISTRADO INSPECCIÓN INTERNA Y EXTERNA DE CONSUMO ATÍPICO DE SUMINISTRO Nro "
                                + numInscripcion + " EN EL PERIODO " + mes + " " + anio);
            } else {
                if (dataInformeConsumoAtipico.getFlagInspeccionExternaRealizada()) {
                    if (dataInformeConsumoAtipico.getFlagFugaCaja()) {
                        if (dataInformeConsumoAtipico.getFlagFugaCajaDespuesMedidor()) {
                            mensaje = ", TIENE FUGA EN CAJA, DESPUÉS DE MEDIDOR. "
                                    + (dataInformeConsumoAtipico.getPromedioValido() == null
                                            ? "NO SE ENCONTRÓ PROMEDIO VÁLIDO"
                                            : "");
                            dataInformeConsumoAtipico
                                    .setIdModalidadFacturacionDecision(Parametro.IdOrigenConsumo_Promedio.getVal());
                            dataInformeConsumoAtipico
                                    .setVolumenFacturadoDecision(dataInformeConsumoAtipico.getPromedioValido());
                            dataInformeConsumoAtipico.setIdTipoDecisionCalculada("1");// TDCRDCA_Med
                            continuar = false;
                        }
                    }
                }
                if (continuar) {
                    if (dataInformeConsumoAtipico.getFlagInspeccionInternaRealizada()) {
                        if (dataInformeConsumoAtipico.getFlagFugasVisiblesInterna()
                                || dataInformeConsumoAtipico.getFlagFugasNoVisiblesInterna()) {
                            if (dataInformeConsumoAtipico.getFlagFugasVisiblesInterna()) {
                                mensaje = ", TIENE FUGA VISIBLE. "
                                        + (dataInformeConsumoAtipico.getDiferenciaLecturas() == null
                                                ? "NO SE ENCONTRÓ DIFERENCIA LECTURAS"
                                                : "");
                                dataInformeConsumoAtipico.setIdModalidadFacturacionDecision(
                                        Parametro.IdOrigenConsumo_DifLecturas.getVal());
                                dataInformeConsumoAtipico
                                        .setVolumenFacturadoDecision(dataInformeConsumoAtipico.getDiferenciaLecturas());
                                dataInformeConsumoAtipico.setIdTipoDecisionCalculada("2");// TDCRDCA_Med
                            } else if (dataInformeConsumoAtipico.getFlagFugasNoVisiblesInterna()) {
                                if (dataInformeConsumoAtipico.getIdCorrNotificacionInspeccionReparacion() == null) {
                                    throw new ExceptionComercial(
                                            "NO HA REGISTRADO NOTIFICACIÓN DE INSPECCIÓN DE REPARACIÓN DE FUGAS DE CONSUMO ATÍPICO DE SUMINISTRO Nro "
                                                    + numInscripcion + " EN EL PERIODO " + mes + " " + anio);
                                } else if (dataInformeConsumoAtipico.getIdCorrInspeccionInternaReparacion() == null) {
                                    throw new ExceptionComercial(
                                            "NO HA REGISTRADO INSPECCIÓN DE REPARACIÓN DE FUGAS DE CONSUMO ATÍPICO DE SUMINISTRO Nro "
                                                    + numInscripcion + " EN EL PERIODO " + mes + " " + anio);
                                } else if (dataInformeConsumoAtipico.getFlagInspeccionInternaReparacionRealizada()) {
                                    if (dataInformeConsumoAtipico.getFlagFugasNoVisiblesInternaReparadas()) {
                                        mensaje = ", LAS FUGAS NO VISIBLES FUERON REPARADAS. "
                                                + (dataInformeConsumoAtipico.getPromedioValido() == null
                                                        ? "NO SE ENCONTRÓ PROMEDIO VÁLIDO"
                                                        : "");
                                        dataInformeConsumoAtipico.setIdModalidadFacturacionDecision(
                                                Parametro.IdOrigenConsumo_Promedio.getVal());
                                        dataInformeConsumoAtipico.setVolumenFacturadoDecision(
                                                dataInformeConsumoAtipico.getPromedioValido());
                                        dataInformeConsumoAtipico.setIdTipoDecisionCalculada("3");// TDCRDCA_Med
                                    } else {
                                        mensaje = ",  LAS FUGAS NO VISIBLES NO FUERON REPARADAS. "
                                                + (dataInformeConsumoAtipico.getDiferenciaLecturas() == null
                                                        ? "NO SE ENCONTRÓ DIFERENCIA LECTURAS"
                                                        : "");
                                        dataInformeConsumoAtipico.setIdModalidadFacturacionDecision(
                                                Parametro.IdOrigenConsumo_DifLecturas.getVal());
                                        dataInformeConsumoAtipico.setVolumenFacturadoDecision(
                                                dataInformeConsumoAtipico.getDiferenciaLecturas());
                                        dataInformeConsumoAtipico.setIdTipoDecisionCalculada("4");// TDCRDCA_Med
                                    }
                                } else if (dataInformeConsumoAtipico.getFlagCausaTitularInternaReparacion()) {
                                    mensaje = ", NO SE REALIZÓ INSPECCION REPARACIÓN FUGAS POR CAUSA ATRIBUIBLE AL TITULAR DE LA CONEXIÓN O AL USUARIO. "
                                            + (dataInformeConsumoAtipico.getDiferenciaLecturas() == null
                                                    ? "NO SE ENCONTRÓ DIFERENCIA LECTURAS"
                                                    : "");
                                    dataInformeConsumoAtipico.setIdModalidadFacturacionDecision(
                                            Parametro.IdOrigenConsumo_DifLecturas.getVal());
                                    dataInformeConsumoAtipico.setVolumenFacturadoDecision(
                                            dataInformeConsumoAtipico.getDiferenciaLecturas());
                                    dataInformeConsumoAtipico.setIdTipoDecisionCalculada("5");// TDCRDCA_Med
                                } else {
                                    mensaje = ", NO SE REALIZÓ INSPECCION REPARACIÓN FUGAS POR CAUSA ATRIBUIBLE A EPS GRAU. "
                                            + (dataInformeConsumoAtipico.getPromedioValido() == null
                                                    ? "NO SE ENCONTRÓ PROMEDIO VÁLIDO"
                                                    : "");
                                    dataInformeConsumoAtipico.setIdModalidadFacturacionDecision(
                                            Parametro.IdOrigenConsumo_Promedio.getVal());
                                    dataInformeConsumoAtipico
                                            .setVolumenFacturadoDecision(dataInformeConsumoAtipico.getPromedioValido());
                                    dataInformeConsumoAtipico.setIdTipoDecisionCalculada("6");// TDCRDCA_Med
                                }
                            }
                        } else {
                            mensaje = ", NO EXISTEN FUGAS. " + (dataInformeConsumoAtipico.getPromedioValido() == null
                                    ? "NO SE ENCONTRÓ PROMEDIO VÁLIDO"
                                    : "");
                            dataInformeConsumoAtipico
                                    .setIdModalidadFacturacionDecision(Parametro.IdOrigenConsumo_Promedio.getVal());
                            dataInformeConsumoAtipico
                                    .setVolumenFacturadoDecision(dataInformeConsumoAtipico.getPromedioValido());
                            dataInformeConsumoAtipico.setIdTipoDecisionCalculada("7");// TDCRDCA_Med
                        }
                    } else {
                        if (dataInformeConsumoAtipico.getFlagCausaTitularInterna()) {
                            mensaje = ", NO SE REALIZÓ INSPECCIÓN POR CAUSA ATRIBUIBLE AL TITULAR DE LA CONEXIÓN O AL USUARIO. "
                                    + (dataInformeConsumoAtipico.getDiferenciaLecturas() == null
                                            ? "NO SE ENCONTRÓ DIFERENCIA LECTURAS"
                                            : "");
                            dataInformeConsumoAtipico
                                    .setIdModalidadFacturacionDecision(Parametro.IdOrigenConsumo_DifLecturas.getVal());
                            dataInformeConsumoAtipico
                                    .setVolumenFacturadoDecision(dataInformeConsumoAtipico.getDiferenciaLecturas());
                            dataInformeConsumoAtipico.setIdTipoDecisionCalculada("8");// TDCRDCA_Med
                        } else {
                            mensaje = ", NO SE REALIZÓ INSPECCIÓN POR CAUSA ATRIBUIBLE A EPS GRAU. "
                                    + (dataInformeConsumoAtipico.getPromedioValido() == null
                                            ? "NO SE ENCONTRÓ PROMEDIO VÁLIDO"
                                            : "");
                            dataInformeConsumoAtipico
                                    .setIdModalidadFacturacionDecision(Parametro.IdOrigenConsumo_Promedio.getVal());
                            dataInformeConsumoAtipico
                                    .setVolumenFacturadoDecision(dataInformeConsumoAtipico.getPromedioValido());
                            dataInformeConsumoAtipico.setIdTipoDecisionCalculada("9");// TDCRDCA_Med
                        }
                    }
                }
            }

            dataInformeConsumoAtipico.setMensaje(mensaje);

        } finally {
            Sesion.cerrarSession(s);
        }
        return dataInformeConsumoAtipico;
    }

    @Override
    public void guardarDecisionConsumoAtipico(Long numInscripcion, String idTipoInformeT, String idAreaResponsableT,
            Integer mes, Integer anio, String idModalidadFacturacion, Integer volumenFacturado, String observaciones,
            String idTipoDecisionCalculada, Boolean flagTieneDecisionPromedio, String idModalidadFaturacionCalculada,
            Integer promedioConsumosMostrado, Integer diferenciaLecturasMostrado, Boolean flagModificarModalidad,
            Boolean flagProcedimientoValido, Boolean flagVerificacionLectura,
            Boolean flagNotificacionInspeccionInternaExterna, Boolean flagAvisoNotificacionSegundaVisita,
            Boolean flagActaInspeccionInternaExterna, Boolean flagNotificacionReparacionFugasNoVisibles,
            Boolean flagActaInspeccionFugasNoVisibles) throws ExceptionComercial, Exception {
        Session s = null;
        TbConsumoAtipicoDecision tbConsumoAtipicoDecision;
        TbConsumosAtipicosPeriodo tbConsumosAtipicosPeriodo;
        List<DataHistoricoConsumoAtipico> listaHistoricoConsumosPromedio = null;
        try {
            s = Sesion.getSesionComercial();
            Date now = Calendar.getInstance().getTime();
            // MIGRADO: JPQL en vez de Criteria API
            tbConsumosAtipicosPeriodo = s.createQuery(
                    "FROM TbConsumosAtipicosPeriodo t WHERE t.numInscripcion = :numInscripcion AND t.idPeriodoAnio = :idPeriodoAnio AND t.idPeriodoMes = :idPeriodoMes AND t.flagAtipica = :flagAtipica",
                    TbConsumosAtipicosPeriodo.class).setParameter("numInscripcion", numInscripcion)
                    .setParameter("idPeriodoAnio", anio).setParameter("idPeriodoMes", mes)
                    .setParameter("flagAtipica", Boolean.TRUE).uniqueResultOptional().orElse(null);

            if (tbConsumosAtipicosPeriodo == null) {
                throw new ExceptionComercial("NO SE DETECTÓ LECTURA ATÍPICA DEL SUMINISTRO Nro " + numInscripcion
                        + " EN EL PERIODO " + mes + " " + anio);
            }
            if (tbConsumosAtipicosPeriodo.getIdCorrDecision() != null) {
                throw new ExceptionComercial("YA SE REGISTRÓ DECISIÓN DE CONSUMO ATÍPICO DE SUMINISTRO Nro "
                        + numInscripcion + " EN EL PERIODO " + mes + " " + anio);
            }
            tbConsumoAtipicoDecision = new TbConsumoAtipicoDecision();

            tbConsumoAtipicoDecision.setIdModalidadFacturacion(idModalidadFacturacion);
            tbConsumoAtipicoDecision.setVolumenFacturado(volumenFacturado);
            tbConsumoAtipicoDecision.setObservaciones(observaciones);
            tbConsumoAtipicoDecision.setIdUsuarioRegistro(servicioUsuario.getDniUsuario());
            tbConsumoAtipicoDecision.setFechaRegistro(now);
            tbConsumoAtipicoDecision.setIdTipoDecisionCalculada(idTipoDecisionCalculada);
            tbConsumoAtipicoDecision.setFlagTieneDecisionPromedio(flagTieneDecisionPromedio);
            tbConsumoAtipicoDecision.setPromedioConsumosMostrado(promedioConsumosMostrado);
            tbConsumoAtipicoDecision.setDiferenciaLecturasMostrado(diferenciaLecturasMostrado);
            tbConsumoAtipicoDecision.setIdModalidadFaturacionCalculada(idModalidadFaturacionCalculada);
            tbConsumoAtipicoDecision.setFlagModificarModalidad(flagModificarModalidad);
            tbConsumoAtipicoDecision.setFlagProcedimientoValido(flagProcedimientoValido);
            tbConsumoAtipicoDecision.setFlagVerificacionLectura(flagVerificacionLectura);
            tbConsumoAtipicoDecision
                    .setFlagNotificacionInspeccionInternaExterna(flagNotificacionInspeccionInternaExterna);
            tbConsumoAtipicoDecision.setFlagAvisoNotificacionSegundaVisita(flagAvisoNotificacionSegundaVisita);
            tbConsumoAtipicoDecision.setFlagActaInspeccionInternaExterna(flagActaInspeccionInternaExterna);
            tbConsumoAtipicoDecision
                    .setFlagNotificacionReparacionFugasNoVisibles(flagNotificacionReparacionFugasNoVisibles);
            tbConsumoAtipicoDecision.setFlagActaInspeccionFugasNoVisibles(flagActaInspeccionFugasNoVisibles);
            s.persist(tbConsumoAtipicoDecision);
            s.flush();

            tbConsumosAtipicosPeriodo.setIdCorrDecision(tbConsumoAtipicoDecision.getIdCorrConsumoAtipicoDecision());
            s.merge(tbConsumosAtipicosPeriodo);
            s.flush();

            // Guardar Meses para promedio Valido (sigue siendo nativo)
            listaHistoricoConsumosPromedio = s
                    .createNativeQuery("SELECT * FROM sp_med_buscar_data_informe_consumo_atipico_hist(:numInscripcion,:mes,:anio)",
                            DataHistoricoConsumoAtipico.class)
                    .setParameter("numInscripcion", numInscripcion)
                    .setParameter("mes", mes)
                    .setParameter("anio", anio)
                    .getResultList();

            int orden = 1;
            for (DataHistoricoConsumoAtipico historico : listaHistoricoConsumosPromedio) {
                TbPromedioDetalleConsumoAtipico tbPromedioDetalleConsumoAtipico = new TbPromedioDetalleConsumoAtipico();
                tbPromedioDetalleConsumoAtipico
                        .setIdCorrConsumoAtipicoPeriodo(tbConsumosAtipicosPeriodo.getIdCorrConsumosAtipicosPeriodo());
                tbPromedioDetalleConsumoAtipico.setIdTipoPromedioGuardadoT("3");// Para Decision
                tbPromedioDetalleConsumoAtipico.setIdPeriodoAnio(historico.getIdPeriodoAnio());
                tbPromedioDetalleConsumoAtipico.setIdPeriodoMes(historico.getIdPeriodoMes());
                tbPromedioDetalleConsumoAtipico.setConsumo(historico.getVolumenFacturado());
                if (historico.getIdOrigenConsumoT().equals(Parametro.IdOrigenConsumo_DifLecturas.getVal())
                        && !historico.getFlagReclamado() && !historico.getFlagRefacturadoNota()
                        && !historico.getFlagRefacturadoPrefacturacion() && orden <= 6) {
                    tbPromedioDetalleConsumoAtipico.setOrdenConsumoDiferenciaLecturaValida(orden++);
                }
                tbPromedioDetalleConsumoAtipico.setFechaRegistro(now);
                tbPromedioDetalleConsumoAtipico.setIdUsuarioRegistro(servicioUsuario.getDniUsuario());
                tbPromedioDetalleConsumoAtipico.setIdOrigenConsumoT(historico.getIdOrigenConsumoT());
                tbPromedioDetalleConsumoAtipico.setFlagReclamado(historico.getFlagReclamado());
                tbPromedioDetalleConsumoAtipico.setIdCorrReclamo(
                        historico.getIdCorrReclamo() != null ? historico.getIdCorrReclamo().longValue() : null);
                tbPromedioDetalleConsumoAtipico.setFlagRefacturadoNota(historico.getFlagRefacturadoNota());
                tbPromedioDetalleConsumoAtipico
                        .setFlagRefacturadoPrefacturacion(historico.getFlagRefacturadoPrefacturacion());
                s.persist(tbPromedioDetalleConsumoAtipico);
                s.flush();
            }
            /*
             * if (listaHistoricoConsumosPromedio.size() > 0) {
             * tbConsumosAtipicosPeriodo.setFlagMesesGuardados(Boolean.TRUE);
             * s.merge(tbConsumosAtipicosPeriodo); s.flush(); }
             */
        } finally {
            Sesion.cerrarSession(s);
        }
    }

    @Override
    public void registrarPresionContinuidad(TbPresionContinuidad tbPresionContinuidad)
            throws ExceptionComercial, Exception {
        Session s = null;
        TbPresionContinuidad presionContinuidad;
        try {
            s = Sesion.getSesionComercial();
            // Migrado a JPQL
            presionContinuidad = s.createQuery(
                    "FROM TbPresionContinuidad t WHERE t.numInscripcion = :numInscripcion ORDER BY t.fechaLectura ASC",
                    TbPresionContinuidad.class).setParameter("numInscripcion", tbPresionContinuidad.getNumInscripcion())
                    .setMaxResults(1).uniqueResultOptional().orElse(null);

            if (presionContinuidad != null) {
                SimpleDateFormat formatter = new SimpleDateFormat("dd/MM/yyyy");
                String fecha1 = formatter.format(presionContinuidad.getFechaLectura());
                throw new ExceptionComercial("SUMINISTRO " + presionContinuidad.getNumInscripcion()
                        + " YA CUENTA CON REGISTRO DE PRESION Y CONTINUIDAD Nro "
                        + presionContinuidad.getIdCorrPresionContinuidad() + " CON FECHA " + fecha1);
            } else {
                s.persist(tbPresionContinuidad);
                s.flush();
            }
        } finally {
            Sesion.cerrarSession(s);
        }
    }

    @Override
    public List<DataSuministrosZonaCmr> buscarDataSuministrosZonaCmr(Integer idProvincia, Integer idDistrito,
            Integer idTipoZonaCmr) {
        List<DataSuministrosZonaCmr> dataSuministrosZonaCmr = null;
        Session s = null;
        try {
            s = Sesion.getSesionComercial();
            dataSuministrosZonaCmr = s
                    .createNativeQuery("SELECT * FROM sp_obtener_suministros_zona_cmr(:idProvincia,:idDistrito,:idTipoZonaCmr)",
                            DataSuministrosZonaCmr.class)
                    .setParameter("idProvincia", idProvincia)
                    .setParameter("idDistrito", idDistrito)
                    .setParameter("idTipoZonaCmr", idTipoZonaCmr)
                    .getResultList();
        } finally {
            Sesion.cerrarSession(s);
        }
        return dataSuministrosZonaCmr;
    }

    @Override
    public TbReciboFacturacion obtenerReciboFacturacionSegunPrimerConsumoParaCalculoPromedio(Long numInscripcion,
            int consumoPromedio) throws Exception {
        TbHistoricoPromedioSuministro tbHistoricoPromedioSuministro;
        TbReciboFacturacion tbReciboFacturacion = null;
        Session s = null;
        try {
            s = Sesion.getSesionComercial();
            tbHistoricoPromedioSuministro = s
                    .createNamedQuery(
                            "TbHistoricoPromedioSuministro.findUltimoHistoricoByNumInscripcionAndConsumoPromedio",
                            TbHistoricoPromedioSuministro.class)
                    .setParameter("numInscripcion", numInscripcion).setParameter("consumoPromedio", consumoPromedio)
                    .setMaxResults(1).uniqueResultOptional().orElse(null);
            
            if (tbHistoricoPromedioSuministro != null) {
                Collection<TbHistoricoPromedioSuministroDetalle> coleccionHistoricoPromedioSuministroDetalle = tbHistoricoPromedioSuministro
                        .getTbHistoricoPromedioSuministroDetalleCollection();
                List<TbHistoricoPromedioSuministroDetalle> listaHistoricoPromedioSuministroDetalle = new ArrayList<TbHistoricoPromedioSuministroDetalle>(
                        coleccionHistoricoPromedioSuministroDetalle);
                Collections.sort(listaHistoricoPromedioSuministroDetalle,
                        new Comparator<TbHistoricoPromedioSuministroDetalle>() {
                            @Override
                            public int compare(TbHistoricoPromedioSuministroDetalle thpsd_1,
                                    TbHistoricoPromedioSuministroDetalle thpsd_2) {
                                int rpta = 0;
                                int periodo1 = thpsd_1.getIdPeriodoAnio() * 12 + thpsd_1.getIdPeriodoMes();
                                int periodo2 = thpsd_2.getIdPeriodoAnio() * 12 + thpsd_2.getIdPeriodoMes();
                                if (periodo1 > periodo2) {
                                    rpta = 1;
                                } else if (periodo1 < periodo2) {
                                    rpta = -1;
                                }
                                return rpta;
                            }
                        });
                TbHistoricoPromedioSuministroDetalle tbHistoricoPromedioSuministroDetalle = listaHistoricoPromedioSuministroDetalle
                        .get(0);
                if (tbHistoricoPromedioSuministroDetalle != null) {
                    System.out.println("*********tbHistoricoPromedioSuministroDetalle.getIdPeriodoAnio(): "
                            + tbHistoricoPromedioSuministroDetalle.getIdPeriodoAnio()
                            + ", tbHistoricoPromedioSuministroDetalle.getIdPeriodoMes(): "
                            + tbHistoricoPromedioSuministroDetalle.getIdPeriodoMes());
                    tbReciboFacturacion = s
                            .createNamedQuery("TbReciboFacturacion.findByNumInscripcionPeriodo",
                                    TbReciboFacturacion.class)
                            .setParameter("numInscripcion", numInscripcion)
                            .setParameter("anioFacturacion", tbHistoricoPromedioSuministroDetalle.getIdPeriodoAnio())
                            .setParameter("mesFacturacion", tbHistoricoPromedioSuministroDetalle.getIdPeriodoMes())
                            .uniqueResultOptional().orElse(null);
                }
            }
        } finally {
            Sesion.cerrarSession(s);
        }
        return tbReciboFacturacion;
    }

    @Override
    public void levantarCriticaLecturaIndividual_WS(TO_LecturaSuministro tO_LecturaSuministro)
            throws ExceptionAdministrarPadronLecturas, Exception {
        Session session = null;
        try {
            session = Sesion.getSesionComercial();
            TbHistoricoLecturas tbHistoricoLecturasLevantarCritica = new TbHistoricoLecturas();
            TbHistoricoLecturas tbHistoricoLecturasCriticado = administrarPadronLecturasDAOLocal
                    .buscarHistoricoLecturas(session, tO_LecturaSuministro.getNumHistoricoLectura());
            if (tbHistoricoLecturasCriticado == null) {
                throw new ExceptionAdministrarPadronLecturas(ErrorLevantaCritica.NO_EXISTE_HISTORICO);
            }

            if (tO_LecturaSuministro.getFechaNuevaLectura().after(Calendar.getInstance().getTime())) {
                throw new ExceptionAdministrarPadronLecturas(ErrorLevantaCritica.FECHA_SUPERIOR);
            }

            session.clear();
            creandoHistoricoLecturasAPartirLecturaCriticada(tbHistoricoLecturasCriticado,
                    tbHistoricoLecturasLevantarCritica);
            tbHistoricoLecturasLevantarCritica.setFechaSupervisionCritica(tO_LecturaSuministro.getFechaNuevaLectura());
            tbHistoricoLecturasLevantarCritica.setLecturaSupervisionCritica(tO_LecturaSuministro.getNuevaLectura());
            tbHistoricoLecturasLevantarCritica.setIdUsuarioCorreccionLectura(this.servicioUsuario.getDniUsuario());
            tbHistoricoLecturasLevantarCritica
                    .setIdTipoLevantamientoCriticaT(Parametro.idTipoLevantamientoCritica_INDIVIDUAL.getVal());
            if (tO_LecturaSuministro.getIdImpedimento() != null && tO_LecturaSuministro
                    .getIdImpedimento() != Parametro.idTipoImpedimento_SIN_IMPEDIMENTO.getInt()) {
                if (tO_LecturaSuministro.getIdImpedimento() == Parametro.idTipoLectura_MEDIDOR_INVERTIDO.getInt()) {
                    tbHistoricoLecturasLevantarCritica
                            .setIdTipoLecturaT(Parametro.idTipoLectura_MEDIDOR_INVERTIDO.getVal());
                    tbHistoricoLecturasLevantarCritica
                            .setIdTipoImpedimentoT(Parametro.idTipoImpedimento_SIN_IMPEDIMENTO.getVal());
                } else {
                    tbHistoricoLecturasLevantarCritica
                            .setIdTipoImpedimentoT(tO_LecturaSuministro.getIdImpedimento().toString());
                    tbHistoricoLecturasLevantarCritica.setIdTipoLecturaT(Parametro.idTipoLectura_SIN_LECTURA.getVal());
                }
            } else if (tO_LecturaSuministro.getIdImpedimento() == null) {
                tbHistoricoLecturasLevantarCritica
                        .setIdTipoImpedimentoT(Parametro.idTipoImpedimento_SIN_IMPEDIMENTO.getVal());
                tbHistoricoLecturasLevantarCritica.setIdTipoLecturaT(Parametro.idTipoLectura_MEDICION_NORMAL.getVal());
            }

            if (tO_LecturaSuministro.getIdObservacion() != null) {
                tbHistoricoLecturasLevantarCritica
                        .setIdTipoObservacionT(tO_LecturaSuministro.getIdObservacion().toString());
            } else {
                tbHistoricoLecturasLevantarCritica
                        .setIdTipoObservacionT(Parametro.idTipoObservacion_SIN_OBSERVACION.getVal());
            }
            List<String> listaUrls = tO_LecturaSuministro.getListaUrls();
            levantarCriticaLecturaNeo(session, tbHistoricoLecturasLevantarCritica, tbHistoricoLecturasCriticado,
                    listaUrls);
        } finally {
            Sesion.cerrarSession(session);
        }
    }

    @Override
    public Object[] cargarArchivoExcelParaGenerarPadronSuministrosTomaLectura(String csvData) throws Exception {
        Session s = null;
        Object[] listaConCodigo = null;
        try {
            s = Sesion.getSesionComercial();
            listaConCodigo = administrarPadronLecturasDAOLocal
                    .cargarArchivoExcelParaGenerarPadronSuministrosTomaLectura(s, csvData);
        } catch (Exception e) {
            throw e;
        } finally {
            Sesion.cerrarSession(s);
        }
        return listaConCodigo;
    }

    @Override
    public TableBeanBinding_Padron_Suministros_Toma_Lectura registrarActualizarPadronSuministrosTomaLectura(
            String registrarActualizar, Long idPadron, Integer idProvincia, Integer idDistrito,
            String idPersonaAsignada, String nombrePadron, JSONArray jsonArraySuministros) throws Exception {
        TableBeanBinding_Padron_Suministros_Toma_Lectura tableBeanBinding_Padron_Suministros_Toma_Lectura = null;
        Transaction transaction = null;
        Session s = null;
        try {
            s = Sesion.getSesionComercial();
            transaction = s.beginTransaction();
            tableBeanBinding_Padron_Suministros_Toma_Lectura = administrarPadronLecturasDAOLocal
                    .registrarActualizarPadronSuministrosTomaLectura(s, registrarActualizar, idPadron, idProvincia,
                            idDistrito, idPersonaAsignada, nombrePadron, jsonArraySuministros);
            transaction.commit();
        } catch (Exception e) {
            if (transaction != null)
                transaction.rollback();
            throw e;
        } finally {
            Sesion.cerrarSession(s);
        }
        return tableBeanBinding_Padron_Suministros_Toma_Lectura;
    }

    @Override
    public TableBeanBinding_Padron_Suministros_Toma_Lectura buscarPadronSuministrosTomaLectura(Long idPadron)
            throws Exception {
        TableBeanBinding_Padron_Suministros_Toma_Lectura tableBeanBinding_Padron_Suministros_Toma_Lectura = null;
        Session s = null;
        try {
            s = Sesion.getSesionComercial();
            tableBeanBinding_Padron_Suministros_Toma_Lectura = administrarPadronLecturasDAOLocal
                    .buscarPadronSuministrosTomaLectura(s, idPadron);
        } catch (Exception e) {
            throw e;
        } finally {
            Sesion.cerrarSession(s);
        }
        return tableBeanBinding_Padron_Suministros_Toma_Lectura;
    }

    @Override
    public List<TableBeanBinding_Padron_Suministros_Toma_Lectura> buscarPadronesSuministrosTomaLectura(
            Integer idProvincia, Integer idDistrito) throws Exception {
        List<TableBeanBinding_Padron_Suministros_Toma_Lectura> lista = null;
        Session s = null;
        try {
            s = Sesion.getSesionComercial();
            lista = administrarPadronLecturasDAOLocal.buscarPadronesSuministrosTomaLectura(s, idProvincia, idDistrito);
        } catch (Exception e) {
            throw e;
        } finally {
            Sesion.cerrarSession(s);
        }
        return lista;
    }

    @Override
    public List<TableBeanBinding_Padron_Detalle_Suministros_Toma_Lectura> buscarPadronDetallesSuministrosTomaLectura(
            Long idPadron) throws Exception {
        List<TableBeanBinding_Padron_Detalle_Suministros_Toma_Lectura> lista = null;
        Session s = null;
        try {
            s = Sesion.getSesionComercial();
            lista = administrarPadronLecturasDAOLocal.buscarPadronDetallesSuministrosTomaLectura(s, idPadron);
        } catch (Exception e) {
            throw e;
        } finally {
            Sesion.cerrarSession(s);
        }
        return lista;
    }

    public List<TableBeanBinding_Padron_Detalle_Asignado_Suministros_Toma_Lectura> buscarPadronDetalleAsignadoSuministrosTomaLectura(
            String idPersona) throws Exception {
        List<TableBeanBinding_Padron_Detalle_Asignado_Suministros_Toma_Lectura> lista = null;
        Session s = null;
        try {
            s = Sesion.getSesionComercial();
            lista = administrarPadronLecturasDAOLocal.buscarPadronDetalleAsignadoSuministrosTomaLectura(s, idPersona);
        } catch (Exception e) {
            throw e;
        } finally {
            Sesion.cerrarSession(s);
        }
        return lista;
    }

    public List<TableBeanBinding_Padron_Detalle_Asignado_Suministros_Toma_Lectura> buscarSuministrosAsignadosTomaLectura(
            String idPersona) throws Exception {
        List<TableBeanBinding_Padron_Detalle_Asignado_Suministros_Toma_Lectura> lista = null;
        Session s = null;
        try {
            s = Sesion.getSesionComercial();
            System.out.println(" XXX");
            lista = administrarPadronLecturasDAOLocal.buscarSuministrosAsignadosTomaLectura(s, idPersona);
        } catch (Exception e) {
            throw e;
        } finally {
            Sesion.cerrarSession(s);
        }
        return lista;
    }

}