<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@taglib prefix="security" uri="http://www.springframework.org/security/tags" %>
<div id="divcancelarReciboREC">
    <div class="toggler">
        <div id="effect" class="ui-widget-content ui-corner-all">
            <p class="titulo1 ui-widget-header ui-corner-all">SISTEMA DE RECAUDACI&Oacute;N - PAGO DE RECIBO COLATERAL</p>
            <table align="center">
                <tr>
                    <td><b>Serie</b></td><td><b>N&uacute;mero Recibo</b></td><td><b>Verificaci&oacute;n</b></td><td></td>
                </tr>
                <tr>
                    <td class="tdCent"><input id="txt_codigoreciboREC1" type="text" size="5" maxlength="4" class="tdCent textUpper cl_recibo_PRC" onkeydown="return permiteOnkeyDown(event,'num_car');" placeholder="F3"/></td>
                    <td class="tdCent"><input id="txt_codigoreciboREC2" type="text" size="11" maxlength="8" class="tdCent cl_recibo_PRC" onkeydown="return permiteOnkeyDown(event,'num');" placeholder="B&Uacute;SQUEDA"/></td>
                    <td class="tdCent" align="right"><input id="txt_codigoreciboREC3" type="text" size="7" maxlength="2" class="tdCent cl_recibo_PRC"  onkeydown="return permiteOnkeyDown(event,'num');" placeholder="AVANZ."/></td>
                    <td class="tdCent"><button id="btn_buscarrecibo_CANREC" type="button" onclick="detallarrecibo()">Buscar</button></td>
                </tr>
            </table>
            <table>
                <tr>
                    <td><label for="txtIdTipoPago_CANREC" ><b>Tipo de pago</b></label></td>
                    <td><input type="text" id="txtIdTipoPago_CANREC" name="txtIdTipoPago_CANREC"  maxlength="4"  class="textUpper tdCent" size="7" disabled/></td>    
                    <td><input type="text" id="txtDescTipoPago_CANREC" name="txtDescTipoPago_CANREC" maxlength="10" readonly=""  class="textUpper" disabled/></td>
                    <td id="tdComplementarios_CANREC">
                        <div id="divComplemCheque_CANREC" class="divComplementoTP_CANREC">
                            <label for="txtCodCheque_CANREC" ><b>Cod. Cheque</b></label>&ensp;
                            <input type="text" id="txtCodCheque_CANREC" maxlength="8" size="8" class="tdCent textUpper"  onkeydown="return permiteOnkeyDown(event, 'num_car')" />
                        </div>
                        <div id="divComplemTransferencia_CANREC" class="divComplementoTP_CANREC">
                            <label for="txtCodTransferencia_CANREC" ><b>Cod. Transferencia</b></label>&ensp;
                            <input type="text" id="txtCodTransferencia_CANREC" maxlength="8" size="8" class="tdCent textUpper"  onkeydown="return permiteOnkeyDown(event, 'num_car')" />
                        </div>
                        <div id="divComplemTarjeta_CANREC" class="divComplementoTP_CANREC">
                            <label for="txtNumOperacionPos_CANREC" ><b>Num. Operaci&oacute;n</b></label>&ensp;
                            <input type="text" id="txtNumOperacionPos_CANREC" maxlength="8" size="8"  class="tdCent"  onkeydown="return permiteOnkeyDown(event, 'num')" />
                        </div>
                        <div id="divComplemPagoMixto_CANREC" class="divComplementoTP_CANREC">
                            <button type="button" class="btnTr" id="btnVerDetallesPM_CANREC"><b>Ver Detalles</b></button>
                        </div>
                    </td>
                </tr>
            </table>
            <br/>
            <hr><div id="mensaCANREC" class="mensaje "><span class="lbinfo">INGRESE N&Uacute;MERO DE RECIBO COLATERAL</span></div><hr>
            <table width="90%" align="center">
                <thead>
                    <tr><th class="w15"></th><th class="w30"></th> <th class="w15"></th><th class="w30"></th></tr>
                </thead>
                <tbody>
                    <tr>
                        <td>N&deg; Recibo colateral</td><td> <input id="id_recan_CANREC" class="lbinfo txtLabel" disabled></input></td>
                        <td>N&deg; Solicitud </td><td> <input id="id_solicitud_CANREC" class="txtLabel" disabled> </input></td>                        
                    </tr>
                    <tr>
                        <td>Fecha Vencimiento</td><td> <input id="id_fechaVencimiento_CANREC" class="lbinfo txtLabel" disabled> </input></td>
                    </tr>
                    <tr>
                        <td >Cliente </td><td id="lbl_clienteCANREC" class="txtLabel" colspan="3"></td>
                    </tr>
                    <tr>
                        <td >Direcci&oacute;n cliente</td><td id="lbl_direccionCANREC" class="txtLabel" colspan="3"></td>
                    </tr>
                    <tr>
                        <td id="trEstablecimientoCANREC">Establecimiento</td><td id="lbl_establecimientoCANREC" class="txtLabel" colspan="3"></td>
                    </tr>                    
                </tbody>
            </table>
            <table>
                <tr>
                    <td></br></td>
                </tr>
                <tr>
                    <td class="tdCent" colspan="3">
                        <table id="tbDetRecCol_CANREC"></table>
                        <div id="ptbDetRecCol_CANREC"></div>
                    </td>
                </tr>
                <tr>
                    <td class="tdDer" >IMPORTE ENTREGADO</td>
                    <td class="tdDer w15" ><input id="txtImporteEntregado_CANREC" type="text" size="10" maxlength="10" class="tdCent" onkeydown="return permiteOnkeyDown(event,'num');" /></td>                    
                </tr>
                <tr>
                    <td class="tdDer" >VUELTO CALCULADO</td>
                    <td class="tdCent w10 txtLabel fontVueltoRecibo" id="lblVueltoCalculado_CANREC"></td> 
                </tr>
                <security:authorize access="hasAuthority('PERFIL_REC_RECCOLPAG')">
                    <tr>
                        <td class="tdDer"  colspan="3">
                            <button id="btn_cancelarrecibo_CANREC" type="button" >PAGAR</button>
                            <input type="hidden" id="idCorrTicketParaDuplicado_CANREC" />
                            <button id="btnImprimirDuplicadoTicket_CANREC" type="button" title="DUPLICADO DE TICKET">TICKET</button>
                        </td>
                    </tr>
                </security:authorize>
            </table>
        </div>
    </div>
</div>
<div id="dialog-ConfirmaPagarCANREC_Cat" ></div>  
<div id="dialog-PagoMixto_CANREC">
    <center>
        <div id="mensajePM_CANREC" class="mensaje"><span class="lbinfo">INGRESE LOS MONTOS Y DETALLES DE CADA TIPO DE PAGO</span></div>
        <table id="tbListTiposPagosPM_CANREC"></table>
    </center>
</div>
<script type="text/javascript">
    inicia_rec_PagarReciboColateral(${isCajeroCerrado},"${isUsuarioEsRecaudador}","${isCajaDiaAnteriorCerrada}",${listaTipoPagoRecibo});  
</script>