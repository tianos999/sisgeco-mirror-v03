<%-- 
    Document   : inicial_menu_COORDINACION_OPERACIONES_js
    Created on : 27/07/2021, 06:53:23 PM
    Author     : jacostap
--%>

<%@page contentType="text/html" pageEncoding="windows-1252"%>
<%@taglib prefix="security" uri="http://www.springframework.org/security/tags" %>
<!DOCTYPE html>
<security:authorize access="hasAuthority('PERFIL_COORDINACION_OPERACIONES')">
    <%--
    <security:authorize access="hasAuthority('PERFIL_VMA_REPORTES')">
        <script src="resources/js/jsp/vma_reportes.js?1.0.9" type="text/javascript"></script>
    </security:authorize>
    --%>
</security:authorize>
