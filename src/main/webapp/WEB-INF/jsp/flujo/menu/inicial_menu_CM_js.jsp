<%-- 
    Document   : inicial_menu_MAC
    Created on : 25/06/2014, 04:58:57 PM
    Author     : USUARIO
--%>

<%@page contentType="text/html" pageEncoding="windows-1252"%>
<%@taglib prefix="security" uri="http://www.springframework.org/security/tags" %>
<!DOCTYPE html>
<security:authorize access="hasAuthority('PERFIL_CM')">
    <script src="resources/js/funcionesAjaxControlMedidores.js?1.0.9" type="text/javascript" charset="utf-8"></script>
    <security:authorize access="hasAnyAuthority('PERFIL_CM_ADMMED')">
        <security:authorize access="hasAuthority('PERFIL_CM_REGMED')">
            <script src="resources/js/jsp/cmed_nuevoMedidor.js?1.0.9" type="text/javascript"></script>
        </security:authorize>
        <security:authorize access="hasAuthority('PERFIL_CM_MODMED')">
            <script src="resources/js/jsp/cmed_administrarMedidor.js?1.0.9" ></script>
            <script src="resources/js/jsp/cmed_busquedaAvanzada.js?1.0.9" type="text/javascript"></script>
            <script src="resources/js/jsp/cmed_pruebaContrastracion.js?1.0.9" type="text/javascript"></script>
            <script src="resources/js/jsp/cmed_medidorMovimiento.js?1.0.9" type="text/javascript"></script>
            <script src="resources/js/jsp/cmed_medidorPrecinto.js?1.0.9" type="text/javascript"></script>
            <script src="resources/js/jsp/cmed_adminMantenimientos.js?1.0.9" type="text/javascript"></script>
        </security:authorize>
        <security:authorize access="hasAuthority('PERFIL_CM_REGPRUCONMAS')">
            <script src="resources/js/jsp/cmed_pruebaContrastacionMasivo.js?1.0.9" type="text/javascript"></script>
        </security:authorize>
        <security:authorize access="hasAuthority('PERFIL_CM_VERIFINICIAL')">
            <script src="resources/js/jsp/cmed_verificacionInicial.js?1.0.9" type="text/javascript"></script>
        </security:authorize>
        <security:authorize access="hasAuthority('PERFIL_CM_VERIFPOSTERIOR')">
            <script src="resources/js/jsp/cmed_verificacionPosterior.js?1.0.9" type="text/javascript"></script>
        </security:authorize>
        <security:authorize access="hasAuthority('PERFIL_CM_ENVMEDLAB')">
            <script src="resources/js/jsp/cmed_envioMedidorLaboratorio.js?1.0.9" type="text/javascript"></script>
        </security:authorize>
    </security:authorize>            
    <security:authorize access="hasAnyAuthority('PERFIL_CM_CONHIS')">
        <security:authorize access="hasAuthority('PERFIL_CM_ADMHISCLIMED')">
            <script src="resources/js/jsp/cmed_historicoMedidorCliente.js?1.0.9" type="text/javascript"></script>
            <script src="resources/js/jsp/cmed_administrarHistoricoMedidor.js?1.0.9" type="text/javascript"></script>
        </security:authorize>                
        <security:authorize access="hasAuthority('PERFIL_CM_CONHISMEDCLI')">
            <script src="resources/js/jsp/cmed_consultaHistoricoMedidorCliente.js?1.0.9" type="text/javascript"></script>
        </security:authorize>                    
        <security:authorize access="hasAuthority('PERFIL_CM_REGPRUCON')">
            <script src="resources/js/jsp/cmed_busquedaAvanzadaConsultar.js?1.0.9" type="text/javascript"></script>
            <script src="resources/js/jsp/cmed_consultarPruebaConstrastacion.js?1.0.9" type="text/javascript"></script>
        </security:authorize>                
        <security:authorize access="hasAuthority('PERFIL_CM_EXPCLISIC')">
            <script src="resources/js/jsp/cmed_medidorClienteSici.js?1.0.9" type="text/javascript"></script>
        </security:authorize>
    </security:authorize>
    <security:authorize access="hasAnyAuthority('PERFIL_CM_ANACON')">
        <security:authorize access="hasAuthority('PERFIL_CM_AC_PRO')">
        </security:authorize >                
        <script src="resources/js/funcionesAjaxAnalisisConsumos.js?1.0.9" type="text/javascript"></script>
    </security:authorize>        
    <security:authorize access="hasAnyAuthority('PERFIL_CM_GESTMEDIDOR')">
        <script src="resources/js/jsp/cmed_gestionMedidores.js?1.0.9" type="text/javascript"></script>
        <script src="resources/js/jsp/cmed_gestionMedidoresDetalle.js?1.0.9" type="text/javascript"></script>
    </security:authorize >
    <security:authorize access="hasAnyAuthority('PERFIL_CM_GENPLAMAN')">
        <script src="resources/js/jsp/cmed_planesMantenimiento.js?1.0.9" type="text/javascript"></script>
        <script src="resources/js/jsp/cmed_planMantenimientoDetalle.js?1.0.9" type="text/javascript"></script>
    </security:authorize >
    <security:authorize access="hasAuthority('PERFIL_CM_REPCONMED')">
        <!-- REPORTES-MEDIDORES -->
    </security:authorize >
    <security:authorize access="hasAnyAuthority('PERFIL_CM_MANTAB','PERFIL_CM_MANTABTIP','PERFIL_CM_MANTABPARA')">
        <script src="resources/js/jsp/cmed_mantenimientoAdminMarca.js?1.0.9" type="text/javascript"></script>
        <script src="resources/js/jsp/cmed_mantenimientoMarca.js?1.0.9" type="text/javascript"></script>
        <script src="resources/js/jsp/cmed_mantenimientoModelo.js?1.0.9" type="text/javascript"></script>
        <script src="resources/js/jsp/cmed_mantenimientoAdminModelo.js?1.0.9" type="text/javascript"></script>
    </security:authorize>
    <security:authorize access="hasAuthority('PERFIL_CM_AC_CON')">
        <script src="resources/js/jsp/acon_consultarEstadisticasPeriodo.js?1.0.9" type="text/javascript"></script>
    </security:authorize>
    <security:authorize access="hasAuthority('PERFIL_CM_AC_PRO')">
        <script src="resources/js/jsp/acon_procesarEstadisticasPeriodo.js?1.0.9" type="text/javascript"></script>
    </security:authorize>
    <security:authorize access="hasAuthority('PERFIL_CM_REPCONMED')">
        <script src="resources/js/jsp/cmed_reportes.js?1.0.9" type="text/javascript"></script>
    </security:authorize>
</security:authorize>