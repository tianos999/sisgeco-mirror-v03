/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package reclamos.dao;

import java.math.BigInteger;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.hibernate.HibernateException;
import org.hibernate.Session;
import org.hibernate.Transaction;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import comercial.entity.TbClienteOficinaVirtual;
import comercial.entity.TbComportamientoComercial;
import comercial.entity.TbReclamo;
import comercial.entity.TbReclamoInspeccionExterna;
import comercial.entity.TbReclamoInspeccionInterna;
import comercial.entity.TbReclamoInspeccionPersona;
import comercial.entity.TbReclamoMedidorPc;
import comercial.entity.TbReclamosResolucionesExtemporaneas;
import comercial.entity.TbRecursoReconsideracion;
import comercial.entity.TbRecursoReconsideracionDetalleRecibos;
import comercial.entity.TbRecursoReconsideracionMesesReclamados;
import comercial.entity.TbRecursoReconsideracionPruebas;
import comercial.entity.TbRecursoReconsideracionSolicitante;
import comercial.entity.TbSeguimientoRecursoReconsideracion;
import comercial.helper.Constantes;
import comercial.helper.Parametro;
import net.sf.jasperreports.engine.JasperPrint;
import seguridad.servicios.ServicioUsuario;
import servicio.AmazonClienteServicio;
import servicio.HuaweiClienteServicio;
import servicio.PlantillaServicio;
import sisgeco.mail.EnviaMail;

/**
 *
 * @author pjatoche
 */
@Repository
public class ReconsideracionDao implements ReconsideracionDaoLocal {

	@Autowired
	private ServicioUsuario servicioUsuario;
	@Autowired
	private EnviaMail mensajero;
	@Autowired
	private AmazonClienteServicio amazonClienteServicio;
	@Autowired
	private HuaweiClienteServicio huaweiClienteServicio;
	@Autowired
	private PlantillaServicio plantillaServicio;
	private static Logger verlog = LoggerFactory.getLogger(ReconsideracionDao.class);

	private void derivarReconsideracionDespuesDeRegistrar(Session s,
			TbRecursoReconsideracion tbRecursoReconsideracion) {
		TbSeguimientoRecursoReconsideracion tbSeguimientoRecursoRecosideracion = new TbSeguimientoRecursoReconsideracion();
		tbSeguimientoRecursoRecosideracion.setTbRecursoReconsideracion(tbRecursoReconsideracion);
		tbSeguimientoRecursoRecosideracion
				.setFechaTareaRealizada(tbRecursoReconsideracion.getFechaRecursoReconsideracion());
		tbSeguimientoRecursoRecosideracion.setIdAreaActualT(Parametro.IdArea_COMERCIALIZACION.getVal());
		tbSeguimientoRecursoRecosideracion.setTareaAreaActual("REGISTRAR RECURSO DE RECONSIDERACION");
		tbSeguimientoRecursoRecosideracion.setIdAreaSiguienteT(Parametro.IdArea_COMERCIALIZACION.getVal());
		tbSeguimientoRecursoRecosideracion.setTareaAreaSiguiente("EVALUAR RECURSO DE RECONSIDERACION");
		tbSeguimientoRecursoRecosideracion
				.setFechaSeguimiento(tbRecursoReconsideracion.getFechaRecursoReconsideracion());
		tbSeguimientoRecursoRecosideracion.setIdUsuario(tbRecursoReconsideracion.getDniUsuario());
		s.persist(tbSeguimientoRecursoRecosideracion);
		s.flush();

		tbRecursoReconsideracion.setNumSeguimientoUlt(
				tbSeguimientoRecursoRecosideracion.getIdCorrSeguimientoRecursoReconsideracion().intValue());
		tbRecursoReconsideracion.setFechaSeguimientoUlt(tbSeguimientoRecursoRecosideracion.getFechaSeguimiento());
		s.merge(tbSeguimientoRecursoRecosideracion);
		s.flush();
	}

