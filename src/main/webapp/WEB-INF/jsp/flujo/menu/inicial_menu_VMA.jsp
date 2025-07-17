<%-- 
    Document   : inicial_menu_VMA
    Created on : 05/10/2018, 11:49:15 AM
    Author     : jacostap
--%>

<%@page contentType="text/html" pageEncoding="windows-1252"%>
<%@taglib prefix="security" uri="http://www.springframework.org/security/tags" %>
<!DOCTYPE html>

<security:authorize access="hasAuthority('PERFIL_VMA')">
    <li class="clMn">
        <a id="menuVMA">
            <img class="image_tab" src="resources/imagenes/vma_100x100.png">GESTION VMA
        </a>
        <ul>
            <security:authorize access="hasAuthority('PERFIL_VMA_IDENTIFICACION_REGISTRO')">
                <li class="clIMn">
                    <a>IDENTIFICACI&OacuteN Y REGISTRO</a>
                    <ul>
                        <security:authorize access="hasAuthority('PERFIL_VMA_SELECCION_POTENCIALES_UND')">
                            <li class="clIMn">
                                <a><input type='button' class='btnTr2 fg-myMenu-indicator' onclick="crearTabNuevo('accionSeleccionPotencialesUND', this.value);
                                        return false;" value='SELECCIÓN POTENCIALES UND'></a>
                            </li>
                        </security:authorize>
                        <security:authorize access="hasAuthority('PERFIL_VMA_NOTIFICACION_POTENCIALES_UND')">
                            <li class="clIMn">
                                <a><input type='button' class='btnTr2 fg-myMenu-indicator' onclick="crearTabNuevo('accionNotificarPotencialesUND', this.value);
                                        return false;" value='NOTIFICACIÓN POTENCIALES UND'></a>
                            </li>
                        </security:authorize> 
                        <security:authorize access="hasAuthority('PERFIL_VMA_REGISTRAR_INSPECCION_UND')">
                            <li class="clIMn">
                                <a><input type='button' class='btnTr2 fg-myMenu-indicator' onclick="crearTabNuevo('accionRegistrarInspeccionUND', this.value);
                                        return false;" value='INSPECCIÓN UND'></a>
                            </li>
                        </security:authorize> 
                        <security:authorize access="hasAuthority('PERFIL_VMA_REGISTRAR_USUARIOS_UND')">
                            <li class="clIMn">
                                <a><input type='button' class='btnTr2 fg-myMenu-indicator' onclick="crearTabNuevo('accionRegistrarUsuariosUND', this.value);
                                        return false;" value='REGISTRO UND'></a>
                            </li>
                        </security:authorize>      

                    </ul>
                </li>
            </security:authorize>     
            <security:authorize access="hasAuthority('PERFIL_VMA_TOMA_MUESTRA_UND')">
                <li class="clIMn">
                    <a>TOMA DE MUESTRA UND</a>
                    <ul>
                        <security:authorize access="hasAuthority('PERFIL_VMA_REGISTROS_RESULTADOS_UND')">
                            <li class="clIMn">
                                <a><input type='button' class='btnTr2 fg-myMenu-indicator' onclick="crearTabNuevo('accionRegistroResultadoUND', this.value);
                                        return false;" value='REGISTRO RESULTADOS'></a>
                            </li>
                        </security:authorize>
                        <security:authorize access="hasAuthority('PERFIL_VMA_HISTORIAL_RESULTADOS_UND')">
                            <li class="clIMn">
                                <a><input type='button' class='btnTr2 fg-myMenu-indicator' onclick="crearTabNuevo('accionHistorialResultadosUND', this.value);
                                        return false;" value='HISTORICO RESULTADOS'></a>
                            </li>
                        </security:authorize>
                    </ul>
                </li>
            </security:authorize>    
            <security:authorize access="hasAuthority('PERFIL_VMA_HISTORICO_UND')">
                <li class="clIMn">
                    <a>HISTORICOS VMA</a>
                    <ul>
                        <security:authorize access="hasAuthority('PERFIL_VMA_HISTORICO_INSPECCIONES_UND')">
                            <li class="clIMn">
                                <a><input type='button' class='btnTr2 fg-myMenu-indicator' onclick="crearTabNuevo('accionHistoricoInspeccionesUND', this.value);
                                        return false;" value='HISTORICO INSPECCIONES UND'></a>
                            </li>
                        </security:authorize>
                    </ul>
                </li>
            </security:authorize>
            <security:authorize access="hasAuthority('PERFIL_VMA_GESTION_CORTE_REAPERTURA_UND')">
                <li class="clIMn">
                    <a>GESTI&OacuteN DE CORTE Y REAPERTURA DE SERVICIOS UND</a>
                    <ul>
                        <security:authorize access="hasAuthority('PERFIL_VMA_ASIGNACION_DE_PLAZOS_UND')">
                            <li class="clIMn">
                                <a><input type='button' class='btnTr2 fg-myMenu-indicator' onclick="crearTabNuevo('accionAsignacionPlazosUND', this.value);
                                        return false;" value='ASIGNACION DE PLAZOS UND'></a>
                            </li>
                        </security:authorize>
                        <security:authorize access="hasAuthority('PERFIL_VMA_AMPLIACION_DE_PLAZO_UND')">
                            <li class="clIMn">
                                <a><input type='button' class='btnTr2 fg-myMenu-indicator' onclick="crearTabNuevo('accionAmpliacionPlazosUND', this.value);
                                        return false;" value='AMPLIACION DE PLAZOS UND'></a>
                            </li>
                        </security:authorize>
                        <security:authorize access="hasAuthority('PERFIL_VMA_CORTE_REAPERTURA_UND')">
                            <li class="clIMn">
                                <a><input type='button' class='btnTr2 fg-myMenu-indicator' onclick="crearTabNuevo('accionCorteReaperturaUND', this.value);
                                        return false;" value='CORTE - REAPERTURA UND'></a>
                            </li>
                        </security:authorize>    
                    </ul>
                </li>
            </security:authorize> 
            <security:authorize access="hasAuthority('PERFIL_VMA_INSPECCIONES')">
                <li class="clIMn">
                    <a>INSPECCI&OacuteN DE DESAG&Uuml;E INDUSTRIAL</a>
                    <ul>
                        <security:authorize access="hasAuthority('PERFIL_VMA_EMINSVMA')">
                            <li class="clIMn">
                                <a><input type='button' class='btnTr2 fg-myMenu-indicator' onclick="crearTabNuevo('accionEmitirInspeccionVMA', this.value);
                                        return false;" value='EMITIR INSPECCI&Oacute;N VMA'></a>
                            </li>
                        </security:authorize>
                        <security:authorize access="hasAuthority('PERFIL_VMA_REGVMADESIND')">
                            <li class="clIMn">
                                <a><input type='button' class='btnTr2 fg-myMenu-indicator' onclick="crearTabNuevo('accionAdministrarDesaIndusSuministro', this.value);
                                        return false;" value='REGISTRAR VMA DE DESAG&Uuml;E INDUSTRIAL'></a>
                            </li>
                        </security:authorize>
                        <security:authorize access="hasAuthority('PERFIL_VMA_INHABINSPVMASUMI')">
                            <li class="clIMn">
                                <a><input type='button' class='btnTr2 fg-myMenu-indicator' onclick="crearTabNuevo('accionInhabilitacionSuministroVma', this.value);
                                        return false;" value='INHABILITAR INSPECCIÓN VMA A SUMINISTRO'></a>
                            </li>
                        </security:authorize>
                    </ul>
                </li>
            </security:authorize>
            <security:authorize access="hasAuthority('PERFIL_VMA_RECUPEROS')">
                <li class="clIMn">
                    <a>RECUPEROS DE DESAG&Uuml;E INDUSTRIAL</a>
                    <ul>
                        <security:authorize access="hasAuthority('PERFIL_VMA_RECDESINDNOFAC')">
                            <li class="clIMn">
                                <a><input type='button' class='btnTr2 fg-myMenu-indicator' onclick="crearTabNuevo('accionRecuperoDesIndNoFacturado', this.value);
                                        return false;" value='RECUPERO DESAG&Uuml;E INDUSTRIAL NO FACTURADO'></a>
                            </li>
                        </security:authorize>
                    </ul>
                </li>
            </security:authorize>
            <security:authorize access="hasAuthority('PERFIL_VMA_ADMSOL')">
                <li class="clSMn">
                    <a>SOLICITUDES</a>
                    <ul>
                        <security:authorize access="hasAuthority('PERFIL_VMA_SOLPEN')">
                            <li class="clIMn">
                                <a><input type='button' class='btnLink txtLabel' onclick="crearTabNuevo('accionMonitorearAvanceSolicitudes', this.value, AREA.VMA);
                                        return false;" value='MONITOREAR AVANCE DE SOLICITUDES'></a>
                            </li>
                        </security:authorize>
                        <security:authorize access="hasAuthority('PERFIL_VMA_ATESOL')">
                            <li class="clIMn">
                                <a><input type='button' class='btnLink txtLabel' onclick="crearTabNuevo('accionDerivarSolicitudes', this.value, AREA.VMA);
                                        return false;" value='DERIVAR SOLICITUDES'></a>
                            </li>
                        </security:authorize>
                    </ul>
                </li>
            </security:authorize>
            <security:authorize access="hasAuthority('PERFIL_VMA_ADMSOLATEPRO')">
                <li class="clSMn">
                    <a>PROBLEMAS</a>
                    <ul>
                        <security:authorize access="hasAuthority('PERFIL_VMA_CONSEGPRO')">
                            <li class="clIMn">
                                <a><input type='button' class='btnLink txtLabel' onclick="crearTabNuevo('accionSeguimientoProblemas', this.value);
                                        return false;" value='SEGUIMIENTO DE PROBLEMAS'></a>
                            </li>
                        </security:authorize>
                        <security:authorize access="hasAuthority('PERFIL_VMA_ATEPRO')">
                            <li class="clIMn">
                                <a><input type='button' class='btnLink txtLabel' onclick="crearTabNuevo('accionDerivarProblemas', this.value, AREA.VMA);
                                        return false;" value='DERIVAR PROBLEMAS'></a>
                            </li>
                        </security:authorize>
                    </ul>
                </li>
            </security:authorize>
            <security:authorize access="hasAuthority('PERFIL_VMA_ADMREC')">
                <li class="clSMn">
                    <a>RECLAMOS, RECONSID., APELACIONES</a>
                    <ul>
                        <security:authorize access="hasAuthority('PERFIL_VMA_CONSEGREC')">
                            <li class="clIMn">
                                <a><input type='button' class='btnLink txtLabel' onclick="crearTabNuevo('accionSeguimientoReclamos', this.value);
                                        return false;" value='SEGUIMIENTO DE RECLAMOS'></a>
                            </li>
                        </security:authorize>
                        <security:authorize access="hasAuthority('PERFIL_VMA_ATEREC')">
                            <li class="clIMn">
                                <a><input type='button' class='btnLink txtLabel' onclick="crearTabNuevo('accionDerivarReclamos', this.value, AREA.VMA);
                                        return false;" value='DERIVAR RECLAMOS'></a>
                            </li>
                        </security:authorize>
                        <security:authorize access="hasAuthority('PERFIL_VMA_CONSEGRECREC')">
                            <li class="clIMn">
                                <a><input type='button' class='btnLink txtLabel' onclick="crearTabNuevo('accionSeguimientoRecursoReconsideracion', this.value);
                                        return false;" value='SEGUIMIENTO DE RECONSIDERACION'></a>
                            </li>
                        </security:authorize>
                        <security:authorize access="hasAuthority('PERFIL_VMA_ATERECREC')">
                            <li class="clIMn">
                                <a><input type='button' class='btnLink txtLabel' onclick="crearTabNuevo('accionDerivarRecursoReconsideracion', this.value, AREA.VMA);
                                        return false;" value='DERIVAR RECONSIDERACION'></a>
                            </li>
                        </security:authorize>
                        <security:authorize access="hasAuthority('PERFIL_VMA_CONSEGAPE')">
                            <li class="clIMn">
                                <a><input type='button' class='btnLink txtLabel' onclick="crearTabNuevo('accionSeguimientoRecursoApelacion', this.value);
                                        return false;" value='SEGUIMIENTO DE APELACION'></a>
                            </li>
                        </security:authorize>
                        <security:authorize access="hasAuthority('PERFIL_VMA_ATERECAPE')">
                            <li>
                                <a><input type='button' class='btnLink txtLabel' onclick="crearTabNuevo('accionDerivarRecursoApelacion', this.value, AREA.VMA);
                                        return false;" value='DERIVAR APELACION'></a>
                            </li>
                        </security:authorize>
                        <security:authorize access="hasAuthority('PERFIL_VMA_MONAVAREC')">
                            <li class="clIMn">
                                <a><input type='button' class='btnLink txtLabel' onclick="crearTabNuevo('accionMonitorearAvanceReclamos', this.value, AREA.VMA);
                                        return false;" value='MONITOREAR AVANCE DE RECLAMOS'></a>
                            </li>
                        </security:authorize>
                    </ul>
                </li>
            </security:authorize>
            <security:authorize access="hasAuthority('PERFIL_VMA_REPORTES')">
                <li class="clIMn">
                    <a><input type='button' class='btnTr2 fg-myMenu-indicator' onclick="crearTabNuevo('accionReportesVMA', this.value);
                            return false;" value='REPORTES VMA'></a>
                </li>
            </security:authorize> 
            <security:authorize access="hasAuthority('PERFIL_VMA_DUP')">
                <li class="clIMn">
                    <a><input type='button' class='btnTr2 fg-myMenu-indicator' onclick="crearTabNuevo('accionDuplicadosVMA', this.value);
                            return false;" value='DUPLICADOS VMA'></a>
                </li>
            </security:authorize> 
            <security:authorize access="hasAuthority('PERFIL_VMA_CARTAS')">
                <li class="clIMn">
                    <a><input type='button' class='btnTr2 fg-myMenu-indicator' onclick="crearTabNuevo('accionCartasVMA', this.value);
                            return false;" value='CARTAS VMA'></a>
                </li>
            </security:authorize>     
        </ul>
    </li>
</security:authorize>
