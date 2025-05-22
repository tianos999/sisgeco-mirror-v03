/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package cas.business;

import comercial.dao.entity.TbProgramaCorteDetalleFacadeLocal;
import comercial.dao.entity.TbProgramaLevantamientoDetalleFacadeLocal;
import comercial.entity.TbAccion;
import comercial.entity.TbAccionCliente;
import comercial.entity.TbCargosSuministro;
import comercial.entity.TbCicloMedicion;
import comercial.entity.TbClienteImpedimento;
import comercial.entity.TbConexionAgua;
import comercial.entity.TbConexionDesague;
import comercial.entity.TbCorteServicioPeticion;
import comercial.entity.TbHistoricoCortesReaperturas;
import comercial.entity.TbHistoricoLecturas;
import comercial.entity.TbMedicionCodigos;
import comercial.entity.TbMedidor;
import comercial.entity.TbPeriodo;
import comercial.entity.TbPeriodoPK;
import comercial.entity.TbPredio;
import comercial.entity.TbProgramaCorteDetalle;
import comercial.entity.TbProgramaLevantamientoDetalle;
import comercial.entity.TbResultadoDetalle;
import comercial.entity.TbResultados;
import comercial.entity.TbServicio;
import comercial.entity.TbSolicitudServicio;
import comercial.entity.TbSolicitudServiciosSolicitados;
import comercial.entity.TbSuministro;
import comercial.entity.TbTipoObservacion;
import comercial.helper.Parametro;
import comercial.helper.Sesion;
import exceptions.ExceptionAdministrarResultadoAcciones;
import exceptions.ExceptionComercial;
import facturacion.dao.AdministrarReciboDAOLocal;
import helper.Fecha;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import mac.dao.AdministrarSolicitudesDAOLocal;
import medicion.dao.AdministrarPadronLecturasDAOLocal;
import org.hibernate.Query;
import org.hibernate.Session;
import org.hibernate.Transaction;
import org.hibernate.criterion.Expression;
import org.hibernate.criterion.Order;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import pojo.CAS_TableBeanBindingFileExcelResultadoAcciones;
import pojo.LevantaResultadoAccionesRechazo;
import pojo.ResultadoAccionesError;
import pojo.ServicioMontoAdicional;
import seguridad.servicios.ServicioUsuario;

/**
 *
 * @author jacostap
 */
public class ResultadoAccionesBusiness implements ResultadoAccionesBusinessLocal {

    @Autowired
    private ServicioUsuario servicioUsuario;
    @Autowired
    private AdministrarReciboDAOLocal administrarReciboDAOLocal;
    @Autowired
    private AdministrarPadronLecturasDAOLocal administrarPadronLecturasDAOLocal;
    @Autowired
    private TbProgramaCorteDetalleFacadeLocal tbProgramaCorteDetalleFacadeLocal;
    @Autowired
    private TbProgramaLevantamientoDetalleFacadeLocal tbProgramaLevantamientoDetalleFacadeLocal;
    @Autowired
    private AdministrarSolicitudesDAOLocal administrarSolicitudesDAOLocal;
    
    private static Logger verlog = LoggerFactory.getLogger(ResultadoAccionesBusiness.class);

    @Override
    public LevantaResultadoAccionesRechazo obtenerAvanceResultadoAccionesRechazadas(List<CAS_TableBeanBindingFileExcelResultadoAcciones> resultadoAcciones) throws ExceptionAdministrarResultadoAcciones {
        LevantaResultadoAccionesRechazo accionesRechazo = new LevantaResultadoAccionesRechazo();
        Session s = null;
        ArrayList<ResultadoAccionesError> accionesRechazadas = new ArrayList<ResultadoAccionesError>();
        List<TbMedicionCodigos> listaCodigosLectura = null;
        try {
            s = Sesion.getSesionComercial();
            listaCodigosLectura = administrarPadronLecturasDAOLocal.buscarCodigosLectura(s);
            for (CAS_TableBeanBindingFileExcelResultadoAcciones accion : resultadoAcciones) {
                try {
                    evaluarResultadoAccion(accion, listaCodigosLectura, s);
                } catch (ExceptionAdministrarResultadoAcciones eapl) {
                    Long suministro = accion.getNumSuministro();
                    Integer codTipoAccion = accion.getCodAccion();
                    ResultadoAccionesError resultadoAccionesError = new ResultadoAccionesError(accion.getIdAccion(), suministro, codTipoAccion, eapl.getErrorResultadoAcciones().ordinal());
                    accionesRechazadas.add(resultadoAccionesError);
                    System.out.println("******" + codTipoAccion + " *** " + suministro + " - " + eapl.getMessage());
                }
            }
            accionesRechazo.setAcciones(accionesRechazadas);
            if (!accionesRechazadas.isEmpty()) {
                ExceptionAdministrarResultadoAcciones.ErrorResultadoAcciones[] values = ExceptionAdministrarResultadoAcciones.ErrorResultadoAcciones.values();
                ArrayList<String> mensajes = new ArrayList<String>(1);
                for (ExceptionAdministrarResultadoAcciones.ErrorResultadoAcciones error : values) {
                    mensajes.add(error.toString());
                }
                accionesRechazo.setMapaMensajes(mensajes);
            }
        } finally {
            Sesion.cerrarSession(s);
        }
        return accionesRechazo;
    }

    private void evaluarResultadoAccion(CAS_TableBeanBindingFileExcelResultadoAcciones accion, List<TbMedicionCodigos> listaMedicionCodigos, Session s) throws ExceptionAdministrarResultadoAcciones {
        String codEjecucion = accion.getCodEjecucion();
        String codTipoObservacion = accion.getCodTipoObservacion();
        Integer codImpedimentoLectura = accion.getCodImpedimentoLectura();
        Integer lecturaMedidor = accion.getLecturaMedidor();
        String codMedidorEncontrado = accion.getCodMedidorEncontrado();
        Long numSuministro = accion.getNumSuministro();
        Parametro parametroAccionCorteReapertura = Parametro.getTipoAccionCorteReaperturaLevantamiento(String.valueOf(accion.getCodAccion()));
        boolean esAccionCorteReapertura = esAccionCorteReapertura(parametroAccionCorteReapertura);
        TbMedidor tbMedidor = null;
        codEjecucion = (codEjecucion == null || codEjecucion.isEmpty()) ? null : codEjecucion;

//        if (codEjecucion == null) {
//            throw new ExceptionAdministrarResultadoAcciones(ExceptionAdministrarResultadoAcciones.ErrorResultadoAcciones.VACIO_TIPO_RESULTADO_ACCION);
//        }
        if (codEjecucion != null) {
            Parametro param = Parametro.getResultadoAcciones(codEjecucion);
            if (param == null) {
                throw new ExceptionAdministrarResultadoAcciones(ExceptionAdministrarResultadoAcciones.ErrorResultadoAcciones.NO_TIPO_RESULTADO_ACCION);
            }
        }

        if (accion.getFechaEjecucion() != null) {
            Date now = Calendar.getInstance().getTime();
            if (accion.getFechaEjecucion().compareTo(now) > 0) {
                throw new ExceptionAdministrarResultadoAcciones(ExceptionAdministrarResultadoAcciones.ErrorResultadoAcciones.FECHA_SUPERIOR);
            }
        }
        if (codEjecucion != null) {
            if ((codEjecucion.equals(Parametro.idResultadoAccionT_EJECUTADO.getVal()) || codEjecucion.equals(Parametro.idResultadoAccionT_USUARIO.getVal())) && accion.getFechaEjecucion() == null) {
                throw new ExceptionAdministrarResultadoAcciones(ExceptionAdministrarResultadoAcciones.ErrorResultadoAcciones.TIENE_CODI_EJECU_SIN_FECHA_EJECU);
            }
            if (codEjecucion.equals(Parametro.idResultadoAccionT_NO_EJECUTADO.getVal()) && codTipoObservacion == null) {
                throw new ExceptionAdministrarResultadoAcciones(ExceptionAdministrarResultadoAcciones.ErrorResultadoAcciones.TIENE_CODI_NO_EJECU_SIN_COD_IMPEDIMENTO);
            }
        }
        
        if (codTipoObservacion != null) {
            TbTipoObservacion tbTipoObservacion = (TbTipoObservacion) s.getNamedQuery("TbTipoObservacion.findByCodTipoObservacion").setString("codTipoObservacion", codTipoObservacion).uniqueResult();
            if (tbTipoObservacion == null) {
                throw new ExceptionAdministrarResultadoAcciones(ExceptionAdministrarResultadoAcciones.ErrorResultadoAcciones.NO_TIPO_OBSERVACION_IMPEDIMENTO_ACCION);
            } else {
                if (!tbTipoObservacion.getFlagImpedimento()) {
                    if (codEjecucion != null) {
                        if (codEjecucion.equals(Parametro.idResultadoAccionT_NO_EJECUTADO.getVal()) && codTipoObservacion == null) {
                            throw new ExceptionAdministrarResultadoAcciones(ExceptionAdministrarResultadoAcciones.ErrorResultadoAcciones.TIENE_CODI_NO_EJECU_PERO_NO_ES_COD_IMPEDIMENTO);
                        }
                    }
                }
            }
        }
        if(esAccionCorteReapertura){
            if(codMedidorEncontrado != null){
                tbMedidor = (TbMedidor)s.getNamedQuery("TbMedidor.findByIdMedidor")
                        .setString("idMedidor", codMedidorEncontrado)
                        .uniqueResult();
                if(tbMedidor == null){
                    throw new ExceptionAdministrarResultadoAcciones(ExceptionAdministrarResultadoAcciones.ErrorResultadoAcciones.MEDIDOR_ENCONTRADO_NO_EXISTE);
                }
                String idMedidorAsignadoSuministro = s.createSQLQuery("select * from sp_cmed_buscar_medidor_asignado(?)")
                        .setLong(0, numSuministro)
                        .uniqueResult().toString();
                if(idMedidorAsignadoSuministro == null){
                    throw new ExceptionAdministrarResultadoAcciones(ExceptionAdministrarResultadoAcciones.ErrorResultadoAcciones.SUMINISTRO_NO_TIENE_MEDIDOR_ASIGNADO);
                }
                if(!idMedidorAsignadoSuministro.equalsIgnoreCase(codMedidorEncontrado)){
                    throw new ExceptionAdministrarResultadoAcciones(ExceptionAdministrarResultadoAcciones.ErrorResultadoAcciones.MEDIDOR_ASIGNADO_SUMINISTRO_DIFERENTE_MEDIDOR_ENCONTRADO);
                }   
            }
            if(codImpedimentoLectura != null){
                TbMedicionCodigos tbMedicionCodigos = buscarTipoLecturaImpedimentoObservacion(listaMedicionCodigos, codImpedimentoLectura);
                if(tbMedicionCodigos == null){
                    throw new ExceptionAdministrarResultadoAcciones(ExceptionAdministrarResultadoAcciones.ErrorResultadoAcciones.COD_IMPEDIMENTO_MEDICION_NO_EXISTE);
                }
                if(!tbMedicionCodigos.getImpedimento()){
                    throw new ExceptionAdministrarResultadoAcciones(ExceptionAdministrarResultadoAcciones.ErrorResultadoAcciones.NO_ES_IMPEDIMENTO_LECTURA);
                }
                if(lecturaMedidor != null){
                    throw new ExceptionAdministrarResultadoAcciones(ExceptionAdministrarResultadoAcciones.ErrorResultadoAcciones.TIENE_IMPEDIMENTO_NO_DEBE_TENER_LECTURA);
                }
                if(codMedidorEncontrado == null){
                    throw new ExceptionAdministrarResultadoAcciones(ExceptionAdministrarResultadoAcciones.ErrorResultadoAcciones.MEDIDOR_ENCONTRADO_VACIO);
                }
            }
            if(lecturaMedidor != null){
                if(codMedidorEncontrado == null){
                    throw new ExceptionAdministrarResultadoAcciones(ExceptionAdministrarResultadoAcciones.ErrorResultadoAcciones.MEDIDOR_ENCONTRADO_VACIO);
                }
            }
            if (codEjecucion != null && (accion.getCodAccion() == Parametro.IdTipoAccion_CierreMedioMetroTuberia.getInt() || accion.getCodAccion() == Parametro.IdTipoAccion_ReaperturaMedioMetroTuberia.getInt() || accion.getCodAccion() == Parametro.IdTipoAccion_LevantamientoConexionAgua.getInt() || accion.getCodAccion() == Parametro.IdTipoAccion_LevantamientoConexionDesague.getInt() || accion.getCodAccion() == Parametro.IdTipoAccion_LevantamientoConexionAguaVMA.getInt() || accion.getCodAccion() == Parametro.IdTipoAccion_LevantamientoConexionDesagueVMA.getInt())) {
                if (accion.getFlagAdicionales() == null) {
                    throw new ExceptionAdministrarResultadoAcciones(ExceptionAdministrarResultadoAcciones.ErrorResultadoAcciones.NO_ESPECIFICA_SI_EXISTE_ADICIONALES_PARA_ACCION_CIERRE_REAPERTURA_DRASTICO_MEDIO_METRO);
                }
                if (accion.getFlagAdicionales()) {
                    //Verificamos Anchos
                    if (accion.getTipoTerrenoNormalLongitudM() != null || accion.getTipoTerrenoRocosoLongitudM() != null || accion.getTipoTerrenoSemirocosoLongitudM() != null) {
                        int cantidadLongitudes = 0;
                        if (accion.getTipoTerrenoNormalLongitudM() != null) {
                            cantidadLongitudes++;
                        }
                        if (accion.getTipoTerrenoRocosoLongitudM() != null) {
                            cantidadLongitudes++;
                        }
                        if (accion.getTipoTerrenoSemirocosoLongitudM() != null) {
                            cantidadLongitudes++;
                        }
                        if (cantidadLongitudes > 1) {
                            throw new ExceptionAdministrarResultadoAcciones(ExceptionAdministrarResultadoAcciones.ErrorResultadoAcciones.HA_ESPECIFICADO_MAS_DE_UN_TIPO_TERRENO_ADICIONALES_PARA_ACCION_CIERRE_REAPERTURA_DRASTICO_MEDIO_METRO);
                        }
                    }
                    if (!((accion.getTipoTerrenoNormalLongitudM() != null && accion.getTipoTerrenoNormalAnchoM() != null && accion.getTipoTerrenoNormalAlturaM() != null)
                            || (accion.getTipoTerrenoRocosoLongitudM() != null && accion.getTipoTerrenoRocosoAnchoM() != null && accion.getTipoTerrenoRocosoAlturaM() != null)
                            || (accion.getTipoTerrenoSemirocosoLongitudM() != null && accion.getTipoTerrenoSemirocosoAnchoM() != null && accion.getTipoTerrenoSemirocosoAlturaM() != null))) {
                        throw new ExceptionAdministrarResultadoAcciones(ExceptionAdministrarResultadoAcciones.ErrorResultadoAcciones.HA_ESPECIFICADO_MAS_DE_UN_TIPO_TERRENO_ADICIONALES_PARA_ACCION_CIERRE_REAPERTURA_DRASTICO_MEDIO_METRO);
                    }
                    if (accion.getTipoTerrenoNormalAnchoM() != null || accion.getTipoTerrenoRocosoAnchoM() != null || accion.getTipoTerrenoSemirocosoAnchoM() != null) {
                        int cantidadAnchos = 0;
                        if (accion.getTipoTerrenoNormalAnchoM() != null) {
                            cantidadAnchos++;
                            if (!(accion.getTipoTerrenoNormalAnchoM().equals(new Double("0.6")) || accion.getTipoTerrenoNormalAnchoM().equals(new Double("0.8")))) {
                                throw new ExceptionAdministrarResultadoAcciones(ExceptionAdministrarResultadoAcciones.ErrorResultadoAcciones.ANCHO_INGRESADO_NO_TIENE_PRESUPUESTO_EN_ADICIONALES_PARA_ACCION_CIERRE_REAPERTURA_DRASTICO_MEDIO_METRO);
                            }
                        }
                        if (accion.getTipoTerrenoRocosoAnchoM() != null) {
                            cantidadAnchos++;
                            if (!(accion.getTipoTerrenoRocosoAnchoM().equals(new Double("0.6")) || accion.getTipoTerrenoRocosoAnchoM().equals(new Double("0.8")))) {
                                throw new ExceptionAdministrarResultadoAcciones(ExceptionAdministrarResultadoAcciones.ErrorResultadoAcciones.ANCHO_INGRESADO_NO_TIENE_PRESUPUESTO_EN_ADICIONALES_PARA_ACCION_CIERRE_REAPERTURA_DRASTICO_MEDIO_METRO);
                            }
                        }
                        if (accion.getTipoTerrenoSemirocosoAnchoM() != null) {
                            cantidadAnchos++;
                            if (!(accion.getTipoTerrenoSemirocosoAnchoM().equals(new Double("0.6")) || accion.getTipoTerrenoSemirocosoAnchoM().equals(new Double("0.8")))) {
                                throw new ExceptionAdministrarResultadoAcciones(ExceptionAdministrarResultadoAcciones.ErrorResultadoAcciones.ANCHO_INGRESADO_NO_TIENE_PRESUPUESTO_EN_ADICIONALES_PARA_ACCION_CIERRE_REAPERTURA_DRASTICO_MEDIO_METRO);
                            }
                        }
                        if (cantidadAnchos > 1) {
                            throw new ExceptionAdministrarResultadoAcciones(ExceptionAdministrarResultadoAcciones.ErrorResultadoAcciones.HA_ESPECIFICADO_MAS_DE_UN_TIPO_TERRENO_ADICIONALES_PARA_ACCION_CIERRE_REAPERTURA_DRASTICO_MEDIO_METRO);
                        }
                    }
                    if (accion.getTipoTerrenoNormalAlturaM() != null || accion.getTipoTerrenoRocosoAlturaM() != null || accion.getTipoTerrenoSemirocosoAlturaM() != null) {
                        int cantidadAlturas = 0;
                        if (accion.getTipoTerrenoNormalAlturaM() != null) {
                            cantidadAlturas++;
                            if (!(accion.getTipoTerrenoNormalAlturaM().equals(new Double("1.0")) || accion.getTipoTerrenoNormalAlturaM().equals(new Double("1.5")) || accion.getTipoTerrenoNormalAlturaM().equals(new Double("2.0")) || accion.getTipoTerrenoNormalAlturaM().equals(new Double("2.5")))) {
                                throw new ExceptionAdministrarResultadoAcciones(ExceptionAdministrarResultadoAcciones.ErrorResultadoAcciones.ALTURA_INGRESADA_NO_TIENE_PRESUPUESTO_EN_ADICIONALES_PARA_ACCION_CIERRE_REAPERTURA_DRASTICO_MEDIO_METRO);
                            }
                        }
                        if (accion.getTipoTerrenoRocosoAlturaM() != null) {
                            cantidadAlturas++;
                            if (!(accion.getTipoTerrenoRocosoAlturaM().equals(new Double("1.0")) || accion.getTipoTerrenoRocosoAlturaM().equals(new Double("1.5")) || accion.getTipoTerrenoRocosoAlturaM().equals(new Double("2.0")) || accion.getTipoTerrenoRocosoAlturaM().equals(new Double("2.5")))) {
                                throw new ExceptionAdministrarResultadoAcciones(ExceptionAdministrarResultadoAcciones.ErrorResultadoAcciones.ALTURA_INGRESADA_NO_TIENE_PRESUPUESTO_EN_ADICIONALES_PARA_ACCION_CIERRE_REAPERTURA_DRASTICO_MEDIO_METRO);
                            }
                        }
                        if (accion.getTipoTerrenoSemirocosoAlturaM() != null) {
                            cantidadAlturas++;
                            if (!(accion.getTipoTerrenoSemirocosoAlturaM().equals(new Double("1.0")) || accion.getTipoTerrenoSemirocosoAlturaM().equals(new Double("1.5")) || accion.getTipoTerrenoSemirocosoAlturaM().equals(new Double("2.0")) || accion.getTipoTerrenoSemirocosoAlturaM().equals(new Double("2.5")))) {
                                throw new ExceptionAdministrarResultadoAcciones(ExceptionAdministrarResultadoAcciones.ErrorResultadoAcciones.ALTURA_INGRESADA_NO_TIENE_PRESUPUESTO_EN_ADICIONALES_PARA_ACCION_CIERRE_REAPERTURA_DRASTICO_MEDIO_METRO);
                            }
                        }
                        if (cantidadAlturas > 1) {
                            throw new ExceptionAdministrarResultadoAcciones(ExceptionAdministrarResultadoAcciones.ErrorResultadoAcciones.HA_ESPECIFICADO_MAS_DE_UN_TIPO_TERRENO_ADICIONALES_PARA_ACCION_CIERRE_REAPERTURA_DRASTICO_MEDIO_METRO);
                        }
                    }
                }
                if ((accion.getCodAccion() == Parametro.IdTipoAccion_LevantamientoConexionAgua.getInt() || accion.getCodAccion() == Parametro.IdTipoAccion_LevantamientoConexionDesague.getInt() || accion.getCodAccion() == Parametro.IdTipoAccion_LevantamientoConexionAguaVMA.getInt() || accion.getCodAccion() == Parametro.IdTipoAccion_LevantamientoConexionDesagueVMA.getInt()) && accion.getFlagRetiroCaja() == null) {
                    throw new ExceptionAdministrarResultadoAcciones(ExceptionAdministrarResultadoAcciones.ErrorResultadoAcciones.NO_ESPECIFICA_SI_EXISTE_RETIRO_CAJA);
                }
            }
        }
    }

