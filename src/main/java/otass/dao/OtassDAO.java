/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package otass.dao;

import java.io.IOException;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Collection;
import java.util.Date;
import java.util.List;

import org.apache.commons.codec.binary.Base64;
import org.apache.commons.lang.SerializationUtils;
import org.apache.commons.lang.StringUtils;
import org.hibernate.Session;
import org.hibernate.type.StandardBasicTypes;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.multipart.MultipartFile;

import comercial.entity.TbDistrito;
import comercial.entity.TbProvincia;
import comercial.entity.TbSuministro;
import comercial.helper.BASE64DecodedMultipartFile;
import comercial.helper.Parametro;
import exceptions.ExceptionComercial;
import helper.Fecha;
import helper.Funciones;
import helper.Utiles_Convert_Entidad_TO;
import net.sf.json.JSONArray;
import net.sf.json.JSONObject;
import otass.entity.TbProyectoOtass;
import otass.entity.TbProyectoOtassActividad;
import otass.entity.TbProyectoOtassAppInOut;
import otass.entity.TbProyectoOtassBienesServicios;
import otass.entity.TbProyectoOtassBienesServiciosDetalle;
import otass.entity.TbProyectoOtassDocumentoSustento;
import otass.entity.TbProyectoOtassLog;
import otass.entity.TbProyectoOtassPadron;
import otass.entity.TbProyectoOtassPadronDetalle;
import otass.entity.TbProyectoOtassPadronDetalleVisita;
import otass.entity.TbProyectoOtassPadronDetalleVisitaDocumentosAdjuntos;
import otass.entity.TbProyectoOtassPersonal;
import otass.entity.TbProyectoOtassPersonalMeta;
import otass.entity.TbProyectoOtassPersonalMetaDetalle;
import otass.entity.TbProyectoOtassSaldo;
import otass.entity.TbProyectoOtassZonal;
import otass.pojo.Ota_TableBeanBinding_Bienes_Servicios;
import otass.pojo.Ota_TableBeanBinding_Bienes_Servicios_Meta_Detalle;
import otass.pojo.Ota_TableBeanBinding_Bienes_Servicios_Metas;
import otass.pojo.Ota_TableBeanBinding_Documento_Sustento;
import otass.pojo.Ota_TableBeanBinding_Estadisticos_Estado_Situacional_Financiero_1;
import otass.pojo.Ota_TableBeanBinding_Estadisticos_Estado_Situacional_Financiero_2;
import otass.pojo.Ota_TableBeanBinding_Estadisticos_Estado_Situacional_Financiero_3;
import otass.pojo.Ota_TableBeanBinding_Excel;
import otass.pojo.Ota_TableBeanBinding_Meta_Detalle;
import otass.pojo.Ota_TableBeanBinding_Metas;
import otass.pojo.Ota_TableBeanBinding_Metas_Total;
import otass.pojo.Ota_TableBeanBinding_Padron;
import otass.pojo.Ota_TableBeanBinding_Padron_Base;
import otass.pojo.Ota_TableBeanBinding_Padron_Base_Detalle;
import otass.pojo.Ota_TableBeanBinding_Padron_Detalle;
import otass.pojo.Ota_TableBeanBinding_Padron_Detalle_Asignado;
import otass.pojo.Ota_TableBeanBinding_Padron_Visitas;
import otass.pojo.Ota_TableBeanBinding_Personal;
import otass.pojo.Ota_TableBeanBinding_Proyecto_Otass;
import otass.pojo.Ota_TableBeanBinding_Proyecto_Otass_Zonal;
import otass.pojo.Ota_TableBeanBinding_Saldo;
import otass.pojo.TO_FichaCatastral_Otass;
import otass.pojo.TO_PersonaOtass;
import pojo.mac_TableBeanBinding_Consulta_Cuenta_Corriente_Detalle;
import seguridad.servicios.ServicioUsuario;
import servicio.AmazonClienteServicio;
import servicio.HuaweiClienteServicio;
import servicio.Listas;
import servicio.ServicioListas;
import servicio.ServicioParametros;
import sisgeco.mail.EnviaMail;
import sisgeco.seguridad.entity.TbUsuario;
import to.TO_ObjetoTipo;
import to.TO_SuministroDatos;
import to.TO_UserSistema;
import to.TO_UsuarioLogueadoOtass;

/**
 *
 * @author denyl
 */
@Repository
public class OtassDAO implements OtassDAOLocal {

	@Autowired
	private Listas listas;
	@Autowired
	private ServicioUsuario servicioUsuario;
	@Autowired
	private ServicioListas servicioListas;
	@Autowired
	private TbProyectoOtassPersonalMetaDetalleFacadeLocal tbProyectoOtassPersonalMetaDetalleFacadeLocal;
	@Autowired
	private ServicioParametros servicioParametros;
	@Autowired
	private AmazonClienteServicio amazonClienteServicio;
	@Autowired
	private HuaweiClienteServicio huaweiClienteServicio;
	@Autowired
	private EnviaMail mensajero;

	// ================ APP ===========================

	@Override
	public void appOtassTest(Session s, Long numInscripcion, String longitud, String latitud, String idPersona,
			String nombreCompleto, String observacion) throws Exception {

		TbProyectoOtassPadronDetalleVisita tbProyectoOtassPersonal = new TbProyectoOtassPadronDetalleVisita();
		Long idPadronDetalleVisita = Funciones.getSiguienteCorrelativoTabla(s, "TbProyectoOtassPadronDetalleVisita",
				"idPadronDetalleVisita");
		TbSuministro tbSuministro = (TbSuministro) s.get(TbSuministro.class, numInscripcion);
		tbProyectoOtassPersonal.setNumInscripcion(numInscripcion);
		tbProyectoOtassPersonal.setIdProvincia(tbSuministro.getIdProvincia());
		tbProyectoOtassPersonal.setIdDistrito(tbSuministro.getIdDistrito());
		tbProyectoOtassPersonal.setObservacion(observacion);
		tbProyectoOtassPersonal.setIdPadronDetalleVisita(idPadronDetalleVisita);
		tbProyectoOtassPersonal.setFechaVisita(Calendar.getInstance().getTime());
		tbProyectoOtassPersonal.setIdPersona(idPersona);
		tbProyectoOtassPersonal.setNombreCompleto(nombreCompleto);
		tbProyectoOtassPersonal.setLongitud(longitud);
		tbProyectoOtassPersonal.setLatitud(latitud);
		tbProyectoOtassPersonal.setTbProyectoOtassPadronDetalle(new TbProyectoOtassPadronDetalle(1L));
		s.persist(tbProyectoOtassPersonal);
		s.flush();
	}

	@Override
	public TO_UsuarioLogueadoOtass iniciarSesionSisgeco(Session s, String id, String contrasema, Long idProyectoOtass,
			String versionApp) throws Exception {
		// NO SE REGISTRA LOG PORQUE EN EL METODO DE REGISTRO DE LOG IN PUT SE REGISTRA
		TO_UsuarioLogueadoOtass tO_UsuarioLogueadoOtass = null;
		TbUsuario tbUsuario = servicioUsuario.getUsuario(id);
		if (servicioParametros.getParametro("MOTIVO_APP_SISGECO_OTASS_DESABILITADO").isEmpty())
			if (servicioParametros.getParametro("VERSION_APP_SISGECO_OTASS").equals(versionApp))
				if (tbUsuario != null)
					if (tbUsuario.getContrasena().trim().equals(Funciones.convierteToMD5(contrasema).trim()))
						if (!tbUsuario.getFlagSesionIniciada())
							if (tbUsuario.getFlagHabilitado()) {
								System.out.println("id: " + id);
								TbProyectoOtassPersonal tbProyectoOtassPersonal = s
										.createNamedQuery("TbProyectoOtassPersonal.findByIdPersonaByIdProyectoOtass",
												TbProyectoOtassPersonal.class)
										.setParameter("idPersona", id).setParameter("idProyectoOtass", idProyectoOtass)
										.uniqueResultOptional().orElse(null);
								if (tbProyectoOtassPersonal != null) {
									// if(tbProyectoOtassPersonal.getFlagHabiliatdo()){
									// List<TbProyectoOtassActividad> listaTbProyectoOtassActividad =
									// s.getNamedQuery("TbProyectoOtassActividad.findByIdProyectoOtass").setLong("idProyectoOtass",
									// tbProyectoOtassPersonal.getTbProyectoOtass().getIdProyectoOtass()).list();
									List<TO_ObjetoTipo> listaActividades = buscarActividadesOtassParaAutoCom(s,
											tbProyectoOtassPersonal.getTbProyectoOtass().getIdProyectoOtass());
									if (!listaActividades.isEmpty()) {
										List<TO_ObjetoTipo> listaEstadoVisita = Utiles_Convert_Entidad_TO
												.convierteObjetoTipoATO(this.servicioListas.getListaEstadoVisita());
										if (!listaEstadoVisita.isEmpty()) {
											List<TO_ObjetoTipo> listaAccionSugeridaRealizar = Utiles_Convert_Entidad_TO
													.convierteObjetoTipoATO(
															this.servicioListas.getlistaAccionSugeridaRealizar());
											if (!listaAccionSugeridaRealizar.isEmpty()) {
												List<TO_ObjetoTipo> listaRespuestaSuministroTieneAgua = Utiles_Convert_Entidad_TO
														.convierteObjetoTipoATO(this.servicioListas
																.getlistaRespuestaSuministroTieneAgua());
												if (!listaRespuestaSuministroTieneAgua.isEmpty()) {
													List<TO_ObjetoTipo> listaTipoDocumento = Utiles_Convert_Entidad_TO
															.convierteObjetoTipoATO(
																	servicioListas.getListaTipoDocumento());
													if (!listaTipoDocumento.isEmpty()) {
														String imagenInicial = servicioParametros
																.getParametro("IMAGEN_INICIAL_APP_SISGECO_OTASS");
														Integer numEdicionesPermitidas = Integer
																.parseInt(servicioParametros.getParametro(
																		"NUM_EDICIONES_PERMITIDAS_VISITAS_I3_APP"));
														tO_UsuarioLogueadoOtass = convierteTbUsuarioA_TO_UsuarioLogueadoOtass2(
																imagenInicial, numEdicionesPermitidas, tbUsuario,
																tbProyectoOtassPersonal, listaActividades,
																listaEstadoVisita, listaAccionSugeridaRealizar,
																listaRespuestaSuministroTieneAgua, listaTipoDocumento);
													}
												} else
													throw new ExceptionComercial(
															"NO HAY LISTA DE RESPUESTAS SI SUMINISTRO TIENE AGUA");
											} else
												throw new ExceptionComercial(
														"NO HAY LISTA DE ACCIONES SUGERIDAS A REALIZAR");
										} else
											throw new ExceptionComercial("NO HAY LISTA DE ESTADOS DE VISITA");
									} else
										throw new ExceptionComercial("NO HAY LISTA DE ACTIVIDADES");
									// } else throw new Exception("USUARIO OTASS DESHABILITADO");
								} else
									throw new ExceptionComercial("USUARIO NO ES PERSONAL DE OTASS");
							} else
								throw new ExceptionComercial("USUARIO DESHABILITADO");
						else
							throw new ExceptionComercial("USUARIO TIENE ABIERTA UNA SESIÓN");
					else
						throw new ExceptionComercial("CREDENCIALES INCORRECTAS");
				else
					throw new ExceptionComercial("LOGIN INCORRECTO");
			else
				throw new ExceptionComercial("APP DESACTUALIZADA. DESCARGUE AQUÍ LA ÚLTIMA VERSIÓN: "
						+ servicioParametros.getParametro("URL_DESCARGA_APP_SISGECO_OTASS"));
		else
			throw new ExceptionComercial(servicioParametros.getParametro("MOTIVO_APP_SISGECO_OTASS_DESABILITADO"));
		return tO_UsuarioLogueadoOtass;
	}

	private TO_UsuarioLogueadoOtass convierteTbUsuarioA_TO_UsuarioLogueadoOtass2(String imagenInicial,
			Integer numEdicionesPermitidas, TbUsuario tbUsuario, TbProyectoOtassPersonal tbProyectoOtassPersonal,
			List<TO_ObjetoTipo> listaActividades, List<TO_ObjetoTipo> listaEstadoVisita,
			List<TO_ObjetoTipo> listaAccionSugeridaRealizar, List<TO_ObjetoTipo> listaRespuestaSuministroTieneAgua,
			List<TO_ObjetoTipo> listaTipoDocumento) {

		TO_UsuarioLogueadoOtass tO_UsuarioLogueadoOtass = null;
		tO_UsuarioLogueadoOtass = new TO_UsuarioLogueadoOtass();
		tO_UsuarioLogueadoOtass.setIdUsuario(tbUsuario.getIdUsuario());
		tO_UsuarioLogueadoOtass.setNombreCompletoUsuario(tbUsuario.getNombreCompleto());
		tO_UsuarioLogueadoOtass.setIdTipoPersonalT(tbProyectoOtassPersonal.getIdTipoPersonalT());
		tO_UsuarioLogueadoOtass.setDesTipoPersonalT(tbProyectoOtassPersonal.getDesTipoPersonalT());
		tO_UsuarioLogueadoOtass
				.setIdProyectoOtassZonal(tbProyectoOtassPersonal.getTbProyectoOtassZonal().getIdProyectoOtassZonal());
		tO_UsuarioLogueadoOtass.setIdProyectoOtass(tbProyectoOtassPersonal.getTbProyectoOtass().getIdProyectoOtass());
		tO_UsuarioLogueadoOtass.setIdProvinciaProyectoOtassZonal(tbProyectoOtassPersonal.getIdProvincia());
		tO_UsuarioLogueadoOtass.setDesProvinciaProyectoOtassZonal(tbProyectoOtassPersonal.getDesProvincia());
		tO_UsuarioLogueadoOtass.setIdDistritoProyectoOtassZonal(tbProyectoOtassPersonal.getIdDistrito());
		tO_UsuarioLogueadoOtass.setDesDistritoProyectoOtassZonal(tbProyectoOtassPersonal.getDesDistrito());
		tO_UsuarioLogueadoOtass.setNombreProyectoOtass(tbProyectoOtassPersonal.getNombreProyectoOtass());
//        tO_UsuarioLogueadoOtass.setListaTbProyectoOtassActividad(listaTbProyectoOtassActividad);
		tO_UsuarioLogueadoOtass.setListaActividades(listaActividades);
		tO_UsuarioLogueadoOtass.setListaEstadoVisita(listaEstadoVisita);
		tO_UsuarioLogueadoOtass.setListaAccionSugeridaRealizar(listaAccionSugeridaRealizar);
		tO_UsuarioLogueadoOtass.setListaRespuestaSuministroTieneAgua(listaRespuestaSuministroTieneAgua);
		tO_UsuarioLogueadoOtass.setListaTipoDocumento(listaTipoDocumento);
		tO_UsuarioLogueadoOtass.setImagenInicial(imagenInicial);
		tO_UsuarioLogueadoOtass.setNumEdicionesPermitidas(numEdicionesPermitidas);
		return tO_UsuarioLogueadoOtass;
	}

	@Override
	public TO_SuministroDatos buscarSuministro(Session s, Long idProyectoOtass, Long numInscripcion, String idPersona,
			String nombreCompleto) throws Exception {

		String verificacionSuministroPadronI3 = servicioParametros.getParametro("VERIFICACION_SUMINISTRO_PADRON_I3");
		if (verificacionSuministroPadronI3.equals("t")) {
			String idPersonaDeshabilitarVerificacionSuministroPadronI3 = servicioParametros
					.getParametro("ID_PERSONA_DESHABILITAR_VERIFICACION_SUMINISTRO_PADRON_I3");
			if (idPersonaDeshabilitarVerificacionSuministroPadronI3 != null
					&& !idPersonaDeshabilitarVerificacionSuministroPadronI3.contains(idPersona)) {
				Boolean suministroEstaAsignadoAPersonaEnParon = s
						.createNativeQuery("SELECT * FROM f_verifica_sumistro_asignado_persona_i3(?, ?, ?)",
								Boolean.class)
						.setParameter(1, idProyectoOtass).setParameter(2, numInscripcion).setParameter(3, idPersona)
						.uniqueResultOptional().orElse(false);
				if (Boolean.FALSE == suministroEstaAsignadoAPersonaEnParon)
					throw new ExceptionComercial("SUMINISTRO NO ESTA ASIGNADO A USTED");
			}
		}
		TbSuministro tbSuministro = (TbSuministro) s.get(TbSuministro.class, numInscripcion);
		TbProvincia tbProvincia = listas.obtenerProvincia(tbSuministro.getIdProvincia());
		TbDistrito tbDistrito = listas.obtenerDistrito(tbSuministro.getIdProvincia(), tbSuministro.getIdDistrito());
		TO_SuministroDatos to_SuministroDatos = new TO_SuministroDatos();
		to_SuministroDatos.setNumInscripcion(tbSuministro.getNumInscripcion());
		to_SuministroDatos.setNombreCliente(tbSuministro.getNombreTitularSuministro());
		to_SuministroDatos.setDireccionPredio(tbSuministro.getDireccionPredio());
		to_SuministroDatos.setDesProvincia(tbProvincia.getDescripcionProvincia());
		to_SuministroDatos.setDesDistrito(tbDistrito.getDescripcionDistrito());
		to_SuministroDatos.setCodigoCatastral(tbSuministro.getIdProvincia() + "." + tbSuministro.getIdDistrito() + "."
				+ tbSuministro.getIdSector() + "." + tbSuministro.getIdManzana() + "." + tbSuministro.getLote() + "."
				+ tbSuministro.getSublote());
		to_SuministroDatos.setDesCategoria(tbSuministro.getDescCategoria());
		to_SuministroDatos.setDesCategoria(tbSuministro.getDescCategoria());
		Object sql1 = s.createNativeQuery("SELECT * from f_valor_ultima_lectura_suministro(?);", Object.class)
				.setParameter(1, tbSuministro.getNumInscripcion()).uniqueResultOptional().orElse(null);
		Integer valorUltimaLectura = sql1 == null ? null : Integer.parseInt(sql1.toString());
		Object sql2 = s.createNativeQuery("SELECT * from f_fecha_ultima_lectura_suministro(?);", Object.class)
				.setParameter(1, tbSuministro.getNumInscripcion()).uniqueResultOptional().orElse(null);
		String fechaUltimaLectura = sql2 == null ? null : sql2.toString();
		to_SuministroDatos.setValorUltimaLectura(valorUltimaLectura);
		to_SuministroDatos.setFechaUltimaLectura(fechaUltimaLectura);
		String desSituacionConaguaTMomentoVisita = s
				.createNativeQuery("SELECT * FROM f_des_situacion_conexion_agua_suministro(?)", String.class)
				.setParameter(1, numInscripcion).uniqueResultOptional().orElse(null);

		Integer numMesesDeudaMomentoVisita = s
				.createNativeQuery("SELECT * FROM f_meses_deuda_suministro_para_corte(?)", Integer.class)
				.setParameter(1, numInscripcion).uniqueResultOptional().orElse(null);
		BigDecimal montoDeudaMomentoVisita = s
				.createNativeQuery("SELECT * FROM f_deuda_suministro_cobranza(?)", BigDecimal.class)
				.setParameter(1, numInscripcion).uniqueResultOptional().orElse(null);
		BigDecimal saldoCtaCteMomentoVisita = s
				.createNativeQuery("SELECT * FROM f_saldo_cta_cte_suministro(?)", BigDecimal.class)
				.setParameter(1, numInscripcion).uniqueResultOptional().orElse(null);
		to_SuministroDatos.setDesSituacionConaguaT(desSituacionConaguaTMomentoVisita);
		to_SuministroDatos.setNumMesesDeuda(numMesesDeudaMomentoVisita);
		to_SuministroDatos.setMontoDeuda(montoDeudaMomentoVisita);
		to_SuministroDatos.setSaldoCtaCte(saldoCtaCteMomentoVisita);
		registrarOtassLog(s, Parametro.idTipoLog_CONSULTAR.getInteger(), "APP", null, null,
				"buscarSuministro(" + numInscripcion + ")", null, null, null, null, idPersona, nombreCompleto);
		return to_SuministroDatos;
	}

