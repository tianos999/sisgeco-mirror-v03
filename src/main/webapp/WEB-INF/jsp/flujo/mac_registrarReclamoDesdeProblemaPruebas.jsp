<%-- 
    Document   : mac_registrarProblemaDesdeReclamoPruebas
    Created on : 05/06/2013, 12:10:06 AM
    Author     : pk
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
            <td class="tdTop tdIzq">PRUEBA</td>            
            <td class="tdTop tdIzq">
                <textarea id="txtPruebaRRDP_Mac" style="width: 99%" class="textUpper" rows="3" onkeypress="return permiteOnkeyPress(event, 'num_car_guion')"></textarea>    
            </td>
        </tr> 
        <tr>
            <td ></td>            
            <td class="tdDer">
                <button id="btnAgregarRRDP_Mac">AGREGAR</button>  
            </td>
        </tr> 
    </tbody>
</table>
<br/>
<table id="listaPruebasRRDP_Mac">    
</table>
<div id="pListaPruebasRRDP_Mac">    
</div>
<br/>

