<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@taglib prefix="security" uri="http://www.springframework.org/security/tags" %>
<div id="divCancelarReciboSaneamiento">
    <div class="toggler">
        <div id="effect" class="ui-widget-content ui-corner-all">
            <p class="titulo1 ui-widget-header ui-corner-all">SISTEMA DE RECAUDACI&Oacute;N - PAGO DE RECIBO EN SANEAMIENTO</p>
            <table align="center">
                <tr>
                    <td><b>Serie</b></td><td><b>N&uacute;mero Recibo</b></td><td><b>Verificaci&oacute;n</b></td><td></td>
                </tr>
                <tr>
                    <td class="tdCent"><input id="txtSerieRecibo_PRS" type="text" size="5" maxlength="4" class="tdCent textUpper" onkeydown="return permiteOnkeyDown(event,'num_car');" /></td>
                    <td class="tdCent"><input id="txtNumeroRecibo_PRS" type="text" size="11" maxlength="8" class="tdCent" onkeydown="return permiteOnkeyDown(event,'num');" /></td>
                    <td class="tdCent"><input id="txtVerRecibo_PRS" type="text" size="7" maxlength="2" class="tdCent"  onkeydown="return permiteOnkeyDown(event,'num');" /></td>
                    <td class="tdCent"><button id="btnBuscarRecibo_PRS" type="button" >Buscar</button></td>
                </tr>                
            </table>
            <table>
                <tr>
                    <td><label for="txtIdTipoPago_PRS" ><b>Tipo de pago</b></label></td>
                    <td><input type="text" id="txtIdTipoPago_PRS" name="txtIdTipoPago_PRS"  maxlength="4"  class="textUpper tdCent" size="7" disabled/></td>    
                    <td><input type="text" id="txtDescTipoPago_PRS" name="txtDescTipoPago_PRS" maxlength="10" readonly  class="textUpper" disabled/></td>
                </tr>
            </table>
            <br/>
            <hr><div id="mensaje_PRS" class="mensaje"><span class="lbinfo">INGRESE N&Uacute;MERO DE RECIBO</span></div><hr>
            <table width="90%" align="center">
                <thead>
                    <tr><th class="w20"></th><th class="w30"></th> <th class="w15"></th><th class="w30"></th></tr>
                </thead>
                <tbody>
                    <tr>
                        <td>N&deg; Recibo facturacion </td><td> <input id="lblNumRecibo_PRS" class="lbinfo txtLabel" disabled /></td>
                    </tr>
                    <tr>
                        <td >Cliente </td><td colspan="3"><input id="lblNumCliente_PRS" class="txtLabel" colspan="3" disabled /></td>
                    </tr>
                    <tr>
                        <td >Direcci&oacute;n suministro</td><td colspan="3"><input  id="lblNumDireccion_PRS" class="txtLabel"  colspan="3" disabled></td>
                    </tr>
                    <tr>
                        <td id="trEstablecimiento_PRS">&nbsp</td><td id="lbl_establecimiento_PRS" class="txtLabel" colspan="3"></td>&nbsp;
                    </tr>
                </tbody>
            </table>
            <table>
                <tr>
                    <td><br/></td>
                </tr>
                <tr>
                   
                    <td class="tdCent" colspan="3">
                        <table id="tbDetalle_PRS"></table>
                        <div id="ptbDetalle_PRS"></div>
                    </td>
                </tr>
                <tr>
                    <td class="tdDer" >IMPORTE ENTREGADO</td>
                    <td class="tdDer w15" ><input id="txtImporteEntregado_PRS" type="text" size="10" maxlength="10L" class="tdCent" onkeydown="return permiteOnkeyDown(event,'num');" /></td>
                    
                </tr>
                <tr>
                    <td class="tdDer" >VUELTO CALCULADO</td>
                    <td class="tdCent w10 txtLabel fontVueltoRecibo" id="lblVueltoCalculado_PRS"></td> 
                </tr>
                <security:authorize access="hasAuthority('PERFIL_REC_SANEAPAGO')">
                <tr>
                    <td class="tdDer"  colspan="3">
                        <button id="btnPagarRecibo_PRS" type="button" >PAGAR</button>
                    </td>
                </tr>
                </security:authorize>
            </table>

        </div>
    </div>
</div>
<div id="dialog-ConfirmarReciboPagar_PRS" ></div>  
<script type="text/javascript">
    inicia_rec_PagarReciboSaneamiento(${isCajeroCerrado},"${isUsuarioEsRecaudador}","${isCajaDiaAnteriorCerrada}",${listaTipoPagoRecibo});  
</script>