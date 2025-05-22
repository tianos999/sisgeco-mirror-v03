<%-- 
    Document   : rec_anularTicketPago
    Created on : 18/09/2018, 12:40:57 PM
    Author     : jacostap
--%>

<%@page contentType="text/html" pageEncoding="windows-1252"%>
<div id="divAnulacionTicketPagoANULACIONTP_Rec">
    <div class="toggler">
        <div id="effect" class="ui-widget-content ui-corner-all">
            <p class="titulo1 ui-widget-header ui-corner-all">ANULAR TICKET DE PAGO</p>
            <div class="tdCent w80">
                <label for="txtNumTicketPagoANULACIONTP_Rec">N&deg; TICKET PAGO</label>&ensp;&ensp;
                <input type="text" id="txtTicketPagoANULACIONTP_Rec" maxlength="8" onkeydown="return permiteOnkeyDown(event, 'num');" class="tdCent w25" name="txtTicketPagoANULACIONTP_Rec" />&ensp;&ensp;
                <button type="button" id="btnBuscarANULACIONTP_Rec" name="btnBuscarANULACIONTP_Rec" title="BUSCAR TICKET DE PAGO">BUSCAR</button>
            </div>
            <br/>
            <hr/>
            <div id="mensajeANULACIONTP_Rec" class="mensaje">
                <span class="lbinfo">INGRESE EL N&deg; DE TICKET DE PAGO</span>
            </div>
            <hr/>
            <br/>
            <div id="divDatosTicketPagoANULACIONTP_Rec">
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
                            <td><label for="txtNumTicketPagoANULACIONTP_Rec">N&deg; Ticket</label></td>
                            <td><input type="text" id="txtNumTicketPagoANULACIONTP_Rec" class="txtLabel lblBold" name="txtNumTicketPagoANULACIONTP_Rec" disabled/></td>
                            <td><label for="txtMontoANULACIONTP_Rec">Monto Ticket</label></td>
                            <td><input type="text" id="txtMontoANULACIONTP_Rec" class="txtLabel lblBold" name="txtMontoANULACIONTP_Rec" disabled/></td>
                        </tr>
                        <tr>
                            <td><label for="txtNumInscripcionANULACIONTP_Rec">Suministro</label></td>
                            <td><input type="text" id="txtNumInscripcionANULACIONTP_Rec" class="txtLabel" name="txtNumInscripcionANULACIONTP_Rec" disabled/></td>
                            <td><label for="txtFechaHoraANULACIONTP_Rec">Fecha / Hora</label></td>
                            <td><input type="text" id="txtFechaHoraANULACIONTP_Rec" class="txtLabel" name="txtFechaHoraANULACIONTP_Rec" disabled/></td>
                        </tr>
                        <tr>
                            <td><label for="txtClienteANULACIONTP_Rec">Cliente</label></td>
                            <td colspan="3"><input type="text" id="txtClienteANULACIONTP_Rec" class="txtLabel" name="txtClienteANULACIONTP_Rec" disabled/></td>                            
                        </tr>                        
                        <tr>
                            <td><label for="txtRecaudadorANULACIONTP_Rec">Recaudador</label></td>
                            <td><input type="text" id="txtRecaudadorANULACIONTP_Rec" class="txtLabel" name="txtRecaudadorANULACIONTP_Rec" disabled/></td>                            
                            <td><label for="txtOficinaANULACIONTP_Rec">Oficina</label></td>
                            <td colspan="3"><input type="text" id="txtOficinaANULACIONTP_Rec" class="txtLabel" name="txtOficinaANULACIONTP_Rec" disabled/></td>
                        </tr>
                        <tr>
                            <td><label for="txtIdCierreCajeroANULACIONTP_Rec">Cierre Cajero</label></td>
                            <td><input type="text" id="txtIdCierreCajeroANULACIONTP_Rec" class="txtLabel" name="txtIdCierreCajeroANULACIONTP_Rec" disabled/></td>                            
                            <td><label for="txtIdCorrDepositoComercialANULACIONTP_Rec">Dep&oacute;sito Comerc.</label></td>
                            <td colspan="3"><input type="text" id="txtIdCorrDepositoComercialANULACIONTP_Rec" class="txtLabel" name="txtIdCorrDepositoComercialANULACIONTP_Rec" disabled/></td>
                        </tr>
                        <tr>
                            <td><label for="txtIdTipoPagoANULACIONTP_Rec">Tipo Pago</label></td>
                            <td><input type="text" id="txtIdTipoPagoANULACIONTP_Rec" class="txtLabel" name="txtIdTipoPagoANULACIONTP_Rec" disabled/></td>                            
                            <td><label id="lblNumOperacionANULACIONTP_Rec" for="txtNumOperacionANULACIONTP_Rec"></label></td>
                            <td colspan="3"><input type="text" id="txtNumOperacionANULACIONTP_Rec" class="txtLabel" name="txtNumOperacionANULACIONTP_Rec" disabled/></td>
                        </tr>
                        <tr><td colspan="4">&ensp;</td></tr>
                        <tr>
                            <td colspan="4">
                                <div id="divPagoMixtoANULACIONTP_Rec" class="divTipoPagoANULACIONTP_Rec">
                                    <center><table id="tbListTiposPagosANULACIONTP_Rec"></table></center>
                                </div>    
                            </td>
                        </tr>
                        <tr></tr>
                        <tr></tr>
                        <tr>
                            <td colspan="4">
                                <div id="divRecibosPagadosANULACIONTP_Rec" class="divRecibosPagadosANULACIONTP_Rec">
                                    <center><table id="tbListRecibosPagadosANULACIONTP_Rec"></table></center>
                                </div>    
                            </td>
                        </tr>    
                    </tbody>
                </table>
            </div>
            <br/>
            <table>
                <tr><td><strong>(*) OBSERVACI&Oacute;N </strong></td></tr>
                <tr><td><textarea id="txtObservacionANULACIONTP_Rec" cols="60" rows="5" maxlength="300" class="textUpper"></textarea></td></tr>
            </table>            
            <br/>
            <div>
                <button id="btnNuevoANULACIONTP_Rec">NUEVO</button>           
                <button id="btnAnularANULACIONTP_Rec">ANULAR</button>           
                <button id="btnCerrarANULACIONTP_Rec">CERRAR</button>           
            </div>
        </div>
    </div>
    <input type="hidden" id="txtHMontoANULACIONTP_Rec" name="txtHMontoANULACIONTP_Rec"/>
    <input type="hidden" id="txtHMontoPagoMixtoANULACIONTP_Rec" name="txtHMontoPagoMixtoANULACIONTP_Rec"/>
    <input type="hidden" id="txtHNumTicketPagoANULACIONTP_Rec" name="txtHNumTicketPagoANULACIONTP_Rec"/>
    <input type="hidden" id="txtHFlujoANULACIONTP_Rec" value="${flowExecutionUrl}"/>
    <div id="dialog-confirmarANULACIONTP_Rec" title="MENSAJE DE CONFIRMACI&Oacute;N" class='textUpper'></div>
    <div id="dialog-cancelarANULACIONTP_Rec"></div>
</div>

<script>
    var listasTO_ANULACIONTP_Rec = {
        tipoPagoRecibo: ${listaTipoPagoRecibo}
    };
    $().ready(function () {
        iniciar_rec_anularTicketPago();
    });
</script>
