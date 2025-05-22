<%-- 
    Document   : mac_consultarConvenio
    Created on : 2012, 03:57:58 PM
    Author     : pablojesus
--%>
<%@page contentType="text/html" pageEncoding="windows-1252"%>
<%@taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>
<div id="divPadrePAC_Mac">
    <div class="toggler">
        <div id="effect" class="ui-widget-content ui-corner-all">
            <p class="titulo1 ui-widget-header ui-corner-all">PAGO ADELANTADO DE CUOTAS CONVENIO</p>        
            <div class="tdCent h30px">
                N&deg; CONVENIO
                <input id="txtNumConvenioPAC_Mac" name="txtNumConvenioPAC_Mac" title="N&ordm; CONVENIO" size="15" class="tdCent" onkeydown="return permiteOnkeyDown(event,'num');" maxlength="9" />

                <button type="button" id="btnBuscarPAC_Mac" name="btnBuscarPAC_Mac"  title="BUSQUE CONVENIO POR SUMINISTRO O POR N&Uacute;MERO DE CONVENIO">BUSCAR CONVENIO</button>
            </div>
            <hr/>        
            <div id="mensajePAC_Mac" class="mensaje">
                <span class="lbinfo">INGRESAR N&Uacute;MERO DE CONVENIO &Oacute; SUMINISTRO  </span>
            </div>            
            <hr/> 
            <div id="divDatosPAC_Mac">
                <c:import url="mac_cabeceraConvenio.jsp">
                    <c:param name="sufijo" value="PAC_Mac"/>
                </c:import> 
            </div>            
            <div >
                <table class="w100">
                    <thead>
                        <tr>
                            <th class="w70"></th>
                            <th class="w30"></th>
                        </tr>
                    </thead>
                    <tbody> 
                        <tr>
                            <td class="tdTop">
                                <div align="left">
                                    <br/><br/>
                                    <table id="listPAC_Mac" align="left"></table>
                                    <div id="pListPAC_Mac" align="left"></div>
                                </div>
                            </td>
                            <td class="tdTop" id="divMontosPAC_Mac">
                                <table>                                   
                                    <tr>
                                        <td>Cant.Cuotas Pendientes :</td><td class="tdDer"><input  type="text" id="txt_cantidad_pendientesPAC_Mac" name="txt_cantidad_pendientesPAC_Mac" disabled class="txtLabel tdDer" maxlength="10" size="10" /></td>
                                    </tr>
                                    <tr>
                                        <td>Monto Total Pendiente :</td><td class="tdDer"><input type="text" id="txt_monto_pendientes2PAC_Mac" name="txt_monto_pendientes2PAC_Mac" disabled class="txtLabel tdDer" maxlength="10" size="10" /></td>
                                    </tr>
                                    <tr>
                                        <td>Cant. Cuotas a Pagar :</td><td class="tdDer"><input type="text" id="txt_cantidad_cuotasPAC_Mac" name="txt_cantidad_cuotasPAC_Mac" class="tdCent" maxlength="10" size="10" onkeydown="return permiteOnkeyDown(event, 'num');"/></td>
                                    </tr>
                                    <tr>
                                        <td colspan="2" class="tdCent"><button type="button" id="btnCalcularPAC_Mac" name="btnCalcularPAC_Mac"  title="CALCULAR MONTO A PAGAR">CALCULAR MONTO</button></td>

                                    </tr>
                                    <tr>
                                        <td><br></td><td></td>
                                    </tr>
                                    <tr>
                                        <td>Cuotas :</td><td  class="tdDer"><input type="text" id="txt_numero_cuotasAC_Mac"  disabled name="txt_numero_cuotasAC_Mac" class="txtLabel tdDer" maxlength="10" size="10" value="" /></td>
                                    </tr>
                                    <tr>
                                        <td>Nuevo Saldo Pendiente :</td><td  class="tdDer"><input type="text" id="txt_monto_pendientePAC_Mac"  disabled name="txt_monto_pendientePAC_Mac" class="txtLabel tdDer" maxlength="10" size="10" value="" /></td>
                                    </tr>
                                    <tr>
                                        <td colspan="2"><br/></td>
                                    </tr>
                                    <tr>
                                        <td>Suma de Cuotas :</td><td  class="tdDer"><input type="text" id="txt_monto_total_pagarPAC_Mac"  disabled name="txt_monto_total_pagarPAC_Mac" class="txtLabel tdDer" maxlength="10" size="10" value="" /></td>
                                    </tr>
                                    <tr>
                                        <td><!--I.G.V. :--><input type="hidden" id="txt_igv_u_PAC_Mac"  disabled name="txt_igv_u_PAC_Mac" class="txtLabel w25 tdIzq" maxlength="5" size="5"  /></td><td  class="tdDer"><input type="hidden" id="txt_igv_c_PAC_Mac"  disabled name="txt_igv_c_PAC_Mac" class="txtLabel tdDer" maxlength="10" size="10" value="" /></td>
                                    </tr>
                                    <tr>
                                        <td><strong>Monto Total a Pagar:</strong></td><td  class="tdDer"><input type="text" id="txt_monto_total_PAC_Mac"  disabled name="txt_monto_total_PAC_Mac" class="txtLabel tdDer" maxlength="10" size="10" value="" /></td>
                                    </tr>
                                    <tr><td colspan="2">&nbsp;</td></tr>
                                    <tr>
                                        <td class="lbinfo">
                                            <strong>
                                                TOTAL&nbsp;:&nbsp;&nbsp;&nbsp;S/
                                            </strong>
                                        </td>
                                        <td>
                                            <input type="text" id="txtTotalPAC_Mac" value="" class="tdDer" size="12" readonly>
                                        </td>
                                    </tr>
                                    <tr>
                                        <td class="lbinfo">
                                            <strong>
                                                SALDO PENDIENTE&nbsp;:&nbsp;&nbsp;&nbsp;S/
                                            </strong>
                                        </td>
                                        <td>
                                            <input type="text"  id="txtSaldoPendientePAC_Mac" value="" class="tdDer" size="12" readonly>
                                        </td>
                                    </tr>
                                    <tr>
                                        <td colspan="2"><input type="hidden" id="txtMontoTotalPendiente" name="txtMontoTotalPendiente"/></td>
                                    </tr>
                                </table>
                            </td>
                        </tr>
                    </tbody>
                </table>
            </div>
            <br>
            <br>
            <div class=" tdIzq w95">                
                <fieldset class=" tdIzq w45" >
                    <legend>CANTIDAD DE CUOTAS DESPUES DEL ADELANTO</legend>
                    <table class="tdIzq">
                        <tr>
                            <td class="tdIzq w85 " >
                                <input type="radio" name="rdMantNumCuotas" checked="checked" value="1" id="rd_cuotas_pendientes_originales"/><label for="rd_cuotas_pendientes_originales">CUOTAS PENDIENTES(ORIGINALES)</label>
                            </td>
                            <td class="tdCent w5" >
                                <label id="txtCuotasPendOriginales" class="tdCent" style="font-weight: bold"></label>
                            </td>
                        </tr>
                        <tr>
                            <td class="tdIzq w85" >
                                <input type="radio" name="rdMantNumCuotas" value="2" id="rd_cuotas_pendientes"/><label for="rd_cuotas_pendientes">CUOTAS PENDIENTES</label>
                            </td>
                            <td class="tdIzq w5">
                                <label id="txtNCuotas" class="tdCent" style="font-weight: bold"></label>
                            </td>
                        </tr>
                    </table>
                </fieldset>
            </div>            
            <br/>                            
            <br/>            
            <div class="w100 tdCent">
                <button id="btnRecargarPAC_Mac">NUEVO</button>
                <button id="btnGenerarNotaPAC_Mac">GENERAR NOTA</button>
                <button id="btnVerCuotasPAC_Mac" name="btnVerCuotasPAC_Mac" disabled="disabled" >VER CUOTAS</button>
                <button id="btnImprimirPAC_Mac">IMPRIMIR NOTAS</button>
                <button id="btnCerrarPAC_Mac">CERRAR</button>
            </div>          
            <br/>        
        </div>
        <input type="hidden" id="idFlujoPAC_Mac"  value="${flowExecutionUrl}">
        <input type="hidden" id="ids_notasPAC_Mac"  name="ids_notasPAC_Mac"  value="${flowExecutionUrl}">
        <input type="hidden" id="idcodigoPAC_Mac"  name="idcodigoPAC_Mac"  value="${flowExecutionUrl}">
        <input type="hidden" id="idverificacionAC_Mac"  name="idverificacionAC_Mac"  value="${flowExecutionUrl}">
        <input type="hidden" id="idPeriodoPendienteInicial" name="idPeriodoPendienteInicial" >
    </div>
    <div id="dialog-GenerarPAC_Mac" ></div>
    <div id="dialog-CerrarPAC_Mac" ></div>
</div>
<script type="text/javascript">
    $(document).ready(function(){
        inicializar_mac_pagarAdelantadoConvenio(${TAM});
    });
</script>