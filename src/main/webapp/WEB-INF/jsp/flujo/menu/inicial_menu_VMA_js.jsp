<%-- 
    Document   : inicial_menu_VMA_js
    Created on : 05/10/2018, 12:39:32 PM
    Author     : jacostap
--%>

<%@page contentType="text/html" pageEncoding="windows-1252"%>
<%@taglib prefix="security" uri="http://www.springframework.org/security/tags" %>
<!DOCTYPE html>
<security:authorize access="hasAuthority('PERFIL_VMA')">
    <security:authorize access="hasAnyAuthority('PERFIL_VMA_IDENTIFICACION_REGISTRO')">
        <security:authorize access="hasAuthority('PERFIL_VMA_SELECCION_POTENCIALES_UND')">
            <script src="resources/js/jsp/vma_seleccionPotencialesUND.js?1.0.9" type="text/javascript"></script>
        </security:authorize>   
        <security:authorize access="hasAuthority('PERFIL_VMA_NOTIFICACION_POTENCIALES_UND')">
            <script src="resources/js/jsp/vma_notificarPotencialesUND.js?1.0.9" type="text/javascript"></script>
        </security:authorize>
        <security:authorize access="hasAuthority('PERFIL_VMA_REGISTRAR_INSPECCION_UND')">
            <script src="resources/js/jsp/vma_RegistrarInspeccionUND.js?1.0.9" type="text/javascript"></script>
        </security:authorize>   
        <security:authorize access="hasAuthority('PERFIL_VMA_REGISTRAR_USUARIOS_UND')">
            <script src="resources/js/jsp/vma_registrarUsuariosUND.js?1.0.9" type="text/javascript"></script>
        </security:authorize>     
    </security:authorize>
    <security:authorize access="hasAnyAuthority('PERFIL_VMA_TOMA_MUESTRA_UND')">
        <security:authorize access="hasAuthority('PERFIL_VMA_REGISTROS_RESULTADOS_UND')">
            <script src="resources/js/jsp/vma_registroResultadoUND.js?1.0.9" type="text/javascript"></script>
        </security:authorize>  
        <security:authorize access="hasAuthority('PERFIL_VMA_HISTORIAL_RESULTADOS_UND')">
            <script src="resources/js/jsp/vma_historialResultadosUND.js?1.0.9" type="text/javascript"></script>
        </security:authorize>  
    </security:authorize> 
    <security:authorize access="hasAnyAuthority('PERFIL_VMA_HISTORICO_UND')">
        <security:authorize access="hasAuthority('PERFIL_VMA_HISTORICO_INSPECCIONES_UND')">
            <script src="resources/js/jsp/vma_historicoInspeccionesUND.js?1.0.9" type="text/javascript"></script>
        </security:authorize>  
    </security:authorize>     
    <security:authorize access="hasAnyAuthority('PERFIL_VMA_GESTION_CORTE_REAPERTURA_UND')">
        <security:authorize access="hasAuthority('PERFIL_VMA_ASIGNACION_DE_PLAZOS_UND')">
            <script src="resources/js/jsp/vma_asignacionPlazosUND.js?1.0.9" type="text/javascript"></script>
        </security:authorize>  
        <security:authorize access="hasAuthority('PERFIL_VMA_AMPLIACION_DE_PLAZO_UND')">
            <script src="resources/js/jsp/vma_ampliacionPlazoUND.js?1.0.9" type="text/javascript"></script>
        </security:authorize>
        <security:authorize access="hasAuthority('PERFIL_VMA_CORTE_REAPERTURA_UND')">
            <script src="resources/js/jsp/vma_corteReaperturaUND.js?1.0.9" type="text/javascript"></script>
        </security:authorize>  
    </security:authorize> 
    <security:authorize access="hasAnyAuthority('PERFIL_VMA_INSPECCIONES')">
        <security:authorize access="hasAuthority('PERFIL_VMA_EMINSVMA')">
            <script src="resources/js/jsp/cat_emitirInspeccionVMA.js?1.0.9" type="text/javascript"></script>
        </security:authorize>
        <security:authorize access="hasAuthority('PERFIL_VMA_REGVMADESIND')">
            <script src="resources/js/jsp/vma_adminDesagueIndustrialSuministro.js?1.0.9" type="text/javascript"></script>
            <script src="resources/js/jsp/vma_adminDesagueIndustrialSuministro_detalle.js?1.0.9" type="text/javascript"></script>
        </security:authorize>
        <security:authorize access="hasAuthority('PERFIL_VMA_INHABINSPVMASUMI')">
            <script src="resources/js/jsp/vma_inhabilitarInspeccionVmaSuministro.js?1.0.9" type="text/javascript"></script>
        </security:authorize>    
    </security:authorize>
    <security:authorize access="hasAnyAuthority('PERFIL_VMA_RECUPEROS')">
        <security:authorize access="hasAuthority('PERFIL_VMA_RECDESINDNOFAC')">
            <script src="resources/js/jsp/vma_recuperoDesIndNoFacturado.js?1.0.9" type="text/javascript"></script>
        </security:authorize>
    </security:authorize>
    <security:authorize access="hasAuthority('PERFIL_VMA_REPORTES')">
        <script src="resources/js/jsp/vma_reportes.js?1.0.9" type="text/javascript"></script>
    </security:authorize>
    <security:authorize access="hasAuthority('PERFIL_VMA_DUP')">
        <script src="resources/js/jsp/vma_duplicados.js?1.0.9" type="text/javascript"></script>
    </security:authorize>    
    <security:authorize access="hasAuthority('PERFIL_VMA_CARTAS')">
        <script src="resources/js/jsp/vma_cartas.js?1.0.9" type="text/javascript"></script>
    </security:authorize>    
</security:authorize>