	@Override
	public List<Ota_TableBeanBinding_Padron_Visitas> buscarPadronVisitaAvancePorIdPersona(Session s, String idPersona,
			String nombreCompleto, Long idProyectoOtass, Boolean flagAnulado) throws Exception {
		List<Ota_TableBeanBinding_Padron_Visitas> listTbProyectoOtassPadronDetalleVisita = s
				.createNamedQuery("Ota_TableBeanBinding_Padron_Visita.sp_ota_visitas_avance_id_persona",
						Ota_TableBeanBinding_Padron_Visitas.class)
				.setParameter(1, idPersona).setParameter(2, idProyectoOtass).setParameter(3, flagAnulado)
				.getResultList();

		registrarOtassLog(s, Parametro.idTipoLog_CONSULTAR.getInteger(), "APP", null, null,
				"sp_ota_visitas_avance_id_persona(" + idPersona + ")", null, null, null, null, idPersona,
				nombreCompleto);
		return listTbProyectoOtassPadronDetalleVisita;
	}

	// ====== TbProyectoOtassPadronDetalleVisita

	@Override
	public void registrarVisitaProyectoOtass(Session s, Long numInscripcion, String longitud, String latitud,
			String idPersona, String nombreCompleto, Long idProyectoOtass, Long idProyectoOtassZonal,
			Integer idActividad, Integer idEstadoVisitaT, Integer lectura, Long numNotificacion, Long numCompromisoPago,
			Boolean flagUsoQr, String observacion, List<String> listaFotos) throws Exception {
		System.out.println("registrarVisitaProyectoOtass =================");
		TbProyectoOtassPadronDetalleVisita tbProyectoOtassPadronDetalleVisita = new TbProyectoOtassPadronDetalleVisita();
		Long idPadronDetalleVisita = Funciones.getSiguienteCorrelativoTabla(s, "TbProyectoOtassPadronDetalleVisita",
				"idPadronDetalleVisita");
		TbSuministro tbSuministro = (TbSuministro) s.get(TbSuministro.class, numInscripcion);
		TbProyectoOtassActividad tbProyectoOtassActividad = (TbProyectoOtassActividad) s
				.get(TbProyectoOtassActividad.class, idActividad);
		tbProyectoOtassPadronDetalleVisita.setIdPadronDetalleVisita(idPadronDetalleVisita);
		tbProyectoOtassPadronDetalleVisita.setNumInscripcion(numInscripcion);
		tbProyectoOtassPadronDetalleVisita.setIdProvincia(tbSuministro.getIdProvincia());
		tbProyectoOtassPadronDetalleVisita.setIdDistrito(tbSuministro.getIdDistrito());
		tbProyectoOtassPadronDetalleVisita.setTbProyectoOtassActividad(tbProyectoOtassActividad);
		tbProyectoOtassPadronDetalleVisita.setDesActividad(tbProyectoOtassActividad.getDescripcion());
		tbProyectoOtassPadronDetalleVisita.setIdEstadoVisitaT(idEstadoVisitaT);
		tbProyectoOtassPadronDetalleVisita.setDesEstadoVisitaT(
				ServicioListas.descripcionIdObjetoTipo(servicioListas.getListaEstadoVisita(), idEstadoVisitaT));
		tbProyectoOtassPadronDetalleVisita.setObservacion(observacion);
		tbProyectoOtassPadronDetalleVisita.setFechaVisita(Calendar.getInstance().getTime());
		tbProyectoOtassPadronDetalleVisita.setFechaRegistro(Calendar.getInstance().getTime());
		tbProyectoOtassPadronDetalleVisita.setIdPersona(idPersona);
		tbProyectoOtassPadronDetalleVisita.setNombreCompleto(nombreCompleto);
		tbProyectoOtassPadronDetalleVisita.setLongitud(longitud);
		tbProyectoOtassPadronDetalleVisita.setLatitud(latitud);
//        tbProyectoOtassPadronDetalleVisita.setUrls(urls);
		tbProyectoOtassPadronDetalleVisita.setLectura(lectura);
		tbProyectoOtassPadronDetalleVisita.setFlagUsoQr(flagUsoQr);
		tbProyectoOtassPadronDetalleVisita.setObservacion(observacion);
		tbProyectoOtassPadronDetalleVisita.setTbProyectoOtass(new TbProyectoOtass(idProyectoOtass));
		tbProyectoOtassPadronDetalleVisita.setTbProyectoOtassZonal(new TbProyectoOtassZonal(idProyectoOtassZonal));
		s.save(tbProyectoOtassPadronDetalleVisita);

		String urls = "";
		System.out.println("listaFotos.size(): " + listaFotos.size());
		if (listaFotos.size() > 0) {
			for (String foto : listaFotos) {
				MultipartFile multipartFile = obtenerMultipartFileDesdeBase64(foto, numInscripcion);
				String url = huaweiClienteServicio.uploadFileTos3bucketOtassIntervencionesIntervencion3(multipartFile);
				System.out.println("URL. " + url);
				urls = url + ",";
				TbProyectoOtassPadronDetalleVisitaDocumentosAdjuntos tbProyectoOtassPadronDetalleVisitaDocumentosAdjuntos = new TbProyectoOtassPadronDetalleVisitaDocumentosAdjuntos();
				Long idDocumentoAdjunto = Funciones.getSiguienteCorrelativoTabla(s,
						"TbProyectoOtassPadronDetalleVisitaDocumentosAdjuntos", "idDocumentoAdjunto");
				System.out.println("idDocumentoAdjunto: " + idDocumentoAdjunto);
				tbProyectoOtassPadronDetalleVisitaDocumentosAdjuntos.setIdDocumentoAdjunto(idDocumentoAdjunto);
				tbProyectoOtassPadronDetalleVisitaDocumentosAdjuntos
						.setTbProyectoOtassPadronDetalleVisita(tbProyectoOtassPadronDetalleVisita);
				tbProyectoOtassPadronDetalleVisitaDocumentosAdjuntos.setIdTipoDocumentoAdjuntoT("1");
				tbProyectoOtassPadronDetalleVisitaDocumentosAdjuntos.setDesTipoDocumentoAdjuntoT("FOTOGRAFIA");
				tbProyectoOtassPadronDetalleVisitaDocumentosAdjuntos.setUrl(url);
				tbProyectoOtassPadronDetalleVisitaDocumentosAdjuntos.setContentType(multipartFile.getContentType());
				tbProyectoOtassPadronDetalleVisitaDocumentosAdjuntos.setExtension("jpeg");
				tbProyectoOtassPadronDetalleVisitaDocumentosAdjuntos.setNombreArchivo(multipartFile.getName());
				tbProyectoOtassPadronDetalleVisitaDocumentosAdjuntos.setNumInscripcion(numInscripcion);
				s.persist(tbProyectoOtassPadronDetalleVisitaDocumentosAdjuntos);
			}
		}
		System.out.println("URLS. " + urls);
		tbProyectoOtassPadronDetalleVisita.setUrls(urls);
		tbProyectoOtassPadronDetalleVisita.setNumDocumentosAdjuntos(listaFotos.size());
		s.flush();
		registrarOtassLog(s, Parametro.idTipoLog_REGISTRAR.getInteger(), "APP",
				"tb_proyecto_otass_padron_detalle_visita",
				tbProyectoOtassPadronDetalleVisita.getIdPadronDetalleVisita(), null, null,
				tbProyectoOtassPadronDetalleVisita.toString(), null, null, idPersona, nombreCompleto);
	}

	@Override
	public void registrarVisitaI3(Session s, String versionApp, String idTipoOperacionFormularioT,
			Long idPadronDetalleVisita, Long numInscripcion, String longitud, String latitud, String idPersona,
			String nombreCompleto, Long idProyectoOtass, Long idProyectoOtassZonal, Integer idActividad,
			Integer idEstadoVisitaT, Integer idAccionSugeridaRealizarT, String idPersonaGasfitero,
			Integer idRespuestaSuministroTieneAguaT, Integer lectura, String numNotificacion, Long numCompromisoPago,
			Long numPapeleta, String idTipoDocumentoResponsablePredioT, String numDocumentoResponsablePredio,
			String nombreCompletoResponsablePredio, String numCelulaResponsablePredio, String emailResponsablePredio,
			Boolean flagUsoQr, String observacion, List<MultipartFile> listaFotos) throws Exception {
		System.out.println("registrarVisitaProyectoOtass =================");
		if (!servicioParametros.getParametro("VERSION_APP_SISGECO_OTASS").equals(versionApp))
			throw new ExceptionComercial("APP DESACTUALIZADA. INSTALE LA VERSION MAS RECIENTE");

		TbProyectoOtassPadronDetalleVisita padron1 = new TbProyectoOtassPadronDetalleVisita(Funciones
				.getSiguienteCorrelativoTabla(s, "TbProyectoOtassPadronDetalleVisita", "idPadronDetalleVisita"));
		TbProyectoOtassPadronDetalleVisita padron2 = s
				.createNamedQuery("TbProyectoOtassPadronDetalleVisita.findByIdPadronDetalleVisita",
						TbProyectoOtassPadronDetalleVisita.class)
				.setParameter("idPadronDetalleVisita", idPadronDetalleVisita).uniqueResultOptional().orElse(null);

		TbProyectoOtassPadronDetalleVisita tbProyectoOtassPadronDetalleVisita = (idTipoOperacionFormularioT.equals("1"))
				? padron1
				: padron2;

		TbProyectoOtassPadronDetalleVisita tbProyectoOtassPadronDetalleVisitaAnterior = (TbProyectoOtassPadronDetalleVisita) SerializationUtils
				.clone(tbProyectoOtassPadronDetalleVisita);

		if (idTipoOperacionFormularioT.equals("1")) { // REGISTRAR
			System.out.println("REGISTRAR");
			// TbProyectoOtassPadronDetalleVisita tbProyectoOtassPadronDetalleVisita = new
			// TbProyectoOtassPadronDetalleVisita();
			// Long idPadronDetalleVisita = Funciones.getSiguienteCorrelativoTabla(s,
			// "TbProyectoOtassPadronDetalleVisita", "idPadronDetalleVisita");
			TbSuministro tbSuministro = (TbSuministro) s.get(TbSuministro.class, numInscripcion);
			TbProyectoOtassActividad tbProyectoOtassActividad = (TbProyectoOtassActividad) s
					.get(TbProyectoOtassActividad.class, idActividad);
			String idSituacionConaguaTMomentoVisita = s
					.createNativeQuery("SELECT * FROM f_id_situacion_conexion_agua_suministro(?)", String.class)
					.setParameter(1, numInscripcion).uniqueResultOptional().orElse(null);
			String desSituacionConaguaTMomentoVisita = s
					.createNativeQuery("SELECT * FROM f_des_situacion_conexion_agua_suministro(?)", String.class)
					.setParameter(1, numInscripcion).uniqueResultOptional().orElse(null);
			Integer numMesesDeudaMomentoVisita = s
					.createNativeQuery("SELECT * FROM f_meses_deuda_suministro_para_corte(?)", Integer.class)
					.setParameter(1, numInscripcion).uniqueResultOptional().orElse(null);
			BigDecimal montoDeudaMomentoVisita = s
					.createNativeQuery("SELECT * FROM f_deuda_suministro_cobranza(?)", BigDecimal.class)
					.setParameter(1, numInscripcion).uniqueResultOptional().orElse(null);
			BigDecimal saldoCtaCteMomentoVisita = s
					.createNativeQuery("SELECT * FROM f_saldo_cta_cte_suministro(?)", BigDecimal.class)
					.setParameter(1, numInscripcion).uniqueResultOptional().orElse(null);
			String desEstadoVisitaT = ServicioListas.descripcionIdObjetoTipo(servicioListas.getListaEstadoVisita(),
					idEstadoVisitaT);
//            tbProyectoOtassPadronDetalleVisita.setIdPadronDetalleVisita(idPadronDetalleVisita);
			tbProyectoOtassPadronDetalleVisita.setNumInscripcion(numInscripcion);
			tbProyectoOtassPadronDetalleVisita.setIdProvincia(tbSuministro.getIdProvincia());
			tbProyectoOtassPadronDetalleVisita.setIdDistrito(tbSuministro.getIdDistrito());
			tbProyectoOtassPadronDetalleVisita.setTbProyectoOtassActividad(tbProyectoOtassActividad);
			tbProyectoOtassPadronDetalleVisita.setDesActividad(tbProyectoOtassActividad.getDescripcion());
			tbProyectoOtassPadronDetalleVisita.setIdEstadoVisitaT(idEstadoVisitaT);
			tbProyectoOtassPadronDetalleVisita.setDesEstadoVisitaT(desEstadoVisitaT);
			tbProyectoOtassPadronDetalleVisita.setIdAccionSugeridaRealizarT(idAccionSugeridaRealizarT);
			tbProyectoOtassPadronDetalleVisita.setDesAccionSugeridaRealizarT(ServicioListas.descripcionIdObjetoTipo(
					servicioListas.getlistaAccionSugeridaRealizar(), idAccionSugeridaRealizarT));
			tbProyectoOtassPadronDetalleVisita.setIdPersonaGasfitero(idPersonaGasfitero);
			tbProyectoOtassPadronDetalleVisita.setIdRespuestaSuministroTieneAguaT(idRespuestaSuministroTieneAguaT);
			tbProyectoOtassPadronDetalleVisita.setDesRespuestaSuministroTieneAguaT(
					ServicioListas.descripcionIdObjetoTipo(servicioListas.getlistaRespuestaSuministroTieneAgua(),
							idRespuestaSuministroTieneAguaT));
			tbProyectoOtassPadronDetalleVisita.setObservacion(observacion);
			tbProyectoOtassPadronDetalleVisita.setFechaVisita(Calendar.getInstance().getTime());
			tbProyectoOtassPadronDetalleVisita.setFechaRegistro(Calendar.getInstance().getTime());
			tbProyectoOtassPadronDetalleVisita.setIdPersona(idPersona);
			tbProyectoOtassPadronDetalleVisita.setNombreCompleto(nombreCompleto);
			tbProyectoOtassPadronDetalleVisita.setLongitud(longitud);
			tbProyectoOtassPadronDetalleVisita.setLatitud(latitud);
			tbProyectoOtassPadronDetalleVisita.setLectura(lectura);
			tbProyectoOtassPadronDetalleVisita.setNumNotificacion(numNotificacion);
			tbProyectoOtassPadronDetalleVisita.setNumCompromisoPago(numCompromisoPago);
			tbProyectoOtassPadronDetalleVisita.setNumPapeleta(numPapeleta);
			tbProyectoOtassPadronDetalleVisita.setIdTipoDocumentoResponsablePredioT(idTipoDocumentoResponsablePredioT);
			tbProyectoOtassPadronDetalleVisita.setNumDocumentoResponsablePredio(numDocumentoResponsablePredio);
			tbProyectoOtassPadronDetalleVisita.setNombreCompletoResponsablePredio(nombreCompletoResponsablePredio);
			tbProyectoOtassPadronDetalleVisita.setNumCelularResponsablePredio(numCelulaResponsablePredio);
			tbProyectoOtassPadronDetalleVisita.setEmailResponsablePredio(emailResponsablePredio);
			tbProyectoOtassPadronDetalleVisita.setFlagUsoQr(flagUsoQr);
			tbProyectoOtassPadronDetalleVisita.setObservacion(observacion);
			tbProyectoOtassPadronDetalleVisita.setIdSituacionConaguaTMomentoVisita(idSituacionConaguaTMomentoVisita);
			tbProyectoOtassPadronDetalleVisita.setDesSituacionConaguaTMomentoVisita(desSituacionConaguaTMomentoVisita);
			tbProyectoOtassPadronDetalleVisita.setNumMesesDeudaMomentoVisita(numMesesDeudaMomentoVisita);
			tbProyectoOtassPadronDetalleVisita.setMontoDeudaMomentoVisita(montoDeudaMomentoVisita);
			tbProyectoOtassPadronDetalleVisita.setSaldoCtaCteMomentoVisita(saldoCtaCteMomentoVisita);
			tbProyectoOtassPadronDetalleVisita.setFlagAnulado(Boolean.FALSE);
			tbProyectoOtassPadronDetalleVisita.setNumEdiciones(0);
			tbProyectoOtassPadronDetalleVisita.setTbProyectoOtass(new TbProyectoOtass(idProyectoOtass));
			tbProyectoOtassPadronDetalleVisita.setTbProyectoOtassZonal(new TbProyectoOtassZonal(idProyectoOtassZonal));
			s.save(tbProyectoOtassPadronDetalleVisita);

			String urls = "";
			System.out.println("listaFotos.size(): " + listaFotos.size());
			Integer cantidadFotos = 0;
			if (listaFotos.size() > 0) {
				for (MultipartFile foto : listaFotos) {
					if (foto.getOriginalFilename().trim().length() > 0) {
						System.out.println("(foto != null)");
						String url = huaweiClienteServicio.uploadFileTos3bucketOtassIntervencionesIntervencion3(foto,
								numInscripcion + "_" + idPersona + "_" + foto.getOriginalFilename());
						urls = urls + url + ",";
						// System.out.println("URL: " + url);
						TbProyectoOtassPadronDetalleVisitaDocumentosAdjuntos tbProyectoOtassPadronDetalleVisitaDocumentosAdjuntos = new TbProyectoOtassPadronDetalleVisitaDocumentosAdjuntos();
						Long idDocumentoAdjunto = Funciones.getSiguienteCorrelativoTabla(s,
								"TbProyectoOtassPadronDetalleVisitaDocumentosAdjuntos", "idDocumentoAdjunto");
						System.out.println("idDocumentoAdjunto: " + idDocumentoAdjunto);
						tbProyectoOtassPadronDetalleVisitaDocumentosAdjuntos.setIdDocumentoAdjunto(idDocumentoAdjunto);
						tbProyectoOtassPadronDetalleVisitaDocumentosAdjuntos
								.setTbProyectoOtassPadronDetalleVisita(tbProyectoOtassPadronDetalleVisita);
						tbProyectoOtassPadronDetalleVisitaDocumentosAdjuntos.setIdTipoDocumentoAdjuntoT("1");
						tbProyectoOtassPadronDetalleVisitaDocumentosAdjuntos.setDesTipoDocumentoAdjuntoT("FOTOGRAFIA");
						tbProyectoOtassPadronDetalleVisitaDocumentosAdjuntos.setUrl(url);
						tbProyectoOtassPadronDetalleVisitaDocumentosAdjuntos.setContentType(foto.getContentType());
						tbProyectoOtassPadronDetalleVisitaDocumentosAdjuntos.setExtension(foto.getOriginalFilename()
								.split("\\.")[(foto.getOriginalFilename().split("\\.").length - 1)]);
						tbProyectoOtassPadronDetalleVisitaDocumentosAdjuntos
								.setNombreArchivo(foto.getOriginalFilename());
						tbProyectoOtassPadronDetalleVisitaDocumentosAdjuntos.setNumInscripcion(numInscripcion);
						s.persist(tbProyectoOtassPadronDetalleVisitaDocumentosAdjuntos);
						cantidadFotos++;
					}
				}
			}
			// System.out.println("urls. " + urls);
			tbProyectoOtassPadronDetalleVisita.setUrls(urls.length() > 0 ? urls.substring(0, urls.length() - 1) : urls);
			tbProyectoOtassPadronDetalleVisita.setNumDocumentosAdjuntos(cantidadFotos);
			s.flush();
			System.out.println("SE_REGISTRO_VISITA: " + numInscripcion);
			registrarOtassLog(s, Parametro.idTipoLog_REGISTRAR.getInteger(), "APP",
					"tb_proyecto_otass_padron_detalle_visita",
					tbProyectoOtassPadronDetalleVisita.getIdPadronDetalleVisita(), null, null,
					tbProyectoOtassPadronDetalleVisita.toString(), null, null, idPersona, nombreCompleto);

			// ENVIAR CORREO SI HAY CORTE O REAPERTURA

			if (idActividad >= 9 && idActividad <= 14) {
				if (idEstadoVisitaT >= 1 && idEstadoVisitaT <= 3) {
					String descripcionActividad = tbProyectoOtassActividad.getDescripcion();
					String provincia = servicioUsuario.getDescripcionProvincia(tbSuministro.getIdProvincia());
					String distrito = servicioUsuario.getDescripcionDistrito(tbSuministro.getIdProvincia(),
							tbSuministro.getIdDistrito());
					String asuntoCorreo = "I3 OTASS: REGISTRO DE " + descripcionActividad + " A SUMINISTRO "
							+ numInscripcion + " (" + provincia + " - " + distrito + ")";
					String emailCobranzaZonal = servicioUsuario.getEmailCobranzaZonal(tbSuministro.getIdProvincia());
					String mensaje = "Se le informa que se ha registrado la actividad: " + descripcionActividad
							+ " con estado: " + desEstadoVisitaT
							+ ", por parte del personal de OTASS de la intervención 3: " + nombreCompleto
							+ " al suministro " + numInscripcion;
					if (!mensajero.sendEmail(emailCobranzaZonal, asuntoCorreo, mensaje, null, null, null, null))
						throw new ExceptionComercial("OCURRIÓ UN PROBLEMA AL ENVIAR CORREO");
					registrarOtassLog(s, Parametro.idTipoLog_EMAIL.getInteger(), "APP",
							"tb_proyecto_otass_padron_detalle_visita",
							tbProyectoOtassPadronDetalleVisita.getIdPadronDetalleVisita(), null, null, null, null,
							"INFORMAR: " + descripcionActividad, idPersona, nombreCompleto);
				}
			}
		} else { // EDITAR SOLO FOTOS

			System.out.println("ACTUALIZAR");

			String urlsActual = tbProyectoOtassPadronDetalleVisita.getUrls();
			Integer cantidadFotosActual = tbProyectoOtassPadronDetalleVisita.getNumDocumentosAdjuntos();
			Integer numEdiciones = tbProyectoOtassPadronDetalleVisita.getNumEdiciones();
			System.out.println("numEdiciones:: " + numEdiciones);
			String urls = "";
			System.out.println("listaFotos.size(): " + listaFotos.size());
			Integer cantidadFotos = 0;
			if (listaFotos.size() > 0) {
				for (MultipartFile foto : listaFotos) {
					if (foto.getOriginalFilename().trim().length() > 0) {
						System.out.println("(foto != null)");
						String url = huaweiClienteServicio.uploadFileTos3bucketOtassIntervencionesIntervencion3(foto,
								numInscripcion + "_" + idPersona + "_" + foto.getOriginalFilename());
						urls = urls + url + ",";
						// System.out.println("URL: " + url);
						TbProyectoOtassPadronDetalleVisitaDocumentosAdjuntos tbProyectoOtassPadronDetalleVisitaDocumentosAdjuntos = new TbProyectoOtassPadronDetalleVisitaDocumentosAdjuntos();
						Long idDocumentoAdjunto = Funciones.getSiguienteCorrelativoTabla(s,
								"TbProyectoOtassPadronDetalleVisitaDocumentosAdjuntos", "idDocumentoAdjunto");
						System.out.println("idDocumentoAdjunto: " + idDocumentoAdjunto);
						tbProyectoOtassPadronDetalleVisitaDocumentosAdjuntos.setIdDocumentoAdjunto(idDocumentoAdjunto);
						tbProyectoOtassPadronDetalleVisitaDocumentosAdjuntos
								.setTbProyectoOtassPadronDetalleVisita(tbProyectoOtassPadronDetalleVisita);
						tbProyectoOtassPadronDetalleVisitaDocumentosAdjuntos.setIdTipoDocumentoAdjuntoT("1");
						tbProyectoOtassPadronDetalleVisitaDocumentosAdjuntos.setDesTipoDocumentoAdjuntoT("FOTOGRAFIA");
						tbProyectoOtassPadronDetalleVisitaDocumentosAdjuntos.setUrl(url);
						tbProyectoOtassPadronDetalleVisitaDocumentosAdjuntos.setContentType(foto.getContentType());
						tbProyectoOtassPadronDetalleVisitaDocumentosAdjuntos.setExtension(foto.getOriginalFilename()
								.split("\\.")[(foto.getOriginalFilename().split("\\.").length - 1)]);
						tbProyectoOtassPadronDetalleVisitaDocumentosAdjuntos
								.setNombreArchivo(foto.getOriginalFilename());
						tbProyectoOtassPadronDetalleVisitaDocumentosAdjuntos.setNumInscripcion(numInscripcion);
						s.persist(tbProyectoOtassPadronDetalleVisitaDocumentosAdjuntos);
						cantidadFotos++;
					}
				}
			}
			// System.out.println("urls. " + urls);
			if (urls.length() > 0) {
				tbProyectoOtassPadronDetalleVisita.setUrls((urlsActual.trim().length() > 0 ? urlsActual + "," : "")
						+ urls.substring(0, urls.length() - 1));
				tbProyectoOtassPadronDetalleVisita.setNumDocumentosAdjuntos(cantidadFotosActual + cantidadFotos);

				tbProyectoOtassPadronDetalleVisita.setFechaEdicionUltima(Calendar.getInstance().getTime());
				tbProyectoOtassPadronDetalleVisita.setIdPersonaEdicionUltima(idPersona);
				tbProyectoOtassPadronDetalleVisita.setNumEdiciones(++numEdiciones);
				System.out.println("tbProyectoOtassPadronDetalleVisita.getNumEdiciones: "
						+ tbProyectoOtassPadronDetalleVisita.getNumEdiciones());

				s.flush();
			}

			System.out.println("SE_ACTUALIO_VISITA: " + numInscripcion);
			registrarOtassLog(s, Parametro.idTipoLog_ACTUALIZAR.getInteger(), "APP",
					"tb_proyecto_otass_padron_detalle_visita",
					tbProyectoOtassPadronDetalleVisita.getIdPadronDetalleVisita(), null,
					tbProyectoOtassPadronDetalleVisitaAnterior.toString(),
					tbProyectoOtassPadronDetalleVisita.toString(), null, null, idPersona, nombreCompleto);
		}
	}

