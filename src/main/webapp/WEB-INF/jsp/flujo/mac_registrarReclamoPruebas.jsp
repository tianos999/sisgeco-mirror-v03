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
                <textarea id="txtPruebaReclPrue_Mac" style="width: 99%" class="textUpper clPruebaReclPrueRRP_Mac" rows="3" onkeypress="return permiteOnkeyPress(event, 'num_car_guion')"></textarea>    
            </td>
        </tr> 
        <tr>
            <td ></td>            
            <td class="tdDer">
                <button id="btnAgregarPrbReclPrue_Mac">AGREGAR</button>  
            </td>
        </tr> 
    </tbody>
</table>
<br/>
<table id="listaPruebasReclPrue_Mac">    
</table>
<div id="plistaPruebasReclPrue_Mac">    
</div>
<br/>
