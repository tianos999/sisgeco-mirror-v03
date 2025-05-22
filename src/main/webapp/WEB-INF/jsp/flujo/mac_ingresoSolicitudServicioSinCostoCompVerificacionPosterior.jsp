<%-- 
    Document   : mac_ingresoSolicitudServicioSinCostoCompRoboMedidor
    Created on : 15/02/2021, 04:55:09 PM
    Author     : EYLER CRUZ
--%>

<%@page contentType="text/html" pageEncoding="windows-1252"%>
<%@taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>
<%@taglib uri="http://java.sun.com/jsp/jstl/functions" prefix="fn"%>
<table class="w80">
    <thead>
        <tr>
            <th class="w20"></th>
            <th class="w30"></th>
            <th class="w20"></th>
            <th class="w30"></th>
        </tr>
    </thead>
    <tbody>
        <tr>
             <td class="tdIzq" >(*)TIPO UVM</td>
                <td class="tdIzq">
                    <input type="text" id="txtNumTipoUvmSoliISSSC_Mac" name="txtNumTipoUvmSoliISSSC_Mac" class="w15 tdCent textUpper "  tabindex="16">
                    <input type="text" id="txtDescUvmSoliISSSC_Mac" name="txtDescUvmSoliISSSC_Mac" class="w60 tdCent textUpper" readonly >

             </td>          
        </tr>
        <tr>
            <td><label>(*)MONTO</label></td>
            <td><input type="text" id="txtMontoUvmCompISSSC_Mac" class="tdCent"/></td>
        </tr>
    </tbody>
</table>

<script type="text/javascript">
    cargaDataAutoComp(${listaTipos}, "#txtNumTipoUvmSoliISSSC_Mac", "#txtDescUvmSoliISSSC_Mac", "#txtMontoUvmCompISSSC_Mac",function(id){}, 1, "");
</script>
