/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package controlador.remoting;

import comercial.entity.TbCategoria;
import comercial.entity.TbDistrito;
import comercial.entity.TbMedicionCodigos;
import comercial.entity.TbObjetoTipo;
import comercial.entity.TbProvincia;
import comercial.entity.TbTipoReclamoProblema;
import comercial.entity.TbVia;
import comercial.entity.TbZona;
import comercial.helper.Parametro;
import controlador.ControladorCatastro;
import controlador.ControladorEstadistico;
import controlador.ControladorFacturacion;
import controlador.ControladorFacturacionElectronica;
import controlador.ControladorGisteco;
import controlador.ControladorMAC;
import controlador.ControladorMedicion;
import controlador.ControladorRecaudacion;
import controlador.ControladorSeguridad;
import controlador.ControladorVMA;
import controlmedidores.delegate.GestionDelegate;
import facturacion.delegate.DelegateFacturacion;
import java.net.URLEncoder;
import java.text.ParseException;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.logging.Level;
import mac.delegate.DelegateMAC;
import medicion.delegate.DelegateMedicion;
import net.sf.json.JSONArray;
import net.sf.json.JSONObject;
import net.sf.json.JsonConfig;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;

import pojo.DatosDocumentosAdjuntos;
import pojo.DatosQueja;
import reclamos.delegate.DelegateReclamos;
import servicio.ServicioFiltroListas;
import servicio.ServicioListas;
import net.sf.json.JSONSerializer;
import to.TO_presion_continuidad;
/**
 *
 * @author cmop
 */
@Component("controladorSpringHttpRemoto")
public class ControladorSpringHttpRemoto implements ControladorSpringHttpRemotoInterface {

    ControladorMAC controladorMAC;
    ControladorCatastro controladorCatastro;
    ControladorFacturacion controladorFacturacion;
    ControladorSeguridad controladorSeguridad;
    ControladorMedicion controladorMedicion;
    ControladorRecaudacion controladorRecaudacion;
    ControladorEstadistico controladorEstadistico;
    ControladorFacturacionElectronica controladorFacturacionElectronica;
    ControladorVMA controladorVMA;
    ControladorGisteco controladorGisteco;
    ServicioListas servicioListas;
    ServicioFiltroListas servicioFiltroListas;
   
    public void cargarInstancias() {
        if (controladorMAC == null) {
            controladorMAC = ControladorSOA.getMiControladorMAC();
            if (controladorMAC != null) {
                servicioListas = controladorMAC.getServicioListas();
                servicioFiltroListas = controladorMAC.getServicioFiltroListas();
            }
        }
        if (controladorCatastro == null) {
            controladorCatastro = ControladorSOA.getMiControladorCatastro();
        }
        if (controladorFacturacion == null) {
            controladorFacturacion = ControladorSOA.getMiControladorFacturacion();
        }
        if (controladorMedicion == null) {
            controladorMedicion = ControladorSOA.getMiControladorMedicion();
        }
        if (controladorRecaudacion == null) {
            controladorRecaudacion = ControladorSOA.getMiControladorRecaudacion();
        }
        if (controladorSeguridad == null) {
            controladorSeguridad = ControladorSOA.getMiControlSeguridad();
        }
        if (controladorEstadistico == null) {
            controladorEstadistico = ControladorSOA.getMiControladorEstadistico();
        }
        if (controladorFacturacionElectronica == null) {
            controladorFacturacionElectronica = ControladorSOA.getMiControladorFacturacionElectronica();
        }
        if (controladorGisteco == null) {
            controladorGisteco = ControladorSOA.getMiControladorGisteco();
        }
        if(this.controladorVMA == null) {
            this.controladorVMA = ControladorSOA.getMiControladorVMA();
        }
    }

    @Override
    public String buscarCuentaCorrienteSuministro(String numInscripcion) {
        cargarInstancias();
        HttpServletRequestSisgecoRemoto remoto = new HttpServletRequestSisgecoRemoto();
        remoto.put("numInscripcion", numInscripcion);
        return controladorMAC.buscarCuentaCorrienteSuministro(null, remoto);
    }

    @Override
    public byte[] duplicadoReciboFacturacionByIdCorrRecfac(String numReciboFacturacion) {
        cargarInstancias();
        HttpServletRequestSisgecoRemoto remotoRequest = new HttpServletRequestSisgecoRemoto();
        remotoRequest.put("id_corr_recfac", numReciboFacturacion);
        return controladorFacturacion.duplicadoReciboFacturacionByIdCorrRecfacWS(remotoRequest);
    }

    @Override
    public String obtenerInformacionRecaudacionByIdCtaCteDetalleWS(String idCorrCtaCteDetalle) {
        cargarInstancias();
        HttpServletRequestSisgecoRemoto remoto = new HttpServletRequestSisgecoRemoto();
        remoto.put("correlativoCtaCte", idCorrCtaCteDetalle);
        return controladorMAC.obtenerInformacionRecaudacionByIdCtaCteDetalleWS(null, remoto);
    }

    @Override
    public String listaRecorridoReclamoWS(String numReclamo) {
        cargarInstancias();
        HttpServletRequestSisgecoRemoto remoto = new HttpServletRequestSisgecoRemoto();
        remoto.put("numRec", numReclamo);
        return controladorMAC.listaRecorridoReclamoWS(null, remoto);
    }

    @Override
    public String listaRecorridoProblemaWS(String numProblema) {
        cargarInstancias();
        HttpServletRequestSisgecoRemoto remoto = new HttpServletRequestSisgecoRemoto();
        remoto.put("numProblema", numProblema);
        return controladorMAC.listaRecorridoProblemaWS(null, remoto);
    }

    @Override
    public String buscarDatosProblemaAtencionWS(String numProblema, String idArea) {
        cargarInstancias();
        HttpServletRequestSisgecoRemoto remoto = new HttpServletRequestSisgecoRemoto();
        remoto.put("numProblema", numProblema);
        remoto.put("idArea", idArea);
        return controladorMAC.buscarDatosProblemaAtencionWS(null, remoto);
    }

    @Override
    public String atenderProblemaWS(String numProblema, String fechaTareaRealizada, String idAreaActual, String tareaAreaActual, String idAreaSiguiente, String tareaAreaSiguiente, String idUsuario) {
        cargarInstancias();
        HttpServletRequestSisgecoRemoto remoto = new HttpServletRequestSisgecoRemoto();
        remoto.put("numProblema", numProblema);
        remoto.put("fechaTareaRealizada", fechaTareaRealizada);
        remoto.put("idAreaActual", idAreaActual);
        remoto.put("tareaAreaActual", tareaAreaActual);
        remoto.put("idAreaSiguiente", idAreaSiguiente);
        remoto.put("tareaAreaSiguiente", tareaAreaSiguiente);
        remoto.put("idUsuario", idUsuario);
        return controladorMAC.atenderProblemaWS(null, remoto);
    }

    @Override
    public String listaAreasSISGECO_WS() {
        cargarInstancias();
        JSONArray arrayListaAreasSISGECO = new JSONArray();
        List<TbObjetoTipo> listaAreasSISGECO = servicioListas.getListaTipoAreaSolicitud();
        for (TbObjetoTipo d : listaAreasSISGECO) {
            JSONObject jsono = new JSONObject();
            jsono.put("idArea", d.getTbObjetoTipoPK().getIdObjetoTipo());
            jsono.put("descripcion", d.getDescripcion());
            arrayListaAreasSISGECO.add(jsono);
        }
        return arrayListaAreasSISGECO.toString();
    }

    @Override
    public String listarProvincias() {
        cargarInstancias();
        JSONArray temp = new JSONArray();
        List<TbProvincia> ds = servicioListas.getListadoProvincias();
        for (TbProvincia d : ds) {
            if (d.getIdProvincia() != 0) {
                JSONObject jsono = new JSONObject();
                jsono.put("idProvincia", d.getIdProvincia());
                jsono.put("descripcionProvincia", d.getDescripcionProvincia());
                temp.add(jsono);
            }
        }
        return temp.toString();
    }

    @Override
    public String buscarDistritos(Integer provincia) {
        cargarInstancias();
        String rpta = "";
        try {
            GestionDelegate delegateCM = controladorMAC.getDelegateCM();
            List<TbDistrito> ds = provincia.equals(0) ? servicioListas.getListadoDistritos() : delegateCM.buscarDistritos(provincia);
            JSONArray temp = new JSONArray();
            for (TbDistrito d : ds) {
                if (d.getTbDistritoPK().getIdDistrito() != 0) {
                    JSONObject jsono = new JSONObject();
                    jsono.put("idDistrito", d.getTbDistritoPK().getIdDistrito());
                    jsono.put("descripcionDistrito", d.getDescripcionDistrito());
                    jsono.put("idProvincia", d.getTbDistritoPK().getIdProvincia());
                    temp.add(jsono);
                }
            }
            rpta = temp.toString();
        } catch (Exception ex) {
            ex.printStackTrace();
            rpta = "Distrito no encontrado";
        }
        return rpta;
    }

    @Override
    public String obtenerZonasPorProvinciaDistrito(String idProvincia, String idDistrito) {
        cargarInstancias();
        HttpServletRequestSisgecoRemoto remoto = new HttpServletRequestSisgecoRemoto();
        remoto.put("idProvincia", idProvincia);
        remoto.put("idDistrito", idDistrito);
        remoto.put("todos", "true");
        return controladorCatastro.obtenerZonasPorProvinciaDistrito(remoto);
    }

    @Override
    public String obtenerViasPorProvinciaDistrito(String idProvincia, String idDistrito) {
        cargarInstancias();
        HttpServletRequestSisgecoRemoto remoto = new HttpServletRequestSisgecoRemoto();
        remoto.put("idProvincia", idProvincia);
        remoto.put("idDistrito", idDistrito);
        remoto.put("todos", "true");
        return controladorCatastro.obtenerViasPorProvinciaDistrito(remoto);
    }

    @Override
    public String logeoUsuario_AplicacionDiferenteSISGECO(String idUsuario, String password) {
        cargarInstancias();
        HttpServletRequestSisgecoRemoto remoto = new HttpServletRequestSisgecoRemoto();
        remoto.put("idUsuario", idUsuario);
        remoto.put("password", password);
        return controladorSeguridad.logeoUsuario_AplicacionDiferenteSISGECO(null, remoto);
    }

    @Override
    public String obtenerSectoresComerciales(String idProvincia, String idDistrito) {
        String jsonString = null;
        cargarInstancias();
        HttpServletRequestSisgecoRemoto remoto = new HttpServletRequestSisgecoRemoto();
        remoto.put("idProvincia", idProvincia);
        remoto.put("idDistrito", idDistrito);
        remoto.put("todos", String.valueOf(Boolean.FALSE));
        try {
            jsonString = controladorCatastro.obtenerSectores(null, remoto);
        } catch (Exception e) {
            e.printStackTrace();
        }
        return jsonString;
    }
    
    @Override
    public String obtenerManzanas(String idProvincia, String idDistrito, String idSector) {
        String jsonString = null;
        cargarInstancias();
        HttpServletRequestSisgecoRemoto remoto = new HttpServletRequestSisgecoRemoto();
        remoto.put("id_provincia", idProvincia);
        remoto.put("id_distrito", idDistrito);
        remoto.put("id_sector", idSector);
        remoto.put("todos", String.valueOf(Boolean.FALSE)); 
        try {
            jsonString = controladorCatastro.obtenerManzanas(null, remoto);
        } catch (Exception e) {
            e.printStackTrace();
        }
        return jsonString;
    }

    @Override
    public String obtenerCiclos(String idProvincia, String idDistrito) {
        cargarInstancias();
        HttpServletRequestSisgecoRemoto remoto = new HttpServletRequestSisgecoRemoto();
        remoto.put("idProvincia", idProvincia);
        remoto.put("idDistrito", idDistrito);
        remoto.put("todos", String.valueOf(Boolean.FALSE));
        return controladorCatastro.obtenerCiclos(remoto);
    }

    @Override
    public String buscar_Rutas_Lectura(String anio, String mes, String idProvincia, String idDistrito, String idCiclo, String idSector) {
        cargarInstancias();
        HttpServletRequestSisgecoRemoto remoto = new HttpServletRequestSisgecoRemoto();
        remoto.put("anio", anio);
        remoto.put("mes", mes);
        remoto.put("idProvincia", idProvincia);
        remoto.put("idDistrito", idDistrito);
        remoto.put("idCiclo", idCiclo);
        remoto.put("idSector", idSector);
        return controladorMedicion.buscar_Rutas_Lectura(remoto);
    }

    @Override
    public String buscarPeriodoWS() {
        cargarInstancias();
        HttpServletRequestSisgecoRemoto remoto = new HttpServletRequestSisgecoRemoto();
        return controladorMedicion.buscarPeriodoWS(remoto);
    }

