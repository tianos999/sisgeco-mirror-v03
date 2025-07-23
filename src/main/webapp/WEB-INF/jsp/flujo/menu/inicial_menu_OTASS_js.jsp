<%-- 
    Document   : inicial_menu_OTASS
    Created on : 25/06/2014, 04:58:57 PM
    Author     : PK
--%>

<%@page contentType="text/html" pageEncoding="windows-1252"%>
<%@taglib prefix="security" uri="http://www.springframework.org/security/tags" %>
<!DOCTYPE html>
<security:authorize access="hasAnyAuthority('PERFIL_OTASS')">
    <security:authorize access="hasAuthority('PERFIL_OTASS_GENERAR_CARTAS_NOTIFICACION')">
            <script src="resources/js/jsp/ota_generarCartasNotificacion.js?1.0.9" type="text/javascript"></script>
        </security:authorize>
    <security:authorize access="hasAuthority('PERFIL_OTASS_MONITOREO_PROYECTOS')">
        <script src="resources/js/jsp/ota_monitoreoProyectosOtass.js?1.0.9" type="text/javascript"></script>
    </security:authorize>
    <security:authorize access="hasAuthority('PERFIL_OTASS_MANTENIMIENTO_TABLAS')">
        <security:authorize access="hasAuthority('PERFIL_OTASS_MANTENIMIENTO_TABLAS_PROYECTO')">
            <script src="resources/js/jsp/ota_mantenimientoProyectoOtass.js?1.0.9" type="text/javascript"></script>        
        </security:authorize>        
        <security:authorize access="hasAuthority('PERFIL_OTASS_MANTENIMIENTO_TABLAS_PROYECTO_ZONAL')">
            <script src="resources/js/jsp/ota_mantenimientoProyectoOtassZonal.js?1.0.9" type="text/javascript"></script>        
        </security:authorize>        
            <security:authorize access="hasAuthority('PERFIL_OTASS_MANTENIMIENTO_TABLAS_PERSONAL')">
            <script src="resources/js/jsp/ota_mantenimientoProyectoOtassPersonal.js?1.0.9" type="text/javascript"></script>        
        </security:authorize>
        <security:authorize access="hasAuthority('PERFIL_OTASS_MANTENIMIENTO_TABLAS_METAS')">
            <script src="resources/js/jsp/ota_mantenimientoProyectoOtassPersonalMetas.js?1.0.9" type="text/javascript"></script>        
        </security:authorize>
        <security:authorize access="hasAuthority('PERFIL_OTASS_MANTENIMIENTO_TABLAS_PADRONES')">
            <script src="resources/js/jsp/ota_mantenimientoProyectoOtassPadrones.js?1.0.9" type="text/javascript"></script>
        </security:authorize>
        <security:authorize access="hasAuthority('PERFIL_OTASS_MANTENIMIENTO_DOCUMENTO_SUSTENTO')">
            <script src="resources/js/jsp/ota_mantenimientoProyectoOtassDocumentoSustento.js?1.0.9" type="text/javascript"></script>
        </security:authorize>
        <security:authorize access="hasAuthority('PERFIL_OTASS_MANTENIMIENTO_BIENES_SERVICIOS')">
            <script src="resources/js/jsp/ota_mantenimientoProyectoOtassBienesServicios.js?1.0.9" type="text/javascript"></script>
        </security:authorize>
        <security:authorize access="hasAuthority('PERFIL_OTASS_MANTENIMIENTO_SALDO')">
            <script src="resources/js/jsp/ota_mantenimientoProyectoOtassSaldo.js?1.0.9" type="text/javascript"></script>
        </security:authorize>
    </security:authorize>                    
</security:authorize>