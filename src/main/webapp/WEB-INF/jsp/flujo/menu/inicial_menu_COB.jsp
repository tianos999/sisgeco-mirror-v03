<%-- 
    Document   : inicial_menu_MAC
    Created on : 25/06/2014, 04:58:57 PM
    Author     : USUARIO
--%>

<%@page contentType="text/html" pageEncoding="windows-1252"%>
<%@taglib prefix="security" uri="http://www.springframework.org/security/tags" %>
<!DOCTYPE html>
<security:authorize access="hasAuthority('PERFIL_COB')">
    <li class="clMn">
        <a id="menuCobranza">
            <img class="image_tab" src="resources/imagenes/cobranza_16x16.png">COBRANZA
        </a>
        <ul>
            <security:authorize access="hasAuthority('PERFIL_COB_PROCOR')">
                <li class="clSMn">
                    <a>PROGRAMA CORTES</a>
                    <ul>
                        <security:authorize access="hasAnyAuthority('PERFIL_COB_PROCORGENSIMPLE')">
                            <li class="clIMn">
                                <a><input type='button' class='btnLink txtLabel' onclick="crearTabNuevo('accionGenerarProgramaCortesSimple', this.value, AREA.COBRANZA);
                                        return false;" value='GENERAR PROGRAMA CORTES SIMPLE DE AGUA'></a>
                            </li>
                        </security:authorize>
                        <security:authorize access="hasAnyAuthority('PERFIL_COB_PROCORGENDRASTICO')">
