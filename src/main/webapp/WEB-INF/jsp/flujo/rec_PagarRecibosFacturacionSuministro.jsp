<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@taglib prefix="security" uri="http://www.springframework.org/security/tags" %>
<div id="divCancelarReciboFacturacion_PRFS">
    <div class="toggler">
        <div id="effect" class="ui-widget-content ui-corner-all">
            <p class="titulo1 ui-widget-header ui-corner-all">SISTEMA DE RECAUDACI&Oacute;N - PAGO DE RECIBO FACTURACI&Oacute;N</p>
            <table align="center">
                <security:authorize access="hasAuthority('PERFIL_REC_RECFACPAG_REGULARIZAR')">
                    <tr>
                        <td class="tdCent" colspan="3">
                            <input type="checkbox" id="chkRegularizarPago_PRFS" class="tdMid"/><label for="chkRegularizarPago_PRFS" class="tdMid">REGULARIZAR PAGO ELECTR&Oacute;NICO</label>
                        </td>
                    </tr>
                    <tr>
                        <td class="tdCent" colspan="3">
                            <div class="h20px divSeleccionRecElect_PRFS">
                                RECAUDADOR &nbsp;
                                <input type="text" id="txtDniRecaudador_PRFS" name="txtDniRecaudador_PRFS"  maxlength="8"  class="textUpper tdCent" size="8"/>
                                <input type="text" id="txtNombresRecaudador_PRFS" name="txtNombresRecaudador_PRFS"  maxlength="25"  class="textUpper tdCent" size="45" readonly/>
                            </div>
                        </td>
                    </tr>
                    <tr class="divSeleccionRecElect_PRFS">
                        <td class="tdCent">
                            <label>MOTIVO &nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;</label>
                        </td>
                        <td colspan="2">
                            <textarea class="textUpper" rows="1" cols="63" maxlength="100" id="txtMotivoRegularizacion_PRFS" name="txtMotivoRegularizacion_PRFS"></textarea>
                        </td>
                    </tr>
                </table>
                </security:authorize>
            <table align="center">
                <tr>
                    <td class="tdCent">
                        <div class="h30px">
                            SUMINISTRO &nbsp;
                            <input type="text" id="txtSuminitro_PRFS" name="txtSuminitro_PRFS" maxlength="8" size="40"  class="tdCent"  onkeydown="return permiteOnkeyDown(event, 'num')" placeholder="B&Uacute;SQUEDA AVANZADA: CRTL + 3"/>
                            <button type="button" id="btnBuscarRecibo_PRFS" name="btnBuscarRecibo_PRFS" >BUSCAR</button>
                            <button type="button" id="btnBuscarAvanzada_PRFS" name="btnBuscarAvanzada_PRFS" title="BUSQ. AVANZ.">BUSQ. AVANZ.</button>
                        </div>
                    </td>
                </tr>                
            </table>
            <table>
                <tr>
                    <td><label for="txtIdTipoPago_PRFS" ><b>Tipo de pago</b></label></td>
                    <td><input type="text" id="txtIdTipoPago_PRFS" name="txtIdTipoPago_PRFS"  maxlength="4"  class="textUpper tdCent" size="7" disabled/></td>    
                    <td><input type="text" id="txtDescTipoPago_PRFS" name="txtDescTipoPago_PRFS" maxlength="10" readonly  class="textUpper" disabled/></td>
                    <td id="tdComplementarios_PRFS">
                        <div id="divComplemCheque_PRFS" class="divComplementoTP_PRFS">
                            <label for="txtCodCheque_PRFS" ><b>Cod. Cheque</b></label>&ensp;
                            <input type="text" id="txtCodCheque_PRFS" maxlength="8" size="8" class="tdCent textUpper"  onkeydown="return permiteOnkeyDown(event, 'num_car')" />
                        </div>
                        <div id="divComplemTransferencia_PRFS" class="divComplementoTP_PRFS">
                            <label for="txtCodTransferencia_PRFS" ><b>Cod. Transferencia</b></label>&ensp;
                            <input type="text" id="txtCodTransferencia_PRFS" maxlength="8" size="8" class="tdCent textUpper"  onkeydown="return permiteOnkeyDown(event, 'num_car')" />
                        </div>
                        <div id="divComplemTarjeta_PRFS" class="divComplementoTP_PRFS">
                            <label for="txtNumOperacionPos_PRFS" ><b>Num. Operaci&oacute;n</b></label>&ensp;
                            <input type="text" id="txtNumOperacionPos_PRFS" maxlength="8" size="8"  class="tdCent"  onkeydown="return permiteOnkeyDown(event, 'num')" />
                        </div>
                        <div id="divComplemPagoMixto_PRFS" class="divComplementoTP_PRFS">
                            <button type="button" class="btnTr" id="btnVerDetallesPM_PRFS"><b>Ver Detalles</b></button>
                        </div>
                    </td>
                </tr>
            </table>
            <br/>
            <hr><div id="mensaje_PRFS" class="mensaje"><span class="lbinfo">INGRESE SUMINISTRO</span></div><hr>
            <table width="90%" align="center">
                <thead>
                    <tr><th class="w20"></th><th class="w30"></th> <th class="w15"></th><th class="w30"></th></tr>
                </thead>
                <tbody>
                    <tr>
                        <td>Nro Suministro </td><td><input id="lblNumSuministro_PRFS" class="txtLabel" colspan="3" disabled /></td>
                        <td>Cod. Catastral</td><td> <input id="lblcodCatastral_PRF" class="lbinfo txtLabel" disabled> </input></td>
                    </tr>
                    <tr>
                        <td>Cliente </td><td colspan="3"><input id="lblNumCliente_PRFS" class="txtLabel" colspan="3" disabled /></td>
                    </tr>
                    <tr>
                        <td>Direcci&oacute;n suministro</td><td colspan="3"><input  id="lblNumDireccion_PRFS" class="txtLabel"  colspan="3" disabled></td>
                    </tr>
                    <tr>
                        <td>Categor&iacute;a</td><td> <input id="lblCategoriasSuministro_PRF" class="lbinfo txtLabel" disabled> </input></td>
                    </tr>
                    <tr>
                        <td>Estado Conex. Agua</td><td> <input id="lblSituacionConeAguaSuministro_PRF" class="lbinfo txtLabel" disabled> </input></td>
                    </tr>
                    <tr>
                        <td>Estado Conex. Desag&uuml;e</td><td> <input id="lblSituacionConeDesagueSuministro_PRF" class="lbinfo txtLabel" disabled> </input></td>
                    </tr>
                </tbody>
            </table>
            <table>
                <tr>
                    <td><br/></td>
                </tr>
                <tr>                   
                   
                    <td class="tdIzq tdTop" colspan="3">
                        <table id="tbDetalle_PRFS"></table>
                        <div id="ptbDetalle_PRFS"></div>
                    </td>
                    <td></td>
                    <td class="tdDer tdTop">
                        <table id="tbDetalleAplicar_PRFS"></table>
                        <div id="ptbDetalleAplicar_PRFS"></div>
                    </td>
                </tr>