    @Override
    public String obtenerTO_InfoSuministroParaPagoElectronico(String numSuministro, String idTipoRecaudadorElectronico) {
        cargarInstancias();
        HttpServletRequestSisgecoRemoto remoto = new HttpServletRequestSisgecoRemoto();
        remoto.put("numSuministro", numSuministro);
        remoto.put("idTipoRecaudadorElectronico", idTipoRecaudadorElectronico);
        return controladorRecaudacion.obtenerTO_InfoSuministroParaPagoElectronico(null, remoto);
    }

    @Override
    public String obtenerTO_InfoSuministroParaPagoElectronicoVigente(String tokenParaPago) {
        cargarInstancias();
        HttpServletRequestSisgecoRemoto remoto = new HttpServletRequestSisgecoRemoto();
        remoto.put("tokenParaPago", tokenParaPago);
        return controladorRecaudacion.obtenerTO_InfoSuministroParaPagoElectronicoVigente(null, remoto);
    }

    @Override
    public String actualizarFechaFinalizacionSesion(String tokenParaPago, String fechaFinalizacionSesionLong) {
        cargarInstancias();
        HttpServletRequestSisgecoRemoto remoto = new HttpServletRequestSisgecoRemoto();
        remoto.put("tokenParaPago", tokenParaPago);
        remoto.put("fechaFinalizacionSesionLong", fechaFinalizacionSesionLong);
        return controladorRecaudacion.actualizarFechaFinalizacionSesion(null, remoto);
    }

    @Override
    public String envioDataPadronLecturasWS(String anio, String mes, String idProvincia, String idDistrito, String idCiclo, String numRuta) {
        cargarInstancias();
        HttpServletRequestSisgecoRemoto remoto = new HttpServletRequestSisgecoRemoto();
        remoto.put("anio", anio);
        remoto.put("mes", mes);
        remoto.put("idProvincia", idProvincia);
        remoto.put("idDistrito", idDistrito);
        remoto.put("idCiclo", idCiclo);
        remoto.put("numRuta", numRuta);
        return controladorMedicion.envioDataPadronLecturasWS(remoto);
    }
    
    @Override
    public String registroPagoElectronico(String tokenParaPago, String idTipoRecaudadorElectronico) {
        cargarInstancias();
        HttpServletRequestSisgecoRemoto remoto = new HttpServletRequestSisgecoRemoto();
        String tipoPagoElectronicoRecibo = "13";
        remoto.put("tokenParaPago", tokenParaPago);
        remoto.put("idTipoRecaudadorElectronico", idTipoRecaudadorElectronico);
        remoto.put("tipoPagoElectronicoRecibo", tipoPagoElectronicoRecibo);
        return controladorRecaudacion.registroPagoElectronico(null, remoto);
    }
    @Override
    public String registroPagoElectronico(String tokenParaPago, String idTipoRecaudadorElectronico, String tipoPagoElectronicoRecibo) {
        cargarInstancias();
        HttpServletRequestSisgecoRemoto remoto = new HttpServletRequestSisgecoRemoto();
        remoto.put("tokenParaPago", tokenParaPago);
        remoto.put("idTipoRecaudadorElectronico", idTipoRecaudadorElectronico);
        remoto.put("tipoPagoElectronicoRecibo", tipoPagoElectronicoRecibo);
        return controladorRecaudacion.registroPagoElectronico(null, remoto);
    }

    @Override
    public String listaImpedimentosLecturaMedicion() {
        cargarInstancias();
        JSONArray jsona = new JSONArray();
        try {
            DelegateMedicion delegateMedicion = controladorMedicion.getDelegateMedicion();
            List<TbMedicionCodigos> lista = delegateMedicion.buscarImpedimentosLecturaMedicion();
            if (lista != null) {
                for (TbMedicionCodigos tbMedicionCodigos : lista) {
                    JSONObject jsono = new JSONObject();
                    jsono.put("idImpedimento", tbMedicionCodigos.getId());
                    jsono.put("descripcion", tbMedicionCodigos.getDescripcion());
                    jsona.add(jsono);
                }
            }
        } catch (Exception e) {
            return "ERROR: " + e.getMessage();
        }
        return jsona.toString();
    }

    @Override
    public String listaObservacionesLecturaMedicion() {
        cargarInstancias();
        JSONArray jsona = new JSONArray();
        try {
            DelegateMedicion delegateMedicion = controladorMedicion.getDelegateMedicion();
            List<TbMedicionCodigos> lista = delegateMedicion.buscarObservacionesLecturaMedicion();
            if (lista != null) {
                for (TbMedicionCodigos tbMedicionCodigos : lista) {
                    JSONObject jsono = new JSONObject();
                    jsono.put("idObservacion", tbMedicionCodigos.getId());
                    jsono.put("descripcion", tbMedicionCodigos.getDescripcion());
                    jsona.add(jsono);
                }
            }
        } catch (Exception e) {
            return "ERROR: " + e.getMessage();
        }
        return jsona.toString();
    }

    @Override
    public String listaLecturaNormalMedicion() {
        cargarInstancias();
        JSONArray jsona = new JSONArray();
        try {
            DelegateMedicion delegateMedicion = controladorMedicion.getDelegateMedicion();
            List<TbMedicionCodigos> lista = delegateMedicion.buscarTiposLecturaMedicion();
            if (lista != null) {
                for (TbMedicionCodigos tbMedicionCodigos : lista) {
                    int lecturaNormal = Parametro.idTipoLectura_MEDICION_NORMAL.getInt();
                    if (tbMedicionCodigos.getId() == lecturaNormal) {
                        JSONObject jsono = new JSONObject();
                        jsono.put("idLectura", tbMedicionCodigos.getId());
                        jsono.put("descripcion", tbMedicionCodigos.getDescripcion());
                        jsona.add(jsono);
                    }
                }
            }
        } catch (Exception e) {
            return "ERROR: " + e.getMessage();
        }
        return jsona.toString();
    }

    @Override
    public String ingresarLecturaSuministroWS(String numHistoricoLectura, String numInscripcion, String lecturaDiametroMayor, String lecturaDiametroMenor, String fechaLectura, String idImpedimento, String idObservacion, String latitud, String longitud, String dniUsuario, String listaUrls, String idTipoCritica, String lecturaCriticada) {
        cargarInstancias();
        HttpServletRequestSisgecoRemoto remoto = new HttpServletRequestSisgecoRemoto();
        remoto.put("numHistoricoLectura", numHistoricoLectura);
        remoto.put("numInscripcion", numInscripcion);
        remoto.put("lecturaDiametroMayor", lecturaDiametroMayor);
        remoto.put("lecturaDiametroMenor", lecturaDiametroMenor);
        remoto.put("fechaLectura", fechaLectura);
        remoto.put("idImpedimento", idImpedimento);
        remoto.put("idObservacion", idObservacion);
        remoto.put("latitud", latitud);
        remoto.put("longitud", longitud);
        remoto.put("dniUsuario", dniUsuario);
        remoto.put("listaUrls", listaUrls);
        remoto.put("idTipoCritica", idTipoCritica);
        remoto.put("lecturaCriticada", lecturaCriticada);
        return controladorMedicion.ingresarLecturaSuministroWS(remoto);
    }

    @Override
    public String listaTipoCritica() {
        cargarInstancias();
        JSONArray arrayListaTipoCritica = new JSONArray();
        List<TbObjetoTipo> listaTipoCritica = servicioListas.getListaTipoCritica();
        for (TbObjetoTipo d : listaTipoCritica) {
            JSONObject jsono = new JSONObject();
            jsono.put("idCritica", d.getTbObjetoTipoPK().getIdObjetoTipo());
            jsono.put("descripcion", d.getDescripcion());
            arrayListaTipoCritica.add(jsono);
        }
        return arrayListaTipoCritica.toString();
    }
    
    @Override
    public String obtenerTO_InfoSuministroParaPagoElectronicoDNIRecaudador(String numSuministro, String dniRecaudadorElectronico) {
        cargarInstancias();
        HttpServletRequestSisgecoRemoto remoto = new HttpServletRequestSisgecoRemoto();
        remoto.put("numSuministro", numSuministro);
        remoto.put("dniRecaudadorElectronico", dniRecaudadorElectronico);
        return controladorRecaudacion.obtenerTO_InfoSuministroParaPagoElectronicoDNIRecaudador(null, remoto);
    }
    
    @Override
    public String registroPagoCajeroElectronicoSinSession(String numSuministro, String montoDeuda, String dniRecaudadorElectronico, String tipoPagoElectronicoRecibo, String idTransaccion) {
        cargarInstancias();
        HttpServletRequestSisgecoRemoto remoto = new HttpServletRequestSisgecoRemoto();
        remoto.put("numSuministro", numSuministro);
        remoto.put("montoDeuda", montoDeuda);
        remoto.put("dniRecaudadorElectronico", dniRecaudadorElectronico);
        remoto.put("tipoPagoElectronicoRecibo", tipoPagoElectronicoRecibo);
        remoto.put("idTransaccion", idTransaccion);
        return controladorRecaudacion.registroPagoCajeroElectronicoSinSession(null, remoto);
    }
    
    @Override
    public String anularPagoTicketRecaudacion(String nroTicket, String idUsuarioAnulacion, String motivoAnulacion) {
        cargarInstancias();
        HttpServletRequestSisgecoRemoto remoto = new HttpServletRequestSisgecoRemoto();
        remoto.put("nroTicket", nroTicket);
        remoto.put("idUsuarioAnulacion", idUsuarioAnulacion);
        remoto.put("motivoAnulacion", motivoAnulacion);
        return controladorRecaudacion.anularPagoTicketRecaudacion(null, remoto);
    }
    
    @Override
    public String buscarSuministroParaConsulta(String numInscripcion) {
        cargarInstancias();
        HttpServletRequestSisgecoRemoto remoto = new HttpServletRequestSisgecoRemoto();
        remoto.put("numInscripcion", numInscripcion);
        return controladorFacturacion.buscarSuministroParaConsulta(null, remoto);
    }
    
    @Override
    public String calcularImporteSimuladoAPartirDeConsumo(String numInscripcion, String consumo) {
        cargarInstancias();
        HttpServletRequestSisgecoRemoto remoto = new HttpServletRequestSisgecoRemoto();
        String tipoBusqueda ="1";
        remoto.put("tipo_busq", tipoBusqueda);
        remoto.put("consumoAgua", consumo);
        remoto.put("numInscripcion", numInscripcion);
        return controladorFacturacion.calcularImporteSimuladoAPartirDeConsumo(null, remoto);
    }
    
    @Override
    public String generarFacturacionSuministroEspecifico(String numInscripcion, String anio, String mes, String usuarioGeneracion) {
        cargarInstancias();
        HttpServletRequestSisgecoRemoto remoto = new HttpServletRequestSisgecoRemoto();
        remoto.put("anio", anio);
        remoto.put("mes", mes);
        remoto.put("numInscripcion", numInscripcion);
        remoto.put("usuarioGeneracion", usuarioGeneracion);
        return controladorFacturacion.generarFacturacionSuministroEspecifico(null, remoto);
    }
    
    @Override
    public String bajarRecibosFacturacionPeriodoSuministroParaImpresionEspecial(String numInscripcion, String anio, String mes) {
        cargarInstancias();
        HttpServletRequestSisgecoRemoto remoto = new HttpServletRequestSisgecoRemoto();
        remoto.put("anio", anio);
        remoto.put("mes", mes);
        remoto.put("numInscripcion", numInscripcion);
        return controladorFacturacion.bajarRecibosFacturacionPeriodoSuministroParaImpresionEspecial(null, remoto);
    }
    
    @Override
    public String actualizarFechaFinalizacionSesionNeoVISA(String tokenParaPago, String tokenSeguridadVISA, String tokenSessionVISA, String fechaFinalizacionSesionLong) {
        cargarInstancias();
        HttpServletRequestSisgecoRemoto remoto = new HttpServletRequestSisgecoRemoto();
        remoto.put("tokenParaPago", tokenParaPago);
        remoto.put("tokenSeguridadVISA", tokenSeguridadVISA);
        remoto.put("tokenSessionVISA", tokenSessionVISA);
        remoto.put("fechaFinalizacionSesionLong", fechaFinalizacionSesionLong);
        return controladorRecaudacion.actualizarFechaFinalizacionSesionNeoVISA(null, remoto);
    }
    
    @Override
    public String buscarInfoValeDespacho(String numCorrVale, String dniUsuarioDespachador) {
        cargarInstancias();
        HttpServletRequestSisgecoRemoto remoto = new HttpServletRequestSisgecoRemoto();
        remoto.put("numCorrVale", numCorrVale);
        remoto.put("dniUsuarioDespachador", dniUsuarioDespachador);
        return controladorMAC.buscarInfoValeDespacho(null, remoto);
    }
    
