
<%@ taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt" %>
<%@taglib prefix="spring" uri="http://www.springframework.org/tags" %>
<%@taglib prefix="form" uri="http://www.springframework.org/tags/form" %>
<%@taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@page contentType="text/html" pageEncoding="windows-1252"%>
<!DOCTYPE html>
    <div id="div_Mant_Tabla_CoordinadorComercialZonal">
            <div class="toggler">
                <div id="effect" class="ui-widget-content ui-corner-all">
                    <p class="titulo1 ui-widget-header ui-corner-all">MANTENIMIENTO DE COORDINADOR COMERCIAL</p>
                    <!--            <hr><div class="mensaje" id=""><span class="lbinfo">SELECCIONE EL CONCEPTO</span></div><hr>-->
                    <table width="100%" align="center">
                        <tr>
                            <td align="center">
                                <input type="hidden" name="id_flujo_Mant_Coordinador_Comercial_Zonal" id="id_flujo_Mant_Coordinador_Comercial_Zonal" value="${flowExecutionUrl}" />
                                <table width="100%" id="listCooComZonal_Ger" >
                                    <thead>
                                        <tr>
                                            <th>id</th>
                                            <th>idCoordinadorComercialZonal</th>
                                            <th>idZonal</th>
                                            <th>zonal</th>
                                            <th>coordinadorComercial</th>
                                            <th>usuarioDni</th>
                                            <th>fechaRegistro</th>
                                            <th>activo</th>
                                        </tr>
                                    </thead>
                                    <tbody>
                                        <c:forEach items="${coordinadoresComerciales}" var="coordinadorComercial">
                                            <tr>
                                                <td>
                                                    ${coordinadorComercial.idCorrTbZonalCoordinadorComercial}
                                                </td>
                                                <td>
                                                    <input type="button" id="btn_ManCooComZonal_Ger_${coordinadorComercial.idCorrTbZonalCoordinadorComercial}" class="btnTr" 
                                                           value="${coordinadorComercial.idCorrTbZonalCoordinadorComercial}" 
                                                           onclick="cargarVentAdminCoordinadorComercialZonal(
                                                                ${coordinadorComercial.idCorrTbZonalCoordinadorComercial}, 
                                                                ${coordinadorComercial.tbZonal.idCorrZonal},
                                                               '${coordinadorComercial.tbZonal.descripcionZonal}', 
                                                               '${coordinadorComercial.usuarioDni}',
                                                               '${coordinadorComercial.usuarioApellidoPaterno}',
                                                               '${coordinadorComercial.usuarioApellidoMaterno}', 
                                                               '${coordinadorComercial.usuarioNombres}',
                                                               '${coordinadorComercial.fechaRegistro}',
                                                               '${coordinadorComercial.flagActivo}',
                                                               '${coordinadorComercial.firmaDigital}')"/>
                                                </td>
                                                <td>${coordinadorComercial.tbZonal.idCorrZonal}</td>                                                
                                                <td>${coordinadorComercial.tbZonal.descripcionZonal}</td>
                                                <td><label class="textUpper">${coordinadorComercial.usuarioApellidoPaterno} ${coordinadorComercial.usuarioApellidoMaterno} ${coordinadorComercial.usuarioNombres}</label></td>
                                                <td>${coordinadorComercial.usuarioDni}</td>
                                                <td><fmt:formatDate value="${coordinadorComercial.fechaRegistro}" pattern="dd/MM/yyyy"></fmt:formatDate></td>
                                                <td>
                                                    <input type="checkbox" id="chkFlagActivoManCooComZonal_Ger" name="chkFlagActivoManCooComZonal_Ger" <c:if test="${coordinadorComercial.flagActivo}">checked</c:if> disabled />
                                                </td>
                                            </tr>
                                        </c:forEach>
                                    </tbody>
                                </table>
                                <div id='plistCooComZonal_Ger'></div>
                            </td>
                        </tr>
                        <tr></tr>
                        <tr>
                            <td width="80%" align="center">
                                <button type="button" id="btnNuevoManCooComZonal_Ger" name="btnNuevoManCooComZonal_Ger">NUEVO COORDINADOR COMERCIAL</button>
                            </td>
                        </tr>
                    </table>
                </div>
            </div>
        </div>
            <script type="text/javascript">
                inicializar_ger_mantenimientoCoordinadorComercialZonal();
                $(document).ready(function(){
                    after_ready_ger_mantenimientoCoordinadorComercialZonal();
                });        
            </script>