	@Override
	public void registrarRecursoReconsideracion(Session s, TbRecursoReconsideracion tbRecursoReconsideracion,
			TbRecursoReconsideracionSolicitante tbRecursoReconsideracionSolicitante,
			List<TbRecursoReconsideracionPruebas> listaTbRecursoReconsideracionPruebas,
			List<TbRecursoReconsideracionMesesReclamados> listaReconsideracionMesesReclamadoses,
			List<TbRecursoReconsideracionDetalleRecibos> listaReconsideracionDetalleReciboses,
			TbReclamoInspeccionExterna tbReclamoInspeccionExterna,
			TbReclamoInspeccionInterna tbReclamoInspeccionInterna,
			TbReclamoInspeccionPersona tbReclamoInspeccionPersona,
			TbReclamosResolucionesExtemporaneas tbReclamosResolucionesExtemporaneas,
			TbReclamoMedidorPc tbReclamoMedidorPc) throws Exception {
		Transaction transaction = s.beginTransaction();
		try {
			s.persist(tbRecursoReconsideracion);
			TbReclamo tbReclamo = tbRecursoReconsideracion.getTbReclamo();
			tbReclamo.setIdEstadoReclamoT(Parametro.IdEstadoReclamo_RECONSIDERACION.getVal());
			s.persist(tbReclamo);
			tbRecursoReconsideracionSolicitante
					.setIdCorrRecursoReconsideracion(tbRecursoReconsideracion.getIdCorrRecursoReconsideracion());
			tbRecursoReconsideracionSolicitante.setTbRecursoReconsideracion(tbRecursoReconsideracion);
			s.persist(tbRecursoReconsideracionSolicitante);
			for (TbRecursoReconsideracionPruebas tbRecursoReconsideracionPruebas : listaTbRecursoReconsideracionPruebas) {
				tbRecursoReconsideracionPruebas.setTbRecursoReconsideracion(tbRecursoReconsideracion);
				s.persist(tbRecursoReconsideracionPruebas);
			}
			for (TbRecursoReconsideracionDetalleRecibos tbRecursoReconsideracionDetalleRecibos : listaReconsideracionDetalleReciboses) {
				tbRecursoReconsideracionDetalleRecibos.setTbRecursoReconsideracion(tbRecursoReconsideracion);
				s.persist(tbRecursoReconsideracionDetalleRecibos);
			}
			for (TbRecursoReconsideracionMesesReclamados tbRecursoReconsideracionMesesReclamados : listaReconsideracionMesesReclamadoses) {
				tbRecursoReconsideracionMesesReclamados.setTbRecursoReconsideracion(tbRecursoReconsideracion);
				s.persist(tbRecursoReconsideracionMesesReclamados);
			}
			if (tbReclamoMedidorPc != null) {
				tbReclamoMedidorPc.setTbRecursoReconsideracion(tbRecursoReconsideracion);
				s.persist(tbReclamoMedidorPc);
			}
			Boolean flagUsuarioSolicitaInspeccion = tbRecursoReconsideracion.getFlagUsuarioSolicitaInspeccion();
			verlog.debug("flagUsuarioSolicitaInspeccion: " + flagUsuarioSolicitaInspeccion);
			if (flagUsuarioSolicitaInspeccion != null && Boolean.TRUE.equals(flagUsuarioSolicitaInspeccion)) {
				s.persist(tbReclamoInspeccionPersona);
				tbReclamoInspeccionExterna.setTbRecursoReconsideracion(tbRecursoReconsideracion);
				tbReclamoInspeccionInterna.setTbRecursoReconsideracion(tbRecursoReconsideracion);
				tbReclamoInspeccionInterna.setIdCorrTbReclamoInspeccionPersona(
						BigInteger.valueOf(tbReclamoInspeccionPersona.getIdCorrTbReclamoInspeccionPersona()));
				tbReclamoInspeccionExterna.setIdCorrTbReclamoInspeccionPersona(
						BigInteger.valueOf(tbReclamoInspeccionPersona.getIdCorrTbReclamoInspeccionPersona()));
				s.persist(tbReclamoInspeccionExterna);
				s.persist(tbReclamoInspeccionInterna);
				tbReclamoInspeccionPersona.setTbReclamoInspeccionExterna(tbReclamoInspeccionExterna);
				tbReclamoInspeccionPersona.setTbReclamoInspeccionInterna(tbReclamoInspeccionInterna);
				s.merge(tbReclamoInspeccionPersona);
			}
			if (tbRecursoReconsideracion.getFlagEsExtemporaneo()) {// Si es null -> esExtemporanea
				tbReclamosResolucionesExtemporaneas.setIdCorrTbReclamosResolucionesExtemporaneas(
						tbRecursoReconsideracion.getIdCorrRecursoReconsideracion());
				tbReclamosResolucionesExtemporaneas.setTbRecursoReconsideracion(tbRecursoReconsideracion);
				s.persist(tbReclamosResolucionesExtemporaneas);
			}
			s.flush();
			derivarReconsideracionDespuesDeRegistrar(s, tbRecursoReconsideracion);
			registrarComportamientoComercialReconsideracion(s, tbRecursoReconsideracion);
			// enviarRecursoReconsideracionPorEmail(s, tbRecursoReconsideracion,
			// tbRecursoReconsideracionSolicitante);
			transaction.commit();
		} catch (RuntimeException e) {
			verlog.warn("registrarRecurso de Reconsideracion,-------->" + e.getMessage());
			if (transaction != null) {
				transaction.rollback();
			}
			throw e;
		}
	}

