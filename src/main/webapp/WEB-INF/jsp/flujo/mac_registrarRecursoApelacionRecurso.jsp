<%-- 
    Document   : mac_registrarRecursoApelacionRecurso
    Created on : 26/11/2012, 08:45:03 AM
    Author     : pablojesus
--%>

<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>
<%@taglib prefix="form" uri="http://www.springframework.org/tags/form"%> 

<table class="w100" cellspacing="5">
    <thead>
        <tr>
            <th class="w20"></th>
            <th class="w80"></th>
        </tr>
    </thead>
    <tbody>
        <tr>
            <td class="etiqueta tdIzq">(*) RECLAMO COMERCIAL
            </td>
            <td>
                <input type="radio"  id="rdoRelativoFactuRRA_Mac"  name="rdoReclamoComercialRRA_Mac" disabled="true"/><label for="rdoRelativoFactuRRA_Mac">RELATIVO A LA FACTURACION</label>
                <input type="radio"  id="rdoRelativoVMARRA_Mac"  name="rdoReclamoComercialRRA_Mac" disabled="true"/><label for="rdoRelativoVMARRA_Mac">RELATIVO AL VMA</label>
                <!--input type="radio" id="rdoNoRelativoFactuRRA_Mac" name="rdoReclamoComercialRRA_Mac" ><label for="rdoNoRelativoFactuRRA_Mac" >NO RELATIVO A LA FACTURACION</label-->                                        
                <input type="radio" id="rdoOtraTipologiaRRA_Mac" name="rdoReclamoComercialRRA_Mac" disabled="true"><label for="rdoOtraTipologiaRRA_Mac" >OTRO</label>
            </td>
        </tr>
        <tr>
            <td class="tdTop">
                (*) TIPO RECLAMO
            </td>
            <td>
                <input  class="tdTop" style="width: 10%" type="text" id="txtIdTipoReclamoProblemaRRA_Mac" disabled maxlength="5"/>
                <textarea id="txtDescTipoReclamoProblemaRRA_Mac" style="width: 87%" class="tdTop textUpper" disabled rows="2"  type="text"></textarea>
            </td>
        </tr>
        <tr>
            <td class="tdTop">(*) FUNDAMENTO</td>
            <td>
                <textarea id="txtFundamentoRRA_Mac" style="width: 99%" class="textUpper" rows="3" onkeydown="return permiteOnkeyDown(event, 'num_car_guion')"></textarea>
            </td>
        </tr>   
    </tbody>
</table>
