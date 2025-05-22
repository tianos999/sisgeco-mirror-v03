/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package otass.business;

import comercial.helper.BASE64DecodedMultipartFile;
import comercial.helper.Sesion;
import helper.OrdenaListas;
import java.util.List;
import org.apache.commons.codec.binary.Base64;
import org.hibernate.Session;
import org.hibernate.Transaction;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.multipart.MultipartFile;
import otass.dao.OtassDAOLocal;
import otass.dao.TbProyectoOtassFacadeLocal;
import otass.entity.TbProyectoOtass;
import to.TO_SuministroDatos;
import comercial.helper.BASE64DecodedMultipartFile;
import java.io.IOException;
import java.math.BigDecimal;
import java.util.Date;
import net.sf.json.JSONArray;
import org.springframework.web.bind.annotation.RequestParam;
import otass.dao.TbProyectoOtassBienesServiciosFacadeLocal;
import otass.dao.TbProyectoOtassDocumentoSustentoFacadeLocal;
import otass.dao.TbProyectoOtassPadronDetalleVisitaFacade;
import otass.dao.TbProyectoOtassPadronDetalleVisitaFacadeLocal;
import otass.dao.TbProyectoOtassPersonalFacadeLocal;
import otass.dao.TbProyectoOtassPersonalMetaDetalleFacadeLocal;
import otass.dao.TbProyectoOtassPersonalMetaFacadeLocal;
import otass.dao.TbProyectoOtassSaldoFacadeLocal;
import otass.dao.TbProyectoOtassZonalFacadeLocal;
import otass.entity.TbProyectoOtassBienesServicios;
import otass.entity.TbProyectoOtassDocumentoSustento;
import otass.entity.TbProyectoOtassPersonal;
import otass.entity.TbProyectoOtassPersonalMeta;
import otass.entity.TbProyectoOtassPersonalMetaDetalle;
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
import servicio.AmazonClienteServicio;
import to.TO_ObjetoTipo;
import to.TO_UserSistema;
import to.TO_UsuarioLogueadoOtass;

/**
 *
 * @author denyl
 */
public class OtassBusiness implements OtassBusinessLocal{
    
    @Autowired
    private OtassDAOLocal otassDAOLocal;
    @Autowired    
    private TbProyectoOtassFacadeLocal tbProyectoOtassFacadeLocal;
    @Autowired    
    private TbProyectoOtassZonalFacadeLocal tbProyectoOtassZonalFacadeLocal;
    @Autowired    
    private TbProyectoOtassPersonalFacadeLocal tbProyectoOtassPersonalFacadeLocal;    
    @Autowired    
    private TbProyectoOtassPadronDetalleVisitaFacadeLocal tbProyectoOtassPadronDetalleVisitaFacadeLocal;    
    @Autowired
    private AmazonClienteServicio amazonClienteServicio;
    @Autowired
    private TbProyectoOtassPersonalMetaFacadeLocal tbProyectoOtassPersonalMetaFacadeLocal;
    @Autowired
    private TbProyectoOtassDocumentoSustentoFacadeLocal tbProyectoOtassDocumentoSustentoFacadeLocal;
    @Autowired
    private TbProyectoOtassBienesServiciosFacadeLocal tbProyectoOtassBienesServiciosFacadeLocal;
    @Autowired
    private TbProyectoOtassSaldoFacadeLocal tbProyectoOtassSaldoFacadeLocal;

    
    public TO_UsuarioLogueadoOtass iniciarSesionSisgeco(String id, String contrasema, Long idProyectoOtass, String versionApp) throws Exception {
        TO_UsuarioLogueadoOtass tO_UsuarioLogueadoOtass = null;
        Session s = null;
        try {
            s = Sesion.getSesionComercial();
            tO_UsuarioLogueadoOtass = otassDAOLocal.iniciarSesionSisgeco(s, id, contrasema, idProyectoOtass, versionApp);            
        } catch (Exception e) {
            throw e;
        } finally {
            Sesion.cerrarSession(s);
        }
        return tO_UsuarioLogueadoOtass;
    }
        
    public void appOtassTest(Long numInscripcion, String longitud, String latitud, String idPersona, String nombreCompleto, String observacion) throws Exception {
        Transaction transaction = null;
        Session s = null;
        try {
            s = Sesion.getSesionComercial();
            transaction = s.beginTransaction();
            otassDAOLocal.appOtassTest(s, numInscripcion, longitud, latitud, idPersona, nombreCompleto, observacion);
            transaction.commit();
        } catch (Exception e) {
            if (transaction != null) transaction.rollback();            
            throw e;
        } finally {
            Sesion.cerrarSession(s);
        }        
    }
    
    @Override
    public TO_SuministroDatos buscarSuministro(Long idProyectoOtass, Long numSuministro, String idPersona, String nombrePersona) throws Exception {
        TO_SuministroDatos to_SuministroDatos = null;
        Session s = null;
        try {
            s = Sesion.getSesionComercial();
            to_SuministroDatos = otassDAOLocal.buscarSuministro(s, idProyectoOtass, numSuministro, idPersona, nombrePersona);            
        } catch (Exception e) {
            throw e;
        } finally {
            Sesion.cerrarSession(s);
        }
        return to_SuministroDatos;
    }
    
    //================== LISTAS TABLAS ================================
    
    @Override
    public List<TbProyectoOtass> obtenerListaTbProyectoOtass() throws Exception {
        List<TbProyectoOtass> lista = null;
        Session s = null;
        try {
            s = Sesion.getSesionComercial();
            lista = tbProyectoOtassFacadeLocal.findAll(s);
            OrdenaListas.ordenarTbProyectoOtass(lista, true);
        } catch (Exception e) {
            throw e;
        } finally {
            Sesion.cerrarSession(s);
        }
        return lista;
    }
    
    @Override
    public List<TbProyectoOtassZonal> obtenerListaTbProyectoOtassZonal() throws Exception { 
        List<TbProyectoOtassZonal> lista = null;
        Session s = null;
        try {
            s = Sesion.getSesionComercial();
            lista = tbProyectoOtassZonalFacadeLocal.findAll(s);
            OrdenaListas.ordenarTbProyectoOtassZonal(lista, true);
        } catch (Exception e) {
            throw e;
        } finally {
            Sesion.cerrarSession(s);
        }        
        return lista;
    }
    
    @Override
    public List<TbProyectoOtassPersonal> obtenerListaTbProyectoOtassPersonal() throws Exception { 
        List<TbProyectoOtassPersonal> lista = null;
        Session s = null;
        try {
            s = Sesion.getSesionComercial();
            lista = tbProyectoOtassPersonalFacadeLocal.findAll(s);
            OrdenaListas.ordenarTbProyectoOtassPersonal(lista, true);
        } catch (Exception e) {
            throw e;
        } finally {
            Sesion.cerrarSession(s);
        }        
        return lista;
    }
    
