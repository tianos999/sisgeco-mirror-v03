<%-- 
    Document   : fac_mantenimientoTbCargo
    Created on : 2012, 04:58:09 PM
    Author     : pablojesus
--%>
<%@page contentType="text/html" pageEncoding="windows-1252"%>
<%@taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>
<%@taglib uri="http://java.sun.com/jsp/jstl/functions" prefix="fn"%>
<div id="divPadreMTbC_Fac">
    <div class="toggler">
        <div id="effect" class="ui-widget-content ui-corner-all">
            <p class="titulo1 ui-widget-header ui-corner-all">MANTENIMIENTO DE LOS CONCEPTOS</p>        
            <hr/>        
            <div id="mensajeMTbC_Fac" class="mensaje">
                <span class="lbinfo">SELECCIONE UN CONCEPTO PARA EDITAR</span>
            </div>
            <hr/>
            <br/>
            <table id="listMTbC_Fac">
                <thead>
                    <tr>
                        <th>id</th>
                        <th>acc</th>
                        <th>descripcion</th>
                        <th>imponible</th>
                        <th>montoDep</th>
                        <th>liquidable</th>
                        <th>habilitado</th>
                    </tr>
                </thead>
                <tbody>
                    <c:set value="0000000000" var="pad"></c:set>
                    <c:forEach items="${listaConceptos}" var="concepto">
                        <tr>
                            <td>${concepto.idConcepto}</td>
                            <td>                            
                                <c:set value="${pad}${concepto.idConcepto}" var="order"></c:set>
                                <c:set value="${fn:substring(order,fn:length(order)-10,fn:length(order))}" var="order"></c:set>                            
                                <input type='button' class='btnTr' id="btnDetalleMTbC_Fac_${order}" onclick='editarConceptoMTbC_Fac(${concepto.idConcepto});' value='${concepto.idConcepto}'>
                            </td>
                            <td>${concepto.descripcion}</td>
                            <td><c:if test="${concepto.imponible}">SI</c:if><c:if test="${!concepto.imponible}">NO</c:if></td>
                            <td><c:if test="${concepto.montoDependeFacturacion}">SI</c:if><c:if test="${!concepto.montoDependeFacturacion}">NO</c:if></td>
                            <td><c:if test="${concepto.liquidable}">SI</c:if><c:if test="${!concepto.liquidable}">NO</c:if></td>   
                            <td><c:if test="${concepto.flagHabilitado}">SI</c:if><c:if test="${!concepto.flagHabilitado}">NO</c:if></td>   
                            </tr>
                    </c:forEach>
                </tbody>
            </table>
            <div id="plistMTbC_Fac"></div>
            <br/>
            <div>
                <button id="btnNuevoConceptoMTbC_Fac">NUEVO CONCEPTO</button>
            </div>
        </div>
        <input type="hidden" id="txtHFlujoMTbC_Fac" name="txtHFlujoMTbC_Fac" value="${flowExecutionUrl}"/>
    </div>
</div>
<script type="text/javascript">
    $(document).ready(function(){
        inicia_fac_mantenimientoTbConceptos("#listMTbC_Fac","#plistMTbC_Fac");        
    });        
</script>

