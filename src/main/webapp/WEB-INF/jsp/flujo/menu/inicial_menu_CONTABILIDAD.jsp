<%-- 
    Document   : inicial_menu_MAC
    Created on : 25/06/2014, 04:58:57 PM
    Author     : USUARIO
--%>

<%@page contentType="text/html" pageEncoding="windows-1252"%>
<%@taglib prefix="security" uri="http://www.springframework.org/security/tags" %>
<!DOCTYPE html>
<security:authorize access="hasAuthority('PERFIL_CONTABILIDAD')">
    <li class="clMn">
        <a id="menuTesoreria">
            <img class="image_tab" src="resources/imagenes/calculadora_16x16.png">CONTABILIDAD
        </a>
        <ul>
            <security:authorize access="hasAuthority('PERFIL_CONTABILIDAD_INGSOL')">
                <li class="clSMn">
                    <a>SOLICITUDES DE SERVICIO</a>
                    <ul>
                         <security:authorize access="hasAuthority('PERFIL_CONTABILIDAD_SOLPENSER')">
                            <li class="clIMn">
                                <a><input type='button' class='btnLink txtLabel' onclick="crearTabNuevo('accionIngresarSolicitudServicioUnicoSSPS', this.value);
                                    return false;" value='APLICACI&Oacute;N PENALIDAD SERVICE'></a>
                            </li>
                        </security:authorize>                                                 
                    </ul>
                </li>
            </security:authorize>
            <security:authorize access="hasAuthority('PERFIL_CONTABILIDAD_ADMSOL')">
                <li class="clSMn">
                    <a>SOLICITUDES</a>
                    <ul>                       
                        <security:authorize access="hasAuthority('PERFIL_CONTABILIDAD_SOLPEN')">
                            <li class="clIMn">
                                <a><input type='button' class='btnLink txtLabel' onclick="crearTabNuevo('accionMonitorearAvanceSolicitudes', this.value, AREA.CONTABILIDAD);
                                        return false;" value='MONITOREAR AVANCE DE SOLICITUDES'></a>
                            </li>
                        </security:authorize>
                        <security:authorize access="hasAuthority('PERFIL_CONTABILIDAD_ATESOL')">
                            <li class="clIMn">
                                <a><input type='button' class='btnLink txtLabel' onclick="crearTabNuevo('accionDerivarSolicitudes', this.value, AREA.CONTABILIDAD);
                                        return false;" value='DERIVAR SOLICITUDES'></a>
                            </li>
                        </security:authorize>
                    </ul>
                </li>
            </security:authorize>
            <security:authorize access="hasAuthority('PERFIL_CONTABILIDAD_TARJETAS')">
                <li class="clIMn">
                    <a><input type='button' class='btnTr2 fg-myMenu-indicator' onclick="crearTabNuevo('accionAsignarMontoTarjetas', this.value);
                        return false;" value='DEP&Oacute;SITOS TARJETAS ELECTR&Oacute;NICAS'></a>
                </li>
            </security:authorize>
            <security:authorize access="hasAuthority('PERFIL_CONTABILIDAD_REDDIGITAL')">
                <li class="clIMn">
                    <a><input type='button' class='btnTr2 fg-myMenu-indicator' onclick="crearTabNuevo('accionAsignarDepositosRedDigital', this.value);
                        return false;" value='DEP&Oacute;SITOS RED DIGITAL'></a>
                </li>
            </security:authorize>
            <security:authorize access="hasAuthority('PERFIL_CONTABILIDAD_SCOTIABANK')">
                <li class="clIMn">
                    <a><input type='button' class='btnTr2 fg-myMenu-indicator' onclick="crearTabNuevo('accionAsignarDepositosScotiabank', this.value);
                        return false;" value='DEP&Oacute;SITOS SCOTIABANK'></a>
                </li>
            </security:authorize>
                
            <security:authorize access="hasAnyAuthority('PERFIL_CONTABILIDAD')">
                <security:authorize access="hasAuthority('PERFIL_CONTABILIDAD_REP')">
                <li class="clIMn">
                    <a><input type='button' class='btnTr2 fg-myMenu-indicator' onclick="crearTabNuevo('accionReportesContabilidad', this.value);
                                        return false;" value='REPORTES CONTABILIDAD'></a>
                </li>
                </security:authorize>
            </security:authorize>

        </ul>
    </li>
</security:authorize>