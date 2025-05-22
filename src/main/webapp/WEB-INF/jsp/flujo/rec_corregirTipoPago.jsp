<%-- 
    Document   : rec_corregirTipoPago
    Created on : 29/02/2016, 03:44:00 PM
    Author     : Matrix
--%>

<%@page contentType="text/html" pageEncoding="windows-1252"%>
<div id="divCorregirTipPag_Rec">
    <div class="toggler">
        <div id="effect" class="ui-widget-content ui-corner-all">
            <p class="titulo1 ui-widget-header ui-corner-all">CORREGIR TIPO DE PAGO</p>
            <div class="tdCent w80">
                <label for="txtNumTicketPagoCTP_Rec">N&deg; TICKET PAGO</label>&ensp;&ensp;
                <input type="text" id="txtTicketPagoCTP_Rec" maxlength="8" onkeydown="return permiteOnkeyDown(event, 'num');" class="tdCent w25" name="txtTicketPagoCTP_Rec" />&ensp;&ensp;
                <button type="button" id="btnBuscarCTP_Rec" name="btnBuscarCTP_Rec" title="BUSCAR TICKET DE PAGO">BUSCAR</button>
            </div>
            <br/>
            <hr/>
            <div id="mensajeCTP_Rec" class="mensaje">
                <span class="lbinfo">INGRESE EL N&deg; DE TICKET DE PAGO A CORREGIR</span>
            </div>
            <hr/>
            <br/>
            <div id="divDatosTicketPagoCTP_Rec">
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
                            <td><label for="txtNumTicketPagoCTP_Rec">N&deg; Ticket</label></td>
                            <td><input type="text" id="txtNumTicketPagoCTP_Rec" class="txtLabel lblBold" name="txtNumTicketPagoCTP_Rec" disabled/></td>
                            <td><label for="txtMontoCTP_Rec">Monto Ticket</label></td>
                            <td><input type="text" id="txtMontoCTP_Rec" class="txtLabel lblBold" name="txtMontoCTP_Rec" disabled/></td>
                        </tr>
                        <tr>
                            <td><label for="txtNumInscripcionCTP_Rec">Suministro</label></td>
                            <td><input type="text" id="txtNumInscripcionCTP_Rec" class="txtLabel" name="txtNumInscripcionCTP_Rec" disabled/></td>
                            <td><label for="txtFechaHoraCTP_Rec">Fecha / Hora</label></td>
                            <td><input type="text" id="txtFechaHoraCTP_Rec" class="txtLabel" name="txtFechaHoraCTP_Rec" disabled/></td>
                        </tr>
                        <tr>
                            <td><label for="txtClienteCTP_Rec">Cliente</label></td>
                            <td colspan="3"><input type="text" id="txtClienteCTP_Rec" class="txtLabel" name="txtClienteCTP_Rec" disabled/></td>                            
                        </tr>                        
                        <tr>
                            <td><label for="txtRecaudadorCTP_Rec">Recaudador</label></td>
                            <td><input type="text" id="txtRecaudadorCTP_Rec" class="txtLabel" name="txtRecaudadorCTP_Rec" disabled/></td>                            
                            <td><label for="txtOficinaCTP_Rec">Oficina</label></td>
                            <td colspan="3"><input type="text" id="txtOficinaCTP_Rec" class="txtLabel" name="txtOficinaCTP_Rec" disabled/></td>
                        </tr>
                        <tr><td colspan="4">&ensp;</td></tr>
                        <tr>
                            <td colspan="4" class="tdCent">
                                <label for="txtIdTipoPagoCTP_Rec" class="lblBold">Tipo Pago</label>&ensp;&ensp;
                                <input type="text" id="txtIdTipoPagoCTP_Rec" class="textUpper tdCent" name="txtIdTipoPagoCTP_Rec" size="5" title="SELECCIONE TIPO DE PAGO A CAMBIAR"/>
                                <input type="hidden" id="hddIdTipoPagoCTP_Rec" class="textUpper tdCent" name="hddIdTipoPagoCTP_Rec" />
                                <input type="hidden" id="hddDetallePagoCTP_Rec" class="textUpper tdCent" name="hddDetallePagoCTP_Rec" />
                                <input type="text" id="txtDescTipoPagoCTP_Rec" name="txtDescTipoPagoCTP_Rec" disabled readonly size="25"/>
                            </td>
                        </tr>
                        <tr><td colspan="4">&ensp;</td></tr>
                        <tr>
                            <td colspan="4" class="tdCent" id="tdTipoPagoCTP_Rec">
                                <div id="divChequeCTP_Rec" class="divTipoPagoCTP_Rec">
                                    <label for="txtCodChequeCTP_Rec" ><b>C&oacute;digo Cheque</b></label>&ensp;
                                    <input type="text" id="txtCodChequeCTP_Rec" maxlength="8" size="20" class="tdCent textUpper"  onkeydown="return permiteOnkeyDown(event, 'num_car')" onkeyup="verificarExpresionOnKeyUp('#txtCodChequeCTP_Rec','^((C)|(CH)|(CH)\\d{1,6})$');" />
                                </div>
                                <div id="divTransferenciaCTP_Rec" class="divTipoPagoCTP_Rec">
                                    <label for="txtCodTransferenciaCTP_Rec" ><b>C&oacute;digo Transferencia</b></label>&ensp;
                                    <input type="text" id="txtCodTransferenciaCTP_Rec" maxlength="8" size="20" class="tdCent textUpper"  onkeydown="return permiteOnkeyDown(event, 'num_car')" onkeyup="verificarExpresionOnKeyUp('#txtCodTransferenciaCTP_Rec','^((T)|(TR)|(TR)\\d{1,6})$');" />
                                </div>
                                <div id="divTarjetaCTP_Rec" class="divTipoPagoCTP_Rec">
                                    <label for="txtNumOperacionPosCTP_Rec" ><b>N&uacute;mero Operaci&oacute;n</b></label>&ensp;
                                    <input type="text" id="txtNumOperacionPosCTP_Rec" maxlength="8" size="20"  class="tdCent"  onkeydown="return permiteOnkeyDown(event, 'num')" />
                                </div>
                                <div id="divPagoMixtoCTP_Rec" class="divTipoPagoCTP_Rec">
                                    <center><table id="tbListTiposPagosCTP_Rec"></table></center>
                                </div>
                            </td>
                        </tr>
                    </tbody>
                </table>
            </div>
            <br/>            
            <div >
                <button id="btnCorregirCTP_Rec" type="button" name="btnCorregirCTP_Rec">CORREGIR</button>
            </div>
        </div>
    </div>    
</div>
<div id="dialog-ConfirmaCorrecionCTP_Rec" ></div>  
<input type="hidden" id="txtHMontoCTP_Rec" name="txtHMontoCTP_Rec"/>
<input type="hidden" id="txtHMontoPagoMixtoCTP_Rec" name="txtHMontoPagoMixtoCTP_Rec"/>
<script>
    var isUsuarioSupervisor = '${isUsuarioEsSupervisor}';
    var montoTotal_CTP_Rec = 0;
    var montoRedondeo_CTP_Rec = 0;
    var listasTO = {
        tipoPagoRecibo: ${listaTipoPagoRecibo}
    };
    $().ready(function(){
        iniciar_rec_corregirTipoPago();
    });
</script>