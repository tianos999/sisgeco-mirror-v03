<%-- 
    Document   : rec_verTicketPago
    Created on : 29/02/2016, 03:44:00 PM
    Author     : Matrix
--%>

<%@page contentType="text/html" pageEncoding="windows-1252"%>
<div id="divCorregirTipPag_Rec">
    <div class="toggler">
        <div id="effect" class="ui-widget-content ui-corner-all">
            <p class="titulo1 ui-widget-header ui-corner-all">CAMBIAR RECAUDADOR TICKET DE PAGO</p>
            <div class="tdCent w80">
                <input type="radio" name="rdBuscarTicket_Cat" id="rdBuscarTicketPorIdCorrTicket_Cat" onclick="cargarDivBusqPorTicket_Cat('1');" checked class="tdMid" />
                <label id="lblBuscarTicketPorIdCorrTicket_Cat" for="rdBuscarTicketPorIdCorrTicket_Cat" onclick="cargarDivBusqPorTicket_Cat('1');" class="tdMid"> N° TICKET</label>
                <input type="radio" name="rdBuscarTicket_Cat" id="rdBuscarTicketPorNumDocumento_Cat"onclick="cargarDivBusqPorTicket_Cat('2');" class="tdMid"  hidden="true"/> 
                <label id="lblBuscarTicketPorNumDocumento_Cat" for="rdBuscarTicketPorNumDocumento_Cat" onclick="cargarDivBusqPorTicket_Cat('2');" class="tdMid" hidden="true"> N° DOCUMENTO PAGADO</label>
                <br>
                <br>
            </div>
            <div class="tdCent w80">
                <input type="hidden" id="hddIdTipoBusquedaVTP_Cat" value="1" />
                <input type="text" id="txtTicketPagoCRTP_Rec" maxlength="16" class="tdCent w25 textUpper" name="txtTicketPagoCRTP_Rec" onkeydown="return permiteOnkeyDown(event, 'num_car');" />&ensp;&ensp;
                <button type="button" id="btnBuscarCRTP_Rec" name="btnBuscarCRTP_Rec" title="BUSCAR TICKET DE PAGO">BUSCAR</button>
            </div>
            <br/>
            <hr/>
            <div id="mensajeCRTP_Rec" class="mensaje">
                <span class="lbinfo">INGRESE EL N&deg; DE TICKET DE PAGO</span>
            </div>
            <hr/>
            <br/>
            <div id="divDatosTicketPagoCRTP_Rec">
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
                            <td><label for="txtNumTicketPagoCRTP_Rec">N&deg; Ticket</label></td>
                            <td><input type="text" id="txtNumTicketPagoCRTP_Rec" class="txtLabel lblBold" name="txtNumTicketPagoCRTP_Rec" disabled/></td>
                            <td><label for="txtMontoCRTP_Rec">Monto Ticket</label></td>
                            <td><input type="text" id="txtMontoCRTP_Rec" class="txtLabel lblBold" name="txtMontoCRTP_Rec" disabled/></td>
                        </tr>
                        <tr>
                            <td><label for="txtNumInscripcionCRTP_Rec">Suministro</label></td>
                            <td><input type="text" id="txtNumInscripcionCRTP_Rec" class="txtLabel" name="txtNumInscripcionCRTP_Rec" disabled/></td>
                            <td><label for="txtFechaHoraCRTP_Rec">Fecha / Hora</label></td>
                            <td><input type="text" id="txtFechaHoraCRTP_Rec" class="txtLabel" name="txtFechaHoraCRTP_Rec" disabled/></td>
                        </tr>
                        <tr>
                            <td><label for="txtClienteCRTP_Rec">Cliente</label></td>
                            <td colspan="3"><input type="text" id="txtClienteCRTP_Rec" class="txtLabel" name="txtClienteCRTP_Rec" disabled/></td>                            
                        </tr>                        
                        <tr>
                            <td><label for="txtRecaudadorCRTP_Rec">Recaudador</label></td>
                            <td><input type="text" id="txtRecaudadorCRTP_Rec" class="txtLabel" name="txtRecaudadorCRTP_Rec" disabled/></td>                            
                            <td><label for="txtOficinaCRTP_Rec">Oficina</label></td>
                            <td colspan="3"><input type="text" id="txtOficinaCRTP_Rec" class="txtLabel" name="txtOficinaCRTP_Rec" disabled/></td>
                        </tr>
                        <tr>
                            <td><label for="txtIdCierreCajeroCRTP_Rec">Cierre Cajero</label></td>
                            <td><input type="text" id="txtIdCierreCajeroCRTP_Rec" class="txtLabel" name="txtIdCierreCajeroCRTP_Rec" disabled/></td>                            
                            <td><label for="txtIdCorrDepositoComercialCRTP_Rec">Dep&oacute;sito Comerc.</label></td>
                            <td colspan="3"><input type="text" id="txtIdCorrDepositoComercialCRTP_Rec" class="txtLabel" name="txtIdCorrDepositoComercialCRTP_Rec" disabled/></td>
                        </tr>
                        <tr>
                            <td><label for="txtIdTipoPagoCRTP_Rec">Tipo Pago</label></td>
                            <td><input type="text" id="txtIdTipoPagoCRTP_Rec" class="txtLabel" name="txtIdTipoPagoCRTP_Rec" disabled/></td>                            
                            <td><label id="lblNumOperacionCRTP_Rec" for="txtNumOperacionCRTP_Rec"></label></td>
                            <td colspan="3"><input type="text" id="txtNumOperacionCRTP_Rec" class="txtLabel" name="txtNumOperacionCRTP_Rec" disabled/></td>
                        </tr>
                        <tr><td colspan="4">&ensp;</td></tr>
                        <tr>
                            <td colspan="4">
                                <div id="divPagoMixtoCRTP_Rec" class="divTipoPagoCRTP_Rec">
                                    <center><table id="tbListTiposPagosCRTP_Rec"></table></center>
                                </div>    
                            </td>
                        </tr>
                        <tr></tr>
                        <tr></tr>
                        <tr>
                            <td colspan="4">
                                <div id="divRecibosPagadosCRTP_Rec" class="divRecibosPagadosCRTP_Rec">
                                    <center><table id="tbListRecibosPagadosCRTP_Rec"></table></center>
                                </div>    
                            </td>
                        </tr>    
                    </tbody>
                </table>
            </div>
            <br/>    
            <div class="tdCent w80">
                <div class="inLineBlock tdIzq" >
                    (*)DNI RECAUDADOR
                    <input type="text" id="txt_DNIRecauCRTP_Rec"  name="txt_DNIRecauCRTP_Rec" size="10" class="tdCent" /> 
                    <input type="text" id="txt_NombresRecauCRTP_Rec"  name="txt_NombresRecauCRTP_Rec" size="35" readonly="" /> 
                    <button type="button" id="btnCambiarCRTP_Rec" name="btnCambiarCRTP_Rec" title="BUSCAR TICKET DE PAGO">CAMBIAR</button>
                </div>            
            </div>
        </div>
    </div>    
</div>
<input type="hidden" id="txtHMontoCRTP_Rec" name="txtHMontoCRTP_Rec"/>
<input type="hidden" id="txtHMontoPagoMixtoCRTP_Rec" name="txtHMontoPagoMixtoCRTP_Rec"/>
<script>
    var listaRecaudadores = ${listaRecaudadores};
    $().ready(function () {
        iniciar_rec_cambiarRecaudadorTicketPago(listaRecaudadores);
    });
</script>