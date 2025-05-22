<%-- 
    Document   : rec_verPedidoPagoWeb
    Created on : 24/09/2020, 11:30:45 AM
    Author     : LuisGabriel
--%>

<%@page contentType="text/html" pageEncoding="windows-1252"%>
<div id="divVerPedidoPagoWebVPPQR_Rec">
    <div class="toggler">
        <div id="effect" class="ui-widget-content ui-corner-all">
            <p class="titulo1 ui-widget-header ui-corner-all">VER PEDIDO DE PAGO POR QR (BILLETERA VIRTUAL)</p>
            <div class="tdCent w80">
                <label for="txtPedidoVPPQR_Rec">N&deg; PEDIDO</label>&ensp;&ensp;
                <input type="text" id="txtPedidoVPPQR_Rec" maxlength="8" onkeydown="return permiteOnkeyDown(event, 'num');" class="tdCent w25" name="txtPedidoVPPQR_Rec" />&ensp;&ensp;
                <button type="button" id="btnBuscarPedidoVPPQR_Rec" name="btnBuscarPedidoVPPQR_Rec" title="BUSCAR PEDIDO DE PAGO POR QR">BUSCAR</button>
            </div>
            <br/>
            <hr/>
            <div id="mensajeVPPQR_Rec" class="mensaje">
                <span class="lbinfo">INGRESE EL N&deg; DE PEDIDO</span>
            </div>
            <hr/>
            <br/>
            <div id="divDatosPedidoVPPQR_Rec">
                <table class="w80" cellspacing="5">
                    <thead>
                        <tr>
                            <th class="w20"></th>
                            <th class="w20"></th>
                            <th class="w15"></th>
                            <th class="w45"></th>
                        </tr>
                    </thead>
                    <tbody>
                        <tr>
                            <td><label for="txtNumPedidoVPPQR_Rec">N&deg; PEDIDO</label></td>
                            <td><input type="text" id="txtNumPedidoVPPQR_Rec" class="txtLabel datosPedidoVPPQR_Rec" name="txtNumPedidoVPPQR_Rec" disabled/></td>
                            <td colspan="2"></td>
                        </tr>
                        <tr>
                            <td><label for="txtReciboVPPQR_Rec">N&deg; RECIBO</label></td>
                            <td><input type="text" id="txtReciboVPPQR_Rec" class="txtLabel lblBold datosPedidoVPPQR_Rec" name="txtReciboVPPQR_Rec" disabled/></td>
                            <td><label for="txtFechaEmisionReciboVPPQR_Rec">FECHA EMISION RECIBO</label></td>
                            <td><input type="text" id="txtFechaEmisionReciboVPPQR_Rec" class="txtLabel lblBold datosPedidoVPPQR_Rec" name="txtFechaEmisionReciboVPPQR_Rec" disabled /></td>
                        </tr>
                        
                        <tr>
                            <td><label for="txtNumInscripcionVPPQR_Rec">N&deg; SUMINISTRO</label></td>
                            <td><input style="width: 70px;" type="text" id="txtNumInscripcionVPPQR_Rec" class="txtLabel lblBold datosPedidoVPPQR_Rec" name="txtNumInscripcionVPPQR_Rec" readonly/></td>
                            <td><label for="txtDeudaVPPQR_Rec">MONTO</label></td>
                            <td><input type="text" id="txtDeudaVPPQR_Rec" class="txtLabel lblBold datosPedidoVPPQR_Rec" name="txtDeudaVPPQR_Rec" disabled onkeydown="return permiteOnkeyDown(event, 'num');" maxlength="2"/></td>
                        </tr>                    
                        <tr>
                            <td><label for="txtPagoRealizadoVPPQR_Rec">¿RECIBO PAGADO?</label></td>
                            <td><input type="text" id="txtPagoRealizadoVPPQR_Rec" class="txtLabel datosPedidoVPPQR_Rec" name="txtPagoRealizadoVPPQR_Rec" disabled/></td>                            
                            <td><label for="txtFechaPagoRealizadoVPPQR_Rec">FECHA PAGO</label></td>
                            <td><input type="text" id="txtFechaPagoRealizadoVPPQR_Rec" class="txtLabel datosPedidoVPPQR_Rec" name="txtFechaPagoRealizadoVPPQR_Rec" disabled/></td>
                        </tr>
                        <tr>
                            <td><label for="txtTicketPagoVPPQR_Rec">TICKET DE PAGO</label></td>
                            <td><input type="text" id="txtTicketPagoVPPQR_Rec" class="txtLabel datosPedidoVPPQR_Rec" name="txtTicketPagoVPPQR_Rec" disabled/></td>                            
                            <td><label for="txtRecaudadorVPPQR_Rec">RECAUDADOR</label></td>
                            <td><input type="text" id="txtRecaudadorVPPQR_Rec" class="txtLabel datosPedidoVPPQR_Rec" name="txtRecaudadorVPPQR_Rec" disabled/></td>
                        </tr>
                        <tr>
                            <td><label for="txtTipoPagoVPPQR_Rec">TIPO DE PAGO</label></td>
                            <td><input type="text" id="txtTipoPagoVPPQR_Rec" class="txtLabel datosPedidoVPPQR_Rec" name="txtTipoPagoVPPQR_Rec" disabled/></td>                            
                            <td colspan="2"></td>
                        </tr>
                    </tbody>
                </table>
            </div>           
            <br/>
            <div>
                <button id="btnCerrarVPPQR_Rec">CERRAR</button>           
            </div>
        </div>
    </div>
    <input type="hidden" id="txtHFlujoVPPQR_Rec" value="${flowExecutionUrl}"/>
    <div id="dialog-cancelarVPPQR_Rec"></div>
</div>

<script>
    $(document).ready(function () {
        iniciar_rec_verpedidoPagoQR();
    });
</script>
