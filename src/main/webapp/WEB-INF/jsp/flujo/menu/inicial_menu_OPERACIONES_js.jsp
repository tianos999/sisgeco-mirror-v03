<%-- 
    Document   : inicial_menu_MAC
    Created on : 25/06/2014, 04:58:57 PM
    Author     : USUARIO
--%>

<%@page contentType="text/html" pageEncoding="windows-1252"%>
<%@taglib prefix="security" uri="http://www.springframework.org/security/tags" %>
<!DOCTYPE html>
<security:authorize access="hasAnyAuthority('PERFIL_OPERACIONES')">
    <security:authorize access="hasAnyAuthority('PERFIL_OPE_ADMFAC')">
        <security:authorize access="hasAnyAuthority('PERFIL_OPE_REGFAC')">
            <script src="resources/js/jsp/cat_registrarFactibilidad.js?1.0.9" type="text/javascript"></script>
            <link rel="stylesheet" type="text/css" href="resources/css/croquis/jquery.ui.resizable.css" />
            <link rel="stylesheet" type="text/css" href="resources/css/croquis/croquis.css"/>
            <script type="text/javascript" src="resources/js/croquis/html2canvas.js"></script>
            <script type="text/javascript" src="resources/js/croquis/jQueryRotate.js"></script>
            <script type="text/javascript" src="resources/js/croquis/croquis.js"></script>
        </security:authorize>
    </security:authorize>

    <security:authorize access="hasAuthority('PERFIL_OPE_ADMSOLATEPRO')">
        <security:authorize access="hasAuthority('PERFIL_OPE_REGRESORDTRAB')">
            <script src="resources/js/jsp/ope_registroResultadoOrdenTrabajo.js?1.0.9" type="text/javascript"></script>
        </security:authorize>
        <security:authorize access="hasAuthority('PERFIL_OPE_INSPECCION_CAMPO')">
            <script src="resources/js/jsp/ope_inspeccionDeCampo.js?1.0.9" type="text/javascript"></script>
        </security:authorize>
    </security:authorize>
    <security:authorize access="hasAuthority('PERFIL_OPE_PRO_MAN_OBR')">
            <script src="resources/js/jsp/ope_programaMantenimientoObras.js?1.0.9" type="text/javascript"></script>
            <script src="resources/js/jsp/ope_programaMantenimientoObrasDetalle.js?1.0.9" type="text/javascript"></script>
    </security:authorize>
    <security:authorize access="hasAuthority('PERFIL_OPE_INF_TEC_OPE')">
            <script src="resources/js/jsp/ope_informe_tecnico_operacional.js?1.0.9" type="text/javascript"></script>
    </security:authorize>
    <security:authorize access="hasAuthority('PERFIL_OPE_EDICION_INF_TEC_OPE')">
            <script src="resources/js/jsp/ope_autorizarEdicionInformeTecnicoOperacional.js?1.0.9" type="text/javascript"></script>
    </security:authorize>    
</security:authorize>