    @Override
    public void cargarAvanceResultadoAccionesPorArchivoExcel(List<CAS_TableBeanBindingFileExcelResultadoAcciones> acciones) throws Exception {
        Session s = null;
        Transaction tx = null;
        try {
            if (acciones != null && !acciones.isEmpty()) {
                s = Sesion.getSesionComercial();
                tx = s.beginTransaction();
                tx.begin();
                int cantidadProcesados = 0;
                boolean realizarOtraOperacion;
                int cantidadAccionesArchivo = acciones.size();
                int cantidadAccionesConResultadoRegistrado = 0;
                for (CAS_TableBeanBindingFileExcelResultadoAcciones accion : acciones) {
                    realizarOtraOperacion = Boolean.FALSE;
                    TbAccion tbAccion = (TbAccion) s.get(TbAccion.class, accion.getIdAccion());
                    if (tbAccion != null) {
//                        System.out.println("***************idAccion: "+tbAccion.getIdAccion());
                        TbResultados tbResultados = (TbResultados) s.getNamedQuery("TbResultados.findByIdAccion").setLong("idAccion", tbAccion.getIdAccion()).uniqueResult();
                        if (tbResultados == null) {
                            String codEjecucion = accion.getCodEjecucion();
                            if (codEjecucion != null && !codEjecucion.isEmpty()) {
//                                System.out.println("****codEjecucion: "+codEjecucion);
                                Parametro parametroEjecucion = Parametro.getResultadoAcciones(codEjecucion);
                                if (parametroEjecucion != null) {
//                                    System.out.println("***parametroEjecucion.getVal(): "+parametroEjecucion.getVal());
                                    Date now = Calendar.getInstance().getTime();
                                    tbResultados = new TbResultados();
                                    tbResultados.setIdAccion(tbAccion.getIdAccion());
                                    tbResultados.setFechaEjecucion(accion.getFechaEjecucion());
                                    tbResultados.setFechaRegistro(now);
                                    tbResultados.setNroPapeleta(accion.getNumPapeleta());
                                    if (codEjecucion.equals(Parametro.idResultadoAccionT_NO_EJECUTADO.getVal())) {
                                        tbResultados.setFlagEjecutada(Boolean.FALSE);
                                    } else {
                                        tbResultados.setFlagEjecutada(Boolean.TRUE);
                                        if (accion.getCodAccion() == Parametro.IdTipoAccion_CierreMedioMetroTuberia.getInt() || accion.getCodAccion() == Parametro.IdTipoAccion_ReaperturaMedioMetroTuberia.getInt() || accion.getCodAccion() == Parametro.IdTipoAccion_LevantamientoConexionAgua.getInt() || accion.getCodAccion() == Parametro.IdTipoAccion_LevantamientoConexionDesague.getInt() || accion.getCodAccion() == Parametro.IdTipoAccion_LevantamientoConexionAguaVMA.getInt() || accion.getCodAccion() == Parametro.IdTipoAccion_LevantamientoConexionDesagueVMA.getInt()) {
                                            TbResultadoDetalle rd = new TbResultadoDetalle();
                                            rd.setIdAccion(tbAccion.getIdAccion());
                                            rd.setDniUsuarioRegistro(servicioUsuario.getDniUsuario());
                                            rd.setFechaRegistro(now);
                                            rd.setFlagAdicionales(accion.getFlagAdicionales());
                                            if (accion.getFlagAdicionales() != null && accion.getFlagAdicionales()) {
                                                rd.setTipoPavimentoAsfaltico(accion.getTipoPavimentoAsfalticoM2() != null ? new BigDecimal(accion.getTipoPavimentoAsfalticoM2().doubleValue()) : null);
                                                rd.setTipoPavimentoConcreto(accion.getTipoPavimentoConcretoM2() != null ? new BigDecimal(accion.getTipoPavimentoConcretoM2().doubleValue()) : null);
                                                rd.setTipoPavimentoMixto(accion.getTipoPavimentoMixtoM2() != null ? new BigDecimal(accion.getTipoPavimentoMixtoM2().doubleValue()) : null);
                                                rd.setTipoPavimentoVeredaConcreto(accion.getTipoPavimentoVeredaConcretoM2() != null ? new BigDecimal(accion.getTipoPavimentoVeredaConcretoM2().doubleValue()) : null);
                                                rd.setTipoPavimentoSardinel(accion.getTipoPavimentoSardinelM2() != null ? new BigDecimal(accion.getTipoPavimentoSardinelM2().doubleValue()) : null);
                                                rd.setTipoTerrenoNormalLongitud(accion.getTipoTerrenoNormalLongitudM() != null ? new BigDecimal(accion.getTipoTerrenoNormalLongitudM().doubleValue()) : null);
                                                rd.setTipoTerrenoNormalAncho(accion.getTipoTerrenoNormalAnchoM() != null ? new BigDecimal(accion.getTipoTerrenoNormalAnchoM().doubleValue()) : null);
                                                rd.setTipoTerrenoNormalAltura(accion.getTipoTerrenoNormalAlturaM() != null ? new BigDecimal(accion.getTipoTerrenoNormalAlturaM().doubleValue()) : null);
                                                rd.setTipoTerrenoRocosoLongitud(accion.getTipoTerrenoRocosoLongitudM() != null ? new BigDecimal(accion.getTipoTerrenoRocosoLongitudM().doubleValue()) : null);
                                                rd.setTipoTerrenoRocosoAncho(accion.getTipoTerrenoRocosoAnchoM() != null ? new BigDecimal(accion.getTipoTerrenoRocosoAnchoM().doubleValue()) : null);
                                                rd.setTipoTerrenoRocosoAltura(accion.getTipoTerrenoRocosoAlturaM() != null ? new BigDecimal(accion.getTipoTerrenoRocosoAlturaM().doubleValue()) : null);
                                                rd.setTipoTerrenoSemirocosoLongitud(accion.getTipoTerrenoSemirocosoLongitudM() != null ? new BigDecimal(accion.getTipoTerrenoSemirocosoLongitudM().doubleValue()) : null);
                                                rd.setTipoTerrenoSemirocosoAncho(accion.getTipoTerrenoSemirocosoAnchoM() != null ? new BigDecimal(accion.getTipoTerrenoSemirocosoAnchoM().doubleValue()) : null);
                                                rd.setTipoTerrenoSemirocosoAltura(accion.getTipoTerrenoSemirocosoAlturaM() != null ? new BigDecimal(accion.getTipoTerrenoSemirocosoAlturaM().doubleValue()) : null);
                                                rd.setEliminacionExcedenteLimpieza(accion.getEliminacionExcedenteLimpiezaM3() != null ? new BigDecimal(accion.getEliminacionExcedenteLimpiezaM3().doubleValue()) : null);//Si pasa m3 de eliminacion
                                            }
                                            rd.setFlagRetiroCaja(accion.getFlagRetiroCaja());
                                            s.save(rd);
                                        }
                                        
                                    }
                                    tbResultados.setObservacion(accion.getObservacionEjecucion());
                                    String codTipoObservacion = accion.getCodTipoObservacion();
                                    if (codTipoObservacion != null && !codTipoObservacion.isEmpty()) {
                                        TbTipoObservacion tbTipoObservacion = (TbTipoObservacion) s.getNamedQuery("TbTipoObservacion.findByCodTipoObservacion").setString("codTipoObservacion", codTipoObservacion).uniqueResult();
                                        if (tbTipoObservacion != null) {
                                            tbResultados.setTbTipoObservacion(tbTipoObservacion);
                                            if (!tbTipoObservacion.getFlagImpedimento()) {
                                                realizarOtraOperacion = Boolean.TRUE;
                                            } else { // ES IMPEDIMENTO
                                                if (tbTipoObservacion.getTipoImpedimento().equals(Parametro.idTipoObservaciobImpedimento_IMPEDIMENTO_PERMANENTE.getVal())) {
                                                    TbSuministro tbSuministro = tbAccion.getTbAccionCliente().getTbSuministro();
                                                    if (tbSuministro != null) {
                                                        TbPeriodo tbPeriodoActual = this.administrarPadronLecturasDAOLocal.buscarPeriodoActual(s);
                                                        TbClienteImpedimento tbClienteImpedimentoInsertar = null;
                                                        TbClienteImpedimento tbClienteImpedimento = (TbClienteImpedimento) s.getNamedQuery("TbClienteImpedimento.findUltimoImpedimentoNumInscripcion").setLong("numInscripcion", tbSuministro.getNumInscripcion()).setMaxResults(1).uniqueResult();
                                                        if (tbClienteImpedimento != null) {
                                                            if (tbClienteImpedimento.getTbTipoObservacion().getCodTipoObservacion().equals(tbTipoObservacion.getCodTipoObservacion()) && !tbClienteImpedimento.getSubsanado()) {
                                                                tbClienteImpedimento.setFechaActualizacionImpedimento(now);
                                                                s.update(tbClienteImpedimento);
                                                            } else tbClienteImpedimentoInsertar = new TbClienteImpedimento();                                                            
                                                        } else tbClienteImpedimentoInsertar = new TbClienteImpedimento();
                                                        
                                                        if (tbClienteImpedimentoInsertar != null) {
                                                            tbClienteImpedimentoInsertar.setTbSuministro(tbSuministro);
                                                            tbClienteImpedimentoInsertar.setTbTipoObservacion(tbTipoObservacion);
                                                            tbClienteImpedimentoInsertar.setIdPeriodoAnio(tbPeriodoActual.getTbPeriodoPK().getIdPeriodoAnio());
                                                            tbClienteImpedimentoInsertar.setIdPeriodoMes(tbPeriodoActual.getTbPeriodoPK().getIdPeriodoMes());
                                                            tbClienteImpedimentoInsertar.setFechaImpedimento(now);
                                                            tbClienteImpedimentoInsertar.setFechaActualizacionImpedimento(now);
                                                            tbClienteImpedimentoInsertar.setSubsanado(Boolean.FALSE);
                                                            s.save(tbClienteImpedimentoInsertar);
                                                        }
                                                    }
                                                }
                                            }
                                        }

                                    } else realizarOtraOperacion = Boolean.TRUE;                                   
                                    tbResultados.setIdUsuario(servicioUsuario.getDniUsuario());
                                    tbResultados.setTbAccion(tbAccion);
                                    s.save(tbResultados);
                                    if (realizarOtraOperacion) {
                                        cambiarSituacionConexionAgregarCargoEjecucionAccion(tbAccion, tbResultados, s);
                                        ingresandoLecturaCorteReapertura(accion, tbAccion, tbResultados, s);
                                    }
                                    cantidadProcesados++;
                                }
                            }

                        } else cantidadAccionesConResultadoRegistrado++;
                    }

                }
//                System.out.println("******cantidadProcesados: "+cantidadProcesados);
                if (cantidadProcesados > 0) tx.commit();
                else
                    if (cantidadAccionesConResultadoRegistrado == cantidadAccionesArchivo) {
                        throw new ExceptionAdministrarResultadoAcciones(ExceptionAdministrarResultadoAcciones.ErrorResultadoAcciones.TODAS_ACCIONES_ARCHIVO_TIENEN_RESULTADO);
                    } else throw new ExceptionAdministrarResultadoAcciones(ExceptionAdministrarResultadoAcciones.ErrorResultadoAcciones.TODAS_ACCIONES_ARCHIVO_NO_TIENEN_RESULTADO);
            }

        } catch (Exception e) {
            if (tx != null) tx.rollback();
            e.printStackTrace();
            throw e;
        } finally {
            Sesion.cerrarSession(s);
        }
    }

    @Override
    public void actualizarTbResultados(TbResultados tbResultados) throws Exception {
        Session s = null;
        try {
            s = Sesion.getSesionComercial();
            s.update(tbResultados);
            s.flush();
        } finally {
            Sesion.cerrarSession(s);
        }
    }
    private boolean solicitoReaperturaProximoMes(List<TbSolicitudServiciosSolicitados> listaTbSolicitudServiciosSolicitados){
        boolean flag = Boolean.FALSE;
        if(listaTbSolicitudServiciosSolicitados != null && !listaTbSolicitudServiciosSolicitados.isEmpty()){
            for (TbSolicitudServiciosSolicitados tbSolicitudServiciosSolicitados : listaTbSolicitudServiciosSolicitados) {
                if (tbSolicitudServiciosSolicitados.getTbSolicitudServiciosSolicitadosPK().getNumServicio() == Parametro.SERVICIO_REAPERTURA_CARGAR_PROXIMO_MES.getInt() || tbSolicitudServiciosSolicitados.getTbSolicitudServiciosSolicitadosPK().getNumServicio() == Parametro.SERVICIO_REAPERTURA_DRASTICA_CARGAR_PROXIMO_MES.getInt() || tbSolicitudServiciosSolicitados.getTbSolicitudServiciosSolicitadosPK().getNumServicio() == Parametro.SERVICIO_ReaperturaConexAguaPotableConcepCargarFacturacion.getInt() || tbSolicitudServiciosSolicitados.getTbSolicitudServiciosSolicitadosPK().getNumServicio() == Parametro.SERVICIO_ReaperturaReposicionMedioMetroTuberiaConcepCargarFacturacion.getInt() || tbSolicitudServiciosSolicitados.getTbSolicitudServiciosSolicitadosPK().getNumServicio() == Parametro.SERVICIO_ReaperturaCortesEspecialesCargarFacturacion.getInt()) {
                    flag = Boolean.TRUE;
                    break;
                }
            }
        }
        return flag;
    }
    
    private Boolean solicitoReaperturaDrasticaPagadaPeroConAdicionalPendiente(List<TbSolicitudServiciosSolicitados> listaTbSolicitudServiciosSolicitados) {
        Boolean flag = Boolean.FALSE;
        if (listaTbSolicitudServiciosSolicitados != null && !listaTbSolicitudServiciosSolicitados.isEmpty()) {
            for (TbSolicitudServiciosSolicitados tbSolicitudServiciosSolicitados : listaTbSolicitudServiciosSolicitados) {
                if (tbSolicitudServiciosSolicitados.getTbSolicitudServiciosSolicitadosPK().getNumServicio() == Parametro.SERVICIO_ReaperturaReposicionMedioMetroTuberiaAguaPotable.getInt()) {
                    flag = Boolean.TRUE;
                    break;
                }
            }
        }
        return flag;
    }
    
    private Map<String, Boolean> tieneSolicitudReaperturaAguaPosteriorCorte(Session s,Long numSuministro,TbAccion tbAccion){
        Map<String, Boolean> nombreMap = new HashMap<String, Boolean>();
        Boolean tieneSolicitudReaperturaAguaPosteriorCorte = Boolean.FALSE;
        Boolean cargarCargoCorte = Boolean.TRUE;
        
        List<TbSolicitudServicio> listaTbSolicitudServicio = null;
        if(numSuministro != null){
            listaTbSolicitudServicio = s.getNamedQuery("TbSolicitudServicio.findBySuministroFechaRegistroEstadoSolicitud")
                    .setLong("numInscripcion", numSuministro)
                    .setTimestamp("fecha", tbAccion.getFechaRegistro())
                    .setString("idEstadoAtencionT", Parametro.IdEstadoAtencionSolicitudT_ANULADO.getVal())
                    .list();
            if(listaTbSolicitudServicio != null && !listaTbSolicitudServicio.isEmpty()){
                forListaSolicitudes:
                for(TbSolicitudServicio tbSolicitudServicio : listaTbSolicitudServicio){
                    List<TbSolicitudServiciosSolicitados> listaTbSolicitudServiciosSolicitados = s.getNamedQuery("TbSolicitudServiciosSolicitados.findByNumSolicitud")
                        .setLong("numSolicitud", tbSolicitudServicio.getNumSolicitud()).list();
                    if(listaTbSolicitudServiciosSolicitados != null && !listaTbSolicitudServiciosSolicitados.isEmpty()){
                        forListaSolicitudServiciosSolicitados:
                        for (TbSolicitudServiciosSolicitados tbSolicitudServiciosSolicitados : listaTbSolicitudServiciosSolicitados) {
                            if (tbSolicitudServiciosSolicitados.getTbSolicitudServiciosSolicitadosPK().getNumServicio() == Parametro.SERVICIO_REAPERTURA_CONEXION_AGUA_POTABLE.getInt() || tbSolicitudServiciosSolicitados.getTbSolicitudServiciosSolicitadosPK().getNumServicio() == Parametro.SERVICIO_REAPERTURA_REPOSICION_MEDIO_METRO_TUBERIA.getInt()||tbSolicitudServiciosSolicitados.getTbSolicitudServiciosSolicitadosPK().getNumServicio() == Parametro.SERVICIO_ReaperturaConexionDomiciliariaAguaPotable.getInt() || tbSolicitudServiciosSolicitados.getTbSolicitudServiciosSolicitadosPK().getNumServicio() == Parametro.SERVICIO_ReaperturaReposicionMedioMetroTuberiaAguaPotable.getInt() || tbSolicitudServiciosSolicitados.getTbSolicitudServiciosSolicitadosPK().getNumServicio() == Parametro.SERVICIO_ReaperturaCortesEspeciales.getInt()) {
                                tieneSolicitudReaperturaAguaPosteriorCorte = Boolean.TRUE;
                                cargarCargoCorte = Boolean.FALSE;
                                break forListaSolicitudes;
                            }
                            if(tbSolicitudServiciosSolicitados.getTbSolicitudServiciosSolicitadosPK().getNumServicio() == Parametro.SERVICIO_REAPERTURA_CARGAR_PROXIMO_MES.getInt() || tbSolicitudServiciosSolicitados.getTbSolicitudServiciosSolicitadosPK().getNumServicio() == Parametro.SERVICIO_REAPERTURA_DRASTICA_CARGAR_PROXIMO_MES.getInt() || tbSolicitudServiciosSolicitados.getTbSolicitudServiciosSolicitadosPK().getNumServicio() == Parametro.SERVICIO_ReaperturaConexAguaPotableConcepCargarFacturacion.getInt() || tbSolicitudServiciosSolicitados.getTbSolicitudServiciosSolicitadosPK().getNumServicio() == Parametro.SERVICIO_ReaperturaReposicionMedioMetroTuberiaConcepCargarFacturacion.getInt()){
                                tieneSolicitudReaperturaAguaPosteriorCorte = Boolean.TRUE;
                                break forListaSolicitudes;
                            }
                        }
                    }
                }
            }
        }
        nombreMap.put("tieneSolicitudReaperturaAguaPosteriorCorte", tieneSolicitudReaperturaAguaPosteriorCorte);
        nombreMap.put("cargarCargoCorte", cargarCargoCorte);
        return nombreMap;
    }
    
    private Map<String, Boolean> tieneSolicitudReaperturaDesaguePosteriorCorte(Session s,Long numSuministro,TbAccion tbAccion){
        Map<String, Boolean> nombreMap = new HashMap<String, Boolean>();
        Boolean tieneSolicitudReaperturaDesaguePosteriorCorte = Boolean.FALSE;
        Boolean cargarCargoCorte = Boolean.TRUE;
        
        List<TbSolicitudServicio> listaTbSolicitudServicio = null;
        if(numSuministro != null){
            listaTbSolicitudServicio = s.getNamedQuery("TbSolicitudServicio.findBySuministroFechaRegistroEstadoSolicitud")
                    .setLong("numInscripcion", numSuministro)
                    .setTimestamp("fecha", tbAccion.getFechaRegistro())
                    .setString("idEstadoAtencionT", Parametro.IdEstadoAtencionSolicitudT_ANULADO.getVal())
                    .list();
            if(listaTbSolicitudServicio != null && !listaTbSolicitudServicio.isEmpty()){
                forListaSolicitudes:
                for(TbSolicitudServicio tbSolicitudServicio : listaTbSolicitudServicio){
                    List<TbSolicitudServiciosSolicitados> listaTbSolicitudServiciosSolicitados = s.getNamedQuery("TbSolicitudServiciosSolicitados.findByNumSolicitud")
                        .setLong("numSolicitud", tbSolicitudServicio.getNumSolicitud()).list();
                    if(listaTbSolicitudServiciosSolicitados != null && !listaTbSolicitudServiciosSolicitados.isEmpty()){
                        forListaSolicitudServiciosSolicitados:
                        for (TbSolicitudServiciosSolicitados tbSolicitudServiciosSolicitados : listaTbSolicitudServiciosSolicitados) {
                            if (tbSolicitudServiciosSolicitados.getTbSolicitudServiciosSolicitadosPK().getNumServicio() == Parametro.SERVICIO_ReaperturaDesagueCajaRegistro.getInt()) {
                                tieneSolicitudReaperturaDesaguePosteriorCorte = Boolean.TRUE;
                                cargarCargoCorte = Boolean.FALSE;
                                break forListaSolicitudes;
                            }
                        }
                    }
                }
            }
        }
        nombreMap.put("tieneSolicitudReaperturaDesaguePosteriorCorte", tieneSolicitudReaperturaDesaguePosteriorCorte);
        nombreMap.put("cargarCargoCorte", cargarCargoCorte);
        return nombreMap;
    }
    