	@Override
	public List<Ota_TableBeanBinding_Padron_Visitas> buscarVisitas(Session s, Integer idProvincia, Integer idDistrito,
			Long idProyectoOtass, Long idActividad, String idPersona, Long numInscripcion, Date fechaInicio,
			Date fechaFin) throws Exception {
		List<Ota_TableBeanBinding_Padron_Visitas> listTbProyectoOtassPadronDetalleVisita = s
				.createNamedQuery("Ota_TableBeanBinding_Padron_Visita.sp_ota_visitas",
						Ota_TableBeanBinding_Padron_Visitas.class)
				.setParameter(1, idProvincia, StandardBasicTypes.INTEGER)
				.setParameter(2, idDistrito, StandardBasicTypes.INTEGER).setParameter(3, idProyectoOtass)
				.setParameter(4, idActividad, StandardBasicTypes.LONG)
				.setParameter(5, idPersona, StandardBasicTypes.STRING)
				.setParameter(6, numInscripcion, StandardBasicTypes.LONG)
				.setParameter(7, fechaInicio, StandardBasicTypes.DATE)
				.setParameter(8, fechaFin, StandardBasicTypes.DATE).getResultList();
		registrarOtassLog(s, Parametro.idTipoLog_CONSULTAR.getInteger(), "MONITOREO DE PROYECTOS OTASS", null, null,
				"sp_ota_visitas(" + idProvincia + ", " + idDistrito + ", " + idProyectoOtass + ", " + idActividad + ", "
						+ idPersona + ", " + numInscripcion + ", "
						+ Fecha.cambiarFormatoInmediato(fechaInicio, Fecha.DATE_FORMAT_DEFAULT) + ", "
						+ Fecha.cambiarFormatoInmediato(fechaFin, Fecha.DATE_FORMAT_DEFAULT) + ")",
				null, null, null, null, null, null);
		return listTbProyectoOtassPadronDetalleVisita;
	}

	// @Override
	public void eliminarVisitaProyectoOtass_old(Session s, Long idPadronDetalleVisita, String idPersona,
			String nombreCompleto) throws Exception {
		System.out.println("=========== eliminarVisitaProyectoOtass");
		TbProyectoOtassPadronDetalleVisita tbProyectoOtassPadronDetalleVisita = (TbProyectoOtassPadronDetalleVisita) s
				.get(TbProyectoOtassPadronDetalleVisita.class, idPadronDetalleVisita);
		Collection<TbProyectoOtassPadronDetalleVisitaDocumentosAdjuntos> tbProyectoOtassPadronDetalleVisitaDocumentosAdjuntosCollection = tbProyectoOtassPadronDetalleVisita
				.getTbProyectoOtassPadronDetalleVisitaDocumentosAdjuntosCollection();
		for (TbProyectoOtassPadronDetalleVisitaDocumentosAdjuntos tbProyectoOtassPadronDetalleVisitaDocumentosAdjuntos : tbProyectoOtassPadronDetalleVisitaDocumentosAdjuntosCollection)
			s.remove(tbProyectoOtassPadronDetalleVisitaDocumentosAdjuntos);
		s.remove(tbProyectoOtassPadronDetalleVisita);
		s.flush();
		registrarOtassLog(s, Parametro.idTipoLog_ELIMINAR.getInteger(), "APP",
				"tb_proyecto_otass_padron_detalle_visita",
				tbProyectoOtassPadronDetalleVisita.getIdPadronDetalleVisita(), null,
				tbProyectoOtassPadronDetalleVisita.toString(), null, null, null, idPersona, nombreCompleto);
	}

	@Override
	public void eliminarVisitaProyectoOtass(Session s, Long idPadronDetalleVisita, String idPersona,
			String nombreCompleto) throws Exception {
		System.out.println("=========== eliminarVisitaProyectoOtass");
		TbProyectoOtassPadronDetalleVisita tbProyectoOtassPadronDetalleVisita = (TbProyectoOtassPadronDetalleVisita) s
				.get(TbProyectoOtassPadronDetalleVisita.class, idPadronDetalleVisita);
		tbProyectoOtassPadronDetalleVisita.setFlagAnulado(Boolean.TRUE);
		tbProyectoOtassPadronDetalleVisita.setFechaAnulacion(Calendar.getInstance().getTime());
		tbProyectoOtassPadronDetalleVisita.setIdPersonaAnulacion(idPersona);
		s.merge(tbProyectoOtassPadronDetalleVisita);
		s.flush();
		registrarOtassLog(s, Parametro.idTipoLog_ELIMINAR.getInteger(), "APP",
				"tb_proyecto_otass_padron_detalle_visita",
				tbProyectoOtassPadronDetalleVisita.getIdPadronDetalleVisita(), null,
				tbProyectoOtassPadronDetalleVisita.toString(), null, null, null, idPersona, nombreCompleto);
	}

	@Override
	public void restaurarVisitaProyectoOtass(Session s, Long idPadronDetalleVisita, String idPersona,
			String nombreCompleto) throws Exception {
		System.out.println("=========== restaurarVisitaProyectoOtass");
		TbProyectoOtassPadronDetalleVisita tbProyectoOtassPadronDetalleVisita = (TbProyectoOtassPadronDetalleVisita) s
				.get(TbProyectoOtassPadronDetalleVisita.class, idPadronDetalleVisita);
		tbProyectoOtassPadronDetalleVisita.setFlagAnulado(Boolean.FALSE);
		tbProyectoOtassPadronDetalleVisita.setFechaAnulacion(null);
		tbProyectoOtassPadronDetalleVisita.setIdPersonaAnulacion(null);
		s.update(tbProyectoOtassPadronDetalleVisita);
		s.flush();
		registrarOtassLog(s, Parametro.idTipoLog_RESTAURAR.getInteger(), "APP",
				"tb_proyecto_otass_padron_detalle_visita",
				tbProyectoOtassPadronDetalleVisita.getIdPadronDetalleVisita(), null,
				tbProyectoOtassPadronDetalleVisita.toString(), null, null, null, idPersona, nombreCompleto);
	}

	@Override
	public List<mac_TableBeanBinding_Consulta_Cuenta_Corriente_Detalle> consultarCuentaCorriente(Session s,
			Long num_inscripcion, String idPersona, String nombreCompleto) throws Exception {
		List<mac_TableBeanBinding_Consulta_Cuenta_Corriente_Detalle> lista;
		lista = s
				.createNamedQuery("mac_TableBeanBinding_Consulta_Cuenta_Corriente_Detalle.getDetalleCuentaCorriente",
						mac_TableBeanBinding_Consulta_Cuenta_Corriente_Detalle.class)
				.setParameter(1, num_inscripcion).getResultList();
		registrarOtassLog(s, Parametro.idTipoLog_CONSULTAR.getInteger(), "APP", null, null,
				"sp_mac_consulta_cuenta_corriente_detalle(" + num_inscripcion + ")", null, null, null, null, idPersona,
				nombreCompleto);
		return lista;
	}

	public MultipartFile obtenerMultipartFileDesdeBase64(String archivoBase64Original, Long nombreFoto) {
		String archivoBase64 = archivoBase64Original.substring(archivoBase64Original.indexOf(",") + 1,
				archivoBase64Original.length());
		byte[] decodedBytes = Base64.decodeBase64(archivoBase64);
		MultipartFile multipartFile = new BASE64DecodedMultipartFile(decodedBytes, nombreFoto + ".jpeg", "jpeg",
				"image/jpeg");
		return multipartFile;
	}

	// ======== TbProyectoOtass ========

	@Override
	public Ota_TableBeanBinding_Proyecto_Otass registrarActualizarProyectoOtass(Session s, String registrarActualizar,
			Long idProyectoOtass, String nombreProyectoOtass, String abreviatura, String descripcion,
			String descripcionCorta) throws Exception {
		TbProyectoOtass proyecto1 = new TbProyectoOtass(
				Funciones.getSiguienteCorrelativoTabla(s, "TbProyectoOtass", "idProyectoOtass"));
		TbProyectoOtass proyecto2 = s.createNamedQuery("TbProyectoOtass.findByIdProyectoOtass", TbProyectoOtass.class)
				.setParameter("idProyectoOtass", idProyectoOtass).uniqueResultOptional().orElse(null);
		TbProyectoOtass tbProyectoOtass = (registrarActualizar.equals("1")) ? proyecto1 : proyecto2;
		TbProyectoOtass tbProyectoOtassAnterior = (TbProyectoOtass) SerializationUtils.clone(tbProyectoOtass);
		tbProyectoOtass.setNombreProyectoOtass(nombreProyectoOtass);
		tbProyectoOtass.setAbreviatura(abreviatura);
		tbProyectoOtass.setDescripcion(descripcion);
		tbProyectoOtass.setDescripcionCorta(descripcionCorta);
		tbProyectoOtass.setIdUsuarioRegistro(servicioUsuario.getDniUsuario());
		tbProyectoOtass.setFechaRegistro(Calendar.getInstance().getTime());
		s.persist(tbProyectoOtass); // save: guarda y actualiza
		s.flush();
		registrarOtassLog(s,
				(registrarActualizar.equals("1")) ? Parametro.idTipoLog_REGISTRAR.getInteger()
						: Parametro.idTipoLog_ACTUALIZAR.getInteger(),
				"MANTENIMIENTO DE PROYECTOS", "tb_proyecto_otass", tbProyectoOtass.getIdProyectoOtass(), null,
				(registrarActualizar.equals("1")) ? null : tbProyectoOtassAnterior.toString(),
				tbProyectoOtass.toString(), null, null, null, null);
		return buscarProyectoOtass(s, tbProyectoOtass.getIdProyectoOtass());
	}

	// @Override
	public List<Ota_TableBeanBinding_Proyecto_Otass> buscarProyectosOtass(Session s) throws Exception {
		List<Ota_TableBeanBinding_Proyecto_Otass> lista_ota_TableBeanBinding_Proyecto_Otass = s
				.createNamedQuery("Ota_TableBeanBinding_Proyecto_Otass.sp_ota_proyectos",
						Ota_TableBeanBinding_Proyecto_Otass.class)
				.getResultList();
		registrarOtassLog(s, Parametro.idTipoLog_CONSULTAR.getInteger(), "MANTENIMIENTO DE PROYECTOS",
				"tb_proyecto_otass", null, "sp_ota_proyectos()", null, null, null, null, null, null);
		return lista_ota_TableBeanBinding_Proyecto_Otass;
	}

	@Override
	public Ota_TableBeanBinding_Proyecto_Otass buscarProyectoOtass(Session s, Long idProyectoOtass) throws Exception {
		Ota_TableBeanBinding_Proyecto_Otass ota_TableBeanBinding_Proyecto_Otass = s
				.createNamedQuery("Ota_TableBeanBinding_Proyecto_Otass.sp_ota_proyecto",
						Ota_TableBeanBinding_Proyecto_Otass.class)
				.setParameter(1, idProyectoOtass).uniqueResultOptional().orElse(null);
		registrarOtassLog(s, Parametro.idTipoLog_CONSULTAR.getInteger(), "MANTENIMIENTO DE PROYECTOS",
				"tb_proyecto_otass", null, "sp_ota_proyectos()", null, null, null, null, null, null);
		return ota_TableBeanBinding_Proyecto_Otass;
	}

	@Override
	public void eliminarProyectoOtass(Session s, Long idProyectoOtass) throws Exception {
		TbProyectoOtass tbProyectoOtass = s
				.createNamedQuery("TbProyectoOtass.findByIdProyectoOtass", TbProyectoOtass.class)
				.setParameter("idProyectoOtass", idProyectoOtass).uniqueResultOptional().orElse(null);
		s.remove(tbProyectoOtass);
		s.flush();
		registrarOtassLog(s, Parametro.idTipoLog_ELIMINAR.getInteger(), "MANTENIMIENTO DE PROYECTOS",
				"tb_proyecto_otass", tbProyectoOtass.getIdProyectoOtass(), null, tbProyectoOtass.toString(), null, null,
				null, null, null);
	}

	// ======= TbProyectoOtassZonal =========

	@Override
	public Ota_TableBeanBinding_Proyecto_Otass_Zonal registrarActualizarProyectoOtassZonal(Session s,
			String registrarActualizar, Long idProyectoOtassZonal, Long idProyectoOtass, Integer idProvincia,
			Integer idDistrito) throws Exception {

		TbProyectoOtassZonal proyecto1 = new TbProyectoOtassZonal(
				Funciones.getSiguienteCorrelativoTabla(s, "TbProyectoOtassZonal", "idProyectoOtassZonal"));
		TbProyectoOtassZonal proyecto2 = s
				.createNamedQuery("TbProyectoOtassZonal.findByIdProyectoOtassZonal", TbProyectoOtassZonal.class)
				.setParameter("idProyectoOtassZonal", idProyectoOtassZonal).uniqueResultOptional().orElse(null);

		TbProyectoOtassZonal tbProyectoOtassZonal = (registrarActualizar.equals("1")) ? proyecto1 : proyecto2;

		TbProyectoOtass tbProyectoOtass = (TbProyectoOtass) s.get(TbProyectoOtass.class, idProyectoOtass);
		TbProyectoOtassZonal tbProyectoOtassZonalAnterior = (TbProyectoOtassZonal) SerializationUtils
				.clone(tbProyectoOtassZonal);

		tbProyectoOtassZonal.setTbProyectoOtass(tbProyectoOtass);
		tbProyectoOtassZonal.setIdProvincia(idProvincia);
		tbProyectoOtassZonal.setDesProvincia(servicioUsuario.getDescripcionProvincia(idProvincia));
		tbProyectoOtassZonal.setIdDistrito(idDistrito);
		tbProyectoOtassZonal.setDesDistrito(servicioUsuario.getDescripcionDistrito(idProvincia, idDistrito));
		tbProyectoOtassZonal.setIdUsuarioRegistro(servicioUsuario.getDniUsuario());
		tbProyectoOtassZonal.setFechaRegistro(Calendar.getInstance().getTime());
		s.persist(tbProyectoOtassZonal); // save: guarda y actualiza
		s.flush();
		registrarOtassLog(s,
				(registrarActualizar.equals("1")) ? Parametro.idTipoLog_REGISTRAR.getInteger()
						: Parametro.idTipoLog_ACTUALIZAR.getInteger(),
				"MANTENIMIENTO DE PROYECTO ZONAL", "tb_proyecto_otass_zonal",
				tbProyectoOtassZonal.getIdProyectoOtassZonal(), null,
				(registrarActualizar.equals("1")) ? null : tbProyectoOtassZonalAnterior.toString(),
				tbProyectoOtassZonal.toString(), null, null, null, null);
		return buscarProyectoOtassZonal(s, tbProyectoOtassZonal.getIdProyectoOtassZonal());
	}

	// @Override
	public List<Ota_TableBeanBinding_Proyecto_Otass_Zonal> buscarListaProyectoOtassZonal(Session s) throws Exception {
		List<Ota_TableBeanBinding_Proyecto_Otass_Zonal> lista_ota_TableBeanBinding_Proyecto_Otass_zonal = s
				.getNamedQuery("Ota_TableBeanBinding_Proyecto_Otass_Zonal.sp_ota_proyectos_zonal").list();
		registrarOtassLog(s, Parametro.idTipoLog_CONSULTAR.getInteger(), "MANTENIMIENTO DE PROYECTOS ZONAL",
				"tb_proyecto_otass_zonal", null, "sp_ota_proyectos_zonal()", null, null, null, null, null, null);
		return lista_ota_TableBeanBinding_Proyecto_Otass_zonal;
	}

