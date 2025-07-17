<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@taglib prefix="security" uri="http://www.springframework.org/security/tags" %>
<div id="divPagarAnticipo_Rec">
    <div class="toggler">
        <div id="effect" class="ui-widget-content ui-corner-all">
            <p class="titulo1 ui-widget-header ui-corner-all">SISTEMA DE RECAUDACI&Oacute;N - PAGO ANTICIPO</p>
            <table align="center">
                <tr>
                    <td class="tdCent">
                        <div class="h30px">
                            SUMINISTRO &nbsp;
                            <input type="text" id="txtSuminitroPA_Rec" name="txtSuminitroPA_Rec" maxlength="8" size="40"  class="tdCent"  onkeydown="return permiteOnkeyDown(event, 'num')" placeholder="B&Uacute;SQUEDA AVANZADA: CRTL + 3"/>
                            <button type="button" id="btnBuscarPA_Rec" name="btnBuscarPA_Rec" >BUSCAR</button>
                        </div>
                    </td>
                </tr>                
            </table>
            <table>
                <tr>
                    <td><label for="txtIdTipoPagoPA_Rec" ><b>Tipo de pago</b></label></td>
                    <td><input type="text" id="txtIdTipoPagoPA_Rec" name="txtIdTipoPagoPA_Rec"  maxlength="4"  class="textUpper tdCent" size="7" disabled/></td>    
                    <td><input type="text" id="txtDescTipoPagoPA_Rec" name="txtDescTipoPagoPA_Rec" maxlength="10" readonly  class="textUpper" disabled/></td>
                    <td id="tdComplementariosPA_Rec">
                        <div id="divComplemChequePA_Rec" class="divComplementoTPPA_Rec">
                            <label for="txtCodChequePA_Rec" ><b>Cod. Cheque</b></label>&ensp;
                            <input type="text" id="txtCodChequePA_Rec" maxlength="8" size="8" class="tdCent textUpper"  onkeydown="return permiteOnkeyDown(event, 'num_car')" />
                        </div>
                        <div id="divComplemTransferenciaPA_Rec" class="divComplementoTPPA_Rec">
                            <label for="txtCodTransferenciaPA_Rec" ><b>Cod. Transferencia</b></label>&ensp;
                            <input type="text" id="txtCodTransferenciaPA_Rec" maxlength="8" size="8" class="tdCent textUpper"  onkeydown="return permiteOnkeyDown(event, 'num_car')" />
                        </div>
                        <div id="divComplemTarjetaPA_Rec" class="divComplementoTPPA_Rec">
                            <label for="txtNumOperacionPosPA_Rec" ><b>Num. Operaci&oacute;n</b></label>&ensp;
                            <input type="text" id="txtNumOperacionPosPA_Rec" maxlength="8" size="8"  class="tdCent"  onkeydown="return permiteOnkeyDown(event, 'num')" />
                        </div>
                        <div id="divComplemPagoMixtoPA_Rec" class="divComplementoTPPA_Rec">
                            <button type="button" class="btnTr" id="btnVerDetallesPMPA_Rec"><b>Ver Detalles</b></button>
                        </div>
                    </td>
                </tr>
            </table>
            <br/>
            <hr><div id="mensajePA_Rec" class="mensaje"><span class="lbinfo">INGRESE SUMINISTRO</span></div><hr>
            <table width="85%" align="center">
                <thead>
                    <tr><th class="w20"></th><th class="w30"></th> <th class="w15"></th><th class="w30"></th></tr>
                </thead>
                <tbody>
                    <tr>
                        <td>Suministro</td><td><input id="lblNumSuministroPA_Rec" class="txtLabel" disabled /></td>
                        <td>Cod. Catastral</td><td> <input id="lblcodCatastralPA_Rec" class="lbinfo txtLabel" disabled> </input></td>
                    </tr>
                    <tr>
                        <td>Cliente</td><td colspan="3"><input id="lblNumClientePA_Rec" class="txtLabel" disabled /></td>
                    </tr>
                    <tr>
                        <td>Direcci&oacute;n Suministro</td><td colspan="3"><input  id="lblNumDireccionPA_Rec" class="txtLabel" disabled></td>
                    </tr>
                </tbody>
            </table>
            <table width="85%" class="tdCent" cellspacing="5">            
                    <tr>
                        <td colspan="6" class="tdIzq">
                            <strong>
                                <input type="checkbox" id="chkFlagRecibosPA_Rec" name="chkFlagRecibosPA_Rec" class="tdMid" />
                                <label for="chkFlagRecibosPA_Rec" class="tdMid">RECIBOS</label>
                                <hr/>
                            </strong>
                            <div id="divRecibosPA_Rec">
                                <br />
                                <table id="tblRecibosPA_Rec"></table>
                                <div id="pTblRecibosPA_Rec"></div>
                            </div>
                        </td>
                    </tr> 
                    <tr>
                        <td><br/></td>
                    </tr>
                    <tr>
                        <td colspan="6" class="tdIzq">
                            <strong>DETALLE DEL PAGO ANTICIPO</strong>
                            <hr/>
                        </td>
                    </tr>
                    <tr>
                <input type="hidden" id="hddIdCorrRecFacPA_Rec" name="hddIdCorrRecFacPA_Rec" />
                <td class="tdDer">IMPORTE PAGO ANTICIPO</td>
                <td class="tdIzq w15" ><input id="txtTotalPagarPA_Rec" type="text" size="11" maxlength="10L" class="tdCent" placeholder="000.00"/></td>                    
                <td class="tdDer">IMPORTE ENTREGADO</td>
                <td class="tdIzq w15" ><input id="txtImporteEntregadoPA_Rec" type="text" size="11" maxlength="10L" class="tdCent" onkeydown="return permiteOnkeyDown(event,'num');" /></td>
                <td class="tdDer">VUELTO CALCULADO</td>
                <td class="tdIzq w10 txtLabel fontVueltoRecibo" id="lblVueltoCalculadoPA_Rec"></td> 
                </tr>
                <security:authorize access="hasAuthority('PERFIL_REC_RECANTPAG')">
                    <tr>
                        <td class="tdCent"  colspan="6">
                            <button id="btnPagarAnticipoPA_Rec" type="button" >PAGAR</button>
                            <input type="hidden" id="idCorrTicketParaDuplicadoPA_Rec" />
                            <button id="btnImprimirDuplicadoTicketPA_Rec" type="button" title="DUPLICADO DE TICKET">TICKET</button>
                        </td>
                    </tr>
                </security:authorize> 
            </table>

        </div>
    </div>
</div>
<div id="dialog-ConfirmarReciboPagarPA_Rec" ></div> 
<div id="dialog-PagoMixtoPA_Rec">
    <center>
        <div id="mensajePMPA_Rec" class="mensaje"><span class="lbinfo">INGRESE LOS MONTOS Y DETALLES DE CADA TIPO DE PAGO</span></div>
        <table id="tbListTiposPagosPMPA_Rec"></table>
    </center>
</div>
<script type="text/javascript">
    var datosPA_Rec = {
        isCajeroCerrado: ${isCajeroCerrado},
        isUsuarioEsRecaudador: "${isUsuarioEsRecaudador}",
        isCajaDiaAnteriorCerrada: "${isCajaDiaAnteriorCerrada}",
        listaTipoPagoRecibo: ${listaTipoPagoRecibo}
    };
    iniciarPagoAnticipo(); 
    $(document).ready(function(){
        afterReadyPagoAnticipo();
    });
</script>
