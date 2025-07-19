<%-- 
    Document   : inicial_menu_MAC
    Created on : 25/06/2014, 04:58:57 PM
    Author     : USUARIO
--%>

<%@page contentType="text/html" pageEncoding="windows-1252"%>
<%@taglib prefix="security" uri="http://www.springframework.org/security/tags" %>
<!DOCTYPE html>
<security:authorize access="hasAuthority('PERFIL_TESORERIA')">
    <security:authorize access="hasAuthority('PERFIL_TES_CHEQUE_PARA DEVOLUCION')">
        <script src="resources/js/jsp/tes_devolucionCheque.js?1.0.9" type="text/javascript"></script>            
    </security:authorize>
</security:authorize>