	@Override
	public Ota_TableBeanBinding_Proyecto_Otass_Zonal buscarProyectoOtassZonal(Session s, Long idProyectoOtassZonal)
			throws Exception {
		Ota_TableBeanBinding_Proyecto_Otass_Zonal ota_TableBeanBinding_Proyecto_Otass_Zonal = s
				.createNamedQuery("Ota_TableBeanBinding_Proyecto_Otass_Zonal.sp_ota_proyecto_zonal",
						Ota_TableBeanBinding_Proyecto_Otass_Zonal.class)
				.setParameter(1, idProyectoOtassZonal).uniqueResultOptional().orElse(null);
		registrarOtassLog(s, Parametro.idTipoLog_CONSULTAR.getInteger(), "MANTENIMIENTO DE PROYECTOS ZONAL",
				"tb_proyecto_otass_zonal", null, "sp_ota_proyectos_zonal(" + idProyectoOtassZonal + ")", null, null,
				null, null, null, null);
		return ota_TableBeanBinding_Proyecto_Otass_Zonal;
	}

	@Override
	public void eliminarProyectoOtassZonal(Session s, Long idProyectoOtassZonal) throws Exception {
		System.out.println("eliminarProyectoOtassZonal =================");
		TbProyectoOtassZonal tbProyectoOtassZonal = s
				.createNamedQuery("TbProyectoOtassZonal.findByIdProyectoOtassZonal", TbProyectoOtassZonal.class)
				.setParameter("idProyectoOtassZonal", idProyectoOtassZonal).uniqueResultOptional().orElse(null);
		s.remove(tbProyectoOtassZonal);
		s.flush();
		registrarOtassLog(s, Parametro.idTipoLog_ELIMINAR.getInteger(), "MANTENIMIENTO DE PROYECTOS ZONAL",
				"tb_proyecto_otass_zonal", tbProyectoOtassZonal.getIdProyectoOtassZonal(), null,
				tbProyectoOtassZonal.toString(), null, null, null, null, null);
	}

	// ================ TbProyectoOtassPersonal ================

	@Override
	public void registrarActualizarPersonaOtass(Session s, String registrarActualizar, String idPersona,
			Long idProyectoOtassZonal, Integer idTipoPersonalT, String idSuperior, String fechaInicioTrabajo,
			String fechaFinTrabajo, Boolean flagHabilitado) throws Exception {
		TbProyectoOtassPersonal proyecto1 = new TbProyectoOtassPersonal(
				Funciones.getSiguienteCorrelativoTabla(s, "TbProyectoOtassPersonal", "idProyectoOtassPersonal"));
		TbProyectoOtassPersonal proyecto2 = s
				.createNamedQuery("TbProyectoOtassPersonal.findByIdPersona", TbProyectoOtassPersonal.class)
				.setParameter("idPersona", idPersona).uniqueResultOptional().orElse(null);
		TbProyectoOtassPersonal tbProyectoOtassPersonal = (registrarActualizar.equals("1")) ? proyecto1 : proyecto2;
		TbProyectoOtassPersonal tbProyectoOtassPersonalAnterior = (TbProyectoOtassPersonal) SerializationUtils
				.clone(tbProyectoOtassPersonal);
		TbProyectoOtassZonal tbProyectoOtassZonal = (TbProyectoOtassZonal) s.get(TbProyectoOtassZonal.class,
				idProyectoOtassZonal);
		TbProyectoOtass tbProyectoOtass = tbProyectoOtassZonal.getTbProyectoOtass();
		TbUsuario tbUsuario = servicioUsuario.getUsuario(idPersona);

		tbProyectoOtassPersonal.setNombreProyectoOtass(tbProyectoOtass.getNombreProyectoOtass());
		tbProyectoOtassPersonal.setIdTipoDocumentoT("1");
		tbProyectoOtassPersonal.setIdPersona(idPersona);
		tbProyectoOtassPersonal.setNombres(tbUsuario.getNombres());
		tbProyectoOtassPersonal.setApellidoPaterno(tbUsuario.getApellidoPaterno());
		tbProyectoOtassPersonal.setApellidoMaterno(tbUsuario.getApellidoMaterno());
		tbProyectoOtassPersonal.setNombreCompleto(tbUsuario.getNombreCompleto());
		tbProyectoOtassPersonal.setIdProvincia(tbProyectoOtassZonal.getIdProvincia());
		tbProyectoOtassPersonal.setDesProvincia(tbProyectoOtassZonal.getDesProvincia());
		tbProyectoOtassPersonal.setIdDistrito(tbProyectoOtassZonal.getIdDistrito());
		tbProyectoOtassPersonal.setDesDistrito(tbProyectoOtassZonal.getDesDistrito());
		tbProyectoOtassPersonal.setDesDistrito(tbProyectoOtassZonal.getDesDistrito());
		tbProyectoOtassPersonal.setIdTipoPersonalT(idTipoPersonalT);
		tbProyectoOtassPersonal.setDesTipoPersonalT(
				ServicioListas.descripcionIdObjetoTipo(servicioListas.getListaTipoPersonal(), idTipoPersonalT));
		tbProyectoOtassPersonal.setIdSuperior(idSuperior);
		tbProyectoOtassPersonal.setFechaInicioTrabajo(Fecha.getDate(fechaInicioTrabajo));
		tbProyectoOtassPersonal.setFechaFinTrabajo(Fecha.getDate(fechaInicioTrabajo));
		tbProyectoOtassPersonal.setFlagHabilitado(flagHabilitado);
		tbProyectoOtassPersonal.setFechaRegistro(Calendar.getInstance().getTime());
		tbProyectoOtassPersonal.setIdUsuarioRegistro(servicioUsuario.getDniUsuario());
		tbProyectoOtassPersonal.setTbProyectoOtassZonal(tbProyectoOtassZonal);
		tbProyectoOtassPersonal.setTbProyectoOtass(tbProyectoOtass);
		s.save(tbProyectoOtassPersonal); // save: guarda y actualiza
		s.flush();
		registrarOtassLog(s,
				(registrarActualizar.equals("1")) ? Parametro.idTipoLog_REGISTRAR.getInteger()
						: Parametro.idTipoLog_ACTUALIZAR.getInteger(),
				"MANTENIMIENTO DE PERSONAL", "tb_proyecto_otass_personal",
				tbProyectoOtassPersonal.getIdProyectoOtassPersonal(), null,
				(registrarActualizar.equals("1")) ? null : tbProyectoOtassPersonalAnterior.toString(),
				tbProyectoOtassPersonal.toString(), null, null, null, null);
	}

	@Override
	public List<Ota_TableBeanBinding_Personal> consultarListaTbProyectoOtassPersonalDTO(Session s) throws Exception {
		List<Ota_TableBeanBinding_Personal> listaTbProyectoOtassPersonal = s
				.getNamedQuery("Ota_TableBeanBinding_Personal.sp_ota_personal").list();
		registrarOtassLog(s, Parametro.idTipoLog_CONSULTAR.getInteger(), "MANTENIMIENTO DE PERSONAL",
				"tb_proyecto_otass_personal", null, "sp_ota_personal()", null, null, null, null, null, null);
		return listaTbProyectoOtassPersonal;
	}

	@Override
	public List<Ota_TableBeanBinding_Personal> consultarListaTbProyectoOtassPersonalHabilitadoDTO(Session s,
			boolean flagHabilitado) throws Exception {
		List<Ota_TableBeanBinding_Personal> listaTbProyectoOtassPersonal = s
				.createNamedQuery("Ota_TableBeanBinding_Personal.sp_ota_personal_habilitado",
						Ota_TableBeanBinding_Personal.class)
				.setParameter(1, flagHabilitado).getResultList();
		registrarOtassLog(s, Parametro.idTipoLog_CONSULTAR.getInteger(), "MANTENIMIENTO DE PERSONAL",
				"tb_proyecto_otass_personal", null, "sp_ota_personal_habilitado(" + flagHabilitado + ")", null, null,
				null, null, null, null);
		return listaTbProyectoOtassPersonal;
	}

	@Override
	public List<Ota_TableBeanBinding_Personal> consultarListaTbProyectoOtassPersonalGasfiteroEnLocalidadDTO(Session s,
			Long idProyectoOtass, String idPersona, String nombreCompleto) throws Exception {
		List<Ota_TableBeanBinding_Personal> listaTbProyectoOtassPersonal = s
				.createNamedQuery("Ota_TableBeanBinding_Personal.sp_ota_personal_gasfitero_localidad",
						Ota_TableBeanBinding_Personal.class)
				.setParameter(1, idProyectoOtass).setParameter(2, idPersona).getResultList();
		registrarOtassLog(s, Parametro.idTipoLog_CONSULTAR.getInteger(), "APP", "tb_proyecto_otass_personal", null,
				"sp_ota_personal_gasfitero_localidad(" + idProyectoOtass + ", " + idPersona + ")", null, null, null,
				null, idPersona, nombreCompleto);
		return listaTbProyectoOtassPersonal;
	}

	@Override
	public Ota_TableBeanBinding_Personal consultarTbProyectoOtassPersonalDTO(Session s, String idPersona)
			throws Exception {
		Ota_TableBeanBinding_Personal otaTableBeanBindingPersonal = s
				.createNamedQuery("Ota_TableBeanBinding_Personal.sp_ota_persona", Ota_TableBeanBinding_Personal.class)
				.setParameter(1, idPersona).uniqueResultOptional().orElse(null);
		registrarOtassLog(s, Parametro.idTipoLog_CONSULTAR.getInteger(), "MANTENIMIENTO DE PERSONAL",
				"tb_proyecto_otass_personal", null, "sp_ota_persona(" + idPersona + ")", null, null, null, null, null,
				null);
		return otaTableBeanBindingPersonal;
	}

	@Override
	public void eliminarPersonaOtass(Session s, String idPersona) throws Exception {
		TbProyectoOtassPersonal tbProyectoOtassPersonal = s
				.createNamedQuery("TbProyectoOtassPersonal.findByIdPersona", TbProyectoOtassPersonal.class)
				.setParameter("idPersona", idPersona).uniqueResultOptional().orElse(null);
		Collection<TbProyectoOtassPersonalMeta> tbProyectoOtassPersonalMetaCollection = tbProyectoOtassPersonal
				.getTbProyectoOtassPersonalMetaCollection();
		System.out.println("SIZE PK: " + tbProyectoOtassPersonalMetaCollection.size());
		if (tbProyectoOtassPersonalMetaCollection != null)
			for (TbProyectoOtassPersonalMeta tbProyectoOtassPersonalMeta : tbProyectoOtassPersonalMetaCollection)
				s.remove(tbProyectoOtassPersonalMeta);
		s.remove(tbProyectoOtassPersonal);
		s.flush();
		registrarOtassLog(s, Parametro.idTipoLog_ELIMINAR.getInteger(), "MANTENIMIENTO DE PERSONAL",
				"tb_proyecto_otass_personal", tbProyectoOtassPersonal.getIdProyectoOtassPersonal(), null,
				tbProyectoOtassPersonal.toString(), null, null, "idPersona: " + idPersona, null, null);
	}

	@Override
	public TO_UserSistema buscarUsuarioSisgeco(Session s, String dni) throws Exception {
		TO_UserSistema tO_UserSistema = null;
		TbProyectoOtassPersonal tbProyectoOtassPersonal = s
				.createNamedQuery("TbProyectoOtassPersonal.findByIdPersona", TbProyectoOtassPersonal.class)
				.setParameter("idPersona", dni).uniqueResultOptional().orElse(null);
		if (tbProyectoOtassPersonal == null) {
			TbUsuario tbUsuario = servicioUsuario.getUsuario(dni);
			if (tbUsuario != null) {
				if (tbUsuario.getFlagHabilitado()) {
					tO_UserSistema = new TO_UserSistema();
					tO_UserSistema.setApellidoPaterno(tbUsuario.getApellidoPaterno());
					tO_UserSistema.setApellidoMaterno(tbUsuario.getApellidoMaterno());
					tO_UserSistema.setApellidos(tbUsuario.getApellidoPaterno() + " " + tbUsuario.getApellidoMaterno());
					tO_UserSistema.setEstado("" + tbUsuario.getFlagHabilitado());
					tO_UserSistema.setIdUsuario(tbUsuario.getIdUsuario());
					tO_UserSistema.setNombre(tbUsuario.getNombres() + tbUsuario.getNombreEntidad());
					tO_UserSistema.setNombreCompletoUsuario(tbUsuario.getNombres() + " "
							+ tbUsuario.getApellidoPaterno() + " " + tbUsuario.getApellidoMaterno());
				} else
					throw new ExceptionComercial("USUARIO CON ID " + dni + " DESHABILITADO");
			} else
				throw new ExceptionComercial("USUARIO CON ID " + dni + " NO ENCONTRADO");
		} else
			throw new ExceptionComercial("USARIO CON ID " + dni + " YA ES PARTE DEL PERSONAL DE OTASS");
		registrarOtassLog(s, Parametro.idTipoLog_CONSULTAR.getInteger(), "MANTENIMIENTO DE PERSONAL",
				"tb_proyecto_otass_personal", null, "buscarUsuarioSisgeco(" + dni + ")", null, null, null, null, null,
				null);
		return tO_UserSistema;
	}

	@Override
	public TO_PersonaOtass buscarPersonaOtass(Session s, String idPersona) throws Exception {
		TO_PersonaOtass tO_PersonaOtass = null;
		TbProyectoOtassPersonal tbProyectoOtassPersonal = s
				.createNamedQuery("TbProyectoOtassPersonal.findByIdPersona", TbProyectoOtassPersonal.class)
				.setParameter("idPersona", idPersona).uniqueResultOptional().orElse(null);
		if (tbProyectoOtassPersonal != null) {
			TbUsuario tbUsuario = servicioUsuario.getUsuario(idPersona);
			if (tbUsuario != null) {
				if (tbUsuario.getFlagHabilitado()) {
					tO_PersonaOtass = new TO_PersonaOtass();
					tO_PersonaOtass.setIdUsuario(tbProyectoOtassPersonal.getIdPersona());
					tO_PersonaOtass.setApellidoPaterno(tbProyectoOtassPersonal.getApellidoPaterno());
					tO_PersonaOtass.setApellidoMaterno(tbProyectoOtassPersonal.getApellidoMaterno());
					tO_PersonaOtass.setNombre(tbProyectoOtassPersonal.getNombres());
					tO_PersonaOtass.setNombreCompletoUsuario(
							tbProyectoOtassPersonal.getNombres() + " " + tbProyectoOtassPersonal.getApellidoPaterno()
									+ " " + tbProyectoOtassPersonal.getApellidoMaterno());
					tO_PersonaOtass
							.setIdProyectoOtass(tbProyectoOtassPersonal.getTbProyectoOtass().getIdProyectoOtass());
					tO_PersonaOtass.setIdProyectoOtassZonal(
							tbProyectoOtassPersonal.getTbProyectoOtassZonal().getIdProyectoOtassZonal());
					tO_PersonaOtass.setIdTipoPersonalT(tbProyectoOtassPersonal.getIdTipoPersonalT());
					tO_PersonaOtass.setIdSuperior(tbProyectoOtassPersonal.getIdSuperior());
					tO_PersonaOtass.setFechaInicioTrabajo(helper.Fecha.cambiarFormatoInmediato(
							tbProyectoOtassPersonal.getFechaInicioTrabajo(), helper.Fecha.DATE_FORMAT_DEFAULT));
					tO_PersonaOtass.setFechaFinTrabajo(helper.Fecha.cambiarFormatoInmediato(
							tbProyectoOtassPersonal.getFechaFinTrabajo(), helper.Fecha.DATE_FORMAT_DEFAULT));
					tO_PersonaOtass.setFlagHabilitado(tbProyectoOtassPersonal.getFlagHabilitado());
				} else
					throw new ExceptionComercial("USUARIO CON ID " + idPersona + " DESHABILITADO");
			} else
				throw new ExceptionComercial("USUARIO CON ID " + idPersona + " NO ENCONTRADO");
		} else
			throw new ExceptionComercial("PERSONA CON ID " + idPersona + " NO ES PARTE DEL PERSONAL DE OTASS");
		registrarOtassLog(s, Parametro.idTipoLog_CONSULTAR.getInteger(), "MANTENIMIENTO DE PERSONAL",
				"tb_proyecto_otass_personal", null, "buscarPersonaOtass(" + idPersona + ")", null, null, null, null,
				null, null);
		return tO_PersonaOtass;
	}

	// ============= TbProyectoOtassPersonalMeta TbProyectoOtassPersonalMetaDetalle
	// =============

	@Override
	public TO_UserSistema buscarPersonaOtassParaRegistrarMeta(Session s, String id) throws Exception {

		TO_UserSistema tO_UserSistema = null;
		TbProyectoOtassPersonalMeta tbProyectoOtassPersonalMeta = s
				.createNamedQuery("TbProyectoOtassPersonalMeta.findByIdPersona", TbProyectoOtassPersonalMeta.class)
				.setParameter("idPersona", id).uniqueResultOptional().orElse(null);
		if (tbProyectoOtassPersonalMeta == null) {
			TbUsuario tbUsuario = servicioUsuario.getUsuario(id);
			if (tbUsuario != null) {
				if (tbUsuario.getFlagHabilitado()) {
					tO_UserSistema = new TO_UserSistema();
					tO_UserSistema.setApellidoPaterno(tbUsuario.getApellidoPaterno());
					tO_UserSistema.setApellidoMaterno(tbUsuario.getApellidoMaterno());
					tO_UserSistema.setApellidos(tbUsuario.getApellidoPaterno() + " " + tbUsuario.getApellidoMaterno());
					tO_UserSistema.setEstado("" + tbUsuario.getFlagHabilitado());
					tO_UserSistema.setIdUsuario(tbUsuario.getIdUsuario());
					tO_UserSistema.setNombre(tbUsuario.getNombres() + tbUsuario.getNombreEntidad());
				} else
					throw new ExceptionComercial("USUARIO DESHABILITADO");
			} else
				throw new ExceptionComercial("USUARIO NO ENCONTRADO");
		} else
			throw new ExceptionComercial("PERSONA YA ES TIENE META ASIGNADA");
		registrarOtassLog(s, Parametro.idTipoLog_CONSULTAR.getInteger(), "MANTENIMIENTO DE METAS",
				"tb_proyecto_otass_personal_meta", null, "buscarPersonaOtassParaRegistrarMeta(" + id + ")", null, null,
				null, null, null, null);
		return tO_UserSistema;
	}

	@Override
	public List<Ota_TableBeanBinding_Metas> consultarMetas(Session s) throws Exception {
		List<Ota_TableBeanBinding_Metas> listaMetas = s
				.createNamedQuery("Ota_TableBeanBinding_Metas.sp_ota_metas", Ota_TableBeanBinding_Metas.class).list();
		registrarOtassLog(s, Parametro.idTipoLog_CONSULTAR.getInteger(), "MANTENIMIENTO DE METAS",
				"tb_proyecto_otass_personal_meta", null, "sp_ota_metas()", null, null, null, null, null, null);
		return listaMetas;
	}

	@Override
	public Ota_TableBeanBinding_Metas_Total buscarMetasTotal(Session s, Integer idProvincia, Integer idDistrito,
			Long idProyectoOtass) throws Exception {
		Ota_TableBeanBinding_Metas_Total ota_TableBeanBinding_Metas_Total = s
				.createNamedQuery("Ota_TableBeanBinding_Metas_Total.sp_ota_metas_total",
						Ota_TableBeanBinding_Metas_Total.class)
				.setParameter(1, idProvincia).setParameter(2, idDistrito).setParameter(3, idProyectoOtass)
				.uniqueResultOptional().orElse(null);
		registrarOtassLog(s, Parametro.idTipoLog_CONSULTAR.getInteger(), "MANTENIMIENTO DE METAS",
				"tb_proyecto_otass_personal_meta", null,
				"sp_ota_metas_total(" + idProvincia + ", " + idDistrito + ", " + idProyectoOtass + ")", null, null,
				null, null, null, null);
		return ota_TableBeanBinding_Metas_Total;
	}

	@Override
	public List<Ota_TableBeanBinding_Metas> buscarMetas(Session s, Integer idProvincia, Integer idDistrito,
			Long idProyectoOtass) throws Exception {
		List<Ota_TableBeanBinding_Metas> listaMetas = s
				.createNamedQuery("Ota_TableBeanBinding_Metas.sp_ota_metas_parametros",
						Ota_TableBeanBinding_Metas.class)
				.setParameter(1, idProvincia).setParameter(2, idDistrito).setParameter(3, idProyectoOtass)
				.getResultList();
		// registrarOtassLog(s, Parametro.idTipoLog_CONSULTAR.getInteger(),
		// "MANTENIMIENTO DE METAS", "tb_proyecto_otass_personal_meta", null,
		// "sp_ota_metas_parametros(" + idProvincia + ", " + idDistrito + ", " +
		// idProyectoOtass +")", null, null, null, null, null, null);
		return listaMetas;
	}

