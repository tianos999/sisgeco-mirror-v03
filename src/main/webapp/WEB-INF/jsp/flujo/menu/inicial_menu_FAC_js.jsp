<%-- 
    Document   : inicial_menu_MAC
    Created on : 25/06/2014, 04:58:57 PM
    Author     : USUARIO
--%>

<%@page contentType="text/html" pageEncoding="windows-1252"%>
<%@taglib prefix="security" uri="http://www.springframework.org/security/tags" %>
<!DOCTYPE html>
<security:authorize access="hasAuthority('PERFIL_FAC')">
    <script src="resources/js/funcionesAjaxFacturacion.js?1.0.9" type="text/javascript"></script>
    <security:authorize access="hasAuthority('PERFIL_FAC_RECFAC')">
        <security:authorize access="hasAuthority('PERFIL_FAC_EMIREC')">
            <script src="resources/js/jsp/fac_emitirRecibos.js?1.0.9" type="text/javascript"></script>
        </security:authorize>
        <security:authorize access="hasAuthority('PERFIL_FAC_EMIRECBANC')">
            <script src="resources/js/jsp/fac_emitirRecibosParaBancos.js?1.0.9" type="text/javascript"></script>
        </security:authorize>
        <security:authorize access="hasAuthority('PERFIL_FAC_EMINOT')">
            <script src="resources/js/jsp/fac_emitirNota.js?1.0.9" type="text/javascript"></script>
            <script src="resources/js/jsp/fac_emitirNotaVolumen.js?1.0.9" type="text/javascript"></script>
        </security:authorize>
        <security:authorize access="hasAuthority('PERFIL_FAC_EMINOTPRORRATEO')">
            <script src="resources/js/jsp/fac_emitirNotaPorNotaDebitoProrrateo.js?1.0.9" type="text/javascript"></script>
        </security:authorize>
        <security:authorize access="hasAuthority('PERFIL_FAC_MENREC')">
            <script src="resources/js/jsp/fac_editarMensajesDeRecibo.js?1.0.9" type="text/javascript"></script>
        </security:authorize>
    </security:authorize>
    <security:authorize access="hasAuthority('PERFIL_FAC_PRO')">
        <security:authorize access="hasAuthority('PERFIL_CARGAR_DESABASTECIMIENTOS_FAC')">
            <script src="resources/js/jsp/fac_cargarDesabastecimientos.js?1.0.9" type="text/javascript"></script>
        </security:authorize>
        <security:authorize access="hasAuthority('PERFIL_PREFAC_FAC')">
            <script src="resources/js/jsp/fac_prefacturacion.js?1.0.9" type="text/javascript"></script>
        </security:authorize>
        <security:authorize access="hasAuthority('PERFIL_FAC_FAC')">
            <script src="resources/js/jsp/fac_facturacion.js?1.0.9" type="text/javascript"></script>
        </security:authorize>
        <security:authorize access="hasAuthority('PERFIL_FAC_COBSALFAV')">
            <script src="resources/js/jsp/fac_cobro_SaldoAFavor.js?1.0.9" type="text/javascript"></script>
        </security:authorize>
        <security:authorize access="hasAuthority('PERFIL_FAC_REFIMP')">
            <script src="resources/js/jsp/fac_refacturar_importes.js?1.0.9" type="text/javascript"></script>
        </security:authorize>
        <security:authorize access="hasAuthority('PERFIL_FAC_GENERARQR')">
            <script src="resources/js/jsp/med_generarQR.js?1.0.9" type="text/javascript"></script>
        </security:authorize>
        <security:authorize access="hasAuthority('PERFIL_FAC_ACTUALIZAR_AFILIACIONES')">
            <script src="resources/js/jsp/fac_actualizarAfiliacionesVisanet.js?1.0.9" type="text/javascript"></script>
        </security:authorize>
        <security:authorize access="hasAuthority('PERFIL_FAC_ENVIAR_RECI_AFILIADOS_REC_DIG')">
            <script src="resources/js/jsp/fac_enviarRecibosACorreosAfiliadosMasivo.js?1.0.9" type="text/javascript"></script>
        </security:authorize>
    </security:authorize>

    <security:authorize access="hasAuthority('PERFIL_FAC_MANTAB')">
        <security:authorize access="hasAuthority('PERFIL_FAC_MANCATEG')">
            <script src="resources/js/jsp/fac_mantenimientoCategoria.js?1.0.9" type="text/javascript"></script>
        </security:authorize>
        <security:authorize access="hasAuthority('PERFIL_FAC_AMBTAR')">
            <script src="resources/js/jsp/fac_mantenimientoAmbitoTarifario.js?1.0.9" type="text/javascript"></script>
            <script src="resources/js/jsp/fac_mantenimientoAmbitoTarifarioDetalle.js?1.0.9" type="text/javascript"></script>
            <script src="resources/js/jsp/fac_mantenimientoAmbitoTarifarioRango.js?1.0.9" type="text/javascript"></script>
        </security:authorize>
        <security:authorize access="hasAuthority('PERFIL_FAC_MANTDISAMBITO')">
            <script src="resources/js/jsp/fac_mantenimientoDistritoAmbitoTarifario.js?1.0.9" type="text/javascript"></script> 
        </security:authorize>
        <security:authorize access="hasAuthority('PERFIL_FAC_MANTCONCE')">
            <script src="resources/js/jsp/fac_mantenimientoTbConceptos.js?1.0.9" type="text/javascript"></script>
        </security:authorize>
        <security:authorize access="hasAuthority('PERFIL_FAC_MANTASIEN')">
            <script src="resources/js/jsp/fac_mantenimientoAsientos.js?1.0.9" type="text/javascript"></script>
        </security:authorize>
    </security:authorize>

    <security:authorize access="hasAuthority('PERFIL_FAC_ANUCAR')">
        <script src="resources/js/jsp/fac_anularCargos.js?1.0.9" type="text/javascript"></script>
    </security:authorize>
    <security:authorize access="hasAuthority('PERFIL_FAC_CARCONPF')">
        <script src="resources/js/jsp/fac_cargarConceptoProximaFacturacion.js?1.0.9" type="text/javascript"></script>
    </security:authorize>
    <security:authorize access="hasAuthority('PERFIL_FAC_REGCRO')">
        <script src="resources/js/jsp/fac_registrarCronogramaFacturacion.js?1.0.9" type="text/javascript"></script>
    </security:authorize>
    <security:authorize access="hasAuthority('PERFIL_FAC_RECIBODIGITAL')">
        <security:authorize access="hasAuthority('PERFIL_FAC_AFILIAR_RECIBODIGITAL')">
           <script src="resources/js/jsp/fac_afiliarReciboDigital.js?1.0.9" type="text/javascript"></script>
        </security:authorize>
        <security:authorize access="hasAuthority('PERFIL_FAC_DESAFILIAR_RECIBODIGITAL')">
           <script src="resources/js/jsp/fac_desafiliarReciboDigital.js?1.0.9" type="text/javascript"></script>
        </security:authorize>
    </security:authorize>
    <security:authorize access="hasAuthority('PERFIL_FAC_DEV_NOTA_COBRANZA')">
        <script src="resources/js/jsp/fac_devolucionNotaCobranza.js?1.0.9" type="text/javascript"></script>
    </security:authorize>
    <security:authorize access="hasAuthority('PERFIL_FAC_CALIMAGU')">
        <script src="resources/js/jsp/fac_simulador_calculo_importe_agua.js?1.0.9" type="text/javascript"></script>
    </security:authorize> 
    <security:authorize access="hasAuthority('PERFIL_FAC_CALIMAGUMA')">
        <script src="resources/js/jsp/fac_simulador_calculo_importe_agua_masiva.js?1.0.9" type="text/javascript"></script>
    </security:authorize>     
    <security:authorize access="hasAuthority('PERFIL_FAC_RECREFACTURADOS')">
        <security:authorize access="hasAuthority('PERFIL_FAC_RECREFACTURADOS_CONSULTA')">
            <script src="resources/js/jsp/fac_recibos_refacturados_reclamo.js?1.0.9" type="text/javascript"></script>
        </security:authorize>
        <security:authorize access="hasAuthority('PERFIL_FAC_RECREFACTURADOS_GENERNOTA')">
            <script src="resources/js/jsp/fac_generar_nota_proceso_reclamo.js?1.0.9" type="text/javascript"></script>
        </security:authorize>
    </security:authorize>
    <security:authorize access="hasAuthority('PERFIL_FAC_CUADRO_ANALITICO_REFACTURACION')">
        <script src="resources/js/jsp/fac_cuadroAnaliticoRefacturacion.js?1.0.9" type="text/javascript"></script>
    </security:authorize>
    <security:authorize access="hasAuthority('PERFIL_FAC_REP')">
        <script src="resources/js/jsp/fac_reportes.js?1.0.9" type="text/javascript"></script>
    </security:authorize>
    <security:authorize access="hasAuthority('PERFIL_FAC_DUPLICADORECIBOFACTURACION')">
        <script src="resources/js/jsp/fac_duplicadoReciboFacturacion.js?1.0.9" type="text/javascript"></script>
    </security:authorize>
    <security:authorize access="hasAuthority('PERFIL_FAC_LIBERAR_RECIBOS_PRORRATEO')">
        <script src="resources/js/jsp/fac_liberarReciboProrrateo.js?1.0.9" type="text/javascript"></script>
    </security:authorize>
</security:authorize>