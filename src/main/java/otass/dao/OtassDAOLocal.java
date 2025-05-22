/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package otass.dao;

import java.io.IOException;
import java.math.BigDecimal;
import java.util.Date;
import java.util.List;
import net.sf.json.JSONArray;
import org.hibernate.Session;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.multipart.MultipartFile;
import otass.pojo.Ota_TableBeanBinding_Bienes_Servicios;
import otass.pojo.Ota_TableBeanBinding_Documento_Sustento;
import otass.pojo.Ota_TableBeanBinding_Estadisticos_Estado_Situacional_Financiero_1;
import otass.pojo.Ota_TableBeanBinding_Estadisticos_Estado_Situacional_Financiero_2;
import otass.pojo.Ota_TableBeanBinding_Excel;
import otass.pojo.TO_PersonaOtass;
import otass.pojo.Ota_TableBeanBinding_Meta_Detalle;
import otass.pojo.Ota_TableBeanBinding_Metas;
import otass.pojo.Ota_TableBeanBinding_Bienes_Servicios_Metas;
import otass.pojo.Ota_TableBeanBinding_Bienes_Servicios_Meta_Detalle;
import otass.pojo.Ota_TableBeanBinding_Estadisticos_Estado_Situacional_Financiero_3;
import otass.pojo.Ota_TableBeanBinding_Metas_Total;
import otass.pojo.Ota_TableBeanBinding_Padron;
import otass.pojo.Ota_TableBeanBinding_Padron_Base;
import otass.pojo.Ota_TableBeanBinding_Padron_Base_Detalle;
import otass.pojo.Ota_TableBeanBinding_Padron_Detalle;
import otass.pojo.Ota_TableBeanBinding_Padron_Detalle_Asignado;
import otass.pojo.Ota_TableBeanBinding_Proyecto_Otass;
import otass.pojo.Ota_TableBeanBinding_Proyecto_Otass_Zonal;
import otass.pojo.Ota_TableBeanBinding_Padron_Visitas;
import otass.pojo.Ota_TableBeanBinding_Personal;
import otass.pojo.Ota_TableBeanBinding_Saldo;
import otass.pojo.TO_FichaCatastral_Otass;
import pojo.mac_TableBeanBinding_Consulta_Cuenta_Corriente_Detalle;
import to.TO_ObjetoTipo;
import to.TO_SuministroDatos;
import to.TO_UserSistema;
import to.TO_UsuarioLogueadoOtass;

/**
 *
 * @author PK
 */
public interface OtassDAOLocal {
    
    public TO_UsuarioLogueadoOtass iniciarSesionSisgeco(Session s, String id, String contrasema, Long idProyectoOtass, String versionApp) throws Exception;    
    
    public void appOtassTest(Session s, Long numInscripcion, String longitud, String latitud, String idPersona, String nombreCompleto, String observacion) throws Exception;    
    
    public TO_SuministroDatos buscarSuministro(Session s, Long idProyectoOtass, Long numSuministro, String idPersona, String nombrePersona) throws Exception;     
    
    public List<Ota_TableBeanBinding_Padron_Visitas> buscarVisitas(Session s, Integer idProvincia, Integer idDistrito, Long idProyectoOtass, Long idActividad, String idPersona, Long numInscripcion, Date fechaInicio, Date fechaFin) throws Exception;
        
    public List<Ota_TableBeanBinding_Padron_Visitas> buscarPadronVisitaAvancePorIdPersona(Session s, String idPersona, String nombrePersona, Long idProyectoOtass, Boolean flagAnulado) throws Exception;
    
    public void registrarVisitaProyectoOtass(Session s, Long numInscripcion, String longitud, String latitud, String idPersona, String nombrePersona, Long idProyectoOtass, Long idProyectoOtassZonal, Integer idActividad, Integer idEstadoVisitaT, Integer lesctura, Long numNotificacion, Long numCompromisoPago, Boolean flagUsoQr, String observacion, List<String> listaFotos) throws Exception;    
    