    @Override
    public String despacharValeAgua(String numCorrVale, String codigoMedidor, String fechaDespacho, String volumenInicial, String volumenFinal, String horaInicial, String horaFinal, String observaciones, String nombreConductor_Mac, String dniConductor_Mac, String dniUsuarioDespachador) {
        cargarInstancias();
        HttpServletRequestSisgecoRemoto remoto = new HttpServletRequestSisgecoRemoto();
        remoto.put("numCorrVale", numCorrVale);
        remoto.put("codigoMedidor", codigoMedidor);
        remoto.put("fechaDespacho", fechaDespacho);
        remoto.put("volumenInicial", volumenInicial);
        remoto.put("volumenFinal", volumenFinal);
        remoto.put("horaInicial", horaInicial);
        remoto.put("horaFinal", horaFinal);
        remoto.put("observaciones", observaciones);
        remoto.put("nombreConductor_Mac", nombreConductor_Mac);
        remoto.put("dniConductor_Mac", dniConductor_Mac);
        remoto.put("dniUsuarioDespachador", dniUsuarioDespachador);
        remoto.put("flagRegistroExterno", "true");
        return controladorMAC.despacharValeAgua(null, remoto);
    }
    
    @Override
    public String obtenerPozosAguaNoLiquidadosPorDespachador(String dniDespachador, String idProvincia, String idDistrito, String fechaDespacho) {
        cargarInstancias();
        HttpServletRequestSisgecoRemoto remoto = new HttpServletRequestSisgecoRemoto();
        remoto.put("dniDespachador", dniDespachador);
        remoto.put("idProvincia", idProvincia);
        remoto.put("idDistrito", idDistrito);
        remoto.put("fechaDespacho", fechaDespacho);
        return controladorMAC.obtenerPozosAguaNoLiquidadosPorDespachador(null, remoto);
    }
    
    @Override
    public String buscarDatosPozoADespachar(String idCorrPozo) {
        cargarInstancias();
        HttpServletRequestSisgecoRemoto remoto = new HttpServletRequestSisgecoRemoto();
        remoto.put("idCorrPozo", idCorrPozo);
        return controladorMAC.buscarDatosPozoADespachar(null, remoto);
    }
    
    @Override
    public String liquidarDespachosDeAguaWS(String idCorrPozo, String descPozo, String dniDespachador, String nombreDespachador, String lecturaInicial, String lecturaFinal) {
        cargarInstancias();
        HttpServletRequestSisgecoRemoto remoto = new HttpServletRequestSisgecoRemoto();
        remoto.put("idCorrPozo", idCorrPozo);
        remoto.put("descPozo", descPozo);
        remoto.put("dniDespachador", dniDespachador);
        remoto.put("nombreDespachador", nombreDespachador);
        remoto.put("lecturaInicial", lecturaInicial);
        remoto.put("lecturaFinal", lecturaFinal);
        return controladorMAC.liquidarDespachosDeAguaWS(null, remoto);
    }
    
    @Override
    public String obtenerTO_Informacion_Suministro(String numSuministro) {
        cargarInstancias();
        HttpServletRequestSisgecoRemoto remoto = new HttpServletRequestSisgecoRemoto();
        remoto.put("numSuministro", numSuministro);
        return this.controladorFacturacion.obtenerTO_Informacion_Suministro(null, remoto);
    }
    
    @Override
    public String obtenerTableLecturasTelemetriaSuministro(String numSuministro, String fecha_inicio, String fecha_final, String variable, String unidad_medida) {
        cargarInstancias();
        HttpServletRequestSisgecoRemoto remoto = new HttpServletRequestSisgecoRemoto();
        remoto.put("numSuministro", numSuministro);
        remoto.put("fecha_inicio", fecha_inicio);
        remoto.put("fecha_final", fecha_final);
        remoto.put("variable", variable);
        remoto.put("unidad_medida", unidad_medida);
        return this.controladorFacturacion.obtenerTableLecturasTelemetriaSuministro(null, remoto);
    }
    
    @Override
    public String consultarCobranzaActual() {
        cargarInstancias();
        HttpServletRequestSisgecoRemoto remoto = new HttpServletRequestSisgecoRemoto();
        return controladorEstadistico.consultarCobranzaActual(null, remoto);
    }
    
    @Override
    public String buscarTicketPagoParaAutorizarAnulacion(String idCorrTicket) {
        cargarInstancias();
        HttpServletRequestSisgecoRemoto remoto = new HttpServletRequestSisgecoRemoto();
        remoto.put("idCorrTicket", idCorrTicket);
        return controladorRecaudacion.buscarTicketPagoParaAutorizarAnulacion(null, remoto);
    }
    
    @Override
    public String autorizarAnulacionPagoTicketRecaudacion(String idCorrTicket, String observacion, String dniUsuarioGeneraAutorizacion) {
        cargarInstancias();
        HttpServletRequestSisgecoRemoto remoto = new HttpServletRequestSisgecoRemoto();
        remoto.put("idCorrTicket", idCorrTicket);
        remoto.put("observacion", observacion);
        remoto.put("dniUsuarioGeneraAutorizacion", dniUsuarioGeneraAutorizacion);
        return controladorRecaudacion.autorizarAnulacionPagoTicketRecaudacion(null, remoto);
    }
    
    @Override
    public String obtenerTO_IngresosDiariosMetasPorZonales(String anio, String mes) {
        cargarInstancias();
        HttpServletRequestSisgecoRemoto remoto = new HttpServletRequestSisgecoRemoto();
        remoto.put("anio", anio);
        remoto.put("mes", mes);
        return this.controladorEstadistico.obtenerTO_IngresosDiariosMetasPorZonales(null, remoto);
    }
    
    @Override
    public String obtenerTO_Informacion_Suministro_x_Medidor(String idMedidor) {
        cargarInstancias();
        HttpServletRequestSisgecoRemoto remoto = new HttpServletRequestSisgecoRemoto();
        remoto.put("idMedidor", idMedidor);
        return this.controladorFacturacion.obtenerTO_Informacion_Suministro_x_Medidor(null, remoto);
    }
    
    @Override
    public String anularPagoTicketRecaudacionByIdTransaccion(String idTransaccion, String idUsuarioAnulacion, String motivoAnulacion) {
        cargarInstancias();
        HttpServletRequestSisgecoRemoto remoto = new HttpServletRequestSisgecoRemoto();
        remoto.put("idTransaccion", idTransaccion);
        remoto.put("idUsuarioAnulacion", idUsuarioAnulacion);
        remoto.put("motivoAnulacion", motivoAnulacion);
        return controladorRecaudacion.anularPagoTicketRecaudacionByIdTransaccion(null, remoto);
    }
    
    @Override
    public String buscarTitularSuministro(String suministro) {
        cargarInstancias();
        HttpServletRequestSisgecoRemoto remoto = new HttpServletRequestSisgecoRemoto();
        remoto.put("numInscripcion", suministro);
        return controladorMAC.buscarTitularSuministro(null, remoto);
    } 
    
    @Override
    public String registroUsuario(String numInscripcion,String nombres,String dni,String condicion,String descripcionCondicion,String telefono,String celular,String email){
        cargarInstancias();
        HttpServletRequestSisgecoRemoto remoto = new HttpServletRequestSisgecoRemoto();
        remoto.put("numInscripcion", numInscripcion);
        remoto.put("nombreCliente", nombres);
        remoto.put("dni", dni);
        remoto.put("condicion", condicion);
        remoto.put("descripcionCondicion", descripcionCondicion);
        remoto.put("telefono", telefono);
        remoto.put("celular", celular);
        remoto.put("email", email);
        return controladorMAC.registrarUsuario(null, remoto);
    }
    
    @Override
    public String registrarPedidoAfiliadoPagoProgramado(String idTipoDocumento, String idDocumento, String nombre, String apellidoPaterno, String apellidoMaterno, String celular, String email, String numInscripcion, String diaPago, String montoMaximo){
        cargarInstancias();
        HttpServletRequestSisgecoRemoto remoto = new HttpServletRequestSisgecoRemoto();
        remoto.put("idTipoDocumento", idTipoDocumento);
        remoto.put("idDocumento", idDocumento);
        remoto.put("nombre", nombre);
        remoto.put("apellidoPaterno", apellidoPaterno);
        remoto.put("apellidoMaterno", apellidoMaterno);
        remoto.put("celular", celular);
        remoto.put("email", email);
        remoto.put("numInscripcion", numInscripcion);
        remoto.put("diaPago", diaPago);
        remoto.put("montoMaximo", montoMaximo);
        return controladorFacturacion.registrarPedidoAfiliadoPagoProgramado(null, remoto);
    }
    
    @Override
    public String registrarAfiliadoPagoProgramado(String idPedido, String token, String numTarjeta, String mesVencimiento, String anioVencimiento){
        cargarInstancias();
        HttpServletRequestSisgecoRemoto remoto = new HttpServletRequestSisgecoRemoto();
        remoto.put("idPedido", idPedido);
        remoto.put("token", token);
        remoto.put("numTarjeta", numTarjeta);
        remoto.put("mesVencimiento", mesVencimiento);
        remoto.put("anioVencimiento", anioVencimiento);
        return controladorFacturacion.registrarAfiliadoPagoProgramado(null, remoto);
    }
    
    @Override
    public String envioDocumentoElectronicoNubeFact(String idComprobanteGenerado) {
        cargarInstancias();
        HttpServletRequestSisgecoRemoto remoto = new HttpServletRequestSisgecoRemoto();
        remoto.put("idComprobanteGenerado", idComprobanteGenerado);
        return controladorFacturacionElectronica.envioDocumentoElectronicoNubeFact(null, remoto);
    }
    
    @Override
    public String obtenerTO_InfoDeudaTotalSuministro(String numSuministro) {
        cargarInstancias();
        HttpServletRequestSisgecoRemoto remoto = new HttpServletRequestSisgecoRemoto();
        remoto.put("numSuministro", numSuministro);
        return controladorRecaudacion.obtenerTO_InfoDeudaTotalSuministro(null, remoto);
    }
    
    @Override
    public String obtenerInformacionSuministroParaPagoElectronico_Especial(String numSuministro, String idTipoRecaudadorElectronico) {
        cargarInstancias();
        HttpServletRequestSisgecoRemoto remoto = new HttpServletRequestSisgecoRemoto();
        remoto.put("numSuministro", numSuministro);
        remoto.put("idTipoRecaudadorElectronico", idTipoRecaudadorElectronico);
        return controladorRecaudacion.obtenerInformacionSuministroParaPagoElectronico_Especial(null, remoto);
    }
    
    @Override
    public String actualizarFechaFinalizacionSesion_PagoEspecial(String tokenParaPago, String fechaFinalizacionSesionLong, String recibos, String montoTotalAPagar) {
        cargarInstancias();
        HttpServletRequestSisgecoRemoto remoto = new HttpServletRequestSisgecoRemoto();
        remoto.put("tokenParaPago", tokenParaPago);
        remoto.put("fechaFinalizacionSesionLong", fechaFinalizacionSesionLong);
        remoto.put("recibos", recibos);
        remoto.put("montoTotalAPagar", montoTotalAPagar);
        return controladorRecaudacion.actualizarFechaFinalizacionSesion_PagoEspecial(null, remoto);
    }
    
    @Override
    public String registroPagoElectronico_Especial(String tokenParaPago, String idTipoRecaudadorElectronico, String tipoPagoElectronicoRecibo) {
        cargarInstancias();
        HttpServletRequestSisgecoRemoto remoto = new HttpServletRequestSisgecoRemoto();
        remoto.put("tokenParaPago", tokenParaPago);
        remoto.put("idTipoRecaudadorElectronico", idTipoRecaudadorElectronico);
        remoto.put("tipoPagoElectronicoRecibo", tipoPagoElectronicoRecibo);
        return controladorRecaudacion.registroPagoElectronico_Especial(null, remoto);
    }
    
    @Override
    public String verificarReciboFacturacionBySuministroPeriodoWS(String numSuministro, String idPeriodoAnio, String idPeriodoMes) {
        cargarInstancias();
        HttpServletRequestSisgecoRemoto remotoRequest = new HttpServletRequestSisgecoRemoto();
        remotoRequest.put("numSuministro", numSuministro);
        remotoRequest.put("idPeriodoAnio", idPeriodoAnio);
        remotoRequest.put("idPeriodoMes", idPeriodoMes);
        return controladorFacturacion.verificarReciboFacturacionBySuministroPeriodoWS(remotoRequest);
    }
    