    @Override
    public List<TbProyectoOtassPersonalMeta> obtenerListaTbProyectoOtassPersonalMeta() throws Exception { 
        List<TbProyectoOtassPersonalMeta> lista = null;
        Session s = null;
        try {
            s = Sesion.getSesionComercial();
            lista = tbProyectoOtassPersonalMetaFacadeLocal.findAll(s);
            OrdenaListas.ordenarTbProyectoOtassPersonalMeta(lista, true);
        } catch (Exception e) {
            throw e;
        } finally {
            Sesion.cerrarSession(s);
        }        
        return lista;
    }
    
    @Override
    public List<TbProyectoOtassDocumentoSustento> obtenerListaTbProyectoOtassDocumentoSustento() throws Exception { 
        List<TbProyectoOtassDocumentoSustento> lista = null;
        Session s = null;
        try {
            s = Sesion.getSesionComercial();
            lista = tbProyectoOtassDocumentoSustentoFacadeLocal.findAll(s);
            OrdenaListas.ordenarTbProyectoOtassDocumentoSustento(lista, true);
        } catch (Exception e) {
            throw e;
        } finally {
            Sesion.cerrarSession(s);
        }        
        return lista;
    }
    
    @Override
    public List<TbProyectoOtassBienesServicios> obtenerListaTbProyectoOtassBienesServicios() throws Exception {
        List<TbProyectoOtassBienesServicios> lista = null;
        Session s = null;
        try {
            s = Sesion.getSesionComercial();
            lista = tbProyectoOtassBienesServiciosFacadeLocal.findAll(s);
            OrdenaListas.ordenarTbProyectoOtassBienesServicios(lista, true);
        } catch (Exception e) {
            throw e;
        } finally {
            Sesion.cerrarSession(s);
        }
        return lista;
    }
    
    @Override
    public List<TbProyectoOtassSaldo> obtenerListaTbProyectoOtassSaldo() throws Exception {
        List<TbProyectoOtassSaldo> lista = null;
        Session s = null;
        try {
            s = Sesion.getSesionComercial();
            lista = tbProyectoOtassSaldoFacadeLocal.findAll(s);
            OrdenaListas.ordenarTbProyectoOtassSaldo(lista, true);
        } catch (Exception e) {
            throw e;
        } finally {
            Sesion.cerrarSession(s);
        }
        return lista;
    }
    
    //=====================================================================
    
    @Override
    public List<Ota_TableBeanBinding_Personal> consultarListaTbProyectoOtassPersonalDTO() throws Exception { 
        List<Ota_TableBeanBinding_Personal> lista = null;
        Session s = null;
        try {
            s = Sesion.getSesionComercial();  
            lista = otassDAOLocal.consultarListaTbProyectoOtassPersonalDTO(s);
        } catch (Exception e) {
            throw e;
        } finally {
            Sesion.cerrarSession(s);
        }        
        return lista;
    }
    
    @Override
    public List<Ota_TableBeanBinding_Personal> consultarListaTbProyectoOtassPersonalHabilitadoDTO(boolean flagHabilitado) throws Exception { 
        List<Ota_TableBeanBinding_Personal> lista = null;
        Session s = null;
        try {
            s = Sesion.getSesionComercial();  
            lista = otassDAOLocal.consultarListaTbProyectoOtassPersonalHabilitadoDTO(s, flagHabilitado);
        } catch (Exception e) {
            throw e;
        } finally {
            Sesion.cerrarSession(s);
        }        
        return lista;
    }
    
    @Override
    public List<Ota_TableBeanBinding_Personal> consultarListaTbProyectoOtassPersonalGasfiteroEnLocalidadDTO(Long idProyectoOtass, String idPersona, String nombreCompleto) throws Exception { 
        List<Ota_TableBeanBinding_Personal> lista = null;
        Session s = null;
        try {
            s = Sesion.getSesionComercial();  
            lista = otassDAOLocal.consultarListaTbProyectoOtassPersonalGasfiteroEnLocalidadDTO(s, idProyectoOtass, idPersona, nombreCompleto);
        } catch (Exception e) {
            throw e;
        } finally {
            Sesion.cerrarSession(s);
        }        
        return lista;
    }
    
    @Override
    public Ota_TableBeanBinding_Personal consultarTbProyectoOtassPersonalDTO(String idPersona) throws Exception { 
        Ota_TableBeanBinding_Personal otaTableBeanBindingPersonal = null;
        Session s = null;
        try {
            s = Sesion.getSesionComercial();  
            otaTableBeanBindingPersonal = otassDAOLocal.consultarTbProyectoOtassPersonalDTO(s, idPersona);             
        } catch (Exception e) {
            throw e;
        } finally {
            Sesion.cerrarSession(s);
        }        
        return otaTableBeanBindingPersonal;
    }

    @Override 
    public List<Ota_TableBeanBinding_Padron_Visitas> buscarVisitas(Integer idProvincia, Integer idDistrito, Long idProyectoOtass, Long idActividad, String idPersona, Long numInscripcion, Date fechaInicio, Date fechaFin) throws Exception{
        List<Ota_TableBeanBinding_Padron_Visitas> lista = null;
        Session s = null;
        try {
            s = Sesion.getSesionComercial();
            lista = otassDAOLocal.buscarVisitas(s, idProvincia, idDistrito, idProyectoOtass, idActividad, idPersona, numInscripcion, fechaInicio, fechaFin);
        } catch (Exception e) {
            throw e;
        } finally {
            Sesion.cerrarSession(s);
        }
        return lista;        
    }    
    
    @Override
    public List<Ota_TableBeanBinding_Padron_Visitas> buscarPadronVisitaAvancePorIdPersona(String idPersona, String nombrePersona, Long idProyectoOtass, Boolean flagAnulado) throws Exception{
        List<Ota_TableBeanBinding_Padron_Visitas> lista = null;
        Session s = null;
        try {
            s = Sesion.getSesionComercial();
            lista = otassDAOLocal.buscarPadronVisitaAvancePorIdPersona(s, idPersona, nombrePersona, idProyectoOtass, flagAnulado);
        } catch (Exception e) {
            throw e;
        } finally {
            Sesion.cerrarSession(s);
        }
        return lista;        
    }    
    
    @Override
    public void registrarVisitaProyectoOtass(Long numInscripcion, String longitud, String latitud, String idPersona, String nombrePersona, Long idProyectoOtass, Long idProyectoOtassZonal, Integer idActividad, Integer idEstadoVisitaT, Integer lectura, Long numNotificacion, Long numCompromisoPago, Boolean flagUsoQr, String observacion, List<String> listaFotos) throws Exception {
        Transaction transaction = null;
        Session s = null;
        try {
            s = Sesion.getSesionComercial();
            transaction = s.beginTransaction();
            otassDAOLocal.registrarVisitaProyectoOtass(s, numInscripcion, longitud, latitud, idPersona, nombrePersona, idProyectoOtass, idProyectoOtassZonal, idActividad, idEstadoVisitaT, lectura, numNotificacion, numCompromisoPago, flagUsoQr, observacion, listaFotos);
            transaction.commit();
        } catch (Exception e) {
            if (transaction != null) transaction.rollback();            
            throw e;
        } finally {
            Sesion.cerrarSession(s);
        }        
    }
    
