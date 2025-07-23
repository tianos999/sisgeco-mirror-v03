<%-- 
    Document   : inicial_menu_MAC
    Created on : 25/06/2014, 04:58:57 PM
    Author     : USUARIO
--%>

<%@page contentType="text/html" pageEncoding="windows-1252"%>
<%@taglib prefix="security" uri="http://www.springframework.org/security/tags" %>
<!DOCTYPE html>
<security:authorize access="hasAuthority('PERFIL_CM')">
    <li class="clMn">
        <a id="menuControlMedidores">
            <img class="image_tab" src="resources/imagenes/medidor_16x16.png">MEDIDORES
        </a>
        <ul>
            <security:authorize access="hasAuthority('PERFIL_CM_ADMMED')">
                <li class="clSMn">
                    <a>REGISTRO DE MEDIDORES</a>
                    <ul>
                        <security:authorize access="hasAuthority('PERFIL_CM_REGMED')">
                            <li class="clIMn">
                                <a><input type='button' class='btnLink txtLabel' onclick="crearTabNuevo('accionNuevoMedidor', this.value);
                                        return false;" value='REGISTRAR NUEVO MEDIDOR'></a>
                            </li>
                        </security:authorize>
                        <security:authorize access="hasAuthority('PERFIL_CM_MODMED')">
                            <li class="clIMn">
                                <a><input type='button' class='btnLink txtLabel' onclick="crearTabNuevo('accionBAEMedidor', this.value);
                                        return false;" value='ADMINISTRAR MEDIDOR'></a>
                            </li>
                        </security:authorize>
                        <security:authorize access="hasAnyAuthority('PERFIL_CM_VERIFINICIAL')">
                            <li class="clIMn">
                                <a><input type='button' class='btnLink txtLabel' onclick="crearTabNuevo('accionVerificacionInicial', this.value);
                                    return false;" value='VERIFICACI&Oacute;N INICIAL'></a>
                            </li>
                        </security:authorize>
                        <security:authorize access="hasAnyAuthority('PERFIL_CM_VERIFPOSTERIOR')">
                            <li class="clIMn">
                                <a><input type='button' class='btnLink txtLabel' onclick="crearTabNuevo('accionVerificacionPosterior', this.value);
                                    return false;" value='VERIFICACI&Oacute;N POSTERIOR'></a>
                            </li>
                        </security:authorize>
                        <security:authorize access="hasAnyAuthority('PERFIL_CM_REGPRUCONMAS')">
                            <li class="clIMn">
                                <a><input type='button' class='btnLink txtLabel' onclick="crearTabNuevo('accionPruebaContrastacionMasivo', this.value);
                                        return false;" value='PRUEBAS CONTRASTACI&Oacute;N MASIVO'></a>
                            </li>
                        </security:authorize>
                        <security:authorize access="hasAnyAuthority('PERFIL_CM_ENVMEDLAB')">
                            <li class="clIMn">
                                <a><input type='button' class='btnLink txtLabel' onclick="crearTabNuevo('accionEnviarMedidorLaboratorio', this.value);
                                        return false;" value='ENVIAR MEDIDOR A LABORATORIO'></a>
                            </li>
                        </security:authorize>
                    </ul>
                </li>
            </security:authorize>
            <security:authorize access="hasAuthority('PERFIL_CM_CONHIS')">
                <li class="clSMn">
                    <a>CONTROL DE HIST&Oacute;RICO</a>
                    <ul>
                        <security:authorize access="hasAuthority('PERFIL_CM_ADMHISCLIMED')">
                            <li class="clIMn">
                                <a><input type='button' class='btnLink txtLabel' onclick="crearTabNuevo('accionHistoricoMedidorCliente', this.value);
                                        return false;" value='ADMIN. HIST. CLIENTE-MEDIDOR'></a>
                            </li>
                        </security:authorize>
                        <security:authorize access="hasAuthority('PERFIL_CM_CONHISMEDCLI')">
                            <li class="clIMn">
                                <a><input type='button' class='btnLink txtLabel' onclick="crearTabNuevo('accionConsultaHistoricoMedidorCliente', this.value);
                                        return false;" value='CONSULTAR HIST. MEDIDOR-CLIENTE'></a>
                            </li>
                        </security:authorize>
                        <security:authorize access="hasAuthority('PERFIL_CM_REGPRUCON')">
                            <li class="clIMn">
                                <a><input type='button' class='btnLink2 txtLabel' onclick="crearTabNuevo('accionContrastacion', this.value);
                                        return false;" value='PRUEBAS DE CONTRASTACI&Oacute;N'></a>
                            </li>
                        </security:authorize>
                        <security:authorize access="hasAuthority('PERFIL_CM_EXPCLISIC')">
                            <li class="clIMn">
                                <a><input type='button' class='btnLink txtLabel' onclick="crearTabNuevo('accionMedidorClienteSici', this.value);
                                        return false;" value='ACT. MEDIDOR - CLIENTE SICI'></a>
                            </li>
                        </security:authorize>
                    </ul>
                </li>
            </security:authorize>
            <security:authorize access="hasAuthority('PERFIL_CM_ANACON')">
                <li class="clSMn">
                    <a>AN&Aacute;LISIS DE CONSUMOS</a>
                    <ul>
                        <security:authorize access="hasAuthority('PERFIL_CM_AC_PRO')">
                            <li class="clIMn">
                                <a><input type='button' class='btnLink txtLabel' onclick="crearTabNuevo('accionProcesar', this.value);
                                        return false;" value='PROCESAR'></a>
                            </li>
                        </security:authorize >
                        <security:authorize access="hasAuthority('PERFIL_CM_AC_CON')">
                            <li class="clIMn">
                                <a><input type='button' class='btnLink txtLabel' onclick="crearTabNuevo('accionConsultar', this.value);
                                        return false;" value='CONSULTAR'></a>
                            </li>
                        </security:authorize >
                    </ul>
                </li>
            </security:authorize>
            <security:authorize access="hasAuthority('PERFIL_CM_ADMREC')">
                <li class="clSMn">
                    <a>RECLAMOS, RECONSID., APELACIONES</a>
                    <ul>
                        <security:authorize access="hasAuthority('PERFIL_CM_CONSEGREC')">
                            <li class="clIMn">
                                <a><input type='button' class='btnLink txtLabel' onclick="crearTabNuevo('accionSeguimientoReclamos', this.value);
                                        return false;" value='SEGUIMIENTO DE RECLAMOS'></a>
                            </li>
                        </security:authorize>
                        <security:authorize access="hasAuthority('PERFIL_CM_ATEREC')">
                            <li class="clIMn">
                                <a><input type='button' class='btnLink txtLabel' onclick="crearTabNuevo('accionDerivarReclamos', this.value, AREA.MEDIDORES);
                                        return false;" value='DERIVAR RECLAMOS'></a>
                            </li>
                        </security:authorize>
                        <security:authorize access="hasAuthority('PERFIL_CM_CONSEGRECREC')">
                            <li class="clIMn">
                                <a><input type='button' class='btnLink txtLabel' onclick="crearTabNuevo('accionSeguimientoRecursoReconsideracion', this.value);
                                        return false;" value='SEGUIMIENTO DE RECONSIDERACION'></a>
                            </li>
                        </security:authorize>
                        <security:authorize access="hasAuthority('PERFIL_CM_ATERECREC')">
                            <li class="clIMn">
                                <a><input type='button' class='btnLink txtLabel' onclick="crearTabNuevo('accionDerivarRecursoReconsideracion', this.value, AREA.MEDIDORES);
                                        return false;" value='DERIVAR RECONSIDERACION'></a>
                            </li>
                        </security:authorize>
                        <security:authorize access="hasAuthority('PERFIL_CM_CONSEGAPE')">
                            <li class="clIMn">
                                <a><input type='button' class='btnLink txtLabel' onclick="crearTabNuevo('accionSeguimientoRecursoApelacionn', this.value);
                                        return false;" value='SEGUIMIENTO DE APELACION'></a>
                            </li>
                        </security:authorize>
                        <security:authorize access="hasAuthority('PERFIL_CM_ATERECAPE')">
                            <li class="clIMn">
                                <a><input type='button' class='btnLink txtLabel' onclick="crearTabNuevo('accionDerivarRecursoApelacion',this.value, AREA.MEDIDORES);return false;" value='DERIVAR APELACION'></a>
                            </li>
                        </security:authorize>
                        <security:authorize access="hasAuthority('PERFIL_CM_MONAVAREC')">
                            <li class="clIMn">
                                <a><input type='button' class='btnLink txtLabel' onclick="crearTabNuevo('accionMonitorearAvanceReclamos', this.value, AREA.MEDIDORES);
                                        return false;" value='MONITOREAR AVANCE DE RECLAMOS'></a>
                            </li>
                        </security:authorize>
                    </ul>
                </li>
            </security:authorize>
            <security:authorize access="hasAuthority('PERFIL_CM_ADMSOLATEPRO')">
                <li class="clSMn">
                    <a>PROBLEMAS</a>
                    <ul>
                        <security:authorize access="hasAuthority('PERFIL_CM_CONSEGPRO')">
                            <li class="clIMn">
                                <a><input type='button' class='btnLink txtLabel' onclick="crearTabNuevo('accionSeguimientoProblemas', this.value);
                                        return false;" value='SEGUIMIENTO DE PROBLEMAS'></a>
                            </li>
                        </security:authorize>
                        <security:authorize access="hasAuthority('PERFIL_CM_ATEPRO')">
                            <li class="clIMn">
                                <a><input type='button' class='btnLink txtLabel' onclick="crearTabNuevo('accionDerivarProblemas', this.value, AREA.MEDIDORES);
                                        return false;" value='DERIVAR PROBLEMAS'></a>
                            </li>
                        </security:authorize>
                    </ul>
                </li>
            </security:authorize>
            <security:authorize access="hasAuthority('PERFIL_CM_SOLICITUD')">
                <li class="clSMn">
                    <a>SOLICITUDES</a>
                    <ul>
                        <security:authorize access="hasAnyAuthority('PERFIL_CM_DERIVARSOL')">
                            <li class="clIMn">
                                <a><input type='button' class='btnLink txtLabel' onclick="crearTabNuevo('accionDerivarSolicitudes', this.value, AREA.MEDIDORES);
                                        return false;" value='DERIVAR SOLICITUDES'></a>
                            </li>
                        </security:authorize>
                        <security:authorize access="hasAnyAuthority('PERFIL_CM_CONSOL')">
                            <li class="clIMn">
                                <a><input type='button' class='btnLink txtLabel' onclick="crearTabNuevo('accionMonitorearAvanceSolicitudes', this.value, AREA.MEDIDORES);
                                        return false;" value='MONITOREAR AVANCE DE SOLICITUDES'/></a>
                            </li>
                        </security:authorize>
                    </ul>
                </li>
            </security:authorize>    
            <security:authorize access="hasAnyAuthority('PERFIL_CM_MANTAB')">
                <li class="clSMn">
                    <a>MANTENIMIENTO DE TABLAS</a>
                    <ul>
                        <security:authorize access="hasAuthority('PERFIL_CM_MANTABTIP')">
                            <li class="clIMn">
                                <a><input type='button' class='btnLink txtLabel' onclick="crearTabNuevo('accionMantenimientoTablas', this.value, AREA.MEDIDORES);
                                        return false;" value='MANT. DE TABLAS TIPO'></a>
                            </li>
                        </security:authorize>
                        <li class="clIMn">
                            <a><input type='button' class='btnLink txtLabel' onclick="crearTabNuevo('accionMantenimientoTablaMarca', this.value);
                                        return false;" value='MANT. DE TABLA MARCA'></a>
                        </li>
                        <li class="clIMn">
                            <a><input type='button' class='btnLink txtLabel' onclick="crearTabNuevo('accionMantenimientoTablaModelo', this.value);
                                        return false;" value='MANT. DE TABLA MODELO'></a>
                        </li>
                        <security:authorize access="hasAuthority('PERFIL_CM_MANTABPARA')"> 
                            <li class="clIMn">
                                <a><input type='button' class='btnLink txtLabel' onclick="crearTabNuevo('accionMantenimientoParametros', this.value, AREA.MEDIDORES);
                                        return false;" value='MANT. DE PAR&Aacute;METROS'></a>
                            </li>
                        </security:authorize>
                    </ul>
                </li>
            </security:authorize>
            <security:authorize access="hasAuthority('PERFIL_CM_GESTMEDIDOR')">
                <li class="clIMn">
                    <a><input type='button' class='btnTr2 fg-myMenu-indicator' onclick="crearTabNuevo('accionGestionMedidores', this.value);
                        return false;" value='GESTI&Oacute;N MEDIDORES'></a>
                </li>
            </security:authorize >
            <security:authorize access="hasAuthority('PERFIL_CM_GENPLAMAN')">
                <li class="clIMn">
                    <a><input type='button' class='btnTr2 fg-myMenu-indicator' onclick="crearTabNuevo('accionPlanesMantenimiento', this.value);
                                        return false;" value='PLANES DE MANTENIMIENTO'></a>
                </li>
            </security:authorize >
            <security:authorize access="hasAuthority('PERFIL_CM_REPCONMED')">
                <li class="clIMn">
                    <a><input type='button' class='btnTr2 fg-myMenu-indicator' onclick="crearTabNuevo('accionReportes', this.value);
                                        return false;" value='REPORTES MEDIDORES'></a>
                </li>
            </security:authorize >
            <li class="clIMn">
                <a><input type='button' class='btnTr2 fg-myMenu-indicator' onclick="crearTabNuevo('accionAyudaControlMedidores', this.value);
                                        return false;" value='AYUDA - CONTROL MEDIDORES'></a>
            </li>
            <security:authorize access="hasAuthority('PERFIL_MENSAJERO')">
                <li class="clIMn">
                    <a><input type='button' class='btnTr2 fg-myMenu-indicator' onclick="crearTabNuevo('accionEnviarMensajeUsuario', this.value);
                                        return false;" value='ENVIAR MENSAJE A USUARIO'></a>
                </li>
            </security:authorize >
        </ul>

    </li>
</security:authorize>