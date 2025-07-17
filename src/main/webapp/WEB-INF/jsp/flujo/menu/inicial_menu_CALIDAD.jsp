<%-- 
    Document   : inicial_menu_MAC
    Created on : 25/06/2014, 04:58:57 PM
    Author     : USUARIO
--%>

<%@page contentType="text/html" pageEncoding="windows-1252"%>
<%@taglib prefix="security" uri="http://www.springframework.org/security/tags" %>
<!DOCTYPE html>

<security:authorize access="hasAuthority('PERFIL_CALIDAD')">
    <li class="clMn">
        <a id="menuCalidad">
            <img class="image_tab" src="resources/imagenes/microscopio_128x128.png">CONTROL DE CALIDAD
        </a>
        <ul>
            <security:authorize access="hasAuthority('PERFIL_CALIDAD_MUESTREOREDES')">
                <li class="clIMn">
                    <a>MUESTREO EN REDES DE DISTRIBUCI&Oacute;N</a>
                    <ul>
                        <security:authorize access="hasAuthority('PERFIL_CALIDAD_MUESTREOREDES_GENERAR')">
                            <li class="clIMn">
                                <a><input type='button' class='btnTr2 fg-myMenu-indicator' onclick="crearTabNuevo('accionGenerarMuestreoCloroResidualRedesDistribucion', this.value);
                                        return false;" value='GENERAR MUESTREO EN REDES DE DISTRIBUCI&Oacute;N'></a>
                            </li>
                        </security:authorize>
                        <security:authorize access="hasAuthority('PERFIL_CALIDAD_AGREGARSUMINISTRO_MUESTREO')">
                            <li class="clIMn">
                                <a><input type='button' class='btnTr2 fg-myMenu-indicator' onclick="crearTabNuevo('accionAgregarSuministroMuestreoRedesDistribucion', this.value);
                                        return false;" value='AGREGAR SUMINISTRO A MUESTREO'></a>
                            </li>
                        </security:authorize> 
                        <security:authorize access="hasAuthority('PERFIL_CALIDAD_MUESTREOREDES_REGISTRAR')">
                            <li class="clIMn">
                                <a><input type='button' class='btnTr2 fg-myMenu-indicator' onclick="crearTabNuevo('accionRegistrarMuestreoCloroResidualRedesDistribucion', this.value);
                                        return false;" value='REGISTRAR MUESTREO EN REDES DE DISTRIBUCI&Oacute;N'></a>
                            </li>
                        </security:authorize>
                    </ul>
                </li>
            </security:authorize>
            <security:authorize access="hasAuthority('PERFIL_CALIDAD_INSPFIJOS')">
                <li class="clIMn">
                    <a>INSPECCIONES EN PUNTOS FIJOS</a>
                    <ul>
                        <security:authorize access="hasAuthority('PERFIL_CALIDAD_INSPFIJOS_PROGRAMAR')">
                            <li class="clIMn">
                                <a><input type='button' class='btnTr2 fg-myMenu-indicator' onclick="crearTabNuevo('accionProgramarInspeccionesPuntosFijos', this.value);
                                        return false;" value='PROGRAMAR INSPECCIONES EN PUNTOS FIJOS'></a>
                            </li>
                        </security:authorize> 
                        <security:authorize access="hasAuthority('PERFIL_CALIDAD_INSPFIJOS_REGISTRAR')">
                            <li class="clIMn">
                                <a><input type='button' class='btnTr2 fg-myMenu-indicator' onclick="crearTabNuevo('accionRegistrarInspeccionesPuntosFijos', this.value);
                                        return false;" value='REGISTRAR INSPECCIONES EN PUNTO FIJO'></a>
                            </li>
                        </security:authorize>
                    </ul>
                </li>
            </security:authorize>
            <security:authorize access="hasAuthority('PERFIL_CALIDAD_MANTABLAS')">
                <li class="clIMn">
                    <a>MANTENIMIENTO DE TABLAS</a>
                    <ul>
                        <security:authorize access="hasAuthority('PERFIL_CALIDAD_MANTABLAS_PARAMETROS')">
                            <li class="clIMn">
                                <a><input type='button' class='btnTr2 fg-myMenu-indicator' onclick="crearTabNuevo('accionMantenimientoControlCalidadParametros', this.value);
                                        return false;" value='MANT. PAR&Aacute;METROS CONTROL CALIDAD'></a>
                            </li>
                        </security:authorize>                    
                        <security:authorize access="hasAuthority('PERFIL_CALIDAD_MANTABLAS_PUNTOSFIJOS')">
                            <li class="clIMn">
                                <a><input type='button' class='btnTr2 fg-myMenu-indicator' onclick="crearTabNuevo('accionMantenimientoControlCalidadPuntos', this.value);
                                        return false;" value='MANT. PUNTOS FIJOS CONTROL CALIDAD'></a>
                            </li>
                        </security:authorize>                    
                    </ul>

                </li>
            </security:authorize>
            <security:authorize access="hasAuthority('PERFIL_CALIDAD_REPORTES')">
                <li class="clIMn">
                    <a><input type='button' class='btnTr2 fg-myMenu-indicator' onclick="crearTabNuevo('accionReportesCal', this.value);
                            return false;" value='REPORTES CALIDAD'></a>
                </li>
            </security:authorize> 
        </ul>
    </li>
</security:authorize>
