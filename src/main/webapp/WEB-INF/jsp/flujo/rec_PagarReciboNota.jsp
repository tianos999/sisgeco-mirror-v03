<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@taglib prefix="security" uri="http://www.springframework.org/security/tags" %>
<div id="divcancelarReciboNOT">
    <div class="toggler">
        <div id="effect" class="ui-widget-content ui-corner-all">
            <p class="titulo1 ui-widget-header ui-corner-all">SISTEMA DE RECAUDACI&Oacute;N - PAGO DE NOTA</p>
            <table align="center">
                <tr>
                    <td><b>Serie</b></td><td><b>N&uacute;mero Nota</b></td><td><b>Verificaci&oacute;n</b></td><td></td>
                </tr>
                <tr>
                    <td class="tdCent"><input id="txt_codigoreciboNota1" name="txt_codigoreciboNota1" type="text" size="5" maxlength="4" class="tdCent textUpper cl_recibo_PRN" onkeydown="return permiteOnkeyDown(event,'num_car');" placeholder="F3"/></td>
                    <td class="tdCent"><input id="txt_codigoreciboNota2" name="txt_codigoreciboNota2" type="text" size="11" maxlength="8" class="tdCent cl_recibo_PRN" onkeydown="return permiteOnkeyDown(event,'num');" placeholder="B&Uacute;SQUEDA"/></td>
                    <td class="tdCent" align="right"><input id="txt_codigoreciboNota3" name="txt_codigoreciboNota3" type="text" size="7" maxlength="2" class="tdCent cl_recibo_PRN"  onkeydown="return permiteOnkeyDown(event,'num');" placeholder="AVANZ."/></td>
                    <td class="tdCent"><button id="btn_buscarrecibo_CANNOT" type="button" onclick="detallarReciboNota()">Buscar</button></td>
                </tr>
            </table>
            <table>
                <tr>
                    <td><label for="txtIdTipoPago_CANNOT" ><b>Tipo de pago</b></label></td>
                    <td><input type="text" id="txtIdTipoPago_CANNOT" name="txtIdTipoPago_CANNOT"  maxlength="4"  class="textUpper tdCent" size="7" disabled/></td>    
                    <td><input type="text" id="txtDescTipoPago_CANNOT" name="txtDescTipoPago_CANNOT" maxlength="10" readonly=""  class="textUpper" disabled/></td>
                    <td id="tdComplementarios_CANNOT">
                        <div id="divComplemCheque_CANNOT" class="divComplementoTP_CANNOT">
                            <label for="txtCodCheque_CANNOT" ><b>Cod. Cheque</b></label>&ensp;
                            <input type="text" id="txtCodCheque_CANNOT" maxlength="8" size="8" class="tdCent textUpper"  onkeydown="return permiteOnkeyDown(event, 'num_car')" />
                        </div>
                        <div id="divComplemTransferencia_CANNOT" class="divComplementoTP_CANNOT">
                            <label for="txtCodTransferencia_CANNOT" ><b>Cod. Transferencia</b></label>&ensp;
                            <input type="text" id="txtCodTransferencia_CANNOT" maxlength="8" size="8" class="tdCent textUpper"  onkeydown="return permiteOnkeyDown(event, 'num_car')" />
                        </div>
                        <div id="divComplemTarjeta_CANNOT" class="divComplementoTP_CANNOT">
                            <label for="txtNumOperacionPos_CANNOT" ><b>Num. Operaci&oacute;n</b></label>&ensp;
                            <input type="text" id="txtNumOperacionPos_CANNOT" maxlength="8" size="8"  class="tdCent"  onkeydown="return permiteOnkeyDown(event, 'num')" />
                        </div>
                        <div id="divComplemPagoMixto_CANNOT" class="divComplementoTP_CANNOT">
                            <button type="button" class="btnTr" id="btnVerDetallesPM_CANNOT"><b>Ver Detalles</b></button>
                        </div>
                    </td>
                </tr>
            </table>
            <br/>
            <hr><div id="mensaCANNOT" class="mensaje "><span class="lbinfo">INGRESE N&Uacute;MERO DE NOTA</span></div><hr>
            <table width="90%" align="center">
                <thead>
                    <tr><th class="w15"></th><th class="w30"></th> <th class="w15"></th><th class="w30"></th></tr>
                </thead>
                <tbody>
                    <tr>
                        <td>N&deg; Nota </td><td> <input id="id_recan_CANNOT" class="lbinfo txtLabel" disabled> </input></td>
                        <td>N&deg; Solicitud </td><td> <input id="id_solicitud_CANNOT" class="txtLabel" disabled> </input></td>
                    </tr>
                    <tr>
                        <td>Fecha Vencimiento</td><td> <input id="id_fechaVencimiento_CANNOT" class="lbinfo txtLabel" disabled> </input></td>
                    </tr>
                    <tr>
                        <td >Cliente </td><td id="lbl_clienteCANNOT" class="txtLabel" colspan="3"></td>
                    </tr>
                    <tr>
                        <td >Direcci&oacute;n cliente</td><td id="lbl_direccionCANNOT" class="txtLabel" colspan="3"></td>
                    </tr>
                    <tr>
                        <td id="trEstablecimientoCANNOT">Establecimiento</td><td id="lbl_establecimientoCANNOT" class="txtLabel" colspan="3"></td>&nbsp;
                    </tr>
                </tbody>
            </table>
            <table>
                <tr>
                    <td></br></td>
                </tr>
                <tr>
                    <td class="tdCent" colspan="3">
                        <table id="tbDetRecCol_CANNOT"></table>
                        <div id="ptbDetRecCol_CANNOT"></div>
                    </td>
                </tr>
                <tr>
                    <td align="right" colspan="3" >
                        <label for="txtImporteEntregado_PRN">IMPORTE ENTREGADO</label>
                        <input  type="text" id="txtImporteEntregado_PRN" name="txtImporteEntregado_PRN" maxlength="10L" class="tdDer rstGOR_Mac" size="8" onkeydown="return permiteOnkeyDown(event,'num');" >
                    </td>
                </tr>
                <tr>                               
                    <td align="right" colspan="2" >
                        <label for="lblVueltoCalculado_PRN">VUELTO CALCULADO</label></td>
                    <td class="tdCent w10 txtLabel fontVueltoRecibo" id="lblVueltoCalculado_PRN">&nbsp;</td> 
                </tr>
                <security:authorize access="hasAuthority('PERFIL_REC_NOTPAG')">
                    <tr>
                        <td class="tdDer"  colspan="3">
                            <button id="btn_cancelarrecibo_CANNOT" type="button" >PAGAR</button>
                            <input type="hidden" id="idCorrTicketParaDuplicado_CANNOT" />
                            <button id="btnImprimirDuplicadoTicket_CANNOT" type="button" title="DUPLICADO DE TICKET">TICKET</button>
                        </td>
                    </tr>
                </security:authorize>
            </table>
        </div>
    </div>
</div>
<div id="dialog-ConfirmaPagarCANNOT_Cat" ></div> 
<div id="dialog-PagoMixto_CANNOT">
    <center>
        <div id="mensajePM_CANNOT" class="mensaje"><span class="lbinfo">INGRESE LOS MONTOS Y DETALLES DE CADA TIPO DE PAGO</span></div>
        <table id="tbListTiposPagosPM_CANNOT"></table>
    </center>
</div>
<script>
    inicia_rec_PagarReciboNota(${isCajeroCerrado},"${isUsuarioEsRecaudador}","${isCajaDiaAnteriorCerrada}",${listaTipoPagoRecibo});  
</script>