	private void enviarRecursoReconsideracionPorEmail(Session s, TbRecursoReconsideracion tbRecursoReconsideracion,
			TbRecursoReconsideracionSolicitante tbRecursoReconsideracionSolicitante) throws Exception {
		if (Parametro.idTipoPlataformaT_PAGINA_WEB.getInteger()
				.equals(tbRecursoReconsideracion.getIdTipoPlataformaT())) { // REGISTRADO POR OFICINA VIRTUAL
			Map<String, Object> parametrosEmail = new HashMap<String, Object>();
			Map<String, byte[]> documentosAdjuntosParaMacPorRecursoReconsideracionOV = new HashMap<String, byte[]>();
			Map parametrosReporteRecursoReconsideracion = new HashMap();
			JasperPrint jpFormatoReclamo;

			String descProvincia = servicioUsuario.getDescripcionProvincia(tbRecursoReconsideracion.getIdProvincia());
			String descDistrito = servicioUsuario.getDescripcionDistrito(tbRecursoReconsideracion.getIdProvincia(),
					tbRecursoReconsideracion.getIdDistrito());
			String desNumInscripcion = tbRecursoReconsideracion.getNumInscripcion() == null ? ""
					: " DEL SUMINISTRO Nro " + tbRecursoReconsideracion.getNumInscripcion();
			TbReclamo tbReclamo = tbRecursoReconsideracion.getTbReclamo();
			String desTipologia = tbReclamo.getTbTipoReclamoProblema().getDescripcion();

			parametrosEmail.put("MENSAJE",
					Constantes.RRR_MENSAJE_CUERPO_EMAIL_REGISTRO
							+ tbRecursoReconsideracion.getIdCorrRecursoReconsideracion() + desNumInscripcion + " DE "
							+ descProvincia + " - " + descDistrito);
			parametrosEmail.put("SUB_MENSAJE",
					Constantes.getRRRMensajeCuerpoEmail2(tbRecursoReconsideracion.getIdCorrRecursoReconsideracion(),
							tbReclamo.getIdCorrReclamo(), desTipologia));

			String idTipoDocumentoT = tbRecursoReconsideracionSolicitante.getIdTipoDocumentoT();
			String idCliente = tbRecursoReconsideracionSolicitante.getIdCliente();
			Long numInscripcion = tbRecursoReconsideracion.getNumInscripcion();
			TbClienteOficinaVirtual tbClienteOficinaVirtual = s
					.createNamedQuery("TbClienteOficinaVirtual.findByNumDocumentoClienteNumInscripcionConfirmado", TbClienteOficinaVirtual.class)
					.setParameter("idTipoDocumentoT", idTipoDocumentoT)
					.setParameter("idCliente", idCliente)
					.setParameter("numInscripcion", numInscripcion)
					.setParameter("flagConfirmado", true)
					.setMaxResults(1)
					.uniqueResultOptional()
					.orElse(null);
			
			String urlImagenDocumentoIdentidad = tbClienteOficinaVirtual.getUrlImagenDocumentoIdentidad();
			String extension = urlImagenDocumentoIdentidad.split("\\.")[urlImagenDocumentoIdentidad.split("\\.").length
					- 1];
			String nombreArchivoDocumentoIdentidad = Parametro.getTipoDocumento(idTipoDocumentoT).getDescripcion() + " "
					+ idCliente + "." + extension;
			String textoOV = " EN LA OFICINA VIRTUAL DE EPS GRAU S.A. ";
			String mensaje = plantillaServicio.procesarPlantilla(
					Constantes.PLANTILLA_RESPUESTA_REGISTRO_RECURSO_RECONSIDERACION, parametrosEmail);
			String anexoTituloMensaje = "(" + Constantes.RRR_CODIGO_PARA_CORREO + "/" + descProvincia + " - "
					+ descDistrito + ")";
			String tituloEmailASolicitante = Constantes.RRR_MENSAJE_CUERPO_EMAIL_REGISTRO + tbReclamo.getIdCorrReclamo()
					+ textoOV;
			String tituloEmailAMacReclamoOV = Constantes.RRR_MENSAJE_CUERPO_EMAIL_REGISTRO
					+ tbReclamo.getIdCorrReclamo() + textoOV + anexoTituloMensaje;
			String emailZonal = servicioUsuario.getEmailZonal(tbRecursoReconsideracion.getIdProvincia());
			String passwordZonal = servicioUsuario.getPasswordEmailZonal(tbRecursoReconsideracion.getIdProvincia());

			parametrosReporteRecursoReconsideracion.put("num_reclamo", tbReclamo.getIdCorrReclamo());
			parametrosReporteRecursoReconsideracion.put("duplicado", false);
			parametrosReporteRecursoReconsideracion.put("SUBREPORT_DIR", helper.Utiles_Recursos.getSUBREPORT_DIR());
//            jpFormatoReclamo = reporteDAOLocal.generarReporte(s, esReclamoVMA ? "Rep_MAC_FormatoReclamoReferidoVMA_Nuevo.jasper" : "Rep_MAC_Reclamo_Presentacion.jasper", parametrosReporteReclamo);
//            archivoFormatoReclamo = JasperExportManager.exportReportToPdf(jpFormatoReclamo);
//            String nombreArchivoFormatoReclamo = "RECLAMO Nro " + tbReclamo.getIdCorrReclamo() + ".pdf";
//            documentosAdjuntos.put(nombreArchivoFormatoReclamo, archivoFormatoReclamo); 

//            byte[] archivoDocumentoIdentidad = huaweiClienteServicio.downloadFileTos3bucket(urlImagenDocumentoIdentidad);
//            documentosAdjuntosParaMacPorRecursoReconsideracionOV.put(nombreArchivoFormatoReclamo, archivoFormatoReclamo);
//            documentosAdjuntosParaMacPorRecursoReconsideracionOV.put(nombreArchivoDocumentoIdentidad, archivoDocumentoIdentidad);
//            System.out.println("=== SE ENVIARA CORREO A SOLICITANTE");
//            if (!mensajero.sendEmailDesdeNuevoCorreo(emailZonal, passwordZonal, tbRecursoReconsideracionSolicitante.getEmail().trim(), tituloEmailASolicitante, mensaje, null, null, null, documentosAdjuntos)) throw new ExceptionComercial("OCURRIÓ UN ERROR AL ENVIAR CORREO POR REGISTRO DE RECLAMO");
//            System.out.println("=== SE ENVIARA CORREO A SISGECO");
//            if (!mensajero.sendEmailDesdeNuevoCorreo(emailZonal, passwordZonal, Constantes.CORREO_SISGECO, tituloEmailASolicitante, mensaje, null, null, null, documentosAdjuntos)) throw new ExceptionComercial("OCURRIÓ UN ERROR AL ENVIAR CORREO POR REGISTRO DE RECLAMO");                        
//            System.out.println("=== SE ENVIARA CORREO A ZONAL");
//            if (!mensajero.sendEmail(emailZonal, tituloEmailAMacReclamoOV, mensaje, null, null, null, documentosAdjuntosParaMacPorReclamoOV)) throw new ExceptionComercial("OCURRIÓ UN ERROR AL ENVIAR CORREO POR REGISTRO DE RECLAMO");            
		}
		System.out.println("=== CORREOS ENVIADO ===");
	}

