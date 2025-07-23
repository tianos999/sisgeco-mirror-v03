<%-- 
    Document   : inicial_menu_MAC
    Created on : 25/06/2014, 04:58:57 PM
    Author     : USUARIO
--%>

<%@page contentType="text/html" pageEncoding="windows-1252"%>
<%@taglib prefix="security" uri="http://www.springframework.org/security/tags" %>
<!DOCTYPE html>
<security:authorize access="hasAuthority('PERFIL_COB')">
    <security:authorize access="hasAuthority('PERFIL_COB_PROCOR')">
        <security:authorize access="hasAuthority('PERFIL_COB_PROCORGENSIMPLE')">
            <script src="resources/js/jsp/cob_generarProgramaCortes.js?1.0.9" type="text/javascript"></script>
        </security:authorize>
        <security:authorize access="hasAuthority('PERFIL_COB_PROCORGENDRASTICO')">
            <script src="resources/js/jsp/cob_generarProgramaCortesDrastico.js?1.0.9" type="text/javascript"></script>
        </security:authorize>
        <security:authorize access="hasAuthority('PERFIL_COB_PROCORGENDESAGUE')">
            <script src="resources/js/jsp/cob_generarProgramaCortesDesague.js?1.0.9" type="text/javascript"></script>
        </security:authorize>
        <security:authorize access="hasAuthority('PERFIL_COB_PROCORGENMANUAL')">
            <script src="resources/js/jsp/cob_generarProgramaCortesManual.js?1.0.9" type="text/javascript"></script>
        </security:authorize>
        <security:authorize access="hasAuthority('PERFIL_COB_PROCORGENMANUALPORARCHIVO')">
            <script src="resources/js/jsp/cob_generarProgramaCortesManualPorArchivo.js?1.0.9" type="text/javascript"></script>
        </security:authorize>
    </security:authorize>    
    <security:authorize access="hasAuthority('PERFIL_COB_PROLEV')">
        <security:authorize access="hasAuthority('PERFIL_COB_PROLEVANTAMIENTOAGUA')">
            <script src="resources/js/jsp/cob_generarProgramaLevantamientoAgua.js?1.0.9" type="text/javascript"></script>
        </security:authorize>
        <security:authorize access="hasAuthority('PERFIL_COB_PROLEVANTAMIENTODESAGUE')">
        <!--    <script src="resources/js/jsp/cob_generarProgramaLevantamientoDesague.js?1.0.9" type="text/javascript"></script>-->
        </security:authorize>
        <security:authorize access="hasAuthority('PERFIL_COB_PROLEVANTAMIENTOMANUAL')">
            <script src="resources/js/jsp/cob_generarProgramaLevantamientoManual.js?1.0.9" type="text/javascript"></script>
        </security:authorize>
    </security:authorize>    
    <security:authorize access="hasAuthority('PERFIL_COB_SANEAMIENTO')">
        <script src="resources/js/jsp/cob_sanearCliente.js?1.0.9" type="text/javascript"></script>
    </security:authorize>
    <security:authorize access="hasAuthority('PERFIL_COB_ADMCON')">
        <security:authorize access="hasAuthority('PERFIL_COB_ANUCONAUTO')">
            <script src="resources/js/jsp/mac_anularConvenioAutomatico.js?1.0.9" type="text/javascript"></script>
        </security:authorize>
    </security:authorize>
    <security:authorize access="hasAuthority('PERFIL_COB_CHEQUES_TRANSFERENCIAS')">
        <script src="resources/js/jsp/cob_mantChequeTransferencia.js?1.0.9" type="text/javascript"></script>
        <script src="resources/js/jsp/cob_buscarChequeTransferencia.js?1.0.9" type="text/javascript"></script>
        <security:authorize access="hasAuthority('PERFIL_COB_REGISTRO_CHEQUES_TRANSFERENCIAS')">
            <script src="resources/js/jsp/cob_registrarChequeTransferencia.js?1.0.9" type="text/javascript"></script>
        </security:authorize>
    </security:authorize>
    <security:authorize access="hasAuthority('PERFIL_COB_ANALISIS_SALDOS')">
        <security:authorize access="hasAuthority('PERFIL_COB_ANALISIS_SALDOS_FAVOR')">
            <script src="resources/js/jsp/cob_analisisSaldoAFavor.js?1.0.9" type="text/javascript"></script>
        </security:authorize>
    </security:authorize>
    <security:authorize access="hasAuthority('PERFIL_COB_CARGA_TRABAJO')">
        <security:authorize access="hasAuthority('PERFIL_COB_GENERAR_CARGA_TRABAJO')">
            <script src="resources/js/jsp/cob_generarCargaTrabajoOperador.js?1.0.9" type="text/javascript"></script>
        </security:authorize>
    </security:authorize>
    <security:authorize access="hasAuthority('PERFIL_COB_ANULAR_ACTIVAR_FACTURACION')">
        <script src="resources/js/jsp/cob_anularActivarFacturacion.js?1.0.9" type="text/javascript"></script>
    </security:authorize>            
    <security:authorize access="hasAuthority('PERFIL_COB_GESTION_COBRANZA')">
        <script src="resources/js/jsp/cob_gestion_cobranza.js?1.0.9" type="text/javascript"></script>
    </security:authorize>
    <security:authorize access="hasAuthority('PERFIL_MED_GESTION_MEDICION')">
        <script src="resources/js/jsp/med_gestion_medicion.js?1.0.9" type="text/javascript"></script>
    </security:authorize>
    <security:authorize access="hasAuthority('PERFIL_COB_REP')">
        <script src="resources/js/jsp/cob_reportes.js?1.0.9" type="text/javascript"></script>
    </security:authorize>
    <security:authorize access="hasAuthority('PERFIL_COB_GENNOTAREGULARIZACIONCONTA')">
        <script src="resources/js/jsp/cob_generarNotaRegularizacionContabilidad.js?1.0.9" type="text/javascript"></script>
    </security:authorize>
    <security:authorize access="hasAuthority('PERFIL_COB_REACON')">
        <script src="resources/js/jsp/cob_reaperturas.js?1.0.9" type="text/javascript"></script>
    </security:authorize>
    <security:authorize access="hasAuthority('PERFIL_COB_PRIOCONCEP')">
        <script src="resources/js/jsp/cob_prioridadConceptos.js?1.0.9" type="text/javascript"></script>
    </security:authorize>
    <security:authorize access="hasAuthority('PERFIL_COB_GENFACORTADA')">
        <script src="resources/js/jsp/cob_generarFacturacionCortada.js?1.0.9" type="text/javascript"></script>
    </security:authorize>
    <security:authorize access="hasAuthority('PERFIL_COB_GENERAR_REAPERTURAS_SUMINISTROS')">
        <security:authorize access="hasAuthority('PERFIL_COB_REAPERTURAS_SUMINISTROS_CORTADOS_AL_DIA')">
            <script src="resources/js/jsp/cob_generarReaperturasSuministroCortadosAlDia.js?1.0.9" type="text/javascript"></script>
        </security:authorize>
    </security:authorize>
    <security:authorize access="hasAuthority('PERFIL_COB_ADMTASACONV')">
        <script src="resources/js/jsp/cob_asignarTasasCategoriaConvenio.js?1.0.9" type="text/javascript"></script>
    </security:authorize>

    <security:authorize access="hasAnyAuthority('PERFIL_COB_MANCART')">
        <script src="resources/js/jsp/cob_mantenimientoCartera.js?1.0.9" ></script>
    </security:authorize>

    <security:authorize access="hasAnyAuthority('PERFIL_COB_ADMPROJUD','PERFIL_COB_PROJUD','PERFIL_COB_REPPROJUD')">
        <security:authorize access="hasAuthority('PERFIL_COB_PROJUD')">
            <script src="resources/js/jsp/cob_administracionProcesosJudiciales.js?1.0.9" ></script>
        </security:authorize>
        <security:authorize access="hasAuthority('PERFIL_COB_REPPROJUD')">
            <script src="resources/js/jsp/cob_reportes_judiciales.js?1.0.9" ></script>
        </security:authorize>
    </security:authorize>
</security:authorize>