    public void registrarVisitaI3(Session s, String versionApp, String idTipoOperacionFormularioT, Long idPadronDetalleVisita, Long numInscripcion, String longitud, String latitud, String idPersona, String nombrePersona, Long idProyectoOtass, Long idProyectoOtassZonal, Integer idActividad, Integer idEstadoVisitaT, Integer idAccionSugeridaRealizarT, String idPersonaGasfitero, Integer idRespuestaSuministroTieneAguaT, Integer lesctura, String numNotificacion, Long numCompromisoPago, Long numPapeleta, String idTipoDocumentoResponsablePredioT, String numDocumentoResponsablePredio, String nombreCompletoResponsablePredio, String numCelulaResponsablePredio, String emailResponsablePredio, Boolean flagUsoQr, String observacion, List<MultipartFile> listaFotos) throws Exception;    
    
    public void eliminarVisitaProyectoOtass(Session s, Long idPadronDetalleVisita, String idPersona, String nombrePersona) throws Exception;    
    
    public void restaurarVisitaProyectoOtass(Session s, Long idPadronDetalleVisita, String idPersona, String nombrePersona) throws Exception;    
    
    public List<mac_TableBeanBinding_Consulta_Cuenta_Corriente_Detalle> consultarCuentaCorriente(Session s, Long num_inscripcio, String idPersona, String nombrePersona) throws Exception;
    
    public TO_UserSistema buscarUsuarioSisgeco(Session s, String dni) throws Exception;    
    
    public TO_PersonaOtass buscarPersonaOtass(Session s, String dni) throws Exception;    
    
    public void registrarActualizarPersonaOtass(Session s, String registrarActualizar, String idPersona, Long idProyectoOtassZonal, Integer idTipoPersonalT, String idSuperior, String fechaInicioTrabajo, String fechaFinTrabajo, Boolean flagHabilitado) throws Exception;    
    
    public void eliminarPersonaOtass(Session s, String idPersona) throws Exception;    
    
    public List<Ota_TableBeanBinding_Personal> consultarListaTbProyectoOtassPersonalDTO(Session s) throws Exception;
    
    public List<Ota_TableBeanBinding_Personal> consultarListaTbProyectoOtassPersonalHabilitadoDTO(Session s, boolean flagHabilitado) throws Exception;
    
    public List<Ota_TableBeanBinding_Personal> consultarListaTbProyectoOtassPersonalGasfiteroEnLocalidadDTO(Session s, Long idProyectoOtass, String idPersona, String nombreCompleto) throws Exception;
    
    public Ota_TableBeanBinding_Personal consultarTbProyectoOtassPersonalDTO(Session s, String idPersona) throws Exception;
    
    public List<Ota_TableBeanBinding_Meta_Detalle> buscarMetaDetalles(Session s, Long idMeta) throws Exception;        
    
    public List<Ota_TableBeanBinding_Metas> consultarMetas(Session s) throws Exception;
    
    public Ota_TableBeanBinding_Metas_Total buscarMetasTotal(Session s, Integer idProvincia, Integer idDistrito, Long idProyectoOtass) throws Exception;
    
    public List<Ota_TableBeanBinding_Metas> buscarMetas(Session s, Integer idProvincia, Integer idDistrito, Long idProyectoOtass) throws Exception;        
    
    public List<Ota_TableBeanBinding_Bienes_Servicios_Metas> buscarBienesServiciosMetas(Session s, Integer idProvincia, Integer idDistrito, Long idProyectoOtass) throws Exception;
    
    public List<Ota_TableBeanBinding_Bienes_Servicios_Meta_Detalle> buscarBienesServiciosMetaDetalles(Session s, Long idBienServicio) throws Exception;
    
    public List<Ota_TableBeanBinding_Estadisticos_Estado_Situacional_Financiero_1> estadisticosEstadoSituacionalFinanciero1(Session s, Integer idProvincia, Integer idDistrito, Long idProyectoOtass) throws Exception;
    
    public List<Ota_TableBeanBinding_Estadisticos_Estado_Situacional_Financiero_2> estadisticosEstadoSituacionalFinanciero2(Session s, Integer idProvincia, Integer idDistrito, Long idProyectoOtass) throws Exception;
    