<!--                <tr>
                    <td><br/></td>
                </tr>-->
                <tr>
                    <td class="tdIzq" colspan="2"><input type="checkbox" id="chkPagarTodosRecibos_PRFS" disabled/><label for="chkPagarTodosRecibos_PRFS">Pagar Todos los Recibos</label></td>
                    <td class="tdIzq" colspan="3"><input type="checkbox" id="chkAplicarTodasRebajas_PRFS" disabled/><label for="chkAplicarTodasRebajas_PRFS">Aplicar Todas las Rebajas</label></td>
                </tr>
                <tr>
                    <td align='center' colspan = '5'>
                        <table class="tdCent" width="290">
                            <thead>
                                <tr><th class="w45"></th><th class="w55"></th></tr>
                            </thead>
                            <tr>
                                <td class="tdDer">IMPORTE A PAGAR &nbsp;</td>
                                <td><input id="txtTotalPagar_PRFS" type="text" size="10" maxlength="10L" class="tdCent fontTotalPagar" readonly/></td>
                                <!--<td><input id="txtTotalPagar2_PRFS" type="text" size="10" maxlength="10L" class="tdCent" readonly/></td>-->
                                <!--<td><input id="txtMontoRedondeo_PRFS" type="text" size="3" maxlength="10L" class="tdCent" readonly/></td>-->
                            </tr>
                            <tr>
                                <td class="tdDer">REDONDEO APLICADO &nbsp;</td>
                                <td class="tdCent w10 fontRedondeoNuevo" id="lblMontoRedondeo_PRFS"></td>
                                <td hidden="true"><input id="txtMontoRedondeo_PRFS" type="text" size="3" maxlength="10L" class="tdCent" readonly/></td>
                            </tr> 
                            <tr>
                                <td class="tdDer">IMPORTE ENTREGADO &nbsp;</td>
                                <td><input id="txtImporteEntregado_PRFS" type="text" size="12" maxlength="10L" class="tdCent" onkeydown="return permiteOnkeyDown(event,'num');"/></td>                                
                            </tr>
                            <tr>
                                <td class="tdDer">VUELTO CALCULADO &nbsp;</td>
                                <td class="tdCent w10 txtLabel fontVueltoRecibo" id="lblVueltoCalculado_PRFS"></td>
                            </tr> 
                        </table>                        
                    </td>                                        
                </tr>
                <!--
                <tr>
                    <td class="tdCent" colspan="5">
                        IMPORTE ENTREGADO &nbsp;
                        <input id="txtImporteEntregado_PRFS" type="text" size="11" maxlength="10L" class="tdCent" onkeydown="return permiteOnkeyDown(event,'num');" />
                    </td>                                        
                </tr>
                <tr>
                    <td class="tdCent" colspan="5">
                        VUELTO CALCULADO &nbsp;
                        <label class="tdCent w10 txtLabel fontVueltoRecibo" id="lblVueltoCalculado_PRFS"></label>
                        <td class="tdCent w10 txtLabel fontVueltoRecibo" id="lblVueltoCalculado_PRFS"></td>
                    </td>                    
                </tr>-->
                <tr>
                    <td><br/></td>
                </tr>
                <security:authorize access="hasAuthority('PERFIL_REC_RECFACPAG')">
                <tr>
                    <td class="tdDer"  colspan="3">
                        <button id="btnPagarRecibo_PRFS" type="button" >PAGAR</button>
                        <input type="hidden" id="idCorrTicketParaDuplicado_PRFS" />
                        <button id="btnImprimirDuplicadoTicket_PRFS" type="button" title="DUPLICADO DE TICKET">TICKET</button>
                    </td>
                </tr>
                </security:authorize>
            </table>

        </div>
    </div>
