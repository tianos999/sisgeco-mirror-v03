<%-- 
    Document   : mac_agregarRecibosNotasFraccionamientoRecibos
    Created on : 05/05/2022, 02:20:19 PM
    Author     : EYLER CRUZ
--%>

<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>
<%@taglib prefix="form" uri="http://www.springframework.org/tags/form"%> 
<div class="w100">
    <div class="tdCent">
        <table id="listARNF_Mac"></table>
        <div id="pListARNF_Mac"></div>
        <br/>
        <div class="tdDer lbinfo txtPeriodo" >
            Total:&nbsp;&nbsp;
            <label id="txtMontoAConvenirARNF_Mac" class="txtPeriodo">0.00</label>
        </div>
        <div class="w40 tdIzq">
            N&uacute;mero de cuotas: <input type="text" id="txtNumCuotasARNF_Mac" class="w40 tdDer"  maxlength="2" onkeydown="return permiteOnkeyDown(event, 'num');">
        </div>
    </div>
    <div id="mensajeParametrosARNF_Mac" class="mensaje"></div>
</div>