    @Override
    public byte[] duplicadoReciboFacturacionBySuministroPeriodo(String numSuministro, String idPeriodoAnio, String idPeriodoMes) {
        cargarInstancias();
        HttpServletRequestSisgecoRemoto remotoRequest = new HttpServletRequestSisgecoRemoto();
        remotoRequest.put("numSuministro", numSuministro);
        remotoRequest.put("idPeriodoAnio", idPeriodoAnio);
        remotoRequest.put("idPeriodoMes", idPeriodoMes);
        return controladorFacturacion.duplicadoReciboFacturacionBySuministroPeriodoWS(remotoRequest);
    }
    
    @Override
    public String evaluarRefinanciamientoConvenioDecretoUrgencia(String numInscripcion, String titularSuministro, String numeroRUC) {
        cargarInstancias();
        HttpServletRequestSisgecoRemoto remoto = new HttpServletRequestSisgecoRemoto();
        remoto.put("numInscripcion", numInscripcion);
        remoto.put("titularSuministro", titularSuministro);
        remoto.put("numeroRUC", numeroRUC);
      //  return controladorMAC.evaluarRefinanciamientoConvenioDecretoUrgencia(remoto);
        return null;
    }
    
    @Override
    public String listaTipoSolicitanteConvenio() {
        cargarInstancias();
        JSONArray arrayListaTipSolicitanteConvenio = new JSONArray();
        Parametro param = Parametro.IdTipoSolicitanteConvenio_INQUILINO;
        List<TbObjetoTipo> listaTipoSolicitanteConvenio = servicioListas.getListaTipoSolicitanteConvenio();
        for (TbObjetoTipo d : listaTipoSolicitanteConvenio) {
            String idTipoSolicitante = d.getTbObjetoTipoPK().getIdObjetoTipo();
            if(!param.getVal().equals(idTipoSolicitante)){
                JSONObject jsono = new JSONObject();
                jsono.put("idTipoSolicitante", idTipoSolicitante);
                jsono.put("descripcionSolicitante", d.getDescripcion());
                arrayListaTipSolicitanteConvenio.add(jsono);
            }
        }
        return arrayListaTipSolicitanteConvenio.toString();
    }
    
    @Override
    public String listaTipoFiliacion() {
        cargarInstancias();
        JSONArray arrayListaTipoFiliacion = new JSONArray();
        List<TbObjetoTipo> listaTipoFiliacion = servicioListas.getListaTipoFiliacion();
        for (TbObjetoTipo d : listaTipoFiliacion) {
            String idTipoFiliacion = d.getTbObjetoTipoPK().getIdObjetoTipo();
            JSONObject jsono = new JSONObject();
            jsono.put("idTipoFiliacion", idTipoFiliacion);
            jsono.put("descripcionTipoFiliacion", d.getDescripcion());
            arrayListaTipoFiliacion.add(jsono);
        }
        return arrayListaTipoFiliacion.toString();
    }
    
    @Override
    public String listaTipoDocumento() {
        cargarInstancias();
        JSONArray arrayListaTipoDocumento = new JSONArray();
        Parametro param = Parametro.IdTipoDocumentoT_CORRE_PRO_DIS;
        List<TbObjetoTipo> listaTipoDocumento = servicioListas.getListaTipoDocumento();
        for (TbObjetoTipo d : listaTipoDocumento) {
            String idTipoDocumento = d.getTbObjetoTipoPK().getIdObjetoTipo();
            if(!param.getVal().equals(idTipoDocumento)){
                JSONObject jsono = new JSONObject();
                jsono.put("idTipoDocumento", idTipoDocumento);
                jsono.put("descripcionDocumento", d.getDescripcion());
                arrayListaTipoDocumento.add(jsono);
            }
        }
        return arrayListaTipoDocumento.toString();
    }    
    
    @Override
    public String registrarSolicitudYConvenioPorDecretoUrgencia(String numInscripcion, String idTipoSolicitanteConvenio, String datosSolicitante, String datosCuotasConvenio, String recibos, String notas) {
        cargarInstancias();
        HttpServletRequestSisgecoRemoto remoto = new HttpServletRequestSisgecoRemoto();
        remoto.put("numInscripcion", numInscripcion);
        remoto.put("idTipoSolicitanteConvenio", idTipoSolicitanteConvenio);
        remoto.put("datosSolicitante", datosSolicitante);
        remoto.put("datosCuotasConvenio", datosCuotasConvenio);
        remoto.put("recibos", recibos);
        remoto.put("notas", notas);
        return controladorMAC.registrarSolicitudYConvenioPorDecretoUrgencia(remoto);
    }
    
    @Override
    public byte[] generarRepMacConvenioPorDecretoUrgencia(String idCorrConvenio) {
        cargarInstancias();
        HttpServletRequestSisgecoRemoto remotoRequest = new HttpServletRequestSisgecoRemoto();
        remotoRequest.put("idCorrConvenio", idCorrConvenio);
        return controladorMAC.generarRepMacConvenioPorDecretoUrgencia(remotoRequest);
    }
    
    @Override
    public String listaTipoComprobantePagarWEB() {
        cargarInstancias();
        JSONArray arrayListaTipoFiliacion = new JSONArray();
        List<TbObjetoTipo> listaTipoFiliacion = servicioListas.getListaTipoComprobantePagarWEB();
        for (TbObjetoTipo d : listaTipoFiliacion) {
            String idTipoComprobante = d.getTbObjetoTipoPK().getIdObjetoTipo();
            JSONObject jsono = new JSONObject();
            jsono.put("idTipoComprobante", idTipoComprobante);
            jsono.put("descripcionTipoComprobante", d.getDescripcion());
            arrayListaTipoFiliacion.add(jsono);
        }
        return arrayListaTipoFiliacion.toString();
    }
    
    @Override
    public String consultarComprobanteAPagar_WS(String numComprobante, String idTipoRecaudadorElectronico, String tipoComprobante) {
        cargarInstancias();
        HttpServletRequestSisgecoRemoto remoto = new HttpServletRequestSisgecoRemoto();
        remoto.put("numComprobante", numComprobante);
        remoto.put("idTipoRecaudadorElectronico", idTipoRecaudadorElectronico);
        remoto.put("tipoComprobante", tipoComprobante);
        return controladorRecaudacion.consultarComprobanteAPagar_WS(remoto);
    }
    
    @Override
    public String registrarPagoOtrosComprobantes_WS(String tokenParaPago, String idTipoRecaudadorElectronico, String tipoPagoElectronicoRecibo) {
        cargarInstancias();
        HttpServletRequestSisgecoRemoto remoto = new HttpServletRequestSisgecoRemoto();
        remoto.put("tokenParaPago", tokenParaPago);
        remoto.put("idTipoRecaudadorElectronico", idTipoRecaudadorElectronico);
        remoto.put("tipoPagoElectronicoRecibo", tipoPagoElectronicoRecibo);
        return controladorRecaudacion.registrarPagoOtrosComprobantes_WS(remoto);
    }
    
    @Override
    public String registrarSolicitudAfiliacionReciboDigital(String datosSolicitanteReciboDigital) {
        cargarInstancias();
        HttpServletRequestSisgecoRemoto remoto = new HttpServletRequestSisgecoRemoto();
        remoto.put("datosSolicitanteReciboDigital", datosSolicitanteReciboDigital);
        return controladorFacturacion.registrarSolicitudAfiliacionReciboDigital(remoto);
    }
    
    @Override
    public String afiliarClienteAReciboDigital(String tokenParaAfiliacion) {
        cargarInstancias();
        HttpServletRequestSisgecoRemoto remoto = new HttpServletRequestSisgecoRemoto();
        remoto.put("tokenParaAfiliacion", tokenParaAfiliacion);
        return controladorFacturacion.afiliarClienteAReciboDigital(remoto);
    }
    
    @Override
    public String buscarTbSuministroReciboDigitalParaDesafiliar(String numInscripcion) {
        cargarInstancias();
        HttpServletRequestSisgecoRemoto remoto = new HttpServletRequestSisgecoRemoto();
        remoto.put("numInscripcion", numInscripcion);
        return controladorFacturacion.buscarTbSuministroReciboDigitalParaDesafiliar(remoto);
    }
    
    @Override
    public String desafiliarClienteAReciboDigital(String tokenParaDesafiliacion) {
        cargarInstancias();
        HttpServletRequestSisgecoRemoto remoto = new HttpServletRequestSisgecoRemoto();
        remoto.put("tokenParaDesafiliacion", tokenParaDesafiliacion);
        return controladorFacturacion.desafiliarClienteAReciboDigital(remoto);
    }
    
    @Override
    public String validarSuministroParaSolicitudConvenio(String numInscripcion, String titularSuministro, String numeroRUC) {
        cargarInstancias();
        HttpServletRequestSisgecoRemoto remoto = new HttpServletRequestSisgecoRemoto();
        remoto.put("numInscripcion", numInscripcion);
        remoto.put("titularSuministro", titularSuministro);
        remoto.put("numeroRUC", numeroRUC);
        return controladorMAC.validarSuministroParaSolicitudConvenio(remoto);
    }
    
    
    @Override
    public String registrarSolicitudConvenio(String idTipoSolicitanteConvenioT, String datosComplementariosSolicitanteRepresentante, String datosSolictudConvenio, String recibos, String listaDocumentosAdjuntos) {
        cargarInstancias();        
        HttpServletRequestSisgecoRemoto remoto = new HttpServletRequestSisgecoRemoto();
        remoto.put("idTipoSolicitanteConvenioT", idTipoSolicitanteConvenioT);
        remoto.put("datosComplementariosSolicitanteRepresentante", datosComplementariosSolicitanteRepresentante);
        remoto.put("datosSolictudConvenio", datosSolictudConvenio);
        remoto.put("recibos", recibos);
        remoto.put("listaDocumentosAdjuntos", listaDocumentosAdjuntos);
        return controladorMAC.registrarSolicitudConvenio(remoto);
    }

    @Override
    public byte[] generarReporteSolicitudConvenio(String numSolicitud, String idProvincia) {
        cargarInstancias();
        HttpServletRequestSisgecoRemoto remotoRequest = new HttpServletRequestSisgecoRemoto();
        remotoRequest.put("numSolicitud", numSolicitud);
        remotoRequest.put("idProvincia", idProvincia);
        return controladorMAC.generarReporteSolicitudServicioActividadNoColateral(remotoRequest);
    }
    
    @Override
    public String confirmarSolicitudConvenio(String tokenConfirmacion) {                
        cargarInstancias();
        HttpServletRequestSisgecoRemoto remoto = new HttpServletRequestSisgecoRemoto();
        remoto.put("tokenConfirmacion", tokenConfirmacion);
        return controladorMAC.confirmarSolicitudConvenio(remoto);
    }
    
    private static Logger verlog = LoggerFactory.getLogger(ControladorSpringHttpRemoto.class);
    
    @Override
    public String buscarSuministroProblema(String numInscripcion) {
        cargarInstancias();
        HttpServletRequestSisgecoRemoto remoto = new HttpServletRequestSisgecoRemoto();
        remoto.put("numInscripcion", numInscripcion);
        return controladorMAC.buscarSuministroProblema(null, remoto);
    }
    
    @Override
    public String buscarTipologiaPorAlcanceProblema(String numAlcance) {
        cargarInstancias();
        HttpServletRequestSisgecoRemoto remoto = new HttpServletRequestSisgecoRemoto();
        remoto.put("idTipo", numAlcance);
        return controladorMAC.buscarTipoReclamoProblemas(null, remoto);
    }
    