    private void cambiarSituacionConexionAgregarCargoEjecucionAccion(TbAccion tbAccion, TbResultados tbResultados, Session s) throws Exception {
        int codTipoAccion = tbAccion.getTbTipoClasificacionAccionArea().getTbTipoAccion().getCodTipoAccion();
//        System.out.println("***************ANTES DE OBTENER SUMINISTRO ATRAVES DE tbAccion.getTbAccionCliente()");
        TbSuministro tbSuministro = tbAccion.getTbAccionCliente().getTbSuministro();
//        System.out.println("*****tbSuministro.getNumInscripcion(): "+tbSuministro.getNumInscripcion());
        Long numSolicitud = tbAccion.getTbAccionCliente().getNumSolicitud();
        Parametro tipoAccionCorteReaperturaLevantamiento = Parametro.getTipoAccionCorteReaperturaLevantamiento(String.valueOf(codTipoAccion));
        String desTipoAccionCorteReaperturaLevantamiento = tipoAccionCorteReaperturaLevantamiento != null ? Parametro.getTipoAccionCorteReaperturaLevantamiento(String.valueOf(codTipoAccion)).getDescripcion() : "";
        int idPeriodoAnioAsignar;
        int idPeriodoMesAsignar;
        TbPeriodo tbPeriodoActual;
        boolean facturacionGenerada;
        boolean esCorte = Boolean.FALSE;
        boolean esReapertura = Boolean.FALSE;
        boolean esLevantamientoAmbasConexiones = Boolean.FALSE;
        boolean esLevantamientoUnaConexion = Boolean.FALSE;
        boolean solicitoReaperturaProximoMes = Boolean.FALSE;
        boolean tieneSolicitudReaperturaAguaPosteriorCorte = Boolean.FALSE;
        boolean tieneSolicitudReaperturaDesaguePosteriorCorte = Boolean.FALSE;
        boolean esCorteAPeticion = Boolean.FALSE;
        Boolean esReaperturaDrasticaPagadaPeroConAdicionalPendiente = Boolean.FALSE;
        Boolean cargarCargoCorte;
        Double montoAdicional = new Double(0);
        Map<String, Boolean> nombreMap;
        TbResultadoDetalle tbResultadoDetalle = null;
        ServicioMontoAdicional servicioMontoAdicional = null;
        if (tbSuministro != null) {
            if(tbResultados!=null && tbResultados.getFlagEjecutada()){
                tbPeriodoActual = this.administrarPadronLecturasDAOLocal.buscarPeriodoActual(s);
                if (tbPeriodoActual == null) {
                    throw new ExceptionComercial("NO HAY PERIODO ABIERTO");
                }
//                System.out.println("************************OBTENIENDO facturacionGenerada");
                facturacionGenerada = this.administrarReciboDAOLocal.verificarFacturacionGeneradaSuministro(s, tbPeriodoActual.getTbPeriodoPK().getIdPeriodoAnio(), tbPeriodoActual.getTbPeriodoPK().getIdPeriodoMes(),tbSuministro.getNumInscripcion());
//                System.out.println("************************facturacionGenerada: "+facturacionGenerada);
                if (!facturacionGenerada) {
                    idPeriodoAnioAsignar = tbPeriodoActual.getTbPeriodoPK().getIdPeriodoAnio();
                    idPeriodoMesAsignar = tbPeriodoActual.getTbPeriodoPK().getIdPeriodoMes();
                } else {
                    if (tbPeriodoActual.getTbPeriodoPK().getIdPeriodoMes() == Parametro.idMes_DICIEMBRE.getInt()) {
                        idPeriodoAnioAsignar = tbPeriodoActual.getTbPeriodoPK().getIdPeriodoAnio() + 1;
                        idPeriodoMesAsignar = Parametro.idMes_ENERO.getInt();
                    } else {
                        idPeriodoAnioAsignar = tbPeriodoActual.getTbPeriodoPK().getIdPeriodoAnio();
                        idPeriodoMesAsignar = tbPeriodoActual.getTbPeriodoPK().getIdPeriodoMes() + 1;
                    }
                }
                TbConexionAgua tbConexionAgua = null;
                TbConexionDesague tbConexionDesague = null;
                TbServicio tbServicio = null;
                if(numSolicitud != null){
                    List<TbSolicitudServiciosSolicitados> listaTbSolicitudServiciosSolicitados = s.getNamedQuery("TbSolicitudServiciosSolicitados.findByNumSolicitud").setLong("numSolicitud", numSolicitud).list();
                    solicitoReaperturaProximoMes = solicitoReaperturaProximoMes(listaTbSolicitudServiciosSolicitados);
                    esReaperturaDrasticaPagadaPeroConAdicionalPendiente = solicitoReaperturaDrasticaPagadaPeroConAdicionalPendiente(listaTbSolicitudServiciosSolicitados);
                }
                if(tipoAccionCorteReaperturaLevantamiento != null){
                    switch (tipoAccionCorteReaperturaLevantamiento) {
                        case IdTipoAccion_CierreSimpleActivos:
                        case IdTipoAccion_CortePorAutoReapertura:
                            nombreMap = tieneSolicitudReaperturaAguaPosteriorCorte(s, tbSuministro.getNumInscripcion(), tbAccion);
                            tieneSolicitudReaperturaAguaPosteriorCorte = nombreMap.get("tieneSolicitudReaperturaAguaPosteriorCorte");
                            cargarCargoCorte = nombreMap.get("cargarCargoCorte");
                            if(cargarCargoCorte) tbServicio = (TbServicio) s.getNamedQuery("TbServicio.findByNumServicio").setLong("numServicio", Parametro.SERVICIO_CierreConexionDomiciliariaAguaPotable.getInt()).uniqueResult();                            
                            tbConexionAgua = (TbConexionAgua)s.getNamedQuery("TbConexionAgua.findByNumInscripcion").setLong("numInscripcion", tbSuministro.getNumInscripcion()).uniqueResult();
                            if(tbConexionAgua == null) throw new ExceptionAdministrarResultadoAcciones(ExceptionAdministrarResultadoAcciones.ErrorResultadoAcciones.CONEXION_NO_ENCONTRADA_AGUA);
                            tbConexionAgua.setIdSituacionConaguaT(Parametro.IdSituacionConexion_CORTADA.getVal());
                            esCorte = Boolean.TRUE;
                            //SEGÚN MEMORANDUM N° 033-2019-EPS GRAU SA -310
                            tbConexionDesague = (TbConexionDesague)s.getNamedQuery("TbConexionDesague.findByNumInscripcion")
                            .setLong("numInscripcion", tbSuministro.getNumInscripcion())
                            .uniqueResult();
                            if(tbConexionDesague != null && tbConexionDesague.getIdSituacionCodesaT().equals(Parametro.IdSituacionConexion_ACTIVA.getVal())) tbConexionDesague.setIdSituacionCodesaT(Parametro.IdSituacionConexion_CORTADA.getVal());
                            break;
                        case IdTipoAccion_CierreSimpleAguaPorExcesoVMA:
                            nombreMap = tieneSolicitudReaperturaAguaPosteriorCorte(s, tbSuministro.getNumInscripcion(), tbAccion);
                            tieneSolicitudReaperturaAguaPosteriorCorte = nombreMap.get("tieneSolicitudReaperturaAguaPosteriorCorte");
                            cargarCargoCorte = nombreMap.get("cargarCargoCorte");
                            tbServicio = (TbServicio) s.getNamedQuery("TbServicio.findByNumServicio").setLong("numServicio", Parametro.SERVICIO_CierreSimpleAguaPorExcesoVMA.getInt()).uniqueResult();                     
                            tbConexionAgua = (TbConexionAgua)s.getNamedQuery("TbConexionAgua.findByNumInscripcion").setLong("numInscripcion", tbSuministro.getNumInscripcion()).uniqueResult();
                            if(tbConexionAgua == null) throw new ExceptionAdministrarResultadoAcciones(ExceptionAdministrarResultadoAcciones.ErrorResultadoAcciones.CONEXION_NO_ENCONTRADA_AGUA);                            
                            tbConexionAgua.setIdSituacionConaguaT(Parametro.IdSituacionConexion_CORTADA.getVal());
                            esCorte = Boolean.TRUE;
                            break;
                        case IdTipoAccion_CierreSimpleAguaPorOposicionMuestroInopinadoVMA:
                            nombreMap = tieneSolicitudReaperturaAguaPosteriorCorte(s, tbSuministro.getNumInscripcion(), tbAccion);
                            tieneSolicitudReaperturaAguaPosteriorCorte = nombreMap.get("tieneSolicitudReaperturaAguaPosteriorCorte");
                            cargarCargoCorte = nombreMap.get("cargarCargoCorte");
                            tbServicio = (TbServicio) s.getNamedQuery("TbServicio.findByNumServicio").setLong("numServicio", Parametro.SERVICIO_CierreSimpleAguaPorOposicionMonitoreoInopinadoVMA.getInt()).uniqueResult();                     
                            tbConexionAgua = (TbConexionAgua)s.getNamedQuery("TbConexionAgua.findByNumInscripcion").setLong("numInscripcion", tbSuministro.getNumInscripcion()).uniqueResult();
                            if(tbConexionAgua == null) throw new ExceptionAdministrarResultadoAcciones(ExceptionAdministrarResultadoAcciones.ErrorResultadoAcciones.CONEXION_NO_ENCONTRADA_AGUA);                            
                            tbConexionAgua.setIdSituacionConaguaT(Parametro.IdSituacionConexion_CORTADA.getVal());
                            esCorte = Boolean.TRUE;
                            break;
                        case IdTipoAccion_CierreSimpleAguaPorControlDocumentacionVMA:
                            nombreMap = tieneSolicitudReaperturaAguaPosteriorCorte(s, tbSuministro.getNumInscripcion(), tbAccion);
                            tieneSolicitudReaperturaAguaPosteriorCorte = nombreMap.get("tieneSolicitudReaperturaAguaPosteriorCorte");
                            cargarCargoCorte = nombreMap.get("cargarCargoCorte");
                            tbServicio = (TbServicio) s.getNamedQuery("TbServicio.findByNumServicio").setLong("numServicio", Parametro.SERVICIO_CierreSimpleAguaPorControlDocumentacionVMA.getInt()).uniqueResult();                     
                            tbConexionAgua = (TbConexionAgua)s.getNamedQuery("TbConexionAgua.findByNumInscripcion").setLong("numInscripcion", tbSuministro.getNumInscripcion()).uniqueResult();
                            if(tbConexionAgua == null) throw new ExceptionAdministrarResultadoAcciones(ExceptionAdministrarResultadoAcciones.ErrorResultadoAcciones.CONEXION_NO_ENCONTRADA_AGUA);                            
                            tbConexionAgua.setIdSituacionConaguaT(Parametro.IdSituacionConexion_CORTADA.getVal());
                            esCorte = Boolean.TRUE;
                            break;
                        case IdTipoAccion_CierreMedioMetroTuberia:
                            nombreMap = tieneSolicitudReaperturaAguaPosteriorCorte(s, tbSuministro.getNumInscripcion(), tbAccion);
                            tieneSolicitudReaperturaAguaPosteriorCorte = nombreMap.get("tieneSolicitudReaperturaAguaPosteriorCorte");
                            cargarCargoCorte = nombreMap.get("cargarCargoCorte");
                            if (cargarCargoCorte) {
                                tbServicio = (TbServicio) s.getNamedQuery("TbServicio.findByNumServicio").setLong("numServicio", Parametro.SERVICIO_CierreRetiroMedioMetroConexionDomiciliariaAguaPotable.getInt()).uniqueResult();
                                tbResultadoDetalle = (TbResultadoDetalle) s.getNamedQuery("TbResultadoDetalle.findByIdAccion").setLong("idAccion", tbAccion.getIdAccion()).uniqueResult();
                                montoAdicional = montoAdicionalCierreDrasticoMedioMetroAgua(tbResultadoDetalle, s);
                            }                      
                            tbConexionAgua = (TbConexionAgua)s.getNamedQuery("TbConexionAgua.findByNumInscripcion").setLong("numInscripcion", tbSuministro.getNumInscripcion()).uniqueResult();
                            if(tbConexionAgua == null) throw new ExceptionAdministrarResultadoAcciones(ExceptionAdministrarResultadoAcciones.ErrorResultadoAcciones.CONEXION_NO_ENCONTRADA_AGUA);                            
                            tbConexionAgua.setIdSituacionConaguaT(Parametro.IdSituacionConexion_CORTADA.getVal());
                            esCorte = Boolean.TRUE;
                            //SEGÚN MEMORANDUM N° 033-2019-EPS GRAU SA -310
                            tbConexionDesague = (TbConexionDesague)s.getNamedQuery("TbConexionDesague.findByNumInscripcion").setLong("numInscripcion", tbSuministro.getNumInscripcion()).uniqueResult();
                            if(tbConexionDesague != null && tbConexionDesague.getIdSituacionCodesaT().equals(Parametro.IdSituacionConexion_ACTIVA.getVal())) tbConexionDesague.setIdSituacionCodesaT(Parametro.IdSituacionConexion_CORTADA.getVal());                            
                            break;
                        case IdTipoAccion_CierreMedioMetroPorExcesoVMA:
                            nombreMap = tieneSolicitudReaperturaAguaPosteriorCorte(s, tbSuministro.getNumInscripcion(), tbAccion);
                            tieneSolicitudReaperturaAguaPosteriorCorte = nombreMap.get("tieneSolicitudReaperturaAguaPosteriorCorte");
                            cargarCargoCorte = nombreMap.get("cargarCargoCorte");
                            tbServicio = (TbServicio) s.getNamedQuery("TbServicio.findByNumServicio").setLong("numServicio", Parametro.SERVICIO_CierreMedioMetroTuberiaAguaPorExcesoVMA.getInt()).uniqueResult();                     
                            tbConexionAgua = (TbConexionAgua)s.getNamedQuery("TbConexionAgua.findByNumInscripcion").setLong("numInscripcion", tbSuministro.getNumInscripcion()).uniqueResult();
                            if(tbConexionAgua == null) throw new ExceptionAdministrarResultadoAcciones(ExceptionAdministrarResultadoAcciones.ErrorResultadoAcciones.CONEXION_NO_ENCONTRADA_AGUA);                            
                            tbConexionAgua.setIdSituacionConaguaT(Parametro.IdSituacionConexion_CORTADA.getVal());
                            esCorte = Boolean.TRUE;
                            break;
                        case IdTipoAccion_CierreMedioMetroPorOposicionMuestroInopinadoVMA:
                            nombreMap = tieneSolicitudReaperturaAguaPosteriorCorte(s, tbSuministro.getNumInscripcion(), tbAccion);
                            tieneSolicitudReaperturaAguaPosteriorCorte = nombreMap.get("tieneSolicitudReaperturaAguaPosteriorCorte");
                            cargarCargoCorte = nombreMap.get("cargarCargoCorte");
                            tbServicio = (TbServicio) s.getNamedQuery("TbServicio.findByNumServicio").setLong("numServicio", Parametro.SERVICIO_CierreMedioMetroTuberiaAguaPorOposicionMonitoreoInopinadoVMA.getInt()).uniqueResult();                     
                            tbConexionAgua = (TbConexionAgua)s.getNamedQuery("TbConexionAgua.findByNumInscripcion").setLong("numInscripcion", tbSuministro.getNumInscripcion()).uniqueResult();
                            if(tbConexionAgua == null) throw new ExceptionAdministrarResultadoAcciones(ExceptionAdministrarResultadoAcciones.ErrorResultadoAcciones.CONEXION_NO_ENCONTRADA_AGUA);                            
                            tbConexionAgua.setIdSituacionConaguaT(Parametro.IdSituacionConexion_CORTADA.getVal());
                            esCorte = Boolean.TRUE;
                            break;
                        case IdTipoAccion_CierreMedioMetroPorControlDocumentacionVMA:
                            nombreMap = tieneSolicitudReaperturaAguaPosteriorCorte(s, tbSuministro.getNumInscripcion(), tbAccion);
                            tieneSolicitudReaperturaAguaPosteriorCorte = nombreMap.get("tieneSolicitudReaperturaAguaPosteriorCorte");
                            cargarCargoCorte = nombreMap.get("cargarCargoCorte");
                            tbServicio = (TbServicio) s.getNamedQuery("TbServicio.findByNumServicio").setLong("numServicio", Parametro.SERVICIO_CierreMedioMetroTuberiaAguaPorControlDocumentacion.getInt()).uniqueResult();                     
                            tbConexionAgua = (TbConexionAgua)s.getNamedQuery("TbConexionAgua.findByNumInscripcion").setLong("numInscripcion", tbSuministro.getNumInscripcion()).uniqueResult();
                            if(tbConexionAgua == null) throw new ExceptionAdministrarResultadoAcciones(ExceptionAdministrarResultadoAcciones.ErrorResultadoAcciones.CONEXION_NO_ENCONTRADA_AGUA);                            
                            tbConexionAgua.setIdSituacionConaguaT(Parametro.IdSituacionConexion_CORTADA.getVal());
                            esCorte = Boolean.TRUE;
                            break;
                        case IdTipoAccion_CorteTemporalServicioDeAguaAPeticion:
                            tbServicio = (TbServicio) s.getNamedQuery("TbServicio.findByNumServicio").setLong("numServicio", Parametro.SERVICIO_CierreConexionDomiciliariaAguaPotable.getInt()).uniqueResult();
                            tbConexionAgua = (TbConexionAgua)s.getNamedQuery("TbConexionAgua.findByNumInscripcion").setLong("numInscripcion", tbSuministro.getNumInscripcion()).uniqueResult();
                            if(tbConexionAgua == null) throw new ExceptionAdministrarResultadoAcciones(ExceptionAdministrarResultadoAcciones.ErrorResultadoAcciones.CONEXION_NO_ENCONTRADA_AGUA);
                            tbConexionAgua.setIdSituacionConaguaT(Parametro.IdSituacionConexion_CORTADA.getVal());
                            esCorte = Boolean.TRUE;
                            tieneSolicitudReaperturaAguaPosteriorCorte = Boolean.FALSE;
                            esCorteAPeticion = Boolean.TRUE;
                            //SEGÚN MEMORANDUM N° 033-2019-EPS GRAU SA -310
                            tbConexionDesague = (TbConexionDesague)s.getNamedQuery("TbConexionDesague.findByNumInscripcion").setLong("numInscripcion", tbSuministro.getNumInscripcion()).uniqueResult();
                            if(tbConexionDesague != null && tbConexionDesague.getIdSituacionCodesaT().equals(Parametro.IdSituacionConexion_ACTIVA.getVal())) tbConexionDesague.setIdSituacionCodesaT(Parametro.IdSituacionConexion_CORTADA.getVal());
                            break;
                        case IdTipoAccion_ReaperturaSimpleActivos:
                        case IdTipoAccion_ReaperturaSimpleInacActivos:
                            if(solicitoReaperturaProximoMes) tbServicio = (TbServicio) s.getNamedQuery("TbServicio.findByNumServicio").setLong("numServicio", Parametro.SERVICIO_ReaperturaConexionDomiciliariaAguaPotable.getInt()).uniqueResult();
                            tbConexionAgua = (TbConexionAgua)s.getNamedQuery("TbConexionAgua.findByNumInscripcion").setLong("numInscripcion", tbSuministro.getNumInscripcion()).uniqueResult();
                            if(tbConexionAgua == null) throw new ExceptionAdministrarResultadoAcciones(ExceptionAdministrarResultadoAcciones.ErrorResultadoAcciones.CONEXION_NO_ENCONTRADA_AGUA);                            
                            tbConexionAgua.setIdSituacionConaguaT(Parametro.IdSituacionConexion_ACTIVA.getVal());
                            esReapertura = Boolean.TRUE;
                            tieneSolicitudReaperturaAguaPosteriorCorte = Boolean.FALSE;
                            //SEGÚN CORREO ELECTRÓNICO DEL SR. ENRIQUE CAVERO DEL DÍA 19/02/2019
                            tbConexionDesague = (TbConexionDesague)s.getNamedQuery("TbConexionDesague.findByNumInscripcion").setLong("numInscripcion", tbSuministro.getNumInscripcion()).uniqueResult();
                            if(tbConexionDesague != null && tbConexionDesague.getIdSituacionCodesaT().equals(Parametro.IdSituacionConexion_CORTADA.getVal())) tbConexionDesague.setIdSituacionCodesaT(Parametro.IdSituacionConexion_ACTIVA.getVal());
                            break;
                        case IdTipoAccion_ReaperturaSimpleAguaPorAdecuacionVMA:
                            tbServicio = (TbServicio) s.getNamedQuery("TbServicio.findByNumServicio").setLong("numServicio", Parametro.SERVICIO_ReaperturaSimpleAguaPorAdecuacionVMA.getInt()).uniqueResult();
                            tbConexionAgua = (TbConexionAgua)s.getNamedQuery("TbConexionAgua.findByNumInscripcion").setLong("numInscripcion", tbSuministro.getNumInscripcion()).uniqueResult();
                            if(tbConexionAgua == null) throw new ExceptionAdministrarResultadoAcciones(ExceptionAdministrarResultadoAcciones.ErrorResultadoAcciones.CONEXION_NO_ENCONTRADA_AGUA);
                            tbConexionAgua.setIdSituacionConaguaT(Parametro.IdSituacionConexion_ACTIVA.getVal());
                            esReapertura = Boolean.TRUE;
                            tieneSolicitudReaperturaAguaPosteriorCorte = Boolean.FALSE;
                            break;
                        case IdTipoAccion_ReaperturaSimpleAguaPorConfirmacionMuestroInopinadoVMA:
                            tbServicio = (TbServicio) s.getNamedQuery("TbServicio.findByNumServicio").setLong("numServicio", Parametro.SERVICIO_ReaperturaSimpleAguaPorConfirmacionMonitoreoInopinadoVMA.getInt()).uniqueResult();
                            tbConexionAgua = (TbConexionAgua)s.getNamedQuery("TbConexionAgua.findByNumInscripcion").setLong("numInscripcion", tbSuministro.getNumInscripcion()).uniqueResult();
                            if(tbConexionAgua == null) throw new ExceptionAdministrarResultadoAcciones(ExceptionAdministrarResultadoAcciones.ErrorResultadoAcciones.CONEXION_NO_ENCONTRADA_AGUA);
                            tbConexionAgua.setIdSituacionConaguaT(Parametro.IdSituacionConexion_ACTIVA.getVal());
                            esReapertura = Boolean.TRUE;
                            tieneSolicitudReaperturaAguaPosteriorCorte = Boolean.FALSE;
                            break;
                        case IdTipoAccion_ReaperturaSimpleAguaPorControlDocumentacionVMA:
                            tbServicio = (TbServicio) s.getNamedQuery("TbServicio.findByNumServicio").setLong("numServicio", Parametro.SERVICIO_ReaperturaSimpleAguaPorControlDocumentacionVMA.getInt()).uniqueResult();
                            tbConexionAgua = (TbConexionAgua)s.getNamedQuery("TbConexionAgua.findByNumInscripcion").setLong("numInscripcion", tbSuministro.getNumInscripcion()).uniqueResult();
                            if(tbConexionAgua == null) throw new ExceptionAdministrarResultadoAcciones(ExceptionAdministrarResultadoAcciones.ErrorResultadoAcciones.CONEXION_NO_ENCONTRADA_AGUA);
                            tbConexionAgua.setIdSituacionConaguaT(Parametro.IdSituacionConexion_ACTIVA.getVal());
                            esReapertura = Boolean.TRUE;
                            tieneSolicitudReaperturaAguaPosteriorCorte = Boolean.FALSE;
                            break;
                        case IdTipoAccion_ReaperturaMedioMetroTuberia:
                            if (solicitoReaperturaProximoMes || esReaperturaDrasticaPagadaPeroConAdicionalPendiente) {
                                tbServicio = (TbServicio) s.getNamedQuery("TbServicio.findByNumServicio").setLong("numServicio", Parametro.SERVICIO_ReaperturaReposicionMedioMetroTuberiaAguaPotable.getInt()).uniqueResult();
                                tbResultadoDetalle = (TbResultadoDetalle) s.getNamedQuery("TbResultadoDetalle.findByIdAccion").setLong("idAccion", tbAccion.getIdAccion()).uniqueResult();
                                montoAdicional = montoAdicionalCierreDrasticoMedioMetroAgua(tbResultadoDetalle, s);
                            }
                            tbConexionAgua = (TbConexionAgua)s.getNamedQuery("TbConexionAgua.findByNumInscripcion").setLong("numInscripcion", tbSuministro.getNumInscripcion()).uniqueResult();
                            if(tbConexionAgua == null) throw new ExceptionAdministrarResultadoAcciones(ExceptionAdministrarResultadoAcciones.ErrorResultadoAcciones.CONEXION_NO_ENCONTRADA_AGUA);
                            tbConexionAgua.setIdSituacionConaguaT(Parametro.IdSituacionConexion_ACTIVA.getVal());
                            esReapertura = Boolean.TRUE;
                            tieneSolicitudReaperturaAguaPosteriorCorte = Boolean.FALSE;
                            //SEGÚN CORREO ELECTRÓNICO DEL SR. ENRIQUE CAVERO DEL DÍA 19/02/2019
                            tbConexionDesague = (TbConexionDesague)s.getNamedQuery("TbConexionDesague.findByNumInscripcion").setLong("numInscripcion", tbSuministro.getNumInscripcion()).uniqueResult();
                            if(tbConexionDesague != null && tbConexionDesague.getIdSituacionCodesaT().equals(Parametro.IdSituacionConexion_CORTADA.getVal())) tbConexionDesague.setIdSituacionCodesaT(Parametro.IdSituacionConexion_ACTIVA.getVal());
                            break;
                        case IdTipoAccion_ReaperturaMedioMetroTuberiaInactivos:
                            if(solicitoReaperturaProximoMes) tbServicio = (TbServicio) s.getNamedQuery("TbServicio.findByNumServicio").setLong("numServicio", Parametro.SERVICIO_ReaperturaReposicionMedioMetroTuberiaAguaPotable.getInt()).uniqueResult();
                            tbConexionAgua = (TbConexionAgua)s.getNamedQuery("TbConexionAgua.findByNumInscripcion").setLong("numInscripcion", tbSuministro.getNumInscripcion()).uniqueResult();
                            if(tbConexionAgua == null) throw new ExceptionAdministrarResultadoAcciones(ExceptionAdministrarResultadoAcciones.ErrorResultadoAcciones.CONEXION_NO_ENCONTRADA_AGUA);
                            tbConexionAgua.setIdSituacionConaguaT(Parametro.IdSituacionConexion_ACTIVA.getVal());
                            esReapertura = Boolean.TRUE;
                            tieneSolicitudReaperturaAguaPosteriorCorte = Boolean.FALSE;
                            //SEGÚN CORREO ELECTRÓNICO DEL SR. ENRIQUE CAVERO DEL DÍA 19/02/2019
                            tbConexionDesague = (TbConexionDesague)s.getNamedQuery("TbConexionDesague.findByNumInscripcion").setLong("numInscripcion", tbSuministro.getNumInscripcion()).uniqueResult();
                            if(tbConexionDesague != null && tbConexionDesague.getIdSituacionCodesaT().equals(Parametro.IdSituacionConexion_CORTADA.getVal())) tbConexionDesague.setIdSituacionCodesaT(Parametro.IdSituacionConexion_ACTIVA.getVal());
                            break;
                        case IdTipoAccion_ReaperturaMedioMetroPorAdecuacionVMA:
                            tbServicio = (TbServicio) s.getNamedQuery("TbServicio.findByNumServicio").setLong("numServicio", Parametro.SERVICIO_ReaperturaMedioMetroTuberiaAguaPorAdecuacionVMA.getInt()).uniqueResult();
                            tbConexionAgua = (TbConexionAgua)s.getNamedQuery("TbConexionAgua.findByNumInscripcion").setLong("numInscripcion", tbSuministro.getNumInscripcion()).uniqueResult();
                            if(tbConexionAgua == null) throw new ExceptionAdministrarResultadoAcciones(ExceptionAdministrarResultadoAcciones.ErrorResultadoAcciones.CONEXION_NO_ENCONTRADA_AGUA);
                            tbConexionAgua.setIdSituacionConaguaT(Parametro.IdSituacionConexion_ACTIVA.getVal());
                            esReapertura = Boolean.TRUE;
                            tieneSolicitudReaperturaAguaPosteriorCorte = Boolean.FALSE;
                            break;
                        case IdTipoAccion_ReaperturaMedioMetroPorConfirmacionMuestroInopinadoVMA:
                            tbServicio = (TbServicio) s.getNamedQuery("TbServicio.findByNumServicio").setLong("numServicio", Parametro.SERVICIO_ReaperturaMedioMetroTuberiaAguaPorConfirmacionMonitoreoInopinadoVMA.getInt()).uniqueResult();
                            tbConexionAgua = (TbConexionAgua)s.getNamedQuery("TbConexionAgua.findByNumInscripcion").setLong("numInscripcion", tbSuministro.getNumInscripcion()).uniqueResult();
                            if(tbConexionAgua == null) throw new ExceptionAdministrarResultadoAcciones(ExceptionAdministrarResultadoAcciones.ErrorResultadoAcciones.CONEXION_NO_ENCONTRADA_AGUA);
                            tbConexionAgua.setIdSituacionConaguaT(Parametro.IdSituacionConexion_ACTIVA.getVal());
                            esReapertura = Boolean.TRUE;
                            tieneSolicitudReaperturaAguaPosteriorCorte = Boolean.FALSE;
                            break;
                        case IdTipoAccion_ReaperturaMedioMetroPorControlDocumentacionVMA:
                            tbServicio = (TbServicio) s.getNamedQuery("TbServicio.findByNumServicio").setLong("numServicio", Parametro.SERVICIO_ReaperturaMedioMetroTuberiaAguaPorControlDocumentacionVMA.getInt()).uniqueResult();
                            tbConexionAgua = (TbConexionAgua)s.getNamedQuery("TbConexionAgua.findByNumInscripcion").setLong("numInscripcion", tbSuministro.getNumInscripcion()).uniqueResult();
                            if(tbConexionAgua == null) throw new ExceptionAdministrarResultadoAcciones(ExceptionAdministrarResultadoAcciones.ErrorResultadoAcciones.CONEXION_NO_ENCONTRADA_AGUA);
                            tbConexionAgua.setIdSituacionConaguaT(Parametro.IdSituacionConexion_ACTIVA.getVal());
                            esReapertura = Boolean.TRUE;
                            tieneSolicitudReaperturaAguaPosteriorCorte = Boolean.FALSE;
                            break;
                        case IdTipoAccion_ReaperturaServicioAguaPeticion:
                            tbConexionAgua = (TbConexionAgua)s.getNamedQuery("TbConexionAgua.findByNumInscripcion").setLong("numInscripcion", tbSuministro.getNumInscripcion()).uniqueResult();
                            if(tbConexionAgua == null) throw new ExceptionAdministrarResultadoAcciones(ExceptionAdministrarResultadoAcciones.ErrorResultadoAcciones.CONEXION_NO_ENCONTRADA_AGUA);
                            tbConexionAgua.setIdSituacionConaguaT(Parametro.IdSituacionConexion_ACTIVA.getVal());
                            esReapertura = Boolean.TRUE;
                            tieneSolicitudReaperturaAguaPosteriorCorte = Boolean.FALSE;
                            //SEGÚN CORREO ELECTRÓNICO DEL SR. ENRIQUE CAVERO DEL DÍA 19/02/2019
                            tbConexionDesague = (TbConexionDesague)s.getNamedQuery("TbConexionDesague.findByNumInscripcion").setLong("numInscripcion", tbSuministro.getNumInscripcion()).uniqueResult();
                            if(tbConexionDesague != null && tbConexionDesague.getIdSituacionCodesaT().equals(Parametro.IdSituacionConexion_CORTADA.getVal())) tbConexionDesague.setIdSituacionCodesaT(Parametro.IdSituacionConexion_ACTIVA.getVal());
                            break;
                        case IdTipoAccion_CierreDesague:
                            nombreMap = tieneSolicitudReaperturaDesaguePosteriorCorte(s, tbSuministro.getNumInscripcion(), tbAccion);
                            tieneSolicitudReaperturaDesaguePosteriorCorte = nombreMap.get("tieneSolicitudReaperturaDesaguePosteriorCorte");
                            cargarCargoCorte = nombreMap.get("cargarCargoCorte");
                            if(cargarCargoCorte) tbServicio = (TbServicio) s.getNamedQuery("TbServicio.findByNumServicio").setLong("numServicio", Parametro.SERVICIO_ObturcionConexionDomiciliariaAlcantarilladoCajaRegistro.getInt()).uniqueResult();
                            tbConexionDesague = (TbConexionDesague)s.getNamedQuery("TbConexionDesague.findByNumInscripcion").setLong("numInscripcion", tbSuministro.getNumInscripcion()).uniqueResult();
                            if(tbConexionDesague == null) throw new ExceptionAdministrarResultadoAcciones(ExceptionAdministrarResultadoAcciones.ErrorResultadoAcciones.CONEXION_NO_ENCONTRADA_DESAGUE);
                            tbConexionDesague.setIdSituacionCodesaT(Parametro.IdSituacionConexion_CORTADA.getVal());
                            esCorte = Boolean.TRUE;
                            break;
                        case IdTipoAccion_CierreServicioAlcantarilladoExcesoVMA:
                            nombreMap = tieneSolicitudReaperturaDesaguePosteriorCorte(s, tbSuministro.getNumInscripcion(), tbAccion);
                            tieneSolicitudReaperturaDesaguePosteriorCorte = nombreMap.get("tieneSolicitudReaperturaDesaguePosteriorCorte");
                            cargarCargoCorte = nombreMap.get("cargarCargoCorte");
                            if(cargarCargoCorte) tbServicio = (TbServicio) s.getNamedQuery("TbServicio.findByNumServicio").setLong("numServicio", Parametro.SERVICIO_CierreAlcantarilladoExcesoVMA.getInt()).uniqueResult();
                            tbConexionDesague = (TbConexionDesague)s.getNamedQuery("TbConexionDesague.findByNumInscripcion").setLong("numInscripcion", tbSuministro.getNumInscripcion()).uniqueResult();
                            if(tbConexionDesague == null) throw new ExceptionAdministrarResultadoAcciones(ExceptionAdministrarResultadoAcciones.ErrorResultadoAcciones.CONEXION_NO_ENCONTRADA_DESAGUE);
                            tbConexionDesague.setIdSituacionCodesaT(Parametro.IdSituacionConexion_CORTADA.getVal());
                            esCorte = Boolean.TRUE;
                            break;
                        case IdTipoAccion_CierreServicioAlcantarilladoOposicionMuestreoInopinadoVMA:
                            nombreMap = tieneSolicitudReaperturaDesaguePosteriorCorte(s, tbSuministro.getNumInscripcion(), tbAccion);
                            tieneSolicitudReaperturaDesaguePosteriorCorte = nombreMap.get("tieneSolicitudReaperturaDesaguePosteriorCorte");
                            cargarCargoCorte = nombreMap.get("cargarCargoCorte");
                            if(cargarCargoCorte) tbServicio = (TbServicio) s.getNamedQuery("TbServicio.findByNumServicio").setLong("numServicio", Parametro.SERVICIO_CierreAlcantarilladoOposicionMuestreoInopinadoVMA.getInt()).uniqueResult();
                            tbConexionDesague = (TbConexionDesague)s.getNamedQuery("TbConexionDesague.findByNumInscripcion").setLong("numInscripcion", tbSuministro.getNumInscripcion()).uniqueResult();
                            if(tbConexionDesague == null) throw new ExceptionAdministrarResultadoAcciones(ExceptionAdministrarResultadoAcciones.ErrorResultadoAcciones.CONEXION_NO_ENCONTRADA_DESAGUE);
                            tbConexionDesague.setIdSituacionCodesaT(Parametro.IdSituacionConexion_CORTADA.getVal());
                            esCorte = Boolean.TRUE;
                            break;
                        case IdTipoAccion_CierreServicioAlcantarilladoPorControlDocumentacionVMA:
                            nombreMap = tieneSolicitudReaperturaDesaguePosteriorCorte(s, tbSuministro.getNumInscripcion(), tbAccion);
                            tieneSolicitudReaperturaDesaguePosteriorCorte = nombreMap.get("tieneSolicitudReaperturaDesaguePosteriorCorte");
                            cargarCargoCorte = nombreMap.get("cargarCargoCorte");
                            if(cargarCargoCorte) tbServicio = (TbServicio) s.getNamedQuery("TbServicio.findByNumServicio").setLong("numServicio", Parametro.SERVICIO_CierreAlcantarilladoPorControlDocumentacionVMA.getInt()).uniqueResult();
                            tbConexionDesague = (TbConexionDesague)s.getNamedQuery("TbConexionDesague.findByNumInscripcion").setLong("numInscripcion", tbSuministro.getNumInscripcion()).uniqueResult();
                            if(tbConexionDesague == null) throw new ExceptionAdministrarResultadoAcciones(ExceptionAdministrarResultadoAcciones.ErrorResultadoAcciones.CONEXION_NO_ENCONTRADA_DESAGUE);
                            tbConexionDesague.setIdSituacionCodesaT(Parametro.IdSituacionConexion_CORTADA.getVal());
                            esCorte = Boolean.TRUE;
                            break;
                        case IdTipoAccion_CierreAlcantarilladoAPeticion:
                            tbConexionDesague = (TbConexionDesague)s.getNamedQuery("TbConexionDesague.findByNumInscripcion").setLong("numInscripcion", tbSuministro.getNumInscripcion()).uniqueResult();
                            if(tbConexionDesague == null) throw new ExceptionAdministrarResultadoAcciones(ExceptionAdministrarResultadoAcciones.ErrorResultadoAcciones.CONEXION_NO_ENCONTRADA_DESAGUE);
                            tbConexionDesague.setIdSituacionCodesaT(Parametro.IdSituacionConexion_CORTADA.getVal());
                            esCorte = Boolean.TRUE;
                            break;
                        case IdTipoAccion_ReaperturaDesague:
                        case IdTipoAccion_ReaperturaDesagueInacActivos:
                            tbConexionDesague = (TbConexionDesague)s.getNamedQuery("TbConexionDesague.findByNumInscripcion").setLong("numInscripcion", tbSuministro.getNumInscripcion()).uniqueResult();
                            if(tbConexionDesague == null) throw new ExceptionAdministrarResultadoAcciones(ExceptionAdministrarResultadoAcciones.ErrorResultadoAcciones.CONEXION_NO_ENCONTRADA_DESAGUE);
                            tbConexionDesague.setIdSituacionCodesaT(Parametro.IdSituacionConexion_ACTIVA.getVal());
                            esReapertura = Boolean.TRUE;
                            tieneSolicitudReaperturaDesaguePosteriorCorte = Boolean.FALSE;
                            break;
                        case IdTipoAccion_ReaperturaServicioAlcantarilladoAdecuacionVMA:
                            tbServicio = (TbServicio) s.getNamedQuery("TbServicio.findByNumServicio").setLong("numServicio", Parametro.SERVICIO_ReaperturaAlcantarilladoAdecuacionVMA.getInt()).uniqueResult();
                            tbConexionDesague = (TbConexionDesague)s.getNamedQuery("TbConexionDesague.findByNumInscripcion").setLong("numInscripcion", tbSuministro.getNumInscripcion()).uniqueResult();
                            if(tbConexionDesague == null) throw new ExceptionAdministrarResultadoAcciones(ExceptionAdministrarResultadoAcciones.ErrorResultadoAcciones.CONEXION_NO_ENCONTRADA_DESAGUE);
                            tbConexionDesague.setIdSituacionCodesaT(Parametro.IdSituacionConexion_ACTIVA.getVal());
                            esReapertura = Boolean.TRUE;
                            tieneSolicitudReaperturaDesaguePosteriorCorte = Boolean.FALSE;
                            break;
                        case IdTipoAccion_ReaperturaServicioAlcantarilladoConfirmacionMuestreoInopinadoVMA:
                            tbServicio = (TbServicio) s.getNamedQuery("TbServicio.findByNumServicio").setLong("numServicio", Parametro.SERVICIO_ReaperturaAlcantarilladoConfirmacionMuestreoInopinadoVMA.getInt()).uniqueResult();
                            tbConexionDesague = (TbConexionDesague)s.getNamedQuery("TbConexionDesague.findByNumInscripcion").setLong("numInscripcion", tbSuministro.getNumInscripcion()).uniqueResult();
                            if(tbConexionDesague == null) throw new ExceptionAdministrarResultadoAcciones(ExceptionAdministrarResultadoAcciones.ErrorResultadoAcciones.CONEXION_NO_ENCONTRADA_DESAGUE);
                            tbConexionDesague.setIdSituacionCodesaT(Parametro.IdSituacionConexion_ACTIVA.getVal());
                            esReapertura = Boolean.TRUE;
                            tieneSolicitudReaperturaDesaguePosteriorCorte = Boolean.FALSE;
                            break;
                        case IdTipoAccion_ReaperturaServicioAlcantarilladoPorControlDocumentacionVMA:
                            tbServicio = (TbServicio) s.getNamedQuery("TbServicio.findByNumServicio").setLong("numServicio", Parametro.SERVICIO_ReaperturaAlcantarilladoPorControlDocumentacionVMA.getInt()).uniqueResult();
                            tbConexionDesague = (TbConexionDesague)s.getNamedQuery("TbConexionDesague.findByNumInscripcion").setLong("numInscripcion", tbSuministro.getNumInscripcion()).uniqueResult();
                            if(tbConexionDesague == null) throw new ExceptionAdministrarResultadoAcciones(ExceptionAdministrarResultadoAcciones.ErrorResultadoAcciones.CONEXION_NO_ENCONTRADA_DESAGUE);
                            tbConexionDesague.setIdSituacionCodesaT(Parametro.IdSituacionConexion_ACTIVA.getVal());
                            esReapertura = Boolean.TRUE;
                            tieneSolicitudReaperturaDesaguePosteriorCorte = Boolean.FALSE;
                            break;
                        case IdTipoAccion_LevantamientoConexionAgua:
                            tbConexionAgua = (TbConexionAgua)s.getNamedQuery("TbConexionAgua.findByNumInscripcion").setLong("numInscripcion", tbSuministro.getNumInscripcion()).uniqueResult();
                            if(tbConexionAgua == null) throw new ExceptionAdministrarResultadoAcciones(ExceptionAdministrarResultadoAcciones.ErrorResultadoAcciones.CONEXION_NO_ENCONTRADA_AGUA);
                            tbConexionAgua.setIdSituacionConaguaT(Parametro.IdSituacionConexion_LEVANTADA.getVal());
                            esLevantamientoUnaConexion = Boolean.TRUE;
                            tbConexionDesague = (TbConexionDesague) s.getNamedQuery("TbConexionDesague.findByNumInscripcion").setLong("numInscripcion", tbSuministro.getNumInscripcion()).uniqueResult();
                            tbResultadoDetalle = (TbResultadoDetalle) s.getNamedQuery("TbResultadoDetalle.findByIdAccion").setLong("idAccion", tbAccion.getIdAccion()).uniqueResult();
                            servicioMontoAdicional = buscarServicioMasMontoAdicional(tbResultadoDetalle, tbConexionAgua, null, false, s);
                            break;
                        case IdTipoAccion_LevantamientoConexionDesague:
                            tbConexionDesague = (TbConexionDesague)s.getNamedQuery("TbConexionDesague.findByNumInscripcion").setLong("numInscripcion", tbSuministro.getNumInscripcion()).uniqueResult();
                            if(tbConexionDesague == null) throw new ExceptionAdministrarResultadoAcciones(ExceptionAdministrarResultadoAcciones.ErrorResultadoAcciones.CONEXION_NO_ENCONTRADA_DESAGUE);
                            tbConexionDesague.setIdSituacionCodesaT(Parametro.IdSituacionConexion_LEVANTADA.getVal());
                            esLevantamientoUnaConexion = Boolean.TRUE;
                            tbConexionAgua = (TbConexionAgua) s.getNamedQuery("TbConexionAgua.findByNumInscripcion").setLong("numInscripcion", tbSuministro.getNumInscripcion()).uniqueResult();
                            tbResultadoDetalle = (TbResultadoDetalle) s.getNamedQuery("TbResultadoDetalle.findByIdAccion").setLong("idAccion", tbAccion.getIdAccion()).uniqueResult();
                            servicioMontoAdicional = buscarServicioMasMontoAdicional(tbResultadoDetalle, null, tbConexionDesague, false, s);
                            break;
                        case IdTipoAccion_LevantamientoConexionAguaDesague:
                            tbConexionAgua = (TbConexionAgua)s.getNamedQuery("TbConexionAgua.findByNumInscripcion").setLong("numInscripcion", tbSuministro.getNumInscripcion()).uniqueResult();
                            if(tbConexionAgua != null) tbConexionAgua.setIdSituacionConaguaT(Parametro.IdSituacionConexion_LEVANTADA.getVal());
                            tbConexionDesague = (TbConexionDesague)s.getNamedQuery("TbConexionDesague.findByNumInscripcion").setLong("numInscripcion", tbSuministro.getNumInscripcion()).uniqueResult();
                            if(tbConexionDesague != null) tbConexionDesague.setIdSituacionCodesaT(Parametro.IdSituacionConexion_LEVANTADA.getVal());                            
                            esLevantamientoAmbasConexiones = Boolean.TRUE;
                            break;
                        case IdTipoAccion_LevantamientoConexionAguaVMA:
                            tbConexionAgua = (TbConexionAgua)s.getNamedQuery("TbConexionAgua.findByNumInscripcion").setLong("numInscripcion", tbSuministro.getNumInscripcion()).uniqueResult();
                            if(tbConexionAgua == null) throw new ExceptionAdministrarResultadoAcciones(ExceptionAdministrarResultadoAcciones.ErrorResultadoAcciones.CONEXION_NO_ENCONTRADA_AGUA);
                            tbConexionAgua.setIdSituacionConaguaT(Parametro.IdSituacionConexion_LEVANTADA.getVal());
                            esLevantamientoUnaConexion = Boolean.TRUE;
                            tbConexionDesague = (TbConexionDesague) s.getNamedQuery("TbConexionDesague.findByNumInscripcion").setLong("numInscripcion", tbSuministro.getNumInscripcion()).uniqueResult();
                            tbResultadoDetalle = (TbResultadoDetalle) s.getNamedQuery("TbResultadoDetalle.findByIdAccion").setLong("idAccion", tbAccion.getIdAccion()).uniqueResult();
                            servicioMontoAdicional = buscarServicioMasMontoAdicional(tbResultadoDetalle, tbConexionAgua, null, true, s);
                            break;
                        case IdTipoAccion_LevantamientoConexionDesagueVMA:
                            tbConexionDesague = (TbConexionDesague)s.getNamedQuery("TbConexionDesague.findByNumInscripcion").setLong("numInscripcion", tbSuministro.getNumInscripcion()).uniqueResult();
                            if(tbConexionDesague == null) throw new ExceptionAdministrarResultadoAcciones(ExceptionAdministrarResultadoAcciones.ErrorResultadoAcciones.CONEXION_NO_ENCONTRADA_DESAGUE);
                            tbConexionDesague.setIdSituacionCodesaT(Parametro.IdSituacionConexion_LEVANTADA.getVal());
                            esLevantamientoUnaConexion = Boolean.TRUE;
                            tbConexionAgua = (TbConexionAgua) s.getNamedQuery("TbConexionAgua.findByNumInscripcion").setLong("numInscripcion", tbSuministro.getNumInscripcion()).uniqueResult();
                            tbResultadoDetalle = (TbResultadoDetalle) s.getNamedQuery("TbResultadoDetalle.findByIdAccion").setLong("idAccion", tbAccion.getIdAccion()).uniqueResult();
                            servicioMontoAdicional = buscarServicioMasMontoAdicional(tbResultadoDetalle, null, tbConexionDesague, true, s);
                            break;
                        case IdTipoAccion_SeEncontroServicioAguaCortado:
                            tbConexionAgua = (TbConexionAgua)s.getNamedQuery("TbConexionAgua.findByNumInscripcion").setLong("numInscripcion", tbSuministro.getNumInscripcion()).uniqueResult();
                            if(tbConexionAgua == null) throw new ExceptionAdministrarResultadoAcciones(ExceptionAdministrarResultadoAcciones.ErrorResultadoAcciones.CONEXION_NO_ENCONTRADA_AGUA);
                            tbConexionAgua.setIdSituacionConaguaT(Parametro.IdSituacionConexion_CORTADA.getVal());
                            esCorte = Boolean.TRUE;
                            break;
                        case IdTipoAccion_SeEncontroServicioDesagueCortado:
                            tbConexionDesague = (TbConexionDesague)s.getNamedQuery("TbConexionDesague.findByNumInscripcion").setLong("numInscripcion", tbSuministro.getNumInscripcion()).uniqueResult();
                            if(tbConexionDesague == null) throw new ExceptionAdministrarResultadoAcciones(ExceptionAdministrarResultadoAcciones.ErrorResultadoAcciones.CONEXION_NO_ENCONTRADA_DESAGUE);
                            tbConexionDesague.setIdSituacionCodesaT(Parametro.IdSituacionConexion_CORTADA.getVal());
                            esCorte = Boolean.TRUE;
                            break;
                        case IdTipoAccion_CierreAguaPotableConElementoDeObturacion:
                        case IdTipoAccion_CierreAguaPotableConElementoDeObturacionInactivos:
                            nombreMap = tieneSolicitudReaperturaAguaPosteriorCorte(s, tbSuministro.getNumInscripcion(), tbAccion);
                            tieneSolicitudReaperturaAguaPosteriorCorte = nombreMap.get("tieneSolicitudReaperturaAguaPosteriorCorte");
                            cargarCargoCorte = nombreMap.get("cargarCargoCorte");
                            if(cargarCargoCorte) tbServicio = (TbServicio) s.getNamedQuery("TbServicio.findByNumServicio").setLong("numServicio", Parametro.SERVICIO_CierreConElementoObturacionConexionDomiciliariaAguaPotable.getInt()).uniqueResult();                            
                            tbConexionAgua = (TbConexionAgua)s.getNamedQuery("TbConexionAgua.findByNumInscripcion").setLong("numInscripcion", tbSuministro.getNumInscripcion()).uniqueResult();
                            if(tbConexionAgua == null) throw new ExceptionAdministrarResultadoAcciones(ExceptionAdministrarResultadoAcciones.ErrorResultadoAcciones.CONEXION_NO_ENCONTRADA_AGUA);
                            tbConexionAgua.setIdSituacionConaguaT(Parametro.IdSituacionConexion_CORTADA.getVal());
                            esCorte = Boolean.TRUE;
                            //SEGÚN MEMORANDUM N° 033-2019-EPS GRAU SA -310
                            tbConexionDesague = (TbConexionDesague)s.getNamedQuery("TbConexionDesague.findByNumInscripcion")
                            .setLong("numInscripcion", tbSuministro.getNumInscripcion())
                            .uniqueResult();
                            if(tbConexionDesague != null && tbConexionDesague.getIdSituacionCodesaT().equals(Parametro.IdSituacionConexion_ACTIVA.getVal())) tbConexionDesague.setIdSituacionCodesaT(Parametro.IdSituacionConexion_CORTADA.getVal());
                            break;
                        case IdTipoAccion_ReaperturaAguaPotableConElementoDeObturacion:
                        case IdTipoAccion_ReaperturaAguaPotableConElementoDeObturacionInactivos:
                            if(solicitoReaperturaProximoMes) tbServicio = (TbServicio) s.getNamedQuery("TbServicio.findByNumServicio").setLong("numServicio", Parametro.SERVICIO_ReaperturaCortesEspeciales.getInt()).uniqueResult();
                            tbConexionAgua = (TbConexionAgua)s.getNamedQuery("TbConexionAgua.findByNumInscripcion").setLong("numInscripcion", tbSuministro.getNumInscripcion()).uniqueResult();
                            if(tbConexionAgua == null) throw new ExceptionAdministrarResultadoAcciones(ExceptionAdministrarResultadoAcciones.ErrorResultadoAcciones.CONEXION_NO_ENCONTRADA_AGUA);                            
                            tbConexionAgua.setIdSituacionConaguaT(Parametro.IdSituacionConexion_ACTIVA.getVal());
                            esReapertura = Boolean.TRUE;
                            tieneSolicitudReaperturaAguaPosteriorCorte = Boolean.FALSE;
                            //SEGÚN CORREO ELECTRÓNICO DEL SR. ENRIQUE CAVERO DEL DÍA 19/02/2019
                            tbConexionDesague = (TbConexionDesague)s.getNamedQuery("TbConexionDesague.findByNumInscripcion").setLong("numInscripcion", tbSuministro.getNumInscripcion()).uniqueResult();
                            if(tbConexionDesague != null && tbConexionDesague.getIdSituacionCodesaT().equals(Parametro.IdSituacionConexion_CORTADA.getVal())) tbConexionDesague.setIdSituacionCodesaT(Parametro.IdSituacionConexion_ACTIVA.getVal());
                            break;
                    }
                    TbCargosSuministro tbCargosSuministro = null;
                    if (tbServicio != null) {
                        if (esCorteAPeticion){
                            TbCorteServicioPeticion tbCorteServicioPeticion = obtenerTbCorteServicioPeticion(s, tbAccion, tbSuministro);
                            // CORTE A PETICIÓN NO SE LE GENERA CARGO DEBIDO A QUE YA PAGÓ COLATERAL
                            if (tbCorteServicioPeticion != null) actualizarCorteServicioPeticion(s, tbCorteServicioPeticion);
                            else throw new ExceptionAdministrarResultadoAcciones(ExceptionAdministrarResultadoAcciones.ErrorResultadoAcciones.CORTE_A_PETICION_NO_REGISTRADO);                            
                        } else tbCargosSuministro = (Boolean.TRUE.equals(tbAccion.getFlagConCargo())) ? (registrarCargoSuministro(s, idPeriodoAnioAsignar, idPeriodoMesAsignar, tbServicio, tbSuministro, montoAdicional, tbAccion, esReaperturaDrasticaPagadaPeroConAdicionalPendiente)): null;
                    }

                    if (esCorte || esReapertura) {
                        if(!tieneSolicitudReaperturaAguaPosteriorCorte) if(tbConexionAgua != null) s.update(tbConexionAgua);                                                    
                        if(!tieneSolicitudReaperturaDesaguePosteriorCorte) if(tbConexionDesague != null) s.update(tbConexionDesague);                                                    
                        guardarRegistroTbHistoricoCortesReaperturasSuministro(tbAccion, tbResultados, s);
                        verlog.info("Suministro: "+tbSuministro.getNumInscripcion()+", "+tbAccion.getNroProgCorte());
                        //anular convenio si es corte --No se programó por situacion con respecto a los convenios
                        if (esCorte && tbAccion.getNroProgCorte()!=null) guardarFechaEjecucionCorteASuministro(s, tbSuministro, tbAccion, tbResultados, tbCargosSuministro);//registrar la fecha de ejecución del corte                         
                    }                    
                    if (esLevantamientoUnaConexion) {
                        operacionesLevantamientoUnaConexion(s, tbSuministro, tbConexionAgua, tbConexionDesague);
                        tbCargosSuministro = (Boolean.TRUE.equals(tbAccion.getFlagConCargo())) ? (registrarCargoSuministro(s, idPeriodoAnioAsignar, idPeriodoMesAsignar, servicioMontoAdicional.getTbServicio(), tbSuministro, servicioMontoAdicional.getMontoAdicional(), tbAccion, esReaperturaDrasticaPagadaPeroConAdicionalPendiente)) : null;
                        if (tbAccion.getNroProgLevantamiento() != null) {
                            guardarFechaEjecucionLevantamientASuministro(s, tbSuministro, tbAccion, tbResultados, tbCargosSuministro);//registrar la fecha de ejecución del levantamiento
                        }
                    }                   
                    if(esLevantamientoAmbasConexiones) operacionesLevantamientoAmbasConexiones(s, tbSuministro, tbConexionAgua, tbConexionDesague);                    
                    if(esReapertura && numSolicitud != null)  administrarSolicitudesDAOLocal.derivarSolicitud(s, numSolicitud, Calendar.getInstance().getTime(), "SE EJECUTÓ LA ACCIÓN: " + codTipoAccion + " - " + desTipoAccionCorteReaperturaLevantamiento + ", EL DÍA " + Fecha.cambiarFormatoInmediato(tbResultados.getFechaEjecucion(), Fecha.DATE_FORMAT_DEFAULT), Parametro.IdArea_CLIENTE.getVal(), null, servicioUsuario.getDniUsuario());
                }
            }
        }
    }
    private void ingresandoLecturaCorteReapertura(CAS_TableBeanBindingFileExcelResultadoAcciones accion, TbAccion tbAccion, TbResultados tbResultados,Session s) throws Exception{
        TbSuministro tbSuministro = tbAccion.getTbAccionCliente().getTbSuministro();
        Parametro tipoAccionCorteReaperturaLevantamiento = Parametro.getTipoAccionCorteReaperturaLevantamiento(String.valueOf(accion.getCodAccion()));
        boolean esAccionCorteReapertura =esAccionCorteReapertura(tipoAccionCorteReaperturaLevantamiento);
        Integer lecturaMedidor = accion.getLecturaMedidor();
        Integer codImpedimentoLectura = accion.getCodImpedimentoLectura();
        String codigoMedidorEncontrado = accion.getCodMedidorEncontrado();
        String idTipoLectura = null;
        Integer idOrigenLectura = null;
        if(tbSuministro != null){
            if(tbResultados!=null && tbResultados.getFlagEjecutada()){
                if(codigoMedidorEncontrado !=null){
                    if(esAccionCorteReapertura){
                        TbCicloMedicion tbCicloMedicion = (TbCicloMedicion)s.createCriteria(TbCicloMedicion.class)
                            .add(Expression.eq("tbCicloMedicionPK.idProvinciaCiclo",tbSuministro.getIdProvincia()))
                            .add(Expression.eq("tbCicloMedicionPK.idDistritoCiclo",tbSuministro.getIdDistrito()))
                            .add(Expression.eq("tbCicloMedicionPK.idCiclo",tbSuministro.getTbCiclo().getTbCicloPK().getIdCiclo()))
                            .addOrder(Order.desc("tbCicloMedicionPK.idPeriodoAnio"))
                            .addOrder(Order.desc("tbCicloMedicionPK.idPeriodoMes"))
                            .setMaxResults(1)
                            .uniqueResult();

                        TbPeriodo tbPeriodo = null;

                        if(tbCicloMedicion != null){
                            tbPeriodo = (TbPeriodo) s.get(TbPeriodo.class, new TbPeriodoPK(tbCicloMedicion.getTbCicloMedicionPK().getIdPeriodoAnio(), tbCicloMedicion.getTbCicloMedicionPK().getIdPeriodoMes()));
                        }else{
                            tbPeriodo = (TbPeriodo) s.get(TbPeriodo.class, new TbPeriodoPK(tbAccion.getIdPeriodoAnio(), tbAccion.getIdPeriodoMes()));
                        }

                        if (tbPeriodo == null) {
                            throw new ExceptionAdministrarResultadoAcciones(ExceptionAdministrarResultadoAcciones.ErrorResultadoAcciones.PERIODO_NO_ENCONTRADO);
                        }
                        switch(tipoAccionCorteReaperturaLevantamiento){
                            case IdTipoAccion_CierreSimpleActivos:
                            case IdTipoAccion_CierreMedioMetroTuberia:
                            case IdTipoAccion_CorteTemporalServicioDeAguaAPeticion:
                            case IdTipoAccion_CierreAguaPotableConElementoDeObturacion:
                                idTipoLectura = Parametro.idTipoLectura_MEDICION_CORTE_SERVICIO.getVal();
                                idOrigenLectura = Parametro.IdOrigenLectura_LECTURAPORCORTEDESERVICIO.getInt();
                                break;
                            default:
                                idTipoLectura = Parametro.idTipoLectura_MEDICION_REAPERTURA_SERVICIO.getVal();
                                idOrigenLectura = Parametro.IdOrigenLectura_LECTURAPORREAPERTURADESERVICIO.getInt();
                                break;
                        }
                        TbHistoricoLecturas historicoLecturas = new TbHistoricoLecturas();
                        historicoLecturas.setFechaLectura(tbResultados.getFechaEjecucion());
                        historicoLecturas.setFlagAplicaGradualidad(Boolean.FALSE);
                        historicoLecturas.setIdMedidor(codigoMedidorEncontrado);
                        historicoLecturas.setIdOrigenLectura(idOrigenLectura);
                        if(codImpedimentoLectura != null){
                            historicoLecturas.setIdTipoImpedimentoT(codImpedimentoLectura.toString());
                            historicoLecturas.setIdTipoLecturaT(Parametro.idTipoLectura_SIN_LECTURA.getVal());
                            historicoLecturas.setLecturaDiametroMayor(0);
                        }else{
                            if(lecturaMedidor == null){
                                throw new ExceptionComercial("AL MEDIDOR ENCONTRADO N° "+codigoMedidorEncontrado +" DEL SUMINISTRO N° "+tbSuministro.getNumInscripcion()+" LE ESTÁ PONIENDO LECTURA VACÍA. DEBE INGRESAR LECTURA");
                            }
                            historicoLecturas.setIdTipoImpedimentoT(Parametro.idTipoImpedimento_SIN_IMPEDIMENTO.getVal());
                            historicoLecturas.setIdTipoLecturaT(idTipoLectura);
                            historicoLecturas.setLecturaDiametroMayor(lecturaMedidor);
                        }

                        historicoLecturas.setEstadoLectura(Parametro.idEstadoLecturaT_LEIDA.getInt());
                        historicoLecturas.setLecturaDiametroMenor(0);
                        historicoLecturas.setFechaSubidaLectura(tbResultados.getFechaRegistro());
                        historicoLecturas.setLecturaFacturable(Boolean.TRUE);
                        historicoLecturas.setLecturaFlagCriticada(Boolean.FALSE);
                        historicoLecturas.setLecturaFlagFinal(Boolean.TRUE);
                        historicoLecturas.setIdTipoObservacionT(Parametro.DescEmpresaPrestadora.getVal());
                        historicoLecturas.setTbPeriodo(tbPeriodo);
                        historicoLecturas.setTbSuministro(tbSuministro);
                        s.save(historicoLecturas);
                    }
                }
            }
        }
    }
    private void operacionesLevantamientoAmbasConexiones(Session s, TbSuministro tbSuministro, TbConexionAgua tbConexionAgua, TbConexionDesague tbConexionDesague)throws Exception{
        List<TbSuministro> listaSuministro;
        TbPredio tbPredio;
        boolean ponerPredioFactible = Boolean.FALSE;
        if(tbConexionAgua != null){
            s.update(tbConexionAgua);
        }
        if(tbConexionDesague != null){
            s.update(tbConexionDesague);
        }
        tbPredio = tbSuministro.getTbPredio();
        listaSuministro = s.getNamedQuery("TbSuministro.findSuministrosHabilitadoByNumPredio")
                .setLong("numPredio", tbPredio.getNumPredio())
                .list();
        if(listaSuministro != null){
            if(listaSuministro.size() == 1){
                ponerPredioFactible = Boolean.TRUE;
            }
        }
        if(ponerPredioFactible){
            tbPredio.setIdEstadoPredioT(Parametro.IdEstadoPredioT_FACTIBLE.getVal());
            s.update(tbPredio);
        }
        tbSuministro.setHabilitado(Boolean.FALSE);
        s.update(tbSuministro);
    }
    private void operacionesLevantamientoUnaConexion(Session s, TbSuministro tbSuministro, TbConexionAgua tbConexionAgua, TbConexionDesague tbConexionDesague)throws Exception{
        if(tbConexionAgua != null){
            s.update(tbConexionAgua);
        }
        if(tbConexionDesague != null){
            s.update(tbConexionDesague);
        }
        //PENDIENTE DE CONVERSACIÓN CON ÁREA COMERCIAL.
        //Preguntar si ambas conexiones son levantadas, ¿Que hacer?
    }
    private TbCargosSuministro registrarCargoSuministro(Session s, int idPeriodoAnioAsignar, int idPeriodoMesAsignar, TbServicio tbServicio, TbSuministro tbSuministro, Double montoAdicional, TbAccion tbAccion, Boolean soloAdicionalPendiente) {
        Date now = Calendar.getInstance().getTime();
        BigDecimal monto = new BigDecimal(0);
        TbCargosSuministro tbCargosSuministro = new TbCargosSuministro();
        tbCargosSuministro.setFechaRegistro(now);
        tbCargosSuministro.setIdPeriodoAnio(idPeriodoAnioAsignar);
        tbCargosSuministro.setIdPeriodoMes(idPeriodoMesAsignar);
        tbCargosSuministro.setIdUsuarioRegistro(this.servicioUsuario.getDniUsuario());
        if (tbServicio.getNumServicio() == Parametro.SERVICIO_CierreRetiroMedioMetroConexionDomiciliariaAguaPotable.getInt() || tbServicio.getNumServicio() == Parametro.SERVICIO_RetiroConexionDeAgua15mm25mm.getInt() || tbServicio.getNumServicio() == Parametro.SERVICIO_RetiroConexionDeAgua50mm100mm.getInt() || tbServicio.getNumServicio() == Parametro.SERVICIO_RetiroConexionDeAlcantarillado.getInt()) {
            monto = new BigDecimal(tbServicio.getPrecio().doubleValue() + montoAdicional);
        } else if (tbServicio.getNumServicio() == Parametro.SERVICIO_ReaperturaReposicionMedioMetroTuberiaAguaPotable.getInt()) {
            if (soloAdicionalPendiente) {
                monto = new BigDecimal(montoAdicional);
            } else {
                monto = new BigDecimal(tbServicio.getPrecio().doubleValue() + montoAdicional);
            }
        } else {
            monto = tbServicio.getPrecio();
        }
        tbCargosSuministro.setMonto(monto);
        tbCargosSuministro.setTbConceptos(tbServicio.getTbConceptos());
        tbCargosSuministro.setTbSuministro(tbSuministro);
        tbCargosSuministro.setIdEstadoCargoT(Parametro.IdEstadoCargoSuministro_POR_FACTURAR.getVal());
        tbCargosSuministro.setIdAccion(tbAccion.getIdAccion());
        s.save(tbCargosSuministro);
        s.flush();
        return tbCargosSuministro;
    }

