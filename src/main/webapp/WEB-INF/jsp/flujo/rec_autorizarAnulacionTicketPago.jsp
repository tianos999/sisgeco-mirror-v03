<%-- 
    Document   : rec_autorizarAnulacionTicketPago
    Created on : 18/09/2018, 12:32:14 PM
    Author     : jacostap
--%>

<%@page contentType="text/html" pageEncoding="windows-1252"%>
<div id="divAutorizarAnulacionTicketPagoAATP_Rec">
    <div class="toggler">
        <div id="effect" class="ui-widget-content ui-corner-all">
            <p class="titulo1 ui-widget-header ui-corner-all">AUTORIZAR ANULACIÓN DE TICKET DE PAGO</p>
            <div class="tdCent w80">
                <label for="txtNumTicketPagoAATP_Rec">N&deg; TICKET PAGO</label>&ensp;&ensp;
                <input type="text" id="txtTicketPagoAATP_Rec" maxlength="8" onkeydown="return permiteOnkeyDown(event, 'num');" class="tdCent w25" name="txtTicketPagoAATP_Rec" />&ensp;&ensp;
                <button type="button" id="btnBuscarAATP_Rec" name="btnBuscarAATP_Rec" title="BUSCAR TICKET DE PAGO">BUSCAR</button>
            </div>
            <br/>
            <hr/>
            <div id="mensajeAATP_Rec" class="mensaje">
                <span class="lbinfo">INGRESE EL N&deg; DE TICKET DE PAGO</span>
            </div>
            <hr/>
            <br/>
            <div id="divDatosTicketPagoAATP_Rec">
                <table class="w80" cellspacing="2">
                    <thead>
                        <tr>
                            <th class="w15"></th>
                            <th class="w45"></th>
                            <th class="w15"></th>
                            <th class="w25"></th>
                        </tr>
                    </thead>
                    <tbody>
                        <tr>
                            <td><label for="txtNumTicketPagoAATP_Rec">N&deg; Ticket</label></td>
                            <td><input type="text" id="txtNumTicketPagoAATP_Rec" class="txtLabel lblBold" name="txtNumTicketPagoAATP_Rec" disabled/></td>
                            <td><label for="txtMontoAATP_Rec">Monto Ticket</label></td>
                            <td><input type="text" id="txtMontoAATP_Rec" class="txtLabel lblBold" name="txtMontoAATP_Rec" disabled/></td>
                        </tr>
                        <tr>
                            <td><label for="txtNumInscripcionAATP_Rec">Suministro</label></td>
                            <td><input type="text" id="txtNumInscripcionAATP_Rec" class="txtLabel" name="txtNumInscripcionAATP_Rec" disabled/></td>
                            <td><label for="txtFechaHoraAATP_Rec">Fecha / Hora</label></td>
                            <td><input type="text" id="txtFechaHoraAATP_Rec" class="txtLabel" name="txtFechaHoraAATP_Rec" disabled/></td>
                        </tr>
                        <tr>
                            <td><label for="txtClienteAATP_Rec">Cliente</label></td>
                            <td colspan="3"><input type="text" id="txtClienteAATP_Rec" class="txtLabel" name="txtClienteAATP_Rec" disabled/></td>                            
                        </tr>                        
                        <tr>
                            <td><label for="txtRecaudadorAATP_Rec">Recaudador</label></td>
                            <td><input type="text" id="txtRecaudadorAATP_Rec" class="txtLabel" name="txtRecaudadorAATP_Rec" disabled/></td>                            
                            <td><label for="txtOficinaAATP_Rec">Oficina</label></td>
                            <td colspan="3"><input type="text" id="txtOficinaAATP_Rec" class="txtLabel" name="txtOficinaAATP_Rec" disabled/></td>
                        </tr>
                        <tr>
                            <td><label for="txtIdCierreCajeroAATP_Rec">Cierre Cajero</label></td>
                            <td><input type="text" id="txtIdCierreCajeroAATP_Rec" class="txtLabel" name="txtIdCierreCajeroAATP_Rec" disabled/></td>                            
                            <td><label for="txtIdCorrDepositoComercialAATP_Rec">Dep&oacute;sito Comerc.</label></td>
                            <td colspan="3"><input type="text" id="txtIdCorrDepositoComercialAATP_Rec" class="txtLabel" name="txtIdCorrDepositoComercialAATP_Rec" disabled/></td>
                        </tr>
                        <tr>
                            <td><label for="txtIdTipoPagoAATP_Rec">Tipo Pago</label></td>
                            <td><input type="text" id="txtIdTipoPagoAATP_Rec" class="txtLabel" name="txtIdTipoPagoAATP_Rec" disabled/></td>                            
                            <td><label id="lblNumOperacionAATP_Rec" for="txtNumOperacionAATP_Rec"></label></td>
                            <td colspan="3"><input type="text" id="txtNumOperacionAATP_Rec" class="txtLabel" name="txtNumOperacionAATP_Rec" disabled/></td>
                        </tr>
                        <tr><td colspan="4">&ensp;</td></tr>
                        <tr>
                            <td colspan="4">
                                <div id="divPagoMixtoAATP_Rec" class="divTipoPagoAATP_Rec">
                                    <center><table id="tbListTiposPagosAATP_Rec"></table></center>
                                </div>    
                            </td>
                        </tr>
                        <tr></tr>
                        <tr></tr>
                        <tr>
                            <td colspan="4">
                                <div id="divRecibosPagadosAATP_Rec" class="divRecibosPagadosAATP_Rec">
                                    <center><table id="tbListRecibosPagadosAATP_Rec"></table></center>
                                </div>    
                            </td>
                        </tr>    
                    </tbody>
                </table>
            </div>
            <br/>
            <table>
                <tr><td><strong>(*) OBSERVACI&Oacute;N </strong></td></tr>
                <tr><td><textarea id="txtObservacionAATP_Rec" cols="60" rows="5" maxlength="300" class="textUpper"></textarea></td></tr>
            </table>            
            <br/>
            <div>
                <button id="btnNuevoAATP_Rec">NUEVO</button>           
                <button id="btnAutorizarAATP_Rec">AUTORIZAR</button>           
                <button id="btnCerrarAATP_Rec">CERRAR</button>           
            </div>            
        </div>
    </div>
    <input type="hidden" id="txtHNumTicketPagoAATP_Rec" name="txtHNumTicketPagoAATP_Rec"/>
    <input type="hidden" id="txtHMontoAATP_Rec" name="txtHMontoAATP_Rec"/>
    <input type="hidden" id="txtHMontoPagoMixtoAATP_Rec" name="txtHMontoPagoMixtoAATP_Rec"/>
    <input type="hidden" id="txtHFlujoAATP_Rec" value="${flowExecutionUrl}"/>
    <div id="dialog-confirmarAATP_Rec" title="MENSAJE DE CONFIRMACI&Oacute;N" class='textUpper'></div>
    <div id="dialog-cancelarAATP_Rec"></div>
</div>
<script>
    var listasTO_AATP_Rec = {
        tipoPagoRecibo: ${listaTipoPagoRecibo}
    };
    $().ready(function () {
        iniciar_rec_autorizarAnulacionTicketPago();
    });
</script>