    @Override
    public String registroProblema(String idAlcanceProblema,String idTipologiaProblema,String idTipoSolicitanteProblema, String numInscripcion, String nombreTitular, String direccionSuministro, String nombreSolicitante,
            String apellidoPaterno,String apellidoMaterno,String idTipoDocumento, String dniSolicitante, String celular, String email,String idProvinciaProblema,String idDistritoProblema,String idZonaProblema,String descZonaProblema,
            String idViaProblema,String descViaProblema, String descManzanaMunicipalProblema,String numeroMunicipalProblema,String loteProblema,String direccionProblema,String descripcionProblema,String referenciaProblema,String referencia2,String solicitudNoAtendida,String listaDocumentosAdjuntos){
    
      HttpServletRequestSisgecoRemoto remoto = new HttpServletRequestSisgecoRemoto();        
        remoto.put("numSuministro", numInscripcion);
        remoto.put("modAtencion","3");
        remoto.put("prioridadAtencion","3");
        remoto.put("apePaterno",apellidoPaterno);
        remoto.put("apeMaterno",apellidoMaterno);
        remoto.put("nombres",nombreSolicitante);
        remoto.put("razSocial","");
        remoto.put("calle",descViaProblema);
        remoto.put("barrio",descZonaProblema);
        remoto.put("numero",numeroMunicipalProblema);
        remoto.put("manzana",descManzanaMunicipalProblema);
        remoto.put("lote",loteProblema);  
        remoto.put("idDistrito",idDistritoProblema);
        remoto.put("idProvincia",idProvinciaProblema);
        remoto.put("numZona",idZonaProblema);
        remoto.put("numVia",idViaProblema);
        remoto.put("direccionCompleta",direccionProblema==""?direccionSuministro:direccionProblema);
        remoto.put("telefono",celular);
        remoto.put("email",email);
        remoto.put("idProblema", idTipologiaProblema);
        remoto.put("referenciaProblema",referenciaProblema);
        remoto.put("referencia02",referencia2); 
        remoto.put("desProblema","");
        remoto.put("breveDescripcionProblema",descripcionProblema);
        remoto.put("idTipoConocimientoProblema","");
        remoto.put("tipoConocimientoProblemaOtro","");
        remoto.put("numDocumento",dniSolicitante);
        remoto.put("idTipoDocumentoT",idTipoDocumento);
        remoto.put("idTipoSolicitanteProblemaT",idTipoSolicitanteProblema);
        remoto.put("listaDocumentosAdjuntos", listaDocumentosAdjuntos);
        remoto.put("solicitudNoAtendida", solicitudNoAtendida);
        return controladorMAC.registrarProblemaWeb(remoto);   
    }
    
    
    @Override
    public String listaManzanasSISGECO_WS() {
        cargarInstancias();
        JSONArray arrayListaAreasSISGECO = new JSONArray();
        List<TbObjetoTipo> listaAreasSISGECO = servicioListas.getListaManzanaMunicipal();
        for (TbObjetoTipo d : listaAreasSISGECO) {
            JSONObject jsono = new JSONObject();
            jsono.put("idObjetoTipo", d.getTbObjetoTipoPK().getIdObjetoTipo());
            jsono.put("descripcion", d.getDescripcion());
            arrayListaAreasSISGECO.add(jsono);
        }
        return arrayListaAreasSISGECO.toString();
    }
    
    @Override
    public String listaTipologiasProblemasSISGECO_WS() {
         cargarInstancias();
         JSONArray arrayListaProblemasSISGECO = new JSONArray();
        try {
            DelegateReclamos delegateReclamos=controladorMAC.getDelegateReclamos();
            List<TbTipoReclamoProblema> listaProblemasSISGECO = delegateReclamos.getListaProblema();
            for (TbTipoReclamoProblema d : listaProblemasSISGECO) {
                JSONObject jsono = new JSONObject();
                jsono.put("id", d.getIdCorrTipoReclamoProblema());
                jsono.put("descripcion", d.getDescripcion());
                jsono.put("flagRequiereNumInscripcion", d.isFlagRequiereNumInscripcion());
                arrayListaProblemasSISGECO.add(jsono);
            }
        } catch (Exception ex) {
            java.util.logging.Logger.getLogger(ControladorSpringHttpRemoto.class.getName()).log(Level.SEVERE, null, ex);
        }
         return arrayListaProblemasSISGECO.toString();
    }
    
    @Override
    public String listaTipologiasProblemasGeneralesSISGECO_WS() {
         cargarInstancias();
         JSONArray arrayListaProblemasSISGECO = new JSONArray();
        try {
            DelegateReclamos delegateReclamos=controladorMAC.getDelegateReclamos();
            List<TbTipoReclamoProblema> listaProblemasSISGECO = delegateReclamos.getListaProblemasGenerales();
            for (TbTipoReclamoProblema d : listaProblemasSISGECO) {
                JSONObject jsono = new JSONObject();
                jsono.put("id", d.getIdCorrTipoReclamoProblema());
                jsono.put("descripcion", d.getDescripcion());
                jsono.put("flagRequiereNumInscripcion", d.isFlagRequiereNumInscripcion());
                arrayListaProblemasSISGECO.add(jsono);
            }
        } catch (Exception ex) {
            java.util.logging.Logger.getLogger(ControladorSpringHttpRemoto.class.getName()).log(Level.SEVERE, null, ex);
        }
         return arrayListaProblemasSISGECO.toString();
    }
    
    @Override
    public String listaTipologiasProblemasParticularesSISGECO_WS() {
         cargarInstancias();
         JSONArray arrayListaProblemasSISGECO = new JSONArray();
        try {
            DelegateReclamos delegateReclamos=controladorMAC.getDelegateReclamos();
            List<TbTipoReclamoProblema> listaProblemasSISGECO = delegateReclamos.getListaProblemasParticulares();
            for (TbTipoReclamoProblema d : listaProblemasSISGECO) {
                JSONObject jsono = new JSONObject();
                jsono.put("id", d.getIdCorrTipoReclamoProblema());
                jsono.put("descripcion", d.getDescripcion());
                jsono.put("flagRequiereNumInscripcion", d.isFlagRequiereNumInscripcion());
                arrayListaProblemasSISGECO.add(jsono);
            }
        } catch (Exception ex) {
            java.util.logging.Logger.getLogger(ControladorSpringHttpRemoto.class.getName()).log(Level.SEVERE, null, ex);
        }
         return arrayListaProblemasSISGECO.toString();
    }
    
       @Override
    public byte[] generarRepMacProblema(String idCorrProblema) {
        cargarInstancias();
        HttpServletRequestSisgecoRemoto remotoRequest = new HttpServletRequestSisgecoRemoto();
        remotoRequest.put("idCorrProblema", idCorrProblema);
        return controladorMAC.generarRepMacProblema(remotoRequest);
    }
    
    @Override
    public String confirmaClienteConformidadProblema(String tokenParaConfirmacion) {
        cargarInstancias();
        HttpServletRequestSisgecoRemoto remoto = new HttpServletRequestSisgecoRemoto();
        remoto.put("tokenParaConfirmacion", tokenParaConfirmacion);
        return controladorMAC.confirmaClienteConformidadProblema(remoto);
    }
    
    @Override
    public byte[] getReporteGisParalizacionPorZonal(String fechaInicio, String fechaFin) {
        byte[] resp = null;
        try {
            cargarInstancias();
            HttpServletRequestSisgecoRemoto remotoRequest = new HttpServletRequestSisgecoRemoto();
            remotoRequest.put("fechaInicio", fechaInicio);
            remotoRequest.put("fechaFin", fechaFin);
            resp = controladorGisteco.getReporteGisParalizacionPorZonal(remotoRequest);
        } catch (ParseException ex) {
            java.util.logging.Logger.getLogger(ControladorSpringHttpRemoto.class.getName()).log(Level.SEVERE, null, ex);
        }
        return resp;
    }
    
    @Override
    public byte[] getReporteGisParalizacionPorTipoFuente(String fechaInicio, String fechaFin, String idTipoIncidencia) {
        byte[] resp = null;
        try {
            cargarInstancias();
            HttpServletRequestSisgecoRemoto remotoRequest = new HttpServletRequestSisgecoRemoto();
            remotoRequest.put("fechaInicio", fechaInicio);
            remotoRequest.put("fechaFin", fechaFin);
            remotoRequest.put("idTipoIncidencia", idTipoIncidencia);
            resp = controladorGisteco.getReporteGisParalizacionPorTipoFuente(remotoRequest);
        } catch (ParseException ex) {
            java.util.logging.Logger.getLogger(ControladorSpringHttpRemoto.class.getName()).log(Level.SEVERE, null, ex);
        }
        return resp;
    }
    
    @Override
    public byte[] getReporteGisMotivosParalizaciones(String fechaInicio, String fechaFin, String idZonal) {
        byte[] resp = null;
        try {
            cargarInstancias();
            HttpServletRequestSisgecoRemoto remotoRequest = new HttpServletRequestSisgecoRemoto();
            remotoRequest.put("fechaInicio", fechaInicio);
            remotoRequest.put("fechaFin", fechaFin);
            remotoRequest.put("idZonal", idZonal);
            resp = controladorGisteco.getReporteGisMotivosParalizaciones(remotoRequest);
        } catch (ParseException ex) {
            java.util.logging.Logger.getLogger(ControladorSpringHttpRemoto.class.getName()).log(Level.SEVERE, null, ex);
        }
        return resp;
    }
    
    @Override
    public String validarSuministroParaSolicitudReclamo(String numInscripcion, String titularSuministro, String numeroRUC) {
        cargarInstancias();
        HttpServletRequestSisgecoRemoto remoto = new HttpServletRequestSisgecoRemoto();
        remoto.put("numInscripcion", numInscripcion);
        remoto.put("titularSuministro", titularSuministro);
        remoto.put("numeroRUC", numeroRUC);
        return controladorMAC.validarSuministroParaSolicitudReclamo(remoto);
    }
    
    @Override
    public String registrarSolicitudReclamo(String idTipoSolicitanteReclamoT, String datosComplementariosSolicitanteRepresentante, String datosSolictudReclamo, String recibos, String listaDocumentosAdjuntos) {
        cargarInstancias();                
        HttpServletRequestSisgecoRemoto remoto = new HttpServletRequestSisgecoRemoto();
        remoto.put("idTipoSolicitanteReclamoT", idTipoSolicitanteReclamoT);
        remoto.put("datosComplementariosSolicitanteRepresentante", datosComplementariosSolicitanteRepresentante);
        remoto.put("datosSolictudReclamo", datosSolictudReclamo);
        remoto.put("recibos", recibos);
        remoto.put("listaDocumentosAdjuntos", listaDocumentosAdjuntos);
        return controladorMAC.registrarSolicitudReclamo(remoto);
    }

    @Override
    public byte[] generarReporteSolicitudReclamo(String numSolicitud, String idProvincia) {
        cargarInstancias();
        HttpServletRequestSisgecoRemoto remotoRequest = new HttpServletRequestSisgecoRemoto();
        remotoRequest.put("numSolicitud", numSolicitud);
        remotoRequest.put("idProvincia", idProvincia);
        return controladorMAC.generarReporteSolicitudServicioActividadNoColateral(remotoRequest);
    }
    
    @Override
    public String confirmarSolicitudReclamo(String tokenConfirmacion) {                
        cargarInstancias();
        HttpServletRequestSisgecoRemoto remoto = new HttpServletRequestSisgecoRemoto();
        remoto.put("tokenConfirmacion", tokenConfirmacion);
        return controladorMAC.confirmarSolicitudReclamo(remoto);  
    }
    
    @Override
    public String confirmarEmailReclamo(String tokenConfirmacion) {                
        cargarInstancias();
        HttpServletRequestSisgecoRemoto remoto = new HttpServletRequestSisgecoRemoto();
        System.out.println("tokenn=====>"+tokenConfirmacion);
        remoto.put("tokenConfirmacion", tokenConfirmacion);
        return controladorMAC.confirmarEmailReclamo(remoto);  
    }
    
    @Override
    public String listaTipoReclamoProblema() {
         cargarInstancias();
         JSONArray arrayListaTipoReclamoProblema = new JSONArray();                  
        try {
            DelegateReclamos delegateReclamos=controladorMAC.getDelegateReclamos();
            List<TbTipoReclamoProblema> listaTbTipoReclamoProblema = delegateReclamos.getListaReclamoProblemaPorTipo_ReclamoParticularComercialRF_Y_RVMA();
            for (TbTipoReclamoProblema d : listaTbTipoReclamoProblema) {
                JSONObject jsono = new JSONObject();
                jsono.put("id", d.getIdCorrTipoReclamoProblema());
                jsono.put("descripcion", d.getDescripcion());
                jsono.put("flagRequiereInspeccion", d.isFlagRequiereInspeccion());
                arrayListaTipoReclamoProblema.add(jsono);
            }
        } catch (Exception ex) {
            java.util.logging.Logger.getLogger(ControladorSpringHttpRemoto.class.getName()).log(Level.SEVERE, null, ex);
        }
         return arrayListaTipoReclamoProblema.toString();
    }
    
    @Override
    public String validarSuministroParaSolicitudFactibilidad(String numInscripcion, String titularSuministro, String numeroRUC) {
        cargarInstancias();
        HttpServletRequestSisgecoRemoto remoto = new HttpServletRequestSisgecoRemoto();
        remoto.put("numInscripcion", numInscripcion);
        remoto.put("titularSuministro", titularSuministro);
        remoto.put("numeroRUC", numeroRUC);
        return controladorMAC.validarSuministroParaSolicitudFactibilidad(remoto);
    }
    
    @Override
    public String registrarSolicitudFactibilidad(String idTipoSolicitanteFactibilidadT, String datosComplementariosSolicitanteRepresentante, String datosSolictudFactibilidad, String listaDocumentosAdjuntos) {
        cargarInstancias();                
        HttpServletRequestSisgecoRemoto remoto = new HttpServletRequestSisgecoRemoto();
        remoto.put("idTipoSolicitanteFactibilidadT", idTipoSolicitanteFactibilidadT);
        remoto.put("datosComplementariosSolicitanteRepresentante", datosComplementariosSolicitanteRepresentante);
        remoto.put("datosSolictudFactibilidad", datosSolictudFactibilidad);
        remoto.put("listaDocumentosAdjuntos", listaDocumentosAdjuntos);
        return controladorMAC.registrarSolicitudFactibilidad(remoto);
    }
    