    private void actualizarCorteServicioPeticion(Session s, TbCorteServicioPeticion tbCorteServicioPeticion) {
        tbCorteServicioPeticion.setIdEstadoAtencion(Parametro.IdEstadoAtencionCortePendiente_PROGRAMA_CORTE_EJEC.getVal());
        tbCorteServicioPeticion.setUsuarioEjecucion(servicioUsuario.getDniUsuario());
        tbCorteServicioPeticion.setFechaEjecucion(new Date());
        s.update(tbCorteServicioPeticion);
    }

    private TbCorteServicioPeticion obtenerTbCorteServicioPeticion(Session s, TbAccion tbAccion, TbSuministro tbSuministro) {
        TbCorteServicioPeticion tbCorteServicioPeticion;
        String hql = " FROM TbCorteServicioPeticion csp WHERE csp.tbSolicitudServicio.tbSuministro = :tbSuministro AND csp.idEstadoAtencion in (:idEstadosAtencionT) ORDER BY idCorrTbCorteServicioPeticion DESC";
        Query query = s.createQuery(hql)
                    .setParameter("tbSuministro", tbSuministro)
                    .setParameterList("idEstadosAtencionT", new Object[]{
                        Parametro.IdEstadoAtencionCortePendiente_RECEPCIONADO.getVal(),
                        Parametro.IdEstadoAtencionCortePendiente_PROGRAMA_CORTE_INGR.getVal(),
                    }).setMaxResults(1);
        tbCorteServicioPeticion = (TbCorteServicioPeticion) query.uniqueResult();
        return tbCorteServicioPeticion;
    }

