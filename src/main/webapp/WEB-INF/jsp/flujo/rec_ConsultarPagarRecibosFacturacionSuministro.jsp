<%-- 
    Document   : rec_ConsultarPagarRecibosFacturacionSuministro
    Created on : 15/12/2016, 08:11:21 AM
    Author     : jacostap
--%>
<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@taglib prefix="security" uri="http://www.springframework.org/security/tags" %>
<div id="divCancelarReciboFacturacion_CPRFS">
    <div class="toggler">
        <div id="effect" class="ui-widget-content ui-corner-all">
            <p class="titulo1 ui-widget-header ui-corner-all">SISTEMA DE RECAUDACI&Oacute;N - CONSULTA PAGAR RECIBO FACTURACI&Oacute;N</p>
            <table align="center">
                <tr>
                    <td class="tdCent">
                        <div class="h30px">
                            SUMINISTRO &nbsp;
                            <input type="text" id="txtSuminitro_CPRFS" name="txtSuminitro_CPRFS" maxlength="8" size="40"  class="tdCent"  onkeydown="return permiteOnkeyDown(event, 'num')" placeholder="B&Uacute;SQUEDA AVANZADA: CRTL + 3"/>
                            <button type="button" id="btnBuscarRecibo_CPRFS" name="btnBuscarRecibo_CPRFS" >BUSCAR</button>
                            <button type="button" id="btnBuscarAvanzada_CPRFS" name="btnBuscarAvanzada_CPRFS" title="BUSQ. AVANZ.">BUSQ. AVANZ.</button>
                        </div>
                    </td>
                </tr>                
            </table>
            <!--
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
            </table>-->
            <br/>
            <hr><div id="mensaje_CPRFS" class="mensaje"><span class="lbinfo">INGRESE SUMINISTRO</span></div><hr>
            <table width="90%" align="center">
                <thead>
                    <tr><th class="w20"></th><th class="w30"></th> <th class="w15"></th><th class="w30"></th></tr>
                </thead>
                <tbody>
                    <tr>
                        <td>Nro Suministro </td><td><input id="lblNumSuministro_CPRFS" class="txtLabel" colspan="3" disabled /></td>
                        <td>Cod. Catastral</td><td> <input id="lblcodCatastral_CPRFS" class="lbinfo txtLabel" disabled> </input></td>
                    </tr>
                    <tr>
                        <td>Cliente </td><td colspan="3"><input id="lblNumCliente_CPRFS" class="txtLabel" colspan="3" disabled /></td>
                    </tr>
                    <tr>
                        <td>Direcci&oacute;n suministro</td><td colspan="3"><input  id="lblNumDireccion_CPRFS" class="txtLabel"  colspan="3" disabled></td>
                    </tr>
                    <tr>
                        <td>Categor&iacute;a</td><td> <input id="lblCategoriasSuministro_CPRFS" class="lbinfo txtLabel" disabled> </input></td>
                    </tr>
                </tbody>
            </table>
            <table>
                <tr>
                    <td><br/></td>
                </tr>
                <tr>
                   
                    <td class="tdIzq tdTop" colspan="3">
                        <table id="tbDetalle_CPRFS"></table>
                        <div id="ptbDetalle_CPRFS"></div>
                    </td>                    
                    <td></td>
                    <td class="tdDer tdTop">
                        <table id="tbDetalleAplicar_CPRFS"></table>
                        <div id="ptbDetalleAplicar_CPRFS"></div>
                    </td>
                </tr>
<!--                <tr>
                    <td><br /></td>
                </tr>-->
                <tr>
                    <td class="tdIzq" colspan="2"><input type="checkbox" id="chkPagarTodosRecibos_CPRFS" disabled/><label for="chkPagarTodosRecibos_CPRFS">Pagar Todos los Recibos</label></td>
                    <td class="tdIzq" colspan="3"><input type="checkbox" id="chkAplicarTodasRebajas_CPRFS" disabled/><label for="chkAplicarTodasRebajas_CPRFS">Aplicar Todas las Rebajas</label></td>
                </tr>
                <tr>
                    <td align='center' colspan = '5'>
                        <table class="tdCent" width="290">
                            <thead>
                                <tr><th class="w45"></th><th class="w55"></th></tr>
                            </thead>
                            <tr>
                                <td class="tdDer">IMPORTE A PAGAR</td>
                                <td><input id="txtTotalPagar_CPRFS" type="text" size="10" maxlength="10L" class="tdCent fontTotalPagar" readonly/></td>
                            </tr>
                            <tr>
                                <td class="tdDer">REDONDEO APLICADO &nbsp;</td>
                                <td class="tdCent w10 fontRedondeoNuevo" id="lblMontoRedondeo_CPRFS"></td>
                                <td hidden="true"><input id="txtMontoRedondeo_CPRFS" type="text" size="3" maxlength="10L" class="tdCent" readonly/></td>
                            </tr> 
                            <tr>                    
                                <td class="tdDer">IMPORTE ENTREGADO</td>
                                <td><input id="txtImporteEntregado_CPRFS" type="text" size="12" maxlength="10L" class="tdCent" onkeydown="return permiteOnkeyDown(event,'num');" /></td>                    
                            </tr>
                            <tr>
                                <td class="tdDer">VUELTO CALCULADO</td>
                                <td class="tdCent w10 txtLabel fontVueltoRecibo" id="lblVueltoCalculado_CPRFS"></td> 
                            </tr>
                        </table>                        
                    </td> 
                </tr>                
            </table>
        </div>
    </div>
</div>
<div id="dialog-ConfirmarSeleccionReciboPagar_CPRFS" ></div>
<div id="dialog-ConfirmarDeseleccionReciboPagar_CPRFS" ></div>
<input type="hidden" id="txtMesReciboSeleccionado_CPRFS" name="txtMesReciboSeleccionado_CPRFS"/>
<input type="hidden" id="txtAnioReciboSeleccionado_CPRFS" name="txtAnioReciboSeleccionado_CPRFS"/>
<script type="text/javascript">
    inicia_rec_ConsultarPagarRecibosFacturacionSuministro();  
</script>