    @Override
    public void registrarVisitaI3(String versionApp, String idTipoOperacionFormularioT, Long idPadronDetalleVisita, Long numInscripcion, String longitud, String latitud, String idPersona, String nombrePersona, Long idProyectoOtass, Long idProyectoOtassZonal, Integer idActividad, Integer idEstadoVisitaT, Integer idAccionSugeridaRealizarT, String idPersonaGasfitero, Integer idRespuestaSuministroTieneAguaT, Integer lectura, String numNotificacion, Long numCompromisoPago, Long numPapeleta, String idTipoDocumentoResponsablePredioT, String numDocumentoResponsablePredio, String nombreCompletoResponsablePredio, String numCelulaResponsablePredio, String emailResponsablePredio, Boolean flagUsoQr, String observacion, List<MultipartFile> listaFotos) throws Exception {
        Transaction transaction = null;
        Session s = null;
        try {
            s = Sesion.getSesionComercial();
            transaction = s.beginTransaction();
            otassDAOLocal.registrarVisitaI3(s, versionApp, idTipoOperacionFormularioT, idPadronDetalleVisita, numInscripcion, longitud, latitud, idPersona, nombrePersona, idProyectoOtass, idProyectoOtassZonal, idActividad, idEstadoVisitaT, idAccionSugeridaRealizarT, idPersonaGasfitero, idRespuestaSuministroTieneAguaT, lectura, numNotificacion, numCompromisoPago, numPapeleta, idTipoDocumentoResponsablePredioT, numDocumentoResponsablePredio, nombreCompletoResponsablePredio, numCelulaResponsablePredio, emailResponsablePredio, flagUsoQr, observacion, listaFotos);
            transaction.commit();
        } catch (Exception e) {
            if (transaction != null) transaction.rollback();            
            throw e;
        } finally {
            Sesion.cerrarSession(s);
        }        
    }
    
    public void eliminarVisitaProyectoOtass(Long idPadronDetalleVisita, String idPersona, String nombrePersona) throws Exception {
        Transaction transaction = null;
        Session s = null;
        try {
            s = Sesion.getSesionComercial();
            transaction = s.beginTransaction();
            otassDAOLocal.eliminarVisitaProyectoOtass(s, idPadronDetalleVisita, idPersona, nombrePersona);
            transaction.commit();
        } catch (Exception e) {
            if (transaction != null) transaction.rollback();            
            throw e;
        } finally {
            Sesion.cerrarSession(s);
        }        
    }
    
    public void restaurarVisitaProyectoOtass(Long idPadronDetalleVisita, String idPersona, String nombrePersona) throws Exception {
        Transaction transaction = null;
        Session s = null;
        try {
            s = Sesion.getSesionComercial();
            transaction = s.beginTransaction();
            otassDAOLocal.restaurarVisitaProyectoOtass(s, idPadronDetalleVisita, idPersona, nombrePersona);
            transaction.commit();
        } catch (Exception e) {
            if (transaction != null) transaction.rollback();            
            throw e;
        } finally {
            Sesion.cerrarSession(s);
        }        
    }
    
    @Override
    public List<mac_TableBeanBinding_Consulta_Cuenta_Corriente_Detalle> consultarCuentaCorriente(Long numInscripcio, String idPersona, String nombrePersona) throws Exception{
        List<mac_TableBeanBinding_Consulta_Cuenta_Corriente_Detalle> lista = null;
        Session s = null;
        try {
            s = Sesion.getSesionComercial();
            lista = otassDAOLocal.consultarCuentaCorriente(s, numInscripcio, idPersona, nombrePersona);
        } catch (Exception e) {
            throw e;
        } finally {
            Sesion.cerrarSession(s);
        }
        return lista;        
    } 
    
    public MultipartFile obtenerMultipartFileDesdeBase64(String archivoBase64Original){
        String archivoBase64 = archivoBase64Original.substring(archivoBase64Original.indexOf(",") + 1, archivoBase64Original.length());
        byte[] decodedBytes = Base64.decodeBase64(archivoBase64);
        MultipartFile multipartFile = new BASE64DecodedMultipartFile(decodedBytes, "imagen.jpeg", "", ""); 
        return multipartFile;
    }
    
    public TO_UserSistema buscarUsuarioSisgeco(String dni) throws Exception {
        TO_UserSistema tO_UserSistema = null;
        Session s = null;
        try {
            s = Sesion.getSesionComercial();
            tO_UserSistema = otassDAOLocal.buscarUsuarioSisgeco(s, dni);
        } catch (Exception e) {
            throw e;
        } finally {
            Sesion.cerrarSession(s);
        }
        return tO_UserSistema;
    }
    
    public TO_PersonaOtass buscarPersonaOtass(String dni) throws Exception {
        TO_PersonaOtass tO_PersonaOtass = null;
        Session s = null;
        try {
            s = Sesion.getSesionComercial();
            tO_PersonaOtass = otassDAOLocal.buscarPersonaOtass(s, dni);
        } catch (Exception e) {
            throw e;
        } finally {
            Sesion.cerrarSession(s);
        }
        return tO_PersonaOtass;
    }
    
    public void registrarActualizarPersonaOtass(String registrarActualizar, String idPersona, Long idProyectoOtassZonal, Integer idTipoPersonalT, String idSuperior, String fechaInicioTrabajo, String fechaFinTrabajo, Boolean flagHabilitado) throws Exception{
        Transaction transaction = null;
        Session s = null;
        try {
            s = Sesion.getSesionComercial();
            transaction = s.beginTransaction();
            otassDAOLocal.registrarActualizarPersonaOtass(s, registrarActualizar, idPersona, idProyectoOtassZonal, idTipoPersonalT, idSuperior, fechaInicioTrabajo, fechaFinTrabajo, flagHabilitado);
            transaction.commit();
        } catch (Exception e) {
            if (transaction != null) transaction.rollback();            
            throw e;
        } finally {
            Sesion.cerrarSession(s);
        } 
    }
    
    public void eliminarPersonaOtass(String idPersona) throws Exception{
        Transaction transaction = null;
        Session s = null;
        try {
            s = Sesion.getSesionComercial();
            transaction = s.beginTransaction();
            otassDAOLocal.eliminarPersonaOtass(s, idPersona);
            transaction.commit();
        } catch (Exception e) {
            if (transaction != null) transaction.rollback();            
            throw e;
        } finally {
            Sesion.cerrarSession(s);
        } 
    }
    
