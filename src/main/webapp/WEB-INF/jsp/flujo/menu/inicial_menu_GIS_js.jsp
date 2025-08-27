<%-- 
    Document   : inicial_menu_ECOEFICIENCIA_js
    Created on : 24/01/2024, 04:17:45 PM
    Author     : EPS SEDACUSCO
--%>

<%@page contentType="text/html" pageEncoding="windows-1252"%>
<%@taglib prefix="security" uri="http://www.springframework.org/security/tags" %>
<!DOCTYPE html>
<security:authorize access="hasAuthority('PERFIL_GIS')">
    <security:authorize access="hasAuthority('PERFIL_GIS_CALCULO_PURGAS')">
        <script src="resources/js/jsp/gis_registrarCalculoPurga.js?1.0.9" type="text/javascript"></script>
    </security:authorize>
    <security:authorize access="hasAuthority('PERFIL_GIS_DESPACHO_CISTERNAS_NO_MONETARIAS')">
        <script src="resources/js/jsp/gis_registrarDespachoCisternasNoMonetarias.js?1.0.9" type="text/javascript"></script>
    </security:authorize>
    <security:authorize access="hasAuthority('PERFIL_GIS_REPORTES')">
        <script src="resources/js/jsp/gis_reportes.js?1.0.9" type="text/javascript"></script>
    </security:authorize>

</security:authorize>
