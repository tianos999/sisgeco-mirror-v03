<%-- 
    Document   : mac_mantenimientoMediosProbatorios
    Created on : 06/03/2017, 04:37:05 PM
    Author     : Luis Gabriel 
--%>

<%@taglib prefix="spring" uri="http://www.springframework.org/tags" %>
<%@taglib prefix="form" uri="http://www.springframework.org/tags/form" %>
<%@taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@page contentType="text/html" pageEncoding="utf-8"%>
<div id="divMantTablaMantenimientoMediosProbatorios_Mac">
    <div class="toggler">
        <div id="effect" class="ui-widget-content ui-corner-all">
            <p class="titulo1 ui-widget-header ui-corner-all">MANTENIMIENTO DE MEDIOS PROBATORIOS</p>

            <br />
            <table id="listaMediosProbatorios_Mac">
                <thead>
                    <tr>
                        <th>id</th>
                        <th>id_btn</th>
                        <th>descripcion</th>
                        <th>responsable</th>
                    </tr>
                </thead>
                <tbody>
                    <c:forEach items="${listaMediosProbatorios}" var="medio">
                        <tr>
                            <td>${medio.idMedioProbatorio}</td> 
                            <td>
                                <input type='button' class='btnTr' onclick="CargarAdministrarMedioProbatorio_Mac('${medio.idMedioProbatorio}', '${medio.descripcionMedioProbatorio}', '${medio.responsableEmision}')" value='${medio.idMedioProbatorio}'>
                            </td>
                            <td>${medio.descripcionMedioProbatorio}</td>                            
                            <td>${medio.responsableEmision}</td>                            
                        </tr>
                    </c:forEach>
                </tbody>
            </table>
            <div id="plistaMediosProbatorios_Mac"></div>            
            <br/>
            <div>
                <button type="button" class="tdCent" id="btnNuevoMedioProbatorio_Mac" name="btnNuevoMedioProbatorio_Mac" >NUEVO MEDIO PROBATORIO</button>
            </div>            
        </div>
        <input type="hidden" name="idFlujoMantenimientoMedioProbatorio_Mac" id="idFlujoMantenimientoMedioProbatorio_Mac" value="${flowExecutionUrl}" />
    </div>
</div>
<script type="text/javascript">

    inicializar_cal_mantenimientoMedioProbatorio();
    $(document).ready(function () {
        crearTablaMediosProbatorios_Mac("#listaMediosProbatorios_Mac", "#plistaMediosProbatorios_Mac");
    });

</script>