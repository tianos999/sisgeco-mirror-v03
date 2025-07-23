<%-- 
    Document   : inicial_menu_MAC
    Created on : 25/06/2014, 04:58:57 PM
    Author     : USUARIO
--%>

<%@page contentType="text/html" pageEncoding="windows-1252"%>
<%@taglib prefix="security" uri="http://www.springframework.org/security/tags" %>
<!DOCTYPE html>
<security:authorize access="hasAuthority('PERFIL_REC')">
    <li class="clMn">
        <a id="menuRecaudacion">
            <img class="image_tab" src="resources/imagenes/recaudacion_16x16.png">RECAUDACI&Oacute;N
        </a>
        <ul>
            <security:authorize access="hasAnyAuthority('PERFIL_REC_PAG','PERFIL_REC_RECFAC','PERFIL_REC_RECFACPAG','PERFIL_REC_RECFACCHE','PERFIL_REC_RECCOLPAG','PERFIL_REC_RECCOL','PERFIL_REC_NOT','PERFIL_REC_NOTPAG','PERFIL_REC_PROC_ARCHI_REC_BANC','PERFIL_REC_SANEAPAGO')">
                <li class="clSMn">
                    <a>PAGOS</a>
                    <ul>
                        <security:authorize access="hasAnyAuthority('PERFIL_REC_RECFAC_DEPRECATED','PERFIL_REC_RECFAC_DEPRECATED')">
                            <li class="clIMn">
                                <a><input type='button' class='btnLink txtLabel' onclick="crearTabNuevo('accionPagarFacturacion', this.value, '10');
                                                                        return false;" value='PAGAR RECIBO FACTURACI&Oacute;N'></a>
                            </li>
                        </security:authorize>
                        <security:authorize access="hasAnyAuthority('PERFIL_REC_RECFAC','PERFIL_REC_RECFACPAG')">
                            <li class="clIMn">
                                <a><input type='button' class='btnLink txtLabel' onclick="crearTabNuevo('accionPagarRecibosFacturacionSuministro', this.value, '10');
                                                                        return false;" value='PAGAR RECIBOS FACTURACI&Oacute;N SUMINISTRO'></a>
                            </li>
                        </security:authorize>
                        <security:authorize access="hasAnyAuthority('PERFIL_REC_RECFACCHE_DEPRECATED','PERFIL_REC_RECFACCHEPAG_DEPRECATED')">
                            <!--
                            <li class="clIMn">
                                <a><input type='button' class='btnLink txtLabel' onclick="crearTabNuevo('accionPagarFacturacionCheque', this.value, '10');
                                                                        return false;" value='RECIBO FACTURACI&Oacute;N CHEQUE'></a>
                            </li>
                            -->
                        </security:authorize>
                        <security:authorize access="hasAnyAuthority('PERFIL_REC_RECCOL','PERFIL_REC_RECCOLPAG')">
                            <li class="clIMn">
                                <a><input type='button' class='btnLink txtLabel' onclick="crearTabNuevo('accionPagarRecibo', this.value, '10');
                                                                        return false;" value='PAGAR RECIBO COLATERAL'></a>
                            </li>
                        </security:authorize>
                        <security:authorize access="hasAnyAuthority('PERFIL_REC_NOT','PERFIL_REC_NOTPAG')">
                            <li class="clIMn">
                                <a><input type='button' class='btnLink txtLabel' onclick="crearTabNuevo('accionPagarNota', this.value, '10');
                                                                        return false;" value='PAGAR NOTA'></a>
                            </li>
                        </security:authorize>
                        <security:authorize access="hasAnyAuthority('PERFIL_REC_SANEA','PERFIL_REC_SANEAPAGO')">
                            <li class="clIMn">
                                <a><input type='button' class='btnLink txtLabel' onclick="crearTabNuevo('accionPagarSaneamiento', this.value, '10');
                                                                        return false;" value='PAGAR RECIBO EN SANEAMIENTO'></a>
                            </li>
                        </security:authorize>
                        <security:authorize access="hasAuthority('PERFIL_REC_PROC_ARCHI_REC_BANC')">
                            <li class="clIMn">
                                <a><input type='button' class='btnLink txtLabel' onclick="crearTabNuevo('accionCargarArchivoReciboFaturacionCobradosPorBancos', 'COBRANZA BANCOS');
                                                                        return false;" value='CARGAR RECIBOS COBRADOS POR BANCOS'></a>
                            </li>
                        </security:authorize>
                        <security:authorize access="hasAuthority('PERFIL_REC_PAG_DOB')">
                            <li class="clIMn">
                                <a><input type='button' class='btnLink txtLabel' onclick="crearTabNuevo('accionPagosDobles', this.value);
                                                                        return false;" value='PAGOS DOBLES'/></a>
                            </li>
                        </security:authorize>
                        <security:authorize access="hasAuthority('PERFIL_REC_PAG_ANT')">
                            <li class="clIMn">
                                <a><input type='button' class='btnLink txtLabel' onclick="crearTabNuevo('accionPagoAnticipo', this.value);
                                                                        return false;" value='ANTICIPOS'/></a>
                            </li>
                        </security:authorize>
                        <security:authorize access="hasAuthority('PERFIL_REC_PAGACTA')">
                            <li class="clIMn">
                                <a><input type='button' class='btnLink txtLabel' onclick="crearTabNuevo('accionPagoACuenta', this.value);
                                                                        return false;" value='PAGO A CUENTA'/></a>
                            </li>
                        </security:authorize>
                        <security:authorize access="hasAuthority('PERFIL_REC_APLICACION_SALDO_FAVOR_MASIVO')">
                            <li class="clIMn">
                                <a><input type='button' class='btnLink txtLabel' onclick="crearTabNuevo('accionAplicacionSaldoAFavorMasivo', this.value);
                                                                        return false;" value='APLICACIÓN DE SALDO A FAVOR MASIVO'/></a>
                            </li>
                        </security:authorize>
                        <security:authorize access="hasAuthority('PERFIL_REC_PAGAR_COMPROB_ELECTR')">
                            <li class="clIMn">
                                <a><input type='button' class='btnLink txtLabel' onclick="crearTabNuevo('accionPagoComprobanteElectronico', this.value);
                                    return false;" value='PAGAR COMPROBANTE ELECTR&Oacute;NICO'/></a>
                            </li>
                        </security:authorize>
                        <security:authorize access="hasAuthority('PERFIL_REC_AUTORIZAR_ANULACION_PAGOS')">
                           <li class="clIMn">
                                <a><input type='button' class='btnLink txtLabel' onclick="crearTabNuevo('accionAutorizarAnulacionTicketPago', this.value);
                                                                        return false;" value='AUTORIZAR ANULACIÓN DE TICKET DE PAGO'/></a>
                            </li>
                        </security:authorize>
                        <security:authorize access="hasAuthority('PERFIL_REC_ANULAR_PAGOS')">
                           <li class="clIMn">
                                <a><input type='button' class='btnLink txtLabel' onclick="crearTabNuevo('accionAnularTicketPago', this.value);
                                                                        return false;" value='ANULAR TICKET DE PAGO'/></a>
                            </li>
                        </security:authorize>
                    </ul>
                </li>
            </security:authorize>
            <security:authorize access="hasAnyAuthority('PERFIL_REC_PAG_DIG')">
                <li class="clSMn">
                    <a>PAGOS DIGITALES</a>
                    <ul>
                        <security:authorize access="hasAnyAuthority('PERFIL_REC_MOD_AFILIACION_DEBITO_AUTOMATICO')">
                            <li class="clIMn">
                                <a><input type='button' class='btnLink txtLabel' onclick="crearTabNuevo('accionModificarAfiliacionDebitoAutomatico', this.value, '10');
                                                                        return false;" value='MODIFICAR AFILIACI&Oacute;N D&Eacute;BITO AUTOM&Aacute;TICO'></a>
                            </li>
                        </security:authorize>
                        <security:authorize access="hasAnyAuthority('PERFIL_REC_VER_PEDIDO_PAGO_WEB')">
                            <li class="clIMn">
                                <a><input type='button' class='btnLink txtLabel' onclick="crearTabNuevo('accionVerPedidoPagoWeb', this.value, '10');
                                                                        return false;" value='VER PEDIDO PAGO WEB'></a>
                            </li>
                        </security:authorize>
                        <security:authorize access="hasAnyAuthority('PERFIL_REC_VER_PEDIDO_PAGO_QR')">
                            <li class="clIMn">
                                <a><input type='button' class='btnLink txtLabel' onclick="crearTabNuevo('accionVerPedidoPagoQR', this.value, '10');
                                                                        return false;" value='VER PEDIDO PAGO QR'></a>
                            </li>
                        </security:authorize>
                    </ul>
                </li>
            </security:authorize>
            <security:authorize access="hasAuthority('PERFIL_REC_ADMSOL')">
                <li class="clSMn">
                    <a>SOLICITUDES</a>
                    <ul>
                        <security:authorize access="hasAuthority('PERFIL_REC_SOLPEN')">
                            <li class="clIMn">
                                <a><input type='button' class='btnLink txtLabel' onclick="crearTabNuevo('accionMonitorearAvanceSolicitudes', this.value, AREA.RECAUDACION);
                                                                        return false;" value='MONITOREAR AVANCE DE SOLICITUDES'></a>
                            </li>
                        </security:authorize>
                        <security:authorize access="hasAuthority('PERFIL_REC_ATESOL')">
                            <li class="clIMn">
                                <a><input type='button' class='btnLink txtLabel' onclick="crearTabNuevo('accionDerivarSolicitudes', this.value, AREA.RECAUDACION);
                                                                        return false;" value='DERIVAR SOLICITUDES'></a>
                            </li>
                        </security:authorize>
                    </ul>
                </li>
            </security:authorize>
            <security:authorize access="hasAuthority('PERFIL_REC_ADMREC')">
                <li class="clSMn">
                    <a>RECLAMOS, RECONSID., APELACIONES</a>
                    <ul>
                        <security:authorize access="hasAuthority('PERFIL_REC_CONSEGREC')">
                            <li class="clIMn">
                                <a><input type='button' class='btnLink txtLabel' onclick="crearTabNuevo('accionSeguimientoReclamos', this.value);
                                                                        return false;" value='SEGUIMIENTO DE RECLAMOS'></a>
                            </li>
                        </security:authorize>
                        <security:authorize access="hasAuthority('PERFIL_REC_ATEREC')">
                            <li class="clIMn">
                                <a><input type='button' class='btnLink txtLabel' onclick="crearTabNuevo('accionDerivarReclamos', this.value, AREA.RECAUDACION);
                                                                        return false;" value='DERIVAR RECLAMOS'></a>
                            </li>
                        </security:authorize>
                        <security:authorize access="hasAuthority('PERFIL_REC_CONSEGRECREC')">
                            <li class="clIMn">
                                <a><input type='button' class='btnLink txtLabel' onclick="crearTabNuevo('accionSeguimientoRecursoReconsideracion', this.value);
                                                                        return false;" value='SEGUIMIENTO DE RECONSIDERACION'></a>
                            </li>
                        </security:authorize>
                        <security:authorize access="hasAuthority('PERFIL_REC_ATERECREC')">
                            <li class="clIMn">
                                <a><input type='button' class='btnLink txtLabel' onclick="crearTabNuevo('accionDerivarRecursoReconsideracion', this.value, AREA.RECAUDACION);
                                                                        return false;" value='DERIVAR RECONSIDERACION'></a>
                            </li>
                        </security:authorize>
                        <security:authorize access="hasAuthority('PERFIL_REC_CONSEGAPE')">
                            <li class="clIMn">
                                <a><input type='button' class='btnLink txtLabel' onclick="crearTabNuevo('accionSeguimientoRecursoApelacion', this.value);
                                                                        return false;" value='SEGUIMIENTO DE APELACION'></a>
                            </li>
                        </security:authorize>
                        <security:authorize access="hasAuthority('PERFIL_REC_ATERECAPE')">
                            <li class="clIMn">
                                <a><input type='button' class='btnLink txtLabel' onclick="crearTabNuevo('accionDerivarRecursoApelacion',this.value, AREA.RECAUDACION);return false;" value='DERIVAR APELACION'></a>
                            </li>
                        </security:authorize>
                        <security:authorize access="hasAuthority('PERFIL_REC_MONAVAREC')">
                            <li class="clIMn">
                                <a><input type='button' class='btnLink txtLabel' onclick="crearTabNuevo('accionMonitorearAvanceReclamos', this.value, AREA.RECAUDACION);
                                                                        return false;" value='MONITOREAR AVANCE DE RECLAMOS'></a>
                            </li>
                        </security:authorize>
                    </ul>
                </li>
            </security:authorize>
            <security:authorize access="hasAuthority('PERFIL_REC_ADMSOLATEPRO')">
                <li class="clSMn">
                    <a>PROBLEMAS</a>
                    <ul>
                        <security:authorize access="hasAuthority('PERFIL_REC_CONSEGPRO')">
                            <li class="clIMn">
                                <a><input type='button' class='btnLink txtLabel' onclick="crearTabNuevo('accionSeguimientoProblemas', this.value);
                                                                        return false;" value='SEGUIMIENTO DE PROBLEMAS'></a>
                            </li>
                        </security:authorize>
                        <security:authorize access="hasAuthority('PERFIL_REC_ATEPRO')">
                            <li class="clIMn">
                                <a><input type='button' class='btnLink txtLabel' onclick="crearTabNuevo('accionDerivarProblemas', this.value, AREA.RECAUDACION);
                                                                        return false;" value='DERIVAR PROBLEMAS'></a>
                            </li>
                        </security:authorize>
                    </ul>
                </li>
            </security:authorize>
            <security:authorize access="hasAnyAuthority('PERFIL_REC_ADMCIE')">
                <li class="clSMn">
                    <a>CIERRE DIARIO DE CAJA</a>
                    <ul>

                        <security:authorize access="hasAuthority('PERFIL_REC_CIEDIACAJ')">
                            <li class="clIMn">
                                <a><input type='button' class='btnLink txtLabel' onclick="crearTabNuevo('accionCierreCajaDiariaPorCajero', this.value, '10');
                                                                        return false;" value='CIERRE DIARIO - RECAUDADOR'></a>
                            </li>
                        </security:authorize>
                        <security:authorize access="hasAuthority('PERFIL_REC_CIEDIAOFI')">
                            <li class="clIMn">
                                <a><input type='button' class='btnLink txtLabel' onclick="crearTabNuevo('accionCierreCajaDiariaPorOficina', this.value, '10');
                                                                        return false;" value='CIERRE DIARIO - OFICINA' ></a>
                            </li>
                        </security:authorize>
                        <security:authorize access="hasAuthority('PERFIL_REC_CIECAJAUT')">
                            <li class="clIMn">
                                <a><input type='button' class='btnLink txtLabel' onclick="crearTabNuevo('accionCierreCajaRecaudadorAutorizado', this.value, '10');
                                                                        return false;" value='AUTORIZAR CIERRE RECAUDADOR' ></a>
                            </li>
                        </security:authorize>
                        <security:authorize access="hasAuthority('PERFIL_REC_CIESUPAUT')">
                            <li class="clIMn">
                                <a><input type='button' class='btnLink txtLabel' onclick="crearTabNuevo('accionCierreCajaSupervisorAutorizado', this.value, '10');
                                                                        return false;" value='AUTORIZAR CIERRE OFICINA' ></a>
                            </li>
                        </security:authorize>
                    </ul>
                </li>
            </security:authorize>
            <security:authorize access="hasAnyAuthority('PERFIL_REC_ADMREAPCAJA')">
                <li class="clSMn">
                    <a>REAPERTURA DE CAJA</a>
                    <ul>
                        <security:authorize access="hasAuthority('PERFIL_REC_REAPCAJARECAUDADOR')">
                            <li class="clIMn">
                                <a><input type='button' class='btnLink txtLabel' onclick="crearTabNuevo('accionReaperturaCajaDeCajero', this.value, '10');
                                                                        return false;" value='REAPERTURA DE CAJA A RECAUDADOR' ></a>
                            </li>
                        </security:authorize>
                        <security:authorize access="hasAuthority('PERFIL_REC_REAPCAJAAUT')">
                            <li class="clIMn">
                                <a><input type='button' class='btnLink txtLabel' onclick="crearTabNuevo('accionReaperturaCajaRecaudadorAutorizado', this.value, '10');
                                                                        return false;" value='AUTORIZAR REAPERTURA DE CAJA A RECAUDADOR' ></a>
                            </li>
                        </security:authorize>
                    </ul>
                </li>
            </security:authorize>
            <security:authorize access="hasAnyAuthority('PERFIL_REC_TICPAG')">
                <li class="clSMn">
                    <a>TICKETS DE PAGO</a>
                    <ul>
                        <security:authorize access="hasAuthority('PERFIL_REC_CORTIPPAG')">
                            <li class="clIMn">
                                <a><input type='button' class='btnLink txtLabel' onclick="crearTabNuevo('accionCorregirTipoPago', this.value);
                                    return false;" value='CORREGIR TIPO DE PAGO'></a>
                            </li>
                        </security:authorize>
                        <security:authorize access="hasAuthority('PERFIL_REC_VERTICKETPAGO')">
                            <li class="clIMn">
                                <a><input type='button' class='btnLink txtLabel' onclick="crearTabNuevo('accionVerTicketPago', this.value);
                                    return false;" value='VER TICKET DE PAGO'></a>
                            </li>
                        </security:authorize>
                         <security:authorize access="hasAuthority('PERFIL_REC_CAMBIARRECAUDADORTICKETPAGO')">
                            <li class="clIMn">
                                <a><input type='button' class='btnLink txtLabel' onclick="crearTabNuevo('accionCambiarRecuadadorTicketPago', this.value);
                                    return false;" value='CAMBIAR RECAUDADOR TICKET DE PAGO'></a>
                            </li>
                        </security:authorize>    
                    </ul>
                </li>
            </security:authorize>
            <security:authorize access="hasAnyAuthority('PERFIL_REC_DEPOSITOS')">
                <li class="clSMn">
                    <a>DEP&Oacute;SITOS</a>
                    <ul>
                        <security:authorize access="hasAuthority('PERFIL_REC_GENCODDEP')">
                            <li class="clIMn">
                                <a><input type='button' class='btnLink txtLabel' onclick="crearTabNuevo('accionGenerarCodigoDeposito', this.value);
                                    return false;" value='GENERAR C&Oacute;DIGO DEP&Oacute;SITO'></a>
                            </li>
                        </security:authorize>
                        <security:authorize access="hasAuthority('PERFIL_REC_MARASIRECDEP')">
                            <li class="clIMn">
                                <a><input type='button' class='btnLink txtLabel' onclick="crearTabNuevo('accionMarcarAsignarRecDep', 'MARCAR RECAUDACI\xD3N');
                                    return false;" value='MARCAR Y ASIGNAR RECAUDACI&Oacute;N PARA DEP&Oacute;SITO'></a>
                            </li>
                        </security:authorize>
                        <security:authorize access="hasAuthority('PERFIL_REC_GENREMDEP')">
                            <li class="clIMn">
                                <a><input type='button' class='btnLink txtLabel' onclick="crearTabNuevo('accionGenerarRemitoDeposito', this.value);
                                    return false;" value='GENERAR REMITO DE DEP&Oacute;SITO'></a>
                            </li>
                        </security:authorize>
                        <security:authorize access="hasAuthority('PERFIL_REC_REGVOU')">
                            <li class="clIMn">
                                <a><input type='button' class='btnLink txtLabel' onclick="crearTabNuevo('accionRegistrarVoucherInicial', this.value);
                                    return false;" value='REGISTRAR VOUCHERS'></a>
                            </li>
                        </security:authorize>
                        <security:authorize access="hasAuthority('PERFIL_REC_CORVOUDEP')">
                            <li class="clIMn">
                                <a><input type='button' class='btnLink txtLabel' onclick="crearTabNuevo('accionCorregirVoucherDeposito', 'CORREGIR VOUCHER');
                                    return false;" value='CORREGIR VOUCHER DE DEP&Oacute;SITO'></a>
                            </li>
                        </security:authorize>
                        <security:authorize access="hasAuthority('PERFIL_REC_CONVOUDEP')">
                            <li class="clIMn">
                                <a><input type='button' class='btnLink txtLabel' onclick="crearTabNuevo('accionConfirmarVoucherDeposito', 'CONFIRMAR VOUCHER');
                                    return false;" value='CONFIRMAR VOUCHER DE DEP&Oacute;SITO'></a>
                            </li>
                        </security:authorize>
                        <security:authorize access="hasAuthority('PERFIL_REC_CONTICDEPREC')">
                            <li class="clIMn">
                                <a><input type='button' class='btnLink txtLabel' onclick="crearTabNuevo('accionConsultarTicketDepositoRecaudador', this.value);
                                    return false;" value='CONSULTAR TICKET DEP&Oacute;SITO RECAUDADOR'></a>
                            </li>
                        </security:authorize>
                    </ul>
                </li>
            </security:authorize>
            <security:authorize access="hasAuthority('PERFIL_REC_MANTAB')">
                <li class="clSMn">
                    <a>MANTENIMIENTO DE TABLAS</a>
                    <ul>
                        <security:authorize access="hasAuthority('PERFIL_REC_MANREC')">
                            <li class="clIMn">
                                <a><input type='button' class='btnLink txtLabel' onclick="crearTabNuevo('accionMantenimientoRecaudadores', this.value, '10');
                                                                        return false;" value='MANT. DE RECAUDADORES'></a>
                            </li>
                        </security:authorize>
                        <security:authorize access="hasAuthority('PERFIL_REC_MANSUP')">
                            <li class="clIMn">
                                <a><input type='button' class='btnLink txtLabel' onclick="crearTabNuevo('accionMantenimientoSupervisores', this.value, '10');
                                                                        return false;" value='MANT. DE SUPERVISORES'></a>
                            </li>
                        </security:authorize>
                        <security:authorize access="hasAuthority('PERFIL_REC_MANOFIREC')">
                            <li class="clIMn">
                                <a><input type='button' class='btnLink txtLabel' onclick="crearTabNuevo('accionMantenimientoOficinaRecaudacion', this.value, '10');
                                                                        return false;" value='MANT. DE OFIC. RECAUDACION'></a>
                            </li>
                        </security:authorize>
                        <security:authorize access="hasAuthority('PERFIL_REC_MANCARS')">
                            <li class="clIMn">
                                <a><input type='button' class='btnLink txtLabel' onclick="crearTabNuevo('accionMantenimientoCars', this.value, '10');
                                                                        return false;" value='MANT. DE CARS'></a>
                            </li>
                        </security:authorize>
                        <security:authorize access="hasAuthority('PERFIL_REC_MANTABTIP')">
                            <li class="clIMn">
                                <a><input type='button' class='btnLink txtLabel' onclick="crearTabNuevo('accionMantenimientoTablas', this.value, '10');
                                                                        return false;" value='MANT. DE TABLAS TIPO'></a>
                            </li>
                        </security:authorize>
                        <security:authorize access="hasAuthority('PERFIL_REC_MANTABPARA')">
                            <li class="clIMn">
                                <a><input type='button' class='btnLink txtLabel' onclick="crearTabNuevo('accionMantenimientoParametros', this.value, '10');
                                                                        return false;" value='MANT. DE PAR&Aacute;METROS'></a>
                            </li>
                        </security:authorize>
                    </ul>
                </li>
            </security:authorize>
            <security:authorize access="hasAuthority('PERFIL_REC_AUTORIZAR_PAGO_ESPECIAL_RECIBOS')">
                <li class="clIMn">
                    <a><input type='button' class='btnTr2 fg-myMenu-indicator' onclick="crearTabNuevo('accionAutorizarPagoEspecialRecibos', 'AUTORIZAR PAGO ESPECIAL RECIBOS', '10');
                                                                        return false;" value='AUTORIZAR PAGO ESPECIAL RECIBOS'></a>
                </li>
            </security:authorize>
            <security:authorize access="hasAuthority('PERFIL_REC_GENARCBCO')">
                <li class="clIMn">
                    <a><input type='button' class='btnTr2 fg-myMenu-indicator' onclick="crearTabNuevo('accionGenerarArchivoBanco', 'GENERAR ARCHIVO', '10');
                                                                        return false;" value='GENERAR ARCHIVO BANCO'></a>
                </li>
            </security:authorize>
            <security:authorize access="hasAnyAuthority('PERFIL_REC_IMPRIMIR_DUPLICADOS')">
                <li class="clIMn">
                    <a><input type='button' class='btnTr2 fg-myMenu-indicator' onclick="crearTabNuevo('accionDuplicadosRec', this.value, '10');
                                                                        return false;" value='DUPLICADOS RECAUDACION'></a>
                </li>
            </security:authorize>
            <security:authorize access="hasAnyAuthority('PERFIL_REC_CONSULTA_CIERRE_CAJAS')">
                <li class="clIMn">
                    <a><input type='button' class='btnTr2 fg-myMenu-indicator' onclick="crearTabNuevo('accionConsultarCierresCajas', this.value, '10');
                                                                        return false;" value='CIERRE DE CAJAS'></a>
                </li>
            </security:authorize>
            <security:authorize access="hasAnyAuthority('PERFIL_REC_LIQDIA','PERFIL_REC_LIQDIAEJE')">
                <li class="clIMn">
                    <a><input type='button' class='btnTr2 fg-myMenu-indicator' onclick="crearTabNuevo('accionLiquidacionCaja', this.value, '10');
                                                                        return false;" value='LIQUIDACI&Oacute;N DIARIA'></a>
                </li>
            </security:authorize>
            <security:authorize access="hasAuthority('PERFIL_REC_REP')">
                <li class="clIMn">
                    <a><input type='button' class='btnTr2 fg-myMenu-indicator' onclick="crearTabNuevo('accionReportesREC', this.value, '10');
                                                                        return false;" value='REPORTES RECAUDACI&Oacute;N'></a>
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
            <li class="clIMn">
                <a><input type='button' class='btnTr2 fg-myMenu-indicator' onclick="crearTabNuevo('accionAyudaRecaudacion', this.value);
                                                                        return false;" value='AYUDA - RECAUDACI&Oacute;N'></a>
            </li>
        </ul>

    </li>
</security:authorize>