    @Override
    public byte[] generarReporteSolicitudFactibilidad(String numSolicitud, String idProvincia) {
        cargarInstancias();
        HttpServletRequestSisgecoRemoto remotoRequest = new HttpServletRequestSisgecoRemoto();
        remotoRequest.put("numSolicitud", numSolicitud);
        remotoRequest.put("idProvincia", idProvincia);
        return controladorMAC.generarReporteSolicitudServicioActividadNoColateral(remotoRequest);
    }
    
    @Override
    public String confirmarSolicitudFactibilidad(String tokenConfirmacion) {                
        cargarInstancias();
        HttpServletRequestSisgecoRemoto remoto = new HttpServletRequestSisgecoRemoto();
        remoto.put("tokenConfirmacion", tokenConfirmacion);
        return controladorMAC.confirmarSolicitudFactibilidad(remoto);  
    }
    
    @Override
    public String listaTipoDiametroConexionAgua() {
        cargarInstancias();
        //String arrayListaTipoDiametroConexionAguaEncode = "";
        JSONArray arrayListaTipoDiametroConexionAgua = new JSONArray();                  
        try {            
            List<TbObjetoTipo> listaObjetoTipo = servicioListas.getListaDiametroConagua();            
            for (TbObjetoTipo d : listaObjetoTipo) {
                JSONObject jsono = new JSONObject();
                jsono.put("id", d.getTbObjetoTipoPK().getIdObjetoTipo());
                jsono.put("descripcion", d.getDescripcion());                
                arrayListaTipoDiametroConexionAgua.add(jsono);
            }
            //arrayListaTipoDiametroConexionAguaEncode = URLEncoder.encode(arrayListaTipoDiametroConexionAgua.toString(), "UTF-8");
        } catch (Exception ex) {
            java.util.logging.Logger.getLogger(ControladorSpringHttpRemoto.class.getName()).log(Level.SEVERE, null, ex);
        }
         //return arrayListaTipoDiametroConexionAguaEncode;         
         return arrayListaTipoDiametroConexionAgua.toString();
    }
    
    @Override
    public String listaTipoDiametroConexionDesague() {
        cargarInstancias();
        JSONArray arrayListaTipoDiametroConexionDesague = new JSONArray();                  
        try {            
            List<TbObjetoTipo> listaObjetoTipo = servicioListas.getListaDiametroCodesa();            
            for (TbObjetoTipo d : listaObjetoTipo) {
                JSONObject jsono = new JSONObject();
                jsono.put("id", d.getTbObjetoTipoPK().getIdObjetoTipo());
                jsono.put("descripcion", d.getDescripcion());                
                arrayListaTipoDiametroConexionDesague.add(jsono);
            }
        } catch (Exception ex) {
            java.util.logging.Logger.getLogger(ControladorSpringHttpRemoto.class.getName()).log(Level.SEVERE, null, ex);
        }
         return arrayListaTipoDiametroConexionDesague.toString();
    }
        
    @Override
    public String listaDocumentosAdjuntosFactibilidad() {
        cargarInstancias();
        String arrayListaDocumentosAdjuntosFactibilidadEncode = "";
        JSONArray arrayListaDocumentosAdjuntosFactibilidad = new JSONArray();             
        String[] arregloDocAdjFac = {"1","2","3","4","5","7","9","10","19","22","23","24","25","26","27","28","29","30","31","32","33","34","35","36","37","38","39","40","41","42","43","44","45","46","47","48","49","50","51","52","53"};        
        //String[] arregloDocAdjFac = {"5","42","43","45","46","53"};
        try {            
            List<TbObjetoTipo> listaObjetoTipo = servicioListas.getListaDocumentosAdjuntosFactibilidad();            
            for (TbObjetoTipo tbObjetoTipo : listaObjetoTipo)
                for (int i = 0; i < arregloDocAdjFac.length ; i++) 
                    if(tbObjetoTipo.getTbObjetoTipoPK().getIdObjetoTipo().equals(arregloDocAdjFac[i])){
                        JSONObject jsono = new JSONObject();
                        jsono.put("id", tbObjetoTipo.getTbObjetoTipoPK().getIdObjetoTipo());
                        jsono.put("descripcion", tbObjetoTipo.getDescripcion());                
                        arrayListaDocumentosAdjuntosFactibilidad.add(jsono);
                        
                    }                   
            arrayListaDocumentosAdjuntosFactibilidadEncode = URLEncoder.encode(arrayListaDocumentosAdjuntosFactibilidad.toString(), "UTF-8"); //arrayListaDocumentosAdjuntosFactibilidad.toString();
        } catch (Exception ex) {
            java.util.logging.Logger.getLogger(ControladorSpringHttpRemoto.class.getName()).log(Level.SEVERE, null, ex);
        }
        return arrayListaDocumentosAdjuntosFactibilidadEncode;
    }
    
    @Override
    public String parametrosFormularioOficinaVirtual() {                
        cargarInstancias();        
        return controladorMAC.parametrosFormularioOficinaVirtual();  
    }
    
    @Override
    public String listasParaDireccion() {                
        cargarInstancias();
        JSONObject arrayListas = new JSONObject();
        
        JSONArray arrayProvincias = new JSONArray();
        List<TbProvincia> lp = servicioListas.getListadoProvincias();
        for (TbProvincia d : lp) {
            if (d.getIdProvincia() != 0) {
                JSONObject jsono = new JSONObject();
                jsono.put("idProvincia", d.getIdProvincia());
                jsono.put("descripcionProvincia", d.getDescripcionProvincia());
                arrayProvincias.add(jsono);
            }
        }
        arrayListas.put("listaProvincias", arrayProvincias);
        
        JSONArray arrayDistritos = new JSONArray();        
        List<TbDistrito> ld = servicioListas.getListadoDistritos();        
        for (TbDistrito d : ld) {
            if (d.getTbDistritoPK().getIdDistrito() != 0) {
                JSONObject jsono = new JSONObject();
                jsono.put("idDistrito", d.getTbDistritoPK().getIdDistrito());
                jsono.put("descripcionDistrito", d.getDescripcionDistrito());
                jsono.put("idProvincia", d.getTbDistritoPK().getIdProvincia());
                arrayDistritos.add(jsono);
            }
        }
        arrayListas.put("listaDistritos", arrayDistritos);
        
        JSONArray arrayZonas = new JSONArray();
        List<TbZona> lz = servicioListas.getListaZona();            
        servicioFiltroListas.asignarAbreviaturaTipoZona(lz, servicioListas.getListaTipoZonas());
        for (TbZona d : lz) {
            JSONObject jsono = new JSONObject();            
            jsono.put("id", d.getNumZona());
            jsono.put("descripcion", d.getDescripcionZona());
            jsono.put("idProvincia", d.getTbDistrito().getTbDistritoPK().getIdProvincia());
            jsono.put("idDistrito", d.getTbDistrito().getTbDistritoPK().getIdDistrito());
            jsono.put("idTipoZonaT", d.getIdTipoZonaT());
            jsono.put("abrTipoZona", d.getAbreviaturaTipoZona());
            arrayZonas.add(jsono);            
        }
        arrayListas.put("listaZonas", arrayZonas);
        
        JSONArray arrayVias = new JSONArray();
        List<TbVia> lv = servicioListas.getListaVia();            
        servicioFiltroListas.asignarAbreviaturaTipoVia(lv, servicioListas.getListaTipoVia());
        for (TbVia d : lv) {
            JSONObject jsono = new JSONObject();            
            jsono.put("id", d.getNumVia());
            jsono.put("descripcion", d.getDescripcionVia());
            jsono.put("idProvincia", d.getTbDistrito().getTbDistritoPK().getIdProvincia());
            jsono.put("idDistrito", d.getTbDistrito().getTbDistritoPK().getIdDistrito());
            jsono.put("idTipoViaT", d.getIdTipoViaT());
            jsono.put("abrTipoVia", d.getAbreviaturaTipoVia());
            arrayVias.add(jsono);            
        }
        arrayListas.put("listaVias", arrayVias);
        
        JSONArray arrayManzanas = new JSONArray();
        List<TbObjetoTipo> lm = servicioListas.getListaManzanaMunicipal();
        for (TbObjetoTipo d : lm) {
            JSONObject jsono = new JSONObject();
            jsono.put("id", d.getTbObjetoTipoPK().getIdObjetoTipo());
            jsono.put("descripcion", d.getDescripcion());
            arrayManzanas.add(jsono);
        }
        arrayListas.put("listaManzanas", arrayManzanas);
        
        return arrayListas.toString();
    }
    
    @Override
     public String listaTipoUnidadUso() {
        cargarInstancias();
        JSONArray arrayListaTipoUso = new JSONArray();                  
        try {    
            DelegateFacturacion delegateFacturacion = controladorFacturacion.getDelegateFacturacion();
            List<TbCategoria> listaCategorias = delegateFacturacion.obtenerTodasCategoria();
            for (TbCategoria d : listaCategorias) {
                JSONObject jsono = new JSONObject();
                jsono.put("id", d.getIdCorrCategoria());
                jsono.put("descripcion", d.getDescripcionCategoria());                
                arrayListaTipoUso.add(jsono);
            }
        } catch (Exception ex) {
            java.util.logging.Logger.getLogger(ControladorSpringHttpRemoto.class.getName()).log(Level.SEVERE, null, ex);
        }
         return arrayListaTipoUso.toString();
    }          
    
    //SOLICITUD IMPUGNACION
    @Override
    public String validarReclamoParaSolicitudImpugnacion(String numReclamo) {
        cargarInstancias();
        HttpServletRequestSisgecoRemoto remoto = new HttpServletRequestSisgecoRemoto();
        remoto.put("numReclamo", numReclamo);        
        return controladorMAC.validarReclamoParaSolicitudImpugnacion(remoto);
    }
    
    @Override
    public String registrarSolicitudImpugnacion(String idTipoSolicitanteImpugnacionT, String datosComplementariosSolicitanteRepresentante, String datosSolictudImpugnacion, String recibos, String listaDocumentosAdjuntos) {
        cargarInstancias();                
        HttpServletRequestSisgecoRemoto remoto = new HttpServletRequestSisgecoRemoto();
        remoto.put("idTipoSolicitanteImpugnacionT", idTipoSolicitanteImpugnacionT);
        remoto.put("datosComplementariosSolicitanteRepresentante", datosComplementariosSolicitanteRepresentante);
        remoto.put("datosSolictudImpugnacion", datosSolictudImpugnacion);
        remoto.put("recibos", recibos);
        remoto.put("listaDocumentosAdjuntos", listaDocumentosAdjuntos);
        return controladorMAC.registrarSolicitudImpugnacion(remoto);
    }
    
    @Override
    public byte[] generarReporteSolicitudImpugnacion(String numSolicitud, String idProvincia) {
        cargarInstancias();
        HttpServletRequestSisgecoRemoto remotoRequest = new HttpServletRequestSisgecoRemoto();
        remotoRequest.put("numSolicitud", numSolicitud);
        remotoRequest.put("idProvincia", idProvincia);
        return controladorMAC.generarReporteSolicitudServicioActividadNoColateral(remotoRequest);
    }
    
    @Override
    public String confirmarSolicitudImpugnacion(String tokenConfirmacion) {                
        cargarInstancias();
        HttpServletRequestSisgecoRemoto remoto = new HttpServletRequestSisgecoRemoto();
        remoto.put("tokenConfirmacion", tokenConfirmacion);
        return controladorMAC.confirmarSolicitudImpugnacion(remoto);  
    }        
    
    @Override
    public String obtenerTokenNotificacionSMS(String numeroTelefono) {
        cargarInstancias();
        HttpServletRequestSisgecoRemoto remoto = new HttpServletRequestSisgecoRemoto();
        remoto.put("numeroTelefono", numeroTelefono);
        return controladorFacturacion.obtenerTokenNotificacionSMS(remoto);
    }
    
    @Override
    public String registarOrUpdateParametroNotificacionSMS(String numeroTelefono, String tokenScm) {
        cargarInstancias();
        HttpServletRequestSisgecoRemoto remoto = new HttpServletRequestSisgecoRemoto();
        remoto.put("numeroTelefono", numeroTelefono);
        remoto.put("tokenScm", tokenScm);
        return controladorFacturacion.registarOrUpdateParametroNotificacionSMS(remoto);
    }
    
    @Override
    public String obtenerSuministrosParaEnvioReciboPorSMS() {
        cargarInstancias();
        HttpServletRequestSisgecoRemoto remoto = new HttpServletRequestSisgecoRemoto();
        return controladorFacturacion.obtenerSuministrosParaEnvioReciboPorSMS(remoto);
    }
    
