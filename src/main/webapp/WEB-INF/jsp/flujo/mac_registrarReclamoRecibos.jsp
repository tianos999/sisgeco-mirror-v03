<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>
<%@taglib prefix="form" uri="http://www.springframework.org/tags/form"%> 
<div id="listaRecibos_RR_Mac" class="w100">           
    <table>
        <tr><td><span class="lbinfo">(*) NO SE MUESTRAN RECIBOS QUE YA HAN SIDO RECLAMADOS, HAN SIDO REFACTURADOS O SE ENCUENTREN EN PROCESO JUDICIAL.</span></td></tr>
        <tr>
            <td><table id="listRecibosRR_Mac"></table><div id="pListRecibosRR_Mac"></div></td>
        </tr>
        <tr>
            <td> 
                Total:&nbsp;<label id="txtMontoAReclamarRR_Mac" class="txtPeriodo">0.00</label>&nbsp;&nbsp;&nbsp;                
                Cant. recibos seleccionados:&nbsp;<label id="txtCantRecibosRR_Mac" class="txtPeriodo">0</label>&nbsp;&nbsp;&nbsp;
            </td>
        </tr>            
    </table>    
</div>