    private void guardarRegistroTbHistoricoCortesReaperturasSuministro(TbAccion tbAccion, TbResultados tbResultados, Session s) throws Exception {
        TbHistoricoCortesReaperturas tbHistoricoCortesReaperturas;
        if (tbAccion != null) {
            Date now = Calendar.getInstance().getTime();
            Long nroProgCorte = tbAccion.getNroProgCorte();
            tbHistoricoCortesReaperturas = new TbHistoricoCortesReaperturas();
            tbHistoricoCortesReaperturas.setFechaRegistro(now);
            tbHistoricoCortesReaperturas.setCodTipoAccion(tbAccion.getTbTipoClasificacionAccionArea().getTbTipoAccion().getCodTipoAccion());
            tbHistoricoCortesReaperturas.setIdAccion(tbAccion.getIdAccion());
            tbHistoricoCortesReaperturas.setFechaCorteReapertura(tbResultados.getFechaEjecucion());
            tbHistoricoCortesReaperturas.setNumeroProgramaCorte(nroProgCorte);
            tbHistoricoCortesReaperturas.setTbSuministro(tbAccion.getTbAccionCliente().getTbSuministro());
            if (nroProgCorte != null) {
                tbHistoricoCortesReaperturas.setMotivoSumilla(Parametro.idTipoSumilloMotivoCorte_PROGRAMA_CORTES.getDescripcion());
            } else {
                TbAccionCliente tbAccionCliente = tbAccion.getTbAccionCliente();
                if (tbAccionCliente.getNumSolicitud() != null) {
                    tbHistoricoCortesReaperturas.setMotivoSumilla(Parametro.idTipoSumilloMotivoCorte_SOLICITUD.getDescripcion() + " " + tbAccionCliente.getNumSolicitud());
                } else {
                    tbHistoricoCortesReaperturas.setMotivoSumilla(Parametro.idTipoSumilloMotivoCorte_OCURRENCIA.getDescripcion());
                }
            }
            s.save(tbHistoricoCortesReaperturas);
        }
    }

    private void guardarFechaEjecucionCorteASuministro(Session s, TbSuministro tbSuministro, TbAccion tbAccion, TbResultados tbResultados, TbCargosSuministro tbCargosSuministro) throws Exception {
        TbProgramaCorteDetalle tbProgramaCorteDetalle = tbProgramaCorteDetalleFacadeLocal.buscarProgramaCorteDellatePorNumProgramaYSuministro(s, tbAccion.getNroProgCorte(), tbSuministro.getNumInscripcion());
        if (tbProgramaCorteDetalle != null) {
            TbTipoObservacion tbTipoObservacion = tbResultados.getTbTipoObservacion();
            tbProgramaCorteDetalle.setFechaEjecucion(tbResultados.getFechaEjecucion());
            tbProgramaCorteDetalle.setIdCorrCargosSuministro(tbCargosSuministro!=null?tbCargosSuministro.getIdCorrCargosSuministro():null);
            if(tbTipoObservacion != null){
                if(tbTipoObservacion.getFlagImpedimento()){
                    tbProgramaCorteDetalle.setIdTipoImpedimentoT(tbTipoObservacion.getCodTipoObservacion());
                }else{
                    tbProgramaCorteDetalle.setIdTipoObservacionT(tbTipoObservacion.getCodTipoObservacion());
                }
            }
            s.update(tbProgramaCorteDetalle);
        }
    }
    
    private void guardarFechaEjecucionLevantamientASuministro(Session s, TbSuministro tbSuministro, TbAccion tbAccion, TbResultados tbResultados, TbCargosSuministro tbCargosSuministro) throws Exception {
        TbProgramaLevantamientoDetalle tbProgramaLevantamientoDetalle = tbProgramaLevantamientoDetalleFacadeLocal.buscarProgramaLevantamientoDellatePorNumProgramaYSuministro(s, tbAccion.getNroProgCorte(), tbSuministro.getNumInscripcion());
        if (tbProgramaLevantamientoDetalle != null) {
            TbTipoObservacion tbTipoObservacion = tbResultados.getTbTipoObservacion();
            tbProgramaLevantamientoDetalle.setFechaEjecucion(tbResultados.getFechaEjecucion());
            tbProgramaLevantamientoDetalle.setIdCorrCargosSuministro(tbCargosSuministro!=null?tbCargosSuministro.getIdCorrCargosSuministro():null);
            if(tbTipoObservacion != null){
                if(tbTipoObservacion.getFlagImpedimento()){
                    tbProgramaLevantamientoDetalle.setIdTipoImpedimentoT(tbTipoObservacion.getCodTipoObservacion());
                }else{
                    tbProgramaLevantamientoDetalle.setIdTipoObservacionT(tbTipoObservacion.getCodTipoObservacion());
                }
            }
            s.update(tbProgramaLevantamientoDetalle);
        }
    }
    