	@Override
	public List<Ota_TableBeanBinding_Meta_Detalle> buscarMetaDetalles(Session s, Long idMeta) throws Exception {
		List<Ota_TableBeanBinding_Meta_Detalle> lista_ota_TableBeanBinding_Meta_Detalle = s
				.createNamedQuery("Ota_TableBeanBinding_Meta_Detalle.sp_ota_meta_detalles",
						Ota_TableBeanBinding_Meta_Detalle.class)
				.setParameter(1, idMeta).getResultList();
		registrarOtassLog(s, Parametro.idTipoLog_CONSULTAR.getInteger(), "MANTENIMIENTO DE METAS",
				"tb_proyecto_otass_personal_meta_detalle", null, "sp_ota_meta_detalles(" + idMeta + ")", null, null,
				null, null, null, null);
		return lista_ota_TableBeanBinding_Meta_Detalle;
	}

	@Override
	public List<Ota_TableBeanBinding_Bienes_Servicios_Metas> buscarBienesServiciosMetas(Session s, Integer idProvincia,
			Integer idDistrito, Long idProyectoOtass) throws Exception {
		List<Ota_TableBeanBinding_Bienes_Servicios_Metas> listaMetasBienesServicios = s
				.createNamedQuery(
						"Ota_TableBeanBinding_Bienes_Servicios_Metas.sp_ota_bienes_servicios_metas_parametros",
						Ota_TableBeanBinding_Bienes_Servicios_Metas.class)
				.setParameter(1, idProvincia).setParameter(2, idDistrito).setParameter(3, idProyectoOtass)
				.getResultList();
		// registrarOtassLog(s, Parametro.idTipoLog_CONSULTAR.getInteger(),
		// "MANTENIMIENTO DE METAS", "tb_proyecto_otass_bienes_servicios", null,
		// "sp_ota_metas_bienes_servicios_parametros(" + idProvincia + ", " + idDistrito
		// + ", " + idProyectoOtass +")", null, null, null, null, null);
		return listaMetasBienesServicios;
	}

	@Override
	public List<Ota_TableBeanBinding_Bienes_Servicios_Meta_Detalle> buscarBienesServiciosMetaDetalles(Session s,
			Long idBienServicio) throws Exception {
		List<Ota_TableBeanBinding_Bienes_Servicios_Meta_Detalle> lista_ota_TableBeanBinding_Bienes_Servicios_Meta_Detalle = s
				.createNamedQuery(
						"Ota_TableBeanBinding_Bienes_Servicios_Meta_Detalle.sp_ota_bienes_servicios_meta_detalles",
						Ota_TableBeanBinding_Bienes_Servicios_Meta_Detalle.class)
				.setParameter(1, idBienServicio).getResultList();
		registrarOtassLog(s, Parametro.idTipoLog_CONSULTAR.getInteger(), "MANTENIMIENTO DE METAS",
				"tb_proyecto_otass_bienes_servicios", null,
				"sp_ota_bienes_servicios_meta_detalles(" + idBienServicio + ")", null, null, null, null, null, null);
		return lista_ota_TableBeanBinding_Bienes_Servicios_Meta_Detalle;
	}

	@Override
	public List<Ota_TableBeanBinding_Estadisticos_Estado_Situacional_Financiero_1> estadisticosEstadoSituacionalFinanciero1(
			Session s, Integer idProvincia, Integer idDistrito, Long idProyectoOtass) throws Exception {
		List<Ota_TableBeanBinding_Estadisticos_Estado_Situacional_Financiero_1> lista = s.createNamedQuery(
				"Ota_TableBeanBinding_Estadisticos_Estado_Situacional_Financiero_1.sp_ota_estadisticos_estado_situacional_financiero_1",
				Ota_TableBeanBinding_Estadisticos_Estado_Situacional_Financiero_1.class).setParameter(1, idProvincia)
				.setParameter(2, idDistrito).setParameter(3, idProyectoOtass).list();
		// registrarOtassLog(s, Parametro.idTipoLog_CONSULTAR.getInteger(),
		// "MANTENIMIENTO DE METAS", "tb_proyecto_otass_personal_meta_detalle,
		// tb_proyecto_otass_bienes_servicios_detalle", null,
		// "sp_ota_estadisticos_estado_situacional_financiero_1(" + idProvincia + ", " +
		// idDistrito + ", " + idProyectoOtass +")", null, null, null, "REPORTE:
		// Estadisticos_Estado_Situacional_Financiero_1", null, null);
		return lista;
	}

	@Override
	public List<Ota_TableBeanBinding_Estadisticos_Estado_Situacional_Financiero_2> estadisticosEstadoSituacionalFinanciero2(
			Session s, Integer idProvincia, Integer idDistrito, Long idProyectoOtass) throws Exception {
		List<Ota_TableBeanBinding_Estadisticos_Estado_Situacional_Financiero_2> lista = s.createNamedQuery(
				"Ota_TableBeanBinding_Estadisticos_Estado_Situacional_Financiero_2.sp_ota_estadisticos_estado_situacional_financiero_2",
				Ota_TableBeanBinding_Estadisticos_Estado_Situacional_Financiero_2.class).setParameter(1, idProvincia)
				.setParameter(2, idDistrito).setParameter(3, idProyectoOtass).getResultList();
		// registrarOtassLog(s, Parametro.idTipoLog_CONSULTAR.getInteger(),
		// "MANTENIMIENTO DE METAS", "tb_proyecto_otass_personal_meta_detalle,
		// tb_proyecto_otass_bienes_servicios_detalle", null, "sp_ota_metas_total(" +
		// sp_ota_estadisticos_estado_situacional_financiero_2 + ", " + idDistrito + ",
		// " + idProyectoOtass +")", null, "REPORTE:
		// Estadisticos_Estado_Situacional_Financiero_1", null, null);
		return lista;
	}

	@Override
	public List<Ota_TableBeanBinding_Estadisticos_Estado_Situacional_Financiero_3> estadisticosEstadoSituacionalFinanciero3(
			Session s, Integer idProvincia, Integer idDistrito, Long idProyectoOtass) throws Exception {
		List<Ota_TableBeanBinding_Estadisticos_Estado_Situacional_Financiero_3> lista = s.createNamedQuery(
				"Ota_TableBeanBinding_Estadisticos_Estado_Situacional_Financiero_3.sp_ota_estadisticos_estado_situacional_financiero_3",
				Ota_TableBeanBinding_Estadisticos_Estado_Situacional_Financiero_3.class).setParameter(1, idProvincia)
				.setParameter(2, idDistrito).setParameter(3, idProyectoOtass).getResultList();
		// registrarOtassLog(s, Parametro.idTipoLog_CONSULTAR.getInteger(),
		// "MANTENIMIENTO DE METAS", "tb_proyecto_otass_personal_meta_detalle,
		// tb_proyecto_otass_bienes_servicios_detalle", null, "sp_ota_metas_total(" +
		// sp_ota_estadisticos_estado_situacional_financiero_2 + ", " + idDistrito + ",
		// " + idProyectoOtass +")", null, "REPORTE:
		// Estadisticos_Estado_Situacional_Financiero_1", null, null);
		return lista;
	}

	@Override
	public Ota_TableBeanBinding_Meta_Detalle registrarActualizarMetaDetalle(Session s, String registrarActualizar,
			Long idMeta, Long idMetaDetalle, Integer metaFisica, Double metaFinanciera, Integer diasPlazo,
			Date fechaInicio, Date fechaFin) throws Exception {

		TbProyectoOtassPersonalMetaDetalle proyecto1 = new TbProyectoOtassPersonalMetaDetalle(
				Funciones.getSiguienteCorrelativoTabla(s, "TbProyectoOtassPersonalMetaDetalle", "idMetaDetalle"));
		TbProyectoOtassPersonalMetaDetalle proyecto2 = s
				.createNamedQuery("TbProyectoOtassPersonalMetaDetalle.findByIdMetaDetalle",
						TbProyectoOtassPersonalMetaDetalle.class)
				.setParameter("idMetaDetalle", idMetaDetalle).uniqueResultOptional().orElse(null);
		TbProyectoOtassPersonalMetaDetalle tbProyectoOtassPersonalMetaDetalle = (registrarActualizar.equals("add"))
				? proyecto1
				: proyecto2;

		TbProyectoOtassPersonalMetaDetalle tbProyectoOtassPersonalMetaDetalleAnterior = (TbProyectoOtassPersonalMetaDetalle) SerializationUtils
				.clone(tbProyectoOtassPersonalMetaDetalle);
		TbProyectoOtassPersonalMeta tbProyectoOtassPersonalMeta = (TbProyectoOtassPersonalMeta) s
				.get(TbProyectoOtassPersonalMeta.class, idMeta);
		Integer totalEntregable = tbProyectoOtassPersonalMeta.getTotalEntregable()
				+ ((registrarActualizar.equals("add")) ? 1 : 0);
		Integer entregable = (registrarActualizar.equals("add")) ? totalEntregable
				: tbProyectoOtassPersonalMetaDetalle.getEntregable();

		tbProyectoOtassPersonalMetaDetalle.setTbProyectoOtassPersonalMeta(tbProyectoOtassPersonalMeta);
		tbProyectoOtassPersonalMetaDetalle
				.setIdProvincia(tbProyectoOtassPersonalMeta.getTbProyectoOtassPersonal().getIdProvincia());
		tbProyectoOtassPersonalMetaDetalle
				.setIdDistrito(tbProyectoOtassPersonalMeta.getTbProyectoOtassPersonal().getIdDistrito());
		tbProyectoOtassPersonalMetaDetalle.setEntregable(entregable);
		tbProyectoOtassPersonalMetaDetalle.setMetaFisica(metaFisica);
		tbProyectoOtassPersonalMetaDetalle.setMetaFinanciera(BigDecimal.valueOf(metaFinanciera));
		tbProyectoOtassPersonalMetaDetalle.setDiasPlazo(diasPlazo);
		tbProyectoOtassPersonalMetaDetalle.setIdUsuarioRegistro(servicioUsuario.getDniUsuario());
		tbProyectoOtassPersonalMetaDetalle.setFechaInicio(fechaInicio);
		tbProyectoOtassPersonalMetaDetalle.setFechaFin(fechaFin);
		tbProyectoOtassPersonalMetaDetalle.setFechaRegistro(Calendar.getInstance().getTime());
		tbProyectoOtassPersonalMetaDetalle
				.setTbProyectoOtass(tbProyectoOtassPersonalMeta.getTbProyectoOtassPersonal().getTbProyectoOtass());
		tbProyectoOtassPersonalMetaDetalle.setNombreProyectoOtass(
				tbProyectoOtassPersonalMeta.getTbProyectoOtassPersonal().getTbProyectoOtass().getNombreProyectoOtass());
		s.persist(tbProyectoOtassPersonalMetaDetalle); // save: guarda y actualiza
		s.flush();

		tbProyectoOtassPersonalMeta.setTotalEntregable(totalEntregable);
		s.persist(tbProyectoOtassPersonalMetaDetalle);
		s.flush();
		registrarOtassLog(s,
				(registrarActualizar.equals("1")) ? Parametro.idTipoLog_REGISTRAR.getInteger()
						: Parametro.idTipoLog_ACTUALIZAR.getInteger(),
				"MANTENIMIENTO DE METAS", "tb_proyecto_otass_personal_meta_detalle",
				tbProyectoOtassPersonalMetaDetalle.getIdMetaDetalle(), null,
				(registrarActualizar.equals("1")) ? null : tbProyectoOtassPersonalMetaDetalleAnterior.toString(),
				tbProyectoOtassPersonalMetaDetalle.toString(), null, null, null, null);
		return buscarMetaDetalle(s, tbProyectoOtassPersonalMetaDetalle.getIdMetaDetalle());
	}

	@Override
	public Ota_TableBeanBinding_Meta_Detalle buscarMetaDetalle(Session s, Long idMetaDetalle) throws Exception {
		Ota_TableBeanBinding_Meta_Detalle ota_TableBeanBinding_Meta_Detalle = s
				.createNamedQuery("Ota_TableBeanBinding_Meta_Detalle.sp_ota_meta_detalle",
						Ota_TableBeanBinding_Meta_Detalle.class)
				.setParameter(1, idMetaDetalle).uniqueResultOptional().orElse(null);
		registrarOtassLog(s, Parametro.idTipoLog_CONSULTAR.getInteger(), "MANTENIMIENTO DE METAS",
				"tb_proyecto_otass_personal_meta_detalle", null, "sp_ota_meta_detalle(" + idMetaDetalle + ")", null,
				null, null, null, null, null);
		return ota_TableBeanBinding_Meta_Detalle;
	}

	@Override
	public void eliminarMetaDetalle(Session s, Long idMetaDetalle) throws Exception {
		TbProyectoOtassPersonalMetaDetalle tbProyectoOtassPersonalMetaDetalle = s
				.createNamedQuery("TbProyectoOtassPersonalMetaDetalle.findByIdMetaDetalle",
						TbProyectoOtassPersonalMetaDetalle.class)
				.setParameter("idMetaDetalle", idMetaDetalle).uniqueResultOptional().orElse(null);
		s.remove(tbProyectoOtassPersonalMetaDetalle);
		s.flush();
		registrarOtassLog(s, Parametro.idTipoLog_ELIMINAR.getInteger(), "MANTENIMIENTO DE METAS",
				"tb_proyecto_otass_personal_meta_detalle", tbProyectoOtassPersonalMetaDetalle.getIdMetaDetalle(), null,
				tbProyectoOtassPersonalMetaDetalle.toString(), null, null, null, null, null);
	}

	@Override
	public void registrarMetaPersonaOtass(Session s, String registrarActualizar, Long idProyectoOtassPersonal)
			throws Exception {
		TbProyectoOtassPersonal tbProyectoOtassPersonal = (TbProyectoOtassPersonal) s.get(TbProyectoOtassPersonal.class,
				idProyectoOtassPersonal);
		TbProyectoOtassPersonalMeta tbProyectoOtassPersonalMeta = (registrarActualizar.equals("1"))
				? new TbProyectoOtassPersonalMeta(
						Funciones.getSiguienteCorrelativoTabla(s, "TbProyectoOtassPersonalMeta", "idMeta"))
				: (TbProyectoOtassPersonalMeta) new ArrayList(
						tbProyectoOtassPersonal.getTbProyectoOtassPersonalMetaCollection()).get(0);
		TbProyectoOtassPersonalMeta tbProyectoOtassPersonalMetaAnterior = (TbProyectoOtassPersonalMeta) SerializationUtils
				.clone(tbProyectoOtassPersonalMeta);

		tbProyectoOtassPersonalMeta.setIdPersona(tbProyectoOtassPersonal.getIdPersona());
		tbProyectoOtassPersonalMeta.setNombreCompleto(tbProyectoOtassPersonal.getNombreCompleto());
//        tbProyectoOtassPersonalMeta.setTotalEntregable((registrarActualizar.equals("1")) ? 0 : tbProyectoOtassPersonalMeta.getTotalEntregable());
		tbProyectoOtassPersonalMeta.setIdUsuarioRegistro(servicioUsuario.getDniUsuario());
		tbProyectoOtassPersonalMeta.setFechaRegistro(Calendar.getInstance().getTime());
		tbProyectoOtassPersonalMeta.setTbProyectoOtassPersonal(tbProyectoOtassPersonal);
		tbProyectoOtassPersonalMeta
				.setNombreCompleto(tbProyectoOtassPersonal.getTbProyectoOtass().getNombreProyectoOtass());
		tbProyectoOtassPersonalMeta.setTbProyectoOtass(tbProyectoOtassPersonal.getTbProyectoOtass());
		tbProyectoOtassPersonalMeta
				.setNombreProyectoOtass(tbProyectoOtassPersonal.getTbProyectoOtass().getNombreProyectoOtass());
		s.save(tbProyectoOtassPersonalMeta);
		s.flush();
		registrarOtassLog(s,
				(registrarActualizar.equals("1")) ? Parametro.idTipoLog_REGISTRAR.getInteger()
						: Parametro.idTipoLog_ACTUALIZAR.getInteger(),
				"MANTENIMIENTO DE METAS", "tb_proyecto_otass_personal_meta", tbProyectoOtassPersonalMeta.getIdMeta(),
				null, (registrarActualizar.equals("1")) ? null : tbProyectoOtassPersonalMetaAnterior.toString(),
				tbProyectoOtassPersonalMeta.toString(), null, null, null, null);
	}

	// ======= TbProyectoOtassActividad =========

	// @Override
	public List<TO_ObjetoTipo> buscarActividadesOtassParaAutoCom(Session s, Long idProyectoOtass) throws Exception {
		List<TbProyectoOtassActividad> listaTbProyectoOtassActividad = s
				.createNamedQuery("TbProyectoOtassActividad.findByIdProyectoOtass", TbProyectoOtassActividad.class)
				.setParameter("idProyectoOtass", idProyectoOtass).getResultList();
		List<TO_ObjetoTipo> listaActividadesOtass = Utiles_Convert_Entidad_TO
				.convierteTbProyectoOtassActividadesATO(listaTbProyectoOtassActividad);
		return listaActividadesOtass;
	}

	// =============== TbProyectoOtassPadron TbProyectoOtassPadronBase
	// ===============

	@Override
	public Ota_TableBeanBinding_Padron registrarActualizarPadron(Session s, String registrarActualizar, Long idPadron,
			Long idProyectoOtassZonal, String idPersonaAsignada, String nombrePadron, JSONArray jsonArraySuministros)
			throws Exception {

		TbProyectoOtassPadron proyecto1 = new TbProyectoOtassPadron(
				Funciones.getSiguienteCorrelativoTabla(s, "TbProyectoOtassPadron", "idPadron"));
		TbProyectoOtassPadron proyecto2 = s
				.createNamedQuery("TbProyectoOtassPadron.findByIdPadron", TbProyectoOtassPadron.class)
				.setParameter("idPadron", idPadron).uniqueResultOptional().orElse(null);
		TbProyectoOtassPadron tbProyectoOtassPadron = (registrarActualizar.equals("1")) ? proyecto1 : proyecto2;
		TbProyectoOtassPadron tbProyectoOtassPadronAnterior = (TbProyectoOtassPadron) SerializationUtils
				.clone(tbProyectoOtassPadron);
		TbProyectoOtassZonal tbProyectoOtassZonal = (TbProyectoOtassZonal) s.get(TbProyectoOtassZonal.class,
				idProyectoOtassZonal);
		TbProyectoOtass tbProyectoOtass = tbProyectoOtassZonal.getTbProyectoOtass();
		List<TbProyectoOtassPadron> listaTbProyectoOtassPadron = s
				.createNamedQuery("TbProyectoOtassPadron.findByNombrePadron", TbProyectoOtassPadron.class)
				.setParameter("nombrePadron", nombrePadron).getResultList();
		if (!listaTbProyectoOtassPadron.isEmpty())
			throw new ExceptionComercial("NOMBRE DE PADRÓN YA EXISTE");
		tbProyectoOtassPadron.setNombrePadron(nombrePadron);
		tbProyectoOtassPadron.setIdPersonaAsignada(idPersonaAsignada);
		tbProyectoOtassPadron.setIdUsuarioRegistro(servicioUsuario.getDniUsuario());
		tbProyectoOtassPadron.setFechaRegistro(Calendar.getInstance().getTime());
		tbProyectoOtassPadron.setTbProyectoOtassZonal(tbProyectoOtassZonal);
		tbProyectoOtassPadron.setTbProyectoOtass(tbProyectoOtass);
		tbProyectoOtassPadron.setFlagHabilitado(Boolean.TRUE);
		s.persist(tbProyectoOtassPadron); // save: guarda y actualiza
		s.flush();
		int cont = 0;
		for (Object objSuministro : jsonArraySuministros) {
			JSONObject jsonSuministro = (JSONObject) objSuministro;
			TbProyectoOtassPadronDetalle tbProyectoOtassPadronDetalle = new TbProyectoOtassPadronDetalle(
					Funciones.getSiguienteCorrelativoTabla(s, "TbProyectoOtassPadronDetalle", "idPadronDetalle"));
			tbProyectoOtassPadronDetalle.setTbProyectoOtassPadron(tbProyectoOtassPadron);
			tbProyectoOtassPadronDetalle.setTbProyectoOtass(tbProyectoOtass);
			tbProyectoOtassPadronDetalle.setTbProyectoOtassZonal(tbProyectoOtassZonal);
			tbProyectoOtassPadronDetalle.setNumInscripcion(jsonSuministro.getLong("numInscripcion"));
			tbProyectoOtassPadronDetalle.setIdCorrCategoria(jsonSuministro.getInt("idCorrCategoria"));
			tbProyectoOtassPadronDetalle.setDescCategoria(jsonSuministro.getString("descCategoria"));
			tbProyectoOtassPadronDetalle.setNumMesesDeuda(jsonSuministro.getInt("numMesesDeuda"));
			tbProyectoOtassPadronDetalle
					.setMontoMesesDeuda(new BigDecimal(jsonSuministro.getDouble("montoMesesDeuda")));
			tbProyectoOtassPadronDetalle.setSaldoCtaCte(new BigDecimal(jsonSuministro.getDouble("saldoCtaCte")));
			tbProyectoOtassPadronDetalle.setIdSituacionConaguaT(jsonSuministro.getString("idSituacionConaguaT"));
			tbProyectoOtassPadronDetalle.setDesSituacionConaguaT(jsonSuministro.getString("desSituacionConaguaT"));
			s.save(tbProyectoOtassPadronDetalle);
			s.flush();
			cont++;
		}
		System.out.println("tbProyectoOtassPadron.getIdPadron(): " + tbProyectoOtassPadron.getIdPadron());
		tbProyectoOtassPadron.setTotalSuministros(cont);
		registrarOtassLog(s,
				(registrarActualizar.equals("1")) ? Parametro.idTipoLog_REGISTRAR.getInteger()
						: Parametro.idTipoLog_ACTUALIZAR.getInteger(),
				"MANTENIMIENTO DE PADRONES", "tb_proyecto_otass_padron", tbProyectoOtassPadron.getIdPadron(), null,
				(registrarActualizar.equals("1")) ? null : tbProyectoOtassPadronAnterior.toString(),
				tbProyectoOtassPadron.toString(), null, null, null, null);
		return buscarPadron(s, tbProyectoOtassPadron.getIdPadron());
	}

