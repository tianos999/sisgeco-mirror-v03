<%-- 
    Document   : inicial_menu_MAC
    Created on : 25/06/2014, 04:58:57 PM
    Author     : USUARIO
--%>

<%@page contentType="text/html" pageEncoding="windows-1252"%>
<%@taglib prefix="security" uri="http://www.springframework.org/security/tags" %>
<!DOCTYPE html>
<security:authorize access="hasAnyAuthority('PERFIL_GER')">
    <security:authorize access="hasAuthority('PERFIL_GER_MANTAB')">
        <security:authorize access="hasAuthority('PERFIL_GER_MANT_JEFE_ZONAL')">
            <script src="resources/js/jsp/ger_mantenimientoJefeZonal.js?1.0.9" type="text/javascript"></script>
            <script src="resources/js/jsp/ger_mantenimientoJefeZonalDetalle.js?1.0.9" type="text/javascript"></script>
        </security:authorize>
        <security:authorize access="hasAuthority('PERFIL_GER_MANT_COORDINADOR_COMERCIAL_ZONAL')">
            <script src="resources/js/jsp/ger_mantenimientoCoordinadorComercialZonal.js?1.0.9" type="text/javascript"></script>
            <script src="resources/js/jsp/ger_mantenimientoCoordinadorComercialZonalDetalle.js?1.0.9" type="text/javascript"></script>
        </security:authorize>
        <security:authorize access="hasAuthority('PERFIL_GER_MANT_ZONAL')">
            <script src="resources/js/jsp/ger_mantenimientoZonal.js?1.0.9" type="text/javascript"></script>
            <script src="resources/js/jsp/ger_mantenimientoZonalDetalle.js?1.0.9" type="text/javascript"></script>
        </security:authorize>
        <security:authorize access="hasAuthority('PERFIL_GER_MANT_PERIODO')">
            <script src="resources/js/jsp/ger_mantenimientoPeriodo.js?1.0.9" type="text/javascript"></script>
            <script src="resources/js/jsp/ger_mantenimientoPeriodoDetalle.js?1.0.9" type="text/javascript"></script>
        </security:authorize>
        <security:authorize access="hasAuthority('PERFIL_GER_MANT_METZON')">
            <script src="resources/js/jsp/ger_mantenimientoMetasZonales.js?1.0.9" type="text/javascript"></script>
        </security:authorize>
        <security:authorize access="hasAuthority('PERFIL_GER_MANT_CONSUMOSEXTRAS')">
            <script src="resources/js/jsp/ger_mantenimientoConsumosExtras.js?1.0.9" type="text/javascript"></script>
        </security:authorize>
    </security:authorize>
    <security:authorize access="hasAuthority('PERFIL_GER_CONSULTAR_COBRANZA_ACTUAL')">
        <script src="resources/js/jsp/ger_consultarCobranzaActual.js?1.0.9" type="text/javascript"></script>
    </security:authorize>
    <security:authorize access="hasAuthority('PERFIL_GER_REPORTES_GERENCIAL')">
        <script src="resources/js/jsp/ger_reportes.js?1.0.9" type="text/javascript"></script>
    </security:authorize>
</security:authorize>