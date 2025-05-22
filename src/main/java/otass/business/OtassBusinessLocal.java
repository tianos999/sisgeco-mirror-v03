/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package otass.business;

import java.io.IOException;
import java.math.BigDecimal;
import java.util.Date;
import java.util.List;
import net.sf.json.JSONArray;
import org.hibernate.Session;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.multipart.MultipartFile;
import otass.entity.TbProyectoOtass;
import otass.entity.TbProyectoOtassBienesServicios;
import otass.entity.TbProyectoOtassDocumentoSustento;
import otass.entity.TbProyectoOtassPersonal;
import otass.entity.TbProyectoOtassPersonalMeta;
import otass.entity.TbProyectoOtassSaldo;
import otass.entity.TbProyectoOtassZonal;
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
public interface OtassBusinessLocal {   
    
    public TO_UsuarioLogueadoOtass iniciarSesionSisgeco(String id, String contrasema, Long idProyectoOtass, String versionApp) throws Exception; 
    
    public void appOtassTest(Long numInscripcion, String longitud, String latitud, String idPersona, String nombreCompleto, String observacion) throws Exception;            
    
    public TO_SuministroDatos buscarSuministro(Long idProyectoOtass, Long numSuministro, String idPersona, String nombrePersona) throws Exception;            
    
    // =====================
    
    public List<TbProyectoOtass> obtenerListaTbProyectoOtass() throws Exception;
    
    public List<TbProyectoOtassZonal> obtenerListaTbProyectoOtassZonal() throws Exception;
    
    public List<TbProyectoOtassPersonal> obtenerListaTbProyectoOtassPersonal() throws Exception;
    
    public List<TbProyectoOtassPersonalMeta> obtenerListaTbProyectoOtassPersonalMeta() throws Exception; 
    
    public List<TbProyectoOtassDocumentoSustento> obtenerListaTbProyectoOtassDocumentoSustento() throws Exception; 
    
    public List<TbProyectoOtassBienesServicios> obtenerListaTbProyectoOtassBienesServicios() throws Exception;
    
    public List<TbProyectoOtassSaldo> obtenerListaTbProyectoOtassSaldo() throws Exception;
    
    // =====================
    
    public List<Ota_TableBeanBinding_Padron_Visitas> buscarVisitas(Integer idProvincia, Integer idDistrito, Long idProyectoOtass, Long idActividad, String idPersona, Long numInscripcion, Date fechaInicio, Date fechaFin) throws Exception;     
    
    public List<Ota_TableBeanBinding_Padron_Visitas> buscarPadronVisitaAvancePorIdPersona(String idPersona, String nombrePersona, Long idProyectoOtass, Boolean flagAnulado) throws Exception;
    
    public void registrarVisitaProyectoOtass(Long numInscripcion, String longitud, String latitud, String idPersona, String nombrePersona, Long idProyectoOtass, Long idProyectoOtassZonal, Integer idActividad, Integer idEstadoVisitaT, Integer lectura, Long numNotificacion, Long numCompromisoPago, Boolean flagUsoQr, String observacion, List<String> listaFotos) throws Exception;            
    
    public void registrarVisitaI3(String versionApp, String idTipoOperacionFormularioT, Long idPadronDetalleVisita, Long numInscripcion, String longitud, String latitud, String idPersona, String nombrePersona, Long idProyectoOtass, Long idProyectoOtassZonal, Integer idActividad, Integer idEstadoVisitaT, Integer idAccionSugeridaRealizarT, String idPersonaGasfitero, Integer idRespuestaSuministroTieneAguaT, Integer lectura, String numNotificacion, Long numCompromisoPago, Long numPapeleta, String idTipoDocumentoResponsablePredioT, String numDocumentoResponsablePredio, String nombreCompletoResponsablePredio, String numCelulaResponsablePredio, String emailResponsablePredio, Boolean flagUsoQr, String observacion, List<MultipartFile> listaFotos) throws Exception;            
    
    public void eliminarVisitaProyectoOtass(Long idPadronDetalleVisita, String idPersona, String nombrePersona) throws Exception;            
    
    public void restaurarVisitaProyectoOtass(Long idPadronDetalleVisita, String idPersona, String nombrePersona) throws Exception;            
    
    public List<mac_TableBeanBinding_Consulta_Cuenta_Corriente_Detalle> consultarCuentaCorriente(Long numInscripcion, String idPersona, String nombrePersona) throws Exception;            
    
    public TO_UserSistema buscarUsuarioSisgeco(String dni) throws Exception;    
    
    public TO_PersonaOtass buscarPersonaOtass(String dni) throws Exception;    
   
    public void registrarActualizarPersonaOtass(String registrarActualizar, String idPersona, Long idProyectoOtassZonal, Integer idTipoPersonalT, String idSuperior, String fechaInicioTrabajo, String fechaFinTrabajo, Boolean flagHabilitado) throws Exception;            
    
    public void eliminarPersonaOtass(String idPersona) throws Exception;            
    
    public List<Ota_TableBeanBinding_Personal> consultarListaTbProyectoOtassPersonalDTO() throws Exception;
    
