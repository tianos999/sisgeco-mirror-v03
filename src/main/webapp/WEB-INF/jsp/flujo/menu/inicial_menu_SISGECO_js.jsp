<%-- 
    Document   : inicial_menu_MAC
    Created on : 25/06/2014, 04:58:57 PM
    Author     : USUARIO
--%>

<%@page contentType="text/html" pageEncoding="windows-1252"%>
<%@taglib prefix="security" uri="http://www.springframework.org/security/tags" %>

<!DOCTYPE html>
<security:authorize access="hasAuthority('PERFIL_SISGECO')">
	
	<security:authorize access="hasAnyAuthority('PERFIL_CM_AC_CON','PERFIL_MAC')">
		<!-- JQPLOT -->
		<link rel="stylesheet" type="text/css" href="resources/css/jqchart/jquery.jqplot.min.css?1.0.9" />
		<script language="javascript" type="text/javascript" src="resources/js/jqchart/jquery.jqplot.min.js?1.0.9" type="text/javascript"></script>
		<script language="javascript" type="text/javascript" src="resources/js/jqchart/jqplot.cursor.min.js?1.0.9" type="text/javascript"></script>
		<script language="javascript" type="text/javascript" src="resources/js/jqchart/jqplot.highlighter.min.js?1.0.9" type="text/javascript"></script>
		<script language="javascript" type="text/javascript" src="resources/js/jqchart/jqplot.canvasTextRenderer.min.js?1.0.9" type="text/javascript"></script>
		<script language="javascript" type="text/javascript" src="resources/js/jqchart/jqplot.canvasAxisTickRenderer.min.js?1.0.9" type="text/javascript"></script>
		<script language="javascript" type="text/javascript" src="resources/js/jqchart/jqplot.pointLabels.min.js?1.0.9" type="text/javascript"></script>
		<script language="javascript" type="text/javascript" src="resources/js/jqchart/jqplot.dateAxisRenderer.min.js?1.0.9" type="text/javascript"></script>
		<script language="javascript" type="text/javascript" src="resources/js/jqchart/jqplot.canvasAxisLabelRenderer.min.js?1.0.9" type="text/javascript"></script>
	</security:authorize>
	
	<!-- MODULOS -->
	<security:authorize access="hasAuthority('PERFIL_MAC')">
	    <%@include file="inicial_menu_MAC_js.jsp" %>
	</security:authorize>
	<security:authorize access="hasAuthority('PERFIL_FACTURACION_ELECTRONICA')">
	    <%@include file="inicial_menu_FACT_ELECTRONICA_js.jsp" %>
	</security:authorize>
	<security:authorize access="hasAuthority('PERFIL_VMA')">
	    <%@include file="inicial_menu_VMA_js.jsp" %>
	</security:authorize>
	<security:authorize access="hasAuthority('PERFIL_CAT')">
	    <%@include file="inicial_menu_CAT_js.jsp" %>
	</security:authorize>
	<security:authorize access="hasAuthority('PERFIL_CM')">
	    <%@include file="inicial_menu_CM_js.jsp" %>
	</security:authorize>
	<security:authorize access="hasAuthority('PERFIL_MED')">
	    <%@include file="inicial_menu_MED_js.jsp" %>
	</security:authorize>
	<security:authorize access="hasAuthority('PERFIL_FAC')">
	    <%@include file="inicial_menu_FAC_js.jsp" %>
	</security:authorize>
	<security:authorize access="hasAuthority('PERFIL_COB')">
	    <%@include file="inicial_menu_COB_js.jsp" %>
	</security:authorize>
	<security:authorize access="hasAuthority('PERFIL_CAS')">
	    <%@include file="inicial_menu_CAS_js.jsp" %>
	</security:authorize>
	<security:authorize access="hasAuthority('PERFIL_REC')">
	    <%@include file="inicial_menu_REC_js.jsp" %>
	</security:authorize>
	<security:authorize access="hasAuthority('PERFIL_GER')">
	    <%@include file="inicial_menu_GER_js.jsp" %>
	</security:authorize>
	<security:authorize access="hasAuthority('PERFIL_ADMUSU')">
	    <%@include file="inicial_menu_ADMUSU_js.jsp" %>
	</security:authorize>
	<security:authorize access="hasAuthority('PERFIL_OPERACIONES')">
	    <%@include file="inicial_menu_OPERACIONES_js.jsp" %>
	</security:authorize>
	<security:authorize access="hasAuthority('PERFIL_TESORERIA')">
	    <%@include file="inicial_menu_TESORERIA_js.jsp" %>
	</security:authorize>
	<security:authorize access="hasAuthority('PERFIL_CONTABILIDAD')">
	    <%@include file="inicial_menu_CONTABILIDAD_js.jsp" %>
	</security:authorize>
	 <security:authorize access="hasAuthority('PERFIL_SISGECO')">
	    <%@include file="inicial_menu_CALIDAD_js.jsp" %>
	</security:authorize>
	<security:authorize access="hasAuthority('PERFIL_COORDINACION_OPERACIONES')">
	    <%@include file="inicial_menu_COORDINACION_OPERACIONES_js.jsp" %>
	</security:authorize>
	<security:authorize access="hasAuthority('PERFIL_OTASS')">
	    <%@include file="inicial_menu_OTASS_js.jsp" %>
	</security:authorize>
	<security:authorize access="hasAuthority('PERFIL_ECOEFICIENCIA')">
	    <%@include file="inicial_menu_ECOEFICIENCIA_js.jsp" %>
	</security:authorize>
	<security:authorize access="hasAuthority('PERFIL_GIS')">
	    <%@include file="inicial_menu_GIS_js.jsp" %>
	</security:authorize>
	<security:authorize access="hasAnyAuthority('PERFIL_MAC_DUP','PERFIL_MAC_INGSOLACCSER','PERFIL_MAC_INGSOLSERVFACT','PERFIL_MAC_INGSOLSERVCOLA','PERFIL_MAC_INGSOLSINCOSTO','PERFIL_MAC_INGSOLCONCOSTO','PERFIL_MAC_INGSOLCAMTIT','PERFIL_CONSULTAS_SISGECO')">
	    <script src="resources/js/funcionesAjaxMAC.js?1.0.9" type="text/javascript"></script>
	</security:authorize> 
	
	<security:authorize access="hasAnyAuthority('PERFIL_CONSULTAS_SISGECO')">
	    <!-- CONSULTAS -->
	    <script src="resources/js/jsp/mac_consultaRecibosxSuministro.js?1.0.9" type="text/javascript"></script>
	    <script src="resources/js/jsp/mac_filtroSolicitudes.js?1.0.9" type="text/javascript"></script>
	    <script src="resources/js/jsp/mac_buscarDeudaCliente.js?1.0.9" type="text/javascript"></script>
	    <script src="resources/js/jsp/cat_buscarSuministroPorPredio.js?1.0.9" type="text/javascript"></script> 
	    <script src="resources/js/jsp/cat_consultaSuministro.js?1.0.9" type="text/javascript"></script>
	    <script src="resources/js/jsp/med_consultarPromedio.js?1.0.9" type="text/javascript"></script>
	    <script src="resources/js/jsp/fac_consultarImportesPreFacturacion.js?1.0.9" type="text/javascript"></script> 
	    <script src="resources/js/jsp/sis_busqueda_suministro_unificada.js?1.0.9" type="text/javascript"></script> 
	    <script src="resources/js/jsp/mac_consultarConvenioSuministro.js?1.0.9" type="text/javascript"></script>
	    <script src="resources/js/jsp/mac_monitorear_avance_solicitudes.js?1.0.9" type="text/javascript"></script>
	    <script src="resources/js/jsp/mac_consultarConvenio.js?1.0.9" type="text/javascript"></script>
	    <script src="resources/js/jsp/mac_consultarColateral.js?1.0.9" type="text/javascript"></script>
	    <script src="resources/js/jsp/mac_consultarNota.js?1.0.9" type="text/javascript"></script>
	    <script src="resources/js/jsp/cas_consultarSuministrosImpedimentosPermanente.js?1.0.9" type="text/javascript"></script>
	    <script src="resources/js/jsp/cob_consultarHistoricoCortesReaperturas.js?1.0.9" type="text/javascript"></script>
	    <script src="resources/js/jsp/mac_consultarCargosSuministro.js?1.0.9" type="text/javascript"></script>
	    <script src="resources/js/jsp/fac_consultarReciboFacturacion.js?1.0.9" type="text/javascript"></script>
	    <security:authorize access="hasAuthority('PERFIL_CONSULTAS_SISGECO_PERIODO_TAM')">
	        <script src="resources/js/jsp/ger_consultarPeriodoTAM.js?1.0.9" type="text/javascript"></script>
	    </security:authorize>
	    <security:authorize access="hasAuthority('PERFIL_CONSULTAS_SISGECO_VMA_DESAGUE_INDUSTRIAL')">
	       <script src="resources/js/jsp/vma_ConsultarVMADesagueIndustrialSuministro.js?1.0.9" type="text/javascript"></script>
	       <script src="resources/js/jsp/vma_ConsultarVMADesagueIndustrialSuministro_detalle.js?1.0.9" type="text/javascript"></script>
	    </security:authorize>
	    <security:authorize access="hasAuthority('PERFIL_CONSULTAS_SISGECO_SIMULADOR_CALCULO_IMPORTES')">
	        <script src="resources/js/jsp/sis_simulador_calculo_importe_servicios_saneamiento.js?1.0.9" type="text/javascript"></script>
	    </security:authorize>
	    <security:authorize access="hasAuthority('PERFIL_CONSULTAS_SISGECO_CRONOGRAMA_FACTURACION')">
	        <script src="resources/js/jsp/fac_consultarCronogramaFacturacion.js?1.0.9" type="text/javascript"></script>
	    </security:authorize>
	</security:authorize>
	
	<security:authorize access="hasAnyAuthority('PERFIL_COB_PROCORSEG','PERFIL_CAS_PROCORSEG')">
	    <!-- SEGUIMIENTO PROGRAMA -->
	    <script src="resources/js/jsp/cob_seguimientoProgramaCortes.js?1.0.9" type="text/javascript"></script>
	</security:authorize>
	
	<security:authorize access="hasAuthority('PERFIL_REP_ESTADISTICOS')">
	    <script src="resources/js/jsp/sis_estadisticos.js?1.0.9" type="text/javascript"></script>
	</security:authorize>
	
	<security:authorize access="hasAnyAuthority('PERFIL_CM_MANTABTIP','PERFIL_MAC_MANTABTIP','PERFIL_CAT_MANTABTIP','PERFIL_FAC_MANTABTIP','PERFIL_MED_MANTABTIP','PERFIL_COB_MANTABTIP','PERFIL_CAS_MANTABTIP','PERFIL_REC_MANTABTIP')">
	    <!-- MANTENIMIENTO TABLAS -->
	    <script src="resources/js/jsp/sis_mantenimientoTablas.js?1.0.9" type="text/javascript"></script>
	    <script src="resources/js/jsp/sis_mantenimientoListaDetalle.js?1.0.9" type="text/javascript"></script>
	    <script src="resources/js/jsp/sis_mantenimientoObjetoDetalle.js?1.0.9" type="text/javascript"></script>
	    <script src="resources/js/jsp/sis_mantenimientoObjetoDetalle.js?1.0.9" type="text/javascript"></script>
	</security:authorize>
	
	<security:authorize access="hasAnyAuthority('PERFIL_MAC_MANTABPARA','PERFIL_CAT_MANTABPARA','PERFIL_CM_MANTABPARA','PERFIL_FAC_MANTABPARA','PERFIL_COB_MANTABPARA','PERFIL_REC_MANTABPARA','PERFIL_MED_MANTABPARA','PERFIL_OPE_MANTABPARA')">
	    <!-- MANTENIMIENTO PARAMETROS -->
	    <script src="resources/js/jsp/ofin_mantenimientoParametroDetalle.js?1.0.9" type="text/javascript"></script>
	</security:authorize>
	
	<security:authorize access="hasAnyAuthority('PERFIL_MAC_ATESOL','PERFIL_CAT_CONSOL','PERFIL_CAT_ATESOL','PERFIL_FAC_ATESOL','PERFIL_COB_ATESOL','PERFIL_REC_ATESOL','PERFIL_MED_ATESOL','PERFIL_OPE_ATESOL','PERFIL_MAC_SOLPEN','PERFIL_CAS_ATESOL','PERFIL_FACT_ELEC_ATESOL','PERFIL_VMA_ATESOL','PERFIL_COORDINACION_OPERACIONES_ATESOL')">
	    <!-- ATENDER SOLICITUDES -->
	    <script src="resources/js/jsp/mac_derivarSolicitudes.js?1.0.9" type="text/javascript"></script>
	</security:authorize>
	
	<security:authorize access="hasAnyAuthority('PERFIL_COB_INGSOLSERPAR', 'PERFIL_FAC_INGSOLSERPAR','PERFIL_CAT_INGSOLSERPAR','PERFIL_MED_INGSOLSERPAR','PERFIL_CONTABILIDAD_INGSOLSERPAR')">
	    <!--SOLICITUDES DE SERVICIO DE UN SÓLO ITEM CON COSTO-->
		<script src="resources/js/jsp/sis_ingresoSolicitudServicioUnicoInicial.js?1.0.9" type="text/javascript"></script>
		<script src="resources/js/jsp/sis_ingresoSolicitudServicioUnico.js?1.0.9" type="text/javascript"></script>
		<script src="resources/js/jsp/sis_ingresoSolicitudServicioColateral.js?1.0.9" type="text/javascript"></script>
		<script src="resources/js/jsp/sis_ingresoSolicitudServicioGeneral.js?1.0.9" type="text/javascript"></script>
		<security:authorize access="hasAnyAuthority('PERFIL_CAT_SOLRECUSUNOT','PERFIL_CAT_SOLINCMASIVA')">
			<script src="resources/js/jsp/sis_ingresoSolicitudServicioEspecial.js?1.0.9" type="text/javascript"></script>
		</security:authorize>
	</security:authorize>
	
	<security:authorize access="hasAnyAuthority('PERFIL_CAT_CONSOL','PERFIL_CAT_ATESOL','PERFIL_REC_SOLPEN','PERFIL_COB_SOLPEN','PERFIL_MED_SOLPEN','PERFIL_FAC_SOLPEN','PERFIL_OPE_SOLPEN','PERFIL_CAS_SOLPEN','PERFIL_FACT_ELEC_SOLPEN','PERFIL_VMA_SOLPEN','PERFIL_COORDINACION_OPERACIONES_SOLPEN')">
	    <!-- CONSULTAR SOLICITUDES -->
	    <script src="resources/js/jsp/cat_monitorear_avance_solicitudes.js?1.0.9" type="text/javascript"></script>
	</security:authorize>
	
	<security:authorize access="hasAnyAuthority('PERFIL_REC_SOLPEN','PERFIL_COB_SOLPEN','PERFIL_MED_SOLPEN','PERFIL_FAC_SOLPEN','PERFIL_CAT_CONSOL','PERFIL_OPE_SOLPEN','PERFIL_CAS_SOLPEN')">
	    <!-- CONSULTAR RECORRIDO SOLICITUDES -->
	    <script src="resources/js/jsp/cat_recorridoSolicitud.js?1.0.9" type="text/javascript"></script>
	</security:authorize>
	
	<security:authorize access="hasAnyAuthority('PERFIL_MAC_ADMSOLATEPRO','PERFIL_CAT_ADMSOLATEPRO','PERFIL_CM_ADMSOLATEPRO','PERFIL_COB_ADMSOLATEPRO','PERFIL_REC_ADMSOLATEPRO','PERFIL_MED_ADMSOLATEPRO','PERFIL_FAC_ADMSOLATEPRO','PERFIL_CAS_ADMSOLATEPRO','PERFIL_MAC_MONAVAREC', 'PERFIL_OPE_ADMSOLATEPRO')">
		<!-- SEGUIMIENTO PROBLEMAS -->
		<security:authorize access="hasAnyAuthority('PERFIL_MAC_CONSEGPRO','PERFIL_COB_CONSEGPRO','PERFIL_REC_CONSEGPRO','PERFIL_FAC_CONSEGPRO','PERFIL_CAT_CONSEGPRO','PERFIL_CM_CONSEGPRO','PERFIL_MED_CONSEGPRO','PERFIL_CAS_CONSEGPRO','PERFIL_OPE_CONSEGPRO','PERFIL_VMA_CONSEGPRO','PERFIL_COORDINACION_OPERACIONES_CONSEGPRO')">
			<script src="resources/js/jsp/mac_seguimientoProblemas.js?1.0.9" type="text/javascript"></script>
		</security:authorize>
		<!-- DERIVAR PROBLEMAS -->
		<security:authorize  access="hasAnyAuthority('PERFIL_MAC_ATEPRO','PERFIL_COB_ATEPRO','PERFIL_REC_ATEPRO','PERFIL_FAC_ATEPRO','PERFIL_CAT_ATEPRO','PERFIL_CM_ATEPRO','PERFIL_MED_ATEPRO','PERFIL_CAS_ATEPRO','PERFIL_MAC_MONAVAREC','PERFIL_OPE_ATEPRO','PERFIL_VMA_ATEPRO','PERFIL_COORDINACION_OPERACIONES_ATEPRO')">
			<script src="resources/js/jsp/mac_derivarProblemas.js?1.0.9" type="text/javascript"></script>
		</security:authorize>
	</security:authorize>
	
	<security:authorize access="hasAnyAuthority('PERFIL_MAC_INCIDENCIAS')">
	    <!-- SEGUIMIENTO INCIDENCIAS -->
	    <security:authorize access="hasAnyAuthority('PERFIL_MAC_SEGUIMIENTO_INCIDENCIA')">
	        <script src="resources/js/jsp/mac_seguimientoIncidencias.js?1.0.9" type="text/javascript"></script>
	    </security:authorize>
	    <!-- DERIVAR INCIDENCIAS -->
	    <security:authorize  access="hasAnyAuthority('PERFIL_MAC_DERIVAR_INCIDENCIA')">
	        <script src="resources/js/jsp/mac_derivarIncidencias.js?1.0.9" type="text/javascript"></script>
	    </security:authorize>
	</security:authorize>
	
	<security:authorize access="hasAnyAuthority('PERFIL_MAC_ADMREC','PERFIL_CAT_ADMREC','PERFIL_CM_ADMREC','PERFIL_COB_ADMREC','PERFIL_REC_ADMREC','PERFIL_MED_ADMREC','PERFIL_MAC_MONAVAREC','PERFIL_FAC_ADMREC','PERFIL_OPE_ADMREC')">
	    <!-- SEGUIMIENTO RECLAMOS RECONIDERACION APELACION -->
	    <security:authorize access="hasAnyAuthority('PERFIL_MAC_CONSEGREC','PERFIL_COB_CONSEGREC','PERFIL_REC_CONSEGREC','PERFIL_FAC_CONSEGREC','PERFIL_CAT_CONSEGREC','PERFIL_CM_CONSEGREC','PERFIL_MED_CONSEGREC','PERFIL_CAS_CONSEGREC','PERFIL_OPE_CONSEGREC','PERFIL_VMA_CONSEGREC','PERFIL_COORDINACION_OPERACIONES_CONSEGREC')">
	        <script src="resources/js/jsp/mac_seguimientoReclamos.js?1.0.9" type="text/javascript"></script>
	    </security:authorize>
	    <security:authorize access="hasAnyAuthority('PERFIL_MAC_CONSEGRECREC','PERFIL_COB_CONSEGRECREC','PERFIL_REC_CONSEGRECREC','PERFIL_FAC_CONSEGRECREC','PERFIL_CAT_CONSEGRECREC','PERFIL_CM_CONSEGRECREC','PERFIL_MED_CONSEGRECREC','PERFIL_CAS_CONSEGRECREC','PERFIL_VMA_CONSEGRECREC','PERFIL_COORDINACION_OPERACIONES_CONSEGRECREC')">
	        <script src="resources/js/jsp/mac_seguimientoRecursoReconsideracion.js?1.0.9" type="text/javascript"></script>
	    </security:authorize>
	    <security:authorize access="hasAnyAuthority('PERFIL_MAC_CONSEGAPE','PERFIL_COB_CONSEGAPE','PERFIL_REC_CONSEGAPE','PERFIL_FAC_CONSEGAPE','PERFIL_CAT_CONSEGAPE','PERFIL_CM_CONSEGAPE','PERFIL_MED_CONSEGAPE','PERFIL_CAS_CONSEGAPE','PERFIL_VMA_CONSEGAPE','PERFIL_COORDINACION_OPERACIONES_CONSEGAPE')">
	        <script src="resources/js/jsp/mac_seguimientoRecursoApelacion.js?1.0.9" type="text/javascript"></script>
	    </security:authorize>
	    <!-- DERIVAR RECLAMOS RECONIDERACION APELACION-->    
	    <security:authorize access="hasAnyAuthority('PERFIL_MAC_ATEREC','PERFIL_COB_ATEREC','PERFIL_REC_ATEREC','PERFIL_FAC_ATEREC','PERFIL_CAT_ATEREC','PERFIL_CM_ATEREC','PERFIL_MED_ATEREC','PERFIL_CAS_ATEREC','PERFIL_MAC_MONAVAREC','PERFIL_OPE_ATEREC','PERFIL_VMA_ATEREC','PERFIL_COORDINACION_OPERACIONES_ATEREC')">
	        <script src="resources/js/jsp/mac_derivarReclamos.js?1.0.9" type="text/javascript"></script>
	    </security:authorize>
	    <security:authorize access="hasAnyAuthority('PERFIL_MAC_ATERECREC','PERFIL_COB_ATERECREC','PERFIL_REC_ATERECREC','PERFIL_FAC_ATERECREC','PERFIL_CAT_ATERECREC','PERFIL_CM_ATERECREC','PERFIL_MED_ATERECREC','PERFIL_CAS_ATERECREC','PERFIL_MAC_MONAVAREC','PERFIL_VMA_ATERECREC','PERFIL_COORDINACION_OPERACIONES_ATERECREC')">
	        <script src="resources/js/jsp/mac_derivarRecursoReconsideracion.js?1.0.9" type="text/javascript"></script>
	    </security:authorize>
	    <security:authorize access="hasAnyAuthority('PERFIL_MAC_ATERECAPE','PERFIL_CAT_ATERECAPE','PERFIL_REC_ATERECAPE','PERFIL_FAC_ATERECAPE','PERFIL_COB_ATERECAPE','PERFIL_CM_ATERECAPE','PERFIL_MED_ATERECAPE','PERFIL_CAS_ATERECAPE','PERFIL_MAC_MONAVAREC','PERFIL_VMA_ATERECAPE','PERFIL_COORDINACION_OPERACIONES_ATERECAPE')">
	        <script src="resources/js/jsp/mac_derivarRecursoApelacion.js?1.0.9" type="text/javascript"></script>
	    </security:authorize>
	    <!-- MONITOREO / RECORRIDO RECLAMOS -->     
	    <security:authorize access="hasAnyAuthority('PERFIL_MAC_MONAVAREC','PERFIL_COB_MONAVAREC','PERFIL_REC_MONAVAREC','PERFIL_FAC_MONAVAREC','PERFIL_CAT_MONAVAREC','PERFIL_CM_MONAVAREC','PERFIL_MED_MONAVAREC','PERFIL_CAS_MONAVAREC','PERFIL_VMA_MONAVAREC','PERFIL_COORDINACION_OPERACIONES_MONAVAREC')">
	        <script src="resources/js/jsp/mac_monitorear_avance_reclamos.js?1.0.9" type="text/javascript"></script>
	        <script src="resources/js/jsp/mac_recorridoReclamoRecursoRA.js?1.0.9" type="text/javascript"></script>
	    </security:authorize>
	</security:authorize>
	<security:authorize access="hasAuthority('PERFIL_SIS_CTA_CTE')">
	    <script src="resources/js/jsp/mac_cuentaCorriente.js?1.0.9" type="text/javascript"></script>
	</security:authorize>
	<!-- QUEJA -->  
	<security:authorize access="hasAuthority('PERFIL_MAC_SEGQUEJA')">
	    <script src="resources/js/jsp/mac_seguimientoQuejas.js?1.0.9" type="text/javascript"></script>
	</security:authorize>
	<security:authorize access="hasAnyAuthority('PERFIL_MAC_DERIVARQUEJA')">
	        <script src="resources/js/jsp/mac_derivarQuejas.js?1.0.9" type="text/javascript"></script>
	</security:authorize>
	<security:authorize access="hasAuthority('PERFIL_SIS_CONSULTA_PAGAR_RECIBO_FACTURACION')">
	    <script src="resources/js/jsp/rec_ConsultarPagarRecibosFacturacionSuministro.js?1.0.9" type="text/javascript"></script>
	</security:authorize>
	<security:authorize access="hasAuthority('PERFIL_MAC_ANULAR_FRACCIONAMIENTO')">
		<script src="resources/js/jsp/mac_anularFraccionamiento.js?1.0.9" type="text/javascript"></script>    
	</security:authorize>
	<security:authorize access="hasAuthority('PERFIL_MAC_AGREGAR_RECIBOS_NOTAS_FRACCIONAMIENTO')">
	           <script src="resources/js/jsp/mac_agregarRecibosNotasFraccionamiento.js?1.0.9" type="text/javascript"></script>    
	</security:authorize>
	<security:authorize access="hasAuthority('PERFIL_MENSAJERO')">
	    <script src="resources/js/jsp/ale_enviarMensajeUsuario.js?1.0.9" type="text/javascript"></script>    
	</security:authorize>  
	<script src="resources/js/funcionesAlertas.js?1.0.9" type="text/javascript"></script>
	<script src="resources/js/jsp/presentacion.js?1.0.9" type="text/javascript"></script>
	
	<!-- SISTEMA -->
	<script src="resources/js/jsp/sis_busquedaSeleccionSuministro.js?1.0.9" type="text/javascript"></script>
	<script src="resources/js/jsp/sis_busquedaSeleccionComprobantePago.js?1.0.9" type="text/javascript"></script>
	<script src="resources/js/jsp/sis_busquedaSeleccionDocumento.js?1.0.9" type="text/javascript"></script>
	<script src="resources/js/jsp/sis_busquedaSeleccionContratoPendiente.js?1.0.9" type="text/javascript"></script>
	<script src="resources/js/jsp/sis_busquedaSeleccionOficioRespuesta.js?1.0.9" type="text/javascript"></script>
	<script src="resources/js/jsp/sis_busquedaSeleccionConvenio.js?1.0.9" type="text/javascript"></script>
	<script src="resources/js/jsp/cat_busquedaSeleccionCliente.js?1.0.9" type="text/javascript"></script>
	<script src="resources/js/jsp/sis_busquedaSeleccionReciboFacturacion.js?1.0.9" type="text/javascript"></script>
	<script src="resources/js/jsp/sis_busquedaSeleccionReciboColateral.js?1.0.9" type="text/javascript"></script>
	<script src="resources/js/jsp/sis_busquedaSeleccionNotaPago.js?1.0.9" type="text/javascript"></script>
	<script src="resources/js/jsp/sis_busquedaSeleccionAccionConImpedimentoSuministro.js?1.0.9" type="text/javascript"></script>
	<script src="resources/js/jsp/sis_visorReciboFacturacion.js?1.0.9" type="text/javascript"></script>
	<script src="resources/js/jsp/sis_visorNota.js?1.0.9" type="text/javascript"></script>
	<script src="resources/js/jsp/sis_visorNotaCobranza.js?1.0.9" type="text/javascript"></script>
	<script src="resources/js/jsp/sis_visorConvenio.js?1.0.9" type="text/javascript"></script>
	<script src="resources/js/jsp/sis_busquedaSeleccionGestionCobranza.js?1.0.9" type="text/javascript"></script>
	
	<link rel="stylesheet" type="text/css" href="resources/css/tabs.left.css?1.0.9"/>
</security:authorize>

<script src="resources/js/jsp/fac_emitirAsientosContablesFac.js?1.0.9" type="text/javascript"></script>

<%--<script src="resources/js/jsp/mac_consultaRecibosxSuministro.js?1.0.9" type="text/javascript"></script>--%>