    private TbMedicionCodigos buscarTipoLecturaImpedimentoObservacion(List<TbMedicionCodigos> listaCodigosLectura, Integer codImpedimentoLectura) {
        TbMedicionCodigos tbMedicionCodigos = new TbMedicionCodigos(codImpedimentoLectura);
        int indexOf = listaCodigosLectura.indexOf(tbMedicionCodigos);
        if (indexOf < 0) {
            return null;
        }
        return listaCodigosLectura.get(indexOf);
    }
    private boolean esAccionCorteReapertura(Parametro parametroAccionCorteReapertura){
        boolean esAccionCorteReapertura = Boolean.FALSE;
        if(parametroAccionCorteReapertura != null){
            switch (parametroAccionCorteReapertura){
                case IdTipoAccion_CierreSimpleActivos:
                case IdTipoAccion_CierreMedioMetroTuberia:
                case IdTipoAccion_ReaperturaSimpleActivos:
                case IdTipoAccion_ReaperturaMedioMetroTuberia:
                case IdTipoAccion_CorteTemporalServicioDeAguaAPeticion:
                case IdTipoAccion_ReaperturaSimpleInacActivos:
                case IdTipoAccion_ReaperturaMedioMetroTuberiaInactivos:
                case IdTipoAccion_ReaperturaServicioAguaPeticion:
                case IdTipoAccion_CierreAguaPotableConElementoDeObturacion:
                case IdTipoAccion_CierreAguaPotableConElementoDeObturacionInactivos:
                case IdTipoAccion_ReaperturaAguaPotableConElementoDeObturacion:
                case IdTipoAccion_ReaperturaAguaPotableConElementoDeObturacionInactivos:
                    esAccionCorteReapertura = Boolean.TRUE;
                    break;
            }
        }
        return esAccionCorteReapertura;
    }
    
    private Double montoAdicionalCierreDrasticoMedioMetroAgua(TbResultadoDetalle tbResultadoDetalle, Session s) throws Exception {
        Double adicional = new Double(0);
        if (tbResultadoDetalle.getFlagAdicionales()) {
            TbServicio tbServicio = null;
            Double cantidad;
            Double cantidadM3Movimiento = new Double(0);
            //Tipo de Pavimento
            if (tbResultadoDetalle.getTipoPavimentoAsfaltico() != null) {
                cantidad = tbResultadoDetalle.getTipoPavimentoAsfaltico().doubleValue();
                tbServicio = (TbServicio) s.getNamedQuery("TbServicio.findByNumServicio").setInteger("numServicio", Parametro.SERVICIO_RoturaPavimentoAsfaltico_CDCA.getInt()).uniqueResult();
                adicional = adicional + (cantidad * (tbServicio.getPrecio().doubleValue()));
                tbServicio = (TbServicio) s.getNamedQuery("TbServicio.findByNumServicio").setInteger("numServicio", Parametro.SERVICIO_ReposicionPavimentoAsfaltico_CDCA.getInt()).uniqueResult();
                adicional = adicional + (cantidad * (tbServicio.getPrecio().doubleValue()));
            }
            if (tbResultadoDetalle.getTipoPavimentoConcreto() != null) {
                cantidad = tbResultadoDetalle.getTipoPavimentoConcreto().doubleValue();
                tbServicio = (TbServicio) s.getNamedQuery("TbServicio.findByNumServicio").setInteger("numServicio", Parametro.SERVICIO_RoturaPavimentoConcreto_CDCA.getInt()).uniqueResult();
                adicional = adicional + (cantidad * (tbServicio.getPrecio().doubleValue()));
                tbServicio = (TbServicio) s.getNamedQuery("TbServicio.findByNumServicio").setInteger("numServicio", Parametro.SERVICIO_ReposicionPavimentoConcreto_CDCA.getInt()).uniqueResult();
                adicional = adicional + (cantidad * (tbServicio.getPrecio().doubleValue()));
            }
            if (tbResultadoDetalle.getTipoPavimentoMixto() != null) {
                cantidad = tbResultadoDetalle.getTipoPavimentoMixto().doubleValue();
                tbServicio = (TbServicio) s.getNamedQuery("TbServicio.findByNumServicio").setInteger("numServicio", Parametro.SERVICIO_RoturaPavimentoMixto_CDCA.getInt()).uniqueResult();
                adicional = adicional + (cantidad * (tbServicio.getPrecio().doubleValue()));
                tbServicio = (TbServicio) s.getNamedQuery("TbServicio.findByNumServicio").setInteger("numServicio", Parametro.SERVICIO_ReposicionPavimentoMixto_CDCA.getInt()).uniqueResult();
                adicional = adicional + (cantidad * (tbServicio.getPrecio().doubleValue()));
            }
            if (tbResultadoDetalle.getTipoPavimentoVeredaConcreto() != null) {
                cantidad = tbResultadoDetalle.getTipoPavimentoVeredaConcreto().doubleValue();
                tbServicio = (TbServicio) s.getNamedQuery("TbServicio.findByNumServicio").setInteger("numServicio", Parametro.SERVICIO_RoturaPavimentoVeredaConcreto_CDCA.getInt()).uniqueResult();
                adicional = adicional + (cantidad * (tbServicio.getPrecio().doubleValue()));
                tbServicio = (TbServicio) s.getNamedQuery("TbServicio.findByNumServicio").setInteger("numServicio", Parametro.SERVICIO_ReposicionPavimentoVeredaConcreto_CDCA.getInt()).uniqueResult();
                adicional = adicional + (cantidad * (tbServicio.getPrecio().doubleValue()));
            }
            if (tbResultadoDetalle.getTipoPavimentoSardinel() != null) {
                cantidad = tbResultadoDetalle.getTipoPavimentoSardinel().doubleValue();
                tbServicio = (TbServicio) s.getNamedQuery("TbServicio.findByNumServicio").setInteger("numServicio", Parametro.SERVICIO_RoturaPavimentoSardinel_CDCA.getInt()).uniqueResult();
                adicional = adicional + (cantidad * (tbServicio.getPrecio().doubleValue()));
                tbServicio = (TbServicio) s.getNamedQuery("TbServicio.findByNumServicio").setInteger("numServicio", Parametro.SERVICIO_ReposicionPavimentoSardinel_CDCA.getInt()).uniqueResult();
                adicional = adicional + (cantidad * (tbServicio.getPrecio().doubleValue()));
            }

            //Movimiento de Tierras
            //Para Terreno Normal
            if (tbResultadoDetalle.getTipoTerrenoNormalLongitud() != null) {
                cantidad = tbResultadoDetalle.getTipoTerrenoNormalLongitud().doubleValue();
                cantidadM3Movimiento = tbResultadoDetalle.getTipoTerrenoNormalLongitud().doubleValue() * tbResultadoDetalle.getTipoTerrenoNormalAncho().doubleValue() * tbResultadoDetalle.getTipoTerrenoNormalAltura().doubleValue();
                if (new Double("0.6").equals(tbResultadoDetalle.getTipoTerrenoNormalAncho().doubleValue())) {
                    if (new Double("1.0").equals(tbResultadoDetalle.getTipoTerrenoNormalAltura().doubleValue())) {
                        tbServicio = (TbServicio) s.getNamedQuery("TbServicio.findByNumServicio").setInteger("numServicio", Parametro.SERVICIO_ExcavacionTerrenoNormal_MLxPUNTO_SEISxUNO_CDCA.getInt()).uniqueResult();
                        adicional = adicional + (cantidad * (tbServicio.getPrecio().doubleValue()));
//                    tbServicio = (TbServicio) s.getNamedQuery("TbServicio.findByNumServicio").setInteger("numServicio", Parametro.SERVICIO_RellenoCompactacion_MLxPUNTO_SEISxUNO_CDCA.getInt()).uniqueResult();
//                    adicional = adicional.add(cantidad.multiply(tbServicio.getPrecio()));
                    } else if (new Double("1.5").equals(tbResultadoDetalle.getTipoTerrenoNormalAltura().doubleValue())) {
                        tbServicio = (TbServicio) s.getNamedQuery("TbServicio.findByNumServicio").setInteger("numServicio", Parametro.SERVICIO_ExcavacionTerrenoNormal_MLxPUNTO_SEISxUNO_MEDIO_CDCA.getInt()).uniqueResult();
                        adicional = adicional + (cantidad * (tbServicio.getPrecio().doubleValue()));
//                    tbServicio = (TbServicio) s.getNamedQuery("TbServicio.findByNumServicio").setInteger("numServicio", Parametro.SERVICIO_RellenoCompactacion_MLxPUNTO_SEISxUNO_MEDIO_CDCA.getInt()).uniqueResult();
//                    adicional = adicional.add(cantidad.multiply(tbServicio.getPrecio()));
                    } else if (new Double("2.0").equals(tbResultadoDetalle.getTipoTerrenoNormalAltura().doubleValue())) {
                        tbServicio = (TbServicio) s.getNamedQuery("TbServicio.findByNumServicio").setInteger("numServicio", Parametro.SERVICIO_ExcavacionTerrenoNormal_MLxPUNTO_SEISxDOS_CDCA.getInt()).uniqueResult();
                        adicional = adicional + (cantidad * (tbServicio.getPrecio().doubleValue()));
//                    tbServicio = (TbServicio) s.getNamedQuery("TbServicio.findByNumServicio").setInteger("numServicio", Parametro.SERVICIO_RellenoCompactacion_MLxPUNTO_SEISxDOS_CDCA.getInt()).uniqueResult();
//                    adicional = adicional.add(cantidad.multiply(tbServicio.getPrecio()));
                    } else if (new Double("2.5").equals(tbResultadoDetalle.getTipoTerrenoNormalAltura().doubleValue())) {
                        tbServicio = (TbServicio) s.getNamedQuery("TbServicio.findByNumServicio").setInteger("numServicio", Parametro.SERVICIO_ExcavacionTerrenoNormal_MLxPUNTO_SEISxDOS_MEDIO_CDCA.getInt()).uniqueResult();
                        adicional = adicional + (cantidad * (tbServicio.getPrecio().doubleValue()));
//                    tbServicio = (TbServicio) s.getNamedQuery("TbServicio.findByNumServicio").setInteger("numServicio", Parametro.SERVICIO_RellenoCompactacion_MLxPUNTO_SEISxDOS_MEDIO_CDCA.getInt()).uniqueResult();
//                    adicional = adicional.add(cantidad.multiply(tbServicio.getPrecio()));
                    } else {
                        throw new ExceptionAdministrarResultadoAcciones(ExceptionAdministrarResultadoAcciones.ErrorResultadoAcciones.ALTURA_INGRESADA_NO_TIENE_PRESUPUESTO_EN_ADICIONALES_PARA_ACCION_CIERRE_REAPERTURA_DRASTICO_MEDIO_METRO);
                    }

                } else if (new Double("0.8").equals(tbResultadoDetalle.getTipoTerrenoNormalAncho().doubleValue())) {
                    if (new Double("1.0").equals(tbResultadoDetalle.getTipoTerrenoNormalAltura().doubleValue())) {
                        tbServicio = (TbServicio) s.getNamedQuery("TbServicio.findByNumServicio").setInteger("numServicio", Parametro.SERVICIO_ExcavacionTerrenoNormal_MLxPUNTO_OCHOxUNO_CDCA.getInt()).uniqueResult();
                        adicional = adicional + (cantidad * (tbServicio.getPrecio().doubleValue()));
//                    tbServicio = (TbServicio) s.getNamedQuery("TbServicio.findByNumServicio").setInteger("numServicio", Parametro.SERVICIO_RellenoCompactacion_MLxPUNTO_OCHOxUNO_CDCA.getInt()).uniqueResult();
//                    adicional = adicional.add(cantidad.multiply(tbServicio.getPrecio()));
                    } else if (new Double("1.5").equals(tbResultadoDetalle.getTipoTerrenoNormalAltura().doubleValue())) {
                        tbServicio = (TbServicio) s.getNamedQuery("TbServicio.findByNumServicio").setInteger("numServicio", Parametro.SERVICIO_ExcavacionTerrenoNormal_MLxPUNTO_OCHOxUNO_MEDIO_CDCA.getInt()).uniqueResult();
                        adicional = adicional + (cantidad * (tbServicio.getPrecio().doubleValue()));
//                    tbServicio = (TbServicio) s.getNamedQuery("TbServicio.findByNumServicio").setInteger("numServicio", Parametro.SERVICIO_RellenoCompactacion_MLxPUNTO_OCHOxUNO_MEDIO_CDCA.getInt()).uniqueResult();
//                    adicional = adicional.add(cantidad.multiply(tbServicio.getPrecio()));
                    } else if (new Double("2.0").equals(tbResultadoDetalle.getTipoTerrenoNormalAltura().doubleValue())) {
                        tbServicio = (TbServicio) s.getNamedQuery("TbServicio.findByNumServicio").setInteger("numServicio", Parametro.SERVICIO_ExcavacionTerrenoNormal_MLxPUNTO_OCHOxDOS_CDCA.getInt()).uniqueResult();
                        adicional = adicional + (cantidad * (tbServicio.getPrecio().doubleValue()));
//                    tbServicio = (TbServicio) s.getNamedQuery("TbServicio.findByNumServicio").setInteger("numServicio", Parametro.SERVICIO_RellenoCompactacion_MLxPUNTO_OCHOxDOS_CDCA.getInt()).uniqueResult();
//                    adicional = adicional.add(cantidad.multiply(tbServicio.getPrecio()));
                    } else if (new Double("2.5").equals(tbResultadoDetalle.getTipoTerrenoNormalAltura().doubleValue())) {
                        tbServicio = (TbServicio) s.getNamedQuery("TbServicio.findByNumServicio").setInteger("numServicio", Parametro.SERVICIO_ExcavacionTerrenoNormal_MLxPUNTO_OCHOxDOS_MEDIO_CDCA.getInt()).uniqueResult();
                        adicional = adicional + (cantidad * (tbServicio.getPrecio().doubleValue()));
//                    tbServicio = (TbServicio) s.getNamedQuery("TbServicio.findByNumServicio").setInteger("numServicio", Parametro.SERVICIO_RellenoCompactacion_MLxPUNTO_OCHOxDOS_MEDIO_CDCA.getInt()).uniqueResult();
//                    adicional = adicional.add(cantidad.multiply(tbServicio.getPrecio()));
                    } else {
                        throw new ExceptionAdministrarResultadoAcciones(ExceptionAdministrarResultadoAcciones.ErrorResultadoAcciones.ALTURA_INGRESADA_NO_TIENE_PRESUPUESTO_EN_ADICIONALES_PARA_ACCION_CIERRE_REAPERTURA_DRASTICO_MEDIO_METRO);
                    }
                } else {
                    throw new ExceptionAdministrarResultadoAcciones(ExceptionAdministrarResultadoAcciones.ErrorResultadoAcciones.ANCHO_INGRESADO_NO_TIENE_PRESUPUESTO_EN_ADICIONALES_PARA_ACCION_CIERRE_REAPERTURA_DRASTICO_MEDIO_METRO);
                }
            }

            //Para Terreno Semirocoso
            if (tbResultadoDetalle.getTipoTerrenoSemirocosoLongitud() != null) {
                cantidad = tbResultadoDetalle.getTipoTerrenoSemirocosoLongitud().doubleValue();
                cantidadM3Movimiento = tbResultadoDetalle.getTipoTerrenoSemirocosoLongitud().doubleValue() * tbResultadoDetalle.getTipoTerrenoSemirocosoAncho().doubleValue() * tbResultadoDetalle.getTipoTerrenoSemirocosoAltura().doubleValue();
                if (new Double("0.6").equals(tbResultadoDetalle.getTipoTerrenoSemirocosoAncho().doubleValue())) {
                    if (new Double("1.0").equals(tbResultadoDetalle.getTipoTerrenoSemirocosoAltura().doubleValue())) {
                        tbServicio = (TbServicio) s.getNamedQuery("TbServicio.findByNumServicio").setInteger("numServicio", Parametro.SERVICIO_ExcavacionTerrenoSemirocoso_MLxPUNTO_SEISxUNO_CDCA.getInt()).uniqueResult();
                        adicional = adicional + (cantidad * (tbServicio.getPrecio().doubleValue()));
//                    tbServicio = (TbServicio) s.getNamedQuery("TbServicio.findByNumServicio").setInteger("numServicio", Parametro.SERVICIO_RellenoCompactacion_MLxPUNTO_SEISxUNO_CDCA.getInt()).uniqueResult();
//                    adicional = adicional.add(cantidad.multiply(tbServicio.getPrecio()));
                    } else if (new Double("1.5").equals(tbResultadoDetalle.getTipoTerrenoSemirocosoAltura().doubleValue())) {
                        tbServicio = (TbServicio) s.getNamedQuery("TbServicio.findByNumServicio").setInteger("numServicio", Parametro.SERVICIO_ExcavacionTerrenoSemirocoso_MLxPUNTO_SEISxUNO_MEDIO_CDCA.getInt()).uniqueResult();
                        adicional = adicional + (cantidad * (tbServicio.getPrecio().doubleValue()));
//                    tbServicio = (TbServicio) s.getNamedQuery("TbServicio.findByNumServicio").setInteger("numServicio", Parametro.SERVICIO_RellenoCompactacion_MLxPUNTO_SEISxUNO_MEDIO_CDCA.getInt()).uniqueResult();
//                    adicional = adicional.add(cantidad.multiply(tbServicio.getPrecio()));
                    } else if (new Double("2.0").equals(tbResultadoDetalle.getTipoTerrenoSemirocosoAltura().doubleValue())) {
                        tbServicio = (TbServicio) s.getNamedQuery("TbServicio.findByNumServicio").setInteger("numServicio", Parametro.SERVICIO_ExcavacionTerrenoSemirocoso_MLxPUNTO_SEISxDOS_CDCA.getInt()).uniqueResult();
                        adicional = adicional + (cantidad * (tbServicio.getPrecio().doubleValue()));
//                    tbServicio = (TbServicio) s.getNamedQuery("TbServicio.findByNumServicio").setInteger("numServicio", Parametro.SERVICIO_RellenoCompactacion_MLxPUNTO_SEISxDOS_CDCA.getInt()).uniqueResult();
//                    adicional = adicional.add(cantidad.multiply(tbServicio.getPrecio()));
                    } else if (new Double("2.5").equals(tbResultadoDetalle.getTipoTerrenoSemirocosoAltura().doubleValue())) {
                        tbServicio = (TbServicio) s.getNamedQuery("TbServicio.findByNumServicio").setInteger("numServicio", Parametro.SERVICIO_ExcavacionTerrenoSemirocoso_MLxPUNTO_SEISxDOS_MEDIO_CDCA.getInt()).uniqueResult();
                        adicional = adicional + (cantidad * (tbServicio.getPrecio().doubleValue()));
//                    tbServicio = (TbServicio) s.getNamedQuery("TbServicio.findByNumServicio").setInteger("numServicio", Parametro.SERVICIO_RellenoCompactacion_MLxPUNTO_SEISxDOS_MEDIO_CDCA.getInt()).uniqueResult();
//                    adicional = adicional.add(cantidad.multiply(tbServicio.getPrecio()));
                    } else {
                        throw new ExceptionAdministrarResultadoAcciones(ExceptionAdministrarResultadoAcciones.ErrorResultadoAcciones.ALTURA_INGRESADA_NO_TIENE_PRESUPUESTO_EN_ADICIONALES_PARA_ACCION_CIERRE_REAPERTURA_DRASTICO_MEDIO_METRO);
                    }

                } else if (new Double("0.8").equals(tbResultadoDetalle.getTipoTerrenoSemirocosoAncho().doubleValue())) {
                    if (new Double("1.0").equals(tbResultadoDetalle.getTipoTerrenoSemirocosoAltura().doubleValue())) {
                        tbServicio = (TbServicio) s.getNamedQuery("TbServicio.findByNumServicio").setInteger("numServicio", Parametro.SERVICIO_ExcavacionTerrenoSemirocoso_MLxPUNTO_OCHOxUNO_CDCA.getInt()).uniqueResult();
                        adicional = adicional + (cantidad * (tbServicio.getPrecio().doubleValue()));
//                    tbServicio = (TbServicio) s.getNamedQuery("TbServicio.findByNumServicio").setInteger("numServicio", Parametro.SERVICIO_RellenoCompactacion_MLxPUNTO_OCHOxUNO_CDCA.getInt()).uniqueResult();
//                    adicional = adicional.add(cantidad.multiply(tbServicio.getPrecio()));
                    } else if (new Double("1.5").equals(tbResultadoDetalle.getTipoTerrenoSemirocosoAltura().doubleValue())) {
                        tbServicio = (TbServicio) s.getNamedQuery("TbServicio.findByNumServicio").setInteger("numServicio", Parametro.SERVICIO_ExcavacionTerrenoSemirocoso_MLxPUNTO_OCHOxUNO_MEDIO_CDCA.getInt()).uniqueResult();
                        adicional = adicional + (cantidad * (tbServicio.getPrecio().doubleValue()));
//                    tbServicio = (TbServicio) s.getNamedQuery("TbServicio.findByNumServicio").setInteger("numServicio", Parametro.SERVICIO_RellenoCompactacion_MLxPUNTO_OCHOxUNO_MEDIO_CDCA.getInt()).uniqueResult();
//                    adicional = adicional.add(cantidad.multiply(tbServicio.getPrecio()));
                    } else if (new Double("2.0").equals(tbResultadoDetalle.getTipoTerrenoSemirocosoAltura().doubleValue())) {
                        tbServicio = (TbServicio) s.getNamedQuery("TbServicio.findByNumServicio").setInteger("numServicio", Parametro.SERVICIO_ExcavacionTerrenoSemirocoso_MLxPUNTO_OCHOxDOS_CDCA.getInt()).uniqueResult();
                        adicional = adicional + (cantidad * (tbServicio.getPrecio().doubleValue()));
//                    tbServicio = (TbServicio) s.getNamedQuery("TbServicio.findByNumServicio").setInteger("numServicio", Parametro.SERVICIO_RellenoCompactacion_MLxPUNTO_OCHOxDOS_CDCA.getInt()).uniqueResult();
//                    adicional = adicional.add(cantidad.multiply(tbServicio.getPrecio()));
                    } else if (new Double("2.5").equals(tbResultadoDetalle.getTipoTerrenoSemirocosoAltura().doubleValue())) {
                        tbServicio = (TbServicio) s.getNamedQuery("TbServicio.findByNumServicio").setInteger("numServicio", Parametro.SERVICIO_ExcavacionTerrenoSemirocoso_MLxPUNTO_OCHOxDOS_MEDIO_CDCA.getInt()).uniqueResult();
                        adicional = adicional + (cantidad * (tbServicio.getPrecio().doubleValue()));
//                    tbServicio = (TbServicio) s.getNamedQuery("TbServicio.findByNumServicio").setInteger("numServicio", Parametro.SERVICIO_RellenoCompactacion_MLxPUNTO_OCHOxDOS_MEDIO_CDCA.getInt()).uniqueResult();
//                    adicional = adicional.add(cantidad.multiply(tbServicio.getPrecio()));
                    } else {
                        throw new ExceptionAdministrarResultadoAcciones(ExceptionAdministrarResultadoAcciones.ErrorResultadoAcciones.ALTURA_INGRESADA_NO_TIENE_PRESUPUESTO_EN_ADICIONALES_PARA_ACCION_CIERRE_REAPERTURA_DRASTICO_MEDIO_METRO);
                    }
                } else {
                    throw new ExceptionAdministrarResultadoAcciones(ExceptionAdministrarResultadoAcciones.ErrorResultadoAcciones.ANCHO_INGRESADO_NO_TIENE_PRESUPUESTO_EN_ADICIONALES_PARA_ACCION_CIERRE_REAPERTURA_DRASTICO_MEDIO_METRO);
                }
            }

            //Para Terreno Rocoso
            if (tbResultadoDetalle.getTipoTerrenoRocosoLongitud() != null) {
                cantidad = tbResultadoDetalle.getTipoTerrenoRocosoLongitud().doubleValue();
                cantidadM3Movimiento = tbResultadoDetalle.getTipoTerrenoRocosoLongitud().doubleValue() * tbResultadoDetalle.getTipoTerrenoRocosoAncho().doubleValue() * tbResultadoDetalle.getTipoTerrenoRocosoAltura().doubleValue();
                if (new Double("0.6").equals(tbResultadoDetalle.getTipoTerrenoRocosoAncho().doubleValue())) {
                    if (new Double("1.0").equals(tbResultadoDetalle.getTipoTerrenoRocosoAltura().doubleValue())) {
                        tbServicio = (TbServicio) s.getNamedQuery("TbServicio.findByNumServicio").setInteger("numServicio", Parametro.SERVICIO_ExcavacionTerrenoRocoso_MLxPUNTO_SEISxUNO_CDCA.getInt()).uniqueResult();
                        adicional = adicional + (cantidad * (tbServicio.getPrecio().doubleValue()));
//                    tbServicio = (TbServicio) s.getNamedQuery("TbServicio.findByNumServicio").setInteger("numServicio", Parametro.SERVICIO_RellenoCompactacion_MLxPUNTO_SEISxUNO_CDCA.getInt()).uniqueResult();
//                    adicional = adicional.add(cantidad.multiply(tbServicio.getPrecio()));
                    } else if (new Double("1.5").equals(tbResultadoDetalle.getTipoTerrenoRocosoAltura().doubleValue())) {
                        tbServicio = (TbServicio) s.getNamedQuery("TbServicio.findByNumServicio").setInteger("numServicio", Parametro.SERVICIO_ExcavacionTerrenoRocoso_MLxPUNTO_SEISxUNO_MEDIO_CDCA.getInt()).uniqueResult();
                        adicional = adicional + (cantidad * (tbServicio.getPrecio().doubleValue()));
//                    tbServicio = (TbServicio) s.getNamedQuery("TbServicio.findByNumServicio").setInteger("numServicio", Parametro.SERVICIO_RellenoCompactacion_MLxPUNTO_SEISxUNO_MEDIO_CDCA.getInt()).uniqueResult();
//                    adicional = adicional.add(cantidad.multiply(tbServicio.getPrecio()));
                    } else if (new Double("2.0").equals(tbResultadoDetalle.getTipoTerrenoRocosoAltura().doubleValue())) {
                        tbServicio = (TbServicio) s.getNamedQuery("TbServicio.findByNumServicio").setInteger("numServicio", Parametro.SERVICIO_ExcavacionTerrenoRocoso_MLxPUNTO_SEISxDOS_CDCA.getInt()).uniqueResult();
                        adicional = adicional + (cantidad * (tbServicio.getPrecio().doubleValue()));
//                    tbServicio = (TbServicio) s.getNamedQuery("TbServicio.findByNumServicio").setInteger("numServicio", Parametro.SERVICIO_RellenoCompactacion_MLxPUNTO_SEISxDOS_CDCA.getInt()).uniqueResult();
//                    adicional = adicional.add(cantidad.multiply(tbServicio.getPrecio()));
                    } else if (new Double("2.5").equals(tbResultadoDetalle.getTipoTerrenoRocosoAltura().doubleValue())) {
                        tbServicio = (TbServicio) s.getNamedQuery("TbServicio.findByNumServicio").setInteger("numServicio", Parametro.SERVICIO_ExcavacionTerrenoRocoso_MLxPUNTO_SEISxDOS_MEDIO_CDCA.getInt()).uniqueResult();
                        adicional = adicional + (cantidad * (tbServicio.getPrecio().doubleValue()));
//                    tbServicio = (TbServicio) s.getNamedQuery("TbServicio.findByNumServicio").setInteger("numServicio", Parametro.SERVICIO_RellenoCompactacion_MLxPUNTO_SEISxDOS_MEDIO_CDCA.getInt()).uniqueResult();
//                    adicional = adicional.add(cantidad.multiply(tbServicio.getPrecio()));
                    } else {
                        throw new ExceptionAdministrarResultadoAcciones(ExceptionAdministrarResultadoAcciones.ErrorResultadoAcciones.ALTURA_INGRESADA_NO_TIENE_PRESUPUESTO_EN_ADICIONALES_PARA_ACCION_CIERRE_REAPERTURA_DRASTICO_MEDIO_METRO);
                    }

                } else if (new Double("0.8").equals(tbResultadoDetalle.getTipoTerrenoRocosoAncho().doubleValue())) {
                    if (new Double("1.0").equals(tbResultadoDetalle.getTipoTerrenoRocosoAltura().doubleValue())) {
                        tbServicio = (TbServicio) s.getNamedQuery("TbServicio.findByNumServicio").setInteger("numServicio", Parametro.SERVICIO_ExcavacionTerrenoRocoso_MLxPUNTO_OCHOxUNO_CDCA.getInt()).uniqueResult();
                        adicional = adicional + (cantidad * (tbServicio.getPrecio().doubleValue()));
//                    tbServicio = (TbServicio) s.getNamedQuery("TbServicio.findByNumServicio").setInteger("numServicio", Parametro.SERVICIO_RellenoCompactacion_MLxPUNTO_OCHOxUNO_CDCA.getInt()).uniqueResult();
//                    adicional = adicional.add(cantidad.multiply(tbServicio.getPrecio()));
                    } else if (new Double("1.5").equals(tbResultadoDetalle.getTipoTerrenoRocosoAltura().doubleValue())) {
                        tbServicio = (TbServicio) s.getNamedQuery("TbServicio.findByNumServicio").setInteger("numServicio", Parametro.SERVICIO_ExcavacionTerrenoRocoso_MLxPUNTO_OCHOxUNO_MEDIO_CDCA.getInt()).uniqueResult();
                        adicional = adicional + (cantidad * (tbServicio.getPrecio().doubleValue()));
//                    tbServicio = (TbServicio) s.getNamedQuery("TbServicio.findByNumServicio").setInteger("numServicio", Parametro.SERVICIO_RellenoCompactacion_MLxPUNTO_OCHOxUNO_MEDIO_CDCA.getInt()).uniqueResult();
//                    adicional = adicional.add(cantidad.multiply(tbServicio.getPrecio()));
                    } else if (new Double("2.0").equals(tbResultadoDetalle.getTipoTerrenoRocosoAltura().doubleValue())) {
                        tbServicio = (TbServicio) s.getNamedQuery("TbServicio.findByNumServicio").setInteger("numServicio", Parametro.SERVICIO_ExcavacionTerrenoRocoso_MLxPUNTO_OCHOxDOS_CDCA.getInt()).uniqueResult();
                        adicional = adicional + (cantidad * (tbServicio.getPrecio().doubleValue()));
//                    tbServicio = (TbServicio) s.getNamedQuery("TbServicio.findByNumServicio").setInteger("numServicio", Parametro.SERVICIO_RellenoCompactacion_MLxPUNTO_OCHOxDOS_CDCA.getInt()).uniqueResult();
//                    adicional = adicional.add(cantidad.multiply(tbServicio.getPrecio()));
                    } else if (new Double("2.5").equals(tbResultadoDetalle.getTipoTerrenoRocosoAltura().doubleValue())) {
                        tbServicio = (TbServicio) s.getNamedQuery("TbServicio.findByNumServicio").setInteger("numServicio", Parametro.SERVICIO_ExcavacionTerrenoRocoso_MLxPUNTO_OCHOxDOS_MEDIO_CDCA.getInt()).uniqueResult();
                        adicional = adicional + (cantidad * (tbServicio.getPrecio().doubleValue()));
//                    tbServicio = (TbServicio) s.getNamedQuery("TbServicio.findByNumServicio").setInteger("numServicio", Parametro.SERVICIO_RellenoCompactacion_MLxPUNTO_OCHOxDOS_MEDIO_CDCA.getInt()).uniqueResult();
//                    adicional = adicional.add(cantidad.multiply(tbServicio.getPrecio()));
                    } else {
                        throw new ExceptionAdministrarResultadoAcciones(ExceptionAdministrarResultadoAcciones.ErrorResultadoAcciones.ALTURA_INGRESADA_NO_TIENE_PRESUPUESTO_EN_ADICIONALES_PARA_ACCION_CIERRE_REAPERTURA_DRASTICO_MEDIO_METRO);
                    }
                } else {
                    throw new ExceptionAdministrarResultadoAcciones(ExceptionAdministrarResultadoAcciones.ErrorResultadoAcciones.ANCHO_INGRESADO_NO_TIENE_PRESUPUESTO_EN_ADICIONALES_PARA_ACCION_CIERRE_REAPERTURA_DRASTICO_MEDIO_METRO);
                }
            }
            if (tbResultadoDetalle.getEliminacionExcedenteLimpieza() != null) {
                cantidad = tbResultadoDetalle.getEliminacionExcedenteLimpieza().doubleValue();
//                cantidad = tbResultadoDetalle.getEliminacionExcedenteLimpieza().multiply(cantidadM3Movimiento);
                if (tbResultadoDetalle.getEliminacionExcedenteLimpieza().doubleValue() >= 0 && tbResultadoDetalle.getEliminacionExcedenteLimpieza().doubleValue() <= 0.05) {
                    tbServicio = (TbServicio) s.getNamedQuery("TbServicio.findByNumServicio").setInteger("numServicio", Parametro.SERVICIO_EliminacionExcedenteLimpiezaZonaTrabajo_CDCA.getInt()).uniqueResult();
                    adicional = adicional + (cantidad * (tbServicio.getPrecio().doubleValue()));
                } else {
                    throw new ExceptionAdministrarResultadoAcciones(ExceptionAdministrarResultadoAcciones.ErrorResultadoAcciones.MONTO_MAXIMO_ELIMINACION_EXCEDENTE_SUPERADO);
                }
            }
        }

        return adicional;
    }
    
