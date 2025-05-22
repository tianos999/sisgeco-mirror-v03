<%-- 
    Document   : mac_consultaDeudaCliente
    Created on : 25/01/2013, 12:39:07 PM
    Author     : test
--%>

<%@page contentType="text/html" pageEncoding="UTF-8" %>
<%@taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>
<%@taglib prefix="form" uri="http://www.springframework.org/tags/form"%>
<!DOCTYPE html PUBLIC "-//W3C//DTD HTML 4.0 Transitional//EN" "http://www.w3.org/TR/REC-html40/loose.dtd">

<div id="divPadreBDC_Mac">
    <div class="toggler">
        <div id="effect" class="ui-widget-content ui-corner-all">
            <p class="titulo1 ui-widget-header ui-corner-all">CONSULTA DEUDA CLIENTE</p>
            <hr><div class=" mensaje" id="mensajeBDC_Mac"><span class="lbinfo">COMPLETE TODOS LOS CAMPOS</span></div><hr>
            <div class="w90" id="divInputBDC_Mac">  
                <table class="w100" cellspacing="6">  
                    <thead>
                        <tr>
                            <th class="w15"></th>
                            <th class="w30"></th>
                            <th class="w15"></th>
                            <th class="w20"></th>
                            <th class="w25"></th>
                    </thead>
                    <tbody>
                        <tr>
                            <td class="tdIzq">(*)TIPO DOC.</td>
                            <td class="tdIzq">
                                <input type="text" id="txtIdTipoDocBusDeuCli_Mac" name="txtIdTipoDocCDC_Mac" class="w20 tdCent textUpper clDocCliBDC tdCent" tabindex="1" >
                                <input type="text" id="txtDescTipoDocBusDeuCli_Mac" name="txtDescTipoDocCDC_Mac"  class="w65 textUpper clDocCliBDC" readonly tabindex="2">
                            </td>
                            <td class="tdIzq">(*)N&deg; DE DOC.</td>
                            <td ><input type="text" id="txtDocBusDeuCli_Mac" name="txtDocBusDeuCli_Mac" class="w100 tdCent clDocCliBDC" onkeydown="return permiteOnkeyDown(event, 'num')" maxlength="15" tabindex="3" placeholder="B&Uacute;SQ. AVANZ. CON F3" ></td>
                            <td>
                             <button type="button" id="btnBuscarAvanzadaCli_Mac" name="btnBuscarAvanzadaCli_Mac" title="BUSQ. AVANZ." tabindex="4">BUSQ. AVANZ.</button>
                            </td>
                        </tr>

                    </tbody>
                </table>
                <br>
                <td><button type="button" id="btnBuscarDeuCli_Mac" name="btnBuscarDeuCli_Mac" tabindex="4" >BUSCAR</button></td>
                <td><button id="btnRefrescarBusDeuCli_Mac" name="btnRefrescarBusDeuCli_Mac" tabindex="5" type="button" class="tdCent">LIMPIAR</button><td>
                    <br><br>
            </div>
            <div class="w90">
                <div id="tablaBDC_Mac" >
                </div>
            </div>
            <div class="w85" align="right">
                </br>
                <label id="etTotal">TOTAL :
                </label>
                 <input type="text" id="txtTotal" readonly name="txtTotal" class="w10 tdCent textUpper clDocCliBDC tdCent" tabindex="1" >
            </div>

        </div>
    </div>
</div>
<script type="text/javascript">
    inicializar_mac_buscarDeudaCliente(${listaTipoDocSolicitante});
    $(document).ready(function(){
        after_ready_mac_buscarDeudaCliente(); 
    });
</script>
