<%-- 
    Document   : fac_consultarReciboFacturacion
    Created on : 12/07/2017, 12:30:29 PM
    Author     : jacostap
--%>

<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@taglib prefix="security" uri="http://www.springframework.org/security/tags" %>
<div id="divConsultarReciboFacturacion">
    <div class="toggler">
        <div id="effect" class="ui-widget-content ui-corner-all">
            <p class="titulo1 ui-widget-header ui-corner-all">CONSULTAR RECIBO FACTURACI&Oacute;N</p>
            <table align="center">
                <tr>
                    <td><b>Serie</b></td><td><b>N&uacute;mero Recibo</b></td><td><b>Verificaci&oacute;n</b></td><td></td>
                </tr>
                <tr>
                    <td class="tdCent"><input id="txtSerieRecibo_CONSU_RF" type="text" size="5" maxlength="4" class="tdCent textUpper cl_recibo_CONSU_RF" onkeydown="return permiteOnkeyDown(event,'num_car');" placeholder="F3"/></td>
                    <td class="tdCent"><input id="txtNumeroRecibo_CONSU_RF" type="text" size="11" maxlength="8" class="tdCent cl_recibo_CONSU_RF" onkeydown="return permiteOnkeyDown(event,'num');" placeholder="B&Uacute;SQUEDA" /></td>
                    <td class="tdCent"><input id="txtVerRecibo_CONSU_RF" type="text" size="7" maxlength="2" class="tdCent cl_recibo_CONSU_RF"  onkeydown="return permiteOnkeyDown(event,'num');" placeholder="AVANZ."/></td>
                    <td class="tdCent"><button id="btnBuscarRecibo_CONSU_RF" type="button" >Buscar</button></td>
                </tr>                
            </table>
            <br/>
            <hr><div id="mensaje_CONSU_RF" class="mensaje"><span class="lbinfo">INGRESE N&Uacute;MERO DE RECIBO</span></div><hr>
            <table width="90%" align="center">
                <thead>
                    <tr><th class="w20"></th><th class="w30"></th> <th class="w15"></th><th class="w30"></th></tr>
                </thead>
                <tbody>
                    <tr>
                        <td>N&deg; Recibo facturacion </td><td> <input id="lblNumRecibo_CONSU_RF" class="lbinfo txtLabel" disabled /></td>
                        <td>Fecha Vencimiento</td><td> <input id="id_fechaVencimiento_CONSU_RF" class="lbinfo txtLabel" disabled> </input></td>
                    </tr>
                    <tr>
                        <td>Nro Suministro </td><td colspan="3"><input id="lblNumSuministro_CONSU_RF" class="txtLabel" colspan="3" disabled /></td>
                    </tr>
                    <tr>
                        <td>Cliente </td><td colspan="3"><input id="lblNumCliente_CONSU_RF" class="txtLabel" colspan="3" disabled /></td>
                    </tr>
                    <tr>
                        <td>Direcci&oacute;n suministro</td><td colspan="3"><input  id="lblNumDireccion_CONSU_RF" class="txtLabel"  colspan="3" disabled></td>
                    </tr>
                    <tr>
                        <td id="trEstablecimiento_CONSU_RF">&nbsp</td><td id="lbl_establecimiento_CONSU_RF" class="txtLabel" colspan="3"></td>
                    </tr>
                </tbody>
            </table>
            <table>
                <tr>
                    <td><br/></td>
                </tr>
                <tr>
                   
                    <td class="tdCent" colspan="3">
                        <table id="tbDetalle_CONSU_RF"></table>
                        <div id="ptbDetalle_CONSU_RF"></div>
                    </td>
                </tr>
            </table>

        </div>
    </div>
</div>
<script type="text/javascript">
    inicia_fac_consultarReciboFacturacion();  
</script>