    @Override
    public List<Ota_TableBeanBinding_Metas> consultarMetas() throws Exception { 
        List<Ota_TableBeanBinding_Metas> listaMetas = null;
        Session s = null;
        try {
            s = Sesion.getSesionComercial();
            listaMetas = otassDAOLocal.consultarMetas(s);
        } catch (Exception e) {
            throw e;
        } finally {
            Sesion.cerrarSession(s);
        }        
        return listaMetas;
    }
    
    @Override
    public List<Ota_TableBeanBinding_Metas> buscarMetas(Integer idProvincia, Integer idDistrito, Long idProyectoOtass) throws Exception { 
        List<Ota_TableBeanBinding_Metas> listaMetas = null;
        Session s = null;
        try {
            s = Sesion.getSesionComercial();
            listaMetas = otassDAOLocal.buscarMetas(s, idProvincia, idDistrito, idProyectoOtass);
        } catch (Exception e) {
            throw e;
        } finally {
            Sesion.cerrarSession(s);
        }        
        return listaMetas;
    }
        
    @Override
    public List<Ota_TableBeanBinding_Meta_Detalle> buscarMetaDetalles(Long idMeta) throws Exception { 
        List<Ota_TableBeanBinding_Meta_Detalle> lista = null;
        Session s = null;
        try {
            s = Sesion.getSesionComercial();
            lista = otassDAOLocal.buscarMetaDetalles(s, idMeta);
        } catch (Exception e) {
            throw e;
        } finally {
            Sesion.cerrarSession(s);
        }        
        return lista;
    }
    
    @Override
    public List<Ota_TableBeanBinding_Bienes_Servicios_Metas> buscarBienesServiciosMetas(Integer idProvincia, Integer idDistrito, Long idProyectoOtass) throws Exception { 
        List<Ota_TableBeanBinding_Bienes_Servicios_Metas> listaMetasBienesServicios = null;
        Session s = null;
        try {
            s = Sesion.getSesionComercial();
            listaMetasBienesServicios = otassDAOLocal.buscarBienesServiciosMetas(s, idProvincia, idDistrito, idProyectoOtass);
        } catch (Exception e) {
            throw e;
        } finally {
            Sesion.cerrarSession(s);
        }        
        return listaMetasBienesServicios;
    }
    
        @Override
    public List<Ota_TableBeanBinding_Bienes_Servicios_Meta_Detalle> buscarBienesServiciosMetaDetalles(Long idBienServicio) throws Exception {
        List<Ota_TableBeanBinding_Bienes_Servicios_Meta_Detalle> lista = null;
        Session s = null;
        try {
            s = Sesion.getSesionComercial();
            lista = otassDAOLocal.buscarBienesServiciosMetaDetalles(s, idBienServicio);
        } catch (Exception e) {
            throw e;
        } finally {
            Sesion.cerrarSession(s);
        }        
        return lista;
    }
    
    @Override
    public Ota_TableBeanBinding_Metas_Total buscarMetasTotal(Integer idProvincia, Integer idDistrito, Long idProyectoOtass) throws Exception {
        Ota_TableBeanBinding_Metas_Total ota_TableBeanBinding_Metas_Total = null;
        Session s = null;
        try {
            s = Sesion.getSesionComercial();
            ota_TableBeanBinding_Metas_Total = otassDAOLocal.buscarMetasTotal(s, idProvincia, idDistrito, idProyectoOtass);            
        } catch (Exception e) {
            throw e;
        } finally {
            Sesion.cerrarSession(s);
        }        
        return ota_TableBeanBinding_Metas_Total;
    }
    
    @Override
    public List<Ota_TableBeanBinding_Estadisticos_Estado_Situacional_Financiero_1> estadisticosEstadoSituacionalFinanciero1(Integer idProvincia, Integer idDistrito, Long idProyectoOtass) throws Exception {
        List<Ota_TableBeanBinding_Estadisticos_Estado_Situacional_Financiero_1> lista = null;
        Session s = null;
        try {
            s = Sesion.getSesionComercial();
            lista = otassDAOLocal.estadisticosEstadoSituacionalFinanciero1(s, idProvincia, idDistrito, idProyectoOtass);            
        } catch (Exception e) {
            throw e;
        } finally {
            Sesion.cerrarSession(s);
        }        
        return lista;
    }
    
    @Override
    public List<Ota_TableBeanBinding_Estadisticos_Estado_Situacional_Financiero_2> estadisticosEstadoSituacionalFinanciero2(Integer idProvincia, Integer idDistrito, Long idProyectoOtass) throws Exception {
        List<Ota_TableBeanBinding_Estadisticos_Estado_Situacional_Financiero_2> lista = null;
        Session s = null;
        try {
            s = Sesion.getSesionComercial();
            lista = otassDAOLocal.estadisticosEstadoSituacionalFinanciero2(s, idProvincia, idDistrito, idProyectoOtass);            
        } catch (Exception e) {
            throw e;
        } finally {
            Sesion.cerrarSession(s);
        }        
        return lista;
    }
    
    @Override
    public List<Ota_TableBeanBinding_Estadisticos_Estado_Situacional_Financiero_3> estadisticosEstadoSituacionalFinanciero3(Integer idProvincia, Integer idDistrito, Long idProyectoOtass) throws Exception {
        List<Ota_TableBeanBinding_Estadisticos_Estado_Situacional_Financiero_3> lista = null;
        Session s = null;
        try {
            s = Sesion.getSesionComercial();
            lista = otassDAOLocal.estadisticosEstadoSituacionalFinanciero3(s, idProvincia, idDistrito, idProyectoOtass);            
        } catch (Exception e) {
            throw e;
        } finally {
            Sesion.cerrarSession(s);
        }        
        return lista;
    }
    
    @Override    
    public TO_UserSistema buscarPersonaOtassParaRegistrarMeta(String dni) throws Exception {
        TO_UserSistema tO_UserSistema = null;
        Session s = null;
        try {
            s = Sesion.getSesionComercial();
            tO_UserSistema = otassDAOLocal.buscarUsuarioSisgeco(s, dni);
        } catch (Exception e) {
            throw e;
        } finally { 
            Sesion.cerrarSession(s);
        }
        return tO_UserSistema;
    }
   
