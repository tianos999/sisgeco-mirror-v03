<%-- 
    Document   : inicial_menu_MAC
    Created on : 25/06/2014, 04:58:57 PM
    Author     : USUARIO
--%>

<%@page contentType="text/html" pageEncoding="windows-1252"%>
<%@taglib prefix="security" uri="http://www.springframework.org/security/tags" %>
<!DOCTYPE html>
<security:authorize access="hasAuthority('PERFIL_MED')">
    <li class="clMn">
        <a id="menuMedicion" >
            <img class="image_tab" src="resources/imagenes/medicion_16x16.png">MEDICI&Oacute;N
        </a>
        <ul>
            <security:authorize access="hasAuthority('PERFIL_MED_SUM')">
                <li class="clSMn">
                    <a>SUMINISTRO</a>
                    <ul>
                        <security:authorize access="hasAuthority('PERFIL_MED_ASISECLEC')">
                            <li class="clIMn">
                                <a><input type='button' class='btnLink txtLabel' onclick="crearTabNuevo('accionSecuenciarSuministros', this.value);
                                        return false;" value='ASIGNAR SECUENCIA DE LECTURA'></a>
                            </li>
                        </security:authorize>
                        <security:authorize access="hasAuthority('PERFIL_MED_ASIRUTLEC')">
                            <li class="clIMn">
                                <a><input type='button' class='btnLink txtLabel' onclick="crearTabNuevo('accionAsignarRutaGrupo', this.value);
                                        return false;" value='ASIGNAR RUTA DE LECTURA A GRUPO'></a>
                            </li>
                        </security:authorize>
                    </ul>
                </li>
            </security:authorize>
            <security:authorize access="hasAuthority('PERFIL_MED_LEC')">
                <li class="clSMn">
                    <a>LECTURAS</a>
                    <ul>
                        <security:authorize access="hasAuthority('PERFIL_MED_GENPADLEC')">
                            <li class="clIMn">
                                <a><input type='button' class='btnLink txtLabel' onclick="crearTabNuevo('accionGenerarPadronLecturas', this.value);
                                        return false;" value='GENERAR PADR&Oacute;N LECTURAS'></a>
                            </li>
                        </security:authorize>
                        <security:authorize access="hasAuthority('PERFIL_MED_EMIPADLEC')">
                            <li class="clIMn">
                                <a><input type='button' class='btnLink txtLabel' onclick="crearTabNuevo('accionEmitirPadronMedicion', this.value);
                                        return false;" value='EMITIR PADR&Oacute;N LECTURAS'></a>
                            </li>
                        </security:authorize>
                        <security:authorize access="hasAuthority('PERFIL_MED_EMIPADLEC_DISPOSITIVOS_RF')">
                            <li class="clIMn">
                                <a><input type='button' class='btnLink txtLabel' onclick="crearTabNuevo('accionEmitirPadronLecturaDispositivosRF', this.value);
                                        return false;" value='EMITIR PADR&Oacute;N LECTURAS PARA DISPOSITIVOS RF'></a>
                            </li>
                        </security:authorize>
                        <security:authorize access="hasAuthority('PERFIL_MED_CARAVALEC')">
                            <li class="clIMn">
                                <a><input type='button' class='btnLink txtLabel' onclick="crearTabNuevo('accionCargarAvanceLecturas', this.value);
                                        return false;" value='PROCESAR AVANCE LECTURAS'></a>
                            </li>
                        </security:authorize>
                        <security:authorize access="hasAuthority('PERFIL_MED_CRILEC')">
                            <li class="clIMn">
                                <a><input type='button' class='btnLink txtLabel' onclick="crearTabNuevo('accionCriticarLecturas', this.value);
                                        return false;" value='CRITICAR LECTURAS'></a>
                            </li>
                        </security:authorize>
                        <security:authorize access="hasAuthority('PERFIL_MED_CONCRILECSECTOR')">
                            <li class="clIMn">
                                <a><input type='button' class='btnLink txtLabel' onclick="crearTabNuevo('accionConsultarCriticasLecturasRutasLectura', this.value);
                                        return false;" value='CONSULTAR CR&Iacute;TICAS DE LECTURAS'></a>
                            </li>
                        </security:authorize>
                        <security:authorize access="hasAuthority('PERFIL_MED_CONSEGCRILECTURASSUMINISTRO')">
                            <li class="clIMn">
                                <a><input type='button' class='btnLink txtLabel' onclick="crearTabNuevo('accionSeguimientoCriticasLecturasSuministro', this.value);
                                        return false;" value='SEGUIMIENTO CR&Iacute;TICAS DE LECTURAS'></a>
                            </li>
                        </security:authorize>
                        <security:authorize access="hasAuthority('PERFIL_MED_LEVCRIIND')">
                            <li class="clIMn">
                                <a><input type='button' class='btnLink txtLabel' onclick="crearTabNuevo('accionLevantarCriticas', this.value);
                                        return false;" value='LEVANTAR CR&Iacute;TICA INDIVIDUAL'></a>
                            </li>
                        </security:authorize>
                        <security:authorize access="hasAuthority('PERFIL_MED_LEVCRIMAS')">
                            <li class="clIMn">
                                <a><input type='button' class='btnLink txtLabel' onclick="crearTabNuevo('accionLevantarCriticasMasivo', this.value);
                                        return false;" value='LEVANTAR CR&Iacute;TICA MASIVO'></a>
                            </li>
                        </security:authorize>
                        <security:authorize access="hasAuthority('PERFIL_MED_CORREGIRLECTURAORIGENPADRON')">
                            <li class="clIMn">
                                <a><input type='button' class='btnLink txtLabel' onclick="crearTabNuevo('accionCorregirLecturasOrigenPadron', this.value);
                                    return false;" value='CORREGIR LECTURA ORIGEN PADR&Oacute;N DE LECTURAS'></a>
                            </li>
                        </security:authorize>
                        <security:authorize access="hasAuthority('PERFIL_MED_INGRESARLECTURASUMINISTRO')">
                            <li class="clIMn">
                                <a><input type='button' class='btnLink txtLabel' onclick="crearTabNuevo('accionIngresarLecturaSuministro', this.value);
                                    return false;" value='INGRESAR LECTURA A SUMINISTRO'></a>
                            </li>
                        </security:authorize>
                        <security:authorize access="hasAuthority('PERFIL_MED_CIERUT')">
                            <li class="clIMn">
                                <a><input type='button' class='btnLink txtLabel' onclick="crearTabNuevo('accionCerrarRutasLectura', this.value);
                                        return false;" value='CIERRE DE RUTAS DE LECTURA'></a>
                            </li>
                        </security:authorize>
                    </ul>
                </li>
            </security:authorize>
            <security:authorize access="hasAuthority('PERFIL_MED_CIC')">
                <li class="clSMn">
                    <a>CICLOS</a>
                    <ul>
                        <security:authorize access="hasAuthority('PERFIL_MED_CIECICMED')">
                            <li class="clIMn"><a><input type='button' class='btnLink txtLabel' onclick="crearTabNuevo('accionCerrarCicloMedicion', this.value);
                                        return false;" value='CIERRE DE CICLO MEDICI&Oacute;N'></a></li>
                                </security:authorize>
                    </ul>
                </li>
            </security:authorize>
            <security:authorize access="hasAuthority('PERFIL_MED_CON')">
                <li class="clSMn">
                    <a>CONSUMOS</a>
                    <ul>
                        <security:authorize access="hasAuthority('PERFIL_MED_GENPRECON')">
                            <li class="clIMn">
                                <a><input type='button' class='btnLink txtLabel' onclick="crearTabNuevo('accionGenerarPreConsumos', this.value);
                                        return false;" value='GENERACI&Oacute;N DE PRECONSUMOS'></a>
                            </li>
                        </security:authorize>
                        <security:authorize access="hasAuthority('PERFIL_MED_GENCON')">
                            <li class="clIMn">
                                <a><input type='button' class='btnLink txtLabel' onclick="crearTabNuevo('accionGenerarConsumos', this.value);
                                        return false;" value='GENERACI&Oacute;N DE CONSUMOS'></a>
                            </li>
                        </security:authorize>
                        <security:authorize access="hasAuthority('PERFIL_MED_CONCON')">
                            <li class="clIMn">
                                <a><input type='button' class='btnLink txtLabel' onclick="crearTabNuevo('accionConsultarConsumos', this.value);
                                        return false;" value='CONSULTAR CONSUMOS'></a>
                            </li>
                        </security:authorize>
                        <security:authorize access="hasAuthority('PERFIL_MED_AVICONELE')">
                            <li class="clIMn">
                                <a><input type='button' class='btnLink txtLabel' onclick="crearTabNuevo('accionConsultarConsumosElevados', this.value);
                                        return false;" value='AVISO CONSUMOS ELEVADOS'></a>
                            </li>
                        </security:authorize>
                    </ul>
                </li>
            </security:authorize>
            <security:authorize access="hasAuthority('PERFIL_MED_CON_ATI')">
                <li class="clSMn">
                    <a>CONSUMOS AT&Iacute;PICOS</a>
                    <ul>
                        <security:authorize access="hasAuthority('PERFIL_MED_CON_ATI_DETERMINAR')">
                            <li class="clIMn">
                                <a><input type='button' class='btnLink txtLabel' onclick="crearTabNuevo('accionDeterminarConsumosAtipico', this.value);
                                    return false;" value='GENERAR LISTA LECTURAS AT&Iacute;PICAS'></a>
                            </li>
                        </security:authorize>
                        <security:authorize access="hasAuthority('PERFIL_MED_CON_ATI_GENERAR')">
                            <li class="clIMn">
                                <a><input type='button' class='btnLink txtLabel' onclick="crearTabNuevo('accionGenerarInformeAtipicoMedicion', this.value, AREA.MEDICION);
                                return false;" value='REGISTRAR IDENTIFICACI&Oacute;N E INVESTIGACI&Oacute;N'></a>
                            </li>
                        </security:authorize>
                        <security:authorize access="hasAuthority('PERFIL_MAC_REGISTRAR_NOTIFICACION')">
                            <li class="clIMn">
                                <a><input type='button' class='btnLink txtLabel' onclick="crearTabNuevo('accionRegistrarNotificacion', this.value);
                                return false;" value='REGISTRAR NOTIFICACIÓN'></a>
                            </li>
                        </security:authorize>
                        <security:authorize access="hasAuthority('PERFIL_MED_CON_ATI_INSPECCION')">
                            <li class="clIMn">
                                <a><input type='button' class='btnLink txtLabel' onclick="crearTabNuevo('accionRegistrarInspeccionConsumoAtipico', this.value, AREA.MEDICION);
                                    return false;" value='REGISTRAR INSPECCIONES'></a>
                            </li>
                        </security:authorize>
                        <security:authorize access="hasAuthority('PERFIL_MED_CON_ATI_DECISION')">
                            <li class="clIMn">
                                <a><input type='button' class='btnLink txtLabel' onclick="crearTabNuevo('accionRegistrarDecisionConsumoAtipico', this.value, AREA.MEDICION);
                                    return false;" value='REGISTRAR DECISI&Oacute;N'></a>
                            </li>
                        </security:authorize>
                    </ul>
                </li>
            </security:authorize>
            <security:authorize access="hasAuthority('PERFIL_MED_INS')">
                <li class="clSMn">
                    <a>INSPECCIONES</a>
                    <ul>
                        <security:authorize access="hasAuthority('PERFIL_MED_REGRESINS')">
                            <li class="clIMn"><a><input type='button' class='btnLink txtLabel' onclick="crearTabNuevo('accionRegistrarResultadoInspeccion', this.value);
                                        return false;" value='REGISTRAR RESULTADO DE INSPECCI&Oacute;N'></a></li>
                         </security:authorize>
                    </ul>
                </li>
            </security:authorize>
            <security:authorize access="hasAuthority('PERFIL_MED_VOLPRO')">
                <li class="clSMn">
                    <a>VOLUMEN PROMEDIO</a>
                    <ul>
                        <security:authorize access="hasAuthority('PERFIL_MED_ASIG_VOLUMEN_SUMINISTRO')">
                            <li class="clIMn"><a><input type='button' class='btnLink txtLabel' onclick="crearTabNuevo('accionAsignarVolumenSuministro', this.value);
                                        return false;" value='ASIGNAR VOLUMEN PROMEDIO A SUMINISTRO'></a></li>
                        </security:authorize>
                        <security:authorize access="hasAuthority('PERFIL_MED_ASIG_VOLUMEN_DESAGUESUMINISTROFUENTEPROPIA')">
                            <li class="clIMn"><a><input type='button' class='btnLink txtLabel' onclick="crearTabNuevo('accionAsignarVolumenDesagueSuministroFuentePropia', this.value);
                                return false;" value='ASIGNAR VOLUMEN DESAG&Uuml;E A SUMINISTRO FUENTE PROPIA'></a></li>
                        </security:authorize>
                    </ul>
                </li>
            </security:authorize>
            <security:authorize access="hasAuthority('PERFIL_MED_INGSOL')">
                <li class="clSMn">
                    <a>SOLICITUDES DE SERVICIO</a>
                    <ul>
                        <security:authorize access="hasAuthority('PERFIL_MED_REPROCGINT')">
                            <li class="clIMn">
                                <a><input type='button' class='btnLink txtLabel' onclick="crearTabNuevo('accionIngresarSolicitudServicioUnicoSSRIP_MED', this.value);
                                        return false;" value='REGULARIZACI&Oacute;N INTERNA DE MEDICI&Oacute;N'></a>
                            </li>
                        </security:authorize>
                        <security:authorize access="hasAuthority('PERFIL_MED_SOLRECCONINDAGU')">
                            <li class="clIMn">
                                <a><input type='button' class='btnLink txtLabel' onclick="crearTabNuevo('accionIngresarSolicitudServicioUnicoSSRCIA', this.value);
                                        return false;" value='RECUPERO POR CONSUMO INDEBIDO DE AGUA'></a>
                            </li>
                        </security:authorize>                                                         
                    </ul>
                </li>
            </security:authorize>     
            <security:authorize access="hasAuthority('PERFIL_MED_ADMSOL')">
                <li class="clSMn">
                    <a>SOLICITUDES</a>
                    <ul>
                        <security:authorize access="hasAuthority('PERFIL_MED_SOLPEN')">
                            <li class="clIMn">
                                <a><input type='button' class='btnLink txtLabel' onclick="crearTabNuevo('accionMonitorearAvanceSolicitudes', this.value, AREA.MEDICION);
                                        return false;" value='MONITOREAR AVANCE DE SOLICITUDES'></a>
                            </li>
                        </security:authorize>
                        <security:authorize access="hasAuthority('PERFIL_MED_ATESOL')">
                            <li class="clIMn">
                                <a><input type='button' class='btnLink txtLabel' onclick="crearTabNuevo('accionDerivarSolicitudes', this.value, AREA.MEDICION);
                                        return false;" value='DERIVAR SOLICITUDES'></a>
                            </li>
                        </security:authorize>
                    </ul>
                </li>
            </security:authorize>
            <security:authorize access="hasAuthority('PERFIL_MED_ADMREC')">
                <li class="clSMn">
                    <a>RECLAMOS, RECONSID., APELACIONES</a>
                    <ul>
                        <security:authorize access="hasAuthority('PERFIL_MED_CONSEGREC')">
                            <li class="clIMn">
                                <a><input type='button' class='btnLink txtLabel' onclick="crearTabNuevo('accionSeguimientoReclamos', this.value);
                                        return false;" value='SEGUIMIENTO DE RECLAMOS'></a>
                            </li>
                        </security:authorize>
                        <security:authorize access="hasAuthority('PERFIL_MED_ATEREC')">
                            <li class="clIMn">
                                <a><input type='button' class='btnLink txtLabel' onclick="crearTabNuevo('accionDerivarReclamos', this.value, AREA.MEDICION);
                                        return false;" value='DERIVAR RECLAMOS'></a>
                            </li>
                        </security:authorize>
                        <security:authorize access="hasAuthority('PERFIL_MED_CONSEGRECREC')">
                            <li class="clIMn">
                                <a><input type='button' class='btnLink txtLabel' onclick="crearTabNuevo('accionSeguimientoRecursoReconsideracion', this.value);
                                        return false;" value='SEGUIMIENTO DE RECONSIDERACION'></a>
                            </li>
                        </security:authorize>
                        <security:authorize access="hasAuthority('PERFIL_MED_ATERECREC')">
                            <li class="clIMn">
                                <a><input type='button' class='btnLink txtLabel' onclick="crearTabNuevo('accionDerivarRecursoReconsideracion', this.value, AREA.MEDICION);
                                        return false;" value='DERIVAR RECONSIDERACION'></a>
                            </li>
                        </security:authorize>
                        <security:authorize access="hasAuthority('PERFIL_MED_CONSEGAPE')">
                            <li class="clIMn">
                                <a><input type='button' class='btnLink txtLabel' onclick="crearTabNuevo('accionSeguimientoRecursoApelacion', this.value);
                                        return false;" value='SEGUIMIENTO DE APELACION'></a>
                            </li>
                        </security:authorize>
                        <security:authorize access="hasAuthority('PERFIL_MED_ATERECAPE')">
                            <li class="clIMn">
                                <a><input type='button' class='btnLink txtLabel' onclick="crearTabNuevo('accionDerivarRecursoApelacion',this.value, AREA.MEDICION);return false;" value='DERIVAR APELACION'></a>
                            </li>
                        </security:authorize>
                        <security:authorize access="hasAuthority('PERFIL_MED_MONAVAREC')">
                            <li class="clIMn">
                                <a><input type='button' class='btnLink txtLabel' onclick="crearTabNuevo('accionMonitorearAvanceReclamos', this.value, AREA.MEDICION);
                                        return false;" value='MONITOREAR AVANCE DE RECLAMOS'></a>
                            </li>
                        </security:authorize>
                    </ul>
                </li>
            </security:authorize>
            <security:authorize access="hasAuthority('PERFIL_MED_ADMSOLATEPRO')">
                <li class="clSMn">
                    <a>PROBLEMAS</a>
                    <ul>
                        <security:authorize access="hasAuthority('PERFIL_MED_CONSEGPRO')">
                            <li class="clIMn">
                                <a><input type='button' class='btnLink txtLabel' onclick="crearTabNuevo('accionSeguimientoProblemas', this.value);
                                        return false;" value='SEGUIMIENTO DE PROBLEMAS'></a>
                            </li>
                        </security:authorize>
                        <security:authorize access="hasAuthority('PERFIL_MED_ATEPRO')">
                            <li class="clIMn">
                                <a><input type='button' class='btnLink txtLabel' onclick="crearTabNuevo('accionDerivarProblemas', this.value, AREA.MEDICION);
                                        return false;" value='DERIVAR PROBLEMAS'></a>
                            </li>
                        </security:authorize>
                    </ul>
                </li>
            </security:authorize>
            <security:authorize access="hasAuthority('PERFIL_MED_PM')">
                <li class="clSMn">
                    <a>PUNTOS DE MUESTREO</a>
                    <ul>
                        <security:authorize access="hasAuthority('PERFIL_MED_PRECON')">
                            <li class="clIMn"><a><input type='button' class='btnLink txtLabel' onclick="crearTabNuevo('accionRegistroPresionContinuidad', this.value);
                                        return false;" value='REGISTRO DE PRESI&Oacute;N Y CONTINUIDAD'></a></li>
                                </security:authorize>
                    </ul>
                </li>
            </security:authorize>    
            <security:authorize access="hasAuthority('PERFIL_MED_APP_MOVIL')">
                <li class="clSMn">
                    <a>APP MOVIL</a>
                    <ul>
                        <security:authorize access="hasAuthority('PERFIL_MED_APP_MOVIL_GESTIONAR_PADRON_SUMINISTROS_TOMA_LECTURA')">
                            <li class="clIMn"><a><input type='button' class='btnLink txtLabel' onclick="crearTabNuevo('accionGestinarPadronSuministrosTomaLectura', this.value);
                                        return false;" value='GESTIONAR PADRON SUMINISTROS A TOMAR LECTURA'></a></li>
                        </security:authorize>
                        <security:authorize access="hasAuthority('PERFIL_MED_APP_MOVIL_MONITOREAR_TOMA_LECTURAS')">
                            <li class="clIMn"><a><input type='button' class='btnLink txtLabel' onclick="crearTabNuevo('accionMonitoearTomaLecturas', this.value);
                                        return false;" value='MONITOREAR TOMA DE LECTURAS'></a></li>
                        </security:authorize>
                    </ul>
                </li>
            </security:authorize>    
            <security:authorize access="hasAuthority('PERFIL_MED_MANTAB')">
                <li class="clSMn">
                    <a>MANTENIMIENTO DE TABLAS</a>
                    <ul>
                        <security:authorize access="hasAuthority('PERFIL_MED_MANTABTIP')">
                            <li class="clIMn"><a><input type='button' class='btnLink txtLabel' onclick="crearTabNuevo('accionMantenimientoTablas', this.value, AREA.MEDICION);
                                        return false;" value='MANT. DE TABLAS TIPO'></a></li>
                                </security:authorize>
                                <security:authorize access="hasAuthority('PERFIL_MED_MANTRUTLEC')">
                            <li class="clIMn"><a><input type='button' class='btnLink txtLabel' onclick="crearTabNuevo('accionMantenimientoRutasLecturas', this.value, AREA.COBRANZA);
                                        return false;" value='MANT. DE RUTAS LECTURAS'></a></li>
                                </security:authorize>     
                                <security:authorize access="hasAuthority('PERFIL_MED_MANTCICLOMED')">
                            <li class="clIMn"><a><input type='button' class='btnLink txtLabel' onclick="crearTabNuevo('accionMantenimientoTablaCicloMedi', this.value);
                                        return false;" value='MANT. DE CICLOS MEDICI&Oacute;N'></a></li>
                                </security:authorize>
                                <security:authorize access="hasAuthority('PERFIL_MED_MANPARCRI')">
                            <li class="clIMn"><a><input type='button' class='btnLink txtLabel' onclick="crearTabNuevo('accionMantenimientoTablaParametrosCriticas', this.value);
                                        return false;" value='MANT. DE PAR&Aacute;METROS CR&Iacute;TICAS'></a></li>
                                </security:authorize>       
                                <security:authorize access="hasAuthority('PERFIL_MED_MANTABPARA')"> 
                            <li class="clIMn"><a><input type='button' class='btnLink txtLabel' onclick="crearTabNuevo('accionMantenimientoParametros', this.value, AREA.MEDICION);
                                        return false;" value='MANT. DE PAR&Aacute;METROS'></a></li>
                                </security:authorize>
                    </ul>
                </li>
            </security:authorize>
            <!--security:authorize access="hasRole('PERFIL_MED_GENCARTRA')">
                <li class="clIMn">
                    <a><input type='button' class='btnTr2 fg-myMenu-indicator' onclick="crearTabNuevo('accionGenerarCargaMedicion',this.value);return false;" value='GENERAR CARGA DE TRABAJO'></a>
                </li>
            /security:authorize--> 
            <security:authorize access="hasAuthority('PERFIL_MED_GESTION_MEDICION')">
                <li class="clIMn">
                    <a><input type='button' class='btnTr2 fg-myMenu-indicator' onclick="crearTabNuevo('accionGestionMedicion', this.value, AREA.COBRANZA);
                                        return false;" value='GESTI&Oacute;N MEDICI&Oacute;N'></a>
                </li>
            </security:authorize>
            <security:authorize access="hasAuthority('PERFIL_COB_CORTAR_ACTIVAR_TOMA_LECTURA')">
                <li class="clIMn">
                    <a><input type='button' class='btnTr2 fg-myMenu-indicator' onclick="crearTabNuevo('accionCortarActivarTomaLectura', this.value, AREA.COBRANZA);
                                        return false;" value='CORTAR/ACTIVAR TOMA LECTURA'></a>
                </li>
            </security:authorize>
            <security:authorize access="hasAuthority('PERFIL_MED_ASIGPARCRI')">
                <li class="clIMn">
                    <a><input type='button' class='btnTr2 fg-myMenu-indicator' onclick="crearTabNuevo('accionAsignarParametrosCritica', this.value);
                                        return false;" value='ASIGNAR PARAMETRO CR&Iacute;TICA'></a>
                </li>
            </security:authorize>
            <security:authorize access="hasAuthority('PERFIL_MED_REP')">
                <li class="clIMn">
                    <a><input type='button' class='btnTr2 fg-myMenu-indicator' onclick="crearTabNuevo('accionReportesMedicion', this.value);
                                        return false;" value='REPORTES MEDICI&Oacute;N'></a>
                </li>
            </security:authorize>            
            <security:authorize access="hasAuthority('PERFIL_SIS_CTA_CTE')">    
                <li class="clIMn">
                    <a><input type='button' class='btnTr2 fg-myMenu-indicator' onclick="crearTabNuevo('accionCuentaCorriente', this.value);
                                        return false;" value='CUENTA CORRIENTE'></a>
                </li>
            </security:authorize>
            <security:authorize access="hasAuthority('PERFIL_MENSAJERO')">
                <li class="clIMn">
                    <a><input type='button' class='btnTr2 fg-myMenu-indicator' onclick="crearTabNuevo('accionEnviarMensajeUsuario', this.value);
                                        return false;" value='ENVIAR MENSAJE A USUARIO'></a>
                </li>
            </security:authorize >
            <li class="clSMn">
                <a>AYUDA - MEDICI&Oacute;N</a>
                <ul>
                    <li class="clIMn">
                        <a><input type='button' class='btnLink txtLabel' onclick="crearTabNuevo('accionConsultarCodLect', this.value);
                                        return false;" value='C&Oacute;DIGOS DE LECTURA'></a>
                    </li>
                    <li class="clIMn">
                        <a><input type='button' class='btnLink txtLabel' onclick="crearTabNuevo('accionConsultarCodCritica', this.value);
                                        return false;" value='C&Oacute;DIGOS DE CR&Iacute;TICA'></a>
                    </li>
                    <li class="clIMn">
                        <a><input type='button' class='btnLink txtLabel' onclick="crearTabNuevo('accionAyudaMedicion', this.value);
                                        return false;" value='TUTORIALES'></a>
                    </li>
                </ul>
            </li>
        </ul>

    </li>
</security:authorize>