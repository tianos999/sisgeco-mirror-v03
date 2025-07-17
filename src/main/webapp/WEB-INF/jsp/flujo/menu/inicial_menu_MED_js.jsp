<%-- 
    Document   : inicial_menu_MAC
    Created on : 25/06/2014, 04:58:57 PM
    Author     : USUARIO
--%>

<%@page contentType="text/html" pageEncoding="windows-1252"%>
<%@taglib prefix="security" uri="http://www.springframework.org/security/tags" %>
<!DOCTYPE html>
<security:authorize access="hasAuthority('PERFIL_MED')">
    <script src="js/funcionesAjaxMedicion.js?1.0.9" type="text/javascript"></script>
    <security:authorize access="hasAuthority('PERFIL_MED_SUM')">
        <security:authorize access="hasAuthority('PERFIL_MED_ASISECLEC')">
            <script src="js/jsp/cat_secuenciarSuministros.js?1.0.9" type="text/javascript"></script>
        </security:authorize>
        <security:authorize access="hasAuthority('PERFIL_MED_ASIRUTLEC')">
            <script src="js/jsp/cat_asignarRutaAGrupo.js?1.0.9" type="text/javascript"></script>
        </security:authorize>
    </security:authorize>

    <security:authorize access="hasAuthority('PERFIL_MED_LEC')">
        <security:authorize access="hasAuthority('PERFIL_MED_GENPADLEC')">
            <script src="js/jsp/med_GenerarPadronLecturas.js?1.0.9" type="text/javascript"></script>
        </security:authorize>
        <security:authorize access="hasAuthority('PERFIL_MED_EMIPADLEC')">
            <script src="js/jsp/med_EmitirPadronLecturas.js?1.0.9" type="text/javascript"></script>
        </security:authorize>
        <security:authorize access="hasAuthority('PERFIL_MED_CARAVALEC')">
            <script src="js/jsp/med_cargarAvanceLecturas.js?1.0.9" type="text/javascript"></script>
        </security:authorize>
        <security:authorize access="hasAuthority('PERFIL_MED_CRILEC')">
            <script src="js/jsp/med_CriticarLecturas.js?1.0.9" type="text/javascript"></script>
        </security:authorize>
        <security:authorize access="hasAuthority('PERFIL_MED_CONCRILECSECTOR')">
            <script src="js/jsp/med_consultarSeguimientoCriticasSector.js?1.0.9" type="text/javascript"></script>
        </security:authorize>
        <security:authorize access="hasAuthority('PERFIL_MED_CONSEGCRILECTURASSUMINISTRO')">
            <script src="js/jsp/med_seguimientoCriticasSuministro.js?1.0.9" type="text/javascript"></script>
        </security:authorize>
        <security:authorize access="hasAuthority('PERFIL_MED_LEVCRIIND')">
            <script src="js/jsp/med_levantarCriticas.js?1.0.9" type="text/javascript"></script>
        </security:authorize>
        <security:authorize access="hasAuthority('PERFIL_MED_LEVCRIMAS')">
            <script src="js/jsp/med_levantarCriticasMasivo.js?1.0.9" type="text/javascript"></script>
        </security:authorize>
        <security:authorize access="hasAuthority('PERFIL_MED_CORREGIRLECTURAORIGENPADRON')">
            <script src="js/jsp/med_corregirLecturasOrigenPadron.js?1.0.9" type="text/javascript"></script>
        </security:authorize>
        <security:authorize access="hasAuthority('PERFIL_MED_INGRESARLECTURASUMINISTRO')">
            <script src="js/jsp/med_ingresarLecturaSuministro.js?1.0.9" type="text/javascript"></script>
        </security:authorize>
        <security:authorize access="hasAuthority('PERFIL_MED_CIERUT')">
            <script src="js/jsp/med_cerrar_rutas_lectura.js?1.0.9" type="text/javascript"></script>
        </security:authorize>
        <security:authorize access="hasAuthority('PERFIL_MED_EMIPADLEC_DISPOSITIVOS_RF')">
            <script src="js/jsp/med_EmitirPadronLecturasDispositivosRF.js?1.0.9" type="text/javascript"></script>
        </security:authorize>
    </security:authorize>

    <security:authorize access="hasAuthority('PERFIL_MED_CON')">
        <security:authorize access="hasAuthority('PERFIL_MED_GENPRECON')">
            <script src="js/jsp/med_generarPreConsumos.js?1.0.9" type="text/javascript"></script>
        </security:authorize>
        <security:authorize access="hasAuthority('PERFIL_MED_GENCON')">
            <script src="js/jsp/med_generarConsumos.js?1.0.9" type="text/javascript"></script>
        </security:authorize>
        <security:authorize access="hasAuthority('PERFIL_MED_CONCON')">
            <script src="js/jsp/med_Consulta_Consumos.js?1.0.9" type="text/javascript"></script>
        </security:authorize>
        <security:authorize access="hasAuthority('PERFIL_MED_AVICONELE')">
            <script src="js/jsp/med_Consulta_Aviso_Consumos_Elevados.js?1.0.9" type="text/javascript"></script>
        </security:authorize>
    </security:authorize>
    <security:authorize access="hasAuthority('PERFIL_MED_CON_ATI')">
        <security:authorize access="hasAuthority('PERFIL_MED_CON_ATI_DETERMINAR')">
            <script src="js/jsp/med_determinarConsumosAtipicos.js?1.0.9" type="text/javascript"></script>
        </security:authorize>
        <security:authorize access="hasAuthority('PERFIL_MED_CON_ATI_GENERAR')">
            <script src="js/jsp/med_generarInformeAtipicoMedicion.js?1.0.9" type="text/javascript"></script>
        </security:authorize>
        <security:authorize access="hasAuthority('PERFIL_MED_CON_ATI_INSPECCION')">
            <script src="js/jsp/med_registrarInspeccionConsumoAtipico.js?1.0.9" type="text/javascript"></script>
        </security:authorize>
        <security:authorize access="hasAuthority('PERFIL_MED_CON_ATI_DECISION')">
            <script src="js/jsp/med_registrarDecisionConsumoAtipico.js?1.0.9" type="text/javascript"></script>
        </security:authorize>
    </security:authorize>
    <security:authorize access="hasAuthority('PERFIL_MED_REGRESINS')">
        <script src="js/jsp/med_registrar_resultado_inspeccion.js?1.0.9" type="text/javascript"></script>
    </security:authorize>
    <security:authorize access="hasAuthority('PERFIL_MED_ASIG_VOLUMEN_SUMINISTRO')">
        <script src="js/jsp/med_asignar_volumen_promedio_suministro.js?1.0.9" type="text/javascript"></script>
    </security:authorize>
    <security:authorize access="hasAuthority('PERFIL_MED_ASIG_VOLUMEN_DESAGUESUMINISTROFUENTEPROPIA')">
        <script src="js/jsp/med_asignar_volumen_desague_fuente_propia.js?1.0.9" type="text/javascript"></script>
    </security:authorize>
    <security:authorize access="hasAuthority('PERFIL_MED_CIECICMED')">
        <script src="js/jsp/med_cerrar_ciclo_medicion.js?1.0.9" type="text/javascript"></script>
    </security:authorize>

    <security:authorize access="hasAuthority('PERFIL_MED_MANTAB')">
        <security:authorize access="hasAuthority('PERFIL_MED_MANTRUTLEC')">
            <script src="js/jsp/med_mantenimientoRutaLectura.js?1.0.9" type="text/javascript"></script>
            <script src="js/jsp/med_mantenimientoRutaLectura_detalle.js?1.0.9" type="text/javascript"></script>
        </security:authorize>
        <security:authorize access="hasAuthority('PERFIL_MED_MANTCICLOMED')">
            <script src="js/jsp/med_mantenimiento_cicloMedicion.js?1.0.9" type="text/javascript"></script>
        </security:authorize>
        <security:authorize access="hasAuthority('PERFIL_MED_MANPARCRI')">
            <script src="js/jsp/med_mantenimientoParametrosCriticas.js?1.0.9" type="text/javascript"></script>
        </security:authorize>
    </security:authorize>
    <security:authorize access="hasAuthority('PERFIL_MED_ASIGPARCRI')">
        <script src="js/jsp/med_Asignar_Parametros_Critica.js?1.0.9" type="text/javascript"></script>
    </security:authorize>
    <security:authorize access="hasAuthority('PERFIL_COB_CORTAR_ACTIVAR_TOMA_LECTURA')">
        <script src="js/jsp/cob_cortarActivarTomaLectura.js?1.0.9" type="text/javascript"></script>
    </security:authorize> 
    <security:authorize access="hasAuthority('PERFIL_MED_REP')">
        <script src="js/jsp/med_reportes.js?1.0.9" type="text/javascript"></script>
    </security:authorize>
    <security:authorize access="hasAuthority('PERFIL_MED_PRECON')">
        <script src="js/jsp/med_registrarPresionContinuidad.js?1.0.9" type="text/javascript"></script>
    </security:authorize>
    
    <!--PARA APP MOVIL DE TOMA DE LECTURAS-->
    <security:authorize access="hasAuthority('PERFIL_MED_APP_MOVIL')">
        <security:authorize access="hasAuthority('PERFIL_MED_APP_MOVIL_GESTIONAR_PADRON_SUMINISTROS_TOMA_LECTURA')">           
            <script src="js/jsp/med_gestionarPadronSuministrosTomaLectura.js?1.0.9" type="text/javascript"></script>
        </security:authorize>
    </security:authorize>
</security:authorize>