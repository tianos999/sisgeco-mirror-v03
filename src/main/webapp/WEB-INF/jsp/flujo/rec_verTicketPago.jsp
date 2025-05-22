<%-- 
    Document   : rec_verTicketPago
    Created on : 29/02/2016, 03:44:00 PM
    Author     : Matrix
--%>

<%@page contentType="text/html" pageEncoding="windows-1252"%>
<div id="divCorregirTipPag_Rec">
    <div class="toggler">
        <div id="effect" class="ui-widget-content ui-corner-all">
            <p class="titulo1 ui-widget-header ui-corner-all">VER TICKET DE PAGO</p>
            <div class="tdCent w80">
                <input type="radio" name="rdBuscarTicket_Cat" id="rdBuscarTicketPorIdCorrTicket_Cat" onclick="cargarDivBusqPorTicket_Cat('1');" checked class="tdMid" />
                <label id="lblBuscarTicketPorIdCorrTicket_Cat" for="rdBuscarTicketPorIdCorrTicket_Cat" onclick="cargarDivBusqPorTicket_Cat('1');" class="tdMid"> N° TICKET</label>
                <input type="radio" name="rdBuscarTicket_Cat" id="rdBuscarTicketPorNumDocumento_Cat"onclick="cargarDivBusqPorTicket_Cat('2');" class="tdMid" /> 
                <label id="lblBuscarTicketPorNumDocumento_Cat" for="rdBuscarTicketPorNumDocumento_Cat" onclick="cargarDivBusqPorTicket_Cat('2');" class="tdMid"> N° DOCUMENTO PAGADO</label>
                <br>
                <br>
            </div>
            <div class="tdCent w80">
                <input type="hidden" id="hddIdTipoBusquedaVTP_Cat" value="1" />
                <input type="text" id="txtTicketPagoVTP_Rec" maxlength="16" class="tdCent w25 textUpper" name="txtTicketPagoVTP_Rec" onkeydown="return permiteOnkeyDown(event,'num_car');" />&ensp;&ensp;
                <button type="button" id="btnBuscarVTP_Rec" name="btnBuscarVTP_Rec" title="BUSCAR TICKET DE PAGO">BUSCAR</button>
            </div>
            <br/>
            <hr/>
            <div id="mensajeVTP_Rec" class="mensaje">
                <span class="lbinfo">INGRESE EL N&deg; DE TICKET DE PAGO</span>
            </div>
            <hr/>
            <br/>
            <div id="divDatosTicketPagoVTP_Rec">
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
                            <td><label for="txtNumTicketPagoVTP_Rec">N&deg; Ticket</label></td>
                            <td><input type="text" id="txtNumTicketPagoVTP_Rec" class="txtLabel lblBold" name="txtNumTicketPagoVTP_Rec" disabled/></td>
                            <td><label for="txtMontoVTP_Rec">Monto Ticket</label></td>
                            <td><input type="text" id="txtMontoVTP_Rec" class="txtLabel lblBold" name="txtMontoVTP_Rec" disabled/></td>
                        </tr>
                        <tr>
                            <td><label for="txtNumInscripcionVTP_Rec">Suministro</label></td>
                            <td><input type="text" id="txtNumInscripcionVTP_Rec" class="txtLabel" name="txtNumInscripcionVTP_Rec" disabled/></td>
                            <td><label for="txtFechaHoraVTP_Rec">Fecha / Hora</label></td>
                            <td><input type="text" id="txtFechaHoraVTP_Rec" class="txtLabel" name="txtFechaHoraVTP_Rec" disabled/></td>
                        </tr>
                        <tr>
                            <td><label for="txtClienteVTP_Rec">Cliente</label></td>
                            <td colspan="3"><input type="text" id="txtClienteVTP_Rec" class="txtLabel" name="txtClienteVTP_Rec" disabled/></td>                            
                        </tr>                        
                        <tr>
                            <td><label for="txtRecaudadorVTP_Rec">Recaudador</label></td>
                            <td><input type="text" id="txtRecaudadorVTP_Rec" class="txtLabel" name="txtRecaudadorVTP_Rec" disabled/></td>                            
                            <td><label for="txtOficinaVTP_Rec">Oficina</label></td>
                            <td colspan="3"><input type="text" id="txtOficinaVTP_Rec" class="txtLabel" name="txtOficinaVTP_Rec" disabled/></td>
                        </tr>
                        <tr>
                            <td><label for="txtIdCierreCajeroVTP_Rec">Cierre Cajero</label></td>
                            <td><input type="text" id="txtIdCierreCajeroVTP_Rec" class="txtLabel" name="txtIdCierreCajeroVTP_Rec" disabled/></td>                            
                            <td><label for="txtIdCorrDepositoComercialVTP_Rec">Dep&oacute;sito Comerc.</label></td>
                            <td colspan="3"><input type="text" id="txtIdCorrDepositoComercialVTP_Rec" class="txtLabel" name="txtIdCorrDepositoComercialVTP_Rec" disabled/></td>
                        </tr>
                        <tr>
                            <td><label for="txtIdTipoPagoVTP_Rec">Tipo Pago</label></td>
                            <td><input type="text" id="txtIdTipoPagoVTP_Rec" class="txtLabel" name="txtIdTipoPagoVTP_Rec" disabled/></td>                            
                            <td><label id="lblNumOperacionVTP_Rec" for="txtNumOperacionVTP_Rec"></label></td>
                            <td colspan="3"><input type="text" id="txtNumOperacionVTP_Rec" class="txtLabel" name="txtNumOperacionVTP_Rec" disabled/></td>
                        </tr>
                        <tr><td colspan="4">&ensp;</td></tr>
                        <tr>
                            <td colspan="4">
                                <div id="divPagoMixtoVTP_Rec" class="divTipoPagoVTP_Rec">
                                    <center><table id="tbListTiposPagosVTP_Rec"></table></center>
                                </div>    
                            </td>
                        </tr>
                        <tr></tr>
                        <tr></tr>
                        <tr>
                            <td colspan="4">
                                <div id="divRecibosPagadosVTP_Rec" class="divRecibosPagadosVTP_Rec">
                                    <center><table id="tbListRecibosPagadosVTP_Rec"></table></center>
                                </div>    
                            </td>
                        </tr>    
                    </tbody>
                </table>
            </div>
            <br/>            
        </div>
    </div>    
</div>
<input type="hidden" id="txtHMontoVTP_Rec" name="txtHMontoVTP_Rec"/>
<input type="hidden" id="txtHMontoPagoMixtoVTP_Rec" name="txtHMontoPagoMixtoVTP_Rec"/>
<script>
    var listasTO_VTP_Rec = {
        tipoPagoRecibo: ${listaTipoPagoRecibo}
    };
    $().ready(function () {
        iniciar_rec_verTicketPago();
    });
</script>