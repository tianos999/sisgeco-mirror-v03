<%-- 
    Document   : inicial_menu_MAC
    Created on : 25/06/2014, 04:58:57 PM
    Author     : USUARIO
--%>

<%@page contentType="text/html" pageEncoding="windows-1252"%>
<%@taglib prefix="security" uri="http://www.springframework.org/security/tags" %>
<!DOCTYPE html>
<security:authorize access="hasAuthority('PERFIL_CAS')">
    <li class="clMn">
        <a id="menuCAS">
            <img class="image_tab" src="resources/imagenes/services_16x16.png">CAS
        </a>
        <ul>
            <security:authorize access="hasAuthority('PERFIL_CAS_MUESTREO')">
                <li class="clSMn">
                    <a>MUESTREO</a>
                    <ul>
                        <security:authorize access="hasAuthority('PERFIL_CAS_GENMUESTREO')">
                            <li class="clIMn">
                                <a><input type='button' class='btnLink txtLabel' onclick="crearTabNuevo('accionGenerarMuestreoCAS', this.value);
                                    return false;" value='GENERAR MUESTREO'></a>
                            </li>
                        </security:authorize>
                        <security:authorize access="hasAuthority('PERFIL_CAS_CARGAVANCMUESTREO')">
                            <li class="clIMn">
                                <a><input type='button' class='btnLink txtLabel' onclick="crearTabNuevo('accionCargarAvanceMuestreoCAS', this.value);
                                    return false;" value='PROCESAR AVANCE MUESTREO'></a>
                            </li>
                        </security:authorize>
                    </ul>
                </li>
            </security:authorize>
            <security:authorize access="hasAuthority('PERFIL_CAS_RESULTADOS')">
                <li class="clSMn">
                    <a>RESULTADOS DE ACCIONES</a>
                    <ul>
                        <security:authorize access="hasAuthority('PERFIL_CAS_REGISRESULTADOS')">
                            <li class="clIMn">
                                <a><input type='button' class='btnLink txtLabel' onclick="crearTabNuevo('accionRegistrarResultadoCAS', this.value);
                                    return false;" value='REGISTRAR RESULTADO'></a>
                            </li>
                        </security:authorize>
                    </ul>
                </li>
            </security:authorize>
            <security:authorize access="hasAuthority('PERFIL_CAS_UPDOWNIMAGENIMPEDIMENTOS')">
                <li class="clSMn">
                    <a>ADJUNTAR IM&Aacute;GENES IMPEDIMENTOS</a>
                    <ul>
                        <security:authorize access="hasAuthority('PERFIL_CAS_UPLOADIMAGENIMPEDIMENTOS')">
                            <li class="clIMn">
                                <a><input type='button' class='btnLink txtLabel' onclick="crearTabNuevo('accionAdjuntarImagenImpedimentoCAS', this.value);
                                    return false;" value='ADJUNTAR IMAGEN'></a>
                            </li>
                        </security:authorize>
                    </ul>
                </li>
            </security:authorize>
            <security:authorize access="hasAuthority('PERFIL_CAS_ADMREC')">
                <li class="clSMn">
                    <a>RECLAMOS, RECONSID., APELACIONES</a>
                    <ul>
                        <security:authorize access="hasAuthority('PERFIL_CAS_CONSEGREC')">
                            <li class="clIMn">
                                <a><input type='button' class='btnLink txtLabel' onclick="crearTabNuevo('accionSeguimientoReclamos', this.value);
                                    return false;" value='SEGUIMIENTO DE RECLAMOS'></a>
                            </li>
                        </security:authorize>
                        <security:authorize access="hasAuthority('PERFIL_CAS_ATEREC')">
                            <li class="clIMn">
                                <a><input type='button' class='btnLink txtLabel' onclick="crearTabNuevo('accionDerivarReclamos', this.value, AREA.CAS);
                                    return false;" value='DERIVAR RECLAMOS'></a>
                            </li>
                        </security:authorize>
                        <security:authorize access="hasAuthority('PERFIL_CAS_CONSEGRECREC')">
                            <li class="clIMn">
                                <a><input type='button' class='btnLink txtLabel' onclick="crearTabNuevo('accionSeguimientoRecursoReconsideracion', this.value);
                                    return false;" value='SEGUIMIENTO DE RECONSIDERACION'></a>
                            </li>
                        </security:authorize>
                        <security:authorize access="hasAuthority('PERFIL_CAS_ATERECREC')">
                            <li class="clIMn">
                                <a><input type='button' class='btnLink txtLabel' onclick="crearTabNuevo('accionDerivarRecursoReconsideracion', this.value, AREA.CAS);
                                    return false;" value='DERIVAR RECONSIDERACION'></a>
                            </li>
                        </security:authorize>
                        <security:authorize access="hasAuthority('PERFIL_CAS_CONSEGAPE')">
                            <li class="clIMn">
                                <a><input type='button' class='btnLink txtLabel' onclick="crearTabNuevo('accionSeguimientoRecursoApelacion', this.value);
                                    return false;" value='SEGUIMIENTO DE APELACION'></a>
                            </li>
                        </security:authorize>
                        <security:authorize access="hasAuthority('PERFIL_CAS_ATERECAPE')">
                            <li>
                                <a><input type='button' class='btnLink txtLabel' onclick="crearTabNuevo('accionDerivarRecursoApelacion',this.value, AREA.CAS);return false;" value='DERIVAR APELACION'></a>
                            </li>
                        </security:authorize>    
                        <security:authorize access="hasAuthority('PERFIL_CAS_MONAVAREC')">
                            <li class="clIMn">
                                <a><input type='button' class='btnLink txtLabel' onclick="crearTabNuevo('accionMonitorearAvanceReclamos', this.value, AREA.CAS);
                                    return false;" value='MONITOREAR AVANCE DE RECLAMOS'></a>
                            </li>
                        </security:authorize>
                    </ul>
                </li>
            </security:authorize>
            <security:authorize access="hasAuthority('PERFIL_CAS_ADMSOLATEPRO')">
                <li class="clSMn">
                    <a>PROBLEMAS</a>
                    <ul>
                        <security:authorize access="hasAuthority('PERFIL_CAS_CONSEGPRO')">
                            <li class="clIMn">
                                <a><input type='button' class='btnLink txtLabel' onclick="crearTabNuevo('accionSeguimientoProblemas', this.value);
                                    return false;" value='SEGUIMIENTO DE PROBLEMAS'></a>
                            </li>
                        </security:authorize>
                        <security:authorize access="hasAuthority('PERFIL_CAS_ATEPRO')">
                            <li class="clIMn">
                                <a><input type='button' class='btnLink txtLabel' onclick="crearTabNuevo('accionDerivarProblemas', this.value, AREA.CAS);
                                    return false;" value='DERIVAR PROBLEMAS'></a>
                            </li>
                        </security:authorize>
                    </ul>
                </li>
            </security:authorize>
            <security:authorize access="hasAuthority('PERFIL_CAS_ADMSOL')">
                <li class="clSMn">
                    <a>SOLICITUDES</a>
                    <ul>
                        <security:authorize access="hasAuthority('PERFIL_CAS_SOLPEN')">
                            <li class="clIMn">
                                <a><input type='button' class='btnLink txtLabel' onclick="crearTabNuevo('accionMonitorearAvanceSolicitudes', this.value, AREA.CAS);
                                                                        return false;" value='MONITOREAR AVANCE DE SOLICITUDES'></a>
                            </li>
                        </security:authorize>
                        <security:authorize access="hasAuthority('PERFIL_CAS_ATESOL')">
                            <li class="clIMn">
                                <a><input type='button' class='btnLink txtLabel' onclick="crearTabNuevo('accionDerivarSolicitudes', this.value, AREA.CAS);
                                                                        return false;" value='DERIVAR SOLICITUDES'></a>
                            </li>
                        </security:authorize>
                    </ul>
                </li>
            </security:authorize>
            <security:authorize access="hasAuthority('PERFIL_CAS_MANTAB')">
                <li class="clSMn">
                    <a>MANTENIMIENTO DE TABLAS</a>
                    <ul>
                        <security:authorize access="hasAuthority('PERFIL_CAS_MANTABTIP')">
                            <li class="clIMn">
                                <a><input type='button' class='btnLink txtLabel' onclick="crearTabNuevo('accionMantenimientoTablas', this.value, AREA.CAS);
                                    return false;" value='MANT. DE TABLAS TIPO'></a>
                            </li>
                        </security:authorize>
                        <security:authorize access="hasAuthority('PERFIL_COB_MANTABTIPOACCION')">
                            <li class="clIMn">
                                <a><input type='button' class='btnLink txtLabel' onclick="crearTabNuevo('accionMantenimientoTipoAccion', this.value, AREA.CAS);
                                    return false;" value='MANT. DE TIPOS DE ACCI&Oacute;N'></a>
                            </li>
                        </security:authorize>
                    </ul>
                </li>
            </security:authorize>
            <security:authorize access="hasAuthority('PERFIL_CAS_OCUACC')">
                <li class="clSMn">
                    <a>OCURRENCIAS / ACCIONES</a>
                    <ul>
                        <security:authorize access="hasAuthority('PERFIL_CAS_REGOCURRENCIA')">
                            <li class="clIMn">
                                <a><input type='button' class='btnLink txtLabel' onclick="crearTabNuevo('accionRegistrarOcurrencia', this.value);
                                    return false;" value='REGISTRAR OCURRENCIA'></a>
                            </li>
                        </security:authorize>
                        <security:authorize access="hasAuthority('PERFIL_CAS_ANUACCION')">
                            <li class="clIMn">
                                <a><input type='button' class='btnLink txtLabel' onclick="crearTabNuevo('accionAnularAcciones', this.value);
                                    return false;" value='ANULAR ACCIONES'></a>
                            </li>
                        </security:authorize>
                    </ul>
                </li>
            </security:authorize>
            <security:authorize access="hasAuthority('PERFIL_CAS_CARTRA')">
                <li class="clSMn">
                    <a>CARGA DE TRABAJO DE ACCIONES</a>
                    <ul>
                        <security:authorize access="hasAuthority('PERFIL_CAS_GENARCHCARGATRABAJO')">
                            <li class="clIMn">
                                <a><input type='button' class='btnLink txtLabel' onclick="crearTabNuevo('accionGenerarArchivoCargaTrabajo', this.value);
                                    return false;" value='GENERAR ARCHIVO CARGA TRABAJO DE ACCIONES'></a>
                            </li>
                        </security:authorize>
                        <security:authorize access="hasAuthority('PERFIL_CAS_CONSULTARCARGATRABAJO')">
                            <li class="clIMn">
                                <a><input type='button' class='btnLink txtLabel' onclick="crearTabNuevo('accionConsultarCargaTrabajo', this.value);
                                    return false;" value='CONSULTAR CARGA TRABAJO DE ACCIONES'></a>
                            </li>
                        </security:authorize>
                        <security:authorize access="hasAuthority('PERFIL_CAS_SEGCARTRA')">
                            <li class="clIMn">
                                <a><input type='button' class='btnLink txtLabel' onclick="crearTabNuevo('accionSeguimientoCargaTrabajo', this.value);
                                    return false;" value='SEGUIMIENTO CARGA TRABAJO DE ACCIONES'></a>
                            </li>
                        </security:authorize>
                    </ul>
                </li>
            </security:authorize>
            <security:authorize access="hasAuthority('PERFIL_CAS_IMPEDIMENTOS')">
                <li class="clSMn">
                    <a>IMPEDIMENTOS</a>
                    <ul>
                        <security:authorize access="hasAuthority('PERFIL_CAS_LEVANT_IMPED_PERMANENTES')">
                            <li class="clIMn">
                                <a><input type='button' class='btnLink txtLabel' onclick="crearTabNuevo('accionLevantamientoImpedimentosPermanentes', this.value);
                                    return false;" value='LEVANTAMIENTO DE IMPEDIMENTOS PERMANENTES'></a>
                            </li>
                        </security:authorize>
                        <security:authorize access="hasAuthority('PERFIL_CAS_LEVANT_IMPED_PERMANENTES_MASIVO')">
                            <li class="clIMn">
                                <a><input type='button' class='btnLink txtLabel' onclick="crearTabNuevo('accionLevantamientoImpedimentosPermanentesMasivo', this.value);
                                    return false;" value='LEVANTAMIENTO DE IMPEDIMENTOS PERMANENTES MASIVO'></a>
                            </li>
                        </security:authorize>
                    </ul>
                </li>
            </security:authorize>
            <security:authorize access="hasAuthority('PERFIL_CAS_INCIDENCIAS_OPERACIONALES')">
                <li class="clSMn">
                    <a>INCIDENCIAS</a>
                    <ul>
                        <security:authorize access="hasAuthority('PERFIL_CAS_REGINCIDENCIAS_OPE')">
                            <li class="clIMn">
                                <a><input type='button' class='btnLink txtLabel' onclick="crearTabNuevo('accionRegistrarIncidenciasOpe', this.value);
                                    return false;" value='REGISTRAR INCIDENCIAS OPERACIONALES'></a>
                            </li>
                        </security:authorize>
                    </ul>
                </li>
            </security:authorize>   
            <security:authorize access="hasAnyAuthority('PERFIL_CAS_PROCORSEG')">
                <li class="clIMn">
                    <a><input type='button' class='btnTr2 fg-myMenu-indicator' onclick="crearTabNuevo('accionSeguimientoProgramaCortes', this.value, AREA.COBRANZA);
                                    return false;" value='SEGUIMIENTO PROGRAMA CORTES'></a>
                </li>
            </security:authorize>                
            <security:authorize access="hasAuthority('PERFIL_CAS_REP')">
                <li class="clIMn">
                    <a><input type='button' class='btnTr2 fg-myMenu-indicator' onclick="crearTabNuevo('accionReportesCas', this.value);
                                    return false;" value='REPORTES CAS'></a>
                </li>
            </security:authorize>
            <security:authorize access="hasAuthority('PERFIL_MENSAJERO')">
                <li class="clIMn">
                    <a><input type='button' class='btnTr2 fg-myMenu-indicator' onclick="crearTabNuevo('accionEnviarMensajeUsuario', this.value);
                                    return false;" value='ENVIAR MENSAJE A USUARIO'></a>
                </li>
            </security:authorize >
            <li class="clIMn">
                <a><input type='button' class='btnTr2 fg-myMenu-indicator' onclick="crearTabNuevo('accionAyudaCAS', this.value);
                                    return false;" value='AYUDA - CAS'></a>
                <ul>
                    <li class="clIMn">
                        <a><input type='button' class='btnLink txtLabel' onclick="crearTabNuevo('accionConsultarCodResultados', this.value);
                                    return false;" value='C&Oacute;DIGOS DE RESULTADO'></a>
                    </li>
                </ul>
            </li>
        </ul>
    </li>
</security:authorize>