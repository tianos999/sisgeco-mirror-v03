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
                <input type="checkbox" name="chkSolAPuroDerRRA_Mac" id="chkSolAPuroDerRRA_Mac" value=""/>
                <label for="chkSolAPuroDerRRA_Mac">Solicitud de puro derecho(No se consideraran la pruebas agregadas)</label>
            </td>
        </tr>
        <tr>
            <td><tr/></td>
        </tr>
        <tr>
            <td class="tdTop tdIzq">PRUEBA</td>            
            <td class="tdTop tdIzq">
                <textarea id="txtPruebaRRA_Mac" style="width: 99%" class="textUpper" rows="3" onkeydown="return permiteOnkeyDown(event, 'num_car_guion')"></textarea>    
            </td>
        </tr> 
        <tr>
            <td ></td>            
            <td class="tdDer">
                <button id="btnAgregarPrbRRA_Mac">AGREGAR</button>  
            </td>
        </tr> 
    </tbody>
</table>
<br/>
<table id="listaPruebasRRA_Mac">    
</table>
<div id="plistaPruebasRRA_Mac">    
</div>
<br/>