<%-- 
    Document   : inicial_menu_MAC
    Created on : 25/06/2014, 04:58:57 PM
    Author     : USUARIO
--%>

<%@page contentType="text/html" pageEncoding="windows-1252"%>
<%@taglib prefix="security" uri="http://www.springframework.org/security/tags" %>
<!DOCTYPE html>
<security:authorize access="hasAuthority('PERFIL_CAT')">
    <li class="clMn">
        <a id="menuCatastro">
            <img class="image_tab" src="resources/imagenes/casa_16x16.png">CATASTRO
        </a>
        <ul>
            <security:authorize access="hasAnyAuthority('PERFIL_CAT_ADMFAC')">
                <li class="clSMn">
                    <a>ADMINISTRAR FACTIBILIDAD</a>
                    <ul><security:authorize access="hasAnyAuthority('PERFIL_CAT_EMITFORFAC')">
                            <li class="clIMn">
                                <a><input type='button' class='btnLink txtLabel' onclick="crearTabNuevo('accionEmitirFormatoFactibilidad', this.value, AREA.CATASTRO); return false;" value='EMITIR FORMATO FACTIBILIDAD'></a>
                            </li>
                        </security:authorize>
                        <security:authorize access="hasAnyAuthority('PERFIL_CAT_REGFACPRE')">
                            <li class="clIMn">
                                <a><input type='button' class='btnLink txtLabel' onclick="crearTabNuevo('accionAsignarFactibilidadAPredio', this.value, AREA.CATASTRO); return false;" value='ASIGNAR FACTIBILIDAD A PREDIO'></a>
                            </li>
                        </security:authorize>
                        <security:authorize access="hasAnyAuthority('PERFIL_CAT_AUTORIZAR_ANULACION_FACTIBILIDAD')">
                            <li class="clIMn">
                                <a><input type='button' class='btnLink txtLabel' onclick="crearTabNuevo('accionAutorizarAnulacionFactibilidad', this.value, AREA.CATASTRO); return false;" value='AUTORIZAR ANULACI&Oacute;N DE FACTIBILIDAD'></a>
                            </li>
                        </security:authorize>
                        <security:authorize access="hasAnyAuthority('PERFIL_CAT_ANULAR_FACTIBILIDAD')">
                            <li class="clIMn">
                                <a><input type='button' class='btnLink txtLabel' onclick="crearTabNuevo('accionAnularFactibilidad', this.value, AREA.CATASTRO); return false;" value='ANULAR FACTIBILIDAD'></a>
                            </li>
                        </security:authorize>
                    </ul>
                </li>
            </security:authorize>
            <security:authorize access="hasAuthority('PERFIL_CAT_ADMPRE')">
                <li class="clSMn">
                    <a>ADMINISTRAR PREDIOS</a>
                    <ul>
                        <security:authorize access="hasAuthority('PERFIL_CAT_REGPRE')">
                            <li class="clIMn">
                                <a><input type='button' class='btnLink txtLabel' onclick="crearTabNuevo('accionRegistrarPredioInicial', this.value); return false;" value='REGISTRAR PREDIO'></a>
                            </li>
                        </security:authorize>
                        <security:authorize access="hasAuthority('PERFIL_CAT_ACTPRE')">
                            <li class="clIMn">
                                <a><input type='button' class='btnLink txtLabel' onclick="crearTabNuevo('accionAdministrarPredio', this.value); return false;" value='ACTUALIZAR PREDIO'></a>
                            </li>
                        </security:authorize>
                        <security:authorize access="hasAuthority('PERFIL_CAT_ACTCODCAT')">
                            <li class="clIMn">
                                <a><input type='button' class='btnLink txtLabel' onclick="crearTabNuevo('accionCambiarCodigoCatastral', this.value); return false;" value='CAMBIAR C&Oacute;DIGO CATASTRAL'></a>
                            </li>
                        </security:authorize>
                    </ul>
                </li>
            </security:authorize>
            <security:authorize access="hasAnyAuthority('PERFIL_CAT_ADMSUM')">
                <li class="clSMn">
                    <a>ADMINISTRAR SUMINISTROS</a>
                    <ul>
                        <security:authorize access="hasAuthority('PERFIL_CAT_REGSUM')">
                            <li class="clIMn">
                                <a><input type='button' class='btnLink txtLabel' onclick="crearTabNuevo('accionRegistrarSuministros', this.value); return false;" value='REGISTRAR NUEVO SUMINISTRO'></a>
                            </li>
                        </security:authorize>
                        <security:authorize access="hasAuthority('PERFIL_CAT_REGSUM')">
                            <li class="clIMn">
                                <a><input type='button' class='btnLink txtLabel' onclick="crearTabNuevo('accionRegistrarSuministroReclamo', this.value); return false;" value='REGISTRAR NUEVO SUMINISTRO POR RECLAMO'></a>
                            </li>
                        </security:authorize>
                        <security:authorize access="hasAnyAuthority('PERFIL_CAT_ADMCON','PERFIL_CAT_MODCONFISSUM')">
                            <li class="clIMn">
                                <a><input type='button' class='btnLink txtLabel' onclick="crearTabNuevo('accionAdministrarAguaDesague', this.value); return false;" value='ADMINISTRAR CONEXIONES FISICAS'></a>
                            </li>
                        </security:authorize>
                        <security:authorize access="hasAuthority('PERFIL_CAT_ADMUNIUSO')">
                            <li class="clIMn">
                                <a><input type='button' class='btnLink txtLabel' onclick="crearTabNuevo('accionAdministrarUnidadUso', this.value); return false;" value='ADMINISTRAR UNIDADES DE USO'></a>
                            </li>
                        </security:authorize>
                        <security:authorize access="hasAnyAuthority('PERFIL_CAT_ADMUSUSUM','PERFIL_CAT_REGRESSUM')">
                            <li class="clIMn">
                                <a><input type='button' class='btnLink txtLabel' onclick="crearTabNuevo('accionAdministrarSumiUsuario', this.value); return false;" value='ADMINISTRAR RESPONSABLES'></a>
                            </li>
                        </security:authorize>
                        <security:authorize access="hasAuthority('PERFIL_CAT_ADMCICSUM')">
                            <li class="clIMn">
                                <a><input type='button' class='btnLink txtLabel' onclick="crearTabNuevo('accionCambiarCicloSuministro', this.value); return false;" value='ASIGNAR CICLO'></a>
                            </li>
                        </security:authorize>
                        <security:authorize access="hasAuthority('PERFIL_CAT_SECSUM')">
                            <li class="clIMn">
                                <a><input type='button' class='btnLink txtLabel' onclick="crearTabNuevo('accionSecuenciaRepartoSuministro', this.value);
                                        return false;" value='ASIGNAR SECUENCIA DE REPARTO'></a>
                            </li>
                        </security:authorize>
                        <security:authorize access="hasAuthority('PERFIL_CAT_ASIGRUIND')">
                            <li class="clIMn">
                                <a><input type='button' class='btnLink txtLabel' onclick="crearTabNuevo('accionAsignarGrupoIndividual', this.value);
                                        return false;" value='ASIGNAR GRUPO INDIVIDUAL'></a>
                            </li>
                        </security:authorize>
                        <security:authorize access="hasAuthority('PERFIL_CAT_ASIGRUMAS')">
                            <li class="clIMn">
                                <a><input type='button' class='btnLink txtLabel' onclick="crearTabNuevo('accionAsignarGrupoMasivo', this.value);
                                        return false;" value='ASIGNAR GRUPO MASIVO'></a>
                            </li>
                        </security:authorize>
                        <security:authorize access="hasAuthority('PERFIL_CAT_ADMSERSUM')">
                            <li class="clIMn">
                                <a><input type='button' class='btnLink txtLabel' onclick="crearTabNuevo('accionAdministrarServSuministro', this.value);
                                        return false;" value='AGREGAR SERVICIO A SUMINISTRO'></a>
                            </li>
                        </security:authorize>
                        <security:authorize access="hasAuthority('PERFIL_CAT_ANUSUM')">
                            <li class="clIMn">
                                <a><input type='button' class='btnLink txtLabel' onclick="crearTabNuevo('accionAnularSuministro', this.value);
                                        return false;" value='ANULAR SUMINISTRO'></a>
                            </li>
                        </security:authorize>
                        <security:authorize access="hasAuthority('PERFIL_CAT_ACTSUMANU')">
                            <li class="clIMn">
                                <a><input type='button' class='btnLink txtLabel' onclick="crearTabNuevo('accionActivarSuministro', this.value);
                                        return false;" value='REACTIVAR SUMINISTRO ANULADO'></a>
                            </li>
                        </security:authorize>
                        <security:authorize access="hasAuthority('PERFIL_CAT_SUMISINSECUENCIAREPARTO')">
                            <li class="clIMn">
                                <a><input type='button' class='btnLink txtLabel' onclick="crearTabNuevo('accionSuministrosSinSecuenciaReparto', this.value);
                                        return false;" value='SUMINISTROS SIN SECUENCIA DE REPARTO'></a>
                            </li>
                        </security:authorize>
                        <%--
                        <security:authorize access="hasAuthority('PERFIL_CAT_EMINSVMA')">
                            <li class="clIMn">
                                <a><input type='button' class='btnLink txtLabel' onclick="crearTabNuevo('accionEmitirInspeccionVMA', this.value);
                                        return false;" value='EMITIR INSPECCI&Oacute;N VMA'></a>
                            </li>
                        </security:authorize>
                        <security:authorize access="hasAuthority('PERFIL_CAT_REGVMADESIND')">
                            <li class="clIMn">
                                <a><input type='button' class='btnLink txtLabel' onclick="crearTabNuevo('accionAdministrarDesaIndusSuministro', this.value);
                                        return false;" value='REGISTRAR VMA DE DESAG&Uuml;E INDUSTRIAL'></a>
                            </li>
                        </security:authorize>
                        <security:authorize access="hasAuthority('PERFIL_CAT_RECDESINDNOFAC')">
                            <li class="clIMn">
                                <a><input type='button' class='btnLink txtLabel' onclick="crearTabNuevo('accionRecuperoDesIndNoFacturado', this.value);
                                    return false;" value='RECUPERO DESAG&Uuml;E INDUSTRIAL NO FACTURADO'></a>
                            </li>
                        </security:authorize>
                        --%>
                        <security:authorize access="hasAuthority('PERFIL_CAT_ADMINISTRAR_ESTABLECIMIENTO_SUMINISTRO')">
                            <li class="clIMn">
                                <a><input type='button' class='btnLink txtLabel' onclick="crearTabNuevo('accionAdministrarClienteRucEstablecimeinto', this.value);
                                    return false;" value='ADMINISTRAR ESTABLECIMIENTO DE SUMINISTRO'></a>
                            </li>
                        </security:authorize>
                        <security:authorize access="hasAuthority('PERFIL_CAT_ADM_FIC_CAT')">
                            <li class="clIMn">
                                <a><input type='button' class='btnLink txtLabel' onclick="crearTabNuevo('accionAdministrarFichaCatastral', 'FICHAS CATASTRALES');
                                    return false;" value='ADMINISTRAR FICHAS CATASTRALES'></a>
                            </li>
                        </security:authorize>
                        <security:authorize access="hasAuthority('PERFIL_CAT_ACT_DIR_REP')">
                            <li class="clIMn">
                                <a><input type='button' class='btnLink txtLabel' onclick="crearTabNuevo('accionActualizarDireccionReparto', 'ACTUALIZAR DIRECCI\xD3N REPARTO');
                                    return false;" value='ACTUALIZAR DIRECCI&Oacute;N DE REPARTO'></a>
                            </li>
                        </security:authorize>
                        <security:authorize access="hasAuthority('PERFIL_CAT_ACT_TITULAR_SUMINISTRO')">
                            <li class="clIMn">
                                <a><input type='button' class='btnLink txtLabel' onclick="crearTabNuevo('accionCambiarTitularSuministro', 'CAMBIAR TITULAR SUMINISTRO CORR.PRO.DIS A DNI/RUC');
                                    return false;" value='CAMBIAR TITULAR SUMINISTRO CORRE.PRO-DIS A DNI/RUC'></a>
                            </li>
                        </security:authorize>
                        <security:authorize access="hasAuthority('PERFIL_CAT_MAN_SUMINISTRO_SUBSIDIADO')">
                            <li class="clIMn">
                                <a><input type='button' class='btnLink txtLabel' onclick="crearTabNuevo('accionAdministrarSuministroSubsidiadoDetalle', this.value, AREA.CATASTRO);
                                    return false;" value='MANTENIMIENTO SUMINISTRO SUBSIDIADO'></a>
                            </li>
                        </security:authorize>   
                         <security:authorize access="hasAuthority('PERFIL_CAT_ANULAR_SUMINISTRO_SUBSIDIADO')">
                            <li class="clIMn">
                                <a><input type='button' class='btnLink txtLabel' onclick="crearTabNuevo('accionAnularSuministroSubsidiado', this.value, AREA.CATASTRO);
                                    return false;" value='ANULAR SUMINISTRO SUBSIDIADO'></a>
                            </li>
                        </security:authorize>  
                    </ul>
                </li>
            </security:authorize>
            <security:authorize access="hasAuthority('PERFIL_CAT_ADMDOC')">
                <li class="clSMn">
                    <a>DOCUMENTOS ADJUNTOS</a>
                    <ul>
                        <security:authorize access="hasAuthority('PERFIL_CAT_DOCADJ')">
                            <li class="clIMn">
                                <a><input type='button' class='btnLink txtLabel' onclick="crearTabNuevo('accionDocAdjuntos', this.value);
                                        return false;" value='ADJUNTAR DOCUMENTOS'></a>
                            </li>
                        </security:authorize>
                        <security:authorize access="hasAuthority('PERFIL_CAT_DESDOC')">
                            <li class="clIMn">
                                <a><input type='button' class='btnLink txtLabel' onclick="crearTabNuevo('accionBajarDocAdjuntos', this.value);
                                        return false;" value='DESCARGAR DOCUMENTOS'></a>
                            </li>
                        </security:authorize>
                    </ul>
                </li>
            </security:authorize>
            <security:authorize access="hasAuthority('PERFIL_CAT_INGSOL')">
                <li class="clSMn">
                    <a>SOLICITUDES DE SERVICIO</a>
                    <ul>
                        <security:authorize access="hasAuthority('PERFIL_CAT_REPROCGINT')">
                            <li class="clIMn">
                                <a><input type='button' class='btnLink txtLabel' onclick="crearTabNuevo('accionIngresarSolicitudServicioUnicoSSRIP_CAT', this.value);
                                        return false;" value='REGULARIZACI&Oacute;N INTERNA DE CATASTRO'></a>
                            </li>
                        </security:authorize>    
                        <security:authorize access="hasAuthority('PERFIL_CAT_SOLRECCONINDAGU')">
                            <li class="clIMn">
                                <a><input type='button' class='btnLink txtLabel' onclick="crearTabNuevo('accionIngresarSolicitudServicioUnicoSSRCIA', this.value);
                                        return false;" value='RECUPERO POR CONSUMO INDEBIDO DE AGUA'></a>
                            </li>
                        </security:authorize>
                        <security:authorize access="hasAuthority('PERFIL_CAT_SOLRECUSUNOT')">
                            <li class="clIMn">
                                <a><input type='button' class='btnLink txtLabel' onclick="crearTabNuevo('accionIngresarSolicitudServicioUnicoSSRUN', this.value);
                                        return false;" value='RECUPERO DE USUARIOS NOTIFICADOS'></a>
                            </li>
                        </security:authorize>
                        <security:authorize access="hasAuthority('PERFIL_CAT_SOLINCMASIVA')">
                            <li class="clIMn">
                                <a><input type='button' class='btnLink txtLabel' onclick="crearTabNuevo('accionIngresarSolicitudServicioUnicoICM', this.value);
                                        return false;" value='INCORPORACI&Oacute;N DE CONEXI&Oacute;N MASIVA'></a>
                            </li>
                        </security:authorize>
                    </ul>
                </li>
            </security:authorize>    
            <security:authorize access="hasAuthority('PERFIL_CAT_ADMSOL')">
                <li class="clSMn">
                    <a>SOLICITUDES</a>
                    <ul>
                        <security:authorize access="hasAnyAuthority('PERFIL_CAT_CONSOL','PERFIL_CAT_ATESOL')">
                            <li class="clIMn">
                                <a><input type='button' class='btnLink txtLabel' onclick="crearTabNuevo('accionMonitorearAvanceSolicitudes', this.value, AREA.CATASTRO);
                                        return false;" value='MONITOREAR AVANCE DE SOLICITUDES'/></a>
                            </li>
                        </security:authorize>
                        <security:authorize access="hasAnyAuthority('PERFIL_CAT_ATESOL')">
                            <li class="clIMn">
                                <a><input type='button' class='btnLink txtLabel' onclick="crearTabNuevo('accionDerivarSolicitudes', this.value, AREA.CATASTRO);
                                        return false;" value='DERIVAR SOLICITUDES'></a>
                            </li>
                        </security:authorize>
                        <security:authorize access="hasAnyAuthority('PERFIL_CAT_RESCAMTIT')">
                            <li class="clIMn">
                                <a><input type='button' class='btnLink txtLabel' onclick="crearTabNuevo('accionRespuestaCambioTitular', this.value, AREA.CATASTRO);
                                        return false;" value='RESPUESTA CAMBIO TITULAR'></a>
                            </li>
                        </security:authorize>
                    </ul>
                </li>
            </security:authorize>
            <security:authorize access="hasAuthority('PERFIL_CAT_ADMREC')">
                <li class="clSMn">
                    <a>RECLAMOS, RECONSID., APELACIONES</a>
                    <ul>                                           
                        <security:authorize access="hasAuthority('PERFIL_CAT_CONSEGREC')">
                            <li class="clIMn">
                                <a><input type='button' class='btnLink txtLabel' onclick="crearTabNuevo('accionSeguimientoReclamos', this.value);
                                        return false;" value='SEGUIMIENTO DE RECLAMOS'></a>
                            </li>
                        </security:authorize>
                        <security:authorize access="hasAuthority('PERFIL_CAT_ATEREC')">
                            <li class="clIMn">
                                <a><input type='button' class='btnLink txtLabel' onclick="crearTabNuevo('accionDerivarReclamos', this.value, AREA.CATASTRO);
                                        return false;" value='DERIVAR RECLAMOS'></a>
                            </li>
                        </security:authorize>
                        <security:authorize access="hasAuthority('PERFIL_CAT_CONSEGRECREC')">
                            <li class="clIMn">
                                <a><input type='button' class='btnLink txtLabel' onclick="crearTabNuevo('accionSeguimientoRecursoReconsideracion', this.value);
                                        return false;" value='SEGUIMIENTO DE RECONSIDERACION'></a>
                            </li>
                        </security:authorize>
                        <security:authorize access="hasAuthority('PERFIL_CAT_ATERECREC')">
                            <li class="clIMn">
                                <a><input type='button' class='btnLink txtLabel' onclick="crearTabNuevo('accionDerivarRecursoReconsideracion', this.value, AREA.CATASTRO);
                                        return false;" value='DERIVAR RECONSIDERACION'></a>
                            </li>
                        </security:authorize>
                        <security:authorize access="hasAuthority('PERFIL_CAT_CONSEGAPE')">
                            <li class="clIMn">
                                <a><input type='button' class='btnLink txtLabel' onclick="crearTabNuevo('accionSeguimientoRecursoApelacionn', this.value);
                                        return false;" value='SEGUIMIENTO DE APELACION'></a>
                            </li>
                        </security:authorize>
                        <security:authorize access="hasAuthority('PERFIL_CAT_ATERECAPE')">
                            <li class="clIMn">
                                <a><input type='button' class='btnLink txtLabel' onclick="crearTabNuevo('accionDerivarRecursoApelacion',this.value, AREA.CATASTRO);return false;" value='DERIVAR APELACION'></a>
                            </li>
                        </security:authorize>
                        <security:authorize access="hasAuthority('PERFIL_CAT_MONAVAREC')">
                            <li class="clIMn">
                                <a><input type='button' class='btnLink txtLabel' onclick="crearTabNuevo('accionMonitorearAvanceReclamos', this.value, AREA.CATASTRO);
                                        return false;" value='MONITOREAR AVANCE DE RECLAMOS'></a>
                            </li>
                        </security:authorize>

                    </ul>
                </li>
            </security:authorize>
            <security:authorize access="hasAuthority('PERFIL_CAT_ADMSOLATEPRO')">
                <li class="clSMn">
                    <a>PROBLEMAS</a>
                    <ul>
                        <security:authorize access="hasAuthority('PERFIL_CAT_CONSEGPRO')">
                            <li class="clIMn">
                                <a><input type='button' class='btnLink txtLabel' onclick="crearTabNuevo('accionSeguimientoProblemas', this.value);
                                        return false;" value='SEGUIMIENTO DE PROBLEMAS'></a>
                            </li>
                        </security:authorize>
                        <security:authorize access="hasAuthority('PERFIL_CAT_ATEPRO')">
                            <li class="clIMn">
                                <a><input type='button' class='btnLink txtLabel' onclick="crearTabNuevo('accionDerivarProblemas', this.value, AREA.CATASTRO);
                                        return false;" value='DERIVAR PROBLEMAS'></a>
                            </li>
                        </security:authorize>
                    </ul>
                </li>
            </security:authorize>
            <security:authorize access="hasAuthority('PERFIL_CAT_MANTAB')">
                <li class="clSMn">
                    <a>MANTENIMIENTO DE TABLAS</a>
                    <ul>
                        <security:authorize access="hasAuthority('PERFIL_CAT_MANTABTIP')">   
                            <li class="clIMn"><a><input type='button' class='btnLink txtLabel' onclick="crearTabNuevo('accionMantenimientoTablas', this.value, AREA.CATASTRO);
                                        return false;" value='MANT. DE TABLAS TIPO'></a></li>
                                </security:authorize>
                                <security:authorize access="hasAuthority('PERFIL_CAT_MANTSECAGUA')">   
                            <li class="clIMn"><a><input type='button' class='btnLink txtLabel' onclick="crearTabNuevo('accionMantenimientoSectorAgua', this.value);
                                        return false;" value='MANT. SECTOR AGUA'></a></li>
                                </security:authorize>
                                <security:authorize access="hasAuthority('PERFIL_CAT_MANTSECCALAGUA')">   
                            <li class="clIMn"><a><input type='button' class='btnLink txtLabel' onclick="crearTabNuevo('accionMantenimientoSectorCalidadAgua', this.value);
                                        return false;" value='MANT. SECTOR CALIDAD AGUA'></a></li>
                                </security:authorize>
                                <security:authorize access="hasAuthority('PERFIL_CAT_MANTSECDESA')"> 
                            <li class="clIMn"><a><input type='button' class='btnLink txtLabel' onclick="crearTabNuevo('accionMantenimientoSectorDesague', this.value);
                                        return false;" value='MANT. SECTOR DESAG&Uuml;E'></a></li>
                                </security:authorize>
                                <security:authorize access="hasAuthority('PERFIL_CAT_MANTCLIENTE')">     
                            <li class="clIMn"><a><input type='button' class='btnLink txtLabel' onclick="crearTabNuevo('accionMantenimientoCliente', this.value);
                                        return false;" value='MANT. DE CLIENTES'></a></li>
                                </security:authorize>
                                <security:authorize access="hasAuthority('PERFIL_CAT_MANTCICLO')"> 
                            <li class="clIMn"><a><input type='button' class='btnLink txtLabel' onclick="crearTabNuevo('accionMantenimientoTablaCiclo', this.value);
                                        return false;" value='MANT. DE CICLOS'></a></li>
                                </security:authorize>                                            
                                <security:authorize access="hasAuthority('PERFIL_CAT_MANTGRUPO')"> 
                            <li class="clIMn"><a><input type='button' class='btnLink txtLabel' onclick="crearTabNuevo('accionMantenimientoTablaGrupo', this.value);
                                        return false;" value='MANT. DE GRUPOS'></a></li>
                                </security:authorize>                                            
                                <security:authorize access="hasAuthority('PERFIL_CAT_MANTSECCOMER')"> 
                            <li class="clIMn"><a><input type='button' class='btnLink txtLabel' onclick="crearTabNuevo('accionAdministrarSectorComercial', this.value);
                                        return false;" value='MANT. DE SECTOR COMERCIAL'></a></li>
                                </security:authorize>                           
                                <security:authorize access="hasAuthority('PERFIL_CAT_MANTMANZ')">    
                            <li class="clIMn"><a><input type='button' class='btnLink txtLabel' onclick="crearTabNuevo('accionAdministrarManzanas', this.value);
                                        return false;" value='MANT. DE MANZANAS'></a></li>
                                </security:authorize>  
                                <security:authorize access="hasAuthority('PERFIL_CAT_MANTZONA')"> 
                            <li class="clIMn"><a><input type='button' class='btnLink txtLabel' onclick="crearTabNuevo('accionAdministrarZonasCatastro', this.value);
                                        return false;" value='MANT. DE ZONAS'></a></li>
                                </security:authorize>  
                                <security:authorize access="hasAuthority('PERFIL_CAT_MANTVIA')"> 
                            <li class="clIMn"><a><input type='button' class='btnLink txtLabel' onclick="crearTabNuevo('accionAdministrarViasCatastro', this.value);
                                        return false;" value='MANT. DE V&Iacute;AS'></a></li>
                                </security:authorize>  
                                <security:authorize access="hasAuthority('PERFIL_CAT_MANTRUTAREP')"> 
                            <li class="clIMn"><a><input type='button' class='btnLink txtLabel' onclick="crearTabNuevo('accionAdministrarRutasReparto', this.value);
                                        return false;" value='MANT. DE RUTAS DE REPARTO'></a></li>
                                </security:authorize>
                                <security:authorize access="hasAuthority('PERFIL_CAT_MANPROCON')"> 
                            <li class="clIMn"><a><input type='button' class='btnLink txtLabel' onclick="crearTabNuevo('accionAdministrarProyectoConexiones', this.value);
                                        return false;" value='MANT. DE PROYECTO DE CONEXIONES'></a></li>
                                </security:authorize>
                                <security:authorize access="hasAuthority('PERFIL_CAT_MANTABPARA')"> 
                            <li class="clIMn"><a><input type='button' class='btnLink txtLabel' onclick="crearTabNuevo('accionMantenimientoParametros', this.value, AREA.CATASTRO);
                                        return false;" value='MANT. DE PAR&Aacute;METROS'></a></li>
                                </security:authorize>
                    </ul>
                </li>
            </security:authorize>
            <security:authorize access="hasAuthority('PERFIL_CAT_ADMDESCPLANILLA')">
                <li class="clSMn">
                    <a>DESCUENTO EN PLANILLA</a>
                    <ul>
                        <security:authorize access="hasAuthority('PERFIL_CAT_ACTDESA_DESCPLANILLA')">
                            <li class="clIMn">
                                <a><input type='button' class='btnLink txtLabel' onclick="crearTabNuevo('accionActivaDesactivaDescuentoPlanilla', this.value);
                                        return false;" value='ACTIVAR/DESACTIVAR DESCUENTO'></a>
                            </li>
                        </security:authorize>
                    </ul>
                </li>
            </security:authorize>
            <security:authorize access="hasAuthority('PERFIL_CAT_RECUPUSUARIOS')">
                <li class="clSMn">
                    <a>RECUPERO DE USUARIOS</a>
                    <ul>
                        <security:authorize access="hasAuthority('PERFIL_CAT_REGNOTIFRECUPUSUARIOS')">
                            <li class="clIMn">
                                <a><input type='button' class='btnLink txtLabel' onclick="crearTabNuevo('accionRegistrarNotificacionRecuperoUsuario', this.value);
                                    return false;" value='REGISTRAR NOTIFICACI&Oacute;N A USUARIO'></a>
                            </li>
                        </security:authorize>
                    </ul>
                </li>
            </security:authorize>
            <security:authorize access="hasAuthority('PERFIL_CAT_VER_CON_AGUA')">
                <li class="clIMn">
                    <a><input type='button' class='btnTr2 fg-myMenu-indicator' onclick="crearTabNuevo('accionVerConexionesAgua', this.value);
                                        return false;" value='VER CONEXIONES AGUA'></a>
                </li>
            </security:authorize>
            <security:authorize access="hasAuthority('PERFIL_CAT_REP')">
                <li class="clIMn">
                    <a><input type='button' class='btnTr2 fg-myMenu-indicator' onclick="crearTabNuevo('accionReportesCatastro', this.value);
                                        return false;" value='REPORTES CATASTRO'></a>
                </li>
            </security:authorize>
            <security:authorize access="hasAuthority('PERFIL_SIS_CTA_CTE')">    
                <li class="clIMn">
                    <a><input type='button' class='btnTr2 fg-myMenu-indicator' onclick="crearTabNuevo('accionCuentaCorriente', this.value);
                                        return false;" value='CUENTA CORRIENTE'></a>
                </li>
            </security:authorize>
            <security:authorize access="hasAuthority('PERFIL_CAT_CONSUMOS_EPS')">
                <li class="clIMn">
                    <a><input type='button' class='btnTr2 fg-myMenu-indicator' onclick="crearTabNuevo('accionRegistroConsumoEps', this.value);
                                        return false;" value='CONSUMOS EPS'></a>
                </li>
            </security:authorize>    
            <security:authorize access="hasAuthority('PERFIL_MENSAJERO')">
                <li class="clIMn">
                    <a><input type='button' class='btnTr2 fg-myMenu-indicator' onclick="crearTabNuevo('accionEnviarMensajeUsuario', this.value);
                                        return false;" value='ENVIAR MENSAJE A USUARIO'></a>
                </li>
            </security:authorize >
            <li class="clIMn">
                <a><input type='button' class='btnTr2 fg-myMenu-indicator' onclick="crearTabNuevo('accionAyudaCatastro', this.value);
                                        return false;" value='AYUDA - CATASTRO'></a>
            </li>
        </ul>

    </li>
</security:authorize>
