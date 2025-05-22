<%-- 
    Document   : mac_ingresoSolicitudServicioSinCostoCompRoboMedidor
    Created on : Jun 4, 2014, 8:32:41 AM
    Author     : christian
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
            <td><label>(*)COD. MEDIDOR</label></td>
            <td>
                <c:if test="${fn:length(idMedidor)>0}">
                    <input type="text" id="txtIdMedidorCompISSSC_Mac" value="${idMedidor}" readonly/>
                </c:if>                
                <c:if test="${fn:length(idMedidor)==0}">
                    <label class="txtLabel">MEDIDOR NO ASIGNADO</label>
                </c:if>                
            </td>
            <c:if test="${fn:length(idMedidor)>0}">
                <td><label>(*)FECHA ROBADO</label></td>
                <td><input type="text" id="txtFechaRobadoMedidorCompISSSC_Mac" readonly size="23" class="tdCent"/></td>
            </c:if>
        </tr>
    </tbody>
</table>
                        
<script type="text/javascript">
    $().ready(function(){
        $("#txtFechaRobadoMedidorCompISSSC_Mac").datepicker({
            firstDay: 1, 
            maxDate: getFechaActualISSSC_Mac()
        });
    });
</script>