    @Override    
    public Ota_TableBeanBinding_Meta_Detalle registrarActualizarMetaDetalle(String registrarActualizar, Long idMeta, Long idMetaDetalle, Integer metaFisica, Double metaFinanciera, Integer diasPlazo, Date fechaInicio, Date fechaFin) throws Exception{
        Ota_TableBeanBinding_Meta_Detalle ota_TableBeanBinding_Meta_Detalle = null;
        Transaction transaction = null;
        Session s = null;
        try {
            s = Sesion.getSesionComercial();
            transaction = s.beginTransaction();
            ota_TableBeanBinding_Meta_Detalle = otassDAOLocal.registrarActualizarMetaDetalle(s, registrarActualizar, idMeta, idMetaDetalle, metaFisica,  metaFinanciera, diasPlazo, fechaInicio, fechaFin);
            transaction.commit();
        } catch (Exception e) {
            if (transaction != null) transaction.rollback();            
            throw e;
        } finally {
            Sesion.cerrarSession(s);
        }
        return ota_TableBeanBinding_Meta_Detalle;
    }
        
    @Override
    public Ota_TableBeanBinding_Meta_Detalle buscarMetaDetalle(Long idMetaDetalle) throws Exception { 
        Ota_TableBeanBinding_Meta_Detalle ota_TableBeanBinding_Meta_Detalle = null;
        Session s = null;
        try {
            s = Sesion.getSesionComercial();
            ota_TableBeanBinding_Meta_Detalle = otassDAOLocal.buscarMetaDetalle(s, idMetaDetalle);
        } catch (Exception e) {
            throw e;
        } finally {
            Sesion.cerrarSession(s);
        }        
        return ota_TableBeanBinding_Meta_Detalle;
    }
    
    @Override
    public void eliminarMetaDetalle(Long idMetaDetalle) throws Exception{
        Transaction transaction = null;
        Session s = null;
        try {
            s = Sesion.getSesionComercial();
            transaction = s.beginTransaction();
            otassDAOLocal.eliminarMetaDetalle(s, idMetaDetalle);
            transaction.commit();
        } catch (Exception e) {
            if (transaction != null) transaction.rollback();            
            throw e;
        } finally {
            Sesion.cerrarSession(s);
        } 
    }
    
    public void registrarMetaPersonaOtass(String registrarActualizar, Long idProyectoOtassPersonal) throws Exception{
        Transaction transaction = null;
        Session s = null;
        try {
            s = Sesion.getSesionComercial();
            transaction = s.beginTransaction();
            otassDAOLocal.registrarMetaPersonaOtass(s, registrarActualizar, idProyectoOtassPersonal);
            transaction.commit();
        } catch (Exception e) {
            if (transaction != null) transaction.rollback();            
            throw e;
        } finally {
            Sesion.cerrarSession(s);
        } 
    }
        
    //=============== PADEON BASE ===============
    
    public Ota_TableBeanBinding_Padron registrarActualizarPadron(String registrarActualizar, Long idPadron, Long idProyectoOtassZonal, String idPersonaAsignada, String nombrePadron, JSONArray jsonArraySuministros) throws Exception {
        Ota_TableBeanBinding_Padron ota_TableBeanBinding_Padron = null;
        Transaction transaction = null;
        Session s = null;
        try {
            s = Sesion.getSesionComercial();
            transaction = s.beginTransaction();                       
            ota_TableBeanBinding_Padron = otassDAOLocal.registrarActualizarPadron(s, registrarActualizar, idPadron, idProyectoOtassZonal, idPersonaAsignada, nombrePadron, jsonArraySuministros);
            transaction.commit();
        } catch (Exception e) {
            if (transaction != null) transaction.rollback();            
            throw e;
        } finally {
            Sesion.cerrarSession(s);
        }
        return ota_TableBeanBinding_Padron;
    }
    
    @Override
    public Ota_TableBeanBinding_Padron buscarPadron(Long idProyectoOtass) throws Exception {
        Ota_TableBeanBinding_Padron Ota_TableBeanBinding_Padron = null;
        Session s = null;
        try {
            s = Sesion.getSesionComercial();  
            Ota_TableBeanBinding_Padron = otassDAOLocal.buscarPadron(s, idProyectoOtass);             
        } catch (Exception e) {
            throw e;
        } finally {
            Sesion.cerrarSession(s);
        }        
        return Ota_TableBeanBinding_Padron;
    }
    
    @Override
    public List<Ota_TableBeanBinding_Padron_Base> buscarPadronesBase(Integer idProvincia, Integer idDistrito, Long idProyectoOtass) throws Exception{            
        List<Ota_TableBeanBinding_Padron_Base> lista = null;
        Session s = null;
        try {
            s = Sesion.getSesionComercial();
            lista = otassDAOLocal.buscarPadronesBase(s, idProvincia, idDistrito, idProyectoOtass);
        } catch (Exception e) {
            throw e;
        } finally {
            Sesion.cerrarSession(s);
        }
        return lista;        
    }
    
    @Override
    public List<Ota_TableBeanBinding_Padron_Base_Detalle> buscarPadronBaseDetalles(Long idPadronBase) throws Exception {
        List<Ota_TableBeanBinding_Padron_Base_Detalle> lista = null;
        Session s = null;
        try {
            s = Sesion.getSesionComercial();
            lista = otassDAOLocal.buscarPadronBaseDetalles(s, idPadronBase);
        } catch (Exception e) {
            throw e;
        } finally {
            Sesion.cerrarSession(s);
        }
        return lista;        
    }
    @Override
    public List<Ota_TableBeanBinding_Padron> buscarPadrones(Integer idProvincia, Integer idDistrito, Long idProyectoOtass) throws Exception{            
        List<Ota_TableBeanBinding_Padron> lista = null;
        Session s = null;
        try {
            s = Sesion.getSesionComercial();
            lista = otassDAOLocal.buscarPadrones(s, idProvincia, idDistrito, idProyectoOtass);
        } catch (Exception e) {
            throw e;
        } finally {
            Sesion.cerrarSession(s);
        }
        return lista;        
    }
    
    @Override
    public List<Ota_TableBeanBinding_Padron_Detalle> buscarPadronDetalles(Long idPadron) throws Exception {
        List<Ota_TableBeanBinding_Padron_Detalle> lista = null;
        Session s = null;
        try {
            s = Sesion.getSesionComercial();
            lista = otassDAOLocal.buscarPadronDetalles(s, idPadron);
        } catch (Exception e) {
            throw e;
        } finally {
            Sesion.cerrarSession(s);
        }
        return lista;        
    }
    
    public List<Ota_TableBeanBinding_Excel> cargarArchivoExcelParaGenerarPatron(List<Long> listaSuministros) throws Exception {
        List<Ota_TableBeanBinding_Excel> lista = null;
        Session s = null;
        try {
            s = Sesion.getSesionComercial();
            lista = otassDAOLocal.cargarArchivoExcelParaGenerarPatron(s, listaSuministros);
        } catch (Exception e) {
            throw e;
        } finally {
            Sesion.cerrarSession(s);
        }
        return lista;        
    }
    
