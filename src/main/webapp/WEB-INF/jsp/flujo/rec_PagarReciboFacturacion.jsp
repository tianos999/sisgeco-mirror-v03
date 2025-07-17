<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@taglib prefix="security" uri="http://www.springframework.org/security/tags" %>
<div id="divCancelarReciboFacturacion">
    <div class="toggler">
        <div id="effect" class="ui-widget-content ui-corner-all">
            <p class="titulo1 ui-widget-header ui-corner-all">SISTEMA DE RECAUDACI&Oacute;N - PAGO DE RECIBO FACTURACI&Oacute;N</p>
            <table align="center">
                <tr>
                    <td><b>Serie</b></td><td><b>N&uacute;mero Recibo</b></td><td><b>Verificaci&oacute;n</b></td><td></td>
                </tr>
                <tr>
                    <td class="tdCent"><input id="txtSerieRecibo_PRF" type="text" size="5" maxlength="3" class="tdCent cl_recibo_PRF" onkeydown="return permiteOnkeyDown(event,'num');" placeholder="F3"/></td>
                    <td class="tdCent"><input id="txtNumeroRecibo_PRF" type="text" size="11" maxlength="8" class="tdCent cl_recibo_PRF" onkeydown="return permiteOnkeyDown(event,'num');" placeholder="B&Uacute;SQUEDA" /></td>
                    <td class="tdCent"><input id="txtVerRecibo_PRF" type="text" size="7" maxlength="2" class="tdCent cl_recibo_PRF"  onkeydown="return permiteOnkeyDown(event,'num');" placeholder="AVANZ."/></td>
                    <td class="tdCent"><button id="btnBuscarRecibo_PRF" type="button" >Buscar</button></td>
                </tr>                
            </table>
            <table>
                <tr>
                    <td><label for="txtIdTipoPago_PRF" ><b>Tipo de pago</b></label></td>
                    <td><input type="text" id="txtIdTipoPago_PRF" name="txtIdTipoPago_PRF"  maxlength="4"  class="textUpper tdCent" size="7" disabled/></td>    
                    <td><input type="text" id="txtDescTipoPago_PRF" name="txtDescTipoPago_PRF" maxlength="10" readonly  class="textUpper" disabled/></td>
                </tr>
            </table>
            <br/>
            <hr><div id="mensaje_PRF" class="mensaje"><span class="lbinfo">INGRESE N&Uacute;MERO DE RECIBO</span></div><hr>
            <table width="90%" align="center">
                <thead>
                    <tr><th class="w20"></th><th class="w30"></th> <th class="w15"></th><th class="w30"></th></tr>
                </thead>
                <tbody>
                    <tr>
                        <td>N&deg; Recibo facturacion </td><td> <input id="lblNumRecibo_PRF" class="lbinfo txtLabel" disabled /></td>
                        <td>Fecha Vencimiento</td><td> <input id="id_fechaVencimiento_PRF" class="lbinfo txtLabel" disabled> </input></td>
                    </tr>
                    <tr>
                        <td>Nro Suministro </td><td colspan="3"><input id="lblNumSuministro_PRF" class="txtLabel" colspan="3" disabled /></td>
                    </tr>
                    <tr>
                        <td>Cliente </td><td colspan="3"><input id="lblNumCliente_PRF" class="txtLabel" colspan="3" disabled /></td>
                    </tr>
                    <tr>
                        <td>Direcci&oacute;n suministro</td><td colspan="3"><input  id="lblNumDireccion_PRF" class="txtLabel"  colspan="3" disabled></td>
                    </tr>
                    <tr>
                        <td id="trEstablecimiento_PRF">&nbsp</td><td id="lbl_establecimiento_PRF" class="txtLabel" colspan="3"></td>
                    </tr>
                </tbody>
            </table>
            <table>
                <tr>
                    <td><br/></td>
                </tr>
                <tr>
                   
                    <td class="tdCent" colspan="3">
                        <table id="tbDetalle_PRF"></table>
                        <div id="ptbDetalle_PRF"></div>
                    </td>
                </tr>
                <tr>
                    <td class="tdDer" >IMPORTE ENTREGADO</td>
                    <td class="tdDer w15" ><input id="txtImporteEntregado_PRF" type="text" size="10" maxlength="5L" class="tdCent" onkeydown="return permiteOnkeyDown(event,'num');" /></td>
                    
                </tr>
                <tr>
                    <td class="tdDer" >VUELTO CALCULADO</td>
                    <td class="tdCent w10 txtLabel fontVueltoRecibo" id="lblVueltoCalculado_PRF"></td> 
                </tr>
                <security:authorize access="hasAuthority('PERFIL_REC_RECFACPAG')">
                <tr>
                    <td class="tdDer"  colspan="3">
                        <button id="btnPagarRecibo_PRF" type="button" >PAGAR</button>
                    </td>
                </tr>
                </security:authorize>
            </table>

        </div>
    </div>
</div>
<div id="dialog-ConfirmarReciboPagar_PRF" ></div>
<div id="dialog-EvaluacionReapertura_PRF"></div>
<script type="text/javascript">
    inicia_rec_PagarReciboFacturacion(${isCajeroCerrado},"${isUsuarioEsRecaudador}","${isCajaDiaAnteriorCerrada}",${listaTipoPagoRecibo});  
</script>