<%-- 
    Document   : inicial_menu_MAC
    Created on : 25/06/2014, 04:58:57 PM
    Author     : USUARIO
--%>

<%@page contentType="text/html" pageEncoding="windows-1252"%>
<%@taglib prefix="security" uri="http://www.springframework.org/security/tags" %>
<!DOCTYPE html>
<security:authorize access="hasRole('PERFIL_MAC')">
    <li class="clMn">
        <a id="menuMAC">
            <img class="image_tab" src="imagenes/atencion_cliente_16x16.png">MAC
        </a>
        <ul>
            <security:authorize access="hasRole('PERFIL_MAC_INGSOL')">
                <li class="clSMn">
                    <a>SOLICITUDES DE SERVICIO</a>
                    <ul>
                        <security:authorize access="hasRole('PERFIL_MAC_INGSOLSERVFACT')">
                            <li class="clIMn">
                                <a><input type='button' id='INI_btn_IngSolSer' class='btnLink txtLabel' onclick="crearTabNuevo('accionIngresarSolicitudFact', this.value);
                                        return false;" value='SOLICITUD DE SERVICIO DE FACTIBILIDAD'></a>
                            </li>
                        </security:authorize>
                        <%--<security:authorize access="hasRole('PERFIL_MAC_INGSOLACCSER')">
                                                                                        <li class="clIMn">
                                                                                            <a><input type='button' id='INI_btn_IngSolSer' class='btnLink txtLabel' onclick="crearTabNuevo('accionIngresarSolicitudServicios',this.value);return false;" value='SOLICITUD DE SERVICIO COLATERAL'></a>
                                                                                        </li>
                        </security:authorize>--%>
                        <security:authorize access="hasRole('PERFIL_MAC_INGSOLSERVCOLA')">
                            <li class="clIMn">
                                <a><input type='button' class='btnLink txtLabel' onclick="crearTabNuevo('accionIngresarSolicitudColateral', this.value);
                                        return false;" value='SOLICITUD DE SERVICIO COLATERAL'></a>
                            </li>
                        </security:authorize>
                        <security:authorize access="hasRole('PERFIL_MAC_INGSOLSINCOSTO')">
                            <li class="clIMn">
                                <a><input type='button' class='btnLink txtLabel' onclick="crearTabNuevo('accionIngresarSolicitudSinCosto', this.value);
                                        return false;" value='SOLICITUD DE SERVICIO SIN COSTO'></a>
                            </li>
                        </security:authorize>
                        <security:authorize access="hasRole('PERFIL_MAC_INGSOLCONCOSTO')">
                            <li class="clIMn">
                                <a><input type='button' class='btnLink txtLabel' onclick="crearTabNuevo('accionIngresarSolicitudConCosto', this.value);
                                        return false;" value='SOLICITUD DE SERVICIO CON COSTO'></a>
                            </li>
                        </security:authorize>    
                        <security:authorize access="hasRole('PERFIL_MAC_INGSOLCAMTIT')">
                            <li class="clIMn">
                                <a><input type='button' class='btnLink txtLabel' onclick="crearTabNuevo('accionIngresarSolicitudCambioTitular', this.value);
                                        return false;" value='SOLICITUD DE CAMBIO DE NOMBRE Y RAZ&Oacute;N SOCIAL'></a>
                            </li>
                        </security:authorize>
                        <security:authorize access="hasRole('PERFIL_MAC_SOLREC')">
                            <li class="clIMn">
                                <a><input type='button' class='btnLink txtLabel' onclick="crearTabNuevo('accionSolicitudReclamo', this.value, AREA.MAC); return false;" value='SOLICITUD DE RECLAMO'></a>
                            </li>
                        </security:authorize>                                
                        <security:authorize access="hasRole('PERFIL_MAC_SOLIMP')">
                            <li class="clIMn">
                                <a><input type='button' class='btnLink txtLabel' onclick="crearTabNuevo('accionSolicitudImpugnacion', this.value, AREA.MAC); return false;" value='SOLICITUD DE IMPUGNACION'></a>
                            </li>
                        </security:authorize>                                
                        <security:authorize access="hasAnyRole('PERFIL_MAC_SOLDOCADJ','PERFIL_MAC_SOLMODDOCAJU')">
                            <li class="clIMn">
                                <a><input type='button' class='btnLink txtLabel' onclick="crearTabNuevo('accionDocumentosAdjuntosSolicitud', this.value, AREA.MAC);return false;" value='DOCUMENTOS ADJUNTOS'></a>
                            </li>
                        </security:authorize>
                        <security:authorize access="hasRole('PERFIL_MAC_CONSOLSER')">
                            <li class="clIMn">
                                <a><input type='button' class='btnLink txtLabel' onclick="crearTabNuevo('accionConfirmacionSolicitudServicio', this.value);return false;" value='CONFIRMACI&Oacute;N SOLICITUD SERVICIO'></a>
                            </li>
                        </security:authorize>                                            
                    </ul>
                </li>
            </security:authorize>
            <security:authorize access="hasRole('PERFIL_MAC_GENOFIRES')">
                <li class="clSMn">
                    <a>OFICIO DE RESPUESTA</a>
                    <ul>
                        <security:authorize access="hasRole('PERFIL_MAC_GENOFIFAC')">
                            <li class="clIMn">
                                <a><input type='button' class='btnLink txtLabel' onclick="crearTabNuevo('accionGenerarOficioRespuestaFactibilidad', this.value);
                                        return false;" value='OFICIO RESPUESTA DE FACTIBILIDAD'></a>
                            </li>
                        </security:authorize>
                        <security:authorize access="hasRole('PERFIL_MAC_GENOFIRESCAMTIT')">
                            <li class="clIMn">
                                <a><input type='button' class='btnLink txtLabel' onclick="crearTabNuevo('accionGenerarOficioRespuestaCambioTitular', this.value);
                                        return false;" value='OFICIO RESPUESTA CAMBIO DE TITULAR'></a>
                            </li>
                        </security:authorize>
                        <security:authorize access="hasRole('PERFIL_MAC_REGRESROTPAV')">
                            <li class="clIMn">
                                <a><input type='button' class='btnLink txtLabel' onclick="crearTabNuevo('accionRegistrarRespuestaRoturaPavimento', this.value);
                                        return false;" value='REGISTRAR RESPUESTA ROTURA PAVIMENTO'></a>
                            </li>
                        </security:authorize>
                        <security:authorize access="hasRole('PERFIL_MAC_AUTORIZAR_ANULACION_OFICIORPTA')">
                            <li class="clIMn">
                                <a><input type='button' class='btnLink txtLabel' onclick="crearTabNuevo('accionAutorizarAnulacionOficioRpta', this.value);
                                        return false;" value='AUTORIZAR ANULACI&Oacute;N DE OFICIO DE RESPUESTA'></a>
                            </li>
                        </security:authorize>
                        <security:authorize access="hasRole('PERFIL_MAC_ANULAR_OFICIORPTA')">
                            <li class="clIMn">
                                <a><input type='button' class='btnLink txtLabel' onclick="crearTabNuevo('accionAnularOficioRpta', this.value);
                                        return false;" value='ANULAR OFICIO DE RESPUESTA'></a>
                            </li>
                        </security:authorize>
                        <security:authorize access="hasAnyRole('PERFIL_MAC_SIMULADOR_PRESUPUESTO_CONEXION')">
                            <li class="clIMn">
                                <a><input type='button' class='btnLink txtLabel' onclick="crearTabNuevo('accionSimuladorPresupuestoConexion', this.value);
                                        return false;" value='SIMULADOR PRESUPUESTO CONEXION'></a>
                            </li>
                        </security:authorize>
                        <security:authorize access="hasAnyRole('PERFIL_MAC_SIMULADORPRESUPUESTO_FACT')">
                            <!--                            <li class="clIMn">
                                                            <a><input type='button' class='btnLink txtLabel' onclick="crearTabNuevo('accionSimularPresupuestoFactibilidad', this.value);
                                                                return false;" value='SIMULADOR PRESUPUESTO FACTIBILIDAD'></a>
                                                        </li>-->
                        </security:authorize>
                    </ul>
                </li>
            </security:authorize> 
            <security:authorize access="hasRole('PERFIL_MAC_ADMSOL')">
                <li class="clSMn">
                    <a>SOLICITUDES</a>
                    <ul>
                        <%--<security:authorize access="hasRole('PERFIL_MAC_SOLPEN')">
                            <li class="clIMn">
                                      <a><input type='button' class='btnLink txtLabel' onclick="crearTabNuevo('accionSolicitudesPendientes', this.value);
                                          return false;" value='SOLICITUDES PENDIENTES MAC'></a>
                            </li>
                        </security:authorize>--%>
                        <security:authorize access="hasRole('PERFIL_MAC_SOLPEN')">
                            <li class="clIMn">
                                <a><input type='button' class='btnLink txtLabel' onclick="crearTabNuevo('accionMonitorearAvanceSolicitudes', this.value, AREA.MAC);
                                        return false;" value='MONITOREAR AVANCE DE SOLICITUDES'></a>
                            </li>
                        </security:authorize>
                        <security:authorize access="hasRole('PERFIL_MAC_ATESOL')">
                            <li class="clIMn">
                                <a><input type='button' class='btnLink txtLabel' onclick="crearTabNuevo('accionDerivarSolicitudes', this.value, AREA.MAC);
                                        return false;" value='DERIVAR SOLICITUDES'></a>
                            </li>
                        </security:authorize>
                        <security:authorize access="hasRole('PERFIL_MAC_DERSOLDESCUAARE')">
                            <li class="clIMn">
                                <a><input type='button' class='btnLink txtLabel' onclick="crearTabNuevo('accionDerivarSolicitudesDesdeCualquierArea', this.value, -1);
                                        return false;" value='DERIVAR SOLICITUD DESDE CUALQUIER AREA'></a>
                            </li>
                        </security:authorize>
                        <security:authorize access="hasRole('PERFIL_MAC_ANUSOLSER')">
                            <li class="clIMn">
                                <a><input type='button' class='btnLink txtLabel' onclick="crearTabNuevo('accionAnularSolicitudServicios', this.value, AREA.MAC);
                                        return false;" value='ANULAR SOLICITUD DE SERVICIOS'></a>
                            </li>
                        </security:authorize>

                    </ul>
                </li>
            </security:authorize>            
            <security:authorize access="hasRole('PERFIL_MAC_ADMREC')">
                <li class="clSMn">
                    <a>RECLAMOS</a>
                    <ul>
                        <security:authorize access="hasRole('PERFIL_MAC_REGRECLAMO')">
                            <li class="clIMn">
                                <a><input type='button' class='btnLink txtLabel' onclick="crearTabNuevo('accionRegistrarReclamo', this.value);
                                        return false;" value='REGISTRAR RECLAMO'></a>
                            </li>
                        </security:authorize>
                        <security:authorize access="hasRole('PERFIL_MAC_REGRECDESDEPRO')">
                            <li class="clIMn">
                                <a><input type='button' class='btnLink txtLabel' onclick="crearTabNuevo('accionRegistrarReclamoDesdeProblema', this.value, AREA.MAC);
                                        return false;" value='REGISTRAR RECLAMO DESDE PROBLEMA'></a>
                            </li>                                                
                        </security:authorize>
                        <security:authorize access="hasRole('PERFIL_MAC_CONSEGREC')">
                            <li class="clIMn">
                                <a><input type='button' class='btnLink txtLabel' onclick="crearTabNuevo('accionSeguimientoReclamos', this.value);
                                        return false;" value='SEGUIMIENTO DE RECLAMOS'></a>
                            </li>
                        </security:authorize>
                        <security:authorize access="hasRole('PERFIL_MAC_ATEREC')">
                            <li class="clIMn">
                                <a><input type='button' class='btnLink txtLabel' onclick="crearTabNuevo('accionDerivarReclamos', this.value, AREA.MAC);
                                        return false;" value='DERIVAR RECLAMOS'></a>
                            </li>
                        </security:authorize>
                        <security:authorize access="hasRole('PERFIL_MAC_MONAVAREC')">
                            <li class="clIMn">
                                <a><input type='button' class='btnLink txtLabel' onclick="crearTabNuevo('accionMonitorearAvanceReclamos', this.value, AREA.MAC);
                                        return false;" value='MONITOREAR AVANCE DE RECLAMOS'></a>
                            </li>
                        </security:authorize>
                        <security:authorize access="hasRole('PERFIL_MAC_MANRECPRO')">
                            <li class="clIMn">
                                <a><input type='button' class='btnLink txtLabel' onclick="crearTabNuevo('accionMantenimientoTipoReclamoProblema', this.value);
                                        return false;" value='MANT. TIPO RECLAMO PROBLEMA'></a>
                            </li>
                        </security:authorize>
                        <security:authorize access="hasRole('PERFIL_MAC_INSP_INTERNA_EXTERNA')">
                            <li class="clIMn">
                                <a><input type='button' class='btnLink txtLabel' onclick="crearTabNuevo('accionMantenimientoInspeccionInternaExterna', this.value);
                                        return false;" value='REGISTRAR INSPECCI&Oacute;N INTERNA Y EXTERNA'></a>
                            </li>
                        </security:authorize>
                        <security:authorize access="hasRole('PERFIL_MAC_REGISTRAR_ACTA_EXTRAJUDICIAL')">
                            <li class="clIMn">
                                <a><input type='button' class='btnLink txtLabel' onclick="crearTabNuevo('accionRegistrarActaExtrajudicial', this.value);
                                        return false;" value='REGISTRAR ACTA EXTRAJUDICIAL'></a>
                            </li>
                        </security:authorize>
                        <security:authorize access="hasRole('PERFIL_MAC_FINALIZAR_PROCESO_RECLAMO')">
                            <li class="clIMn">
                                <a><input type='button' class='btnLink txtLabel' onclick="crearTabNuevo('accionFinalizarProcesoReclamo', this.value);
                                        return false;" value='FINALIZAR PROCESO DE RECLAMO'></a>
                            </li>
                        </security:authorize>
                        <security:authorize access="hasRole('PERFIL_MAC_AUTORIZAR_ELIMINAR_RECLAMO')">
                            <li class="clIMn">
                                <a><input type='button' class='btnLink txtLabel' onclick="crearTabNuevo('accionAutorizarEliminarReclamo', this.value);
                                        return false;" value='AUTORIZAR ELIMINAR RECLAMO'></a>
                            </li>
                        </security:authorize>
                        <security:authorize access="hasRole('PERFIL_MAC_ELIMINAR_RECLAMO')">
                            <li class="clIMn">
                                <a><input type='button' class='btnLink txtLabel' onclick="crearTabNuevo('accionEliminarReclamo', this.value);
                                        return false;" value='ELIMINAR RECLAMO'></a>
                            </li>
                        </security:authorize>
                        <security:authorize access="hasRole('PERFIL_MAC_AUTORIZAR_REVERTIR_FINALIZAR_RECLAMO')">
                            <li class="clIMn">
                                <a><input type='button' class='btnLink txtLabel' onclick="crearTabNuevo('accionAutorizarRevertirFinalizarProcesoReclamo', this.value);
                                    return false;" value='AUTORIZAR REVERTIR FINALIZACI&Oacute;N DE RECLAMO'></a>
                            </li>
                        </security:authorize>
                        <security:authorize access="hasRole('PERFIL_MAC_REVERTIR_FINALIZAR_PROCESO_RECLAMO')">
                            <li class="clIMn">
                                <a><input type='button' class='btnLink txtLabel' onclick="crearTabNuevo('accionRevertirFinalizarProcesoReclamo', this.value);
                                    return false;" value='REVERTIR FINALIZACI&Oacute;N DE PROCESO DE RECLAMO'></a>
                            </li>
                        </security:authorize>
                    </ul>
                </li>
            </security:authorize>
            <security:authorize access="hasRole('PERFIL_MAC_QUEJAS')">
                <li class="clSMn">
                    <a>QUEJAS</a>
                    <ul>
                        <security:authorize access="hasRole('PERFIL_MAC_SOLQUEJAS')">
                            <li class="clIMn">
                                <a><input type='button' class='btnLink txtLabel' onclick="crearTabNuevo('accionRegistrarQueja', this.value);
                                        return false;" value='REGISTRAR QUEJA'></a>
                            </li>
                        </security:authorize>
                        <security:authorize access="hasRole('PERFIL_MAC_SEGQUEJA')">
                            <li class="clIMn">
                                <a><input type='button' class='btnLink txtLabel' onclick="crearTabNuevo('accionSeguimientoQueja', this.value);
                                        return false;" value='SEGUIMIENTO QUEJA'></a>
                            </li>
                        </security:authorize> 
                        <security:authorize access="hasRole('PERFIL_MAC_ENVIAR_QUEJA_SUNASS')">
                            <li class="clIMn">
                                <a><input type='button' class='btnLink txtLabel' onclick="crearTabNuevo('accionEnviarQuejaASunass', this.value, AREA.MAC);
                                        return false;" value='ENVIAR QUEJA A SUNASS'></a>
                            </li>
                        </security:authorize>   
                        <security:authorize access="hasRole('PERFIL_MAC_DERIVARQUEJA')">
                            <li class="clIMn">
                                <a><input type='button' class='btnLink txtLabel' onclick="crearTabNuevo('accionDerivarQuejas', this.value, AREA.MAC);
                                        return false;" value='DERIVAR QUEJA'></a>
                            </li>
                        </security:authorize>
                        <security:authorize access="hasRole('PERFIL_MAC_REG_QUEJA_RESOL_SUNASS')">
                            <li class="clIMn">
                                <a><input type='button' class='btnLink txtLabel' onclick="crearTabNuevo('accionRegistrarQuejaResolucionSunass', this.value, AREA.MAC);
                                        return false;" value='REGISTRAR RESOLUCION SUNASS DE QUEJA'></a>
                            </li>
                        </security:authorize>   
                    </ul>
                </li>
            </security:authorize>    
            <security:authorize access="hasRole('PERFIL_MAC_ADMREC')">
                <li class="clSMn">
                    <a>NEGOCIACIONES</a>
                    <ul>
                        <security:authorize access="hasRole('PERFIL_MAC_REGNEGOCIACION')">
                            <li class="clIMn">
                                <a><input type='button' class='btnLink txtLabel' onclick="crearTabNuevo('accionRegistrarNegociacion', this.value);
                                        return false;" value='REGISTRAR NEGOCIACI&Oacute;N'></a>
                            </li>
                        </security:authorize>
                        <security:authorize access="hasRole('PERFIL_MAC_AUTEDINEGOCIACION')">
                            <li class="clIMn">
                                <a><input type='button' class='btnLink txtLabel' onclick="crearTabNuevo('accionAutorizarEdicionNegociacion', this.value);
                                        return false;" value='AUTORIZAR EDICIÓN NEGOCIACIÓN'></a>
                            </li>
                        </security:authorize>                        
                        <security:authorize access="hasRole('PERFIL_MAC_MANNEG')">
                            <li class="clIMn">
                                <a><input type='button' class='btnLink txtLabel' onclick="crearTabNuevo('accionMantenimientoNegociador', this.value);
                                        return false;" value='MANT. NEGOCIADORES'></a>
                            </li>
                        </security:authorize>
                        <security:authorize access="hasRole('PERFIL_MAC_MANDIANEG')">
                            <li class="clIMn">
                                <a><input type='button' class='btnLink txtLabel' onclick="crearTabNuevo('accionMantenimientoDiasNegociacion', this.value);
                                        return false;" value='MANT. DIAS DE NEGOCIACI&Oacute;N'></a>
                            </li>
                        </security:authorize>
                        <security:authorize access="hasRole('PERFIL_MAC_MANLOCPAR')">
                            <li class="clIMn">
                                <a><input type='button' class='btnLink txtLabel' onclick="crearTabNuevo('accionMantenimientoLocalidadParametros', this.value);
                                        return false;" value='MANT. LOCALIDAD PAR&Aacute;METROS DE NEGOCIACI&Oacute;N'></a>
                            </li>
                        </security:authorize>
                    </ul>
                </li>
            </security:authorize>
            <security:authorize access="hasRole('PERFIL_MAC_ADMREC')">
                <li class="clSMn">
                    <a>RECURSO DE RECONSIDERACI&Oacute;N</a>
                    <ul>

                        <security:authorize access="hasRole('PERFIL_MAC_REGRECREC')">
                            <li class="clIMn">
                                <a><input type='button' class='btnLink txtLabel' onclick="crearTabNuevo('accionRegistrarRecursoReconsideracion', this.value);
                                        return false;" value='REGISTRAR RECURSO RECONSIDERACI&Oacute;N'></a>
                            </li>
                        </security:authorize>
                        <security:authorize access="hasRole('PERFIL_MAC_CONSEGRECREC')">
                            <li class="clIMn">
                                <a><input type='button' class='btnLink txtLabel' onclick="crearTabNuevo('accionSeguimientoRecursoReconsideracion', this.value);
                                        return false;" value='SEGUIMIENTO DE RECONSIDERACI&Oacute;N'></a>
                            </li>
                        </security:authorize>
                        <security:authorize access="hasRole('PERFIL_MAC_ATERECREC')">
                            <li class="clIMn">
                                <a><input type='button' class='btnLink txtLabel' onclick="crearTabNuevo('accionDerivarRecursoReconsideracion', this.value, AREA.MAC);
                                        return false;" value='DERIVAR RECONSIDERACI&Oacute;N'></a>
                            </li>                                                
                        </security:authorize>
                    </ul>
                </li>
            </security:authorize>
            <security:authorize access="hasRole('PERFIL_MAC_ADMREC')">
                <li class="clSMn">
                    <a>RECURSO DE APELACI&Oacute;N</a>
                    <ul>                        
                        <security:authorize access="hasRole('PERFIL_MAC_REGRECAPE')">
                            <li class="clIMn">
                                <a><input type='button' class='btnLink txtLabel' onclick="crearTabNuevo('accionRegistrarRecursoApelacion', this.value);
                                        return false;" value='REGISTRAR RECURSO APELACI&Oacute;N'></a>
                            </li>
                        </security:authorize>
                        <security:authorize access="hasRole('PERFIL_MAC_ENVREAPEASUN')">
                            <li class="clIMn">
                                <a><input type='button' class='btnLink txtLabel' onclick="crearTabNuevo('accionEnviarApelacionASunass', this.value, AREA.MAC);
                                        return false;" value='ENVIAR RECURSO APELACI&Oacute;N A SUNASS'></a>
                            </li>
                        </security:authorize>
                        <security:authorize access="hasRole('PERFIL_MAC_REGSOLAPESUNASS')">
                            <li class="clIMn">
                                <a><input type='button' class='btnLink txtLabel' onclick="crearTabNuevo('accionRegistrarRecursoApelacionResolucionSunass', this.value);
                                        return false;" value='REGISTRAR RESOLUCION APELACI&Oacute;N SUNASS'></a>
                            </li>
                        </security:authorize>
                        <security:authorize access="hasRole('PERFIL_MAC_SOLICITUDAPLICACION')">
                            <li class="clIMn">
                                <a><input type='button' class='btnLink txtLabel' onclick="crearTabNuevo('accionRegistrarSolicitudAplicacion', this.value);
                                        return false;" value='REGISTRAR SOLICITUD DE APLICACI&Oacute;N'></a>
                            </li>
                        </security:authorize>                                                                            
                        <security:authorize access="hasRole('PERFIL_MAC_CONSEGAPE')">
                            <li class="clIMn">
                                <a><input type='button' class='btnLink txtLabel' onclick="crearTabNuevo('accionSeguimientoRecursoApelacion', this.value);
                                        return false;" value='SEGUIMIENTO DE APELACI&Oacute;N'></a>
                            </li>
                        </security:authorize>
                        <security:authorize access="hasRole('PERFIL_MAC_ATERECAPE')">
                            <li class="clIMn">
                                <a><input type='button' class='btnLink txtLabel' onclick="crearTabNuevo('accionDerivarRecursoApelacion', this.value, AREA.MAC);
                                        return false;" value='DERIVAR APELACION'></a>
                            </li>
                        </security:authorize>                        
                    </ul>
                </li>
            </security:authorize>            
            <security:authorize access="hasRole('PERFIL_MAC_ADMSOLATEPRO')">
                <li class="clSMn">
                    <a>PROBLEMAS</a>
                    <ul>
                        <security:authorize access="hasRole('PERFIL_MAC_SOLATEPRO')">
                            <li class="clIMn">
                                <a><input type='button' class='btnLink txtLabel' onclick="crearTabNuevo('accionRegistrarProblema', this.value);
                                        return false;" value='REGISTRAR PROBLEMA'></a>
                            </li>
                        </security:authorize>
                        <security:authorize access="hasRole('PERFIL_MAC_CONATEPRO')">
                            <li class="clIMn">
                                <a><input type='button' class='btnLink txtLabel' onclick="crearTabNuevo('accionConformidadProblema', this.value);
                                        return false;" value='CONFORMIDAD A PROBLEMA'></a>
                            </li>
                        </security:authorize>
                        <security:authorize access="hasRole('PERFIL_MAC_CONSEGPRO')">
                            <li class="clIMn">
                                <a><input type='button' class='btnLink txtLabel' onclick="crearTabNuevo('accionSeguimientoProblemas', this.value);
                                        return false;" value='SEGUIMIENTO DE PROBLEMAS'></a>
                            </li>
                        </security:authorize>
                        <security:authorize access="hasRole('PERFIL_MAC_ATEPRO')">
                            <li class="clIMn">
                                <a><input type='button' class='btnLink txtLabel' onclick="crearTabNuevo('accionDerivarProblemas', this.value, AREA.MAC);
                                        return false;" value='DERIVAR PROBLEMAS'></a>
                            </li>
                        </security:authorize>
                        <security:authorize access="hasRole('PERFIL_MAC_DERPRODESCUAARE')">
                            <li class="clIMn">
                                <a><input type='button' class='btnLink txtLabel' onclick="crearTabNuevo('accionDerivarProblemasDesdeCualquierArea', this.value, -1);
                                        return false;" value='DERIVAR PROBLEMAS DESDE CUALQUIER AREA'></a>
                            </li>
                        </security:authorize>
                    </ul>
                </li>
            </security:authorize>
            <security:authorize access="hasRole('PERFIL_MAC_INCIDENCIAS')">
                <li class="clSMn">
                    <a>INCIDENCIAS</a>
                    <ul>
                        <security:authorize access="hasRole('PERFIL_MAC_REGISTRAR_INCIDENCIA')">
                            <li class="clIMn">
                                <a><input type='button' class='btnLink txtLabel' onclick="crearTabNuevo('accionRegistrarIncidencia', this.value);
                                        return false;" value='REGISTRAR INCIDENCIA'></a>
                            </li>
                        </security:authorize>
                        <%--    
                        <security:authorize access="hasRole('PERFIL_MAC_CONFORMIDAD_INCIDENCIA')">
                            <li class="clIMn">
                                <a><input type='button' class='btnLink txtLabel' onclick="crearTabNuevo('accionConformidadIncidencia', this.value);
                                        return false;" value='CONFORMIDAD A INCIDENCIA'></a>
                            </li>
                        </security:authorize>
                        --%>                                
                        <security:authorize access="hasRole('PERFIL_MAC_SEGUIMIENTO_INCIDENCIA')">
                            <li class="clIMn">
                                <a><input type='button' class='btnLink txtLabel' onclick="crearTabNuevo('accionSeguimientoIncidencias', this.value);
                                        return false;" value='SEGUIMIENTO DE INCIDENCIAS'></a>
                            </li>
                        </security:authorize>

                        <security:authorize access="hasRole('PERFIL_MAC_DERIVAR_INCIDENCIA')">
                            <li class="clIMn">
                                <a><input type='button' class='btnLink txtLabel' onclick="crearTabNuevo('accionDerivarIncidencias', this.value, AREA.MAC);
                                        return false;" value='DERIVAR INCIDENCIAS'></a>
                            </li>
                        </security:authorize>

                        <security:authorize access="hasRole('PERFIL_MAC_ADMINISTRAR_INCIDENCIA')">
                            <li class="clIMn">
                                <a><input type='button' class='btnLink txtLabel' onclick="crearTabNuevo('accionAdministrarIncidencia', this.value, AREA.MAC);
                                        return false;" value='ADMINISTRAR INCIDENCIA'></a>
                            </li>
                        </security:authorize>
                        <%--
                        <security:authorize access="hasRole('PERFIL_MAC_REGISTRAR_ACCION_INCIDENCIA')">
                            <li class="clIMn">
                                <a><input type='button' class='btnLink txtLabel' onclick="crearTabNuevo('accionRegistrarAccionIncidencia', this.value);
                                        return false;" value='REGISTRAR ACCI&Oacute;N DE INCIDENCIA'></a>
                            </li>
                        </security:authorize>
                        <security:authorize access="hasRole('PERFIL_MAC_CONSULTAR_INCIDENCIAS')">
                            <li class="clIMn">
                                <a><input type='button' class='btnLink txtLabel' onclick="crearTabNuevo('accionConsultarIncidencias', this.value);
                                        return false;" value='CONSULTAR INCIDENCIAS'></a>
                            </li>
                        </security:authorize>
                        --%>
                    </ul>
                </li>
            </security:authorize>
            <security:authorize access="hasRole('PERFIL_MAC_ADMCON')">
                <li class="clSMn">
                    <a>CONVENIOS</a>
                    <ul>
                        <security:authorize access="hasRole('PERFIL_MAC_GENCON')">
                            <li class="clIMn">
                                <a><input type='button' class='btnLink txtLabel' onclick="crearTabNuevo('accionGenerarConvenio', this.value);
                                        return false;" value='NEGOCIACI&Oacute;N DE CONVENIO'></a>
                            </li>
                        </security:authorize>
                        <security:authorize access="hasRole('PERFIL_MAC_REFINCONVENIO')">
                            <li class="clIMn">
                                <a><input type='button' class='btnLink txtLabel' onclick="crearTabNuevo('accionRefinanciarConvenio', this.value);
                                        return false;" value='REFINANCIAMIENTO DE CONVENIO'></a>
                            </li>
                        </security:authorize>
                        <security:authorize access="hasRole('PERFIL_MAC_PAGADECON')">
                            <li class="clIMn">
                                <a><input type='button' class='btnLink txtLabel' onclick="crearTabNuevo('accionPagarAdelantadoConvenio', this.value);
                                        return false;" value='PAGO ADELANTADO CONVENIOS'></a>
                            </li>
                        </security:authorize>
                        <security:authorize access="hasRole('PERFIL_MAC_ANUCONIND')">
                            <li class="clIMn">
                                <a><input type='button' class='btnLink txtLabel' onclick="crearTabNuevo('accionAnularConvenioIndividual', this.value);
                                        return false;" value='ANULAR CONVENIO INDIVIDUAL'></a>
                            </li>
                        </security:authorize>
                        <security:authorize access="hasRole('PERFIL_MAC_REGPROCON')">
                            <li class="clIMn">
                                <a><input type='button' class='btnLink txtLabel' onclick="crearTabNuevo('accionRegistroProyectoConvenio', this.value);
                                        return false;" value='REGISTRAR PROYECTO PARA CONVENIO'></a>
                            </li>
                        </security:authorize> 
                        <security:authorize access="hasRole('PERFIL_MAC_CARCUOCONENC')">
                            <li class="clIMn">
                                <a><input type='button' class='btnLink txtLabel' onclick="crearTabNuevo('accionCargarCuotasConvenioEncargado', this.value);
                                        return false;" value='CARGAR CUOTAS CONVENIOS POR ENCARGATURA'></a>
                            </li>
                        </security:authorize> 
                        <security:authorize access="hasRole('PERFIL_MAC_MOD_PARAM_CONV_NCONEX')">
                            <li class="clIMn">
                                <a><input type='button' class='btnLink txtLabel' onclick="crearTabNuevo('accionParametrizarConvenioConexion', this.value);
                                        return false;" value='PARAM. CONV. NUEVA CONEXI&Oacute;N'></a>
                            </li>
                        </security:authorize>
                        <security:authorize access="hasRole('PERFIL_MAC_MOD_PARAM_POR_DEUDA')">
                            <li class="clIMn">
                                <a><input type='button' class='btnLink txtLabel' onclick="crearTabNuevo('accionParametrizarConvenioPorDeuda', this.value);
                                        return false;" value='PARAMETRIZAR CONVENIO POR DEUDA' /></a>
                            </li>
                        </security:authorize>
                        <security:authorize access="hasRole('PERFIL_MAC_ADMCON_SIMULADOR')">
                            <li class="clIMn">
                                <a><input type='button' class='btnLink txtLabel' onclick="crearTabNuevo('accionSimuladorConvenio', this.value);
                                        return false;" value='SIMULADOR DE CONVENIO' /></a>
                            </li>
                        </security:authorize>
                        <security:authorize access="hasRole('PERFIL_MAC_SUSPENDER_CONVENIO')">
                            <li class="clIMn">
                                <a><input type='button' class='btnLink txtLabel' onclick="crearTabNuevo('accionSuspenderConvenio', this.value);
                                        return false;" value='SUSPENDER CONVENIO' /></a>
                            </li>
                        </security:authorize>
                    </ul>
                </li> 
            </security:authorize>  
            <security:authorize access="hasRole('PERFIL_MAC_ADMVEN')">
                <li class="clSMn">
                    <a>VENTA DE AGUA</a>
                    <ul>
                        <security:authorize access="hasRole('PERFIL_MAC_ADMSOLVEN')">
                            <li class="clIMn">
                                <a><input type='button' class='btnLink txtLabel' onclick="crearTabNuevo('accionSolicitudVentaAguaInicial', this.value);
                                        return false;" value='SOLICITUD VENTA DE AGUA'></a>
                            </li>
                        </security:authorize>

                        <security:authorize access="hasRole('PERFIL_MAC_EMIVALVENAGU')">
                            <li class="clIMn">
                                <a><input type='button' class='btnLink txtLabel' onclick="crearTabNuevo('accionEmisionVales', this.value);
                                        return false;" value='EMISI&Oacute;N DE VALES DE AGUA'></a>
                            </li>
                        </security:authorize>
                        <security:authorize access="hasRole('PERFIL_MAC_EMIVALVENDEP')">
                            <li class="clIMn">
                                <a><input type='button' class='btnLink txtLabel' onclick="crearTabNuevo('accionDespachoVales', this.value);
                                        return false;" value='DESPACHO DE VALES DE AGUA'></a>
                            </li>
                        </security:authorize>
                        <security:authorize access="hasRole('PERFIL_MAC_CONRECPEN')">
                            <li class="clIMn">
                                <a><input type='button' class='btnLink txtLabel' onclick="crearTabNuevo('accionConsultarRecuperoPendiente', this.value);
                                        return false;" value='CONSULTA VENTA AGUA POTABLE CR&Eacute;DITO PENDIENTE'/></a>
                            </li>
                        </security:authorize>
                        <security:authorize access="hasRole('PERFIL_MAC_APLREC')">
                            <li class="clIMn">
                                <a><input type='button' class='btnLink txtLabel' onclick="crearTabNuevo('accionRecuperoPendiente', this.value);
                                        return false;" value='EJECUCION DE RECUPEROS PENDIENTES'></a>
                            </li>
                        </security:authorize>
                        <security:authorize access="hasRole('PERFIL_MAC_APLRECMASIVO')">
                            <li class="clIMn">
                                <a><input type='button' class='btnLink txtLabel' onclick="crearTabNuevo('accionRecuperoPendienteMasivo', this.value);
                                        return false;" value='EJECUCION DE RECUPEROS PENDIENTES MASIVO'></a>
                            </li>
                        </security:authorize>
                        <security:authorize access="hasRole('PERFIL_MAC_AUTVTAAGUCRE')">
                            <li class="clIMn">
                                <a><input type='button' class='btnLink txtLabel' onclick="crearTabNuevo('accionAutorizarVentaAguaCredito', this.value);
                                        return false;" value='AUTORIZAR VENTA AGUA AL CR&Eacute;DITO'></a>
                            </li>
                        </security:authorize>
                        <security:authorize access="hasRole('PERFIL_MAC_LIQDESPAGUA')">
                            <li class="clIMn">
                                <a><input type='button' class='btnLink txtLabel' onclick="crearTabNuevo('accionLiquidarDespachoAgua', this.value);
                                        return false;" value='LIQUIDAR DESPACHO DE AGUA'></a>
                            </li>
                        </security:authorize>
                    </ul>
                </li>
            </security:authorize>
            <security:authorize access="hasRole('PERFIL_MAC_FRACCIONAMIENTO')">
                <li class="clSMn">
                    <a>FRACCIONAMIENTO</a>
                    <ul>
                        <security:authorize access="hasRole('PERFIL_MAC_ANULAR_FRACCIONAMIENTO')">
                            <li class="clIMn">
                                <a><input type='button' class='btnLink txtLabel' onclick="crearTabNuevo('accionAnularFraccionamiento', this.value);
                                        return false;" value='ANULAR FRACCIONAMIENTO'></a>
                            </li>
                        </security:authorize>
                        <security:authorize access="hasRole('PERFIL_MAC_AGREGAR_RECIBOS_NOTAS_FRACCIONAMIENTO')">
                            <li class="clIMn">
                                <a><input type='button' class='btnLink txtLabel' onclick="crearTabNuevo('accionAgregarRecibosNotasFraccionamiento', this.value);
                                        return false;" value='AGREGAR RECIBOS NOTAS FRACCIONAMIENTO'></a>
                            </li>
                        </security:authorize>     
                    </ul>
                </li>
            </security:authorize>
            <security:authorize access="hasRole('PERFIL_MAC_HER')">
                <li class="clSMn">
                    <a>HERRAMIENTAS</a>
                    <ul>
                        <security:authorize access="hasRole('PERFIL_MAC_VALREN')">
                            <li class="clIMn">
                                <a><input type='button' class='btnLink txtLabel' onclick="crearTabNuevo('accionValidarDNIRENIEC', this.value);
                                        return false;" value='VALIDAR DNI RENIEC'></a>
                            </li>
                        </security:authorize>
                        <security:authorize access="hasRole('PERFIL_MAC_CONRUCSUN')">
                            <li class="clIMn">
                                <a><input type='button' class='btnLink txtLabel' onclick="crearTabNuevo('accionValidarRUCSUNAT', this.value);
                                        return false;" value='CONSULTAR RUC SUNAT'></a>
                            </li>
                        </security:authorize>
                    </ul>
                </li>
            </security:authorize>
            <security:authorize access="hasRole('PERFIL_MAC_MANTAB')">
                <li class="clSMn">
                    <a>MANTENIMIENTO DE TABLAS</a>
                    <ul>
                        <security:authorize access="hasRole('PERFIL_MAC_BASES_VENTA')">
                            <li class="clIMn">
                                <a><input type='button' class='btnLink txtLabel' onclick="crearTabNuevo('accionMantenimientoBasesVenta', this.value);
                                        return false;" value='MANT. DE BASES VENTA'></a>
                            </li>
                        </security:authorize>
                        <security:authorize access="hasRole('PERFIL_MAC_MANTABTIP')">
                            <li class="clIMn">
                                <a><input type='button' class='btnLink txtLabel' onclick="crearTabNuevo('accionMantenimientoTablas', this.value, AREA.MAC);
                                        return false;" value='MANT. DE TABLAS TIPO'></a>
                            </li>
                        </security:authorize> 
                        <security:authorize access="hasRole('PERFIL_MAC_MANTSERV')">
                            <li class="clIMn">
                                <a><input type='button' class='btnLink txtLabel' onclick="crearTabNuevo('accionAdministrarServicio', this.value);
                                        return false;" value='MANT. DE SERVICIOS'></a>
                            </li>
                        </security:authorize>

                        <security:authorize access="hasRole('PERFIL_MAC_MANTABPARA')">
                            <li class="clIMn">
                                <a><input type='button' class='btnLink txtLabel' onclick="crearTabNuevo('accionMantenimientoParametros', this.value, AREA.MAC);
                                        return false;" value='MANT. DE PAR&Aacute;METROS'></a>
                            </li>
                        </security:authorize>
                        <security:authorize access="hasRole('PERFIL_MAC_MANTPOZOAGUA')">

                            <li class="clIMn">
                                <a><input type='button' class='btnLink txtLabel' onclick="crearTabNuevo('accionMantenimientoPozoAgua', this.value, AREA.MAC);
                                        return false;" value='MANT. DE POZOS AGUA'></a>
                            </li>
                        </security:authorize>
                        <security:authorize access="hasRole('PERFIL_MAC_MANTCISTE')">
                            <li class="clIMn">
                                <a><input type='button' class='btnLink txtLabel' onclick="crearTabNuevo('accionMantenimientoCisternaPlacas', this.value, AREA.MAC);
                                        return false;" value='MANT. DE CISTERNAS'></a>
                            </li>
                        </security:authorize>                          
                        <security:authorize access="hasRole('PERFIL_MAC_MANTCHOF')">
                            <li class="clIMn">
                                <a><input type='button' class='btnLink txtLabel' onclick="crearTabNuevo('accionMantenimientoChoferes', this.value, AREA.MAC);
                                        return false;" value='MANT. DE CHOFERES'></a>
                            </li>
                        </security:authorize> 
                        <security:authorize access="hasRole('PERFIL_MAC_MANTMEDIO_PROBATORIO')">
                            <li class="clIMn">
                                <a><input type='button' class='btnLink txtLabel' onclick="crearTabNuevo('accionAdministrarMedioProbatorio', this.value, AREA.MAC);
                                        return false;" value='MANT. DE MEDIOS PROBATORIOS'></a>
                            </li>
                        </security:authorize> 
                        <security:authorize access="hasRole('PERFIL_MAC_MANTNOTIFICADOR_LISTA')">
                            <li class="clIMn">
                                <a><input type='button' class='btnLink txtLabel' onclick="crearTabNuevo('accionAdministrarNotificadores', this.value, AREA.MAC);
                                        return false;" value='MANT. DE NOTIFICADORES'></a>
                            </li>
                        </security:authorize>
                        <security:authorize access="hasRole('PERFIL_MAC_MANT_PROBLEMA_RESPONSABLE')">
                            <li class="clIMn">
                                <a><input type='button' class='btnLink txtLabel' onclick="crearTabNuevo('accionProblemaResponsable', this.value, AREA.MAC);
                                        return false;" value='MANT. DE RESPONSABLE PROBLEMA'></a>
                            </li>
                        </security:authorize>  
                        <security:authorize access="hasRole('PERFIL_MAC_MANT_TASAS_MUNICIPALES')">
                            <li class="clIMn">
                                <a><input type='button' class='btnLink txtLabel' onclick="crearTabNuevo('accionMantenimientoTasasMunicipales', this.value, AREA.MAC);
                                        return false;" value='MANT. DE TASAS MUNICIPALES'></a>
                            </li>
                        </security:authorize>  
                    </ul>
                </li>
            </security:authorize>
            <security:authorize access="hasRole('PERFIL_MAC_REGISTRAR_NOTIFICACION')">
                <li class="clIMn">
                    <a><input type='button' class='btnTr2 fg-myMenu-indicator' onclick="crearTabNuevo('accionRegistrarNotificacion', this.value);
                            return false;" value='REGISTRAR NOTIFICACIÓN'></a>
                </li>
            </security:authorize>
            <%--<security:authorize access="hasRole('PERFIL_CARTAS_USUARIO')">
                <li class="clSMn">
                    <a>CARTAS A USUARIO</a>
                    <ul>--%>
            <security:authorize access="hasRole('PERFIL_REDACTAR_CARTAS_USUARIO')">
                <li class="clIMn">
                    <a><input type='button' class='btnTr2 fg-myMenu-indicator' onclick="crearTabNuevo('accionIngresarRedactarCartaUsuario', this.value);
                            return false;" value='REDACTAR CARTA A USUARIO'></a>
                </li>
            </security:authorize>
            <%--</ul>
        </li>
    </security:authorize>--%>
            <security:authorize access="hasRole('PERFIL_MAC_GENCONNUESUM')">
                <li class="clIMn">
                    <a><input type='button' class='btnTr2 fg-myMenu-indicator' onclick="crearTabNuevo('accionRegistrarContrato', this.value);
                            return false;" value='GENERAR CONTRATO NUEVO SUMINISTRO'></a>
                </li>
            </security:authorize>

            <security:authorize access="hasRole('PERFIL_MAC_DUP')">
                <li class="clIMn">
                    <a><input type='button' class='btnTr2 fg-myMenu-indicator' onclick="buscarSolicitudFS_Mac = function () {
                            };
                            crearTabNuevo('accionDuplicados', this.value);
                            return false;" value='DUPLICADOS MAC'></a>
                </li>
            </security:authorize>
            <security:authorize access="hasRole('PERFIL_MAC_REP')">
                <li class="clIMn">
                    <a><input type='button' class='btnTr2 fg-myMenu-indicator' onclick="crearTabNuevo('accionReportesMac', this.value);
                            return false;" value='REPORTES-MAC'></a>
                </li>
            </security:authorize>           
            <security:authorize access="hasRole('PERFIL_SIS_CTA_CTE')">    
                <li class="clIMn">
                    <a><input type='button' class='btnTr2 fg-myMenu-indicator' onclick="crearTabNuevo('accionCuentaCorriente', this.value);
                            return false;" value='CUENTA CORRIENTE'></a>
                </li>
            </security:authorize>
            <security:authorize access="hasRole('PERFIL_SIS_CONSULTA_PAGAR_RECIBO_FACTURACION')">
                <li class="clIMn">
                    <a><input type='button' class='btnTr2 fg-myMenu-indicator' onclick="crearTabNuevo('accionConsultaPagarRecibosFacturacionSuministro', this.value);
                            return false;" value='CONSULTA PAGAR RECIBO FACTURACI&Oacute;N'></a>
                </li>
            </security:authorize>
            <security:authorize access="hasRole('PERFIL_MENSAJERO')">
                <li class="clIMn">
                    <a><input type='button' class='btnTr2 fg-myMenu-indicator' onclick="crearTabNuevo('accionEnviarMensajeUsuario', this.value);
                            return false;" value='ENVIAR MENSAJE A USUARIO'></a>
                </li>
            </security:authorize >
            <li class="clIMn">
                <a><input type='button' class='btnTr2 fg-myMenu-indicator' onclick="crearTabNuevo('accionAyudaMac', this.value);
                        return false;" value='AYUDA - MAC'></a>
            </li>
        </ul>
    </li>
</security:authorize>
