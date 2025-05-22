<%@ taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt" %>
<%@taglib prefix="spring" uri="http://www.springframework.org/tags" %>
<%@taglib prefix="form" uri="http://www.springframework.org/tags/form" %>
<%@taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@page contentType="text/html" pageEncoding="windows-1252"%>
<!DOCTYPE html PUBLIC "-//W3C//DTD HTML 4.0 Transitional//EN" "http://www.w3.org/TR/REC-html40/loose.dtd">
    <div <div id="div_Mant_Tabla_Zonal">
            <div class="toggler">
                <div id="effect" class="ui-widget-content ui-corner-all">
                    <p class="titulo1 ui-widget-header ui-corner-all">MANTENIMIENTO DE ZONAL</p>
                    <!--            <hr><div class="mensaje" id=""><span class="lbinfo">SELECCIONE EL CONCEPTO</span></div><hr>-->
                    <table align="center">
                        <tr>
                            <td align="center">
                                <input type="hidden" name="id_flujo_Mant_Zonal" id="id_flujo_Mant_Zonal" value="${flowExecutionUrl}" />
                                <table  id="listZonal_Ger" >
                                    <thead>
                                        <tr>
                                            <th>id</th>
                                            <th>idZonal</th>
                                            <th>descripcion</th>
                                            <th>abreviatura</th>
                                        </tr>
                                    </thead>
                                    <tbody>
                                        <c:forEach items="${zonales}" var="zonal">
                                            <tr>
                                                <td>
                                                    ${zonal.idCorrZonal}
                                                </td>
                                                <td>
                                                    <input type="button" id="btn_ManZonal_Ger_${zonal.idCorrZonal}" class="btnTr" value="${zonal.idCorrZonal}" 
                                                           onclick="cargarVentAdminZonal(${zonal.idCorrZonal},'${zonal.descripcionZonal}','${zonal.abreviatura}')"/>
                                                </td>
                                                <td>${zonal.descripcionZonal}</td>                                                
                                                <td>${zonal.abreviatura}</td>
                                            </tr>
                                        </c:forEach>
                                    </tbody>
                                </table>
                                <div id='plistZonal_Ger'></div>
                            </td>
                        </tr>
                        <tr></tr>
                        <tr>
                            <td width="80%" align="center">
                                <button type="button" align="center" id="btnNuevaZonal" name="btnNuevaZonal">NUEVA ZONAL</button>
                            </td>
                        </tr>
                    </table>
                </div>
            </div>
        </div>
            <script type="text/javascript">
                inicializar_ger_mantenimientoZonal();
                $(document).ready(function(){
                    after_ready_ger_mantenimientoZonal();
                });        
            </script>