<!--                            <li class="clIMn">
                                <a><input type='button' class='btnLink txtLabel' onclick="crearTabNuevo('accionGenerarProgramaCortesDrastico', this.value, AREA.COBRANZA);
                                    return false;" value='GENERAR PROGRAMA CORTES DR&Aacute;STICO DE AGUA'></a>
                            </li>-->
                        </security:authorize>
                        <security:authorize access="hasAnyAuthority('PERFIL_COB_PROCORGENDESAGUE')">
                            <li class="clIMn">
                                <a><input type='button' class='btnLink txtLabel' onclick="crearTabNuevo('accionGenerarProgramaCortesDesague', this.value, AREA.COBRANZA);
                                    return false;" value='GENERAR PROGRAMA CORTES DE DESAG&Uuml;E'></a>
                            </li>
                        </security:authorize>
                        <security:authorize access="hasAnyAuthority('PERFIL_COB_PROCORGENMANUAL')">
                            <li class="clIMn">
                                <a><input type='button' class='btnLink txtLabel' onclick="crearTabNuevo('accionGenerarProgramaCortesManual', this.value, AREA.COBRANZA);
                                        return false;" value='GENERAR PROGRAMA CORTES MANUAL'></a>
                            </li>
                        </security:authorize>
                        <security:authorize access="hasAnyAuthority('PERFIL_COB_PROCORGENMANUALPORARCHIVO')">
                            <li class="clIMn">
                                <a><input type='button' class='btnLink txtLabel' onclick="crearTabNuevo('accionGenerarProgramaCortesManualPorArchivo', this.value, AREA.COBRANZA);
                                        return false;" value='GENERAR PROGRAMA CORTES POR ARCHIVO'></a>
                            </li>
                        </security:authorize>
                        <security:authorize access="hasAnyAuthority('PERFIL_COB_PROCORSEG')">
                            <li class="clIMn">
                                <a><input type='button' class='btnLink txtLabel' onclick="crearTabNuevo('accionSeguimientoProgramaCortes', this.value, AREA.COBRANZA);
                                        return false;" value='SEGUIMIENTO PROGRAMA CORTES'></a>
                            </li>
                        </security:authorize>
                    </ul>
                </li>
            </security:authorize> 
            <security:authorize access="hasAuthority('PERFIL_COB_PROLEV')">
                <li class="clSMn">
                    <a>PROGRAMA LEVANTAMIENTOS</a>
                    <ul>
                        <security:authorize access="hasAnyAuthority('PERFIL_COB_PROLEVANTAMIENTOAGUA')">
                            <li class="clIMn">
                                <a><input type='button' class='btnLink txtLabel' onclick="crearTabNuevo('accionGenerarProgramaLevantamientoAgua', this.value, AREA.COBRANZA);
                                        return false;" value='GENERAR PROGRAMA LEVANTAMIENTOS DE AGUA'></a>
                            </li>
                        </security:authorize>
                        <security:authorize access="hasAnyAuthority('PERFIL_COB_PROLEVANTAMIENTODESAGUE')">
                            <li class="clIMn">
                                <a><input type='button' class='btnLink txtLabel' onclick="crearTabNuevo('accionGenerarProgramaLevantamientoAlcantarillado', this.value, AREA.COBRANZA);
                                    return false;" value='GENERAR PROGRAMA LEVANTAMIENTOS DE ALCANTARILLADO'></a>
                            </li>
                        </security:authorize>
                        <security:authorize access="hasAnyAuthority('PERFIL_COB_PROLEVANTAMIENTOMANUAL')">
                            <li class="clIMn">
                                <a><input type='button' class='btnLink txtLabel' onclick="crearTabNuevo('accionGenerarProgramaLevantamientoManual', this.value, AREA.COBRANZA);
                                    return false;" value='GENERAR PROGRAMA LEVANTAMIENTOS MANUAL'></a>
                            </li>
                        </security:authorize>
                    </ul>
                </li>
            </security:authorize> 
            <security:authorize access="hasAuthority('PERFIL_COB_SANEAMIENTO')">
                <li class="clSMn">
                    <a>SANEAMIENTO</a>
                    <ul>
                        <security:authorize access="hasAuthority('PERFIL_COB_SANEAMIENTO_CLIENTE')">
                            <li class="clIMn">
                                <a><input type='button' class='btnLink txtLabel' onclick="crearTabNuevo('accionSanearCliente', this.value, AREA.COBRANZA);
                                        return false;" value='SANEAR CLIENTE'></a>
                            </li>

                        </security:authorize>
                    </ul>
                </li>
            </security:authorize>
            <security:authorize access="hasAuthority('PERFIL_COB_ADMCON')">
                <li class="clSMn">
                    <a>CONVENIOS</a>
                    <ul>
                        <security:authorize access="hasAuthority('PERFIL_COB_ANUCONAUTO')">
                            <li class="clIMn">
                                <a><input type='button' class='btnLink txtLabel' onclick="crearTabNuevo('accionAnularConvenioAutomatico', this.value);
                                        return false;" value='ANULAR CONVENIO AUTOM&Aacute;TICO'></a>
                            </li>
                        </security:authorize>
                    </ul>
                </li>
            </security:authorize>
            <security:authorize access="hasAuthority('PERFIL_COB_INGSOL')">
                <li class="clSMn">
                    <a>SOLICITUDES DE SERVICIO</a>
                    <ul>
                        <security:authorize access="hasAuthority('PERFIL_COB_REPROCGINT')">
                            <li class="clIMn">
                                <a><input type='button' class='btnLink txtLabel' onclick="crearTabNuevo('accionIngresarSolicitudServicioUnicoSSRIP_COB', this.value);
                                        return false;" value='REGULARIZACI&Oacute;N INTERNA DE COBRANZA'></a>
                            </li>
                        </security:authorize>
                        <security:authorize access="hasAuthority('PERFIL_COB_SOLGASJUD')">
                            <li class="clIMn">
                                <a><input type='button' class='btnLink txtLabel' onclick="crearTabNuevo('accionIngresarSolicitudServicioUnicoSSGJ', this.value);
                                        return false;" value='GASTOS JUDICIALES'></a>
                            </li>
                        </security:authorize>
                        <security:authorize access="hasAuthority('PERFIL_COB_CONAGUANOFACT')">
                            <li class="clIMn">
                                <a><input type='button' class='btnLink txtLabel' onclick="crearTabNuevo('accionIngresarSolicitudServicioUnicoSSCANF', this.value);
                                        return false;" value='CONSUMO DE AGUA NO FACTURADO'></a>
                            </li>
                        </security:authorize>
                        <security:authorize access="hasAuthority('PERFIL_COB_SOLRECCONINDAGU')">
                            <li class="clIMn">
                                <a><input type='button' class='btnLink txtLabel' onclick="crearTabNuevo('accionIngresarSolicitudServicioUnicoSSRCIA', this.value);
                                        return false;" value='RECUPERO POR CONSUMO INDEBIDO DE AGUA'></a>
                            </li>
                        </security:authorize>    
                        <security:authorize access="hasAuthority('PERFIL_COB_SOLCORTEAGUAPET')">
                            <li class="clIMn">
                                <a><input type='button' class='btnLink txtLabel' onclick="crearTabNuevo('accionIngresarSolicitudServicioUnicoSCSAP', this.value);
                                        return false;" value='CIERRE SIMPLE DE CONEXI&Oacute;N DE AGUA'></a>
                            </li>
                        </security:authorize>
                        <security:authorize access="hasAuthority('PERFIL_COB_SOLCIERREAPSERV')">