    public List<Ota_TableBeanBinding_Personal> consultarListaTbProyectoOtassPersonalHabilitadoDTO(boolean flagHabilitado) throws Exception; 
    
    public List<Ota_TableBeanBinding_Personal> consultarListaTbProyectoOtassPersonalGasfiteroEnLocalidadDTO(Long idProyectoOtass, String idPersona, String nombreCompleto) throws Exception; 
    
    public Ota_TableBeanBinding_Personal consultarTbProyectoOtassPersonalDTO(String idPersona) throws Exception;        
    
    public List<Ota_TableBeanBinding_Metas> consultarMetas() throws Exception;
    
    public Ota_TableBeanBinding_Metas_Total buscarMetasTotal(Integer idProvincia, Integer idDistrito, Long idProyectoOtass) throws Exception;
    
    public List<Ota_TableBeanBinding_Metas> buscarMetas(Integer idProvincia, Integer idDistrito, Long idProyectoOtass) throws Exception;               
    
    public List<Ota_TableBeanBinding_Meta_Detalle> buscarMetaDetalles(Long idMeta) throws Exception;          
    
    public List<Ota_TableBeanBinding_Bienes_Servicios_Metas> buscarBienesServiciosMetas(Integer idProvincia, Integer idDistrito, Long idProyectoOtass) throws Exception;      
    
    public List<Ota_TableBeanBinding_Bienes_Servicios_Meta_Detalle> buscarBienesServiciosMetaDetalles(Long idBienServicio) throws Exception;        
    
    public List<Ota_TableBeanBinding_Estadisticos_Estado_Situacional_Financiero_1>  estadisticosEstadoSituacionalFinanciero1(Integer idProvincia, Integer idDistrito, Long idProyectoOtass) throws Exception;
    
    public List<Ota_TableBeanBinding_Estadisticos_Estado_Situacional_Financiero_2>  estadisticosEstadoSituacionalFinanciero2(Integer idProvincia, Integer idDistrito, Long idProyectoOtass) throws Exception;        
    
    public List<Ota_TableBeanBinding_Estadisticos_Estado_Situacional_Financiero_3>  estadisticosEstadoSituacionalFinanciero3(Integer idProvincia, Integer idDistrito, Long idProyectoOtass) throws Exception;        
    
    public TO_UserSistema buscarPersonaOtassParaRegistrarMeta(String dni) throws Exception;
    
    //====== META DETALLE ======

    public Ota_TableBeanBinding_Meta_Detalle registrarActualizarMetaDetalle(String registrarActualizar, Long idMeta, Long idMetaDetalle, Integer metaFisica, Double metaFinanciera, Integer diasPlazo, Date fechaInicio, Date fechaFin) throws Exception;
    
    public Ota_TableBeanBinding_Meta_Detalle buscarMetaDetalle(Long idMetaDetalle) throws Exception;        
    
    public void eliminarMetaDetalle(Long idMetaDetalle) throws Exception;            
    
    public void registrarMetaPersonaOtass(String registrarActualizar, Long idProyectoOtassPersonal) throws Exception;
            
    //====== PROYECTO OTASS =======
    
    public Ota_TableBeanBinding_Proyecto_Otass registrarActualizarProyectoOtass(String registrarActualizar, Long idProyectoOtass, String nombreProyectoOtass, String abreviatura, String descripcion, String descripcionCorta) throws Exception;
    
    public Ota_TableBeanBinding_Proyecto_Otass buscarProyectoOtass(Long idProyectoOtass) throws Exception;
    
    public void eliminarProyectoOtass(Long idProyectoOtass) throws Exception;
    
    //======= PROYECTO OTASS ZONAL =========
    
    public Ota_TableBeanBinding_Proyecto_Otass_Zonal registrarActualizarProyectoOtassZonal(String registrarActualizar, Long idProyectoOtassZonal, Long idProyectoOtass, Integer idProvincia, Integer idDistrito) throws Exception;
    
    public Ota_TableBeanBinding_Proyecto_Otass_Zonal buscarProyectoOtassZonal(Long idProyectoOtassZonal) throws Exception;
    
    public void eliminarProyectoOtassZonal(Long idProyectoOtassZonal) throws Exception;
    
    //======= ACTIVIDADES OTASS =================
    
    public List<TO_ObjetoTipo> buscarActividadesOtassParaAutoCom(Long idProyectoOtass) throws Exception;

    //=============== PADEON BASE Y PADRON DETALLE===============
    
    public Ota_TableBeanBinding_Padron registrarActualizarPadron(String registrarActualizar, Long idPadron, Long idProyectoOtassZonal, String idPersonaAsignada, String nombrePadron, JSONArray jsonArraySuministros) throws Exception;   
    
    public Ota_TableBeanBinding_Padron buscarPadron(Long idProyectoOtass) throws Exception;
    
    public List<Ota_TableBeanBinding_Padron_Base> buscarPadronesBase(Integer idProvincia, Integer idDistrito, Long idProyectoOtass) throws Exception; 
    
