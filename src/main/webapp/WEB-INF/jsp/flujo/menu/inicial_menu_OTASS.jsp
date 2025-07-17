<%-- 
    Document   : inicial_menu_OTASS
    Created on : 25/06/2014, 04:58:57 PM
    Author     : USUARIO
--%>

<%@page contentType="text/html" pageEncoding="windows-1252"%>
<%@taglib prefix="security" uri="http://www.springframework.org/security/tags" %>
<!DOCTYPE html>
<security:authorize access="hasAuthority('PERFIL_OTASS')">
    <li class="clMn">
        <a id="menuOTASS">
            <img class="image_tab" src="resources/imagenes/logo_otass_16x16.png">OTASS
        </a>
        <ul>
            <security:authorize access="hasAuthority('PERFIL_OTASS_GENERAR_CARTAS_NOTIFICACION')">
                            <li class="clIMn">
                                <a><input type='button' class='btnTr2 fg-myMenu-indicator' onclick="crearTabNuevo('accionGenerarCartasNotificacion', this.value, AREA.OTASS);
                                        return false;" value='GENERAR CARTAS DE NOTIFICACION'></a>
                            </li>
                        </security:authorize>
            <security:authorize access="hasAuthority('PERFIL_OTASS_MONITOREO_PROYECTOS')">
                <li class="clIMn">
                    <a><input type='button' class='btnTr2 fg-myMenu-indicator' onclick="crearTabNuevo('accionMonitoreoProyectosOtass', this.value, AREA.OTASS); return false;" value='MONITOREO PROYECTOS OTASS'></a>
                </li>
            </security:authorize>
                
            <security:authorize access="hasAuthority('PERFIL_OTASS_MANTENIMIENTO_TABLAS')">
                <li class="clSMn">
                    <a>MANTENIMIENTO DE TABLAS</a>
                    <ul>
                        <security:authorize access="hasAuthority('PERFIL_OTASS_MANTENIMIENTO_TABLAS_PROYECTO')">
                            <li class="clIMn">
                                <a><input type='button' class='btnTr2 fg-myMenu-indicator' onclick="crearTabNuevo('accionMantenimientoProyectoOtass', this.value, AREA.OTASS);
                                        return false;" value='MANTENIMIENTO DE PROYECTO'></a>
                            </li>
                        </security:authorize>
                        <security:authorize access="hasAuthority('PERFIL_OTASS_MANTENIMIENTO_TABLAS_PROYECTO_ZONAL')">
                            <li class="clIMn">
                                <a><input type='button' class='btnTr2 fg-myMenu-indicator' onclick="crearTabNuevo('accionMantenimientoProyectoOtassZonal', this.value, AREA.OTASS);
                                        return false;" value='MANTENIMIENTO DE PROYECTO ZONAL'></a>
                            </li>
                        </security:authorize>
                        <security:authorize access="hasAuthority('PERFIL_OTASS_MANTENIMIENTO_TABLAS_PERSONAL')">
                            <li class="clIMn">
                                <a><input type='button' class='btnTr2 fg-myMenu-indicator' onclick="crearTabNuevo('accionMantenimientoProyectoOtassPersonal', this.value, AREA.OTASS);
                                        return false;" value='MANTENIMIENTO DE PERSONAL OTASS'></a>
                            </li>
                        </security:authorize>
                        <security:authorize access="hasAuthority('PERFIL_OTASS_MANTENIMIENTO_TABLAS_METAS')">
                            <li class="clIMn">
                                <a><input type='button' class='btnTr2 fg-myMenu-indicator' onclick="crearTabNuevo('accionMantenimientoProyectoOtassPersonalMetas', this.value, AREA.OTASS);
                                        return false;" value='MANTENIMIENTO DE METAS'></a>
                            </li>
                        </security:authorize>
                        <security:authorize access="hasAuthority('PERFIL_OTASS_MANTENIMIENTO_TABLAS_PADRONES')">
                            <li class="clIMn">
                                <a><input type='button' class='btnTr2 fg-myMenu-indicator' onclick="crearTabNuevo('accionMantenimientoProyectoOtassPadrones', this.value, AREA.OTASS);
                                        return false;" value='MANTENIMIENTO DE PADRONES'></a>
                            </li>
                        </security:authorize>
                        <security:authorize access="hasAuthority('PERFIL_OTASS_MANTENIMIENTO_DOCUMENTO_SUSTENTO')">
                            <li class="clIMn">
                                <a><input type='button' class='btnTr2 fg-myMenu-indicator' onclick="crearTabNuevo('accionMantenimientoProyectoOtassDocumentoSustento', this.value, AREA.OTASS);
                                        return false;" value='MANTENIMIENTO DE DOCUMENTO SUSTENTO'></a>
                            </li>
                        </security:authorize>
                        <security:authorize access="hasAuthority('PERFIL_OTASS_MANTENIMIENTO_BIENES_SERVICIOS')">
                            <li class="clIMn">
                                <a><input type='button' class='btnTr2 fg-myMenu-indicator' onclick="crearTabNuevo('accionMantenimientoProyectoOtassBienesServicios', this.value, AREA.OTASS);
                                        return false;" value='MANTENIMIENTO DE BIENES SERVICIOS'></a>
                            </li>
                        </security:authorize>
                        <security:authorize access="hasAuthority('PERFIL_OTASS_MANTENIMIENTO_SALDO')">
                            <li class="clIMn">
                                <a><input type='button' class='btnTr2 fg-myMenu-indicator' onclick="crearTabNuevo('accionMantenimientoProyectoOtassSaldo', this.value, AREA.OTASS);
                                        return false;" value='MANTENIMIENTO DE SALDO'></a>
                            </li>
                        </security:authorize>
                    </ul>
                </li>
            </security:authorize>
        </ul>
    </li>
</security:authorize>