    public List<Ota_TableBeanBinding_Estadisticos_Estado_Situacional_Financiero_3> estadisticosEstadoSituacionalFinanciero3(Session s, Integer idProvincia, Integer idDistrito, Long idProyectoOtass) throws Exception;
    
    public TO_UserSistema buscarPersonaOtassParaRegistrarMeta(Session s, String dni) throws Exception;  
    
    //======= PERSONAL META DETALLE =======
    
    public Ota_TableBeanBinding_Meta_Detalle registrarActualizarMetaDetalle(Session s, String registrarActualizar, Long idMeta, Long idMetaDetalle, Integer metaFisica, Double metaFinanciera, Integer diasPlazo, Date fechaInicio, Date fechaFin) throws Exception;
    
    public Ota_TableBeanBinding_Meta_Detalle buscarMetaDetalle(Session s, Long idMetaDetalle) throws Exception;        
    
    public void eliminarMetaDetalle(Session s, Long idMetaDetalle) throws Exception;
            
    public void registrarMetaPersonaOtass(Session s, String registrarActualizar, Long idProyectoOtassPersonal) throws Exception;
            
    //=======PROYECTO OTASS =======
        
    public Ota_TableBeanBinding_Proyecto_Otass registrarActualizarProyectoOtass(Session s, String registrarActualizar, Long idProyectoOtass, String nombreProyectoOtass, String abreviatura, String descripcion, String descripcionCorta) throws Exception;
    
    public Ota_TableBeanBinding_Proyecto_Otass buscarProyectoOtass(Session s, Long idProyectoOtass) throws Exception;
    
    public void eliminarProyectoOtass(Session s, Long idProyectoOtass) throws Exception;
    
    ////======= PROYECTO OTASS ZONAL =========
    
    public Ota_TableBeanBinding_Proyecto_Otass_Zonal registrarActualizarProyectoOtassZonal(Session s, String registrarActualizar, Long idProyectoOtassZonal, Long idProyectoOtass, Integer idProvincia, Integer idDistrito) throws Exception;
    
    public Ota_TableBeanBinding_Proyecto_Otass_Zonal buscarProyectoOtassZonal(Session s, Long idProyectoOtassZonal) throws Exception;    
    
    public void eliminarProyectoOtassZonal(Session s, Long idProyectoOtassZonal) throws Exception;
    
    //======= ACTIVIDADES OTASS =========
    
    public List<TO_ObjetoTipo> buscarActividadesOtassParaAutoCom(Session s, Long idProyectoOtass) throws Exception;

    //=============== PADEON BASE ===============
    
    public Ota_TableBeanBinding_Padron registrarActualizarPadron(Session s, String registrarActualizar, Long idPadron, Long idProyectoOtassZonal, String idPersonaAsignada, String nombrePadron, JSONArray jsonArraySuministros) throws Exception;
    
    public Ota_TableBeanBinding_Padron buscarPadron(Session s, Long idPadron) throws Exception;
    
    public List<Ota_TableBeanBinding_Padron_Base> buscarPadronesBase(Session s, Integer idProvincia, Integer idDistrito, Long idProyectoOtass) throws Exception;
    
    public List<Ota_TableBeanBinding_Padron_Base_Detalle> buscarPadronBaseDetalles(Session s, Long idPadronBase) throws Exception;
    
    public List<Ota_TableBeanBinding_Padron> buscarPadrones(Session s, Integer idProvincia, Integer idDistrito, Long idProyectoOtass) throws Exception;
    
    public List<Ota_TableBeanBinding_Padron_Detalle> buscarPadronDetalles(Session s, Long idPadron) throws Exception;
    
    public List<Ota_TableBeanBinding_Excel> cargarArchivoExcelParaGenerarPatron(Session s, List<Long> listaSuministros) throws Exception;
        
    public List<Ota_TableBeanBinding_Padron_Detalle_Asignado> buscarPadronDetalleAsignado(Session s, Long idProyectoOtass, String idPersona, String nombreCompleto) throws Exception;
    
    //======================= REGISTRO LOGUEO APP ======================= 
    
    public void registrarAppInOut(Session s, String idPersona, String nombrePersona, String idTipoMovimientoT, String idCelular, String ipCelular, String modeloCelular, String versionSo, String observacion) throws Exception;
    