<!--                            <li class="clIMn">
                                <a><input type='button' class='btnLink txtLabel' onclick="crearTabNuevo('accionIngresarSolicitudServicioUnicoSCRS', this.value);
                                        return false;" value='CIERRE Y REAPERTURA DE SERVICIOS'></a>
                            </li>-->
                        </security:authorize>
                        <security:authorize access="hasAuthority('PERFIL_COB_SOLCIERREAPSERV')">
<!--                            <li class="clIMn">
                                <a><input type='button' class='btnLink txtLabel' onclick="crearTabNuevo('accionIngresarSolicitudServicioUnicoCDCA', this.value);
                                        return false;" value='CIERRE DR&Aacute;STICO DE CONEXI&Oacute;N DE AGUA'></a>
                            </li>-->
                        </security:authorize>
                        <security:authorize access="hasAuthority('PERFIL_COB_SOLCIERREAPSERV')">
                            <li class="clIMn">
                                <a><input type='button' class='btnLink txtLabel' onclick="crearTabNuevo('accionIngresarSolicitudServicioUnicoRSCA', this.value);
                                    return false;" value='REAPERTURA SIMPLE CONEXI&Oacute;N DE AGUA'></a>
                            </li>
                        </security:authorize>
                        <security:authorize access="hasAuthority('PERFIL_COB_SOLCIERREAPSERV')">
                            <li class="clIMn">
                                <a><input type='button' class='btnLink txtLabel' onclick="crearTabNuevo('accionIngresarSolicitudServicioUnicoRDCA', this.value);
                                    return false;" value='REAPERTURA DR&Aacute;STICA CONEXI&Oacute;N DE AGUA'></a>
                            </li>
                        </security:authorize>
                        <security:authorize access="hasAuthority('PERFIL_COB_SOLCIERREAPCONDES')">