	@Override
	public Ota_TableBeanBinding_Padron buscarPadron(Session s, Long idPadron) throws Exception {
		Ota_TableBeanBinding_Padron ota_TableBeanBinding_Proyecto_Otass = s
				.createNamedQuery("Ota_TableBeanBinding_Padron.sp_ota_padron", Ota_TableBeanBinding_Padron.class)
				.setParameter(1, idPadron).uniqueResultOptional().orElse(null);
		registrarOtassLog(s, Parametro.idTipoLog_CONSULTAR.getInteger(), "MANTENIMIENTO DE PADRONES",
				"tb_proyecto_otass_padron", null, "sp_ota_padron(" + idPadron + ")", null, null, null, null, null,
				null);
		return ota_TableBeanBinding_Proyecto_Otass;
	}

	@Override
	public List<Ota_TableBeanBinding_Padron_Base> buscarPadronesBase(Session s, Integer idProvincia, Integer idDistrito,
			Long idProyectoOtass) throws Exception {
		List<Ota_TableBeanBinding_Padron_Base> lista = s
				.createNamedQuery("Ota_TableBeanBinding_Padron_Base.sp_ota_padrones_base",
						Ota_TableBeanBinding_Padron_Base.class)
				.setParameter(1, idProvincia).setParameter(2, idDistrito).setParameter(3, idProyectoOtass)
				.getResultList();
		registrarOtassLog(s, Parametro.idTipoLog_CONSULTAR.getInteger(), "MANTENIMIENTO DE PADRONES",
				"tb_proyecto_otass_padron_base", null,
				"sp_ota_padrones_base(" + idProvincia + ", " + idDistrito + ", " + idProyectoOtass + ")", null, null,
				null, null, null, null);
		return lista;
	}

	@Override
	public List<Ota_TableBeanBinding_Padron_Base_Detalle> buscarPadronBaseDetalles(Session s, Long idPadronBase)
			throws Exception {
		List<Ota_TableBeanBinding_Padron_Base_Detalle> lista = s
				.createNamedQuery("Ota_TableBeanBinding_Padron_Base.sp_ota_padron_base_detalles",
						Ota_TableBeanBinding_Padron_Base_Detalle.class)
				.setParameter(1, idPadronBase).getResultList();
		registrarOtassLog(s, Parametro.idTipoLog_CONSULTAR.getInteger(), "MANTENIMIENTO DE PADRONES",
				"tb_proyecto_otass_padron_base", null, "sp_ota_padron_base_detalles(" + idPadronBase + ")", null, null,
				null, null, null, null);
		return lista;
	}

	@Override
	public List<Ota_TableBeanBinding_Padron> buscarPadrones(Session s, Integer idProvincia, Integer idDistrito,
			Long idProyectoOtass) throws Exception {
		List<Ota_TableBeanBinding_Padron> lista = s
				.createNamedQuery("Ota_TableBeanBinding_Padron.sp_ota_padrones", Ota_TableBeanBinding_Padron.class)
				.setParameter(1, idProvincia).setParameter(2, idDistrito).setParameter(3, idProyectoOtass)
				.getResultList();
		registrarOtassLog(s, Parametro.idTipoLog_CONSULTAR.getInteger(), "MANTENIMIENTO DE PADRONES",
				"tb_proyecto_otass_padron", null,
				"sp_ota_padrones(" + idProvincia + ", " + idDistrito + ", " + idProyectoOtass + ")", null, null, null,
				null, null, null);
		return lista;
	}

	@Override
	public List<Ota_TableBeanBinding_Padron_Detalle> buscarPadronDetalles(Session s, Long idPadron) throws Exception {
		List<Ota_TableBeanBinding_Padron_Detalle> lista = s
				.createNamedQuery("Ota_TableBeanBinding_Padron_Detalle.sp_ota_padron_detalles",
						Ota_TableBeanBinding_Padron_Detalle.class)
				.setParameter(1, idPadron).getResultList();
		registrarOtassLog(s, Parametro.idTipoLog_CONSULTAR.getInteger(), "MANTENIMIENTO DE PADRONES",
				"tb_proyecto_otass_padron", null, "sp_ota_padron_detalles(" + idPadron + ")", null, null, null, null,
				null, null);
		return lista;
	}

	@Override
	public List<Ota_TableBeanBinding_Excel> cargarArchivoExcelParaGenerarPatron(Session s, List<Long> listaSuministros)
			throws Exception {
		System.out.println("cargarArchivoExcelParaGenerarPatron");
		String suministosString = StringUtils.join(listaSuministros, ',');
		List<Ota_TableBeanBinding_Excel> lista = s
				.getNamedQuery("Ota_TableBeanBinding_Excel.sp_ota_cargar_datos_suministros_desde_excel")
				.setParameter(0, suministosString).list();
		registrarOtassLog(s, Parametro.idTipoLog_CARGAR.getInteger(), "MANTENIMIENTO DE PADRONES",
				"tb_proyecto_otass_padron", null, "sp_ota_obtener_datos_suministros_desde_excel(suministros)", null,
				null, null, suministosString, null, null);
		return lista;
	}

	// ======== PADRON ASIGNADO

	@Override
	public List<Ota_TableBeanBinding_Padron_Detalle_Asignado> buscarPadronDetalleAsignado(Session s,
			Long idProyectoOtass, String idPersona, String nombreCompleto) throws Exception {
		List<Ota_TableBeanBinding_Padron_Detalle_Asignado> lista = s
				.createNamedQuery("Ota_TableBeanBinding_Padron_Detalle_Asignado.sp_ota_padron_detalle_asignado",
						Ota_TableBeanBinding_Padron_Detalle_Asignado.class)
				.setParameter(1, idProyectoOtass).setParameter(2, idPersona).getResultList();
		registrarOtassLog(s, Parametro.idTipoLog_CONSULTAR.getInteger(), "APP", "tb_proyecto_otass_padron_detalle",
				null, "sp_ota_padron_detalle_asignado(" + idProyectoOtass + ", " + idPersona + ")", null, null, null,
				null, idPersona, nombreCompleto);
		return lista;
	}

	// ======================= TbProyectoOtassAppInOut =======================

	@Override
	public void registrarAppInOut(Session s, String idPersona, String nombreCompleto, String idTipoMovimientoT,
			String idCelular, String ipCelular, String modeloCelular, String versionSo, String observacion)
			throws Exception {
		TbProyectoOtassAppInOut tbProyectoOtassAppInOut = new TbProyectoOtassAppInOut(
				Funciones.getSiguienteCorrelativoTabla(s, "TbProyectoOtassAppInOut", "idAppInOut"));
		tbProyectoOtassAppInOut.setIdPersona(idPersona);
		tbProyectoOtassAppInOut.setNombreCompleto(nombreCompleto);
		tbProyectoOtassAppInOut.setIdTipoMovimientoT(idTipoMovimientoT);
		tbProyectoOtassAppInOut.setIdCelular(idCelular);
		tbProyectoOtassAppInOut.setIpCelular(ipCelular);
		tbProyectoOtassAppInOut.setModeloCelular(modeloCelular);
		tbProyectoOtassAppInOut.setVersionSo(versionSo);
		tbProyectoOtassAppInOut.setObservacion(observacion);
		tbProyectoOtassAppInOut.setFechaRegistro(Calendar.getInstance().getTime());
		s.save(tbProyectoOtassAppInOut);
		s.flush();
		registrarOtassLog(s, Parametro.idTipoLog_REGISTRAR.getInteger(), "APP", "tb_proyecto_otass_app_in_out",
				tbProyectoOtassAppInOut.getIdAppInOut(), null, null, tbProyectoOtassAppInOut.toString(), null,
				"idTipoMovimientoT: " + idTipoMovimientoT, idPersona, nombreCompleto);
	}

	// ======== TbProyectoOtassDocumentoSustento =======

	@Override
	public Ota_TableBeanBinding_Documento_Sustento registrarActualizarDocumentoSustento(Session s,
			String registrarActualizar, Long idDocumentoSustento, Integer idTipoDocumentoSustentoT,
			String codigoDocumentoSustento, Date fechaDocumentoSustento, Integer idTipoDocumentoOrigenT,
			String codigoDocumentoOrigen, Date fechaDocumentoOrigen, BigDecimal monto, String descripcion,
			MultipartFile archivo, Long idMetaDetalle, Long idBienServicioDetalle) throws Exception {

		TbProyectoOtassDocumentoSustento proyecto1 = new TbProyectoOtassDocumentoSustento(
				Funciones.getSiguienteCorrelativoTabla(s, "TbProyectoOtassDocumentoSustento", "idDocumentoSustento"));
		TbProyectoOtassDocumentoSustento proyecto2 = s
				.createNamedQuery("TbProyectoOtassDocumentoSustento.findByIdDocumentoSustento",
						TbProyectoOtassDocumentoSustento.class)
				.setParameter("idDocumentoSustento", idDocumentoSustento).uniqueResultOptional().orElse(null);
		TbProyectoOtassDocumentoSustento tbProyectoOtassDocumentoSustento = (registrarActualizar.equals("1"))
				? proyecto1
				: proyecto2;

		TbProyectoOtassDocumentoSustento tbProyectoOtassDocumentoSustentoAnterior = (TbProyectoOtassDocumentoSustento) SerializationUtils
				.clone(tbProyectoOtassDocumentoSustento);
		TbProyectoOtassPersonalMetaDetalle tbProyectoOtassPersonalMetaDetalle = null;
		TbProyectoOtassBienesServiciosDetalle tbProyectoOtassBienesServiciosDetalle = null;
		if (idMetaDetalle != null || idBienServicioDetalle != null) {
			if (idMetaDetalle != null) {
				tbProyectoOtassPersonalMetaDetalle = s
						.createNamedQuery("TbProyectoOtassPersonalMetaDetalle.findByIdMetaDetalle",
								TbProyectoOtassPersonalMetaDetalle.class)
						.setParameter("idMetaDetalle", idMetaDetalle).uniqueResultOptional().orElse(null);
				if (tbProyectoOtassPersonalMetaDetalle == null)
					throw new ExceptionComercial("ID META DETALLE NO ENCONTRADO");
				tbProyectoOtassPersonalMetaDetalle
						.setTbProyectoOtassDocumentoSustento(tbProyectoOtassDocumentoSustento);
				tbProyectoOtassPersonalMetaDetalle.setMetaFinancieraEjecutada(monto);
				tbProyectoOtassPersonalMetaDetalle.setFechaMetaFinancieraEjecutada(fechaDocumentoSustento);

				tbProyectoOtassDocumentoSustento.setIdTipoDocumentoIdentidadT(1);
				tbProyectoOtassDocumentoSustento.setNumDocumentoIdentidad(tbProyectoOtassPersonalMetaDetalle
						.getTbProyectoOtassPersonalMeta().getTbProyectoOtassPersonal().getIdPersona());
				tbProyectoOtassDocumentoSustento.setNombreRazonSocial(tbProyectoOtassPersonalMetaDetalle
						.getTbProyectoOtassPersonalMeta().getTbProyectoOtassPersonal().getNombreCompleto());
				tbProyectoOtassDocumentoSustento.setTbProyectoOtass(tbProyectoOtassPersonalMetaDetalle
						.getTbProyectoOtassPersonalMeta().getTbProyectoOtassPersonal().getTbProyectoOtass());
				tbProyectoOtassDocumentoSustento
						.setNombreProyectoOtass(tbProyectoOtassPersonalMetaDetalle.getTbProyectoOtassPersonalMeta()
								.getTbProyectoOtassPersonal().getTbProyectoOtass().getNombreProyectoOtass());
				tbProyectoOtassDocumentoSustento.setTbProyectoOtassZonal(tbProyectoOtassPersonalMetaDetalle
						.getTbProyectoOtassPersonalMeta().getTbProyectoOtassPersonal().getTbProyectoOtassZonal());
				tbProyectoOtassDocumentoSustento
						.setIdProvincia(tbProyectoOtassPersonalMetaDetalle.getTbProyectoOtassPersonalMeta()
								.getTbProyectoOtassPersonal().getTbProyectoOtassZonal().getIdProvincia());
				tbProyectoOtassDocumentoSustento
						.setDesProvincia(tbProyectoOtassPersonalMetaDetalle.getTbProyectoOtassPersonalMeta()
								.getTbProyectoOtassPersonal().getTbProyectoOtassZonal().getDesProvincia());
				tbProyectoOtassDocumentoSustento
						.setIdDistrito(tbProyectoOtassPersonalMetaDetalle.getTbProyectoOtassPersonalMeta()
								.getTbProyectoOtassPersonal().getTbProyectoOtassZonal().getIdDistrito());
				tbProyectoOtassDocumentoSustento
						.setDesDistrito(tbProyectoOtassPersonalMetaDetalle.getTbProyectoOtassPersonalMeta()
								.getTbProyectoOtassPersonal().getTbProyectoOtassZonal().getDesDistrito());
			}
			if (idBienServicioDetalle != null) {
				tbProyectoOtassBienesServiciosDetalle = s
						.createNamedQuery("TbProyectoOtassBienesServiciosDetalle.findByIdBienServicioDetalle",
								TbProyectoOtassBienesServiciosDetalle.class)
						.setParameter("idBienServicioDetalle", idBienServicioDetalle).uniqueResultOptional()
						.orElse(null);
				if (tbProyectoOtassBienesServiciosDetalle == null)
					throw new ExceptionComercial("ID BIEN SERVICIO DETALLE NO ENCONTRADO");
				tbProyectoOtassBienesServiciosDetalle
						.setTbProyectoOtassDocumentoSustento(tbProyectoOtassDocumentoSustento);
				tbProyectoOtassBienesServiciosDetalle.setMetaFinancieraEjecutada(monto);
				tbProyectoOtassBienesServiciosDetalle.setFechaMetaFinancieraEjecutada(fechaDocumentoSustento);

				tbProyectoOtassDocumentoSustento.setIdTipoDocumentoIdentidadT(2);
				tbProyectoOtassDocumentoSustento
						.setNumDocumentoIdentidad(tbProyectoOtassBienesServiciosDetalle.getNumDocumento());
				tbProyectoOtassDocumentoSustento
						.setNombreRazonSocial(tbProyectoOtassBienesServiciosDetalle.getNombreProveedor());
				tbProyectoOtassDocumentoSustento.setTbProyectoOtass(
						tbProyectoOtassBienesServiciosDetalle.getTbProyectoOtassBienesServicios().getTbProyectoOtass());
				tbProyectoOtassDocumentoSustento.setNombreProyectoOtass(tbProyectoOtassBienesServiciosDetalle
						.getTbProyectoOtassBienesServicios().getTbProyectoOtass().getNombreProyectoOtass());
				tbProyectoOtassDocumentoSustento.setTbProyectoOtassZonal(tbProyectoOtassBienesServiciosDetalle
						.getTbProyectoOtassBienesServicios().getTbProyectoOtassZonal());
				tbProyectoOtassDocumentoSustento.setIdProvincia(tbProyectoOtassBienesServiciosDetalle
						.getTbProyectoOtassBienesServicios().getTbProyectoOtassZonal().getIdProvincia());
				tbProyectoOtassDocumentoSustento.setDesProvincia(tbProyectoOtassBienesServiciosDetalle
						.getTbProyectoOtassBienesServicios().getTbProyectoOtassZonal().getDesProvincia());
				tbProyectoOtassDocumentoSustento.setIdDistrito(tbProyectoOtassBienesServiciosDetalle
						.getTbProyectoOtassBienesServicios().getTbProyectoOtassZonal().getIdDistrito());
				tbProyectoOtassDocumentoSustento.setDesDistrito(tbProyectoOtassBienesServiciosDetalle
						.getTbProyectoOtassBienesServicios().getTbProyectoOtassZonal().getDesDistrito());
			}
		} else
			throw new ExceptionComercial("ID META DETALLE Y ID BIEN SERVICIO NO PUEDEN SER NULOS");

		String url = archivo == null ? null
				: huaweiClienteServicio.uploadFileTos3bucketOtassIntervencionesDocumentoSustento(archivo,
						(archivo.getOriginalFilename().replace("Ñ", "N").replace("ñ", "n")));
		System.out.println("url: " + url);

		tbProyectoOtassDocumentoSustento.setIdTipoDocumentoSustentoT(idTipoDocumentoSustentoT);
		tbProyectoOtassDocumentoSustento.setDesTipoDocumentoSustentoT(ServicioListas
				.descripcionIdObjetoTipo(servicioListas.getListaTipoDocumentoSustento(), idTipoDocumentoSustentoT));
		tbProyectoOtassDocumentoSustento.setCodigoDocumentoSustento(codigoDocumentoSustento);
		tbProyectoOtassDocumentoSustento.setFechaDocumentoSustento(fechaDocumentoSustento);
		tbProyectoOtassDocumentoSustento.setIdTipoDocumentoOrigenT(idTipoDocumentoOrigenT);
		tbProyectoOtassDocumentoSustento.setDesTipoDocumentoOrigenT(ServicioListas
				.descripcionIdObjetoTipo(servicioListas.getListaTipoDocumentoOrigen(), idTipoDocumentoOrigenT));
		tbProyectoOtassDocumentoSustento.setCodigoDocumentoOrigen(codigoDocumentoOrigen);
		tbProyectoOtassDocumentoSustento.setFechaDocumentoOrigen(fechaDocumentoOrigen);
		tbProyectoOtassDocumentoSustento.setMonto(monto);
		tbProyectoOtassDocumentoSustento.setDescripcion(descripcion);
		tbProyectoOtassDocumentoSustento.setNombreArchivo(
				archivo == null ? null : (archivo.getOriginalFilename().replace("Ñ", "N").replace("ñ", "n")));
		tbProyectoOtassDocumentoSustento.setContentType(archivo == null ? null : archivo.getContentType());
		tbProyectoOtassDocumentoSustento.setExtension(archivo == null ? null
				: archivo.getOriginalFilename().split("\\.")[(archivo.getOriginalFilename().split("\\.").length - 1)]);
		tbProyectoOtassDocumentoSustento.setUrl(url);
		tbProyectoOtassDocumentoSustento.setIdMetaDetalle(idMetaDetalle);
		tbProyectoOtassDocumentoSustento.setIdBienServicioDetalle(idBienServicioDetalle);
		tbProyectoOtassDocumentoSustento.setIdUsuarioRegistro(servicioUsuario.getDniUsuario());
		tbProyectoOtassDocumentoSustento.setFechaRegistro(Calendar.getInstance().getTime());
		s.save(tbProyectoOtassDocumentoSustento); // save: guarda y actualiza
		s.flush();
		registrarOtassLog(s,
				(registrarActualizar.equals("1")) ? Parametro.idTipoLog_REGISTRAR.getInteger()
						: Parametro.idTipoLog_ACTUALIZAR.getInteger(),
				"MANTENIMIENTO DE DOCUMENTO SUSTENTO", "tb_proyecto_otass_documento_sustento",
				tbProyectoOtassDocumentoSustento.getIdDocumentoSustento(), null,
				(registrarActualizar.equals("1")) ? null : tbProyectoOtassDocumentoSustentoAnterior.toString(),
				tbProyectoOtassDocumentoSustento.toString(), null, null, null, null);

		return buscarDocumentoSustento(s, tbProyectoOtassDocumentoSustento.getIdDocumentoSustento());
	}