    //=======TbProyectoOtassDocumentoSustento =======

    public Ota_TableBeanBinding_Documento_Sustento registrarActualizarDocumentoSustento(Session s, String registrarActualizar, Long idDocumentoSustento, Integer idTipoDocumentoSustentoT, String codigoDocumentoSustento, Date fechaDocumentoSustento, Integer idTipoDocumentoOrigenT, String codigoDocumentoOrigen, Date fechaDocumentoOrigen, BigDecimal monto, String descripcion, MultipartFile archivo, Long idMetaDetalle, Long idBienServicioDetalle) throws Exception;

    public Ota_TableBeanBinding_Documento_Sustento buscarDocumentoSustento(Session s, Long idDocumentoSustento) throws Exception;
    
    public Ota_TableBeanBinding_Documento_Sustento buscarUltimoDocumentoSustento(Session s, Long idMetaDetalle, Long idBienServicioDetalle) throws Exception;

    public void eliminarDocumentoSustento(Session s, Long idDocumentoSustento) throws Exception;
    
    //=======TbProyectoOtassBienesServicios =======

    public Ota_TableBeanBinding_Bienes_Servicios registrarActualizarBienesServicios(Session s, String registrarActualizar, Long idBienServicio, Integer idTipoBienServcioT, String descripcion, Long idProyectoOtassZonal, Integer totalMetaFisica, Integer idUnidadMedidaMetaFisicaT, BigDecimal totalMetaFinanciera) throws Exception;

    public Ota_TableBeanBinding_Bienes_Servicios buscarBienesServicios(Session s, Long idBienServicio) throws Exception;

    public void eliminarBienesServicios(Session s, Long idBienServicio) throws Exception;
    
    //======= TbProyectoOtassBienesServiciosDetalle =======
    
    public Ota_TableBeanBinding_Bienes_Servicios_Meta_Detalle registrarActualizarBienesServiciosMetaDetalle(Session s, String registrarActualizar, Long idBienServicio, Long idBienServicioDetalle, String numDocumento, String nombreProveedor, Integer metaFisica, Double metaFinanciera, Integer diasPlazo, Date fechaInicio, Date fechaFin) throws Exception;
    
    public Ota_TableBeanBinding_Bienes_Servicios_Meta_Detalle buscarBienesServiciosMetaDetalle(Session s, Long idBienServicioDetalle) throws Exception;
    
    public void eliminarBienesServiciosMetaDetalle(Session s, Long idBienServicioDetalle) throws Exception;
    
    //================= TbProyectoOtassLog ============================
    
    public void registrarOtassLog(Session s, Integer idTipoLogT, String nombreOpcion, String nombreTabla, Long idTabla, String nombreFuncion, String valorAnterior, String valorActual, String url, String observacion, String idPersona, String nombrePersona) throws Exception;
    
    public String exportarArchivo(Session s, String idPersona, String nombreCompleto, Long idProyectoOtass, String nombreArchivo, MultipartFile archivo) throws Exception;
    
    //======= TbProyectoOtassSaldo =======

    public Ota_TableBeanBinding_Saldo registrarActualizarSaldo(Session s, String registrarActualizar, Long idSaldo, Integer idTipoSaldoT, Integer idTipoPersonalT, Integer idTipoBienServicioT, Long idProyectoOtassZonal, String descripcion, Integer totalMetaFisica, Integer idUnidadMedidaMetaFisicaT, BigDecimal totalMetaFinanciera) throws Exception;    
            
    public List<Ota_TableBeanBinding_Saldo> buscarSaldos(Session s) throws Exception;
    
    public Ota_TableBeanBinding_Saldo buscarSaldo(Session s, Long idSaldo) throws Exception;

    public void eliminarSaldo(Session s, Long idSaldo) throws Exception;
    
    // =========== INTERVENCION 5 ================
    
    public void registrarVisitaI5(Session s, TO_FichaCatastral_Otass toFichaCatastralOtass) throws Exception;
    
    // =============================================
    
    public Ota_TableBeanBinding_Documento_Sustento pruebaSubirArchivoObs(@RequestParam("archivo") MultipartFile archivo) throws IOException;

}
