<%-- 
    Document   : inicial_menu_MAC
    Created on : 25/06/2014, 04:58:57 PM
    Author     : USUARIO
--%>

<%@page contentType="text/html" pageEncoding="windows-1252"%>
<%@taglib prefix="security" uri="http://www.springframework.org/security/tags" %>

<!DOCTYPE html>
<security:authorize access="hasAuthority('PERFIL_ADMUSU')">
	<script src="resources/js/jsp/seg_administrarSistemas.js?1.0.9" type="text/javascript"></script>
	<script src="resources/js/jsp/seg_administrarUsuarios.js?1.0.9" type="text/javascript"></script>
	<script src="resources/js/jsp/seg_nuevoUsuario.js?1.0.9" type="text/javascript"></script>
	<script src="resources/js/jsp/seg_administrarRoles.js?1.0.9" type="text/javascript"></script>
	<script src="resources/js/jsp/seg_nuevoRol.js?1.0.9" type="text/javascript"></script>
	<script src="resources/js/jsp/seg_asignarRolPredeterminado.js?1.0.9" type="text/javascript"></script>
	<script src="resources/js/jsp/seg_administrarRolPredeterminado.js?1.0.9" type="text/javascript"></script>
	<script src="resources/js/jsp/seg_nuevoRolPredeterminado.js?1.0.9" type="text/javascript"></script>
	<script src="resources/js/jsp/seg_mantenimiento_motivoBloqueo.js?1.0.9" type="text/javascript"></script>
	<script src="resources/js/jsp/seg_nuevoMotivoBloqueo.js?1.0.9" type="text/javascript"></script>
	<script src="resources/js/jsp/seg_asignarRoles.js?1.0.9" type="text/javascript"></script>
	<script src="resources/js/jsp/seg_notificacionesDeCorreo.js?1.0.9" type="text/javascript"></script>
	<script src="resources/js/jsp/seg_mantenimientoNotificacionesSisgeco.js?1.0.9" type="text/javascript"></script>
	<script src="resources/js/arbol.lib.js?1.0.9" type="text/javascript"></script>
	<link rel="stylesheet" type="text/css" media="screen" href="resources/css/arbol.lib.css?1.0.9" />
</security:authorize>