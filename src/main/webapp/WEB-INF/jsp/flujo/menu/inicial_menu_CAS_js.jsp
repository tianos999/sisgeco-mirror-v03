<%-- 
    Document   : inicial_menu_MAC
    Created on : 25/06/2014, 04:58:57 PM
    Author     : USUARIO
--%>

<%@page contentType="text/html" pageEncoding="windows-1252"%>
<%@taglib prefix="security" uri="http://www.springframework.org/security/tags" %>
<!DOCTYPE html>
<security:authorize access="hasAuthority('PERFIL_CAS')">
    <script src="resources/js/funcionesAjaxCAS.js?1.0.9" type="text/javascript"></script>
    <security:authorize access="hasAuthority('PERFIL_CAS_OCUACC')">
        <security:authorize access="hasAuthority('PERFIL_CAS_REGOCURRENCIA')">
            <script src="resources/js/jsp/cas_registrarOcurrencia.js?1.0.9" type="text/javascript"></script>
        </security:authorize>
        <security:authorize access="hasAuthority('PERFIL_CAS_ANUACCION')">
            <script src="resources/js/jsp/cas_anularAcciones.js?1.0.9" type="text/javascript"></script>
        </security:authorize>
    </security:authorize>
    <security:authorize access="hasAuthority('PERFIL_CAS_CARTRA')">
        <security:authorize access="hasAuthority('PERFIL_CAS_GENARCHCARGATRABAJO')">
            <script src="resources/js/jsp/cas_generarArchivoCargaTrabajo.js?1.0.9" type="text/javascript"></script>
        </security:authorize>
        <security:authorize access="hasAuthority('PERFIL_CAS_CONSULTARCARGATRABAJO')">
            <script src="resources/js/jsp/cas_consultarCargaTrabajo.js?1.0.9" type="text/javascript"></script>
        </security:authorize>
        <security:authorize access="hasAuthority('PERFIL_CAS_SEGCARTRA')">
            <script src="resources/js/jsp/cas_seguimientoCargaTrabajo.js?1.0.9" type="text/javascript"></script>
            <script src="resources/js/jsp/cas_detalleSegCargaTrabajo.js?1.0.9" type="text/javascript"></script>
        </security:authorize>
    </security:authorize>
    <security:authorize access="hasAuthority('PERFIL_CAS_IMPEDIMENTOS')">
        <security:authorize access="hasAuthority('PERFIL_CAS_LEVANT_IMPED_PERMANENTES')">
            <script src="resources/js/jsp/cas_impedimentosSuministro.js?1.0.9" type="text/javascript"></script>
            <script src="resources/js/jsp/cas_impedimentoPermanenteDetalle.js?1.0.9" type="text/javascript"></script>
        </security:authorize>
        <security:authorize access="hasAuthority('PERFIL_CAS_LEVANT_IMPED_PERMANENTES_MASIVO')">
            <script src="resources/js/jsp/cas_impedimentosSuministroMasivo.js?1.0.9" type="text/javascript"></script>
        </security:authorize>
    </security:authorize>
     <security:authorize access="hasAuthority('PERFIL_CAS_INCIDENCIAS_OPERACIONALES')">
        <security:authorize access="hasAuthority('PERFIL_CAS_REGINCIDENCIAS_OPE')">
            <script src="resources/js/jsp/cas_registrarIncidenciasOpe.js?1.0.9" type="text/javascript"></script>
        </security:authorize>
    </security:authorize>        
    <security:authorize access="hasAuthority('PERFIL_CAS_REP')">
        <script src="resources/js/jsp/cas_reportes.js?1.0.9" type="text/javascript"></script>
    </security:authorize>
    <security:authorize access="hasAuthority('PERFIL_CAS_MUESTREO')">
        <security:authorize access="hasAuthority('PERFIL_CAS_GENMUESTREO')">
            <script src="resources/js/jsp/cas_generarMuestreo.js?1.0.9" type="text/javascript"></script>
        </security:authorize>
        <security:authorize access="hasAuthority('PERFIL_CAS_CARGAVANCMUESTREO')">
            <script src="resources/js/jsp/cas_cargaAvanceMuestreo.js?1.0.9" type="text/javascript"></script>
        </security:authorize>
    </security:authorize>
    <security:authorize access="hasAuthority('PERFIL_CAS_RESULTADOS')">
        <security:authorize access="hasAuthority('PERFIL_CAS_REGISRESULTADOS')">
            <script src="resources/js/jsp/cas_registrarResultados.js?1.0.9" type="text/javascript"></script>
        </security:authorize>
    </security:authorize>
    <security:authorize access="hasAuthority('PERFIL_CAS_UPDOWNIMAGENIMPEDIMENTOS')">
        <security:authorize access="hasAuthority('PERFIL_CAS_UPLOADIMAGENIMPEDIMENTOS')">
            <script src="resources/js/jsp/cas_adjuntarImagenesImpedimentosCAS.js?1.0.9" type="text/javascript"></script>
        </security:authorize>
    </security:authorize>
    <security:authorize access="hasAuthority('PERFIL_CAS_MANTAB')">
        <security:authorize access="hasAuthority('PERFIL_COB_MANTABTIPOACCION')">
            <script src="resources/js/jsp/cas_mantenimientoTipoAccion.js?1.0.9" type="text/javascript"></script>
        </security:authorize>
    </security:authorize>
</security:authorize>