    public List<Ota_TableBeanBinding_Padron_Detalle_Asignado> buscarPadronDetalleAsignado(Long idProyectoOtass, String idPersona, String nombreCompleto) throws Exception {
        List<Ota_TableBeanBinding_Padron_Detalle_Asignado> lista = null;
        Session s = null;
        try {
            s = Sesion.getSesionComercial();
            lista = otassDAOLocal.buscarPadronDetalleAsignado(s, idProyectoOtass, idPersona, nombreCompleto);
        } catch (Exception e) {
            throw e;
        } finally {
            Sesion.cerrarSession(s);
        }
        return lista;        
    }
    
    
    
    //====== PROYECTO OTASS ====
    
    public Ota_TableBeanBinding_Proyecto_Otass registrarActualizarProyectoOtass(String registrarActualizar, Long idProyectoOtass, String nombreProyectoOtass, String abreviatura, String descripcion, String descripcionCorta) throws Exception {
        Ota_TableBeanBinding_Proyecto_Otass ota_TableBeanBinding_Proyecto_Otass = null;
        Transaction transaction = null;
        Session s = null;
        try {
            s = Sesion.getSesionComercial();
            transaction = s.beginTransaction();                       
            ota_TableBeanBinding_Proyecto_Otass = otassDAOLocal.registrarActualizarProyectoOtass(s, registrarActualizar, idProyectoOtass, nombreProyectoOtass, abreviatura, descripcion, descripcionCorta);
            transaction.commit();
        } catch (Exception e) {
            if (transaction != null) transaction.rollback();            
            throw e;
        } finally {
            Sesion.cerrarSession(s);
        }
        return ota_TableBeanBinding_Proyecto_Otass;
    }
    
    @Override
    public Ota_TableBeanBinding_Proyecto_Otass buscarProyectoOtass(Long idProyectoOtass) throws Exception{
        Ota_TableBeanBinding_Proyecto_Otass ota_TableBeanBinding_Proyecto_Otass = null;
        Session s = null;
        try {
            s = Sesion.getSesionComercial();  
            ota_TableBeanBinding_Proyecto_Otass = otassDAOLocal.buscarProyectoOtass(s, idProyectoOtass);             
        } catch (Exception e) {
            throw e;
        } finally {
            Sesion.cerrarSession(s);
        }        
        return ota_TableBeanBinding_Proyecto_Otass;
    }
    
    @Override
    public void eliminarProyectoOtass(Long idProyectoOtass) throws Exception{
        Transaction transaction = null;
        Session s = null;
        try {
            s = Sesion.getSesionComercial();
            transaction = s.beginTransaction();
            otassDAOLocal.eliminarProyectoOtass(s, idProyectoOtass);
            transaction.commit();
        } catch (Exception e) {
            if (transaction != null) transaction.rollback();            
            throw e;
        } finally {
            Sesion.cerrarSession(s);
        } 
    }
    
    //======= PROYECTO OTASS ZONAL =========
    
    public Ota_TableBeanBinding_Proyecto_Otass_Zonal registrarActualizarProyectoOtassZonal(String registrarActualizar, Long idProyectoOtassZonal, Long idProyectoOtass, Integer idProvincia, Integer idDistrito) throws Exception{
        Ota_TableBeanBinding_Proyecto_Otass_Zonal ota_TableBeanBinding_Proyecto_Otass_zonal = null;
        Transaction transaction = null;
        Session s = null;
        try {
            s = Sesion.getSesionComercial();
            transaction = s.beginTransaction();                       
            ota_TableBeanBinding_Proyecto_Otass_zonal = otassDAOLocal.registrarActualizarProyectoOtassZonal(s, registrarActualizar, idProyectoOtassZonal, idProyectoOtass, idProvincia, idDistrito);
            transaction.commit();
        } catch (Exception e) {
            if (transaction != null) transaction.rollback();            
            throw e;
        } finally {
            Sesion.cerrarSession(s);
        }
        return ota_TableBeanBinding_Proyecto_Otass_zonal;
    }
    
    @Override
    public Ota_TableBeanBinding_Proyecto_Otass_Zonal buscarProyectoOtassZonal(Long idProyectoOtassZonal) throws Exception{
        Ota_TableBeanBinding_Proyecto_Otass_Zonal ota_TableBeanBinding_Proyecto_Otass_Zonal = null;
        Session s = null;
        try {
            s = Sesion.getSesionComercial();  
            ota_TableBeanBinding_Proyecto_Otass_Zonal = otassDAOLocal.buscarProyectoOtassZonal(s, idProyectoOtassZonal);             
        } catch (Exception e) {
            throw e;
        } finally {
            Sesion.cerrarSession(s);
        }        
        return ota_TableBeanBinding_Proyecto_Otass_Zonal;
    }
    
    @Override
    public void eliminarProyectoOtassZonal(Long idProyectoOtassZonal) throws Exception{
        Transaction transaction = null;
        Session s = null;
        try {
            s = Sesion.getSesionComercial();
            transaction = s.beginTransaction();
            otassDAOLocal.eliminarProyectoOtassZonal(s, idProyectoOtassZonal);
            transaction.commit();
        } catch (Exception e) {
            if (transaction != null) transaction.rollback();            
            throw e;
        } finally {
            Sesion.cerrarSession(s);
        } 
    }
    
    //======= ACTIVIDADES OTASS =========
    
    @Override
    public List<TO_ObjetoTipo> buscarActividadesOtassParaAutoCom(Long idProyectoOtass) throws Exception{
        List<TO_ObjetoTipo> listaActividadesOtass = null;
        Session s = null;
        try {
            s = Sesion.getSesionComercial();  
            listaActividadesOtass = otassDAOLocal.buscarActividadesOtassParaAutoCom(s, idProyectoOtass);             
        } catch (Exception e) {
            throw e;
        } finally {
            Sesion.cerrarSession(s);
        }        
        return listaActividadesOtass;
    }

    
    //======================= REGISTRO LOGUEO APP ======================= 
    public void registrarAppInOut(String idPersona, String nombrePersona, String idTipoMovimientoT, String idCelular, String ipCelular, String modeloCelular, String versionSo, String observacion) throws Exception {                
        Transaction transaction = null;
        Session s = null;
        try {
            s = Sesion.getSesionComercial();
            transaction = s.beginTransaction();
            otassDAOLocal.registrarAppInOut(s, idPersona, nombrePersona, idTipoMovimientoT, idCelular, ipCelular, modeloCelular, versionSo, observacion);
            transaction.commit();
        } catch (Exception e) {
            if (transaction != null) transaction.rollback();            
            throw e;
        } finally {
            Sesion.cerrarSession(s);
        }        
    }
    