	// @Override
	public List<Ota_TableBeanBinding_Documento_Sustento> buscarListaDocumentoSustento(Session s) throws Exception {
		List<Ota_TableBeanBinding_Documento_Sustento> lista_ota_TableBeanBinding_Documento_Sustento = s
				.getNamedQuery("Ota_TableBeanBinding_Documento_Sustento.sp_ota_documentos_sustento").list();
		registrarOtassLog(s, Parametro.idTipoLog_CONSULTAR.getInteger(), "MANTENIMIENTO DE DOCUMENTO SUSTENTO", null,
				null, "sp_ota_documentos_sustento", null, null, null, null, null, null);
		return lista_ota_TableBeanBinding_Documento_Sustento;
	}

	@Override
	public Ota_TableBeanBinding_Documento_Sustento buscarDocumentoSustento(Session s, Long idDocumentoSustento)
			throws Exception {
		Ota_TableBeanBinding_Documento_Sustento ota_TableBeanBinding_Documento_Sustento = s
				.createNamedQuery("Ota_TableBeanBinding_Documento_Sustento.sp_ota_documento_sustento",
						Ota_TableBeanBinding_Documento_Sustento.class)
				.setParameter(1, idDocumentoSustento).uniqueResultOptional().orElse(null);
		registrarOtassLog(s, Parametro.idTipoLog_CONSULTAR.getInteger(), "MANTENIMIENTO DE DOCUMENTO SUSTENTO", null,
				null, "sp_ota_documento_sustento(" + idDocumentoSustento + ")", null, null, null, null, null, null);
		return ota_TableBeanBinding_Documento_Sustento;
	}

	@Override
	public Ota_TableBeanBinding_Documento_Sustento buscarUltimoDocumentoSustento(Session s, Long idMetaDetalle,
			Long idBienServicioDetalle) throws Exception {
		Ota_TableBeanBinding_Documento_Sustento ota_TableBeanBinding_Documento_Sustento = s.createNamedQuery(
				"Ota_TableBeanBinding_Documento_Sustento.sp_ota_documento_sustento_datos_ultimo_documento_origen",
				Ota_TableBeanBinding_Documento_Sustento.class).setParameter(1, idMetaDetalle, StandardBasicTypes.LONG)
				.setParameter(2, idBienServicioDetalle, StandardBasicTypes.LONG).uniqueResultOptional().orElse(null);
		// registrarOtassLog(s, Parametro.idTipoLog_CONSULTAR.getInteger(),
		// "MANTENIMIENTO DE DOCUMENTO SUSTENTO", null, null,
		// "sp_ota_documento_sustento("+ idDocumentoSustento +")", null, null, null,
		// null, null, null);
		return ota_TableBeanBinding_Documento_Sustento;
	}

	@Override
	public void eliminarDocumentoSustento(Session s, Long idDocumentoSustento) throws Exception {
		TbProyectoOtassDocumentoSustento tbProyectoOtassDocumentoSustento = s
				.createNamedQuery("TbProyectoOtassDocumentoSustento.findByIdDocumentoSustento",
						TbProyectoOtassDocumentoSustento.class)
				.setParameter("idDocumentoSustento", idDocumentoSustento).uniqueResultOptional().orElse(null);
		TbProyectoOtassPersonalMetaDetalle tbProyectoOtassPersonalMetaDetalle = tbProyectoOtassDocumentoSustento
				.getTbProyectoOtassPersonalMetaDetalle();
		if (tbProyectoOtassPersonalMetaDetalle != null) {
			tbProyectoOtassPersonalMetaDetalle.setFechaMetaFinancieraEjecutada(null);
			tbProyectoOtassPersonalMetaDetalle.setMetaFinancieraEjecutada(null);
			tbProyectoOtassPersonalMetaDetalle.setTbProyectoOtassDocumentoSustento(null);
			s.merge(tbProyectoOtassPersonalMetaDetalle);
			s.flush();
		}
		s.remove(tbProyectoOtassDocumentoSustento);
		s.flush();
		registrarOtassLog(s, Parametro.idTipoLog_ELIMINAR.getInteger(), "MANTENIMIENTO DE DOCUMENTO SUSTENTO",
				"tb_proyecto_otass_documento_sustento", tbProyectoOtassDocumentoSustento.getIdDocumentoSustento(), null,
				tbProyectoOtassDocumentoSustento.toString(), null, null, null, null, null);
	}

	// ======== TbProyectoOtassBienesServicios =======

	@Override
	public Ota_TableBeanBinding_Bienes_Servicios registrarActualizarBienesServicios(Session s,
			String registrarActualizar, Long idBienServicio, Integer idTipoBienServcioT, String descripcion,
			Long idProyectoOtassZonal, Integer totalMetaFisica, Integer idUnidadMedidaMetaFisicaT,
			BigDecimal totalMetaFinanciera) throws Exception {
		TbProyectoOtassBienesServicios proyecto1 = new TbProyectoOtassBienesServicios(
				Funciones.getSiguienteCorrelativoTabla(s, "TbProyectoOtassBienesServicios", "idBienServicio"));
		TbProyectoOtassBienesServicios proyecto2 = s
				.createNamedQuery("TbProyectoOtassBienesServicios.findByIdBienServicio",
						TbProyectoOtassBienesServicios.class)
				.setParameter("idBienServicio", idBienServicio).uniqueResultOptional().orElse(null);
		TbProyectoOtassBienesServicios tbProyectoOtassBienesServicios = (registrarActualizar.equals("1")) ? proyecto1
				: proyecto2;

		TbProyectoOtassBienesServicios ttbProyectoOtassBienesServiciosAnterior = (TbProyectoOtassBienesServicios) SerializationUtils
				.clone(tbProyectoOtassBienesServicios);
		TbProyectoOtassZonal tbProyectoOtassZonal = (TbProyectoOtassZonal) s.get(TbProyectoOtassZonal.class,
				idProyectoOtassZonal);
		TbProyectoOtass tbProyectoOtass = tbProyectoOtassZonal.getTbProyectoOtass();

		tbProyectoOtassBienesServicios.setNombreProyectoOtass(tbProyectoOtass.getNombreProyectoOtass());
		tbProyectoOtassBienesServicios.setIdProvincia(tbProyectoOtassZonal.getIdProvincia());
		tbProyectoOtassBienesServicios.setDesProvincia(tbProyectoOtassZonal.getDesProvincia());
		tbProyectoOtassBienesServicios.setIdDistrito(tbProyectoOtassZonal.getIdDistrito());
		tbProyectoOtassBienesServicios.setDesDistrito(tbProyectoOtassZonal.getDesDistrito());
		tbProyectoOtassBienesServicios.setDescripcion(descripcion);
		tbProyectoOtassBienesServicios.setIdTipoBienServicioT(idTipoBienServcioT);
		tbProyectoOtassBienesServicios.setDesTipoBienServicioT(
				ServicioListas.descripcionIdObjetoTipo(servicioListas.getListaTipoBienServicio(), idTipoBienServcioT));
		tbProyectoOtassBienesServicios.setTotalEntregable(0);
		tbProyectoOtassBienesServicios.setTotalMetaFisica(totalMetaFisica);
		tbProyectoOtassBienesServicios.setIdUnidadMedidaMetaFisicaT(idUnidadMedidaMetaFisicaT);
		tbProyectoOtassBienesServicios.setDesUnidadMedidaMetaFisicaT(ServicioListas.descripcionIdObjetoTipo(
				servicioListas.getListaTipoUnidadMedidaMetaFisica(), idUnidadMedidaMetaFisicaT));
		tbProyectoOtassBienesServicios.setTotalMetaFinanciera(totalMetaFinanciera);
		tbProyectoOtassBienesServicios.setIdUsuarioRegistro(servicioUsuario.getDniUsuario());
		tbProyectoOtassBienesServicios.setFechaRegistro(Calendar.getInstance().getTime());
		tbProyectoOtassBienesServicios.setTbProyectoOtassZonal(tbProyectoOtassZonal);
		tbProyectoOtassBienesServicios.setTbProyectoOtass(tbProyectoOtass);
		s.save(tbProyectoOtassBienesServicios); // save: guarda y actualiza
		s.flush();
		registrarOtassLog(s,
				(registrarActualizar.equals("1")) ? Parametro.idTipoLog_REGISTRAR.getInteger()
						: Parametro.idTipoLog_ACTUALIZAR.getInteger(),
				"MANTENIMIENTO DE BIENES SERVICIOS", "tb_proyecto_otass_bienes_servicios",
				tbProyectoOtassBienesServicios.getIdBienServicio(), null,
				(registrarActualizar.equals("1")) ? null : ttbProyectoOtassBienesServiciosAnterior.toString(),
				tbProyectoOtassBienesServicios.toString(), null, null, null, null);
		return buscarBienesServicios(s, tbProyectoOtassBienesServicios.getIdBienServicio());
	}

	// @Override
	public List<Ota_TableBeanBinding_Bienes_Servicios> buscarListaBienesServicios(Session s) throws Exception {
		List<Ota_TableBeanBinding_Bienes_Servicios> lista_ota_TableBeanBinding_Bienes_Servicios = s
				.getNamedQuery("Ota_TableBeanBinding_Bienes_Servicios.sp_ota_bienes_servicios").list();
		registrarOtassLog(s, Parametro.idTipoLog_CONSULTAR.getInteger(), "MANTENIMIENTO DE  BIENES SERVICIOS", null,
				null, "sp_ota_bienes_servicios()", null, null, null, null, null, null);
		return lista_ota_TableBeanBinding_Bienes_Servicios;
	}

	@Override
	public Ota_TableBeanBinding_Bienes_Servicios buscarBienesServicios(Session s, Long idBienServicio)
			throws Exception {
		Ota_TableBeanBinding_Bienes_Servicios ota_TableBeanBinding_Bienes_Servicios = s
				.createNamedQuery("Ota_TableBeanBinding_Bienes_Servicios.sp_ota_bien_servicio",
						Ota_TableBeanBinding_Bienes_Servicios.class)
				.setParameter(1, idBienServicio).uniqueResultOptional().orElse(null);
		registrarOtassLog(s, Parametro.idTipoLog_CONSULTAR.getInteger(), "MANTENIMIENTO DE  BIENES SERVICIOS", null,
				null, "sp_ota_bien_servicio(" + idBienServicio + ")", null, null, null, null, null, null);
		return ota_TableBeanBinding_Bienes_Servicios;
	}

	@Override
	public void eliminarBienesServicios(Session s, Long idBienServicio) throws Exception {
		System.out.println("eliminarBienesServicios =================");
		TbProyectoOtassBienesServicios tbProyectoOtassBienesServicios = s
				.createNamedQuery("TbProyectoOtassBienesServicios.findByIdBienServicio",
						TbProyectoOtassBienesServicios.class)
				.setParameter("idBienServicio", idBienServicio).uniqueResultOptional().orElse(null);
		s.remove(tbProyectoOtassBienesServicios);
		s.flush();
		registrarOtassLog(s, Parametro.idTipoLog_ELIMINAR.getInteger(), "MANTENIMIENTO DE DOCUMENTO SUSTENTO",
				"tb_proyecto_otass_bienes_servicios", tbProyectoOtassBienesServicios.getIdBienServicio(), null,
				tbProyectoOtassBienesServicios.toString(), null, null, null, null, null);
	}

	// ======== TbProyectoOtassBienesServiciosDetalle =======

	@Override
	public Ota_TableBeanBinding_Bienes_Servicios_Meta_Detalle registrarActualizarBienesServiciosMetaDetalle(Session s,
			String registrarActualizar, Long idBienServicio, Long idBienServicioDetalle, String numDocumento,
			String nombreProveedor, Integer metaFisica, Double metaFinanciera, Integer diasPlazo, Date fechaInicio,
			Date fechaFin) throws Exception {

		TbProyectoOtassBienesServiciosDetalle proyecto2 = s
				.createNamedQuery("TbProyectoOtassBienesServiciosDetalle.findByIdBienServicioDetalle",
						TbProyectoOtassBienesServiciosDetalle.class)
				.setParameter("idBienServicioDetalle", idBienServicioDetalle).uniqueResultOptional().orElse(null);
		TbProyectoOtassBienesServiciosDetalle tbProyectoOtassBienesServiciosDetalle = (registrarActualizar
				.equals("add"))
						? new TbProyectoOtassBienesServiciosDetalle(Funciones.getSiguienteCorrelativoTabla(s,
								"TbProyectoOtassBienesServiciosDetalle", "idBienServicioDetalle"))
						: proyecto2;
		TbProyectoOtassBienesServiciosDetalle tbProyectoOtassBienesServiciosDetalleAnterior = (TbProyectoOtassBienesServiciosDetalle) SerializationUtils
				.clone(tbProyectoOtassBienesServiciosDetalle);
		TbProyectoOtassBienesServicios tbProyectoOtassBienesServicios = (TbProyectoOtassBienesServicios) s
				.get(TbProyectoOtassBienesServicios.class, idBienServicio);
		Integer totalEntregable = tbProyectoOtassBienesServicios.getTotalEntregable()
				+ ((registrarActualizar.equals("add")) ? 1 : 0);
		Integer entregable = (registrarActualizar.equals("add")) ? totalEntregable
				: tbProyectoOtassBienesServiciosDetalle.getEntregable();

		tbProyectoOtassBienesServiciosDetalle.setTbProyectoOtassBienesServicios(tbProyectoOtassBienesServicios);
		tbProyectoOtassBienesServiciosDetalle.setIdProvincia(tbProyectoOtassBienesServicios.getIdProvincia());
		tbProyectoOtassBienesServiciosDetalle.setIdDistrito(tbProyectoOtassBienesServicios.getIdDistrito());
		tbProyectoOtassBienesServiciosDetalle.setEntregable(entregable);
		tbProyectoOtassBienesServiciosDetalle.setIdTipoDocumentoT(2);
		tbProyectoOtassBienesServiciosDetalle.setDesTipoDocumentoT("RUC");
		tbProyectoOtassBienesServiciosDetalle.setNumDocumento(numDocumento);
		tbProyectoOtassBienesServiciosDetalle.setNombreProveedor(nombreProveedor);
		tbProyectoOtassBienesServiciosDetalle.setMetaFisica(metaFisica);
		tbProyectoOtassBienesServiciosDetalle.setMetaFinanciera(BigDecimal.valueOf(metaFinanciera));
		tbProyectoOtassBienesServiciosDetalle.setDiasPlazo(diasPlazo);
		tbProyectoOtassBienesServiciosDetalle.setIdUsuarioRegistro(servicioUsuario.getDniUsuario());
		tbProyectoOtassBienesServiciosDetalle.setFechaInicio(fechaInicio);
		tbProyectoOtassBienesServiciosDetalle.setFechaFin(fechaFin);
		tbProyectoOtassBienesServiciosDetalle.setFechaRegistro(Calendar.getInstance().getTime());
		tbProyectoOtassBienesServiciosDetalle.setTbProyectoOtass(tbProyectoOtassBienesServicios.getTbProyectoOtass());
		tbProyectoOtassBienesServiciosDetalle
				.setNombreProyectoOtass(tbProyectoOtassBienesServicios.getTbProyectoOtass().getNombreProyectoOtass());
		s.save(tbProyectoOtassBienesServiciosDetalle); // save: guarda y actualiza
		s.flush();

		tbProyectoOtassBienesServicios.setTotalEntregable(totalEntregable);
		s.save(tbProyectoOtassBienesServiciosDetalle);
		s.flush();
		registrarOtassLog(s,
				(registrarActualizar.equals("1")) ? Parametro.idTipoLog_REGISTRAR.getInteger()
						: Parametro.idTipoLog_ACTUALIZAR.getInteger(),
				"MANTENIMIENTO DE METAS", "tb_proyecto_otass_bienes_servicios_detalle",
				tbProyectoOtassBienesServiciosDetalle.getIdBienServicioDetalle(), null,
				(registrarActualizar.equals("1")) ? null : tbProyectoOtassBienesServiciosDetalleAnterior.toString(),
				tbProyectoOtassBienesServiciosDetalle.toString(), null, null, null, null);
		return buscarBienesServiciosMetaDetalle(s, tbProyectoOtassBienesServiciosDetalle.getIdBienServicioDetalle());
	}

	@Override
	public Ota_TableBeanBinding_Bienes_Servicios_Meta_Detalle buscarBienesServiciosMetaDetalle(Session s,
			Long idBienServicioDetalle) throws Exception {
		Ota_TableBeanBinding_Bienes_Servicios_Meta_Detalle ota_TableBeanBinding_Bienes_Servicios_Meta_Detalle = s
				.createNamedQuery(
						"Ota_TableBeanBinding_Bienes_Servicios_Meta_Detalle.sp_ota_bienes_servicios_meta_detalle",
						Ota_TableBeanBinding_Bienes_Servicios_Meta_Detalle.class)
				.setParameter(1, idBienServicioDetalle).uniqueResultOptional().orElse(null);
		registrarOtassLog(s, Parametro.idTipoLog_CONSULTAR.getInteger(), "MANTENIMIENTO DE METAS",
				"tb_proyecto_otass_bienes_servicios_detalle", null,
				"sp_ota_bienes_servicios_meta_detalle(" + idBienServicioDetalle + ")", null, null, null, null, null,
				null);
		return ota_TableBeanBinding_Bienes_Servicios_Meta_Detalle;
	}

	@Override
	public void eliminarBienesServiciosMetaDetalle(Session s, Long idBienServicioDetalle) throws Exception {
		TbProyectoOtassBienesServiciosDetalle tbProyectoOtassBienesServiciosDetalle = s
				.createNamedQuery("TbProyectoOtassBienesServiciosDetalle.findByIdBienServicioDetalle",
						TbProyectoOtassBienesServiciosDetalle.class)
				.setParameter("idBienServicioDetalle", idBienServicioDetalle).uniqueResult();
		s.remove(tbProyectoOtassBienesServiciosDetalle);
		s.flush();
		registrarOtassLog(s, Parametro.idTipoLog_ELIMINAR.getInteger(), "MANTENIMIENTO DE METAS",
				"tb_proyecto_otass_bienes_servicios_detalle",
				tbProyectoOtassBienesServiciosDetalle.getIdBienServicioDetalle(), null,
				tbProyectoOtassBienesServiciosDetalle.toString(), null, null, null, null, null);
	}

	// ================= TbProyectoOtassLog ============================

	@Override
	public void registrarOtassLog(Session s, Integer idTipoLogT, String nombreOpcion, String nombreTabla, Long idTabla,
			String nombreFuncion, String valorAnterior, String valorActual, String url, String observacion,
			String idPersona, String nombreCompleto) throws Exception {
		TbProyectoOtassLog tbProyectoOtassLog = new TbProyectoOtassLog(
				Funciones.getSiguienteCorrelativoTabla(s, "TbProyectoOtassLog", "idLog"));
		tbProyectoOtassLog.setIdTipoLogT(idTipoLogT);
		tbProyectoOtassLog
				.setDesTipoLogT(ServicioListas.descripcionIdObjetoTipo(servicioListas.getListaTipoLog(), idTipoLogT));
		tbProyectoOtassLog.setNombreOpcion(nombreOpcion);
		tbProyectoOtassLog.setNombreTabla(nombreTabla);
		tbProyectoOtassLog.setIdTtabla(idTabla);
		tbProyectoOtassLog.setNombreFuncion(nombreFuncion);
		tbProyectoOtassLog.setValorAnterior(valorAnterior);
		tbProyectoOtassLog.setValorActual(valorActual);
		tbProyectoOtassLog.setUrl(url);
		tbProyectoOtassLog.setObservacion(observacion);
		if (nombreOpcion.equals("APP")) {
			tbProyectoOtassLog.setIdUsuario(idPersona);
			tbProyectoOtassLog.setNombreCompleto(nombreCompleto);
		} else {
			tbProyectoOtassLog.setIdUsuario(servicioUsuario.getDniUsuario());
			tbProyectoOtassLog.setNombreCompleto(servicioUsuario.getNombreCompleto());
		}
		tbProyectoOtassLog.setFechaRegistro(Calendar.getInstance().getTime());
		s.save(tbProyectoOtassLog); // save: guarda y actualiza
		s.flush();
	}

