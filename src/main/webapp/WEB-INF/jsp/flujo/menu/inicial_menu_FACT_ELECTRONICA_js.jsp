<%@page contentType="text/html" pageEncoding="windows-1252"%>
<%@taglib prefix="security" uri="http://www.springframework.org/security/tags" %>
<!DOCTYPE html>
<security:authorize access="hasAuthority('PERFIL_FACTURACION_ELECTRONICA')">
    <security:authorize access="hasAuthority('PERFIL_FACT_ELEC_COMPROBANTES_PAGO')">
        <security:authorize access="hasAuthority('PERFIL_FACT_ELEC_REGISTRAR_COMPROBANTES_PAGO')">
            <script src="resources/js/jsp/facelec_registrarComprobantePago.js?1.0.9" type="text/javascript"></script>
            <script src="resources/js/jsp/facelec_registrarComprobantePagoInicial.js?1.0.9" type="text/javascript"></script>                    
        </security:authorize>
    </security:authorize>
    <security:authorize access="hasAuthority('PERFIL_FACT_ELEC_PROCESOS')">
        <security:authorize access="hasAuthority('PERFIL_FACT_ELEC_GENERAR_ARCHIVO_SUNAT')">
            <script src="resources/js/jsp/facelec_generarAchivosSunat.js?1.0.9" type="text/javascript"></script>
            <script src="resources/js/jsp/facelec_generarAchivosRecibosServicoPublicoSunat.js?1.0.0" type="text/javascript"></script>
        </security:authorize>
        <security:authorize access="hasAuthority('PERFIL_FACT_ELEC_VALIDAR_ARCHIVO_SUNAT')">
            <script src="resources/js/jsp/facelec_validarAchivosSunat.js?1.0.9" type="text/javascript"></script>
        </security:authorize>
    </security:authorize>
    <security:authorize access="hasAuthority('PERFIL_FACT_ELEC_DUPLICADOS')">
        <script src="resources/js/jsp/facelec_duplicadosFacturacionElectronica.js?1.0.9" type="text/javascript"></script>
    </security:authorize>
    <security:authorize access="hasAuthority('PERFIL_FACT_ELEC_REPORTES')">
        <script src="resources/js/jsp/facelec_reportes.js?1.0.9" type="text/javascript"></script>
    </security:authorize>
</security:authorize>