    private ServicioMontoAdicional buscarServicioMasMontoAdicional( TbResultadoDetalle tbResultadoDetalle, TbConexionAgua tbConexionAgua, TbConexionDesague tbConexionDesague,boolean isPorVMA, Session s) throws Exception {
        Double adicional = new Double(0);
        TbServicio tbServicio = null;
        TbServicio tbServicioPrincipal = null;
        ServicioMontoAdicional servicioMontoAdicional  = new ServicioMontoAdicional();
        int numServicioLevantamiento = -1;
        if (tbConexionAgua != null) {
            if (Parametro.idDiametroCoagua_MEDIA_PULGADA.getVal().equals(tbConexionAgua.getIdDiametroConaguaT()) || Parametro.idDiametroCoagua_TRES_CUARTOS_PULGADA.getVal().equals(tbConexionAgua.getIdDiametroConaguaT()) || Parametro.idDiametroCoagua_UNA_PULGADA.getVal().equals(tbConexionAgua.getIdDiametroConaguaT())) {
                //De 15mm a 25 mm
                numServicioLevantamiento = isPorVMA ? Parametro.SERVICIO_LevantamientoConexionDeAgua15mm25mm_VMA.getInt() : Parametro.SERVICIO_RetiroConexionDeAgua15mm25mm.getInt();
                tbServicioPrincipal = (TbServicio) s.getNamedQuery("TbServicio.findByNumServicio").setLong("numServicio", numServicioLevantamiento).uniqueResult();
                if (tbResultadoDetalle.getFlagRetiroCaja()) {
                    tbServicio = (TbServicio) s.getNamedQuery("TbServicio.findByNumServicio").setInteger("numServicio", Parametro.SERVICIO_RetiroCajaMedidor15mm25mm.getInt()).uniqueResult();
                    adicional = adicional + (tbServicio.getPrecio().doubleValue());
                }
            } else if (Parametro.idDiametroCoagua_DOS_PULGADAS.getVal().equals(tbConexionAgua.getIdDiametroConaguaT()) || Parametro.idDiametroCoagua_TRE_PULGADAS.getVal().equals(tbConexionAgua.getIdDiametroConaguaT()) || Parametro.idDiametroCoagua_CUATRO_PULGADAS.getVal().equals(tbConexionAgua.getIdDiametroConaguaT())) {
                //De 50mm a 100mm
                numServicioLevantamiento = isPorVMA ? Parametro.SERVICIO_LevantamientoConexionDeAgua50mm100mm_VMA.getInt() : Parametro.SERVICIO_RetiroConexionDeAgua50mm100mm.getInt();
                tbServicioPrincipal = (TbServicio) s.getNamedQuery("TbServicio.findByNumServicio").setLong("numServicio", numServicioLevantamiento).uniqueResult();
                if (tbResultadoDetalle.getFlagRetiroCaja()) {
                    tbServicio = (TbServicio) s.getNamedQuery("TbServicio.findByNumServicio").setInteger("numServicio", Parametro.SERVICIO_RetiroCajaMedidor50mm100mm.getInt()).uniqueResult();
                    adicional = adicional + (tbServicio.getPrecio().doubleValue());
                }
            } else {
                throw new ExceptionAdministrarResultadoAcciones(ExceptionAdministrarResultadoAcciones.ErrorResultadoAcciones.DIAMETRO_CONEXION_AGUA_SIN_PRESUPUESTO_LEVANTAMIENTO);
            }
        } else if (tbConexionDesague != null) {
            numServicioLevantamiento = isPorVMA ? Parametro.SERVICIO_LevantamientoConexionDeAlcantarillado_VMA.getInt() : Parametro.SERVICIO_RetiroConexionDeAlcantarillado.getInt();
            tbServicioPrincipal = (TbServicio) s.getNamedQuery("TbServicio.findByNumServicio").setLong("numServicio", numServicioLevantamiento).uniqueResult();
            if (tbResultadoDetalle.getFlagRetiroCaja()) {
                tbServicio = (TbServicio) s.getNamedQuery("TbServicio.findByNumServicio").setInteger("numServicio", Parametro.SERVICIO_RetiroCajaRegistroAlcantarillado.getInt()).uniqueResult();
                adicional = adicional + (tbServicio.getPrecio().doubleValue());
            }
        }
        
            
        if (tbResultadoDetalle.getFlagAdicionales()) {
            Double cantidad;
            Double cantidadM3Movimiento = new Double(0);
            //Tipo de Pavimento
            if (tbResultadoDetalle.getTipoPavimentoAsfaltico() != null) {
                cantidad = tbResultadoDetalle.getTipoPavimentoAsfaltico().doubleValue();
                tbServicio = (TbServicio) s.getNamedQuery("TbServicio.findByNumServicio").setInteger("numServicio", Parametro.SERVICIO_RoturaPavimentoAsfaltico_CDCA.getInt()).uniqueResult();
                adicional = adicional + (cantidad * (tbServicio.getPrecio().doubleValue()));
                tbServicio = (TbServicio) s.getNamedQuery("TbServicio.findByNumServicio").setInteger("numServicio", Parametro.SERVICIO_ReposicionPavimentoAsfaltico_CDCA.getInt()).uniqueResult();
                adicional = adicional + (cantidad * (tbServicio.getPrecio().doubleValue()));
            }
            if (tbResultadoDetalle.getTipoPavimentoConcreto() != null) {
                cantidad = tbResultadoDetalle.getTipoPavimentoConcreto().doubleValue();
                tbServicio = (TbServicio) s.getNamedQuery("TbServicio.findByNumServicio").setInteger("numServicio", Parametro.SERVICIO_RoturaPavimentoConcreto_CDCA.getInt()).uniqueResult();
                adicional = adicional + (cantidad * (tbServicio.getPrecio().doubleValue()));
                tbServicio = (TbServicio) s.getNamedQuery("TbServicio.findByNumServicio").setInteger("numServicio", Parametro.SERVICIO_ReposicionPavimentoConcreto_CDCA.getInt()).uniqueResult();
                adicional = adicional + (cantidad * (tbServicio.getPrecio().doubleValue()));
            }
            if (tbResultadoDetalle.getTipoPavimentoMixto() != null) {
                cantidad = tbResultadoDetalle.getTipoPavimentoMixto().doubleValue();
                tbServicio = (TbServicio) s.getNamedQuery("TbServicio.findByNumServicio").setInteger("numServicio", Parametro.SERVICIO_RoturaPavimentoMixto_CDCA.getInt()).uniqueResult();
                adicional = adicional + (cantidad * (tbServicio.getPrecio().doubleValue()));
                tbServicio = (TbServicio) s.getNamedQuery("TbServicio.findByNumServicio").setInteger("numServicio", Parametro.SERVICIO_ReposicionPavimentoMixto_CDCA.getInt()).uniqueResult();
                adicional = adicional + (cantidad * (tbServicio.getPrecio().doubleValue()));
            }
            if (tbResultadoDetalle.getTipoPavimentoVeredaConcreto() != null) {
                cantidad = tbResultadoDetalle.getTipoPavimentoVeredaConcreto().doubleValue();
                tbServicio = (TbServicio) s.getNamedQuery("TbServicio.findByNumServicio").setInteger("numServicio", Parametro.SERVICIO_RoturaPavimentoVeredaConcreto_CDCA.getInt()).uniqueResult();
                adicional = adicional + (cantidad * (tbServicio.getPrecio().doubleValue()));
                tbServicio = (TbServicio) s.getNamedQuery("TbServicio.findByNumServicio").setInteger("numServicio", Parametro.SERVICIO_ReposicionPavimentoVeredaConcreto_CDCA.getInt()).uniqueResult();
                adicional = adicional + (cantidad * (tbServicio.getPrecio().doubleValue()));
            }
            if (tbResultadoDetalle.getTipoPavimentoSardinel() != null) {
                cantidad = tbResultadoDetalle.getTipoPavimentoSardinel().doubleValue();
                tbServicio = (TbServicio) s.getNamedQuery("TbServicio.findByNumServicio").setInteger("numServicio", Parametro.SERVICIO_RoturaPavimentoSardinel_CDCA.getInt()).uniqueResult();
                adicional = adicional + (cantidad * (tbServicio.getPrecio().doubleValue()));
                tbServicio = (TbServicio) s.getNamedQuery("TbServicio.findByNumServicio").setInteger("numServicio", Parametro.SERVICIO_ReposicionPavimentoSardinel_CDCA.getInt()).uniqueResult();
                adicional = adicional + (cantidad * (tbServicio.getPrecio().doubleValue()));
            }

            //Movimiento de Tierras
            //Para Terreno Normal
            if (tbResultadoDetalle.getTipoTerrenoNormalLongitud() != null) {
                cantidad = tbResultadoDetalle.getTipoTerrenoNormalLongitud().doubleValue();
                cantidadM3Movimiento = tbResultadoDetalle.getTipoTerrenoNormalLongitud().doubleValue() * tbResultadoDetalle.getTipoTerrenoNormalAncho().doubleValue() * tbResultadoDetalle.getTipoTerrenoNormalAltura().doubleValue();
                if (new Double("0.6").equals(tbResultadoDetalle.getTipoTerrenoNormalAncho().doubleValue())) {
                    if (new Double("1.0").equals(tbResultadoDetalle.getTipoTerrenoNormalAltura().doubleValue())) {
                        tbServicio = (TbServicio) s.getNamedQuery("TbServicio.findByNumServicio").setInteger("numServicio", Parametro.SERVICIO_ExcavacionTerrenoNormal_MLxPUNTO_SEISxUNO_CDCA.getInt()).uniqueResult();
                        adicional = adicional + (cantidad * (tbServicio.getPrecio().doubleValue()));
//                    tbServicio = (TbServicio) s.getNamedQuery("TbServicio.findByNumServicio").setInteger("numServicio", Parametro.SERVICIO_RellenoCompactacion_MLxPUNTO_SEISxUNO_CDCA.getInt()).uniqueResult();
//                    adicional = adicional.add(cantidad.multiply(tbServicio.getPrecio()));
                    } else if (new Double("1.5").equals(tbResultadoDetalle.getTipoTerrenoNormalAltura().doubleValue())) {
                        tbServicio = (TbServicio) s.getNamedQuery("TbServicio.findByNumServicio").setInteger("numServicio", Parametro.SERVICIO_ExcavacionTerrenoNormal_MLxPUNTO_SEISxUNO_MEDIO_CDCA.getInt()).uniqueResult();
                        adicional = adicional + (cantidad * (tbServicio.getPrecio().doubleValue()));
//                    tbServicio = (TbServicio) s.getNamedQuery("TbServicio.findByNumServicio").setInteger("numServicio", Parametro.SERVICIO_RellenoCompactacion_MLxPUNTO_SEISxUNO_MEDIO_CDCA.getInt()).uniqueResult();
//                    adicional = adicional.add(cantidad.multiply(tbServicio.getPrecio()));
                    } else if (new Double("2.0").equals(tbResultadoDetalle.getTipoTerrenoNormalAltura().doubleValue())) {
                        tbServicio = (TbServicio) s.getNamedQuery("TbServicio.findByNumServicio").setInteger("numServicio", Parametro.SERVICIO_ExcavacionTerrenoNormal_MLxPUNTO_SEISxDOS_CDCA.getInt()).uniqueResult();
                        adicional = adicional + (cantidad * (tbServicio.getPrecio().doubleValue()));
//                    tbServicio = (TbServicio) s.getNamedQuery("TbServicio.findByNumServicio").setInteger("numServicio", Parametro.SERVICIO_RellenoCompactacion_MLxPUNTO_SEISxDOS_CDCA.getInt()).uniqueResult();
//                    adicional = adicional.add(cantidad.multiply(tbServicio.getPrecio()));
                    } else if (new Double("2.5").equals(tbResultadoDetalle.getTipoTerrenoNormalAltura().doubleValue())) {
                        tbServicio = (TbServicio) s.getNamedQuery("TbServicio.findByNumServicio").setInteger("numServicio", Parametro.SERVICIO_ExcavacionTerrenoNormal_MLxPUNTO_SEISxDOS_MEDIO_CDCA.getInt()).uniqueResult();
                        adicional = adicional + (cantidad * (tbServicio.getPrecio().doubleValue()));
//                    tbServicio = (TbServicio) s.getNamedQuery("TbServicio.findByNumServicio").setInteger("numServicio", Parametro.SERVICIO_RellenoCompactacion_MLxPUNTO_SEISxDOS_MEDIO_CDCA.getInt()).uniqueResult();
//                    adicional = adicional.add(cantidad.multiply(tbServicio.getPrecio()));
                    } else {
                        throw new ExceptionAdministrarResultadoAcciones(ExceptionAdministrarResultadoAcciones.ErrorResultadoAcciones.ALTURA_INGRESADA_NO_TIENE_PRESUPUESTO_EN_ADICIONALES_PARA_ACCION_CIERRE_REAPERTURA_DRASTICO_MEDIO_METRO);
                    }

                } else if (new Double("0.8").equals(tbResultadoDetalle.getTipoTerrenoNormalAncho().doubleValue())) {
                    if (new Double("1.0").equals(tbResultadoDetalle.getTipoTerrenoNormalAltura().doubleValue())) {
                        tbServicio = (TbServicio) s.getNamedQuery("TbServicio.findByNumServicio").setInteger("numServicio", Parametro.SERVICIO_ExcavacionTerrenoNormal_MLxPUNTO_OCHOxUNO_CDCA.getInt()).uniqueResult();
                        adicional = adicional + (cantidad * (tbServicio.getPrecio().doubleValue()));
//                    tbServicio = (TbServicio) s.getNamedQuery("TbServicio.findByNumServicio").setInteger("numServicio", Parametro.SERVICIO_RellenoCompactacion_MLxPUNTO_OCHOxUNO_CDCA.getInt()).uniqueResult();
//                    adicional = adicional.add(cantidad.multiply(tbServicio.getPrecio()));
                    } else if (new Double("1.5").equals(tbResultadoDetalle.getTipoTerrenoNormalAltura().doubleValue())) {
                        tbServicio = (TbServicio) s.getNamedQuery("TbServicio.findByNumServicio").setInteger("numServicio", Parametro.SERVICIO_ExcavacionTerrenoNormal_MLxPUNTO_OCHOxUNO_MEDIO_CDCA.getInt()).uniqueResult();
                        adicional = adicional + (cantidad * (tbServicio.getPrecio().doubleValue()));
//                    tbServicio = (TbServicio) s.getNamedQuery("TbServicio.findByNumServicio").setInteger("numServicio", Parametro.SERVICIO_RellenoCompactacion_MLxPUNTO_OCHOxUNO_MEDIO_CDCA.getInt()).uniqueResult();
//                    adicional = adicional.add(cantidad.multiply(tbServicio.getPrecio()));
                    } else if (new Double("2.0").equals(tbResultadoDetalle.getTipoTerrenoNormalAltura().doubleValue())) {
                        tbServicio = (TbServicio) s.getNamedQuery("TbServicio.findByNumServicio").setInteger("numServicio", Parametro.SERVICIO_ExcavacionTerrenoNormal_MLxPUNTO_OCHOxDOS_CDCA.getInt()).uniqueResult();
                        adicional = adicional + (cantidad * (tbServicio.getPrecio().doubleValue()));
//                    tbServicio = (TbServicio) s.getNamedQuery("TbServicio.findByNumServicio").setInteger("numServicio", Parametro.SERVICIO_RellenoCompactacion_MLxPUNTO_OCHOxDOS_CDCA.getInt()).uniqueResult();
//                    adicional = adicional.add(cantidad.multiply(tbServicio.getPrecio()));
                    } else if (new Double("2.5").equals(tbResultadoDetalle.getTipoTerrenoNormalAltura().doubleValue())) {
                        tbServicio = (TbServicio) s.getNamedQuery("TbServicio.findByNumServicio").setInteger("numServicio", Parametro.SERVICIO_ExcavacionTerrenoNormal_MLxPUNTO_OCHOxDOS_MEDIO_CDCA.getInt()).uniqueResult();
                        adicional = adicional + (cantidad * (tbServicio.getPrecio().doubleValue()));
//                    tbServicio = (TbServicio) s.getNamedQuery("TbServicio.findByNumServicio").setInteger("numServicio", Parametro.SERVICIO_RellenoCompactacion_MLxPUNTO_OCHOxDOS_MEDIO_CDCA.getInt()).uniqueResult();
//                    adicional = adicional.add(cantidad.multiply(tbServicio.getPrecio()));
                    } else {
                        throw new ExceptionAdministrarResultadoAcciones(ExceptionAdministrarResultadoAcciones.ErrorResultadoAcciones.ALTURA_INGRESADA_NO_TIENE_PRESUPUESTO_EN_ADICIONALES_PARA_ACCION_CIERRE_REAPERTURA_DRASTICO_MEDIO_METRO);
                    }
                } else {
                    throw new ExceptionAdministrarResultadoAcciones(ExceptionAdministrarResultadoAcciones.ErrorResultadoAcciones.ANCHO_INGRESADO_NO_TIENE_PRESUPUESTO_EN_ADICIONALES_PARA_ACCION_CIERRE_REAPERTURA_DRASTICO_MEDIO_METRO);
                }
            }

            //Para Terreno Semirocoso
            if (tbResultadoDetalle.getTipoTerrenoSemirocosoLongitud() != null) {
                cantidad = tbResultadoDetalle.getTipoTerrenoSemirocosoLongitud().doubleValue();
                cantidadM3Movimiento = tbResultadoDetalle.getTipoTerrenoSemirocosoLongitud().doubleValue() * tbResultadoDetalle.getTipoTerrenoSemirocosoAncho().doubleValue() * tbResultadoDetalle.getTipoTerrenoSemirocosoAltura().doubleValue();
                if (new Double("0.6").equals(tbResultadoDetalle.getTipoTerrenoSemirocosoAncho().doubleValue())) {
                    if (new Double("1.0").equals(tbResultadoDetalle.getTipoTerrenoSemirocosoAltura().doubleValue())) {
                        tbServicio = (TbServicio) s.getNamedQuery("TbServicio.findByNumServicio").setInteger("numServicio", Parametro.SERVICIO_ExcavacionTerrenoSemirocoso_MLxPUNTO_SEISxUNO_CDCA.getInt()).uniqueResult();
                        adicional = adicional + (cantidad * (tbServicio.getPrecio().doubleValue()));
//                    tbServicio = (TbServicio) s.getNamedQuery("TbServicio.findByNumServicio").setInteger("numServicio", Parametro.SERVICIO_RellenoCompactacion_MLxPUNTO_SEISxUNO_CDCA.getInt()).uniqueResult();
//                    adicional = adicional.add(cantidad.multiply(tbServicio.getPrecio()));
                    } else if (new Double("1.5").equals(tbResultadoDetalle.getTipoTerrenoSemirocosoAltura().doubleValue())) {
                        tbServicio = (TbServicio) s.getNamedQuery("TbServicio.findByNumServicio").setInteger("numServicio", Parametro.SERVICIO_ExcavacionTerrenoSemirocoso_MLxPUNTO_SEISxUNO_MEDIO_CDCA.getInt()).uniqueResult();
                        adicional = adicional + (cantidad * (tbServicio.getPrecio().doubleValue()));
//                    tbServicio = (TbServicio) s.getNamedQuery("TbServicio.findByNumServicio").setInteger("numServicio", Parametro.SERVICIO_RellenoCompactacion_MLxPUNTO_SEISxUNO_MEDIO_CDCA.getInt()).uniqueResult();
//                    adicional = adicional.add(cantidad.multiply(tbServicio.getPrecio()));
                    } else if (new Double("2.0").equals(tbResultadoDetalle.getTipoTerrenoSemirocosoAltura().doubleValue())) {
                        tbServicio = (TbServicio) s.getNamedQuery("TbServicio.findByNumServicio").setInteger("numServicio", Parametro.SERVICIO_ExcavacionTerrenoSemirocoso_MLxPUNTO_SEISxDOS_CDCA.getInt()).uniqueResult();
                        adicional = adicional + (cantidad * (tbServicio.getPrecio().doubleValue()));
//                    tbServicio = (TbServicio) s.getNamedQuery("TbServicio.findByNumServicio").setInteger("numServicio", Parametro.SERVICIO_RellenoCompactacion_MLxPUNTO_SEISxDOS_CDCA.getInt()).uniqueResult();
//                    adicional = adicional.add(cantidad.multiply(tbServicio.getPrecio()));
                    } else if (new Double("2.5").equals(tbResultadoDetalle.getTipoTerrenoSemirocosoAltura().doubleValue())) {
                        tbServicio = (TbServicio) s.getNamedQuery("TbServicio.findByNumServicio").setInteger("numServicio", Parametro.SERVICIO_ExcavacionTerrenoSemirocoso_MLxPUNTO_SEISxDOS_MEDIO_CDCA.getInt()).uniqueResult();
                        adicional = adicional + (cantidad * (tbServicio.getPrecio().doubleValue()));
//                    tbServicio = (TbServicio) s.getNamedQuery("TbServicio.findByNumServicio").setInteger("numServicio", Parametro.SERVICIO_RellenoCompactacion_MLxPUNTO_SEISxDOS_MEDIO_CDCA.getInt()).uniqueResult();
//                    adicional = adicional.add(cantidad.multiply(tbServicio.getPrecio()));
                    } else {
                        throw new ExceptionAdministrarResultadoAcciones(ExceptionAdministrarResultadoAcciones.ErrorResultadoAcciones.ALTURA_INGRESADA_NO_TIENE_PRESUPUESTO_EN_ADICIONALES_PARA_ACCION_CIERRE_REAPERTURA_DRASTICO_MEDIO_METRO);
                    }

                } else if (new Double("0.8").equals(tbResultadoDetalle.getTipoTerrenoSemirocosoAncho().doubleValue())) {
                    if (new Double("1.0").equals(tbResultadoDetalle.getTipoTerrenoSemirocosoAltura().doubleValue())) {
                        tbServicio = (TbServicio) s.getNamedQuery("TbServicio.findByNumServicio").setInteger("numServicio", Parametro.SERVICIO_ExcavacionTerrenoSemirocoso_MLxPUNTO_OCHOxUNO_CDCA.getInt()).uniqueResult();
                        adicional = adicional + (cantidad * (tbServicio.getPrecio().doubleValue()));
//                    tbServicio = (TbServicio) s.getNamedQuery("TbServicio.findByNumServicio").setInteger("numServicio", Parametro.SERVICIO_RellenoCompactacion_MLxPUNTO_OCHOxUNO_CDCA.getInt()).uniqueResult();
//                    adicional = adicional.add(cantidad.multiply(tbServicio.getPrecio()));
                    } else if (new Double("1.5").equals(tbResultadoDetalle.getTipoTerrenoSemirocosoAltura().doubleValue())) {
                        tbServicio = (TbServicio) s.getNamedQuery("TbServicio.findByNumServicio").setInteger("numServicio", Parametro.SERVICIO_ExcavacionTerrenoSemirocoso_MLxPUNTO_OCHOxUNO_MEDIO_CDCA.getInt()).uniqueResult();
                        adicional = adicional + (cantidad * (tbServicio.getPrecio().doubleValue()));
//                    tbServicio = (TbServicio) s.getNamedQuery("TbServicio.findByNumServicio").setInteger("numServicio", Parametro.SERVICIO_RellenoCompactacion_MLxPUNTO_OCHOxUNO_MEDIO_CDCA.getInt()).uniqueResult();
//                    adicional = adicional.add(cantidad.multiply(tbServicio.getPrecio()));
                    } else if (new Double("2.0").equals(tbResultadoDetalle.getTipoTerrenoSemirocosoAltura().doubleValue())) {
                        tbServicio = (TbServicio) s.getNamedQuery("TbServicio.findByNumServicio").setInteger("numServicio", Parametro.SERVICIO_ExcavacionTerrenoSemirocoso_MLxPUNTO_OCHOxDOS_CDCA.getInt()).uniqueResult();
                        adicional = adicional + (cantidad * (tbServicio.getPrecio().doubleValue()));
//                    tbServicio = (TbServicio) s.getNamedQuery("TbServicio.findByNumServicio").setInteger("numServicio", Parametro.SERVICIO_RellenoCompactacion_MLxPUNTO_OCHOxDOS_CDCA.getInt()).uniqueResult();
//                    adicional = adicional.add(cantidad.multiply(tbServicio.getPrecio()));
                    } else if (new Double("2.5").equals(tbResultadoDetalle.getTipoTerrenoSemirocosoAltura().doubleValue())) {
                        tbServicio = (TbServicio) s.getNamedQuery("TbServicio.findByNumServicio").setInteger("numServicio", Parametro.SERVICIO_ExcavacionTerrenoSemirocoso_MLxPUNTO_OCHOxDOS_MEDIO_CDCA.getInt()).uniqueResult();
                        adicional = adicional + (cantidad * (tbServicio.getPrecio().doubleValue()));
//                    tbServicio = (TbServicio) s.getNamedQuery("TbServicio.findByNumServicio").setInteger("numServicio", Parametro.SERVICIO_RellenoCompactacion_MLxPUNTO_OCHOxDOS_MEDIO_CDCA.getInt()).uniqueResult();
//                    adicional = adicional.add(cantidad.multiply(tbServicio.getPrecio()));
                    } else {
                        throw new ExceptionAdministrarResultadoAcciones(ExceptionAdministrarResultadoAcciones.ErrorResultadoAcciones.ALTURA_INGRESADA_NO_TIENE_PRESUPUESTO_EN_ADICIONALES_PARA_ACCION_CIERRE_REAPERTURA_DRASTICO_MEDIO_METRO);
                    }
                } else {
                    throw new ExceptionAdministrarResultadoAcciones(ExceptionAdministrarResultadoAcciones.ErrorResultadoAcciones.ANCHO_INGRESADO_NO_TIENE_PRESUPUESTO_EN_ADICIONALES_PARA_ACCION_CIERRE_REAPERTURA_DRASTICO_MEDIO_METRO);
                }
            }

            //Para Terreno Rocoso
            if (tbResultadoDetalle.getTipoTerrenoRocosoLongitud() != null) {
                cantidad = tbResultadoDetalle.getTipoTerrenoRocosoLongitud().doubleValue();
                cantidadM3Movimiento = tbResultadoDetalle.getTipoTerrenoRocosoLongitud().doubleValue() * tbResultadoDetalle.getTipoTerrenoRocosoAncho().doubleValue() * tbResultadoDetalle.getTipoTerrenoRocosoAltura().doubleValue();
                if (new Double("0.6").equals(tbResultadoDetalle.getTipoTerrenoRocosoAncho().doubleValue())) {
                    if (new Double("1.0").equals(tbResultadoDetalle.getTipoTerrenoRocosoAltura().doubleValue())) {
                        tbServicio = (TbServicio) s.getNamedQuery("TbServicio.findByNumServicio").setInteger("numServicio", Parametro.SERVICIO_ExcavacionTerrenoRocoso_MLxPUNTO_SEISxUNO_CDCA.getInt()).uniqueResult();
                        adicional = adicional + (cantidad * (tbServicio.getPrecio().doubleValue()));
//                    tbServicio = (TbServicio) s.getNamedQuery("TbServicio.findByNumServicio").setInteger("numServicio", Parametro.SERVICIO_RellenoCompactacion_MLxPUNTO_SEISxUNO_CDCA.getInt()).uniqueResult();
//                    adicional = adicional.add(cantidad.multiply(tbServicio.getPrecio()));
                    } else if (new Double("1.5").equals(tbResultadoDetalle.getTipoTerrenoRocosoAltura().doubleValue())) {
                        tbServicio = (TbServicio) s.getNamedQuery("TbServicio.findByNumServicio").setInteger("numServicio", Parametro.SERVICIO_ExcavacionTerrenoRocoso_MLxPUNTO_SEISxUNO_MEDIO_CDCA.getInt()).uniqueResult();
                        adicional = adicional + (cantidad * (tbServicio.getPrecio().doubleValue()));
//                    tbServicio = (TbServicio) s.getNamedQuery("TbServicio.findByNumServicio").setInteger("numServicio", Parametro.SERVICIO_RellenoCompactacion_MLxPUNTO_SEISxUNO_MEDIO_CDCA.getInt()).uniqueResult();
//                    adicional = adicional.add(cantidad.multiply(tbServicio.getPrecio()));
                    } else if (new Double("2.0").equals(tbResultadoDetalle.getTipoTerrenoRocosoAltura().doubleValue())) {
                        tbServicio = (TbServicio) s.getNamedQuery("TbServicio.findByNumServicio").setInteger("numServicio", Parametro.SERVICIO_ExcavacionTerrenoRocoso_MLxPUNTO_SEISxDOS_CDCA.getInt()).uniqueResult();
                        adicional = adicional + (cantidad * (tbServicio.getPrecio().doubleValue()));
//                    tbServicio = (TbServicio) s.getNamedQuery("TbServicio.findByNumServicio").setInteger("numServicio", Parametro.SERVICIO_RellenoCompactacion_MLxPUNTO_SEISxDOS_CDCA.getInt()).uniqueResult();
//                    adicional = adicional.add(cantidad.multiply(tbServicio.getPrecio()));
                    } else if (new Double("2.5").equals(tbResultadoDetalle.getTipoTerrenoRocosoAltura().doubleValue())) {
                        tbServicio = (TbServicio) s.getNamedQuery("TbServicio.findByNumServicio").setInteger("numServicio", Parametro.SERVICIO_ExcavacionTerrenoRocoso_MLxPUNTO_SEISxDOS_MEDIO_CDCA.getInt()).uniqueResult();
                        adicional = adicional + (cantidad * (tbServicio.getPrecio().doubleValue()));
//                    tbServicio = (TbServicio) s.getNamedQuery("TbServicio.findByNumServicio").setInteger("numServicio", Parametro.SERVICIO_RellenoCompactacion_MLxPUNTO_SEISxDOS_MEDIO_CDCA.getInt()).uniqueResult();
//                    adicional = adicional.add(cantidad.multiply(tbServicio.getPrecio()));
                    } else {
                        throw new ExceptionAdministrarResultadoAcciones(ExceptionAdministrarResultadoAcciones.ErrorResultadoAcciones.ALTURA_INGRESADA_NO_TIENE_PRESUPUESTO_EN_ADICIONALES_PARA_ACCION_CIERRE_REAPERTURA_DRASTICO_MEDIO_METRO);
                    }

                } else if (new Double("0.8").equals(tbResultadoDetalle.getTipoTerrenoRocosoAncho().doubleValue())) {
                    if (new Double("1.0").equals(tbResultadoDetalle.getTipoTerrenoRocosoAltura().doubleValue())) {
                        tbServicio = (TbServicio) s.getNamedQuery("TbServicio.findByNumServicio").setInteger("numServicio", Parametro.SERVICIO_ExcavacionTerrenoRocoso_MLxPUNTO_OCHOxUNO_CDCA.getInt()).uniqueResult();
                        adicional = adicional + (cantidad * (tbServicio.getPrecio().doubleValue()));
//                    tbServicio = (TbServicio) s.getNamedQuery("TbServicio.findByNumServicio").setInteger("numServicio", Parametro.SERVICIO_RellenoCompactacion_MLxPUNTO_OCHOxUNO_CDCA.getInt()).uniqueResult();
//                    adicional = adicional.add(cantidad.multiply(tbServicio.getPrecio()));
                    } else if (new Double("1.5").equals(tbResultadoDetalle.getTipoTerrenoRocosoAltura().doubleValue())) {
                        tbServicio = (TbServicio) s.getNamedQuery("TbServicio.findByNumServicio").setInteger("numServicio", Parametro.SERVICIO_ExcavacionTerrenoRocoso_MLxPUNTO_OCHOxUNO_MEDIO_CDCA.getInt()).uniqueResult();
                        adicional = adicional + (cantidad * (tbServicio.getPrecio().doubleValue()));
//                    tbServicio = (TbServicio) s.getNamedQuery("TbServicio.findByNumServicio").setInteger("numServicio", Parametro.SERVICIO_RellenoCompactacion_MLxPUNTO_OCHOxUNO_MEDIO_CDCA.getInt()).uniqueResult();
//                    adicional = adicional.add(cantidad.multiply(tbServicio.getPrecio()));
                    } else if (new Double("2.0").equals(tbResultadoDetalle.getTipoTerrenoRocosoAltura().doubleValue())) {
                        tbServicio = (TbServicio) s.getNamedQuery("TbServicio.findByNumServicio").setInteger("numServicio", Parametro.SERVICIO_ExcavacionTerrenoRocoso_MLxPUNTO_OCHOxDOS_CDCA.getInt()).uniqueResult();
                        adicional = adicional + (cantidad * (tbServicio.getPrecio().doubleValue()));
//                    tbServicio = (TbServicio) s.getNamedQuery("TbServicio.findByNumServicio").setInteger("numServicio", Parametro.SERVICIO_RellenoCompactacion_MLxPUNTO_OCHOxDOS_CDCA.getInt()).uniqueResult();
//                    adicional = adicional.add(cantidad.multiply(tbServicio.getPrecio()));
                    } else if (new Double("2.5").equals(tbResultadoDetalle.getTipoTerrenoRocosoAltura().doubleValue())) {
                        tbServicio = (TbServicio) s.getNamedQuery("TbServicio.findByNumServicio").setInteger("numServicio", Parametro.SERVICIO_ExcavacionTerrenoRocoso_MLxPUNTO_OCHOxDOS_MEDIO_CDCA.getInt()).uniqueResult();
                        adicional = adicional + (cantidad * (tbServicio.getPrecio().doubleValue()));
//                    tbServicio = (TbServicio) s.getNamedQuery("TbServicio.findByNumServicio").setInteger("numServicio", Parametro.SERVICIO_RellenoCompactacion_MLxPUNTO_OCHOxDOS_MEDIO_CDCA.getInt()).uniqueResult();
//                    adicional = adicional.add(cantidad.multiply(tbServicio.getPrecio()));
                    } else {
                        throw new ExceptionAdministrarResultadoAcciones(ExceptionAdministrarResultadoAcciones.ErrorResultadoAcciones.ALTURA_INGRESADA_NO_TIENE_PRESUPUESTO_EN_ADICIONALES_PARA_ACCION_CIERRE_REAPERTURA_DRASTICO_MEDIO_METRO);
                    }
                } else {
                    throw new ExceptionAdministrarResultadoAcciones(ExceptionAdministrarResultadoAcciones.ErrorResultadoAcciones.ANCHO_INGRESADO_NO_TIENE_PRESUPUESTO_EN_ADICIONALES_PARA_ACCION_CIERRE_REAPERTURA_DRASTICO_MEDIO_METRO);
                }
            }
            if (tbResultadoDetalle.getEliminacionExcedenteLimpieza() != null) {
                cantidad = tbResultadoDetalle.getEliminacionExcedenteLimpieza().doubleValue();
//                cantidad = tbResultadoDetalle.getEliminacionExcedenteLimpieza().multiply(cantidadM3Movimiento);
                if (tbResultadoDetalle.getEliminacionExcedenteLimpieza().doubleValue() >= 0 && tbResultadoDetalle.getEliminacionExcedenteLimpieza().doubleValue() <= 0.05) {
                    tbServicio = (TbServicio) s.getNamedQuery("TbServicio.findByNumServicio").setInteger("numServicio", Parametro.SERVICIO_EliminacionExcedenteLimpiezaZonaTrabajo_CDCA.getInt()).uniqueResult();
                    adicional = adicional + (cantidad * (tbServicio.getPrecio().doubleValue()));
                } else {
                    throw new ExceptionAdministrarResultadoAcciones(ExceptionAdministrarResultadoAcciones.ErrorResultadoAcciones.MONTO_MAXIMO_ELIMINACION_EXCEDENTE_SUPERADO);
                }
            }
        }
        servicioMontoAdicional.setMontoAdicional(adicional);
        servicioMontoAdicional.setTbServicio(tbServicioPrincipal);
        return servicioMontoAdicional;
    }

}