    public List<Ota_TableBeanBinding_Padron_Base_Detalle> buscarPadronBaseDetalles(Long idPadronBase) throws Exception;
    
    public List<Ota_TableBeanBinding_Padron> buscarPadrones(Integer idProvincia, Integer idDistrito, Long idProyectoOtass) throws Exception; 
    
    public List<Ota_TableBeanBinding_Padron_Detalle> buscarPadronDetalles(Long idPadron) throws Exception;
    
    public List<Ota_TableBeanBinding_Excel> cargarArchivoExcelParaGenerarPatron(List<Long> listaSuministros) throws Exception;
    
    public List<Ota_TableBeanBinding_Padron_Detalle_Asignado> buscarPadronDetalleAsignado(Long idProyectoOtass, String idPersona, String nombreCompleto) throws Exception;
    
    //======================= REGISTRO LOGUEO APP ======================= 
    
    public void registrarAppInOut(String idPersona, String nombrePersona, String idTipoMovimientoT, String idCelular, String ipCelular, String modeloCelular, String versionSo, String observacion) throws Exception;
    
    //======= TbProyectoOtassDocumentoSustento =========
    
    public Ota_TableBeanBinding_Documento_Sustento registrarActualizarDocumentoSustento(String registrarActualizar, Long idDocumentoSustento, Integer idTipoDocumentoSustento, String codigoDocumentoSustento, Date fechaDocumentoSustento, Integer idTipoDocumentoOrigen, String codigoDocumentoOrigen, Date fechaDocumentoOrigen, BigDecimal monto, String descripcion, MultipartFile archivo, Long idMetaDetalle, Long idBienServicioDetalle) throws Exception;

    public Ota_TableBeanBinding_Documento_Sustento buscarDocumentoSustento(Long idDocumentoSustento) throws Exception;
    
    public Ota_TableBeanBinding_Documento_Sustento buscarUltimoDocumentoSustento(Long idMetaDetalle, Long idBienServicioDetalle) throws Exception;

    public void eliminarDocumentoSustento(Long idDocumentoSustento) throws Exception;
    
    //======= TbProyectoOtassBienesServicios =========

    public Ota_TableBeanBinding_Bienes_Servicios registrarActualizarBienesServicios(String registrarActualizar, Long idBienServicio, Integer idTipoBienServcioT, String descripcion, Long idProyectoOtassZonal, Integer totalMetaFisica, Integer idUnidadMedidaMetaFisicaT, BigDecimal totalMetaFinanciera) throws Exception;

    public Ota_TableBeanBinding_Bienes_Servicios buscarBienesServicios(Long idBienServicio) throws Exception;

    public void eliminarBienesServicios(Long idBienServicio) throws Exception;
    
    //=======TbProyectoOtassBienesServiciosDetalle =======
    
    public Ota_TableBeanBinding_Bienes_Servicios_Meta_Detalle registrarActualizarBienesServiciosMetaDetalle(String idBienServicio, Long idMeta, Long idBienServicioDetalle, String numDocumento, String nombreProveedor, Integer metaFisica, Double metaFinanciera, Integer diasPlazo, Date fechaInicio, Date fechaFin) throws Exception;
    
    public Ota_TableBeanBinding_Bienes_Servicios_Meta_Detalle buscarBienesServiciosMetaDetalle(Long idBienServicioDetalle) throws Exception;
    
    public void eliminarBienesServiciosMetaDetalle(Long idBienServicioDetalle) throws Exception;            
    
    //================= TbProyectoOtassLog ============================
    
    public void registrarOtassLog(Integer idTipoLogT, String nombreOpcion, String nombreTabla, Long idTabla, String nombreFuncion, String valorAnterior, String valorActual, String url, String observacion, String idPersona, String nombrePersona) throws Exception;
    
    public String exportarArchivo(String idPersona, String nombreCompleto, Long idProyectoOtass, String nombreArchivo, MultipartFile archivo) throws Exception;

    //======= TbProyectoOtassSaldo =========

    public Ota_TableBeanBinding_Saldo registrarActualizarSaldo(String registrarActualizar, Long idSaldo, Integer idTipoSaldoT, Integer idTipoPersonalT, Integer idTipoBienServicioT, Long idProyectoOtassZonal, String descripcion, Integer totalMetaFisica, Integer idUnidadMedidaMetaFisicaT, BigDecimal totalMetaFinanciera) throws Exception;

    public List<Ota_TableBeanBinding_Saldo> buscarSaldos() throws Exception;
    
    public Ota_TableBeanBinding_Saldo buscarSaldo(Long idSaldo) throws Exception;

    public void eliminarSaldo(Long idSaldo) throws Exception;
    
    
    //============ INTERVENCION 5 ===============
    
    public void registrarVisitaI5(TO_FichaCatastral_Otass toFichaCatastralOtass) throws Exception;
    
    //===========================================
    
    public Ota_TableBeanBinding_Documento_Sustento pruebaSubirArchivoObs(@RequestParam("archivo") MultipartFile archivo) throws IOException;

}