    //====== TProyectoOtassDocumentoSustento ====
    @Override
    public Ota_TableBeanBinding_Documento_Sustento registrarActualizarDocumentoSustento(String r, Long idDocumentoSustento, Integer idTipoDocumentoSustentoT, String codigoDocumentoSustento, Date fechaDocumentoSustento, Integer idTipoDocumentoOrigenT, String codigoDocumentoOrigen, Date fechaDocumentoOrigen, BigDecimal monto, String descripcion, MultipartFile archivo, Long idMetaDetalle, Long idBienServicioDetalle) throws Exception {
        Ota_TableBeanBinding_Documento_Sustento ota_TableBeanBinding_Documento_Sustento = null;
        Transaction transaction = null;
        Session s = null;
        try {
            s = Sesion.getSesionComercial();
            transaction = s.beginTransaction();
            ota_TableBeanBinding_Documento_Sustento = otassDAOLocal.registrarActualizarDocumentoSustento(s, r, idDocumentoSustento, idTipoDocumentoSustentoT, codigoDocumentoSustento, fechaDocumentoSustento, idTipoDocumentoOrigenT, codigoDocumentoOrigen, fechaDocumentoOrigen, monto, descripcion, archivo, idMetaDetalle, idBienServicioDetalle);
            transaction.commit();
        } catch (Exception e) {
            if (transaction != null) transaction.rollback();
            throw e;
        } finally {
            Sesion.cerrarSession(s);
        }
        return ota_TableBeanBinding_Documento_Sustento;
    }

    @Override
    public Ota_TableBeanBinding_Documento_Sustento buscarDocumentoSustento(Long idDocumentoSustento) throws Exception{
        Ota_TableBeanBinding_Documento_Sustento ota_TableBeanBinding_Documento_Sustento = null;
        Session s = null;
        try {
            s = Sesion.getSesionComercial();
            ota_TableBeanBinding_Documento_Sustento = otassDAOLocal.buscarDocumentoSustento(s, idDocumentoSustento);
        } catch (Exception e) {
            throw e;
        } finally {
            Sesion.cerrarSession(s);
        }
        return ota_TableBeanBinding_Documento_Sustento;
    }
    
    @Override
    public Ota_TableBeanBinding_Documento_Sustento buscarUltimoDocumentoSustento(Long idMetaDetalle, Long idBienServicioDetalle) throws Exception{
        Ota_TableBeanBinding_Documento_Sustento ota_TableBeanBinding_Documento_Sustento = null;
        Session s = null;
        try {
            s = Sesion.getSesionComercial();
            ota_TableBeanBinding_Documento_Sustento = otassDAOLocal.buscarUltimoDocumentoSustento(s, idMetaDetalle, idBienServicioDetalle);
        } catch (Exception e) {
            throw e;
        } finally {
            Sesion.cerrarSession(s);
        }
        return ota_TableBeanBinding_Documento_Sustento;
    }

    @Override
    public void eliminarDocumentoSustento(Long idDocumentoSustento) throws Exception{
        Transaction transaction = null;
        Session s = null;
        try {
            s = Sesion.getSesionComercial();
            transaction = s.beginTransaction();
            otassDAOLocal.eliminarDocumentoSustento(s, idDocumentoSustento);
            transaction.commit();
        } catch (Exception e) {
            if (transaction != null) transaction.rollback();
            throw e;
        } finally {
            Sesion.cerrarSession(s);
        }
    }
    
    //====== TProyectoOtassBienesServicios ====

    @Override
    public Ota_TableBeanBinding_Bienes_Servicios registrarActualizarBienesServicios(String registrarActualizar, Long idBienServicio, Integer idTipoBienServcioT, String d, Long idProyectoOtassZonal, Integer totalMetaFisica, Integer idUnidadMedidaMetaFisicaT, BigDecimal totalMetaFinanciera) throws Exception {
        Ota_TableBeanBinding_Bienes_Servicios ota_TableBeanBinding_Bienes_Servicios = null;
        Transaction transaction = null;
        Session s = null;
        try {
            s = Sesion.getSesionComercial();
            transaction = s.beginTransaction();
            
            
            ota_TableBeanBinding_Bienes_Servicios = otassDAOLocal.registrarActualizarBienesServicios(s, registrarActualizar, idBienServicio, idTipoBienServcioT, d, idProyectoOtassZonal, totalMetaFisica, idUnidadMedidaMetaFisicaT, totalMetaFinanciera);            
            transaction.commit();
        } catch (Exception e) {
            if (transaction != null) transaction.rollback();
            throw e;
        } finally {
            Sesion.cerrarSession(s);
        }
        return ota_TableBeanBinding_Bienes_Servicios;
    }

    @Override
    public Ota_TableBeanBinding_Bienes_Servicios buscarBienesServicios(Long idBienServicio) throws Exception{
        Ota_TableBeanBinding_Bienes_Servicios ota_TableBeanBinding_Bienes_Servicios = null;
        Session s = null;
        try {
            s = Sesion.getSesionComercial();
            ota_TableBeanBinding_Bienes_Servicios = otassDAOLocal.buscarBienesServicios(s, idBienServicio);
        } catch (Exception e) {
            throw e;
        } finally {
            Sesion.cerrarSession(s);
        }
        return ota_TableBeanBinding_Bienes_Servicios;
    }

    @Override
    public void eliminarBienesServicios(Long idBienServicio) throws Exception{
        Transaction transaction = null;
        Session s = null;
        try {
            s = Sesion.getSesionComercial();
            transaction = s.beginTransaction();
            otassDAOLocal.eliminarBienesServicios(s, idBienServicio);
            transaction.commit();
        } catch (Exception e) {
            if (transaction != null) transaction.rollback();
            throw e;
        } finally {
            Sesion.cerrarSession(s);
        }
    }
    
    //======= TbProyectoOtassBienesServiciosDetalle =======
    
    @Override    
    public Ota_TableBeanBinding_Bienes_Servicios_Meta_Detalle registrarActualizarBienesServiciosMetaDetalle(String registrarActualizar, Long idBienServicio, Long idBienServicioDetalle, String numDocumento, String nombreProveedor, Integer metaFisica, Double metaFinanciera, Integer diasPlazo, Date fechaInicio, Date fechaFin) throws Exception{
        Ota_TableBeanBinding_Bienes_Servicios_Meta_Detalle ota_TableBeanBinding_Bienes_Servicios_Meta_Detalle = null;
        Transaction transaction = null;
        Session s = null;
        try {
            s = Sesion.getSesionComercial();
            transaction = s.beginTransaction();
            ota_TableBeanBinding_Bienes_Servicios_Meta_Detalle = otassDAOLocal.registrarActualizarBienesServiciosMetaDetalle(s, registrarActualizar, idBienServicio, idBienServicioDetalle, numDocumento, nombreProveedor, metaFisica,  metaFinanciera, diasPlazo, fechaInicio, fechaFin);
            transaction.commit();
        } catch (Exception e) {
            if (transaction != null) transaction.rollback();            
            throw e;
        } finally {
            Sesion.cerrarSession(s);
        }
        return ota_TableBeanBinding_Bienes_Servicios_Meta_Detalle;
    }
    
