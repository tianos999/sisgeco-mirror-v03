<%-- 
    Document   : inicial_menu_ECOEFICIENCIA_js
    Created on : 24/01/2024, 04:17:45 PM
    Author     : EPS SEDACUSCO
--%>

<%@page contentType="text/html" pageEncoding="windows-1252"%>
<%@taglib prefix="security" uri="http://www.springframework.org/security/tags" %>
<!DOCTYPE html>
<security:authorize access="hasAuthority('PERFIL_ECOEFICIENCIA')">
    <security:authorize access="hasAuthority('PERFIL_ECOEFICIENCIA_CONSUMOS_EPS')">
        <script src="resources/js/jsp/cat_consumosEps.js?1.0.9" type="text/javascript"></script>
    </security:authorize>    
    <security:authorize access="hasAuthority('PERFIL_ECO_INDICADORES')">
        <security:authorize access="hasAuthority('PERFIL_ECO_REGISTRAR_FICHA_INDICADORES')"> 
            <script src="resources/js/jsp/eco_registrarFichaEcoeficiencia.js?1.0.9" type="text/javascript"></script>
        </security:authorize>
    </security:authorize>   
    <security:authorize access="hasAuthority('PERFIL_ECO_DUPLICADOS')">
        <script src="resources/js/jsp/eco_duplicados.js?1.0.9" type="text/javascript"></script>
    </security:authorize>  
    <security:authorize access="hasAuthority('PERFIL_ECO_EDICION_FICHA_ECOEFICIENCIA')">
        <script src="resources/js/jsp/eco_autorizarEdicionFichaEcoeficiencia.js?1.0.9" type="text/javascript"></script>
    </security:authorize>  
    <security:authorize access="hasAuthority('PERFIL_ECO_CERRAR_PERIODO_ECOEFICIENCIA')">
        <script src="resources/js/jsp/eco_cierrePeriodoEcoeficiencia.js?1.0.9" type="text/javascript"></script>
    </security:authorize>     
    <security:authorize access="hasAuthority('PERFIL_ECO_REPORTES')">
        <script src="resources/js/jsp/eco_reportes.js?1.0.9" type="text/javascript"></script>
    </security:authorize>   
</security:authorize>