	private void registrarComportamientoComercialReconsideracion(Session s,
			TbRecursoReconsideracion tbRecursoReconsideracion) {
		// REGISTRANDO COMPORTAMIENTO COMERCIAL
		if (tbRecursoReconsideracion.getNumInscripcion() != null) {
			TbComportamientoComercial comportamientoComercial = new TbComportamientoComercial();
			comportamientoComercial.setDescripcion("REGISTRO DE RECURSO DE RECONSIDERACIÓN DE RECLAMO Nro "
					+ tbRecursoReconsideracion.getTbReclamo().getIdCorrReclamo() + " POR USUARIO "
					+ servicioUsuario.getDniUsuario() + " - " + servicioUsuario.getUsuarioLogueado());
			comportamientoComercial.setFechaProceso(tbRecursoReconsideracion.getFechaRecursoReconsideracion());
			comportamientoComercial.setIdTipoAnexo(Parametro.IdAnexo_RECURSO_RECONSIDERACION.getVal());
			comportamientoComercial.setNumAnexo("" + tbRecursoReconsideracion.getIdCorrRecursoReconsideracion());
			comportamientoComercial.setTbSuministro(tbRecursoReconsideracion.getTbReclamo().getTbSuministro());
			s.persist(comportamientoComercial);
		}
	}

	@Override
	public void derivarRecursoReconsideracion(Session s,
			TbSeguimientoRecursoReconsideracion tbSeguimientoRecursoRecosideracion) {
		Transaction tx = s.beginTransaction();
		tx.begin();
		try {
			s.persist(tbSeguimientoRecursoRecosideracion);
			TbRecursoReconsideracion tbRecursoReconsideracion = tbSeguimientoRecursoRecosideracion
					.getTbRecursoReconsideracion();
			tbRecursoReconsideracion.setNumSeguimientoUlt(
					tbSeguimientoRecursoRecosideracion.getIdCorrSeguimientoRecursoReconsideracion().intValue());
			tbRecursoReconsideracion.setFechaSeguimientoUlt(tbSeguimientoRecursoRecosideracion.getFechaSeguimiento());
			s.merge(tbRecursoReconsideracion);
			s.flush();
			tx.commit();
		} catch (HibernateException e) {
			verlog.warn("ReclamoDao --->" + e.getMessage());
			if (tx != null)
				tx.rollback();
			throw e;
		}
	}
}