    @Override
    public Ota_TableBeanBinding_Bienes_Servicios_Meta_Detalle buscarBienesServiciosMetaDetalle(Long idBienServicioDetalle) throws Exception { 
        Ota_TableBeanBinding_Bienes_Servicios_Meta_Detalle ota_TableBeanBinding_Bienes_Servicios_Meta_Detalle = null;
        Session s = null;
        try {
            s = Sesion.getSesionComercial();
            ota_TableBeanBinding_Bienes_Servicios_Meta_Detalle = otassDAOLocal.buscarBienesServiciosMetaDetalle(s, idBienServicioDetalle);
        } catch (Exception e) {
            throw e;
        } finally {
            Sesion.cerrarSession(s);
        }        
        return ota_TableBeanBinding_Bienes_Servicios_Meta_Detalle;
    }
    
    @Override
    public void eliminarBienesServiciosMetaDetalle(Long idBienServicioDetalle) throws Exception{
        Transaction transaction = null;
        Session s = null;
        try {
            s = Sesion.getSesionComercial();
            transaction = s.beginTransaction();
            otassDAOLocal.eliminarBienesServiciosMetaDetalle(s, idBienServicioDetalle);
            transaction.commit();
        } catch (Exception e) {
            if (transaction != null) transaction.rollback();            
            throw e;
        } finally {
            Sesion.cerrarSession(s);
        } 
    }
    
    //================= TbProyectoOtassLog ============================
    @Override
    public void registrarOtassLog(Integer idTipoLogT, String nombreOpcion, String nombreTabla, Long idTabla, String nombreFuncion, String valorAnterior, String valorActual, String url, String observacion, String idPersona, String nombrePersona) throws Exception{    
        Transaction transaction = null;
        Session s = null;
        try {
            s = Sesion.getSesionComercial();
            transaction = s.beginTransaction();
            otassDAOLocal.registrarOtassLog(s, idTipoLogT, nombreOpcion, nombreTabla, idTabla, nombreFuncion, valorAnterior, valorActual, url, observacion, idPersona, nombrePersona);
            transaction.commit();
        } catch (Exception e) {
            if (transaction != null) transaction.rollback();
            throw e;
        } finally {
            Sesion.cerrarSession(s);
        }
    }
    
    public String exportarArchivo(String idPersona, String nombreCompleto, Long idProyectoOtass, String nombreArchivo, MultipartFile archivo) throws Exception {
        String url = null;
        Transaction transaction = null;
        Session s = null;
        try {
            s = Sesion.getSesionComercial();
            transaction = s.beginTransaction();
            url = otassDAOLocal.exportarArchivo(s, idPersona, nombreCompleto, idProyectoOtass, nombreArchivo, archivo);
            transaction.commit();
        } catch (Exception e) {
            if (transaction != null) transaction.rollback();
            throw e;
        } finally {
            Sesion.cerrarSession(s);
        }
        return url;
    }
    
    //====== TProyectoOtassSaldo ====

    @Override
    public Ota_TableBeanBinding_Saldo registrarActualizarSaldo(String registrarActualizar, Long idSaldo, Integer idTipoSaldoT, Integer idTipoPersonalT, Integer idTipoBienServicioT, Long idProyectoOtassZonal, String descripcion, Integer totalMetaFisica, Integer idUnidadMedidaMetaFisicaT, BigDecimal totalMetaFinanciera) throws Exception {
        Ota_TableBeanBinding_Saldo ota_TableBeanBinding_Saldo = null;
        Transaction transaction = null;
        Session s = null;
        try {
            s = Sesion.getSesionComercial();
            transaction = s.beginTransaction();
            ota_TableBeanBinding_Saldo = otassDAOLocal.registrarActualizarSaldo(s, registrarActualizar, idSaldo, idTipoSaldoT, idTipoPersonalT, idTipoBienServicioT, idProyectoOtassZonal, descripcion, totalMetaFisica, idUnidadMedidaMetaFisicaT, totalMetaFinanciera);
            transaction.commit();
        } catch (Exception e) {
            if (transaction != null) transaction.rollback();
            throw e;
        } finally {
            Sesion.cerrarSession(s);
        }
        return ota_TableBeanBinding_Saldo;
    }
        
    @Override
    public List<Ota_TableBeanBinding_Saldo> buscarSaldos() throws Exception{
        List<Ota_TableBeanBinding_Saldo> lista_ota_TableBeanBinding_Saldo = null;
        Session s = null;
        try {
            s = Sesion.getSesionComercial();
            lista_ota_TableBeanBinding_Saldo = otassDAOLocal.buscarSaldos(s);
        } catch (Exception e) {
            throw e;
        } finally {
            Sesion.cerrarSession(s);
        }
        return lista_ota_TableBeanBinding_Saldo;
    }
    
    @Override
    public Ota_TableBeanBinding_Saldo buscarSaldo(Long idSaldo) throws Exception{
        Ota_TableBeanBinding_Saldo ota_TableBeanBinding_Saldo = null;
        Session s = null;
        try {
            s = Sesion.getSesionComercial();
            ota_TableBeanBinding_Saldo = otassDAOLocal.buscarSaldo(s, idSaldo);
        } catch (Exception e) {
            throw e;
        } finally {
            Sesion.cerrarSession(s);
        }
        return ota_TableBeanBinding_Saldo;
    }

    @Override
    public void eliminarSaldo(Long idSaldo) throws Exception{
        Transaction transaction = null;
        Session s = null;
        try {
            s = Sesion.getSesionComercial();
            transaction = s.beginTransaction();
            otassDAOLocal.eliminarSaldo(s, idSaldo);
            transaction.commit();
        } catch (Exception e) {
            if (transaction != null) transaction.rollback();
            throw e;
        } finally {
            Sesion.cerrarSession(s);
        }
    }

    
    // ========= INTERCENCION 5
    
    @Override
    public void registrarVisitaI5(TO_FichaCatastral_Otass toFichaCatastralOtass) throws Exception {
        Transaction transaction = null;
        Session s = null;
        try {
            s = Sesion.getSesionComercial();
            transaction = s.beginTransaction();
            otassDAOLocal.registrarVisitaI5(s, toFichaCatastralOtass);
            transaction.commit();
        } catch (Exception e) {
            if (transaction != null) transaction.rollback();            
            throw e;
        } finally {
            Sesion.cerrarSession(s);
        }        
    }
    
    @Override
    public Ota_TableBeanBinding_Documento_Sustento pruebaSubirArchivoObs(@RequestParam("archivo") MultipartFile archivo) throws IOException{
        Ota_TableBeanBinding_Documento_Sustento ota_TableBeanBinding_Documento_Sustento = otassDAOLocal.pruebaSubirArchivoObs(archivo);
        return ota_TableBeanBinding_Documento_Sustento;
    }
}