    @Override
    public String registrarEnvioReciboFacturacionPorSMS(String idCorRecFac, String numeroTelefono) {
        cargarInstancias();
        HttpServletRequestSisgecoRemoto remoto = new HttpServletRequestSisgecoRemoto();
        remoto.put("idCorRecFac", idCorRecFac);
        remoto.put("numeroTelefono", numeroTelefono);
        return controladorFacturacion.registrarEnvioReciboFacturacionPorSMS(remoto);
    }
    
    @Override
    public String obtenerSuministroParaEnvioReciboPorSMS(String numSuministro) {
        cargarInstancias();
        HttpServletRequestSisgecoRemoto remoto = new HttpServletRequestSisgecoRemoto();
        remoto.put("numSuministro", numSuministro);
        return controladorFacturacion.obtenerSuministroParaEnvioReciboPorSMS(remoto);
    }
    
    //QUEJA
    @Override
    public String validarReclamoParaQueja(String idProblemaReclamo, String tipoProblemaReclamo) {
        cargarInstancias();
        HttpServletRequestSisgecoRemoto remoto = new HttpServletRequestSisgecoRemoto();
        remoto.put("tipoProblemaReclamo", tipoProblemaReclamo);        
        remoto.put("idProblemaReclamo", idProblemaReclamo);        
        remoto.put("opcion", "1");        
        return controladorMAC.buscarDataProblemaReclamo(remoto);
    }
    
    @Override
    public String registrarQueja(String datosQueja) {
        cargarInstancias();                
        HttpServletRequestSisgecoRemoto remoto = new HttpServletRequestSisgecoRemoto();
        JSONObject jsonDatosQueja = JSONObject.fromObject(datosQueja);
        DatosQueja datosQuejaBean  = (DatosQueja) JSONObject.toBean(jsonDatosQueja, getJsonConfigQueja());            
        remoto.put("idProvincia", datosQuejaBean.getIdProvincia().toString());
        remoto.put("idDistrito", datosQuejaBean.getIdDistrito().toString());
        remoto.put("numInscripcion", datosQuejaBean.getNumInscripcion() == null ? null: datosQuejaBean.getNumInscripcion().toString());
        remoto.put("idCorrProblemaReclamo", datosQuejaBean.getIdCorrProblemaReclamo().toString());
        remoto.put("fundamentoProblemaReclamo", datosQuejaBean.getFundamentoProblemaReclamo());
        remoto.put("fundamento", datosQuejaBean.getFundamento());
        remoto.put("idTipoDocumentoQuejaT", datosQuejaBean.getIdTipoDocumentoQuejaT());
        remoto.put("idCorrTipoReclamoProblema", datosQuejaBean.getIdCorrTipoReclamoProblema().toString());
        remoto.put("idEstadoProblemaReclamo", datosQuejaBean.getIdEstadoProblemaReclamo());
        remoto.put("idTipoPlataformaT", datosQuejaBean.getIdTipoPlataformaT().toString());
        
        remoto.put("pruebas", JSONSerializer.toJSON(datosQuejaBean.getListaDocumentosAdjuntos()).toString());                
        remoto.put("objSolicitante", JSONSerializer.toJSON(datosQuejaBean.getDatosQuejaSolicitante()).toString());
        
        return controladorMAC.registrarQueja(remoto);
    }
    
    private JsonConfig getJsonConfigQueja() {
        JsonConfig jsonConfig = new JsonConfig();        
        jsonConfig.setRootClass(DatosQueja.class);
        Map<String, Class> classMap = new HashMap<String, Class>();
        classMap.put("listaDocumentosAdjuntos", DatosDocumentosAdjuntos.class);        
        jsonConfig.setClassMap(classMap);
        return jsonConfig;
    }
    
    @Override
    public String obtenerTO_InfoDeudaSegunCantidadRecibosMasAntiguosSuministro(String numSuministro, String cantidadRecibosAConsultar, String isBCP) {
        cargarInstancias();
        HttpServletRequestSisgecoRemoto remoto = new HttpServletRequestSisgecoRemoto();
        remoto.put("numSuministro", numSuministro);
        remoto.put("cantidadRecibosAConsultar", cantidadRecibosAConsultar);
        remoto.put("isBCP", isBCP);
        return controladorRecaudacion.obtenerTO_InfoDeudaSegunCantidadRecibosMasAntiguosSuministro(null, remoto);
    }
    
    @Override
    public String registroPagoEspecialCajeroElectronicoSinSession(String numSuministro, String montoDeudaAPagar, String dniRecaudadorElectronico, String tipoPagoElectronicoRecibo, String idTransaccion, String recibos, String idCanal) {
        cargarInstancias();
        HttpServletRequestSisgecoRemoto remoto = new HttpServletRequestSisgecoRemoto();
        remoto.put("numSuministro", numSuministro);
        remoto.put("montoDeudaAPagar", montoDeudaAPagar);
        remoto.put("dniRecaudadorElectronico", dniRecaudadorElectronico);
        remoto.put("tipoPagoElectronicoRecibo", tipoPagoElectronicoRecibo);
        remoto.put("idTransaccion", idTransaccion);
        remoto.put("recibos", recibos);
        remoto.put("idCanal", idCanal);
        return controladorRecaudacion.registroPagoEspecialCajeroElectronicoSinSession(null, remoto);
    }
    
    @Override
    public String registrarIncidenciaGIZ(String idOpcion, Double latitud, Double longitud, String direccionFormateada, String areaAdministrativaNivel2, String enlaceGoogleMaps, String observacion, String nombreImagen, String fecha, String androidId, String url, String contentType, String extension){
        cargarInstancias();
        HttpServletRequestSisgecoRemoto remoto = new HttpServletRequestSisgecoRemoto();                
        remoto.put("flagIncidenciaRegistradaPorAppGIZ", "true");
        remoto.put("idCorrTipoIncidencia", idOpcion);
        remoto.put("idIncidenciaPrioridadT", "1");
//        remoto.put("idOpcion", idOpcion);
        remoto.put("latitud", latitud.toString());
        remoto.put("longitud", longitud.toString());        
        remoto.put("direccionFormateada", direccionFormateada);
        remoto.put("areaAdministrativaNivel2", areaAdministrativaNivel2);
        remoto.put("enlaceGoogleMaps", enlaceGoogleMaps);
        remoto.put("descripcionIncidencia",observacion);
        remoto.put("nombreImagen",nombreImagen);
        remoto.put("fechaIncidencia",fecha);
        remoto.put("idSmartphone",androidId);
        remoto.put("url",url);
        remoto.put("contentType",contentType);
        remoto.put("extension",extension);
        
        return controladorMAC.registrarIncidencia(null, remoto, null);   
    } 
    
    @Override
    public String registrarPresionContinuidadGIZ(String numInscripcion,Double presion, Double continuidad,String fecha,String hora,String usuario,String observacion,String ubicacionRegistro){
        cargarInstancias();
        HttpServletRequestSisgecoRemoto remoto = new HttpServletRequestSisgecoRemoto();                
        remoto.put("numInscripcion", numInscripcion);
        remoto.put("presion", presion.toString());
        remoto.put("continuidad", continuidad.toString());
        remoto.put("fecha", fecha);
        remoto.put("hora", hora);
        remoto.put("usuario",usuario);
        remoto.put("observacion",observacion);
        remoto.put("ubicacionRegistro",ubicacionRegistro);
       return controladorMAC.registrarPresionContinuidadGIZ(null, remoto, null);   
    }
    
    @Override
    public String logeoUsuarioGis(String usuario,String contrasenia){
        cargarInstancias();
        HttpServletRequestSisgecoRemoto remoto = new HttpServletRequestSisgecoRemoto();                
        remoto.put("usuario", usuario);
        remoto.put("contrasenia",contrasenia);
       return controladorMAC.logeoUsuarioGis(null, remoto, null);   
    }
    
    @Override
    public String listarPresionContinuidadPorUsuario(String usuario) {
        String jsonString = null;
        cargarInstancias();
        HttpServletRequestSisgecoRemoto remoto = new HttpServletRequestSisgecoRemoto();                
        remoto.put("usuario", usuario);
        try {
            jsonString = controladorMAC.listarPresionContinuidadPorUsuario(null, remoto);
        } catch (Exception e) {
            e.printStackTrace();
        }
       return jsonString;   
    }
    
    @Override
    public String validarSuministroParaSolicitudCambioTitularPendiente(String numInscripcion) {
        cargarInstancias();
        HttpServletRequestSisgecoRemoto remoto = new HttpServletRequestSisgecoRemoto();
        remoto.put("numInscripcion", numInscripcion);
        return controladorMAC.validarSuministroParaSolicitudCambioTitularPendiente(remoto);
    }
    
    @Override
    public String registrarSolicitudServicioWeb(String idTipoSolicitanteT, String datosComplementariosSolicitanteRepresentante, String datosSolictudServicioWeb, String listaDocumentosAdjuntos) {
        cargarInstancias();
        HttpServletRequestSisgecoRemoto remoto = new HttpServletRequestSisgecoRemoto();
        remoto.put("idTipoSolicitanteT", idTipoSolicitanteT);
        remoto.put("datosComplementariosSolicitanteRepresentante", datosComplementariosSolicitanteRepresentante);
        remoto.put("datosSolictudServicioWeb", datosSolictudServicioWeb);
        remoto.put("listaDocumentosAdjuntos", listaDocumentosAdjuntos);
        return controladorMAC.registrarSolicitudServicioWeb(remoto);
    }
    
    @Override
    public String confirmarSolicitudServicioWeb(String tokenConfirmacion) {
        cargarInstancias();
        HttpServletRequestSisgecoRemoto remoto = new HttpServletRequestSisgecoRemoto();
        remoto.put("tokenConfirmacion", tokenConfirmacion);
        return controladorMAC.confirmarSolicitudServicioWeb(remoto);
    }
    
    @Override
    public String obtenerInfoSuministroParaSubirLectura(String anio, String mes, String idProvincia, String idDistrito, String idCiclo, String numRuta) {
        cargarInstancias();
        HttpServletRequestSisgecoRemoto remoto = new HttpServletRequestSisgecoRemoto();
        remoto.put("anio", anio);
        remoto.put("mes", mes);
        remoto.put("idProvincia", idProvincia);
        remoto.put("idDistrito", idDistrito);
        remoto.put("idCiclo", idCiclo);
        remoto.put("numRuta", numRuta);
        return controladorMedicion.obtenerInfoSuministroParaSubirLectura(remoto);
    }
    
    @Override
    public String obternerIngresosDiariosPorZonalDiaAnterior() {
        cargarInstancias();
        return controladorEstadistico.obternerIngresosDiariosPorZonalDiaAnterior();
    }
    
    @Override
    public byte[] generarReporteSolicitudCambioTitular(String numSolicitud, String idProvincia) {
        cargarInstancias();
        HttpServletRequestSisgecoRemoto remotoRequest = new HttpServletRequestSisgecoRemoto();
        remotoRequest.put("numSolicitud", numSolicitud);
        remotoRequest.put("idProvincia", idProvincia);
        return controladorMAC.generarReporteSolicitudServicioActividadNoColateral(remotoRequest);
    }
    
    @Override
    public String obtenerInfoSuministroParaSubirLecturaWS(String numSuministro, String anio, String mes) {
        cargarInstancias();
        HttpServletRequestSisgecoRemoto remoto = new HttpServletRequestSisgecoRemoto();
        remoto.put("numSuministro", numSuministro);
        remoto.put("anio", anio);
        remoto.put("mes", mes);
        return controladorMedicion.obtenerInfoSuministroParaSubirLecturaWS(remoto);
    }
    
    @Override
    public String registrarEntregaReciboDeFacturacion(String numeroRecibo, String longitud, String latitud, String dniUsuarioRegistro) {
        cargarInstancias();
        HttpServletRequestSisgecoRemoto remoto = new HttpServletRequestSisgecoRemoto();
        remoto.put("numeroRecibo", numeroRecibo);
        remoto.put("longitud", longitud);
        remoto.put("latitud", latitud);
        remoto.put("dniUsuarioRegistro", dniUsuarioRegistro);
        return controladorFacturacion.registrarEntregaReciboDeFacturacion(remoto);
    }
    
    @Override
    public String obtenerSectoresComercialesPorProvinciaDistritoCiclo(String idProvincia, String idDistrito, String idCiclo) {
        String jsonString = null;
        cargarInstancias();
        HttpServletRequestSisgecoRemoto remoto = new HttpServletRequestSisgecoRemoto();
        remoto.put("idProvincia", idProvincia);
        remoto.put("idDistrito", idDistrito);
        remoto.put("idCiclo", idCiclo);
        try {
            jsonString = controladorCatastro.obtenerSectoresComercialesPorProvinciaDistritoCiclo(null, remoto);
        } catch (Exception e) {
            e.printStackTrace();
        }
        return jsonString;
    }
    
