<%@page contentType="text/html" pageEncoding="windows-1252"%>
<%@taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>
<c:set var="accion" value="${confirmar ? 'CONFIRMAR': 'CORREGIR'} "/>
<div id="divConfirmarVoucher${sufijo}">
    <div class="toggler">
        <div id="effect" class="ui-widget-content ui-corner-all">
            <p class="titulo1 ui-widget-header ui-corner-all">${title}</p>
            <div >
                <label for="txtTicketDeposito${sufijo}">TICKET DEP&Oacute;SITO</label>&ensp;
                <input type="text" id="txtTicketDeposito${sufijo}" name="txtTicketDeposito${sufijo}" onkeydown="return permiteOnkeyDown(event, 'num')" maxlength="8" size="25" class="tdCent"/>&ensp;
                <button type="button" id="btnBuscar${sufijo}" name="btnBuscar${sufijo}">BUSCAR</button>
            </div><br/>
            <hr/>
            <div id="mensaje${sufijo}" class="mensaje">
                <span class="lbinfo">INGRESE EL TICKET DE DEP&Oacute;SITO DEL VOUCHER A ${accion}
                </span>
            </div>
            <hr/>
            <br/> 
            <div>
                <input type="hidden" id="txtIdCorrDepositoComercialBuscado${sufijo}" name="txtIdCorrDepositoComercialBuscado${sufijo}" />
                <table id="tablaComparacion${sufijo}" class="w90 tdIzq">
                    <tr class="tdIzq efectivo">
                        <td class="tdIzq w25"><strong> EFECTIVO&nbsp;&nbsp;&nbsp;</strong> TOTAL REMITIDO :</td>
                        <td><label class="txtLabel w10" id="lblMontoRecEfe${sufijo}"></label></td>  
                        <td class="tdIzq w20">TOTAL REGISTRADO : </td>
                        <td><label class="txtLabel w10" id="lblMontoDepEfe${sufijo}"></label></td>           
                        <td class="tdIzq w15">DIFERENCIA : </td>
                        <td class="tdIzq"><label class="txtLabel w10" id="lblDiferenciaEfe${sufijo}"></label></td>           
                    </tr>
                    <tr class="cheque">                      
                        <td class="tdIzq"><strong> CHEQUE&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;</strong> TOTAL REMITIDO :</td>
                        <td><label class="txtLabel" id="lblMontoRecChe${sufijo}"></label></td> 
                        <td class="tdIzq">TOTAL REGISTRADO :</td>
                        <td><label class="txtLabel" id="lblMontoDepChe${sufijo}"></label></td>  
                        <td class="tdIzq">DIFERENCIA : </td>
                        <td class="tdIzq"><label class="txtLabel" id="lblDiferenciaChe${sufijo}"></label></td>  
                    </tr>
                </table>
                <br>
            </div>
            <div >
                <table id="listVouchers${sufijo}"></table>
                <div id="pListVouchers${sufijo}"></div>
            </div>
            <br/> 
            <button type="button" id="btnNuevoVoucher${sufijo}" name="btnNuevoVoucher${sufijo}">Agregar Voucher de dep&Oacute;sito en efectivo</button>
            <div id="divFormularioRegVoucher${sufijo}" class="w90">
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
                                <div class="tdIzq20 w70 floatleft" style="padding-top: 5px;"><strong>DATOS DEL VOUCHER</strong> <label id="lblIdVoucher${sufijo}"></label></div>
                                <div class="floatright">
                                    <label for="txtIdCorrTicket${sufijo}">Ticket Dep&oacute;sito</label>
                                    <input type="text" id="txtIdCorrTicket${sufijo}" name="txtIdCorrTicket${sufijo}" class="tdCent" disabled readonly size="10"/>
                                </div><br/>
                            </td>
                        </tr>
                        <tr>
                            <td>
                                <label for="txtIdBanco${sufijo}">(*) Banco</label>
                            </td>
                            <td colspan="3">
                                <input type="text" id="txtIdBanco${sufijo}" name="txtIdBanco${sufijo}" size="5" maxlength="7" class="tdCent datosCVDD_Rec"/>
                                <input type="text" name="txtDescBanco${sufijo}" id="txtDescBanco${sufijo}" size="30" readonly/>
                            </td>
                            <td>
                                <label for="txtNumOperacion${sufijo}">(*) N&deg; Operaci&oacute;n</label>
                            </td>
                            <td>
                                <input type="text" id="txtNumOperacion${sufijo}" name="txtNumOperacion${sufijo}" class="tdCent datosCVDD_Rec"/>
                                <input type="hidden" id="txtHIdCorrVoucher${sufijo}" name="txtHIdCorrVoucher${sufijo}"/>
                            </td>
                        </tr>
                        <tr>
                            <td>
                                <label for="txtIdBancoCtaCte${sufijo}">(*) Cuenta</label>
                            </td>
                            <td colspan="3">
                                <input type="text" name="txtIdBancoCtaCte${sufijo}" id="txtIdBancoCtaCte${sufijo}" size="5" maxlength="7" class="tdCent datosCVDD_Rec"/>
                                <input type="text" name="txtDescBancoCtaCte${sufijo}" id="txtDescBancoCtaCte${sufijo}" size="30" readonly/>
                            </td>
                            <td class="tdCheque${sufijo}">
                                <label for="txtCodigoCheque${sufijo}">(*) Cod. Cheque</label>
                            </td>
                            <td class="tdCheque${sufijo}">
                                <input type="hidden" id="txtIdCorrCheque${sufijo}" name="txtIdCorrCheque${sufijo}"/>
                                <input type="text" id="txtCodigoCheque${sufijo}" name="txtCodigoCheque${sufijo}" class="tdCent" disabled readonly size="10"/>
                            </td>
                        </tr>
                        <tr>
                            <td>
                                <label for="txtFechaDeposito${sufijo}">(*) Fecha Dep&oacute;sito</label>
                            </td>
                            <td colspan="3">
                                <input type="text" id="txtFechaDeposito${sufijo}" name="txtFechaDeposito${sufijo}" size="20" class="tdCent datosCVDD_Rec" maxlength="10" placeholder="dd/mm/yyyy"/>
                            </td>
                            <td>
                                <label for="txtHoraDeposito${sufijo}">(*) Hora Dep&oacute;sito</label>
                            </td>
                            <td >
                                <input type="text" id="txtHoraDeposito${sufijo}" name="txtHoraDeposito${sufijo}" size="20" class="tdCent datosCVDD_Rec" title="p.e. 10:35 am" placeholder="(p.e. 10:35 am)"/>
                            </td>
                        </tr>                       
                        <tr>
                            <td>
                                <label for="txtMontoDeposito${sufijo}">(*) Monto Voucher</label>
                            </td>
                            <td>
                                <input type="text" id="txtMontoDeposito${sufijo}" name="txtMontoDeposito${sufijo}" class="tdCent datosCVDD_Rec"  size="18" onkeydown="return permiteOnkeyDown(event, 'num')" />
                            </td>
                            <td colspan="3" class="tdCent tdDirefencial${sufijo}">
                                <label for="txtDiferencialDeposito${sufijo}">(*) Diferencial</label>&ensp;
                                <input type="text" id="txtDiferencialDeposito${sufijo}" name="txtDiferencialDeposito${sufijo}" class="tdCent" disabled readonly size="15"/>
                            </td>
                            <td class="tdDirefencial${sufijo}">
                                <label for="txtMontoTicket${sufijo}">(*) Monto Ticket</label>&ensp;
                                <input type="text" id="txtMontoTicket${sufijo}" name="txtMontoTicket${sufijo}" class="tdCent" disabled readonly size="15"/>
                            </td>
                        </tr>
                        <tr>
                            <td class="tdTop tdObservaciones${sufijo}">
                                <label for="txtObservaciones${sufijo}">(*) Observaciones</label>
                            </td>
                            <td colspan="5" class="tdObservaciones${sufijo}">
                                <textarea type="text" id="txtObservaciones${sufijo}" name="txtObservaciones${sufijo}" class="textUpper" cols="100" rows="3" maxlength="256"></textarea>
                            </td>
                        </tr>
                        <tr>
                            <td colspan="6" class="tdCent">                                
                                <button type="button" id="btnConfirmar${sufijo}" name="btnConfirmar${sufijo}">${accion}</button>&ensp;&ensp;&ensp;
                                <button type="button" id="btnGuardarNuevoVoucher${sufijo}" name="btnGuardarNuevoVoucher${sufijo}">GUARDAR VOUCHER</button>&ensp;&ensp;&ensp;
                                <button type="button" id="btnCerrar${sufijo}" name="btnCerrar${sufijo}">CERRAR</button>
                            </td>
                        </tr>
                    </tbody>
                </table>
            </div>
        </div>
    </div>    
</div>
<input type="hidden" id="hddAccion${sufijo}" name="hddAccion${sufijo}" value=${accion} />
<div id="dialog-ConfirmaVoucher${sufijo}" ></div> 
<div id="dialog-ConfirmaGuardarNuevoVoucher${sufijo}" ></div> 
<script type="text/javascript">

    var flagConfirmarCVDD = {};

    <c:choose>
    <c:when test="${empty confirmar}">
     flagConfirmarCVDD = {};
    </c:when>
    <c:otherwise>
     flagConfirmarCVDD = ${confirmar};
    </c:otherwise>
    </c:choose>

    var listaVouchersCVDD = null;
    var listaBcosCtaCteCVDD = ${listaBancosCtaCte};
    var listaBancosCVDD = ${listaBancos};
    var accionCVDD = '${accion}';

    var fechaActual = '${fechaActual.getFecha()}';
    $(document).ready(function () {
        inicializar_rec_confirmarVoucher('${sufijo}', ${listaBancos}, ${listaBancosCtaCte}, '${isUsuarioEsSupervisor}');
    });
</script>