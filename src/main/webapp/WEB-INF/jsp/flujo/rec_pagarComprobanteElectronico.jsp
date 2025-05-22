<%-- 
    Document   : rec_pagarComprobanteElectronico
    Created on : 11/09/2017, 08:38:09 AM
    Author     : root
--%>

<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@taglib prefix="security" uri="http://www.springframework.org/security/tags" %>
<div id="divPagarComprobanteElectronico_Rec">
    <div class="toggler">
        <div id="effect" class="ui-widget-content ui-corner-all">
            <p class="titulo1 ui-widget-header ui-corner-all">SISTEMA DE RECAUDACI&Oacute;N - PAGO DE COMPROBANTE ELECTR&Oacute;NICO</p>
            <table align="center">
                <tr>
                    <td><b>Serie</b></td><td><b>N&uacute;mero Recibo</b></td><td><b>Verificaci&oacute;n</b></td><td></td>
                </tr>
                <tr>
                    <td class="tdCent"><input id="txtSeriePCE_Rec" type="text" size="5" maxlength="4" class="tdCent cl_recibo_PC_Rec textUpper" onkeydown="return permiteOnkeyDown(event,'num_car');"/></td>
                    <td class="tdCent"><input id="txtCodigoPCE_Rec" type="text" size="11" maxlength="8" class="tdCent cl_recibo_PC_Rec" onkeydown="return permiteOnkeyDown(event,'num');"/></td>
                    <td class="tdCent" align="right"><input id="txtVerificacionPCE_Rec" type="text" size="7" maxlength="2" class="tdCent cl_recibo_PC_Rec"  onkeydown="return permiteOnkeyDown(event,'num');"/></td>
                    <td class="tdCent"><button id="btnBuscarPCE_Rec" type="button">Buscar</button></td>
                </tr>
            </table>
            <table>
                <tr>
                    <td><label for="txtIdTipoPagoPCE_Rec"><b>Tipo de pago</b></label></td>
                    <td><input type="text" id="txtIdTipoPagoPCE_Rec" name="txtIdTipoPagoPCE_Rec"  maxlength="4"  class="textUpper tdCent" size="7" disabled/></td>    
                    <td><input type="text" id="txtDescTipoPagoPCE_Rec" name="txtDescTipoPagoPCE_Rec" maxlength="10" readonly  class="textUpper" disabled/></td>
                    <td id="tdComplementariosPCE_Rec">
                        <div id="divComplemChequePCE_Rec" class="divComplementoTPPCE_Rec">
                            <label for="txtCodChequePCE_Rec" ><b>Cod. Cheque</b></label>&ensp;
                            <input type="text" id="txtCodChequePCE_Rec" maxlength="8" size="8" class="tdCent textUpper"  onkeydown="return permiteOnkeyDown(event, 'num_car')" />
                        </div>
                        <div id="divComplemTransferenciaPCE_Rec" class="divComplementoTPPCE_Rec">
                            <label for="txtCodTransferenciaPCE_Rec" ><b>Cod. Transferencia</b></label>&ensp;
                            <input type="text" id="txtCodTransferenciaPCE_Rec" maxlength="8" size="8" class="tdCent textUpper"  onkeydown="return permiteOnkeyDown(event, 'num_car')" />
                        </div>
                        <div id="divComplemTarjetaPCE_Rec" class="divComplementoTPPCE_Rec">
                            <label for="txtNumOperacionPosPCE_Rec" ><b>Num. Operaci&oacute;n</b></label>&ensp;
                            <input type="text" id="txtNumOperacionPosPCE_Rec" maxlength="8" size="8"  class="tdCent"  onkeydown="return permiteOnkeyDown(event, 'num')" />
                        </div>
                        <div id="divComplemPagoMixtoPCE_Rec" class="divComplementoTPPCE_Rec">
                            <button type="button" class="btnTr" id="btnVerDetallesPMPCE_Rec"><b>Ver Detalles</b></button>
                        </div>
                    </td>
                </tr>
            </table>
            <br/>
            <hr><div id="mensajePCE_Rec" class="mensaje"><span class="lbinfo">INGRESE N&Uacute;MERO DE COMPROBANTE ELECTR&Oacute;NICO</span></div><hr>
            <table width="95%" align="center">
                <thead>
                    <tr><th class="w15"></th><th class="w25"></th> <th class="w15"></th><th class="w15"></th><th class="w15"></th><th class="w15"></th></tr>
                </thead>
                <tbody>
                    <tr>
                        <td>N&deg; Comprobante</td><td><input id="txtNumComprobantePCE_Rec" class="lbinfo txtLabel" disabled /></td>
                        <td>Fecha Emisi&oacute;n</td><td> <input id="txtFechaEmisionPCE_Rec" class="txtLabel" disabled> </input></td>
                        <td>Tipo Comprobante</td><td> <input id="txtTipoComprobantePCE_Rec" class="lbinfo txtLabel" disabled> </input></td>
                    </tr>
                    <tr>
                        <td>Cliente</td><td colspan="3"><input id="txtNombreClientePCE_Rec" class="txtLabel" disabled /></td>
                        <td>Suministro</td><td> <input id="txtNumInscripcionPCE_Rec" class="txtLabel" disabled> </input></td>
                    </tr>
                    <tr>
                        <td>Direcci&oacute;n</td><td colspan="3"><input  id="txtDireccionPCE_Rec" class="txtLabel" disabled></td>
                        <td>Aplica Detracci&oacute;n</td><td> <input id="txtAplicaDetraccionPCE_Rec" class="lbinfo txtLabel" disabled> </input></td>
                    </tr>
                </tbody>
            </table>
            <table>
                <tr>
                    <td></br></td>
                </tr>
                <tr>
                    <td class="tdCent" colspan="3">
                        <table id="tbComprobantesPCE_Rec"></table>
                        <div id="pTbComprobantesPCE_Rec"></div>
                    </td>
                </tr>
                <tr>
                    <td class="tdDer">IMPORTE A PAGAR</td>
                    <td class="tdDer w15" ><input id="txtTotalPagarPCE_Rec" type="text" size="10" maxlength="10L" class="tdCent" readonly/></td>
                </tr>
                <tr>
                    <td class="tdDer"><label for="txtImporteEntregadoPCE_Rec">IMPORTE ENTREGADO</label></td>
                    <td class="tdDer w15" ><input id="txtImporteEntregadoPCE_Rec" type="text" size="10" maxlength="10" class="tdCent" onkeydown="return permiteOnkeyDown(event,'num');" /></td>                    
                </tr>
                <tr>
                    <td class="tdDer">VUELTO CALCULADO</td>
                    <td class="tdCent w10 txtLabel fontVueltoRecibo" id="lblVueltoCalculadoPCE_Rec"></td> 
                </tr>
                <tr>
                    <td class="tdDer"  colspan="3">
                        <button id="btnPagarComprobantePCE_Rec" type="button" name="btnPagarComprobantePCE_Rec">PAGAR</button>
                        <input type="hidden" id="txtHIdCorrTicketDuplicadoPCE_Rec" />
                        <button id="btnImprimirDuplicadoTicketPCE_Rec" type="button" title="DUPLICADO DE TICKET">TICKET</button>
                    </td>
                </tr>
            </table>
        </div>
    </div>
</div>
<div id="dialog-ConfirmarReciboPagarPCE_Rec" ></div>  
<div id="dialog-PagoMixtoPCE_Rec">
    <center>
        <div id="mensajePMPCE_Rec" class="mensaje"><span class="lbinfo">INGRESE LOS MONTOS Y DETALLES DE CADA TIPO DE PAGO</span></div>
        <table id="tbListTiposPagosPMPCE_Rec"></table>
    </center>
</div>
<script type="text/javascript">
    var datosPCE_Rec = {
        isCajeroCerrado: ${isCajeroCerrado},
        isUsuarioEsRecaudador: "${isUsuarioEsRecaudador}",
        isCajaDiaAnteriorCerrada: "${isCajaDiaAnteriorCerrada}",
        listaTipoPagoRecibo: ${listaTipoPagoRecibo}
    };
    iniciarPagoComprobanteElectronico(); 
    $(document).ready(function(){
        afterReadyPagoComprobanteElectronico();
    });
</script>