<!--                            <li class="clIMn">
                                <a><input type='button' class='btnLink txtLabel' onclick="crearTabNuevo('accionIngresarSolicitudServicioUnicoSCRCD', this.value);
                                        return false;" value='CIERRE Y REAPERTURAS DE CON. DE DESAG&Uuml;E'></a>
                            </li>-->
                        </security:authorize>                                    
                        <security:authorize access="hasAuthority('PERFIL_COB_SOLCIERREAPCONDES')">
                            <li class="clIMn">
                                <a><input type='button' class='btnLink txtLabel' onclick="crearTabNuevo('accionIngresarSolicitudServicioUnicoCCA', this.value);
                                    return false;" value='CIERRE DE CONEXI&Oacute;N DE ALCANTARILLADO'></a>
                            </li>
                        </security:authorize>                                    
                        <security:authorize access="hasAuthority('PERFIL_COB_SOLCIERREAPCONDES')">
                            <li class="clIMn">
                                <a><input type='button' class='btnLink txtLabel' onclick="crearTabNuevo('accionIngresarSolicitudServicioUnicoRCA', this.value);
                                    return false;" value='REAPERTURA CONEXI&Oacute;N DE ALCANTARILLADO'></a>
                            </li>
                        </security:authorize>                                    
                    </ul>
                </li>
            </security:authorize>    
            <security:authorize access="hasAuthority('PERFIL_COB_ADMSOL')">
                <li class="clSMn">
                    <a>SOLICITUDES</a>
                    <ul>                        
                        <security:authorize access="hasAuthority('PERFIL_COB_SOLPEN')">
                            <li class="clIMn">
                                <a><input type='button' class='btnLink txtLabel' onclick="crearTabNuevo('accionMonitorearAvanceSolicitudes', this.value, AREA.COBRANZA);
                                        return false;" value='MONITOREAR AVANCE DE SOLICITUDES'></a>
                            </li>
                        </security:authorize>
                        <security:authorize access="hasAuthority('PERFIL_COB_ATESOL')">
                            <li class="clIMn">
                                <a><input type='button' class='btnLink txtLabel' onclick="crearTabNuevo('accionDerivarSolicitudes', this.value, AREA.COBRANZA);
                                        return false;" value='DERIVAR SOLICITUDES'></a>
                            </li>
                        </security:authorize>
                    </ul>
                </li>
            </security:authorize>  
            <security:authorize access="hasAuthority('PERFIL_COB_ADMREC')">
                <li class="clSMn">
                    <a>RECLAMOS, RECONSID., APELACIONES</a>
                    <ul>
                        <security:authorize access="hasAuthority('PERFIL_COB_CONSEGREC')">
                            <li class="clIMn">
                                <a><input type='button' class='btnLink txtLabel' onclick="crearTabNuevo('accionSeguimientoReclamos', this.value);
                                        return false;" value='SEGUIMIENTO DE RECLAMOS'></a>
                            </li>
                        </security:authorize>
                        <security:authorize access="hasAuthority('PERFIL_COB_ATEREC')">
                            <li class="clIMn">
                                <a><input type='button' class='btnLink txtLabel' onclick="crearTabNuevo('accionDerivarReclamos', this.value, AREA.COBRANZA);
                                        return false;" value='DERIVAR RECLAMOS'></a>
                            </li>
                        </security:authorize>
                        <security:authorize access="hasAuthority('PERFIL_COB_CONSEGRECREC')">
                            <li class="clIMn">
                                <a><input type='button' class='btnLink txtLabel' onclick="crearTabNuevo('accionSeguimientoRecursoReconsideracion', this.value);
                                        return false;" value='SEGUIMIENTO DE RECONSIDERACION'></a>
                            </li>
                        </security:authorize>
                        <security:authorize access="hasAuthority('PERFIL_COB_ATERECREC')">
                            <li class="clIMn">
                                <a><input type='button' class='btnLink txtLabel' onclick="crearTabNuevo('accionDerivarRecursoReconsideracion', this.value, AREA.COBRANZA);
                                        return false;" value='DERIVAR RECONSIDERACION'></a>
                            </li>
                        </security:authorize>
                        <security:authorize access="hasAuthority('PERFIL_COB_CONSEGAPE')">
                            <li class="clIMn">
                                <a><input type='button' class='btnLink txtLabel' onclick="crearTabNuevo('accionSeguimientoRecursoApelacion', this.value);
                                        return false;" value='SEGUIMIENTO DE APELACION'></a>
                            </li>
                        </security:authorize>
                        <security:authorize access="hasAuthority('PERFIL_COB_ATERECAPE')">
                            <li>
                                <a><input type='button' class='btnLink txtLabel' onclick="crearTabNuevo('accionDerivarRecursoApelacion',this.value, AREA.COBRANZA);return false;" value='DERIVAR APELACION'></a>
                            </li>
                        </security:authorize>
                        <security:authorize access="hasAuthority('PERFIL_COB_MONAVAREC')">
                            <li class="clIMn">
                                <a><input type='button' class='btnLink txtLabel' onclick="crearTabNuevo('accionMonitorearAvanceReclamos', this.value, AREA.COBRANZA);
                                        return false;" value='MONITOREAR AVANCE DE RECLAMOS'></a>
                            </li>
                        </security:authorize>
                    </ul>
                </li>
            </security:authorize>
            <security:authorize access="hasAuthority('PERFIL_COB_ADMSOLATEPRO')">
                <li class="clSMn">
                    <a>PROBLEMAS</a>
                    <ul>
                        <security:authorize access="hasAuthority('PERFIL_COB_CONSEGPRO')">
                            <li class="clIMn">
                                <a><input type='button' class='btnLink txtLabel' onclick="crearTabNuevo('accionSeguimientoProblemas', this.value);
                                        return false;" value='SEGUIMIENTO DE PROBLEMAS'></a>
                            </li>
                        </security:authorize>
                        <security:authorize access="hasAuthority('PERFIL_COB_ATEPRO')">
                            <li class="clIMn">
                                <a><input type='button' class='btnLink txtLabel' onclick="crearTabNuevo('accionDerivarProblemas', this.value, AREA.COBRANZA);
                                        return false;" value='DERIVAR PROBLEMAS'></a>
                            </li>
                        </security:authorize>
                    </ul>
                </li>
            </security:authorize>
            <security:authorize access="hasAnyAuthority('PERFIL_COB_ADMPROJUD','PERFIL_COB_PROJUD','PERFIL_COB_REPPROJUD')">
                <li class="clSMn">
                    <a>JUDICIALES</a>
                    <ul>
                        <security:authorize access="hasAuthority('PERFIL_COB_PROJUD')">
                            <li class="clIMn"><a><input type='button' class='btnLink txtLabel' onclick="crearTabNuevo('accionAdministrarProcesosJudicial', this.value, AREA.COBRANZA);
                                        return false;" value='ADM. PROCESOS JUDICIALES'></a></li>
                                </security:authorize>
                                <security:authorize access="hasAuthority('PERFIL_COB_REPPROJUD')">
                            <li class="clIMn"><a><input type='button' class='btnLink txtLabel' onclick="crearTabNuevo('accionReportesProcesosJudicial', this.value, AREA.COBRANZA);
                                        return false;" value='REPORTES PROCESOS JUDICIALES'></a></li>
                                </security:authorize>
                    </ul>
                </li>
            </security:authorize>
            <security:authorize access="hasAuthority('PERFIL_COB_MANTAB')">
                <li class="clSMn">
                    <a>MANTENIMIENTO DE TABLAS</a>
                    <ul>                                     
                        <security:authorize access="hasAuthority('PERFIL_COB_MANTABTIP')">
                            <li class="clIMn"><a><input type='button' class='btnLink txtLabel' onclick="crearTabNuevo('accionMantenimientoTablas', this.value, AREA.COBRANZA);
                                        return false;" value='MANT. DE TABLAS TIPO'></a></li>
                                </security:authorize>
                                <security:authorize access="hasAuthority('PERFIL_COB_MANTABPARA')">
                            <li class="clIMn"><a><input type='button' class='btnLink txtLabel' onclick="crearTabNuevo('accionMantenimientoParametros', this.value, AREA.COBRANZA);
                                        return false;" value='MANT. DE PAR&Aacute;METROS'></a></li>
                                </security:authorize>
                                <security:authorize access="hasAuthority('PERFIL_COB_ADMTASACONV')">
                            <li class="clIMn"><a><input type='button' class='btnLink txtLabel' onclick="crearTabNuevo('accionAsignarTasasCategoriasConvenios', this.value, AREA.COBRANZA);
                                        return false;" value='MANT. ASIGNAR TASAS CONVENIOS CATEGORIAS'></a></li>
                                </security:authorize>
                                <security:authorize access="hasAuthority('PERFIL_COB_MANCART')">
                            <li class="clIMn"><a><input type='button' class='btnLink txtLabel' onclick="crearTabNuevo('accionMantenimientoCartera', this.value, AREA.MAC);
                                        return false;" value='MANT. DE CARTERA'></a></li>
                                </security:authorize>
                    </ul>
                </li>
            </security:authorize>
            <security:authorize access="hasAuthority('PERFIL_COB_CHEQUES_TRANSFERENCIAS')">
                <li class="clSMn">
                    <a>CHEQUES Y TRANSFERENCIAS</a>
                    <ul>
                        <li class="clIMn"><a><input type='button' class='btnLink txtLabel' onclick="crearTabNuevo('accionMantenimientoChequesTranferencias', this.value, AREA.COBRANZA);
                                    return false;" value='CHEQUES Y TRANSFERENCIAS'></a></li>
                    </ul>
                </li>
            </security:authorize>
            <security:authorize access="hasAuthority('PERFIL_COB_ANALISIS_SALDOS')">
                <li class="clSMn">
                    <a>AN&Aacute;LISIS DE SALDOS</a>
                    <ul>
                        <security:authorize access="hasAuthority('PERFIL_COB_ANALISIS_SALDOS_FAVOR')">
                            <li class="clIMn"><a><input type='button' class='btnLink txtLabel' onclick="crearTabNuevo('accionAnalisisSaldoFavor', this.value, AREA.COBRANZA);
                                    return false;" value='AN&Aacute;LISIS DE SALDOS A FAVOR'></a></li>
                        </security:authorize>
                    </ul>
                </li>
            </security:authorize>
            <security:authorize access="hasAuthority('PERFIL_COB_CARGA_TRABAJO')">
                <li class="clSMn">
                    <a>CARGA DE TRABAJO DE OPERADOR</a>
                    <ul>
                        <security:authorize access="hasAuthority('PERFIL_COB_GENERAR_CARGA_TRABAJO')">
                            <li class="clIMn"><a><input type='button' class='btnLink txtLabel' onclick="crearTabNuevo('accionGenerarCargaTrabajoOperadorPorArchivo', this.value, AREA.COBRANZA);
                                    return false;" value='GENERAR CARGA DE TRABAJO DE OPERADOR'></a></li>
                        </security:authorize>
                    </ul>
                </li>
            </security:authorize>
            <security:authorize access="hasAuthority('PERFIL_COB_GESTION_COBRANZA')">
                <li class="clIMn">
                    <a><input type='button' class='btnTr2 fg-myMenu-indicator' onclick="crearTabNuevo('accionGestionCobranza', this.value, AREA.COBRANZA);
                                        return false;" value='GESTI&Oacute;N COBRANZA'></a>
                </li>
            </security:authorize>
            <security:authorize access="hasAuthority('PERFIL_COB_ANULAR_ACTIVAR_FACTURACION')">
                <li class="clIMn">
                    <a><input type='button' class='btnTr2 fg-myMenu-indicator' onclick="crearTabNuevo('accionAnularActivarFacturacion', this.value, AREA.COBRANZA);
                                        return false;" value='CORTAR/ACTIVAR FACTURACI&Oacute;N'></a>
                </li>
            </security:authorize>
            <security:authorize access="hasAuthority('PERFIL_COB_REACON_BLOQUEADO')">
                <li class="clIMn">
                    <a><input type='button' class='btnTr2 fg-myMenu-indicator' onclick="crearTabNuevo('accionReaperturasConexion', this.value, AREA.COBRANZA);
                                        return false;" value='REAPERTURAS DE CONEXI&Oacute;N'></a>
                </li>
            </security:authorize>
            <security:authorize access="hasAuthority('PERFIL_COB_PRIOCONCEP')">
                <li class="clIMn">
                    <a><input type='button' class='btnTr2 fg-myMenu-indicator' onclick="crearTabNuevo('accionPrioridadPagoConceptos', this.value, AREA.COBRANZA);
                                        return false;" value='PRIORIDAD CONCEPTOS CONVENIO'></a>
                </li>
            </security:authorize>
            <security:authorize access="hasAuthority('PERFIL_COB_GENFACORTADA')">
                <li class="clIMn">
                    <a><input type='button' class='btnTr2 fg-myMenu-indicator' onclick="crearTabNuevo('accionGenerarFacturacionCortada', this.value, AREA.COBRANZA);
                                        return false;" value='GENERAR FACTURACI&Oacute;N CORTADA'></a>
                </li>
            </security:authorize>
            <security:authorize access="hasAuthority('PERFIL_COB_GENERAR_REAPERTURAS_SUMINISTROS')">
                <li class="clSMn">
                    <a>GENERAR REAPERTURAS A SUMINISTROS</a>
                    <ul>
                        <security:authorize access="hasAuthority('PERFIL_COB_REAPERTURAS_SUMINISTROS_CORTADOS_AL_DIA')">    
                            <li class="clIMn">
                                <a><input type='button' class='btnTr2 fg-myMenu-indicator' onclick="crearTabNuevo('accionGenerarReaperturasSuministrosCortadosAlDia', this.value);
                                    return false;" value='REAPERTURAS A SUMINISTROS CORTADOS QUE EST&Aacute;N AL D&Iacute;A'></a>
                            </li>
                        </security:authorize>
                    </ul>
                </li>
            </security:authorize>
            
            <security:authorize access="hasAuthority('PERFIL_COB_REP')">
                <li class="clIMn">
                    <a><input type='button' class='btnTr2 fg-myMenu-indicator' onclick="crearTabNuevo('accionReportesCOB', this.value);
                                        return false;" value='REPORTES COBRANZA'></a>
                </li>
            </security:authorize>
            <security:authorize access="hasAuthority('PERFIL_SIS_CTA_CTE')">    
                <li class="clIMn">
                    <a><input type='button' class='btnTr2 fg-myMenu-indicator' onclick="crearTabNuevo('accionCuentaCorriente', this.value);
                                        return false;" value='CUENTA CORRIENTE'></a>
                </li>
            </security:authorize>
            <security:authorize access="hasAuthority('PERFIL_SIS_CONSULTA_PAGAR_RECIBO_FACTURACION')">
                <li class="clIMn">
                          <a><input type='button' class='btnTr2 fg-myMenu-indicator' onclick="crearTabNuevo('accionConsultaPagarRecibosFacturacionSuministro', this.value);
                          return false;" value='CONSULTA PAGAR RECIBO FACTURACI&Oacute;N'></a>
                </li>
            </security:authorize>
            <security:authorize access="hasAuthority('PERFIL_COB_GENNOTAREGULARIZACIONCONTA')">
                <li class="clIMn">
                    <a><input type='button' class='btnTr2 fg-myMenu-indicator' onclick="crearTabNuevo('accionGenerarNotaRegularizacionContabilidad', this.value);
                                        return false;" value='GENERAR NOTA REGULARIZACI&Oacute;N CONTABILIDAD'></a>
                </li>
            </security:authorize>
            <security:authorize access="hasAuthority('PERFIL_MENSAJERO')">
                <li class="clIMn">
                    <a><input type='button' class='btnTr2 fg-myMenu-indicator' onclick="crearTabNuevo('accionEnviarMensajeUsuario', this.value);
                                        return false;" value='ENVIAR MENSAJE A USUARIO'></a>
                </li>
            </security:authorize >
            <li class="clIMn">
                <a><input type='button' class='btnTr2 fg-myMenu-indicator' onclick="crearTabNuevo('accionAyudaCobranza', this.value);
                                        return false;" value='AYUDA - COBRANZA'></a>
            </li>    
        </ul>

    </li>
</security:authorize>