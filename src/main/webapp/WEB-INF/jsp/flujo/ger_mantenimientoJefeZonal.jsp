
<%@ taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt" %>
<%@taglib prefix="spring" uri="http://www.springframework.org/tags" %>
<%@taglib prefix="form" uri="http://www.springframework.org/tags/form" %>
<%@taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@page contentType="text/html" pageEncoding="windows-1252"%>
<!DOCTYPE html>
    <div id="div_Mant_Tabla_JefeZonal">
            <div class="toggler">
                <div id="effect" class="ui-widget-content ui-corner-all">
                    <p class="titulo1 ui-widget-header ui-corner-all">MANTENIMIENTO DE JEFE ZONAL</p>
                    <!--            <hr><div class="mensaje" id=""><span class="lbinfo">SELECCIONE EL CONCEPTO</span></div><hr>-->
                    <table width="100%" align="center">
                        <tr>
                            <td align="center">
                                <input type="hidden" name="id_flujo_Mant_Jefe_Zonal" id="id_flujo_Mant_Jefe_Zonal" value="${flowExecutionUrl}" />
                                <table width="100%" id="listJefeZonal_Ger" >
                                    <thead>
                                        <tr>
                                            <th>id</th>
                                            <th>idJefeZonal</th>
                                            <th>idZonal</th>
                                            <th>zonal</th>
                                            <th>jefe</th>
                                            <th>usuarioDni</th>
                                            <th>fechaRegistro</th>
                                            <th>activo</th>                                            
                                        </tr>
                                    </thead>
                                    <tbody>
                                        <c:forEach items="${jefesZonales}" var="jefe">
                                            <tr>
                                                <td>
                                                    ${jefe.idCorrTbZonalJefe}
                                                </td>
                                                <td>
                                                    <input type="button" id="btn_ManJefeZonal_Ger_${jefe.idCorrTbZonalJefe}" class="btnTr" value="${jefe.idCorrTbZonalJefe}" 
                                                           onclick="cargarVentAdminJefeZonal(
                                                           ${jefe.idCorrTbZonalJefe}, 
                                                           ${jefe.tbZonal.idCorrZonal}, 
                                                           '${jefe.tbZonal.descripcionZonal}', 
                                                           '${jefe.usuarioDni}',
                                                           '${jefe.usuarioApellidoPaterno}', 
                                                           '${jefe.usuarioApellidoMaterno}', 
                                                           '${jefe.usuarioNombres}',
                                                           '${jefe.fechaRegistro}',
                                                           '${jefe.flagActivo}',
                                                           '${jefe.firmaDigital}')"/>
                                                </td>
                                                <td>${jefe.tbZonal.idCorrZonal}</td>                                                
                                                <td>${jefe.tbZonal.descripcionZonal}</td>
                                                <td><label class="textUpper">${jefe.usuarioApellidoPaterno} ${jefe.usuarioApellidoMaterno} ${jefe.usuarioNombres}</label></td>
                                                <td>${jefe.usuarioDni}</td>
                                                <td><fmt:formatDate value="${jefe.fechaRegistro}" pattern="dd/MM/yyyy"></fmt:formatDate></td>
                                                <td>
                                                    <input type="checkbox" id="chkFlagActivoManJefZon_Ger" name="chkFlagActivoManJefZon_Ger" <c:if test="${jefe.flagActivo}">checked</c:if> disabled />
                                                </td>
                                            </tr>
                                        </c:forEach>
                                    </tbody>
                                </table>
                                <div id='plistJefeZonal_Ger'></div>
                            </td>
                        </tr>
                        <tr></tr>
                        <tr>
                            <td width="80%" align="center">
                                <button type="button" id="btnNuevoJefeZonal" name="btnNuevoJefeZonal">NUEVO JEFE ZONAL</button>
                            </td>
                        </tr>
                    </table>
                </div>
            </div>
        </div>
            <script type="text/javascript">
                inicializar_ger_mantenimientoJefeZonal();
                $(document).ready(function(){
                    after_ready_ger_mantenimientoJefeZonal();
                });        
            </script>