</div>
 <div id="dialog-ConfirmarReciboPagar_PRFS" ></div> 
<div id="dialog-ConfirmarSeleccionReciboPagar_PRFS" ></div>  
<div id="dialog-ConfirmarDeseleccionReciboPagar_PRFS" ></div>
<div id="dialog-EvaluacionReapertura_PRFS"></div>
<div id="dialog-PagoMixto_PRFS">
    <center>
        <div id="mensajePM_PRFS" class="mensaje"><span class="lbinfo">INGRESE LOS MONTOS Y DETALLES DE CADA TIPO DE PAGO</span></div>
        <table id="tbListTiposPagosPM_PRFS"></table>
    </center>
</div>
<input type="hidden" id="txtMesReciboSeleccionado_PRFS" name="txtMesReciboSeleccionado_PRFS"/>
<input type="hidden" id="txtAnioReciboSeleccionado_PRFS" name="txtAnioReciboSeleccionado_PRFS"/>
<input type="hidden" id="txtHEsCorteDrastico_PRFS" name="txtHEsCorteDrastico_PRFS"/>
<script type="text/javascript">
    var listaTipoPagoRecibo_PRFS =${listaTipoPagoRecibo};
    var listaTipoPagoRecaudadorElect_PRFS = ${listaTipoPagoRecaudadorElect};
    inicia_rec_PagarReciboFacturacionSuministro(${isCajeroCerrado},"${isUsuarioEsRecaudador}","${isCajaDiaAnteriorCerrada}",${listaTipoPagoRecibo},${listaTipoPagoRecaudadorElect},${listaRecaudadoresElectronicos});  
</script>