	@Override
	public String exportarArchivo(Session s, String idPersona, String nombreCompleto, Long idProyectoOtass,
			String nombreArchivo, MultipartFile archivo) throws Exception {
		String url = huaweiClienteServicio.uploadFileTos3bucketOtassIntervencionesIntervencion3ArchivosExportados(
				archivo, (nombreArchivo == null ? "AVANCE_" : nombreArchivo + "_") + idPersona + "_"
						+ archivo.getOriginalFilename());
		registrarOtassLog(s, Parametro.idTipoLog_EXPORTAR.getInteger(), "APP",
				"tb_proyecto_otass_padron_detalle_visita", null, null, null, null, url, null, idPersona,
				nombreCompleto);
		System.out.println("url: " + url);
		return url;
	}

	// ======== TbProyectoOtassSaldo =======

	@Override
	public Ota_TableBeanBinding_Saldo registrarActualizarSaldo(Session s, String registrarActualizar, Long idSaldo,
			Integer idTipoSaldoT, Integer idTipoPersonalT, Integer idTipoBienServicioT, Long idProyectoOtassZonal,
			String descripcion, Integer totalMetaFisica, Integer idUnidadMedidaMetaFisicaT,
			BigDecimal totalMetaFinanciera) throws Exception {
		TbProyectoOtassSaldo proyecto1 = new TbProyectoOtassSaldo(
				Funciones.getSiguienteCorrelativoTabla(s, "TbProyectoOtassSaldo", "idSaldo"));
		TbProyectoOtassSaldo proyecto2 = s
				.createNamedQuery("TbProyectoOtassSaldo.findByIdSaldo", TbProyectoOtassSaldo.class)
				.setParameter("idSaldo", idSaldo).uniqueResultOptional().orElse(null);

		TbProyectoOtassSaldo tbProyectoOtassSaldo = (registrarActualizar.equals("1")) ? proyecto1 : proyecto2;
		TbProyectoOtassSaldo tbProyectoOtassSaldoAnterior = (TbProyectoOtassSaldo) SerializationUtils
				.clone(tbProyectoOtassSaldo);
		TbProyectoOtassZonal tbProyectoOtassZonal = (TbProyectoOtassZonal) s.get(TbProyectoOtassZonal.class,
				idProyectoOtassZonal);
		TbProyectoOtass tbProyectoOtass = tbProyectoOtassZonal.getTbProyectoOtass();

		tbProyectoOtassSaldo.setNombreProyectoOtass(tbProyectoOtass.getNombreProyectoOtass());
		tbProyectoOtassSaldo.setIdProvincia(tbProyectoOtassZonal.getIdProvincia());
		tbProyectoOtassSaldo.setDesProvincia(tbProyectoOtassZonal.getDesProvincia());
		tbProyectoOtassSaldo.setIdDistrito(tbProyectoOtassZonal.getIdDistrito());
		tbProyectoOtassSaldo.setDesDistrito(tbProyectoOtassZonal.getDesDistrito());
		tbProyectoOtassSaldo.setIdTipoSaldoT(idTipoSaldoT);
		tbProyectoOtassSaldo.setDesTipoSaldoT(
				ServicioListas.descripcionIdObjetoTipo(servicioListas.getListaTipoSaldo(), idTipoSaldoT));
		tbProyectoOtassSaldo.setIdTipoPersonalT(idTipoPersonalT);
		tbProyectoOtassSaldo.setDesTipoPersonalT(
				ServicioListas.descripcionIdObjetoTipo(servicioListas.getListaTipoPersonal(), idTipoPersonalT));
		tbProyectoOtassSaldo.setIdTipoBienServicioT(idTipoBienServicioT);
		tbProyectoOtassSaldo.setDesTipoBienServicioT(
				ServicioListas.descripcionIdObjetoTipo(servicioListas.getListaTipoBienServicio(), idTipoBienServicioT));
		tbProyectoOtassSaldo.setDescripcion(descripcion);
		tbProyectoOtassSaldo.setTotalMetaFisica(totalMetaFisica);
		tbProyectoOtassSaldo.setIdUnidadMedidaMetaFisicaT(idUnidadMedidaMetaFisicaT);
		tbProyectoOtassSaldo.setDesUnidadMedidaMetaFisicaT(ServicioListas.descripcionIdObjetoTipo(
				servicioListas.getListaTipoUnidadMedidaMetaFisica(), idUnidadMedidaMetaFisicaT));
		tbProyectoOtassSaldo.setTotalMetaFinanciera(totalMetaFinanciera);
		tbProyectoOtassSaldo.setIdUsuarioRegistro(servicioUsuario.getDniUsuario());
		tbProyectoOtassSaldo.setFechaRegistro(Calendar.getInstance().getTime());
		tbProyectoOtassSaldo.setTbProyectoOtassZonal(tbProyectoOtassZonal);
		tbProyectoOtassSaldo.setTbProyectoOtass(tbProyectoOtass);
		s.save(tbProyectoOtassSaldo); // save: guarda y actualiza
		s.flush();
		registrarOtassLog(s,
				(registrarActualizar.equals("1")) ? Parametro.idTipoLog_REGISTRAR.getInteger()
						: Parametro.idTipoLog_ACTUALIZAR.getInteger(),
				"MANTENIMIENTO DE SALDO", "tb_PK_SP_RAIZ_TABLA_saldo", tbProyectoOtassSaldo.getIdSaldo(), null,
				(registrarActualizar.equals("1")) ? null : tbProyectoOtassSaldoAnterior.toString(),
				tbProyectoOtassSaldo.toString(), null, null, null, null);
		return buscarSaldo(s, tbProyectoOtassSaldo.getIdSaldo());
	}

	@Override
	public List<Ota_TableBeanBinding_Saldo> buscarSaldos(Session s) throws Exception {
		List<Ota_TableBeanBinding_Saldo> lista_ota_TableBeanBinding_Saldo = s
				.getNamedQuery("Ota_TableBeanBinding_Saldo.sp_ota_saldos").list();
		// registrarOtassLog(s, Parametro.idTipoLog_CONSULTAR.getInteger(),
		// "MANTENIMIENTO DE SALDO", null, null, "sp_ota_saldos()", null, null, null,
		// null, null, null);
		return lista_ota_TableBeanBinding_Saldo;
	}

	@Override
	public Ota_TableBeanBinding_Saldo buscarSaldo(Session s, Long idSaldo) throws Exception {
		Ota_TableBeanBinding_Saldo ota_TableBeanBinding_Saldo = (Ota_TableBeanBinding_Saldo) s
				.createNamedQuery("Ota_TableBeanBinding_Saldo.sp_ota_saldo", Ota_TableBeanBinding_Saldo.class)
				.setParameter(1, idSaldo).uniqueResultOptional().orElse(null);
		registrarOtassLog(s, Parametro.idTipoLog_CONSULTAR.getInteger(), "MANTENIMIENTO DE SALDO", null, null,
				"sp_ota_saldo(" + idSaldo + ")", null, null, null, null, null, null);
		return ota_TableBeanBinding_Saldo;
	}

	@Override
	public void eliminarSaldo(Session s, Long idSaldo) throws Exception {
		System.out.println("eliminarSaldo =================");
		TbProyectoOtassSaldo tbProyectoOtassSaldo = s
				.createNamedQuery("TbProyectoOtassSaldo.findByIdSaldo", TbProyectoOtassSaldo.class)
				.setParameter("idSaldo", idSaldo).uniqueResult();
		s.remove(tbProyectoOtassSaldo);
		s.flush();
		registrarOtassLog(s, Parametro.idTipoLog_ELIMINAR.getInteger(), "MANTENIMIENTO DE SALDO",
				"tb_proyecto_otass_saldo", tbProyectoOtassSaldo.getIdSaldo(), null, tbProyectoOtassSaldo.toString(),
				null, null, null, null, null);
	}

	// ========== INTERVENCION 5 ================

//    @Override
	public void registrarVisitaI5(Session s, String versionApp, String idTipoOperacionFormularioT,
			Long idPadronDetalleVisita, TO_FichaCatastral_Otass toFichaCatastralOtass) throws Exception {
		System.out.println("registrarVisitaI5 =================");
		if (!servicioParametros.getParametro("VERSION_APP_SISGECO_OTASS").equals(versionApp))
			throw new ExceptionComercial("APP DESACTUALIZADA. INSTALE LA VERSION MAS RECIENTE");
		TbProyectoOtassPadronDetalleVisita proyecto2 = s
				.createNamedQuery("TbProyectoOtassPadronDetalleVisita.findByIdPadronDetalleVisita",
						TbProyectoOtassPadronDetalleVisita.class)
				.setParameter("idPadronDetalleVisita", idPadronDetalleVisita).uniqueResultOptional().orElse(null);
		TbProyectoOtassPadronDetalleVisita proyecto1 = new TbProyectoOtassPadronDetalleVisita(Funciones
				.getSiguienteCorrelativoTabla(s, "TbProyectoOtassPadronDetalleVisita", "idPadronDetalleVisita"));

		TbProyectoOtassPadronDetalleVisita tbProyectoOtassPadronDetalleVisita = (idTipoOperacionFormularioT.equals("1"))
				? proyecto1
				: proyecto2;
		TbProyectoOtassPadronDetalleVisita tbProyectoOtassPadronDetalleVisitaAnterior = (TbProyectoOtassPadronDetalleVisita) SerializationUtils
				.clone(tbProyectoOtassPadronDetalleVisita);
		/*
		 * if(idTipoOperacionFormularioT.equals("1")){ // REGISTRAR
		 * System.out.println("REGISTRAR"); TbSuministro tbSuministro = (TbSuministro)
		 * s.get(TbSuministro.class, toFichaCatastralOtass.getNumInscripcion());
		 * TbProyectoOtassActividad tbProyectoOtassActividad =
		 * (TbProyectoOtassActividad) s.get(TbProyectoOtassActividad.class,
		 * toFichaCatastralOtass.getIdActividad()); String desEstadoVisitaT =
		 * ServicioListas.descripcionIdObjetoTipo(servicioListas.getListaEstadoVisita(),
		 * toFichaCatastralOtass.getIdEstadoVisitaT());
		 * tbProyectoOtassPadronDetalleVisita.setNumInscripcion(toFichaCatastralOtass.
		 * getNumInscripcion());
		 * tbProyectoOtassPadronDetalleVisita.setIdProvincia(tbSuministro.getIdProvincia
		 * ());
		 * tbProyectoOtassPadronDetalleVisita.setIdDistrito(tbSuministro.getIdDistrito()
		 * ); tbProyectoOtassPadronDetalleVisita.setTbProyectoOtassActividad(
		 * tbProyectoOtassActividad);
		 * tbProyectoOtassPadronDetalleVisita.setDesActividad(tbProyectoOtassActividad.
		 * getDescripcion());
		 * tbProyectoOtassPadronDetalleVisita.setIdEstadoVisitaT(toFichaCatastralOtass.
		 * getIdEstadoVisitaT());
		 * tbProyectoOtassPadronDetalleVisita.setDesEstadoVisitaT(desEstadoVisitaT); //
		 * tbProyectoOtassPadronDetalleVisita.setIdAccionSugeridaRealizarT(
		 * fichaCatastralOtass.getIdAccionSugeridaRealizarT()); //
		 * tbProyectoOtassPadronDetalleVisita.setDesAccionSugeridaRealizarT(
		 * ServicioListas.descripcionIdObjetoTipo(servicioListas.
		 * getlistaAccionSugeridaRealizar(), idAccionSugeridaRealizarT)); //
		 * tbProyectoOtassPadronDetalleVisita.setIdPersonaGasfitero(idPersonaGasfitero);
		 * // tbProyectoOtassPadronDetalleVisita.setIdRespuestaSuministroTieneAguaT(
		 * idRespuestaSuministroTieneAguaT); //
		 * tbProyectoOtassPadronDetalleVisita.setDesRespuestaSuministroTieneAguaT(
		 * ServicioListas.descripcionIdObjetoTipo(servicioListas.
		 * getlistaRespuestaSuministroTieneAgua(), idRespuestaSuministroTieneAguaT)); //
		 * tbProyectoOtassPadronDetalleVisita.setObservacion(observacion);
		 * tbProyectoOtassPadronDetalleVisita.setFechaVisita(Calendar.getInstance().
		 * getTime());
		 * tbProyectoOtassPadronDetalleVisita.setFechaRegistro(Calendar.getInstance().
		 * getTime());
		 * tbProyectoOtassPadronDetalleVisita.setIdPersona(toFichaCatastralOtass.
		 * getIdPersona());
		 * tbProyectoOtassPadronDetalleVisita.setNombreCompleto(toFichaCatastralOtass.
		 * getNombreCompleto());
		 * tbProyectoOtassPadronDetalleVisita.setLongitud(toFichaCatastralOtass.
		 * getLongitud());
		 * tbProyectoOtassPadronDetalleVisita.setLatitud(toFichaCatastralOtass.
		 * getLatitud());
		 * tbProyectoOtassPadronDetalleVisita.setLectura(toFichaCatastralOtass.
		 * getLectura()); //
		 * tbProyectoOtassPadronDetalleVisita.setNumNotificacion(fichaCatastralOtass.
		 * getNumNotificacion()); //
		 * tbProyectoOtassPadronDetalleVisita.setNumCompromisoPago(fichaCatastralOtass.
		 * getNumCompromisoPago()); //
		 * tbProyectoOtassPadronDetalleVisita.setNumPapeleta(numPapeleta);
		 * tbProyectoOtassPadronDetalleVisita.setIdTipoDocumentoResponsablePredioT(
		 * idTipoDocumentoResponsablePredioT);
		 * tbProyectoOtassPadronDetalleVisita.setNumDocumentoResponsablePredio(
		 * numDocumentoResponsablePredio);
		 * tbProyectoOtassPadronDetalleVisita.setNombreCompletoResponsablePredio(
		 * nombreCompletoResponsablePredio);
		 * tbProyectoOtassPadronDetalleVisita.setNumCelularResponsablePredio(
		 * numCelulaResponsablePredio);
		 * tbProyectoOtassPadronDetalleVisita.setEmailResponsablePredio(
		 * emailResponsablePredio);
		 * tbProyectoOtassPadronDetalleVisita.setFlagUsoQr(flagUsoQr);
		 * tbProyectoOtassPadronDetalleVisita.setObservacion(observacion);
		 * tbProyectoOtassPadronDetalleVisita.setIdSituacionConaguaTMomentoVisita(
		 * idSituacionConaguaTMomentoVisita);
		 * tbProyectoOtassPadronDetalleVisita.setDesSituacionConaguaTMomentoVisita(
		 * desSituacionConaguaTMomentoVisita);
		 * tbProyectoOtassPadronDetalleVisita.setNumMesesDeudaMomentoVisita(
		 * numMesesDeudaMomentoVisita);
		 * tbProyectoOtassPadronDetalleVisita.setMontoDeudaMomentoVisita(
		 * montoDeudaMomentoVisita);
		 * tbProyectoOtassPadronDetalleVisita.setSaldoCtaCteMomentoVisita(
		 * saldoCtaCteMomentoVisita);
		 * tbProyectoOtassPadronDetalleVisita.setFlagAnulado(Boolean.FALSE);
		 * tbProyectoOtassPadronDetalleVisita.setNumEdiciones(0);
		 * tbProyectoOtassPadronDetalleVisita.setTbProyectoOtass(new
		 * TbProyectoOtass(idProyectoOtass));
		 * tbProyectoOtassPadronDetalleVisita.setTbProyectoOtassZonal(new
		 * TbProyectoOtassZonal(idProyectoOtassZonal));
		 * s.save(tbProyectoOtassPadronDetalleVisita);
		 * 
		 * String urls = ""; System.out.println("listaFotos.size(): " +
		 * listaFotos.size()); Integer cantidadFotos = 0; if(listaFotos.size() > 0){ for
		 * (MultipartFile foto : listaFotos) {
		 * if(foto.getOriginalFilename().trim().length()>0){
		 * System.out.println("(foto != null)"); String url =
		 * huaweiClienteServicio.uploadFileTos3bucketOtassIntervencionesIntervencion3(
		 * foto, numInscripcion + "_"+ idPersona + "_" + foto.getOriginalFilename());
		 * urls = urls + url + ","; //System.out.println("URL: " + url);
		 * TbProyectoOtassPadronDetalleVisitaDocumentosAdjuntos
		 * tbProyectoOtassPadronDetalleVisitaDocumentosAdjuntos = new
		 * TbProyectoOtassPadronDetalleVisitaDocumentosAdjuntos(); Long
		 * idDocumentoAdjunto = Funciones.getSiguienteCorrelativoTabla(s,
		 * "TbProyectoOtassPadronDetalleVisitaDocumentosAdjuntos",
		 * "idDocumentoAdjunto"); System.out.println("idDocumentoAdjunto: " +
		 * idDocumentoAdjunto);
		 * tbProyectoOtassPadronDetalleVisitaDocumentosAdjuntos.setIdDocumentoAdjunto(
		 * idDocumentoAdjunto); tbProyectoOtassPadronDetalleVisitaDocumentosAdjuntos.
		 * setTbProyectoOtassPadronDetalleVisita(tbProyectoOtassPadronDetalleVisita);
		 * tbProyectoOtassPadronDetalleVisitaDocumentosAdjuntos.
		 * setIdTipoDocumentoAdjuntoT("1");
		 * tbProyectoOtassPadronDetalleVisitaDocumentosAdjuntos.
		 * setDesTipoDocumentoAdjuntoT("FOTOGRAFIA");
		 * tbProyectoOtassPadronDetalleVisitaDocumentosAdjuntos.setUrl(url);
		 * tbProyectoOtassPadronDetalleVisitaDocumentosAdjuntos.setContentType(foto.
		 * getContentType());
		 * tbProyectoOtassPadronDetalleVisitaDocumentosAdjuntos.setExtension(foto.
		 * getOriginalFilename().split("\\.")[(foto.getOriginalFilename().split("\\.").
		 * length - 1)]);
		 * tbProyectoOtassPadronDetalleVisitaDocumentosAdjuntos.setNombreArchivo(foto.
		 * getOriginalFilename());
		 * tbProyectoOtassPadronDetalleVisitaDocumentosAdjuntos.setNumInscripcion(
		 * numInscripcion);
		 * s.save(tbProyectoOtassPadronDetalleVisitaDocumentosAdjuntos);
		 * cantidadFotos++; } } } //System.out.println("urls. " + urls);
		 * tbProyectoOtassPadronDetalleVisita.setUrls(urls.length() > 0 ?
		 * urls.substring(0, urls.length() - 1) : urls);
		 * tbProyectoOtassPadronDetalleVisita.setNumDocumentosAdjuntos(cantidadFotos);
		 * s.flush(); System.out.println("SE_REGISTRO_VISITA: " + numInscripcion);
		 * registrarOtassLog(s, Parametro.idTipoLog_REGISTRAR.getInteger(), "APP",
		 * "tb_proyecto_otass_padron_detalle_visita",
		 * tbProyectoOtassPadronDetalleVisita.getIdPadronDetalleVisita(), null, null,
		 * tbProyectoOtassPadronDetalleVisita.toString(), null, null, idPersona,
		 * nombreCompleto); }
		 */
	}

	@Override
	public void registrarVisitaI5(Session s, TO_FichaCatastral_Otass toFichaCatastralOtass) throws Exception {
		throw new UnsupportedOperationException("Not supported yet."); // To change body of generated methods, choose
																		// Tools | Templates.
	}

	// =====================================

	public Ota_TableBeanBinding_Documento_Sustento pruebaSubirArchivoObs(@RequestParam("archivo") MultipartFile archivo)
			throws IOException {

		System.out.println("========== SE VA A GUARDAR LA FOTO");
		// String urlS3 = archivo == null ? null :
		// amazonClienteServicio.uploadFileTos3bucketOtassIntervencionesDocumentoSustento(archivo,
		// (archivo.getOriginalFilename().replace("Ñ", "N").replace("ñ", "n")));
		// System.out.println(">>> S3 url: " + urlS3);
		// System.out.println("=======================================");
		String urlOBS = archivo == null ? null
				: huaweiClienteServicio.uploadFileTos3bucketOtassIntervencionesDocumentoSustento(archivo,
						(archivo.getOriginalFilename().replace("Ñ", "N").replace("ñ", "n")));
		System.out.println(">>> OBS url: " + urlOBS);
		return null;
	}
}
