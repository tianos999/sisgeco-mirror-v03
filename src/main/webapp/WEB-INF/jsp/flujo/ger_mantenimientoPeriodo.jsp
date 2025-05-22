<%-- 
    Document   : ger_mantenimientoPeriodo
    Created on : 8/09/2014, 10:34:26 AM
    Author     : jacostap
--%>

<%@taglib prefix="spring" uri="http://www.springframework.org/tags" %>
<%@taglib prefix="form" uri="http://www.springframework.org/tags/form" %>
<%@taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@page contentType="text/html" pageEncoding="UTF-8"%>

<div id="div_Mant_Periodo">
    <div class="toggler" >
        <div id="effect" class="ui-widget-content ui-corner-all">
            <p class="titulo1 ui-widget-header ui-corner-all">LISTA DE PERIODOS</p>
            <table class="w100 tdCent">
                <tr>
                    <td  align="center">
                        <input type="hidden" name="id_flujo_Mant_Periodo" id="id_flujo_Mant_Periodo" value="${flowExecutionUrl}" />
                        <table id="tablaPeriodos" align="center">
                            <thead>
                                <tr>
                                    <th>anio</th>
                                    <th>mes</th>
                                    <th>periodo</th>
                                    <th>tasa</th>
                                    <th>cerrado</th>
                                </tr>
                            </thead>
                            <tbody>
                                <c:forEach items="${listadoPeriodos}" var="periodos">
                                    <tr>
                                        <td>
                                            ${periodos.idPeriodoAnio}
                                        </td>
                                        <td>${periodos.idPeriodoMes}</td>
                                        <td>
                                            <input type="button" id="btn_ofin_mant_param_Cat_${periodos.idPeriodoAnio}_${periodos.idPeriodoMes}" class="btnTr" value="${periodos.periodo}" onclick="cargarVentAdminPeriodo('${periodos.idPeriodoAnio}','${periodos.idPeriodoMes}','${periodos.tasaInteres}','${periodos.flagCerrado}')" >
                                        </td>
                                        <td>${periodos.tasaInteres}</td>
                                        <td><c:if test="${periodos.flagCerrado}" >SI</c:if><c:if test="${not periodos.flagCerrado}">NO</c:if></td>
                                    </tr>
                                </c:forEach>
                            </tbody>
                        </table>
                        <div class="w100 tdIzq" id="ptablaPeriodos"></div>

                    </td>
                </tr>
                <tr><td><br></td></tr>
                <tr>
                    <td  class="w80 tdCent">
                        <button type="button" class="tdCent" id="btnNuevoPeriodo" name="btnNuevoPeriodo" >NUEVO PERIODO </button></td>
                </tr>
            </table>
            <br/>
        </div>
    </div>
</div>

<script type="text/javascript">
    inicializar_ger_mantenimientoPeriodos();
</script>