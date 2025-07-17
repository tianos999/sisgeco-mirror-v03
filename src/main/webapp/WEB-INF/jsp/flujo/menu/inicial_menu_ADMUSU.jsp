<%-- 
    Document   : inicial_menu_MAC
    Created on : 25/06/2014, 04:58:57 PM
    Author     : USUARIO
--%>

<%@page contentType="text/html" pageEncoding="windows-1252"%>
<%@taglib prefix="security" uri="http://www.springframework.org/security/tags" %>
<!DOCTYPE html>
<security:authorize access="hasAuthority('PERFIL_ADMUSU')">
    <li class="clMn">
        <a id="menuSeguridad">
            <img class="image_tab" src="resources/imagenes/seguridad_16x16.png">SEGURIDAD
        </a>
        <ul>
            <li class="clSMn">
                <a>USUARIO</a>
                <ul>
                    <li class="clIMn">
                        <a><input type='button' class='btnLink txtLabel' onclick="crearTabNuevo('accionAdministrarUsuario', this.value, '3');
                                                                return false;" value='ADMINISTRAR USUARIO'></a>
                    </li>
                    <li class="clIMn">
                        <a><input type='button' class='btnLink txtLabel' onclick="crearTabNuevo('accionAsignarRoles', this.value, '3');
                                                                return false;" value='ASIGNAR PERMISOS'></a>
                    </li>
                    <li class="clIMn">
                        <a><input type='button' class='btnLink txtLabel' onclick="crearTabNuevo('accionAsignarRolPredeterminado', this.value, '3');
                                                                return false;" value='ASIGNAR ROL PREDETERMINADO'></a>
                    </li>
                    <li class="clIMn">
                        <a><input type='button' class='btnLink txtLabel' onclick="crearTabNuevo('accionNotificacionesDeCorreo', this.value, '3');
                                                                return false;" value='ASIGNAR TIPO DE NOTIFICACIONES POR CORREO'></a>
                    </li>
                </ul>
            </li>
            <li class="clSMn">
                <a>ROL</a>
                <ul>
                    <li class="clIMn">
                        <a><input type='button' class='btnLink txtLabel' onclick="crearTabNuevo('accionAdministrarRoles', this.value, '3');
                                                                return false;" value='ADMINISTRAR ROL'></a>
                    </li>

                    <li class="clIMn">
                        <a><input type='button' class='btnLink txtLabel' onclick="crearTabNuevo('accionAdministrarRolPredeterminado', this.value, '3');
                                                                return false;" value='ADMINISTRAR ROL PREDETERMINADO'></a>
                    </li>
                </ul>
            </li>
            <li class="clSMn">
                <a>SISTEMA</a>
                <ul>
                    <li class="clIMn">
                        <a><input type='button' class='btnLink txtLabel' onclick="crearTabNuevo('accionAdministrarSistema', this.value, '3');
                                                                return false;" value='ACTUALIZAR SISTEMA'></a>
                    </li>
                    <li class="clIMn">
                        <a><input type='button' class='btnLink txtLabel' onclick="crearTabNuevo('accionAdministrarNotificacionesSisgeco', this.value, '3');
                                                                return false;" value='NOTIFICACIONES SISGECO'></a>
                    </li>
                </ul>
            </li>
            <li class="clSMn">
                <a>MANTENIMIENTO DE TABLAS</a>
                <ul>
                    <li class="clIMn">
                        <a><input type="button" class='btnLink txtLabel' onclick="crearTabNuevo('accionMantMotivoBloqueo', this.value, '3');
                                                                return false" value="MOTIVO DE BLOQUEO"></a>
                    </li>
                </ul>
            </li>
        </ul>

    </li>
</security:authorize >