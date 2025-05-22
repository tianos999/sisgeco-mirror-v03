<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@taglib uri="http://java.sun.com/jsp/jstl/functions" prefix="fn"%>
<%@taglib uri="/tlds/funciones" prefix="fun"%>

<div id="divPadreMS_Mac" >
    <div class="toggler">
        <div id="effect" class="ui-widget-content ui-corner-all">                            
            <p class="titulo1 ui-widget-header ui-corner-all" id="tituloDatSumRUF_Mac">ADMINISTRAR SERVICIOS</p>
            <br />
            <table id="listaServiciosMS_Mac">
                <thead>
                    <tr>
                        <th>id</th>
                        <th>acc</th>
                        <th>desc</th>
                        <th>&aacute;rea</th>
                        <th>precio</th>
                        <th>pago</th>
                    </tr>
                </thead>
                <tbody>
                    <c:forEach items="${listaServicios}" var="servicio" >
                        <c:set value="${fun:parse(servicio.numServicio,10)}" var="order"></c:set> 
                        <tr>
                            <td>${servicio.numServicio}</td>                        
                            <td>
                                <input type='button' id='btnAccMS_Mac_${order}' class='btnTr' onclick='actualizarServicioMS_Mac(${servicio.numServicio})'  value='${servicio.numServicio}' >
                            </td>
                            <td>${servicio.descripcion}</td>
                            <td>${servicio.idAreaReponsableT}</td>
                            <td>${servicio.precio}</td>                        
                            <td><c:if test="${servicio.flagPago}" >Si</c:if><c:if test="${not servicio.flagPago}">No</c:if></td>
                            </tr>
                    </c:forEach>
                </tbody>
            </table>
            <div id="plistaServiciosMS_Mac"></div>
            <br />
            <div class="tdCent w85">
                <button type="button" id="btnNuevoServMS_Mac" name="btnNuevoServMS_Mac" >NUEVO</button>                
            </div>
        </div>
        <input type="hidden" id="idFlujoMS_Mac" name="idFlujoMS_Mac" value="${flowExecutionUrl}" />    
    </div>
</div>
<script type="text/javascript">
    inicializar_mac_mantenimientoServicio();
    $(document).ready(function() {
        after_ready_mac_mantenimientoServicio();
    });
</script>