<%-- 
    Document   : mac_registrarNegociacionRecibos
    Created on : 11/02/2013, 08:27:27 AM
    Author     : jacosta
--%>

<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>
<%@taglib prefix="form" uri="http://www.springframework.org/tags/form"%> 
<div class="w100 listaRecibos_RR">
    <table class="w100">
        <thead>
            <tr>
                <th class="w100"></th>                
            </tr>
        </thead>
        <tbody>
            <tr>
                <td>
                    <div >
                        <table id="listNego_Mac"></table>
                        <div id="pListNego_Mac"></div>                       
                    </div>
                </td>
            </tr>
            <tr>
                <td class="tdTop">
                    <table class="w100">
                        <thead>
                            <tr>
                                <th class="w10"></th>
                                <th class="w10"></th>
                                <th class="w80"></th>
                            </tr>
                        </thead>
                        <tbody>
                            <tr>
                                <td colspan="3" align="right">
                                    <input type="checkbox" id="chkLiberarRecibos_Mac"  name="chkLiberarRecibos_Mac" disabled="true" hidden="true"/> <label for="chkLiberarRecibos_Mac" hidden="true">Liberar recibos</label>
                                <br/>
                                </td>
                            </tr>    
                            <tr>
                                <td></td>
                                <td>Categor&iacute;a:</td>
                                <td>
                                    <label id="txtDescCategoriaNego_Mac" class="lbinfo">DOM</label>
                                </td>
                            </tr>
                            <tr>
                                <td></td>
                                <td>Cant. recibos:</td>
                                <td>
                                    <label id="txtCantRecibosNego_Mac" class="lbinfo">0</label>
                                </td>                                
                            </tr>                            
                        </tbody>
                    </table>
                </td>
            </tr>
        </tbody>
    </table>    
</div>
<div id="dialog-detalleReciboNego_Mac">
    <br/>
    <div class="tdCent">
        <span id="mensajeReciboNego_Mac" class="lbinfo">BUSCANDO...</span>
    </div>
    <table>                
        <tr>
            <td class="tdCent" colspan="3">
                <table id="listDetalleNego_Mac"></table>                        
            </td>
        </tr>
        <tr>
            <td class="tdDer"  colspan="3">
                <label class="lbinfo" id="lblResultadoNego_Mac">
                    SE GENERAR&Aacute; UNA                            
                </label>
                <label class="w50 lbinfo" id="lblResultadoNotaNego_Mac"></label>              
            </td>
        </tr>
    </table>    
</div>
<input type="hidden" id="txtHResultadoNotaNego_Mac"/>
<input type="hidden" id="txtHIdCorrRecFacNego_Mac"/>
<input type="hidden" id="txtHCodigoFacNego_Mac"/>