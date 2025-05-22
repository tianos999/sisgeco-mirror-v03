<%@taglib prefix="spring" uri="http://www.springframework.org/tags" %>
<%@taglib prefix="form" uri="http://www.springframework.org/tags/form" %>
<%@taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@page contentType="text/html" pageEncoding="UTF-8"%>

<div id="div_Det_Tabla_Marca">
    <div class="toggler" >
        <div id="effect" class="ui-widget-content ui-corner-all">
            <p class="titulo1 ui-widget-header ui-corner-all">LISTA DE MARCA</p>
            <table width="100%" align="center">
                <tr>
                    <td align="center">
                        <input type="hidden" name="id_flujo_MM" id="id_flujo_MM" value="${flowExecutionUrl}" />
                        <table id="tablaMarca">
                            <thead>
                                <tr>
                                    <th>id</th>
                                    <th>acc</th>
                                    <th>desc</th>                                    
                                </tr>
                            </thead>
                            <tbody>
                                <c:forEach items="${listadoMarca}" var="listaMarca">
                                    <tr>                        
                                        <td>
                                            ${listaMarca.idMarca}
                                        </td>
                                        <td>
                                            <input type="button" id="btn_MC_FAC_${listaMarca.idMarca}" class="btnTr" value="${listaMarca.idMarca}" onclick="cargarVentAdminMarca('${listaMarca.idMarca}',addslashes('${listaMarca.descripcion}' ))">
                                        </td>
                                        <td>${listaMarca.descripcion}</td>                                        
                                    </tr>
                                </c:forEach>
                            </tbody>
                        </table>
                        <div id="ptablaMarca"></div>                        
                    </td>
                </tr>
                <tr><td></td></tr>
                <tr>
                    <td width="80%" align="center">
                        <button type="button" align="center" id="btnNuevaMarcaMM" name="btnNuevaMarcaMM" >NUEVA MARCA</button></td>
                </tr>
            </table>
            <br/>
        </div>
    </div>
</div>
<script type="text/javascript">
    inicia_cmed_mantenimientoMarca();
</script>