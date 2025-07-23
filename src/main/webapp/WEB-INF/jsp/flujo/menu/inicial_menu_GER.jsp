<%-- 
    Document   : inicial_menu_MAC
    Created on : 25/06/2014, 04:58:57 PM
    Author     : USUARIO
--%>

<%@page contentType="text/html" pageEncoding="windows-1252"%>
<%@taglib prefix="security" uri="http://www.springframework.org/security/tags" %>
<!DOCTYPE html>
<security:authorize access="hasAnyAuthority('PERFIL_GER')">
    <li class="clMn">
        <a id="menuOI">
            <img class="image_tab" src="resources/imagenes/estadisticos_16x16.png">GERENCIAL
        </a>
        <ul>
            <security:authorize access="hasAuthority('PERFIL_GER_MANTAB')">
                <li class="clSMn">
                    <a>MANTENIMIENTO DE TABLAS</a>
                    <ul>
                        <security:authorize access="hasAuthority('PERFIL_GER_MANT_ZONAL')">
                            <li class="clIMn">
                                <a><input type='button' class='btnTr2 fg-myMenu-indicator' onclick="crearTabNuevo('accionMantenimientoZonal', this.value);
                                        return false;" value='MANTENIMIENTO DE ZONAL'></a>
                            </li>
                        </security:authorize>
                        <security:authorize access="hasAuthority('PERFIL_GER_MANT_JEFE_ZONAL')">
                            <li class="clIMn">
                                <a><input type='button' class='btnTr2 fg-myMenu-indicator' onclick="crearTabNuevo('accionMantenimientoJefeZonal', this.value);
                                        return false;" value='MANTENIMIENTO DE JEFE ZONAL'></a>
                            </li>
                        </security:authorize>
                        <security:authorize access="hasAuthority('PERFIL_GER_MANT_COORDINADOR_COMERCIAL_ZONAL')">
                            <li class="clIMn">
                                <a><input type='button' class='btnTr2 fg-myMenu-indicator' onclick="crearTabNuevo('accionMantenimientoCoordinadorComercialZonal', this.value);
                                        return false;" value='MANTENIMIENTO COORDINADOR COMERCIAL ZONAL'></a>
                            </li>
                        </security:authorize>
                        <security:authorize access="hasAuthority('PERFIL_GER_MANT_PERIODO')">
                            <li class="clIMn">
                                <a><input type='button' class='btnTr2 fg-myMenu-indicator' onclick="crearTabNuevo('accionMantenimientoPeriodo', this.value);
                                        return false;" value='MANTENIMIENTO PERIODO'></a>
                            </li>
                        </security:authorize>
                        <security:authorize access="hasAuthority('PERFIL_GER_MANT_METZON')">
                            <li class="clIMn">
                                <a><input type='button' class='btnTr2 fg-myMenu-indicator' onclick="crearTabNuevo('accionMantenimientoMetasZonales', 'METAS ZONALES');
                                        return false;" value='MANTENIMIENTO METAS ZONALES'></a>
                            </li>
                        </security:authorize>
                        <security:authorize access="hasAuthority('PERFIL_GER_MANT_CONSUMOSEXTRAS')">
                            <li class="clIMn">
                                <a><input type='button' class='btnTr2 fg-myMenu-indicator' onclick="crearTabNuevo('accionMantenimientoConsumosExtras', 'CONSUMOS EXTRAS');
                                        return false;" value='MANTENIMIENTO CONSUMOS EXTRAS'></a>
                            </li>
                        </security:authorize>
                    </ul>
                </li>
            </security:authorize>
            <security:authorize access="hasAuthority('PERFIL_REP_ESTADISTICOS')">
                <li class="clIMn">
                    <a><input type='button' class='btnTr2 fg-myMenu-indicator' onclick="crearTabNuevo('accionEstadisticos', this.value);
                                        return false;" value='ESTAD&Iacute;STICOS'></a>
                </li>
            </security:authorize>
            <security:authorize access="hasAuthority('PERFIL_REP_COBRANZA_ACTUAL')">
                <li class="clIMn">
                    <a><input type='button' class='btnTr2 fg-myMenu-indicator' onclick="crearTabNuevo('accionEstadisticos', this.value);
                                        return false;" value='COBRANZA ACTUAL'></a>
                </li>
            </security:authorize>
            <security:authorize access="hasAuthority('PERFIL_GER_CONSULTAR_COBRANZA_ACTUAL')">
                <li class="clIMn">
                    <a><input type='button' class='btnTr2 fg-myMenu-indicator' onclick="crearTabNuevo('accionConsultarCobranzaActual', this.value);
                                        return false;" value='CONSULTAR COBRANZA ACTUAL'></a>
                </li>
            </security:authorize>
            <security:authorize access="hasAuthority('PERFIL_GER_REPORTES_GERENCIAL')">
                <li class="clIMn">
                    <a><input type='button' class='btnTr2 fg-myMenu-indicator' onclick="crearTabNuevo('accionGenerarReporteGerencial', this.value);
                                        return false;" value='REPORTES GERENCIAL'></a>
                </li>
            </security:authorize>
        </ul>

    </li>
</security:authorize>