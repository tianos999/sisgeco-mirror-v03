<%-- 
    Document   : cob_analisisSaldoAFavor
    Created on : 9/01/2017, 04:36:39 PM
    Author     : jacostap
--%>

<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@taglib prefix="security" uri="http://www.springframework.org/security/tags" %>
<div id="divAnalisisSaldoAFavor_COB_ASF">
    <div class="toggler">
        <div id="effect" class="ui-widget-content ui-corner-all">
            <p class="titulo1 ui-widget-header ui-corner-all">AN&Aacute;LISIS DE SALDO A FAVOR</p>
            <table align="center">
                <tr>
                    <td class="tdCent">
                        <div class="h30px">
                            SUMINISTRO &nbsp;
                            <input type="text" id="txtSuminitro_COB_ASF" name="txtSuminitro_SS_Mes" maxlength="8" size="40"  class="tdCent"  onkeydown="return permiteOnkeyDown(event, 'num')" placeholder="B&Uacute;SQUEDA AVANZADA: CRTL + 3"/>
                            <button type="button" id="btnBuscarRecibo_COB_ASF" name="btnBuscarRecibo_COB_ASF" >BUSCAR</button>
                        </div>
                    </td>
                </tr>                
            </table>
            <br/>
            <hr><div id="mensaje_COB_ASF" class="mensaje"><span class="lbinfo">INGRESE SUMINISTRO</span></div><hr>
            <table width="90%" align="center">
                <thead>
                    <tr><th class="w20"></th><th class="w30"></th> <th class="w15"></th><th class="w30"></th></tr>
                </thead>
                <tbody>
                    <tr>
                        <td>Nro Suministro </td><td><input id="lblNumSuministro_COB_ASF" class="txtLabel" colspan="3" disabled /></td>
                        <td>Cod. Catastral</td><td> <input id="lblcodCatastral_COB_ASF" class="lbinfo txtLabel" disabled> </input></td>
                    </tr>
                    <tr>
                        <td>Cliente </td><td colspan="3"><input id="lblNumCliente_COB_ASF" class="txtLabel" colspan="3" disabled /></td>
                    </tr>
                    <tr>
                        <td>Direcci&oacute;n suministro</td><td colspan="3"><input  id="lblNumDireccion_COB_ASF" class="txtLabel"  colspan="3" disabled></td>
                    </tr>
                    <tr>
                        <td>Categor&iacute;a</td><td> <input id="lblCategoriasSuministro_COB_ASF" class="lbinfo txtLabel" disabled> </input></td>
                    </tr>
                </tbody>
            </table>
            <table>
                <tr>
                    <td><br/></td>
                </tr>
                <tr>
                   
                    <td class="tdIzq tdTop" colspan="3">
                        <table id="tbDetalle_COB_ASF"></table>
                        <div id="ptbDetalle_COB_ASF"></div>
                    </td>
                    <td></td>
                    <td class="tdDer tdTop">
                        <table id="tbDetalleAplicar_COB_ASF"></table>
                        <div id="ptbDetalleAplicar_COB_ASF"></div>
                    </td>
                </tr>
                <tr>
                    <td><br /></td>
                </tr>
                <tr>
                    <td class="tdIzq"><input type="checkbox" id="chkPagarTodosRecibos_COB_ASF" disabled/><label for="chkPagarTodosRecibos_COB_ASF">Pagar Todos los Recibos</label></td>
                    <td class="tdDer">IMPORTE A PAGAR</td>
                    <td class="tdDer w15" ><input id="txtTotalPagar_COB_ASF" type="text" size="10" maxlength="10L" class="tdCent" readonly/></td>
                    
                </tr>
                <tr>                    
                    <td class="tdDer" colspan="2">IMPORTE ENTREGADO</td>
                    <td class="tdDer w15" ><input id="txtImporteEntregado_COB_ASF" type="text" size="11" maxlength="10L" class="tdCent" onkeydown="return permiteOnkeyDown(event,'num');" /></td>
                    
                </tr>
                <tr>
                    <td class="tdDer" colspan="2">VUELTO CALCULADO</td>
                    <td class="tdCent w10 txtLabel fontVueltoRecibo" id="lblVueltoCalculado_COB_ASF"></td> 
                </tr>
                <tr>
                    <td class="tdDer"  colspan="3">
                        <button id="btnPagarRecibo_COB_ASF" type="button" >PAGAR</button>
                        <!--
                        <input type="hidden" id="idCorrTicketParaDuplicado_PRFS" />
                        <button id="btnImprimirDuplicadoTicket_PRFS" type="button" title="DUPLICADO DE TICKET">TICKET</button>
                        -->
                    </td>
                </tr>
            </table>

        </div>
    </div>
</div>
<div id="dialog-ConfirmarSeleccionReciboPagar_COB_ASF" ></div>
<div id="dialog-ConfirmarDeseleccionReciboPagar_COB_ASF" ></div>
<input type="hidden" id="txtMesReciboSeleccionado_COB_ASF" name="txtMesReciboSeleccionado_COB_ASF"/>
<input type="hidden" id="txtAnioReciboSeleccionado_COB_ASF" name="txtAnioReciboSeleccionado_COB_ASF"/>
<script type="text/javascript">
    inicia_rec_Cob_AnalisisSaldoAFavor();  
</script>