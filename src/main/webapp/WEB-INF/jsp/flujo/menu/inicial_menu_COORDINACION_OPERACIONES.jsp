<%-- 
    Document   : inicial_menu_COORDINACION_OPERACIONES
    Created on : 27/07/2021, 06:49:32 PM
    Author     : jacostap
--%>

<%@page contentType="text/html" pageEncoding="windows-1252"%>
<%@taglib prefix="security" uri="http://www.springframework.org/security/tags" %>
<!DOCTYPE html>

<security:authorize access="hasAuthority('PERFIL_COORDINACION_OPERACIONES')">
    <li class="clMn">
        <a id="menuVMA">
            <img class="image_tab" src="resources/imagenes/operaciones_16x16.png">COORD. PROD. Y DIST.
        </a>
        <ul>
            <security:authorize access="hasAuthority('PERFIL_COORDINACION_OPERACIONES_ADMSOL')">
                <li class="clSMn">
                    <a>SOLICITUDES</a>
                    <ul>
                        <security:authorize access="hasAuthority('PERFIL_COORDINACION_OPERACIONES_SOLPEN')">
                            <li class="clIMn">
                                <a><input type='button' class='btnLink txtLabel' onclick="crearTabNuevo('accionMonitorearAvanceSolicitudes', this.value, AREA.COORDINACION_PRODUCCION_DISTRIBUCION);
                                                                        return false;" value='MONITOREAR AVANCE DE SOLICITUDES'></a>
                            </li>
                        </security:authorize>
                        <security:authorize access="hasAuthority('PERFIL_COORDINACION_OPERACIONES_ATESOL')">
                            <li class="clIMn">
                                <a><input type='button' class='btnLink txtLabel' onclick="crearTabNuevo('accionDerivarSolicitudes', this.value, AREA.COORDINACION_PRODUCCION_DISTRIBUCION);
                                                                        return false;" value='DERIVAR SOLICITUDES'></a>
                            </li>
                        </security:authorize>
                    </ul>
                </li>
            </security:authorize>
            <security:authorize access="hasAuthority('PERFIL_COORDINACION_OPERACIONES_ADMSOLATEPRO')">
                <li class="clSMn">
                    <a>PROBLEMAS</a>
                    <ul>
                        <security:authorize access="hasAuthority('PERFIL_COORDINACION_OPERACIONES_CONSEGPRO')">
                            <li class="clIMn">
                                <a><input type='button' class='btnLink txtLabel' onclick="crearTabNuevo('accionSeguimientoProblemas', this.value);
                                        return false;" value='SEGUIMIENTO DE PROBLEMAS'></a>
                            </li>
                        </security:authorize>
                        <security:authorize access="hasAuthority('PERFIL_COORDINACION_OPERACIONES_ATEPRO')">
                            <li class="clIMn">
                                <a><input type='button' class='btnLink txtLabel' onclick="crearTabNuevo('accionDerivarProblemas', this.value, AREA.COORDINACION_PRODUCCION_DISTRIBUCION);
                                        return false;" value='DERIVAR PROBLEMAS'></a>
                            </li>
                        </security:authorize>
                    </ul>
                </li>
            </security:authorize>
            <security:authorize access="hasAuthority('PERFIL_COORDINACION_OPERACIONES_ADMREC')">
                <li class="clSMn">
                    <a>RECLAMOS, RECONSID., APELACIONES</a>
                    <ul>
                        <security:authorize access="hasAuthority('PERFIL_COORDINACION_OPERACIONES_CONSEGREC')">
                            <li class="clIMn">
                                <a><input type='button' class='btnLink txtLabel' onclick="crearTabNuevo('accionSeguimientoReclamos', this.value);
                                        return false;" value='SEGUIMIENTO DE RECLAMOS'></a>
                            </li>
                        </security:authorize>
                        <security:authorize access="hasAuthority('PERFIL_COORDINACION_OPERACIONES_ATEREC')">
                            <li class="clIMn">
                                <a><input type='button' class='btnLink txtLabel' onclick="crearTabNuevo('accionDerivarReclamos', this.value, AREA.COORDINACION_PRODUCCION_DISTRIBUCION);
                                        return false;" value='DERIVAR RECLAMOS'></a>
                            </li>
                        </security:authorize>
                        <security:authorize access="hasAuthority('PERFIL_COORDINACION_OPERACIONES_CONSEGRECREC')">
                            <li class="clIMn">
                                <a><input type='button' class='btnLink txtLabel' onclick="crearTabNuevo('accionSeguimientoRecursoReconsideracion', this.value);
                                        return false;" value='SEGUIMIENTO DE RECONSIDERACION'></a>
                            </li>
                        </security:authorize>
                        <security:authorize access="hasAuthority('PERFIL_COORDINACION_OPERACIONES_ATERECREC')">
                            <li class="clIMn">
                                <a><input type='button' class='btnLink txtLabel' onclick="crearTabNuevo('accionDerivarRecursoReconsideracion', this.value, AREA.COORDINACION_PRODUCCION_DISTRIBUCION);
                                        return false;" value='DERIVAR RECONSIDERACION'></a>
                            </li>
                        </security:authorize>
                        <security:authorize access="hasAuthority('PERFIL_COORDINACION_OPERACIONES_CONSEGAPE')">
                            <li class="clIMn">
                                <a><input type='button' class='btnLink txtLabel' onclick="crearTabNuevo('accionSeguimientoRecursoApelacion', this.value);
                                        return false;" value='SEGUIMIENTO DE APELACION'></a>
                            </li>
                        </security:authorize>
                        <security:authorize access="hasAuthority('PERFIL_COORDINACION_OPERACIONES_ATERECAPE')">
                            <li>
                                <a><input type='button' class='btnLink txtLabel' onclick="crearTabNuevo('accionDerivarRecursoApelacion',this.value, AREA.COORDINACION_PRODUCCION_DISTRIBUCION);return false;" value='DERIVAR APELACION'></a>
                            </li>
                        </security:authorize>
                        <security:authorize access="hasAuthority('PERFIL_COORDINACION_OPERACIONES_MONAVAREC')">
                            <li class="clIMn">
                                <a><input type='button' class='btnLink txtLabel' onclick="crearTabNuevo('accionMonitorearAvanceReclamos', this.value, AREA.COORDINACION_PRODUCCION_DISTRIBUCION);
                                        return false;" value='MONITOREAR AVANCE DE RECLAMOS'></a>
                            </li>
                        </security:authorize>
                    </ul>
                </li>
            </security:authorize>
        </ul>
    </li>
</security:authorize>