    @Override
    public String buscarLecturaSuministroPeriodoParaLevantar(String numInscripcion, String anio, String mes) {
        cargarInstancias();
        HttpServletRequestSisgecoRemoto remoto = new HttpServletRequestSisgecoRemoto();
        remoto.put("numInscripcion", numInscripcion);
        remoto.put("anio", anio);
        remoto.put("mes", mes);
        return controladorMedicion.buscarLecturaSuministroPeriodoParaLevantar(null, remoto);
    }
    
    @Override
    public String levantarCriticaLecturaIndividual_WS(String numHistoricoLectura, String nuevaLectura, String fechaNuevaLectura, String idImpedimento, String idObservacion, String listaUrls, String latitud, String longitud, String dniUsuario) {
        cargarInstancias();
        HttpServletRequestSisgecoRemoto remoto = new HttpServletRequestSisgecoRemoto();
        remoto.put("numHistoricoLectura", numHistoricoLectura);
        remoto.put("nuevaLectura", nuevaLectura);
        remoto.put("fechaNuevaLectura", fechaNuevaLectura);
        remoto.put("idImpedimento", idImpedimento);
        remoto.put("idObservacion", idObservacion);
        remoto.put("listaUrls", listaUrls);
        remoto.put("latitud", latitud);
        remoto.put("longitud", longitud);
        remoto.put("dniUsuario", dniUsuario);
        return controladorMedicion.levantarCriticaLecturaIndividual_WS(remoto);
    }
    
    // Empadronamiento
    
    @Override
    public String validarSuministroParaEmpadronamientoClienteUND(String numInscripcion, String titularSuministro, String numeroRUC) {
        cargarInstancias();
        HttpServletRequestSisgecoRemoto remoto = new HttpServletRequestSisgecoRemoto();
        remoto.put("numInscripcion", numInscripcion);
        remoto.put("titularSuministro", titularSuministro);
        remoto.put("numeroRUC", numeroRUC);
        return controladorMAC.validarSuministroParaEmpadronamientoClienteUND(remoto);
    }
    
    @Override
    public String listaTipoActividadNoDomestica() {
        cargarInstancias();
        JSONArray arrayListaTipoActividadNoDomestica = new JSONArray();                  
        try {            
            List<TbObjetoTipo> listaObjetoTipo = servicioListas.getListaTipoActividadNoDomestica();             
            for (TbObjetoTipo d : listaObjetoTipo) {
                JSONObject jsono = new JSONObject();
                jsono.put("id", d.getTbObjetoTipoPK().getIdObjetoTipo());
                jsono.put("descripcion", d.getDescripcion());                
                arrayListaTipoActividadNoDomestica.add(jsono);
            }
        } catch (Exception ex) {
            java.util.logging.Logger.getLogger(ControladorSpringHttpRemoto.class.getName()).log(Level.SEVERE, null, ex);
        }
         return arrayListaTipoActividadNoDomestica.toString();
    }
    
    @Override
    public String guardarClienteEmpadronado(String numInscripion, String idTipoActividadNoDomesticaT, String nombreActividadNoDomestica, String datosEmpadronamientoCliente) {
        cargarInstancias();                
        HttpServletRequestSisgecoRemoto remoto = new HttpServletRequestSisgecoRemoto();
        remoto.put("numInscripion", numInscripion);
        remoto.put("idTipoActividadNoDomesticaT", idTipoActividadNoDomesticaT);
        remoto.put("nombreActividadNoDomestica", nombreActividadNoDomestica);
        remoto.put("datosEmpadronamientoCliente", datosEmpadronamientoCliente);
        return controladorCatastro.guardarClienteEmpadronado(remoto);
    }
    
    @Override
    public String buscarSuministroBasico_Tipo_Documento(String idTipoDocumento, String numeroDocumento) {
        cargarInstancias();
        HttpServletRequestSisgecoRemoto remoto = new HttpServletRequestSisgecoRemoto();
        remoto.put("idTipoDocumento", idTipoDocumento);
        remoto.put("numeroDocumento", numeroDocumento);
        return controladorMAC.buscarSuministroBasico_Tipo_Documento(remoto);
    }
    
    // APP GOTITA
    
    @Override
    public String obtenerTerminosYCondiciones() {
        cargarInstancias();        
        return controladorRecaudacion.obtenerTerminosYCondiciones();  
    }
    
    @Override
    public String obtenerCliente(String nroinscripcion) {
        cargarInstancias();
        HttpServletRequestSisgecoRemoto remoto = new HttpServletRequestSisgecoRemoto();
        remoto.put("nroinscripcion", nroinscripcion);
        return controladorRecaudacion.obtenerCliente(remoto);  
    }
    
    @Override
    public String obtenerRecibos(String nroinscripcion) {
        cargarInstancias();
        HttpServletRequestSisgecoRemoto remoto = new HttpServletRequestSisgecoRemoto();
        remoto.put("nroinscripcion", nroinscripcion);
        return controladorRecaudacion.obtenerRecibos(remoto);  
    }
    
    @Override
    public String obtenerPagos(String nroinscripcion) { 
        cargarInstancias();
        HttpServletRequestSisgecoRemoto remoto = new HttpServletRequestSisgecoRemoto();
        remoto.put("nroinscripcion", nroinscripcion);
        return controladorRecaudacion.obtenerPagos(remoto);  
    }
    
    // 
    
    @Override
    public String enviarNotificacionSunassCorreo(String idUsuario, String correoElectronicoDestinatario, String asuntoEmail, String mensajeMail, String rutaArchivoEnviarAdjunto) {
        cargarInstancias();
        HttpServletRequestSisgecoRemoto remoto = new HttpServletRequestSisgecoRemoto();
        remoto.put("idUsuario", idUsuario);
        remoto.put("correoElectronicoDestinatario", correoElectronicoDestinatario);
        remoto.put("asuntoEmail", asuntoEmail);
        remoto.put("mensajeMail", mensajeMail);
        remoto.put("rutaArchivoEnviarAdjunto", rutaArchivoEnviarAdjunto);
        return controladorMAC.enviarNotificacionSunassCorreo(remoto);
    }
    
    // =========== OPCIONES PROCESO RECLAMO ================
    
    // CLIENTE OFICINA VIRTUAL
    
    @Override
    public String validarSuministroParaRegistroClienteOficinaVirtual(String numInscripcion, String titularSuministro) {
        cargarInstancias();
        HttpServletRequestSisgecoRemoto remoto = new HttpServletRequestSisgecoRemoto();
        remoto.put("numInscripcion", numInscripcion);        
        remoto.put("titularSuministro", titularSuministro);
        return controladorMAC.validarSuministroParaRegistroClienteOficinaVirtual(remoto);
    }
    
    @Override
    public String registrarClienteOficinaVirtual(String numInscripion, String datosEmpadronamientoCliente) {
        cargarInstancias();                
        HttpServletRequestSisgecoRemoto remoto = new HttpServletRequestSisgecoRemoto();
        remoto.put("numInscripion", numInscripion);        
        remoto.put("datosEmpadronamientoCliente", datosEmpadronamientoCliente);        
        return controladorMAC.registrarClienteOficinaVirtual(remoto);  
    }
    
    @Override
    public String confirmarRegistroClienteOficinaVirtual(String tokenConfirmacion) {                
        cargarInstancias();
        HttpServletRequestSisgecoRemoto remoto = new HttpServletRequestSisgecoRemoto();
        remoto.put("tokenConfirmacion", tokenConfirmacion);
        return controladorMAC.confirmarRegistroClienteOficinaVirtual(remoto);  
    }
     
    // RECLAMO
    
    @Override
    public String validarSuministroParaRegistroReclamo(String numInscripcion, String idTipoDocumento, String numDocumento) {
        cargarInstancias();
        HttpServletRequestSisgecoRemoto remoto = new HttpServletRequestSisgecoRemoto();        
        remoto.put("idTipoPlataformaT", Parametro.idTipoPlataformaT_PAGINA_WEB.getVal());        
        remoto.put("numInscripcion", numInscripcion);        
        remoto.put("idTipoSolicitante", null);                
        remoto.put("idTipoDocumento", idTipoDocumento);                
        remoto.put("numDocumento", numDocumento);                
        return controladorMAC.buscarDataSuministroReclamo(null, remoto);
    }
    
    @Override
    public String registrarReclamo(String idTipoSolicitanteReclamoT,String datoSolicitanteReclamo, String datosRegistroReclamo, String recibos, String listaDocumentosAdjuntos) {                    
        cargarInstancias();                
        HttpServletRequestSisgecoRemoto remoto = new HttpServletRequestSisgecoRemoto();
        remoto.put("idTipoPlataformaT", Parametro.idTipoPlataformaT_PAGINA_WEB.getVal());
        remoto.put("idTipoSolicitanteReclamoT", idTipoSolicitanteReclamoT);      
        remoto.put("datoSolicitanteReclamo", datoSolicitanteReclamo);
        remoto.put("datosRegistroReclamo", datosRegistroReclamo);
        remoto.put("recibos", recibos);
        remoto.put("listaDocumentosAdjuntos", listaDocumentosAdjuntos);                
        return controladorMAC.registrarReclamoDeOficinaVirtual(remoto);                                                                    
    }
    
    // RECONSIDERACION
    
    @Override
    public String validarReclamoParaRecursoReconsideracion(String numReclamo, String idTipoDocumento, String numDocumento) {
        cargarInstancias();
        HttpServletRequestSisgecoRemoto remoto = new HttpServletRequestSisgecoRemoto();
        remoto.put("idTipoPlataformaT", Parametro.idTipoPlataformaT_PAGINA_WEB.getVal());        
        remoto.put("numReclamo", numReclamo);  
        remoto.put("idTipoDocumento", idTipoDocumento);                
        remoto.put("numDocumento", numDocumento);                
        return controladorMAC.buscarDatosReclamoParaReconsideracion(remoto);
    }
    
    @Override
    public String registrarRecursoReconsideracion(String datosRegistroRecursoReconsideracion, String listaDocumentosAdjuntos) {                    
        cargarInstancias();                
        HttpServletRequestSisgecoRemoto remoto = new HttpServletRequestSisgecoRemoto();
        remoto.put("idTipoPlataformaT", Parametro.idTipoPlataformaT_PAGINA_WEB.getVal());                
        remoto.put("datosRegistroRecursoReconsideracion", datosRegistroRecursoReconsideracion);        
        remoto.put("listaDocumentosAdjuntos", listaDocumentosAdjuntos);                
        return controladorMAC.registrarRecursoReconsideraconDeOficinaVirtual(remoto);                                                                    
    }
    
     // APELACION
    
    @Override
    public String validarReclamoParaRecursoApelacion(String numReclamo, String idTipoDocumento, String numDocumento) {
        cargarInstancias();
        HttpServletRequestSisgecoRemoto remoto = new HttpServletRequestSisgecoRemoto();
        remoto.put("idTipoPlataformaT", Parametro.idTipoPlataformaT_PAGINA_WEB.getVal());        
        remoto.put("numReclamo", numReclamo);  
        remoto.put("idTipoDocumento", idTipoDocumento);                
        remoto.put("numDocumento", numDocumento);                
        return controladorMAC.buscarDatosReclamoParaApelacion(remoto);
    }
    
    @Override
    public String registrarRecursoApelacion(String datosRegistroRecursoApelacion, String listaDocumentosAdjuntos) {                    
        cargarInstancias();                
        HttpServletRequestSisgecoRemoto remoto = new HttpServletRequestSisgecoRemoto();
        remoto.put("idTipoPlataformaT", Parametro.idTipoPlataformaT_PAGINA_WEB.getVal());                
        remoto.put("datosRegistroRecursoApelacion", datosRegistroRecursoApelacion);        
        remoto.put("listaDocumentosAdjuntos", listaDocumentosAdjuntos);                
        return controladorMAC.registrarRecursoApelacionDeOficinaVirtual(remoto);                                                                    
    }
    
    // ===========================================
      
    @Override
    public String obtenerFechaDiasHabiles(String fechaBase, String dias) {
        cargarInstancias();
        HttpServletRequestSisgecoRemoto remoto = new HttpServletRequestSisgecoRemoto();
        remoto.put("fechaBase", fechaBase);        
        remoto.put("dias", dias); 
        return this.controladorVMA.obtenerFechaSegunFechaBaseYDiasHabiles(remoto);
    }
    
    @Override
    public String obtenerNombreTitularSuministro(String numSuministro) {
        cargarInstancias();
        HttpServletRequestSisgecoRemoto remoto = new HttpServletRequestSisgecoRemoto();
        remoto.put("numSuministro", numSuministro);   
        return this.controladorMAC.obtenerNombreTitularSuministro(remoto);
    }
}  
