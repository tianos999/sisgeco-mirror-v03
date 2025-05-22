<%-- 
    Document   : mac_registrarRecursoReconsideracionSolicitante
    Created on : 23/11/2012, 04:42:25 PM
    Author     : pablojesus
--%>

<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>
<%@taglib prefix="form" uri="http://www.springframework.org/tags/form"%> 

<table class="w100" cellspacing="5">
    <thead>
        <tr><th class="w10"></th><th class="w90"></th></tr>               
    </thead>
    <tbody>
        <tr>
            <td colspan="2">
                <input type="checkbox" name="chkSolAPuroDerRRR_Mac" id="chkSolAPuroDerRRR_Mac" value=""/>
                <label for="chkSolAPuroDerRRR_Mac">Solicitud de puro derecho(No se consideraran la pruebas agregadas)</label>
            </td>
        </tr>
        <tr>
            <td><tr/></td>
        </tr>
        <tr>
            <td class="tdTop tdIzq">PRUEBA</td>            
            <td class="tdTop tdIzq">
                <textarea id="txtPruebaRRR_Mac" style="width: 99%" class="textUpper" rows="3" onkeydown="return permiteOnkeyDown(event, 'num_car_guion')"></textarea>    
            </td>
        </tr> 
        <tr>
            <td ></td>            
            <td class="tdDer">
                <button id="btnAgregarPrbRRR_Mac">AGREGAR</button>  
            </td>
        </tr> 
    </tbody>
</table>
<br/>
<div id="pkxxx">
    <table id="listaPruebasRRR_Mac">
    </table>
</div>
<div id="plistaPruebasRRR_Mac">    
</div>
<br/>