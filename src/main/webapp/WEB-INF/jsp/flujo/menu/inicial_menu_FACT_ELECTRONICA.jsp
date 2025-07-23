<%-- 
    Document   : inicial_menu_FACT_ELECTRONICA
    Created on : 22/05/2017, 09:10:49 AM
    Author     : jacostap
--%>

<%@page contentType="text/html" pageEncoding="windows-1252"%>
<%@taglib prefix="security" uri="http://www.springframework.org/security/tags" %>
<!DOCTYPE html>
<security:authorize access="hasAuthority('PERFIL_FACTURACION_ELECTRONICA')">
    <li class="clMn">
        <a id="menuOperaciones">
            <img class="image_tab" src="resources/imagenes/fact_elec_16x16.png">FACT. ELECTR&Oacute;NICA
        </a>
        <ul>
            <security:authorize access="hasAnyAuthority('PERFIL_FACT_ELEC_COMPROBANTES_PAGO')">
                <li class="clSMn">
                    <a>COMPROBANTES DE PAGO</a>
                    <ul>
                        <security:authorize access="hasAnyAuthority('PERFIL_FACT_ELEC_REGISTRAR_COMPROBANTES_PAGO')">
                            <li class="clIMn">
                                <a><input type='button' class='btnLink txtLabel' onclick="crearTabNuevo('accionRegistrarComprobantePago', this.value);
                                        return false;" value='REGISTRAR COMPROBANTE DE PAGO'></a>
                            </li>
                        </security:authorize>                                            
                    </ul>
                </li>
            </security:authorize>
            <security:authorize access="hasAnyAuthority('PERFIL_FACT_ELEC_PROCESOS')">
                <li class="clSMn">
                    <a>PROCESOS</a>
                    <ul>
                        <security:authorize access="hasAnyAuthority('PERFIL_FACT_ELEC_GENERAR_ARCHIVO_SUNAT')">
                            <!--
                            <li class="clIMn">
                                <a><input type='button' class='btnLink txtLabel' onclick="crearTabNuevo('accionGenerarArchivosSunat', this.value);
                                        return false;" value='GENERAR ARCHIVOS SUNAT'></a>
                            </li>
                            -->
                            <li class="clIMn">
                                <a><input type='button' class='btnLink txtLabel' onclick="crearTabNuevo('accionGenerarArchivosRecibosServicioPublicoSunat', this.value);
                                        return false;" value='GENERAR ARCHIVOS RECIBOS SERVICIO PÚBLICO SUNAT'></a>
                            </li>
                        </security:authorize>
                        <security:authorize access="hasAnyAuthority('PERFIL_FACT_ELEC_VALIDAR_ARCHIVO_SUNAT')">
                            <li class="clIMn">
                                <a><input type='button' class='btnLink txtLabel' onclick="crearTabNuevo('accionValidarArchivosSunat', this.value);
                                        return false;" value='VALIDAR ARCHIVOS SUNAT'></a>
                            </li>
                        </security:authorize>
                    </ul>
                </li>
            </security:authorize>
            <security:authorize access="hasAuthority('PERFIL_FACT_ELEC_ADMSOL')">
                <li class="clSMn">
                    <a>SOLICITUDES</a>
                    <ul>
                        <security:authorize access="hasAuthority('PERFIL_FACT_ELEC_SOLPEN')">
                            <li class="clIMn">
                                <a><input type='button' class='btnLink txtLabel' onclick="crearTabNuevo('accionMonitorearAvanceSolicitudes', this.value, AREA.FACTURACION_E);
                                                                        return false;" value='MONITOREAR AVANCE DE SOLICITUDES'></a>
                            </li>
                        </security:authorize>
                        <security:authorize access="hasAuthority('PERFIL_FACT_ELEC_ATESOL')">
                            <li class="clIMn">
                                <a><input type='button' class='btnLink txtLabel' onclick="crearTabNuevo('accionDerivarSolicitudes', this.value, AREA.FACTURACION_E);
                                                                        return false;" value='DERIVAR SOLICITUDES'></a>
                            </li>
                        </security:authorize>
                    </ul>
                </li>
            </security:authorize>
            <security:authorize access="hasAnyAuthority('PERFIL_FACT_ELEC_DUPLICADOS')">
                <li class="clSMn">
                    <a><input type='button' class='btnTr2 txtLabel' onclick="crearTabNuevo('accionDuplicadosFactElectronica', this.value);
                            return false;" value='DUPLICADOS FACT. ELECTR&Oacute;NICA'></a>
                </li>
            </security:authorize>
            <security:authorize access="hasAnyAuthority('PERFIL_FACT_ELEC_REPORTES')">
                <li class="clSMn">
                    <a><input type='button' class='btnTr2 txtLabel' onclick="crearTabNuevo('accionReportesFacturacionElectronica', this.value);
                            return false;" value='REPORTES FACT. ELECTR&Oacute;NICA'></a>
                </li>
            </security:authorize>
        </ul>

    </li>
</security:authorize>
