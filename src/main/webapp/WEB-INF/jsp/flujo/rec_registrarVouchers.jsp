<%@page contentType="text/html" pageEncoding="windows-1252"%>
<%@taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>
<div id="divRegistrarVouchersRV_Rec" style="display: none;">
    <div class="toggler">
        <div id="effect" class="ui-widget-content ui-corner-all">
            <p class="titulo1 ui-widget-header ui-corner-all">VOUCHERS DEL TICKET ${idCorrTicket}</p>
            <hr/>
            <div id="mensajeRV_Rec" class="mensaje">
                <span class="lbinfo">INGRESE LOS DATOS DEL VOUCHER. EN CASO EXISTA M&Aacute;S DE UN VOUCHER DEBE IR AGREG&Aacute;NDOLOS.</span>
            </div>
            <hr/>   
            <div id="divFormularioRegVoucherRV_Rec" class="w90">
                <table cellspacing="5" class="w100">
                    <thead>
                        <tr>
                            <td class="w15"></td><td class="w20"></td><td class="w15">
                            <td class="w5"><td class="w15"></td><td class="w30"></td>
                        </tr>
                    </thead>
                    <tbody>
                        <tr>
                            <td colspan="6" class="borderBottom h30px">
                                <div class="tdIzq20 w70 floatleft" style="padding-top: 5px;"><strong>DATOS DEL VOUCHER</strong></div>
                                <div class="floatright">
                                    <label for="txtIdCorrTicketRV_Rec">Ticket Dep&oacute;sito</label>
                                    <input type="text" id="txtIdCorrTicketRV_Rec" name="txtIdCorrTicketRV_Rec" class="tdCent" disabled readonly size="10" value="${idCorrTicket}"/>
                                </div><br/>
                            </td>
                        </tr>
                        <tr>
                            <td>
                                <label for="txtIdBancoRV_Rec">(*) Banco</label>
                            </td>
                            <td colspan="3">
                                <input type="text" id="txtIdBancoRV_Rec" name="txtIdBancoRV_Rec" size="5" maxlength="7" class="textUpper tdCent"/>
                                <input type="text" name="txtDescBancoRV_Rec" id="txtDescBancoRV_Rec" size="30" readonly/>
                            </td>
                            <td>
                                <label for="txtNumOperacionRV_Rec">(*) N&deg; Operaci&oacute;n</label>
                            </td>
                            <td>
                                <input type="text" id="txtNumOperacionRV_Rec" name="txtNumOperacionRV_Rec" class="tdCent"/>
                            </td>
                        </tr>
                        <tr>
                            <td>
                                <label for="txtIdBancoCtaCteRV_Rec">(*) Cuenta</label>
                            </td>
                            <td colspan="3">
                                <input type="text" name="txtIdBancoCtaCteRV_Rec" id="txtIdBancoCtaCteRV_Rec" size="5" maxlength="7" class="textUpper tdCent"/>
                                <input type="text" name="txtDescBancoCtaCteRV_Rec" id="txtDescBancoCtaCteRV_Rec" size="30" readonly/>
                            </td>
                            <td class="tdChequeRV_Rec">
                                <label for="txtCodigoChequeRV_Rec">(*) Cod. Cheque</label>
                            </td>
                            <td class="tdChequeRV_Rec">
                                <input type="hidden" id="txtIdCorrChequeRV_Rec" name="txtIdCorrChequeRV_Rec" value="${idCorrCheque}"/>
                                <input type="text" id="txtCodigoChequeRV_Rec" name="txtCodigoChequeRV_Rec" class="tdCent" disabled readonly size="10" value="${codigoCheque}"/>
                            </td>
                        </tr>
                        <tr>
                            <td>
                                <label for="txtFechaDepositoRV_Rec">(*) Fecha Dep&oacute;sito</label>
                            </td>
                            <td>
                                <input type="text" id="txtFechaDepositoRV_Rec" name="txtFechaDepositoRV_Rec" size="17" class="tdCent" maxlength="10" placeholder="dd/mm/yyyy"/>
                            </td>
                            <td colspan="3" class="tdCent">
                                <label for="txtHoraDepositoRV_Rec">(*) Hora Dep&oacute;sito</label>
                                <input type="text" id="txtHoraDepositoRV_Rec" name="txtHoraDepositoRV_Rec" size="17" class="tdCent" title="p.e. 10:35 am" placeholder="(p.e. 10:35 am)"/>
                            </td>
                            <td >
                                <label for="txtMontoDepositoRV_Rec">(*) Monto Voucher</label>
                                <input type="text" id="txtMontoDepositoRV_Rec" name="txtMontoDepositoRV_Rec" class="tdCent"  size="15" onkeydown="return permiteOnkeyDown(event, 'num')" value="${montoTicket}"/>
                            </td>
                        </tr>
                        <tr><td colspan="6"></td></tr>
                        <tr>
                            <td colspan="6" class="tdCent">
                                <button type="button" id="btnGuardarRV_Rec" name="btnGuardarRV_Rec">AGREGAR</button>&ensp;&ensp;&ensp;
                                <button type="button" id="btnEliminarRV_Rec" name="btnEliminarRV_Rec">ELIMINAR</button>&ensp;&ensp;&ensp;
                                <button type="button" id="btnCerrarRV_Rec" name="btnCerrarRV_Rec">CERRAR</button>
                            </td>
                        </tr>
                    </tbody>
                </table>
            </div>
            <br/>
            <div >
                <table id="tbListVouchersRV_Rec">
                </table>
            </div>
            <br/>
            <div id="divBotonesRV_Rec">
                <button id="btnNuevoVoucherRV_Rec" name="btnNuevoVoucherRV_Rec">NUEVO VOUCHER</button>&ensp;&ensp;&ensp;
                <button type="button" id="btnRegistrarRV_Rec" name="btnRegistrarRV_Rec">REGISTRAR VOUCHERS</button>&ensp;&ensp;&ensp;
                <button type="button" id="btnImprimirRV_Rec" name="btnImprimirRV_Rec">IMPRIMIR</button>&ensp;&ensp;&ensp;
                <button type="button" id="btnRegresarRV_Rec" name="btnRegresarRV_Rec">REGRESAR</button>
            </div>
        </div>
    </div>    
</div>
<input type="hidden" id="idFlujoRV_Rec" name="idFlujoRV_Rec" value="${flowExecutionUrl}">
<input type="hidden" id="txtHFecRecaudacionRV_Rec" name="txtHFecRecaudacionRV_Rec" value="${fecRecaudacion}"/>
<input type="hidden" id="txtHIdTablaVoucherRV_Rec" name="txtHIdTablaVoucherRV_Rec"/>
<div id="dialog-ConfirmaGuardarRV_Rec" ></div> 
<div id="dialog-ConfirmaEliminarRV_Rec" ></div> 
<div id="dialog-ConfirmaRegistrarRV_Rec" ></div> 
<script>
    var fechaActual = '${fechaActual.getFecha()}';
    var listasTORV_Rec = {
        listaBancos: ${listaBancos},
        listaBancosCtaCte: ${listaBancosCtaCte}
    };
    $(document).ready(function () {
        inicializar_rec_registrarVouchers();        
    });
</script>