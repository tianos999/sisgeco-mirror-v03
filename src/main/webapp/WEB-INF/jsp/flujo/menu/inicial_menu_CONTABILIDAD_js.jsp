<%-- 
    Document   : inicial_menu_MAC
    Created on : 25/06/2014, 04:58:57 PM
    Author     : USUARIO
--%>

<%@page contentType="text/html" pageEncoding="windows-1252"%>
<%@taglib prefix="security" uri="http://www.springframework.org/security/tags" %>
<!DOCTYPE html>
<security:authorize access="hasAuthority('PERFIL_CONTABILIDAD')">
    <security:authorize access="hasAuthority('PERFIL_CONTABILIDAD_REP')">
        <script src="resources/js/jsp/conta_reportes.js?1.0.9" type="text/javascript"></script>
    </security:authorize>            
    <security:authorize access="hasAuthority('PERFIL_CONTABILIDAD_TARJETAS')">
        <script src="resources/js/jsp/cob_asignarMontoTarjetas.js?1.0.9" type="text/javascript"></script>
    </security:authorize>
    <security:authorize access="hasAuthority('PERFIL_CONTABILIDAD_REDDIGITAL')">
        <script src="resources/js/jsp/cob_asignarMontoRedDigital.js?1.0.9" type="text/javascript"></script>
    </security:authorize>
    <security:authorize access="hasAuthority('PERFIL_CONTABILIDAD_SCOTIABANK')">
        <script src="resources/js/jsp/cob_asignarMontoScotiabank.js?1.0.9" type="text/javascript"></script>
    </security:authorize>
</security:authorize>