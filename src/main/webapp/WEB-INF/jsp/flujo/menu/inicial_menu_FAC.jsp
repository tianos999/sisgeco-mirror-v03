<%-- 
    Document   : inicial_menu_MAC
    Created on : 25/06/2014, 04:58:57 PM
    Author     : USUARIO
--%>

<%@page contentType="text/html" pageEncoding="windows-1252"%>
<%@taglib prefix="security" uri="http://www.springframework.org/security/tags" %>
<!DOCTYPE html>
<security:authorize access="hasAuthority('PERFIL_FAC')">
    <li class="clMn">
        <a id="menuFacturacion">
            <img class="image_tab" src="resources/imagenes/factura_16x16.png">FACTURACI&Oacute;N
        </a>
        <ul>
            <security:authorize access="hasAuthority('PERFIL_FAC_PRO')">
                <li class="clSMn">
                    <a>PROCESOS</a>
                    <ul>
                        <security:authorize access="hasAuthority('PERFIL_CARGAR_DESABASTECIMIENTOS_FAC')">
                            <li class="clIMn">
                                <a><input type='button' class='btnLink txtLabel' onclick="crearTabNuevo('accionCargarDesabastecimientos', this.value);
                                        return false;" value='CARGAR DESABASTECIMIENTOS'></a>
                            </li>
                        </security:authorize>
                        <security:authorize access="hasAuthority('PERFIL_PREFAC_FAC')">
                            <li class="clIMn">
                                <a><input type='button' class='btnLink txtLabel' onclick="crearTabNuevo('accionPreFacturar', this.value);
                                        return false;" value='PREFACTURAR'></a>
                            </li>
                        </security:authorize>
                        <security:authorize access="hasAuthority('PERFIL_FAC_FAC')">
                            <li class="clIMn">
                                <a><input type='button' class='btnLink txtLabel' onclick="crearTabNuevo('accionFacturar', this.value);
                                        return false;" value='FACTURAR'></a>
                            </li>
                        </security:authorize>
                        <security:authorize access="hasAuthority('PERFIL_FAC_REFIMP')">
                            <li class="clIMn">
                                <a><input type='button' class='btnLink txtLabel' onclick="crearTabNuevo('accionReFacturarImportes', this.value);
                                        return false;" value='REFACTURAR IMPORTES'></a>
                            </li>
                        </security:authorize>
                        <security:authorize access="hasAuthority('PERFIL_FAC_COBSALFAV')">
                            <li class="clIMn">
                                <a><input type='button' class='btnLink txtLabel' onclick="crearTabNuevo('accionCobroSaldoFavor', this.value);
                                        return false;" value='COBRO SALDO A FAVOR'></a>
                            </li>
                        </security:authorize>
                        <security:authorize access="hasAuthority('PERFIL_FAC_GENERARQR')">
                            <li class="clIMn">
                                <a><input type='button' class='btnLink txtLabel' onclick="crearTabNuevo('accionGenerarQR', this.value);
                                        return false;" value='GENERAR CODIGOS QR'></a>
                            </li>
                        </security:authorize>
                        <security:authorize access="hasAuthority('PERFIL_FAC_ACTUALIZAR_AFILIACIONES')">
                            <li class="clIMn">
                                <a><input type='button' class='btnLink txtLabel' onclick="crearTabNuevo('accionAdministrarAfiliacionesPagoProgramado', this.value);
                                        return false;" value='PAGO PROGRAMADO VISANET'></a>
                            </li>
                        </security:authorize>
                        <security:authorize access="hasAuthority('PERFIL_FAC_ENVIAR_RECI_AFILIADOS_REC_DIG')">
                            <li class="clIMn">
                                <a><input type='button' class='btnLink txtLabel' onclick="crearTabNuevo('accionEnviarRecibosCorreoElectronico', this.value);
                                    return false;" value='ENVIAR RECIBOS DE PENSIONES A CORREOS ELECTR&Oacute;NICOS DE CLIENTES'></a>
                            </li>
                        </security:authorize>
                    </ul>
                </li>
            </security:authorize>
            <security:authorize access="hasAuthority('PERFIL_FAC_RECFAC')">
                <li class="clSMn">
                    <a>RECIBO DE FACTURACI&Oacute;N</a>
                    <ul>
                        <security:authorize access="hasAuthority('PERFIL_FAC_EMIREC')">
                            <li class="clIMn">
                                <a><input type='button' class='btnLink txtLabel' onclick="crearTabNuevo('accionEmitirRecibos', this.value);
                                        return false;" value='EMITIR RECIBOS'></a>
                            </li>
                        </security:authorize>
                        <security:authorize access="hasAuthority('PERFIL_FAC_EMINOT')">
                            <li class="clIMn">
                                <a><input type='button' class='btnLink txtLabel' onclick="crearTabNuevo('accionEmitirNota', this.value);
                                        return false;" value='EMITIR NOTA POR IMPORTES'></a>
                            </li>
                            <li class="clIMn">
                                <a><input type='button' class='btnLink txtLabel' onclick="crearTabNuevo('accionEmitirNotaVolumen', this.value);
                                        return false;" value='EMITIR NOTA POR VOLUMEN'></a>
                            </li>
                        </security:authorize>
                        <security:authorize access="hasAuthority('PERFIL_FAC_EMINOTPRORRATEO')">
                            <li class="clIMn">
                                <a><input type='button' class='btnLink txtLabel' onclick="crearTabNuevo('accionEmitirNotaCreditoPorNotaDebitoProrrateo', this.value);
                                        return false;" value='EMITIR NOTA CREDITO POR PRORRATEO GENERADO'></a>
                            </li>
                        </security:authorize>
                        <security:authorize access="hasAuthority('PERFIL_FAC_EMIRECBANC')">
                            <li class="clIMn">
                                <a><input type='button' class='btnLink txtLabel' onclick="crearTabNuevo('accionEmitirRecibosParaBancos', this.value);
                                        return false;" value='EMITIR RECIBOS PARA BANCOS'></a>
                            </li>
                        </security:authorize>
                        <security:authorize access="hasAuthority('PERFIL_FAC_MENREC')">
                            <li class="clIMn">
                                <a><input type='button' class='btnLink txtLabel' onclick="crearTabNuevo('accionEdicionMensajesRecibo', this.value);
                                        return false;" value='MENSAJES DE RECIBO'></a>
                            </li>
                        </security:authorize>
                    </ul>
                </li>
            </security:authorize>
            <security:authorize access="hasAuthority('PERFIL_FAC_RECREFACTURADOS')">
                <li class="clSMn">
                    <a>NOTAS POR PROCESO RECLAMO</a>
                    <ul>
                        <security:authorize access="hasAuthority('PERFIL_FAC_RECREFACTURADOS_CONSULTA')">
                            <li class="clIMn">
                                <a><input type='button' class='btnLink txtLabel' onclick="crearTabNuevo('accionConsultarRecibosRefacturados', this.value);
                                        return false;" value='CONSULTA'></a>
                            </li>
                        </security:authorize>
                        <security:authorize access="hasAuthority('PERFIL_FAC_RECREFACTURADOS_GENERNOTA')">
                            <li class="clIMn">
                                <a><input type='button' class='btnLink txtLabel' onclick="crearTabNuevo('accionGenerarNotaProcesoReclamo', this.value);
                                        return false;" value='GENERAR NOTA'></a>
                            </li>
                        </security:authorize>
                    </ul>
                </li>
            </security:authorize>
            <security:authorize access="hasAuthority('PERFIL_FAC_INGSOL')">
                <li class="clSMn">
                    <a>SOLICITUDES DE SERVICIO</a>
                    <ul>
                        <security:authorize access="hasAuthority('PERFIL_FAC_REPROCGINT')">
                            <li class="clIMn">
                                <a><input type='button' class='btnLink txtLabel' onclick="crearTabNuevo('accionIngresarSolicitudServicioUnicoSSRIP_FAC', this.value);
                                        return false;" value='REGULARIZACI&Oacute;N INTERNA DE FACTURACI&Oacute;N'></a>
                            </li>
                        </security:authorize>                              
                    </ul>
                </li>
            </security:authorize>    
            <security:authorize access="hasAuthority('PERFIL_FAC_ADMSOL')">
                <li class="clSMn">
                    <a>SOLICITUDES</a>
                    <ul>
                        <security:authorize access="hasAuthority('PERFIL_FAC_SOLPEN')">
                            <li class="clIMn">
                                <a><input type='button' class='btnLink txtLabel' onclick="crearTabNuevo('accionMonitorearAvanceSolicitudes', this.value, AREA.FACTURACION);
                                        return false;" value='MONITOREAR AVANCE DE SOLICITUDES'></a>
                            </li>
                        </security:authorize>
                        <security:authorize access="hasAuthority('PERFIL_FAC_ATESOL')">
                            <li class="clIMn">
                                <a><input type='button' class='btnLink txtLabel' onclick="crearTabNuevo('accionDerivarSolicitudes', this.value, AREA.FACTURACION);
                                        return false;" value='DERIVAR SOLICITUDES'></a>
                            </li>
                        </security:authorize>
                    </ul>
                </li>
            </security:authorize>
            <security:authorize access="hasAuthority('PERFIL_FAC_ADMREC')">
                <li class="clSMn">
                    <a>RECLAMOS, RECONSID., APELACIONES</a>
                    <ul>
                        <security:authorize access="hasAuthority('PERFIL_FAC_CONSEGREC')">
                            <li class="clIMn">
                                <a><input type='button' class='btnLink txtLabel' onclick="crearTabNuevo('accionSeguimientoReclamos', this.value);
                                        return false;" value='SEGUIMIENTO DE RECLAMOS'></a>
                            </li>
                        </security:authorize>
                        <security:authorize access="hasAuthority('PERFIL_FAC_ATEREC')">
                            <li class="clIMn">
                                <a><input type='button' class='btnLink txtLabel' onclick="crearTabNuevo('accionDerivarReclamos', this.value, AREA.FACTURACION);
                                        return false;" value='DERIVAR RECLAMOS'></a>
                            </li>
                        </security:authorize>
                        <security:authorize access="hasAuthority('PERFIL_FAC_CONSEGRECREC')">
                            <li class="clIMn">
                                <a><input type='button' class='btnLink txtLabel' onclick="crearTabNuevo('accionSeguimientoRecursoReconsideracion', this.value);
                                        return false;" value='SEGUIMIENTO DE RECONSIDERACION'></a>
                            </li>
                        </security:authorize>
                        <security:authorize access="hasAuthority('PERFIL_FAC_ATERECREC')">
                            <li class="clIMn">
                                <a><input type='button' class='btnLink txtLabel' onclick="crearTabNuevo('accionDerivarRecursoReconsideracion', this.value, AREA.FACTURACION);
                                        return false;" value='DERIVAR RECONSIDERACION'></a>
                            </li>
                        </security:authorize>
                        <security:authorize access="hasAuthority('PERFIL_FAC_CONSEGAPE')">
                            <li class="clIMn">
                                <a><input type='button' class='btnLink txtLabel' onclick="crearTabNuevo('accionSeguimientoRecursoApelacion', this.value);
                                        return false;" value='SEGUIMIENTO DE APELACION'></a>
                            </li>
                        </security:authorize>
                        <security:authorize access="hasAuthority('PERFIL_FAC_ATERECAPE')">
                            <li class="clIMn">
                                <a><input type='button' class='btnLink txtLabel' onclick="crearTabNuevo('accionDerivarRecursoApelacion',this.value, AREA.FACTURACION);return false;" value='DERIVAR APELACION'></a>
                            </li>
                        </security:authorize>
                        <security:authorize access="hasAuthority('PERFIL_FAC_MONAVAREC')">
                            <li class="clIMn">
                                <a><input type='button' class='btnLink txtLabel' onclick="crearTabNuevo('accionMonitorearAvanceReclamos', this.value, AREA.FACTURACION);
                                        return false;" value='MONITOREAR AVANCE DE RECLAMOS'></a>
                            </li>
                        </security:authorize>
                    </ul>
                </li>
            </security:authorize>
            <security:authorize access="hasAuthority('PERFIL_FAC_ADMSOLATEPRO')">
                <li class="clSMn">
                    <a>PROBLEMAS</a>
                    <ul>
                        <security:authorize access="hasAuthority('PERFIL_FAC_CONSEGPRO')">
                            <li class="clIMn">
                                <a><input type='button' class='btnLink txtLabel' onclick="crearTabNuevo('accionSeguimientoProblemas', this.value);
                                        return false;" value='SEGUIMIENTO DE PROBLEMAS'></a>
                            </li>
                        </security:authorize>
                        <security:authorize access="hasAuthority('PERFIL_FAC_ATEPRO')">
                            <li class="clIMn">
                                <a><input type='button' class='btnLink txtLabel' onclick="crearTabNuevo('accionDerivarProblemas', this.value, AREA.FACTURACION);
                                        return false;" value='DERIVAR PROBLEMAS'></a>
                            </li>
                        </security:authorize>
                    </ul>
                </li>
            </security:authorize>
            <security:authorize access="hasAuthority('PERFIL_FAC_MANTAB')">
                <li class="clSMn">
                    <a>MANTENIMIENTO DE TABLAS</a>
                    <ul>
                        <security:authorize access="hasAuthority('PERFIL_FAC_MANTABTIP')"> 
                            <li class="clIMn">
                                <a><input type='button' class='btnLink txtLabel' onclick="crearTabNuevo('accionMantenimientoTablas', this.value, AREA.FACTURACION);
                                        return false;" value='MANT. DE TABLAS TIPO'></a>
                            </li>
                        </security:authorize>

                        <security:authorize access="hasAuthority('PERFIL_FAC_MANCATEG')">
                            <li class="clIMn">
                                <a><input type='button' class='btnLink txtLabel' onclick="crearTabNuevo('accionMantenimientoCategoria', this.value);
                                        return false;" value='MANT. DE CATEGOR&Iacute;AS'></a>
                            </li>
                        </security:authorize>
                        <security:authorize access="hasAuthority('PERFIL_FAC_AMBTAR')">
                            <li class="clIMn">
                                <a><input type='button' class='btnLink txtLabel' onclick="crearTabNuevo('accionMantenimientoAmbitoTarifario', this.value);
                                        return false;" value='MANT. DE &Aacute;MBITOS TARIFARIOS'></a>
                            </li>
                        </security:authorize>
                        <security:authorize access="hasAuthority('PERFIL_FAC_MANTDISAMBITO')">
                            <li class="clIMn">
                                <a><input type='button' class='btnLink txtLabel' onclick="crearTabNuevo('accionMantenimientoDistritoAmbitoTarifario', this.value);
                                        return false;" value='MANT. DE DISTRITO Y &Aacute;MBITO TARIFARIO'></a>
                            </li>
                        </security:authorize>
                        <security:authorize access="hasAuthority('PERFIL_FAC_MANTCONCE')">
                            <li class="clIMn">
                                <a><input type='button' class='btnLink txtLabel' onclick="crearTabNuevo('accionMantenimientoConceptos', this.value);
                                        return false;" value='MANT. DE CONCEPTOS'></a>
                            </li>
                        </security:authorize> 
                        <security:authorize access="hasAuthority('PERFIL_FAC_MANTASIEN')">
                            <li class="clIMn">
                                <a><input type='button' class='btnLink txtLabel' onclick="crearTabNuevo('accionMantenimientoAsientos', this.value);
                                        return false;" value='MANT. DE ASIENTOS'></a>
                            </li>
                        </security:authorize>
                        <security:authorize access="hasAuthority('PERFIL_FAC_MANTABPARA')"> 
                            <li class="clIMn">
                                <a><input type='button' class='btnLink txtLabel' onclick="crearTabNuevo('accionMantenimientoParametros', this.value, AREA.FACTURACION);
                                        return false;" value='MANT. DE PAR&Aacute;METROS'></a>
                            </li>
                        </security:authorize>

                    </ul>
                </li>
            </security:authorize>
            <security:authorize access="hasAuthority('PERFIL_FAC_RECIBODIGITAL')">
                <li class="clSMn">
                    <a>RECIBO DIGITAL</a>
                    <ul>
                        <security:authorize access="hasAuthority('PERFIL_FAC_AFILIAR_RECIBODIGITAL')">
                            <li class="clIMn">
                                <a><input type='button' class='btnLink txtLabel' onclick="crearTabNuevo('accionAfiliarReciboDigital', this.value);
                                        return false;" value='AFILIAR'></a>
                            </li>
                        </security:authorize>
                        <security:authorize access="hasAuthority('PERFIL_FAC_DESAFILIAR_RECIBODIGITAL')">
                            <li class="clIMn">
                                <a><input type='button' class='btnLink txtLabel' onclick="crearTabNuevo('accionDesafiliarReciboDigital', this.value);
                                        return false;" value='DESAFILIAR'></a>
                            </li>
                        </security:authorize>
                    </ul>
                </li>
            </security:authorize>
            <security:authorize access="hasAuthority('PERFIL_FAC_DEV_NOTA_COBRANZA')">
                <li class="clIMn">
                    <a><input type='button' class='btnTr2 fg-myMenu-indicator' onclick="crearTabNuevo('accionDevoluciomNotaCobranza', this.value);
                                        return false;" value='DEVOLUCION NOTA COBRANZA'></a>
                </li>
            </security:authorize>
            <security:authorize access="hasAuthority('PERFIL_FAC_REGCRO')">
                <li class="clIMn">
                    <a><input type='button' class='btnTr2 fg-myMenu-indicator' onclick="crearTabNuevo('accionRegistrarCronogramaFacturacion', this.value);
                                        return false;" value='ADMINISTRAR CRONOGRAMA'></a>
                </li>
            </security:authorize>
            <security:authorize access="hasAuthority('PERFIL_FAC_CARCONPF')">
                <li class="clIMn">
                    <a><input type='button' class='btnTr2 fg-myMenu-indicator' onclick="crearTabNuevo('accionCargarConceptoProximaFacturacion', this.value);
                                        return false;" value='CARGAR CONCEPTOS PRÓXIMA FACTURACIÓN'></a>
                </li>
            </security:authorize>
            <security:authorize access="hasAuthority('PERFIL_FAC_ANUCAR')">
                <li class="clIMn">
                    <a><input type='button' class='btnTr2 fg-myMenu-indicator' onclick="crearTabNuevo('accionAnularCargos', this.value);
                                        return false;" value='ANULAR CARGOS'></a>
                </li>
            </security:authorize>
            <security:authorize access="hasAuthority('PERFIL_FAC_CALIMAGU')">
                <li class="clIMn">
                    <a><input type='button' class='btnTr2 fg-myMenu-indicator' onclick="crearTabNuevo('accionSimuladorImporteAgua', this.value);
                                        return false;" value='SIMULADOR C&Aacute;LCULO DE IMPORTES'></a>
                </li>
            </security:authorize>
            <security:authorize access="hasAuthority('PERFIL_FAC_CALIMAGUMA')">
                <li class="clIMn">
                    <a><input type='button' class='btnTr2 fg-myMenu-indicator' onclick="crearTabNuevo('accionSimuladorImporteAguaMasivo', this.value);
                                        return false;" value='SIMULADOR C&Aacute;LCULO DE IMPORTES MASIVO'></a>
                </li>
            </security:authorize>    
            <security:authorize access="hasAuthority('PERFIL_FAC_DUPLICADORECIBOFACTURACION')">
                <li class="clIMn">
                    <a><input type='button' class='btnTr2 fg-myMenu-indicator' onclick="crearTabNuevo('accionDuplicadoReciboFacturacion', this.value);
                                        return false;" value='DUPLICADO RECIBO FACTURACI&Oacute;N'></a>
                </li>
            </security:authorize>
            <security:authorize access="hasAuthority('PERFIL_FAC_CUADRO_ANALITICO_REFACTURACION')">
                <li class="clIMn">
                    <a><input type='button' class='btnTr2 fg-myMenu-indicator' onclick="crearTabNuevo('accionCuadroAnaliticoRefacturacion', this.value);
                        return false;" value='CUADRO ANAL&Iacute;TICO DE REFACTURACI&Oacute;N'></a>
                </li>
            </security:authorize>  
            <security:authorize access="hasAuthority('PERFIL_FAC_REP')">
                <li class="clIMn">
                    <a><input type='button' class='btnTr2 fg-myMenu-indicator' onclick="crearTabNuevo('accionReportesFacturacion', this.value);
                                        return false;" value='REPORTES FACTURACI&Oacute;N'></a>
                </li>
            </security:authorize>    
            <security:authorize access="hasAuthority('PERFIL_FAC_LIBERAR_RECIBOS_PRORRATEO')">
                <li class="clIMn">
                    <a><input type='button' class='btnTr2 fg-myMenu-indicator' onclick="crearTabNuevo('accionLiberarReciboProrrateo', this.value);
                                        return false;" value='LIBERAR RECIBO PRORRATEO'></a>
                </li>
            </security:authorize >        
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
            <li class="clIMn">
                <a><input type='button' class='btnTr2 fg-myMenu-indicator' onclick="crearTabNuevo('accionEmitirAsientosContablesFacturacion', this.value);
                                        return false;" value='EMITIR ASIENTOS CONTABLES'></a>
            </li>
            <li class="clIMn">
                <a><input type='button' class='btnTr2 fg-myMenu-indicator' onclick="crearTabNuevo('accionAyudaFacturacion', this.value);
                                        return false;" value='AYUDA - FACTURACI&Oacute;N'></a>
            </li>
        </ul>
    </li>
</security:authorize>