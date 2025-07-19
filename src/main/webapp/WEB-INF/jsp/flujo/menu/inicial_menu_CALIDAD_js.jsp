<%-- 
    Document   : inicial_menu_MAC
    Created on : 25/06/2014, 04:58:57 PM
    Author     : USUARIO
--%>

<%@page contentType="text/html" pageEncoding="windows-1252"%>
<%@taglib prefix="security" uri="http://www.springframework.org/security/tags" %>

<!DOCTYPE html>
<security:authorize access="hasAuthority('PERFIL_SISGECO')">
	<script type="text/javascript" src="resources/js/funcionesCalidad.js"></script>
	<script type="text/javascript" src="resources/js/jsp/cal_generarMuestreoCloroResidualRedesDistribucion.js"></script>
	<script type="text/javascript" src="resources/js/jsp/cal_programarInspeccionesPuntosFijos.js"></script>
	<script type="text/javascript" src="resources/js/jsp/cal_mantenimientoControlCalidadParametros.js"></script>
	<script type="text/javascript" src="resources/js/jsp/cal_mantenimientoControlCalidadPuntos.js"></script>
	<script type="text/javascript" src="resources/js/jsp/cal_registrarInspeccionesPuntosFijos.js"></script>
	<script type="text/javascript" src="resources/js/jsp/cal_registrarMuestreoCloroResidualRedesDistribucion.js"></script>
	<script type="text/javascript" src="resources/js/jsp/cal_agregarSuministroMuestreoRedesDistribucion.js"></script>
	<security:authorize access="hasAuthority('PERFIL_SISGECO')">
		<script src="resources/js/jsp/cal_reportes.js?1.0.9" type="text/javascript"></script>
	</security:authorize>
</security:authorize>