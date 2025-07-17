<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@taglib prefix="security" uri="http://www.springframework.org/security/tags" %>
<div id="divPagoACuenta_Rec">
    <div class="toggler">
        <div id="effect" class="ui-widget-content ui-corner-all">
            <p class="titulo1 ui-widget-header ui-corner-all">SISTEMA DE RECAUDACI&Oacute;N - PAGO A CUENTA</p>
            <table align="center">
                <tr>
                    <td class="tdCent">
                        <div class="h30px">
                            SUMINISTRO &nbsp;
                            <input type="text" id="txtSuminitroPAC_Rec" name="txtSuminitroPAC_Rec" maxlength="8" size="40"  class="tdCent"  onkeydown="return permiteOnkeyDown(event, 'num')" placeholder="B&Uacute;SQUEDA AVANZADA: CRTL + 3"/>
                            <button type="button" id="btnBuscarPAC_Rec" name="btnBuscarPAC_Rec" >BUSCAR</button>
                        </div>
                    </td>
                </tr>                
            </table>
            <table>
                <tr>
                    <td><label for="txtIdTipoPagoPAC_Rec" ><b>Tipo de pago</b></label></td>
                    <td><input type="text" id="txtIdTipoPagoPAC_Rec" name="txtIdTipoPagoPAC_Rec"  maxlength="4"  class="textUpper tdCent" size="7" disabled/></td>    
                    <td><input type="text" id="txtDescTipoPagoPAC_Rec" name="txtDescTipoPagoPAC_Rec" maxlength="10" readonly  class="textUpper" disabled/></td>
                    <td id="tdComplementariosPAC_Rec">
                        <div id="divComplemChequePAC_Rec" class="divComplementoTPPAC_Rec">
                            <label for="txtCodChequePAC_Rec" ><b>Cod. Cheque</b></label>&ensp;
                            <input type="text" id="txtCodChequePAC_Rec" maxlength="8" size="8" class="tdCent textUpper"  onkeydown="return permiteOnkeyDown(event, 'num_car')" />
                        </div>
                        <div id="divComplemTransferenciaPAC_Rec" class="divComplementoTPPAC_Rec">
                            <label for="txtCodTransferenciaPAC_Rec" ><b>Cod. Transferencia</b></label>&ensp;
                            <input type="text" id="txtCodTransferenciaPAC_Rec" maxlength="8" size="8" class="tdCent textUpper"  onkeydown="return permiteOnkeyDown(event, 'num_car')" />
                        </div>
                        <div id="divComplemTarjetaPAC_Rec" class="divComplementoTPPAC_Rec">
                            <label for="txtNumOperacionPosPAC_Rec" ><b>Num. Operaci&oacute;n</b></label>&ensp;
                            <input type="text" id="txtNumOperacionPosPAC_Rec" maxlength="8" size="8"  class="tdCent"  onkeydown="return permiteOnkeyDown(event, 'num')" />
                        </div>
                        <div id="divComplemPagoMixtoPAC_Rec" class="divComplementoTPPAC_Rec">
                            <button type="button" class="btnTr" id="btnVerDetallesPMPAC_Rec"><b>Ver Detalles</b></button>
                        </div>
                    </td>
                </tr>
            </table>
            <br/>
            <hr><div id="mensajePAC_Rec" class="mensaje"><span class="lbinfo">INGRESE SUMINISTRO</span></div><hr>
            <table width="85%" align="center">
                <thead>
                    <tr><th class="w20"></th><th class="w30"></th> <th class="w15"></th><th class="w30"></th></tr>
                </thead>
                <tbody>
                    <tr>
                        <td>Suministro</td><td><input id="lblNumSuministroPAC_Rec" class="txtLabel" disabled /></td>
                        <td>Cod. Catastral</td><td> <input id="lblcodCatastralPAC_Rec" class="lbinfo txtLabel" disabled> </input></td>
                    </tr>
                    <tr>
                        <td>Cliente</td><td colspan="3"><input id="lblNumClientePAC_Rec" class="txtLabel" disabled /></td>
                    </tr>
                    <tr>
                        <td>Direcci&oacute;n Suministro</td><td colspan="3"><input  id="lblNumDireccionPAC_Rec" class="txtLabel" disabled></td>
                    </tr>
                </tbody>
            </table>
            <table width="85%" class="tdCent">
                <tr>
                    <td colspan="6" class="tdIzq">
                        <strong>
                            <input type="checkbox" id="chkFlagRecibosPAC_Rec" name="chkFlagRecibosPAC_Rec" class="tdMid" />
                            <label for="chkFlagRecibosPAC_Rec" class="tdMid">RECIBOS</label>
                            <hr/> 
                        </strong>
                        <div id="divRecibosPAC_Rec">
                            <br />
                            <table id="tblRecibosPAC_Rec"></table>
                            <div id="pTblRecibosPAC_Rec"></div>
                        </div>
                    </td>
                </tr>                 
                <tr>
                    <td><br/></td>
                </tr>
                <tr>
                    <td colspan="6" class="tdIzq">
                        <strong>DETALLE DEL PAGO A CUENTA</strong>
                        <hr/>
                    </td>
                </tr>                
                <tr>
                    <input type="hidden" id="hddIdCorrRecFacPAC_Rec" name="hddIdCorrRecFacPAC_Rec" />
                    <td class="tdDer">IMPORTE PAGO A CUENTA</td>
                    <td class="tdIzq w15" ><input id="txtTotalPagarPAC_Rec" type="text" size="11" maxlength="10L" class="tdCent" placeholder="000.00"/></td>                    
                    <td class="tdDer">IMPORTE ENTREGADO</td>
                    <td class="tdIzq w15" ><input id="txtImporteEntregadoPAC_Rec" type="text" size="11" maxlength="10L" class="tdCent" onkeydown="return permiteOnkeyDown(event, 'num');" /></td>
                    <td class="tdDer">VUELTO CALCULADO</td>
                    <td class="tdIzq w10 txtLabel fontVueltoRecibo" id="lblVueltoCalculadoPAC_Rec"></td> 
                </tr>
            <security:authorize access="hasAuthority('PERFIL_REC_PAGACTAPAG')">
                    <tr>
                        <td class="tdCent"  colspan="6">
                            <button id="btnPagoACuentaPAC_Rec" type="button" >PAGAR</button>
                            <input type="hidden" id="idCorrTicketParaDuplicadoPAC_Rec" />
                            <button id="btnImprimirDuplicadoTicketPAC_Rec" type="button" title="DUPLICADO DE TICKET">TICKET</button>
                        </td>
                    </tr>
                </security:authorize>
            </table>

        </div>
    </div>
</div>
<input type="hidden" id="txtHMontoRecPendAnt" name="txtHMontoRecPendAnt"/>
<div id="dialog-ConfirmarReciboPagarPAC_Rec" ></div>  
<div id="dialog-PagoMixtoPAC_Rec">
    <center>
        <div id="mensajePMPAC_Rec" class="mensaje"><span class="lbinfo">INGRESE LOS MONTOS Y DETALLES DE CADA TIPO DE PAGO</span></div>
        <table id="tbListTiposPagosPMPAC_Rec"></table>
    </center>
</div>
<script type="text/javascript">
    var datosPAC_Rec = {
        isCajeroCerrado: ${isCajeroCerrado},
        isUsuarioEsRecaudador: "${isUsuarioEsRecaudador}",
        isCajaDiaAnteriorCerrada: "${isCajaDiaAnteriorCerrada}",
        listaTipoPagoRecibo: ${listaTipoPagoRecibo}
    };
    iniciarPagoACuenta();
    $(document).ready(function () {
        afterReadyPagoACuenta();
    });
</script>
